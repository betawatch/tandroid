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
import org.telegram.ui.ActionBar.a;
import org.telegram.ui.Components.RLottieNative;
import org.telegram.ui.PremiumPreviewFragment;

/* compiled from: r8-map-id-bcf06262cfde7327881513c3839b00e8b54d10f5809a1186296eb4ff90dac55e */
/* loaded from: classes2.dex */
public final class h59 extends View {
    public static int[] L9;
    public static int[] M9;
    public static int[] N9;
    public static String R9;
    public static q39 S9;
    public static volatile byte[] V9;
    public static int W9;
    public static int X9;
    public static int Y9;
    public boolean A0;
    public long A1;
    public String A2;
    public final double[] A3;
    public float A4;
    public final float[] A5;
    public float A6;
    public float A7;
    public LinearGradient[] A8;
    public int A9;
    public boolean B0;
    public boolean B1;
    public String B2;
    public final double[] B3;
    public final long[] B4;
    public final float[] B5;
    public boolean B6;
    public float B7;
    public int[] B8;
    public final Paint B9;
    public boolean C0;
    public final HashMap C1;
    public String C2;
    public final double[] C3;
    public final float[] C4;
    public final float[] C5;
    public Object C6;
    public long C7;
    public final kq9 C8;
    private final Path C9;
    public long D0;
    public final Paint D1;
    public final TextPaint D2;
    public int D3;
    public final float[] D4;
    public final float[] D5;
    public float D6;
    public final RectF D7;
    public int D8;
    public final float[] D9;
    public boolean E0;
    public final Paint E1;
    public StaticLayout E2;
    public int E3;
    public final float[] E4;
    public final float[] E5;
    public int E6;
    public long E7;
    public int E8;
    public final float[] E9;
    public float F0;
    public final Paint F1;
    public StaticLayout F2;
    public float F3;
    public final float[] F4;
    public final float[] F5;
    public int F6;
    public float F7;
    public float F8;
    public final long[] F9;
    public float G0;
    public final TextPaint G1;
    public String G2;
    public float G3;
    public final long[] G4;
    public final float[] G5;
    public final SparseIntArray G6;
    public float G7;
    public float G8;
    public final long[] G9;
    public final long H;
    public float H0;
    public final TextPaint H1;
    public int H2;
    public float H3;
    public final boolean[] H4;
    public final float[] H5;
    public int H6;
    public float H7;
    public final RectF[] H8;
    public final float[] H9;
    public final Matrix I;
    public long I0;
    private final Path I1;
    public float I2;
    public boolean I3;
    public final Paint I4;
    public final float[] I5;
    public boolean I6;
    public final RectF I7;
    public long I8;
    public final float[] I9;
    public e59 J;
    public boolean J0;
    private final Path J1;
    public String J2;
    public Bitmap J3;
    public final float J4;
    public final boolean[] J5;
    public boolean J6;
    public final LinearGradient J7;
    public long J8;
    public final Rect[] J9;
    public e59 K;
    public float K0;
    public final RectF K1;
    public int K2;
    public int[] K3;
    public final Paint K4;
    public int K5;
    public int K6;
    public final Paint K7;
    public float K8;
    public long L;
    public final TextPaint L0;
    public Object L1;
    public boolean L2;
    public final Paint L3;
    public final Paint L4;
    public final LinearGradient L5;
    public final SweepGradient[] L6;
    public final Matrix L7;
    public float L8;
    public final ArrayList M;
    public String M0;
    public Object M1;
    public float M2;
    public final RectF M3;
    public final RectF M4;
    public final Paint M5;
    public float M6;
    public final RectF[] M7;
    public float M8;
    public final HashMap N;
    public String N0;
    public int N1;
    public float N2;
    public boolean N3;
    public final float[] N4;
    private final Path N5;
    public float N6;
    public float N7;
    public float N8;
    public float O;
    public boolean O0;
    public final Drawable O1;
    public float O2;
    public float O3;
    public final float[] O4;
    public final TextPaint O5;
    public float O6;
    public float O7;
    public float O8;
    public float P;
    public final wo P0;
    public final Drawable P1;
    public long P2;
    public float P3;
    public final float[] P4;
    public Drawable P5;
    public float P6;
    public boolean P7;
    public float P8;
    public float Q;
    public final float[] Q0;
    public final Drawable Q1;
    public long Q2;
    public float Q3;
    public final float[] Q4;
    public StaticLayout Q5;
    public float Q6;
    public int Q7;
    public float Q8;
    public float R;
    public final float[] R0;
    public final Drawable R1;
    public boolean R2;
    public float R3;
    public final float[] R4;
    public int R5;
    public float R6;
    public final RectF R7;
    private final Path R8;
    public float S;
    public final float[] S0;
    public final Drawable S1;
    public long S2;
    public float S3;
    public final long[] S4;
    public final RectF S5;
    public float S6;
    public final HashMap S7;
    public final RectF S8;
    public float T;
    public final float[] T0;
    public final Drawable T1;
    public float T2;
    public float T3;
    public int T4;
    public final RectF T5;
    public float T6;
    public final HashMap T7;
    public final RectF T8;
    public float U;
    public final float[] U0;
    public final Drawable U1;
    public float U2;
    public float U3;
    public float U4;
    private final Path U5;
    public boolean U6;
    public int U7;
    public final RectF U8;
    public boolean V;
    public final float[] V0;
    public final Drawable V1;
    public float V2;
    public final d59 V3;
    public float V4;
    public final float[] V5;
    public long V6;
    public int V7;
    public long V8;
    public boolean W;
    public final float[] W0;
    public final Drawable W1;
    public long W2;
    public float W3;
    public final Paint W4;
    public float W5;
    public SensorManager W6;
    public float W7;
    public boolean W8;
    public final float[] X0;
    public final Drawable X1;
    public long X2;
    public float X3;
    public final Paint X4;
    public final Matrix X5;
    public final c59 X6;
    public float X7;
    public Bitmap X8;
    public final float[] Y0;
    public final i59 Y1;
    public String Y2;
    public float Y3;
    public final RectF Y4;
    public final Matrix Y5;
    public float Y6;
    public int Y7;
    public Bitmap Y8;
    public final float[] Z0;
    public final Paint Z1;
    public float Z2;
    public float Z3;
    public float Z4;
    public final LinearGradient Z5;
    public float Z6;
    public int Z7;
    public final Paint Z8;
    public boolean a;
    public boolean a0;
    public final float[] a1;
    public final String a2;
    public long a3;
    private final Path a4;
    public float a5;
    public final LongSparseArray a6;
    public float a7;
    public long a8;
    public final Paint a9;
    public final int b;
    public boolean b0;
    public final float[] b1;
    public final ze0 b2;
    public Bitmap b3;
    public Bitmap b4;
    public boolean b5;
    private final Path b6;
    public float b7;
    public long b8;
    public final RectF b9;
    public final ej4 c;
    public long c0;
    public final float[] c1;
    public final a79 c2;
    public final Paint c3;
    public Bitmap c4;
    public boolean c5;
    public boolean c6;
    public long c7;
    public long c8;
    public int c9;
    public String d;
    public long d0;
    public final float[] d1;
    public final Paint d2;
    public boolean d3;
    public float d4;
    public float d5;
    public final RectF d6;
    public long d7;
    public final float d8;
    public String d9;
    public String e;
    public float e0;
    public final byte[] e1;
    public boolean e2;
    public int e3;
    public float e4;
    public boolean e5;
    public final RectF e6;
    public boolean e7;
    public int e8;
    public boolean e9;
    public String f;
    public float f0;
    public final boolean[] f1;
    public int f2;
    public boolean f3;
    public float f4;
    public Bitmap f5;
    public final RectF f6;
    public final Matrix f7;
    public long f8;
    public int f9;
    public float g0;
    public int g1;
    public int g2;
    public long g3;
    public final Paint g4;
    public int[] g5;
    public final LinearGradient g6;
    private final Path g7;
    public long g8;
    public long g9;
    public boolean h;
    public float h0;
    public boolean h1;
    public final HashMap h2;
    public float h3;
    public final int[] h4;
    public int h5;
    public final LinearGradient h6;
    public final RectF h7;
    public float h8;
    public a79 h9;
    public float i0;
    public final Random i1;
    public Runnable i2;
    public Bitmap i3;
    public final int[] i4;
    public final Paint i5;
    public final Matrix i6;
    private final Path i7;
    public final RectF i8;
    public a79 i9;
    public float j0;
    public float j1;
    public boolean j2;
    public Bitmap j3;
    public final float[] j4;
    public final Rect j5;
    public final Paint j6;
    private final Path j7;
    public final TextPaint j8;
    public a79 j9;
    public float k0;
    public float k1;
    public boolean k2;
    public BitmapShader k3;
    public final float[] k4;
    public final RectF k5;
    public float k6;
    public int k7;
    public final TextPaint k8;
    public Object k9;
    public float l0;
    public int l1;
    public Bitmap l2;
    public final Paint l3;
    public final float[] l4;
    public final int[] l5;
    public long l6;
    public final RectF l7;
    public final TextPaint l8;
    public float l9;
    public float m0;
    public float m1;
    public final int[] m2;
    public final Paint m3;
    public final float[] m4;
    public final float[] m5;
    public long m6;
    public final Matrix m7;
    public TextPaint m8;
    public String m9;
    public f59 n;
    public float n0;
    public float n1;
    public c0b n2;
    public final Matrix n3;
    public int n4;
    public final float[] n5;
    public boolean n6;
    public final SparseArray n7;
    public final TextPaint n8;
    public long n9;
    public VelocityTracker o0;
    public float o1;
    public final wv2 o2;
    public final RectF o3;
    public float[] o4;
    public final float[] o5;
    public boolean o6;
    public final Drawable[] o7;
    public StaticLayout o8;
    public float o9;
    public float p0;
    public float p1;
    public final a59 p2;
    public float p3;
    public float[] p4;
    public final float[] p5;
    public int p6;
    public final RectF p7;
    public int p8;
    public boolean p9;
    public float q0;
    public String q1;
    public boolean q2;
    public boolean q3;
    public float[] q4;
    public final float[] q5;
    public int q6;
    public final RectF q7;
    public boolean q8;
    public float q9;
    public f59 r;
    public float r0;
    public int r1;
    public long r2;
    public boolean r3;
    public int r4;
    public final boolean[] r5;
    public int r6;
    public final RectF r7;
    public final String r8;
    public float r9;
    public float s;
    public float s0;
    public String s1;
    public long s2;
    public byte s3;
    public int s4;
    public int s5;
    public float s6;
    public final RectF s7;
    public final String s8;
    public float s9;
    public float t0;
    public String t1;
    public long t2;
    public final float[] t3;
    public PorterDuffColorFilter t4;
    public float t5;
    public float t6;
    public final RectF t7;
    public en t8;
    public final OverScroller t9;
    public int u0;
    public final RectF u1;
    public float u2;
    public final float[] u3;
    public int u4;
    public float u5;
    public float u6;
    public boolean u7;
    public a79 u8;
    public final ViewConfiguration u9;
    public long v0;
    public boolean v1;
    public long v2;
    public final int[] v3;
    public float v4;
    public StaticLayout v5;
    public float v6;
    public boolean v7;
    public long v8;
    public VelocityTracker v9;
    public long w;
    public final r39 w0;
    public float w1;
    public final RectF w2;
    public final int[] w3;
    public float w4;
    public boolean w5;
    public final float[] w6;
    public float w7;
    public boolean w8;
    public boolean w9;
    public float x;
    public q39 x0;
    public float x1;
    public boolean x2;
    public final float[] x3;
    public float x4;
    public final float[] x5;
    public final Paint x6;
    public float x7;
    public c7c x8;
    public boolean x9;
    public float y;
    public q39 y0;
    public long y1;
    public float y2;
    public final float[] y3;
    public float y4;
    public final float[] y5;
    public float y6;
    public long y7;
    public TLRPC.Document y8;
    public final a59 y9;
    public boolean z0;
    public final ArrayList z1;
    public String z2;
    public float z3;
    public float z4;
    public final float[] z5;
    public boolean z6;
    public boolean z7;
    public long z8;
    public final RippleDrawable[] z9;
    public static final String[] K9 = {"❤️", "🔥", "🎉", "😎", "🚀", "💎", "💙", "✨", "⭐", "🍀", "🐸", "🦄", "🌈", "🍕", "👻", "🍒", "🌸", "⚡", "🏆", "🎁", "👀", "😍", "🥳", "🤩", "🐱", "🐶", "🦋", "🌙", "☀️", "🍓", "🍩", "🎈", "🎮", "🎧", "💜", "🌊"};
    public static int O9 = k41.c("Black");
    public static int P9 = k41.c("Neon Blue");
    public static final int Q9 = pm.M(70.0f);
    public static final float T9 = 0.309017f;
    public static final float U9 = 0.95105654f;
    public static final t43 Z9 = new t43(0.16d, 1.0d, 0.3d, 1.0d);

    /* JADX WARN: Type inference failed for: r11v18, types: [a59] */
    /* JADX WARN: Type inference failed for: r3v26, types: [a59] */
    public h59(Context context, int i, String str, String str2, boolean z, ej4 ej4Var) {
        super(context);
        q39 c;
        final byte b = 1;
        this.a = true;
        this.s = 1.0f;
        this.H = AnimationUtils.currentAnimationTimeMillis();
        this.I = new Matrix();
        this.J = new e59();
        this.M = new ArrayList();
        this.N = new HashMap();
        Paint paint = new Paint(3);
        PorterDuff.Mode mode = PorterDuff.Mode.SRC_IN;
        paint.setColorFilter(new PorterDuffColorFilter(-1, mode));
        this.Q = -1.0f;
        this.w0 = new r39();
        this.A0 = true;
        this.B0 = true;
        this.H0 = 0.0f;
        this.K0 = 1.0f;
        this.L0 = new TextPaint(1);
        this.M0 = "";
        this.N0 = "";
        this.Q0 = new float[ws7.q5];
        this.R0 = new float[ws7.q5];
        this.S0 = new float[ws7.q5];
        this.T0 = new float[ws7.q5];
        this.U0 = new float[ws7.q5];
        this.V0 = new float[ws7.q5];
        this.W0 = new float[ws7.q5];
        this.X0 = new float[ws7.q5];
        this.Y0 = new float[ws7.q5];
        this.Z0 = new float[ws7.q5];
        this.a1 = new float[ws7.q5];
        this.b1 = new float[ws7.q5];
        this.c1 = new float[ws7.q5];
        this.d1 = new float[ws7.q5];
        this.e1 = new byte[ws7.q5];
        this.f1 = new boolean[ws7.q5];
        this.i1 = new Random();
        final byte b2 = 0;
        this.l1 = 0;
        this.u1 = new RectF();
        this.z1 = new ArrayList();
        this.C1 = new HashMap();
        this.D1 = new Paint(1);
        this.E1 = new Paint(1);
        this.F1 = new Paint(1);
        this.G1 = new TextPaint(1);
        this.H1 = new TextPaint(1);
        this.I1 = new Path();
        this.J1 = new Path();
        this.K1 = new RectF();
        this.N1 = -1;
        this.Z1 = new Paint(1);
        this.a2 = rf6.M0(2131746001, null);
        this.d2 = new Paint(1);
        this.f2 = 1;
        this.h2 = new HashMap();
        this.m2 = new int[3];
        this.o2 = new wv2(this, (byte) 4);
        this.p2 = new Runnable(this) { // from class: a59
            public final /* synthetic */ h59 b;

            {
                this.b = this;
            }

            @Override // java.lang.Runnable
            public final void run() {
                TLRPC.Document document;
                int lastIndexOf;
                int M;
                byte b3 = b2;
                h59 h59Var = this.b;
                switch (b3) {
                    case 0:
                        ArrayList arrayList = h59Var.z1;
                        for (int i2 = 0; i2 < Math.min(arrayList.size(), 9); i2++) {
                            nxc nxcVar = (nxc) arrayList.get(i2);
                            ArrayList<hwc> arrayList2 = nxcVar.attributes;
                            int size = arrayList2.size();
                            int i3 = 0;
                            while (i3 < size) {
                                hwc hwcVar = arrayList2.get(i3);
                                i3++;
                                hwc hwcVar2 = hwcVar;
                                if ((hwcVar2 instanceof vwc) && (document = ((vwc) hwcVar2).document) != null) {
                                    h59Var.g0(nxcVar.id, document);
                                }
                            }
                            h59Var.l1(nxcVar);
                        }
                        break;
                    default:
                        ArrayList arrayList3 = h59Var.M;
                        if (h59Var.j1 >= 0.5f && h59Var.l1 == 1 && !h59Var.x9) {
                            float f = h59Var.q9;
                            float f2 = h59Var.r9;
                            float width = (h59Var.getWidth() - pm.M(28.0f)) / 6.0f;
                            float f3 = h59Var.n1 + f2;
                            RectF rectF = h59Var.D7;
                            float M2 = f3 - (rectF.top + pm.M(16.0f));
                            int i4 = -1;
                            if (M2 >= 0.0f && f >= pm.M(14.0f) && f2 >= rectF.top + pm.M(8.0f) && (M = (((int) (M2 / width)) * 6) + ((int) ((f - pm.M(14.0f)) / width))) >= 0 && M < 36) {
                                i4 = M;
                            }
                            if (i4 >= 0) {
                                String[] strArr = h59.K9;
                                if (arrayList3.contains(strArr[i4]) && (lastIndexOf = arrayList3.lastIndexOf(strArr[i4])) >= 0) {
                                    arrayList3.remove(lastIndexOf);
                                    h59Var.c();
                                    h59Var.i0();
                                    break;
                                }
                            }
                        }
                        break;
                }
            }
        };
        this.u2 = 1.0f;
        this.w2 = new RectF();
        TextPaint textPaint = new TextPaint(1);
        this.D2 = textPaint;
        textPaint.setTypeface(pm.o());
        this.K2 = -1;
        this.O2 = -1.0f;
        this.V2 = -1.0f;
        this.X2 = -1L;
        this.Y2 = "";
        this.Z2 = -1.0f;
        this.c3 = new Paint(3);
        this.h3 = 1.0f;
        this.l3 = new Paint(2);
        this.m3 = new Paint(3);
        this.n3 = new Matrix();
        this.o3 = new RectF();
        this.t3 = new float[14];
        this.u3 = new float[14];
        this.v3 = new int[7];
        this.w3 = new int[7];
        this.x3 = new float[15];
        this.y3 = new float[15];
        this.z3 = -1.0f;
        this.A3 = new double[3];
        this.B3 = new double[3];
        this.C3 = new double[3];
        this.D3 = pm.m;
        this.E3 = pm.n;
        this.L3 = new Paint(2);
        this.M3 = new RectF();
        this.Q3 = 5.0f;
        this.R3 = -0.7071f;
        this.S3 = 0.7071f;
        this.V3 = new d59();
        this.X3 = 1.0f;
        this.Y3 = -1.0f;
        this.a4 = new Path();
        this.d4 = -1.0f;
        this.e4 = -1.0f;
        this.f4 = -1.0f;
        Paint paint2 = new Paint(2);
        this.g4 = paint2;
        PorterDuff.Mode mode2 = PorterDuff.Mode.DST_OUT;
        paint2.setXfermode(new PorterDuffXfermode(mode2));
        this.h4 = new int[1024];
        this.i4 = new int[1024];
        this.j4 = new float[1024];
        this.k4 = new float[1024];
        this.l4 = new float[1024];
        this.m4 = new float[1024];
        this.s4 = -1;
        this.u4 = -1;
        this.B4 = new long[2048];
        this.C4 = new float[2048];
        this.D4 = new float[2048];
        this.E4 = new float[2048];
        this.F4 = new float[2048];
        this.G4 = new long[2048];
        this.H4 = new boolean[2048];
        Paint paint3 = new Paint(2);
        this.I4 = paint3;
        paint3.setColorFilter(new PorterDuffColorFilter(-1, mode));
        this.J4 = (float) Math.random();
        this.K4 = new Paint(2);
        this.L4 = new Paint(2);
        this.M4 = new RectF();
        this.N4 = new float[96];
        this.O4 = new float[96];
        this.P4 = new float[96];
        this.Q4 = new float[96];
        this.R4 = new float[96];
        this.S4 = new long[96];
        this.W4 = new Paint(2);
        Paint paint4 = new Paint(2);
        this.X4 = paint4;
        paint4.setColorFilter(new PorterDuffColorFilter(-1, mode));
        this.Y4 = new RectF();
        this.Z4 = 1.0f;
        this.a5 = 1.0f;
        this.c5 = true;
        this.d5 = 1.0f;
        this.i5 = new Paint(2);
        this.j5 = new Rect();
        this.k5 = new RectF();
        this.l5 = new int[4];
        this.m5 = new float[4];
        this.n5 = new float[4];
        this.o5 = new float[240];
        this.p5 = new float[240];
        this.q5 = new float[240];
        this.r5 = new boolean[240];
        this.x5 = new float[240];
        this.y5 = new float[240];
        this.z5 = new float[240];
        this.A5 = new float[240];
        this.B5 = new float[240];
        this.C5 = new float[240];
        this.D5 = new float[240];
        this.E5 = new float[240];
        this.F5 = new float[240];
        this.G5 = new float[240];
        this.H5 = new float[240];
        this.I5 = new float[240];
        this.J5 = new boolean[240];
        Shader.TileMode tileMode = Shader.TileMode.CLAMP;
        LinearGradient linearGradient = new LinearGradient(0.0f, 0.0f, 1.0f, 0.0f, -16777216, 0, tileMode);
        this.L5 = linearGradient;
        Paint paint5 = new Paint(1);
        this.M5 = paint5;
        paint5.setShader(linearGradient);
        paint5.setXfermode(new PorterDuffXfermode(mode2));
        this.N5 = new Path();
        this.O5 = new TextPaint(65);
        this.S5 = new RectF();
        this.T5 = new RectF();
        this.U5 = new Path();
        this.V5 = new float[7];
        this.X5 = new Matrix();
        this.Y5 = new Matrix();
        this.Z5 = new LinearGradient(0.0f, 0.0f, 1.0f, 0.0f, new int[]{16777215, -1, 16777215}, new float[]{0.0f, 0.88f, 1.0f}, tileMode);
        this.a6 = new LongSparseArray();
        this.b6 = new Path();
        this.d6 = new RectF();
        this.e6 = new RectF();
        this.f6 = new RectF();
        this.g6 = new LinearGradient(0.0f, 0.0f, 1.0f, 0.0f, 16777215, -1, tileMode);
        this.h6 = new LinearGradient(0.0f, 0.0f, 1.0f, 0.0f, -1, 16777215, tileMode);
        this.i6 = new Matrix();
        this.j6 = new Paint();
        this.u6 = 0.85f;
        this.w6 = new float[ws7.q5];
        Paint paint6 = new Paint();
        this.x6 = paint6;
        PorterDuff.Mode mode3 = PorterDuff.Mode.DST_IN;
        paint6.setXfermode(new PorterDuffXfermode(mode3));
        this.y6 = 1.0f;
        this.z6 = true;
        this.D6 = -1.0f;
        this.E6 = -1;
        this.G6 = new SparseIntArray();
        this.H6 = -1;
        this.K6 = -1;
        this.L6 = new SweepGradient[4];
        this.X6 = new c59(this);
        this.f7 = new Matrix();
        this.g7 = new Path();
        this.h7 = new RectF();
        this.i7 = new Path();
        this.j7 = new Path();
        this.k7 = -1;
        this.l7 = new RectF();
        this.m7 = new Matrix();
        this.n7 = new SparseArray();
        this.p7 = new RectF();
        this.q7 = new RectF();
        this.r7 = new RectF();
        this.s7 = new RectF();
        this.t7 = new RectF();
        this.w7 = 1.0f;
        this.x7 = 1.0f;
        this.A7 = 1.0f;
        this.B7 = 1.0f;
        this.D7 = new RectF();
        this.I7 = new RectF();
        LinearGradient linearGradient2 = new LinearGradient(0.0f, 0.0f, 0.0f, 1.0f, new int[]{0, 805306368, -1627389952, -285212672, -16777216}, new float[]{0.0f, 0.25f, 0.5f, 0.75f, 1.0f}, tileMode);
        this.J7 = linearGradient2;
        Paint paint7 = new Paint();
        this.K7 = paint7;
        paint7.setXfermode(new PorterDuffXfermode(mode3));
        paint7.setShader(linearGradient2);
        this.L7 = new Matrix();
        this.M7 = new RectF[]{new RectF(), new RectF(), new RectF(), new RectF(), new RectF(), new RectF()};
        this.N7 = -1.0f;
        this.O7 = -1.0f;
        this.R7 = new RectF();
        this.S7 = new HashMap();
        this.T7 = new HashMap();
        this.U7 = -1;
        this.V7 = O9;
        this.Y7 = -1;
        this.Z7 = -1;
        this.d8 = pm.M(20.17f);
        this.e8 = -1;
        this.g8 = -1L;
        this.h8 = 1.0f;
        this.i8 = new RectF();
        this.j8 = new TextPaint(1);
        this.k8 = new TextPaint(1);
        this.l8 = new TextPaint(1);
        TextPaint textPaint2 = new TextPaint(ws7.M1);
        this.n8 = textPaint2;
        textPaint2.setXfermode(new PorterDuffXfermode(mode2));
        this.r8 = rf6.M0(2131746023, null);
        this.s8 = rf6.M0(2131746033, null);
        int[] iArr = k41.b;
        this.A8 = new LinearGradient[iArr.length];
        this.B8 = new int[iArr.length];
        this.C8 = new kq9();
        this.D8 = -100;
        this.E8 = -100;
        this.H8 = new RectF[]{new RectF(), new RectF(), new RectF()};
        this.R8 = new Path();
        this.S8 = new RectF();
        this.T8 = new RectF();
        this.U8 = new RectF();
        this.Z8 = new Paint(3);
        this.a9 = new Paint(1);
        this.b9 = new RectF();
        this.l9 = -1.0f;
        this.t9 = new OverScroller(getContext());
        this.u9 = ViewConfiguration.get(getContext());
        this.y9 = new Runnable(this) { // from class: a59
            public final /* synthetic */ h59 b;

            {
                this.b = this;
            }

            @Override // java.lang.Runnable
            public final void run() {
                TLRPC.Document document;
                int lastIndexOf;
                int M;
                byte b3 = b;
                h59 h59Var = this.b;
                switch (b3) {
                    case 0:
                        ArrayList arrayList = h59Var.z1;
                        for (int i2 = 0; i2 < Math.min(arrayList.size(), 9); i2++) {
                            nxc nxcVar = (nxc) arrayList.get(i2);
                            ArrayList<hwc> arrayList2 = nxcVar.attributes;
                            int size = arrayList2.size();
                            int i3 = 0;
                            while (i3 < size) {
                                hwc hwcVar = arrayList2.get(i3);
                                i3++;
                                hwc hwcVar2 = hwcVar;
                                if ((hwcVar2 instanceof vwc) && (document = ((vwc) hwcVar2).document) != null) {
                                    h59Var.g0(nxcVar.id, document);
                                }
                            }
                            h59Var.l1(nxcVar);
                        }
                        break;
                    default:
                        ArrayList arrayList3 = h59Var.M;
                        if (h59Var.j1 >= 0.5f && h59Var.l1 == 1 && !h59Var.x9) {
                            float f = h59Var.q9;
                            float f2 = h59Var.r9;
                            float width = (h59Var.getWidth() - pm.M(28.0f)) / 6.0f;
                            float f3 = h59Var.n1 + f2;
                            RectF rectF = h59Var.D7;
                            float M2 = f3 - (rectF.top + pm.M(16.0f));
                            int i4 = -1;
                            if (M2 >= 0.0f && f >= pm.M(14.0f) && f2 >= rectF.top + pm.M(8.0f) && (M = (((int) (M2 / width)) * 6) + ((int) ((f - pm.M(14.0f)) / width))) >= 0 && M < 36) {
                                i4 = M;
                            }
                            if (i4 >= 0) {
                                String[] strArr = h59.K9;
                                if (arrayList3.contains(strArr[i4]) && (lastIndexOf = arrayList3.lastIndexOf(strArr[i4])) >= 0) {
                                    arrayList3.remove(lastIndexOf);
                                    h59Var.c();
                                    h59Var.i0();
                                    break;
                                }
                            }
                        }
                        break;
                }
            }
        };
        this.z9 = new RippleDrawable[12];
        ColorStateList.valueOf(738197503);
        ColorStateList.valueOf(335544320);
        this.A9 = -1;
        this.B9 = new Paint(1);
        this.C9 = new Path();
        this.D9 = new float[12];
        this.E9 = new float[12];
        this.F9 = new long[12];
        this.G9 = new long[12];
        this.H9 = new float[12];
        this.I9 = new float[12];
        this.J9 = new Rect[12];
        for (int i2 = 0; i2 < 12; i2++) {
            this.J9[i2] = new Rect();
        }
        this.b = i;
        this.d = str;
        this.f = str2;
        this.h = z;
        this.c = ej4Var;
        this.Q1 = w(R.drawable.msg_share);
        this.R1 = w(R.drawable.msg_download);
        this.S1 = w(R.drawable.msg_qr_scan);
        this.Z1.setTypeface(pm.o());
        Drawable w = w(R.drawable.msg_colors);
        this.T1 = w;
        Drawable w2 = w(R.drawable.input_smile);
        this.U1 = w2;
        Drawable w3 = w(R.drawable.menu_gift);
        this.V1 = w3;
        this.b2 = new ze0(true);
        this.W1 = w(R.drawable.msg_retry);
        this.X1 = w(R.drawable.msg_recent);
        this.Y1 = new i59();
        this.O1 = w(R.drawable.msg_copy);
        this.P1 = w(R.drawable.menu_premium_main);
        this.o7 = new Drawable[]{w, w2, w3};
        a79 a79Var = new a79(R.raw.plane_logo_plain, pm.M(60.0f), pm.M(60.0f), false, null);
        this.c2 = a79Var;
        a79Var.N(this);
        a79Var.G(1);
        a79Var.setCallback(this);
        a79Var.start();
        Paint paint8 = this.d2;
        Paint.Style style = Paint.Style.STROKE;
        paint8.setStyle(style);
        this.d2.setStrokeCap(Paint.Cap.ROUND);
        this.d2.setXfermode(new PorterDuffXfermode(PorterDuff.Mode.CLEAR));
        this.G1.setTextSize(pm.M(11.0f));
        this.H1.setTypeface(pm.o());
        this.E1.setStyle(style);
        wo woVar = new wo(false, true, true);
        this.P0 = woVar;
        woVar.w(pm.M(11.0f));
        woVar.n(0.35f, 280L, t43.h);
        woVar.setCallback(this);
        woVar.b = 3;
        f59 t = t(O9);
        this.n = t;
        this.k7 = W0(t.c);
        if (str != null) {
            String str3 = this.d;
            if (!str3.equals(R9) || (c = S9) == null) {
                c = r39.c(str3, pm.M(240.0f), x54.c, 0.75f, null);
                this.x0 = c;
                S9 = c;
                R9 = str3;
            } else {
                this.x0 = c;
            }
            this.w0.a(c);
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
        return c50.y(f2, f3, f3, ((f2 + 1.0f) * f3 * f3 * f3) + 1.0f);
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
        en2.k(i, dArr);
        return en2.p(en2.b(Math.min(96.0d, dArr[0] + 24.0d), dArr[1] * 0.75d, dArr[2] * 0.75d), 26);
    }

    public static int a(float f, int i) {
        return en2.p(i, (int) (Utilities.l(f) * Color.alpha(i)));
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
            return vp1.v(f, 0.18f, 1.0f, 0.0f);
        }
        return 1.0f;
    }

    public static float f1(float f, float f2, float f3) {
        float l = Utilities.l((f3 - f) / (f2 - f));
        return loa.B(l, 2.0f, 3.0f, l * l);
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
        return c50.y(f2, 1.70158f, f2, (2.70158f * f2 * f2 * f2) + 1.0f);
    }

    public static float h1(int i) {
        float f = i / 255.0f;
        return f <= 0.04045f ? f / 12.92f : (float) Math.pow((f + 0.055f) / 1.055f, 2.4000000953674316d);
    }

    public static boolean i() {
        return rz.q() && a3i.e(256);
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
            return pm.V1(f + 1.0f, 1.0f - f2, loa.B(f3, 2.0f, 3.0f, f3 * f3));
        }
        float f4 = (currentAnimationTimeMillis - 0.6f) / 0.4f;
        return pm.V1(1.0f - f2, 1.0f, loa.B(f4, 2.0f, 3.0f, f4 * f4));
    }

    public static void k() {
        if (L9 == null) {
            int length = k41.b.length;
            L9 = new int[length];
            M9 = new int[length];
            N9 = new int[length];
            for (int i = 0; i < length; i++) {
                L9[i] = x(k41.b[i], false);
                M9[i] = x(k41.c[i], true);
                N9[i] = v(L9[i], M9[i]);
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
        if (en2.g(i3, i4) < 1.15d) {
            double[] dArr = new double[3];
            en2.k(i3, dArr);
            for (int i5 = 0; i5 < 40 && en2.g(i3, i4) < 1.15d; i5++) {
                double max = Math.max(0.0d, dArr[0] - 2.0d);
                dArr[0] = max;
                i3 = en2.b(max, dArr[1], dArr[2]);
            }
        }
        return en2.p(i3, 95);
    }

    public static boolean m0(float f, float f2, RectF rectF) {
        float M = pm.M(8.0f);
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
            iArr[i5] = ((((iArr[i5] >>> 24) * i4) / ws7.d4) << 24) | i3;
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

    public static Bitmap r0(e59 e59Var, Bitmap bitmap, boolean z) {
        if (z) {
            Bitmap bitmap2 = e59Var.m;
            if (bitmap2 != null && e59Var.n == bitmap && e59Var.p == e59Var.j) {
                return bitmap2;
            }
            Bitmap q0 = q0(bitmap, bitmap2, e59Var.j);
            e59Var.m = q0;
            e59Var.n = bitmap;
            e59Var.p = e59Var.j;
            return q0;
        }
        Bitmap bitmap3 = e59Var.k;
        if (bitmap3 != null && e59Var.l == bitmap && e59Var.o == e59Var.j) {
            return bitmap3;
        }
        Bitmap q02 = q0(bitmap, bitmap3, e59Var.j);
        e59Var.k = q02;
        e59Var.l = bitmap;
        e59Var.o = e59Var.j;
        return q02;
    }

    public static void s(int[] iArr, byte[] bArr, int i) {
        int i2 = 16777215 & i;
        int i3 = i >>> 24;
        for (int i4 = 0; i4 < iArr.length; i4++) {
            iArr[i4] = ((((bArr[i4] & ws7.d4) * i3) / ws7.d4) << 24) | i2;
        }
    }

    public static float s1(float f, float f2, float f3) {
        float O = (f - f3) / pm.O(1.7f);
        float O2 = f2 / pm.O(3.2f);
        return pm.O(3.6f) * (((v1(O * 2.6f, O2 * 1.7f, 91) * 0.32f) + (v1(O, O2, 17) * 0.68f)) - 0.5f);
    }

    private void setPattern(e59 e59Var) {
        if (!this.k2) {
            e59Var.h = this.s < 1.0f && this.r != null;
            if (e59Var.a == 2) {
                Z(e59Var);
                if (e59Var.e == null) {
                    e59Var.f = this.l2;
                }
            }
            e59 e59Var2 = this.K;
            if (e59Var2 != null && e59Var2 != this.J) {
                P0(e59Var2);
            }
            this.K = this.J;
            this.J = e59Var;
            this.L = AnimationUtils.currentAnimationTimeMillis();
            invalidate();
            return;
        }
        e59 e59Var3 = this.K;
        if (e59Var3 != null && e59Var3 != this.J) {
            P0(e59Var3);
        }
        e59 e59Var4 = this.J;
        if (e59Var4 != e59Var) {
            P0(e59Var4);
        }
        this.K = null;
        this.J = e59Var;
        if (e59Var.a == 2) {
            Z(e59Var);
            if (e59Var.e == null) {
                e59Var.f = this.l2;
            }
        }
        this.L = AnimationUtils.currentAnimationTimeMillis() - 10000;
        invalidate();
    }

    private void setSceneFromCard(f59 f59Var) {
        Y0(f59Var, getWidth() / 2.0f, (l() / 2.0f) + m());
        if (this.k2) {
            return;
        }
        this.u2 = j(this.s2, 0.03f, 0.005f);
        this.s2 = AnimationUtils.currentAnimationTimeMillis();
    }

    public static f59 t(int i) {
        f59 f59Var = new f59();
        f59Var.a = (byte) 0;
        f59Var.f = i;
        if (i == P9) {
            f59Var.b = -12602881;
            f59Var.c = -15308082;
            f59Var.d = k41.d[i];
        } else {
            f59Var.b = x(k41.b[i], false);
            f59Var.c = x(k41.c[i], true);
            f59Var.d = k41.d[i];
        }
        if (i == P9) {
            f59Var.e = -16747023;
        } else {
            k();
            f59Var.e = N9[i];
        }
        f59Var.h = Z0(f59Var.b);
        f59Var.g = r39.k(0.5f, f59Var.b, f59Var.c);
        return f59Var;
    }

    public static int u(f59 f59Var) {
        int i;
        double d;
        if (f59Var != null) {
            i = en2.f(0.5f, f59Var.b, f59Var.c);
            d = en2.h(f59Var.b);
        } else {
            i = -16777216;
            d = 0.3d;
        }
        float[] fArr = oqg.b;
        float max = (fArr[10] / 100.0f) * ((float) Math.max(0.0d, Math.min(1.0d, (0.85d - d) / 0.45d)));
        float f = (fArr[11] / 100.0f) + 1.0f;
        float f2 = ((0.5f - (f * 0.5f)) + max) * 255.0f;
        return en2.l(f59Var != null ? f59Var.h : TLObject.FLAG_30, en2.l(g((fArr[3] + fArr[9]) / 100.0f, 16777215), Color.rgb(Math.max(0, Math.min(ws7.d4, Math.round((Color.red(i) * f) + f2))), Math.max(0, Math.min(ws7.d4, Math.round((Color.green(i) * f) + f2))), Math.max(0, Math.min(ws7.d4, Math.round((f * Color.blue(i)) + f2))))));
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
        float B = loa.B(f2, 2.0f, 3.0f, f2 * f2);
        float c0 = c0(Math.sin(floor * 127.1d) * 43758.5453d);
        return ((c0(Math.sin((floor + 1) * 127.1d) * 43758.5453d) - c0) * B) + c0;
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
        float B = loa.B(f3, 2.0f, 3.0f, f3 * f3);
        float B2 = loa.B(f4, 2.0f, 3.0f, f4 * f4);
        float k0 = k0(floor, floor2, i);
        int i2 = floor + 1;
        float k02 = k0(i2, floor2, i);
        int i3 = floor2 + 1;
        float k03 = k0(floor, i3, i);
        float k04 = k0(i2, i3, i);
        float A = of4.A(k02, k0, B, k0);
        return (((((k04 - k03) * B) + k03) - A) * B2) + A;
    }

    public static int w0(float f) {
        float max = Math.max(0.0f, Math.min(1.0f, f));
        return Math.round(Math.max(0.0f, Math.min(1.0f, max <= 0.0031308f ? max * 12.92f : (((float) Math.pow(max, 0.4166666567325592d)) * 1.055f) - 0.055f)) * 255.0f);
    }

    public static int x(int i, boolean z) {
        double[] dArr = new double[3];
        en2.k(i, dArr);
        if (!z) {
            return i;
        }
        double max = Math.max(0.0d, dArr[0] - 3.0d);
        dArr[0] = max;
        double d = dArr[1] * 1.03d;
        dArr[1] = d;
        double d2 = dArr[2] * 1.03d;
        dArr[2] = d2;
        return en2.b(max, d, d2);
    }

    public static PorterDuffColorFilter x0(e59 e59Var) {
        float[] fArr = oqg.b;
        int i = ((int) (fArr[14] * 10.0f)) ^ e59Var.s;
        PorterDuffColorFilter porterDuffColorFilter = e59Var.u;
        if (porterDuffColorFilter != null && e59Var.t == i) {
            return porterDuffColorFilter;
        }
        e59Var.t = i;
        PorterDuffColorFilter porterDuffColorFilter2 = new PorterDuffColorFilter(en2.f(fArr[14] / 100.0f, e59Var.s, -1), PorterDuff.Mode.SRC_IN);
        e59Var.u = porterDuffColorFilter2;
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
        float V1;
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
        float y;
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
        if (this.Z4 >= 1.0f) {
            V1 = 1.0f;
        } else {
            boolean z3 = this.c5;
            float f18 = this.d5;
            V1 = z3 ? pm.V1(0.9f, 1.0f, f18) : pm.V1(0.92f, 1.0f, f18);
        }
        float l2 = 1.0f - (this.s2 == 0 ? 1.0f : Utilities.l((AnimationUtils.currentAnimationTimeMillis() - this.s2) / 320.0f));
        float j = (((this.u2 - 1.0f) * l2 * l2) + j(this.s2, 0.03f, 0.005f)) * V1;
        if (this.v0 != 0) {
            float currentAnimationTimeMillis = (AnimationUtils.currentAnimationTimeMillis() - this.v0) / 360.0f;
            if (currentAnimationTimeMillis >= 1.0f) {
                this.v0 = 0L;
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
        this.K1.set(f20, m, f21, f22);
        this.F1.setColor(-1);
        RectF rectF2 = this.K1;
        int p = en2.p(en2.f(0.4f, N0(), -16777216), 16);
        Bitmap bitmap2 = this.f5;
        int i16 = 3;
        if (bitmap2 == null) {
            K0();
            i4 = 2;
            f = 2.0f;
            i3 = 1;
            i2 = 0;
        } else {
            f = 2.0f;
            byte[] bArr = V9;
            int i17 = W9;
            i2 = 0;
            if (p != this.h5) {
                this.h5 = p;
                s(this.g5, bArr, p);
                bitmap2.setPixels(this.g5, 0, i17, 0, 0, i17, i17);
                bitmap = bitmap2;
            } else {
                bitmap = bitmap2;
            }
            float f23 = X9 * 4.0f;
            float f24 = Y9 * 4.0f;
            float M = pm.M(4.0f);
            i3 = 1;
            int[] iArr = this.l5;
            iArr[0] = 0;
            int i18 = Y9;
            iArr[1] = i18;
            iArr[2] = i17 - i18;
            iArr[3] = i17;
            float[] fArr7 = this.m5;
            i4 = 2;
            float f25 = rectF2.left - f23;
            fArr7[0] = f25;
            fArr7[1] = f25 + f24;
            float f26 = rectF2.right + f23;
            fArr7[3] = f26;
            fArr7[2] = f26 - f24;
            float[] fArr8 = this.n5;
            float f27 = (rectF2.top - f23) + M;
            fArr8[0] = f27;
            fArr8[1] = f27 + f24;
            float f28 = rectF2.bottom + f23 + M;
            fArr8[3] = f28;
            fArr8[2] = f28 - f24;
            for (int i19 = 0; i19 < i16; i19++) {
                int i20 = 0;
                while (i20 < i16) {
                    Rect rect = this.j5;
                    int[] iArr2 = this.l5;
                    int i21 = i20 + 1;
                    int i22 = i16;
                    int i23 = i19 + 1;
                    rect.set(iArr2[i20], iArr2[i19], iArr2[i21], iArr2[i23]);
                    RectF rectF3 = this.k5;
                    float[] fArr9 = this.m5;
                    float f29 = fArr9[i20];
                    float[] fArr10 = this.n5;
                    rectF3.set(f29, fArr10[i19], fArr9[i21], fArr10[i23]);
                    canvas2.drawBitmap(bitmap, this.j5, this.k5, this.i5);
                    i20 = i21;
                    i16 = i22;
                }
            }
        }
        int i24 = i16;
        canvas2.drawRoundRect(this.K1, pm.M(30.0f), pm.M(30.0f), this.F1);
        this.w0.r.set(f20, m, f21, f22);
        int N0 = N0();
        float f30 = 0.7f * width;
        float f31 = (width - f30) / f;
        float f32 = f20 + f31;
        float V12 = pm.V1(width * 0.12f, f31, this.M2) + m;
        r39 r39Var = this.w0;
        if (r39Var.y != N0 || r39Var.z == null) {
            r39Var.y = N0;
            r39Var.z = new PorterDuffColorFilter(N0, PorterDuff.Mode.SRC_IN);
        }
        this.w0.e(canvas2, f32, V12, f30);
        float f33 = (this.w0.m == null ? 0.0f : (r11.k * f30) / r11.b) / f;
        float f34 = f30 / f;
        float f35 = f32 + f34;
        float f36 = f34 + V12;
        float T = T(1.0f);
        canvas2.save();
        canvas2.scale(T, T, f35, f36);
        this.D1.setColor(N0);
        canvas2.drawCircle(f35, f36, f33, this.D1);
        r39 r39Var2 = this.w0;
        if (r39Var2.q == i4) {
            f2 = 1.0f;
            i5 = N0;
            if (r39Var2.p == 0) {
                currentTimeMillis = -1;
                f3 = 0.12f;
                f4 = f33;
            } else {
                f3 = 0.12f;
                f4 = f33;
                currentTimeMillis = System.currentTimeMillis() - r39Var2.p;
            }
            l = (!this.d3 || currentTimeMillis == Long.MAX_VALUE) ? f2 : currentTimeMillis < 0 ? 0.0f : Utilities.l(currentTimeMillis / 500.0f);
            if (l < f2) {
                f5 = f30;
                f6 = f4;
                y = f2;
            } else {
                f5 = f30;
                f6 = f4;
                y = c50.y((float) Math.sin(l * 3.141592653589793d), 0.015f, l, f2 - ((float) Math.pow(f2 - l, 3.0d)));
            }
            if (y <= 0.004f) {
                canvas2.save();
                this.N5.rewind();
                f7 = 0.004f;
                this.N5.addCircle(f35, f36, f6, Path.Direction.CW);
                canvas2.clipPath(this.N5);
                float min = (f2 - Math.min(f2, y)) * f6 * 0.55f;
                float f37 = (y * 0.5f) + 0.5f;
                canvas2.translate(-min, min);
                canvas2.scale(f37, f37, f35, f36);
                if (!this.d3 || this.b3 == null) {
                    this.c2.setAlpha((int) (Utilities.l(l * f) * 255.0f));
                    this.c2.setBounds((int) (f35 - f6), (int) (f36 - f6), (int) (f35 + f6), (int) (f36 + f6));
                    this.c2.draw(canvas2);
                    this.c2.setAlpha(ws7.d4);
                } else {
                    this.l7.set(f35 - f6, f36 - f6, f35 + f6, f36 + f6);
                    canvas2.drawBitmap(this.b3, (Rect) null, this.l7, this.c3);
                }
                canvas2.restore();
            } else {
                f7 = 0.004f;
            }
            canvas2.restore();
            i6 = (int) width;
            textPaint = this.O5;
            staticLayout = this.Q5;
            if (staticLayout == null && this.R5 == i6) {
                f8 = V12;
            } else {
                this.R5 = i6;
                str = this.f;
                if (str == null) {
                    str = "";
                }
                String upperCase = str.toUpperCase();
                textPaint.setTypeface(pm.r1("fonts/rcondensedbold.ttf"));
                int M2 = i6 - (pm.M(20.0f) << 1);
                this.Q5 = null;
                i7 = i2;
                while (i7 <= 2) {
                    if (i7 == 0) {
                        this.P5 = w(R.drawable.qr_at_large);
                        textPaint.setTextSize(pm.M(30.0f));
                    } else if (i7 == i3) {
                        this.P5 = w(R.drawable.qr_at_medium);
                        textPaint.setTextSize(pm.M(25.0f));
                    } else {
                        this.P5 = w(R.drawable.qr_at_small);
                        textPaint.setTextSize(pm.M(19.0f));
                    }
                    Drawable drawable = this.P5;
                    int i25 = i2;
                    drawable.setBounds(i25, i25, drawable.getIntrinsicWidth(), this.P5.getIntrinsicHeight());
                    SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder(this.h ? c50.i(" ", upperCase) : upperCase);
                    if (this.h) {
                        f8 = V12;
                        spannableStringBuilder.setSpan(new tfa(this.P5), 0, 1, 33);
                    } else {
                        f8 = V12;
                    }
                    float width2 = this.h ? this.P5.getBounds().width() : 0;
                    float measureText = textPaint.measureText(spannableStringBuilder, this.h ? 1 : 0, spannableStringBuilder.length()) + width2;
                    if (i7 > 1 || measureText <= M2) {
                        int i26 = measureText > ((float) M2) ? 2 : 1;
                        int M3 = i26 > 1 ? pm.M(f) + (((int) (measureText + width2)) / 2) : M2;
                        if (M3 > M2) {
                            M3 = pm.M(4.0f) + (((int) (measureText + width2)) / 3);
                            i8 = i24;
                        } else {
                            i8 = i26;
                        }
                        int i27 = M3;
                        this.Q5 = o3b.c(spannableStringBuilder, textPaint, i27, Layout.Alignment.ALIGN_CENTER, 0.0f, null, Math.min(pm.M(10.0f) + i27, i6), i8, true);
                        staticLayout = this.Q5;
                    } else {
                        i7++;
                        V12 = f8;
                        i3 = 1;
                        i2 = 0;
                    }
                }
                f8 = V12;
                staticLayout = this.Q5;
            }
            staticLayout2 = staticLayout;
            if (staticLayout2 == null) {
                int i28 = i5;
                this.O5.setColor(i28);
                this.P5.setColorFilter(m1(i28));
                float descent = (this.O5.descent() - this.O5.ascent()) * staticLayout2.getLineCount();
                float f38 = f8 + f5;
                boolean z4 = this.w5 && !this.d3;
                float f39 = this.M2;
                float f40 = z4 ? f39 < 0.999f ? 1.0f : 0.0f : 1.0f - f39;
                f9 = 36.0f;
                float f41 = f;
                float x = vp1.x(width, staticLayout2.getWidth(), f41, f20);
                float M4 = ((((f22 - f38) - descent) / f41) + f38) - pm.M(4.0f);
                if (!z4 || this.v5 == staticLayout2) {
                    f13 = descent;
                    i12 = i28;
                    z = z4;
                    f14 = 0.82f;
                    f10 = 1.6f;
                } else {
                    Random random = this.i1;
                    this.v5 = staticLayout2;
                    this.s5 = 0;
                    f10 = 1.6f;
                    int max = Math.max(1, staticLayout2.getWidth());
                    int max2 = Math.max(1, staticLayout2.getHeight());
                    Bitmap createBitmap = Bitmap.createBitmap(max, max2, Bitmap.Config.ALPHA_8);
                    staticLayout2.draw(new Canvas(createBitmap));
                    int[] iArr3 = new int[max];
                    int max3 = Math.max(2, pm.M(2.0f));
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
                        this.t5 = 0.0f;
                        this.u5 = i38;
                        f14 = 0.82f;
                    } else {
                        this.t5 = i31;
                        this.u5 = Math.max(1, i33 - i31);
                        float min2 = Math.min(1.0f, Math.max(80, Math.min(ws7.d3, (int) (r4 / pm.O(1.3f)))) / i32);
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
                                if (this.s5 >= 240) {
                                    break;
                                }
                                if ((iArr5[i40] >>> 24) < i15 || random.nextFloat() > min2) {
                                    f17 = min2;
                                } else {
                                    int i41 = this.s5;
                                    this.s5 = i41 + 1;
                                    float f43 = i40;
                                    this.o5[i41] = f43;
                                    f17 = min2;
                                    this.p5[i41] = i39;
                                    this.q5[i41] = qp8.f(random, 0.18f, ((f43 - this.t5) * f16) / this.u5);
                                    this.r5[i41] = false;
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
                            canvas2.translate(x, M4);
                            float T2 = T(f40);
                            canvas2.scale(T2, T2, staticLayout2.getWidth() / 2.0f, f13 / 2.0f);
                            if (z) {
                                i9 = i12;
                                i13 = 240;
                                canvas2.saveLayer(-pm.M(8.0f), -pm.M(4.0f), pm.M(8.0f) + staticLayout2.getWidth(), pm.M(4.0f) + staticLayout2.getHeight(), null);
                                staticLayout2.draw(canvas2);
                                float f44 = this.M2 * 1.12f;
                                float f45 = this.t5;
                                float f46 = this.u5;
                                float f47 = (((f44 - 0.18f) * f46) / f14) + f45;
                                this.I.setScale(Math.max(1.0f, zo6.e(f46, f44, f14, f45) - f47), 1.0f);
                                this.I.postTranslate(f47, 0.0f);
                                this.L5.setLocalMatrix(this.I);
                                canvas2.drawRect(-pm.M(8.0f), -pm.M(4.0f), pm.M(8.0f) + staticLayout2.getWidth(), pm.M(4.0f) + staticLayout2.getHeight(), this.M5);
                                canvas.restore();
                                canvas2 = canvas;
                            } else {
                                i9 = i12;
                                i13 = 240;
                                if (f40 < 1.0f) {
                                    canvas2 = canvas;
                                    canvas2.saveLayerAlpha(0.0f, -pm.M(4.0f), staticLayout2.getWidth(), f13 + pm.M(4.0f), (int) (f40 * 255.0f));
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
                            i13 = 240;
                        }
                        if (z) {
                            boolean[] zArr2 = this.r5;
                            Random random2 = this.i1;
                            float f48 = this.M2 * 1.12f;
                            for (?? r5 = z2; r5 < this.s5; r5++) {
                                boolean z5 = this.q5[r5] < f48 ? true : z2;
                                if (!z5 || zArr2[r5] || this.O2 != 1.0f || (i14 = this.K5) >= i13) {
                                    zArr = zArr2;
                                } else {
                                    this.K5 = i14 + 1;
                                    boolean z6 = random2.nextFloat() < f3 ? true : z2;
                                    float[] fArr11 = this.x5;
                                    float[] fArr12 = this.C5;
                                    float nextFloat2 = ((random2.nextFloat() - 0.5f) * pm.M(2.0f)) + this.o5[r5] + x;
                                    fArr12[i14] = nextFloat2;
                                    fArr11[i14] = nextFloat2;
                                    float[] fArr13 = this.y5;
                                    float[] fArr14 = this.D5;
                                    zArr = zArr2;
                                    float nextFloat3 = ((random2.nextFloat() - 0.5f) * pm.M(2.0f)) + this.p5[r5] + M4;
                                    fArr14[i14] = nextFloat3;
                                    fArr13[i14] = nextFloat3;
                                    this.z5[i14] = ((random2.nextFloat() - 0.5f) * pm.M(36.0f)) + pm.M(6.0f);
                                    this.A5[i14] = -((random2.nextFloat() * pm.M(36.0f)) + pm.M(18.0f));
                                    this.B5[i14] = -((random2.nextFloat() * pm.M(70.0f)) + pm.M(60.0f));
                                    float[] fArr15 = this.E5;
                                    if (z6) {
                                        O = pm.O(f10);
                                        nextFloat = random2.nextFloat();
                                        f15 = 0.8f;
                                    } else {
                                        O = pm.O(1.2f);
                                        nextFloat = random2.nextFloat();
                                        f15 = 1.3f;
                                    }
                                    fArr15[i14] = vp1.e(f15, nextFloat, O);
                                    this.F5[i14] = qp8.f(random2, 0.4f, 0.6f);
                                    this.G5[i14] = 0.0f;
                                    this.H5[i14] = qp8.f(random2, 3.0f, 4.0f);
                                    this.I5[i14] = random2.nextFloat() * 6.2832f;
                                    this.J5[i14] = z6;
                                }
                                zArr[r5] = z5;
                                zArr2 = zArr;
                                i13 = 240;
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
            if (!this.d3 && (i10 = this.K5) > 0) {
                RectF rectF4 = this.K1;
                boolean[] zArr3 = this.J5;
                float[] fArr16 = this.I5;
                float[] fArr17 = this.H5;
                float[] fArr18 = this.E5;
                float[] fArr19 = this.D5;
                float[] fArr20 = this.C5;
                float[] fArr21 = this.B5;
                float[] fArr22 = this.F5;
                float[] fArr23 = this.y5;
                float[] fArr24 = this.x5;
                float[] fArr25 = this.G5;
                Paint paint = this.D1;
                float[] fArr26 = this.A5;
                float[] fArr27 = this.z5;
                float f49 = this.h3 * 0.016667f;
                i11 = i10 - 1;
                while (i11 >= 0) {
                    float f50 = fArr25[i11] + f49;
                    fArr25[i11] = f50;
                    if (f50 >= fArr22[i11]) {
                        fArr = fArr16;
                        int i42 = this.K5 - 1;
                        this.K5 = i42;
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
                        f11 = f49;
                        fArr2 = fArr17;
                        fArr4 = fArr18;
                        fArr5 = fArr19;
                        fArr6 = fArr20;
                        fArr3 = fArr25;
                    } else {
                        fArr = fArr16;
                        fArr26[i11] = (fArr21[i11] * f49) + fArr26[i11];
                        fArr2 = fArr17;
                        fArr3 = fArr25;
                        fArr27[i11] = loa.B(f49, f10, 1.0f, fArr27[i11]);
                        fArr26[i11] = loa.B(f49, 0.8f, 1.0f, fArr26[i11]);
                        fArr24[i11] = (fArr27[i11] * f49) + fArr24[i11];
                        float f51 = (fArr26[i11] * f49) + fArr23[i11];
                        fArr23[i11] = f51;
                        float f52 = fArr24[i11] - fArr20[i11];
                        float f53 = f51 - fArr19[i11];
                        float f54 = (f53 * f53) + (f52 * f52);
                        fArr4 = fArr18;
                        float sqrt = (float) Math.sqrt(f54);
                        float f55 = fArr3[i11] / fArr22[i11];
                        if (f55 < 0.08f) {
                            pow = f55 / 0.08f;
                            f11 = f49;
                            f12 = sqrt;
                        } else {
                            f11 = f49;
                            pow = (float) Math.pow(of4.z(f55, 0.08f, 0.92f, 1.0f), 0.550000011920929d);
                            f12 = sqrt;
                        }
                        float exp = pow * ((float) Math.exp((-f12) / pm.M(90.0f)));
                        float min3 = (1.0f - (Math.min(1.0f, f12 / pm.M(90.0f)) * 0.4f)) * (fArr4[i11] / 2.0f);
                        float hypot = (float) Math.hypot(fArr27[i11], fArr26[i11]);
                        float f56 = fArr24[i11];
                        float f57 = fArr23[i11];
                        if (hypot > 1.0f) {
                            fArr5 = fArr19;
                            float sin = ((float) Math.sin((fArr3[i11] * fArr2[i11]) + fArr[i11])) * pm.M(3.0f);
                            f56 = c50.B(-fArr26[i11], hypot, sin, f56);
                            f57 = c50.B(fArr27[i11], hypot, sin, f57);
                        } else {
                            fArr5 = fArr19;
                        }
                        float min4 = Math.min(1.0f, Math.max(Math.max(rectF4.left - f56, Math.max(0.0f, f56 - rectF4.right)), Math.max(rectF4.top - f57, Math.max(0.0f, f57 - rectF4.bottom))) / pm.M(f9));
                        paint.setColor(min4 > 0.0f ? r39.k(min4, i9, -1) : i9);
                        paint.setAlpha((int) (exp * 255.0f));
                        float min5 = Math.min(1.8f, (hypot / pm.M(220.0f)) + 1.0f);
                        canvas2.save();
                        fArr6 = fArr20;
                        rectF = rectF4;
                        canvas2.rotate((float) Math.toDegrees(Math.atan2(fArr26[i11], fArr27[i11])), f56, f57);
                        float f58 = min3 * min5;
                        this.d6.set(f56 - f58, f57 - min3, f58 + f56, f57 + min3);
                        canvas2.drawOval(this.d6, paint);
                        canvas2.restore();
                        if (zArr3[i11]) {
                            paint.setAlpha((int) (exp * f9));
                            canvas2.drawCircle(f56, f57, min3 * 2.2f, paint);
                        }
                    }
                    i11--;
                    f49 = f11;
                    fArr16 = fArr;
                    fArr25 = fArr3;
                    fArr17 = fArr2;
                    fArr18 = fArr4;
                    fArr19 = fArr5;
                    fArr20 = fArr6;
                    rectF4 = rectF;
                    f10 = 1.6f;
                }
                if (this.K5 > 0) {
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
        if (this.d3) {
        }
        if (l < f2) {
        }
        if (y <= 0.004f) {
        }
        canvas2.restore();
        i6 = (int) width;
        textPaint = this.O5;
        staticLayout = this.Q5;
        if (staticLayout == null) {
        }
        this.R5 = i6;
        str = this.f;
        if (str == null) {
        }
        String upperCase2 = str.toUpperCase();
        textPaint.setTypeface(pm.r1("fonts/rcondensedbold.ttf"));
        int M22 = i6 - (pm.M(20.0f) << 1);
        this.Q5 = null;
        i7 = i2;
        while (i7 <= 2) {
        }
        f8 = V12;
        staticLayout = this.Q5;
        staticLayout2 = staticLayout;
        if (staticLayout2 == null) {
        }
        if (!this.d3) {
            RectF rectF42 = this.K1;
            boolean[] zArr32 = this.J5;
            float[] fArr162 = this.I5;
            float[] fArr172 = this.H5;
            float[] fArr182 = this.E5;
            float[] fArr192 = this.D5;
            float[] fArr202 = this.C5;
            float[] fArr212 = this.B5;
            float[] fArr222 = this.F5;
            float[] fArr232 = this.y5;
            float[] fArr242 = this.x5;
            float[] fArr252 = this.G5;
            Paint paint2 = this.D1;
            float[] fArr262 = this.A5;
            float[] fArr272 = this.z5;
            float f492 = this.h3 * 0.016667f;
            i11 = i10 - 1;
            while (i11 >= 0) {
            }
            if (this.K5 > 0) {
            }
        }
        canvas2.restore();
    }

    public final PorterDuffColorFilter A0(e59 e59Var) {
        float[] fArr = oqg.b;
        int i = ((int) (fArr[30] * 10.0f)) ^ (e59Var.s * 31);
        PorterDuffColorFilter porterDuffColorFilter = this.t4;
        if (porterDuffColorFilter != null && this.u4 == i) {
            return porterDuffColorFilter;
        }
        this.u4 = i;
        PorterDuffColorFilter porterDuffColorFilter2 = new PorterDuffColorFilter(en2.f(fArr[30] / 100.0f, e59Var.s, -1), PorterDuff.Mode.SRC_IN);
        this.t4 = porterDuffColorFilter2;
        return porterDuffColorFilter2;
    }

    /* JADX WARN: Code restructure failed: missing block: B:13:0x0094, code lost:
    
        if (r0.F0 > 0.001f) goto L20;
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
        float e;
        h59 h59Var = this;
        Canvas canvas2 = canvas;
        float f22 = h59Var.M2;
        float f23 = h59Var.T2;
        float f24 = (1.0f - f23) * f22;
        RectF rectF7 = h59Var.S5;
        TextPaint textPaint4 = h59Var.L0;
        RectF rectF8 = h59Var.K1;
        if (f23 > 0.001f) {
            boolean z4 = f23 < 0.999f;
            if (z4) {
                canvas2.save();
                float f25 = h59Var.T2;
                f3 = 0.999f;
                f4 = 2.0f;
                canvas2.scale(f25, f25, i / 2.0f, h59Var.o());
            } else {
                f3 = 0.999f;
                f4 = 2.0f;
            }
            float o = h59Var.o();
            textPaint4.setTextSize(pm.M(11.0f));
            float measureText = textPaint4.measureText(h59Var.N0) + textPaint4.measureText(h59Var.M0) + pm.M(11.0f) + pm.M(12.0f) + pm.M(1.0f) + pm.M(11.0f);
            if (!h59Var.z0) {
                f6 = h59Var.y2;
                if (f6 > 0.0f) {
                    f5 = 8.0f;
                }
            }
            f5 = 8.0f;
            f6 = pm.M(11.0f) + h59Var.P0.c() + pm.M(f4) + pm.M(12.0f) + pm.M(f5);
            boolean z5 = h59Var.z0;
            if (!z5 && h59Var.F0 <= 0.001f) {
                h59Var.y2 = 0.0f;
            }
            float f26 = h59Var.F0;
            if (z5) {
                f26 = Math.max(f26, h59Var.J0 ? 1.0f : 0.0f);
            }
            float V1 = pm.V1(measureText, f6, f26);
            float M = pm.M(22.0f);
            float f27 = (i - V1) / f4;
            float f28 = M / f4;
            rectF8.set(f27, o - f28, V1 + f27, o + f28);
            rectF7.set(rectF8);
            if (!h59Var.c6) {
                h59Var.I6 = true;
                h59Var.J(canvas2, rectF8, f28, 1.0f);
                h59Var.I6 = false;
            }
            h59Var.M(canvas2, 9, rectF8, false);
            RectF rectF9 = h59Var.T5;
            rectF9.set(rectF8);
            float min = Math.min(0.0f, pm.O(oqg.a[1][8]));
            rectF9.inset(min, min);
            float f29 = f28 - min;
            f2 = f24;
            boolean z6 = h59Var.v2 > 0 && !h59Var.z0;
            boolean z7 = h59Var.x2;
            float[] fArr5 = h59Var.d1;
            float[] fArr6 = h59Var.c1;
            float[] fArr7 = h59Var.b1;
            float[] fArr8 = h59Var.Y0;
            float[] fArr9 = h59Var.X0;
            float[] fArr10 = h59Var.V0;
            float[] fArr11 = h59Var.U0;
            float[] fArr12 = h59Var.W0;
            float[] fArr13 = h59Var.T0;
            float[] fArr14 = h59Var.S0;
            float[] fArr15 = h59Var.a1;
            float[] fArr16 = h59Var.Z0;
            float[] fArr17 = h59Var.R0;
            float[] fArr18 = h59Var.Q0;
            boolean[] zArr = h59Var.f1;
            byte[] bArr = h59Var.e1;
            float f30 = 0.8f;
            RectF rectF10 = h59Var.w2;
            Random random3 = h59Var.i1;
            if (z7) {
                h59Var.x2 = false;
                float f31 = rectF9.left;
                z2 = 0;
                textPaint2 = textPaint4;
                fArr = fArr6;
                rectF10.set(f31, rectF9.top, (rectF9.width() * h59Var.F0 * h59Var.K0) + f31, rectF9.bottom);
                float M2 = pm.M(3.0f);
                float centerX = rectF8.centerX();
                float centerY = rectF8.centerY();
                int max = Math.max(1, (int) (rectF10.width() / M2));
                int max2 = Math.max(1, (int) (rectF10.height() / M2));
                float min2 = Math.min(1.0f, 260.0f / (max * max2));
                int i6 = 0;
                while (i6 < max2) {
                    float f32 = min2;
                    int i7 = 0;
                    while (i7 < max) {
                        if (random3.nextFloat() <= f32) {
                            i4 = max2;
                            f20 = f28;
                            if (h59Var.g1 >= 320) {
                                i3 = i7;
                                i5 = i6;
                                f19 = M;
                            } else {
                                float nextFloat2 = ((((random3.nextFloat() - 0.5f) * f30) + i7 + 0.5f) * M2) + rectF10.left;
                                float nextFloat3 = ((((random3.nextFloat() - 0.5f) * f30) + i6 + 0.5f) * M2) + rectF10.top;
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
                                        f28 = f20;
                                        z6 = z3;
                                        fArr5 = fArr4;
                                        M = f19;
                                        i6 = i5;
                                        f30 = 0.8f;
                                    }
                                } else {
                                    i5 = i6;
                                    f19 = M;
                                    z3 = z6;
                                    fArr4 = fArr5;
                                }
                                float f33 = nextFloat2 - centerX;
                                float f34 = nextFloat3 - centerY;
                                float max3 = Math.max(1.0f, (float) Math.hypot(f33, f34));
                                float f35 = f33 / max3;
                                float f36 = f34 / max3;
                                float nextFloat4 = (random3.nextFloat() * pm.M(140.0f)) + pm.M(60.0f);
                                boolean z8 = random3.nextFloat() < 0.15f;
                                int i8 = h59Var.g1;
                                h59Var.g1 = i8 + 1;
                                bArr[i8] = (byte) (z8 ? 4 : 3);
                                zArr[i8] = false;
                                fArr18[i8] = nextFloat2;
                                fArr17[i8] = nextFloat3;
                                fArr16[i8] = nextFloat2;
                                fArr15[i8] = nextFloat3;
                                i3 = i7;
                                fArr14[i8] = ((random3.nextFloat() - 0.5f) * pm.M(60.0f)) + (f35 * nextFloat4);
                                fArr13[i8] = ((random3.nextFloat() - 0.5f) * pm.M(60.0f)) + ((f36 * nextFloat4) - ((random3.nextFloat() * pm.M(80.0f)) + pm.M(40.0f)));
                                if (z8) {
                                    e = vp1.e(f30, random3.nextFloat(), pm.O(1.4f));
                                    f21 = 1.0f;
                                } else {
                                    f21 = 1.0f;
                                    e = vp1.e(1.2f, random3.nextFloat(), pm.O(1.0f));
                                }
                                fArr12[i8] = e;
                                fArr11[i8] = qp8.f(random3, 0.3f, 0.35f);
                                fArr10[i8] = 0.0f;
                                fArr9[i8] = f21;
                                fArr8[i8] = 0.0f;
                                fArr7[i8] = 0.0f;
                                fArr[i8] = 0.0f;
                                fArr4[i8] = 0.0f;
                                i7 = i3 + 1;
                                max2 = i4;
                                f28 = f20;
                                z6 = z3;
                                fArr5 = fArr4;
                                M = f19;
                                i6 = i5;
                                f30 = 0.8f;
                            }
                        } else {
                            i3 = i7;
                            i4 = max2;
                            i5 = i6;
                            f19 = M;
                            f20 = f28;
                        }
                        z3 = z6;
                        fArr4 = fArr5;
                        i7 = i3 + 1;
                        max2 = i4;
                        f28 = f20;
                        z6 = z3;
                        fArr5 = fArr4;
                        M = f19;
                        i6 = i5;
                        f30 = 0.8f;
                    }
                    i6++;
                    min2 = f32;
                    M = M;
                    f30 = 0.8f;
                }
                f7 = M;
                f8 = f28;
                z = z6;
                fArr2 = fArr5;
                h59Var.invalidate();
            } else {
                textPaint2 = textPaint4;
                fArr = fArr6;
                f7 = M;
                f8 = f28;
                z = z6;
                fArr2 = fArr5;
                z2 = 0;
            }
            float f37 = z ? 0.0f : h59Var.F0 * h59Var.K0;
            float width = (rectF9.width() * f37) + rectF9.left;
            float l = z ? Utilities.l((AnimationUtils.currentAnimationTimeMillis() - h59Var.v2) / 80.0f) : 1.0f;
            Paint paint4 = h59Var.D1;
            if (!z || l >= 1.0f) {
                random = random3;
            } else {
                random = random3;
                float l2 = 1.0f - Utilities.l((AnimationUtils.currentAnimationTimeMillis() - h59Var.v2) / 60.0f);
                canvas2.save();
                h59Var.I1.rewind();
                h59Var.I1.addRoundRect(rectF9, f29, f29, Path.Direction.CW);
                canvas2.clipPath(h59Var.I1);
                canvas2.clipRect(rectF10);
                if (l2 > 0.0f) {
                    paint4.setColor(-134217729);
                    paint4.setAlpha((int) (l2 * 247.0f));
                    canvas2.drawRect(rectF10, paint4);
                }
                h59Var.G(canvas2, rectF8, a(1.0f - l, h59Var.n != null ? h59Var.N0() : -16777216));
                canvas2.restore();
                h59Var.invalidate();
            }
            boolean z9 = h59Var.z0;
            boolean z10 = (z9 && h59Var.J0 && h59Var.A0 && f37 < f3) ? true : z2;
            float elapsedRealtime = (SystemClock.elapsedRealtime() % 100000) / 1000.0f;
            float f38 = 6.0f;
            h59Var.W5 = pm.O((!z9 || h59Var.J0) ? z2 : true ? 5.0f : 2.2f) * Utilities.l((rectF9.right - width) / pm.M(6.0f)) * Utilities.l((width - rectF9.left) / pm.M(6.0f));
            float M3 = rectF8.top - pm.M(4.0f);
            float M4 = rectF8.bottom + pm.M(4.0f);
            float f39 = M4 - M3;
            float f40 = f37;
            int i9 = z2;
            while (true) {
                float f41 = elapsedRealtime;
                fArr3 = h59Var.V5;
                if (i9 >= 7) {
                    break;
                }
                float f42 = i9;
                fArr3[i9] = (((float) ((Math.sin((f42 * 2.9f) + (8.3f * f41)) * 0.4000000059604645d) + (Math.sin((1.7f * f42) + (5.1f * f41)) * 0.6000000238418579d))) * h59Var.W5) + width;
                i9++;
                elapsedRealtime = f41;
            }
            Path path = h59Var.U5;
            path.rewind();
            path.moveTo(rectF8.left - pm.M(f5), M3);
            path.lineTo(fArr3[z2], M3);
            int i10 = 1;
            while (i10 < 7) {
                int i11 = i10 - 1;
                float f43 = l;
                boolean z11 = z10;
                float f44 = f38;
                float e2 = zo6.e(f39, i11, f44, M3);
                float e3 = zo6.e(f39, i10, f44, M3);
                float f45 = fArr3[i11];
                path.quadTo(f45, e2, (f45 + fArr3[i10]) / f4, (e3 + e2) / f4);
                i10++;
                l = f43;
                z10 = z11;
                f38 = 6.0f;
            }
            float f46 = l;
            boolean z12 = z10;
            path.lineTo(fArr3[6], M4);
            path.lineTo(rectF8.left - pm.M(f5), M4);
            path.close();
            if (h59Var.W5 > 0.01f) {
                h59Var.invalidate();
            }
            int i12 = (f40 > 0.001f ? 1 : (f40 == 0.001f ? 0 : -1));
            if (i12 > 0) {
                canvas2.save();
                h59Var.I1.rewind();
                h59Var.I1.addRoundRect(rectF9, f29, f29, Path.Direction.CW);
                canvas2.clipPath(h59Var.I1);
                canvas2.clipPath(h59Var.U5);
                paint4.setColor(-134217729);
                if (z12) {
                    h59Var.b6.rewind();
                    float M5 = rectF9.top - pm.M(f4);
                    float M6 = rectF9.bottom + pm.M(f4);
                    float O2 = pm.O(0.75f);
                    h59Var.b6.moveTo(rectF9.left - pm.M(4.0f), M5);
                    while (true) {
                        float min3 = Math.min(M5, M6);
                        h59Var.b6.lineTo(s1(min3, width, rectF9.top) + width, min3);
                        if (min3 >= M6) {
                            break;
                        } else {
                            M5 += O2;
                        }
                    }
                    h59Var.b6.lineTo(rectF9.left - pm.M(4.0f), M6);
                    h59Var.b6.close();
                    canvas2.drawPath(h59Var.b6, paint4);
                    rectF6 = rectF8;
                } else {
                    rectF6 = rectF8;
                    canvas2.drawRect(rectF9.left, rectF9.top, h59Var.W5 + width, rectF9.bottom, paint4);
                }
                if (z12 || (h59Var.z0 && !h59Var.J0)) {
                    float M7 = pm.M(23.0f);
                    Matrix matrix = h59Var.Y5;
                    matrix.setScale(M7, 1.0f);
                    matrix.postTranslate(width - pm.M(22.0f), 0.0f);
                    LinearGradient linearGradient = h59Var.Z5;
                    linearGradient.setLocalMatrix(matrix);
                    paint4.setShader(linearGradient);
                    canvas.drawRect(width - pm.M(22.0f), rectF9.top, width + pm.M(1.0f), rectF9.bottom, paint4);
                    paint3 = paint4;
                    paint3.setShader(null);
                } else {
                    paint3 = paint4;
                }
                canvas.restore();
                float f47 = h59Var.h3 * 0.016667f;
                float currentTimeMillis = z12 ? 1.2f : ((h59Var.t2 + 250) - System.currentTimeMillis()) / 1000.0f;
                if (z12) {
                    int floor = (int) Math.floor(random.nextFloat() + (110.0f * f47));
                    int i13 = z2;
                    while (i13 < floor) {
                        Random random4 = random;
                        float f48 = f7;
                        float f49 = qp8.f(random4, f48, rectF6.top);
                        q((random4.nextFloat() * pm.M(3.0f)) + s1(f49, width, rectF9.top) + width, f49, (random4.nextFloat() * pm.M(20.0f)) + pm.M(10.0f), -((random4.nextFloat() * pm.M(10.0f)) + pm.M(4.0f)), 0.0f, vp1.e(0.7f, random4.nextFloat(), pm.O(0.8f)), qp8.f(random4, 0.25f, 0.25f), qp8.f(random4, 0.1f, 0.9f), false, false);
                        i13++;
                        rectF9 = rectF9;
                        f7 = f48;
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
                    for (int floor2 = (int) Math.floor(random2.nextFloat() + (f47 * 70.0f)); i14 < floor2; floor2 = floor2) {
                        boolean z13 = random2.nextFloat() < 0.12f ? true : z2;
                        float f51 = qp8.f(random2, f50, rectF2.top);
                        float nextFloat5 = (random2.nextFloat() * pm.M(10.0f)) + s1(f51, width, rectF11.top) + width + pm.M(f);
                        float M8 = pm.M(40.0f) + (random2.nextFloat() * pm.M(70.0f));
                        float f52 = -((random2.nextFloat() * pm.M(30.0f)) + pm.M(10.0f));
                        float f53 = -((random2.nextFloat() * pm.M(34.0f)) + pm.M(26.0f));
                        if (z13) {
                            O = pm.O(1.4f);
                            nextFloat = random2.nextFloat();
                            f18 = 0.8f;
                        } else {
                            O = pm.O(0.9f);
                            nextFloat = random2.nextFloat();
                            f18 = 1.1f;
                        }
                        q(nextFloat5, f51, M8, f52, f53, vp1.e(f18, nextFloat, O), qp8.f(random2, 0.7f, 0.6f), 1.0f, z13, true);
                        i14++;
                    }
                    h59Var = this;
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
                    float f54 = f7;
                    int floor3 = (int) Math.floor(random2.nextFloat() + (((!h59Var.z0 || h59Var.J0) ? 0.0f : 260.0f) * f47));
                    for (int i15 = z2; i15 < floor3; i15++) {
                        h59Var.p(width, qp8.f(random2, f54, rectF2.top), currentTimeMillis);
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
            int N0 = h59Var.n != null ? h59Var.N0() : -16777216;
            canvas.save();
            h59Var.I1.rewind();
            float f55 = f8;
            h59Var.I1.addRoundRect(rectF2, f55, f55, Path.Direction.CW);
            canvas.clipPath(h59Var.I1);
            if (i2 > 0) {
                rz.f(canvas, z12 ? h59Var.b6 : h59Var.U5);
            }
            if (h59Var.z0 && h59Var.J0) {
                h59Var.G(canvas, rectF2, -218103809);
                canvas2 = canvas;
                textPaint = textPaint3;
            } else {
                int a = a(z ? f46 : 1.0f - Utilities.l(h59Var.F0 * 1.25f), -218103809);
                float centerY2 = rectF2.centerY();
                float M10 = pm.M(12.0f);
                float M11 = rectF2.left + pm.M(11.0f);
                textPaint = textPaint3;
                textPaint.setColor(a);
                canvas.drawText(h59Var.M0, M11, pm.M(4.0f) + centerY2, textPaint);
                float measureText2 = M11 + textPaint.measureText(h59Var.M0);
                h59Var.O(measureText2, centerY2, M10, a, canvas, false);
                canvas2 = canvas;
                textPaint.setColor(a);
                canvas2.drawText(h59Var.N0, M10 + measureText2 + pm.M(1.0f), centerY2 + pm.M(4.0f), textPaint);
            }
            canvas2.restore();
            if (i2 > 0) {
                canvas2.save();
                canvas2.clipPath(z12 ? h59Var.b6 : h59Var.U5);
                h59Var.G(canvas2, rectF2, N0);
                canvas2.restore();
            }
            float f56 = 0.4f;
            if (h59Var.h1) {
                h59Var.h1 = z2;
                for (int i16 = 0; i16 < 24; i16++) {
                    h59Var.p((rectF2.width() * random2.nextFloat() * 0.4f) + rectF2.left, (rectF2.height() * random2.nextFloat()) + rectF2.top, 0.5f);
                }
            }
            float f57 = 0.5f;
            float f58 = h59Var.h3 * 0.016667f;
            RectF rectF12 = rectF3;
            float M12 = rectF12.top - pm.M(40.0f);
            float M13 = rectF12.top - pm.M(48.0f);
            int i17 = h59Var.g1 - 1;
            while (i17 >= 0) {
                float f59 = fArr10[i17] + f58;
                fArr10[i17] = f59;
                if (f59 >= fArr11[i17]) {
                    int i18 = h59Var.g1 - 1;
                    h59Var.g1 = i18;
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
                    f15 = f58;
                    f11 = f56;
                    f12 = f57;
                    rectF5 = rectF12;
                    f16 = M12;
                    rectF4 = rectF2;
                    paint2 = paint;
                } else {
                    if (bArr[i17] >= 3) {
                        float f60 = 1.0f - (2.4f * f58);
                        fArr14[i17] = fArr14[i17] * f60;
                        float f61 = fArr13[i17] * f60;
                        fArr13[i17] = f61;
                        if (fArr10[i17] > f10) {
                            fArr13[i17] = (pm.M(120.0f) * f58) + f61;
                        }
                        if (fArr17[i17] < rectF12.top - pm.M(70.0f)) {
                            fArr13[i17] = fArr13[i17] * 0.85f;
                        }
                    } else {
                        if (zArr[i17]) {
                            fArr13[i17] = (fArr7[i17] * f58) + fArr13[i17];
                            fArr14[i17] = loa.B(f58, 1.6f, 1.0f, fArr14[i17]);
                            float B = loa.B(f58, 0.8f, 1.0f, fArr13[i17]);
                            fArr13[i17] = B;
                            if (fArr17[i17] < M13) {
                                f12 = f57;
                                f11 = f56;
                                rectF4 = rectF2;
                                fArr13[i17] = B * ((float) Math.pow(0.8999999761581421d, h59Var.h3));
                            }
                        } else {
                            f11 = f56;
                            f12 = f57;
                            rectF4 = rectF2;
                            fArr13[i17] = fArr13[i17] - (pm.M(f9) * f58);
                            float f62 = 1.0f - (f58 * 3.0f);
                            fArr14[i17] = fArr14[i17] * f62;
                            float f63 = fArr13[i17] * f62;
                            fArr13[i17] = f63;
                            if (fArr17[i17] < M12) {
                                fArr13[i17] = f63 * 0.85f;
                            }
                        }
                        fArr18[i17] = (fArr14[i17] * f58) + fArr18[i17];
                        fArr17[i17] = (fArr13[i17] * f58) + fArr17[i17];
                        float f64 = fArr10[i17] / fArr11[i17];
                        float pow = f64 >= f10 ? f64 / f10 : (float) Math.pow(of4.z(f64, f10, 0.88f, 1.0f), zArr[i17] ? 0.550000011920929d : 0.699999988079071d);
                        f13 = fArr17[i17];
                        if (f13 >= M12) {
                            f14 = 1.0f;
                            pow *= Math.max(0.0f, 1.0f - ((M12 - f13) / pm.M(24.0f)));
                        } else {
                            f14 = 1.0f;
                        }
                        float f65 = ((f14 - (f64 * f12)) * fArr12[i17]) / f;
                        paint2 = paint;
                        paint2.setColor(-1);
                        paint2.setAlpha((int) (pow * 255.0f));
                        b = bArr[i17];
                        RectF rectF13 = h59Var.d6;
                        if (b < 3) {
                            f15 = f58;
                            float f66 = f;
                            float d = dd8.d((float) Math.hypot(fArr14[i17], fArr13[i17]), pm.M(200.0f), 1.0f, f66);
                            float f67 = ((1.0f - (f64 * f11)) * fArr12[i17]) / f66;
                            if (fArr17[i17] < rectF12.top - pm.M(70.0f)) {
                                pow *= Math.max(0.0f, 1.0f - (((rectF12.top - pm.M(70.0f)) - fArr17[i17]) / pm.M(16.0f)));
                            }
                            paint2.setAlpha((int) (pow * 255.0f));
                            canvas2.save();
                            f = f66;
                            canvas2.rotate((float) Math.toDegrees(Math.atan2(fArr13[i17], fArr14[i17])), fArr18[i17], fArr17[i17]);
                            float f68 = fArr18[i17];
                            float f69 = f67 * d;
                            float f70 = fArr17[i17];
                            rectF13.set(f68 - f69, f70 - f67, f68 + f69, f70 + f67);
                            paint2 = paint2;
                            canvas2.drawOval(rectF13, paint2);
                            canvas2.restore();
                            if (bArr[i17] == 4) {
                                paint2.setAlpha((int) (pow * 36.0f));
                                canvas2.drawCircle(fArr18[i17], fArr17[i17], f67 * 2.2f, paint2);
                            }
                            rectF5 = rectF12;
                            f16 = M12;
                        } else {
                            f15 = f58;
                            if (zArr[i17]) {
                                float f71 = fArr18[i17] - fArr16[i17];
                                float f72 = fArr17[i17] - fArr15[i17];
                                float sqrt = (float) Math.sqrt((f72 * f72) + (f71 * f71));
                                float f73 = fArr10[i17] / fArr11[i17];
                                float exp = fArr9[i17] * ((float) Math.exp((-sqrt) / pm.M(44.0f))) * (f73 < 0.08f ? f73 / 0.08f : (float) Math.pow(of4.z(f73, 0.08f, 0.92f, 1.0f), 0.550000011920929d));
                                float f74 = fArr17[i17];
                                if (f74 < M13) {
                                    f17 = 1.0f;
                                    exp *= Math.max(0.0f, 1.0f - ((M13 - f74) / pm.M(16.0f)));
                                } else {
                                    f17 = 1.0f;
                                }
                                float min4 = (f17 - (Math.min(f17, sqrt / pm.M(70.0f)) * f11)) * (fArr12[i17] / f);
                                float f75 = exp;
                                rectF5 = rectF12;
                                float hypot = (float) Math.hypot(fArr14[i17], fArr13[i17]);
                                float f76 = fArr18[i17];
                                float f77 = fArr17[i17];
                                if (fArr[i17] <= 0.0f || hypot <= 1.0f) {
                                    f16 = M12;
                                } else {
                                    f16 = M12;
                                    float sin = ((float) Math.sin((fArr10[i17] * fArr[i17]) + fArr2[i17])) * pm.M(3.0f);
                                    f76 = c50.B(-fArr13[i17], hypot, sin, f76);
                                    f77 = c50.B(fArr14[i17], hypot, sin, f77);
                                }
                                paint2.setAlpha((int) (f75 * 255.0f));
                                float min5 = Math.min(1.8f, (hypot / pm.M(220.0f)) + 1.0f);
                                canvas2.save();
                                canvas2.rotate((float) Math.toDegrees(Math.atan2(fArr13[i17], fArr14[i17])), f76, f77);
                                float f78 = min4 * min5;
                                rectF13.set(f76 - f78, f77 - min4, f78 + f76, f77 + min4);
                                canvas2.drawOval(rectF13, paint2);
                                canvas2.restore();
                                if (bArr[i17] == 1) {
                                    paint2.setAlpha((int) (f75 * 36.0f));
                                    canvas2.drawCircle(f76, f77, min4 * 2.2f, paint2);
                                }
                            } else {
                                rectF5 = rectF12;
                                f16 = M12;
                                canvas2.drawCircle(fArr18[i17], fArr17[i17], b == 1 ? f65 * f : f65, paint2);
                                if (bArr[i17] == 1) {
                                    paint2.setAlpha((int) (pow * 36.0f));
                                    canvas2.drawCircle(fArr18[i17], fArr17[i17], f65 * 4.4f, paint2);
                                }
                            }
                        }
                    }
                    f11 = f56;
                    f12 = f57;
                    rectF4 = rectF2;
                    fArr18[i17] = (fArr14[i17] * f58) + fArr18[i17];
                    fArr17[i17] = (fArr13[i17] * f58) + fArr17[i17];
                    float f642 = fArr10[i17] / fArr11[i17];
                    if (f642 >= f10) {
                    }
                    f13 = fArr17[i17];
                    if (f13 >= M12) {
                    }
                    float f652 = ((f14 - (f642 * f12)) * fArr12[i17]) / f;
                    paint2 = paint;
                    paint2.setColor(-1);
                    paint2.setAlpha((int) (pow * 255.0f));
                    b = bArr[i17];
                    RectF rectF132 = h59Var.d6;
                    if (b < 3) {
                    }
                }
                i17--;
                paint = paint2;
                rectF2 = rectF4;
                f56 = f11;
                M12 = f16;
                f58 = f15;
                f57 = f12;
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
            f2 = f24;
            rectF7.setEmpty();
        }
        if (f2 > 0.001f) {
            long currentTimeMillis2 = System.currentTimeMillis();
            long j = h59Var.Q2;
            long max4 = j > 0 ? Math.max(0L, (j - (currentTimeMillis2 / 1000)) - 1) : -1L;
            if (max4 != h59Var.X2) {
                h59Var.X2 = max4;
                h59Var.Y2 = max4 >= 0 ? rf6.a0(null, null, 2131746022, String.format(Locale.US, "%d:%02d", Long.valueOf(max4 / 60), Long.valueOf(max4 % 60))) : rf6.M0(2131746029, null);
            }
            String str = h59Var.Y2;
            textPaint.setTextSize(pm.M(11.0f));
            float measureText3 = textPaint.measureText(str) + pm.M(11.0f) + pm.M(11.0f);
            float M14 = pm.M(22.0f);
            float o2 = h59Var.o();
            float f79 = i;
            float f80 = M14 / f;
            RectF rectF14 = rectF;
            rectF14.set((f79 - measureText3) / f, o2 - f80, (f79 + measureText3) / f, o2 + f80);
            h59Var.I6 = true;
            float f81 = f2;
            h59Var.J(canvas2, rectF14, f80, f81);
            h59Var.I6 = false;
            textPaint.setColor(a(f81, -218103809));
            canvas2.drawText(str, rectF14.left + pm.M(11.0f), o2 + pm.M(4.0f), textPaint);
            if (h59Var.Q2 > 0) {
                h59Var.postInvalidateDelayed(1005 - (currentTimeMillis2 % 1000));
            }
        }
    }

    public final void B0() {
        ej4 ej4Var;
        x49 x49Var;
        if (this.j2 || (ej4Var = this.c) == null || (x49Var = ((t49) ej4Var.b).e) == null) {
            return;
        }
        x49Var.j();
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
        h59 h59Var = this;
        Path path3 = path;
        int i3 = 1;
        if (path3 == null) {
            if (g49.a(f, f2, h59Var.I6 ? 1 : h59Var.J6 ? 2 : 0, canvas, rectF)) {
                return;
            }
        }
        int i4 = h59Var.K6;
        SweepGradient[] sweepGradientArr = h59Var.L6;
        int i5 = 4;
        float[][] fArr2 = oqg.a;
        if (i4 != 1) {
            h59Var.K6 = 1;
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
        int i15 = h59Var.I6 ? i13 : h59Var.J6 ? 2 : 0;
        float[] fArr5 = fArr2[i15];
        float f11 = h59Var.M6;
        float[] fArr6 = oqg.b;
        float f12 = f11 * fArr6[0];
        float f13 = (h59Var.N6 * fArr6[i13]) / 100.0f;
        float O = pm.O(fArr5[8]);
        if (O != 0.0f) {
            rectF2 = h59Var.l7;
            rectF2.set(rectF);
            rectF2.inset(O, O);
            if (path3 != null) {
                float width = rectF2.width() / Math.max(1.0f, rectF.width());
                float height = rectF2.height() / Math.max(1.0f, rectF.height());
                float centerX = rectF.centerX();
                float centerY = rectF.centerY();
                i = i15;
                Matrix matrix = h59Var.f7;
                matrix.setScale(width, height, centerX, centerY);
                path3.transform(matrix, h59Var.g7);
                path3 = h59Var.g7;
            } else {
                i = i15;
            }
            f3 = Math.max(0.0f, f - O);
        } else {
            i = i15;
            rectF2 = rectF;
            f3 = f;
        }
        Matrix matrix2 = h59Var.m7;
        matrix2.setRotate(f12);
        matrix2.postScale(rectF2.width() / Math.max(1.0f, rectF2.height()), 1.0f);
        matrix2.postTranslate(rectF2.centerX(), rectF2.centerY());
        float O2 = pm.O(fArr5[i14]);
        if (O2 > 0.05f) {
            SweepGradient sweepGradient = sweepGradientArr[i];
            sweepGradient.setLocalMatrix(matrix2);
            Paint paint = h59Var.E1;
            paint.setShader(sweepGradient);
            paint.setColor(-1);
            paint.setAlpha((int) (f2 * 255.0f));
            if (path3 == null) {
                paint.setStrokeWidth(O2);
                RectF rectF3 = h59Var.e6;
                rectF3.set(rectF2);
                float f14 = (-O2) / 2.0f;
                rectF3.inset(f14, f14);
                float f15 = (O2 / 2.0f) + f3;
                canvas.drawRoundRect(rectF3, f15, f15, paint);
            } else {
                canvas.save();
                rz.f(canvas, path3);
                paint.setStrokeWidth(O2 * 2.0f);
                canvas.drawPath(path3, paint);
                canvas.restore();
            }
            paint.setShader(null);
            paint.setAlpha(ws7.d4);
        }
        double radians2 = Math.toRadians(f12);
        float f16 = (float) (-Math.sin(radians2));
        float cos = (float) Math.cos(radians2);
        float O3 = pm.O(fArr5[0]);
        float O4 = pm.O(fArr5[2]);
        float f17 = h59Var.J6 ? 0.0f : h59Var.k6 * ((fArr6[21] * 1.25f) / 100.0f);
        if (f17 <= 0.0f || !h59Var.I3) {
            fArr = fArr2;
            f4 = 0.0f;
        } else {
            fArr = fArr2;
            f4 = h59Var.c1(rectF2.centerX(), rectF2.top, h59Var.getWidth(), h59Var.getHeight());
        }
        float c1 = (f17 <= 0.0f || !h59Var.I3) ? 0.0f : h59Var.c1(rectF2.centerX(), rectF2.bottom, h59Var.getWidth(), h59Var.getHeight());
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
                    h59Var.i7.rewind();
                    Path path4 = h59Var.i7;
                    f7 = f3;
                    Path.Direction direction = Path.Direction.CW;
                    path4.addRoundRect(rectF2, min3, min3, direction);
                    RectF rectF4 = h59Var.h7;
                    rectF4.set(rectF2);
                    f9 = min2;
                    rectF4.offset(f16 * f5, f5 * cos);
                    h59Var.j7.rewind();
                    h59Var.j7.addRoundRect(rectF4, min3, min3, direction);
                } else {
                    f7 = f3;
                    f8 = min;
                    f9 = min2;
                    h59Var.i7.set(path3);
                    h59Var.j7.set(path3);
                    h59Var.j7.offset(f16 * f5, f5 * cos);
                }
                rz.f(canvas, h59Var.j7);
                Path path5 = h59Var.i7;
                Paint paint2 = h59Var.D1;
                if (i16 == 0) {
                    float f18 = fArr[i][10];
                    int i19 = h59Var.k7;
                    path2 = path3;
                    paint2.setColor(Color.rgb(Math.max(0, Math.min(ws7.d4, Math.round(((Color.red(i19) - ws7.d4) * f18) + 255.0f))), Math.max(0, Math.min(ws7.d4, Math.round(((Color.green(i19) - ws7.d4) * f18) + 255.0f))), Math.max(0, Math.min(ws7.d4, Math.round(((Color.blue(i19) - ws7.d4) * f18) + 255.0f)))));
                    paint2.setAlpha((int) (f6 * 255.0f * f2));
                    i2 = i13;
                } else {
                    path2 = path3;
                    int round = Math.round(Math.max(0.0f, Math.min(1.0f, f6)) * 255.0f);
                    paint2.setColor((round << 16) | (-16777216) | (round << 8) | round);
                    paint2.setAlpha((int) (f2 * 255.0f));
                    i2 = i13;
                    rz.w(i2, paint2);
                }
                canvas.drawPath(path5, paint2);
                if (i16 != 0) {
                    rz.w(0, paint2);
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
            h59Var = this;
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
    public final void D(Canvas canvas, e59 e59Var, int i, float f, float f2, float f3, float f4, float f5) {
        float f6;
        Drawable drawable = e59Var.b[i];
        if (drawable == null || f4 <= 0.01f) {
            return;
        }
        boolean z = drawable instanceof en;
        Bitmap V = z ? V((en) drawable) : null;
        boolean z2 = false;
        if (!z ? !(drawable instanceof sx3) || ((sx3) drawable).a() : V != null) {
            z2 = true;
        }
        long[] jArr = e59Var.y;
        if (!this.d3) {
            if (jArr != null && i < jArr.length) {
                if (jArr[i] != 1) {
                    if (this.b5) {
                        if (z2) {
                            long elapsedRealtime = SystemClock.elapsedRealtime();
                            if (jArr[i] == 0) {
                                jArr[i] = elapsedRealtime;
                            }
                            f6 = Utilities.l(((elapsedRealtime - jArr[i]) - b(f5)) / 380.0f);
                        }
                    } else if (this.f3 && z2) {
                        jArr[i] = 1;
                    }
                }
                if (f6 > 0.0f) {
                    float A = loa.A((float) Math.sin((this.W3 * 1.3f) + f3), 0.03f, 1.0f, (this.s0 + 1.0f) * (f6 < 1.0f ? h(f6) : 1.0f) * f4 * this.p0);
                    int round = Math.round(f / 2.0f);
                    if (V == null) {
                        canvas.save();
                        canvas.translate(this.T3, this.U3);
                        canvas.rotate(f2 + this.r0);
                        canvas.scale(A, A);
                        int i2 = -round;
                        drawable.setBounds(i2, i2, round, round);
                        drawable.setAlpha((int) (this.q0 * 255.0f));
                        if (d49.d(drawable)) {
                            d49.b(canvas, drawable);
                        } else {
                            drawable.draw(canvas);
                        }
                        drawable.setAlpha(ws7.d4);
                        canvas.restore();
                        return;
                    }
                    float f7 = round * A;
                    canvas.save();
                    canvas.translate(this.T3, this.U3);
                    canvas.rotate(f2 + this.r0);
                    float f8 = -f7;
                    RectF rectF = this.Y4;
                    rectF.set(f8, f8, f7, f7);
                    boolean d = d49.d(drawable);
                    float f9 = this.q0 * 255.0f;
                    if (d) {
                        Paint paint = this.X4;
                        paint.setAlpha((int) f9);
                        canvas.drawBitmap(V, (Rect) null, rectF, paint);
                    } else {
                        Paint paint2 = this.W4;
                        paint2.setAlpha((int) f9);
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

    public final void E(Canvas canvas, int i, int i2, e59 e59Var, e59 e59Var2, float f, boolean z, boolean z2) {
        float f2;
        int i3;
        float f3;
        boolean z3;
        float f4;
        float f5;
        int i4;
        int i5;
        h59 h59Var = this;
        e59 e59Var3 = e59Var;
        e59 e59Var4 = e59Var2;
        h59Var.X(e59Var3);
        h59Var.X(e59Var4);
        float M = pm.M(86.0f);
        float M2 = pm.M(70.0f);
        float M3 = pm.M(90.0f) * 1.3f;
        float f6 = h59Var.O + h59Var.R;
        float f7 = h59Var.P + h59Var.S;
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
                    h59Var.G0(u0, 3.0f, 10.0f);
                    float f12 = f8;
                    float f13 = (float) (2.0d * u0 * 3.141592653589793d);
                    f2 = f6;
                    float i10 = h59Var.U4 + os2.i(floor2, M, f9, f6);
                    float sin = (((float) Math.sin((h59Var.W3 * 0.45f) + f13)) * pm.M(3.0f)) + (i6 * f11) + f7 + h59Var.V4;
                    boolean z6 = i7 == 0 ? z5 : false;
                    i3 = ceil;
                    float f14 = (float) u0;
                    float A = loa.A(f14, 0.16f, 0.92f, pm.M(38.0f) * (z6 ? 1.3f : 0.9f));
                    f3 = M;
                    z3 = z5;
                    f4 = f9;
                    f5 = f12;
                    int i11 = floor2;
                    i4 = i6;
                    i5 = i11;
                    if (J0(i10, sin, A, i8, i2, 0, i6, i11, (Math.max(0.0f, (A / pm.M(24.0f)) - 1.0f) * 0.8f) + 1.0f)) {
                        if (z6) {
                            A *= 0.9f;
                        }
                        float f15 = A;
                        float sin2 = (((float) Math.sin((this.W3 * 0.3f) + f13)) * 4.0f) + ((f14 - 0.5f) * 26.0f);
                        float c0 = c0(59.3d * u0) * 0.3f;
                        int i12 = (i5 - ((i4 - i7) / 2)) - i4;
                        int length = e59Var4.b.length;
                        int i13 = ((i12 % length) + length) % length;
                        float c02 = c0(71.9d * u0);
                        if (e59Var3 == null) {
                            D(canvas, e59Var4, i13, f15, sin2, f13 * 2.0f, e1(z, z2, f - c0), c02);
                        } else {
                            e59 e59Var5 = e59Var4;
                            Drawable[] drawableArr = e59Var3.b;
                            int length2 = drawableArr.length;
                            int i14 = ((i12 % length2) + length2) % length2;
                            if (drawableArr[i14] == e59Var5.b[i13]) {
                                D(canvas, e59Var5, i13, f15, sin2, f13 * 2.0f, 1.0f, c02);
                            } else {
                                float f16 = f13 * 2.0f;
                                float f17 = f - c0;
                                D(canvas, e59Var3, i14, f15, sin2, f16, e1(z3, false, f17), c02);
                                D(canvas, e59Var2, i13, f15, sin2, f16, e1(false, false, f17), c02);
                            }
                        }
                    }
                }
                floor2 = i5 + 1;
                h59Var = this;
                i8 = i;
                e59Var3 = e59Var;
                e59Var4 = e59Var2;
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
            h59Var = this;
            e59Var3 = e59Var;
            e59Var4 = e59Var2;
            z4 = z5;
            M2 = M2;
            M3 = f10;
        }
    }

    public final void E0(e59 e59Var, Bitmap bitmap) {
        e59Var.e = bitmap;
        if (bitmap != null) {
            if (oqg.b[35] > 0.5f) {
                Y(bitmap);
            }
            x0(e59Var);
        }
        e59Var.g = AnimationUtils.currentAnimationTimeMillis();
        this.l2 = bitmap;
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
    public final void F(Canvas canvas, int i, int i2, e59 e59Var, boolean z, boolean z2, float f) {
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
        e59 e59Var2;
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
        h59 h59Var = this;
        if (e59Var != null) {
            Paint paint3 = e59Var.i;
            Paint paint4 = e59Var.v;
            byte b = e59Var.a;
            if (b != 0) {
                float f19 = h59Var.F3;
                if (b == 1) {
                    h59Var.E(canvas, i, i2, null, e59Var, f, z, z2);
                    return;
                }
                e59 e59Var3 = e59Var;
                float f20 = h59Var.O + h59Var.R;
                float f21 = h59Var.P + h59Var.S;
                float M = pm.M(90.0f) * 1.3f;
                float M2 = pm.M(170.0f);
                float M3 = pm.M(150.0f);
                h59Var.T4 = 0;
                float f22 = -(pm.M(60.0f) + M);
                boolean z3 = true;
                Paint paint5 = paint3;
                int floor = ((int) Math.floor((f22 - f21) / M3)) - 1;
                float f23 = i2;
                int ceil = ((int) Math.ceil(((f23 + r8) - f21) / M3)) + 1;
                while (true) {
                    jArr = h59Var.S4;
                    fArr = h59Var.Q4;
                    f2 = f23;
                    fArr2 = h59Var.P4;
                    fArr3 = h59Var.O4;
                    fArr4 = h59Var.N4;
                    float f24 = f22;
                    fArr5 = h59Var.R4;
                    f3 = 0.5f;
                    f4 = 2.0f;
                    if (floor > ceil) {
                        f5 = 0.0f;
                        break;
                    }
                    f5 = 0.0f;
                    if (h59Var.T4 >= 96) {
                        break;
                    }
                    float f25 = (floor & 1) == 0 ? 0.0f : M2 / 2.0f;
                    int i5 = ceil;
                    int floor2 = ((int) Math.floor(((f24 - f20) - f25) / M2)) - 1;
                    int ceil2 = ((int) Math.ceil((((i + r8) - f20) - f25) / M2)) + 1;
                    while (floor2 <= ceil2 && h59Var.T4 < 96) {
                        float f26 = M2;
                        double u0 = u0(floor, floor2);
                        h59Var.G0(u0, 5.0f, 12.0f);
                        float f27 = f20;
                        fArr4[h59Var.T4] = (pm.M(76.0f) * (c0(u0 * 3.7d) - 0.5f)) + os2.i(floor2, f26, f25, f20) + h59Var.U4;
                        fArr3[h59Var.T4] = (pm.M(64.0f) * (c0(u0 * 5.3d) - 0.5f)) + (floor * M3) + f21 + h59Var.V4;
                        fArr2[h59Var.T4] = (c0(u0 * 11.9d) * pm.M(32.0f)) + pm.M(62.0f);
                        fArr[h59Var.T4] = (c0(17.3d * u0) - 0.5f) * 22.0f;
                        int i6 = h59Var.T4;
                        fArr5[i6] = (float) u0;
                        jArr[i6] = (floor << 32) ^ (floor2 & 4294967295L);
                        h59Var.T4 = i6 + 1;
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
                h59Var.X(e59Var3);
                h59Var.Z(e59Var3);
                long currentAnimationTimeMillis = AnimationUtils.currentAnimationTimeMillis();
                Bitmap bitmap3 = e59Var3.e;
                Bitmap bitmap4 = bitmap3 != null ? bitmap3 : e59Var3.f;
                float l2 = (bitmap3 == null || e59Var3.f == null) ? 1.0f : Utilities.l((currentAnimationTimeMillis - e59Var3.g) / 150.0f);
                if (bitmap4 != null) {
                    Typeface typeface = pm.a;
                    int i7 = e59Var3.r;
                    h59Var.n4 = 0;
                    float width = bitmap4.getWidth() / 2.0f;
                    float f29 = 7.0f;
                    if (h59Var.s4 != i7 || h59Var.o4 == null) {
                        h59Var.s4 = i7;
                        f8 = 0.55f;
                        Random random = new Random((i7 * 7919) + 20973);
                        float M4 = pm.M(300.0f);
                        int i8 = 33;
                        h59Var.o4 = new float[33];
                        h59Var.p4 = new float[33];
                        h59Var.q4 = new float[33];
                        int i9 = 0;
                        h59Var.r4 = 0;
                        int i10 = 0;
                        f9 = 0.35f;
                        while (i10 < i8) {
                            float nextFloat = random.nextFloat();
                            f10 = 1.0f;
                            float M5 = ((((((nextFloat * 0.75f) * nextFloat) + 0.55f) * (pm.M(21.0f) * 1.1f)) / 2.0f) * 1.25f) + pm.M(7.0f);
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
                                while (i9 < h59Var.r4) {
                                    float abs = Math.abs(nextFloat2 - h59Var.o4[i9]);
                                    float abs2 = Math.abs(nextFloat3 - h59Var.p4[i9]);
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
                                    float f37 = h59Var.q4[i9];
                                    int i14 = i12;
                                    f33 = Math.min(f33, ((((float) Math.hypot(f35, f11)) - M5) - (((((((f37 * 0.75f) * f37) + 0.55f) * (pm.M(21.0f) * 1.1f)) / 2.0f) * 1.25f) + pm.M(7.0f))) - ((nextFloat <= 0.7f || f37 <= 0.7f) ? f5 : pm.M(10.0f)));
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
                            if (h59Var.r4 > 0 && f31 < pm.M(3.5f)) {
                                break;
                            }
                            float[] fArr10 = h59Var.o4;
                            int i18 = h59Var.r4;
                            fArr10[i18] = f32;
                            h59Var.p4[i18] = f30;
                            h59Var.q4[i18] = nextFloat;
                            h59Var.r4 = i18 + 1;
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
                    float M6 = pm.M(300.0f);
                    float f40 = -M;
                    int floor3 = ((int) Math.floor((f40 - f21) / M6)) - 1;
                    float f41 = f2 + M;
                    int ceil3 = (int) Math.ceil((f41 - f21) / M6);
                    int floor4 = ((int) Math.floor((f40 - f28) / M6)) - 1;
                    float f42 = i + M;
                    int ceil4 = (int) Math.ceil((f42 - f28) / M6);
                    while (true) {
                        fArr6 = h59Var.m4;
                        float f43 = f41;
                        fArr7 = h59Var.l4;
                        fArr8 = h59Var.k4;
                        fArr9 = h59Var.j4;
                        iArr = h59Var.i4;
                        iArr2 = h59Var.h4;
                        if (floor3 > ceil3) {
                            break;
                        }
                        int i19 = floor4;
                        while (true) {
                            int i20 = ceil4;
                            float f44 = f40;
                            if (i19 <= ceil4) {
                                int i21 = 0;
                                while (i21 < h59Var.r4) {
                                    int i22 = i21;
                                    if (h59Var.n4 < 1024) {
                                        float f45 = (i19 * M6) + h59Var.o4[i22];
                                        float f46 = (floor3 * M6) + h59Var.p4[i22];
                                        float f47 = f45 + f28;
                                        float f48 = f46 + f21;
                                        if (f47 < f44 - pm.M(20.0f) || f47 > pm.M(20.0f) + f42 || f48 < f44 - pm.M(20.0f) || f48 > f43 + pm.M(20.0f)) {
                                            i4 = i19;
                                        } else {
                                            float f49 = h59Var.q4[i22];
                                            float M7 = ((((((f49 * 0.75f) * f49) + f8) * (pm.M(21.0f) * 1.1f)) / 2.0f) * 1.25f) + pm.M(7.0f);
                                            float M8 = pm.M(170.0f);
                                            float M10 = pm.M(150.0f);
                                            int round = Math.round(f46 / M10);
                                            int i23 = round - 1;
                                            while (true) {
                                                i4 = i19;
                                                if (i23 > round + 1) {
                                                    int i24 = h59Var.n4;
                                                    iArr2[i24] = (floor3 << 12) + i22;
                                                    iArr[i24] = i4;
                                                    fArr9[i24] = f45;
                                                    fArr8[i24] = f46;
                                                    fArr7[i24] = f10;
                                                    fArr6[i24] = f49;
                                                    h59Var.n4 = i24 + 1;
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
                                                        float c0 = ((c0(u02 * 3.7d) - 0.5f) * pm.M(76.0f)) + (i25 * M8) + f51;
                                                        int i27 = i23;
                                                        float c02 = ((c0(u02 * 5.3d) - 0.5f) * pm.M(64.0f)) + (i23 * M10);
                                                        float c03 = (c0(u02 * 11.9d) * pm.M(32.0f)) + pm.M(62.0f);
                                                        float c04 = M7 < f5 ? c03 * 0.66f : (((c0(u02 * 31.7d) * 7.0f) + 5.0f) * pm.M(f10)) + (c03 * f9) + M7 + pm.M(3.5f);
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
                    while (i28 < h59Var.n4) {
                        int i29 = iArr2[i28];
                        int i30 = iArr[i28];
                        double u03 = u0(i29, i30);
                        float f54 = fArr9[i28];
                        float f55 = fArr8[i28];
                        float f56 = fArr7[i28];
                        float f57 = fArr6[i28];
                        int i31 = i28;
                        h59Var.G0(u03, f4, f29);
                        float f58 = f54 + f28 + h59Var.U4;
                        float f59 = f55 + f21 + h59Var.V4;
                        float c05 = c0(7.31d * u03);
                        float M11 = ((f57 * 0.75f * f57) + f8) * pm.M(21.0f) * 1.1f * f56;
                        int[] iArr3 = iArr2;
                        Bitmap bitmap5 = bitmap4;
                        Paint paint6 = paint4;
                        long[] jArr3 = jArr;
                        f29 = 7.0f;
                        h59Var = this;
                        if (h59Var.J0(f58, f59, M11, i, i2, 1, i29, i30, (Math.max(f5, (M11 / pm.M(15.0f)) - f10) * 0.8f) + f10)) {
                            float e1 = e1(z, z2, f - ((e59Var3.h || (z && h59Var.J.h)) ? h59Var.w1(h59Var.T3, h59Var.U3, i, i2) : c0(u03 * 53.1d) * 0.3f));
                            if (e1 > 0.01f) {
                                float L0 = h59Var.L0(1.0f);
                                float f60 = h59Var.t0;
                                long j2 = (i29 << 32) ^ (i30 & 4294967295L);
                                int i32 = ((int) (((-7046029254386353131L) * j2) >>> 53)) & 2047;
                                int i33 = 0;
                                while (true) {
                                    f14 = e1;
                                    zArr = h59Var.H4;
                                    jArr2 = h59Var.B4;
                                    if (i33 >= 2048 || !zArr[i32] || jArr2[i32] == j2) {
                                        break;
                                    }
                                    i33++;
                                    i32 = (i32 + 1) & 2047;
                                    e1 = f14;
                                }
                                long currentAnimationTimeMillis2 = AnimationUtils.currentAnimationTimeMillis();
                                boolean z4 = zArr[i32];
                                float[] fArr11 = oqg.b;
                                float[] fArr12 = h59Var.E4;
                                float[] fArr13 = h59Var.C4;
                                long[] jArr4 = h59Var.G4;
                                float[] fArr14 = h59Var.F4;
                                float[] fArr15 = h59Var.D4;
                                if (z4 && jArr2[i32] == j2) {
                                    f15 = M11;
                                    if (currentAnimationTimeMillis2 - jArr4[i32] <= 1000) {
                                        float exp = 1.0f - ((float) Math.exp((-Math.min(64.0f, r3)) / Math.max(10.0f, (((Math.abs(L0) > Math.abs(fArr15[i32]) || f60 > fArr14[i32]) ? fArr11[48] : fArr11[49]) / 3.4f) / 2.0f)));
                                        float f61 = fArr13[i32];
                                        float A = of4.A(L0, f61, exp, f61);
                                        fArr13[i32] = A;
                                        float f62 = fArr15[i32];
                                        fArr15[i32] = of4.A(A, f62, exp, f62);
                                        float f63 = fArr12[i32];
                                        float A2 = of4.A(f60, f63, exp, f63);
                                        fArr12[i32] = A2;
                                        float f64 = fArr14[i32];
                                        fArr14[i32] = of4.A(A2, f64, exp, f64);
                                        jArr4[i32] = currentAnimationTimeMillis2;
                                        f16 = fArr15[i32];
                                        float f65 = fArr14[i32];
                                        if (Math.abs(f16) <= 0.05f || f65 > 0.002f) {
                                            h59Var.invalidate();
                                        }
                                        float f66 = (h59Var.R3 * f16) + h59Var.T3;
                                        float f67 = (h59Var.S3 * f16) + h59Var.U3;
                                        f17 = h59Var.t0;
                                        float f68 = c0(61.37d * u03) * 100.0f >= fArr11[17] ? fArr11[18] / 100.0f : 1.0f;
                                        float pow = (float) Math.pow((Math.sin((u03 * 6.283d) + loa.A(c05, 0.55f, 0.35f, f19)) * 0.5d) + 0.5d, 2.0d);
                                        float A3 = (((((fArr11[43] / 100.0f) * f65) + 1.0f) * loa.A(pow, 0.1f, (0.06f * f17) + 1.0f, (h59Var.s0 + 1.0f) * (h59Var.p0 * f14))) * f15) / bitmap5.getWidth();
                                        float f69 = fArr11[44] * f65;
                                        canvas.save();
                                        canvas.translate(f66, f67);
                                        canvas.rotate(((c05 - 0.5f) * 70.0f) + h59Var.r0 + f69);
                                        canvas.scale(A3, A3);
                                        int i34 = (int) (((pow * 0.15f) + 0.85f) * h59Var.q0 * 255.0f * f68);
                                        if (l2 >= 1.0f) {
                                            paint = paint5;
                                            paint.setAlpha((int) ((1.0f - l2) * i34));
                                            e59Var2 = e59Var;
                                            f12 = width;
                                            float f70 = -f12;
                                            canvas.drawBitmap(r0(e59Var2, e59Var2.f, z3), f70, f70, paint);
                                        } else {
                                            e59Var2 = e59Var;
                                            paint = paint5;
                                            f12 = width;
                                        }
                                        paint.setAlpha((int) (i34 * l2));
                                        bitmap2 = bitmap5;
                                        float f71 = -f12;
                                        canvas.drawBitmap(r0(e59Var2, bitmap2, false), f71, f71, paint);
                                        if (f17 <= 0.01f) {
                                            ColorFilter colorFilter = paint6.getColorFilter();
                                            f13 = 0.35f;
                                            paint2 = paint6;
                                            paint2.setColorFilter(x0(e59Var2));
                                            paint2.setAlpha((int) (Math.min(1.0f, (fArr11[13] * f17) / 100.0f) * 255.0f * h59Var.q0 * l2));
                                            canvas.drawBitmap(bitmap2, f71, f71, paint2);
                                            paint2.setColorFilter(colorFilter);
                                            float f72 = fArr11[35];
                                            Paint paint7 = h59Var.I4;
                                            if (f72 > 0.5f && h59Var.Y(bitmap2)) {
                                                paint7.setColorFilter(h59Var.A0(e59Var2));
                                                paint7.setAlpha((int) (Math.min(255.0f, ((f17 * 255.0f) * fArr11[37]) / 100.0f) * h59Var.q0 * l2));
                                                canvas.drawBitmap(h59Var.b4, f71, f71, paint7);
                                            }
                                            float f73 = (h59Var.w4 * fArr11[22]) / 100.0f;
                                            if (f73 > 0.01f) {
                                                paint7.setColorFilter(h59Var.A0(e59Var2));
                                                paint7.setAlpha((int) (Math.min(1.0f, f73) * 255.0f * h59Var.q0 * l2));
                                                canvas.drawBitmap(bitmap2, f71, f71, paint7);
                                            }
                                        } else {
                                            f13 = 0.35f;
                                            paint2 = paint6;
                                        }
                                        canvas.restore();
                                        i28 = i31 + 1;
                                        bitmap4 = bitmap2;
                                        e59Var3 = e59Var2;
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
                                h59Var.invalidate();
                                float f662 = (h59Var.R3 * f16) + h59Var.T3;
                                float f672 = (h59Var.S3 * f16) + h59Var.U3;
                                f17 = h59Var.t0;
                                if (c0(61.37d * u03) * 100.0f >= fArr11[17]) {
                                }
                                float pow2 = (float) Math.pow((Math.sin((u03 * 6.283d) + loa.A(c05, 0.55f, 0.35f, f19)) * 0.5d) + 0.5d, 2.0d);
                                float A32 = (((((fArr11[43] / 100.0f) * f652) + 1.0f) * loa.A(pow2, 0.1f, (0.06f * f17) + 1.0f, (h59Var.s0 + 1.0f) * (h59Var.p0 * f14))) * f15) / bitmap5.getWidth();
                                float f692 = fArr11[44] * f652;
                                canvas.save();
                                canvas.translate(f662, f672);
                                canvas.rotate(((c05 - 0.5f) * 70.0f) + h59Var.r0 + f692);
                                canvas.scale(A32, A32);
                                int i342 = (int) (((pow2 * 0.15f) + 0.85f) * h59Var.q0 * 255.0f * f68);
                                if (l2 >= 1.0f) {
                                }
                                paint.setAlpha((int) (i342 * l2));
                                bitmap2 = bitmap5;
                                float f712 = -f12;
                                canvas.drawBitmap(r0(e59Var2, bitmap2, false), f712, f712, paint);
                                if (f17 <= 0.01f) {
                                }
                                canvas.restore();
                                i28 = i31 + 1;
                                bitmap4 = bitmap2;
                                e59Var3 = e59Var2;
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
                        e59Var2 = e59Var3;
                        paint = paint5;
                        paint2 = paint6;
                        bitmap2 = bitmap5;
                        f12 = width;
                        f13 = 0.35f;
                        i28 = i31 + 1;
                        bitmap4 = bitmap2;
                        e59Var3 = e59Var2;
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
                e59 e59Var4 = e59Var3;
                float f74 = 255.0f;
                en enVar = e59Var4.d;
                Bitmap V = enVar != null ? h59Var.V(enVar) : null;
                Bitmap bitmap6 = (V == null || V.isRecycled()) ? null : V;
                Bitmap bitmap7 = e59Var4.D;
                if (bitmap6 == null && bitmap7 == null) {
                    return;
                }
                long j3 = e59Var4.C;
                if (j3 == 0 && h59Var.f3) {
                    e59Var4.C = 1L;
                    j3 = 1;
                }
                if (j3 == 0 && h59Var.b5) {
                    e59Var4.C = SystemClock.elapsedRealtime();
                }
                long elapsedRealtime = SystemClock.elapsedRealtime();
                if (bitmap6 != null && e59Var4.E == 0) {
                    e59Var4.E = (bitmap7 == null || e59Var4.C == 0) ? 1L : elapsedRealtime;
                }
                if (bitmap6 == null) {
                    l = 0.0f;
                } else {
                    l = e59Var4.E == 1 ? 1.0f : Utilities.l((elapsedRealtime - r7) / 150.0f);
                }
                if (l > 0.0f && l < 1.0f) {
                    h59Var.invalidate();
                }
                if (h59Var.d3) {
                    j = Long.MAX_VALUE;
                } else {
                    long j4 = e59Var4.C;
                    j = j4 == 0 ? -1L : elapsedRealtime - j4;
                }
                Typeface typeface2 = pm.a;
                int i35 = 0;
                while (i35 < h59Var.T4) {
                    float f75 = fArr2[i35];
                    float f76 = f74;
                    float sin = (((float) Math.sin((fArr5[i35] * 2.0f * 3.141592653589793d) + (h59Var.W3 * f6))) * pm.M(3.0f)) + fArr3[i35];
                    int i36 = i35;
                    float f77 = fArr4[i36];
                    long j5 = jArr5[i36];
                    long j6 = j;
                    Canvas canvas3 = canvas2;
                    Bitmap bitmap8 = bitmap6;
                    e59 e59Var5 = e59Var4;
                    if (h59Var.J0(f77, sin, f75, i, i2, 2, (int) (j5 >> 32), (int) j5, (Math.max(0.0f, (f75 / pm.M(40.0f)) - 1.0f) * 0.8f) + 1.0f)) {
                        float e12 = e1(z, z2, f - ((e59Var5.h || (z && h59Var.J.h)) ? h59Var.w1(h59Var.T3, h59Var.U3, i, i2) : c0(fArr5[i36] * 53.1d) * 0.3f));
                        if (e12 > 0.01f) {
                            float l3 = Utilities.l((j6 - h59Var.b(fArr5[i36])) / 380.0f);
                            if (l3 > 0.0f) {
                                float A4 = (f75 / 2.0f) * loa.A((float) Math.sin((fArr5[i36] * 12.6f) + (h59Var.W3 * 1.3f)), 0.03f, 1.0f, (h59Var.s0 + 1.0f) * e12 * (l3 < 1.0f ? h(l3) : 1.0f) * h59Var.p0);
                                f7 = f3;
                                float L02 = h59Var.L0(f7);
                                canvas3.save();
                                canvas3.translate((h59Var.R3 * L02) + h59Var.T3, (h59Var.S3 * L02) + h59Var.U3);
                                canvas3.rotate(fArr[i36] + h59Var.r0);
                                float f78 = -A4;
                                RectF rectF = h59Var.M4;
                                rectF.set(f78, f78, A4, A4);
                                if (bitmap7 == null) {
                                    rect = null;
                                } else if (l < 1.0f) {
                                    int i37 = (int) ((1.0f - l) * h59Var.q0 * 38.25f);
                                    Paint paint8 = h59Var.L4;
                                    paint8.setAlpha(i37);
                                    rect = null;
                                    canvas3.drawBitmap(bitmap7, (Rect) null, rectF, paint8);
                                } else {
                                    rect = null;
                                }
                                if (bitmap8 != null) {
                                    int i38 = (int) (h59Var.q0 * f76 * l);
                                    Paint paint9 = h59Var.K4;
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
                                e59Var4 = e59Var5;
                                j = j6;
                                f74 = f76;
                                bitmap6 = bitmap;
                            }
                        }
                    }
                    bitmap = bitmap8;
                    f7 = f3;
                    f3 = f7;
                    i35 = i36 + 1;
                    canvas2 = canvas3;
                    e59Var4 = e59Var5;
                    j = j6;
                    f74 = f76;
                    bitmap6 = bitmap;
                }
            }
        }
    }

    public final void F0(int i) {
        if (this.a) {
            if (i == 2) {
                if (!zhf.h(this.b).p()) {
                    d1(0, rf6.M0(2131746005, null), rf6.M0(2131746004, null));
                    i0();
                    return;
                } else if (this.l1 != i || this.j1 < 0.5f) {
                    AnimationUtils.currentAnimationTimeMillis();
                }
            }
            this.l1 = i;
            this.m1 = i;
            this.n1 = 0.0f;
            this.t9.forceFinished(true);
            if (this.j1 > 0.5f) {
                this.l6 = AnimationUtils.currentAnimationTimeMillis();
            }
            if (this.k1 < 0.5f) {
                this.S2 = AnimationUtils.currentAnimationTimeMillis();
            }
            this.k1 = 1.0f;
            l0();
            if (this.l1 == 2) {
                y0();
            }
            i0();
        }
    }

    public final void G(Canvas canvas, RectF rectF, int i) {
        float centerY = rectF.centerY();
        float M = pm.M(12.0f);
        wo woVar = this.P0;
        float c = woVar.c() + pm.M(2.0f) + M;
        float M2 = rectF.left + pm.M(8.0f);
        O(M2, centerY, M, i, canvas, true);
        woVar.u(i);
        woVar.setBounds((int) (M2 + M + pm.M(2.0f)), (int) (centerY - pm.M(8.0f)), (int) (M2 + c + pm.M(40.0f)), (int) (centerY + pm.M(8.0f)));
        woVar.draw(canvas);
    }

    public final void G0(double d, float f, float f2) {
        float c0 = ((c0(31.7d * d) * (f2 - f)) + f) * pm.M(1.0f);
        double c02 = (d * 6.283d) + (((((c0(43.3d * d) < 0.5f ? -1.0d : 1.0d) * 2.0d) * 3.141592653589793d) * this.W3) / ((c0(37.1d * d) * 11.0f) + 9.0f));
        this.U4 = ((float) Math.cos(c02)) * c0;
        this.V4 = c0 * ((float) Math.sin(c02));
    }

    public final void H(Canvas canvas, RectF rectF, float f) {
        f59 f59Var = this.n;
        int f2 = f59Var != null ? en2.f(0.5f, f59Var.b, f59Var.c) : -12947803;
        Paint paint = this.D1;
        paint.setColor(f2 | (-16777216));
        paint.setAlpha((int) (Utilities.l(f) * 224.4f));
        canvas.drawRect(rectF, paint);
    }

    public final float H0() {
        return (a1() - b1()) + pm.M(8.0f);
    }

    /* JADX WARN: Code restructure failed: missing block: B:45:0x016a, code lost:
    
        if (r4.e != r3) goto L48;
     */
    /* JADX WARN: Removed duplicated region for block: B:105:0x019e  */
    /* JADX WARN: Removed duplicated region for block: B:40:0x0160  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void I(Canvas canvas, int i, nxc nxcVar, float f, float f2, float f3, float f4) {
        float f5;
        float f6;
        float f7;
        TLRPC.Document document;
        TLRPC.Document document2;
        float f8;
        float f9;
        float f10;
        Bitmap bitmap;
        Paint b;
        Canvas canvas2 = canvas;
        long currentAnimationTimeMillis = AnimationUtils.currentAnimationTimeMillis();
        if (i == this.Y7) {
            if (this.b8 < this.a8) {
                float l = 1.0f - Utilities.l((currentAnimationTimeMillis - r12) / 120.0f);
                f5 = 1.0f - ((1.0f - (l * l)) * 0.06f);
            } else {
                f5 = dd8.u(1.0f, (float) g1((currentAnimationTimeMillis - r6) / 1000.0f, 0.6d, 0.3d), 0.06f, 1.0f);
            }
        } else {
            f5 = 1.0f;
        }
        if (f5 != 1.0f) {
            canvas2.save();
            canvas2.scale(f5, f5, (f3 / 2.0f) + f, (f4 / 2.0f) + f2);
        }
        int[] iArr = this.m2;
        e0(iArr, i);
        int i2 = iArr[0];
        int i3 = iArr[1];
        ArrayList<hwc> arrayList = nxcVar.attributes;
        int size = arrayList.size();
        int i4 = 0;
        TLRPC.Document document3 = null;
        while (i4 < size) {
            hwc hwcVar = arrayList.get(i4);
            i4++;
            hwc hwcVar2 = hwcVar;
            if (hwcVar2 instanceof vwc) {
                document3 = ((vwc) hwcVar2).document;
            }
        }
        RectF rectF = this.K1;
        rectF.set(f, f2, f + f3, f2 + f4);
        Paint paint = this.D1;
        paint.setColor(-1);
        long j = nxcVar.id;
        LongSparseArray longSparseArray = this.a6;
        RadialGradient radialGradient = (RadialGradient) longSparseArray.get(j);
        if (radialGradient == null) {
            radialGradient = new RadialGradient(0.0f, 0.0f, 1.0f, new int[]{i2, i3}, (float[]) null, Shader.TileMode.CLAMP);
            longSparseArray.put(nxcVar.id, radialGradient);
        }
        float f11 = f4 * 0.7f;
        float max = Math.max(1.0f, f3 / f4) * f11;
        Matrix matrix = this.X5;
        matrix.setScale(max, f11);
        matrix.postTranslate(rectF.centerX(), rectF.centerY());
        radialGradient.setLocalMatrix(matrix);
        paint.setShader(radialGradient);
        float f12 = this.d8;
        canvas2.drawRoundRect(rectF, f12, f12, paint);
        paint.setShader(null);
        canvas2.save();
        this.I1.rewind();
        this.I1.addRoundRect(rectF, f12, f12, Path.Direction.CW);
        canvas2.clipPath(this.I1);
        int i5 = iArr[2] | (-16777216);
        g59 l1 = l1(nxcVar);
        cn cnVar = l1.a;
        if (cnVar == null || cnVar.f[0] == null) {
            f6 = f12;
            f7 = 0.7f;
            document = document3;
        } else {
            canvas2.save();
            canvas2.translate(rectF.centerX(), rectF.centerY());
            int i6 = Build.VERSION.SDK_INT;
            if (i6 >= 29) {
                cn cnVar2 = l1.a;
                f7 = 0.7f;
                Drawable drawable = cnVar2.f[0];
                if (drawable != null && cnVar2.d.c == 1.0f && (drawable instanceof en)) {
                    en enVar = (en) drawable;
                    vm vmVar = enVar.k;
                    if (vmVar != null) {
                        long h = enVar.h();
                        document = document3;
                        if (h == l1.b) {
                            bitmap = vmVar.m();
                            if (bitmap == null) {
                                if (l1.c != bitmap || (b = l1.d) == null) {
                                    l1.c = bitmap;
                                    b = v4.b(bitmap);
                                    l1.d = b;
                                }
                                l1.e = i5;
                                b.setColorFilter(i6 >= 29 ? rz.D(i5) : new PorterDuffColorFilter(i5, PorterDuff.Mode.SRC_IN));
                                f6 = f12;
                                aua.b(canvas2, 2, l1.d, bitmap, rectF.width(), rectF.height(), 1.0f);
                                canvas2 = canvas;
                                canvas2.restore();
                            } else {
                                f6 = f12;
                                l1.a.k(Integer.valueOf(i5));
                                canvas2 = canvas;
                                aua.a(canvas2, 2, l1.a, rectF.width(), rectF.height(), 1.0f, 1.0f);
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
            aua.a(canvas2, 2, l1.a, rectF.width(), rectF.height(), 1.0f, 1.0f);
            canvas2.restore();
        }
        canvas2.restore();
        paint.setColor(318767103);
        canvas2.drawRoundRect(rectF, f6, f6, paint);
        Paint paint2 = this.E1;
        paint2.setColor(1308622847);
        paint2.setStrokeWidth(Math.max(1.0f, pm.O(0.4f)));
        RectF rectF2 = this.e6;
        rectF2.set(rectF);
        rectF2.inset(0.5f, 0.5f);
        float f13 = f6 - 0.5f;
        canvas2.drawRoundRect(rectF2, f13, f13, paint2);
        long currentAnimationTimeMillis2 = AnimationUtils.currentAnimationTimeMillis();
        int i7 = this.U7;
        if (i != i7 || this.X7 <= 0.5f) {
            document2 = document;
            if (i == this.Z7 || (i == i7 && this.X7 < 0.5f)) {
                float l2 = Utilities.l((currentAnimationTimeMillis2 - this.c8) / 180.0f);
                f8 = 1.0f - (l2 * l2);
            } else {
                f8 = 0.0f;
            }
        } else {
            document2 = document;
            float l3 = 1.0f - Utilities.l((currentAnimationTimeMillis2 - this.b8) / 260.0f);
            f8 = vp1.f(l3, l3, l3, 1.0f);
        }
        if (f8 > 0.002f) {
            boolean z = i == this.U7 && this.X7 > 0.5f;
            f9 = 3.0f;
            float V1 = pm.V1(pm.O(1.0f), pm.M(4.0f), f8);
            float M = pm.M(2.0f) * f8;
            float min = Math.min(1.0f, z ? f8 * 4.0f : f8 * 3.0f);
            rectF2.set(rectF);
            rectF2.inset(V1, V1);
            paint2.setColor(-1);
            paint2.setAlpha((int) (min * 255.0f * (i == this.U7 ? (f8 * 0.3f) + f7 : 1.0f)));
            paint2.setStrokeWidth(M);
            float f14 = f6 - V1;
            canvas2.drawRoundRect(rectF2, Math.max(0.0f, f14), Math.max(0.0f, f14), paint2);
        } else {
            f9 = 3.0f;
        }
        if (document2 != null) {
            en g0 = g0(nxcVar.id, document2);
            float f15 = 0.82f * f4;
            long currentAnimationTimeMillis3 = AnimationUtils.currentAnimationTimeMillis();
            int i8 = this.U7;
            if (i == i8 && this.X7 > 0.5f) {
                f10 = 1.0f - (((float) g1((currentAnimationTimeMillis3 - this.b8) / 1000.0f, 0.6d, 0.3d)) * 0.14f);
            } else if (i == this.Z7 || (i == i8 && this.X7 < 0.5f)) {
                float l4 = Utilities.l((currentAnimationTimeMillis3 - this.c8) / 180.0f);
                f10 = ((f9 - (l4 * 2.0f)) * 0.14f * l4 * l4) + 0.86f;
            } else {
                f10 = 1.0f;
            }
            float f16 = (f15 * f10) / 2.0f;
            g0.setBounds((int) (rectF.centerX() - f16), (int) (rectF.centerY() - f16), (int) (rectF.centerX() + f16), (int) (rectF.centerY() + f16));
            g0.setAlpha(ws7.d4);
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
        nxc nxcVar = (nxc) this.z1.get(i);
        f59 f59Var = new f59();
        f59Var.a = (byte) 2;
        f59Var.f = i;
        final e59 e59Var = new e59();
        e59Var.a = (byte) 2;
        e59Var.q = i;
        long j = nxcVar.id;
        e59Var.r = (int) (j ^ (j >>> 32));
        ArrayList<hwc> arrayList = nxcVar.attributes;
        int size = arrayList.size();
        int i4 = 0;
        int i5 = 0;
        while (i5 < size) {
            hwc hwcVar = arrayList.get(i5);
            i5++;
            hwc hwcVar2 = hwcVar;
            if ((hwcVar2 instanceof zwc) && (document2 = ((zwc) hwcVar2).document) != null) {
                e59Var.A = document2;
                e59Var.c = en.l(this.b, 9, document2);
            } else if ((hwcVar2 instanceof vwc) && (document = ((vwc) hwcVar2).document) != null) {
                e59Var.z = document;
                e59Var.d = en.l(this.b, 24, document);
            }
        }
        e0(this.m2, i);
        f59Var.b = x(this.m2[0], false);
        int x = x(this.m2[1], true);
        f59Var.c = x;
        f59Var.d = this.m2[2];
        f59Var.e = v(f59Var.b, x);
        f59Var.h = Z0(f59Var.b);
        f59Var.g = r39.k(0.5f, f59Var.b, f59Var.c);
        e59Var.j = k1(f59Var.d, f59Var.b);
        double[] dArr = {r15, 0.0d, 0.0d};
        en2.k(k1(f59Var.d, f59Var.b) | (-16777216), dArr);
        double min = Math.min(97.0d, dArr[0] + 20.0d);
        float[] fArr = new float[3];
        Color.colorToHSV(en2.b(min, dArr[1], dArr[2]), fArr);
        fArr[1] = Math.min(1.0f, fArr[1] * 1.15f);
        e59Var.s = Color.HSVToColor(fArr) | (-16777216);
        e59Var.v.setColorFilter(new PorterDuffColorFilter(e59Var.s, PorterDuff.Mode.SRC_IN));
        e59Var.t = -1;
        e59Var.B = nxcVar;
        en enVar = e59Var.c;
        if (enVar != null) {
            enVar.b(this);
        }
        en enVar2 = e59Var.d;
        if (enVar2 != null) {
            enVar2.b(this);
        }
        TLRPC.Document document3 = e59Var.z;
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
                    jvb jvbVar = document3.attributes.get(i4);
                    if (((jvbVar instanceof ovb) || (jvbVar instanceof qvb)) && (i2 = jvbVar.w) > 0 && (i3 = jvbVar.h) > 0) {
                        break;
                    } else {
                        i4++;
                    }
                }
                final Path path2 = new Path(path);
                float f3 = Q9;
                final float f4 = f3 / i2;
                final float f5 = f3 / i3;
                final int i7 = e59Var.j;
                Utilities.e.b(new Runnable() { // from class: b59
                    @Override // java.lang.Runnable
                    public final void run() {
                        Bitmap bitmap;
                        float f6 = f4;
                        float f7 = f5;
                        int i8 = i7;
                        Path path3 = path2;
                        try {
                            int i9 = h59.Q9;
                            bitmap = Bitmap.createBitmap(i9, i9, Bitmap.Config.ARGB_8888);
                            Canvas canvas = new Canvas(bitmap);
                            canvas.scale(f6, f7);
                            Paint paint = new Paint(1);
                            paint.setColor(i8);
                            canvas.drawPath(path3, paint);
                            bitmap.prepareToDraw();
                        } catch (Throwable th) {
                            qe4.g(th, true);
                            bitmap = null;
                        }
                        pm.h3(new yy8(h59.this, e59Var, bitmap, (byte) 4));
                    }
                });
            }
        }
        this.M.clear();
        Y0(f59Var, f, f2);
        if (!this.k2) {
            this.u2 = j(this.s2, 0.03f, 0.005f);
            this.s2 = AnimationUtils.currentAnimationTimeMillis();
        }
        setPattern(e59Var);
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
        if (this.J6) {
            float min = Math.min(0.0f, pm.O(oqg.a[2][8]));
            rectF3 = this.f6;
            rectF2 = rectF;
            rectF3.set(rectF2);
            rectF3.inset(min, min);
            f3 = f - min;
        } else {
            rectF2 = rectF;
            f3 = f;
            rectF3 = rectF2;
        }
        boolean z = (j0(canvas) || this.i3 == null) ? false : true;
        if (z && this.i3 != null && this.k3 != null) {
            float f5 = this.p3;
            Matrix matrix = this.n3;
            matrix.setScale(f5, f5);
            float f6 = (-f5) / 2.0f;
            matrix.postTranslate(f6, f6);
            this.k3.setLocalMatrix(matrix);
            int l = (int) (Utilities.l(f2) * 255.0f);
            Paint paint = this.m3;
            paint.setAlpha(l);
            canvas.drawRoundRect(rectF3, f3, f3, paint);
            paint.setAlpha(ws7.d4);
        }
        this.I1.rewind();
        this.I1.addRoundRect(rectF3, f3, f3, Path.Direction.CW);
        canvas.save();
        canvas.clipPath(this.I1);
        float[] fArr = oqg.b;
        if (z) {
            f4 = 0.0f;
            c = '\t';
            c2 = 3;
        } else if (rz.q() && j0(canvas)) {
            f4 = 0.0f;
            if (f2 < 1.0f) {
                canvas.saveLayerAlpha(rectF3, (int) (f2 * 255.0f));
            }
            if (!this.B6 || this.A6 <= 0.004f) {
                c = '\t';
                c2 = 3;
                Object obj = this.M1;
                canvas.save();
                canvas.scale(9.0f, 9.0f);
                rz.j(canvas, obj);
                canvas.restore();
            } else {
                canvas.save();
                canvas.scale(8.0f, 8.0f);
                if (this.C6 == null) {
                    this.C6 = yu1.d("qrSheetLift");
                }
                float round = Math.round(this.A6 * 50.0f) / 50.0f;
                c = '\t';
                f59 f59Var = this.n;
                int i = f59Var != null ? f59Var.b : 0;
                if (round == this.D6 && this.E6 == 1 && this.F6 == i) {
                    c2 = 3;
                } else {
                    this.D6 = round;
                    this.E6 = 1;
                    this.F6 = i;
                    Object obj2 = this.C6;
                    c2 = 3;
                    float max = (fArr[10] / 100.0f) * round * ((float) Math.max(0.0d, Math.min(1.0d, (0.85d - (f59Var != null ? en2.h(f59Var.b) : 0.3d)) / 0.45d)));
                    float B = c50.B(fArr[11], 100.0f, round, 1.0f);
                    float f7 = ((0.5f - (B * 0.5f)) + max) * 255.0f;
                    rz.y(obj2, Math.max(0.5f, pm.O(pm.V1(fArr[2], fArr[12], round)) / 8.0f), new float[]{B, 0.0f, 0.0f, 0.0f, f7, 0.0f, B, 0.0f, 0.0f, f7, 0.0f, 0.0f, B, 0.0f, f7, 0.0f, 0.0f, 0.0f, 1.0f, 0.0f});
                }
                Canvas c3 = rz.c((getWidth() + 7) / 8, (getHeight() + 7) / 8, this.C6);
                c3.scale(0.125f, 0.125f);
                rz.j(c3, this.L1);
                rz.m(this.C6);
                rz.j(canvas, this.C6);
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
        int i2 = this.c9;
        if (i2 == 0) {
            i2 = g((fArr[c2] + (this.B6 ? fArr[c] * this.A6 : f4)) / 100.0f, 16777215);
        }
        Paint paint2 = this.D1;
        paint2.setColor(i2);
        paint2.setAlpha((int) (Color.alpha(paint2.getColor()) * f2));
        canvas.drawRect(rectF3, paint2);
        g49.b(canvas, rectF3, f2);
        boolean z2 = this.B6;
        if ((((z2 || this.J6) ? f4 : (fArr[21] / 100.0f) * this.k6) > f4 || fArr[39] > f4) && this.I3 && !z2 && !this.J6) {
            int width = getWidth();
            int height = getHeight();
            float c1 = c1(rectF3.left, rectF3.centerY(), width, height);
            float c12 = c1(rectF3.centerX(), rectF3.centerY(), width, height);
            float c13 = c1(rectF3.right, rectF3.centerY(), width, height);
            if (c1 + c12 + c13 > 0.01f) {
                float f8 = ((fArr[39] * 1.25f) / 100.0f) * this.k6 * 0.1f;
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
        float M = pm.M(90.0f);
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
        d59 d59Var = this.V3;
        int i9 = d59Var.m;
        float[] fArr = d59Var.j;
        float[] fArr2 = d59Var.i;
        float[] fArr3 = d59Var.h;
        float[] fArr4 = d59Var.g;
        float[] fArr5 = d59Var.f;
        float[] fArr6 = d59Var.e;
        float[] fArr7 = d59Var.d;
        float[] fArr8 = d59Var.c;
        long[] jArr = d59Var.a;
        boolean[] zArr = d59Var.b;
        int[] iArr = d59Var.k;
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
                if (iArr[i6] == this.u0) {
                    i7 = i6;
                }
            } else {
                f7 = 0.0f;
            }
            float f26 = this.x;
            i7 = i6;
            double max = Math.max(f26, f6 - f26);
            float f27 = this.y;
            float hypot = ((float) Math.hypot(max, Math.max(f27, f5 - f27))) + pm.M(60.0f);
            float f28 = f - this.x;
            float f29 = f2 - this.y;
            float sqrt = (float) Math.sqrt((f29 * f29) + (f28 * f28));
            if (sqrt <= x1(this.s) * hypot) {
                if (i7 < 0) {
                    if (d59Var.m >= 3072) {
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
                                int[] iArr2 = d59Var.l;
                                f18 = f28;
                                int i12 = d59Var.m;
                                d59Var.m = i12 + 1;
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
                    iArr[i8] = this.u0;
                    float f30 = 1.0f / f4;
                    if (sqrt > 1.0f) {
                        f20 = f18 / sqrt;
                        f21 = f19 / sqrt;
                    } else {
                        f20 = f7;
                        f21 = -1.0f;
                    }
                    fArr6[i8] = c50.y(f20, pm.M(360.0f), f30, fArr6[i8]);
                    fArr5[i8] = c50.y(f21, pm.M(360.0f), f30, fArr5[i8]);
                    fArr3[i8] = c50.y(f20 >= f7 ? 1.0f : -1.0f, 180.0f, f30, fArr3[i8]);
                    fArr[i8] = fArr[i8] + 1.8f;
                }
                if (i8 < 0) {
                    f8 = f + fArr8[i8];
                    f9 = f2 + fArr7[i8];
                    this.r0 = fArr4[i8];
                    this.s0 = fArr2[i8];
                } else {
                    float f31 = f7;
                    this.r0 = f31;
                    this.s0 = f31;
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
                            this.q0 = f1;
                            if (f1 <= 0.004f) {
                                return false;
                            }
                            if (f3 * f110 < pm.M(10.0f)) {
                                f110 = pm.M(10.0f) / Math.max(1.0f, f3);
                            }
                            float f33 = f15 * f110;
                            if (i3 != 1) {
                                f33 = Math.max(f33, Math.min(f3, pm.M(9.0f)) / Math.max(1.0f, f3));
                            }
                            this.p0 = f33;
                            float f34 = (f3 * f33) / f12;
                            float l2 = Utilities.l(Math.min(Math.min(f8 - f34, (f6 - f8) - f34), Math.min(f9 - f34, (f5 - f9) - f34)) / pm.M(12.0f));
                            float f35 = (3.0f - (l2 * f12)) * l2 * l2 * this.q0;
                            this.q0 = f35;
                            if (f35 <= 0.004f) {
                                return false;
                            }
                            this.T3 = f8;
                            this.U3 = f9;
                            this.t0 = c1(f8, f9, i, i2);
                            this.w4 = this.v4;
                            this.z4 = this.x4;
                            this.A4 = this.y4;
                            return true;
                        }
                        float exp3 = (float) Math.exp((f9 / M) - 1.0f);
                        f17 = M * exp3;
                        f15 = Math.min(f15, exp3);
                        f9 = f17;
                        f1 = f1(0.08f, 0.25f, f15) * f111;
                        this.q0 = f1;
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
                this.q0 = f1;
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
        if (this.o1 <= 0.001f) {
            return;
        }
        float M = pm.M(222.0f);
        float M2 = pm.M(46.0f);
        float M3 = pm.M(54.0f);
        float f4 = this.C0 ? M2 + M2 : M2 + M3 + M2;
        float f5 = this.j1;
        RectF rectF = this.S5;
        float M4 = f5 > 0.5f ? (rectF.bottom + pm.M(6.0f)) - f4 : rectF.top - pm.M(6.0f);
        float width = (getWidth() - M) / 2.0f;
        RectF rectF2 = this.T8;
        rectF2.set(width, M4, M + width, f4 + M4);
        float f6 = this.N8;
        float f7 = this.O8;
        float l = Utilities.l(this.o1);
        float V1 = pm.V1(rectF.left, rectF2.left, f6);
        float V12 = pm.V1(rectF.top, rectF2.top, f7);
        float V13 = pm.V1(rectF.right, rectF2.right, f6);
        float V14 = pm.V1(rectF.bottom, rectF2.bottom, f7);
        RectF rectF3 = this.S8;
        rectF3.set(V1, V12, V13, V14);
        float min = Math.min(rectF3.height() / 2.0f, Math.min(rectF3.width() / 2.0f, pm.V1(rectF.height() / 2.0f, pm.M(22.0f), Utilities.l(f7))));
        float z = zo6.z(this.P8, 9.0f, 1.0f, -0.25f) * pm.M(5.0f);
        float f8 = rectF3.left;
        float f9 = rectF3.top;
        float f10 = rectF3.right;
        float f11 = 1.0f;
        float f12 = rectF3.bottom;
        float centerX = rectF3.centerX();
        this.R8.rewind();
        float f13 = f8 + min;
        this.R8.moveTo(f13, f9);
        float f14 = f10 - min;
        this.R8.lineTo(f14, f9);
        float f15 = f9 + min;
        this.R8.quadTo(f10, f9, f10, f15);
        float f16 = f12 - min;
        this.R8.lineTo(f10, f16);
        this.R8.quadTo(f10, f12, f14, f12);
        float f17 = f12 + z;
        this.R8.cubicTo(pm.V1(f14, centerX, 0.55f), f17, pm.V1(f13, centerX, 0.55f), f17, f13, f12);
        this.R8.quadTo(f8, f12, f8, f16);
        this.R8.lineTo(f8, f15);
        this.R8.quadTo(f8, f9, f13, f9);
        this.R8.close();
        float max = Math.max(0.0f, z) + f12;
        RectF rectF4 = this.K1;
        rectF4.set(f8, f9, f10, max);
        Path path = this.R8;
        canvas2.save();
        canvas2.clipPath(path);
        float f18 = 255.0f;
        if (rz.q() && j0(canvas)) {
            Object obj = this.M1;
            canvas2.save();
            canvas2.scale(9.0f, 9.0f);
            rz.j(canvas2, obj);
            canvas2.restore();
        } else if (this.i3 != null) {
            int l2 = (int) (Utilities.l(1.0f) * 255.0f);
            Paint paint = this.l3;
            paint.setAlpha(l2);
            Bitmap bitmap = this.i3;
            if (bitmap != null) {
                y(canvas2, bitmap);
            }
            paint.setAlpha(ws7.d4);
        } else {
            H(canvas2, rectF4, 1.0f);
        }
        Paint paint2 = this.D1;
        paint2.setColor(352321535);
        paint2.setAlpha((int) (Color.alpha(paint2.getColor()) * 1.0f));
        canvas2.drawRect(rectF4, paint2);
        g49.b(canvas2, rectF4, 1.0f);
        canvas2.restore();
        C(canvas2, path, rectF4, 0.0f, 1.0f);
        canvas2.save();
        canvas2.clipPath(this.R8);
        float f19 = l / 0.3f;
        float l3 = 1.0f - Utilities.l(f19);
        float f20 = 0.004f;
        float f21 = 0.15f;
        boolean z2 = false;
        int i2 = 1;
        if (l3 > 0.004f) {
            canvas2.saveLayerAlpha(rectF4, (int) (l3 * 255.0f));
            float l4 = 1.0f - (Utilities.l(f19) * 0.15f);
            canvas2.scale(l4, l4, rectF.centerX(), rectF.centerY());
            this.c6 = true;
            int width2 = getWidth();
            System.currentTimeMillis();
            B(canvas2, width2);
            this.c6 = false;
            canvas2.restore();
        }
        float centerX2 = rectF3.centerX() - rectF2.centerX();
        float f22 = rectF3.top - rectF2.top;
        float f23 = 0.6f;
        if (Math.abs(this.P8) < 0.6f) {
            centerX2 = Math.round(centerX2);
            f22 = Math.round(f22);
        }
        canvas2.save();
        canvas2.translate(centerX2, f22);
        TextPaint textPaint = this.G1;
        textPaint.setSubpixelText(true);
        textPaint.setLinearText(false);
        String[] strArr = {rf6.M0(2131746016, null), rf6.M0(this.B0 ? 2131746020 : 2131746018, null), rf6.M0(2131746015, null)};
        String[] strArr2 = {null, rf6.M0(this.B0 ? 2131746019 : 2131746017, null), null};
        int i3 = 0;
        float f24 = M4;
        while (i3 < 3) {
            RectF[] rectFArr = this.H8;
            if (i3 == i2 && this.C0) {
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
                float f1 = this.p1 > 0.5f ? f1(f21, f23, l) : f1(f23, f11, l);
                if (f1 <= f2) {
                    i = i3;
                } else {
                    M(canvas2, i3, rectFArr[i3], z2);
                    canvas2.save();
                    float f27 = (f25 / 2.0f) + f24;
                    if (i3 == 2) {
                        i = i3;
                        o0(canvas2, this.P1, rectF2.left + pm.M(26.0f), f27, pm.M(20.0f), f1);
                        canvas2 = canvas;
                    } else {
                        i = i3;
                        if (i == 0) {
                            canvas2 = canvas;
                            o0(canvas2, this.W1, rectF2.left + pm.M(26.0f), f27, pm.M(20.0f), f1);
                        } else {
                            canvas2 = canvas;
                            boolean z3 = this.B0;
                            Bitmap bitmap2 = z3 ? this.X8 : this.Y8;
                            if (bitmap2 != null) {
                                f3 = 26.0f;
                            } else {
                                int round = Math.round(pm.M(22.4f));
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
                                if (z3) {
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
                                    this.X8 = createBitmap;
                                } else {
                                    this.Y8 = createBitmap;
                                }
                                bitmap2 = createBitmap;
                            }
                            float M5 = rectF2.left + pm.M(f3);
                            Paint paint6 = this.Z8;
                            paint6.setColor(-1);
                            paint6.setAlpha((int) (f * f1));
                            canvas2.drawBitmap(bitmap2, M5 - (bitmap2.getWidth() / 2.0f), f27 - (bitmap2.getHeight() / 2.0f), paint6);
                        }
                    }
                    textPaint.setTextSize(pm.M(15.0f));
                    textPaint.setColor(-1);
                    textPaint.setAlpha((int) (f1 * f));
                    canvas2.drawText(strArr[i], rectF2.left + pm.M(52.0f), strArr2[i] != null ? f27 - pm.M(2.0f) : pm.M(5.0f) + f27, textPaint);
                    if (strArr2[i] != null) {
                        textPaint.setTextSize(pm.M(12.0f));
                        textPaint.setColor(-1493172225);
                        textPaint.setAlpha((int) (166.0f * f1));
                        canvas2.drawText(strArr2[i], rectF2.left + pm.M(52.0f), f27 + pm.M(14.0f), textPaint);
                    }
                    canvas2.restore();
                }
                f24 = f26;
            }
            i3 = i + 1;
            f18 = f;
            f20 = f2;
            f21 = 0.15f;
            z2 = false;
            i2 = 1;
            f23 = 0.6f;
            f11 = 1.0f;
        }
        canvas2.restore();
        canvas2.restore();
    }

    public final void K0() {
        if (this.f5 != null || this.e5) {
            return;
        }
        this.e5 = true;
        Utilities.e.b(new y49(this, en2.p(en2.f(0.4f, N0(), -16777216), 16), (byte) 0));
    }

    public final void L(float f, float f2, float f3, float f4, Canvas canvas, RectF rectF) {
        float min = Math.min(f3, f4);
        float max = Math.max(f3, f4);
        Paint paint = this.j6;
        if (min > 0.002f) {
            paint.setShader(null);
            paint.setColor(g(min, 16777215));
            canvas.drawRect(f, rectF.top, f2, rectF.bottom, paint);
        }
        float f5 = max - min;
        if (f5 > 0.002f) {
            LinearGradient linearGradient = f4 >= f3 ? this.g6 : this.h6;
            Matrix matrix = this.i6;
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
        if (!this.I3 || this.A4 <= 0.001f) {
            return 0.0f;
        }
        float f2 = this.z4;
        float[] fArr = oqg.b;
        float max = f2 / Math.max(0.3f, fArr[50]);
        if (max > 4.0f || max < -4.0f) {
            return 0.0f;
        }
        return Math.min(pm.O(fArr[42]), (pm.M(3.5f) / 2.0f) / 0.607f) * f * max * ((float) Math.exp((-0.5f) * max * max)) * this.A4;
    }

    public final void M(Canvas canvas, int i, RectF rectF, boolean z) {
        float X0;
        long currentAnimationTimeMillis = AnimationUtils.currentAnimationTimeMillis();
        boolean z2 = this.A9 == i;
        long[] jArr = this.G9;
        if (z2) {
            X0 = X0(i, currentAnimationTimeMillis);
        } else {
            if (jArr[i] == 0) {
                return;
            } else {
                X0 = this.H9[i] * ((float) Math.exp((-(currentAnimationTimeMillis - r10)) / 180.0f));
            }
        }
        if (!z2 && X0 < 0.004f) {
            jArr[i] = 0;
            return;
        }
        float B = loa.B(X0, 2.0f, 3.0f, X0 * X0);
        float min = Math.min(1.0f, (currentAnimationTimeMillis - this.F9[i]) / 320.0f);
        float f = 1.0f - min;
        float f2 = vp1.f(f, f, f, 1.0f);
        if (!z2 || X0 < 0.996f || min < 1.0f) {
            invalidate();
        }
        float max = Math.max(rectF.left, Math.min(rectF.right, this.D9[i]));
        float max2 = Math.max(rectF.top, Math.min(rectF.bottom, this.E9[i]));
        float max3 = (float) Math.max(Math.hypot(max - rectF.left, max2 - rectF.top), Math.max(Math.hypot(max - rectF.right, max2 - rectF.top), Math.max(Math.hypot(max - rectF.left, max2 - rectF.bottom), Math.hypot(max - rectF.right, max2 - rectF.bottom))));
        int i2 = (16777215 & (z ? 335544320 : 738197503)) | (((int) ((r7 >>> 24) * B)) << 24);
        Paint paint = this.B9;
        paint.setColor(i2);
        this.C9.rewind();
        if (i == 3 || i == 4 || i == 11) {
            this.C9.addOval(rectF, Path.Direction.CW);
        } else if (i >= 6 || i == 5) {
            float min2 = Math.min(pm.M(20.0f), rectF.height() / 2.0f);
            this.C9.addRoundRect(rectF, min2, min2, Path.Direction.CW);
        } else {
            this.C9.addRect(rectF, Path.Direction.CW);
        }
        canvas.save();
        canvas.clipPath(this.C9);
        canvas.drawCircle(max, max2, Math.max(pm.M(6.0f), max3 * f2), paint);
        canvas.restore();
    }

    public final void M0(int i, f59 f59Var, int i2, int i3) {
        int i4 = i * 7;
        byte b = f59Var.a;
        float[] fArr = this.t3;
        if (b == 0 && f59Var.f == P9) {
            fArr[i4] = 0.0f;
            fArr[i4 + 1] = 0.0f;
            fArr[i4 + 2] = 0.0f;
            float f = T9;
            fArr[i4 + 3] = f;
            float f2 = U9;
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
        int i6 = f59Var.b;
        int[] iArr = this.v3;
        iArr[i5] = i6;
        iArr[i5 + 1] = f59Var.g;
        iArr[i5 + 2] = f59Var.c;
    }

    /* JADX WARN: Removed duplicated region for block: B:101:0x03b9  */
    /* JADX WARN: Removed duplicated region for block: B:110:0x0459  */
    /* JADX WARN: Removed duplicated region for block: B:126:0x04cf  */
    /* JADX WARN: Removed duplicated region for block: B:129:0x04dc A[SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:131:0x03c5  */
    /* JADX WARN: Removed duplicated region for block: B:146:0x0c85  */
    /* JADX WARN: Removed duplicated region for block: B:149:0x0cd3  */
    /* JADX WARN: Removed duplicated region for block: B:152:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:243:0x0a9e  */
    /* JADX WARN: Removed duplicated region for block: B:247:0x0aa7  */
    /* JADX WARN: Removed duplicated region for block: B:261:0x0b72  */
    /* JADX WARN: Removed duplicated region for block: B:267:0x0bbf  */
    /* JADX WARN: Removed duplicated region for block: B:270:0x0bf4  */
    /* JADX WARN: Removed duplicated region for block: B:273:0x0c3f  */
    /* JADX WARN: Removed duplicated region for block: B:275:0x0c44  */
    /* JADX WARN: Removed duplicated region for block: B:278:0x0c47 A[SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:279:0x0bec  */
    /* JADX WARN: Removed duplicated region for block: B:293:0x0c4d A[EDGE_INSN: B:293:0x0c4d->B:294:0x0c4d BREAK  A[LOOP:2: B:245:0x0aa3->B:277:0x0c47], SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:297:0x0c54 A[LOOP:3: B:295:0x0c50->B:297:0x0c54, LOOP_END] */
    /* JADX WARN: Removed duplicated region for block: B:301:0x0c7d  */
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
        h59 h59Var;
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
        RectF rectF3;
        float f10;
        int i7;
        float[] fArr;
        int i8;
        float f11;
        float f12;
        float f13;
        float f14;
        boolean z2;
        float f15;
        float f16;
        float f17;
        TLRPC.Document document;
        ArrayList<TLRPC.Document> arrayList2;
        float f18;
        long j;
        float f19;
        float f20;
        float f21;
        float V1;
        float f22;
        float f23;
        float x;
        float f24;
        int i9;
        int i10;
        float l;
        float f25;
        int i11;
        int i12;
        int i13;
        float f26;
        float f27;
        int length;
        int[] iArr;
        LinearGradient[] linearGradientArr;
        LinearGradient linearGradient;
        LinearGradient linearGradient2;
        float V12;
        float M;
        float min;
        h59 h59Var2 = this;
        float f28 = h59Var2.j1;
        if (f28 <= 0.001f) {
            return;
        }
        float l2 = Utilities.l(f28);
        float b1 = h59Var2.b1();
        float a1 = h59Var2.a1();
        float f29 = a1 - b1;
        float M2 = pm.M(10.0f);
        float M3 = i - pm.M(10.0f);
        RectF rectF4 = h59Var2.D7;
        rectF4.set(M2, f29, M3, a1);
        float height = (h59Var2.getHeight() - h59Var2.E3) - pm.M(40.0f);
        float M4 = pm.M(10.0f) - pm.M(3.0f);
        float f30 = i;
        float f31 = f30 / 2.0f;
        float max = Math.max(M4, pm.V1(f31 - pm.M(72.0f), rectF4.left, f28));
        float V13 = pm.V1(height - pm.M(20.0f), f29, f28);
        float min2 = Math.min(f30 - M4, pm.V1(f31 + pm.M(72.0f), rectF4.right, f28));
        float V14 = pm.V1(pm.M(20.0f) + height, a1, l2);
        RectF rectF5 = h59Var2.I7;
        rectF5.set(max, V13, min2, V14);
        float min3 = Math.min(rectF5.height() / 2.0f, pm.Y1(l2, pm.M(20.0f), pm.M(28.17f)));
        float f32 = 0.5f;
        int i14 = 1;
        h59Var2.J6 = l2 > 0.5f;
        if (l2 >= 0.35f) {
            f = 0.35f;
            if (h59Var2.n6 || h59Var2.k1 <= 0.5f) {
                f2 = 10.0f;
                rectF = rectF4;
            } else {
                h59Var2.n6 = true;
                f2 = 10.0f;
                rectF = rectF4;
                h59Var2.l6 = AnimationUtils.currentAnimationTimeMillis();
            }
        } else {
            rectF = rectF4;
            f = 0.35f;
            f2 = 10.0f;
        }
        if (l2 < 0.05f) {
            h59Var2.n6 = false;
        }
        h59Var2.A6 = l2;
        h59Var2.B6 = true;
        h59Var2.J(canvas, rectF5, min3, 1.0f);
        h59Var2.B6 = false;
        h59Var2.J6 = false;
        f59 f59Var = h59Var2.n;
        int i15 = f59Var != null ? f59Var.h : TLObject.FLAG_30;
        float f33 = f2;
        Paint paint = h59Var2.D1;
        paint.setColor(i15);
        paint.setAlpha((int) (Color.alpha(i15) * l2));
        float[][] fArr2 = oqg.a;
        if (l2 > 0.5f) {
            float min4 = Math.min(0.0f, pm.O(fArr2[2][8]));
            RectF rectF6 = h59Var2.e6;
            rectF6.set(rectF5);
            rectF6.inset(min4, min4);
            float f34 = min3 - min4;
            canvas.drawRoundRect(rectF6, f34, f34, paint);
        } else {
            canvas.drawRoundRect(rectF5, min3, min3, paint);
        }
        float l3 = 1.0f - Utilities.l(l2 / f);
        int i16 = 3;
        if (l3 > 0.0f) {
            canvas.save();
            h59Var2.I1.rewind();
            h59Var2.I1.addRoundRect(rectF5, min3, min3, Path.Direction.CW);
            canvas.clipPath(h59Var2.I1);
            float M5 = pm.M(144.0f) / 3.0f;
            int i17 = 0;
            while (i17 < i16) {
                int i18 = i16;
                float f35 = min3;
                float f36 = l3;
                o0(canvas, h59Var2.o7[i17], loa.w(i17, f32, M5, f31 - pm.M(72.0f)), pm.V1(height, height - pm.M(f33), l2), loa.A(l2 * 0.15f, i17 == h59Var2.l1 ? 1 : 0, 1.0f, pm.M(i17 == 1 ? 24.5f : 22.0f)), f36);
                i17++;
                f32 = 0.5f;
                l3 = f36;
                h59Var2 = this;
                i14 = 1;
                min3 = f35;
                i16 = i18;
                l2 = l2;
            }
            f3 = f32;
            f4 = l2;
            i3 = i16;
            f5 = min3;
            i4 = i14;
            h59Var = h59Var2;
            canvas.restore();
        } else {
            f3 = 0.5f;
            f4 = l2;
            i3 = 3;
            f5 = min3;
            i4 = 1;
            h59Var = h59Var2;
        }
        float f37 = h59Var.H7;
        if (f37 <= 0.004f) {
            return;
        }
        int i19 = f37 < 0.999f ? i4 : 0;
        if (i19 != 0) {
            RectF rectF7 = rectF;
            int i20 = (int) (f37 * 255.0f);
            canvas2 = canvas;
            rectF2 = rectF7;
            canvas2.saveLayerAlpha(rectF7.left, f29, rectF7.right, a1, i20);
            f6 = f29;
            f7 = a1;
        } else {
            canvas2 = canvas;
            f6 = f29;
            f7 = a1;
            rectF2 = rectF;
        }
        canvas2.save();
        h59Var.I1.rewind();
        h59Var.I1.addRoundRect(rectF5, f5, f5, Path.Direction.CW);
        canvas2.clipPath(h59Var.I1);
        int i21 = h59Var.l1 != i4 ? i4 : 0;
        if (i21 != 0) {
            canvas2.saveLayer(rectF5, null);
        }
        canvas2.save();
        canvas2.translate(0.0f, (1.0f - h59Var.H7) * pm.M(14.0f));
        canvas2.translate(0.0f, -h59Var.n1);
        float M6 = pm.M(4.0f) + f6;
        int i22 = h59Var.l1;
        if (i22 == 0) {
            float width = (rectF2.width() - pm.M(8.0f)) / 6.0f;
            float min5 = Math.min(width - pm.M(f33), pm.M(44.0f));
            int i23 = h59Var.k1 > f3 ? i4 : 0;
            if (i23 != 0) {
                float V0 = h59Var.V0();
                f21 = 1.0f;
                float f38 = 1.0f - V0;
                V1 = pm.V1(0.8f, 1.0f, vp1.f(f38, f38, f38, 1.0f));
                f22 = V0;
            } else {
                f21 = 1.0f;
                V1 = pm.V1(0.96f, 1.0f, h59Var.H7);
                f22 = 1.0f;
            }
            if (i23 != 0 && f22 < f21) {
                h59Var.invalidate();
            }
            canvas2.save();
            float centerX = rectF2.centerX();
            float f39 = h59Var.n1;
            if (i23 != 0) {
                x = f39 + f7;
                f23 = 0.8f;
            } else {
                f23 = 0.8f;
                x = vp1.x(f7, f6, 2.0f, f39 + f6);
            }
            canvas2.scale(V1, V1, centerX, x);
            int i24 = 0;
            while (i24 < k41.b.length) {
                int d = k41.d(i24);
                float f40 = f3;
                float w = loa.w(i24 % 6, f40, width, rectF2.left + pm.M(4.0f));
                float w2 = loa.w(i24 / 6, f40, width, M6);
                float f41 = w2 - h59Var.n1;
                float f42 = M6;
                if (f41 > i2 + width || f41 < f6 - width) {
                    f24 = f6;
                    i9 = i19;
                    i10 = i21;
                } else {
                    float j2 = os2.j(f41, f6, width, f33, 0.0f);
                    if (i23 != 0) {
                        l = Utilities.l(((f22 * 420.0f) - (j2 * 12.0f)) / 300.0f);
                        f25 = 0.82f;
                    } else {
                        l = Utilities.l((h59Var.H7 - (j2 * 0.02f)) / f23);
                        f25 = 0.85f;
                    }
                    float f43 = 1.0f - l;
                    float j1 = (((1.0f - ((f43 * f43) * f43)) * (1.0f - f25)) + f25) * h59Var.j1(i24);
                    if (j1 != 1.0f) {
                        canvas2.save();
                        canvas2.scale(j1, j1, w, w2);
                    }
                    float f44 = min5 / 2.0f;
                    if (d == P9) {
                        i11 = -12602881;
                    } else {
                        k();
                        i11 = L9[d];
                    }
                    int i25 = i11;
                    if (d == P9) {
                        i12 = -15308082;
                    } else {
                        k();
                        i12 = M9[d];
                    }
                    int i26 = i12;
                    f59 f59Var2 = h59Var.n;
                    if (f59Var2 != null && f59Var2.a == 0) {
                        int i27 = f59Var2.f;
                    }
                    if (i24 == h59Var.D8) {
                        f27 = h59Var.F8;
                    } else if (i24 == h59Var.E8) {
                        f27 = h59Var.G8;
                    } else {
                        i13 = -1;
                        f26 = 0.0f;
                        paint.setColor(i13);
                        LinearGradient[] linearGradientArr2 = h59Var.A8;
                        f24 = f6;
                        length = linearGradientArr2.length;
                        iArr = k41.b;
                        if (length == iArr.length) {
                            LinearGradient[] linearGradientArr3 = new LinearGradient[iArr.length];
                            h59Var.A8 = linearGradientArr3;
                            h59Var.B8 = new int[iArr.length];
                            linearGradientArr = linearGradientArr3;
                        } else {
                            linearGradientArr = linearGradientArr2;
                        }
                        linearGradient = linearGradientArr[i24];
                        if (linearGradient == null && h59Var.B8[i24] == (i25 * 31) + i26) {
                            linearGradient2 = linearGradient;
                        } else {
                            LinearGradient linearGradient3 = new LinearGradient(0.0f, 0.0f, 1.0f, 1.0f, i25, i26, Shader.TileMode.CLAMP);
                            linearGradientArr[i24] = linearGradient3;
                            h59Var.B8[i24] = (i25 * 31) + i26;
                            linearGradient2 = linearGradient3;
                        }
                        float f45 = f44 * 2.0f;
                        Matrix matrix = h59Var.m7;
                        matrix.setScale(f45, f45);
                        float f46 = w - f44;
                        i9 = i19;
                        float f47 = w2 - f44;
                        matrix.postTranslate(f46, f47);
                        linearGradient2.setLocalMatrix(matrix);
                        paint.setShader(linearGradient2);
                        canvas2.drawCircle(w, w2, f44, paint);
                        paint.setShader(null);
                        float max2 = Math.max(0.0f, -pm.O(fArr2[i3][8])) + 1.0f;
                        float f48 = (w2 + f44) - max2;
                        RectF rectF8 = h59Var.l7;
                        rectF8.set(f46 + max2, f47 + max2, (w + f44) - max2, f48);
                        i10 = i21;
                        float f49 = f23;
                        h59Var.C8.a(f44 - max2, 1.0f, 3, canvas, rectF8);
                        canvas2 = canvas;
                        if (f26 > 0.01f) {
                            boolean z3 = i24 == h59Var.D8;
                            float M7 = (f44 - pm.M(4.0f)) - pm.M(1.0f);
                            if (z3) {
                                V12 = pm.V1(f49, 1.0f, f26) * M7;
                                M = pm.M(2.0f);
                                min = f26;
                            } else {
                                V12 = pm.V1(f44 - pm.O(1.0f), M7, f26);
                                M = pm.M(2.0f) * f26;
                                min = Math.min(1.0f, f26 * 3.0f);
                            }
                            double h = en2.h(i25);
                            Paint paint2 = h59Var.E1;
                            if (h > 0.62d) {
                                paint2.setColor(a(min, 939524096));
                                float O = pm.O(1.2f);
                                if (z3) {
                                    f26 = 1.0f;
                                }
                                paint2.setStrokeWidth((O * f26) + M);
                                canvas2.drawCircle(w, w2, V12, paint2);
                            }
                            paint2.setColor(a(min, -1));
                            paint2.setStrokeWidth(M);
                            canvas2.drawCircle(w, w2, V12, paint2);
                        }
                        if (j1 == 1.0f) {
                            canvas2.restore();
                            h59Var.invalidate();
                        }
                    }
                    f26 = f27;
                    i13 = -1;
                    paint.setColor(i13);
                    LinearGradient[] linearGradientArr22 = h59Var.A8;
                    f24 = f6;
                    length = linearGradientArr22.length;
                    iArr = k41.b;
                    if (length == iArr.length) {
                    }
                    linearGradient = linearGradientArr[i24];
                    if (linearGradient == null) {
                    }
                    LinearGradient linearGradient32 = new LinearGradient(0.0f, 0.0f, 1.0f, 1.0f, i25, i26, Shader.TileMode.CLAMP);
                    linearGradientArr[i24] = linearGradient32;
                    h59Var.B8[i24] = (i25 * 31) + i26;
                    linearGradient2 = linearGradient32;
                    float f452 = f44 * 2.0f;
                    Matrix matrix2 = h59Var.m7;
                    matrix2.setScale(f452, f452);
                    float f462 = w - f44;
                    i9 = i19;
                    float f472 = w2 - f44;
                    matrix2.postTranslate(f462, f472);
                    linearGradient2.setLocalMatrix(matrix2);
                    paint.setShader(linearGradient2);
                    canvas2.drawCircle(w, w2, f44, paint);
                    paint.setShader(null);
                    float max22 = Math.max(0.0f, -pm.O(fArr2[i3][8])) + 1.0f;
                    float f482 = (w2 + f44) - max22;
                    RectF rectF82 = h59Var.l7;
                    rectF82.set(f462 + max22, f472 + max22, (w + f44) - max22, f482);
                    i10 = i21;
                    float f492 = f23;
                    h59Var.C8.a(f44 - max22, 1.0f, 3, canvas, rectF82);
                    canvas2 = canvas;
                    if (f26 > 0.01f) {
                    }
                    if (j1 == 1.0f) {
                    }
                }
                i24++;
                M6 = f42;
                i19 = i9;
                i21 = i10;
                f6 = f24;
                f3 = 0.5f;
                f23 = 0.8f;
                f33 = 10.0f;
            }
            i5 = i19;
            i6 = i21;
            canvas2.restore();
        } else {
            i5 = i19;
            i6 = i21;
            float f50 = 1.2f;
            float f51 = f6;
            if (i22 != i4) {
                boolean z4 = h59Var.k1 > 0.5f;
                float V02 = z4 ? h59Var.V0() : 1.0f;
                boolean z5 = z4 && V02 < 1.0f;
                if (z5) {
                    float f52 = 1.0f - V02;
                    float V15 = pm.V1(0.75f, 1.0f, vp1.f(f52, f52, f52, 1.0f));
                    canvas2.save();
                    canvas2.scale(V15, V15, rectF2.centerX(), h59Var.n1 + f7);
                    h59Var.invalidate();
                }
                boolean h0 = h59Var.h0();
                ArrayList arrayList3 = h59Var.z1;
                if (h0) {
                    float centerX2 = rectF2.centerX();
                    float M8 = pm.M(99.0f);
                    Typeface o = pm.o();
                    TextPaint textPaint = h59Var.j8;
                    textPaint.setTypeface(o);
                    textPaint.setTextSize(pm.M(16.0f));
                    Paint.FontMetrics fontMetrics = textPaint.getFontMetrics();
                    int width2 = (int) (rectF2.width() - pm.M(32.0f));
                    f9 = V02;
                    rectF3 = rectF5;
                    boolean z6 = h59Var.A1 > 0;
                    boolean z7 = !z6;
                    StaticLayout staticLayout = h59Var.o8;
                    TextPaint textPaint2 = h59Var.k8;
                    z = z4;
                    if (staticLayout == null || h59Var.p8 != width2 || h59Var.q8 != z7) {
                        h59Var.p8 = width2;
                        h59Var.q8 = z7;
                        textPaint2.setTextSize(pm.M(14.0f));
                        Paint.FontMetrics fontMetrics2 = textPaint2.getFontMetrics();
                        h59Var.o8 = new StaticLayout(rf6.M0(!z6 ? 2131746032 : 2131746024, null), textPaint2, width2, Layout.Alignment.ALIGN_CENTER, 1.0f, pm.M(18.5f) - (fontMetrics2.descent - fontMetrics2.ascent), false);
                    }
                    float x2 = vp1.x(pm.M(300.0f), ((((fontMetrics.descent - fontMetrics.ascent) + (pm.M(22.0f) + M8)) + pm.M(7.0f)) + h59Var.o8.getHeight()) + (h59Var.A1 > 0 ? pm.M(20.0f) + pm.M(36.0f) : 0), 2.0f, f51) - pm.M(8.0f);
                    TLRPC.Document document2 = h59Var.y8;
                    int i28 = h59Var.b;
                    if (document2 != null) {
                        f17 = 36.0f;
                        document = document2;
                    } else {
                        if (h59Var.x8 == null) {
                            c7c c7cVar = new c7c();
                            h59Var.x8 = c7cVar;
                            c7cVar.short_name = "Redo_edc21keMa";
                        }
                        if (h59Var.w8) {
                            f17 = 36.0f;
                            document = null;
                        } else {
                            h59Var.w8 = true;
                            f17 = 36.0f;
                            dpd n0 = cw6.e0(i28).n0(h59Var.x8, null, false, false, new i87(h59Var, (byte) 24));
                            if (n0 != null && (arrayList2 = n0.documents) != null && !arrayList2.isEmpty()) {
                                h59Var.y8 = n0.documents.get(0);
                            }
                            document = h59Var.y8;
                        }
                    }
                    if (document != null) {
                        en enVar = h59Var.t8;
                        f10 = f7;
                        f8 = f51;
                        if (enVar != null) {
                            if (h59Var.v8 != document.id) {
                                enVar.o(h59Var);
                            }
                        }
                        en l4 = en.l(i28, 14, document);
                        h59Var.t8 = l4;
                        l4.b(h59Var);
                        h59Var.v8 = document.id;
                        h59Var.z8 = 0L;
                    } else {
                        f10 = f7;
                        f8 = f51;
                    }
                    en enVar2 = h59Var.t8;
                    vm vmVar = enVar2 != null ? enVar2.k : null;
                    long currentAnimationTimeMillis = AnimationUtils.currentAnimationTimeMillis();
                    if (vmVar == null || !vmVar.A()) {
                        f18 = x2;
                        j = 0;
                    } else {
                        f18 = x2;
                        j = 0;
                        if (h59Var.z8 == 0) {
                            h59Var.z8 = currentAnimationTimeMillis;
                        }
                    }
                    float min6 = h59Var.z8 == j ? 0.0f : Math.min(1.0f, (currentAnimationTimeMillis - r3) / 250.0f);
                    float B = loa.B(min6, 2.0f, 3.0f, min6 * min6);
                    float l5 = h59Var.k1 > 0.5f ? Utilities.l(h59Var.V0() / 0.7f) : 1.0f;
                    float f53 = 1.0f - l5;
                    float f54 = vp1.f(f53, f53, f53, 1.0f);
                    float V16 = pm.V1(0.95f, 1.0f, f54);
                    if (l5 < 1.0f) {
                        h59Var.invalidate();
                    }
                    canvas2.save();
                    canvas2.translate(0.0f, (1.0f - f54) * pm.M(6.0f));
                    float f55 = M8 / 2.0f;
                    canvas2.scale(V16, V16, centerX2, (f18 - pm.M(2.0f)) + f55);
                    a79 a79Var = h59Var.u8;
                    if (B < 1.0f) {
                        if (a79Var == null) {
                            int i29 = (int) M8;
                            a79 a79Var2 = new a79(R.raw.qr_resistance_dog, i29, i29, true, null);
                            h59Var.u8 = a79Var2;
                            a79Var2.G(1);
                            h59Var.u8.F(true);
                            h59Var.u8.N(h59Var);
                            h59Var.u8.setCallback(h59Var);
                            h59Var.u8.start();
                        }
                        if (h59Var.u8.q()) {
                            f19 = M8;
                            f20 = B;
                            h59Var.u8.setBounds((int) (centerX2 - f55), (int) (f18 - pm.M(2.0f)), (int) (centerX2 + f55), (int) ((f18 - pm.M(2.0f)) + f19));
                            h59Var.u8.setAlpha((int) ((1.0f - f20) * f4 * 255.0f));
                            h59Var.u8.draw(canvas2);
                        } else {
                            f19 = M8;
                            f20 = B;
                        }
                        h59Var.invalidate();
                    } else {
                        f19 = M8;
                        f20 = B;
                        if (a79Var != null) {
                            a79Var.y(false);
                            h59Var.u8 = null;
                        }
                    }
                    en enVar3 = h59Var.t8;
                    if (enVar3 != null && f20 > 0.0f) {
                        enVar3.setBounds((int) (centerX2 - f55), (int) (f18 - pm.M(2.0f)), (int) (f55 + centerX2), (int) ((f18 - pm.M(2.0f)) + f19));
                        h59Var.t8.setAlpha((int) (f4 * 255.0f * f20));
                        h59Var.t8.draw(canvas2);
                    }
                    canvas2.restore();
                    textPaint.setColor(-1);
                    int i30 = (int) (f4 * 255.0f);
                    textPaint.setAlpha(i30);
                    Paint.FontMetrics fontMetrics3 = textPaint.getFontMetrics();
                    float M10 = ((f18 + f19) + pm.M(18.0f)) - fontMetrics3.ascent;
                    String str = h59Var.r8;
                    canvas2.drawText(str, centerX2 - (textPaint.measureText(str) / 2.0f), M10, textPaint);
                    textPaint2.setColor(-1);
                    textPaint2.setAlpha((int) (f4 * 191.0f));
                    float M11 = M10 + fontMetrics3.descent + pm.M(7.0f);
                    canvas2.save();
                    canvas2.translate(centerX2 - (h59Var.o8.getWidth() / 2.0f), M11);
                    h59Var.o8.draw(canvas2);
                    canvas2.restore();
                    long j3 = h59Var.A1;
                    RectF rectF9 = h59Var.i8;
                    if (j3 > 0) {
                        float height2 = M11 + h59Var.o8.getHeight() + pm.M(20.0f);
                        Typeface o2 = pm.o();
                        TextPaint textPaint3 = h59Var.l8;
                        textPaint3.setTypeface(o2);
                        textPaint3.setTextSize(pm.M(14.0f));
                        String str2 = h59Var.s8;
                        float measureText = textPaint3.measureText(str2) + (pm.M(19.0f) << 1);
                        float M12 = pm.M(f17);
                        float f56 = measureText / 2.0f;
                        rectF9.set(centerX2 - f56, height2, f56 + centerX2, height2 + M12);
                        arrayList = arrayList3;
                        int saveLayer = canvas2.saveLayer(rectF9.left - 1.0f, rectF9.top - 1.0f, rectF9.right + 1.0f, rectF9.bottom + 1.0f, null);
                        paint.setColor(-1);
                        paint.setAlpha(i30);
                        float f57 = M12 / 2.0f;
                        canvas2.drawRoundRect(rectF9, f57, f57, paint);
                        h59Var.M(canvas2, 10, rectF9, true);
                        Typeface o3 = pm.o();
                        TextPaint textPaint4 = h59Var.n8;
                        textPaint4.setTypeface(o3);
                        textPaint4.setTextSize(pm.M(14.0f));
                        Paint.FontMetrics fontMetrics4 = textPaint4.getFontMetrics();
                        canvas2.drawText(str2, centerX2 - (textPaint4.measureText(str2) / 2.0f), os2.B(fontMetrics4.ascent, fontMetrics4.descent, 2.0f, rectF9.centerY()), textPaint4);
                        canvas2.restoreToCount(saveLayer);
                        if (h59Var.m8 == null) {
                            TextPaint textPaint5 = new TextPaint(1);
                            h59Var.m8 = textPaint5;
                            textPaint5.setXfermode(new PorterDuffXfermode(PorterDuff.Mode.MULTIPLY));
                        }
                        h59Var.m8.setTypeface(pm.o());
                        h59Var.m8.setTextSize(pm.M(14.0f));
                        f59 f59Var3 = h59Var.n;
                        h59Var.m8.setColor(D0(0.9f, 1.4f, 0.1f, f59Var3 != null ? en2.f(0.5f, f59Var3.b, f59Var3.c) : -8355712));
                        h59Var.m8.setAlpha(i30);
                        canvas2.drawText(str2, centerX2 - (h59Var.m8.measureText(str2) / 2.0f), os2.B(fontMetrics4.ascent, fontMetrics4.descent, 2.0f, rectF9.centerY()), h59Var.m8);
                    } else {
                        arrayList = arrayList3;
                        rectF9.setEmpty();
                    }
                } else {
                    arrayList = arrayList3;
                    z = z4;
                    f8 = f51;
                    f9 = V02;
                    rectF3 = rectF5;
                    f10 = f7;
                    if (arrayList.isEmpty()) {
                        TextPaint textPaint6 = h59Var.G1;
                        textPaint6.setColor(-1275068417);
                        textPaint6.setTextSize(pm.M(14.0f));
                        String M0 = rf6.M0(!h59Var.B1 ? 2131746026 : h59Var.A1 < 0 ? 2131746032 : 2131746025, null);
                        canvas2.drawText(M0, (f30 - textPaint6.measureText(M0)) / 2.0f, M6 + pm.M(40.0f), textPaint6);
                    }
                }
                int f0 = h59Var.f0();
                int size = arrayList.size();
                float width3 = (rectF2.width() - pm.M(8.0f)) / 3.0f;
                float f58 = f0;
                float width4 = (rectF2.width() - pm.M(8.0f)) / f58;
                float f59 = M6 + 0.0f;
                h59Var.z6 = false;
                h59Var.r6 = 0;
                int max3 = (int) Math.max(0.0d, Math.floor(((f8 + h59Var.n1) - f59) / width3));
                h59Var.p6 = max3;
                int max4 = (int) Math.max(max3, Math.floor(((h59Var.n1 + f10) - f59) / width3));
                h59Var.q6 = max4;
                int i31 = (max4 - h59Var.p6) + 1;
                boolean z8 = h59Var.k1 < 0.5f;
                h59Var.o6 = z8;
                if (z8) {
                    h59Var.t6 = AnimationUtils.currentAnimationTimeMillis() - h59Var.m6;
                    h59Var.s6 = Math.min(25.0f, 60.0f / Math.max(1, r1));
                    h59Var.u6 = 0.6f;
                    h59Var.v6 = pm.M(4.0f);
                } else {
                    float currentAnimationTimeMillis2 = !h59Var.n6 ? 0.0f : AnimationUtils.currentAnimationTimeMillis() - h59Var.l6;
                    h59Var.t6 = currentAnimationTimeMillis2;
                    if (currentAnimationTimeMillis2 > 470.0f) {
                        h59Var.t6 = -1.0f;
                        if (z) {
                            h59Var.t6 = -1.0f;
                        }
                        i7 = 0;
                        while (true) {
                            fArr = h59Var.w6;
                            if (i7 < size) {
                                break;
                            }
                            float f60 = i7 % f0;
                            float M13 = (width4 * f60) + rectF2.left + pm.M(4.0f);
                            float f61 = ((i7 / f0) * width3) + f59;
                            float f62 = h59Var.n1;
                            if (f61 - f62 <= f10) {
                                float f63 = f61 + width3;
                                if (f63 - f62 >= f8) {
                                    h59Var.y6 = 1.0f;
                                    if (h59Var.t6 < 0.0f) {
                                        f11 = M13;
                                        f12 = 1.0f;
                                    } else {
                                        if (h59Var.o6) {
                                            float l6 = Utilities.l((h59Var.t6 - ((f60 * 3.0f) + (Math.max(0, r3 - h59Var.p6) * h59Var.s6))) / 90.0f);
                                            f11 = M13;
                                            f12 = 1.0f;
                                            h59Var.y6 = pm.V1(1.0f, h59Var.u6, l6 * l6);
                                            if (l6 >= 0.7f) {
                                                f14 = of4.z(l6, 0.7f, 0.3f, 1.0f);
                                            }
                                        } else {
                                            f11 = M13;
                                            float l7 = Utilities.l((h59Var.t6 - ((f60 * 4.0f) + (Math.max(0, h59Var.q6 - r3) * h59Var.s6))) / 220.0f);
                                            float f64 = h59Var.u6;
                                            if (h59Var.z6) {
                                                f13 = S(l7, f50);
                                                f12 = 1.0f;
                                            } else {
                                                f12 = 1.0f;
                                                float f65 = 1.0f - l7;
                                                f13 = vp1.f(f65, f65, f65, 1.0f);
                                            }
                                            h59Var.y6 = pm.V1(f64, f12, f13);
                                            float l8 = f12 - Utilities.l(l7 / f);
                                            f14 = f12 - (l8 * l8);
                                        }
                                        z2 = f14 >= f12 || h59Var.y6 != f12;
                                        if (z2) {
                                            canvas2.save();
                                            float f66 = f12;
                                            float f67 = f14;
                                            canvas2.translate(0.0f, Utilities.l((f66 - h59Var.y6) / (f66 - h59Var.u6)) * h59Var.v6);
                                            float f68 = h59Var.y6;
                                            canvas2.scale(f68, f68, (width4 / 2.0f) + f11, (width3 / 2.0f) + f61);
                                            if (f14 < f12) {
                                                float f69 = f11 + width4;
                                                int i32 = h59Var.r6;
                                                if (i32 < 64) {
                                                    h59Var.r6 = i32 + 1;
                                                    int i33 = i32 * 5;
                                                    fArr[i33] = f11;
                                                    fArr[i33 + 1] = f61;
                                                    fArr[i33 + 2] = f69;
                                                    fArr[i33 + 3] = f63;
                                                    fArr[i33 + 4] = f67;
                                                }
                                            }
                                        }
                                        if (z5) {
                                            f15 = 1.0f;
                                            f16 = 1.0f;
                                        } else {
                                            f15 = 1.0f;
                                            float l9 = 1.0f - Utilities.l(((f9 * 420.0f) - (Math.max(0.0f, Math.min(10.0f, ((f61 - h59Var.n1) - f8) / width3)) * 12.0f)) / 300.0f);
                                            f16 = ((1.0f - ((l9 * l9) * l9)) * 0.18f) + 0.82f;
                                        }
                                        if (f16 != f15) {
                                            canvas2.save();
                                            canvas2.scale(f16, f16, (width4 / 2.0f) + f11, (width3 / 2.0f) + f61);
                                        }
                                        ArrayList arrayList4 = arrayList;
                                        byte b = h59Var.J.a;
                                        arrayList = arrayList4;
                                        h59 h59Var3 = h59Var;
                                        f50 = 1.2f;
                                        h59Var3.I(canvas, i7, (nxc) arrayList4.get(i7), f11 + pm.M(4.0f), f61 + pm.M(4.0f), width4 - pm.M(8.0f), width3 - pm.M(8.0f));
                                        h59Var = h59Var3;
                                        if (f16 != f15) {
                                            canvas.restore();
                                        }
                                        if (!z2) {
                                            canvas.restore();
                                        }
                                    }
                                    f14 = f12;
                                    if (f14 >= f12) {
                                    }
                                    if (z2) {
                                    }
                                    if (z5) {
                                    }
                                    if (f16 != f15) {
                                    }
                                    ArrayList arrayList42 = arrayList;
                                    byte b2 = h59Var.J.a;
                                    arrayList = arrayList42;
                                    h59 h59Var32 = h59Var;
                                    f50 = 1.2f;
                                    h59Var32.I(canvas, i7, (nxc) arrayList42.get(i7), f11 + pm.M(4.0f), f61 + pm.M(4.0f), width4 - pm.M(8.0f), width3 - pm.M(8.0f));
                                    h59Var = h59Var32;
                                    if (f16 != f15) {
                                    }
                                    if (!z2) {
                                    }
                                }
                            }
                            i7++;
                            canvas2 = canvas;
                        }
                        for (i8 = 0; i8 < h59Var.r6; i8++) {
                            int i34 = i8 * 5;
                            int i35 = (int) (fArr[i34 + 4] * 255.0f);
                            Paint paint3 = h59Var.x6;
                            paint3.setAlpha(i35);
                            canvas.drawRect(fArr[i34], fArr[i34 + 1], fArr[i34 + 2], fArr[i34 + 3], paint3);
                        }
                        h59Var.r6 = 0;
                        if (z5) {
                            canvas.restore();
                        }
                        canvas.restore();
                        if (i6 != 0) {
                            float M14 = pm.M(12.0f);
                            Matrix matrix3 = h59Var.L7;
                            matrix3.setScale(1.0f, M14);
                            RectF rectF10 = rectF3;
                            matrix3.postTranslate(0.0f, rectF10.top);
                            LinearGradient linearGradient4 = h59Var.J7;
                            linearGradient4.setLocalMatrix(matrix3);
                            float f70 = rectF10.left;
                            float f71 = rectF10.top;
                            canvas.drawRect(f70, f71, rectF10.right, f71 + M14, h59Var.K7);
                            matrix3.setScale(1.0f, -M14);
                            matrix3.postTranslate(0.0f, rectF10.bottom);
                            linearGradient4.setLocalMatrix(matrix3);
                            float f72 = rectF10.left;
                            float f73 = rectF10.bottom;
                            canvas.drawRect(f72, f73 - M14, rectF10.right, f73, h59Var.K7);
                            canvas.restore();
                        }
                        canvas.restore();
                        if (i5 != 0) {
                            canvas.restore();
                            return;
                        }
                        return;
                    }
                    h59Var.s6 = Math.min(45.0f, (250.0f - (f58 * 4.0f)) / Math.max(1, i31));
                    h59Var.u6 = 0.7f;
                    h59Var.v6 = pm.M(7.0f);
                }
                h59Var.invalidate();
                if (z) {
                }
                i7 = 0;
                while (true) {
                    fArr = h59Var.w6;
                    if (i7 < size) {
                    }
                    i7++;
                    canvas2 = canvas;
                }
                while (i8 < h59Var.r6) {
                }
                h59Var.r6 = 0;
                if (z5) {
                }
                canvas.restore();
                if (i6 != 0) {
                }
                canvas.restore();
                if (i5 != 0) {
                }
            }
        }
        rectF3 = rectF5;
        canvas.restore();
        if (i6 != 0) {
        }
        canvas.restore();
        if (i5 != 0) {
        }
    }

    public final int N0() {
        f59 f59Var = this.n;
        if (f59Var == null) {
            return -16777216;
        }
        if (this.s >= 1.0f || this.r == null) {
            return f59Var.e;
        }
        float l = (l() / 2.0f) + m();
        float l2 = Utilities.l(((((((float) Math.hypot(Math.max(this.x, getWidth() - this.x), Math.max(this.y, getHeight() - this.y))) + pm.M(60.0f)) * x1(this.s)) - ((float) Math.hypot((getWidth() / 2.0f) - this.x, l - this.y))) + pm.M(80.0f)) / pm.M(160.0f));
        int i = this.r.e;
        int i2 = this.n.e;
        float B = loa.B(l2, 2.0f, 3.0f, l2 * l2);
        double[] dArr = this.A3;
        en2.k(i, dArr);
        double[] dArr2 = this.B3;
        en2.k(i2, dArr2);
        double d = B;
        double[] dArr3 = this.C3;
        if (dArr3.length != 3) {
            qf6.j("outResult must have a length of 3.");
            return 0;
        }
        double d2 = 1.0d - d;
        double d3 = (dArr2[0] * d) + (dArr[0] * d2);
        dArr3[0] = d3;
        double d4 = (dArr2[1] * d) + (dArr[1] * d2);
        dArr3[1] = d4;
        double d5 = (dArr2[2] * d) + (dArr[2] * d2);
        dArr3[2] = d5;
        return en2.b(d3, d4, d5);
    }

    public final void O(float f, float f2, float f3, int i, Canvas canvas, boolean z) {
        PorterDuffColorFilter m1 = m1(i);
        i59 i59Var = this.Y1;
        i59Var.setColorFilter(m1);
        i59Var.setAlpha(ws7.d4);
        float f4 = f3 / 2.0f;
        float f5 = f2 - f4;
        float f6 = f + f3;
        float f7 = f2 + f4;
        i59Var.setBounds((int) f, (int) f5, (int) f6, (int) f7);
        if (!z) {
            i59Var.draw(canvas);
            return;
        }
        float f8 = f3 * 0.095f;
        float f9 = (0.28f * f3) + f;
        float f10 = f2 - (0.21f * f3);
        float f11 = (0.74f * f3) + f;
        float f12 = (0.25f * f3) + f2;
        RectF rectF = this.e6;
        rectF.set(f - pm.M(2.0f), f5 - pm.M(2.0f), f6 + pm.M(2.0f), f7 + pm.M(2.0f));
        canvas.saveLayer(rectF, null);
        i59Var.draw(canvas);
        Paint paint = this.d2;
        paint.setStrokeWidth((0.065f * f3 * 2.0f) + f8);
        canvas.drawLine(f9, f10, f11, f12, paint);
        canvas.restore();
        Paint paint2 = this.E1;
        paint2.setColor(i);
        paint2.setStrokeWidth(f8);
        paint2.setStrokeCap(Paint.Cap.ROUND);
        canvas.drawLine(f9, f10, f11, f12, paint2);
        paint2.setStrokeCap(Paint.Cap.BUTT);
    }

    public final void O0() {
        this.c2.y(false);
        Bitmap bitmap = this.b3;
        if (bitmap != null) {
            bitmap.recycle();
            this.b3 = null;
        }
        a79 a79Var = this.j9;
        if (a79Var != null) {
            a79Var.y(false);
            this.j9 = null;
        }
        a79 a79Var2 = this.u8;
        if (a79Var2 != null) {
            a79Var2.y(false);
            this.u8 = null;
        }
        en enVar = this.t8;
        if (enVar != null) {
            enVar.o(this);
            this.t8 = null;
            this.v8 = 0L;
        }
        P0(this.J);
        P0(this.K);
        removeCallbacks(this.y9);
        c0b c0bVar = this.n2;
        if (c0bVar != null) {
            c0bVar.f();
        }
        VelocityTracker velocityTracker = this.o0;
        if (velocityTracker != null) {
            velocityTracker.recycle();
            this.o0 = null;
        }
        VelocityTracker velocityTracker2 = this.v9;
        if (velocityTracker2 != null) {
            velocityTracker2.recycle();
            this.v9 = null;
        }
        HashMap hashMap = this.S7;
        Iterator it = hashMap.values().iterator();
        while (it.hasNext()) {
            ((en) it.next()).o(this);
        }
        for (Drawable drawable : this.N.values()) {
            if (drawable instanceof en) {
                ((en) drawable).o(this);
            }
        }
        hashMap.clear();
        HashMap hashMap2 = this.T7;
        Iterator it2 = hashMap2.values().iterator();
        while (it2.hasNext()) {
            cn cnVar = ((g59) it2.next()).a;
            if (cnVar != null) {
                cnVar.b();
            }
        }
        hashMap2.clear();
    }

    public final void P(float f, float f2, float f3, float f4, Canvas canvas) {
        if (this.t1 == null || f4 <= 0.004f) {
            return;
        }
        float M = pm.M(15.0f);
        TextPaint textPaint = this.D2;
        textPaint.setTextSize(M);
        textPaint.setColor(-1);
        textPaint.setAlpha((int) (f4 * 255.0f));
        canvas.drawText(this.t1, ((f + f3) - pm.M(16.0f)) - textPaint.measureText(this.t1), f2 + pm.M(5.0f), textPaint);
        textPaint.setAlpha(ws7.d4);
    }

    public final void P0(e59 e59Var) {
        if (e59Var != null) {
            en enVar = e59Var.c;
            if (enVar != null) {
                enVar.o(this);
            }
            en enVar2 = e59Var.d;
            if (enVar2 != null && !this.S7.containsValue(enVar2)) {
                e59Var.d.o(this);
            }
            e59Var.G = true;
            f49 f49Var = e59Var.F;
            if (f49Var != null) {
                f49Var.e = true;
                ws7.f(f49Var.a).n(f49Var, ws7.a2);
                e59Var.F = null;
            }
        }
    }

    public final void Q(float f, float f2, float f3, Canvas canvas, boolean z) {
        Canvas canvas2;
        Canvas canvas3;
        float f4;
        float f5;
        if (this.f9 != 0) {
            if (z) {
                float M = f2 - pm.M(10.0f);
                Paint.Style style = Paint.Style.STROKE;
                Paint paint = this.a9;
                paint.setStyle(style);
                paint.setStrokeCap(Paint.Cap.ROUND);
                paint.setStrokeWidth(pm.M(2.0f));
                paint.setColor(-1);
                paint.setAlpha(ws7.d4);
                float M2 = ((f + pm.M(26.0f)) - pm.M(10.0f)) + pm.M(10.0f);
                float M3 = M + pm.M(11.0f);
                float M4 = pm.M(7.25f);
                float f6 = 1.0f;
                if (f3 >= 0.0f) {
                    float l = 1.0f - Utilities.l(f3 / 0.42f);
                    float f7 = vp1.f(l, l, l, 1.0f);
                    if (f3 < 0.6f) {
                        float f8 = 1.0f - (f3 / 0.6f);
                        f5 = (1.0f - ((f8 * f8) * f8)) * 364.0f;
                    } else {
                        float l2 = Utilities.l((f3 - 0.6f) / 0.12f);
                        f5 = 364.0f - ((3.0f - (l2 * 2.0f)) * ((4.0f * l2) * l2));
                    }
                    f4 = f5;
                    f6 = f7;
                } else {
                    f4 = 0.0f;
                }
                float f9 = M3 - M4;
                RectF rectF = this.b9;
                rectF.set(M2 - M4, f9, M2 + M4, M4 + M3);
                canvas.drawArc(rectF, -82.0f, f6 * 344.0f, false, paint);
                canvas.drawLine(M2, f9, M2, M + pm.M(2.2f), paint);
                double radians = Math.toRadians(f4 - 90.0f);
                canvas3 = canvas;
                canvas3.drawLine(M2, M3, vp1.e(3.8f, (float) Math.cos(radians), M2), vp1.e(3.8f, (float) Math.sin(radians), M3), paint);
                paint.setStyle(Paint.Style.FILL);
                canvas3.drawCircle(M2, M3, pm.O(1.2f), paint);
            } else {
                canvas3 = canvas;
                if (n()) {
                    a79 o1 = o1();
                    int M5 = pm.M(28.0f);
                    float f10 = M5 / 2.0f;
                    int i = (int) (f2 - f10);
                    o1.setBounds((int) ((f + pm.M(26.0f)) - f10), i, ((int) ((f + pm.M(26.0f)) - f10)) + M5, M5 + i);
                    o1.draw(canvas3);
                } else {
                    int i2 = this.f9;
                    if (i2 == R.drawable.msg_download) {
                        a79 p1 = p1();
                        int M6 = pm.M(28.0f);
                        float f11 = M6 / 2.0f;
                        int i3 = (int) (f2 - f11);
                        p1.setBounds((int) ((f + pm.M(26.0f)) - f11), i3, ((int) ((f + pm.M(26.0f)) - f11)) + M6, M6 + i3);
                        p1.draw(canvas3);
                    } else {
                        o0(canvas3, i2 == R.drawable.msg_retry ? this.W1 : i2 == R.drawable.msg_copy ? this.O1 : this.X1, f + pm.M(26.0f), f2, pm.M(20.0f), 1.0f);
                        canvas2 = canvas3;
                    }
                }
            }
            canvas2 = canvas3;
        } else {
            canvas2 = canvas;
            a79 q1 = q1();
            int M7 = pm.M(27.0f);
            float f12 = M7 / 2.0f;
            int i4 = (int) (f2 - f12);
            q1.setBounds((int) ((f + pm.M(26.0f)) - f12), i4, ((int) ((f + pm.M(26.0f)) - f12)) + M7, M7 + i4);
            q1.draw(canvas2);
        }
        TextPaint textPaint = this.G1;
        textPaint.setColor(-1);
        float f13 = this.w1;
        if (f13 <= 0.0f) {
            f13 = pm.M(15.0f);
        }
        textPaint.setTextSize(f13);
        String str = this.d9;
        float M8 = f + pm.M(48.0f);
        float M10 = f2 + pm.M(5.0f);
        if (this.F2 != null && str.equals(this.G2)) {
            StaticLayout staticLayout = this.F2;
            canvas2.save();
            loa.r(staticLayout.getLineBaseline(staticLayout.getLineCount() - 1) + staticLayout.getLineBaseline(0), 2.0f, M10, M8, canvas2);
            staticLayout.draw(canvas2);
            canvas2.restore();
            return;
        }
        int indexOf = str.indexOf(10);
        if (indexOf >= 0) {
            canvas.drawText(str, 0, indexOf, M8, M10 - pm.M(9.0f), (Paint) textPaint);
            canvas.drawText(str, indexOf + 1, str.length(), M8, M10 + pm.M(9.0f), (Paint) textPaint);
            return;
        }
        Canvas canvas4 = canvas2;
        if (!s0(str)) {
            canvas4.drawText(str, M8, M10, textPaint);
            return;
        }
        float textSize = textPaint.getTextSize();
        TextPaint textPaint2 = this.D2;
        textPaint2.setTextSize(textSize);
        textPaint2.setColor(textPaint.getColor());
        canvas4.drawText(this.A2, M8, M10, textPaint);
        float measureText = textPaint.measureText(this.A2) + M8;
        canvas4.drawText(this.B2, measureText, M10, textPaint2);
        canvas4.drawText(this.C2, textPaint2.measureText(this.B2) + measureText, M10, textPaint);
    }

    public final void Q0() {
        int i = this.A9;
        if (i >= 0) {
            long currentAnimationTimeMillis = AnimationUtils.currentAnimationTimeMillis();
            this.H9[i] = X0(i, currentAnimationTimeMillis);
            this.G9[i] = currentAnimationTimeMillis;
            invalidate();
        }
        this.A9 = -1;
    }

    /* JADX WARN: Code restructure failed: missing block: B:187:0x04dc, code lost:
    
        if (r1.e0 < (r1.e[0] - 1)) goto L236;
     */
    /* JADX WARN: Removed duplicated region for block: B:156:0x04f9  */
    /* JADX WARN: Removed duplicated region for block: B:165:0x055b  */
    /* JADX WARN: Removed duplicated region for block: B:198:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:199:0x0342  */
    /* JADX WARN: Removed duplicated region for block: B:200:0x032e  */
    /* JADX WARN: Removed duplicated region for block: B:204:0x030d  */
    /* JADX WARN: Removed duplicated region for block: B:205:0x02fe  */
    /* JADX WARN: Removed duplicated region for block: B:206:0x02f2  */
    /* JADX WARN: Removed duplicated region for block: B:207:0x02d5  */
    /* JADX WARN: Removed duplicated region for block: B:214:0x02b8  */
    /* JADX WARN: Removed duplicated region for block: B:218:0x0273  */
    /* JADX WARN: Removed duplicated region for block: B:69:0x0252  */
    /* JADX WARN: Removed duplicated region for block: B:72:0x0260  */
    /* JADX WARN: Removed duplicated region for block: B:79:0x0293  */
    /* JADX WARN: Removed duplicated region for block: B:83:0x02d2  */
    /* JADX WARN: Removed duplicated region for block: B:86:0x02f0  */
    /* JADX WARN: Removed duplicated region for block: B:88:0x02f5  */
    /* JADX WARN: Removed duplicated region for block: B:91:0x0307  */
    /* JADX WARN: Removed duplicated region for block: B:94:0x0327  */
    /* JADX WARN: Removed duplicated region for block: B:96:0x033d  */
    /* JADX WARN: Removed duplicated region for block: B:99:0x0348  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void R(Canvas canvas, int i, long j) {
        float f;
        float f2;
        float f3;
        TextPaint textPaint;
        float f4;
        StaticLayout staticLayout;
        StaticLayout staticLayout2;
        float r1;
        float f5;
        float f6;
        float M;
        boolean z;
        float f7;
        float f8;
        float f9;
        float f10;
        float max;
        float f11;
        float f12;
        float height;
        int M2;
        float f1;
        float f13;
        float f14;
        float f15;
        boolean z2;
        boolean z3;
        boolean z4;
        a79 a79Var;
        String sb;
        float M3;
        a79 a79Var2;
        int i2;
        String str;
        boolean z5 = this.p9 || (this.q1 != null && j < this.y1);
        long currentAnimationTimeMillis = AnimationUtils.currentAnimationTimeMillis();
        if (!this.p9 && z5 && this.W8 && (str = this.d9) != null && !str.equals(this.q1)) {
            this.W8 = false;
            this.V8 = currentAnimationTimeMillis;
        }
        boolean z6 = this.W8;
        if (z5) {
            if (!z6 && (this.d9 == null || currentAnimationTimeMillis - this.V8 >= 360)) {
                this.W8 = true;
                this.V8 = currentAnimationTimeMillis;
                this.d9 = this.q1;
                int i3 = this.r1;
                this.f9 = i3;
                this.t1 = this.s1;
                this.e9 = false;
                this.g9 = currentAnimationTimeMillis;
                if (i3 == 0) {
                    a79 q1 = q1();
                    q1.J(0, false, false);
                    q1.start();
                } else if (n()) {
                    a79 o1 = o1();
                    o1.J(0, false, false);
                    o1.start();
                } else if (this.f9 == R.drawable.msg_download) {
                    a79 p1 = p1();
                    p1.J(0, false, false);
                    p1.start();
                }
            }
        } else if (z6) {
            this.W8 = false;
            this.V8 = currentAnimationTimeMillis;
        }
        String str2 = this.d9;
        if (str2 == null) {
            return;
        }
        float f16 = (currentAnimationTimeMillis - this.V8) / 1000.0f;
        int i4 = 12;
        if (this.W8) {
            boolean z7 = str2.indexOf(10) >= 0 || r1(this.d9) + ((float) pm.M(66.0f)) >= ((float) (i - pm.M(32.0f)));
            if (f16 >= 0.5f) {
                f2 = 1.0f;
                f = 1.0f;
            } else {
                f = 1.0f;
                f2 = (float) g1(f16, z7 ? 0.75d : 0.6d, 0.42d);
            }
        } else {
            f = 1.0f;
            if (this.e9) {
                if (f16 >= 0.14f) {
                    this.d9 = null;
                    this.e9 = false;
                    return;
                }
                f2 = -1.0f;
            } else {
                if (f16 >= 0.36f) {
                    this.d9 = null;
                    return;
                }
                float f17 = f16 / 0.36f;
                float f18 = f17;
                int i5 = 0;
                float f19 = 0.0f;
                float f20 = 1.0f;
                while (i5 < 12) {
                    float f21 = (f19 + f20) / 2.0f;
                    float f22 = 1.0f - f21;
                    float f23 = f22 * 3.0f;
                    if (c50.y(f21, f21, f21, (f23 * f21 * f21 * 0.9f) + loa.C(f23, f22, f21, 0.5f)) < f17) {
                        f19 = f21;
                    } else {
                        f20 = f21;
                    }
                    i5++;
                    f18 = f21;
                }
                f2 = 1.0f - (((f18 * f18) * f18) + (((((1.0f - f18) * 3.0f) * f18) * f18) * 0.5f));
            }
        }
        if (this.W8 || f2 > 0.0f) {
            invalidate();
        }
        if (this.t1 != null) {
            float M4 = pm.M(15.0f);
            TextPaint textPaint2 = this.D2;
            textPaint2.setTextSize(M4);
            f3 = textPaint2.measureText(this.t1) + pm.M(16.0f);
        } else {
            f3 = 0.0f;
        }
        String str3 = this.d9;
        int indexOf = str3.indexOf(10);
        TextPaint textPaint3 = this.G1;
        if (indexOf >= 0 || s0(str3)) {
            textPaint = textPaint3;
            f4 = 0.5f;
        } else {
            textPaint3.setTextSize(pm.M(15.0f));
            int M5 = (int) (((i - pm.M(32.0f)) - pm.M(66.0f)) - f3);
            if (M5 > 0) {
                f4 = 0.5f;
                if (textPaint3.measureText(str3) * 0.8f > M5) {
                    if (this.E2 != null && this.H2 == M5 && str3.equals(this.G2)) {
                        textPaint = textPaint3;
                    } else {
                        int i6 = 14;
                        while (true) {
                            if (i6 < i4) {
                                int i7 = M5;
                                textPaint = textPaint3;
                                i2 = i7;
                                break;
                            }
                            textPaint3.setTextSize(pm.M(i6));
                            TextPaint textPaint4 = textPaint3;
                            int i8 = M5;
                            StaticLayout staticLayout3 = new StaticLayout(str3, textPaint4, i8, Layout.Alignment.ALIGN_NORMAL, 1.0f, pm.M((i6 * 18) / 14.0f) - textPaint3.getFontSpacing(), false);
                            textPaint = textPaint4;
                            i2 = i8;
                            this.E2 = staticLayout3;
                            this.I2 = textPaint.getTextSize();
                            if (this.E2.getLineCount() <= 2) {
                                break;
                            }
                            i6--;
                            M5 = i2;
                            textPaint3 = textPaint;
                            i4 = 12;
                        }
                        this.G2 = str3;
                        this.H2 = i2;
                    }
                    staticLayout = this.E2;
                    this.F2 = staticLayout;
                    boolean z8 = this.d9.indexOf(10) < 0 || this.F2 != null;
                    float f24 = z8 ? 14.0f : 15.0f;
                    textPaint.setTextSize(pm.M(f24));
                    staticLayout2 = this.F2;
                    if (staticLayout2 == null) {
                        r1 = 0.0f;
                        for (int i9 = 0; i9 < staticLayout2.getLineCount(); i9++) {
                            r1 = Math.max(r1, staticLayout2.getLineWidth(i9));
                        }
                    } else {
                        r1 = r1(this.d9);
                    }
                    float min = Math.min(i - pm.M(32.0f), pm.M(66.0f) + r1 + f3);
                    if (this.F2 == null) {
                        f6 = 20.0f;
                        f5 = 0.0f;
                        M = Math.max(pm.M(56.0f), (((this.I2 * 18.0f) / 14.0f) * this.F2.getLineCount()) + pm.M(20.0f));
                    } else {
                        f5 = 0.0f;
                        f6 = 20.0f;
                        M = pm.M(z8 ? 56.0f : 44.0f);
                    }
                    float f25 = M;
                    float M6 = (min - pm.M(66.0f)) - f3;
                    this.w1 = this.F2 == null ? this.I2 : textPaint.getTextSize() * ((r1 <= M6 || r1 <= f5) ? f : Math.max(0.8f, M6 / r1));
                    z = f2 >= f5;
                    if (z) {
                        f7 = f5;
                        f8 = f7;
                    } else {
                        f7 = Utilities.l(f16 / 0.14f);
                        f8 = f5;
                    }
                    float max2 = Math.max(f2, f8);
                    if (z) {
                        f9 = f;
                        f10 = 0.8f;
                        max = (Math.max(f8, max2 - f9) + Math.min(f9, max2 / 0.55f)) * f25;
                    } else {
                        f10 = 0.8f;
                        max = f25;
                        f9 = f;
                    }
                    if (z) {
                        float f26 = min - max;
                        if (max2 <= f9) {
                            max2 = f1(0.15f, f9, max2);
                        }
                        f11 = (f26 * max2) + max;
                    } else {
                        f11 = pm.V1(min, f25, f7 * f7);
                    }
                    float f27 = !z ? vp1.f(f7, f7, f7, f9) : 1.0f;
                    if (max < f4) {
                        float f28 = i / 2.0f;
                        if (this.j1 > 0.001f) {
                            f12 = 0.15f;
                            height = a1() - (Utilities.l(this.j1) * b1());
                            M2 = pm.M(12.0f);
                        } else {
                            f12 = 0.15f;
                            height = ((getHeight() - this.E3) - pm.M(40.0f)) - pm.M(f6);
                            M2 = pm.M(14.0f);
                        }
                        float f29 = this.p9 ? this.o9 : (height - M2) - (f25 / 2.0f);
                        float f30 = f11 / 2.0f;
                        float f31 = max / 2.0f;
                        boolean z9 = z;
                        RectF rectF = this.U8;
                        rectF.set(f28 - f30, f29 - f31, f28 + f30, f29 + f31);
                        float min2 = Math.min(f31, pm.M(24.0f));
                        this.I1.rewind();
                        this.I1.addRoundRect(rectF, min2, min2, Path.Direction.CW);
                        this.c9 = 352321535;
                        this.J6 = true;
                        J(canvas, rectF, min2, f27);
                        this.c9 = 0;
                        this.J6 = false;
                        if (z9) {
                            f1 = 1.0f - Utilities.l(f16 / 0.05f);
                            f13 = 1.0f;
                        } else {
                            float f110 = f1(0.2f, 0.95f, f2);
                            f1 = f1(0.08f, f4, f2);
                            f13 = f110;
                        }
                        if (f1 <= 0.004f) {
                            return;
                        }
                        if (this.W8) {
                            f15 = (currentAnimationTimeMillis - this.g9) / 1000.0f;
                            f14 = Utilities.l((f16 - f12) / 0.23f);
                        } else {
                            f14 = 1.0f;
                            f15 = -1.0f;
                        }
                        float B = loa.B(f14, 2.0f, 3.0f, f1 * f14 * f14);
                        if (this.W8 && f14 < 1.0f) {
                            invalidate();
                        }
                        int i10 = this.f9;
                        boolean z10 = i10 == R.drawable.msg_recent || (i10 == R.drawable.msg_retry && s0(this.d9));
                        float A = this.W8 ? of4.A(1.0f, f13, 0.35f, 1.0f) : zo6.z(f11, min, 1.0f, 0.05f);
                        canvas.save();
                        canvas.clipPath(this.I1);
                        canvas.scale(A, A, f28, f29);
                        if (i() && ((this.b5 || this.e2) && canvas.isHardwareAccelerated())) {
                            if (this.k9 == null) {
                                this.k9 = yu1.d("toastContent");
                            }
                            if ((this.f9 != 0 || (a79Var2 = this.h9) == null || a79Var2.e0 >= a79Var2.e[0] - 1) && (!n() || (a79Var = this.i9) == null || a79Var.e0 >= a79Var.e[0] - 1)) {
                                a79 a79Var3 = this.j9;
                                if (a79Var3 == null || this.f9 != R.drawable.msg_download) {
                                    z2 = false;
                                    z3 = true;
                                } else {
                                    z2 = false;
                                    z3 = true;
                                }
                                z4 = z2;
                                if ((z10 || f15 < 0.0f || f15 >= f10) && !z4) {
                                    z3 = z2;
                                }
                                if (z4) {
                                    invalidate();
                                }
                                StringBuilder sb2 = new StringBuilder();
                                sb2.append(this.d9);
                                sb2.append(this.f9);
                                int i11 = (int) min;
                                sb2.append(i11);
                                sb2.append((int) this.w1);
                                sb = sb2.toString();
                                if (!z3 || !sb.equals(this.m9) || !rz.p(this.k9)) {
                                    this.m9 = sb;
                                    Q(0.0f, f25 / 2.0f, f15, rz.c(i11, (int) f25, this.k9), z10);
                                    rz.m(this.k9);
                                }
                                M3 = (1.0f - f13) * pm.M(5.0f);
                                if (Math.abs(M3 - this.l9) > 0.25f) {
                                    this.l9 = M3;
                                    Object obj = this.k9;
                                    if (M3 <= 0.3f) {
                                        M3 = 0.0f;
                                    }
                                    Shader.TileMode tileMode = Shader.TileMode.CLAMP;
                                    rz.x(obj, M3);
                                }
                                rz.u(this.k9, f1);
                                float f32 = f25 / 2.0f;
                                canvas.translate(f28 - (min / 2.0f), f29 - f32);
                                rz.j(canvas, this.k9);
                                P(0.0f, f32, min, B, canvas);
                            } else {
                                z2 = false;
                                z3 = true;
                            }
                            z4 = z3;
                            if (z10) {
                            }
                            z3 = z2;
                            if (z4) {
                            }
                            StringBuilder sb22 = new StringBuilder();
                            sb22.append(this.d9);
                            sb22.append(this.f9);
                            int i112 = (int) min;
                            sb22.append(i112);
                            sb22.append((int) this.w1);
                            sb = sb22.toString();
                            if (!z3) {
                            }
                            this.m9 = sb;
                            Q(0.0f, f25 / 2.0f, f15, rz.c(i112, (int) f25, this.k9), z10);
                            rz.m(this.k9);
                            M3 = (1.0f - f13) * pm.M(5.0f);
                            if (Math.abs(M3 - this.l9) > 0.25f) {
                            }
                            rz.u(this.k9, f1);
                            float f322 = f25 / 2.0f;
                            canvas.translate(f28 - (min / 2.0f), f29 - f322);
                            rz.j(canvas, this.k9);
                            P(0.0f, f322, min, B, canvas);
                        } else {
                            canvas.saveLayerAlpha(rectF, (int) (f1 * 255.0f));
                            float f33 = f28 - (min / 2.0f);
                            Q(f33, f29, f15, canvas, z10);
                            canvas.restore();
                            P(f33, f29, min, B, canvas);
                        }
                        canvas.restore();
                        return;
                    }
                    return;
                }
            } else {
                f4 = 0.5f;
            }
            textPaint = textPaint3;
        }
        staticLayout = null;
        this.F2 = staticLayout;
        if (this.d9.indexOf(10) < 0) {
        }
        if (z8) {
        }
        textPaint.setTextSize(pm.M(f24));
        staticLayout2 = this.F2;
        if (staticLayout2 == null) {
        }
        float min3 = Math.min(i - pm.M(32.0f), pm.M(66.0f) + r1 + f3);
        if (this.F2 == null) {
        }
        float f252 = M;
        float M62 = (min3 - pm.M(66.0f)) - f3;
        if (this.F2 == null) {
        }
        this.w1 = this.F2 == null ? this.I2 : textPaint.getTextSize() * ((r1 <= M62 || r1 <= f5) ? f : Math.max(0.8f, M62 / r1));
        if (f2 >= f5) {
        }
        if (z) {
        }
        float max22 = Math.max(f2, f8);
        if (z) {
        }
        if (z) {
        }
        if (!z) {
        }
        if (max < f4) {
        }
    }

    public final void R0() {
        float f = this.i0;
        if (f == 0.0f && this.j0 == 0.0f) {
            return;
        }
        this.m0 = f;
        this.n0 = this.j0;
        this.d0 = AnimationUtils.currentAnimationTimeMillis();
        this.b0 = true;
    }

    public final void S0() {
        int i = this.e8;
        if (i < 0 || this.g8 >= this.f8) {
            return;
        }
        this.h8 = j1(i);
        this.g8 = AnimationUtils.currentAnimationTimeMillis();
        invalidate();
    }

    public final float T(float f) {
        if (this.Z4 >= 1.0f) {
            return 1.0f;
        }
        return pm.V1(this.c5 ? 0.85f : 0.92f, 1.0f, f);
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
            float f = this.j1;
            this.j1 = 0.0f;
            int min = Math.min(height, (int) (width * 1.92f));
            int max = (int) Math.max(0.0f, Math.min(height - min, ((l() / 2.0f) + m()) - (min / 2.0f)));
            try {
                Bitmap.Config config = Bitmap.Config.ARGB_8888;
                Bitmap createBitmap = Bitmap.createBitmap(width, min, config);
                if (this.b3 == null) {
                    a79 a79Var = this.c2;
                    if (a79Var.b > 0) {
                        try {
                            rLottieNative = RLottieNative.b(pm.z2(null, R.raw.plane_logo_plain), null, null, null);
                            if (rLottieNative != null) {
                                try {
                                    Bitmap createBitmap2 = Bitmap.createBitmap(a79Var.b, a79Var.c, config);
                                    rLottieNative.c(Math.min(33, rLottieNative.a[0] - 1), createBitmap2, true);
                                    this.b3 = createBitmap2;
                                } catch (Throwable th) {
                                    th = th;
                                    try {
                                        qe4.g(th, true);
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
                this.d3 = true;
                A(canvas, width);
                this.d3 = false;
                canvas.setBitmap(null);
                this.j1 = f;
                return createBitmap;
            } catch (OutOfMemoryError unused) {
                this.j1 = f;
            }
        }
        return null;
    }

    public final Drawable U(String str) {
        HashMap hashMap = this.N;
        Drawable drawable = (Drawable) hashMap.get(str);
        if (drawable == null) {
            drawable = wx3.g(str);
            if (drawable == null) {
                drawable = wx3.g(str.replace("️", ""));
            }
            if (drawable != null) {
                hashMap.put(str, drawable);
            }
        }
        return drawable;
    }

    public final void U0(String str) {
        if (this.z0) {
            this.y2 = this.P0.c() + pm.M(2.0f) + pm.M(12.0f) + pm.M(8.0f) + pm.M(11.0f);
            this.z0 = false;
            this.E0 = false;
            this.x2 = this.F0 * this.K0 > 0.001f;
            this.v2 = AnimationUtils.currentAnimationTimeMillis();
            this.G0 = this.F0;
            this.H0 = 0.0f;
            this.I0 = System.currentTimeMillis();
            q39 q39Var = this.x0;
            if (q39Var != null) {
                i1(q39Var);
            }
            t1(true);
            if (str != null) {
                d1(0, str, null);
            }
            i0();
            this.e = null;
            this.y0 = null;
            ej4 ej4Var = this.c;
            if (ej4Var != null) {
                ej4Var.W1(0);
            }
        }
    }

    public final Bitmap V(en enVar) {
        Bitmap m;
        vm vmVar = enVar.k;
        if (vmVar != null) {
            a79 x = vmVar.x();
            if (x != null) {
                if (!this.d3) {
                    x.R(0L);
                }
                if (x.q()) {
                    if (x.U != null) {
                        return x.U;
                    }
                    if (x.V != null) {
                        return x.V;
                    }
                    return null;
                }
            } else {
                tn l = vmVar.l();
                if (l != null) {
                    if (!this.d3) {
                        l.D(System.currentTimeMillis());
                    }
                    if (l.s()) {
                        return l.m();
                    }
                } else if (vmVar.B() && vmVar.D() && (m = vmVar.m()) != null && !m.isRecycled()) {
                    return m;
                }
            }
        }
        return null;
    }

    public final float V0() {
        if (this.k1 < 0.5f) {
            return 1.0f;
        }
        return Utilities.l((AnimationUtils.currentAnimationTimeMillis() - this.S2) / 420.0f);
    }

    /* JADX WARN: Removed duplicated region for block: B:16:0x0068  */
    /* JADX WARN: Removed duplicated region for block: B:19:0x0076 A[SYNTHETIC] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final e59 W() {
        long j;
        e59 e59Var = new e59();
        ArrayList arrayList = this.M;
        if (!arrayList.isEmpty()) {
            e59Var.a = (byte) 1;
            e59Var.b = new Drawable[arrayList.size()];
            e59Var.w = new long[arrayList.size()];
            e59Var.x = new boolean[arrayList.size()];
            long[] jArr = new long[arrayList.size()];
            e59Var.y = jArr;
            if (this.b5) {
                Arrays.fill(jArr, 1L);
            }
            for (int i = 0; i < e59Var.b.length; i++) {
                String str = (String) arrayList.get(i);
                e59Var.b[i] = U(str);
                if (str.startsWith("c:")) {
                    try {
                        j = Long.parseLong(str.substring(2));
                    } catch (NumberFormatException unused) {
                    }
                    long[] jArr2 = e59Var.w;
                    if (j > 0) {
                        j = (-1) - (str.hashCode() & 4294967295L);
                    }
                    jArr2[i] = j;
                    e59Var.x[i] = d49.d(e59Var.b[i]);
                }
                j = 0;
                long[] jArr22 = e59Var.w;
                if (j > 0) {
                }
                jArr22[i] = j;
                e59Var.x[i] = d49.d(e59Var.b[i]);
            }
        }
        return e59Var;
    }

    public final void X(e59 e59Var) {
        TLRPC.Document document;
        if (e59Var == null || e59Var.G || e59Var.a != 2 || e59Var.F != null || (document = e59Var.A) == null) {
            return;
        }
        e59Var.F = new f49(this.b, document, e59Var.B, pm.M(48.0f), new i75((Object) this, (Object) e59Var, (byte) 28));
    }

    public final float X0(int i, long j) {
        return 1.0f - ((1.0f - this.I9[i]) * ((float) Math.exp((-(j - this.F9[i])) / 90.0f)));
    }

    public final boolean Y(Bitmap bitmap) {
        float[] fArr = oqg.b;
        float f = fArr[36];
        float f2 = fArr[38];
        float f3 = fArr[24];
        if (this.b4 != null && this.c4 == bitmap && f == this.d4 && f2 == this.e4 && f3 == this.f4) {
            return true;
        }
        if (bitmap == null || bitmap.isRecycled()) {
            return false;
        }
        this.c4 = bitmap;
        this.d4 = f;
        this.e4 = f2;
        this.f4 = f3;
        Bitmap bitmap2 = this.b4;
        if (bitmap2 == null || bitmap2.getWidth() != bitmap.getWidth() || this.b4.getHeight() != bitmap.getHeight()) {
            this.b4 = Bitmap.createBitmap(bitmap.getWidth(), bitmap.getHeight(), Bitmap.Config.ARGB_8888);
        }
        this.b4.eraseColor(0);
        Canvas canvas = new Canvas(this.b4);
        double radians = Math.toRadians(f3);
        float f4 = (float) (-Math.cos(radians));
        float f5 = (float) (-Math.sin(radians));
        float O = pm.O(f);
        float O2 = pm.O(f2);
        float f6 = f4 * O2;
        float f7 = O2 * f5;
        canvas.drawBitmap(bitmap, f6, f7, (Paint) null);
        canvas.drawBitmap(bitmap, f6 - (f4 * O), f7 - (f5 * O), this.g4);
        return true;
    }

    public final void Y0(f59 f59Var, float f, float f2) {
        if (f59Var != null) {
            this.k7 = W0(f59Var.c);
        }
        if (this.k2) {
            if (this.r != null) {
                this.r = null;
            }
            this.n = f59Var;
            this.s = 1.0f;
            invalidate();
            return;
        }
        this.r = this.n;
        this.n = f59Var;
        this.s = 0.0f;
        this.w = System.currentTimeMillis();
        this.x = f;
        this.y = f2;
        this.u0++;
        i0();
        invalidate();
    }

    public final void Z(e59 e59Var) {
        en enVar;
        vm vmVar;
        if (e59Var == null || e59Var.e != null || (enVar = e59Var.c) == null) {
            return;
        }
        f49 f49Var = e59Var.F;
        if ((f49Var == null || f49Var.h) && (vmVar = enVar.k) != null && vmVar.B() && vmVar.D()) {
            int M = pm.M(48.0f);
            Bitmap createBitmap = Bitmap.createBitmap(M, M, Bitmap.Config.ARGB_8888);
            Canvas canvas = new Canvas(createBitmap);
            e59Var.c.setBounds(0, 0, M, M);
            e59Var.c.setColorFilter(null);
            e59Var.c.setAlpha(ws7.d4);
            vmVar.l1 = 1.0f;
            e59Var.c.draw(canvas);
            E0(e59Var, createBitmap);
        }
    }

    public final String a0() {
        String M0 = rf6.M0(2131746010, null);
        if (!M0.equals(this.z2)) {
            this.z2 = M0;
            Matcher matcher = Pattern.compile("\\d+").matcher(M0);
            if (matcher.find()) {
                this.A2 = M0.substring(0, matcher.start());
                this.B2 = matcher.group();
                this.C2 = M0.substring(matcher.end());
            } else {
                this.A2 = M0;
                this.C2 = "";
                this.B2 = "";
            }
        }
        return this.z2;
    }

    public final float a1() {
        return (getHeight() - this.E3) - pm.M(10.0f);
    }

    public final float b(double d) {
        float f = this.J4;
        double sin = Math.sin((f * 78.233d) + (((f * 17.31d) + d) * 12.9898d)) * 43758.5453d;
        return ((float) (sin - Math.floor(sin))) * 300.0f;
    }

    public final float b1() {
        float max = Math.max(pm.M(160.0f), a1() - ((((l() + (pm.M(51.0f) + this.D3)) + pm.M(24.0f)) + pm.M(11.0f)) + pm.M(13.0f)));
        if (this.l1 == 2 && this.B1) {
            ArrayList arrayList = this.z1;
            if (arrayList.size() <= 3) {
                max = Math.min(max, arrayList.isEmpty() ? pm.M(286.0f) : pm.M(8.0f) + (((getWidth() - (pm.M(10.0f) << 1)) - pm.M(8.0f)) / 3.0f));
            }
        }
        long currentAnimationTimeMillis = AnimationUtils.currentAnimationTimeMillis();
        float f = this.Z2;
        if (f < 0.0f || this.j1 < 0.01f) {
            this.Z2 = max;
        } else if (f != max) {
            long min = Math.min(64L, Math.max(0L, currentAnimationTimeMillis - this.a3));
            float f2 = this.Z2;
            float A = of4.A(1.0f, (float) Math.exp((-min) / 140.0f), max - f2, f2);
            this.Z2 = A;
            if (Math.abs(max - A) < 0.5f) {
                this.Z2 = max;
            } else {
                invalidate();
            }
        }
        this.a3 = currentAnimationTimeMillis;
        return this.Z2;
    }

    public final void c() {
        f59 f59Var;
        Runnable runnable = this.i2;
        if (runnable != null) {
            runnable.run();
        }
        if (!this.j2 && !this.M.isEmpty() && (f59Var = this.n) != null && (f59Var.a != 0 || this.J.a == 2)) {
            this.c8 = AnimationUtils.currentAnimationTimeMillis();
            this.Z7 = -1;
            this.X7 = 0.0f;
            setSceneFromCard(t(this.V7));
        }
        setPattern(W());
        if (!this.k2) {
            this.v0 = AnimationUtils.currentAnimationTimeMillis();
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
        if (!this.I3) {
            return 0.0f;
        }
        float f8 = i;
        float f9 = f - (f8 / 2.0f);
        float f10 = this.R3;
        float f11 = i2;
        float f12 = f2 - (f11 / 2.0f);
        float f13 = (this.S3 * f12) + (f9 * f10);
        float abs = ((Math.abs(this.S3) * f11) + (Math.abs(f10) * f8)) / 2.0f;
        float f14 = 1.0f;
        float max = Math.max(1.0f, abs);
        float[] fArr = oqg.b;
        float f15 = fArr[19] / 100.0f;
        if (f15 > 0.0f) {
            float f16 = this.S3;
            float max2 = ((f12 * this.R3) + (f9 * (-f16))) / Math.max(1.0f, ((Math.abs(this.R3) * f11) + (Math.abs(f16) * f8)) / 2.0f);
            f13 -= ((f15 * f8) * max2) * max2;
        }
        float f17 = (f13 - this.G3) / this.H3;
        float f18 = fArr[20] / 100.0f;
        if (f18 > 0.0f) {
            f17 += (((((float) Math.asin(zo6.z(f13, max, 1.0f, -1.0f))) - Math.max(-2.1991148f, Math.min(2.1991148f, (this.G3 / max) * 1.5707964f))) / ((this.H3 / max) * 1.5707964f)) - f17) * f18;
            f3 = dd8.u(1.0f, (float) Math.cos(Math.max(-1.5707964f, Math.min(1.5707964f, r4))), (f18 * fArr[31]) / 100.0f, 1.0f);
        } else {
            f3 = 1.0f;
        }
        this.x4 = f17;
        float f19 = this.O3;
        this.y4 = f19 * f3;
        float f20 = fArr[34] / 100.0f;
        int i4 = (f17 > 4.0f ? 1 : (f17 == 4.0f ? 0 : -1));
        if ((i4 > 0 || f17 < -4.0f) && f20 <= 0.0f) {
            this.v4 = 0.0f;
            return 0.0f;
        }
        float f21 = fArr[32];
        float f22 = f17 / fArr[29];
        e59 e59Var = this.J;
        if (e59Var != null && e59Var.a == 1) {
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
        this.v4 = f7;
        float exp = (fArr[28] / 100.0f) * ((i3 > 0 || f17 < -4.0f) ? f4 : (float) Math.exp(Math.pow(Math.abs(f17), f21) * (-0.5d)));
        if (f20 > f4) {
            float f24 = f17 - fArr[33];
            if (f24 < f6 && f24 > -4.0f) {
                exp += f20 * ((float) Math.exp(Math.pow(Math.abs(f24), f21) * (-0.5d)));
            }
        }
        return this.O3 * f5 * exp;
    }

    public final void d(int i) {
        this.j2 = true;
        boolean z = this.J.a != 0;
        this.M.clear();
        this.X7 = 0.0f;
        this.V7 = i;
        f59 f59Var = this.n;
        if (f59Var == null || f59Var.a != 0 || f59Var.f != i) {
            setSceneFromCard(t(i));
        }
        if (z) {
            setPattern(new e59());
        }
        Runnable runnable = this.i2;
        if (runnable != null) {
            runnable.run();
        }
        this.j2 = false;
    }

    public final void d1(int i, String str, String str2) {
        long currentTimeMillis = 0 - System.currentTimeMillis();
        if (currentTimeMillis > 0) {
            postDelayed(new l76((Object) this, i, (Object) str, (Object) str2, (byte) 22), currentTimeMillis);
            return;
        }
        this.r1 = i;
        this.q1 = str;
        this.s1 = str2;
        this.y1 = System.currentTimeMillis() + (str2 != null ? 4000 : 2800);
        invalidate();
    }

    public final void e(int i, ArrayList arrayList, boolean z) {
        int i2 = -1;
        if (z && k41.h != null) {
            int i3 = 0;
            while (true) {
                int[] iArr = k41.h;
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
            i2 = O9;
        }
        if (arrayList == null || arrayList.isEmpty()) {
            d(i2);
            return;
        }
        this.j2 = true;
        this.V7 = i2;
        f59 f59Var = this.n;
        if (f59Var == null || f59Var.a != 0 || f59Var.f != i2) {
            setSceneFromCard(t(i2));
        }
        this.X7 = 0.0f;
        ArrayList arrayList2 = this.M;
        arrayList2.clear();
        int size = arrayList.size();
        int i4 = 0;
        while (i4 < size) {
            Object obj = arrayList.get(i4);
            i4++;
            qqc qqcVar = (qqc) obj;
            if (arrayList2.size() >= 6) {
                break;
            }
            if (qqcVar instanceof uqc) {
                long j = ((uqc) qqcVar).document_id;
                String n = zo6.n(j, "c:");
                HashMap hashMap = this.N;
                if (!hashMap.containsKey(n)) {
                    en m = en.m(this.b, j, null, 2);
                    m.b(this);
                    hashMap.put(n, m);
                }
                if (!arrayList2.contains(n)) {
                    arrayList2.add(n);
                }
            } else if (qqcVar instanceof vqc) {
                vqc vqcVar = (vqc) qqcVar;
                if (!TextUtils.isEmpty(vqcVar.emoticon)) {
                    String str = vqcVar.emoticon;
                    String replace = (str == null || str.startsWith("c:")) ? str : str.replace("️", "");
                    this.h2.put(replace, str);
                    if (!arrayList2.contains(replace)) {
                        arrayList2.add(replace);
                    }
                }
            }
        }
        c();
        this.j2 = false;
    }

    public final void e0(int[] iArr, int i) {
        iArr[0] = -7829368;
        iArr[1] = -11184811;
        iArr[2] = -13421773;
        ArrayList<hwc> arrayList = ((nxc) this.z1.get(i)).attributes;
        int size = arrayList.size();
        int i2 = 0;
        while (i2 < size) {
            hwc hwcVar = arrayList.get(i2);
            i2++;
            hwc hwcVar2 = hwcVar;
            if (hwcVar2 instanceof twc) {
                twc twcVar = (twc) hwcVar2;
                iArr[0] = twcVar.center_color | (-16777216);
                iArr[1] = twcVar.edge_color | (-16777216);
                iArr[2] = twcVar.pattern_color | (-16777216);
            }
        }
    }

    public final float f(float f, float f2, float f3) {
        float A = of4.A(f2, f, 1.0f - ((float) Math.pow(1.0f - f3, this.h3)), f);
        return Math.abs(f2 - A) < 0.002f ? f2 : A;
    }

    public final int f0() {
        int size = this.z1.size();
        if (!this.B1 || size <= 0 || size >= 3) {
            return 3;
        }
        return size;
    }

    public final en g0(long j, TLRPC.Document document) {
        Long valueOf = Long.valueOf(j);
        HashMap hashMap = this.S7;
        en enVar = (en) hashMap.get(valueOf);
        if (enVar != null) {
            return enVar;
        }
        en l = en.l(this.b, 24, document);
        l.b(this);
        hashMap.put(Long.valueOf(j), l);
        return l;
    }

    public String getCurrentLink() {
        String str;
        if (this.z0 && (str = this.e) != null && this.y0 != null) {
            return str;
        }
        if (this.x0 != null) {
            return this.d;
        }
        return null;
    }

    public ArrayList<qqc> getPickedEmoji() {
        ArrayList<qqc> arrayList = new ArrayList<>();
        ArrayList arrayList2 = this.M;
        int size = arrayList2.size();
        int i = 0;
        while (i < size) {
            Object obj = arrayList2.get(i);
            i++;
            String str = (String) obj;
            if (str.startsWith("c:")) {
                try {
                    uqc uqcVar = new uqc();
                    uqcVar.document_id = Long.parseLong(str.substring(2));
                    arrayList.add(uqcVar);
                } catch (NumberFormatException unused) {
                }
            } else {
                vqc vqcVar = new vqc();
                String str2 = (String) this.h2.get(str);
                if (str2 != null) {
                    str = str2;
                }
                vqcVar.emoticon = str;
                arrayList.add(vqcVar);
            }
        }
        return arrayList;
    }

    public int getThemeBackdropIndex() {
        f59 f59Var = this.n;
        if (f59Var == null || f59Var.a != 0) {
            return -1;
        }
        return f59Var.f;
    }

    public nxc getThemeGift() {
        int i;
        e59 e59Var = this.J;
        if (e59Var.a != 2 || (i = e59Var.q) < 0) {
            return null;
        }
        ArrayList arrayList = this.z1;
        if (i < arrayList.size()) {
            return (nxc) arrayList.get(this.J.q);
        }
        return null;
    }

    public long getThemeGiftSavedId() {
        Long l;
        nxc themeGift = getThemeGift();
        if (themeGift != null) {
            l = (Long) this.C1.get(Long.valueOf(themeGift.id));
        } else {
            l = null;
        }
        if (l != null) {
            return l.longValue();
        }
        return 0L;
    }

    public final boolean h0() {
        return this.B1 && this.z1.isEmpty();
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

    public final void i1(q39 q39Var) {
        r39 r39Var = this.w0;
        if (r39Var.q != 2 || r39Var.o >= 1.0f) {
            postDelayed(new e49(this, q39Var, (byte) 8), 40L);
        } else {
            r39Var.m = q39Var;
            invalidate();
        }
    }

    public final boolean j0(Canvas canvas) {
        if (i()) {
            return (this.b5 || this.e2) && canvas.isHardwareAccelerated() && rz.p(this.M1);
        }
        return false;
    }

    public final float j1(int i) {
        if (i != this.e8) {
            return 1.0f;
        }
        long currentAnimationTimeMillis = AnimationUtils.currentAnimationTimeMillis();
        if (this.g8 < this.f8) {
            float l = 1.0f - Utilities.l((currentAnimationTimeMillis - r6) / 110.0f);
            return 1.0f - ((1.0f - (l * l)) * 0.08f);
        }
        double g1 = g1((currentAnimationTimeMillis - r4) / 1000.0f, 0.6d, 0.28d);
        if (currentAnimationTimeMillis - this.g8 > 900) {
            this.e8 = -1;
            return 1.0f;
        }
        float f = this.h8;
        return ((1.0f - f) * ((float) g1)) + f;
    }

    public final float l() {
        return pm.V1(1.07f, 1.0f, this.M2) * getWidth() * 0.745f;
    }

    public final void l0() {
        if (this.d9 == null) {
            this.y1 = 0L;
            return;
        }
        this.y1 = 0L;
        if (this.W8) {
            this.W8 = false;
            this.V8 = AnimationUtils.currentAnimationTimeMillis();
        }
        this.e9 = true;
        invalidate();
    }

    public final g59 l1(nxc nxcVar) {
        Long valueOf = Long.valueOf(nxcVar.id);
        HashMap hashMap = this.T7;
        g59 g59Var = (g59) hashMap.get(valueOf);
        if (g59Var == null) {
            g59Var = new g59();
            ArrayList<hwc> arrayList = nxcVar.attributes;
            int size = arrayList.size();
            TLRPC.Document document = null;
            int i = 0;
            while (i < size) {
                hwc hwcVar = arrayList.get(i);
                i++;
                hwc hwcVar2 = hwcVar;
                if (hwcVar2 instanceof zwc) {
                    document = ((zwc) hwcVar2).document;
                }
            }
            if (document != null) {
                cn cnVar = new cn(pm.M(28.0f), this);
                g59Var.a = cnVar;
                cnVar.i(document, false);
                g59Var.a.a();
                g59Var.b = document.id;
            }
            hashMap.put(Long.valueOf(nxcVar.id), g59Var);
        }
        return g59Var;
    }

    public final float m() {
        float max = ((1.0f - Math.max(this.T2, this.M2)) * pm.M(16.0f)) + (((getHeight() * 0.468f) - (l() / 2.0f)) - pm.M(15.0f));
        return pm.V1(max, Math.max(pm.M(51.0f) + this.D3, Math.min(max, (((a1() - b1()) - pm.M(13.0f)) - (pm.M(35.0f) * Math.max(this.T2, this.M2))) - l())), this.j1);
    }

    public final PorterDuffColorFilter m1(int i) {
        SparseArray sparseArray = this.n7;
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
        return (this.f9 != R.drawable.msg_retry || (str = this.d9) == null || s0(str)) ? false : true;
    }

    public final boolean n0(float f, float f2) {
        if (this.t1 == null || !this.W8) {
            return false;
        }
        RectF rectF = this.U8;
        if (rectF.isEmpty()) {
            return false;
        }
        float f3 = rectF.right;
        float M = pm.M(15.0f);
        TextPaint textPaint = this.D2;
        textPaint.setTextSize(M);
        float measureText = (f3 - textPaint.measureText(this.t1)) - pm.M(28.0f);
        float M2 = rectF.top - pm.M(6.0f);
        float M3 = rectF.right + pm.M(6.0f);
        float M4 = rectF.bottom + pm.M(6.0f);
        RectF rectF2 = this.u1;
        rectF2.set(measureText, M2, M3, M4);
        return rectF2.contains(f, f2);
    }

    public final float o() {
        return l() + m() + pm.M(24.0f);
    }

    public final void o0(Canvas canvas, Drawable drawable, float f, float f2, float f3, float f4) {
        drawable.setColorFilter(m1(-1));
        drawable.setAlpha((int) (f4 * 255.0f));
        float f5 = f3 / 2.0f;
        drawable.setBounds((int) (f - f5), (int) (f2 - f5), (int) (f + f5), (int) (f2 + f5));
        drawable.draw(canvas);
    }

    public final a79 o1() {
        if (this.i9 == null) {
            a79 a79Var = new a79(R.raw.contact_check, pm.M(28.0f), pm.M(28.0f));
            this.i9 = a79Var;
            a79Var.setColorFilter(new ColorMatrixColorFilter(new float[]{0.0f, 0.0f, 0.0f, 0.0f, 255.0f, 0.0f, 0.0f, 0.0f, 0.0f, 255.0f, 0.0f, 0.0f, 0.0f, 0.0f, 255.0f, 0.2126f, 0.7152f, 0.0722f, 1.0f, -255.0f}));
            this.i9.G(0);
            this.i9.N(this);
            this.i9.F(true);
        }
        return this.i9;
    }

    @Override // android.view.View
    public final void onAttachedToWindow() {
        super.onAttachedToWindow();
        K0();
        int i = this.H6;
        SparseIntArray sparseIntArray = this.G6;
        if (i != 1) {
            sparseIntArray.clear();
            this.H6 = 1;
        }
        int i2 = 0;
        while (true) {
            int[] iArr = k41.b;
            if (i2 >= iArr.length) {
                break;
            }
            f59 f59Var = new f59();
            int i3 = iArr[i2] | (-16777216);
            f59Var.b = i3;
            f59Var.c = k41.c[i2] | (-16777216);
            f59Var.h = Z0(i3);
            if (sparseIntArray.indexOfKey(f59Var.b) < 0) {
                sparseIntArray.put(f59Var.b, u(f59Var));
            }
            i2++;
        }
        ws7.f(this.b).b(this.o2, ws7.M3);
        y0();
        SensorManager sensorManager = (SensorManager) getContext().getSystemService("sensor");
        this.W6 = sensorManager;
        Sensor defaultSensor = sensorManager != null ? sensorManager.getDefaultSensor(9) : null;
        if (defaultSensor != null) {
            this.W6.registerListener(this.X6, defaultSensor, 1);
        }
    }

    @Override // android.view.View
    public final void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        ws7.f(this.b).n(this.o2, ws7.M3);
        removeCallbacks(this.p2);
        SensorManager sensorManager = this.W6;
        if (sensorManager != null) {
            sensorManager.unregisterListener(this.X6);
        }
        this.U6 = false;
        this.A9 = -1;
        Arrays.fill(this.G9, 0L);
    }

    /* JADX WARN: Removed duplicated region for block: B:244:0x0a82  */
    /* JADX WARN: Removed duplicated region for block: B:251:0x0ad3  */
    /* JADX WARN: Removed duplicated region for block: B:300:0x0beb  */
    /* JADX WARN: Removed duplicated region for block: B:303:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:306:0x0ace  */
    /* JADX WARN: Removed duplicated region for block: B:315:0x09c5  */
    /* JADX WARN: Removed duplicated region for block: B:330:0x0a19  */
    /* JADX WARN: Removed duplicated region for block: B:333:0x0a3a  */
    /* JADX WARN: Removed duplicated region for block: B:336:0x09cc  */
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
        ej4 ej4Var;
        float f9;
        float f10;
        float V1;
        float f11;
        float f12;
        float V12;
        ej4 ej4Var2;
        float f13;
        h59 h59Var;
        float f14;
        float f15;
        boolean z;
        int i4;
        long j2;
        boolean z2;
        long j3;
        float f16;
        float g1;
        h59 h59Var2 = this;
        h59Var2.R2 = true;
        float f17 = 1.0f;
        float f18 = h59Var2.L2 ? 1.0f : 0.0f;
        long currentAnimationTimeMillis = AnimationUtils.currentAnimationTimeMillis();
        float f19 = h59Var2.O2;
        if (f18 != f19) {
            if (f18 == 1.0f && f19 == 0.0f && h59Var2.M2 <= 0.001f) {
                h59Var2.w5 = true;
                h59Var2.v5 = null;
            } else if (f18 == 0.0f && h59Var2.M2 >= 0.999f) {
                h59Var2.w5 = false;
            }
            h59Var2.O2 = f18;
            h59Var2.N2 = h59Var2.M2;
            h59Var2.P2 = currentAnimationTimeMillis;
        }
        if (h59Var2.M2 != f18) {
            float l = Utilities.l((currentAnimationTimeMillis - h59Var2.P2) / 300.0f);
            float C = l < 0.5f ? loa.C(l, 4.0f, l, l) : 1.0f - (((float) Math.pow((l * (-2.0f)) + 2.0f, 3.0d)) / 2.0f);
            if (l < 1.0f) {
                f18 = pm.V1(h59Var2.N2, f18, C);
            }
            h59Var2.M2 = f18;
            if (f18 <= 0.0f) {
                h59Var2.w5 = false;
            }
            h59Var2.invalidate();
        }
        float f20 = h59Var2.O0 ? 1.0f : 0.0f;
        long currentAnimationTimeMillis2 = AnimationUtils.currentAnimationTimeMillis();
        float f21 = h59Var2.V2;
        if (f21 < 0.0f) {
            h59Var2.V2 = f20;
            h59Var2.T2 = f20;
        } else {
            if (f20 != f21) {
                h59Var2.V2 = f20;
                h59Var2.U2 = h59Var2.T2;
                h59Var2.W2 = currentAnimationTimeMillis2;
            }
            if (h59Var2.T2 != f20) {
                float l2 = Utilities.l((currentAnimationTimeMillis2 - h59Var2.W2) / 320.0f);
                float C2 = l2 < 0.5f ? loa.C(l2, 4.0f, l2, l2) : 1.0f - (((float) Math.pow((l2 * (-2.0f)) + 2.0f, 3.0d)) / 2.0f);
                if (l2 < 1.0f) {
                    f20 = pm.V1(h59Var2.U2, f20, C2);
                }
                h59Var2.T2 = f20;
                h59Var2.invalidate();
            }
        }
        h59Var2.f3 = !h59Var2.b5 && h59Var2.e3 == 0 && !h59Var2.d3 && h59Var2.e2;
        long currentTimeMillis = System.currentTimeMillis();
        int width = h59Var2.getWidth();
        int height = h59Var2.getHeight();
        float min = h59Var2.g3 == 0 ? 1.0f : Math.min(3.0f, (currentTimeMillis - r4) / 16.667f);
        h59Var2.g3 = currentTimeMillis;
        h59Var2.h3 = min;
        float f22 = h59Var2.s;
        ej4 ej4Var3 = h59Var2.c;
        if (f22 < 1.0f) {
            float min2 = Math.min(1.0f, (currentTimeMillis - h59Var2.w) / 600.0f);
            h59Var2.s = min2;
            if (f22 < 0.3f && min2 >= 0.3f && ej4Var3 != null) {
                h59Var2.n.getClass();
                ((t49) ej4Var3.b).e0();
            }
            if (h59Var2.s >= 1.0f) {
                h59Var2.r = null;
            }
        }
        long currentAnimationTimeMillis3 = AnimationUtils.currentAnimationTimeMillis();
        OverScroller overScroller = h59Var2.t9;
        if (!overScroller.isFinished() && overScroller.computeScrollOffset()) {
            h59Var2.n1 = Math.max(0.0f, Math.min(h59Var2.z0(), overScroller.getCurrY()));
        }
        float f23 = h59Var2.k1;
        if (f23 != h59Var2.G7) {
            if (f23 < 0.5f) {
                h59Var2.m6 = currentAnimationTimeMillis3;
            } else if (h59Var2.j1 < 0.35f) {
                h59Var2.n6 = false;
            }
            if (f23 > 0.5f) {
                h59Var2.S2 = currentAnimationTimeMillis3;
            }
            h59Var2.G7 = f23;
            h59Var2.F7 = h59Var2.j1;
            h59Var2.E7 = currentAnimationTimeMillis3;
        }
        float f24 = (currentAnimationTimeMillis3 - h59Var2.E7) / 1000.0f;
        t43 t43Var = Z9;
        if (f23 > 0.5f) {
            float V13 = pm.V1(h59Var2.F7, 1.0f, t43Var.getInterpolation(Utilities.l(f24 / 0.42f)));
            h59Var2.j1 = V13;
            h59Var2.H7 = Utilities.l(Utilities.l(V13) / 0.8f);
            f2 = 0.5f;
            f = 1000.0f;
            f3 = 0.17f;
        } else {
            f = 1000.0f;
            f2 = 0.5f;
            f3 = 0.17f;
            h59Var2.H7 = Math.min(h59Var2.H7, (float) Math.pow(1.0f - Utilities.l(f24 / 0.17f), 1.7000000476837158d));
            h59Var2.j1 = pm.V1(h59Var2.F7, 0.0f, t43Var.getInterpolation(Utilities.l(f24 / 0.36f)));
        }
        h59Var2.W7 = h59Var2.f(h59Var2.W7, h59Var2.X7, 0.25f);
        f59 f59Var = h59Var2.n;
        if (f59Var != null && f59Var.a == 0) {
            i = 0;
            while (i < k41.b.length) {
                if (k41.d(i) == h59Var2.n.f) {
                    break;
                } else {
                    i++;
                }
            }
        }
        i = -100;
        int i5 = h59Var2.D8;
        if (i != i5) {
            float f25 = i == h59Var2.E8 ? h59Var2.G8 : 0.0f;
            h59Var2.E8 = i5;
            h59Var2.G8 = h59Var2.F8;
            h59Var2.D8 = i;
            h59Var2.F8 = f25;
        }
        h59Var2.F8 = h59Var2.f(h59Var2.F8, 1.0f, 0.2f);
        h59Var2.G8 = h59Var2.f(h59Var2.G8, 0.0f, 0.2f);
        long currentAnimationTimeMillis4 = AnimationUtils.currentAnimationTimeMillis();
        float f26 = h59Var2.p1;
        if (f26 != h59Var2.L8) {
            h59Var2.L8 = f26;
            h59Var2.K8 = Math.max(h59Var2.N8, h59Var2.O8);
            h59Var2.I8 = currentAnimationTimeMillis4;
        }
        float f27 = f3;
        float f28 = (currentAnimationTimeMillis4 - h59Var2.I8) / f;
        if (h59Var2.p1 > f2) {
            float f29 = h59Var2.K8;
            if (f28 > 0.7f) {
                f4 = 1.0f;
                f5 = 0.2f;
            } else {
                f4 = 1.0f;
                f5 = 0.2f;
                f17 = ((1.0f - f29) * ((float) g1(f28, 0.78d, 0.3d))) + f29;
            }
            h59Var2.N8 = f17;
            if (f28 > 0.7f) {
                j = currentAnimationTimeMillis4;
                g1 = f4;
            } else {
                j = currentAnimationTimeMillis4;
                g1 = ((f4 - f29) * ((float) g1(f28 - 0.02d, 0.8d, 0.34d))) + f29;
            }
            h59Var2.O8 = g1;
        } else {
            f4 = 1.0f;
            f5 = 0.2f;
            j = currentAnimationTimeMillis4;
            float l3 = Utilities.l(f28 / 0.2f);
            float l4 = Utilities.l(f28 / f27);
            float f30 = h59Var2.K8;
            h59Var2.N8 = (1.0f - ((3.0f - (l4 * 2.0f)) * (l4 * l4))) * f30;
            h59Var2.O8 = (1.0f - ((3.0f - (l3 * 2.0f)) * (l3 * l3))) * f30;
        }
        float max = Math.max(0.004f, h59Var2.h3 * 0.016667f);
        float f31 = h59Var2.O8;
        h59Var2.P8 = (f31 - h59Var2.Q8) / max;
        h59Var2.Q8 = f31;
        float max2 = Math.max(0.0f, Math.max(h59Var2.N8, f31));
        h59Var2.o1 = max2;
        if (h59Var2.M8 > 0.001f && max2 <= 0.001f) {
            h59Var2.J8 = j;
        }
        h59Var2.M8 = max2;
        h59Var2.m1 = h59Var2.f(h59Var2.m1, h59Var2.l1, 0.25f);
        boolean z3 = h59Var2.q1 != null && currentTimeMillis < h59Var2.y1;
        h59Var2.x1 = h59Var2.f(h59Var2.x1, z3 ? f4 : 0.0f, z3 ? f5 : h59Var2.p1 > f2 ? 0.4f : 0.16f);
        float V14 = pm.V1(h59Var2.G0, h59Var2.H0, f4 - ((float) Math.pow(r5 - Math.min(r5, (currentTimeMillis - h59Var2.I0) / (h59Var2.H0 > h59Var2.G0 ? 340L : 380L)), 3.0d)));
        h59Var2.F0 = V14;
        boolean z4 = h59Var2.z0;
        if (z4 && V14 >= 0.999f) {
            h59Var2.J0 = true;
        }
        if (z4) {
            if (h59Var2.A0) {
                f16 = Utilities.l((h59Var2.E0 ? 60000L : Math.max(0L, h59Var2.D0 - currentTimeMillis)) / 60000.0f);
            } else {
                f16 = 1.0f;
            }
            h59Var2.K0 = f16;
            if (h59Var2.A0 && !h59Var2.E0 && currentTimeMillis >= h59Var2.D0) {
                h59Var2.U0(rf6.M0(2131746011, null));
            }
        }
        h59Var2.t1(true);
        long nanoTime = System.nanoTime();
        float min3 = h59Var2.V6 == 0 ? 0.016f : Math.min(0.1f, (nanoTime - r10) / 1.0E9f);
        h59Var2.V6 = nanoTime;
        if (h59Var2.U6) {
            float exp = 1.0f - ((float) Math.exp((-min3) / 4.0f));
            float f32 = h59Var2.S6;
            float f33 = h59Var2.Q6;
            float A = of4.A(f33, f32, exp, f32);
            h59Var2.S6 = A;
            float f34 = h59Var2.T6;
            h59Var2.T6 = of4.A(h59Var2.R6, f34, exp, f34);
            f6 = 1.0f;
            f7 = zo6.z(-(f33 - A), 4.9f, 1.0f, -1.0f);
            f8 = os2.j(h59Var2.R6, h59Var2.T6, 4.9f, 1.0f, -1.0f);
        } else {
            f6 = 1.0f;
            f7 = 0.0f;
            f8 = 0.0f;
        }
        float exp2 = f6 - ((float) Math.exp((-min3) / 0.08f));
        float f35 = h59Var2.O6;
        h59Var2.O6 = of4.A(f7, f35, exp2, f35);
        float f36 = h59Var2.P6;
        h59Var2.P6 = of4.A(f8, f36, exp2, f36);
        float[] fArr = oqg.b;
        float f37 = fArr[0];
        h59Var2.M6 = Math.round(r5 / r10) * (f37 > 0.0f ? f2 / f37 : 1.0f);
        float round = Math.round(h59Var2.P6 * 40.0f) / 40.0f;
        h59Var2.N6 = round;
        kq9.i = h59Var2.M6 * fArr[0];
        kq9.j = (round * fArr[1]) / 100.0f;
        float f38 = h59Var2.k6;
        e59 e59Var = h59Var2.J;
        h59Var2.k6 = h59Var2.f(f38, (e59Var == null || e59Var.a == 0) ? 0.0f : 1.0f, 0.12f);
        if (rz.q()) {
            canvas.isHardwareAccelerated();
        }
        if (i() && ((h59Var2.b5 || h59Var2.e2) && canvas.isHardwareAccelerated())) {
            if (h59Var2.L1 == null) {
                h59Var2.L1 = yu1.d("qrBg");
                RenderNode d = yu1.d("qrBlur");
                h59Var2.M1 = d;
                float O = pm.O(17.6f) / 9.0f;
                Shader.TileMode tileMode = Shader.TileMode.CLAMP;
                rz.x(d, O);
            }
            h59Var2.z(rz.c(width, height, h59Var2.L1), width, height);
            rz.m(h59Var2.L1);
            if (h59Var2.N1 != 1) {
                h59Var2.N1 = 1;
                Object obj = h59Var2.M1;
                float max3 = Math.max(f2, pm.O(fArr[2]) / 9.0f);
                Shader.TileMode tileMode2 = Shader.TileMode.CLAMP;
                rz.x(obj, max3);
            }
            Canvas c = rz.c((width + 8) / 9, (height + 8) / 9, h59Var2.M1);
            c.scale(0.11111111f, 0.11111111f);
            rz.j(c, h59Var2.L1);
            rz.m(h59Var2.M1);
            rz.j(canvas, h59Var2.L1);
        } else {
            h59Var2.z(canvas, width, height);
        }
        h59Var2.A(canvas, width);
        h59Var2.a5 = h59Var2.Z4 < 1.0f ? Utilities.l(h59Var2.d5) : 1.0f;
        float currentActionBarHeight = (a.getCurrentActionBarHeight() / 2.0f) + h59Var2.D3;
        RectF rectF = h59Var2.p7;
        rectF.set(pm.M(29.0f) - pm.M(20.0f), currentActionBarHeight - pm.M(20.0f), pm.M(20.0f) + pm.M(29.0f), pm.M(20.0f) + currentActionBarHeight);
        float T = h59Var2.T(h59Var2.a5);
        canvas.save();
        canvas.scale(T, T, rectF.centerX(), rectF.centerY());
        h59Var2.J(canvas, rectF, pm.M(20.0f), 1.0f);
        h59Var2.M(canvas, 3, rectF, false);
        ze0 ze0Var = h59Var2.b2;
        ze0Var.a(-1);
        canvas.save();
        loa.r(pm.M(24.0f), 2.0f, currentActionBarHeight, rectF.centerX() - (pm.M(24.0f) / 2.0f), canvas);
        ze0Var.draw(canvas);
        canvas.restore();
        canvas.restore();
        if (h59Var2.u7) {
            i2 = width;
            i3 = height;
            ej4Var = ej4Var3;
            f9 = 14.0f;
        } else {
            float M = pm.M(14.0f);
            Paint paint = h59Var2.Z1;
            paint.setTextSize(M);
            float M2 = pm.M(6.0f) + pm.M(20.0f) + pm.M(12.0f);
            f9 = 14.0f;
            String str = h59Var2.a2;
            RectF rectF2 = h59Var2.s7;
            rectF2.set((h59Var2.getWidth() - pm.M(9.0f)) - ((paint.measureText(str) + M2) + pm.M(14.0f)), currentActionBarHeight - pm.M(20.0f), h59Var2.getWidth() - pm.M(9.0f), pm.M(20.0f) + currentActionBarHeight);
            canvas.save();
            canvas.scale(T, T, rectF2.centerX(), rectF2.centerY());
            h59Var2.J(canvas, rectF2, pm.M(20.0f), 1.0f);
            h59Var2.M(canvas, 5, rectF2, false);
            ej4Var = ej4Var3;
            i2 = width;
            i3 = height;
            h59Var2.o0(canvas, h59Var2.S1, rectF2.left + pm.M(12.0f) + pm.M(10.0f), currentActionBarHeight, pm.M(20.0f), 1.0f);
            paint.setColor(-1);
            Paint.FontMetrics fontMetrics = paint.getFontMetrics();
            canvas.drawText(str, rectF2.left + pm.M(12.0f) + pm.M(20.0f) + pm.M(6.0f), os2.B(fontMetrics.ascent, fontMetrics.descent, 2.0f, currentActionBarHeight), paint);
            canvas.restore();
        }
        float l5 = 1.0f - Utilities.l(h59Var2.j1 * 2.2f);
        long currentAnimationTimeMillis5 = AnimationUtils.currentAnimationTimeMillis();
        boolean z5 = h59Var2.p1 > 0.5f;
        if (z5 != h59Var2.v7) {
            h59Var2.v7 = z5;
            h59Var2.x7 = h59Var2.w7;
            h59Var2.y7 = currentAnimationTimeMillis5;
        }
        float l6 = Utilities.l((currentAnimationTimeMillis5 - h59Var2.y7) / 220.0f);
        float f39 = h59Var2.x7;
        if (z5) {
            V1 = pm.V1(f39, 0.0f, l6 * l6);
            f10 = 1.0f;
        } else {
            f10 = 1.0f;
            V1 = pm.V1(f39, 1.0f, Math.min(1.0f, S(l6, 0.6f)));
        }
        h59Var2.w7 = V1;
        if (l6 < f10) {
            h59Var2.invalidate();
        }
        float l7 = Utilities.l(Utilities.l(h59Var2.w7) * 2.0f);
        float V15 = pm.V1(0.6f, f10, h59Var2.w7);
        boolean z6 = z5 || (h59Var2.z0 && h59Var2.A0);
        if (z6 != h59Var2.z7) {
            h59Var2.z7 = z6;
            h59Var2.B7 = h59Var2.A7;
            h59Var2.C7 = currentAnimationTimeMillis5;
        }
        int i6 = i2;
        float l8 = Utilities.l((currentAnimationTimeMillis5 - h59Var2.C7) / 220.0f);
        float f40 = h59Var2.B7;
        if (z6) {
            V12 = pm.V1(f40, 0.0f, l8 * l8);
            f11 = 0.6f;
            f12 = 1.0f;
        } else {
            f11 = 0.6f;
            f12 = 1.0f;
            V12 = pm.V1(f40, 1.0f, Math.min(1.0f, S(l8, 0.6f)));
        }
        h59Var2.A7 = V12;
        if (l8 < f12) {
            h59Var2.invalidate();
        }
        float V16 = pm.V1(f11, f12, h59Var2.A7);
        float min4 = Math.min(l5, Utilities.l(Utilities.l(h59Var2.A7) * 2.0f));
        boolean z7 = h59Var2.j1 <= 0.001f;
        if (min4 > 0.0f || l5 > 0.0f || z7) {
            float height2 = (h59Var2.getHeight() - h59Var2.E3) - pm.M(40.0f);
            int width2 = h59Var2.getWidth();
            int M3 = pm.M(20.0f);
            float M4 = pm.M(42.0f) - M3;
            float f41 = M3;
            float f42 = height2 - f41;
            float M5 = pm.M(42.0f) + M3;
            boolean z8 = z7;
            float f43 = height2 + f41;
            ej4Var2 = ej4Var;
            RectF rectF3 = h59Var2.q7;
            rectF3.set(M4, f42, M5, f43);
            float A2 = zo6.A(42.0f, width2, M3);
            float h = vp1.h(42.0f, width2, M3);
            RectF rectF4 = h59Var2.r7;
            rectF4.set(A2, f42, h, f43);
            float f44 = width2 / 2.0f;
            RectF rectF5 = h59Var2.t7;
            rectF5.set(f44 - pm.M(72.0f), height2 - pm.M(20.0f), f44 + pm.M(72.0f), pm.M(20.0f) + height2);
            float T2 = h59Var2.T(h59Var2.a5) * pm.V1(0.6f, 1.0f, l5);
            if (min4 > 0.0f) {
                canvas.save();
                float f45 = T2 * V16;
                canvas.scale(f45, f45, rectF3.centerX(), height2);
                h59Var2.J(canvas, rectF3, pm.M(20.0f), min4);
                h59Var2.M(canvas, 4, rectF3, false);
                f13 = height2;
                h59Var2.o0(canvas, h59Var2.Q1, rectF3.centerX(), f13, pm.M(22.0f), min4);
                canvas.restore();
                canvas.save();
                float f46 = T2 * V15;
                canvas.scale(f46, f46, rectF4.centerX(), f13);
                h59Var2.J(canvas, rectF4, pm.M(20.0f), min4);
                h59Var2.M(canvas, 11, rectF4, false);
                h59Var2.o0(canvas, h59Var2.R1, rectF4.centerX(), f13, pm.M(24.0f), min4);
                canvas.restore();
            } else {
                f13 = height2;
            }
            if (z8 && l7 > 0.0f && h59Var2.a) {
                float T3 = h59Var2.T(h59Var2.a5) * V15;
                canvas.save();
                canvas.scale(T3, T3, rectF5.centerX(), rectF5.centerY());
                h59Var2.J(canvas, rectF5, pm.M(20.0f), l7);
                float width3 = rectF5.width() / 3.0f;
                canvas.save();
                h59Var2.I1.rewind();
                h59Var2.I1.addRoundRect(rectF5, pm.M(20.0f), pm.M(20.0f), Path.Direction.CW);
                canvas.clipPath(h59Var2.I1);
                int i7 = 0;
                while (i7 < 3) {
                    float f47 = rectF5.left;
                    float f48 = (i7 * width3) + f47;
                    float f49 = rectF5.top;
                    int i8 = i7 + 1;
                    float f50 = (i8 * width3) + f47;
                    float f51 = rectF5.bottom;
                    RectF rectF6 = h59Var2.l7;
                    rectF6.set(f48, f49, f50, f51);
                    h59Var2.M(canvas, i7 + 6, rectF6, false);
                    i7 = i8;
                }
                canvas.restore();
                int i9 = 0;
                while (i9 < 3) {
                    float f52 = l7;
                    h59Var2.o0(canvas, h59Var2.o7[i9], loa.w(i9, 0.5f, width3, rectF5.left), f13, pm.M(i9 == 1 ? 24.5f : 22.0f), f52);
                    i9++;
                    l7 = f52;
                    h59Var2 = h59Var2;
                }
                h59Var = h59Var2;
                canvas.restore();
            } else {
                h59Var = h59Var2;
            }
        } else {
            h59Var = h59Var2;
            ej4Var2 = ej4Var;
        }
        if (h59Var.o1 > 0.001f) {
            K(canvas);
            i4 = i6;
        } else {
            if (h59Var.J8 != 0) {
                float currentAnimationTimeMillis6 = (AnimationUtils.currentAnimationTimeMillis() - h59Var.J8) / f;
                if (currentAnimationTimeMillis6 <= 0.45f) {
                    f14 = ((float) Math.sin((currentAnimationTimeMillis6 * 6.283185307179586d) / 0.17000000178813934d)) * ((float) Math.exp((-currentAnimationTimeMillis6) / 0.11f)) * 0.07f;
                    float T4 = h59Var.T(h59Var.Z4 >= 1.0f ? Utilities.l(h59Var.d5) : 1.0f) * j(h59Var.r2, 0.06f, 0.02f);
                    if (h59Var.v2 > 0 || h59Var.z0) {
                        f15 = 1.0f;
                    } else {
                        float currentAnimationTimeMillis7 = (AnimationUtils.currentAnimationTimeMillis() - h59Var.v2) / 180.0f;
                        f15 = 1.0f;
                        if (currentAnimationTimeMillis7 < 1.0f) {
                            T4 *= (((float) Math.sin(currentAnimationTimeMillis7 * 3.141592653589793d)) * 0.04f) + 1.0f;
                            h59Var.invalidate();
                        }
                    }
                    z = f14 == 0.0f || T4 != f15;
                    if (z) {
                        canvas.save();
                        float f53 = ((f14 * 0.5f) + f15) * T4;
                        float f54 = (f15 - f14) * T4;
                        RectF rectF7 = h59Var.S5;
                        canvas.scale(f53, f54, rectF7.centerX(), rectF7.centerY());
                    }
                    i4 = i6;
                    h59Var.B(canvas, i4);
                    if (z) {
                        canvas.restore();
                    }
                }
            }
            f14 = 0.0f;
            float T42 = h59Var.T(h59Var.Z4 >= 1.0f ? Utilities.l(h59Var.d5) : 1.0f) * j(h59Var.r2, 0.06f, 0.02f);
            if (h59Var.v2 > 0) {
            }
            f15 = 1.0f;
            if (f14 == 0.0f) {
            }
            if (z) {
            }
            i4 = i6;
            h59Var.B(canvas, i4);
            if (z) {
            }
        }
        h59Var.N(canvas, i4, i3);
        long currentAnimationTimeMillis8 = AnimationUtils.currentAnimationTimeMillis();
        if (h59Var.n9 == 0 && h59Var.W8 && h59Var.d9 != null && h59Var.k1 == 0.0f && h59Var.j1 > 0.001f) {
            RectF rectF8 = h59Var.U8;
            if (!rectF8.isEmpty()) {
                h59Var.n9 = currentAnimationTimeMillis8;
                h59Var.o9 = rectF8.centerY();
                h59Var.q1 = null;
                j2 = 0;
                h59Var.y1 = 0L;
                if (h59Var.n9 == j2) {
                    float f55 = (currentAnimationTimeMillis8 - r4) / 140.0f;
                    if (f55 >= 1.0f) {
                        z2 = false;
                        j3 = 0;
                    } else if (h59Var.d9 == null) {
                        j3 = 0;
                        z2 = false;
                    } else {
                        h59Var.invalidate();
                        float f56 = i4;
                        canvas.saveLayerAlpha(0.0f, 0.0f, f56, i3, (int) ((1.0f - f55) * 255.0f));
                        float f57 = 1.0f - (f55 * 0.08f);
                        canvas.scale(f57, f57, f56 / 2.0f, h59Var.o9);
                        h59Var.p9 = true;
                        h59Var.R(canvas, i4, currentTimeMillis);
                        h59Var.p9 = false;
                        canvas.restore();
                    }
                    h59Var.n9 = j3;
                    h59Var.W8 = z2;
                    h59Var.d9 = null;
                } else {
                    h59Var.R(canvas, i4, currentTimeMillis);
                }
                if (ej4Var2 != null) {
                    t49 t49Var = (t49) ej4Var2.b;
                    boolean z9 = h59Var.j1 > 0.01f && h59Var.H7 > 0.004f && h59Var.l1 == 1;
                    float M6 = ((1.0f - h59Var.H7) * pm.M(f9)) + (h59Var.a1() - h59Var.b1()) + pm.M(8.0f);
                    float f58 = h59Var.H7;
                    RectF rectF9 = h59Var.R7;
                    RectF rectF10 = h59Var.I7;
                    boolean z10 = z9 && !rectF10.equals(rectF9);
                    f59 f59Var2 = h59Var.n;
                    int i10 = f59Var2 != null ? f59Var2.b : 0;
                    boolean z11 = z9 && i10 != h59Var.Q7;
                    if (z9 != h59Var.P7 || z10 || z11 || (z9 && (Math.abs(M6 - h59Var.N7) > 0.5f || Math.abs(f58 - h59Var.O7) > 0.01f))) {
                        h59Var.Q7 = i10;
                        rectF9.set(rectF10);
                        h59Var.P7 = z9;
                        h59Var.N7 = M6;
                        h59Var.O7 = f58;
                        t49Var.n0(M6, f58, z9);
                        h59Var.getWidth();
                        h59Var.a1();
                        float f59 = rectF10.left;
                        float f60 = rectF10.top;
                        float f61 = rectF10.right;
                        float f62 = rectF10.bottom;
                        float min5 = Math.min(rectF10.height() / 2.0f, pm.Y1(Utilities.l(h59Var.j1), pm.M(20.0f), pm.M(28.17f)));
                        t49Var.n = f59;
                        t49Var.r = f60;
                        t49Var.s = f61;
                        t49Var.w = f62;
                        t49Var.x = min5;
                        if (t49Var.h != null) {
                            float min6 = Math.min(r1.getHeight(), t49Var.w - (t49Var.h.getTranslationY() + t49Var.h.getTop()));
                            n04 n04Var = t49Var.y;
                            if (n04Var != null) {
                                n04Var.K = min6;
                            }
                            t49Var.O = min6;
                            if (n04Var != null) {
                                n04Var.b0 = t49Var.s - n04Var.getLeft();
                            }
                            y39 y39Var = t49Var.d0;
                            if (y39Var != null) {
                                y39Var.invalidate();
                            }
                            t49Var.h.invalidateOutline();
                        }
                        n04 n04Var2 = t49Var.y;
                        if (n04Var2 != null) {
                            n04Var2.invalidateOutline();
                        }
                    }
                }
                h59Var.invalidate();
                h59Var.f3 = false;
                if (h59Var.b5) {
                    h59Var.e3++;
                    return;
                }
                return;
            }
        }
        j2 = 0;
        if (h59Var.n9 == j2) {
        }
        if (ej4Var2 != null) {
        }
        h59Var.invalidate();
        h59Var.f3 = false;
        if (h59Var.b5) {
        }
    }

    @Override // android.view.View
    public final void onLayout(boolean z, int i, int i2, int i3, int i4) {
        int top;
        super.onLayout(z, i, i2, i3, i4);
        int i5 = pm.m;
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
        this.D3 = Math.max(Math.max(0, i5 - top), (pm.M(20.0f) + pm.M(9.0f)) - (a.getCurrentActionBarHeight() / 2));
        int height = getRootView().getHeight();
        View view2 = this;
        int i7 = 0;
        while (true) {
            int top2 = view2.getTop() + i7;
            if (!(view2.getParent() instanceof View)) {
                this.E3 = c50.d(20.0f, pm.M(22.0f), Math.max(0, pm.n - (height - (getHeight() + top2))));
                return;
            }
            view2 = (View) view2.getParent();
            i7 = top2 - view2.getScrollY();
        }
    }

    @Override // android.view.View
    public final void onSizeChanged(int i, int i2, int i3, int i4) {
        if (i > 0 && i2 > 0) {
            float M = pm.M(12.0f);
            int ceil = ((int) Math.ceil(i / M)) + 1;
            int ceil2 = ((int) Math.ceil(i2 / M)) + 1;
            Bitmap bitmap = this.J3;
            if (bitmap == null || bitmap.getWidth() != ceil || this.J3.getHeight() != ceil2) {
                this.J3 = Bitmap.createBitmap(ceil, ceil2, Bitmap.Config.ARGB_8888);
                this.K3 = new int[ceil * ceil2];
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
        f59 f59Var;
        boolean z3;
        x49 x49Var;
        VelocityTracker velocityTracker;
        RippleDrawable rippleDrawable;
        float x = motionEvent.getX();
        float y = motionEvent.getY();
        if (motionEvent.getActionMasked() == 0) {
            this.v1 = n0(x, y);
        }
        boolean z4 = this.v1;
        ej4 ej4Var = this.c;
        if (z4) {
            if (motionEvent.getActionMasked() == 1) {
                this.v1 = false;
                if (n0(x, y)) {
                    this.y1 = 0L;
                    invalidate();
                    if (ej4Var != null) {
                        ((t49) ej4Var.b).presentFragment(new PremiumPreviewFragment(0, "qr_emoji"));
                        return true;
                    }
                }
            } else if (motionEvent.getActionMasked() == 3) {
                this.v1 = false;
                return true;
            }
            return true;
        }
        int actionMasked = motionEvent.getActionMasked();
        ArrayList arrayList = this.z1;
        RectF rectF = this.i8;
        RectF rectF2 = this.r7;
        RectF rectF3 = this.q7;
        RectF rectF4 = this.S5;
        RectF rectF5 = this.p7;
        RectF[] rectFArr = this.H8;
        RectF rectF6 = this.s7;
        RectF rectF7 = this.t7;
        OverScroller overScroller = this.t9;
        a59 a59Var = this.y9;
        RectF rectF8 = this.D7;
        if (actionMasked != 0) {
            ViewConfiguration viewConfiguration = this.u9;
            if (actionMasked == 1) {
                removeCallbacks(a59Var);
                Q0();
                S0();
                if (this.V) {
                    this.V = false;
                    if (this.W) {
                        this.o0.addMovement(motionEvent);
                        this.o0.computeCurrentVelocity(1000);
                        float xVelocity = this.o0.getXVelocity();
                        float yVelocity = this.o0.getYVelocity();
                        float hypot = (float) Math.hypot(xVelocity, yVelocity);
                        float M = pm.M(1.0f) * 2600.0f;
                        if (hypot > M) {
                            float f3 = M / hypot;
                            xVelocity *= f3;
                            yVelocity *= f3;
                        }
                        this.e0 = this.R;
                        this.f0 = this.S;
                        this.g0 = xVelocity;
                        this.h0 = yVelocity;
                        this.c0 = AnimationUtils.currentAnimationTimeMillis();
                        this.a0 = true;
                        R0();
                        return true;
                    }
                    R0();
                }
                if (this.x9 && (velocityTracker = this.v9) != null) {
                    velocityTracker.addMovement(motionEvent);
                    this.v9.computeCurrentVelocity(1000, viewConfiguration.getScaledMaximumFlingVelocity());
                    float yVelocity2 = this.v9.getYVelocity();
                    int z0 = (int) z0();
                    if (Math.abs(yVelocity2) > viewConfiguration.getScaledMinimumFlingVelocity() && z0 > 0) {
                        overScroller.fling(0, Math.round(this.n1), 0, Math.round(-yVelocity2), 0, 0, 0, z0);
                        invalidate();
                    }
                }
                if (!this.x9 && !this.w9 && Math.hypot(x - this.q9, y - this.r9) < pm.M(10.0f)) {
                    if (this.u7 || !m0(x, y, rectF6)) {
                        if (this.o1 <= 0.5f) {
                            if (m0(x, y, rectF5)) {
                                if (this.j1 > 0.5f) {
                                    this.k1 = 0.0f;
                                    return true;
                                }
                                if (ej4Var != null) {
                                    ((t49) ej4Var.b).finishFragment();
                                    return true;
                                }
                            } else if (!this.O0 || !m0(x, y, rectF4)) {
                                if (this.j1 > 0.5f) {
                                    if (y < rectF8.top) {
                                        z2 = true;
                                        f2 = 0.0f;
                                    } else if (y > rectF8.bottom) {
                                        f2 = 0.0f;
                                        z2 = true;
                                    } else if (this.l1 == 1) {
                                        int i2 = 0;
                                        while (true) {
                                            ArrayList arrayList2 = this.M;
                                            if (i2 >= arrayList2.size()) {
                                                break;
                                            }
                                            if (this.M7[i2].contains(x, y)) {
                                                arrayList2.remove(i2);
                                                c();
                                                i0();
                                                return true;
                                            }
                                            i2++;
                                        }
                                    } else {
                                        getWidth();
                                        float M2 = (this.n1 + y) - (pm.M(4.0f) + rectF8.top);
                                        if (M2 >= 0.0f) {
                                            float M3 = x - (rectF8.left + pm.M(4.0f));
                                            float width2 = rectF8.width() - pm.M(8.0f);
                                            if (M3 >= 0.0f && M3 < width2) {
                                                int i3 = this.l1;
                                                if (i3 == 2) {
                                                    if (!h0()) {
                                                        float f4 = width2 / 3.0f;
                                                        float f0 = width2 / f0();
                                                        if (M2 >= 0.0f) {
                                                            int f02 = (f0() * ((int) ((M2 - 0.0f) / f4))) + ((int) (M3 / f0));
                                                            if (f02 >= 0 && f02 < arrayList.size()) {
                                                                long currentAnimationTimeMillis = AnimationUtils.currentAnimationTimeMillis();
                                                                this.b8 = currentAnimationTimeMillis;
                                                                e59 e59Var = this.J;
                                                                if (e59Var.a == 2 && e59Var.q == f02) {
                                                                    this.c8 = currentAnimationTimeMillis;
                                                                    this.Z7 = -1;
                                                                    this.X7 = 0.0f;
                                                                    setSceneFromCard(t(this.V7));
                                                                    setPattern(W());
                                                                    B0();
                                                                    return true;
                                                                }
                                                                int i4 = this.U7;
                                                                if (i4 >= 0 && i4 != f02 && this.X7 > 0.5f) {
                                                                    this.Z7 = i4;
                                                                    this.c8 = currentAnimationTimeMillis;
                                                                }
                                                                this.U7 = f02;
                                                                this.W7 = 0.0f;
                                                                this.X7 = 1.0f;
                                                                I0(getWidth() / 2.0f, (l() / 2.0f) + m(), f02);
                                                                B0();
                                                                return true;
                                                            }
                                                        }
                                                    } else if (rectF.contains(x, y)) {
                                                        i0();
                                                        if (ej4Var != null) {
                                                            ((t49) ej4Var.b).l0();
                                                            return true;
                                                        }
                                                    }
                                                } else if (i3 == 0) {
                                                    float f5 = width2 / 6.0f;
                                                    int i5 = (((int) (M2 / f5)) * 6) + ((int) (M3 / f5));
                                                    if (i5 >= 0 && i5 < k41.b.length) {
                                                        int d = k41.d(i5);
                                                        int i6 = O9;
                                                        if (d != i6 || (f59Var = this.n) == null || f59Var.a != 0 || f59Var.f != i6 || this.J.a != 0) {
                                                            int d2 = k41.d(i5);
                                                            this.V7 = d2;
                                                            boolean z5 = this.J.a == 2;
                                                            if (z5) {
                                                                this.c8 = AnimationUtils.currentAnimationTimeMillis();
                                                                this.Z7 = -1;
                                                                this.X7 = 0.0f;
                                                            }
                                                            setSceneFromCard(t(d2));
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
                                    this.k1 = f2;
                                    return z2;
                                }
                                if (this.a && m0(x, y, rectF7)) {
                                    int max = Math.max(0, Math.min(2, (int) ((x - rectF7.left) / (rectF7.width() / 3.0f))));
                                    if (this.p1 <= 0.0f && this.o1 <= 0.05f) {
                                        F0(max);
                                        return true;
                                    }
                                    this.p1 = 0.0f;
                                    i0();
                                    postDelayed(new y49(this, max, (byte) 2), 200L);
                                    return true;
                                }
                                if (this.z7 || !m0(x, y, rectF3)) {
                                    if (!this.z7 && m0(x, y, rectF2) && ej4Var != null) {
                                        ((t49) ej4Var.b).o0();
                                        return true;
                                    }
                                } else if (ej4Var != null) {
                                    ((t49) ej4Var.b).p0(getCurrentLink());
                                    return true;
                                }
                            } else if (this.O0) {
                                if (this.z0) {
                                    this.B0 = this.A0;
                                    this.p1 = 1.0f;
                                    l0();
                                    i0();
                                    return true;
                                }
                                this.z0 = true;
                                this.v2 = 0L;
                                this.A0 = true;
                                this.E0 = true;
                                this.D0 = System.currentTimeMillis() + 60000;
                                this.G0 = this.F0;
                                this.H0 = 1.0f;
                                this.I0 = System.currentTimeMillis();
                                this.J0 = false;
                                this.h1 = true;
                                this.r2 = AnimationUtils.currentAnimationTimeMillis();
                                this.t2 = System.currentTimeMillis() + 340;
                                this.e = null;
                                this.y0 = null;
                                this.J2 = null;
                                t1(false);
                                d1(R.drawable.msg_recent, a0(), null);
                                i0();
                                if (ej4Var != null) {
                                    ej4Var.W1(1);
                                    return true;
                                }
                            }
                            return true;
                        }
                        int i7 = 0;
                        while (true) {
                            if (i7 >= 3) {
                                this.p1 = 0.0f;
                                if (rectF7.contains(x, y)) {
                                    int max2 = Math.max(0, Math.min(2, (int) ((x - rectF7.left) / (rectF7.width() / 3.0f))));
                                    i0();
                                    postDelayed(new y49(this, max2, (byte) 1), 200L);
                                    return true;
                                }
                            } else if (rectFArr[i7].contains(x, y)) {
                                this.p1 = 0.0f;
                                if (i7 == 0) {
                                    if (this.A0) {
                                        this.E0 = true;
                                        this.D0 = System.currentTimeMillis() + 60000;
                                    }
                                    this.K2 = -1;
                                    if (ej4Var == null || (x49Var = ((t49) ej4Var.b).e) == null) {
                                        z3 = true;
                                    } else {
                                        z3 = true;
                                        x49Var.n(true, x49Var.d == 1);
                                    }
                                    t1(z3);
                                    if (this.A0) {
                                        d1(R.drawable.msg_recent, a0(), null);
                                    } else {
                                        d1(R.drawable.msg_retry, rf6.M0(2131746008, null), null);
                                    }
                                    i0();
                                    return true;
                                }
                                if (i7 != 1) {
                                    U0(rf6.M0(2131746009, null));
                                    return true;
                                }
                                boolean z6 = this.A0;
                                this.A0 = !z6;
                                if (z6) {
                                    this.E0 = false;
                                } else {
                                    this.E0 = true;
                                    this.D0 = System.currentTimeMillis() + 60000;
                                }
                                this.K2 = -1;
                                t1(true);
                                d1(R.drawable.msg_recent, this.A0 ? a0() : rf6.M0(2131746007, null), null);
                                if (ej4Var != null) {
                                    ej4Var.W1(this.A0 ? 1 : 2);
                                    return true;
                                }
                            } else {
                                i7++;
                            }
                        }
                    } else {
                        if (this.j1 > 0.001f) {
                            this.k1 = 0.0f;
                            invalidate();
                            return true;
                        }
                        if (ej4Var != null) {
                            t49 t49Var = (t49) ej4Var.b;
                            if (t49Var.getParentActivity() != null) {
                                if (t49Var.getParentActivity().checkSelfPermission("android.permission.CAMERA") != 0) {
                                    t49Var.getParentActivity().requestPermissions(new String[]{"android.permission.CAMERA"}, 34);
                                    return true;
                                }
                                t49Var.m0();
                                return true;
                            }
                        }
                    }
                }
            } else if (actionMasked != 2) {
                if (actionMasked != 3) {
                    return super.onTouchEvent(motionEvent);
                }
                removeCallbacks(a59Var);
                Q0();
                S0();
                if (this.V) {
                    this.V = false;
                    R0();
                    return true;
                }
            } else if (this.V) {
                this.o0.addMovement(motionEvent);
                float f6 = x - this.q9;
                float f7 = y - this.r9;
                if (!this.W && Math.hypot(f6, f7) > pm.M(8.0f)) {
                    this.W = true;
                }
                if (this.W) {
                    this.R = this.T + f6;
                    this.S = this.U + f7;
                    this.i0 = (getWidth() * 0.32f * ((float) Math.tanh((f6 / Math.max(1.0f, r4)) * 2.5f))) + this.k0;
                    this.j0 = (0.32f * getHeight() * ((float) Math.tanh((f7 / Math.max(1.0f, r2)) * 2.5f))) + this.l0;
                    return true;
                }
            } else {
                int i8 = this.A9;
                if (i8 >= 0 && (rippleDrawable = this.z9[i8]) != null) {
                    rippleDrawable.setHotspot(x, y);
                }
                if (this.A9 >= 0 && Math.hypot(x - this.q9, y - this.r9) > pm.M(10.0f)) {
                    Q0();
                }
                if (Math.hypot(x - this.q9, y - this.r9) > pm.M(10.0f)) {
                    S0();
                }
                VelocityTracker velocityTracker2 = this.v9;
                if (velocityTracker2 != null) {
                    velocityTracker2.addMovement(motionEvent);
                }
                if (!this.x9 && this.j1 > 0.5f) {
                    float f8 = this.r9;
                    if (f8 > rectF8.top && Math.abs(y - f8) > viewConfiguration.getScaledTouchSlop()) {
                        this.x9 = true;
                        removeCallbacks(a59Var);
                        this.r9 = y;
                        this.s9 = this.n1;
                    }
                }
                if (this.x9) {
                    this.n1 = Math.max(0.0f, Math.min(z0(), this.s9 - (y - this.r9)));
                    return true;
                }
            }
        } else {
            boolean isFinished = overScroller.isFinished();
            this.w9 = !isFinished;
            if (!isFinished) {
                overScroller.forceFinished(true);
                invalidate();
            }
            this.q9 = x;
            this.r9 = y;
            this.s9 = this.n1;
            this.x9 = false;
            VelocityTracker velocityTracker3 = this.v9;
            if (velocityTracker3 == null) {
                this.v9 = VelocityTracker.obtain();
            } else {
                velocityTracker3.clear();
            }
            this.v9.addMovement(motionEvent);
            if (this.j1 < 0.5f && this.o1 < 0.5f) {
                float width3 = getWidth() * 0.745f;
                float width4 = (getWidth() - width3) / 2.0f;
                float m = m();
                if ((x <= width4 || x >= width4 + width3 || y <= m || y >= l() + m) && ((!this.O0 || !m0(x, y, rectF4)) && !m0(x, y, rectF5) && ((this.z7 || (!m0(x, y, rectF3) && !m0(x, y, rectF2))) && !m0(x, y, rectF6) && !m0(x, y, rectF7)))) {
                    z = true;
                    this.V = z;
                    if (this.j1 > 0.5f && this.l1 == 2) {
                        int f03 = f0();
                        float M4 = x - (rectF8.left + pm.M(4.0f));
                        float M5 = ((this.n1 + y) - (pm.M(4.0f) + rectF8.top)) - 0.0f;
                        width = (M4 >= 0.0f || M5 < 0.0f || h0()) ? -1 : ((int) (M4 / ((rectF8.width() - pm.M(8.0f)) / f03))) + (((int) (M5 / ((rectF8.width() - pm.M(8.0f)) / 3.0f))) * f03);
                        if (width >= 0 && width < arrayList.size()) {
                            this.Y7 = width;
                            this.a8 = AnimationUtils.currentAnimationTimeMillis();
                        }
                    }
                    if (this.j1 > 0.5f || this.l1 != 0 || y <= rectF8.top) {
                        f = 0.0f;
                    } else {
                        float M6 = x - (rectF8.left + pm.M(4.0f));
                        float M7 = (this.n1 + y) - (pm.M(4.0f) + rectF8.top);
                        float width5 = (rectF8.width() - pm.M(8.0f)) / 6.0f;
                        f = 0.0f;
                        int i9 = (M6 < 0.0f || M7 < 0.0f || M6 >= 6.0f * width5) ? -1 : ((int) (M6 / width5)) + (((int) (M7 / width5)) * 6);
                        if (i9 >= 0 && i9 < k41.b.length) {
                            this.e8 = i9;
                            this.f8 = AnimationUtils.currentAnimationTimeMillis();
                            invalidate();
                        }
                    }
                    this.W = false;
                    if (this.V) {
                        this.a0 = false;
                        this.b0 = false;
                        this.T = this.R;
                        this.U = this.S;
                        this.k0 = this.i0;
                        this.l0 = this.j0;
                        VelocityTracker velocityTracker4 = this.o0;
                        if (velocityTracker4 == null) {
                            this.o0 = VelocityTracker.obtain();
                        } else {
                            velocityTracker4.clear();
                        }
                        this.o0.addMovement(motionEvent);
                    }
                    removeCallbacks(a59Var);
                    if (this.o1 > 0.5f) {
                        for (int i10 = 0; i10 < 3; i10++) {
                            rectFArr[i10].contains(x, y);
                        }
                    }
                    Q0();
                    if (this.o1 <= 0.5f) {
                        if (this.u7 || !m0(x, y, rectF6)) {
                            for (int i11 = 0; i11 < 3; i11++) {
                                if (rectFArr[i11].contains(x, y)) {
                                    i = i11;
                                    break;
                                }
                            }
                            i = -1;
                            if (i >= 0) {
                                long currentAnimationTimeMillis2 = AnimationUtils.currentAnimationTimeMillis();
                                long[] jArr = this.G9;
                                this.I9[i] = jArr[i] != 0 ? this.H9[i] * ((float) Math.exp((-(currentAnimationTimeMillis2 - r6)) / 180.0f)) : f;
                                jArr[i] = 0;
                                this.D9[i] = x;
                                this.E9[i] = y;
                                this.F9[i] = currentAnimationTimeMillis2;
                                this.A9 = i;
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
                            if (this.u7 || !m0(x, y, rectF6)) {
                                if (this.O0 && m0(x, y, rectF4)) {
                                    i = 9;
                                } else {
                                    if (this.j1 < 0.5f) {
                                        if (!this.z7 && m0(x, y, rectF3)) {
                                            i = 4;
                                        } else if (!this.z7 && m0(x, y, rectF2)) {
                                            i = 11;
                                        } else if (this.a && m0(x, y, rectF7)) {
                                            i = Math.max(0, Math.min(2, (int) ((x - rectF7.left) / (rectF7.width() / 3.0f)))) + 6;
                                        }
                                    }
                                    if (this.j1 > 0.5f && this.l1 == 2 && h0() && m0(x, y, rectF)) {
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
            this.V = z;
            if (this.j1 > 0.5f) {
                int f032 = f0();
                float M42 = x - (rectF8.left + pm.M(4.0f));
                float M52 = ((this.n1 + y) - (pm.M(4.0f) + rectF8.top)) - 0.0f;
                if (M42 >= 0.0f) {
                }
                if (width >= 0) {
                    this.Y7 = width;
                    this.a8 = AnimationUtils.currentAnimationTimeMillis();
                }
            }
            if (this.j1 > 0.5f) {
            }
            f = 0.0f;
            this.W = false;
            if (this.V) {
            }
            removeCallbacks(a59Var);
            if (this.o1 > 0.5f) {
            }
            Q0();
            if (this.o1 <= 0.5f) {
            }
        }
        return true;
    }

    public final void p(float f, float f2, float f3) {
        float M;
        float nextFloat;
        float f4;
        float e;
        int i = this.g1;
        if (i >= 320) {
            return;
        }
        this.g1 = i + 1;
        Random random = this.i1;
        float nextFloat2 = random.nextFloat();
        int i2 = nextFloat2 < 0.65f ? 0 : nextFloat2 < 0.9f ? 1 : 2;
        byte[] bArr = this.e1;
        bArr[i] = (byte) i2;
        this.f1[i] = false;
        this.Q0[i] = ((random.nextFloat() - 0.5f) * pm.M(4.0f)) + f;
        this.R0[i] = f2;
        byte b = bArr[i];
        if (b == 0) {
            M = pm.M(1.4f);
            nextFloat = random.nextFloat();
            f4 = 1.6f;
        } else {
            if (b == 1) {
                e = vp1.e(0.7f, random.nextFloat(), pm.O(0.7f));
                this.W0[i] = e;
                this.S0[i] = (random.nextFloat() * pm.M(80.0f)) + (-pm.M(30.0f));
                this.T0[i] = (-pm.M(50.0f)) - (random.nextFloat() * pm.M(100.0f));
                this.U0[i] = Math.max(0.05f, Math.min((random.nextFloat() * 0.2f) + 0.3f, f3));
                this.V0[i] = 0.0f;
                this.X0[i] = random.nextFloat() * 90.0f;
                this.Y0[i] = (random.nextFloat() - 0.5f) * 1080.0f;
            }
            M = pm.M(3.0f);
            nextFloat = random.nextFloat();
            f4 = 1.5f;
        }
        e = (nextFloat * pm.M(f4)) + M;
        this.W0[i] = e;
        this.S0[i] = (random.nextFloat() * pm.M(80.0f)) + (-pm.M(30.0f));
        this.T0[i] = (-pm.M(50.0f)) - (random.nextFloat() * pm.M(100.0f));
        this.U0[i] = Math.max(0.05f, Math.min((random.nextFloat() * 0.2f) + 0.3f, f3));
        this.V0[i] = 0.0f;
        this.X0[i] = random.nextFloat() * 90.0f;
        this.Y0[i] = (random.nextFloat() - 0.5f) * 1080.0f;
    }

    public final a79 p1() {
        if (this.j9 == null) {
            a79 a79Var = new a79(R.raw.ic_save_to_gallery, pm.M(28.0f), pm.M(28.0f));
            this.j9 = a79Var;
            a79Var.setColorFilter(new PorterDuffColorFilter(-1, PorterDuff.Mode.SRC_IN));
            this.j9.G(0);
            this.j9.N(this);
            this.j9.F(true);
        }
        return this.j9;
    }

    public final void q(float f, float f2, float f3, float f4, float f5, float f6, float f7, float f8, boolean z, boolean z2) {
        int i = this.g1;
        if (i >= 320) {
            return;
        }
        this.g1 = i + 1;
        this.e1[i] = z ? (byte) 1 : (byte) 0;
        this.f1[i] = true;
        this.Q0[i] = f;
        this.R0[i] = f2;
        this.S0[i] = f3;
        this.T0[i] = f4;
        this.Z0[i] = f;
        this.a1[i] = f2;
        this.b1[i] = f5;
        Random random = this.i1;
        this.c1[i] = z2 ? qp8.f(random, 3.0f, 4.0f) : 0.0f;
        this.d1[i] = random.nextFloat() * 6.2832f;
        this.W0[i] = f6;
        this.U0[i] = f7;
        this.V0[i] = 0.0f;
        this.X0[i] = f8;
        this.Y0[i] = 0.0f;
    }

    public final a79 q1() {
        if (this.h9 == null) {
            a79 a79Var = new a79(R.raw.star_premium_2, pm.M(27.0f), pm.M(27.0f));
            this.h9 = a79Var;
            a79Var.setColorFilter(new PorterDuffColorFilter(-1, PorterDuff.Mode.SRC_IN));
            this.h9.G(0);
            this.h9.N(this);
            this.h9.F(true);
        }
        return this.h9;
    }

    public final float r1(String str) {
        int indexOf = str.indexOf(10);
        TextPaint textPaint = this.G1;
        if (indexOf >= 0) {
            return Math.max(textPaint.measureText(str, 0, indexOf), textPaint.measureText(str, indexOf + 1, str.length()));
        }
        if (!s0(str)) {
            return textPaint.measureText(str);
        }
        float textSize = textPaint.getTextSize();
        TextPaint textPaint2 = this.D2;
        textPaint2.setTextSize(textSize);
        return textPaint.measureText(this.C2) + textPaint2.measureText(this.B2) + textPaint.measureText(this.A2);
    }

    public final boolean s0(String str) {
        return str != null && str.equals(this.z2);
    }

    public void setFeeStars(long j) {
        this.O0 = j > 0;
        String a0 = j > 0 ? rf6.a0(null, null, 2131746012, rf6.E(j, ',')) : "";
        int indexOf = a0.indexOf(9733);
        this.M0 = indexOf >= 0 ? a0.substring(0, indexOf) : "";
        if (indexOf >= 0) {
            a0 = a0.substring(indexOf + 1);
        }
        this.N0 = a0;
        if (!this.O0 && this.z0) {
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
            this.y0 = null;
        } else {
            Utilities.e.b(new uo3(str, new z49(this, str, (byte) 1)));
        }
    }

    public void setGiftsOwner(long j) {
        if (this.A1 == j) {
            return;
        }
        this.A1 = j;
        c0b c0bVar = this.n2;
        if (c0bVar != null) {
            c0bVar.f();
        }
        c0b c0bVar2 = new c0b(this.b, j, false);
        this.n2 = c0bVar2;
        c0bVar2.g = 776;
        c0bVar2.e = true;
        c0bVar2.k(true);
        y0();
    }

    public void setImmediateOnOpen(boolean z) {
        this.e2 = z;
    }

    public void setInstantTheme(boolean z) {
        this.k2 = z;
    }

    public void setLinkExpires(long j) {
        long j2 = this.Q2;
        if (j2 == j) {
            return;
        }
        if (j2 != 0 && j != 0) {
            i0();
        }
        this.Q2 = j;
        this.X2 = -1L;
        invalidate();
    }

    public void setOnPicksChanged(Runnable runnable) {
        this.i2 = runnable;
    }

    public void setReveal(float f) {
        float f2;
        float round;
        float sin;
        this.Z4 = f;
        if (this.c5) {
            double d = f * 0.86d;
            if (f >= 1.0f) {
                sin = 1.0f;
            } else {
                double d2 = 4.417382225408931d * d;
                sin = (float) (1.0d - (((Math.sin(d2) * 2.0647416048350564d) + Math.cos(d2)) * Math.exp((-9.120752865260691d) * d)));
            }
            float l = Utilities.l((f - 0.85f) / 0.15f);
            f2 = of4.A(1.0f, sin, loa.B(l, 2.0f, 3.0f, l * l), sin);
        } else {
            float f3 = 1.0f - f;
            f2 = 1.0f - (f3 * f3);
        }
        this.d5 = f2;
        boolean z = f < 1.0f;
        if (z) {
            round = Math.round((1.0f - f2) * pm.M(64.0f));
        } else {
            this.b5 = true;
            round = 0.0f;
        }
        setTranslationY(round);
        setAlpha(z ? this.c5 ? Utilities.l(f2 / 0.35f) : Utilities.l(f2) : 1.0f);
        if (getParent() instanceof View) {
            ((View) getParent()).setBackgroundColor(z ? a(f2, TLObject.FLAG_30) : 0);
        }
        float f4 = -1.0f;
        if (!z) {
            this.z3 = -1.0f;
        }
        if (z && this.c5) {
            f4 = Utilities.l(f2);
        }
        this.w0.D = f4;
        int i = z ? 2 : 0;
        if (getLayerType() != i) {
            setLayerType(i, null);
        }
        invalidate();
    }

    public void setRevealOpening(boolean z) {
        this.c5 = z;
    }

    public void setScanHidden(boolean z) {
        if (this.u7 != z) {
            this.u7 = z;
            invalidate();
        }
    }

    public void setTemporaryLink(boolean z) {
        if (this.L2 == z) {
            return;
        }
        this.L2 = z;
        if (!this.R2) {
            float f = z ? 1.0f : 0.0f;
            this.O2 = f;
            this.M2 = f;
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
        this.C0 = z;
    }

    public final int t0() {
        int i = this.H6;
        SparseIntArray sparseIntArray = this.G6;
        if (i != 1) {
            sparseIntArray.clear();
            this.H6 = 1;
        }
        f59 f59Var = this.n;
        int i2 = f59Var != null ? f59Var.b : 0;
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
        if (this.z0) {
            if (this.A0) {
                int ceil = (int) Math.ceil((this.E0 ? 60000L : Math.max(0L, this.D0 - System.currentTimeMillis())) / 1000.0d);
                if (ceil == this.K2 && this.J2 != null) {
                    return;
                }
                this.K2 = ceil;
                str = rf6.M0(2131746021, null) + " · " + rf6.a0(null, null, 2131746022, String.format(Locale.US, "%d:%02d", Integer.valueOf(ceil / 60), Integer.valueOf(ceil % 60)));
            } else {
                str = rf6.M0(2131746021, null) + " · " + rf6.M0(2131746014, null);
                this.K2 = -1;
            }
            if (str.equals(this.J2)) {
                return;
            }
            this.J2 = str;
            this.P0.t(str, z, true);
        }
    }

    @Override // android.view.View
    public final boolean verifyDrawable(Drawable drawable) {
        a79 a79Var;
        return (drawable instanceof RippleDrawable) || drawable == this.P0 || drawable == this.c2 || ((a79Var = this.u8) != null && drawable == a79Var) || super.verifyDrawable(drawable);
    }

    public final Drawable w(int i) {
        return getContext().getResources().getDrawable(i).mutate();
    }

    public final float w1(float f, float f2, int i, int i2) {
        float f3 = this.x;
        double max = Math.max(f3, i - f3);
        float f4 = this.y;
        return (((1.0f - ((float) Math.pow(1.0f - Utilities.l(((float) Math.hypot(f - this.x, f2 - this.y)) / (((float) Math.hypot(max, Math.max(f4, i2 - f4))) + pm.M(60.0f))), 0.4166666567325592d))) * 600.0f) / 1000.0f) - 0.03f;
    }

    public final void y(Canvas canvas, Bitmap bitmap) {
        float f = this.p3;
        float f2 = (-f) / 2.0f;
        float width = (bitmap.getWidth() - 0.5f) * f;
        float height = (bitmap.getHeight() - 0.5f) * f;
        RectF rectF = this.o3;
        rectF.set(f2, f2, width, height);
        canvas.drawBitmap(bitmap, (Rect) null, rectF, this.l3);
    }

    public final void y0() {
        int i;
        c0b c0bVar = this.n2;
        if (c0bVar == null) {
            return;
        }
        e59 e59Var = this.J;
        byte b = e59Var.a;
        ArrayList arrayList = this.z1;
        long j = (b != 2 || (i = e59Var.q) < 0 || i >= arrayList.size()) ? 0L : ((nxc) arrayList.get(this.J.q)).id;
        nxc nxcVar = j != 0 ? (nxc) arrayList.get(this.J.q) : null;
        arrayList.clear();
        HashMap hashMap = this.C1;
        hashMap.clear();
        ArrayList arrayList2 = c0bVar.l;
        int size = arrayList2.size();
        int i2 = 0;
        int i3 = 0;
        while (i3 < size) {
            Object obj = arrayList2.get(i3);
            i3++;
            etc etcVar = (etc) obj;
            fwc fwcVar = etcVar.gift;
            if ((fwcVar instanceof nxc) && !etcVar.refunded) {
                nxc nxcVar2 = (nxc) fwcVar;
                if (!nxcVar2.burned) {
                    arrayList.add(nxcVar2);
                    hashMap.put(Long.valueOf(etcVar.gift.id), Long.valueOf(etcVar.saved_id));
                }
            }
        }
        if (nxcVar != null) {
            int i4 = 0;
            while (true) {
                if (i4 >= arrayList.size()) {
                    i4 = -1;
                    break;
                } else if (((nxc) arrayList.get(i4)).id == j) {
                    break;
                } else {
                    i4++;
                }
            }
            if (i4 < 0) {
                arrayList.add(0, nxcVar);
            } else {
                i2 = i4;
            }
            this.J.q = i2;
            this.U7 = i2;
        }
        boolean z = c0bVar.j;
        this.B1 = z;
        if (!z && !c0bVar.i) {
            c0bVar.a();
        }
        if (!arrayList.isEmpty() && !this.q2) {
            this.q2 = true;
            a59 a59Var = this.p2;
            removeCallbacks(a59Var);
            postDelayed(a59Var, 900L);
        }
        invalidate();
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:135:0x04b9  */
    /* JADX WARN: Removed duplicated region for block: B:140:0x04eb  */
    /* JADX WARN: Removed duplicated region for block: B:146:0x0545  */
    /* JADX WARN: Removed duplicated region for block: B:154:0x058c A[EDGE_INSN: B:154:0x058c->B:155:0x058c BREAK  A[LOOP:3: B:144:0x052f->B:151:0x0558], SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:157:0x0590  */
    /* JADX WARN: Removed duplicated region for block: B:160:0x05ac  */
    /* JADX WARN: Removed duplicated region for block: B:165:0x05c1  */
    /* JADX WARN: Removed duplicated region for block: B:172:0x05de  */
    /* JADX WARN: Removed duplicated region for block: B:175:0x062b  */
    /* JADX WARN: Removed duplicated region for block: B:178:0x0643  */
    /* JADX WARN: Removed duplicated region for block: B:208:0x0751  */
    /* JADX WARN: Removed duplicated region for block: B:222:0x07c9  */
    /* JADX WARN: Removed duplicated region for block: B:245:0x088c  */
    /* JADX WARN: Removed duplicated region for block: B:248:0x08cc  */
    /* JADX WARN: Removed duplicated region for block: B:255:0x08ec A[ADDED_TO_REGION] */
    /* JADX WARN: Removed duplicated region for block: B:258:0x08f9  */
    /* JADX WARN: Removed duplicated region for block: B:264:0x09ed  */
    /* JADX WARN: Removed duplicated region for block: B:270:? A[ADDED_TO_REGION, RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:273:0x0916  */
    /* JADX WARN: Removed duplicated region for block: B:295:0x09d1  */
    /* JADX WARN: Removed duplicated region for block: B:299:0x09dc  */
    /* JADX WARN: Removed duplicated region for block: B:301:0x09de  */
    /* JADX WARN: Removed duplicated region for block: B:304:0x09cc  */
    /* JADX WARN: Removed duplicated region for block: B:305:0x0911  */
    /* JADX WARN: Removed duplicated region for block: B:314:0x062e  */
    /* JADX WARN: Removed duplicated region for block: B:315:0x0618  */
    /* JADX WARN: Removed duplicated region for block: B:318:0x0348  */
    /* JADX WARN: Removed duplicated region for block: B:320:0x02c0  */
    /* JADX WARN: Removed duplicated region for block: B:321:0x02a1  */
    /* JADX WARN: Removed duplicated region for block: B:68:0x029d  */
    /* JADX WARN: Removed duplicated region for block: B:71:0x02a7  */
    /* JADX WARN: Removed duplicated region for block: B:79:0x033a  */
    /* JADX WARN: Removed duplicated region for block: B:82:0x034f  */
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
        e59 e59Var;
        boolean z2;
        e59 e59Var2;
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
        h59 h59Var = this;
        boolean z6 = (h59Var.s >= 1.0f || h59Var.r == null || h59Var.n == null) ? false : true;
        if (h59Var.n == null || i <= 0 || i2 <= 0) {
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
            Bitmap bitmap2 = h59Var.i3;
            Paint paint = h59Var.m3;
            if (bitmap2 != null && bitmap2.getWidth() == ceil3 && h59Var.i3.getHeight() == ceil4) {
                f6 = 2.0f;
            } else {
                Bitmap.Config config = Bitmap.Config.ARGB_8888;
                f6 = 2.0f;
                h59Var.i3 = Bitmap.createBitmap(ceil3, ceil4, config);
                h59Var.j3 = Bitmap.createBitmap(ceil3, ceil4, config);
                Bitmap bitmap3 = h59Var.i3;
                Shader.TileMode tileMode = Shader.TileMode.CLAMP;
                BitmapShader bitmapShader = new BitmapShader(bitmap3, tileMode, tileMode);
                h59Var.k3 = bitmapShader;
                paint.setShader(bitmapShader);
                h59Var.q3 = false;
            }
            h59Var.p3 = max;
            h59Var.M0(0, z6 ? h59Var.r : h59Var.n, i, i2);
            h59Var.r3 = false;
            int[] iArr = h59Var.v3;
            float[] fArr4 = h59Var.x3;
            if (z6) {
                h59Var.M0(1, h59Var.n, i, i2);
                float x1 = x1(h59Var.s);
                float f33 = h59Var.x;
                b = 1;
                double max2 = Math.max(f33, f31 - f33);
                i6 = 0;
                float f34 = h59Var.y;
                float hypot = (((float) Math.hypot(max2, Math.max(f34, f32 - f34))) + pm.M(60.0f)) * x1;
                fArr4[0] = h59Var.x;
                fArr4[1] = h59Var.y;
                fArr4[2] = hypot;
                boolean z7 = hypot > ((float) pm.M(4.0f));
                h59Var.r3 = z7;
                if (z7) {
                    float Y1 = pm.Y1(x1, pm.M(90.0f), pm.M(56.0f));
                    float l = Utilities.l((1.0f - h59Var.s) * 1.6f) * 0.38f;
                    float max3 = Math.max(0.0f, hypot - Y1) / hypot;
                    float M = pm.M(8.0f) + hypot;
                    fArr4[3] = max3 * hypot;
                    fArr4[4] = pm.V1(max3, 1.0f, 0.45f) * hypot;
                    fArr4[5] = pm.V1(max3, 1.0f, 0.82f) * hypot;
                    fArr4[6] = hypot - (0.004f * M);
                    fArr4[7] = hypot + pm.M(3.0f);
                    fArr4[8] = M;
                    fArr4[9] = 0.0f;
                    fArr4[10] = l * 0.2f;
                    fArr4[11] = l * 0.6f;
                    fArr4[12] = l;
                    fArr4[13] = l * 0.4f;
                    fArr4[14] = 0.0f;
                    iArr[6] = r39.k(0.55f, h59Var.n.b, -1);
                }
            } else {
                i6 = 0;
                b = 1;
            }
            byte b2 = z6 ? (byte) 2 : b;
            boolean z8 = h59Var.q3;
            float[] fArr5 = h59Var.y3;
            int[] iArr2 = h59Var.w3;
            float[] fArr6 = h59Var.u3;
            float[] fArr7 = h59Var.t3;
            if (z8 && b2 == h59Var.s3 && Arrays.equals(fArr7, fArr6) && Arrays.equals(iArr, iArr2) && (!z6 || Arrays.equals(fArr4, fArr5))) {
                f2 = 1.0f;
            } else {
                f2 = 1.0f;
                Utilities.generateQrBackdrop(h59Var.i3, h59Var.r3 ? h59Var.j3 : null, max, b2, h59Var.t3, h59Var.v3, h59Var.x3);
                max = max;
                int i7 = i6;
                System.arraycopy(fArr7, i7, fArr6, i7, fArr7.length);
                System.arraycopy(iArr, i7, iArr2, i7, iArr.length);
                System.arraycopy(fArr4, i7, fArr5, i7, fArr4.length);
                h59Var.s3 = b2;
                h59Var.q3 = b;
            }
            if (h59Var.Z4 < f2) {
                if (h59Var.z3 < 0.0f && h59Var.isAttachedToWindow()) {
                    h59Var.z3 = rz.t(h59Var);
                }
                if (h59Var.z3 > 0.0f) {
                    Matrix matrix = h59Var.n3;
                    matrix.setScale(max, max);
                    float f35 = (-max) / f6;
                    matrix.postTranslate(f35, f35);
                    h59Var.k3.setLocalMatrix(matrix);
                    float f36 = h59Var.z3;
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
            h59Var.y(canvas2, h59Var.i3);
        }
        long currentAnimationTimeMillis = AnimationUtils.currentAnimationTimeMillis();
        float f37 = (currentAnimationTimeMillis - h59Var.H) / 1000.0f;
        h59Var.F3 = f37;
        float f38 = h59Var.Y3;
        float z9 = f38 < f4 ? f4 : loa.z(f37, f38, 0.05f, f4);
        float f39 = h59Var.F3;
        h59Var.Y3 = f39;
        if (h59Var.V || h59Var.a0 || h59Var.b0) {
            h59Var.Z3 = f39 + 0.25f;
        } else if (f39 >= h59Var.Z3) {
            f8 = f2;
            float f40 = h59Var.X3;
            float f41 = f8 >= f40 ? 0.07f : f7;
            if (z9 <= f4) {
                f11 = 0.05f;
                float f42 = (-z9) / f41;
                f9 = 1000.0f;
                f10 = z9;
                f40 = of4.A(f2, (float) Math.exp(f42), f8 - f40, f40);
                h59Var.X3 = f40;
            } else {
                f9 = 1000.0f;
                f10 = z9;
                f11 = 0.05f;
            }
            float f43 = f10 * f40;
            float f44 = h59Var.W3 + f43;
            h59Var.W3 = f44;
            float f45 = h59Var.F3;
            if (h59Var.Q >= f4 || f43 <= f4) {
                f12 = f3;
                f13 = 0.016f;
            } else {
                float f46 = f44 - (f43 / f6);
                f13 = 0.016f;
                double sin = (((float) Math.sin((f46 * 0.016f) + 1.0f)) * f5) + ((((float) Math.sin(0.025f * f46)) * 1.2f) - 2.1375256f);
                f12 = f3;
                h59Var.O = c50.y(((float) Math.cos(sin)) * 6.2f, pm.M(1.0f), f43, h59Var.O);
                h59Var.P = c50.y(((float) Math.sin(sin)) * 6.2f, pm.M(1.0f), f43, h59Var.P);
            }
            float f47 = h59Var.Q;
            min = f47 < f4 ? Math.min(0.033f, Math.max(f4, f45 - f47)) : f4;
            h59Var.Q = f45;
            if (min > f4) {
                d59 d59Var = h59Var.V3;
                int i8 = d59Var.m;
                int[] iArr3 = d59Var.l;
                if (i8 > 0) {
                    float f48 = min / f6;
                    int i9 = 0;
                    boolean z10 = false;
                    while (i9 < 2) {
                        float[] fArr8 = d59Var.c;
                        float[] fArr9 = d59Var.j;
                        float[] fArr10 = d59Var.i;
                        float f49 = f;
                        float[] fArr11 = d59Var.h;
                        float f50 = f4;
                        float[] fArr12 = d59Var.g;
                        long j2 = currentAnimationTimeMillis;
                        float[] fArr13 = d59Var.f;
                        float[] fArr14 = d59Var.e;
                        float[] fArr15 = d59Var.d;
                        boolean z11 = false;
                        for (int i10 = 0; i10 < d59Var.m; i10++) {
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
                                z11 = true;
                            }
                        }
                        z10 |= z11;
                        i9++;
                        f = f49;
                        currentAnimationTimeMillis = j2;
                        f4 = f50;
                    }
                    j = currentAnimationTimeMillis;
                    f14 = f4;
                    f15 = f;
                    if (!z10 && (h59Var.s >= 1.0f || h59Var.r == null)) {
                        for (int i12 = 0; i12 < d59Var.m; i12++) {
                            d59Var.b[iArr3[i12]] = false;
                        }
                        d59Var.m = 0;
                    }
                    if (h59Var.a0) {
                        float f60 = (j - h59Var.c0) / f9;
                        float exp = (1.0f - ((float) Math.exp((-f60) / 0.35f))) * 0.35f;
                        h59Var.R = (h59Var.g0 * exp) + h59Var.e0;
                        h59Var.S = (h59Var.h0 * exp) + h59Var.f0;
                        if (f60 > 2.8f) {
                            h59Var.a0 = false;
                        }
                    }
                    if (h59Var.b0) {
                        float f61 = (j - h59Var.d0) / f9;
                        float cos = (float) (Math.cos((f61 * 6.283185307179586d) / 0.8500000238418579d) * Math.exp((-f61) / 0.22f));
                        h59Var.i0 = h59Var.m0 * cos;
                        h59Var.j0 = h59Var.n0 * cos;
                        if (f61 > 1.6f) {
                            h59Var.b0 = false;
                            float f62 = f14;
                            h59Var.j0 = f62;
                            h59Var.i0 = f62;
                        }
                    }
                    fArr = oqg.b;
                    f16 = fArr[27] / 100.0f;
                    while (true) {
                        f17 = h59Var.F3;
                        f18 = h59Var.P3;
                        f19 = h59Var.Q3;
                        f20 = f18 + f19;
                        f21 = 1.5f;
                        if (f17 < f20) {
                            break;
                        }
                        h59Var.P3 = f20;
                        float f63 = fArr[25] + f15;
                        float f64 = fArr[26];
                        e59 e59Var3 = h59Var.J;
                        if (e59Var3 == null || e59Var3.a != 1) {
                            f21 = 1.0f;
                        }
                        h59Var.Q3 = Math.max(f63, (h59Var.i1.nextFloat() * 0.8f * f16) + (f64 * f21));
                        double radians = Math.toRadians(((r7.nextFloat() - 0.5f) * 12.0f * f16) + fArr[24]);
                        h59Var.R3 = (float) Math.cos(radians);
                        h59Var.S3 = (float) Math.sin(radians);
                    }
                    if (!h59Var.N3) {
                        h59Var.N3 = true;
                        f18 = (fArr[51] / f9) + f17 + 1.5f;
                        h59Var.P3 = f18;
                        h59Var.Q3 = f9;
                        f19 = 1000.0f;
                    }
                    f22 = fArr[25];
                    if (f17 >= f18 + f22 && f19 > 999.0f) {
                        h59Var.Q3 = fArr[26];
                    }
                    float f65 = (f17 - f18) / f22;
                    h59Var.I3 = h59Var.Z4 < 1.0f && f65 >= 0.0f && f65 < 1.0f;
                    h59Var.H3 = pm.O(fArr[23]);
                    if (h59Var.I3) {
                        f23 = 0.35f;
                        fArr2 = fArr;
                        float cos2 = 0.5f - (((float) Math.cos(f65 * 3.141592653589793d)) * 0.5f);
                        i3 = i;
                        float A = (h59Var.H3 * f12) + c50.A(Math.abs(h59Var.S3), i2, Math.abs(h59Var.R3) * i3, f6);
                        h59Var.G3 = pm.V1(-A, A, cos2);
                        h59Var.O3 = 1.0f;
                    } else {
                        i3 = i;
                        f23 = 0.35f;
                        fArr2 = fArr;
                    }
                    long nanoTime = System.nanoTime();
                    float min2 = h59Var.d7 == 0 ? f13 : Math.min(0.1f, (nanoTime - r6) / 1.0E9f);
                    h59Var.d7 = nanoTime;
                    if (fArr2[15] >= 0.5f || h59Var.Z4 < 1.0f) {
                        f24 = f23;
                        f25 = 100.0f;
                        fArr3 = fArr2;
                        f26 = 12.0f;
                        f27 = 0.0f;
                        h59Var.Z6 = 0.0f;
                    } else {
                        float max4 = 30.0f / Math.max(1.0f, fArr2[16]);
                        float max5 = Math.max(-1.0f, Math.min(1.0f, h59Var.O6 * max4));
                        f24 = f23;
                        float max6 = Math.max(-1.0f, Math.min(1.0f, h59Var.P6 * max4));
                        if (!h59Var.e7) {
                            h59Var.a7 = max5;
                            h59Var.b7 = max6;
                            h59Var.e7 = true;
                        }
                        fArr3 = fArr2;
                        f25 = 100.0f;
                        f26 = 12.0f;
                        float hypot2 = ((float) Math.hypot(max5 - h59Var.a7, max6 - h59Var.b7)) / min2;
                        h59Var.a7 = max5;
                        h59Var.b7 = max6;
                        long currentAnimationTimeMillis2 = AnimationUtils.currentAnimationTimeMillis();
                        if (hypot2 > 0.15f) {
                            h59Var.c7 = currentAnimationTimeMillis2;
                        }
                        boolean z12 = currentAnimationTimeMillis2 - h59Var.c7 < 1500;
                        float A2 = loa.A(max6, -h59Var.S3, max5 * (-h59Var.R3), c50.A(Math.abs(h59Var.S3), i2, Math.abs(h59Var.R3) * i3, 2.0f) + h59Var.H3);
                        if (h59Var.Z6 <= 0.001f) {
                            h59Var.Y6 = A2;
                        }
                        float f66 = h59Var.Y6;
                        h59Var.Y6 = of4.A(1.0f, (float) Math.exp((-min2) / 0.1f), A2 - f66, f66);
                        float f67 = h59Var.Z6;
                        float d = z12 ? dd8.d(min2, f15, f67, 1.0f) : vp1.v(min2, f5, f67, 0.0f);
                        h59Var.Z6 = d;
                        if (d > 0.001f) {
                            float B = loa.B(d, 2.0f, f12, d * d);
                            if (h59Var.I3) {
                                h59Var.G3 = pm.V1(h59Var.G3, h59Var.Y6, B);
                                h59Var.O3 = pm.V1(h59Var.O3, 1.0f, B);
                            } else {
                                h59Var.G3 = h59Var.Y6;
                                h59Var.O3 = B;
                            }
                            h59Var.I3 = true;
                            if (h59Var.Z6 >= 0.999f) {
                                h59Var.P3 = h59Var.F3;
                            }
                        }
                        f27 = 0.0f;
                    }
                    if (h59Var.I3 && h59Var.J.a != 0) {
                        f28 = fArr3[46] / f25;
                        if (f28 > f27 && i3 > 0 && i2 > 0) {
                            float M2 = pm.M(f26);
                            float f68 = i3;
                            ceil = ((int) Math.ceil(f68 / M2)) + 1;
                            float f69 = i2;
                            ceil2 = ((int) Math.ceil(f69 / M2)) + 1;
                            bitmap = h59Var.J3;
                            if (bitmap != null || bitmap.getWidth() != ceil || h59Var.J3.getHeight() != ceil2) {
                                h59Var.J3 = Bitmap.createBitmap(ceil, ceil2, Bitmap.Config.ARGB_8888);
                                h59Var.K3 = new int[ceil * ceil2];
                            }
                            float max7 = Math.max(1.0f, fArr3[45]);
                            float f70 = fArr3[47] / f25;
                            float f71 = f28 * 0.0275f;
                            float M3 = pm.M(130.0f);
                            float f72 = h59Var.F3 * 0.12f;
                            i5 = 0;
                            z5 = false;
                            while (i5 < ceil2) {
                                float f73 = f71;
                                int i13 = 0;
                                while (true) {
                                    f29 = f72;
                                    if (i13 < ceil) {
                                        float f74 = i13 * M2;
                                        int i14 = i13;
                                        float f75 = i5 * M2;
                                        h59Var.c1(f74, f75, i3, i2);
                                        float f76 = h59Var.x4 / max7;
                                        if (f76 >= 3.5f || f76 <= -3.5f) {
                                            f30 = 0.0f;
                                        } else {
                                            float exp2 = ((float) Math.exp((-0.5f) * f76 * f76)) * h59Var.y4;
                                            if (f70 > 0.0f) {
                                                float A3 = c50.A(f75 - (f69 / 2.0f), h59Var.R3, (f74 - (f68 / 2.0f)) * (-h59Var.S3), M3);
                                                exp2 = ((((((u1(((A3 * 2.3f) - (1.7f * f29)) + 11.3f) * f24) + (u1(A3 + f29) * 0.65f)) * 2.0f) - 1.0f) * f70) + 1.0f) * exp2;
                                            }
                                            f30 = exp2;
                                        }
                                        int max8 = Math.max(0, Math.min(ws7.d4, Math.round(255.0f * f73 * f30)));
                                        if (max8 > 0) {
                                            z5 = true;
                                        }
                                        h59Var.K3[(i5 * ceil) + i14] = (max8 << 24) | 16777215;
                                        i13 = i14 + 1;
                                        i3 = i;
                                        f72 = f29;
                                    }
                                }
                                i5++;
                                i3 = i;
                                f71 = f73;
                                f72 = f29;
                            }
                            z = false;
                            if (z5) {
                                h59Var.J3.setPixels(h59Var.K3, 0, ceil, 0, 0, ceil, ceil2);
                                float f77 = (-M2) / 2.0f;
                                float f78 = M2 / 2.0f;
                                float f79 = (ceil * M2) - f78;
                                float f80 = (ceil2 * M2) - f78;
                                RectF rectF = h59Var.M3;
                                rectF.set(f77, f77, f79, f80);
                                canvas2.drawBitmap(h59Var.J3, (Rect) null, rectF, h59Var.L3);
                            }
                            float f81 = (j - h59Var.L) / 1000.0f;
                            e59Var = h59Var.K;
                            if (e59Var != null) {
                                if (f81 < (h59Var.J.h ? 0.6f : 0.3f) + 0.135f + 0.315f) {
                                    z2 = true;
                                    if (!z2 || e59Var == null) {
                                        e59Var2 = e59Var;
                                    } else {
                                        h59Var.P0(e59Var);
                                        h59Var.K = null;
                                        e59Var2 = null;
                                    }
                                    if (z2) {
                                        i4 = i;
                                        z3 = true;
                                    } else {
                                        z3 = true;
                                        if (e59Var2.a == 1) {
                                            e59 e59Var4 = h59Var.J;
                                            if (e59Var4.a == 1) {
                                                h59Var.E(canvas2, i, i2, e59Var2, e59Var4, f81, false, false);
                                                if (z6 || !h59Var.r3) {
                                                    return;
                                                }
                                                h59Var.y(canvas2, h59Var.j3);
                                                return;
                                            }
                                        }
                                        i4 = i;
                                    }
                                    if (z2) {
                                        z4 = z;
                                    } else {
                                        e59 e59Var5 = h59Var.J;
                                        if (e59Var5.h) {
                                            if (h59Var.s >= 1.0f || h59Var.r == null) {
                                                h59Var.P0(e59Var2);
                                                h59Var.K = null;
                                                canvas2 = canvas;
                                                h59Var.F(canvas2, i, i2, h59Var.J, false, true, 100.0f);
                                                h59Var = this;
                                            } else {
                                                float f82 = h59Var.x;
                                                double max9 = Math.max(f82, i4 - f82);
                                                float f83 = h59Var.y;
                                                float x12 = x1(h59Var.s) * (((float) Math.hypot(max9, Math.max(f83, i2 - f83))) + pm.M(60.0f));
                                                h59Var.a4.rewind();
                                                h59Var.a4.addCircle(h59Var.x, h59Var.y, x12, Path.Direction.CW);
                                                canvas2.save();
                                                rz.f(canvas2, h59Var.a4);
                                                boolean z13 = z;
                                                h59Var.F(canvas2, i4, i2, h59Var.K, true, h59Var.J.a == 0 ? z3 : z, -1.0f);
                                                canvas2.restore();
                                                canvas2.save();
                                                canvas2.clipPath(h59Var.a4);
                                                h59Var.F(canvas2, i, i2, h59Var.J, false, h59Var.K.a == 0 ? z3 : z13, 100.0f);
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
                                        h59Var = this;
                                        h59Var.F(canvas, i, i2, e59Var2, true, e59Var5.a == 0 ? z3 : z4, f81);
                                        f81 = f81;
                                    }
                                    canvas2 = canvas;
                                    h59Var.F(canvas2, i, i2, h59Var.J, false, (z2 || h59Var.K.a == 0) ? z3 : z4, !z2 ? f81 : f25);
                                    if (z6) {
                                    }
                                }
                            }
                            z2 = z;
                            if (z2) {
                            }
                            e59Var2 = e59Var;
                            if (z2) {
                            }
                            if (z2) {
                            }
                            canvas2 = canvas;
                            h59Var.F(canvas2, i, i2, h59Var.J, false, (z2 || h59Var.K.a == 0) ? z3 : z4, !z2 ? f81 : f25);
                            if (z6) {
                            }
                        }
                    }
                    z = false;
                    float f812 = (j - h59Var.L) / 1000.0f;
                    e59Var = h59Var.K;
                    if (e59Var != null) {
                    }
                    z2 = z;
                    if (z2) {
                    }
                    e59Var2 = e59Var;
                    if (z2) {
                    }
                    if (z2) {
                    }
                    canvas2 = canvas;
                    h59Var.F(canvas2, i, i2, h59Var.J, false, (z2 || h59Var.K.a == 0) ? z3 : z4, !z2 ? f812 : f25);
                    if (z6) {
                    }
                }
            }
            j = currentAnimationTimeMillis;
            f14 = f4;
            f15 = f;
            if (h59Var.a0) {
            }
            if (h59Var.b0) {
            }
            fArr = oqg.b;
            f16 = fArr[27] / 100.0f;
            while (true) {
                f17 = h59Var.F3;
                f18 = h59Var.P3;
                f19 = h59Var.Q3;
                f20 = f18 + f19;
                f21 = 1.5f;
                if (f17 < f20) {
                }
                h59Var.Q3 = Math.max(f63, (h59Var.i1.nextFloat() * 0.8f * f16) + (f64 * f21));
                double radians2 = Math.toRadians(((r7.nextFloat() - 0.5f) * 12.0f * f16) + fArr[24]);
                h59Var.R3 = (float) Math.cos(radians2);
                h59Var.S3 = (float) Math.sin(radians2);
            }
            if (!h59Var.N3) {
            }
            f22 = fArr[25];
            if (f17 >= f18 + f22) {
                h59Var.Q3 = fArr[26];
            }
            float f652 = (f17 - f18) / f22;
            h59Var.I3 = h59Var.Z4 < 1.0f && f652 >= 0.0f && f652 < 1.0f;
            h59Var.H3 = pm.O(fArr[23]);
            if (h59Var.I3) {
            }
            long nanoTime2 = System.nanoTime();
            if (h59Var.d7 == 0) {
            }
            h59Var.d7 = nanoTime2;
            if (fArr2[15] >= 0.5f) {
            }
            f24 = f23;
            f25 = 100.0f;
            fArr3 = fArr2;
            f26 = 12.0f;
            f27 = 0.0f;
            h59Var.Z6 = 0.0f;
            if (h59Var.I3) {
                f28 = fArr3[46] / f25;
                if (f28 > f27) {
                    float M22 = pm.M(f26);
                    float f682 = i3;
                    ceil = ((int) Math.ceil(f682 / M22)) + 1;
                    float f692 = i2;
                    ceil2 = ((int) Math.ceil(f692 / M22)) + 1;
                    bitmap = h59Var.J3;
                    if (bitmap != null) {
                    }
                    h59Var.J3 = Bitmap.createBitmap(ceil, ceil2, Bitmap.Config.ARGB_8888);
                    h59Var.K3 = new int[ceil * ceil2];
                    float max72 = Math.max(1.0f, fArr3[45]);
                    float f702 = fArr3[47] / f25;
                    float f712 = f28 * 0.0275f;
                    float M32 = pm.M(130.0f);
                    float f722 = h59Var.F3 * 0.12f;
                    i5 = 0;
                    z5 = false;
                    while (i5 < ceil2) {
                    }
                    z = false;
                    if (z5) {
                    }
                    float f8122 = (j - h59Var.L) / 1000.0f;
                    e59Var = h59Var.K;
                    if (e59Var != null) {
                    }
                    z2 = z;
                    if (z2) {
                    }
                    e59Var2 = e59Var;
                    if (z2) {
                    }
                    if (z2) {
                    }
                    canvas2 = canvas;
                    h59Var.F(canvas2, i, i2, h59Var.J, false, (z2 || h59Var.K.a == 0) ? z3 : z4, !z2 ? f8122 : f25);
                    if (z6) {
                    }
                }
            }
            z = false;
            float f81222 = (j - h59Var.L) / 1000.0f;
            e59Var = h59Var.K;
            if (e59Var != null) {
            }
            z2 = z;
            if (z2) {
            }
            e59Var2 = e59Var;
            if (z2) {
            }
            if (z2) {
            }
            canvas2 = canvas;
            h59Var.F(canvas2, i, i2, h59Var.J, false, (z2 || h59Var.K.a == 0) ? z3 : z4, !z2 ? f81222 : f25);
            if (z6) {
            }
        }
        f8 = f4;
        float f402 = h59Var.X3;
        if (f8 >= f402) {
        }
        if (z9 <= f4) {
        }
        float f432 = f10 * f402;
        float f442 = h59Var.W3 + f432;
        h59Var.W3 = f442;
        float f452 = h59Var.F3;
        if (h59Var.Q >= f4) {
        }
        f12 = f3;
        f13 = 0.016f;
        float f472 = h59Var.Q;
        if (f472 < f4) {
        }
        h59Var.Q = f452;
        if (min > f4) {
        }
        j = currentAnimationTimeMillis;
        f14 = f4;
        f15 = f;
        if (h59Var.a0) {
        }
        if (h59Var.b0) {
        }
        fArr = oqg.b;
        f16 = fArr[27] / 100.0f;
        while (true) {
            f17 = h59Var.F3;
            f18 = h59Var.P3;
            f19 = h59Var.Q3;
            f20 = f18 + f19;
            f21 = 1.5f;
            if (f17 < f20) {
            }
            h59Var.Q3 = Math.max(f63, (h59Var.i1.nextFloat() * 0.8f * f16) + (f64 * f21));
            double radians22 = Math.toRadians(((r7.nextFloat() - 0.5f) * 12.0f * f16) + fArr[24]);
            h59Var.R3 = (float) Math.cos(radians22);
            h59Var.S3 = (float) Math.sin(radians22);
        }
        if (!h59Var.N3) {
        }
        f22 = fArr[25];
        if (f17 >= f18 + f22) {
        }
        float f6522 = (f17 - f18) / f22;
        h59Var.I3 = h59Var.Z4 < 1.0f && f6522 >= 0.0f && f6522 < 1.0f;
        h59Var.H3 = pm.O(fArr[23]);
        if (h59Var.I3) {
        }
        long nanoTime22 = System.nanoTime();
        if (h59Var.d7 == 0) {
        }
        h59Var.d7 = nanoTime22;
        if (fArr2[15] >= 0.5f) {
        }
        f24 = f23;
        f25 = 100.0f;
        fArr3 = fArr2;
        f26 = 12.0f;
        f27 = 0.0f;
        h59Var.Z6 = 0.0f;
        if (h59Var.I3) {
        }
        z = false;
        float f812222 = (j - h59Var.L) / 1000.0f;
        e59Var = h59Var.K;
        if (e59Var != null) {
        }
        z2 = z;
        if (z2) {
        }
        e59Var2 = e59Var;
        if (z2) {
        }
        if (z2) {
        }
        canvas2 = canvas;
        h59Var.F(canvas2, i, i2, h59Var.J, false, (z2 || h59Var.K.a == 0) ? z3 : z4, !z2 ? f812222 : f25);
        if (z6) {
        }
    }

    public final float z0() {
        float f;
        int f0;
        int M;
        int M2;
        float f2;
        float width = (getWidth() - (pm.M(10.0f) << 1)) - pm.M(8.0f);
        int i = this.l1;
        if (i != 0) {
            if (i == 1) {
                f = width / 6.0f;
                f2 = 0.0f;
            } else if (h0()) {
                f = 0.0f;
                f2 = 0.0f;
            } else {
                f = width / 3.0f;
                f0 = ((f0() + this.z1.size()) - 1) / f0();
                M = pm.M(4.0f) - pm.M(32.0f);
                M2 = pm.M(4.0f);
            }
            f0 = 0;
            return Math.max(0.0f, (((f0 * f) + f2) + pm.M(32.0f)) - b1());
        }
        f = width / 6.0f;
        f0 = (k41.b.length + 5) / 6;
        M = pm.M(4.0f) - pm.M(32.0f);
        M2 = pm.M(4.0f);
        f2 = M2 + M;
        return Math.max(0.0f, (((f0 * f) + f2) + pm.M(32.0f)) - b1());
    }
}
