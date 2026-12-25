// default package

import android.opengl.EGL14;
import android.opengl.EGLSurface;
import android.opengl.GLES20;
import org.telegram.tgnet.TLObject;
import org.webrtc.GlUtil;
import org.webrtc.Logging;
import org.webrtc.VideoFrame;

/* compiled from: r8-map-id-91fc5936baae86a6e7268a75c25593473f6f95633d1974227af35a8af3c87efe */
/* loaded from: classes.dex */
public final /* synthetic */ class h5d implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ k5d b;

    public /* synthetic */ h5d(k5d k5dVar, byte b) {
        this.a = b;
        this.b = k5dVar;
    }

    @Override // java.lang.Runnable
    public final void run() {
        boolean z;
        float f;
        float f2;
        float f3;
        EGLSurface eGLSurface;
        byte b = this.a;
        k5d k5dVar = this.b;
        switch (b) {
            case 0:
                synchronized (k5dVar.y) {
                    VideoFrame videoFrame = k5dVar.H;
                    if (videoFrame == null) {
                        return;
                    }
                    k5dVar.H = null;
                    g5d g5dVar = k5dVar.r;
                    if (g5dVar == null || !g5dVar.hasSurface()) {
                        k5dVar.c("Dropping frame - No surface");
                        return;
                    }
                    synchronized (k5dVar.f) {
                        long j = k5dVar.n;
                        if (j != Long.MAX_VALUE) {
                            if (j > 0) {
                                long nanoTime = System.nanoTime();
                                long j2 = k5dVar.h;
                                if (nanoTime >= j2) {
                                    long j3 = j2 + k5dVar.n;
                                    k5dVar.h = j3;
                                    k5dVar.h = Math.max(j3, nanoTime);
                                }
                            }
                            z = true;
                        }
                        z = false;
                    }
                    System.nanoTime();
                    boolean z2 = Math.abs(k5dVar.L) == 90 || Math.abs(k5dVar.L) == 270;
                    float rotatedHeight = (z2 ? videoFrame.getRotatedHeight() : videoFrame.getRotatedWidth()) / (z2 ? videoFrame.getRotatedWidth() : videoFrame.getRotatedHeight());
                    synchronized (k5dVar.I) {
                        f = k5dVar.J;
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
                    k5dVar.x.reset();
                    k5dVar.x.preTranslate(0.5f, 0.5f);
                    k5dVar.x.preRotate(k5dVar.L);
                    k5dVar.x.preScale(k5dVar.K ? -1.0f : 1.0f, 1.0f);
                    k5dVar.x.preScale(f3, f2);
                    k5dVar.x.preTranslate(-0.5f, -0.5f);
                    if (z) {
                        try {
                            try {
                                k5dVar.s.a(videoFrame, k5dVar.w, k5dVar.x, k5dVar.r.surfaceWidth(), k5dVar.r.surfaceHeight(), z2, false);
                                g5d g5dVar2 = k5dVar.r;
                                EGLSurface eGLSurface2 = g5dVar2.e;
                                if (eGLSurface2 != EGL14.EGL_NO_SURFACE) {
                                    g5dVar2.c(eGLSurface2);
                                    k5dVar.s.a(videoFrame, k5dVar.w, k5dVar.x, k5dVar.r.surfaceWidth(), k5dVar.r.surfaceHeight(), z2, true);
                                    k5dVar.r.e(true);
                                    k5dVar.r.makeCurrent();
                                }
                                System.nanoTime();
                                k5dVar.r.e(false);
                                if (!k5dVar.a) {
                                    k5dVar.a = true;
                                    cn.g3(new tsb((f6c) k5dVar, (byte) 17));
                                }
                            } catch (GlUtil.GlOutOfMemoryException e) {
                                Logging.e("VoIPEglRenderer", k5dVar.b + "Error while drawing frame", e);
                                k5dVar.w.d();
                                l8d l8dVar = k5dVar.s;
                                k8d k8dVar = l8dVar.d;
                                k8dVar.a = null;
                                int[] iArr = k8dVar.b;
                                if (iArr != null) {
                                    GLES20.glDeleteTextures(3, iArr, 0);
                                    k8dVar.b = null;
                                }
                                l8dVar.e = null;
                                k5dVar.M.release();
                            }
                        } finally {
                            videoFrame.release();
                        }
                    }
                    k5dVar.d(z);
                    return;
                }
            default:
                g5d g5dVar3 = k5dVar.r;
                if (g5dVar3 != null && g5dVar3.hasSurface()) {
                    k5dVar.c("clearSurface");
                    GLES20.glClearColor(0.0f, 0.0f, 0.0f, 0.0f);
                    GLES20.glClear(TLObject.FLAG_14);
                    k5dVar.r.e(false);
                }
                g5d g5dVar4 = k5dVar.r;
                if (g5dVar4 == null || (eGLSurface = g5dVar4.e) == EGL14.EGL_NO_SURFACE) {
                    return;
                }
                g5dVar4.c(eGLSurface);
                k5dVar.c("clearSurface in background");
                GLES20.glClearColor(0.0f, 0.0f, 0.0f, 0.0f);
                GLES20.glClear(TLObject.FLAG_14);
                k5dVar.r.e(true);
                k5dVar.r.makeCurrent();
                return;
        }
    }
}
