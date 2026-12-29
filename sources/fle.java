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

/* compiled from: r8-map-id-80f442ce48ae42fabd79fbd0d7a484445be3ed7e1c184def97fcdb339fcba78b */
/* loaded from: classes2.dex */
public final class fle extends ks3 {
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
    public int T;
    public int U;
    public int V;
    public volatile boolean W;
    public final ArrayList X;
    public final ArrayList Y;
    public boolean Z;
    public boolean a;
    public final ArrayList a0;
    public final AtomicBoolean b;
    public final SurfaceTexture c;
    public cle d;
    public int e;
    public int f;
    public EGL10 h;
    public EGLDisplay n;
    public EGLConfig r;
    public EGLSurface s;
    public EGLContext w;
    public int x;
    public int y;

    public fle(SurfaceTexture surfaceTexture, cle cleVar, cle cleVar2, int i, int i2) {
        super("ThanosEffect.DrawingThread", false);
        this.b = new AtomicBoolean(true);
        this.X = new ArrayList();
        this.Y = new ArrayList();
        this.Z = false;
        this.a0 = new ArrayList();
        this.c = surfaceTexture;
        this.d = cleVar2;
        this.e = i;
        this.f = i2;
        start();
    }

    public final void a(ele eleVar) {
        int i = 0;
        GLES20.glGenTextures(1, eleVar.A, 0);
        GLES20.glBindTexture(3553, eleVar.A[0]);
        GLES20.glTexParameteri(3553, 10241, 9729);
        GLES20.glTexParameteri(3553, 10240, 9729);
        GLES20.glTexParameteri(3553, 10242, 33071);
        GLES20.glTexParameteri(3553, 10243, 33071);
        GLUtils.texImage2D(3553, 0, eleVar.C, 0);
        GLES20.glBindTexture(3553, 0);
        eleVar.C.recycle();
        eleVar.C = null;
        if (eleVar.D) {
            ArrayList arrayList = this.X;
            int size = arrayList.size();
            while (i < size) {
                Object obj = arrayList.get(i);
                i++;
                ((ele) obj).a();
            }
            this.X.clear();
        }
        this.X.add(eleVar);
        this.W = true;
    }

    public final void b(float f, View view, Runnable runnable) {
        if (this.b.get()) {
            ele eleVar = new ele(this, view, f, runnable);
            getHandler();
            this.W = true;
            postRunnable(new dle(this, eleVar, (byte) 2));
            return;
        }
        if (view != null) {
            view.setVisibility(8);
        }
        if (runnable != null) {
            nm.h3(runnable);
        }
        cle cleVar = this.d;
        if (cleVar != null) {
            nm.h3(cleVar);
            this.d = null;
        }
    }

