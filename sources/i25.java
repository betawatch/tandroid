// default package

import android.graphics.SurfaceTexture;
import android.opengl.GLUtils;
import javax.microedition.khronos.egl.EGL10;
import javax.microedition.khronos.egl.EGLConfig;
import javax.microedition.khronos.egl.EGLContext;
import javax.microedition.khronos.egl.EGLDisplay;
import javax.microedition.khronos.egl.EGLSurface;
import javax.microedition.khronos.opengles.GL10;

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes2.dex */
public final class i25 extends Thread {
    public final SurfaceTexture a;
    public volatile boolean b;
    public boolean c;
    public final /* synthetic */ j25 d;

    public i25(j25 j25Var, SurfaceTexture surfaceTexture) {
        this.d = j25Var;
        this.a = surfaceTexture;
    }

    public final void a() {
        j25 j25Var;
        z15 z15Var;
        j25 j25Var2 = this.d;
        EGL10 egl10 = (EGL10) EGLContext.getEGL();
        j25Var2.r = egl10;
        EGLDisplay eglGetDisplay = egl10.eglGetDisplay(EGL10.EGL_DEFAULT_DISPLAY);
        j25Var2.f = eglGetDisplay;
        EGLDisplay eGLDisplay = EGL10.EGL_NO_DISPLAY;
        EGL10 egl102 = j25Var2.r;
        if (eglGetDisplay == eGLDisplay) {
            mvd.m(GLUtils.getEGLErrorString(egl102.eglGetError()), "eglGetDisplay failed ");
            return;
        }
        if (!egl102.eglInitialize(eglGetDisplay, new int[2])) {
            mvd.m(GLUtils.getEGLErrorString(j25Var2.r.eglGetError()), "eglInitialize failed ");
            return;
        }
        byte b = 1;
        int[] iArr = new int[1];
        EGLConfig[] eGLConfigArr = new EGLConfig[1];
        int[] iArr2 = w94.l(j25Var2.getContext()).i() ? new int[]{12324, 8, 12323, 8, 12322, 8, 12321, 8, 12325, 16, 12344} : new int[]{12352, 4, 12324, 8, 12323, 8, 12322, 8, 12321, 8, 12325, 16, 12326, 0, 12338, 1, 12337, j25Var2.getMsaaSamples(), 12344};
        j25Var2.s = null;
        if (!w94.l(j25Var2.getContext()).i() && j25Var2.r.eglChooseConfig(j25Var2.f, iArr2, eGLConfigArr, 1, iArr) && iArr[0] != 0) {
            j25Var2.s = eGLConfigArr[0];
        } else if (!j25Var2.r.eglChooseConfig(j25Var2.f, new int[]{12352, 4, 12324, 8, 12323, 8, 12322, 8, 12321, 8, 12325, 16, 12326, 0, 12344}, eGLConfigArr, 1, iArr)) {
            tz1.d(GLUtils.getEGLErrorString(j25Var2.r.eglGetError()), "eglChooseConfig failed ");
            return;
        } else if (iArr[0] > 0) {
            j25Var2.s = eGLConfigArr[0];
        }
        EGLConfig eGLConfig = j25Var2.s;
        if (eGLConfig == null) {
            zq4.h("eglConfig not initialized");
            return;
        }
        int i = j25Var2.W == 4 ? 3 : 2;
        EGL10 egl103 = j25Var2.r;
        EGLDisplay eGLDisplay2 = j25Var2.f;
        EGLContext eGLContext = EGL10.EGL_NO_CONTEXT;
        EGLContext eglCreateContext = egl103.eglCreateContext(eGLDisplay2, eGLConfig, eGLContext, new int[]{12440, i, 12344});
        j25Var2.n = eglCreateContext;
        if (eglCreateContext == null || eglCreateContext == eGLContext) {
            j9f.f(j25Var2.r.eglGetError(), "eglCreateContext failed: ");
            return;
        }
        j25Var2.c();
        j25Var2.h = j25Var2.r.eglCreateWindowSurface(j25Var2.f, j25Var2.s, j25Var2.c, null);
        j25Var2.c();
        EGLSurface eGLSurface = j25Var2.h;
        if (eGLSurface == null || eGLSurface == EGL10.EGL_NO_SURFACE) {
            int eglGetError = j25Var2.r.eglGetError();
            if (eglGetError != 12299) {
                mvd.m(GLUtils.getEGLErrorString(eglGetError), "eglCreateWindowSurface failed ");
                return;
            }
            lk4.d("eglCreateWindowSurface returned EGL10.EGL_BAD_NATIVE_WINDOW");
        } else if (!j25Var2.r.eglMakeCurrent(j25Var2.f, eGLSurface, eGLSurface, j25Var2.n)) {
            mvd.m(GLUtils.getEGLErrorString(j25Var2.r.eglGetError()), "eglMakeCurrent failed ");
            return;
        } else {
            j25Var2.c();
            j25Var2.w = (GL10) j25Var2.n.getGL();
            j25Var2.c();
        }
        this.d.d();
        long nanoTime = System.nanoTime();
        while (!this.b) {
            synchronized (this.d) {
                if (this.d.L && (z15Var = (j25Var = this.d).b) != null) {
                    j25Var.f(z15Var);
                    this.d.L = false;
                }
            }
            j25 j25Var3 = this.d;
            if (j25Var3.b != null && !j25Var3.K) {
                long nanoTime2 = System.nanoTime();
                this.d.e((nanoTime2 - nanoTime) / 1.0E9f);
                if (!this.c) {
                    this.c = true;
                    an.h3(new h25(this, b));
                }
                nanoTime = nanoTime2;
            }
            try {
                j25 j25Var4 = this.d;
                if (j25Var4.b == null || j25Var4.K) {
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
    /* JADX WARN: Type inference failed for: r4v4, types: [j25] */
    @Override // java.lang.Thread, java.lang.Runnable
    public final void run() {
        synchronized (this.d.d) {
            if (this.b) {
                return;
            }
            j25 j25Var = this.d;
            j25Var.c = this.a;
            j25Var.L = true;
            try {
                try {
                    a();
                } catch (Exception e) {
                    if (!this.b) {
                        lk4.g(e, true);
                        an.h3(new h25(this, (byte) 0));
                    }
                }
            } finally {
                this.d.i();
            }
        }
    }
}
