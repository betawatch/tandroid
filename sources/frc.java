// default package

import android.opengl.EGL14;
import android.opengl.EGLSurface;
import android.opengl.GLES20;
import org.telegram.tgnet.TLObject;
import org.webrtc.GlUtil;
import org.webrtc.Logging;
import org.webrtc.VideoFrame;

/* compiled from: r8-map-id-e84016baf83ee6cb55ff22501fdcc2c2e94f3fd00bd2ab1c2437e097524e6461 */
/* loaded from: classes.dex */
public final /* synthetic */ class frc implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ irc b;

    public /* synthetic */ frc(irc ircVar, byte b) {
        this.a = b;
        this.b = ircVar;
    }

    @Override // java.lang.Runnable
    public final void run() {
        boolean z;
        float f;
        float f2;
        float f3;
        EGLSurface eGLSurface;
        byte b = this.a;
        irc ircVar = this.b;
        switch (b) {
            case 0:
                synchronized (ircVar.y) {
                    VideoFrame videoFrame = ircVar.E;
                    if (videoFrame == null) {
                        return;
                    }
                    ircVar.E = null;
                    erc ercVar = ircVar.r;
                    if (ercVar == null || !ercVar.hasSurface()) {
                        ircVar.c("Dropping frame - No surface");
                        return;
                    }
                    synchronized (ircVar.f) {
                        long j = ircVar.n;
                        if (j != Long.MAX_VALUE) {
                            if (j > 0) {
                                long nanoTime = System.nanoTime();
                                long j2 = ircVar.h;
                                if (nanoTime >= j2) {
                                    long j3 = j2 + ircVar.n;
                                    ircVar.h = j3;
                                    ircVar.h = Math.max(j3, nanoTime);
                                }
                            }
                            z = true;
                        }
                        z = false;
                    }
                    System.nanoTime();
                    boolean z2 = Math.abs(ircVar.I) == 90 || Math.abs(ircVar.I) == 270;
                    float rotatedHeight = (z2 ? videoFrame.getRotatedHeight() : videoFrame.getRotatedWidth()) / (z2 ? videoFrame.getRotatedWidth() : videoFrame.getRotatedHeight());
                    synchronized (ircVar.F) {
                        f = ircVar.G;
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
                    ircVar.x.reset();
                    ircVar.x.preTranslate(0.5f, 0.5f);
                    ircVar.x.preRotate(ircVar.I);
                    ircVar.x.preScale(ircVar.H ? -1.0f : 1.0f, 1.0f);
                    ircVar.x.preScale(f3, f2);
                    ircVar.x.preTranslate(-0.5f, -0.5f);
                    if (z) {
                        try {
                            try {
                                ircVar.s.a(videoFrame, ircVar.w, ircVar.x, ircVar.r.surfaceWidth(), ircVar.r.surfaceHeight(), z2, false);
                                erc ercVar2 = ircVar.r;
                                EGLSurface eGLSurface2 = ercVar2.e;
                                if (eGLSurface2 != EGL14.EGL_NO_SURFACE) {
                                    ercVar2.c(eGLSurface2);
                                    ircVar.s.a(videoFrame, ircVar.w, ircVar.x, ircVar.r.surfaceWidth(), ircVar.r.surfaceHeight(), z2, true);
                                    ircVar.r.e(true);
                                    ircVar.r.makeCurrent();
                                }
                                System.nanoTime();
                                ircVar.r.e(false);
                                if (!ircVar.a) {
                                    ircVar.a = true;
                                    pl.e3(new icb((lub) ircVar, (byte) 29));
                                }
                            } catch (GlUtil.GlOutOfMemoryException e) {
                                Logging.e("VoIPEglRenderer", ircVar.b + "Error while drawing frame", e);
                                ircVar.w.d();
                                fuc fucVar = ircVar.s;
                                euc eucVar = fucVar.d;
                                eucVar.a = null;
                                int[] iArr = eucVar.b;
                                if (iArr != null) {
                                    GLES20.glDeleteTextures(3, iArr, 0);
                                    eucVar.b = null;
                                }
                                fucVar.e = null;
                                ircVar.J.release();
                            }
                        } finally {
                            videoFrame.release();
                        }
                    }
                    ircVar.d(z);
                    return;
                }
            default:
                erc ercVar3 = ircVar.r;
                if (ercVar3 != null && ercVar3.hasSurface()) {
                    ircVar.c("clearSurface");
                    GLES20.glClearColor(0.0f, 0.0f, 0.0f, 0.0f);
                    GLES20.glClear(TLObject.FLAG_14);
                    ircVar.r.e(false);
                }
                erc ercVar4 = ircVar.r;
                if (ercVar4 == null || (eGLSurface = ercVar4.e) == EGL14.EGL_NO_SURFACE) {
                    return;
                }
                ercVar4.c(eGLSurface);
                ircVar.c("clearSurface in background");
                GLES20.glClearColor(0.0f, 0.0f, 0.0f, 0.0f);
                GLES20.glClear(TLObject.FLAG_14);
                ircVar.r.e(true);
                ircVar.r.makeCurrent();
                return;
        }
    }
}
