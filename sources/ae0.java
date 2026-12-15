// default package

import android.opengl.GLES20;

/* compiled from: r8-map-id-d9ebcb8261b4a1256e075ff356d25e51d1a67e83051ea42107e7b41ea7c633d4 */
/* loaded from: classes.dex */
public class ae0 {
    public int a;
    public int b;
    public int c;

    public ae0(String str, String str2) {
        int l = fx9.l(35633, str);
        this.b = l;
        int l2 = fx9.l(35632, str2);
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
            prb.b(o40.j("Unable to link program: ", glGetProgramInfoLog));
            throw null;
        }
        this.a = glCreateProgram;
        int glGetUniformLocation = GLES20.glGetUniformLocation(glCreateProgram, "sTexture");
        GLES20.glUseProgram(glCreateProgram);
        GLES20.glUniform1i(glGetUniformLocation, 0);
    }

    public static ae0 a(int i, byte[] bArr) {
        hk5 hk5Var = new hk5();
        hk5Var.a = bArr;
        hk5Var.b = Math.min(i, bArr.length);
        if (hk5Var.b() != -1590787827) {
            return null;
        }
        hk5Var.c();
        hk5Var.b();
        int b = hk5Var.b();
        if (hk5Var.d || b <= 0) {
            return null;
        }
        int b2 = hk5Var.b();
        hk5Var.c();
        int b3 = hk5Var.b();
        hk5Var.b();
        if (hk5Var.d || b2 < 0) {
            return null;
        }
        long j = hk5Var.c + b2;
        if (j > i) {
            return null;
        }
        int i2 = (int) j;
        return new ae0(b3, i2, i - i2);
    }

    public final void b() {
        GLES20.glDeleteProgram(this.a);
        GLES20.glDeleteShader(this.b);
        GLES20.glDeleteShader(this.c);
    }

    public /* synthetic */ ae0(int i, int i2, int i3) {
        this.a = i;
        this.b = i2;
        this.c = i3;
    }

    public ae0() {
        this.a = 0;
        this.b = 0;
        this.c = 0;
    }
}
