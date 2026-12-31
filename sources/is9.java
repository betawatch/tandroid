// default package

import android.graphics.Bitmap;
import android.graphics.BitmapFactory;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.opengl.GLES20;
import android.util.Size;
import java.io.IOException;
import java.io.InputStream;
import java.nio.Buffer;
import java.nio.ByteBuffer;
import java.nio.FloatBuffer;
import org.telegram.messenger.a;
import org.telegram.messenger.beta.R;
import org.telegram.tgnet.TLObject;
import org.telegram.ui.Components.RLottieNative;

/* compiled from: r8-map-id-bcf06262cfde7327881513c3839b00e8b54d10f5809a1186296eb4ff90dac55e */
/* loaded from: classes3.dex */
public final class is9 {
    public static im2 K;
    public static im2 L;
    public static final String M = l(1.75f, 4);
    public static final String N = l(4.0f, 9);
    public long D;
    public boolean E;
    public boolean F;
    public le0 H;
    public int I;
    public final short a;
    public final int b;
    public final short c;
    public final int d;
    public final int e;
    public Size f;
    public int g;
    public final boolean h;
    public final boolean i;
    public final es9 j;
    public final le0 k;
    public final gs9 l;
    public final fs9 m;
    public final hs9 n;
    public final es9 o;
    public final es9 p;
    public final le0 q;
    public final FloatBuffer r;
    public final FloatBuffer s;
    public FloatBuffer t;
    public FloatBuffer u;
    public int v;
    public final int[] x;
    public int y;
    public final int[] w = new int[10];
    public boolean z = false;
    public boolean A = true;
    public boolean B = false;
    public boolean C = true;
    public float G = -1.0f;
    public final ByteBuffer J = ByteBuffer.allocateDirect(TLObject.FLAG_12);

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:69:0x0270 A[Catch: all -> 0x039a, TRY_ENTER, TryCatch #4 {, blocks: (B:33:0x01c5, B:52:0x01df, B:54:0x0212, B:56:0x0228, B:66:0x025c, B:69:0x0270, B:70:0x028e, B:72:0x0294, B:74:0x02bf, B:79:0x02c6, B:80:0x037a, B:81:0x038a, B:91:0x026a, B:97:0x038c, B:98:0x038f, B:104:0x0390, B:105:0x0397, B:107:0x01ca, B:88:0x0267), top: B:31:0x01c3, inners: #5 }] */
    /* JADX WARN: Removed duplicated region for block: B:72:0x0294 A[Catch: all -> 0x039a, TryCatch #4 {, blocks: (B:33:0x01c5, B:52:0x01df, B:54:0x0212, B:56:0x0228, B:66:0x025c, B:69:0x0270, B:70:0x028e, B:72:0x0294, B:74:0x02bf, B:79:0x02c6, B:80:0x037a, B:81:0x038a, B:91:0x026a, B:97:0x038c, B:98:0x038f, B:104:0x0390, B:105:0x0397, B:107:0x01ca, B:88:0x0267), top: B:31:0x01c3, inners: #5 }] */
    /* JADX WARN: Removed duplicated region for block: B:80:0x037a A[Catch: all -> 0x039a, TRY_ENTER, TryCatch #4 {, blocks: (B:33:0x01c5, B:52:0x01df, B:54:0x0212, B:56:0x0228, B:66:0x025c, B:69:0x0270, B:70:0x028e, B:72:0x0294, B:74:0x02bf, B:79:0x02c6, B:80:0x037a, B:81:0x038a, B:91:0x026a, B:97:0x038c, B:98:0x038f, B:104:0x0390, B:105:0x0397, B:107:0x01ca, B:88:0x0267), top: B:31:0x01c3, inners: #5 }] */
    /* JADX WARN: Removed duplicated region for block: B:82:0x028c  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public is9(int i, int i2, Size size, int i3, boolean z) {
        fs9 fs9Var;
        float[] fArr;
        float[] fArr2;
        int i4;
        int i5;
        int i6;
        int i7;
        im2 im2Var;
        float[] fArr3;
        InputStream inputStream;
        boolean z2;
        Bitmap bitmap;
        Bitmap bitmap2;
        int[] iArr = new int[12];
        this.x = iArr;
        this.a = i;
        int max = Math.max(i, i2);
        this.b = max;
        this.c = max > 512 ? (short) 1024 : (short) 512;
        this.d = Math.max(1, i / 2);
        this.e = Math.max(1, Math.round((i * 9) / (((i * 4.0f) / 48.0f) * 1.15f)));
        this.f = size;
        this.g = i3;
        this.h = z;
        String glGetString = GLES20.glGetString(7939);
        boolean z3 = glGetString != null && glGetString.contains("GL_EXT_shader_texture_lod");
        this.i = z3;
        this.j = new es9("#extension GL_OES_EGL_image_external : require\nprecision mediump float;\nvarying vec2 vTextureCoord;\nuniform samplerExternalOES sTexture;\nvoid main() {\n    gl_FragColor = texture2D(sTexture, vTextureCoord);\n}\n", (byte) 0);
        this.k = new le0("attribute vec4 aPosition;\nattribute vec4 aTextureCoord;\nvarying vec2 vTextureCoord;\nvoid main() {\n    gl_Position = aPosition;\n    vTextureCoord = aTextureCoord.xy;\n}\n", "precision mediump float;\nvarying vec2 vTextureCoord;\nuniform sampler2D sTexture;\nvoid main() {\n    gl_FragColor = texture2D(sTexture, vTextureCoord);\n}\n");
        this.l = z ? new gs9() : null;
        if (z) {
            fs9Var = new fs9("#extension GL_OES_EGL_image_external : require\nprecision mediump float;\nvarying vec2 vTextureCoord;\nvarying vec2 vScreenTextureCoord;\nuniform samplerExternalOES sTexture;\nuniform sampler2D bTexture;\nuniform sampler2D mTexture;\nvoid main() {\n    vec3 sharp = texture2D(sTexture, vTextureCoord).rgb;\n    vec3 blurred = texture2D(bTexture, vScreenTextureCoord).rgb * 0.25;\n    float mask = texture2D(mTexture, vScreenTextureCoord).a;\n    gl_FragColor = vec4(mix(blurred, sharp, mask), 1.0);\n}\n", (byte) 0);
            int glGetUniformLocation = GLES20.glGetUniformLocation(fs9Var.a, "bTexture");
            int glGetUniformLocation2 = GLES20.glGetUniformLocation(fs9Var.a, "mTexture");
            GLES20.glUseProgram(fs9Var.a);
            GLES20.glUniform1i(glGetUniformLocation, 1);
            GLES20.glUniform1i(glGetUniformLocation2, 2);
        } else {
            fs9Var = null;
        }
        this.m = fs9Var;
        this.n = new hs9(z, z3);
        this.o = new es9();
        this.p = new es9(N, (byte) 1);
        this.q = z ? new le0("attribute vec4 aPosition;\nattribute vec4 aTextureCoord;\nvarying vec2 vTextureCoord;\nvoid main() {\n    gl_Position = aPosition;\n    vTextureCoord = aTextureCoord.xy;\n}\n", "precision mediump float;\nvarying vec2 vTextureCoord;\nuniform sampler2D sTexture;\nvoid main() {\n    gl_FragColor = vec4(1.0, 1.0, 1.0, texture2D(sTexture, vTextureCoord).a);\n}\n") : null;
        float[] fArr4 = new float[656];
        fArr4[0] = 0.0f;
        fArr4[1] = 0.0f;
        fArr4[2] = 1.0f;
        fArr4[3] = 0.0f;
        fArr4[4] = 0.0f;
        fArr4[5] = 1.0f;
        fArr4[6] = 1.0f;
        fArr4[7] = 1.0f;
        float[] fArr5 = new float[48];
        fArr5[0] = -1.0f;
        fArr5[1] = -1.0f;
        fArr5[2] = 0.0f;
        fArr5[3] = 1.0f;
        fArr5[4] = -1.0f;
        fArr5[5] = 0.0f;
        fArr5[6] = -1.0f;
        fArr5[7] = 1.0f;
        fArr5[8] = 0.0f;
        fArr5[9] = 1.0f;
        fArr5[10] = 1.0f;
        fArr5[11] = 0.0f;
        C();
        GLES20.glGenTextures(12, iArr, 0);
        if (z) {
            k(0, 48, 48);
            k(1, 48, 48);
            h(2);
            ByteBuffer allocateDirect = ByteBuffer.allocateDirect(i * i);
            float f = i * 0.5f;
            float f2 = 2.0f;
            float f3 = f + 2.0f;
            int i8 = 0;
            while (i8 < i) {
                float f4 = f2;
                float f5 = (i8 + 0.5f) - f;
                int i9 = 0;
                while (i9 < i) {
                    float f6 = (i9 + 0.5f) - f;
                    allocateDirect.put((byte) Math.round(Math.max(0.0f, Math.min(1.0f, (f3 + 0.5f) - ((float) Math.sqrt((f5 * f5) + (f6 * f6))))) * 255.0f));
                    i9++;
                    fArr5 = fArr5;
                }
                i8++;
                f2 = f4;
            }
            float[] fArr6 = fArr5;
            float f7 = f2;
            allocateDirect.position(0);
            GLES20.glPixelStorei(3317, 1);
            short s = this.a;
            GLES20.glTexImage2D(3553, 0, 6406, s, s, 0, 6406, 5121, allocateDirect);
            GLES20.glPixelStorei(3317, 4);
            h(3);
            short s2 = this.a;
            synchronized (is9.class) {
                im2Var = s2 == 360 ? K : s2 == 480 ? L : null;
                if (im2Var != null) {
                    fArr3 = fArr4;
                } else {
                    float f8 = s2;
                    int round = Math.round((372.0f * f8) / 1536.0f);
                    int round2 = Math.round(0.2f * f8);
                    int round3 = round2 - (Math.round((f8 * 28.0f) / 1536.0f) << 1);
                    int i10 = round3 << 2;
                    int max2 = Math.max(round3 << 3, round);
                    int i11 = i10 + round;
                    RLottieNative b = RLottieNative.b(pm.z2(null, R.raw.plane_logo_plain), null, null, null);
                    if (b == null) {
                        throw new IllegalStateException("Unable to load watermark animation");
                    }
                    Bitmap createBitmap = Bitmap.createBitmap(round2, round2, Bitmap.Config.ARGB_8888);
                    Bitmap createBitmap2 = Bitmap.createBitmap(max2, i11, Bitmap.Config.ALPHA_8);
                    Canvas canvas = new Canvas(createBitmap2);
                    int i12 = 0;
                    for (int i13 = 27; i12 < i13; i13 = 27) {
                        b.c(i12 << 1, createBitmap, true);
                        float[] fArr7 = fArr4;
                        canvas.drawBitmap(createBitmap, ((i12 % 8) * round3) - r0, ((i12 / 8) * round3) - r0, (Paint) null);
                        i12++;
                        fArr4 = fArr7;
                    }
                    fArr3 = fArr4;
                    try {
                        inputStream = a.b.getResources().openRawResource(R.raw.round_blur_overlay_text);
                        try {
                            bitmap = BitmapFactory.decodeStream(inputStream);
                            try {
                                inputStream.close();
                            } catch (IOException unused) {
                            }
                            z2 = true;
                        } catch (Throwable th) {
                            th = th;
                            z2 = true;
                            try {
                                qe4.g(th, true);
                                bitmap = null;
                                if (bitmap == null) {
                                }
                                if (createBitmap2.getRowBytes() == max2) {
                                }
                            } finally {
                                try {
                                    inputStream.close();
                                } catch (IOException unused2) {
                                }
                            }
                        }
                    } catch (Throwable th2) {
                        th = th2;
                        inputStream = null;
                    }
                    if (bitmap == null) {
                        Bitmap createScaledBitmap = Bitmap.createScaledBitmap(bitmap, round, round, z2);
                        Bitmap extractAlpha = createScaledBitmap.extractAlpha();
                        bitmap2 = createBitmap;
                        canvas.drawBitmap(extractAlpha, 0.0f, i10, (Paint) null);
                        extractAlpha.recycle();
                        createScaledBitmap.recycle();
                        bitmap.recycle();
                    } else {
                        bitmap2 = createBitmap;
                    }
                    if (createBitmap2.getRowBytes() == max2) {
                        createBitmap2.recycle();
                        bitmap2.recycle();
                        b.d();
                        throw new IllegalStateException("Unexpected watermark atlas stride");
                    }
                    ByteBuffer allocateDirect2 = ByteBuffer.allocateDirect(max2 * i11);
                    createBitmap2.copyPixelsToBuffer(allocateDirect2);
                    allocateDirect2.position(0);
                    im2 im2Var2 = new im2();
                    im2Var2.a = max2;
                    im2Var2.b = i11;
                    im2Var2.c = round;
                    im2Var2.d = round3;
                    im2Var2.f = i10;
                    im2Var2.e = allocateDirect2;
                    createBitmap2.recycle();
                    bitmap2.recycle();
                    b.d();
                    if (s2 == 360) {
                        K = im2Var2;
                    } else if (s2 == 480) {
                        L = im2Var2;
                    }
                    im2Var = im2Var2;
                }
            }
            for (int i14 = 0; i14 < 27; i14++) {
                int i15 = i14 % 8;
                int i16 = i14 / 8;
                int i17 = i14 * 24;
                float[] fArr8 = fArr3;
                y(0.0f, im2Var.f / im2Var.b, im2Var.c / im2Var.a, 1.0f, i17 + 8, fArr8);
                int i18 = i17 + 20;
                int i19 = im2Var.d;
                float f9 = im2Var.a;
                float f10 = im2Var.b;
                y((i19 * i15) / f9, (i19 * i16) / f10, ((i15 + 1) * i19) / f9, ((i16 + 1) * i19) / f10, i18, fArr8);
            }
            fArr2 = fArr3;
            i4 = 3;
            i5 = 4;
            float f11 = (im2Var.c / this.a) * f7;
            fArr = fArr6;
            z(fArr, 12, 1.0f - f11, 1.0f, f11 - 1.0f);
            float B = c50.B(im2Var.d, this.a, f7, -1.0f);
            z(fArr, 30, -1.0f, B, B);
            ByteBuffer duplicate = ((ByteBuffer) im2Var.e).duplicate();
            duplicate.position(0);
            GLES20.glPixelStorei(3317, 1);
            GLES20.glTexImage2D(3553, 0, 6406, im2Var.a, im2Var.b, 0, 6406, 5121, duplicate);
            GLES20.glPixelStorei(3317, 4);
            k(8, 48, 48);
        } else {
            fArr = fArr5;
            fArr2 = fArr4;
            i4 = 3;
            i5 = 4;
        }
        int i20 = this.b;
        k(i5, i20, i20);
        short s3 = this.c;
        k(5, s3, s3);
        int i21 = this.b;
        k(6, i21, i21);
        int i22 = this.d;
        k(7, i22, i22);
        int i23 = this.d;
        k(9, i23, i23);
        int i24 = this.e;
        k(10, i24, i24);
        int i25 = this.e;
        k(11, i25, i25);
        GLES20.glBindTexture(3553, 0);
        int[] iArr2 = this.w;
        GLES20.glGenFramebuffers(iArr2.length, iArr2, 0);
        if (z) {
            a(0, 0);
            a(1, 1);
            i6 = 6;
            i7 = 8;
            a(6, 8);
        } else {
            i6 = 6;
            i7 = 8;
        }
        a(2, i5);
        a(i4, 5);
        a(i5, i6);
        a(5, 7);
        a(7, 9);
        a(i7, 10);
        a(9, 11);
        GLES20.glBindFramebuffer(36160, 0);
        this.r = i(fArr);
        this.s = i(fArr2);
        GLES20.glEnableVertexAttribArray(0);
        GLES20.glEnableVertexAttribArray(1);
    }

    public static void A(float[] fArr, int i, float f, float f2) {
        fArr[i] = f;
        fArr[i + 1] = f2;
        fArr[i + 2] = 0.0f;
    }

    public static boolean B(float[] fArr) {
        return Math.abs(fArr[1]) > Math.abs(fArr[0]);
    }

    public static void c(int i) {
        GLES20.glActiveTexture(33984);
        GLES20.glBindTexture(36197, i);
    }

    public static FloatBuffer i(float[] fArr) {
        FloatBuffer m = c50.m(ByteBuffer.allocateDirect(fArr.length << 2));
        m.put(fArr).position(0);
        return m;
    }

    public static FloatBuffer j(Size size, int i, boolean z, int i2) {
        int width;
        int height;
        int min = Math.min(i, Math.min(size.getWidth(), size.getHeight()));
        if (z) {
            width = size.getHeight();
            height = size.getWidth();
        } else {
            width = size.getWidth();
            height = size.getHeight();
        }
        float f = min;
        float f2 = f / (width * 2.0f);
        float f3 = f / (height * 2.0f);
        float[] fArr = {-1.0f, -1.0f, 1.0f, -1.0f, -1.0f, 1.0f, 1.0f, 1.0f};
        float[] fArr2 = new float[8];
        for (int i3 = 0; i3 < 4; i3++) {
            int i4 = i3 << 1;
            float f4 = fArr[i4];
            int i5 = i4 + 1;
            float f5 = fArr[i5];
            if (i2 != 90) {
                if (i2 == 180) {
                    f4 = -f4;
                    f5 = -f5;
                } else if (i2 == 270) {
                    f5 = -f5;
                }
                fArr2[i4] = (f4 * f2) + 0.5f;
                fArr2[i5] = (f5 * f3) + 0.5f;
            } else {
                f4 = -f4;
            }
            float f6 = f5;
            f5 = f4;
            f4 = f6;
            fArr2[i4] = (f4 * f2) + 0.5f;
            fArr2[i5] = (f5 * f3) + 0.5f;
        }
        return i(fArr2);
    }

    public static String l(float f, int i) {
        double d;
        int i2 = -i;
        double d2 = 0.0d;
        while (true) {
            d = 2.0d;
            if (i2 > i) {
                break;
            }
            double d3 = f;
            d2 += Math.exp((-(i2 * i2)) / ((2.0d * d3) * d3));
            i2++;
        }
        StringBuilder sb = new StringBuilder(TLObject.FLAG_12);
        sb.append("precision mediump float;\nvarying vec2 vTextureCoord;\nuniform sampler2D sTexture;\nuniform vec2 texOffset;\nvoid main() {\n    vec3 color = texture2D(sTexture, vTextureCoord).rgb * ");
        sb.append(Float.toString((float) (1.0d / d2)));
        sb.append(";\n");
        int i3 = 1;
        while (i3 <= i) {
            double d4 = f;
            double d5 = d4 * d * d4;
            float exp = (float) (Math.exp((-(i3 * i3)) / d5) / d2);
            int i4 = i3 + 1;
            float exp2 = i4 <= i ? (float) (Math.exp((-(i4 * i4)) / d5) / d2) : 0.0f;
            float f2 = exp + exp2;
            float A = exp2 == 0.0f ? i3 : c50.A(i4, exp2, i3 * exp, f2);
            sb.append("    color += (texture2D(sTexture, vTextureCoord + texOffset * ");
            sb.append(Float.toString(A));
            sb.append(").rgb + texture2D(sTexture, vTextureCoord - texOffset * ");
            sb.append(Float.toString(A));
            sb.append(").rgb) * ");
            sb.append(Float.toString(f2));
            sb.append(";\n");
            i3 += 2;
            d = 2.0d;
        }
        sb.append("    gl_FragColor = vec4(color, 1.0);\n}\n");
        return sb.toString();
    }

    public static int m(int i, int i2) {
        int glCreateProgram = GLES20.glCreateProgram();
        GLES20.glAttachShader(glCreateProgram, i);
        GLES20.glAttachShader(glCreateProgram, i2);
        GLES20.glBindAttribLocation(glCreateProgram, 0, "aPosition");
        GLES20.glBindAttribLocation(glCreateProgram, 1, "aTextureCoord");
        GLES20.glLinkProgram(glCreateProgram);
        int[] iArr = new int[1];
        GLES20.glGetProgramiv(glCreateProgram, 35714, iArr, 0);
        if (iArr[0] != 0) {
            return glCreateProgram;
        }
        String glGetProgramInfoLog = GLES20.glGetProgramInfoLog(glCreateProgram);
        GLES20.glDeleteProgram(glCreateProgram);
        une.b(c50.i("Unable to link program: ", glGetProgramInfoLog));
        return 0;
    }

    public static int n(int i, String str) {
        int glCreateShader = GLES20.glCreateShader(i);
        GLES20.glShaderSource(glCreateShader, str);
        GLES20.glCompileShader(glCreateShader);
        int[] iArr = new int[1];
        GLES20.glGetShaderiv(glCreateShader, 35713, iArr, 0);
        if (iArr[0] != 0) {
            return glCreateShader;
        }
        String glGetShaderInfoLog = GLES20.glGetShaderInfoLog(glCreateShader);
        GLES20.glDeleteShader(glCreateShader);
        une.b(c50.i("Unable to compile shader: ", glGetShaderInfoLog));
        return 0;
    }

    public static void y(float f, float f2, float f3, float f4, int i, float[] fArr) {
        fArr[i] = f;
        fArr[i + 1] = f4;
        fArr[i + 2] = f3;
        fArr[i + 3] = f4;
        fArr[i + 4] = f;
        fArr[i + 5] = f2;
        fArr[i + 6] = f;
        fArr[i + 7] = f2;
        fArr[i + 8] = f3;
        fArr[i + 9] = f4;
        fArr[i + 10] = f3;
        fArr[i + 11] = f2;
    }

    public static void z(float[] fArr, int i, float f, float f2, float f3) {
        A(fArr, i, f, -1.0f);
        A(fArr, i + 3, f2, -1.0f);
        A(fArr, i + 6, f, f3);
        A(fArr, i + 9, f, f3);
        A(fArr, i + 12, f2, -1.0f);
        A(fArr, i + 15, f2, f3);
    }

    public final void C() {
        this.t = j(this.f, this.g, false, this.v);
        this.u = j(this.f, this.g, true, this.v);
    }

    public final void D(Size size, int i) {
        this.f = size;
        this.g = i;
        C();
        this.E = false;
        this.D = 0L;
    }

    public final void a(int i, int i2) {
        GLES20.glBindFramebuffer(36160, this.w[i]);
        GLES20.glFramebufferTexture2D(36160, 36064, 3553, this.x[i2], 0);
        int glCheckFramebufferStatus = GLES20.glCheckFramebufferStatus(36160);
        if (glCheckFramebufferStatus != 36053) {
            c85.p(Integer.toHexString(glCheckFramebufferStatus), "Incomplete framebuffer: 0x");
        } else {
            GLES20.glClearColor(0.0f, 0.0f, 0.0f, 1.0f);
            GLES20.glClear(TLObject.FLAG_14);
        }
    }

    public final void b(es9 es9Var, float[] fArr) {
        GLES20.glUseProgram(es9Var.a);
        this.r.position(0);
        GLES20.glVertexAttribPointer(0, 3, 5126, false, 12, (Buffer) this.r);
        FloatBuffer floatBuffer = B(fArr) ? this.u : this.t;
        floatBuffer.position(0);
        GLES20.glVertexAttribPointer(1, 2, 5126, false, 8, (Buffer) floatBuffer);
        GLES20.glUniformMatrix4fv(es9Var.d, 1, false, fArr, 0);
    }

    public final void d(le0 le0Var, int i, int i2) {
        GLES20.glUseProgram(le0Var.a);
        this.r.position(i2);
        GLES20.glVertexAttribPointer(0, 3, 5126, false, 12, (Buffer) this.r);
        this.s.position(i);
        GLES20.glVertexAttribPointer(1, 2, 5126, false, 8, (Buffer) this.s);
    }

    public final void e(int i, int i2) {
        GLES20.glActiveTexture(i + 33984);
        GLES20.glBindTexture(3553, this.x[i2]);
    }

    public final void f(float[] fArr, int i, boolean z) {
        GLES20.glDisable(3042);
        if (z) {
            int i2 = this.b;
            s(i, fArr, 4, i2, i2);
            return;
        }
        int[] iArr = this.x;
        GLES20.glBindTexture(3553, iArr[5]);
        GLES20.glTexParameteri(3553, 10241, 9729);
        int i3 = this.b;
        s(i, fArr, 2, i3, i3);
        GLES20.glBindFramebuffer(36160, this.w[3]);
        short s = this.c;
        GLES20.glViewport(0, 0, s, s);
        d(this.k, 0, 0);
        e(0, 4);
        GLES20.glDrawArrays(5, 0, 4);
        GLES20.glBindFramebuffer(36160, 0);
        GLES20.glBindTexture(3553, iArr[5]);
        GLES20.glGenerateMipmap(3553);
        GLES20.glTexParameteri(3553, 10241, 9987);
    }

    public final void g(float[] fArr, int i, boolean z) {
        int i2;
        GLES20.glDisable(3042);
        int[] iArr = this.x;
        if (z) {
            i2 = 4;
        } else {
            GLES20.glBindTexture(3553, iArr[5]);
            GLES20.glTexParameteri(3553, 10241, 9729);
            i2 = 2;
        }
        int i3 = this.b;
        s(i, fArr, i2, i3, i3);
        if (z) {
            boolean z2 = this.A;
            this.C = z2;
            if (this.h) {
                v(i, fArr, z2 ? 1 : 0, 0.0f);
                boolean z3 = this.C;
                q(0.020833334f, 0.0f, z3 ? 1 : 0, 6);
                q(0.0f, 0.020833334f, 8, z3 ? 1 : 0);
            }
            this.G = -1.0f;
            this.F = true;
            return;
        }
        GLES20.glBindFramebuffer(36160, this.w[3]);
        short s = this.c;
        GLES20.glViewport(0, 0, s, s);
        d(this.k, 0, 0);
        e(0, 4);
        GLES20.glDrawArrays(5, 0, 4);
        GLES20.glBindFramebuffer(36160, 0);
        GLES20.glBindTexture(3553, iArr[5]);
        GLES20.glGenerateMipmap(3553);
        GLES20.glTexParameteri(3553, 10241, 9987);
        int i4 = this.e;
        float f = 1.0f / i4;
        u(5, f, 9, i4, 0.0f, i4);
        int i5 = this.e;
        u(11, 0.0f, 8, i5, f, i5);
        this.B = this.z;
        this.C = this.A;
        this.F = false;
        this.G = -1.0f;
    }

    public final void h(int i) {
        GLES20.glBindTexture(3553, this.x[i]);
        GLES20.glTexParameteri(3553, 10241, 9729);
        GLES20.glTexParameteri(3553, 10240, 9729);
        GLES20.glTexParameteri(3553, 10242, 33071);
        GLES20.glTexParameteri(3553, 10243, 33071);
    }

    public final void k(int i, int i2, int i3) {
        h(i);
        GLES20.glTexImage2D(3553, 0, 6408, i2, i3, 0, 6408, 5121, null);
    }

    public final int o(int i, float[] fArr) {
        GLES20.glDisable(3042);
        s(i, fArr, 7, 32, 32);
        ByteBuffer byteBuffer = this.J;
        byteBuffer.rewind();
        GLES20.glReadPixels(0, 0, 32, 32, 6408, 5121, this.J);
        int i2 = 0;
        for (int i3 = 0; i3 < 4096; i3 += 4) {
            i2 = Math.max(i2, Math.max(byteBuffer.get(i3) & 255, Math.max(byteBuffer.get(i3 + 1) & 255, byteBuffer.get(i3 + 2) & 255)));
        }
        this.G = -1.0f;
        return i2;
    }

    public final void p(int i, float[] fArr, long j, int i2, int i3) {
        int i4;
        float f;
        GLES20.glDisable(3042);
        if (this.h) {
            boolean z = this.A;
            if (this.E) {
                long j2 = this.D;
                if (j2 != 0) {
                    long j3 = j - j2;
                    if (j3 > 0 && j3 <= 100000000) {
                        f = (float) Math.exp((-j3) / 2.8E8d);
                        i4 = i;
                        v(i4, fArr, z ? 1 : 0, f);
                        boolean z2 = this.A;
                        q(0.020833334f, 0.0f, z2 ? 1 : 0, 6);
                        q(0.0f, 0.020833334f, 8, z2 ? 1 : 0);
                        boolean z3 = this.z;
                        boolean z4 = this.A;
                        this.z = z4;
                        this.A = z3;
                        this.E = true;
                        this.D = j;
                        GLES20.glBindFramebuffer(36160, 0);
                        GLES20.glViewport(0, 0, i2, i3);
                        b(this.m, fArr);
                        c(i4);
                        e(1, z4 ? 1 : 0);
                        e(2, 2);
                        GLES20.glDrawArrays(5, 0, 4);
                    }
                }
            }
            i4 = i;
            f = 0.0f;
            v(i4, fArr, z ? 1 : 0, f);
            boolean z22 = this.A;
            q(0.020833334f, 0.0f, z22 ? 1 : 0, 6);
            q(0.0f, 0.020833334f, 8, z22 ? 1 : 0);
            boolean z32 = this.z;
            boolean z42 = this.A;
            this.z = z42;
            this.A = z32;
            this.E = true;
            this.D = j;
            GLES20.glBindFramebuffer(36160, 0);
            GLES20.glViewport(0, 0, i2, i3);
            b(this.m, fArr);
            c(i4);
            e(1, z42 ? 1 : 0);
            e(2, 2);
            GLES20.glDrawArrays(5, 0, 4);
        } else {
            GLES20.glBindFramebuffer(36160, 0);
            GLES20.glViewport(0, 0, i2, i3);
            b(this.j, fArr);
            c(i);
            GLES20.glDrawArrays(5, 0, 4);
        }
        x();
    }

    public final void q(float f, float f2, int i, int i2) {
        GLES20.glBindFramebuffer(36160, this.w[i2]);
        GLES20.glViewport(0, 0, 48, 48);
        es9 es9Var = this.o;
        d(es9Var, 0, 0);
        e(0, i);
        GLES20.glUniform2f(es9Var.d, f, f2);
        GLES20.glDrawArrays(5, 0, 4);
    }

    public final void r(float f) {
        if (Math.abs(this.G - f) < 0.2f) {
            return;
        }
        float f2 = f / (this.a * 9);
        int i = this.d;
        u(6, f2, 7, i, 0.0f, i);
        int i2 = this.d;
        u(9, 0.0f, 5, i2, f2, i2);
        this.G = f;
    }

    public final void s(int i, float[] fArr, int i2, int i3, int i4) {
        GLES20.glBindFramebuffer(36160, this.w[i2]);
        GLES20.glViewport(0, 0, i3, i4);
        b(this.j, fArr);
        c(i);
        GLES20.glDrawArrays(5, 0, 4);
    }

    public final void t(float f, float f2, float f3, int i, int i2) {
        if (this.F) {
            r(Math.min(f, 9.0f));
        }
        GLES20.glBindFramebuffer(36160, 0);
        GLES20.glViewport(0, 0, i, i2);
        GLES20.glDisable(3042);
        hs9 hs9Var = this.n;
        d(hs9Var, 0, 0);
        e(0, 4);
        e(1, 5);
        e(2, 6);
        e(3, 7);
        if (this.h) {
            e(4, this.B ? 1 : 0);
            e(5, this.C ? 1 : 0);
            e(6, 2);
        }
        float max = Math.max(0.0f, f) * 0.625f;
        short s = this.a;
        float f4 = max / s;
        GLES20.glUniform2f(hs9Var.d, f4, f4);
        int i3 = hs9Var.e;
        float max2 = Math.max(1.0f, f) * 0.625f;
        short s2 = this.c;
        float min = Math.min(8.0f, (float) (Math.log((max2 * s2) / r10) / 0.6931471805599453d)) + 1.25f;
        GLES20.glUniform1f(i3, this.i ? Math.max(0.0f, min) : Math.max(0.0f, min - ((float) (Math.log(s2 / s) / 0.6931471805599453d))));
        GLES20.glUniform1f(hs9Var.f, Math.max(0.0f, Math.min(1.0f, f / 2.0f)));
        GLES20.glUniform1f(hs9Var.g, f2);
        GLES20.glUniform1f(hs9Var.h, f3);
        GLES20.glDrawArrays(5, 0, 4);
        x();
    }

    public final void u(int i, float f, int i2, int i3, float f2, int i4) {
        GLES20.glBindFramebuffer(36160, this.w[i2]);
        GLES20.glViewport(0, 0, i3, i4);
        es9 es9Var = this.p;
        d(es9Var, 0, 0);
        e(0, i);
        GLES20.glUniform2f(es9Var.d, f, f2);
        GLES20.glDrawArrays(5, 0, 4);
    }

    public final void v(int i, float[] fArr, int i2, float f) {
        float width;
        int height;
        GLES20.glBindFramebuffer(36160, this.w[i2]);
        GLES20.glViewport(0, 0, 48, 48);
        gs9 gs9Var = this.l;
        b(gs9Var, fArr);
        c(i);
        e(1, this.z ? 1 : 0);
        boolean B = B(fArr);
        int min = Math.min(this.g, Math.min(this.f.getWidth(), this.f.getHeight()));
        Size size = this.f;
        if (B) {
            width = size.getHeight();
            height = this.f.getWidth();
        } else {
            width = size.getWidth();
            height = this.f.getHeight();
        }
        float f2 = min;
        float f3 = ((f2 / width) / 48.0f) * 0.45f;
        float f4 = ((f2 / height) / 48.0f) * 0.45f;
        GLES20.glUniform2f(gs9Var.e, fArr[0] * f3, fArr[1] * f3);
        GLES20.glUniform2f(gs9Var.f, fArr[4] * f4, fArr[5] * f4);
        GLES20.glUniform1f(gs9Var.g, f);
        GLES20.glDrawArrays(5, 0, 4);
    }

    public final void w(vt9 vt9Var, float f, float f2, float f3, int i, int i2, int i3, boolean z) {
        int i4;
        float pow;
        GLES20.glBindFramebuffer(36160, 0);
        GLES20.glViewport(0, 0, i2, i3);
        if (z) {
            GLES20.glClearColor(0.06f, 0.06f, 0.06f, 1.0f);
        } else {
            GLES20.glClearColor(0.0f, 0.0f, 0.0f, 0.0f);
        }
        GLES20.glEnable(3089);
        GLES20.glScissor(0, 0, i2, i3);
        GLES20.glClear(TLObject.FLAG_14);
        GLES20.glDisable(3089);
        int[] iArr = this.x;
        int i5 = iArr[5];
        int i6 = iArr[10];
        int i7 = iArr[6];
        vt9Var.getClass();
        float min = Math.min(Math.max(f, 0.0f), 1.0f);
        if (min < 0.5f) {
            i4 = i5;
            pow = loa.C(min, 4.0f, min, min);
        } else {
            i4 = i5;
            pow = 1.0f - (((float) Math.pow((min * (-2.0f)) + 2.0f, 3.0d)) / 2.0f);
        }
        double d = pow * 3.1415927f;
        float cos = (float) Math.cos(d);
        float sin = (float) Math.sin(d);
        boolean z2 = cos >= 0.0f;
        float min2 = Math.min(i2, i3);
        float cos2 = (float) Math.cos(d);
        float sin2 = (float) Math.sin(d);
        float f4 = 1.0f;
        int i8 = 0;
        while (i8 <= 64) {
            float f5 = sin2;
            f4 = Math.max(f4, (3.4f / (3.4f - (((i8 / 32.0f) - 1.0f) * f5))) * ((float) Math.hypot(r7 * r20, (float) Math.sqrt(Math.max(0.0f, 1.0f - (r7 * r7))))));
            i8++;
            min2 = min2;
            cos2 = cos2;
            sin2 = f5;
        }
        GLES20.glBindFramebuffer(36160, 0);
        GLES20.glViewport(0, 0, i2, i3);
        GLES20.glEnable(3042);
        GLES20.glBlendFunc(1, 771);
        GLES20.glUseProgram(vt9Var.a);
        GLES20.glEnableVertexAttribArray(0);
        GLES20.glVertexAttribPointer(0, 2, 5126, false, 8, (Buffer) vt9Var.l);
        GLES20.glUniform1f(vt9Var.b, cos);
        GLES20.glUniform1f(vt9Var.c, sin);
        float f6 = (1.0f / f4) * min2;
        GLES20.glUniform2f(vt9Var.d, f6 / i2, f6 / i3);
        GLES20.glUniform1f(vt9Var.h, z2 ? 1.0f : -1.0f);
        GLES20.glUniform1f(vt9Var.i, (Math.abs(cos) * 0.22f) + 0.78f);
        GLES20.glUniform1f(vt9Var.g, z2 ? f2 : f3);
        GLES20.glActiveTexture(33984);
        GLES20.glBindTexture(3553, z2 ? i4 : i6);
        GLES20.glUniform1i(vt9Var.e, 0);
        GLES20.glActiveTexture(33986);
        if (!z2) {
            i6 = i7;
        }
        GLES20.glBindTexture(3553, i6);
        GLES20.glUniform1i(vt9Var.f, 2);
        GLES20.glUniform1f(vt9Var.j, i != 0 ? 1.0f : 0.0f);
        GLES20.glActiveTexture(33985);
        GLES20.glBindTexture(3553, i);
        GLES20.glUniform1i(vt9Var.k, 1);
        GLES20.glDrawArrays(5, 0, 4);
        GLES20.glActiveTexture(33984);
        GLES20.glDisable(3042);
        if (z) {
            x();
        }
    }

    public final void x() {
        le0 le0Var;
        if (!this.h || (le0Var = this.q) == null) {
            return;
        }
        GLES20.glEnable(3042);
        GLES20.glBlendFunc(770, 771);
        int i = this.y;
        this.y = i + 1;
        d(le0Var, ((i % 27) * 24) + 8, 12);
        e(0, 3);
        GLES20.glDrawArrays(4, 0, 12);
        GLES20.glDisable(3042);
    }
}
