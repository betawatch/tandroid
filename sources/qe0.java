// default package

import android.opengl.GLES20;

/* compiled from: r8-map-id-8a87bc017eeed04af95ad51efb3f0d66cc2f812b0060092cdc6c3379da2ffb56 */
/* loaded from: classes.dex */
public class qe0 {
    public int a;
    public int b;
    public int c;

    public qe0(String str, String str2) {
        int n = nw9.n(35633, str);
        this.b = n;
        int n2 = nw9.n(35632, str2);
        this.c = n2;
        int m = nw9.m(n, n2);
        this.a = m;
        int glGetUniformLocation = GLES20.glGetUniformLocation(m, "sTexture");
        GLES20.glUseProgram(m);
        GLES20.glUniform1i(glGetUniformLocation, 0);
    }

    public static qe0 a(int i, byte[] bArr) {
        mk5 mk5Var = new mk5();
        mk5Var.a = bArr;
        mk5Var.b = Math.min(i, bArr.length);
        if (mk5Var.b() != -1590787827) {
            return null;
        }
        mk5Var.c();
        mk5Var.b();
        int b = mk5Var.b();
        if (mk5Var.d || b <= 0) {
            return null;
        }
        int b2 = mk5Var.b();
        mk5Var.c();
        int b3 = mk5Var.b();
        mk5Var.b();
        if (mk5Var.d || b2 < 0) {
            return null;
        }
        long j = mk5Var.c + b2;
        if (j > i) {
            return null;
        }
        int i2 = (int) j;
        return new qe0(b3, i2, i - i2);
    }

    public final void b() {
        GLES20.glDeleteProgram(this.a);
        GLES20.glDeleteShader(this.b);
        GLES20.glDeleteShader(this.c);
    }

    public /* synthetic */ qe0(int i, int i2, int i3) {
        this.a = i;
        this.b = i2;
        this.c = i3;
    }

    public qe0() {
        this.a = 0;
        this.b = 0;
        this.c = 0;
    }
}
