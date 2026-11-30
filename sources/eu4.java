// default package

import android.graphics.SurfaceTexture;
import android.opengl.GLUtils;
import javax.microedition.khronos.egl.EGL10;
import javax.microedition.khronos.egl.EGLConfig;
import javax.microedition.khronos.egl.EGLContext;
import javax.microedition.khronos.egl.EGLDisplay;
import javax.microedition.khronos.egl.EGLSurface;
import javax.microedition.khronos.opengles.GL10;

/* compiled from: r8-map-id-95adefebf0e7cafb5e06a9f2fc60f8b44e360f7f761004b2176a9636622390f5 */
/* loaded from: classes2.dex */
public final class eu4 extends Thread {
    public final SurfaceTexture a;
    public volatile boolean b;
    public boolean c;
    public final /* synthetic */ fu4 d;

    public eu4(fu4 fu4Var, SurfaceTexture surfaceTexture) {
        this.d = fu4Var;
        this.a = surfaceTexture;
    }

    public final void a() {
        fu4 fu4Var;
        vt4 vt4Var;
        fu4 fu4Var2 = this.d;
        EGL10 egl10 = (EGL10) EGLContext.getEGL();
        fu4Var2.r = egl10;
        EGLDisplay eglGetDisplay = egl10.eglGetDisplay(EGL10.EGL_DEFAULT_DISPLAY);
        fu4Var2.f = eglGetDisplay;
        EGLDisplay eGLDisplay = EGL10.EGL_NO_DISPLAY;
        EGL10 egl102 = fu4Var2.r;
        if (eglGetDisplay == eGLDisplay) {
            wtb.p(GLUtils.getEGLErrorString(egl102.eglGetError()), "eglGetDisplay failed ");
            return;
        }
        if (!egl102.eglInitialize(eglGetDisplay, new int[2])) {
            wtb.p(GLUtils.getEGLErrorString(fu4Var2.r.eglGetError()), "eglInitialize failed ");
            return;
        }
        byte b = 1;
        int[] iArr = new int[1];
        EGLConfig[] eGLConfigArr = new EGLConfig[1];
        int[] iArr2 = l34.l(fu4Var2.getContext()).h() ? new int[]{12324, 8, 12323, 8, 12322, 8, 12321, 8, 12325, 16, 12344} : new int[]{12352, 4, 12324, 8, 12323, 8, 12322, 8, 12321, 8, 12325, 16, 12326, 0, 12338, 1, 12337, fu4Var2.getMsaaSamples(), 12344};
        fu4Var2.s = null;
        if (!l34.l(fu4Var2.getContext()).h() && fu4Var2.r.eglChooseConfig(fu4Var2.f, iArr2, eGLConfigArr, 1, iArr) && iArr[0] != 0) {
            fu4Var2.s = eGLConfigArr[0];
        } else if (!fu4Var2.r.eglChooseConfig(fu4Var2.f, new int[]{12352, 4, 12324, 8, 12323, 8, 12322, 8, 12321, 8, 12325, 16, 12326, 0, 12344}, eGLConfigArr, 1, iArr)) {
            h22.c(GLUtils.getEGLErrorString(fu4Var2.r.eglGetError()), "eglChooseConfig failed ");
            return;
        } else if (iArr[0] > 0) {
            fu4Var2.s = eGLConfigArr[0];
        }
        EGLConfig eGLConfig = fu4Var2.s;
        if (eGLConfig == null) {
            uj4.l("eglConfig not initialized");
            return;
        }
        int i = fu4Var2.T == 4 ? 3 : 2;
        EGL10 egl103 = fu4Var2.r;
        EGLDisplay eGLDisplay2 = fu4Var2.f;
        EGLContext eGLContext = EGL10.EGL_NO_CONTEXT;
        EGLContext eglCreateContext = egl103.eglCreateContext(eGLDisplay2, eGLConfig, eGLContext, new int[]{12440, i, 12344});
        fu4Var2.n = eglCreateContext;
        if (eglCreateContext == null || eglCreateContext == eGLContext) {
            m6d.e(fu4Var2.r.eglGetError(), "eglCreateContext failed: ");
            return;
        }
        fu4Var2.c();
        fu4Var2.h = fu4Var2.r.eglCreateWindowSurface(fu4Var2.f, fu4Var2.s, fu4Var2.c, null);
        fu4Var2.c();
        EGLSurface eGLSurface = fu4Var2.h;
        if (eGLSurface == null || eGLSurface == EGL10.EGL_NO_SURFACE) {
            int eglGetError = fu4Var2.r.eglGetError();
            if (eglGetError != 12299) {
                wtb.p(GLUtils.getEGLErrorString(eglGetError), "eglCreateWindowSurface failed ");
                return;
            }
            yc4.d("eglCreateWindowSurface returned EGL10.EGL_BAD_NATIVE_WINDOW");
        } else if (!fu4Var2.r.eglMakeCurrent(fu4Var2.f, eGLSurface, eGLSurface, fu4Var2.n)) {
            wtb.p(GLUtils.getEGLErrorString(fu4Var2.r.eglGetError()), "eglMakeCurrent failed ");
            return;
        } else {
            fu4Var2.c();
            fu4Var2.w = (GL10) fu4Var2.n.getGL();
            fu4Var2.c();
        }
        this.d.d();
        long nanoTime = System.nanoTime();
        while (!this.b) {
            synchronized (this.d) {
                if (this.d.I && (vt4Var = (fu4Var = this.d).b) != null) {
                    fu4Var.f(vt4Var);
                    this.d.I = false;
                }
            }
            fu4 fu4Var3 = this.d;
            if (fu4Var3.b != null && !fu4Var3.H) {
                long nanoTime2 = System.nanoTime();
                this.d.e((nanoTime2 - nanoTime) / 1.0E9f);
                if (!this.c) {
                    this.c = true;
                    gl.d3(new du4(this, b));
                }
                nanoTime = nanoTime2;
            }
            try {
                fu4 fu4Var4 = this.d;
                if (fu4Var4.b == null || fu4Var4.H) {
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
    /* JADX WARN: Type inference failed for: r4v4, types: [fu4] */
    @Override // java.lang.Thread, java.lang.Runnable
    public final void run() {
        synchronized (this.d.d) {
            if (this.b) {
                return;
            }
            fu4 fu4Var = this.d;
            fu4Var.c = this.a;
            fu4Var.I = true;
            try {
                try {
                    a();
                } catch (Exception e) {
                    if (!this.b) {
                        yc4.g(e, true);
                        gl.d3(new du4(this, (byte) 0));
                    }
                }
            } finally {
                this.d.i();
            }
        }
    }
}
