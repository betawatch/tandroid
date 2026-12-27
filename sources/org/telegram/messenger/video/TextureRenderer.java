package org.telegram.messenger.video;

import android.graphics.Bitmap;
import android.graphics.BitmapFactory;
import android.graphics.Canvas;
import android.graphics.Color;
import android.graphics.Paint;
import android.graphics.Path;
import android.graphics.PorterDuff;
import android.graphics.PorterDuffXfermode;
import android.graphics.Rect;
import android.graphics.RectF;
import android.graphics.SurfaceTexture;
import android.graphics.Typeface;
import android.graphics.drawable.Drawable;
import android.opengl.GLES20;
import android.opengl.GLUtils;
import android.opengl.Matrix;
import android.text.Editable;
import android.text.SpannableString;
import android.text.TextUtils;
import android.util.Pair;
import android.view.Surface;
import android.view.View;
import java.io.File;
import java.nio.Buffer;
import java.nio.ByteBuffer;
import java.nio.FloatBuffer;
import java.util.ArrayList;
import java.util.concurrent.atomic.AtomicInteger;
import org.telegram.messenger.Utilities;
import org.telegram.messenger.video.MediaCodecVideoConvertor;
import org.telegram.tgnet.TLObject;
import org.telegram.ui.Components.RLottieNative;

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes.dex */
public class TextureRenderer {
    private static final String FRAGMENT_EXTERNAL_MASK_SHADER = "#extension GL_OES_EGL_image_external : require\nprecision highp float;\nvarying vec2 vTextureCoord;\nvarying vec2 MTextureCoord;\nuniform samplerExternalOES sTexture;\nuniform sampler2D sMask;\nvoid main() {\n  gl_FragColor = texture2D(sTexture, vTextureCoord) * texture2D(sMask, MTextureCoord).a;\n}\n";
    private static final String FRAGMENT_EXTERNAL_SHADER = "#extension GL_OES_EGL_image_external : require\nprecision highp float;\nvarying vec2 vTextureCoord;\nuniform samplerExternalOES sTexture;\nvoid main() {\n  gl_FragColor = texture2D(sTexture, vTextureCoord);}\n";
    private static final String FRAGMENT_MASK_SHADER = "precision highp float;\nvarying vec2 vTextureCoord;\nvarying vec2 MTextureCoord;\nuniform sampler2D sTexture;\nuniform sampler2D sMask;\nvoid main() {\n  gl_FragColor = texture2D(sTexture, vTextureCoord) * texture2D(sMask, MTextureCoord).a;\n}\n";
    private static final String FRAGMENT_SHADER = "precision highp float;\nvarying vec2 vTextureCoord;\nuniform sampler2D sTexture;\nvoid main() {\n  gl_FragColor = texture2D(sTexture, vTextureCoord);\n}\n";
    private static final String GRADIENT_FRAGMENT_SHADER = "precision highp float;\nvarying vec2 vTextureCoord;\nuniform vec4 gradientTopColor;\nuniform vec4 gradientBottomColor;\nfloat interleavedGradientNoise(vec2 n) {\n    return fract(52.9829189 * fract(.06711056 * n.x + .00583715 * n.y));\n}\nvoid main() {\n  gl_FragColor = mix(gradientTopColor, gradientBottomColor, vTextureCoord.y + (.2 * interleavedGradientNoise(gl_FragCoord.xy) - .1));\n}\n";
    public static final boolean USE_MEDIACODEC = true;
    private static final String VERTEX_SHADER = "uniform mat4 uMVPMatrix;\nuniform mat4 uSTMatrix;\nattribute vec4 aPosition;\nattribute vec4 aTextureCoord;\nvarying vec2 vTextureCoord;\nvoid main() {\n  gl_Position = uMVPMatrix * aPosition;\n  vTextureCoord = (uSTMatrix * aTextureCoord).xy;\n}\n";
    private static final String VERTEX_SHADER_300 = "#version 320 es\nuniform mat4 uMVPMatrix;\nuniform mat4 uSTMatrix;\nin vec4 aPosition;\nin vec4 aTextureCoord;\nout vec2 vTextureCoord;\nvoid main() {\n  gl_Position = uMVPMatrix * aPosition;\n  vTextureCoord = (uSTMatrix * aTextureCoord).xy;\n}\n";
    private static final String VERTEX_SHADER_MASK = "uniform mat4 uMVPMatrix;\nuniform mat4 uSTMatrix;\nattribute vec4 aPosition;\nattribute vec4 aTextureCoord;\nattribute vec4 mTextureCoord;\nvarying vec2 vTextureCoord;\nvarying vec2 MTextureCoord;\nvoid main() {\n  gl_Position = uMVPMatrix * aPosition;\n  vTextureCoord = (uSTMatrix * aTextureCoord).xy;\n  MTextureCoord = (uSTMatrix * mTextureCoord).xy;\n}\n";
    private static final String VERTEX_SHADER_MASK_300 = "#version 320 es\nuniform mat4 uMVPMatrix;\nuniform mat4 uSTMatrix;\nin vec4 aPosition;\nin vec4 aTextureCoord;\nin vec4 mTextureCoord;\nout vec2 vTextureCoord;\nout vec2 MTextureCoord;\nvoid main() {\n  gl_Position = uMVPMatrix * aPosition;\n  vTextureCoord = (uSTMatrix * aTextureCoord).xy;\n  MTextureCoord = (uSTMatrix * mTextureCoord).xy;\n}\n";
    private int NUM_EXTERNAL_SHADER;
    private int NUM_FILTER_SHADER;
    private int NUM_GRADIENT_SHADER;
    private Drawable backgroundDrawable;
    private String backgroundPath;
    private FloatBuffer bitmapVerticesBuffer;
    private boolean blendEnabled;
    private uo0 blur;
    private int blurBlurImageHandle;
    private int blurInputTexCoordHandle;
    private int blurMaskImageHandle;
    private String blurPath;
    private int blurPositionHandle;
    private int blurShaderProgram;
    private int[] blurTexture;
    private FloatBuffer blurVerticesBuffer;
    private ArrayList<cie> collageParts;
    private int[] collageTextures;
    private final x07 cropState;
    private FloatBuffer croppedTextureBuffer;
    private ArrayList<pn> emojiDrawables;
    private fo4 filterShaders;
    private int gradientBottomColor;
    private int gradientBottomColorHandle;
    private FloatBuffer gradientTextureBuffer;
    private int gradientTopColor;
    private int gradientTopColorHandle;
    private FloatBuffer gradientVerticesBuffer;
    private int imageHeight;
    private String imagePath;
    private int imageWidth;
    private boolean isPhoto;
    private int[] mProgram;
    private int mTextureID;
    private int[] maPositionHandle;
    private int[] maTextureHandle;
    private FloatBuffer maskTextureBuffer;
    private int[] maskTextureHandle;
    private ArrayList<bie> mediaEntities;
    private String messagePath;
    private String messageVideoMaskPath;
    private int[] mmTextureHandle;
    private int[] muMVPMatrixHandle;
    private int[] muSTMatrixHandle;
    private int originalHeight;
    private int originalWidth;
    private String paintPath;
    private int[] paintTexture;
    Path path;
    private FloatBuffer renderTextureBuffer;
    private Bitmap roundBitmap;
    private Canvas roundCanvas;
    private Path roundClipPath;
    private int simpleInputTexCoordHandle;
    private int simpleInputTexCoordHandleOES;
    private int simplePositionHandle;
    private int simplePositionHandleOES;
    private int simpleShaderProgram;
    private int simpleShaderProgramOES;
    private int simpleSourceImageHandle;
    private int simpleSourceImageHandleOES;
    private Bitmap stickerBitmap;
    private Canvas stickerCanvas;
    private int[] stickerTexture;
    private int texSizeHandle;
    Paint textColorPaint;
    private FloatBuffer textureBuffer;
    private int transformedHeight;
    private int transformedWidth;
    private boolean useMatrixForImagePath;
    private FloatBuffer verticesBuffer;
    private float videoFps;
    private int videoMaskTexture;
    Paint xRefPaint;
    float[] bitmapData = {-1.0f, 1.0f, 1.0f, 1.0f, -1.0f, -1.0f, 1.0f, -1.0f};
    private float[] mMVPMatrix = new float[16];
    private float[] mSTMatrix = new float[16];
    private float[] mSTMatrixIdentity = new float[16];
    private int imagePathIndex = -1;
    private int paintPathIndex = -1;
    private int messagePathIndex = -1;
    private int backgroundPathIndex = -1;
    private final Rect roundSrc = new Rect();
    private final RectF roundDst = new RectF();
    private boolean firstFrame = true;

