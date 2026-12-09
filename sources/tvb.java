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

/* compiled from: r8-map-id-2882c56c2681cca8c5a942a8cc515cbd2f69c83239845e3cb1eab634ed9e4eb9 */
/* loaded from: classes2.dex */
public final class tvb extends er3 {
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
    public qvb d;
    public int e;
    public int f;
    public EGL10 h;
    public EGLDisplay n;
    public EGLConfig r;
    public EGLSurface s;
    public EGLContext w;
    public int x;
    public int y;

    public tvb(SurfaceTexture surfaceTexture, qvb qvbVar, qvb qvbVar2, int i, int i2) {
        super("ThanosEffect.DrawingThread", false);
        this.b = new AtomicBoolean(true);
        this.U = new ArrayList();
        this.V = new ArrayList();
        this.W = false;
        this.X = new ArrayList();
        this.c = surfaceTexture;
        this.d = qvbVar2;
        this.e = i;
        this.f = i2;
        start();
    }

    public final void a(svb svbVar) {
        int i = 0;
        GLES20.glGenTextures(1, svbVar.A, 0);
        GLES20.glBindTexture(3553, svbVar.A[0]);
        GLES20.glTexParameteri(3553, 10241, 9729);
        GLES20.glTexParameteri(3553, 10240, 9729);
        GLES20.glTexParameteri(3553, 10242, 33071);
        GLES20.glTexParameteri(3553, 10243, 33071);
        GLUtils.texImage2D(3553, 0, svbVar.C, 0);
        GLES20.glBindTexture(3553, 0);
        svbVar.C.recycle();
        svbVar.C = null;
        if (svbVar.D) {
            ArrayList arrayList = this.U;
            int size = arrayList.size();
            while (i < size) {
                Object obj = arrayList.get(i);
                i++;
                ((svb) obj).a();
            }
            this.U.clear();
        }
        this.U.add(svbVar);
        this.T = true;
    }

    public final void b(float f, View view, Runnable runnable) {
        if (this.b.get()) {
            svb svbVar = new svb(this, view, f, runnable);
            getHandler();
            this.T = true;
            postRunnable(new rvb(this, svbVar, (byte) 2));
            return;
        }
        if (view != null) {
            view.setVisibility(8);
        }
        if (runnable != null) {
            bm.f3(runnable);
        }
        qvb qvbVar = this.d;
        if (qvbVar != null) {
            bm.f3(qvbVar);
            this.d = null;
        }
    }

