// default package

import android.graphics.SurfaceTexture;
import android.opengl.GLUtils;
import javax.microedition.khronos.egl.EGL10;
import javax.microedition.khronos.egl.EGLConfig;
import javax.microedition.khronos.egl.EGLContext;
import javax.microedition.khronos.egl.EGLDisplay;
import javax.microedition.khronos.egl.EGLSurface;
import javax.microedition.khronos.opengles.GL10;

/* compiled from: r8-map-id-832090d34393f6056ddeaefea1773c1ea5139d267963948ca7a040b2b2d2c056 */
/* loaded from: classes2.dex */
public final class aw4 extends Thread {
    public final SurfaceTexture a;
    public volatile boolean b;
    public boolean c;
    public final /* synthetic */ bw4 d;

    public aw4(bw4 bw4Var, SurfaceTexture surfaceTexture) {
        this.d = bw4Var;
        this.a = surfaceTexture;
    }

    public final void a() {
        bw4 bw4Var;
        rv4 rv4Var;
        bw4 bw4Var2 = this.d;
        EGL10 egl10 = (EGL10) EGLContext.getEGL();
        bw4Var2.r = egl10;
        EGLDisplay eglGetDisplay = egl10.eglGetDisplay(EGL10.EGL_DEFAULT_DISPLAY);
        bw4Var2.f = eglGetDisplay;
        EGLDisplay eGLDisplay = EGL10.EGL_NO_DISPLAY;
        EGL10 egl102 = bw4Var2.r;
        if (eglGetDisplay == eGLDisplay) {
            rkc.d(GLUtils.getEGLErrorString(egl102.eglGetError()), "eglGetDisplay failed ");
            return;
        }
        if (!egl102.eglInitialize(eglGetDisplay, new int[2])) {
            rkc.d(GLUtils.getEGLErrorString(bw4Var2.r.eglGetError()), "eglInitialize failed ");
            return;
        }
        byte b = 1;
        int[] iArr = new int[1];
        EGLConfig[] eGLConfigArr = new EGLConfig[1];
        int[] iArr2 = g54.l(bw4Var2.getContext()).h() ? new int[]{12324, 8, 12323, 8, 12322, 8, 12321, 8, 12325, 16, 12344} : new int[]{12352, 4, 12324, 8, 12323, 8, 12322, 8, 12321, 8, 12325, 16, 12326, 0, 12338, 1, 12337, bw4Var2.getMsaaSamples(), 12344};
        bw4Var2.s = null;
        if (!g54.l(bw4Var2.getContext()).h() && bw4Var2.r.eglChooseConfig(bw4Var2.f, iArr2, eGLConfigArr, 1, iArr) && iArr[0] != 0) {
            bw4Var2.s = eGLConfigArr[0];
        } else if (!bw4Var2.r.eglChooseConfig(bw4Var2.f, new int[]{12352, 4, 12324, 8, 12323, 8, 12322, 8, 12321, 8, 12325, 16, 12326, 0, 12344}, eGLConfigArr, 1, iArr)) {
            l32.b(GLUtils.getEGLErrorString(bw4Var2.r.eglGetError()), "eglChooseConfig failed ");
            return;
        } else if (iArr[0] > 0) {
            bw4Var2.s = eGLConfigArr[0];
        }
        EGLConfig eGLConfig = bw4Var2.s;
        if (eGLConfig == null) {
            el4.i("eglConfig not initialized");
            return;
        }
        int i = bw4Var2.T == 4 ? 3 : 2;
        EGL10 egl103 = bw4Var2.r;
        EGLDisplay eGLDisplay2 = bw4Var2.f;
        EGLContext eGLContext = EGL10.EGL_NO_CONTEXT;
        EGLContext eglCreateContext = egl103.eglCreateContext(eGLDisplay2, eGLConfig, eGLContext, new int[]{12440, i, 12344});
        bw4Var2.n = eglCreateContext;
        if (eglCreateContext == null || eglCreateContext == eGLContext) {
            h7d.g(bw4Var2.r.eglGetError(), "eglCreateContext failed: ");
            return;
        }
        bw4Var2.c();
        bw4Var2.h = bw4Var2.r.eglCreateWindowSurface(bw4Var2.f, bw4Var2.s, bw4Var2.c, null);
        bw4Var2.c();
        EGLSurface eGLSurface = bw4Var2.h;
        if (eGLSurface == null || eGLSurface == EGL10.EGL_NO_SURFACE) {
            int eglGetError = bw4Var2.r.eglGetError();
            if (eglGetError != 12299) {
                rkc.d(GLUtils.getEGLErrorString(eglGetError), "eglCreateWindowSurface failed ");
                return;
            }
            ve4.d("eglCreateWindowSurface returned EGL10.EGL_BAD_NATIVE_WINDOW");
        } else if (!bw4Var2.r.eglMakeCurrent(bw4Var2.f, eGLSurface, eGLSurface, bw4Var2.n)) {
            rkc.d(GLUtils.getEGLErrorString(bw4Var2.r.eglGetError()), "eglMakeCurrent failed ");
            return;
        } else {
            bw4Var2.c();
            bw4Var2.w = (GL10) bw4Var2.n.getGL();
            bw4Var2.c();
        }
        this.d.d();
        long nanoTime = System.nanoTime();
        while (!this.b) {
            synchronized (this.d) {
                if (this.d.I && (rv4Var = (bw4Var = this.d).b) != null) {
                    bw4Var.f(rv4Var);
                    this.d.I = false;
                }
            }
            bw4 bw4Var3 = this.d;
            if (bw4Var3.b != null && !bw4Var3.H) {
                long nanoTime2 = System.nanoTime();
                this.d.e((nanoTime2 - nanoTime) / 1.0E9f);
                if (!this.c) {
                    this.c = true;
                    pl.e3(new zv4(this, b));
                }
                nanoTime = nanoTime2;
            }
            try {
                bw4 bw4Var4 = this.d;
                if (bw4Var4.b == null || bw4Var4.H) {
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
    /* JADX WARN: Type inference failed for: r4v4, types: [bw4] */
    @Override // java.lang.Thread, java.lang.Runnable
    public final void run() {
        synchronized (this.d.d) {
            if (this.b) {
                return;
            }
            bw4 bw4Var = this.d;
            bw4Var.c = this.a;
            bw4Var.I = true;
            try {
                try {
                    a();
                } catch (Exception e) {
                    if (!this.b) {
                        ve4.g(e, true);
                        pl.e3(new zv4(this, (byte) 0));
                    }
                }
            } finally {
                this.d.i();
            }
        }
    }
}
