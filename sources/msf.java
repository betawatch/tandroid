// default package

import android.opengl.EGL14;
import android.opengl.EGLSurface;
import android.opengl.GLES20;
import org.telegram.tgnet.TLObject;
import org.webrtc.GlUtil;
import org.webrtc.Logging;
import org.webrtc.VideoFrame;

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes.dex */
public final /* synthetic */ class msf implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ qsf b;

    public /* synthetic */ msf(qsf qsfVar, byte b) {
        this.a = b;
        this.b = qsfVar;
    }

    @Override // java.lang.Runnable
    public final void run() {
        boolean z;
        float f;
        float f2;
        float f3;
        EGLSurface eGLSurface;
        byte b = this.a;
        qsf qsfVar = this.b;
        switch (b) {
            case 0:
                synchronized (qsfVar.y) {
                    VideoFrame videoFrame = qsfVar.H;
                    if (videoFrame == null) {
                        return;
                    }
                    qsfVar.H = null;
                    lsf lsfVar = qsfVar.r;
                    if (lsfVar == null || !lsfVar.hasSurface()) {
                        qsfVar.c("Dropping frame - No surface");
                        return;
                    }
                    synchronized (qsfVar.f) {
                        long j = qsfVar.n;
                        if (j != Long.MAX_VALUE) {
                            if (j > 0) {
                                long nanoTime = System.nanoTime();
                                long j2 = qsfVar.h;
                                if (nanoTime >= j2) {
                                    long j3 = j2 + qsfVar.n;
                                    qsfVar.h = j3;
                                    qsfVar.h = Math.max(j3, nanoTime);
                                }
                            }
                            z = true;
                        }
                        z = false;
                    }
                    System.nanoTime();
                    boolean z2 = Math.abs(qsfVar.L) == 90 || Math.abs(qsfVar.L) == 270;
                    float rotatedHeight = (z2 ? videoFrame.getRotatedHeight() : videoFrame.getRotatedWidth()) / (z2 ? videoFrame.getRotatedWidth() : videoFrame.getRotatedHeight());
                    synchronized (qsfVar.I) {
                        f = qsfVar.J;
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
                    qsfVar.x.reset();
                    qsfVar.x.preTranslate(0.5f, 0.5f);
                    qsfVar.x.preRotate(qsfVar.L);
                    qsfVar.x.preScale(qsfVar.K ? -1.0f : 1.0f, 1.0f);
                    qsfVar.x.preScale(f3, f2);
                    qsfVar.x.preTranslate(-0.5f, -0.5f);
                    if (z) {
                        try {
                            try {
                                qsfVar.s.a(videoFrame, qsfVar.w, qsfVar.x, qsfVar.r.surfaceWidth(), qsfVar.r.surfaceHeight(), z2, false);
                                lsf lsfVar2 = qsfVar.r;
                                EGLSurface eGLSurface2 = lsfVar2.e;
                                if (eGLSurface2 != EGL14.EGL_NO_SURFACE) {
                                    lsfVar2.c(eGLSurface2);
                                    qsfVar.s.a(videoFrame, qsfVar.w, qsfVar.x, qsfVar.r.surfaceWidth(), qsfVar.r.surfaceHeight(), z2, true);
                                    qsfVar.r.e(true);
                                    qsfVar.r.makeCurrent();
                                }
                                System.nanoTime();
                                qsfVar.r.e(false);
                                if (!qsfVar.a) {
                                    qsfVar.a = true;
                                    pm.h3(new x7b((gue) qsfVar, (byte) 16));
                                }
                            } catch (GlUtil.GlOutOfMemoryException e) {
                                Logging.e("VoIPEglRenderer", qsfVar.b + "Error while drawing frame", e);
                                qsfVar.w.d();
                                lvf lvfVar = qsfVar.s;
                                kvf kvfVar = lvfVar.d;
                                kvfVar.a = null;
                                int[] iArr = kvfVar.b;
                                if (iArr != null) {
                                    GLES20.glDeleteTextures(3, iArr, 0);
                                    kvfVar.b = null;
                                }
                                lvfVar.e = null;
                                qsfVar.M.release();
                            }
                        } finally {
                            videoFrame.release();
                        }
                    }
                    qsfVar.d(z);
                    return;
                }
            default:
                lsf lsfVar3 = qsfVar.r;
                if (lsfVar3 != null && lsfVar3.hasSurface()) {
                    qsfVar.c("clearSurface");
                    GLES20.glClearColor(0.0f, 0.0f, 0.0f, 0.0f);
                    GLES20.glClear(TLObject.FLAG_14);
                    qsfVar.r.e(false);
                }
                lsf lsfVar4 = qsfVar.r;
                if (lsfVar4 == null || (eGLSurface = lsfVar4.e) == EGL14.EGL_NO_SURFACE) {
                    return;
                }
                lsfVar4.c(eGLSurface);
                qsfVar.c("clearSurface in background");
                GLES20.glClearColor(0.0f, 0.0f, 0.0f, 0.0f);
                GLES20.glClear(TLObject.FLAG_14);
                qsfVar.r.e(true);
                qsfVar.r.makeCurrent();
                return;
        }
    }
}
