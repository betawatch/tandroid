// default package

import android.opengl.EGL14;
import android.opengl.EGLSurface;
import android.opengl.GLES20;
import org.telegram.tgnet.TLObject;
import org.webrtc.GlUtil;
import org.webrtc.Logging;
import org.webrtc.VideoFrame;

/* compiled from: r8-map-id-5de51eeb0a9f20d882ec678c342273d82081a8075cb4f410cfa24668f2c1617a */
/* loaded from: classes.dex */
public final /* synthetic */ class nrc implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ qrc b;

    public /* synthetic */ nrc(qrc qrcVar, byte b) {
        this.a = b;
        this.b = qrcVar;
    }

    @Override // java.lang.Runnable
    public final void run() {
        boolean z;
        float f;
        float f2;
        float f3;
        EGLSurface eGLSurface;
        byte b = this.a;
        qrc qrcVar = this.b;
        switch (b) {
            case 0:
                synchronized (qrcVar.y) {
                    VideoFrame videoFrame = qrcVar.E;
                    if (videoFrame == null) {
                        return;
                    }
                    qrcVar.E = null;
                    lrc lrcVar = qrcVar.r;
                    if (lrcVar == null || !lrcVar.hasSurface()) {
                        qrcVar.c("Dropping frame - No surface");
                        return;
                    }
                    synchronized (qrcVar.f) {
                        long j = qrcVar.n;
                        if (j != Long.MAX_VALUE) {
                            if (j > 0) {
                                long nanoTime = System.nanoTime();
                                long j2 = qrcVar.h;
                                if (nanoTime >= j2) {
                                    long j3 = j2 + qrcVar.n;
                                    qrcVar.h = j3;
                                    qrcVar.h = Math.max(j3, nanoTime);
                                }
                            }
                            z = true;
                        }
                        z = false;
                    }
                    System.nanoTime();
                    boolean z2 = Math.abs(qrcVar.I) == 90 || Math.abs(qrcVar.I) == 270;
                    float rotatedHeight = (z2 ? videoFrame.getRotatedHeight() : videoFrame.getRotatedWidth()) / (z2 ? videoFrame.getRotatedWidth() : videoFrame.getRotatedHeight());
                    synchronized (qrcVar.F) {
                        f = qrcVar.G;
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
                    qrcVar.x.reset();
                    qrcVar.x.preTranslate(0.5f, 0.5f);
                    qrcVar.x.preRotate(qrcVar.I);
                    qrcVar.x.preScale(qrcVar.H ? -1.0f : 1.0f, 1.0f);
                    qrcVar.x.preScale(f3, f2);
                    qrcVar.x.preTranslate(-0.5f, -0.5f);
                    if (z) {
                        try {
                            try {
                                qrcVar.s.a(videoFrame, qrcVar.w, qrcVar.x, qrcVar.r.surfaceWidth(), qrcVar.r.surfaceHeight(), z2, false);
                                lrc lrcVar2 = qrcVar.r;
                                EGLSurface eGLSurface2 = lrcVar2.e;
                                if (eGLSurface2 != EGL14.EGL_NO_SURFACE) {
                                    lrcVar2.c(eGLSurface2);
                                    qrcVar.s.a(videoFrame, qrcVar.w, qrcVar.x, qrcVar.r.surfaceWidth(), qrcVar.r.surfaceHeight(), z2, true);
                                    qrcVar.r.e(true);
                                    qrcVar.r.makeCurrent();
                                }
                                System.nanoTime();
                                qrcVar.r.e(false);
                                if (!qrcVar.a) {
                                    qrcVar.a = true;
                                    ul.e3(new rcb((sub) qrcVar, (byte) 29));
                                }
                            } catch (GlUtil.GlOutOfMemoryException e) {
                                Logging.e("VoIPEglRenderer", qrcVar.b + "Error while drawing frame", e);
                                qrcVar.w.d();
                                muc mucVar = qrcVar.s;
                                luc lucVar = mucVar.d;
                                lucVar.a = null;
                                int[] iArr = lucVar.b;
                                if (iArr != null) {
                                    GLES20.glDeleteTextures(3, iArr, 0);
                                    lucVar.b = null;
                                }
                                mucVar.e = null;
                                qrcVar.J.release();
                            }
                        } finally {
                            videoFrame.release();
                        }
                    }
                    qrcVar.d(z);
                    return;
                }
            default:
                lrc lrcVar3 = qrcVar.r;
                if (lrcVar3 != null && lrcVar3.hasSurface()) {
                    qrcVar.c("clearSurface");
                    GLES20.glClearColor(0.0f, 0.0f, 0.0f, 0.0f);
                    GLES20.glClear(TLObject.FLAG_14);
                    qrcVar.r.e(false);
                }
                lrc lrcVar4 = qrcVar.r;
                if (lrcVar4 == null || (eGLSurface = lrcVar4.e) == EGL14.EGL_NO_SURFACE) {
                    return;
                }
                lrcVar4.c(eGLSurface);
                qrcVar.c("clearSurface in background");
                GLES20.glClearColor(0.0f, 0.0f, 0.0f, 0.0f);
                GLES20.glClear(TLObject.FLAG_14);
                qrcVar.r.e(true);
                qrcVar.r.makeCurrent();
                return;
        }
    }
}
