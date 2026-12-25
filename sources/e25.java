// default package

import android.content.Context;
import android.graphics.Bitmap;
import android.graphics.Color;
import android.opengl.GLES20;
import android.opengl.GLSurfaceView;
import android.opengl.GLUtils;
import android.opengl.Matrix;
import javax.microedition.khronos.egl.EGLConfig;
import javax.microedition.khronos.opengles.GL10;

/* compiled from: r8-map-id-91fc5936baae86a6e7268a75c25593473f6f95633d1974227af35a8af3c87efe */
/* loaded from: classes2.dex */
public final class e25 implements GLSurfaceView.Renderer {
    public final boolean D;
    public final byte E;
    public boolean F;
    public float G;
    public int a;
    public int b;
    public vx5 c;
    public float l;
    public final Context q;
    public Bitmap r;
    public float s;
    public float t;
    public float u;
    public float v;
    public boolean w;
    public int x;
    public int y;
    public float d = 0.0f;
    public float e = 0.0f;
    public volatile float f = 0.0f;
    public volatile float g = 0.0f;
    public volatile float h = 1.0f;
    public float i = 0.0f;
    public volatile float j = 0.0f;
    public float k = 0.0f;
    public final float[] m = new float[16];
    public final float[] n = new float[16];
    public final float[] o = new float[16];
    public final float[] p = new float[16];
    public int z = d7c.Ek;
    public int A = d7c.Fk;
    public final int B = d7c.Ok;
    public final int C = d7c.Pk;

    /* JADX WARN: Multi-variable type inference failed */
    public e25(Context context, int i, int i2) {
        this.l = 0.0f;
        this.q = context;
        this.D = i;
        this.E = i2;
        if (i2 == 2) {
            this.l = 1.0f;
        }
        b();
    }

    public static int a(int i, String str) {
        int[] iArr = new int[1];
        int glCreateShader = GLES20.glCreateShader(i);
        if (glCreateShader == 0) {
            return 0;
        }
        GLES20.glShaderSource(glCreateShader, str);
        GLES20.glCompileShader(glCreateShader);
        GLES20.glGetShaderiv(glCreateShader, 35713, iArr, 0);
        if (iArr[0] != 0) {
            return glCreateShader;
        }
        throw new RuntimeException("Could not compile program: " + GLES20.glGetShaderInfoLog(glCreateShader) + " " + str);
    }

    public final void b() {
        int i = d7c.b5;
        boolean z = false;
        this.w = mr2.h(d7c.v0(null, i, false)) < 0.5d;
        this.x = mr2.f(this.l, d7c.v0(null, this.z, false), d7c.v0(null, this.B, false));
        this.y = mr2.f(this.l, d7c.v0(null, this.A, false), d7c.v0(null, this.C, false));
        if (this.D && mr2.h(d7c.v0(null, i, false)) < 0.5d) {
            z = true;
        }
        this.F = z;
    }

