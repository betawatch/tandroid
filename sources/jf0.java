// default package

import android.opengl.GLES20;

/* compiled from: r8-map-id-f069c76efe6fa88067db90a5f5388ce5cb8efcf425d7f39e938c5ff8331bfc70 */
/* loaded from: classes.dex */
public class jf0 {
    public int a;
    public int b;
    public int c;

    public jf0(String str, String str2) {
        int n = v5a.n(35633, str);
        this.b = n;
        int n2 = v5a.n(35632, str2);
        this.c = n2;
        int m = v5a.m(n, n2);
        this.a = m;
        int glGetUniformLocation = GLES20.glGetUniformLocation(m, "sTexture");
        GLES20.glUseProgram(m);
        GLES20.glUniform1i(glGetUniformLocation, 0);
    }

    public static jf0 a(int i, byte[] bArr) {
        aq5 aq5Var = new aq5();
        aq5Var.a = bArr;
        aq5Var.b = Math.min(i, bArr.length);
        if (aq5Var.b() != -1590787827) {
            return null;
        }
        aq5Var.c();
        aq5Var.b();
        int b = aq5Var.b();
        if (aq5Var.d || b <= 0) {
            return null;
        }
        int b2 = aq5Var.b();
        aq5Var.c();
        int b3 = aq5Var.b();
        aq5Var.b();
        if (aq5Var.d || b2 < 0) {
            return null;
        }
        long j = aq5Var.c + b2;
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
