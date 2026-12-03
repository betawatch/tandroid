// default package

import android.opengl.EGL14;
import android.opengl.EGLSurface;
import android.opengl.GLES20;
import org.telegram.tgnet.TLObject;
import org.webrtc.GlUtil;
import org.webrtc.Logging;
import org.webrtc.VideoFrame;

/* compiled from: r8-map-id-ba393c585da00baac83b6d7f9ee8e5d62b3d2bde997b6b230f12026b1b5a583e */
/* loaded from: classes.dex */
public final /* synthetic */ class qpc implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ tpc b;

    public /* synthetic */ qpc(tpc tpcVar, byte b) {
        this.a = b;
        this.b = tpcVar;
    }

    @Override // java.lang.Runnable
    public final void run() {
        boolean z;
        float f;
        float f2;
        float f3;
        EGLSurface eGLSurface;
        byte b = this.a;
        tpc tpcVar = this.b;
        switch (b) {
            case 0:
                synchronized (tpcVar.y) {
                    VideoFrame videoFrame = tpcVar.E;
                    if (videoFrame == null) {
                        return;
                    }
                    tpcVar.E = null;
                    ppc ppcVar = tpcVar.r;
                    if (ppcVar == null || !ppcVar.hasSurface()) {
                        tpcVar.c("Dropping frame - No surface");
                        return;
                    }
                    synchronized (tpcVar.f) {
                        long j = tpcVar.n;
                        if (j != Long.MAX_VALUE) {
                            if (j > 0) {
                                long nanoTime = System.nanoTime();
                                long j2 = tpcVar.h;
                                if (nanoTime >= j2) {
                                    long j3 = j2 + tpcVar.n;
                                    tpcVar.h = j3;
                                    tpcVar.h = Math.max(j3, nanoTime);
                                }
                            }
                            z = true;
                        }
                        z = false;
                    }
                    System.nanoTime();
                    boolean z2 = Math.abs(tpcVar.I) == 90 || Math.abs(tpcVar.I) == 270;
                    float rotatedHeight = (z2 ? videoFrame.getRotatedHeight() : videoFrame.getRotatedWidth()) / (z2 ? videoFrame.getRotatedWidth() : videoFrame.getRotatedHeight());
                    synchronized (tpcVar.F) {
                        f = tpcVar.G;
                        if (f == 0.0f) {
                            f = rotatedHeight;
                        }
                    }
                    if (rotatedHeight > f) {
                        f3 = f / rotatedHeight;
                        f2 = 1.0f;
                    } else {
                        f2 = rotatedHeight / f;
                        f3 = 1.0f;
                    }
                    tpcVar.x.reset();
                    tpcVar.x.preTranslate(0.5f, 0.5f);
                    tpcVar.x.preRotate(tpcVar.I);
                    tpcVar.x.preScale(tpcVar.H ? -1.0f : 1.0f, 1.0f);
                    tpcVar.x.preScale(f3, f2);
                    tpcVar.x.preTranslate(-0.5f, -0.5f);
                    if (z) {
                        try {
                            try {
                                tpcVar.s.a(videoFrame, tpcVar.w, tpcVar.x, tpcVar.r.surfaceWidth(), tpcVar.r.surfaceHeight(), z2, false);
                                ppc ppcVar2 = tpcVar.r;
                                EGLSurface eGLSurface2 = ppcVar2.e;
                                if (eGLSurface2 != EGL14.EGL_NO_SURFACE) {
                                    ppcVar2.c(eGLSurface2);
                                    tpcVar.s.a(videoFrame, tpcVar.w, tpcVar.x, tpcVar.r.surfaceWidth(), tpcVar.r.surfaceHeight(), z2, true);
                                    tpcVar.r.e(true);
                                    tpcVar.r.makeCurrent();
                                }
                                System.nanoTime();
                                tpcVar.r.e(false);
                                if (!tpcVar.a) {
                                    tpcVar.a = true;
                                    ol.d3(new ocb((ysb) tpcVar, (byte) 23));
                                }
                            } catch (GlUtil.GlOutOfMemoryException e) {
                                Logging.e("VoIPEglRenderer", tpcVar.b + "Error while drawing frame", e);
                                tpcVar.w.d();
                                qsc qscVar = tpcVar.s;
                                psc pscVar = qscVar.d;
                                pscVar.a = null;
                                int[] iArr = pscVar.b;
                                if (iArr != null) {
                                    GLES20.glDeleteTextures(3, iArr, 0);
                                    pscVar.b = null;
                                }
                                qscVar.e = null;
                                tpcVar.J.release();
                            }
                        } finally {
                            videoFrame.release();
                        }
                    }
                    tpcVar.d(z);
                    return;
                }
            default:
                ppc ppcVar3 = tpcVar.r;
                if (ppcVar3 != null && ppcVar3.hasSurface()) {
                    tpcVar.c("clearSurface");
                    GLES20.glClearColor(0.0f, 0.0f, 0.0f, 0.0f);
                    GLES20.glClear(TLObject.FLAG_14);
                    tpcVar.r.e(false);
                }
                ppc ppcVar4 = tpcVar.r;
                if (ppcVar4 == null || (eGLSurface = ppcVar4.e) == EGL14.EGL_NO_SURFACE) {
                    return;
                }
                ppcVar4.c(eGLSurface);
                tpcVar.c("clearSurface in background");
                GLES20.glClearColor(0.0f, 0.0f, 0.0f, 0.0f);
                GLES20.glClear(TLObject.FLAG_14);
                tpcVar.r.e(true);
                tpcVar.r.makeCurrent();
                return;
        }
    }
}
