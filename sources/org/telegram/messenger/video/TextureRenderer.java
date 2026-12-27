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

/* compiled from: r8-map-id-f069c76efe6fa88067db90a5f5388ce5cb8efcf425d7f39e938c5ff8331bfc70 */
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
    private ArrayList<rje> collageParts;
    private int[] collageTextures;
    private final l17 cropState;
    private FloatBuffer croppedTextureBuffer;
    private ArrayList<pn> emojiDrawables;
    private go4 filterShaders;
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
    private ArrayList<qje> mediaEntities;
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
    public TextureRenderer(v17 v17Var, String str, String str2, String str3, ArrayList<qje> arrayList, l17 l17Var, int i, int i2, int i3, int i4, int i5, float f, boolean z, Integer num, Integer num2, trb trbVar, MediaCodecVideoConvertor.ConvertVideoParams convertVideoParams) {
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
        if (a41.a) {
            StringBuilder p = sw2.p("start textureRenderer w = ", i13, " h = ", i14, " r = ");
            p.append(i5);
            p.append(" fps = ");
            p.append(f4);
            mk4.b(p.toString());
            if (l17Var != null) {
                mk4.b("cropState px = " + l17Var.a + " py = " + l17Var.b + " cScale = " + l17Var.c + " cropRotate = " + l17Var.d + " pw = " + l17Var.e + " ph = " + l17Var.f + " tw = " + l17Var.i + " th = " + l17Var.j + " tr = " + l17Var.k + " mirror = " + l17Var.l);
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
        if (v17Var != null) {
            i6 = 32;
            go4 go4Var = new go4(true, trbVar);
            this.filterShaders = go4Var;
            go4Var.f1 = new hk3(v17Var, (byte) 6);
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
        this.cropState = l17Var;
        this.NUM_EXTERNAL_SHADER = 0;
        Matrix.setIdentityM(this.mMVPMatrix, 0);
        long j = convertVideoParams.wallpaperPeerId;
        int i15 = 4;
        float f5 = 1.0f;
        if (j != Long.MIN_VALUE) {
            c = 7;
            this.backgroundDrawable = n39.d(null, convertVideoParams.account, j, convertVideoParams.isDark);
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
                if (l17Var == null) {
                    android.graphics.Matrix matrix = l17Var.B;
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
                        i10 = l17Var.k;
                        this.transformedWidth = (int) (this.transformedWidth * l17Var.e);
                        this.transformedHeight = (int) (this.transformedHeight * l17Var.f);
                        float f9 = (float) ((-l17Var.d) * 0.017453292519943295d);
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
                            float sin = ((float) ((cos - (Math.sin(d2) * d3)) + (l17Var.a * f7))) * l17Var.c;
                            float d4 = ((float) (g19.d(d2, d3, Math.sin(d2) * d) - (l17Var.b * f8))) * l17Var.c;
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
                        if (l17Var != null && l17Var.l) {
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
                    float f13 = l17Var.e;
                    f3 = 0.5f;
                    float f14 = l17Var.f;
                    i9 = 90;
                    if ((l17Var.z / 90) % 2 == 1) {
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
                        fArr5[i22] = ayb.x(fArr5[i22], i14, 2.0f, 1.0f);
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
                    float f29 = (float) ((-l17Var.d) * 0.017453292519943295d);
                    int i24 = 0;
                    for (int i25 = i23; i24 < i25; i25 = 4) {
                        int i26 = i24 << 1;
                        float f30 = fArr6[i26];
                        int i27 = i26 + 1;
                        float f31 = fArr6[i27];
                        double d5 = f30 - (l17Var.a * f17);
                        float f32 = f5;
                        double d6 = f29;
                        double d7 = f31 - (l17Var.b * f19);
                        float cos2 = ((float) ((Math.cos(d6) * d5) - (Math.sin(d6) * d7))) / f17;
                        float d8 = ((float) g19.d(d6, d7, Math.sin(d6) * d5)) / f19;
                        float f33 = l17Var.c;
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
                if (l17Var != null) {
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
        if (l17Var == null) {
        }
        i10 = i8;
        if (this.filterShaders == null) {
        }
        if (l17Var != null) {
        }
        FloatBuffer m622 = w50.m(ByteBuffer.allocateDirect(fArr.length << 2));
        this.renderTextureBuffer = m622;
        m622.put(fArr).position(0);
        FloatBuffer m722 = w50.m(ByteBuffer.allocateDirect(i6));
        this.maskTextureBuffer = m722;
        m722.put(new float[]{0.0f, 0.0f, 1.0f, 0.0f, 0.0f, 1.0f, 1.0f, 1.0f}).position(0);
    }

    private void applyRoundRadius(qje qjeVar, Bitmap bitmap, int i) {
        if (bitmap == null || qjeVar == null) {
            return;
        }
        if (qjeVar.s == 0.0f && i == 0) {
            return;
        }
        if (qjeVar.M == null) {
            qjeVar.M = new Canvas(bitmap);
        }
        if (qjeVar.s != 0.0f) {
            if (this.path == null) {
                this.path = new Path();
            }
            if (this.xRefPaint == null) {
                Paint paint = new Paint(1);
                this.xRefPaint = paint;
                paint.setColor(-16777216);
                this.xRefPaint.setXfermode(new PorterDuffXfermode(PorterDuff.Mode.CLEAR));
            }
            float min = Math.min(bitmap.getWidth(), bitmap.getHeight()) * qjeVar.s;
            this.path.rewind();
            this.path.addRoundRect(new RectF(0.0f, 0.0f, bitmap.getWidth(), bitmap.getHeight()), min, min, Path.Direction.CCW);
            this.path.setFillType(Path.FillType.INVERSE_WINDING);
            qjeVar.M.drawPath(this.path, this.xRefPaint);
        }
        if (i != 0) {
            if (this.textColorPaint == null) {
                Paint paint2 = new Paint(1);
                this.textColorPaint = paint2;
                paint2.setXfermode(new PorterDuffXfermode(PorterDuff.Mode.SRC_IN));
            }
            this.textColorPaint.setColor(i);
            qjeVar.M.drawRect(0.0f, 0.0f, bitmap.getWidth(), bitmap.getHeight(), this.textColorPaint);
        }
    }

    private int createProgram(String str, String str2, boolean z) {
        int h;
        int glCreateProgram;
        int h2;
        int glCreateProgram2;
        if (z) {
            int h3 = go4.h(35633, str);
            if (h3 == 0 || (h2 = go4.h(35632, str2)) == 0 || (glCreateProgram2 = GLES20.glCreateProgram()) == 0) {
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
        int h4 = go4.h(35633, str);
        if (h4 == 0 || (h = go4.h(35632, str2)) == 0 || (glCreateProgram = GLES20.glCreateProgram()) == 0) {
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

    private void destroyCollagePart(int i, rje rjeVar) {
        if (rjeVar != null) {
            fo foVar = rjeVar.u;
            if (foVar != null) {
                foVar.u();
                rjeVar.u = null;
            }
            MediaCodecPlayer mediaCodecPlayer = rjeVar.B;
            if (mediaCodecPlayer != null) {
                mediaCodecPlayer.release();
                rjeVar.B = null;
            }
            SurfaceTexture surfaceTexture = rjeVar.z;
            if (surfaceTexture != null) {
                surfaceTexture.release();
                rjeVar.z = null;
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

    private void drawCollagePart(int i, rje rjeVar, long j) {
        if (rjeVar.B == null || !rjeVar.b) {
            GLES20.glUseProgram(this.simpleShaderProgram);
            GLES20.glActiveTexture(33986);
            GLES20.glBindTexture(3553, this.collageTextures[i]);
            GLES20.glUniform1i(this.simpleSourceImageHandle, 2);
            GLES20.glEnableVertexAttribArray(this.simpleInputTexCoordHandle);
            GLES20.glVertexAttribPointer(this.simpleInputTexCoordHandle, 2, 5126, false, 8, (Buffer) rjeVar.t);
            GLES20.glEnableVertexAttribArray(this.simplePositionHandle);
            GLES20.glVertexAttribPointer(this.simplePositionHandle, 2, 5126, false, 8, (Buffer) rjeVar.s);
        } else {
            GLES20.glUseProgram(this.simpleShaderProgramOES);
            GLES20.glActiveTexture(33987);
            GLES20.glBindTexture(36197, this.collageTextures[i]);
            GLES20.glUniform1i(this.simpleSourceImageHandleOES, 3);
            GLES20.glEnableVertexAttribArray(this.simpleInputTexCoordHandleOES);
            GLES20.glVertexAttribPointer(this.simpleInputTexCoordHandleOES, 2, 5126, false, 8, (Buffer) rjeVar.t);
            GLES20.glEnableVertexAttribArray(this.simplePositionHandleOES);
            GLES20.glVertexAttribPointer(this.simplePositionHandleOES, 2, 5126, false, 8, (Buffer) rjeVar.s);
        }
        GLES20.glDrawArrays(5, 0, 4);
    }

    private void drawEntity(qje qjeVar, int i, long j) {
        qje qjeVar2;
        float f;
        Bitmap bitmap;
        long j2;
        long j3;
        if (qjeVar.a == 11) {
            long j4 = j / 1000000;
            if (j4 < qjeVar.V || j4 >= qjeVar.W) {
                Bitmap bitmap2 = qjeVar.G;
                if (bitmap2 == null || j4 < qjeVar.W) {
                    return;
                }
                bitmap2.recycle();
                qjeVar.G = null;
                return;
            }
            if (qjeVar.G == null) {
                try {
                    initTextEntity(qjeVar);
                } catch (Throwable th) {
                    mk4.g(th, true);
                    return;
                }
            }
            if (qjeVar.X != null) {
                View view = qjeVar.I;
                if ((view instanceof c14) && qjeVar.J != null && qjeVar.G != null) {
                    c14 c14Var = (c14) view;
                    if (c14Var.B(j4)) {
                        qjeVar.G.eraseColor(0);
                        c14Var.draw(qjeVar.J);
                    }
                }
            }
        }
        RLottieNative rLottieNative = qjeVar.D;
        if (rLottieNative != null) {
            Bitmap bitmap3 = qjeVar.G;
            if (bitmap3 == null || qjeVar.Y <= 0 || qjeVar.Z <= 0) {
                return;
            }
            rLottieNative.c((int) qjeVar.E, bitmap3, true);
            applyRoundRadius(qjeVar, qjeVar.G, (qjeVar.b & 8) != 0 ? i : 0);
            GLES20.glBindTexture(3553, this.stickerTexture[0]);
            GLUtils.texImage2D(3553, 0, qjeVar.G, 0);
            float f2 = qjeVar.E + qjeVar.F;
            qjeVar.E = f2;
            if (f2 >= qjeVar.D.a[0]) {
                qjeVar.E = 0.0f;
            }
            drawTexture(false, this.stickerTexture[0], qjeVar.c, qjeVar.d, qjeVar.f, qjeVar.g, qjeVar.e, (qjeVar.b & 2) != 0);
            return;
        }
        if (qjeVar.K == null) {
            if (qjeVar.G != null) {
                GLES20.glBindTexture(3553, this.stickerTexture[0]);
                GLUtils.texImage2D(3553, 0, qjeVar.G, 0);
                int i2 = this.stickerTexture[0];
                float f3 = qjeVar.c;
                float f4 = qjeVar.h;
                float f5 = f3 - (f4 / 2.0f);
                float f6 = qjeVar.d;
                float f7 = qjeVar.i;
                drawTexture(false, i2, f5, f6 - (f7 / 2.0f), qjeVar.f + f4, f7 + qjeVar.g, qjeVar.e, qjeVar.a == 2 && (qjeVar.b & 2) != 0);
            }
            ArrayList arrayList = qjeVar.k;
            if (arrayList == null || arrayList.isEmpty()) {
                return;
            }
            for (int i3 = 0; i3 < qjeVar.k.size(); i3++) {
                pje pjeVar = (pje) qjeVar.k.get(i3);
                if (pjeVar != null && (qjeVar2 = pjeVar.b) != null) {
                    drawEntity(qjeVar2, qjeVar.l, j);
                }
            }
            return;
        }
        float f8 = qjeVar.E;
        int i4 = (int) f8;
        float f9 = 1.0f;
        if (qjeVar.a == 5) {
            if (this.isPhoto) {
                j3 = qjeVar.U;
                j2 = 0;
            } else {
                j2 = qjeVar.R;
                j3 = (qjeVar.T - qjeVar.S) + j2;
            }
            long j5 = j / 1000000;
            if (j5 < j2) {
                f9 = d93.h.getInterpolation(Utilities.i(1.0f - ((j2 - j5) / 400.0f), 1.0f, 0.0f));
            } else if (j5 > j3) {
                f9 = d93.h.getInterpolation(Utilities.i(1.0f - ((j5 - j3) / 400.0f), 1.0f, 0.0f));
            }
            if (f9 > 0.0f) {
                long k = this.isPhoto ? Utilities.k(j5, qjeVar.U, 0L) : Utilities.k((j5 - qjeVar.R) + qjeVar.S, qjeVar.U, 0L);
                while (!qjeVar.L) {
                    int[] iArr = qjeVar.K.d;
                    f = 2.0f;
                    if (iArr[3] >= Math.min(k, iArr[4])) {
                        break;
                    }
                    fo foVar = qjeVar.K;
                    int i5 = foVar.d[3];
                    foVar.r(false);
                    int i6 = qjeVar.K.d[3];
                    if (i6 <= i5 && (i6 != 0 || i5 != 0)) {
                        qjeVar.L = true;
                        break;
                    }
                }
            }
            f = 2.0f;
        } else {
            f = 2.0f;
            float f10 = f8 + qjeVar.F;
            qjeVar.E = f10;
            for (int i7 = (int) f10; i4 != i7; i7--) {
                qjeVar.K.r(true);
            }
        }
        bo boVar = qjeVar.K.w;
        Bitmap bitmap4 = boVar != null ? boVar.b : null;
        if (bitmap4 != null) {
            if (qjeVar.a == 5) {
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
                    applyRoundRadius(qjeVar, this.stickerBitmap, (qjeVar.b & 8) != 0 ? i : 0);
                }
                bitmap = this.stickerBitmap;
            }
            if (bitmap != null) {
                GLES20.glBindTexture(3553, this.stickerTexture[0]);
                GLUtils.texImage2D(3553, 0, bitmap, 0);
                drawTexture(false, this.stickerTexture[0], qjeVar.c, qjeVar.d, qjeVar.f, qjeVar.g, qjeVar.e, (qjeVar.b & 2) != 0);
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
                this.bitmapData[i6] = (((float) g19.d(d2, d3, d * Math.sin(d2))) * f14) + f15;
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

    private void initCollagePart(int i, rje rjeVar) {
        MediaCodecPlayer mediaCodecPlayer;
        AtomicInteger atomicInteger = new AtomicInteger(rjeVar.l);
        AtomicInteger atomicInteger2 = new AtomicInteger(rjeVar.m);
        AtomicInteger atomicInteger3 = new AtomicInteger(0);
        boolean z = rjeVar.b;
        int[] iArr = this.collageTextures;
        if (z) {
            GLES20.glBindTexture(36197, iArr[i]);
            GLES20.glTexParameteri(36197, 10241, 9728);
            GLES20.glTexParameteri(36197, 10240, 9728);
            GLES20.glTexParameteri(36197, 10242, 33071);
            GLES20.glTexParameteri(36197, 10243, 33071);
            SurfaceTexture surfaceTexture = new SurfaceTexture(this.collageTextures[i]);
            rjeVar.z = surfaceTexture;
            surfaceTexture.setDefaultBufferSize(rjeVar.l, rjeVar.m);
            try {
                mediaCodecPlayer = new MediaCodecPlayer(rjeVar.d, new Surface(rjeVar.z));
                rjeVar.B = mediaCodecPlayer;
            } catch (Exception e) {
                mk4.g(e, true);
                rjeVar.B = null;
                mediaCodecPlayer = null;
            }
            if (mediaCodecPlayer != null) {
                atomicInteger.set(mediaCodecPlayer.getOrientedWidth());
                atomicInteger2.set(rjeVar.B.getOrientedHeight());
                atomicInteger3.set(rjeVar.B.getOrientation());
            } else {
                rjeVar.z.release();
                rjeVar.z = null;
                GLES20.glDeleteTextures(1, this.collageTextures, i);
                GLES20.glGenTextures(1, this.collageTextures, i);
                GLES20.glBindTexture(3553, this.collageTextures[i]);
                GLES20.glTexParameteri(3553, 10241, 9729);
                GLES20.glTexParameteri(3553, 10240, 9729);
                GLES20.glTexParameteri(3553, 10242, 33071);
                GLES20.glTexParameteri(3553, 10243, 33071);
                fo foVar = new fo(new File(rjeVar.d), true, 0L, 0, null, null, null, 0L, mfe.w0, true, 512, 512, null, 0, true);
                rjeVar.u = foVar;
                if (foVar.y && foVar.i0) {
                    ar4.i("Failed to decode with ffmpeg software codecs");
                    return;
                }
                rjeVar.v = 1000.0f / foVar.d[5];
                Bitmap r = foVar.r(false);
                if (r != null) {
                    GLUtils.texImage2D(3553, 0, r, 0);
                }
                atomicInteger.set(rjeVar.u.getIntrinsicWidth());
                atomicInteger2.set(rjeVar.u.getIntrinsicHeight());
                atomicInteger3.set(rjeVar.u.d[2]);
            }
        } else {
            GLES20.glBindTexture(3553, iArr[i]);
            GLES20.glTexParameteri(3553, 10241, 9729);
            GLES20.glTexParameteri(3553, 10240, 9729);
            GLES20.glTexParameteri(3553, 10242, 33071);
            GLES20.glTexParameteri(3553, 10243, 33071);
            BitmapFactory.Options options = new BitmapFactory.Options();
            options.inMutable = true;
            Bitmap decodeFile = BitmapFactory.decodeFile(rjeVar.d, options);
            Pair P0 = an.P0(rjeVar.d);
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
        float a = rjeVar.r.a(2.0f) - 1.0f;
        float f = -(((2.0f / r7.a.c) * r7.c) - 1.0f);
        float b = rjeVar.r.b(2.0f) - 1.0f;
        float f2 = -(((2.0f / r9.a.c) * r9.c) - 1.0f);
        float a2 = rjeVar.r.a(2.0f) - 1.0f;
        float f3 = -(((2.0f / r11.a.c) * (r11.c + 1)) - 1.0f);
        float b2 = rjeVar.r.b(2.0f) - 1.0f;
        ip2 ip2Var = rjeVar.r;
        int i2 = ip2Var.a.c;
        int i3 = ip2Var.c;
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
        rjeVar.s = floats(fArr);
        rjeVar.t = floats(fArr2);
    }

    private void initLinkEntity(qje qjeVar) {
        hj6 hj6Var = new hj6(org.telegram.messenger.a.b, qjeVar.Q);
        hj6Var.b0 = true;
        hj6Var.b(mfe.w0, qjeVar.a0, false);
        boolean e = hj6Var.e();
        byte b = qjeVar.b;
        if (e) {
            hj6Var.setPreviewType(b);
        } else {
            hj6Var.c(b, qjeVar.l);
        }
        int i = qjeVar.q;
        int i2 = hj6Var.f;
        hj6Var.setMaxWidth(i + i2 + i2);
        hj6Var.measure(View.MeasureSpec.makeMeasureSpec(qjeVar.q, TLObject.FLAG_30), View.MeasureSpec.makeMeasureSpec(qjeVar.r, TLObject.FLAG_30));
        hj6Var.layout(0, 0, qjeVar.q, qjeVar.r);
        float f = qjeVar.f * this.transformedWidth;
        int i3 = qjeVar.q;
        float f2 = f / i3;
        qjeVar.G = Bitmap.createBitmap(((int) (i3 * f2)) + 16, ((int) (qjeVar.r * f2)) + 16, Bitmap.Config.ARGB_8888);
        Canvas canvas = new Canvas(qjeVar.G);
        canvas.translate(8.0f, 8.0f);
        canvas.scale(f2, f2);
        hj6Var.draw(canvas);
        float f3 = 16.0f * f2;
        qjeVar.h = f3 / this.transformedWidth;
        qjeVar.i = f3 / this.transformedHeight;
    }

    private void initLocationEntity(qje qjeVar) {
        float f;
        byte b = qjeVar.a;
        oq6 oq6Var = new oq6(org.telegram.messenger.a.b, qjeVar.Q);
        oq6Var.setIsVideo(true);
        oq6Var.setText(qjeVar.j);
        oq6Var.e(qjeVar.b, qjeVar.l);
        if (qjeVar.P != null && qjeVar.k.isEmpty()) {
            oq6Var.d(mfe.w0, qjeVar.P.c);
        }
        oq6Var.setMaxWidth(qjeVar.q);
        if (qjeVar.k.size() == 1) {
            oq6Var.y = true;
            oq6Var.c = true;
            oq6Var.requestLayout();
        }
        oq6Var.measure(View.MeasureSpec.makeMeasureSpec(qjeVar.q, TLObject.FLAG_30), View.MeasureSpec.makeMeasureSpec(qjeVar.r, TLObject.FLAG_30));
        oq6Var.layout(0, 0, qjeVar.q, qjeVar.r);
        float f2 = qjeVar.f * this.transformedWidth;
        float f3 = qjeVar.q;
        float f4 = f2 / f3;
        qjeVar.G = Bitmap.createBitmap(((int) (f3 * f4)) + 16, ((int) (qjeVar.r * f4)) + 16, Bitmap.Config.ARGB_8888);
        Canvas canvas = new Canvas(qjeVar.G);
        canvas.translate(8.0f, 8.0f);
        canvas.scale(f4, f4);
        oq6Var.draw(canvas);
        float f5 = 16.0f * f4;
        qjeVar.h = f5 / this.transformedWidth;
        qjeVar.i = f5 / this.transformedHeight;
        if (qjeVar.k.size() == 1) {
            pje pjeVar = (pje) qjeVar.k.get(0);
            qje qjeVar2 = new qje();
            pjeVar.b = qjeVar2;
            qjeVar2.j = pjeVar.a;
            qjeVar2.b = pjeVar.c;
            RectF rectF = new RectF();
            float f6 = oq6Var.M;
            float f7 = oq6Var.d.left + 2.25f;
            float f8 = oq6Var.H;
            float f9 = oq6Var.N;
            float f10 = oq6Var.R;
            float f11 = f8 * 21.33f;
            rectF.set((f7 * f8) + f6, xr1.x(f10, f11, 2.0f, f9), ayb.f(f7, 21.33f, f8, f6), kl4.x(f11, f10, 2.0f, f9));
            float centerX = ((rectF.centerX() / qjeVar.q) * qjeVar.f) + qjeVar.c;
            float f12 = qjeVar.d;
            float centerY = rectF.centerY() / qjeVar.r;
            float f13 = qjeVar.g;
            float f14 = (centerY * f13) + f12;
            if (qjeVar.e != 0.0f) {
                float f15 = (qjeVar.f / 2.0f) + qjeVar.c;
                float f16 = (f13 / 2.0f) + qjeVar.d;
                float f17 = this.transformedWidth / this.transformedHeight;
                double d = centerX - f15;
                double d2 = (f14 - f16) / f17;
                f = 2.0f;
                float cos = ((float) ((Math.cos(-r2) * d) - (Math.sin(-qjeVar.e) * d2))) + f15;
                f14 = (((float) g19.d(-qjeVar.e, d2, Math.sin(-qjeVar.e) * d)) * f17) + f16;
                centerX = cos;
            } else {
                f = 2.0f;
            }
            pjeVar.b.f = (rectF.width() / qjeVar.q) * qjeVar.f;
            pjeVar.b.g = (rectF.height() / qjeVar.r) * qjeVar.g;
            qje qjeVar3 = pjeVar.b;
            float f18 = qjeVar3.f * 1.2f;
            qjeVar3.f = f18;
            float f19 = qjeVar3.g * 1.2f;
            qjeVar3.g = f19;
            qjeVar3.c = centerX - (f18 / f);
            qjeVar3.d = f14 - (f19 / f);
            qjeVar3.e = qjeVar.e;
            initStickerEntity(qjeVar3);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void initStickerEntity(qje qjeVar) {
        l17 l17Var;
        int i = (int) (qjeVar.f * this.transformedWidth);
        qjeVar.Y = i;
        int i2 = (int) (qjeVar.g * this.transformedHeight);
        qjeVar.Z = i2;
        int i3 = 512;
        if (i > 512) {
            i2 = (int) ((i2 / i) * 512.0f);
            qjeVar.Z = i2;
            qjeVar.Y = 512;
            i = 512;
        }
        if (i2 > 512) {
            i = (int) ((i / i2) * 512.0f);
            qjeVar.Y = i;
            qjeVar.Z = 512;
        } else {
            i3 = i2;
        }
        byte b = qjeVar.b;
        if ((b & 1) != 0) {
            if (i <= 0 || i3 <= 0) {
                return;
            }
            qjeVar.G = Bitmap.createBitmap(i, i3, Bitmap.Config.ARGB_8888);
            RLottieNative a = RLottieNative.a(qjeVar.j, null, null, null, 0, null);
            qjeVar.D = a;
            qjeVar.F = a != null ? a.a[1] / this.videoFps : 0.0f;
            return;
        }
        if ((b & 4) != 0) {
            qjeVar.L = false;
            fo foVar = new fo(new File(qjeVar.j), true, 0L, 0, null, null, null, 0L, mfe.w0, true, 512, 512, null, 0, true);
            qjeVar.K = foVar;
            qjeVar.F = foVar.d[5] / this.videoFps;
            qjeVar.E = 1.0f;
            foVar.r(true);
            return;
        }
        String str = qjeVar.j;
        if (!TextUtils.isEmpty(qjeVar.t) && (qjeVar.b & 16) != 0) {
            str = qjeVar.t;
        }
        BitmapFactory.Options options = new BitmapFactory.Options();
        if (qjeVar.a == 2) {
            options.inMutable = true;
        }
        Bitmap decodeFile = BitmapFactory.decodeFile(str, options);
        qjeVar.G = decodeFile;
        if (decodeFile != null && (l17Var = qjeVar.u) != null) {
            decodeFile = Bitmap.createBitmap((int) Math.max(1.0f, l17Var.e * decodeFile.getWidth()), (int) Math.max(1.0f, qjeVar.u.f * qjeVar.G.getHeight()), Bitmap.Config.ARGB_8888);
            Canvas canvas = new Canvas(decodeFile);
            canvas.translate(decodeFile.getWidth() / 2.0f, decodeFile.getHeight() / 2.0f);
            canvas.rotate(-qjeVar.u.z);
            int width = qjeVar.G.getWidth();
            int height = qjeVar.G.getHeight();
            l17 l17Var2 = qjeVar.u;
            if (((l17Var2.z + l17Var2.k) / 90) % 2 == 1) {
                width = qjeVar.G.getHeight();
                height = qjeVar.G.getWidth();
            }
            l17 l17Var3 = qjeVar.u;
            float f = l17Var3.e;
            float f2 = l17Var3.f;
            float f3 = width;
            float f4 = height;
            canvas.clipRect(((-width) * f) / 2.0f, ((-height) * f2) / 2.0f, (f * f3) / 2.0f, (f2 * f4) / 2.0f);
            float f5 = qjeVar.u.c;
            canvas.scale(f5, f5);
            l17 l17Var4 = qjeVar.u;
            canvas.translate(l17Var4.a * f3, l17Var4.b * f4);
            canvas.rotate(qjeVar.u.d + r10.k);
            if (qjeVar.u.l) {
                canvas.scale(-1.0f, 1.0f);
            }
            canvas.rotate(qjeVar.u.z);
            canvas.translate((-qjeVar.G.getWidth()) / 2.0f, (-qjeVar.G.getHeight()) / 2.0f);
            canvas.drawBitmap(qjeVar.G, 0.0f, 0.0f, (Paint) null);
            qjeVar.G.recycle();
            qjeVar.G = decodeFile;
        }
        if (qjeVar.a != 2 || decodeFile == null) {
            if (decodeFile != null) {
                float width2 = decodeFile.getWidth() / qjeVar.G.getHeight();
                if (width2 > 1.0f) {
                    float f6 = qjeVar.g;
                    float f7 = f6 / width2;
                    qjeVar.d = xr1.x(f6, f7, 2.0f, qjeVar.d);
                    qjeVar.g = f7;
                    return;
                }
                if (width2 < 1.0f) {
                    float f8 = qjeVar.f;
                    float f9 = width2 * f8;
                    qjeVar.c = xr1.x(f8, f9, 2.0f, qjeVar.c);
                    qjeVar.f = f9;
                    return;
                }
                return;
            }
            return;
        }
        qjeVar.s = an.M(12.0f) / Math.min(qjeVar.q, qjeVar.r);
        Pair P0 = an.P0(qjeVar.j);
        qjeVar.e = (float) (qjeVar.e - Math.toRadians(((Integer) P0.first).intValue()));
        if ((((Integer) P0.first).intValue() / 90) % 2 == 1) {
            float f10 = qjeVar.c;
            float f11 = qjeVar.f;
            float f12 = (f11 / 2.0f) + f10;
            float f13 = qjeVar.d;
            float f14 = qjeVar.g;
            float f15 = (f14 / 2.0f) + f13;
            float f16 = this.transformedWidth;
            float f17 = this.transformedHeight;
            float f18 = (f11 * f16) / f17;
            float f19 = (f14 * f17) / f16;
            qjeVar.f = f19;
            qjeVar.g = f18;
            qjeVar.c = f12 - (f19 / 2.0f);
            qjeVar.d = f15 - (f18 / 2.0f);
        }
        applyRoundRadius(qjeVar, qjeVar.G, 0);
    }

    private void initTextEntity(final qje qjeVar) {
        int i;
        Typeface b;
        final c14 c14Var = new c14(org.telegram.messenger.a.b);
        c14Var.getPaint().setAntiAlias(true);
        c14Var.K = false;
        c14Var.setBackgroundColor(0);
        c14Var.setPadding(an.M(7.0f), an.M(7.0f), an.M(7.0f), an.M(7.0f));
        jc8 jc8Var = qjeVar.n;
        if (jc8Var != null && (b = jc8Var.b()) != null) {
            c14Var.setTypeface(b);
        }
        c14Var.setTextSize(0, qjeVar.m);
        SpannableString spannableString = new SpannableString(qjeVar.j);
        ArrayList arrayList = qjeVar.k;
        int size = arrayList.size();
        int i2 = 0;
        while (i2 < size) {
            int i3 = i2 + 1;
            final pje pjeVar = (pje) arrayList.get(i2);
            if (pjeVar.a != null) {
                qje qjeVar2 = new qje();
                pjeVar.b = qjeVar2;
                qjeVar2.j = pjeVar.a;
                qjeVar2.b = pjeVar.c;
                ao aoVar = new ao(0L, 1.0f, c14Var.getPaint().getFontMetricsInt()) { // from class: org.telegram.messenger.video.TextureRenderer.1
                    @Override // ao, android.text.style.ReplacementSpan
                    public void draw(Canvas canvas, CharSequence charSequence, int i4, int i5, float f, int i6, int i7, int i8, Paint paint) {
                        super.draw(canvas, charSequence, i4, i5, f, i6, i7, i8, paint);
                        qje qjeVar3 = qjeVar;
                        float paddingLeft = ((((this.measuredSize / 2.0f) + (c14Var.getPaddingLeft() + f)) / qjeVar3.q) * qjeVar3.f) + qjeVar.c;
                        float f2 = qjeVar3.d;
                        qje qjeVar4 = qjeVar;
                        float paddingTop = (((i8 - i6) / 2.0f) + (c14Var.getPaddingTop() + i6)) / qjeVar4.r;
                        float f3 = qjeVar4.g;
                        float f4 = (paddingTop * f3) + f2;
                        if (qjeVar4.e != 0.0f) {
                            float f5 = (qjeVar4.f / 2.0f) + qjeVar4.c;
                            float f6 = (f3 / 2.0f) + qjeVar4.d;
                            float f7 = TextureRenderer.this.transformedWidth / TextureRenderer.this.transformedHeight;
                            double d = paddingLeft - f5;
                            double d2 = (f4 - f6) / f7;
                            paddingLeft = ((float) ((Math.cos(-qjeVar.e) * d) - (Math.sin(-qjeVar.e) * d2))) + f5;
                            f4 = (((float) g19.d(-qjeVar.e, d2, Math.sin(-qjeVar.e) * d)) * f7) + f6;
                        }
                        qje qjeVar5 = pjeVar.b;
                        float f8 = this.measuredSize;
                        qje qjeVar6 = qjeVar;
                        float f9 = (f8 / qjeVar6.q) * qjeVar6.f;
                        qjeVar5.f = f9;
                        float f10 = (f8 / qjeVar6.r) * qjeVar6.g;
                        qjeVar5.g = f10;
                        qjeVar5.c = paddingLeft - (f9 / 2.0f);
                        qjeVar5.d = f4 - (f10 / 2.0f);
                        qjeVar5.e = qjeVar6.e;
                        if (qjeVar5.G == null) {
                            TextureRenderer.this.initStickerEntity(qjeVar5);
                        }
                    }
                };
                int i4 = pjeVar.offset;
                spannableString.setSpan(aoVar, i4, pjeVar.length + i4, 33);
            }
            i2 = i3;
        }
        c14Var.setText(p24.m(spannableString, c14Var.getPaint().getFontMetricsInt(), false, null, 0));
        c14Var.setTextColor(qjeVar.l);
        Editable text = c14Var.getText();
        if (text != null) {
            for (m24 m24Var : (m24[]) text.getSpans(0, text.length(), m24.class)) {
                m24Var.b = 0.85f;
            }
        }
        int i5 = qjeVar.p;
        c14Var.setGravity(i5 != 1 ? i5 != 2 ? 19 : 21 : 17);
        int i6 = qjeVar.p;
        if (i6 != 1) {
            boolean z = qo6.a0;
            i = (i6 == 2 ? !z : z) ? 3 : 2;
        } else {
            i = 4;
        }
        c14Var.setTextAlignment(i);
        c14Var.setHorizontallyScrolling(false);
        c14Var.setImeOptions(TLObject.FLAG_28);
        c14Var.setFocusableInTouchMode(true);
        c14Var.setInputType(c14Var.getInputType() | TLObject.FLAG_14);
        setBreakStrategy(c14Var);
        byte b2 = qjeVar.b;
        if (b2 == 0) {
            c14Var.setFrameColor(qjeVar.l);
            c14Var.setTextColor(an.B(qjeVar.l) >= 0.721f ? -16777216 : -1);
        } else if (b2 == 1) {
            c14Var.setFrameColor(an.B(qjeVar.l) >= 0.25f ? -1728053248 : -1711276033);
            c14Var.setTextColor(qjeVar.l);
        } else if (b2 == 2) {
            c14Var.setFrameColor(an.B(qjeVar.l) >= 0.25f ? -16777216 : -1);
            c14Var.setTextColor(qjeVar.l);
        } else if (b2 == 3) {
            c14Var.setFrameColor(0);
            c14Var.setTextColor(qjeVar.l);
        }
        if (qjeVar.a == 11) {
            c14Var.setMaxLines(3);
            jf1.v(c14Var, qjeVar.b);
        }
        c14Var.measure(View.MeasureSpec.makeMeasureSpec(qjeVar.q, TLObject.FLAG_30), View.MeasureSpec.makeMeasureSpec(qjeVar.r, TLObject.FLAG_30));
        c14Var.layout(0, 0, qjeVar.q, qjeVar.r);
        qjeVar.G = Bitmap.createBitmap(qjeVar.q, qjeVar.r, Bitmap.Config.ARGB_8888);
        Canvas canvas = new Canvas(qjeVar.G);
        if (qjeVar.a == 11 && qjeVar.X != null) {
            c14Var.setTallFrame(true);
            c14Var.setSpokenWords(qjeVar.X);
            c14Var.B(qjeVar.V);
            qjeVar.I = c14Var;
            qjeVar.J = canvas;
        }
        c14Var.draw(canvas);
    }

    private boolean isCollage() {
        return this.collageParts != null;
    }

    private void stepCollagePart(int i, rje rjeVar, long j) {
        fo foVar;
        float f;
        Bitmap r;
        long j2;
        long j3 = (j / 1000000) - rjeVar.f;
        float f2 = rjeVar.k;
        long j4 = rjeVar.o;
        long k = Utilities.k(j3, (long) (f2 * j4), (long) (rjeVar.j * j4));
        MediaCodecPlayer mediaCodecPlayer = rjeVar.B;
        if (mediaCodecPlayer != null) {
            mediaCodecPlayer.ensure(k);
            rjeVar.z.updateTexImage();
            return;
        }
        fo foVar2 = rjeVar.u;
        if (foVar2 != null) {
            int i2 = foVar2.d[3];
            boolean z = i2 <= 0;
            if ((k < i2 || (z && k > 1000)) && foVar2.h0 != null) {
                foVar2.h0.g(k, true);
            }
            do {
                foVar = rjeVar.u;
                int i3 = foVar.d[3];
                f = k;
                if ((rjeVar.v * 2.0f) + i3 >= f) {
                    break;
                }
                j2 = i3;
                if (foVar.h0 != null) {
                    foVar.h0.c(null, false, foVar.k0, foVar.l0, false);
                }
                foVar = rjeVar.u;
            } while (foVar.d[3] != j2);
            if ((z || f > foVar.d[3] - (rjeVar.v / 2.0f)) && (r = foVar.r(false)) != null) {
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
            if (a41.a && this.firstFrame) {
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
                mk4.b("stMatrix = " + ((Object) sb));
                this.firstFrame = false;
            } else {
                i = 33985;
            }
            if (this.blendEnabled) {
                GLES20.glDisable(3042);
                this.blendEnabled = false;
            }
            go4 go4Var = this.filterShaders;
            if (go4Var != null) {
                go4Var.P0 = this.mSTMatrix;
                go4Var.W0 = false;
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
                go4 go4Var2 = this.filterShaders;
                if (go4Var2 != null) {
                    i8 = go4Var2.g(i6 ^ 1);
                    go4 go4Var3 = this.filterShaders;
                    int i17 = go4Var3.X0;
                    i10 = go4Var3.Y0;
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
        ArrayList<qje> arrayList = this.mediaEntities;
        if (arrayList != null) {
            int size = arrayList.size();
            for (int i = 0; i < size; i++) {
                qje qjeVar = this.mediaEntities.get(i);
                RLottieNative rLottieNative = qjeVar.D;
                if (rLottieNative != null) {
                    rLottieNative.d();
                }
                fo foVar = qjeVar.K;
                if (foVar != null) {
                    foVar.u();
                }
                View view = qjeVar.I;
                if (view instanceof s04) {
                    s04 s04Var = (s04) view;
                    ao.release(s04Var, s04Var.I);
                }
                Bitmap bitmap = qjeVar.G;
                if (bitmap != null) {
                    bitmap.recycle();
                    qjeVar.G = null;
                }
            }
        }
        ArrayList<rje> arrayList2 = this.collageParts;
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

    public void setBreakStrategy(c14 c14Var) {
        c14Var.setBreakStrategy(0);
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
        l17 l17Var;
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
                mk4.g(e, true);
                this.videoMaskTexture = -1;
            }
        }
        if (this.blurPath != null && (l17Var = this.cropState) != null && l17Var.B != null) {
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
                int h = go4.h(35633, "attribute vec4 position;attribute vec2 inputTexCoord;varying vec2 vTextureCoord;void main() {gl_Position = position;vTextureCoord = inputTexCoord;}");
                int h2 = go4.h(35632, "varying highp vec2 vTextureCoord;uniform sampler2D blurImage;uniform sampler2D maskImage;void main() {gl_FragColor = texture2D(blurImage, vTextureCoord) * texture2D(maskImage, vTextureCoord).a;}");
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
            int h3 = go4.h(35633, "attribute vec4 position;attribute vec2 inputTexCoord;varying vec2 vTextureCoord;void main() {gl_Position = position;vTextureCoord = inputTexCoord;}");
            int h4 = go4.h(35632, "varying highp vec2 vTextureCoord;uniform sampler2D sTexture;void main() {gl_FragColor = texture2D(sTexture, vTextureCoord);}");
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
            int h5 = go4.h(35633, "attribute vec4 position;attribute vec2 inputTexCoord;varying vec2 vTextureCoord;void main() {gl_Position = position;vTextureCoord = inputTexCoord;}");
            int h6 = go4.h(35632, "#extension GL_OES_EGL_image_external : require\n" + "varying highp vec2 vTextureCoord;uniform sampler2D sTexture;void main() {gl_FragColor = texture2D(sTexture, vTextureCoord);}".replaceAll("sampler2D", "samplerExternalOES"));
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
        go4 go4Var = this.filterShaders;
        if (go4Var != null) {
            go4Var.a();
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
                    mk4.g(th, true);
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
                mk4.g(e2, true);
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
                qje qjeVar = this.mediaEntities.get(i19);
                byte b = qjeVar.a;
                if (b == 0 || b == 2 || b == 5) {
                    initStickerEntity(qjeVar);
                } else if (b == 1) {
                    initTextEntity(qjeVar);
                } else if (b == 3) {
                    initLocationEntity(qjeVar);
                } else if (b == 7) {
                    initLinkEntity(qjeVar);
                }
            }
        } catch (Throwable th2) {
            mk4.g(th2, true);
        }
    }

    private void drawTexture(boolean z, int i, float f, float f2, float f3, float f4, float f5, boolean z2) {
        drawTexture(z, i, f, f2, f3, f4, f5, z2, false, -1);
    }

    private void drawTexture(boolean z, int i) {
        drawTexture(z, i, -10000.0f, -10000.0f, -10000.0f, -10000.0f, 0.0f, false);
    }
}
