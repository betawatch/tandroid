// default package

import android.opengl.EGL14;
import android.opengl.EGLSurface;
import android.opengl.GLES20;
import org.telegram.tgnet.TLObject;
import org.webrtc.GlUtil;
import org.webrtc.Logging;
import org.webrtc.VideoFrame;

/* compiled from: r8-map-id-80f442ce48ae42fabd79fbd0d7a484445be3ed7e1c184def97fcdb339fcba78b */
/* loaded from: classes.dex */
public final /* synthetic */ class kkf implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ okf b;

    public /* synthetic */ kkf(okf okfVar, byte b) {
        this.a = b;
        this.b = okfVar;
    }

    @Override // java.lang.Runnable
    public final void run() {
        boolean z;
        float f;
        float f2;
        float f3;
        EGLSurface eGLSurface;
        byte b = this.a;
        okf okfVar = this.b;
        switch (b) {
            case 0:
                synchronized (okfVar.y) {
                    VideoFrame videoFrame = okfVar.H;
                    if (videoFrame == null) {
                        return;
                    }
                    okfVar.H = null;
                    jkf jkfVar = okfVar.r;
                    if (jkfVar == null || !jkfVar.hasSurface()) {
                        okfVar.c("Dropping frame - No surface");
                        return;
                    }
                    synchronized (okfVar.f) {
                        long j = okfVar.n;
                        if (j != Long.MAX_VALUE) {
                            if (j > 0) {
                                long nanoTime = System.nanoTime();
                                long j2 = okfVar.h;
                                if (nanoTime >= j2) {
                                    long j3 = j2 + okfVar.n;
                                    okfVar.h = j3;
                                    okfVar.h = Math.max(j3, nanoTime);
                                }
                            }
                            z = true;
                        }
                        z = false;
                    }
                    System.nanoTime();
                    boolean z2 = Math.abs(okfVar.L) == 90 || Math.abs(okfVar.L) == 270;
                    float rotatedHeight = (z2 ? videoFrame.getRotatedHeight() : videoFrame.getRotatedWidth()) / (z2 ? videoFrame.getRotatedWidth() : videoFrame.getRotatedHeight());
                    synchronized (okfVar.I) {
                        f = okfVar.J;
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
                    okfVar.x.reset();
                    okfVar.x.preTranslate(0.5f, 0.5f);
                    okfVar.x.preRotate(okfVar.L);
                    okfVar.x.preScale(okfVar.K ? -1.0f : 1.0f, 1.0f);
                    okfVar.x.preScale(f3, f2);
                    okfVar.x.preTranslate(-0.5f, -0.5f);
                    if (z) {
                        try {
                            try {
                                okfVar.s.a(videoFrame, okfVar.w, okfVar.x, okfVar.r.surfaceWidth(), okfVar.r.surfaceHeight(), z2, false);
                                jkf jkfVar2 = okfVar.r;
                                EGLSurface eGLSurface2 = jkfVar2.e;
                                if (eGLSurface2 != EGL14.EGL_NO_SURFACE) {
                                    jkfVar2.c(eGLSurface2);
                                    okfVar.s.a(videoFrame, okfVar.w, okfVar.x, okfVar.r.surfaceWidth(), okfVar.r.surfaceHeight(), z2, true);
                                    okfVar.r.e(true);
                                    okfVar.r.makeCurrent();
                                }
                                System.nanoTime();
                                okfVar.r.e(false);
                                if (!okfVar.a) {
                                    okfVar.a = true;
                                    nm.h3(new vib((ale) okfVar, (byte) 20));
                                }
                            } catch (GlUtil.GlOutOfMemoryException e) {
                                Logging.e("VoIPEglRenderer", okfVar.b + "Error while drawing frame", e);
                                okfVar.w.d();
                                knf knfVar = okfVar.s;
                                jnf jnfVar = knfVar.d;
                                jnfVar.a = null;
                                int[] iArr = jnfVar.b;
                                if (iArr != null) {
                                    GLES20.glDeleteTextures(3, iArr, 0);
                                    jnfVar.b = null;
                                }
                                knfVar.e = null;
                                okfVar.M.release();
                            }
                        } finally {
                            videoFrame.release();
                        }
                    }
                    okfVar.d(z);
                    return;
                }
            default:
                jkf jkfVar3 = okfVar.r;
                if (jkfVar3 != null && jkfVar3.hasSurface()) {
                    okfVar.c("clearSurface");
                    GLES20.glClearColor(0.0f, 0.0f, 0.0f, 0.0f);
                    GLES20.glClear(TLObject.FLAG_14);
                    okfVar.r.e(false);
                }
                jkf jkfVar4 = okfVar.r;
                if (jkfVar4 == null || (eGLSurface = jkfVar4.e) == EGL14.EGL_NO_SURFACE) {
                    return;
                }
                jkfVar4.c(eGLSurface);
                okfVar.c("clearSurface in background");
                GLES20.glClearColor(0.0f, 0.0f, 0.0f, 0.0f);
                GLES20.glClear(TLObject.FLAG_14);
                okfVar.r.e(true);
                okfVar.r.makeCurrent();
                return;
        }
    }
}
