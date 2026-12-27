// default package

import android.opengl.EGL14;
import android.opengl.EGLSurface;
import android.opengl.GLES20;
import org.telegram.tgnet.TLObject;
import org.webrtc.GlUtil;
import org.webrtc.Logging;
import org.webrtc.VideoFrame;

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes.dex */
public final /* synthetic */ class joe implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ moe b;

    public /* synthetic */ joe(moe moeVar, byte b) {
        this.a = b;
        this.b = moeVar;
    }

    @Override // java.lang.Runnable
    public final void run() {
        boolean z;
        float f;
        float f2;
        float f3;
        EGLSurface eGLSurface;
        byte b = this.a;
        moe moeVar = this.b;
        switch (b) {
            case 0:
                synchronized (moeVar.y) {
                    VideoFrame videoFrame = moeVar.H;
                    if (videoFrame == null) {
                        return;
                    }
                    moeVar.H = null;
                    ioe ioeVar = moeVar.r;
                    if (ioeVar == null || !ioeVar.hasSurface()) {
                        moeVar.c("Dropping frame - No surface");
                        return;
                    }
                    synchronized (moeVar.f) {
                        long j = moeVar.n;
                        if (j != Long.MAX_VALUE) {
                            if (j > 0) {
                                long nanoTime = System.nanoTime();
                                long j2 = moeVar.h;
                                if (nanoTime >= j2) {
                                    long j3 = j2 + moeVar.n;
                                    moeVar.h = j3;
                                    moeVar.h = Math.max(j3, nanoTime);
                                }
                            }
                            z = true;
                        }
                        z = false;
                    }
                    System.nanoTime();
                    boolean z2 = Math.abs(moeVar.L) == 90 || Math.abs(moeVar.L) == 270;
                    float rotatedHeight = (z2 ? videoFrame.getRotatedHeight() : videoFrame.getRotatedWidth()) / (z2 ? videoFrame.getRotatedWidth() : videoFrame.getRotatedHeight());
                    synchronized (moeVar.I) {
                        f = moeVar.J;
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
                    moeVar.x.reset();
                    moeVar.x.preTranslate(0.5f, 0.5f);
                    moeVar.x.preRotate(moeVar.L);
                    moeVar.x.preScale(moeVar.K ? -1.0f : 1.0f, 1.0f);
                    moeVar.x.preScale(f3, f2);
                    moeVar.x.preTranslate(-0.5f, -0.5f);
                    if (z) {
                        try {
                            try {
                                moeVar.s.a(videoFrame, moeVar.w, moeVar.x, moeVar.r.surfaceWidth(), moeVar.r.surfaceHeight(), z2, false);
                                ioe ioeVar2 = moeVar.r;
                                EGLSurface eGLSurface2 = ioeVar2.e;
                                if (eGLSurface2 != EGL14.EGL_NO_SURFACE) {
                                    ioeVar2.c(eGLSurface2);
                                    moeVar.s.a(videoFrame, moeVar.w, moeVar.x, moeVar.r.surfaceWidth(), moeVar.r.surfaceHeight(), z2, true);
                                    moeVar.r.e(true);
                                    moeVar.r.makeCurrent();
                                }
                                System.nanoTime();
                                moeVar.r.e(false);
                                if (!moeVar.a) {
                                    moeVar.a = true;
                                    an.h3(new ptb((hpd) moeVar, (byte) 15));
                                }
                            } catch (GlUtil.GlOutOfMemoryException e) {
                                Logging.e("VoIPEglRenderer", moeVar.b + "Error while drawing frame", e);
                                moeVar.w.d();
                                ore oreVar = moeVar.s;
                                nre nreVar = oreVar.d;
                                nreVar.a = null;
                                int[] iArr = nreVar.b;
                                if (iArr != null) {
                                    GLES20.glDeleteTextures(3, iArr, 0);
                                    nreVar.b = null;
                                }
                                oreVar.e = null;
                                moeVar.M.release();
                            }
                        } finally {
                            videoFrame.release();
                        }
                    }
                    moeVar.d(z);
                    return;
                }
            default:
                ioe ioeVar3 = moeVar.r;
                if (ioeVar3 != null && ioeVar3.hasSurface()) {
                    moeVar.c("clearSurface");
                    GLES20.glClearColor(0.0f, 0.0f, 0.0f, 0.0f);
                    GLES20.glClear(TLObject.FLAG_14);
                    moeVar.r.e(false);
                }
                ioe ioeVar4 = moeVar.r;
                if (ioeVar4 == null || (eGLSurface = ioeVar4.e) == EGL14.EGL_NO_SURFACE) {
                    return;
                }
                ioeVar4.c(eGLSurface);
                moeVar.c("clearSurface in background");
                GLES20.glClearColor(0.0f, 0.0f, 0.0f, 0.0f);
                GLES20.glClear(TLObject.FLAG_14);
                moeVar.r.e(true);
                moeVar.r.makeCurrent();
                return;
        }
    }
}
