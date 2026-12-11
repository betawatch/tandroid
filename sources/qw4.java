// default package

import android.graphics.SurfaceTexture;
import android.opengl.GLUtils;
import javax.microedition.khronos.egl.EGL10;
import javax.microedition.khronos.egl.EGLConfig;
import javax.microedition.khronos.egl.EGLContext;
import javax.microedition.khronos.egl.EGLDisplay;
import javax.microedition.khronos.egl.EGLSurface;
import javax.microedition.khronos.opengles.GL10;

/* compiled from: r8-map-id-71122512f85cf79503d3b766acc862758d2d9cffe6c1d809514d5c7faa936c6c */
/* loaded from: classes2.dex */
public final class qw4 extends Thread {
    public final SurfaceTexture a;
    public volatile boolean b;
    public boolean c;
    public final /* synthetic */ rw4 d;

    public qw4(rw4 rw4Var, SurfaceTexture surfaceTexture) {
        this.d = rw4Var;
        this.a = surfaceTexture;
    }

    public final void a() {
        rw4 rw4Var;
        hw4 hw4Var;
        rw4 rw4Var2 = this.d;
        EGL10 egl10 = (EGL10) EGLContext.getEGL();
        rw4Var2.r = egl10;
        EGLDisplay eglGetDisplay = egl10.eglGetDisplay(EGL10.EGL_DEFAULT_DISPLAY);
        rw4Var2.f = eglGetDisplay;
        EGLDisplay eGLDisplay = EGL10.EGL_NO_DISPLAY;
        EGL10 egl102 = rw4Var2.r;
        if (eglGetDisplay == eGLDisplay) {
            odc.j(GLUtils.getEGLErrorString(egl102.eglGetError()), "eglGetDisplay failed ");
            return;
        }
        if (!egl102.eglInitialize(eglGetDisplay, new int[2])) {
            odc.j(GLUtils.getEGLErrorString(rw4Var2.r.eglGetError()), "eglInitialize failed ");
            return;
        }
        byte b = 1;
        int[] iArr = new int[1];
        EGLConfig[] eGLConfigArr = new EGLConfig[1];
        int[] iArr2 = m54.l(rw4Var2.getContext()).h() ? new int[]{12324, 8, 12323, 8, 12322, 8, 12321, 8, 12325, 16, 12344} : new int[]{12352, 4, 12324, 8, 12323, 8, 12322, 8, 12321, 8, 12325, 16, 12326, 0, 12338, 1, 12337, rw4Var2.getMsaaSamples(), 12344};
        rw4Var2.s = null;
        if (!m54.l(rw4Var2.getContext()).h() && rw4Var2.r.eglChooseConfig(rw4Var2.f, iArr2, eGLConfigArr, 1, iArr) && iArr[0] != 0) {
            rw4Var2.s = eGLConfigArr[0];
        } else if (!rw4Var2.r.eglChooseConfig(rw4Var2.f, new int[]{12352, 4, 12324, 8, 12323, 8, 12322, 8, 12321, 8, 12325, 16, 12326, 0, 12344}, eGLConfigArr, 1, iArr)) {
            p32.c(GLUtils.getEGLErrorString(rw4Var2.r.eglGetError()), "eglChooseConfig failed ");
            return;
        } else if (iArr[0] > 0) {
            rw4Var2.s = eGLConfigArr[0];
        }
        EGLConfig eGLConfig = rw4Var2.s;
        if (eGLConfig == null) {
            ul4.i("eglConfig not initialized");
            return;
        }
        int i = rw4Var2.T == 4 ? 3 : 2;
        EGL10 egl103 = rw4Var2.r;
        EGLDisplay eGLDisplay2 = rw4Var2.f;
        EGLContext eGLContext = EGL10.EGL_NO_CONTEXT;
        EGLContext eglCreateContext = egl103.eglCreateContext(eGLDisplay2, eGLConfig, eGLContext, new int[]{12440, i, 12344});
        rw4Var2.n = eglCreateContext;
        if (eglCreateContext == null || eglCreateContext == eGLContext) {
            t8d.g(rw4Var2.r.eglGetError(), "eglCreateContext failed: ");
            return;
        }
        rw4Var2.c();
        rw4Var2.h = rw4Var2.r.eglCreateWindowSurface(rw4Var2.f, rw4Var2.s, rw4Var2.c, null);
        rw4Var2.c();
        EGLSurface eGLSurface = rw4Var2.h;
        if (eGLSurface == null || eGLSurface == EGL10.EGL_NO_SURFACE) {
            int eglGetError = rw4Var2.r.eglGetError();
            if (eglGetError != 12299) {
                odc.j(GLUtils.getEGLErrorString(eglGetError), "eglCreateWindowSurface failed ");
                return;
            }
            lf4.d("eglCreateWindowSurface returned EGL10.EGL_BAD_NATIVE_WINDOW");
        } else if (!rw4Var2.r.eglMakeCurrent(rw4Var2.f, eGLSurface, eGLSurface, rw4Var2.n)) {
            odc.j(GLUtils.getEGLErrorString(rw4Var2.r.eglGetError()), "eglMakeCurrent failed ");
            return;
        } else {
            rw4Var2.c();
            rw4Var2.w = (GL10) rw4Var2.n.getGL();
            rw4Var2.c();
        }
        this.d.d();
        long nanoTime = System.nanoTime();
        while (!this.b) {
            synchronized (this.d) {
                if (this.d.I && (hw4Var = (rw4Var = this.d).b) != null) {
                    rw4Var.f(hw4Var);
                    this.d.I = false;
                }
            }
            rw4 rw4Var3 = this.d;
            if (rw4Var3.b != null && !rw4Var3.H) {
                long nanoTime2 = System.nanoTime();
                this.d.e((nanoTime2 - nanoTime) / 1.0E9f);
                if (!this.c) {
                    this.c = true;
                    am.f3(new pw4(this, b));
                }
                nanoTime = nanoTime2;
            }
            try {
                rw4 rw4Var4 = this.d;
                if (rw4Var4.b == null || rw4Var4.H) {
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
    /* JADX WARN: Type inference failed for: r4v4, types: [rw4] */
    @Override // java.lang.Thread, java.lang.Runnable
    public final void run() {
        synchronized (this.d.d) {
            if (this.b) {
                return;
            }
            rw4 rw4Var = this.d;
            rw4Var.c = this.a;
            rw4Var.I = true;
            try {
                try {
                    a();
                } catch (Exception e) {
                    if (!this.b) {
                        lf4.g(e, true);
                        am.f3(new pw4(this, (byte) 0));
                    }
                }
            } finally {
                this.d.i();
            }
        }
    }
}