    /* JADX WARN: Removed duplicated region for block: B:18:0x0201  */
    /* JADX WARN: Removed duplicated region for block: B:21:0x0224  */
    /* JADX WARN: Removed duplicated region for block: B:45:0x042d  */
    /* JADX WARN: Removed duplicated region for block: B:49:0x04e1  */
    /* JADX WARN: Removed duplicated region for block: B:53:0x04e8  */
    /* JADX WARN: Removed duplicated region for block: B:70:0x0489  */
    /* JADX WARN: Removed duplicated region for block: B:84:0x0404  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public TextureRenderer(h17 h17Var, String str, String str2, String str3, ArrayList<bie> arrayList, x07 x07Var, int i, int i2, int i3, int i4, int i5, float f, boolean z, Integer num, Integer num2, uqb uqbVar, MediaCodecVideoConvertor.ConvertVideoParams convertVideoParams) {
        int i6;
        char c;
        int i7;
        char c2;
        int i8;
        float f2;
        float f3;
        int i9;
        int i10;
        int i11;
        float[] fArr;
        int i12;
        int i13 = i;
        int i14 = i2;
        float f4 = f;
        this.NUM_FILTER_SHADER = -1;
        this.NUM_EXTERNAL_SHADER = -1;
        this.NUM_GRADIENT_SHADER = -1;
        this.isPhoto = z;
        this.collageParts = convertVideoParams.collageParts;
        float[] fArr2 = {0.0f, 0.0f, 1.0f, 0.0f, 0.0f, 1.0f, 1.0f, 1.0f};
        if (z31.a) {
            StringBuilder p = rw2.p("start textureRenderer w = ", i13, " h = ", i14, " r = ");
            p.append(i5);
            p.append(" fps = ");
            p.append(f4);
            lk4.b(p.toString());
            if (x07Var != null) {
                lk4.b("cropState px = " + x07Var.a + " py = " + x07Var.b + " cScale = " + x07Var.c + " cropRotate = " + x07Var.d + " pw = " + x07Var.e + " ph = " + x07Var.f + " tw = " + x07Var.i + " th = " + x07Var.j + " tr = " + x07Var.k + " mirror = " + x07Var.l);
            }
        }
        FloatBuffer m = w50.m(ByteBuffer.allocateDirect(32));
        this.textureBuffer = m;
        m.put(fArr2).position(0);
        FloatBuffer m2 = w50.m(ByteBuffer.allocateDirect(this.bitmapData.length << 2));
        this.bitmapVerticesBuffer = m2;
        m2.put(this.bitmapData).position(0);
        Matrix.setIdentityM(this.mSTMatrix, 0);
        Matrix.setIdentityM(this.mSTMatrixIdentity, 0);
        if (h17Var != null) {
            i6 = 32;
            fo4 fo4Var = new fo4(true, uqbVar);
            this.filterShaders = fo4Var;
            fo4Var.f1 = new gk3(h17Var, (byte) 6);
        } else {
            i6 = 32;
        }
        this.transformedWidth = i13;
        this.transformedHeight = i14;
        this.originalWidth = i3;
        this.originalHeight = i4;
        this.imagePath = str;
        this.paintPath = str2;
        this.messagePath = convertVideoParams.messagePath;
        this.messageVideoMaskPath = convertVideoParams.messageVideoMaskPath;
        this.backgroundPath = convertVideoParams.backgroundPath;
        this.blurPath = str3;
        this.mediaEntities = arrayList;
        this.videoFps = f4 == 0.0f ? 30.0f : f4;
        this.cropState = x07Var;
        this.NUM_EXTERNAL_SHADER = 0;
        Matrix.setIdentityM(this.mMVPMatrix, 0);
        long j = convertVideoParams.wallpaperPeerId;
        int i15 = 4;
        float f5 = 1.0f;
        if (j != Long.MIN_VALUE) {
            c = 7;
            this.backgroundDrawable = n29.d(null, convertVideoParams.account, j, convertVideoParams.isDark);
        } else {
            c = 7;
            if (num2 != null && num != null) {
                FloatBuffer m3 = w50.m(ByteBuffer.allocateDirect(i6));
                this.gradientVerticesBuffer = m3;
                m3.put(new float[]{-1.0f, -1.0f, 1.0f, -1.0f, -1.0f, 1.0f, 1.0f, 1.0f}).position(0);
                boolean z2 = this.isPhoto;
                float[] fArr3 = {0.0f, z2 ? 1.0f : 0.0f, 1.0f, z2 ? 1.0f : 0.0f, 0.0f, z2 ? 0.0f : 1.0f, 1.0f, z2 ? 0.0f : 1.0f};
                FloatBuffer m4 = w50.m(ByteBuffer.allocateDirect(i6));
                this.gradientTextureBuffer = m4;
                m4.put(fArr3).position(0);
                this.gradientTopColor = num.intValue();
                this.gradientBottomColor = num2.intValue();
                this.NUM_GRADIENT_SHADER = 1;
                i7 = 2;
                if (this.filterShaders != null) {
                    this.NUM_FILTER_SHADER = i7;
                    i7++;
                }
                this.mProgram = new int[i7];
                this.muMVPMatrixHandle = new int[i7];
                this.muSTMatrixHandle = new int[i7];
                this.maPositionHandle = new int[i7];
                this.maTextureHandle = new int[i7];
                this.mmTextureHandle = new int[i7];
                this.maskTextureHandle = new int[i7];
                if (x07Var == null) {
                    android.graphics.Matrix matrix = x07Var.B;
                    float f6 = 2.0f;
                    if (matrix == null) {
                        c2 = 1;
                        f2 = 1.0f;
                        f3 = 0.5f;
                        i9 = 90;
                        float[] fArr4 = new float[8];
                        fArr4[0] = 0.0f;
                        fArr4[1] = 0.0f;
                        float f7 = i13;
                        fArr4[2] = f7;
                        fArr4[3] = 0.0f;
                        fArr4[4] = 0.0f;
                        float f8 = i14;
                        fArr4[5] = f8;
                        fArr4[6] = f7;
                        fArr4[c] = f8;
                        i10 = x07Var.k;
                        this.transformedWidth = (int) (this.transformedWidth * x07Var.e);
                        this.transformedHeight = (int) (this.transformedHeight * x07Var.f);
                        float f9 = (float) ((-x07Var.d) * 0.017453292519943295d);
                        int i16 = 0;
                        while (i16 < 4) {
                            int i17 = i16 << 1;
                            float f10 = fArr4[i17] - (i13 / 2);
                            int i18 = i17 + 1;
                            float f11 = fArr4[i18] - (i14 / 2);
                            float f12 = f6;
                            double d = f10;
                            double d2 = f9;
                            double cos = Math.cos(d2) * d;
                            double d3 = f11;
                            float sin = ((float) ((cos - (Math.sin(d2) * d3)) + (x07Var.a * f7))) * x07Var.c;
                            float d4 = ((float) (g09.d(d2, d3, Math.sin(d2) * d) - (x07Var.b * f8))) * x07Var.c;
                            fArr4[i17] = (sin / this.transformedWidth) * f12;
                            fArr4[i18] = (d4 / this.transformedHeight) * f12;
                            i16++;
                            i13 = i;
                            i14 = i2;
                            f6 = f12;
                        }
                        FloatBuffer m5 = w50.m(ByteBuffer.allocateDirect(i6));
                        this.verticesBuffer = m5;
                        i8 = 0;
                        m5.put(fArr4).position(0);
                        if (this.filterShaders == null) {
                            i11 = 4;
                            if (i10 == i9) {
                                fArr = new float[8];
                                fArr[i8] = f2;
                                fArr[c2] = 0.0f;
                                fArr[2] = f2;
                                fArr[3] = f2;
                                fArr[4] = 0.0f;
                                fArr[5] = 0.0f;
                                fArr[6] = 0.0f;
                                fArr[c] = f2;
                            } else if (i10 == 180) {
                                fArr = new float[8];
                                fArr[i8] = f2;
                                fArr[c2] = f2;
                                fArr[2] = 0.0f;
                                fArr[3] = f2;
                                fArr[4] = f2;
                                fArr[5] = 0.0f;
                                fArr[6] = 0.0f;
                                fArr[c] = 0.0f;
                            } else if (i10 == 270) {
                                fArr = new float[8];
                                fArr[i8] = 0.0f;
                                fArr[c2] = f2;
                                fArr[2] = 0.0f;
                                fArr[3] = 0.0f;
                                fArr[4] = f2;
                                fArr[5] = f2;
                                fArr[6] = f2;
                                fArr[c] = 0.0f;
                            } else {
                                fArr = new float[8];
                                fArr[i8] = 0.0f;
                                fArr[c2] = 0.0f;
                                fArr[2] = f2;
                                fArr[3] = 0.0f;
                                fArr[4] = 0.0f;
                                fArr[5] = f2;
                                fArr[6] = f2;
                                fArr[c] = f2;
                            }
                        } else if (i10 == i9) {
                            fArr = new float[8];
                            fArr[i8] = f2;
                            fArr[c2] = f2;
                            fArr[2] = f2;
                            fArr[3] = 0.0f;
                            i11 = 4;
                            fArr[4] = 0.0f;
                            fArr[5] = f2;
                            fArr[6] = 0.0f;
                            fArr[c] = 0.0f;
                        } else {
                            i11 = 4;
                            if (i10 == 180) {
                                fArr = new float[8];
                                fArr[i8] = f2;
                                fArr[c2] = 0.0f;
                                fArr[2] = 0.0f;
                                fArr[3] = 0.0f;
                                fArr[4] = f2;
                                fArr[5] = f2;
                                fArr[6] = 0.0f;
                                fArr[c] = f2;
                            } else if (i10 == 270) {
                                fArr = new float[8];
                                fArr[i8] = 0.0f;
                                fArr[c2] = 0.0f;
                                fArr[2] = 0.0f;
                                fArr[3] = f2;
                                fArr[4] = f2;
                                fArr[5] = 0.0f;
                                fArr[6] = f2;
                                fArr[c] = f2;
                            } else {
                                fArr = new float[8];
                                fArr[i8] = 0.0f;
                                fArr[c2] = f2;
                                fArr[2] = f2;
                                fArr[3] = f2;
                                fArr[4] = 0.0f;
                                fArr[5] = 0.0f;
                                fArr[6] = f2;
                                fArr[c] = 0.0f;
                            }
                        }
                        if (x07Var != null && x07Var.l) {
                            for (i12 = 0; i12 < i11; i12++) {
                                int i19 = i12 << 1;
                                if (fArr[i19] > f3) {
                                    fArr[i19] = 0.0f;
                                } else {
                                    fArr[i19] = f2;
                                }
                            }
                        }
                        FloatBuffer m6 = w50.m(ByteBuffer.allocateDirect(fArr.length << 2));
                        this.renderTextureBuffer = m6;
                        m6.put(fArr).position(0);
                        FloatBuffer m7 = w50.m(ByteBuffer.allocateDirect(i6));
                        this.maskTextureBuffer = m7;
                        m7.put(new float[]{0.0f, 0.0f, 1.0f, 0.0f, 0.0f, 1.0f, 1.0f, 1.0f}).position(0);
                    }
                    this.useMatrixForImagePath = true;
                    float f13 = x07Var.e;
                    f3 = 0.5f;
                    float f14 = x07Var.f;
                    i9 = 90;
                    if ((x07Var.z / 90) % 2 == 1) {
                        f13 = f14;
                        f14 = f13;
                    }
                    float f15 = (1.0f - f13) / 2.0f;
                    float f16 = (1.0f - f14) / 2.0f;
                    c2 = 1;
                    float[] fArr5 = new float[8];
                    float f17 = i3;
                    float f18 = f17 * f15;
                    fArr5[0] = f18;
                    float f19 = i4;
                    float f20 = f19 * f16;
                    fArr5[1] = f20;
                    float f21 = (f15 + f13) * f17;
                    fArr5[2] = f21;
                    fArr5[3] = f20;
                    fArr5[4] = f18;
                    float f22 = (f16 + f14) * f19;
                    fArr5[5] = f22;
                    fArr5[6] = f21;
                    fArr5[c] = f22;
                    matrix.mapPoints(fArr5);
                    int i20 = 0;
                    while (i20 < i15) {
                        int i21 = i20 << 1;
                        fArr5[i21] = ((fArr5[i21] / i13) * 2.0f) - 1.0f;
                        int i22 = i21 + 1;
                        fArr5[i22] = uwb.x(fArr5[i22], i14, 2.0f, 1.0f);
                        i20++;
                        i15 = i15;
                    }
                    int i23 = i15;
                    FloatBuffer m8 = w50.m(ByteBuffer.allocateDirect(i6));
                    this.verticesBuffer = m8;
                    m8.put(fArr5).position(0);
                    float[] fArr6 = new float[8];
                    float f23 = f13 * f17;
                    float f24 = f23 * (-0.5f);
                    fArr6[0] = f24;
                    float f25 = f14 * f19;
                    float f26 = (-0.5f) * f25;
                    fArr6[1] = f26;
                    float f27 = f23 * 0.5f;
                    fArr6[2] = f27;
                    fArr6[3] = f26;
                    fArr6[i23] = f24;
                    float f28 = f25 * 0.5f;
                    fArr6[5] = f28;
                    fArr6[6] = f27;
                    fArr6[c] = f28;
                    float f29 = (float) ((-x07Var.d) * 0.017453292519943295d);
                    int i24 = 0;
                    for (int i25 = i23; i24 < i25; i25 = 4) {
                        int i26 = i24 << 1;
                        float f30 = fArr6[i26];
                        int i27 = i26 + 1;
                        float f31 = fArr6[i27];
                        double d5 = f30 - (x07Var.a * f17);
                        float f32 = f5;
                        double d6 = f29;
                        double d7 = f31 - (x07Var.b * f19);
                        float cos2 = ((float) ((Math.cos(d6) * d5) - (Math.sin(d6) * d7))) / f17;
                        float d8 = ((float) g09.d(d6, d7, Math.sin(d6) * d5)) / f19;
                        float f33 = x07Var.c;
                        fArr6[i26] = (cos2 / f33) + 0.5f;
                        fArr6[i27] = (d8 / f33) + 0.5f;
                        i24++;
                        f5 = f32;
                    }
                    f2 = f5;
                    if (this.filterShaders == null && !this.isPhoto && this.messageVideoMaskPath == null) {
                        fArr6[1] = f2 - fArr6[1];
                        fArr6[3] = f2 - fArr6[3];
                        fArr6[5] = f2 - fArr6[5];
                        fArr6[c] = f2 - fArr6[c];
                    }
                    FloatBuffer m9 = w50.m(ByteBuffer.allocateDirect(i6));
                    this.croppedTextureBuffer = m9;
                    i8 = 0;
                    m9.put(fArr6).position(0);
                } else {
                    c2 = 1;
                    i8 = 0;
                    f2 = 1.0f;
                    f3 = 0.5f;
                    i9 = 90;
                    FloatBuffer m10 = w50.m(ByteBuffer.allocateDirect(i6));
                    this.verticesBuffer = m10;
                    m10.put(new float[]{-1.0f, -1.0f, 1.0f, -1.0f, -1.0f, 1.0f, 1.0f, 1.0f}).position(0);
                }
                i10 = i8;
                if (this.filterShaders == null) {
                }
                if (x07Var != null) {
                    while (i12 < i11) {
                    }
                }
                FloatBuffer m62 = w50.m(ByteBuffer.allocateDirect(fArr.length << 2));
                this.renderTextureBuffer = m62;
                m62.put(fArr).position(0);
                FloatBuffer m72 = w50.m(ByteBuffer.allocateDirect(i6));
                this.maskTextureBuffer = m72;
                m72.put(new float[]{0.0f, 0.0f, 1.0f, 0.0f, 0.0f, 1.0f, 1.0f, 1.0f}).position(0);
            }
        }
        i7 = 1;
        if (this.filterShaders != null) {
        }
        this.mProgram = new int[i7];
        this.muMVPMatrixHandle = new int[i7];
        this.muSTMatrixHandle = new int[i7];
        this.maPositionHandle = new int[i7];
        this.maTextureHandle = new int[i7];
        this.mmTextureHandle = new int[i7];
        this.maskTextureHandle = new int[i7];
        if (x07Var == null) {
        }
        i10 = i8;
        if (this.filterShaders == null) {
        }
        if (x07Var != null) {
        }
        FloatBuffer m622 = w50.m(ByteBuffer.allocateDirect(fArr.length << 2));
        this.renderTextureBuffer = m622;
        m622.put(fArr).position(0);
        FloatBuffer m722 = w50.m(ByteBuffer.allocateDirect(i6));
        this.maskTextureBuffer = m722;
        m722.put(new float[]{0.0f, 0.0f, 1.0f, 0.0f, 0.0f, 1.0f, 1.0f, 1.0f}).position(0);
    }

    private void applyRoundRadius(bie bieVar, Bitmap bitmap, int i) {
        if (bitmap == null || bieVar == null) {
            return;
        }
        if (bieVar.s == 0.0f && i == 0) {
            return;
        }
        if (bieVar.M == null) {
            bieVar.M = new Canvas(bitmap);
        }
        if (bieVar.s != 0.0f) {
            if (this.path == null) {
                this.path = new Path();
            }
            if (this.xRefPaint == null) {
                Paint paint = new Paint(1);
                this.xRefPaint = paint;
                paint.setColor(-16777216);
                this.xRefPaint.setXfermode(new PorterDuffXfermode(PorterDuff.Mode.CLEAR));
            }
            float min = Math.min(bitmap.getWidth(), bitmap.getHeight()) * bieVar.s;
            this.path.rewind();
            this.path.addRoundRect(new RectF(0.0f, 0.0f, bitmap.getWidth(), bitmap.getHeight()), min, min, Path.Direction.CCW);
            this.path.setFillType(Path.FillType.INVERSE_WINDING);
            bieVar.M.drawPath(this.path, this.xRefPaint);
        }
        if (i != 0) {
            if (this.textColorPaint == null) {
                Paint paint2 = new Paint(1);
                this.textColorPaint = paint2;
                paint2.setXfermode(new PorterDuffXfermode(PorterDuff.Mode.SRC_IN));
            }
            this.textColorPaint.setColor(i);
            bieVar.M.drawRect(0.0f, 0.0f, bitmap.getWidth(), bitmap.getHeight(), this.textColorPaint);
        }
    }

    private int createProgram(String str, String str2, boolean z) {
        int h;
        int glCreateProgram;
        int h2;
        int glCreateProgram2;
        if (z) {
            int h3 = fo4.h(35633, str);
            if (h3 == 0 || (h2 = fo4.h(35632, str2)) == 0 || (glCreateProgram2 = GLES20.glCreateProgram()) == 0) {
                return 0;
            }
            GLES20.glAttachShader(glCreateProgram2, h3);
            GLES20.glAttachShader(glCreateProgram2, h2);
            GLES20.glLinkProgram(glCreateProgram2);
            int[] iArr = new int[1];
            GLES20.glGetProgramiv(glCreateProgram2, 35714, iArr, 0);
            if (iArr[0] == 1) {
                return glCreateProgram2;
            }
            GLES20.glDeleteProgram(glCreateProgram2);
            return 0;
        }
        int h4 = fo4.h(35633, str);
        if (h4 == 0 || (h = fo4.h(35632, str2)) == 0 || (glCreateProgram = GLES20.glCreateProgram()) == 0) {
            return 0;
        }
        GLES20.glAttachShader(glCreateProgram, h4);
        GLES20.glAttachShader(glCreateProgram, h);
        GLES20.glLinkProgram(glCreateProgram);
        int[] iArr2 = new int[1];
        GLES20.glGetProgramiv(glCreateProgram, 35714, iArr2, 0);
        if (iArr2[0] == 1) {
            return glCreateProgram;
        }
        GLES20.glDeleteProgram(glCreateProgram);
        return 0;
    }

    private void destroyCollagePart(int i, cie cieVar) {
        if (cieVar != null) {
            fo foVar = cieVar.u;
            if (foVar != null) {
                foVar.u();
                cieVar.u = null;
            }
            MediaCodecPlayer mediaCodecPlayer = cieVar.B;
            if (mediaCodecPlayer != null) {
                mediaCodecPlayer.release();
                cieVar.B = null;
            }
            SurfaceTexture surfaceTexture = cieVar.z;
            if (surfaceTexture != null) {
                surfaceTexture.release();
                cieVar.z = null;
            }
        }
    }

    private void drawBackground() {
        int i = this.NUM_GRADIENT_SHADER;
        if (i < 0) {
            if (this.backgroundPathIndex >= 0) {
                GLES20.glUseProgram(this.simpleShaderProgram);
                GLES20.glActiveTexture(33984);
                GLES20.glUniform1i(this.simpleSourceImageHandle, 0);
                GLES20.glEnableVertexAttribArray(this.simpleInputTexCoordHandle);
                GLES20.glVertexAttribPointer(this.simpleInputTexCoordHandle, 2, 5126, false, 8, (Buffer) this.textureBuffer);
                GLES20.glEnableVertexAttribArray(this.simplePositionHandle);
                drawTexture(true, this.paintTexture[this.backgroundPathIndex], -10000.0f, -10000.0f, -10000.0f, -10000.0f, 0.0f, false, false, -1);
                return;
            }
            return;
        }
        GLES20.glUseProgram(this.mProgram[i]);
        GLES20.glVertexAttribPointer(this.maPositionHandle[this.NUM_GRADIENT_SHADER], 2, 5126, false, 8, (Buffer) this.gradientVerticesBuffer);
        GLES20.glEnableVertexAttribArray(this.maPositionHandle[this.NUM_GRADIENT_SHADER]);
        GLES20.glVertexAttribPointer(this.maTextureHandle[this.NUM_GRADIENT_SHADER], 2, 5126, false, 8, (Buffer) this.gradientTextureBuffer);
        GLES20.glEnableVertexAttribArray(this.maTextureHandle[this.NUM_GRADIENT_SHADER]);
        GLES20.glUniformMatrix4fv(this.muSTMatrixHandle[this.NUM_GRADIENT_SHADER], 1, false, this.mSTMatrix, 0);
        GLES20.glUniformMatrix4fv(this.muMVPMatrixHandle[this.NUM_GRADIENT_SHADER], 1, false, this.mMVPMatrix, 0);
        GLES20.glUniform4f(this.gradientTopColorHandle, Color.red(this.gradientTopColor) / 255.0f, Color.green(this.gradientTopColor) / 255.0f, Color.blue(this.gradientTopColor) / 255.0f, Color.alpha(this.gradientTopColor) / 255.0f);
        GLES20.glUniform4f(this.gradientBottomColorHandle, Color.red(this.gradientBottomColor) / 255.0f, Color.green(this.gradientBottomColor) / 255.0f, Color.blue(this.gradientBottomColor) / 255.0f, Color.alpha(this.gradientBottomColor) / 255.0f);
        GLES20.glDrawArrays(5, 0, 4);
    }

    private void drawCollagePart(int i, cie cieVar, long j) {
        if (cieVar.B == null || !cieVar.b) {
            GLES20.glUseProgram(this.simpleShaderProgram);
            GLES20.glActiveTexture(33986);
            GLES20.glBindTexture(3553, this.collageTextures[i]);
            GLES20.glUniform1i(this.simpleSourceImageHandle, 2);
            GLES20.glEnableVertexAttribArray(this.simpleInputTexCoordHandle);
            GLES20.glVertexAttribPointer(this.simpleInputTexCoordHandle, 2, 5126, false, 8, (Buffer) cieVar.t);
            GLES20.glEnableVertexAttribArray(this.simplePositionHandle);
            GLES20.glVertexAttribPointer(this.simplePositionHandle, 2, 5126, false, 8, (Buffer) cieVar.s);
        } else {
            GLES20.glUseProgram(this.simpleShaderProgramOES);
            GLES20.glActiveTexture(33987);
            GLES20.glBindTexture(36197, this.collageTextures[i]);
            GLES20.glUniform1i(this.simpleSourceImageHandleOES, 3);
            GLES20.glEnableVertexAttribArray(this.simpleInputTexCoordHandleOES);
            GLES20.glVertexAttribPointer(this.simpleInputTexCoordHandleOES, 2, 5126, false, 8, (Buffer) cieVar.t);
            GLES20.glEnableVertexAttribArray(this.simplePositionHandleOES);
            GLES20.glVertexAttribPointer(this.simplePositionHandleOES, 2, 5126, false, 8, (Buffer) cieVar.s);
        }
        GLES20.glDrawArrays(5, 0, 4);
    }

    private void drawEntity(bie bieVar, int i, long j) {
        bie bieVar2;
        float f;
        Bitmap bitmap;
        long j2;
        long j3;
        if (bieVar.a == 11) {
            long j4 = j / 1000000;
            if (j4 < bieVar.V || j4 >= bieVar.W) {
                Bitmap bitmap2 = bieVar.G;
                if (bitmap2 == null || j4 < bieVar.W) {
                    return;
                }
                bitmap2.recycle();
                bieVar.G = null;
                return;
            }
            if (bieVar.G == null) {
                try {
                    initTextEntity(bieVar);
                } catch (Throwable th) {
                    lk4.g(th, true);
                    return;
                }
            }
            if (bieVar.X != null) {
                View view = bieVar.I;
                if ((view instanceof b14) && bieVar.J != null && bieVar.G != null) {
                    b14 b14Var = (b14) view;
                    if (b14Var.B(j4)) {
                        bieVar.G.eraseColor(0);
                        b14Var.draw(bieVar.J);
                    }
                }
            }
        }
        RLottieNative rLottieNative = bieVar.D;
        if (rLottieNative != null) {
            Bitmap bitmap3 = bieVar.G;
            if (bitmap3 == null || bieVar.Y <= 0 || bieVar.Z <= 0) {
                return;
            }
            rLottieNative.c((int) bieVar.E, bitmap3, true);
            applyRoundRadius(bieVar, bieVar.G, (bieVar.b & 8) != 0 ? i : 0);
            GLES20.glBindTexture(3553, this.stickerTexture[0]);
            GLUtils.texImage2D(3553, 0, bieVar.G, 0);
            float f2 = bieVar.E + bieVar.F;
            bieVar.E = f2;
            if (f2 >= bieVar.D.a[0]) {
                bieVar.E = 0.0f;
            }
            drawTexture(false, this.stickerTexture[0], bieVar.c, bieVar.d, bieVar.f, bieVar.g, bieVar.e, (bieVar.b & 2) != 0);
            return;
        }
        if (bieVar.K == null) {
            if (bieVar.G != null) {
                GLES20.glBindTexture(3553, this.stickerTexture[0]);
                GLUtils.texImage2D(3553, 0, bieVar.G, 0);
                int i2 = this.stickerTexture[0];
                float f3 = bieVar.c;
                float f4 = bieVar.h;
                float f5 = f3 - (f4 / 2.0f);
                float f6 = bieVar.d;
                float f7 = bieVar.i;
                drawTexture(false, i2, f5, f6 - (f7 / 2.0f), bieVar.f + f4, f7 + bieVar.g, bieVar.e, bieVar.a == 2 && (bieVar.b & 2) != 0);
            }
            ArrayList arrayList = bieVar.k;
            if (arrayList == null || arrayList.isEmpty()) {
                return;
            }
            for (int i3 = 0; i3 < bieVar.k.size(); i3++) {
                aie aieVar = (aie) bieVar.k.get(i3);
                if (aieVar != null && (bieVar2 = aieVar.b) != null) {
                    drawEntity(bieVar2, bieVar.l, j);
                }
            }
            return;
        }
        float f8 = bieVar.E;
        int i4 = (int) f8;
        float f9 = 1.0f;
        if (bieVar.a == 5) {
            if (this.isPhoto) {
                j3 = bieVar.U;
                j2 = 0;
            } else {
                j2 = bieVar.R;
                j3 = (bieVar.T - bieVar.S) + j2;
            }
            long j5 = j / 1000000;
            if (j5 < j2) {
                f9 = c93.h.getInterpolation(Utilities.i(1.0f - ((j2 - j5) / 400.0f), 1.0f, 0.0f));
            } else if (j5 > j3) {
                f9 = c93.h.getInterpolation(Utilities.i(1.0f - ((j5 - j3) / 400.0f), 1.0f, 0.0f));
            }
            if (f9 > 0.0f) {
                long k = this.isPhoto ? Utilities.k(j5, bieVar.U, 0L) : Utilities.k((j5 - bieVar.R) + bieVar.S, bieVar.U, 0L);
                while (!bieVar.L) {
                    int[] iArr = bieVar.K.d;
                    f = 2.0f;
                    if (iArr[3] >= Math.min(k, iArr[4])) {
                        break;
                    }
                    fo foVar = bieVar.K;
                    int i5 = foVar.d[3];
                    foVar.r(false);
                    int i6 = bieVar.K.d[3];
                    if (i6 <= i5 && (i6 != 0 || i5 != 0)) {
                        bieVar.L = true;
                        break;
                    }
                }
            }
            f = 2.0f;
        } else {
            f = 2.0f;
            float f10 = f8 + bieVar.F;
            bieVar.E = f10;
            for (int i7 = (int) f10; i4 != i7; i7--) {
                bieVar.K.r(true);
            }
        }
        bo boVar = bieVar.K.w;
        Bitmap bitmap4 = boVar != null ? boVar.b : null;
        if (bitmap4 != null) {
            if (bieVar.a == 5) {
                if (this.roundBitmap == null) {
                    int min = Math.min(bitmap4.getWidth(), bitmap4.getHeight());
                    this.roundBitmap = Bitmap.createBitmap(min, min, Bitmap.Config.ARGB_8888);
                    this.roundCanvas = new Canvas(this.roundBitmap);
                }
                Bitmap bitmap5 = this.roundBitmap;
                if (bitmap5 != null) {
                    bitmap5.eraseColor(0);
                    this.roundCanvas.save();
                    Path path = this.roundClipPath;
                    if (path == null) {
                        path = new Path();
                        this.roundClipPath = path;
                    }
                    path.rewind();
                    this.roundClipPath.addCircle(this.roundBitmap.getWidth() / f, this.roundBitmap.getHeight() / f, (this.roundBitmap.getWidth() / f) * f9, Path.Direction.CW);
                    this.roundCanvas.clipPath(this.roundClipPath);
                    int width = bitmap4.getWidth();
                    int height = bitmap4.getHeight();
                    Rect rect = this.roundSrc;
                    if (width >= height) {
                        rect.set((bitmap4.getWidth() - bitmap4.getHeight()) / 2, 0, bitmap4.getWidth() - ((bitmap4.getWidth() - bitmap4.getHeight()) / 2), bitmap4.getHeight());
                    } else {
                        rect.set(0, (bitmap4.getHeight() - bitmap4.getWidth()) / 2, bitmap4.getWidth(), bitmap4.getHeight() - ((bitmap4.getHeight() - bitmap4.getWidth()) / 2));
                    }
                    this.roundDst.set(0.0f, 0.0f, this.roundBitmap.getWidth(), this.roundBitmap.getHeight());
                    this.roundCanvas.drawBitmap(bitmap4, this.roundSrc, this.roundDst, (Paint) null);
                    this.roundCanvas.restore();
                }
                bitmap = this.roundBitmap;
            } else {
                if (this.stickerCanvas == null && this.stickerBitmap != null) {
                    this.stickerCanvas = new Canvas(this.stickerBitmap);
                    if (this.stickerBitmap.getHeight() != bitmap4.getHeight() || this.stickerBitmap.getWidth() != bitmap4.getWidth()) {
                        this.stickerCanvas.scale(this.stickerBitmap.getWidth() / bitmap4.getWidth(), this.stickerBitmap.getHeight() / bitmap4.getHeight());
                    }
                }
                Bitmap bitmap6 = this.stickerBitmap;
                if (bitmap6 != null) {
                    bitmap6.eraseColor(0);
                    this.stickerCanvas.drawBitmap(bitmap4, 0.0f, 0.0f, (Paint) null);
                    applyRoundRadius(bieVar, this.stickerBitmap, (bieVar.b & 8) != 0 ? i : 0);
                }
                bitmap = this.stickerBitmap;
            }
            if (bitmap != null) {
                GLES20.glBindTexture(3553, this.stickerTexture[0]);
                GLUtils.texImage2D(3553, 0, bitmap, 0);
                drawTexture(false, this.stickerTexture[0], bieVar.c, bieVar.d, bieVar.f, bieVar.g, bieVar.e, (bieVar.b & 2) != 0);
            }
        }
    }

    private void drawTexture(boolean z, int i, float f, float f2, float f3, float f4, float f5, boolean z2, boolean z3, int i2) {
        if (!this.blendEnabled) {
            GLES20.glEnable(3042);
            GLES20.glBlendFunc(1, 771);
            this.blendEnabled = true;
        }
        float[] fArr = this.bitmapData;
        if (f <= -10000.0f) {
            fArr[0] = -1.0f;
            fArr[1] = 1.0f;
            fArr[2] = 1.0f;
            fArr[3] = 1.0f;
            fArr[4] = -1.0f;
            fArr[5] = -1.0f;
            fArr[6] = 1.0f;
            fArr[7] = -1.0f;
        } else {
            float f6 = (f * 2.0f) - 1.0f;
            float f7 = ((1.0f - f2) * 2.0f) - 1.0f;
            fArr[0] = f6;
            fArr[1] = f7;
            float f8 = (f3 * 2.0f) + f6;
            fArr[2] = f8;
            fArr[3] = f7;
            fArr[4] = f6;
            float f9 = f7 - (f4 * 2.0f);
            fArr[5] = f9;
            fArr[6] = f8;
            fArr[7] = f9;
        }
        float f10 = fArr[0];
        float f11 = fArr[2];
        float f12 = (f10 + f11) / 2.0f;
        if (z2) {
            fArr[2] = f10;
            fArr[0] = f11;
            float f13 = fArr[6];
            fArr[6] = fArr[4];
            fArr[4] = f13;
        }
        if (f5 != 0.0f) {
            float f14 = this.transformedWidth / this.transformedHeight;
            float f15 = (fArr[5] + fArr[1]) / 2.0f;
            int i3 = 0;
            for (int i4 = 4; i3 < i4; i4 = 4) {
                float[] fArr2 = this.bitmapData;
                int i5 = i3 << 1;
                int i6 = i5 + 1;
                double d = fArr2[i5] - f12;
                double d2 = f5;
                double d3 = (fArr2[i6] - f15) / f14;
                fArr2[i5] = ((float) ((Math.cos(d2) * d) - (Math.sin(d2) * d3))) + f12;
                this.bitmapData[i6] = (((float) g09.d(d2, d3, d * Math.sin(d2))) * f14) + f15;
                i3++;
            }
        }
        this.bitmapVerticesBuffer.put(this.bitmapData).position(0);
        GLES20.glVertexAttribPointer(this.simplePositionHandle, 2, 5126, false, 8, (Buffer) (z3 ? this.verticesBuffer : this.bitmapVerticesBuffer));
        GLES20.glEnableVertexAttribArray(this.simpleInputTexCoordHandle);
        GLES20.glVertexAttribPointer(this.simpleInputTexCoordHandle, 2, 5126, false, 8, (Buffer) (z3 ? this.croppedTextureBuffer : this.textureBuffer));
        if (z) {
            GLES20.glBindTexture(3553, i);
        }
        GLES20.glDrawArrays(5, 0, 4);
    }

    private FloatBuffer floats(float[] fArr) {
        FloatBuffer m = w50.m(ByteBuffer.allocateDirect(fArr.length << 2));
        m.put(fArr).position(0);
        return m;
    }

    private void initCollagePart(int i, cie cieVar) {
        MediaCodecPlayer mediaCodecPlayer;
        AtomicInteger atomicInteger = new AtomicInteger(cieVar.l);
        AtomicInteger atomicInteger2 = new AtomicInteger(cieVar.m);
        AtomicInteger atomicInteger3 = new AtomicInteger(0);
        boolean z = cieVar.b;
        int[] iArr = this.collageTextures;
        if (z) {
            GLES20.glBindTexture(36197, iArr[i]);
            GLES20.glTexParameteri(36197, 10241, 9728);
            GLES20.glTexParameteri(36197, 10240, 9728);
            GLES20.glTexParameteri(36197, 10242, 33071);
            GLES20.glTexParameteri(36197, 10243, 33071);
            SurfaceTexture surfaceTexture = new SurfaceTexture(this.collageTextures[i]);
            cieVar.z = surfaceTexture;
            surfaceTexture.setDefaultBufferSize(cieVar.l, cieVar.m);
            try {
                mediaCodecPlayer = new MediaCodecPlayer(cieVar.d, new Surface(cieVar.z));
                cieVar.B = mediaCodecPlayer;
            } catch (Exception e) {
                lk4.g(e, true);
                cieVar.B = null;
                mediaCodecPlayer = null;
            }
            if (mediaCodecPlayer != null) {
                atomicInteger.set(mediaCodecPlayer.getOrientedWidth());
                atomicInteger2.set(cieVar.B.getOrientedHeight());
                atomicInteger3.set(cieVar.B.getOrientation());
            } else {
                cieVar.z.release();
                cieVar.z = null;
                GLES20.glDeleteTextures(1, this.collageTextures, i);
                GLES20.glGenTextures(1, this.collageTextures, i);
                GLES20.glBindTexture(3553, this.collageTextures[i]);
                GLES20.glTexParameteri(3553, 10241, 9729);
                GLES20.glTexParameteri(3553, 10240, 9729);
                GLES20.glTexParameteri(3553, 10242, 33071);
                GLES20.glTexParameteri(3553, 10243, 33071);
                fo foVar = new fo(new File(cieVar.d), true, 0L, 0, null, null, null, 0L, aee.w0, true, 512, 512, null, 0, true);
                cieVar.u = foVar;
                if (foVar.y && foVar.i0) {
                    zq4.h("Failed to decode with ffmpeg software codecs");
                    return;
                }
                cieVar.v = 1000.0f / foVar.d[5];
                Bitmap r = foVar.r(false);
                if (r != null) {
                    GLUtils.texImage2D(3553, 0, r, 0);
                }
                atomicInteger.set(cieVar.u.getIntrinsicWidth());
                atomicInteger2.set(cieVar.u.getIntrinsicHeight());
                atomicInteger3.set(cieVar.u.d[2]);
            }
        } else {
            GLES20.glBindTexture(3553, iArr[i]);
            GLES20.glTexParameteri(3553, 10241, 9729);
            GLES20.glTexParameteri(3553, 10240, 9729);
            GLES20.glTexParameteri(3553, 10242, 33071);
            GLES20.glTexParameteri(3553, 10243, 33071);
            BitmapFactory.Options options = new BitmapFactory.Options();
            options.inMutable = true;
            Bitmap decodeFile = BitmapFactory.decodeFile(cieVar.d, options);
            Pair P0 = an.P0(cieVar.d);
            if (((Integer) P0.first).intValue() != 0 || ((Integer) P0.second).intValue() != 0) {
                android.graphics.Matrix matrix = new android.graphics.Matrix();
                if (((Integer) P0.second).intValue() != 0) {
                    matrix.postScale(((Integer) P0.second).intValue() == 1 ? -1.0f : 1.0f, ((Integer) P0.second).intValue() != 2 ? 1.0f : -1.0f);
                }
                if (((Integer) P0.first).intValue() != 0) {
                    matrix.postRotate(((Integer) P0.first).intValue());
                }
                decodeFile = Bitmap.createBitmap(decodeFile, 0, 0, decodeFile.getWidth(), decodeFile.getHeight(), matrix, true);
            }
            Bitmap bitmap = decodeFile;
            GLUtils.texImage2D(3553, 0, bitmap, 0);
            atomicInteger.set(bitmap.getWidth());
            atomicInteger2.set(bitmap.getHeight());
        }
        float a = cieVar.r.a(2.0f) - 1.0f;
        float f = -(((2.0f / r7.a.c) * r7.c) - 1.0f);
        float b = cieVar.r.b(2.0f) - 1.0f;
        float f2 = -(((2.0f / r9.a.c) * r9.c) - 1.0f);
        float a2 = cieVar.r.a(2.0f) - 1.0f;
        float f3 = -(((2.0f / r11.a.c) * (r11.c + 1)) - 1.0f);
        float b2 = cieVar.r.b(2.0f) - 1.0f;
        hp2 hp2Var = cieVar.r;
        int i2 = hp2Var.a.c;
        int i3 = hp2Var.c;
        float[] fArr = {a, f, b, f2, a2, f3, b2, -(((2.0f / i2) * (i3 + 1)) - 1.0f)};
        float f4 = this.transformedWidth / r15.d[i3];
        float f5 = this.transformedHeight / i2;
        int i4 = atomicInteger.get();
        int i5 = atomicInteger2.get();
        int i6 = atomicInteger3.get();
        float f6 = i4;
        float f7 = i5;
        float max = 1.0f / Math.max(f4 / f6, f5 / f7);
        float f8 = ((f4 * max) / f6) / 2.0f;
        float f9 = ((f5 * max) / f7) / 2.0f;
        if ((i6 / 90) % 2 == 1) {
            f9 = f8;
            f8 = f9;
        }
        float f10 = 0.5f - f8;
        float f11 = 0.5f - f9;
        float f12 = f8 + 0.5f;
        float f13 = f9 + 0.5f;
        float[] fArr2 = {f10, f11, f12, f11, f10, f13, f12, f13};
        while (i6 > 0) {
            float f14 = fArr2[0];
            float f15 = fArr2[1];
            fArr2[0] = fArr2[4];
            fArr2[1] = fArr2[5];
            fArr2[4] = fArr2[6];
            fArr2[5] = fArr2[7];
            fArr2[6] = fArr2[2];
            fArr2[7] = fArr2[3];
            fArr2[2] = f14;
            fArr2[3] = f15;
            i6 -= 90;
        }
        while (i6 < 0) {
            float f16 = fArr2[0];
            float f17 = fArr2[1];
            fArr2[0] = fArr2[2];
            fArr2[1] = fArr2[3];
            fArr2[2] = fArr2[6];
            fArr2[3] = fArr2[7];
            fArr2[6] = fArr2[4];
            fArr2[7] = fArr2[5];
            fArr2[4] = f16;
            fArr2[5] = f17;
            i6 += 90;
        }
        cieVar.s = floats(fArr);
        cieVar.t = floats(fArr2);
    }

    private void initLinkEntity(bie bieVar) {
        fj6 fj6Var = new fj6(org.telegram.messenger.a.b, bieVar.Q);
        fj6Var.b0 = true;
        fj6Var.b(aee.w0, bieVar.a0, false);
        boolean e = fj6Var.e();
        byte b = bieVar.b;
        if (e) {
            fj6Var.setPreviewType(b);
        } else {
            fj6Var.c(b, bieVar.l);
        }
        int i = bieVar.q;
        int i2 = fj6Var.f;
        fj6Var.setMaxWidth(i + i2 + i2);
        fj6Var.measure(View.MeasureSpec.makeMeasureSpec(bieVar.q, TLObject.FLAG_30), View.MeasureSpec.makeMeasureSpec(bieVar.r, TLObject.FLAG_30));
        fj6Var.layout(0, 0, bieVar.q, bieVar.r);
        float f = bieVar.f * this.transformedWidth;
        int i3 = bieVar.q;
        float f2 = f / i3;
        bieVar.G = Bitmap.createBitmap(((int) (i3 * f2)) + 16, ((int) (bieVar.r * f2)) + 16, Bitmap.Config.ARGB_8888);
        Canvas canvas = new Canvas(bieVar.G);
        canvas.translate(8.0f, 8.0f);
        canvas.scale(f2, f2);
        fj6Var.draw(canvas);
        float f3 = 16.0f * f2;
        bieVar.h = f3 / this.transformedWidth;
        bieVar.i = f3 / this.transformedHeight;
    }

    private void initLocationEntity(bie bieVar) {
        float f;
        byte b = bieVar.a;
        mq6 mq6Var = new mq6(org.telegram.messenger.a.b, bieVar.Q);
        mq6Var.setIsVideo(true);
        mq6Var.setText(bieVar.j);
        mq6Var.e(bieVar.b, bieVar.l);
        if (bieVar.P != null && bieVar.k.isEmpty()) {
            mq6Var.d(aee.w0, bieVar.P.c);
        }
        mq6Var.setMaxWidth(bieVar.q);
        if (bieVar.k.size() == 1) {
            mq6Var.y = true;
            mq6Var.c = true;
            mq6Var.requestLayout();
        }
        mq6Var.measure(View.MeasureSpec.makeMeasureSpec(bieVar.q, TLObject.FLAG_30), View.MeasureSpec.makeMeasureSpec(bieVar.r, TLObject.FLAG_30));
        mq6Var.layout(0, 0, bieVar.q, bieVar.r);
        float f2 = bieVar.f * this.transformedWidth;
        float f3 = bieVar.q;
        float f4 = f2 / f3;
        bieVar.G = Bitmap.createBitmap(((int) (f3 * f4)) + 16, ((int) (bieVar.r * f4)) + 16, Bitmap.Config.ARGB_8888);
        Canvas canvas = new Canvas(bieVar.G);
        canvas.translate(8.0f, 8.0f);
        canvas.scale(f4, f4);
        mq6Var.draw(canvas);
        float f5 = 16.0f * f4;
        bieVar.h = f5 / this.transformedWidth;
        bieVar.i = f5 / this.transformedHeight;
        if (bieVar.k.size() == 1) {
            aie aieVar = (aie) bieVar.k.get(0);
            bie bieVar2 = new bie();
            aieVar.b = bieVar2;
            bieVar2.j = aieVar.a;
            bieVar2.b = aieVar.c;
            RectF rectF = new RectF();
            float f6 = mq6Var.M;
            float f7 = mq6Var.d.left + 2.25f;
            float f8 = mq6Var.H;
            float f9 = mq6Var.N;
            float f10 = mq6Var.R;
            float f11 = f8 * 21.33f;
            rectF.set((f7 * f8) + f6, wr1.x(f10, f11, 2.0f, f9), uwb.f(f7, 21.33f, f8, f6), jl4.x(f11, f10, 2.0f, f9));
            float centerX = ((rectF.centerX() / bieVar.q) * bieVar.f) + bieVar.c;
            float f12 = bieVar.d;
            float centerY = rectF.centerY() / bieVar.r;
            float f13 = bieVar.g;
            float f14 = (centerY * f13) + f12;
            if (bieVar.e != 0.0f) {
                float f15 = (bieVar.f / 2.0f) + bieVar.c;
                float f16 = (f13 / 2.0f) + bieVar.d;
                float f17 = this.transformedWidth / this.transformedHeight;
                double d = centerX - f15;
                double d2 = (f14 - f16) / f17;
                f = 2.0f;
                float cos = ((float) ((Math.cos(-r2) * d) - (Math.sin(-bieVar.e) * d2))) + f15;
                f14 = (((float) g09.d(-bieVar.e, d2, Math.sin(-bieVar.e) * d)) * f17) + f16;
                centerX = cos;
            } else {
                f = 2.0f;
            }
            aieVar.b.f = (rectF.width() / bieVar.q) * bieVar.f;
            aieVar.b.g = (rectF.height() / bieVar.r) * bieVar.g;
            bie bieVar3 = aieVar.b;
            float f18 = bieVar3.f * 1.2f;
            bieVar3.f = f18;
            float f19 = bieVar3.g * 1.2f;
            bieVar3.g = f19;
            bieVar3.c = centerX - (f18 / f);
            bieVar3.d = f14 - (f19 / f);
            bieVar3.e = bieVar.e;
            initStickerEntity(bieVar3);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void initStickerEntity(bie bieVar) {
        x07 x07Var;
        int i = (int) (bieVar.f * this.transformedWidth);
        bieVar.Y = i;
        int i2 = (int) (bieVar.g * this.transformedHeight);
        bieVar.Z = i2;
        int i3 = 512;
        if (i > 512) {
            i2 = (int) ((i2 / i) * 512.0f);
            bieVar.Z = i2;
            bieVar.Y = 512;
            i = 512;
        }
        if (i2 > 512) {
            i = (int) ((i / i2) * 512.0f);
            bieVar.Y = i;
            bieVar.Z = 512;
        } else {
            i3 = i2;
        }
        byte b = bieVar.b;
        if ((b & 1) != 0) {
            if (i <= 0 || i3 <= 0) {
                return;
            }
            bieVar.G = Bitmap.createBitmap(i, i3, Bitmap.Config.ARGB_8888);
            RLottieNative a = RLottieNative.a(bieVar.j, null, null, null, 0, null);
            bieVar.D = a;
            bieVar.F = a != null ? a.a[1] / this.videoFps : 0.0f;
            return;
        }
        if ((b & 4) != 0) {
            bieVar.L = false;
            fo foVar = new fo(new File(bieVar.j), true, 0L, 0, null, null, null, 0L, aee.w0, true, 512, 512, null, 0, true);
            bieVar.K = foVar;
            bieVar.F = foVar.d[5] / this.videoFps;
            bieVar.E = 1.0f;
            foVar.r(true);
            return;
        }
        String str = bieVar.j;
        if (!TextUtils.isEmpty(bieVar.t) && (bieVar.b & 16) != 0) {
            str = bieVar.t;
        }
        BitmapFactory.Options options = new BitmapFactory.Options();
        if (bieVar.a == 2) {
            options.inMutable = true;
        }
        Bitmap decodeFile = BitmapFactory.decodeFile(str, options);
        bieVar.G = decodeFile;
        if (decodeFile != null && (x07Var = bieVar.u) != null) {
            decodeFile = Bitmap.createBitmap((int) Math.max(1.0f, x07Var.e * decodeFile.getWidth()), (int) Math.max(1.0f, bieVar.u.f * bieVar.G.getHeight()), Bitmap.Config.ARGB_8888);
            Canvas canvas = new Canvas(decodeFile);
            canvas.translate(decodeFile.getWidth() / 2.0f, decodeFile.getHeight() / 2.0f);
            canvas.rotate(-bieVar.u.z);
            int width = bieVar.G.getWidth();
            int height = bieVar.G.getHeight();
            x07 x07Var2 = bieVar.u;
            if (((x07Var2.z + x07Var2.k) / 90) % 2 == 1) {
                width = bieVar.G.getHeight();
                height = bieVar.G.getWidth();
            }
            x07 x07Var3 = bieVar.u;
            float f = x07Var3.e;
            float f2 = x07Var3.f;
            float f3 = width;
            float f4 = height;
            canvas.clipRect(((-width) * f) / 2.0f, ((-height) * f2) / 2.0f, (f * f3) / 2.0f, (f2 * f4) / 2.0f);
            float f5 = bieVar.u.c;
            canvas.scale(f5, f5);
            x07 x07Var4 = bieVar.u;
            canvas.translate(x07Var4.a * f3, x07Var4.b * f4);
            canvas.rotate(bieVar.u.d + r10.k);
            if (bieVar.u.l) {
                canvas.scale(-1.0f, 1.0f);
            }
            canvas.rotate(bieVar.u.z);
            canvas.translate((-bieVar.G.getWidth()) / 2.0f, (-bieVar.G.getHeight()) / 2.0f);
            canvas.drawBitmap(bieVar.G, 0.0f, 0.0f, (Paint) null);
            bieVar.G.recycle();
            bieVar.G = decodeFile;
        }
        if (bieVar.a != 2 || decodeFile == null) {
            if (decodeFile != null) {
                float width2 = decodeFile.getWidth() / bieVar.G.getHeight();
                if (width2 > 1.0f) {
                    float f6 = bieVar.g;
                    float f7 = f6 / width2;
                    bieVar.d = wr1.x(f6, f7, 2.0f, bieVar.d);
                    bieVar.g = f7;
                    return;
                }
                if (width2 < 1.0f) {
                    float f8 = bieVar.f;
                    float f9 = width2 * f8;
                    bieVar.c = wr1.x(f8, f9, 2.0f, bieVar.c);
                    bieVar.f = f9;
                    return;
                }
                return;
            }
            return;
        }
        bieVar.s = an.M(12.0f) / Math.min(bieVar.q, bieVar.r);
        Pair P0 = an.P0(bieVar.j);
        bieVar.e = (float) (bieVar.e - Math.toRadians(((Integer) P0.first).intValue()));
        if ((((Integer) P0.first).intValue() / 90) % 2 == 1) {
            float f10 = bieVar.c;
            float f11 = bieVar.f;
            float f12 = (f11 / 2.0f) + f10;
            float f13 = bieVar.d;
            float f14 = bieVar.g;
            float f15 = (f14 / 2.0f) + f13;
            float f16 = this.transformedWidth;
            float f17 = this.transformedHeight;
            float f18 = (f11 * f16) / f17;
            float f19 = (f14 * f17) / f16;
            bieVar.f = f19;
            bieVar.g = f18;
            bieVar.c = f12 - (f19 / 2.0f);
            bieVar.d = f15 - (f18 / 2.0f);
        }
        applyRoundRadius(bieVar, bieVar.G, 0);
    }

    private void initTextEntity(final bie bieVar) {
        int i;
        Typeface b;
        final b14 b14Var = new b14(org.telegram.messenger.a.b);
        b14Var.getPaint().setAntiAlias(true);
        b14Var.K = false;
        b14Var.setBackgroundColor(0);
        b14Var.setPadding(an.M(7.0f), an.M(7.0f), an.M(7.0f), an.M(7.0f));
        jb8 jb8Var = bieVar.n;
        if (jb8Var != null && (b = jb8Var.b()) != null) {
            b14Var.setTypeface(b);
        }
        b14Var.setTextSize(0, bieVar.m);
        SpannableString spannableString = new SpannableString(bieVar.j);
        ArrayList arrayList = bieVar.k;
        int size = arrayList.size();
        int i2 = 0;
        while (i2 < size) {
            int i3 = i2 + 1;
            final aie aieVar = (aie) arrayList.get(i2);
            if (aieVar.a != null) {
                bie bieVar2 = new bie();
                aieVar.b = bieVar2;
                bieVar2.j = aieVar.a;
                bieVar2.b = aieVar.c;
                ao aoVar = new ao(0L, 1.0f, b14Var.getPaint().getFontMetricsInt()) { // from class: org.telegram.messenger.video.TextureRenderer.1
                    @Override // ao, android.text.style.ReplacementSpan
                    public void draw(Canvas canvas, CharSequence charSequence, int i4, int i5, float f, int i6, int i7, int i8, Paint paint) {
                        super.draw(canvas, charSequence, i4, i5, f, i6, i7, i8, paint);
                        bie bieVar3 = bieVar;
                        float paddingLeft = ((((this.measuredSize / 2.0f) + (b14Var.getPaddingLeft() + f)) / bieVar3.q) * bieVar3.f) + bieVar.c;
                        float f2 = bieVar3.d;
                        bie bieVar4 = bieVar;
                        float paddingTop = (((i8 - i6) / 2.0f) + (b14Var.getPaddingTop() + i6)) / bieVar4.r;
                        float f3 = bieVar4.g;
                        float f4 = (paddingTop * f3) + f2;
                        if (bieVar4.e != 0.0f) {
                            float f5 = (bieVar4.f / 2.0f) + bieVar4.c;
                            float f6 = (f3 / 2.0f) + bieVar4.d;
                            float f7 = TextureRenderer.this.transformedWidth / TextureRenderer.this.transformedHeight;
                            double d = paddingLeft - f5;
                            double d2 = (f4 - f6) / f7;
                            paddingLeft = ((float) ((Math.cos(-bieVar.e) * d) - (Math.sin(-bieVar.e) * d2))) + f5;
                            f4 = (((float) g09.d(-bieVar.e, d2, Math.sin(-bieVar.e) * d)) * f7) + f6;
                        }
                        bie bieVar5 = aieVar.b;
                        float f8 = this.measuredSize;
                        bie bieVar6 = bieVar;
                        float f9 = (f8 / bieVar6.q) * bieVar6.f;
                        bieVar5.f = f9;
                        float f10 = (f8 / bieVar6.r) * bieVar6.g;
                        bieVar5.g = f10;
                        bieVar5.c = paddingLeft - (f9 / 2.0f);
                        bieVar5.d = f4 - (f10 / 2.0f);
                        bieVar5.e = bieVar6.e;
                        if (bieVar5.G == null) {
                            TextureRenderer.this.initStickerEntity(bieVar5);
                        }
                    }
                };
                int i4 = aieVar.offset;
                spannableString.setSpan(aoVar, i4, aieVar.length + i4, 33);
            }
            i2 = i3;
        }
        b14Var.setText(o24.m(spannableString, b14Var.getPaint().getFontMetricsInt(), false, null, 0));
        b14Var.setTextColor(bieVar.l);
        Editable text = b14Var.getText();
        if (text != null) {
            for (l24 l24Var : (l24[]) text.getSpans(0, text.length(), l24.class)) {
                l24Var.b = 0.85f;
            }
        }
        int i5 = bieVar.p;
        b14Var.setGravity(i5 != 1 ? i5 != 2 ? 19 : 21 : 17);
        int i6 = bieVar.p;
        if (i6 != 1) {
            boolean z = oo6.a0;
            i = (i6 == 2 ? !z : z) ? 3 : 2;
        } else {
            i = 4;
        }
        b14Var.setTextAlignment(i);
        b14Var.setHorizontallyScrolling(false);
        b14Var.setImeOptions(TLObject.FLAG_28);
        b14Var.setFocusableInTouchMode(true);
        b14Var.setInputType(b14Var.getInputType() | TLObject.FLAG_14);
        setBreakStrategy(b14Var);
        byte b2 = bieVar.b;
        if (b2 == 0) {
            b14Var.setFrameColor(bieVar.l);
            b14Var.setTextColor(an.B(bieVar.l) >= 0.721f ? -16777216 : -1);
        } else if (b2 == 1) {
            b14Var.setFrameColor(an.B(bieVar.l) >= 0.25f ? -1728053248 : -1711276033);
            b14Var.setTextColor(bieVar.l);
        } else if (b2 == 2) {
            b14Var.setFrameColor(an.B(bieVar.l) >= 0.25f ? -16777216 : -1);
            b14Var.setTextColor(bieVar.l);
        } else if (b2 == 3) {
            b14Var.setFrameColor(0);
            b14Var.setTextColor(bieVar.l);
        }
        if (bieVar.a == 11) {
            b14Var.setMaxLines(3);
            if1.v(b14Var, bieVar.b);
        }
        b14Var.measure(View.MeasureSpec.makeMeasureSpec(bieVar.q, TLObject.FLAG_30), View.MeasureSpec.makeMeasureSpec(bieVar.r, TLObject.FLAG_30));
        b14Var.layout(0, 0, bieVar.q, bieVar.r);
        bieVar.G = Bitmap.createBitmap(bieVar.q, bieVar.r, Bitmap.Config.ARGB_8888);
        Canvas canvas = new Canvas(bieVar.G);
        if (bieVar.a == 11 && bieVar.X != null) {
            b14Var.setTallFrame(true);
            b14Var.setSpokenWords(bieVar.X);
            b14Var.B(bieVar.V);
            bieVar.I = b14Var;
            bieVar.J = canvas;
        }
        b14Var.draw(canvas);
    }

    private boolean isCollage() {
        return this.collageParts != null;
    }

    private void stepCollagePart(int i, cie cieVar, long j) {
        fo foVar;
        float f;
        Bitmap r;
        long j2;
        long j3 = (j / 1000000) - cieVar.f;
        float f2 = cieVar.k;
        long j4 = cieVar.o;
        long k = Utilities.k(j3, (long) (f2 * j4), (long) (cieVar.j * j4));
        MediaCodecPlayer mediaCodecPlayer = cieVar.B;
        if (mediaCodecPlayer != null) {
            mediaCodecPlayer.ensure(k);
            cieVar.z.updateTexImage();
            return;
        }
        fo foVar2 = cieVar.u;
        if (foVar2 != null) {
            int i2 = foVar2.d[3];
            boolean z = i2 <= 0;
            if ((k < i2 || (z && k > 1000)) && foVar2.h0 != null) {
                foVar2.h0.g(k, true);
            }
            do {
                foVar = cieVar.u;
                int i3 = foVar.d[3];
                f = k;
                if ((cieVar.v * 2.0f) + i3 >= f) {
                    break;
                }
                j2 = i3;
                if (foVar.h0 != null) {
                    foVar.h0.c(null, false, foVar.k0, foVar.l0, false);
                }
                foVar = cieVar.u;
            } while (foVar.d[3] != j2);
            if ((z || f > foVar.d[3] - (cieVar.v / 2.0f)) && (r = foVar.r(false)) != null) {
                GLES20.glBindTexture(3553, this.collageTextures[i]);
                GLUtils.texImage2D(3553, 0, r, 0);
            }
        }
    }

    public void changeFragmentShader(String str, String str2, boolean z) {
        int createProgram;
        int createProgram2;
        String str3 = this.messageVideoMaskPath != null ? z ? VERTEX_SHADER_MASK_300 : VERTEX_SHADER_MASK : z ? VERTEX_SHADER_300 : VERTEX_SHADER;
        int i = this.NUM_EXTERNAL_SHADER;
        if (i >= 0 && i < this.mProgram.length && (createProgram2 = createProgram(str3, str, z)) != 0) {
            GLES20.glDeleteProgram(this.mProgram[this.NUM_EXTERNAL_SHADER]);
            this.mProgram[this.NUM_EXTERNAL_SHADER] = createProgram2;
            this.texSizeHandle = GLES20.glGetUniformLocation(createProgram2, "texSize");
        }
        int i2 = this.NUM_FILTER_SHADER;
        if (i2 < 0 || i2 >= this.mProgram.length || (createProgram = createProgram(str3, str2, z)) == 0) {
            return;
        }
        GLES20.glDeleteProgram(this.mProgram[this.NUM_FILTER_SHADER]);
        this.mProgram[this.NUM_FILTER_SHADER] = createProgram;
    }

    public void drawFrame(SurfaceTexture surfaceTexture, long j) {
        int i;
        int i2;
        int i3;
        float[] fArr;
        int i4;
        int i5;
        int i6;
        int i7;
        int i8;
        int i9;
        int i10;
        int[] iArr;
        if (this.isPhoto) {
            drawBackground();
            i3 = 3042;
            i6 = 0;
            i = 33985;
            i7 = 33984;
        } else {
            surfaceTexture.getTransformMatrix(this.mSTMatrix);
            if (z31.a && this.firstFrame) {
                StringBuilder sb = new StringBuilder();
                int i11 = 0;
                while (true) {
                    float[] fArr2 = this.mSTMatrix;
                    i = 33985;
                    if (i11 >= fArr2.length) {
                        break;
                    }
                    sb.append(fArr2[i11]);
                    sb.append(", ");
                    i11++;
                }
                lk4.b("stMatrix = " + ((Object) sb));
                this.firstFrame = false;
            } else {
                i = 33985;
            }
            if (this.blendEnabled) {
                GLES20.glDisable(3042);
                this.blendEnabled = false;
            }
            fo4 fo4Var = this.filterShaders;
            if (fo4Var != null) {
                fo4Var.P0 = this.mSTMatrix;
                fo4Var.W0 = false;
                GLES20.glViewport(0, 0, this.originalWidth, this.originalHeight);
                this.filterShaders.f();
                this.filterShaders.d();
                this.filterShaders.e();
                this.filterShaders.c();
                boolean b = this.filterShaders.b();
                GLES20.glBindFramebuffer(36160, 0);
                int i12 = this.transformedWidth;
                if (i12 != this.originalWidth || this.transformedHeight != this.originalHeight) {
                    GLES20.glViewport(0, 0, i12, this.transformedHeight);
                }
                int g = this.filterShaders.g(!b ? 1 : 0);
                int i13 = this.NUM_FILTER_SHADER;
                i3 = 3042;
                fArr = this.mSTMatrixIdentity;
                i4 = i13;
                i5 = g;
                i6 = b ? 1 : 0;
                i2 = 3553;
            } else {
                int i14 = this.mTextureID;
                int i15 = this.NUM_EXTERNAL_SHADER;
                i2 = 36197;
                i3 = 3042;
                fArr = this.mSTMatrix;
                i4 = i15;
                i5 = i14;
                i6 = 0;
            }
            drawBackground();
            i7 = 33984;
            GLES20.glUseProgram(this.mProgram[i4]);
            GLES20.glActiveTexture(33984);
            GLES20.glBindTexture(i2, i5);
            if (this.messageVideoMaskPath != null && this.videoMaskTexture != -1) {
                GLES20.glActiveTexture(i);
                GLES20.glBindTexture(3553, this.videoMaskTexture);
                GLES20.glUniform1i(this.maskTextureHandle[i4], 1);
            }
            GLES20.glVertexAttribPointer(this.maPositionHandle[i4], 2, 5126, false, 8, (Buffer) this.verticesBuffer);
            GLES20.glEnableVertexAttribArray(this.maPositionHandle[i4]);
            GLES20.glVertexAttribPointer(this.maTextureHandle[i4], 2, 5126, false, 8, (Buffer) (this.useMatrixForImagePath ? this.croppedTextureBuffer : this.renderTextureBuffer));
            GLES20.glEnableVertexAttribArray(this.maTextureHandle[i4]);
            if (this.messageVideoMaskPath != null && this.videoMaskTexture != -1) {
                GLES20.glVertexAttribPointer(this.mmTextureHandle[i4], 2, 5126, false, 8, (Buffer) this.maskTextureBuffer);
                GLES20.glEnableVertexAttribArray(this.mmTextureHandle[i4]);
            }
            int i16 = this.texSizeHandle;
            if (i16 != 0) {
                GLES20.glUniform2f(i16, this.transformedWidth, this.transformedHeight);
            }
            GLES20.glUniformMatrix4fv(this.muSTMatrixHandle[i4], 1, false, fArr, 0);
            GLES20.glUniformMatrix4fv(this.muMVPMatrixHandle[i4], 1, false, this.mMVPMatrix, 0);
            GLES20.glDrawArrays(5, 0, 4);
        }
        if (this.blur != null) {
            if (!this.blendEnabled) {
                GLES20.glEnable(i3);
                GLES20.glBlendFunc(1, 771);
                this.blendEnabled = true;
            }
            if (this.imagePath == null || (iArr = this.paintTexture) == null) {
                fo4 fo4Var2 = this.filterShaders;
                if (fo4Var2 != null) {
                    i8 = fo4Var2.g(i6 ^ 1);
                    fo4 fo4Var3 = this.filterShaders;
                    int i17 = fo4Var3.X0;
                    i10 = fo4Var3.Y0;
                    i9 = i17;
                } else {
                    i8 = -1;
                    i9 = 1;
                    i10 = 1;
                }
            } else {
                i8 = iArr[0];
                i9 = this.imageWidth;
                i10 = this.imageHeight;
            }
            if (i8 != -1) {
                this.blur.a(i8, i9, i10, null);
                GLES20.glViewport(0, 0, this.transformedWidth, this.transformedHeight);
                GLES20.glBindFramebuffer(36160, 0);
                GLES20.glUseProgram(this.blurShaderProgram);
                GLES20.glEnableVertexAttribArray(this.blurInputTexCoordHandle);
                GLES20.glVertexAttribPointer(this.blurInputTexCoordHandle, 2, 5126, false, 8, (Buffer) this.gradientTextureBuffer);
                GLES20.glEnableVertexAttribArray(this.blurPositionHandle);
                GLES20.glVertexAttribPointer(this.blurPositionHandle, 2, 5126, false, 8, (Buffer) this.blurVerticesBuffer);
                GLES20.glUniform1i(this.blurBlurImageHandle, 0);
                GLES20.glActiveTexture(i7);
                GLES20.glBindTexture(3553, this.blur.s[2]);
                GLES20.glUniform1i(this.blurMaskImageHandle, 1);
                GLES20.glActiveTexture(i);
                GLES20.glBindTexture(3553, this.blurTexture[0]);
                GLES20.glDrawArrays(5, 0, 4);
            }
        }
        if (isCollage()) {
            for (int i18 = 0; i18 < this.collageParts.size(); i18++) {
                stepCollagePart(i18, this.collageParts.get(i18), j);
                drawCollagePart(i18, this.collageParts.get(i18), j);
            }
        }
        if (this.isPhoto || this.paintTexture != null || this.stickerTexture != null) {
            GLES20.glUseProgram(this.simpleShaderProgram);
            GLES20.glActiveTexture(i7);
            GLES20.glUniform1i(this.simpleSourceImageHandle, 0);
            GLES20.glEnableVertexAttribArray(this.simpleInputTexCoordHandle);
            GLES20.glVertexAttribPointer(this.simpleInputTexCoordHandle, 2, 5126, false, 8, (Buffer) this.textureBuffer);
            GLES20.glEnableVertexAttribArray(this.simplePositionHandle);
        }
        if (this.imagePathIndex >= 0 && !isCollage()) {
            drawTexture(true, this.paintTexture[this.imagePathIndex], -10000.0f, -10000.0f, -10000.0f, -10000.0f, 0.0f, false, this.useMatrixForImagePath && this.isPhoto, -1);
        }
        int i19 = this.paintPathIndex;
        if (i19 >= 0) {
            drawTexture(true, this.paintTexture[i19], -10000.0f, -10000.0f, -10000.0f, -10000.0f, 0.0f, false, false, -1);
        }
        int i20 = this.messagePathIndex;
        if (i20 >= 0) {
            drawTexture(true, this.paintTexture[i20], -10000.0f, -10000.0f, -10000.0f, -10000.0f, 0.0f, false, false, -1);
        }
        if (this.stickerTexture != null) {
            int size = this.mediaEntities.size();
            for (int i21 = 0; i21 < size; i21++) {
                drawEntity(this.mediaEntities.get(i21), this.mediaEntities.get(i21).l, j);
            }
        }
    }

    public int getTextureId() {
        return this.mTextureID;
    }

    public void release() {
        ArrayList<bie> arrayList = this.mediaEntities;
        if (arrayList != null) {
            int size = arrayList.size();
            for (int i = 0; i < size; i++) {
                bie bieVar = this.mediaEntities.get(i);
                RLottieNative rLottieNative = bieVar.D;
                if (rLottieNative != null) {
                    rLottieNative.d();
                }
                fo foVar = bieVar.K;
                if (foVar != null) {
                    foVar.u();
                }
                View view = bieVar.I;
                if (view instanceof r04) {
                    r04 r04Var = (r04) view;
                    ao.release(r04Var, r04Var.I);
                }
                Bitmap bitmap = bieVar.G;
                if (bitmap != null) {
                    bitmap.recycle();
                    bieVar.G = null;
                }
            }
        }
        ArrayList<cie> arrayList2 = this.collageParts;
        if (arrayList2 != null) {
            int size2 = arrayList2.size();
            int i2 = 0;
            while (i2 < size2) {
                arrayList2.get(i2);
                i2++;
                for (int i3 = 0; i3 < this.collageParts.size(); i3++) {
                    destroyCollagePart(i3, this.collageParts.get(i3));
                }
            }
        }
    }

    public void setBreakStrategy(b14 b14Var) {
        b14Var.setBreakStrategy(0);
    }

    /* JADX WARN: Removed duplicated region for block: B:12:0x0036  */
    /* JADX WARN: Removed duplicated region for block: B:18:0x00ac A[SYNTHETIC] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public void surfaceCreated() {
        int i;
        String str;
        int i2;
        int i3;
        x07 x07Var;
        String str2;
        int i4 = 0;
        int i5 = 0;
        while (true) {
            int[] iArr = this.mProgram;
            String str3 = null;
            if (i5 >= iArr.length) {
                break;
            }
            int i6 = this.NUM_EXTERNAL_SHADER;
            String str4 = VERTEX_SHADER_MASK;
            String str5 = VERTEX_SHADER;
            if (i5 == i6) {
                if (this.messageVideoMaskPath != null) {
                    str2 = FRAGMENT_EXTERNAL_MASK_SHADER;
                    str3 = str2;
                    str5 = str4;
                    if (str3 != null) {
                        iArr[i5] = createProgram(str5, str3, false);
                        this.maPositionHandle[i5] = GLES20.glGetAttribLocation(this.mProgram[i5], "aPosition");
                        this.maTextureHandle[i5] = GLES20.glGetAttribLocation(this.mProgram[i5], "aTextureCoord");
                        this.mmTextureHandle[i5] = GLES20.glGetAttribLocation(this.mProgram[i5], "mTextureCoord");
                        this.muMVPMatrixHandle[i5] = GLES20.glGetUniformLocation(this.mProgram[i5], "uMVPMatrix");
                        this.muSTMatrixHandle[i5] = GLES20.glGetUniformLocation(this.mProgram[i5], "uSTMatrix");
                        this.maskTextureHandle[i5] = GLES20.glGetUniformLocation(this.mProgram[i5], "sMask");
                        if (i5 == this.NUM_GRADIENT_SHADER) {
                            this.gradientTopColorHandle = GLES20.glGetUniformLocation(this.mProgram[i5], "gradientTopColor");
                            this.gradientBottomColorHandle = GLES20.glGetUniformLocation(this.mProgram[i5], "gradientBottomColor");
                        }
                    }
                    i5++;
                } else {
                    str2 = FRAGMENT_EXTERNAL_SHADER;
                    str4 = VERTEX_SHADER;
                    str3 = str2;
                    str5 = str4;
                    if (str3 != null) {
                    }
                    i5++;
                }
            } else if (i5 != this.NUM_FILTER_SHADER) {
                if (i5 == this.NUM_GRADIENT_SHADER) {
                    str3 = GRADIENT_FRAGMENT_SHADER;
                }
                if (str3 != null) {
                }
                i5++;
            } else if (this.messageVideoMaskPath != null) {
                str2 = FRAGMENT_MASK_SHADER;
                str3 = str2;
                str5 = str4;
                if (str3 != null) {
                }
                i5++;
            } else {
                str2 = FRAGMENT_SHADER;
                str4 = VERTEX_SHADER;
                str3 = str2;
                str5 = str4;
                if (str3 != null) {
                }
                i5++;
            }
        }
        int[] iArr2 = new int[1];
        GLES20.glGenTextures(1, iArr2, 0);
        int i7 = iArr2[0];
        this.mTextureID = i7;
        GLES20.glBindTexture(36197, i7);
        GLES20.glTexParameteri(36197, 10241, 9729);
        GLES20.glTexParameteri(36197, 10240, 9729);
        GLES20.glTexParameteri(36197, 10242, 33071);
        GLES20.glTexParameteri(36197, 10243, 33071);
        if (this.messageVideoMaskPath != null) {
            try {
                GLES20.glGenTextures(1, iArr2, 0);
                int i8 = iArr2[0];
                this.videoMaskTexture = i8;
                GLES20.glBindTexture(3553, i8);
                GLES20.glTexParameteri(3553, 10241, 9729);
                GLES20.glTexParameteri(3553, 10240, 9729);
                GLES20.glTexParameteri(3553, 10242, 33071);
                GLES20.glTexParameteri(3553, 10243, 33071);
                Bitmap decodeFile = BitmapFactory.decodeFile(this.messageVideoMaskPath);
                GLUtils.texImage2D(3553, 0, decodeFile, 0);
                decodeFile.recycle();
            } catch (Exception e) {
                lk4.g(e, true);
                this.videoMaskTexture = -1;
            }
        }
        if (this.blurPath != null && (x07Var = this.cropState) != null && x07Var.B != null) {
            uo0 uo0Var = new uo0();
            this.blur = uo0Var;
            if (uo0Var.b(this.transformedWidth / this.transformedHeight, 0)) {
                uo0 uo0Var2 = this.blur;
                int i9 = this.gradientTopColor;
                int i10 = this.gradientBottomColor;
                uo0Var2.l = i9;
                uo0Var2.m = i10;
                android.graphics.Matrix matrix = new android.graphics.Matrix();
                matrix.postScale(this.originalWidth, this.originalHeight);
                matrix.postConcat(this.cropState.B);
                matrix.postScale(1.0f / this.transformedWidth, 1.0f / this.transformedHeight);
                android.graphics.Matrix matrix2 = new android.graphics.Matrix();
                matrix.invert(matrix2);
                this.blur.c(matrix2);
            } else {
                this.blur = null;
            }
            Bitmap decodeFile2 = BitmapFactory.decodeFile(this.blurPath);
            if (decodeFile2 != null) {
                int[] iArr3 = new int[1];
                this.blurTexture = iArr3;
                GLES20.glGenTextures(1, iArr3, 0);
                GLES20.glBindTexture(3553, this.blurTexture[0]);
                GLES20.glTexParameteri(3553, 10241, 9729);
                GLES20.glTexParameteri(3553, 10240, 9729);
                GLES20.glTexParameteri(3553, 10242, 33071);
                GLES20.glTexParameteri(3553, 10243, 33071);
                GLUtils.texImage2D(3553, 0, decodeFile2, 0);
                decodeFile2.recycle();
            } else {
                this.blur = null;
            }
            if (this.blur != null) {
                int h = fo4.h(35633, "attribute vec4 position;attribute vec2 inputTexCoord;varying vec2 vTextureCoord;void main() {gl_Position = position;vTextureCoord = inputTexCoord;}");
                int h2 = fo4.h(35632, "varying highp vec2 vTextureCoord;uniform sampler2D blurImage;uniform sampler2D maskImage;void main() {gl_FragColor = texture2D(blurImage, vTextureCoord) * texture2D(maskImage, vTextureCoord).a;}");
                if (h == 0 || h2 == 0) {
                    this.blur = null;
                } else {
                    int glCreateProgram = GLES20.glCreateProgram();
                    this.blurShaderProgram = glCreateProgram;
                    GLES20.glAttachShader(glCreateProgram, h);
                    GLES20.glAttachShader(this.blurShaderProgram, h2);
                    GLES20.glBindAttribLocation(this.blurShaderProgram, 0, "position");
                    GLES20.glBindAttribLocation(this.blurShaderProgram, 1, "inputTexCoord");
                    GLES20.glLinkProgram(this.blurShaderProgram);
                    int[] iArr4 = new int[1];
                    GLES20.glGetProgramiv(this.blurShaderProgram, 35714, iArr4, 0);
                    int i11 = iArr4[0];
                    int i12 = this.blurShaderProgram;
                    if (i11 == 0) {
                        GLES20.glDeleteProgram(i12);
                        this.blurShaderProgram = 0;
                    } else {
                        this.blurPositionHandle = GLES20.glGetAttribLocation(i12, "position");
                        this.blurInputTexCoordHandle = GLES20.glGetAttribLocation(this.blurShaderProgram, "inputTexCoord");
                        this.blurBlurImageHandle = GLES20.glGetUniformLocation(this.blurShaderProgram, "blurImage");
                        this.blurMaskImageHandle = GLES20.glGetUniformLocation(this.blurShaderProgram, "maskImage");
                        FloatBuffer m = w50.m(ByteBuffer.allocateDirect(32));
                        this.blurVerticesBuffer = m;
                        m.put(new float[]{-1.0f, 1.0f, 1.0f, 1.0f, -1.0f, -1.0f, 1.0f, -1.0f}).position(0);
                    }
                }
            }
        }
        if (this.filterShaders != null || this.imagePath != null || this.paintPath != null || this.messagePath != null || this.mediaEntities != null || isCollage()) {
            int h3 = fo4.h(35633, "attribute vec4 position;attribute vec2 inputTexCoord;varying vec2 vTextureCoord;void main() {gl_Position = position;vTextureCoord = inputTexCoord;}");
            int h4 = fo4.h(35632, "varying highp vec2 vTextureCoord;uniform sampler2D sTexture;void main() {gl_FragColor = texture2D(sTexture, vTextureCoord);}");
            if (h3 != 0 && h4 != 0) {
                int glCreateProgram2 = GLES20.glCreateProgram();
                this.simpleShaderProgram = glCreateProgram2;
                GLES20.glAttachShader(glCreateProgram2, h3);
                GLES20.glAttachShader(this.simpleShaderProgram, h4);
                GLES20.glBindAttribLocation(this.simpleShaderProgram, 0, "position");
                GLES20.glBindAttribLocation(this.simpleShaderProgram, 1, "inputTexCoord");
                GLES20.glLinkProgram(this.simpleShaderProgram);
                int[] iArr5 = new int[1];
                GLES20.glGetProgramiv(this.simpleShaderProgram, 35714, iArr5, 0);
                int i13 = iArr5[0];
                int i14 = this.simpleShaderProgram;
                if (i13 == 0) {
                    GLES20.glDeleteProgram(i14);
                    this.simpleShaderProgram = 0;
                } else {
                    this.simplePositionHandle = GLES20.glGetAttribLocation(i14, "position");
                    this.simpleInputTexCoordHandle = GLES20.glGetAttribLocation(this.simpleShaderProgram, "inputTexCoord");
                    this.simpleSourceImageHandle = GLES20.glGetUniformLocation(this.simpleShaderProgram, "sTexture");
                }
            }
        }
        if (isCollage()) {
            int h5 = fo4.h(35633, "attribute vec4 position;attribute vec2 inputTexCoord;varying vec2 vTextureCoord;void main() {gl_Position = position;vTextureCoord = inputTexCoord;}");
            int h6 = fo4.h(35632, "#extension GL_OES_EGL_image_external : require\n" + "varying highp vec2 vTextureCoord;uniform sampler2D sTexture;void main() {gl_FragColor = texture2D(sTexture, vTextureCoord);}".replaceAll("sampler2D", "samplerExternalOES"));
            if (h5 != 0 && h6 != 0) {
                int glCreateProgram3 = GLES20.glCreateProgram();
                this.simpleShaderProgramOES = glCreateProgram3;
                GLES20.glAttachShader(glCreateProgram3, h5);
                GLES20.glAttachShader(this.simpleShaderProgramOES, h6);
                GLES20.glBindAttribLocation(this.simpleShaderProgramOES, 0, "position");
                GLES20.glBindAttribLocation(this.simpleShaderProgramOES, 1, "inputTexCoord");
                GLES20.glLinkProgram(this.simpleShaderProgramOES);
                int[] iArr6 = new int[1];
                GLES20.glGetProgramiv(this.simpleShaderProgramOES, 35714, iArr6, 0);
                int i15 = iArr6[0];
                int i16 = this.simpleShaderProgramOES;
                if (i15 == 0) {
                    GLES20.glDeleteProgram(i16);
                    this.simpleShaderProgramOES = 0;
                } else {
                    this.simplePositionHandleOES = GLES20.glGetAttribLocation(i16, "position");
                    this.simpleInputTexCoordHandleOES = GLES20.glGetAttribLocation(this.simpleShaderProgramOES, "inputTexCoord");
                    this.simpleSourceImageHandleOES = GLES20.glGetUniformLocation(this.simpleShaderProgramOES, "sTexture");
                }
            }
        }
        fo4 fo4Var = this.filterShaders;
        if (fo4Var != null) {
            fo4Var.a();
            this.filterShaders.i(null, 0, this.mTextureID, this.originalWidth, this.originalHeight);
        }
        String str6 = this.imagePath;
        if (str6 != null || this.paintPath != null || this.messagePath != null) {
            if (str6 != null) {
                this.imagePathIndex = 0;
                i = 1;
            } else {
                i = 0;
            }
            if (this.paintPath != null) {
                this.paintPathIndex = i;
                i++;
            }
            if (this.messagePath != null) {
                this.messagePathIndex = i;
                i++;
            }
            if (this.backgroundPath != null) {
                this.backgroundPathIndex = i;
                i++;
            }
            int[] iArr7 = new int[i];
            this.paintTexture = iArr7;
            GLES20.glGenTextures(i, iArr7, 0);
            int i17 = 0;
            while (i17 < this.paintTexture.length) {
                try {
                    if (i17 == this.imagePathIndex) {
                        str = this.imagePath;
                        Pair P0 = an.P0(str);
                        i3 = ((Integer) P0.first).intValue();
                        i2 = ((Integer) P0.second).intValue();
                    } else {
                        str = i17 == this.paintPathIndex ? this.paintPath : i17 == this.backgroundPathIndex ? this.backgroundPath : this.messagePath;
                        i2 = i4;
                        i3 = i2;
                    }
                    Bitmap decodeFile3 = BitmapFactory.decodeFile(str);
                    if (decodeFile3 != null) {
                        if (i17 == this.imagePathIndex && !this.useMatrixForImagePath) {
                            Bitmap createBitmap = Bitmap.createBitmap(this.transformedWidth, this.transformedHeight, Bitmap.Config.ARGB_8888);
                            createBitmap.eraseColor(-16777216);
                            Canvas canvas = new Canvas(createBitmap);
                            float max = (i3 == 90 || i3 == 270) ? Math.max(decodeFile3.getHeight() / this.transformedWidth, decodeFile3.getWidth() / this.transformedHeight) : Math.max(decodeFile3.getWidth() / this.transformedWidth, decodeFile3.getHeight() / this.transformedHeight);
                            android.graphics.Matrix matrix3 = new android.graphics.Matrix();
                            matrix3.postTranslate((-decodeFile3.getWidth()) / 2, (-decodeFile3.getHeight()) / 2);
                            matrix3.postScale((i2 == 1 ? -1.0f : 1.0f) / max, (i2 != 2 ? 1.0f : -1.0f) / max);
                            matrix3.postRotate(i3);
                            matrix3.postTranslate(createBitmap.getWidth() / 2, createBitmap.getHeight() / 2);
                            canvas.drawBitmap(decodeFile3, matrix3, new Paint(2));
                            decodeFile3 = createBitmap;
                        }
                        if (i17 == this.imagePathIndex) {
                            this.imageWidth = decodeFile3.getWidth();
                            this.imageHeight = decodeFile3.getHeight();
                        }
                        GLES20.glBindTexture(3553, this.paintTexture[i17]);
                        GLES20.glTexParameteri(3553, 10241, 9729);
                        GLES20.glTexParameteri(3553, 10240, 9729);
                        GLES20.glTexParameteri(3553, 10242, 33071);
                        GLES20.glTexParameteri(3553, 10243, 33071);
                        GLUtils.texImage2D(3553, 0, decodeFile3, 0);
                    }
                    i17++;
                    i4 = 0;
                } catch (Throwable th) {
                    lk4.g(th, true);
                }
            }
        }
        if (isCollage()) {
            try {
                int size = this.collageParts.size();
                int[] iArr8 = new int[size];
                this.collageTextures = iArr8;
                GLES20.glGenTextures(size, iArr8, 0);
                for (int i18 = 0; i18 < this.collageParts.size(); i18++) {
                    initCollagePart(i18, this.collageParts.get(i18));
                }
            } catch (Exception e2) {
                lk4.g(e2, true);
            }
        }
        if (this.mediaEntities == null && this.backgroundDrawable == null) {
            return;
        }
        try {
            this.stickerBitmap = Bitmap.createBitmap(512, 512, Bitmap.Config.ARGB_8888);
            int[] iArr9 = new int[1];
            this.stickerTexture = iArr9;
            GLES20.glGenTextures(1, iArr9, 0);
            GLES20.glBindTexture(3553, this.stickerTexture[0]);
            GLES20.glTexParameteri(3553, 10241, 9729);
            GLES20.glTexParameteri(3553, 10240, 9729);
            GLES20.glTexParameteri(3553, 10242, 33071);
            GLES20.glTexParameteri(3553, 10243, 33071);
            int size2 = this.mediaEntities.size();
            for (int i19 = 0; i19 < size2; i19++) {
                bie bieVar = this.mediaEntities.get(i19);
                byte b = bieVar.a;
                if (b == 0 || b == 2 || b == 5) {
                    initStickerEntity(bieVar);
                } else if (b == 1) {
                    initTextEntity(bieVar);
                } else if (b == 3) {
                    initLocationEntity(bieVar);
                } else if (b == 7) {
                    initLinkEntity(bieVar);
                }
            }
        } catch (Throwable th2) {
            lk4.g(th2, true);
        }
    }

    private void drawTexture(boolean z, int i, float f, float f2, float f3, float f4, float f5, boolean z2) {
        drawTexture(z, i, f, f2, f3, f4, f5, z2, false, -1);
    }

    private void drawTexture(boolean z, int i) {
        drawTexture(z, i, -10000.0f, -10000.0f, -10000.0f, -10000.0f, 0.0f, false);
    }
}
