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

/* compiled from: r8-map-id-1a46b3521d5945a76d6bd68a79ea490c1b2e54e2d391f8a8f1987de479b3e479 */
/* loaded from: classes2.dex */
public final class fd9 extends bq3 {
    public final /* synthetic */ hd9 E;
    public final SurfaceTexture a;
    public EGL10 b;
    public EGLDisplay c;
    public EGLContext d;
    public EGLSurface e;
    public boolean f;
    public volatile boolean h;
    public int n;
    public int r;
    public ed9 s;
    public final tm0 w;
    public final pk7 x;
    public final ed9 y;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public fd9(hd9 hd9Var, SurfaceTexture surfaceTexture, tm0 tm0Var) {
        super("CanvasInternal", true);
        this.E = hd9Var;
        this.x = new pk7(this, (byte) 16);
        this.y = new ed9(this, (byte) 0);
        this.w = tm0Var;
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
        tm0 tm0Var = this.w;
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
            if (tm0Var != null) {
                synchronized (tm0Var.f) {
                    if (tm0Var.g == eGLContext) {
                        tm0Var.g = null;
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
        if (tm0Var != null) {
            ed9 ed9Var = this.y;
            ArrayList arrayList = tm0Var.e;
            arrayList.remove(ed9Var);
            if (arrayList.isEmpty() && tm0Var.d.isEmpty()) {
                tm0Var.n.a();
            }
        }
    }

    @Override // bq3, java.lang.Thread, java.lang.Runnable
    public final void run() {
        EGLContext eGLContext;
        int i;
        hd9 hd9Var = this.E;
        Bitmap bitmap = hd9Var.h;
        if (bitmap == null || bitmap.isRecycled()) {
            return;
        }
        SurfaceTexture surfaceTexture = this.a;
        tm0 tm0Var = this.w;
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
            if (f21.a) {
                b10.w(this.b, new StringBuilder("eglGetDisplay failed "));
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
                        if (tm0Var != null) {
                            synchronized (tm0Var.f) {
                                eGLContext = tm0Var.g;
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
                            if (f21.a) {
                                b10.w(this.b, new StringBuilder("eglCreateContext failed "));
                            }
                            finish();
                        } else {
                            if (tm0Var != null) {
                                tm0Var.a(eglCreateContext);
                                tm0Var.e.add(this.y);
                            }
                            if (surfaceTexture != null) {
                                EGLSurface eglCreateWindowSurface = this.b.eglCreateWindowSurface(this.c, eGLConfig, surfaceTexture, null);
                                this.e = eglCreateWindowSurface;
                                if (eglCreateWindowSurface == null || eglCreateWindowSurface == EGL10.EGL_NO_SURFACE) {
                                    if (f21.a) {
                                        b10.w(this.b, new StringBuilder("createWindowSurface failed "));
                                    }
                                    finish();
                                } else if (this.b.eglMakeCurrent(this.c, eglCreateWindowSurface, eglCreateWindowSurface, this.d)) {
                                    GLES20.glEnable(3042);
                                    GLES20.glDisable(3024);
                                    GLES20.glDisable(2960);
                                    GLES20.glDisable(2929);
                                    wz7 wz7Var = hd9Var.c;
                                    wz7Var.getClass();
                                    Map map = jfa.a;
                                    HashMap hashMap = new HashMap();
                                    for (Map.Entry entry : jfa.a.entrySet()) {
                                        Map map2 = (Map) entry.getValue();
                                        String str = (String) map2.get("vertex");
                                        String str2 = (String) map2.get("fragment");
                                        String[] strArr = (String[]) map2.get("attributes");
                                        String[] strArr2 = (String[]) map2.get("uniforms");
                                        ifa ifaVar = new ifa();
                                        ifaVar.b = new HashMap();
                                        ifaVar.a = GLES20.glCreateProgram();
                                        b39 b = ifa.b(35633, str);
                                        int i3 = b.b;
                                        if (b.c == 0) {
                                            if (f21.a) {
                                                fd4.d("Vertex shader compilation failed");
                                            }
                                            ifa.c(i3, i2, ifaVar.a);
                                        } else {
                                            b39 b2 = ifa.b(35632, str2);
                                            int i4 = b2.b;
                                            if (b2.c == 0) {
                                                if (f21.a) {
                                                    fd4.d("Fragment shader compilation failed");
                                                }
                                                ifa.c(i3, i4, ifaVar.a);
                                            } else {
                                                GLES20.glAttachShader(ifaVar.a, i3);
                                                GLES20.glAttachShader(ifaVar.a, i4);
                                                int i5 = i2;
                                                while (true) {
                                                    int length = strArr.length;
                                                    i = ifaVar.a;
                                                    if (i5 >= length) {
                                                        break;
                                                    }
                                                    GLES20.glBindAttribLocation(i, i5, strArr[i5]);
                                                    i5++;
                                                }
                                                GLES20.glLinkProgram(i);
                                                int[] iArr3 = new int[1];
                                                GLES20.glGetProgramiv(i, 35714, iArr3, i2);
                                                if (iArr3[i2] == 0 && f21.a) {
                                                    fd4.d(GLES20.glGetProgramInfoLog(i));
                                                }
                                                if (iArr3[i2] == 0) {
                                                    ifa.c(i3, i4, ifaVar.a);
                                                } else {
                                                    int length2 = strArr2.length;
                                                    for (int i6 = i2; i6 < length2; i6++) {
                                                        String str3 = strArr2[i6];
                                                        ifaVar.b.put(str3, Integer.valueOf(GLES20.glGetUniformLocation(ifaVar.a, str3)));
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
                                        hashMap.put((String) entry.getKey(), ifaVar);
                                        i2 = 0;
                                    }
                                    wz7Var.r = DesugarCollections.unmodifiableMap(hashMap);
                                    kpa kpaVar = wz7Var.g;
                                    if (hd9Var.h.getWidth() != kpaVar.a || hd9Var.h.getHeight() != kpaVar.b) {
                                        Bitmap createBitmap = Bitmap.createBitmap((int) kpaVar.a, (int) kpaVar.b, Bitmap.Config.ARGB_8888);
                                        new Canvas(createBitmap).drawBitmap(hd9Var.h, (Rect) null, new RectF(0.0f, 0.0f, kpaVar.a, kpaVar.b), (Paint) null);
                                        hd9Var.h = createBitmap;
                                        hd9Var.r = true;
                                    }
                                    if (hd9Var.n != null && (r5.getWidth() != kpaVar.a || hd9Var.n.getHeight() != kpaVar.b)) {
                                        Bitmap createBitmap2 = Bitmap.createBitmap((int) kpaVar.a, (int) kpaVar.b, Bitmap.Config.ARGB_8888);
                                        new Canvas(createBitmap2).drawBitmap(hd9Var.n, (Rect) null, new RectF(0.0f, 0.0f, kpaVar.a, kpaVar.b), (Paint) null);
                                        hd9Var.n = createBitmap2;
                                        hd9Var.r = true;
                                    }
                                    Bitmap bitmap2 = hd9Var.h;
                                    Bitmap bitmap3 = hd9Var.n;
                                    if (wz7Var.k == null) {
                                        wz7Var.k = new zpb(bitmap2);
                                    }
                                    if (wz7Var.D == null) {
                                        wz7Var.D = new zpb(bitmap3);
                                    }
                                    if (wz7Var.G && wz7Var.l == null) {
                                        wz7Var.l = new zpb(wz7Var.A);
                                    }
                                    u5f.a();
                                    z = true;
                                } else {
                                    if (f21.a) {
                                        b10.w(this.b, new StringBuilder("eglMakeCurrent failed "));
                                    }
                                    finish();
                                }
                            } else {
                                finish();
                            }
                        }
                    } else {
                        if (f21.a) {
                            fd4.d("eglConfig not initialized");
                        }
                        finish();
                    }
                    z = false;
                } else {
                    if (f21.a) {
                        b10.w(this.b, new StringBuilder("eglChooseConfig failed "));
                    }
                    finish();
                }
            } else {
                if (f21.a) {
                    b10.w(this.b, new StringBuilder("eglInitialize failed "));
                }
                finish();
            }
        }
        this.f = z;
        super.run();
    }
}
