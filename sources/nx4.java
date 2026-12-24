// default package

import android.graphics.SurfaceTexture;
import android.opengl.GLUtils;
import javax.microedition.khronos.egl.EGL10;
import javax.microedition.khronos.egl.EGLConfig;
import javax.microedition.khronos.egl.EGLContext;
import javax.microedition.khronos.egl.EGLDisplay;
import javax.microedition.khronos.egl.EGLSurface;
import javax.microedition.khronos.opengles.GL10;

/* compiled from: r8-map-id-908073ca2a9d63deab6b604e6889bbca1a2022a836363ee40f530e9ca6370017 */
/* loaded from: classes2.dex */
public final class nx4 extends Thread {
    public final SurfaceTexture a;
    public volatile boolean b;
    public boolean c;
    public final /* synthetic */ ox4 d;

    public nx4(ox4 ox4Var, SurfaceTexture surfaceTexture) {
        this.d = ox4Var;
        this.a = surfaceTexture;
    }

    public final void a() {
        ox4 ox4Var;
        ex4 ex4Var;
        ox4 ox4Var2 = this.d;
        EGL10 egl10 = (EGL10) EGLContext.getEGL();
        ox4Var2.r = egl10;
        EGLDisplay eglGetDisplay = egl10.eglGetDisplay(EGL10.EGL_DEFAULT_DISPLAY);
        ox4Var2.f = eglGetDisplay;
        EGLDisplay eGLDisplay = EGL10.EGL_NO_DISPLAY;
        EGL10 egl102 = ox4Var2.r;
        if (eglGetDisplay == eGLDisplay) {
            gic.l(GLUtils.getEGLErrorString(egl102.eglGetError()), "eglGetDisplay failed ");
            return;
        }
        if (!egl102.eglInitialize(eglGetDisplay, new int[2])) {
            gic.l(GLUtils.getEGLErrorString(ox4Var2.r.eglGetError()), "eglInitialize failed ");
            return;
        }
        byte b = 1;
        int[] iArr = new int[1];
        EGLConfig[] eGLConfigArr = new EGLConfig[1];
        int[] iArr2 = b64.k(ox4Var2.getContext()).h() ? new int[]{12324, 8, 12323, 8, 12322, 8, 12321, 8, 12325, 16, 12344} : new int[]{12352, 4, 12324, 8, 12323, 8, 12322, 8, 12321, 8, 12325, 16, 12326, 0, 12338, 1, 12337, ox4Var2.getMsaaSamples(), 12344};
        ox4Var2.s = null;
        if (!b64.k(ox4Var2.getContext()).h() && ox4Var2.r.eglChooseConfig(ox4Var2.f, iArr2, eGLConfigArr, 1, iArr) && iArr[0] != 0) {
            ox4Var2.s = eGLConfigArr[0];
        } else if (!ox4Var2.r.eglChooseConfig(ox4Var2.f, new int[]{12352, 4, 12324, 8, 12323, 8, 12322, 8, 12321, 8, 12325, 16, 12326, 0, 12344}, eGLConfigArr, 1, iArr)) {
            i32.c(GLUtils.getEGLErrorString(ox4Var2.r.eglGetError()), "eglChooseConfig failed ");
            return;
        } else if (iArr[0] > 0) {
            ox4Var2.s = eGLConfigArr[0];
        }
        EGLConfig eGLConfig = ox4Var2.s;
        if (eGLConfig == null) {
            nm4.j("eglConfig not initialized");
            return;
        }
        int i = ox4Var2.T == 4 ? 3 : 2;
        EGL10 egl103 = ox4Var2.r;
        EGLDisplay eGLDisplay2 = ox4Var2.f;
        EGLContext eGLContext = EGL10.EGL_NO_CONTEXT;
        EGLContext eglCreateContext = egl103.eglCreateContext(eGLDisplay2, eGLConfig, eGLContext, new int[]{12440, i, 12344});
        ox4Var2.n = eglCreateContext;
        if (eglCreateContext == null || eglCreateContext == eGLContext) {
            hed.d(ox4Var2.r.eglGetError(), "eglCreateContext failed: ");
            return;
        }
        ox4Var2.c();
        ox4Var2.h = ox4Var2.r.eglCreateWindowSurface(ox4Var2.f, ox4Var2.s, ox4Var2.c, null);
        ox4Var2.c();
        EGLSurface eGLSurface = ox4Var2.h;
        if (eGLSurface == null || eGLSurface == EGL10.EGL_NO_SURFACE) {
            int eglGetError = ox4Var2.r.eglGetError();
            if (eglGetError != 12299) {
                gic.l(GLUtils.getEGLErrorString(eglGetError), "eglCreateWindowSurface failed ");
                return;
            }
            zf4.d("eglCreateWindowSurface returned EGL10.EGL_BAD_NATIVE_WINDOW");
        } else if (!ox4Var2.r.eglMakeCurrent(ox4Var2.f, eGLSurface, eGLSurface, ox4Var2.n)) {
            gic.l(GLUtils.getEGLErrorString(ox4Var2.r.eglGetError()), "eglMakeCurrent failed ");
            return;
        } else {
            ox4Var2.c();
            ox4Var2.w = (GL10) ox4Var2.n.getGL();
            ox4Var2.c();
        }
        this.d.d();
        long nanoTime = System.nanoTime();
        while (!this.b) {
            synchronized (this.d) {
                if (this.d.I && (ex4Var = (ox4Var = this.d).b) != null) {
                    ox4Var.f(ex4Var);
                    this.d.I = false;
                }
            }
            ox4 ox4Var3 = this.d;
            if (ox4Var3.b != null && !ox4Var3.H) {
                long nanoTime2 = System.nanoTime();
                this.d.e((nanoTime2 - nanoTime) / 1.0E9f);
                if (!this.c) {
                    this.c = true;
                    bm.g3(new mx4(this, b));
                }
                nanoTime = nanoTime2;
            }
            try {
                ox4 ox4Var4 = this.d;
                if (ox4Var4.b == null || ox4Var4.H) {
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
    /* JADX WARN: Type inference failed for: r4v4, types: [ox4] */
    @Override // java.lang.Thread, java.lang.Runnable
    public final void run() {
        synchronized (this.d.d) {
            if (this.b) {
                return;
            }
            ox4 ox4Var = this.d;
            ox4Var.c = this.a;
            ox4Var.I = true;
            try {
                try {
                    a();
                } catch (Exception e) {
                    if (!this.b) {
                        zf4.g(e, true);
                        bm.g3(new mx4(this, (byte) 0));
                    }
                }
            } finally {
                this.d.i();
            }
        }
    }
}
