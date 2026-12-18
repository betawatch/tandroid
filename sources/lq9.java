// default package

import android.graphics.Bitmap;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.Rect;
import android.graphics.RectF;
import android.graphics.SurfaceTexture;
import android.opengl.GLES20;
import j$.util.DesugarCollections;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Map;
import javax.microedition.khronos.egl.EGL10;
import javax.microedition.khronos.egl.EGLConfig;
import javax.microedition.khronos.egl.EGLContext;
import javax.microedition.khronos.egl.EGLDisplay;
import javax.microedition.khronos.egl.EGLSurface;

/* compiled from: r8-map-id-0fa3f9ba74c9093ab231540653aba3c6426b165421133f82afcc28c1ac56dfa3 */
/* loaded from: classes2.dex */
public final class lq9 extends ju3 {
    public final /* synthetic */ nq9 H;
    public final SurfaceTexture a;
    public EGL10 b;
    public EGLDisplay c;
    public EGLContext d;
    public EGLSurface e;
    public boolean f;
    public volatile boolean h;
    public int n;
    public int r;
    public kq9 s;
    public final tn0 w;
    public final zi7 x;
    public final kq9 y;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public lq9(nq9 nq9Var, SurfaceTexture surfaceTexture, tn0 tn0Var) {
        super("CanvasInternal", true);
        this.H = nq9Var;
        this.x = new zi7(this, (byte) 17);
        this.y = new kq9(this, (byte) 0);
        this.w = tn0Var;
        this.a = surfaceTexture;
    }

    public final void a() {
        if (this.f) {
            if (this.d.equals(this.b.eglGetCurrentContext()) && this.e.equals(this.b.eglGetCurrentSurface(12377))) {
                return;
            }
            EGL10 egl10 = this.b;
            EGLDisplay eGLDisplay = this.c;
            EGLSurface eGLSurface = this.e;
            egl10.eglMakeCurrent(eGLDisplay, eGLSurface, eGLSurface, this.d);
        }
    }

    public final void finish() {
        tn0 tn0Var = this.w;
        if (this.e != null) {
            EGL10 egl10 = this.b;
            EGLDisplay eGLDisplay = this.c;
            EGLSurface eGLSurface = EGL10.EGL_NO_SURFACE;
            egl10.eglMakeCurrent(eGLDisplay, eGLSurface, eGLSurface, EGL10.EGL_NO_CONTEXT);
            this.b.eglDestroySurface(this.c, this.e);
            this.e = null;
        }
        EGLContext eGLContext = this.d;
        if (eGLContext != null) {
            if (tn0Var != null) {
                synchronized (tn0Var.f) {
                    if (tn0Var.g == eGLContext) {
                        tn0Var.g = null;
                    }
                }
            }
            this.b.eglDestroyContext(this.c, this.d);
            this.d = null;
        }
        EGLDisplay eGLDisplay2 = this.c;
        if (eGLDisplay2 != null) {
            this.b.eglTerminate(eGLDisplay2);
            this.c = null;
        }
        if (tn0Var != null) {
            kq9 kq9Var = this.y;
            ArrayList arrayList = tn0Var.e;
            arrayList.remove(kq9Var);
            if (arrayList.isEmpty() && tn0Var.d.isEmpty()) {
                tn0Var.n.a();
            }
        }
    }

