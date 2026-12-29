// default package

import android.graphics.SurfaceTexture;
import android.opengl.GLUtils;
import javax.microedition.khronos.egl.EGL10;
import javax.microedition.khronos.egl.EGLConfig;
import javax.microedition.khronos.egl.EGLContext;
import javax.microedition.khronos.egl.EGLDisplay;
import javax.microedition.khronos.egl.EGLSurface;
import javax.microedition.khronos.opengles.GL10;

/* compiled from: r8-map-id-80f442ce48ae42fabd79fbd0d7a484445be3ed7e1c184def97fcdb339fcba78b */
/* loaded from: classes2.dex */
public final class ky4 extends Thread {
    public final SurfaceTexture a;
    public volatile boolean b;
    public boolean c;
    public final /* synthetic */ ly4 d;

    public ky4(ly4 ly4Var, SurfaceTexture surfaceTexture) {
        this.d = ly4Var;
        this.a = surfaceTexture;
    }

    public final void a() {
        ly4 ly4Var;
        by4 by4Var;
        ly4 ly4Var2 = this.d;
        EGL10 egl10 = (EGL10) EGLContext.getEGL();
        ly4Var2.r = egl10;
        EGLDisplay eglGetDisplay = egl10.eglGetDisplay(EGL10.EGL_DEFAULT_DISPLAY);
        ly4Var2.f = eglGetDisplay;
        EGLDisplay eGLDisplay = EGL10.EGL_NO_DISPLAY;
        EGL10 egl102 = ly4Var2.r;
        if (eglGetDisplay == eGLDisplay) {
            cze.m(GLUtils.getEGLErrorString(egl102.eglGetError()), "eglGetDisplay failed ");
            return;
        }
        if (!egl102.eglInitialize(eglGetDisplay, new int[2])) {
            cze.m(GLUtils.getEGLErrorString(ly4Var2.r.eglGetError()), "eglInitialize failed ");
            return;
        }
        byte b = 1;
        int[] iArr = new int[1];
        EGLConfig[] eGLConfigArr = new EGLConfig[1];
        int[] iArr2 = i64.m(ly4Var2.getContext()).i() ? new int[]{12324, 8, 12323, 8, 12322, 8, 12321, 8, 12325, 16, 12344} : new int[]{12352, 4, 12324, 8, 12323, 8, 12322, 8, 12321, 8, 12325, 16, 12326, 0, 12338, 1, 12337, ly4Var2.getMsaaSamples(), 12344};
        ly4Var2.s = null;
        if (!i64.m(ly4Var2.getContext()).i() && ly4Var2.r.eglChooseConfig(ly4Var2.f, iArr2, eGLConfigArr, 1, iArr) && iArr[0] != 0) {
            ly4Var2.s = eGLConfigArr[0];
        } else if (!ly4Var2.r.eglChooseConfig(ly4Var2.f, new int[]{12352, 4, 12324, 8, 12323, 8, 12322, 8, 12321, 8, 12325, 16, 12326, 0, 12344}, eGLConfigArr, 1, iArr)) {
            ay1.b(GLUtils.getEGLErrorString(ly4Var2.r.eglGetError()), "eglChooseConfig failed ");
            return;
        } else if (iArr[0] > 0) {
            ly4Var2.s = eGLConfigArr[0];
        }
        EGLConfig eGLConfig = ly4Var2.s;
        if (eGLConfig == null) {
            gn4.h("eglConfig not initialized");
            return;
        }
        int i = ly4Var2.W == 4 ? 3 : 2;
        EGL10 egl103 = ly4Var2.r;
        EGLDisplay eGLDisplay2 = ly4Var2.f;
        EGLContext eGLContext = EGL10.EGL_NO_CONTEXT;
        EGLContext eglCreateContext = egl103.eglCreateContext(eGLDisplay2, eGLConfig, eGLContext, new int[]{12440, i, 12344});
        ly4Var2.n = eglCreateContext;
        if (eglCreateContext == null || eglCreateContext == eGLContext) {
            i3g.g(ly4Var2.r.eglGetError(), "eglCreateContext failed: ");
            return;
        }
        ly4Var2.c();
        ly4Var2.h = ly4Var2.r.eglCreateWindowSurface(ly4Var2.f, ly4Var2.s, ly4Var2.c, null);
        ly4Var2.c();
        EGLSurface eGLSurface = ly4Var2.h;
        if (eGLSurface == null || eGLSurface == EGL10.EGL_NO_SURFACE) {
            int eglGetError = ly4Var2.r.eglGetError();
            if (eglGetError != 12299) {
                cze.m(GLUtils.getEGLErrorString(eglGetError), "eglCreateWindowSurface failed ");
                return;
            }
            ug4.d("eglCreateWindowSurface returned EGL10.EGL_BAD_NATIVE_WINDOW");
        } else if (!ly4Var2.r.eglMakeCurrent(ly4Var2.f, eGLSurface, eGLSurface, ly4Var2.n)) {
            cze.m(GLUtils.getEGLErrorString(ly4Var2.r.eglGetError()), "eglMakeCurrent failed ");
            return;
        } else {
            ly4Var2.c();
            ly4Var2.w = (GL10) ly4Var2.n.getGL();
            ly4Var2.c();
        }
        this.d.d();
        long nanoTime = System.nanoTime();
        while (!this.b) {
            synchronized (this.d) {
                if (this.d.L && (by4Var = (ly4Var = this.d).b) != null) {
                    ly4Var.f(by4Var);
                    this.d.L = false;
                }
            }
            ly4 ly4Var3 = this.d;
            if (ly4Var3.b != null && !ly4Var3.K) {
                long nanoTime2 = System.nanoTime();
                this.d.e((nanoTime2 - nanoTime) / 1.0E9f);
                if (!this.c) {
                    this.c = true;
                    nm.h3(new jy4(this, b));
                }
                nanoTime = nanoTime2;
            }
            try {
                ly4 ly4Var4 = this.d;
                if (ly4Var4.b == null || ly4Var4.K) {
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
    /* JADX WARN: Type inference failed for: r4v4, types: [ly4] */
    @Override // java.lang.Thread, java.lang.Runnable
    public final void run() {
        synchronized (this.d.d) {
            if (this.b) {
                return;
            }
            ly4 ly4Var = this.d;
            ly4Var.c = this.a;
            ly4Var.L = true;
            try {
                try {
                    a();
                } catch (Exception e) {
                    if (!this.b) {
                        ug4.g(e, true);
                        nm.h3(new jy4(this, (byte) 0));
                    }
                }
            } finally {
                this.d.i();
            }
        }
    }
}
