// default package

import android.opengl.GLES20;

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes.dex */
public class jf0 {
    public int a;
    public int b;
    public int c;

    public jf0(String str, String str2) {
        int n = w4a.n(35633, str);
        this.b = n;
        int n2 = w4a.n(35632, str2);
        this.c = n2;
        int m = w4a.m(n, n2);
        this.a = m;
        int glGetUniformLocation = GLES20.glGetUniformLocation(m, "sTexture");
        GLES20.glUseProgram(m);
        GLES20.glUniform1i(glGetUniformLocation, 0);
    }

    public static jf0 a(int i, byte[] bArr) {
        yp5 yp5Var = new yp5();
        yp5Var.a = bArr;
        yp5Var.b = Math.min(i, bArr.length);
        if (yp5Var.b() != -1590787827) {
            return null;
        }
        yp5Var.c();
        yp5Var.b();
        int b = yp5Var.b();
        if (yp5Var.d || b <= 0) {
            return null;
        }
        int b2 = yp5Var.b();
        yp5Var.c();
        int b3 = yp5Var.b();
        yp5Var.b();
        if (yp5Var.d || b2 < 0) {
            return null;
        }
        long j = yp5Var.c + b2;
        if (j > i) {
            return null;
        }
        int i2 = (int) j;
        return new jf0(b3, i2, i - i2);
    }

    public final void b() {
        GLES20.glDeleteProgram(this.a);
        GLES20.glDeleteShader(this.b);
        GLES20.glDeleteShader(this.c);
    }

    public /* synthetic */ jf0(int i, int i2, int i3) {
        this.a = i;
        this.b = i2;
        this.c = i3;
    }

    public jf0() {
        this.a = 0;
        this.b = 0;
        this.c = 0;
    }
}
