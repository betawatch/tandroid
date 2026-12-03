// default package

import android.opengl.GLES20;

/* compiled from: r8-map-id-ba393c585da00baac83b6d7f9ee8e5d62b3d2bde997b6b230f12026b1b5a583e */
/* loaded from: classes.dex */
public class od0 {
    public int a;
    public int b;
    public int c;

    public od0(String str, String str2) {
        int l = tt9.l(35633, str);
        this.b = l;
        int l2 = tt9.l(35632, str2);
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
            knb.g(z00.i("Unable to link program: ", glGetProgramInfoLog));
            throw null;
        }
        this.a = glCreateProgram;
        int glGetUniformLocation = GLES20.glGetUniformLocation(glCreateProgram, "sTexture");
        GLES20.glUseProgram(glCreateProgram);
        GLES20.glUniform1i(glGetUniformLocation, 0);
    }

    public static od0 a(int i, byte[] bArr) {
        sh5 sh5Var = new sh5();
        sh5Var.a = bArr;
        sh5Var.b = Math.min(i, bArr.length);
        if (sh5Var.b() != -1590787827) {
            return null;
        }
        sh5Var.c();
        sh5Var.b();
        int b = sh5Var.b();
        if (sh5Var.d || b <= 0) {
            return null;
        }
        int b2 = sh5Var.b();
        sh5Var.c();
        int b3 = sh5Var.b();
        sh5Var.b();
        if (sh5Var.d || b2 < 0) {
            return null;
        }
        long j = sh5Var.c + b2;
        if (j > i) {
            return null;
        }
        int i2 = (int) j;
        return new od0(b3, i2, i - i2);
    }

    public final void b() {
        GLES20.glDeleteProgram(this.a);
        GLES20.glDeleteShader(this.b);
        GLES20.glDeleteShader(this.c);
    }

    public /* synthetic */ od0(int i, int i2, int i3) {
        this.a = i;
        this.b = i2;
        this.c = i3;
    }

    public od0() {
        this.a = 0;
        this.b = 0;
        this.c = 0;
    }
}
