// default package

import android.graphics.SurfaceTexture;
import android.opengl.GLUtils;
import javax.microedition.khronos.egl.EGL10;
import javax.microedition.khronos.egl.EGLConfig;
import javax.microedition.khronos.egl.EGLContext;
import javax.microedition.khronos.egl.EGLDisplay;
import javax.microedition.khronos.egl.EGLSurface;
import javax.microedition.khronos.opengles.GL10;

/* compiled from: r8-map-id-4cb0c18fe6334732d7a28c07233e4b13a3273b5fccfe02c50d361e0664a6c507 */
/* loaded from: classes2.dex */
public final class p25 extends Thread {
    public final SurfaceTexture a;
    public volatile boolean b;
    public boolean c;
    public final /* synthetic */ q25 d;

    public p25(q25 q25Var, SurfaceTexture surfaceTexture) {
        this.d = q25Var;
        this.a = surfaceTexture;
    }

    public final void a() {
        q25 q25Var;
        g25 g25Var;
        q25 q25Var2 = this.d;
        EGL10 egl10 = (EGL10) EGLContext.getEGL();
        q25Var2.r = egl10;
        EGLDisplay eglGetDisplay = egl10.eglGetDisplay(EGL10.EGL_DEFAULT_DISPLAY);
        q25Var2.f = eglGetDisplay;
        EGLDisplay eGLDisplay = EGL10.EGL_NO_DISPLAY;
        EGL10 egl102 = q25Var2.r;
        if (eglGetDisplay == eGLDisplay) {
            w5c.p(GLUtils.getEGLErrorString(egl102.eglGetError()), "eglGetDisplay failed ");
            return;
        }
        if (!egl102.eglInitialize(eglGetDisplay, new int[2])) {
            w5c.p(GLUtils.getEGLErrorString(q25Var2.r.eglGetError()), "eglInitialize failed ");
            return;
        }
        byte b = 1;
        int[] iArr = new int[1];
        EGLConfig[] eGLConfigArr = new EGLConfig[1];
        int[] iArr2 = da4.l(q25Var2.getContext()).i() ? new int[]{12324, 8, 12323, 8, 12322, 8, 12321, 8, 12325, 16, 12344} : new int[]{12352, 4, 12324, 8, 12323, 8, 12322, 8, 12321, 8, 12325, 16, 12326, 0, 12338, 1, 12337, q25Var2.getMsaaSamples(), 12344};
        q25Var2.s = null;
        if (!da4.l(q25Var2.getContext()).i() && q25Var2.r.eglChooseConfig(q25Var2.f, iArr2, eGLConfigArr, 1, iArr) && iArr[0] != 0) {
            q25Var2.s = eGLConfigArr[0];
        } else if (!q25Var2.r.eglChooseConfig(q25Var2.f, new int[]{12352, 4, 12324, 8, 12323, 8, 12322, 8, 12321, 8, 12325, 16, 12326, 0, 12344}, eGLConfigArr, 1, iArr)) {
            b02.c(GLUtils.getEGLErrorString(q25Var2.r.eglGetError()), "eglChooseConfig failed ");
            return;
        } else if (iArr[0] > 0) {
            q25Var2.s = eGLConfigArr[0];
        }
        EGLConfig eGLConfig = q25Var2.s;
        if (eGLConfig == null) {
            jr4.h("eglConfig not initialized");
            return;
        }
        int i = q25Var2.W == 4 ? 3 : 2;
        EGL10 egl103 = q25Var2.r;
        EGLDisplay eGLDisplay2 = q25Var2.f;
        EGLContext eGLContext = EGL10.EGL_NO_CONTEXT;
        EGLContext eglCreateContext = egl103.eglCreateContext(eGLDisplay2, eGLConfig, eGLContext, new int[]{12440, i, 12344});
        q25Var2.n = eglCreateContext;
        if (eglCreateContext == null || eglCreateContext == eGLContext) {
            uod.g(q25Var2.r.eglGetError(), "eglCreateContext failed: ");
            return;
        }
        q25Var2.c();
        q25Var2.h = q25Var2.r.eglCreateWindowSurface(q25Var2.f, q25Var2.s, q25Var2.c, null);
        q25Var2.c();
        EGLSurface eGLSurface = q25Var2.h;
        if (eGLSurface == null || eGLSurface == EGL10.EGL_NO_SURFACE) {
            int eglGetError = q25Var2.r.eglGetError();
            if (eglGetError != 12299) {
                w5c.p(GLUtils.getEGLErrorString(eglGetError), "eglCreateWindowSurface failed ");
                return;
            }
            tk4.d("eglCreateWindowSurface returned EGL10.EGL_BAD_NATIVE_WINDOW");
        } else if (!q25Var2.r.eglMakeCurrent(q25Var2.f, eGLSurface, eGLSurface, q25Var2.n)) {
            w5c.p(GLUtils.getEGLErrorString(q25Var2.r.eglGetError()), "eglMakeCurrent failed ");
            return;
        } else {
            q25Var2.c();
            q25Var2.w = (GL10) q25Var2.n.getGL();
            q25Var2.c();
        }
        this.d.d();
        long nanoTime = System.nanoTime();
        while (!this.b) {
            synchronized (this.d) {
                if (this.d.L && (g25Var = (q25Var = this.d).b) != null) {
                    q25Var.f(g25Var);
                    this.d.L = false;
                }
            }
            q25 q25Var3 = this.d;
            if (q25Var3.b != null && !q25Var3.K) {
                long nanoTime2 = System.nanoTime();
                this.d.e((nanoTime2 - nanoTime) / 1.0E9f);
                if (!this.c) {
                    this.c = true;
                    cn.g3(new o25(this, b));
                }
                nanoTime = nanoTime2;
            }
            try {
                q25 q25Var4 = this.d;
                if (q25Var4.b == null || q25Var4.K) {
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
    /* JADX WARN: Type inference failed for: r4v4, types: [q25] */
    @Override // java.lang.Thread, java.lang.Runnable
    public final void run() {
        synchronized (this.d.d) {
            if (this.b) {
                return;
            }
            q25 q25Var = this.d;
            q25Var.c = this.a;
            q25Var.L = true;
            try {
                try {
                    a();
                } catch (Exception e) {
                    if (!this.b) {
                        tk4.g(e, true);
                        cn.g3(new o25(this, (byte) 0));
                    }
                }
            } finally {
                this.d.i();
            }
        }
    }
}
