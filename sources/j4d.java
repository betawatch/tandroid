// default package

import android.opengl.EGL14;
import android.opengl.EGLSurface;
import android.opengl.GLES20;
import org.telegram.tgnet.TLObject;
import org.webrtc.GlUtil;
import org.webrtc.Logging;
import org.webrtc.VideoFrame;

/* compiled from: r8-map-id-0fa3f9ba74c9093ab231540653aba3c6426b165421133f82afcc28c1ac56dfa3 */
/* loaded from: classes.dex */
public final /* synthetic */ class j4d implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ m4d b;

    public /* synthetic */ j4d(m4d m4dVar, byte b) {
        this.a = b;
        this.b = m4dVar;
    }

    @Override // java.lang.Runnable
    public final void run() {
        boolean z;
        float f;
        float f2;
        float f3;
        EGLSurface eGLSurface;
        byte b = this.a;
        m4d m4dVar = this.b;
        switch (b) {
            case 0:
                synchronized (m4dVar.y) {
                    VideoFrame videoFrame = m4dVar.H;
                    if (videoFrame == null) {
                        return;
                    }
                    m4dVar.H = null;
                    h4d h4dVar = m4dVar.r;
                    if (h4dVar == null || !h4dVar.hasSurface()) {
                        m4dVar.c("Dropping frame - No surface");
                        return;
                    }
                    synchronized (m4dVar.f) {
                        long j = m4dVar.n;
                        if (j != Long.MAX_VALUE) {
                            if (j > 0) {
                                long nanoTime = System.nanoTime();
                                long j2 = m4dVar.h;
                                if (nanoTime >= j2) {
                                    long j3 = j2 + m4dVar.n;
                                    m4dVar.h = j3;
                                    m4dVar.h = Math.max(j3, nanoTime);
                                }
                            }
                            z = true;
                        }
                        z = false;
                    }
                    System.nanoTime();
                    boolean z2 = Math.abs(m4dVar.L) == 90 || Math.abs(m4dVar.L) == 270;
                    float rotatedHeight = (z2 ? videoFrame.getRotatedHeight() : videoFrame.getRotatedWidth()) / (z2 ? videoFrame.getRotatedWidth() : videoFrame.getRotatedHeight());
                    synchronized (m4dVar.I) {
                        f = m4dVar.J;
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
                    m4dVar.x.reset();
                    m4dVar.x.preTranslate(0.5f, 0.5f);
                    m4dVar.x.preRotate(m4dVar.L);
                    m4dVar.x.preScale(m4dVar.K ? -1.0f : 1.0f, 1.0f);
                    m4dVar.x.preScale(f3, f2);
                    m4dVar.x.preTranslate(-0.5f, -0.5f);
                    if (z) {
                        try {
                            try {
                                m4dVar.s.a(videoFrame, m4dVar.w, m4dVar.x, m4dVar.r.surfaceWidth(), m4dVar.r.surfaceHeight(), z2, false);
                                h4d h4dVar2 = m4dVar.r;
                                EGLSurface eGLSurface2 = h4dVar2.e;
                                if (eGLSurface2 != EGL14.EGL_NO_SURFACE) {
                                    h4dVar2.c(eGLSurface2);
                                    m4dVar.s.a(videoFrame, m4dVar.w, m4dVar.x, m4dVar.r.surfaceWidth(), m4dVar.r.surfaceHeight(), z2, true);
                                    m4dVar.r.e(true);
                                    m4dVar.r.makeCurrent();
                                }
                                System.nanoTime();
                                m4dVar.r.e(false);
                                if (!m4dVar.a) {
                                    m4dVar.a = true;
                                    cm.f3(new stb((k5c) m4dVar, (byte) 12));
                                }
                            } catch (GlUtil.GlOutOfMemoryException e) {
                                Logging.e("VoIPEglRenderer", m4dVar.b + "Error while drawing frame", e);
                                m4dVar.w.d();
                                k7d k7dVar = m4dVar.s;
                                j7d j7dVar = k7dVar.d;
                                j7dVar.a = null;
                                int[] iArr = j7dVar.b;
                                if (iArr != null) {
                                    GLES20.glDeleteTextures(3, iArr, 0);
                                    j7dVar.b = null;
                                }
                                k7dVar.e = null;
                                m4dVar.M.release();
                            }
                        } finally {
                            videoFrame.release();
                        }
                    }
                    m4dVar.d(z);
                    return;
                }
            default:
                h4d h4dVar3 = m4dVar.r;
                if (h4dVar3 != null && h4dVar3.hasSurface()) {
                    m4dVar.c("clearSurface");
                    GLES20.glClearColor(0.0f, 0.0f, 0.0f, 0.0f);
                    GLES20.glClear(TLObject.FLAG_14);
                    m4dVar.r.e(false);
                }
                h4d h4dVar4 = m4dVar.r;
                if (h4dVar4 == null || (eGLSurface = h4dVar4.e) == EGL14.EGL_NO_SURFACE) {
                    return;
                }
                h4dVar4.c(eGLSurface);
                m4dVar.c("clearSurface in background");
                GLES20.glClearColor(0.0f, 0.0f, 0.0f, 0.0f);
                GLES20.glClear(TLObject.FLAG_14);
                m4dVar.r.e(true);
                m4dVar.r.makeCurrent();
                return;
        }
    }
}
