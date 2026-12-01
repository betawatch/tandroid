// default package

import android.graphics.SurfaceTexture;
import android.opengl.GLUtils;
import javax.microedition.khronos.egl.EGL10;
import javax.microedition.khronos.egl.EGLConfig;
import javax.microedition.khronos.egl.EGLContext;
import javax.microedition.khronos.egl.EGLDisplay;
import javax.microedition.khronos.egl.EGLSurface;
import javax.microedition.khronos.opengles.GL10;

/* compiled from: r8-map-id-b7ab7978c5247e0ba4008a25dbc657d01230195c7ee0560c9ee47190a62151a4 */
/* loaded from: classes2.dex */
public final class gv4 extends Thread {
    public final SurfaceTexture a;
    public volatile boolean b;
    public boolean c;
    public final /* synthetic */ hv4 d;

    public gv4(hv4 hv4Var, SurfaceTexture surfaceTexture) {
        this.d = hv4Var;
        this.a = surfaceTexture;
    }

    public final void a() {
        hv4 hv4Var;
        xu4 xu4Var;
        hv4 hv4Var2 = this.d;
        EGL10 egl10 = (EGL10) EGLContext.getEGL();
        hv4Var2.r = egl10;
        EGLDisplay eglGetDisplay = egl10.eglGetDisplay(EGL10.EGL_DEFAULT_DISPLAY);
        hv4Var2.f = eglGetDisplay;
        EGLDisplay eGLDisplay = EGL10.EGL_NO_DISPLAY;
        EGL10 egl102 = hv4Var2.r;
        if (eglGetDisplay == eGLDisplay) {
            kic.e(GLUtils.getEGLErrorString(egl102.eglGetError()), "eglGetDisplay failed ");
            return;
        }
        if (!egl102.eglInitialize(eglGetDisplay, new int[2])) {
            kic.e(GLUtils.getEGLErrorString(hv4Var2.r.eglGetError()), "eglInitialize failed ");
            return;
        }
        byte b = 1;
        int[] iArr = new int[1];
        EGLConfig[] eGLConfigArr = new EGLConfig[1];
        int[] iArr2 = l44.l(hv4Var2.getContext()).h() ? new int[]{12324, 8, 12323, 8, 12322, 8, 12321, 8, 12325, 16, 12344} : new int[]{12352, 4, 12324, 8, 12323, 8, 12322, 8, 12321, 8, 12325, 16, 12326, 0, 12338, 1, 12337, hv4Var2.getMsaaSamples(), 12344};
        hv4Var2.s = null;
        if (!l44.l(hv4Var2.getContext()).h() && hv4Var2.r.eglChooseConfig(hv4Var2.f, iArr2, eGLConfigArr, 1, iArr) && iArr[0] != 0) {
            hv4Var2.s = eGLConfigArr[0];
        } else if (!hv4Var2.r.eglChooseConfig(hv4Var2.f, new int[]{12352, 4, 12324, 8, 12323, 8, 12322, 8, 12321, 8, 12325, 16, 12326, 0, 12344}, eGLConfigArr, 1, iArr)) {
            x22.d(GLUtils.getEGLErrorString(hv4Var2.r.eglGetError()), "eglChooseConfig failed ");
            return;
        } else if (iArr[0] > 0) {
            hv4Var2.s = eGLConfigArr[0];
        }
        EGLConfig eGLConfig = hv4Var2.s;
        if (eGLConfig == null) {
            kk4.j("eglConfig not initialized");
            return;
        }
        int i = hv4Var2.T == 4 ? 3 : 2;
        EGL10 egl103 = hv4Var2.r;
        EGLDisplay eGLDisplay2 = hv4Var2.f;
        EGLContext eGLContext = EGL10.EGL_NO_CONTEXT;
        EGLContext eglCreateContext = egl103.eglCreateContext(eGLDisplay2, eGLConfig, eGLContext, new int[]{12440, i, 12344});
        hv4Var2.n = eglCreateContext;
        if (eglCreateContext == null || eglCreateContext == eGLContext) {
            s5d.g(hv4Var2.r.eglGetError(), "eglCreateContext failed: ");
            return;
        }
        hv4Var2.c();
        hv4Var2.h = hv4Var2.r.eglCreateWindowSurface(hv4Var2.f, hv4Var2.s, hv4Var2.c, null);
        hv4Var2.c();
        EGLSurface eGLSurface = hv4Var2.h;
        if (eGLSurface == null || eGLSurface == EGL10.EGL_NO_SURFACE) {
            int eglGetError = hv4Var2.r.eglGetError();
            if (eglGetError != 12299) {
                kic.e(GLUtils.getEGLErrorString(eglGetError), "eglCreateWindowSurface failed ");
                return;
            }
            ae4.d("eglCreateWindowSurface returned EGL10.EGL_BAD_NATIVE_WINDOW");
        } else if (!hv4Var2.r.eglMakeCurrent(hv4Var2.f, eGLSurface, eGLSurface, hv4Var2.n)) {
            kic.e(GLUtils.getEGLErrorString(hv4Var2.r.eglGetError()), "eglMakeCurrent failed ");
            return;
        } else {
            hv4Var2.c();
            hv4Var2.w = (GL10) hv4Var2.n.getGL();
            hv4Var2.c();
        }
        this.d.d();
        long nanoTime = System.nanoTime();
        while (!this.b) {
            synchronized (this.d) {
                if (this.d.I && (xu4Var = (hv4Var = this.d).b) != null) {
                    hv4Var.f(xu4Var);
                    this.d.I = false;
                }
            }
            hv4 hv4Var3 = this.d;
            if (hv4Var3.b != null && !hv4Var3.H) {
                long nanoTime2 = System.nanoTime();
                this.d.e((nanoTime2 - nanoTime) / 1.0E9f);
                if (!this.c) {
                    this.c = true;
                    gl.d3(new fv4(this, b));
                }
                nanoTime = nanoTime2;
            }
            try {
                hv4 hv4Var4 = this.d;
                if (hv4Var4.b == null || hv4Var4.H) {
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
    /* JADX WARN: Type inference failed for: r4v4, types: [hv4] */
    @Override // java.lang.Thread, java.lang.Runnable
    public final void run() {
        synchronized (this.d.d) {
            if (this.b) {
                return;
            }
            hv4 hv4Var = this.d;
            hv4Var.c = this.a;
            hv4Var.I = true;
            try {
                try {
                    a();
                } catch (Exception e) {
                    if (!this.b) {
                        ae4.g(e, true);
                        gl.d3(new fv4(this, (byte) 0));
                    }
                }
            } finally {
                this.d.i();
            }
        }
    }
}
