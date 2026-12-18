// default package

import android.opengl.GLES20;

/* compiled from: r8-map-id-0fa3f9ba74c9093ab231540653aba3c6426b165421133f82afcc28c1ac56dfa3 */
/* loaded from: classes.dex */
public class le0 {
    public int a;
    public int b;
    public int c;

    public le0(String str, String str2) {
        int n = p4a.n(35633, str);
        this.b = n;
        int n2 = p4a.n(35632, str2);
        this.c = n2;
        int m = p4a.m(n, n2);
        this.a = m;
        int glGetUniformLocation = GLES20.glGetUniformLocation(m, "sTexture");
        GLES20.glUseProgram(m);
        GLES20.glUniform1i(glGetUniformLocation, 0);
    }

    public static le0 a(int i, byte[] bArr) {
        cp5 cp5Var = new cp5();
        cp5Var.a = bArr;
        cp5Var.b = Math.min(i, bArr.length);
        if (cp5Var.b() != -1590787827) {
            return null;
        }
        cp5Var.c();
        cp5Var.b();
        int b = cp5Var.b();
        if (cp5Var.d || b <= 0) {
            return null;
        }
        int b2 = cp5Var.b();
        cp5Var.c();
        int b3 = cp5Var.b();
        cp5Var.b();
        if (cp5Var.d || b2 < 0) {
            return null;
        }
        long j = cp5Var.c + b2;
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
