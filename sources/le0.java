// default package

import android.opengl.GLES20;

/* compiled from: r8-map-id-bcf06262cfde7327881513c3839b00e8b54d10f5809a1186296eb4ff90dac55e */
/* loaded from: classes.dex */
public class le0 {
    public int a;
    public int b;
    public int c;

    public le0(String str, String str2) {
        int n = is9.n(35633, str);
        this.b = n;
        int n2 = is9.n(35632, str2);
        this.c = n2;
        int m = is9.m(n, n2);
        this.a = m;
        int glGetUniformLocation = GLES20.glGetUniformLocation(m, "sTexture");
        GLES20.glUseProgram(m);
        GLES20.glUniform1i(glGetUniformLocation, 0);
    }

    public static le0 a(int i, byte[] bArr) {
        mh5 mh5Var = new mh5();
        mh5Var.a = bArr;
        mh5Var.b = Math.min(i, bArr.length);
        if (mh5Var.b() != -1590787827) {
            return null;
        }
        mh5Var.c();
        mh5Var.b();
        int b = mh5Var.b();
        if (mh5Var.d || b <= 0) {
            return null;
        }
        int b2 = mh5Var.b();
        mh5Var.c();
        int b3 = mh5Var.b();
        mh5Var.b();
        if (mh5Var.d || b2 < 0) {
            return null;
        }
        long j = mh5Var.c + b2;
        if (j > i) {
            return null;
        }
        int i2 = (int) j;
        return new le0(b3, i2, i - i2);
    }

    public final void b() {
        GLES20.glDeleteProgram(this.a);
        GLES20.glDeleteShader(this.b);
        GLES20.glDeleteShader(this.c);
    }

    public /* synthetic */ le0(int i, int i2, int i3) {
        this.a = i;
        this.b = i2;
        this.c = i3;
    }

    public le0() {
        this.a = 0;
        this.b = 0;
        this.c = 0;
    }
}
