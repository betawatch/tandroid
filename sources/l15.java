// default package

import android.graphics.SurfaceTexture;
import android.opengl.GLUtils;
import javax.microedition.khronos.egl.EGL10;
import javax.microedition.khronos.egl.EGLConfig;
import javax.microedition.khronos.egl.EGLContext;
import javax.microedition.khronos.egl.EGLDisplay;
import javax.microedition.khronos.egl.EGLSurface;
import javax.microedition.khronos.opengles.GL10;

/* compiled from: r8-map-id-0fa3f9ba74c9093ab231540653aba3c6426b165421133f82afcc28c1ac56dfa3 */
/* loaded from: classes2.dex */
public final class l15 extends Thread {
    public final SurfaceTexture a;
    public volatile boolean b;
    public boolean c;
    public final /* synthetic */ m15 d;

    public l15(m15 m15Var, SurfaceTexture surfaceTexture) {
        this.d = m15Var;
        this.a = surfaceTexture;
    }

    public final void a() {
        m15 m15Var;
        b15 b15Var;
        m15 m15Var2 = this.d;
        EGL10 egl10 = (EGL10) EGLContext.getEGL();
        m15Var2.r = egl10;
        EGLDisplay eglGetDisplay = egl10.eglGetDisplay(EGL10.EGL_DEFAULT_DISPLAY);
        m15Var2.f = eglGetDisplay;
        EGLDisplay eGLDisplay = EGL10.EGL_NO_DISPLAY;
        EGL10 egl102 = m15Var2.r;
        if (eglGetDisplay == eGLDisplay) {
            nhc.q(GLUtils.getEGLErrorString(egl102.eglGetError()), "eglGetDisplay failed ");
            return;
        }
        if (!egl102.eglInitialize(eglGetDisplay, new int[2])) {
            nhc.q(GLUtils.getEGLErrorString(m15Var2.r.eglGetError()), "eglInitialize failed ");
            return;
        }
        byte b = 1;
        int[] iArr = new int[1];
        EGLConfig[] eGLConfigArr = new EGLConfig[1];
        int[] iArr2 = w84.l(m15Var2.getContext()).i() ? new int[]{12324, 8, 12323, 8, 12322, 8, 12321, 8, 12325, 16, 12344} : new int[]{12352, 4, 12324, 8, 12323, 8, 12322, 8, 12321, 8, 12325, 16, 12326, 0, 12338, 1, 12337, m15Var2.getMsaaSamples(), 12344};
        m15Var2.s = null;
        if (!w84.l(m15Var2.getContext()).i() && m15Var2.r.eglChooseConfig(m15Var2.f, iArr2, eGLConfigArr, 1, iArr) && iArr[0] != 0) {
            m15Var2.s = eGLConfigArr[0];
        } else if (!m15Var2.r.eglChooseConfig(m15Var2.f, new int[]{12352, 4, 12324, 8, 12323, 8, 12322, 8, 12321, 8, 12325, 16, 12326, 0, 12344}, eGLConfigArr, 1, iArr)) {
            dz1.c(GLUtils.getEGLErrorString(m15Var2.r.eglGetError()), "eglChooseConfig failed ");
            return;
        } else if (iArr[0] > 0) {
            m15Var2.s = eGLConfigArr[0];
        }
        EGLConfig eGLConfig = m15Var2.s;
        if (eGLConfig == null) {
            cq4.i("eglConfig not initialized");
            return;
        }
        int i = m15Var2.W == 4 ? 3 : 2;
        EGL10 egl103 = m15Var2.r;
        EGLDisplay eGLDisplay2 = m15Var2.f;
        EGLContext eGLContext = EGL10.EGL_NO_CONTEXT;
        EGLContext eglCreateContext = egl103.eglCreateContext(eGLDisplay2, eGLConfig, eGLContext, new int[]{12440, i, 12344});
        m15Var2.n = eglCreateContext;
        if (eglCreateContext == null || eglCreateContext == eGLContext) {
            hpd.f(m15Var2.r.eglGetError(), "eglCreateContext failed: ");
            return;
        }
        m15Var2.c();
        m15Var2.h = m15Var2.r.eglCreateWindowSurface(m15Var2.f, m15Var2.s, m15Var2.c, null);
        m15Var2.c();
        EGLSurface eGLSurface = m15Var2.h;
        if (eGLSurface == null || eGLSurface == EGL10.EGL_NO_SURFACE) {
            int eglGetError = m15Var2.r.eglGetError();
            if (eglGetError != 12299) {
                nhc.q(GLUtils.getEGLErrorString(eglGetError), "eglCreateWindowSurface failed ");
                return;
            }
            pj4.d("eglCreateWindowSurface returned EGL10.EGL_BAD_NATIVE_WINDOW");
        } else if (!m15Var2.r.eglMakeCurrent(m15Var2.f, eGLSurface, eGLSurface, m15Var2.n)) {
            nhc.q(GLUtils.getEGLErrorString(m15Var2.r.eglGetError()), "eglMakeCurrent failed ");
            return;
        } else {
            m15Var2.c();
            m15Var2.w = (GL10) m15Var2.n.getGL();
            m15Var2.c();
        }
        this.d.d();
        long nanoTime = System.nanoTime();
        while (!this.b) {
            synchronized (this.d) {
                if (this.d.L && (b15Var = (m15Var = this.d).b) != null) {
                    m15Var.f(b15Var);
                    this.d.L = false;
                }
            }
            m15 m15Var3 = this.d;
            if (m15Var3.b != null && !m15Var3.K) {
                long nanoTime2 = System.nanoTime();
                this.d.e((nanoTime2 - nanoTime) / 1.0E9f);
                if (!this.c) {
                    this.c = true;
                    cm.f3(new k15(this, b));
                }
                nanoTime = nanoTime2;
            }
            try {
                m15 m15Var4 = this.d;
                if (m15Var4.b == null || m15Var4.K) {
                    Thread.sleep(100L);
                } else {
                    long nanoTime3 = this.d.x - (System.nanoTime() - nanoTime);
                    if (nanoTime3 > 0) {
                        Thread.sleep(nanoTime3 / 1000000, (int) (nanoTime3 % 1000000));
                    }
                }
            } catch (InterruptedException unused) {
            }
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r4v4, types: [m15] */
    @Override // java.lang.Thread, java.lang.Runnable
    public final void run() {
        synchronized (this.d.d) {
            if (this.b) {
                return;
            }
            m15 m15Var = this.d;
            m15Var.c = this.a;
            m15Var.L = true;
            try {
                try {
                    a();
                } catch (Exception e) {
                    if (!this.b) {
                        pj4.g(e, true);
                        cm.f3(new k15(this, (byte) 0));
                    }
                }
            } finally {
                this.d.i();
            }
        }
    }
}
