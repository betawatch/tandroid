// default package

import android.graphics.SurfaceTexture;
import android.opengl.GLUtils;
import javax.microedition.khronos.egl.EGL10;
import javax.microedition.khronos.egl.EGLConfig;
import javax.microedition.khronos.egl.EGLContext;
import javax.microedition.khronos.egl.EGLDisplay;
import javax.microedition.khronos.egl.EGLSurface;
import javax.microedition.khronos.opengles.GL10;

/* compiled from: r8-map-id-5de51eeb0a9f20d882ec678c342273d82081a8075cb4f410cfa24668f2c1617a */
/* loaded from: classes2.dex */
public final class nw4 extends Thread {
    public final SurfaceTexture a;
    public volatile boolean b;
    public boolean c;
    public final /* synthetic */ ow4 d;

    public nw4(ow4 ow4Var, SurfaceTexture surfaceTexture) {
        this.d = ow4Var;
        this.a = surfaceTexture;
    }

    public final void a() {
        ow4 ow4Var;
        ew4 ew4Var;
        ow4 ow4Var2 = this.d;
        EGL10 egl10 = (EGL10) EGLContext.getEGL();
        ow4Var2.r = egl10;
        EGLDisplay eglGetDisplay = egl10.eglGetDisplay(EGL10.EGL_DEFAULT_DISPLAY);
        ow4Var2.f = eglGetDisplay;
        EGLDisplay eGLDisplay = EGL10.EGL_NO_DISPLAY;
        EGL10 egl102 = ow4Var2.r;
        if (eglGetDisplay == eGLDisplay) {
            lec.j(GLUtils.getEGLErrorString(egl102.eglGetError()), "eglGetDisplay failed ");
            return;
        }
        if (!egl102.eglInitialize(eglGetDisplay, new int[2])) {
            lec.j(GLUtils.getEGLErrorString(ow4Var2.r.eglGetError()), "eglInitialize failed ");
            return;
        }
        byte b = 1;
        int[] iArr = new int[1];
        EGLConfig[] eGLConfigArr = new EGLConfig[1];
        int[] iArr2 = k54.l(ow4Var2.getContext()).h() ? new int[]{12324, 8, 12323, 8, 12322, 8, 12321, 8, 12325, 16, 12344} : new int[]{12352, 4, 12324, 8, 12323, 8, 12322, 8, 12321, 8, 12325, 16, 12326, 0, 12338, 1, 12337, ow4Var2.getMsaaSamples(), 12344};
        ow4Var2.s = null;
        if (!k54.l(ow4Var2.getContext()).h() && ow4Var2.r.eglChooseConfig(ow4Var2.f, iArr2, eGLConfigArr, 1, iArr) && iArr[0] != 0) {
            ow4Var2.s = eGLConfigArr[0];
        } else if (!ow4Var2.r.eglChooseConfig(ow4Var2.f, new int[]{12352, 4, 12324, 8, 12323, 8, 12322, 8, 12321, 8, 12325, 16, 12326, 0, 12344}, eGLConfigArr, 1, iArr)) {
            p32.b(GLUtils.getEGLErrorString(ow4Var2.r.eglGetError()), "eglChooseConfig failed ");
            return;
        } else if (iArr[0] > 0) {
            ow4Var2.s = eGLConfigArr[0];
        }
        EGLConfig eGLConfig = ow4Var2.s;
        if (eGLConfig == null) {
            ql4.i("eglConfig not initialized");
            return;
        }
        int i = ow4Var2.T == 4 ? 3 : 2;
        EGL10 egl103 = ow4Var2.r;
        EGLDisplay eGLDisplay2 = ow4Var2.f;
        EGLContext eGLContext = EGL10.EGL_NO_CONTEXT;
        EGLContext eglCreateContext = egl103.eglCreateContext(eGLDisplay2, eGLConfig, eGLContext, new int[]{12440, i, 12344});
        ow4Var2.n = eglCreateContext;
        if (eglCreateContext == null || eglCreateContext == eGLContext) {
            i8d.g(ow4Var2.r.eglGetError(), "eglCreateContext failed: ");
            return;
        }
        ow4Var2.c();
        ow4Var2.h = ow4Var2.r.eglCreateWindowSurface(ow4Var2.f, ow4Var2.s, ow4Var2.c, null);
        ow4Var2.c();
        EGLSurface eGLSurface = ow4Var2.h;
        if (eGLSurface == null || eGLSurface == EGL10.EGL_NO_SURFACE) {
            int eglGetError = ow4Var2.r.eglGetError();
            if (eglGetError != 12299) {
                lec.j(GLUtils.getEGLErrorString(eglGetError), "eglCreateWindowSurface failed ");
                return;
            }
            if4.d("eglCreateWindowSurface returned EGL10.EGL_BAD_NATIVE_WINDOW");
        } else if (!ow4Var2.r.eglMakeCurrent(ow4Var2.f, eGLSurface, eGLSurface, ow4Var2.n)) {
            lec.j(GLUtils.getEGLErrorString(ow4Var2.r.eglGetError()), "eglMakeCurrent failed ");
            return;
        } else {
            ow4Var2.c();
            ow4Var2.w = (GL10) ow4Var2.n.getGL();
            ow4Var2.c();
        }
        this.d.d();
        long nanoTime = System.nanoTime();
        while (!this.b) {
            synchronized (this.d) {
                if (this.d.I && (ew4Var = (ow4Var = this.d).b) != null) {
                    ow4Var.f(ew4Var);
                    this.d.I = false;
                }
            }
            ow4 ow4Var3 = this.d;
            if (ow4Var3.b != null && !ow4Var3.H) {
                long nanoTime2 = System.nanoTime();
                this.d.e((nanoTime2 - nanoTime) / 1.0E9f);
                if (!this.c) {
                    this.c = true;
                    ul.e3(new mw4(this, b));
                }
                nanoTime = nanoTime2;
            }
            try {
                ow4 ow4Var4 = this.d;
                if (ow4Var4.b == null || ow4Var4.H) {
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
    /* JADX WARN: Type inference failed for: r4v4, types: [ow4] */
    @Override // java.lang.Thread, java.lang.Runnable
    public final void run() {
        synchronized (this.d.d) {
            if (this.b) {
                return;
            }
            ow4 ow4Var = this.d;
            ow4Var.c = this.a;
            ow4Var.I = true;
            try {
                try {
                    a();
                } catch (Exception e) {
                    if (!this.b) {
                        if4.g(e, true);
                        ul.e3(new mw4(this, (byte) 0));
                    }
                }
            } finally {
                this.d.i();
            }
        }
    }
}
