// default package

import android.content.Context;
import android.opengl.EGL14;
import android.opengl.EGLConfig;
import android.opengl.EGLContext;
import android.opengl.EGLDisplay;
import android.opengl.EGLSurface;
import android.os.Handler;
import android.os.HandlerThread;
import java.util.ArrayList;
import java.util.concurrent.atomic.AtomicBoolean;

/* compiled from: r8-map-id-7bfe5b19638e8f1970d503d8f2e7d2c0354244465e818af8d3e4f652bc60daf6 */
/* loaded from: classes2.dex */
public final class uxc {
    public final Context a;
    public final Handler b;
    public final int c;
    public final byte d;
    public final ArrayList e = new ArrayList();
    public volatile wxc[] f = new wxc[0];
    public final AtomicBoolean g = new AtomicBoolean();
    public final int[] h = new int[2];
    public EGLDisplay i = EGL14.EGL_NO_DISPLAY;
    public EGLContext j = EGL14.EGL_NO_CONTEXT;
    public EGLSurface k = EGL14.EGL_NO_SURFACE;
    public EGLConfig l;
    public rn3 m;
    public rn3 n;
    public rn3 o;
    public long p;
    public long q;
    public int r;

    /* JADX WARN: Multi-variable type inference failed */
    public uxc(Context context, int i) {
        this.a = context;
        this.d = i;
        this.c = Math.max(1, Math.min(ds7.V2, Math.round(context.getResources().getDisplayMetrics().density * 42.0f)));
        HandlerThread handlerThread = new HandlerThread("WalletDiamondTextures");
        handlerThread.start();
        this.b = new Handler(handlerThread.getLooper());
    }

    public final void a() {
        EGLDisplay eglGetDisplay = EGL14.eglGetDisplay(0);
        this.i = eglGetDisplay;
        int[] iArr = new int[2];
        if (!EGL14.eglInitialize(eglGetDisplay, iArr, 0, iArr, 1)) {
            jnb.g("Wallet EGL initialize failed");
            return;
        }
        EGLConfig[] eGLConfigArr = new EGLConfig[1];
        int[] iArr2 = new int[1];
        if (!EGL14.eglChooseConfig(this.i, new int[]{12352, 64, 12339, 5, 12324, 8, 12323, 8, 12322, 8, 12321, 8, 12344}, 0, eGLConfigArr, 0, 1, iArr2, 0) || iArr2[0] == 0) {
            jnb.g("Wallet EGL config failed");
            return;
        }
        EGLConfig eGLConfig = eGLConfigArr[0];
        this.l = eGLConfig;
        this.j = EGL14.eglCreateContext(this.i, eGLConfig, EGL14.EGL_NO_CONTEXT, new int[]{12440, 3, 12344}, 0);
        EGLSurface eglCreatePbufferSurface = EGL14.eglCreatePbufferSurface(this.i, this.l, new int[]{12375, 1, 12374, 1, 12344}, 0);
        this.k = eglCreatePbufferSurface;
        if (!EGL14.eglMakeCurrent(this.i, eglCreatePbufferSurface, eglCreatePbufferSurface, this.j)) {
            jnb.g("Wallet EGL context failed");
            return;
        }
        Context context = this.a;
        rn3 rn3Var = new rn3(context, 2);
        byte b = this.d;
        rn3Var.C = b;
        this.m = rn3Var;
        rn3 rn3Var2 = new rn3(context, 2);
        rn3Var2.C = b;
        this.n = rn3Var2;
        this.q = 0L;
        this.p = 0L;
        this.r = 0;
    }

    public final void b() {
        rn3 rn3Var = this.m;
        if (rn3Var != null) {
            rn3Var.b();
        }
        rn3 rn3Var2 = this.n;
        if (rn3Var2 != null) {
            rn3Var2.b();
        }
        rn3 rn3Var3 = this.o;
        if (rn3Var3 != null) {
            rn3Var3.b();
        }
        this.o = null;
        this.n = null;
        this.m = null;
        EGLDisplay eGLDisplay = this.i;
        EGLSurface eGLSurface = EGL14.EGL_NO_SURFACE;
        EGL14.eglMakeCurrent(eGLDisplay, eGLSurface, eGLSurface, EGL14.EGL_NO_CONTEXT);
        EGL14.eglDestroySurface(this.i, this.k);
        EGL14.eglDestroyContext(this.i, this.j);
        EGL14.eglTerminate(this.i);
        EGL14.eglReleaseThread();
        this.i = EGL14.EGL_NO_DISPLAY;
        this.j = EGL14.EGL_NO_CONTEXT;
        this.k = EGL14.EGL_NO_SURFACE;
    }

    public final void c() {
        if (this.g.compareAndSet(false, true)) {
            this.b.post(new hqc(this, (byte) 15));
        }
    }
}
