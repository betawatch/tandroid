// default package

import android.opengl.EGL14;
import android.opengl.EGLSurface;
import android.opengl.GLES20;
import org.telegram.tgnet.TLObject;
import org.webrtc.GlUtil;
import org.webrtc.Logging;
import org.webrtc.VideoFrame;

/* compiled from: r8-map-id-b7ab7978c5247e0ba4008a25dbc657d01230195c7ee0560c9ee47190a62151a4 */
/* loaded from: classes.dex */
public final /* synthetic */ class soc implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ voc b;

    public /* synthetic */ soc(voc vocVar, byte b) {
        this.a = b;
        this.b = vocVar;
    }

    @Override // java.lang.Runnable
    public final void run() {
        boolean z;
        float f;
        float f2;
        float f3;
        EGLSurface eGLSurface;
        byte b = this.a;
        voc vocVar = this.b;
        switch (b) {
            case 0:
                synchronized (vocVar.y) {
                    VideoFrame videoFrame = vocVar.E;
                    if (videoFrame == null) {
                        return;
                    }
                    vocVar.E = null;
                    qoc qocVar = vocVar.r;
                    if (qocVar == null || !qocVar.hasSurface()) {
                        vocVar.c("Dropping frame - No surface");
                        return;
                    }
                    synchronized (vocVar.f) {
                        long j = vocVar.n;
                        if (j != Long.MAX_VALUE) {
                            if (j > 0) {
                                long nanoTime = System.nanoTime();
                                long j2 = vocVar.h;
                                if (nanoTime >= j2) {
                                    long j3 = j2 + vocVar.n;
                                    vocVar.h = j3;
                                    vocVar.h = Math.max(j3, nanoTime);
                                }
                            }
                            z = true;
                        }
                        z = false;
                    }
                    System.nanoTime();
                    boolean z2 = Math.abs(vocVar.I) == 90 || Math.abs(vocVar.I) == 270;
                    float rotatedHeight = (z2 ? videoFrame.getRotatedHeight() : videoFrame.getRotatedWidth()) / (z2 ? videoFrame.getRotatedWidth() : videoFrame.getRotatedHeight());
                    synchronized (vocVar.F) {
                        f = vocVar.G;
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
                    vocVar.x.reset();
                    vocVar.x.preTranslate(0.5f, 0.5f);
                    vocVar.x.preRotate(vocVar.I);
                    vocVar.x.preScale(vocVar.H ? -1.0f : 1.0f, 1.0f);
                    vocVar.x.preScale(f3, f2);
                    vocVar.x.preTranslate(-0.5f, -0.5f);
                    if (z) {
                        try {
                            try {
                                vocVar.s.a(videoFrame, vocVar.w, vocVar.x, vocVar.r.surfaceWidth(), vocVar.r.surfaceHeight(), z2, false);
                                qoc qocVar2 = vocVar.r;
                                EGLSurface eGLSurface2 = qocVar2.e;
                                if (eGLSurface2 != EGL14.EGL_NO_SURFACE) {
                                    qocVar2.c(eGLSurface2);
                                    vocVar.s.a(videoFrame, vocVar.w, vocVar.x, vocVar.r.surfaceWidth(), vocVar.r.surfaceHeight(), z2, true);
                                    vocVar.r.e(true);
                                    vocVar.r.makeCurrent();
                                }
                                System.nanoTime();
                                vocVar.r.e(false);
                                if (!vocVar.a) {
                                    vocVar.a = true;
                                    gl.d3(new ubb((dsb) vocVar, (byte) 23));
                                }
                            } catch (GlUtil.GlOutOfMemoryException e) {
                                Logging.e("VoIPEglRenderer", vocVar.b + "Error while drawing frame", e);
                                vocVar.w.d();
                                trc trcVar = vocVar.s;
                                src srcVar = trcVar.d;
                                srcVar.a = null;
                                int[] iArr = srcVar.b;
                                if (iArr != null) {
                                    GLES20.glDeleteTextures(3, iArr, 0);
                                    srcVar.b = null;
                                }
                                trcVar.e = null;
                                vocVar.J.release();
                            }
                        } finally {
                            videoFrame.release();
                        }
                    }
                    vocVar.d(z);
                    return;
                }
            default:
                qoc qocVar3 = vocVar.r;
                if (qocVar3 != null && qocVar3.hasSurface()) {
                    vocVar.c("clearSurface");
                    GLES20.glClearColor(0.0f, 0.0f, 0.0f, 0.0f);
                    GLES20.glClear(TLObject.FLAG_14);
                    vocVar.r.e(false);
                }
                qoc qocVar4 = vocVar.r;
                if (qocVar4 == null || (eGLSurface = qocVar4.e) == EGL14.EGL_NO_SURFACE) {
                    return;
                }
                qocVar4.c(eGLSurface);
                vocVar.c("clearSurface in background");
                GLES20.glClearColor(0.0f, 0.0f, 0.0f, 0.0f);
                GLES20.glClear(TLObject.FLAG_14);
                vocVar.r.e(true);
                vocVar.r.makeCurrent();
                return;
        }
    }
}
