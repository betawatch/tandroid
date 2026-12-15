// default package

import android.graphics.SurfaceTexture;
import android.opengl.GLUtils;
import javax.microedition.khronos.egl.EGL10;
import javax.microedition.khronos.egl.EGLConfig;
import javax.microedition.khronos.egl.EGLContext;
import javax.microedition.khronos.egl.EGLDisplay;
import javax.microedition.khronos.egl.EGLSurface;
import javax.microedition.khronos.opengles.GL10;

/* compiled from: r8-map-id-b78054911641fad130f3384c0752c0d0afc6b436e2fd9729f87b5acaecd66c86 */
/* loaded from: classes2.dex */
public final class ix4 extends Thread {
    public final SurfaceTexture a;
    public volatile boolean b;
    public boolean c;
    public final /* synthetic */ jx4 d;

    public ix4(jx4 jx4Var, SurfaceTexture surfaceTexture) {
        this.d = jx4Var;
        this.a = surfaceTexture;
    }

    public final void a() {
        jx4 jx4Var;
        zw4 zw4Var;
        jx4 jx4Var2 = this.d;
        EGL10 egl10 = (EGL10) EGLContext.getEGL();
        jx4Var2.r = egl10;
        EGLDisplay eglGetDisplay = egl10.eglGetDisplay(EGL10.EGL_DEFAULT_DISPLAY);
        jx4Var2.f = eglGetDisplay;
        EGLDisplay eGLDisplay = EGL10.EGL_NO_DISPLAY;
        EGL10 egl102 = jx4Var2.r;
        if (eglGetDisplay == eGLDisplay) {
            rfc.k(GLUtils.getEGLErrorString(egl102.eglGetError()), "eglGetDisplay failed ");
            return;
        }
        if (!egl102.eglInitialize(eglGetDisplay, new int[2])) {
            rfc.k(GLUtils.getEGLErrorString(jx4Var2.r.eglGetError()), "eglInitialize failed ");
            return;
        }
        byte b = 1;
        int[] iArr = new int[1];
        EGLConfig[] eGLConfigArr = new EGLConfig[1];
        int[] iArr2 = d64.k(jx4Var2.getContext()).h() ? new int[]{12324, 8, 12323, 8, 12322, 8, 12321, 8, 12325, 16, 12344} : new int[]{12352, 4, 12324, 8, 12323, 8, 12322, 8, 12321, 8, 12325, 16, 12326, 0, 12338, 1, 12337, jx4Var2.getMsaaSamples(), 12344};
        jx4Var2.s = null;
        if (!d64.k(jx4Var2.getContext()).h() && jx4Var2.r.eglChooseConfig(jx4Var2.f, iArr2, eGLConfigArr, 1, iArr) && iArr[0] != 0) {
            jx4Var2.s = eGLConfigArr[0];
        } else if (!jx4Var2.r.eglChooseConfig(jx4Var2.f, new int[]{12352, 4, 12324, 8, 12323, 8, 12322, 8, 12321, 8, 12325, 16, 12326, 0, 12344}, eGLConfigArr, 1, iArr)) {
            p32.c(GLUtils.getEGLErrorString(jx4Var2.r.eglGetError()), "eglChooseConfig failed ");
            return;
        } else if (iArr[0] > 0) {
            jx4Var2.s = eGLConfigArr[0];
        }
        EGLConfig eGLConfig = jx4Var2.s;
        if (eGLConfig == null) {
            lm4.j("eglConfig not initialized");
            return;
        }
        int i = jx4Var2.T == 4 ? 3 : 2;
        EGL10 egl103 = jx4Var2.r;
        EGLDisplay eGLDisplay2 = jx4Var2.f;
        EGLContext eGLContext = EGL10.EGL_NO_CONTEXT;
        EGLContext eglCreateContext = egl103.eglCreateContext(eGLDisplay2, eGLConfig, eGLContext, new int[]{12440, i, 12344});
        jx4Var2.n = eglCreateContext;
        if (eglCreateContext == null || eglCreateContext == eGLContext) {
            bbd.d(jx4Var2.r.eglGetError(), "eglCreateContext failed: ");
            return;
        }
        jx4Var2.c();
        jx4Var2.h = jx4Var2.r.eglCreateWindowSurface(jx4Var2.f, jx4Var2.s, jx4Var2.c, null);
        jx4Var2.c();
        EGLSurface eGLSurface = jx4Var2.h;
        if (eGLSurface == null || eGLSurface == EGL10.EGL_NO_SURFACE) {
            int eglGetError = jx4Var2.r.eglGetError();
            if (eglGetError != 12299) {
                rfc.k(GLUtils.getEGLErrorString(eglGetError), "eglCreateWindowSurface failed ");
                return;
            }
            cg4.d("eglCreateWindowSurface returned EGL10.EGL_BAD_NATIVE_WINDOW");
        } else if (!jx4Var2.r.eglMakeCurrent(jx4Var2.f, eGLSurface, eGLSurface, jx4Var2.n)) {
            rfc.k(GLUtils.getEGLErrorString(jx4Var2.r.eglGetError()), "eglMakeCurrent failed ");
            return;
        } else {
            jx4Var2.c();
            jx4Var2.w = (GL10) jx4Var2.n.getGL();
            jx4Var2.c();
        }
        this.d.d();
        long nanoTime = System.nanoTime();
        while (!this.b) {
            synchronized (this.d) {
                if (this.d.I && (zw4Var = (jx4Var = this.d).b) != null) {
                    jx4Var.f(zw4Var);
                    this.d.I = false;
                }
            }
            jx4 jx4Var3 = this.d;
            if (jx4Var3.b != null && !jx4Var3.H) {
                long nanoTime2 = System.nanoTime();
                this.d.e((nanoTime2 - nanoTime) / 1.0E9f);
                if (!this.c) {
                    this.c = true;
                    bm.f3(new hx4(this, b));
                }
                nanoTime = nanoTime2;
            }
            try {
                jx4 jx4Var4 = this.d;
                if (jx4Var4.b == null || jx4Var4.H) {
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
    /* JADX WARN: Type inference failed for: r4v4, types: [jx4] */
    @Override // java.lang.Thread, java.lang.Runnable
    public final void run() {
        synchronized (this.d.d) {
            if (this.b) {
                return;
            }
            jx4 jx4Var = this.d;
            jx4Var.c = this.a;
            jx4Var.I = true;
            try {
                try {
                    a();
                } catch (Exception e) {
                    if (!this.b) {
                        cg4.g(e, true);
                        bm.f3(new hx4(this, (byte) 0));
                    }
                }
            } finally {
                this.d.i();
            }
        }
    }
}
