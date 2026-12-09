// default package

import android.opengl.EGL14;
import android.opengl.EGLSurface;
import android.opengl.GLES20;
import org.telegram.tgnet.TLObject;
import org.webrtc.GlUtil;
import org.webrtc.Logging;
import org.webrtc.VideoFrame;

/* compiled from: r8-map-id-2882c56c2681cca8c5a942a8cc515cbd2f69c83239845e3cb1eab634ed9e4eb9 */
/* loaded from: classes.dex */
public final /* synthetic */ class fsc implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ isc b;

    public /* synthetic */ fsc(isc iscVar, byte b) {
        this.a = b;
        this.b = iscVar;
    }

    @Override // java.lang.Runnable
    public final void run() {
        boolean z;
        float f;
        float f2;
        float f3;
        EGLSurface eGLSurface;
        byte b = this.a;
        isc iscVar = this.b;
        switch (b) {
            case 0:
                synchronized (iscVar.y) {
                    VideoFrame videoFrame = iscVar.E;
                    if (videoFrame == null) {
                        return;
                    }
                    iscVar.E = null;
                    esc escVar = iscVar.r;
                    if (escVar == null || !escVar.hasSurface()) {
                        iscVar.c("Dropping frame - No surface");
                        return;
                    }
                    synchronized (iscVar.f) {
                        long j = iscVar.n;
                        if (j != Long.MAX_VALUE) {
                            if (j > 0) {
                                long nanoTime = System.nanoTime();
                                long j2 = iscVar.h;
                                if (nanoTime >= j2) {
                                    long j3 = j2 + iscVar.n;
                                    iscVar.h = j3;
                                    iscVar.h = Math.max(j3, nanoTime);
                                }
                            }
                            z = true;
                        }
                        z = false;
                    }
                    System.nanoTime();
                    boolean z2 = Math.abs(iscVar.I) == 90 || Math.abs(iscVar.I) == 270;
                    float rotatedHeight = (z2 ? videoFrame.getRotatedHeight() : videoFrame.getRotatedWidth()) / (z2 ? videoFrame.getRotatedWidth() : videoFrame.getRotatedHeight());
                    synchronized (iscVar.F) {
                        f = iscVar.G;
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
                    iscVar.x.reset();
                    iscVar.x.preTranslate(0.5f, 0.5f);
                    iscVar.x.preRotate(iscVar.I);
                    iscVar.x.preScale(iscVar.H ? -1.0f : 1.0f, 1.0f);
                    iscVar.x.preScale(f3, f2);
                    iscVar.x.preTranslate(-0.5f, -0.5f);
                    if (z) {
                        try {
                            try {
                                iscVar.s.a(videoFrame, iscVar.w, iscVar.x, iscVar.r.surfaceWidth(), iscVar.r.surfaceHeight(), z2, false);
                                esc escVar2 = iscVar.r;
                                EGLSurface eGLSurface2 = escVar2.e;
                                if (eGLSurface2 != EGL14.EGL_NO_SURFACE) {
                                    escVar2.c(eGLSurface2);
                                    iscVar.s.a(videoFrame, iscVar.w, iscVar.x, iscVar.r.surfaceWidth(), iscVar.r.surfaceHeight(), z2, true);
                                    iscVar.r.e(true);
                                    iscVar.r.makeCurrent();
                                }
                                System.nanoTime();
                                iscVar.r.e(false);
                                if (!iscVar.a) {
                                    iscVar.a = true;
                                    bm.f3(new psb((ovb) iscVar, (byte) 5));
                                }
                            } catch (GlUtil.GlOutOfMemoryException e) {
                                Logging.e("VoIPEglRenderer", iscVar.b + "Error while drawing frame", e);
                                iscVar.w.d();
                                evc evcVar = iscVar.s;
                                dvc dvcVar = evcVar.d;
                                dvcVar.a = null;
                                int[] iArr = dvcVar.b;
                                if (iArr != null) {
                                    GLES20.glDeleteTextures(3, iArr, 0);
                                    dvcVar.b = null;
                                }
                                evcVar.e = null;
                                iscVar.J.release();
                            }
                        } finally {
                            videoFrame.release();
                        }
                    }
                    iscVar.d(z);
                    return;
                }
            default:
                esc escVar3 = iscVar.r;
                if (escVar3 != null && escVar3.hasSurface()) {
                    iscVar.c("clearSurface");
                    GLES20.glClearColor(0.0f, 0.0f, 0.0f, 0.0f);
                    GLES20.glClear(TLObject.FLAG_14);
                    iscVar.r.e(false);
                }
                esc escVar4 = iscVar.r;
                if (escVar4 == null || (eGLSurface = escVar4.e) == EGL14.EGL_NO_SURFACE) {
                    return;
                }
                escVar4.c(eGLSurface);
                iscVar.c("clearSurface in background");
                GLES20.glClearColor(0.0f, 0.0f, 0.0f, 0.0f);
                GLES20.glClear(TLObject.FLAG_14);
                iscVar.r.e(true);
                iscVar.r.makeCurrent();
                return;
        }
    }
}
