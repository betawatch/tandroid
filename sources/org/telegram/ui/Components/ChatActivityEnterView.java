package org.telegram.ui.Components;

import android.animation.Animator;
import android.animation.AnimatorSet;
import android.animation.ObjectAnimator;
import android.animation.TimeInterpolator;
import android.animation.ValueAnimator;
import android.app.Activity;
import android.content.Context;
import android.content.SharedPreferences;
import android.content.res.Configuration;
import android.graphics.Bitmap;
import android.graphics.BlendMode;
import android.graphics.Canvas;
import android.graphics.Color;
import android.graphics.CornerPathEffect;
import android.graphics.LinearGradient;
import android.graphics.Matrix;
import android.graphics.Paint;
import android.graphics.Path;
import android.graphics.Point;
import android.graphics.PorterDuff;
import android.graphics.PorterDuffColorFilter;
import android.graphics.PorterDuffXfermode;
import android.graphics.Rect;
import android.graphics.RectF;
import android.graphics.Shader;
import android.graphics.drawable.Drawable;
import android.net.Uri;
import android.os.Build;
import android.os.Bundle;
import android.os.PowerManager;
import android.os.SystemClock;
import android.provider.Settings;
import android.text.Editable;
import android.text.Layout;
import android.text.Spannable;
import android.text.SpannableStringBuilder;
import android.text.Spanned;
import android.text.StaticLayout;
import android.text.TextPaint;
import android.text.TextUtils;
import android.text.TextWatcher;
import android.util.Property;
import android.util.SparseArray;
import android.view.Menu;
import android.view.MotionEvent;
import android.view.TextureView;
import android.view.View;
import android.view.ViewConfiguration;
import android.view.ViewGroup;
import android.view.ViewParent;
import android.view.ViewPropertyAnimator;
import android.view.accessibility.AccessibilityManager;
import android.view.animation.AnimationUtils;
import android.view.animation.DecelerateInterpolator;
import android.view.animation.LinearInterpolator;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.LinearLayout;
import j$.util.Objects;
import java.io.File;
import java.lang.ref.WeakReference;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Calendar;
import java.util.Collections;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.Locale;
import java.util.Set;
import java.util.TreeSet;
import org.telegram.messenger.ImageReceiver;
import org.telegram.messenger.MediaController;
import org.telegram.messenger.Utilities;
import org.telegram.messenger.beta.R;
import org.telegram.messenger.camera.CameraController;
import org.telegram.tgnet.ConnectionsManager;
import org.telegram.tgnet.SerializedData;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.tl.TL_keyboard;
import org.telegram.tgnet.tl.TL_stories;
import org.telegram.ui.ActionBar.ActionBarLayout;
import org.telegram.ui.ActionBar.ActionBarPopupWindow$ActionBarPopupWindowLayout;
import org.telegram.ui.ActionBar.AlertDialog$Builder;
import org.telegram.ui.Components.ChatActivityEnterView;
import org.telegram.ui.Dictation.DictationAsr;
import org.telegram.ui.LaunchActivity;
import org.telegram.ui.ProfileActivity;

/* compiled from: r8-map-id-8a87bc017eeed04af95ad51efb3f0d66cc2f812b0060092cdc6c3379da2ffb56 */
/* loaded from: classes2.dex */
public class ChatActivityEnterView extends FrameLayout implements uv7, yua, qcb, cnb, kc4, tie {
    public static long r9 = 0;
    public static float s9 = 0.0f;
    public static WeakReference t9 = null;
    public static WeakReference u9 = null;
    public static LinearGradient v9 = null;
    public static float w9 = Float.NaN;
    public static float x9;
    public static boolean y9;
    public static final h63 z9 = new h63(0.3d, 0.0d, 0.15d, 1.0d);
    public float A0;
    public boolean A1;
    public final ImageView A2;
    public boolean A3;
    public boolean A4;
    public in0 A5;
    public md A6;
    public final Paint A7;
    public final Paint A8;
    public boolean B0;
    public float B1;
    public dy1 B2;
    public boolean B3;
    public final g B4;
    public final egi B5;
    public er3 B6;
    private final Path B7;
    public float B8;
    public boolean C0;
    public float C1;
    public vx1 C2;
    public boolean C3;
    public final cp C4;
    public boolean C5;
    public int C6;
    private final Path C7;
    public final int[] C8;
    public boolean D0;
    public float D1;
    public boolean D2;
    public int D3;
    public final Paint D4;
    public az1 D5;
    public boolean D6;
    public final RectF D7;
    public boolean D8;
    public boolean E0;
    public int E1;
    public AnimatorSet E2;
    public boolean E3;
    public Drawable E4;
    public AnimatorSet E5;
    public boolean E6;
    public String E7;
    public final RectF E8;
    public final HashMap F0;
    public final SparseArray F1;
    public RecordCircle F2;
    public final int[] F3;
    public Drawable F4;
    public boolean F5;
    public ey1 F6;
    public long F7;
    public boolean F8;
    public boolean G0;
    public boolean G1;
    public l G2;
    public final Activity G3;
    public Drawable G4;
    public pa9 G5;
    public long G6;
    public boolean G7;
    public long G8;
    public float H;
    public boolean H0;
    public boolean H1;
    public final by1 H2;
    public final yv1 H3;
    public Drawable H4;
    public pa9 H5;
    public long H6;
    public boolean H7;
    public Paint H8;
    public float I;
    public uy1 I0;
    public long I1;
    public final Paint I2;
    public long I3;
    public Drawable I4;
    public ValueAnimator I5;
    public ym5 I6;
    public float I7;
    public Paint I8;
    public float J;
    public final f02 J0;
    public h63 J1;
    public byte J2;
    public boolean J3;
    public final RectF J4;
    public float J5;
    public boolean J6;
    public float J7;
    public boolean J8;
    public float K;
    public int K0;
    public long K1;
    public lw1 K2;
    public byte K3;
    public final Rect K4;
    public float K5;
    public final int[] K6;
    public float K7;
    public final ArrayList K8;
    public float L;
    public hx1 L0;
    public boolean L1;
    public int L2;
    public xa7 L3;
    public final Rect L4;
    public long L5;
    public final int[] L6;
    public float L7;
    public int L8;
    public float M;
    public final qca M0;
    public boolean M1;
    public fj9 M2;
    public xa7 M3;
    public Drawable M4;
    public int M5;
    public final RectF M6;
    public float M7;
    public int M8;
    public boolean N;
    public final cy1 N0;
    public kn0 N1;
    public Editable N2;
    public pv1 N3;
    public final wie N4;
    public float N5;
    public qq3 N6;
    public ValueAnimator N7;
    public boolean N8;
    public rzc O;
    public int O0;
    public in0 O1;
    public boolean O2;
    public xa7 O3;
    public final boolean O4;
    public r3b O5;
    public final RectF O6;
    public ValueAnimator O7;
    public boolean O8;
    public ym5 P;
    public vc7 P0;
    public in0 P1;
    public boolean P2;
    public j2d P3;
    public final ey1 P4;
    public float P5;
    public flf P6;
    public ValueAnimator P7;
    public p00 P8;
    public ym5 Q;
    public long Q0;
    public final Paint Q1;
    public boolean Q2;
    public boolean Q3;
    public final rx1 Q4;
    public long Q5;
    public final RectF Q6;
    public ValueAnimator Q7;
    public g16 Q8;
    public ym5 R;
    public py1 R0;
    public float R1;
    public xa7 R2;
    public yz1 R3;
    public final rx1 R4;
    public Bitmap R5;
    public String R6;
    public ValueAnimator R7;
    public float R8;
    public boolean S;
    public ActionBarPopupWindow$ActionBarPopupWindowLayout S0;
    public ValueAnimator S1;
    public boolean S2;
    public rz1 S3;
    public final rx1 S4;
    public float S5;
    public boolean S6;
    public long S7;
    public long S8;
    public boolean T;
    public final ImageView T0;
    public final int[] T1;
    public wrb T2;
    public TLRPC.TL_document T3;
    public final rx1 T4;
    public float T5;
    public boolean T6;
    public nbf T7;
    public int T8;
    public int U;
    public final ux1 U0;
    public final int[] U1;
    public tz1 U2;
    public String U3;
    public final rx1 U4;
    public float U5;
    public float U6;
    public n U7;
    public int U8;
    public j5 V;
    public final ImageView V0;
    public hlf V1;
    public vub V2;
    public xa7 V3;
    public boolean V4;
    public float V5;
    public ValueAnimator V6;
    public in0 V7;
    public xo6 V8;
    public boolean W;
    public vx1 W0;
    public boolean W1;
    public boolean W2;
    public daf W3;
    public long W4;
    public float W5;
    public byte W6;
    public final RectF W7;
    public long W8;
    public boolean X0;
    public float X1;
    public int X2;
    public boolean X3;
    public float X4;
    public float X5;
    public boolean X6;
    public final RectF X7;
    public float X8;
    public oz1 Y0;
    public ValueAnimator Y1;
    public boolean Y2;
    public boolean Y3;
    public float Y4;
    public float Y5;
    public int Y6;
    public final RectF Y7;
    public final Paint Y8;
    public AnimatorSet Z0;
    public final sd Z1;
    public boolean Z2;
    public boolean Z3;
    public float Z4;
    public float Z5;
    public final lw1 Z6;
    public final RectF Z7;
    public final LinearGradient Z8;
    public int a;
    public int a0;
    public boolean a1;
    public long a2;
    public boolean a3;
    public xa7 a4;
    public float a5;
    public boolean a6;
    public final ey1 a7;
    public final RectF a8;
    public final Matrix a9;
    public boolean b;
    public ib b0;
    public boolean b1;
    public boolean b2;
    public boolean b3;
    public TL_keyboard.KeyboardButtonProto b4;
    public float b5;
    public boolean b6;
    public ValueAnimator b7;
    public final Paint b8;
    public final sn b9;
    public a8 c;
    public hx1 c0;
    public h02 c1;
    public SlideTextView c2;
    public boolean c3;
    public boolean c4;
    public float c5;
    public final Paint c6;
    public boolean c7;
    public final int[] c8;
    public final sn c9;
    public LinearLayout d;
    public nj1 d0;
    public final a d1;
    public d02 d2;
    public boolean d3;
    public boolean d4;
    public float d5;
    public boolean d6;
    public pa9 d7;
    public final int[] d8;
    public l0g d9;
    public CharSequence e;
    public boolean e0;
    public boolean e1;
    public final zua e2;
    public xa7 e3;
    public boolean e4;
    public float e5;
    public final lw1 e6;
    public final float[] e7;
    public Drawable e8;
    public z02 e9;
    public String f;
    public NumberTextView f0;
    public final ay1 f1;
    public ViewGroup f2;
    public TLRPC.TL_replyKeyboardMarkup f3;
    public boolean f4;
    public float f5;
    public float f6;
    public final float[] f7;
    public ValueAnimator f8;
    public final lc4 f9;
    public int g0;
    public boolean g1;
    public int g2;
    public int g3;
    public int g4;
    public float g5;
    public float g6;
    public final int[] g7;
    public Bitmap g8;
    public final fo0 g9;
    public float h;
    public int h0;
    public a6 h1;
    public final oje h2;
    public boolean h3;
    public boolean h4;
    public float h5;
    public float h6;
    public boolean h7;
    public float h8;
    public final fo0 h9;
    public z53 i0;
    public sx1 i1;
    public ViewPropertyAnimator i2;
    public PowerManager.WakeLock i3;
    public boolean i4;
    public float i5;
    public float i6;
    public hx1 i7;
    public ValueAnimator i8;
    public final fo0 i9;
    public Runnable j0;
    public fy1 j1;
    public final vx1 j2;
    public AnimatorSet j3;
    public final ey1 j4;
    public boolean j5;
    public float j6;
    public uc j7;
    public final Paint j8;
    public float j9;
    public boolean k0;
    public sa9 k1;
    public final qd k2;
    public AnimatorSet k3;
    public final fh0 k4;
    public long k5;
    public boolean k6;
    public boolean k7;
    public final RectF k8;
    public float k9;
    public boolean l0;
    public fe9 l1;
    public final ImageView l2;
    public AnimatorSet l3;
    public final qy1 l4;
    public boolean l5;
    public boolean l6;
    public final lw1 l7;
    public final RectF l8;
    public float l9;
    public String m0;
    public mq3 m1;
    public final ImageView m2;
    public AnimatorSet m3;
    public final b m4;
    public boolean m5;
    public boolean m6;
    public final sn m7;
    public final Rect m8;
    public final int[] m9;
    public float n;
    public String n0;
    public boolean n1;
    public float n2;
    public byte n3;
    public final d n4;
    public int n5;
    public boolean n6;
    public final sn n7;
    private final Path n8;
    public final int[] n9;
    public dw1 o0;
    public boolean o1;
    public ImageView o2;
    public boolean o3;
    public final Paint o4;
    public long o5;
    public final Paint o6;
    public final ec o7;
    public ArrayList o8;
    public boolean o9;
    public ar0 p0;
    public boolean p1;
    public vx1 p2;
    public int p3;
    public boolean p4;
    public boolean p5;
    public float p6;
    public boolean p7;
    public boolean p8;
    public int p9;
    public sy1 q0;
    public boolean q1;
    public final sx1 q2;
    public int q3;
    public boolean q4;
    public ValueAnimator q5;
    public boolean q6;
    public boolean q7;
    public final Paint q8;
    public int q9;
    public float r;
    public zq0 r0;
    public boolean r1;
    public final sx1 r2;
    public boolean r3;
    public boolean r4;
    public final TextPaint r5;
    public final lw1 r6;
    public final so2[] r7;
    public final Rect r8;
    public float s;
    public boolean s0;
    public Drawable s1;
    public final sx1 s2;
    public int s3;
    public boolean s4;
    public final Paint s5;
    public a8 s6;
    public long s7;
    public final RectF s8;
    public fga t0;
    public final hx1 t1;
    public final ImageView t2;
    public final boolean t3;
    public AnimatorSet t4;
    public final Paint t5;
    public ArrayList t6;
    public byte t7;
    public pa9 t8;
    public ky1 u0;
    public ykf u1;
    public xr9 u2;
    public long u3;
    public float u4;
    private final Path u5;
    public boolean u6;
    public byte u7;
    public long u8;
    public lw1 v0;
    public boolean v1;
    public boolean v2;
    public float v3;
    public int v4;
    private final Path v5;
    public View v6;
    public final int[] v7;
    public boolean v8;
    public boolean w;
    public int w0;
    public boolean w1;
    public ylc w2;
    public float w3;
    public boolean w4;
    public final RectF w5;
    public boolean w6;
    public boolean w7;
    public Bitmap w8;
    public Runnable x;
    public int x0;
    public float x1;
    public cy1 x2;
    public boolean x3;
    public AnimatedArrowDrawable x4;
    public final int[] x5;
    public boolean x6;
    public final TextPaint x7;
    public long x8;
    public float y;
    public lw1 y0;
    public float y1;
    public View y2;
    public int y3;
    public boolean y4;
    public final int[] y5;
    public boolean y6;
    public final Paint y7;
    public final RectF y8;
    public ValueAnimator z0;
    public float z1;
    public lz1 z2;
    public boolean z3;
    public boolean z4;
    public in0 z5;
    public s25 z6;
    public final Paint z7;
    public final RectF z8;

    /* compiled from: r8-map-id-8a87bc017eeed04af95ad51efb3f0d66cc2f812b0060092cdc6c3379da2ffb56 */
    public class RecordCircle extends View {
        public int H;
        public final float I;
        public float J;
        public float K;
        public float L;
        public boolean M;
        public float N;
        public float O;
        public float P;
        public boolean Q;
        public boolean R;
        public boolean S;
        public boolean T;
        public float U;
        public float V;
        public float W;
        public float a;
        public float a0;
        public float b;
        public final Paint b0;
        public float c;
        private final Path c0;
        public long d;
        public final Paint d0;
        public float e;
        public final RectF e0;
        public float f;
        public final int[] f0;
        public final int[] g0;
        public final hm0 h;
        public final float[] h0;
        public final float[] i0;
        public final int[] j0;
        public float k0;
        public float l0;
        public long m0;
        public final hm0 n;
        public long n0;
        public float o0;
        public float p0;
        public final float r;
        public final float s;
        public final RectF w;
        public boolean x;
        public final m y;

        public RecordCircle(Context context) {
            super(context);
            hm0 hm0Var = new hm0(11, 360928);
            this.h = hm0Var;
            hm0 hm0Var2 = new hm0(12, 360928);
            this.n = hm0Var2;
            this.r = nm.O(41.0f);
            this.s = nm.M(30.0f);
            this.w = new RectF();
            this.L = 0.0f;
            this.M = true;
            this.b0 = new Paint(1);
            this.c0 = new Path();
            this.d0 = new Paint(1);
            this.e0 = new RectF();
            this.f0 = new int[2];
            this.g0 = new int[2];
            this.h0 = new float[5];
            this.i0 = new float[5];
            this.j0 = new int[2];
            this.o0 = 1.0f;
            this.p0 = -1.0f;
            m mVar = new m(this, this);
            this.y = mVar;
            fef.l(this, mVar);
            hm0Var.a = nm.M(47.0f);
            hm0Var.b = nm.M(55.0f);
            hm0Var.b();
            hm0Var2.a = nm.M(47.0f);
            hm0Var2.b = nm.M(55.0f);
            hm0Var2.b();
            float scaledTouchSlop = ViewConfiguration.get(context).getScaledTouchSlop();
            this.I = scaledTouchSlop * scaledTouchSlop;
            j();
        }

        public static float c(float f) {
            if (Float.isNaN(f) || f < 0.0f) {
                return 0.0f;
            }
            if (f > 1.0f) {
                return 1.0f;
            }
            return f;
        }

        public static float f(float f) {
            float i = Utilities.i(f, 1.0f, 0.0f);
            return i < 0.5f ? emb.C(i, 4.0f, i, i) : 1.0f - (((float) Math.pow((i * (-2.0f)) + 2.0f, 3.0d)) / 2.0f);
        }

        public static float g(float f) {
            float i = 1.0f - Utilities.i(f, 1.0f, 0.0f);
            return mq1.f(i, i, i, 1.0f);
        }

        public static float k(float f, float f2) {
            if (f <= 0.0f) {
                return 0.0f;
            }
            return (float) (Math.sin(f * 3.141592653589793d * 2.0d * f2) * Math.exp((-f) * 8.5d));
        }

        public final void a() {
            ChatActivityEnterView.this.l5 = true;
            this.p0 = -1.0f;
        }

        public final void b() {
            ChatActivityEnterView chatActivityEnterView = ChatActivityEnterView.this;
            wie wieVar = chatActivityEnterView.N4;
            if (chatActivityEnterView.G4 != null) {
                return;
            }
            Drawable mutate = getResources().getDrawable(R.drawable.input_mic_pressed).mutate();
            chatActivityEnterView.G4 = mutate;
            int i = aje.Nf;
            PorterDuff.Mode mode = PorterDuff.Mode.MULTIPLY;
            cke.x(this, mutate, i, wieVar, mode);
            Drawable mutate2 = getResources().getDrawable(R.drawable.input_video_pressed).mutate();
            chatActivityEnterView.H4 = mutate2;
            cke.x(this, mutate2, i, wieVar, mode);
            Drawable mutate3 = getResources().getDrawable(R.drawable.send_plane_24).mutate();
            chatActivityEnterView.I4 = mutate3;
            cke.x(this, mutate3, i, wieVar, mode);
            Drawable mutate4 = getResources().getDrawable(R.drawable.input_mic).mutate();
            chatActivityEnterView.E4 = mutate4;
            int i2 = aje.Fl;
            cke.x(this, mutate4, i2, wieVar, mode);
            Drawable mutate5 = getResources().getDrawable(R.drawable.input_video).mutate();
            chatActivityEnterView.F4 = mutate5;
            cke.x(this, mutate5, i2, wieVar, mode);
        }

        public final void d(Canvas canvas, Drawable drawable, Drawable drawable2, float f, int i) {
            ChatActivityEnterView chatActivityEnterView = ChatActivityEnterView.this;
            float f2 = drawable == chatActivityEnterView.I4 ? (this.k0 * 0.1f) + 1.0f : 1.0f;
            int save = f2 != 1.0f ? canvas.save() : -1;
            if (save >= 0) {
                canvas.scale(f2, f2, drawable.getBounds().exactCenterX(), drawable.getBounds().exactCenterY());
            }
            b();
            if (f == 0.0f || f == 1.0f || drawable2 == null) {
                boolean z = chatActivityEnterView.l5;
                a aVar = chatActivityEnterView.d1;
                if (z) {
                    float f3 = chatActivityEnterView.a5;
                    if (f3 == 1.0f) {
                        chatActivityEnterView.f1.setAlpha(1.0f);
                        if (aVar != null) {
                            aVar.setAlpha(1.0f);
                            aVar.setScaleX(1.0f);
                            aVar.setScaleY(1.0f);
                        }
                        setVisibility(8);
                    } else if (f3 < 1.0f) {
                        drawable.setAlpha(yv7.d4);
                        drawable.draw(canvas);
                    }
                } else {
                    drawable.setAlpha(i);
                    drawable.draw(canvas);
                }
            } else {
                int save2 = canvas.save();
                canvas.scale(f, f, drawable.getBounds().centerX(), drawable.getBounds().centerY());
                float f4 = i;
                drawable.setAlpha((int) (f4 * f));
                drawable.draw(canvas);
                canvas.restoreToCount(save2);
                int save3 = canvas.save();
                float f5 = 1.0f - f;
                canvas.scale(f5, f5, drawable.getBounds().centerX(), drawable.getBounds().centerY());
                drawable2.setAlpha((int) (f4 * f5));
                drawable2.draw(canvas);
                canvas.restoreToCount(save3);
            }
            if (save >= 0) {
                canvas.restoreToCount(save);
            }
        }

        @Override // android.view.View
        public final boolean dispatchHoverEvent(MotionEvent motionEvent) {
            return super.dispatchHoverEvent(motionEvent) || this.y.f(motionEvent);
        }

        public final void e(Canvas canvas, float f, float f2, float f3, Drawable drawable, Drawable drawable2) {
            float f4;
            float f5;
            boolean z;
            float f6;
            float cos;
            int[] iArr;
            int[] iArr2;
            float f7;
            float f8;
            Paint paint;
            Canvas canvas2;
            float f9;
            Paint paint2;
            float f10;
            float f11;
            float f12;
            ChatActivityEnterView chatActivityEnterView = ChatActivityEnterView.this;
            int[] iArr3 = chatActivityEnterView.U1;
            int[] iArr4 = chatActivityEnterView.T1;
            a aVar = chatActivityEnterView.d1;
            float f13 = chatActivityEnterView.g5;
            View view = (View) chatActivityEnterView.l1.getParent();
            float f14 = 0.0f;
            float f15 = 0.0f;
            while (view != null && view != getParent()) {
                f14 += view.getY();
                f15 += view.getX();
                view = view.getParent() instanceof View ? (View) view.getParent() : null;
            }
            float y = (chatActivityEnterView.l1.getY() + f14) - getY();
            float measuredHeight = chatActivityEnterView.l1.getMeasuredHeight() + y;
            float x = ((chatActivityEnterView.l1.getX() + f15) - getX()) + chatActivityEnterView.M;
            float x2 = (((chatActivityEnterView.l1.getX() + chatActivityEnterView.l1.getMeasuredWidth()) + f15) - getX()) - chatActivityEnterView.M;
            float min = Math.min(measuredHeight - y, nm.M(32.0f));
            float f16 = (y + measuredHeight) / 2.0f;
            float O = nm.O(19.0f);
            float[] fArr = this.h0;
            boolean L0 = chatActivityEnterView.L0(fArr);
            int[] iArr5 = this.f0;
            if (L0) {
                getLocationInWindow(iArr5);
                f4 = fArr[0] - iArr5[0];
                float f17 = fArr[1] - iArr5[1];
                O = fArr[2];
                f5 = f17;
                z = true;
            } else {
                if (aVar == null || aVar.getWidth() <= 0) {
                    f4 = f;
                    f5 = f2;
                } else {
                    getLocationInWindow(iArr5);
                    aVar.getLocationInWindow(this.g0);
                    f4 = ((aVar.getWidth() + (r9[0] - iArr5[0])) - nm.O(3.0f)) - O;
                    f5 = ((aVar.getHeight() + (r9[1] - iArr5[1])) - nm.O(3.0f)) - O;
                }
                z = false;
            }
            float f18 = f(f13 / 0.62f);
            float f19 = f13 - 0.5f;
            float max = 0.56f * Math.max(0.0f, f19);
            float k = k(max, 5.2f);
            float k2 = k(max - 0.02f, 4.4f);
            float f20 = ((0.07f * k * (1.0f - f(f19 / 0.32f))) + 1.0f) * nm.V1(f3, O, f18);
            float V1 = nm.V1(f, f4, f18);
            float V12 = nm.V1(f2, f5, f18);
            float g = g(f13 / 0.58f);
            float f21 = f13 / 0.5f;
            float B = emb.B(k2, 0.09f, 1.0f, nm.V1(Math.min(min, f20 * 1.1f) * 0.8f, min, g(f21)));
            float M = nm.M(16.0f);
            if (f13 < 0.5f) {
                f6 = B;
                cos = nm.V1(V1 - (f20 * 0.35f), x2 - M, g(f21));
            } else {
                f6 = B;
                cos = x2 - (M * ((float) (Math.cos(((max * 3.141592653589793d) * 2.0d) * 2.6d) * Math.exp((-max) * 13.0f))));
            }
            float V13 = nm.V1((V1 - (f20 * 0.35f)) - f6, x, f((f13 - 0.16f) / 0.6f)) - (nm.M(5.0f) * k2);
            float V14 = nm.V1(V12, f16, g);
            float min2 = Math.min(V13, cos - f6);
            float f22 = f6 / 2.0f;
            RectF rectF = this.e0;
            rectF.set(min2, V14 - f22, cos, V14 + f22);
            int f23 = ro2.f(f((f13 - 0.6f) / 0.4f), chatActivityEnterView.M0(aje.Of), chatActivityEnterView.M0(aje.Je));
            Paint paint3 = this.d0;
            paint3.setColor(f23);
            paint3.setAlpha((int) (this.H * 1.0f));
            this.c0.rewind();
            Path path = this.c0;
            Path.Direction direction = Path.Direction.CW;
            path.addCircle(V1, V12, f20, direction);
            float f24 = cos - f22;
            if (f13 < 0.5f) {
                paint = paint3;
                float max2 = Math.max(nm.O(0.6f), 0.85f * f22 * ((float) Math.pow(1.0d - Math.pow(f21, 1.4d), 1.2d)));
                Path path2 = this.c0;
                float f25 = V1 - f24;
                if (f25 <= 0.0f) {
                    iArr = iArr3;
                    iArr2 = iArr4;
                    f7 = V1;
                    f8 = V12;
                } else {
                    double i = (Utilities.i(1.0f - (((f25 - f22) - f20) / (f22 + f20)), 1.0f, 0.15f) * 45.0f) + 25.0f;
                    float radians = (float) Math.toRadians(i);
                    float radians2 = (float) Math.toRadians(i);
                    double d = radians;
                    float cos2 = (((float) Math.cos(d)) * f22) + f24;
                    float sin = V14 - (((float) Math.sin(d)) * f22);
                    f8 = V12;
                    float sin2 = (((float) Math.sin(d)) * f22) + V14;
                    double d2 = radians2;
                    float cos3 = V1 - (((float) Math.cos(d2)) * f20);
                    iArr2 = iArr4;
                    float sin3 = f8 - (((float) Math.sin(d2)) * f20);
                    f7 = V1;
                    float sin4 = (((float) Math.sin(d2)) * f20) + f8;
                    float f26 = (cos2 + cos3) / 2.0f;
                    float f27 = (V14 + f8) / 2.0f;
                    path2.moveTo(cos2, sin);
                    float f28 = f27 - max2;
                    iArr = iArr3;
                    path2.cubicTo(nm.V1(cos2, f26, 0.55f), nm.V1(sin, f28, 0.9f), nm.V1(f26, cos2, 0.3f), f28, f26, f28);
                    path2.cubicTo(nm.V1(f26, cos3, 0.3f), f28, nm.V1(cos3, f26, 0.55f), nm.V1(sin3, f28, 0.9f), cos3, sin3);
                    path2.lineTo(cos3, sin4);
                    float f29 = f27 + max2;
                    path2.cubicTo(nm.V1(cos3, f26, 0.55f), nm.V1(sin4, f29, 0.9f), nm.V1(f26, cos3, 0.3f), f29, f26, f29);
                    path2.cubicTo(nm.V1(f26, cos2, 0.3f), f29, nm.V1(cos2, f26, 0.55f), nm.V1(sin2, f29, 0.9f), cos2, sin2);
                    path2.close();
                }
            } else {
                iArr = iArr3;
                iArr2 = iArr4;
                f7 = V1;
                f8 = V12;
                paint = paint3;
            }
            boolean z2 = f13 >= 0.5f;
            RectF rectF2 = this.w;
            if (z2) {
                getLocationInWindow(iArr2);
                chatActivityEnterView.l1.getLocationInWindow(iArr);
                rectF2.set(rectF);
                rectF2.offset(r2[0] - r9[0], r2[1] - r9[1]);
                fe9 fe9Var = chatActivityEnterView.l1;
                float g2 = (g(f19 / 0.5f) * 0.65f) + 0.35f;
                fe9Var.T.set(rectF2);
                fe9Var.U = g2;
                fe9Var.invalidate();
            } else {
                this.c0.addRoundRect(rectF, f22, f22, direction);
                fe9 fe9Var2 = chatActivityEnterView.l1;
                fe9Var2.T.set(rectF);
                fe9Var2.U = -1.0f;
                fe9Var2.invalidate();
            }
            float f30 = 1.0f - f((f13 - 0.72f) / 0.28f);
            if (f30 < 1.0f) {
                int alpha = paint.getAlpha();
                paint2 = paint;
                paint2.setAlpha((int) (alpha * f30));
                canvas2 = canvas;
                f9 = f8;
                f10 = f7;
                canvas2.drawCircle(f10, f9, f20, paint2);
                paint2.setAlpha(alpha);
                this.c0.rewind();
                if (!z2) {
                    this.c0.addRoundRect(rectF, f22, f22, direction);
                }
            } else {
                canvas2 = canvas;
                f9 = f8;
                paint2 = paint;
                f10 = f7;
            }
            canvas2.drawPath(this.c0, paint2);
            float f31 = f13 < 1.0f ? 1.0f : 0.0f;
            if (f31 > 0.0f) {
                int save = canvas2.save();
                float centerX = f10 - drawable.getBounds().centerX();
                float f32 = f9 - f2;
                if (z) {
                    float f33 = (fArr[3] - iArr5[0]) - drawable.getBounds().left;
                    float f34 = (fArr[4] - iArr5[1]) - drawable.getBounds().top;
                    f12 = f18;
                    centerX = nm.V1(centerX, f33, f12);
                    f32 = nm.V1(f32, f34, f12);
                } else {
                    f12 = f18;
                }
                canvas2.translate(centerX, f32);
                f11 = 1.0f;
                this.k0 = Math.min(this.k0, 1.0f - f12);
                Canvas canvas3 = canvas2;
                d(canvas3, drawable, drawable2, this.f, (int) (f31 * 255.0f));
                canvas3.restoreToCount(save);
            } else {
                f11 = 1.0f;
            }
            if (f13 >= f11) {
                fe9 fe9Var3 = chatActivityEnterView.l1;
                fe9Var3.T.set(rectF2);
                fe9Var3.U = f11;
                fe9Var3.invalidate();
            }
        }

        public float getControlsScale() {
            return ChatActivityEnterView.this.Z4;
        }

        public float getScale() {
            return ChatActivityEnterView.this.Y4;
        }

        public float getTransformToSeekbarProgressStep3() {
            return this.e;
        }

        public final void h(boolean z) {
            this.S = false;
            ChatActivityEnterView chatActivityEnterView = ChatActivityEnterView.this;
            if (!z) {
                chatActivityEnterView.m5 = false;
                chatActivityEnterView.c5 = -1.0f;
                chatActivityEnterView.b5 = -1.0f;
                chatActivityEnterView.a5 = 1.0f;
                chatActivityEnterView.h5 = 1.0f;
                chatActivityEnterView.i5 = 1.0f;
                chatActivityEnterView.j5 = true;
                chatActivityEnterView.k5 = 0L;
                chatActivityEnterView.e5 = 0.0f;
                chatActivityEnterView.Z4 = 0.0f;
            }
            invalidate();
            chatActivityEnterView.g5 = 0.0f;
            chatActivityEnterView.d1();
            chatActivityEnterView.d5 = 0.0f;
            chatActivityEnterView.Y4 = 0.0f;
            chatActivityEnterView.X4 = 0.0f;
            chatActivityEnterView.V4 = false;
            this.f = (z && chatActivityEnterView.G7) ? 1.0f : 0.0f;
            chatActivityEnterView.l5 = false;
            l lVar = chatActivityEnterView.G2;
            if (lVar != null) {
                lVar.invalidate();
            }
        }

        public final void i() {
            ChatActivityEnterView chatActivityEnterView = ChatActivityEnterView.this;
            chatActivityEnterView.m5 = false;
            invalidate();
            l lVar = chatActivityEnterView.G2;
            if (lVar != null) {
                lVar.invalidate();
            }
        }

        @Override // android.view.View
        public final void invalidate() {
            super.invalidate();
            l lVar = ChatActivityEnterView.this.G2;
            if (lVar != null) {
                lVar.invalidate();
            }
        }

        public final void j() {
            ChatActivityEnterView chatActivityEnterView = ChatActivityEnterView.this;
            Paint paint = chatActivityEnterView.D4;
            int i = aje.Of;
            paint.setColor(chatActivityEnterView.M0(i));
            this.h.d.setColor(ro2.p(chatActivityEnterView.M0(i), 38));
            this.n.d.setColor(ro2.p(chatActivityEnterView.M0(i), 76));
            this.H = paint.getAlpha();
        }

        /* JADX WARN: Removed duplicated region for block: B:107:0x047e  */
        /* JADX WARN: Removed duplicated region for block: B:112:0x04a6  */
        /* JADX WARN: Removed duplicated region for block: B:115:0x0500  */
        /* JADX WARN: Removed duplicated region for block: B:118:0x0509  */
        /* JADX WARN: Removed duplicated region for block: B:123:0x052a  */
        /* JADX WARN: Removed duplicated region for block: B:126:0x0542  */
        /* JADX WARN: Removed duplicated region for block: B:131:0x0552  */
        /* JADX WARN: Removed duplicated region for block: B:138:0x058a  */
        /* JADX WARN: Removed duplicated region for block: B:157:0x05cd A[ADDED_TO_REGION] */
        /* JADX WARN: Removed duplicated region for block: B:176:0x0690  */
        /* JADX WARN: Removed duplicated region for block: B:190:0x06b3  */
        /* JADX WARN: Removed duplicated region for block: B:197:0x06cb  */
        /* JADX WARN: Removed duplicated region for block: B:200:0x06da  */
        /* JADX WARN: Removed duplicated region for block: B:203:0x06e7  */
        /* JADX WARN: Removed duplicated region for block: B:217:0x06dd  */
        /* JADX WARN: Removed duplicated region for block: B:218:0x06ce  */
        /* JADX WARN: Removed duplicated region for block: B:221:0x079c  */
        /* JADX WARN: Removed duplicated region for block: B:226:0x07b2  */
        /* JADX WARN: Removed duplicated region for block: B:243:0x0943  */
        /* JADX WARN: Removed duplicated region for block: B:260:0x0a59  */
        /* JADX WARN: Removed duplicated region for block: B:267:0x0a41  */
        /* JADX WARN: Removed duplicated region for block: B:298:0x0a4a  */
        /* JADX WARN: Removed duplicated region for block: B:315:0x067f A[ADDED_TO_REGION] */
        /* JADX WARN: Removed duplicated region for block: B:319:0x0579  */
        /* JADX WARN: Removed duplicated region for block: B:320:0x052f  */
        /* JADX WARN: Removed duplicated region for block: B:322:0x0503  */
        /* JADX WARN: Removed duplicated region for block: B:323:0x04f2  */
        /* JADX WARN: Removed duplicated region for block: B:324:0x048d  */
        /* JADX WARN: Removed duplicated region for block: B:327:0x043e  */
        /* JADX WARN: Removed duplicated region for block: B:333:0x03cb  */
        /* JADX WARN: Removed duplicated region for block: B:335:0x03a8  */
        /* JADX WARN: Removed duplicated region for block: B:78:0x0381  */
        /* JADX WARN: Removed duplicated region for block: B:88:0x03b3  */
        /* JADX WARN: Removed duplicated region for block: B:91:0x03df  */
        @Override // android.view.View
        /*
            Code decompiled incorrectly, please refer to instructions dump.
        */
        public final void onDraw(Canvas canvas) {
            float f;
            int i;
            int[] iArr;
            float f2;
            int[] iArr2;
            float f3;
            float f4;
            float f5;
            float f6;
            float f7;
            float f8;
            float f9;
            float M;
            float f10;
            float f11;
            float f12;
            float[] fArr;
            Paint paint;
            float f13;
            float f14;
            Rect rect;
            float f15;
            float f16;
            Drawable drawable;
            Drawable drawable2;
            boolean z;
            boolean e;
            float f17;
            float f18;
            float f19;
            float f20;
            float f21;
            float f22;
            float f23;
            int i2;
            float f24;
            boolean z2;
            tb2 I0;
            Drawable drawable3;
            Drawable drawable4;
            int i3;
            Paint paint2;
            Drawable drawable5;
            Drawable drawable6;
            Rect rect2;
            boolean z3;
            float f25;
            float f26;
            fe9 fe9Var;
            fe9 fe9Var2;
            boolean z4;
            float z5;
            l lVar;
            float f27;
            float f28;
            float C;
            this.T = false;
            boolean z6 = this.R;
            ChatActivityEnterView chatActivityEnterView = ChatActivityEnterView.this;
            if (!z6) {
                if (this.S) {
                    float f29 = ChatActivityEnterView.s9;
                    Paint paint3 = chatActivityEnterView.c6;
                    if (chatActivityEnterView.a6) {
                        if (chatActivityEnterView.R5 != null) {
                            float currentAnimationTimeMillis = (chatActivityEnterView.P5 != 0.0f ? AnimationUtils.currentAnimationTimeMillis() - chatActivityEnterView.Q5 : chatActivityEnterView.W5) / 1000.0f;
                            float i4 = Utilities.i((currentAnimationTimeMillis - 0.04f) / (chatActivityEnterView.P5 != 0.0f ? 0.12f : 0.2f), 1.0f, 0.0f);
                            float V1 = nm.V1(chatActivityEnterView.U5, chatActivityEnterView.V5, i4);
                            if (i4 < 1.0f) {
                                canvas.save();
                                canvas.translate(Math.min(currentAnimationTimeMillis, 0.09f) * chatActivityEnterView.P5, 0.0f);
                                canvas.clipRect(V1, chatActivityEnterView.T5, chatActivityEnterView.S5 + chatActivityEnterView.R5.getWidth(), chatActivityEnterView.T5 + chatActivityEnterView.R5.getHeight());
                                paint3.setAlpha((int) ((1.0f - ChatActivityEnterView.y3(0.015f, 0.09f, currentAnimationTimeMillis)) * 255.0f));
                                canvas.drawBitmap(chatActivityEnterView.R5, chatActivityEnterView.S5, chatActivityEnterView.T5, paint3);
                                canvas.restore();
                            }
                        }
                        r3b r3bVar = chatActivityEnterView.O5;
                        if (r3bVar != null && r3bVar.b(canvas, 1.0f)) {
                            invalidate();
                        }
                    }
                    this.d = System.currentTimeMillis();
                } else {
                    boolean z7 = chatActivityEnterView.G7;
                    int[] iArr3 = chatActivityEnterView.U1;
                    int[] iArr4 = chatActivityEnterView.T1;
                    Rect rect3 = chatActivityEnterView.K4;
                    Paint paint4 = chatActivityEnterView.D4;
                    if (z7) {
                        if (!chatActivityEnterView.V2() || (chatActivityEnterView.H7 && AnimationUtils.currentAnimationTimeMillis() - chatActivityEnterView.S7 < 480)) {
                            float measuredWidth = getMeasuredWidth() - nm.N(26.0f);
                            float M2 = nm.M(170.0f);
                            chatActivityEnterView.c3(false);
                            int[] iArr5 = chatActivityEnterView.d8;
                            getLocationInWindow(iArr5);
                            int[] iArr6 = chatActivityEnterView.c8;
                            chatActivityEnterView.getLocationInWindow(iArr6);
                            float f30 = iArr6[0] - iArr5[0];
                            float f31 = iArr6[1] - iArr5[1];
                            float f32 = chatActivityEnterView.J7;
                            float f33 = chatActivityEnterView.K7;
                            float O = nm.O(45.0f);
                            RectF rectF = chatActivityEnterView.a8;
                            float V12 = nm.V1(measuredWidth, rectF.centerX() + f30, f32);
                            float V13 = nm.V1(M2, rectF.centerY() + f31, f32);
                            nbf nbfVar = chatActivityEnterView.T7;
                            if (nbfVar == null) {
                                nbfVar = new nbf();
                                chatActivityEnterView.T7 = nbfVar;
                            }
                            nbfVar.a(V12, V13, nm.V1(1.0f, 0.3f, f33), Utilities.i(1.0f - f33, 1.0f, 0.0f), chatActivityEnterView.M0(aje.Je), canvas);
                            float f34 = O * 2.0f;
                            float V14 = nm.V1(f34, nm.M(38.0f), f33);
                            float V15 = nm.V1(f34, nm.M(38.0f), f33);
                            RectF rectF2 = chatActivityEnterView.E8;
                            float f35 = V14 / 2.0f;
                            float f36 = V15 / 2.0f;
                            rectF2.set(V12 - f35, V13 - f36, V12 + f35, V13 + f36);
                            chatActivityEnterView.X2(canvas, rectF2, nm.V1(1.4f, 1.0f, f33), chatActivityEnterView.V2() ? chatActivityEnterView.M7 : 1.0f);
                            invalidate();
                            chatActivityEnterView.invalidate();
                        }
                        this.d = System.currentTimeMillis();
                    } else {
                        int measuredWidth2 = getMeasuredWidth() - nm.N(26.0f);
                        int M3 = (int) (nm.M(170.0f) + 0.0f);
                        this.N = chatActivityEnterView.n5 + measuredWidth2;
                        float f37 = M3;
                        this.O = f37;
                        float f38 = chatActivityEnterView.Y4;
                        float f39 = f38 <= 0.5f ? f38 / 0.5f : f38 <= 0.75f ? 1.0f - (((f38 - 0.5f) / 0.25f) * 0.1f) : (((f38 - 0.75f) / 0.25f) * 0.1f) + 0.9f;
                        long currentTimeMillis = System.currentTimeMillis() - this.d;
                        float f40 = this.b;
                        float f41 = this.a;
                        if (f40 != f41) {
                            float f42 = this.c;
                            f = 0.0f;
                            float f43 = (currentTimeMillis * f42) + f41;
                            this.a = f43;
                            if (f42 > 0.0f) {
                                if (f43 > f40) {
                                    this.a = f40;
                                }
                            } else if (f43 < f40) {
                                this.a = f40;
                            }
                            if (!chatActivityEnterView.o3() || this.l0 > 0.0f) {
                                invalidate();
                            }
                        } else {
                            f = 0.0f;
                        }
                        float interpolation = chatActivityEnterView.l5 ? h63.g.getInterpolation(1.0f - chatActivityEnterView.a5) * 0.7f : (chatActivityEnterView.a5 * 0.3f) + 0.7f;
                        float f44 = this.s * this.a;
                        float f45 = this.r;
                        float f46 = (f44 + f45) * f39 * interpolation;
                        boolean o3 = chatActivityEnterView.o3();
                        if (o3) {
                            f46 = nm.O(45.0f) * f39 * interpolation;
                        }
                        float f47 = f;
                        this.e = f47;
                        float f48 = chatActivityEnterView.g5;
                        float[] fArr2 = this.i0;
                        if (f48 != f47) {
                            i = 2;
                            if (chatActivityEnterView.l1 != null) {
                                float f49 = f48 > 0.38f ? 1.0f : f48 / 0.38f;
                                iArr = iArr3;
                                if (f48 > 0.63f) {
                                    f2 = f45;
                                    C = 1.0f;
                                    f27 = 0.0f;
                                    f28 = 0.25f;
                                } else {
                                    f2 = f45;
                                    f27 = 0.0f;
                                    f28 = 0.25f;
                                    C = du2.C(f48, 0.38f, 0.25f, 0.0f);
                                }
                                this.e = Math.max(f27, ((chatActivityEnterView.g5 - 0.38f) - f28) / 0.37f);
                                h63 h63Var = h63.j;
                                float interpolation2 = h63Var.getInterpolation(f49);
                                float interpolation3 = h63Var.getInterpolation(C);
                                this.e = h63Var.getInterpolation(this.e);
                                float M4 = nm.M(8.0f);
                                f4 = rh4.z(1.0f, interpolation3, ((nm.M(16.0f) * interpolation2) + f46) - M4, M4);
                                f5 = interpolation2;
                                iArr2 = iArr4;
                                f3 = interpolation3;
                                f6 = 0.0f;
                                f8 = 1.0f;
                                f7 = 0.0f;
                                if (chatActivityEnterView.m0()) {
                                    f10 = f5;
                                } else {
                                    f10 = f5;
                                    if (chatActivityEnterView.U6 > f7 && chatActivityEnterView.d5 == f7) {
                                        float M5 = nm.M(19.0f);
                                        if (chatActivityEnterView.L0(fArr2)) {
                                            M5 = fArr2[i];
                                        }
                                        f11 = f6;
                                        f4 = nm.V1(f4, M5, chatActivityEnterView.U6);
                                        if (this.e > 0.0f) {
                                            f12 = f8;
                                            paint4.setColor(ro2.f(this.e, chatActivityEnterView.M0(aje.Of), chatActivityEnterView.M0(aje.Vf)));
                                        } else {
                                            f12 = f8;
                                            paint4.setColor(chatActivityEnterView.M0(aje.Of));
                                        }
                                        b();
                                        Drawable drawable7 = null;
                                        if (chatActivityEnterView.m5) {
                                            float f50 = this.f;
                                            f15 = 12.0f;
                                            f16 = 150.0f;
                                            if (f50 != 1.0f) {
                                                float f51 = (currentTimeMillis / 150.0f) + f50;
                                                this.f = f51;
                                                if (f51 > 1.0f) {
                                                    this.f = 1.0f;
                                                }
                                                drawable7 = chatActivityEnterView.g1 ? chatActivityEnterView.H4 : chatActivityEnterView.G4;
                                            }
                                            Drawable drawable8 = drawable7;
                                            drawable = chatActivityEnterView.I4;
                                            int i5 = i;
                                            f13 = f46;
                                            int z8 = mq1.z(i5, measuredWidth2, drawable);
                                            fArr = fArr2;
                                            int y = mq1.y(i5, M3, drawable);
                                            f14 = f3;
                                            int w = mq1.w(i5, measuredWidth2, drawable);
                                            paint = paint4;
                                            int j = mq1.j(i5, M3, drawable);
                                            rect = rect3;
                                            rect.set(z8, y, w, j);
                                            if (drawable8 != null) {
                                                drawable8.setBounds(mq1.z(2, measuredWidth2, drawable8), mq1.y(2, M3, drawable8), mq1.w(2, measuredWidth2, drawable8), mq1.j(2, M3, drawable8));
                                            }
                                            drawable2 = drawable8;
                                        } else {
                                            fArr = fArr2;
                                            paint = paint4;
                                            f13 = f46;
                                            f14 = f3;
                                            rect = rect3;
                                            f15 = 12.0f;
                                            f16 = 150.0f;
                                            drawable = chatActivityEnterView.g1 ? chatActivityEnterView.H4 : chatActivityEnterView.G4;
                                            rect.set(measuredWidth2 - nm.M(12.0f), M3 - nm.M(12.0f), nm.M(12.0f) + measuredWidth2, nm.M(12.0f) + M3);
                                            drawable2 = null;
                                        }
                                        drawable.setBounds(rect);
                                        z = this.x;
                                        float f52 = chatActivityEnterView.f5;
                                        if (z) {
                                            float f53 = f52 + 0.01f;
                                            chatActivityEnterView.f5 = f53;
                                            if (f53 > 1.0f) {
                                                this.x = false;
                                                chatActivityEnterView.f5 = 1.0f;
                                            }
                                        } else {
                                            float f54 = f52 - 0.01f;
                                            chatActivityEnterView.f5 = f54;
                                            if (f54 < 0.0f) {
                                                this.x = true;
                                                chatActivityEnterView.f5 = 0.0f;
                                            }
                                        }
                                        e = crh.e(360928);
                                        hm0 hm0Var = this.n;
                                        hm0 hm0Var2 = this.h;
                                        if (e) {
                                            hm0Var2.a = nm.M(47.0f);
                                            f17 = 0.01f;
                                            hm0Var2.b = (nm.M(15.0f) * 0.6f) + nm.M(47.0f);
                                            hm0Var.a = nm.M(50.0f);
                                            hm0Var.b = (nm.M(f15) * 0.6f) + nm.M(50.0f);
                                            hm0Var.f(currentTimeMillis);
                                            hm0Var.e(hm0Var.t, 1.01f);
                                            hm0Var2.f(currentTimeMillis);
                                            hm0Var2.e(hm0Var2.t, 1.02f);
                                        } else {
                                            f17 = 0.01f;
                                        }
                                        this.d = System.currentTimeMillis();
                                        float f55 = chatActivityEnterView.a5;
                                        float f56 = f55 > 0.7f ? 1.0f : f55 / 0.7f;
                                        if (chatActivityEnterView.H1) {
                                            float f57 = chatActivityEnterView.d5;
                                            if (f57 > 0.0f) {
                                                f18 = 1.0f;
                                                f19 = 1.0f - h63.g.getInterpolation(Math.min(1.0f, f57));
                                                f20 = (!chatActivityEnterView.m0() ? f18 - chatActivityEnterView.U6 : f18) * f19;
                                                f21 = f18 - f10;
                                                f22 = f20 * f21 * f56;
                                                f23 = chatActivityEnterView.g5;
                                                i2 = measuredWidth2;
                                                if (f23 != 0.0f && chatActivityEnterView.l1 == null) {
                                                    f22 *= f18 - Math.min(f18, f23);
                                                }
                                                if (chatActivityEnterView.l5) {
                                                    this.p0 = -1.0f;
                                                } else {
                                                    float f58 = this.p0;
                                                    if (f58 < 0.0f) {
                                                        f58 = Math.min(chatActivityEnterView.a5, 0.999f);
                                                        this.p0 = f58;
                                                    }
                                                    f22 *= c((1.0f - chatActivityEnterView.a5) / (1.0f - Math.max(0.0f, f58)));
                                                }
                                                Drawable drawable9 = drawable2;
                                                long uptimeMillis = SystemClock.uptimeMillis();
                                                f24 = f56;
                                                z2 = Build.VERSION.SDK_INT < 33 && (lVar = chatActivityEnterView.G2) != null && lVar.T0 && aje.I.o() && nm.B(chatActivityEnterView.M0(aje.X5)) < 0.5f && (chatActivityEnterView.x3 || chatActivityEnterView.d5 != 0.0f || chatActivityEnterView.g5 != 0.0f || chatActivityEnterView.l5);
                                                float f59 = ChatActivityEnterView.s9;
                                                I0 = chatActivityEnterView.I0();
                                                Drawable drawable10 = drawable9;
                                                if (z2 || I0 == null) {
                                                    drawable3 = drawable;
                                                    if (this.l0 > 0.0f && I0 != null) {
                                                        I0.invalidate();
                                                    }
                                                    this.l0 = 0.0f;
                                                    this.n0 = 0L;
                                                } else {
                                                    if (this.n0 == 0 || uptimeMillis - this.m0 > 300) {
                                                        this.n0 = uptimeMillis;
                                                        this.o0 = 1.0f;
                                                        flf flfVar = chatActivityEnterView.P6;
                                                        if (flfVar == null) {
                                                            flfVar = new flf();
                                                            chatActivityEnterView.P6 = flfVar;
                                                        }
                                                        if (I0.h == null) {
                                                            I0.h = new y11((Object) chatActivityEnterView, (Object) I0, (byte) 20);
                                                        }
                                                        flfVar.e = uptimeMillis;
                                                        flfVar.c = 0.0f;
                                                        flfVar.d = uptimeMillis;
                                                        for (int i6 = 0; i6 < 160; i6++) {
                                                            flfVar.o[i6] = false;
                                                        }
                                                        flfVar.u = 0L;
                                                        flfVar.p = 0.0f;
                                                    }
                                                    float min = Math.min(50.0f, Math.max(0.0f, uptimeMillis - this.m0));
                                                    mq3 mq3Var = chatActivityEnterView.m1;
                                                    if (mq3Var == null || !mq3Var.o() || chatActivityEnterView.H1) {
                                                        drawable3 = drawable;
                                                    } else {
                                                        drawable3 = drawable;
                                                        this.o0 = mq1.v(min, f16, this.o0, 0.0f);
                                                    }
                                                    float c = c(f22) * h63.g.getInterpolation(c((uptimeMillis - this.n0) / 200.0f)) * this.o0;
                                                    if (c > 0.0f || this.l0 > 0.0f) {
                                                        I0.invalidate();
                                                    }
                                                    this.l0 = c;
                                                    this.m0 = uptimeMillis;
                                                }
                                                if (crh.e(360928) && f14 != 1.0f && ((f11 < 0.4f || (chatActivityEnterView.H1 && f20 > f17)) && f24 > 0.0f && !chatActivityEnterView.l5)) {
                                                    if (this.M) {
                                                        float f60 = this.L;
                                                        if (f60 != 1.0f) {
                                                            float f61 = f60 + 0.04f;
                                                            this.L = f61;
                                                            if (f61 > 1.0f) {
                                                                this.L = 1.0f;
                                                            }
                                                        }
                                                    }
                                                    float f62 = this.a0;
                                                    z4 = chatActivityEnterView.w1;
                                                    z5 = rh4.z(!z4 ? 1.0f : 0.0f, f62, 0.18f, f62);
                                                    this.a0 = z5;
                                                    if (Math.abs((!z4 ? 1.0f : 0.0f) - z5) > f17) {
                                                        invalidate();
                                                    }
                                                    if (!o3 && !this.Q) {
                                                        float interpolation4 = h63.g.getInterpolation(this.L);
                                                        this.T = true;
                                                        this.U = i2 + chatActivityEnterView.n5;
                                                        this.V = f37;
                                                        this.W = f20 * chatActivityEnterView.Y4 * f21 * f24 * interpolation4;
                                                        if (this.L < 1.0f || this.l0 > 0.0f) {
                                                            invalidate();
                                                        }
                                                    } else if (!this.Q && this.a0 < 0.99f) {
                                                        float interpolation5 = (1.0f - this.a0) * h63.g.getInterpolation(this.L);
                                                        int save = canvas.save();
                                                        float A = emb.A(hm0Var.t, 1.4f, 0.878f, chatActivityEnterView.Y4 * f20 * f21 * f24 * interpolation5);
                                                        canvas.scale(A, A, i2 + chatActivityEnterView.n5, f37);
                                                        hm0Var.a(i2 + chatActivityEnterView.n5, f37, canvas, hm0Var.d);
                                                        canvas.restoreToCount(save);
                                                        float A2 = emb.A(hm0Var2.t, 1.4f, 0.926f, chatActivityEnterView.Y4 * f20 * f21 * f24 * interpolation5);
                                                        int save2 = canvas.save();
                                                        canvas.scale(A2, A2, i2 + chatActivityEnterView.n5, f37);
                                                        hm0Var2.a(i2 + chatActivityEnterView.n5, f37, canvas, hm0Var2.d);
                                                        canvas.restoreToCount(save2);
                                                    }
                                                }
                                                if (chatActivityEnterView.l5 && chatActivityEnterView.a5 < 1.0f) {
                                                    f4 = Math.max(f4, nm.M(19.0f));
                                                }
                                                float f63 = f4;
                                                if (this.Q) {
                                                    paint2 = paint;
                                                    paint2.setAlpha((int) (this.H * f12));
                                                    if (chatActivityEnterView.Y4 == 1.0f) {
                                                        float f64 = chatActivityEnterView.g5;
                                                        boolean z9 = (f64 == 0.0f || !chatActivityEnterView.M1 || chatActivityEnterView.g1 || (fe9Var2 = chatActivityEnterView.l1) == null || fe9Var2.V) ? false : true;
                                                        if (z9) {
                                                            drawable6 = drawable3;
                                                            e(canvas, i2 + chatActivityEnterView.n5, f37, f13, drawable6, drawable10);
                                                            f37 = f37;
                                                            drawable10 = drawable10;
                                                            rect2 = rect;
                                                            z3 = z9;
                                                            f25 = f21;
                                                        } else {
                                                            float f65 = f10;
                                                            drawable6 = drawable3;
                                                            if (f64 == 0.0f) {
                                                                drawable10 = drawable10;
                                                                rect2 = rect;
                                                                z3 = z9;
                                                                f25 = f21;
                                                                i2 = i2;
                                                                f10 = f65;
                                                                f26 = 1.0f;
                                                                canvas.drawCircle(i2 + chatActivityEnterView.n5, f37, f63, paint2);
                                                            } else if (chatActivityEnterView.g1 || this.e <= 0.0f || (fe9Var = chatActivityEnterView.l1) == null || (chatActivityEnterView.M1 && fe9Var.V)) {
                                                                drawable10 = drawable10;
                                                                rect2 = rect;
                                                                z3 = z9;
                                                                f25 = f21;
                                                                i2 = i2;
                                                                f10 = f65;
                                                                f26 = 1.0f;
                                                                canvas.drawCircle(i2 + chatActivityEnterView.n5, f37, (1.0f - this.e) * f63, paint2);
                                                            } else {
                                                                float f66 = f37 + f63;
                                                                float f67 = f37 - f63;
                                                                float f68 = chatActivityEnterView.n5 + i2;
                                                                float f69 = f68 + f63;
                                                                drawable10 = drawable10;
                                                                float f70 = f68 - f63;
                                                                z3 = z9;
                                                                i2 = i2;
                                                                f10 = f65;
                                                                int i7 = 0;
                                                                f25 = f21;
                                                                int i8 = 0;
                                                                for (View view = (View) fe9Var.getParent(); view != getParent(); view = (View) view.getParent()) {
                                                                    i7 = (int) (view.getY() + i7);
                                                                    i8 = (int) (view.getX() + i8);
                                                                }
                                                                float f71 = i7;
                                                                float y2 = (fe9Var.getY() + f71) - getY();
                                                                float y3 = ((fe9Var.getY() + fe9Var.getMeasuredHeight()) + f71) - getY();
                                                                float f72 = i8;
                                                                float x = (((fe9Var.getX() + fe9Var.getMeasuredWidth()) + f72) - getX()) - chatActivityEnterView.M;
                                                                float x2 = ((fe9Var.getX() + f72) - getX()) + chatActivityEnterView.M;
                                                                rect2 = rect;
                                                                if (!chatActivityEnterView.g1) {
                                                                    fe9Var.getMeasuredHeight();
                                                                }
                                                                float V16 = nm.V1(f67, y2, this.e);
                                                                float V17 = nm.V1(f66, y3, this.e);
                                                                float V18 = nm.V1(f70, x2, this.e);
                                                                float V19 = nm.V1(f69, x, this.e);
                                                                RectF rectF3 = this.w;
                                                                rectF3.set(V18, V16, V19, V17);
                                                                if (chatActivityEnterView.M1) {
                                                                    getLocationInWindow(iArr2);
                                                                    chatActivityEnterView.l1.getLocationInWindow(iArr);
                                                                    rectF3.offset(r2[0] - r4[0], r2[1] - r4[1]);
                                                                    fe9 fe9Var3 = chatActivityEnterView.l1;
                                                                    float f73 = this.e;
                                                                    fe9Var3.T.set(rectF3);
                                                                    fe9Var3.U = f73;
                                                                    fe9Var3.invalidate();
                                                                } else {
                                                                    chatActivityEnterView.l1.a(canvas, rectF3, this.e);
                                                                }
                                                            }
                                                            if (z3) {
                                                                int save3 = canvas.save();
                                                                float f74 = f26 - f11;
                                                                canvas.translate(chatActivityEnterView.n5, 0.0f);
                                                                this.k0 = c((f63 - nm.M(19.0f)) / Math.max(f26, f2 - nm.M(19.0f)));
                                                                int h = (int) rh4.h(f26, f14, f74, 255.0f);
                                                                if (chatActivityEnterView.g5 != 0.0f && drawable6 == chatActivityEnterView.I4 && chatActivityEnterView.M1) {
                                                                    float[] fArr3 = fArr;
                                                                    if (chatActivityEnterView.L0(fArr3)) {
                                                                        getLocationInWindow(this.j0);
                                                                        int intrinsicWidth = drawable6.getIntrinsicWidth();
                                                                        int intrinsicHeight = drawable6.getIntrinsicHeight();
                                                                        float f75 = (fArr3[3] - r2[0]) - chatActivityEnterView.n5;
                                                                        float f76 = fArr3[4] - r2[1];
                                                                        Rect rect4 = rect2;
                                                                        float f77 = rect4.left;
                                                                        float f78 = rect4.top;
                                                                        float f79 = f10;
                                                                        int round = Math.round(nm.V1(f77, f75, f79));
                                                                        int round2 = Math.round(nm.V1(f78, f76, f79));
                                                                        drawable6.setBounds(round, round2, intrinsicWidth + round, intrinsicHeight + round2);
                                                                        this.k0 = f25;
                                                                        h = (int) (f74 * 255.0f);
                                                                    }
                                                                }
                                                                float f80 = this.a0;
                                                                if (f80 <= f17 || chatActivityEnterView.g5 != 0.0f) {
                                                                    i3 = i2;
                                                                    drawable5 = drawable10;
                                                                    Drawable drawable11 = drawable6;
                                                                    int i9 = h;
                                                                    drawable4 = drawable11;
                                                                    d(canvas, drawable4, drawable5, this.f, i9);
                                                                } else {
                                                                    float f81 = h;
                                                                    int i10 = (int) ((1.0f - f80) * f81);
                                                                    Drawable drawable12 = drawable6;
                                                                    drawable5 = drawable10;
                                                                    d(canvas, drawable12, drawable5, this.f, i10);
                                                                    float V110 = nm.V1(0.6f, 1.0f, this.a0) * nm.O(6.5f);
                                                                    Paint paint5 = this.b0;
                                                                    paint5.setColor(-1);
                                                                    paint5.setAlpha((int) (f81 * this.a0));
                                                                    RectF rectF4 = nm.P;
                                                                    i3 = i2;
                                                                    float f82 = i3;
                                                                    rectF4.set(f82 - V110, f37 - V110, f82 + V110, V110 + f37);
                                                                    canvas.drawRoundRect(rectF4, nm.O(3.0f), nm.O(3.0f), paint5);
                                                                    drawable4 = drawable12;
                                                                }
                                                                canvas.restoreToCount(save3);
                                                                if (chatActivityEnterView.Y4 != 1.0f) {
                                                                    canvas.drawCircle(chatActivityEnterView.n5 + i3, f37, f63, paint2);
                                                                    float f83 = chatActivityEnterView.l5 ? 1.0f - chatActivityEnterView.a5 : 1.0f;
                                                                    int save4 = canvas.save();
                                                                    canvas.translate(chatActivityEnterView.n5, 0.0f);
                                                                    this.k0 = c((f63 - nm.M(19.0f)) / Math.max(1.0f, f2 - nm.M(19.0f)));
                                                                    d(canvas, drawable4, drawable5, this.f, (int) (f83 * 255.0f));
                                                                    canvas.restoreToCount(save4);
                                                                }
                                                                this.P = f63;
                                                            } else {
                                                                drawable4 = drawable6;
                                                            }
                                                        }
                                                        f26 = 1.0f;
                                                        if (z3) {
                                                        }
                                                    } else {
                                                        drawable4 = drawable3;
                                                    }
                                                    i3 = i2;
                                                } else {
                                                    drawable4 = drawable3;
                                                    i3 = i2;
                                                    paint2 = paint;
                                                }
                                                drawable5 = drawable10;
                                                if (chatActivityEnterView.Y4 != 1.0f) {
                                                }
                                                this.P = f63;
                                            }
                                        }
                                        f18 = 1.0f;
                                        f19 = 1.0f;
                                        f20 = (!chatActivityEnterView.m0() ? f18 - chatActivityEnterView.U6 : f18) * f19;
                                        f21 = f18 - f10;
                                        f22 = f20 * f21 * f56;
                                        f23 = chatActivityEnterView.g5;
                                        i2 = measuredWidth2;
                                        if (f23 != 0.0f) {
                                            f22 *= f18 - Math.min(f18, f23);
                                        }
                                        if (chatActivityEnterView.l5) {
                                        }
                                        Drawable drawable92 = drawable2;
                                        long uptimeMillis2 = SystemClock.uptimeMillis();
                                        f24 = f56;
                                        if (Build.VERSION.SDK_INT < 33) {
                                        }
                                        float f592 = ChatActivityEnterView.s9;
                                        I0 = chatActivityEnterView.I0();
                                        Drawable drawable102 = drawable92;
                                        if (z2) {
                                        }
                                        drawable3 = drawable;
                                        if (this.l0 > 0.0f) {
                                            I0.invalidate();
                                        }
                                        this.l0 = 0.0f;
                                        this.n0 = 0L;
                                        if (crh.e(360928)) {
                                            if (this.M) {
                                            }
                                            float f622 = this.a0;
                                            z4 = chatActivityEnterView.w1;
                                            z5 = rh4.z(!z4 ? 1.0f : 0.0f, f622, 0.18f, f622);
                                            this.a0 = z5;
                                            if (Math.abs((!z4 ? 1.0f : 0.0f) - z5) > f17) {
                                            }
                                            if (!o3) {
                                            }
                                            if (!this.Q) {
                                                float interpolation52 = (1.0f - this.a0) * h63.g.getInterpolation(this.L);
                                                int save5 = canvas.save();
                                                float A3 = emb.A(hm0Var.t, 1.4f, 0.878f, chatActivityEnterView.Y4 * f20 * f21 * f24 * interpolation52);
                                                canvas.scale(A3, A3, i2 + chatActivityEnterView.n5, f37);
                                                hm0Var.a(i2 + chatActivityEnterView.n5, f37, canvas, hm0Var.d);
                                                canvas.restoreToCount(save5);
                                                float A22 = emb.A(hm0Var2.t, 1.4f, 0.926f, chatActivityEnterView.Y4 * f20 * f21 * f24 * interpolation52);
                                                int save22 = canvas.save();
                                                canvas.scale(A22, A22, i2 + chatActivityEnterView.n5, f37);
                                                hm0Var2.a(i2 + chatActivityEnterView.n5, f37, canvas, hm0Var2.d);
                                                canvas.restoreToCount(save22);
                                            }
                                        }
                                        if (chatActivityEnterView.l5) {
                                            f4 = Math.max(f4, nm.M(19.0f));
                                        }
                                        float f632 = f4;
                                        if (this.Q) {
                                        }
                                        drawable5 = drawable102;
                                        if (chatActivityEnterView.Y4 != 1.0f) {
                                        }
                                        this.P = f632;
                                    }
                                }
                                f11 = f6;
                                if (this.e > 0.0f) {
                                }
                                b();
                                Drawable drawable72 = null;
                                if (chatActivityEnterView.m5) {
                                }
                                drawable.setBounds(rect);
                                z = this.x;
                                float f522 = chatActivityEnterView.f5;
                                if (z) {
                                }
                                e = crh.e(360928);
                                hm0 hm0Var3 = this.n;
                                hm0 hm0Var22 = this.h;
                                if (e) {
                                }
                                this.d = System.currentTimeMillis();
                                float f552 = chatActivityEnterView.a5;
                                if (f552 > 0.7f) {
                                }
                                if (chatActivityEnterView.H1) {
                                }
                                f18 = 1.0f;
                                f19 = 1.0f;
                                f20 = (!chatActivityEnterView.m0() ? f18 - chatActivityEnterView.U6 : f18) * f19;
                                f21 = f18 - f10;
                                f22 = f20 * f21 * f56;
                                f23 = chatActivityEnterView.g5;
                                i2 = measuredWidth2;
                                if (f23 != 0.0f) {
                                }
                                if (chatActivityEnterView.l5) {
                                }
                                Drawable drawable922 = drawable2;
                                long uptimeMillis22 = SystemClock.uptimeMillis();
                                f24 = f56;
                                if (Build.VERSION.SDK_INT < 33) {
                                }
                                float f5922 = ChatActivityEnterView.s9;
                                I0 = chatActivityEnterView.I0();
                                Drawable drawable1022 = drawable922;
                                if (z2) {
                                }
                                drawable3 = drawable;
                                if (this.l0 > 0.0f) {
                                }
                                this.l0 = 0.0f;
                                this.n0 = 0L;
                                if (crh.e(360928)) {
                                }
                                if (chatActivityEnterView.l5) {
                                }
                                float f6322 = f4;
                                if (this.Q) {
                                }
                                drawable5 = drawable1022;
                                if (chatActivityEnterView.Y4 != 1.0f) {
                                }
                                this.P = f6322;
                            }
                        } else {
                            i = 2;
                        }
                        iArr = iArr3;
                        f2 = f45;
                        float f84 = chatActivityEnterView.d5;
                        if (f84 == 0.0f) {
                            iArr2 = iArr4;
                            f3 = 0.0f;
                            f4 = f46;
                            f5 = 0.0f;
                            f6 = 0.0f;
                            f7 = 0.0f;
                        } else if (chatActivityEnterView.H1) {
                            iArr2 = iArr4;
                            f5 = 0.0f;
                            f4 = 0.0f;
                            f6 = 1.0f;
                            f8 = 0.0f;
                            f3 = 0.0f;
                            f7 = 0.0f;
                            if (chatActivityEnterView.m0()) {
                            }
                            f11 = f6;
                            if (this.e > 0.0f) {
                            }
                            b();
                            Drawable drawable722 = null;
                            if (chatActivityEnterView.m5) {
                            }
                            drawable.setBounds(rect);
                            z = this.x;
                            float f5222 = chatActivityEnterView.f5;
                            if (z) {
                            }
                            e = crh.e(360928);
                            hm0 hm0Var32 = this.n;
                            hm0 hm0Var222 = this.h;
                            if (e) {
                            }
                            this.d = System.currentTimeMillis();
                            float f5522 = chatActivityEnterView.a5;
                            if (f5522 > 0.7f) {
                            }
                            if (chatActivityEnterView.H1) {
                            }
                            f18 = 1.0f;
                            f19 = 1.0f;
                            f20 = (!chatActivityEnterView.m0() ? f18 - chatActivityEnterView.U6 : f18) * f19;
                            f21 = f18 - f10;
                            f22 = f20 * f21 * f56;
                            f23 = chatActivityEnterView.g5;
                            i2 = measuredWidth2;
                            if (f23 != 0.0f) {
                            }
                            if (chatActivityEnterView.l5) {
                            }
                            Drawable drawable9222 = drawable2;
                            long uptimeMillis222 = SystemClock.uptimeMillis();
                            f24 = f56;
                            if (Build.VERSION.SDK_INT < 33) {
                            }
                            float f59222 = ChatActivityEnterView.s9;
                            I0 = chatActivityEnterView.I0();
                            Drawable drawable10222 = drawable9222;
                            if (z2) {
                            }
                            drawable3 = drawable;
                            if (this.l0 > 0.0f) {
                            }
                            this.l0 = 0.0f;
                            this.n0 = 0L;
                            if (crh.e(360928)) {
                            }
                            if (chatActivityEnterView.l5) {
                            }
                            float f63222 = f4;
                            if (this.Q) {
                            }
                            drawable5 = drawable10222;
                            if (chatActivityEnterView.Y4 != 1.0f) {
                            }
                            this.P = f63222;
                        } else {
                            float f85 = f84 > 0.6f ? 1.0f : f84 / 0.6f;
                            iArr2 = iArr4;
                            if (chatActivityEnterView.k0) {
                                f9 = 0.0f;
                            } else {
                                f9 = 0.0f;
                                f84 = du2.C(f84, 0.6f, 0.4f, 0.0f);
                            }
                            h63 h63Var2 = h63.j;
                            float interpolation6 = h63Var2.getInterpolation(f85);
                            float interpolation7 = h63Var2.getInterpolation(f84);
                            if (!chatActivityEnterView.m0()) {
                                M = (nm.M(16.0f) * interpolation6) + f46;
                            } else if (chatActivityEnterView.U6 > f9) {
                                float M6 = nm.M(19.0f);
                                if (chatActivityEnterView.L0(fArr2)) {
                                    M6 = fArr2[i];
                                }
                                M = nm.V1(f46, M6, chatActivityEnterView.U6);
                            } else {
                                M = f46;
                            }
                            f4 = M * (1.0f - interpolation7);
                            if (crh.e(360928)) {
                                float f86 = chatActivityEnterView.d5;
                                if (f86 > 0.6f) {
                                    f3 = 0.0f;
                                    f8 = Math.max(0.0f, 1.0f - ((f86 - 0.6f) / 0.4f));
                                    f6 = interpolation7;
                                    f5 = interpolation6;
                                    f7 = 0.0f;
                                    if (chatActivityEnterView.m0()) {
                                    }
                                    f11 = f6;
                                    if (this.e > 0.0f) {
                                    }
                                    b();
                                    Drawable drawable7222 = null;
                                    if (chatActivityEnterView.m5) {
                                    }
                                    drawable.setBounds(rect);
                                    z = this.x;
                                    float f52222 = chatActivityEnterView.f5;
                                    if (z) {
                                    }
                                    e = crh.e(360928);
                                    hm0 hm0Var322 = this.n;
                                    hm0 hm0Var2222 = this.h;
                                    if (e) {
                                    }
                                    this.d = System.currentTimeMillis();
                                    float f55222 = chatActivityEnterView.a5;
                                    if (f55222 > 0.7f) {
                                    }
                                    if (chatActivityEnterView.H1) {
                                    }
                                    f18 = 1.0f;
                                    f19 = 1.0f;
                                    f20 = (!chatActivityEnterView.m0() ? f18 - chatActivityEnterView.U6 : f18) * f19;
                                    f21 = f18 - f10;
                                    f22 = f20 * f21 * f56;
                                    f23 = chatActivityEnterView.g5;
                                    i2 = measuredWidth2;
                                    if (f23 != 0.0f) {
                                    }
                                    if (chatActivityEnterView.l5) {
                                    }
                                    Drawable drawable92222 = drawable2;
                                    long uptimeMillis2222 = SystemClock.uptimeMillis();
                                    f24 = f56;
                                    if (Build.VERSION.SDK_INT < 33) {
                                    }
                                    float f592222 = ChatActivityEnterView.s9;
                                    I0 = chatActivityEnterView.I0();
                                    Drawable drawable102222 = drawable92222;
                                    if (z2) {
                                    }
                                    drawable3 = drawable;
                                    if (this.l0 > 0.0f) {
                                    }
                                    this.l0 = 0.0f;
                                    this.n0 = 0L;
                                    if (crh.e(360928)) {
                                    }
                                    if (chatActivityEnterView.l5) {
                                    }
                                    float f632222 = f4;
                                    if (this.Q) {
                                    }
                                    drawable5 = drawable102222;
                                    if (chatActivityEnterView.Y4 != 1.0f) {
                                    }
                                    this.P = f632222;
                                }
                            }
                            f3 = 0.0f;
                            f6 = interpolation7;
                            f5 = interpolation6;
                            f7 = 0.0f;
                        }
                        f8 = 1.0f;
                        if (chatActivityEnterView.m0()) {
                        }
                        f11 = f6;
                        if (this.e > 0.0f) {
                        }
                        b();
                        Drawable drawable72222 = null;
                        if (chatActivityEnterView.m5) {
                        }
                        drawable.setBounds(rect);
                        z = this.x;
                        float f522222 = chatActivityEnterView.f5;
                        if (z) {
                        }
                        e = crh.e(360928);
                        hm0 hm0Var3222 = this.n;
                        hm0 hm0Var22222 = this.h;
                        if (e) {
                        }
                        this.d = System.currentTimeMillis();
                        float f552222 = chatActivityEnterView.a5;
                        if (f552222 > 0.7f) {
                        }
                        if (chatActivityEnterView.H1) {
                        }
                        f18 = 1.0f;
                        f19 = 1.0f;
                        f20 = (!chatActivityEnterView.m0() ? f18 - chatActivityEnterView.U6 : f18) * f19;
                        f21 = f18 - f10;
                        f22 = f20 * f21 * f56;
                        f23 = chatActivityEnterView.g5;
                        i2 = measuredWidth2;
                        if (f23 != 0.0f) {
                        }
                        if (chatActivityEnterView.l5) {
                        }
                        Drawable drawable922222 = drawable2;
                        long uptimeMillis22222 = SystemClock.uptimeMillis();
                        f24 = f56;
                        if (Build.VERSION.SDK_INT < 33) {
                        }
                        float f5922222 = ChatActivityEnterView.s9;
                        I0 = chatActivityEnterView.I0();
                        Drawable drawable1022222 = drawable922222;
                        if (z2) {
                        }
                        drawable3 = drawable;
                        if (this.l0 > 0.0f) {
                        }
                        this.l0 = 0.0f;
                        this.n0 = 0L;
                        if (crh.e(360928)) {
                        }
                        if (chatActivityEnterView.l5) {
                        }
                        float f6322222 = f4;
                        if (this.Q) {
                        }
                        drawable5 = drawable1022222;
                        if (chatActivityEnterView.Y4 != 1.0f) {
                        }
                        this.P = f6322222;
                    }
                }
            }
            n nVar = chatActivityEnterView.U7;
            if (nVar != null) {
                boolean z10 = this.T;
                float f87 = this.U;
                float f88 = this.V;
                float f89 = this.W;
                if (z10 || nVar.d) {
                    nVar.d = z10;
                    nVar.a = f87;
                    nVar.b = f88;
                    nVar.c = f89;
                    nVar.a();
                    nVar.invalidate();
                }
            }
        }

        @Override // android.view.View
        public final void onMeasure(int i, int i2) {
            View.MeasureSpec.getSize(i);
            super.onMeasure(i, View.MeasureSpec.makeMeasureSpec(nm.M(194.0f), TLObject.FLAG_30));
            float measuredWidth = getMeasuredWidth() * 0.35f;
            if (measuredWidth > nm.M(140.0f)) {
                measuredWidth = nm.M(140.0f);
            }
            ChatActivityEnterView chatActivityEnterView = ChatActivityEnterView.this;
            chatActivityEnterView.n5 = (int) ((1.0f - chatActivityEnterView.a5) * (-measuredWidth));
        }

        public void setAmplitude(double d) {
            this.n.d(true, (float) (Math.min(1800.0d, d) / 1800.0d));
            this.h.d(false, (float) (Math.min(1800.0d, d) / 1800.0d));
            float min = (float) (Math.min(1800.0d, d) / 1800.0d);
            this.b = min;
            this.c = (min - this.a) / 375.0f;
            invalidate();
        }

        public void setControlsScale(float f) {
            ChatActivityEnterView chatActivityEnterView = ChatActivityEnterView.this;
            chatActivityEnterView.Z4 = f;
            l lVar = chatActivityEnterView.G2;
            if (lVar != null) {
                lVar.invalidate();
            }
        }

        public void setScale(float f) {
            ChatActivityEnterView.this.Y4 = f;
            invalidate();
        }

        public void setTransformToSeekbar(float f) {
            ChatActivityEnterView.this.g5 = f;
            invalidate();
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* JADX INFO: Access modifiers changed from: private */
    /* compiled from: r8-map-id-8a87bc017eeed04af95ad51efb3f0d66cc2f812b0060092cdc6c3379da2ffb56 */
    public class SlideTextView extends View {
        public StaticLayout H;
        public StaticLayout I;
        public boolean J;
        public boolean K;
        public final Rect L;
        public wu9 M;
        public int N;
        public final boolean O;
        public final TextPaint a;
        public final TextPaint b;
        public final Paint c;
        public final String d;
        public final String e;
        public float f;
        public float h;
        public float n;
        public float r;
        public float s;
        public float w;
        public final int x;
        Path y;

        public SlideTextView(Context context) {
            super(context);
            Paint paint = new Paint(1);
            this.c = paint;
            this.w = 0.0f;
            this.y = new Path();
            this.L = new Rect();
            boolean z = nm.q.x <= nm.M(320.0f);
            this.O = z;
            TextPaint textPaint = new TextPaint(1);
            this.a = textPaint;
            textPaint.setTextSize(nm.M(z ? 13.0f : 15.0f));
            TextPaint textPaint2 = new TextPaint(1);
            this.b = textPaint2;
            g59.o(textPaint2, nm.M(15.0f));
            int i = aje.Fl;
            float f = ChatActivityEnterView.s9;
            paint.setColor(ChatActivityEnterView.this.M0(i));
            paint.setStyle(Paint.Style.STROKE);
            paint.setStrokeWidth(nm.O(z ? 1.0f : 1.6f));
            paint.setStrokeCap(Paint.Cap.ROUND);
            paint.setStrokeJoin(Paint.Join.ROUND);
            String M0 = ki6.M0(2131744840, null);
            this.d = M0;
            String M02 = ki6.M0(2131752532, "Cancel");
            this.e = M02;
            this.x = M0.toLowerCase().indexOf(M02.toLowerCase());
            b();
        }

        public final void a() {
            this.r = 1.0f;
        }

        public final void b() {
            int i = aje.Yf;
            float f = ChatActivityEnterView.s9;
            ChatActivityEnterView chatActivityEnterView = ChatActivityEnterView.this;
            int M0 = chatActivityEnterView.M0(i);
            TextPaint textPaint = this.a;
            textPaint.setColor(M0);
            int i2 = aje.Xf;
            int M02 = chatActivityEnterView.M0(i2);
            this.b.setColor(M02);
            textPaint.getAlpha();
            this.s = r4.getAlpha();
            wu9 g0 = aje.g0(nm.M(60.0f), 0, ro2.p(chatActivityEnterView.M0(i2), 26));
            this.M = g0;
            g0.setCallback(this);
        }

        @Override // android.view.View
        public final void drawableStateChanged() {
            super.drawableStateChanged();
            this.M.setState(getDrawableState());
        }

        public float getSlideToCancelWidth() {
            return this.f;
        }

        @Override // android.view.View
        public final void jumpDrawablesToCurrentState() {
            super.jumpDrawablesToCurrentState();
            wu9 wu9Var = this.M;
            if (wu9Var != null) {
                wu9Var.jumpToCurrentState();
            }
        }

        @Override // android.view.View
        public final void onDraw(Canvas canvas) {
            StaticLayout staticLayout;
            float f;
            float f2;
            float f3;
            float f4;
            float f5;
            float f6;
            Canvas canvas2;
            int i;
            float M;
            float f7;
            float f8;
            int i2;
            l lVar;
            if (this.H == null || (staticLayout = this.I) == null) {
                return;
            }
            ChatActivityEnterView chatActivityEnterView = ChatActivityEnterView.this;
            if (chatActivityEnterView.F2 != null) {
                int M2 = nm.M(16.0f) + staticLayout.getWidth();
                int M0 = (nm.B(chatActivityEnterView.M0(aje.X5)) >= 0.5f || (lVar = chatActivityEnterView.G2) == null) ? chatActivityEnterView.M0(aje.Yf) : lVar.s.getColor();
                TextPaint textPaint = this.a;
                textPaint.setColor(M0);
                boolean o3 = chatActivityEnterView.o3();
                float alpha = Color.alpha(M0);
                float f9 = this.n;
                textPaint.setAlpha((int) (alpha * (o3 ? Utilities.i(1.0f - (f9 / 0.4f), 1.0f, 0.0f) : 1.0f - f9) * this.r));
                float f10 = this.s;
                float f11 = this.n;
                if (o3) {
                    f11 = Utilities.i((f11 - 0.4f) / 0.6f, 1.0f, 0.0f);
                }
                this.b.setAlpha((int) (f10 * f11));
                int color = textPaint.getColor();
                Paint paint = this.c;
                paint.setColor(color);
                boolean z = this.O;
                if (z) {
                    this.w = nm.M(16.0f);
                } else {
                    System.currentTimeMillis();
                    System.currentTimeMillis();
                    if (this.n == 0.0f && this.r > 0.8f) {
                        float currentTimeMillis = (System.currentTimeMillis() % 2000) / 2000.0f;
                        this.w = (-nm.M(6.0f)) * (currentTimeMillis < 0.5f ? (currentTimeMillis * 4.0f) - 1.0f : 3.0f - (currentTimeMillis * 4.0f));
                    }
                }
                int i3 = this.x;
                boolean z2 = i3 >= 0;
                int M3 = nm.M(5.0f) + ((int) ((getMeasuredWidth() - this.f) / 2.0f));
                int measuredWidth = (int) ((getMeasuredWidth() - this.h) / 2.0f);
                if (z2) {
                    float primaryHorizontal = this.H.getPrimaryHorizontal(i3);
                    f = (M3 + primaryHorizontal) - measuredWidth;
                    f2 = primaryHorizontal;
                } else {
                    f = 0.0f;
                    f2 = 0.0f;
                }
                float f12 = M3;
                float f13 = this.w;
                float f14 = this.n;
                float M4 = (((((1.0f - f14) * f13) * this.r) + f12) - (f * f14)) + nm.M(16.0f);
                float M5 = z2 ? 0.0f : this.n * nm.M(12.0f);
                if (this.n != 1.0f) {
                    boolean o32 = chatActivityEnterView.o3();
                    float translationX = (chatActivityEnterView.F2.getTranslationX() * 0.3f) + ((1.0f - this.r) * ((-getMeasuredWidth()) / 4.0f));
                    if (o32) {
                        float min = Math.min(0.0f, translationX);
                        float M6 = nm.M(110.0f);
                        float f15 = (1.0f - (1.0f / ((((-min) * 0.55f) / M6) + 1.0f))) * M6;
                        float f16 = ((1.0f - this.r) * ((-getMeasuredWidth()) / 4.0f)) - f15;
                        textPaint.setAlpha((int) (textPaint.getAlpha() * mq1.v(f15, nm.M(140.0f), 1.0f, 0.0f)));
                        paint.setAlpha(textPaint.getAlpha());
                        f7 = f16;
                    } else {
                        f7 = translationX;
                    }
                    Paint paint2 = chatActivityEnterView.J8 ? chatActivityEnterView.H8 : null;
                    if (paint2 != null) {
                        f3 = 1.0f;
                        f4 = M4;
                        f6 = 16.0f;
                        i = measuredWidth;
                        f8 = 4.0f;
                        f5 = M5;
                        canvas2 = canvas;
                        i2 = canvas2.saveLayer(0.0f, 0.0f, getMeasuredWidth(), getMeasuredHeight(), paint2);
                    } else {
                        f3 = 1.0f;
                        f4 = M4;
                        f6 = 16.0f;
                        f8 = 4.0f;
                        f5 = M5;
                        i = measuredWidth;
                        canvas2 = canvas;
                        i2 = -1;
                    }
                    canvas2.save();
                    if (!o32) {
                        h02 h02Var = chatActivityEnterView.c1;
                        canvas2.clipRect((h02Var == null ? 0.0f : h02Var.getLeftProperty()) + nm.M(f8), 0.0f, getMeasuredWidth(), getMeasuredHeight());
                    }
                    canvas2.save();
                    int i4 = (int) f4;
                    canvas2.translate((i4 - nm.M(z ? 7.0f : 10.0f)) + f7, f5);
                    canvas2.drawPath(this.y, paint);
                    canvas2.restore();
                    canvas2.save();
                    canvas2.translate(i4 + f7, ((getMeasuredHeight() - this.H.getHeight()) / 2.0f) + f5);
                    this.H.draw(canvas2);
                    canvas2.restore();
                    canvas2.restore();
                    if (i2 >= 0) {
                        canvas2.restoreToCount(i2);
                    }
                } else {
                    f3 = 1.0f;
                    f4 = M4;
                    f5 = M5;
                    f6 = 16.0f;
                    canvas2 = canvas;
                    i = measuredWidth;
                }
                float measuredHeight = (getMeasuredHeight() - this.I.getHeight()) / 2.0f;
                if (z2) {
                    M = (f4 + f2) - (nm.M(f6) * this.n);
                } else {
                    measuredHeight -= nm.M(12.0f) - f5;
                    M = i;
                }
                Rect rect = this.L;
                rect.set((int) M, (int) measuredHeight, (int) (this.I.getWidth() + M), (int) (this.I.getHeight() + measuredHeight));
                rect.inset(-nm.M(f6), -nm.M(f6));
                if (this.n > 0.0f) {
                    this.M.setBounds((getMeasuredWidth() / 2) - M2, (getMeasuredHeight() / 2) - M2, (getMeasuredWidth() / 2) + M2, (getMeasuredHeight() / 2) + M2);
                    this.M.draw(canvas2);
                    canvas2.save();
                    canvas2.translate(M, measuredHeight);
                    this.I.draw(canvas2);
                    canvas2.restore();
                } else {
                    setPressed(false);
                }
                if (this.n == f3 || this.K) {
                    return;
                }
                invalidate();
            }
        }

        @Override // android.view.View
        public final void onMeasure(int i, int i2) {
            super.onMeasure(i, i2);
            int measuredHeight = getMeasuredHeight() + (getMeasuredWidth() << 16);
            if (this.N != measuredHeight) {
                this.N = measuredHeight;
                String str = this.d;
                TextPaint textPaint = this.a;
                this.f = textPaint.measureText(str);
                String str2 = this.e;
                TextPaint textPaint2 = this.b;
                this.h = textPaint2.measureText(str2);
                System.currentTimeMillis();
                int measuredHeight2 = getMeasuredHeight() >> 1;
                this.y.reset();
                Path path = this.y;
                if (this.O) {
                    float f = measuredHeight2;
                    path.setLastPoint(nm.O(2.5f), f - nm.O(3.12f));
                    this.y.lineTo(0.0f, f);
                    this.y.lineTo(nm.O(2.5f), nm.O(3.12f) + f);
                } else {
                    float f2 = measuredHeight2;
                    path.setLastPoint(nm.O(4.0f), f2 - nm.O(5.0f));
                    this.y.lineTo(0.0f, f2);
                    this.y.lineTo(nm.O(4.0f), nm.O(5.0f) + f2);
                }
                int i3 = (int) this.f;
                Layout.Alignment alignment = Layout.Alignment.ALIGN_NORMAL;
                this.H = new StaticLayout(this.d, textPaint, i3, alignment, 1.0f, 0.0f, false);
                this.I = new StaticLayout(this.e, textPaint2, (int) this.h, alignment, 1.0f, 0.0f, false);
            }
        }

        @Override // android.view.View
        public final boolean onTouchEvent(MotionEvent motionEvent) {
            if (motionEvent.getAction() == 3 || motionEvent.getAction() == 1) {
                setPressed(false);
            }
            if (this.n == 0.0f || !isEnabled()) {
                return false;
            }
            int x = (int) motionEvent.getX();
            int y = (int) motionEvent.getY();
            int action = motionEvent.getAction();
            Rect rect = this.L;
            if (action == 0) {
                boolean contains = rect.contains(x, y);
                this.J = contains;
                if (contains) {
                    this.M.setHotspot(x, y);
                    setPressed(true);
                }
                return this.J;
            }
            boolean z = this.J;
            if (!z) {
                return z;
            }
            if (motionEvent.getAction() == 2 && !rect.contains(x, y)) {
                setPressed(false);
                return false;
            }
            if (motionEvent.getAction() == 1 && rect.contains(x, y)) {
                ChatActivityEnterView chatActivityEnterView = ChatActivityEnterView.this;
                long j = 0;
                if (chatActivityEnterView.W2 && chatActivityEnterView.g1) {
                    chatActivityEnterView.R3.h1(5, 0, chatActivityEnterView.S ? Integer.MAX_VALUE : 0, chatActivityEnterView.G8, 0L, true);
                    cy1 cy1Var = chatActivityEnterView.N0;
                    chatActivityEnterView.G8 = 0L;
                    cy1Var.setEffect(0L);
                } else {
                    chatActivityEnterView.R3.a0(0);
                    MediaController.x().A0(0, 0, false, chatActivityEnterView.S);
                }
                chatActivityEnterView.T3 = null;
                chatActivityEnterView.V3 = null;
                chatActivityEnterView.W3 = null;
                chatActivityEnterView.a2 = 0L;
                chatActivityEnterView.x3 = false;
                sy6 e0 = sy6.e0(chatActivityEnterView.U);
                long j2 = chatActivityEnterView.I3;
                yv1 yv1Var = chatActivityEnterView.H3;
                if (yv1Var != null && yv1Var.B4) {
                    j = yv1Var.b();
                }
                e0.F1(j2, j, null);
                chatActivityEnterView.K2(2, true);
                chatActivityEnterView.Q(true);
            }
            return true;
        }

        public void setCancelToProgress(float f) {
            this.n = f;
        }

        @Override // android.view.View
        public final boolean verifyDrawable(Drawable drawable) {
            return this.M == drawable || super.verifyDrawable(drawable);
        }
    }

    public ChatActivityEnterView(Activity activity, zua zuaVar, yv1 yv1Var, boolean z, wie wieVar) {
        super(activity);
        String str;
        int i;
        yz1 yz1Var;
        this.h = 1.0f;
        this.n = 1.0f;
        this.r = 1.0f;
        this.s = 1.0f;
        this.I = 1.0f;
        this.J = 1.0f;
        this.M = 0.0f;
        byte b = 1;
        this.N = true;
        int i2 = b6f.w0;
        this.U = i2;
        this.V = j5.a(i2);
        this.a0 = 1;
        this.g0 = -1;
        this.p9 = 1;
        this.B0 = true;
        this.C0 = true;
        this.D0 = true;
        this.F0 = new HashMap();
        byte b2 = 0;
        this.G0 = false;
        this.H0 = false;
        this.t1 = new hx1(this, b);
        this.C1 = 1.0f;
        this.F1 = new SparseArray();
        this.Q1 = new Paint(1);
        this.T1 = new int[2];
        this.U1 = new int[2];
        this.Z1 = new sd(this, (byte) 19);
        this.n2 = 1.0f;
        this.X2 = -1;
        this.b3 = true;
        this.v3 = -1.0f;
        this.w3 = nm.M(80.0f);
        this.F3 = new int[2];
        this.Q3 = true;
        this.g4 = -1;
        this.i4 = true;
        this.j4 = new ey1(this, b2);
        this.k4 = new fh0(this);
        this.l4 = new qy1(Integer.class, "translationY", b2);
        this.m4 = new b(Float.class, "scale");
        this.n4 = new d(Float.class, "controlsScale");
        this.o4 = new Paint(1);
        this.B4 = new g(this);
        this.C4 = new cp((int[]) null);
        this.D4 = new Paint(1);
        this.J4 = new RectF();
        this.K4 = new Rect();
        this.L4 = new Rect();
        this.P4 = new ey1(this, (byte) 3);
        this.Q4 = new rx1(this, (byte) 4);
        this.R4 = new rx1(this, (byte) 0);
        this.S4 = new rx1(this, (byte) 1);
        this.T4 = new rx1(this, (byte) 2);
        this.U4 = new rx1(this, (byte) 3);
        this.i5 = 1.0f;
        this.j5 = true;
        this.r5 = new TextPaint(1);
        this.s5 = new Paint(1);
        this.t5 = new Paint(1);
        this.u5 = new Path();
        this.v5 = new Path();
        this.w5 = new RectF();
        this.x5 = new int[2];
        this.y5 = new int[2];
        byte b3 = 15;
        this.B5 = new egi(b3);
        this.c6 = new Paint(2);
        this.e6 = new lw1(this, (byte) 7);
        this.h6 = 1.0f;
        this.i6 = 1.0f;
        this.j6 = 1.0f;
        this.l6 = true;
        this.o6 = new Paint();
        this.p6 = 1.0f;
        this.r6 = new lw1(this, (byte) 12);
        this.u6 = true;
        this.C6 = -1;
        this.K6 = new int[2];
        this.L6 = new int[2];
        this.M6 = new RectF();
        this.O6 = new RectF();
        this.Q6 = new RectF();
        this.Z6 = new lw1(this, b3);
        this.a7 = new ey1(this, (byte) 2);
        this.e7 = new float[2];
        this.f7 = new float[2];
        this.g7 = new int[2];
        this.l7 = new lw1(this, (byte) 23);
        h63 h63Var = h63.h;
        this.m7 = new sn(this, 0L, 280L, h63Var);
        this.n7 = new sn(this, 0L, 280L, h63Var);
        this.o7 = new ec(this, (byte) 4);
        this.r7 = new so2[1];
        this.v7 = new int[2];
        this.x7 = new TextPaint(1);
        this.y7 = new Paint(1);
        this.z7 = new Paint(1);
        this.A7 = new Paint(3);
        this.B7 = new Path();
        this.C7 = new Path();
        this.D7 = new RectF();
        this.F7 = -1L;
        this.M7 = 1.0f;
        this.W7 = new RectF();
        this.X7 = new RectF();
        this.Y7 = new RectF();
        this.Z7 = new RectF();
        this.a8 = new RectF();
        this.b8 = new Paint(1);
        this.c8 = new int[2];
        this.d8 = new int[2];
        this.j8 = new Paint(3);
        this.k8 = new RectF();
        this.l8 = new RectF();
        this.m8 = new Rect();
        this.n8 = new Path();
        this.q8 = new Paint();
        this.r8 = new Rect();
        this.s8 = new RectF();
        this.y8 = new RectF();
        this.z8 = new RectF();
        this.A8 = new Paint(2);
        this.B8 = Float.NaN;
        this.C8 = new int[2];
        this.E8 = new RectF();
        this.q9 = 1;
        this.K8 = new ArrayList();
        this.T8 = -1;
        Paint paint = new Paint(1);
        this.Y8 = paint;
        LinearGradient linearGradient = new LinearGradient(0.0f, 0.0f, 0.0f, 16.0f, new int[]{-1, 16777215}, new float[]{0.0f, 1.0f}, Shader.TileMode.CLAMP);
        this.Z8 = linearGradient;
        this.a9 = new Matrix();
        this.b9 = new sn(this, 0L, 280L, h63Var);
        this.c9 = new sn(this, 0L, 280L, h63Var);
        paint.setXfermode(new PorterDuffXfermode(PorterDuff.Mode.DST_OUT));
        paint.setShader(linearGradient);
        h63 h63Var2 = qc2.V;
        this.f9 = new lc4(0, this, h63Var2, 250L);
        this.g9 = new fo0(1, this, h63Var2, 250L, false);
        this.h9 = new fo0(2, this, h63Var, 320L, false);
        this.i9 = new fo0(3, this, h63Var, 320L, false);
        this.m9 = new int[2];
        this.n9 = new int[2];
        this.N4 = wieVar;
        this.O4 = z;
        this.a3 = z && !nm.E && (yv1Var == null || !yv1Var.isInBubbleMode());
        Paint paint2 = new Paint(1);
        this.I2 = paint2;
        paint2.setColor(M0(aje.Mf));
        setFocusable(true);
        setFocusableInTouchMode(true);
        byte b4 = 0;
        setWillNotDraw(false);
        setClipChildren(false);
        yv7.f(this.U).b(this, yv7.n2);
        yv7.f(this.U).b(this, yv7.q2);
        yv7.f(this.U).b(this, yv7.r2);
        yv7.f(this.U).b(this, yv7.o2);
        yv7.f(this.U).b(this, yv7.d6);
        yv7.f(this.U).b(this, yv7.g4);
        yv7.f(this.U).b(this, yv7.p2);
        yv7.f(this.U).b(this, yv7.m2);
        yv7.f(this.U).b(this, yv7.s);
        yv7.f(this.U).b(this, yv7.t2);
        yv7.f(this.U).b(this, yv7.v2);
        yv7.f(this.U).b(this, yv7.g2);
        yv7.f(this.U).b(this, yv7.B0);
        yv7.f(this.U).b(this, yv7.K);
        yv7.f(this.U).b(this, yv7.p1);
        yv7.f(this.U).b(this, yv7.u2);
        yv7.f(this.U).b(this, yv7.U2);
        yv7.f(this.U).b(this, yv7.b3);
        yv7.f(this.U).b(this, yv7.o5);
        yv7.f(this.U).b(this, yv7.W3);
        yv7.e().b(this, yv7.r4);
        this.G3 = activity;
        this.H3 = yv1Var;
        if (yv1Var != null) {
            this.y3 = yv1Var.getClassGuid();
        }
        this.e2 = zuaVar;
        this.f2 = zuaVar;
        zuaVar.setDelegate(this);
        this.t3 = gj7.g1().getBoolean("send_by_enter", false);
        sx1 sx1Var = new sx1(this, activity, b4);
        this.r2 = sx1Var;
        sx1Var.setClipChildren(false);
        sx1Var.setClipToPadding(false);
        sx1Var.setPadding(0, nm.M(1.0f), 0, 0);
        addView(sx1Var, nqh.d(-1, -2.0f, 83, 0.0f, 1.0f, 0.0f, 0.0f));
        sx1 sx1Var2 = new sx1(this, activity, b);
        this.q2 = sx1Var2;
        sx1Var2.setClipChildren(false);
        sx1Var.addView(sx1Var2, nqh.d(-1, -2.0f, 80, 0.0f, 0.0f, 44.0f, 0.0f));
        ux1 ux1Var = new ux1(this, activity);
        this.U0 = ux1Var;
        ux1Var.setContentDescription(ki6.M0(2131754880, null));
        ux1Var.setFocusable(true);
        int M = nm.M(7.5f);
        ux1Var.setPadding(M, M, M, M);
        int i3 = aje.Fl;
        PorterDuff.Mode mode = PorterDuff.Mode.SRC_IN;
        cke.s(ux1Var, i3, wieVar, mode);
        int i4 = aje.c6;
        int M0 = M0(i4);
        float M2 = nm.M(19.0f);
        int M3 = nm.M(1.0f);
        int M4 = nm.M(3.0f);
        ux1Var.setBackground(aje.U(M2, M0, M3, M4, M3, M4));
        ux1Var.setOnClickListener(new tw1(this, (byte) 3));
        sx1Var2.addView(ux1Var, nqh.d(44, 44.0f, 83, 2.0f, 0.0f, 0.0f, 0.0f));
        U1(false, false);
        ImageView imageView = new ImageView(activity);
        this.V0 = imageView;
        ImageView.ScaleType scaleType = ImageView.ScaleType.CENTER;
        imageView.setScaleType(scaleType);
        imageView.setImageResource(R.drawable.menu_delete_old);
        cke.s(imageView, i3, wieVar, mode);
        int M02 = M0(i4);
        float M5 = nm.M(19.0f);
        int M6 = nm.M(1.0f);
        int M7 = nm.M(3.0f);
        imageView.setBackground(aje.U(M5, M02, M6, M7, M6, M7));
        imageView.setVisibility(8);
        imageView.setContentDescription(ki6.M0(2131753991, null));
        imageView.setOnClickListener(new gd1((Object) this, (Object) wieVar, (byte) 10));
        sx1Var2.addView(imageView, nqh.d(44, 44.0f, 83, 2.0f, 0.0f, 0.0f, 0.0f));
        if (z) {
            int i5 = yv1Var != null ? yv1Var.k4 : -1;
            oje ojeVar = new oje((byte) 3, activity, this);
            this.h2 = ojeVar;
            ojeVar.setOrientation(0);
            ojeVar.setEnabled(false);
            ojeVar.setClipChildren(false);
            sx1Var2.addView(ojeVar, nqh.d(-2, 44.0f, 85, 0.0f, 0.0f, 44.0f, 0.0f));
            if (i5 != 9) {
                ImageView imageView2 = new ImageView(activity);
                this.A2 = imageView2;
                z53 z53Var = new z53(activity, R.drawable.input_notify_on);
                this.i0 = z53Var;
                imageView2.setImageDrawable(z53Var);
                this.i0.a(this.Y2, false);
                if (this.Y2) {
                    str = "AccDescrChanSilentOn";
                    i = 2131754902;
                } else {
                    str = "AccDescrChanSilentOff";
                    i = 2131754903;
                }
                imageView2.setContentDescription(ki6.M0(i, str));
                cke.s(imageView2, i3, wieVar, PorterDuff.Mode.MULTIPLY);
                imageView2.setScaleType(scaleType);
                wu9 d0 = aje.d0(M0(i4), 1, -1);
                yje M8 = cke.M(i4);
                imageView2.setBackground(d0);
                cke.j(imageView2, d0, null, M8, wieVar);
                imageView2.setVisibility((!this.Z2 || ((yz1Var = this.R3) != null && yz1Var.M())) ? 8 : 0);
                ojeVar.addView(imageView2, nqh.o(44, 44));
                imageView2.setOnClickListener(new kha(this, yv1Var, activity, (byte) 2));
            }
            vx1 vx1Var = new vx1(this, activity, b4);
            this.j2 = vx1Var;
            vx1Var.setScaleType(scaleType);
            cke.s(vx1Var, i3, wieVar, PorterDuff.Mode.MULTIPLY);
            vx1Var.setImageResource(R.drawable.msg_input_attach2);
            wu9 d02 = aje.d0(M0(i4), 1, -1);
            yje M9 = cke.M(i4);
            vx1Var.setBackground(d02);
            cke.j(vx1Var, d02, null, M9, wieVar);
            sx1Var2.addView(vx1Var, nqh.e(44, 44, 85));
            vx1Var.setOnClickListener(new tw1(this, (byte) 4));
            vx1Var.setContentDescription(ki6.M0(2131754917, null));
            G2(1);
        }
        ImageView imageView3 = new ImageView(activity);
        this.l2 = imageView3;
        qd qdVar = new qd(activity);
        this.k2 = qdVar;
        imageView3.setImageDrawable(qdVar);
        imageView3.setScaleType(scaleType);
        PorterDuff.Mode mode2 = PorterDuff.Mode.MULTIPLY;
        cke.s(imageView3, i3, wieVar, mode2);
        wu9 d03 = aje.d0(M0(i4), 1, nm.M(16.0f));
        yje M10 = cke.M(i4);
        imageView3.setBackground(d03);
        cke.j(imageView3, d03, null, M10, wieVar);
        sx1Var.addView(imageView3, nqh.d(44, 44.0f, 51, 0.0f, 1.0f, 0.0f, 0.0f));
        imageView3.setContentDescription(ki6.M0(2131755003, null));
        cxh.a(imageView3);
        imageView3.setOnClickListener(new tw1(this, (byte) 8));
        imageView3.setVisibility(8);
        imageView3.setAlpha(0.0f);
        imageView3.setScaleX(0.6f);
        imageView3.setScaleY(0.6f);
        ImageView imageView4 = new ImageView(activity);
        this.m2 = imageView4;
        imageView4.setImageResource(R.drawable.iv_fullscreen);
        imageView4.setScaleType(scaleType);
        cke.s(imageView4, i3, wieVar, mode2);
        wu9 d04 = aje.d0(M0(i4), 1, nm.M(16.0f));
        yje M11 = cke.M(i4);
        imageView4.setBackground(d04);
        cke.j(imageView4, d04, null, M11, wieVar);
        sx1Var.addView(imageView4, nqh.d(44, 44.0f, 53, 0.0f, 1.0f, 0.0f, 0.0f));
        imageView4.setContentDescription(ki6.M0(2131753986, null));
        cxh.a(imageView4);
        imageView4.setOnClickListener(new tw1(this, (byte) 10));
        imageView4.setVisibility(8);
        imageView4.setAlpha(0.0f);
        imageView4.setScaleX(0.6f);
        imageView4.setScaleY(0.6f);
        if (this.T3 != null) {
            f0();
        }
        ImageView imageView5 = new ImageView(activity);
        this.t2 = imageView5;
        imageView5.setImageResource(R.drawable.send_outline);
        imageView5.setScaleType(scaleType);
        imageView5.setVisibility(8);
        cke.s(imageView5, aje.Ql, wieVar, mode);
        sx1Var.addView(imageView5, nqh.e(44, 44, 85));
        sx1 sx1Var3 = new sx1(this, activity, (byte) 2);
        this.s2 = sx1Var3;
        sx1Var3.setClipChildren(false);
        sx1Var3.setClipToPadding(false);
        sx1Var.addView(sx1Var3, nqh.e(100, 44, 85));
        a aVar = new a(this, activity, wieVar);
        this.d1 = aVar;
        aVar.setSoundEffectsEnabled(false);
        sx1Var3.addView(aVar, nqh.e(44, 44, 85));
        aVar.setFocusable(true);
        aVar.setImportantForAccessibility(1);
        Drawable mutate = getResources().getDrawable(R.drawable.input_mic).mutate();
        this.E4 = mutate;
        cke.x(this, mutate, i3, wieVar, mode2);
        Drawable mutate2 = getResources().getDrawable(R.drawable.input_video).mutate();
        this.F4 = mutate2;
        cke.x(this, mutate2, i3, wieVar, mode2);
        ay1 ay1Var = new ay1(this, activity);
        this.f1 = ay1Var;
        ay1Var.setImportantForAccessibility(2);
        int M12 = nm.M(10.0f);
        ay1Var.setPadding(M12, M12, M12, M12);
        aVar.addView(ay1Var, nqh.c(44.0f, 44));
        ImageView imageView6 = new ImageView(activity);
        this.T0 = imageView6;
        imageView6.setVisibility(4);
        imageView6.setScaleType(ImageView.ScaleType.CENTER_INSIDE);
        by1 by1Var = new by1();
        this.H2 = by1Var;
        imageView6.setImageDrawable(by1Var);
        imageView6.setContentDescription(ki6.M0(2131752532, "Cancel"));
        imageView6.setSoundEffectsEnabled(false);
        imageView6.setScaleX(0.1f);
        imageView6.setScaleY(0.1f);
        imageView6.setAlpha(0.0f);
        wu9 d05 = aje.d0(M0(i4), 1, -1);
        yje M13 = cke.M(i4);
        imageView6.setBackground(d05);
        cke.j(imageView6, d05, null, M13, wieVar);
        sx1Var3.addView(imageView6, nqh.e(44, 44, 85));
        imageView6.setOnClickListener(new tw1(this, (byte) 12));
        cy1 cy1Var = new cy1(this, activity, e() ? R.drawable.input_schedule : R.drawable.send_plane_24, wieVar);
        this.N0 = cy1Var;
        cy1Var.setVisibility(4);
        cy1Var.setContentDescription(ki6.M0(2131745196, null));
        cy1Var.setSoundEffectsEnabled(false);
        cy1Var.setScaleX(0.1f);
        cy1Var.setScaleY(0.1f);
        cy1Var.setAlpha(0.0f);
        sx1Var3.addView(cy1Var, nqh.e(100, 44, 85));
        cy1Var.setOnClickListener(new tw1(this, (byte) 16));
        byte b5 = 1;
        cy1Var.setOnLongClickListener(new rw1(this, b5));
        if (nm.E1()) {
            sx1Var3.setOnLongClickListener(new rw1(this, b5));
        }
        qca qcaVar = new qca(activity, wieVar);
        this.M0 = qcaVar;
        qcaVar.setVisibility(4);
        qcaVar.setOnClickListener(new tw1(this, (byte) 19));
        sx1Var3.addView(qcaVar, nqh.e(44, 44, 85));
        f02 f02Var = new f02(activity);
        hua huaVar = (hua) f02Var.c;
        this.J0 = f02Var;
        huaVar.setTextSize(16);
        f02Var.invalidate();
        f02Var.setVisibility(4);
        f02Var.setSoundEffectsEnabled(false);
        f02Var.setScaleX(0.1f);
        f02Var.setScaleY(0.1f);
        f02Var.setAlpha(0.0f);
        f02Var.setPadding(nm.M(14.0f), 0, nm.M(14.0f), 0);
        huaVar.setGravity(21);
        f02Var.invalidate();
        huaVar.setTextColor(M0(i3));
        f02Var.invalidate();
        sx1Var3.addView(f02Var, nqh.e(74, 44, 85));
        f02Var.setOnClickListener(new tw1(this, (byte) 22));
        f02Var.setOnLongClickListener(new rw1(this, b4));
        SharedPreferences f1 = gj7.f1();
        this.p3 = f1.getInt("kbd_height", nm.M(200.0f));
        this.q3 = f1.getInt("kbd_height_land3", nm.M(200.0f));
        d2(false, false);
        Q(false);
        L();
        e0();
    }

    /* JADX WARN: Code restructure failed: missing block: B:82:0x0131, code lost:
    
        if (r4 != null) goto L72;
     */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r11v4 */
    /* JADX WARN: Type inference failed for: r11v5, types: [int] */
    /* JADX WARN: Type inference failed for: r11v9 */
    /* JADX WARN: Type inference failed for: r12v5 */
    /* JADX WARN: Type inference failed for: r12v6, types: [int] */
    /* JADX WARN: Type inference failed for: r12v8 */
    /* JADX WARN: Type inference failed for: r15v0 */
    /* JADX WARN: Type inference failed for: r15v1, types: [int] */
    /* JADX WARN: Type inference failed for: r15v3 */
    /* JADX WARN: Type inference failed for: r15v4, types: [int] */
    /* JADX WARN: Type inference failed for: r15v6 */
    /* JADX WARN: Type inference failed for: r15v7 */
    /* JADX WARN: Type inference failed for: r5v19, types: [java.util.ArrayList] */
    /* JADX WARN: Type inference failed for: r5v20 */
    /* JADX WARN: Type inference failed for: r5v24 */
    /* JADX WARN: Type inference failed for: r5v27 */
    /* JADX WARN: Type inference failed for: r5v30 */
    /* JADX WARN: Type inference failed for: r5v38 */
    /* JADX WARN: Type inference failed for: r5v39 */
    /* JADX WARN: Type inference failed for: r6v13 */
    /* JADX WARN: Type inference failed for: r6v14, types: [int] */
    /* JADX WARN: Type inference failed for: r6v15, types: [int] */
    /* JADX WARN: Type inference failed for: r6v20, types: [java.util.ArrayList] */
    /* JADX WARN: Type inference failed for: r6v21 */
    /* JADX WARN: Type inference failed for: r6v22 */
    /* JADX WARN: Type inference failed for: r6v23 */
    /* JADX WARN: Type inference failed for: r6v24 */
    /* JADX WARN: Type inference failed for: r6v26 */
    /* JADX WARN: Type inference failed for: r6v27 */
    /* JADX WARN: Type inference failed for: r6v5 */
    /* JADX WARN: Type inference failed for: r6v6, types: [int] */
    /* JADX WARN: Type inference failed for: r6v7, types: [int] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static boolean O(int i, long j, org.telegram.ui.ActionBar.e eVar, CharSequence charSequence) {
        nn[] nnVarArr;
        boolean z;
        int i2;
        int i3;
        vub P0;
        TLRPC.TL_messages_stickerSet b0;
        Object obj;
        int i4;
        ArrayList<TLRPC.Document> arrayList;
        ArrayList<TLRPC.Document> arrayList2;
        Object obj2;
        ArrayList<TLRPC.Document> arrayList3;
        boolean z2 = false;
        if (charSequence != null && eVar != null && !b6f.h(i).p() && b6f.h(i).e() != j && (charSequence instanceof Spanned) && (nnVarArr = (nn[]) ((Spanned) charSequence).getSpans(0, charSequence.length(), nn.class)) != null) {
            int i5 = 0;
            while (i5 < nnVarArr.length) {
                nn nnVar = nnVarArr[i5];
                if (nnVar != null) {
                    TLRPC.Document document = nnVar.document;
                    if (document == null) {
                        i3 = i;
                        document = cn.e(i3, nnVar.getDocumentId());
                    } else {
                        i3 = i;
                    }
                    long documentId = nnVarArr[i5].getDocumentId();
                    if (document == null) {
                        ArrayList u0 = sy6.e0(i3).u0(5);
                        int size = u0.size();
                        ?? r12 = z2;
                        ?? r6 = u0;
                        while (r12 < size) {
                            Object obj3 = r6.get(r12);
                            int i6 = r12 + 1;
                            TLRPC.TL_messages_stickerSet tL_messages_stickerSet = (TLRPC.TL_messages_stickerSet) obj3;
                            if (tL_messages_stickerSet != null && (arrayList3 = tL_messages_stickerSet.documents) != null && !arrayList3.isEmpty()) {
                                ArrayList<TLRPC.Document> arrayList4 = tL_messages_stickerSet.documents;
                                int size2 = arrayList4.size();
                                ?? r15 = z2;
                                r6 = r6;
                                while (r15 < size2) {
                                    TLRPC.Document document2 = arrayList4.get(r15);
                                    int i7 = r15 + 1;
                                    z = z2;
                                    TLRPC.Document document3 = document2;
                                    i2 = i5;
                                    obj2 = r6;
                                    if (document3.id == documentId) {
                                        document = document3;
                                        break;
                                    }
                                    r6 = obj2;
                                    i5 = i2;
                                    z2 = z;
                                    r15 = i7;
                                }
                            }
                            z = z2;
                            i2 = i5;
                            obj2 = r6;
                            if (document != null) {
                                break;
                            }
                            r6 = obj2;
                            i5 = i2;
                            z2 = z;
                            r12 = i6;
                        }
                    }
                    z = z2;
                    i2 = i5;
                    if (document == null) {
                        ArrayList arrayList5 = sy6.e0(i3).w0[1];
                        int size3 = arrayList5.size();
                        ?? r11 = z;
                        ?? r5 = arrayList5;
                        while (r11 < size3) {
                            Object obj4 = r5.get(r11);
                            int i8 = r11 + 1;
                            rrc rrcVar = (rrc) obj4;
                            if (rrcVar != null && (arrayList2 = rrcVar.covers) != null && !arrayList2.isEmpty()) {
                                ArrayList<TLRPC.Document> arrayList6 = rrcVar.covers;
                                int size4 = arrayList6.size();
                                ?? r152 = z;
                                r5 = r5;
                                while (r152 < size4) {
                                    TLRPC.Document document4 = arrayList6.get(r152);
                                    int i9 = r152 + 1;
                                    TLRPC.Document document5 = document4;
                                    obj = r5;
                                    i4 = size3;
                                    if (document5.id == documentId) {
                                        document = document5;
                                        break;
                                    }
                                    r5 = obj;
                                    size3 = i4;
                                    r152 = i9;
                                }
                            }
                            obj = r5;
                            i4 = size3;
                            if (document == null) {
                                if (rrcVar instanceof trc) {
                                    arrayList = ((trc) rrcVar).documents;
                                } else {
                                    if ((rrcVar instanceof vrc) && rrcVar.set != null) {
                                        f8c f8cVar = new f8c();
                                        f8cVar.id = rrcVar.set.id;
                                        TLRPC.TL_messages_stickerSet o0 = sy6.e0(i3).o0(f8cVar, true);
                                        if (o0 != null) {
                                            arrayList = o0.documents;
                                        }
                                    }
                                    arrayList = null;
                                }
                                if (arrayList != null && !arrayList.isEmpty()) {
                                    int size5 = arrayList.size();
                                    ?? r62 = z;
                                    while (true) {
                                        if (r62 >= size5) {
                                            break;
                                        }
                                        TLRPC.Document document6 = arrayList.get(r62);
                                        r62++;
                                        TLRPC.Document document7 = document6;
                                        if (document7.id == documentId) {
                                            document = document7;
                                            break;
                                        }
                                    }
                                }
                                if (document != null) {
                                    break;
                                }
                                r5 = obj;
                                size3 = i4;
                                r11 = i8;
                            } else {
                                break;
                            }
                        }
                    }
                    if (document != null && (P0 = gj7.w1(i3).P0(-j)) != null && P0.emojiset != null && (b0 = sy6.e0(i3).b0(P0.emojiset)) != null) {
                        ArrayList<TLRPC.Document> arrayList7 = b0.documents;
                        int size6 = arrayList7.size();
                        ?? r63 = z;
                        while (r63 < size6) {
                            TLRPC.Document document8 = arrayList7.get(r63);
                            r63++;
                            if (document8.id == documentId) {
                                return z;
                            }
                        }
                    }
                    if (document == null || !xa7.z3(document)) {
                        u41.b0(eVar).r(document, nm.X2(ki6.M0(2131743313, "UnlockPremiumEmojiHint")), ki6.M0(2131746599, "PremiumMore"), new xh0(eVar, (byte) 1)).j();
                        return true;
                    }
                } else {
                    z = z2;
                    i2 = i5;
                }
                i5 = i2 + 1;
                z2 = z;
            }
        }
        return z2;
    }

    public static void Z1(View view, boolean z, Paint paint) {
        if (view != null) {
            if (z) {
                view.setLayerType(2, paint);
            } else if (view.getLayerType() != 0) {
                view.setLayerType(0, null);
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public xa7 getThreadMessage() {
        yv1 yv1Var = this.H3;
        if (yv1Var != null) {
            return yv1Var.q4;
        }
        return null;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public int getThreadMessageId() {
        xa7 xa7Var;
        yv1 yv1Var = this.H3;
        if (yv1Var == null || (xa7Var = yv1Var.q4) == null) {
            return 0;
        }
        return xa7Var.j1();
    }

    private String getTopicKeyString() {
        yv1 yv1Var = this.H3;
        if (yv1Var == null || !yv1Var.B4) {
            return String.valueOf(this.I3);
        }
        return this.I3 + "_" + yv1Var.b();
    }

    public static ValueAnimator i3(ValueAnimator valueAnimator, float f, float f2, final float f3, float f4, ValueAnimator.AnimatorUpdateListener animatorUpdateListener) {
        if (valueAnimator != null) {
            valueAnimator.cancel();
        }
        ValueAnimator ofFloat = ValueAnimator.ofFloat(f, f2);
        ofFloat.addUpdateListener(animatorUpdateListener);
        final float f5 = 1.6f * f3;
        ofFloat.setDuration((long) (1000.0f * f5));
        ofFloat.setStartDelay(0L);
        final float f6 = 1.0f - f4;
        ofFloat.setInterpolator(new TimeInterpolator() { // from class: ww1
            @Override // android.animation.TimeInterpolator
            public final float getInterpolation(float f7) {
                float f8 = ChatActivityEnterView.s9;
                float d = lbf.d(f5 * f7, f3, f6);
                if (f7 >= 1.0f) {
                    return 1.0f;
                }
                return d;
            }
        });
        ofFloat.start();
        return ofFloat;
    }

    public static float j3(View view) {
        float f;
        if (view == null || !view.isShown()) {
            return 0.0f;
        }
        if (view instanceof ViewGroup) {
            ViewGroup viewGroup = (ViewGroup) view;
            f = 0.0f;
            for (int i = 0; i < viewGroup.getChildCount(); i++) {
                View childAt = viewGroup.getChildAt(i);
                if (childAt.getVisibility() == 0) {
                    f = Math.max(f, childAt.getAlpha());
                }
            }
        } else {
            f = 1.0f;
        }
        while (view != null) {
            f *= view.getAlpha();
            view = view.getParent() instanceof View ? (View) view.getParent() : null;
        }
        return Utilities.i(f, 1.0f, 0.0f);
    }

    public static CharSequence s(ArrayList arrayList, CharSequence charSequence, Paint.FontMetricsInt fontMetricsInt) {
        boolean z;
        boolean z2;
        Collections.sort(arrayList, sy6.j2);
        SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder(gt4.a(charSequence, false));
        Object[] spans = spannableStringBuilder.getSpans(0, spannableStringBuilder.length(), Object.class);
        if (spans != null && spans.length > 0) {
            for (Object obj : spans) {
                spannableStringBuilder.removeSpan(obj);
            }
        }
        boolean z3 = true;
        if (arrayList != null) {
            for (int i = 0; i < arrayList.size(); i++) {
                try {
                    TLRPC.MessageEntity messageEntity = (TLRPC.MessageEntity) arrayList.get(i);
                    if (messageEntity.offset + messageEntity.length <= spannableStringBuilder.length()) {
                        if (messageEntity instanceof TLRPC.TL_inputMessageEntityMentionName) {
                            if (messageEntity.offset + messageEntity.length < spannableStringBuilder.length() && spannableStringBuilder.charAt(messageEntity.offset + messageEntity.length) == ' ') {
                                messageEntity.length++;
                            }
                            k3f k3fVar = new k3f("" + ((TLRPC.TL_inputMessageEntityMentionName) messageEntity).user_id.user_id, 3, null);
                            int i2 = messageEntity.offset;
                            spannableStringBuilder.setSpan(k3fVar, i2, messageEntity.length + i2, 33);
                        } else if (messageEntity instanceof TLRPC.TL_messageEntityMentionName) {
                            if (messageEntity.offset + messageEntity.length < spannableStringBuilder.length() && spannableStringBuilder.charAt(messageEntity.offset + messageEntity.length) == ' ') {
                                messageEntity.length++;
                            }
                            k3f k3fVar2 = new k3f("" + ((TLRPC.TL_messageEntityMentionName) messageEntity).user_id, 3, null);
                            int i3 = messageEntity.offset;
                            spannableStringBuilder.setSpan(k3fVar2, i3, messageEntity.length + i3, 33);
                        } else if (messageEntity instanceof TLRPC.TL_messageEntityCode) {
                            she sheVar = new she();
                            sheVar.a |= 4;
                            the theVar = new the(sheVar, 0);
                            int i4 = messageEntity.offset;
                            sy6.f(theVar, i4, messageEntity.length + i4, spannableStringBuilder, true);
                        } else if (!(messageEntity instanceof TLRPC.TL_messageEntityPre)) {
                            if (messageEntity instanceof TLRPC.TL_messageEntityBold) {
                                she sheVar2 = new she();
                                sheVar2.a |= 1;
                                the theVar2 = new the(sheVar2, 0);
                                int i5 = messageEntity.offset;
                                sy6.f(theVar2, i5, messageEntity.length + i5, spannableStringBuilder, true);
                            } else if (messageEntity instanceof TLRPC.TL_messageEntityItalic) {
                                she sheVar3 = new she();
                                sheVar3.a |= 2;
                                the theVar3 = new the(sheVar3, 0);
                                int i6 = messageEntity.offset;
                                sy6.f(theVar3, i6, messageEntity.length + i6, spannableStringBuilder, true);
                            } else if (messageEntity instanceof TLRPC.TL_messageEntityStrike) {
                                she sheVar4 = new she();
                                sheVar4.a |= 8;
                                the theVar4 = new the(sheVar4, 0);
                                int i7 = messageEntity.offset;
                                sy6.f(theVar4, i7, messageEntity.length + i7, spannableStringBuilder, true);
                            } else if (messageEntity instanceof TLRPC.TL_messageEntityUnderline) {
                                she sheVar5 = new she();
                                sheVar5.a |= 16;
                                the theVar5 = new the(sheVar5, 0);
                                int i8 = messageEntity.offset;
                                sy6.f(theVar5, i8, messageEntity.length + i8, spannableStringBuilder, true);
                            } else if (messageEntity instanceof TLRPC.TL_messageEntityTextUrl) {
                                j3f j3fVar = new j3f(messageEntity.url, null);
                                int i9 = messageEntity.offset;
                                spannableStringBuilder.setSpan(j3fVar, i9, messageEntity.length + i9, 33);
                            } else if (messageEntity instanceof TLRPC.TL_messageEntityFormattedDate) {
                                she sheVar6 = new she();
                                sheVar6.a |= 128;
                                int i10 = messageEntity.offset;
                                sheVar6.b = i10;
                                sheVar6.c = i10 + messageEntity.length;
                                sheVar6.d = messageEntity;
                                int i11 = messageEntity.offset;
                                gt4 gt4Var = new gt4(spannableStringBuilder.subSequence(i11, messageEntity.length + i11).toString(), sheVar6, (TLRPC.TL_messageEntityFormattedDate) messageEntity);
                                int i12 = messageEntity.offset;
                                spannableStringBuilder.setSpan(gt4Var, i12, messageEntity.length + i12, 33);
                            } else if (messageEntity instanceof TLRPC.TL_messageEntitySpoiler) {
                                she sheVar7 = new she();
                                sheVar7.a |= 256;
                                the theVar6 = new the(sheVar7, 0);
                                int i13 = messageEntity.offset;
                                sy6.f(theVar6, i13, messageEntity.length + i13, spannableStringBuilder, true);
                            } else if (messageEntity instanceof TLRPC.TL_messageEntityCustomEmoji) {
                                TLRPC.TL_messageEntityCustomEmoji tL_messageEntityCustomEmoji = (TLRPC.TL_messageEntityCustomEmoji) messageEntity;
                                nn nnVar = tL_messageEntityCustomEmoji.document != null ? new nn(tL_messageEntityCustomEmoji.document, fontMetricsInt) : new nn(tL_messageEntityCustomEmoji.document_id, fontMetricsInt);
                                int i14 = messageEntity.offset;
                                spannableStringBuilder.setSpan(nnVar, i14, messageEntity.length + i14, 33);
                            }
                        }
                    }
                } catch (Exception e) {
                    tg4.g(e, true);
                }
            }
        }
        if (arrayList != null) {
            TreeSet treeSet = new TreeSet();
            HashMap hashMap = new HashMap();
            for (int i15 = 0; i15 < arrayList.size(); i15++) {
                TLRPC.MessageEntity messageEntity2 = (TLRPC.MessageEntity) arrayList.get(i15);
                if (messageEntity2.offset + messageEntity2.length <= spannableStringBuilder.length()) {
                    int i16 = messageEntity2.offset;
                    int i17 = messageEntity2.length + i16;
                    if (messageEntity2 instanceof TLRPC.TL_messageEntityBlockquote) {
                        treeSet.add(Integer.valueOf(i16));
                        treeSet.add(Integer.valueOf(i17));
                        hashMap.put(Integer.valueOf(i16), Integer.valueOf((hashMap.containsKey(Integer.valueOf(i16)) ? ((Integer) hashMap.get(Integer.valueOf(i16))).intValue() : 0) | (messageEntity2.collapsed ? 16 : 1)));
                        hashMap.put(Integer.valueOf(i17), Integer.valueOf((hashMap.containsKey(Integer.valueOf(i17)) ? ((Integer) hashMap.get(Integer.valueOf(i17))).intValue() : 0) | 2));
                    }
                }
            }
            Iterator it = treeSet.iterator();
            int i18 = 0;
            int i19 = 0;
            boolean z4 = false;
            while (it.hasNext()) {
                Integer num = (Integer) it.next();
                int intValue = num.intValue();
                int intValue2 = ((Integer) hashMap.get(num)).intValue();
                if (i18 != intValue) {
                    int i20 = intValue - 1;
                    z2 = z3;
                    int i21 = (i20 < 0 || i20 >= spannableStringBuilder.length() || spannableStringBuilder.charAt(i20) != '\n') ? intValue : intValue - 1;
                    if (i19 > 0) {
                        fa9.e(spannableStringBuilder, i18, i21, z4);
                    }
                    i18 = intValue + 1;
                    if (i18 >= spannableStringBuilder.length() || spannableStringBuilder.charAt(intValue) != '\n') {
                        i18 = intValue;
                    }
                } else {
                    z2 = z3;
                }
                if ((intValue2 & 2) != 0) {
                    i19--;
                }
                if ((intValue2 & 1) != 0 || (intValue2 & 16) != 0) {
                    i19++;
                    z4 = (intValue2 & 16) != 0 ? z2 : false;
                }
                z3 = z2;
            }
            z = z3;
            if (i18 < spannableStringBuilder.length() && i19 > 0) {
                fa9.e(spannableStringBuilder, i18, spannableStringBuilder.length(), z4);
            }
        } else {
            z = true;
        }
        CharSequence m = nz3.m(new SpannableStringBuilder(spannableStringBuilder), fontMetricsInt, false, null, 0);
        if (arrayList != null) {
            try {
                for (int size = arrayList.size() - 1; size >= 0; size--) {
                    TLRPC.MessageEntity messageEntity3 = (TLRPC.MessageEntity) arrayList.get(size);
                    if ((messageEntity3 instanceof TLRPC.TL_messageEntityPre) && messageEntity3.offset + messageEntity3.length <= m.length()) {
                        if (!(m instanceof Spannable)) {
                            m = new SpannableStringBuilder(m);
                        }
                        ((SpannableStringBuilder) m).insert(messageEntity3.offset + messageEntity3.length, (CharSequence) "```\n");
                        SpannableStringBuilder spannableStringBuilder2 = (SpannableStringBuilder) m;
                        int i22 = messageEntity3.offset;
                        StringBuilder sb = new StringBuilder();
                        sb.append("```");
                        String str = messageEntity3.language;
                        if (str == null) {
                            str = "";
                        }
                        sb.append(str);
                        sb.append("\n");
                        spannableStringBuilder2.insert(i22, (CharSequence) sb.toString());
                    }
                }
            } catch (Exception e2) {
                tg4.g(e2, z);
            }
        }
        return m;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void setHintGlass(ym5 ym5Var) {
        yv1 yv1Var = this.H3;
        if (yv1Var != null) {
            ym5Var.l(yv1Var.P, null);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void setSlowModeButtonVisible(boolean z) {
        int i;
        int i2 = z ? 0 : 8;
        f02 f02Var = this.J0;
        f02Var.setVisibility(i2);
        if (z) {
            i = nm.M(f02Var.b ? 26.0f : 16.0f);
        } else {
            i = 0;
        }
        uy1 uy1Var = this.I0;
        if (uy1Var == null || uy1Var.getPaddingRight() == i) {
            return;
        }
        this.I0.setPadding(0, nm.M(9.0f), i, nm.M(10.0f));
    }

    public static int u3(int[] iArr, int i) {
        for (int i2 = 0; i2 < 7; i2++) {
            if (i <= iArr[i2]) {
                return i2;
            }
        }
        return 7;
    }

    public static float v3(int i) {
        int i2 = i * 668265261;
        int i3 = (i2 ^ (i2 >>> 15)) * (-2048144789);
        return ((i3 ^ (i3 >>> 13)) >>> 8) / 1.6777216E7f;
    }

    public static int w3(int i) {
        return (Color.blue(i) + ((Color.green(i) * 6) + (Color.red(i) * 3))) / 10;
    }

    public static float y3(float f, float f2, float f3) {
        float i = Utilities.i((f3 - f) / (f2 - f), 1.0f, 0.0f);
        return emb.B(i, 2.0f, 3.0f, i * i);
    }

    public static float z3(float f, float f2, float f3, float f4, float f5, float f6) {
        return emb.A(f6, 0.2f, 0.9f, Utilities.i((((float) Math.hypot(f3 - f, f4 - f2)) / Math.max(1.0f, Math.abs(f5))) * 1.1f, 0.6f, 0.26f));
    }

    public final AnimatorSet A() {
        AnimatorSet animatorSet = new AnimatorSet();
        oje ojeVar = this.h2;
        animatorSet.playTogether(ObjectAnimator.ofFloat(ojeVar, (Property<oje, Float>) View.SCALE_X, 1.0f), ObjectAnimator.ofFloat(ojeVar, (Property<oje, Float>) View.SCALE_Y, 1.0f));
        return animatorSet;
    }

    /* JADX WARN: Removed duplicated region for block: B:41:0x01f9  */
    /* JADX WARN: Removed duplicated region for block: B:43:0x0238  */
    /* JADX WARN: Removed duplicated region for block: B:46:0x023b  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void A0(FrameLayout frameLayout, Canvas canvas, float f, float f2, float f3, float f4) {
        in0 in0Var;
        fe9 fe9Var = this.l1;
        float trimProgress = (fe9Var == null || !this.M1) ? 0.0f : fe9Var.getTrimProgress();
        if (trimProgress <= 0.0f || this.l1.getVisibility() != 0) {
            return;
        }
        fe9 fe9Var2 = this.l1;
        if (fe9Var2.V0 == null && f4 > f3) {
            fe9Var2.getLocationInWindow(this.x5);
            float trimHandleX = this.l1.getTrimHandleX() + r10[0];
            float O = nm.O(6.0f);
            float O2 = nm.O(11.0f);
            float trimWindowTop = ((this.l1.getTrimWindowTop() + r10[1]) - nm.O(4.0f)) - O;
            ykf ykfVar = this.u1;
            in0 in0Var2 = null;
            nkf nkfVar = ykfVar != null ? ykfVar.R : null;
            float fieldBottomInWindow = nkfVar != null ? nkfVar.getFieldBottomInWindow() : Float.NaN;
            if (!Float.isNaN(fieldBottomInWindow) && trimWindowTop < nm.O(2.0f) + fieldBottomInWindow && trimWindowTop > fieldBottomInWindow - nm.O(40.0f)) {
                trimWindowTop = Math.min(nm.O(2.0f) + fieldBottomInWindow, (trimWindowTop + O) - nm.O(2.0f));
            }
            String trimBubbleText = this.l1.getTrimBubbleText();
            float M = nm.M(13.0f);
            TextPaint textPaint = this.r5;
            textPaint.setTextSize(M);
            textPaint.setTypeface(nm.r1("fonts/rmedium.ttf"));
            textPaint.setColor(-1);
            float measureText = textPaint.measureText(trimBubbleText);
            float O3 = nm.O(23.0f) + measureText;
            float O4 = nm.O(29.0f);
            float max = Math.max(nm.M(8.0f), Math.min((nm.q.x - nm.M(8.0f)) - O3, trimHandleX - (O3 / 2.0f)));
            RectF rectF = this.w5;
            rectF.set(max, trimWindowTop - O4, max + O3, trimWindowTop);
            float i = Utilities.i(trimHandleX, rectF.right - nm.M(16.0f), rectF.left + nm.M(16.0f));
            this.u5.rewind();
            float f5 = O4 / 2.0f;
            this.u5.addRoundRect(rectF, f5, f5, Path.Direction.CW);
            this.v5.rewind();
            float f6 = i - O2;
            this.v5.moveTo(f6, trimWindowTop - nm.O(2.0f));
            this.v5.lineTo(f6, trimWindowTop);
            float f7 = trimWindowTop + O;
            float f8 = trimWindowTop;
            this.v5.cubicTo(i - nm.O(6.5f), f8, i - nm.O(3.2f), f7, i, f7);
            Path path = this.v5;
            float O5 = nm.O(3.2f) + i;
            float O6 = nm.O(6.5f) + i;
            float f9 = i + O2;
            path.cubicTo(O5, f7, O6, f8, f9, f8);
            this.v5.lineTo(f9, f8 - nm.O(2.0f));
            this.v5.close();
            this.u5.op(this.v5, Path.Op.UNION);
            canvas.save();
            canvas.translate(-f, -f2);
            canvas.clipRect(-100000.0f, f3, 100000.0f, f4);
            float V1 = nm.V1(0.8f, 1.0f, trimProgress);
            canvas.scale(V1, V1, i, f7);
            canvas.translate(0.0f, (1.0f - trimProgress) * nm.M(6.0f));
            kn0 kn0Var = this.N1;
            if (kn0Var != null) {
                boolean z = frameLayout != this;
                in0Var2 = z ? this.z5 : this.A5;
                if (in0Var2 == null) {
                    in0Var = kn0Var.c(frameLayout, this.B5, false);
                    in0Var.s(0.0f);
                    in0Var.a0 = 0.0f;
                    if (z) {
                        this.z5 = in0Var;
                    } else {
                        this.A5 = in0Var;
                    }
                    if (in0Var != null) {
                        canvas.save();
                        canvas.clipPath(this.u5);
                        canvas.translate(f, f2);
                        in0Var.setBounds((int) Math.floor(rectF.left - f), (int) Math.floor(rectF.top - f2), (int) Math.ceil(rectF.right - f), (int) Math.ceil(f7 - f2));
                        in0Var.setAlpha((int) (trimProgress * 255.0f));
                        in0Var.draw(canvas);
                        canvas.restore();
                    }
                    int q1 = aje.q1((in0Var == null ? 0.5f : 0.6f) * trimProgress, -16777216);
                    Paint paint = this.s5;
                    paint.setColor(q1);
                    canvas.drawPath(this.u5, paint);
                    Paint.Style style = Paint.Style.STROKE;
                    Paint paint2 = this.t5;
                    paint2.setStyle(style);
                    paint2.setStrokeWidth(nm.O(0.66f));
                    paint2.setColor(aje.q1(0.16f * trimProgress, -1));
                    canvas.drawPath(this.u5, paint2);
                    textPaint.setAlpha((int) (trimProgress * 255.0f));
                    canvas.drawText(trimBubbleText, rectF.centerX() - (measureText / 2.0f), rectF.centerY() - ((textPaint.ascent() + textPaint.descent()) / 2.0f), textPaint);
                    canvas.restore();
                }
            }
            in0Var = in0Var2;
            if (in0Var != null) {
            }
            int q12 = aje.q1((in0Var == null ? 0.5f : 0.6f) * trimProgress, -16777216);
            Paint paint3 = this.s5;
            paint3.setColor(q12);
            canvas.drawPath(this.u5, paint3);
            Paint.Style style2 = Paint.Style.STROKE;
            Paint paint22 = this.t5;
            paint22.setStyle(style2);
            paint22.setStrokeWidth(nm.O(0.66f));
            paint22.setColor(aje.q1(0.16f * trimProgress, -1));
            canvas.drawPath(this.u5, paint22);
            textPaint.setAlpha((int) (trimProgress * 255.0f));
            canvas.drawText(trimBubbleText, rectF.centerX() - (measureText / 2.0f), rectF.centerY() - ((textPaint.ascent() + textPaint.descent()) / 2.0f), textPaint);
            canvas.restore();
        }
    }

    public boolean A1() {
        return true;
    }

    /* JADX WARN: Code restructure failed: missing block: B:91:0x01b9, code lost:
    
        if (android.text.TextUtils.isEmpty(r1 == null ? "" : nm.q1(r1.getTextToUse())) == false) goto L120;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void A2(boolean z) {
        vx1 vx1Var;
        if (this.O4) {
            yv1 yv1Var = this.H3;
            boolean z2 = (yv1Var == null || yv1Var.k6) ? z : false;
            boolean N0 = N0();
            boolean z3 = this.p9 != 1 && this.I3 > 0;
            vx1 vx1Var2 = this.p2;
            boolean z4 = vx1Var2 != null && vx1Var2.getVisibility() == 0;
            byte b = 8;
            if (!N0 && !this.h3 && this.f3 == null) {
                vx1 vx1Var3 = this.p2;
                if (vx1Var3 != null) {
                    vx1Var3.setVisibility(8);
                }
            } else if (this.f3 != null) {
                if (Z0() && this.X2 == 1 && this.f3.is_persistent) {
                    vx1 vx1Var4 = this.p2;
                    if (vx1Var4 != null && vx1Var4.getVisibility() != 8) {
                        this.p2.setVisibility(8);
                    }
                } else {
                    X();
                    if (this.p2.getVisibility() != 0) {
                        this.p2.setVisibility(0);
                    }
                    this.M2.a(R.drawable.input_bot2, true);
                    this.p2.setContentDescription(ki6.M0(2131754914, "AccDescrBotKeyboard"));
                }
            } else if (z3) {
                vx1 vx1Var5 = this.p2;
                if (vx1Var5 != null) {
                    vx1Var5.setVisibility(8);
                }
            } else {
                X();
                this.M2.a(R.drawable.input_bot1, true);
                this.p2.setContentDescription(ki6.M0(2131754915, "AccDescrBotCommands"));
                this.p2.setVisibility(0);
            }
            if (z3) {
                Y();
            }
            vx1 vx1Var6 = this.p2;
            boolean z5 = (vx1Var6 != null && vx1Var6.getVisibility() == 0) != z4;
            ar0 ar0Var = this.p0;
            byte b2 = 2;
            if (ar0Var != null) {
                boolean z6 = ar0Var.x;
                ar0Var.setWebView(this.p9 == 3);
                ar0 ar0Var2 = this.p0;
                String M0 = this.p9 == 2 ? ki6.M0(2131752834, null) : this.m0;
                if (M0 == null) {
                    ar0Var2.getClass();
                    M0 = ki6.M0(2131752834, null);
                }
                String str = ar0Var2.n;
                boolean z7 = str == null || !str.equals(M0);
                ar0Var2.n = M0;
                ar0Var2.r = null;
                ar0Var2.requestLayout();
                nm.Y3(this.p0, z3, 0.5f, true, z2);
                z5 = z5 || z7 || z6 != this.p0.x;
            }
            if (z5 && z2) {
                ux1 ux1Var = this.U0;
                Float valueOf = Float.valueOf(ux1Var.getX());
                HashMap hashMap = this.F0;
                hashMap.put(ux1Var, valueOf);
                uy1 uy1Var = this.I0;
                if (uy1Var != null) {
                    hashMap.put(uy1Var, Float.valueOf(uy1Var.getX()));
                }
                vx1 vx1Var7 = this.p2;
                boolean z8 = vx1Var7 != null && vx1Var7.getVisibility() == 0;
                if (z8 != z4 && (vx1Var = this.p2) != null) {
                    vx1Var.setVisibility(0);
                    if (z8) {
                        this.p2.setAlpha(0.0f);
                        this.p2.setScaleX(0.1f);
                        this.p2.setScaleY(0.1f);
                    } else if (!z8) {
                        this.p2.setAlpha(1.0f);
                        this.p2.setScaleX(1.0f);
                        this.p2.setScaleY(1.0f);
                    }
                    nm.X3(this.p2, z8, 0.1f, true, 1.0f, true, new pw1(this, b));
                }
            }
            vx1 vx1Var8 = this.p2;
            if (vx1Var8 != null && vx1Var8.getVisibility() == 0) {
                uy1 uy1Var2 = this.I0;
            }
            b2 = this.t7;
            G2(b2);
        }
    }

    public final boolean B() {
        ar0 ar0Var = this.p0;
        return ar0Var != null && ar0Var.w;
    }

    /* JADX WARN: Code restructure failed: missing block: B:23:0x0114, code lost:
    
        if (r21.i0 != r3.size()) goto L28;
     */
    /* JADX WARN: Removed duplicated region for block: B:26:0x01a2  */
    /* JADX WARN: Removed duplicated region for block: B:29:0x0208  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void B0(Canvas canvas, fy1 fy1Var) {
        float f;
        Bitmap bitmap;
        Paint paint;
        long j = this.a2;
        if (j <= 0) {
            j = fy1Var.getVideoLength();
        }
        if (j <= 0 || fy1Var.getWidth() == 0) {
            return;
        }
        long e = g59.e((long) (Math.max(0.0f, fy1Var.getRightProgress() - fy1Var.getLeftProgress()) * j), 1000.0f, 1);
        if (e != this.F7 || this.E7 == null) {
            this.F7 = e;
            this.E7 = String.format(Locale.US, "%d:%02d", Long.valueOf(e / 60), Long.valueOf(e % 60));
        }
        float M = nm.M(12.0f);
        TextPaint textPaint = this.x7;
        textPaint.setTextSize(M);
        textPaint.setTypeface(nm.o());
        textPaint.setColor(-1);
        float O = nm.O(9.0f) + nm.O(24.0f) + textPaint.measureText(this.E7);
        float O2 = nm.O(22.0f);
        float width = fy1Var.getWidth() - nm.M(24.0f);
        float leftProgress = (fy1Var.getLeftProgress() * width) + nm.M(12.0f);
        float rightProgress = (fy1Var.getRightProgress() * width) + nm.M(12.0f);
        float f2 = (leftProgress + rightProgress) / 2.0f;
        float height = fy1Var.getHeight() / 2.0f;
        if (rightProgress - leftProgress >= nm.M(16.0f) + O) {
            RectF rectF = nm.P;
            float f3 = O / 2.0f;
            float f4 = O2 / 2.0f;
            rectF.set(f2 - f3, height - f4, f2 + f3, height + f4);
            canvas.save();
            this.C7.rewind();
            this.C7.addRoundRect(rectF, f4, f4, Path.Direction.CW);
            canvas.clipPath(this.C7);
            ArrayList arrayList = fy1Var.w;
            RectF rectF2 = fy1Var.j0;
            boolean z = fy1Var.S;
            RectF rectF3 = this.D7;
            if (z && !arrayList.isEmpty() && fy1Var.getMeasuredWidth() != 0) {
                fy1Var.g(rectF2);
                if (fy1Var.h0 != null) {
                    f = 2.0f;
                } else {
                    f = 2.0f;
                }
                int max = Math.max(8, (int) (rectF2.width() / 8.0f));
                int max2 = Math.max(4, (int) (rectF2.height() / 8.0f));
                try {
                    Bitmap bitmap2 = fy1Var.h0;
                    if (bitmap2 == null || bitmap2.getWidth() != max || fy1Var.h0.getHeight() != max2) {
                        Bitmap bitmap3 = fy1Var.h0;
                        if (bitmap3 != null) {
                            bitmap3.recycle();
                        }
                        fy1Var.h0 = Bitmap.createBitmap(max, max2, Bitmap.Config.ARGB_8888);
                    }
                    fy1Var.h0.eraseColor(0);
                    Canvas canvas2 = new Canvas(fy1Var.h0);
                    canvas2.scale(max / rectF2.width(), max2 / rectF2.height());
                    canvas2.translate(-rectF2.left, -rectF2.top);
                    fy1Var.b(canvas2, (int) rectF2.top, new Paint(2));
                    Utilities.stackBlurBitmap(fy1Var.h0, 3);
                    fy1Var.i0 = arrayList.size();
                    rectF3.set(rectF2);
                    bitmap = fy1Var.h0;
                } catch (Throwable th) {
                    tg4.g(th, true);
                }
                if (bitmap != null) {
                    canvas.drawBitmap(bitmap, (Rect) null, rectF3, this.A7);
                }
                canvas.drawColor(1711276032);
                canvas.restore();
                float O3 = nm.O(1.0f) + ((nm.O(6.0f) + (nm.O(7.0f) + rectF.left)) - nm.O(4.8f));
                float O4 = nm.O(11.0f);
                this.B7.rewind();
                float f5 = O4 / f;
                this.B7.moveTo(O3, height - f5);
                this.B7.lineTo(nm.O(9.6f) + O3, height);
                this.B7.lineTo(O3, f5 + height);
                this.B7.close();
                paint = this.y7;
                paint.setColor(-1);
                if (!(paint.getPathEffect() instanceof CornerPathEffect)) {
                    paint.setPathEffect(new CornerPathEffect(nm.O(1.6f)));
                }
                canvas.drawPath(this.B7, paint);
                canvas.drawText(this.E7, nm.O(24.0f) + rectF.left, height - ((textPaint.ascent() + textPaint.descent()) / f), textPaint);
            }
            f = 2.0f;
            bitmap = null;
            if (bitmap != null) {
            }
            canvas.drawColor(1711276032);
            canvas.restore();
            float O32 = nm.O(1.0f) + ((nm.O(6.0f) + (nm.O(7.0f) + rectF.left)) - nm.O(4.8f));
            float O42 = nm.O(11.0f);
            this.B7.rewind();
            float f52 = O42 / f;
            this.B7.moveTo(O32, height - f52);
            this.B7.lineTo(nm.O(9.6f) + O32, height);
            this.B7.lineTo(O32, f52 + height);
            this.B7.close();
            paint = this.y7;
            paint.setColor(-1);
            if (!(paint.getPathEffect() instanceof CornerPathEffect)) {
            }
            canvas.drawPath(this.B7, paint);
            canvas.drawText(this.E7, nm.O(24.0f) + rectF.left, height - ((textPaint.ascent() + textPaint.descent()) / f), textPaint);
        }
    }

    public final boolean B1() {
        if (this.s7 == 0) {
            return false;
        }
        if (SystemClock.uptimeMillis() < this.s7) {
            return true;
        }
        this.s7 = 0L;
        return false;
    }

    public final void B2() {
        int d;
        tb6 tb6Var;
        int K0;
        View m;
        sy1 sy1Var = this.q0;
        if (sy1Var != null) {
            int childCount = sy1Var.c.getChildCount();
            int i = 0;
            for (int i2 = 0; i2 < childCount; i2++) {
                View childAt = this.q0.c.getChildAt(i2);
                if (i2 < 4) {
                    i += childAt.getMeasuredHeight();
                }
            }
            zua zuaVar = this.e2;
            if (i > 0) {
                d = h50.d(childCount > 4 ? 12.0f : 0.0f, (zuaVar.getMeasuredHeight() - i) - nm.M(8.0f), 0);
            } else {
                d = ((ArrayList) this.r0.d).size() > 4 ? h50.d(162.8f, zuaVar.getMeasuredHeight(), 0) : h50.d((Math.max(1, Math.min(4, ((ArrayList) this.r0.d).size())) * 36) + 8, zuaVar.getMeasuredHeight(), 0);
            }
            if (this.q0.c.getPaddingTop() != d) {
                this.q0.c.setTopGlowOffset(d);
                if (this.T8 == -1 && this.q0.getVisibility() == 0 && this.q0.c.getLayoutManager() != null && (K0 = (tb6Var = (tb6) this.q0.c.getLayoutManager()).K0()) >= 0 && (m = tb6Var.m(K0)) != null) {
                    this.T8 = K0;
                    this.U8 = m.getTop() - this.q0.c.getPaddingTop();
                }
                this.q0.c.setPadding(0, d, 0, nm.M(8.0f));
            }
        }
    }

    public final boolean C() {
        tz1 D = D();
        return (TextUtils.equals(D.a, this.U2.a) && sy6.N(this.U2.b, D.b)) ? false : true;
    }

    public final void C0(boolean z) {
        vx1 vx1Var = this.j2;
        if (vx1Var != null) {
            vx1Var.invalidate();
        }
        oje ojeVar = this.h2;
        if (ojeVar == null || this.Q2 || this.x3 || r3() || this.T3 != null) {
            return;
        }
        uy1 uy1Var = this.I0;
        if (uy1Var == null || uy1Var.length() <= 0) {
            this.W8 = 0L;
            if (z) {
                this.I = 0.0f;
                z2();
            }
            D1();
            this.y = 0.0f;
            this.X8 = nm.M(8.0f);
            z2();
            ValueAnimator ofFloat = ValueAnimator.ofFloat(nm.M(8.0f), 0.0f);
            ofFloat.addUpdateListener(new pw1(this, (byte) 18));
            AnimatorSet animatorSet = new AnimatorSet();
            animatorSet.playTogether(ObjectAnimator.ofFloat(ojeVar, this.R4, 1.0f), ofFloat, A());
            if (vx1Var != null) {
                ViewPropertyAnimator viewPropertyAnimator = this.i2;
                if (viewPropertyAnimator != null) {
                    viewPropertyAnimator.cancel();
                    this.i2 = null;
                }
                if (z || vx1Var.getAlpha() < 0.05f) {
                    this.n2 = 0.0f;
                    vx1Var.setAlpha(0.0f);
                    vx1Var.setScaleX(0.88f);
                    vx1Var.setScaleY(0.88f);
                }
                this.n2 = 1.0f;
                animatorSet.playTogether(ObjectAnimator.ofFloat(vx1Var, (Property<vx1, Float>) View.ALPHA, 1.0f), ObjectAnimator.ofFloat(vx1Var, (Property<vx1, Float>) View.SCALE_X, 1.0f), ObjectAnimator.ofFloat(vx1Var, (Property<vx1, Float>) View.SCALE_Y, 1.0f));
            }
            animatorSet.setDuration(220L);
            animatorSet.setInterpolator(h63.h);
            animatorSet.start();
        }
    }

    public final void C1(ym5 ym5Var) {
        float f;
        cy1 cy1Var = this.N0;
        if (cy1Var == null || getWidth() == 0) {
            return;
        }
        uy1 uy1Var = this.I0;
        Editable text = uy1Var != null ? uy1Var.getText() : null;
        if (text == null || TextUtils.isEmpty(text.toString().trim())) {
            if (ym5Var.c0) {
                ym5Var.f(true);
                return;
            }
            return;
        }
        getLocationInWindow(this.K6);
        boolean z = cy1Var.getParent() instanceof View;
        int[] iArr = this.L6;
        if (z) {
            ((View) cy1Var.getParent()).getLocationInWindow(iArr);
            iArr[0] = cy1Var.getLeft() + iArr[0];
            iArr[1] = cy1Var.getTop() + iArr[1];
        } else {
            cy1Var.getLocationInWindow(iArr);
        }
        float width = cy1Var.getWidth() / 2.0f;
        RectF rectF = this.M6;
        cy1Var.d(rectF);
        if (rectF.width() > 0.0f) {
            float f2 = rectF.top;
            float centerX = rectF.centerX();
            f = f2;
            width = centerX;
        } else {
            f = 0.0f;
        }
        RectF rectF2 = cy1Var.B0;
        if (rectF2 != null && rectF2.width() > 0.0f && Math.abs(rectF2.width() - rectF2.height()) < 1.0f) {
            width = rectF2.centerX();
        }
        float f3 = (iArr[0] - r1[0]) + width;
        float M = ((iArr[1] - r1[1]) + f) - nm.M(5.0f);
        int max = Math.max(0, Math.min(nm.M(8.0f), (int) Math.floor((getWidth() - f3) - nm.M(28.0f))));
        if (ym5Var.getPaddingRight() != max) {
            ym5Var.setPadding(nm.M(8.0f), 0, max, 0);
        }
        ym5Var.q(1.0f, -((getWidth() - max) - f3));
        float M2 = M - nm.M(200.0f);
        if (Math.abs(ym5Var.getTranslationY() - M2) > 0.5f) {
            ym5Var.setTranslationY(M2);
        }
    }

    public final void C2(boolean z) {
        if (this.p9 != 1 && this.I3 > 0) {
            Y();
        }
        ar0 ar0Var = this.p0;
        if (ar0Var != null) {
            ar0Var.setWebView(N0());
        }
        A2(z);
    }

    public final tz1 D() {
        uy1 uy1Var = this.I0;
        CharSequence[] charSequenceArr = {nm.q1(uy1Var == null ? "" : uy1Var.getTextToUse())};
        ArrayList Z = sy6.e0(this.U).Z(charSequenceArr, true, true);
        CharSequence charSequence = charSequenceArr[0];
        int size = Z.size();
        for (int i = 0; i < size; i++) {
            TLRPC.MessageEntity messageEntity = (TLRPC.MessageEntity) Z.get(i);
            if (messageEntity.offset + messageEntity.length > charSequence.length()) {
                messageEntity.length = charSequence.length() - messageEntity.offset;
            }
        }
        tz1 tz1Var = new tz1();
        tz1Var.a = charSequence.toString();
        tz1Var.b = Z;
        return tz1Var;
    }

    public final hz1 D0(xa7 xa7Var, boolean z) {
        hz1 hz1Var = new hz1(xa7Var.K1, xa7Var.k, true, true);
        if (z) {
            uy1 uy1Var = this.I0;
            CharSequence[] charSequenceArr = {uy1Var == null ? "" : uy1Var.getTextToUse()};
            ArrayList Z = sy6.e0(this.U).Z(charSequenceArr, true, true);
            SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder(charSequenceArr[0].toString());
            xa7.b(spannableStringBuilder, Z, true, true, false, true, 0);
            hz1Var.z = xa7.P5(nz3.m(spannableStringBuilder, aje.i2.getFontMetricsInt(), false, null, 0), Z, aje.i2.getFontMetricsInt(), false);
        }
        return hz1Var;
    }

    public final void D1() {
        oje ojeVar = this.h2;
        if (ojeVar != null) {
            boolean z = this.I < 0.05f || ojeVar.getVisibility() != 0 || ojeVar.getAlpha() < 0.05f;
            if (z && this.I >= 0.05f) {
                this.I = 0.0f;
                z2();
            }
            if (z && this.y > nm.M(8.0f)) {
                this.y = nm.M(8.0f);
                z2();
            }
            if (z) {
                ojeVar.setPivotX(ojeVar.getWidth());
                ojeVar.setPivotY(ojeVar.getHeight() / 2.0f);
                ojeVar.setScaleX(0.88f);
                ojeVar.setScaleY(0.88f);
            }
        }
    }

    public final void D2() {
        uy1 uy1Var = this.I0;
        boolean z = false;
        j2((uy1Var == null || uy1Var.getLineCount() <= 2 || this.I0.getText() == null || TextUtils.isEmpty(this.I0.getText().toString().trim())) ? false : true);
        uy1 uy1Var2 = this.I0;
        if (uy1Var2 != null && uy1Var2.getLineCount() > 2 && this.I0.getText() != null && !TextUtils.isEmpty(this.I0.getText().toString().trim())) {
            z = true;
        }
        q2(z);
    }

    public final float E(boolean z) {
        float f;
        float f2;
        fo0 fo0Var = this.g9;
        lc4 lc4Var = this.f9;
        if (z) {
            f = lc4Var.h ? lc4Var.g : lc4Var.f;
            f2 = fo0Var.f ? 1.0f : 0.0f;
        } else {
            f = lc4Var.f;
            f2 = fo0Var.e;
        }
        return ((this.y2 != null ? r2.getMeasuredHeight() : 0) * f2) + f;
    }

    public final void E0() {
        if (this.B6 != null || this.I0 == null) {
            return;
        }
        er3 er3Var = new er3(this.I0);
        this.B6 = er3Var;
        er3Var.C = true;
        er3Var.D = true;
        er3Var.F = 0.0f;
        er3Var.E = nm.M(5.0f);
        tb2 I0 = I0();
        if (I0 != null) {
            if (this.N6 == null) {
                this.N6 = new qq3();
            }
            if (I0.n == null) {
                I0.n = new y11((Object) this, (Object) I0, (byte) 20);
            }
        }
        int max = Math.max(this.I0.getWidth(), nm.q.x);
        er3 er3Var2 = this.B6;
        int M = nm.M(160.0f);
        er3Var2.getClass();
        r3b r3bVar = er3Var2.c;
        if (max <= 0 || M <= 0) {
            return;
        }
        int M2 = (nm.M(4.0f) + max) * M;
        int[] iArr = er3Var2.G;
        if (iArr == null || iArr.length < M2) {
            try {
                er3Var2.G = new int[M2];
            } catch (Throwable unused) {
            }
        }
        try {
            Bitmap createBitmap = Bitmap.createBitmap(nm.M(24.0f), nm.M(12.0f), Bitmap.Config.ARGB_8888);
            Canvas canvas = new Canvas(createBitmap);
            canvas.drawColor(-16777216);
            int i = er3Var2.w;
            int i2 = er3Var2.x;
            er3Var2.w = 0;
            er3Var2.x = createBitmap.getHeight();
            int f = er3Var2.f(64, createBitmap, true);
            for (int i3 = 0; i3 < f; i3++) {
                float[] fArr = er3Var2.i;
                int i4 = i3 * 3;
                r3bVar.h(fArr[i4], fArr[i4 + 1], 1.0f, -1.0f, 0.05f, 0.0f);
            }
            r3bVar.b(canvas, 1.0f);
            r3bVar.a();
            er3Var2.k = 0;
            er3Var2.w = i;
            er3Var2.x = i2;
            createBitmap.recycle();
        } catch (Throwable unused2) {
        }
    }

    public final void E1(int i, int i2, CharSequence charSequence, boolean z) {
        if (this.I0 == null) {
            return;
        }
        try {
            SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder(this.I0.getText());
            spannableStringBuilder.replace(i, i2 + i, charSequence);
            if (z) {
                nz3.m(spannableStringBuilder, this.I0.getPaint().getFontMetricsInt(), false, null, 0);
            }
            this.I0.setText(spannableStringBuilder);
            this.I0.setSelection(i + charSequence.length());
        } catch (Exception e) {
            tg4.g(e, true);
        }
    }

    public final void E2() {
        float f = (1.0f - this.D1) * this.B1;
        float V1 = f > 0.0f ? nm.V1(1.0f, 0.6f, f) : 1.0f;
        float f2 = this.r * this.h * V1;
        ux1 ux1Var = this.U0;
        ux1Var.setScaleX(f2);
        ux1Var.setScaleY(this.r * this.h * V1);
        ux1Var.setAlpha((1.0f - f) * this.s * this.n);
    }

    public final boolean F() {
        uy1 uy1Var;
        Editable text;
        yv1 yv1Var = this.H3;
        if (yv1Var == null || yv1Var.C() || this.n6) {
            return false;
        }
        mq3 mq3Var = this.m1;
        if (mq3Var == null || !mq3Var.o()) {
            return this.v2 ? this.w2 != null : (this.T3 != null || (uy1Var = this.I0) == null || (text = uy1Var.getText()) == null || TextUtils.isEmpty(text.toString().trim())) ? false : true;
        }
        return false;
    }

    public final mq3 F0() {
        mq3 mq3Var = this.m1;
        if (mq3Var != null) {
            return mq3Var;
        }
        mq3 mq3Var2 = new mq3(getContext(), new e(this));
        this.m1 = mq3Var2;
        return mq3Var2;
    }

    public final void F1() {
        g2(false, true, false, true);
        o2(0, 0, false, true);
        if (getEditField() != null && !TextUtils.isEmpty(getEditField().getText())) {
            getEditField().setText("");
        }
        this.x3 = false;
        ay1 ay1Var = this.f1;
        if (ay1Var != null) {
            ay1Var.setVisibility(0);
        }
        this.c3 = true;
        d1();
        H();
        T0();
        l lVar = this.G2;
        if (lVar != null) {
            lVar.setVisibility(8);
        }
        RecordCircle recordCircle = this.F2;
        if (recordCircle != null) {
            recordCircle.i();
        }
    }

    public final void F2(boolean z) {
        boolean z2;
        boolean z3;
        String str;
        TLRPC.TL_forumTopic tL_forumTopic;
        String str2;
        xa7 xa7Var;
        TLRPC.ReplyMarkup replyMarkup;
        TLRPC.ReplyMarkup replyMarkup2;
        uy1 uy1Var = this.I0;
        if (uy1Var != null) {
            CharSequence charSequence = this.e;
            boolean z4 = false;
            if (charSequence != null) {
                uy1Var.s(charSequence, z);
                uy1 uy1Var2 = this.I0;
                String str3 = this.f;
                ex3 ex3Var = uy1Var2.y0;
                if (ex3Var != null) {
                    if (!ki6.a0 && z) {
                        z4 = true;
                    }
                    ex3Var.t(str3, z4, true);
                    return;
                }
                return;
            }
            if (!this.D0 && !Y0()) {
                SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder(" d ".concat(ki6.M0(2131746785, "PlainTextRestrictedHint")));
                spannableStringBuilder.setSpan(new so2(R.drawable.msg_mini_lock3, 0), 1, 2, 0);
                this.I0.s(spannableStringBuilder, z);
                this.I0.setText((CharSequence) null);
                this.I0.setEnabled(false);
                this.I0.setInputType(1);
                return;
            }
            this.I0.setEnabled(true);
            int inputType = this.I0.getInputType();
            int i = this.a;
            if (inputType != i) {
                this.I0.setInputType(i);
            }
            Q2();
            yv1 yv1Var = this.H3;
            boolean z5 = yv1Var != null && yv1Var.k4 == 8 && yv1Var.m4;
            long Q1 = yv1Var != null ? yv1Var.getMessagesController().Q1(yv1Var.a()) : 0L;
            if (Q1 > 0) {
                Q1 *= getMessagesCount();
            }
            int i2 = yv1Var != null ? yv1Var.k4 : -1;
            if (i2 == 9) {
                this.I0.setHintText(ki6.M0(2131742241, null));
                return;
            }
            if (i2 == 5) {
                if ("hello".equalsIgnoreCase(yv1Var.j4)) {
                    this.I0.setHintText(ki6.M0(2131752710, null));
                    return;
                }
                boolean equalsIgnoreCase = "away".equalsIgnoreCase(yv1Var.j4);
                uy1 uy1Var3 = this.I0;
                if (equalsIgnoreCase) {
                    uy1Var3.setHintText(ki6.M0(2131752779, null));
                    return;
                } else {
                    uy1Var3.setHintText(ki6.M0(2131752615, null));
                    return;
                }
            }
            so2[] so2VarArr = this.r7;
            if (z5) {
                this.I0.setHintText(Q1 > 0 ? s7b.b1(ki6.a0(null, null, 2131743852, ki6.E((int) Q1, ','), so2VarArr)) : ki6.a0(null, null, 2131743853, new Object[0]));
                so2 so2Var = so2VarArr[0];
                if (so2Var != null) {
                    so2Var.K = 0.9f;
                    return;
                }
                return;
            }
            if (this.T2 != null) {
                this.I0.setHintText(ki6.M0(2131752649, null));
                return;
            }
            xa7 xa7Var2 = this.L3;
            if (xa7Var2 != null && (replyMarkup2 = xa7Var2.k.reply_markup) != null && !TextUtils.isEmpty(replyMarkup2.placeholder)) {
                this.I0.s(this.L3.k.reply_markup.placeholder, z);
                return;
            }
            if (this.R2 != null) {
                this.I0.setHintText(this.S2 ? ki6.M0(2131752504, null) : ki6.M0(2131743377, null));
                return;
            }
            if (Q1 > 0) {
                this.I0.setHintText(s7b.h1(false, ki6.a0(null, null, 2131743375, ki6.E((int) Q1, ',')), so2VarArr));
                so2 so2Var2 = so2VarArr[0];
                if (so2Var2 != null) {
                    so2Var2.K = 0.9f;
                    return;
                }
                return;
            }
            if (this.b1 && (xa7Var = this.e3) != null && (replyMarkup = xa7Var.k.reply_markup) != null && !TextUtils.isEmpty(replyMarkup.placeholder)) {
                this.I0.s(this.e3.k.reply_markup.placeholder, z);
                return;
            }
            if (yv1Var != null && yv1Var.d8()) {
                xa7 xa7Var3 = this.M3;
                if (xa7Var3 != null && (tL_forumTopic = xa7Var3.j1) != null && (str2 = tL_forumTopic.title) != null) {
                    this.I0.s(ki6.a0(null, null, 2131743374, str2), z);
                    return;
                }
                TLRPC.TL_forumTopic g = gj7.w1(this.U).m4.g(yv1Var.e.id, 1L);
                if (g == null || (str = g.title) == null) {
                    this.I0.s(ki6.M0(2131743377, null), z);
                    return;
                } else {
                    this.I0.s(ki6.a0(null, null, 2131743374, str), z);
                    return;
                }
            }
            if (fj3.y(this.I3)) {
                tub O0 = gj7.w1(this.V.a).O0(Long.valueOf(-this.I3));
                vub P0 = gj7.w1(this.V.a).P0(-this.I3);
                z3 = pe2.V(O0);
                z2 = !z3 && pe2.M(O0, P0, false) == (-this.I3);
            } else {
                z2 = false;
                z3 = false;
            }
            if (z2) {
                this.I0.setHintText(ki6.M0(2131745194, "SendAnonymously"));
                return;
            }
            qzc b2 = gj7.w1(this.V.a).b2(Long.valueOf(this.I3));
            if (b2 != null && b2.bot_forum_view && !b2.bot_forum_can_manage_topics && yv1Var != null && !yv1Var.B4) {
                this.I0.setHintText(ki6.M0(2131745189, null));
                return;
            }
            if (yv1Var != null && yv1Var.u8() && !yv1Var.B4) {
                boolean z6 = yv1Var.q4 != null && yv1Var.z4;
                uy1 uy1Var4 = this.I0;
                if (z6) {
                    uy1Var4.setHintText(ki6.M0(2131751928, null));
                    return;
                } else {
                    uy1Var4.setHintText(ki6.M0(2131745825, "Reply"));
                    return;
                }
            }
            if (!z3) {
                this.I0.setHintText(ki6.M0(2131743377, null));
                return;
            }
            boolean z7 = this.Y2;
            uy1 uy1Var5 = this.I0;
            if (z7) {
                uy1Var5.s(ki6.M0(2131752216, "ChannelSilentBroadcast"), z);
            } else {
                uy1Var5.s(ki6.M0(2131752383, "ChannelBroadcast"), z);
            }
        }
    }

    @Override // kc4
    public final void G(int i, float f, float f2, lc4 lc4Var) {
        sx1 sx1Var;
        float f3 = 0.0f;
        if (i == 0) {
            hlf hlfVar = this.V1;
            if (hlfVar != null) {
                hlfVar.setVisibleHeight(f);
            }
            if (this.G2 != null) {
                if (this.M1 && this.d6 && (sx1Var = this.i1) != null && sx1Var.getVisibility() == 0) {
                    f3 = -Math.max(0.0f, f - nm.M(44.0f));
                }
                this.f6 = f3;
                this.G2.setTranslationY(f3 + this.g6 + this.l9);
            }
            T();
            U();
        } else if (i == 1) {
            T();
            U();
        } else {
            if (i == 2) {
                qca qcaVar = this.M0;
                qcaVar.setAlpha(f);
                qcaVar.setScaleX(nm.V1(0.5f, 1.0f, f));
                qcaVar.setScaleY(nm.V1(0.5f, 1.0f, f));
                qcaVar.setVisibility(f <= 0.0f ? 4 : 0);
            } else if (i == 3) {
                float V1 = nm.V1(1.0f, 0.79f, f);
                sx1 sx1Var2 = this.s2;
                sx1Var2.setScaleX(V1);
                sx1Var2.setScaleY(nm.V1(1.0f, 0.79f, f));
                float V12 = nm.V1(0.79f, 1.0f, f);
                ImageView imageView = this.t2;
                imageView.setScaleX(V12);
                imageView.setScaleY(nm.V1(0.79f, 1.0f, f));
                imageView.setVisibility(f <= 0.0f ? 8 : 0);
                imageView.setAlpha(f);
                cy1 cy1Var = this.N0;
                if (cy1Var != null) {
                    cy1Var.setSameWidthFactor(f);
                }
            }
        }
        invalidate();
    }

    public final ykf G0() {
        ykf ykfVar = this.u1;
        if (ykfVar != null) {
            return ykfVar;
        }
        ykf ykfVar2 = new ykf(getContext(), new c(this));
        this.u1 = ykfVar2;
        return ykfVar2;
    }

    public final void G1() {
        if (this.M1 || this.V1 != null) {
            nm.r(this.Z1);
            ValueAnimator valueAnimator = this.Y1;
            if (valueAnimator != null) {
                valueAnimator.cancel();
                this.Y1 = null;
            }
            hlf hlfVar = this.V1;
            if (hlfVar != null) {
                if (hlfVar.c.hasFocus()) {
                    nm.x1(this.V1.c);
                    this.V1.c.clearFocus();
                }
                this.V1.setCollapsing(true);
            }
            this.W1 = false;
            this.d6 = false;
            b2(false);
            w(0.0f);
            fe9 fe9Var = this.l1;
            if (fe9Var != null) {
                fe9Var.setVisibility(8);
            }
            sa9 sa9Var = this.k1;
            if (sa9Var != null) {
                sa9Var.setVisibility(0);
            }
            l lVar = this.G2;
            if (lVar != null) {
                this.f6 = 0.0f;
                lVar.setTranslationY(this.g6 + this.l9);
            }
            cy1 cy1Var = this.N0;
            if (cy1Var != null) {
                nm.r(this.e6);
                cy1Var.setIconDimmed(false);
            }
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final void G2(int i) {
        ImageView imageView;
        dy1 dy1Var;
        int M;
        dy1 dy1Var2;
        vx1 vx1Var;
        mq3 mq3Var;
        int M2;
        a aVar;
        this.t7 = i;
        if (this.I0 != null) {
            xa7 xa7Var = this.R2;
            if (xa7Var == null || xa7Var.E5()) {
                FrameLayout.LayoutParams layoutParams = (FrameLayout.LayoutParams) this.I0.getLayoutParams();
                int i2 = layoutParams.rightMargin;
                boolean z = this.n6;
                cy1 cy1Var = this.N0;
                if (z && this.o9) {
                    layoutParams.rightMargin = Math.max(0, cy1Var.l() - nm.M(44.0f)) + nm.M(this.p5 ? 50.0f : 2.0f);
                } else if ((i == 1 || i == 2) && !(this.o1 && (mq3Var = this.m1) != null && mq3Var.p())) {
                    vx1 vx1Var2 = this.p2;
                    if (vx1Var2 == null || vx1Var2.getVisibility() != 0 || (dy1Var2 = this.B2) == null || dy1Var2.getVisibility() != 0 || (vx1Var = this.j2) == null || vx1Var.getVisibility() != 0) {
                        vx1 vx1Var3 = this.p2;
                        if ((vx1Var3 == null || vx1Var3.getVisibility() != 0) && (((imageView = this.A2) == null || imageView.getVisibility() != 0) && ((dy1Var = this.B2) == null || dy1Var.getTag() == null))) {
                            M = nm.M(50.0f);
                            layoutParams.rightMargin = M;
                        } else {
                            M = nm.M(98.0f);
                            layoutParams.rightMargin = M;
                        }
                    } else {
                        M = nm.M(146.0f);
                        layoutParams.rightMargin = M;
                    }
                    if (this.p5) {
                        layoutParams.rightMargin = nm.M(48.0f) + M;
                    }
                } else {
                    dy1 dy1Var3 = this.B2;
                    if (dy1Var3 == null || dy1Var3.getTag() == null) {
                        layoutParams.rightMargin = nm.M(2.0f);
                    } else {
                        layoutParams.rightMargin = nm.M(50.0f);
                    }
                }
                if (m0() && this.x3) {
                    uy1 uy1Var = this.I0;
                    View view = uy1Var == null ? null : (View) uy1Var.getParent();
                    if (view == null || view.getWidth() == 0 || (aVar = this.d1) == null || aVar.getWidth() == 0) {
                        M2 = nm.M(28.0f);
                    } else {
                        sx1 sx1Var = this.s2;
                        if (sx1Var != null && sx1Var.getWidth() > 0 && view.getParent() == sx1Var.getParent() && aVar.getParent() == sx1Var) {
                            M2 = Math.max(nm.M(2.0f), Math.round((view.getWidth() + view.getLeft()) - ((((aVar.getWidth() / 2.0f) + (aVar.getLeft() + sx1Var.getLeft())) - nm.O(41.0f)) - nm.M(8.0f))));
                        } else if (view.isAttachedToWindow() && aVar.isAttachedToWindow()) {
                            view.getLocationInWindow(new int[2]);
                            aVar.getLocationInWindow(new int[2]);
                            M2 = Math.max(nm.M(2.0f), Math.round((view.getWidth() + r2[0]) - ((((aVar.getWidth() / 2.0f) + (r3[0] - aVar.getTranslationX())) - nm.O(41.0f)) - nm.M(8.0f))));
                        } else {
                            M2 = nm.M(28.0f);
                        }
                    }
                    layoutParams.rightMargin = M2;
                }
                if (W0()) {
                    layoutParams.rightMargin = nm.M(14.0f) - nm.M(44.0f);
                } else {
                    layoutParams.rightMargin = Math.max(layoutParams.rightMargin, Math.max(0, cy1Var.l() - nm.M(44.0f)));
                    cy1 cy1Var2 = this.x2;
                    if (cy1Var2 != null && cy1Var2.getVisibility() == 0) {
                        layoutParams.rightMargin = Math.max(layoutParams.rightMargin, Math.max(0, this.x2.l() - nm.M(44.0f)));
                    }
                }
                if (i2 != layoutParams.rightMargin) {
                    this.I0.setLayoutParams(layoutParams);
                }
                sx1 sx1Var2 = this.i1;
                if (sx1Var2 != null) {
                    FrameLayout.LayoutParams layoutParams2 = (FrameLayout.LayoutParams) sx1Var2.getLayoutParams();
                    layoutParams2.rightMargin = this.R2 == null ? h50.d(44.0f, cy1Var.l(), 0) : 0;
                    this.i1.setLayoutParams(layoutParams2);
                }
            }
        }
    }

    public final void H() {
        a6 a6Var = this.h1;
        if (a6Var != null) {
            a6Var.setVisibility(8);
        }
        RecordCircle recordCircle = this.F2;
        if (recordCircle != null) {
            recordCircle.setVisibility(8);
        }
        this.l3 = null;
        this.b6 = false;
        d1();
        if (this.h2 != null) {
            this.y = 0.0f;
            z2();
        }
        SlideTextView slideTextView = this.c2;
        if (slideTextView != null) {
            slideTextView.setCancelToProgress(0.0f);
        }
        this.R3.a();
        O2(true);
    }

    public final void H1() {
        if (this.G7 && this.H7) {
            k3();
            this.x8 = SystemClock.uptimeMillis();
        }
        g3(true);
        fe9 fe9Var = this.l1;
        if (fe9Var != null) {
            fe9Var.setPlaying(false);
        }
        if (this.W3 != null) {
            this.R3.h1(2, 0, this.S ? Integer.MAX_VALUE : 0, this.G8, 0L, true);
            this.G8 = 0L;
            this.N0.setEffect(0L);
        } else {
            xa7 xa7Var = MediaController.x().y0;
            if (xa7Var != null && xa7Var == this.V3) {
                MediaController.x().l(true, true, false, false);
            }
        }
        if (this.U3 != null) {
            if (y21.a) {
                g59.r(this.U3, new StringBuilder("delete file "));
            }
            new File(this.U3).delete();
        }
        MediaController.x().i(true);
        sy6 e0 = sy6.e0(this.U);
        long j = this.I3;
        yv1 yv1Var = this.H3;
        e0.F1(j, (yv1Var == null || !yv1Var.B4) ? 0L : yv1Var.b(), null);
        MediaController.x().A0(0, 0, false, false);
        this.a2 = 0L;
        S0(false);
        Q(true);
    }

    /* JADX WARN: Code restructure failed: missing block: B:29:0x00a5, code lost:
    
        if (gj7.w1(r14.U).d4.getBoolean("show_gift_for_" + r14.H3.a(), true) == false) goto L33;
     */
    /* JADX WARN: Code restructure failed: missing block: B:57:0x00db, code lost:
    
        if (gj7.w1(r14.U).d4.getBoolean(java.util.Calendar.getInstance().get(1) + "show_gift_for_" + r14.H3.a(), true) == false) goto L37;
     */
    /* JADX WARN: Code restructure failed: missing block: B:62:0x00e5, code lost:
    
        if (r2.display_gifts_button == false) goto L57;
     */
    /* JADX WARN: Code restructure failed: missing block: B:72:0x00f9, code lost:
    
        if (r0.disallow_unique_stargifts != false) goto L57;
     */
    /* JADX WARN: Removed duplicated region for block: B:51:0x0196  */
    /* JADX WARN: Removed duplicated region for block: B:53:? A[RETURN, SYNTHETIC] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void H2(boolean z) {
        boolean z2;
        wie wieVar;
        ym5 ym5Var;
        rzc rzcVar = getParentFragment() == null ? null : getParentFragment().z8;
        rzc c2 = gj7.w1(this.U).c2(b6f.h(this.U).e());
        qzc i = getParentFragment() == null ? null : getParentFragment().i();
        byte b = 1;
        if (!gj7.w1(this.U).U3() && getParentFragment() != null && i != null) {
            boolean z3 = y21.a;
            if ((!n6f.D(i) || (c2 != null && c2.display_gifts_button)) && !n6f.v(i) && !gj7.O2(i) && rzcVar != null) {
                if (!i.premium && gj7.w1(this.U).r4.S0.f && gj7.w1(this.U).r4.R0.f) {
                }
                if (ml0.d(rzcVar.birthday)) {
                }
                if (!rzcVar.display_gifts_button) {
                    if (c2 != null) {
                    }
                }
                lyb lybVar = rzcVar.disallowed_stargifts;
                if (lybVar != null) {
                    if (lybVar.disallow_premium_gifts) {
                        if (lybVar.disallow_limited_stargifts) {
                            if (lybVar.disallow_unlimited_stargifts) {
                            }
                        }
                    }
                }
                yv1 yv1Var = this.H3;
                if (yv1Var != null && yv1Var.k4 == 0) {
                    z2 = true;
                    if (!z2 && (ym5Var = this.P) != null) {
                        ym5Var.f(true);
                    }
                    if (z2 && this.C2 == null) {
                        return;
                    }
                    wieVar = this.N4;
                    if (this.C2 == null && this.H3 != null) {
                        vx1 vx1Var = new vx1(this, getContext(), b);
                        this.C2 = vx1Var;
                        vx1Var.setImageResource(R.drawable.msg_input_gift);
                        cke.s(this.C2, aje.Fl, wieVar, PorterDuff.Mode.MULTIPLY);
                        this.C2.setVisibility(8);
                        this.C2.setContentDescription(ki6.M0(2131749369, null));
                        this.C2.setScaleType(ImageView.ScaleType.CENTER);
                        vx1 vx1Var2 = this.C2;
                        int i2 = aje.c6;
                        cke.R(vx1Var2, aje.d0(M0(i2), 1, -1), null, cke.M(i2), wieVar);
                        this.h2.addView(this.C2, 0, nqh.e(44, 44, 21));
                        this.C2.setOnClickListener(new tw1(this, (byte) 20));
                    }
                    nm.X3(this.C2, z2, 1.0f, true, 1.0f, z, new pw1(this, (byte) 13));
                    if (z2) {
                        return;
                    }
                    J();
                    return;
                }
            }
        }
        z2 = false;
        if (!z2) {
            ym5Var.f(true);
        }
        if (z2) {
        }
        wieVar = this.N4;
        if (this.C2 == null) {
            vx1 vx1Var3 = new vx1(this, getContext(), b);
            this.C2 = vx1Var3;
            vx1Var3.setImageResource(R.drawable.msg_input_gift);
            cke.s(this.C2, aje.Fl, wieVar, PorterDuff.Mode.MULTIPLY);
            this.C2.setVisibility(8);
            this.C2.setContentDescription(ki6.M0(2131749369, null));
            this.C2.setScaleType(ImageView.ScaleType.CENTER);
            vx1 vx1Var22 = this.C2;
            int i22 = aje.c6;
            cke.R(vx1Var22, aje.d0(M0(i22), 1, -1), null, cke.M(i22), wieVar);
            this.h2.addView(this.C2, 0, nqh.e(44, 44, 21));
            this.C2.setOnClickListener(new tw1(this, (byte) 20));
        }
        nm.X3(this.C2, z2, 1.0f, true, 1.0f, z, new pw1(this, (byte) 13));
        if (z2) {
        }
    }

    public final void I() {
        if (this.W2 && this.g1) {
            this.R3.h1(5, 0, this.S ? Integer.MAX_VALUE : 0, this.G8, 0L, true);
            this.G8 = 0L;
            this.N0.setEffect(0L);
        } else {
            this.R3.a0(0);
            MediaController.x().A0(0, 0, false, false);
        }
        this.x3 = false;
        K2(2, true);
    }

    public final tb2 I0() {
        for (ViewParent parent = getParent(); parent != null; parent = parent.getParent()) {
            if (parent instanceof tb2) {
                return (tb2) parent;
            }
        }
        return null;
    }

    public final void I1(ylc ylcVar) {
        yv1 yv1Var = this.H3;
        if (yv1Var != null) {
            sy6.e0(this.U).W1(yv1Var.a(), yv1Var.U5(yv1Var.K5), "", null, null, null, null, 0L, false, false, ylcVar);
        }
        setRichDraftPreview(ylcVar);
    }

    public final void I2() {
        uy1 uy1Var = this.I0;
        if (uy1Var != null) {
            uy1Var.setTranslationX(this.L + this.K);
        }
    }

    public final void J() {
        vx1 vx1Var;
        yv1 yv1Var;
        if (this.P != null || (vx1Var = this.C2) == null || vx1Var.getRight() == 0 || (yv1Var = this.H3) == null || !ml0.e(yv1Var.z8)) {
            return;
        }
        if (gj7.w1(this.U).d4.getBoolean(Calendar.getInstance().get(1) + "bdayhint_" + yv1Var.a(), true)) {
            gj7.w1(this.U).d4.edit().putBoolean(Calendar.getInstance().get(1) + "bdayhint_" + yv1Var.a(), false).apply();
            ym5 ym5Var = new ym5(getContext(), 3);
            this.P = ym5Var;
            ym5Var.s(13.0f);
            setHintGlass(this.P);
            this.P.r(true);
            N1();
            this.P.setPadding(nm.M(12.0f), 0, nm.M(12.0f), 0);
            this.P.q(1.0f, -((getWidth() - nm.M(12.0f)) - ((this.C2.getMeasuredWidth() / 2.0f) + (this.C2.getX() + (this.h2.getX() + this.q2.getX())))));
            addView(this.P, nqh.d(-1, 200.0f, 48, 0.0f, -192.0f, 0.0f, 0.0f));
            ym5 ym5Var2 = this.P;
            ym5Var2.u0 = new lw1(this, (byte) 0);
            ym5Var2.d = 8000L;
            ym5Var2.y();
        }
    }

    public final long J0() {
        if (this.I1 <= 0) {
            return 250L;
        }
        long uptimeMillis = SystemClock.uptimeMillis();
        long j = this.I1;
        if (uptimeMillis < j) {
            return Math.max(16L, j - SystemClock.uptimeMillis());
        }
        return 250L;
    }

    public final void J1(SpannableStringBuilder spannableStringBuilder, boolean z, int i, int i2) {
        if (this.I0 == null) {
            return;
        }
        SpannableStringBuilder spannableStringBuilder2 = new SpannableStringBuilder(spannableStringBuilder);
        nz3.m(spannableStringBuilder2, this.I0.getPaint().getFontMetricsInt(), false, null, 0);
        nn[] nnVarArr = (nn[]) spannableStringBuilder2.getSpans(0, spannableStringBuilder2.length(), nn.class);
        if (nnVarArr != null) {
            for (nn nnVar : nnVarArr) {
                nnVar.applyFontMetrics(this.I0.getPaint().getFontMetricsInt(), cn.f());
            }
        }
        fa9.c(spannableStringBuilder2);
        V();
        setFieldText(spannableStringBuilder2);
        L1(z, i, i2, 0L, true);
    }

    public final void J2(tub tubVar, rzc rzcVar) {
        oz1 oz1Var;
        this.E0 = false;
        boolean z = true;
        this.b = true;
        this.D0 = true;
        this.B0 = true;
        this.C0 = true;
        if (tubVar != null) {
            this.e1 = (pe2.v(tubVar) || (pe2.s(tubVar) && this.W2)) ? false : true;
            this.b = pe2.t(tubVar);
            boolean q = pe2.q(tubVar);
            this.D0 = q;
            boolean z2 = (this.b || q) ? false : true;
            this.E0 = z2;
            this.n = z2 ? 0.5f : 1.0f;
            E2();
            if (!this.E0 && (oz1Var = this.Y0) != null) {
                oz1Var.J(-this.I3, !this.D0, !this.b);
            }
            this.B0 = pe2.s(tubVar);
            this.C0 = pe2.v(tubVar);
        } else if (rzcVar != null) {
            this.e1 = rzcVar.voice_messages_forbidden;
            this.O = rzcVar;
        }
        if (tubVar != null || rzcVar != null) {
            this.q1 = this.e1;
            this.n1 = tubVar != null ? !pe2.v(tubVar) : rzcVar.voice_messages_forbidden;
            this.r1 = tubVar != null && pe2.s(tubVar) && this.W2;
        }
        boolean z3 = this.n1 && this.D0 && !this.o9 && qhh.a(getContext());
        this.o1 = z3;
        this.e1 = this.q1 && !z3;
        o0();
        if (this.n1 && !this.p1) {
            this.p1 = true;
            DictationAsr.p(this.t1);
            if (!cr3.h()) {
                cr3.k();
            }
        }
        float f = this.e1 ? 0.5f : 1.0f;
        a aVar = this.d1;
        aVar.setAlpha(f);
        aVar.invalidate();
        PorterDuffColorFilter porterDuffColorFilter = new PorterDuffColorFilter(this.e1 ? M0(aje.Fl) : -1, PorterDuff.Mode.SRC_IN);
        ay1 ay1Var = this.f1;
        ay1Var.setColorFilter(porterDuffColorFilter);
        ay1Var.invalidate();
        F2(false);
        boolean z4 = this.g1;
        if (!this.B0 && z4) {
            z4 = false;
        }
        if (this.o1 && this.r1) {
            z4 = gj7.g1().getBoolean("currentModeVideo", false);
        }
        if (this.C0 || z4 || this.o1) {
            z = z4;
        } else if (!this.W2) {
            z = false;
        }
        if (this.o1 && !this.r1) {
            z = false;
        }
        d2(z, false);
        d02 d02Var = this.d2;
        if (d02Var != null) {
            d02Var.e(m0());
        }
        ay1Var.invalidate();
    }

    public final void K() {
        uy1 uy1Var = this.I0;
        boolean z = ((uy1Var != null && !TextUtils.isEmpty(uy1Var.getText())) || this.r3 || this.c4 || Z0()) ? false : true;
        if (z) {
            Y();
        }
        ar0 ar0Var = this.p0;
        if (ar0Var != null) {
            boolean z2 = ar0Var.f;
            if (z2 != z) {
                ar0Var.f = z;
                ar0Var.requestLayout();
                ar0Var.invalidate();
            }
            if (z2 != this.p0.f) {
                ux1 ux1Var = this.U0;
                Float valueOf = Float.valueOf(ux1Var.getX());
                HashMap hashMap = this.F0;
                hashMap.put(ux1Var, valueOf);
                uy1 uy1Var2 = this.I0;
                if (uy1Var2 != null) {
                    hashMap.put(uy1Var2, Float.valueOf(uy1Var2.getX()));
                }
            }
        }
    }

    public final boolean K0(int[] iArr) {
        int[] iArr2 = this.v7;
        a aVar = this.d1;
        if (aVar != null && aVar.getWidth() > 0 && (aVar.getParent() instanceof View)) {
            ((View) aVar.getParent()).getLocationInWindow(iArr2);
            iArr[0] = ((aVar.getWidth() / 2) + (aVar.getLeft() + iArr2[0])) - nm.M(12.0f);
            iArr[1] = ((aVar.getHeight() / 2) + (aVar.getTop() + iArr2[1])) - nm.M(97.0f);
            return true;
        }
        RecordCircle recordCircle = this.F2;
        if (recordCircle == null || recordCircle.getMeasuredWidth() == 0) {
            return false;
        }
        this.F2.getLocationInWindow(iArr2);
        iArr[0] = ((this.F2.getMeasuredWidth() + iArr2[0]) - nm.N(26.0f)) - nm.M(12.0f);
        iArr[1] = (nm.M(170.0f) + iArr2[1]) - nm.M(97.0f);
        return true;
    }

    /* JADX WARN: Code restructure failed: missing block: B:35:0x006e, code lost:
    
        if (r7 == false) goto L37;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public boolean K1() {
        nd b;
        mq3 mq3Var = this.m1;
        byte b2 = 0;
        if (mq3Var != null && mq3Var.r == 4) {
            return false;
        }
        boolean z = this.E6;
        yv1 yv1Var = this.H3;
        if (!z) {
            if (this.D6) {
                return true;
            }
            if (this.I0 != null && this.R2 == null && !this.v2 && !e() && ((yv1Var == null || !yv1Var.C()) && (b = od.b(this.U, n())) != null)) {
                Editable text = this.I0.getText();
                String obj = text == null ? "" : text.toString();
                if (!TextUtils.isEmpty(obj.trim()) && !obj.trim().startsWith("/")) {
                    String str = this.R6;
                    if (str != null) {
                        boolean equals = str.equals(obj);
                        this.R6 = null;
                    }
                    x2();
                    this.D6 = true;
                    md mdVar = this.A6;
                    if (mdVar != null) {
                        if (!mdVar.d) {
                            mdVar.d = true;
                            mdVar.d();
                        }
                        this.A6.e(true);
                    }
                    SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder(text);
                    int i = this.U;
                    jg2 jg2Var = new jg2((Object) this, (Object) obj, (byte) 9);
                    TLRPC.TL_textWithEntities tL_textWithEntities = new TLRPC.TL_textWithEntities();
                    CharSequence[] charSequenceArr = {spannableStringBuilder};
                    tL_textWithEntities.entities = sy6.e0(i).Z(charSequenceArr, true, true);
                    CharSequence charSequence = charSequenceArr[0];
                    tL_textWithEntities.text = charSequence != null ? charSequence.toString() : "";
                    xvd xvdVar = new xvd();
                    xvdVar.text = tL_textWithEntities;
                    xvdVar.proofread = b.a;
                    xvdVar.emojify = b.b;
                    xvdVar.translate_to_lang = b.c;
                    r1c r1cVar = b.d;
                    if (!(r1cVar instanceof u1c)) {
                        r1cVar = od.d(r1cVar);
                    }
                    xvdVar.tone = r1cVar;
                    this.C6 = ConnectionsManager.getInstance(i).sendRequestTyped(xvdVar, new lc(b2), new d(jg2Var, (byte) 8));
                    return true;
                }
            }
        }
        boolean z2 = this.v2;
        wie wieVar = this.N4;
        if (z2 && !b6f.h(this.U).p()) {
            xo9.z0(wieVar, getContext(), new hx1(this, (byte) 18), new hx1(this, (byte) 19));
            return true;
        }
        if (!e()) {
            return L1(true, 0, 0, 0L, true);
        }
        qk.I(this.G3, yv1Var.a(), new gy1(this, (byte) 3), wieVar);
        return true;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v102, types: [a6, android.view.View] */
    /* JADX WARN: Type inference failed for: r0v103, types: [android.view.View, org.telegram.ui.Components.ChatActivityEnterView$RecordCircle] */
    /* JADX WARN: Type inference failed for: r0v104, types: [android.view.View, org.telegram.ui.Components.l] */
    /* JADX WARN: Type inference failed for: r0v116, types: [org.telegram.ui.Components.ChatActivityEnterView$RecordCircle] */
    /* JADX WARN: Type inference failed for: r0v144, types: [dd1] */
    /* JADX WARN: Type inference failed for: r0v22, types: [z02] */
    /* JADX WARN: Type inference failed for: r0v96, types: [oz1, t54] */
    /* JADX WARN: Type inference failed for: r0v99, types: [yz1] */
    /* JADX WARN: Type inference failed for: r14v1 */
    /* JADX WARN: Type inference failed for: r14v12 */
    /* JADX WARN: Type inference failed for: r14v13, types: [boolean, int] */
    /* JADX WARN: Type inference failed for: r14v14 */
    /* JADX WARN: Type inference failed for: r14v2, types: [boolean, int] */
    /* JADX WARN: Type inference failed for: r14v4 */
    /* JADX WARN: Type inference failed for: r14v46 */
    /* JADX WARN: Type inference failed for: r14v47 */
    /* JADX WARN: Type inference failed for: r14v48 */
    /* JADX WARN: Type inference failed for: r14v49 */
    /* JADX WARN: Type inference failed for: r14v5, types: [boolean, int] */
    /* JADX WARN: Type inference failed for: r14v6 */
    /* JADX WARN: Type inference failed for: r15v1 */
    /* JADX WARN: Type inference failed for: r15v36 */
    /* JADX WARN: Type inference failed for: r15v38 */
    /* JADX WARN: Type inference failed for: r15v42 */
    /* JADX WARN: Type inference failed for: r15v45 */
    /* JADX WARN: Type inference failed for: r15v63 */
    /* JADX WARN: Type inference failed for: r15v64 */
    /* JADX WARN: Type inference failed for: r15v65 */
    /* JADX WARN: Type inference failed for: r15v66 */
    /* JADX WARN: Type inference failed for: r3v28, types: [z02] */
    /* JADX WARN: Type inference failed for: r42v2 */
    /* JADX WARN: Type inference failed for: r42v3 */
    /* JADX WARN: Type inference failed for: r42v4 */
    /* JADX WARN: Type inference failed for: r44v0, types: [byte, int] */
    /* JADX WARN: Type inference failed for: r5v89 */
    /* JADX WARN: Type inference failed for: r5v90, types: [boolean] */
    /* JADX WARN: Type inference failed for: r5v91 */
    /* JADX WARN: Type inference failed for: r8v36 */
    /* JADX WARN: Type inference failed for: r8v37, types: [boolean] */
    /* JADX WARN: Type inference failed for: r8v75 */
    public void K2(int i, boolean z) {
        int i2;
        int i3;
        int i4;
        ?? r14;
        boolean z2;
        int i5;
        char c;
        float f;
        int i6;
        ?? r142;
        boolean z3;
        char c2;
        int i7;
        ValueAnimator valueAnimator;
        boolean z4;
        ?? r42;
        long j;
        int i8;
        char c3;
        int i9;
        char c4;
        h02 h02Var;
        int i10;
        boolean z5;
        float f2;
        ?? r143;
        int i11;
        float f3;
        int i12;
        char c5;
        char c6;
        ViewGroup viewGroup;
        ViewGroup.LayoutParams layoutParams;
        int i13;
        float f4;
        k02 k02Var = k02.a;
        k02 k02Var2 = k02.b;
        Float valueOf = Float.valueOf(0.0f);
        if (i == 0 || i == 3) {
            h3();
        }
        if (i == 1 || i == 2 || i == 4 || i == 5) {
            i2 = 2;
            i3 = 4;
            i4 = 1;
            r14 = 0;
            g3(z);
        } else if (i == 0 && this.G7 && this.H7) {
            T2(false);
            i3 = 4;
            i4 = 1;
            i2 = 2;
            r14 = 0;
            Z2(0.0f, 0L, 160L);
        } else {
            i2 = 2;
            i3 = 4;
            boolean z6 = true;
            boolean z7 = false;
            r14 = z7;
            i4 = z6;
            if (i == 3) {
                r14 = z7;
                i4 = z6;
                if (this.G7) {
                    Z2(0.0f, 640L, 120L);
                    r14 = z7;
                    i4 = z6;
                }
            }
        }
        this.K1 = SystemClock.uptimeMillis() + 1500;
        s3(i);
        Runnable runnable = this.j0;
        if (runnable != null) {
            nm.r(runnable);
            this.j0 = null;
        }
        RecordCircle recordCircle = this.F2;
        if (recordCircle != null) {
            recordCircle.Q = r14;
        }
        boolean z8 = this.x3;
        Property property = View.TRANSLATION_X;
        Property property2 = View.ALPHA;
        Property property3 = View.SCALE_X;
        Property property4 = View.SCALE_Y;
        if (z8) {
            if (this.o3 == i4) {
                this.u7 = i;
                return;
            }
            ?? r5 = this.u7 == 3 ? i4 : r14;
            if (r5 == false) {
                this.S = r14;
                this.w7 = r14;
                l lVar = this.G2;
                if (lVar != null) {
                    lVar.H.f(i4, r14, r14);
                }
                sy6 e0 = sy6.e0(this.U);
                long j2 = this.I3;
                yv1 yv1Var = this.H3;
                e0.i2(j2, (yv1Var == null || !yv1Var.B4) ? 0L : yv1Var.b(), this.S);
                this.a2 = 0L;
            }
            f0();
            this.o3 = i4;
            ?? r0 = this.Y0;
            if (r0 != 0) {
                r0.setEnabled(r14);
            }
            try {
                if (this.i3 == null) {
                    PowerManager.WakeLock newWakeLock = ((PowerManager) org.telegram.messenger.a.b.getSystemService("power")).newWakeLock(536870918, "telegram:audio_record_lock");
                    this.i3 = newWakeLock;
                    newWakeLock.acquire();
                }
            } catch (Exception e) {
                tg4.f(e);
            }
            nm.h2(this.G3);
            ?? r02 = this.R3;
            if (r02 != 0) {
                r02.a0(r14);
            }
            AnimatorSet animatorSet = this.l3;
            if (animatorSet != null) {
                animatorSet.cancel();
            }
            AnimatorSet animatorSet2 = this.m3;
            if (animatorSet2 != null) {
                animatorSet2.cancel();
            }
            i0();
            ?? r03 = this.h1;
            if (r03 != 0) {
                r03.setVisibility(r14);
            }
            h0();
            ?? r04 = this.F2;
            if (r04 != 0) {
                r04.Q = r14;
                r04.setVisibility(r14);
                this.F2.setAmplitude(0.0d);
            }
            ?? r05 = this.G2;
            if (r05 != 0) {
                r05.setVisibility(r14);
            }
            d02 d02Var = this.d2;
            if (d02Var != null) {
                d02Var.d();
                this.d2.i();
                this.d2.setScaleX(0.0f);
                this.d2.setScaleY(0.0f);
                this.d2.e = i4;
            }
            this.l3 = new AnimatorSet();
            this.c1.setVisibility(m0() ? i3 : r14);
            SlideTextView slideTextView = this.c2;
            if (slideTextView != null) {
                slideTextView.setVisibility(m0() ? i3 : r14);
            }
            d02 d02Var2 = this.d2;
            if (d02Var2 != null) {
                d02Var2.e(m0());
            }
            this.c1.setTranslationX(nm.M(20.0f));
            this.c1.setAlpha(0.0f);
            byte b = this.u7;
            SlideTextView slideTextView2 = this.c2;
            if (b != 3) {
                slideTextView2.setTranslationX(nm.M(20.0f));
                this.c2.setAlpha(0.0f);
                this.c2.setCancelToProgress(0.0f);
                this.c2.a();
                this.c2.setEnabled(i4);
            } else {
                slideTextView2.setTranslationX(0.0f);
                this.c2.setAlpha(0.0f);
                this.c2.setCancelToProgress(1.0f);
                this.c2.setEnabled(i4);
            }
            this.F2.h(this.u7 == 3 ? i4 : r14);
            this.c3 = r14;
            d1();
            AnimatorSet animatorSet3 = new AnimatorSet();
            ux1 ux1Var = this.U0;
            rx1 rx1Var = this.Q4;
            float[] fArr = new float[i4];
            fArr[r14] = 0.0f;
            ObjectAnimator ofFloat = ObjectAnimator.ofFloat(ux1Var, rx1Var, fArr);
            ux1 ux1Var2 = this.U0;
            rx1 rx1Var2 = this.S4;
            float[] fArr2 = new float[i4];
            fArr2[r14] = 0.0f;
            ObjectAnimator ofFloat2 = ObjectAnimator.ofFloat(ux1Var2, rx1Var2, fArr2);
            d02 d02Var3 = this.d2;
            float[] fArr3 = new float[i4];
            fArr3[r14] = 1.0f;
            ObjectAnimator ofFloat3 = ObjectAnimator.ofFloat(d02Var3, (Property<d02, Float>) property4, fArr3);
            d02 d02Var4 = this.d2;
            float[] fArr4 = new float[i4];
            fArr4[r14] = 1.0f;
            ObjectAnimator ofFloat4 = ObjectAnimator.ofFloat(d02Var4, (Property<d02, Float>) property3, fArr4);
            h02 h02Var2 = this.c1;
            boolean z10 = r14;
            float[] fArr5 = new float[i4];
            fArr5[z10 ? 1 : 0] = 0.0f;
            ObjectAnimator ofFloat5 = ObjectAnimator.ofFloat(h02Var2, (Property<h02, Float>) property, fArr5);
            h02 h02Var3 = this.c1;
            float[] fArr6 = new float[i4];
            fArr6[z10 ? 1 : 0] = 1.0f;
            ObjectAnimator ofFloat6 = ObjectAnimator.ofFloat(h02Var3, (Property<h02, Float>) property2, fArr6);
            Animator[] animatorArr = new Animator[6];
            animatorArr[z10 ? 1 : 0] = ofFloat;
            animatorArr[i4] = ofFloat2;
            animatorArr[i2] = ofFloat3;
            animatorArr[3] = ofFloat4;
            animatorArr[i3] = ofFloat5;
            animatorArr[5] = ofFloat6;
            animatorSet3.playTogether(animatorArr);
            SlideTextView slideTextView3 = this.c2;
            float[] fArr7 = new float[i4];
            fArr7[z10 ? 1 : 0] = 0.0f;
            ObjectAnimator ofFloat7 = ObjectAnimator.ofFloat(slideTextView3, (Property<SlideTextView, Float>) property, fArr7);
            Animator[] animatorArr2 = new Animator[i4];
            animatorArr2[z10 ? 1 : 0] = ofFloat7;
            animatorSet3.playTogether(animatorArr2);
            SlideTextView slideTextView4 = this.c2;
            float[] fArr8 = new float[i4];
            fArr8[z10 ? 1 : 0] = 1.0f;
            ObjectAnimator ofFloat8 = ObjectAnimator.ofFloat(slideTextView4, (Property<SlideTextView, Float>) property2, fArr8);
            Animator[] animatorArr3 = new Animator[i4];
            animatorArr3[z10 ? 1 : 0] = ofFloat8;
            animatorSet3.playTogether(animatorArr3);
            l lVar2 = this.G2;
            if (lVar2 != null) {
                float[] fArr9 = new float[i4];
                fArr9[z10 ? 1 : 0] = 1.0f;
                ObjectAnimator ofFloat9 = ObjectAnimator.ofFloat(lVar2, (Property<l, Float>) property2, fArr9);
                Animator[] animatorArr4 = new Animator[i4];
                animatorArr4[z10 ? 1 : 0] = ofFloat9;
                animatorSet3.playTogether(animatorArr4);
            }
            if (this.f1 != null) {
                a aVar = this.d1;
                float[] fArr10 = new float[i4];
                f4 = 0.0f;
                fArr10[z10 ? 1 : 0] = 0.0f;
                ObjectAnimator ofFloat10 = ObjectAnimator.ofFloat(aVar, (Property<a, Float>) property2, fArr10);
                Animator[] animatorArr5 = new Animator[i4];
                animatorArr5[z10 ? 1 : 0] = ofFloat10;
                animatorSet3.playTogether(animatorArr5);
            } else {
                f4 = 0.0f;
            }
            ar0 ar0Var = this.p0;
            if (ar0Var != null) {
                float[] fArr11 = new float[i4];
                fArr11[z10 ? 1 : 0] = f4;
                ObjectAnimator ofFloat11 = ObjectAnimator.ofFloat(ar0Var, (Property<ar0, Float>) property4, fArr11);
                ar0 ar0Var2 = this.p0;
                float[] fArr12 = new float[i4];
                fArr12[z10 ? 1 : 0] = f4;
                ObjectAnimator ofFloat12 = ObjectAnimator.ofFloat(ar0Var2, (Property<ar0, Float>) property3, fArr12);
                ar0 ar0Var3 = this.p0;
                float[] fArr13 = new float[i4];
                fArr13[z10 ? 1 : 0] = f4;
                ObjectAnimator ofFloat13 = ObjectAnimator.ofFloat(ar0Var3, (Property<ar0, Float>) property2, fArr13);
                Animator[] animatorArr6 = new Animator[3];
                animatorArr6[z10 ? 1 : 0] = ofFloat11;
                animatorArr6[i4] = ofFloat12;
                animatorArr6[i2] = ofFloat13;
                animatorSet3.playTogether(animatorArr6);
            }
            AnimatorSet animatorSet4 = new AnimatorSet();
            uy1 uy1Var = this.I0;
            float[] fArr14 = new float[i4];
            fArr14[z10 ? 1 : 0] = m0() ? 1.0f : 0.0f;
            ObjectAnimator ofFloat14 = ObjectAnimator.ofFloat(uy1Var, (Property<uy1, Float>) property2, fArr14);
            sx1 sx1Var = this.i1;
            float[] fArr15 = new float[i4];
            fArr15[z10 ? 1 : 0] = 1.0f;
            ObjectAnimator ofFloat15 = ObjectAnimator.ofFloat(sx1Var, (Property<sx1, Float>) property2, fArr15);
            Animator[] animatorArr7 = new Animator[i2];
            animatorArr7[z10 ? 1 : 0] = ofFloat14;
            animatorArr7[i4] = ofFloat15;
            animatorSet4.playTogether(animatorArr7);
            if (!m0()) {
                uy1 uy1Var2 = this.I0;
                rx1 rx1Var3 = this.U4;
                float[] fArr16 = new float[i4];
                fArr16[z10 ? 1 : 0] = nm.M(20.0f);
                ObjectAnimator ofFloat16 = ObjectAnimator.ofFloat(uy1Var2, rx1Var3, fArr16);
                Animator[] animatorArr8 = new Animator[i4];
                animatorArr8[z10 ? 1 : 0] = ofFloat16;
                animatorSet4.playTogether(animatorArr8);
            }
            if (r5 != false) {
                fe9 fe9Var = this.l1;
                float[] fArr17 = new float[i4];
                fArr17[z10 ? 1 : 0] = 0.0f;
                ObjectAnimator ofFloat17 = ObjectAnimator.ofFloat(fe9Var, (Property<fe9, Float>) property2, fArr17);
                Animator[] animatorArr9 = new Animator[i4];
                animatorArr9[z10 ? 1 : 0] = ofFloat17;
                animatorSet4.playTogether(animatorArr9);
                sa9 sa9Var = this.k1;
                float[] fArr18 = new float[i4];
                fArr18[z10 ? 1 : 0] = 0.0f;
                ObjectAnimator ofFloat18 = ObjectAnimator.ofFloat(sa9Var, (Property<sa9, Float>) property2, fArr18);
                Animator[] animatorArr10 = new Animator[i4];
                animatorArr10[z10 ? 1 : 0] = ofFloat18;
                animatorSet4.playTogether(animatorArr10);
                sa9 sa9Var2 = this.k1;
                float[] fArr19 = new float[i4];
                fArr19[z10 ? 1 : 0] = 0.0f;
                ObjectAnimator ofFloat19 = ObjectAnimator.ofFloat(sa9Var2, (Property<sa9, Float>) property3, fArr19);
                Animator[] animatorArr11 = new Animator[i4];
                animatorArr11[z10 ? 1 : 0] = ofFloat19;
                animatorSet4.playTogether(animatorArr11);
                sa9 sa9Var3 = this.k1;
                float[] fArr20 = new float[i4];
                fArr20[z10 ? 1 : 0] = 0.0f;
                ObjectAnimator ofFloat20 = ObjectAnimator.ofFloat(sa9Var3, (Property<sa9, Float>) property4, fArr20);
                Animator[] animatorArr12 = new Animator[i4];
                animatorArr12[z10 ? 1 : 0] = ofFloat20;
                animatorSet4.playTogether(animatorArr12);
                boolean o3 = o3();
                fy1 fy1Var = this.j1;
                if (o3) {
                    fy1Var.animate().cancel();
                    this.j1.animate().alpha(0.0f).setStartDelay(0L).setDuration(90L).setInterpolator(h63.g).start();
                } else {
                    float[] fArr21 = new float[i4];
                    fArr21[z10 ? 1 : 0] = 0.0f;
                    ObjectAnimator ofFloat21 = ObjectAnimator.ofFloat(fy1Var, (Property<fy1, Float>) property2, fArr21);
                    Animator[] animatorArr13 = new Animator[i4];
                    animatorArr13[z10 ? 1 : 0] = ofFloat21;
                    animatorSet4.playTogether(animatorArr13);
                }
            }
            if (this.B2 != null) {
                ValueAnimator p = p(nm.M(30.0f));
                dy1 dy1Var = this.B2;
                float[] fArr22 = new float[i4];
                fArr22[z10 ? 1 : 0] = 0.0f;
                ObjectAnimator ofFloat22 = ObjectAnimator.ofFloat(dy1Var, (Property<dy1, Float>) property2, fArr22);
                Animator[] animatorArr14 = new Animator[2];
                animatorArr14[z10 ? 1 : 0] = p;
                animatorArr14[i4] = ofFloat22;
                animatorSet4.playTogether(animatorArr14);
            }
            oje ojeVar = this.h2;
            if (ojeVar != null) {
                rx1 rx1Var4 = this.T4;
                float[] fArr23 = new float[i4];
                fArr23[z10 ? 1 : 0] = nm.M(30.0f);
                ObjectAnimator ofFloat23 = ObjectAnimator.ofFloat(ojeVar, rx1Var4, fArr23);
                oje ojeVar2 = this.h2;
                rx1 rx1Var5 = this.R4;
                float[] fArr24 = new float[i4];
                fArr24[z10 ? 1 : 0] = 0.0f;
                ObjectAnimator ofFloat24 = ObjectAnimator.ofFloat(ojeVar2, rx1Var5, fArr24);
                Animator[] animatorArr15 = new Animator[2];
                animatorArr15[z10 ? 1 : 0] = ofFloat23;
                animatorArr15[i4] = ofFloat24;
                animatorSet4.playTogether(animatorArr15);
                ViewPropertyAnimator viewPropertyAnimator = this.i2;
                if (viewPropertyAnimator != null) {
                    viewPropertyAnimator.cancel();
                    this.i2 = null;
                }
                vx1 vx1Var = this.j2;
                this.n2 = 0.0f;
                float[] fArr25 = new float[i4];
                fArr25[z10 ? 1 : 0] = 0.0f;
                ObjectAnimator ofFloat25 = ObjectAnimator.ofFloat(vx1Var, (Property<vx1, Float>) property2, fArr25);
                vx1 vx1Var2 = this.j2;
                float[] fArr26 = new float[i4];
                fArr26[z10 ? 1 : 0] = 0.5f;
                ObjectAnimator ofFloat26 = ObjectAnimator.ofFloat(vx1Var2, (Property<vx1, Float>) property3, fArr26);
                vx1 vx1Var3 = this.j2;
                float[] fArr27 = new float[i4];
                fArr27[z10 ? 1 : 0] = 0.5f;
                ObjectAnimator ofFloat27 = ObjectAnimator.ofFloat(vx1Var3, (Property<vx1, Float>) property4, fArr27);
                Animator[] animatorArr16 = new Animator[3];
                animatorArr16[z10 ? 1 : 0] = ofFloat25;
                animatorArr16[i4] = ofFloat26;
                animatorArr16[2] = ofFloat27;
                animatorSet4.playTogether(animatorArr16);
            }
            z02 z02Var = this.e9;
            if (z02Var != null) {
                z02Var.e(z10 ? 1 : 0, z10, i4);
            }
            if (r5 != false && o3()) {
                animatorSet3.setStartDelay(110L);
            }
            AnimatorSet animatorSet5 = this.l3;
            AnimatorSet duration = animatorSet3.setDuration(150L);
            AnimatorSet duration2 = animatorSet4.setDuration(150L);
            RecordCircle recordCircle2 = this.F2;
            b bVar = this.m4;
            float[] fArr28 = new float[i4];
            fArr28[0] = 1.0f;
            ObjectAnimator duration3 = ObjectAnimator.ofFloat(recordCircle2, bVar, fArr28).setDuration(300L);
            Animator[] animatorArr17 = new Animator[3];
            animatorArr17[0] = duration;
            animatorArr17[i4] = duration2;
            animatorArr17[2] = duration3;
            animatorSet5.playTogether(animatorArr17);
            if (r5 == false) {
                AnimatorSet animatorSet6 = this.l3;
                RecordCircle recordCircle3 = this.F2;
                d dVar = this.n4;
                float[] fArr29 = new float[i4];
                fArr29[0] = 1.0f;
                ObjectAnimator duration4 = ObjectAnimator.ofFloat(recordCircle3, dVar, fArr29).setDuration(300L);
                Animator[] animatorArr18 = new Animator[i4];
                animatorArr18[0] = duration4;
                animatorSet6.playTogether(animatorArr18);
            }
            this.l3.addListener(new h(this, r5));
            this.l3.setInterpolator(new DecelerateInterpolator());
            this.l3.start();
            this.c1.b(this.a2);
        } else {
            if (this.c3 && i == 3) {
                return;
            }
            PowerManager.WakeLock wakeLock = this.i3;
            if (wakeLock != null) {
                try {
                    wakeLock.release();
                    this.i3 = null;
                } catch (Exception e2) {
                    tg4.f(e2);
                }
            }
            nm.P3(this.G3);
            this.e4 = false;
            if (!this.o3) {
                this.u7 = i;
                return;
            }
            this.V.b().V4(this.I3, getThreadMessageId());
            this.o3 = false;
            oz1 oz1Var = this.Y0;
            if (oz1Var != null) {
                oz1Var.setEnabled(i4);
            }
            AnimatorSet animatorSet7 = this.l3;
            if (animatorSet7 != null) {
                z2 = animatorSet7.isRunning();
                ay1 ay1Var = this.f1;
                if (ay1Var != null) {
                    ay1Var.setScaleX(1.0f);
                    this.f1.setScaleY(1.0f);
                }
                this.l3.removeAllListeners();
                this.l3.cancel();
            } else {
                z2 = false;
            }
            AnimatorSet animatorSet8 = this.m3;
            if (animatorSet8 != null) {
                animatorSet8.cancel();
            }
            uy1 uy1Var3 = this.I0;
            if (uy1Var3 != null) {
                uy1Var3.setVisibility(0);
            }
            this.l3 = new AnimatorSet();
            if (z2 || i == i3) {
                float f5 = 0.5f;
                ay1 ay1Var2 = this.f1;
                if (ay1Var2 != null) {
                    ay1Var2.setVisibility(0);
                }
                AnimatorSet animatorSet9 = this.l3;
                ObjectAnimator ofFloat28 = ObjectAnimator.ofFloat(this.U0, this.Q4, 1.0f);
                ux1 ux1Var3 = this.U0;
                rx1 rx1Var6 = this.S4;
                if (!this.E0) {
                    f5 = 1.0f;
                }
                animatorSet9.playTogether(ofFloat28, ObjectAnimator.ofFloat(ux1Var3, rx1Var6, f5), ObjectAnimator.ofFloat(this.d2, (Property<d02, Float>) property4, 0.0f), ObjectAnimator.ofFloat(this.d2, (Property<d02, Float>) property3, 0.0f), ObjectAnimator.ofFloat(this.F2, this.m4, 0.0f), ObjectAnimator.ofFloat(this.F2, this.n4, 0.0f), ObjectAnimator.ofFloat(this.d1, (Property<a, Float>) property2, 1.0f), ObjectAnimator.ofFloat(this.c1, (Property<h02, Float>) property2, 0.0f), ObjectAnimator.ofFloat(this.d1, (Property<a, Float>) property2, 1.0f), ObjectAnimator.ofFloat(this.I0, (Property<uy1, Float>) property2, 1.0f), ObjectAnimator.ofFloat(this.I0, this.U4, 0.0f), ObjectAnimator.ofFloat(this, "slideToCancelProgress", 1.0f));
                l lVar3 = this.G2;
                if (lVar3 != null) {
                    i5 = 1;
                    c = 0;
                    this.l3.playTogether(ObjectAnimator.ofFloat(lVar3, (Property<l, Float>) property2, 0.0f));
                    this.G2.h();
                } else {
                    i5 = 1;
                    c = 0;
                }
                ar0 ar0Var4 = this.p0;
                if (ar0Var4 != null) {
                    AnimatorSet animatorSet10 = this.l3;
                    float[] fArr30 = new float[i5];
                    f = 1.0f;
                    fArr30[c] = 1.0f;
                    ObjectAnimator ofFloat29 = ObjectAnimator.ofFloat(ar0Var4, (Property<ar0, Float>) property4, fArr30);
                    ar0 ar0Var5 = this.p0;
                    float[] fArr31 = new float[i5];
                    fArr31[c] = 1.0f;
                    ObjectAnimator ofFloat30 = ObjectAnimator.ofFloat(ar0Var5, (Property<ar0, Float>) property3, fArr31);
                    ar0 ar0Var6 = this.p0;
                    float[] fArr32 = new float[i5];
                    fArr32[c] = 1.0f;
                    ObjectAnimator ofFloat31 = ObjectAnimator.ofFloat(ar0Var6, (Property<ar0, Float>) property2, fArr32);
                    Animator[] animatorArr19 = new Animator[3];
                    animatorArr19[c] = ofFloat29;
                    animatorArr19[i5] = ofFloat30;
                    animatorArr19[2] = ofFloat31;
                    animatorSet10.playTogether(animatorArr19);
                } else {
                    f = 1.0f;
                }
                ay1 ay1Var3 = this.f1;
                if (ay1Var3 != null) {
                    ay1Var3.setScaleX(f);
                    this.f1.setScaleY(f);
                    i6 = 1;
                    this.l3.playTogether(ObjectAnimator.ofFloat(this.d1, (Property<a, Float>) property2, f));
                    this.f1.j(this.g1 ? k02Var2 : k02Var, true);
                } else {
                    i6 = 1;
                }
                if (this.B2 != null) {
                    AnimatorSet animatorSet11 = this.l3;
                    ValueAnimator p2 = p(0.0f);
                    dy1 dy1Var2 = this.B2;
                    float[] fArr33 = new float[i6];
                    fArr33[0] = 1.0f;
                    ObjectAnimator ofFloat32 = ObjectAnimator.ofFloat(dy1Var2, (Property<dy1, Float>) property2, fArr33);
                    Animator[] animatorArr20 = new Animator[2];
                    animatorArr20[0] = p2;
                    animatorArr20[i6] = ofFloat32;
                    animatorSet11.playTogether(animatorArr20);
                }
                if (this.h2 != null) {
                    ViewPropertyAnimator viewPropertyAnimator2 = this.i2;
                    if (viewPropertyAnimator2 != null) {
                        viewPropertyAnimator2.cancel();
                        this.i2 = null;
                    }
                    D1();
                    z3 = true;
                    r142 = 0;
                    this.l3.playTogether(ObjectAnimator.ofFloat(this.h2, this.T4, 0.0f), ObjectAnimator.ofFloat(this.h2, this.R4, r3() ? 0.0f : 1.0f));
                    this.l3.playTogether(A());
                    AnimatorSet animatorSet12 = this.l3;
                    vx1 vx1Var4 = this.j2;
                    this.n2 = 1.0f;
                    animatorSet12.playTogether(ObjectAnimator.ofFloat(vx1Var4, (Property<vx1, Float>) property2, 1.0f), ObjectAnimator.ofFloat(this.j2, (Property<vx1, Float>) property3, 1.0f), ObjectAnimator.ofFloat(this.j2, (Property<vx1, Float>) property4, 1.0f));
                } else {
                    r142 = 0;
                    z3 = true;
                }
                ?? r06 = this.e9;
                if (r06 != 0) {
                    r06.e(r142, r142, z3);
                }
                this.c3 = z3;
                d1();
                this.l3.setDuration(150L);
            } else {
                if (i == 3) {
                    f0();
                    h0();
                    t(z);
                    SlideTextView slideTextView5 = this.c2;
                    if (slideTextView5 != null) {
                        slideTextView5.setEnabled(false);
                    }
                    if (this.g1) {
                        fe9 fe9Var2 = this.l1;
                        if (fe9Var2 != null) {
                            fe9Var2.setVisibility(8);
                        }
                        sx1 sx1Var2 = this.i1;
                        if (sx1Var2 != null) {
                            sx1Var2.setAlpha(1.0f);
                            this.i1.setVisibility(0);
                        }
                        sa9 sa9Var4 = this.k1;
                        if (sa9Var4 != null) {
                            sa9Var4.setProgress(0.0f);
                            this.k1.i();
                        }
                        f3 = 1.0f;
                    } else {
                        fy1 fy1Var2 = this.j1;
                        if (fy1Var2 != null) {
                            fy1Var2.setVisibility(8);
                            d1();
                        }
                        sx1 sx1Var3 = this.i1;
                        if (sx1Var3 != null) {
                            i12 = 0;
                            sx1Var3.setVisibility(0);
                            f3 = 1.0f;
                            this.i1.setAlpha(1.0f);
                        } else {
                            f3 = 1.0f;
                            i12 = 0;
                        }
                        fe9 fe9Var3 = this.l1;
                        if (fe9Var3 != null) {
                            fe9Var3.setVisibility(i12);
                            this.l1.setAlpha(0.0f);
                        }
                    }
                    this.m5 = i4;
                    this.e5 = f3;
                    this.c5 = this.b5;
                    this.a5 = f3;
                    SlideTextView slideTextView6 = this.c2;
                    if (slideTextView6 != null) {
                        slideTextView6.setCancelToProgress(f3);
                    }
                    l lVar4 = this.G2;
                    if (lVar4 != null) {
                        lVar4.invalidate();
                    }
                    sa9 sa9Var5 = this.k1;
                    if (sa9Var5 != null) {
                        sa9Var5.setAlpha(0.0f);
                        this.k1.setScaleX(0.0f);
                        this.k1.setScaleY(0.0f);
                        this.k1.setProgress(0.0f);
                        this.k1.i();
                    }
                    if (this.g1 || this.m6) {
                        c5 = '\t';
                        c6 = 7;
                        this.j1.setVisibility(0);
                        viewGroup = null;
                        layoutParams = null;
                    } else {
                        viewGroup = (ViewGroup) this.i1.getParent();
                        layoutParams = this.i1.getLayoutParams();
                        viewGroup.removeView(this.i1);
                        c5 = '\t';
                        c6 = 7;
                        FrameLayout.LayoutParams layoutParams2 = new FrameLayout.LayoutParams(viewGroup.getMeasuredWidth() - (this.R2 == null ? h50.d(44.0f, this.N0.l(), 0) : 0), nm.M(44.0f));
                        layoutParams2.gravity = 80;
                        layoutParams2.leftMargin = nm.M(7.0f);
                        layoutParams2.rightMargin = nm.M(7.0f);
                        this.e2.addView(this.i1, layoutParams2);
                        this.j1.setVisibility(8);
                    }
                    d1();
                    AnimatorSet animatorSet13 = new AnimatorSet();
                    if (z) {
                        this.l1.setAllowDraw(false);
                        ValueAnimator ofFloat33 = ValueAnimator.ofFloat(0.0f, 1.0f);
                        ofFloat33.addUpdateListener(new pw1(this, (byte) 15));
                        ofFloat33.addListener(new i(this));
                        ofFloat33.setDuration(this.g1 ? 490L : this.M1 ? 560L : 580L);
                        if (this.M1 && !this.g1) {
                            ofFloat33.setInterpolator(new LinearInterpolator());
                        }
                        AnimatorSet animatorSet14 = new AnimatorSet();
                        d02 d02Var5 = this.d2;
                        float[] fArr34 = new float[i4];
                        fArr34[0] = 0.0f;
                        ObjectAnimator ofFloat34 = ObjectAnimator.ofFloat(d02Var5, (Property<d02, Float>) property4, fArr34);
                        d02 d02Var6 = this.d2;
                        float[] fArr35 = new float[i4];
                        fArr35[0] = 0.0f;
                        ObjectAnimator ofFloat35 = ObjectAnimator.ofFloat(d02Var6, (Property<d02, Float>) property3, fArr35);
                        h02 h02Var4 = this.c1;
                        float[] fArr36 = new float[i4];
                        fArr36[0] = 0.0f;
                        ObjectAnimator ofFloat36 = ObjectAnimator.ofFloat(h02Var4, (Property<h02, Float>) property2, fArr36);
                        ObjectAnimator ofFloat37 = ObjectAnimator.ofFloat(this.c1, (Property<h02, Float>) property, -nm.M(20.0f));
                        ObjectAnimator ofFloat38 = ObjectAnimator.ofFloat(this.c2, (Property<SlideTextView, Float>) property2, 0.0f);
                        ObjectAnimator ofFloat39 = ObjectAnimator.ofFloat(this.k1, (Property<sa9, Float>) property2, 1.0f);
                        ObjectAnimator ofFloat40 = ObjectAnimator.ofFloat(this.k1, (Property<sa9, Float>) property4, 1.0f);
                        ObjectAnimator ofFloat41 = ObjectAnimator.ofFloat(this.k1, (Property<sa9, Float>) property3, 1.0f);
                        ObjectAnimator ofFloat42 = ObjectAnimator.ofFloat(this.U0, this.Q4, 0.0f);
                        ObjectAnimator ofFloat43 = ObjectAnimator.ofFloat(this.U0, this.S4, 0.0f);
                        ObjectAnimator ofFloat44 = ObjectAnimator.ofFloat(this.I0, (Property<uy1, Float>) property2, 0.0f);
                        Animator[] animatorArr21 = new Animator[11];
                        animatorArr21[0] = ofFloat34;
                        animatorArr21[1] = ofFloat35;
                        animatorArr21[2] = ofFloat36;
                        animatorArr21[3] = ofFloat37;
                        animatorArr21[4] = ofFloat38;
                        animatorArr21[5] = ofFloat39;
                        animatorArr21[6] = ofFloat40;
                        animatorArr21[c6] = ofFloat41;
                        animatorArr21[8] = ofFloat42;
                        animatorArr21[c5] = ofFloat43;
                        animatorArr21[10] = ofFloat44;
                        animatorSet14.playTogether(animatorArr21);
                        if (this.k1 != null) {
                            float f6 = (o3() && this.g1) ? 1.0f : 0.0f;
                            this.k1.setAlpha(0.0f);
                            this.k1.setScaleX(f6);
                            this.k1.setScaleY(f6);
                        }
                        if (this.f1 != null) {
                            i13 = 1;
                            animatorSet14.playTogether(ObjectAnimator.ofFloat(this.d1, (Property<a, Float>) property2, 1.0f), ObjectAnimator.ofFloat(this.d1, (Property<a, Float>) property3, 1.0f), ObjectAnimator.ofFloat(this.d1, (Property<a, Float>) property4, 1.0f));
                            this.f1.j(this.g1 ? k02Var2 : k02Var, true);
                        } else {
                            i13 = 1;
                        }
                        ar0 ar0Var7 = this.p0;
                        if (ar0Var7 != null) {
                            float[] fArr37 = new float[i13];
                            fArr37[0] = 0.0f;
                            ObjectAnimator ofFloat45 = ObjectAnimator.ofFloat(ar0Var7, (Property<ar0, Float>) property2, fArr37);
                            ar0 ar0Var8 = this.p0;
                            float[] fArr38 = new float[i13];
                            fArr38[0] = 0.0f;
                            ObjectAnimator ofFloat46 = ObjectAnimator.ofFloat(ar0Var8, (Property<ar0, Float>) property3, fArr38);
                            ar0 ar0Var9 = this.p0;
                            float[] fArr39 = new float[i13];
                            fArr39[0] = 0.0f;
                            ObjectAnimator ofFloat47 = ObjectAnimator.ofFloat(ar0Var9, (Property<ar0, Float>) property4, fArr39);
                            Animator[] animatorArr22 = new Animator[3];
                            animatorArr22[0] = ofFloat45;
                            animatorArr22[i13] = ofFloat46;
                            animatorArr22[2] = ofFloat47;
                            animatorSet14.playTogether(animatorArr22);
                        }
                        animatorSet14.addListener(new qx1(this, (byte) 11));
                        boolean z11 = this.M1 && !this.g1;
                        animatorSet14.setDuration(z11 ? 120L : 150L);
                        animatorSet14.setStartDelay(z11 ? 0L : 150L);
                        if (this.g1) {
                            this.j1.animate().cancel();
                            this.j1.setAlpha(0.0f);
                            animatorSet13.playTogether(ObjectAnimator.ofFloat(this.j1, (Property<fy1, Float>) property2, 1.0f));
                            animatorSet13.setDuration(o3() ? 220L : 150L);
                            animatorSet13.setStartDelay(o3() ? 120L : 430L);
                        }
                        this.l3.playTogether(animatorSet14, ofFloat33, animatorSet13);
                        this.l3.addListener(new i8(this, viewGroup, layoutParams, (byte) 4));
                    } else {
                        i0();
                        this.m4.set(this.F2, Float.valueOf(1.0f));
                        this.F2.setTransformToSeekbar(1.0f);
                        if (!this.g1) {
                            float f7 = this.g5;
                            if (f7 != 0.0f && this.l1 != null) {
                                float interpolation = h63.j.getInterpolation(Math.max(0.0f, ((f7 - 0.38f) - 0.25f) / 0.37f));
                                fe9 fe9Var4 = this.l1;
                                if (this.M1) {
                                    interpolation = 1.0f;
                                }
                                fe9Var4.setAlpha(interpolation);
                                this.l1.invalidate();
                            }
                        }
                        this.d2.setScaleY(0.0f);
                        this.d2.setScaleX(0.0f);
                        this.c1.setAlpha(0.0f);
                        this.c1.setTranslationX(-nm.M(20.0f));
                        this.c2.setAlpha(0.0f);
                        this.k1.setAlpha(1.0f);
                        this.k1.setScaleY(1.0f);
                        this.k1.setScaleX(1.0f);
                        this.Q4.set(this.U0, valueOf);
                        this.S4.set(this.U0, valueOf);
                        this.I0.setAlpha(0.0f);
                        ay1 ay1Var4 = this.f1;
                        if (ay1Var4 != null) {
                            ay1Var4.j(this.g1 ? k02Var2 : k02Var, z);
                            this.d1.setAlpha(1.0f);
                            this.d1.setScaleX(1.0f);
                            this.d1.setScaleY(1.0f);
                        }
                        ar0 ar0Var10 = this.p0;
                        if (ar0Var10 != null) {
                            ar0Var10.setAlpha(0.0f);
                            this.p0.setScaleX(0.0f);
                            this.p0.setScaleY(0.0f);
                        }
                        if (this.g1) {
                            this.j1.setAlpha(1.0f);
                        }
                        if (viewGroup != null) {
                            this.e2.removeView(this.i1);
                            viewGroup.addView(this.i1, layoutParams);
                        }
                        this.i1.setAlpha(1.0f);
                        this.l1.setAlpha(1.0f);
                        this.h = 0.0f;
                        this.n = 0.0f;
                        E2();
                        d1();
                    }
                } else if (i == 2 || i == 5) {
                    ay1 ay1Var5 = this.f1;
                    if (ay1Var5 != null) {
                        ay1Var5.setVisibility(0);
                    }
                    this.c3 = true;
                    d1();
                    ValueAnimator g0 = g0();
                    if (g0 != null) {
                        nm.i3(new hx1(this, (byte) 23), 80L);
                    }
                    AnimatorSet animatorSet15 = new AnimatorSet();
                    if (g0 == null) {
                        c2 = 0;
                        i7 = 1;
                        animatorSet15.playTogether(ObjectAnimator.ofFloat(this.U0, this.Q4, 1.0f), ObjectAnimator.ofFloat(this.U0, this.S4, this.E0 ? 0.5f : 1.0f), ObjectAnimator.ofFloat(this.d2, (Property<d02, Float>) property4, 0.0f), ObjectAnimator.ofFloat(this.d2, (Property<d02, Float>) property3, 0.0f));
                    } else {
                        c2 = 0;
                        i7 = 1;
                    }
                    l lVar5 = this.G2;
                    int i14 = i7;
                    if (lVar5 != null) {
                        float[] fArr40 = new float[i14];
                        fArr40[c2] = 0.0f;
                        ObjectAnimator ofFloat48 = ObjectAnimator.ofFloat(lVar5, (Property<l, Float>) property2, fArr40);
                        ofFloat48.setDuration(160L);
                        ofFloat48.setInterpolator(h63.g);
                        AnimatorSet animatorSet16 = this.l3;
                        Animator[] animatorArr23 = new Animator[i14];
                        animatorArr23[c2] = ofFloat48;
                        animatorSet16.playTogether(animatorArr23);
                        this.G2.h();
                    }
                    ar0 ar0Var11 = this.p0;
                    if (ar0Var11 != null) {
                        float[] fArr41 = new float[i14];
                        fArr41[c2] = 1.0f;
                        ObjectAnimator ofFloat49 = ObjectAnimator.ofFloat(ar0Var11, (Property<ar0, Float>) property4, fArr41);
                        ar0 ar0Var12 = this.p0;
                        float[] fArr42 = new float[i14];
                        fArr42[c2] = 1.0f;
                        ObjectAnimator ofFloat50 = ObjectAnimator.ofFloat(ar0Var12, (Property<ar0, Float>) property3, fArr42);
                        ar0 ar0Var13 = this.p0;
                        float[] fArr43 = new float[i14];
                        fArr43[c2] = 1.0f;
                        ObjectAnimator ofFloat51 = ObjectAnimator.ofFloat(ar0Var13, (Property<ar0, Float>) property2, fArr43);
                        Animator[] animatorArr24 = new Animator[3];
                        animatorArr24[c2] = ofFloat49;
                        animatorArr24[i14] = ofFloat50;
                        animatorArr24[2] = ofFloat51;
                        animatorSet15.playTogether(animatorArr24);
                    }
                    AnimatorSet animatorSet17 = new AnimatorSet();
                    if (g0 != null) {
                        SlideTextView slideTextView7 = this.c2;
                        float[] fArr44 = new float[i14];
                        fArr44[c2] = 0.0f;
                        ObjectAnimator ofFloat52 = ObjectAnimator.ofFloat(slideTextView7, (Property<SlideTextView, Float>) property2, fArr44);
                        Animator[] animatorArr25 = new Animator[i14];
                        animatorArr25[c2] = ofFloat52;
                        animatorSet17.playTogether(animatorArr25);
                        valueAnimator = g0;
                    } else {
                        h02 h02Var5 = this.c1;
                        float[] fArr45 = new float[i14];
                        fArr45[c2] = 0.0f;
                        ObjectAnimator ofFloat53 = ObjectAnimator.ofFloat(h02Var5, (Property<h02, Float>) property2, fArr45);
                        h02 h02Var6 = this.c1;
                        float[] fArr46 = new float[i14];
                        fArr46[c2] = -nm.M(20.0f);
                        ObjectAnimator ofFloat54 = ObjectAnimator.ofFloat(h02Var6, (Property<h02, Float>) property, fArr46);
                        SlideTextView slideTextView8 = this.c2;
                        float[] fArr47 = new float[i14];
                        fArr47[c2] = 0.0f;
                        ObjectAnimator ofFloat55 = ObjectAnimator.ofFloat(slideTextView8, (Property<SlideTextView, Float>) property2, fArr47);
                        SlideTextView slideTextView9 = this.c2;
                        valueAnimator = g0;
                        float[] fArr48 = new float[1];
                        fArr48[c2] = -nm.M(20.0f);
                        ObjectAnimator ofFloat56 = ObjectAnimator.ofFloat(slideTextView9, (Property<SlideTextView, Float>) property, fArr48);
                        Animator[] animatorArr26 = new Animator[4];
                        animatorArr26[c2] = ofFloat53;
                        animatorArr26[1] = ofFloat54;
                        animatorArr26[2] = ofFloat55;
                        animatorArr26[3] = ofFloat56;
                        animatorSet17.playTogether(animatorArr26);
                    }
                    if (i != 5) {
                        this.d1.setScaleX(0.0f);
                        this.d1.setScaleY(0.0f);
                        vx1 vx1Var5 = this.j2;
                        if (vx1Var5 != null && vx1Var5.getVisibility() == 0) {
                            this.j2.setScaleX(0.5f);
                            this.j2.setScaleY(0.5f);
                        }
                        vx1 vx1Var6 = this.p2;
                        if (vx1Var6 != null && vx1Var6.getVisibility() == 0) {
                            this.p2.setScaleX(0.0f);
                            this.p2.setScaleY(0.0f);
                        }
                        animatorSet15.playTogether(ObjectAnimator.ofFloat(this, "slideToCancelProgress", 1.0f), ObjectAnimator.ofFloat(this.d1, (Property<a, Float>) property3, 1.0f), ObjectAnimator.ofFloat(this.d1, (Property<a, Float>) property4, 1.0f), ObjectAnimator.ofFloat(this.d1, (Property<a, Float>) property2, 1.0f));
                        if (this.h2 != null) {
                            ViewPropertyAnimator viewPropertyAnimator3 = this.i2;
                            if (viewPropertyAnimator3 != null) {
                                viewPropertyAnimator3.cancel();
                                this.i2 = null;
                            }
                            D1();
                            i10 = 1;
                            animatorSet15.playTogether(ObjectAnimator.ofFloat(this.h2, this.R4, (r3() || this.X6) ? 0.0f : 1.0f), ObjectAnimator.ofFloat(this.h2, this.T4, 0.0f));
                            animatorSet15.playTogether(A());
                            vx1 vx1Var7 = this.j2;
                            this.n2 = 1.0f;
                            z5 = false;
                            animatorSet15.playTogether(ObjectAnimator.ofFloat(vx1Var7, (Property<vx1, Float>) property2, 1.0f), ObjectAnimator.ofFloat(this.j2, (Property<vx1, Float>) property3, 1.0f), ObjectAnimator.ofFloat(this.j2, (Property<vx1, Float>) property4, 1.0f));
                        } else {
                            i10 = 1;
                            z5 = false;
                        }
                        z02 z02Var2 = this.e9;
                        boolean z12 = z5;
                        if (z02Var2 != null) {
                            z02Var2.e(z12 ? 1 : 0, z12, i10);
                        }
                        vx1 vx1Var8 = this.p2;
                        if (vx1Var8 != null) {
                            float[] fArr49 = new float[i10];
                            fArr49[z12 ? 1 : 0] = 1.0f;
                            ObjectAnimator ofFloat57 = ObjectAnimator.ofFloat(vx1Var8, (Property<vx1, Float>) property3, fArr49);
                            vx1 vx1Var9 = this.p2;
                            float[] fArr50 = new float[i10];
                            fArr50[z12 ? 1 : 0] = 1.0f;
                            ObjectAnimator ofFloat58 = ObjectAnimator.ofFloat(vx1Var9, (Property<vx1, Float>) property4, fArr50);
                            Animator[] animatorArr27 = new Animator[2];
                            animatorArr27[z12 ? 1 : 0] = ofFloat57;
                            animatorArr27[i10] = ofFloat58;
                            animatorSet15.playTogether(animatorArr27);
                        }
                        if (this.f1 != null) {
                            a aVar2 = this.d1;
                            float[] fArr51 = new float[i10];
                            fArr51[z12 ? 1 : 0] = 1.0f;
                            ObjectAnimator ofFloat59 = ObjectAnimator.ofFloat(aVar2, (Property<a, Float>) property2, fArr51);
                            Animator[] animatorArr28 = new Animator[i10];
                            animatorArr28[z12 ? 1 : 0] = ofFloat59;
                            animatorSet15.playTogether(animatorArr28);
                            a aVar3 = this.d1;
                            float[] fArr52 = new float[i10];
                            fArr52[z12 ? 1 : 0] = 1.0f;
                            ObjectAnimator ofFloat60 = ObjectAnimator.ofFloat(aVar3, (Property<a, Float>) property3, fArr52);
                            Animator[] animatorArr29 = new Animator[i10];
                            animatorArr29[z12 ? 1 : 0] = ofFloat60;
                            animatorSet15.playTogether(animatorArr29);
                            a aVar4 = this.d1;
                            float[] fArr53 = new float[i10];
                            fArr53[z12 ? 1 : 0] = 1.0f;
                            ObjectAnimator ofFloat61 = ObjectAnimator.ofFloat(aVar4, (Property<a, Float>) property4, fArr53);
                            Animator[] animatorArr30 = new Animator[i10];
                            animatorArr30[z12 ? 1 : 0] = ofFloat61;
                            animatorSet15.playTogether(animatorArr30);
                            this.f1.j(this.g1 ? k02Var2 : k02Var, i10);
                        }
                        dy1 dy1Var3 = this.B2;
                        if (dy1Var3 != null) {
                            float[] fArr54 = new float[i10];
                            fArr54[0] = this.X6 ? 0.0f : 1.0f;
                            ObjectAnimator ofFloat62 = ObjectAnimator.ofFloat(dy1Var3, (Property<dy1, Float>) property2, fArr54);
                            ValueAnimator p3 = p(0.0f);
                            Animator[] animatorArr31 = new Animator[2];
                            animatorArr31[0] = ofFloat62;
                            animatorArr31[i10] = p3;
                            animatorSet15.playTogether(animatorArr31);
                        }
                        j = 150;
                    } else {
                        AnimatorSet animatorSet18 = new AnimatorSet();
                        if (i != 5) {
                            animatorSet18.playTogether(ObjectAnimator.ofFloat(this.d1, (Property<a, Float>) property2, 1.0f));
                        }
                        if (this.h2 != null) {
                            ViewPropertyAnimator viewPropertyAnimator4 = this.i2;
                            if (viewPropertyAnimator4 != null) {
                                viewPropertyAnimator4.cancel();
                                this.i2 = null;
                            }
                            D1();
                            r42 = true;
                            animatorSet18.playTogether(ObjectAnimator.ofFloat(this.h2, this.T4, 0.0f), ObjectAnimator.ofFloat(this.h2, this.R4, (r3() || this.X6) ? 0.0f : 1.0f));
                            animatorSet18.playTogether(A());
                            vx1 vx1Var10 = this.j2;
                            this.n2 = 1.0f;
                            z4 = false;
                            animatorSet18.playTogether(ObjectAnimator.ofFloat(vx1Var10, (Property<vx1, Float>) property2, 1.0f), ObjectAnimator.ofFloat(this.j2, (Property<vx1, Float>) property3, 1.0f), ObjectAnimator.ofFloat(this.j2, (Property<vx1, Float>) property4, 1.0f));
                        } else {
                            z4 = false;
                            r42 = true;
                        }
                        z02 z02Var3 = this.e9;
                        boolean z13 = z4;
                        int i15 = r42;
                        if (z02Var3 != null) {
                            z02Var3.e(z13 ? 1 : 0, z13, i15);
                        }
                        dy1 dy1Var4 = this.B2;
                        if (dy1Var4 != null) {
                            float[] fArr55 = new float[i15];
                            fArr55[z13 ? 1 : 0] = this.X6 ? 0.0f : 1.0f;
                            ObjectAnimator ofFloat63 = ObjectAnimator.ofFloat(dy1Var4, (Property<dy1, Float>) property2, fArr55);
                            ValueAnimator p4 = p(0.0f);
                            Animator[] animatorArr32 = new Animator[2];
                            animatorArr32[z13 ? 1 : 0] = ofFloat63;
                            animatorArr32[i15] = p4;
                            animatorSet18.playTogether(animatorArr32);
                        }
                        j = 150;
                        animatorSet18.setDuration(150L);
                        animatorSet18.setStartDelay(110L);
                        animatorSet18.addListener(new qx1(this, (byte) 12));
                        AnimatorSet animatorSet19 = this.l3;
                        Animator[] animatorArr33 = new Animator[i15];
                        animatorArr33[0] = animatorSet18;
                        animatorSet19.playTogether(animatorArr33);
                    }
                    animatorSet15.setDuration(j);
                    animatorSet15.setStartDelay(this.G1 ? 0L : 700L);
                    animatorSet17.setDuration(this.G1 ? 110L : valueAnimator != null ? 140L : 200L);
                    animatorSet17.setStartDelay((this.G1 || valueAnimator != null) ? 0L : 200L);
                    if (valueAnimator == null || (h02Var = this.c1) == null) {
                        i8 = 1;
                        c3 = 0;
                    } else {
                        h02Var.animate().cancel();
                        this.c1.setPivotX(0.0f);
                        this.c1.setPivotY(r4.getHeight() / 2.0f);
                        AnimatorSet animatorSet20 = new AnimatorSet();
                        i8 = 1;
                        c3 = 0;
                        ObjectAnimator ofFloat64 = ObjectAnimator.ofFloat(this.c1, (Property<h02, Float>) property2, 0.0f);
                        h02 h02Var7 = this.c1;
                        animatorSet20.playTogether(ofFloat64, ObjectAnimator.ofFloat(h02Var7, (Property<h02, Float>) property, h02Var7.getTranslationX() - nm.M(6.0f)), ObjectAnimator.ofFloat(this.c1, (Property<h02, Float>) property3, 0.94f), ObjectAnimator.ofFloat(this.c1, (Property<h02, Float>) property4, 0.94f));
                        animatorSet20.setDuration(140L);
                        animatorSet20.setInterpolator(h63.g);
                        this.l3.playTogether(animatorSet20);
                    }
                    this.K = 0.0f;
                    I2();
                    uy1 uy1Var4 = this.I0;
                    float[] fArr56 = new float[i8];
                    fArr56[c3] = 1.0f;
                    ObjectAnimator ofFloat65 = ObjectAnimator.ofFloat(uy1Var4, (Property<uy1, Float>) property2, fArr56);
                    ofFloat65.setStartDelay(this.G1 ? 110L : this.s == 1.0f ? 300L : 700L);
                    ofFloat65.setDuration(200L);
                    if (valueAnimator != null) {
                        ofFloat65.setStartDelay((long) Math.max(300.0f, this.X5 - 120.0f));
                        ofFloat65.setDuration(320L);
                        ofFloat65.setInterpolator(h63.g);
                        i9 = 1;
                        c4 = 0;
                        this.l3.playTogether(valueAnimator);
                        AnimatorSet x3 = x3();
                        if (x3 != null) {
                            this.l3.playTogether(x3);
                        }
                    } else {
                        i9 = 1;
                        c4 = 0;
                    }
                    AnimatorSet animatorSet21 = this.l3;
                    float[] fArr57 = new float[i9];
                    fArr57[c4] = this.b5;
                    ObjectAnimator duration5 = ObjectAnimator.ofFloat(this, "lockAnimatedTranslation", fArr57).setDuration(200L);
                    Animator[] animatorArr34 = new Animator[4];
                    animatorArr34[c4] = animatorSet15;
                    animatorArr34[i9] = animatorSet17;
                    animatorArr34[2] = ofFloat65;
                    animatorArr34[3] = duration5;
                    animatorSet21.playTogether(animatorArr34);
                    if (i == 5) {
                        this.F2.a();
                        float[] fArr58 = new float[i9];
                        fArr58[c4] = 1.0f;
                        ObjectAnimator duration6 = ObjectAnimator.ofFloat(this, "slideToCancelProgress", fArr58).setDuration(200L);
                        duration6.setInterpolator(h63.j);
                        AnimatorSet animatorSet22 = this.l3;
                        Animator[] animatorArr35 = new Animator[i9];
                        animatorArr35[c4] = duration6;
                        animatorSet22.playTogether(animatorArr35);
                    } else {
                        float[] fArr59 = new float[i9];
                        fArr59[c4] = 1.0f;
                        ObjectAnimator ofFloat66 = ObjectAnimator.ofFloat(this, "exitTransition", fArr59);
                        ofFloat66.setDuration(this.G1 ? 280L : 360L);
                        ofFloat66.setStartDelay(this.G1 ? 0L : 490L);
                        this.l3.playTogether(ofFloat66);
                    }
                    d02 d02Var7 = this.d2;
                    if (d02Var7 != null) {
                        if (this.G1) {
                            d02Var7.setScaleX(0.0f);
                            this.d2.setScaleY(0.0f);
                        } else if (valueAnimator == null) {
                            boolean o32 = o3();
                            d02 d02Var8 = this.d2;
                            if (o32) {
                                d02Var8.c();
                            } else {
                                d02Var8.b();
                            }
                        }
                    }
                } else {
                    ay1 ay1Var6 = this.f1;
                    if (ay1Var6 != null) {
                        ay1Var6.setVisibility(0);
                    }
                    AnimatorSet animatorSet23 = new AnimatorSet();
                    animatorSet23.playTogether(ObjectAnimator.ofFloat(this.U0, this.Q4, 1.0f), ObjectAnimator.ofFloat(this.U0, this.S4, this.E0 ? 0.5f : 1.0f), ObjectAnimator.ofFloat(this.d2, (Property<d02, Float>) property4, 0.0f), ObjectAnimator.ofFloat(this.d2, (Property<d02, Float>) property3, 0.0f), ObjectAnimator.ofFloat(this.d1, (Property<a, Float>) property2, 1.0f));
                    l lVar6 = this.G2;
                    if (lVar6 != null) {
                        animatorSet23.playTogether(ObjectAnimator.ofFloat(lVar6, (Property<l, Float>) property2, 0.0f));
                        this.G2.h();
                    }
                    ar0 ar0Var14 = this.p0;
                    if (ar0Var14 != null) {
                        f2 = 1.0f;
                        animatorSet23.playTogether(ObjectAnimator.ofFloat(ar0Var14, (Property<ar0, Float>) property4, 1.0f), ObjectAnimator.ofFloat(this.p0, (Property<ar0, Float>) property3, 1.0f), ObjectAnimator.ofFloat(this.p0, (Property<ar0, Float>) property2, 1.0f));
                    } else {
                        f2 = 1.0f;
                    }
                    ay1 ay1Var7 = this.f1;
                    if (ay1Var7 != null) {
                        ay1Var7.setScaleX(f2);
                        this.f1.setScaleY(f2);
                        animatorSet23.playTogether(ObjectAnimator.ofFloat(this.d1, (Property<a, Float>) property2, f2));
                        this.f1.j(this.g1 ? k02Var2 : k02Var, true);
                    }
                    if (this.h2 != null) {
                        ViewPropertyAnimator viewPropertyAnimator5 = this.i2;
                        if (viewPropertyAnimator5 != null) {
                            viewPropertyAnimator5.cancel();
                            this.i2 = null;
                        }
                        D1();
                        i11 = 1;
                        r143 = 0;
                        animatorSet23.playTogether(ObjectAnimator.ofFloat(this.h2, this.R4, (r3() || this.X6) ? 0.0f : 1.0f), ObjectAnimator.ofFloat(this.h2, this.T4, 0.0f));
                        animatorSet23.playTogether(A());
                        vx1 vx1Var11 = this.j2;
                        this.n2 = 1.0f;
                        animatorSet23.playTogether(ObjectAnimator.ofFloat(vx1Var11, (Property<vx1, Float>) property2, 1.0f), ObjectAnimator.ofFloat(this.j2, (Property<vx1, Float>) property3, 1.0f), ObjectAnimator.ofFloat(this.j2, (Property<vx1, Float>) property4, 1.0f));
                    } else {
                        r143 = 0;
                        i11 = 1;
                    }
                    ?? r3 = this.e9;
                    if (r3 != 0) {
                        r3.e(r143, r143, i11);
                    }
                    dy1 dy1Var5 = this.B2;
                    if (dy1Var5 != null) {
                        float[] fArr60 = new float[i11];
                        fArr60[r143] = this.X6 ? 0.0f : 1.0f;
                        ObjectAnimator ofFloat67 = ObjectAnimator.ofFloat(dy1Var5, (Property<dy1, Float>) property2, fArr60);
                        ValueAnimator p5 = p(0.0f);
                        Animator[] animatorArr36 = new Animator[2];
                        animatorArr36[r143] = ofFloat67;
                        animatorArr36[i11] = p5;
                        animatorSet23.playTogether(animatorArr36);
                    }
                    animatorSet23.setDuration(150L);
                    animatorSet23.setStartDelay(200L);
                    AnimatorSet animatorSet24 = new AnimatorSet();
                    h02 h02Var8 = this.c1;
                    float[] fArr61 = new float[i11];
                    fArr61[r143] = 0.0f;
                    ObjectAnimator ofFloat68 = ObjectAnimator.ofFloat(h02Var8, (Property<h02, Float>) property2, fArr61);
                    h02 h02Var9 = this.c1;
                    float[] fArr62 = new float[i11];
                    fArr62[r143] = nm.M(40.0f);
                    ObjectAnimator ofFloat69 = ObjectAnimator.ofFloat(h02Var9, (Property<h02, Float>) property, fArr62);
                    SlideTextView slideTextView10 = this.c2;
                    float[] fArr63 = new float[i11];
                    fArr63[r143] = 0.0f;
                    ObjectAnimator ofFloat70 = ObjectAnimator.ofFloat(slideTextView10, (Property<SlideTextView, Float>) property2, fArr63);
                    SlideTextView slideTextView11 = this.c2;
                    float[] fArr64 = new float[i11];
                    fArr64[r143] = nm.M(40.0f);
                    ObjectAnimator ofFloat71 = ObjectAnimator.ofFloat(slideTextView11, (Property<SlideTextView, Float>) property, fArr64);
                    Animator[] animatorArr37 = new Animator[4];
                    animatorArr37[r143] = ofFloat68;
                    animatorArr37[i11] = ofFloat69;
                    animatorArr37[2] = ofFloat70;
                    animatorArr37[3] = ofFloat71;
                    animatorSet24.playTogether(animatorArr37);
                    animatorSet24.setDuration(150L);
                    float[] fArr65 = new float[i11];
                    fArr65[r143] = 1.0f;
                    ObjectAnimator ofFloat72 = ObjectAnimator.ofFloat(this, "exitTransition", fArr65);
                    ofFloat72.setDuration(this.k0 ? 220L : 360L);
                    this.K = 0.0f;
                    I2();
                    uy1 uy1Var5 = this.I0;
                    float[] fArr66 = new float[i11];
                    fArr66[r143] = 1.0f;
                    ObjectAnimator ofFloat73 = ObjectAnimator.ofFloat(uy1Var5, (Property<uy1, Float>) property2, fArr66);
                    ofFloat73.setStartDelay(this.s == 1.0f ? 150L : 450L);
                    ofFloat73.setDuration(200L);
                    this.l3.playTogether(animatorSet23, animatorSet24, ofFloat73, ofFloat72);
                }
            }
            this.l3.addListener(new j(this, i));
            this.l3.start();
            h02 h02Var10 = this.c1;
            if (h02Var10 != null) {
                h02Var10.c();
            }
        }
        this.R3.a();
        O2(true);
        this.u7 = i;
        u0();
        if (this.o1) {
            G2(this.t7);
        }
    }

    public final void L() {
        yv1 yv1Var = this.H3;
        if (yv1Var == null) {
            return;
        }
        J2(yv1Var.e, yv1Var.z8);
    }

    public final boolean L0(float[] fArr) {
        cy1 cy1Var = this.N0;
        if (cy1Var != null && cy1Var.s0) {
            int[] iArr = new int[2];
            cy1Var.getLocationInWindow(iArr);
            iArr[0] = iArr[0] - Math.round(cy1Var.getTranslationX());
            iArr[1] = iArr[1] - Math.round(cy1Var.getTranslationY());
            View rootView = cy1Var.getRootView();
            if (rootView == null || rootView.getWidth() <= 0 || ((iArr[0] + cy1Var.n0) - cy1Var.p0 <= rootView.getWidth() && iArr[0] + cy1Var.n0 + cy1Var.p0 >= 0.0f)) {
                fArr[0] = iArr[0] + cy1Var.n0;
                fArr[1] = iArr[1] + cy1Var.o0;
                fArr[2] = cy1Var.p0;
                fArr[3] = r4 + cy1Var.q0;
                fArr[4] = r0 + cy1Var.r0;
                return true;
            }
        }
        return false;
    }

    /*  JADX ERROR: JadxRuntimeException in pass: IfRegionVisitor
        jadx.core.utils.exceptions.JadxRuntimeException: Can't remove SSA var: r11v18 org.telegram.ui.Components.ChatActivityEnterView, still in use, count: 2, list:
          (r11v18 org.telegram.ui.Components.ChatActivityEnterView) from 0x00ee: INVOKE 
          (r11v18 org.telegram.ui.Components.ChatActivityEnterView)
          (wrap:zw1:0x00ea: CONSTRUCTOR 
          (r39v0 'this' org.telegram.ui.Components.ChatActivityEnterView A[IMMUTABLE_TYPE, THIS])
          (r40v0 boolean)
          (r41v0 int)
          (r42v0 int)
          (r43v0 long)
         A[MD:(org.telegram.ui.Components.ChatActivityEnterView, boolean, int, int, long):void (m), WRAPPED] (LINE:235) call: zw1.<init>(org.telegram.ui.Components.ChatActivityEnterView, boolean, int, int, long):void type: CONSTRUCTOR)
         VIRTUAL call: org.telegram.ui.Components.ChatActivityEnterView.m2(java.lang.Runnable):boolean A[MD:(java.lang.Runnable):boolean (m), WRAPPED] (LINE:239)
          (r11v18 org.telegram.ui.Components.ChatActivityEnterView) from 0x00f7: PHI (r11v1 org.telegram.ui.Components.ChatActivityEnterView) = (r11v0 org.telegram.ui.Components.ChatActivityEnterView), (r11v18 org.telegram.ui.Components.ChatActivityEnterView) binds: [B:395:0x00f6, B:60:0x00f2] A[DONT_GENERATE, DONT_INLINE]
        	at jadx.core.utils.InsnRemover.removeSsaVar(InsnRemover.java:162)
        	at jadx.core.utils.InsnRemover.unbindResult(InsnRemover.java:127)
        	at jadx.core.dex.visitors.regions.TernaryMod.makeTernaryInsn(TernaryMod.java:114)
        	at jadx.core.dex.visitors.regions.TernaryMod.processRegion(TernaryMod.java:62)
        	at jadx.core.dex.visitors.regions.TernaryMod.enterRegion(TernaryMod.java:45)
        	at jadx.core.dex.visitors.regions.DepthRegionTraversal.traverseInternal(DepthRegionTraversal.java:67)
        	at jadx.core.dex.visitors.regions.DepthRegionTraversal.lambda$traverseInternal$0(DepthRegionTraversal.java:68)
        	at java.base/java.util.ArrayList.forEach(ArrayList.java:1604)
        	at jadx.core.dex.visitors.regions.DepthRegionTraversal.traverseInternal(DepthRegionTraversal.java:68)
        	at jadx.core.dex.visitors.regions.DepthRegionTraversal.lambda$traverseInternal$0(DepthRegionTraversal.java:68)
        	at java.base/java.util.ArrayList.forEach(ArrayList.java:1604)
        	at java.base/java.util.Collections$UnmodifiableCollection.forEach(Collections.java:1118)
        	at jadx.core.dex.visitors.regions.DepthRegionTraversal.traverseInternal(DepthRegionTraversal.java:68)
        	at jadx.core.dex.visitors.regions.DepthRegionTraversal.lambda$traverseInternal$0(DepthRegionTraversal.java:68)
        	at java.base/java.util.ArrayList.forEach(ArrayList.java:1604)
        	at jadx.core.dex.visitors.regions.DepthRegionTraversal.traverseInternal(DepthRegionTraversal.java:68)
        	at jadx.core.dex.visitors.regions.DepthRegionTraversal.lambda$traverseInternal$0(DepthRegionTraversal.java:68)
        	at java.base/java.util.ArrayList.forEach(ArrayList.java:1604)
        	at java.base/java.util.Collections$UnmodifiableCollection.forEach(Collections.java:1118)
        	at jadx.core.dex.visitors.regions.DepthRegionTraversal.traverseInternal(DepthRegionTraversal.java:68)
        	at jadx.core.dex.visitors.regions.DepthRegionTraversal.lambda$traverseInternal$0(DepthRegionTraversal.java:68)
        	at java.base/java.util.ArrayList.forEach(ArrayList.java:1604)
        	at jadx.core.dex.visitors.regions.DepthRegionTraversal.traverseInternal(DepthRegionTraversal.java:68)
        	at jadx.core.dex.visitors.regions.DepthRegionTraversal.traverse(DepthRegionTraversal.java:19)
        	at jadx.core.dex.visitors.regions.TernaryMod.process(TernaryMod.java:35)
        	at jadx.core.dex.visitors.regions.IfRegionVisitor.process(IfRegionVisitor.java:34)
        	at jadx.core.dex.visitors.regions.IfRegionVisitor.visit(IfRegionVisitor.java:30)
        */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:127:0x023f A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:148:0x029f  */
    /* JADX WARN: Removed duplicated region for block: B:151:0x02a7  */
    /* JADX WARN: Removed duplicated region for block: B:154:0x02c9  */
    /* JADX WARN: Removed duplicated region for block: B:163:0x02f9  */
    /* JADX WARN: Removed duplicated region for block: B:166:0x0328  */
    /* JADX WARN: Removed duplicated region for block: B:173:0x0351  */
    /* JADX WARN: Removed duplicated region for block: B:175:0x02fe  */
    /* JADX WARN: Removed duplicated region for block: B:176:0x02f5  */
    /* JADX WARN: Removed duplicated region for block: B:177:0x02ab  */
    /* JADX WARN: Removed duplicated region for block: B:178:0x02a2  */
    /* JADX WARN: Type inference failed for: r13v1 */
    /* JADX WARN: Type inference failed for: r13v16 */
    /* JADX WARN: Type inference failed for: r13v23 */
    /* JADX WARN: Type inference failed for: r3v10, types: [j2d, xa7] */
    /* JADX WARN: Type inference failed for: r3v16 */
    /* JADX WARN: Type inference failed for: r3v41 */
    /* JADX WARN: Type inference failed for: r3v42 */
    /* JADX WARN: Type inference failed for: r3v9 */
    /* JADX WARN: Type inference failed for: r5v12 */
    /* JADX WARN: Type inference failed for: r5v2 */
    /* JADX WARN: Type inference failed for: r5v3, types: [boolean, int] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public boolean L1(final boolean r40, final int r41, final int r42, long r43, boolean r45) {
        /*
            Method dump skipped, instructions count: 1878
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: org.telegram.ui.Components.ChatActivityEnterView.L1(boolean, int, int, long, boolean):boolean");
    }

    public final void L2() {
        int M0 = M0(aje.Uf);
        int M02 = M0(aje.De);
        int M03 = M0(aje.Pf);
        sa9 sa9Var = this.k1;
        if (sa9Var != null) {
            sa9Var.h(M0, "Cup Red");
            this.k1.h(M0, "Box Red");
            this.k1.h(M03, "Cup Grey");
            this.k1.h(M03, "Box Grey");
            this.k1.h(M03, "Box_Grey 2");
            this.k1.h(M03, "Line 1");
            this.k1.h(M03, "Line 2");
            this.k1.h(M03, "Line 3");
            this.k1.h(M02, "Line 1 Dup");
            this.k1.h(M02, "Line 2 Dup");
            this.k1.h(M02, "Line 3 Dup");
        }
    }

    public final void M() {
        wie wieVar;
        BlendMode blendMode;
        int i = Build.VERSION.SDK_INT;
        ArrayList arrayList = this.K8;
        ImageView imageView = this.A2;
        vx1 vx1Var = this.j2;
        ux1 ux1Var = this.U0;
        boolean z = false;
        if (i < 29 || ((wieVar = this.N4) == null ? !aje.I.o() : !wieVar.a())) {
            if (this.J8) {
                this.J8 = false;
                Z1(ux1Var, false, null);
                Z1(vx1Var, false, null);
                Z1(this.p2, false, null);
                Z1(imageView, false, null);
                int size = arrayList.size();
                int i2 = 0;
                while (i2 < size) {
                    Object obj = arrayList.get(i2);
                    i2++;
                    Z1((View) obj, false, null);
                }
                Z1(this.I0, false, null);
                return;
            }
            return;
        }
        if (this.H8 == null) {
            this.H8 = new Paint();
        }
        Paint paint = this.I8;
        if (paint == null) {
            paint = new Paint();
            this.I8 = paint;
        }
        Paint[] paintArr = {this.H8, paint};
        for (int i3 = 0; i3 < 2; i3++) {
            Paint paint2 = paintArr[i3];
            blendMode = BlendMode.PLUS;
            paint2.setBlendMode(blendMode);
            paint2.setColorFilter(new PorterDuffColorFilter(-1, PorterDuff.Mode.SRC_IN));
        }
        this.H8.setAlpha(yv7.I2);
        this.H8.setColorFilter(new PorterDuffColorFilter(ro2.f(0.2f, -1, M0(aje.Je) | (-16777216)), PorterDuff.Mode.SRC_IN));
        this.I8.setAlpha(yv7.T1);
        this.J8 = true;
        Z1(ux1Var, true, this.H8);
        Z1(vx1Var, true, this.H8);
        boolean h1 = aje.h1(wieVar);
        Z1(this.p2, h1, this.H8);
        Z1(imageView, h1, this.H8);
        int size2 = arrayList.size();
        int i4 = 0;
        while (i4 < size2) {
            Object obj2 = arrayList.get(i4);
            i4++;
            Z1((View) obj2, h1, this.H8);
        }
        uy1 uy1Var = this.I0;
        if (uy1Var != null && uy1Var.length() == 0) {
            z = true;
        }
        Z1(uy1Var, z, this.I8);
    }

    public final int M0(int i) {
        if (i == aje.Of) {
            i = aje.Je;
        }
        wie wieVar = this.N4;
        return wieVar != null ? wieVar.h(i) : aje.v0(null, i, false);
    }

    public final void M1(boolean z, boolean z2, boolean z3) {
        if ((this.B3 != z || this.C3 != z2) && this.Y0 != null) {
            if (this.a1 && !z3) {
                this.y4 = true;
                Q0(false);
            } else if (z3) {
                v1();
            }
        }
        this.A3 = true;
        this.B3 = z;
        this.C3 = z2;
        oz1 oz1Var = this.Y0;
        if (oz1Var != null) {
            oz1Var.H(true, z, z2, true);
        }
        U1(false, !this.b3);
    }

    public final void M2() {
        xr9 xr9Var = this.u2;
        if (xr9Var != null) {
            boolean z = this.v2;
            boolean z2 = this.w2 != null && this.R2 == null;
            this.v2 = z2;
            cy1 cy1Var = this.N0;
            ImageView imageView = this.V0;
            ux1 ux1Var = this.U0;
            if (z2) {
                xr9Var.setResourcesProvider(this.N4);
                this.u2.set(this.w2);
                this.u2.setVisibility(0);
                uy1 uy1Var = this.I0;
                if (uy1Var != null) {
                    uy1Var.setVisibility(8);
                }
                ux1Var.setVisibility(8);
                imageView.setVisibility(0);
                cy1Var.setLocked(!b6f.h(this.U).p());
            } else {
                xr9Var.setVisibility(8);
                uy1 uy1Var2 = this.I0;
                if (uy1Var2 != null) {
                    uy1Var2.setVisibility(0);
                }
                ux1Var.setVisibility(0);
                imageView.setVisibility(8);
                cy1Var.setLocked(false);
            }
            D2();
            if (z != this.v2) {
                Q(true);
            }
        }
    }

    public final void N(boolean z) {
        xa7 xa7Var;
        boolean z2 = this.I3 < 0 && this.O4 && this.R2 == null && (u74.g(this.U).e(getEditText() != null ? getEditText().toString() : null, this.V8) > 0 || ((xa7Var = this.L3) != null && xa7.p3(xa7Var.k)));
        fo0 fo0Var = this.i9;
        boolean z3 = fo0Var.f != z2;
        fo0Var.a(z2, z);
        cy1 cy1Var = this.N0;
        if (cy1Var != null) {
            cy1Var.y = z2;
            cy1Var.invalidate();
        }
        if (z3) {
            Q(z);
        }
    }

    public final boolean N0() {
        return this.p9 == 3;
    }

    public final void N1() {
        ym5 ym5Var = this.P;
        if (ym5Var == null) {
            return;
        }
        ym5Var.v(nz3.p(nm.X2(ki6.a0(null, null, 2131743211, n6f.k(this.H3.i(), true))), this.P.getTextPaint().getFontMetricsInt(), 20, new lw1(this, (byte) 11)));
        ym5 ym5Var2 = this.P;
        ym5Var2.h = ym5.a(ym5Var2.getText(), this.P.getTextPaint());
    }

    public final void N2(boolean z) {
        boolean z2;
        TLRPC.TL_chatAdminRights tL_chatAdminRights;
        boolean y = fj3.y(this.I3);
        ImageView imageView = this.A2;
        if (y) {
            tub O0 = gj7.w1(this.V.a).O0(Long.valueOf(-this.I3));
            this.Y2 = gj7.w1(this.U).c4.getBoolean("silent_" + this.I3, false);
            z2 = pe2.T(O0) && (O0.creator || ((tL_chatAdminRights = O0.admin_rights) != null && tL_chatAdminRights.post_messages)) && !O0.megagroup;
            this.Z2 = z2;
            if (imageView != null) {
                z53 z53Var = this.i0;
                if (z53Var == null) {
                    z53Var = new z53(getContext(), R.drawable.input_notify_on);
                    this.i0 = z53Var;
                }
                z53Var.a(this.Y2, false);
                imageView.setImageDrawable(this.i0);
            } else {
                z2 = false;
            }
            oje ojeVar = this.h2;
            if (ojeVar != null) {
                G2(ojeVar.getVisibility() == 0 ? 1 : 0);
            }
        } else {
            z2 = false;
        }
        boolean z3 = (this.R3 == null || e() || !this.R3.M()) ? false : true;
        boolean z4 = (!z3 || this.D2 || this.x3) ? false : true;
        if (z4) {
            j0();
        }
        dy1 dy1Var = this.B2;
        if (dy1Var != null) {
            if ((dy1Var.getTag() != null && z4) || (this.B2.getTag() == null && !z4)) {
                if (imageView != null) {
                    int i = (z3 || !z2 || this.B2.getVisibility() == 0) ? 8 : 0;
                    if (i != imageView.getVisibility()) {
                        imageView.setVisibility(i);
                        return;
                    }
                    return;
                }
                return;
            }
            this.B2.setTag(z4 ? 1 : null);
        } else if (imageView != null) {
            int i2 = (z3 || !z2) ? 8 : 0;
            if (i2 != imageView.getVisibility()) {
                imageView.setVisibility(i2);
            }
        }
        AnimatorSet animatorSet = this.E2;
        if (animatorSet != null) {
            animatorSet.cancel();
            this.E2 = null;
        }
        if (z && !z2) {
            dy1 dy1Var2 = this.B2;
            if (dy1Var2 != null) {
                if (z4) {
                    dy1Var2.setVisibility(0);
                }
                this.B2.setPivotX(nm.M(24.0f));
                AnimatorSet animatorSet2 = new AnimatorSet();
                this.E2 = animatorSet2;
                animatorSet2.playTogether(ObjectAnimator.ofFloat(this.B2, (Property<dy1, Float>) View.ALPHA, z4 ? 1.0f : 0.0f), ObjectAnimator.ofFloat(this.B2, (Property<dy1, Float>) View.SCALE_X, z4 ? 1.0f : 0.1f), ObjectAnimator.ofFloat(this.B2, (Property<dy1, Float>) View.SCALE_Y, z4 ? 1.0f : 0.1f));
                this.E2.setDuration(180L);
                this.E2.addListener(new px1(this, z4, (byte) 4));
                this.E2.start();
                return;
            }
            return;
        }
        dy1 dy1Var3 = this.B2;
        if (dy1Var3 == null) {
            if (imageView != null) {
                imageView.setVisibility(z2 ? 0 : 8);
                return;
            }
            return;
        }
        dy1Var3.setVisibility(z4 ? 0 : 8);
        this.B2.setAlpha(z4 ? 1.0f : 0.0f);
        this.B2.setScaleX(z4 ? 1.0f : 0.1f);
        this.B2.setScaleY(z4 ? 1.0f : 0.1f);
        if (imageView != null) {
            imageView.setVisibility((!z2 || this.B2.getVisibility() == 0) ? 8 : 0);
        }
        this.B2.setTranslationX(0.0f);
    }

    public final boolean O0() {
        uy1 uy1Var = this.I0;
        return uy1Var != null && uy1Var.length() > 0;
    }

    public final void O1(xo6 xo6Var, boolean z) {
        this.V8 = xo6Var;
        if (xo6Var.m() == 1 && ((oqb) xo6Var.n(0)).user_id == this.I3) {
            oqb oqbVar = (oqb) xo6Var.n(0);
            jrb jrbVar = oqbVar.menu_button;
            if (jrbVar instanceof krb) {
                krb krbVar = (krb) jrbVar;
                this.m0 = krbVar.text;
                this.n0 = krbVar.url;
                this.p9 = 3;
            } else if (oqbVar.commands.isEmpty()) {
                this.p9 = 1;
            } else {
                this.p9 = 2;
            }
        } else {
            this.p9 = 1;
        }
        zq0 zq0Var = this.r0;
        if (zq0Var != null) {
            zq0Var.E(xo6Var);
        }
        A2(z);
        N(z);
    }

    public void O2(boolean z) {
        P2(false, z);
    }

    public final void P() {
        boolean z;
        boolean z2;
        TLRPC.TL_chatAdminRights tL_chatAdminRights;
        if (this.W2) {
            return;
        }
        if (this.h2 == null) {
            this.W2 = false;
            d2(false, false);
            return;
        }
        boolean z3 = true;
        this.W2 = true;
        this.B0 = true;
        this.C0 = true;
        if (fj3.y(this.I3)) {
            tub O0 = gj7.w1(this.V.a).O0(Long.valueOf(-this.I3));
            z = pe2.T(O0) && !O0.megagroup;
            if (z && !O0.creator && ((tL_chatAdminRights = O0.admin_rights) == null || !tL_chatAdminRights.post_messages)) {
                this.W2 = false;
            }
            this.B0 = pe2.s(O0);
            this.C0 = pe2.v(O0);
        } else {
            z = false;
        }
        if (!fna.t0) {
            this.W2 = false;
        }
        if (this.W2) {
            if (fna.L0) {
                CameraController.getInstance().initCamera(null);
            }
            z2 = gj7.g1().getBoolean(z ? "currentModeVideoChannel" : "currentModeVideo", z);
        } else {
            z2 = false;
        }
        if (!this.B0 && z2) {
            z2 = false;
        }
        if (this.C0 || z2) {
            z3 = z2;
        } else if (!this.W2) {
            z3 = false;
        }
        d2(z3, false);
    }

    public final void P0() {
        ym5 ym5Var = this.R;
        if (ym5Var != null) {
            ym5Var.f(true);
        }
        ym5 ym5Var2 = this.P;
        if (ym5Var2 != null) {
            ym5Var2.f(true);
        }
    }

    public final void P1(int i, boolean z, boolean z2) {
        this.g3 = i;
        if (this.h3 == z) {
            return;
        }
        this.h3 = z;
        A2(z2);
    }

    public final void P2(boolean z, boolean z2) {
        tub tubVar;
        cic cicVar;
        float f;
        float f2;
        float f3;
        uy1 uy1Var;
        fga fgaVar;
        fga fgaVar2;
        AnimatorSet animatorSet;
        sx1 sx1Var;
        if (this.R3 != null) {
            e0();
            if (this.o9) {
                cicVar = this.R3.g();
                tubVar = null;
            } else {
                tub O0 = gj7.w1(this.U).O0(Long.valueOf(-this.I3));
                vub P0 = gj7.w1(this.U).P0(-this.I3);
                cic cicVar2 = P0 != null ? P0.default_send_as : null;
                tubVar = O0;
                cicVar = cicVar2;
            }
            if (cicVar == null && this.R3.q() != null && !this.R3.q().peers.isEmpty()) {
                cicVar = this.R3.q().peers.get(0).peer;
            }
            yv1 yv1Var = this.H3;
            boolean z3 = (z || cicVar == null || (this.R3.q() != null && this.R3.q().peers.size() <= 1) || Y0() || c1() || (((animatorSet = this.l3) != null && animatorSet.isRunning() && !this.b6) || (((sx1Var = this.i1) != null && sx1Var.getVisibility() == 0) || ((!this.o9 && ((pe2.V(tubVar) && !pe2.k(tubVar)) || pe2.p0(tubVar))) || (yv1Var != null && yv1Var.k4 == 9))))) ? false : true;
            if (z3) {
                k0();
            }
            if (cicVar != null) {
                long j = cicVar.channel_id;
                int i = this.U;
                if (j != 0) {
                    tub O02 = gj7.w1(i).O0(Long.valueOf(cicVar.channel_id));
                    if (O02 != null && (fgaVar2 = this.t0) != null) {
                        fgaVar2.setAvatar(O02);
                        this.t0.setContentDescription(ki6.a0(null, null, 2131754771, O02.title));
                    }
                } else {
                    qzc b2 = gj7.w1(i).b2(Long.valueOf(cicVar.user_id));
                    if (b2 != null && (fgaVar = this.t0) != null) {
                        fgaVar.setAvatar(b2);
                        this.t0.setContentDescription(ki6.a0(null, null, 2131754771, hx2.m(0, b2.first_name, b2.last_name)));
                    }
                }
            }
            fga fgaVar3 = this.t0;
            boolean z4 = fgaVar3 != null && fgaVar3.getVisibility() == 0;
            int M = nm.M(2.0f);
            float f4 = 1.0f;
            if (z3) {
                f = 0.0f;
            } else {
                f = 1.0f;
                f4 = 0.0f;
            }
            fga fgaVar4 = this.t0;
            if (fgaVar4 != null) {
                ViewGroup.MarginLayoutParams marginLayoutParams = (ViewGroup.MarginLayoutParams) fgaVar4.getLayoutParams();
                fga fgaVar5 = this.t0;
                if (z3) {
                    f3 = ((-fgaVar5.getLayoutParams().width) - marginLayoutParams.leftMargin) - M;
                    f2 = 0.0f;
                } else {
                    f2 = ((-fgaVar5.getLayoutParams().width) - marginLayoutParams.leftMargin) - M;
                    f3 = 0.0f;
                }
            } else {
                f2 = 0.0f;
                f3 = 0.0f;
            }
            if (z4 != z3) {
                fga fgaVar6 = this.t0;
                ValueAnimator valueAnimator = fgaVar6 == null ? null : (ValueAnimator) fgaVar6.getTag();
                if (valueAnimator != null) {
                    valueAnimator.cancel();
                    this.t0.setTag(null);
                }
                ux1 ux1Var = this.U0;
                if (!z3 && this.t0 != null && m0() && this.x3 && (uy1Var = this.I0) != null && z2) {
                    float translationX = this.I0.getTranslationX() + uy1Var.getLeft();
                    float translationX2 = ux1Var.getTranslationX() + ux1Var.getLeft();
                    this.t0.setVisibility(8);
                    this.t0.setTranslationX(0.0f);
                    this.t0.setAlpha(0.0f);
                    uy1 uy1Var2 = this.I0;
                    uy1Var2.getViewTreeObserver().addOnPreDrawListener(new jz1(this, uy1Var2, translationX, translationX2));
                    return;
                }
                if ((this.o9 || (yv1Var != null && yv1Var.k7() == 0 && yv1Var.l6)) && z2) {
                    ValueAnimator duration = ValueAnimator.ofFloat(0.0f, 1.0f).setDuration(150L);
                    fga fgaVar7 = this.t0;
                    if (fgaVar7 != null) {
                        fgaVar7.setTranslationX(f3);
                    }
                    this.K = f3;
                    I2();
                    float f5 = f2;
                    float f6 = f4;
                    float f7 = f3;
                    duration.addUpdateListener(new qw1(this, f7, f5, f, f6, (byte) 1));
                    duration.addListener(new kz1(this, z3, f, f7, f6, f5));
                    duration.start();
                    fga fgaVar8 = this.t0;
                    if (fgaVar8 != null) {
                        fgaVar8.setTag(duration);
                        return;
                    }
                    return;
                }
                float f8 = f4;
                boolean z5 = z3;
                float f9 = f2;
                if (z5) {
                    k0();
                }
                fga fgaVar9 = this.t0;
                if (fgaVar9 != null) {
                    fgaVar9.setVisibility(z5 ? 0 : 8);
                    this.t0.setTranslationX(f9);
                }
                float f10 = z5 ? f9 : 0.0f;
                ux1Var.setTranslationX(f10);
                this.K = f10;
                I2();
                fga fgaVar10 = this.t0;
                if (fgaVar10 != null) {
                    fgaVar10.setAlpha(f8);
                    this.t0.setTag(null);
                }
            }
        }
    }

    /* JADX WARN: Code restructure failed: missing block: B:300:0x080e, code lost:
    
        if (r27.o1 == false) goto L288;
     */
    /* JADX WARN: Code restructure failed: missing block: B:301:0x081b, code lost:
    
        r10 = 0.5f;
     */
    /* JADX WARN: Code restructure failed: missing block: B:321:0x0819, code lost:
    
        if (r27.o1 == false) goto L288;
     */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:112:0x0efa  */
    /* JADX WARN: Removed duplicated region for block: B:130:? A[ADDED_TO_REGION, RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:305:0x0850  */
    /* JADX WARN: Removed duplicated region for block: B:307:0x0878  */
    /* JADX WARN: Removed duplicated region for block: B:496:0x0d45  */
    /* JADX WARN: Removed duplicated region for block: B:498:0x0d6e  */
    /* JADX WARN: Type inference failed for: r15v2 */
    /* JADX WARN: Type inference failed for: r15v23 */
    /* JADX WARN: Type inference failed for: r15v24, types: [boolean] */
    /* JADX WARN: Type inference failed for: r15v25 */
    /* JADX WARN: Type inference failed for: r15v3, types: [boolean, int] */
    /* JADX WARN: Type inference failed for: r15v4 */
    /* JADX WARN: Type inference failed for: r3v158 */
    /* JADX WARN: Type inference failed for: r3v159, types: [android.animation.AnimatorSet, android.view.ViewPropertyAnimator] */
    /* JADX WARN: Type inference failed for: r3v194 */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void Q(boolean z) {
        cy1 cy1Var;
        String str;
        a aVar;
        ImageView imageView;
        int i;
        boolean z2;
        AnimatorSet animatorSet;
        ?? r15;
        ImageView imageView2;
        boolean z3;
        vx1 vx1Var;
        vx1 vx1Var2;
        AnimatorSet animatorSet2;
        int i2;
        float f;
        vx1 vx1Var3;
        AnimatorSet animatorSet3;
        ImageView imageView3;
        int i3;
        boolean z4;
        ?? r3;
        ?? r152;
        if (this.R2 != null || this.x3 || B1()) {
            return;
        }
        boolean z5 = this.b3 ? false : z;
        Q2();
        uy1 uy1Var = this.I0;
        CharSequence q1 = uy1Var == null ? "" : nm.q1(uy1Var.getTextToUse());
        int i4 = this.K0;
        cy1 cy1Var2 = this.N0;
        rx1 rx1Var = this.R4;
        a aVar2 = this.d1;
        Property property = View.SCALE_X;
        Property property2 = View.SCALE_Y;
        Property property3 = View.ALPHA;
        oje ojeVar = this.h2;
        ay1 ay1Var = this.f1;
        f02 f02Var = this.J0;
        vx1 vx1Var4 = this.j2;
        ImageView imageView4 = this.T0;
        boolean z6 = z5;
        if (i4 <= 0 || i4 == Integer.MAX_VALUE || f1()) {
            int length = q1.length();
            fo0 fo0Var = this.h9;
            if (length > 0 || this.z3 || this.v2 || this.T3 != null || this.W3 != null || ((this.K0 == Integer.MAX_VALUE && !f1()) || ((this.o9 && getStarsPrice() > 0) || fo0Var.f))) {
                uy1 uy1Var2 = this.I0;
                String caption = uy1Var2 == null ? null : uy1Var2.getCaption();
                boolean z7 = caption != null && (getSendButtonInternal().getVisibility() == 0 || ((vx1Var2 = this.W0) != null && vx1Var2.getVisibility() == 0));
                boolean z8 = caption == null && (imageView4.getVisibility() == 0 || ((vx1Var = this.W0) != null && vx1Var.getVisibility() == 0));
                int M0 = (this.K0 != Integer.MAX_VALUE || f1()) ? M0(aje.Je) : M0(aje.Fl);
                boolean X0 = X0();
                cy1Var = cy1Var2;
                if (M0 != this.O0) {
                    this.O0 = M0;
                    Drawable background = cy1Var.getBackground();
                    int i5 = M0;
                    int red = Color.red(i5);
                    aVar = aVar2;
                    int green = Color.green(i5);
                    str = caption;
                    int blue = Color.blue(i5);
                    imageView = imageView4;
                    aje.G1(background, Color.argb(24, red, green, blue), true);
                } else {
                    str = caption;
                    aVar = aVar2;
                    imageView = imageView4;
                }
                if (aVar.getVisibility() != 0 && f02Var.getVisibility() != 0 && !z7 && !z8 && !fo0Var.f) {
                    z02 z02Var = this.e9;
                    if (z02Var != null) {
                        z02Var.e(0, X0 && !r3(), true);
                        if (vx1Var4 != null) {
                            ViewPropertyAnimator viewPropertyAnimator = this.i2;
                            if (viewPropertyAnimator != null) {
                                viewPropertyAnimator.cancel();
                                this.i2 = null;
                            }
                            ViewPropertyAnimator animate = vx1Var4.animate();
                            float f2 = z(X0) ? 0.0f : 1.0f;
                            this.n2 = f2;
                            ViewPropertyAnimator duration = animate.alpha(f2).scaleX(z(X0) ? 0.5f : 1.0f).scaleY(z(X0) ? 0.5f : 1.0f).setInterpolator(h63.h).setDuration(320L);
                            this.i2 = duration;
                            duration.start();
                        }
                    }
                } else {
                    if (!z6) {
                        ImageView imageView5 = imageView;
                        String str2 = str;
                        ay1Var.setScaleX(0.1f);
                        ay1Var.setScaleY(0.1f);
                        ay1Var.setAlpha(0.0f);
                        aVar.setVisibility(8);
                        if (f02Var.getVisibility() == 0) {
                            f02Var.setScaleX(0.1f);
                            f02Var.setScaleY(0.1f);
                            f02Var.setAlpha(0.0f);
                            setSlowModeButtonVisible(false);
                        }
                        if (str2 != null) {
                            getSendButtonInternal().setScaleX(0.1f);
                            getSendButtonInternal().setScaleY(0.1f);
                            getSendButtonInternal().setAlpha(0.0f);
                            getSendButtonInternal().setVisibility(8);
                            imageView5.setScaleX(1.0f);
                            imageView5.setScaleY(1.0f);
                            imageView5.setAlpha(1.0f);
                            imageView5.setVisibility(0);
                        } else {
                            imageView5.setScaleX(0.1f);
                            imageView5.setScaleY(0.1f);
                            imageView5.setAlpha(0.0f);
                            getSendButtonInternal().setVisibility(0);
                            getSendButtonInternal().setScaleX(1.0f);
                            getSendButtonInternal().setScaleY(1.0f);
                            getSendButtonInternal().setAlpha(1.0f);
                            imageView5.setVisibility(8);
                        }
                        vx1 vx1Var5 = this.W0;
                        if (vx1Var5 == null || vx1Var5.getVisibility() != 0) {
                            i = 8;
                        } else {
                            this.W0.setScaleX(0.1f);
                            this.W0.setScaleY(0.1f);
                            this.W0.setAlpha(0.0f);
                            i = 8;
                            this.W0.setVisibility(8);
                        }
                        if (ojeVar != null) {
                            ojeVar.setVisibility(i);
                            if (this.R3 != null && getVisibility() == 0) {
                                this.R3.G();
                            }
                            G2(0);
                            z02 z02Var2 = this.e9;
                            if (z02Var2 != null) {
                                z02Var2.e(0, X0 && !r3(), true);
                                if (vx1Var4 != null) {
                                    float f3 = z(X0) ? 0.0f : 1.0f;
                                    this.n2 = f3;
                                    vx1Var4.setAlpha(f3);
                                    vx1Var4.setScaleX(z(X0) ? 0.5f : 1.0f);
                                    vx1Var4.setScaleY(z(X0) ? 0.5f : 1.0f);
                                }
                            } else if (vx1Var4 != null) {
                                this.n2 = 0.0f;
                                vx1Var4.setAlpha(0.0f);
                                vx1Var4.setScaleX(0.5f);
                                vx1Var4.setScaleY(0.5f);
                            }
                        }
                        z2 = true;
                        this.D2 = true;
                        if (this.B2 != null) {
                            yz1 yz1Var = this.R3;
                            if (yz1Var != null && yz1Var.M()) {
                                this.B2.setVisibility(8);
                                this.B2.setTag(null);
                            }
                            this.B2.setAlpha(0.0f);
                            this.B2.setScaleX(0.0f);
                            this.B2.setScaleY(1.0f);
                            this.B2.setTranslationX(0.0f);
                        }
                        z3 = z2;
                        if (!this.n6 || (imageView3 = this.o2) == null) {
                            return;
                        }
                        if (z6) {
                            imageView3.animate().translationX(z3 ? -h50.d(64.0f, cy1Var.l(), 0) : nm.M(42.0f)).setDuration(320L).setInterpolator(h63.h).start();
                            return;
                        } else {
                            imageView3.setTranslationX(z3 ? -h50.d(64.0f, cy1Var.l(), 0) : nm.M(42.0f));
                            return;
                        }
                    }
                    byte b = this.n3;
                    if (b == 1 && str == null) {
                        return;
                    }
                    byte b2 = 3;
                    if (b == 3 && str != null) {
                        return;
                    }
                    AnimatorSet animatorSet4 = this.j3;
                    if (animatorSet4 != null) {
                        animatorSet4.cancel();
                        animatorSet = null;
                        this.j3 = null;
                    } else {
                        animatorSet = null;
                    }
                    AnimatorSet animatorSet5 = this.k3;
                    if (animatorSet5 != null) {
                        animatorSet5.cancel();
                        this.k3 = animatorSet;
                    }
                    if (ojeVar != null) {
                        this.k3 = new AnimatorSet();
                        ArrayList arrayList = new ArrayList();
                        arrayList.add(ObjectAnimator.ofFloat(ojeVar, rx1Var, 0.0f));
                        arrayList.add(ObjectAnimator.ofFloat(ojeVar, (Property<oje, Float>) property, 0.5f));
                        ViewPropertyAnimator viewPropertyAnimator2 = this.i2;
                        if (viewPropertyAnimator2 != null) {
                            viewPropertyAnimator2.cancel();
                            this.i2 = null;
                        }
                        z02 z02Var3 = this.e9;
                        if (z02Var3 != null) {
                            z02Var3.e(0, X0 && !r3(), true);
                            if (vx1Var4 != null) {
                                float f4 = z(X0) ? 0.0f : 1.0f;
                                this.n2 = f4;
                                arrayList.add(ObjectAnimator.ofFloat(vx1Var4, (Property<vx1, Float>) property3, f4));
                                arrayList.add(ObjectAnimator.ofFloat(vx1Var4, (Property<vx1, Float>) property, z(X0) ? 0.5f : 1.0f));
                                arrayList.add(ObjectAnimator.ofFloat(vx1Var4, (Property<vx1, Float>) property2, z(X0) ? 0.5f : 1.0f));
                            }
                        } else if (vx1Var4 != null) {
                            this.n2 = 0.0f;
                            arrayList.add(ObjectAnimator.ofFloat(vx1Var4, (Property<vx1, Float>) property3, 0.0f));
                            arrayList.add(ObjectAnimator.ofFloat(vx1Var4, (Property<vx1, Float>) property, 0.5f));
                            arrayList.add(ObjectAnimator.ofFloat(vx1Var4, (Property<vx1, Float>) property2, 0.5f));
                        }
                        yz1 yz1Var2 = this.R3;
                        boolean z10 = yz1Var2 != null && yz1Var2.M();
                        this.D2 = true;
                        dy1 dy1Var = this.B2;
                        if (dy1Var != null) {
                            dy1Var.setScaleY(1.0f);
                            dy1 dy1Var2 = this.B2;
                            if (z10) {
                                dy1Var2.setTag(null);
                                arrayList.add(ObjectAnimator.ofFloat(this.B2, (Property<dy1, Float>) property3, 0.0f));
                                arrayList.add(ObjectAnimator.ofFloat(this.B2, (Property<dy1, Float>) property, 0.0f));
                                arrayList.add(p(0.0f));
                            } else {
                                dy1Var2.setAlpha(0.0f);
                                this.B2.setScaleX(0.0f);
                                this.B2.setTranslationX(0.0f);
                            }
                        }
                        this.k3.playTogether(arrayList);
                        this.k3.setDuration(100L);
                        this.k3.addListener(new px1(this, z10, b2));
                        this.k3.start();
                        G2(0);
                        if (this.R3 != null && getVisibility() == 0) {
                            this.R3.G();
                        }
                    }
                    this.j3 = new AnimatorSet();
                    ArrayList arrayList2 = new ArrayList();
                    if (aVar.getVisibility() == 0) {
                        r15 = 0;
                        arrayList2.add(ObjectAnimator.ofFloat(ay1Var, (Property<ay1, Float>) property, 0.1f));
                        arrayList2.add(ObjectAnimator.ofFloat(ay1Var, (Property<ay1, Float>) property2, 0.1f));
                        arrayList2.add(ObjectAnimator.ofFloat(ay1Var, (Property<ay1, Float>) property3, 0.0f));
                    } else {
                        r15 = 0;
                    }
                    vx1 vx1Var6 = this.W0;
                    if (vx1Var6 != null && vx1Var6.getVisibility() == 0) {
                        vx1 vx1Var7 = this.W0;
                        float[] fArr = new float[1];
                        fArr[r15] = 0.1f;
                        arrayList2.add(ObjectAnimator.ofFloat(vx1Var7, (Property<vx1, Float>) property, fArr));
                        vx1 vx1Var8 = this.W0;
                        float[] fArr2 = new float[1];
                        fArr2[r15] = 0.1f;
                        arrayList2.add(ObjectAnimator.ofFloat(vx1Var8, (Property<vx1, Float>) property2, fArr2));
                        vx1 vx1Var9 = this.W0;
                        float[] fArr3 = new float[1];
                        fArr3[r15] = 0.0f;
                        arrayList2.add(ObjectAnimator.ofFloat(vx1Var9, (Property<vx1, Float>) property3, fArr3));
                    }
                    if (f02Var.getVisibility() == 0) {
                        float[] fArr4 = new float[1];
                        fArr4[r15] = 0.1f;
                        arrayList2.add(ObjectAnimator.ofFloat(f02Var, (Property<f02, Float>) property, fArr4));
                        float[] fArr5 = new float[1];
                        fArr5[r15] = 0.1f;
                        arrayList2.add(ObjectAnimator.ofFloat(f02Var, (Property<f02, Float>) property2, fArr5));
                        float[] fArr6 = new float[1];
                        fArr6[r15] = 0.0f;
                        arrayList2.add(ObjectAnimator.ofFloat(f02Var, (Property<f02, Float>) property3, fArr6));
                    }
                    if (z7) {
                        arrayList2.add(q(r15));
                    } else if (z8) {
                        float[] fArr7 = new float[1];
                        fArr7[r15] = 0.1f;
                        ImageView imageView6 = imageView;
                        arrayList2.add(ObjectAnimator.ofFloat(imageView6, (Property<ImageView, Float>) property, fArr7));
                        float[] fArr8 = new float[1];
                        fArr8[r15] = 0.1f;
                        arrayList2.add(ObjectAnimator.ofFloat(imageView6, (Property<ImageView, Float>) property2, fArr8));
                        float[] fArr9 = new float[1];
                        fArr9[r15] = 0.0f;
                        arrayList2.add(ObjectAnimator.ofFloat(imageView6, (Property<ImageView, Float>) property3, fArr9));
                        imageView2 = imageView6;
                        if (str == null) {
                            this.n3 = (byte) 3;
                            float[] fArr10 = new float[1];
                            fArr10[r15] = 1.0f;
                            arrayList2.add(ObjectAnimator.ofFloat(imageView2, (Property<ImageView, Float>) property, fArr10));
                            float[] fArr11 = new float[1];
                            fArr11[r15] = 1.0f;
                            arrayList2.add(ObjectAnimator.ofFloat(imageView2, (Property<ImageView, Float>) property2, fArr11));
                            float[] fArr12 = new float[1];
                            fArr12[r15] = 1.0f;
                            arrayList2.add(ObjectAnimator.ofFloat(imageView2, (Property<ImageView, Float>) property3, fArr12));
                            imageView2.setVisibility(r15);
                        } else {
                            this.n3 = (byte) 1;
                            arrayList2.add(q(true));
                            getSendButtonInternal().setVisibility(r15);
                        }
                        this.j3.playTogether(arrayList2);
                        this.j3.setDuration(220L);
                        this.j3.setInterpolator(h63.h);
                        this.j3.addListener(new u5((Object) this, (Object) str, (byte) 13));
                        this.j3.start();
                    }
                    imageView2 = imageView;
                    if (str == null) {
                    }
                    this.j3.playTogether(arrayList2);
                    this.j3.setDuration(220L);
                    this.j3.setInterpolator(h63.h);
                    this.j3.addListener(new u5((Object) this, (Object) str, (byte) 13));
                    this.j3.start();
                }
                z2 = true;
                z3 = z2;
                if (this.n6) {
                    return;
                } else {
                    return;
                }
            }
            if (this.Y0 == null || !this.a1 || (!(this.p4 || (this.q4 && this.J2 == 2)) || nm.E || this.o9)) {
                if (getSendButtonInternal().getVisibility() == 0 || imageView4.getVisibility() == 0 || (((vx1Var3 = this.W0) != null && vx1Var3.getVisibility() == 0) || f02Var.getVisibility() == 0)) {
                    if (!z6) {
                        f02Var.setScaleX(0.1f);
                        f02Var.setScaleY(0.1f);
                        f02Var.setAlpha(0.0f);
                        setSlowModeButtonVisible(false);
                        getSendButtonInternal().setScaleX(0.1f);
                        getSendButtonInternal().setScaleY(0.1f);
                        getSendButtonInternal().setAlpha(0.0f);
                        getSendButtonInternal().setVisibility(8);
                        imageView4.setScaleX(0.1f);
                        imageView4.setScaleY(0.1f);
                        imageView4.setAlpha(0.0f);
                        imageView4.setVisibility(8);
                        vx1 vx1Var10 = this.W0;
                        if (vx1Var10 != null) {
                            vx1Var10.setScaleX(0.1f);
                            this.W0.setScaleY(0.1f);
                            this.W0.setAlpha(0.0f);
                            this.W0.setVisibility(8);
                        }
                        ay1Var.setScaleX(1.0f);
                        ay1Var.setScaleY(1.0f);
                        ay1Var.setAlpha(1.0f);
                        aVar2.setVisibility(0);
                        if (ojeVar != null) {
                            if (getVisibility() == 0) {
                                this.R3.r1();
                            }
                            this.I = 1.0f;
                            z2();
                            ojeVar.setScaleX(1.0f);
                            ojeVar.setVisibility(0);
                            G2(1);
                        }
                        if (vx1Var4 != null) {
                            ViewPropertyAnimator viewPropertyAnimator3 = this.i2;
                            if (viewPropertyAnimator3 != null) {
                                viewPropertyAnimator3.cancel();
                                this.i2 = null;
                            }
                            this.n2 = 1.0f;
                            vx1Var4.setAlpha(1.0f);
                            vx1Var4.setScaleX(1.0f);
                            vx1Var4.setScaleY(1.0f);
                        }
                        this.D2 = false;
                        yz1 yz1Var3 = this.R3;
                        if (yz1Var3 != null && yz1Var3.M()) {
                            j0();
                        }
                        if (this.B2 != null) {
                            yz1 yz1Var4 = this.R3;
                            if (yz1Var4 != null && yz1Var4.M()) {
                                this.B2.setVisibility(0);
                                this.B2.setTag(1);
                            }
                            this.B2.setAlpha(1.0f);
                            this.B2.setScaleX(1.0f);
                            this.B2.setScaleY(1.0f);
                            this.B2.setTranslationX(0.0f);
                        }
                    } else {
                        if (this.n3 == 2) {
                            return;
                        }
                        AnimatorSet animatorSet6 = this.j3;
                        if (animatorSet6 != null) {
                            animatorSet6.cancel();
                            animatorSet2 = null;
                            this.j3 = null;
                        } else {
                            animatorSet2 = null;
                        }
                        AnimatorSet animatorSet7 = this.k3;
                        if (animatorSet7 != null) {
                            animatorSet7.cancel();
                            this.k3 = animatorSet2;
                        }
                        if (ojeVar != null) {
                            if (ojeVar.getVisibility() != 0) {
                                ojeVar.setVisibility(0);
                                this.I = 0.0f;
                                z2();
                                ojeVar.setScaleX(0.0f);
                            }
                            this.k3 = new AnimatorSet();
                            ArrayList arrayList3 = new ArrayList();
                            arrayList3.add(ObjectAnimator.ofFloat(ojeVar, rx1Var, 1.0f));
                            arrayList3.add(ObjectAnimator.ofFloat(ojeVar, (Property<oje, Float>) property, 1.0f));
                            z02 z02Var4 = this.e9;
                            if (z02Var4 != null) {
                                z02Var4.e(0, false, true);
                            }
                            if (vx1Var4 != null) {
                                ViewPropertyAnimator viewPropertyAnimator4 = this.i2;
                                if (viewPropertyAnimator4 != null) {
                                    viewPropertyAnimator4.cancel();
                                    this.i2 = null;
                                }
                                this.n2 = 1.0f;
                                arrayList3.add(ObjectAnimator.ofFloat(vx1Var4, (Property<vx1, Float>) property3, 1.0f));
                                arrayList3.add(ObjectAnimator.ofFloat(vx1Var4, (Property<vx1, Float>) property, 1.0f));
                                arrayList3.add(ObjectAnimator.ofFloat(vx1Var4, (Property<vx1, Float>) property2, 1.0f));
                            }
                            yz1 yz1Var5 = this.R3;
                            boolean z11 = yz1Var5 != null && yz1Var5.M();
                            this.D2 = false;
                            if (z11) {
                                j0();
                            }
                            dy1 dy1Var3 = this.B2;
                            if (dy1Var3 != null) {
                                if (z11) {
                                    dy1Var3.setVisibility(0);
                                    this.B2.setTag(1);
                                    this.B2.setPivotX(nm.M(44.0f));
                                    arrayList3.add(ObjectAnimator.ofFloat(this.B2, (Property<dy1, Float>) property3, 1.0f));
                                    arrayList3.add(ObjectAnimator.ofFloat(this.B2, (Property<dy1, Float>) property, 1.0f));
                                    arrayList3.add(p(0.0f));
                                    ImageView imageView7 = this.A2;
                                    if (imageView7 != null && imageView7.getVisibility() == 0) {
                                        imageView7.setVisibility(8);
                                    }
                                } else {
                                    dy1Var3.setAlpha(1.0f);
                                    this.B2.setScaleX(1.0f);
                                    this.B2.setScaleY(1.0f);
                                    this.B2.setTranslationX(0.0f);
                                }
                            }
                            this.k3.playTogether(arrayList3);
                            this.k3.setDuration(100L);
                            this.k3.addListener(new qx1(this, (byte) 9));
                            this.k3.start();
                            G2(1);
                            if (getVisibility() == 0) {
                                this.R3.r1();
                            }
                        }
                        aVar2.setVisibility(0);
                        this.j3 = new AnimatorSet();
                        this.n3 = (byte) 2;
                        ArrayList arrayList4 = new ArrayList();
                        yv1 yv1Var = this.H3;
                        tub e = yv1Var == null ? null : yv1Var.e();
                        rzc rzcVar = yv1Var == null ? this.O : yv1Var.z8;
                        if (e != null) {
                            if (!pe2.v(e)) {
                                if (!pe2.s(e)) {
                                }
                            }
                            f = 1.0f;
                        } else if (rzcVar != null) {
                            if (rzcVar.voice_messages_forbidden) {
                            }
                            f = 1.0f;
                        } else {
                            i2 = 1;
                            f = 1.0f;
                            float[] fArr13 = new float[i2];
                            fArr13[0] = 1.0f;
                            arrayList4.add(ObjectAnimator.ofFloat(ay1Var, (Property<ay1, Float>) property, fArr13));
                            float[] fArr14 = new float[i2];
                            fArr14[0] = 1.0f;
                            arrayList4.add(ObjectAnimator.ofFloat(ay1Var, (Property<ay1, Float>) property2, fArr14));
                            float[] fArr15 = new float[i2];
                            fArr15[0] = f;
                            arrayList4.add(ObjectAnimator.ofFloat(ay1Var, (Property<ay1, Float>) property3, fArr15));
                            if (imageView4.getVisibility() != 0) {
                                float[] fArr16 = new float[i2];
                                fArr16[0] = 0.1f;
                                arrayList4.add(ObjectAnimator.ofFloat(imageView4, (Property<ImageView, Float>) property, fArr16));
                                float[] fArr17 = new float[i2];
                                fArr17[0] = 0.1f;
                                arrayList4.add(ObjectAnimator.ofFloat(imageView4, (Property<ImageView, Float>) property2, fArr17));
                                float[] fArr18 = new float[i2];
                                fArr18[0] = 0.0f;
                                arrayList4.add(ObjectAnimator.ofFloat(imageView4, (Property<ImageView, Float>) property3, fArr18));
                            } else {
                                vx1 vx1Var11 = this.W0;
                                if (vx1Var11 != null && vx1Var11.getVisibility() == 0) {
                                    vx1 vx1Var12 = this.W0;
                                    float[] fArr19 = new float[i2];
                                    fArr19[0] = 0.1f;
                                    arrayList4.add(ObjectAnimator.ofFloat(vx1Var12, (Property<vx1, Float>) property, fArr19));
                                    vx1 vx1Var13 = this.W0;
                                    float[] fArr20 = new float[i2];
                                    fArr20[0] = 0.1f;
                                    arrayList4.add(ObjectAnimator.ofFloat(vx1Var13, (Property<vx1, Float>) property2, fArr20));
                                    vx1 vx1Var14 = this.W0;
                                    float[] fArr21 = new float[i2];
                                    fArr21[0] = 0.0f;
                                    arrayList4.add(ObjectAnimator.ofFloat(vx1Var14, (Property<vx1, Float>) property3, fArr21));
                                } else if (f02Var.getVisibility() == 0) {
                                    float[] fArr22 = new float[i2];
                                    fArr22[0] = 0.1f;
                                    arrayList4.add(ObjectAnimator.ofFloat(f02Var, (Property<f02, Float>) property, fArr22));
                                    float[] fArr23 = new float[i2];
                                    fArr23[0] = 0.1f;
                                    arrayList4.add(ObjectAnimator.ofFloat(f02Var, (Property<f02, Float>) property2, fArr23));
                                    float[] fArr24 = new float[i2];
                                    fArr24[0] = 0.0f;
                                    arrayList4.add(ObjectAnimator.ofFloat(f02Var, (Property<f02, Float>) property3, fArr24));
                                } else {
                                    View sendButtonInternal = getSendButtonInternal();
                                    float[] fArr25 = new float[i2];
                                    fArr25[0] = 0.1f;
                                    arrayList4.add(ObjectAnimator.ofFloat(sendButtonInternal, (Property<View, Float>) property, fArr25));
                                    View sendButtonInternal2 = getSendButtonInternal();
                                    float[] fArr26 = new float[i2];
                                    fArr26[0] = 0.1f;
                                    arrayList4.add(ObjectAnimator.ofFloat(sendButtonInternal2, (Property<View, Float>) property2, fArr26));
                                    View sendButtonInternal3 = getSendButtonInternal();
                                    float[] fArr27 = new float[i2];
                                    fArr27[0] = 0.0f;
                                    arrayList4.add(ObjectAnimator.ofFloat(sendButtonInternal3, (Property<View, Float>) property3, fArr27));
                                }
                            }
                            this.j3.playTogether(arrayList4);
                            this.j3.setDuration(150L);
                            this.j3.addListener(new qx1(this, (byte) 10));
                            this.j3.start();
                        }
                        i2 = 1;
                        float[] fArr132 = new float[i2];
                        fArr132[0] = 1.0f;
                        arrayList4.add(ObjectAnimator.ofFloat(ay1Var, (Property<ay1, Float>) property, fArr132));
                        float[] fArr142 = new float[i2];
                        fArr142[0] = 1.0f;
                        arrayList4.add(ObjectAnimator.ofFloat(ay1Var, (Property<ay1, Float>) property2, fArr142));
                        float[] fArr152 = new float[i2];
                        fArr152[0] = f;
                        arrayList4.add(ObjectAnimator.ofFloat(ay1Var, (Property<ay1, Float>) property3, fArr152));
                        if (imageView4.getVisibility() != 0) {
                        }
                        this.j3.playTogether(arrayList4);
                        this.j3.setDuration(150L);
                        this.j3.addListener(new qx1(this, (byte) 10));
                        this.j3.start();
                    }
                }
            } else if (!z6) {
                f02Var.setScaleX(0.1f);
                f02Var.setScaleY(0.1f);
                f02Var.setAlpha(0.0f);
                setSlowModeButtonVisible(false);
                getSendButtonInternal().setScaleX(0.1f);
                getSendButtonInternal().setScaleY(0.1f);
                getSendButtonInternal().setAlpha(0.0f);
                getSendButtonInternal().setVisibility(8);
                imageView4.setScaleX(0.1f);
                imageView4.setScaleY(0.1f);
                imageView4.setAlpha(0.0f);
                imageView4.setVisibility(8);
                ay1Var.setScaleX(0.1f);
                ay1Var.setScaleY(0.1f);
                ay1Var.setAlpha(0.0f);
                aVar2.setVisibility(8);
                d0();
                this.W0.setScaleX(1.0f);
                this.W0.setScaleY(1.0f);
                this.W0.setAlpha(1.0f);
                this.W0.setVisibility(0);
                if (ojeVar != null) {
                    if (getVisibility() == 0) {
                        this.R3.r1();
                    }
                    ojeVar.setVisibility(0);
                    G2(1);
                }
                this.D2 = false;
                yz1 yz1Var6 = this.R3;
                boolean z12 = yz1Var6 != null && yz1Var6.M();
                if (z12) {
                    j0();
                }
                dy1 dy1Var4 = this.B2;
                if (dy1Var4 != null) {
                    if (z12) {
                        dy1Var4.setVisibility(0);
                        this.B2.setTag(1);
                    }
                    this.B2.setAlpha(1.0f);
                    this.B2.setScaleX(1.0f);
                    this.B2.setScaleY(1.0f);
                    this.B2.setTranslationX(0.0f);
                }
            } else {
                if (this.n3 == 4) {
                    return;
                }
                AnimatorSet animatorSet8 = this.j3;
                if (animatorSet8 != null) {
                    animatorSet8.cancel();
                    animatorSet3 = null;
                    this.j3 = null;
                } else {
                    animatorSet3 = null;
                }
                AnimatorSet animatorSet9 = this.k3;
                if (animatorSet9 != null) {
                    animatorSet9.cancel();
                    this.k3 = animatorSet3;
                }
                if (ojeVar != null && !this.o3) {
                    ojeVar.setVisibility(0);
                    this.k3 = new AnimatorSet();
                    ArrayList arrayList5 = new ArrayList();
                    arrayList5.add(ObjectAnimator.ofFloat(ojeVar, rx1Var, 1.0f));
                    arrayList5.add(ObjectAnimator.ofFloat(ojeVar, (Property<oje, Float>) property, 1.0f));
                    z02 z02Var5 = this.e9;
                    if (z02Var5 != null) {
                        z02Var5.e(0, false, true);
                    }
                    if (vx1Var4 != null) {
                        ViewPropertyAnimator viewPropertyAnimator5 = this.i2;
                        if (viewPropertyAnimator5 != null) {
                            viewPropertyAnimator5.cancel();
                            this.i2 = null;
                        }
                        this.n2 = 1.0f;
                        arrayList5.add(ObjectAnimator.ofFloat(vx1Var4, (Property<vx1, Float>) property3, 1.0f));
                        arrayList5.add(ObjectAnimator.ofFloat(vx1Var4, (Property<vx1, Float>) property, 1.0f));
                        arrayList5.add(ObjectAnimator.ofFloat(vx1Var4, (Property<vx1, Float>) property2, 1.0f));
                    }
                    yz1 yz1Var7 = this.R3;
                    boolean z13 = yz1Var7 != null && yz1Var7.M();
                    this.D2 = false;
                    if (z13) {
                        j0();
                    }
                    dy1 dy1Var5 = this.B2;
                    if (dy1Var5 != null) {
                        dy1Var5.setScaleY(1.0f);
                        dy1 dy1Var6 = this.B2;
                        if (z13) {
                            dy1Var6.setVisibility(0);
                            this.B2.setTag(1);
                            this.B2.setPivotX(nm.M(44.0f));
                            arrayList5.add(ObjectAnimator.ofFloat(this.B2, (Property<dy1, Float>) property3, 1.0f));
                            arrayList5.add(ObjectAnimator.ofFloat(this.B2, (Property<dy1, Float>) property, 1.0f));
                            arrayList5.add(p(0.0f));
                        } else {
                            dy1Var6.setAlpha(1.0f);
                            this.B2.setScaleX(1.0f);
                            this.B2.setTranslationX(0.0f);
                        }
                    }
                    this.k3.playTogether(arrayList5);
                    this.k3.setDuration(100L);
                    this.k3.addListener(new qx1(this, (byte) 7));
                    this.k3.start();
                    G2(1);
                    if (getVisibility() == 0) {
                        this.R3.r1();
                    }
                }
                d0();
                this.W0.setVisibility(0);
                this.j3 = new AnimatorSet();
                this.n3 = (byte) 4;
                ArrayList arrayList6 = new ArrayList();
                arrayList6.add(ObjectAnimator.ofFloat(this.W0, (Property<vx1, Float>) property, 1.0f));
                arrayList6.add(ObjectAnimator.ofFloat(this.W0, (Property<vx1, Float>) property2, 1.0f));
                arrayList6.add(ObjectAnimator.ofFloat(this.W0, (Property<vx1, Float>) property3, 1.0f));
                if (imageView4.getVisibility() == 0) {
                    arrayList6.add(ObjectAnimator.ofFloat(imageView4, (Property<ImageView, Float>) property, 0.1f));
                    arrayList6.add(ObjectAnimator.ofFloat(imageView4, (Property<ImageView, Float>) property2, 0.1f));
                    arrayList6.add(ObjectAnimator.ofFloat(imageView4, (Property<ImageView, Float>) property3, 0.0f));
                } else if (aVar2.getVisibility() == 0) {
                    arrayList6.add(ObjectAnimator.ofFloat(ay1Var, (Property<ay1, Float>) property, 0.1f));
                    arrayList6.add(ObjectAnimator.ofFloat(ay1Var, (Property<ay1, Float>) property2, 0.1f));
                    arrayList6.add(ObjectAnimator.ofFloat(ay1Var, (Property<ay1, Float>) property3, 0.0f));
                } else if (f02Var.getVisibility() == 0) {
                    arrayList6.add(ObjectAnimator.ofFloat(f02Var, (Property<f02, Float>) property, 0.1f));
                    arrayList6.add(ObjectAnimator.ofFloat(f02Var, (Property<f02, Float>) property2, 0.1f));
                    arrayList6.add(ObjectAnimator.ofFloat(f02Var, (Property<f02, Float>) property3, 0.0f));
                } else {
                    arrayList6.add(ObjectAnimator.ofFloat(getSendButtonInternal(), (Property<View, Float>) property, 0.1f));
                    arrayList6.add(ObjectAnimator.ofFloat(getSendButtonInternal(), (Property<View, Float>) property2, 0.1f));
                    arrayList6.add(ObjectAnimator.ofFloat(getSendButtonInternal(), (Property<View, Float>) property3, 0.0f));
                }
                this.j3.playTogether(arrayList6);
                this.j3.setDuration(250L);
                this.j3.addListener(new qx1(this, (byte) 8));
                this.j3.start();
            }
        } else if (f02Var.getVisibility() != 0) {
            if (z6) {
                byte b3 = 5;
                if (this.n3 == 5) {
                    return;
                }
                AnimatorSet animatorSet10 = this.j3;
                if (animatorSet10 != null) {
                    animatorSet10.cancel();
                    r3 = 0;
                    this.j3 = null;
                } else {
                    r3 = 0;
                }
                AnimatorSet animatorSet11 = this.k3;
                if (animatorSet11 != null) {
                    animatorSet11.cancel();
                    this.k3 = r3;
                }
                ViewPropertyAnimator viewPropertyAnimator6 = this.i2;
                if (viewPropertyAnimator6 != null) {
                    viewPropertyAnimator6.cancel();
                    this.i2 = r3;
                }
                if (ojeVar != null) {
                    this.k3 = new AnimatorSet();
                    ArrayList arrayList7 = new ArrayList();
                    arrayList7.add(ObjectAnimator.ofFloat(ojeVar, rx1Var, 0.0f));
                    arrayList7.add(ObjectAnimator.ofFloat(ojeVar, (Property<oje, Float>) property, 0.5f));
                    this.D2 = false;
                    yz1 yz1Var8 = this.R3;
                    boolean z14 = yz1Var8 != null && yz1Var8.M();
                    if (z14) {
                        j0();
                    }
                    z02 z02Var6 = this.e9;
                    if (z02Var6 != null) {
                        z02Var6.e(0, false, true);
                    }
                    if (vx1Var4 != null) {
                        this.n2 = 0.0f;
                        arrayList7.add(ObjectAnimator.ofFloat(vx1Var4, (Property<vx1, Float>) property3, 0.0f));
                        arrayList7.add(ObjectAnimator.ofFloat(vx1Var4, (Property<vx1, Float>) property, 0.5f));
                        arrayList7.add(ObjectAnimator.ofFloat(vx1Var4, (Property<vx1, Float>) property2, 0.5f));
                    }
                    dy1 dy1Var7 = this.B2;
                    if (dy1Var7 != null) {
                        dy1Var7.setScaleY(1.0f);
                        dy1 dy1Var8 = this.B2;
                        if (z14) {
                            dy1Var8.setVisibility(0);
                            this.B2.setTag(1);
                            this.B2.setPivotX(nm.M(44.0f));
                            arrayList7.add(p(0.0f));
                            arrayList7.add(ObjectAnimator.ofFloat(this.B2, (Property<dy1, Float>) property3, 1.0f));
                            arrayList7.add(ObjectAnimator.ofFloat(this.B2, (Property<dy1, Float>) property, 1.0f));
                        } else {
                            dy1Var8.setTranslationX(0.0f);
                            this.B2.setAlpha(1.0f);
                            this.B2.setScaleX(1.0f);
                        }
                    }
                    this.k3.playTogether(arrayList7);
                    this.k3.setDuration(100L);
                    this.k3.addListener(new qx1(this, (byte) 5));
                    this.k3.start();
                    G2(0);
                    if (this.R3 != null && getVisibility() == 0) {
                        this.R3.G();
                    }
                    b3 = 5;
                }
                this.n3 = b3;
                this.j3 = new AnimatorSet();
                ArrayList arrayList8 = new ArrayList();
                if (aVar2.getVisibility() == 0) {
                    r152 = 0;
                    arrayList8.add(ObjectAnimator.ofFloat(ay1Var, (Property<ay1, Float>) property, 0.1f));
                    arrayList8.add(ObjectAnimator.ofFloat(ay1Var, (Property<ay1, Float>) property2, 0.1f));
                    arrayList8.add(ObjectAnimator.ofFloat(ay1Var, (Property<ay1, Float>) property3, 0.0f));
                } else {
                    r152 = 0;
                }
                vx1 vx1Var15 = this.W0;
                if (vx1Var15 != null && vx1Var15.getVisibility() == 0) {
                    vx1 vx1Var16 = this.W0;
                    float[] fArr28 = new float[1];
                    fArr28[r152] = 0.1f;
                    arrayList8.add(ObjectAnimator.ofFloat(vx1Var16, (Property<vx1, Float>) property, fArr28));
                    vx1 vx1Var17 = this.W0;
                    float[] fArr29 = new float[1];
                    fArr29[r152] = 0.1f;
                    arrayList8.add(ObjectAnimator.ofFloat(vx1Var17, (Property<vx1, Float>) property2, fArr29));
                    vx1 vx1Var18 = this.W0;
                    float[] fArr30 = new float[1];
                    fArr30[r152] = 0.0f;
                    arrayList8.add(ObjectAnimator.ofFloat(vx1Var18, (Property<vx1, Float>) property3, fArr30));
                }
                if (getSendButtonInternal().getVisibility() == 0) {
                    arrayList8.add(q(r152));
                }
                if (imageView4.getVisibility() == 0) {
                    float[] fArr31 = new float[1];
                    fArr31[r152] = 0.1f;
                    arrayList8.add(ObjectAnimator.ofFloat(imageView4, (Property<ImageView, Float>) property, fArr31));
                    float[] fArr32 = new float[1];
                    fArr32[r152] = 0.1f;
                    arrayList8.add(ObjectAnimator.ofFloat(imageView4, (Property<ImageView, Float>) property2, fArr32));
                    float[] fArr33 = new float[1];
                    fArr33[r152] = 0.0f;
                    arrayList8.add(ObjectAnimator.ofFloat(imageView4, (Property<ImageView, Float>) property3, fArr33));
                }
                float[] fArr34 = new float[1];
                fArr34[r152] = 1.0f;
                arrayList8.add(ObjectAnimator.ofFloat(f02Var, (Property<f02, Float>) property, fArr34));
                float[] fArr35 = new float[1];
                fArr35[r152] = 1.0f;
                arrayList8.add(ObjectAnimator.ofFloat(f02Var, (Property<f02, Float>) property2, fArr35));
                float[] fArr36 = new float[1];
                fArr36[r152] = 1.0f;
                arrayList8.add(ObjectAnimator.ofFloat(f02Var, (Property<f02, Float>) property3, fArr36));
                setSlowModeButtonVisible(true);
                this.j3.playTogether(arrayList8);
                this.j3.setDuration(220L);
                this.j3.setInterpolator(h63.h);
                this.j3.addListener(new qx1(this, (byte) 6));
                this.j3.start();
            } else {
                f02Var.setScaleX(1.0f);
                f02Var.setScaleY(1.0f);
                f02Var.setAlpha(1.0f);
                setSlowModeButtonVisible(true);
                ay1Var.setScaleX(0.1f);
                ay1Var.setScaleY(0.1f);
                ay1Var.setAlpha(0.0f);
                aVar2.setVisibility(8);
                getSendButtonInternal().setScaleX(0.1f);
                getSendButtonInternal().setScaleY(0.1f);
                getSendButtonInternal().setAlpha(0.0f);
                getSendButtonInternal().setVisibility(8);
                imageView4.setScaleX(0.1f);
                imageView4.setScaleY(0.1f);
                imageView4.setAlpha(0.0f);
                imageView4.setVisibility(8);
                vx1 vx1Var19 = this.W0;
                if (vx1Var19 == null || vx1Var19.getVisibility() != 0) {
                    i3 = 8;
                } else {
                    this.W0.setScaleX(0.1f);
                    this.W0.setScaleY(0.1f);
                    this.W0.setAlpha(0.0f);
                    i3 = 8;
                    this.W0.setVisibility(8);
                }
                if (ojeVar != null) {
                    ojeVar.setVisibility(i3);
                    if (this.R3 != null && getVisibility() == 0) {
                        this.R3.G();
                    }
                    z4 = false;
                    G2(0);
                    z02 z02Var7 = this.e9;
                    if (z02Var7 != null) {
                        z02Var7.e(0, false, false);
                    }
                    if (vx1Var4 != null) {
                        this.n2 = 0.0f;
                        vx1Var4.setAlpha(0.0f);
                        vx1Var4.setScaleX(0.5f);
                        vx1Var4.setScaleY(0.5f);
                    }
                } else {
                    z4 = false;
                }
                this.D2 = z4;
                yz1 yz1Var9 = this.R3;
                boolean z15 = yz1Var9 != null && yz1Var9.M();
                if (z15) {
                    j0();
                }
                dy1 dy1Var9 = this.B2;
                if (dy1Var9 != null) {
                    if (z15) {
                        dy1Var9.setVisibility(0);
                        this.B2.setTag(1);
                    }
                    this.B2.setTranslationX(0.0f);
                    this.B2.setAlpha(1.0f);
                    this.B2.setScaleX(1.0f);
                    this.B2.setScaleY(1.0f);
                }
            }
        }
        cy1Var = cy1Var2;
        z3 = false;
        if (this.n6) {
        }
    }

    public final void Q0(boolean z) {
        R0(z, false, true);
    }

    /* JADX WARN: Code restructure failed: missing block: B:32:0x0098, code lost:
    
        if (r7.getInt("answered_" + getTopicKeyString(), 0) != r5.j1()) goto L37;
     */
    /* JADX WARN: Code restructure failed: missing block: B:33:0x00bc, code lost:
    
        r5 = false;
     */
    /* JADX WARN: Code restructure failed: missing block: B:50:0x00ba, code lost:
    
        if (r7.getInt("closed_botkeyboard_" + getTopicKeyString(), 0) == r5.j1()) goto L41;
     */
    /* JADX WARN: Removed duplicated region for block: B:23:0x005b  */
    /* JADX WARN: Removed duplicated region for block: B:26:0x0068  */
    /* JADX WARN: Removed duplicated region for block: B:52:0x00df  */
    /* JADX WARN: Removed duplicated region for block: B:59:0x005e  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void Q1(xa7 xa7Var, boolean z, boolean z2) {
        TLRPC.TL_replyKeyboardMarkup tL_replyKeyboardMarkup;
        uy1 uy1Var;
        xa7 xa7Var2 = this.L3;
        if (xa7Var2 != null && xa7Var2 == this.e3 && xa7Var2 != xa7Var) {
            this.O3 = xa7Var;
            return;
        }
        xa7 xa7Var3 = this.e3;
        if (xa7Var3 != null) {
            if (xa7Var3 == xa7Var) {
                return;
            }
        } else if (xa7Var == null) {
            return;
        }
        if (this.z2 == null) {
            lz1 lz1Var = new lz1(this, this.G3, this.N4);
            this.z2 = lz1Var;
            lz1Var.setVisibility(8);
            this.b1 = false;
            this.z2.setDelegate(new ix1(this));
            this.f2.addView(this.z2);
        }
        this.e3 = xa7Var;
        if (xa7Var != null) {
            TLRPC.ReplyMarkup replyMarkup = xa7Var.k.reply_markup;
            if (replyMarkup instanceof TLRPC.TL_replyKeyboardMarkup) {
                tL_replyKeyboardMarkup = (TLRPC.TL_replyKeyboardMarkup) replyMarkup;
                this.f3 = tL_replyKeyboardMarkup;
                lz1 lz1Var2 = this.z2;
                Point point = nm.q;
                lz1Var2.setPanelHeight(point.x <= point.y ? this.q3 : this.p3);
                if (this.f3 == null) {
                    SharedPreferences sharedPreferences = gj7.w1(this.U).d4;
                    if (this.e3 != this.L3 && xa7Var != null) {
                        if (this.f3.single_use) {
                        }
                        if (!this.f3.is_persistent) {
                        }
                    }
                    boolean z3 = true;
                    boolean z4 = z ? z3 : false;
                    this.z2.setButtons(this.f3);
                    if (z4 && (((uy1Var = this.I0) == null || uy1Var.length() == 0) && !Z0())) {
                        o2(1, 1, true, true);
                    }
                } else if (Z0() && this.X2 == 1) {
                    if (z2) {
                        this.h4 = true;
                        v1();
                    } else {
                        o2(0, 1, true, true);
                    }
                }
                A2(true);
            }
        }
        tL_replyKeyboardMarkup = null;
        this.f3 = tL_replyKeyboardMarkup;
        lz1 lz1Var22 = this.z2;
        Point point2 = nm.q;
        lz1Var22.setPanelHeight(point2.x <= point2.y ? this.q3 : this.p3);
        if (this.f3 == null) {
        }
        A2(true);
    }

    public final void Q2() {
        int b;
        long starsPrice = getStarsPrice();
        if (starsPrice > 0) {
            starsPrice *= getMessagesCount();
        }
        if (this.o5 != starsPrice) {
            View sendButtonInternal = getSendButtonInternal();
            this.o5 = starsPrice;
            View sendButtonInternal2 = getSendButtonInternal();
            if (sendButtonInternal != sendButtonInternal2) {
                sendButtonInternal2.setVisibility(sendButtonInternal.getVisibility());
                sendButtonInternal2.setAlpha(sendButtonInternal.getAlpha());
                sendButtonInternal2.setScaleX(sendButtonInternal.getScaleX());
                sendButtonInternal2.setScaleY(sendButtonInternal.getScaleY());
                sendButtonInternal.setVisibility(8);
            }
            this.N0.i(1, starsPrice, true);
            G2(this.t7);
        }
        if (this.o9) {
            Z();
            boolean x = x();
            int i = this.U;
            if (x) {
                int[] iArr = gj7.w1(i).Z3;
                b = (iArr == null || iArr.length <= 2) ? 400 : iArr[2];
            } else {
                b = rm5.b(i, (int) starsPrice, 1);
            }
            if (this.g0 != b) {
                this.g0 = b;
                if (b > 0) {
                    int i2 = b - this.h0;
                    if (i2 <= (this.o9 ? 5 : 100)) {
                        if (i2 < -9999) {
                            i2 = -9999;
                        }
                        Z();
                        NumberTextView numberTextView = this.f0;
                        numberTextView.a(i2, numberTextView.getVisibility() == 0);
                        if (this.f0.getVisibility() != 0) {
                            this.f0.setVisibility(0);
                            this.f0.setAlpha(0.0f);
                            this.f0.setScaleX(0.5f);
                            this.f0.setScaleY(0.5f);
                        }
                        this.f0.animate().setListener(null).cancel();
                        this.f0.animate().alpha(1.0f).scaleX(1.0f).scaleY(1.0f).setDuration(100L).start();
                        this.f0.setTextColor(M0(i2 < 0 ? aje.j7 : aje.s6));
                        return;
                    }
                }
                NumberTextView numberTextView2 = this.f0;
                if (numberTextView2 != null) {
                    numberTextView2.animate().alpha(0.0f).scaleX(0.5f).scaleY(0.5f).setDuration(100L).setListener(new qx1(this, (byte) 3));
                }
            }
        }
    }

    @Override // yua
    public final void R(int i, boolean z) {
        xa7 xa7Var;
        uy1 uy1Var;
        TLRPC.TL_replyKeyboardMarkup tL_replyKeyboardMarkup;
        boolean z2;
        int i2;
        int i3;
        l0g l0gVar;
        boolean z3 = false;
        if (this.J2 != 0) {
            this.D3 = i;
            this.E3 = z;
            this.r3 = i > 0;
            K();
            return;
        }
        if (i > nm.M(50.0f) && this.r3 && !nm.E) {
            if (z) {
                this.q3 = i;
                gj7.f1().edit().putInt("kbd_height_land3", this.q3).commit();
            } else {
                this.p3 = i;
                gj7.f1().edit().putInt("kbd_height", this.p3).commit();
            }
        }
        if (this.r3 && this.a1 && this.Y0 == null) {
            this.a1 = false;
        }
        boolean Z0 = Z0();
        zua zuaVar = this.e2;
        yv1 yv1Var = this.H3;
        if (Z0) {
            int i4 = z ? this.q3 : this.p3;
            if (yv1Var != null && yv1Var.getParentLayout() != null) {
                i4 -= ((ActionBarLayout) yv1Var.getParentLayout()).u(false);
            }
            if (this.X2 == 1) {
                lz1 lz1Var = this.z2;
                if (!lz1Var.f) {
                    i4 = Math.min(lz1Var.getKeyboardHeight(), i4);
                }
            }
            int i5 = this.X2;
            View view = i5 == 0 ? this.Y0 : i5 == 1 ? this.z2 : null;
            lz1 lz1Var2 = this.z2;
            if (lz1Var2 != null) {
                lz1Var2.setPanelHeight(i4);
                l0g l0gVar2 = this.d9;
                if (l0gVar2 != null && i4 > 0 && this.X2 == 1) {
                    ((o0g) l0gVar2).h(i4);
                }
            }
            if (view != null) {
                FrameLayout.LayoutParams layoutParams = (FrameLayout.LayoutParams) view.getLayoutParams();
                if (!this.s4 && !this.r4 && (((i2 = layoutParams.width) != (i3 = nm.q.x) || layoutParams.height != i4) && ((l0gVar = this.d9) == null || i2 != -1 || layoutParams.height != -1))) {
                    if (l0gVar == null) {
                        layoutParams.width = i3;
                        layoutParams.height = i4;
                        view.setLayoutParams(layoutParams);
                    }
                    if (zuaVar != null) {
                        int i6 = this.s3;
                        this.s3 = layoutParams.height;
                        zuaVar.requestLayout();
                        r1();
                        if (this.a3 && !this.r3 && i6 != this.s3 && A1()) {
                            AnimatorSet animatorSet = new AnimatorSet();
                            this.Z0 = animatorSet;
                            if (this.d9 != null) {
                                animatorSet.playTogether(ValueAnimator.ofFloat(this.s3 - i6, 0.0f));
                            } else {
                                animatorSet.playTogether(ObjectAnimator.ofFloat(view, (Property<View, Float>) View.TRANSLATION_Y, this.s3 - i6, 0.0f));
                            }
                            this.Z0.setInterpolator(ib.w);
                            this.Z0.setDuration(250L);
                            this.Z0.addListener(new qx1(this, z3 ? 1 : 0));
                            nm.i3(this.P4, 50L);
                            this.C4.d();
                            requestLayout();
                        }
                    }
                }
            }
        }
        if (this.D3 == i && this.E3 == z) {
            r1();
            return;
        }
        this.D3 = i;
        this.E3 = z;
        boolean z4 = this.r3;
        this.r3 = i > 0;
        K();
        if (this.r3 && Z0() && this.t4 == null) {
            o2(0, this.X2, true, true);
        } else if (!this.r3 && !Z0() && (xa7Var = this.e3) != null && this.L3 != xa7Var && !N0() && !B() && !org.telegram.ui.ActionBar.e.hasSheets(yv1Var) && (((uy1Var = this.I0) == null || TextUtils.isEmpty(uy1Var.getText())) && (tL_replyKeyboardMarkup = this.f3) != null && !tL_replyKeyboardMarkup.rows.isEmpty())) {
            ib ibVar = zuaVar.L;
            if (ibVar.f) {
                ibVar.j();
            } else {
                ibVar.v = true;
            }
            o2(1, 1, false, true);
        }
        if (this.s3 != 0 && !(z2 = this.r3) && z2 != z4 && !Z0()) {
            this.s3 = 0;
            zuaVar.requestLayout();
        }
        if (this.r3 && this.c4) {
            this.c4 = false;
            if (this.h4) {
                this.h4 = false;
                this.z2.setButtons(this.f3);
            }
            nm.r(this.j4);
        }
        r1();
    }

    public final boolean R0(boolean z, boolean z2, boolean z3) {
        TLRPC.TL_replyKeyboardMarkup tL_replyKeyboardMarkup;
        if (Z0()) {
            if (this.X2 == 1 && (tL_replyKeyboardMarkup = this.f3) != null && z && this.e3 != null) {
                if (!tL_replyKeyboardMarkup.is_persistent) {
                    gj7.w1(this.U).d4.edit().putInt("closed_botkeyboard_" + getTopicKeyString(), this.e3.j1()).apply();
                }
            }
            if ((z && this.J2 != 0) || z2) {
                f2(0, true);
                oz1 oz1Var = this.Y0;
                if (oz1Var != null) {
                    oz1Var.r(true);
                }
                uy1 uy1Var = this.I0;
                if (uy1Var != null) {
                    uy1Var.requestFocus();
                }
                g2(false, true, false, true);
                if (this.q4) {
                    Q(true);
                    return true;
                }
            } else {
                if (this.J2 == 0) {
                    if (this.r4) {
                        g2(false, true, false, true);
                        return true;
                    }
                    o2(0, 0, true, z3 && !z);
                    return true;
                }
                f2(0, false);
                this.Y0.r(false);
                uy1 uy1Var2 = this.I0;
                if (uy1Var2 != null) {
                    uy1Var2.requestFocus();
                }
            }
            return true;
        }
        return false;
    }

    public final void R1(xa7 xa7Var, String str, boolean z, boolean z2) {
        uy1 uy1Var;
        tfa c;
        String str2;
        if (str == null || getVisibility() != 0 || (uy1Var = this.I0) == null) {
            return;
        }
        r16 = null;
        qzc qzcVar = null;
        if (!z) {
            if (this.K0 > 0 && !e()) {
                yz1 yz1Var = this.R3;
                if (yz1Var != null) {
                    f02 f02Var = this.J0;
                    yz1Var.D0(f02Var, ((hua) f02Var.c).getText(), true);
                    return;
                }
                return;
            }
            qzc b2 = (xa7Var == null || !fj3.y(this.I3)) ? null : gj7.w1(this.V.a).b2(Long.valueOf(xa7Var.k.from_id.user_id));
            if ((this.g3 != 1 || z2) && b2 != null && b2.bot && !str.contains("@")) {
                Locale locale = Locale.US;
                c = tfa.c(ss6.o(str, "@", n6f.p(b2)), this.I3, this.L3, getThreadMessage(), null, false, null, null, null, true, 0, 0, null, false);
            } else {
                c = tfa.c(str, this.I3, this.L3, getThreadMessage(), null, false, null, null, null, true, 0, 0, null, false);
            }
            yv1 yv1Var = this.H3;
            c.K = yv1Var != null ? yv1Var.h7() : null;
            c.Q = this.G8;
            this.G8 = 0L;
            this.N0.setEffect(0L);
            v(c);
            vfa.B(this.U).q0(c);
            return;
        }
        String obj = uy1Var.getText().toString();
        if (xa7Var != null && fj3.y(this.I3)) {
            qzcVar = gj7.w1(this.V.a).b2(Long.valueOf(xa7Var.k.from_id.user_id));
        }
        qzc qzcVar2 = qzcVar;
        if ((this.g3 != 1 || z2) && qzcVar2 != null && qzcVar2.bot && !str.contains("@")) {
            Locale locale2 = Locale.US;
            str2 = ss6.o(str, "@", n6f.p(qzcVar2)) + " " + obj.replaceFirst("^/[a-zA-Z@\\d_]{1,255}(\\s|$)", "");
        } else {
            StringBuilder l = h50.l(str, " ");
            l.append(obj.replaceFirst("^/[a-zA-Z@\\d_]{1,255}(\\s|$)", ""));
            str2 = l.toString();
        }
        this.J3 = true;
        this.I0.setText(str2);
        uy1 uy1Var2 = this.I0;
        uy1Var2.setSelection(uy1Var2.getText().length());
        this.J3 = false;
        yz1 yz1Var2 = this.R3;
        if (yz1Var2 != null) {
            yz1Var2.p0(this.I0.getText(), true, false);
        }
        if (this.r3 || this.X2 != -1) {
            return;
        }
        u1();
    }

    /* JADX WARN: Code restructure failed: missing block: B:12:0x0056, code lost:
    
        if (((java.lang.Integer) vfa.B(r9.U).f.g(r9.I3, 0)).intValue() > 0) goto L15;
     */
    /* JADX WARN: Removed duplicated region for block: B:23:0x00a4 A[ADDED_TO_REGION] */
    /* JADX WARN: Removed duplicated region for block: B:30:0x00df  */
    /* JADX WARN: Removed duplicated region for block: B:33:? A[RETURN, SYNTHETIC] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void R2() {
        int i;
        int currentTime = ConnectionsManager.getInstance(this.U).getCurrentTime();
        nm.r(this.L0);
        this.L0 = null;
        vub vubVar = this.V2;
        if (vubVar != null && vubVar.slowmode_seconds != 0 && vubVar.slowmode_next_send_date <= currentTime) {
            boolean z = ((Integer) vfa.B(this.U).h.g(this.I3, 0)).intValue() > 0;
            if (!z) {
            }
            if (!pe2.N(gj7.w1(this.V.a).O0(Long.valueOf(this.V2.id))) && !pe2.i0(this.V2)) {
                i = this.V2.slowmode_seconds;
                this.K0 = z ? ConnectionsManager.DEFAULT_DATACENTER_ID : 2147483646;
                if (this.K0 != 0 || i <= 0) {
                    this.K0 = 0;
                } else {
                    String i0 = nm.i0(Math.max(1, i), false);
                    f02 f02Var = this.J0;
                    ((hua) f02Var.c).l(i0, false);
                    f02Var.invalidate();
                    yz1 yz1Var = this.R3;
                    if (yz1Var != null) {
                        yz1Var.D0(f02Var, ((hua) f02Var.c).getText(), false);
                    }
                    hx1 hx1Var = new hx1(this, (byte) 2);
                    this.L0 = hx1Var;
                    nm.i3(hx1Var, 100L);
                }
                if (e()) {
                    Q(true);
                    return;
                }
                return;
            }
            i = 0;
            if (this.K0 != 0) {
            }
            this.K0 = 0;
            if (e()) {
            }
        }
        int i2 = this.K0;
        if (i2 >= 2147483646) {
            if (this.V2 != null) {
                gj7.w1(this.V.a).j3(0, this.V2.id, true);
            }
            i = 0;
            if (this.K0 != 0) {
            }
            this.K0 = 0;
            if (e()) {
            }
        } else {
            i = i2 - currentTime;
            if (this.K0 != 0) {
            }
            this.K0 = 0;
            if (e()) {
            }
        }
    }

    public final void S() {
        if (this.Y0 != null) {
            Point point = nm.q;
            int i = point.x > point.y ? this.q3 : this.p3;
            int M = ((((this.g2 - nm.m) - nm.n) - nm.M(6.0f)) - org.telegram.ui.ActionBar.a.getCurrentActionBarHeight()) - getHeight();
            if (this.J2 == 2) {
                M = Math.min(M, nm.M(175.0f) + i);
            }
            int i2 = this.Y0.getLayoutParams().height;
            if (i2 != M) {
                AnimatorSet animatorSet = this.t4;
                if (animatorSet != null) {
                    animatorSet.cancel();
                    this.t4 = null;
                }
                this.v4 = M;
                byte b = 1;
                byte b2 = 0;
                qy1 qy1Var = this.l4;
                if (i2 > M) {
                    hx1 hx1Var = new hx1(this, b2);
                    this.Y0.setLayerType(2, null);
                    if (this.w) {
                        this.x = hx1Var;
                    } else {
                        AnimatorSet animatorSet2 = new AnimatorSet();
                        l0g l0gVar = this.d9;
                        int i3 = this.v4 - i;
                        if (l0gVar != null) {
                            animatorSet2.playTogether(ValueAnimator.ofInt(-i3), ValueAnimator.ofInt(-(this.v4 - i)));
                        } else {
                            animatorSet2.playTogether(ObjectAnimator.ofInt(this, qy1Var, -i3), ObjectAnimator.ofInt(this.Y0, qy1Var, -(this.v4 - i)));
                            ((ObjectAnimator) animatorSet2.getChildAnimations().get(0)).addUpdateListener(new pw1(this, (byte) 9));
                        }
                        animatorSet2.setDuration(300L);
                        animatorSet2.setInterpolator(h63.f);
                        animatorSet2.addListener(new u5((Object) this, (Object) hx1Var, (byte) 12));
                        this.t4 = animatorSet2;
                        animatorSet2.start();
                    }
                } else {
                    if (this.d9 == null) {
                        this.Y0.getLayoutParams().height = this.v4;
                    }
                    this.e2.requestLayout();
                    uy1 uy1Var = this.I0;
                    if (uy1Var != null) {
                        int selectionStart = uy1Var.getSelectionStart();
                        int selectionEnd = this.I0.getSelectionEnd();
                        uy1 uy1Var2 = this.I0;
                        uy1Var2.setText(uy1Var2.getText());
                        this.I0.setSelection(selectionStart, selectionEnd);
                    }
                    AnimatorSet animatorSet3 = new AnimatorSet();
                    l0g l0gVar2 = this.d9;
                    int i4 = this.v4 - i;
                    if (l0gVar2 != null) {
                        animatorSet3.playTogether(ValueAnimator.ofInt(-i4), ValueAnimator.ofInt(-(this.v4 - i)));
                    } else {
                        animatorSet3.playTogether(ObjectAnimator.ofInt(this, qy1Var, -i4), ObjectAnimator.ofInt(this.Y0, qy1Var, -(this.v4 - i)));
                        ((ObjectAnimator) animatorSet3.getChildAnimations().get(0)).addUpdateListener(new pw1(this, (byte) 10));
                    }
                    animatorSet3.setDuration(300L);
                    animatorSet3.setInterpolator(h63.f);
                    animatorSet3.addListener(new qx1(this, b));
                    this.t4 = animatorSet3;
                    this.Y0.setLayerType(2, null);
                    animatorSet3.start();
                }
                l0g l0gVar3 = this.d9;
                if (l0gVar3 != null) {
                    ((o0g) l0gVar3).h(M);
                }
            }
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:100:0x03e7  */
    /* JADX WARN: Removed duplicated region for block: B:101:0x037b  */
    /* JADX WARN: Removed duplicated region for block: B:102:0x0343  */
    /* JADX WARN: Removed duplicated region for block: B:71:0x0341  */
    /* JADX WARN: Removed duplicated region for block: B:74:0x0350  */
    /* JADX WARN: Removed duplicated region for block: B:77:0x0378  */
    /* JADX WARN: Removed duplicated region for block: B:80:0x03a7  */
    /* JADX WARN: Removed duplicated region for block: B:82:0x03e4  */
    /* JADX WARN: Removed duplicated region for block: B:85:0x03ee  */
    /* JADX WARN: Removed duplicated region for block: B:88:0x0403  */
    /* JADX WARN: Removed duplicated region for block: B:91:0x0410  */
    /* JADX WARN: Removed duplicated region for block: B:95:0x042b  */
    /* JADX WARN: Removed duplicated region for block: B:99:0x040a  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void S0(boolean z) {
        ArrayList arrayList;
        int i;
        uy1 uy1Var;
        ArrayList arrayList2;
        AnimatorSet animatorSet;
        AnimatorSet animatorSet2;
        ar0 ar0Var;
        char c;
        AnimatorSet animatorSet3 = this.m3;
        if (animatorSet3 == null || !animatorSet3.isRunning()) {
            this.q7 = true;
            if (this.M1) {
                b2(true);
            }
            this.U3 = null;
            this.T3 = null;
            this.V3 = null;
            this.W3 = null;
            fy1 fy1Var = this.j1;
            if (fy1Var != null) {
                fy1Var.a(true);
            }
            ay1 ay1Var = this.f1;
            if (ay1Var != null) {
                ay1Var.setVisibility(0);
            }
            rx1 rx1Var = this.U4;
            rx1 rx1Var2 = this.Q4;
            rx1 rx1Var3 = this.S4;
            Property property = View.SCALE_Y;
            Property property2 = View.SCALE_X;
            ux1 ux1Var = this.U0;
            Property property3 = View.ALPHA;
            vx1 vx1Var = this.j2;
            if (z) {
                if (vx1Var != null) {
                    this.n2 = 0.0f;
                    vx1Var.setAlpha(0.0f);
                    vx1Var.setScaleX(0.0f);
                    vx1Var.setScaleY(0.0f);
                }
                this.n = 0.0f;
                this.h = 0.0f;
                E2();
                this.m3 = new AnimatorSet();
                ArrayList arrayList3 = new ArrayList();
                arrayList3.add(ObjectAnimator.ofFloat(ux1Var, rx1Var3, this.E0 ? 0.5f : 1.0f));
                arrayList3.add(ObjectAnimator.ofFloat(ux1Var, rx1Var2, 1.0f));
                arrayList3.add(ObjectAnimator.ofFloat(this.k1, (Property<sa9, Float>) property3, 0.0f));
                arrayList3.add(ObjectAnimator.ofFloat(this.k1, (Property<sa9, Float>) property2, 0.0f));
                arrayList3.add(ObjectAnimator.ofFloat(this.k1, (Property<sa9, Float>) property, 0.0f));
                arrayList3.add(ObjectAnimator.ofFloat(this.i1, (Property<sx1, Float>) property3, 0.0f));
                if (vx1Var != null) {
                    ViewPropertyAnimator viewPropertyAnimator = this.i2;
                    if (viewPropertyAnimator != null) {
                        viewPropertyAnimator.cancel();
                        this.i2 = null;
                    }
                    this.n2 = 1.0f;
                    arrayList3.add(ObjectAnimator.ofFloat(vx1Var, (Property<vx1, Float>) property3, 1.0f));
                    arrayList3.add(ObjectAnimator.ofFloat(vx1Var, (Property<vx1, Float>) property2, 1.0f));
                    arrayList3.add(ObjectAnimator.ofFloat(vx1Var, (Property<vx1, Float>) property, 1.0f));
                }
                arrayList3.add(ObjectAnimator.ofFloat(this.I0, (Property<uy1, Float>) property3, 1.0f));
                arrayList3.add(ObjectAnimator.ofFloat(this.I0, rx1Var, 0.0f));
                l lVar = this.G2;
                if (lVar != null) {
                    arrayList3.add(ObjectAnimator.ofFloat(lVar, (Property<l, Float>) property3, 0.0f));
                    this.G2.h();
                }
                this.m3.playTogether(arrayList3);
                ar0 ar0Var2 = this.p0;
                if (ar0Var2 != null) {
                    ar0Var2.setAlpha(0.0f);
                    this.p0.setScaleY(0.0f);
                    this.p0.setScaleX(0.0f);
                    this.m3.playTogether(ObjectAnimator.ofFloat(this.p0, (Property<ar0, Float>) property3, 1.0f), ObjectAnimator.ofFloat(this.p0, (Property<ar0, Float>) property2, 1.0f), ObjectAnimator.ofFloat(this.p0, (Property<ar0, Float>) property, 1.0f));
                }
                this.m3.setDuration(150L);
                this.m3.addListener(new qx1(this, (byte) 4));
            } else {
                boolean z2 = this.C5;
                sa9 sa9Var = this.k1;
                if (sa9Var != null && !z2) {
                    sa9Var.d();
                }
                AnimatorSet animatorSet4 = new AnimatorSet();
                ArrayList arrayList4 = new ArrayList();
                boolean z3 = this.g1;
                long j = 600;
                Property property4 = View.TRANSLATION_X;
                if (z3) {
                    arrayList4.add(ObjectAnimator.ofFloat(this.j1, (Property<fy1, Float>) property3, 0.0f));
                    arrayList4.add(ObjectAnimator.ofFloat(this.j1, (Property<fy1, Float>) property4, -nm.M(20.0f)));
                    arrayList4.add(ObjectAnimator.ofFloat(this.I0, rx1Var, 0.0f));
                    l lVar2 = this.G2;
                    if (lVar2 != null) {
                        arrayList4.add(ObjectAnimator.ofFloat(lVar2, (Property<l, Float>) property3, 0.0f));
                        this.G2.h();
                    }
                    animatorSet4.playTogether(arrayList4);
                    float f = this.s;
                    uy1 uy1Var2 = this.I0;
                    if (f == 1.0f) {
                        animatorSet4.playTogether(ObjectAnimator.ofFloat(uy1Var2, (Property<uy1, Float>) property3, 1.0f));
                    } else {
                        ObjectAnimator ofFloat = ObjectAnimator.ofFloat(uy1Var2, (Property<uy1, Float>) property3, 1.0f);
                        ofFloat.setStartDelay(750L);
                        ofFloat.setDuration(200L);
                        animatorSet4.playTogether(ofFloat);
                    }
                } else {
                    uy1 uy1Var3 = this.I0;
                    if (uy1Var3 == null || this.s != 1.0f || z2) {
                        this.K = 0.0f;
                        I2();
                        if (z2 && (uy1Var = this.I0) != null) {
                            uy1Var.setAlpha(0.0f);
                        }
                        ObjectAnimator ofFloat2 = ObjectAnimator.ofFloat(this.I0, (Property<uy1, Float>) property3, 1.0f);
                        arrayList = arrayList4;
                        ofFloat2.setStartDelay(z2 ? 600L : 750L);
                        ofFloat2.setDuration(z2 ? 360L : 200L);
                        if (z2) {
                            ofFloat2.setInterpolator(h63.g);
                        }
                        i = 1;
                        animatorSet4.playTogether(ofFloat2);
                    } else {
                        uy1Var3.setAlpha(1.0f);
                        this.K = 0.0f;
                        I2();
                        arrayList = arrayList4;
                        i = 1;
                    }
                    if (z2) {
                        arrayList2 = arrayList;
                    } else {
                        fe9 fe9Var = this.l1;
                        float[] fArr = new float[i];
                        fArr[0] = 0.0f;
                        ObjectAnimator ofFloat3 = ObjectAnimator.ofFloat(fe9Var, (Property<fe9, Float>) property3, fArr);
                        arrayList2 = arrayList;
                        arrayList2.add(ofFloat3);
                        fe9 fe9Var2 = this.l1;
                        float[] fArr2 = new float[i];
                        fArr2[0] = -nm.M(20.0f);
                        arrayList2.add(ObjectAnimator.ofFloat(fe9Var2, (Property<fe9, Float>) property4, fArr2));
                    }
                    l lVar3 = this.G2;
                    if (lVar3 != null) {
                        float[] fArr3 = new float[i];
                        fArr3[0] = 0.0f;
                        arrayList2.add(ObjectAnimator.ofFloat(lVar3, (Property<l, Float>) property3, fArr3));
                        this.G2.h();
                    }
                    animatorSet4.playTogether(arrayList2);
                }
                animatorSet4.setDuration(200L);
                if (z2) {
                    this.I = 0.0f;
                    this.W8 = Math.max(this.W8, SystemClock.uptimeMillis() + 270);
                    if (vx1Var != null) {
                        ViewPropertyAnimator viewPropertyAnimator2 = this.i2;
                        if (viewPropertyAnimator2 != null) {
                            viewPropertyAnimator2.cancel();
                            this.i2 = null;
                        }
                        this.n2 = 0.0f;
                        vx1Var.setAlpha(0.0f);
                    }
                    z2();
                    nm.i3(new lw1(this, (byte) 8), 260L);
                } else if (vx1Var != null) {
                    ViewPropertyAnimator viewPropertyAnimator3 = this.i2;
                    if (viewPropertyAnimator3 != null) {
                        viewPropertyAnimator3.cancel();
                        this.i2 = null;
                    }
                    this.n2 = 0.0f;
                    vx1Var.setAlpha(0.0f);
                    vx1Var.setScaleX(0.0f);
                    vx1Var.setScaleY(0.0f);
                    animatorSet = new AnimatorSet();
                    this.n2 = 1.0f;
                    animatorSet.playTogether(ObjectAnimator.ofFloat(vx1Var, (Property<vx1, Float>) property3, 1.0f), ObjectAnimator.ofFloat(vx1Var, (Property<vx1, Float>) property2, 1.0f), ObjectAnimator.ofFloat(vx1Var, (Property<vx1, Float>) property, 1.0f));
                    animatorSet.setDuration(150L);
                    this.n = 0.0f;
                    this.h = !z2 ? 0.6f : 0.0f;
                    E2();
                    AnimatorSet animatorSet5 = new AnimatorSet();
                    float f2 = z2 ? 0.6f : 0.0f;
                    animatorSet2 = animatorSet;
                    animatorSet5.playTogether(ObjectAnimator.ofFloat(this.k1, (Property<sa9, Float>) property3, 0.0f), ObjectAnimator.ofFloat(this.k1, (Property<sa9, Float>) property2, f2), ObjectAnimator.ofFloat(this.k1, (Property<sa9, Float>) property, f2), ObjectAnimator.ofFloat(ux1Var, rx1Var3, !this.E0 ? 0.5f : 1.0f), ObjectAnimator.ofFloat(ux1Var, rx1Var2, 1.0f));
                    ar0Var = this.p0;
                    if (ar0Var != null) {
                        ar0Var.setAlpha(0.0f);
                        this.p0.setScaleY(0.0f);
                        this.p0.setScaleX(0.0f);
                        animatorSet5.playTogether(ObjectAnimator.ofFloat(this.p0, (Property<ar0, Float>) property3, 1.0f), ObjectAnimator.ofFloat(this.p0, (Property<ar0, Float>) property2, 1.0f), ObjectAnimator.ofFloat(this.p0, (Property<ar0, Float>) property, 1.0f));
                    }
                    animatorSet5.setDuration(!z2 ? 260L : 150L);
                    if (z2) {
                        animatorSet5.setInterpolator(h63.g);
                        j = 0;
                    }
                    animatorSet5.setStartDelay(j);
                    AnimatorSet animatorSet6 = new AnimatorSet();
                    this.m3 = animatorSet6;
                    if (z2) {
                        c = 0;
                    } else {
                        this.E5 = animatorSet5;
                        c = 0;
                        this.F5 = false;
                    }
                    if (animatorSet2 == null) {
                        if (z2) {
                            Animator[] animatorArr = new Animator[2];
                            animatorArr[c] = animatorSet4;
                            animatorArr[1] = animatorSet2;
                            animatorSet6.playTogether(animatorArr);
                        } else {
                            Animator[] animatorArr2 = new Animator[3];
                            animatorArr2[c] = animatorSet4;
                            animatorArr2[1] = animatorSet2;
                            animatorArr2[2] = animatorSet5;
                            animatorSet6.playTogether(animatorArr2);
                        }
                    } else if (z2) {
                        Animator[] animatorArr3 = new Animator[1];
                        animatorArr3[c] = animatorSet4;
                        animatorSet6.playTogether(animatorArr3);
                    } else {
                        Animator[] animatorArr4 = new Animator[2];
                        animatorArr4[c] = animatorSet4;
                        animatorArr4[1] = animatorSet5;
                        animatorSet6.playTogether(animatorArr4);
                    }
                    this.m3.addListener(new f(this));
                }
                animatorSet = null;
                this.n = 0.0f;
                this.h = !z2 ? 0.6f : 0.0f;
                E2();
                AnimatorSet animatorSet52 = new AnimatorSet();
                if (z2) {
                }
                animatorSet2 = animatorSet;
                animatorSet52.playTogether(ObjectAnimator.ofFloat(this.k1, (Property<sa9, Float>) property3, 0.0f), ObjectAnimator.ofFloat(this.k1, (Property<sa9, Float>) property2, f2), ObjectAnimator.ofFloat(this.k1, (Property<sa9, Float>) property, f2), ObjectAnimator.ofFloat(ux1Var, rx1Var3, !this.E0 ? 0.5f : 1.0f), ObjectAnimator.ofFloat(ux1Var, rx1Var2, 1.0f));
                ar0Var = this.p0;
                if (ar0Var != null) {
                }
                animatorSet52.setDuration(!z2 ? 260L : 150L);
                if (z2) {
                }
                animatorSet52.setStartDelay(j);
                AnimatorSet animatorSet62 = new AnimatorSet();
                this.m3 = animatorSet62;
                if (z2) {
                }
                if (animatorSet2 == null) {
                }
                this.m3.addListener(new f(this));
            }
            AnimatorSet animatorSet7 = this.m3;
            if (animatorSet7 != null) {
                animatorSet7.start();
            }
            l lVar4 = this.G2;
            if (lVar4 != null) {
                lVar4.invalidate();
            }
        }
    }

    public final void S1(int i, long j) {
        this.I3 = j;
        nm.h3(new hx1(this, (byte) 4));
        if (this.U != i) {
            this.C4.e();
            yv7 f = yv7.f(this.U);
            int i2 = yv7.n2;
            f.n(this, i2);
            yv7 f2 = yv7.f(this.U);
            int i3 = yv7.q2;
            f2.n(this, i3);
            yv7 f3 = yv7.f(this.U);
            int i4 = yv7.r2;
            f3.n(this, i4);
            yv7 f4 = yv7.f(this.U);
            int i5 = yv7.o2;
            f4.n(this, i5);
            yv7 f5 = yv7.f(this.U);
            int i6 = yv7.d6;
            f5.n(this, i6);
            yv7 f6 = yv7.f(this.U);
            int i7 = yv7.g4;
            f6.n(this, i7);
            yv7 f7 = yv7.f(this.U);
            int i8 = yv7.p2;
            f7.n(this, i8);
            yv7 f8 = yv7.f(this.U);
            int i9 = yv7.m2;
            f8.n(this, i9);
            yv7 f9 = yv7.f(this.U);
            int i10 = yv7.s;
            f9.n(this, i10);
            yv7 f10 = yv7.f(this.U);
            int i11 = yv7.t2;
            f10.n(this, i11);
            yv7 f11 = yv7.f(this.U);
            int i12 = yv7.v2;
            f11.n(this, i12);
            yv7 f12 = yv7.f(this.U);
            int i13 = yv7.g2;
            f12.n(this, i13);
            yv7 f13 = yv7.f(this.U);
            int i14 = yv7.B0;
            f13.n(this, i14);
            yv7 f14 = yv7.f(this.U);
            int i15 = yv7.K;
            f14.n(this, i15);
            yv7 f15 = yv7.f(this.U);
            int i16 = yv7.p1;
            f15.n(this, i16);
            yv7 f16 = yv7.f(this.U);
            int i17 = yv7.u2;
            f16.n(this, i17);
            yv7 f17 = yv7.f(this.U);
            int i18 = yv7.U2;
            f17.n(this, i18);
            yv7 f18 = yv7.f(this.U);
            int i19 = yv7.b3;
            f18.n(this, i19);
            yv7 f19 = yv7.f(this.U);
            int i20 = yv7.o5;
            f19.n(this, i20);
            yv7 f20 = yv7.f(this.U);
            int i21 = yv7.W3;
            f20.n(this, i21);
            this.U = i;
            this.V = j5.a(i);
            yv7.f(this.U).b(this, i2);
            yv7.f(this.U).b(this, i3);
            yv7.f(this.U).b(this, i4);
            yv7.f(this.U).b(this, i5);
            yv7.f(this.U).b(this, i6);
            yv7.f(this.U).b(this, i7);
            yv7.f(this.U).b(this, i8);
            yv7.f(this.U).b(this, i9);
            yv7.f(this.U).b(this, i10);
            yv7.f(this.U).b(this, i11);
            yv7.f(this.U).b(this, i12);
            yv7.f(this.U).b(this, i13);
            yv7.f(this.U).b(this, i14);
            yv7.f(this.U).b(this, i15);
            yv7.f(this.U).b(this, i16);
            yv7.f(this.U).b(this, i17);
            yv7.f(this.U).b(this, i18);
            yv7.f(this.U).b(this, i19);
            yv7.f(this.U).b(this, i20);
            yv7.f(this.U).b(this, i21);
        }
        this.D0 = true;
        if (fj3.y(this.I3)) {
            this.D0 = pe2.q(gj7.w1(this.V.a).O0(Long.valueOf(-this.I3)));
        }
        N2(false);
        H2(false);
        w2();
        P();
        L();
        F2(false);
        if (this.I0 != null) {
            yv1 yv1Var = this.H3;
            O2(yv1Var != null && yv1Var.getFragmentBeginToShow());
        }
    }

    public final void S2() {
        cy1 cy1Var = this.N0;
        if (cy1Var == null) {
            return;
        }
        boolean z = this.M1 && this.W1 && !this.x3 && !B1();
        lw1 lw1Var = this.e6;
        nm.r(lw1Var);
        if (z) {
            nm.i3(lw1Var, 250L);
        } else {
            cy1Var.setIconDimmed(false);
        }
    }

    public final void T() {
        this.k9 = E(true);
        u0();
        float E = E(false);
        if (this.j9 != E) {
            this.j9 = E;
            l1(E);
        }
    }

    public final void T0() {
        G1();
        this.U3 = null;
        this.T3 = null;
        this.V3 = null;
        this.W3 = null;
        fy1 fy1Var = this.j1;
        if (fy1Var != null) {
            fy1Var.a(true);
        }
        fe9 fe9Var = this.l1;
        if (fe9Var != null) {
            fe9Var.setAlpha(1.0f);
            this.l1.setTranslationX(0.0f);
        }
        fy1 fy1Var2 = this.j1;
        if (fy1Var2 != null) {
            fy1Var2.setAlpha(1.0f);
            this.j1.setTranslationX(0.0f);
        }
        uy1 uy1Var = this.I0;
        if (uy1Var != null) {
            uy1Var.setAlpha(1.0f);
            this.K = 0.0f;
            I2();
            this.I0.requestFocus();
        }
        sx1 sx1Var = this.i1;
        if (sx1Var != null) {
            sx1Var.setVisibility(8);
        }
        d1();
    }

    /* JADX WARN: Removed duplicated region for block: B:21:0x00d6  */
    /* JADX WARN: Removed duplicated region for block: B:23:0x00f9  */
    /* JADX WARN: Removed duplicated region for block: B:46:0x0162  */
    /* JADX WARN: Removed duplicated region for block: B:49:0x0182  */
    /* JADX WARN: Removed duplicated region for block: B:52:0x018c  */
    /* JADX WARN: Removed duplicated region for block: B:55:0x01a3  */
    /* JADX WARN: Removed duplicated region for block: B:58:0x01ca  */
    /* JADX WARN: Removed duplicated region for block: B:61:0x01df  */
    /* JADX WARN: Removed duplicated region for block: B:65:0x01b2  */
    /* JADX WARN: Removed duplicated region for block: B:66:0x0171  */
    /* JADX WARN: Removed duplicated region for block: B:76:0x0123  */
    /* JADX WARN: Removed duplicated region for block: B:77:0x00e7  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void T1(xa7 xa7Var, ra7 ra7Var, boolean z) {
        float f;
        float f2;
        int i;
        sx1 sx1Var;
        CharSequence charSequence;
        CharSequence charSequence2;
        int i2;
        uy1 uy1Var;
        uy1 uy1Var2;
        sx1 sx1Var2;
        boolean z2;
        dy1 dy1Var;
        if (this.T3 == null && this.W3 == null && this.R2 != xa7Var) {
            e0();
            byte b = 1;
            boolean z3 = this.R2 != null;
            this.R2 = xa7Var;
            this.S2 = z;
            sx1 sx1Var3 = this.s2;
            oje ojeVar = this.h2;
            ImageView imageView = this.T0;
            vx1 vx1Var = this.j2;
            a aVar = this.d1;
            if (xa7Var != null) {
                this.F8 = ra7Var != null ? ra7Var.j : xa7Var.k.invert_media;
                b0(false);
                this.x2.setOnClickListener(new tw1(this, (byte) 21));
                if (this.R2.E5()) {
                    long j = this.o5;
                    if (j > 0) {
                        this.x2.i(1, j, true);
                        this.x2.setLayoutParams(nqh.e(44, 44, 85));
                        this.x2.requestLayout();
                        sx1Var = sx1Var3;
                        this.x2.setOnLongClickListener(new r(this, xa7Var, ra7Var, b));
                        this.x2.setVisibility(0);
                        this.x2.setScaleX(0.1f);
                        this.x2.setScaleY(0.1f);
                        this.x2.setAlpha(0.0f);
                        this.x2.animate().alpha(1.0f).scaleX(1.0f).scaleY(1.0f).setDuration(150L).setInterpolator(h63.f).start();
                        j5 j5Var = this.V;
                        if (z) {
                            this.g0 = gj7.w1(j5Var.a).x1();
                            charSequence = this.R2.v;
                        } else {
                            this.g0 = gj7.w1(j5Var.a).J0();
                            charSequence = this.R2.z;
                        }
                        if (charSequence == null) {
                            uy1 uy1Var3 = this.I0;
                            TextPaint paint = uy1Var3 != null ? uy1Var3.getPaint() : null;
                            if (paint == null) {
                                paint = new TextPaint();
                                paint.setTextSize(nm.M(18.0f));
                            }
                            charSequence2 = s(this.R2.k.entities, charSequence, paint.getFontMetricsInt());
                        } else {
                            charSequence2 = "";
                        }
                        if (this.N2 == null && !z3) {
                            uy1 uy1Var4 = this.I0;
                            this.N2 = (uy1Var4 != null || uy1Var4.length() <= 0) ? null : this.I0.getText();
                            this.O2 = this.Q3;
                        }
                        xa7 xa7Var2 = this.R2;
                        TLRPC.MessageMedia messageMedia = xa7Var2.k.media;
                        this.Q3 = ((messageMedia instanceof TLRPC.TL_messageMediaWebPage) || !messageMedia.manual) && ((i2 = xa7Var2.D) == 0 || i2 == 19);
                        if (this.r3) {
                            nj1 nj1Var = new nj1(this, charSequence2, (byte) 29);
                            this.d0 = nj1Var;
                            nm.i3(nj1Var, 200L);
                        } else {
                            nj1 nj1Var2 = this.d0;
                            if (nj1Var2 != null) {
                                nm.r(nj1Var2);
                                this.d0 = null;
                            }
                            setFieldText(charSequence2);
                        }
                        uy1Var = this.I0;
                        if (uy1Var != null) {
                            uy1Var.requestFocus();
                        }
                        u1();
                        uy1Var2 = this.I0;
                        if (uy1Var2 != null) {
                            FrameLayout.LayoutParams layoutParams = (FrameLayout.LayoutParams) uy1Var2.getLayoutParams();
                            layoutParams.rightMargin = nm.M(4.0f);
                            this.I0.setLayoutParams(layoutParams);
                        }
                        sx1Var2 = this.i1;
                        if (sx1Var2 == null) {
                            FrameLayout.LayoutParams layoutParams2 = (FrameLayout.LayoutParams) sx1Var2.getLayoutParams();
                            z2 = false;
                            layoutParams2.rightMargin = 0;
                            this.i1.setLayoutParams(layoutParams2);
                        } else {
                            z2 = false;
                        }
                        getSendButtonInternal().setVisibility(8);
                        setSlowModeButtonVisible(z2);
                        imageView.setVisibility(8);
                        aVar.setVisibility(8);
                        ojeVar.setVisibility(8);
                        if (vx1Var != null) {
                            this.n2 = 0.0f;
                            vx1Var.setAlpha(0.0f);
                            vx1Var.setScaleX(0.5f);
                            vx1Var.setScaleY(0.5f);
                        }
                        sx1Var.setVisibility(8);
                        dy1Var = this.B2;
                        if (dy1Var != null) {
                            dy1Var.setVisibility(8);
                        }
                    }
                }
                sx1Var = sx1Var3;
                this.x2.i(1, 0L, true);
                this.x2.setLayoutParams(nqh.e(44, 44, 85));
                this.x2.requestLayout();
                this.x2.setOnLongClickListener(new r(this, xa7Var, ra7Var, b));
                this.x2.setVisibility(0);
                this.x2.setScaleX(0.1f);
                this.x2.setScaleY(0.1f);
                this.x2.setAlpha(0.0f);
                this.x2.animate().alpha(1.0f).scaleX(1.0f).scaleY(1.0f).setDuration(150L).setInterpolator(h63.f).start();
                j5 j5Var2 = this.V;
                if (z) {
                }
                if (charSequence == null) {
                }
                if (this.N2 == null) {
                    uy1 uy1Var42 = this.I0;
                    this.N2 = (uy1Var42 != null || uy1Var42.length() <= 0) ? null : this.I0.getText();
                    this.O2 = this.Q3;
                }
                xa7 xa7Var22 = this.R2;
                TLRPC.MessageMedia messageMedia2 = xa7Var22.k.media;
                this.Q3 = ((messageMedia2 instanceof TLRPC.TL_messageMediaWebPage) || !messageMedia2.manual) && ((i2 = xa7Var22.D) == 0 || i2 == 19);
                if (this.r3) {
                }
                uy1Var = this.I0;
                if (uy1Var != null) {
                }
                u1();
                uy1Var2 = this.I0;
                if (uy1Var2 != null) {
                }
                sx1Var2 = this.i1;
                if (sx1Var2 == null) {
                }
                getSendButtonInternal().setVisibility(8);
                setSlowModeButtonVisible(z2);
                imageView.setVisibility(8);
                aVar.setVisibility(8);
                ojeVar.setVisibility(8);
                if (vx1Var != null) {
                }
                sx1Var.setVisibility(8);
                dy1Var = this.B2;
                if (dy1Var != null) {
                }
            } else {
                nj1 nj1Var3 = this.d0;
                if (nj1Var3 != null) {
                    nm.r(nj1Var3);
                    this.d0 = null;
                }
                cy1 cy1Var = this.x2;
                if (cy1Var != null) {
                    cy1Var.setVisibility(8);
                }
                this.g0 = -1;
                this.R3.h();
                sx1Var3.setVisibility(0);
                imageView.setScaleX(0.1f);
                imageView.setScaleY(0.1f);
                imageView.setAlpha(0.0f);
                imageView.setVisibility(8);
                int i3 = this.K0;
                f02 f02Var = this.J0;
                if (i3 <= 0 || e()) {
                    getSendButtonInternal().setScaleX(0.1f);
                    getSendButtonInternal().setScaleY(0.1f);
                    getSendButtonInternal().setAlpha(0.0f);
                    getSendButtonInternal().setVisibility(8);
                    f02Var.setScaleX(0.1f);
                    f02Var.setScaleY(0.1f);
                    f02Var.setAlpha(0.0f);
                    setSlowModeButtonVisible(false);
                    f = 1.0f;
                    ojeVar.setScaleX(1.0f);
                    this.I = 1.0f;
                    z2();
                    ojeVar.setVisibility(0);
                    if (vx1Var != null) {
                        this.n2 = 1.0f;
                        vx1Var.setAlpha(1.0f);
                        vx1Var.setScaleX(1.0f);
                        vx1Var.setScaleY(1.0f);
                    }
                    aVar.setScaleX(1.0f);
                    aVar.setScaleY(1.0f);
                    aVar.setAlpha(1.0f);
                    aVar.setVisibility(0);
                } else {
                    if (this.K0 == Integer.MAX_VALUE) {
                        getSendButtonInternal().setScaleX(1.0f);
                        getSendButtonInternal().setScaleY(1.0f);
                        getSendButtonInternal().setAlpha(1.0f);
                        getSendButtonInternal().setVisibility(0);
                        f02Var.setScaleX(0.1f);
                        f02Var.setScaleY(0.1f);
                        f2 = 0.0f;
                        f02Var.setAlpha(0.0f);
                        setSlowModeButtonVisible(false);
                        i = 8;
                    } else {
                        f2 = 0.0f;
                        getSendButtonInternal().setScaleX(0.1f);
                        getSendButtonInternal().setScaleY(0.1f);
                        getSendButtonInternal().setAlpha(0.0f);
                        i = 8;
                        getSendButtonInternal().setVisibility(8);
                        f02Var.setScaleX(1.0f);
                        f02Var.setScaleY(1.0f);
                        f02Var.setAlpha(1.0f);
                        setSlowModeButtonVisible(true);
                    }
                    ojeVar.setScaleX(0.01f);
                    this.I = f2;
                    z2();
                    ojeVar.setVisibility(i);
                    if (vx1Var != null) {
                        this.n2 = f2;
                        vx1Var.setAlpha(f2);
                        vx1Var.setScaleX(0.5f);
                        vx1Var.setScaleY(0.5f);
                    }
                    aVar.setScaleX(0.1f);
                    aVar.setScaleY(0.1f);
                    aVar.setAlpha(f2);
                    aVar.setVisibility(i);
                    f = 1.0f;
                }
                j0();
                dy1 dy1Var2 = this.B2;
                if (dy1Var2 != null && dy1Var2.getTag() != null) {
                    this.B2.setScaleX(f);
                    this.B2.setScaleY(f);
                    this.B2.setAlpha(f);
                    this.B2.setVisibility(0);
                }
                yv1 yv1Var = this.H3;
                if (yv1Var != null) {
                    yv1Var.M5 = null;
                    yv1Var.d6 = null;
                    bb7 bb7Var = yv1Var.C5;
                    if (bb7Var != null) {
                        bb7Var.e(this.U, null, "", null, null, null);
                    }
                    this.P3 = null;
                    this.Q3 = true;
                    yv1Var.L6();
                }
                e0();
                uy1 uy1Var5 = this.I0;
                if (uy1Var5 != null) {
                    uy1Var5.setText(this.N2);
                    uy1 uy1Var6 = this.I0;
                    uy1Var6.setSelection(uy1Var6.length());
                }
                this.N2 = null;
                this.Q3 = this.O2;
                if (getVisibility() == 0) {
                    this.R3.r1();
                }
                G2(1);
            }
            F2(true);
            O2(true);
            D2();
            M2();
        }
    }

    public final void T2(boolean z) {
        h63 h63Var;
        float f;
        char c;
        float f2;
        float f3;
        float f4;
        l lVar;
        if (z == this.H7 && this.G7) {
            return;
        }
        if (z && !this.G7) {
            if (!c3(true)) {
                return;
            }
            this.G7 = true;
            this.M7 = 1.0f;
            m3(true);
            ValueAnimator valueAnimator = this.R7;
            if (valueAnimator != null) {
                valueAnimator.cancel();
            }
            tb2 I0 = I0();
            if (I0 != null) {
                I0.setInputBubbleExtraAlpha(0.0f);
            }
            cy1 cy1Var = this.N0;
            if (cy1Var != null) {
                cy1Var.invalidate();
            }
        }
        if (this.G7) {
            this.H7 = z;
            if (!z && (lVar = this.G2) != null) {
                lVar.h();
            }
            if (z) {
                h63Var = h63.g;
                f = 1.0f;
            } else {
                h63Var = h63.h;
                f = 0.0f;
            }
            LinearLayout linearLayout = this.d;
            if (linearLayout != null) {
                ViewPropertyAnimator startDelay = linearLayout.animate().alpha(z ? 0.0f : 1.0f).setStartDelay(z ? 0L : 110L);
                c = 1;
                f2 = f;
                startDelay.setDuration(z ? 80L : 180L).setInterpolator(h63Var).start();
            } else {
                c = 1;
                f2 = f;
            }
            SlideTextView slideTextView = this.c2;
            if (slideTextView != null) {
                slideTextView.animate().alpha(z ? 0.0f : 1.0f).setStartDelay(z ? 0L : 110L).setDuration(z ? 80L : 180L).setInterpolator(h63Var).start();
            }
            byte b = 3;
            byte b2 = 2;
            byte b3 = 4;
            if (!z) {
                float f5 = f2;
                this.N7 = i3(this.N7, this.I7, f5, 0.3f, 0.06f, new pw1(this, b2));
                this.S7 = AnimationUtils.currentAnimationTimeMillis();
                this.O7 = i3(this.O7, this.J7, f5, 0.4f, 0.06f, new pw1(this, b));
                ValueAnimator valueAnimator2 = this.P7;
                float f6 = this.K7;
                if (z) {
                    f3 = 0.44f;
                    f4 = 0.22f;
                } else {
                    f3 = 0.38f;
                    f4 = 0.1f;
                }
                this.P7 = i3(valueAnimator2, f6, f5, f3, f4, new pw1(this, b3));
                ValueAnimator i3 = i3(this.Q7, this.L7, f5, 0.46f, 0.2f, new pw1(this, (byte) 5));
                this.Q7 = i3;
                if (z) {
                    return;
                }
                i3.addListener(new qx1(this, (byte) 13));
                return;
            }
            this.S7 = AnimationUtils.currentAnimationTimeMillis();
            ValueAnimator valueAnimator3 = this.N7;
            ValueAnimator valueAnimator4 = this.O7;
            ValueAnimator valueAnimator5 = this.P7;
            ValueAnimator valueAnimator6 = this.Q7;
            ValueAnimator[] valueAnimatorArr = new ValueAnimator[4];
            valueAnimatorArr[0] = valueAnimator3;
            valueAnimatorArr[c] = valueAnimator4;
            valueAnimatorArr[2] = valueAnimator5;
            valueAnimatorArr[3] = valueAnimator6;
            for (int i = 0; i < 4; i++) {
                ValueAnimator valueAnimator7 = valueAnimatorArr[i];
                if (valueAnimator7 != null) {
                    valueAnimator7.cancel();
                }
            }
            this.Q7 = null;
            this.P7 = null;
            this.O7 = null;
            float f7 = this.I7;
            float f8 = this.J7;
            float f9 = this.K7;
            float f10 = this.L7;
            ValueAnimator ofFloat = ValueAnimator.ofFloat(0.0f, 1.0f);
            ofFloat.addUpdateListener(new qw1(this, f7, f8, f9, f10, (byte) 0));
            ofFloat.setDuration(360L);
            ofFloat.setInterpolator(z9);
            ofFloat.start();
            this.N7 = ofFloat;
        }
    }

    public final void U() {
        float f = this.g9.e;
        if (this.y2 != null) {
            float measuredHeight = getMeasuredHeight() - this.f9.f;
            this.y2.setTranslationY(measuredHeight - (r4.getMeasuredHeight() * f));
            this.y2.setVisibility(f > 0.0f ? 0 : 8);
        }
        boolean z = f > 0.0f;
        if (this.h7 != z) {
            sx1 sx1Var = this.r2;
            FrameLayout.LayoutParams layoutParams = (FrameLayout.LayoutParams) sx1Var.getLayoutParams();
            int i = z ? this.y2.getLayoutParams().height : 0;
            layoutParams.topMargin = i;
            layoutParams.topMargin = nm.M(9.0f) + i;
            sx1Var.setLayoutParams(layoutParams);
            this.h7 = z;
            setMinimumHeight(nm.M(44.0f) + (z ? this.y2.getLayoutParams().height : 0));
            if (this.r4) {
                if (this.J2 == 0) {
                    g2(false, true, false, true);
                } else {
                    S();
                }
            }
        }
    }

    public void U0(boolean z) {
        if (this.y2 == null || !this.X3) {
            return;
        }
        hx1 hx1Var = this.c0;
        if (hx1Var != null) {
            nm.r(hx1Var);
        }
        this.X3 = false;
        this.Y3 = false;
        if (this.Z3) {
            this.g9.a(false, z);
        }
    }

    public final void U1(boolean z, boolean z2) {
        k02 k02Var;
        uy1 uy1Var;
        sx1 sx1Var;
        ux1 ux1Var = this.U0;
        if (ux1Var != null) {
            if (this.o3 || ((sx1Var = this.i1) != null && sx1Var.getVisibility() == 0)) {
                this.h = 0.0f;
                this.n = 0.0f;
                E2();
                z2 = false;
            }
            k02 k02Var2 = k02.f;
            k02 k02Var3 = k02.e;
            if (!z || this.X2 != 0) {
                oz1 oz1Var = this.Y0;
                int i = oz1Var == null ? gj7.f1().getInt("selected_page", 0) : oz1Var.getCurrentPage();
                k02Var = (i == 0 || !((this.B3 || this.C3) && ((uy1Var = this.I0) == null || TextUtils.isEmpty(uy1Var.getText())))) ? k02Var3 : i == 1 ? k02.c : k02Var2;
            } else if (!this.D0) {
                return;
            } else {
                k02Var = k02.d;
            }
            if (!this.D0 && k02Var == k02Var3) {
                k02Var3 = k02Var2;
            } else if (this.b || k02Var == k02Var3) {
                k02Var3 = k02Var;
            }
            ux1Var.j(k02Var3, z2);
            if (k02Var3 == k02Var2 && this.Y0 == null) {
                sy6.e0(this.U).Z0(true, true, false, 0);
                ArrayList arrayList = gj7.w1(this.U).D3;
                int min = Math.min(10, arrayList.size());
                for (int i2 = 0; i2 < min; i2++) {
                    nz3.k((CharSequence) arrayList.get(i2));
                }
            }
        }
    }

    public final void U2() {
        tb2 I0 = I0();
        boolean z = nm.B(M0(aje.X5)) < 0.5f;
        boolean z2 = s9 > 0.0f;
        in0[] in0VarArr = {I0 != null ? I0.r : null, this.V7, null};
        for (int i = 0; i < 3; i++) {
            in0 in0Var = in0VarArr[i];
            if (in0Var != null) {
                an0 an0Var = in0Var.w;
                if (z2 && an0Var != null && !(an0Var instanceof i02)) {
                    in0Var.q(new i02(an0Var, z));
                } else if (!z2 && (an0Var instanceof i02)) {
                    in0Var.q(((i02) an0Var).a);
                }
                in0Var.updateColors();
            }
        }
        if (I0 != null) {
            I0.invalidate();
        }
        l lVar = this.G2;
        if (lVar != null) {
            lVar.invalidate();
        }
        invalidate();
    }

    public final void V() {
        yv1 yv1Var = this.H3;
        if (yv1Var != null) {
            sy6.e0(this.U).W1(yv1Var.a(), yv1Var.U5(yv1Var.K5), "", null, null, null, null, 0L, false, true, null);
        }
        setRichDraftPreview(null);
    }

    public final boolean V0() {
        return this.I3 > 0 && nc.c(this.U).f(this.I3);
    }

    public final void V1() {
        AccessibilityManager accessibilityManager = (AccessibilityManager) this.G3.getSystemService("accessibility");
        if (this.I0 == null || accessibilityManager.isTouchExplorationEnabled()) {
            return;
        }
        try {
            this.I0.requestFocus();
        } catch (Exception e) {
            tg4.g(e, true);
        }
    }

    public final boolean V2() {
        return this.J7 >= 0.999f && this.K7 >= 0.999f;
    }

    public final void W() {
        nm.x1(this.I0);
    }

    public final boolean W0() {
        uc ucVar = this.j7;
        return ucVar != null && ucVar.getVisibility() == 0;
    }

    public final void W1(CharSequence charSequence, boolean z) {
        uy1 uy1Var = this.I0;
        if (uy1Var != null) {
            this.J3 = true;
            uy1Var.setText(charSequence);
            this.I0.g(true);
            uy1 uy1Var2 = this.I0;
            uy1Var2.setSelection(uy1Var2.getText().length());
            this.J3 = false;
            yz1 yz1Var = this.R3;
            if (yz1Var != null) {
                yz1Var.p0(this.I0.getText(), true, z);
            }
        }
    }

    public final float W2() {
        return this.v8 ? h63.g.getInterpolation(Math.min(1.0f, (1.0f - this.M7) * 1.6f)) : Math.min(1.0f, (1.0f - this.M7) * 3.0f);
    }

    public final void X() {
        if (this.p2 != null) {
            return;
        }
        vx1 vx1Var = new vx1(this, getContext(), (byte) 2);
        this.p2 = vx1Var;
        fj9 fj9Var = new fj9(getContext());
        this.M2 = fj9Var;
        vx1Var.setImageDrawable(fj9Var);
        vx1 vx1Var2 = this.p2;
        int i = aje.Fl;
        PorterDuff.Mode mode = PorterDuff.Mode.MULTIPLY;
        wie wieVar = this.N4;
        cke.s(vx1Var2, i, wieVar, mode);
        this.M2.a(R.drawable.input_bot2, false);
        this.p2.setScaleType(ImageView.ScaleType.CENTER);
        vx1 vx1Var3 = this.p2;
        int i2 = aje.c6;
        cke.R(vx1Var3, aje.d0(M0(i2), 1, -1), null, cke.M(i2), wieVar);
        this.p2.setVisibility(8);
        nm.Y3(this.p2, false, 0.1f, true, false);
        if (this.J8 && aje.h1(wieVar)) {
            Z1(this.p2, true, this.H8);
        }
        this.h2.addView(this.p2, 0, nqh.o(44, 44));
        this.p2.setOnClickListener(new tw1(this, (byte) 18));
    }

    /* JADX WARN: Code restructure failed: missing block: B:14:0x0047, code lost:
    
        if ((r3.getLineRight(0) + r0) >= ((r5.getWidth() - r5.getPaddingLeft()) - r5.getPaddingRight())) goto L18;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final boolean X0() {
        if (!W0()) {
            uy1 uy1Var = this.I0;
            if (uy1Var != null) {
                if (TextUtils.isEmpty(uy1Var.getCaption())) {
                    uy1 uy1Var2 = this.I0;
                    int M = nm.M(44.0f);
                    Layout layout = uy1Var2.getLayout();
                    if (layout != null) {
                        if (layout.getLineCount() > 0) {
                            if (layout.getLineCount() <= 1) {
                            }
                        }
                    }
                }
                return true;
            }
            if (ki6.a0) {
                return true;
            }
        }
        return false;
    }

    public final void X1(boolean z, boolean z2) {
        this.z3 = z;
        Q(z2);
    }

    public final void X2(Canvas canvas, RectF rectF, float f, float f2) {
        int M0 = M0(aje.Je);
        Paint paint = this.b8;
        paint.setColor(M0);
        int i = (int) (f2 * 255.0f);
        paint.setAlpha(i);
        float min = Math.min(rectF.width(), rectF.height()) / 2.0f;
        canvas.drawRoundRect(rectF, min, min, paint);
        Drawable drawable = this.e8;
        if (drawable == null) {
            drawable = getResources().getDrawable(R.drawable.send_plane_24).mutate();
            this.e8 = drawable;
        }
        drawable.setColorFilter(new PorterDuffColorFilter(-1, PorterDuff.Mode.SRC_IN));
        float intrinsicWidth = (this.e8.getIntrinsicWidth() * f) / 2.0f;
        float intrinsicHeight = (this.e8.getIntrinsicHeight() * f) / 2.0f;
        this.e8.setBounds((int) (rectF.centerX() - intrinsicWidth), (int) (rectF.centerY() - intrinsicHeight), (int) (rectF.centerX() + intrinsicWidth), (int) (rectF.centerY() + intrinsicHeight));
        this.e8.setAlpha(i);
        this.e8.draw(canvas);
    }

    public final void Y() {
        if (this.p0 == null) {
            ar0 ar0Var = new ar0(getContext());
            this.p0 = ar0Var;
            ar0Var.setOnClickListener(new tw1(this, (byte) 9));
            this.q2.addView(this.p0, nqh.d(-2, 32.0f, 83, 8.0f, 6.0f, 8.0f, 6.0f));
            nm.Y3(this.p0, false, 1.0f, true, false);
            ar0 ar0Var2 = this.p0;
            if (!ar0Var2.f) {
                ar0Var2.f = true;
                ar0Var2.h = 1.0f;
                ar0Var2.requestLayout();
                ar0Var2.invalidate();
            }
        }
    }

    public final boolean Y0() {
        return this.R2 != null;
    }

    public void Y1(float f, float f2, float f3, boolean z) {
        int M;
        float f4 = 1.0f - f3;
        float f5 = f * f4;
        float f6 = f2 * f4;
        this.r = (f3 * 0.5f) + 0.5f;
        this.s = f3;
        E2();
        float f7 = -f5;
        this.U0.setTranslationX(f7);
        if (this.I0 == null) {
            M = 0;
        } else {
            int M2 = nm.M(40.0f);
            fga fgaVar = this.t0;
            M = M2 + ((fgaVar == null || fgaVar.getVisibility() != 0) ? 0 : nm.M(18.0f));
        }
        this.L = f7 - (M * f4);
        sa9 sa9Var = this.k1;
        if (sa9Var != null) {
            sa9Var.setTranslationX(f7);
        }
        RecordCircle recordCircle = this.F2;
        if (recordCircle != null) {
            recordCircle.setTranslationX(f6);
        }
        l lVar = this.G2;
        if (lVar != null) {
            lVar.setTranslationX(f6);
        }
        LinearLayout linearLayout = this.d;
        if (linearLayout != null) {
            linearLayout.setTranslationX(f7);
        }
        sx1 sx1Var = this.s2;
        sx1Var.setTranslationX(f6);
        this.C1 = f3;
        sx1Var.setAlpha((1.0f - this.B1) * f3);
        ImageView imageView = this.o2;
        if (imageView != null) {
            imageView.setAlpha(imageView.getScaleX() > 0.7f ? f3 : 0.0f);
        }
        boolean z2 = true;
        if (z && f3 != 1.0f) {
            z2 = false;
        }
        this.N = z2;
        this.H = f6;
        this.J = f3;
        z2();
        I2();
        float f8 = f5 * f4;
        if (this.M != f8) {
            this.M = f8;
            fe9 fe9Var = this.l1;
            if (fe9Var != null) {
                fe9Var.setTranslationX(f8);
                this.l1.invalidate();
            }
        }
        if (this.I0 != null) {
            float V1 = nm.V1(0.88f, 1.0f, f3);
            this.I0.setPivotX(0.0f);
            this.I0.setPivotY(r9.getMeasuredHeight() / 2.0f);
            this.I0.setScaleX(V1);
            this.I0.setScaleY(V1);
            this.I0.setHintRightOffset(nm.Y1(f3, nm.M(60.0f), 0));
        }
    }

    public final void Y2(Canvas canvas, float f, float f2) {
        float f3;
        if (this.t8 == null) {
            pa9 pa9Var = new pa9(R.raw.chat_audio_record_delete_outline, nm.M(28.0f), nm.M(28.0f), false, null);
            this.t8 = pa9Var;
            pa9Var.F(true);
            this.t8.setCallback(this);
        }
        this.t8.setColorFilter(new PorterDuffColorFilter(M0(aje.Pf), PorterDuff.Mode.SRC_IN));
        if (this.v8) {
            long uptimeMillis = SystemClock.uptimeMillis() - this.u8;
            f3 = (uptimeMillis < 130 ? h63.g.getInterpolation(uptimeMillis / 130.0f) * 8.0f : uptimeMillis < 1000 ? ss6.d(uptimeMillis - 130, 22.0f, 870.0f, 8.0f) : Math.min(52.0f, (((uptimeMillis - 1000) * 22.0f) / 250.0f) + 30.0f)) / 52.0f;
        } else {
            f3 = 0.0f;
        }
        this.t8.P(false, f3);
        float M = nm.M(28.0f) * f2;
        pa9 pa9Var2 = this.t8;
        RectF rectF = this.Y7;
        float f4 = M / 2.0f;
        pa9Var2.setBounds((int) (rectF.centerX() - f4), (int) (rectF.centerY() - f4), (int) (rectF.centerX() + f4), (int) (rectF.centerY() + f4));
        this.t8.setAlpha((int) (f * 255.0f));
        this.t8.draw(canvas);
        if (f3 <= 0.0f || f3 >= 1.0f) {
            return;
        }
        invalidate();
    }

    public final void Z() {
        if (this.f0 != null) {
            return;
        }
        NumberTextView numberTextView = new NumberTextView(getContext());
        this.f0 = numberTextView;
        numberTextView.setVisibility(8);
        this.f0.setTextSize(15);
        this.f0.setTextColor(M0(aje.s6));
        this.f0.setTypeface(nm.o());
        this.f0.setCenterAlign(true);
        addView(this.f0, Math.min(2, getChildCount()), nqh.d(44, 20.0f, 85, 3.0f, 0.0f, 0.0f, 44.0f));
    }

    public final boolean Z0() {
        return this.a1 || this.b1;
    }

    public final void Z2(float f, long j, long j2) {
        ValueAnimator valueAnimator = this.i8;
        if (valueAnimator != null) {
            valueAnimator.cancel();
        }
        ValueAnimator ofFloat = ValueAnimator.ofFloat(this.h8, f);
        this.i8 = ofFloat;
        ofFloat.addUpdateListener(new pw1(this, (byte) 1));
        this.i8.setStartDelay(j);
        this.i8.setDuration(j2);
        this.i8.setInterpolator(h63.h);
        this.i8.start();
    }

    @Override // cnb
    public final boolean a() {
        mq3 mq3Var = this.m1;
        return mq3Var != null && mq3Var.q();
    }

    public final boolean a1(View view) {
        return view == this.z2 || view == this.Y0;
    }

    public final void a2(boolean z) {
        int i;
        if (this.o9 == z) {
            return;
        }
        this.o9 = z;
        this.j2.setVisibility(z ? 8 : 0);
        if (z) {
            nm.F2(this.A2);
            i = 4;
        } else {
            i = 1;
        }
        a aVar = this.d1;
        aVar.setImportantForAccessibility(i);
        aVar.invalidate();
        if (z) {
            this.f1.setVisibility(8);
        } else {
            F1();
            this.g0 = -1;
            NumberTextView numberTextView = this.f0;
            if (numberTextView != null) {
                numberTextView.setVisibility(8);
            }
        }
        G2(this.t7);
        Q(false);
    }

    public final void a3() {
        ux1 ux1Var = this.U0;
        if (ux1Var != null && ux1Var.getAlpha() != 1.0f) {
            ux1Var.setAlpha(1.0f);
        }
        m3(false);
        if (s9 != 0.0f) {
            s9 = 0.0f;
            U2();
        }
        this.G7 = false;
        this.H7 = false;
        this.L7 = 0.0f;
        this.K7 = 0.0f;
        this.J7 = 0.0f;
        this.I7 = 0.0f;
        this.h8 = 0.0f;
        f3();
        this.v8 = false;
        sa9 sa9Var = this.k1;
        if (sa9Var != null) {
            sa9Var.setAlpha(1.0f);
        }
        ValueAnimator valueAnimator = this.i8;
        if (valueAnimator != null) {
            valueAnimator.cancel();
        }
        this.M7 = 1.0f;
        tb2 I0 = I0();
        if (I0 != null) {
            I0.setInputBubbleExtraAlpha(1.0f);
        }
        LinearLayout linearLayout = this.d;
        if (linearLayout != null) {
            linearLayout.animate().cancel();
            this.d.setAlpha(1.0f);
        }
        SlideTextView slideTextView = this.c2;
        if (slideTextView != null) {
            slideTextView.animate().cancel();
            this.c2.setAlpha(1.0f);
        }
        cy1 cy1Var = this.N0;
        if (cy1Var != null) {
            cy1Var.invalidate();
        }
        RecordCircle recordCircle = this.F2;
        if (recordCircle != null) {
            recordCircle.invalidate();
        }
        l lVar = this.G2;
        if (lVar != null) {
            lVar.invalidate();
        }
        invalidate();
        post(new lw1(this, (byte) 9));
    }

    @Override // tie
    public final void addColorKeys(HashSet hashSet) {
        hashSet.add(Integer.valueOf(aje.De));
        hashSet.add(Integer.valueOf(aje.Pf));
        hashSet.add(Integer.valueOf(aje.j7));
        hashSet.add(Integer.valueOf(aje.s6));
        hashSet.add(Integer.valueOf(aje.Nf));
        hashSet.add(Integer.valueOf(aje.Mf));
        hashSet.add(Integer.valueOf(aje.Je));
    }

    @Override // qcb
    public final boolean b() {
        yv1 yv1Var = this.H3;
        return yv1Var != null && yv1Var.T4();
    }

    public final void b0(boolean z) {
        if (this.x2 != null) {
            return;
        }
        cy1 cy1Var = new cy1(this, getContext(), this.N4);
        this.x2 = cy1Var;
        cy1Var.setContentDescription(ki6.M0(2131751197, null));
        if (z) {
            cxh.a(this.x2);
        }
        this.r2.addView(this.x2, nqh.e(44, 44, 85));
    }

    public final boolean b1() {
        return this.x3 && ChatActivityEnterView.this.m5;
    }

    public final void b2(boolean z) {
        ValueAnimator valueAnimator = this.S1;
        if (valueAnimator != null) {
            valueAnimator.cancel();
            this.S1 = null;
        }
        if (z) {
            float f = this.R1;
            if (f != 0.0f) {
                ValueAnimator ofFloat = ValueAnimator.ofFloat(f, 0.0f);
                this.S1 = ofFloat;
                ofFloat.addUpdateListener(new pw1(this, (byte) 7));
                this.S1.setDuration(200L);
                this.S1.setInterpolator(h63.g);
                this.S1.start();
                return;
            }
        }
        this.R1 = 0.0f;
        tb2 I0 = I0();
        if (I0 != null) {
            I0.setInputBubbleExtraAlpha(1.0f);
        }
        sx1 sx1Var = this.i1;
        if (sx1Var != null) {
            sx1Var.invalidate();
        }
    }

    public final void b3() {
        if (!o3() || this.G2 == null) {
            return;
        }
        ValueAnimator valueAnimator = this.f8;
        if (valueAnimator != null) {
            valueAnimator.cancel();
        }
        l lVar = this.G2;
        ValueAnimator ofFloat = ValueAnimator.ofFloat(lVar.getAlpha(), 0.0f);
        this.f8 = ofFloat;
        ofFloat.addUpdateListener(new ul(lVar, (byte) 1));
        this.f8.setDuration(120L);
        this.f8.setInterpolator(h63.h);
        this.f8.start();
    }

    @Override // cnb
    public final void c(TextWatcher textWatcher) {
        uy1 uy1Var = this.I0;
        if (uy1Var != null) {
            uy1Var.addTextChangedListener(textWatcher);
            return;
        }
        ArrayList arrayList = this.t6;
        if (arrayList == null) {
            arrayList = new ArrayList();
            this.t6 = arrayList;
        }
        arrayList.add(textWatcher);
    }

    public final void c0() {
        oz1 oz1Var = this.Y0;
        if (oz1Var != null && oz1Var.g1 != b6f.w0) {
            this.f2.removeView(oz1Var);
            oz1Var = null;
            this.Y0 = null;
        }
        if (oz1Var != null) {
            return;
        }
        oz1 oz1Var2 = new oz1(this, this.H3, this.A3, getContext(), this.V2, this.e2, this.l6, this.N4, this.X0, this.d9 != null);
        this.Y0 = oz1Var2;
        oz1Var2.z0 = true;
        if (!this.l6) {
            oz1Var2.updateColors();
        }
        this.Y0.H(true, this.B3, this.C3, true);
        this.Y0.setVisibility(8);
        this.Y0.setShowing(false);
        if (this.d9 != null) {
            oz1 oz1Var3 = this.Y0;
            oz1Var3.A0 = false;
            oz1Var3.setShouldDrawBackground(false);
            this.Y0.Z0 = true;
        }
        this.Y0.setDelegate(new sz1(this));
        this.Y0.setDragListener(new q8f(this));
        oz1 oz1Var4 = this.Y0;
        if (oz1Var4 != null) {
            oz1Var4.J(-this.I3, !this.D0, !this.b);
        }
        y();
        L();
    }

    public final boolean c1() {
        if (this.x3) {
            return true;
        }
        AnimatorSet animatorSet = this.l3;
        return (animatorSet == null || !animatorSet.isRunning() || this.c3) ? false : true;
    }

    public final void c2(CharSequence charSequence, boolean z) {
        this.e = charSequence;
        this.f = null;
        F2(z);
    }

    public final boolean c3(boolean z) {
        a aVar;
        tb2 I0 = I0();
        if (I0 == null || I0.r == null || (aVar = this.d1) == null || !(aVar.getParent() instanceof View)) {
            return false;
        }
        int[] iArr = this.c8;
        getLocationInWindow(iArr);
        RectF rectF = this.W7;
        int[] iArr2 = this.d8;
        if (z) {
            I0.getLocationInWindow(iArr2);
            rectF.set(I0.r.V.m);
            rectF.offset(iArr2[0] - iArr[0], iArr2[1] - iArr[1]);
        }
        ((View) aVar.getParent()).getLocationInWindow(iArr2);
        float width = (aVar.getWidth() / 2.0f) + aVar.getLeft() + (iArr2[0] - iArr[0]);
        int i = iArr2[1];
        int i2 = iArr[1];
        aVar.getTop();
        aVar.getHeight();
        float centerY = rectF.centerY();
        float M = rectF.left + nm.M(24.0f);
        sa9 sa9Var = this.k1;
        if (sa9Var != null && sa9Var.getWidth() > 0 && (this.k1.getParent() instanceof View)) {
            ((View) this.k1.getParent()).getLocationInWindow(iArr2);
            M = (this.k1.getWidth() / 2.0f) + this.k1.getLeft() + (iArr2[0] - iArr[0]);
        }
        float M2 = nm.M(14.0f);
        this.Y7.set(M - M2, centerY - M2, M + M2, M2 + centerY);
        this.Z7.set(rectF.left, rectF.top, nm.M(22.0f) + width, rectF.bottom);
        this.a8.set(width - nm.M(19.0f), centerY - nm.M(19.0f), width + nm.M(19.0f), centerY + nm.M(19.0f));
        return true;
    }

    @Override // qcb
    public final void d(TLRPC.Document document, String str, Object obj, sa7 sa7Var, boolean z, boolean z2, int i, int i2) {
        if (this.o9) {
            return;
        }
        pv1 pv1Var = this.N3;
        yv1 yv1Var = this.H3;
        if (pv1Var != null && yv1Var != null && pv1Var.f) {
            yv1Var.Jc();
            return;
        }
        if (!e() || i != 0) {
            qk.X(this.U, this.I3, 1, new nw1(this, document, str, sa7Var, z2, i, i2, obj, z));
            return;
        }
        qk.I(this.G3, yv1Var.a(), new mw1(this, document, str, obj, sa7Var, z), this.N4);
    }

    public final void d0() {
        if (this.W0 != null) {
            return;
        }
        vx1 vx1Var = new vx1(this, getContext(), (byte) 3);
        this.W0 = vx1Var;
        vx1Var.setScaleType(ImageView.ScaleType.CENTER);
        vx1 vx1Var2 = this.W0;
        AnimatedArrowDrawable animatedArrowDrawable = new AnimatedArrowDrawable(M0(aje.Fl), false);
        this.x4 = animatedArrowDrawable;
        vx1Var2.setImageDrawable(animatedArrowDrawable);
        this.W0.setVisibility(8);
        this.W0.setScaleX(0.1f);
        this.W0.setScaleY(0.1f);
        this.W0.setAlpha(0.0f);
        vx1 vx1Var3 = this.W0;
        int i = aje.c6;
        cke.R(vx1Var3, aje.d0(M0(i), 1, -1), null, cke.M(i), this.N4);
        this.s2.addView(this.W0, nqh.e(44, 44, 85));
        this.W0.setOnClickListener(new tw1(this, (byte) 7));
        this.W0.setContentDescription(ki6.M0(2131754879, "AccDescrExpandPanel"));
    }

    public final void d2(boolean z, boolean z2) {
        String M0;
        ay1 ay1Var = this.f1;
        if (ay1Var == null) {
            return;
        }
        boolean z3 = false;
        if (V0()) {
            z = false;
        }
        this.g1 = z;
        if (z2) {
            SharedPreferences g1 = gj7.g1();
            if (fj3.y(this.I3)) {
                tub O0 = gj7.w1(this.V.a).O0(Long.valueOf(-this.I3));
                if (pe2.T(O0) && !O0.megagroup) {
                    z3 = true;
                }
            }
            g1.edit().putBoolean(z3 ? "currentModeVideoChannel" : "currentModeVideo", z).apply();
        }
        ay1Var.j(this.g1 ? k02.b : k02.a, z2);
        ay1Var.setContentDescription(ki6.M0(this.g1 ? 2131754731 : 2131754729, null));
        if (m0()) {
            M0 = ki6.M0(2131754870, null);
        } else {
            M0 = ki6.M0(this.g1 ? 2131754731 : 2131754729, null);
        }
        this.d1.setContentDescription(M0);
        o0();
        d02 d02Var = this.d2;
        if (d02Var != null) {
            d02Var.e(m0());
        }
        ay1Var.sendAccessibilityEvent(8);
    }

    public final boolean d3() {
        yz1 yz1Var;
        return o3() && (yz1Var = this.R3) != null && !yz1Var.u0() && this.I3 == b6f.h(this.U).e();
    }

    /* JADX WARN: Removed duplicated region for block: B:325:0x056d  */
    /* JADX WARN: Removed duplicated region for block: B:327:? A[RETURN, SYNTHETIC] */
    @Override // uv7
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void didReceivedNotification(int i, int i2, Object... objArr) {
        int i3;
        cy1 cy1Var;
        vub vubVar;
        tub O0;
        double d;
        byte[] bArr;
        vx1 vx1Var;
        int i4 = yv7.p2;
        if (i == yv7.g4) {
            if (i2 == this.U) {
                w2();
                return;
            }
            return;
        }
        if (i == yv7.d6) {
            if (i2 == this.U && objArr.length > 0 && ((Long) objArr[0]).longValue() == n()) {
                x2();
                return;
            }
            return;
        }
        if (i == yv7.r4) {
            oz1 oz1Var = this.Y0;
            if (oz1Var != null) {
                oz1Var.T.n1();
            }
            lz1 lz1Var = this.z2;
            if (lz1Var != null) {
                ArrayList arrayList = lz1Var.n;
                while (r6 < arrayList.size()) {
                    ((is0) arrayList.get(r6)).invalidate();
                    r6++;
                }
            }
            uy1 uy1Var = this.I0;
            if (uy1Var != null) {
                uy1Var.postInvalidate();
                this.I0.q();
                return;
            }
            return;
        }
        if (i == yv7.m2) {
            if (((Integer) objArr[0]).intValue() == this.y3) {
                if (this.o3 && !this.e4 && !e()) {
                    this.e4 = true;
                    gj7.w1(this.V.a).W4(this.g1 ? 7 : 1, 0, this.I3, getThreadMessageId(), null);
                }
                RecordCircle recordCircle = this.F2;
                if (recordCircle != null) {
                    recordCircle.setAmplitude(((Double) objArr[1]).doubleValue());
                    return;
                }
                return;
            }
            return;
        }
        if (i == yv7.s) {
            uy1 uy1Var2 = this.I0;
            if (uy1Var2 == null || !uy1Var2.isFocused()) {
                return;
            }
            nm.x1(this.I0);
            return;
        }
        byte b = 6;
        int i5 = 5;
        if (i != yv7.o2 && i != i4) {
            if (i == yv7.n2) {
                if (((Integer) objArr[0]).intValue() == this.y3) {
                    boolean booleanValue = ((Boolean) objArr[1]).booleanValue();
                    this.g1 = !booleanValue;
                    ay1 ay1Var = this.f1;
                    if (ay1Var != null) {
                        ay1Var.j(booleanValue ? k02.a : k02.b, true);
                    }
                    if (this.x3) {
                        RecordCircle recordCircle2 = this.F2;
                        if (recordCircle2 != null) {
                            recordCircle2.M = true;
                        }
                    } else {
                        this.x3 = true;
                        K2(0, true);
                    }
                    h02 h02Var = this.c1;
                    if (h02Var != null) {
                        h02Var.b(this.a2);
                    }
                    d02 d02Var = this.d2;
                    if (d02Var != null) {
                        d02Var.e = false;
                        return;
                    }
                    return;
                }
                return;
            }
            if (i == yv7.q2) {
                this.x3 = false;
                this.T3 = null;
                this.W3 = null;
                long j = this.g1 ? 1500L : 800L;
                this.s7 = SystemClock.uptimeMillis() + j;
                nm.i3(new hx1(this, (byte) 9), j + 16);
                return;
            }
            if (i == yv7.r2) {
                this.s7 = 0L;
                this.T3 = null;
                this.W3 = null;
                h02 h02Var2 = this.c1;
                if (h02Var2 != null) {
                    h02Var2.b(this.a2);
                }
                Q(true);
                this.x3 = true;
                K2(0, true);
                return;
            }
            if (i != yv7.t2) {
                if (i == yv7.v2) {
                    if (this.G3 != null) {
                        this.G3.setVolumeControlStream(((Boolean) objArr[0]).booleanValue() ? 0 : TLObject.FLAG_31);
                        return;
                    }
                    return;
                }
                if (i == yv7.g2) {
                    if (this.V3 == null || !MediaController.x().H(this.V3)) {
                        return;
                    }
                    xa7 xa7Var = MediaController.x().y0;
                    xa7 xa7Var2 = this.V3;
                    xa7Var2.b0 = xa7Var.b0;
                    xa7Var2.i0 = xa7Var.i0;
                    return;
                }
                if (i == yv7.B0) {
                    ux1 ux1Var = this.U0;
                    if (ux1Var != null) {
                        ux1Var.invalidate();
                        return;
                    }
                    return;
                }
                if (i == yv7.K) {
                    if (((Boolean) objArr[6]).booleanValue()) {
                        return;
                    }
                    long longValue = ((Long) objArr[3]).longValue();
                    Integer num = (Integer) objArr[1];
                    if (longValue != this.I3 || (vubVar = this.V2) == null || vubVar.slowmode_seconds == 0 || xa7.s3(num.intValue()) || (O0 = gj7.w1(this.V.a).O0(Long.valueOf(this.V2.id))) == null || pe2.N(O0) || pe2.h0(O0)) {
                        return;
                    }
                    vub vubVar2 = this.V2;
                    int currentTime = ConnectionsManager.getInstance(this.U).getCurrentTime();
                    vub vubVar3 = this.V2;
                    vubVar2.slowmode_next_send_date = currentTime + vubVar3.slowmode_seconds;
                    vubVar3.flags |= 262144;
                    setSlowModeTimer(vubVar3.slowmode_next_send_date);
                    return;
                }
                if (i == yv7.p1) {
                    if (this.V2 != null) {
                        R2();
                        return;
                    }
                    return;
                }
                if (i == yv7.u2) {
                    this.T3 = null;
                    this.W3 = null;
                    K2(4, true);
                    return;
                }
                if (i != yv7.U2) {
                    if (i == yv7.b3) {
                        H2(true);
                        return;
                    }
                    if (i != yv7.o5) {
                        if (i == yv7.W3) {
                            r0();
                            return;
                        }
                        return;
                    } else {
                        if (this.v2 && (cy1Var = this.N0) != null) {
                            cy1Var.setLocked(!b6f.h(this.U).p());
                        }
                        r0();
                        return;
                    }
                }
                long longValue2 = ((Long) objArr[0]).longValue();
                jrb jrbVar = (jrb) objArr[1];
                if (longValue2 == this.I3) {
                    if (jrbVar instanceof krb) {
                        krb krbVar = (krb) jrbVar;
                        this.m0 = krbVar.text;
                        this.n0 = krbVar.url;
                        this.p9 = 3;
                    } else if (this.h3) {
                        this.p9 = 2;
                    } else {
                        this.p9 = 1;
                    }
                    A2(false);
                    return;
                }
                return;
            }
            if (((Integer) objArr[0]).intValue() == this.y3) {
                this.s7 = 0L;
                this.a2 = 0L;
                Object obj = objArr[1];
                if (obj instanceof daf) {
                    this.W3 = (daf) obj;
                    this.U3 = (String) objArr[2];
                    ArrayList<Bitmap> arrayList2 = (ArrayList) objArr[3];
                    if (this.p8 && this.o8 != null && !arrayList2.isEmpty()) {
                        int size = arrayList2.size();
                        int i6 = 0;
                        while (i6 < size) {
                            Bitmap bitmap = arrayList2.get(i6);
                            i6++;
                            bitmap.recycle();
                        }
                        arrayList2 = new ArrayList<>(this.o8);
                        this.p8 = false;
                    }
                    long j2 = this.W3.r;
                    this.a2 = j2;
                    fy1 fy1Var = this.j1;
                    if (fy1Var != null) {
                        String str = this.U3;
                        fy1Var.a(false);
                        fy1Var.b = 0.0f;
                        fy1Var.c = 1.0f;
                        fy1Var.a = j2;
                        Utilities.e.b(new ame(fy1Var, str, fy1Var.k0, b));
                        fy1Var.invalidate();
                        this.j1.setKeyframes(arrayList2);
                        this.j1.setVisibility(0);
                        this.j1.setMinProgressDiff(1000.0f / this.W3.r);
                        d1();
                    }
                    K2(3, true);
                    Q(false);
                    return;
                }
                this.T3 = (TLRPC.TL_document) obj;
                this.U3 = (String) objArr[2];
                boolean z = objArr.length >= 4 && ((Boolean) objArr[3]).booleanValue();
                float floatValue = objArr.length >= 5 ? ((Float) objArr[4]).floatValue() : 0.0f;
                float floatValue2 = objArr.length >= 6 ? ((Float) objArr[5]).floatValue() : 1.0f;
                if (this.T3 == null) {
                    yz1 yz1Var = this.R3;
                    if (yz1Var != null) {
                        yz1Var.o(null, true, 0, 0, 0L);
                        return;
                    }
                    return;
                }
                f0();
                if (this.i1 != null) {
                    TLRPC.TL_message tL_message = new TLRPC.TL_message();
                    tL_message.out = true;
                    tL_message.id = 0;
                    tL_message.peer_id = new tic();
                    tic ticVar = new tic();
                    tL_message.from_id = ticVar;
                    cic cicVar = tL_message.peer_id;
                    long e = b6f.h(this.U).e();
                    ticVar.user_id = e;
                    cicVar.user_id = e;
                    tL_message.date = (int) (System.currentTimeMillis() / 1000);
                    tL_message.message = "";
                    tL_message.attachPath = this.U3;
                    TLRPC.TL_messageMediaDocument tL_messageMediaDocument = new TLRPC.TL_messageMediaDocument();
                    tL_message.media = tL_messageMediaDocument;
                    tL_messageMediaDocument.flags |= 3;
                    tL_messageMediaDocument.document = this.T3;
                    tL_message.flags |= 768;
                    this.V3 = new xa7(b6f.w0, tL_message, false, true);
                    this.i1.setAlpha(1.0f);
                    this.i1.setVisibility(0);
                    this.k1.setVisibility(0);
                    this.k1.setAlpha(0.0f);
                    this.k1.setScaleY(0.0f);
                    this.k1.setScaleX(0.0f);
                    int i7 = 0;
                    while (true) {
                        if (i7 >= this.T3.attributes.size()) {
                            d = 0.0d;
                            break;
                        }
                        TLRPC.DocumentAttribute documentAttribute = this.T3.attributes.get(i7);
                        if (documentAttribute instanceof TLRPC.TL_documentAttributeAudio) {
                            d = documentAttribute.duration;
                            break;
                        }
                        i7++;
                    }
                    int i8 = 0;
                    while (true) {
                        if (i8 >= this.T3.attributes.size()) {
                            bArr = null;
                            break;
                        }
                        TLRPC.DocumentAttribute documentAttribute2 = this.T3.attributes.get(i8);
                        if (documentAttribute2 instanceof TLRPC.TL_documentAttributeAudio) {
                            bArr = documentAttribute2.waveform;
                            if (bArr == null || bArr.length == 0) {
                                bArr = MediaController.getWaveform(this.U3);
                                documentAttribute2.waveform = bArr;
                            }
                        } else {
                            i8++;
                        }
                    }
                    if (z && (vx1Var = this.j2) != null) {
                        this.n2 = 0.0f;
                        vx1Var.setAlpha(0.0f);
                        this.j2.setScaleX(0.0f);
                        this.j2.setScaleY(0.0f);
                    }
                    this.a2 = (long) (1000.0d * d);
                    fe9 fe9Var = this.l1;
                    String str2 = this.U3;
                    if (!fe9Var.W) {
                        fe9Var.r = (float) d;
                        fe9Var.s = floatValue;
                        fe9Var.w = floatValue2;
                        fe9Var.x = false;
                        fe9Var.h.t(nm.h0((int) Math.round(Math.max(1.0d, d)), false, false), false, true);
                        fe9Var.f.a(false, false);
                        ccf ccfVar = fe9Var.n;
                        if (ccfVar == null) {
                            ccfVar = new ccf();
                            fe9Var.n = ccfVar;
                            ccfVar.N = new ph8(fe9Var, b);
                        }
                        ccfVar.i0(Uri.fromFile(new File(str2)), "other");
                        fe9Var.i(false);
                        fe9Var.O = 0;
                        fe9Var.P = bArr;
                        Bitmap bitmap2 = fe9Var.V0;
                        if (bitmap2 != null) {
                            bitmap2.recycle();
                            fe9Var.V0 = null;
                        }
                        fe9Var.Y0 = null;
                        fe9Var.Z0 = false;
                        fe9Var.S0 = -1;
                        fe9Var.L0.a();
                        fe9Var.K0.a();
                        fe9Var.invalidate();
                    }
                    Q(false);
                    if (z) {
                        h0();
                        i0();
                        f0();
                        this.o3 = true;
                        this.F2.h(false);
                        d dVar = this.n4;
                        RecordCircle recordCircle3 = this.F2;
                        dVar.getClass();
                        recordCircle3.setControlsScale(1.0f);
                        l lVar = this.G2;
                        if (lVar != null) {
                            lVar.setVisibility(0);
                            this.G2.setAlpha(1.0f);
                        }
                    }
                    K2(3, !z);
                    if (!z || !gj7.g1().getBoolean("design_voice_live_field", true) || this.Q2 || this.T3 == null) {
                        return;
                    }
                    G0().t();
                    return;
                }
                return;
            }
            return;
        }
        if (((Integer) objArr[0]).intValue() != this.y3) {
            return;
        }
        this.s7 = 0L;
        if (!this.x3) {
            return;
        }
        this.x3 = false;
        if (i != i4) {
            K2(2, true);
            return;
        }
        Integer num2 = (Integer) objArr[1];
        if (num2.intValue() == 4) {
            i5 = 4;
        } else if (this.g1 && num2.intValue() == 5) {
            i5 = 1;
        } else if (num2.intValue() != 0) {
            if (num2.intValue() != 6) {
                i3 = 3;
                i5 = 3;
                if (i5 == i3) {
                    K2(i5, true);
                    return;
                }
                return;
            }
            i5 = 2;
        }
        i3 = 3;
        if (i5 == i3) {
        }
    }

    /* JADX WARN: Code restructure failed: missing block: B:111:0x0323, code lost:
    
        if (r6.width() <= nm.M(40.0f)) goto L80;
     */
    /* JADX WARN: Removed duplicated region for block: B:67:0x0621  */
    /* JADX WARN: Removed duplicated region for block: B:73:0x062b  */
    @Override // android.view.ViewGroup, android.view.View
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void dispatchDraw(Canvas canvas) {
        Canvas canvas2;
        float f;
        int i;
        oz1 oz1Var;
        fe9 fe9Var;
        boolean z;
        float f2;
        int i2;
        float f3;
        int i3;
        int i4;
        int M;
        float f4;
        float f5;
        float f6;
        float f7;
        tb2 I0;
        in0 in0Var;
        an0 an0Var;
        boolean z2 = this.G7;
        RectF rectF = this.a8;
        if (z2) {
            c3(false);
            float i5 = Utilities.i(this.I7, 1.2f, -0.2f);
            RectF rectF2 = this.W7;
            float f8 = rectF2.left;
            RectF rectF3 = this.Z7;
            float z3 = rh4.z(rectF3.left, f8, i5, f8);
            float f9 = rectF2.top;
            float z4 = rh4.z(rectF3.top, f9, i5, f9);
            float f10 = rectF2.right;
            float z5 = rh4.z(rectF3.right, f10, i5, f10);
            float f11 = rectF2.bottom;
            float z6 = rh4.z(rectF3.bottom, f11, i5, f11);
            RectF rectF4 = this.X7;
            rectF4.set(z3, z4, z5, z6);
            in0 in0Var2 = this.V7;
            if (in0Var2 == null && this.N1 != null && (I0 = I0()) != null && (in0Var = I0.r) != null && (an0Var = in0Var.w) != null) {
                in0Var2 = this.N1.c(this, an0Var, false);
                this.V7 = in0Var2;
            }
            in0 in0Var3 = in0Var2;
            if (in0Var3 != null) {
                in0Var3.s(rectF4.height() / 2.0f);
                in0Var3.setBounds((int) rectF4.left, (int) rectF4.top, (int) rectF4.right, (int) rectF4.bottom);
                boolean z7 = this.v8;
                float f12 = this.M7;
                if (z7) {
                    f12 = Math.min(f12, 1.0f - n3());
                }
                if (f12 < 1.0f) {
                    f = 2.0f;
                    canvas2 = canvas;
                    int saveLayerAlpha = canvas2.saveLayerAlpha(rectF4.left - nm.M(4.0f), rectF4.top - nm.M(4.0f), rectF4.right + nm.M(4.0f), rectF4.bottom + nm.M(4.0f), (int) (f12 * 255.0f));
                    in0Var3.setAlpha(yv7.d4);
                    in0Var3.draw(canvas2);
                    canvas2.restoreToCount(saveLayerAlpha);
                } else {
                    canvas2 = canvas;
                    f = 2.0f;
                    in0Var3.setAlpha(yv7.d4);
                    in0Var3.draw(canvas2);
                }
            } else {
                canvas2 = canvas;
                f = 2.0f;
            }
            float i6 = Utilities.i(this.I7, 1.0f, 0.0f) * this.h8 * this.M7;
            if (i6 > 0.01f) {
                boolean z8 = this.v8;
                RectF rectF5 = this.Y7;
                i = 0;
                RectF rectF6 = this.k8;
                Rect rect = this.m8;
                Paint paint = this.j8;
                RectF rectF7 = this.l8;
                if (z8) {
                    if (Utilities.i((((SystemClock.uptimeMillis() - this.u8) / 1000.0f) - 0.7f) / 0.4f, 1.0f, 0.0f) < 1.0f) {
                        invalidate();
                    }
                    int save = canvas2.save();
                    Bitmap bitmap = this.g8;
                    if (bitmap == null || bitmap.isRecycled()) {
                        f4 = 0.45f;
                        f5 = 1.0f;
                        f6 = 0.0f;
                        f7 = 255.0f;
                    } else {
                        f5 = 1.0f;
                        f6 = 0.0f;
                        rectF7.set(rectF5.centerX() + nm.M(35.0f), rectF4.centerY() - nm.M(16.0f), rectF.left - nm.M(11.0f), rectF4.centerY() + nm.M(16.0f));
                        canvas2.save();
                        this.n8.rewind();
                        this.n8.addRoundRect(rectF7, nm.M(9.0f), nm.M(9.0f), Path.Direction.CW);
                        canvas2.clipPath(this.n8);
                        paint.setAlpha((int) emb.C(i6, 255.0f, 0.45f, 1.0f - n3()));
                        int width = this.g8.getWidth();
                        int height = this.g8.getHeight();
                        float M2 = nm.M(28.0f);
                        float height2 = rectF7.height();
                        f4 = 0.45f;
                        float f13 = width;
                        f7 = 255.0f;
                        float f14 = height;
                        int min = (int) Math.min(f13, (f14 * M2) / height2);
                        int min2 = (int) Math.min(f14, (f13 * height2) / M2);
                        rect.set((width - min) / 2, (height - min2) / 2, (width + min) / 2, (height + min2) / 2);
                        float f15 = rectF7.left;
                        while (f15 < rectF7.right) {
                            float f16 = f15 + M2;
                            rectF6.set(f15, rectF7.top, f16, rectF7.bottom);
                            canvas2.drawBitmap(this.g8, rect, rectF6, paint);
                            f15 = f16;
                        }
                        canvas2.restore();
                    }
                    Bitmap bitmap2 = this.w8;
                    if (bitmap2 != null && !bitmap2.isRecycled()) {
                        float n3 = f5 - n3();
                        if (n3 <= f6) {
                            this.w8.recycle();
                            this.w8 = null;
                        } else {
                            Paint paint2 = this.A8;
                            paint2.setAlpha((int) (i6 * f7 * n3));
                            canvas2.drawBitmap(this.w8, (Rect) null, this.y8, paint2);
                            invalidate();
                        }
                    }
                    canvas2.restoreToCount(save);
                    Y2(canvas2, i6, (((float) Math.sin(Utilities.i((r5 - 0.55f) / f4, r2, f6) * 3.141592653589793d)) * 0.14f) + f5);
                } else {
                    View view = null;
                    fy1 fy1Var = this.j1;
                    if (fy1Var != null && (fy1Var.getParent() instanceof View)) {
                        view = (View) this.j1.getParent();
                    }
                    View view2 = (view == null || view.getWidth() > 0 || !(view.getParent() instanceof View)) ? view : (View) view.getParent();
                    if (view2 != null && view2.getWidth() > 0 && (this.j1.getLayoutParams() instanceof FrameLayout.LayoutParams) && (view.getLayoutParams() instanceof FrameLayout.LayoutParams)) {
                        FrameLayout.LayoutParams layoutParams = (FrameLayout.LayoutParams) this.j1.getLayoutParams();
                        if (view2 == view) {
                            M = view.getHeight();
                            i4 = 0;
                        } else {
                            i4 = ((FrameLayout.LayoutParams) view.getLayoutParams()).rightMargin;
                            M = nm.M(44.0f);
                        }
                        int[] iArr = this.d8;
                        view2.getLocationInWindow(iArr);
                        int i7 = i4;
                        int[] iArr2 = this.c8;
                        getLocationInWindow(iArr2);
                        int i8 = iArr[0] - iArr2[0];
                        float f17 = i8 + layoutParams.leftMargin;
                        float width2 = ((view2.getWidth() + i8) - i7) - layoutParams.rightMargin;
                        float height3 = (iArr[1] - iArr2[1]) + (view2 == view ? M / f : view2.getHeight() - (M / f));
                        rectF7.set(f17, height3 - nm.M(16.0f), width2, height3 + nm.M(16.0f));
                    }
                    rectF7.set(rectF5.centerX() + nm.M(35.0f), rectF4.centerY() - nm.M(16.0f), rectF.left - nm.M(11.0f), rectF4.centerY() + nm.M(16.0f));
                    ArrayList arrayList = this.o8;
                    if (arrayList == null || arrayList.isEmpty()) {
                        Bitmap bitmap3 = this.g8;
                        if (bitmap3 != null && !bitmap3.isRecycled()) {
                            canvas2.save();
                            this.n8.rewind();
                            this.n8.addRoundRect(rectF7, nm.M(9.0f), nm.M(9.0f), Path.Direction.CW);
                            canvas2.clipPath(this.n8);
                            paint.setAlpha((int) (i6 * 255.0f));
                            int width3 = this.g8.getWidth();
                            int height4 = this.g8.getHeight();
                            float M3 = nm.M(28.0f);
                            float height5 = M3 / rectF7.height();
                            float f18 = width3;
                            float f19 = height4;
                            int min3 = (int) Math.min(f18, f19 * height5);
                            int min4 = (int) Math.min(f19, f18 / height5);
                            rect.set((width3 - min3) / 2, (height4 - min4) / 2, (width3 + min3) / 2, (height4 + min4) / 2);
                            float f20 = rectF7.left;
                            while (f20 < rectF7.right) {
                                float f21 = f20 + M3;
                                rectF6.set(f20, rectF7.top, f21, rectF7.bottom);
                                canvas2.drawBitmap(this.g8, rect, rectF6, paint);
                                f20 = f21;
                            }
                            canvas2.restore();
                        }
                    } else {
                        canvas2.save();
                        this.n8.rewind();
                        this.n8.addRoundRect(rectF7, nm.M(9.0f), nm.M(9.0f), Path.Direction.CW);
                        canvas2.clipPath(this.n8);
                        Paint paint3 = this.q8;
                        paint3.setAlpha((int) (i6 * 255.0f));
                        int M4 = nm.M(56.0f);
                        int size = this.o8.size();
                        int max = Math.max(1, (int) Math.ceil((rectF7.width() - nm.M(16.0f)) / (M4 / f)));
                        float f22 = size / max;
                        int M5 = nm.M(14.0f);
                        int M6 = nm.M(14.0f);
                        int M7 = nm.M(42.0f);
                        int M8 = nm.M(42.0f);
                        Rect rect2 = this.r8;
                        rect2.set(M5, M6, M7, M8);
                        int round = Math.round(rectF7.left);
                        int round2 = Math.round(rectF7.top);
                        int i9 = 0;
                        float f23 = 0.0f;
                        while (i9 < max) {
                            int i10 = M4;
                            int i11 = size;
                            Bitmap bitmap4 = (Bitmap) this.o8.get(Math.min(size - 1, (int) f23));
                            f23 += f22;
                            if (bitmap4 == null || bitmap4.isRecycled()) {
                                i2 = max;
                                f3 = f22;
                                i3 = round;
                            } else {
                                int i12 = ((i10 / 2) * i9) + round;
                                i2 = max;
                                float M9 = nm.M(28.0f) + i12;
                                f3 = f22;
                                float M10 = nm.M(32.0f) + round2;
                                i3 = round;
                                RectF rectF8 = this.s8;
                                rectF8.set(i12, round2, M9, M10);
                                canvas2.drawBitmap(bitmap4, rect2, rectF8, paint3);
                            }
                            i9++;
                            M4 = i10;
                            size = i11;
                            round = i3;
                            f22 = f3;
                            max = i2;
                        }
                        canvas2.restore();
                    }
                    long e = g59.e(this.a2, 1000.0f, 1);
                    float M11 = nm.M(12.0f);
                    TextPaint textPaint = this.x7;
                    g59.o(textPaint, M11);
                    String format = String.format(Locale.US, "%d:%02d", Long.valueOf(e / 60), Long.valueOf(e % 60));
                    float O = nm.O(9.0f) + nm.O(24.0f) + textPaint.measureText(format);
                    float O2 = nm.O(22.0f);
                    float centerX = rectF7.centerX();
                    float centerY = rectF7.centerY();
                    RectF rectF9 = nm.P;
                    float f24 = O / f;
                    float f25 = O2 / f;
                    rectF9.set(centerX - f24, centerY - f25, centerX + f24, centerY + f25);
                    Paint paint4 = this.z7;
                    paint4.setColor(1711276032);
                    paint4.setAlpha((int) (102.0f * i6));
                    canvas2.drawRoundRect(rectF9, f25, f25, paint4);
                    float O3 = nm.O(1.0f) + ((nm.O(6.0f) + (nm.O(7.0f) + rectF9.left)) - nm.O(4.8f));
                    float O4 = nm.O(11.0f);
                    this.B7.rewind();
                    float f26 = O4 / f;
                    this.B7.moveTo(O3, centerY - f26);
                    this.B7.lineTo(nm.O(9.6f) + O3, centerY);
                    this.B7.lineTo(O3, f26 + centerY);
                    this.B7.close();
                    Paint paint5 = this.y7;
                    if (!(paint5.getPathEffect() instanceof CornerPathEffect)) {
                        paint5.setPathEffect(new CornerPathEffect(nm.O(1.6f)));
                    }
                    paint5.setColor(-1);
                    int i13 = (int) (i6 * 255.0f);
                    paint5.setAlpha(i13);
                    canvas2.drawPath(this.B7, paint5);
                    textPaint.setColor(-1);
                    textPaint.setAlpha(i13);
                    canvas2.drawText(format, nm.O(24.0f) + rectF9.left, centerY - ((textPaint.ascent() + textPaint.descent()) / f), textPaint);
                    textPaint.setAlpha(yv7.d4);
                    Y2(canvas2, i6, 1.0f);
                }
                oz1Var = this.Y0;
                if (oz1Var == null && oz1Var.getVisibility() == 0 && this.Y0.getStickersExpandOffset() != 0.0f) {
                    canvas2.save();
                    canvas2.clipRect(i, nm.M(f), getMeasuredWidth(), getMeasuredHeight());
                    canvas2.translate(0.0f, -this.Y0.getStickersExpandOffset());
                    super.dispatchDraw(canvas);
                    canvas2.restore();
                    return;
                }
                super.dispatchDraw(canvas);
                if (this.G7 && (V2() || (this.J7 >= 0.999f && this.K7 >= 0.999f))) {
                    c3(false);
                    z = this.v8;
                    float f27 = this.M7;
                    if (z) {
                        f2 = 1.0f;
                    } else {
                        f2 = 1.0f;
                        f27 *= 1.0f - n3();
                    }
                    X2(canvas2, rectF, f2, f27);
                    if (this.v8 && n3() < f2) {
                        invalidate();
                    }
                }
                if (this.M1 || (fe9Var = this.l1) == null || fe9Var.getTrimProgress() <= 0.0f) {
                    return;
                }
                int[] iArr3 = this.y5;
                getLocationInWindow(iArr3);
                float f28 = iArr3[0];
                float f29 = iArr3[1];
                A0(this, canvas, f28, f29, f29, 100000.0f);
                return;
            }
        } else {
            canvas2 = canvas;
            f = 2.0f;
        }
        i = 0;
        oz1Var = this.Y0;
        if (oz1Var == null) {
        }
        super.dispatchDraw(canvas);
        if (this.G7) {
            c3(false);
            z = this.v8;
            float f272 = this.M7;
            if (z) {
            }
            X2(canvas2, rectF, f2, f272);
            if (this.v8) {
                invalidate();
            }
        }
        if (this.M1) {
        }
    }

    @Override // android.view.ViewGroup
    public final boolean drawChild(Canvas canvas, View view, long j) {
        sx1 sx1Var = this.r2;
        if (view != sx1Var || !this.v8 || !this.G7) {
            boolean z = view == this.y2 || view == sx1Var;
            if (z) {
                float measuredHeight = getMeasuredHeight() - this.f9.f;
                canvas.save();
                if (view == sx1Var) {
                    canvas.clipRect(0.0f, measuredHeight, getMeasuredWidth(), getMeasuredHeight());
                }
                if (view == this.y2) {
                    canvas.clipRect(0.0f, 0.0f, getMeasuredWidth(), measuredHeight);
                }
            }
            boolean drawChild = super.drawChild(canvas, view, j);
            if (z) {
                canvas.restore();
            }
            return drawChild;
        }
        float max = Math.max(W2(), n3());
        ux1 ux1Var = this.U0;
        if (ux1Var != null) {
            ux1Var.setAlpha(W2());
        }
        if (max < 1.0f) {
            invalidate();
        }
        if (max <= 0.001f) {
            return false;
        }
        int saveLayerAlpha = canvas.saveLayerAlpha(0.0f, 0.0f, getWidth(), getHeight(), (int) (255.0f * max));
        canvas.translate(0.0f, (1.0f - max) * nm.M(6.0f));
        boolean drawChild2 = super.drawChild(canvas, view, j);
        canvas.restoreToCount(saveLayerAlpha);
        return drawChild2;
    }

    @Override // qcb
    public final boolean e() {
        yv1 yv1Var = this.H3;
        return yv1Var != null && yv1Var.f8();
    }

    public final void e0() {
        if (this.I0 != null) {
            return;
        }
        Context context = getContext();
        wie wieVar = this.N4;
        uy1 uy1Var = new uy1(this, context, wieVar);
        this.I0 = uy1Var;
        int i = Build.VERSION.SDK_INT;
        byte b = 0;
        if (i >= 28) {
            uy1Var.setFallbackLineSpacing(false);
        }
        if (i >= 35) {
            this.I0.setLocalePreferredLineHeightForMinimumUsed(false);
        }
        this.I0.setDelegate(new ix1(this));
        yv1 yv1Var = this.H3;
        if (yv1Var == null || yv1Var.getParentLayout() == null || !((ActionBarLayout) yv1Var.getParentLayout()).b) {
            this.I0.setWindowView(this.G3.getWindow().getDecorView());
        } else {
            this.I0.setWindowView(yv1Var.getParentLayout().getWindow().getDecorView());
        }
        TLRPC.EncryptedChat encryptedChat = yv1Var != null ? yv1Var.h : null;
        this.I0.setAllowTextEntitiesIntersection(u2());
        String string = Settings.Secure.getString(getContext().getContentResolver(), "default_input_method");
        int i2 = ((string == null || !string.startsWith("com.samsung")) && encryptedChat != null) ? 285212672 : TLObject.FLAG_28;
        this.I0.setIncludeFontPadding(false);
        this.I0.setImeOptions(i2);
        uy1 uy1Var2 = this.I0;
        int inputType = uy1Var2.getInputType() | 147456;
        this.a = inputType;
        uy1Var2.setInputType(inputType);
        F2(false);
        this.I0.setSingleLine(false);
        this.I0.setMaxLines(6);
        this.I0.setTextSize(1, 18.0f);
        this.I0.setGravity(80);
        this.I0.setPadding(0, nm.M(9.0f), 0, nm.M(10.0f));
        this.I0.setBackgroundDrawable(null);
        cke.X(this.I0, aje.Fe, wieVar);
        cke.G(this.I0, aje.Sc, wieVar);
        cke.C(this.I0, aje.fg, wieVar);
        uy1 uy1Var3 = this.I0;
        int i3 = aje.Ge;
        cke.A(uy1Var3, i3, wieVar);
        cke.D(this.I0, i3, wieVar);
        cke.v(this.I0, aje.He, wieVar);
        cke.y(this.I0, aje.gg, wieVar);
        uy1 uy1Var4 = this.I0;
        boolean z = this.O4;
        FrameLayout.LayoutParams d = nqh.d(-1, -2.0f, 80, 52.0f, 0.0f, z ? 50.0f : 2.0f, 1.5f);
        sx1 sx1Var = this.q2;
        sx1Var.addView(uy1Var4, 1, d);
        xr9 xr9Var = new xr9(this.U, wieVar, getContext());
        this.u2 = xr9Var;
        xr9Var.setAllowActions(false);
        this.u2.setMaxHeight(nm.M(150.0f));
        this.u2.setMinHeight(nm.M(88.0f));
        this.u2.setVisibility(8);
        this.u2.setPadding(nm.M(8.0f), nm.M(9.0f), nm.M(8.0f), nm.M(10.0f));
        this.u2.setOnClickListener(new tw1(this, (byte) 11));
        sx1Var.addView(this.u2, 2, nqh.d(-1, -2.0f, 80, 44.0f, 0.0f, (z ? 50 : 2) - 8, 1.5f));
        w2();
        this.I0.setOnKeyListener(new vy1(this));
        this.I0.setOnEditorActionListener(new wy1(this, b));
        this.I0.addTextChangedListener(new xy1(this));
        this.I0.addTextChangedListener(new yy1(this));
        this.I0.addTextChangedListener(new rj());
        this.I0.setEnabled(this.u6);
        ArrayList arrayList = this.t6;
        if (arrayList != null) {
            int size = arrayList.size();
            int i4 = 0;
            while (i4 < size) {
                Object obj = arrayList.get(i4);
                i4++;
                this.I0.addTextChangedListener((TextWatcher) obj);
            }
            this.t6.clear();
        }
        F2(false);
        O2(yv1Var != null && yv1Var.getFragmentBeginToShow());
        if (yv1Var != null) {
            yv1Var.N4(false, false);
        }
        G2(this.t7);
    }

    public final boolean e1(View view) {
        if (view == null || view.getVisibility() != 0) {
            return false;
        }
        if (view != this.j2) {
            return view.getAlpha() > 0.01f && view.getScaleX() > 0.01f;
        }
        return true;
    }

    public final void e2(xa7 xa7Var, pv1 pv1Var, xa7 xa7Var2) {
        xa7 xa7Var3;
        yv1 yv1Var = this.H3;
        boolean z = (yv1Var == null || !yv1Var.d8() || this.M3 == xa7Var2) ? false : true;
        if (xa7Var != null) {
            if (this.O3 == null && (xa7Var3 = this.e3) != this.L3) {
                this.O3 = xa7Var3;
            }
            this.L3 = xa7Var;
            this.N3 = pv1Var;
            this.M3 = xa7Var2;
            if (yv1Var == null || !yv1Var.B4 || yv1Var.q4 != xa7Var) {
                Q1(xa7Var, true, true);
            }
        } else if (this.L3 == this.e3) {
            this.L3 = null;
            this.M3 = null;
            this.N3 = null;
            Q1(this.O3, true, false);
            this.O3 = null;
        } else {
            this.L3 = null;
            this.N3 = null;
            this.M3 = null;
        }
        N(true);
        yz1 yz1Var = this.R3;
        TL_stories.StoryItem j0 = yz1Var != null ? yz1Var.j0() : null;
        MediaController x = MediaController.x();
        xa7 threadMessage = getThreadMessage();
        x.q1 = xa7Var;
        x.r1 = threadMessage;
        x.s1 = j0;
        F2(z);
    }

    public final boolean e3() {
        return d3() ? this.w7 : this.S;
    }

    public final void f0() {
        if (this.i1 != null) {
            return;
        }
        sx1 sx1Var = new sx1(this, getContext(), (byte) 3);
        this.i1 = sx1Var;
        byte b = 0;
        sx1Var.setVisibility(this.T3 == null ? 8 : 0);
        this.i1.setFocusable(true);
        this.i1.setFocusableInTouchMode(true);
        this.i1.setClickable(true);
        this.q2.addView(this.i1, nqh.e(-1, 44, 80));
        sa9 sa9Var = new sa9(getContext());
        this.k1 = sa9Var;
        sa9Var.setScaleType(ImageView.ScaleType.CENTER);
        this.k1.f(R.raw.chat_audio_record_delete_2, 28, 28, null);
        this.k1.getAnimatedDrawable().q0 = true;
        this.H5 = this.k1.getAnimatedDrawable();
        L2();
        this.k1.setContentDescription(ki6.M0(2131751521, "Delete"));
        sa9 sa9Var2 = this.k1;
        int i = aje.c6;
        wu9 d0 = aje.d0(M0(i), 1, -1);
        yje M = cke.M(i);
        wie wieVar = this.N4;
        cke.R(sa9Var2, d0, null, M, wieVar);
        this.i1.addView(this.k1, nqh.c(44.0f, 44));
        this.k1.setOnClickListener(new tw1(this, (byte) 17));
        fy1 fy1Var = new fy1(this, getContext());
        this.j1 = fy1Var;
        fy1Var.setVisibility(4);
        fy1 fy1Var2 = this.j1;
        fy1Var2.W = !this.l6;
        fy1Var2.setRoundFrames(true);
        this.j1.setDelegate(new gy1(this, b));
        this.i1.addView(this.j1, nqh.d(-1, -1.0f, 19, 56.0f, 0.0f, 8.0f, 0.0f));
        Context context = getContext();
        mdf mdfVar = new mdf(context);
        TextPaint textPaint = new TextPaint(1);
        mdfVar.d = textPaint;
        mdfVar.e = -1L;
        textPaint.setTextSize(nm.M(14.0f));
        mdfVar.b = context.getDrawable(R.drawable.tooltip_arrow);
        mdfVar.a = aje.Z(nm.M(5.0f), aje.v0(null, aje.bg, false));
        mdfVar.b();
        mdfVar.setTime(0);
        this.j1.setTimeHintView(mdfVar);
        this.e2.addView(mdfVar, nqh.d(-1, -2.0f, 80, 0.0f, 0.0f, 0.0f, 52.0f));
        fe9 fe9Var = new fe9(getContext(), wieVar);
        this.l1 = fe9Var;
        this.i1.addView(fe9Var, nqh.d(-1, 32.0f, 19, 44.0f, 0.0f, 4.0f, 0.0f));
        G2(this.t7);
    }

    public final boolean f1() {
        return e() || this.i9.f;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final void f2(int i, boolean z) {
        byte b = 0;
        boolean z2 = i != 0;
        if (z2 != (this.J2 != 0)) {
            ValueAnimator valueAnimator = this.z0;
            if (valueAnimator != null) {
                valueAnimator.removeAllListeners();
                this.z0.cancel();
            }
            if (z) {
                ValueAnimator ofFloat = ValueAnimator.ofFloat(this.A0, z2 ? 1.0f : 0.0f);
                this.z0 = ofFloat;
                ofFloat.addUpdateListener(new pw1(this, (byte) 11));
                this.z0.addListener(new px1(this, z2, b));
                this.z0.setDuration(220L);
                this.z0.setInterpolator(h63.f);
                this.z0.start();
            } else {
                this.A0 = z2 ? 1.0f : 0.0f;
                oz1 oz1Var = this.Y0;
                if (oz1Var != null) {
                    oz1Var.Y();
                }
            }
        }
        this.J2 = i;
    }

    public final void f3() {
        ArrayList arrayList = this.o8;
        if (arrayList != null && this.p8) {
            int size = arrayList.size();
            int i = 0;
            while (i < size) {
                Object obj = arrayList.get(i);
                i++;
                ((Bitmap) obj).recycle();
            }
        }
        this.o8 = null;
        this.p8 = false;
    }

    public final ValueAnimator g0() {
        float f;
        float f2;
        float f3;
        int i;
        int i2;
        float f4;
        int i3;
        int i4;
        float f5;
        float f6;
        float f7;
        float f8;
        float f9;
        float v3;
        int i5;
        int i6;
        float f10;
        float f11;
        float f12;
        float f13;
        float f14;
        float A;
        int i7;
        this.b6 = false;
        if (this.d2 == null || this.F2 == null || this.G1 || !crh.e(360928) || !this.F2.isShown()) {
            return null;
        }
        RecordCircle recordCircle = this.F2;
        if (recordCircle.R || recordCircle.getWidth() <= 0) {
            return null;
        }
        if (this.d2.getVisibility() != 0) {
            this.d2.setVisibility(0);
        }
        this.d2.animate().cancel();
        this.d2.setScaleX(1.0f);
        this.d2.setScaleY(1.0f);
        this.d2.getLocationInWindow(new int[2]);
        this.F2.getLocationInWindow(new int[2]);
        float width = (this.d2.getWidth() / 2.0f) + (r5[0] - r6[0]);
        float measuredHeight = ((this.d2.getMeasuredHeight() / 2.0f) - nm.M(3.0f)) + (r5[1] - r6[1]);
        RecordCircle recordCircle2 = this.F2;
        float f15 = recordCircle2.N;
        float f16 = recordCircle2.O;
        float max = (Math.max(recordCircle2.P, nm.M(10.0f)) * 1.5f) + nm.M(6.0f);
        int ceil = (int) Math.ceil(max * 2.0f);
        try {
            Bitmap createBitmap = Bitmap.createBitmap(ceil, ceil, Bitmap.Config.ARGB_8888);
            float f17 = f15 - max;
            float f18 = f16 - max;
            Canvas canvas = new Canvas(createBitmap);
            canvas.translate(-f17, -f18);
            this.F2.draw(canvas);
            int[] iArr = new int[ceil * ceil];
            createBitmap.getPixels(iArr, 0, ceil, 0, 0, ceil, ceil);
            int i8 = ceil;
            int max2 = Math.max(1, Math.round(nm.p * 0.75f));
            int i9 = 0;
            for (int i10 = 0; i10 < i8; i10 += max2) {
                for (int i11 = 0; i11 < i8; i11 += max2) {
                    if ((iArr[(i10 * i8) + i11] >>> 24) > 24) {
                        i9++;
                    }
                }
            }
            if (i9 == 0) {
                createBitmap.recycle();
                return null;
            }
            int M0 = M0(aje.Of) | (-16777216);
            float[] fArr = {-0.24f, -0.17f, -0.11f, -0.06f, -0.02f, 0.03f, 0.08f, 0.13f};
            int[] iArr2 = new int[8];
            int i12 = 0;
            for (int i13 = 8; i12 < i13; i13 = 8) {
                float f19 = fArr[i12];
                if (f19 < 0.0f) {
                    f19 = -f19;
                    i7 = -16777216;
                } else {
                    i7 = -1;
                }
                iArr2[i12] = ro2.f(f19, M0, i7);
                i12++;
            }
            int[] iArr3 = new int[i9];
            int i14 = 0;
            int i15 = 0;
            while (i14 < i8) {
                int i16 = 0;
                while (i16 < i8) {
                    int i17 = iArr[(i14 * i8) + i16];
                    int[] iArr4 = iArr3;
                    int i18 = i14;
                    if ((i17 >>> 24) > 24) {
                        iArr4[i15] = w3(i17);
                        i15++;
                    }
                    i16 += max2;
                    iArr3 = iArr4;
                    i14 = i18;
                }
                i14 += max2;
            }
            int[] iArr5 = iArr3;
            Arrays.sort(iArr5);
            int[] iArr6 = new int[8];
            int i19 = 0;
            for (int i20 = 8; i19 < i20; i20 = i20) {
                int i21 = i19 + 1;
                iArr6[i19] = iArr5[Math.min(i9 - 1, (i21 * i9) / 8)];
                i19 = i21;
            }
            r3b r3bVar = this.O5;
            if (r3bVar == null) {
                r3bVar = new r3b(2400);
                this.O5 = r3bVar;
            }
            r3bVar.a();
            this.O5.e(false);
            r3b r3bVar2 = this.O5;
            r3bVar2.u = iArr2;
            r3bVar2.t = true;
            r3bVar2.v = aje.I.o() ? 0.12f : 0.0f;
            this.O5.U = 0L;
            float f20 = -nm.M(2400.0f);
            int i22 = i9;
            if (SystemClock.uptimeMillis() - this.L5 < 80) {
                f = this.N5;
                f2 = 0.0f;
            } else {
                f = 0.0f;
                f2 = 0.0f;
            }
            float max3 = Math.max(f20, Math.min(f2, f));
            boolean z = max3 < ((float) (-nm.M(150.0f)));
            this.P5 = z ? max3 : 0.0f;
            this.Q5 = AnimationUtils.currentAnimationTimeMillis();
            float f21 = z ? 0.12f : 0.2f;
            r3b r3bVar3 = this.O5;
            r3bVar3.T = 0.0f;
            r3bVar3.S = 0.0f;
            float f22 = i22;
            float min = Math.min(1.0f, 1400.0f / f22);
            float f23 = nm.p;
            this.U5 = f17;
            boolean z2 = z;
            this.V5 = i8 + f17;
            float[] fArr2 = new float[2400];
            float f24 = width;
            int i23 = 0;
            int i24 = 0;
            int i25 = 0;
            while (true) {
                f3 = f15;
                if (i23 >= i8) {
                    break;
                }
                int i26 = 2400;
                float f25 = 0.3f;
                if (i24 >= 2400) {
                    break;
                }
                float f26 = f16;
                int i27 = 0;
                while (i27 < i8 && i24 < i26) {
                    int i28 = iArr[(i23 * i8) + i27];
                    int i29 = i24;
                    int i30 = i28 >>> 24;
                    if (i30 <= 24) {
                        i6 = i23;
                        f13 = f18;
                    } else {
                        int i31 = i25 + 1;
                        int i32 = i31 * 7;
                        if (v3(i32 + 3) > (((i30 * 0.7f) / 255.0f) + f25) * min) {
                            i6 = i23;
                            f13 = f18;
                            i25 = i31;
                        } else {
                            float v32 = v3(i32 + 11);
                            float v33 = v3(i32 + 12);
                            float v34 = v3(i32 + 14);
                            float f27 = i27 + f17;
                            float f28 = v32 - 0.5f;
                            i5 = i27;
                            float f29 = max2;
                            float f30 = (f28 * f29) + f27;
                            float f31 = i23 + f18;
                            i6 = i23;
                            float f32 = v33 - 0.5f;
                            float f33 = (f32 * f29) + f31;
                            float f34 = this.U5;
                            f10 = f21;
                            f11 = min;
                            float i33 = Utilities.i((f30 - f34) / (this.V5 - f34), 1.0f, 0.0f);
                            float f35 = (0.03f * v34) + (i33 * f10) + 0.04f;
                            float min2 = (Math.min(f35, 0.09f) * this.P5) + f30;
                            f12 = f24;
                            float y = h50.y(f32, 3.0f, f23, f12);
                            float y2 = h50.y(f28, 2.0f, f23, measuredHeight);
                            if (z2) {
                                A = z3(min2, f33, y, y2, max3, v3(i32 + 15));
                                f13 = f18;
                                f14 = f17;
                                this.O5.k(min2, f33, mq1.g(v32, 0.2f, 0.38f, min2 - y, y), Math.min(f33, measuredHeight) - (((v34 * 10.0f) + 6.0f) * f23), y, y2, A, f35, u3(iArr6, w3(i28)));
                                r3b r3bVar4 = this.O5;
                                float abs = (Math.abs(y - min2) * 1.35f) / A;
                                r3bVar4.f(Math.max(-abs, Math.min(abs, max3)));
                            } else {
                                f13 = f18;
                                f14 = f17;
                                A = emb.A(i33, 0.16f, 0.92f, (v3(i32 + 15) * 0.16f) + 0.5f);
                                this.O5.k(min2, f33, mq1.g(v32, 0.25f, f25, f12 - min2, min2), Math.min(f33, measuredHeight) - (((v34 * 22.0f) + 8.0f) * f23), y, y2, A, f35, u3(iArr6, w3(i28)));
                            }
                            i24 = i29 + 1;
                            fArr2[i29] = (A * 0.95f) + f35;
                            i25 = i31;
                            i27 = i5 + max2;
                            f24 = f12;
                            i23 = i6;
                            f21 = f10;
                            min = f11;
                            f18 = f13;
                            f17 = f14;
                            i26 = 2400;
                            f25 = 0.3f;
                        }
                    }
                    i5 = i27;
                    f10 = f21;
                    f11 = min;
                    f14 = f17;
                    f12 = f24;
                    i24 = i29;
                    i27 = i5 + max2;
                    f24 = f12;
                    i23 = i6;
                    f21 = f10;
                    min = f11;
                    f18 = f13;
                    f17 = f14;
                    i26 = 2400;
                    f25 = 0.3f;
                }
                i23 += max2;
                f24 = f24;
                f15 = f3;
                f16 = f26;
                i24 = i24;
                f21 = f21;
                min = min;
                f18 = f18;
                f17 = f17;
            }
            float f36 = f18;
            float f37 = f16;
            float f38 = f17;
            float f39 = f24;
            float min3 = Math.min(1.0f, 650.0f / f22);
            int i34 = 0;
            int i35 = 0;
            while (i34 < i8) {
                if (i24 >= 2400) {
                    break;
                }
                int i36 = 0;
                for (int i37 = 2400; i36 < i8 && i24 < i37; i37 = 2400) {
                    int i38 = iArr[(i34 * i8) + i36];
                    int i39 = i38 >>> 24;
                    float f40 = min3;
                    if (i39 > 24) {
                        i35++;
                        int i40 = i35 * 13;
                        if (v3(i40 + 5) <= (((i39 * 0.7f) / 255.0f) + 0.3f) * f40) {
                            float v35 = v3(i40 + 6);
                            float v36 = v3(i40 + 7);
                            float v37 = v3(i40 + 8);
                            i = i8;
                            float f41 = v35 - 0.5f;
                            int i41 = i24;
                            float f42 = max2;
                            float f43 = (f41 * f42) + f38 + i36;
                            i3 = max2;
                            float f44 = f36 + i34;
                            i2 = i34;
                            float f45 = v36 - 0.5f;
                            float f46 = (f42 * f45) + f44;
                            float f47 = f43 - f3;
                            float f48 = f46 - f37;
                            float sqrt = (float) Math.sqrt((f48 * f48) + (f47 * f47));
                            if (sqrt < nm.M(1.0f)) {
                                double d = v37 * 3.141592653589793d * 2.0d;
                                float cos = (float) Math.cos(d);
                                f6 = (float) Math.sin(d);
                                f7 = cos;
                            } else {
                                f6 = f48 / sqrt;
                                f7 = f47 / sqrt;
                            }
                            float v38 = ((v3(i40 + 9) * 13.0f) + 7.0f) * f23 * (z2 ? 0.6f : 1.0f);
                            float f49 = v37 * 0.05f;
                            float f50 = f7;
                            float min4 = (Math.min(f49, 0.09f) * this.P5) + f43;
                            float y3 = h50.y(f45, 3.0f, f23, f39);
                            float y4 = h50.y(f41, 2.0f, f23, measuredHeight);
                            if (z2) {
                                f8 = f49;
                                f5 = max3;
                                v3 = z3(min4, f46, y3, y4, max3, v3(i40 + 10)) * 1.08f;
                                f4 = f23;
                                f9 = f6;
                                this.O5.k(min4, f46, mq1.g(v35, 0.2f, 0.38f, min4 - y3, y3), Math.min(f46, measuredHeight) - (((v36 * 10.0f) + 6.0f) * f4), y3, y4, v3, f8, u3(iArr6, w3(i38)));
                                r3b r3bVar5 = this.O5;
                                float abs2 = (Math.abs(y3 - min4) * 1.35f) / v3;
                                r3bVar5.f(Math.max(-abs2, Math.min(abs2, f5)));
                            } else {
                                f8 = f49;
                                f4 = f23;
                                f9 = f6;
                                f5 = max3;
                                v3 = (v3(i40 + 10) * 0.2f) + 0.56f;
                                this.O5.k(min4, f46, mq1.g(v35, 0.25f, 0.3f, f39 - min4, min4), Math.min(f46, measuredHeight) - (((v36 * 22.0f) + 8.0f) * f4), y3, y4, v3, f8, u3(iArr6, w3(i38)));
                            }
                            r3b r3bVar6 = this.O5;
                            int i42 = r3bVar6.D;
                            int i43 = ((i42 + r15) - 1) % r3bVar6.c;
                            r3bVar6.x[i43] = f50 * v38;
                            r3bVar6.y[i43] = f9 * v38;
                            i4 = i41 + 1;
                            fArr2[i41] = (v3 * 0.95f) + f8;
                            i36 += i3;
                            i24 = i4;
                            max3 = f5;
                            f23 = f4;
                            min3 = f40;
                            i8 = i;
                            max2 = i3;
                            i34 = i2;
                        }
                    }
                    i = i8;
                    i2 = i34;
                    f4 = f23;
                    i3 = max2;
                    i4 = i24;
                    f5 = max3;
                    i36 += i3;
                    i24 = i4;
                    max3 = f5;
                    f23 = f4;
                    min3 = f40;
                    i8 = i;
                    max2 = i3;
                    i34 = i2;
                }
                int i44 = max2;
                i34 += i44;
                max3 = max3;
                f23 = f23;
                min3 = min3;
                i8 = i8;
                i24 = i24;
                max2 = i44;
            }
            if (i24 == 0) {
                createBitmap.recycle();
                return null;
            }
            Arrays.sort(fArr2, 0, i24);
            int i45 = i24 - 1;
            float f51 = i24;
            this.X5 = fArr2[Math.min(i45, (int) (0.72f * f51))] * 1000.0f;
            float f52 = fArr2[Math.min(i45, (int) (f51 * 0.95f))] * 1000.0f;
            this.Y5 = f52;
            float f53 = this.X5;
            this.Z5 = (Math.max(60.0f, f52 - f53) * 0.7f) + f53;
            this.R5 = createBitmap;
            this.S5 = f38;
            this.T5 = f36;
            this.W5 = 0.0f;
            if (z2) {
                this.O5.U = this.Q5;
            }
            this.a6 = true;
            RecordCircle recordCircle3 = this.F2;
            recordCircle3.S = true;
            recordCircle3.invalidate();
            this.d2.f();
            this.n = 0.0f;
            this.h = 0.55f;
            E2();
            float f54 = this.Y5 + 260.0f + 16.0f;
            ValueAnimator ofFloat = ValueAnimator.ofFloat(0.0f, f54);
            ofFloat.setDuration((long) f54);
            ofFloat.setInterpolator(new LinearInterpolator());
            ofFloat.addUpdateListener(new uw1(this, this.d2, nm.M(3.0f) + nm.M(12.0f), this.F2));
            ofFloat.addListener(new px1(this));
            return ofFloat;
        } catch (Throwable unused) {
            return null;
        }
    }

    public final boolean g1() {
        View view = this.y2;
        return view != null && view.getVisibility() == 0;
    }

    public final void g2(boolean z, boolean z2, boolean z3, boolean z4) {
        final byte b = 1;
        ib ibVar = this.b0;
        if ((ibVar != null && ibVar.f) || this.d4 || this.Y0 == null) {
            return;
        }
        if (z3 || this.r4 != z) {
            this.r4 = z;
            yz1 yz1Var = this.R3;
            if (yz1Var != null) {
                yz1Var.B0();
            }
            Point point = nm.q;
            final int i = point.x > point.y ? this.q3 : this.p3;
            AnimatorSet animatorSet = this.t4;
            if (animatorSet != null) {
                animatorSet.cancel();
                this.t4 = null;
            }
            boolean z5 = this.r4;
            byte b2 = 3;
            cp cpVar = this.C4;
            byte b3 = 2;
            qy1 qy1Var = this.l4;
            final byte b4 = 0;
            zua zuaVar = this.e2;
            if (z5) {
                if (z4) {
                    yv7.e().k(yv7.l1, 1);
                }
                int height = zuaVar.getHeight();
                this.g2 = height;
                int M = ((((height - nm.m) - nm.n) - nm.M(6.0f)) - org.telegram.ui.ActionBar.a.getCurrentActionBarHeight()) - getHeight();
                this.v4 = M;
                if (this.J2 == 2) {
                    this.v4 = Math.min(M, nm.M(175.0f) + i);
                }
                if (this.d9 == null) {
                    this.Y0.getLayoutParams().height = this.v4;
                }
                zuaVar.requestLayout();
                if (this.l6) {
                    zuaVar.setForeground(new oc1(this));
                }
                uy1 uy1Var = this.I0;
                if (uy1Var != null) {
                    int selectionStart = uy1Var.getSelectionStart();
                    int selectionEnd = this.I0.getSelectionEnd();
                    uy1 uy1Var2 = this.I0;
                    uy1Var2.setText(uy1Var2.getText());
                    this.I0.setSelection(selectionStart, selectionEnd);
                }
                if (z2) {
                    AnimatorSet animatorSet2 = new AnimatorSet();
                    l0g l0gVar = this.d9;
                    int i2 = this.v4 - i;
                    if (l0gVar != null) {
                        animatorSet2.playTogether(ValueAnimator.ofInt(-i2), ValueAnimator.ofInt(-(this.v4 - i)), ObjectAnimator.ofFloat(this.x4, "animationProgress", 1.0f));
                    } else {
                        animatorSet2.playTogether(ObjectAnimator.ofInt(this, qy1Var, -i2), ObjectAnimator.ofInt(this.Y0, qy1Var, -(this.v4 - i)), ObjectAnimator.ofFloat(this.x4, "animationProgress", 1.0f));
                    }
                    animatorSet2.setDuration(300L);
                    animatorSet2.setInterpolator(h63.f);
                    if (this.d9 == null) {
                        ((ObjectAnimator) animatorSet2.getChildAnimations().get(0)).addUpdateListener(new ValueAnimator.AnimatorUpdateListener(this) { // from class: gx1
                            public final /* synthetic */ ChatActivityEnterView b;

                            {
                                this.b = this;
                            }

                            @Override // android.animation.ValueAnimator.AnimatorUpdateListener
                            public final void onAnimationUpdate(ValueAnimator valueAnimator) {
                                byte b5 = b4;
                                int i3 = i;
                                ChatActivityEnterView chatActivityEnterView = this.b;
                                switch (b5) {
                                    case 0:
                                        float f = ChatActivityEnterView.s9;
                                        chatActivityEnterView.u4 = Math.abs(chatActivityEnterView.getTranslationY() / (-(chatActivityEnterView.v4 - i3)));
                                        chatActivityEnterView.e2.invalidate();
                                        break;
                                    default:
                                        float f2 = ChatActivityEnterView.s9;
                                        chatActivityEnterView.u4 = chatActivityEnterView.getTranslationY() / (-(chatActivityEnterView.v4 - i3));
                                        chatActivityEnterView.e2.invalidate();
                                        break;
                                }
                            }
                        });
                    }
                    animatorSet2.addListener(new qx1(this, b3));
                    this.t4 = animatorSet2;
                    this.Y0.setLayerType(2, null);
                    cpVar.d();
                    this.u4 = 0.0f;
                    zuaVar.invalidate();
                    animatorSet2.start();
                } else {
                    this.u4 = 1.0f;
                    if (this.d9 == null) {
                        setTranslationY(-(this.v4 - i));
                        this.Y0.setTranslationY(-(this.v4 - i));
                    }
                    AnimatedArrowDrawable animatedArrowDrawable = this.x4;
                    if (animatedArrowDrawable != null) {
                        animatedArrowDrawable.setAnimationProgress(1.0f);
                    }
                }
                l0g l0gVar2 = this.d9;
                if (l0gVar2 != null) {
                    ((o0g) l0gVar2).h(this.v4);
                }
            } else {
                if (z4) {
                    yv7.e().k(yv7.m1, 1);
                }
                if (z2) {
                    this.s4 = true;
                    AnimatorSet animatorSet3 = new AnimatorSet();
                    if (this.d9 != null) {
                        animatorSet3.playTogether(ValueAnimator.ofInt(0), ValueAnimator.ofInt(0), ObjectAnimator.ofFloat(this.x4, "animationProgress", 0.0f));
                    } else {
                        animatorSet3.playTogether(ObjectAnimator.ofInt(this, qy1Var, 0), ObjectAnimator.ofInt(this.Y0, qy1Var, 0), ObjectAnimator.ofFloat(this.x4, "animationProgress", 0.0f));
                    }
                    animatorSet3.setDuration(300L);
                    animatorSet3.setInterpolator(h63.f);
                    if (this.d9 == null) {
                        ((ObjectAnimator) animatorSet3.getChildAnimations().get(0)).addUpdateListener(new ValueAnimator.AnimatorUpdateListener(this) { // from class: gx1
                            public final /* synthetic */ ChatActivityEnterView b;

                            {
                                this.b = this;
                            }

                            @Override // android.animation.ValueAnimator.AnimatorUpdateListener
                            public final void onAnimationUpdate(ValueAnimator valueAnimator) {
                                byte b5 = b;
                                int i3 = i;
                                ChatActivityEnterView chatActivityEnterView = this.b;
                                switch (b5) {
                                    case 0:
                                        float f = ChatActivityEnterView.s9;
                                        chatActivityEnterView.u4 = Math.abs(chatActivityEnterView.getTranslationY() / (-(chatActivityEnterView.v4 - i3)));
                                        chatActivityEnterView.e2.invalidate();
                                        break;
                                    default:
                                        float f2 = ChatActivityEnterView.s9;
                                        chatActivityEnterView.u4 = chatActivityEnterView.getTranslationY() / (-(chatActivityEnterView.v4 - i3));
                                        chatActivityEnterView.e2.invalidate();
                                        break;
                                }
                            }
                        });
                    }
                    animatorSet3.addListener(new qo(this, i, b2));
                    this.u4 = 1.0f;
                    zuaVar.invalidate();
                    this.t4 = animatorSet3;
                    this.Y0.setLayerType(2, null);
                    cpVar.d();
                    animatorSet3.start();
                } else {
                    this.u4 = 0.0f;
                    if (this.d9 == null) {
                        setTranslationY(0.0f);
                        this.Y0.setTranslationY(0.0f);
                        this.Y0.getLayoutParams().height = i;
                    }
                    zuaVar.requestLayout();
                    zuaVar.setForeground(null);
                    zuaVar.setWillNotDraw(false);
                    AnimatedArrowDrawable animatedArrowDrawable2 = this.x4;
                    if (animatedArrowDrawable2 != null) {
                        animatedArrowDrawable2.setAnimationProgress(0.0f);
                    }
                }
                l0g l0gVar3 = this.d9;
                if (l0gVar3 != null) {
                    ((o0g) l0gVar3).h(i);
                }
            }
            vx1 vx1Var = this.W0;
            if (vx1Var != null) {
                if (this.r4) {
                    vx1Var.setContentDescription(ki6.M0(2131754889, "AccDescrCollapsePanel"));
                } else {
                    vx1Var.setContentDescription(ki6.M0(2131754879, "AccDescrExpandPanel"));
                }
            }
        }
    }

    public final void g3(boolean z) {
        if (this.G7) {
            ValueAnimator[] valueAnimatorArr = {this.N7, this.O7, this.P7, this.Q7};
            for (int i = 0; i < 4; i++) {
                ValueAnimator valueAnimator = valueAnimatorArr[i];
                if (valueAnimator != null) {
                    valueAnimator.cancel();
                }
            }
            if (!z) {
                a3();
                return;
            }
            tb2 I0 = I0();
            if (I0 != null && !this.v8) {
                I0.setInputBubbleExtraAlpha(1.0f);
            }
            l3(this.v8 ? Math.max(0L, 1000 - (SystemClock.uptimeMillis() - this.u8)) : 0L);
        }
    }

    public ib getAdjustPanLayoutHelper() {
        return this.b0;
    }

    public int getAnimatedTop() {
        return this.L2;
    }

    public ImageView getAttachButton() {
        return this.j2;
    }

    public View getAudioVideoButtonContainer() {
        return this.d1;
    }

    public int getBackgroundTop() {
        int top = getTop();
        View view = this.y2;
        return (view == null || view.getVisibility() != 0) ? top : top + this.y2.getLayoutParams().height;
    }

    public dw1 getBotWebViewButton() {
        if (this.o0 == null) {
            dw1 dw1Var = new dw1(getContext());
            this.o0 = dw1Var;
            dw1Var.setVisibility(8);
            Y();
            this.o0.setBotMenuButton(this.p0);
            this.q2.addView(this.o0, nqh.e(-1, -1, 80));
        }
        return this.o0;
    }

    public int getCursorPosition() {
        uy1 uy1Var = this.I0;
        if (uy1Var == null) {
            return 0;
        }
        return uy1Var.getSelectionStart();
    }

    public CharSequence getDraftMessage() {
        if (this.R2 != null) {
            if (TextUtils.isEmpty(this.N2)) {
                return null;
            }
            return this.N2;
        }
        if (this.I0 == null || !O0()) {
            return null;
        }
        return this.I0.getText();
    }

    @Override // cnb
    public float getEditFieldBottomOffset() {
        if (this.I0 == null) {
            return 0.0f;
        }
        return ((FrameLayout.LayoutParams) r1.getLayoutParams()).bottomMargin - nm.M(1.5f);
    }

    @Override // cnb
    public Editable getEditText() {
        uy1 uy1Var = this.I0;
        if (uy1Var == null) {
            return null;
        }
        return uy1Var.getText();
    }

    public xa7 getEditingMessageObject() {
        return this.R2;
    }

    public long getEffectId() {
        return this.G8;
    }

    public View getEmojiButton() {
        return this.U0;
    }

    public int getEmojiPadding() {
        return this.s3;
    }

    public t54 getEmojiView() {
        return this.Y0;
    }

    public float getExitTransition() {
        return this.d5;
    }

    @Override // cnb
    public CharSequence getFieldText() {
        if (this.I0 == null || !O0()) {
            return null;
        }
        return this.I0.getText();
    }

    public int getHeightWithTopView() {
        int measuredHeight = getMeasuredHeight();
        View view = this.y2;
        return (view == null || view.getVisibility() != 0) ? measuredHeight : (int) (measuredHeight - ((1.0f - getTopViewEnterProgress()) * this.y2.getLayoutParams().height));
    }

    public long getLineAnimationDelay() {
        return 0L;
    }

    public float getLockAnimatedTranslation() {
        return this.c5;
    }

    /* JADX WARN: Code restructure failed: missing block: B:33:0x007a, code lost:
    
        if (r6.W3 == null) goto L31;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public int getMessagesCount() {
        bb7 bb7Var;
        za7 za7Var;
        yv1 yv1Var = this.H3;
        int size = (yv1Var == null || (bb7Var = yv1Var.C5) == null || (za7Var = bb7Var.b) == null) ? 0 : za7Var.g.size();
        uy1 uy1Var = this.I0;
        if (uy1Var == null || TextUtils.isEmpty(uy1Var.getText())) {
            if (this.V3 == null) {
            }
            size++;
        } else {
            String obj = this.I0.getText().toString();
            is3 is3Var = vfa.M;
            String trim = obj.trim();
            if (trim.length() != 0) {
                while (obj.startsWith("\n")) {
                    obj = obj.substring(1);
                }
                while (obj.endsWith("\n")) {
                    obj = du2.n(1, 0, obj);
                }
                trim = obj;
            }
            int x1 = gj7.w1(this.V.a).x1();
            if (trim.length() != 0) {
                size += (int) Math.ceil(trim.length() / x1);
            }
            size++;
        }
        return Math.max(1, size);
    }

    public RecordCircle getRecordCircle() {
        return this.F2;
    }

    public long getRecordTimerStartTime() {
        h02 h02Var = this.c1;
        if (h02Var == null || !h02Var.a) {
            return 0L;
        }
        return h02Var.d;
    }

    public xa7 getReplyingMessageObject() {
        return this.L3;
    }

    public int getRestingFieldHeight() {
        uy1 uy1Var = this.I0;
        if (uy1Var == null) {
            return nm.M(44.0f);
        }
        FrameLayout.LayoutParams layoutParams = (FrameLayout.LayoutParams) uy1Var.getLayoutParams();
        return Math.max(nm.M(44.0f), this.I0.getLineHeight() + this.I0.getPaddingBottom() + this.I0.getPaddingTop() + layoutParams.topMargin + layoutParams.bottomMargin);
    }

    public int getSelectionLength() {
        uy1 uy1Var = this.I0;
        if (uy1Var == null) {
            return 0;
        }
        try {
            return uy1Var.getSelectionEnd() - this.I0.getSelectionStart();
        } catch (Exception e) {
            tg4.g(e, true);
            return 0;
        }
    }

    public View getSendButton() {
        return getSendButtonInternal().getVisibility() == 0 ? getSendButtonInternal() : this.d1;
    }

    public View getSendButtonInternal() {
        return this.N0;
    }

    public hd7 getSendMessageSuggestionParams() {
        yv1 yv1Var = this.H3;
        if (yv1Var != null) {
            return yv1Var.D5;
        }
        return null;
    }

    public long getSendMonoForumPeerId() {
        yv1 yv1Var = this.H3;
        if (yv1Var != null) {
            return yv1Var.t7();
        }
        return 0L;
    }

    public fga getSenderSelectView() {
        return this.t0;
    }

    public zua getSizeNotifierLayout() {
        return this.e2;
    }

    public float getSlideToCancelProgress() {
        return this.a5;
    }

    public CharSequence getSlowModeTimer() {
        if (this.K0 > 0) {
            return ((hua) this.J0.c).getText();
        }
        return null;
    }

    public long getStarsPrice() {
        yv1 yv1Var = this.H3;
        return yv1Var != null ? yv1Var.getMessagesController().Q1(yv1Var.a()) : gj7.w1(this.U).Q1(this.I3);
    }

    public Drawable getStickersArrowDrawable() {
        return this.x4;
    }

    public int getStickersExpandedHeight() {
        return this.v4;
    }

    public ImageView getSuggestButton() {
        return this.o2;
    }

    public TLRPC.TL_textWithEntities getTextWithEntities() {
        TLRPC.TL_textWithEntities tL_textWithEntities = new TLRPC.TL_textWithEntities();
        CharSequence[] charSequenceArr = {new SpannableStringBuilder(getEditText())};
        tL_textWithEntities.entities = sy6.e0(b6f.w0).Z(charSequenceArr, true, true);
        tL_textWithEntities.text = charSequenceArr[0].toString();
        return tL_textWithEntities;
    }

    public float getTopViewEnterProgress() {
        return this.g9.e;
    }

    public float getTopViewHeight() {
        View view = this.y2;
        if (view == null || view.getVisibility() != 0) {
            return 0.0f;
        }
        return this.y2.getLayoutParams().height;
    }

    public float getTopViewTranslation() {
        View view = this.y2;
        if (view == null || view.getVisibility() == 8) {
            return 0.0f;
        }
        return this.y2.getTranslationY();
    }

    public w0f getTrendingStickersAlert() {
        return this.S3;
    }

    public int getVisibleEmojiPadding() {
        if (this.a1) {
            return this.s3;
        }
        return 0;
    }

    public float getVisualHeight() {
        float f = this.L2;
        View view = this.y2;
        if (view != null && view.getVisibility() == 0) {
            f += (1.0f - getTopViewEnterProgress()) * this.y2.getLayoutParams().height;
        }
        return getMeasuredHeight() - f;
    }

    public float getVmButtonSlide() {
        int i = this.n5;
        if (i != 0) {
            this.R8 = i;
            this.S8 = SystemClock.uptimeMillis();
            return this.n5;
        }
        if (SystemClock.uptimeMillis() - this.S8 < 700) {
            return this.R8;
        }
        return 0.0f;
    }

    public final void h0() {
        t9 = new WeakReference(this);
        l lVar = this.G2;
        zua zuaVar = this.e2;
        if (lVar == null) {
            l lVar2 = new l(this, getContext());
            this.G2 = lVar2;
            lVar2.setVisibility(8);
            zuaVar.addView(this.G2, nqh.e(-1, -2, 80));
        }
        if (this.F2 != null) {
            return;
        }
        RecordCircle recordCircle = new RecordCircle(getContext());
        this.F2 = recordCircle;
        recordCircle.setVisibility(8);
        zuaVar.addView(this.F2, nqh.e(-1, -2, 80));
        n nVar = new n(this, getContext());
        this.U7 = nVar;
        zuaVar.addView(nVar, zuaVar.indexOfChild(this.F2), nqh.e(yv7.P2, yv7.P2, 51));
    }

    public final void h1(TLRPC.Document document, String str, sa7 sa7Var, boolean z, int i, int i2, Object obj, Long l, boolean z2) {
        if (this.K0 > 0 && !e()) {
            yz1 yz1Var = this.R3;
            if (yz1Var != null) {
                f02 f02Var = this.J0;
                yz1Var.D0(f02Var, ((hua) f02Var.c).getText(), true);
                return;
            }
            return;
        }
        if (this.J2 != 0) {
            f2(0, true);
            this.Y0.r(true);
            this.Y0.y();
        }
        g2(false, true, false, true);
        yz1 yz1Var2 = this.R3;
        TL_stories.StoryItem j0 = yz1Var2 != null ? yz1Var2.j0() : null;
        vfa B = vfa.B(this.U);
        long j = this.I3;
        xa7 xa7Var = this.L3;
        xa7 threadMessage = getThreadMessage();
        pv1 pv1Var = this.N3;
        boolean z3 = obj instanceof TLRPC.TL_messages_stickerSet;
        yv1 yv1Var = this.H3;
        B.t0(document, str, j, xa7Var, threadMessage, j0, pv1Var, sa7Var, z, i, i2, z3, obj, yv1Var != null ? yv1Var.h7() : null, l.longValue(), getSendMonoForumPeerId(), getSendMessageSuggestionParams());
        yz1 yz1Var3 = this.R3;
        if (yz1Var3 != null) {
            yz1Var3.o(null, true, i, 0, 0L);
        }
        if (z2) {
            setFieldText("");
        }
        sy6.e0(this.U).d(0, obj, document, (int) (System.currentTimeMillis() / 1000), false);
    }

    public final void h2(boolean z, boolean z2) {
        float f;
        float f2;
        if (this.p5 == z && z2) {
            return;
        }
        ImageView imageView = this.o2;
        byte b = 1;
        if (imageView == null) {
            if (!z && !this.o9) {
                return;
            }
            if (imageView == null) {
                ImageView imageView2 = new ImageView(getContext());
                this.o2 = imageView2;
                imageView2.setScaleType(ImageView.ScaleType.CENTER);
                ImageView imageView3 = this.o2;
                int i = aje.Fl;
                PorterDuff.Mode mode = PorterDuff.Mode.MULTIPLY;
                wie wieVar = this.N4;
                cke.s(imageView3, i, wieVar, mode);
                this.o2.setImageResource(R.drawable.input_suggest_paid_24);
                ImageView imageView4 = this.o2;
                int i2 = aje.c6;
                cke.R(imageView4, aje.d0(M0(i2), 1, -1), null, cke.M(i2), wieVar);
                if (this.o9) {
                    this.o2.setTranslationX(nm.M(42.0f));
                    this.r2.addView(this.o2, nqh.d(44, 44.0f, 85, 0.0f, 0.0f, 50.0f, 0.0f));
                } else {
                    this.h2.addView(this.o2, 0, nqh.o(44, 44));
                }
                this.o2.setOnClickListener(new tw1(this, b));
                this.o2.setContentDescription(ki6.M0(2131754917, null));
            }
        }
        boolean z3 = this.p5 != z;
        this.p5 = z;
        if (z) {
            f2 = 1.0f;
            f = 1.0f;
        } else {
            f = 0.6f;
            f2 = 0.0f;
        }
        this.o2.setEnabled(z);
        this.o2.setClickable(z);
        ValueAnimator valueAnimator = this.q5;
        if (valueAnimator != null) {
            valueAnimator.cancel();
            this.q5 = null;
        }
        if (z2) {
            if (this.o9) {
                this.o2.setVisibility(0);
            }
            ValueAnimator ofFloat = ValueAnimator.ofFloat(this.o2.getAlpha(), f2);
            this.q5 = ofFloat;
            ofFloat.addUpdateListener(new pw1(this, (byte) 16));
            this.q5.addListener(new px1(this, z, b));
            this.q5.setDuration(220L);
            this.q5.setInterpolator(h63.h);
            this.q5.start();
        } else {
            this.o2.setScaleX(f);
            this.o2.setScaleY(f);
            this.o2.setAlpha(f2);
            if (this.o9) {
                this.o2.setVisibility(z ? 0 : 8);
            }
        }
        G2(this.t7);
        if (z3) {
            Q(true);
        }
    }

    public final void h3() {
        ValueAnimator valueAnimator = this.f8;
        if (valueAnimator != null) {
            valueAnimator.cancel();
            this.f8 = null;
        }
        l lVar = this.G2;
        if (lVar == null || lVar.getAlpha() == 1.0f) {
            return;
        }
        this.G2.setAlpha(1.0f);
    }

    @Override // android.view.View
    public final boolean hasOverlappingRendering() {
        return false;
    }

    public final void i0() {
        if (this.h1 != null || getContext() == null) {
            return;
        }
        a6 a6Var = new a6(getContext(), (byte) 6);
        this.h1 = a6Var;
        a6Var.setClipChildren(false);
        this.h1.setVisibility(8);
        this.q2.addView(this.h1, nqh.c(44.0f, -1));
        this.h1.setOnTouchListener(new q8((byte) 26));
        a6 a6Var2 = this.h1;
        SlideTextView slideTextView = new SlideTextView(getContext());
        this.c2 = slideTextView;
        a6Var2.addView(slideTextView, nqh.d(-1, -1.0f, 0, 45.0f, 0.0f, 0.0f, 0.0f));
        LinearLayout linearLayout = new LinearLayout(getContext());
        this.d = linearLayout;
        linearLayout.setOrientation(0);
        this.d.setPadding(nm.M(13.0f), 0, 0, 0);
        this.d.setFocusable(false);
        LinearLayout linearLayout2 = this.d;
        d02 d02Var = new d02(this, getContext());
        this.d2 = d02Var;
        linearLayout2.addView(d02Var, nqh.t(28, 28, 16, 0, 0, 0, 0));
        this.d2.e(m0());
        this.d2.setOnClickListener(new tw1(this, (byte) 0));
        LinearLayout linearLayout3 = this.d;
        h02 h02Var = new h02(this, getContext());
        this.c1 = h02Var;
        linearLayout3.addView(h02Var, nqh.t(-1, -1, 16, 6, 0, 0, 0));
        this.h1.addView(this.d, nqh.e(-1, -1, 16));
    }

    public final void i1(TL_keyboard.KeyboardButton keyboardButton) {
        yv1 yv1Var;
        boolean z = this.L3 != null && (yv1Var = this.H3) != null && yv1Var.B4 && yv1Var.b() == ((long) this.L3.j1());
        xa7 xa7Var = ((this.L3 == null || z) && !sr0.d(this.U, this.I3)) ? fj3.y(this.I3) ? this.e3 : null : this.L3;
        xa7 xa7Var2 = this.L3;
        if (xa7Var2 == null || z) {
            xa7Var2 = this.e3;
        }
        boolean w0 = w0(keyboardButton, xa7Var, xa7Var2, null);
        if (this.L3 == null || z) {
            xa7 xa7Var3 = this.e3;
            if (xa7Var3 != null && xa7Var3.k.reply_markup.single_use) {
                if (w0) {
                    v1();
                } else {
                    o2(0, 0, true, true);
                }
                gj7.w1(this.U).d4.edit().putInt("answered_" + getTopicKeyString(), this.e3.j1()).commit();
            }
        } else {
            v1();
            Q1(this.O3, true, false);
        }
        yz1 yz1Var = this.R3;
        if (yz1Var != null) {
            yz1Var.o(null, true, 0, 0, 0L);
        }
    }

    public final void i2(boolean z, boolean z2) {
        hlf hlfVar;
        if (!this.M1 || (hlfVar = this.V1) == null) {
            this.W1 = false;
            return;
        }
        if (this.W1 == z && z2) {
            return;
        }
        this.W1 = z;
        fe9 fe9Var = this.l1;
        if (fe9Var != null) {
            hlfVar.c(Math.round(Math.max(1.0f, (fe9Var.w - fe9Var.s) * fe9Var.r)));
        }
        if (z) {
            nm.r(this.Z1);
        } else if (this.V1.c.hasFocus()) {
            nm.x1(this.V1.c);
            this.V1.c.clearFocus();
        }
        this.V1.setCollapsing(!z);
        this.V1.animate().cancel();
        this.V1.setAlpha(1.0f);
        this.V1.setVisibility(0);
        ValueAnimator valueAnimator = this.Y1;
        if (valueAnimator != null) {
            valueAnimator.cancel();
            this.Y1 = null;
        }
        float f = z ? 1.0f : 0.0f;
        if (z2) {
            ValueAnimator ofFloat = ValueAnimator.ofFloat(this.X1, f);
            this.Y1 = ofFloat;
            ofFloat.addUpdateListener(new pw1(this, (byte) 17));
            this.Y1.setDuration(360L);
            this.Y1.setInterpolator(h63.h);
            this.Y1.start();
        } else {
            w(f);
        }
        S2();
        l lVar = this.G2;
        if (lVar != null) {
            lVar.invalidate();
        }
    }

    public final void j(TLRPC.Document document) {
        sy6.e0(this.U).c(document, (int) (System.currentTimeMillis() / 1000), true);
        oz1 oz1Var = this.Y0;
        if (oz1Var == null || document == null) {
            return;
        }
        boolean isEmpty = oz1Var.m1.isEmpty();
        oz1Var.W();
        if (isEmpty) {
            oz1Var.X(false);
        }
    }

    public final void j0() {
        if (this.B2 != null || this.H3 == null) {
            return;
        }
        Drawable mutate = getContext().getResources().getDrawable(R.drawable.input_calendar1).mutate();
        Drawable mutate2 = getContext().getResources().getDrawable(R.drawable.input_calendar2).mutate();
        int i = aje.Fl;
        PorterDuff.Mode mode = PorterDuff.Mode.MULTIPLY;
        wie wieVar = this.N4;
        cke.x(this, mutate, i, wieVar, mode);
        cke.x(this, mutate2, aje.Uf, wieVar, mode);
        vo2 vo2Var = new vo2(mutate, mutate2);
        dy1 dy1Var = new dy1(this, getContext());
        this.B2 = dy1Var;
        dy1Var.setImageDrawable(vo2Var);
        this.B2.setVisibility(8);
        this.B2.setContentDescription(ki6.M0(2131745410, null));
        this.B2.setScaleType(ImageView.ScaleType.CENTER);
        dy1 dy1Var2 = this.B2;
        int i2 = aje.c6;
        cke.R(dy1Var2, aje.d0(M0(i2), 1, -1), null, cke.M(i2), wieVar);
        this.q2.addView(this.B2, 2, nqh.e(44, 44, 85));
        this.B2.setOnClickListener(new tw1(this, (byte) 5));
        this.B2.setTranslationX(0.0f);
    }

    public final qd j1() {
        qd qdVar = new qd(getContext());
        Drawable drawable = (Drawable) qdVar.b;
        qdVar.setBounds(0, 0, drawable.getIntrinsicWidth(), drawable.getIntrinsicHeight());
        nm.i3(new pd(qdVar, (byte) 2), 160L);
        return qdVar;
    }

    public final void j2(boolean z) {
        yv1 yv1Var;
        mq3 mq3Var;
        byte b = 1;
        boolean z2 = (z || this.v2) && (yv1Var = this.H3) != null && !yv1Var.C() && ((mq3Var = this.m1) == null || !mq3Var.o()) && !W0();
        if (this.w6 != z2) {
            if (z2) {
                gj7.w1(this.U).U1().b();
            }
            this.w6 = z2;
            ImageView imageView = this.l2;
            imageView.setVisibility(0);
            imageView.animate().alpha(z2 ? 1.0f : 0.0f).scaleX(z2 ? 1.0f : 0.6f).scaleY(z2 ? 1.0f : 0.6f).setInterpolator(h63.h).setDuration(420L).withEndAction(new vw1(this, z2, b)).start();
            if (!z2) {
                ym5 ym5Var = this.Q;
                if (ym5Var != null) {
                    ym5Var.f(true);
                    this.Q = null;
                    return;
                }
                return;
            }
            qd qdVar = this.k2;
            Objects.requireNonNull(qdVar);
            imageView.postDelayed(new pd(qdVar, (byte) 1), 220L);
            ym5 ym5Var2 = this.Q;
            if (ym5Var2 != null) {
                ym5Var2.f(true);
                this.Q = null;
            }
            if (gj7.g1().getInt("aihintshown", 0) < 3) {
                ym5 ym5Var3 = new ym5(getContext(), 3);
                this.Q = ym5Var3;
                ym5Var3.r(true);
                this.Q.v(ki6.M0(2131754989, null));
                setHintGlass(this.Q);
                this.Q.q(0.0f, (imageView.getWidth() / 2.0f) + nm.M(4.0f));
                addView(this.Q, nqh.d(-1, 200.0f, 48, 0.0f, -196.0f, 0.0f, 0.0f));
                ym5 ym5Var4 = this.Q;
                ym5Var4.u0 = new bx1(this, ym5Var3, b);
                ym5Var4.d = 4000L;
                ym5Var4.y();
                gj7.g1().edit().putInt("aihintshown", gj7.g1().getInt("aihintshown", 0) + 1).apply();
            }
        }
    }

    public final void k(TLRPC.Document document) {
        c0();
        oz1 oz1Var = this.Y0;
        int i = oz1Var.g1;
        sy6.e0(i).d(0, null, document, (int) (System.currentTimeMillis() / 1000), false);
        boolean isEmpty = oz1Var.n1.isEmpty();
        oz1Var.n1 = sy6.e0(i).k0(0, true);
        l54 l54Var = oz1Var.C0;
        if (l54Var != null) {
            l54Var.f();
        }
        if (isEmpty) {
            oz1Var.X(false);
        }
    }

    public final void k0() {
        if (this.t0 != null || getContext() == null) {
            return;
        }
        fga fgaVar = new fga(getContext());
        ImageReceiver imageReceiver = new ImageReceiver(fgaVar);
        fgaVar.a = imageReceiver;
        fgaVar.b = new sd0((wie) null);
        fgaVar.d = new Paint(1);
        Paint paint = new Paint(1);
        fgaVar.e = paint;
        imageReceiver.o0(nm.M(28.0f));
        paint.setStrokeWidth(nm.M(2.0f));
        paint.setStrokeCap(Paint.Cap.ROUND);
        paint.setStyle(Paint.Style.STROKE);
        fgaVar.updateColors();
        fgaVar.setContentDescription(ki6.a0("AccDescrSendAsPeer", null, 2131754770, ""));
        this.t0 = fgaVar;
        fgaVar.setOnClickListener(new tw1(this, (byte) 2));
        this.t0.setVisibility(8);
        this.q2.addView(this.t0, nqh.d(36, 36.0f, 83, 4.66f, 4.0f, 4.66f, 4.0f));
    }

    public final float k1(FrameLayout frameLayout) {
        float measuredHeight = getMeasuredHeight() - this.f9.f;
        float f = 0.0f;
        View view = frameLayout;
        while (view != null) {
            if (view == this) {
                return measuredHeight - f;
            }
            f += view.getTranslationY() + view.getTop();
            view = view.getParent() instanceof View ? (View) view.getParent() : null;
        }
        return frameLayout.getHeight() - nm.M(44.0f);
    }

    public final void k2(boolean z) {
        if (this.Q2 || this.N0 == null || getWidth() == 0) {
            return;
        }
        uy1 uy1Var = this.I0;
        Editable text = uy1Var != null ? uy1Var.getText() : null;
        if (text == null || TextUtils.isEmpty(text.toString().trim()) || this.T3 != null || c1()) {
            return;
        }
        StringBuilder sb = new StringBuilder(z ? "airewritehint_on_" : "airewritehint_off_");
        long j = r9;
        byte b = 0;
        if (j == 0) {
            try {
                j = org.telegram.messenger.a.b.getPackageManager().getPackageInfo(org.telegram.messenger.a.b.getPackageName(), 0).lastUpdateTime;
                r9 = j;
            } catch (Exception unused) {
                j = 1;
                r9 = 1L;
            }
        }
        sb.append(j);
        String sb2 = sb.toString();
        SharedPreferences g1 = gj7.g1();
        if (g1.getInt(sb2, 0) < 2) {
            ym5 ym5Var = this.I6;
            if (ym5Var != null && ym5Var.c0 && this.J6 == z) {
                return;
            }
            byte b2 = 1;
            g1.edit().putInt(sb2, g1.getInt(sb2, 0) + 1).apply();
            this.J6 = z;
            ym5 ym5Var2 = this.I6;
            if (ym5Var2 != null) {
                ym5Var2.f(true);
                this.I6 = null;
            }
            ym5 ym5Var3 = new ym5(getContext(), 3);
            this.I6 = ym5Var3;
            ym5Var3.s(13.0f);
            setHintGlass(ym5Var3);
            ym5Var3.r(true);
            ym5Var3.v(nm.X2(ki6.M0(z ? 2131755005 : 2131755006, null)));
            addView(ym5Var3, nqh.d(-1, 200.0f, 48, 0.0f, 0.0f, 0.0f, 0.0f));
            C1(ym5Var3);
            getViewTreeObserver().addOnPreDrawListener(new y(this, ym5Var3, b2));
            ym5Var3.u0 = new bx1(this, ym5Var3, b);
            ym5Var3.d = 3500L;
            ym5Var3.y();
        }
    }

    public final void k3() {
        RectF rectF = this.z8;
        RectF rectF2 = this.y8;
        int[] iArr = this.c8;
        int[] iArr2 = this.d8;
        Bitmap bitmap = this.w8;
        if (bitmap != null) {
            bitmap.recycle();
            this.w8 = null;
        }
        fy1 fy1Var = this.j1;
        if (fy1Var == null || fy1Var.getWidth() <= 0 || fy1Var.getHeight() <= 0 || !fy1Var.isShown()) {
            return;
        }
        try {
            this.w8 = Bitmap.createBitmap(fy1Var.getWidth(), fy1Var.getHeight(), Bitmap.Config.ARGB_8888);
            fy1Var.draw(new Canvas(this.w8));
            fy1Var.getLocationInWindow(iArr2);
            getLocationInWindow(iArr);
            rectF2.set(iArr2[0] - iArr[0], iArr2[1] - iArr[1], r7 + fy1Var.getWidth(), (iArr2[1] - iArr[1]) + fy1Var.getHeight());
            rectF.set(rectF2);
            if (fy1Var.a0) {
                fy1Var.g(rectF);
                float e = fy1Var.e();
                rectF.left = e;
                rectF.right = Math.max(e, fy1Var.f());
                rectF.offset(rectF2.left, rectF2.top);
            }
        } catch (Throwable unused) {
            this.w8 = null;
        }
    }

    public final void l(ImageView imageView) {
        if (imageView != null) {
            ArrayList arrayList = this.K8;
            if (arrayList.contains(imageView)) {
                return;
            }
            arrayList.add(imageView);
            if (this.J8 && aje.h1(this.N4)) {
                imageView.setLayerType(2, this.H8);
            }
        }
    }

    public final void l0() {
        ValueAnimator valueAnimator = this.V6;
        if (valueAnimator != null) {
            valueAnimator.cancel();
            this.V6 = null;
        }
        if (!this.x3) {
            s0(false, false);
            return;
        }
        if (this.T6) {
            this.U6 = 1.0f;
            this.K1 = SystemClock.uptimeMillis() + 1500;
        }
        this.T6 = false;
    }

    public final void l2() {
        yv1 yv1Var = this.H3;
        if (yv1Var == null || !pe2.V(yv1Var.e)) {
            return;
        }
        u41.b0(yv1Var).f(gj7.w1(this.U).r4.x1.f(), new lw1(this, (byte) 13)).j();
    }

    public final void l3(long j) {
        ValueAnimator valueAnimator = this.R7;
        if (valueAnimator != null) {
            valueAnimator.removeAllListeners();
            this.R7.removeAllUpdateListeners();
            this.R7.cancel();
        }
        this.M7 = 1.0f;
        ValueAnimator ofFloat = ValueAnimator.ofFloat(1.0f, 0.0f);
        this.R7 = ofFloat;
        ofFloat.addUpdateListener(new pw1(this, (byte) 0));
        this.R7.setStartDelay(j);
        this.R7.setDuration(this.v8 ? 250L : 200L);
        this.R7.setInterpolator(this.v8 ? h63.j : h63.h);
        this.R7.addListener(new qx1(this, (byte) 14));
        this.R7.start();
    }

    public final void m(boolean z) {
        yv1 yv1Var;
        if (this.C6 >= 0) {
            ConnectionsManager.getInstance(this.U).cancelRequest(this.C6, true);
            this.C6 = -1;
        }
        ey1 ey1Var = this.F6;
        if (ey1Var != null) {
            nm.r(ey1Var);
            this.F6 = null;
        }
        this.D6 = false;
        md mdVar = this.A6;
        if (mdVar != null) {
            mdVar.e(false);
        }
        o();
        if (!z || (yv1Var = this.H3) == null) {
            return;
        }
        u41.b0(yv1Var).Q(R.raw.error, 36, "Couldn't rewrite the message. It wasn't sent.").j();
    }

    public final boolean m0() {
        if (this.o1) {
            return (this.W2 && this.g1) ? false : true;
        }
        return false;
    }

    public final void m1() {
        m(false);
        ykf ykfVar = this.u1;
        byte b = 1;
        if (ykfVar != null) {
            ykfVar.f("destroy", true);
            blf blfVar = ykfVar.h;
            if (blfVar != null) {
                nm.F2(blfVar);
                ykfVar.h = null;
            }
            nkf nkfVar = ykfVar.R;
            if (nkfVar != null) {
                nm.F2(nkfVar);
                ykfVar.R = null;
            }
            this.u1 = null;
        }
        if (this.p1) {
            this.p1 = false;
            DictationAsr.t0(this.t1);
        }
        mq3 mq3Var = this.m1;
        if (mq3Var != null) {
            DictationAsr.t0(mq3Var.q0);
            mq3Var.l();
            vr3 vr3Var = mq3Var.I;
            if (vr3Var != null) {
                vr3Var.a();
            }
            tb2 tb2Var = mq3Var.e0;
            if (tb2Var != null) {
                tb2Var.f = null;
            }
            nm.F2(mq3Var.s);
            nm.F2(mq3Var.w);
            this.m1 = null;
        }
        fe9 fe9Var = this.l1;
        if (fe9Var != null) {
            fe9Var.W = true;
            ccf ccfVar = fe9Var.n;
            if (ccfVar != null) {
                ccfVar.t0(false);
                fe9Var.n.l0();
                fe9Var.n = null;
            }
        }
        if (this.l1 != null && this.T3 != null) {
            sy6 e0 = sy6.e0(this.U);
            long j = this.I3;
            yv1 yv1Var = this.H3;
            long b2 = (yv1Var == null || !yv1Var.B4) ? 0L : yv1Var.b();
            fe9 fe9Var2 = this.l1;
            float audioLeft = fe9Var2 == null ? 0.0f : fe9Var2.getAudioLeft();
            fe9 fe9Var3 = this.l1;
            e0.f2(audioLeft, fe9Var3 == null ? 1.0f : fe9Var3.getAudioRight(), j, b2);
        }
        this.Q2 = true;
        yv7.f(this.U).n(this, yv7.n2);
        yv7.f(this.U).n(this, yv7.q2);
        yv7.f(this.U).n(this, yv7.r2);
        yv7.f(this.U).n(this, yv7.o2);
        yv7.f(this.U).n(this, yv7.d6);
        yv7.f(this.U).n(this, yv7.g4);
        yv7.f(this.U).n(this, yv7.p2);
        yv7.f(this.U).n(this, yv7.m2);
        yv7.f(this.U).n(this, yv7.s);
        yv7.f(this.U).n(this, yv7.t2);
        yv7.f(this.U).n(this, yv7.v2);
        yv7.f(this.U).n(this, yv7.g2);
        yv7.f(this.U).n(this, yv7.B0);
        yv7.f(this.U).n(this, yv7.K);
        yv7.f(this.U).n(this, yv7.p1);
        yv7.f(this.U).n(this, yv7.u2);
        yv7.f(this.U).n(this, yv7.U2);
        yv7.f(this.U).n(this, yv7.b3);
        yv7.f(this.U).n(this, yv7.o5);
        yv7.f(this.U).n(this, yv7.W3);
        yv7.e().n(this, yv7.r4);
        oz1 oz1Var = this.Y0;
        if (oz1Var != null) {
            oz1Var.z();
        }
        hx1 hx1Var = this.L0;
        if (hx1Var != null) {
            nm.r(hx1Var);
            this.L0 = null;
        }
        PowerManager.WakeLock wakeLock = this.i3;
        if (wakeLock != null) {
            try {
                wakeLock.release();
                this.i3 = null;
            } catch (Exception e) {
                tg4.g(e, true);
            }
        }
        if (this.o3 && !this.g1) {
            nm.h3(new n9(this.G3, b));
        }
        zua zuaVar = this.e2;
        if (zuaVar != null) {
            zuaVar.setDelegate(null);
        }
        ky1 ky1Var = this.u0;
        if (ky1Var != null) {
            ky1Var.e = false;
            ky1Var.dismiss();
        }
    }

    public boolean m2(Runnable runnable) {
        return false;
    }

    public final void m3(boolean z) {
        fy1 fy1Var = this.j1;
        if (fy1Var == null || !(fy1Var.getLayoutParams() instanceof FrameLayout.LayoutParams)) {
            return;
        }
        FrameLayout.LayoutParams layoutParams = (FrameLayout.LayoutParams) this.j1.getLayoutParams();
        int M = nm.M((z || this.M1) ? 45.0f : 56.0f);
        int M2 = nm.M((z || this.M1) ? 5.0f : 8.0f);
        if (layoutParams.leftMargin == M && layoutParams.rightMargin == M2) {
            return;
        }
        layoutParams.leftMargin = M;
        layoutParams.rightMargin = M2;
        this.j1.setLayoutParams(layoutParams);
    }

    public final long n() {
        yv1 yv1Var = this.H3;
        return yv1Var != null ? yv1Var.a() : this.I3;
    }

    public final boolean n0(View view, float[] fArr) {
        if (view == null || view.getWidth() <= 0 || !(view.getParent() instanceof View)) {
            return false;
        }
        ((View) view.getParent()).getLocationInWindow(this.g7);
        fArr[0] = (view.getWidth() / 2.0f) + view.getX() + r4[0];
        fArr[1] = (view.getHeight() / 2.0f) + view.getY() + r4[1];
        return true;
    }

    public final void n2() {
        o2(1, 0, true, true);
    }

    public final float n3() {
        return h63.f.getInterpolation(Utilities.i(((SystemClock.uptimeMillis() - this.u8) - 60.0f) / 220.0f, 1.0f, 0.0f));
    }

    public final void o() {
        md mdVar = this.A6;
        if (mdVar == null || !mdVar.d) {
            return;
        }
        mdVar.d = false;
        mdVar.d();
    }

    public final void o0() {
        a6 a6Var = this.h1;
        if (a6Var == null || !(a6Var.getLayoutParams() instanceof FrameLayout.LayoutParams)) {
            return;
        }
        FrameLayout.LayoutParams layoutParams = (FrameLayout.LayoutParams) this.h1.getLayoutParams();
        int i = m0() ? 80 : 0;
        if (layoutParams.gravity != i) {
            layoutParams.gravity = i;
            this.h1.setLayoutParams(layoutParams);
        }
    }

    public final void o1() {
        this.b3 = true;
        ykf ykfVar = this.u1;
        if (ykfVar != null) {
            ykfVar.f("chat paused", true);
        }
        if (m0() && this.x3) {
            q0();
        }
        ky1 ky1Var = this.u0;
        if (ky1Var != null) {
            ky1Var.e = false;
            ky1Var.dismiss();
        }
        if (this.r3) {
            this.d3 = true;
        }
        hx1 hx1Var = new hx1(this, (byte) 12);
        this.i7 = hx1Var;
        nm.i3(hx1Var, 500L);
    }

    public final void o2(int i, int i2, boolean z, boolean z2) {
        byte b;
        boolean z3;
        boolean z4;
        int i3;
        ViewGroup viewGroup;
        int i4;
        float f;
        if (i != 2) {
            cp cpVar = this.C4;
            ey1 ey1Var = this.P4;
            Property property = View.TRANSLATION_Y;
            boolean z5 = false;
            boolean z6 = false;
            if (i == 1) {
                if (i2 == 0) {
                    if (this.G3 == null && this.Y0 == null) {
                        return;
                    } else {
                        c0();
                    }
                }
                if (i2 == 0) {
                    y();
                    if (this.a1) {
                        this.Y0.getVisibility();
                    }
                    this.Y0.setVisibility(0);
                    this.a1 = true;
                    lz1 lz1Var = this.z2;
                    if (lz1Var == null || lz1Var.getVisibility() == 8) {
                        i3 = 0;
                    } else {
                        this.z2.setVisibility(8);
                        this.b1 = false;
                        i3 = this.z2.getMeasuredHeight();
                    }
                    this.Y0.setShowing(true);
                    oz1 oz1Var = this.Y0;
                    this.g4 = 0;
                    viewGroup = oz1Var;
                } else if (i2 == 1) {
                    if (this.b1) {
                        this.z2.getVisibility();
                    }
                    this.b1 = true;
                    oz1 oz1Var2 = this.Y0;
                    if (oz1Var2 == null || oz1Var2.getVisibility() == 8) {
                        i4 = 0;
                    } else {
                        this.f2.removeView(this.Y0);
                        this.Y0.setVisibility(8);
                        this.Y0.setShowing(false);
                        this.a1 = false;
                        i4 = this.Y0.getMeasuredHeight();
                    }
                    this.z2.setVisibility(0);
                    lz1 lz1Var2 = this.z2;
                    this.g4 = 1;
                    gj7.w1(this.U).d4.edit().remove("closed_botkeyboard_" + getTopicKeyString()).apply();
                    i3 = i4;
                    viewGroup = lz1Var2;
                } else {
                    i3 = 0;
                    viewGroup = null;
                }
                this.X2 = i2;
                if (this.p3 <= 0) {
                    f = 200.0f;
                    this.p3 = gj7.f1().getInt("kbd_height", nm.M(200.0f));
                } else {
                    f = 200.0f;
                }
                int i5 = this.q3;
                if (i5 <= 0) {
                    i5 = gj7.f1().getInt("kbd_height_land3", nm.M(f));
                    this.q3 = i5;
                }
                Point point = nm.q;
                if (point.x <= point.y) {
                    i5 = this.p3;
                }
                yv1 yv1Var = this.H3;
                if (yv1Var != null && yv1Var.getParentLayout() != null) {
                    i5 -= ((ActionBarLayout) yv1Var.getParentLayout()).u(false);
                }
                if (i2 == 1) {
                    i5 = Math.min(this.z2.getKeyboardHeight(), i5);
                }
                lz1 lz1Var3 = this.z2;
                if (lz1Var3 != null) {
                    lz1Var3.setPanelHeight(i5);
                }
                if (viewGroup != null && this.d9 == null) {
                    FrameLayout.LayoutParams layoutParams = (FrameLayout.LayoutParams) viewGroup.getLayoutParams();
                    layoutParams.height = i5;
                    viewGroup.setLayoutParams(layoutParams);
                }
                if (!nm.E) {
                    nm.x1(this.I0);
                }
                zua zuaVar = this.e2;
                if (zuaVar != null) {
                    this.s3 = i5;
                    zuaVar.requestLayout();
                    U1(true, true);
                    A2(true);
                    r1();
                    if (this.a3 && !this.r3 && i5 != i3 && z) {
                        hx1 hx1Var = new hx1(this, (byte) 3);
                        if (this.w) {
                            this.x = hx1Var;
                        } else {
                            AnimatorSet animatorSet = new AnimatorSet();
                            this.Z0 = animatorSet;
                            float f2 = i5 - i3;
                            if (this.d9 != null) {
                                animatorSet.playTogether(ValueAnimator.ofFloat(f2, 0.0f));
                            } else {
                                viewGroup.setTranslationY(f2);
                                this.Z0.playTogether(ObjectAnimator.ofFloat(viewGroup, (Property<ViewGroup, Float>) property, f2, 0.0f));
                            }
                            this.Z0.setInterpolator(ib.w);
                            this.Z0.setDuration(250L);
                            this.Z0.addListener(new u5((Object) this, (Object) hx1Var, (byte) 10));
                            nm.i3(ey1Var, 50L);
                            cpVar.d();
                        }
                        requestLayout();
                    }
                }
                l0g l0gVar = this.d9;
                if (l0gVar != null) {
                    ((o0g) l0gVar).h(i5);
                }
            } else {
                if (this.U0 != null) {
                    U1(false, true);
                }
                this.X2 = -1;
                oz1 oz1Var3 = this.Y0;
                if (oz1Var3 != null) {
                    if (i == 2 && !nm.D && !nm.E) {
                        this.y4 = false;
                        yz1 yz1Var = this.R3;
                        if (yz1Var != null) {
                            yz1Var.i(0.0f);
                        }
                        this.f2.removeView(this.Y0);
                        this.Y0 = null;
                    } else if (!this.a3 || this.r3 || this.r4) {
                        yz1 yz1Var2 = this.R3;
                        if (yz1Var2 != null) {
                            yz1Var2.i(0.0f);
                        }
                        z5 = false;
                        this.s3 = 0;
                        this.f2.removeView(this.Y0);
                        this.Y0.setVisibility(8);
                        this.Y0.setShowing(false);
                    } else {
                        this.a1 = true;
                        this.g4 = 0;
                        oz1Var3.setShowing(false);
                        jx1 jx1Var = new jx1(this, i, z6 ? 1 : 0);
                        if (this.w) {
                            z3 = false;
                            this.x = jx1Var;
                        } else {
                            AnimatorSet animatorSet2 = new AnimatorSet();
                            this.Z0 = animatorSet2;
                            l0g l0gVar2 = this.d9;
                            oz1 oz1Var4 = this.Y0;
                            if (l0gVar2 != null) {
                                z3 = false;
                                animatorSet2.playTogether(ValueAnimator.ofFloat(oz1Var4.getMeasuredHeight()), ValueAnimator.ofFloat(0.0f, 1.0f));
                            } else {
                                z3 = false;
                                animatorSet2.playTogether(ObjectAnimator.ofFloat(oz1Var4, (Property<oz1, Float>) property, oz1Var4.getMeasuredHeight()));
                            }
                            this.Z0.setInterpolator(ib.w);
                            this.Z0.setDuration(250L);
                            cpVar.d();
                            this.Z0.addListener(new u5((Object) this, (Object) jx1Var, (byte) 11));
                        }
                        nm.i3(ey1Var, 50L);
                        requestLayout();
                        z5 = z3;
                    }
                    this.a1 = z5;
                }
                lz1 lz1Var4 = this.z2;
                if (lz1Var4 != null && lz1Var4.getVisibility() == 0) {
                    if (i != 2 || nm.D || nm.E) {
                        if (this.a3 && !this.r3) {
                            if (this.b1) {
                                this.g4 = 1;
                            }
                            AnimatorSet animatorSet3 = new AnimatorSet();
                            this.Z0 = animatorSet3;
                            l0g l0gVar3 = this.d9;
                            lz1 lz1Var5 = this.z2;
                            if (l0gVar3 != null) {
                                b = 0;
                                animatorSet3.playTogether(ValueAnimator.ofFloat(lz1Var5.getMeasuredHeight()));
                            } else {
                                b = 0;
                                animatorSet3.playTogether(ObjectAnimator.ofFloat(lz1Var5, (Property<lz1, Float>) property, lz1Var5.getMeasuredHeight()));
                            }
                            this.Z0.setInterpolator(ib.w);
                            this.Z0.setDuration(250L);
                            this.Z0.addListener(new ox1(this, i, b));
                            cpVar.d();
                            nm.i3(ey1Var, 50L);
                            requestLayout();
                        } else if (!this.c4) {
                            this.z2.setVisibility(8);
                        }
                    }
                    this.b1 = false;
                }
                if (i2 == 1 && this.e3 != null) {
                    gj7.w1(this.U).d4.edit().putInt("closed_botkeyboard_" + getTopicKeyString(), this.e3.j1()).apply();
                }
                A2(true);
                l0g l0gVar4 = this.d9;
                if (l0gVar4 != null) {
                    ((o0g) l0gVar4).i(z2);
                }
            }
            if (this.p4 || this.q4) {
                Q(true);
            }
            if (!this.r4 || i == 1) {
                z4 = false;
            } else {
                z4 = false;
                g2(false, false, false, true);
            }
            F2(z4);
            K();
        }
    }

    public final boolean o3() {
        return this.g1 && this.W2;
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void onAttachedToWindow() {
        super.onAttachedToWindow();
        M();
    }

    @Override // android.view.View
    public final void onConfigurationChanged(Configuration configuration) {
        super.onConfigurationChanged(configuration);
        ky1 ky1Var = this.u0;
        if (ky1Var != null) {
            ky1Var.e = false;
            ky1Var.dismiss();
        }
    }

    @Override // android.view.View
    public final void onDraw(Canvas canvas) {
        y0(canvas, true);
    }

    @Override // android.view.ViewGroup
    public boolean onInterceptTouchEvent(MotionEvent motionEvent) {
        View Y;
        if (this.x3) {
            getParent().requestDisallowInterceptTouchEvent(true);
        }
        if (motionEvent.getAction() == 0 && (Y = nm.Y(this, motionEvent.getX(), motionEvent.getY())) != this.P && Y != this.Q) {
            P0();
        }
        return super.onInterceptTouchEvent(motionEvent);
    }

    @Override // android.widget.FrameLayout, android.view.ViewGroup, android.view.View
    public void onLayout(boolean z, int i, int i2, int i3, int i4) {
        sy1 sy1Var;
        super.onLayout(z, i, i2, i3, i4);
        if (this.T8 == -1 || (sy1Var = this.q0) == null) {
            return;
        }
        tb6 tb6Var = (tb6) sy1Var.c.getLayoutManager();
        if (tb6Var != null) {
            tb6Var.g1(this.T8, this.U8);
        }
        this.T8 = -1;
    }

    @Override // android.widget.FrameLayout, android.view.View
    public final void onMeasure(int i, int i2) {
        sx1 sx1Var = this.r2;
        int measuredHeight = sx1Var.getMeasuredHeight();
        ar0 ar0Var = this.p0;
        ImageView imageView = this.V0;
        ux1 ux1Var = this.U0;
        int i3 = 0;
        if (ar0Var == null || ar0Var.getTag() == null) {
            fga fgaVar = this.t0;
            if (fgaVar == null || fgaVar.getVisibility() != 0) {
                ((ViewGroup.MarginLayoutParams) ux1Var.getLayoutParams()).leftMargin = nm.M(3.0f);
                if (imageView != null) {
                    ((ViewGroup.MarginLayoutParams) imageView.getLayoutParams()).leftMargin = nm.M(3.0f);
                }
                uy1 uy1Var = this.I0;
                if (uy1Var != null) {
                    ((ViewGroup.MarginLayoutParams) uy1Var.getLayoutParams()).leftMargin = nm.M(50.0f);
                }
                xr9 xr9Var = this.u2;
                if (xr9Var != null) {
                    ((ViewGroup.MarginLayoutParams) xr9Var.getLayoutParams()).leftMargin = nm.M(50.0f);
                }
            } else {
                int i4 = this.t0.getLayoutParams().width;
                this.t0.measure(View.MeasureSpec.makeMeasureSpec(i4, TLObject.FLAG_30), View.MeasureSpec.makeMeasureSpec(this.t0.getLayoutParams().height, TLObject.FLAG_30));
                ((ViewGroup.MarginLayoutParams) ux1Var.getLayoutParams()).leftMargin = nm.M(7.0f) + i4;
                if (imageView != null) {
                    ((ViewGroup.MarginLayoutParams) imageView.getLayoutParams()).leftMargin = nm.M(7.0f) + i4;
                }
                uy1 uy1Var2 = this.I0;
                if (uy1Var2 != null) {
                    ((ViewGroup.MarginLayoutParams) uy1Var2.getLayoutParams()).leftMargin = nm.M(54.0f) + i4;
                }
                xr9 xr9Var2 = this.u2;
                if (xr9Var2 != null) {
                    ((ViewGroup.MarginLayoutParams) xr9Var2.getLayoutParams()).leftMargin = nm.M(54.0f) + i4;
                }
            }
        } else {
            this.p0.measure(i, i2);
            ViewGroup.MarginLayoutParams marginLayoutParams = (ViewGroup.MarginLayoutParams) ux1Var.getLayoutParams();
            int M = nm.M(10.0f);
            ar0 ar0Var2 = this.p0;
            marginLayoutParams.leftMargin = M + (ar0Var2 == null ? 0 : ar0Var2.getMeasuredWidth());
            if (imageView != null) {
                ViewGroup.MarginLayoutParams marginLayoutParams2 = (ViewGroup.MarginLayoutParams) imageView.getLayoutParams();
                int M2 = nm.M(10.0f);
                ar0 ar0Var3 = this.p0;
                marginLayoutParams2.leftMargin = M2 + (ar0Var3 == null ? 0 : ar0Var3.getMeasuredWidth());
            }
            uy1 uy1Var3 = this.I0;
            if (uy1Var3 != null) {
                ViewGroup.MarginLayoutParams marginLayoutParams3 = (ViewGroup.MarginLayoutParams) uy1Var3.getLayoutParams();
                int M3 = nm.M(57.0f);
                ar0 ar0Var4 = this.p0;
                marginLayoutParams3.leftMargin = M3 + (ar0Var4 == null ? 0 : ar0Var4.getMeasuredWidth());
            }
            xr9 xr9Var3 = this.u2;
            if (xr9Var3 != null) {
                ViewGroup.MarginLayoutParams marginLayoutParams4 = (ViewGroup.MarginLayoutParams) xr9Var3.getLayoutParams();
                int M4 = nm.M(57.0f);
                ar0 ar0Var5 = this.p0;
                marginLayoutParams4.leftMargin = M4 + (ar0Var5 == null ? 0 : ar0Var5.getMeasuredWidth());
            }
        }
        if (W0() && !this.p7) {
            ((ViewGroup.MarginLayoutParams) this.j7.getLayoutParams()).leftMargin = nm.M(48.0f) + ((ViewGroup.MarginLayoutParams) ux1Var.getLayoutParams()).leftMargin;
            uy1 uy1Var4 = this.I0;
            if (uy1Var4 != null) {
                ((ViewGroup.MarginLayoutParams) uy1Var4.getLayoutParams()).leftMargin = nm.M(14.0f);
            }
            xr9 xr9Var4 = this.u2;
            if (xr9Var4 != null) {
                ((ViewGroup.MarginLayoutParams) xr9Var4.getLayoutParams()).leftMargin = nm.M(6.0f);
            }
        }
        B2();
        super.onMeasure(i, i2);
        dw1 dw1Var = this.o0;
        if (dw1Var != null) {
            ar0 ar0Var6 = this.p0;
            if (ar0Var6 != null) {
                dw1Var.setMeasuredButtonWidth(ar0Var6.getMeasuredWidth());
            }
            this.o0.getLayoutParams().height = getMeasuredHeight() - nm.M(2.0f);
            measureChild(this.o0, i, i2);
        }
        T();
        U();
        if (measuredHeight <= 0 || sx1Var.getMeasuredHeight() == measuredHeight) {
            return;
        }
        while (i3 < 2) {
            ImageView imageView2 = i3 == 0 ? this.l2 : this.m2;
            imageView2.setTranslationY((imageView2.getTranslationY() + sx1Var.getMeasuredHeight()) - measuredHeight);
            imageView2.animate().translationY(0.0f).setInterpolator(h63.h).setDuration(420L).start();
            i3++;
        }
        ym5 ym5Var = this.Q;
        if (ym5Var != null) {
            ym5Var.setTranslationY((ym5Var.getTranslationY() + sx1Var.getMeasuredHeight()) - measuredHeight);
            vs8.u(this.Q.animate().translationY(0.0f), h63.h, 420L);
        }
    }

    @Override // android.view.View
    public final void onSizeChanged(int i, int i2, int i3, int i4) {
        super.onSizeChanged(i, i2, i3, i4);
        if (i != i3 && this.r4) {
            f2(0, false);
            this.Y0.r(false);
            g2(false, false, false, true);
        }
        fy1 fy1Var = this.j1;
        if (fy1Var != null) {
            ArrayList arrayList = fy1Var.w;
            if (fy1Var.R.isEmpty()) {
                for (int i5 = 0; i5 < arrayList.size(); i5++) {
                    Bitmap bitmap = (Bitmap) arrayList.get(i5);
                    if (bitmap != null) {
                        bitmap.recycle();
                    }
                }
            }
            fy1Var.i0 = -1;
            arrayList.clear();
            ldf ldfVar = fy1Var.x;
            if (ldfVar != null) {
                ldfVar.cancel(true);
                fy1Var.x = null;
            }
            fy1Var.invalidate();
        }
    }

    public final ValueAnimator p(float f) {
        ValueAnimator ofFloat = ValueAnimator.ofFloat(this.B2.a, f);
        ofFloat.addUpdateListener(new pw1(this, (byte) 12));
        return ofFloat;
    }

    public final void p0() {
        RecordCircle recordCircle;
        if (this.x3 || ((recordCircle = this.F2) != null && ChatActivityEnterView.this.m5)) {
            this.x3 = false;
            this.a2 = 0L;
            this.G1 = true;
            try {
                K2(2, true);
                this.G1 = false;
                nm.i3(new hx1(this, (byte) 20), 120L);
            } catch (Throwable th) {
                this.G1 = false;
                throw th;
            }
        }
    }

    public final void p1() {
        uy1 uy1Var;
        this.b3 = false;
        if (gj7.g1().getBoolean("design_voice_live_field", true)) {
            long[] jArr = {150, 500, 1200};
            for (int i = 0; i < 3; i++) {
                nm.i3(new hx1(this, (byte) 6), jArr[i]);
            }
        }
        hx1 hx1Var = this.i7;
        if (hx1Var != null) {
            nm.r(hx1Var);
            this.i7 = null;
        }
        if (N0() && B()) {
            return;
        }
        getVisibility();
        if (!this.d3 || org.telegram.ui.ActionBar.e.hasSheets(this.H3)) {
            return;
        }
        this.d3 = false;
        yz1 yz1Var = this.R3;
        if (yz1Var != null) {
            yz1Var.A0();
        }
        if (this.J2 == 0 && (uy1Var = this.I0) != null) {
            uy1Var.requestFocus();
        }
        nm.J3(this.I0);
        if (nm.D || this.r3 || nm.E) {
            return;
        }
        this.c4 = true;
        ey1 ey1Var = this.j4;
        nm.r(ey1Var);
        nm.i3(ey1Var, 100L);
    }

    public final void p2() {
        yz1 yz1Var = this.R3;
        if ((yz1Var == null || !yz1Var.d()) && fj3.y(this.I3)) {
            tub O0 = gj7.w1(this.V.a).O0(Long.valueOf(-this.I3));
            u41 b0 = u41.b0(this.H3);
            StringBuilder sb = new StringBuilder();
            if (pe2.p(O0)) {
                sb.append(ki6.M0(2131745163, null));
            }
            if (pe2.u(O0)) {
                if (sb.length() > 0) {
                    sb.append(", ");
                }
                sb.append(ki6.M0(2131745160, null));
            }
            if (pe2.t(O0)) {
                if (sb.length() > 0) {
                    sb.append(", ");
                }
                sb.append(ki6.M0(2131745161, null));
            }
            if (pe2.o(O0)) {
                if (sb.length() > 0) {
                    sb.append(", ");
                }
                sb.append(ki6.M0(2131745164, null));
            }
            if (pe2.l(O0)) {
                if (sb.length() > 0) {
                    sb.append(", ");
                }
                sb.append(ki6.M0(2131745165, null));
            }
            if (pe2.v(O0)) {
                if (sb.length() > 0) {
                    sb.append(", ");
                }
                sb.append(ki6.M0(2131745159, null));
            }
            if (pe2.s(O0)) {
                if (sb.length() > 0) {
                    sb.append(", ");
                }
                sb.append(ki6.M0(2131745162, null));
            }
            if (pe2.m(O0)) {
                if (sb.length() > 0) {
                    sb.append(", ");
                }
                sb.append(ki6.M0(2131745166, null));
            }
            b0.G(R.raw.passcode_lock_close, 3, ki6.a0("SendPlainTextRestrictionHint", null, 2131745148, sb.toString())).j();
        }
    }

    public final long p3(String str, Runnable runnable) {
        long j;
        up1 up1Var;
        RecordCircle recordCircle;
        if (!TextUtils.isEmpty(str)) {
            this.S6 = true;
        }
        try {
            if (!this.x3 && this.T3 != null) {
                H1();
                if (runnable == null) {
                    j = 420;
                    if (!this.x3 || ((recordCircle = this.F2) != null && ChatActivityEnterView.this.m5)) {
                        this.a2 = 0L;
                        this.G1 = true;
                        I();
                    }
                    up1Var = new up1(this, str, runnable, (byte) 6);
                    if (j <= 0 || runnable == null) {
                        nm.i3(up1Var, j);
                        return j;
                    }
                    up1Var.run();
                    return j;
                }
            }
            I();
            up1Var = new up1(this, str, runnable, (byte) 6);
            if (j <= 0) {
            }
            nm.i3(up1Var, j);
            return j;
        } finally {
            this.G1 = false;
        }
        j = 0;
        if (!this.x3) {
        }
        this.a2 = 0L;
        this.G1 = true;
    }

    public final ValueAnimator q(boolean z) {
        final float alpha = getSendButtonInternal().getAlpha();
        final float f = z ? 1.0f : 0.0f;
        final float scaleX = getSendButtonInternal().getScaleX();
        final float f2 = z ? 1.0f : 0.1f;
        final float scaleY = getSendButtonInternal().getScaleY();
        final float f3 = z ? 1.0f : 0.1f;
        if (z && alpha < 0.25f && (getSendButtonInternal() instanceof e02) && SystemClock.uptimeMillis() > this.K1) {
            e02 e02Var = (e02) getSendButtonInternal();
            e02Var.t0.f(true, 0.0f);
            e02Var.invalidate();
        }
        ValueAnimator ofFloat = ValueAnimator.ofFloat(0.0f, 1.0f);
        ofFloat.addUpdateListener(new ValueAnimator.AnimatorUpdateListener() { // from class: kx1
            @Override // android.animation.ValueAnimator.AnimatorUpdateListener
            public final void onAnimationUpdate(ValueAnimator valueAnimator) {
                float f4 = ChatActivityEnterView.s9;
                float floatValue = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                ChatActivityEnterView chatActivityEnterView = ChatActivityEnterView.this;
                chatActivityEnterView.getSendButtonInternal().setAlpha(nm.V1(alpha, f, floatValue));
                chatActivityEnterView.getSendButtonInternal().setScaleX(nm.V1(scaleX, f2, floatValue));
                chatActivityEnterView.getSendButtonInternal().setScaleY(nm.V1(scaleY, f3, floatValue));
            }
        });
        return ofFloat;
    }

    public final void q0() {
        uy1 uy1Var;
        l0();
        mq3 mq3Var = this.m1;
        if (mq3Var != null && mq3Var.s0 && mq3Var.r == 1) {
            mq3Var.u();
        }
        uy1 uy1Var2 = this.I0;
        if (uy1Var2 != null && uy1Var2.length() > 0) {
            rx1 rx1Var = this.Q4;
            rx1Var.getClass();
            ChatActivityEnterView chatActivityEnterView = rx1Var.b;
            chatActivityEnterView.h = 1.0f;
            chatActivityEnterView.E2();
            float f = this.E0 ? 0.5f : 1.0f;
            rx1 rx1Var2 = this.S4;
            rx1Var2.getClass();
            ChatActivityEnterView chatActivityEnterView2 = rx1Var2.b;
            chatActivityEnterView2.n = f;
            chatActivityEnterView2.E2();
        }
        this.X6 = this.x3 && (uy1Var = this.I0) != null && uy1Var.length() > 0;
        try {
            p0();
            this.X6 = false;
            ux1 ux1Var = this.U0;
            if (ux1Var != null) {
                ux1Var.invalidate();
            }
        } catch (Throwable th) {
            this.X6 = false;
            throw th;
        }
    }

    /* JADX WARN: Can't wrap try/catch for region: R(15:199|(1:282)(1:203)|204|(8:206|(1:280)(1:210)|(1:279)(1:216)|217|(4:219|(1:221)(1:227)|222|(1:226))|(1:229)(1:278)|230|(1:232))(1:281)|233|(3:235|(1:237)(1:239)|238)|240|(3:(1:243)(1:259)|(2:247|(1:257))|258)|260|(4:262|(1:276)(1:266)|267|(5:269|270|271|272|273))|277|270|271|272|273) */
    /* JADX WARN: Can't wrap try/catch for region: R(35:15|(1:17)|18|(1:189)(1:24)|25|(3:27|(1:31)|32)(2:143|(3:145|(1:149)|150)(1:(9:152|(1:154)(1:179)|155|(3:159|(1:161)|162)|163|(3:165|(1:171)|172)|173|(1:177)|178)(1:(23:185|(1:187)|188|34|(1:38)|39|(3:48|(1:50)|51)|(1:142)|54|(2:136|(1:138)(1:139))(1:64)|(1:135)(1:68)|(1:134)(1:72)|(1:133)|(1:86)|(4:(1:89)(1:96)|90|91|(1:95))|(1:132)(1:102)|(1:104)|105|(3:(1:108)(1:124)|(2:112|(1:122))|123)|125|126|127|128))))|33|34|(2:36|38)|39|(6:41|44|46|48|(0)|51)|(0)|140|142|54|(1:56)|136|(0)(0)|(1:66)|135|(1:70)|134|(2:74|76)|133|(1:86)|(0)|(1:98)|132|(0)|105|(0)|125|126|127|128) */
    /* JADX WARN: Removed duplicated region for block: B:104:0x03ea  */
    /* JADX WARN: Removed duplicated region for block: B:107:0x0404  */
    /* JADX WARN: Removed duplicated region for block: B:138:0x031e  */
    /* JADX WARN: Removed duplicated region for block: B:139:0x0342  */
    /* JADX WARN: Removed duplicated region for block: B:50:0x02a8  */
    /* JADX WARN: Removed duplicated region for block: B:88:0x0385  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final boolean q1(View view) {
        qzc qzcVar;
        int measuredHeight;
        uy1 uy1Var;
        bb7 bb7Var;
        za7 za7Var;
        ArrayList arrayList;
        wie wieVar;
        byte b;
        s sVar;
        boolean z;
        bb7 bb7Var2;
        e02 s;
        g16 g16Var;
        boolean z2;
        boolean z3;
        boolean z4;
        String str;
        ArrayList arrayList2;
        uy1 uy1Var2;
        byte b2 = 0;
        if (!e()) {
            byte b3 = 5;
            yv1 yv1Var = this.H3;
            if ((yv1Var == null || yv1Var.k4 != 5) && !this.i9.f) {
                boolean z5 = this.n6;
                cy1 cy1Var = this.N0;
                wie wieVar2 = this.N4;
                byte b4 = 1;
                if (z5 || !(((uy1Var = this.I0) != null && !TextUtils.isEmpty(uy1Var.getText())) || yv1Var == null || (bb7Var = yv1Var.C5) == null || (za7Var = bb7Var.b) == null || (arrayList = za7Var.e) == null || arrayList.isEmpty())) {
                    boolean z6 = yv1Var != null && n6f.D(yv1Var.i());
                    if (this.S0 == null) {
                        ActionBarPopupWindow$ActionBarPopupWindowLayout actionBarPopupWindow$ActionBarPopupWindowLayout = new ActionBarPopupWindow$ActionBarPopupWindowLayout(this.G3, wieVar2);
                        this.S0 = actionBarPopupWindow$ActionBarPopupWindowLayout;
                        actionBarPopupWindow$ActionBarPopupWindowLayout.setAnimationEnabled(false);
                        this.S0.setOnTouchListener(new oy1(this));
                        this.S0.setDispatchKeyEventListener(new ix1(this));
                        this.S0.setShownFromBottom(false);
                        boolean z7 = yv1Var != null && yv1Var.T4();
                        boolean z8 = !z6 && (this.K0 <= 0 || e());
                        if (z7) {
                            boolean z10 = !z8;
                            a8 a8Var = new a8(0, this.N4, getContext(), true, z10);
                            this.s6 = a8Var;
                            if (z6) {
                                a8Var.k(ki6.M0(2131745070, null), R.drawable.msg_calendar2, null);
                            } else {
                                a8Var.k(ki6.M0(2131745421, null), R.drawable.msg_calendar2, null);
                            }
                            this.s6.setMinimumWidth(nm.M(196.0f));
                            this.s6.setOnClickListener(new tw1(this, (byte) 13));
                            this.S0.a(this.s6, nqh.o(-1, 44));
                            boolean z11 = fna.a;
                            SharedPreferences.Editor edit = gj7.g1().edit();
                            edit.putInt("scheduledHintShows", 3);
                            edit.apply();
                            if (!z6 && this.I3 > 0) {
                                a8 a8Var2 = new a8(0, this.N4, getContext(), true, z10);
                                this.c = a8Var2;
                                a8Var2.k(ki6.M0(2131745142, null), R.drawable.msg_online, null);
                                this.c.setMinimumWidth(nm.M(196.0f));
                                this.c.setOnClickListener(new tw1(this, (byte) 14));
                                this.S0.a(this.c, nqh.o(-1, 44));
                            }
                        }
                        if (z8) {
                            a8 a8Var3 = new a8(0, this.N4, getContext(), !z7, true);
                            qzcVar = null;
                            a8Var3.k(ki6.M0(2131745139, null), R.drawable.input_notify_off, null);
                            a8Var3.setMinimumWidth(nm.M(196.0f));
                            a8Var3.setOnClickListener(new tw1(this, (byte) 15));
                            this.S0.a(a8Var3, nqh.o(-1, 44));
                        } else {
                            qzcVar = null;
                        }
                        py1 py1Var = new py1(this, this.S0);
                        this.R0 = py1Var;
                        py1Var.b = false;
                        py1Var.setAnimationStyle(R.style.PopupContextAnimation2);
                        this.R0.setOutsideTouchable(true);
                        this.R0.setClippingEnabled(true);
                        this.R0.setInputMethodMode(2);
                        this.R0.setSoftInputMode(0);
                        this.R0.getContentView().setFocusableInTouchMode(true);
                        boolean z12 = fna.a;
                        SharedPreferences.Editor edit2 = gj7.g1().edit();
                        edit2.putInt("scheduledOrNoSoundHintShows", 3);
                        edit2.apply();
                        yz1 yz1Var = this.R3;
                        if (yz1Var != null) {
                            yz1Var.l1();
                        }
                    } else {
                        qzcVar = null;
                    }
                    a8 a8Var4 = this.s6;
                    if (a8Var4 != null) {
                        a8Var4.setVisibility(this.S ? 8 : 0);
                    }
                    if (this.c != null) {
                        qzc i = yv1Var == null ? qzcVar : yv1Var.i();
                        if (i != null && !i.bot) {
                            n0d n0dVar = i.status;
                            if (!(n0dVar instanceof o0d) && !(n0dVar instanceof u0d) && !(n0dVar instanceof v0d) && !(n0dVar instanceof p0d) && !(n0dVar instanceof r0d)) {
                                this.c.setVisibility(0);
                            }
                        }
                        this.c.setVisibility(8);
                    }
                    this.S0.setupRadialSelectors(M0(aje.C5));
                    this.S0.measure(View.MeasureSpec.makeMeasureSpec(nm.M(1000.0f), TLObject.FLAG_31), View.MeasureSpec.makeMeasureSpec(nm.M(1000.0f), TLObject.FLAG_31));
                    this.R0.setFocusable(true);
                    int[] iArr = this.F3;
                    view.getLocationInWindow(iArr);
                    if (this.r3) {
                        int measuredHeight2 = getMeasuredHeight();
                        View view2 = this.y2;
                        if (measuredHeight2 > nm.M((view2 == null || view2.getVisibility() != 0) ? 58.0f : 102.0f)) {
                            measuredHeight = view.getMeasuredHeight() + iArr[1];
                            this.R0.showAtLocation(view, 51, nm.M(8.0f) + ((view.getMeasuredWidth() + iArr[0]) - this.S0.getMeasuredWidth()), measuredHeight);
                            this.R0.b();
                            cy1Var.invalidate();
                            view.performHapticFeedback(3, 2);
                            return true;
                        }
                    }
                    measuredHeight = (iArr[1] - this.S0.getMeasuredHeight()) - nm.M(2.0f);
                    this.R0.showAtLocation(view, 51, nm.M(8.0f) + ((view.getMeasuredWidth() + iArr[0]) - this.S0.getMeasuredWidth()), measuredHeight);
                    this.R0.b();
                    cy1Var.invalidate();
                    view.performHapticFeedback(3, 2);
                    return true;
                }
                vc7 vc7Var = this.P0;
                if (vc7Var != null) {
                    vc7Var.f(false);
                }
                nm.r(this.r6);
                ry1 ry1Var = new ry1(this, getContext(), wieVar2, b2);
                this.P0 = ry1Var;
                ry1Var.setOnDismissListener(new dx1(this, b4));
                boolean z13 = (this.V3 == null && ((uy1Var2 = this.I0) == null || TextUtils.isEmpty(uy1Var2.getText()))) ? false : true;
                ArrayList arrayList3 = new ArrayList();
                if (this.w2 != null) {
                    TLRPC.TL_message tL_message = new TLRPC.TL_message();
                    tL_message.id = 0;
                    tL_message.out = true;
                    b = 16;
                    tL_message.peer_id = gj7.w1(this.U).C1(this.I3);
                    wieVar = wieVar2;
                    tL_message.from_id = gj7.w1(this.U).C1(b6f.h(this.U).e());
                    tL_message.rich_message = this.w2;
                    xa7 xa7Var = new xa7(this.U, tL_message, false, true);
                    xa7 xa7Var2 = this.L3;
                    if (xa7Var2 != null && !xa7Var2.p) {
                        xa7Var.C = xa7Var2;
                    }
                    xa7Var.c3 = Boolean.TRUE;
                    xa7Var.o0(null);
                    xa7Var.w1 = true;
                    xa7Var.B0 = true;
                    arrayList3.add(xa7Var);
                } else {
                    wieVar = wieVar2;
                    b = 16;
                    if (this.T3 != null) {
                        TLRPC.TL_message tL_message2 = new TLRPC.TL_message();
                        tL_message2.id = 0;
                        tL_message2.out = true;
                        tL_message2.peer_id = gj7.w1(this.U).C1(this.I3);
                        tL_message2.from_id = gj7.w1(this.U).C1(b6f.h(this.U).e());
                        TLRPC.TL_messageMediaDocument tL_messageMediaDocument = new TLRPC.TL_messageMediaDocument();
                        tL_message2.media = tL_messageMediaDocument;
                        tL_messageMediaDocument.voice = true;
                        tL_messageMediaDocument.document = this.T3;
                        tL_message2.send_state = 1;
                        tL_message2.attachPath = this.U3;
                        xa7 xa7Var3 = new xa7(this.U, tL_message2, false, true);
                        xa7 xa7Var4 = this.L3;
                        if (xa7Var4 != null && !xa7Var4.p) {
                            xa7Var3.C = xa7Var4;
                        }
                        xa7Var3.c3 = Boolean.TRUE;
                        xa7Var3.o0(null);
                        xa7Var3.w1 = true;
                        xa7Var3.B0 = true;
                        arrayList3.add(xa7Var3);
                    } else if (z13) {
                        TLRPC.TL_message tL_message3 = new TLRPC.TL_message();
                        tL_message3.id = 0;
                        tL_message3.out = true;
                        tL_message3.peer_id = gj7.w1(this.U).C1(this.I3);
                        tL_message3.from_id = gj7.w1(this.U).C1(b6f.h(this.U).e());
                        uy1 uy1Var3 = this.I0;
                        CharSequence[] charSequenceArr = {new SpannableStringBuilder(uy1Var3 == null ? "" : uy1Var3.getTextToUse())};
                        xa7.d(charSequenceArr[0], true);
                        tL_message3.entities.addAll(sy6.e0(this.U).Z(charSequenceArr, true, true));
                        tL_message3.message = charSequenceArr[0].toString();
                        xa7 xa7Var5 = this.L3;
                        if (xa7Var5 != null && !xa7Var5.p) {
                            TLRPC.TL_messageReplyHeader tL_messageReplyHeader = new TLRPC.TL_messageReplyHeader();
                            xa7 xa7Var6 = this.M3;
                            if (xa7Var6 != null) {
                                tL_messageReplyHeader.flags |= 2;
                                tL_messageReplyHeader.reply_to_top_id = xa7Var6.j1();
                            }
                            tL_messageReplyHeader.flags |= 16;
                            tL_messageReplyHeader.reply_to_msg_id = this.L3.j1();
                            tL_message3.reply_to = tL_messageReplyHeader;
                        }
                        if (this.P3 != null) {
                            TLRPC.TL_messageMediaWebPage tL_messageMediaWebPage = new TLRPC.TL_messageMediaWebPage();
                            tL_messageMediaWebPage.webpage = this.P3;
                            if (yv1Var != null && (bb7Var2 = yv1Var.C5) != null && bb7Var2.o) {
                                boolean z14 = bb7Var2.q;
                                tL_messageMediaWebPage.force_small_media = z14;
                                tL_messageMediaWebPage.force_large_media = !z14;
                                tL_message3.invert_media = bb7Var2.r;
                            }
                            tL_message3.media = tL_messageMediaWebPage;
                        }
                        xa7 xa7Var7 = new xa7(this.U, tL_message3, false, false);
                        xa7 xa7Var8 = this.L3;
                        if (xa7Var8 != null && !xa7Var8.p) {
                            xa7Var7.C = xa7Var8;
                        }
                        xa7Var7.B0 = true;
                        xa7Var7.c3 = Boolean.TRUE;
                        xa7Var7.D = 0;
                        xa7Var7.o0(null);
                        xa7Var7.w1 = true;
                        arrayList3.add(xa7Var7);
                    } else if (yv1Var != null && (sVar = yv1Var.u3) != null && sVar.getTextureView() != null) {
                        vc7 vc7Var2 = this.P0;
                        TextureView textureView = yv1Var.u3.getTextureView();
                        vc7Var2.getClass();
                        if (textureView != null) {
                            vc7Var2.o0 = new RectF();
                            int[] iArr2 = new int[2];
                            textureView.getLocationOnScreen(iArr2);
                            vc7Var2.o0.set(iArr2[0], iArr2[1], textureView.getWidth() + r10, textureView.getHeight() + iArr2[1]);
                        }
                        z = true;
                        this.P0.r(arrayList3);
                        if (z13 && this.T3 == null) {
                            vc7 vc7Var3 = this.P0;
                            uy1 uy1Var4 = this.I0;
                            d dVar = new d(this, (byte) 26);
                            lx1 lx1Var = new lx1(this, b2);
                            vc7Var3.V = uy1Var4;
                            vc7Var3.X = dVar;
                            vc7Var3.Y = lx1Var;
                        }
                        s = this.P0.s(cy1Var, true, new w6(this, z13, b4));
                        if (s != null && this.A6 != null && z13 && this.T3 == null && od.b(this.U, n()) != null) {
                            md mdVar = this.A6;
                            s.k0 = mdVar;
                            arrayList2 = mdVar.Q;
                            if (!arrayList2.contains(s)) {
                                arrayList2.add(s);
                            }
                            s.invalidate();
                            this.P0.setOnDismissListener(new ug(this, this.A6, s, b3));
                        }
                        if ((!z13 || z) && this.I3 >= 0) {
                            this.P0.a(yv1Var);
                            this.P0.p(this.G8);
                        }
                        g16 I = g16.I(this, wieVar, cy1Var);
                        if (yv1Var == null && !yv1Var.C() && !this.n6 && n() != 0 && od.b(this.U, n()) != null) {
                            I.a(0, j1(), ki6.M0(2131755004, null), null, aje.z8, aje.y8, new hx1(this, (byte) 17));
                            z2 = true;
                            g16Var = I;
                        } else if (F()) {
                            g16Var = I;
                            z2 = false;
                        } else {
                            I.a(0, j1(), ki6.M0(2131754948, null), null, aje.z8, aje.y8, new hx1(this, (byte) 13));
                            g16Var = I;
                            z2 = true;
                        }
                        z3 = yv1Var == null && n6f.D(yv1Var.i());
                        z4 = yv1Var == null && yv1Var.T4();
                        if (!z3 || (this.K0 > 0 && !e())) {
                            b4 = 0;
                        }
                        if (z2 && (z4 || b4 != 0 || (yv1Var != null && this.R3 != null && pe2.p0(yv1Var.e)))) {
                            g16Var.k();
                        }
                        if (z4) {
                            g16Var.b(R.drawable.msg_calendar2, ki6.M0(z3 ? 2131745070 : 2131745421, null), new hx1(this, (byte) 14), false);
                            if (!z3 && this.I3 > 0) {
                                g16Var.b(R.drawable.msg_online, ki6.M0(2131745142, null), new hx1(this, (byte) 15), false);
                                this.c = g16Var.B();
                            }
                        }
                        if (yv1Var == null && this.R3 != null && pe2.p0(yv1Var.e)) {
                            str = null;
                            g16Var.b(R.drawable.input_suggest_paid_24, ki6.M0(2131746635, null), new hx1(this, b), false);
                        } else {
                            str = null;
                        }
                        if (b4 != 0) {
                            g16Var.b(R.drawable.input_notify_off, ki6.M0(2131745139, str), new vw1(this, z13, (byte) 3), false);
                        }
                        g16Var.b0();
                        if (this.c != null) {
                            qzc i2 = yv1Var == null ? null : yv1Var.i();
                            if (i2 != null && !i2.bot) {
                                n0d n0dVar2 = i2.status;
                                if (!(n0dVar2 instanceof o0d) && !(n0dVar2 instanceof u0d) && !(n0dVar2 instanceof v0d) && !(n0dVar2 instanceof p0d) && !(n0dVar2 instanceof r0d)) {
                                    this.c.setVisibility(0);
                                }
                            }
                            this.c.setVisibility(8);
                        }
                        this.P0.q(g16Var);
                        this.P0.show();
                        view.performHapticFeedback(3, 2);
                        return false;
                    }
                }
                z = false;
                this.P0.r(arrayList3);
                if (z13) {
                    vc7 vc7Var32 = this.P0;
                    uy1 uy1Var42 = this.I0;
                    d dVar2 = new d(this, (byte) 26);
                    lx1 lx1Var2 = new lx1(this, b2);
                    vc7Var32.V = uy1Var42;
                    vc7Var32.X = dVar2;
                    vc7Var32.Y = lx1Var2;
                }
                s = this.P0.s(cy1Var, true, new w6(this, z13, b4));
                if (s != null) {
                    md mdVar2 = this.A6;
                    s.k0 = mdVar2;
                    arrayList2 = mdVar2.Q;
                    if (!arrayList2.contains(s)) {
                    }
                    s.invalidate();
                    this.P0.setOnDismissListener(new ug(this, this.A6, s, b3));
                }
                if (!z13) {
                }
                this.P0.a(yv1Var);
                this.P0.p(this.G8);
                g16 I2 = g16.I(this, wieVar, cy1Var);
                if (yv1Var == null) {
                }
                if (F()) {
                }
                if (yv1Var == null) {
                }
                if (yv1Var == null) {
                }
                if (!z3) {
                }
                b4 = 0;
                if (z2) {
                    g16Var.k();
                }
                if (z4) {
                }
                if (yv1Var == null) {
                }
                str = null;
                if (b4 != 0) {
                }
                g16Var.b0();
                if (this.c != null) {
                }
                this.P0.q(g16Var);
                this.P0.show();
                view.performHapticFeedback(3, 2);
                return false;
            }
        }
        return false;
    }

    /* JADX WARN: Code restructure failed: missing block: B:17:0x0030, code lost:
    
        if (W0() != false) goto L20;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void q2(boolean z) {
        yv1 yv1Var;
        mq3 mq3Var = this.m1;
        boolean z2 = true;
        boolean z3 = mq3Var != null && mq3Var.o();
        if (!z3 && ((this.v2 || z) && (yv1Var = this.H3) != null && !yv1Var.C() && this.R2 == null)) {
            gj7.w1(this.U);
            boolean z4 = y21.a;
        }
        z2 = false;
        if (this.x6 == z2) {
            return;
        }
        this.x6 = z2;
        ImageView imageView = this.m2;
        imageView.setVisibility(0);
        imageView.animate().alpha(z2 ? 1.0f : 0.0f).scaleX(z2 ? 1.0f : z3 ? 0.85f : 0.6f).scaleY(z2 ? 1.0f : z3 ? 0.85f : 0.6f).setInterpolator(h63.h).setDuration((z3 || this.y6) ? 150L : 420L).withEndAction(new vw1(this, z2, (byte) 2)).start();
    }

    public final void q3() {
        qr3 qr3Var;
        if (this.u1 == null || this.S || fj3.B(this.I3)) {
            return;
        }
        sm4 sm4Var = new sm4((byte) 12, false);
        ykf ykfVar = this.u1;
        mg2 mg2Var = new mg2(sm4Var, (byte) 15);
        if (ykfVar.Q && ykfVar.c == 2) {
            if (ykfVar.L != null) {
                ykfVar.e(true);
            }
            if (gj7.g1().getBoolean("voice_field_save_text", true)) {
                l7 l7Var = ykfVar.e0;
                if (l7Var == null && ykfVar.m0 == null && (qr3Var = ykfVar.f) != null) {
                    ykfVar.f = null;
                    if (i2i.a == ykfVar) {
                        i2i.a = null;
                    }
                    dq3 dq3Var = ykfVar.d;
                    if (dq3Var != null) {
                        dq3Var.d();
                    }
                    ykfVar.K = qr3Var;
                    ykfVar.L = mg2Var;
                    qr3Var.p();
                    nm.i3(ykfVar.M, 1200L);
                    tg4.b("VoiceLive: field: sent while listening, waiting for the last words");
                } else {
                    mg2Var.a(ykfVar.l(0L, -1L, (l7Var == null || l7Var.getText() == null) ? ykfVar.n : ykfVar.e0.getText().toString()));
                }
            } else {
                mg2Var.a(null);
            }
            MediaController.x().L1 = sm4Var;
        }
    }

    public final void r() {
        float min;
        sa9 sa9Var = this.k1;
        if (sa9Var == null || sa9Var.getAnimatedDrawable() != this.G5) {
            return;
        }
        float f = this.K5;
        if (f < 0.72f) {
            float f2 = this.J5;
            min = ((f / 0.72f) * 22.0f * f2) + (8.0f * f2);
        } else {
            min = (Math.min(1.0f, (f - 0.72f) / 0.22999996f) * 14.0f) + 30.0f;
        }
        this.k1.setProgress(min / 52.0f);
        if (this.k1 != null) {
            float f3 = this.K5;
            float i = f3 < 0.72f ? this.J5 : 1.0f - Utilities.i((f3 - 0.72f) / 0.22999996f, 1.0f, 0.0f);
            float f4 = (3.0f - (i * 2.0f)) * i * i * 12.0f;
            float M = nm.M(12.0f);
            this.k1.setPivotX(r5.getWidth() / 2.0f);
            this.k1.setPivotY((r5.getHeight() / 2.0f) + M);
            this.k1.setRotation(f4);
            if (this.l1 != null) {
                double radians = Math.toRadians(f4);
                float M2 = M + nm.M(3.0f);
                fe9 fe9Var = this.l1;
                float sin = ((float) Math.sin(radians)) * M2;
                float cos = (1.0f - ((float) Math.cos(radians))) * M2;
                r3b r3bVar = fe9Var.L0;
                r3bVar.S = sin;
                r3bVar.T = cos;
                fe9Var.invalidate();
            }
        }
    }

    public final void r0() {
        if (!this.n1 || this.Q2 || this.x3) {
            return;
        }
        mq3 mq3Var = this.m1;
        if (mq3Var == null || !mq3Var.o()) {
            if ((this.D0 && !this.o9 && qhh.a(getContext())) != this.o1) {
                this.t1.run();
            }
        }
    }

    public final void r1() {
        int height = this.e2.getHeight();
        if (!this.r3) {
            height -= this.s3;
        }
        yz1 yz1Var = this.R3;
        if (yz1Var != null) {
            yz1Var.O0(height);
        }
        if (this.y2 != null) {
            int currentActionBarHeight = org.telegram.ui.ActionBar.a.getCurrentActionBarHeight() + nm.M(72.0f);
            boolean z = this.Z3;
            fo0 fo0Var = this.g9;
            if (height < currentActionBarHeight) {
                if (z) {
                    this.Z3 = false;
                    if (this.Y3) {
                        fo0Var.a(false, false);
                        return;
                    }
                    return;
                }
                return;
            }
            if (z) {
                return;
            }
            this.Z3 = true;
            if (this.Y3) {
                fo0Var.a(true, false);
            }
        }
    }

    public final boolean r2() {
        ImageView imageView;
        if (this.R != null || (imageView = this.o2) == null || imageView.getVisibility() != 0 || gj7.g1().getInt("channelsuggesthint2", 0) >= 2) {
            return false;
        }
        ym5 ym5Var = new ym5(getContext(), 3);
        this.R = ym5Var;
        ym5Var.s(13.0f);
        setHintGlass(this.R);
        this.R.r(true);
        this.R.v(ki6.a0(null, null, 2131743871, kt4.h(this.U, this.I3)));
        this.R.setPadding(nm.M(12.0f), 0, nm.M(12.0f), 0);
        this.R.q(1.0f, -((getWidth() - nm.M(12.0f)) - ((this.o2.getMeasuredWidth() / 2.0f) + (this.o2.getX() + (this.h2.getX() + this.q2.getX())))));
        addView(this.R, nqh.d(-1, 200.0f, 48, 0.0f, -192.0f, 0.0f, 0.0f));
        ym5 ym5Var2 = this.R;
        ym5Var2.u0 = new hx1(this, (byte) 5);
        ym5Var2.d = 8000L;
        ym5Var2.y();
        gj7.g1().edit().putInt("channelsuggesthint2", gj7.g1().getInt("channelsuggesthint2", 0) + 1).apply();
        return true;
    }

    public final boolean r3() {
        uy1 uy1Var;
        if (this.S6) {
            return true;
        }
        if (this.v1 && ((uy1Var = this.I0) == null || uy1Var.length() == 0)) {
            this.v1 = false;
        }
        return this.v1;
    }

    public final void s0(boolean z, boolean z2) {
        ValueAnimator valueAnimator = this.V6;
        if (valueAnimator != null) {
            valueAnimator.cancel();
            this.V6 = null;
        }
        this.T6 = z;
        RecordCircle recordCircle = this.F2;
        if (recordCircle != null && this.x3 && z) {
            recordCircle.setAmplitude(0.0d);
        }
        if (z2) {
            ValueAnimator ofFloat = ValueAnimator.ofFloat(this.U6, z ? 1.0f : 0.0f);
            this.V6 = ofFloat;
            ofFloat.addUpdateListener(new pw1(this, (byte) 14));
            this.V6.setDuration(220L);
            this.V6.setInterpolator(h63.g);
            this.V6.start();
            return;
        }
        this.U6 = z ? 1.0f : 0.0f;
        l lVar = this.G2;
        if (lVar != null) {
            lVar.invalidate();
        }
        RecordCircle recordCircle2 = this.F2;
        if (recordCircle2 != null) {
            recordCircle2.invalidate();
        }
    }

    public final void s1() {
        gj7.g1().edit().putInt("aihintshown", 3).apply();
        gj7.w1(this.U).U1().b();
        yv1 yv1Var = this.H3;
        long a = yv1Var != null ? yv1Var.a() : this.I3;
        if (!this.v2) {
            uy1 uy1Var = this.I0;
            if (uy1Var == null) {
                return;
            }
            t1(uy1Var.getText(), new lx1(this, (byte) 2));
            return;
        }
        if (this.w2 != null) {
            a1 a1Var = new a1(getContext(), this.N4);
            a1Var.k1(this.w2);
            a1Var.e2 = new lx1(this, (byte) 1);
            mx1 mx1Var = new mx1(this, a, (byte) 0);
            a1Var.f2 = a;
            a1Var.i2 = mx1Var;
            a1Var.show();
        }
    }

    public final void s2(boolean z, boolean z2) {
        if (this.y2 == null || this.X3 || getVisibility() != 0) {
            sx1 sx1Var = this.i1;
            if ((sx1Var == null || sx1Var.getVisibility() != 0) && !this.z3 && this.N3 == null && this.L3 == null) {
                u1();
                return;
            }
            return;
        }
        sx1 sx1Var2 = this.i1;
        boolean z3 = (sx1Var2 == null || sx1Var2.getVisibility() != 0) && !this.z3 && this.N3 == null && (this.f3 == null || this.R2 != null);
        if (!z2 && z && z3 && !this.r3 && !Z0()) {
            u1();
            hx1 hx1Var = this.c0;
            if (hx1Var != null) {
                nm.r(hx1Var);
            }
            hx1 hx1Var2 = new hx1(this, (byte) 21);
            this.c0 = hx1Var2;
            nm.i3(hx1Var2, 200L);
            return;
        }
        this.Y3 = true;
        this.X3 = true;
        if (this.Z3) {
            this.g9.a(true, z);
            if (z3) {
                uy1 uy1Var = this.I0;
                if (uy1Var != null) {
                    uy1Var.requestFocus();
                }
                u1();
            }
        }
    }

    public final void s3(int i) {
        byte b;
        if (this.o1) {
            return;
        }
        if (this.u1 != null || gj7.g1().getBoolean("asr_live_text", true)) {
            ykf ykfVar = this.u1;
            byte b2 = 10;
            if (ykfVar != null && ykfVar.Q && ((b = ykfVar.c) == 2 || b == 4)) {
                if (i != 1 && i != 2 && i != 4 && i != 5) {
                    nm.h3(new lw1(this, b2));
                    return;
                }
                ykfVar.f("field: record state " + i, true);
                return;
            }
            if (ykfVar == null || ykfVar.c != 3) {
                if (i == 0) {
                    nm.h3(new lw1(this, b2));
                    return;
                } else {
                    if (ykfVar != null) {
                        ykfVar.f("record state " + i, true);
                        return;
                    }
                    return;
                }
            }
            if (i == 1 || i == 2 || i == 4 || i == 5 || i == 0) {
                ykfVar.f("review: record state " + i, true);
            }
        }
    }

    public void setAdjustPanLayoutHelper(ib ibVar) {
        this.b0 = ibVar;
    }

    public void setAnimatedTop(int i) {
        this.L2 = i;
    }

    public void setBotInfo(xo6 xo6Var) {
        O1(xo6Var, true);
    }

    public void setBotWebViewButtonOffsetX(float f) {
        this.U0.setTranslationX(f);
        if (this.I0 != null) {
            this.K = f;
            I2();
        }
        this.j2.setTranslationX(this.H + this.y + f);
        this.f1.setTranslationX(f);
        vx1 vx1Var = this.p2;
        if (vx1Var != null) {
            vx1Var.setTranslationX(f);
        }
    }

    public void setButtons(xa7 xa7Var) {
        Q1(xa7Var, true, true);
    }

    public void setCaption(String str) {
        uy1 uy1Var = this.I0;
        if (uy1Var != null) {
            uy1Var.setCaption(str);
            Q(true);
        }
    }

    public void setChatInfo(vub vubVar) {
        this.V2 = vubVar;
        oz1 oz1Var = this.Y0;
        if (oz1Var != null) {
            oz1Var.setChatInfo(vubVar);
        }
        f02 f02Var = this.J0;
        if (f02Var != null) {
            f02Var.b = vubVar != null && vubVar.boosts_unrestrict > 0;
            f02Var.invalidate();
        }
        if (pe2.i0(vubVar)) {
            return;
        }
        setSlowModeTimer(vubVar.slowmode_next_send_date);
    }

    public void setComposeShadowAlpha(float f) {
        this.p6 = f;
        invalidate();
    }

    public void setCustomWindowView(View view) {
        this.v6 = view;
        this.I0.setWindowView(view);
    }

    public void setDelegate(yz1 yz1Var) {
        this.R3 = yz1Var;
    }

    public void setEditingBusinessLink(wrb wrbVar) {
        String str;
        this.T2 = wrbVar;
        F2(false);
        if (this.T2 != null) {
            b0(true);
            this.x2.setOnClickListener(new tw1(this, (byte) 6));
            this.x2.setContentDescription(ki6.M0(2131751277, null));
            this.x2.setVisibility(0);
            this.x2.setScaleX(0.1f);
            this.x2.setScaleY(0.1f);
            this.x2.setAlpha(0.0f);
            this.x2.animate().alpha(1.0f).scaleX(1.0f).scaleY(1.0f).setDuration(150L).setInterpolator(h63.f).start();
            this.g0 = gj7.w1(this.V.a).x1();
            uy1 uy1Var = this.I0;
            TextPaint paint = uy1Var != null ? uy1Var.getPaint() : null;
            if (paint == null) {
                paint = new TextPaint();
                paint.setTextSize(nm.M(18.0f));
            }
            Paint.FontMetricsInt fontMetricsInt = paint.getFontMetricsInt();
            ArrayList<TLRPC.MessageEntity> arrayList = this.T2.entities;
            if (arrayList == null || (str = wrbVar.message) == null) {
                String str2 = wrbVar.message;
                if (str2 != null) {
                    setFieldText(str2);
                }
            } else {
                setFieldText(s(arrayList, str, fontMetricsInt));
            }
            this.U2 = D();
            M1(false, false, false);
            getSendButtonInternal().setVisibility(8);
            setSlowModeButtonVisible(false);
            this.T0.setVisibility(8);
            this.d1.setVisibility(8);
            oje ojeVar = this.h2;
            if (ojeVar != null) {
                ojeVar.setVisibility(8);
            }
            vx1 vx1Var = this.j2;
            if (vx1Var != null) {
                this.n2 = 0.0f;
                vx1Var.setAlpha(0.0f);
                vx1Var.setScaleX(0.5f);
                vx1Var.setScaleY(0.5f);
            }
            this.s2.setVisibility(8);
            dy1 dy1Var = this.B2;
            if (dy1Var != null) {
                dy1Var.setVisibility(8);
            }
        }
    }

    public void setEffectId(long j) {
        this.G8 = j;
        cy1 cy1Var = this.N0;
        if (cy1Var != null) {
            cy1Var.setEffect(j);
        }
    }

    public void setExitTransition(float f) {
        this.d5 = f;
        RecordCircle recordCircle = this.F2;
        if (recordCircle != null) {
            recordCircle.invalidate();
        }
    }

    public void setFieldFocused(boolean z) {
        AccessibilityManager accessibilityManager = (AccessibilityManager) this.G3.getSystemService("accessibility");
        if (this.I0 == null || accessibilityManager.isTouchExplorationEnabled()) {
            return;
        }
        if (z && org.telegram.ui.ActionBar.e.hasSheets(this.H3)) {
            z = false;
        }
        if (z) {
            if (this.J2 != 0 || this.I0.isFocused()) {
                return;
            }
            lw1 lw1Var = new lw1(this, (byte) 29);
            this.K2 = lw1Var;
            nm.i3(lw1Var, 600L);
            return;
        }
        uy1 uy1Var = this.I0;
        if (uy1Var == null || !uy1Var.isFocused()) {
            return;
        }
        if (!this.r3 || this.b3) {
            this.I0.clearFocus();
        }
    }

    @Override // cnb
    public void setFieldText(CharSequence charSequence) {
        W1(charSequence, false);
    }

    public void setInAppInsetsController(l0g l0gVar) {
        this.d9 = l0gVar;
    }

    public void setLockAnimatedTranslation(float f) {
        this.c5 = f;
        RecordCircle recordCircle = this.F2;
        if (recordCircle != null) {
            recordCircle.invalidate();
        }
    }

    public void setOnSendButtonLongClick(View.OnLongClickListener onLongClickListener) {
        if (onLongClickListener == null) {
            onLongClickListener = new rw1(this, (byte) 1);
        }
        this.N0.setOnLongClickListener(onLongClickListener);
    }

    public void setOverrideHint(CharSequence charSequence) {
        c2(charSequence, false);
    }

    public void setOverrideKeyboardAnimation(boolean z) {
        this.w = z;
    }

    public void setRichDraftPreview(ylc ylcVar) {
        if (this.u2 == null) {
            return;
        }
        gj7.w1(this.U);
        boolean z = y21.a;
        this.w2 = ylcVar;
        M2();
    }

    public void setRoundVideoUiFrameClockActive(boolean z) {
        if (this.b2 != z) {
            this.b2 = z;
            h02 h02Var = this.c1;
            if (h02Var != null) {
                h02Var.setExternalFrameClock(z);
            }
            d02 d02Var = this.d2;
            if (d02Var != null) {
                d02Var.f = z;
                System.currentTimeMillis();
                d02Var.h = -1L;
                d02Var.invalidate();
            }
            SlideTextView slideTextView = this.c2;
            if (slideTextView != null) {
                slideTextView.K = z;
                System.currentTimeMillis();
                slideTextView.invalidate();
            }
            n nVar = this.U7;
            if (nVar == null || !nVar.d) {
                return;
            }
            nVar.invalidate();
        }
    }

    public void setSelection(int i) {
        uy1 uy1Var = this.I0;
        if (uy1Var == null) {
            return;
        }
        uy1Var.setSelection(i, uy1Var.length());
    }

    public void setSideButtonsForAttach(z02 z02Var) {
        oje ojeVar;
        z02 z02Var2 = this.e9;
        if (z02Var2 != z02Var) {
            if (z02Var2 != null) {
                z02Var2.e(0, false, true);
            }
            this.e9 = z02Var;
            vx1 vx1Var = this.j2;
            if (vx1Var == null || (ojeVar = this.h2) == null || ojeVar.getVisibility() == 0) {
                return;
            }
            boolean z = z02Var != null && X0();
            boolean z2 = (z02Var == null || z) ? false : true;
            if (z02Var != null) {
                z02Var.e(0, z && !r3(), true);
            }
            ViewPropertyAnimator viewPropertyAnimator = this.i2;
            if (viewPropertyAnimator != null) {
                viewPropertyAnimator.cancel();
            }
            ViewPropertyAnimator animate = vx1Var.animate();
            float f = z2 ? 1.0f : 0.0f;
            this.n2 = f;
            ViewPropertyAnimator duration = animate.alpha(f).scaleX(z2 ? 1.0f : 0.5f).scaleY(z2 ? 1.0f : 0.5f).setInterpolator(h63.h).setDuration(320L);
            this.i2 = duration;
            duration.start();
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:17:0x0076  */
    /* JADX WARN: Removed duplicated region for block: B:20:? A[RETURN, SYNTHETIC] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public void setSlideToCancelProgress(float f) {
        RecordCircle recordCircle;
        this.a5 = f;
        float measuredWidth = getMeasuredWidth() * 0.35f;
        if (measuredWidth > nm.M(140.0f)) {
            measuredWidth = nm.M(140.0f);
        }
        int i = (int) ((1.0f - this.a5) * (-measuredWidth));
        this.n5 = i;
        if (i != 0) {
            this.R8 = i;
            this.S8 = SystemClock.uptimeMillis();
        }
        long uptimeMillis = SystemClock.uptimeMillis();
        long j = this.L5;
        long j2 = uptimeMillis - j;
        if (j != 0 && j2 <= 120) {
            if (j2 > 0) {
                float f2 = this.N5;
                this.N5 = rh4.z(1.0f, (float) Math.exp((-j2) / 20.0f), (((this.n5 - this.M5) * 1000.0f) / j2) - f2, f2);
            }
            recordCircle = this.F2;
            if (recordCircle == null) {
                recordCircle.invalidate();
                return;
            }
            return;
        }
        this.N5 = 0.0f;
        this.L5 = uptimeMillis;
        this.M5 = this.n5;
        recordCircle = this.F2;
        if (recordCircle == null) {
        }
    }

    public void setSlowModeTimer(int i) {
        this.K0 = i;
        R2();
    }

    public void setSnapAnimationProgress(float f) {
        this.e5 = f;
        invalidate();
    }

    public void setTextTransitionIsRunning(boolean z) {
        this.l0 = z;
        this.s2.invalidate();
    }

    public void setViewParentForEmoji(ViewGroup viewGroup) {
        this.f2 = viewGroup;
    }

    @Override // android.view.View
    public void setVisibility(int i) {
        super.setVisibility(i);
        boolean z = i == 0;
        this.u6 = z;
        uy1 uy1Var = this.I0;
        if (uy1Var != null) {
            uy1Var.setEnabled(z);
        }
    }

    public void setVoiceDraft(ny6 ny6Var) {
        boolean z;
        File file;
        String str;
        String str2;
        if (ny6Var != null) {
            boolean z2 = ny6Var.c;
            this.S = z2;
            l lVar = this.G2;
            if (lVar != null) {
                lVar.H.f(1, z2, true);
            }
            yz1 yz1Var = this.R3;
            TL_stories.StoryItem j0 = yz1Var != null ? yz1Var.j0() : null;
            MediaController x = MediaController.x();
            int i = this.U;
            long j = this.I3;
            xa7 xa7Var = this.L3;
            xa7 threadMessage = getThreadMessage();
            int i2 = this.y3;
            yv1 yv1Var = this.H3;
            fda h7 = yv1Var != null ? yv1Var.h7() : null;
            long sendMonoForumPeerId = getSendMonoForumPeerId();
            hd7 sendMessageSuggestionParams = getSendMessageSuggestionParams();
            if (x.B1) {
                ny6 ny6Var2 = x.F1;
                z = true;
                if (ny6Var2 != null && (str2 = ny6Var.a) != null && str2.equals(ny6Var2.a)) {
                    x.F1 = ny6Var;
                    x.i1 = i2;
                    x.q1 = xa7Var;
                    x.r1 = threadMessage;
                    x.s1 = j0;
                    x.t1 = h7;
                    x.o1 = sendMonoForumPeerId;
                    x.p1 = sendMessageSuggestionParams;
                    return;
                }
                if (x.z1 != null && x.z1.b() && x.h1 != null && (file = x.k1) != null && (str = ny6Var.a) != null && str.equals(file.getAbsolutePath())) {
                    x.i1 = i2;
                    x.q1 = xa7Var;
                    x.r1 = threadMessage;
                    x.s1 = j0;
                    x.t1 = h7;
                    x.o1 = sendMonoForumPeerId;
                    x.p1 = sendMessageSuggestionParams;
                    yv7.f(x.j1).k(yv7.q2, new Object[0]);
                    yv7.f(x.j1).k(yv7.t2, Integer.valueOf(x.i1), x.h1, x.k1.getAbsolutePath(), Boolean.TRUE, Float.valueOf(ny6Var.d), Float.valueOf(ny6Var.e));
                    return;
                }
                if (!x.V()) {
                    return;
                }
            } else {
                z = true;
            }
            long j2 = threadMessage == null ? 0L : xa7.j2(i, threadMessage.k, false, false);
            File file2 = ny6Var.a == null ? null : new File(ny6Var.a);
            if (file2 != null && file2.isFile()) {
                File file3 = file2;
                long j3 = ny6Var.b;
                if (j3 > 0) {
                    x.B1 = z;
                    x.C1 = false;
                    x.D1 = ny6Var.c;
                    x.F1 = ny6Var;
                    x.B0 = false;
                    x.v1 = (byte) 0;
                    x.j1 = i;
                    x.i1 = i2;
                    x.m1 = j;
                    long j4 = j2;
                    x.n1 = j4;
                    x.o1 = sendMonoForumPeerId;
                    x.p1 = sendMessageSuggestionParams;
                    x.q1 = xa7Var;
                    x.r1 = threadMessage;
                    x.s1 = j0;
                    x.t1 = h7;
                    x.l1 = j3;
                    TLRPC.TL_document tL_document = new TLRPC.TL_document();
                    x.h1 = tL_document;
                    tL_document.file_reference = new byte[0];
                    tL_document.dc_id = TLObject.FLAG_31;
                    tL_document.id = fna.p();
                    x.h1.user_id = b6f.h(i).e();
                    x.h1.mime_type = "audio/ogg";
                    fna.z();
                    x.k1 = file3;
                    Set set = v80.a;
                    String absolutePath = file3.getAbsolutePath();
                    if (absolutePath != null) {
                        v80.a.add(absolutePath);
                    }
                    try {
                        x.z1 = new v40(org.telegram.messenger.a.b, og4.B(1), new gu6(x));
                        if (x.z1.c(ny6Var.b, file3)) {
                            return;
                        } else {
                            throw new IllegalStateException("Unable to restore AudioRecorderV2 draft");
                        }
                    } catch (Exception e) {
                        tg4.e("AudioRecorderV2 draft restore failed", e);
                        sy6.e0(i).F1(j, j4, null);
                        if (x.z1 != null) {
                            v40 v40Var = x.z1;
                            v40Var.b.q();
                            v40Var.i = true;
                            x.z1 = null;
                        }
                        String absolutePath2 = file3.getAbsolutePath();
                        if (absolutePath2 != null) {
                            v80.a.remove(absolutePath2);
                        }
                        x.X();
                        return;
                    }
                }
            }
            tg4.d("voice draft is unusable: path=" + ny6Var.a + ", durationMs=" + ny6Var.b);
            sy6.e0(i).F1(j, j2, null);
        }
    }

    public final void t(boolean z) {
        pa9 pa9Var;
        boolean z2 = (this.g1 || this.l1 == null) ? false : true;
        this.d6 = z2;
        boolean z3 = this.M1;
        sd sdVar = this.Z1;
        if (z3 == z2) {
            if (!z2) {
                return;
            }
            if (this.V1 != null) {
                i2(false, false);
                b2(z);
                nm.r(sdVar);
                nm.i3(sdVar, 700L);
                return;
            }
        }
        this.M1 = z2;
        this.l1.setNewStyle(z2);
        FrameLayout.LayoutParams layoutParams = (FrameLayout.LayoutParams) this.l1.getLayoutParams();
        layoutParams.height = nm.M(32.0f);
        layoutParams.gravity = z2 ? 83 : 19;
        layoutParams.bottomMargin = z2 ? nm.M(6.0f) : 0;
        layoutParams.leftMargin = nm.M(z2 ? 45.0f : 44.0f);
        layoutParams.rightMargin = nm.M(z2 ? 5.0f : 4.0f);
        this.l1.setLayoutParams(layoutParams);
        fy1 fy1Var = this.j1;
        if (fy1Var != null) {
            FrameLayout.LayoutParams layoutParams2 = (FrameLayout.LayoutParams) fy1Var.getLayoutParams();
            layoutParams2.leftMargin = nm.M(z2 ? 45.0f : 56.0f);
            layoutParams2.rightMargin = nm.M(z2 ? 5.0f : 8.0f);
            this.j1.setLayoutParams(layoutParams2);
        }
        sa9 sa9Var = this.k1;
        if (sa9Var != null) {
            FrameLayout.LayoutParams layoutParams3 = (FrameLayout.LayoutParams) sa9Var.getLayoutParams();
            layoutParams3.gravity = z2 ? 83 : 51;
            this.k1.setLayoutParams(layoutParams3);
            if (z2) {
                if (this.G5 == null) {
                    pa9 pa9Var2 = new pa9(R.raw.chat_audio_record_delete_outline, nm.M(28.0f), nm.M(28.0f), false, null);
                    this.G5 = pa9Var2;
                    pa9Var2.F(true);
                }
                pa9Var = this.G5;
            } else {
                pa9Var = this.H5;
            }
            if (pa9Var != null && this.k1.getAnimatedDrawable() != pa9Var) {
                this.k1.setAnimation(pa9Var);
                pa9Var.q0 = pa9Var != this.G5;
                L2();
                this.k1.setProgress(0.0f);
            }
        }
        this.i1.setClipChildren(!z2);
        FrameLayout.LayoutParams layoutParams4 = (FrameLayout.LayoutParams) this.i1.getLayoutParams();
        layoutParams4.height = z2 ? -2 : nm.M(44.0f);
        this.i1.setLayoutParams(layoutParams4);
        this.i1.setMinimumHeight(z2 ? nm.M(44.0f) : 0);
        if (!z2) {
            b2(false);
            this.l1.setNewStyleDelegate(null);
            hlf hlfVar = this.V1;
            if (hlfVar != null) {
                this.i1.removeView(hlfVar);
                this.V1 = null;
                return;
            }
            return;
        }
        this.l1.setNewStyleDelegate(new hy1(this));
        if (this.V1 == null) {
            hlf hlfVar2 = new hlf(getContext(), this.N4, new iy1(this));
            this.V1 = hlfVar2;
            this.i1.addView(hlfVar2, nqh.d(-1, -2.0f, 80, 48.0f, 0.0f, 0.0f, 0.0f));
        }
        i2(false, false);
        b2(z);
        nm.r(sdVar);
        nm.i3(sdVar, 700L);
    }

    public final boolean t0() {
        mq3 mq3Var;
        uy1 uy1Var;
        if (this.c7) {
            return true;
        }
        if (!this.o1 || (mq3Var = this.m1) == null || !mq3Var.p() || this.x3) {
            return false;
        }
        return (!this.m1.q() || this.m1.r == 2) && (uy1Var = this.I0) != null && uy1Var.length() > 0;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final void t1(CharSequence charSequence, d8f d8fVar) {
        if (this.I0 == null) {
            return;
        }
        yv1 yv1Var = this.H3;
        long a = yv1Var != null ? yv1Var.a() : this.I3;
        Object[] objArr = 0;
        byte b = 1;
        boolean z = od.b(this.U, n()) != null;
        a1 a1Var = new a1(getContext(), this.N4);
        a1Var.J0 = new nx1(this, z, objArr == true ? 1 : 0);
        a1Var.l1(charSequence);
        a1Var.S2 = new hx1(this, (byte) 26);
        a1Var.d2 = new av1(this, d8fVar, b);
        a1Var.j1(a, this.R2 != null, new mx1(this, a, b));
        a1Var.show();
    }

    public final void t2() {
        AnimatorSet animatorSet = new AnimatorSet();
        try {
            performHapticFeedback(3, 2);
        } catch (Exception unused) {
        }
        ObjectAnimator ofFloat = ObjectAnimator.ofFloat(this, "lockAnimatedTranslation", this.b5);
        ofFloat.setStartDelay(100L);
        ofFloat.setDuration(350L);
        ObjectAnimator ofFloat2 = ObjectAnimator.ofFloat(this, "snapAnimationProgress", 1.0f);
        ofFloat2.setInterpolator(h63.h);
        ofFloat2.setDuration(250L);
        boolean z = fna.a;
        SharedPreferences.Editor edit = gj7.g1().edit();
        edit.putInt("lockRecordAudioVideoHint", 3);
        edit.apply();
        animatorSet.playTogether(ofFloat2, ofFloat, ObjectAnimator.ofFloat(this, "slideToCancelProgress", 1.0f).setDuration(200L), ObjectAnimator.ofFloat(this.c2, "cancelToProgress", 1.0f));
        animatorSet.start();
        t3();
    }

    public final void t3() {
        if ((this.u1 == null && !w1i.a()) || this.Q2 || this.o1) {
            return;
        }
        G0().t();
    }

    public final void u(float f) {
        float i = Utilities.i((f - 0.1f) / 0.9f, 1.0f, 0.0f);
        this.n = y3(0.12f, 0.6f, f) * (this.E0 ? 0.5f : 1.0f);
        float i2 = Utilities.i(i, 1.0f, 0.0f) - 1.0f;
        this.h = nm.V1(0.55f, 1.0f, h50.y(i2, 1.1f, i2, (2.1f * i2 * i2 * i2) + 1.0f));
        E2();
        this.U0.setRotation((1.0f - h63.h.getInterpolation(i)) * (-20.0f));
    }

    public final void u0() {
        float f;
        tb2 I0;
        if (this.G2 != null) {
            if (m0() && this.x3) {
                RectF rectF = this.J4;
                if (!rectF.isEmpty() && this.G2.getHeight() > 0 && (I0 = I0()) != null) {
                    this.G2.getLocationInWindow(this.m9);
                    I0.getLocationInWindow(this.n9);
                    f = Math.min(0.0f, (((I0.getInputBubbleTop() + r3[1]) - nm.M(8.0f)) - nm.M(18.0f)) - (rectF.centerY() + (((r4[1] - this.G2.getTranslationY()) + this.f6) + this.g6)));
                    if (Math.abs(f - this.l9) < 0.5f || (f == 0.0f && this.l9 != 0.0f)) {
                        this.l9 = f;
                        this.G2.setTranslationY(this.f6 + this.g6 + f);
                    }
                    return;
                }
            }
            f = 0.0f;
            if (Math.abs(f - this.l9) < 0.5f) {
            }
            this.l9 = f;
            this.G2.setTranslationY(this.f6 + this.g6 + f);
        }
    }

    public void u1() {
        if ((N0() && B()) || org.telegram.ui.ActionBar.e.hasSheets(this.H3)) {
            return;
        }
        yz1 yz1Var = this.R3;
        if (yz1Var != null) {
            yz1Var.A0();
        }
        uy1 uy1Var = this.I0;
        if (uy1Var == null || nm.J3(uy1Var)) {
            return;
        }
        this.I0.clearFocus();
        this.I0.requestFocus();
    }

    public final boolean u2() {
        yv1 yv1Var = this.H3;
        TLRPC.EncryptedChat encryptedChat = yv1Var != null ? yv1Var.h : null;
        return encryptedChat == null || nm.Z0(encryptedChat.layer) >= 101;
    }

    @Override // tie
    public final void updateColors() {
        TextPaint textPaint;
        wie wieVar = this.N4;
        try {
            uy1 uy1Var = this.I0;
            if (uy1Var != null) {
                cke.l(uy1Var, 34, aje.Ge, wieVar);
                cke.v(this.I0, aje.He, wieVar);
                cke.y(this.I0, aje.gg, wieVar);
            }
            Paint paint = this.I2;
            if (paint != null) {
                paint.setColor(M0(aje.Mf));
            }
            f02 f02Var = this.J0;
            if (f02Var != null) {
                ((hua) f02Var.c).setTextColor(M0(aje.Fl));
                f02Var.invalidate();
            }
            AnimatedArrowDrawable animatedArrowDrawable = this.x4;
            if (animatedArrowDrawable != null) {
                animatedArrowDrawable.a.setColor(M0(aje.Fl));
                animatedArrowDrawable.invalidateSelf();
            }
            cy1 cy1Var = this.N0;
            if (cy1Var != null && this.O0 != 0 && cy1Var.getBackground() != null) {
                int M0 = M0((this.K0 != Integer.MAX_VALUE || f1()) ? aje.Je : aje.Fl);
                if (M0 != this.O0) {
                    this.O0 = M0;
                    aje.G1(cy1Var.getBackground(), Color.argb(24, Color.red(M0), Color.green(M0), Color.blue(M0)), true);
                }
            }
        } catch (Exception e) {
            tg4.g(e, true);
        }
        M();
        mq3 mq3Var = this.m1;
        if (mq3Var != null) {
            mq3Var.O();
        }
        L2();
        RecordCircle recordCircle = this.F2;
        if (recordCircle != null) {
            recordCircle.j();
        }
        d02 d02Var = this.d2;
        if (d02Var != null) {
            d02Var.h();
        }
        SlideTextView slideTextView = this.c2;
        if (slideTextView != null) {
            slideTextView.b();
        }
        h02 h02Var = this.c1;
        if (h02Var != null && (textPaint = h02Var.J) != null) {
            textPaint.setColor(h02Var.P.M0(aje.A6));
        }
        fy1 fy1Var = this.j1;
        if (fy1Var != null) {
            fy1Var.e.setColor(aje.v0(null, aje.U6, false));
            fy1Var.P = 0;
            mdf mdfVar = fy1Var.T;
            if (mdfVar != null) {
                mdfVar.b();
            }
        }
        NumberTextView numberTextView = this.f0;
        if (numberTextView != null && this.I0 != null) {
            if (this.h0 - this.g0 < 0) {
                numberTextView.setTextColor(M0(aje.j7));
            } else {
                numberTextView.setTextColor(M0(aje.s6));
            }
        }
        M0(aje.Nf);
        sy1 sy1Var = this.q0;
        if (sy1Var != null) {
            sy1Var.d.setColor(aje.v0(null, aje.rj, false));
            in0 in0Var = sy1Var.r;
            if (in0Var != null) {
                in0Var.updateColors();
            }
            sy1Var.invalidate();
        }
        lz1 lz1Var = this.z2;
        if (lz1Var != null) {
            lz1Var.d();
        }
        int M02 = this.e1 ? M0(aje.Fl) : -1;
        ay1 ay1Var = this.f1;
        if (ay1Var != null && (!this.N8 || M02 != this.L8)) {
            this.N8 = true;
            this.L8 = M02;
            ay1Var.setColorFilter(new PorterDuffColorFilter(M02, PorterDuff.Mode.SRC_IN));
        }
        int M03 = M0(aje.c6);
        if (this.O8 && M03 == this.M8) {
            return;
        }
        this.O8 = true;
        this.M8 = M03;
        ux1 ux1Var = this.U0;
        if (ux1Var != null) {
            ux1Var.setBackground(aje.d0(M03, 1, -1));
        }
        ImageView imageView = this.V0;
        if (imageView != null) {
            float M = nm.M(19.0f);
            int M2 = nm.M(1.0f);
            int M3 = nm.M(3.0f);
            imageView.setBackground(aje.U(M, M03, M2, M3, M2, M3));
        }
    }

    public final void v(tfa tfaVar) {
        yz1 yz1Var = this.R3;
        if (yz1Var != null) {
            tfaVar.H = yz1Var.j0();
            tfaVar.J = this.R3.D();
        }
    }

    public final boolean v0() {
        if (!DictationAsr.Z() || this.H3 == null || this.I0 == null) {
            return false;
        }
        if ((this.W2 && this.g1) || !this.C0 || this.o1) {
            return false;
        }
        return (w1i.a() && gj7.g1().getBoolean("design_voice_live_field", true)) ? false : true;
    }

    public final void v1() {
        if (N0() && B()) {
            return;
        }
        yv1 yv1Var = this.H3;
        if (org.telegram.ui.ActionBar.e.hasSheets(yv1Var)) {
            return;
        }
        o2((nm.D || nm.E || (yv1Var != null && yv1Var.isInBubbleMode()) || this.b3) ? 0 : 2, 0, true, true);
        yz1 yz1Var = this.R3;
        if (yz1Var != null) {
            yz1Var.A0();
        }
        uy1 uy1Var = this.I0;
        if (uy1Var != null) {
            uy1Var.requestFocus();
        }
        nm.J3(this.I0);
        if (this.b3) {
            this.d3 = true;
            return;
        }
        if (nm.D || this.r3 || nm.E) {
            return;
        }
        if (yv1Var == null || !yv1Var.isInBubbleMode()) {
            this.c4 = true;
            oz1 oz1Var = this.Y0;
            if (oz1Var != null) {
                oz1Var.onTouchEvent(MotionEvent.obtain(SystemClock.uptimeMillis(), SystemClock.uptimeMillis(), 3, 0.0f, 0.0f, 0));
            }
            ey1 ey1Var = this.j4;
            nm.r(ey1Var);
            nm.i3(ey1Var, 100L);
        }
    }

    public final void v2() {
        if (this.I0 != null) {
            int M = nm.M(1.5f + ((!W0() || this.p7) ? 0 : 38));
            FrameLayout.LayoutParams layoutParams = (FrameLayout.LayoutParams) this.I0.getLayoutParams();
            if (layoutParams.bottomMargin != M) {
                layoutParams.bottomMargin = M;
                this.I0.setLayoutParams(layoutParams);
            }
            xr9 xr9Var = this.u2;
            if (xr9Var != null) {
                FrameLayout.LayoutParams layoutParams2 = (FrameLayout.LayoutParams) xr9Var.getLayoutParams();
                if (layoutParams2.bottomMargin != M) {
                    layoutParams2.bottomMargin = M;
                    this.u2.setLayoutParams(layoutParams2);
                }
            }
        }
    }

    public final void w(float f) {
        this.X1 = f;
        fe9 fe9Var = this.l1;
        if (fe9Var != null) {
            fe9Var.setNewContentAlpha(1.0f);
            this.l1.setAlpha(Math.max(0.0f, 1.0f - (1.8f * f)));
            float V1 = nm.V1(1.0f, 0.94f, f);
            this.l1.setPivotX(nm.M(17.0f));
            this.l1.setPivotY(r4.getHeight() / 2.0f);
            this.l1.setScaleX(V1);
            this.l1.setScaleY(V1);
            this.l1.setTranslationX((-nm.M(20.0f)) * f);
            this.l1.setVisibility(f >= 1.0f ? 4 : 0);
        }
        hlf hlfVar = this.V1;
        if (hlfVar != null) {
            hlfVar.setModeProgress(f);
            this.V1.setVisibility(f <= 0.0f ? 8 : 0);
        }
    }

    public final boolean w0(TL_keyboard.KeyboardButtonProto keyboardButtonProto, xa7 xa7Var, xa7 xa7Var2, kr1 kr1Var) {
        yv1 yv1Var;
        int i;
        int i2 = 0;
        if (keyboardButtonProto != null && xa7Var2 != null && ((yv1Var = this.H3) == null || yv1Var.k4 != 5)) {
            TL_keyboard.TL_inlineButtonTypeCopy tL_inlineButtonTypeCopy = (TL_keyboard.TL_inlineButtonTypeCopy) njd.a(keyboardButtonProto, TL_keyboard.TL_inlineButtonTypeCopy.class);
            TL_keyboard.TL_inlineButtonTypeUserProfile tL_inlineButtonTypeUserProfile = (TL_keyboard.TL_inlineButtonTypeUserProfile) njd.a(keyboardButtonProto, TL_keyboard.TL_inlineButtonTypeUserProfile.class);
            TL_keyboard.TL_buttonTypeRequestPeer tL_buttonTypeRequestPeer = (TL_keyboard.TL_buttonTypeRequestPeer) njd.a(keyboardButtonProto, TL_keyboard.TL_buttonTypeRequestPeer.class);
            TL_keyboard.TL_inlineButtonTypeSwitchInline tL_inlineButtonTypeSwitchInline = (TL_keyboard.TL_inlineButtonTypeSwitchInline) njd.a(keyboardButtonProto, TL_keyboard.TL_inlineButtonTypeSwitchInline.class);
            TL_keyboard.TL_inlineButtonTypeUrl tL_inlineButtonTypeUrl = (TL_keyboard.TL_inlineButtonTypeUrl) njd.a(keyboardButtonProto, TL_keyboard.TL_inlineButtonTypeUrl.class);
            if (tL_inlineButtonTypeCopy != null) {
                nm.g(tL_inlineButtonTypeCopy.copy_text);
                u41.b0(yv1Var).i(ki6.a0(null, null, 2131750807, tL_inlineButtonTypeCopy.copy_text)).k(true);
                return true;
            }
            if (keyboardButtonProto instanceof TL_keyboard.TL_keyboardButton) {
                TL_keyboard.TL_keyboardButton tL_keyboardButton = (TL_keyboard.TL_keyboardButton) keyboardButtonProto;
                if (tL_keyboardButton.type instanceof TL_keyboard.TL_buttonTypeDefault) {
                    tfa c = tfa.c(tL_keyboardButton.text, this.I3, xa7Var, getThreadMessage(), null, false, null, null, null, true, 0, 0, null, false);
                    c.K = yv1Var != null ? yv1Var.h7() : null;
                    c.Q = this.G8;
                    this.G8 = 0L;
                    this.N0.setEffect(0L);
                    vfa.B(this.U).q0(c);
                    return true;
                }
            }
            Activity activity = this.G3;
            if (tL_inlineButtonTypeUrl != null) {
                if (e21.A(tL_inlineButtonTypeUrl.url)) {
                    e21.s(activity, Uri.parse(tL_inlineButtonTypeUrl.url), true, true, kr1Var);
                    return true;
                }
                qk.o0(this.H3, tL_inlineButtonTypeUrl.url, false, true, true, false, kr1Var, null, this.N4);
                return true;
            }
            if (njd.c(keyboardButtonProto, TL_keyboard.TL_buttonTypeRequestPhone.class)) {
                yv1Var.gc(2, xa7Var2);
                return true;
            }
            if (!njd.c(keyboardButtonProto, TL_keyboard.TL_buttonTypeRequestPoll.class)) {
                if (njd.b(keyboardButtonProto)) {
                    TLRPC.Message message = xa7Var2.k;
                    long j = message.via_bot_id;
                    if (j == 0) {
                        j = message.from_id.user_id;
                    }
                    long j2 = j;
                    mz1 mz1Var = new mz1(this, xa7Var2, j2, keyboardButtonProto, xa7Var, gj7.w1(this.U).b2(Long.valueOf(j)));
                    if (nxh.b(this.U, j2) || gj7.w1(this.U).Y3.contains(Long.valueOf(j2))) {
                        mz1Var.run();
                        return true;
                    }
                    qk.m(yv1Var, gj7.w1(this.U).b2(Long.valueOf(this.I3)), new ng2((Object) this, (Object) mz1Var, j2, (byte) 16), null);
                    return true;
                }
                if (njd.c(keyboardButtonProto, TL_keyboard.TL_buttonTypeRequestGeoLocation.class)) {
                    AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(activity);
                    String M0 = ki6.M0(2131744979, "ShareYouLocationTitle");
                    ze zeVar = alertDialog$Builder.a;
                    zeVar.V = M0;
                    zeVar.X = ki6.M0(2131744981, "ShareYouLocationInfo");
                    alertDialog$Builder.j(ki6.M0(2131747396, "OK"), new ag((Object) this, (Object) xa7Var2, (Object) keyboardButtonProto, (byte) 17));
                    alertDialog$Builder.g(ki6.M0(2131752532, "Cancel"), null);
                    yv1Var.showDialog(zeVar);
                    return true;
                }
                if (njd.c(keyboardButtonProto, TL_keyboard.TL_inlineButtonTypeCallback.class) || njd.c(keyboardButtonProto, TL_keyboard.TL_inlineButtonTypeGame.class) || njd.c(keyboardButtonProto, TL_keyboard.TL_inlineButtonTypeBuy.class) || njd.c(keyboardButtonProto, TL_keyboard.TL_inlineButtonTypeUrlAuth.class)) {
                    vfa.B(this.U).m0(true, xa7Var2, keyboardButtonProto, null, null, yv1Var);
                    return true;
                }
                if (tL_inlineButtonTypeSwitchInline != null) {
                    if (!yv1Var.fb(tL_inlineButtonTypeSwitchInline)) {
                        if (!tL_inlineButtonTypeSwitchInline.same_peer) {
                            Bundle k = rh4.k(1, "onlySelect", "dialogsType", true);
                            if ((tL_inlineButtonTypeSwitchInline.flags & 2) != 0) {
                                k.putBoolean("allowGroups", false);
                                k.putBoolean("allowMegagroups", false);
                                k.putBoolean("allowLegacyGroups", false);
                                k.putBoolean("allowUsers", false);
                                k.putBoolean("allowChannels", false);
                                k.putBoolean("allowBots", false);
                                ArrayList<p1c> arrayList = tL_inlineButtonTypeSwitchInline.peer_types;
                                int size = arrayList.size();
                                while (i2 < size) {
                                    p1c p1cVar = arrayList.get(i2);
                                    i2++;
                                    p1c p1cVar2 = p1cVar;
                                    if (p1cVar2 == p1c.e) {
                                        k.putBoolean("allowUsers", true);
                                    } else if (p1cVar2 == p1c.a) {
                                        k.putBoolean("allowBots", true);
                                    } else if (p1cVar2 == p1c.b) {
                                        k.putBoolean("allowChannels", true);
                                    } else if (p1cVar2 == p1c.c) {
                                        k.putBoolean("allowLegacyGroups", true);
                                    } else if (p1cVar2 == p1c.d) {
                                        k.putBoolean("allowMegagroups", true);
                                    }
                                }
                            }
                            zm3 zm3Var = new zm3(k);
                            zm3Var.H2 = new ag((Object) this, (Object) xa7Var2, (Object) tL_inlineButtonTypeSwitchInline, (byte) 18);
                            yv1Var.presentFragment(zm3Var);
                            return true;
                        }
                        TLRPC.Message message2 = xa7Var2.k;
                        long j3 = message2.from_id.user_id;
                        long j4 = message2.via_bot_id;
                        if (j4 != 0) {
                            j3 = j4;
                        }
                        qzc b2 = gj7.w1(this.V.a).b2(Long.valueOf(j3));
                        if (b2 != null) {
                            setFieldText("@" + n6f.p(b2) + " " + tL_inlineButtonTypeSwitchInline.query);
                            return true;
                        }
                    }
                } else if (tL_inlineButtonTypeUserProfile != null) {
                    if (gj7.w1(this.U).b2(Long.valueOf(tL_inlineButtonTypeUserProfile.user_id)) != null) {
                        Bundle bundle = new Bundle();
                        bundle.putLong("user_id", tL_inlineButtonTypeUserProfile.user_id);
                        yv1Var.presentFragment(new ProfileActivity(bundle, null));
                        return true;
                    }
                } else if (tL_buttonTypeRequestPeer != null) {
                    TLRPC.RequestPeerType requestPeerType = tL_buttonTypeRequestPeer.peer_type;
                    if (requestPeerType == null || xa7Var2.k == null) {
                        tg4.d("button.peer_type is null");
                    } else {
                        if (!(requestPeerType instanceof TLRPC.TL_requestPeerTypeCreateBot)) {
                            if ((requestPeerType instanceof TLRPC.TL_requestPeerTypeUser) && (i = tL_buttonTypeRequestPeer.max_quantity) > 1) {
                                TLRPC.TL_requestPeerTypeUser tL_requestPeerTypeUser = (TLRPC.TL_requestPeerTypeUser) requestPeerType;
                                Boolean bool = tL_requestPeerTypeUser.bot;
                                Boolean bool2 = tL_requestPeerTypeUser.premium;
                                sw1 sw1Var = new sw1(this, xa7Var2, tL_buttonTypeRequestPeer);
                                cp7 cp7Var = cp7.o2;
                                org.telegram.ui.ActionBar.e R = LaunchActivity.R();
                                if (R == null || cp7.o2 != null) {
                                    return false;
                                }
                                cp7 cp7Var2 = new cp7(R, i, bool, bool2, sw1Var);
                                cp7Var2.show();
                                cp7.o2 = cp7Var2;
                                return false;
                            }
                            Bundle k2 = rh4.k(15, "onlySelect", "dialogsType", true);
                            TLRPC.Message message3 = xa7Var2.k;
                            if (message3 != null) {
                                cic cicVar = message3.from_id;
                                if (cicVar instanceof tic) {
                                    k2.putLong("requestPeerBotId", cicVar.user_id);
                                }
                            }
                            try {
                                SerializedData serializedData = new SerializedData(tL_buttonTypeRequestPeer.peer_type.getObjectSize());
                                tL_buttonTypeRequestPeer.peer_type.serializeToStream(serializedData);
                                k2.putByteArray("requestPeerType", serializedData.toByteArray());
                                serializedData.cleanup();
                            } catch (Exception e) {
                                tg4.g(e, true);
                            }
                            zm3 zm3Var2 = new zm3(k2);
                            zm3Var2.H2 = new sw1(this, xa7Var2, tL_buttonTypeRequestPeer);
                            yv1Var.presentFragment(zm3Var2);
                            return false;
                        }
                        qzc i3 = getParentFragment() != null ? getParentFragment().i() : gj7.w1(this.U).b2(Long.valueOf(this.I3));
                        if (i3 != null) {
                            p23.e(getContext(), this.U, i3, (TLRPC.TL_requestPeerTypeCreateBot) tL_buttonTypeRequestPeer.peer_type, false, new bw0(this, xa7Var2, tL_buttonTypeRequestPeer, i3, false, (byte) 3), this.N4, null);
                            return false;
                        }
                    }
                }
                return true;
            }
            TL_keyboard.TL_buttonTypeRequestPoll tL_buttonTypeRequestPoll = (TL_keyboard.TL_buttonTypeRequestPoll) njd.a(keyboardButtonProto, TL_keyboard.TL_buttonTypeRequestPoll.class);
            Boolean valueOf = (tL_buttonTypeRequestPoll.flags & 1) != 0 ? Boolean.valueOf(tL_buttonTypeRequestPoll.quiz) : null;
            yv1Var.xa();
            w51 w51Var = yv1Var.c2;
            if (w51Var != null) {
                w51Var.e2 = false;
                w51Var.E2.setVisibility(8);
                w51Var.f1(false, valueOf);
                return false;
            }
        }
        return false;
    }

    /* JADX WARN: Removed duplicated region for block: B:24:0x0067  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void w1() {
        yv1 yv1Var;
        Editable editable;
        xo9 xo9Var;
        CharSequence[] charSequenceArr;
        ArrayList Z;
        if (this.I0 == null || (yv1Var = this.H3) == null) {
            return;
        }
        gj7.w1(this.U);
        boolean z = y21.a;
        ylc ylcVar = this.w2;
        if (ylcVar != null) {
            xo9Var = new xo9(ylcVar);
        } else {
            Editable text = this.I0.getText();
            if (!TextUtils.isEmpty(text) && TextUtils.indexOf((CharSequence) text, '`') >= 0) {
                try {
                    charSequenceArr = new CharSequence[]{new SpannableStringBuilder(text)};
                    Z = sy6.e0(this.U).Z(charSequenceArr, true, true);
                } catch (Exception e) {
                    tg4.g(e, true);
                }
                if (Z != null && !Z.isEmpty()) {
                    editable = new SpannableStringBuilder(charSequenceArr[0]);
                    xa7.b(editable, Z, false, false, false, false, 0);
                    xo9 xo9Var2 = new xo9(editable);
                    if (editable == text) {
                        int selectionStart = this.I0.getSelectionStart();
                        int selectionEnd = this.I0.getSelectionEnd();
                        if (selectionStart < 0) {
                            selectionStart = this.I0.length();
                        }
                        if (selectionEnd < 0) {
                            selectionEnd = selectionStart;
                        }
                        xo9Var2.c = selectionStart;
                        xo9Var2.d = selectionEnd;
                    }
                    xo9Var2.P = new hx1(this, (byte) 10);
                    xo9Var = xo9Var2;
                }
            }
            editable = text;
            xo9 xo9Var22 = new xo9(editable);
            if (editable == text) {
            }
            xo9Var22.P = new hx1(this, (byte) 10);
            xo9Var = xo9Var22;
        }
        xo9Var.setResourceProvider(this.N4);
        xo9Var.N = yv1Var;
        xo9Var.s = yv1Var.Y;
        xo9Var.w = yv1Var.e0;
        xo9Var.O = new hx1(this, (byte) 11);
        yv1Var.presentFragment(xo9Var);
    }

    public final void w2() {
        sx1 sx1Var;
        e5d e5dVar;
        if (this.I0 == null || (sx1Var = this.q2) == null) {
            return;
        }
        nc c = nc.c(this.U);
        long j = this.I3;
        if (j > 0 && c.f(j) && !c.e) {
            c.h();
        }
        int i = this.U;
        long j2 = this.I3;
        int i2 = uc.h;
        nc c2 = nc.c(i);
        boolean z = j2 > 0 && c2.f(j2) && (e5dVar = c2.d) != null && !TextUtils.isEmpty(e5dVar.active_provider);
        if (z && this.j7 == null) {
            uc ucVar = new uc(getContext(), this.U, this.H3, this.N4);
            this.j7 = ucVar;
            ucVar.setVisibility(8);
            sx1Var.addView(this.j7, nqh.d(-1, 44.0f, 83, 52.0f, 0.0f, 0.0f, 0.0f));
        }
        uc ucVar2 = this.j7;
        if (ucVar2 != null) {
            if ((ucVar2.getVisibility() == 0) != z) {
                this.j7.setVisibility(z ? 0 : 8);
                ec ecVar = this.o7;
                if (z) {
                    j2(false);
                    q2(false);
                    getViewTreeObserver().addOnPreDrawListener(ecVar);
                } else {
                    getViewTreeObserver().removeOnPreDrawListener(ecVar);
                }
                G2(this.t7);
                requestLayout();
            }
        }
        v2();
    }

    public boolean x() {
        return false;
    }

    public final void x0() {
        bb7 bb7Var;
        hd7 b;
        tub tubVar;
        int i;
        hd7 b2;
        xa7 xa7Var = this.R2;
        if (xa7Var != null) {
            boolean E5 = xa7Var.E5();
            yv1 yv1Var = this.H3;
            if (E5 && !pe2.z(this.U, 24, xa7.E0(this.R2.k))) {
                if (yv1Var == null || (b2 = yv1Var.D5) == null) {
                    b2 = hd7.b(this.R2.k.suggested_post);
                }
                if (!o5b.R(this.U, b2.a)) {
                    if (yv1Var != null) {
                        yv1Var.Lc(b2);
                        return;
                    }
                    return;
                }
            }
            if (this.g0 - this.h0 < 0) {
                NumberTextView numberTextView = this.f0;
                if (numberTextView != null) {
                    nm.F3(3.5f, numberTextView, null);
                    try {
                        this.f0.performHapticFeedback(3, 2);
                    } catch (Exception unused) {
                    }
                }
                if (gj7.w1(this.U).T3() || gj7.w1(this.U).r4.x1.f() <= this.h0) {
                    return;
                }
                l2();
                return;
            }
            byte b3 = 1;
            if (this.J2 != 0) {
                f2(0, true);
                this.Y0.r(false);
                if (this.r4) {
                    g2(false, true, false, true);
                    this.d4 = true;
                    nm.i3(new lw1(this, b3), 200L);
                }
            }
            uy1 uy1Var = this.I0;
            CharSequence textToUse = uy1Var == null ? "" : uy1Var.getTextToUse();
            xa7 xa7Var2 = this.R2;
            if (xa7Var2 == null || xa7Var2.D != 19) {
                textToUse = nm.q1(textToUse);
            }
            CharSequence[] charSequenceArr = {textToUse};
            if (TextUtils.isEmpty(charSequenceArr[0])) {
                TLRPC.MessageMedia messageMedia = this.R2.k.media;
                if ((messageMedia instanceof TLRPC.TL_messageMediaWebPage) || (messageMedia instanceof TLRPC.TL_messageMediaEmpty) || messageMedia == null) {
                    nm.F3(-3.0f, this.I0, null);
                    oy0.H.a();
                    return;
                }
            }
            ArrayList Z = sy6.e0(this.U).Z(charSequenceArr, u2(), true);
            if (!TextUtils.equals(charSequenceArr[0], this.R2.v) || ((Z != null && !Z.isEmpty()) || !this.R2.k.entities.isEmpty() || (this.R2.k.media instanceof TLRPC.TL_messageMediaWebPage))) {
                xa7 xa7Var3 = this.R2;
                xa7Var3.y1 = charSequenceArr[0];
                xa7Var3.z1 = Z;
                xa7Var3.A1 = this.Q3;
                if (yv1Var != null && (tubVar = yv1Var.e) != null && (((i = xa7Var3.D) == 0 || i == 19) && !pe2.m(tubVar))) {
                    xa7 xa7Var4 = this.R2;
                    xa7Var4.A1 = false;
                    TLRPC.Message message = xa7Var4.k;
                    message.flags &= -513;
                    message.media = null;
                } else if (yv1Var == null || (bb7Var = yv1Var.C5) == null) {
                    xa7 xa7Var5 = this.R2;
                    xa7Var5.A1 = false;
                    int i2 = xa7Var5.D;
                    if (i2 == 0 || i2 == 19) {
                        TLRPC.Message message2 = xa7Var5.k;
                        message2.flags |= 512;
                        message2.media = new TLRPC.TL_messageMediaEmpty();
                    }
                } else {
                    if (yv1Var.d6 instanceof p2d) {
                        xa7 xa7Var6 = this.R2;
                        xa7Var6.A1 = false;
                        int i3 = xa7Var6.D;
                        if (i3 == 0 || i3 == 19) {
                            xa7Var6.k.media = new TLRPC.TL_messageMediaEmpty();
                            this.R2.k.flags |= 512;
                        }
                    } else {
                        j2d j2dVar = bb7Var.v;
                        xa7 xa7Var7 = this.R2;
                        if (j2dVar != null) {
                            xa7Var7.A1 = false;
                            TLRPC.Message message3 = xa7Var7.k;
                            message3.flags |= 512;
                            message3.media = new TLRPC.TL_messageMediaWebPage();
                            this.R2.k.media.webpage = yv1Var.C5.v;
                        } else {
                            xa7Var7.A1 = false;
                            int i4 = xa7Var7.D;
                            if (i4 == 0 || i4 == 19) {
                                TLRPC.Message message4 = xa7Var7.k;
                                message4.flags |= 512;
                                message4.media = new TLRPC.TL_messageMediaEmpty();
                            }
                        }
                    }
                    TLRPC.Message message5 = this.R2.k;
                    bb7 bb7Var2 = yv1Var.C5;
                    message5.invert_media = bb7Var2.r;
                    if (bb7Var2.o) {
                        TLRPC.MessageMedia messageMedia2 = message5.media;
                        if (messageMedia2 instanceof TLRPC.TL_messageMediaWebPage) {
                            boolean z = bb7Var2.q;
                            messageMedia2.force_small_media = z;
                            messageMedia2.force_large_media = !z;
                        }
                    }
                }
                if (this.R2.E5()) {
                    tfa a = tfa.a(xa7.E0(this.R2.k), this.R2.y1.toString());
                    if (yv1Var == null || (b = yv1Var.D5) == null) {
                        b = hd7.b(this.R2.k.suggested_post);
                    }
                    a.V = b;
                    a.T = fj3.n(this.R2.k.saved_peer_id);
                    a.G = this.R2.D2();
                    xa7 xa7Var8 = this.R2;
                    a.r = xa7Var8;
                    a.D = xa7Var8;
                    boolean z2 = xa7Var8.I0() instanceof TLRPC.TL_document;
                    xa7 xa7Var9 = this.R2;
                    if (z2) {
                        a.g = (TLRPC.TL_document) xa7Var9.I0();
                        a.b = a.a;
                        a.a = null;
                    } else {
                        TLRPC.MessageMedia messageMedia3 = xa7Var9.k.media;
                        if (messageMedia3 != null && !(messageMedia3 instanceof TLRPC.TL_messageMediaEmpty)) {
                            TLRPC.Photo photo = messageMedia3.photo;
                            if (photo instanceof TLRPC.TL_photo) {
                                a.d = (TLRPC.TL_photo) photo;
                            } else {
                                a.c = messageMedia3;
                            }
                            a.b = a.a;
                            a.a = null;
                        }
                    }
                    vfa.B(this.U).q0(a);
                } else {
                    vfa B = vfa.B(this.U);
                    xa7 xa7Var10 = this.R2;
                    B.s(xa7Var10, null, null, null, null, null, null, null, false, xa7Var10.D2(), null);
                }
            }
            T1(null, null, false);
        }
    }

    public final void x1(CharSequence charSequence, CharSequence charSequence2, String str) {
        yv1 yv1Var;
        if (this.I0 == null || (yv1Var = this.H3) == null) {
            return;
        }
        gj7.w1(this.U);
        boolean z = y21.a;
        xo9 xo9Var = new xo9(str);
        xo9Var.h = charSequence;
        xo9Var.n = charSequence2;
        xo9Var.setResourceProvider(this.N4);
        xo9Var.N = yv1Var;
        xo9Var.s = yv1Var.Y;
        xo9Var.w = yv1Var.e0;
        xo9Var.P = new lw1(this, (byte) 20);
        xo9Var.O = new lw1(this, (byte) 21);
        yv1Var.presentFragment(xo9Var);
    }

    public final void x2() {
        cy1 cy1Var = this.N0;
        if (cy1Var != null) {
            boolean z = od.b(this.U, n()) != null;
            md mdVar = this.A6;
            if (mdVar == null) {
                if (!z) {
                    return;
                }
                mdVar = new md(cy1Var);
                this.A6 = mdVar;
                cy1Var.k0 = mdVar;
                cy1Var.m0 = this;
            }
            if (mdVar.b != z) {
                mdVar.b = z;
                mdVar.d();
            }
            if (z) {
                E0();
            }
        }
    }

    public final AnimatorSet x3() {
        ay1 ay1Var;
        a aVar = this.d1;
        if (aVar == null) {
            return null;
        }
        AnimatorSet animatorSet = new AnimatorSet();
        boolean z = this.g1;
        Property property = View.SCALE_Y;
        Property property2 = View.SCALE_X;
        Property property3 = View.ALPHA;
        if (!z || (ay1Var = this.f1) == null) {
            animatorSet.playTogether(ObjectAnimator.ofFloat(aVar, (Property<a, Float>) property3, 0.0f, 1.0f), ObjectAnimator.ofFloat(aVar, (Property<a, Float>) property2, 0.6f, 1.0f), ObjectAnimator.ofFloat(aVar, (Property<a, Float>) property, 0.6f, 1.0f));
        } else {
            aVar.setAlpha(1.0f);
            aVar.setScaleX(1.0f);
            aVar.setScaleY(1.0f);
            ay1Var.setAlpha(0.0f);
            animatorSet.playTogether(ObjectAnimator.ofFloat(ay1Var, (Property<ay1, Float>) property3, 0.0f, 1.0f), ObjectAnimator.ofFloat(ay1Var, (Property<ay1, Float>) property2, 0.6f, 1.0f), ObjectAnimator.ofFloat(ay1Var, (Property<ay1, Float>) property, 0.6f, 1.0f));
            animatorSet.addListener(new sz0(ay1Var, (byte) 12));
        }
        animatorSet.setStartDelay(60L);
        animatorSet.setDuration(200L);
        animatorSet.setInterpolator(h63.g);
        return animatorSet;
    }

    public final void y() {
        if (this.Y0.getParent() == null) {
            l0g l0gVar = this.d9;
            ViewGroup viewGroup = this.f2;
            oz1 oz1Var = this.Y0;
            if (l0gVar == null) {
                viewGroup.addView(oz1Var);
            } else {
                viewGroup.addView(oz1Var, nqh.c(-1.0f, -1));
            }
        }
    }

    public final void y0(Canvas canvas, boolean z) {
        if (this.l6) {
            int z2 = (int) rh4.z(1.0f, this.p6, aje.c3.getIntrinsicHeight(), this.L2);
            View view = this.y2;
            if (view != null && view.getVisibility() == 0) {
                z2 = (int) (((1.0f - getTopViewEnterProgress()) * this.y2.getLayoutParams().height) + z2);
            }
            int intrinsicHeight = aje.c3.getIntrinsicHeight() + z2;
            if (z) {
                aje.c3.setAlpha((int) (this.p6 * 255.0f));
                aje.c3.setBounds(0, z2, getMeasuredWidth(), intrinsicHeight);
                aje.c3.draw(canvas);
            }
            int M0 = M0(aje.De);
            Paint paint = this.o6;
            paint.setColor(M0);
            canvas.drawRect(0.0f, intrinsicHeight, getWidth(), getHeight(), paint);
        }
    }

    public final void y1() {
        lw1 lw1Var = new lw1(this, (byte) 4);
        if (nxh.b(this.U, this.I3) || gj7.w1(this.U).Y3.contains(Long.valueOf(this.I3))) {
            lw1Var.run();
            return;
        }
        qk.m(this.H3, gj7.w1(this.U).b2(Long.valueOf(this.I3)), new nj1(this, lw1Var, (byte) 25), new lw1(this, (byte) 5));
    }

    public final void y2() {
        float f;
        vx1 vx1Var = this.j2;
        if (vx1Var == null) {
            return;
        }
        float f2 = this.H + this.y + this.X8;
        cy1 cy1Var = this.N0;
        if (cy1Var != null) {
            f = cy1Var.getAlpha() * (-h50.d(56.0f, cy1Var.l(), 0));
        } else {
            f = 0.0f;
        }
        vx1Var.setTranslationX(f2 + f);
    }

    public final boolean z(boolean z) {
        return SystemClock.uptimeMillis() < this.W8 || z || this.T3 != null || c1() || r3();
    }

    public final boolean z0(Canvas canvas, v7f v7fVar) {
        float f;
        float f2;
        float f3;
        float f4;
        float e = this.b9.e(this.I0.canScrollVertically(-1));
        float e2 = this.c9.e(this.I0.canScrollVertically(1));
        if (e <= 0.0f && e2 <= 0.0f) {
            return ((Boolean) v7fVar.run()).booleanValue();
        }
        canvas.saveLayerAlpha(0.0f, 0.0f, this.I0.getX() + this.I0.getMeasuredWidth() + nm.M(5.0f), this.I0.getY() + this.I0.getMeasuredHeight() + nm.M(2.0f), yv7.d4, 31);
        boolean booleanValue = ((Boolean) v7fVar.run()).booleanValue();
        canvas.save();
        LinearGradient linearGradient = this.Z8;
        Paint paint = this.Y8;
        Matrix matrix = this.a9;
        if (e > 0.0f) {
            RectF rectF = nm.P;
            f3 = 255.0f;
            f4 = 16.0f;
            f = 0.0f;
            f2 = 5.0f;
            rectF.set(this.I0.getX() - nm.M(5.0f), (this.I0.getY() + this.L2) - 1.0f, this.I0.getX() + this.I0.getMeasuredWidth() + nm.M(5.0f), this.I0.getY() + this.L2 + nm.M(13.0f));
            matrix.reset();
            matrix.postScale(1.0f, rectF.height() / 16.0f);
            matrix.postTranslate(rectF.left, rectF.top);
            linearGradient.setLocalMatrix(matrix);
            paint.setAlpha((int) (e * 255.0f));
            canvas.drawRect(rectF, paint);
        } else {
            f = 0.0f;
            f2 = 5.0f;
            f3 = 255.0f;
            f4 = 16.0f;
        }
        if (e2 > f) {
            RectF rectF2 = nm.P;
            rectF2.set(this.I0.getX() - nm.M(f2), (this.I0.getY() + this.I0.getMeasuredHeight()) - nm.M(15.0f), this.I0.getX() + this.I0.getMeasuredWidth() + nm.M(f2), this.I0.getY() + this.I0.getMeasuredHeight() + nm.M(2.0f) + 1.0f);
            matrix.reset();
            matrix.postScale(1.0f, rectF2.height() / f4);
            matrix.postRotate(180.0f);
            matrix.postTranslate(rectF2.left, rectF2.bottom);
            linearGradient.setLocalMatrix(matrix);
            paint.setAlpha((int) (e2 * f3));
            canvas.drawRect(rectF2, paint);
        }
        canvas.restore();
        canvas.restore();
        return booleanValue;
    }

    public final boolean z1() {
        return this.Z0 != null;
    }

    public final void z2() {
        y2();
        oje ojeVar = this.h2;
        if (ojeVar != null) {
            ojeVar.setTranslationX(this.H + this.y + this.X8);
            ojeVar.setAlpha(SystemClock.uptimeMillis() < this.W8 ? 0.0f : this.I * this.J);
            ojeVar.setVisibility(ojeVar.getAlpha() > 0.0f ? 0 : 8);
            vx1 vx1Var = this.j2;
            if (vx1Var != null && this.n6) {
                vx1Var.setAlpha(this.n2 * this.J);
            }
        }
        dy1 dy1Var = this.B2;
        if (dy1Var != null) {
            dy1Var.setTranslationX(dy1Var.a);
        }
    }

    @Override // cnb
    public nx3 getEditField() {
        return this.I0;
    }

    @Override // cnb
    public yv1 getParentFragment() {
        return this.H3;
    }

    public void d1() {
    }

    public void H0(Menu menu) {
    }

    public void l1(float f) {
    }

    @Override // kc4
    public final void a0(float f, int i) {
    }

    public void n1(int i, int i2) {
    }
}
