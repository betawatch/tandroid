// default package

import android.opengl.GLES20;

/* compiled from: r8-map-id-95adefebf0e7cafb5e06a9f2fc60f8b44e360f7f761004b2176a9636622390f5 */
/* loaded from: classes.dex */
public class rc0 {
    public int a;
    public int b;
    public int c;

    public rc0(String str, String str2) {
        int l = rq9.l(35633, str);
        this.b = l;
        int l2 = rq9.l(35632, str2);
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
            wtb.i(b00.i("Unable to link program: ", glGetProgramInfoLog));
            throw null;
        }
        this.a = glCreateProgram;
        int glGetUniformLocation = GLES20.glGetUniformLocation(glCreateProgram, "sTexture");
        GLES20.glUseProgram(glCreateProgram);
        GLES20.glUniform1i(glGetUniformLocation, 0);
    }

    public static rc0 a(int i, byte[] bArr) {
        we5 we5Var = new we5();
        we5Var.a = bArr;
        we5Var.b = Math.min(i, bArr.length);
        if (we5Var.b() != -1590787827) {
            return null;
        }
        we5Var.c();
        we5Var.b();
        int b = we5Var.b();
        if (we5Var.d || b <= 0) {
            return null;
        }
        int b2 = we5Var.b();
        we5Var.c();
        int b3 = we5Var.b();
        we5Var.b();
        if (we5Var.d || b2 < 0) {
            return null;
        }
        long j = we5Var.c + b2;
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
