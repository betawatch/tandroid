// default package

import android.graphics.SurfaceTexture;
import android.opengl.GLUtils;
import javax.microedition.khronos.egl.EGL10;
import javax.microedition.khronos.egl.EGLConfig;
import javax.microedition.khronos.egl.EGLContext;
import javax.microedition.khronos.egl.EGLDisplay;
import javax.microedition.khronos.egl.EGLSurface;
import javax.microedition.khronos.opengles.GL10;

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes2.dex */
public final class au4 extends Thread {
    public final SurfaceTexture a;
    public volatile boolean b;
    public boolean c;
    public final /* synthetic */ bu4 d;

    public au4(bu4 bu4Var, SurfaceTexture surfaceTexture) {
        this.d = bu4Var;
        this.a = surfaceTexture;
    }

    public final void a() {
        bu4 bu4Var;
        rt4 rt4Var;
        bu4 bu4Var2 = this.d;
        EGL10 egl10 = (EGL10) EGLContext.getEGL();
        bu4Var2.r = egl10;
        EGLDisplay eglGetDisplay = egl10.eglGetDisplay(EGL10.EGL_DEFAULT_DISPLAY);
        bu4Var2.f = eglGetDisplay;
        EGLDisplay eGLDisplay = EGL10.EGL_NO_DISPLAY;
        EGL10 egl102 = bu4Var2.r;
        if (eglGetDisplay == eGLDisplay) {
            o7f.m(GLUtils.getEGLErrorString(egl102.eglGetError()), "eglGetDisplay failed ");
            return;
        }
        if (!egl102.eglInitialize(eglGetDisplay, new int[2])) {
            o7f.m(GLUtils.getEGLErrorString(bu4Var2.r.eglGetError()), "eglInitialize failed ");
            return;
        }
        byte b = 1;
        int[] iArr = new int[1];
        EGLConfig[] eGLConfigArr = new EGLConfig[1];
        int[] iArr2 = s24.l(bu4Var2.getContext()).h() ? new int[]{12324, 8, 12323, 8, 12322, 8, 12321, 8, 12325, 16, 12344} : new int[]{12352, 4, 12324, 8, 12323, 8, 12322, 8, 12321, 8, 12325, 16, 12326, 0, 12338, 1, 12337, bu4Var2.getMsaaSamples(), 12344};
        bu4Var2.s = null;
        if (!s24.l(bu4Var2.getContext()).h() && bu4Var2.r.eglChooseConfig(bu4Var2.f, iArr2, eGLConfigArr, 1, iArr) && iArr[0] != 0) {
            bu4Var2.s = eGLConfigArr[0];
        } else if (!bu4Var2.r.eglChooseConfig(bu4Var2.f, new int[]{12352, 4, 12324, 8, 12323, 8, 12322, 8, 12321, 8, 12325, 16, 12326, 0, 12344}, eGLConfigArr, 1, iArr)) {
            nw1.c(GLUtils.getEGLErrorString(bu4Var2.r.eglGetError()), "eglChooseConfig failed ");
            return;
        } else if (iArr[0] > 0) {
            bu4Var2.s = eGLConfigArr[0];
        }
        EGLConfig eGLConfig = bu4Var2.s;
        if (eGLConfig == null) {
            zi4.h("eglConfig not initialized");
            return;
        }
        int i = bu4Var2.W == 4 ? 3 : 2;
        EGL10 egl103 = bu4Var2.r;
        EGLDisplay eGLDisplay2 = bu4Var2.f;
        EGLContext eGLContext = EGL10.EGL_NO_CONTEXT;
        EGLContext eglCreateContext = egl103.eglCreateContext(eGLDisplay2, eGLConfig, eGLContext, new int[]{12440, i, 12344});
        bu4Var2.n = eglCreateContext;
        if (eglCreateContext == null || eglCreateContext == eGLContext) {
            tag.g(bu4Var2.r.eglGetError(), "eglCreateContext failed: ");
            return;
        }
        bu4Var2.c();
        bu4Var2.h = bu4Var2.r.eglCreateWindowSurface(bu4Var2.f, bu4Var2.s, bu4Var2.c, null);
        bu4Var2.c();
        EGLSurface eGLSurface = bu4Var2.h;
        if (eGLSurface == null || eGLSurface == EGL10.EGL_NO_SURFACE) {
            int eglGetError = bu4Var2.r.eglGetError();
            if (eglGetError != 12299) {
                o7f.m(GLUtils.getEGLErrorString(eglGetError), "eglCreateWindowSurface failed ");
                return;
            }
            xc4.d("eglCreateWindowSurface returned EGL10.EGL_BAD_NATIVE_WINDOW");
        } else if (!bu4Var2.r.eglMakeCurrent(bu4Var2.f, eGLSurface, eGLSurface, bu4Var2.n)) {
            o7f.m(GLUtils.getEGLErrorString(bu4Var2.r.eglGetError()), "eglMakeCurrent failed ");
            return;
        } else {
            bu4Var2.c();
            bu4Var2.w = (GL10) bu4Var2.n.getGL();
            bu4Var2.c();
        }
        this.d.d();
        long nanoTime = System.nanoTime();
        while (!this.b) {
            synchronized (this.d) {
                if (this.d.L && (rt4Var = (bu4Var = this.d).b) != null) {
                    bu4Var.f(rt4Var);
                    this.d.L = false;
                }
            }
            bu4 bu4Var3 = this.d;
            if (bu4Var3.b != null && !bu4Var3.K) {
                long nanoTime2 = System.nanoTime();
                this.d.e((nanoTime2 - nanoTime) / 1.0E9f);
                if (!this.c) {
                    this.c = true;
                    pm.h3(new zt4(this, b));
                }
                nanoTime = nanoTime2;
            }
            try {
                bu4 bu4Var4 = this.d;
                if (bu4Var4.b == null || bu4Var4.K) {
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
    /* JADX WARN: Type inference failed for: r4v4, types: [bu4] */
    @Override // java.lang.Thread, java.lang.Runnable
    public final void run() {
        synchronized (this.d.d) {
            if (this.b) {
                return;
            }
            bu4 bu4Var = this.d;
            bu4Var.c = this.a;
            bu4Var.L = true;
            try {
                try {
                    a();
                } catch (Exception e) {
                    if (!this.b) {
                        xc4.g(e, true);
                        pm.h3(new zt4(this, (byte) 0));
                    }
                }
            } finally {
                this.d.i();
            }
        }
    }
}
