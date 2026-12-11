// default package

import android.graphics.Bitmap;
import android.graphics.Matrix;
import android.graphics.SurfaceTexture;
import android.opengl.GLES20;
import android.opengl.GLES30;
import android.opengl.GLUtils;
import android.os.Handler;
import android.os.Looper;
import android.os.Message;
import android.view.View;
import java.util.ArrayList;
import java.util.concurrent.atomic.AtomicBoolean;
import javax.microedition.khronos.egl.EGL10;
import javax.microedition.khronos.egl.EGLConfig;
import javax.microedition.khronos.egl.EGLContext;
import javax.microedition.khronos.egl.EGLDisplay;
import javax.microedition.khronos.egl.EGLSurface;
import org.telegram.messenger.Utilities;
import org.telegram.messenger.beta.R;
import org.telegram.tgnet.TLObject;

/* compiled from: r8-map-id-71122512f85cf79503d3b766acc862758d2d9cffe6c1d809514d5c7faa936c6c */
/* loaded from: classes2.dex */
public final class pvb extends dr3 {
    public int E;
    public int F;
    public int G;
    public int H;
    public int I;
    public int J;
    public int K;
    public int L;
    public int M;
    public int N;
    public int O;
    public int P;
    public int Q;
    public int R;
    public int S;
    public volatile boolean T;
    public final ArrayList U;
    public final ArrayList V;
    public boolean W;
    public final ArrayList X;
    public boolean a;
    public final AtomicBoolean b;
    public final SurfaceTexture c;
    public mvb d;
    public int e;
    public int f;
    public EGL10 h;
    public EGLDisplay n;
    public EGLConfig r;
    public EGLSurface s;
    public EGLContext w;
    public int x;
    public int y;

    public pvb(SurfaceTexture surfaceTexture, mvb mvbVar, mvb mvbVar2, int i, int i2) {
        super("ThanosEffect.DrawingThread", false);
        this.b = new AtomicBoolean(true);
        this.U = new ArrayList();
        this.V = new ArrayList();
        this.W = false;
        this.X = new ArrayList();
        this.c = surfaceTexture;
        this.d = mvbVar2;
        this.e = i;
        this.f = i2;
        start();
    }

    public final void a(ovb ovbVar) {
        int i = 0;
        GLES20.glGenTextures(1, ovbVar.A, 0);
        GLES20.glBindTexture(3553, ovbVar.A[0]);
        GLES20.glTexParameteri(3553, 10241, 9729);
        GLES20.glTexParameteri(3553, 10240, 9729);
        GLES20.glTexParameteri(3553, 10242, 33071);
        GLES20.glTexParameteri(3553, 10243, 33071);
        GLUtils.texImage2D(3553, 0, ovbVar.C, 0);
        GLES20.glBindTexture(3553, 0);
        ovbVar.C.recycle();
        ovbVar.C = null;
        if (ovbVar.D) {
            ArrayList arrayList = this.U;
            int size = arrayList.size();
            while (i < size) {
                Object obj = arrayList.get(i);
                i++;
                ((ovb) obj).a();
            }
            this.U.clear();
        }
        this.U.add(ovbVar);
        this.T = true;
    }

    public final void b(float f, View view, Runnable runnable) {
        if (this.b.get()) {
            ovb ovbVar = new ovb(this, view, f, runnable);
            getHandler();
            this.T = true;
            postRunnable(new nvb(this, ovbVar, (byte) 2));
            return;
        }
        if (view != null) {
            view.setVisibility(8);
        }
        if (runnable != null) {
            am.f3(runnable);
        }
        mvb mvbVar = this.d;
        if (mvbVar != null) {
            am.f3(mvbVar);
            this.d = null;
        }
    }