    public final void c(Matrix matrix, Bitmap bitmap, Runnable runnable, Runnable runnable2) {
        if (!this.b.get()) {
            bm.f3(new o6b(runnable, runnable2, (byte) 1));
            vvb.b(this.d);
            this.d = null;
        } else {
            svb svbVar = new svb(this, matrix, bitmap, runnable, runnable2);
            getHandler();
            this.T = true;
            postRunnable(new rvb(this, svbVar, (byte) 1));
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final void d(ArrayList arrayList, Runnable runnable) {
        Object[] objArr = 0;
        if (this.b.get()) {
            svb svbVar = new svb(this, arrayList, runnable);
            this.T = true;
            postRunnable(new rvb(this, svbVar, objArr == true ? 1 : 0));
            return;
        }
        for (int i = 0; i < arrayList.size(); i++) {
            ((View) arrayList.get(i)).setVisibility(8);
        }
        if (runnable != null) {
            bm.f3(runnable);
        }
        qvb qvbVar = this.d;
        if (qvbVar != null) {
            bm.f3(qvbVar);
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
                svb svbVar = (svb) this.U.get(i5);
                if (svbVar.d) {
                    ArrayList arrayList3 = this.U;
                    int i6 = i4;
                    int i7 = i6;
                    while (i6 < arrayList3.size()) {
                        i7 += ((svb) arrayList3.get(i6)).u;
                        i6++;
                    }
                    float f = svbVar.u;
                    float f2 = f / i7;
                    int[] iArr = svbVar.B;
                    int i8 = svbVar.t;
                    int o = bna.o();
                    int i9 = svbVar.E.a ? 120000 : o != 1 ? o != 2 ? 30000 : 120000 : 60000;
                    if (svbVar.D) {
                        i9 /= 2;
                    }
                    float max = Math.max(bm.O(0.4f), 1.0f);
                    svbVar.s = Utilities.j((int) ((r6 * i8) / (max * max)), (int) (i9 * f2), 10);
                    float f3 = i8;
                    float f4 = f3 / f;
                    int round = (int) Math.round(Math.sqrt(r4 / f4));
                    svbVar.w = round;
                    svbVar.v = Math.round(svbVar.s / round);
                    while (true) {
                        i = svbVar.v;
                        i2 = svbVar.w;
                        i3 = i * i2;
                        if (i3 >= svbVar.s) {
                            break;
                        } else if (i / i2 < f4) {
                            svbVar.v = i + 1;
                        } else {
                            svbVar.w = i2 + 1;
                        }
                    }
                    svbVar.s = i3;
                    svbVar.x = Math.max(f3 / i, f / i2);
                    GLES20.glGenBuffers(2, iArr, i4);
                    for (int i10 = i4; i10 < 2; i10++) {
                        GLES20.glBindBuffer(34962, iArr[i10]);
                        GLES20.glBufferData(34962, svbVar.s * 28, null, 35048);
                    }
                    if (svbVar.e != null) {
                        this.V.add(svbVar);
                    }
                }
                this.W = true;
                int[] iArr2 = svbVar.B;
                boolean z = svbVar.D;
                float f5 = svbVar.m;
                int i11 = svbVar.u;
                int i12 = svbVar.t;
                Matrix matrix = svbVar.r;
                tvb tvbVar = svbVar.E;
                long nanoTime = System.nanoTime();
                double d = svbVar.b < 0 ? 0.0d : (nanoTime - r5) / 1.0E9d;
                svbVar.b = nanoTime;
                if (svbVar.n && !svbVar.o) {
                    matrix.reset();
                    matrix.postScale(i12, i11);
                    matrix.postTranslate(svbVar.i, svbVar.j);
                    svbVar.c();
                }
                svbVar.c = (float) ((f5 * d) + svbVar.c);
                GLES20.glUniformMatrix3fv(tvbVar.y, 1, false, svbVar.p, 0);
                GLES20.glUniform1f(tvbVar.E, svbVar.d ? 1.0f : 0.0f);
                GLES20.glUniform1f(tvbVar.F, svbVar.c);
                GLES20.glUniform1f(tvbVar.G, ((float) d) * f5);
                GLES20.glUniform1f(tvbVar.H, svbVar.s);
                GLES20.glUniform3f(tvbVar.J, svbVar.v, svbVar.w, svbVar.x);
                GLES20.glUniform2f(tvbVar.Q, svbVar.g, svbVar.h);
                GLES20.glUniform1f(tvbVar.R, z ? 0.8f : 1.0f);
                GLES20.glUniform1f(tvbVar.S, z ? 1.0f : 0.6f);
                GLES20.glUniform2f(tvbVar.K, i12, i11);
                GLES20.glUniform1f(tvbVar.L, svbVar.y);
                GLES20.glUniform2f(tvbVar.M, 0.0f, 0.0f);
                GLES20.glUniform1f(tvbVar.O, svbVar.k);
                GLES20.glUniform1f(tvbVar.P, svbVar.l);
                GLES20.glActiveTexture(33984);
                GLES20.glBindTexture(3553, svbVar.A[0]);
                GLES20.glUniform1i(tvbVar.N, 0);
                GLES20.glBindBuffer(34962, iArr2[svbVar.z]);
                GLES20.glVertexAttribPointer(0, 2, 5126, false, 28, 0);
                GLES20.glEnableVertexAttribArray(0);
                GLES20.glVertexAttribPointer(1, 2, 5126, false, 28, 8);
                GLES20.glEnableVertexAttribArray(1);
                GLES20.glVertexAttribPointer(2, 2, 5126, false, 28, 16);
                GLES20.glEnableVertexAttribArray(2);
                GLES20.glVertexAttribPointer(3, 1, 5126, false, 28, 24);
                GLES20.glEnableVertexAttribArray(3);
                GLES30.glBindBufferBase(35982, 0, iArr2[1 - svbVar.z]);
                GLES20.glVertexAttribPointer(0, 2, 5126, false, 28, 0);
                GLES20.glEnableVertexAttribArray(0);
                GLES20.glVertexAttribPointer(1, 2, 5126, false, 28, 8);
                GLES20.glEnableVertexAttribArray(1);
                GLES20.glVertexAttribPointer(2, 2, 5126, false, 28, 16);
                GLES20.glEnableVertexAttribArray(2);
                GLES20.glVertexAttribPointer(3, 1, 5126, false, 28, 24);
                GLES20.glEnableVertexAttribArray(3);
                GLES30.glBeginTransformFeedback(0);
                GLES20.glDrawArrays(0, 0, svbVar.s);
                GLES30.glEndTransformFeedback();
                GLES20.glBindBuffer(34962, 0);
                GLES20.glBindBuffer(35982, 0);
                svbVar.d = false;
                svbVar.z = 1 - svbVar.z;
                if (svbVar.c > svbVar.l + (svbVar.D ? 2.0f : 0.9f)) {
                    svbVar.a();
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
                    mf4.d("thanos gles error " + glGetError);
                } else {
                    try {
                        break;
                    } catch (Exception e) {
                        mf4.g(e, true);
                        int i14 = i13;
                        while (true) {
                            int size = this.V.size();
                            arrayList = this.V;
                            if (i14 >= size) {
                                break;
                            }
                            bm.f3(((svb) arrayList.get(i14)).e);
                            i14++;
                        }
                        arrayList.clear();
                        int i15 = i13;
                        while (true) {
                            int size2 = this.U.size();
                            ArrayList arrayList4 = this.U;
                            if (i15 >= size2) {
                                arrayList4.clear();
                                bm.f3(new mta(b));
                                h();
                                return;
                            }
                            ((svb) arrayList4.get(i15)).a();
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
                bm.f3(((svb) arrayList2.get(i16)).e);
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
            mf4.d("ThanosEffect: eglDisplay == egl.EGL_NO_DISPLAY");
            h();
            return;
        }
        if (!egl102.eglInitialize(eglGetDisplay, new int[2])) {
            mf4.d("ThanosEffect: failed eglInitialize");
            h();
            return;
        }
        EGLConfig[] eGLConfigArr = new EGLConfig[1];
        if (!this.h.eglChooseConfig(this.n, new int[]{12324, 8, 12323, 8, 12322, 8, 12321, 8, 12352, 64, 12344}, eGLConfigArr, 1, new int[1])) {
            mf4.d("ThanosEffect: failed eglChooseConfig");
            g();
            return;
        }
        EGLConfig eGLConfig = eGLConfigArr[0];
        this.r = eGLConfig;
        EGLContext eglCreateContext = this.h.eglCreateContext(this.n, eGLConfig, EGL10.EGL_NO_CONTEXT, new int[]{12440, 3, 12344});
        this.w = eglCreateContext;
        if (eglCreateContext == null) {
            mf4.d("ThanosEffect: eglContext == null");
            h();
            return;
        }
        EGLSurface eglCreateWindowSurface = this.h.eglCreateWindowSurface(this.n, this.r, this.c, null);
        this.s = eglCreateWindowSurface;
        if (eglCreateWindowSurface == null) {
            mf4.d("ThanosEffect: eglSurface == null");
            h();
            return;
        }
        if (!this.h.eglMakeCurrent(this.n, eglCreateWindowSurface, eglCreateWindowSurface, this.w)) {
            mf4.d("ThanosEffect: failed eglMakeCurrent");
            h();
            return;
        }
        int glCreateShader = GLES20.glCreateShader(35633);
        int glCreateShader2 = GLES20.glCreateShader(35632);
        if (glCreateShader == 0 || glCreateShader2 == 0) {
            mf4.d("ThanosEffect: vertexShader == 0 || fragmentShader == 0");
            h();
            return;
        }
        GLES20.glShaderSource(glCreateShader, bm.y2(null, R.raw.thanos_vertex));
        GLES20.glCompileShader(glCreateShader);
        int[] iArr = new int[1];
        GLES20.glGetShaderiv(glCreateShader, 35713, iArr, 0);
        if (iArr[0] != 1) {
            mf4.d("ThanosEffect, compile vertex shader error: " + GLES20.glGetShaderInfoLog(glCreateShader));
            GLES20.glDeleteShader(glCreateShader);
            h();
            return;
        }
        GLES20.glShaderSource(glCreateShader2, bm.y2(null, R.raw.thanos_fragment));
        GLES20.glCompileShader(glCreateShader2);
        GLES20.glGetShaderiv(glCreateShader2, 35713, iArr, 0);
        if (iArr[0] != 1) {
            mf4.d("ThanosEffect, compile fragment shader error: " + GLES20.glGetShaderInfoLog(glCreateShader2));
            GLES20.glDeleteShader(glCreateShader2);
            h();
            return;
        }
        int glCreateProgram = GLES20.glCreateProgram();
        this.x = glCreateProgram;
        if (glCreateProgram == 0) {
            mf4.d("ThanosEffect: drawProgram == 0");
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
            mf4.d("ThanosEffect, link program error: " + GLES20.glGetProgramInfoLog(i2));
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
            mf4.b("ThanosEffect: kill failed, already dead");
            return;
        }
        mf4.b("ThanosEffect: kill");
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
            mf4.b("ThanosEffect: killInternal failed, already dead");
            return;
        }
        mf4.b("ThanosEffect: killInternal");
        int i = 0;
        atomicBoolean.set(false);
        while (true) {
            arrayList = this.U;
            if (i >= arrayList.size()) {
                break;
            }
            ((svb) arrayList.get(i)).a();
            i++;
        }
        arrayList.clear();
        SurfaceTexture surfaceTexture = this.c;
        if (surfaceTexture != null) {
            surfaceTexture.release();
        }
        vvb.b(this.d);
        this.d = null;
        Looper myLooper = Looper.myLooper();
        if (myLooper != null) {
            myLooper.quit();
        }
    }

    @Override // er3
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
            a((svb) message.obj);
            return;
        }
        ArrayList arrayList = this.U;
        if (i == 4) {
            while (i2 < arrayList.size()) {
                svb svbVar = (svb) arrayList.get(i2);
                svbVar.g += message.arg1;
                svbVar.h += message.arg2;
                i2++;
            }
            return;
        }
        if (i == 5) {
            View view = (View) message.obj;
            while (i2 < arrayList.size()) {
                svb svbVar2 = (svb) arrayList.get(i2);
                if (svbVar2.a.contains(view)) {
                    svbVar2.a();
                    arrayList.remove(i2);
                    i2--;
                }
                i2++;
            }
        }
    }

    @Override // er3, java.lang.Thread, java.lang.Runnable
    public final void run() {
        ArrayList arrayList = this.X;
        int i = 0;
        try {
            f();
            if (!arrayList.isEmpty()) {
                while (i < arrayList.size()) {
                    a((svb) arrayList.get(i));
                    i++;
                }
                arrayList.clear();
            }
            super.run();
        } catch (Exception e) {
            mf4.g(e, true);
            while (i < arrayList.size()) {
                svb svbVar = (svb) arrayList.get(i);
                Runnable runnable = svbVar.e;
                if (runnable != null) {
                    bm.f3(runnable);
                }
                svbVar.a();
                i++;
            }
            arrayList.clear();
            bm.f3(new mta((byte) 9));
            h();
        }
    }
}
