// default package

import android.opengl.GLES20;

/* compiled from: r8-map-id-5de51eeb0a9f20d882ec678c342273d82081a8075cb4f410cfa24668f2c1617a */
/* loaded from: classes.dex */
public class ud0 {
    public int a;
    public int b;
    public int c;

    public ud0(String str, String str2) {
        int l = jv9.l(35633, str);
        this.b = l;
        int l2 = jv9.l(35632, str2);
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
            fpb.c(f10.i("Unable to link program: ", glGetProgramInfoLog));
            throw null;
        }
        this.a = glCreateProgram;
        int glGetUniformLocation = GLES20.glGetUniformLocation(glCreateProgram, "sTexture");
        GLES20.glUseProgram(glCreateProgram);
        GLES20.glUniform1i(glGetUniformLocation, 0);
    }

    public static ud0 a(int i, byte[] bArr) {
        hi5 hi5Var = new hi5();
        hi5Var.a = bArr;
        hi5Var.b = Math.min(i, bArr.length);
        if (hi5Var.b() != -1590787827) {
            return null;
        }
        hi5Var.c();
        hi5Var.b();
        int b = hi5Var.b();
        if (hi5Var.d || b <= 0) {
            return null;
        }
        int b2 = hi5Var.b();
        hi5Var.c();
        int b3 = hi5Var.b();
        hi5Var.b();
        if (hi5Var.d || b2 < 0) {
            return null;
        }
        long j = hi5Var.c + b2;
        if (j > i) {
            return null;
        }
        int i2 = (int) j;
        return new ud0(b3, i2, i - i2);
    }

    public final void b() {
        GLES20.glDeleteProgram(this.a);
        GLES20.glDeleteShader(this.b);
        GLES20.glDeleteShader(this.c);
    }

    public /* synthetic */ ud0(int i, int i2, int i3) {
        this.a = i;
        this.b = i2;
        this.c = i3;
    }

    public ud0() {
        this.a = 0;
        this.b = 0;
        this.c = 0;
    }
}
