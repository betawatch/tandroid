// default package

import android.opengl.EGL14;
import android.opengl.EGLSurface;
import android.opengl.GLES20;
import org.telegram.tgnet.TLObject;
import org.webrtc.GlUtil;
import org.webrtc.Logging;
import org.webrtc.VideoFrame;

/* compiled from: r8-map-id-7bfe5b19638e8f1970d503d8f2e7d2c0354244465e818af8d3e4f652bc60daf6 */
/* loaded from: classes.dex */
public final /* synthetic */ class ppc implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ spc b;

    public /* synthetic */ ppc(spc spcVar, byte b) {
        this.a = b;
        this.b = spcVar;
    }

    @Override // java.lang.Runnable
    public final void run() {
        boolean z;
        float f;
        float f2;
        float f3;
        EGLSurface eGLSurface;
        byte b = this.a;
        spc spcVar = this.b;
        switch (b) {
            case 0:
                synchronized (spcVar.y) {
                    VideoFrame videoFrame = spcVar.E;
                    if (videoFrame == null) {
                        return;
                    }
                    spcVar.E = null;
                    opc opcVar = spcVar.r;
                    if (opcVar == null || !opcVar.hasSurface()) {
                        spcVar.c("Dropping frame - No surface");
                        return;
                    }
                    synchronized (spcVar.f) {
                        long j = spcVar.n;
                        if (j != Long.MAX_VALUE) {
                            if (j > 0) {
                                long nanoTime = System.nanoTime();
                                long j2 = spcVar.h;
                                if (nanoTime >= j2) {
                                    long j3 = j2 + spcVar.n;
                                    spcVar.h = j3;
                                    spcVar.h = Math.max(j3, nanoTime);
                                }
                            }
                            z = true;
                        }
                        z = false;
                    }
                    System.nanoTime();
                    boolean z2 = Math.abs(spcVar.I) == 90 || Math.abs(spcVar.I) == 270;
                    float rotatedHeight = (z2 ? videoFrame.getRotatedHeight() : videoFrame.getRotatedWidth()) / (z2 ? videoFrame.getRotatedWidth() : videoFrame.getRotatedHeight());
                    synchronized (spcVar.F) {
                        f = spcVar.G;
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
                    spcVar.x.reset();
                    spcVar.x.preTranslate(0.5f, 0.5f);
                    spcVar.x.preRotate(spcVar.I);
                    spcVar.x.preScale(spcVar.H ? -1.0f : 1.0f, 1.0f);
                    spcVar.x.preScale(f3, f2);
                    spcVar.x.preTranslate(-0.5f, -0.5f);
                    if (z) {
                        try {
                            try {
                                spcVar.s.a(videoFrame, spcVar.w, spcVar.x, spcVar.r.surfaceWidth(), spcVar.r.surfaceHeight(), z2, false);
                                opc opcVar2 = spcVar.r;
                                EGLSurface eGLSurface2 = opcVar2.e;
                                if (eGLSurface2 != EGL14.EGL_NO_SURFACE) {
                                    opcVar2.c(eGLSurface2);
                                    spcVar.s.a(videoFrame, spcVar.w, spcVar.x, spcVar.r.surfaceWidth(), spcVar.r.surfaceHeight(), z2, true);
                                    spcVar.r.e(true);
                                    spcVar.r.makeCurrent();
                                }
                                System.nanoTime();
                                spcVar.r.e(false);
                                if (!spcVar.a) {
                                    spcVar.a = true;
                                    ol.d3(new ncb((xsb) spcVar, (byte) 23));
                                }
                            } catch (GlUtil.GlOutOfMemoryException e) {
                                Logging.e("VoIPEglRenderer", spcVar.b + "Error while drawing frame", e);
                                spcVar.w.d();
                                psc pscVar = spcVar.s;
                                osc oscVar = pscVar.d;
                                oscVar.a = null;
                                int[] iArr = oscVar.b;
                                if (iArr != null) {
                                    GLES20.glDeleteTextures(3, iArr, 0);
                                    oscVar.b = null;
                                }
                                pscVar.e = null;
                                spcVar.J.release();
                            }
                        } finally {
                            videoFrame.release();
                        }
                    }
                    spcVar.d(z);
                    return;
                }
            default:
                opc opcVar3 = spcVar.r;
                if (opcVar3 != null && opcVar3.hasSurface()) {
                    spcVar.c("clearSurface");
                    GLES20.glClearColor(0.0f, 0.0f, 0.0f, 0.0f);
                    GLES20.glClear(TLObject.FLAG_14);
                    spcVar.r.e(false);
                }
                opc opcVar4 = spcVar.r;
                if (opcVar4 == null || (eGLSurface = opcVar4.e) == EGL14.EGL_NO_SURFACE) {
                    return;
                }
                opcVar4.c(eGLSurface);
                spcVar.c("clearSurface in background");
                GLES20.glClearColor(0.0f, 0.0f, 0.0f, 0.0f);
                GLES20.glClear(TLObject.FLAG_14);
                spcVar.r.e(true);
                spcVar.r.makeCurrent();
                return;
        }
    }
}
