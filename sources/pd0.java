// default package

import android.opengl.GLES20;

/* compiled from: r8-map-id-e84016baf83ee6cb55ff22501fdcc2c2e94f3fd00bd2ab1c2437e097524e6461 */
/* loaded from: classes.dex */
public class pd0 {
    public int a;
    public int b;
    public int c;

    public pd0(String str, String str2) {
        int l = yu9.l(35633, str);
        this.b = l;
        int l2 = yu9.l(35632, str2);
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
            xob.c(a10.i("Unable to link program: ", glGetProgramInfoLog));
            throw null;
        }
        this.a = glCreateProgram;
        int glGetUniformLocation = GLES20.glGetUniformLocation(glCreateProgram, "sTexture");
        GLES20.glUseProgram(glCreateProgram);
        GLES20.glUniform1i(glGetUniformLocation, 0);
    }

    public static pd0 a(int i, byte[] bArr) {
        bi5 bi5Var = new bi5();
        bi5Var.a = bArr;
        bi5Var.b = Math.min(i, bArr.length);
        if (bi5Var.b() != -1590787827) {
            return null;
        }
        bi5Var.c();
        bi5Var.b();
        int b = bi5Var.b();
        if (bi5Var.d || b <= 0) {
            return null;
        }
        int b2 = bi5Var.b();
        bi5Var.c();
        int b3 = bi5Var.b();
        bi5Var.b();
        if (bi5Var.d || b2 < 0) {
            return null;
        }
        long j = bi5Var.c + b2;
        if (j > i) {
            return null;
        }
        int i2 = (int) j;
        return new pd0(b3, i2, i - i2);
    }

    public final void b() {
        GLES20.glDeleteProgram(this.a);
        GLES20.glDeleteShader(this.b);
        GLES20.glDeleteShader(this.c);
    }

    public /* synthetic */ pd0(int i, int i2, int i3) {
        this.a = i;
        this.b = i2;
        this.c = i3;
    }

    public pd0() {
        this.a = 0;
        this.b = 0;
        this.c = 0;
    }
}