    public final void c(Matrix matrix, Bitmap bitmap, Runnable runnable, Runnable runnable2) {
        if (!this.b.get()) {
            am.f3(new k6b(runnable, runnable2, (byte) 1));
            rvb.b(this.d);
            this.d = null;
        } else {
            ovb ovbVar = new ovb(this, matrix, bitmap, runnable, runnable2);
            getHandler();
            this.T = true;
            postRunnable(new nvb(this, ovbVar, (byte) 1));
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final void d(ArrayList arrayList, Runnable runnable) {
        Object[] objArr = 0;
        if (this.b.get()) {
            ovb ovbVar = new ovb(this, arrayList, runnable);
            this.T = true;
            postRunnable(new nvb(this, ovbVar, objArr == true ? 1 : 0));
            return;
        }
        for (int i = 0; i < arrayList.size(); i++) {
            ((View) arrayList.get(i)).setVisibility(8);
        }
        if (runnable != null) {
            am.f3(runnable);
        }
        mvb mvbVar = this.d;
        if (mvbVar != null) {
            am.f3(mvbVar);
            this.d = null;
        }
    }

    public final void e() {
        byte b;
        ArrayList arrayList;
        ArrayList arrayList2;
        int i;
        int i2;
        int i3;
        if (this.b.get()) {
            GLES20.glClear(TLObject.FLAG_14);
            int i4 = 0;
            int i5 = 0;
            while (true) {
                b = 10;
                if (i5 >= this.U.size()) {
                    break;
                }
                ovb ovbVar = (ovb) this.U.get(i5);
                if (ovbVar.d) {
                    ArrayList arrayList3 = this.U;
                    int i6 = i4;
                    int i7 = i6;
                    while (i6 < arrayList3.size()) {
                        i7 += ((ovb) arrayList3.get(i6)).u;
                        i6++;
                    }
                    float f = ovbVar.u;
                    float f2 = f / i7;
                    int[] iArr = ovbVar.B;
                    int i8 = ovbVar.t;
                    int o = uma.o();
                    int i9 = ovbVar.E.a ? 120000 : o != 1 ? o != 2 ? 30000 : 120000 : 60000;
                    if (ovbVar.D) {
                        i9 /= 2;
                    }
                    float max = Math.max(am.O(0.4f), 1.0f);
                    ovbVar.s = Utilities.j((int) ((r6 * i8) / (max * max)), (int) (i9 * f2), 10);
                    float f3 = i8;
                    float f4 = f3 / f;
                    int round = (int) Math.round(Math.sqrt(r4 / f4));
                    ovbVar.w = round;
                    ovbVar.v = Math.round(ovbVar.s / round);
                    while (true) {
                        i = ovbVar.v;
                        i2 = ovbVar.w;
                        i3 = i * i2;
                        if (i3 >= ovbVar.s) {
                            break;
                        } else if (i / i2 < f4) {
                            ovbVar.v = i + 1;
                        } else {
                            ovbVar.w = i2 + 1;
                        }
                    }
                    ovbVar.s = i3;
                    ovbVar.x = Math.max(f3 / i, f / i2);
                    GLES20.glGenBuffers(2, iArr, i4);
                    for (int i10 = i4; i10 < 2; i10++) {
                        GLES20.glBindBuffer(34962, iArr[i10]);
                        GLES20.glBufferData(34962, ovbVar.s * 28, null, 35048);
                    }
                    if (ovbVar.e != null) {
                        this.V.add(ovbVar);
                    }
                }
                this.W = true;
                int[] iArr2 = ovbVar.B;
                boolean z = ovbVar.D;
                float f5 = ovbVar.m;
                int i11 = ovbVar.u;
                int i12 = ovbVar.t;
                Matrix matrix = ovbVar.r;
                pvb pvbVar = ovbVar.E;
                long nanoTime = System.nanoTime();
                double d = ovbVar.b < 0 ? 0.0d : (nanoTime - r5) / 1.0E9d;
                ovbVar.b = nanoTime;
                if (ovbVar.n && !ovbVar.o) {
                    matrix.reset();
                    matrix.postScale(i12, i11);
                    matrix.postTranslate(ovbVar.i, ovbVar.j);
                    ovbVar.c();
                }
                ovbVar.c = (float) ((f5 * d) + ovbVar.c);
                GLES20.glUniformMatrix3fv(pvbVar.y, 1, false, ovbVar.p, 0);
                GLES20.glUniform1f(pvbVar.E, ovbVar.d ? 1.0f : 0.0f);
                GLES20.glUniform1f(pvbVar.F, ovbVar.c);
                GLES20.glUniform1f(pvbVar.G, ((float) d) * f5);
                GLES20.glUniform1f(pvbVar.H, ovbVar.s);
                GLES20.glUniform3f(pvbVar.J, ovbVar.v, ovbVar.w, ovbVar.x);
                GLES20.glUniform2f(pvbVar.Q, ovbVar.g, ovbVar.h);
                GLES20.glUniform1f(pvbVar.R, z ? 0.8f : 1.0f);
                GLES20.glUniform1f(pvbVar.S, z ? 1.0f : 0.6f);
                GLES20.glUniform2f(pvbVar.K, i12, i11);
                GLES20.glUniform1f(pvbVar.L, ovbVar.y);
                GLES20.glUniform2f(pvbVar.M, 0.0f, 0.0f);
                GLES20.glUniform1f(pvbVar.O, ovbVar.k);
                GLES20.glUniform1f(pvbVar.P, ovbVar.l);
                GLES20.glActiveTexture(33984);
                GLES20.glBindTexture(3553, ovbVar.A[0]);
                GLES20.glUniform1i(pvbVar.N, 0);
                GLES20.glBindBuffer(34962, iArr2[ovbVar.z]);
                GLES20.glVertexAttribPointer(0, 2, 5126, false, 28, 0);
                GLES20.glEnableVertexAttribArray(0);
                GLES20.glVertexAttribPointer(1, 2, 5126, false, 28, 8);
                GLES20.glEnableVertexAttribArray(1);
                GLES20.glVertexAttribPointer(2, 2, 5126, false, 28, 16);
                GLES20.glEnableVertexAttribArray(2);
                GLES20.glVertexAttribPointer(3, 1, 5126, false, 28, 24);
                GLES20.glEnableVertexAttribArray(3);
                GLES30.glBindBufferBase(35982, 0, iArr2[1 - ovbVar.z]);
                GLES20.glVertexAttribPointer(0, 2, 5126, false, 28, 0);
                GLES20.glEnableVertexAttribArray(0);
                GLES20.glVertexAttribPointer(1, 2, 5126, false, 28, 8);
                GLES20.glEnableVertexAttribArray(1);
                GLES20.glVertexAttribPointer(2, 2, 5126, false, 28, 16);
                GLES20.glEnableVertexAttribArray(2);
                GLES20.glVertexAttribPointer(3, 1, 5126, false, 28, 24);
                GLES20.glEnableVertexAttribArray(3);
                GLES30.glBeginTransformFeedback(0);
                GLES20.glDrawArrays(0, 0, ovbVar.s);
                GLES30.glEndTransformFeedback();
                GLES20.glBindBuffer(34962, 0);
                GLES20.glBindBuffer(35982, 0);
                ovbVar.d = false;
                ovbVar.z = 1 - ovbVar.z;
                if (ovbVar.c > ovbVar.l + (ovbVar.D ? 2.0f : 0.9f)) {
                    ovbVar.a();
                    this.U.remove(i5);
                    this.T = !this.U.isEmpty();
                    i5--;
                }
                i5++;
                i4 = 0;
            }
            int i13 = i4;
            while (true) {
                int glGetError = GLES20.glGetError();
                if (glGetError != 0) {
                    lf4.d("thanos gles error " + glGetError);
                } else {
                    try {
                        break;
                    } catch (Exception e) {
                        lf4.g(e, true);
                        int i14 = i13;
                        while (true) {
                            int size = this.V.size();
                            arrayList = this.V;
                            if (i14 >= size) {
                                break;
                            }
                            am.f3(((ovb) arrayList.get(i14)).e);
                            i14++;
                        }
                        arrayList.clear();
                        int i15 = i13;
                        while (true) {
                            int size2 = this.U.size();
                            ArrayList arrayList4 = this.U;
                            if (i15 >= size2) {
                                arrayList4.clear();
                                am.f3(new fta(b));
                                h();
                                return;
                            }
                            ((ovb) arrayList4.get(i15)).a();
                            i15++;
                        }
                    }
                }
            }
            this.h.eglSwapBuffers(this.n, this.s);
            int i16 = i13;
            while (true) {
                int size3 = this.V.size();
                arrayList2 = this.V;
                if (i16 >= size3) {
                    break;
                }
                am.f3(((ovb) arrayList2.get(i16)).e);
                i16++;
            }
            arrayList2.clear();
            if (this.U.isEmpty() && this.W) {
                h();
            }
        }
    }

    public final void f() {
        EGL10 egl10 = (EGL10) EGLContext.getEGL();
        this.h = egl10;
        EGLDisplay eglGetDisplay = egl10.eglGetDisplay(0);
        this.n = eglGetDisplay;
        EGL10 egl102 = this.h;
        if (eglGetDisplay == EGL10.EGL_NO_DISPLAY) {
            lf4.d("ThanosEffect: eglDisplay == egl.EGL_NO_DISPLAY");
            h();
            return;
        }
        if (!egl102.eglInitialize(eglGetDisplay, new int[2])) {
            lf4.d("ThanosEffect: failed eglInitialize");
            h();
            return;
        }
        EGLConfig[] eGLConfigArr = new EGLConfig[1];
        if (!this.h.eglChooseConfig(this.n, new int[]{12324, 8, 12323, 8, 12322, 8, 12321, 8, 12352, 64, 12344}, eGLConfigArr, 1, new int[1])) {
            lf4.d("ThanosEffect: failed eglChooseConfig");
            g();
            return;
        }
        EGLConfig eGLConfig = eGLConfigArr[0];
        this.r = eGLConfig;
        EGLContext eglCreateContext = this.h.eglCreateContext(this.n, eGLConfig, EGL10.EGL_NO_CONTEXT, new int[]{12440, 3, 12344});
        this.w = eglCreateContext;
        if (eglCreateContext == null) {
            lf4.d("ThanosEffect: eglContext == null");
            h();
            return;
        }
        EGLSurface eglCreateWindowSurface = this.h.eglCreateWindowSurface(this.n, this.r, this.c, null);
        this.s = eglCreateWindowSurface;
        if (eglCreateWindowSurface == null) {
            lf4.d("ThanosEffect: eglSurface == null");
            h();
            return;
        }
        if (!this.h.eglMakeCurrent(this.n, eglCreateWindowSurface, eglCreateWindowSurface, this.w)) {
            lf4.d("ThanosEffect: failed eglMakeCurrent");
            h();
            return;
        }
        int glCreateShader = GLES20.glCreateShader(35633);
        int glCreateShader2 = GLES20.glCreateShader(35632);
        if (glCreateShader == 0 || glCreateShader2 == 0) {
            lf4.d("ThanosEffect: vertexShader == 0 || fragmentShader == 0");
            h();
            return;
        }
        GLES20.glShaderSource(glCreateShader, am.y2(null, R.raw.thanos_vertex));
        GLES20.glCompileShader(glCreateShader);
        int[] iArr = new int[1];
        GLES20.glGetShaderiv(glCreateShader, 35713, iArr, 0);
        if (iArr[0] != 1) {
            lf4.d("ThanosEffect, compile vertex shader error: " + GLES20.glGetShaderInfoLog(glCreateShader));
            GLES20.glDeleteShader(glCreateShader);
            h();
            return;
        }
        GLES20.glShaderSource(glCreateShader2, am.y2(null, R.raw.thanos_fragment));
        GLES20.glCompileShader(glCreateShader2);
        GLES20.glGetShaderiv(glCreateShader2, 35713, iArr, 0);
        if (iArr[0] != 1) {
            lf4.d("ThanosEffect, compile fragment shader error: " + GLES20.glGetShaderInfoLog(glCreateShader2));
            GLES20.glDeleteShader(glCreateShader2);
            h();
            return;
        }
        int glCreateProgram = GLES20.glCreateProgram();
        this.x = glCreateProgram;
        if (glCreateProgram == 0) {
            lf4.d("ThanosEffect: drawProgram == 0");
            h();
            return;
        }
        GLES20.glAttachShader(glCreateProgram, glCreateShader);
        GLES20.glAttachShader(this.x, glCreateShader2);
        GLES30.glTransformFeedbackVaryings(this.x, new String[]{"outUV", "outPosition", "outVelocity", "outTime"}, 35980);
        GLES20.glLinkProgram(this.x);
        GLES20.glGetProgramiv(this.x, 35714, iArr, 0);
        int i = iArr[0];
        int i2 = this.x;
        if (i != 1) {
            lf4.d("ThanosEffect, link program error: " + GLES20.glGetProgramInfoLog(i2));
            h();
            return;
        }
        this.y = GLES20.glGetUniformLocation(i2, "matrix");
        this.K = GLES20.glGetUniformLocation(this.x, "rectSize");
        this.M = GLES20.glGetUniformLocation(this.x, "rectPos");
        this.E = GLES20.glGetUniformLocation(this.x, "reset");
        this.F = GLES20.glGetUniformLocation(this.x, "time");
        this.G = GLES20.glGetUniformLocation(this.x, "deltaTime");
        this.H = GLES20.glGetUniformLocation(this.x, "particlesCount");
        this.I = GLES20.glGetUniformLocation(this.x, "size");
        this.J = GLES20.glGetUniformLocation(this.x, "gridSize");
        this.N = GLES20.glGetUniformLocation(this.x, "tex");
        this.L = GLES20.glGetUniformLocation(this.x, "seed");
        this.O = GLES20.glGetUniformLocation(this.x, "dp");
        this.P = GLES20.glGetUniformLocation(this.x, "longevity");
        this.Q = GLES20.glGetUniformLocation(this.x, "offset");
        this.R = GLES20.glGetUniformLocation(this.x, "scale");
        this.S = GLES20.glGetUniformLocation(this.x, "uvOffset");
        GLES20.glViewport(0, 0, this.e, this.f);
        GLES20.glDisable(3042);
        GLES20.glClearColor(0.0f, 0.0f, 0.0f, 0.0f);
        GLES20.glUseProgram(this.x);
        GLES20.glUniform2f(this.I, this.e, this.f);
    }

    public final void g() {
        if (!this.b.get()) {
            lf4.b("ThanosEffect: kill failed, already dead");
            return;
        }
        lf4.b("ThanosEffect: kill");
        try {
            Handler handler = getHandler();
            if (handler != null) {
                handler.sendMessage(handler.obtainMessage(2));
            }
        } catch (Exception unused) {
        }
    }

    public final void h() {
        ArrayList arrayList;
        AtomicBoolean atomicBoolean = this.b;
        if (!atomicBoolean.get()) {
            lf4.b("ThanosEffect: killInternal failed, already dead");
            return;
        }
        lf4.b("ThanosEffect: killInternal");
        int i = 0;
        atomicBoolean.set(false);
        while (true) {
            arrayList = this.U;
            if (i >= arrayList.size()) {
                break;
            }
            ((ovb) arrayList.get(i)).a();
            i++;
        }
        arrayList.clear();
        SurfaceTexture surfaceTexture = this.c;
        if (surfaceTexture != null) {
            surfaceTexture.release();
        }
        rvb.b(this.d);
        this.d = null;
        Looper myLooper = Looper.myLooper();
        if (myLooper != null) {
            myLooper.quit();
        }
    }

    @Override // dr3
    public final void handleMessage(Message message) {
        int i = message.what;
        if (i == 0) {
            e();
            return;
        }
        int i2 = 0;
        if (i == 1) {
            int i3 = message.arg1;
            int i4 = message.arg2;
            if (this.b.get()) {
                this.e = i3;
                this.f = i4;
                GLES20.glViewport(0, 0, i3, i4);
                GLES20.glUniform2f(this.I, i3, i4);
            }
            e();
            return;
        }
        if (i == 2) {
            h();
            return;
        }
        if (i == 3) {
            a((ovb) message.obj);
            return;
        }
        ArrayList arrayList = this.U;
        if (i == 4) {
            while (i2 < arrayList.size()) {
                ovb ovbVar = (ovb) arrayList.get(i2);
                ovbVar.g += message.arg1;
                ovbVar.h += message.arg2;
                i2++;
            }
            return;
        }
        if (i == 5) {
            View view = (View) message.obj;
            while (i2 < arrayList.size()) {
                ovb ovbVar2 = (ovb) arrayList.get(i2);
                if (ovbVar2.a.contains(view)) {
                    ovbVar2.a();
                    arrayList.remove(i2);
                    i2--;
                }
                i2++;
            }
        }
    }

    @Override // dr3, java.lang.Thread, java.lang.Runnable
    public final void run() {
        ArrayList arrayList = this.X;
        int i = 0;
        try {
            f();
            if (!arrayList.isEmpty()) {
                while (i < arrayList.size()) {
                    a((ovb) arrayList.get(i));
                    i++;
                }
                arrayList.clear();
            }
            super.run();
        } catch (Exception e) {
            lf4.g(e, true);
            while (i < arrayList.size()) {
                ovb ovbVar = (ovb) arrayList.get(i);
                Runnable runnable = ovbVar.e;
                if (runnable != null) {
                    am.f3(runnable);
                }
                ovbVar.a();
                i++;
            }
            arrayList.clear();
            am.f3(new fta((byte) 9));
            h();
        }
    }
}
