// default package

import android.opengl.EGL14;
import android.opengl.EGLSurface;
import android.opengl.GLES20;
import org.telegram.tgnet.TLObject;
import org.webrtc.GlUtil;
import org.webrtc.Logging;
import org.webrtc.VideoFrame;

/* compiled from: r8-map-id-b78054911641fad130f3384c0752c0d0afc6b436e2fd9729f87b5acaecd66c86 */
/* loaded from: classes.dex */
public final /* synthetic */ class buc implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ euc b;

    public /* synthetic */ buc(euc eucVar, byte b) {
        this.a = b;
        this.b = eucVar;
    }

    @Override // java.lang.Runnable
    public final void run() {
        boolean z;
        float f;
        float f2;
        float f3;
        EGLSurface eGLSurface;
        byte b = this.a;
        euc eucVar = this.b;
        switch (b) {
            case 0:
                synchronized (eucVar.y) {
                    VideoFrame videoFrame = eucVar.E;
                    if (videoFrame == null) {
                        return;
                    }
                    eucVar.E = null;
                    ztc ztcVar = eucVar.r;
                    if (ztcVar == null || !ztcVar.hasSurface()) {
                        eucVar.c("Dropping frame - No surface");
                        return;
                    }
                    synchronized (eucVar.f) {
                        long j = eucVar.n;
                        if (j != Long.MAX_VALUE) {
                            if (j > 0) {
                                long nanoTime = System.nanoTime();
                                long j2 = eucVar.h;
                                if (nanoTime >= j2) {
                                    long j3 = j2 + eucVar.n;
                                    eucVar.h = j3;
                                    eucVar.h = Math.max(j3, nanoTime);
                                }
                            }
                            z = true;
                        }
                        z = false;
                    }
                    System.nanoTime();
                    boolean z2 = Math.abs(eucVar.I) == 90 || Math.abs(eucVar.I) == 270;
                    float rotatedHeight = (z2 ? videoFrame.getRotatedHeight() : videoFrame.getRotatedWidth()) / (z2 ? videoFrame.getRotatedWidth() : videoFrame.getRotatedHeight());
                    synchronized (eucVar.F) {
                        f = eucVar.G;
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
                    eucVar.x.reset();
                    eucVar.x.preTranslate(0.5f, 0.5f);
                    eucVar.x.preRotate(eucVar.I);
                    eucVar.x.preScale(eucVar.H ? -1.0f : 1.0f, 1.0f);
                    eucVar.x.preScale(f3, f2);
                    eucVar.x.preTranslate(-0.5f, -0.5f);
                    if (z) {
                        try {
                            try {
                                eucVar.s.a(videoFrame, eucVar.w, eucVar.x, eucVar.r.surfaceWidth(), eucVar.r.surfaceHeight(), z2, false);
                                ztc ztcVar2 = eucVar.r;
                                EGLSurface eGLSurface2 = ztcVar2.e;
                                if (eGLSurface2 != EGL14.EGL_NO_SURFACE) {
                                    ztcVar2.c(eGLSurface2);
                                    eucVar.s.a(videoFrame, eucVar.w, eucVar.x, eucVar.r.surfaceWidth(), eucVar.r.surfaceHeight(), z2, true);
                                    eucVar.r.e(true);
                                    eucVar.r.makeCurrent();
                                }
                                System.nanoTime();
                                eucVar.r.e(false);
                                if (!eucVar.a) {
                                    eucVar.a = true;
                                    bm.f3(new wrb((ixb) eucVar, (byte) 7));
                                }
                            } catch (GlUtil.GlOutOfMemoryException e) {
                                Logging.e("VoIPEglRenderer", eucVar.b + "Error while drawing frame", e);
                                eucVar.w.d();
                                bxc bxcVar = eucVar.s;
                                axc axcVar = bxcVar.d;
                                axcVar.a = null;
                                int[] iArr = axcVar.b;
                                if (iArr != null) {
                                    GLES20.glDeleteTextures(3, iArr, 0);
                                    axcVar.b = null;
                                }
                                bxcVar.e = null;
                                eucVar.J.release();
                            }
                        } finally {
                            videoFrame.release();
                        }
                    }
                    eucVar.d(z);
                    return;
                }
            default:
                ztc ztcVar3 = eucVar.r;
                if (ztcVar3 != null && ztcVar3.hasSurface()) {
                    eucVar.c("clearSurface");
                    GLES20.glClearColor(0.0f, 0.0f, 0.0f, 0.0f);
                    GLES20.glClear(TLObject.FLAG_14);
                    eucVar.r.e(false);
                }
                ztc ztcVar4 = eucVar.r;
                if (ztcVar4 == null || (eGLSurface = ztcVar4.e) == EGL14.EGL_NO_SURFACE) {
                    return;
                }
                ztcVar4.c(eGLSurface);
                eucVar.c("clearSurface in background");
                GLES20.glClearColor(0.0f, 0.0f, 0.0f, 0.0f);
                GLES20.glClear(TLObject.FLAG_14);
                eucVar.r.e(true);
                eucVar.r.makeCurrent();
                return;
        }
    }
}
