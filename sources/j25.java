// default package

import android.graphics.SurfaceTexture;
import android.opengl.GLUtils;
import javax.microedition.khronos.egl.EGL10;
import javax.microedition.khronos.egl.EGLConfig;
import javax.microedition.khronos.egl.EGLContext;
import javax.microedition.khronos.egl.EGLDisplay;
import javax.microedition.khronos.egl.EGLSurface;
import javax.microedition.khronos.opengles.GL10;

/* compiled from: r8-map-id-f069c76efe6fa88067db90a5f5388ce5cb8efcf425d7f39e938c5ff8331bfc70 */
/* loaded from: classes2.dex */
public final class j25 extends Thread {
    public final SurfaceTexture a;
    public volatile boolean b;
    public boolean c;
    public final /* synthetic */ k25 d;

    public j25(k25 k25Var, SurfaceTexture surfaceTexture) {
        this.d = k25Var;
        this.a = surfaceTexture;
    }

    public final void a() {
        k25 k25Var;
        a25 a25Var;
        k25 k25Var2 = this.d;
        EGL10 egl10 = (EGL10) EGLContext.getEGL();
        k25Var2.r = egl10;
        EGLDisplay eglGetDisplay = egl10.eglGetDisplay(EGL10.EGL_DEFAULT_DISPLAY);
        k25Var2.f = eglGetDisplay;
        EGLDisplay eGLDisplay = EGL10.EGL_NO_DISPLAY;
        EGL10 egl102 = k25Var2.r;
        if (eglGetDisplay == eGLDisplay) {
            zwd.m(GLUtils.getEGLErrorString(egl102.eglGetError()), "eglGetDisplay failed ");
            return;
        }
        if (!egl102.eglInitialize(eglGetDisplay, new int[2])) {
            zwd.m(GLUtils.getEGLErrorString(k25Var2.r.eglGetError()), "eglInitialize failed ");
            return;
        }
        byte b = 1;
        int[] iArr = new int[1];
        EGLConfig[] eGLConfigArr = new EGLConfig[1];
        int[] iArr2 = x94.l(k25Var2.getContext()).i() ? new int[]{12324, 8, 12323, 8, 12322, 8, 12321, 8, 12325, 16, 12344} : new int[]{12352, 4, 12324, 8, 12323, 8, 12322, 8, 12321, 8, 12325, 16, 12326, 0, 12338, 1, 12337, k25Var2.getMsaaSamples(), 12344};
        k25Var2.s = null;
        if (!x94.l(k25Var2.getContext()).i() && k25Var2.r.eglChooseConfig(k25Var2.f, iArr2, eGLConfigArr, 1, iArr) && iArr[0] != 0) {
            k25Var2.s = eGLConfigArr[0];
        } else if (!k25Var2.r.eglChooseConfig(k25Var2.f, new int[]{12352, 4, 12324, 8, 12323, 8, 12322, 8, 12321, 8, 12325, 16, 12326, 0, 12344}, eGLConfigArr, 1, iArr)) {
            uz1.c(GLUtils.getEGLErrorString(k25Var2.r.eglGetError()), "eglChooseConfig failed ");
            return;
        } else if (iArr[0] > 0) {
            k25Var2.s = eGLConfigArr[0];
        }
        EGLConfig eGLConfig = k25Var2.s;
        if (eGLConfig == null) {
            ar4.i("eglConfig not initialized");
            return;
        }
        int i = k25Var2.W == 4 ? 3 : 2;
        EGL10 egl103 = k25Var2.r;
        EGLDisplay eGLDisplay2 = k25Var2.f;
        EGLContext eGLContext = EGL10.EGL_NO_CONTEXT;
        EGLContext eglCreateContext = egl103.eglCreateContext(eGLDisplay2, eGLConfig, eGLContext, new int[]{12440, i, 12344});
        k25Var2.n = eglCreateContext;
        if (eglCreateContext == null || eglCreateContext == eGLContext) {
            yaf.f(k25Var2.r.eglGetError(), "eglCreateContext failed: ");
            return;
        }
        k25Var2.c();
        k25Var2.h = k25Var2.r.eglCreateWindowSurface(k25Var2.f, k25Var2.s, k25Var2.c, null);
        k25Var2.c();
        EGLSurface eGLSurface = k25Var2.h;
        if (eGLSurface == null || eGLSurface == EGL10.EGL_NO_SURFACE) {
            int eglGetError = k25Var2.r.eglGetError();
            if (eglGetError != 12299) {
                zwd.m(GLUtils.getEGLErrorString(eglGetError), "eglCreateWindowSurface failed ");
                return;
            }
            mk4.d("eglCreateWindowSurface returned EGL10.EGL_BAD_NATIVE_WINDOW");
        } else if (!k25Var2.r.eglMakeCurrent(k25Var2.f, eGLSurface, eGLSurface, k25Var2.n)) {
            zwd.m(GLUtils.getEGLErrorString(k25Var2.r.eglGetError()), "eglMakeCurrent failed ");
            return;
        } else {
            k25Var2.c();
            k25Var2.w = (GL10) k25Var2.n.getGL();
            k25Var2.c();
        }
        this.d.d();
        long nanoTime = System.nanoTime();
        while (!this.b) {
            synchronized (this.d) {
                if (this.d.L && (a25Var = (k25Var = this.d).b) != null) {
                    k25Var.f(a25Var);
                    this.d.L = false;
                }
            }
            k25 k25Var3 = this.d;
            if (k25Var3.b != null && !k25Var3.K) {
                long nanoTime2 = System.nanoTime();
                this.d.e((nanoTime2 - nanoTime) / 1.0E9f);
                if (!this.c) {
                    this.c = true;
                    an.h3(new i25(this, b));
                }
                nanoTime = nanoTime2;
            }
            try {
                k25 k25Var4 = this.d;
                if (k25Var4.b == null || k25Var4.K) {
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
    /* JADX WARN: Type inference failed for: r4v4, types: [k25] */
    @Override // java.lang.Thread, java.lang.Runnable
    public final void run() {
        synchronized (this.d.d) {
            if (this.b) {
                return;
            }
            k25 k25Var = this.d;
            k25Var.c = this.a;
            k25Var.L = true;
            try {
                try {
                    a();
                } catch (Exception e) {
                    if (!this.b) {
                        mk4.g(e, true);
                        an.h3(new i25(this, (byte) 0));
                    }
                }
            } finally {
                this.d.i();
            }
        }
    }
}
