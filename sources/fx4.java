// default package

import android.graphics.SurfaceTexture;
import android.opengl.GLUtils;
import javax.microedition.khronos.egl.EGL10;
import javax.microedition.khronos.egl.EGLConfig;
import javax.microedition.khronos.egl.EGLContext;
import javax.microedition.khronos.egl.EGLDisplay;
import javax.microedition.khronos.egl.EGLSurface;
import javax.microedition.khronos.opengles.GL10;

/* compiled from: r8-map-id-d9ebcb8261b4a1256e075ff356d25e51d1a67e83051ea42107e7b41ea7c633d4 */
/* loaded from: classes2.dex */
public final class fx4 extends Thread {
    public final SurfaceTexture a;
    public volatile boolean b;
    public boolean c;
    public final /* synthetic */ gx4 d;

    public fx4(gx4 gx4Var, SurfaceTexture surfaceTexture) {
        this.d = gx4Var;
        this.a = surfaceTexture;
    }

    public final void a() {
        gx4 gx4Var;
        ww4 ww4Var;
        gx4 gx4Var2 = this.d;
        EGL10 egl10 = (EGL10) EGLContext.getEGL();
        gx4Var2.r = egl10;
        EGLDisplay eglGetDisplay = egl10.eglGetDisplay(EGL10.EGL_DEFAULT_DISPLAY);
        gx4Var2.f = eglGetDisplay;
        EGLDisplay eGLDisplay = EGL10.EGL_NO_DISPLAY;
        EGL10 egl102 = gx4Var2.r;
        if (eglGetDisplay == eGLDisplay) {
            nfc.k(GLUtils.getEGLErrorString(egl102.eglGetError()), "eglGetDisplay failed ");
            return;
        }
        if (!egl102.eglInitialize(eglGetDisplay, new int[2])) {
            nfc.k(GLUtils.getEGLErrorString(gx4Var2.r.eglGetError()), "eglInitialize failed ");
            return;
        }
        byte b = 1;
        int[] iArr = new int[1];
        EGLConfig[] eGLConfigArr = new EGLConfig[1];
        int[] iArr2 = c64.k(gx4Var2.getContext()).h() ? new int[]{12324, 8, 12323, 8, 12322, 8, 12321, 8, 12325, 16, 12344} : new int[]{12352, 4, 12324, 8, 12323, 8, 12322, 8, 12321, 8, 12325, 16, 12326, 0, 12338, 1, 12337, gx4Var2.getMsaaSamples(), 12344};
        gx4Var2.s = null;
        if (!c64.k(gx4Var2.getContext()).h() && gx4Var2.r.eglChooseConfig(gx4Var2.f, iArr2, eGLConfigArr, 1, iArr) && iArr[0] != 0) {
            gx4Var2.s = eGLConfigArr[0];
        } else if (!gx4Var2.r.eglChooseConfig(gx4Var2.f, new int[]{12352, 4, 12324, 8, 12323, 8, 12322, 8, 12321, 8, 12325, 16, 12326, 0, 12344}, eGLConfigArr, 1, iArr)) {
            p32.c(GLUtils.getEGLErrorString(gx4Var2.r.eglGetError()), "eglChooseConfig failed ");
            return;
        } else if (iArr[0] > 0) {
            gx4Var2.s = eGLConfigArr[0];
        }
        EGLConfig eGLConfig = gx4Var2.s;
        if (eGLConfig == null) {
            km4.j("eglConfig not initialized");
            return;
        }
        int i = gx4Var2.T == 4 ? 3 : 2;
        EGL10 egl103 = gx4Var2.r;
        EGLDisplay eGLDisplay2 = gx4Var2.f;
        EGLContext eGLContext = EGL10.EGL_NO_CONTEXT;
        EGLContext eglCreateContext = egl103.eglCreateContext(eGLDisplay2, eGLConfig, eGLContext, new int[]{12440, i, 12344});
        gx4Var2.n = eglCreateContext;
        if (eglCreateContext == null || eglCreateContext == eGLContext) {
            xad.d(gx4Var2.r.eglGetError(), "eglCreateContext failed: ");
            return;
        }
        gx4Var2.c();
        gx4Var2.h = gx4Var2.r.eglCreateWindowSurface(gx4Var2.f, gx4Var2.s, gx4Var2.c, null);
        gx4Var2.c();
        EGLSurface eGLSurface = gx4Var2.h;
        if (eGLSurface == null || eGLSurface == EGL10.EGL_NO_SURFACE) {
            int eglGetError = gx4Var2.r.eglGetError();
            if (eglGetError != 12299) {
                nfc.k(GLUtils.getEGLErrorString(eglGetError), "eglCreateWindowSurface failed ");
                return;
            }
            bg4.d("eglCreateWindowSurface returned EGL10.EGL_BAD_NATIVE_WINDOW");
        } else if (!gx4Var2.r.eglMakeCurrent(gx4Var2.f, eGLSurface, eGLSurface, gx4Var2.n)) {
            nfc.k(GLUtils.getEGLErrorString(gx4Var2.r.eglGetError()), "eglMakeCurrent failed ");
            return;
        } else {
            gx4Var2.c();
            gx4Var2.w = (GL10) gx4Var2.n.getGL();
            gx4Var2.c();
        }
        this.d.d();
        long nanoTime = System.nanoTime();
        while (!this.b) {
            synchronized (this.d) {
                if (this.d.I && (ww4Var = (gx4Var = this.d).b) != null) {
                    gx4Var.f(ww4Var);
                    this.d.I = false;
                }
            }
            gx4 gx4Var3 = this.d;
            if (gx4Var3.b != null && !gx4Var3.H) {
                long nanoTime2 = System.nanoTime();
                this.d.e((nanoTime2 - nanoTime) / 1.0E9f);
                if (!this.c) {
                    this.c = true;
                    bm.f3(new ex4(this, b));
                }
                nanoTime = nanoTime2;
            }
            try {
                gx4 gx4Var4 = this.d;
                if (gx4Var4.b == null || gx4Var4.H) {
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
    /* JADX WARN: Type inference failed for: r4v4, types: [gx4] */
    @Override // java.lang.Thread, java.lang.Runnable
    public final void run() {
        synchronized (this.d.d) {
            if (this.b) {
                return;
            }
            gx4 gx4Var = this.d;
            gx4Var.c = this.a;
            gx4Var.I = true;
            try {
                try {
                    a();
                } catch (Exception e) {
                    if (!this.b) {
                        bg4.g(e, true);
                        bm.f3(new ex4(this, (byte) 0));
                    }
                }
            } finally {
                this.d.i();
            }
        }
    }
}
