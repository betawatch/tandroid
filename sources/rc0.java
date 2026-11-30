// default package

import android.opengl.GLES20;

/* compiled from: r8-map-id-3add1f9a697af1b90a51a104c1d33d7a17d78b4e6d0fbd30b77c0ba26513afc3 */
/* loaded from: classes.dex */
public class rc0 {
    public int a;
    public int b;
    public int c;

    public rc0(String str, String str2) {
        int l = zr9.l(35633, str);
        this.b = l;
        int l2 = zr9.l(35632, str2);
        this.c = l2;
        int glCreateProgram = GLES20.glCreateProgram();
        GLES20.glAttachShader(glCreateProgram, l);
        GLES20.glAttachShader(glCreateProgram, l2);
        GLES20.glBindAttribLocation(glCreateProgram, 0, "aPosition");
        GLES20.glBindAttribLocation(glCreateProgram, 1, "aTextureCoord");
        GLES20.glLinkProgram(glCreateProgram);
        int[] iArr = new int[1];
        GLES20.glGetProgramiv(glCreateProgram, 35714, iArr, 0);
        if (iArr[0] == 0) {
            String glGetProgramInfoLog = GLES20.glGetProgramInfoLog(glCreateProgram);
            GLES20.glDeleteProgram(glCreateProgram);
            llb.g(b00.i("Unable to link program: ", glGetProgramInfoLog));
            throw null;
        }
        this.a = glCreateProgram;
        int glGetUniformLocation = GLES20.glGetUniformLocation(glCreateProgram, "sTexture");
        GLES20.glUseProgram(glCreateProgram);
        GLES20.glUniform1i(glGetUniformLocation, 0);
    }

    public static rc0 a(int i, byte[] bArr) {
        ag5 ag5Var = new ag5();
        ag5Var.a = bArr;
        ag5Var.b = Math.min(i, bArr.length);
        if (ag5Var.b() != -1590787827) {
            return null;
        }
        ag5Var.c();
        ag5Var.b();
        int b = ag5Var.b();
        if (ag5Var.d || b <= 0) {
            return null;
        }
        int b2 = ag5Var.b();
        ag5Var.c();
        int b3 = ag5Var.b();
        ag5Var.b();
        if (ag5Var.d || b2 < 0) {
            return null;
        }
        long j = ag5Var.c + b2;
        if (j > i) {
            return null;
        }
        int i2 = (int) j;
        return new rc0(b3, i2, i - i2);
    }

    public final void b() {
        GLES20.glDeleteProgram(this.a);
        GLES20.glDeleteShader(this.b);
        GLES20.glDeleteShader(this.c);
    }

    public /* synthetic */ rc0(int i, int i2, int i3) {
        this.a = i;
        this.b = i2;
        this.c = i3;
    }

    public rc0() {
        this.a = 0;
        this.b = 0;
        this.c = 0;
    }
}