    @Override // ju3, java.lang.Thread, java.lang.Runnable
    public final void run() {
        EGLContext eGLContext;
        int i;
        nq9 nq9Var = this.H;
        Bitmap bitmap = nq9Var.h;
        if (bitmap == null || bitmap.isRecycled()) {
            return;
        }
        SurfaceTexture surfaceTexture = this.a;
        tn0 tn0Var = this.w;
        EGL10 egl10 = (EGL10) EGLContext.getEGL();
        this.b = egl10;
        EGLDisplay eglGetDisplay = egl10.eglGetDisplay(EGL10.EGL_DEFAULT_DISPLAY);
        this.c = eglGetDisplay;
        int i2 = 0;
        r6 = false;
        r6 = false;
        r6 = false;
        r6 = false;
        boolean z = false;
        if (eglGetDisplay == EGL10.EGL_NO_DISPLAY) {
            if (g31.a) {
                y40.x(this.b, new StringBuilder("eglGetDisplay failed "));
            }
            finish();
        } else {
            if (this.b.eglInitialize(eglGetDisplay, new int[2])) {
                int[] iArr = new int[1];
                EGLConfig[] eGLConfigArr = new EGLConfig[1];
                if (this.b.eglChooseConfig(this.c, new int[]{12352, 4, 12324, 8, 12323, 8, 12322, 8, 12321, 8, 12325, 0, 12326, 0, 12344}, eGLConfigArr, 1, iArr)) {
                    if (iArr[0] > 0) {
                        EGLConfig eGLConfig = eGLConfigArr[0];
                        int[] iArr2 = {12440, 2, 12344};
                        if (tn0Var != null) {
                            synchronized (tn0Var.f) {
                                eGLContext = tn0Var.g;
                                if (eGLContext == null) {
                                    eGLContext = EGL10.EGL_NO_CONTEXT;
                                }
                            }
                        } else {
                            eGLContext = EGL10.EGL_NO_CONTEXT;
                        }
                        EGLContext eglCreateContext = this.b.eglCreateContext(this.c, eGLConfig, eGLContext, iArr2);
                        this.d = eglCreateContext;
                        if (eglCreateContext == null) {
                            if (g31.a) {
                                y40.x(this.b, new StringBuilder("eglCreateContext failed "));
                            }
                            finish();
                        } else {
                            if (tn0Var != null) {
                                tn0Var.a(eglCreateContext);
                                tn0Var.e.add(this.y);
                            }
                            if (surfaceTexture != null) {
                                EGLSurface eglCreateWindowSurface = this.b.eglCreateWindowSurface(this.c, eGLConfig, surfaceTexture, null);
                                this.e = eglCreateWindowSurface;
                                if (eglCreateWindowSurface == null || eglCreateWindowSurface == EGL10.EGL_NO_SURFACE) {
                                    if (g31.a) {
                                        y40.x(this.b, new StringBuilder("createWindowSurface failed "));
                                    }
                                    finish();
                                } else if (this.b.eglMakeCurrent(this.c, eglCreateWindowSurface, eglCreateWindowSurface, this.d)) {
                                    GLES20.glEnable(3042);
                                    GLES20.glDisable(3024);
                                    GLES20.glDisable(2960);
                                    GLES20.glDisable(2929);
                                    sc8 sc8Var = nq9Var.c;
                                    sc8Var.getClass();
                                    Map map = zta.a;
                                    HashMap hashMap = new HashMap();
                                    for (Map.Entry entry : zta.a.entrySet()) {
                                        Map map2 = (Map) entry.getValue();
                                        String str = (String) map2.get("vertex");
                                        String str2 = (String) map2.get("fragment");
                                        String[] strArr = (String[]) map2.get("attributes");
                                        String[] strArr2 = (String[]) map2.get("uniforms");
                                        xta xtaVar = new xta();
                                        xtaVar.b = new HashMap();
                                        xtaVar.a = GLES20.glCreateProgram();
                                        mg9 b = xta.b(35633, str);
                                        int i3 = b.b;
                                        if (b.c == 0) {
                                            if (g31.a) {
                                                pj4.d("Vertex shader compilation failed");
                                            }
                                            xta.c(i3, i2, xtaVar.a);
                                        } else {
                                            mg9 b2 = xta.b(35632, str2);
                                            int i4 = b2.b;
                                            if (b2.c == 0) {
                                                if (g31.a) {
                                                    pj4.d("Fragment shader compilation failed");
                                                }
                                                xta.c(i3, i4, xtaVar.a);
                                            } else {
                                                GLES20.glAttachShader(xtaVar.a, i3);
                                                GLES20.glAttachShader(xtaVar.a, i4);
                                                int i5 = i2;
                                                while (true) {
                                                    int length = strArr.length;
                                                    i = xtaVar.a;
                                                    if (i5 >= length) {
                                                        break;
                                                    }
                                                    GLES20.glBindAttribLocation(i, i5, strArr[i5]);
                                                    i5++;
                                                }
                                                GLES20.glLinkProgram(i);
                                                int[] iArr3 = new int[1];
                                                GLES20.glGetProgramiv(i, 35714, iArr3, i2);
                                                if (iArr3[i2] == 0 && g31.a) {
                                                    pj4.d(GLES20.glGetProgramInfoLog(i));
                                                }
                                                if (iArr3[i2] == 0) {
                                                    xta.c(i3, i4, xtaVar.a);
                                                } else {
                                                    int length2 = strArr2.length;
                                                    for (int i6 = i2; i6 < length2; i6++) {
                                                        String str3 = strArr2[i6];
                                                        xtaVar.b.put(str3, Integer.valueOf(GLES20.glGetUniformLocation(xtaVar.a, str3)));
                                                    }
                                                    if (i3 != 0) {
                                                        GLES20.glDeleteShader(i3);
                                                    }
                                                    if (i4 != 0) {
                                                        GLES20.glDeleteShader(i4);
                                                    }
                                                }
                                            }
                                        }
                                        hashMap.put((String) entry.getKey(), xtaVar);
                                        i2 = 0;
                                    }
                                    sc8Var.r = DesugarCollections.unmodifiableMap(hashMap);
                                    g4b g4bVar = sc8Var.g;
                                    if (nq9Var.h.getWidth() != g4bVar.a || nq9Var.h.getHeight() != g4bVar.b) {
                                        Bitmap createBitmap = Bitmap.createBitmap((int) g4bVar.a, (int) g4bVar.b, Bitmap.Config.ARGB_8888);
                                        new Canvas(createBitmap).drawBitmap(nq9Var.h, (Rect) null, new RectF(0.0f, 0.0f, g4bVar.a, g4bVar.b), (Paint) null);
                                        nq9Var.h = createBitmap;
                                        nq9Var.r = true;
                                    }
                                    if (nq9Var.n != null && (r5.getWidth() != g4bVar.a || nq9Var.n.getHeight() != g4bVar.b)) {
                                        Bitmap createBitmap2 = Bitmap.createBitmap((int) g4bVar.a, (int) g4bVar.b, Bitmap.Config.ARGB_8888);
                                        new Canvas(createBitmap2).drawBitmap(nq9Var.n, (Rect) null, new RectF(0.0f, 0.0f, g4bVar.a, g4bVar.b), (Paint) null);
                                        nq9Var.n = createBitmap2;
                                        nq9Var.r = true;
                                    }
                                    Bitmap bitmap2 = nq9Var.h;
                                    Bitmap bitmap3 = nq9Var.n;
                                    if (sc8Var.k == null) {
                                        sc8Var.k = new h5c(bitmap2);
                                    }
                                    if (sc8Var.D == null) {
                                        sc8Var.D = new h5c(bitmap3);
                                    }
                                    if (sc8Var.G && sc8Var.l == null) {
                                        sc8Var.l = new h5c(sc8Var.A);
                                    }
                                    uof.a();
                                    z = true;
                                } else {
                                    if (g31.a) {
                                        y40.x(this.b, new StringBuilder("eglMakeCurrent failed "));
                                    }
                                    finish();
                                }
                            } else {
                                finish();
                            }
                        }
                    } else {
                        if (g31.a) {
                            pj4.d("eglConfig not initialized");
                        }
                        finish();
                    }
                    z = false;
                } else {
                    if (g31.a) {
                        y40.x(this.b, new StringBuilder("eglChooseConfig failed "));
                    }
                    finish();
                }
            } else {
                if (g31.a) {
                    y40.x(this.b, new StringBuilder("eglInitialize failed "));
                }
                finish();
            }
        }
        this.f = z;
        super.run();
    }
}
