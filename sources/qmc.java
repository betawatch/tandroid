// default package

import android.opengl.EGL14;
import android.opengl.EGLSurface;
import android.opengl.GLES20;
import org.telegram.tgnet.TLObject;
import org.webrtc.GlUtil;
import org.webrtc.Logging;
import org.webrtc.VideoFrame;

/* compiled from: r8-map-id-1a46b3521d5945a76d6bd68a79ea490c1b2e54e2d391f8a8f1987de479b3e479 */
/* loaded from: classes.dex */
public final /* synthetic */ class qmc implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ tmc b;

    public /* synthetic */ qmc(tmc tmcVar, byte b) {
        this.a = b;
        this.b = tmcVar;
    }

    @Override // java.lang.Runnable
    public final void run() {
        boolean z;
        float f;
        float f2;
        float f3;
        EGLSurface eGLSurface;
        byte b = this.a;
        tmc tmcVar = this.b;
        switch (b) {
            case 0:
                synchronized (tmcVar.y) {
                    VideoFrame videoFrame = tmcVar.E;
                    if (videoFrame == null) {
                        return;
                    }
                    tmcVar.E = null;
                    pmc pmcVar = tmcVar.r;
                    if (pmcVar == null || !pmcVar.hasSurface()) {
                        tmcVar.c("Dropping frame - No surface");
                        return;
                    }
                    synchronized (tmcVar.f) {
                        long j = tmcVar.n;
                        if (j != Long.MAX_VALUE) {
                            if (j > 0) {
                                long nanoTime = System.nanoTime();
                                long j2 = tmcVar.h;
                                if (nanoTime >= j2) {
                                    long j3 = j2 + tmcVar.n;
                                    tmcVar.h = j3;
                                    tmcVar.h = Math.max(j3, nanoTime);
                                }
                            }
                            z = true;
                        }
                        z = false;
                    }
                    System.nanoTime();
                    boolean z2 = Math.abs(tmcVar.I) == 90 || Math.abs(tmcVar.I) == 270;
                    float rotatedHeight = (z2 ? videoFrame.getRotatedHeight() : videoFrame.getRotatedWidth()) / (z2 ? videoFrame.getRotatedWidth() : videoFrame.getRotatedHeight());
                    synchronized (tmcVar.F) {
                        f = tmcVar.G;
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
                    tmcVar.x.reset();
                    tmcVar.x.preTranslate(0.5f, 0.5f);
                    tmcVar.x.preRotate(tmcVar.I);
                    tmcVar.x.preScale(tmcVar.H ? -1.0f : 1.0f, 1.0f);
                    tmcVar.x.preScale(f3, f2);
                    tmcVar.x.preTranslate(-0.5f, -0.5f);
                    if (z) {
                        try {
                            try {
                                tmcVar.s.a(videoFrame, tmcVar.w, tmcVar.x, tmcVar.r.surfaceWidth(), tmcVar.r.surfaceHeight(), z2, false);
                                pmc pmcVar2 = tmcVar.r;
                                EGLSurface eGLSurface2 = pmcVar2.e;
                                if (eGLSurface2 != EGL14.EGL_NO_SURFACE) {
                                    pmcVar2.c(eGLSurface2);
                                    tmcVar.s.a(videoFrame, tmcVar.w, tmcVar.x, tmcVar.r.surfaceWidth(), tmcVar.r.surfaceHeight(), z2, true);
                                    tmcVar.r.e(true);
                                    tmcVar.r.makeCurrent();
                                }
                                System.nanoTime();
                                tmcVar.r.e(false);
                                if (!tmcVar.a) {
                                    tmcVar.a = true;
                                    hm.c3(new bab((bqb) tmcVar, (byte) 22));
                                }
                            } catch (GlUtil.GlOutOfMemoryException e) {
                                Logging.e("VoIPEglRenderer", tmcVar.b + "Error while drawing frame", e);
                                tmcVar.w.d();
                                qpc qpcVar = tmcVar.s;
                                ppc ppcVar = qpcVar.d;
                                ppcVar.a = null;
                                int[] iArr = ppcVar.b;
                                if (iArr != null) {
                                    GLES20.glDeleteTextures(3, iArr, 0);
                                    ppcVar.b = null;
                                }
                                qpcVar.e = null;
                                tmcVar.J.release();
                            }
                        } finally {
                            videoFrame.release();
                        }
                    }
                    tmcVar.d(z);
                    return;
                }
            default:
                pmc pmcVar3 = tmcVar.r;
                if (pmcVar3 != null && pmcVar3.hasSurface()) {
                    tmcVar.c("clearSurface");
                    GLES20.glClearColor(0.0f, 0.0f, 0.0f, 0.0f);
                    GLES20.glClear(TLObject.FLAG_14);
                    tmcVar.r.e(false);
                }
                pmc pmcVar4 = tmcVar.r;
                if (pmcVar4 == null || (eGLSurface = pmcVar4.e) == EGL14.EGL_NO_SURFACE) {
                    return;
                }
                pmcVar4.c(eGLSurface);
                tmcVar.c("clearSurface in background");
                GLES20.glClearColor(0.0f, 0.0f, 0.0f, 0.0f);
                GLES20.glClear(TLObject.FLAG_14);
                tmcVar.r.e(true);
                tmcVar.r.makeCurrent();
                return;
        }
    }
}
