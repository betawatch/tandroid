// default package

import android.graphics.SurfaceTexture;
import android.opengl.GLUtils;
import javax.microedition.khronos.egl.EGL10;
import javax.microedition.khronos.egl.EGLConfig;
import javax.microedition.khronos.egl.EGLContext;
import javax.microedition.khronos.egl.EGLDisplay;
import javax.microedition.khronos.egl.EGLSurface;
import javax.microedition.khronos.opengles.GL10;

/* compiled from: r8-map-id-5b625a3610b181cdf59d3cd9b9c75780af53ee9d3a888e2f456980d6bde5d1b0 */
/* loaded from: classes2.dex */
public final class fv4 extends Thread {
    public final SurfaceTexture a;
    public volatile boolean b;
    public boolean c;
    public final /* synthetic */ gv4 d;

    public fv4(gv4 gv4Var, SurfaceTexture surfaceTexture) {
        this.d = gv4Var;
        this.a = surfaceTexture;
    }

    public final void a() {
        gv4 gv4Var;
        wu4 wu4Var;
        gv4 gv4Var2 = this.d;
        EGL10 egl10 = (EGL10) EGLContext.getEGL();
        gv4Var2.r = egl10;
        EGLDisplay eglGetDisplay = egl10.eglGetDisplay(EGL10.EGL_DEFAULT_DISPLAY);
        gv4Var2.f = eglGetDisplay;
        EGLDisplay eGLDisplay = EGL10.EGL_NO_DISPLAY;
        EGL10 egl102 = gv4Var2.r;
        if (eglGetDisplay == eGLDisplay) {
            nic.e(GLUtils.getEGLErrorString(egl102.eglGetError()), "eglGetDisplay failed ");
            return;
        }
        if (!egl102.eglInitialize(eglGetDisplay, new int[2])) {
            nic.e(GLUtils.getEGLErrorString(gv4Var2.r.eglGetError()), "eglInitialize failed ");
            return;
        }
        byte b = 1;
        int[] iArr = new int[1];
        EGLConfig[] eGLConfigArr = new EGLConfig[1];
        int[] iArr2 = k44.l(gv4Var2.getContext()).h() ? new int[]{12324, 8, 12323, 8, 12322, 8, 12321, 8, 12325, 16, 12344} : new int[]{12352, 4, 12324, 8, 12323, 8, 12322, 8, 12321, 8, 12325, 16, 12326, 0, 12338, 1, 12337, gv4Var2.getMsaaSamples(), 12344};
        gv4Var2.s = null;
        if (!k44.l(gv4Var2.getContext()).h() && gv4Var2.r.eglChooseConfig(gv4Var2.f, iArr2, eGLConfigArr, 1, iArr) && iArr[0] != 0) {
            gv4Var2.s = eGLConfigArr[0];
        } else if (!gv4Var2.r.eglChooseConfig(gv4Var2.f, new int[]{12352, 4, 12324, 8, 12323, 8, 12322, 8, 12321, 8, 12325, 16, 12326, 0, 12344}, eGLConfigArr, 1, iArr)) {
            x22.b(GLUtils.getEGLErrorString(gv4Var2.r.eglGetError()), "eglChooseConfig failed ");
            return;
        } else if (iArr[0] > 0) {
            gv4Var2.s = eGLConfigArr[0];
        }
        EGLConfig eGLConfig = gv4Var2.s;
        if (eGLConfig == null) {
            kk4.i("eglConfig not initialized");
            return;
        }
        int i = gv4Var2.T == 4 ? 3 : 2;
        EGL10 egl103 = gv4Var2.r;
        EGLDisplay eGLDisplay2 = gv4Var2.f;
        EGLContext eGLContext = EGL10.EGL_NO_CONTEXT;
        EGLContext eglCreateContext = egl103.eglCreateContext(eGLDisplay2, eGLConfig, eGLContext, new int[]{12440, i, 12344});
        gv4Var2.n = eglCreateContext;
        if (eglCreateContext == null || eglCreateContext == eGLContext) {
            u5d.g(gv4Var2.r.eglGetError(), "eglCreateContext failed: ");
            return;
        }
        gv4Var2.c();
        gv4Var2.h = gv4Var2.r.eglCreateWindowSurface(gv4Var2.f, gv4Var2.s, gv4Var2.c, null);
        gv4Var2.c();
        EGLSurface eGLSurface = gv4Var2.h;
        if (eGLSurface == null || eGLSurface == EGL10.EGL_NO_SURFACE) {
            int eglGetError = gv4Var2.r.eglGetError();
            if (eglGetError != 12299) {
                nic.e(GLUtils.getEGLErrorString(eglGetError), "eglCreateWindowSurface failed ");
                return;
            }
            zd4.d("eglCreateWindowSurface returned EGL10.EGL_BAD_NATIVE_WINDOW");
        } else if (!gv4Var2.r.eglMakeCurrent(gv4Var2.f, eGLSurface, eGLSurface, gv4Var2.n)) {
            nic.e(GLUtils.getEGLErrorString(gv4Var2.r.eglGetError()), "eglMakeCurrent failed ");
            return;
        } else {
            gv4Var2.c();
            gv4Var2.w = (GL10) gv4Var2.n.getGL();
            gv4Var2.c();
        }
        this.d.d();
        long nanoTime = System.nanoTime();
        while (!this.b) {
            synchronized (this.d) {
                if (this.d.I && (wu4Var = (gv4Var = this.d).b) != null) {
                    gv4Var.f(wu4Var);
                    this.d.I = false;
                }
            }
            gv4 gv4Var3 = this.d;
            if (gv4Var3.b != null && !gv4Var3.H) {
                long nanoTime2 = System.nanoTime();
                this.d.e((nanoTime2 - nanoTime) / 1.0E9f);
                if (!this.c) {
                    this.c = true;
                    gl.d3(new ev4(this, b));
                }
                nanoTime = nanoTime2;
            }
            try {
                gv4 gv4Var4 = this.d;
                if (gv4Var4.b == null || gv4Var4.H) {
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
    /* JADX WARN: Type inference failed for: r4v4, types: [gv4] */
    @Override // java.lang.Thread, java.lang.Runnable
    public final void run() {
        synchronized (this.d.d) {
            if (this.b) {
                return;
            }
            gv4 gv4Var = this.d;
            gv4Var.c = this.a;
            gv4Var.I = true;
            try {
                try {
                    a();
                } catch (Exception e) {
                    if (!this.b) {
                        zd4.g(e, true);
                        gl.d3(new ev4(this, (byte) 0));
                    }
                }
            } finally {
                this.d.i();
            }
        }
    }
}
