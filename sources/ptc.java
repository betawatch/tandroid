// default package

import android.opengl.EGL14;
import android.opengl.EGLSurface;
import android.opengl.GLES20;
import org.telegram.tgnet.TLObject;
import org.webrtc.GlUtil;
import org.webrtc.Logging;
import org.webrtc.VideoFrame;

/* compiled from: r8-map-id-de204de8e514c108ee2f6e7338b6926b5db625e9c88f7f03de09098394833d13 */
/* loaded from: classes.dex */
public final /* synthetic */ class ptc implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ stc b;

    public /* synthetic */ ptc(stc stcVar, byte b) {
        this.a = b;
        this.b = stcVar;
    }

    @Override // java.lang.Runnable
    public final void run() {
        boolean z;
        float f;
        float f2;
        float f3;
        EGLSurface eGLSurface;
        byte b = this.a;
        stc stcVar = this.b;
        switch (b) {
            case 0:
                synchronized (stcVar.y) {
                    VideoFrame videoFrame = stcVar.E;
                    if (videoFrame == null) {
                        return;
                    }
                    stcVar.E = null;
                    ntc ntcVar = stcVar.r;
                    if (ntcVar == null || !ntcVar.hasSurface()) {
                        stcVar.c("Dropping frame - No surface");
                        return;
                    }
                    synchronized (stcVar.f) {
                        long j = stcVar.n;
                        if (j != Long.MAX_VALUE) {
                            if (j > 0) {
                                long nanoTime = System.nanoTime();
                                long j2 = stcVar.h;
                                if (nanoTime >= j2) {
                                    long j3 = j2 + stcVar.n;
                                    stcVar.h = j3;
                                    stcVar.h = Math.max(j3, nanoTime);
                                }
                            }
                            z = true;
                        }
                        z = false;
                    }
                    System.nanoTime();
                    boolean z2 = Math.abs(stcVar.I) == 90 || Math.abs(stcVar.I) == 270;
                    float rotatedHeight = (z2 ? videoFrame.getRotatedHeight() : videoFrame.getRotatedWidth()) / (z2 ? videoFrame.getRotatedWidth() : videoFrame.getRotatedHeight());
                    synchronized (stcVar.F) {
                        f = stcVar.G;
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
                    stcVar.x.reset();
                    stcVar.x.preTranslate(0.5f, 0.5f);
                    stcVar.x.preRotate(stcVar.I);
                    stcVar.x.preScale(stcVar.H ? -1.0f : 1.0f, 1.0f);
                    stcVar.x.preScale(f3, f2);
                    stcVar.x.preTranslate(-0.5f, -0.5f);
                    if (z) {
                        try {
                            try {
                                stcVar.s.a(videoFrame, stcVar.w, stcVar.x, stcVar.r.surfaceWidth(), stcVar.r.surfaceHeight(), z2, false);
                                ntc ntcVar2 = stcVar.r;
                                EGLSurface eGLSurface2 = ntcVar2.e;
                                if (eGLSurface2 != EGL14.EGL_NO_SURFACE) {
                                    ntcVar2.c(eGLSurface2);
                                    stcVar.s.a(videoFrame, stcVar.w, stcVar.x, stcVar.r.surfaceWidth(), stcVar.r.surfaceHeight(), z2, true);
                                    stcVar.r.e(true);
                                    stcVar.r.makeCurrent();
                                }
                                System.nanoTime();
                                stcVar.r.e(false);
                                if (!stcVar.a) {
                                    stcVar.a = true;
                                    bm.f3(new vtb((xwb) stcVar, (byte) 6));
                                }
                            } catch (GlUtil.GlOutOfMemoryException e) {
                                Logging.e("VoIPEglRenderer", stcVar.b + "Error while drawing frame", e);
                                stcVar.w.d();
                                owc owcVar = stcVar.s;
                                nwc nwcVar = owcVar.d;
                                nwcVar.a = null;
                                int[] iArr = nwcVar.b;
                                if (iArr != null) {
                                    GLES20.glDeleteTextures(3, iArr, 0);
                                    nwcVar.b = null;
                                }
                                owcVar.e = null;
                                stcVar.J.release();
                            }
                        } finally {
                            videoFrame.release();
                        }
                    }
                    stcVar.d(z);
                    return;
                }
            default:
                ntc ntcVar3 = stcVar.r;
                if (ntcVar3 != null && ntcVar3.hasSurface()) {
                    stcVar.c("clearSurface");
                    GLES20.glClearColor(0.0f, 0.0f, 0.0f, 0.0f);
                    GLES20.glClear(TLObject.FLAG_14);
                    stcVar.r.e(false);
                }
                ntc ntcVar4 = stcVar.r;
                if (ntcVar4 == null || (eGLSurface = ntcVar4.e) == EGL14.EGL_NO_SURFACE) {
                    return;
                }
                ntcVar4.c(eGLSurface);
                stcVar.c("clearSurface in background");
                GLES20.glClearColor(0.0f, 0.0f, 0.0f, 0.0f);
                GLES20.glClear(TLObject.FLAG_14);
                stcVar.r.e(true);
                stcVar.r.makeCurrent();
                return;
        }
    }
}
