// default package

import android.content.Context;
import android.content.res.ColorStateList;
import android.graphics.Bitmap;
import android.graphics.BitmapShader;
import android.graphics.Canvas;
import android.graphics.Color;
import android.graphics.ColorFilter;
import android.graphics.ColorMatrixColorFilter;
import android.graphics.LinearGradient;
import android.graphics.Matrix;
import android.graphics.Paint;
import android.graphics.Path;
import android.graphics.PorterDuff;
import android.graphics.PorterDuffColorFilter;
import android.graphics.PorterDuffXfermode;
import android.graphics.RadialGradient;
import android.graphics.Rect;
import android.graphics.RectF;
import android.graphics.RenderNode;
import android.graphics.Shader;
import android.graphics.SweepGradient;
import android.graphics.Typeface;
import android.graphics.drawable.Drawable;
import android.graphics.drawable.RippleDrawable;
import android.hardware.Sensor;
import android.hardware.SensorManager;
import android.os.Build;
import android.os.SystemClock;
import android.text.Layout;
import android.text.SpannableStringBuilder;
import android.text.StaticLayout;
import android.text.TextPaint;
import android.text.TextUtils;
import android.util.LongSparseArray;
import android.util.SparseArray;
import android.util.SparseIntArray;
import android.view.MotionEvent;
import android.view.VelocityTracker;
import android.view.View;
import android.view.ViewConfiguration;
import android.view.animation.AnimationUtils;
import android.widget.OverScroller;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.HashMap;
import java.util.Iterator;
import java.util.Locale;
import java.util.Random;
import java.util.regex.Matcher;
import java.util.regex.Pattern;
import org.telegram.messenger.Utilities;
import org.telegram.messenger.beta.R;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.tl.TL_stars;
import org.telegram.ui.ActionBar.a;
import org.telegram.ui.Components.RLottieNative;
import org.telegram.ui.PremiumPreviewFragment;

/* compiled from: r8-map-id-ede014ad377370cd27a81a091cbb58786db49c0fd12431720994f51f7720ea39 */
/* loaded from: classes2.dex */
public final class q59 extends View {
    public static int[] D9;
    public static int[] E9;
    public static int[] F9;
    public static String J9;
    public static a49 K9;
    public static volatile byte[] N9;
    public static int O9;
    public static int P9;
    public static int Q9;
    public long A0;
    public final Paint A1;
    public final TextPaint A2;
    public boolean A3;
    public final Paint A4;
    public final float[] A5;
    public boolean A6;
    public final RectF A7;
    public long A8;
    public final float[] A9;
    public boolean B0;
    public final Paint B1;
    public String B2;
    public Bitmap B3;
    public final float B4;
    public final boolean[] B5;
    public boolean B6;
    public final LinearGradient B7;
    public long B8;
    public final Rect[] B9;
    public float C0;
    public final Paint C1;
    public int C2;
    public int[] C3;
    public final Paint C4;
    public int C5;
    public int C6;
    public final Paint C7;
    public float C8;
    public float D0;
    public final TextPaint D1;
    public boolean D2;
    public final Paint D3;
    public final Paint D4;
    public final LinearGradient D5;
    public final SweepGradient[] D6;
    public final Matrix D7;
    public float D8;
    public final long E;
    public float E0;
    public final TextPaint E1;
    public float E2;
    public final RectF E3;
    public final RectF E4;
    public final Paint E5;
    public float E6;
    public final RectF[] E7;
    public float E8;
    public final Matrix F;
    public long F0;
    private final Path F1;
    public float F2;
    public boolean F3;
    public final float[] F4;
    private final Path F5;
    public float F6;
    public float F7;
    public float F8;
    public n59 G;
    public boolean G0;
    private final Path G1;
    public float G2;
    public float G3;
    public final float[] G4;
    public final TextPaint G5;
    public float G6;
    public float G7;
    public float G8;
    public n59 H;
    public float H0;
    public final RectF H1;
    public long H2;
    public float H3;
    public final float[] H4;
    public Drawable H5;
    public float H6;
    public boolean H7;
    public float H8;
    public long I;
    public final TextPaint I0;
    public Object I1;
    public long I2;
    public float I3;
    public final float[] I4;
    public StaticLayout I5;
    public float I6;
    public int I7;
    public float I8;
    public final ArrayList J;
    public String J0;
    public Object J1;
    public boolean J2;
    public float J3;
    public final float[] J4;
    public int J5;
    public float J6;
    public final RectF J7;
    private final Path J8;
    public final HashMap K;
    public String K0;
    public int K1;
    public long K2;
    public float K3;
    public final long[] K4;
    public final RectF K5;
    public float K6;
    public final HashMap K7;
    public final RectF K8;
    public float L;
    public boolean L0;
    public final Drawable L1;
    public float L2;
    public float L3;
    public int L4;
    public final RectF L5;
    public float L6;
    public final HashMap L7;
    public final RectF L8;
    public float M;
    public final un M0;
    public final Drawable M1;
    public float M2;
    public float M3;
    public float M4;
    private final Path M5;
    public boolean M6;
    public int M7;
    public final RectF M8;
    public float N;
    public final float[] N0;
    public final Drawable N1;
    public float N2;
    public final m59 N3;
    public float N4;
    public final float[] N5;
    public long N6;
    public int N7;
    public long N8;
    public float O;
    public final float[] O0;
    public final Drawable O1;
    public long O2;
    public float O3;
    public final Paint O4;
    public float O5;
    public SensorManager O6;
    public float O7;
    public boolean O8;
    public float P;
    public final float[] P0;
    public final Drawable P1;
    public long P2;
    public float P3;
    public final Paint P4;
    public final Matrix P5;
    public final l59 P6;
    public float P7;
    public Bitmap P8;
    public float Q;
    public final float[] Q0;
    public final Drawable Q1;
    public String Q2;
    public float Q3;
    public final RectF Q4;
    public final Matrix Q5;
    public float Q6;
    public int Q7;
    public Bitmap Q8;
    public float R;
    public final float[] R0;
    public final Drawable R1;
    public float R2;
    public float R3;
    public float R4;
    public final LinearGradient R5;
    public float R6;
    public int R7;
    public final Paint R8;
    public boolean S;
    public final float[] S0;
    public final Drawable S1;
    public long S2;
    private final Path S3;
    public float S4;
    public final LongSparseArray S5;
    public float S6;
    public long S7;
    public final Paint S8;
    public boolean T;
    public final float[] T0;
    public final Drawable T1;
    public Bitmap T2;
    public Bitmap T3;
    public boolean T4;
    private final Path T5;
    public float T6;
    public long T7;
    public final RectF T8;
    public boolean U;
    public final float[] U0;
    public final Drawable U1;
    public final Paint U2;
    public Bitmap U3;
    public boolean U4;
    public boolean U5;
    public long U6;
    public long U7;
    public int U8;
    public boolean V;
    public final float[] V0;
    public final r59 V1;
    public boolean V2;
    public float V3;
    public float V4;
    public final RectF V5;
    public long V6;
    public final float V7;
    public String V8;
    public long W;
    public final float[] W0;
    public final Paint W1;
    public int W2;
    public float W3;
    public boolean W4;
    public final RectF W5;
    public boolean W6;
    public int W7;
    public boolean W8;
    public final float[] X0;
    public final String X1;
    public boolean X2;
    public float X3;
    public Bitmap X4;
    public final RectF X5;
    public final Matrix X6;
    public long X7;
    public int X8;
    public final float[] Y0;
    public final ee0 Y1;
    public long Y2;
    public final Paint Y3;
    public int[] Y4;
    public final LinearGradient Y5;
    private final Path Y6;
    public long Y7;
    public long Y8;
    public final float[] Z0;
    public final l79 Z1;
    public float Z2;
    public final int[] Z3;
    public int Z4;
    public final LinearGradient Z5;
    public final RectF Z6;
    public float Z7;
    public l79 Z8;
    public boolean a;
    public long a0;
    public final float[] a1;
    public final Paint a2;
    public Bitmap a3;
    public final int[] a4;
    public final Paint a5;
    public final Matrix a6;
    private final Path a7;
    public final RectF a8;
    public l79 a9;
    public final int b;
    public float b0;
    public final byte[] b1;
    public boolean b2;
    public Bitmap b3;
    public final float[] b4;
    public final Rect b5;
    public final Paint b6;
    private final Path b7;
    public final TextPaint b8;
    public l79 b9;
    public final gj4 c;
    public float c0;
    public final boolean[] c1;
    public int c2;
    public BitmapShader c3;
    public final float[] c4;
    public final RectF c5;
    public float c6;
    public int c7;
    public final TextPaint c8;
    public Object c9;
    public String d;
    public float d0;
    public int d1;
    public int d2;
    public final Paint d3;
    public final float[] d4;
    public final int[] d5;
    public long d6;
    public final RectF d7;
    public final TextPaint d8;
    public float d9;
    public String e;
    public float e0;
    public boolean e1;
    public final HashMap e2;
    public final Paint e3;
    public final float[] e4;
    public final float[] e5;
    public long e6;
    public final Matrix e7;
    public TextPaint e8;
    public String e9;
    public String f;
    public float f0;
    public final Random f1;
    public Runnable f2;
    public final Matrix f3;
    public int f4;
    public final float[] f5;
    public boolean f6;
    public final SparseArray f7;
    public final TextPaint f8;
    public long f9;
    public float g0;
    public float g1;
    public boolean g2;
    public final RectF g3;
    public float[] g4;
    public final float[] g5;
    public boolean g6;
    public final Drawable[] g7;
    public StaticLayout g8;
    public float g9;
    public boolean h;
    public float h0;
    public float h1;
    public boolean h2;
    public float h3;
    public float[] h4;
    public final float[] h5;
    public int h6;
    public final RectF h7;
    public int h8;
    public boolean h9;
    public float i0;
    public int i1;
    public Bitmap i2;
    public boolean i3;
    public float[] i4;
    public final float[] i5;
    public int i6;
    public final RectF i7;
    public boolean i8;
    public float i9;
    public float j0;
    public float j1;
    public final int[] j2;
    public boolean j3;
    public int j4;
    public final boolean[] j5;
    public int j6;
    public final RectF j7;
    public final String j8;
    public float j9;
    public float k0;
    public float k1;
    public t2b k2;
    public byte k3;
    public int k4;
    public int k5;
    public float k6;
    public final RectF k7;
    public final String k8;
    public float k9;
    public VelocityTracker l0;
    public float l1;
    public final lx2 l2;
    public final float[] l3;
    public PorterDuffColorFilter l4;
    public float l5;
    public float l6;
    public final RectF l7;
    public em l8;
    public final OverScroller l9;
    public float m0;
    public float m1;
    public final j59 m2;
    public final float[] m3;
    public int m4;
    public float m5;
    public float m6;
    public boolean m7;
    public l79 m8;
    public final ViewConfiguration m9;
    public o59 n;
    public float n0;
    public String n1;
    public boolean n2;
    public final int[] n3;
    public float n4;
    public StaticLayout n5;
    public float n6;
    public boolean n7;
    public long n8;
    public VelocityTracker n9;
    public float o0;
    public int o1;
    public long o2;
    public final int[] o3;
    public float o4;
    public boolean o5;
    public final float[] o6;
    public float o7;
    public boolean o8;
    public boolean o9;
    public float p0;
    public String p1;
    public long p2;
    public final float[] p3;
    public float p4;
    public final float[] p5;
    public final Paint p6;
    public float p7;
    public TLRPC.TL_inputStickerSetShortName p8;
    public boolean p9;
    public float q0;
    public String q1;
    public long q2;
    public final float[] q3;
    public float q4;
    public final float[] q5;
    public float q6;
    public long q7;
    public TLRPC.Document q8;
    public final j59 q9;
    public o59 r;
    public int r0;
    public final RectF r1;
    public float r2;
    public float r3;
    public float r4;
    public final float[] r5;
    public boolean r6;
    public boolean r7;
    public long r8;
    public final RippleDrawable[] r9;
    public float s;
    public long s0;
    public boolean s1;
    public long s2;
    public final double[] s3;
    public float s4;
    public final float[] s5;
    public float s6;
    public float s7;
    public LinearGradient[] s8;
    public int s9;
    public final b49 t0;
    public float t1;
    public final RectF t2;
    public final double[] t3;
    public final long[] t4;
    public final float[] t5;
    public boolean t6;
    public float t7;
    public int[] t8;
    public final Paint t9;
    public a49 u0;
    public float u1;
    public boolean u2;
    public final double[] u3;
    public final float[] u4;
    public final float[] u5;
    public Object u6;
    public long u7;
    public final cs9 u8;
    private final Path u9;
    public a49 v0;
    public long v1;
    public float v2;
    public int v3;
    public final float[] v4;
    public final float[] v5;
    public float v6;
    public final RectF v7;
    public int v8;
    public final float[] v9;
    public long w;
    public boolean w0;
    public final ArrayList w1;
    public String w2;
    public int w3;
    public final float[] w4;
    public final float[] w5;
    public int w6;
    public long w7;
    public int w8;
    public final float[] w9;
    public float x;
    public boolean x0;
    public long x1;
    public String x2;
    public float x3;
    public final float[] x4;
    public final float[] x5;
    public int x6;
    public float x7;
    public float x8;
    public final long[] x9;
    public float y;
    public boolean y0;
    public boolean y1;
    public String y2;
    public float y3;
    public final long[] y4;
    public final float[] y5;
    public final SparseIntArray y6;
    public float y7;
    public float y8;
    public final long[] y9;
    public boolean z0;
    public final HashMap z1;
    public String z2;
    public float z3;
    public final boolean[] z4;
    public final float[] z5;
    public int z6;
    public float z7;
    public final RectF[] z8;
    public final float[] z9;
    public static final String[] C9 = {"❤️", "🔥", "🎉", "😎", "🚀", "💎", "💙", "✨", "⭐", "🍀", "🐸", "🦄", "🌈", "🍕", "👻", "🍒", "🌸", "⚡", "🏆", "🎁", "👀", "😍", "🥳", "🤩", "🐱", "🐶", "🦋", "🌙", "☀️", "🍓", "🍩", "🎈", "🎮", "🎧", "💜", "🌊"};
    public static int G9 = le0.b("Black");
    public static int H9 = le0.b("Neon Blue");
    public static final int I9 = pl.M(70.0f);
    public static final float L9 = 0.309017f;
    public static final float M9 = 0.95105654f;
    public static final k63 R9 = new k63(0.16d, 1.0d, 0.3d, 1.0d);

    /* JADX WARN: Type inference failed for: r11v18, types: [j59] */
    /* JADX WARN: Type inference failed for: r3v26, types: [j59] */
    public q59(Context context, int i, String str, String str2, boolean z, gj4 gj4Var) {
        super(context);
        a49 c;
        final byte b = 1;
        this.a = true;
        this.s = 1.0f;
        this.E = AnimationUtils.currentAnimationTimeMillis();
        this.F = new Matrix();
        this.G = new n59();
        this.J = new ArrayList();
        this.K = new HashMap();
        Paint paint = new Paint(3);
        PorterDuff.Mode mode = PorterDuff.Mode.SRC_IN;
        paint.setColorFilter(new PorterDuffColorFilter(-1, mode));
        this.N = -1.0f;
        this.t0 = new b49();
        this.x0 = true;
        this.y0 = true;
        this.E0 = 0.0f;
        this.H0 = 1.0f;
        this.I0 = new TextPaint(1);
        this.J0 = "";
        this.K0 = "";
        this.N0 = new float[es7.q5];
        this.O0 = new float[es7.q5];
        this.P0 = new float[es7.q5];
        this.Q0 = new float[es7.q5];
        this.R0 = new float[es7.q5];
        this.S0 = new float[es7.q5];
        this.T0 = new float[es7.q5];
        this.U0 = new float[es7.q5];
        this.V0 = new float[es7.q5];
        this.W0 = new float[es7.q5];
        this.X0 = new float[es7.q5];
        this.Y0 = new float[es7.q5];
        this.Z0 = new float[es7.q5];
        this.a1 = new float[es7.q5];
        this.b1 = new byte[es7.q5];
        this.c1 = new boolean[es7.q5];
        this.f1 = new Random();
        final byte b2 = 0;
        this.i1 = 0;
        this.r1 = new RectF();
        this.w1 = new ArrayList();
        this.z1 = new HashMap();
        this.A1 = new Paint(1);
        this.B1 = new Paint(1);
        this.C1 = new Paint(1);
        this.D1 = new TextPaint(1);
        this.E1 = new TextPaint(1);
        this.F1 = new Path();
        this.G1 = new Path();
        this.H1 = new RectF();
        this.K1 = -1;
        this.W1 = new Paint(1);
        this.X1 = qf6.M0(2131746184, null);
        this.a2 = new Paint(1);
        this.c2 = 1;
        this.e2 = new HashMap();
        this.j2 = new int[3];
        this.l2 = new lx2(this, (byte) 3);
        this.m2 = new Runnable(this) { // from class: j59
            public final /* synthetic */ q59 b;

            {
                this.b = this;
            }

            @Override // java.lang.Runnable
            public final void run() {
                TLRPC.Document document;
                int lastIndexOf;
                int M;
                byte b3 = b2;
                q59 q59Var = this.b;
                switch (b3) {
                    case 0:
                        ArrayList arrayList = q59Var.w1;
                        for (int i2 = 0; i2 < Math.min(arrayList.size(), 9); i2++) {
                            TL_stars.TL_starGiftUnique tL_starGiftUnique = (TL_stars.TL_starGiftUnique) arrayList.get(i2);
                            ArrayList<TL_stars.StarGiftAttribute> arrayList2 = tL_starGiftUnique.attributes;
                            int size = arrayList2.size();
                            int i3 = 0;
                            while (i3 < size) {
                                TL_stars.StarGiftAttribute starGiftAttribute = arrayList2.get(i3);
                                i3++;
                                TL_stars.StarGiftAttribute starGiftAttribute2 = starGiftAttribute;
                                if ((starGiftAttribute2 instanceof TL_stars.starGiftAttributeModel) && (document = ((TL_stars.starGiftAttributeModel) starGiftAttribute2).document) != null) {
                                    q59Var.g0(tL_starGiftUnique.id, document);
                                }
                            }
                            q59Var.l1(tL_starGiftUnique);
                        }
                        break;
                    default:
                        ArrayList arrayList3 = q59Var.J;
                        if (q59Var.g1 >= 0.5f && q59Var.i1 == 1 && !q59Var.p9) {
                            float f = q59Var.i9;
                            float f2 = q59Var.j9;
                            float width = (q59Var.getWidth() - pl.M(28.0f)) / 6.0f;
                            float f3 = q59Var.k1 + f2;
                            RectF rectF = q59Var.v7;
                            float M2 = f3 - (rectF.top + pl.M(16.0f));
                            int i4 = -1;
                            if (M2 >= 0.0f && f >= pl.M(14.0f) && f2 >= rectF.top + pl.M(8.0f) && (M = (((int) (M2 / width)) * 6) + ((int) ((f - pl.M(14.0f)) / width))) >= 0 && M < 36) {
                                i4 = M;
                            }
                            if (i4 >= 0) {
                                String[] strArr = q59.C9;
                                if (arrayList3.contains(strArr[i4]) && (lastIndexOf = arrayList3.lastIndexOf(strArr[i4])) >= 0) {
                                    arrayList3.remove(lastIndexOf);
                                    q59Var.c();
                                    q59Var.i0();
                                    break;
                                }
                            }
                        }
                        break;
                }
            }
        };
        this.r2 = 1.0f;
        this.t2 = new RectF();
        TextPaint textPaint = new TextPaint(1);
        this.A2 = textPaint;
        textPaint.setTypeface(pl.o());
        this.C2 = -1;
        this.G2 = -1.0f;
        this.N2 = -1.0f;
        this.P2 = -1L;
        this.Q2 = "";
        this.R2 = -1.0f;
        this.U2 = new Paint(3);
        this.Z2 = 1.0f;
        this.d3 = new Paint(2);
        this.e3 = new Paint(3);
        this.f3 = new Matrix();
        this.g3 = new RectF();
        this.l3 = new float[14];
        this.m3 = new float[14];
        this.n3 = new int[7];
        this.o3 = new int[7];
        this.p3 = new float[15];
        this.q3 = new float[15];
        this.r3 = -1.0f;
        this.s3 = new double[3];
        this.t3 = new double[3];
        this.u3 = new double[3];
        this.v3 = pl.m;
        this.w3 = pl.n;
        this.D3 = new Paint(2);
        this.E3 = new RectF();
        this.I3 = 5.0f;
        this.J3 = -0.7071f;
        this.K3 = 0.7071f;
        this.N3 = new m59();
        this.P3 = 1.0f;
        this.Q3 = -1.0f;
        this.S3 = new Path();
        this.V3 = -1.0f;
        this.W3 = -1.0f;
        this.X3 = -1.0f;
        Paint paint2 = new Paint(2);
        this.Y3 = paint2;
        PorterDuff.Mode mode2 = PorterDuff.Mode.DST_OUT;
        paint2.setXfermode(new PorterDuffXfermode(mode2));
        this.Z3 = new int[1024];
        this.a4 = new int[1024];
        this.b4 = new float[1024];
        this.c4 = new float[1024];
        this.d4 = new float[1024];
        this.e4 = new float[1024];
        this.k4 = -1;
        this.m4 = -1;
        this.t4 = new long[2048];
        this.u4 = new float[2048];
        this.v4 = new float[2048];
        this.w4 = new float[2048];
        this.x4 = new float[2048];
        this.y4 = new long[2048];
        this.z4 = new boolean[2048];
        Paint paint3 = new Paint(2);
        this.A4 = paint3;
        paint3.setColorFilter(new PorterDuffColorFilter(-1, mode));
        this.B4 = (float) Math.random();
        this.C4 = new Paint(2);
        this.D4 = new Paint(2);
        this.E4 = new RectF();
        this.F4 = new float[96];
        this.G4 = new float[96];
        this.H4 = new float[96];
        this.I4 = new float[96];
        this.J4 = new float[96];
        this.K4 = new long[96];
        this.O4 = new Paint(2);
        Paint paint4 = new Paint(2);
        this.P4 = paint4;
        paint4.setColorFilter(new PorterDuffColorFilter(-1, mode));
        this.Q4 = new RectF();
        this.R4 = 1.0f;
        this.S4 = 1.0f;
        this.U4 = true;
        this.V4 = 1.0f;
        this.a5 = new Paint(2);
        this.b5 = new Rect();
        this.c5 = new RectF();
        this.d5 = new int[4];
        this.e5 = new float[4];
        this.f5 = new float[4];
        this.g5 = new float[es7.O3];
        this.h5 = new float[es7.O3];
        this.i5 = new float[es7.O3];
        this.j5 = new boolean[es7.O3];
        this.p5 = new float[es7.O3];
        this.q5 = new float[es7.O3];
        this.r5 = new float[es7.O3];
        this.s5 = new float[es7.O3];
        this.t5 = new float[es7.O3];
        this.u5 = new float[es7.O3];
        this.v5 = new float[es7.O3];
        this.w5 = new float[es7.O3];
        this.x5 = new float[es7.O3];
        this.y5 = new float[es7.O3];
        this.z5 = new float[es7.O3];
        this.A5 = new float[es7.O3];
        this.B5 = new boolean[es7.O3];
        Shader.TileMode tileMode = Shader.TileMode.CLAMP;
        LinearGradient linearGradient = new LinearGradient(0.0f, 0.0f, 1.0f, 0.0f, -16777216, 0, tileMode);
        this.D5 = linearGradient;
        Paint paint5 = new Paint(1);
        this.E5 = paint5;
        paint5.setShader(linearGradient);
        paint5.setXfermode(new PorterDuffXfermode(mode2));
        this.F5 = new Path();
        this.G5 = new TextPaint(65);
        this.K5 = new RectF();
        this.L5 = new RectF();
        this.M5 = new Path();
        this.N5 = new float[7];
        this.P5 = new Matrix();
        this.Q5 = new Matrix();
        this.R5 = new LinearGradient(0.0f, 0.0f, 1.0f, 0.0f, new int[]{16777215, -1, 16777215}, new float[]{0.0f, 0.88f, 1.0f}, tileMode);
        this.S5 = new LongSparseArray();
        this.T5 = new Path();
        this.V5 = new RectF();
        this.W5 = new RectF();
        this.X5 = new RectF();
        this.Y5 = new LinearGradient(0.0f, 0.0f, 1.0f, 0.0f, 16777215, -1, tileMode);
        this.Z5 = new LinearGradient(0.0f, 0.0f, 1.0f, 0.0f, -1, 16777215, tileMode);
        this.a6 = new Matrix();
        this.b6 = new Paint();
        this.m6 = 0.85f;
        this.o6 = new float[es7.q5];
        Paint paint6 = new Paint();
        this.p6 = paint6;
        PorterDuff.Mode mode3 = PorterDuff.Mode.DST_IN;
        paint6.setXfermode(new PorterDuffXfermode(mode3));
        this.q6 = 1.0f;
        this.r6 = true;
        this.v6 = -1.0f;
        this.w6 = -1;
        this.y6 = new SparseIntArray();
        this.z6 = -1;
        this.C6 = -1;
        this.D6 = new SweepGradient[4];
        this.P6 = new l59(this);
        this.X6 = new Matrix();
        this.Y6 = new Path();
        this.Z6 = new RectF();
        this.a7 = new Path();
        this.b7 = new Path();
        this.c7 = -1;
        this.d7 = new RectF();
        this.e7 = new Matrix();
        this.f7 = new SparseArray();
        this.h7 = new RectF();
        this.i7 = new RectF();
        this.j7 = new RectF();
        this.k7 = new RectF();
        this.l7 = new RectF();
        this.o7 = 1.0f;
        this.p7 = 1.0f;
        this.s7 = 1.0f;
        this.t7 = 1.0f;
        this.v7 = new RectF();
        this.A7 = new RectF();
        LinearGradient linearGradient2 = new LinearGradient(0.0f, 0.0f, 0.0f, 1.0f, new int[]{0, 805306368, -1627389952, -285212672, -16777216}, new float[]{0.0f, 0.25f, 0.5f, 0.75f, 1.0f}, tileMode);
        this.B7 = linearGradient2;
        Paint paint7 = new Paint();
        this.C7 = paint7;
        paint7.setXfermode(new PorterDuffXfermode(mode3));
        paint7.setShader(linearGradient2);
        this.D7 = new Matrix();
        this.E7 = new RectF[]{new RectF(), new RectF(), new RectF(), new RectF(), new RectF(), new RectF()};
        this.F7 = -1.0f;
        this.G7 = -1.0f;
        this.J7 = new RectF();
        this.K7 = new HashMap();
        this.L7 = new HashMap();
        this.M7 = -1;
        this.N7 = G9;
        this.Q7 = -1;
        this.R7 = -1;
        this.V7 = pl.M(20.17f);
        this.W7 = -1;
        this.Y7 = -1L;
        this.Z7 = 1.0f;
        this.a8 = new RectF();
        this.b8 = new TextPaint(1);
        this.c8 = new TextPaint(1);
        this.d8 = new TextPaint(1);
        TextPaint textPaint2 = new TextPaint(es7.M1);
        this.f8 = textPaint2;
        textPaint2.setXfermode(new PorterDuffXfermode(mode2));
        this.j8 = qf6.M0(2131746206, null);
        this.k8 = qf6.M0(2131746216, null);
        int[] iArr = le0.b;
        this.s8 = new LinearGradient[iArr.length];
        this.t8 = new int[iArr.length];
        this.u8 = new cs9();
        this.v8 = -100;
        this.w8 = -100;
        this.z8 = new RectF[]{new RectF(), new RectF(), new RectF()};
        this.J8 = new Path();
        this.K8 = new RectF();
        this.L8 = new RectF();
        this.M8 = new RectF();
        this.R8 = new Paint(3);
        this.S8 = new Paint(1);
        this.T8 = new RectF();
        this.d9 = -1.0f;
        this.l9 = new OverScroller(getContext());
        this.m9 = ViewConfiguration.get(getContext());
        this.q9 = new Runnable(this) { // from class: j59
            public final /* synthetic */ q59 b;

            {
                this.b = this;
            }

            @Override // java.lang.Runnable
            public final void run() {
                TLRPC.Document document;
                int lastIndexOf;
                int M;
                byte b3 = b;
                q59 q59Var = this.b;
                switch (b3) {
                    case 0:
                        ArrayList arrayList = q59Var.w1;
                        for (int i2 = 0; i2 < Math.min(arrayList.size(), 9); i2++) {
                            TL_stars.TL_starGiftUnique tL_starGiftUnique = (TL_stars.TL_starGiftUnique) arrayList.get(i2);
                            ArrayList<TL_stars.StarGiftAttribute> arrayList2 = tL_starGiftUnique.attributes;
                            int size = arrayList2.size();
                            int i3 = 0;
                            while (i3 < size) {
                                TL_stars.StarGiftAttribute starGiftAttribute = arrayList2.get(i3);
                                i3++;
                                TL_stars.StarGiftAttribute starGiftAttribute2 = starGiftAttribute;
                                if ((starGiftAttribute2 instanceof TL_stars.starGiftAttributeModel) && (document = ((TL_stars.starGiftAttributeModel) starGiftAttribute2).document) != null) {
                                    q59Var.g0(tL_starGiftUnique.id, document);
                                }
                            }
                            q59Var.l1(tL_starGiftUnique);
                        }
                        break;
                    default:
                        ArrayList arrayList3 = q59Var.J;
                        if (q59Var.g1 >= 0.5f && q59Var.i1 == 1 && !q59Var.p9) {
                            float f = q59Var.i9;
                            float f2 = q59Var.j9;
                            float width = (q59Var.getWidth() - pl.M(28.0f)) / 6.0f;
                            float f3 = q59Var.k1 + f2;
                            RectF rectF = q59Var.v7;
                            float M2 = f3 - (rectF.top + pl.M(16.0f));
                            int i4 = -1;
                            if (M2 >= 0.0f && f >= pl.M(14.0f) && f2 >= rectF.top + pl.M(8.0f) && (M = (((int) (M2 / width)) * 6) + ((int) ((f - pl.M(14.0f)) / width))) >= 0 && M < 36) {
                                i4 = M;
                            }
                            if (i4 >= 0) {
                                String[] strArr = q59.C9;
                                if (arrayList3.contains(strArr[i4]) && (lastIndexOf = arrayList3.lastIndexOf(strArr[i4])) >= 0) {
                                    arrayList3.remove(lastIndexOf);
                                    q59Var.c();
                                    q59Var.i0();
                                    break;
                                }
                            }
                        }
                        break;
                }
            }
        };
        this.r9 = new RippleDrawable[12];
        ColorStateList.valueOf(738197503);
        ColorStateList.valueOf(335544320);
        this.s9 = -1;
        this.t9 = new Paint(1);
        this.u9 = new Path();
        this.v9 = new float[12];
        this.w9 = new float[12];
        this.x9 = new long[12];
        this.y9 = new long[12];
        this.z9 = new float[12];
        this.A9 = new float[12];
        this.B9 = new Rect[12];
        for (int i2 = 0; i2 < 12; i2++) {
            this.B9[i2] = new Rect();
        }
        this.b = i;
        this.d = str;
        this.f = str2;
        this.h = z;
        this.c = gj4Var;
        this.N1 = w(R.drawable.msg_share);
        this.O1 = w(R.drawable.msg_download);
        this.P1 = w(R.drawable.msg_qr_scan);
        this.W1.setTypeface(pl.o());
        Drawable w = w(R.drawable.msg_colors);
        this.Q1 = w;
        Drawable w2 = w(R.drawable.input_smile);
        this.R1 = w2;
        Drawable w3 = w(R.drawable.menu_gift);
        this.S1 = w3;
        this.Y1 = new ee0(true);
        this.T1 = w(R.drawable.msg_retry);
        this.U1 = w(R.drawable.msg_recent);
        this.V1 = new r59();
        this.L1 = w(R.drawable.msg_copy);
        this.M1 = w(R.drawable.menu_premium_main);
        this.g7 = new Drawable[]{w, w2, w3};
        l79 l79Var = new l79(R.raw.plane_logo_plain, pl.M(60.0f), pl.M(60.0f), false, null);
        this.Z1 = l79Var;
        l79Var.N(this);
        l79Var.G(1);
        l79Var.setCallback(this);
        l79Var.start();
        Paint paint8 = this.a2;
        Paint.Style style = Paint.Style.STROKE;
        paint8.setStyle(style);
        this.a2.setStrokeCap(Paint.Cap.ROUND);
        this.a2.setXfermode(new PorterDuffXfermode(PorterDuff.Mode.CLEAR));
        this.D1.setTextSize(pl.M(11.0f));
        this.E1.setTypeface(pl.o());
        this.B1.setStyle(style);
        un unVar = new un(false, true, true);
        this.M0 = unVar;
        unVar.w(pl.M(11.0f));
        unVar.n(0.35f, 280L, k63.h);
        unVar.setCallback(this);
        unVar.b = 3;
        o59 t = t(G9);
        this.n = t;
        this.c7 = W0(t.c);
        if (str != null) {
            String str3 = this.d;
            if (!str3.equals(J9) || (c = K9) == null) {
                c = b49.c(str3, pl.M(240.0f), u64.c, 0.75f, null);
                this.u0 = c;
                K9 = c;
                J9 = str3;
            } else {
                this.u0 = c;
            }
            this.t0.a(c);
        }
        t1(false);
    }

    public static void C0(double d, double d2, double d3, double[] dArr) {
        double d4 = (0.2158037573d * d3) + (0.3963377774d * d2) + d;
        double d5 = (d - (0.1055613458d * d2)) - (0.0638541728d * d3);
        double d6 = (d - (d2 * 0.0894841775d)) - (d3 * 1.291485548d);
        double d7 = d4 * d4 * d4;
        double d8 = d5 * d5 * d5;
        double d9 = d6 * d6 * d6;
        dArr[0] = (0.2309699292d * d9) + ((4.0767416621d * d7) - (3.3077115913d * d8));
        dArr[1] = ((2.6097574011d * d8) + ((-1.2684380046d) * d7)) - (0.3413193965d * d9);
        dArr[2] = (d9 * 1.707614701d) + ((d7 * (-0.0041960863d)) - (d8 * 0.7034186147d));
    }

    public static int D0(float f, float f2, float f3, int i) {
        float h1 = h1(Color.red(i));
        float h12 = h1(Color.green(i));
        float h13 = h1(Color.blue(i));
        float cbrt = (float) Math.cbrt((0.051445995f * h13) + (0.53633255f * h12) + (0.41222146f * h1));
        float cbrt2 = (float) Math.cbrt((0.10739696f * h13) + (0.6806995f * h12) + (0.2119035f * h1));
        float cbrt3 = (float) Math.cbrt((h13 * 0.6299787f) + (h12 * 0.28171885f) + (h1 * 0.08830246f));
        float f4 = (0.4505937f * cbrt3) + ((1.9779985f * cbrt) - (2.4285922f * cbrt2));
        float f5 = ((cbrt2 * 0.78277177f) + (cbrt * 0.025904037f)) - (cbrt3 * 0.80867577f);
        float hypot = (float) Math.hypot(f4, f5);
        float min = hypot > 1.0E-5f ? Math.min(f3, f2 * hypot) / hypot : 0.0f;
        float f6 = f4 * min;
        float f7 = f5 * min;
        float f8 = (0.21580376f * f7) + (0.39633778f * f6) + f;
        float f9 = (f - (0.105561346f * f6)) - (0.06385417f * f7);
        float f10 = (f - (f6 * 0.08948418f)) - (f7 * 1.2914855f);
        float f11 = f8 * f8 * f8;
        float f12 = f9 * f9 * f9;
        float f13 = f10 * f10 * f10;
        return Color.rgb(w0((0.23096994f * f13) + ((4.0767417f * f11) - (3.3077116f * f12))), w0(((2.6097574f * f12) + ((-1.268438f) * f11)) - (0.34131938f * f13)), w0((f13 * 1.7076147f) + ((f11 * (-0.0041960864f)) - (f12 * 0.7034186f))));
    }

    public static float S(float f, float f2) {
        float f3 = f - 1.0f;
        return a10.x(f2, f3, f3, ((f2 + 1.0f) * f3 * f3 * f3) + 1.0f);
    }

    public static int W0(int i) {
        double[] dArr = new double[3];
        double[] dArr2 = new double[3];
        n1(i, dArr);
        double hypot = Math.hypot(dArr[1], dArr[2]);
        if (hypot < 0.03d) {
            return -1;
        }
        b0(0.96d, Math.min(0.06d, hypot * 0.7d), Math.atan2(dArr[2], dArr[1]), dArr2);
        return Color.rgb((int) Math.round(r(d0(r(dArr2[0]))) * 255.0d), (int) Math.round(r(d0(r(dArr2[1]))) * 255.0d), (int) Math.round(r(d0(r(dArr2[2]))) * 255.0d));
    }

    public static int Z0(int i) {
        double[] dArr = new double[3];
        mo2.j(i, dArr);
        return mo2.o(mo2.b(Math.min(96.0d, dArr[0] + 24.0d), dArr[1] * 0.75d, dArr[2] * 0.75d), 26);
    }

    public static int a(float f, int i) {
        return mo2.o(i, (int) (Utilities.l(f) * Color.alpha(i)));
    }

    public static void b0(double d, double d2, double d3, double[] dArr) {
        double cos = Math.cos(d3);
        double sin = Math.sin(d3);
        C0(d, d2 * cos, d2 * sin, dArr);
        if (p0(dArr)) {
            return;
        }
        double d4 = 0.0d;
        double d5 = d2;
        for (int i = 0; i < 14; i++) {
            double d6 = (d4 + d5) / 2.0d;
            C0(d, d6 * cos, d6 * sin, dArr);
            if (p0(dArr)) {
                d4 = d6;
            } else {
                d5 = d6;
            }
        }
        C0(d, d4 * cos, d4 * sin, dArr);
    }

    public static float c0(double d) {
        return (float) (d - Math.floor(d));
    }

    public static double d0(double d) {
        return d <= 0.0031308d ? d * 12.92d : (Math.pow(d, 0.4166666666666667d) * 1.055d) - 0.055d;
    }

    public static float e1(boolean z, boolean z2, float f) {
        if (!z) {
            if (!z2) {
                f -= 0.135f;
            }
            if (f <= 0.0f) {
                return 0.0f;
            }
            if (f < 0.315f) {
                return h(f / 0.315f);
            }
        } else if (f > 0.0f) {
            return dq1.x(f, 0.18f, 1.0f, 0.0f);
        }
        return 1.0f;
    }

    public static float f1(float f, float f2, float f3) {
        float l = Utilities.l((f3 - f) / (f2 - f));
        return zzb.z(l, 2.0f, 3.0f, l * l);
    }

    public static int g(float f, int i) {
        return (((int) (Math.max(0.0f, Math.min(1.0f, f)) * 255.0f)) << 24) | (i & 16777215);
    }

    public static double g1(double d, double d2, double d3) {
        if (d <= 0.0d) {
            return 0.0d;
        }
        double d4 = 6.283185307179586d / d3;
        double d5 = 1.0d - (d2 * d2);
        double sqrt = Math.sqrt(d5) * d4;
        double d6 = sqrt * d;
        return 1.0d - (((Math.sin(d6) * (d2 / Math.sqrt(d5))) + Math.cos(d6)) * Math.exp(((-d2) * d4) * d));
    }

    public static float h(float f) {
        float f2 = f - 1.0f;
        return a10.x(f2, 1.70158f, f2, (2.70158f * f2 * f2 * f2) + 1.0f);
    }

    public static float h1(int i) {
        float f = i / 255.0f;
        return f <= 0.04045f ? f / 12.92f : (float) Math.pow((f + 0.055f) / 1.055f, 2.4000000953674316d);
    }

    public static boolean i() {
        return vy.q() && hc6.e(256);
    }

    public static float j(long j, float f, float f2) {
        if (j == 0) {
            return 1.0f;
        }
        float currentAnimationTimeMillis = (AnimationUtils.currentAnimationTimeMillis() - j) / 320.0f;
        if (currentAnimationTimeMillis <= 0.0f || currentAnimationTimeMillis >= 1.0f) {
            return 1.0f;
        }
        if (currentAnimationTimeMillis < 0.25f) {
            return (f * ((float) Math.sin((currentAnimationTimeMillis * 1.5707963267948966d) / 0.25d))) + 1.0f;
        }
        if (currentAnimationTimeMillis < 0.6f) {
            float f3 = (currentAnimationTimeMillis - 0.25f) / 0.35f;
            return pl.T1(f + 1.0f, 1.0f - f2, zzb.z(f3, 2.0f, 3.0f, f3 * f3));
        }
        float f4 = (currentAnimationTimeMillis - 0.6f) / 0.4f;
        return pl.T1(1.0f - f2, 1.0f, zzb.z(f4, 2.0f, 3.0f, f4 * f4));
    }

    public static void k() {
        if (D9 == null) {
            int length = le0.b.length;
            D9 = new int[length];
            E9 = new int[length];
            F9 = new int[length];
            for (int i = 0; i < length; i++) {
                D9[i] = x(le0.b[i], false);
                E9[i] = x(le0.c[i], true);
                F9[i] = v(D9[i], E9[i]);
            }
        }
    }

    public static float k0(int i, int i2, int i3) {
        int i4 = (i3 * 1442695041) + (i2 * 668265263) + (i * 374761393);
        int i5 = (i4 ^ (i4 >>> 13)) * 1274126177;
        return ((i5 ^ (i5 >>> 16)) & 65535) / 65535.0f;
    }

    public static int k1(int i, int i2) {
        int i3 = i | (-16777216);
        int i4 = i2 | (-16777216);
        if (mo2.g(i3, i4) < 1.15d) {
            double[] dArr = new double[3];
            mo2.j(i3, dArr);
            for (int i5 = 0; i5 < 40 && mo2.g(i3, i4) < 1.15d; i5++) {
                double max = Math.max(0.0d, dArr[0] - 2.0d);
                dArr[0] = max;
                i3 = mo2.b(max, dArr[1], dArr[2]);
            }
        }
        return mo2.o(i3, 95);
    }

    public static boolean m0(float f, float f2, RectF rectF) {
        float M = pl.M(8.0f);
        return !rectF.isEmpty() && f >= rectF.left - M && f <= rectF.right + M && f2 >= rectF.top - M && f2 <= rectF.bottom + M;
    }

    public static void n1(int i, double[] dArr) {
        double v0 = v0(Color.red(i) / 255.0d);
        double v02 = v0(Color.green(i) / 255.0d);
        double v03 = v0(Color.blue(i) / 255.0d);
        double cbrt = Math.cbrt((0.0514459929d * v03) + (0.5363325363d * v02) + (0.4122214708d * v0));
        double cbrt2 = Math.cbrt((0.1073969566d * v03) + (0.6806995451d * v02) + (0.2119034982d * v0));
        double cbrt3 = Math.cbrt((v03 * 0.6299787005d) + (v02 * 0.2817188376d) + (v0 * 0.0883024619d));
        dArr[0] = ((0.793617785d * cbrt2) + (0.2104542553d * cbrt)) - (0.0040720468d * cbrt3);
        dArr[1] = (0.4505937099d * cbrt3) + ((1.9779984951d * cbrt) - (2.428592205d * cbrt2));
        dArr[2] = ((cbrt2 * 0.7827717662d) + (cbrt * 0.0259040371d)) - (cbrt3 * 0.808675766d);
    }

    public static boolean p0(double[] dArr) {
        double d = dArr[0];
        if (d >= -1.0E-4d && d <= 1.0001d) {
            double d2 = dArr[1];
            if (d2 >= -1.0E-4d && d2 <= 1.0001d) {
                double d3 = dArr[2];
                if (d3 >= -1.0E-4d && d3 <= 1.0001d) {
                    return true;
                }
            }
        }
        return false;
    }

    public static Bitmap q0(Bitmap bitmap, Bitmap bitmap2, int i) {
        int width = bitmap.getWidth();
        int height = bitmap.getHeight();
        int i2 = width * height;
        int[] iArr = new int[i2];
        bitmap.getPixels(iArr, 0, width, 0, 0, width, height);
        int i3 = 16777215 & i;
        int i4 = i >>> 24;
        for (int i5 = 0; i5 < i2; i5++) {
            iArr[i5] = ((((iArr[i5] >>> 24) * i4) / es7.d4) << 24) | i3;
        }
        if (bitmap2 == null || !bitmap2.isMutable() || bitmap2.getWidth() != width || bitmap2.getHeight() != height) {
            bitmap2 = Bitmap.createBitmap(width, height, Bitmap.Config.ARGB_8888);
        }
        Bitmap bitmap3 = bitmap2;
        bitmap3.setPixels(iArr, 0, width, 0, 0, width, height);
        bitmap3.setHasMipMap(bitmap.hasMipMap());
        return bitmap3;
    }

    public static double r(double d) {
        if (d < 0.0d) {
            return 0.0d;
        }
        if (d > 1.0d) {
            return 1.0d;
        }
        return d;
    }

    public static Bitmap r0(n59 n59Var, Bitmap bitmap, boolean z) {
        if (z) {
            Bitmap bitmap2 = n59Var.m;
            if (bitmap2 != null && n59Var.n == bitmap && n59Var.p == n59Var.j) {
                return bitmap2;
            }
            Bitmap q0 = q0(bitmap, bitmap2, n59Var.j);
            n59Var.m = q0;
            n59Var.n = bitmap;
            n59Var.p = n59Var.j;
            return q0;
        }
        Bitmap bitmap3 = n59Var.k;
        if (bitmap3 != null && n59Var.l == bitmap && n59Var.o == n59Var.j) {
            return bitmap3;
        }
        Bitmap q02 = q0(bitmap, bitmap3, n59Var.j);
        n59Var.k = q02;
        n59Var.l = bitmap;
        n59Var.o = n59Var.j;
        return q02;
    }

    public static void s(int[] iArr, byte[] bArr, int i) {
        int i2 = 16777215 & i;
        int i3 = i >>> 24;
        for (int i4 = 0; i4 < iArr.length; i4++) {
            iArr[i4] = ((((bArr[i4] & es7.d4) * i3) / es7.d4) << 24) | i2;
        }
    }

    public static float s1(float f, float f2, float f3) {
        float O = (f - f3) / pl.O(1.7f);
        float O2 = f2 / pl.O(3.2f);
        return pl.O(3.6f) * (((v1(O * 2.6f, O2 * 1.7f, 91) * 0.32f) + (v1(O, O2, 17) * 0.68f)) - 0.5f);
    }

    private void setPattern(n59 n59Var) {
        if (!this.h2) {
            n59Var.h = this.s < 1.0f && this.r != null;
            if (n59Var.a == 2) {
                Z(n59Var);
                if (n59Var.e == null) {
                    n59Var.f = this.i2;
                }
            }
            n59 n59Var2 = this.H;
            if (n59Var2 != null && n59Var2 != this.G) {
                P0(n59Var2);
            }
            this.H = this.G;
            this.G = n59Var;
            this.I = AnimationUtils.currentAnimationTimeMillis();
            invalidate();
            return;
        }
        n59 n59Var3 = this.H;
        if (n59Var3 != null && n59Var3 != this.G) {
            P0(n59Var3);
        }
        n59 n59Var4 = this.G;
        if (n59Var4 != n59Var) {
            P0(n59Var4);
        }
        this.H = null;
        this.G = n59Var;
        if (n59Var.a == 2) {
            Z(n59Var);
            if (n59Var.e == null) {
                n59Var.f = this.i2;
            }
        }
        this.I = AnimationUtils.currentAnimationTimeMillis() - 10000;
        invalidate();
    }

    private void setSceneFromCard(o59 o59Var) {
        Y0(o59Var, getWidth() / 2.0f, (l() / 2.0f) + m());
        if (this.h2) {
            return;
        }
        this.r2 = j(this.p2, 0.03f, 0.005f);
        this.p2 = AnimationUtils.currentAnimationTimeMillis();
    }

    public static o59 t(int i) {
        o59 o59Var = new o59();
        o59Var.a = (byte) 0;
        o59Var.f = i;
        if (i == H9) {
            o59Var.b = -12602881;
            o59Var.c = -15308082;
            o59Var.d = le0.d[i];
        } else {
            o59Var.b = x(le0.b[i], false);
            o59Var.c = x(le0.c[i], true);
            o59Var.d = le0.d[i];
        }
        if (i == H9) {
            o59Var.e = -16747023;
        } else {
            k();
            o59Var.e = F9[i];
        }
        o59Var.h = Z0(o59Var.b);
        o59Var.g = b49.k(0.5f, o59Var.b, o59Var.c);
        return o59Var;
    }

    public static int u(o59 o59Var) {
        int i;
        double d;
        if (o59Var != null) {
            i = mo2.f(0.5f, o59Var.b, o59Var.c);
            d = mo2.h(o59Var.b);
        } else {
            i = -16777216;
            d = 0.3d;
        }
        float[] fArr = dod.b;
        float max = (fArr[10] / 100.0f) * ((float) Math.max(0.0d, Math.min(1.0d, (0.85d - d) / 0.45d)));
        float f = (fArr[11] / 100.0f) + 1.0f;
        float f2 = ((0.5f - (f * 0.5f)) + max) * 255.0f;
        return mo2.k(o59Var != null ? o59Var.h : TLObject.FLAG_30, mo2.k(g((fArr[3] + fArr[9]) / 100.0f, 16777215), Color.rgb(Math.max(0, Math.min(es7.d4, Math.round((Color.red(i) * f) + f2))), Math.max(0, Math.min(es7.d4, Math.round((Color.green(i) * f) + f2))), Math.max(0, Math.min(es7.d4, Math.round((f * Color.blue(i)) + f2))))));
    }

    public static double u0(int i, int i2) {
        long j = (i * (-7046029254386353131L)) ^ (i2 * (-4417276706812531889L));
        long j2 = (j ^ (j >>> 31)) * (-4658895280553007687L);
        long j3 = (j2 ^ (j2 >>> 27)) * (-7723592293110705685L);
        return ((j3 ^ (j3 >>> 31)) >>> 11) / 9.007199254740992E15d;
    }

    public static float u1(float f) {
        int floor = (int) Math.floor(f);
        float f2 = f - floor;
        float z = zzb.z(f2, 2.0f, 3.0f, f2 * f2);
        float c0 = c0(Math.sin(floor * 127.1d) * 43758.5453d);
        return ((c0(Math.sin((floor + 1) * 127.1d) * 43758.5453d) - c0) * z) + c0;
    }

    public static int v(int i, int i2) {
        double d;
        double atan2;
        double min;
        double[] dArr = new double[3];
        double[] dArr2 = new double[3];
        double[] dArr3 = new double[3];
        n1(i2, dArr);
        n1(i, dArr2);
        double d2 = dArr[0];
        double d3 = d2 < 0.45d ? d2 - 0.03d : 2.0d;
        double hypot = Math.hypot(dArr[1], dArr[2]);
        if (hypot < 0.03d) {
            double d4 = (dArr[1] * 0.6d) + (dArr2[1] * 0.4d);
            double d5 = (dArr[2] * 0.6d) + (dArr2[2] * 0.4d);
            atan2 = Math.atan2(d5, d4);
            d = 2.0d;
            min = Math.min(0.012d, Math.hypot(d4, d5));
        } else {
            d = 2.0d;
            atan2 = Math.atan2(dArr[2], dArr[1]);
            min = Math.min((hypot * 1.25d) + 0.02d, 0.2d);
        }
        double d6 = 0.9d;
        double d7 = 0.2d;
        int i3 = 0;
        while (i3 < 12) {
            double d8 = (d7 + d6) / d;
            double d9 = atan2;
            double d10 = min;
            b0(d8, d10, d9, dArr3);
            if (1.05d / (((r(dArr3[2]) * 0.0722d) + ((r(dArr3[1]) * 0.7152d) + (r(dArr3[0]) * 0.2126d))) + 0.05d) > 4.4d) {
                d7 = d8;
            } else {
                d6 = d8;
            }
            i3++;
            min = d10;
            atan2 = d9;
        }
        double d11 = atan2;
        double d12 = min;
        double d13 = (d7 + d6) / d;
        if (d13 > d3) {
            d13 = Math.max(0.05d, d3);
        }
        b0(d13, d12, d11, dArr3);
        return Color.rgb((int) Math.round(r(d0(r(dArr3[0]))) * 255.0d), (int) Math.round(r(d0(r(dArr3[1]))) * 255.0d), (int) Math.round(r(d0(r(dArr3[2]))) * 255.0d));
    }

    public static double v0(double d) {
        return d <= 0.04045d ? d / 12.92d : Math.pow((d + 0.055d) / 1.055d, 2.4d);
    }

    public static float v1(float f, float f2, int i) {
        int floor = (int) Math.floor(f);
        int floor2 = (int) Math.floor(f2);
        float f3 = f - floor;
        float f4 = f2 - floor2;
        float z = zzb.z(f3, 2.0f, 3.0f, f3 * f3);
        float z2 = zzb.z(f4, 2.0f, 3.0f, f4 * f4);
        float k0 = k0(floor, floor2, i);
        int i2 = floor + 1;
        float k02 = k0(i2, floor2, i);
        int i3 = floor2 + 1;
        float k03 = k0(floor, i3, i);
        float k04 = k0(i2, i3, i);
        float z3 = en4.z(k02, k0, z, k0);
        return (((((k04 - k03) * z) + k03) - z3) * z2) + z3;
    }

    public static int w0(float f) {
        float max = Math.max(0.0f, Math.min(1.0f, f));
        return Math.round(Math.max(0.0f, Math.min(1.0f, max <= 0.0031308f ? max * 12.92f : (((float) Math.pow(max, 0.4166666567325592d)) * 1.055f) - 0.055f)) * 255.0f);
    }

    public static int x(int i, boolean z) {
        double[] dArr = new double[3];
        mo2.j(i, dArr);
        if (!z) {
            return i;
        }
        double max = Math.max(0.0d, dArr[0] - 3.0d);
        dArr[0] = max;
        double d = dArr[1] * 1.03d;
        dArr[1] = d;
        double d2 = dArr[2] * 1.03d;
        dArr[2] = d2;
        return mo2.b(max, d, d2);
    }

    public static PorterDuffColorFilter x0(n59 n59Var) {
        float[] fArr = dod.b;
        int i = ((int) (fArr[14] * 10.0f)) ^ n59Var.s;
        PorterDuffColorFilter porterDuffColorFilter = n59Var.u;
        if (porterDuffColorFilter != null && n59Var.t == i) {
            return porterDuffColorFilter;
        }
        n59Var.t = i;
        PorterDuffColorFilter porterDuffColorFilter2 = new PorterDuffColorFilter(mo2.f(fArr[14] / 100.0f, n59Var.s, -1), PorterDuff.Mode.SRC_IN);
        n59Var.u = porterDuffColorFilter2;
        return porterDuffColorFilter2;
    }

    public static float x1(float f) {
        return 1.0f - ((float) Math.pow(1.0f - f, 2.4000000953674316d));
    }

    /* JADX WARN: Code restructure failed: missing block: B:255:0x024b, code lost:
    
        if (r7 <= 1500) goto L53;
     */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:100:0x06d1  */
    /* JADX WARN: Removed duplicated region for block: B:135:0x0834  */
    /* JADX WARN: Removed duplicated region for block: B:160:0x0a32  */
    /* JADX WARN: Removed duplicated region for block: B:171:0x06cb  */
    /* JADX WARN: Removed duplicated region for block: B:198:0x07f2  */
    /* JADX WARN: Removed duplicated region for block: B:201:0x0327  */
    /* JADX WARN: Removed duplicated region for block: B:205:0x0347  */
    /* JADX WARN: Removed duplicated region for block: B:247:0x030c  */
    /* JADX WARN: Removed duplicated region for block: B:248:0x026d  */
    /* JADX WARN: Removed duplicated region for block: B:39:0x0269  */
    /* JADX WARN: Removed duplicated region for block: B:42:0x0296  */
    /* JADX WARN: Removed duplicated region for block: B:55:0x0442  */
    /* JADX WARN: Removed duplicated region for block: B:95:0x05f4  */
    /* JADX WARN: Type inference failed for: r5v70 */
    /* JADX WARN: Type inference failed for: r5v71, types: [int] */
    /* JADX WARN: Type inference failed for: r5v88 */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void A(Canvas canvas, int i) {
        float T1;
        float f;
        int i2;
        Bitmap bitmap;
        int i3;
        int i4;
        float f2;
        int i5;
        float f3;
        float f4;
        long currentTimeMillis;
        float l;
        float f5;
        float f6;
        float x;
        float f7;
        int i6;
        TextPaint textPaint;
        StaticLayout staticLayout;
        String str;
        int i7;
        float f8;
        int i8;
        StaticLayout staticLayout2;
        int i9;
        float f9;
        float f10;
        int i10;
        int i11;
        float[] fArr;
        float[] fArr2;
        float[] fArr3;
        float[] fArr4;
        float f11;
        float pow;
        float f12;
        float[] fArr5;
        float[] fArr6;
        RectF rectF;
        float f13;
        int i12;
        boolean z;
        float f14;
        boolean z2;
        int i13;
        boolean[] zArr;
        int i14;
        float O;
        float nextFloat;
        float f15;
        int i15;
        float f16;
        float f17;
        Canvas canvas2 = canvas;
        canvas2.save();
        if (this.R4 >= 1.0f) {
            T1 = 1.0f;
        } else {
            boolean z3 = this.U4;
            float f18 = this.V4;
            T1 = z3 ? pl.T1(0.9f, 1.0f, f18) : pl.T1(0.92f, 1.0f, f18);
        }
        float l2 = 1.0f - (this.p2 == 0 ? 1.0f : Utilities.l((AnimationUtils.currentAnimationTimeMillis() - this.p2) / 320.0f));
        float j = (((this.r2 - 1.0f) * l2 * l2) + j(this.p2, 0.03f, 0.005f)) * T1;
        if (this.s0 != 0) {
            float currentAnimationTimeMillis = (AnimationUtils.currentAnimationTimeMillis() - this.s0) / 360.0f;
            if (currentAnimationTimeMillis >= 1.0f) {
                this.s0 = 0L;
            } else if (currentAnimationTimeMillis > 0.0f) {
                j *= 1.0f - ((1.0f - (currentAnimationTimeMillis * 0.3f)) * (((float) Math.sin(currentAnimationTimeMillis * 3.141592653589793d)) * 0.03f));
            }
        }
        float f19 = i;
        canvas2.scale(j, j, f19 / 2.0f, (l() / 2.0f) + m());
        float width = getWidth() * 0.745f;
        float l3 = l();
        float f20 = (f19 - width) / 2.0f;
        float m = m();
        float f21 = f20 + width;
        float f22 = l3 + m;
        this.H1.set(f20, m, f21, f22);
        this.C1.setColor(-1);
        RectF rectF2 = this.H1;
        int o = mo2.o(mo2.f(0.4f, N0(), -16777216), 16);
        Bitmap bitmap2 = this.X4;
        int i16 = 3;
        if (bitmap2 == null) {
            K0();
            i4 = 2;
            f = 2.0f;
            i3 = 1;
            i2 = 0;
        } else {
            f = 2.0f;
            byte[] bArr = N9;
            int i17 = O9;
            i2 = 0;
            if (o != this.Z4) {
                this.Z4 = o;
                s(this.Y4, bArr, o);
                bitmap2.setPixels(this.Y4, 0, i17, 0, 0, i17, i17);
                bitmap = bitmap2;
            } else {
                bitmap = bitmap2;
            }
            float f23 = P9 * 4.0f;
            float f24 = Q9 * 4.0f;
            float M = pl.M(4.0f);
            i3 = 1;
            int[] iArr = this.d5;
            iArr[0] = 0;
            int i18 = Q9;
            iArr[1] = i18;
            iArr[2] = i17 - i18;
            iArr[3] = i17;
            float[] fArr7 = this.e5;
            i4 = 2;
            float f25 = rectF2.left - f23;
            fArr7[0] = f25;
            fArr7[1] = f25 + f24;
            float f26 = rectF2.right + f23;
            fArr7[3] = f26;
            fArr7[2] = f26 - f24;
            float[] fArr8 = this.f5;
            float f27 = (rectF2.top - f23) + M;
            fArr8[0] = f27;
            fArr8[1] = f27 + f24;
            float f28 = rectF2.bottom + f23 + M;
            fArr8[3] = f28;
            fArr8[2] = f28 - f24;
            for (int i19 = 0; i19 < i16; i19++) {
                int i20 = 0;
                while (i20 < i16) {
                    Rect rect = this.b5;
                    int[] iArr2 = this.d5;
                    int i21 = i20 + 1;
                    int i22 = i16;
                    int i23 = i19 + 1;
                    rect.set(iArr2[i20], iArr2[i19], iArr2[i21], iArr2[i23]);
                    RectF rectF3 = this.c5;
                    float[] fArr9 = this.e5;
                    float f29 = fArr9[i20];
                    float[] fArr10 = this.f5;
                    rectF3.set(f29, fArr10[i19], fArr9[i21], fArr10[i23]);
                    canvas2.drawBitmap(bitmap, this.b5, this.c5, this.a5);
                    i20 = i21;
                    i16 = i22;
                }
            }
        }
        int i24 = i16;
        canvas2.drawRoundRect(this.H1, pl.M(30.0f), pl.M(30.0f), this.C1);
        this.t0.r.set(f20, m, f21, f22);
        int N0 = N0();
        float f30 = 0.7f * width;
        float f31 = (width - f30) / f;
        float f32 = f20 + f31;
        float T12 = pl.T1(width * 0.12f, f31, this.E2) + m;
        b49 b49Var = this.t0;
        if (b49Var.y != N0 || b49Var.z == null) {
            b49Var.y = N0;
            b49Var.z = new PorterDuffColorFilter(N0, PorterDuff.Mode.SRC_IN);
        }
        this.t0.e(canvas2, f32, T12, f30);
        float f33 = (this.t0.m == null ? 0.0f : (r11.k * f30) / r11.b) / f;
        float f34 = f30 / f;
        float f35 = f32 + f34;
        float f36 = f34 + T12;
        float T = T(1.0f);
        canvas2.save();
        canvas2.scale(T, T, f35, f36);
        this.A1.setColor(N0);
        canvas2.drawCircle(f35, f36, f33, this.A1);
        b49 b49Var2 = this.t0;
        if (b49Var2.q == i4) {
            f2 = 1.0f;
            i5 = N0;
            if (b49Var2.p == 0) {
                currentTimeMillis = -1;
                f3 = 0.12f;
                f4 = f33;
            } else {
                f3 = 0.12f;
                f4 = f33;
                currentTimeMillis = System.currentTimeMillis() - b49Var2.p;
            }
            l = (!this.V2 || currentTimeMillis == Long.MAX_VALUE) ? f2 : currentTimeMillis < 0 ? 0.0f : Utilities.l(currentTimeMillis / 500.0f);
            if (l < f2) {
                f5 = f30;
                f6 = f4;
                x = f2;
            } else {
                f5 = f30;
                f6 = f4;
                x = a10.x((float) Math.sin(l * 3.141592653589793d), 0.015f, l, f2 - ((float) Math.pow(f2 - l, 3.0d)));
            }
            if (x <= 0.004f) {
                canvas2.save();
                this.F5.rewind();
                f7 = 0.004f;
                this.F5.addCircle(f35, f36, f6, Path.Direction.CW);
                canvas2.clipPath(this.F5);
                float min = (f2 - Math.min(f2, x)) * f6 * 0.55f;
                float f37 = (x * 0.5f) + 0.5f;
                canvas2.translate(-min, min);
                canvas2.scale(f37, f37, f35, f36);
                if (!this.V2 || this.T2 == null) {
                    this.Z1.setAlpha((int) (Utilities.l(l * f) * 255.0f));
                    this.Z1.setBounds((int) (f35 - f6), (int) (f36 - f6), (int) (f35 + f6), (int) (f36 + f6));
                    this.Z1.draw(canvas2);
                    this.Z1.setAlpha(es7.d4);
                } else {
                    this.d7.set(f35 - f6, f36 - f6, f35 + f6, f36 + f6);
                    canvas2.drawBitmap(this.T2, (Rect) null, this.d7, this.U2);
                }
                canvas2.restore();
            } else {
                f7 = 0.004f;
            }
            canvas2.restore();
            i6 = (int) width;
            textPaint = this.G5;
            staticLayout = this.I5;
            if (staticLayout == null && this.J5 == i6) {
                f8 = T12;
            } else {
                this.J5 = i6;
                str = this.f;
                if (str == null) {
                    str = "";
                }
                String upperCase = str.toUpperCase();
                textPaint.setTypeface(pl.p1("fonts/rcondensedbold.ttf"));
                int M2 = i6 - (pl.M(20.0f) << 1);
                this.I5 = null;
                i7 = i2;
                while (i7 <= 2) {
                    if (i7 == 0) {
                        this.H5 = w(R.drawable.qr_at_large);
                        textPaint.setTextSize(pl.M(30.0f));
                    } else if (i7 == i3) {
                        this.H5 = w(R.drawable.qr_at_medium);
                        textPaint.setTextSize(pl.M(25.0f));
                    } else {
                        this.H5 = w(R.drawable.qr_at_small);
                        textPaint.setTextSize(pl.M(19.0f));
                    }
                    Drawable drawable = this.H5;
                    int i25 = i2;
                    drawable.setBounds(i25, i25, drawable.getIntrinsicWidth(), this.H5.getIntrinsicHeight());
                    SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder(this.h ? a10.i(" ", upperCase) : upperCase);
                    if (this.h) {
                        f8 = T12;
                        spannableStringBuilder.setSpan(new qha(this.H5), 0, 1, 33);
                    } else {
                        f8 = T12;
                    }
                    float width2 = this.h ? this.H5.getBounds().width() : 0;
                    float measureText = textPaint.measureText(spannableStringBuilder, this.h ? 1 : 0, spannableStringBuilder.length()) + width2;
                    if (i7 > 1 || measureText <= M2) {
                        int i26 = measureText > ((float) M2) ? 2 : 1;
                        int M3 = i26 > 1 ? pl.M(f) + (((int) (measureText + width2)) / 2) : M2;
                        if (M3 > M2) {
                            M3 = pl.M(4.0f) + (((int) (measureText + width2)) / 3);
                            i8 = i24;
                        } else {
                            i8 = i26;
                        }
                        int i27 = M3;
                        this.I5 = g6b.c(spannableStringBuilder, textPaint, i27, Layout.Alignment.ALIGN_CENTER, 0.0f, null, Math.min(pl.M(10.0f) + i27, i6), i8, true);
                        staticLayout = this.I5;
                    } else {
                        i7++;
                        T12 = f8;
                        i3 = 1;
                        i2 = 0;
                    }
                }
                f8 = T12;
                staticLayout = this.I5;
            }
            staticLayout2 = staticLayout;
            if (staticLayout2 == null) {
                int i28 = i5;
                this.G5.setColor(i28);
                this.H5.setColorFilter(m1(i28));
                float descent = (this.G5.descent() - this.G5.ascent()) * staticLayout2.getLineCount();
                float f38 = f8 + f5;
                boolean z4 = this.o5 && !this.V2;
                float f39 = this.E2;
                float f40 = z4 ? f39 < 0.999f ? 1.0f : 0.0f : 1.0f - f39;
                f9 = 36.0f;
                float f41 = f;
                float z5 = dq1.z(width, staticLayout2.getWidth(), f41, f20);
                float M4 = ((((f22 - f38) - descent) / f41) + f38) - pl.M(4.0f);
                if (!z4 || this.n5 == staticLayout2) {
                    f13 = descent;
                    i12 = i28;
                    z = z4;
                    f14 = 0.82f;
                    f10 = 1.6f;
                } else {
                    Random random = this.f1;
                    this.n5 = staticLayout2;
                    this.k5 = 0;
                    f10 = 1.6f;
                    int max = Math.max(1, staticLayout2.getWidth());
                    int max2 = Math.max(1, staticLayout2.getHeight());
                    Bitmap createBitmap = Bitmap.createBitmap(max, max2, Bitmap.Config.ALPHA_8);
                    staticLayout2.draw(new Canvas(createBitmap));
                    int[] iArr3 = new int[max];
                    int max3 = Math.max(2, pl.M(2.0f));
                    int i29 = max3 / 2;
                    f13 = descent;
                    i12 = i28;
                    z = z4;
                    int i30 = i29;
                    int i31 = max;
                    int i32 = 0;
                    int i33 = 0;
                    while (true) {
                        i15 = 96;
                        if (i30 >= max2) {
                            break;
                        }
                        int i34 = i30;
                        int[] iArr4 = iArr3;
                        Bitmap bitmap3 = createBitmap;
                        int i35 = max;
                        bitmap3.getPixels(iArr4, 0, i35, 0, i34, max, 1);
                        int i36 = i33;
                        for (int i37 = i29; i37 < i35; i37 += max3) {
                            if ((iArr4[i37] >>> 24) >= 96) {
                                i32++;
                                if (i37 < i31) {
                                    i31 = i37;
                                }
                                if (i37 > i36) {
                                    i36 = i37;
                                }
                            }
                        }
                        max = i35;
                        i30 = i34 + max3;
                        i33 = i36;
                        createBitmap = bitmap3;
                        iArr3 = iArr4;
                    }
                    int[] iArr5 = iArr3;
                    Bitmap bitmap4 = createBitmap;
                    int i38 = max;
                    if (i32 == 0) {
                        bitmap4.recycle();
                        this.l5 = 0.0f;
                        this.m5 = i38;
                        f14 = 0.82f;
                    } else {
                        this.l5 = i31;
                        this.m5 = Math.max(1, i33 - i31);
                        float min2 = Math.min(1.0f, Math.max(80, Math.min(es7.d3, (int) (r4 / pl.O(1.3f)))) / i32);
                        float f42 = 0.82f;
                        int i39 = i29;
                        while (i39 < max2) {
                            bitmap4.getPixels(iArr5, 0, i38, 0, i39, i38, 1);
                            int i40 = i29;
                            while (true) {
                                if (i40 >= i38) {
                                    f16 = f42;
                                    break;
                                }
                                f16 = f42;
                                if (this.k5 >= 240) {
                                    break;
                                }
                                if ((iArr5[i40] >>> 24) < i15 || random.nextFloat() > min2) {
                                    f17 = min2;
                                } else {
                                    int i41 = this.k5;
                                    this.k5 = i41 + 1;
                                    float f43 = i40;
                                    this.g5[i41] = f43;
                                    f17 = min2;
                                    this.h5[i41] = i39;
                                    this.i5[i41] = op8.e(random, 0.18f, ((f43 - this.l5) * f16) / this.m5);
                                    this.j5[i41] = false;
                                }
                                i40 += max3;
                                f42 = f16;
                                min2 = f17;
                                i15 = 96;
                            }
                            i39 += max3;
                            f42 = f16;
                            min2 = min2;
                            i15 = 96;
                        }
                        f14 = f42;
                        z2 = false;
                        bitmap4.recycle();
                        if (f40 <= f7) {
                            canvas2.save();
                            canvas2.translate(z5, M4);
                            float T2 = T(f40);
                            canvas2.scale(T2, T2, staticLayout2.getWidth() / 2.0f, f13 / 2.0f);
                            if (z) {
                                float f44 = -pl.M(8.0f);
                                float f45 = -pl.M(4.0f);
                                float M5 = pl.M(8.0f) + staticLayout2.getWidth();
                                float M6 = pl.M(4.0f) + staticLayout2.getHeight();
                                i9 = i12;
                                i13 = es7.O3;
                                canvas2.saveLayer(f44, f45, M5, M6, null);
                                staticLayout2.draw(canvas2);
                                float f46 = this.E2 * 1.12f;
                                float f47 = this.l5;
                                float f48 = this.m5;
                                float f49 = (((f46 - 0.18f) * f48) / f14) + f47;
                                this.F.setScale(Math.max(1.0f, en4.A(f48, f46, f14, f47) - f49), 1.0f);
                                this.F.postTranslate(f49, 0.0f);
                                this.D5.setLocalMatrix(this.F);
                                canvas2.drawRect(-pl.M(8.0f), -pl.M(4.0f), pl.M(8.0f) + staticLayout2.getWidth(), pl.M(4.0f) + staticLayout2.getHeight(), this.E5);
                                canvas.restore();
                                canvas2 = canvas;
                            } else {
                                i9 = i12;
                                i13 = es7.O3;
                                if (f40 < 1.0f) {
                                    canvas2 = canvas;
                                    canvas2.saveLayerAlpha(0.0f, -pl.M(4.0f), staticLayout2.getWidth(), f13 + pl.M(4.0f), (int) (f40 * 255.0f));
                                } else {
                                    canvas2 = canvas;
                                }
                                staticLayout2.draw(canvas2);
                                if (f40 < 1.0f) {
                                    canvas2.restore();
                                }
                            }
                            canvas2.restore();
                        } else {
                            i9 = i12;
                            i13 = es7.O3;
                        }
                        if (z) {
                            boolean[] zArr2 = this.j5;
                            Random random2 = this.f1;
                            float f50 = this.E2 * 1.12f;
                            for (?? r5 = z2; r5 < this.k5; r5++) {
                                boolean z6 = this.i5[r5] < f50 ? true : z2;
                                if (!z6 || zArr2[r5] || this.G2 != 1.0f || (i14 = this.C5) >= i13) {
                                    zArr = zArr2;
                                } else {
                                    this.C5 = i14 + 1;
                                    boolean z7 = random2.nextFloat() < f3 ? true : z2;
                                    float[] fArr11 = this.p5;
                                    float[] fArr12 = this.u5;
                                    float nextFloat2 = ((random2.nextFloat() - 0.5f) * pl.M(2.0f)) + this.g5[r5] + z5;
                                    fArr12[i14] = nextFloat2;
                                    fArr11[i14] = nextFloat2;
                                    float[] fArr13 = this.q5;
                                    float[] fArr14 = this.v5;
                                    zArr = zArr2;
                                    float nextFloat3 = ((random2.nextFloat() - 0.5f) * pl.M(2.0f)) + this.h5[r5] + M4;
                                    fArr14[i14] = nextFloat3;
                                    fArr13[i14] = nextFloat3;
                                    this.r5[i14] = ((random2.nextFloat() - 0.5f) * pl.M(36.0f)) + pl.M(6.0f);
                                    this.s5[i14] = -((random2.nextFloat() * pl.M(36.0f)) + pl.M(18.0f));
                                    this.t5[i14] = -((random2.nextFloat() * pl.M(70.0f)) + pl.M(60.0f));
                                    float[] fArr15 = this.w5;
                                    if (z7) {
                                        O = pl.O(f10);
                                        nextFloat = random2.nextFloat();
                                        f15 = 0.8f;
                                    } else {
                                        O = pl.O(1.2f);
                                        nextFloat = random2.nextFloat();
                                        f15 = 1.3f;
                                    }
                                    fArr15[i14] = dq1.f(f15, nextFloat, O);
                                    this.x5[i14] = op8.e(random2, 0.4f, 0.6f);
                                    this.y5[i14] = 0.0f;
                                    this.z5[i14] = op8.e(random2, 3.0f, 4.0f);
                                    this.A5[i14] = random2.nextFloat() * 6.2832f;
                                    this.B5[i14] = z7;
                                }
                                zArr[r5] = z6;
                                zArr2 = zArr;
                                i13 = es7.O3;
                            }
                        }
                    }
                }
                z2 = false;
                if (f40 <= f7) {
                }
                if (z) {
                }
            } else {
                i9 = i5;
                f9 = 36.0f;
                f10 = 1.6f;
            }
            if (!this.V2 && (i10 = this.C5) > 0) {
                RectF rectF4 = this.H1;
                boolean[] zArr3 = this.B5;
                float[] fArr16 = this.A5;
                float[] fArr17 = this.z5;
                float[] fArr18 = this.w5;
                float[] fArr19 = this.v5;
                float[] fArr20 = this.u5;
                float[] fArr21 = this.t5;
                float[] fArr22 = this.x5;
                float[] fArr23 = this.q5;
                float[] fArr24 = this.p5;
                float[] fArr25 = this.y5;
                Paint paint = this.A1;
                float[] fArr26 = this.s5;
                float[] fArr27 = this.r5;
                float f51 = this.Z2 * 0.016667f;
                i11 = i10 - 1;
                while (i11 >= 0) {
                    float f52 = fArr25[i11] + f51;
                    fArr25[i11] = f52;
                    if (f52 >= fArr22[i11]) {
                        fArr = fArr16;
                        int i42 = this.C5 - 1;
                        this.C5 = i42;
                        fArr24[i11] = fArr24[i42];
                        fArr23[i11] = fArr23[i42];
                        fArr27[i11] = fArr27[i42];
                        fArr26[i11] = fArr26[i42];
                        fArr21[i11] = fArr21[i42];
                        fArr20[i11] = fArr20[i42];
                        fArr19[i11] = fArr19[i42];
                        fArr18[i11] = fArr18[i42];
                        fArr22[i11] = fArr22[i42];
                        fArr25[i11] = fArr25[i42];
                        fArr17[i11] = fArr17[i42];
                        fArr[i11] = fArr[i42];
                        zArr3[i11] = zArr3[i42];
                        rectF = rectF4;
                        f11 = f51;
                        fArr2 = fArr17;
                        fArr4 = fArr18;
                        fArr5 = fArr19;
                        fArr6 = fArr20;
                        fArr3 = fArr25;
                    } else {
                        fArr = fArr16;
                        fArr26[i11] = (fArr21[i11] * f51) + fArr26[i11];
                        fArr2 = fArr17;
                        fArr3 = fArr25;
                        fArr27[i11] = zzb.z(f51, f10, 1.0f, fArr27[i11]);
                        fArr26[i11] = zzb.z(f51, 0.8f, 1.0f, fArr26[i11]);
                        fArr24[i11] = (fArr27[i11] * f51) + fArr24[i11];
                        float f53 = (fArr26[i11] * f51) + fArr23[i11];
                        fArr23[i11] = f53;
                        float f54 = fArr24[i11] - fArr20[i11];
                        float f55 = f53 - fArr19[i11];
                        float f56 = (f55 * f55) + (f54 * f54);
                        fArr4 = fArr18;
                        float sqrt = (float) Math.sqrt(f56);
                        float f57 = fArr3[i11] / fArr22[i11];
                        if (f57 < 0.08f) {
                            pow = f57 / 0.08f;
                            f11 = f51;
                            f12 = sqrt;
                        } else {
                            f11 = f51;
                            pow = (float) Math.pow(en4.w(f57, 0.08f, 0.92f, 1.0f), 0.550000011920929d);
                            f12 = sqrt;
                        }
                        float exp = pow * ((float) Math.exp((-f12) / pl.M(90.0f)));
                        float min3 = (1.0f - (Math.min(1.0f, f12 / pl.M(90.0f)) * 0.4f)) * (fArr4[i11] / 2.0f);
                        float hypot = (float) Math.hypot(fArr27[i11], fArr26[i11]);
                        float f58 = fArr24[i11];
                        float f59 = fArr23[i11];
                        if (hypot > 1.0f) {
                            fArr5 = fArr19;
                            float sin = ((float) Math.sin((fArr3[i11] * fArr2[i11]) + fArr[i11])) * pl.M(3.0f);
                            f58 = a10.B(-fArr26[i11], hypot, sin, f58);
                            f59 = a10.B(fArr27[i11], hypot, sin, f59);
                        } else {
                            fArr5 = fArr19;
                        }
                        float min4 = Math.min(1.0f, Math.max(Math.max(rectF4.left - f58, Math.max(0.0f, f58 - rectF4.right)), Math.max(rectF4.top - f59, Math.max(0.0f, f59 - rectF4.bottom))) / pl.M(f9));
                        paint.setColor(min4 > 0.0f ? b49.k(min4, i9, -1) : i9);
                        paint.setAlpha((int) (exp * 255.0f));
                        float min5 = Math.min(1.8f, (hypot / pl.M(220.0f)) + 1.0f);
                        canvas2.save();
                        fArr6 = fArr20;
                        rectF = rectF4;
                        canvas2.rotate((float) Math.toDegrees(Math.atan2(fArr26[i11], fArr27[i11])), f58, f59);
                        float f60 = min3 * min5;
                        this.V5.set(f58 - f60, f59 - min3, f60 + f58, f59 + min3);
                        canvas2.drawOval(this.V5, paint);
                        canvas2.restore();
                        if (zArr3[i11]) {
                            paint.setAlpha((int) (exp * f9));
                            canvas2.drawCircle(f58, f59, min3 * 2.2f, paint);
                        }
                    }
                    i11--;
                    f51 = f11;
                    fArr16 = fArr;
                    fArr25 = fArr3;
                    fArr17 = fArr2;
                    fArr18 = fArr4;
                    fArr19 = fArr5;
                    fArr20 = fArr6;
                    rectF4 = rectF;
                    f10 = 1.6f;
                }
                if (this.C5 > 0) {
                    invalidate();
                }
            }
            canvas2.restore();
        }
        f2 = 1.0f;
        i5 = N0;
        f3 = 0.12f;
        f4 = f33;
        currentTimeMillis = Long.MAX_VALUE;
        if (this.V2) {
        }
        if (l < f2) {
        }
        if (x <= 0.004f) {
        }
        canvas2.restore();
        i6 = (int) width;
        textPaint = this.G5;
        staticLayout = this.I5;
        if (staticLayout == null) {
        }
        this.J5 = i6;
        str = this.f;
        if (str == null) {
        }
        String upperCase2 = str.toUpperCase();
        textPaint.setTypeface(pl.p1("fonts/rcondensedbold.ttf"));
        int M22 = i6 - (pl.M(20.0f) << 1);
        this.I5 = null;
        i7 = i2;
        while (i7 <= 2) {
        }
        f8 = T12;
        staticLayout = this.I5;
        staticLayout2 = staticLayout;
        if (staticLayout2 == null) {
        }
        if (!this.V2) {
            RectF rectF42 = this.H1;
            boolean[] zArr32 = this.B5;
            float[] fArr162 = this.A5;
            float[] fArr172 = this.z5;
            float[] fArr182 = this.w5;
            float[] fArr192 = this.v5;
            float[] fArr202 = this.u5;
            float[] fArr212 = this.t5;
            float[] fArr222 = this.x5;
            float[] fArr232 = this.q5;
            float[] fArr242 = this.p5;
            float[] fArr252 = this.y5;
            Paint paint2 = this.A1;
            float[] fArr262 = this.s5;
            float[] fArr272 = this.r5;
            float f512 = this.Z2 * 0.016667f;
            i11 = i10 - 1;
            while (i11 >= 0) {
            }
            if (this.C5 > 0) {
            }
        }
        canvas2.restore();
    }

    public final PorterDuffColorFilter A0(n59 n59Var) {
        float[] fArr = dod.b;
        int i = ((int) (fArr[30] * 10.0f)) ^ (n59Var.s * 31);
        PorterDuffColorFilter porterDuffColorFilter = this.l4;
        if (porterDuffColorFilter != null && this.m4 == i) {
            return porterDuffColorFilter;
        }
        this.m4 = i;
        PorterDuffColorFilter porterDuffColorFilter2 = new PorterDuffColorFilter(mo2.f(fArr[30] / 100.0f, n59Var.s, -1), PorterDuff.Mode.SRC_IN);
        this.l4 = porterDuffColorFilter2;
        return porterDuffColorFilter2;
    }

    /* JADX WARN: Code restructure failed: missing block: B:13:0x0094, code lost:
    
        if (r0.C0 > 0.001f) goto L20;
     */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:206:0x0a17  */
    /* JADX WARN: Removed duplicated region for block: B:209:0x0a42  */
    /* JADX WARN: Removed duplicated region for block: B:212:0x0a7c  */
    /* JADX WARN: Removed duplicated region for block: B:220:0x0b22  */
    /* JADX WARN: Removed duplicated region for block: B:250:0x0a57  */
    /* JADX WARN: Removed duplicated region for block: B:251:0x0a1a  */
    /* JADX WARN: Type inference failed for: r57v1 */
    /* JADX WARN: Type inference failed for: r57v2 */
    /* JADX WARN: Type inference failed for: r57v3 */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void B(Canvas canvas, int i) {
        TextPaint textPaint;
        RectF rectF;
        float f;
        float f2;
        float f3;
        float f4;
        float f5;
        float f6;
        TextPaint textPaint2;
        float[] fArr;
        float f7;
        float f8;
        boolean z;
        float[] fArr2;
        boolean z2;
        Random random;
        float[] fArr3;
        Paint paint;
        RectF rectF2;
        RectF rectF3;
        Random random2;
        TextPaint textPaint3;
        float f9;
        float f10;
        int i2;
        float f11;
        float f12;
        RectF rectF4;
        float f13;
        float f14;
        Paint paint2;
        byte b;
        float f15;
        RectF rectF5;
        float f16;
        float f17;
        RectF rectF6;
        Paint paint3;
        float O;
        float nextFloat;
        float f18;
        int i3;
        int i4;
        int i5;
        float f19;
        float f20;
        float[] fArr4;
        boolean z3;
        float f21;
        float f22;
        q59 q59Var = this;
        Canvas canvas2 = canvas;
        float f23 = q59Var.E2;
        float f24 = q59Var.L2;
        float f25 = (1.0f - f24) * f23;
        RectF rectF7 = q59Var.K5;
        TextPaint textPaint4 = q59Var.I0;
        RectF rectF8 = q59Var.H1;
        if (f24 > 0.001f) {
            boolean z4 = f24 < 0.999f;
            if (z4) {
                canvas2.save();
                float f26 = q59Var.L2;
                f3 = 0.999f;
                f4 = 2.0f;
                canvas2.scale(f26, f26, i / 2.0f, q59Var.o());
            } else {
                f3 = 0.999f;
                f4 = 2.0f;
            }
            float o = q59Var.o();
            textPaint4.setTextSize(pl.M(11.0f));
            float measureText = textPaint4.measureText(q59Var.K0) + textPaint4.measureText(q59Var.J0) + pl.M(11.0f) + pl.M(12.0f) + pl.M(1.0f) + pl.M(11.0f);
            if (!q59Var.w0) {
                f6 = q59Var.v2;
                if (f6 > 0.0f) {
                    f5 = 8.0f;
                }
            }
            f5 = 8.0f;
            f6 = pl.M(11.0f) + q59Var.M0.c() + pl.M(f4) + pl.M(12.0f) + pl.M(f5);
            boolean z5 = q59Var.w0;
            if (!z5 && q59Var.C0 <= 0.001f) {
                q59Var.v2 = 0.0f;
            }
            float f27 = q59Var.C0;
            if (z5) {
                f27 = Math.max(f27, q59Var.G0 ? 1.0f : 0.0f);
            }
            float T1 = pl.T1(measureText, f6, f27);
            float M = pl.M(22.0f);
            float f28 = (i - T1) / f4;
            float f29 = M / f4;
            rectF8.set(f28, o - f29, T1 + f28, o + f29);
            rectF7.set(rectF8);
            if (!q59Var.U5) {
                q59Var.A6 = true;
                q59Var.J(canvas2, rectF8, f29, 1.0f);
                q59Var.A6 = false;
            }
            q59Var.M(canvas2, 9, rectF8, false);
            RectF rectF9 = q59Var.L5;
            rectF9.set(rectF8);
            float min = Math.min(0.0f, pl.O(dod.a[1][8]));
            rectF9.inset(min, min);
            float f30 = f29 - min;
            f2 = f25;
            boolean z6 = q59Var.s2 > 0 && !q59Var.w0;
            boolean z7 = q59Var.u2;
            float[] fArr5 = q59Var.a1;
            float[] fArr6 = q59Var.Z0;
            float[] fArr7 = q59Var.Y0;
            float[] fArr8 = q59Var.V0;
            float[] fArr9 = q59Var.U0;
            float[] fArr10 = q59Var.S0;
            float[] fArr11 = q59Var.R0;
            float[] fArr12 = q59Var.T0;
            float[] fArr13 = q59Var.Q0;
            float[] fArr14 = q59Var.P0;
            float[] fArr15 = q59Var.X0;
            float[] fArr16 = q59Var.W0;
            float[] fArr17 = q59Var.O0;
            float[] fArr18 = q59Var.N0;
            boolean[] zArr = q59Var.c1;
            byte[] bArr = q59Var.b1;
            float f31 = 0.8f;
            RectF rectF10 = q59Var.t2;
            Random random3 = q59Var.f1;
            if (z7) {
                q59Var.u2 = false;
                float f32 = rectF9.left;
                z2 = 0;
                textPaint2 = textPaint4;
                fArr = fArr6;
                rectF10.set(f32, rectF9.top, (rectF9.width() * q59Var.C0 * q59Var.H0) + f32, rectF9.bottom);
                float M2 = pl.M(3.0f);
                float centerX = rectF8.centerX();
                float centerY = rectF8.centerY();
                int max = Math.max(1, (int) (rectF10.width() / M2));
                int max2 = Math.max(1, (int) (rectF10.height() / M2));
                float min2 = Math.min(1.0f, 260.0f / (max * max2));
                int i6 = 0;
                while (i6 < max2) {
                    float f33 = min2;
                    int i7 = 0;
                    while (i7 < max) {
                        if (random3.nextFloat() <= f33) {
                            i4 = max2;
                            f20 = f29;
                            if (q59Var.d1 >= 320) {
                                i3 = i7;
                                i5 = i6;
                                f19 = M;
                            } else {
                                float nextFloat2 = ((((random3.nextFloat() - 0.5f) * f31) + i7 + 0.5f) * M2) + rectF10.left;
                                float nextFloat3 = ((((random3.nextFloat() - 0.5f) * f31) + i6 + 0.5f) * M2) + rectF10.top;
                                float height = rectF8.height() / f4;
                                if (nextFloat2 < rectF8.left + height) {
                                    z3 = z6;
                                    fArr4 = fArr5;
                                    i5 = i6;
                                    f19 = M;
                                    if (Math.hypot(nextFloat2 - r8, nextFloat3 - centerY) > height) {
                                        i3 = i7;
                                        i7 = i3 + 1;
                                        max2 = i4;
                                        f29 = f20;
                                        z6 = z3;
                                        fArr5 = fArr4;
                                        M = f19;
                                        i6 = i5;
                                        f31 = 0.8f;
                                    }
                                } else {
                                    i5 = i6;
                                    f19 = M;
                                    z3 = z6;
                                    fArr4 = fArr5;
                                }
                                float f34 = nextFloat2 - centerX;
                                float f35 = nextFloat3 - centerY;
                                float max3 = Math.max(1.0f, (float) Math.hypot(f34, f35));
                                float f36 = f34 / max3;
                                float f37 = f35 / max3;
                                float nextFloat4 = (random3.nextFloat() * pl.M(140.0f)) + pl.M(60.0f);
                                boolean z8 = random3.nextFloat() < 0.15f;
                                int i8 = q59Var.d1;
                                q59Var.d1 = i8 + 1;
                                bArr[i8] = (byte) (z8 ? 4 : 3);
                                zArr[i8] = false;
                                fArr18[i8] = nextFloat2;
                                fArr17[i8] = nextFloat3;
                                fArr16[i8] = nextFloat2;
                                fArr15[i8] = nextFloat3;
                                i3 = i7;
                                fArr14[i8] = ((random3.nextFloat() - 0.5f) * pl.M(60.0f)) + (f36 * nextFloat4);
                                fArr13[i8] = ((random3.nextFloat() - 0.5f) * pl.M(60.0f)) + ((f37 * nextFloat4) - ((random3.nextFloat() * pl.M(80.0f)) + pl.M(40.0f)));
                                if (z8) {
                                    f22 = dq1.f(f31, random3.nextFloat(), pl.O(1.4f));
                                    f21 = 1.0f;
                                } else {
                                    f21 = 1.0f;
                                    f22 = dq1.f(1.2f, random3.nextFloat(), pl.O(1.0f));
                                }
                                fArr12[i8] = f22;
                                fArr11[i8] = op8.e(random3, 0.3f, 0.35f);
                                fArr10[i8] = 0.0f;
                                fArr9[i8] = f21;
                                fArr8[i8] = 0.0f;
                                fArr7[i8] = 0.0f;
                                fArr[i8] = 0.0f;
                                fArr4[i8] = 0.0f;
                                i7 = i3 + 1;
                                max2 = i4;
                                f29 = f20;
                                z6 = z3;
                                fArr5 = fArr4;
                                M = f19;
                                i6 = i5;
                                f31 = 0.8f;
                            }
                        } else {
                            i3 = i7;
                            i4 = max2;
                            i5 = i6;
                            f19 = M;
                            f20 = f29;
                        }
                        z3 = z6;
                        fArr4 = fArr5;
                        i7 = i3 + 1;
                        max2 = i4;
                        f29 = f20;
                        z6 = z3;
                        fArr5 = fArr4;
                        M = f19;
                        i6 = i5;
                        f31 = 0.8f;
                    }
                    i6++;
                    min2 = f33;
                    M = M;
                    f31 = 0.8f;
                }
                f7 = M;
                f8 = f29;
                z = z6;
                fArr2 = fArr5;
                q59Var.invalidate();
            } else {
                textPaint2 = textPaint4;
                fArr = fArr6;
                f7 = M;
                f8 = f29;
                z = z6;
                fArr2 = fArr5;
                z2 = 0;
            }
            float f38 = z ? 0.0f : q59Var.C0 * q59Var.H0;
            float width = (rectF9.width() * f38) + rectF9.left;
            float l = z ? Utilities.l((AnimationUtils.currentAnimationTimeMillis() - q59Var.s2) / 80.0f) : 1.0f;
            Paint paint4 = q59Var.A1;
            if (!z || l >= 1.0f) {
                random = random3;
            } else {
                random = random3;
                float l2 = 1.0f - Utilities.l((AnimationUtils.currentAnimationTimeMillis() - q59Var.s2) / 60.0f);
                canvas2.save();
                q59Var.F1.rewind();
                q59Var.F1.addRoundRect(rectF9, f30, f30, Path.Direction.CW);
                canvas2.clipPath(q59Var.F1);
                canvas2.clipRect(rectF10);
                if (l2 > 0.0f) {
                    paint4.setColor(-134217729);
                    paint4.setAlpha((int) (l2 * 247.0f));
                    canvas2.drawRect(rectF10, paint4);
                }
                q59Var.G(canvas2, rectF8, a(1.0f - l, q59Var.n != null ? q59Var.N0() : -16777216));
                canvas2.restore();
                q59Var.invalidate();
            }
            boolean z9 = q59Var.w0;
            boolean z10 = (z9 && q59Var.G0 && q59Var.x0 && f38 < f3) ? true : z2;
            float elapsedRealtime = (SystemClock.elapsedRealtime() % 100000) / 1000.0f;
            float f39 = 6.0f;
            q59Var.O5 = pl.O((!z9 || q59Var.G0) ? z2 : true ? 5.0f : 2.2f) * Utilities.l((rectF9.right - width) / pl.M(6.0f)) * Utilities.l((width - rectF9.left) / pl.M(6.0f));
            float M3 = rectF8.top - pl.M(4.0f);
            float M4 = rectF8.bottom + pl.M(4.0f);
            float f40 = M4 - M3;
            float f41 = f38;
            int i9 = z2;
            while (true) {
                float f42 = elapsedRealtime;
                fArr3 = q59Var.N5;
                if (i9 >= 7) {
                    break;
                }
                float f43 = i9;
                fArr3[i9] = (((float) ((Math.sin((f43 * 2.9f) + (8.3f * f42)) * 0.4000000059604645d) + (Math.sin((1.7f * f43) + (5.1f * f42)) * 0.6000000238418579d))) * q59Var.O5) + width;
                i9++;
                elapsedRealtime = f42;
            }
            Path path = q59Var.M5;
            path.rewind();
            path.moveTo(rectF8.left - pl.M(f5), M3);
            path.lineTo(fArr3[z2], M3);
            int i10 = 1;
            while (i10 < 7) {
                int i11 = i10 - 1;
                float f44 = l;
                boolean z11 = z10;
                float f45 = f39;
                float A = en4.A(f40, i11, f45, M3);
                float A2 = en4.A(f40, i10, f45, M3);
                float f46 = fArr3[i11];
                path.quadTo(f46, A, (f46 + fArr3[i10]) / f4, (A2 + A) / f4);
                i10++;
                l = f44;
                z10 = z11;
                f39 = 6.0f;
            }
            float f47 = l;
            boolean z12 = z10;
            path.lineTo(fArr3[6], M4);
            path.lineTo(rectF8.left - pl.M(f5), M4);
            path.close();
            if (q59Var.O5 > 0.01f) {
                q59Var.invalidate();
            }
            int i12 = (f41 > 0.001f ? 1 : (f41 == 0.001f ? 0 : -1));
            if (i12 > 0) {
                canvas2.save();
                q59Var.F1.rewind();
                q59Var.F1.addRoundRect(rectF9, f30, f30, Path.Direction.CW);
                canvas2.clipPath(q59Var.F1);
                canvas2.clipPath(q59Var.M5);
                paint4.setColor(-134217729);
                if (z12) {
                    q59Var.T5.rewind();
                    float M5 = rectF9.top - pl.M(f4);
                    float M6 = rectF9.bottom + pl.M(f4);
                    float O2 = pl.O(0.75f);
                    q59Var.T5.moveTo(rectF9.left - pl.M(4.0f), M5);
                    while (true) {
                        float min3 = Math.min(M5, M6);
                        q59Var.T5.lineTo(s1(min3, width, rectF9.top) + width, min3);
                        if (min3 >= M6) {
                            break;
                        } else {
                            M5 += O2;
                        }
                    }
                    q59Var.T5.lineTo(rectF9.left - pl.M(4.0f), M6);
                    q59Var.T5.close();
                    canvas2.drawPath(q59Var.T5, paint4);
                    rectF6 = rectF8;
                } else {
                    rectF6 = rectF8;
                    canvas2.drawRect(rectF9.left, rectF9.top, q59Var.O5 + width, rectF9.bottom, paint4);
                }
                if (z12 || (q59Var.w0 && !q59Var.G0)) {
                    float M7 = pl.M(23.0f);
                    Matrix matrix = q59Var.Q5;
                    matrix.setScale(M7, 1.0f);
                    matrix.postTranslate(width - pl.M(22.0f), 0.0f);
                    LinearGradient linearGradient = q59Var.R5;
                    linearGradient.setLocalMatrix(matrix);
                    paint4.setShader(linearGradient);
                    canvas.drawRect(width - pl.M(22.0f), rectF9.top, width + pl.M(1.0f), rectF9.bottom, paint4);
                    paint3 = paint4;
                    paint3.setShader(null);
                } else {
                    paint3 = paint4;
                }
                canvas.restore();
                float f48 = q59Var.Z2 * 0.016667f;
                float currentTimeMillis = z12 ? 1.2f : ((q59Var.q2 + 250) - System.currentTimeMillis()) / 1000.0f;
                if (z12) {
                    int floor = (int) Math.floor(random.nextFloat() + (110.0f * f48));
                    int i13 = z2;
                    while (i13 < floor) {
                        Random random4 = random;
                        float f49 = f7;
                        float e = op8.e(random4, f49, rectF6.top);
                        q((random4.nextFloat() * pl.M(3.0f)) + s1(e, width, rectF9.top) + width, e, (random4.nextFloat() * pl.M(20.0f)) + pl.M(10.0f), -((random4.nextFloat() * pl.M(10.0f)) + pl.M(4.0f)), 0.0f, dq1.f(0.7f, random4.nextFloat(), pl.O(0.8f)), op8.e(random4, 0.25f, 0.25f), op8.e(random4, 0.1f, 0.9f), false, false);
                        i13++;
                        rectF9 = rectF9;
                        f7 = f49;
                        rectF6 = rectF6;
                        random = random4;
                        i12 = i12;
                        floor = floor;
                        f4 = f4;
                        paint3 = paint3;
                    }
                    paint = paint3;
                    rectF2 = rectF6;
                    RectF rectF11 = rectF9;
                    f = f4;
                    rectF3 = rectF7;
                    random2 = random;
                    textPaint3 = textPaint2;
                    f9 = 20.0f;
                    f10 = 0.12f;
                    i2 = i12;
                    float f50 = f7;
                    int i14 = z2;
                    for (int floor2 = (int) Math.floor(random2.nextFloat() + (f48 * 70.0f)); i14 < floor2; floor2 = floor2) {
                        boolean z13 = random2.nextFloat() < 0.12f ? true : z2;
                        float e2 = op8.e(random2, f50, rectF2.top);
                        float nextFloat5 = (random2.nextFloat() * pl.M(10.0f)) + s1(e2, width, rectF11.top) + width + pl.M(f);
                        float M8 = pl.M(40.0f) + (random2.nextFloat() * pl.M(70.0f));
                        float f51 = -((random2.nextFloat() * pl.M(30.0f)) + pl.M(10.0f));
                        float f52 = -((random2.nextFloat() * pl.M(34.0f)) + pl.M(26.0f));
                        if (z13) {
                            O = pl.O(1.4f);
                            nextFloat = random2.nextFloat();
                            f18 = 0.8f;
                        } else {
                            O = pl.O(0.9f);
                            nextFloat = random2.nextFloat();
                            f18 = 1.1f;
                        }
                        q(nextFloat5, e2, M8, f51, f52, dq1.f(f18, nextFloat, O), op8.e(random2, 0.7f, 0.6f), 1.0f, z13, true);
                        i14++;
                    }
                    q59Var = this;
                } else {
                    paint = paint3;
                    rectF2 = rectF6;
                    f = f4;
                    rectF3 = rectF7;
                    random2 = random;
                    textPaint3 = textPaint2;
                    f9 = 20.0f;
                    f10 = 0.12f;
                    i2 = i12;
                    float f53 = f7;
                    int floor3 = (int) Math.floor(random2.nextFloat() + (((!q59Var.w0 || q59Var.G0) ? 0.0f : 260.0f) * f48));
                    for (int i15 = z2; i15 < floor3; i15++) {
                        q59Var.p(width, op8.e(random2, f53, rectF2.top), currentTimeMillis);
                    }
                }
            } else {
                paint = paint4;
                rectF2 = rectF8;
                f = f4;
                rectF3 = rectF7;
                random2 = random;
                textPaint3 = textPaint2;
                f9 = 20.0f;
                f10 = 0.12f;
                i2 = i12;
            }
            int N0 = q59Var.n != null ? q59Var.N0() : -16777216;
            canvas.save();
            q59Var.F1.rewind();
            float f54 = f8;
            q59Var.F1.addRoundRect(rectF2, f54, f54, Path.Direction.CW);
            canvas.clipPath(q59Var.F1);
            if (i2 > 0) {
                vy.f(canvas, z12 ? q59Var.T5 : q59Var.M5);
            }
            if (q59Var.w0 && q59Var.G0) {
                q59Var.G(canvas, rectF2, -218103809);
                canvas2 = canvas;
                textPaint = textPaint3;
            } else {
                int a = a(z ? f47 : 1.0f - Utilities.l(q59Var.C0 * 1.25f), -218103809);
                float centerY2 = rectF2.centerY();
                float M10 = pl.M(12.0f);
                float M11 = rectF2.left + pl.M(11.0f);
                textPaint = textPaint3;
                textPaint.setColor(a);
                canvas.drawText(q59Var.J0, M11, pl.M(4.0f) + centerY2, textPaint);
                float measureText2 = M11 + textPaint.measureText(q59Var.J0);
                q59Var.O(measureText2, centerY2, M10, a, canvas, false);
                canvas2 = canvas;
                textPaint.setColor(a);
                canvas2.drawText(q59Var.K0, M10 + measureText2 + pl.M(1.0f), centerY2 + pl.M(4.0f), textPaint);
            }
            canvas2.restore();
            if (i2 > 0) {
                canvas2.save();
                canvas2.clipPath(z12 ? q59Var.T5 : q59Var.M5);
                q59Var.G(canvas2, rectF2, N0);
                canvas2.restore();
            }
            float f55 = 0.4f;
            if (q59Var.e1) {
                q59Var.e1 = z2;
                for (int i16 = 0; i16 < 24; i16++) {
                    q59Var.p((rectF2.width() * random2.nextFloat() * 0.4f) + rectF2.left, (rectF2.height() * random2.nextFloat()) + rectF2.top, 0.5f);
                }
            }
            float f56 = 0.5f;
            float f57 = q59Var.Z2 * 0.016667f;
            RectF rectF12 = rectF3;
            float M12 = rectF12.top - pl.M(40.0f);
            float M13 = rectF12.top - pl.M(48.0f);
            int i17 = q59Var.d1 - 1;
            while (i17 >= 0) {
                float f58 = fArr10[i17] + f57;
                fArr10[i17] = f58;
                if (f58 >= fArr11[i17]) {
                    int i18 = q59Var.d1 - 1;
                    q59Var.d1 = i18;
                    fArr18[i17] = fArr18[i18];
                    fArr17[i17] = fArr17[i18];
                    fArr14[i17] = fArr14[i18];
                    fArr13[i17] = fArr13[i18];
                    fArr11[i17] = fArr11[i18];
                    fArr10[i17] = fArr10[i18];
                    fArr12[i17] = fArr12[i18];
                    fArr9[i17] = fArr9[i18];
                    fArr8[i17] = fArr8[i18];
                    bArr[i17] = bArr[i18];
                    zArr[i17] = zArr[i18];
                    fArr16[i17] = fArr16[i18];
                    fArr15[i17] = fArr15[i18];
                    fArr7[i17] = fArr7[i18];
                    fArr[i17] = fArr[i18];
                    fArr2[i17] = fArr2[i18];
                    f15 = f57;
                    f11 = f55;
                    f12 = f56;
                    rectF5 = rectF12;
                    f16 = M12;
                    rectF4 = rectF2;
                    paint2 = paint;
                } else {
                    if (bArr[i17] >= 3) {
                        float f59 = 1.0f - (2.4f * f57);
                        fArr14[i17] = fArr14[i17] * f59;
                        float f60 = fArr13[i17] * f59;
                        fArr13[i17] = f60;
                        if (fArr10[i17] > f10) {
                            fArr13[i17] = (pl.M(120.0f) * f57) + f60;
                        }
                        if (fArr17[i17] < rectF12.top - pl.M(70.0f)) {
                            fArr13[i17] = fArr13[i17] * 0.85f;
                        }
                    } else {
                        if (zArr[i17]) {
                            fArr13[i17] = (fArr7[i17] * f57) + fArr13[i17];
                            fArr14[i17] = zzb.z(f57, 1.6f, 1.0f, fArr14[i17]);
                            float z14 = zzb.z(f57, 0.8f, 1.0f, fArr13[i17]);
                            fArr13[i17] = z14;
                            if (fArr17[i17] < M13) {
                                f12 = f56;
                                f11 = f55;
                                rectF4 = rectF2;
                                fArr13[i17] = z14 * ((float) Math.pow(0.8999999761581421d, q59Var.Z2));
                            }
                        } else {
                            f11 = f55;
                            f12 = f56;
                            rectF4 = rectF2;
                            fArr13[i17] = fArr13[i17] - (pl.M(f9) * f57);
                            float f61 = 1.0f - (f57 * 3.0f);
                            fArr14[i17] = fArr14[i17] * f61;
                            float f62 = fArr13[i17] * f61;
                            fArr13[i17] = f62;
                            if (fArr17[i17] < M12) {
                                fArr13[i17] = f62 * 0.85f;
                            }
                        }
                        fArr18[i17] = (fArr14[i17] * f57) + fArr18[i17];
                        fArr17[i17] = (fArr13[i17] * f57) + fArr17[i17];
                        float f63 = fArr10[i17] / fArr11[i17];
                        float pow = f63 >= f10 ? f63 / f10 : (float) Math.pow(en4.w(f63, f10, 0.88f, 1.0f), zArr[i17] ? 0.550000011920929d : 0.699999988079071d);
                        f13 = fArr17[i17];
                        if (f13 >= M12) {
                            f14 = 1.0f;
                            pow *= Math.max(0.0f, 1.0f - ((M12 - f13) / pl.M(24.0f)));
                        } else {
                            f14 = 1.0f;
                        }
                        float f64 = ((f14 - (f63 * f12)) * fArr12[i17]) / f;
                        paint2 = paint;
                        paint2.setColor(-1);
                        paint2.setAlpha((int) (pow * 255.0f));
                        b = bArr[i17];
                        RectF rectF13 = q59Var.V5;
                        if (b < 3) {
                            f15 = f57;
                            float f65 = f;
                            float w = x07.w((float) Math.hypot(fArr14[i17], fArr13[i17]), pl.M(200.0f), 1.0f, f65);
                            float f66 = ((1.0f - (f63 * f11)) * fArr12[i17]) / f65;
                            if (fArr17[i17] < rectF12.top - pl.M(70.0f)) {
                                pow *= Math.max(0.0f, 1.0f - (((rectF12.top - pl.M(70.0f)) - fArr17[i17]) / pl.M(16.0f)));
                            }
                            paint2.setAlpha((int) (pow * 255.0f));
                            canvas2.save();
                            f = f65;
                            canvas2.rotate((float) Math.toDegrees(Math.atan2(fArr13[i17], fArr14[i17])), fArr18[i17], fArr17[i17]);
                            float f67 = fArr18[i17];
                            float f68 = f66 * w;
                            float f69 = fArr17[i17];
                            rectF13.set(f67 - f68, f69 - f66, f67 + f68, f69 + f66);
                            paint2 = paint2;
                            canvas2.drawOval(rectF13, paint2);
                            canvas2.restore();
                            if (bArr[i17] == 4) {
                                paint2.setAlpha((int) (pow * 36.0f));
                                canvas2.drawCircle(fArr18[i17], fArr17[i17], f66 * 2.2f, paint2);
                            }
                            rectF5 = rectF12;
                            f16 = M12;
                        } else {
                            f15 = f57;
                            if (zArr[i17]) {
                                float f70 = fArr18[i17] - fArr16[i17];
                                float f71 = fArr17[i17] - fArr15[i17];
                                float sqrt = (float) Math.sqrt((f71 * f71) + (f70 * f70));
                                float f72 = fArr10[i17] / fArr11[i17];
                                float exp = fArr9[i17] * ((float) Math.exp((-sqrt) / pl.M(44.0f))) * (f72 < 0.08f ? f72 / 0.08f : (float) Math.pow(en4.w(f72, 0.08f, 0.92f, 1.0f), 0.550000011920929d));
                                float f73 = fArr17[i17];
                                if (f73 < M13) {
                                    f17 = 1.0f;
                                    exp *= Math.max(0.0f, 1.0f - ((M13 - f73) / pl.M(16.0f)));
                                } else {
                                    f17 = 1.0f;
                                }
                                float min4 = (f17 - (Math.min(f17, sqrt / pl.M(70.0f)) * f11)) * (fArr12[i17] / f);
                                float f74 = exp;
                                rectF5 = rectF12;
                                float hypot = (float) Math.hypot(fArr14[i17], fArr13[i17]);
                                float f75 = fArr18[i17];
                                float f76 = fArr17[i17];
                                if (fArr[i17] <= 0.0f || hypot <= 1.0f) {
                                    f16 = M12;
                                } else {
                                    f16 = M12;
                                    float sin = ((float) Math.sin((fArr10[i17] * fArr[i17]) + fArr2[i17])) * pl.M(3.0f);
                                    f75 = a10.B(-fArr13[i17], hypot, sin, f75);
                                    f76 = a10.B(fArr14[i17], hypot, sin, f76);
                                }
                                paint2.setAlpha((int) (f74 * 255.0f));
                                float min5 = Math.min(1.8f, (hypot / pl.M(220.0f)) + 1.0f);
                                canvas2.save();
                                canvas2.rotate((float) Math.toDegrees(Math.atan2(fArr13[i17], fArr14[i17])), f75, f76);
                                float f77 = min4 * min5;
                                rectF13.set(f75 - f77, f76 - min4, f77 + f75, f76 + min4);
                                canvas2.drawOval(rectF13, paint2);
                                canvas2.restore();
                                if (bArr[i17] == 1) {
                                    paint2.setAlpha((int) (f74 * 36.0f));
                                    canvas2.drawCircle(f75, f76, min4 * 2.2f, paint2);
                                }
                            } else {
                                rectF5 = rectF12;
                                f16 = M12;
                                canvas2.drawCircle(fArr18[i17], fArr17[i17], b == 1 ? f64 * f : f64, paint2);
                                if (bArr[i17] == 1) {
                                    paint2.setAlpha((int) (pow * 36.0f));
                                    canvas2.drawCircle(fArr18[i17], fArr17[i17], f64 * 4.4f, paint2);
                                }
                            }
                        }
                    }
                    f11 = f55;
                    f12 = f56;
                    rectF4 = rectF2;
                    fArr18[i17] = (fArr14[i17] * f57) + fArr18[i17];
                    fArr17[i17] = (fArr13[i17] * f57) + fArr17[i17];
                    float f632 = fArr10[i17] / fArr11[i17];
                    if (f632 >= f10) {
                    }
                    f13 = fArr17[i17];
                    if (f13 >= M12) {
                    }
                    float f642 = ((f14 - (f632 * f12)) * fArr12[i17]) / f;
                    paint2 = paint;
                    paint2.setColor(-1);
                    paint2.setAlpha((int) (pow * 255.0f));
                    b = bArr[i17];
                    RectF rectF132 = q59Var.V5;
                    if (b < 3) {
                    }
                }
                i17--;
                paint = paint2;
                rectF2 = rectF4;
                f55 = f11;
                M12 = f16;
                f57 = f15;
                f56 = f12;
                rectF12 = rectF5;
                f10 = 0.12f;
            }
            rectF = rectF2;
            if (z4) {
                canvas2.restore();
            }
        } else {
            textPaint = textPaint4;
            rectF = rectF8;
            f = 2.0f;
            f2 = f25;
            rectF7.setEmpty();
        }
        if (f2 > 0.001f) {
            long currentTimeMillis2 = System.currentTimeMillis();
            long j = q59Var.I2;
            long max4 = j > 0 ? Math.max(0L, (j - (currentTimeMillis2 / 1000)) - 1) : -1L;
            if (max4 != q59Var.P2) {
                q59Var.P2 = max4;
                q59Var.Q2 = max4 >= 0 ? qf6.a0(null, null, 2131746205, String.format(Locale.US, "%d:%02d", Long.valueOf(max4 / 60), Long.valueOf(max4 % 60))) : qf6.M0(2131746212, null);
            }
            String str = q59Var.Q2;
            textPaint.setTextSize(pl.M(11.0f));
            float measureText3 = textPaint.measureText(str) + pl.M(11.0f) + pl.M(11.0f);
            float M14 = pl.M(22.0f);
            float o2 = q59Var.o();
            float f78 = i;
            float f79 = M14 / f;
            RectF rectF14 = rectF;
            rectF14.set((f78 - measureText3) / f, o2 - f79, (f78 + measureText3) / f, o2 + f79);
            q59Var.A6 = true;
            float f80 = f2;
            q59Var.J(canvas2, rectF14, f79, f80);
            q59Var.A6 = false;
            textPaint.setColor(a(f80, -218103809));
            canvas2.drawText(str, rectF14.left + pl.M(11.0f), o2 + pl.M(4.0f), textPaint);
            if (q59Var.I2 > 0) {
                q59Var.postInvalidateDelayed(1005 - (currentTimeMillis2 % 1000));
            }
        }
    }

    public final void B0() {
        gj4 gj4Var;
        g59 g59Var;
        if (this.g2 || (gj4Var = this.c) == null || (g59Var = ((c59) gj4Var.b).e) == null) {
            return;
        }
        g59Var.j();
    }

    public final void C(Canvas canvas, Path path, RectF rectF, float f, float f2) {
        int i;
        RectF rectF2;
        float f3;
        float[][] fArr;
        float f4;
        float f5;
        float f6;
        Path path2;
        float f7;
        float f8;
        float f9;
        int i2;
        q59 q59Var = this;
        Path path3 = path;
        int i3 = 1;
        if (path3 == null) {
            if (o49.a(f, f2, q59Var.A6 ? 1 : q59Var.B6 ? 2 : 0, canvas, rectF)) {
                return;
            }
        }
        int i4 = q59Var.C6;
        SweepGradient[] sweepGradientArr = q59Var.D6;
        int i5 = 4;
        float[][] fArr2 = dod.a;
        if (i4 != 1) {
            q59Var.C6 = 1;
            int i6 = 0;
            while (i6 < i5) {
                float[] fArr3 = fArr2[i6];
                int i7 = i5;
                int[] iArr = new int[73];
                int i8 = i3;
                float[] fArr4 = new float[73];
                int i9 = 0;
                for (int i10 = 73; i9 < i10; i10 = 73) {
                    int i11 = i6;
                    double radians = Math.toRadians(i9 * 5);
                    float pow = (float) Math.pow(Math.abs(Math.cos(radians)), fArr3[6]);
                    float f10 = (((float) Math.sin(radians)) < 0.0f ? fArr3[11] : fArr3[12]) / 100.0f;
                    iArr[i9] = g(Math.min(1.0f, (((fArr3[5] / 100.0f) - f10) * pow) + f10), 0);
                    fArr4[i9] = i9 / 72.0f;
                    i9++;
                    i6 = i11;
                }
                int i12 = i6;
                sweepGradientArr[i12] = new SweepGradient(0.0f, 0.0f, iArr, fArr4);
                i6 = i12 + 1;
                i5 = i7;
                i3 = i8;
            }
        }
        int i13 = i3;
        int i14 = i5;
        int i15 = q59Var.A6 ? i13 : q59Var.B6 ? 2 : 0;
        float[] fArr5 = fArr2[i15];
        float f11 = q59Var.E6;
        float[] fArr6 = dod.b;
        float f12 = f11 * fArr6[0];
        float f13 = (q59Var.F6 * fArr6[i13]) / 100.0f;
        float O = pl.O(fArr5[8]);
        if (O != 0.0f) {
            rectF2 = q59Var.d7;
            rectF2.set(rectF);
            rectF2.inset(O, O);
            if (path3 != null) {
                float width = rectF2.width() / Math.max(1.0f, rectF.width());
                float height = rectF2.height() / Math.max(1.0f, rectF.height());
                float centerX = rectF.centerX();
                float centerY = rectF.centerY();
                i = i15;
                Matrix matrix = q59Var.X6;
                matrix.setScale(width, height, centerX, centerY);
                path3.transform(matrix, q59Var.Y6);
                path3 = q59Var.Y6;
            } else {
                i = i15;
            }
            f3 = Math.max(0.0f, f - O);
        } else {
            i = i15;
            rectF2 = rectF;
            f3 = f;
        }
        Matrix matrix2 = q59Var.e7;
        matrix2.setRotate(f12);
        matrix2.postScale(rectF2.width() / Math.max(1.0f, rectF2.height()), 1.0f);
        matrix2.postTranslate(rectF2.centerX(), rectF2.centerY());
        float O2 = pl.O(fArr5[i14]);
        if (O2 > 0.05f) {
            SweepGradient sweepGradient = sweepGradientArr[i];
            sweepGradient.setLocalMatrix(matrix2);
            Paint paint = q59Var.B1;
            paint.setShader(sweepGradient);
            paint.setColor(-1);
            paint.setAlpha((int) (f2 * 255.0f));
            if (path3 == null) {
                paint.setStrokeWidth(O2);
                RectF rectF3 = q59Var.W5;
                rectF3.set(rectF2);
                float f14 = (-O2) / 2.0f;
                rectF3.inset(f14, f14);
                float f15 = (O2 / 2.0f) + f3;
                canvas.drawRoundRect(rectF3, f15, f15, paint);
            } else {
                canvas.save();
                vy.f(canvas, path3);
                paint.setStrokeWidth(O2 * 2.0f);
                canvas.drawPath(path3, paint);
                canvas.restore();
            }
            paint.setShader(null);
            paint.setAlpha(es7.d4);
        }
        double radians2 = Math.toRadians(f12);
        float f16 = (float) (-Math.sin(radians2));
        float cos = (float) Math.cos(radians2);
        float O3 = pl.O(fArr5[0]);
        float O4 = pl.O(fArr5[2]);
        float f17 = q59Var.B6 ? 0.0f : q59Var.c6 * ((fArr6[21] * 1.25f) / 100.0f);
        if (f17 <= 0.0f || !q59Var.A3) {
            fArr = fArr2;
            f4 = 0.0f;
        } else {
            fArr = fArr2;
            f4 = q59Var.c1(rectF2.centerX(), rectF2.top, q59Var.getWidth(), q59Var.getHeight());
        }
        float c1 = (f17 <= 0.0f || !q59Var.A3) ? 0.0f : q59Var.c1(rectF2.centerX(), rectF2.bottom, q59Var.getWidth(), q59Var.getHeight());
        float min = Math.min(1.0f, ((f4 * f17) + 1.0f) * (f13 + 1.0f) * (fArr5[i13] / 100.0f));
        float min2 = Math.min(1.0f, ((f17 * c1) + 1.0f) * (1.0f - f13) * (fArr5[3] / 100.0f));
        int i16 = Build.VERSION.SDK_INT >= 29 ? i13 : 0;
        int i17 = 2;
        int i18 = 0;
        while (i18 < i17) {
            if (i18 == 0) {
                f6 = min;
                f5 = O3;
            } else {
                f5 = -O4;
                f6 = min2;
            }
            if (f6 <= 0.004f || Math.abs(f5) < 0.1f) {
                path2 = path3;
                f7 = f3;
                f8 = min;
                f9 = min2;
                i2 = i13;
            } else {
                canvas.save();
                if (path3 == null) {
                    f8 = min;
                    float min3 = Math.min(f3, Math.min(rectF2.width(), rectF2.height()) / 2.0f);
                    q59Var.a7.rewind();
                    Path path4 = q59Var.a7;
                    f7 = f3;
                    Path.Direction direction = Path.Direction.CW;
                    path4.addRoundRect(rectF2, min3, min3, direction);
                    RectF rectF4 = q59Var.Z6;
                    rectF4.set(rectF2);
                    f9 = min2;
                    rectF4.offset(f16 * f5, f5 * cos);
                    q59Var.b7.rewind();
                    q59Var.b7.addRoundRect(rectF4, min3, min3, direction);
                } else {
                    f7 = f3;
                    f8 = min;
                    f9 = min2;
                    q59Var.a7.set(path3);
                    q59Var.b7.set(path3);
                    q59Var.b7.offset(f16 * f5, f5 * cos);
                }
                vy.f(canvas, q59Var.b7);
                Path path5 = q59Var.a7;
                Paint paint2 = q59Var.A1;
                if (i16 == 0) {
                    float f18 = fArr[i][10];
                    int i19 = q59Var.c7;
                    path2 = path3;
                    paint2.setColor(Color.rgb(Math.max(0, Math.min(es7.d4, Math.round(((Color.red(i19) - es7.d4) * f18) + 255.0f))), Math.max(0, Math.min(es7.d4, Math.round(((Color.green(i19) - es7.d4) * f18) + 255.0f))), Math.max(0, Math.min(es7.d4, Math.round(((Color.blue(i19) - es7.d4) * f18) + 255.0f)))));
                    paint2.setAlpha((int) (f6 * 255.0f * f2));
                    i2 = i13;
                } else {
                    path2 = path3;
                    int round = Math.round(Math.max(0.0f, Math.min(1.0f, f6)) * 255.0f);
                    paint2.setColor((round << 16) | (-16777216) | (round << 8) | round);
                    paint2.setAlpha((int) (f2 * 255.0f));
                    i2 = i13;
                    vy.w(i2, paint2);
                }
                canvas.drawPath(path5, paint2);
                if (i16 != 0) {
                    vy.w(0, paint2);
                }
                canvas.restore();
            }
            i18++;
            i13 = i2;
            min = f8;
            f3 = f7;
            min2 = f9;
            path3 = path2;
            i17 = 2;
            q59Var = this;
        }
    }

    /* JADX WARN: Code restructure failed: missing block: B:18:0x004e, code lost:
    
        if (r8 != false) goto L27;
     */
    /* JADX WARN: Removed duplicated region for block: B:32:0x0088  */
    /* JADX WARN: Removed duplicated region for block: B:51:? A[RETURN, SYNTHETIC] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void D(Canvas canvas, n59 n59Var, int i, float f, float f2, float f3, float f4, float f5) {
        float f6;
        Drawable drawable = n59Var.b[i];
        if (drawable == null || f4 <= 0.01f) {
            return;
        }
        boolean z = drawable instanceof em;
        Bitmap V = z ? V((em) drawable) : null;
        boolean z2 = false;
        if (!z ? !(drawable instanceof px3) || ((px3) drawable).a() : V != null) {
            z2 = true;
        }
        long[] jArr = n59Var.y;
        if (!this.V2) {
            if (jArr != null && i < jArr.length) {
                if (jArr[i] != 1) {
                    if (this.T4) {
                        if (z2) {
                            long elapsedRealtime = SystemClock.elapsedRealtime();
                            if (jArr[i] == 0) {
                                jArr[i] = elapsedRealtime;
                            }
                            f6 = Utilities.l(((elapsedRealtime - jArr[i]) - b(f5)) / 380.0f);
                        }
                    } else if (this.X2 && z2) {
                        jArr[i] = 1;
                    }
                }
                if (f6 > 0.0f) {
                    float f7 = zzb.f((float) Math.sin((this.O3 * 1.3f) + f3), 0.03f, 1.0f, (this.p0 + 1.0f) * (f6 < 1.0f ? h(f6) : 1.0f) * f4 * this.m0);
                    int round = Math.round(f / 2.0f);
                    if (V == null) {
                        canvas.save();
                        canvas.translate(this.L3, this.M3);
                        canvas.rotate(f2 + this.o0);
                        canvas.scale(f7, f7);
                        int i2 = -round;
                        drawable.setBounds(i2, i2, round, round);
                        drawable.setAlpha((int) (this.n0 * 255.0f));
                        if (m49.d(drawable)) {
                            m49.b(canvas, drawable);
                        } else {
                            drawable.draw(canvas);
                        }
                        drawable.setAlpha(es7.d4);
                        canvas.restore();
                        return;
                    }
                    float f8 = round * f7;
                    canvas.save();
                    canvas.translate(this.L3, this.M3);
                    canvas.rotate(f2 + this.o0);
                    float f9 = -f8;
                    RectF rectF = this.Q4;
                    rectF.set(f9, f9, f8, f8);
                    boolean d = m49.d(drawable);
                    float f10 = this.n0 * 255.0f;
                    if (d) {
                        Paint paint = this.P4;
                        paint.setAlpha((int) f10);
                        canvas.drawBitmap(V, (Rect) null, rectF, paint);
                    } else {
                        Paint paint2 = this.O4;
                        paint2.setAlpha((int) f10);
                        canvas.drawBitmap(V, (Rect) null, rectF, paint2);
                    }
                    canvas.restore();
                    return;
                }
                return;
            }
            f6 = 0.0f;
            if (f6 > 0.0f) {
            }
        }
        f6 = 1.0f;
        if (f6 > 0.0f) {
        }
    }

    public final void E(Canvas canvas, int i, int i2, n59 n59Var, n59 n59Var2, float f, boolean z, boolean z2) {
        float f2;
        int i3;
        float f3;
        boolean z3;
        float f4;
        float f5;
        int i4;
        int i5;
        q59 q59Var = this;
        n59 n59Var3 = n59Var;
        n59 n59Var4 = n59Var2;
        q59Var.X(n59Var3);
        q59Var.X(n59Var4);
        float M = pl.M(86.0f);
        float M2 = pl.M(70.0f);
        float M3 = pl.M(90.0f) * 1.3f;
        float f6 = q59Var.L + q59Var.O;
        float f7 = q59Var.M + q59Var.P;
        float f8 = -M3;
        boolean z4 = true;
        int floor = ((int) Math.floor((f8 - f7) / M2)) - 1;
        int ceil = ((int) Math.ceil(((i2 + M3) - f7) / M2)) + 1;
        int i6 = floor;
        while (i6 <= ceil) {
            int i7 = i6 & 1;
            float f9 = i7 == 0 ? 0.0f : M / 2.0f;
            boolean z5 = z4;
            int floor2 = ((int) Math.floor(((f8 - f6) - f9) / M)) - 1;
            int i8 = i;
            float f10 = M3;
            int ceil2 = ((int) Math.ceil((((i8 + M3) - f6) - f9) / M)) + 1;
            while (floor2 <= ceil2) {
                float f11 = M2;
                int i9 = ceil2;
                double u0 = u0(i6, floor2);
                if (c0(53.1d * u0) < 0.2f) {
                    f2 = f6;
                    i5 = floor2;
                    i3 = ceil;
                    i4 = i6;
                    f4 = f9;
                    f3 = M;
                    z3 = z5;
                    f5 = f8;
                } else {
                    q59Var.G0(u0, 3.0f, 10.0f);
                    float f12 = f8;
                    float f13 = (float) (2.0d * u0 * 3.141592653589793d);
                    f2 = f6;
                    float h = q59Var.M4 + zt2.h(floor2, M, f9, f6);
                    float sin = (((float) Math.sin((q59Var.O3 * 0.45f) + f13)) * pl.M(3.0f)) + (i6 * f11) + f7 + q59Var.N4;
                    boolean z6 = i7 == 0 ? z5 : false;
                    i3 = ceil;
                    float f14 = (float) u0;
                    float f15 = zzb.f(f14, 0.16f, 0.92f, pl.M(38.0f) * (z6 ? 1.3f : 0.9f));
                    f3 = M;
                    z3 = z5;
                    f4 = f9;
                    f5 = f12;
                    int i10 = floor2;
                    i4 = i6;
                    i5 = i10;
                    if (J0(h, sin, f15, i8, i2, 0, i6, i10, (Math.max(0.0f, (f15 / pl.M(24.0f)) - 1.0f) * 0.8f) + 1.0f)) {
                        if (z6) {
                            f15 *= 0.9f;
                        }
                        float f16 = f15;
                        float sin2 = (((float) Math.sin((this.O3 * 0.3f) + f13)) * 4.0f) + ((f14 - 0.5f) * 26.0f);
                        float c0 = c0(59.3d * u0) * 0.3f;
                        int i11 = (i5 - ((i4 - i7) / 2)) - i4;
                        int length = n59Var4.b.length;
                        int i12 = ((i11 % length) + length) % length;
                        float c02 = c0(71.9d * u0);
                        if (n59Var3 == null) {
                            D(canvas, n59Var4, i12, f16, sin2, f13 * 2.0f, e1(z, z2, f - c0), c02);
                        } else {
                            n59 n59Var5 = n59Var4;
                            Drawable[] drawableArr = n59Var3.b;
                            int length2 = drawableArr.length;
                            int i13 = ((i11 % length2) + length2) % length2;
                            if (drawableArr[i13] == n59Var5.b[i12]) {
                                D(canvas, n59Var5, i12, f16, sin2, f13 * 2.0f, 1.0f, c02);
                            } else {
                                float f17 = f13 * 2.0f;
                                float f18 = f - c0;
                                D(canvas, n59Var3, i13, f16, sin2, f17, e1(z3, false, f18), c02);
                                D(canvas, n59Var2, i12, f16, sin2, f17, e1(false, false, f18), c02);
                            }
                        }
                    }
                }
                floor2 = i5 + 1;
                q59Var = this;
                i8 = i;
                n59Var3 = n59Var;
                n59Var4 = n59Var2;
                i6 = i4;
                f8 = f5;
                ceil2 = i9;
                f9 = f4;
                f6 = f2;
                ceil = i3;
                M = f3;
                z5 = z3;
                M2 = f11;
            }
            i6++;
            q59Var = this;
            n59Var3 = n59Var;
            n59Var4 = n59Var2;
            z4 = z5;
            M2 = M2;
            M3 = f10;
        }
    }

    public final void E0(n59 n59Var, Bitmap bitmap) {
        n59Var.e = bitmap;
        if (bitmap != null) {
            if (dod.b[35] > 0.5f) {
                Y(bitmap);
            }
            x0(n59Var);
        }
        n59Var.g = AnimationUtils.currentAnimationTimeMillis();
        this.i2 = bitmap;
        invalidate();
    }

    /* JADX WARN: Removed duplicated region for block: B:131:0x0702  */
    /* JADX WARN: Removed duplicated region for block: B:135:0x078c  */
    /* JADX WARN: Removed duplicated region for block: B:138:0x07c3  */
    /* JADX WARN: Removed duplicated region for block: B:149:0x0849  */
    /* JADX WARN: Removed duplicated region for block: B:150:0x07a7  */
    /* JADX WARN: Removed duplicated region for block: B:151:0x070e  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void F(Canvas canvas, int i, int i2, n59 n59Var, boolean z, boolean z2, float f) {
        long[] jArr;
        float[] fArr;
        float f2;
        float[] fArr2;
        float[] fArr3;
        float[] fArr4;
        float[] fArr5;
        float f3;
        float f4;
        float f5;
        float f6;
        float l;
        long j;
        Bitmap bitmap;
        float f7;
        Rect rect;
        float f8;
        float f9;
        float f10;
        int i3;
        float f11;
        float[] fArr6;
        float[] fArr7;
        float[] fArr8;
        float[] fArr9;
        int[] iArr;
        int[] iArr2;
        n59 n59Var2;
        Paint paint;
        Paint paint2;
        Bitmap bitmap2;
        float f12;
        float f13;
        float f14;
        boolean[] zArr;
        long[] jArr2;
        float f15;
        float f16;
        float f17;
        int i4;
        float f18;
        q59 q59Var = this;
        if (n59Var != null) {
            Paint paint3 = n59Var.i;
            Paint paint4 = n59Var.v;
            byte b = n59Var.a;
            if (b != 0) {
                float f19 = q59Var.x3;
                if (b == 1) {
                    q59Var.E(canvas, i, i2, null, n59Var, f, z, z2);
                    return;
                }
                n59 n59Var3 = n59Var;
                float f20 = q59Var.L + q59Var.O;
                float f21 = q59Var.M + q59Var.P;
                float M = pl.M(90.0f) * 1.3f;
                float M2 = pl.M(170.0f);
                float M3 = pl.M(150.0f);
                q59Var.L4 = 0;
                float f22 = -(pl.M(60.0f) + M);
                boolean z3 = true;
                Paint paint5 = paint3;
                int floor = ((int) Math.floor((f22 - f21) / M3)) - 1;
                float f23 = i2;
                int ceil = ((int) Math.ceil(((f23 + r8) - f21) / M3)) + 1;
                while (true) {
                    jArr = q59Var.K4;
                    fArr = q59Var.I4;
                    f2 = f23;
                    fArr2 = q59Var.H4;
                    fArr3 = q59Var.G4;
                    fArr4 = q59Var.F4;
                    float f24 = f22;
                    fArr5 = q59Var.J4;
                    f3 = 0.5f;
                    f4 = 2.0f;
                    if (floor > ceil) {
                        f5 = 0.0f;
                        break;
                    }
                    f5 = 0.0f;
                    if (q59Var.L4 >= 96) {
                        break;
                    }
                    float f25 = (floor & 1) == 0 ? 0.0f : M2 / 2.0f;
                    int i5 = ceil;
                    int floor2 = ((int) Math.floor(((f24 - f20) - f25) / M2)) - 1;
                    int ceil2 = ((int) Math.ceil((((i + r8) - f20) - f25) / M2)) + 1;
                    while (floor2 <= ceil2 && q59Var.L4 < 96) {
                        float f26 = M2;
                        double u0 = u0(floor, floor2);
                        q59Var.G0(u0, 5.0f, 12.0f);
                        float f27 = f20;
                        fArr4[q59Var.L4] = (pl.M(76.0f) * (c0(u0 * 3.7d) - 0.5f)) + zt2.h(floor2, f26, f25, f20) + q59Var.M4;
                        fArr3[q59Var.L4] = (pl.M(64.0f) * (c0(u0 * 5.3d) - 0.5f)) + (floor * M3) + f21 + q59Var.N4;
                        fArr2[q59Var.L4] = (c0(u0 * 11.9d) * pl.M(32.0f)) + pl.M(62.0f);
                        fArr[q59Var.L4] = (c0(17.3d * u0) - 0.5f) * 22.0f;
                        int i6 = q59Var.L4;
                        fArr5[i6] = (float) u0;
                        jArr[i6] = (floor << 32) ^ (floor2 & 4294967295L);
                        q59Var.L4 = i6 + 1;
                        floor2++;
                        M2 = f26;
                        ceil2 = ceil2;
                        f20 = f27;
                    }
                    floor++;
                    M2 = M2;
                    f23 = f2;
                    f22 = f24;
                    ceil = i5;
                    f20 = f20;
                }
                float f28 = f20;
                q59Var.X(n59Var3);
                q59Var.Z(n59Var3);
                long currentAnimationTimeMillis = AnimationUtils.currentAnimationTimeMillis();
                Bitmap bitmap3 = n59Var3.e;
                Bitmap bitmap4 = bitmap3 != null ? bitmap3 : n59Var3.f;
                float l2 = (bitmap3 == null || n59Var3.f == null) ? 1.0f : Utilities.l((currentAnimationTimeMillis - n59Var3.g) / 150.0f);
                if (bitmap4 != null) {
                    Typeface typeface = pl.a;
                    int i7 = n59Var3.r;
                    q59Var.f4 = 0;
                    float width = bitmap4.getWidth() / 2.0f;
                    float f29 = 7.0f;
                    if (q59Var.k4 != i7 || q59Var.g4 == null) {
                        q59Var.k4 = i7;
                        f8 = 0.55f;
                        Random random = new Random((i7 * 7919) + 20973);
                        float M4 = pl.M(300.0f);
                        int i8 = 33;
                        q59Var.g4 = new float[33];
                        q59Var.h4 = new float[33];
                        q59Var.i4 = new float[33];
                        int i9 = 0;
                        q59Var.j4 = 0;
                        int i10 = 0;
                        f9 = 0.35f;
                        while (i10 < i8) {
                            float nextFloat = random.nextFloat();
                            f10 = 1.0f;
                            float M5 = ((((((nextFloat * 0.75f) * nextFloat) + 0.55f) * (pl.M(21.0f) * 1.1f)) / 2.0f) * 1.25f) + pl.M(7.0f);
                            int i11 = i10 + 12;
                            int i12 = i9;
                            float f30 = f5;
                            float f31 = -3.4028235E38f;
                            float f32 = f30;
                            while (i12 < i11) {
                                float nextFloat2 = random.nextFloat() * M4;
                                float nextFloat3 = random.nextFloat() * M4;
                                int i13 = i10;
                                float f33 = Float.MAX_VALUE;
                                while (i9 < q59Var.j4) {
                                    float abs = Math.abs(nextFloat2 - q59Var.g4[i9]);
                                    float abs2 = Math.abs(nextFloat3 - q59Var.h4[i9]);
                                    float f34 = M4 / 2.0f;
                                    if (abs > f34) {
                                        abs = M4 - abs;
                                    }
                                    float f35 = abs;
                                    if (abs2 > f34) {
                                        i3 = i11;
                                        f11 = M4 - abs2;
                                    } else {
                                        i3 = i11;
                                        f11 = abs2;
                                    }
                                    float f36 = M4;
                                    float f37 = q59Var.i4[i9];
                                    int i14 = i12;
                                    f33 = Math.min(f33, ((((float) Math.hypot(f35, f11)) - M5) - (((((((f37 * 0.75f) * f37) + 0.55f) * (pl.M(21.0f) * 1.1f)) / 2.0f) * 1.25f) + pl.M(7.0f))) - ((nextFloat <= 0.7f || f37 <= 0.7f) ? f5 : pl.M(10.0f)));
                                    i9++;
                                    random = random;
                                    i11 = i3;
                                    M4 = f36;
                                    i12 = i14;
                                }
                                int i15 = i11;
                                float f38 = M4;
                                int i16 = i12;
                                Random random2 = random;
                                if (f33 > f31) {
                                    f31 = f33;
                                    f32 = nextFloat2;
                                    f30 = nextFloat3;
                                }
                                i12 = i16 + 1;
                                random = random2;
                                i10 = i13;
                                i11 = i15;
                                M4 = f38;
                                i9 = 0;
                            }
                            int i17 = i10;
                            float f39 = M4;
                            Random random3 = random;
                            if (q59Var.j4 > 0 && f31 < pl.M(3.5f)) {
                                break;
                            }
                            float[] fArr10 = q59Var.g4;
                            int i18 = q59Var.j4;
                            fArr10[i18] = f32;
                            q59Var.h4[i18] = f30;
                            q59Var.i4[i18] = nextFloat;
                            q59Var.j4 = i18 + 1;
                            random = random3;
                            i10 = i17 + 1;
                            M4 = f39;
                            i8 = 33;
                            i9 = 0;
                        }
                    } else {
                        f9 = 0.35f;
                        f8 = 0.55f;
                    }
                    f10 = 1.0f;
                    float M6 = pl.M(300.0f);
                    float f40 = -M;
                    int floor3 = ((int) Math.floor((f40 - f21) / M6)) - 1;
                    float f41 = f2 + M;
                    int ceil3 = (int) Math.ceil((f41 - f21) / M6);
                    int floor4 = ((int) Math.floor((f40 - f28) / M6)) - 1;
                    float f42 = i + M;
                    int ceil4 = (int) Math.ceil((f42 - f28) / M6);
                    while (true) {
                        fArr6 = q59Var.e4;
                        float f43 = f41;
                        fArr7 = q59Var.d4;
                        fArr8 = q59Var.c4;
                        fArr9 = q59Var.b4;
                        iArr = q59Var.a4;
                        iArr2 = q59Var.Z3;
                        if (floor3 > ceil3) {
                            break;
                        }
                        int i19 = floor4;
                        while (true) {
                            int i20 = ceil4;
                            float f44 = f40;
                            if (i19 <= ceil4) {
                                int i21 = 0;
                                while (i21 < q59Var.j4) {
                                    int i22 = i21;
                                    if (q59Var.f4 < 1024) {
                                        float f45 = (i19 * M6) + q59Var.g4[i22];
                                        float f46 = (floor3 * M6) + q59Var.h4[i22];
                                        float f47 = f45 + f28;
                                        float f48 = f46 + f21;
                                        if (f47 < f44 - pl.M(20.0f) || f47 > pl.M(20.0f) + f42 || f48 < f44 - pl.M(20.0f) || f48 > f43 + pl.M(20.0f)) {
                                            i4 = i19;
                                        } else {
                                            float f49 = q59Var.i4[i22];
                                            float M7 = ((((((f49 * 0.75f) * f49) + f8) * (pl.M(21.0f) * 1.1f)) / 2.0f) * 1.25f) + pl.M(7.0f);
                                            float M8 = pl.M(170.0f);
                                            float M10 = pl.M(150.0f);
                                            int round = Math.round(f46 / M10);
                                            int i23 = round - 1;
                                            while (true) {
                                                i4 = i19;
                                                if (i23 > round + 1) {
                                                    int i24 = q59Var.f4;
                                                    iArr2[i24] = (floor3 << 12) + i22;
                                                    iArr[i24] = i4;
                                                    fArr9[i24] = f45;
                                                    fArr8[i24] = f46;
                                                    fArr7[i24] = f10;
                                                    fArr6[i24] = f49;
                                                    q59Var.f4 = i24 + 1;
                                                    break;
                                                }
                                                float f50 = (i23 & 1) == 0 ? f5 : M8 / 2.0f;
                                                int round2 = Math.round((f45 - f50) / M8);
                                                float f51 = f50;
                                                int i25 = round2 - 1;
                                                while (true) {
                                                    f18 = f46;
                                                    if (i25 <= round2 + 1) {
                                                        double u02 = u0(i23, i25);
                                                        int i26 = i25;
                                                        float c0 = ((c0(u02 * 3.7d) - 0.5f) * pl.M(76.0f)) + (i25 * M8) + f51;
                                                        int i27 = i23;
                                                        float c02 = ((c0(u02 * 5.3d) - 0.5f) * pl.M(64.0f)) + (i23 * M10);
                                                        float c03 = (c0(u02 * 11.9d) * pl.M(32.0f)) + pl.M(62.0f);
                                                        float c04 = M7 < f5 ? c03 * 0.66f : (((c0(u02 * 31.7d) * 7.0f) + 5.0f) * pl.M(f10)) + (c03 * f9) + M7 + pl.M(3.5f);
                                                        float f52 = c0 - f45;
                                                        float f53 = c02 - f18;
                                                        if ((f53 * f53) + (f52 * f52) >= c04 * c04) {
                                                            i25 = i26 + 1;
                                                            f46 = f18;
                                                            i23 = i27;
                                                        }
                                                    }
                                                }
                                                i23++;
                                                i19 = i4;
                                                f46 = f18;
                                            }
                                        }
                                        i21 = i22 + 1;
                                        i19 = i4;
                                    }
                                }
                                i19++;
                                ceil4 = i20;
                                f40 = f44;
                            }
                        }
                        floor3++;
                        f41 = f43;
                    }
                    int i28 = 0;
                    while (i28 < q59Var.f4) {
                        int i29 = iArr2[i28];
                        int i30 = iArr[i28];
                        double u03 = u0(i29, i30);
                        float f54 = fArr9[i28];
                        float f55 = fArr8[i28];
                        float f56 = fArr7[i28];
                        float f57 = fArr6[i28];
                        int i31 = i28;
                        q59Var.G0(u03, f4, f29);
                        float f58 = f54 + f28 + q59Var.M4;
                        float f59 = f55 + f21 + q59Var.N4;
                        float c05 = c0(7.31d * u03);
                        float M11 = ((f57 * 0.75f * f57) + f8) * pl.M(21.0f) * 1.1f * f56;
                        int[] iArr3 = iArr2;
                        Bitmap bitmap5 = bitmap4;
                        Paint paint6 = paint4;
                        long[] jArr3 = jArr;
                        f29 = 7.0f;
                        q59Var = this;
                        if (q59Var.J0(f58, f59, M11, i, i2, 1, i29, i30, (Math.max(f5, (M11 / pl.M(15.0f)) - f10) * 0.8f) + f10)) {
                            float e1 = e1(z, z2, f - ((n59Var3.h || (z && q59Var.G.h)) ? q59Var.w1(q59Var.L3, q59Var.M3, i, i2) : c0(u03 * 53.1d) * 0.3f));
                            if (e1 > 0.01f) {
                                float L0 = q59Var.L0(1.0f);
                                float f60 = q59Var.q0;
                                long j2 = (i29 << 32) ^ (i30 & 4294967295L);
                                int i32 = ((int) (((-7046029254386353131L) * j2) >>> 53)) & 2047;
                                int i33 = 0;
                                while (true) {
                                    f14 = e1;
                                    zArr = q59Var.z4;
                                    jArr2 = q59Var.t4;
                                    if (i33 >= 2048 || !zArr[i32] || jArr2[i32] == j2) {
                                        break;
                                    }
                                    i33++;
                                    i32 = (i32 + 1) & 2047;
                                    e1 = f14;
                                }
                                long currentAnimationTimeMillis2 = AnimationUtils.currentAnimationTimeMillis();
                                boolean z4 = zArr[i32];
                                float[] fArr11 = dod.b;
                                float[] fArr12 = q59Var.w4;
                                float[] fArr13 = q59Var.u4;
                                long[] jArr4 = q59Var.y4;
                                float[] fArr14 = q59Var.x4;
                                float[] fArr15 = q59Var.v4;
                                if (z4 && jArr2[i32] == j2) {
                                    f15 = M11;
                                    if (currentAnimationTimeMillis2 - jArr4[i32] <= 1000) {
                                        float exp = 1.0f - ((float) Math.exp((-Math.min(64.0f, r3)) / Math.max(10.0f, (((Math.abs(L0) > Math.abs(fArr15[i32]) || f60 > fArr14[i32]) ? fArr11[48] : fArr11[49]) / 3.4f) / 2.0f)));
                                        float f61 = fArr13[i32];
                                        float z5 = en4.z(L0, f61, exp, f61);
                                        fArr13[i32] = z5;
                                        float f62 = fArr15[i32];
                                        fArr15[i32] = en4.z(z5, f62, exp, f62);
                                        float f63 = fArr12[i32];
                                        float z6 = en4.z(f60, f63, exp, f63);
                                        fArr12[i32] = z6;
                                        float f64 = fArr14[i32];
                                        fArr14[i32] = en4.z(z6, f64, exp, f64);
                                        jArr4[i32] = currentAnimationTimeMillis2;
                                        f16 = fArr15[i32];
                                        float f65 = fArr14[i32];
                                        if (Math.abs(f16) <= 0.05f || f65 > 0.002f) {
                                            q59Var.invalidate();
                                        }
                                        float f66 = (q59Var.J3 * f16) + q59Var.L3;
                                        float f67 = (q59Var.K3 * f16) + q59Var.M3;
                                        f17 = q59Var.q0;
                                        float f68 = c0(61.37d * u03) * 100.0f >= fArr11[17] ? fArr11[18] / 100.0f : 1.0f;
                                        float pow = (float) Math.pow((Math.sin((u03 * 6.283d) + zzb.f(c05, 0.55f, 0.35f, f19)) * 0.5d) + 0.5d, 2.0d);
                                        float f69 = (((((fArr11[43] / 100.0f) * f65) + 1.0f) * zzb.f(pow, 0.1f, (0.06f * f17) + 1.0f, (q59Var.p0 + 1.0f) * (q59Var.m0 * f14))) * f15) / bitmap5.getWidth();
                                        float f70 = fArr11[44] * f65;
                                        canvas.save();
                                        canvas.translate(f66, f67);
                                        canvas.rotate(((c05 - 0.5f) * 70.0f) + q59Var.o0 + f70);
                                        canvas.scale(f69, f69);
                                        int i34 = (int) (((pow * 0.15f) + 0.85f) * q59Var.n0 * 255.0f * f68);
                                        if (l2 >= 1.0f) {
                                            paint = paint5;
                                            paint.setAlpha((int) ((1.0f - l2) * i34));
                                            n59Var2 = n59Var;
                                            f12 = width;
                                            float f71 = -f12;
                                            canvas.drawBitmap(r0(n59Var2, n59Var2.f, z3), f71, f71, paint);
                                        } else {
                                            n59Var2 = n59Var;
                                            paint = paint5;
                                            f12 = width;
                                        }
                                        paint.setAlpha((int) (i34 * l2));
                                        bitmap2 = bitmap5;
                                        float f72 = -f12;
                                        canvas.drawBitmap(r0(n59Var2, bitmap2, false), f72, f72, paint);
                                        if (f17 <= 0.01f) {
                                            ColorFilter colorFilter = paint6.getColorFilter();
                                            f13 = 0.35f;
                                            paint2 = paint6;
                                            paint2.setColorFilter(x0(n59Var2));
                                            paint2.setAlpha((int) (Math.min(1.0f, (fArr11[13] * f17) / 100.0f) * 255.0f * q59Var.n0 * l2));
                                            canvas.drawBitmap(bitmap2, f72, f72, paint2);
                                            paint2.setColorFilter(colorFilter);
                                            float f73 = fArr11[35];
                                            Paint paint7 = q59Var.A4;
                                            if (f73 > 0.5f && q59Var.Y(bitmap2)) {
                                                paint7.setColorFilter(q59Var.A0(n59Var2));
                                                paint7.setAlpha((int) (Math.min(255.0f, ((f17 * 255.0f) * fArr11[37]) / 100.0f) * q59Var.n0 * l2));
                                                canvas.drawBitmap(q59Var.T3, f72, f72, paint7);
                                            }
                                            float f74 = (q59Var.o4 * fArr11[22]) / 100.0f;
                                            if (f74 > 0.01f) {
                                                paint7.setColorFilter(q59Var.A0(n59Var2));
                                                paint7.setAlpha((int) (Math.min(1.0f, f74) * 255.0f * q59Var.n0 * l2));
                                                canvas.drawBitmap(bitmap2, f72, f72, paint7);
                                            }
                                        } else {
                                            f13 = 0.35f;
                                            paint2 = paint6;
                                        }
                                        canvas.restore();
                                        i28 = i31 + 1;
                                        bitmap4 = bitmap2;
                                        n59Var3 = n59Var2;
                                        paint5 = paint;
                                        width = f12;
                                        paint4 = paint2;
                                        jArr = jArr3;
                                        iArr2 = iArr3;
                                        f9 = f13;
                                        z3 = true;
                                        f4 = 2.0f;
                                        f5 = 0.0f;
                                        f8 = 0.55f;
                                        f10 = 1.0f;
                                    }
                                } else {
                                    f15 = M11;
                                }
                                zArr[i32] = z3;
                                jArr2[i32] = j2;
                                fArr15[i32] = L0;
                                fArr13[i32] = L0;
                                fArr14[i32] = f60;
                                fArr12[i32] = f60;
                                jArr4[i32] = currentAnimationTimeMillis2;
                                f16 = fArr15[i32];
                                float f652 = fArr14[i32];
                                if (Math.abs(f16) <= 0.05f) {
                                }
                                q59Var.invalidate();
                                float f662 = (q59Var.J3 * f16) + q59Var.L3;
                                float f672 = (q59Var.K3 * f16) + q59Var.M3;
                                f17 = q59Var.q0;
                                if (c0(61.37d * u03) * 100.0f >= fArr11[17]) {
                                }
                                float pow2 = (float) Math.pow((Math.sin((u03 * 6.283d) + zzb.f(c05, 0.55f, 0.35f, f19)) * 0.5d) + 0.5d, 2.0d);
                                float f692 = (((((fArr11[43] / 100.0f) * f652) + 1.0f) * zzb.f(pow2, 0.1f, (0.06f * f17) + 1.0f, (q59Var.p0 + 1.0f) * (q59Var.m0 * f14))) * f15) / bitmap5.getWidth();
                                float f702 = fArr11[44] * f652;
                                canvas.save();
                                canvas.translate(f662, f672);
                                canvas.rotate(((c05 - 0.5f) * 70.0f) + q59Var.o0 + f702);
                                canvas.scale(f692, f692);
                                int i342 = (int) (((pow2 * 0.15f) + 0.85f) * q59Var.n0 * 255.0f * f68);
                                if (l2 >= 1.0f) {
                                }
                                paint.setAlpha((int) (i342 * l2));
                                bitmap2 = bitmap5;
                                float f722 = -f12;
                                canvas.drawBitmap(r0(n59Var2, bitmap2, false), f722, f722, paint);
                                if (f17 <= 0.01f) {
                                }
                                canvas.restore();
                                i28 = i31 + 1;
                                bitmap4 = bitmap2;
                                n59Var3 = n59Var2;
                                paint5 = paint;
                                width = f12;
                                paint4 = paint2;
                                jArr = jArr3;
                                iArr2 = iArr3;
                                f9 = f13;
                                z3 = true;
                                f4 = 2.0f;
                                f5 = 0.0f;
                                f8 = 0.55f;
                                f10 = 1.0f;
                            }
                        }
                        n59Var2 = n59Var3;
                        paint = paint5;
                        paint2 = paint6;
                        bitmap2 = bitmap5;
                        f12 = width;
                        f13 = 0.35f;
                        i28 = i31 + 1;
                        bitmap4 = bitmap2;
                        n59Var3 = n59Var2;
                        paint5 = paint;
                        width = f12;
                        paint4 = paint2;
                        jArr = jArr3;
                        iArr2 = iArr3;
                        f9 = f13;
                        z3 = true;
                        f4 = 2.0f;
                        f5 = 0.0f;
                        f8 = 0.55f;
                        f10 = 1.0f;
                    }
                    f6 = f9;
                } else {
                    f6 = 0.35f;
                }
                Canvas canvas2 = canvas;
                long[] jArr5 = jArr;
                n59 n59Var4 = n59Var3;
                float f75 = 255.0f;
                em emVar = n59Var4.d;
                Bitmap V = emVar != null ? q59Var.V(emVar) : null;
                Bitmap bitmap6 = (V == null || V.isRecycled()) ? null : V;
                Bitmap bitmap7 = n59Var4.D;
                if (bitmap6 == null && bitmap7 == null) {
                    return;
                }
                long j3 = n59Var4.C;
                if (j3 == 0 && q59Var.X2) {
                    n59Var4.C = 1L;
                    j3 = 1;
                }
                if (j3 == 0 && q59Var.T4) {
                    n59Var4.C = SystemClock.elapsedRealtime();
                }
                long elapsedRealtime = SystemClock.elapsedRealtime();
                if (bitmap6 != null && n59Var4.E == 0) {
                    n59Var4.E = (bitmap7 == null || n59Var4.C == 0) ? 1L : elapsedRealtime;
                }
                if (bitmap6 == null) {
                    l = 0.0f;
                } else {
                    l = n59Var4.E == 1 ? 1.0f : Utilities.l((elapsedRealtime - r7) / 150.0f);
                }
                if (l > 0.0f && l < 1.0f) {
                    q59Var.invalidate();
                }
                if (q59Var.V2) {
                    j = Long.MAX_VALUE;
                } else {
                    long j4 = n59Var4.C;
                    j = j4 == 0 ? -1L : elapsedRealtime - j4;
                }
                Typeface typeface2 = pl.a;
                int i35 = 0;
                while (i35 < q59Var.L4) {
                    float f76 = fArr2[i35];
                    float f77 = f75;
                    float sin = (((float) Math.sin((fArr5[i35] * 2.0f * 3.141592653589793d) + (q59Var.O3 * f6))) * pl.M(3.0f)) + fArr3[i35];
                    int i36 = i35;
                    float f78 = fArr4[i36];
                    long j5 = jArr5[i36];
                    long j6 = j;
                    Canvas canvas3 = canvas2;
                    Bitmap bitmap8 = bitmap6;
                    n59 n59Var5 = n59Var4;
                    if (q59Var.J0(f78, sin, f76, i, i2, 2, (int) (j5 >> 32), (int) j5, (Math.max(0.0f, (f76 / pl.M(40.0f)) - 1.0f) * 0.8f) + 1.0f)) {
                        float e12 = e1(z, z2, f - ((n59Var5.h || (z && q59Var.G.h)) ? q59Var.w1(q59Var.L3, q59Var.M3, i, i2) : c0(fArr5[i36] * 53.1d) * 0.3f));
                        if (e12 > 0.01f) {
                            float l3 = Utilities.l((j6 - q59Var.b(fArr5[i36])) / 380.0f);
                            if (l3 > 0.0f) {
                                float f79 = (f76 / 2.0f) * zzb.f((float) Math.sin((fArr5[i36] * 12.6f) + (q59Var.O3 * 1.3f)), 0.03f, 1.0f, (q59Var.p0 + 1.0f) * e12 * (l3 < 1.0f ? h(l3) : 1.0f) * q59Var.m0);
                                f7 = f3;
                                float L02 = q59Var.L0(f7);
                                canvas3.save();
                                canvas3.translate((q59Var.J3 * L02) + q59Var.L3, (q59Var.K3 * L02) + q59Var.M3);
                                canvas3.rotate(fArr[i36] + q59Var.o0);
                                float f80 = -f79;
                                RectF rectF = q59Var.E4;
                                rectF.set(f80, f80, f79, f79);
                                if (bitmap7 == null) {
                                    rect = null;
                                } else if (l < 1.0f) {
                                    int i37 = (int) ((1.0f - l) * q59Var.n0 * 38.25f);
                                    Paint paint8 = q59Var.D4;
                                    paint8.setAlpha(i37);
                                    rect = null;
                                    canvas3.drawBitmap(bitmap7, (Rect) null, rectF, paint8);
                                } else {
                                    rect = null;
                                }
                                if (bitmap8 != null) {
                                    int i38 = (int) (q59Var.n0 * f77 * l);
                                    Paint paint9 = q59Var.C4;
                                    paint9.setAlpha(i38);
                                    bitmap = bitmap8;
                                    canvas3.drawBitmap(bitmap, rect, rectF, paint9);
                                } else {
                                    bitmap = bitmap8;
                                }
                                canvas3.restore();
                                f3 = f7;
                                i35 = i36 + 1;
                                canvas2 = canvas3;
                                n59Var4 = n59Var5;
                                j = j6;
                                f75 = f77;
                                bitmap6 = bitmap;
                            }
                        }
                    }
                    bitmap = bitmap8;
                    f7 = f3;
                    f3 = f7;
                    i35 = i36 + 1;
                    canvas2 = canvas3;
                    n59Var4 = n59Var5;
                    j = j6;
                    f75 = f77;
                    bitmap6 = bitmap;
                }
            }
        }
    }

    public final void F0(int i) {
        if (this.a) {
            if (i == 2) {
                if (!ygc.h(this.b).p()) {
                    d1(0, qf6.M0(2131746188, null), qf6.M0(2131746187, null));
                    i0();
                    return;
                } else if (this.i1 != i || this.g1 < 0.5f) {
                    AnimationUtils.currentAnimationTimeMillis();
                }
            }
            this.i1 = i;
            this.j1 = i;
            this.k1 = 0.0f;
            this.l9.forceFinished(true);
            if (this.g1 > 0.5f) {
                this.d6 = AnimationUtils.currentAnimationTimeMillis();
            }
            if (this.h1 < 0.5f) {
                this.K2 = AnimationUtils.currentAnimationTimeMillis();
            }
            this.h1 = 1.0f;
            l0();
            if (this.i1 == 2) {
                y0();
            }
            i0();
        }
    }

    public final void G(Canvas canvas, RectF rectF, int i) {
        float centerY = rectF.centerY();
        float M = pl.M(12.0f);
        un unVar = this.M0;
        float c = unVar.c() + pl.M(2.0f) + M;
        float M2 = rectF.left + pl.M(8.0f);
        O(M2, centerY, M, i, canvas, true);
        unVar.u(i);
        unVar.setBounds((int) (M2 + M + pl.M(2.0f)), (int) (centerY - pl.M(8.0f)), (int) (M2 + c + pl.M(40.0f)), (int) (centerY + pl.M(8.0f)));
        unVar.draw(canvas);
    }

    public final void G0(double d, float f, float f2) {
        float c0 = ((c0(31.7d * d) * (f2 - f)) + f) * pl.M(1.0f);
        double c02 = (d * 6.283d) + (((((c0(43.3d * d) < 0.5f ? -1.0d : 1.0d) * 2.0d) * 3.141592653589793d) * this.O3) / ((c0(37.1d * d) * 11.0f) + 9.0f));
        this.M4 = ((float) Math.cos(c02)) * c0;
        this.N4 = c0 * ((float) Math.sin(c02));
    }

    public final void H(Canvas canvas, RectF rectF, float f) {
        o59 o59Var = this.n;
        int f2 = o59Var != null ? mo2.f(0.5f, o59Var.b, o59Var.c) : -12947803;
        Paint paint = this.A1;
        paint.setColor(f2 | (-16777216));
        paint.setAlpha((int) (Utilities.l(f) * 224.4f));
        canvas.drawRect(rectF, paint);
    }

    public final float H0() {
        return (a1() - b1()) + pl.M(8.0f);
    }

    /* JADX WARN: Code restructure failed: missing block: B:45:0x016a, code lost:
    
        if (r4.e != r3) goto L48;
     */
    /* JADX WARN: Removed duplicated region for block: B:105:0x019e  */
    /* JADX WARN: Removed duplicated region for block: B:40:0x0160  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void I(Canvas canvas, int i, TL_stars.TL_starGiftUnique tL_starGiftUnique, float f, float f2, float f3, float f4) {
        float f5;
        float f6;
        float f7;
        TLRPC.Document document;
        TLRPC.Document document2;
        float f8;
        float f9;
        float f10;
        Bitmap bitmap;
        Paint a;
        Canvas canvas2 = canvas;
        long currentAnimationTimeMillis = AnimationUtils.currentAnimationTimeMillis();
        if (i == this.Q7) {
            if (this.T7 < this.S7) {
                float l = 1.0f - Utilities.l((currentAnimationTimeMillis - r12) / 120.0f);
                f5 = 1.0f - ((1.0f - (l * l)) * 0.06f);
            } else {
                f5 = x07.z(1.0f, (float) g1((currentAnimationTimeMillis - r6) / 1000.0f, 0.6d, 0.3d), 0.06f, 1.0f);
            }
        } else {
            f5 = 1.0f;
        }
        if (f5 != 1.0f) {
            canvas2.save();
            canvas2.scale(f5, f5, (f3 / 2.0f) + f, (f4 / 2.0f) + f2);
        }
        int[] iArr = this.j2;
        e0(iArr, i);
        int i2 = iArr[0];
        int i3 = iArr[1];
        ArrayList<TL_stars.StarGiftAttribute> arrayList = tL_starGiftUnique.attributes;
        int size = arrayList.size();
        int i4 = 0;
        TLRPC.Document document3 = null;
        while (i4 < size) {
            TL_stars.StarGiftAttribute starGiftAttribute = arrayList.get(i4);
            i4++;
            TL_stars.StarGiftAttribute starGiftAttribute2 = starGiftAttribute;
            if (starGiftAttribute2 instanceof TL_stars.starGiftAttributeModel) {
                document3 = ((TL_stars.starGiftAttributeModel) starGiftAttribute2).document;
            }
        }
        RectF rectF = this.H1;
        rectF.set(f, f2, f + f3, f2 + f4);
        Paint paint = this.A1;
        paint.setColor(-1);
        long j = tL_starGiftUnique.id;
        LongSparseArray longSparseArray = this.S5;
        RadialGradient radialGradient = (RadialGradient) longSparseArray.get(j);
        if (radialGradient == null) {
            radialGradient = new RadialGradient(0.0f, 0.0f, 1.0f, new int[]{i2, i3}, (float[]) null, Shader.TileMode.CLAMP);
            longSparseArray.put(tL_starGiftUnique.id, radialGradient);
        }
        float f11 = f4 * 0.7f;
        float max = Math.max(1.0f, f3 / f4) * f11;
        Matrix matrix = this.P5;
        matrix.setScale(max, f11);
        matrix.postTranslate(rectF.centerX(), rectF.centerY());
        radialGradient.setLocalMatrix(matrix);
        paint.setShader(radialGradient);
        float f12 = this.V7;
        canvas2.drawRoundRect(rectF, f12, f12, paint);
        paint.setShader(null);
        canvas2.save();
        this.F1.rewind();
        this.F1.addRoundRect(rectF, f12, f12, Path.Direction.CW);
        canvas2.clipPath(this.F1);
        int i5 = iArr[2] | (-16777216);
        p59 l1 = l1(tL_starGiftUnique);
        cm cmVar = l1.a;
        if (cmVar == null || cmVar.f[0] == null) {
            f6 = f12;
            f7 = 0.7f;
            document = document3;
        } else {
            canvas2.save();
            canvas2.translate(rectF.centerX(), rectF.centerY());
            int i6 = Build.VERSION.SDK_INT;
            if (i6 >= 29) {
                cm cmVar2 = l1.a;
                f7 = 0.7f;
                Drawable drawable = cmVar2.f[0];
                if (drawable != null && cmVar2.d.c == 1.0f && (drawable instanceof em)) {
                    em emVar = (em) drawable;
                    vl vlVar = emVar.k;
                    if (vlVar != null) {
                        long h = emVar.h();
                        document = document3;
                        if (h == l1.b) {
                            bitmap = vlVar.n();
                            if (bitmap == null) {
                                if (l1.c != bitmap || (a = l1.d) == null) {
                                    l1.c = bitmap;
                                    a = t4.a(bitmap);
                                    l1.d = a;
                                }
                                l1.e = i5;
                                a.setColorFilter(i6 >= 29 ? vy.C(i5) : new PorterDuffColorFilter(i5, PorterDuff.Mode.SRC_IN));
                                f6 = f12;
                                pwa.b(canvas2, 2, l1.d, bitmap, rectF.width(), rectF.height(), 1.0f);
                                canvas2 = canvas;
                                canvas2.restore();
                            } else {
                                f6 = f12;
                                l1.a.k(Integer.valueOf(i5));
                                canvas2 = canvas;
                                pwa.a(canvas2, 2, l1.a, rectF.width(), rectF.height(), 1.0f, 1.0f);
                                canvas2.restore();
                            }
                        }
                    } else {
                        document = document3;
                    }
                    bitmap = null;
                    if (bitmap == null) {
                    }
                } else {
                    f6 = f12;
                }
            } else {
                f6 = f12;
                f7 = 0.7f;
            }
            document = document3;
            l1.a.k(Integer.valueOf(i5));
            canvas2 = canvas;
            pwa.a(canvas2, 2, l1.a, rectF.width(), rectF.height(), 1.0f, 1.0f);
            canvas2.restore();
        }
        canvas2.restore();
        paint.setColor(318767103);
        canvas2.drawRoundRect(rectF, f6, f6, paint);
        Paint paint2 = this.B1;
        paint2.setColor(1308622847);
        paint2.setStrokeWidth(Math.max(1.0f, pl.O(0.4f)));
        RectF rectF2 = this.W5;
        rectF2.set(rectF);
        rectF2.inset(0.5f, 0.5f);
        float f13 = f6 - 0.5f;
        canvas2.drawRoundRect(rectF2, f13, f13, paint2);
        long currentAnimationTimeMillis2 = AnimationUtils.currentAnimationTimeMillis();
        int i7 = this.M7;
        if (i != i7 || this.P7 <= 0.5f) {
            document2 = document;
            if (i == this.R7 || (i == i7 && this.P7 < 0.5f)) {
                float l2 = Utilities.l((currentAnimationTimeMillis2 - this.U7) / 180.0f);
                f8 = 1.0f - (l2 * l2);
            } else {
                f8 = 0.0f;
            }
        } else {
            document2 = document;
            float l3 = 1.0f - Utilities.l((currentAnimationTimeMillis2 - this.T7) / 260.0f);
            f8 = dq1.v(l3, l3, l3, 1.0f);
        }
        if (f8 > 0.002f) {
            boolean z = i == this.M7 && this.P7 > 0.5f;
            f9 = 3.0f;
            float T1 = pl.T1(pl.O(1.0f), pl.M(4.0f), f8);
            float M = pl.M(2.0f) * f8;
            float min = Math.min(1.0f, z ? f8 * 4.0f : f8 * 3.0f);
            rectF2.set(rectF);
            rectF2.inset(T1, T1);
            paint2.setColor(-1);
            paint2.setAlpha((int) (min * 255.0f * (i == this.M7 ? (f8 * 0.3f) + f7 : 1.0f)));
            paint2.setStrokeWidth(M);
            float f14 = f6 - T1;
            canvas2.drawRoundRect(rectF2, Math.max(0.0f, f14), Math.max(0.0f, f14), paint2);
        } else {
            f9 = 3.0f;
        }
        if (document2 != null) {
            em g0 = g0(tL_starGiftUnique.id, document2);
            float f15 = 0.82f * f4;
            long currentAnimationTimeMillis3 = AnimationUtils.currentAnimationTimeMillis();
            int i8 = this.M7;
            if (i == i8 && this.P7 > 0.5f) {
                f10 = 1.0f - (((float) g1((currentAnimationTimeMillis3 - this.T7) / 1000.0f, 0.6d, 0.3d)) * 0.14f);
            } else if (i == this.R7 || (i == i8 && this.P7 < 0.5f)) {
                float l4 = Utilities.l((currentAnimationTimeMillis3 - this.U7) / 180.0f);
                f10 = ((f9 - (l4 * 2.0f)) * 0.14f * l4 * l4) + 0.86f;
            } else {
                f10 = 1.0f;
            }
            float f16 = (f15 * f10) / 2.0f;
            g0.setBounds((int) (rectF.centerX() - f16), (int) (rectF.centerY() - f16), (int) (rectF.centerX() + f16), (int) (rectF.centerY() + f16));
            g0.setAlpha(es7.d4);
            g0.setColorFilter(null);
            g0.draw(canvas2);
        }
        if (f5 != 1.0f) {
            canvas2.restore();
        }
    }

    public final void I0(float f, float f2, int i) {
        Path path;
        int i2;
        int i3;
        TLRPC.Document document;
        TLRPC.Document document2;
        TL_stars.TL_starGiftUnique tL_starGiftUnique = (TL_stars.TL_starGiftUnique) this.w1.get(i);
        o59 o59Var = new o59();
        o59Var.a = (byte) 2;
        o59Var.f = i;
        final n59 n59Var = new n59();
        n59Var.a = (byte) 2;
        n59Var.q = i;
        long j = tL_starGiftUnique.id;
        n59Var.r = (int) (j ^ (j >>> 32));
        ArrayList<TL_stars.StarGiftAttribute> arrayList = tL_starGiftUnique.attributes;
        int size = arrayList.size();
        int i4 = 0;
        int i5 = 0;
        while (i5 < size) {
            TL_stars.StarGiftAttribute starGiftAttribute = arrayList.get(i5);
            i5++;
            TL_stars.StarGiftAttribute starGiftAttribute2 = starGiftAttribute;
            if ((starGiftAttribute2 instanceof TL_stars.starGiftAttributePattern) && (document2 = ((TL_stars.starGiftAttributePattern) starGiftAttribute2).document) != null) {
                n59Var.A = document2;
                n59Var.c = em.l(this.b, 9, document2);
            } else if ((starGiftAttribute2 instanceof TL_stars.starGiftAttributeModel) && (document = ((TL_stars.starGiftAttributeModel) starGiftAttribute2).document) != null) {
                n59Var.z = document;
                n59Var.d = em.l(this.b, 24, document);
            }
        }
        e0(this.j2, i);
        o59Var.b = x(this.j2[0], false);
        int x = x(this.j2[1], true);
        o59Var.c = x;
        o59Var.d = this.j2[2];
        o59Var.e = v(o59Var.b, x);
        o59Var.h = Z0(o59Var.b);
        o59Var.g = b49.k(0.5f, o59Var.b, o59Var.c);
        n59Var.j = k1(o59Var.d, o59Var.b);
        double[] dArr = {r15, 0.0d, 0.0d};
        mo2.j(k1(o59Var.d, o59Var.b) | (-16777216), dArr);
        double min = Math.min(97.0d, dArr[0] + 20.0d);
        float[] fArr = new float[3];
        Color.colorToHSV(mo2.b(min, dArr[1], dArr[2]), fArr);
        fArr[1] = Math.min(1.0f, fArr[1] * 1.15f);
        n59Var.s = Color.HSVToColor(fArr) | (-16777216);
        n59Var.v.setColorFilter(new PorterDuffColorFilter(n59Var.s, PorterDuff.Mode.SRC_IN));
        n59Var.t = -1;
        n59Var.B = tL_starGiftUnique;
        em emVar = n59Var.c;
        if (emVar != null) {
            emVar.b(this);
        }
        em emVar2 = n59Var.d;
        if (emVar2 != null) {
            emVar2.b(this);
        }
        TLRPC.Document document3 = n59Var.z;
        if (document3 != null) {
            int i6 = 0;
            while (true) {
                if (i6 >= document3.thumbs.size()) {
                    path = null;
                    break;
                } else {
                    if (document3.thumbs.get(i6) instanceof TLRPC.TL_photoPathSize) {
                        path = ((TLRPC.TL_photoPathSize) document3.thumbs.get(i6)).svgPath;
                        break;
                    }
                    i6++;
                }
            }
            if (path != null) {
                while (true) {
                    if (i4 >= document3.attributes.size()) {
                        i2 = 512;
                        i3 = 512;
                        break;
                    }
                    TLRPC.DocumentAttribute documentAttribute = document3.attributes.get(i4);
                    if (((documentAttribute instanceof TLRPC.TL_documentAttributeImageSize) || (documentAttribute instanceof TLRPC.TL_documentAttributeVideo)) && (i2 = documentAttribute.w) > 0 && (i3 = documentAttribute.h) > 0) {
                        break;
                    } else {
                        i4++;
                    }
                }
                final Path path2 = new Path(path);
                float f3 = I9;
                final float f4 = f3 / i2;
                final float f5 = f3 / i3;
                final int i7 = n59Var.j;
                Utilities.e.b(new Runnable() { // from class: k59
                    @Override // java.lang.Runnable
                    public final void run() {
                        Bitmap bitmap;
                        float f6 = f4;
                        float f7 = f5;
                        int i8 = i7;
                        Path path3 = path2;
                        try {
                            int i9 = q59.I9;
                            bitmap = Bitmap.createBitmap(i9, i9, Bitmap.Config.ARGB_8888);
                            Canvas canvas = new Canvas(bitmap);
                            canvas.scale(f6, f7);
                            Paint paint = new Paint(1);
                            paint.setColor(i8);
                            canvas.drawPath(path3, paint);
                            bitmap.prepareToDraw();
                        } catch (Throwable th) {
                            ve4.g(th, true);
                            bitmap = null;
                        }
                        pl.e3(new bb8((Object) q59.this, (Object) n59Var, (Object) bitmap, (byte) 20));
                    }
                });
            }
        }
        this.J.clear();
        Y0(o59Var, f, f2);
        if (!this.h2) {
            this.r2 = j(this.p2, 0.03f, 0.005f);
            this.p2 = AnimationUtils.currentAnimationTimeMillis();
        }
        setPattern(n59Var);
    }

    public final void J(Canvas canvas, RectF rectF, float f, float f2) {
        RectF rectF2;
        float f3;
        RectF rectF3;
        float f4;
        char c;
        char c2;
        if (f2 <= 0.0f) {
            return;
        }
        if (this.B6) {
            float min = Math.min(0.0f, pl.O(dod.a[2][8]));
            rectF3 = this.X5;
            rectF2 = rectF;
            rectF3.set(rectF2);
            rectF3.inset(min, min);
            f3 = f - min;
        } else {
            rectF2 = rectF;
            f3 = f;
            rectF3 = rectF2;
        }
        boolean z = (j0(canvas) || this.a3 == null) ? false : true;
        if (z && this.a3 != null && this.c3 != null) {
            float f5 = this.h3;
            Matrix matrix = this.f3;
            matrix.setScale(f5, f5);
            float f6 = (-f5) / 2.0f;
            matrix.postTranslate(f6, f6);
            this.c3.setLocalMatrix(matrix);
            int l = (int) (Utilities.l(f2) * 255.0f);
            Paint paint = this.e3;
            paint.setAlpha(l);
            canvas.drawRoundRect(rectF3, f3, f3, paint);
            paint.setAlpha(es7.d4);
        }
        this.F1.rewind();
        this.F1.addRoundRect(rectF3, f3, f3, Path.Direction.CW);
        canvas.save();
        canvas.clipPath(this.F1);
        float[] fArr = dod.b;
        if (z) {
            f4 = 0.0f;
            c = '\t';
            c2 = 3;
        } else if (vy.q() && j0(canvas)) {
            f4 = 0.0f;
            if (f2 < 1.0f) {
                canvas.saveLayerAlpha(rectF3, (int) (f2 * 255.0f));
            }
            if (!this.t6 || this.s6 <= 0.004f) {
                c = '\t';
                c2 = 3;
                Object obj = this.J1;
                canvas.save();
                canvas.scale(9.0f, 9.0f);
                vy.j(canvas, obj);
                canvas.restore();
            } else {
                canvas.save();
                canvas.scale(8.0f, 8.0f);
                if (this.u6 == null) {
                    this.u6 = xl1.d("qrSheetLift");
                }
                float round = Math.round(this.s6 * 50.0f) / 50.0f;
                c = '\t';
                o59 o59Var = this.n;
                int i = o59Var != null ? o59Var.b : 0;
                if (round == this.v6 && this.w6 == 1 && this.x6 == i) {
                    c2 = 3;
                } else {
                    this.v6 = round;
                    this.w6 = 1;
                    this.x6 = i;
                    Object obj2 = this.u6;
                    c2 = 3;
                    float max = (fArr[10] / 100.0f) * round * ((float) Math.max(0.0d, Math.min(1.0d, (0.85d - (o59Var != null ? mo2.h(o59Var.b) : 0.3d)) / 0.45d)));
                    float B = a10.B(fArr[11], 100.0f, round, 1.0f);
                    float f7 = ((0.5f - (B * 0.5f)) + max) * 255.0f;
                    vy.y(obj2, Math.max(0.5f, pl.O(pl.T1(fArr[2], fArr[12], round)) / 8.0f), new float[]{B, 0.0f, 0.0f, 0.0f, f7, 0.0f, B, 0.0f, 0.0f, f7, 0.0f, 0.0f, B, 0.0f, f7, 0.0f, 0.0f, 0.0f, 1.0f, 0.0f});
                }
                Canvas c3 = vy.c((getWidth() + 7) / 8, (getHeight() + 7) / 8, this.u6);
                c3.scale(0.125f, 0.125f);
                vy.j(c3, this.I1);
                vy.m(this.u6);
                vy.j(canvas, this.u6);
                canvas.restore();
            }
            if (f2 < 1.0f) {
                canvas.restore();
            }
        } else {
            f4 = 0.0f;
            c = '\t';
            c2 = 3;
            H(canvas, rectF3, f2);
        }
        int i2 = this.U8;
        if (i2 == 0) {
            i2 = g((fArr[c2] + (this.t6 ? fArr[c] * this.s6 : f4)) / 100.0f, 16777215);
        }
        Paint paint2 = this.A1;
        paint2.setColor(i2);
        paint2.setAlpha((int) (Color.alpha(paint2.getColor()) * f2));
        canvas.drawRect(rectF3, paint2);
        o49.b(canvas, rectF3, f2);
        boolean z2 = this.t6;
        if ((((z2 || this.B6) ? f4 : (fArr[21] / 100.0f) * this.c6) > f4 || fArr[39] > f4) && this.A3 && !z2 && !this.B6) {
            int width = getWidth();
            int height = getHeight();
            float c1 = c1(rectF3.left, rectF3.centerY(), width, height);
            float c12 = c1(rectF3.centerX(), rectF3.centerY(), width, height);
            float c13 = c1(rectF3.right, rectF3.centerY(), width, height);
            if (c1 + c12 + c13 > 0.01f) {
                float f8 = ((fArr[39] * 1.25f) / 100.0f) * this.c6 * 0.1f;
                float f9 = c12 * f8 * f2;
                float f10 = f8 * c13 * f2;
                float centerX = rectF3.centerX();
                L(rectF3.left, centerX, c1 * f8 * f2, f9, canvas, rectF3);
                L(centerX, rectF3.right, f9, f10, canvas, rectF3);
            }
        }
        canvas.restore();
        C(canvas, null, rectF2, f, f2);
    }

    /* JADX WARN: Removed duplicated region for block: B:23:0x01ad  */
    /* JADX WARN: Removed duplicated region for block: B:26:0x01e2  */
    /* JADX WARN: Removed duplicated region for block: B:29:0x020b  */
    /* JADX WARN: Removed duplicated region for block: B:44:0x02c3  */
    /* JADX WARN: Removed duplicated region for block: B:56:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:59:0x029b  */
    /* JADX WARN: Removed duplicated region for block: B:62:0x0264  */
    /* JADX WARN: Removed duplicated region for block: B:63:0x0275  */
    /* JADX WARN: Removed duplicated region for block: B:64:0x0217  */
    /* JADX WARN: Removed duplicated region for block: B:67:0x01f4  */
    /* JADX WARN: Removed duplicated region for block: B:70:0x01be  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final boolean J0(float f, float f2, float f3, int i, int i2, int i3, int i4, int i5, float f4) {
        float f5;
        float f6;
        int i6;
        int i7;
        float f7;
        int i8;
        float f8;
        float f9;
        float f10;
        float f11;
        float f12;
        float f13;
        float f14;
        float f15;
        float exp;
        float f16;
        float f17;
        float f1;
        float f18;
        float f19;
        float f20;
        float f21;
        float M = pl.M(90.0f);
        float f22 = 1.3f * M;
        float f23 = -f22;
        if (f < f23) {
            return false;
        }
        float f24 = i;
        if (f > f24 + f22 || f2 < f23) {
            return false;
        }
        float f25 = i2;
        if (f2 > f22 + f25) {
            return false;
        }
        long j = ((i3 << 60) ^ ((i4 & 1073741823) << 30)) ^ (i5 & 1073741823);
        m59 m59Var = this.N3;
        int i9 = m59Var.m;
        float[] fArr = m59Var.j;
        float[] fArr2 = m59Var.i;
        float[] fArr3 = m59Var.h;
        float[] fArr4 = m59Var.g;
        float[] fArr5 = m59Var.f;
        float[] fArr6 = m59Var.e;
        float[] fArr7 = m59Var.d;
        float[] fArr8 = m59Var.c;
        long[] jArr = m59Var.a;
        boolean[] zArr = m59Var.b;
        int[] iArr = m59Var.k;
        int i10 = -1;
        if (i9 != 0) {
            long j2 = (j ^ (j >>> 33)) * (-49064778989728563L);
            f5 = f25;
            f6 = f24;
            i6 = (int) ((j2 ^ (j2 >>> 33)) & 4095);
            while (zArr[i6]) {
                if (jArr[i6] == j) {
                    break;
                }
                i6 = (i6 + 1) & 4095;
            }
        } else {
            f5 = f25;
            f6 = f24;
        }
        i6 = -1;
        if (this.s >= 1.0f || this.r == null) {
            i7 = i6;
            f7 = 0.0f;
        } else {
            if (i6 >= 0) {
                f7 = 0.0f;
                if (iArr[i6] == this.r0) {
                    i7 = i6;
                }
            } else {
                f7 = 0.0f;
            }
            float f26 = this.x;
            i7 = i6;
            double max = Math.max(f26, f6 - f26);
            float f27 = this.y;
            float hypot = ((float) Math.hypot(max, Math.max(f27, f5 - f27))) + pl.M(60.0f);
            float f28 = f - this.x;
            float f29 = f2 - this.y;
            float sqrt = (float) Math.sqrt((f29 * f29) + (f28 * f28));
            if (sqrt <= x1(this.s) * hypot) {
                if (i7 < 0) {
                    if (m59Var.m >= 3072) {
                        f18 = f28;
                        f19 = f29;
                    } else {
                        long j3 = (j ^ (j >>> 33)) * (-49064778989728563L);
                        f19 = f29;
                        int i11 = (int) ((j3 ^ (j3 >>> 33)) & 4095);
                        while (true) {
                            if (!zArr[i11]) {
                                zArr[i11] = true;
                                jArr[i11] = j;
                                iArr[i11] = -1;
                                fArr[i11] = f7;
                                fArr2[i11] = f7;
                                fArr3[i11] = f7;
                                fArr4[i11] = f7;
                                fArr5[i11] = f7;
                                fArr6[i11] = f7;
                                fArr7[i11] = f7;
                                fArr8[i11] = f7;
                                int[] iArr2 = m59Var.l;
                                f18 = f28;
                                int i12 = m59Var.m;
                                m59Var.m = i12 + 1;
                                iArr2[i12] = i11;
                                break;
                            }
                            if (jArr[i11] == j) {
                                f18 = f28;
                                break;
                            }
                            i11 = (i11 + 1) & 4095;
                        }
                        i10 = i11;
                    }
                    i8 = i10;
                } else {
                    f18 = f28;
                    f19 = f29;
                    i8 = i7;
                }
                if (i8 >= 0) {
                    iArr[i8] = this.r0;
                    float f30 = 1.0f / f4;
                    if (sqrt > 1.0f) {
                        f20 = f18 / sqrt;
                        f21 = f19 / sqrt;
                    } else {
                        f20 = f7;
                        f21 = -1.0f;
                    }
                    fArr6[i8] = a10.x(f20, pl.M(360.0f), f30, fArr6[i8]);
                    fArr5[i8] = a10.x(f21, pl.M(360.0f), f30, fArr5[i8]);
                    fArr3[i8] = a10.x(f20 >= f7 ? 1.0f : -1.0f, 180.0f, f30, fArr3[i8]);
                    fArr[i8] = fArr[i8] + 1.8f;
                }
                if (i8 < 0) {
                    f8 = f + fArr8[i8];
                    f9 = f2 + fArr7[i8];
                    this.o0 = fArr4[i8];
                    this.p0 = fArr2[i8];
                } else {
                    float f31 = f7;
                    this.o0 = f31;
                    this.p0 = f31;
                    f8 = f;
                    f9 = f2;
                }
                float f32 = f6 / 2.0f;
                float l = (l() / 2.0f) + m();
                f10 = f8 - f32;
                f11 = f9 - l;
                if (f10 <= 0.5f) {
                    f13 = 1.0f;
                    f12 = 2.0f;
                    f14 = Math.max(0.0f, f10 / Math.max(1.0f, f6 - f32));
                } else {
                    f12 = 2.0f;
                    f13 = 1.0f;
                    f14 = 0.0f;
                    if (f10 < -0.5f) {
                        f14 = Math.max(0.0f, (-f10) / Math.max(1.0f, f32));
                    }
                }
                if (f11 <= 0.5f) {
                    f14 = Math.max(f14, f11 / Math.max(f13, f5 - l));
                } else if (f11 < -0.5f) {
                    f14 = Math.max(f14, (-f11) / Math.max(f13, l));
                }
                float min = Math.min(f13, f14);
                float f110 = f13 - (f1(0.55f, f13, min) * 0.22f);
                float f111 = f13 - (f1(0.8f, f13, min) * 0.2f);
                if (f8 < M || f8 > f6 - f8) {
                    if (f6 - f8 >= M) {
                        exp = (float) Math.exp((r9 / M) - 1.0f);
                        f16 = f6 - (M * exp);
                    } else {
                        f15 = 1.0f;
                        if (f9 < M || f9 > f5 - f9) {
                            if (f5 - f9 < M) {
                                float exp2 = (float) Math.exp((r10 / M) - 1.0f);
                                f17 = f5 - (M * exp2);
                                f15 = Math.min(f15, exp2);
                            }
                            f1 = f1(0.08f, 0.25f, f15) * f111;
                            this.n0 = f1;
                            if (f1 <= 0.004f) {
                                return false;
                            }
                            if (f3 * f110 < pl.M(10.0f)) {
                                f110 = pl.M(10.0f) / Math.max(1.0f, f3);
                            }
                            float f33 = f15 * f110;
                            if (i3 != 1) {
                                f33 = Math.max(f33, Math.min(f3, pl.M(9.0f)) / Math.max(1.0f, f3));
                            }
                            this.m0 = f33;
                            float f34 = (f3 * f33) / f12;
                            float l2 = Utilities.l(Math.min(Math.min(f8 - f34, (f6 - f8) - f34), Math.min(f9 - f34, (f5 - f9) - f34)) / pl.M(12.0f));
                            float f35 = (3.0f - (l2 * f12)) * l2 * l2 * this.n0;
                            this.n0 = f35;
                            if (f35 <= 0.004f) {
                                return false;
                            }
                            this.L3 = f8;
                            this.M3 = f9;
                            this.q0 = c1(f8, f9, i, i2);
                            this.o4 = this.n4;
                            this.r4 = this.p4;
                            this.s4 = this.q4;
                            return true;
                        }
                        float exp3 = (float) Math.exp((f9 / M) - 1.0f);
                        f17 = M * exp3;
                        f15 = Math.min(f15, exp3);
                        f9 = f17;
                        f1 = f1(0.08f, 0.25f, f15) * f111;
                        this.n0 = f1;
                        if (f1 <= 0.004f) {
                        }
                    }
                } else {
                    exp = (float) Math.exp((f8 / M) - f13);
                    f16 = M * exp;
                }
                float f36 = f16;
                f15 = exp;
                f8 = f36;
                if (f9 < M) {
                }
                if (f5 - f9 < M) {
                }
                f1 = f1(0.08f, 0.25f, f15) * f111;
                this.n0 = f1;
                if (f1 <= 0.004f) {
                }
            }
        }
        i8 = i7;
        if (i8 < 0) {
        }
        float f322 = f6 / 2.0f;
        float l3 = (l() / 2.0f) + m();
        f10 = f8 - f322;
        f11 = f9 - l3;
        if (f10 <= 0.5f) {
        }
        if (f11 <= 0.5f) {
        }
        float min2 = Math.min(f13, f14);
        float f1102 = f13 - (f1(0.55f, f13, min2) * 0.22f);
        float f1112 = f13 - (f1(0.8f, f13, min2) * 0.2f);
        if (f8 < M) {
        }
        if (f6 - f8 >= M) {
        }
    }

    public final void K(Canvas canvas) {
        float f;
        float f2;
        int i;
        float f3;
        Canvas canvas2 = canvas;
        if (this.l1 <= 0.001f) {
            return;
        }
        float M = pl.M(222.0f);
        float M2 = pl.M(46.0f);
        float M3 = pl.M(54.0f);
        float f4 = this.z0 ? M2 + M2 : M2 + M3 + M2;
        float f5 = this.g1;
        RectF rectF = this.K5;
        float M4 = f5 > 0.5f ? (rectF.bottom + pl.M(6.0f)) - f4 : rectF.top - pl.M(6.0f);
        float width = (getWidth() - M) / 2.0f;
        RectF rectF2 = this.L8;
        rectF2.set(width, M4, M + width, f4 + M4);
        float f6 = this.F8;
        float f7 = this.G8;
        float l = Utilities.l(this.l1);
        float T1 = pl.T1(rectF.left, rectF2.left, f6);
        float T12 = pl.T1(rectF.top, rectF2.top, f7);
        float T13 = pl.T1(rectF.right, rectF2.right, f6);
        float T14 = pl.T1(rectF.bottom, rectF2.bottom, f7);
        RectF rectF3 = this.K8;
        rectF3.set(T1, T12, T13, T14);
        float min = Math.min(rectF3.height() / 2.0f, Math.min(rectF3.width() / 2.0f, pl.T1(rectF.height() / 2.0f, pl.M(22.0f), Utilities.l(f7))));
        float d = x07.d(this.H8, 9.0f, 1.0f, -0.25f) * pl.M(5.0f);
        float f8 = rectF3.left;
        float f9 = rectF3.top;
        float f10 = rectF3.right;
        float f11 = 1.0f;
        float f12 = rectF3.bottom;
        float centerX = rectF3.centerX();
        this.J8.rewind();
        float f13 = f8 + min;
        this.J8.moveTo(f13, f9);
        float f14 = f10 - min;
        this.J8.lineTo(f14, f9);
        float f15 = f9 + min;
        this.J8.quadTo(f10, f9, f10, f15);
        float f16 = f12 - min;
        this.J8.lineTo(f10, f16);
        this.J8.quadTo(f10, f12, f14, f12);
        float f17 = f12 + d;
        this.J8.cubicTo(pl.T1(f14, centerX, 0.55f), f17, pl.T1(f13, centerX, 0.55f), f17, f13, f12);
        this.J8.quadTo(f8, f12, f8, f16);
        this.J8.lineTo(f8, f15);
        this.J8.quadTo(f8, f9, f13, f9);
        this.J8.close();
        float max = Math.max(0.0f, d) + f12;
        RectF rectF4 = this.H1;
        rectF4.set(f8, f9, f10, max);
        Path path = this.J8;
        canvas2.save();
        canvas2.clipPath(path);
        float f18 = 255.0f;
        if (vy.q() && j0(canvas)) {
            Object obj = this.J1;
            canvas2.save();
            canvas2.scale(9.0f, 9.0f);
            vy.j(canvas2, obj);
            canvas2.restore();
        } else if (this.a3 != null) {
            int l2 = (int) (Utilities.l(1.0f) * 255.0f);
            Paint paint = this.d3;
            paint.setAlpha(l2);
            Bitmap bitmap = this.a3;
            if (bitmap != null) {
                y(canvas2, bitmap);
            }
            paint.setAlpha(es7.d4);
        } else {
            H(canvas2, rectF4, 1.0f);
        }
        Paint paint2 = this.A1;
        paint2.setColor(352321535);
        paint2.setAlpha((int) (Color.alpha(paint2.getColor()) * 1.0f));
        canvas2.drawRect(rectF4, paint2);
        o49.b(canvas2, rectF4, 1.0f);
        canvas2.restore();
        C(canvas2, path, rectF4, 0.0f, 1.0f);
        canvas2.save();
        canvas2.clipPath(this.J8);
        float f19 = l / 0.3f;
        float l3 = 1.0f - Utilities.l(f19);
        float f20 = 0.004f;
        float f21 = 0.15f;
        boolean z = false;
        int i2 = 1;
        if (l3 > 0.004f) {
            canvas2.saveLayerAlpha(rectF4, (int) (l3 * 255.0f));
            float l4 = 1.0f - (Utilities.l(f19) * 0.15f);
            canvas2.scale(l4, l4, rectF.centerX(), rectF.centerY());
            this.U5 = true;
            int width2 = getWidth();
            System.currentTimeMillis();
            B(canvas2, width2);
            this.U5 = false;
            canvas2.restore();
        }
        float centerX2 = rectF3.centerX() - rectF2.centerX();
        float f22 = rectF3.top - rectF2.top;
        float f23 = 0.6f;
        if (Math.abs(this.H8) < 0.6f) {
            centerX2 = Math.round(centerX2);
            f22 = Math.round(f22);
        }
        canvas2.save();
        canvas2.translate(centerX2, f22);
        TextPaint textPaint = this.D1;
        textPaint.setSubpixelText(true);
        textPaint.setLinearText(false);
        String[] strArr = {qf6.M0(2131746199, null), qf6.M0(this.y0 ? 2131746203 : 2131746201, null), qf6.M0(2131746198, null)};
        String[] strArr2 = {null, qf6.M0(this.y0 ? 2131746202 : 2131746200, null), null};
        int i3 = 0;
        float f24 = M4;
        while (i3 < 3) {
            RectF[] rectFArr = this.z8;
            if (i3 == i2 && this.z0) {
                rectFArr[i3].setEmpty();
                i = i3;
                f = f18;
                f2 = f20;
            } else {
                float f25 = strArr2[i3] != null ? M3 : M2;
                f = f18;
                f2 = f20;
                float f26 = f24 + f25;
                rectFArr[i3].set(rectF2.left, f24, rectF2.right, f26);
                float f1 = this.m1 > 0.5f ? f1(f21, f23, l) : f1(f23, f11, l);
                if (f1 <= f2) {
                    i = i3;
                } else {
                    M(canvas2, i3, rectFArr[i3], z);
                    canvas2.save();
                    float f27 = (f25 / 2.0f) + f24;
                    if (i3 == 2) {
                        i = i3;
                        o0(canvas2, this.M1, rectF2.left + pl.M(26.0f), f27, pl.M(20.0f), f1);
                        canvas2 = canvas;
                    } else {
                        i = i3;
                        if (i == 0) {
                            canvas2 = canvas;
                            o0(canvas2, this.T1, rectF2.left + pl.M(26.0f), f27, pl.M(20.0f), f1);
                        } else {
                            canvas2 = canvas;
                            boolean z2 = this.y0;
                            Bitmap bitmap2 = z2 ? this.P8 : this.Q8;
                            if (bitmap2 != null) {
                                f3 = 26.0f;
                            } else {
                                int round = Math.round(pl.M(22.4f));
                                Bitmap createBitmap = Bitmap.createBitmap(round, round, Bitmap.Config.ALPHA_8);
                                f3 = 26.0f;
                                Canvas canvas3 = new Canvas(createBitmap);
                                float f28 = round / 24.0f;
                                canvas3.scale(f28, f28);
                                Paint paint3 = new Paint(1);
                                Paint.Style style = Paint.Style.STROKE;
                                paint3.setStyle(style);
                                paint3.setStrokeWidth(1.66f);
                                Paint.Cap cap = Paint.Cap.ROUND;
                                paint3.setStrokeCap(cap);
                                paint3.setStrokeJoin(Paint.Join.ROUND);
                                paint3.setColor(-16777216);
                                canvas3.drawCircle(11.0f, 11.0f, 8.0f, paint3);
                                canvas3.drawLine(11.0f, 11.0f, 11.0f, 6.6f, paint3);
                                canvas3.drawLine(11.0f, 11.0f, 7.8f, 11.0f, paint3);
                                if (z2) {
                                    Paint paint4 = new Paint(1);
                                    paint4.setXfermode(new PorterDuffXfermode(PorterDuff.Mode.CLEAR));
                                    canvas3.drawCircle(18.2f, 18.2f, 5.7f, paint4);
                                    Paint paint5 = new Paint(1);
                                    paint5.setColor(-16777216);
                                    canvas3.drawCircle(18.2f, 18.2f, 4.4f, paint5);
                                    paint4.setStyle(style);
                                    paint4.setStrokeWidth(1.4f);
                                    paint4.setStrokeCap(cap);
                                    canvas3.drawLine(16.6f, 16.6f, 19.8f, 19.8f, paint4);
                                    canvas3.drawLine(19.8f, 16.6f, 16.6f, 19.8f, paint4);
                                    this.P8 = createBitmap;
                                } else {
                                    this.Q8 = createBitmap;
                                }
                                bitmap2 = createBitmap;
                            }
                            float M5 = rectF2.left + pl.M(f3);
                            Paint paint6 = this.R8;
                            paint6.setColor(-1);
                            paint6.setAlpha((int) (f * f1));
                            canvas2.drawBitmap(bitmap2, M5 - (bitmap2.getWidth() / 2.0f), f27 - (bitmap2.getHeight() / 2.0f), paint6);
                        }
                    }
                    textPaint.setTextSize(pl.M(15.0f));
                    textPaint.setColor(-1);
                    textPaint.setAlpha((int) (f1 * f));
                    canvas2.drawText(strArr[i], rectF2.left + pl.M(52.0f), strArr2[i] != null ? f27 - pl.M(2.0f) : pl.M(5.0f) + f27, textPaint);
                    if (strArr2[i] != null) {
                        textPaint.setTextSize(pl.M(12.0f));
                        textPaint.setColor(-1493172225);
                        textPaint.setAlpha((int) (166.0f * f1));
                        canvas2.drawText(strArr2[i], rectF2.left + pl.M(52.0f), f27 + pl.M(14.0f), textPaint);
                    }
                    canvas2.restore();
                }
                f24 = f26;
            }
            i3 = i + 1;
            f18 = f;
            f20 = f2;
            f21 = 0.15f;
            z = false;
            i2 = 1;
            f23 = 0.6f;
            f11 = 1.0f;
        }
        canvas2.restore();
        canvas2.restore();
    }

    public final void K0() {
        if (this.X4 != null || this.W4) {
            return;
        }
        this.W4 = true;
        Utilities.e.b(new h59(this, mo2.o(mo2.f(0.4f, N0(), -16777216), 16), (byte) 0));
    }

    public final void L(float f, float f2, float f3, float f4, Canvas canvas, RectF rectF) {
        float min = Math.min(f3, f4);
        float max = Math.max(f3, f4);
        Paint paint = this.b6;
        if (min > 0.002f) {
            paint.setShader(null);
            paint.setColor(g(min, 16777215));
            canvas.drawRect(f, rectF.top, f2, rectF.bottom, paint);
        }
        float f5 = max - min;
        if (f5 > 0.002f) {
            LinearGradient linearGradient = f4 >= f3 ? this.Y5 : this.Z5;
            Matrix matrix = this.a6;
            matrix.setScale(f2 - f, 1.0f);
            matrix.postTranslate(f, 0.0f);
            linearGradient.setLocalMatrix(matrix);
            paint.setShader(linearGradient);
            paint.setColor(-1);
            paint.setAlpha((int) (f5 * 255.0f));
            canvas.drawRect(f, rectF.top, f2, rectF.bottom, paint);
            paint.setShader(null);
        }
    }

    public final float L0(float f) {
        if (!this.A3 || this.s4 <= 0.001f) {
            return 0.0f;
        }
        float f2 = this.r4;
        float[] fArr = dod.b;
        float max = f2 / Math.max(0.3f, fArr[50]);
        if (max > 4.0f || max < -4.0f) {
            return 0.0f;
        }
        return Math.min(pl.O(fArr[42]), (pl.M(3.5f) / 2.0f) / 0.607f) * f * max * ((float) Math.exp((-0.5f) * max * max)) * this.s4;
    }

    public final void M(Canvas canvas, int i, RectF rectF, boolean z) {
        float X0;
        long currentAnimationTimeMillis = AnimationUtils.currentAnimationTimeMillis();
        boolean z2 = this.s9 == i;
        long[] jArr = this.y9;
        if (z2) {
            X0 = X0(i, currentAnimationTimeMillis);
        } else {
            if (jArr[i] == 0) {
                return;
            } else {
                X0 = this.z9[i] * ((float) Math.exp((-(currentAnimationTimeMillis - r10)) / 180.0f));
            }
        }
        if (!z2 && X0 < 0.004f) {
            jArr[i] = 0;
            return;
        }
        float z3 = zzb.z(X0, 2.0f, 3.0f, X0 * X0);
        float min = Math.min(1.0f, (currentAnimationTimeMillis - this.x9[i]) / 320.0f);
        float f = 1.0f - min;
        float v = dq1.v(f, f, f, 1.0f);
        if (!z2 || X0 < 0.996f || min < 1.0f) {
            invalidate();
        }
        float max = Math.max(rectF.left, Math.min(rectF.right, this.v9[i]));
        float max2 = Math.max(rectF.top, Math.min(rectF.bottom, this.w9[i]));
        float max3 = (float) Math.max(Math.hypot(max - rectF.left, max2 - rectF.top), Math.max(Math.hypot(max - rectF.right, max2 - rectF.top), Math.max(Math.hypot(max - rectF.left, max2 - rectF.bottom), Math.hypot(max - rectF.right, max2 - rectF.bottom))));
        int i2 = (16777215 & (z ? 335544320 : 738197503)) | (((int) ((r7 >>> 24) * z3)) << 24);
        Paint paint = this.t9;
        paint.setColor(i2);
        this.u9.rewind();
        if (i == 3 || i == 4 || i == 11) {
            this.u9.addOval(rectF, Path.Direction.CW);
        } else if (i >= 6 || i == 5) {
            float min2 = Math.min(pl.M(20.0f), rectF.height() / 2.0f);
            this.u9.addRoundRect(rectF, min2, min2, Path.Direction.CW);
        } else {
            this.u9.addRect(rectF, Path.Direction.CW);
        }
        canvas.save();
        canvas.clipPath(this.u9);
        canvas.drawCircle(max, max2, Math.max(pl.M(6.0f), max3 * v), paint);
        canvas.restore();
    }

    public final void M0(int i, o59 o59Var, int i2, int i3) {
        int i4 = i * 7;
        byte b = o59Var.a;
        float[] fArr = this.l3;
        if (b == 0 && o59Var.f == H9) {
            fArr[i4] = 0.0f;
            fArr[i4 + 1] = 0.0f;
            fArr[i4 + 2] = 0.0f;
            float f = L9;
            fArr[i4 + 3] = f;
            float f2 = M9;
            fArr[i4 + 4] = f2;
            fArr[i4 + 5] = 1.0f / ((i3 * f2) + (i2 * f));
            fArr[i4 + 6] = 0.5f;
        } else {
            fArr[i4] = 1.0f;
            fArr[i4 + 1] = i2 / 2.0f;
            fArr[i4 + 2] = (l() / 2.0f) + m();
            fArr[i4 + 3] = 0.0f;
            fArr[i4 + 4] = 0.0f;
            fArr[i4 + 5] = 1.0f / (((float) Math.hypot(i2, i3)) * 0.62f);
            fArr[i4 + 6] = 0.55f;
        }
        int i5 = i * 3;
        int i6 = o59Var.b;
        int[] iArr = this.n3;
        iArr[i5] = i6;
        iArr[i5 + 1] = o59Var.g;
        iArr[i5 + 2] = o59Var.c;
    }

    /* JADX WARN: Removed duplicated region for block: B:242:0x0aa8  */
    /* JADX WARN: Removed duplicated region for block: B:246:0x0ab1  */
    /* JADX WARN: Removed duplicated region for block: B:260:0x0b7e  */
    /* JADX WARN: Removed duplicated region for block: B:266:0x0bcb  */
    /* JADX WARN: Removed duplicated region for block: B:269:0x0c00  */
    /* JADX WARN: Removed duplicated region for block: B:272:0x0c48  */
    /* JADX WARN: Removed duplicated region for block: B:274:0x0c4d  */
    /* JADX WARN: Removed duplicated region for block: B:277:0x0c50 A[SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:278:0x0bf8  */
    /* JADX WARN: Removed duplicated region for block: B:293:0x0c56 A[EDGE_INSN: B:293:0x0c56->B:294:0x0c56 BREAK  A[LOOP:2: B:244:0x0aad->B:276:0x0c50], SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:297:0x0c5b A[LOOP:3: B:295:0x0c57->B:297:0x0c5b, LOOP_END] */
    /* JADX WARN: Removed duplicated region for block: B:301:0x0c84  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void N(Canvas canvas, int i, int i2) {
        RectF rectF;
        float f;
        float f2;
        float f3;
        float f4;
        int i3;
        float f5;
        int i4;
        q59 q59Var;
        Canvas canvas2;
        float f6;
        float f7;
        RectF rectF2;
        int i5;
        int i6;
        ArrayList arrayList;
        boolean z;
        float f8;
        float f9;
        boolean z2;
        float f10;
        int i7;
        float[] fArr;
        int i8;
        float f11;
        float f12;
        float v;
        float f13;
        float f14;
        boolean z3;
        float f15;
        float f16;
        ArrayList arrayList2;
        TLRPC.Document document;
        ArrayList<TLRPC.Document> arrayList3;
        float f17;
        long j;
        float f18;
        float f19;
        float f20;
        float T1;
        float f21;
        float f22;
        float z4;
        float f23;
        int i9;
        int i10;
        float l;
        float f24;
        int i11;
        int i12;
        LinearGradient[] linearGradientArr;
        LinearGradient linearGradient;
        float T12;
        float M;
        float min;
        q59 q59Var2 = this;
        float f25 = q59Var2.g1;
        if (f25 > 0.001f) {
            float l2 = Utilities.l(f25);
            float b1 = q59Var2.b1();
            float a1 = q59Var2.a1();
            float f26 = a1 - b1;
            float M2 = pl.M(10.0f);
            float M3 = i - pl.M(10.0f);
            RectF rectF3 = q59Var2.v7;
            rectF3.set(M2, f26, M3, a1);
            float height = (q59Var2.getHeight() - q59Var2.w3) - pl.M(40.0f);
            float M4 = pl.M(10.0f) - pl.M(3.0f);
            float f27 = i;
            float f28 = f27 / 2.0f;
            float max = Math.max(M4, pl.T1(f28 - pl.M(72.0f), rectF3.left, f25));
            float T13 = pl.T1(height - pl.M(20.0f), f26, f25);
            float min2 = Math.min(f27 - M4, pl.T1(f28 + pl.M(72.0f), rectF3.right, f25));
            float T14 = pl.T1(pl.M(20.0f) + height, a1, l2);
            RectF rectF4 = q59Var2.A7;
            rectF4.set(max, T13, min2, T14);
            float min3 = Math.min(rectF4.height() / 2.0f, pl.W1(l2, pl.M(20.0f), pl.M(28.17f)));
            float f29 = 0.5f;
            int i13 = 1;
            q59Var2.B6 = l2 > 0.5f;
            if (l2 >= 0.35f) {
                f = 0.35f;
                if (q59Var2.f6 || q59Var2.h1 <= 0.5f) {
                    f2 = 10.0f;
                    rectF = rectF3;
                } else {
                    q59Var2.f6 = true;
                    f2 = 10.0f;
                    rectF = rectF3;
                    q59Var2.d6 = AnimationUtils.currentAnimationTimeMillis();
                }
            } else {
                rectF = rectF3;
                f = 0.35f;
                f2 = 10.0f;
            }
            if (l2 < 0.05f) {
                q59Var2.f6 = false;
            }
            q59Var2.s6 = l2;
            q59Var2.t6 = true;
            q59Var2.J(canvas, rectF4, min3, 1.0f);
            q59Var2.t6 = false;
            q59Var2.B6 = false;
            o59 o59Var = q59Var2.n;
            int i14 = o59Var != null ? o59Var.h : TLObject.FLAG_30;
            float f30 = f2;
            Paint paint = q59Var2.A1;
            paint.setColor(i14);
            paint.setAlpha((int) (Color.alpha(i14) * l2));
            float[][] fArr2 = dod.a;
            if (l2 > 0.5f) {
                float min4 = Math.min(0.0f, pl.O(fArr2[2][8]));
                RectF rectF5 = q59Var2.W5;
                rectF5.set(rectF4);
                rectF5.inset(min4, min4);
                float f31 = min3 - min4;
                canvas.drawRoundRect(rectF5, f31, f31, paint);
            } else {
                canvas.drawRoundRect(rectF4, min3, min3, paint);
            }
            float l3 = 1.0f - Utilities.l(l2 / f);
            int i15 = 3;
            if (l3 > 0.0f) {
                canvas.save();
                q59Var2.F1.rewind();
                q59Var2.F1.addRoundRect(rectF4, min3, min3, Path.Direction.CW);
                canvas.clipPath(q59Var2.F1);
                float M5 = pl.M(144.0f) / 3.0f;
                int i16 = 0;
                while (i16 < i15) {
                    int i17 = i15;
                    float f32 = min3;
                    float f33 = l3;
                    o0(canvas, q59Var2.g7[i16], ep9.u(i16, f29, M5, f28 - pl.M(72.0f)), pl.T1(height, height - pl.M(f30), l2), zzb.f(l2 * 0.15f, i16 == q59Var2.i1 ? 1 : 0, 1.0f, pl.M(i16 == 1 ? 24.5f : 22.0f)), f33);
                    i16++;
                    f29 = 0.5f;
                    l3 = f33;
                    q59Var2 = this;
                    i13 = 1;
                    min3 = f32;
                    i15 = i17;
                    l2 = l2;
                }
                f3 = f29;
                f4 = l2;
                i3 = i15;
                f5 = min3;
                i4 = i13;
                q59Var = q59Var2;
                canvas.restore();
            } else {
                f3 = 0.5f;
                f4 = l2;
                i3 = 3;
                f5 = min3;
                i4 = 1;
                q59Var = q59Var2;
            }
            float f34 = q59Var.z7;
            if (f34 > 0.004f) {
                int i18 = f34 < 0.999f ? i4 : 0;
                if (i18 != 0) {
                    RectF rectF6 = rectF;
                    int i19 = (int) (f34 * 255.0f);
                    canvas2 = canvas;
                    rectF2 = rectF6;
                    canvas2.saveLayerAlpha(rectF6.left, f26, rectF6.right, a1, i19);
                    f6 = f26;
                    f7 = a1;
                } else {
                    canvas2 = canvas;
                    f6 = f26;
                    f7 = a1;
                    rectF2 = rectF;
                }
                canvas2.save();
                q59Var.F1.rewind();
                q59Var.F1.addRoundRect(rectF4, f5, f5, Path.Direction.CW);
                canvas2.clipPath(q59Var.F1);
                int i20 = q59Var.i1 != i4 ? i4 : 0;
                if (i20 != 0) {
                    canvas2.saveLayer(rectF4, null);
                }
                canvas2.save();
                canvas2.translate(0.0f, (1.0f - q59Var.z7) * pl.M(14.0f));
                canvas2.translate(0.0f, -q59Var.k1);
                float M6 = pl.M(4.0f) + f6;
                int i21 = q59Var.i1;
                if (i21 == 0) {
                    float width = (rectF2.width() - pl.M(8.0f)) / 6.0f;
                    float min5 = Math.min(width - pl.M(f30), pl.M(44.0f));
                    int i22 = q59Var.h1 > f3 ? i4 : 0;
                    if (i22 != 0) {
                        float V0 = q59Var.V0();
                        f20 = 1.0f;
                        float f35 = 1.0f - V0;
                        T1 = pl.T1(0.8f, 1.0f, dq1.v(f35, f35, f35, 1.0f));
                        f21 = V0;
                    } else {
                        f20 = 1.0f;
                        T1 = pl.T1(0.96f, 1.0f, q59Var.z7);
                        f21 = 1.0f;
                    }
                    if (i22 != 0 && f21 < f20) {
                        q59Var.invalidate();
                    }
                    canvas2.save();
                    float centerX = rectF2.centerX();
                    float f36 = q59Var.k1;
                    if (i22 != 0) {
                        z4 = f36 + f7;
                        f22 = 0.8f;
                    } else {
                        f22 = 0.8f;
                        z4 = dq1.z(f7, f6, 2.0f, f36 + f6);
                    }
                    canvas2.scale(T1, T1, centerX, z4);
                    int i23 = 0;
                    while (i23 < le0.b.length) {
                        int c = le0.c(i23);
                        float f37 = f3;
                        float u = ep9.u(i23 % 6, f37, width, rectF2.left + pl.M(4.0f));
                        float u2 = ep9.u(i23 / 6, f37, width, M6);
                        float f38 = u2 - q59Var.k1;
                        float f39 = M6;
                        if (f38 > i2 + width || f38 < f6 - width) {
                            f23 = f6;
                            i9 = i18;
                            i10 = i20;
                        } else {
                            float max2 = Math.max(0.0f, Math.min(f30, (f38 - f6) / width));
                            if (i22 != 0) {
                                l = Utilities.l(((f21 * 420.0f) - (max2 * 12.0f)) / 300.0f);
                                f24 = 0.82f;
                            } else {
                                l = Utilities.l((q59Var.z7 - (max2 * 0.02f)) / f22);
                                f24 = 0.85f;
                            }
                            float f40 = 1.0f - l;
                            float j1 = (((1.0f - ((f40 * f40) * f40)) * (1.0f - f24)) + f24) * q59Var.j1(i23);
                            if (j1 != 1.0f) {
                                canvas2.save();
                                canvas2.scale(j1, j1, u, u2);
                            }
                            float f41 = min5 / 2.0f;
                            float f42 = f6;
                            if (c == H9) {
                                i11 = -12602881;
                            } else {
                                k();
                                i11 = D9[c];
                            }
                            int i24 = i11;
                            if (c == H9) {
                                i12 = -15308082;
                            } else {
                                k();
                                i12 = E9[c];
                            }
                            int i25 = i12;
                            o59 o59Var2 = q59Var.n;
                            if (o59Var2 != null && o59Var2.a == 0) {
                                int i26 = o59Var2.f;
                            }
                            float f43 = i23 == q59Var.v8 ? q59Var.x8 : i23 == q59Var.w8 ? q59Var.y8 : 0.0f;
                            paint.setColor(-1);
                            LinearGradient[] linearGradientArr2 = q59Var.s8;
                            float f44 = f43;
                            int length = linearGradientArr2.length;
                            int[] iArr = le0.b;
                            if (length != iArr.length) {
                                LinearGradient[] linearGradientArr3 = new LinearGradient[iArr.length];
                                q59Var.s8 = linearGradientArr3;
                                q59Var.t8 = new int[iArr.length];
                                linearGradientArr = linearGradientArr3;
                            } else {
                                linearGradientArr = linearGradientArr2;
                            }
                            LinearGradient linearGradient2 = linearGradientArr[i23];
                            if (linearGradient2 == null || q59Var.t8[i23] != (i24 * 31) + i25) {
                                LinearGradient linearGradient3 = new LinearGradient(0.0f, 0.0f, 1.0f, 1.0f, i24, i25, Shader.TileMode.CLAMP);
                                linearGradientArr[i23] = linearGradient3;
                                q59Var.t8[i23] = (i24 * 31) + i25;
                                linearGradient = linearGradient3;
                            } else {
                                linearGradient = linearGradient2;
                            }
                            float f45 = f41 * 2.0f;
                            Matrix matrix = q59Var.e7;
                            matrix.setScale(f45, f45);
                            float f46 = u - f41;
                            i9 = i18;
                            float f47 = u2 - f41;
                            matrix.postTranslate(f46, f47);
                            linearGradient.setLocalMatrix(matrix);
                            paint.setShader(linearGradient);
                            canvas2.drawCircle(u, u2, f41, paint);
                            paint.setShader(null);
                            float max3 = Math.max(0.0f, -pl.O(fArr2[i3][8])) + 1.0f;
                            float f48 = (u2 + f41) - max3;
                            RectF rectF7 = q59Var.d7;
                            rectF7.set(f46 + max3, f47 + max3, (u + f41) - max3, f48);
                            i10 = i20;
                            float f49 = f44;
                            f23 = f42;
                            float f50 = f22;
                            q59Var.u8.a(f41 - max3, 1.0f, 3, canvas, rectF7);
                            canvas2 = canvas;
                            if (f49 > 0.01f) {
                                boolean z5 = i23 == q59Var.v8;
                                float M7 = (f41 - pl.M(4.0f)) - pl.M(1.0f);
                                if (z5) {
                                    T12 = pl.T1(f50, 1.0f, f49) * M7;
                                    M = pl.M(2.0f);
                                    min = f49;
                                } else {
                                    T12 = pl.T1(f41 - pl.O(1.0f), M7, f49);
                                    M = pl.M(2.0f) * f49;
                                    min = Math.min(1.0f, f49 * 3.0f);
                                }
                                double h = mo2.h(i24);
                                Paint paint2 = q59Var.B1;
                                if (h > 0.62d) {
                                    paint2.setColor(a(min, 939524096));
                                    float O = pl.O(1.2f);
                                    if (z5) {
                                        f49 = 1.0f;
                                    }
                                    paint2.setStrokeWidth((O * f49) + M);
                                    canvas2.drawCircle(u, u2, T12, paint2);
                                }
                                paint2.setColor(a(min, -1));
                                paint2.setStrokeWidth(M);
                                canvas2.drawCircle(u, u2, T12, paint2);
                            }
                            if (j1 != 1.0f) {
                                canvas2.restore();
                                q59Var.invalidate();
                            }
                        }
                        i23++;
                        i20 = i10;
                        M6 = f39;
                        i18 = i9;
                        f6 = f23;
                        f3 = 0.5f;
                        f22 = 0.8f;
                        f30 = 10.0f;
                    }
                    i5 = i18;
                    i6 = i20;
                    canvas2.restore();
                } else {
                    float f51 = f6;
                    i5 = i18;
                    i6 = i20;
                    float f52 = 1.2f;
                    if (i21 != i4) {
                        boolean z6 = q59Var.h1 > 0.5f;
                        float V02 = z6 ? q59Var.V0() : 1.0f;
                        boolean z7 = z6 && V02 < 1.0f;
                        if (z7) {
                            float f53 = 1.0f - V02;
                            float T15 = pl.T1(0.75f, 1.0f, dq1.v(f53, f53, f53, 1.0f));
                            canvas2.save();
                            canvas2.scale(T15, T15, rectF2.centerX(), q59Var.k1 + f7);
                            q59Var.invalidate();
                        }
                        boolean h0 = q59Var.h0();
                        ArrayList arrayList4 = q59Var.w1;
                        if (h0) {
                            float centerX2 = rectF2.centerX();
                            float M8 = pl.M(99.0f);
                            Typeface o = pl.o();
                            f10 = 250.0f;
                            TextPaint textPaint = q59Var.b8;
                            textPaint.setTypeface(o);
                            textPaint.setTextSize(pl.M(16.0f));
                            Paint.FontMetrics fontMetrics = textPaint.getFontMetrics();
                            int width2 = (int) (rectF2.width() - pl.M(32.0f));
                            f8 = f7;
                            f9 = V02;
                            boolean z8 = q59Var.x1 > 0;
                            boolean z9 = !z8;
                            StaticLayout staticLayout = q59Var.g8;
                            boolean z10 = z8;
                            TextPaint textPaint2 = q59Var.c8;
                            if (staticLayout == null || q59Var.h8 != width2 || q59Var.i8 != z9) {
                                q59Var.h8 = width2;
                                q59Var.i8 = z9;
                                textPaint2.setTextSize(pl.M(14.0f));
                                Paint.FontMetrics fontMetrics2 = textPaint2.getFontMetrics();
                                q59Var.g8 = new StaticLayout(qf6.M0(!z10 ? 2131746215 : 2131746207, null), textPaint2, width2, Layout.Alignment.ALIGN_CENTER, 1.0f, pl.M(18.5f) - (fontMetrics2.descent - fontMetrics2.ascent), false);
                            }
                            float z11 = dq1.z(pl.M(300.0f), ((((fontMetrics.descent - fontMetrics.ascent) + (pl.M(22.0f) + M8)) + pl.M(7.0f)) + q59Var.g8.getHeight()) + (q59Var.x1 > 0 ? pl.M(20.0f) + pl.M(36.0f) : 0), 2.0f, f51) - pl.M(8.0f);
                            TLRPC.Document document2 = q59Var.q8;
                            int i27 = q59Var.b;
                            if (document2 != null) {
                                arrayList2 = arrayList4;
                                document = document2;
                            } else {
                                if (q59Var.p8 == null) {
                                    TLRPC.TL_inputStickerSetShortName tL_inputStickerSetShortName = new TLRPC.TL_inputStickerSetShortName();
                                    q59Var.p8 = tL_inputStickerSetShortName;
                                    arrayList2 = arrayList4;
                                    tL_inputStickerSetShortName.short_name = "Redo_edc21keMa";
                                } else {
                                    arrayList2 = arrayList4;
                                }
                                if (q59Var.o8) {
                                    document = null;
                                } else {
                                    q59Var.o8 = true;
                                    TLRPC.TL_messages_stickerSet m0 = iw6.d0(i27).m0(q59Var.p8, null, false, false, new lm7(q59Var, (byte) 23));
                                    if (m0 != null && (arrayList3 = m0.documents) != null && !arrayList3.isEmpty()) {
                                        q59Var.q8 = m0.documents.get(0);
                                    }
                                    document = q59Var.q8;
                                }
                            }
                            if (document != null) {
                                em emVar = q59Var.l8;
                                f51 = f51;
                                z2 = z7;
                                if (emVar != null) {
                                    if (q59Var.n8 != document.id) {
                                        emVar.o(q59Var);
                                    }
                                }
                                em l4 = em.l(i27, 14, document);
                                q59Var.l8 = l4;
                                l4.b(q59Var);
                                q59Var.n8 = document.id;
                                q59Var.r8 = 0L;
                            } else {
                                f51 = f51;
                                z2 = z7;
                            }
                            em emVar2 = q59Var.l8;
                            vl vlVar = emVar2 != null ? emVar2.k : null;
                            long currentAnimationTimeMillis = AnimationUtils.currentAnimationTimeMillis();
                            if (vlVar == null || !vlVar.B()) {
                                f17 = z11;
                                j = 0;
                            } else {
                                f17 = z11;
                                j = 0;
                                if (q59Var.r8 == 0) {
                                    q59Var.r8 = currentAnimationTimeMillis;
                                }
                            }
                            float min6 = q59Var.r8 == j ? 0.0f : Math.min(1.0f, (currentAnimationTimeMillis - r4) / 250.0f);
                            float z12 = zzb.z(min6, 2.0f, 3.0f, min6 * min6);
                            float l5 = q59Var.h1 > 0.5f ? Utilities.l(q59Var.V0() / 0.7f) : 1.0f;
                            float f54 = 1.0f - l5;
                            float v2 = dq1.v(f54, f54, f54, 1.0f);
                            float T16 = pl.T1(0.95f, 1.0f, v2);
                            if (l5 < 1.0f) {
                                q59Var.invalidate();
                            }
                            canvas2.save();
                            canvas2.translate(0.0f, (1.0f - v2) * pl.M(6.0f));
                            float f55 = M8 / 2.0f;
                            canvas2.scale(T16, T16, centerX2, (f17 - pl.M(2.0f)) + f55);
                            l79 l79Var = q59Var.m8;
                            if (z12 < 1.0f) {
                                if (l79Var == null) {
                                    int i28 = (int) M8;
                                    l79 l79Var2 = new l79(R.raw.qr_resistance_dog, i28, i28, true, null);
                                    q59Var.m8 = l79Var2;
                                    l79Var2.G(1);
                                    q59Var.m8.F(true);
                                    q59Var.m8.N(q59Var);
                                    q59Var.m8.setCallback(q59Var);
                                    q59Var.m8.start();
                                }
                                if (q59Var.m8.q()) {
                                    f18 = M8;
                                    f19 = f17;
                                    q59Var.m8.setBounds((int) (centerX2 - f55), (int) (f17 - pl.M(2.0f)), (int) (centerX2 + f55), (int) ((f19 - pl.M(2.0f)) + f18));
                                    q59Var.m8.setAlpha((int) ((1.0f - z12) * f4 * 255.0f));
                                    q59Var.m8.draw(canvas2);
                                } else {
                                    f18 = M8;
                                    f19 = f17;
                                }
                                q59Var.invalidate();
                            } else {
                                f18 = M8;
                                f19 = f17;
                                if (l79Var != null) {
                                    l79Var.y(false);
                                    q59Var.m8 = null;
                                }
                            }
                            em emVar3 = q59Var.l8;
                            if (emVar3 != null && z12 > 0.0f) {
                                emVar3.setBounds((int) (centerX2 - f55), (int) (f19 - pl.M(2.0f)), (int) (f55 + centerX2), (int) ((f19 - pl.M(2.0f)) + f18));
                                q59Var.l8.setAlpha((int) (f4 * 255.0f * z12));
                                q59Var.l8.draw(canvas2);
                            }
                            canvas2.restore();
                            textPaint.setColor(-1);
                            int i29 = (int) (f4 * 255.0f);
                            textPaint.setAlpha(i29);
                            Paint.FontMetrics fontMetrics3 = textPaint.getFontMetrics();
                            float M10 = ((f19 + f18) + pl.M(18.0f)) - fontMetrics3.ascent;
                            String str = q59Var.j8;
                            canvas2.drawText(str, centerX2 - (textPaint.measureText(str) / 2.0f), M10, textPaint);
                            textPaint2.setColor(-1);
                            textPaint2.setAlpha((int) (191.0f * f4));
                            float M11 = M10 + fontMetrics3.descent + pl.M(7.0f);
                            canvas2.save();
                            canvas2.translate(centerX2 - (q59Var.g8.getWidth() / 2.0f), M11);
                            q59Var.g8.draw(canvas2);
                            canvas2.restore();
                            long j2 = q59Var.x1;
                            RectF rectF8 = q59Var.a8;
                            if (j2 > 0) {
                                float height2 = M11 + q59Var.g8.getHeight() + pl.M(20.0f);
                                Typeface o2 = pl.o();
                                TextPaint textPaint3 = q59Var.d8;
                                textPaint3.setTypeface(o2);
                                textPaint3.setTextSize(pl.M(14.0f));
                                String str2 = q59Var.k8;
                                float measureText = textPaint3.measureText(str2) + (pl.M(19.0f) << 1);
                                float M12 = pl.M(36.0f);
                                float f56 = measureText / 2.0f;
                                rectF8.set(centerX2 - f56, height2, f56 + centerX2, height2 + M12);
                                arrayList = arrayList2;
                                int saveLayer = canvas2.saveLayer(rectF8.left - 1.0f, rectF8.top - 1.0f, rectF8.right + 1.0f, rectF8.bottom + 1.0f, null);
                                paint.setColor(-1);
                                paint.setAlpha(i29);
                                float f57 = M12 / 2.0f;
                                canvas2.drawRoundRect(rectF8, f57, f57, paint);
                                q59Var.M(canvas2, 10, rectF8, true);
                                Typeface o3 = pl.o();
                                TextPaint textPaint4 = q59Var.f8;
                                textPaint4.setTypeface(o3);
                                textPaint4.setTextSize(pl.M(14.0f));
                                Paint.FontMetrics fontMetrics4 = textPaint4.getFontMetrics();
                                z = z6;
                                canvas2.drawText(str2, centerX2 - (textPaint4.measureText(str2) / 2.0f), zt2.B(fontMetrics4.ascent, fontMetrics4.descent, 2.0f, rectF8.centerY()), textPaint4);
                                canvas2.restoreToCount(saveLayer);
                                if (q59Var.e8 == null) {
                                    TextPaint textPaint5 = new TextPaint(1);
                                    q59Var.e8 = textPaint5;
                                    textPaint5.setXfermode(new PorterDuffXfermode(PorterDuff.Mode.MULTIPLY));
                                }
                                q59Var.e8.setTypeface(pl.o());
                                q59Var.e8.setTextSize(pl.M(14.0f));
                                o59 o59Var3 = q59Var.n;
                                q59Var.e8.setColor(D0(0.9f, 1.4f, 0.1f, o59Var3 != null ? mo2.f(0.5f, o59Var3.b, o59Var3.c) : -8355712));
                                q59Var.e8.setAlpha(i29);
                                canvas2.drawText(str2, centerX2 - (q59Var.e8.measureText(str2) / 2.0f), zt2.B(fontMetrics4.ascent, fontMetrics4.descent, 2.0f, rectF8.centerY()), q59Var.e8);
                            } else {
                                z = z6;
                                arrayList = arrayList2;
                                rectF8.setEmpty();
                            }
                        } else {
                            arrayList = arrayList4;
                            z = z6;
                            f8 = f7;
                            f9 = V02;
                            z2 = z7;
                            f10 = 250.0f;
                            if (arrayList.isEmpty()) {
                                TextPaint textPaint6 = q59Var.D1;
                                textPaint6.setColor(-1275068417);
                                textPaint6.setTextSize(pl.M(14.0f));
                                String M0 = qf6.M0(!q59Var.y1 ? 2131746209 : q59Var.x1 < 0 ? 2131746215 : 2131746208, null);
                                canvas2.drawText(M0, (f27 - textPaint6.measureText(M0)) / 2.0f, M6 + pl.M(40.0f), textPaint6);
                            }
                        }
                        int f0 = q59Var.f0();
                        int size = arrayList.size();
                        float width3 = (rectF2.width() - pl.M(8.0f)) / 3.0f;
                        float f58 = f0;
                        float width4 = (rectF2.width() - pl.M(8.0f)) / f58;
                        float f59 = M6 + 0.0f;
                        q59Var.r6 = false;
                        q59Var.j6 = 0;
                        int max4 = (int) Math.max(0.0d, Math.floor(((f51 + q59Var.k1) - f59) / width3));
                        q59Var.h6 = max4;
                        int max5 = (int) Math.max(max4, Math.floor(((f8 + q59Var.k1) - f59) / width3));
                        q59Var.i6 = max5;
                        int i30 = (max5 - q59Var.h6) + 1;
                        boolean z13 = q59Var.h1 < 0.5f;
                        q59Var.g6 = z13;
                        if (z13) {
                            q59Var.l6 = AnimationUtils.currentAnimationTimeMillis() - q59Var.e6;
                            q59Var.k6 = Math.min(25.0f, 60.0f / Math.max(1, r1));
                            q59Var.m6 = 0.6f;
                            q59Var.n6 = pl.M(4.0f);
                        } else {
                            float currentAnimationTimeMillis2 = !q59Var.f6 ? 0.0f : AnimationUtils.currentAnimationTimeMillis() - q59Var.d6;
                            q59Var.l6 = currentAnimationTimeMillis2;
                            if (currentAnimationTimeMillis2 > 470.0f) {
                                q59Var.l6 = -1.0f;
                                if (z) {
                                    q59Var.l6 = -1.0f;
                                }
                                i7 = 0;
                                while (true) {
                                    fArr = q59Var.o6;
                                    if (i7 < size) {
                                        break;
                                    }
                                    float f60 = i7 % f0;
                                    float M13 = (width4 * f60) + rectF2.left + pl.M(4.0f);
                                    float f61 = ((i7 / f0) * width3) + f59;
                                    float f62 = q59Var.k1;
                                    if (f61 - f62 <= f8) {
                                        float f63 = f61 + width3;
                                        if (f63 - f62 >= f51) {
                                            q59Var.q6 = 1.0f;
                                            if (q59Var.l6 < 0.0f) {
                                                f11 = M13;
                                                f14 = 1.0f;
                                            } else {
                                                if (q59Var.g6) {
                                                    float l6 = Utilities.l((q59Var.l6 - ((f60 * 3.0f) + (Math.max(0, r1 - q59Var.h6) * q59Var.k6))) / 90.0f);
                                                    f11 = M13;
                                                    f14 = 1.0f;
                                                    q59Var.q6 = pl.T1(1.0f, q59Var.m6, l6 * l6);
                                                    if (l6 >= 0.7f) {
                                                        f13 = en4.w(l6, 0.7f, 0.3f, 1.0f);
                                                        f12 = 1.0f;
                                                    }
                                                } else {
                                                    f11 = M13;
                                                    float l7 = Utilities.l((q59Var.l6 - ((f60 * 4.0f) + (Math.max(0, q59Var.i6 - r1) * q59Var.k6))) / 220.0f);
                                                    float f64 = q59Var.m6;
                                                    if (q59Var.r6) {
                                                        v = S(l7, f52);
                                                        f12 = 1.0f;
                                                    } else {
                                                        f12 = 1.0f;
                                                        float f65 = 1.0f - l7;
                                                        v = dq1.v(f65, f65, f65, 1.0f);
                                                    }
                                                    q59Var.q6 = pl.T1(f64, f12, v);
                                                    float l8 = f12 - Utilities.l(l7 / f);
                                                    f13 = f12 - (l8 * l8);
                                                }
                                                z3 = f13 >= f12 || q59Var.q6 != f12;
                                                if (z3) {
                                                    canvas2.save();
                                                    float f66 = f12;
                                                    float f67 = f13;
                                                    canvas2.translate(0.0f, Utilities.l((f66 - q59Var.q6) / (f66 - q59Var.m6)) * q59Var.n6);
                                                    float f68 = q59Var.q6;
                                                    canvas2.scale(f68, f68, (width4 / 2.0f) + f11, (width3 / 2.0f) + f61);
                                                    if (f13 < f12) {
                                                        float f69 = f11 + width4;
                                                        int i31 = q59Var.j6;
                                                        if (i31 < 64) {
                                                            q59Var.j6 = i31 + 1;
                                                            int i32 = i31 * 5;
                                                            fArr[i32] = f11;
                                                            fArr[i32 + 1] = f61;
                                                            fArr[i32 + 2] = f69;
                                                            fArr[i32 + 3] = f63;
                                                            fArr[i32 + 4] = f67;
                                                        }
                                                    }
                                                }
                                                if (z2) {
                                                    f15 = 1.0f;
                                                    f16 = 1.0f;
                                                } else {
                                                    f15 = 1.0f;
                                                    float l9 = 1.0f - Utilities.l(((f9 * 420.0f) - (Math.max(0.0f, Math.min(10.0f, ((f61 - q59Var.k1) - f51) / width3)) * 12.0f)) / 300.0f);
                                                    f16 = ((1.0f - ((l9 * l9) * l9)) * 0.18f) + 0.82f;
                                                }
                                                if (f16 != f15) {
                                                    canvas2.save();
                                                    canvas2.scale(f16, f16, (width4 / 2.0f) + f11, (width3 / 2.0f) + f61);
                                                }
                                                ArrayList arrayList5 = arrayList;
                                                byte b = q59Var.G.a;
                                                arrayList = arrayList5;
                                                q59 q59Var3 = q59Var;
                                                f52 = 1.2f;
                                                q59Var3.I(canvas, i7, (TL_stars.TL_starGiftUnique) arrayList5.get(i7), f11 + pl.M(4.0f), f61 + pl.M(4.0f), width4 - pl.M(8.0f), width3 - pl.M(8.0f));
                                                q59Var = q59Var3;
                                                if (f16 != f15) {
                                                    canvas.restore();
                                                }
                                                if (!z3) {
                                                    canvas.restore();
                                                }
                                            }
                                            f13 = f14;
                                            f12 = f13;
                                            if (f13 >= f12) {
                                            }
                                            if (z3) {
                                            }
                                            if (z2) {
                                            }
                                            if (f16 != f15) {
                                            }
                                            ArrayList arrayList52 = arrayList;
                                            byte b2 = q59Var.G.a;
                                            arrayList = arrayList52;
                                            q59 q59Var32 = q59Var;
                                            f52 = 1.2f;
                                            q59Var32.I(canvas, i7, (TL_stars.TL_starGiftUnique) arrayList52.get(i7), f11 + pl.M(4.0f), f61 + pl.M(4.0f), width4 - pl.M(8.0f), width3 - pl.M(8.0f));
                                            q59Var = q59Var32;
                                            if (f16 != f15) {
                                            }
                                            if (!z3) {
                                            }
                                        }
                                    }
                                    i7++;
                                    canvas2 = canvas;
                                }
                                for (i8 = 0; i8 < q59Var.j6; i8++) {
                                    int i33 = i8 * 5;
                                    int i34 = (int) (fArr[i33 + 4] * 255.0f);
                                    Paint paint3 = q59Var.p6;
                                    paint3.setAlpha(i34);
                                    canvas.drawRect(fArr[i33], fArr[i33 + 1], fArr[i33 + 2], fArr[i33 + 3], paint3);
                                }
                                q59Var.j6 = 0;
                                if (z2) {
                                    canvas.restore();
                                }
                            } else {
                                q59Var.k6 = Math.min(45.0f, (f10 - (f58 * 4.0f)) / Math.max(1, i30));
                                q59Var.m6 = 0.7f;
                                q59Var.n6 = pl.M(7.0f);
                            }
                        }
                        q59Var.invalidate();
                        if (z) {
                        }
                        i7 = 0;
                        while (true) {
                            fArr = q59Var.o6;
                            if (i7 < size) {
                            }
                            i7++;
                            canvas2 = canvas;
                        }
                        while (i8 < q59Var.j6) {
                        }
                        q59Var.j6 = 0;
                        if (z2) {
                        }
                    }
                }
                canvas.restore();
                if (i6 != 0) {
                    float M14 = pl.M(12.0f);
                    Matrix matrix2 = q59Var.D7;
                    matrix2.setScale(1.0f, M14);
                    matrix2.postTranslate(0.0f, rectF4.top);
                    LinearGradient linearGradient4 = q59Var.B7;
                    linearGradient4.setLocalMatrix(matrix2);
                    float f70 = rectF4.left;
                    float f71 = rectF4.top;
                    canvas.drawRect(f70, f71, rectF4.right, f71 + M14, q59Var.C7);
                    matrix2.setScale(1.0f, -M14);
                    matrix2.postTranslate(0.0f, rectF4.bottom);
                    linearGradient4.setLocalMatrix(matrix2);
                    float f72 = rectF4.left;
                    float f73 = rectF4.bottom;
                    canvas.drawRect(f72, f73 - M14, rectF4.right, f73, q59Var.C7);
                    canvas.restore();
                }
                canvas.restore();
                if (i5 != 0) {
                    canvas.restore();
                }
            }
        }
    }

    public final int N0() {
        o59 o59Var = this.n;
        if (o59Var == null) {
            return -16777216;
        }
        if (this.s >= 1.0f || this.r == null) {
            return o59Var.e;
        }
        float l = (l() / 2.0f) + m();
        float l2 = Utilities.l(((((((float) Math.hypot(Math.max(this.x, getWidth() - this.x), Math.max(this.y, getHeight() - this.y))) + pl.M(60.0f)) * x1(this.s)) - ((float) Math.hypot((getWidth() / 2.0f) - this.x, l - this.y))) + pl.M(80.0f)) / pl.M(160.0f));
        int i = this.r.e;
        int i2 = this.n.e;
        float z = zzb.z(l2, 2.0f, 3.0f, l2 * l2);
        double[] dArr = this.s3;
        mo2.j(i, dArr);
        double[] dArr2 = this.t3;
        mo2.j(i2, dArr2);
        double d = z;
        double[] dArr3 = this.u3;
        if (dArr3.length != 3) {
            pf6.i("outResult must have a length of 3.");
            return 0;
        }
        double d2 = 1.0d - d;
        double d3 = (dArr2[0] * d) + (dArr[0] * d2);
        dArr3[0] = d3;
        double d4 = (dArr2[1] * d) + (dArr[1] * d2);
        dArr3[1] = d4;
        double d5 = (dArr2[2] * d) + (dArr[2] * d2);
        dArr3[2] = d5;
        return mo2.b(d3, d4, d5);
    }

    public final void O(float f, float f2, float f3, int i, Canvas canvas, boolean z) {
        PorterDuffColorFilter m1 = m1(i);
        r59 r59Var = this.V1;
        r59Var.setColorFilter(m1);
        r59Var.setAlpha(es7.d4);
        float f4 = f3 / 2.0f;
        float f5 = f2 - f4;
        float f6 = f + f3;
        float f7 = f2 + f4;
        r59Var.setBounds((int) f, (int) f5, (int) f6, (int) f7);
        if (!z) {
            r59Var.draw(canvas);
            return;
        }
        float f8 = f3 * 0.095f;
        float f9 = (0.28f * f3) + f;
        float f10 = f2 - (0.21f * f3);
        float f11 = (0.74f * f3) + f;
        float f12 = (0.25f * f3) + f2;
        RectF rectF = this.W5;
        rectF.set(f - pl.M(2.0f), f5 - pl.M(2.0f), f6 + pl.M(2.0f), f7 + pl.M(2.0f));
        canvas.saveLayer(rectF, null);
        r59Var.draw(canvas);
        Paint paint = this.a2;
        paint.setStrokeWidth((0.065f * f3 * 2.0f) + f8);
        canvas.drawLine(f9, f10, f11, f12, paint);
        canvas.restore();
        Paint paint2 = this.B1;
        paint2.setColor(i);
        paint2.setStrokeWidth(f8);
        paint2.setStrokeCap(Paint.Cap.ROUND);
        canvas.drawLine(f9, f10, f11, f12, paint2);
        paint2.setStrokeCap(Paint.Cap.BUTT);
    }

    public final void O0() {
        this.Z1.y(false);
        Bitmap bitmap = this.T2;
        if (bitmap != null) {
            bitmap.recycle();
            this.T2 = null;
        }
        l79 l79Var = this.b9;
        if (l79Var != null) {
            l79Var.y(false);
            this.b9 = null;
        }
        l79 l79Var2 = this.m8;
        if (l79Var2 != null) {
            l79Var2.y(false);
            this.m8 = null;
        }
        em emVar = this.l8;
        if (emVar != null) {
            emVar.o(this);
            this.l8 = null;
            this.n8 = 0L;
        }
        P0(this.G);
        P0(this.H);
        removeCallbacks(this.q9);
        t2b t2bVar = this.k2;
        if (t2bVar != null) {
            t2bVar.f();
        }
        VelocityTracker velocityTracker = this.l0;
        if (velocityTracker != null) {
            velocityTracker.recycle();
            this.l0 = null;
        }
        VelocityTracker velocityTracker2 = this.n9;
        if (velocityTracker2 != null) {
            velocityTracker2.recycle();
            this.n9 = null;
        }
        HashMap hashMap = this.K7;
        Iterator it = hashMap.values().iterator();
        while (it.hasNext()) {
            ((em) it.next()).o(this);
        }
        for (Drawable drawable : this.K.values()) {
            if (drawable instanceof em) {
                ((em) drawable).o(this);
            }
        }
        hashMap.clear();
        HashMap hashMap2 = this.L7;
        Iterator it2 = hashMap2.values().iterator();
        while (it2.hasNext()) {
            cm cmVar = ((p59) it2.next()).a;
            if (cmVar != null) {
                cmVar.b();
            }
        }
        hashMap2.clear();
    }

    public final void P(float f, float f2, float f3, float f4, Canvas canvas) {
        if (this.q1 == null || f4 <= 0.004f) {
            return;
        }
        float M = pl.M(15.0f);
        TextPaint textPaint = this.A2;
        textPaint.setTextSize(M);
        textPaint.setColor(-1);
        textPaint.setAlpha((int) (f4 * 255.0f));
        canvas.drawText(this.q1, ((f + f3) - pl.M(16.0f)) - textPaint.measureText(this.q1), f2 + pl.M(5.0f), textPaint);
        textPaint.setAlpha(es7.d4);
    }

    public final void P0(n59 n59Var) {
        if (n59Var != null) {
            em emVar = n59Var.c;
            if (emVar != null) {
                emVar.o(this);
            }
            em emVar2 = n59Var.d;
            if (emVar2 != null && !this.K7.containsValue(emVar2)) {
                n59Var.d.o(this);
            }
            n59Var.G = true;
            n49 n49Var = n59Var.F;
            if (n49Var != null) {
                n49Var.e = true;
                es7.f(n49Var.a).n(n49Var, es7.Y1);
                n59Var.F = null;
            }
        }
    }

    public final void Q(float f, float f2, float f3, Canvas canvas, boolean z) {
        Canvas canvas2;
        Canvas canvas3;
        float f4;
        float f5;
        if (this.X8 != 0) {
            if (z) {
                float M = f2 - pl.M(10.0f);
                Paint.Style style = Paint.Style.STROKE;
                Paint paint = this.S8;
                paint.setStyle(style);
                paint.setStrokeCap(Paint.Cap.ROUND);
                paint.setStrokeWidth(pl.M(2.0f));
                paint.setColor(-1);
                paint.setAlpha(es7.d4);
                float M2 = ((pl.M(26.0f) + f) - pl.M(10.0f)) + pl.M(10.0f);
                float M3 = M + pl.M(11.0f);
                float M4 = pl.M(7.25f);
                float f6 = 1.0f;
                if (f3 >= 0.0f) {
                    float l = 1.0f - Utilities.l(f3 / 0.42f);
                    float v = dq1.v(l, l, l, 1.0f);
                    if (f3 < 0.6f) {
                        float f7 = 1.0f - (f3 / 0.6f);
                        f5 = (1.0f - ((f7 * f7) * f7)) * 364.0f;
                    } else {
                        float l2 = Utilities.l((f3 - 0.6f) / 0.12f);
                        f5 = 364.0f - ((3.0f - (l2 * 2.0f)) * ((4.0f * l2) * l2));
                    }
                    f4 = f5;
                    f6 = v;
                } else {
                    f4 = 0.0f;
                }
                float f8 = M3 - M4;
                RectF rectF = this.T8;
                rectF.set(M2 - M4, f8, M2 + M4, M4 + M3);
                canvas.drawArc(rectF, -82.0f, f6 * 344.0f, false, paint);
                canvas.drawLine(M2, f8, M2, M + pl.M(2.2f), paint);
                double radians = Math.toRadians(f4 - 90.0f);
                canvas3 = canvas;
                canvas3.drawLine(M2, M3, dq1.f(3.8f, (float) Math.cos(radians), M2), dq1.f(3.8f, (float) Math.sin(radians), M3), paint);
                paint.setStyle(Paint.Style.FILL);
                canvas3.drawCircle(M2, M3, pl.O(1.2f), paint);
            } else {
                canvas3 = canvas;
                if (n()) {
                    l79 o1 = o1();
                    int M5 = pl.M(28.0f);
                    float f9 = M5 / 2.0f;
                    int i = (int) (f2 - f9);
                    o1.setBounds((int) ((pl.M(26.0f) + f) - f9), i, ((int) ((pl.M(26.0f) + f) - f9)) + M5, M5 + i);
                    o1.draw(canvas3);
                } else {
                    int i2 = this.X8;
                    if (i2 == R.drawable.msg_download) {
                        l79 p1 = p1();
                        int M6 = pl.M(28.0f);
                        float f10 = M6 / 2.0f;
                        int i3 = (int) (f2 - f10);
                        p1.setBounds((int) ((pl.M(26.0f) + f) - f10), i3, ((int) ((pl.M(26.0f) + f) - f10)) + M6, M6 + i3);
                        p1.draw(canvas3);
                    } else {
                        o0(canvas3, i2 == R.drawable.msg_retry ? this.T1 : i2 == R.drawable.msg_copy ? this.L1 : this.U1, f + pl.M(26.0f), f2, pl.M(20.0f), 1.0f);
                        canvas2 = canvas3;
                    }
                }
            }
            canvas2 = canvas3;
        } else {
            canvas2 = canvas;
            l79 q1 = q1();
            int M7 = pl.M(27.0f);
            float f11 = M7 / 2.0f;
            int i4 = (int) (f2 - f11);
            q1.setBounds((int) ((pl.M(26.0f) + f) - f11), i4, ((int) ((pl.M(26.0f) + f) - f11)) + M7, M7 + i4);
            q1.draw(canvas2);
        }
        TextPaint textPaint = this.D1;
        textPaint.setColor(-1);
        float f12 = this.t1;
        if (f12 <= 0.0f) {
            f12 = pl.M(15.0f);
        }
        textPaint.setTextSize(f12);
        String str = this.V8;
        float M8 = f + pl.M(48.0f);
        float M10 = pl.M(5.0f) + f2;
        int indexOf = str.indexOf(10);
        if (indexOf >= 0) {
            canvas.drawText(str, 0, indexOf, M8, M10 - pl.M(9.0f), (Paint) textPaint);
            canvas.drawText(str, indexOf + 1, str.length(), M8, M10 + pl.M(9.0f), (Paint) textPaint);
            return;
        }
        Canvas canvas4 = canvas2;
        if (!s0(str)) {
            canvas4.drawText(str, M8, M10, textPaint);
            return;
        }
        float textSize = textPaint.getTextSize();
        TextPaint textPaint2 = this.A2;
        textPaint2.setTextSize(textSize);
        textPaint2.setColor(textPaint.getColor());
        canvas4.drawText(this.x2, M8, M10, textPaint);
        float measureText = textPaint.measureText(this.x2) + M8;
        canvas4.drawText(this.y2, measureText, M10, textPaint2);
        canvas4.drawText(this.z2, textPaint2.measureText(this.y2) + measureText, M10, textPaint);
    }

    public final void Q0() {
        int i = this.s9;
        if (i >= 0) {
            long currentAnimationTimeMillis = AnimationUtils.currentAnimationTimeMillis();
            this.z9[i] = X0(i, currentAnimationTimeMillis);
            this.y9[i] = currentAnimationTimeMillis;
            invalidate();
        }
        this.s9 = -1;
    }

    /* JADX WARN: Code restructure failed: missing block: B:173:0x03e4, code lost:
    
        if (r1.b0 < (r1.e[0] - 1)) goto L197;
     */
    /* JADX WARN: Removed duplicated region for block: B:141:0x0401  */
    /* JADX WARN: Removed duplicated region for block: B:151:0x0468  */
    /* JADX WARN: Removed duplicated region for block: B:184:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:185:0x024c  */
    /* JADX WARN: Removed duplicated region for block: B:186:0x0239  */
    /* JADX WARN: Removed duplicated region for block: B:190:0x021a  */
    /* JADX WARN: Removed duplicated region for block: B:191:0x020d  */
    /* JADX WARN: Removed duplicated region for block: B:192:0x0201  */
    /* JADX WARN: Removed duplicated region for block: B:194:0x01d1  */
    /* JADX WARN: Removed duplicated region for block: B:195:0x01b6  */
    /* JADX WARN: Removed duplicated region for block: B:196:0x0188  */
    /* JADX WARN: Removed duplicated region for block: B:197:0x0180  */
    /* JADX WARN: Removed duplicated region for block: B:54:0x017e  */
    /* JADX WARN: Removed duplicated region for block: B:57:0x0185  */
    /* JADX WARN: Removed duplicated region for block: B:60:0x019d  */
    /* JADX WARN: Removed duplicated region for block: B:63:0x01ce  */
    /* JADX WARN: Removed duplicated region for block: B:71:0x01ff  */
    /* JADX WARN: Removed duplicated region for block: B:73:0x0204  */
    /* JADX WARN: Removed duplicated region for block: B:76:0x0216  */
    /* JADX WARN: Removed duplicated region for block: B:79:0x0232  */
    /* JADX WARN: Removed duplicated region for block: B:81:0x0247  */
    /* JADX WARN: Removed duplicated region for block: B:84:0x0251  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void R(Canvas canvas, int i, long j) {
        float f;
        float f2;
        float f3;
        float f4;
        float f5;
        boolean z;
        float f6;
        float f7;
        float f8;
        float max;
        float f9;
        float f10;
        float height;
        int M;
        float f1;
        float f11;
        float f12;
        float f13;
        boolean z2;
        boolean z3;
        boolean z4;
        l79 l79Var;
        String sb;
        float f14;
        float M2;
        l79 l79Var2;
        float f15;
        String str;
        boolean z5 = this.h9 || (this.n1 != null && j < this.v1);
        long currentAnimationTimeMillis = AnimationUtils.currentAnimationTimeMillis();
        if (!this.h9 && z5 && this.O8 && (str = this.V8) != null && !str.equals(this.n1)) {
            this.O8 = false;
            this.N8 = currentAnimationTimeMillis;
        }
        boolean z6 = this.O8;
        if (z5) {
            if (!z6 && (this.V8 == null || currentAnimationTimeMillis - this.N8 >= 360)) {
                this.O8 = true;
                this.N8 = currentAnimationTimeMillis;
                this.V8 = this.n1;
                int i2 = this.o1;
                this.X8 = i2;
                this.q1 = this.p1;
                this.W8 = false;
                this.Y8 = currentAnimationTimeMillis;
                if (i2 == 0) {
                    l79 q1 = q1();
                    q1.J(0, false, false);
                    q1.start();
                } else if (n()) {
                    l79 o1 = o1();
                    o1.J(0, false, false);
                    o1.start();
                } else if (this.X8 == R.drawable.msg_download) {
                    l79 p1 = p1();
                    p1.J(0, false, false);
                    p1.start();
                }
            }
        } else if (z6) {
            this.O8 = false;
            this.N8 = currentAnimationTimeMillis;
        }
        String str2 = this.V8;
        if (str2 == null) {
            return;
        }
        float f16 = (currentAnimationTimeMillis - this.N8) / 1000.0f;
        if (this.O8) {
            boolean z7 = str2.indexOf(10) >= 0 || r1(this.V8) + ((float) pl.M(66.0f)) >= ((float) (i - pl.M(32.0f)));
            if (f16 >= 0.5f) {
                f4 = 1.0f;
                f15 = 2.0f;
                f = 0.0f;
            } else {
                f15 = 2.0f;
                f = 0.0f;
                f4 = (float) g1(f16, z7 ? 0.75d : 0.6d, 0.42d);
            }
            f2 = f15;
        } else {
            f = 0.0f;
            if (!this.W8) {
                if (f16 >= 0.36f) {
                    this.V8 = null;
                    return;
                }
                float f17 = f16 / 0.36f;
                float f18 = f17;
                int i3 = 0;
                float f19 = 1.0f;
                f2 = 2.0f;
                float f20 = 0.0f;
                while (i3 < 12) {
                    float f21 = (f20 + f19) / 2.0f;
                    float f22 = 1.0f - f21;
                    float f23 = f22 * 3.0f;
                    if (a10.x(f21, f21, f21, (f23 * f21 * f21 * 0.9f) + zzb.B(f23, f22, f21, 0.5f)) < f17) {
                        f20 = f21;
                    } else {
                        f19 = f21;
                    }
                    i3++;
                    f18 = f21;
                }
                f3 = 3.0f;
                f4 = 1.0f - (((f18 * f18) * f18) + (((((1.0f - f18) * 3.0f) * f18) * f18) * 0.5f));
                if (!this.O8 || f4 > f) {
                    invalidate();
                }
                boolean z8 = this.V8.indexOf(10) < 0;
                float M3 = pl.M(!z8 ? 14.0f : 15.0f);
                TextPaint textPaint = this.D1;
                textPaint.setTextSize(M3);
                float r1 = r1(this.V8);
                if (this.q1 == null) {
                    float M4 = pl.M(15.0f);
                    TextPaint textPaint2 = this.A2;
                    textPaint2.setTextSize(M4);
                    f5 = textPaint2.measureText(this.q1) + pl.M(16.0f);
                } else {
                    f5 = f;
                }
                float min = Math.min(i - pl.M(32.0f), pl.M(66.0f) + r1 + f5);
                float M5 = pl.M(!z8 ? 56.0f : 44.0f);
                float M6 = (min - pl.M(66.0f)) - f5;
                this.t1 = textPaint.getTextSize() * ((r1 > M6 || r1 <= f) ? 1.0f : Math.max(0.8f, M6 / r1));
                z = f4 >= f;
                if (z) {
                    f6 = f;
                    f7 = f6;
                } else {
                    f6 = Utilities.l(f16 / 0.14f);
                    f7 = f;
                }
                float max2 = Math.max(f4, f7);
                if (z) {
                    f8 = 0.8f;
                    max = (Math.max(f7, max2 - 1.0f) + Math.min(1.0f, max2 / 0.55f)) * M5;
                } else {
                    max = M5;
                    f8 = 0.8f;
                }
                if (z) {
                    float f24 = min - max;
                    if (max2 <= 1.0f) {
                        max2 = f1(0.15f, 1.0f, max2);
                    }
                    f9 = (f24 * max2) + max;
                } else {
                    f9 = pl.T1(min, M5, f6 * f6);
                }
                float v = !z ? dq1.v(f6, f6, f6, 1.0f) : 1.0f;
                if (max < 0.5f) {
                    float f25 = i / f2;
                    if (this.g1 > 0.001f) {
                        f10 = 0.15f;
                        height = a1() - (Utilities.l(this.g1) * b1());
                        M = pl.M(12.0f);
                    } else {
                        f10 = 0.15f;
                        height = ((getHeight() - this.w3) - pl.M(40.0f)) - pl.M(20.0f);
                        M = pl.M(14.0f);
                    }
                    float f26 = this.h9 ? this.g9 : (height - M) - (M5 / f2);
                    float f27 = f9 / f2;
                    float f28 = max / f2;
                    RectF rectF = this.M8;
                    rectF.set(f25 - f27, f26 - f28, f25 + f27, f26 + f28);
                    float min2 = Math.min(f28, pl.M(24.0f));
                    this.F1.rewind();
                    this.F1.addRoundRect(rectF, min2, min2, Path.Direction.CW);
                    this.U8 = 352321535;
                    this.B6 = true;
                    J(canvas, rectF, min2, v);
                    this.U8 = 0;
                    this.B6 = false;
                    if (z) {
                        f1 = 1.0f - Utilities.l(f16 / 0.05f);
                        f11 = 1.0f;
                    } else {
                        float f110 = f1(0.2f, 0.95f, f4);
                        f1 = f1(0.08f, 0.5f, f4);
                        f11 = f110;
                    }
                    if (f1 <= 0.004f) {
                        return;
                    }
                    if (this.O8) {
                        f13 = (currentAnimationTimeMillis - this.Y8) / 1000.0f;
                        f12 = Utilities.l((f16 - f10) / 0.23f);
                    } else {
                        f12 = 1.0f;
                        f13 = -1.0f;
                    }
                    float z9 = zzb.z(f12, f2, f3, f1 * f12 * f12);
                    if (this.O8 && f12 < 1.0f) {
                        invalidate();
                    }
                    int i4 = this.X8;
                    boolean z10 = i4 == R.drawable.msg_recent || (i4 == R.drawable.msg_retry && s0(this.V8));
                    float z11 = this.O8 ? en4.z(1.0f, f11, 0.35f, 1.0f) : x07.d(f9, min, 1.0f, 0.05f);
                    canvas.save();
                    canvas.clipPath(this.F1);
                    canvas.scale(z11, z11, f25, f26);
                    if (i() && ((this.T4 || this.b2) && canvas.isHardwareAccelerated())) {
                        if (this.c9 == null) {
                            this.c9 = xl1.d("toastContent");
                        }
                        if ((this.X8 != 0 || (l79Var2 = this.Z8) == null || l79Var2.b0 >= l79Var2.e[0] - 1) && (!n() || (l79Var = this.a9) == null || l79Var.b0 >= l79Var.e[0] - 1)) {
                            l79 l79Var3 = this.b9;
                            if (l79Var3 == null || this.X8 != R.drawable.msg_download) {
                                z2 = true;
                                z3 = false;
                            } else {
                                z3 = false;
                                z2 = true;
                            }
                            z4 = z3;
                            if ((z10 || f13 < 0.0f || f13 >= f8) && !z4) {
                                z2 = z3;
                            }
                            if (z4) {
                                invalidate();
                            }
                            StringBuilder sb2 = new StringBuilder();
                            sb2.append(this.V8);
                            sb2.append(this.X8);
                            int i5 = (int) min;
                            sb2.append(i5);
                            sb2.append((int) this.t1);
                            sb = sb2.toString();
                            if (z2 && sb.equals(this.e9) && vy.p(this.c9)) {
                                f14 = M5;
                            } else {
                                this.e9 = sb;
                                f14 = M5;
                                Q(0.0f, f14 / 2.0f, f13, vy.c(i5, (int) M5, this.c9), z10);
                                vy.m(this.c9);
                            }
                            M2 = (1.0f - f11) * pl.M(5.0f);
                            if (Math.abs(M2 - this.d9) > 0.25f) {
                                this.d9 = M2;
                                Object obj = this.c9;
                                if (M2 <= 0.3f) {
                                    M2 = 0.0f;
                                }
                                Shader.TileMode tileMode = Shader.TileMode.CLAMP;
                                vy.x(obj, M2);
                            }
                            vy.u(this.c9, f1);
                            float f29 = f14 / 2.0f;
                            canvas.translate(f25 - (min / 2.0f), f26 - f29);
                            vy.j(canvas, this.c9);
                            P(0.0f, f29, min, z9, canvas);
                        } else {
                            z2 = true;
                            z3 = false;
                        }
                        z4 = z2;
                        if (z10) {
                        }
                        z2 = z3;
                        if (z4) {
                        }
                        StringBuilder sb22 = new StringBuilder();
                        sb22.append(this.V8);
                        sb22.append(this.X8);
                        int i52 = (int) min;
                        sb22.append(i52);
                        sb22.append((int) this.t1);
                        sb = sb22.toString();
                        if (z2) {
                        }
                        this.e9 = sb;
                        f14 = M5;
                        Q(0.0f, f14 / 2.0f, f13, vy.c(i52, (int) M5, this.c9), z10);
                        vy.m(this.c9);
                        M2 = (1.0f - f11) * pl.M(5.0f);
                        if (Math.abs(M2 - this.d9) > 0.25f) {
                        }
                        vy.u(this.c9, f1);
                        float f292 = f14 / 2.0f;
                        canvas.translate(f25 - (min / 2.0f), f26 - f292);
                        vy.j(canvas, this.c9);
                        P(0.0f, f292, min, z9, canvas);
                    } else {
                        canvas.saveLayerAlpha(rectF, (int) (f1 * 255.0f));
                        float f30 = f25 - (min / 2.0f);
                        Q(f30, f26, f13, canvas, z10);
                        canvas.restore();
                        P(f30, f26, min, z9, canvas);
                    }
                    canvas.restore();
                    return;
                }
                return;
            }
            if (f16 >= 0.14f) {
                this.V8 = null;
                this.W8 = false;
                return;
            } else {
                f2 = 2.0f;
                f4 = -1.0f;
            }
        }
        f3 = 3.0f;
        if (!this.O8) {
        }
        invalidate();
        if (this.V8.indexOf(10) < 0) {
        }
        float M32 = pl.M(!z8 ? 14.0f : 15.0f);
        TextPaint textPaint3 = this.D1;
        textPaint3.setTextSize(M32);
        float r12 = r1(this.V8);
        if (this.q1 == null) {
        }
        float min3 = Math.min(i - pl.M(32.0f), pl.M(66.0f) + r12 + f5);
        float M52 = pl.M(!z8 ? 56.0f : 44.0f);
        float M62 = (min3 - pl.M(66.0f)) - f5;
        this.t1 = textPaint3.getTextSize() * ((r12 > M62 || r12 <= f) ? 1.0f : Math.max(0.8f, M62 / r12));
        if (f4 >= f) {
        }
        if (z) {
        }
        float max22 = Math.max(f4, f7);
        if (z) {
        }
        if (z) {
        }
        if (!z) {
        }
        if (max < 0.5f) {
        }
    }

    public final void R0() {
        float f = this.f0;
        if (f == 0.0f && this.g0 == 0.0f) {
            return;
        }
        this.j0 = f;
        this.k0 = this.g0;
        this.a0 = AnimationUtils.currentAnimationTimeMillis();
        this.V = true;
    }

    public final void S0() {
        int i = this.W7;
        if (i < 0 || this.Y7 >= this.X7) {
            return;
        }
        this.Z7 = j1(i);
        this.Y7 = AnimationUtils.currentAnimationTimeMillis();
        invalidate();
    }

    public final float T(float f) {
        if (this.R4 >= 1.0f) {
            return 1.0f;
        }
        return pl.T1(this.U4 ? 0.85f : 0.92f, 1.0f, f);
    }

    /* JADX WARN: Code restructure failed: missing block: B:15:0x0056, code lost:
    
        if (r11 != null) goto L24;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Bitmap T0() {
        RLottieNative rLottieNative;
        int width = getWidth();
        int height = getHeight();
        if (width > 0 && height > 0) {
            float f = this.g1;
            this.g1 = 0.0f;
            int min = Math.min(height, (int) (width * 1.92f));
            int max = (int) Math.max(0.0f, Math.min(height - min, ((l() / 2.0f) + m()) - (min / 2.0f)));
            try {
                Bitmap.Config config = Bitmap.Config.ARGB_8888;
                Bitmap createBitmap = Bitmap.createBitmap(width, min, config);
                if (this.T2 == null) {
                    l79 l79Var = this.Z1;
                    if (l79Var.b > 0) {
                        try {
                            rLottieNative = RLottieNative.b(pl.x2(null, R.raw.plane_logo_plain), null, null, null);
                            if (rLottieNative != null) {
                                try {
                                    Bitmap createBitmap2 = Bitmap.createBitmap(l79Var.b, l79Var.c, config);
                                    rLottieNative.c(Math.min(33, rLottieNative.a[0] - 1), createBitmap2, true);
                                    this.T2 = createBitmap2;
                                } catch (Throwable th) {
                                    th = th;
                                    try {
                                        ve4.g(th, true);
                                    } finally {
                                        if (rLottieNative != null) {
                                            rLottieNative.d();
                                        }
                                    }
                                }
                            }
                        } catch (Throwable th2) {
                            th = th2;
                            rLottieNative = null;
                        }
                    }
                }
                Canvas canvas = new Canvas(createBitmap);
                canvas.translate(0.0f, -max);
                System.currentTimeMillis();
                z(canvas, width, height);
                this.V2 = true;
                A(canvas, width);
                this.V2 = false;
                canvas.setBitmap(null);
                this.g1 = f;
                return createBitmap;
            } catch (OutOfMemoryError unused) {
                this.g1 = f;
            }
        }
        return null;
    }

    public final Drawable U(String str) {
        HashMap hashMap = this.K;
        Drawable drawable = (Drawable) hashMap.get(str);
        if (drawable == null) {
            drawable = tx3.g(str);
            if (drawable == null) {
                drawable = tx3.g(str.replace("️", ""));
            }
            if (drawable != null) {
                hashMap.put(str, drawable);
            }
        }
        return drawable;
    }

    public final void U0(String str) {
        if (this.w0) {
            this.v2 = this.M0.c() + pl.M(2.0f) + pl.M(12.0f) + pl.M(8.0f) + pl.M(11.0f);
            this.w0 = false;
            this.B0 = false;
            this.u2 = this.C0 * this.H0 > 0.001f;
            this.s2 = AnimationUtils.currentAnimationTimeMillis();
            this.D0 = this.C0;
            this.E0 = 0.0f;
            this.F0 = System.currentTimeMillis();
            a49 a49Var = this.u0;
            if (a49Var != null) {
                i1(a49Var);
            }
            t1(true);
            if (str != null) {
                d1(0, str, null);
            }
            i0();
            this.e = null;
            this.v0 = null;
            gj4 gj4Var = this.c;
            if (gj4Var != null) {
                gj4Var.S(0);
            }
        }
    }

    public final Bitmap V(em emVar) {
        Bitmap n;
        vl vlVar = emVar.k;
        if (vlVar != null) {
            l79 y = vlVar.y();
            if (y != null) {
                if (!this.V2) {
                    y.R(0L);
                }
                if (y.q()) {
                    if (y.R != null) {
                        return y.R;
                    }
                    if (y.S != null) {
                        return y.S;
                    }
                    return null;
                }
            } else {
                tm m = vlVar.m();
                if (m != null) {
                    if (!this.V2) {
                        m.D(System.currentTimeMillis());
                    }
                    if (m.s()) {
                        return m.m();
                    }
                } else if (vlVar.C() && vlVar.E() && (n = vlVar.n()) != null && !n.isRecycled()) {
                    return n;
                }
            }
        }
        return null;
    }

    public final float V0() {
        if (this.h1 < 0.5f) {
            return 1.0f;
        }
        return Utilities.l((AnimationUtils.currentAnimationTimeMillis() - this.K2) / 420.0f);
    }

    /* JADX WARN: Removed duplicated region for block: B:16:0x0068  */
    /* JADX WARN: Removed duplicated region for block: B:19:0x0076 A[SYNTHETIC] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final n59 W() {
        long j;
        n59 n59Var = new n59();
        ArrayList arrayList = this.J;
        if (!arrayList.isEmpty()) {
            n59Var.a = (byte) 1;
            n59Var.b = new Drawable[arrayList.size()];
            n59Var.w = new long[arrayList.size()];
            n59Var.x = new boolean[arrayList.size()];
            long[] jArr = new long[arrayList.size()];
            n59Var.y = jArr;
            if (this.T4) {
                Arrays.fill(jArr, 1L);
            }
            for (int i = 0; i < n59Var.b.length; i++) {
                String str = (String) arrayList.get(i);
                n59Var.b[i] = U(str);
                if (str.startsWith("c:")) {
                    try {
                        j = Long.parseLong(str.substring(2));
                    } catch (NumberFormatException unused) {
                    }
                    long[] jArr2 = n59Var.w;
                    if (j > 0) {
                        j = (-1) - (str.hashCode() & 4294967295L);
                    }
                    jArr2[i] = j;
                    n59Var.x[i] = m49.d(n59Var.b[i]);
                }
                j = 0;
                long[] jArr22 = n59Var.w;
                if (j > 0) {
                }
                jArr22[i] = j;
                n59Var.x[i] = m49.d(n59Var.b[i]);
            }
        }
        return n59Var;
    }

    public final void X(n59 n59Var) {
        TLRPC.Document document;
        if (n59Var == null || n59Var.G || n59Var.a != 2 || n59Var.F != null || (document = n59Var.A) == null) {
            return;
        }
        n59Var.F = new n49(this.b, document, n59Var.B, pl.M(48.0f), new v65(this, n59Var, (byte) 25));
    }

    public final float X0(int i, long j) {
        return 1.0f - ((1.0f - this.A9[i]) * ((float) Math.exp((-(j - this.x9[i])) / 90.0f)));
    }

    public final boolean Y(Bitmap bitmap) {
        float[] fArr = dod.b;
        float f = fArr[36];
        float f2 = fArr[38];
        float f3 = fArr[24];
        if (this.T3 != null && this.U3 == bitmap && f == this.V3 && f2 == this.W3 && f3 == this.X3) {
            return true;
        }
        if (bitmap == null || bitmap.isRecycled()) {
            return false;
        }
        this.U3 = bitmap;
        this.V3 = f;
        this.W3 = f2;
        this.X3 = f3;
        Bitmap bitmap2 = this.T3;
        if (bitmap2 == null || bitmap2.getWidth() != bitmap.getWidth() || this.T3.getHeight() != bitmap.getHeight()) {
            this.T3 = Bitmap.createBitmap(bitmap.getWidth(), bitmap.getHeight(), Bitmap.Config.ARGB_8888);
        }
        this.T3.eraseColor(0);
        Canvas canvas = new Canvas(this.T3);
        double radians = Math.toRadians(f3);
        float f4 = (float) (-Math.cos(radians));
        float f5 = (float) (-Math.sin(radians));
        float O = pl.O(f);
        float O2 = pl.O(f2);
        float f6 = f4 * O2;
        float f7 = O2 * f5;
        canvas.drawBitmap(bitmap, f6, f7, (Paint) null);
        canvas.drawBitmap(bitmap, f6 - (f4 * O), f7 - (f5 * O), this.Y3);
        return true;
    }

    public final void Y0(o59 o59Var, float f, float f2) {
        if (o59Var != null) {
            this.c7 = W0(o59Var.c);
        }
        if (this.h2) {
            if (this.r != null) {
                this.r = null;
            }
            this.n = o59Var;
            this.s = 1.0f;
            invalidate();
            return;
        }
        this.r = this.n;
        this.n = o59Var;
        this.s = 0.0f;
        this.w = System.currentTimeMillis();
        this.x = f;
        this.y = f2;
        this.r0++;
        i0();
        invalidate();
    }

    public final void Z(n59 n59Var) {
        em emVar;
        vl vlVar;
        if (n59Var == null || n59Var.e != null || (emVar = n59Var.c) == null) {
            return;
        }
        n49 n49Var = n59Var.F;
        if ((n49Var == null || n49Var.h) && (vlVar = emVar.k) != null && vlVar.C() && vlVar.E()) {
            int M = pl.M(48.0f);
            Bitmap createBitmap = Bitmap.createBitmap(M, M, Bitmap.Config.ARGB_8888);
            Canvas canvas = new Canvas(createBitmap);
            n59Var.c.setBounds(0, 0, M, M);
            n59Var.c.setColorFilter(null);
            n59Var.c.setAlpha(es7.d4);
            vlVar.i1 = 1.0f;
            n59Var.c.draw(canvas);
            E0(n59Var, createBitmap);
        }
    }

    public final String a0() {
        String M0 = qf6.M0(2131746193, null);
        if (!M0.equals(this.w2)) {
            this.w2 = M0;
            Matcher matcher = Pattern.compile("\\d+").matcher(M0);
            if (matcher.find()) {
                this.x2 = M0.substring(0, matcher.start());
                this.y2 = matcher.group();
                this.z2 = M0.substring(matcher.end());
            } else {
                this.x2 = M0;
                this.z2 = "";
                this.y2 = "";
            }
        }
        return this.w2;
    }

    public final float a1() {
        return (getHeight() - this.w3) - pl.M(10.0f);
    }

    public final float b(double d) {
        float f = this.B4;
        double sin = Math.sin((f * 78.233d) + (((f * 17.31d) + d) * 12.9898d)) * 43758.5453d;
        return ((float) (sin - Math.floor(sin))) * 300.0f;
    }

    public final float b1() {
        float max = Math.max(pl.M(160.0f), a1() - ((((l() + (pl.M(51.0f) + this.v3)) + pl.M(24.0f)) + pl.M(11.0f)) + pl.M(13.0f)));
        if (this.i1 == 2 && this.y1) {
            ArrayList arrayList = this.w1;
            if (arrayList.size() <= 3) {
                max = Math.min(max, arrayList.isEmpty() ? pl.M(286.0f) : pl.M(8.0f) + (((getWidth() - (pl.M(10.0f) << 1)) - pl.M(8.0f)) / 3.0f));
            }
        }
        long currentAnimationTimeMillis = AnimationUtils.currentAnimationTimeMillis();
        float f = this.R2;
        if (f < 0.0f || this.g1 < 0.01f) {
            this.R2 = max;
        } else if (f != max) {
            long min = Math.min(64L, Math.max(0L, currentAnimationTimeMillis - this.S2));
            float f2 = this.R2;
            float z = en4.z(1.0f, (float) Math.exp((-min) / 140.0f), max - f2, f2);
            this.R2 = z;
            if (Math.abs(max - z) < 0.5f) {
                this.R2 = max;
            } else {
                invalidate();
            }
        }
        this.S2 = currentAnimationTimeMillis;
        return this.R2;
    }

    public final void c() {
        o59 o59Var;
        Runnable runnable = this.f2;
        if (runnable != null) {
            runnable.run();
        }
        if (!this.g2 && !this.J.isEmpty() && (o59Var = this.n) != null && (o59Var.a != 0 || this.G.a == 2)) {
            this.U7 = AnimationUtils.currentAnimationTimeMillis();
            this.R7 = -1;
            this.P7 = 0.0f;
            setSceneFromCard(t(this.N7));
        }
        setPattern(W());
        if (!this.h2) {
            this.s0 = AnimationUtils.currentAnimationTimeMillis();
        }
        B0();
    }

    public final float c1(float f, float f2, int i, int i2) {
        float f3;
        float f4;
        float f5;
        float f6;
        int i3;
        float f7;
        if (!this.A3) {
            return 0.0f;
        }
        float f8 = i;
        float f9 = f - (f8 / 2.0f);
        float f10 = this.J3;
        float f11 = i2;
        float f12 = f2 - (f11 / 2.0f);
        float f13 = (this.K3 * f12) + (f9 * f10);
        float abs = ((Math.abs(this.K3) * f11) + (Math.abs(f10) * f8)) / 2.0f;
        float f14 = 1.0f;
        float max = Math.max(1.0f, abs);
        float[] fArr = dod.b;
        float f15 = fArr[19] / 100.0f;
        if (f15 > 0.0f) {
            float f16 = this.K3;
            float max2 = ((f12 * this.J3) + (f9 * (-f16))) / Math.max(1.0f, ((Math.abs(this.J3) * f11) + (Math.abs(f16) * f8)) / 2.0f);
            f13 -= ((f15 * f8) * max2) * max2;
        }
        float f17 = (f13 - this.y3) / this.z3;
        float f18 = fArr[20] / 100.0f;
        if (f18 > 0.0f) {
            f17 += (((((float) Math.asin(x07.d(f13, max, 1.0f, -1.0f))) - Math.max(-2.1991148f, Math.min(2.1991148f, (this.y3 / max) * 1.5707964f))) / ((this.z3 / max) * 1.5707964f)) - f17) * f18;
            f3 = x07.z(1.0f, (float) Math.cos(Math.max(-1.5707964f, Math.min(1.5707964f, r4))), (f18 * fArr[31]) / 100.0f, 1.0f);
        } else {
            f3 = 1.0f;
        }
        this.p4 = f17;
        float f19 = this.G3;
        this.q4 = f19 * f3;
        float f20 = fArr[34] / 100.0f;
        int i4 = (f17 > 4.0f ? 1 : (f17 == 4.0f ? 0 : -1));
        if ((i4 > 0 || f17 < -4.0f) && f20 <= 0.0f) {
            this.n4 = 0.0f;
            return 0.0f;
        }
        float f21 = fArr[32];
        float f22 = f17 / fArr[29];
        n59 n59Var = this.G;
        if (n59Var != null && n59Var.a == 1) {
            f14 = 0.7f;
        }
        float f23 = f3 * f14;
        if (f22 > 4.0f || f22 < -4.0f) {
            f4 = 0.0f;
            f5 = f23;
            f6 = 4.0f;
            i3 = i4;
            f7 = 0.0f;
        } else {
            float abs2 = Math.abs(f22);
            f4 = 0.0f;
            f5 = f23;
            f6 = 4.0f;
            i3 = i4;
            f7 = f19 * f23 * ((float) Math.exp(Math.pow(abs2, f21) * (-0.5d)));
        }
        this.n4 = f7;
        float exp = (fArr[28] / 100.0f) * ((i3 > 0 || f17 < -4.0f) ? f4 : (float) Math.exp(Math.pow(Math.abs(f17), f21) * (-0.5d)));
        if (f20 > f4) {
            float f24 = f17 - fArr[33];
            if (f24 < f6 && f24 > -4.0f) {
                exp += f20 * ((float) Math.exp(Math.pow(Math.abs(f24), f21) * (-0.5d)));
            }
        }
        return this.G3 * f5 * exp;
    }

    public final void d(int i) {
        this.g2 = true;
        boolean z = this.G.a != 0;
        this.J.clear();
        this.P7 = 0.0f;
        this.N7 = i;
        o59 o59Var = this.n;
        if (o59Var == null || o59Var.a != 0 || o59Var.f != i) {
            setSceneFromCard(t(i));
        }
        if (z) {
            setPattern(new n59());
        }
        Runnable runnable = this.f2;
        if (runnable != null) {
            runnable.run();
        }
        this.g2 = false;
    }

    public final void d1(int i, String str, String str2) {
        long currentTimeMillis = 0 - System.currentTimeMillis();
        if (currentTimeMillis > 0) {
            postDelayed(new w76((Object) this, i, (Object) str, (Object) str2, (byte) 22), currentTimeMillis);
            return;
        }
        this.o1 = i;
        this.n1 = str;
        this.p1 = str2;
        this.v1 = System.currentTimeMillis() + (str2 != null ? 4000 : 2800);
        invalidate();
    }

    public final void e(int i, ArrayList arrayList, boolean z) {
        int i2 = -1;
        if (z && le0.h != null) {
            int i3 = 0;
            while (true) {
                int[] iArr = le0.h;
                if (i3 >= iArr.length) {
                    break;
                }
                if (iArr[i3] == i) {
                    i2 = i3;
                    break;
                }
                i3++;
            }
        }
        if (i2 < 0) {
            i2 = G9;
        }
        if (arrayList == null || arrayList.isEmpty()) {
            d(i2);
            return;
        }
        this.g2 = true;
        this.N7 = i2;
        o59 o59Var = this.n;
        if (o59Var == null || o59Var.a != 0 || o59Var.f != i2) {
            setSceneFromCard(t(i2));
        }
        this.P7 = 0.0f;
        ArrayList arrayList2 = this.J;
        arrayList2.clear();
        int size = arrayList.size();
        int i4 = 0;
        while (i4 < size) {
            Object obj = arrayList.get(i4);
            i4++;
            TLRPC.Reaction reaction = (TLRPC.Reaction) obj;
            if (arrayList2.size() >= 6) {
                break;
            }
            if (reaction instanceof TLRPC.TL_reactionCustomEmoji) {
                long j = ((TLRPC.TL_reactionCustomEmoji) reaction).document_id;
                String n = x07.n(j, "c:");
                HashMap hashMap = this.K;
                if (!hashMap.containsKey(n)) {
                    em m = em.m(this.b, j, null, 2);
                    m.b(this);
                    hashMap.put(n, m);
                }
                if (!arrayList2.contains(n)) {
                    arrayList2.add(n);
                }
            } else if (reaction instanceof TLRPC.TL_reactionEmoji) {
                TLRPC.TL_reactionEmoji tL_reactionEmoji = (TLRPC.TL_reactionEmoji) reaction;
                if (!TextUtils.isEmpty(tL_reactionEmoji.emoticon)) {
                    String str = tL_reactionEmoji.emoticon;
                    String replace = (str == null || str.startsWith("c:")) ? str : str.replace("️", "");
                    this.e2.put(replace, str);
                    if (!arrayList2.contains(replace)) {
                        arrayList2.add(replace);
                    }
                }
            }
        }
        c();
        this.g2 = false;
    }

    public final void e0(int[] iArr, int i) {
        iArr[0] = -7829368;
        iArr[1] = -11184811;
        iArr[2] = -13421773;
        ArrayList<TL_stars.StarGiftAttribute> arrayList = ((TL_stars.TL_starGiftUnique) this.w1.get(i)).attributes;
        int size = arrayList.size();
        int i2 = 0;
        while (i2 < size) {
            TL_stars.StarGiftAttribute starGiftAttribute = arrayList.get(i2);
            i2++;
            TL_stars.StarGiftAttribute starGiftAttribute2 = starGiftAttribute;
            if (starGiftAttribute2 instanceof TL_stars.starGiftAttributeBackdrop) {
                TL_stars.starGiftAttributeBackdrop stargiftattributebackdrop = (TL_stars.starGiftAttributeBackdrop) starGiftAttribute2;
                iArr[0] = stargiftattributebackdrop.center_color | (-16777216);
                iArr[1] = stargiftattributebackdrop.edge_color | (-16777216);
                iArr[2] = stargiftattributebackdrop.pattern_color | (-16777216);
            }
        }
    }

    public final float f(float f, float f2, float f3) {
        float z = en4.z(f2, f, 1.0f - ((float) Math.pow(1.0f - f3, this.Z2)), f);
        return Math.abs(f2 - z) < 0.002f ? f2 : z;
    }

    public final int f0() {
        int size = this.w1.size();
        if (!this.y1 || size <= 0 || size >= 3) {
            return 3;
        }
        return size;
    }

    public final em g0(long j, TLRPC.Document document) {
        Long valueOf = Long.valueOf(j);
        HashMap hashMap = this.K7;
        em emVar = (em) hashMap.get(valueOf);
        if (emVar != null) {
            return emVar;
        }
        em l = em.l(this.b, 24, document);
        l.b(this);
        hashMap.put(Long.valueOf(j), l);
        return l;
    }

    public String getCurrentLink() {
        String str;
        if (this.w0 && (str = this.e) != null && this.v0 != null) {
            return str;
        }
        if (this.u0 != null) {
            return this.d;
        }
        return null;
    }

    public ArrayList<TLRPC.Reaction> getPickedEmoji() {
        ArrayList<TLRPC.Reaction> arrayList = new ArrayList<>();
        ArrayList arrayList2 = this.J;
        int size = arrayList2.size();
        int i = 0;
        while (i < size) {
            Object obj = arrayList2.get(i);
            i++;
            String str = (String) obj;
            if (str.startsWith("c:")) {
                try {
                    TLRPC.TL_reactionCustomEmoji tL_reactionCustomEmoji = new TLRPC.TL_reactionCustomEmoji();
                    tL_reactionCustomEmoji.document_id = Long.parseLong(str.substring(2));
                    arrayList.add(tL_reactionCustomEmoji);
                } catch (NumberFormatException unused) {
                }
            } else {
                TLRPC.TL_reactionEmoji tL_reactionEmoji = new TLRPC.TL_reactionEmoji();
                String str2 = (String) this.e2.get(str);
                if (str2 != null) {
                    str = str2;
                }
                tL_reactionEmoji.emoticon = str;
                arrayList.add(tL_reactionEmoji);
            }
        }
        return arrayList;
    }

    public int getThemeBackdropIndex() {
        o59 o59Var = this.n;
        if (o59Var == null || o59Var.a != 0) {
            return -1;
        }
        return o59Var.f;
    }

    public TL_stars.TL_starGiftUnique getThemeGift() {
        int i;
        n59 n59Var = this.G;
        if (n59Var.a != 2 || (i = n59Var.q) < 0) {
            return null;
        }
        ArrayList arrayList = this.w1;
        if (i < arrayList.size()) {
            return (TL_stars.TL_starGiftUnique) arrayList.get(this.G.q);
        }
        return null;
    }

    public long getThemeGiftSavedId() {
        Long l;
        TL_stars.TL_starGiftUnique themeGift = getThemeGift();
        if (themeGift != null) {
            l = (Long) this.z1.get(Long.valueOf(themeGift.id));
        } else {
            l = null;
        }
        if (l != null) {
            return l.longValue();
        }
        return 0L;
    }

    public final boolean h0() {
        return this.y1 && this.w1.isEmpty();
    }

    @Override // android.view.View
    public final boolean hasOverlappingRendering() {
        return false;
    }

    public final void i0() {
        try {
            performHapticFeedback(3, 2);
        } catch (Exception unused) {
        }
    }

    public final void i1(a49 a49Var) {
        b49 b49Var = this.t0;
        if (b49Var.q != 2 || b49Var.o >= 1.0f) {
            postDelayed(new s49(this, a49Var, (byte) 5), 40L);
        } else {
            b49Var.m = a49Var;
            invalidate();
        }
    }

    public final boolean j0(Canvas canvas) {
        if (i()) {
            return (this.T4 || this.b2) && canvas.isHardwareAccelerated() && vy.p(this.J1);
        }
        return false;
    }

    public final float j1(int i) {
        if (i != this.W7) {
            return 1.0f;
        }
        long currentAnimationTimeMillis = AnimationUtils.currentAnimationTimeMillis();
        if (this.Y7 < this.X7) {
            float l = 1.0f - Utilities.l((currentAnimationTimeMillis - r6) / 110.0f);
            return 1.0f - ((1.0f - (l * l)) * 0.08f);
        }
        double g1 = g1((currentAnimationTimeMillis - r4) / 1000.0f, 0.6d, 0.28d);
        if (currentAnimationTimeMillis - this.Y7 > 900) {
            this.W7 = -1;
            return 1.0f;
        }
        float f = this.Z7;
        return ((1.0f - f) * ((float) g1)) + f;
    }

    public final float l() {
        return pl.T1(1.07f, 1.0f, this.E2) * getWidth() * 0.745f;
    }

    public final void l0() {
        if (this.V8 == null) {
            this.v1 = 0L;
            return;
        }
        this.v1 = 0L;
        if (this.O8) {
            this.O8 = false;
            this.N8 = AnimationUtils.currentAnimationTimeMillis();
        }
        this.W8 = true;
        invalidate();
    }

    public final p59 l1(TL_stars.TL_starGiftUnique tL_starGiftUnique) {
        Long valueOf = Long.valueOf(tL_starGiftUnique.id);
        HashMap hashMap = this.L7;
        p59 p59Var = (p59) hashMap.get(valueOf);
        if (p59Var == null) {
            p59Var = new p59();
            ArrayList<TL_stars.StarGiftAttribute> arrayList = tL_starGiftUnique.attributes;
            int size = arrayList.size();
            TLRPC.Document document = null;
            int i = 0;
            while (i < size) {
                TL_stars.StarGiftAttribute starGiftAttribute = arrayList.get(i);
                i++;
                TL_stars.StarGiftAttribute starGiftAttribute2 = starGiftAttribute;
                if (starGiftAttribute2 instanceof TL_stars.starGiftAttributePattern) {
                    document = ((TL_stars.starGiftAttributePattern) starGiftAttribute2).document;
                }
            }
            if (document != null) {
                cm cmVar = new cm(pl.M(28.0f), this);
                p59Var.a = cmVar;
                cmVar.i(document, false);
                p59Var.a.a();
                p59Var.b = document.id;
            }
            hashMap.put(Long.valueOf(tL_starGiftUnique.id), p59Var);
        }
        return p59Var;
    }

    public final float m() {
        float max = ((1.0f - Math.max(this.L2, this.E2)) * pl.M(16.0f)) + (((getHeight() * 0.468f) - (l() / 2.0f)) - pl.M(15.0f));
        return pl.T1(max, Math.max(pl.M(51.0f) + this.v3, Math.min(max, (((a1() - b1()) - pl.M(13.0f)) - (pl.M(35.0f) * Math.max(this.L2, this.E2))) - l())), this.g1);
    }

    public final PorterDuffColorFilter m1(int i) {
        SparseArray sparseArray = this.f7;
        PorterDuffColorFilter porterDuffColorFilter = (PorterDuffColorFilter) sparseArray.get(i);
        if (porterDuffColorFilter != null) {
            return porterDuffColorFilter;
        }
        if (sparseArray.size() > 96) {
            sparseArray.clear();
        }
        PorterDuffColorFilter porterDuffColorFilter2 = new PorterDuffColorFilter(i, PorterDuff.Mode.SRC_IN);
        sparseArray.put(i, porterDuffColorFilter2);
        return porterDuffColorFilter2;
    }

    public final boolean n() {
        String str;
        return (this.X8 != R.drawable.msg_retry || (str = this.V8) == null || s0(str)) ? false : true;
    }

    public final boolean n0(float f, float f2) {
        if (this.q1 == null || !this.O8) {
            return false;
        }
        RectF rectF = this.M8;
        if (rectF.isEmpty()) {
            return false;
        }
        float f3 = rectF.right;
        float M = pl.M(15.0f);
        TextPaint textPaint = this.A2;
        textPaint.setTextSize(M);
        float measureText = (f3 - textPaint.measureText(this.q1)) - pl.M(28.0f);
        float M2 = rectF.top - pl.M(6.0f);
        float M3 = rectF.right + pl.M(6.0f);
        float M4 = rectF.bottom + pl.M(6.0f);
        RectF rectF2 = this.r1;
        rectF2.set(measureText, M2, M3, M4);
        return rectF2.contains(f, f2);
    }

    public final float o() {
        return l() + m() + pl.M(24.0f);
    }

    public final void o0(Canvas canvas, Drawable drawable, float f, float f2, float f3, float f4) {
        drawable.setColorFilter(m1(-1));
        drawable.setAlpha((int) (f4 * 255.0f));
        float f5 = f3 / 2.0f;
        drawable.setBounds((int) (f - f5), (int) (f2 - f5), (int) (f + f5), (int) (f2 + f5));
        drawable.draw(canvas);
    }

    public final l79 o1() {
        if (this.a9 == null) {
            l79 l79Var = new l79(R.raw.contact_check, pl.M(28.0f), pl.M(28.0f));
            this.a9 = l79Var;
            l79Var.setColorFilter(new ColorMatrixColorFilter(new float[]{0.0f, 0.0f, 0.0f, 0.0f, 255.0f, 0.0f, 0.0f, 0.0f, 0.0f, 255.0f, 0.0f, 0.0f, 0.0f, 0.0f, 255.0f, 0.2126f, 0.7152f, 0.0722f, 1.0f, -255.0f}));
            this.a9.G(0);
            this.a9.N(this);
            this.a9.F(true);
        }
        return this.a9;
    }

    @Override // android.view.View
    public final void onAttachedToWindow() {
        super.onAttachedToWindow();
        K0();
        int i = this.z6;
        SparseIntArray sparseIntArray = this.y6;
        if (i != 1) {
            sparseIntArray.clear();
            this.z6 = 1;
        }
        int i2 = 0;
        while (true) {
            int[] iArr = le0.b;
            if (i2 >= iArr.length) {
                break;
            }
            o59 o59Var = new o59();
            int i3 = iArr[i2] | (-16777216);
            o59Var.b = i3;
            o59Var.c = le0.c[i2] | (-16777216);
            o59Var.h = Z0(i3);
            if (sparseIntArray.indexOfKey(o59Var.b) < 0) {
                sparseIntArray.put(o59Var.b, u(o59Var));
            }
            i2++;
        }
        es7.f(this.b).b(this.l2, es7.H3);
        y0();
        SensorManager sensorManager = (SensorManager) getContext().getSystemService("sensor");
        this.O6 = sensorManager;
        Sensor defaultSensor = sensorManager != null ? sensorManager.getDefaultSensor(9) : null;
        if (defaultSensor != null) {
            this.O6.registerListener(this.P6, defaultSensor, 1);
        }
    }

    @Override // android.view.View
    public final void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        es7.f(this.b).n(this.l2, es7.H3);
        removeCallbacks(this.m2);
        SensorManager sensorManager = this.O6;
        if (sensorManager != null) {
            sensorManager.unregisterListener(this.P6);
        }
        this.M6 = false;
        this.s9 = -1;
        Arrays.fill(this.y9, 0L);
    }

    /* JADX WARN: Removed duplicated region for block: B:244:0x0a88  */
    /* JADX WARN: Removed duplicated region for block: B:251:0x0ad9  */
    /* JADX WARN: Removed duplicated region for block: B:300:0x0bf1  */
    /* JADX WARN: Removed duplicated region for block: B:303:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:306:0x0ad4  */
    /* JADX WARN: Removed duplicated region for block: B:315:0x09cb  */
    /* JADX WARN: Removed duplicated region for block: B:330:0x0a1f  */
    /* JADX WARN: Removed duplicated region for block: B:333:0x0a40  */
    /* JADX WARN: Removed duplicated region for block: B:336:0x09d2  */
    @Override // android.view.View
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void onDraw(Canvas canvas) {
        float f;
        float f2;
        float f3;
        int i;
        float f4;
        float f5;
        long j;
        float f6;
        float f7;
        float f8;
        int i2;
        int i3;
        gj4 gj4Var;
        float f9;
        float f10;
        float T1;
        float f11;
        float f12;
        float T12;
        gj4 gj4Var2;
        float f13;
        q59 q59Var;
        float f14;
        float f15;
        boolean z;
        int i4;
        long j2;
        boolean z2;
        long j3;
        float f16;
        float g1;
        q59 q59Var2 = this;
        q59Var2.J2 = true;
        float f17 = 1.0f;
        float f18 = q59Var2.D2 ? 1.0f : 0.0f;
        long currentAnimationTimeMillis = AnimationUtils.currentAnimationTimeMillis();
        float f19 = q59Var2.G2;
        if (f18 != f19) {
            if (f18 == 1.0f && f19 == 0.0f && q59Var2.E2 <= 0.001f) {
                q59Var2.o5 = true;
                q59Var2.n5 = null;
            } else if (f18 == 0.0f && q59Var2.E2 >= 0.999f) {
                q59Var2.o5 = false;
            }
            q59Var2.G2 = f18;
            q59Var2.F2 = q59Var2.E2;
            q59Var2.H2 = currentAnimationTimeMillis;
        }
        if (q59Var2.E2 != f18) {
            float l = Utilities.l((currentAnimationTimeMillis - q59Var2.H2) / 300.0f);
            float B = l < 0.5f ? zzb.B(l, 4.0f, l, l) : 1.0f - (((float) Math.pow((l * (-2.0f)) + 2.0f, 3.0d)) / 2.0f);
            if (l < 1.0f) {
                f18 = pl.T1(q59Var2.F2, f18, B);
            }
            q59Var2.E2 = f18;
            if (f18 <= 0.0f) {
                q59Var2.o5 = false;
            }
            q59Var2.invalidate();
        }
        float f20 = q59Var2.L0 ? 1.0f : 0.0f;
        long currentAnimationTimeMillis2 = AnimationUtils.currentAnimationTimeMillis();
        float f21 = q59Var2.N2;
        if (f21 < 0.0f) {
            q59Var2.N2 = f20;
            q59Var2.L2 = f20;
        } else {
            if (f20 != f21) {
                q59Var2.N2 = f20;
                q59Var2.M2 = q59Var2.L2;
                q59Var2.O2 = currentAnimationTimeMillis2;
            }
            if (q59Var2.L2 != f20) {
                float l2 = Utilities.l((currentAnimationTimeMillis2 - q59Var2.O2) / 320.0f);
                float B2 = l2 < 0.5f ? zzb.B(l2, 4.0f, l2, l2) : 1.0f - (((float) Math.pow((l2 * (-2.0f)) + 2.0f, 3.0d)) / 2.0f);
                if (l2 < 1.0f) {
                    f20 = pl.T1(q59Var2.M2, f20, B2);
                }
                q59Var2.L2 = f20;
                q59Var2.invalidate();
            }
        }
        q59Var2.X2 = !q59Var2.T4 && q59Var2.W2 == 0 && !q59Var2.V2 && q59Var2.b2;
        long currentTimeMillis = System.currentTimeMillis();
        int width = q59Var2.getWidth();
        int height = q59Var2.getHeight();
        float min = q59Var2.Y2 == 0 ? 1.0f : Math.min(3.0f, (currentTimeMillis - r4) / 16.667f);
        q59Var2.Y2 = currentTimeMillis;
        q59Var2.Z2 = min;
        float f22 = q59Var2.s;
        gj4 gj4Var3 = q59Var2.c;
        if (f22 < 1.0f) {
            float min2 = Math.min(1.0f, (currentTimeMillis - q59Var2.w) / 600.0f);
            q59Var2.s = min2;
            if (f22 < 0.3f && min2 >= 0.3f && gj4Var3 != null) {
                q59Var2.n.getClass();
                ((c59) gj4Var3.b).Z();
            }
            if (q59Var2.s >= 1.0f) {
                q59Var2.r = null;
            }
        }
        long currentAnimationTimeMillis3 = AnimationUtils.currentAnimationTimeMillis();
        OverScroller overScroller = q59Var2.l9;
        if (!overScroller.isFinished() && overScroller.computeScrollOffset()) {
            q59Var2.k1 = Math.max(0.0f, Math.min(q59Var2.z0(), overScroller.getCurrY()));
        }
        float f23 = q59Var2.h1;
        if (f23 != q59Var2.y7) {
            if (f23 < 0.5f) {
                q59Var2.e6 = currentAnimationTimeMillis3;
            } else if (q59Var2.g1 < 0.35f) {
                q59Var2.f6 = false;
            }
            if (f23 > 0.5f) {
                q59Var2.K2 = currentAnimationTimeMillis3;
            }
            q59Var2.y7 = f23;
            q59Var2.x7 = q59Var2.g1;
            q59Var2.w7 = currentAnimationTimeMillis3;
        }
        float f24 = (currentAnimationTimeMillis3 - q59Var2.w7) / 1000.0f;
        k63 k63Var = R9;
        if (f23 > 0.5f) {
            float T13 = pl.T1(q59Var2.x7, 1.0f, k63Var.getInterpolation(Utilities.l(f24 / 0.42f)));
            q59Var2.g1 = T13;
            q59Var2.z7 = Utilities.l(Utilities.l(T13) / 0.8f);
            f2 = 0.5f;
            f = 1000.0f;
            f3 = 0.17f;
        } else {
            f = 1000.0f;
            f2 = 0.5f;
            f3 = 0.17f;
            q59Var2.z7 = Math.min(q59Var2.z7, (float) Math.pow(1.0f - Utilities.l(f24 / 0.17f), 1.7000000476837158d));
            q59Var2.g1 = pl.T1(q59Var2.x7, 0.0f, k63Var.getInterpolation(Utilities.l(f24 / 0.36f)));
        }
        q59Var2.O7 = q59Var2.f(q59Var2.O7, q59Var2.P7, 0.25f);
        o59 o59Var = q59Var2.n;
        if (o59Var != null && o59Var.a == 0) {
            i = 0;
            while (i < le0.b.length) {
                if (le0.c(i) == q59Var2.n.f) {
                    break;
                } else {
                    i++;
                }
            }
        }
        i = -100;
        int i5 = q59Var2.v8;
        if (i != i5) {
            float f25 = i == q59Var2.w8 ? q59Var2.y8 : 0.0f;
            q59Var2.w8 = i5;
            q59Var2.y8 = q59Var2.x8;
            q59Var2.v8 = i;
            q59Var2.x8 = f25;
        }
        q59Var2.x8 = q59Var2.f(q59Var2.x8, 1.0f, 0.2f);
        q59Var2.y8 = q59Var2.f(q59Var2.y8, 0.0f, 0.2f);
        long currentAnimationTimeMillis4 = AnimationUtils.currentAnimationTimeMillis();
        float f26 = q59Var2.m1;
        if (f26 != q59Var2.D8) {
            q59Var2.D8 = f26;
            q59Var2.C8 = Math.max(q59Var2.F8, q59Var2.G8);
            q59Var2.A8 = currentAnimationTimeMillis4;
        }
        float f27 = f3;
        float f28 = (currentAnimationTimeMillis4 - q59Var2.A8) / f;
        if (q59Var2.m1 > f2) {
            float f29 = q59Var2.C8;
            if (f28 > 0.7f) {
                f4 = 1.0f;
                f5 = 0.2f;
            } else {
                f4 = 1.0f;
                f5 = 0.2f;
                f17 = ((1.0f - f29) * ((float) g1(f28, 0.78d, 0.3d))) + f29;
            }
            q59Var2.F8 = f17;
            if (f28 > 0.7f) {
                j = currentAnimationTimeMillis4;
                g1 = f4;
            } else {
                j = currentAnimationTimeMillis4;
                g1 = ((f4 - f29) * ((float) g1(f28 - 0.02d, 0.8d, 0.34d))) + f29;
            }
            q59Var2.G8 = g1;
        } else {
            f4 = 1.0f;
            f5 = 0.2f;
            j = currentAnimationTimeMillis4;
            float l3 = Utilities.l(f28 / 0.2f);
            float l4 = Utilities.l(f28 / f27);
            float f30 = q59Var2.C8;
            q59Var2.F8 = (1.0f - ((3.0f - (l4 * 2.0f)) * (l4 * l4))) * f30;
            q59Var2.G8 = (1.0f - ((3.0f - (l3 * 2.0f)) * (l3 * l3))) * f30;
        }
        float max = Math.max(0.004f, q59Var2.Z2 * 0.016667f);
        float f31 = q59Var2.G8;
        q59Var2.H8 = (f31 - q59Var2.I8) / max;
        q59Var2.I8 = f31;
        float max2 = Math.max(0.0f, Math.max(q59Var2.F8, f31));
        q59Var2.l1 = max2;
        if (q59Var2.E8 > 0.001f && max2 <= 0.001f) {
            q59Var2.B8 = j;
        }
        q59Var2.E8 = max2;
        q59Var2.j1 = q59Var2.f(q59Var2.j1, q59Var2.i1, 0.25f);
        boolean z3 = q59Var2.n1 != null && currentTimeMillis < q59Var2.v1;
        q59Var2.u1 = q59Var2.f(q59Var2.u1, z3 ? f4 : 0.0f, z3 ? f5 : q59Var2.m1 > f2 ? 0.4f : 0.16f);
        float T14 = pl.T1(q59Var2.D0, q59Var2.E0, f4 - ((float) Math.pow(r5 - Math.min(r5, (currentTimeMillis - q59Var2.F0) / (q59Var2.E0 > q59Var2.D0 ? 340L : 380L)), 3.0d)));
        q59Var2.C0 = T14;
        boolean z4 = q59Var2.w0;
        if (z4 && T14 >= 0.999f) {
            q59Var2.G0 = true;
        }
        if (z4) {
            if (q59Var2.x0) {
                f16 = Utilities.l((q59Var2.B0 ? 60000L : Math.max(0L, q59Var2.A0 - currentTimeMillis)) / 60000.0f);
            } else {
                f16 = 1.0f;
            }
            q59Var2.H0 = f16;
            if (q59Var2.x0 && !q59Var2.B0 && currentTimeMillis >= q59Var2.A0) {
                q59Var2.U0(qf6.M0(2131746194, null));
            }
        }
        q59Var2.t1(true);
        long nanoTime = System.nanoTime();
        float min3 = q59Var2.N6 == 0 ? 0.016f : Math.min(0.1f, (nanoTime - r10) / 1.0E9f);
        q59Var2.N6 = nanoTime;
        if (q59Var2.M6) {
            float exp = 1.0f - ((float) Math.exp((-min3) / 4.0f));
            float f32 = q59Var2.K6;
            float f33 = q59Var2.I6;
            float z5 = en4.z(f33, f32, exp, f32);
            q59Var2.K6 = z5;
            float f34 = q59Var2.L6;
            q59Var2.L6 = en4.z(q59Var2.J6, f34, exp, f34);
            f6 = 1.0f;
            f7 = x07.d(-(f33 - z5), 4.9f, 1.0f, -1.0f);
            f8 = Math.max(-1.0f, Math.min(1.0f, (q59Var2.J6 - q59Var2.L6) / 4.9f));
        } else {
            f6 = 1.0f;
            f7 = 0.0f;
            f8 = 0.0f;
        }
        float exp2 = f6 - ((float) Math.exp((-min3) / 0.08f));
        float f35 = q59Var2.G6;
        q59Var2.G6 = en4.z(f7, f35, exp2, f35);
        float f36 = q59Var2.H6;
        q59Var2.H6 = en4.z(f8, f36, exp2, f36);
        float[] fArr = dod.b;
        float f37 = fArr[0];
        q59Var2.E6 = Math.round(r5 / r10) * (f37 > 0.0f ? f2 / f37 : 1.0f);
        float round = Math.round(q59Var2.H6 * 40.0f) / 40.0f;
        q59Var2.F6 = round;
        cs9.i = q59Var2.E6 * fArr[0];
        cs9.j = (round * fArr[1]) / 100.0f;
        float f38 = q59Var2.c6;
        n59 n59Var = q59Var2.G;
        q59Var2.c6 = q59Var2.f(f38, (n59Var == null || n59Var.a == 0) ? 0.0f : 1.0f, 0.12f);
        if (vy.q()) {
            canvas.isHardwareAccelerated();
        }
        if (i() && ((q59Var2.T4 || q59Var2.b2) && canvas.isHardwareAccelerated())) {
            if (q59Var2.I1 == null) {
                q59Var2.I1 = xl1.d("qrBg");
                RenderNode d = xl1.d("qrBlur");
                q59Var2.J1 = d;
                float O = pl.O(17.6f) / 9.0f;
                Shader.TileMode tileMode = Shader.TileMode.CLAMP;
                vy.x(d, O);
            }
            q59Var2.z(vy.c(width, height, q59Var2.I1), width, height);
            vy.m(q59Var2.I1);
            if (q59Var2.K1 != 1) {
                q59Var2.K1 = 1;
                Object obj = q59Var2.J1;
                float max3 = Math.max(f2, pl.O(fArr[2]) / 9.0f);
                Shader.TileMode tileMode2 = Shader.TileMode.CLAMP;
                vy.x(obj, max3);
            }
            Canvas c = vy.c((width + 8) / 9, (height + 8) / 9, q59Var2.J1);
            c.scale(0.11111111f, 0.11111111f);
            vy.j(c, q59Var2.I1);
            vy.m(q59Var2.J1);
            vy.j(canvas, q59Var2.I1);
        } else {
            q59Var2.z(canvas, width, height);
        }
        q59Var2.A(canvas, width);
        q59Var2.S4 = q59Var2.R4 < 1.0f ? Utilities.l(q59Var2.V4) : 1.0f;
        float currentActionBarHeight = (a.getCurrentActionBarHeight() / 2.0f) + q59Var2.v3;
        RectF rectF = q59Var2.h7;
        rectF.set(pl.M(29.0f) - pl.M(20.0f), currentActionBarHeight - pl.M(20.0f), pl.M(20.0f) + pl.M(29.0f), pl.M(20.0f) + currentActionBarHeight);
        float T = q59Var2.T(q59Var2.S4);
        canvas.save();
        canvas.scale(T, T, rectF.centerX(), rectF.centerY());
        q59Var2.J(canvas, rectF, pl.M(20.0f), 1.0f);
        q59Var2.M(canvas, 3, rectF, false);
        ee0 ee0Var = q59Var2.Y1;
        ee0Var.a(-1);
        canvas.save();
        ep9.m(pl.M(24.0f), 2.0f, currentActionBarHeight, rectF.centerX() - (pl.M(24.0f) / 2.0f), canvas);
        ee0Var.draw(canvas);
        canvas.restore();
        canvas.restore();
        if (q59Var2.m7) {
            i2 = width;
            i3 = height;
            gj4Var = gj4Var3;
            f9 = 14.0f;
        } else {
            float M = pl.M(14.0f);
            Paint paint = q59Var2.W1;
            paint.setTextSize(M);
            float M2 = pl.M(6.0f) + pl.M(20.0f) + pl.M(12.0f);
            f9 = 14.0f;
            String str = q59Var2.X1;
            RectF rectF2 = q59Var2.k7;
            rectF2.set((q59Var2.getWidth() - pl.M(9.0f)) - ((paint.measureText(str) + M2) + pl.M(14.0f)), currentActionBarHeight - pl.M(20.0f), q59Var2.getWidth() - pl.M(9.0f), pl.M(20.0f) + currentActionBarHeight);
            canvas.save();
            canvas.scale(T, T, rectF2.centerX(), rectF2.centerY());
            q59Var2.J(canvas, rectF2, pl.M(20.0f), 1.0f);
            q59Var2.M(canvas, 5, rectF2, false);
            gj4Var = gj4Var3;
            i2 = width;
            i3 = height;
            q59Var2.o0(canvas, q59Var2.P1, rectF2.left + pl.M(12.0f) + pl.M(10.0f), currentActionBarHeight, pl.M(20.0f), 1.0f);
            paint.setColor(-1);
            Paint.FontMetrics fontMetrics = paint.getFontMetrics();
            canvas.drawText(str, rectF2.left + pl.M(12.0f) + pl.M(20.0f) + pl.M(6.0f), zt2.B(fontMetrics.ascent, fontMetrics.descent, 2.0f, currentActionBarHeight), paint);
            canvas.restore();
        }
        float l5 = 1.0f - Utilities.l(q59Var2.g1 * 2.2f);
        long currentAnimationTimeMillis5 = AnimationUtils.currentAnimationTimeMillis();
        boolean z6 = q59Var2.m1 > 0.5f;
        if (z6 != q59Var2.n7) {
            q59Var2.n7 = z6;
            q59Var2.p7 = q59Var2.o7;
            q59Var2.q7 = currentAnimationTimeMillis5;
        }
        float l6 = Utilities.l((currentAnimationTimeMillis5 - q59Var2.q7) / 220.0f);
        float f39 = q59Var2.p7;
        if (z6) {
            T1 = pl.T1(f39, 0.0f, l6 * l6);
            f10 = 1.0f;
        } else {
            f10 = 1.0f;
            T1 = pl.T1(f39, 1.0f, Math.min(1.0f, S(l6, 0.6f)));
        }
        q59Var2.o7 = T1;
        if (l6 < f10) {
            q59Var2.invalidate();
        }
        float l7 = Utilities.l(Utilities.l(q59Var2.o7) * 2.0f);
        float T15 = pl.T1(0.6f, f10, q59Var2.o7);
        boolean z7 = z6 || (q59Var2.w0 && q59Var2.x0);
        if (z7 != q59Var2.r7) {
            q59Var2.r7 = z7;
            q59Var2.t7 = q59Var2.s7;
            q59Var2.u7 = currentAnimationTimeMillis5;
        }
        int i6 = i2;
        float l8 = Utilities.l((currentAnimationTimeMillis5 - q59Var2.u7) / 220.0f);
        float f40 = q59Var2.t7;
        if (z7) {
            T12 = pl.T1(f40, 0.0f, l8 * l8);
            f11 = 0.6f;
            f12 = 1.0f;
        } else {
            f11 = 0.6f;
            f12 = 1.0f;
            T12 = pl.T1(f40, 1.0f, Math.min(1.0f, S(l8, 0.6f)));
        }
        q59Var2.s7 = T12;
        if (l8 < f12) {
            q59Var2.invalidate();
        }
        float T16 = pl.T1(f11, f12, q59Var2.s7);
        float min4 = Math.min(l5, Utilities.l(Utilities.l(q59Var2.s7) * 2.0f));
        boolean z8 = q59Var2.g1 <= 0.001f;
        if (min4 > 0.0f || l5 > 0.0f || z8) {
            float height2 = (q59Var2.getHeight() - q59Var2.w3) - pl.M(40.0f);
            int width2 = q59Var2.getWidth();
            int M3 = pl.M(20.0f);
            float M4 = pl.M(42.0f) - M3;
            float f41 = M3;
            float f42 = height2 - f41;
            float M5 = pl.M(42.0f) + M3;
            boolean z9 = z8;
            float f43 = height2 + f41;
            gj4Var2 = gj4Var;
            RectF rectF3 = q59Var2.i7;
            rectF3.set(M4, f42, M5, f43);
            float x = x07.x(42.0f, width2, M3);
            float A = a10.A(42.0f, width2, M3);
            RectF rectF4 = q59Var2.j7;
            rectF4.set(x, f42, A, f43);
            float f44 = width2 / 2.0f;
            RectF rectF5 = q59Var2.l7;
            rectF5.set(f44 - pl.M(72.0f), height2 - pl.M(20.0f), f44 + pl.M(72.0f), pl.M(20.0f) + height2);
            float T2 = q59Var2.T(q59Var2.S4) * pl.T1(0.6f, 1.0f, l5);
            if (min4 > 0.0f) {
                canvas.save();
                float f45 = T2 * T16;
                canvas.scale(f45, f45, rectF3.centerX(), height2);
                q59Var2.J(canvas, rectF3, pl.M(20.0f), min4);
                q59Var2.M(canvas, 4, rectF3, false);
                f13 = height2;
                q59Var2.o0(canvas, q59Var2.N1, rectF3.centerX(), f13, pl.M(22.0f), min4);
                canvas.restore();
                canvas.save();
                float f46 = T2 * T15;
                canvas.scale(f46, f46, rectF4.centerX(), f13);
                q59Var2.J(canvas, rectF4, pl.M(20.0f), min4);
                q59Var2.M(canvas, 11, rectF4, false);
                q59Var2.o0(canvas, q59Var2.O1, rectF4.centerX(), f13, pl.M(24.0f), min4);
                canvas.restore();
            } else {
                f13 = height2;
            }
            if (z9 && l7 > 0.0f && q59Var2.a) {
                float T3 = q59Var2.T(q59Var2.S4) * T15;
                canvas.save();
                canvas.scale(T3, T3, rectF5.centerX(), rectF5.centerY());
                q59Var2.J(canvas, rectF5, pl.M(20.0f), l7);
                float width3 = rectF5.width() / 3.0f;
                canvas.save();
                q59Var2.F1.rewind();
                q59Var2.F1.addRoundRect(rectF5, pl.M(20.0f), pl.M(20.0f), Path.Direction.CW);
                canvas.clipPath(q59Var2.F1);
                int i7 = 0;
                while (i7 < 3) {
                    float f47 = rectF5.left;
                    float f48 = (i7 * width3) + f47;
                    float f49 = rectF5.top;
                    int i8 = i7 + 1;
                    float f50 = (i8 * width3) + f47;
                    float f51 = rectF5.bottom;
                    RectF rectF6 = q59Var2.d7;
                    rectF6.set(f48, f49, f50, f51);
                    q59Var2.M(canvas, i7 + 6, rectF6, false);
                    i7 = i8;
                }
                canvas.restore();
                int i9 = 0;
                while (i9 < 3) {
                    float f52 = l7;
                    q59Var2.o0(canvas, q59Var2.g7[i9], ep9.u(i9, 0.5f, width3, rectF5.left), f13, pl.M(i9 == 1 ? 24.5f : 22.0f), f52);
                    i9++;
                    l7 = f52;
                    q59Var2 = q59Var2;
                }
                q59Var = q59Var2;
                canvas.restore();
            } else {
                q59Var = q59Var2;
            }
        } else {
            q59Var = q59Var2;
            gj4Var2 = gj4Var;
        }
        if (q59Var.l1 > 0.001f) {
            K(canvas);
            i4 = i6;
        } else {
            if (q59Var.B8 != 0) {
                float currentAnimationTimeMillis6 = (AnimationUtils.currentAnimationTimeMillis() - q59Var.B8) / f;
                if (currentAnimationTimeMillis6 <= 0.45f) {
                    f14 = ((float) Math.sin((currentAnimationTimeMillis6 * 6.283185307179586d) / 0.17000000178813934d)) * ((float) Math.exp((-currentAnimationTimeMillis6) / 0.11f)) * 0.07f;
                    float T4 = q59Var.T(q59Var.R4 >= 1.0f ? Utilities.l(q59Var.V4) : 1.0f) * j(q59Var.o2, 0.06f, 0.02f);
                    if (q59Var.s2 > 0 || q59Var.w0) {
                        f15 = 1.0f;
                    } else {
                        float currentAnimationTimeMillis7 = (AnimationUtils.currentAnimationTimeMillis() - q59Var.s2) / 180.0f;
                        f15 = 1.0f;
                        if (currentAnimationTimeMillis7 < 1.0f) {
                            T4 *= (((float) Math.sin(currentAnimationTimeMillis7 * 3.141592653589793d)) * 0.04f) + 1.0f;
                            q59Var.invalidate();
                        }
                    }
                    z = f14 == 0.0f || T4 != f15;
                    if (z) {
                        canvas.save();
                        float f53 = ((f14 * 0.5f) + f15) * T4;
                        float f54 = (f15 - f14) * T4;
                        RectF rectF7 = q59Var.K5;
                        canvas.scale(f53, f54, rectF7.centerX(), rectF7.centerY());
                    }
                    i4 = i6;
                    q59Var.B(canvas, i4);
                    if (z) {
                        canvas.restore();
                    }
                }
            }
            f14 = 0.0f;
            float T42 = q59Var.T(q59Var.R4 >= 1.0f ? Utilities.l(q59Var.V4) : 1.0f) * j(q59Var.o2, 0.06f, 0.02f);
            if (q59Var.s2 > 0) {
            }
            f15 = 1.0f;
            if (f14 == 0.0f) {
            }
            if (z) {
            }
            i4 = i6;
            q59Var.B(canvas, i4);
            if (z) {
            }
        }
        q59Var.N(canvas, i4, i3);
        long currentAnimationTimeMillis8 = AnimationUtils.currentAnimationTimeMillis();
        if (q59Var.f9 == 0 && q59Var.O8 && q59Var.V8 != null && q59Var.h1 == 0.0f && q59Var.g1 > 0.001f) {
            RectF rectF8 = q59Var.M8;
            if (!rectF8.isEmpty()) {
                q59Var.f9 = currentAnimationTimeMillis8;
                q59Var.g9 = rectF8.centerY();
                q59Var.n1 = null;
                j2 = 0;
                q59Var.v1 = 0L;
                if (q59Var.f9 == j2) {
                    float f55 = (currentAnimationTimeMillis8 - r4) / 140.0f;
                    if (f55 >= 1.0f) {
                        z2 = false;
                        j3 = 0;
                    } else if (q59Var.V8 == null) {
                        j3 = 0;
                        z2 = false;
                    } else {
                        q59Var.invalidate();
                        float f56 = i4;
                        canvas.saveLayerAlpha(0.0f, 0.0f, f56, i3, (int) ((1.0f - f55) * 255.0f));
                        float f57 = 1.0f - (f55 * 0.08f);
                        canvas.scale(f57, f57, f56 / 2.0f, q59Var.g9);
                        q59Var.h9 = true;
                        q59Var.R(canvas, i4, currentTimeMillis);
                        q59Var.h9 = false;
                        canvas.restore();
                    }
                    q59Var.f9 = j3;
                    q59Var.O8 = z2;
                    q59Var.V8 = null;
                } else {
                    q59Var.R(canvas, i4, currentTimeMillis);
                }
                if (gj4Var2 != null) {
                    c59 c59Var = (c59) gj4Var2.b;
                    boolean z10 = q59Var.g1 > 0.01f && q59Var.z7 > 0.004f && q59Var.i1 == 1;
                    float M6 = ((1.0f - q59Var.z7) * pl.M(f9)) + (q59Var.a1() - q59Var.b1()) + pl.M(8.0f);
                    float f58 = q59Var.z7;
                    RectF rectF9 = q59Var.J7;
                    RectF rectF10 = q59Var.A7;
                    boolean z11 = z10 && !rectF10.equals(rectF9);
                    o59 o59Var2 = q59Var.n;
                    int i10 = o59Var2 != null ? o59Var2.b : 0;
                    boolean z12 = z10 && i10 != q59Var.I7;
                    if (z10 != q59Var.H7 || z11 || z12 || (z10 && (Math.abs(M6 - q59Var.F7) > 0.5f || Math.abs(f58 - q59Var.G7) > 0.01f))) {
                        q59Var.I7 = i10;
                        rectF9.set(rectF10);
                        q59Var.H7 = z10;
                        q59Var.F7 = M6;
                        q59Var.G7 = f58;
                        c59Var.g0(M6, f58, z10);
                        q59Var.getWidth();
                        q59Var.a1();
                        float f59 = rectF10.left;
                        float f60 = rectF10.top;
                        float f61 = rectF10.right;
                        float f62 = rectF10.bottom;
                        float min5 = Math.min(rectF10.height() / 2.0f, pl.W1(Utilities.l(q59Var.g1), pl.M(20.0f), pl.M(28.17f)));
                        c59Var.n = f59;
                        c59Var.r = f60;
                        c59Var.s = f61;
                        c59Var.w = f62;
                        c59Var.x = min5;
                        if (c59Var.h != null) {
                            float min6 = Math.min(r1.getHeight(), c59Var.w - (c59Var.h.getTranslationY() + c59Var.h.getTop()));
                            r04 r04Var = c59Var.y;
                            if (r04Var != null) {
                                r04Var.H = min6;
                            }
                            c59Var.L = min6;
                            if (r04Var != null) {
                                r04Var.V = c59Var.s - r04Var.getLeft();
                            }
                            h49 h49Var = c59Var.a0;
                            if (h49Var != null) {
                                h49Var.invalidate();
                            }
                            c59Var.h.invalidateOutline();
                        }
                        r04 r04Var2 = c59Var.y;
                        if (r04Var2 != null) {
                            r04Var2.invalidateOutline();
                        }
                    }
                }
                q59Var.invalidate();
                q59Var.X2 = false;
                if (q59Var.T4) {
                    q59Var.W2++;
                    return;
                }
                return;
            }
        }
        j2 = 0;
        if (q59Var.f9 == j2) {
        }
        if (gj4Var2 != null) {
        }
        q59Var.invalidate();
        q59Var.X2 = false;
        if (q59Var.T4) {
        }
    }

    @Override // android.view.View
    public final void onLayout(boolean z, int i, int i2, int i3, int i4) {
        int top;
        super.onLayout(z, i, i2, i3, i4);
        int i5 = pl.m;
        View view = this;
        int i6 = 0;
        while (true) {
            top = view.getTop() + i6;
            if (!(view.getParent() instanceof View)) {
                break;
            }
            view = (View) view.getParent();
            i6 = top - view.getScrollY();
        }
        this.v3 = Math.max(Math.max(0, i5 - top), (pl.M(20.0f) + pl.M(9.0f)) - (a.getCurrentActionBarHeight() / 2));
        int height = getRootView().getHeight();
        View view2 = this;
        int i7 = 0;
        while (true) {
            int top2 = view2.getTop() + i7;
            if (!(view2.getParent() instanceof View)) {
                this.w3 = a10.d(20.0f, pl.M(22.0f), Math.max(0, pl.n - (height - (getHeight() + top2))));
                return;
            }
            view2 = (View) view2.getParent();
            i7 = top2 - view2.getScrollY();
        }
    }

    @Override // android.view.View
    public final void onSizeChanged(int i, int i2, int i3, int i4) {
        if (i > 0 && i2 > 0) {
            float M = pl.M(12.0f);
            int ceil = ((int) Math.ceil(i / M)) + 1;
            int ceil2 = ((int) Math.ceil(i2 / M)) + 1;
            Bitmap bitmap = this.B3;
            if (bitmap == null || bitmap.getWidth() != ceil || this.B3.getHeight() != ceil2) {
                this.B3 = Bitmap.createBitmap(ceil, ceil2, Bitmap.Config.ARGB_8888);
                this.C3 = new int[ceil * ceil2];
            }
        }
        super.onSizeChanged(i, i2, i3, i4);
    }

    /* JADX WARN: Removed duplicated region for block: B:379:0x07b4  */
    /* JADX WARN: Removed duplicated region for block: B:386:0x07e4  */
    /* JADX WARN: Removed duplicated region for block: B:393:0x07fa  */
    /* JADX WARN: Removed duplicated region for block: B:399:0x089c  */
    /* JADX WARN: Removed duplicated region for block: B:414:0x0816  */
    @Override // android.view.View
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final boolean onTouchEvent(MotionEvent motionEvent) {
        boolean z;
        float f;
        int i;
        int width;
        boolean z2;
        float f2;
        o59 o59Var;
        boolean z3;
        g59 g59Var;
        VelocityTracker velocityTracker;
        RippleDrawable rippleDrawable;
        float x = motionEvent.getX();
        float y = motionEvent.getY();
        if (motionEvent.getActionMasked() == 0) {
            this.s1 = n0(x, y);
        }
        boolean z4 = this.s1;
        gj4 gj4Var = this.c;
        if (z4) {
            if (motionEvent.getActionMasked() == 1) {
                this.s1 = false;
                if (n0(x, y)) {
                    this.v1 = 0L;
                    invalidate();
                    if (gj4Var != null) {
                        ((c59) gj4Var.b).presentFragment(new PremiumPreviewFragment(0, "qr_emoji"));
                        return true;
                    }
                }
            } else if (motionEvent.getActionMasked() == 3) {
                this.s1 = false;
                return true;
            }
            return true;
        }
        int actionMasked = motionEvent.getActionMasked();
        ArrayList arrayList = this.w1;
        RectF rectF = this.a8;
        RectF rectF2 = this.j7;
        RectF rectF3 = this.i7;
        RectF rectF4 = this.K5;
        RectF rectF5 = this.h7;
        RectF[] rectFArr = this.z8;
        RectF rectF6 = this.k7;
        RectF rectF7 = this.l7;
        OverScroller overScroller = this.l9;
        j59 j59Var = this.q9;
        RectF rectF8 = this.v7;
        if (actionMasked != 0) {
            ViewConfiguration viewConfiguration = this.m9;
            if (actionMasked == 1) {
                removeCallbacks(j59Var);
                Q0();
                S0();
                if (this.S) {
                    this.S = false;
                    if (this.T) {
                        this.l0.addMovement(motionEvent);
                        this.l0.computeCurrentVelocity(1000);
                        float xVelocity = this.l0.getXVelocity();
                        float yVelocity = this.l0.getYVelocity();
                        float hypot = (float) Math.hypot(xVelocity, yVelocity);
                        float M = pl.M(1.0f) * 2600.0f;
                        if (hypot > M) {
                            float f3 = M / hypot;
                            xVelocity *= f3;
                            yVelocity *= f3;
                        }
                        this.b0 = this.O;
                        this.c0 = this.P;
                        this.d0 = xVelocity;
                        this.e0 = yVelocity;
                        this.W = AnimationUtils.currentAnimationTimeMillis();
                        this.U = true;
                        R0();
                        return true;
                    }
                    R0();
                }
                if (this.p9 && (velocityTracker = this.n9) != null) {
                    velocityTracker.addMovement(motionEvent);
                    this.n9.computeCurrentVelocity(1000, viewConfiguration.getScaledMaximumFlingVelocity());
                    float yVelocity2 = this.n9.getYVelocity();
                    int z0 = (int) z0();
                    if (Math.abs(yVelocity2) > viewConfiguration.getScaledMinimumFlingVelocity() && z0 > 0) {
                        overScroller.fling(0, Math.round(this.k1), 0, Math.round(-yVelocity2), 0, 0, 0, z0);
                        invalidate();
                    }
                }
                if (!this.p9 && !this.o9 && Math.hypot(x - this.i9, y - this.j9) < pl.M(10.0f)) {
                    if (this.m7 || !m0(x, y, rectF6)) {
                        if (this.l1 <= 0.5f) {
                            if (m0(x, y, rectF5)) {
                                if (this.g1 > 0.5f) {
                                    this.h1 = 0.0f;
                                    return true;
                                }
                                if (gj4Var != null) {
                                    ((c59) gj4Var.b).finishFragment();
                                    return true;
                                }
                            } else if (!this.L0 || !m0(x, y, rectF4)) {
                                if (this.g1 > 0.5f) {
                                    if (y < rectF8.top) {
                                        z2 = true;
                                        f2 = 0.0f;
                                    } else if (y > rectF8.bottom) {
                                        f2 = 0.0f;
                                        z2 = true;
                                    } else if (this.i1 == 1) {
                                        int i2 = 0;
                                        while (true) {
                                            ArrayList arrayList2 = this.J;
                                            if (i2 >= arrayList2.size()) {
                                                break;
                                            }
                                            if (this.E7[i2].contains(x, y)) {
                                                arrayList2.remove(i2);
                                                c();
                                                i0();
                                                return true;
                                            }
                                            i2++;
                                        }
                                    } else {
                                        getWidth();
                                        float M2 = (this.k1 + y) - (pl.M(4.0f) + rectF8.top);
                                        if (M2 >= 0.0f) {
                                            float M3 = x - (rectF8.left + pl.M(4.0f));
                                            float width2 = rectF8.width() - pl.M(8.0f);
                                            if (M3 >= 0.0f && M3 < width2) {
                                                int i3 = this.i1;
                                                if (i3 == 2) {
                                                    if (!h0()) {
                                                        float f4 = width2 / 3.0f;
                                                        float f0 = width2 / f0();
                                                        if (M2 >= 0.0f) {
                                                            int f02 = (f0() * ((int) ((M2 - 0.0f) / f4))) + ((int) (M3 / f0));
                                                            if (f02 >= 0 && f02 < arrayList.size()) {
                                                                long currentAnimationTimeMillis = AnimationUtils.currentAnimationTimeMillis();
                                                                this.T7 = currentAnimationTimeMillis;
                                                                n59 n59Var = this.G;
                                                                if (n59Var.a == 2 && n59Var.q == f02) {
                                                                    this.U7 = currentAnimationTimeMillis;
                                                                    this.R7 = -1;
                                                                    this.P7 = 0.0f;
                                                                    setSceneFromCard(t(this.N7));
                                                                    setPattern(W());
                                                                    B0();
                                                                    return true;
                                                                }
                                                                int i4 = this.M7;
                                                                if (i4 >= 0 && i4 != f02 && this.P7 > 0.5f) {
                                                                    this.R7 = i4;
                                                                    this.U7 = currentAnimationTimeMillis;
                                                                }
                                                                this.M7 = f02;
                                                                this.O7 = 0.0f;
                                                                this.P7 = 1.0f;
                                                                I0(getWidth() / 2.0f, (l() / 2.0f) + m(), f02);
                                                                B0();
                                                                return true;
                                                            }
                                                        }
                                                    } else if (rectF.contains(x, y)) {
                                                        i0();
                                                        if (gj4Var != null) {
                                                            ((c59) gj4Var.b).e0();
                                                            return true;
                                                        }
                                                    }
                                                } else if (i3 == 0) {
                                                    float f5 = width2 / 6.0f;
                                                    int i5 = (((int) (M2 / f5)) * 6) + ((int) (M3 / f5));
                                                    if (i5 >= 0 && i5 < le0.b.length) {
                                                        int c = le0.c(i5);
                                                        int i6 = G9;
                                                        if (c != i6 || (o59Var = this.n) == null || o59Var.a != 0 || o59Var.f != i6 || this.G.a != 0) {
                                                            int c2 = le0.c(i5);
                                                            this.N7 = c2;
                                                            boolean z5 = this.G.a == 2;
                                                            if (z5) {
                                                                this.U7 = AnimationUtils.currentAnimationTimeMillis();
                                                                this.R7 = -1;
                                                                this.P7 = 0.0f;
                                                            }
                                                            setSceneFromCard(t(c2));
                                                            if (z5) {
                                                                setPattern(W());
                                                            }
                                                            B0();
                                                            return true;
                                                        }
                                                    }
                                                }
                                            }
                                        }
                                    }
                                    this.h1 = f2;
                                    return z2;
                                }
                                if (this.a && m0(x, y, rectF7)) {
                                    int max = Math.max(0, Math.min(2, (int) ((x - rectF7.left) / (rectF7.width() / 3.0f))));
                                    if (this.m1 <= 0.0f && this.l1 <= 0.05f) {
                                        F0(max);
                                        return true;
                                    }
                                    this.m1 = 0.0f;
                                    i0();
                                    postDelayed(new h59(this, max, (byte) 2), 200L);
                                    return true;
                                }
                                if (this.r7 || !m0(x, y, rectF3)) {
                                    if (!this.r7 && m0(x, y, rectF2) && gj4Var != null) {
                                        ((c59) gj4Var.b).h0();
                                        return true;
                                    }
                                } else if (gj4Var != null) {
                                    ((c59) gj4Var.b).i0(getCurrentLink());
                                    return true;
                                }
                            } else if (this.L0) {
                                if (this.w0) {
                                    this.y0 = this.x0;
                                    this.m1 = 1.0f;
                                    l0();
                                    i0();
                                    return true;
                                }
                                this.w0 = true;
                                this.s2 = 0L;
                                this.x0 = true;
                                this.B0 = true;
                                this.A0 = System.currentTimeMillis() + 60000;
                                this.D0 = this.C0;
                                this.E0 = 1.0f;
                                this.F0 = System.currentTimeMillis();
                                this.G0 = false;
                                this.e1 = true;
                                this.o2 = AnimationUtils.currentAnimationTimeMillis();
                                this.q2 = System.currentTimeMillis() + 340;
                                this.e = null;
                                this.v0 = null;
                                this.B2 = null;
                                t1(false);
                                d1(R.drawable.msg_recent, a0(), null);
                                i0();
                                if (gj4Var != null) {
                                    gj4Var.S(1);
                                    return true;
                                }
                            }
                            return true;
                        }
                        int i7 = 0;
                        while (true) {
                            if (i7 >= 3) {
                                this.m1 = 0.0f;
                                if (rectF7.contains(x, y)) {
                                    int max2 = Math.max(0, Math.min(2, (int) ((x - rectF7.left) / (rectF7.width() / 3.0f))));
                                    i0();
                                    postDelayed(new h59(this, max2, (byte) 1), 200L);
                                    return true;
                                }
                            } else if (rectFArr[i7].contains(x, y)) {
                                this.m1 = 0.0f;
                                if (i7 == 0) {
                                    if (this.x0) {
                                        this.B0 = true;
                                        this.A0 = System.currentTimeMillis() + 60000;
                                    }
                                    this.C2 = -1;
                                    if (gj4Var == null || (g59Var = ((c59) gj4Var.b).e) == null) {
                                        z3 = true;
                                    } else {
                                        z3 = true;
                                        g59Var.n(true, g59Var.d == 1);
                                    }
                                    t1(z3);
                                    if (this.x0) {
                                        d1(R.drawable.msg_recent, a0(), null);
                                    } else {
                                        d1(R.drawable.msg_retry, qf6.M0(2131746191, null), null);
                                    }
                                    i0();
                                    return true;
                                }
                                if (i7 != 1) {
                                    U0(qf6.M0(2131746192, null));
                                    return true;
                                }
                                boolean z6 = this.x0;
                                this.x0 = !z6;
                                if (z6) {
                                    this.B0 = false;
                                } else {
                                    this.B0 = true;
                                    this.A0 = System.currentTimeMillis() + 60000;
                                }
                                this.C2 = -1;
                                t1(true);
                                d1(R.drawable.msg_recent, this.x0 ? a0() : qf6.M0(2131746190, null), null);
                                if (gj4Var != null) {
                                    gj4Var.S(this.x0 ? 1 : 2);
                                    return true;
                                }
                            } else {
                                i7++;
                            }
                        }
                    } else {
                        if (this.g1 > 0.001f) {
                            this.h1 = 0.0f;
                            invalidate();
                            return true;
                        }
                        if (gj4Var != null) {
                            c59 c59Var = (c59) gj4Var.b;
                            if (c59Var.getParentActivity() != null) {
                                if (c59Var.getParentActivity().checkSelfPermission("android.permission.CAMERA") != 0) {
                                    c59Var.getParentActivity().requestPermissions(new String[]{"android.permission.CAMERA"}, 34);
                                    return true;
                                }
                                c59Var.f0();
                                return true;
                            }
                        }
                    }
                }
            } else if (actionMasked != 2) {
                if (actionMasked != 3) {
                    return super.onTouchEvent(motionEvent);
                }
                removeCallbacks(j59Var);
                Q0();
                S0();
                if (this.S) {
                    this.S = false;
                    R0();
                    return true;
                }
            } else if (this.S) {
                this.l0.addMovement(motionEvent);
                float f6 = x - this.i9;
                float f7 = y - this.j9;
                if (!this.T && Math.hypot(f6, f7) > pl.M(8.0f)) {
                    this.T = true;
                }
                if (this.T) {
                    this.O = this.Q + f6;
                    this.P = this.R + f7;
                    this.f0 = (getWidth() * 0.32f * ((float) Math.tanh((f6 / Math.max(1.0f, r4)) * 2.5f))) + this.h0;
                    this.g0 = (0.32f * getHeight() * ((float) Math.tanh((f7 / Math.max(1.0f, r2)) * 2.5f))) + this.i0;
                    return true;
                }
            } else {
                int i8 = this.s9;
                if (i8 >= 0 && (rippleDrawable = this.r9[i8]) != null) {
                    rippleDrawable.setHotspot(x, y);
                }
                if (this.s9 >= 0 && Math.hypot(x - this.i9, y - this.j9) > pl.M(10.0f)) {
                    Q0();
                }
                if (Math.hypot(x - this.i9, y - this.j9) > pl.M(10.0f)) {
                    S0();
                }
                VelocityTracker velocityTracker2 = this.n9;
                if (velocityTracker2 != null) {
                    velocityTracker2.addMovement(motionEvent);
                }
                if (!this.p9 && this.g1 > 0.5f) {
                    float f8 = this.j9;
                    if (f8 > rectF8.top && Math.abs(y - f8) > viewConfiguration.getScaledTouchSlop()) {
                        this.p9 = true;
                        removeCallbacks(j59Var);
                        this.j9 = y;
                        this.k9 = this.k1;
                    }
                }
                if (this.p9) {
                    this.k1 = Math.max(0.0f, Math.min(z0(), this.k9 - (y - this.j9)));
                    return true;
                }
            }
        } else {
            boolean isFinished = overScroller.isFinished();
            this.o9 = !isFinished;
            if (!isFinished) {
                overScroller.forceFinished(true);
                invalidate();
            }
            this.i9 = x;
            this.j9 = y;
            this.k9 = this.k1;
            this.p9 = false;
            VelocityTracker velocityTracker3 = this.n9;
            if (velocityTracker3 == null) {
                this.n9 = VelocityTracker.obtain();
            } else {
                velocityTracker3.clear();
            }
            this.n9.addMovement(motionEvent);
            if (this.g1 < 0.5f && this.l1 < 0.5f) {
                float width3 = getWidth() * 0.745f;
                float width4 = (getWidth() - width3) / 2.0f;
                float m = m();
                if ((x <= width4 || x >= width4 + width3 || y <= m || y >= l() + m) && ((!this.L0 || !m0(x, y, rectF4)) && !m0(x, y, rectF5) && ((this.r7 || (!m0(x, y, rectF3) && !m0(x, y, rectF2))) && !m0(x, y, rectF6) && !m0(x, y, rectF7)))) {
                    z = true;
                    this.S = z;
                    if (this.g1 > 0.5f && this.i1 == 2) {
                        int f03 = f0();
                        float M4 = x - (rectF8.left + pl.M(4.0f));
                        float M5 = ((this.k1 + y) - (pl.M(4.0f) + rectF8.top)) - 0.0f;
                        width = (M4 >= 0.0f || M5 < 0.0f || h0()) ? -1 : ((int) (M4 / ((rectF8.width() - pl.M(8.0f)) / f03))) + (((int) (M5 / ((rectF8.width() - pl.M(8.0f)) / 3.0f))) * f03);
                        if (width >= 0 && width < arrayList.size()) {
                            this.Q7 = width;
                            this.S7 = AnimationUtils.currentAnimationTimeMillis();
                        }
                    }
                    if (this.g1 > 0.5f || this.i1 != 0 || y <= rectF8.top) {
                        f = 0.0f;
                    } else {
                        float M6 = x - (rectF8.left + pl.M(4.0f));
                        float M7 = (this.k1 + y) - (pl.M(4.0f) + rectF8.top);
                        float width5 = (rectF8.width() - pl.M(8.0f)) / 6.0f;
                        f = 0.0f;
                        int i9 = (M6 < 0.0f || M7 < 0.0f || M6 >= 6.0f * width5) ? -1 : ((int) (M6 / width5)) + (((int) (M7 / width5)) * 6);
                        if (i9 >= 0 && i9 < le0.b.length) {
                            this.W7 = i9;
                            this.X7 = AnimationUtils.currentAnimationTimeMillis();
                            invalidate();
                        }
                    }
                    this.T = false;
                    if (this.S) {
                        this.U = false;
                        this.V = false;
                        this.Q = this.O;
                        this.R = this.P;
                        this.h0 = this.f0;
                        this.i0 = this.g0;
                        VelocityTracker velocityTracker4 = this.l0;
                        if (velocityTracker4 == null) {
                            this.l0 = VelocityTracker.obtain();
                        } else {
                            velocityTracker4.clear();
                        }
                        this.l0.addMovement(motionEvent);
                    }
                    removeCallbacks(j59Var);
                    if (this.l1 > 0.5f) {
                        for (int i10 = 0; i10 < 3; i10++) {
                            rectFArr[i10].contains(x, y);
                        }
                    }
                    Q0();
                    if (this.l1 <= 0.5f) {
                        if (this.m7 || !m0(x, y, rectF6)) {
                            for (int i11 = 0; i11 < 3; i11++) {
                                if (rectFArr[i11].contains(x, y)) {
                                    i = i11;
                                    break;
                                }
                            }
                            i = -1;
                            if (i >= 0) {
                                long currentAnimationTimeMillis2 = AnimationUtils.currentAnimationTimeMillis();
                                long[] jArr = this.y9;
                                this.A9[i] = jArr[i] != 0 ? this.z9[i] * ((float) Math.exp((-(currentAnimationTimeMillis2 - r6)) / 180.0f)) : f;
                                jArr[i] = 0;
                                this.v9[i] = x;
                                this.w9[i] = y;
                                this.x9[i] = currentAnimationTimeMillis2;
                                this.s9 = i;
                                invalidate();
                                return true;
                            }
                        }
                        i = 5;
                        if (i >= 0) {
                        }
                    } else {
                        if (m0(x, y, rectF5)) {
                            i = 3;
                        } else {
                            if (this.m7 || !m0(x, y, rectF6)) {
                                if (this.L0 && m0(x, y, rectF4)) {
                                    i = 9;
                                } else {
                                    if (this.g1 < 0.5f) {
                                        if (!this.r7 && m0(x, y, rectF3)) {
                                            i = 4;
                                        } else if (!this.r7 && m0(x, y, rectF2)) {
                                            i = 11;
                                        } else if (this.a && m0(x, y, rectF7)) {
                                            i = Math.max(0, Math.min(2, (int) ((x - rectF7.left) / (rectF7.width() / 3.0f)))) + 6;
                                        }
                                    }
                                    if (this.g1 > 0.5f && this.i1 == 2 && h0() && m0(x, y, rectF)) {
                                        i = 10;
                                    }
                                    i = -1;
                                }
                            }
                            i = 5;
                        }
                        if (i >= 0) {
                        }
                    }
                }
            }
            z = false;
            this.S = z;
            if (this.g1 > 0.5f) {
                int f032 = f0();
                float M42 = x - (rectF8.left + pl.M(4.0f));
                float M52 = ((this.k1 + y) - (pl.M(4.0f) + rectF8.top)) - 0.0f;
                if (M42 >= 0.0f) {
                }
                if (width >= 0) {
                    this.Q7 = width;
                    this.S7 = AnimationUtils.currentAnimationTimeMillis();
                }
            }
            if (this.g1 > 0.5f) {
            }
            f = 0.0f;
            this.T = false;
            if (this.S) {
            }
            removeCallbacks(j59Var);
            if (this.l1 > 0.5f) {
            }
            Q0();
            if (this.l1 <= 0.5f) {
            }
        }
        return true;
    }

    public final void p(float f, float f2, float f3) {
        float M;
        float nextFloat;
        float f4;
        float f5;
        int i = this.d1;
        if (i >= 320) {
            return;
        }
        this.d1 = i + 1;
        Random random = this.f1;
        float nextFloat2 = random.nextFloat();
        int i2 = nextFloat2 < 0.65f ? 0 : nextFloat2 < 0.9f ? 1 : 2;
        byte[] bArr = this.b1;
        bArr[i] = (byte) i2;
        this.c1[i] = false;
        this.N0[i] = ((random.nextFloat() - 0.5f) * pl.M(4.0f)) + f;
        this.O0[i] = f2;
        byte b = bArr[i];
        if (b == 0) {
            M = pl.M(1.4f);
            nextFloat = random.nextFloat();
            f4 = 1.6f;
        } else {
            if (b == 1) {
                f5 = dq1.f(0.7f, random.nextFloat(), pl.O(0.7f));
                this.T0[i] = f5;
                this.P0[i] = (random.nextFloat() * pl.M(80.0f)) + (-pl.M(30.0f));
                this.Q0[i] = (-pl.M(50.0f)) - (random.nextFloat() * pl.M(100.0f));
                this.R0[i] = Math.max(0.05f, Math.min((random.nextFloat() * 0.2f) + 0.3f, f3));
                this.S0[i] = 0.0f;
                this.U0[i] = random.nextFloat() * 90.0f;
                this.V0[i] = (random.nextFloat() - 0.5f) * 1080.0f;
            }
            M = pl.M(3.0f);
            nextFloat = random.nextFloat();
            f4 = 1.5f;
        }
        f5 = (nextFloat * pl.M(f4)) + M;
        this.T0[i] = f5;
        this.P0[i] = (random.nextFloat() * pl.M(80.0f)) + (-pl.M(30.0f));
        this.Q0[i] = (-pl.M(50.0f)) - (random.nextFloat() * pl.M(100.0f));
        this.R0[i] = Math.max(0.05f, Math.min((random.nextFloat() * 0.2f) + 0.3f, f3));
        this.S0[i] = 0.0f;
        this.U0[i] = random.nextFloat() * 90.0f;
        this.V0[i] = (random.nextFloat() - 0.5f) * 1080.0f;
    }

    public final l79 p1() {
        if (this.b9 == null) {
            l79 l79Var = new l79(R.raw.ic_save_to_gallery, pl.M(28.0f), pl.M(28.0f));
            this.b9 = l79Var;
            l79Var.setColorFilter(new PorterDuffColorFilter(-1, PorterDuff.Mode.SRC_IN));
            this.b9.G(0);
            this.b9.N(this);
            this.b9.F(true);
        }
        return this.b9;
    }

    public final void q(float f, float f2, float f3, float f4, float f5, float f6, float f7, float f8, boolean z, boolean z2) {
        int i = this.d1;
        if (i >= 320) {
            return;
        }
        this.d1 = i + 1;
        this.b1[i] = z ? (byte) 1 : (byte) 0;
        this.c1[i] = true;
        this.N0[i] = f;
        this.O0[i] = f2;
        this.P0[i] = f3;
        this.Q0[i] = f4;
        this.W0[i] = f;
        this.X0[i] = f2;
        this.Y0[i] = f5;
        Random random = this.f1;
        this.Z0[i] = z2 ? op8.e(random, 3.0f, 4.0f) : 0.0f;
        this.a1[i] = random.nextFloat() * 6.2832f;
        this.T0[i] = f6;
        this.R0[i] = f7;
        this.S0[i] = 0.0f;
        this.U0[i] = f8;
        this.V0[i] = 0.0f;
    }

    public final l79 q1() {
        if (this.Z8 == null) {
            l79 l79Var = new l79(R.raw.star_premium_2, pl.M(27.0f), pl.M(27.0f));
            this.Z8 = l79Var;
            l79Var.setColorFilter(new PorterDuffColorFilter(-1, PorterDuff.Mode.SRC_IN));
            this.Z8.G(0);
            this.Z8.N(this);
            this.Z8.F(true);
        }
        return this.Z8;
    }

    public final float r1(String str) {
        int indexOf = str.indexOf(10);
        TextPaint textPaint = this.D1;
        if (indexOf >= 0) {
            return Math.max(textPaint.measureText(str, 0, indexOf), textPaint.measureText(str, indexOf + 1, str.length()));
        }
        if (!s0(str)) {
            return textPaint.measureText(str);
        }
        float textSize = textPaint.getTextSize();
        TextPaint textPaint2 = this.A2;
        textPaint2.setTextSize(textSize);
        return textPaint.measureText(this.z2) + textPaint2.measureText(this.y2) + textPaint.measureText(this.x2);
    }

    public final boolean s0(String str) {
        return str != null && str.equals(this.w2);
    }

    public void setFeeStars(long j) {
        this.L0 = j > 0;
        String a0 = j > 0 ? qf6.a0(null, null, 2131746195, qf6.E(j, ',')) : "";
        int indexOf = a0.indexOf(9733);
        this.J0 = indexOf >= 0 ? a0.substring(0, indexOf) : "";
        if (indexOf >= 0) {
            a0 = a0.substring(indexOf + 1);
        }
        this.K0 = a0;
        if (!this.L0 && this.w0) {
            U0(null);
        }
        invalidate();
    }

    public void setFreeLink(String str) {
        if (TextUtils.equals(this.e, str)) {
            return;
        }
        this.e = str;
        if (str == null) {
            this.v0 = null;
        } else {
            Utilities.e.b(new zo3(str, new i59(this, str, (byte) 1)));
        }
    }

    public void setGiftsOwner(long j) {
        if (this.x1 == j) {
            return;
        }
        this.x1 = j;
        t2b t2bVar = this.k2;
        if (t2bVar != null) {
            t2bVar.f();
        }
        t2b t2bVar2 = new t2b(this.b, j, false);
        this.k2 = t2bVar2;
        t2bVar2.g = 776;
        t2bVar2.e = true;
        t2bVar2.k(true);
        y0();
    }

    public void setImmediateOnOpen(boolean z) {
        this.b2 = z;
    }

    public void setInstantTheme(boolean z) {
        this.h2 = z;
    }

    public void setLinkExpires(long j) {
        long j2 = this.I2;
        if (j2 == j) {
            return;
        }
        if (j2 != 0 && j != 0) {
            i0();
        }
        this.I2 = j;
        this.P2 = -1L;
        invalidate();
    }

    public void setOnPicksChanged(Runnable runnable) {
        this.f2 = runnable;
    }

    public void setReveal(float f) {
        float f2;
        float round;
        float sin;
        this.R4 = f;
        if (this.U4) {
            double d = f * 0.86d;
            if (f >= 1.0f) {
                sin = 1.0f;
            } else {
                double d2 = 4.417382225408931d * d;
                sin = (float) (1.0d - (((Math.sin(d2) * 2.0647416048350564d) + Math.cos(d2)) * Math.exp((-9.120752865260691d) * d)));
            }
            float l = Utilities.l((f - 0.85f) / 0.15f);
            f2 = en4.z(1.0f, sin, zzb.z(l, 2.0f, 3.0f, l * l), sin);
        } else {
            float f3 = 1.0f - f;
            f2 = 1.0f - (f3 * f3);
        }
        this.V4 = f2;
        boolean z = f < 1.0f;
        if (z) {
            round = Math.round((1.0f - f2) * pl.M(64.0f));
        } else {
            this.T4 = true;
            round = 0.0f;
        }
        setTranslationY(round);
        setAlpha(z ? Utilities.l(f2 / 0.35f) : 1.0f);
        if (getParent() instanceof View) {
            ((View) getParent()).setBackgroundColor(z ? a(f2, TLObject.FLAG_30) : 0);
        }
        float f4 = -1.0f;
        if (!z) {
            this.r3 = -1.0f;
        }
        if (z && this.U4) {
            f4 = Utilities.l(f2);
        }
        this.t0.D = f4;
        int i = z ? 2 : 0;
        if (getLayerType() != i) {
            setLayerType(i, null);
        }
        invalidate();
    }

    public void setRevealOpening(boolean z) {
        this.U4 = z;
    }

    public void setScanHidden(boolean z) {
        if (this.m7 != z) {
            this.m7 = z;
            invalidate();
        }
    }

    public void setTemporaryLink(boolean z) {
        if (this.D2 == z) {
            return;
        }
        this.D2 = z;
        if (!this.J2) {
            float f = z ? 1.0f : 0.0f;
            this.G2 = f;
            this.E2 = f;
        }
        invalidate();
    }

    public void setThemeEditable(boolean z) {
        if (this.a != z) {
            this.a = z;
            invalidate();
        }
    }

    public void setTimerOnly(boolean z) {
        this.z0 = z;
    }

    public final int t0() {
        int i = this.z6;
        SparseIntArray sparseIntArray = this.y6;
        if (i != 1) {
            sparseIntArray.clear();
            this.z6 = 1;
        }
        o59 o59Var = this.n;
        int i2 = o59Var != null ? o59Var.b : 0;
        int indexOfKey = sparseIntArray.indexOfKey(i2);
        if (indexOfKey >= 0) {
            return sparseIntArray.valueAt(indexOfKey);
        }
        int u = u(this.n);
        sparseIntArray.put(i2, u);
        return u;
    }

    public final void t1(boolean z) {
        String str;
        if (this.w0) {
            if (this.x0) {
                int ceil = (int) Math.ceil((this.B0 ? 60000L : Math.max(0L, this.A0 - System.currentTimeMillis())) / 1000.0d);
                if (ceil == this.C2 && this.B2 != null) {
                    return;
                }
                this.C2 = ceil;
                str = qf6.M0(2131746204, null) + " · " + qf6.a0(null, null, 2131746205, String.format(Locale.US, "%d:%02d", Integer.valueOf(ceil / 60), Integer.valueOf(ceil % 60)));
            } else {
                str = qf6.M0(2131746204, null) + " · " + qf6.M0(2131746197, null);
                this.C2 = -1;
            }
            if (str.equals(this.B2)) {
                return;
            }
            this.B2 = str;
            this.M0.t(str, z, true);
        }
    }

    @Override // android.view.View
    public final boolean verifyDrawable(Drawable drawable) {
        l79 l79Var;
        return (drawable instanceof RippleDrawable) || drawable == this.M0 || drawable == this.Z1 || ((l79Var = this.m8) != null && drawable == l79Var) || super.verifyDrawable(drawable);
    }

    public final Drawable w(int i) {
        return getContext().getResources().getDrawable(i).mutate();
    }

    public final float w1(float f, float f2, int i, int i2) {
        float f3 = this.x;
        double max = Math.max(f3, i - f3);
        float f4 = this.y;
        return (((1.0f - ((float) Math.pow(1.0f - Utilities.l(((float) Math.hypot(f - this.x, f2 - this.y)) / (((float) Math.hypot(max, Math.max(f4, i2 - f4))) + pl.M(60.0f))), 0.4166666567325592d))) * 600.0f) / 1000.0f) - 0.03f;
    }

    public final void y(Canvas canvas, Bitmap bitmap) {
        float f = this.h3;
        float f2 = (-f) / 2.0f;
        float width = (bitmap.getWidth() - 0.5f) * f;
        float height = (bitmap.getHeight() - 0.5f) * f;
        RectF rectF = this.g3;
        rectF.set(f2, f2, width, height);
        canvas.drawBitmap(bitmap, (Rect) null, rectF, this.d3);
    }

    public final void y0() {
        int i;
        t2b t2bVar = this.k2;
        if (t2bVar == null) {
            return;
        }
        n59 n59Var = this.G;
        byte b = n59Var.a;
        ArrayList arrayList = this.w1;
        long j = (b != 2 || (i = n59Var.q) < 0 || i >= arrayList.size()) ? 0L : ((TL_stars.TL_starGiftUnique) arrayList.get(this.G.q)).id;
        TL_stars.TL_starGiftUnique tL_starGiftUnique = j != 0 ? (TL_stars.TL_starGiftUnique) arrayList.get(this.G.q) : null;
        arrayList.clear();
        HashMap hashMap = this.z1;
        hashMap.clear();
        ArrayList arrayList2 = t2bVar.l;
        int size = arrayList2.size();
        int i2 = 0;
        int i3 = 0;
        while (i3 < size) {
            Object obj = arrayList2.get(i3);
            i3++;
            TL_stars.SavedStarGift savedStarGift = (TL_stars.SavedStarGift) obj;
            TL_stars.StarGift starGift = savedStarGift.gift;
            if ((starGift instanceof TL_stars.TL_starGiftUnique) && !savedStarGift.refunded) {
                TL_stars.TL_starGiftUnique tL_starGiftUnique2 = (TL_stars.TL_starGiftUnique) starGift;
                if (!tL_starGiftUnique2.burned) {
                    arrayList.add(tL_starGiftUnique2);
                    hashMap.put(Long.valueOf(savedStarGift.gift.id), Long.valueOf(savedStarGift.saved_id));
                }
            }
        }
        if (tL_starGiftUnique != null) {
            int i4 = 0;
            while (true) {
                if (i4 >= arrayList.size()) {
                    i4 = -1;
                    break;
                } else if (((TL_stars.TL_starGiftUnique) arrayList.get(i4)).id == j) {
                    break;
                } else {
                    i4++;
                }
            }
            if (i4 < 0) {
                arrayList.add(0, tL_starGiftUnique);
            } else {
                i2 = i4;
            }
            this.G.q = i2;
            this.M7 = i2;
        }
        boolean z = t2bVar.j;
        this.y1 = z;
        if (!z && !t2bVar.i) {
            t2bVar.a();
        }
        if (!arrayList.isEmpty() && !this.n2) {
            this.n2 = true;
            j59 j59Var = this.m2;
            removeCallbacks(j59Var);
            postDelayed(j59Var, 900L);
        }
        invalidate();
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:135:0x04be  */
    /* JADX WARN: Removed duplicated region for block: B:140:0x04f0  */
    /* JADX WARN: Removed duplicated region for block: B:146:0x054a  */
    /* JADX WARN: Removed duplicated region for block: B:154:0x0591 A[EDGE_INSN: B:154:0x0591->B:155:0x0591 BREAK  A[LOOP:3: B:144:0x0534->B:151:0x055d], SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:157:0x0595  */
    /* JADX WARN: Removed duplicated region for block: B:160:0x05b1  */
    /* JADX WARN: Removed duplicated region for block: B:165:0x05c6  */
    /* JADX WARN: Removed duplicated region for block: B:172:0x05e3  */
    /* JADX WARN: Removed duplicated region for block: B:175:0x0630  */
    /* JADX WARN: Removed duplicated region for block: B:178:0x0648  */
    /* JADX WARN: Removed duplicated region for block: B:208:0x0756  */
    /* JADX WARN: Removed duplicated region for block: B:222:0x07ce  */
    /* JADX WARN: Removed duplicated region for block: B:245:0x0891  */
    /* JADX WARN: Removed duplicated region for block: B:248:0x08d1  */
    /* JADX WARN: Removed duplicated region for block: B:255:0x08f1 A[ADDED_TO_REGION] */
    /* JADX WARN: Removed duplicated region for block: B:258:0x08fe  */
    /* JADX WARN: Removed duplicated region for block: B:264:0x09f2  */
    /* JADX WARN: Removed duplicated region for block: B:270:? A[ADDED_TO_REGION, RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:273:0x091b  */
    /* JADX WARN: Removed duplicated region for block: B:295:0x09d6  */
    /* JADX WARN: Removed duplicated region for block: B:299:0x09e1  */
    /* JADX WARN: Removed duplicated region for block: B:301:0x09e3  */
    /* JADX WARN: Removed duplicated region for block: B:304:0x09d1  */
    /* JADX WARN: Removed duplicated region for block: B:305:0x0916  */
    /* JADX WARN: Removed duplicated region for block: B:314:0x0633  */
    /* JADX WARN: Removed duplicated region for block: B:315:0x061d  */
    /* JADX WARN: Removed duplicated region for block: B:318:0x034d  */
    /* JADX WARN: Removed duplicated region for block: B:320:0x02c5  */
    /* JADX WARN: Removed duplicated region for block: B:321:0x02a6  */
    /* JADX WARN: Removed duplicated region for block: B:68:0x02a2  */
    /* JADX WARN: Removed duplicated region for block: B:71:0x02ac  */
    /* JADX WARN: Removed duplicated region for block: B:79:0x033f  */
    /* JADX WARN: Removed duplicated region for block: B:82:0x0354  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void z(Canvas canvas, int i, int i2) {
        Canvas canvas2;
        float f;
        float f2;
        float f3;
        float f4;
        float f5;
        float f6;
        float f7;
        float f8;
        float f9;
        float f10;
        float f11;
        float f12;
        float f13;
        float min;
        long j;
        float f14;
        float f15;
        float[] fArr;
        float f16;
        float f17;
        float f18;
        float f19;
        float f20;
        float f21;
        float f22;
        int i3;
        float f23;
        float[] fArr2;
        float f24;
        float f25;
        float[] fArr3;
        float f26;
        float f27;
        boolean z;
        n59 n59Var;
        boolean z2;
        n59 n59Var2;
        int i4;
        boolean z3;
        boolean z4;
        float f28;
        int ceil;
        int ceil2;
        Bitmap bitmap;
        int i5;
        boolean z5;
        float f29;
        float f30;
        int i6;
        byte b;
        q59 q59Var = this;
        boolean z6 = (q59Var.s >= 1.0f || q59Var.r == null || q59Var.n == null) ? false : true;
        if (q59Var.n == null || i <= 0 || i2 <= 0) {
            canvas2 = canvas;
            f = 0.2f;
            f2 = 1.0f;
            f3 = 3.0f;
            f4 = 0.0f;
            f5 = 0.6f;
            f6 = 2.0f;
            f7 = 0.45f;
            canvas2.drawColor(-16777216);
        } else {
            float max = Math.max(i, i2) / 160.0f;
            float f31 = i;
            f5 = 0.6f;
            int ceil3 = ((int) Math.ceil(f31 / max)) + 1;
            float f32 = i2;
            int ceil4 = ((int) Math.ceil(f32 / max)) + 1;
            Bitmap bitmap2 = q59Var.a3;
            Paint paint = q59Var.e3;
            if (bitmap2 != null && bitmap2.getWidth() == ceil3 && q59Var.a3.getHeight() == ceil4) {
                f6 = 2.0f;
            } else {
                Bitmap.Config config = Bitmap.Config.ARGB_8888;
                f6 = 2.0f;
                q59Var.a3 = Bitmap.createBitmap(ceil3, ceil4, config);
                q59Var.b3 = Bitmap.createBitmap(ceil3, ceil4, config);
                Bitmap bitmap3 = q59Var.a3;
                Shader.TileMode tileMode = Shader.TileMode.CLAMP;
                BitmapShader bitmapShader = new BitmapShader(bitmap3, tileMode, tileMode);
                q59Var.c3 = bitmapShader;
                paint.setShader(bitmapShader);
                q59Var.i3 = false;
            }
            q59Var.h3 = max;
            q59Var.M0(0, z6 ? q59Var.r : q59Var.n, i, i2);
            q59Var.j3 = false;
            int[] iArr = q59Var.n3;
            float[] fArr4 = q59Var.p3;
            if (z6) {
                q59Var.M0(1, q59Var.n, i, i2);
                float x1 = x1(q59Var.s);
                float f33 = q59Var.x;
                b = 1;
                double max2 = Math.max(f33, f31 - f33);
                i6 = 0;
                float f34 = q59Var.y;
                float hypot = (((float) Math.hypot(max2, Math.max(f34, f32 - f34))) + pl.M(60.0f)) * x1;
                fArr4[0] = q59Var.x;
                fArr4[1] = q59Var.y;
                fArr4[2] = hypot;
                boolean z7 = hypot > ((float) pl.M(4.0f));
                q59Var.j3 = z7;
                if (z7) {
                    float W1 = pl.W1(x1, pl.M(90.0f), pl.M(56.0f));
                    float l = Utilities.l((1.0f - q59Var.s) * 1.6f) * 0.38f;
                    float max3 = Math.max(0.0f, hypot - W1) / hypot;
                    float M = pl.M(8.0f) + hypot;
                    fArr4[3] = max3 * hypot;
                    fArr4[4] = pl.T1(max3, 1.0f, 0.45f) * hypot;
                    fArr4[5] = pl.T1(max3, 1.0f, 0.82f) * hypot;
                    fArr4[6] = hypot - (0.004f * M);
                    fArr4[7] = hypot + pl.M(3.0f);
                    fArr4[8] = M;
                    fArr4[9] = 0.0f;
                    fArr4[10] = l * 0.2f;
                    fArr4[11] = l * 0.6f;
                    fArr4[12] = l;
                    fArr4[13] = l * 0.4f;
                    fArr4[14] = 0.0f;
                    iArr[6] = b49.k(0.55f, q59Var.n.b, -1);
                }
            } else {
                i6 = 0;
                b = 1;
            }
            byte b2 = z6 ? (byte) 2 : b;
            boolean z8 = q59Var.i3;
            float[] fArr5 = q59Var.q3;
            int[] iArr2 = q59Var.o3;
            float[] fArr6 = q59Var.m3;
            float[] fArr7 = q59Var.l3;
            if (z8 && b2 == q59Var.k3 && Arrays.equals(fArr7, fArr6) && Arrays.equals(iArr, iArr2) && (!z6 || Arrays.equals(fArr4, fArr5))) {
                f2 = 1.0f;
            } else {
                f2 = 1.0f;
                Utilities.generateQrBackdrop(q59Var.a3, q59Var.j3 ? q59Var.b3 : null, max, b2, q59Var.l3, q59Var.n3, q59Var.p3);
                max = max;
                int i7 = i6;
                System.arraycopy(fArr7, i7, fArr6, i7, fArr7.length);
                System.arraycopy(iArr, i7, iArr2, i7, iArr.length);
                System.arraycopy(fArr4, i7, fArr5, i7, fArr4.length);
                q59Var.k3 = b2;
                q59Var.i3 = b;
            }
            if (q59Var.R4 < f2) {
                if (q59Var.r3 < 0.0f && q59Var.isAttachedToWindow()) {
                    q59Var.r3 = vy.t(q59Var);
                }
                if (q59Var.r3 > 0.0f) {
                    Matrix matrix = q59Var.f3;
                    matrix.setScale(max, max);
                    float f35 = (-max) / f6;
                    matrix.postTranslate(f35, f35);
                    q59Var.c3.setLocalMatrix(matrix);
                    float f36 = q59Var.r3;
                    canvas2 = canvas;
                    f = 0.2f;
                    f3 = 3.0f;
                    f4 = 0.0f;
                    f7 = 0.45f;
                    canvas2.drawRoundRect(0.0f, 0.0f, f31, f32, f36, f36, paint);
                } else {
                    f4 = 0.0f;
                }
            } else {
                f4 = 0.0f;
            }
            canvas2 = canvas;
            f = 0.2f;
            f3 = 3.0f;
            f7 = 0.45f;
            q59Var.y(canvas2, q59Var.a3);
        }
        long currentAnimationTimeMillis = AnimationUtils.currentAnimationTimeMillis();
        float f37 = (currentAnimationTimeMillis - q59Var.E) / 1000.0f;
        q59Var.x3 = f37;
        float f38 = q59Var.Q3;
        float max4 = f38 < f4 ? f4 : Math.max(f4, Math.min(0.05f, f37 - f38));
        float f39 = q59Var.x3;
        q59Var.Q3 = f39;
        if (q59Var.S || q59Var.U || q59Var.V) {
            q59Var.R3 = f39 + 0.25f;
        } else if (f39 >= q59Var.R3) {
            f8 = f2;
            float f40 = q59Var.P3;
            float f41 = f8 >= f40 ? 0.07f : f7;
            if (max4 <= f4) {
                f11 = 0.05f;
                float f42 = (-max4) / f41;
                f9 = 1000.0f;
                f10 = max4;
                f40 = en4.z(f2, (float) Math.exp(f42), f8 - f40, f40);
                q59Var.P3 = f40;
            } else {
                f9 = 1000.0f;
                f10 = max4;
                f11 = 0.05f;
            }
            float f43 = f10 * f40;
            float f44 = q59Var.O3 + f43;
            q59Var.O3 = f44;
            float f45 = q59Var.x3;
            if (q59Var.N >= f4 || f43 <= f4) {
                f12 = f3;
                f13 = 0.016f;
            } else {
                float f46 = f44 - (f43 / f6);
                f13 = 0.016f;
                double sin = (((float) Math.sin((f46 * 0.016f) + 1.0f)) * f5) + ((((float) Math.sin(0.025f * f46)) * 1.2f) - 2.1375256f);
                f12 = f3;
                q59Var.L = a10.x(((float) Math.cos(sin)) * 6.2f, pl.M(1.0f), f43, q59Var.L);
                q59Var.M = a10.x(((float) Math.sin(sin)) * 6.2f, pl.M(1.0f), f43, q59Var.M);
            }
            float f47 = q59Var.N;
            min = f47 < f4 ? Math.min(0.033f, Math.max(f4, f45 - f47)) : f4;
            q59Var.N = f45;
            if (min > f4) {
                m59 m59Var = q59Var.N3;
                int i8 = m59Var.m;
                int[] iArr3 = m59Var.l;
                if (i8 > 0) {
                    float f48 = min / f6;
                    int i9 = 0;
                    boolean z9 = false;
                    while (i9 < 2) {
                        float[] fArr8 = m59Var.c;
                        float[] fArr9 = m59Var.j;
                        float[] fArr10 = m59Var.i;
                        float f49 = f;
                        float[] fArr11 = m59Var.h;
                        float f50 = f4;
                        float[] fArr12 = m59Var.g;
                        long j2 = currentAnimationTimeMillis;
                        float[] fArr13 = m59Var.f;
                        float[] fArr14 = m59Var.e;
                        float[] fArr15 = m59Var.d;
                        boolean z10 = false;
                        for (int i10 = 0; i10 < m59Var.m; i10++) {
                            int i11 = iArr3[i10];
                            float f51 = fArr8[i11];
                            if (f51 != f50 || fArr15[i11] != f50 || fArr14[i11] != f50 || fArr13[i11] != f50 || fArr12[i11] != f50 || fArr11[i11] != f50 || fArr10[i11] != f50 || fArr9[i11] != f50) {
                                float f52 = fArr14[i11];
                                float f53 = (((f51 * (-220.0f)) - (18.392172f * f52)) * f48) + f52;
                                fArr14[i11] = f53;
                                fArr8[i11] = (f53 * f48) + fArr8[i11];
                                float f54 = fArr13[i11];
                                float f55 = (((fArr15[i11] * (-220.0f)) - (18.392172f * f54)) * f48) + f54;
                                fArr13[i11] = f55;
                                fArr15[i11] = (f55 * f48) + fArr15[i11];
                                float f56 = fArr11[i11];
                                float f57 = (((fArr12[i11] * (-220.0f)) - (18.392172f * f56)) * f48) + f56;
                                fArr11[i11] = f57;
                                fArr12[i11] = (f57 * f48) + fArr12[i11];
                                float f58 = fArr9[i11];
                                float f59 = (((fArr10[i11] * (-220.0f)) - (18.392172f * f58)) * f48) + f58;
                                fArr9[i11] = f59;
                                fArr10[i11] = (f59 * f48) + fArr10[i11];
                                if (Math.abs(fArr13[i11]) + Math.abs(fArr14[i11]) + Math.abs(fArr15[i11]) + Math.abs(fArr8[i11]) < f11) {
                                    if (Math.abs(fArr11[i11]) + Math.abs(fArr12[i11]) < 0.02f) {
                                        if (Math.abs(fArr9[i11]) + Math.abs(fArr10[i11]) < 5.0E-4f) {
                                            fArr9[i11] = f50;
                                            fArr10[i11] = f50;
                                            fArr11[i11] = f50;
                                            fArr12[i11] = f50;
                                            fArr13[i11] = f50;
                                            fArr14[i11] = f50;
                                            fArr15[i11] = f50;
                                            fArr8[i11] = f50;
                                        }
                                    }
                                }
                                z10 = true;
                            }
                        }
                        z9 |= z10;
                        i9++;
                        f = f49;
                        currentAnimationTimeMillis = j2;
                        f4 = f50;
                    }
                    j = currentAnimationTimeMillis;
                    f14 = f4;
                    f15 = f;
                    if (!z9 && (q59Var.s >= 1.0f || q59Var.r == null)) {
                        for (int i12 = 0; i12 < m59Var.m; i12++) {
                            m59Var.b[iArr3[i12]] = false;
                        }
                        m59Var.m = 0;
                    }
                    if (q59Var.U) {
                        float f60 = (j - q59Var.W) / f9;
                        float exp = (1.0f - ((float) Math.exp((-f60) / 0.35f))) * 0.35f;
                        q59Var.O = (q59Var.d0 * exp) + q59Var.b0;
                        q59Var.P = (q59Var.e0 * exp) + q59Var.c0;
                        if (f60 > 2.8f) {
                            q59Var.U = false;
                        }
                    }
                    if (q59Var.V) {
                        float f61 = (j - q59Var.a0) / f9;
                        float cos = (float) (Math.cos((f61 * 6.283185307179586d) / 0.8500000238418579d) * Math.exp((-f61) / 0.22f));
                        q59Var.f0 = q59Var.j0 * cos;
                        q59Var.g0 = q59Var.k0 * cos;
                        if (f61 > 1.6f) {
                            q59Var.V = false;
                            float f62 = f14;
                            q59Var.g0 = f62;
                            q59Var.f0 = f62;
                        }
                    }
                    fArr = dod.b;
                    f16 = fArr[27] / 100.0f;
                    while (true) {
                        f17 = q59Var.x3;
                        f18 = q59Var.H3;
                        f19 = q59Var.I3;
                        f20 = f18 + f19;
                        f21 = 1.5f;
                        if (f17 < f20) {
                            break;
                        }
                        q59Var.H3 = f20;
                        float f63 = fArr[25] + f15;
                        float f64 = fArr[26];
                        n59 n59Var3 = q59Var.G;
                        if (n59Var3 == null || n59Var3.a != 1) {
                            f21 = 1.0f;
                        }
                        q59Var.I3 = Math.max(f63, (q59Var.f1.nextFloat() * 0.8f * f16) + (f64 * f21));
                        double radians = Math.toRadians(((r7.nextFloat() - 0.5f) * 12.0f * f16) + fArr[24]);
                        q59Var.J3 = (float) Math.cos(radians);
                        q59Var.K3 = (float) Math.sin(radians);
                    }
                    if (!q59Var.F3) {
                        q59Var.F3 = true;
                        f18 = (fArr[51] / f9) + f17 + 1.5f;
                        q59Var.H3 = f18;
                        q59Var.I3 = f9;
                        f19 = 1000.0f;
                    }
                    f22 = fArr[25];
                    if (f17 >= f18 + f22 && f19 > 999.0f) {
                        q59Var.I3 = fArr[26];
                    }
                    float f65 = (f17 - f18) / f22;
                    q59Var.A3 = q59Var.R4 < 1.0f && f65 >= 0.0f && f65 < 1.0f;
                    q59Var.z3 = pl.O(fArr[23]);
                    if (q59Var.A3) {
                        f23 = 0.35f;
                        fArr2 = fArr;
                        float cos2 = 0.5f - (((float) Math.cos(f65 * 3.141592653589793d)) * 0.5f);
                        i3 = i;
                        float z11 = (q59Var.z3 * f12) + a10.z(Math.abs(q59Var.K3), i2, Math.abs(q59Var.J3) * i3, f6);
                        q59Var.y3 = pl.T1(-z11, z11, cos2);
                        q59Var.G3 = 1.0f;
                    } else {
                        i3 = i;
                        f23 = 0.35f;
                        fArr2 = fArr;
                    }
                    long nanoTime = System.nanoTime();
                    float min2 = q59Var.V6 == 0 ? f13 : Math.min(0.1f, (nanoTime - r6) / 1.0E9f);
                    q59Var.V6 = nanoTime;
                    if (fArr2[15] >= 0.5f || q59Var.R4 < 1.0f) {
                        f24 = f23;
                        f25 = 100.0f;
                        fArr3 = fArr2;
                        f26 = 12.0f;
                        f27 = 0.0f;
                        q59Var.R6 = 0.0f;
                    } else {
                        float max5 = 30.0f / Math.max(1.0f, fArr2[16]);
                        float max6 = Math.max(-1.0f, Math.min(1.0f, q59Var.G6 * max5));
                        f24 = f23;
                        float max7 = Math.max(-1.0f, Math.min(1.0f, q59Var.H6 * max5));
                        if (!q59Var.W6) {
                            q59Var.S6 = max6;
                            q59Var.T6 = max7;
                            q59Var.W6 = true;
                        }
                        fArr3 = fArr2;
                        f25 = 100.0f;
                        f26 = 12.0f;
                        float hypot2 = ((float) Math.hypot(max6 - q59Var.S6, max7 - q59Var.T6)) / min2;
                        q59Var.S6 = max6;
                        q59Var.T6 = max7;
                        long currentAnimationTimeMillis2 = AnimationUtils.currentAnimationTimeMillis();
                        if (hypot2 > 0.15f) {
                            q59Var.U6 = currentAnimationTimeMillis2;
                        }
                        boolean z12 = currentAnimationTimeMillis2 - q59Var.U6 < 1500;
                        float f66 = zzb.f(max7, -q59Var.K3, max6 * (-q59Var.J3), a10.z(Math.abs(q59Var.K3), i2, Math.abs(q59Var.J3) * i3, 2.0f) + q59Var.z3);
                        if (q59Var.R6 <= 0.001f) {
                            q59Var.Q6 = f66;
                        }
                        float f67 = q59Var.Q6;
                        q59Var.Q6 = en4.z(1.0f, (float) Math.exp((-min2) / 0.1f), f66 - f67, f67);
                        float f68 = q59Var.R6;
                        float w = z12 ? x07.w(min2, f15, f68, 1.0f) : dq1.x(min2, f5, f68, 0.0f);
                        q59Var.R6 = w;
                        if (w > 0.001f) {
                            float z13 = zzb.z(w, 2.0f, f12, w * w);
                            if (q59Var.A3) {
                                q59Var.y3 = pl.T1(q59Var.y3, q59Var.Q6, z13);
                                q59Var.G3 = pl.T1(q59Var.G3, 1.0f, z13);
                            } else {
                                q59Var.y3 = q59Var.Q6;
                                q59Var.G3 = z13;
                            }
                            q59Var.A3 = true;
                            if (q59Var.R6 >= 0.999f) {
                                q59Var.H3 = q59Var.x3;
                            }
                        }
                        f27 = 0.0f;
                    }
                    if (q59Var.A3 && q59Var.G.a != 0) {
                        f28 = fArr3[46] / f25;
                        if (f28 > f27 && i3 > 0 && i2 > 0) {
                            float M2 = pl.M(f26);
                            float f69 = i3;
                            ceil = ((int) Math.ceil(f69 / M2)) + 1;
                            float f70 = i2;
                            ceil2 = ((int) Math.ceil(f70 / M2)) + 1;
                            bitmap = q59Var.B3;
                            if (bitmap != null || bitmap.getWidth() != ceil || q59Var.B3.getHeight() != ceil2) {
                                q59Var.B3 = Bitmap.createBitmap(ceil, ceil2, Bitmap.Config.ARGB_8888);
                                q59Var.C3 = new int[ceil * ceil2];
                            }
                            float max8 = Math.max(1.0f, fArr3[45]);
                            float f71 = fArr3[47] / f25;
                            float f72 = f28 * 0.0275f;
                            float M3 = pl.M(130.0f);
                            float f73 = q59Var.x3 * 0.12f;
                            i5 = 0;
                            z5 = false;
                            while (i5 < ceil2) {
                                float f74 = f72;
                                int i13 = 0;
                                while (true) {
                                    f29 = f73;
                                    if (i13 < ceil) {
                                        float f75 = i13 * M2;
                                        int i14 = i13;
                                        float f76 = i5 * M2;
                                        q59Var.c1(f75, f76, i3, i2);
                                        float f77 = q59Var.p4 / max8;
                                        if (f77 >= 3.5f || f77 <= -3.5f) {
                                            f30 = 0.0f;
                                        } else {
                                            float exp2 = ((float) Math.exp((-0.5f) * f77 * f77)) * q59Var.q4;
                                            if (f71 > 0.0f) {
                                                float z14 = a10.z(f76 - (f70 / 2.0f), q59Var.J3, (f75 - (f69 / 2.0f)) * (-q59Var.K3), M3);
                                                exp2 = ((((((u1(((z14 * 2.3f) - (1.7f * f29)) + 11.3f) * f24) + (u1(z14 + f29) * 0.65f)) * 2.0f) - 1.0f) * f71) + 1.0f) * exp2;
                                            }
                                            f30 = exp2;
                                        }
                                        int max9 = Math.max(0, Math.min(es7.d4, Math.round(255.0f * f74 * f30)));
                                        if (max9 > 0) {
                                            z5 = true;
                                        }
                                        q59Var.C3[(i5 * ceil) + i14] = (max9 << 24) | 16777215;
                                        i13 = i14 + 1;
                                        i3 = i;
                                        f73 = f29;
                                    }
                                }
                                i5++;
                                i3 = i;
                                f72 = f74;
                                f73 = f29;
                            }
                            z = false;
                            if (z5) {
                                q59Var.B3.setPixels(q59Var.C3, 0, ceil, 0, 0, ceil, ceil2);
                                float f78 = (-M2) / 2.0f;
                                float f79 = M2 / 2.0f;
                                float f80 = (ceil * M2) - f79;
                                float f81 = (ceil2 * M2) - f79;
                                RectF rectF = q59Var.E3;
                                rectF.set(f78, f78, f80, f81);
                                canvas2.drawBitmap(q59Var.B3, (Rect) null, rectF, q59Var.D3);
                            }
                            float f82 = (j - q59Var.I) / 1000.0f;
                            n59Var = q59Var.H;
                            if (n59Var != null) {
                                if (f82 < (q59Var.G.h ? 0.6f : 0.3f) + 0.135f + 0.315f) {
                                    z2 = true;
                                    if (!z2 || n59Var == null) {
                                        n59Var2 = n59Var;
                                    } else {
                                        q59Var.P0(n59Var);
                                        q59Var.H = null;
                                        n59Var2 = null;
                                    }
                                    if (z2) {
                                        i4 = i;
                                        z3 = true;
                                    } else {
                                        z3 = true;
                                        if (n59Var2.a == 1) {
                                            n59 n59Var4 = q59Var.G;
                                            if (n59Var4.a == 1) {
                                                q59Var.E(canvas2, i, i2, n59Var2, n59Var4, f82, false, false);
                                                if (z6 || !q59Var.j3) {
                                                    return;
                                                }
                                                q59Var.y(canvas2, q59Var.b3);
                                                return;
                                            }
                                        }
                                        i4 = i;
                                    }
                                    if (z2) {
                                        z4 = z;
                                    } else {
                                        n59 n59Var5 = q59Var.G;
                                        if (n59Var5.h) {
                                            if (q59Var.s >= 1.0f || q59Var.r == null) {
                                                q59Var.P0(n59Var2);
                                                q59Var.H = null;
                                                canvas2 = canvas;
                                                q59Var.F(canvas2, i, i2, q59Var.G, false, true, 100.0f);
                                                q59Var = this;
                                            } else {
                                                float f83 = q59Var.x;
                                                double max10 = Math.max(f83, i4 - f83);
                                                float f84 = q59Var.y;
                                                float x12 = x1(q59Var.s) * (((float) Math.hypot(max10, Math.max(f84, i2 - f84))) + pl.M(60.0f));
                                                q59Var.S3.rewind();
                                                q59Var.S3.addCircle(q59Var.x, q59Var.y, x12, Path.Direction.CW);
                                                canvas2.save();
                                                vy.f(canvas2, q59Var.S3);
                                                boolean z15 = z;
                                                q59Var.F(canvas2, i4, i2, q59Var.H, true, q59Var.G.a == 0 ? z3 : z, -1.0f);
                                                canvas2.restore();
                                                canvas2.save();
                                                canvas2.clipPath(q59Var.S3);
                                                q59Var.F(canvas2, i, i2, q59Var.G, false, q59Var.H.a == 0 ? z3 : z15, 100.0f);
                                                canvas.restore();
                                                canvas2 = canvas;
                                            }
                                            if (z6) {
                                                return;
                                            } else {
                                                return;
                                            }
                                        }
                                        z4 = z;
                                        q59Var = this;
                                        q59Var.F(canvas, i, i2, n59Var2, true, n59Var5.a == 0 ? z3 : z4, f82);
                                        f82 = f82;
                                    }
                                    canvas2 = canvas;
                                    q59Var.F(canvas2, i, i2, q59Var.G, false, (z2 || q59Var.H.a == 0) ? z3 : z4, !z2 ? f82 : f25);
                                    if (z6) {
                                    }
                                }
                            }
                            z2 = z;
                            if (z2) {
                            }
                            n59Var2 = n59Var;
                            if (z2) {
                            }
                            if (z2) {
                            }
                            canvas2 = canvas;
                            q59Var.F(canvas2, i, i2, q59Var.G, false, (z2 || q59Var.H.a == 0) ? z3 : z4, !z2 ? f82 : f25);
                            if (z6) {
                            }
                        }
                    }
                    z = false;
                    float f822 = (j - q59Var.I) / 1000.0f;
                    n59Var = q59Var.H;
                    if (n59Var != null) {
                    }
                    z2 = z;
                    if (z2) {
                    }
                    n59Var2 = n59Var;
                    if (z2) {
                    }
                    if (z2) {
                    }
                    canvas2 = canvas;
                    q59Var.F(canvas2, i, i2, q59Var.G, false, (z2 || q59Var.H.a == 0) ? z3 : z4, !z2 ? f822 : f25);
                    if (z6) {
                    }
                }
            }
            j = currentAnimationTimeMillis;
            f14 = f4;
            f15 = f;
            if (q59Var.U) {
            }
            if (q59Var.V) {
            }
            fArr = dod.b;
            f16 = fArr[27] / 100.0f;
            while (true) {
                f17 = q59Var.x3;
                f18 = q59Var.H3;
                f19 = q59Var.I3;
                f20 = f18 + f19;
                f21 = 1.5f;
                if (f17 < f20) {
                }
                q59Var.I3 = Math.max(f63, (q59Var.f1.nextFloat() * 0.8f * f16) + (f64 * f21));
                double radians2 = Math.toRadians(((r7.nextFloat() - 0.5f) * 12.0f * f16) + fArr[24]);
                q59Var.J3 = (float) Math.cos(radians2);
                q59Var.K3 = (float) Math.sin(radians2);
            }
            if (!q59Var.F3) {
            }
            f22 = fArr[25];
            if (f17 >= f18 + f22) {
                q59Var.I3 = fArr[26];
            }
            float f652 = (f17 - f18) / f22;
            q59Var.A3 = q59Var.R4 < 1.0f && f652 >= 0.0f && f652 < 1.0f;
            q59Var.z3 = pl.O(fArr[23]);
            if (q59Var.A3) {
            }
            long nanoTime2 = System.nanoTime();
            if (q59Var.V6 == 0) {
            }
            q59Var.V6 = nanoTime2;
            if (fArr2[15] >= 0.5f) {
            }
            f24 = f23;
            f25 = 100.0f;
            fArr3 = fArr2;
            f26 = 12.0f;
            f27 = 0.0f;
            q59Var.R6 = 0.0f;
            if (q59Var.A3) {
                f28 = fArr3[46] / f25;
                if (f28 > f27) {
                    float M22 = pl.M(f26);
                    float f692 = i3;
                    ceil = ((int) Math.ceil(f692 / M22)) + 1;
                    float f702 = i2;
                    ceil2 = ((int) Math.ceil(f702 / M22)) + 1;
                    bitmap = q59Var.B3;
                    if (bitmap != null) {
                    }
                    q59Var.B3 = Bitmap.createBitmap(ceil, ceil2, Bitmap.Config.ARGB_8888);
                    q59Var.C3 = new int[ceil * ceil2];
                    float max82 = Math.max(1.0f, fArr3[45]);
                    float f712 = fArr3[47] / f25;
                    float f722 = f28 * 0.0275f;
                    float M32 = pl.M(130.0f);
                    float f732 = q59Var.x3 * 0.12f;
                    i5 = 0;
                    z5 = false;
                    while (i5 < ceil2) {
                    }
                    z = false;
                    if (z5) {
                    }
                    float f8222 = (j - q59Var.I) / 1000.0f;
                    n59Var = q59Var.H;
                    if (n59Var != null) {
                    }
                    z2 = z;
                    if (z2) {
                    }
                    n59Var2 = n59Var;
                    if (z2) {
                    }
                    if (z2) {
                    }
                    canvas2 = canvas;
                    q59Var.F(canvas2, i, i2, q59Var.G, false, (z2 || q59Var.H.a == 0) ? z3 : z4, !z2 ? f8222 : f25);
                    if (z6) {
                    }
                }
            }
            z = false;
            float f82222 = (j - q59Var.I) / 1000.0f;
            n59Var = q59Var.H;
            if (n59Var != null) {
            }
            z2 = z;
            if (z2) {
            }
            n59Var2 = n59Var;
            if (z2) {
            }
            if (z2) {
            }
            canvas2 = canvas;
            q59Var.F(canvas2, i, i2, q59Var.G, false, (z2 || q59Var.H.a == 0) ? z3 : z4, !z2 ? f82222 : f25);
            if (z6) {
            }
        }
        f8 = f4;
        float f402 = q59Var.P3;
        if (f8 >= f402) {
        }
        if (max4 <= f4) {
        }
        float f432 = f10 * f402;
        float f442 = q59Var.O3 + f432;
        q59Var.O3 = f442;
        float f452 = q59Var.x3;
        if (q59Var.N >= f4) {
        }
        f12 = f3;
        f13 = 0.016f;
        float f472 = q59Var.N;
        if (f472 < f4) {
        }
        q59Var.N = f452;
        if (min > f4) {
        }
        j = currentAnimationTimeMillis;
        f14 = f4;
        f15 = f;
        if (q59Var.U) {
        }
        if (q59Var.V) {
        }
        fArr = dod.b;
        f16 = fArr[27] / 100.0f;
        while (true) {
            f17 = q59Var.x3;
            f18 = q59Var.H3;
            f19 = q59Var.I3;
            f20 = f18 + f19;
            f21 = 1.5f;
            if (f17 < f20) {
            }
            q59Var.I3 = Math.max(f63, (q59Var.f1.nextFloat() * 0.8f * f16) + (f64 * f21));
            double radians22 = Math.toRadians(((r7.nextFloat() - 0.5f) * 12.0f * f16) + fArr[24]);
            q59Var.J3 = (float) Math.cos(radians22);
            q59Var.K3 = (float) Math.sin(radians22);
        }
        if (!q59Var.F3) {
        }
        f22 = fArr[25];
        if (f17 >= f18 + f22) {
        }
        float f6522 = (f17 - f18) / f22;
        q59Var.A3 = q59Var.R4 < 1.0f && f6522 >= 0.0f && f6522 < 1.0f;
        q59Var.z3 = pl.O(fArr[23]);
        if (q59Var.A3) {
        }
        long nanoTime22 = System.nanoTime();
        if (q59Var.V6 == 0) {
        }
        q59Var.V6 = nanoTime22;
        if (fArr2[15] >= 0.5f) {
        }
        f24 = f23;
        f25 = 100.0f;
        fArr3 = fArr2;
        f26 = 12.0f;
        f27 = 0.0f;
        q59Var.R6 = 0.0f;
        if (q59Var.A3) {
        }
        z = false;
        float f822222 = (j - q59Var.I) / 1000.0f;
        n59Var = q59Var.H;
        if (n59Var != null) {
        }
        z2 = z;
        if (z2) {
        }
        n59Var2 = n59Var;
        if (z2) {
        }
        if (z2) {
        }
        canvas2 = canvas;
        q59Var.F(canvas2, i, i2, q59Var.G, false, (z2 || q59Var.H.a == 0) ? z3 : z4, !z2 ? f822222 : f25);
        if (z6) {
        }
    }

    public final float z0() {
        float f;
        int f0;
        int M;
        int M2;
        float f2;
        float width = (getWidth() - (pl.M(10.0f) << 1)) - pl.M(8.0f);
        int i = this.i1;
        if (i != 0) {
            if (i == 1) {
                f = width / 6.0f;
                f2 = 0.0f;
            } else if (h0()) {
                f = 0.0f;
                f2 = 0.0f;
            } else {
                f = width / 3.0f;
                f0 = ((f0() + this.w1.size()) - 1) / f0();
                M = pl.M(4.0f) - pl.M(32.0f);
                M2 = pl.M(4.0f);
            }
            f0 = 0;
            return Math.max(0.0f, (((f0 * f) + f2) + pl.M(32.0f)) - b1());
        }
        f = width / 6.0f;
        f0 = (le0.b.length + 5) / 6;
        M = pl.M(4.0f) - pl.M(32.0f);
        M2 = pl.M(4.0f);
        f2 = M2 + M;
        return Math.max(0.0f, (((f0 * f) + f2) + pl.M(32.0f)) - b1());
    }
}
