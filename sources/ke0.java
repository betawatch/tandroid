// default package

import android.opengl.GLES20;

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes.dex */
public class ke0 {
    public int a;
    public int b;
    public int c;

    public ke0(String str, String str2) {
        int n = ao9.n(35633, str);
        this.b = n;
        int n2 = ao9.n(35632, str2);
        this.c = n2;
        int m = ao9.m(n, n2);
        this.a = m;
        int glGetUniformLocation = GLES20.glGetUniformLocation(m, "sTexture");
        GLES20.glUseProgram(m);
        GLES20.glUniform1i(glGetUniformLocation, 0);
    }

    public static ke0 a(int i, byte[] bArr) {
        qf5 qf5Var = new qf5();
        qf5Var.a = bArr;
        qf5Var.b = Math.min(i, bArr.length);
        if (qf5Var.b() != -1590787827) {
            return null;
        }
        qf5Var.c();
        qf5Var.b();
        int b = qf5Var.b();
        if (qf5Var.d || b <= 0) {
            return null;
        }
        int b2 = qf5Var.b();
        qf5Var.c();
        int b3 = qf5Var.b();
        qf5Var.b();
        if (qf5Var.d || b2 < 0) {
            return null;
        }
        long j = qf5Var.c + b2;
        if (j > i) {
            return null;
        }
        int i2 = (int) j;
        return new ke0(b3, i2, i - i2);
    }

    public final void b() {
        GLES20.glDeleteProgram(this.a);
        GLES20.glDeleteShader(this.b);
        GLES20.glDeleteShader(this.c);
    }

    public /* synthetic */ ke0(int i, int i2, int i3) {
        this.a = i;
        this.b = i2;
        this.c = i3;
    }

    public ke0() {
        this.a = 0;
        this.b = 0;
        this.c = 0;
    }
}
