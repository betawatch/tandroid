// default package

import android.opengl.EGL14;
import android.opengl.EGLSurface;
import android.opengl.GLES20;
import org.telegram.tgnet.TLObject;
import org.webrtc.GlUtil;
import org.webrtc.Logging;
import org.webrtc.VideoFrame;

/* compiled from: r8-map-id-95adefebf0e7cafb5e06a9f2fc60f8b44e360f7f761004b2176a9636622390f5 */
/* loaded from: classes.dex */
public final /* synthetic */ class gmc implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ jmc b;

    public /* synthetic */ gmc(jmc jmcVar, byte b) {
        this.a = b;
        this.b = jmcVar;
    }

    @Override // java.lang.Runnable
    public final void run() {
        boolean z;
        float f;
        float f2;
        float f3;
        EGLSurface eGLSurface;
        byte b = this.a;
        jmc jmcVar = this.b;
        switch (b) {
            case 0:
                synchronized (jmcVar.y) {
                    VideoFrame videoFrame = jmcVar.E;
                    if (videoFrame == null) {
                        return;
                    }
                    jmcVar.E = null;
                    emc emcVar = jmcVar.r;
                    if (emcVar == null || !emcVar.hasSurface()) {
                        jmcVar.c("Dropping frame - No surface");
                        return;
                    }
                    synchronized (jmcVar.f) {
                        long j = jmcVar.n;
                        if (j != Long.MAX_VALUE) {
                            if (j > 0) {
                                long nanoTime = System.nanoTime();
                                long j2 = jmcVar.h;
                                if (nanoTime >= j2) {
                                    long j3 = j2 + jmcVar.n;
                                    jmcVar.h = j3;
                                    jmcVar.h = Math.max(j3, nanoTime);
                                }
                            }
                            z = true;
                        }
                        z = false;
                    }
                    System.nanoTime();
                    boolean z2 = Math.abs(jmcVar.I) == 90 || Math.abs(jmcVar.I) == 270;
                    float rotatedHeight = (z2 ? videoFrame.getRotatedHeight() : videoFrame.getRotatedWidth()) / (z2 ? videoFrame.getRotatedWidth() : videoFrame.getRotatedHeight());
                    synchronized (jmcVar.F) {
                        f = jmcVar.G;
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
                    jmcVar.x.reset();
                    jmcVar.x.preTranslate(0.5f, 0.5f);
                    jmcVar.x.preRotate(jmcVar.I);
                    jmcVar.x.preScale(jmcVar.H ? -1.0f : 1.0f, 1.0f);
                    jmcVar.x.preScale(f3, f2);
                    jmcVar.x.preTranslate(-0.5f, -0.5f);
                    if (z) {
                        try {
                            try {
                                jmcVar.s.a(videoFrame, jmcVar.w, jmcVar.x, jmcVar.r.surfaceWidth(), jmcVar.r.surfaceHeight(), z2, false);
                                emc emcVar2 = jmcVar.r;
                                EGLSurface eGLSurface2 = emcVar2.e;
                                if (eGLSurface2 != EGL14.EGL_NO_SURFACE) {
                                    emcVar2.c(eGLSurface2);
                                    jmcVar.s.a(videoFrame, jmcVar.w, jmcVar.x, jmcVar.r.surfaceWidth(), jmcVar.r.surfaceHeight(), z2, true);
                                    jmcVar.r.e(true);
                                    jmcVar.r.makeCurrent();
                                }
                                System.nanoTime();
                                jmcVar.r.e(false);
                                if (!jmcVar.a) {
                                    jmcVar.a = true;
                                    gl.d3(new ibb((qpb) jmcVar, (byte) 20));
                                }
                            } catch (GlUtil.GlOutOfMemoryException e) {
                                Logging.e("VoIPEglRenderer", jmcVar.b + "Error while drawing frame", e);
                                jmcVar.w.d();
                                gpc gpcVar = jmcVar.s;
                                fpc fpcVar = gpcVar.d;
                                fpcVar.a = null;
                                int[] iArr = fpcVar.b;
                                if (iArr != null) {
                                    GLES20.glDeleteTextures(3, iArr, 0);
                                    fpcVar.b = null;
                                }
                                gpcVar.e = null;
                                jmcVar.J.release();
                            }
                        } finally {
                            videoFrame.release();
                        }
                    }
                    jmcVar.d(z);
                    return;
                }
            default:
                emc emcVar3 = jmcVar.r;
                if (emcVar3 != null && emcVar3.hasSurface()) {
                    jmcVar.c("clearSurface");
                    GLES20.glClearColor(0.0f, 0.0f, 0.0f, 0.0f);
                    GLES20.glClear(TLObject.FLAG_14);
                    jmcVar.r.e(false);
                }
                emc emcVar4 = jmcVar.r;
                if (emcVar4 == null || (eGLSurface = emcVar4.e) == EGL14.EGL_NO_SURFACE) {
                    return;
                }
                emcVar4.c(eGLSurface);
                jmcVar.c("clearSurface in background");
                GLES20.glClearColor(0.0f, 0.0f, 0.0f, 0.0f);
                GLES20.glClear(TLObject.FLAG_14);
                jmcVar.r.e(true);
                jmcVar.r.makeCurrent();
                return;
        }
    }
}
