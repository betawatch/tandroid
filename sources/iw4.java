// default package

import android.graphics.SurfaceTexture;
import android.opengl.GLUtils;
import javax.microedition.khronos.egl.EGL10;
import javax.microedition.khronos.egl.EGLConfig;
import javax.microedition.khronos.egl.EGLContext;
import javax.microedition.khronos.egl.EGLDisplay;
import javax.microedition.khronos.egl.EGLSurface;
import javax.microedition.khronos.opengles.GL10;

/* compiled from: r8-map-id-e84016baf83ee6cb55ff22501fdcc2c2e94f3fd00bd2ab1c2437e097524e6461 */
/* loaded from: classes2.dex */
public final class iw4 extends Thread {
    public final SurfaceTexture a;
    public volatile boolean b;
    public boolean c;
    public final /* synthetic */ jw4 d;

    public iw4(jw4 jw4Var, SurfaceTexture surfaceTexture) {
        this.d = jw4Var;
        this.a = surfaceTexture;
    }

    public final void a() {
        jw4 jw4Var;
        zv4 zv4Var;
        jw4 jw4Var2 = this.d;
        EGL10 egl10 = (EGL10) EGLContext.getEGL();
        jw4Var2.r = egl10;
        EGLDisplay eglGetDisplay = egl10.eglGetDisplay(EGL10.EGL_DEFAULT_DISPLAY);
        jw4Var2.f = eglGetDisplay;
        EGLDisplay eGLDisplay = EGL10.EGL_NO_DISPLAY;
        EGL10 egl102 = jw4Var2.r;
        if (eglGetDisplay == eGLDisplay) {
            ucc.j(GLUtils.getEGLErrorString(egl102.eglGetError()), "eglGetDisplay failed ");
            return;
        }
        if (!egl102.eglInitialize(eglGetDisplay, new int[2])) {
            ucc.j(GLUtils.getEGLErrorString(jw4Var2.r.eglGetError()), "eglInitialize failed ");
            return;
        }
        byte b = 1;
        int[] iArr = new int[1];
        EGLConfig[] eGLConfigArr = new EGLConfig[1];
        int[] iArr2 = g54.l(jw4Var2.getContext()).h() ? new int[]{12324, 8, 12323, 8, 12322, 8, 12321, 8, 12325, 16, 12344} : new int[]{12352, 4, 12324, 8, 12323, 8, 12322, 8, 12321, 8, 12325, 16, 12326, 0, 12338, 1, 12337, jw4Var2.getMsaaSamples(), 12344};
        jw4Var2.s = null;
        if (!g54.l(jw4Var2.getContext()).h() && jw4Var2.r.eglChooseConfig(jw4Var2.f, iArr2, eGLConfigArr, 1, iArr) && iArr[0] != 0) {
            jw4Var2.s = eGLConfigArr[0];
        } else if (!jw4Var2.r.eglChooseConfig(jw4Var2.f, new int[]{12352, 4, 12324, 8, 12323, 8, 12322, 8, 12321, 8, 12325, 16, 12326, 0, 12344}, eGLConfigArr, 1, iArr)) {
            k32.b(GLUtils.getEGLErrorString(jw4Var2.r.eglGetError()), "eglChooseConfig failed ");
            return;
        } else if (iArr[0] > 0) {
            jw4Var2.s = eGLConfigArr[0];
        }
        EGLConfig eGLConfig = jw4Var2.s;
        if (eGLConfig == null) {
            ol4.i("eglConfig not initialized");
            return;
        }
        int i = jw4Var2.T == 4 ? 3 : 2;
        EGL10 egl103 = jw4Var2.r;
        EGLDisplay eGLDisplay2 = jw4Var2.f;
        EGLContext eGLContext = EGL10.EGL_NO_CONTEXT;
        EGLContext eglCreateContext = egl103.eglCreateContext(eGLDisplay2, eGLConfig, eGLContext, new int[]{12440, i, 12344});
        jw4Var2.n = eglCreateContext;
        if (eglCreateContext == null || eglCreateContext == eGLContext) {
            b8d.g(jw4Var2.r.eglGetError(), "eglCreateContext failed: ");
            return;
        }
        jw4Var2.c();
        jw4Var2.h = jw4Var2.r.eglCreateWindowSurface(jw4Var2.f, jw4Var2.s, jw4Var2.c, null);
        jw4Var2.c();
        EGLSurface eGLSurface = jw4Var2.h;
        if (eGLSurface == null || eGLSurface == EGL10.EGL_NO_SURFACE) {
            int eglGetError = jw4Var2.r.eglGetError();
            if (eglGetError != 12299) {
                ucc.j(GLUtils.getEGLErrorString(eglGetError), "eglCreateWindowSurface failed ");
                return;
            }
            ef4.d("eglCreateWindowSurface returned EGL10.EGL_BAD_NATIVE_WINDOW");
        } else if (!jw4Var2.r.eglMakeCurrent(jw4Var2.f, eGLSurface, eGLSurface, jw4Var2.n)) {
            ucc.j(GLUtils.getEGLErrorString(jw4Var2.r.eglGetError()), "eglMakeCurrent failed ");
            return;
        } else {
            jw4Var2.c();
            jw4Var2.w = (GL10) jw4Var2.n.getGL();
            jw4Var2.c();
        }
        this.d.d();
        long nanoTime = System.nanoTime();
        while (!this.b) {
            synchronized (this.d) {
                if (this.d.I && (zv4Var = (jw4Var = this.d).b) != null) {
                    jw4Var.f(zv4Var);
                    this.d.I = false;
                }
            }
            jw4 jw4Var3 = this.d;
            if (jw4Var3.b != null && !jw4Var3.H) {
                long nanoTime2 = System.nanoTime();
                this.d.e((nanoTime2 - nanoTime) / 1.0E9f);
                if (!this.c) {
                    this.c = true;
                    pl.e3(new hw4(this, b));
                }
                nanoTime = nanoTime2;
            }
            try {
                jw4 jw4Var4 = this.d;
                if (jw4Var4.b == null || jw4Var4.H) {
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
    /* JADX WARN: Type inference failed for: r4v4, types: [jw4] */
    @Override // java.lang.Thread, java.lang.Runnable
    public final void run() {
        synchronized (this.d.d) {
            if (this.b) {
                return;
            }
            jw4 jw4Var = this.d;
            jw4Var.c = this.a;
            jw4Var.I = true;
            try {
                try {
                    a();
                } catch (Exception e) {
                    if (!this.b) {
                        ef4.g(e, true);
                        pl.e3(new hw4(this, (byte) 0));
                    }
                }
            } finally {
                this.d.i();
            }
        }
    }
}
