// default package

import android.opengl.EGL14;
import android.opengl.EGLSurface;
import android.opengl.GLES20;
import org.telegram.tgnet.TLObject;
import org.webrtc.GlUtil;
import org.webrtc.Logging;
import org.webrtc.VideoFrame;

/* compiled from: r8-map-id-8a87bc017eeed04af95ad51efb3f0d66cc2f812b0060092cdc6c3379da2ffb56 */
/* loaded from: classes.dex */
public final /* synthetic */ class ngf implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ qgf b;

    public /* synthetic */ ngf(qgf qgfVar, byte b) {
        this.a = b;
        this.b = qgfVar;
    }

    @Override // java.lang.Runnable
    public final void run() {
        boolean z;
        float f;
        float f2;
        float f3;
        EGLSurface eGLSurface;
        byte b = this.a;
        qgf qgfVar = this.b;
        switch (b) {
            case 0:
                synchronized (qgfVar.y) {
                    VideoFrame videoFrame = qgfVar.H;
                    if (videoFrame == null) {
                        return;
                    }
                    qgfVar.H = null;
                    mgf mgfVar = qgfVar.r;
                    if (mgfVar == null || !mgfVar.hasSurface()) {
                        qgfVar.c("Dropping frame - No surface");
                        return;
                    }
                    synchronized (qgfVar.f) {
                        long j = qgfVar.n;
                        if (j != Long.MAX_VALUE) {
                            if (j > 0) {
                                long nanoTime = System.nanoTime();
                                long j2 = qgfVar.h;
                                if (nanoTime >= j2) {
                                    long j3 = j2 + qgfVar.n;
                                    qgfVar.h = j3;
                                    qgfVar.h = Math.max(j3, nanoTime);
                                }
                            }
                            z = true;
                        }
                        z = false;
                    }
                    System.nanoTime();
                    boolean z2 = Math.abs(qgfVar.L) == 90 || Math.abs(qgfVar.L) == 270;
                    float rotatedHeight = (z2 ? videoFrame.getRotatedHeight() : videoFrame.getRotatedWidth()) / (z2 ? videoFrame.getRotatedWidth() : videoFrame.getRotatedHeight());
                    synchronized (qgfVar.I) {
                        f = qgfVar.J;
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
                    qgfVar.x.reset();
                    qgfVar.x.preTranslate(0.5f, 0.5f);
                    qgfVar.x.preRotate(qgfVar.L);
                    qgfVar.x.preScale(qgfVar.K ? -1.0f : 1.0f, 1.0f);
                    qgfVar.x.preScale(f3, f2);
                    qgfVar.x.preTranslate(-0.5f, -0.5f);
                    if (z) {
                        try {
                            try {
                                qgfVar.s.a(videoFrame, qgfVar.w, qgfVar.x, qgfVar.r.surfaceWidth(), qgfVar.r.surfaceHeight(), z2, false);
                                mgf mgfVar2 = qgfVar.r;
                                EGLSurface eGLSurface2 = mgfVar2.e;
                                if (eGLSurface2 != EGL14.EGL_NO_SURFACE) {
                                    mgfVar2.c(eGLSurface2);
                                    qgfVar.s.a(videoFrame, qgfVar.w, qgfVar.x, qgfVar.r.surfaceWidth(), qgfVar.r.surfaceHeight(), z2, true);
                                    qgfVar.r.e(true);
                                    qgfVar.r.makeCurrent();
                                }
                                System.nanoTime();
                                qgfVar.r.e(false);
                                if (!qgfVar.a) {
                                    qgfVar.a = true;
                                    nm.h3(new ghb((cie) qgfVar, (byte) 18));
                                }
                            } catch (GlUtil.GlOutOfMemoryException e) {
                                Logging.e("VoIPEglRenderer", qgfVar.b + "Error while drawing frame", e);
                                qgfVar.w.d();
                                pjf pjfVar = qgfVar.s;
                                ojf ojfVar = pjfVar.d;
                                ojfVar.a = null;
                                int[] iArr = ojfVar.b;
                                if (iArr != null) {
                                    GLES20.glDeleteTextures(3, iArr, 0);
                                    ojfVar.b = null;
                                }
                                pjfVar.e = null;
                                qgfVar.M.release();
                            }
                        } finally {
                            videoFrame.release();
                        }
                    }
                    qgfVar.d(z);
                    return;
                }
            default:
                mgf mgfVar3 = qgfVar.r;
                if (mgfVar3 != null && mgfVar3.hasSurface()) {
                    qgfVar.c("clearSurface");
                    GLES20.glClearColor(0.0f, 0.0f, 0.0f, 0.0f);
                    GLES20.glClear(TLObject.FLAG_14);
                    qgfVar.r.e(false);
                }
                mgf mgfVar4 = qgfVar.r;
                if (mgfVar4 == null || (eGLSurface = mgfVar4.e) == EGL14.EGL_NO_SURFACE) {
                    return;
                }
                mgfVar4.c(eGLSurface);
                qgfVar.c("clearSurface in background");
                GLES20.glClearColor(0.0f, 0.0f, 0.0f, 0.0f);
                GLES20.glClear(TLObject.FLAG_14);
                qgfVar.r.e(true);
                qgfVar.r.makeCurrent();
                return;
        }
    }
}
