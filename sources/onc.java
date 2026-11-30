// default package

import android.opengl.EGL14;
import android.opengl.EGLSurface;
import android.opengl.GLES20;
import org.telegram.tgnet.TLObject;
import org.webrtc.GlUtil;
import org.webrtc.Logging;
import org.webrtc.VideoFrame;

/* compiled from: r8-map-id-3add1f9a697af1b90a51a104c1d33d7a17d78b4e6d0fbd30b77c0ba26513afc3 */
/* loaded from: classes.dex */
public final /* synthetic */ class onc implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ rnc b;

    public /* synthetic */ onc(rnc rncVar, byte b) {
        this.a = b;
        this.b = rncVar;
    }

    @Override // java.lang.Runnable
    public final void run() {
        boolean z;
        float f;
        float f2;
        float f3;
        EGLSurface eGLSurface;
        byte b = this.a;
        rnc rncVar = this.b;
        switch (b) {
            case 0:
                synchronized (rncVar.y) {
                    VideoFrame videoFrame = rncVar.E;
                    if (videoFrame == null) {
                        return;
                    }
                    rncVar.E = null;
                    mnc mncVar = rncVar.r;
                    if (mncVar == null || !mncVar.hasSurface()) {
                        rncVar.c("Dropping frame - No surface");
                        return;
                    }
                    synchronized (rncVar.f) {
                        long j = rncVar.n;
                        if (j != Long.MAX_VALUE) {
                            if (j > 0) {
                                long nanoTime = System.nanoTime();
                                long j2 = rncVar.h;
                                if (nanoTime >= j2) {
                                    long j3 = j2 + rncVar.n;
                                    rncVar.h = j3;
                                    rncVar.h = Math.max(j3, nanoTime);
                                }
                            }
                            z = true;
                        }
                        z = false;
                    }
                    System.nanoTime();
                    boolean z2 = Math.abs(rncVar.I) == 90 || Math.abs(rncVar.I) == 270;
                    float rotatedHeight = (z2 ? videoFrame.getRotatedHeight() : videoFrame.getRotatedWidth()) / (z2 ? videoFrame.getRotatedWidth() : videoFrame.getRotatedHeight());
                    synchronized (rncVar.F) {
                        f = rncVar.G;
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
                    rncVar.x.reset();
                    rncVar.x.preTranslate(0.5f, 0.5f);
                    rncVar.x.preRotate(rncVar.I);
                    rncVar.x.preScale(rncVar.H ? -1.0f : 1.0f, 1.0f);
                    rncVar.x.preScale(f3, f2);
                    rncVar.x.preTranslate(-0.5f, -0.5f);
                    if (z) {
                        try {
                            try {
                                rncVar.s.a(videoFrame, rncVar.w, rncVar.x, rncVar.r.surfaceWidth(), rncVar.r.surfaceHeight(), z2, false);
                                mnc mncVar2 = rncVar.r;
                                EGLSurface eGLSurface2 = mncVar2.e;
                                if (eGLSurface2 != EGL14.EGL_NO_SURFACE) {
                                    mncVar2.c(eGLSurface2);
                                    rncVar.s.a(videoFrame, rncVar.w, rncVar.x, rncVar.r.surfaceWidth(), rncVar.r.surfaceHeight(), z2, true);
                                    rncVar.r.e(true);
                                    rncVar.r.makeCurrent();
                                }
                                System.nanoTime();
                                rncVar.r.e(false);
                                if (!rncVar.a) {
                                    rncVar.a = true;
                                    hl.d3(new qbb((yqb) rncVar, (byte) 21));
                                }
                            } catch (GlUtil.GlOutOfMemoryException e) {
                                Logging.e("VoIPEglRenderer", rncVar.b + "Error while drawing frame", e);
                                rncVar.w.d();
                                qqc qqcVar = rncVar.s;
                                pqc pqcVar = qqcVar.d;
                                pqcVar.a = null;
                                int[] iArr = pqcVar.b;
                                if (iArr != null) {
                                    GLES20.glDeleteTextures(3, iArr, 0);
                                    pqcVar.b = null;
                                }
                                qqcVar.e = null;
                                rncVar.J.release();
                            }
                        } finally {
                            videoFrame.release();
                        }
                    }
                    rncVar.d(z);
                    return;
                }
            default:
                mnc mncVar3 = rncVar.r;
                if (mncVar3 != null && mncVar3.hasSurface()) {
                    rncVar.c("clearSurface");
                    GLES20.glClearColor(0.0f, 0.0f, 0.0f, 0.0f);
                    GLES20.glClear(TLObject.FLAG_14);
                    rncVar.r.e(false);
                }
                mnc mncVar4 = rncVar.r;
                if (mncVar4 == null || (eGLSurface = mncVar4.e) == EGL14.EGL_NO_SURFACE) {
                    return;
                }
                mncVar4.c(eGLSurface);
                rncVar.c("clearSurface in background");
                GLES20.glClearColor(0.0f, 0.0f, 0.0f, 0.0f);
                GLES20.glClear(TLObject.FLAG_14);
                rncVar.r.e(true);
                rncVar.r.makeCurrent();
                return;
        }
    }
}