    @Override // android.opengl.GLSurfaceView.Renderer
    public final void onDrawFrame(GL10 gl10) {
        GLES20.glClear(16640);
        GLES20.glEnable(2929);
        Matrix.setLookAtM(this.o, 0, 0.0f, this.E == 4 ? 40.0f : 0.0f, 100.0f, 0.0f, 0.0f, 0.0f, 0.0f, 1.0f, 0.0f);
        Matrix.setIdentityM(this.p, 0);
        Matrix.translateM(this.p, 0, 0.0f, this.e, 0.0f);
        Matrix.rotateM(this.p, 0, (-this.i) - this.j, 1.0f, 0.0f, 0.0f);
        Matrix.rotateM(this.p, 0, (-this.d) - this.f, 0.0f, 1.0f, 0.0f);
        Matrix.multiplyMM(this.m, 0, this.o, 0, this.p, 0);
        float[] fArr = this.m;
        Matrix.multiplyMM(fArr, 0, this.n, 0, fArr, 0);
        vx5 vx5Var = this.c;
        if (vx5Var != null) {
            vx5Var.b = (float) Math.toRadians(this.d + this.f);
            this.c.c = (float) Math.toRadians(this.i + this.j);
            this.c.d = (float) Math.toRadians(this.g);
            this.c.e = this.h;
            vx5 vx5Var2 = this.c;
            vx5Var2.getClass();
            vx5Var2.J = this.w;
            vx5Var2.E = this.x;
            vx5Var2.F = this.y;
            float[] fArr2 = this.m;
            float[] fArr3 = this.p;
            int i = this.a;
            int i2 = this.b;
            float f = this.s;
            float f2 = this.u;
            float f3 = this.t;
            float f4 = this.v;
            float f5 = this.k;
            float f6 = this.l;
            float f7 = this.G;
            if (vx5Var2.a != null) {
                float min = Math.min(1.0f, (Math.max(0.0f, Math.min(f7, 0.1f)) / 0.22f) + vx5Var2.z);
                vx5Var2.z = min;
                ds3 ds3Var = vx5Var2.a;
                ds3Var.B = vx5Var2.e;
                ds3Var.C = (byte) 0;
                ds3Var.c(i, i2, vx5Var2.b, vx5Var2.c, vx5Var2.d, f7, min * vx5Var2.A, f5, false);
                return;
            }
            if (vx5Var2.Z != null) {
                GLES20.glBindTexture(3553, vx5Var2.o);
                GLUtils.texImage2D(3553, 0, vx5Var2.Z, 0);
                vx5Var2.Z = null;
            }
            GLES20.glUniform1i(vx5Var2.l, 0);
            GLES20.glUniform1f(vx5Var2.s, vx5Var2.x);
            GLES20.glUniform1f(vx5Var2.t, vx5Var2.z);
            GLES20.glUniform1f(vx5Var2.v, f5);
            GLES20.glUniform1f(vx5Var2.w, f6);
            GLES20.glUniformMatrix4fv(vx5Var2.g, 1, false, fArr2, 0);
            GLES20.glUniformMatrix4fv(vx5Var2.h, 1, false, fArr3, 0);
            GLES20.glUniform1f(vx5Var2.K, vx5Var2.B);
            GLES20.glUniform1f(vx5Var2.L, vx5Var2.C);
            GLES20.glUniform1f(vx5Var2.M, vx5Var2.D);
            GLES20.glUniform1f(vx5Var2.P, vx5Var2.G);
            GLES20.glUniform3f(vx5Var2.N, Color.red(vx5Var2.E) / 255.0f, Color.green(vx5Var2.E) / 255.0f, Color.blue(vx5Var2.E) / 255.0f);
            GLES20.glUniform3f(vx5Var2.O, Color.red(vx5Var2.F) / 255.0f, Color.green(vx5Var2.F) / 255.0f, Color.blue(vx5Var2.F) / 255.0f);
            GLES20.glUniform3f(vx5Var2.Q, Color.red(vx5Var2.H) / 255.0f, Color.green(vx5Var2.H) / 255.0f, Color.blue(vx5Var2.H) / 255.0f);
            GLES20.glUniform3f(vx5Var2.R, Color.red(vx5Var2.I) / 255.0f, Color.green(vx5Var2.I) / 255.0f, Color.blue(vx5Var2.I) / 255.0f);
            GLES20.glUniform2f(vx5Var2.S, i, i2);
            GLES20.glUniform4f(vx5Var2.T, f, f2, f3, f4);
            GLES20.glUniform1i(vx5Var2.W, vx5Var2.J ? 1 : 0);
            float f8 = vx5Var2.d0 + f7;
            vx5Var2.d0 = f8;
            GLES20.glUniform1f(vx5Var2.X, f8);
            for (int i3 = 0; i3 < vx5Var2.a0; i3++) {
                int i4 = i3 * 3;
                GLES20.glBindBuffer(34962, vx5Var2.c0[i4]);
                GLES20.glVertexAttribPointer(vx5Var2.q, 2, 5126, false, 0, 0);
                GLES20.glBindBuffer(34962, vx5Var2.c0[i4 + 1]);
                GLES20.glVertexAttribPointer(vx5Var2.r, 3, 5126, false, 0, 0);
                GLES20.glBindBuffer(34962, vx5Var2.c0[i4 + 2]);
                GLES20.glVertexAttribPointer(vx5Var2.p, 3, 5126, false, 0, 0);
                GLES20.glUniform1i(vx5Var2.U, i3);
                GLES20.glUniform1i(vx5Var2.V, vx5Var2.b0);
                GLES20.glDrawArrays(4, 0, vx5Var2.y[i3] / 3);
            }
            float f9 = vx5Var2.z;
            if (f9 < 1.0f) {
                float f10 = f9 + 0.07272727f;
                vx5Var2.z = f10;
                if (f10 > 1.0f) {
                    vx5Var2.z = 1.0f;
                }
            }
            float f11 = vx5Var2.x + 5.0E-4f;
            vx5Var2.x = f11;
            if (f11 > 1.0f) {
                vx5Var2.x = f11 - 1.0f;
            }
        }
    }

    @Override // android.opengl.GLSurfaceView.Renderer
    public final void onSurfaceChanged(GL10 gl10, int i, int i2) {
        this.a = i;
        this.b = i2;
        GLES20.glViewport(0, 0, i, i2);
        Matrix.perspectiveM(this.n, 0, this.E == 4 ? 12.0f : 53.13f, i / i2, 1.0f, 200.0f);
    }

    @Override // android.opengl.GLSurfaceView.Renderer
    public final void onSurfaceCreated(GL10 gl10, EGLConfig eGLConfig) {
        GLES20.glClearColor(0.0f, 0.0f, 0.0f, 0.0f);
        vx5 vx5Var = this.c;
        if (vx5Var != null) {
            ds3 ds3Var = vx5Var.a;
            if (ds3Var != null) {
                ds3Var.b();
                vx5Var.a = null;
            } else {
                GLES20.glDeleteProgram(vx5Var.f);
            }
        }
        vx5 vx5Var2 = new vx5(this.q, this.E);
        this.c = vx5Var2;
        Bitmap bitmap = this.r;
        if (bitmap != null && vx5Var2.a == null) {
            vx5Var2.Z = bitmap;
        }
        if (this.F) {
            vx5Var2.B = 1.0f;
            vx5Var2.C = 0.2f;
        }
    }
}
