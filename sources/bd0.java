// default package

import android.opengl.GLES20;

/* compiled from: r8-map-id-f62e236920763c998eb624a0ee24bec0d616b5d14d253ce5ce80e1d3a8d76c43 */
/* loaded from: classes.dex */
public class bd0 {
    public int a;
    public int b;
    public int c;

    public bd0(String str, String str2) {
        int l = dt9.l(35633, str);
        this.b = l;
        int l2 = dt9.l(35632, str2);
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
            rmb.g(m00.i("Unable to link program: ", glGetProgramInfoLog));
            throw null;
        }
        this.a = glCreateProgram;
        int glGetUniformLocation = GLES20.glGetUniformLocation(glCreateProgram, "sTexture");
        GLES20.glUseProgram(glCreateProgram);
        GLES20.glUniform1i(glGetUniformLocation, 0);
    }

    public static bd0 a(int i, byte[] bArr) {
        xg5 xg5Var = new xg5();
        xg5Var.a = bArr;
        xg5Var.b = Math.min(i, bArr.length);
        if (xg5Var.b() != -1590787827) {
            return null;
        }
        xg5Var.c();
        xg5Var.b();
        int b = xg5Var.b();
        if (xg5Var.d || b <= 0) {
            return null;
        }
        int b2 = xg5Var.b();
        xg5Var.c();
        int b3 = xg5Var.b();
        xg5Var.b();
        if (xg5Var.d || b2 < 0) {
            return null;
        }
        long j = xg5Var.c + b2;
        if (j > i) {
            return null;
        }
        int i2 = (int) j;
        return new bd0(b3, i2, i - i2);
    }

    public final void b() {
        GLES20.glDeleteProgram(this.a);
        GLES20.glDeleteShader(this.b);
        GLES20.glDeleteShader(this.c);
    }

    public /* synthetic */ bd0(int i, int i2, int i3) {
        this.a = i;
        this.b = i2;
        this.c = i3;
    }

    public bd0() {
        this.a = 0;
        this.b = 0;
        this.c = 0;
    }
}
