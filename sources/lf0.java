// default package

import android.opengl.GLES20;

/* compiled from: r8-map-id-4cb0c18fe6334732d7a28c07233e4b13a3273b5fccfe02c50d361e0664a6c507 */
/* loaded from: classes.dex */
public class lf0 {
    public int a;
    public int b;
    public int c;

    public lf0(String str, String str2) {
        int n = e6a.n(35633, str);
        this.b = n;
        int n2 = e6a.n(35632, str2);
        this.c = n2;
        int m = e6a.m(n, n2);
        this.a = m;
        int glGetUniformLocation = GLES20.glGetUniformLocation(m, "sTexture");
        GLES20.glUseProgram(m);
        GLES20.glUniform1i(glGetUniformLocation, 0);
    }

    public static lf0 a(int i, byte[] bArr) {
        jq5 jq5Var = new jq5();
        jq5Var.a = bArr;
        jq5Var.b = Math.min(i, bArr.length);
        if (jq5Var.b() != -1590787827) {
            return null;
        }
        jq5Var.c();
        jq5Var.b();
        int b = jq5Var.b();
        if (jq5Var.d || b <= 0) {
            return null;
        }
        int b2 = jq5Var.b();
        jq5Var.c();
        int b3 = jq5Var.b();
        jq5Var.b();
        if (jq5Var.d || b2 < 0) {
            return null;
        }
        long j = jq5Var.c + b2;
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
