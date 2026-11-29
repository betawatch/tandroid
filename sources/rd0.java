// default package

import android.opengl.GLES20;

/* compiled from: r8-map-id-1a46b3521d5945a76d6bd68a79ea490c1b2e54e2d391f8a8f1987de479b3e479 */
/* loaded from: classes.dex */
public class rd0 {
    public int a;
    public int b;
    public int c;

    public rd0(String str, String str2) {
        int l = br9.l(35633, str);
        this.b = l;
        int l2 = br9.l(35632, str2);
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
            okb.g(b10.i("Unable to link program: ", glGetProgramInfoLog));
            throw null;
        }
        this.a = glCreateProgram;
        int glGetUniformLocation = GLES20.glGetUniformLocation(glCreateProgram, "sTexture");
        GLES20.glUseProgram(glCreateProgram);
        GLES20.glUniform1i(glGetUniformLocation, 0);
    }

    public static rd0 a(int i, byte[] bArr) {
        rf5 rf5Var = new rf5();
        rf5Var.a = bArr;
        rf5Var.b = Math.min(i, bArr.length);
        if (rf5Var.b() != -1590787827) {
            return null;
        }
        rf5Var.c();
        rf5Var.b();
        int b = rf5Var.b();
        if (rf5Var.d || b <= 0) {
            return null;
        }
        int b2 = rf5Var.b();
        rf5Var.c();
        int b3 = rf5Var.b();
        rf5Var.b();
        if (rf5Var.d || b2 < 0) {
            return null;
        }
        long j = rf5Var.c + b2;
        if (j > i) {
            return null;
        }
        int i2 = (int) j;
        return new rd0(b3, i2, i - i2);
    }

    public final void b() {
        GLES20.glDeleteProgram(this.a);
        GLES20.glDeleteShader(this.b);
        GLES20.glDeleteShader(this.c);
    }

    public /* synthetic */ rd0(int i, int i2, int i3) {
        this.a = i;
        this.b = i2;
        this.c = i3;
    }

    public rd0() {
        this.a = 0;
        this.b = 0;
        this.c = 0;
    }
}