    public final void c(Matrix matrix, Bitmap bitmap, Runnable runnable, Runnable runnable2) {
        if (!this.b.get()) {
            nm.h3(new d8b(runnable, runnable2, (byte) 1));
            hle.b(this.d);
            this.d = null;
        } else {
            ele eleVar = new ele(this, matrix, bitmap, runnable, runnable2);
            getHandler();
            this.W = true;
            postRunnable(new dle(this, eleVar, (byte) 1));
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final void d(ArrayList arrayList, Runnable runnable) {
        Object[] objArr = 0;
        if (this.b.get()) {
            ele eleVar = new ele(this, arrayList, runnable);
            this.W = true;
            postRunnable(new dle(this, eleVar, objArr == true ? 1 : 0));
            return;
        }
        for (int i = 0; i < arrayList.size(); i++) {
            ((View) arrayList.get(i)).setVisibility(8);
        }
        if (runnable != null) {
            nm.h3(runnable);
        }
        cle cleVar = this.d;
        if (cleVar != null) {
            nm.h3(cleVar);
            this.d = null;
        }
    }

    public final void e() {
        ArrayList arrayList;
        ArrayList arrayList2;
        int i;
        int i2;
        int i3;
        int i4;
        if (this.b.get()) {
            GLES20.glClear(TLObject.FLAG_14);
            int i5 = 0;
            int i6 = 0;
            while (i6 < this.X.size()) {
                ele eleVar = (ele) this.X.get(i6);
                if (eleVar.d) {
                    ArrayList arrayList3 = this.X;
                    int i7 = 0;
                    for (int i8 = 0; i8 < arrayList3.size(); i8++) {
                        i7 += ((ele) arrayList3.get(i8)).u;
                    }
                    float f = eleVar.u;
                    float f2 = f / i7;
                    int[] iArr = eleVar.B;
                    int i9 = eleVar.t;
                    int o = apa.o();
                    int i10 = eleVar.E.a ? 120000 : o != 1 ? o != 2 ? 30000 : 120000 : 60000;
                    if (eleVar.D) {
                        i10 /= 2;
                    }
                    float max = Math.max(nm.O(0.4f), 1.0f);
                    eleVar.s = Utilities.j((int) ((r5 * i9) / (max * max)), (int) (i10 * f2), 10);
                    float f3 = i9;
                    float f4 = f3 / f;
                    int round = (int) Math.round(Math.sqrt(r5 / f4));
                    eleVar.w = round;
                    eleVar.v = Math.round(eleVar.s / round);
                    while (true) {
                        i2 = eleVar.v;
                        i3 = eleVar.w;
                        i4 = i2 * i3;
                        if (i4 >= eleVar.s) {
                            break;
                        } else if (i2 / i3 < f4) {
                            eleVar.v = i2 + 1;
                        } else {
                            eleVar.w = i3 + 1;
                        }
                    }
                    eleVar.s = i4;
                    eleVar.x = Math.max(f3 / i2, f / i3);
                    GLES20.glGenBuffers(2, iArr, 0);
                    for (int i11 = 0; i11 < 2; i11++) {
                        GLES20.glBindBuffer(34962, iArr[i11]);
                        GLES20.glBufferData(34962, eleVar.s * 28, null, 35048);
                    }
                    if (eleVar.e != null) {
                        this.Y.add(eleVar);
                    }
                }
                this.Z = true;
                int[] iArr2 = eleVar.B;
                boolean z = eleVar.D;
                float f5 = eleVar.m;
                int i12 = eleVar.u;
                int i13 = eleVar.t;
                Matrix matrix = eleVar.r;
                fle fleVar = eleVar.E;
                long nanoTime = System.nanoTime();
                double d = eleVar.b < 0 ? 0.0d : (nanoTime - r8) / 1.0E9d;
                eleVar.b = nanoTime;
                if (eleVar.n && !eleVar.o) {
                    matrix.reset();
                    matrix.postScale(i13, i12);
                    matrix.postTranslate(eleVar.i, eleVar.j);
                    eleVar.c();
                }
                eleVar.c = (float) ((f5 * d) + eleVar.c);
                GLES20.glUniformMatrix3fv(fleVar.y, 1, false, eleVar.p, 0);
                GLES20.glUniform1f(fleVar.H, eleVar.d ? 1.0f : 0.0f);
                GLES20.glUniform1f(fleVar.I, eleVar.c);
                GLES20.glUniform1f(fleVar.J, ((float) d) * f5);
                GLES20.glUniform1f(fleVar.K, eleVar.s);
                GLES20.glUniform3f(fleVar.M, eleVar.v, eleVar.w, eleVar.x);
                GLES20.glUniform2f(fleVar.T, eleVar.g, eleVar.h);
                GLES20.glUniform1f(fleVar.U, z ? 0.8f : 1.0f);
                GLES20.glUniform1f(fleVar.V, z ? 1.0f : 0.6f);
                GLES20.glUniform2f(fleVar.N, i13, i12);
                GLES20.glUniform1f(fleVar.O, eleVar.y);
                GLES20.glUniform2f(fleVar.P, 0.0f, 0.0f);
                GLES20.glUniform1f(fleVar.R, eleVar.k);
                GLES20.glUniform1f(fleVar.S, eleVar.l);
                GLES20.glActiveTexture(33984);
                GLES20.glBindTexture(3553, eleVar.A[0]);
                GLES20.glUniform1i(fleVar.Q, 0);
                GLES20.glBindBuffer(34962, iArr2[eleVar.z]);
                GLES20.glVertexAttribPointer(0, 2, 5126, false, 28, 0);
                GLES20.glEnableVertexAttribArray(0);
                GLES20.glVertexAttribPointer(1, 2, 5126, false, 28, 8);
                GLES20.glEnableVertexAttribArray(1);
                GLES20.glVertexAttribPointer(2, 2, 5126, false, 28, 16);
                GLES20.glEnableVertexAttribArray(2);
                GLES20.glVertexAttribPointer(3, 1, 5126, false, 28, 24);
                GLES20.glEnableVertexAttribArray(3);
                GLES30.glBindBufferBase(35982, 0, iArr2[1 - eleVar.z]);
                GLES20.glVertexAttribPointer(0, 2, 5126, false, 28, 0);
                GLES20.glEnableVertexAttribArray(0);
                GLES20.glVertexAttribPointer(1, 2, 5126, false, 28, 8);
                GLES20.glEnableVertexAttribArray(1);
                GLES20.glVertexAttribPointer(2, 2, 5126, false, 28, 16);
                GLES20.glEnableVertexAttribArray(2);
                GLES20.glVertexAttribPointer(3, 1, 5126, false, 28, 24);
                GLES20.glEnableVertexAttribArray(3);
                GLES30.glBeginTransformFeedback(0);
                GLES20.glDrawArrays(0, 0, eleVar.s);
                GLES30.glEndTransformFeedback();
                GLES20.glBindBuffer(34962, 0);
                GLES20.glBindBuffer(35982, 0);
                eleVar.d = false;
                eleVar.z = 1 - eleVar.z;
                if (eleVar.c > eleVar.l + (eleVar.D ? 2.0f : 0.9f)) {
                    eleVar.a();
                    this.X.remove(i6);
                    i = 1;
                    this.W = !this.X.isEmpty();
                    i6--;
                } else {
                    i = 1;
                }
                i6 += i;
            }
            while (true) {
                int glGetError = GLES20.glGetError();
                if (glGetError != 0) {
                    ug4.d("thanos gles error " + glGetError);
                } else {
                    try {
                        break;
                    } catch (Exception e) {
                        ug4.g(e, true);
                        int i14 = 0;
                        while (true) {
                            int size = this.Y.size();
                            arrayList = this.Y;
                            if (i14 >= size) {
                                break;
                            }
                            nm.h3(((ele) arrayList.get(i14)).e);
                            i14++;
                        }
                        arrayList.clear();
                        while (true) {
                            int size2 = this.X.size();
                            ArrayList arrayList4 = this.X;
                            if (i5 >= size2) {
                                arrayList4.clear();
                                nm.h3(new uua((byte) 11));
                                h();
                                return;
                            }
                            ((ele) arrayList4.get(i5)).a();
                            i5++;
                        }
                    }
                }
            }
            this.h.eglSwapBuffers(this.n, this.s);
            while (true) {
                int size3 = this.Y.size();
                arrayList2 = this.Y;
                if (i5 >= size3) {
                    break;
                }
                nm.h3(((ele) arrayList2.get(i5)).e);
                i5++;
            }
            arrayList2.clear();
            if (this.X.isEmpty() && this.Z) {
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
            ug4.d("ThanosEffect: eglDisplay == egl.EGL_NO_DISPLAY");
            h();
            return;
        }
        if (!egl102.eglInitialize(eglGetDisplay, new int[2])) {
            ug4.d("ThanosEffect: failed eglInitialize");
            h();
            return;
        }
        EGLConfig[] eGLConfigArr = new EGLConfig[1];
        if (!this.h.eglChooseConfig(this.n, new int[]{12324, 8, 12323, 8, 12322, 8, 12321, 8, 12352, 64, 12344}, eGLConfigArr, 1, new int[1])) {
            ug4.d("ThanosEffect: failed eglChooseConfig");
            g();
            return;
        }
        EGLConfig eGLConfig = eGLConfigArr[0];
        this.r = eGLConfig;
        EGLContext eglCreateContext = this.h.eglCreateContext(this.n, eGLConfig, EGL10.EGL_NO_CONTEXT, new int[]{12440, 3, 12344});
        this.w = eglCreateContext;
        if (eglCreateContext == null) {
            ug4.d("ThanosEffect: eglContext == null");
            h();
            return;
        }
        EGLSurface eglCreateWindowSurface = this.h.eglCreateWindowSurface(this.n, this.r, this.c, null);
        this.s = eglCreateWindowSurface;
        if (eglCreateWindowSurface == null) {
            ug4.d("ThanosEffect: eglSurface == null");
            h();
            return;
        }
        if (!this.h.eglMakeCurrent(this.n, eglCreateWindowSurface, eglCreateWindowSurface, this.w)) {
            ug4.d("ThanosEffect: failed eglMakeCurrent");
            h();
            return;
        }
        int glCreateShader = GLES20.glCreateShader(35633);
        int glCreateShader2 = GLES20.glCreateShader(35632);
        if (glCreateShader == 0 || glCreateShader2 == 0) {
            ug4.d("ThanosEffect: vertexShader == 0 || fragmentShader == 0");
            h();
            return;
        }
        GLES20.glShaderSource(glCreateShader, nm.z2(null, R.raw.thanos_vertex));
        GLES20.glCompileShader(glCreateShader);
        int[] iArr = new int[1];
        GLES20.glGetShaderiv(glCreateShader, 35713, iArr, 0);
        if (iArr[0] != 1) {
            ug4.d("ThanosEffect, compile vertex shader error: " + GLES20.glGetShaderInfoLog(glCreateShader));
            GLES20.glDeleteShader(glCreateShader);
            h();
            return;
        }
        GLES20.glShaderSource(glCreateShader2, nm.z2(null, R.raw.thanos_fragment));
        GLES20.glCompileShader(glCreateShader2);
        GLES20.glGetShaderiv(glCreateShader2, 35713, iArr, 0);
        if (iArr[0] != 1) {
            ug4.d("ThanosEffect, compile fragment shader error: " + GLES20.glGetShaderInfoLog(glCreateShader2));
            GLES20.glDeleteShader(glCreateShader2);
            h();
            return;
        }
        int glCreateProgram = GLES20.glCreateProgram();
        this.x = glCreateProgram;
        if (glCreateProgram == 0) {
            ug4.d("ThanosEffect: drawProgram == 0");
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
            ug4.d("ThanosEffect, link program error: " + GLES20.glGetProgramInfoLog(i2));
            h();
            return;
        }
        this.y = GLES20.glGetUniformLocation(i2, "matrix");
        this.N = GLES20.glGetUniformLocation(this.x, "rectSize");
        this.P = GLES20.glGetUniformLocation(this.x, "rectPos");
        this.H = GLES20.glGetUniformLocation(this.x, "reset");
        this.I = GLES20.glGetUniformLocation(this.x, "time");
        this.J = GLES20.glGetUniformLocation(this.x, "deltaTime");
        this.K = GLES20.glGetUniformLocation(this.x, "particlesCount");
        this.L = GLES20.glGetUniformLocation(this.x, "size");
        this.M = GLES20.glGetUniformLocation(this.x, "gridSize");
        this.Q = GLES20.glGetUniformLocation(this.x, "tex");
        this.O = GLES20.glGetUniformLocation(this.x, "seed");
        this.R = GLES20.glGetUniformLocation(this.x, "dp");
        this.S = GLES20.glGetUniformLocation(this.x, "longevity");
        this.T = GLES20.glGetUniformLocation(this.x, "offset");
        this.U = GLES20.glGetUniformLocation(this.x, "scale");
        this.V = GLES20.glGetUniformLocation(this.x, "uvOffset");
        GLES20.glViewport(0, 0, this.e, this.f);
        GLES20.glDisable(3042);
        GLES20.glClearColor(0.0f, 0.0f, 0.0f, 0.0f);
        GLES20.glUseProgram(this.x);
        GLES20.glUniform2f(this.L, this.e, this.f);
    }

    public final void g() {
        if (!this.b.get()) {
            ug4.b("ThanosEffect: kill failed, already dead");
            return;
        }
        ug4.b("ThanosEffect: kill");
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
            ug4.b("ThanosEffect: killInternal failed, already dead");
            return;
        }
        ug4.b("ThanosEffect: killInternal");
        int i = 0;
        atomicBoolean.set(false);
        while (true) {
            arrayList = this.X;
            if (i >= arrayList.size()) {
                break;
            }
            ((ele) arrayList.get(i)).a();
            i++;
        }
        arrayList.clear();
        SurfaceTexture surfaceTexture = this.c;
        if (surfaceTexture != null) {
            surfaceTexture.release();
        }
        hle.b(this.d);
        this.d = null;
        Looper myLooper = Looper.myLooper();
        if (myLooper != null) {
            myLooper.quit();
        }
    }

    @Override // ks3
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
                GLES20.glUniform2f(this.L, i3, i4);
            }
            e();
            return;
        }
        if (i == 2) {
            h();
            return;
        }
        if (i == 3) {
            a((ele) message.obj);
            return;
        }
        ArrayList arrayList = this.X;
        if (i == 4) {
            while (i2 < arrayList.size()) {
                ele eleVar = (ele) arrayList.get(i2);
                eleVar.g += message.arg1;
                eleVar.h += message.arg2;
                i2++;
            }
            return;
        }
        if (i == 5) {
            View view = (View) message.obj;
            while (i2 < arrayList.size()) {
                ele eleVar2 = (ele) arrayList.get(i2);
                if (eleVar2.a.contains(view)) {
                    eleVar2.a();
                    arrayList.remove(i2);
                    i2--;
                }
                i2++;
            }
        }
    }

    @Override // ks3, java.lang.Thread, java.lang.Runnable
    public final void run() {
        ArrayList arrayList = this.a0;
        int i = 0;
        try {
            f();
            if (!arrayList.isEmpty()) {
                while (i < arrayList.size()) {
                    a((ele) arrayList.get(i));
                    i++;
                }
                arrayList.clear();
            }
            super.run();
        } catch (Exception e) {
            ug4.g(e, true);
            while (i < arrayList.size()) {
                ele eleVar = (ele) arrayList.get(i);
                Runnable runnable = eleVar.e;
                if (runnable != null) {
                    nm.h3(runnable);
                }
                eleVar.a();
                i++;
            }
            arrayList.clear();
            nm.h3(new uua((byte) 10));
            h();
        }
    }
}
