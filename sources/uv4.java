// default package

import android.graphics.SurfaceTexture;
import android.opengl.GLUtils;
import javax.microedition.khronos.egl.EGL10;
import javax.microedition.khronos.egl.EGLConfig;
import javax.microedition.khronos.egl.EGLContext;
import javax.microedition.khronos.egl.EGLDisplay;
import javax.microedition.khronos.egl.EGLSurface;
import javax.microedition.khronos.opengles.GL10;

/* compiled from: r8-map-id-bcf06262cfde7327881513c3839b00e8b54d10f5809a1186296eb4ff90dac55e */
/* loaded from: classes2.dex */
public final class uv4 extends Thread {
    public final SurfaceTexture a;
    public volatile boolean b;
    public boolean c;
    public final /* synthetic */ vv4 d;

    public uv4(vv4 vv4Var, SurfaceTexture surfaceTexture) {
        this.d = vv4Var;
        this.a = surfaceTexture;
    }

    public final void a() {
        vv4 vv4Var;
        lv4 lv4Var;
        vv4 vv4Var2 = this.d;
        EGL10 egl10 = (EGL10) EGLContext.getEGL();
        vv4Var2.r = egl10;
        EGLDisplay eglGetDisplay = egl10.eglGetDisplay(EGL10.EGL_DEFAULT_DISPLAY);
        vv4Var2.f = eglGetDisplay;
        EGLDisplay eGLDisplay = EGL10.EGL_NO_DISPLAY;
        EGL10 egl102 = vv4Var2.r;
        if (eglGetDisplay == eGLDisplay) {
            v8f.l(GLUtils.getEGLErrorString(egl102.eglGetError()), "eglGetDisplay failed ");
            return;
        }
        if (!egl102.eglInitialize(eglGetDisplay, new int[2])) {
            v8f.l(GLUtils.getEGLErrorString(vv4Var2.r.eglGetError()), "eglInitialize failed ");
            return;
        }
        byte b = 1;
        int[] iArr = new int[1];
        EGLConfig[] eGLConfigArr = new EGLConfig[1];
        int[] iArr2 = k44.l(vv4Var2.getContext()).h() ? new int[]{12324, 8, 12323, 8, 12322, 8, 12321, 8, 12325, 16, 12344} : new int[]{12352, 4, 12324, 8, 12323, 8, 12322, 8, 12321, 8, 12325, 16, 12326, 0, 12338, 1, 12337, vv4Var2.getMsaaSamples(), 12344};
        vv4Var2.s = null;
        if (!k44.l(vv4Var2.getContext()).h() && vv4Var2.r.eglChooseConfig(vv4Var2.f, iArr2, eGLConfigArr, 1, iArr) && iArr[0] != 0) {
            vv4Var2.s = eGLConfigArr[0];
        } else if (!vv4Var2.r.eglChooseConfig(vv4Var2.f, new int[]{12352, 4, 12324, 8, 12323, 8, 12322, 8, 12321, 8, 12325, 16, 12326, 0, 12344}, eGLConfigArr, 1, iArr)) {
            zw1.b(GLUtils.getEGLErrorString(vv4Var2.r.eglGetError()), "eglChooseConfig failed ");
            return;
        } else if (iArr[0] > 0) {
            vv4Var2.s = eGLConfigArr[0];
        }
        EGLConfig eGLConfig = vv4Var2.s;
        if (eGLConfig == null) {
            tk4.h("eglConfig not initialized");
            return;
        }
        int i = vv4Var2.W == 4 ? 3 : 2;
        EGL10 egl103 = vv4Var2.r;
        EGLDisplay eGLDisplay2 = vv4Var2.f;
        EGLContext eGLContext = EGL10.EGL_NO_CONTEXT;
        EGLContext eglCreateContext = egl103.eglCreateContext(eGLDisplay2, eGLConfig, eGLContext, new int[]{12440, i, 12344});
        vv4Var2.n = eglCreateContext;
        if (eglCreateContext == null || eglCreateContext == eGLContext) {
            scg.f(vv4Var2.r.eglGetError(), "eglCreateContext failed: ");
            return;
        }
        vv4Var2.c();
        vv4Var2.h = vv4Var2.r.eglCreateWindowSurface(vv4Var2.f, vv4Var2.s, vv4Var2.c, null);
        vv4Var2.c();
        EGLSurface eGLSurface = vv4Var2.h;
        if (eGLSurface == null || eGLSurface == EGL10.EGL_NO_SURFACE) {
            int eglGetError = vv4Var2.r.eglGetError();
            if (eglGetError != 12299) {
                v8f.l(GLUtils.getEGLErrorString(eglGetError), "eglCreateWindowSurface failed ");
                return;
            }
            qe4.d("eglCreateWindowSurface returned EGL10.EGL_BAD_NATIVE_WINDOW");
        } else if (!vv4Var2.r.eglMakeCurrent(vv4Var2.f, eGLSurface, eGLSurface, vv4Var2.n)) {
            v8f.l(GLUtils.getEGLErrorString(vv4Var2.r.eglGetError()), "eglMakeCurrent failed ");
            return;
        } else {
            vv4Var2.c();
            vv4Var2.w = (GL10) vv4Var2.n.getGL();
            vv4Var2.c();
        }
        this.d.d();
        long nanoTime = System.nanoTime();
        while (!this.b) {
            synchronized (this.d) {
                if (this.d.L && (lv4Var = (vv4Var = this.d).b) != null) {
                    vv4Var.f(lv4Var);
                    this.d.L = false;
                }
            }
            vv4 vv4Var3 = this.d;
            if (vv4Var3.b != null && !vv4Var3.K) {
                long nanoTime2 = System.nanoTime();
                this.d.e((nanoTime2 - nanoTime) / 1.0E9f);
                if (!this.c) {
                    this.c = true;
                    pm.h3(new tv4(this, b));
                }
                nanoTime = nanoTime2;
            }
            try {
                vv4 vv4Var4 = this.d;
                if (vv4Var4.b == null || vv4Var4.K) {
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
    /* JADX WARN: Type inference failed for: r4v4, types: [vv4] */
    @Override // java.lang.Thread, java.lang.Runnable
    public final void run() {
        synchronized (this.d.d) {
            if (this.b) {
                return;
            }
            vv4 vv4Var = this.d;
            vv4Var.c = this.a;
            vv4Var.L = true;
            try {
                try {
                    a();
                } catch (Exception e) {
                    if (!this.b) {
                        qe4.g(e, true);
                        pm.h3(new tv4(this, (byte) 0));
                    }
                }
            } finally {
                this.d.i();
            }
        }
    }
}
