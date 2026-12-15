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

/* compiled from: r8-map-id-de204de8e514c108ee2f6e7338b6926b5db625e9c88f7f03de09098394833d13 */
/* loaded from: classes2.dex */
public final class jj9 extends rr3 {
    public final /* synthetic */ lj9 E;
    public final SurfaceTexture a;
    public EGL10 b;
    public EGLDisplay c;
    public EGLContext d;
    public EGLSurface e;
    public boolean f;
    public volatile boolean h;
    public int n;
    public int r;
    public ij9 s;
    public final cn0 w;
    public final dd7 x;
    public final ij9 y;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public jj9(lj9 lj9Var, SurfaceTexture surfaceTexture, cn0 cn0Var) {
        super("CanvasInternal", true);
        this.E = lj9Var;
        this.x = new dd7(this, (byte) 17);
        this.y = new ij9(this, (byte) 0);
        this.w = cn0Var;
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
        cn0 cn0Var = this.w;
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
            if (cn0Var != null) {
                synchronized (cn0Var.f) {
                    if (cn0Var.g == eGLContext) {
                        cn0Var.g = null;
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
        if (cn0Var != null) {
            ij9 ij9Var = this.y;
            ArrayList arrayList = cn0Var.e;
            arrayList.remove(ij9Var);
            if (arrayList.isEmpty() && cn0Var.d.isEmpty()) {
                cn0Var.n.a();
            }
        }
    }

    @Override // rr3, java.lang.Thread, java.lang.Runnable
    public final void run() {
        EGLContext eGLContext;
        int i;
        lj9 lj9Var = this.E;
        Bitmap bitmap = lj9Var.h;
        if (bitmap == null || bitmap.isRecycled()) {
            return;
        }
        SurfaceTexture surfaceTexture = this.a;
        cn0 cn0Var = this.w;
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
            if (o21.a) {
                o40.x(this.b, new StringBuilder("eglGetDisplay failed "));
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
                        if (cn0Var != null) {
                            synchronized (cn0Var.f) {
                                eGLContext = cn0Var.g;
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
                            if (o21.a) {
                                o40.x(this.b, new StringBuilder("eglCreateContext failed "));
                            }
                            finish();
                        } else {
                            if (cn0Var != null) {
                                cn0Var.a(eglCreateContext);
                                cn0Var.e.add(this.y);
                            }
                            if (surfaceTexture != null) {
                                EGLSurface eglCreateWindowSurface = this.b.eglCreateWindowSurface(this.c, eGLConfig, surfaceTexture, null);
                                this.e = eglCreateWindowSurface;
                                if (eglCreateWindowSurface == null || eglCreateWindowSurface == EGL10.EGL_NO_SURFACE) {
                                    if (o21.a) {
                                        o40.x(this.b, new StringBuilder("createWindowSurface failed "));
                                    }
                                    finish();
                                } else if (this.b.eglMakeCurrent(this.c, eglCreateWindowSurface, eglCreateWindowSurface, this.d)) {
                                    GLES20.glEnable(3042);
                                    GLES20.glDisable(3024);
                                    GLES20.glDisable(2960);
                                    GLES20.glDisable(2929);
                                    y58 y58Var = lj9Var.c;
                                    y58Var.getClass();
                                    Map map = vla.a;
                                    HashMap hashMap = new HashMap();
                                    for (Map.Entry entry : vla.a.entrySet()) {
                                        Map map2 = (Map) entry.getValue();
                                        String str = (String) map2.get("vertex");
                                        String str2 = (String) map2.get("fragment");
                                        String[] strArr = (String[]) map2.get("attributes");
                                        String[] strArr2 = (String[]) map2.get("uniforms");
                                        tla tlaVar = new tla();
                                        tlaVar.b = new HashMap();
                                        tlaVar.a = GLES20.glCreateProgram();
                                        l99 b = tla.b(35633, str);
                                        int i3 = b.b;
                                        if (b.c == 0) {
                                            if (o21.a) {
                                                zf4.d("Vertex shader compilation failed");
                                            }
                                            tla.c(i3, i2, tlaVar.a);
                                        } else {
                                            l99 b2 = tla.b(35632, str2);
                                            int i4 = b2.b;
                                            if (b2.c == 0) {
                                                if (o21.a) {
                                                    zf4.d("Fragment shader compilation failed");
                                                }
                                                tla.c(i3, i4, tlaVar.a);
                                            } else {
                                                GLES20.glAttachShader(tlaVar.a, i3);
                                                GLES20.glAttachShader(tlaVar.a, i4);
                                                int i5 = i2;
                                                while (true) {
                                                    int length = strArr.length;
                                                    i = tlaVar.a;
                                                    if (i5 >= length) {
                                                        break;
                                                    }
                                                    GLES20.glBindAttribLocation(i, i5, strArr[i5]);
                                                    i5++;
                                                }
                                                GLES20.glLinkProgram(i);
                                                int[] iArr3 = new int[1];
                                                GLES20.glGetProgramiv(i, 35714, iArr3, i2);
                                                if (iArr3[i2] == 0 && o21.a) {
                                                    zf4.d(GLES20.glGetProgramInfoLog(i));
                                                }
                                                if (iArr3[i2] == 0) {
                                                    tla.c(i3, i4, tlaVar.a);
                                                } else {
                                                    int length2 = strArr2.length;
                                                    for (int i6 = i2; i6 < length2; i6++) {
                                                        String str3 = strArr2[i6];
                                                        tlaVar.b.put(str3, Integer.valueOf(GLES20.glGetUniformLocation(tlaVar.a, str3)));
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
                                        hashMap.put((String) entry.getKey(), tlaVar);
                                        i2 = 0;
                                    }
                                    y58Var.r = DesugarCollections.unmodifiableMap(hashMap);
                                    ewa ewaVar = y58Var.g;
                                    if (lj9Var.h.getWidth() != ewaVar.a || lj9Var.h.getHeight() != ewaVar.b) {
                                        Bitmap createBitmap = Bitmap.createBitmap((int) ewaVar.a, (int) ewaVar.b, Bitmap.Config.ARGB_8888);
                                        new Canvas(createBitmap).drawBitmap(lj9Var.h, (Rect) null, new RectF(0.0f, 0.0f, ewaVar.a, ewaVar.b), (Paint) null);
                                        lj9Var.h = createBitmap;
                                        lj9Var.r = true;
                                    }
                                    if (lj9Var.n != null && (r5.getWidth() != ewaVar.a || lj9Var.n.getHeight() != ewaVar.b)) {
                                        Bitmap createBitmap2 = Bitmap.createBitmap((int) ewaVar.a, (int) ewaVar.b, Bitmap.Config.ARGB_8888);
                                        new Canvas(createBitmap2).drawBitmap(lj9Var.n, (Rect) null, new RectF(0.0f, 0.0f, ewaVar.a, ewaVar.b), (Paint) null);
                                        lj9Var.n = createBitmap2;
                                        lj9Var.r = true;
                                    }
                                    Bitmap bitmap2 = lj9Var.h;
                                    Bitmap bitmap3 = lj9Var.n;
                                    if (y58Var.k == null) {
                                        y58Var.k = new vwb(bitmap2);
                                    }
                                    if (y58Var.D == null) {
                                        y58Var.D = new vwb(bitmap3);
                                    }
                                    if (y58Var.G && y58Var.l == null) {
                                        y58Var.l = new vwb(y58Var.A);
                                    }
                                    kdf.a();
                                    z = true;
                                } else {
                                    if (o21.a) {
                                        o40.x(this.b, new StringBuilder("eglMakeCurrent failed "));
                                    }
                                    finish();
                                }
                            } else {
                                finish();
                            }
                        }
                    } else {
                        if (o21.a) {
                            zf4.d("eglConfig not initialized");
                        }
                        finish();
                    }
                    z = false;
                } else {
                    if (o21.a) {
                        o40.x(this.b, new StringBuilder("eglChooseConfig failed "));
                    }
                    finish();
                }
            } else {
                if (o21.a) {
                    o40.x(this.b, new StringBuilder("eglInitialize failed "));
                }
                finish();
            }
        }
        this.f = z;
        super.run();
    }
}
