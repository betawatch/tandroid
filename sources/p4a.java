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

/* compiled from: r8-map-id-0fa3f9ba74c9093ab231540653aba3c6426b165421133f82afcc28c1ac56dfa3 */
/* loaded from: classes3.dex */
public final class p4a {
    public static qp2 H;
    public static qp2 I;
    public static final String J = l(1.75f, 4);
    public static final String K = l(4.0f, 9);
    public long A;
    public boolean B;
    public boolean C;
    public le0 E;
    public int F;
    public final short a;
    public final int b;
    public Size c;
    public int d;
    public final boolean e;
    public final boolean f;
    public final l4a g;
    public final le0 h;
    public final n4a i;
    public final m4a j;
    public final o4a k;
    public final l4a l;
    public final l4a m;
    public final le0 n;
    public final FloatBuffer o;
    public final FloatBuffer p;
    public FloatBuffer q;
    public FloatBuffer r;
    public int s;
    public final int[] u;
    public int v;
    public final int[] t = new int[8];
    public boolean w = false;
    public boolean x = true;
    public boolean y = false;
    public boolean z = true;
    public float D = -1.0f;
    public final ByteBuffer G = ByteBuffer.allocateDirect(TLObject.FLAG_12);

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:64:0x0248 A[Catch: all -> 0x0374, TRY_ENTER, TryCatch #3 {, blocks: (B:30:0x019c, B:47:0x01b3, B:49:0x01e6, B:52:0x01fe, B:61:0x0234, B:64:0x0248, B:65:0x0268, B:67:0x026e, B:69:0x0299, B:74:0x02a0, B:75:0x0354, B:76:0x0364, B:86:0x0242, B:93:0x0366, B:94:0x0369, B:100:0x036a, B:101:0x0371, B:103:0x01a1, B:84:0x023f), top: B:28:0x019a, inners: #4 }] */
    /* JADX WARN: Removed duplicated region for block: B:67:0x026e A[Catch: all -> 0x0374, TryCatch #3 {, blocks: (B:30:0x019c, B:47:0x01b3, B:49:0x01e6, B:52:0x01fe, B:61:0x0234, B:64:0x0248, B:65:0x0268, B:67:0x026e, B:69:0x0299, B:74:0x02a0, B:75:0x0354, B:76:0x0364, B:86:0x0242, B:93:0x0366, B:94:0x0369, B:100:0x036a, B:101:0x0371, B:103:0x01a1, B:84:0x023f), top: B:28:0x019a, inners: #4 }] */
    /* JADX WARN: Removed duplicated region for block: B:75:0x0354 A[Catch: all -> 0x0374, TRY_ENTER, TryCatch #3 {, blocks: (B:30:0x019c, B:47:0x01b3, B:49:0x01e6, B:52:0x01fe, B:61:0x0234, B:64:0x0248, B:65:0x0268, B:67:0x026e, B:69:0x0299, B:74:0x02a0, B:75:0x0354, B:76:0x0364, B:86:0x0242, B:93:0x0366, B:94:0x0369, B:100:0x036a, B:101:0x0371, B:103:0x01a1, B:84:0x023f), top: B:28:0x019a, inners: #4 }] */
    /* JADX WARN: Removed duplicated region for block: B:77:0x0266  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public p4a(int i, int i2, Size size, boolean z) {
        m4a m4aVar;
        float[] fArr;
        int i3;
        int i4;
        int i5;
        qp2 qp2Var;
        InputStream inputStream;
        boolean z2;
        Bitmap bitmap;
        Bitmap bitmap2;
        int[] iArr = new int[10];
        this.u = iArr;
        this.a = i;
        this.b = Math.max(1, i / 2);
        this.c = size;
        this.d = i2;
        this.e = z;
        String glGetString = GLES20.glGetString(7939);
        boolean z3 = glGetString != null && glGetString.contains("GL_EXT_shader_texture_lod");
        this.f = z3;
        this.g = new l4a("#extension GL_OES_EGL_image_external : require\nprecision mediump float;\nvarying vec2 vTextureCoord;\nuniform samplerExternalOES sTexture;\nvoid main() {\n    gl_FragColor = texture2D(sTexture, vTextureCoord);\n}\n", (byte) 0);
        this.h = new le0("attribute vec4 aPosition;\nattribute vec4 aTextureCoord;\nvarying vec2 vTextureCoord;\nvoid main() {\n    gl_Position = aPosition;\n    vTextureCoord = aTextureCoord.xy;\n}\n", "precision mediump float;\nvarying vec2 vTextureCoord;\nuniform sampler2D sTexture;\nvoid main() {\n    gl_FragColor = texture2D(sTexture, vTextureCoord);\n}\n");
        this.i = z ? new n4a() : null;
        if (z) {
            m4aVar = new m4a("#extension GL_OES_EGL_image_external : require\nprecision mediump float;\nvarying vec2 vTextureCoord;\nvarying vec2 vScreenTextureCoord;\nuniform samplerExternalOES sTexture;\nuniform sampler2D bTexture;\nuniform sampler2D mTexture;\nvoid main() {\n    vec3 sharp = texture2D(sTexture, vTextureCoord).rgb;\n    vec3 blurred = texture2D(bTexture, vScreenTextureCoord).rgb * 0.25;\n    float mask = texture2D(mTexture, vScreenTextureCoord).a;\n    gl_FragColor = vec4(mix(blurred, sharp, mask), 1.0);\n}\n", (byte) 0);
            int glGetUniformLocation = GLES20.glGetUniformLocation(m4aVar.a, "bTexture");
            int glGetUniformLocation2 = GLES20.glGetUniformLocation(m4aVar.a, "mTexture");
            GLES20.glUseProgram(m4aVar.a);
            GLES20.glUniform1i(glGetUniformLocation, 1);
            GLES20.glUniform1i(glGetUniformLocation2, 2);
        } else {
            m4aVar = null;
        }
        this.j = m4aVar;
        this.k = new o4a(z, z3);
        this.l = new l4a();
        this.m = new l4a(K, (byte) 1);
        this.n = z ? new le0("attribute vec4 aPosition;\nattribute vec4 aTextureCoord;\nvarying vec2 vTextureCoord;\nvoid main() {\n    gl_Position = aPosition;\n    vTextureCoord = aTextureCoord.xy;\n}\n", "precision mediump float;\nvarying vec2 vTextureCoord;\nuniform sampler2D sTexture;\nvoid main() {\n    gl_FragColor = vec4(1.0, 1.0, 1.0, texture2D(sTexture, vTextureCoord).a);\n}\n") : null;
        float[] fArr2 = new float[656];
        fArr2[0] = 0.0f;
        fArr2[1] = 0.0f;
        fArr2[2] = 1.0f;
        fArr2[3] = 0.0f;
        fArr2[4] = 0.0f;
        fArr2[5] = 1.0f;
        fArr2[6] = 1.0f;
        fArr2[7] = 1.0f;
        float[] fArr3 = new float[48];
        fArr3[0] = -1.0f;
        fArr3[1] = -1.0f;
        fArr3[2] = 0.0f;
        fArr3[3] = 1.0f;
        fArr3[4] = -1.0f;
        fArr3[5] = 0.0f;
        fArr3[6] = -1.0f;
        fArr3[7] = 1.0f;
        fArr3[8] = 0.0f;
        fArr3[9] = 1.0f;
        fArr3[10] = 1.0f;
        fArr3[11] = 0.0f;
        C();
        GLES20.glGenTextures(10, iArr, 0);
        if (z) {
            k(0, 48, 48);
            k(1, 48, 48);
            h(2);
            ByteBuffer allocateDirect = ByteBuffer.allocateDirect(i * i);
            float f = i * 0.5f;
            float f2 = 2.0f;
            float f3 = f + 2.0f;
            int i6 = 0;
            while (i6 < i) {
                float f4 = (i6 + 0.5f) - f;
                float f5 = f2;
                int i7 = 0;
                while (i7 < i) {
                    float f6 = (i7 + 0.5f) - f;
                    allocateDirect.put((byte) Math.round(Math.max(0.0f, Math.min(1.0f, (f3 + 0.5f) - ((float) Math.sqrt((f4 * f4) + (f6 * f6))))) * 255.0f));
                    i7++;
                    fArr3 = fArr3;
                }
                i6++;
                f2 = f5;
            }
            float[] fArr4 = fArr3;
            float f7 = f2;
            allocateDirect.position(0);
            GLES20.glPixelStorei(3317, 1);
            short s = this.a;
            GLES20.glTexImage2D(3553, 0, 6406, s, s, 0, 6406, 5121, allocateDirect);
            GLES20.glPixelStorei(3317, 4);
            h(3);
            short s2 = this.a;
            synchronized (p4a.class) {
                qp2Var = s2 == 360 ? H : s2 == 480 ? I : null;
                if (qp2Var == null) {
                    float f8 = s2;
                    int round = Math.round((372.0f * f8) / 1536.0f);
                    int round2 = Math.round(0.2f * f8);
                    int round3 = Math.round((f8 * 28.0f) / 1536.0f);
                    int i8 = round2 - (round3 << 1);
                    int i9 = i8 << 2;
                    int max = Math.max(i8 << 3, round);
                    int i10 = i9 + round;
                    RLottieNative b = RLottieNative.b(cm.y2(null, R.raw.plane_logo_plain), null, null, null);
                    if (b == null) {
                        throw new IllegalStateException("Unable to load watermark animation");
                    }
                    Bitmap createBitmap = Bitmap.createBitmap(round2, round2, Bitmap.Config.ARGB_8888);
                    Bitmap createBitmap2 = Bitmap.createBitmap(max, i10, Bitmap.Config.ALPHA_8);
                    Canvas canvas = new Canvas(createBitmap2);
                    int i11 = 0;
                    while (i11 < 27) {
                        int i12 = i11;
                        b.c(i12 << 1, createBitmap, true);
                        RLottieNative rLottieNative = b;
                        canvas.drawBitmap(createBitmap, (i8 * (i11 % 8)) - round3, ((i11 / 8) * i8) - round3, (Paint) null);
                        i11 = i12 + 1;
                        b = rLottieNative;
                    }
                    RLottieNative rLottieNative2 = b;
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
                                pj4.g(th, true);
                                bitmap = null;
                                if (bitmap == null) {
                                }
                                if (createBitmap2.getRowBytes() == max) {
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
                        canvas.drawBitmap(extractAlpha, 0.0f, i9, (Paint) null);
                        extractAlpha.recycle();
                        createScaledBitmap.recycle();
                        bitmap.recycle();
                    } else {
                        bitmap2 = createBitmap;
                    }
                    if (createBitmap2.getRowBytes() == max) {
                        createBitmap2.recycle();
                        bitmap2.recycle();
                        rLottieNative2.d();
                        throw new IllegalStateException("Unexpected watermark atlas stride");
                    }
                    ByteBuffer allocateDirect2 = ByteBuffer.allocateDirect(max * i10);
                    createBitmap2.copyPixelsToBuffer(allocateDirect2);
                    allocateDirect2.position(0);
                    qp2 qp2Var2 = new qp2();
                    qp2Var2.a = max;
                    qp2Var2.b = i10;
                    qp2Var2.c = round;
                    qp2Var2.d = i8;
                    qp2Var2.f = i9;
                    qp2Var2.e = allocateDirect2;
                    createBitmap2.recycle();
                    bitmap2.recycle();
                    rLottieNative2.d();
                    if (s2 == 360) {
                        H = qp2Var2;
                    } else if (s2 == 480) {
                        I = qp2Var2;
                    }
                    qp2Var = qp2Var2;
                }
            }
            int i13 = 0;
            for (int i14 = 27; i13 < i14; i14 = i14) {
                int i15 = i13 % 8;
                int i16 = i13 / 8;
                int i17 = i13 * 24;
                y(fArr2, i17 + 8, 0.0f, qp2Var.f / qp2Var.b, qp2Var.c / qp2Var.a, 1.0f);
                int i18 = i17 + 20;
                int i19 = qp2Var.d;
                float f9 = qp2Var.a;
                float f10 = qp2Var.b;
                y(fArr2, i18, (i19 * i15) / f9, (i19 * i16) / f10, ((i15 + 1) * i19) / f9, ((i16 + 1) * i19) / f10);
                i13++;
            }
            i3 = 3;
            i4 = 4;
            float f11 = (qp2Var.c / this.a) * f7;
            fArr = fArr4;
            z(fArr, 12, 1.0f - f11, 1.0f, f11 - 1.0f);
            float B = y40.B(qp2Var.d, this.a, f7, -1.0f);
            z(fArr, 30, -1.0f, B, B);
            ByteBuffer duplicate = ((ByteBuffer) qp2Var.e).duplicate();
            duplicate.position(0);
            GLES20.glPixelStorei(3317, 1);
            GLES20.glTexImage2D(3553, 0, 6406, qp2Var.a, qp2Var.b, 0, 6406, 5121, duplicate);
            GLES20.glPixelStorei(3317, 4);
            k(8, 48, 48);
        } else {
            fArr = fArr3;
            i3 = 3;
            i4 = 4;
        }
        k(i4, i, i);
        k(5, 512, 512);
        k(6, i, i);
        int i20 = this.b;
        k(7, i20, i20);
        int i21 = this.b;
        k(9, i21, i21);
        GLES20.glBindTexture(3553, 0);
        int[] iArr2 = this.t;
        GLES20.glGenFramebuffers(iArr2.length, iArr2, 0);
        if (z) {
            a(0, 0);
            a(1, 1);
            i5 = 6;
            a(6, 8);
        } else {
            i5 = 6;
        }
        a(2, i4);
        a(i3, 5);
        a(i4, i5);
        a(5, 7);
        a(7, 9);
        GLES20.glBindFramebuffer(36160, 0);
        this.o = i(fArr);
        this.p = i(fArr2);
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
        FloatBuffer m = y40.m(ByteBuffer.allocateDirect(fArr.length << 2));
        m.put(fArr).position(0);
        return m;
    }

    public static FloatBuffer j(int i, int i2, Size size, boolean z) {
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
            float A = exp2 == 0.0f ? i3 : y40.A(i4, exp2, i3 * exp, f2);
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
        wzb.b(y40.i("Unable to link program: ", glGetProgramInfoLog));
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
        wzb.b(y40.i("Unable to compile shader: ", glGetShaderInfoLog));
        return 0;
    }

    public static void y(float[] fArr, int i, float f, float f2, float f3, float f4) {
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
        this.q = j(this.d, this.s, this.c, false);
        this.r = j(this.d, this.s, this.c, true);
    }

    public final void D(Size size, int i) {
        this.c = size;
        this.d = i;
        C();
        this.B = false;
        this.A = 0L;
    }

    public final void a(int i, int i2) {
        GLES20.glBindFramebuffer(36160, this.t[i]);
        GLES20.glFramebufferTexture2D(36160, 36064, 3553, this.u[i2], 0);
        int glCheckFramebufferStatus = GLES20.glCheckFramebufferStatus(36160);
        if (glCheckFramebufferStatus != 36053) {
            wd5.q(Integer.toHexString(glCheckFramebufferStatus), "Incomplete framebuffer: 0x");
        } else {
            GLES20.glClearColor(0.0f, 0.0f, 0.0f, 1.0f);
            GLES20.glClear(TLObject.FLAG_14);
        }
    }

    public final void b(l4a l4aVar, float[] fArr) {
        GLES20.glUseProgram(l4aVar.a);
        this.o.position(0);
        GLES20.glVertexAttribPointer(0, 3, 5126, false, 12, (Buffer) this.o);
        FloatBuffer floatBuffer = B(fArr) ? this.r : this.q;
        floatBuffer.position(0);
        GLES20.glVertexAttribPointer(1, 2, 5126, false, 8, (Buffer) floatBuffer);
        GLES20.glUniformMatrix4fv(l4aVar.d, 1, false, fArr, 0);
    }

    public final void d(le0 le0Var, int i, int i2) {
        GLES20.glUseProgram(le0Var.a);
        this.o.position(i2);
        GLES20.glVertexAttribPointer(0, 3, 5126, false, 12, (Buffer) this.o);
        this.p.position(i);
        GLES20.glVertexAttribPointer(1, 2, 5126, false, 8, (Buffer) this.p);
    }

    public final void e(int i, int i2) {
        GLES20.glActiveTexture(i + 33984);
        GLES20.glBindTexture(3553, this.u[i2]);
    }

    public final void f(float[] fArr, int i, boolean z) {
        GLES20.glDisable(3042);
        if (z) {
            short s = this.a;
            s(i, fArr, 4, s, s);
            return;
        }
        int[] iArr = this.u;
        GLES20.glBindTexture(3553, iArr[5]);
        GLES20.glTexParameteri(3553, 10241, 9729);
        short s2 = this.a;
        s(i, fArr, 2, s2, s2);
        GLES20.glBindFramebuffer(36160, this.t[3]);
        GLES20.glViewport(0, 0, 512, 512);
        d(this.h, 0, 0);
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
        int[] iArr = this.u;
        if (z) {
            i2 = 4;
        } else {
            GLES20.glBindTexture(3553, iArr[5]);
            GLES20.glTexParameteri(3553, 10241, 9729);
            i2 = 2;
        }
        short s = this.a;
        s(i, fArr, i2, s, s);
        if (z) {
            boolean z2 = this.x;
            this.z = z2;
            if (this.e) {
                v(i, fArr, z2 ? 1 : 0, 0.0f);
                boolean z3 = this.z;
                q(0.020833334f, 0.0f, z3 ? 1 : 0, 6);
                q(0.0f, 0.020833334f, 8, z3 ? 1 : 0);
            }
            this.D = -1.0f;
            this.C = true;
            return;
        }
        GLES20.glBindFramebuffer(36160, this.t[3]);
        GLES20.glViewport(0, 0, 512, 512);
        d(this.h, 0, 0);
        e(0, 4);
        GLES20.glDrawArrays(5, 0, 4);
        GLES20.glBindFramebuffer(36160, 0);
        GLES20.glBindTexture(3553, iArr[5]);
        GLES20.glGenerateMipmap(3553);
        GLES20.glTexParameteri(3553, 10241, 9987);
        this.y = this.w;
        this.z = this.x;
        this.C = false;
        this.D = -1.0f;
    }

    public final void h(int i) {
        GLES20.glBindTexture(3553, this.u[i]);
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
        ByteBuffer byteBuffer = this.G;
        byteBuffer.rewind();
        GLES20.glReadPixels(0, 0, 32, 32, 6408, 5121, this.G);
        int i2 = 0;
        for (int i3 = 0; i3 < 4096; i3 += 4) {
            i2 = Math.max(i2, Math.max(byteBuffer.get(i3) & 255, Math.max(byteBuffer.get(i3 + 1) & 255, byteBuffer.get(i3 + 2) & 255)));
        }
        this.D = -1.0f;
        return i2;
    }

    public final void p(int i, float[] fArr, long j, int i2, int i3) {
        int i4;
        float f;
        GLES20.glDisable(3042);
        if (this.e) {
            boolean z = this.x;
            if (this.B) {
                long j2 = this.A;
                if (j2 != 0) {
                    long j3 = j - j2;
                    if (j3 > 0 && j3 <= 100000000) {
                        f = (float) Math.exp((-j3) / 2.8E8d);
                        i4 = i;
                        v(i4, fArr, z ? 1 : 0, f);
                        boolean z2 = this.x;
                        q(0.020833334f, 0.0f, z2 ? 1 : 0, 6);
                        q(0.0f, 0.020833334f, 8, z2 ? 1 : 0);
                        boolean z3 = this.w;
                        boolean z4 = this.x;
                        this.w = z4;
                        this.x = z3;
                        this.B = true;
                        this.A = j;
                        GLES20.glBindFramebuffer(36160, 0);
                        GLES20.glViewport(0, 0, i2, i3);
                        b(this.j, fArr);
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
            boolean z22 = this.x;
            q(0.020833334f, 0.0f, z22 ? 1 : 0, 6);
            q(0.0f, 0.020833334f, 8, z22 ? 1 : 0);
            boolean z32 = this.w;
            boolean z42 = this.x;
            this.w = z42;
            this.x = z32;
            this.B = true;
            this.A = j;
            GLES20.glBindFramebuffer(36160, 0);
            GLES20.glViewport(0, 0, i2, i3);
            b(this.j, fArr);
            c(i4);
            e(1, z42 ? 1 : 0);
            e(2, 2);
            GLES20.glDrawArrays(5, 0, 4);
        } else {
            GLES20.glBindFramebuffer(36160, 0);
            GLES20.glViewport(0, 0, i2, i3);
            b(this.g, fArr);
            c(i);
            GLES20.glDrawArrays(5, 0, 4);
        }
        x();
    }

    public final void q(float f, float f2, int i, int i2) {
        GLES20.glBindFramebuffer(36160, this.t[i2]);
        GLES20.glViewport(0, 0, 48, 48);
        l4a l4aVar = this.l;
        d(l4aVar, 0, 0);
        e(0, i);
        GLES20.glUniform2f(l4aVar.d, f, f2);
        GLES20.glDrawArrays(5, 0, 4);
    }

    public final void r(float f) {
        if (Math.abs(this.D - f) < 0.2f) {
            return;
        }
        float f2 = f / (this.a * 9);
        int i = this.b;
        u(6, f2, 7, i, 0.0f, i);
        int i2 = this.b;
        u(9, 0.0f, 5, i2, f2, i2);
        this.D = f;
    }

    public final void s(int i, float[] fArr, int i2, int i3, int i4) {
        GLES20.glBindFramebuffer(36160, this.t[i2]);
        GLES20.glViewport(0, 0, i3, i4);
        b(this.g, fArr);
        c(i);
        GLES20.glDrawArrays(5, 0, 4);
    }

    public final void t(float f, float f2, float f3, int i, int i2) {
        if (this.C) {
            r(Math.min(f, 9.0f));
        }
        GLES20.glBindFramebuffer(36160, 0);
        GLES20.glViewport(0, 0, i, i2);
        GLES20.glDisable(3042);
        o4a o4aVar = this.k;
        d(o4aVar, 0, 0);
        e(0, 4);
        e(1, 5);
        e(2, 6);
        e(3, 7);
        if (this.e) {
            e(4, this.y ? 1 : 0);
            e(5, this.z ? 1 : 0);
            e(6, 2);
        }
        float max = Math.max(0.0f, f) * 0.625f;
        short s = this.a;
        float f4 = max / s;
        GLES20.glUniform2f(o4aVar.d, f4, f4);
        int i3 = o4aVar.e;
        float min = Math.min(8.0f, (float) (Math.log(((Math.max(1.0f, f) * 0.625f) * 512.0f) / r10) / 0.6931471805599453d)) + 1.25f;
        GLES20.glUniform1f(i3, this.f ? Math.max(0.0f, min) : Math.max(0.0f, min - ((float) (Math.log(512.0d / s) / 0.6931471805599453d))));
        GLES20.glUniform1f(o4aVar.f, Math.max(0.0f, Math.min(1.0f, f / 2.0f)));
        GLES20.glUniform1f(o4aVar.g, f2);
        GLES20.glUniform1f(o4aVar.h, f3);
        GLES20.glDrawArrays(5, 0, 4);
        x();
    }

    public final void u(int i, float f, int i2, int i3, float f2, int i4) {
        GLES20.glBindFramebuffer(36160, this.t[i2]);
        GLES20.glViewport(0, 0, i3, i4);
        l4a l4aVar = this.m;
        d(l4aVar, 0, 0);
        e(0, i);
        GLES20.glUniform2f(l4aVar.d, f, f2);
        GLES20.glDrawArrays(5, 0, 4);
    }

    public final void v(int i, float[] fArr, int i2, float f) {
        float width;
        int height;
        GLES20.glBindFramebuffer(36160, this.t[i2]);
        GLES20.glViewport(0, 0, 48, 48);
        n4a n4aVar = this.i;
        b(n4aVar, fArr);
        c(i);
        e(1, this.w ? 1 : 0);
        boolean B = B(fArr);
        int min = Math.min(this.d, Math.min(this.c.getWidth(), this.c.getHeight()));
        Size size = this.c;
        if (B) {
            width = size.getHeight();
            height = this.c.getWidth();
        } else {
            width = size.getWidth();
            height = this.c.getHeight();
        }
        float f2 = min;
        float f3 = ((f2 / width) / 48.0f) * 0.45f;
        float f4 = ((f2 / height) / 48.0f) * 0.45f;
        GLES20.glUniform2f(n4aVar.e, fArr[0] * f3, fArr[1] * f3);
        GLES20.glUniform2f(n4aVar.f, fArr[4] * f4, fArr[5] * f4);
        GLES20.glUniform1f(n4aVar.g, f);
        GLES20.glDrawArrays(5, 0, 4);
    }

    public final void w(c6a c6aVar, float f, float f2, boolean z, int i, int i2, int i3, boolean z2) {
        float f3;
        int i4;
        int i5;
        float pow;
        GLES20.glBindFramebuffer(36160, 0);
        GLES20.glViewport(0, 0, i2, i3);
        if (z2) {
            GLES20.glClearColor(0.06f, 0.06f, 0.06f, 1.0f);
        } else {
            GLES20.glClearColor(0.0f, 0.0f, 0.0f, 0.0f);
        }
        GLES20.glClear(TLObject.FLAG_14);
        float max = f2 <= 0.5f ? 0.0f : Math.max(0.0f, Math.min(8.0f, ((float) (Math.log(((Math.max(1.0f, f2) * 0.625f) * 512.0f) / this.a) / 0.6931471805599453d)) + 1.25f) - Math.max(0.0f, (float) (Math.log(512.0d / Math.min(i2, i3)) / 0.6931471805599453d)));
        int[] iArr = this.u;
        int i6 = iArr[5];
        if (z) {
            i4 = iArr[6];
            f3 = 0.0f;
        } else {
            f3 = max;
            i4 = i6;
        }
        c6aVar.getClass();
        float min = Math.min(Math.max(f, 0.0f), 1.0f);
        if (min < 0.5f) {
            pow = cyb.C(min, 4.0f, min, min);
            i5 = i6;
        } else {
            i5 = i6;
            pow = 1.0f - (((float) Math.pow((min * (-2.0f)) + 2.0f, 3.0d)) / 2.0f);
        }
        double d = pow * 3.1415927f;
        float cos = (float) Math.cos(d);
        float sin = (float) Math.sin(d);
        boolean z3 = cos >= 0.0f;
        float min2 = Math.min(i2, i3);
        float cos2 = (float) Math.cos(d);
        float sin2 = (float) Math.sin(d);
        float f4 = 1.0f;
        int i7 = 0;
        while (i7 <= 64) {
            float f5 = (i7 / 32.0f) - 1.0f;
            float f6 = max;
            f4 = Math.max(f4, (3.4f / (3.4f - (f5 * sin2))) * ((float) Math.hypot(f5 * cos2, (float) Math.sqrt(Math.max(0.0f, 1.0f - (f5 * f5))))));
            i7++;
            sin2 = sin2;
            max = f6;
        }
        float f7 = max;
        GLES20.glBindFramebuffer(36160, 0);
        GLES20.glViewport(0, 0, i2, i3);
        GLES20.glEnable(3042);
        GLES20.glBlendFunc(1, 771);
        GLES20.glUseProgram(c6aVar.a);
        GLES20.glEnableVertexAttribArray(0);
        GLES20.glVertexAttribPointer(0, 2, 5126, false, 8, (Buffer) c6aVar.k);
        GLES20.glUniform1f(c6aVar.b, cos);
        GLES20.glUniform1f(c6aVar.c, sin);
        float f8 = (1.0f / f4) * min2;
        GLES20.glUniform2f(c6aVar.d, f8 / i2, f8 / i3);
        GLES20.glUniform1f(c6aVar.g, z3 ? 1.0f : -1.0f);
        GLES20.glUniform1f(c6aVar.h, (Math.abs(cos) * 0.22f) + 0.78f);
        int i8 = c6aVar.f;
        if (z3) {
            f3 = f7;
        }
        GLES20.glUniform1f(i8, f3);
        GLES20.glActiveTexture(33984);
        GLES20.glBindTexture(3553, z3 ? i5 : i4);
        GLES20.glUniform1i(c6aVar.e, 0);
        GLES20.glUniform1f(c6aVar.i, i != 0 ? 1.0f : 0.0f);
        GLES20.glActiveTexture(33985);
        GLES20.glBindTexture(3553, i);
        GLES20.glUniform1i(c6aVar.j, 1);
        GLES20.glDrawArrays(5, 0, 4);
        GLES20.glActiveTexture(33984);
        GLES20.glDisable(3042);
        if (z2) {
            x();
        }
    }

    public final void x() {
        le0 le0Var;
        if (!this.e || (le0Var = this.n) == null) {
            return;
        }
        GLES20.glEnable(3042);
        GLES20.glBlendFunc(770, 771);
        int i = this.v;
        this.v = i + 1;
        d(le0Var, ((i % 27) * 24) + 8, 12);
        e(0, 3);
        GLES20.glDrawArrays(4, 0, 12);
        GLES20.glDisable(3042);
    }
}
