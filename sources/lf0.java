// default package

import android.opengl.GLES20;

/* compiled from: r8-map-id-91fc5936baae86a6e7268a75c25593473f6f95633d1974227af35a8af3c87efe */
/* loaded from: classes.dex */
public class lf0 {
    public int a;
    public int b;
    public int c;

    public lf0(String str, String str2) {
        int n = d5a.n(35633, str);
        this.b = n;
        int n2 = d5a.n(35632, str2);
        this.c = n2;
        int m = d5a.m(n, n2);
        this.a = m;
        int glGetUniformLocation = GLES20.glGetUniformLocation(m, "sTexture");
        GLES20.glUseProgram(m);
        GLES20.glUniform1i(glGetUniformLocation, 0);
    }

    public static lf0 a(int i, byte[] bArr) {
        fq5 fq5Var = new fq5();
        fq5Var.a = bArr;
        fq5Var.b = Math.min(i, bArr.length);
        if (fq5Var.b() != -1590787827) {
            return null;
        }
        fq5Var.c();
        fq5Var.b();
        int b = fq5Var.b();
        if (fq5Var.d || b <= 0) {
            return null;
        }
        int b2 = fq5Var.b();
        fq5Var.c();
        int b3 = fq5Var.b();
        fq5Var.b();
        if (fq5Var.d || b2 < 0) {
            return null;
        }
        long j = fq5Var.c + b2;
        if (j > i) {
            return null;
        }
        int i2 = (int) j;
        return new lf0(b3, i2, i - i2);
    }

    public final void b() {
        GLES20.glDeleteProgram(this.a);
        GLES20.glDeleteShader(this.b);
        GLES20.glDeleteShader(this.c);
    }

    public /* synthetic */ lf0(int i, int i2, int i3) {
        this.a = i;
        this.b = i2;
        this.c = i3;
    }

    public lf0() {
        this.a = 0;
        this.b = 0;
        this.c = 0;
    }
}
