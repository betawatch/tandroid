// default package

import android.opengl.EGL14;
import android.opengl.EGLSurface;
import android.opengl.GLES20;
import org.telegram.tgnet.TLObject;
import org.webrtc.GlUtil;
import org.webrtc.Logging;
import org.webrtc.VideoFrame;

/* compiled from: r8-map-id-966ff092c166fcf646599837fc6418284695b081f7ae8b15f032729deb3f92b2 */
/* loaded from: classes.dex */
public final /* synthetic */ class hxc implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ kxc b;

    public /* synthetic */ hxc(kxc kxcVar, byte b) {
        this.a = b;
        this.b = kxcVar;
    }

    @Override // java.lang.Runnable
    public final void run() {
        boolean z;
        float f;
        float f2;
        float f3;
        EGLSurface eGLSurface;
        byte b = this.a;
        kxc kxcVar = this.b;
        switch (b) {
            case 0:
                synchronized (kxcVar.y) {
                    VideoFrame videoFrame = kxcVar.E;
                    if (videoFrame == null) {
                        return;
                    }
                    kxcVar.E = null;
                    gxc gxcVar = kxcVar.r;
                    if (gxcVar == null || !gxcVar.hasSurface()) {
                        kxcVar.c("Dropping frame - No surface");
                        return;
                    }
                    synchronized (kxcVar.f) {
                        long j = kxcVar.n;
                        if (j != Long.MAX_VALUE) {
                            if (j > 0) {
                                long nanoTime = System.nanoTime();
                                long j2 = kxcVar.h;
                                if (nanoTime >= j2) {
                                    long j3 = j2 + kxcVar.n;
                                    kxcVar.h = j3;
                                    kxcVar.h = Math.max(j3, nanoTime);
                                }
                            }
                            z = true;
                        }
                        z = false;
                    }
                    System.nanoTime();
                    boolean z2 = Math.abs(kxcVar.I) == 90 || Math.abs(kxcVar.I) == 270;
                    float rotatedHeight = (z2 ? videoFrame.getRotatedHeight() : videoFrame.getRotatedWidth()) / (z2 ? videoFrame.getRotatedWidth() : videoFrame.getRotatedHeight());
                    synchronized (kxcVar.F) {
                        f = kxcVar.G;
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
                    kxcVar.x.reset();
                    kxcVar.x.preTranslate(0.5f, 0.5f);
                    kxcVar.x.preRotate(kxcVar.I);
                    kxcVar.x.preScale(kxcVar.H ? -1.0f : 1.0f, 1.0f);
                    kxcVar.x.preScale(f3, f2);
                    kxcVar.x.preTranslate(-0.5f, -0.5f);
                    if (z) {
                        try {
                            try {
                                kxcVar.s.a(videoFrame, kxcVar.w, kxcVar.x, kxcVar.r.surfaceWidth(), kxcVar.r.surfaceHeight(), z2, false);
                                gxc gxcVar2 = kxcVar.r;
                                EGLSurface eGLSurface2 = gxcVar2.e;
                                if (eGLSurface2 != EGL14.EGL_NO_SURFACE) {
                                    gxcVar2.c(eGLSurface2);
                                    kxcVar.s.a(videoFrame, kxcVar.w, kxcVar.x, kxcVar.r.surfaceWidth(), kxcVar.r.surfaceHeight(), z2, true);
                                    kxcVar.r.e(true);
                                    kxcVar.r.makeCurrent();
                                }
                                System.nanoTime();
                                kxcVar.r.e(false);
                                if (!kxcVar.a) {
                                    kxcVar.a = true;
                                    bm.g3(new eyb((pzb) kxcVar, (byte) 4));
                                }
                            } catch (GlUtil.GlOutOfMemoryException e) {
                                Logging.e("VoIPEglRenderer", kxcVar.b + "Error while drawing frame", e);
                                kxcVar.w.d();
                                i0d i0dVar = kxcVar.s;
                                h0d h0dVar = i0dVar.d;
                                h0dVar.a = null;
                                int[] iArr = h0dVar.b;
                                if (iArr != null) {
                                    GLES20.glDeleteTextures(3, iArr, 0);
                                    h0dVar.b = null;
                                }
                                i0dVar.e = null;
                                kxcVar.J.release();
                            }
                        } finally {
                            videoFrame.release();
                        }
                    }
                    kxcVar.d(z);
                    return;
                }
            default:
                gxc gxcVar3 = kxcVar.r;
                if (gxcVar3 != null && gxcVar3.hasSurface()) {
                    kxcVar.c("clearSurface");
                    GLES20.glClearColor(0.0f, 0.0f, 0.0f, 0.0f);
                    GLES20.glClear(TLObject.FLAG_14);
                    kxcVar.r.e(false);
                }
                gxc gxcVar4 = kxcVar.r;
                if (gxcVar4 == null || (eGLSurface = gxcVar4.e) == EGL14.EGL_NO_SURFACE) {
                    return;
                }
                gxcVar4.c(eGLSurface);
                kxcVar.c("clearSurface in background");
                GLES20.glClearColor(0.0f, 0.0f, 0.0f, 0.0f);
                GLES20.glClear(TLObject.FLAG_14);
                kxcVar.r.e(true);
                kxcVar.r.makeCurrent();
                return;
        }
    }
}
