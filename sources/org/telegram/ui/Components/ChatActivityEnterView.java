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
import org.telegram.ui.ActionBar.ActionBarLayout;
import org.telegram.ui.ActionBar.ActionBarPopupWindow$ActionBarPopupWindowLayout;
import org.telegram.ui.ActionBar.AlertDialog$Builder;
import org.telegram.ui.Components.ChatActivityEnterView;
import org.telegram.ui.Dictation.DictationAsr;
import org.telegram.ui.LaunchActivity;
import org.telegram.ui.ProfileActivity;

/* compiled from: r8-map-id-bcf06262cfde7327881513c3839b00e8b54d10f5809a1186296eb4ff90dac55e */
/* loaded from: classes2.dex */
public class ChatActivityEnterView extends FrameLayout implements ss7, bqa, i7b, zhb, ka4, tue {
    public static long r9 = 0;
    public static float s9 = 0.0f;
    public static WeakReference t9 = null;
    public static WeakReference u9 = null;
    public static LinearGradient v9 = null;
    public static float w9 = Float.NaN;
    public static float x9;
    public static boolean y9;
    public static final t43 z9 = new t43(0.3d, 0.0d, 0.15d, 1.0d);
    public float A0;
    public boolean A1;
    public final ImageView A2;
    public boolean A3;
    public boolean A4;
    public cn0 A5;
    public od A6;
    public final Paint A7;
    public final Paint A8;
    public boolean B0;
    public float B1;
    public dx1 B2;
    public boolean B3;
    public final g B4;
    public final jri B5;
    public pp3 B6;
    private final Path B7;
    public float B8;
    public boolean C0;
    public float C1;
    public vw1 C2;
    public boolean C3;
    public final ep C4;
    public boolean C5;
    public int C6;
    private final Path C7;
    public final int[] C8;
    public boolean D0;
    public float D1;
    public boolean D2;
    public int D3;
    public final Paint D4;
    public ay1 D5;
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
    public ex1 F6;
    public long F7;
    public boolean F8;
    public boolean G0;
    public boolean G1;
    public l G2;
    public final Activity G3;
    public Drawable G4;
    public a79 G5;
    public long G6;
    public boolean G7;
    public long G8;
    public float H;
    public boolean H0;
    public boolean H1;
    public final bx1 H2;
    public final wu1 H3;
    public Drawable H4;
    public a79 H5;
    public long H6;
    public boolean H7;
    public Paint H8;
    public float I;
    public ux1 I0;
    public long I1;
    public final Paint I2;
    public long I3;
    public Drawable I4;
    public ValueAnimator I5;
    public wj5 I6;
    public float I7;
    public Paint I8;
    public float J;
    public final cz1 J0;
    public t43 J1;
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
    public jv1 K2;
    public byte K3;
    public final Rect K4;
    public float K5;
    public final int[] K6;
    public float K7;
    public final ArrayList K8;
    public float L;
    public fw1 L0;
    public boolean L1;
    public int L2;
    public z77 L3;
    public final Rect L4;
    public long L5;
    public final int[] L6;
    public float L7;
    public int L8;
    public float M;
    public final i8a M0;
    public boolean M1;
    public mf9 M2;
    public z77 M3;
    public Drawable M4;
    public int M5;
    public final RectF M6;
    public float M7;
    public int M8;
    public boolean N;
    public final cx1 N0;
    public en0 N1;
    public Editable N2;
    public nu1 N3;
    public final wue N4;
    public float N5;
    public bp3 N6;
    public ValueAnimator N7;
    public boolean N8;
    public t8d O;
    public int O0;
    public cn0 O1;
    public boolean O2;
    public z77 O3;
    public final boolean O4;
    public oya O5;
    public final RectF O6;
    public ValueAnimator O7;
    public boolean O8;
    public wj5 P;
    public w97 P0;
    public cn0 P1;
    public boolean P2;
    public tcd P3;
    public final ex1 P4;
    public float P5;
    public cxf P6;
    public ValueAnimator P7;
    public l00 P8;
    public wj5 Q;
    public long Q0;
    public final Paint Q1;
    public boolean Q2;
    public boolean Q3;
    public final qw1 Q4;
    public long Q5;
    public final RectF Q6;
    public ValueAnimator Q7;
    public wx5 Q8;
    public wj5 R;
    public px1 R0;
    public float R1;
    public z77 R2;
    public vy1 R3;
    public final qw1 R4;
    public Bitmap R5;
    public String R6;
    public ValueAnimator R7;
    public float R8;
    public boolean S;
    public ActionBarPopupWindow$ActionBarPopupWindowLayout S0;
    public ValueAnimator S1;
    public boolean S2;
    public qy1 S3;
    public final qw1 S4;
    public float S5;
    public boolean S6;
    public long S7;
    public long S8;
    public boolean T;
    public final ImageView T0;
    public final int[] T1;
    public lnb T2;
    public TLRPC.TL_document T3;
    public final qw1 T4;
    public float T5;
    public boolean T6;
    public mnf T7;
    public int T8;
    public int U;
    public final tw1 U0;
    public final int[] U1;
    public uh2 U2;
    public String U3;
    public final qw1 U4;
    public float U5;
    public float U6;
    public n U7;
    public int U8;
    public l5 V;
    public final ImageView V0;
    public exf V1;
    public lqb V2;
    public z77 V3;
    public boolean V4;
    public float V5;
    public ValueAnimator V6;
    public cn0 V7;
    public bm6 V8;
    public boolean W;
    public vw1 W0;
    public boolean W1;
    public boolean W2;
    public bmf W3;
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
    public ny1 Y0;
    public ValueAnimator Y1;
    public boolean Y2;
    public boolean Y3;
    public float Y4;
    public float Y5;
    public int Y6;
    public final RectF Y7;
    public final Paint Y8;
    public AnimatorSet Z0;
    public final ud Z1;
    public boolean Z2;
    public boolean Z3;
    public float Z4;
    public float Z5;
    public final jv1 Z6;
    public final RectF Z7;
    public final LinearGradient Z8;
    public int a;
    public int a0;
    public boolean a1;
    public long a2;
    public boolean a3;
    public z77 a4;
    public float a5;
    public boolean a6;
    public final ex1 a7;
    public final RectF a8;
    public final Matrix a9;
    public boolean b;
    public kb b0;
    public boolean b1;
    public boolean b2;
    public boolean b3;
    public TL_keyboard.KeyboardButtonProto b4;
    public float b5;
    public boolean b6;
    public ValueAnimator b7;
    public final Paint b8;
    public final un b9;
    public c8 c;
    public fw1 c0;
    public ez1 c1;
    public SlideTextView c2;
    public boolean c3;
    public boolean c4;
    public float c5;
    public final Paint c6;
    public boolean c7;
    public final int[] c8;
    public final un c9;
    public LinearLayout d;
    public xi1 d0;
    public final a d1;
    public az1 d2;
    public boolean d3;
    public boolean d4;
    public float d5;
    public boolean d6;
    public a79 d7;
    public final int[] d8;
    public vbg d9;
    public CharSequence e;
    public boolean e0;
    public boolean e1;
    public final cqa e2;
    public z77 e3;
    public boolean e4;
    public float e5;
    public final jv1 e6;
    public final float[] e7;
    public Drawable e8;
    public wz1 e9;
    public String f;
    public NumberTextView f0;
    public final ax1 f1;
    public ViewGroup f2;
    public TLRPC.TL_replyKeyboardMarkup f3;
    public boolean f4;
    public float f5;
    public float f6;
    public final float[] f7;
    public ValueAnimator f8;
    public final la4 f9;
    public int g0;
    public boolean g1;
    public int g2;
    public int g3;
    public int g4;
    public float g5;
    public float g6;
    public final int[] g7;
    public Bitmap g8;
    public final zn0 g9;
    public float h;
    public int h0;
    public c6 h1;
    public final nve h2;
    public boolean h3;
    public boolean h4;
    public float h5;
    public float h6;
    public boolean h7;
    public float h8;
    public final zn0 h9;
    public l43 i0;
    public rw1 i1;
    public ViewPropertyAnimator i2;
    public PowerManager.WakeLock i3;
    public boolean i4;
    public float i5;
    public float i6;
    public fw1 i7;
    public ValueAnimator i8;
    public final zn0 i9;
    public Runnable j0;
    public fx1 j1;
    public final vw1 j2;
    public AnimatorSet j3;
    public final ex1 j4;
    public boolean j5;
    public float j6;
    public wc j7;
    public final Paint j8;
    public float j9;
    public boolean k0;
    public d79 k1;
    public final sd k2;
    public AnimatorSet k3;
    public final zg0 k4;
    public long k5;
    public boolean k6;
    public boolean k7;
    public final RectF k8;
    public float k9;
    public boolean l0;
    public ma9 l1;
    public final ImageView l2;
    public AnimatorSet l3;
    public final qx1 l4;
    public boolean l5;
    public boolean l6;
    public final jv1 l7;
    public final RectF l8;
    public float l9;
    public String m0;
    public xo3 m1;
    public final ImageView m2;
    public AnimatorSet m3;
    public final b m4;
    public boolean m5;
    public boolean m6;
    public final un m7;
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
    public final un n7;
    private final Path n8;
    public final int[] n9;
    public bv1 o0;
    public boolean o1;
    public ImageView o2;
    public boolean o3;
    public final Paint o4;
    public long o5;
    public final Paint o6;
    public final gc o7;
    public ArrayList o8;
    public boolean o9;
    public sq0 p0;
    public boolean p1;
    public vw1 p2;
    public int p3;
    public boolean p4;
    public boolean p5;
    public float p6;
    public boolean p7;
    public boolean p8;
    public int p9;
    public sx1 q0;
    public boolean q1;
    public final rw1 q2;
    public int q3;
    public boolean q4;
    public ValueAnimator q5;
    public boolean q6;
    public boolean q7;
    public final Paint q8;
    public int q9;
    public float r;
    public rq0 r0;
    public boolean r1;
    public final rw1 r2;
    public boolean r3;
    public boolean r4;
    public final TextPaint r5;
    public final jv1 r6;
    public final fn2[] r7;
    public final Rect r8;
    public float s;
    public boolean s0;
    public Drawable s1;
    public final rw1 s2;
    public int s3;
    public boolean s4;
    public final Paint s5;
    public c8 s6;
    public long s7;
    public final RectF s8;
    public sba t0;
    public final fw1 t1;
    public final ImageView t2;
    public final boolean t3;
    public AnimatorSet t4;
    public final Paint t5;
    public ArrayList t6;
    public byte t7;
    public a79 t8;
    public kx1 u0;
    public vwf u1;
    public xn9 u2;
    public long u3;
    public float u4;
    private final Path u5;
    public boolean u6;
    public byte u7;
    public long u8;
    public jv1 v0;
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
    public trc w2;
    public float w3;
    public boolean w4;
    public final RectF w5;
    public boolean w6;
    public boolean w7;
    public Bitmap w8;
    public Runnable x;
    public int x0;
    public float x1;
    public cx1 x2;
    public boolean x3;
    public AnimatedArrowDrawable x4;
    public final int[] x5;
    public boolean x6;
    public final TextPaint x7;
    public long x8;
    public float y;
    public jv1 y0;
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
    public ky1 z2;
    public boolean z3;
    public boolean z4;
    public cn0 z5;
    public d05 z6;
    public final Paint z7;
    public final RectF z8;

    /* compiled from: r8-map-id-bcf06262cfde7327881513c3839b00e8b54d10f5809a1186296eb4ff90dac55e */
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
        public final bm0 h;
        public final float[] h0;
        public final float[] i0;
        public final int[] j0;
        public float k0;
        public float l0;
        public long m0;
        public final bm0 n;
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
            bm0 bm0Var = new bm0(11, 360928);
            this.h = bm0Var;
            bm0 bm0Var2 = new bm0(12, 360928);
            this.n = bm0Var2;
            this.r = pm.O(41.0f);
            this.s = pm.M(30.0f);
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
            fqf.l(this, mVar);
            bm0Var.a = pm.M(47.0f);
            bm0Var.b = pm.M(55.0f);
            bm0Var.b();
            bm0Var2.a = pm.M(47.0f);
            bm0Var2.b = pm.M(55.0f);
            bm0Var2.b();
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
            return i < 0.5f ? loa.C(i, 4.0f, i, i) : 1.0f - (((float) Math.pow((i * (-2.0f)) + 2.0f, 3.0d)) / 2.0f);
        }

        public static float g(float f) {
            float i = 1.0f - Utilities.i(f, 1.0f, 0.0f);
            return vp1.f(i, i, i, 1.0f);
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
            wue wueVar = chatActivityEnterView.N4;
            if (chatActivityEnterView.G4 != null) {
                return;
            }
            Drawable mutate = getResources().getDrawable(R.drawable.input_mic_pressed).mutate();
            chatActivityEnterView.G4 = mutate;
            int i = ave.Nf;
            PorterDuff.Mode mode = PorterDuff.Mode.MULTIPLY;
            bwe.x(this, mutate, i, wueVar, mode);
            Drawable mutate2 = getResources().getDrawable(R.drawable.input_video_pressed).mutate();
            chatActivityEnterView.H4 = mutate2;
            bwe.x(this, mutate2, i, wueVar, mode);
            Drawable mutate3 = getResources().getDrawable(R.drawable.send_plane_24).mutate();
            chatActivityEnterView.I4 = mutate3;
            bwe.x(this, mutate3, i, wueVar, mode);
            Drawable mutate4 = getResources().getDrawable(R.drawable.input_mic).mutate();
            chatActivityEnterView.E4 = mutate4;
            int i2 = ave.Fl;
            bwe.x(this, mutate4, i2, wueVar, mode);
            Drawable mutate5 = getResources().getDrawable(R.drawable.input_video).mutate();
            chatActivityEnterView.F4 = mutate5;
            bwe.x(this, mutate5, i2, wueVar, mode);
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
                        drawable.setAlpha(ws7.d4);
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
            float min = Math.min(measuredHeight - y, pm.M(32.0f));
            float f16 = (y + measuredHeight) / 2.0f;
            float O = pm.O(19.0f);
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
                    f4 = ((aVar.getWidth() + (r9[0] - iArr5[0])) - pm.O(3.0f)) - O;
                    f5 = ((aVar.getHeight() + (r9[1] - iArr5[1])) - pm.O(3.0f)) - O;
                }
                z = false;
            }
            float f18 = f(f13 / 0.62f);
            float f19 = f13 - 0.5f;
            float max = 0.56f * Math.max(0.0f, f19);
            float k = k(max, 5.2f);
            float k2 = k(max - 0.02f, 4.4f);
            float f20 = ((0.07f * k * (1.0f - f(f19 / 0.32f))) + 1.0f) * pm.V1(f3, O, f18);
            float V1 = pm.V1(f, f4, f18);
            float V12 = pm.V1(f2, f5, f18);
            float g = g(f13 / 0.58f);
            float f21 = f13 / 0.5f;
            float B = loa.B(k2, 0.09f, 1.0f, pm.V1(Math.min(min, f20 * 1.1f) * 0.8f, min, g(f21)));
            float M = pm.M(16.0f);
            if (f13 < 0.5f) {
                f6 = B;
                cos = pm.V1(V1 - (f20 * 0.35f), x2 - M, g(f21));
            } else {
                f6 = B;
                cos = x2 - (M * ((float) (Math.cos(((max * 3.141592653589793d) * 2.0d) * 2.6d) * Math.exp((-max) * 13.0f))));
            }
            float V13 = pm.V1((V1 - (f20 * 0.35f)) - f6, x, f((f13 - 0.16f) / 0.6f)) - (pm.M(5.0f) * k2);
            float V14 = pm.V1(V12, f16, g);
            float min2 = Math.min(V13, cos - f6);
            float f22 = f6 / 2.0f;
            RectF rectF = this.e0;
            rectF.set(min2, V14 - f22, cos, V14 + f22);
            int f23 = en2.f(f((f13 - 0.6f) / 0.4f), chatActivityEnterView.M0(ave.Of), chatActivityEnterView.M0(ave.Je));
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
                float max2 = Math.max(pm.O(0.6f), 0.85f * f22 * ((float) Math.pow(1.0d - Math.pow(f21, 1.4d), 1.2d)));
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
                    path2.cubicTo(pm.V1(cos2, f26, 0.55f), pm.V1(sin, f28, 0.9f), pm.V1(f26, cos2, 0.3f), f28, f26, f28);
                    path2.cubicTo(pm.V1(f26, cos3, 0.3f), f28, pm.V1(cos3, f26, 0.55f), pm.V1(sin3, f28, 0.9f), cos3, sin3);
                    path2.lineTo(cos3, sin4);
                    float f29 = f27 + max2;
                    path2.cubicTo(pm.V1(cos3, f26, 0.55f), pm.V1(sin4, f29, 0.9f), pm.V1(f26, cos3, 0.3f), f29, f26, f29);
                    path2.cubicTo(pm.V1(f26, cos2, 0.3f), f29, pm.V1(cos2, f26, 0.55f), pm.V1(sin2, f29, 0.9f), cos2, sin2);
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
                ma9 ma9Var = chatActivityEnterView.l1;
                float g2 = (g(f19 / 0.5f) * 0.65f) + 0.35f;
                ma9Var.T.set(rectF2);
                ma9Var.U = g2;
                ma9Var.invalidate();
            } else {
                this.c0.addRoundRect(rectF, f22, f22, direction);
                ma9 ma9Var2 = chatActivityEnterView.l1;
                ma9Var2.T.set(rectF);
                ma9Var2.U = -1.0f;
                ma9Var2.invalidate();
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
                    centerX = pm.V1(centerX, f33, f12);
                    f32 = pm.V1(f32, f34, f12);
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
                ma9 ma9Var3 = chatActivityEnterView.l1;
                ma9Var3.T.set(rectF2);
                ma9Var3.U = f11;
                ma9Var3.invalidate();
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
            chatActivityEnterView.e1();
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
            int i = ave.Of;
            paint.setColor(chatActivityEnterView.M0(i));
            this.h.d.setColor(en2.p(chatActivityEnterView.M0(i), 38));
            this.n.d.setColor(en2.p(chatActivityEnterView.M0(i), 76));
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
            ma2 I0;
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
            ma9 ma9Var;
            ma9 ma9Var2;
            boolean z4;
            float A;
            l lVar;
            float f27;
            float f28;
            float C;
            this.T = false;
            boolean z5 = this.R;
            ChatActivityEnterView chatActivityEnterView = ChatActivityEnterView.this;
            if (!z5) {
                if (this.S) {
                    float f29 = ChatActivityEnterView.s9;
                    Paint paint3 = chatActivityEnterView.c6;
                    if (chatActivityEnterView.a6) {
                        if (chatActivityEnterView.R5 != null) {
                            float currentAnimationTimeMillis = (chatActivityEnterView.P5 != 0.0f ? AnimationUtils.currentAnimationTimeMillis() - chatActivityEnterView.Q5 : chatActivityEnterView.W5) / 1000.0f;
                            float i4 = Utilities.i((currentAnimationTimeMillis - 0.04f) / (chatActivityEnterView.P5 != 0.0f ? 0.12f : 0.2f), 1.0f, 0.0f);
                            float V1 = pm.V1(chatActivityEnterView.U5, chatActivityEnterView.V5, i4);
                            if (i4 < 1.0f) {
                                canvas.save();
                                canvas.translate(Math.min(currentAnimationTimeMillis, 0.09f) * chatActivityEnterView.P5, 0.0f);
                                canvas.clipRect(V1, chatActivityEnterView.T5, chatActivityEnterView.S5 + chatActivityEnterView.R5.getWidth(), chatActivityEnterView.T5 + chatActivityEnterView.R5.getHeight());
                                paint3.setAlpha((int) ((1.0f - ChatActivityEnterView.A3(0.015f, 0.09f, currentAnimationTimeMillis)) * 255.0f));
                                canvas.drawBitmap(chatActivityEnterView.R5, chatActivityEnterView.S5, chatActivityEnterView.T5, paint3);
                                canvas.restore();
                            }
                        }
                        oya oyaVar = chatActivityEnterView.O5;
                        if (oyaVar != null && oyaVar.b(canvas, 1.0f)) {
                            invalidate();
                        }
                    }
                    this.d = System.currentTimeMillis();
                } else {
                    boolean z6 = chatActivityEnterView.G7;
                    int[] iArr3 = chatActivityEnterView.U1;
                    int[] iArr4 = chatActivityEnterView.T1;
                    Rect rect3 = chatActivityEnterView.K4;
                    Paint paint4 = chatActivityEnterView.D4;
                    if (z6) {
                        if (!chatActivityEnterView.X2() || (chatActivityEnterView.H7 && AnimationUtils.currentAnimationTimeMillis() - chatActivityEnterView.S7 < 480)) {
                            float measuredWidth = getMeasuredWidth() - pm.N(26.0f);
                            float M2 = pm.M(170.0f);
                            chatActivityEnterView.e3(false);
                            int[] iArr5 = chatActivityEnterView.d8;
                            getLocationInWindow(iArr5);
                            int[] iArr6 = chatActivityEnterView.c8;
                            chatActivityEnterView.getLocationInWindow(iArr6);
                            float f30 = iArr6[0] - iArr5[0];
                            float f31 = iArr6[1] - iArr5[1];
                            float f32 = chatActivityEnterView.J7;
                            float f33 = chatActivityEnterView.K7;
                            float O = pm.O(45.0f);
                            RectF rectF = chatActivityEnterView.a8;
                            float V12 = pm.V1(measuredWidth, rectF.centerX() + f30, f32);
                            float V13 = pm.V1(M2, rectF.centerY() + f31, f32);
                            mnf mnfVar = chatActivityEnterView.T7;
                            if (mnfVar == null) {
                                mnfVar = new mnf();
                                chatActivityEnterView.T7 = mnfVar;
                            }
                            mnfVar.a(V12, V13, pm.V1(1.0f, 0.3f, f33), Utilities.i(1.0f - f33, 1.0f, 0.0f), chatActivityEnterView.M0(ave.Je), canvas);
                            float f34 = O * 2.0f;
                            float V14 = pm.V1(f34, pm.M(38.0f), f33);
                            float V15 = pm.V1(f34, pm.M(38.0f), f33);
                            RectF rectF2 = chatActivityEnterView.E8;
                            float f35 = V14 / 2.0f;
                            float f36 = V15 / 2.0f;
                            rectF2.set(V12 - f35, V13 - f36, V12 + f35, V13 + f36);
                            chatActivityEnterView.Z2(canvas, rectF2, pm.V1(1.4f, 1.0f, f33), chatActivityEnterView.X2() ? chatActivityEnterView.M7 : 1.0f);
                            invalidate();
                            chatActivityEnterView.invalidate();
                        }
                        this.d = System.currentTimeMillis();
                    } else {
                        int measuredWidth2 = getMeasuredWidth() - pm.N(26.0f);
                        int M3 = (int) (pm.M(170.0f) + 0.0f);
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
                            if (!chatActivityEnterView.q3() || this.l0 > 0.0f) {
                                invalidate();
                            }
                        } else {
                            f = 0.0f;
                        }
                        float interpolation = chatActivityEnterView.l5 ? t43.g.getInterpolation(1.0f - chatActivityEnterView.a5) * 0.7f : (chatActivityEnterView.a5 * 0.3f) + 0.7f;
                        float f44 = this.s * this.a;
                        float f45 = this.r;
                        float f46 = (f44 + f45) * f39 * interpolation;
                        boolean q3 = chatActivityEnterView.q3();
                        if (q3) {
                            f46 = pm.O(45.0f) * f39 * interpolation;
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
                                    C = os2.C(f48, 0.38f, 0.25f, 0.0f);
                                }
                                this.e = Math.max(f27, ((chatActivityEnterView.g5 - 0.38f) - f28) / 0.37f);
                                t43 t43Var = t43.j;
                                float interpolation2 = t43Var.getInterpolation(f49);
                                float interpolation3 = t43Var.getInterpolation(C);
                                this.e = t43Var.getInterpolation(this.e);
                                float M4 = pm.M(8.0f);
                                f4 = of4.A(1.0f, interpolation3, ((pm.M(16.0f) * interpolation2) + f46) - M4, M4);
                                f5 = interpolation2;
                                iArr2 = iArr4;
                                f3 = interpolation3;
                                f6 = 0.0f;
                                f8 = 1.0f;
                                f7 = 0.0f;
                                if (chatActivityEnterView.l0()) {
                                    f10 = f5;
                                } else {
                                    f10 = f5;
                                    if (chatActivityEnterView.U6 > f7 && chatActivityEnterView.d5 == f7) {
                                        float M5 = pm.M(19.0f);
                                        if (chatActivityEnterView.L0(fArr2)) {
                                            M5 = fArr2[i];
                                        }
                                        f11 = f6;
                                        f4 = pm.V1(f4, M5, chatActivityEnterView.U6);
                                        if (this.e > 0.0f) {
                                            f12 = f8;
                                            paint4.setColor(en2.f(this.e, chatActivityEnterView.M0(ave.Of), chatActivityEnterView.M0(ave.Vf)));
                                        } else {
                                            f12 = f8;
                                            paint4.setColor(chatActivityEnterView.M0(ave.Of));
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
                                            int z7 = vp1.z(i5, measuredWidth2, drawable);
                                            fArr = fArr2;
                                            int y = vp1.y(i5, M3, drawable);
                                            f14 = f3;
                                            int w = vp1.w(i5, measuredWidth2, drawable);
                                            paint = paint4;
                                            int j = vp1.j(i5, M3, drawable);
                                            rect = rect3;
                                            rect.set(z7, y, w, j);
                                            if (drawable8 != null) {
                                                drawable8.setBounds(vp1.z(2, measuredWidth2, drawable8), vp1.y(2, M3, drawable8), vp1.w(2, measuredWidth2, drawable8), vp1.j(2, M3, drawable8));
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
                                            rect.set(measuredWidth2 - pm.M(12.0f), M3 - pm.M(12.0f), pm.M(12.0f) + measuredWidth2, pm.M(12.0f) + M3);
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
                                        e = a3i.e(360928);
                                        bm0 bm0Var = this.n;
                                        bm0 bm0Var2 = this.h;
                                        if (e) {
                                            bm0Var2.a = pm.M(47.0f);
                                            f17 = 0.01f;
                                            bm0Var2.b = (pm.M(15.0f) * 0.6f) + pm.M(47.0f);
                                            bm0Var.a = pm.M(50.0f);
                                            bm0Var.b = (pm.M(f15) * 0.6f) + pm.M(50.0f);
                                            bm0Var.f(currentTimeMillis);
                                            bm0Var.e(bm0Var.t, 1.01f);
                                            bm0Var2.f(currentTimeMillis);
                                            bm0Var2.e(bm0Var2.t, 1.02f);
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
                                                f19 = 1.0f - t43.g.getInterpolation(Math.min(1.0f, f57));
                                                f20 = (!chatActivityEnterView.l0() ? f18 - chatActivityEnterView.U6 : f18) * f19;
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
                                                z2 = Build.VERSION.SDK_INT < 33 && (lVar = chatActivityEnterView.G2) != null && lVar.T0 && ave.I.o() && pm.B(chatActivityEnterView.M0(ave.X5)) < 0.5f && (chatActivityEnterView.x3 || chatActivityEnterView.d5 != 0.0f || chatActivityEnterView.g5 != 0.0f || chatActivityEnterView.l5);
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
                                                        cxf cxfVar = chatActivityEnterView.P6;
                                                        if (cxfVar == null) {
                                                            cxfVar = new cxf();
                                                            chatActivityEnterView.P6 = cxfVar;
                                                        }
                                                        if (I0.h == null) {
                                                            I0.h = new o11((Object) chatActivityEnterView, (Object) I0, (byte) 20);
                                                        }
                                                        cxfVar.e = uptimeMillis;
                                                        cxfVar.c = 0.0f;
                                                        cxfVar.d = uptimeMillis;
                                                        for (int i6 = 0; i6 < 160; i6++) {
                                                            cxfVar.o[i6] = false;
                                                        }
                                                        cxfVar.u = 0L;
                                                        cxfVar.p = 0.0f;
                                                    }
                                                    float min = Math.min(50.0f, Math.max(0.0f, uptimeMillis - this.m0));
                                                    xo3 xo3Var = chatActivityEnterView.m1;
                                                    if (xo3Var == null || !xo3Var.q() || chatActivityEnterView.H1) {
                                                        drawable3 = drawable;
                                                    } else {
                                                        drawable3 = drawable;
                                                        this.o0 = vp1.v(min, f16, this.o0, 0.0f);
                                                    }
                                                    float c = c(f22) * t43.g.getInterpolation(c((uptimeMillis - this.n0) / 200.0f)) * this.o0;
                                                    if (c > 0.0f || this.l0 > 0.0f) {
                                                        I0.invalidate();
                                                    }
                                                    this.l0 = c;
                                                    this.m0 = uptimeMillis;
                                                }
                                                if (a3i.e(360928) && f14 != 1.0f && ((f11 < 0.4f || (chatActivityEnterView.H1 && f20 > f17)) && f24 > 0.0f && !chatActivityEnterView.l5)) {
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
                                                    A = of4.A(!z4 ? 1.0f : 0.0f, f62, 0.18f, f62);
                                                    this.a0 = A;
                                                    if (Math.abs((!z4 ? 1.0f : 0.0f) - A) > f17) {
                                                        invalidate();
                                                    }
                                                    if (!q3 && !this.Q) {
                                                        float interpolation4 = t43.g.getInterpolation(this.L);
                                                        this.T = true;
                                                        this.U = i2 + chatActivityEnterView.n5;
                                                        this.V = f37;
                                                        this.W = f20 * chatActivityEnterView.Y4 * f21 * f24 * interpolation4;
                                                        if (this.L < 1.0f || this.l0 > 0.0f) {
                                                            invalidate();
                                                        }
                                                    } else if (!this.Q && this.a0 < 0.99f) {
                                                        float interpolation5 = (1.0f - this.a0) * t43.g.getInterpolation(this.L);
                                                        int save = canvas.save();
                                                        float A2 = loa.A(bm0Var.t, 1.4f, 0.878f, chatActivityEnterView.Y4 * f20 * f21 * f24 * interpolation5);
                                                        canvas.scale(A2, A2, i2 + chatActivityEnterView.n5, f37);
                                                        bm0Var.a(i2 + chatActivityEnterView.n5, f37, canvas, bm0Var.d);
                                                        canvas.restoreToCount(save);
                                                        float A3 = loa.A(bm0Var2.t, 1.4f, 0.926f, chatActivityEnterView.Y4 * f20 * f21 * f24 * interpolation5);
                                                        int save2 = canvas.save();
                                                        canvas.scale(A3, A3, i2 + chatActivityEnterView.n5, f37);
                                                        bm0Var2.a(i2 + chatActivityEnterView.n5, f37, canvas, bm0Var2.d);
                                                        canvas.restoreToCount(save2);
                                                    }
                                                }
                                                if (chatActivityEnterView.l5 && chatActivityEnterView.a5 < 1.0f) {
                                                    f4 = Math.max(f4, pm.M(19.0f));
                                                }
                                                float f63 = f4;
                                                if (this.Q) {
                                                    paint2 = paint;
                                                    paint2.setAlpha((int) (this.H * f12));
                                                    if (chatActivityEnterView.Y4 == 1.0f) {
                                                        float f64 = chatActivityEnterView.g5;
                                                        boolean z8 = (f64 == 0.0f || !chatActivityEnterView.M1 || chatActivityEnterView.g1 || (ma9Var2 = chatActivityEnterView.l1) == null || ma9Var2.V) ? false : true;
                                                        if (z8) {
                                                            drawable6 = drawable3;
                                                            e(canvas, i2 + chatActivityEnterView.n5, f37, f13, drawable6, drawable10);
                                                            f37 = f37;
                                                            drawable10 = drawable10;
                                                            rect2 = rect;
                                                            z3 = z8;
                                                            f25 = f21;
                                                        } else {
                                                            float f65 = f10;
                                                            drawable6 = drawable3;
                                                            if (f64 == 0.0f) {
                                                                drawable10 = drawable10;
                                                                rect2 = rect;
                                                                z3 = z8;
                                                                f25 = f21;
                                                                i2 = i2;
                                                                f10 = f65;
                                                                f26 = 1.0f;
                                                                canvas.drawCircle(i2 + chatActivityEnterView.n5, f37, f63, paint2);
                                                            } else if (chatActivityEnterView.g1 || this.e <= 0.0f || (ma9Var = chatActivityEnterView.l1) == null || (chatActivityEnterView.M1 && ma9Var.V)) {
                                                                drawable10 = drawable10;
                                                                rect2 = rect;
                                                                z3 = z8;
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
                                                                z3 = z8;
                                                                i2 = i2;
                                                                f10 = f65;
                                                                int i7 = 0;
                                                                f25 = f21;
                                                                int i8 = 0;
                                                                for (View view = (View) ma9Var.getParent(); view != getParent(); view = (View) view.getParent()) {
                                                                    i7 = (int) (view.getY() + i7);
                                                                    i8 = (int) (view.getX() + i8);
                                                                }
                                                                float f71 = i7;
                                                                float y2 = (ma9Var.getY() + f71) - getY();
                                                                float y3 = ((ma9Var.getY() + ma9Var.getMeasuredHeight()) + f71) - getY();
                                                                float f72 = i8;
                                                                float x = (((ma9Var.getX() + ma9Var.getMeasuredWidth()) + f72) - getX()) - chatActivityEnterView.M;
                                                                float x2 = ((ma9Var.getX() + f72) - getX()) + chatActivityEnterView.M;
                                                                rect2 = rect;
                                                                if (!chatActivityEnterView.g1) {
                                                                    ma9Var.getMeasuredHeight();
                                                                }
                                                                float V16 = pm.V1(f67, y2, this.e);
                                                                float V17 = pm.V1(f66, y3, this.e);
                                                                float V18 = pm.V1(f70, x2, this.e);
                                                                float V19 = pm.V1(f69, x, this.e);
                                                                RectF rectF3 = this.w;
                                                                rectF3.set(V18, V16, V19, V17);
                                                                if (chatActivityEnterView.M1) {
                                                                    getLocationInWindow(iArr2);
                                                                    chatActivityEnterView.l1.getLocationInWindow(iArr);
                                                                    rectF3.offset(r2[0] - r4[0], r2[1] - r4[1]);
                                                                    ma9 ma9Var3 = chatActivityEnterView.l1;
                                                                    float f73 = this.e;
                                                                    ma9Var3.T.set(rectF3);
                                                                    ma9Var3.U = f73;
                                                                    ma9Var3.invalidate();
                                                                } else {
                                                                    chatActivityEnterView.l1.a(canvas, rectF3, this.e);
                                                                }
                                                            }
                                                            if (z3) {
                                                                int save3 = canvas.save();
                                                                float f74 = f26 - f11;
                                                                canvas.translate(chatActivityEnterView.n5, 0.0f);
                                                                this.k0 = c((f63 - pm.M(19.0f)) / Math.max(f26, f2 - pm.M(19.0f)));
                                                                int g = (int) of4.g(f26, f14, f74, 255.0f);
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
                                                                        int round = Math.round(pm.V1(f77, f75, f79));
                                                                        int round2 = Math.round(pm.V1(f78, f76, f79));
                                                                        drawable6.setBounds(round, round2, intrinsicWidth + round, intrinsicHeight + round2);
                                                                        this.k0 = f25;
                                                                        g = (int) (f74 * 255.0f);
                                                                    }
                                                                }
                                                                float f80 = this.a0;
                                                                if (f80 <= f17 || chatActivityEnterView.g5 != 0.0f) {
                                                                    i3 = i2;
                                                                    drawable5 = drawable10;
                                                                    Drawable drawable11 = drawable6;
                                                                    int i9 = g;
                                                                    drawable4 = drawable11;
                                                                    d(canvas, drawable4, drawable5, this.f, i9);
                                                                } else {
                                                                    float f81 = g;
                                                                    int i10 = (int) ((1.0f - f80) * f81);
                                                                    Drawable drawable12 = drawable6;
                                                                    drawable5 = drawable10;
                                                                    d(canvas, drawable12, drawable5, this.f, i10);
                                                                    float V110 = pm.V1(0.6f, 1.0f, this.a0) * pm.O(6.5f);
                                                                    Paint paint5 = this.b0;
                                                                    paint5.setColor(-1);
                                                                    paint5.setAlpha((int) (f81 * this.a0));
                                                                    RectF rectF4 = pm.P;
                                                                    i3 = i2;
                                                                    float f82 = i3;
                                                                    rectF4.set(f82 - V110, f37 - V110, f82 + V110, V110 + f37);
                                                                    canvas.drawRoundRect(rectF4, pm.O(3.0f), pm.O(3.0f), paint5);
                                                                    drawable4 = drawable12;
                                                                }
                                                                canvas.restoreToCount(save3);
                                                                if (chatActivityEnterView.Y4 != 1.0f) {
                                                                    canvas.drawCircle(chatActivityEnterView.n5 + i3, f37, f63, paint2);
                                                                    float f83 = chatActivityEnterView.l5 ? 1.0f - chatActivityEnterView.a5 : 1.0f;
                                                                    int save4 = canvas.save();
                                                                    canvas.translate(chatActivityEnterView.n5, 0.0f);
                                                                    this.k0 = c((f63 - pm.M(19.0f)) / Math.max(1.0f, f2 - pm.M(19.0f)));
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
                                        f20 = (!chatActivityEnterView.l0() ? f18 - chatActivityEnterView.U6 : f18) * f19;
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
                                        if (a3i.e(360928)) {
                                            if (this.M) {
                                            }
                                            float f622 = this.a0;
                                            z4 = chatActivityEnterView.w1;
                                            A = of4.A(!z4 ? 1.0f : 0.0f, f622, 0.18f, f622);
                                            this.a0 = A;
                                            if (Math.abs((!z4 ? 1.0f : 0.0f) - A) > f17) {
                                            }
                                            if (!q3) {
                                            }
                                            if (!this.Q) {
                                                float interpolation52 = (1.0f - this.a0) * t43.g.getInterpolation(this.L);
                                                int save5 = canvas.save();
                                                float A22 = loa.A(bm0Var.t, 1.4f, 0.878f, chatActivityEnterView.Y4 * f20 * f21 * f24 * interpolation52);
                                                canvas.scale(A22, A22, i2 + chatActivityEnterView.n5, f37);
                                                bm0Var.a(i2 + chatActivityEnterView.n5, f37, canvas, bm0Var.d);
                                                canvas.restoreToCount(save5);
                                                float A32 = loa.A(bm0Var2.t, 1.4f, 0.926f, chatActivityEnterView.Y4 * f20 * f21 * f24 * interpolation52);
                                                int save22 = canvas.save();
                                                canvas.scale(A32, A32, i2 + chatActivityEnterView.n5, f37);
                                                bm0Var2.a(i2 + chatActivityEnterView.n5, f37, canvas, bm0Var2.d);
                                                canvas.restoreToCount(save22);
                                            }
                                        }
                                        if (chatActivityEnterView.l5) {
                                            f4 = Math.max(f4, pm.M(19.0f));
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
                                e = a3i.e(360928);
                                bm0 bm0Var3 = this.n;
                                bm0 bm0Var22 = this.h;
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
                                f20 = (!chatActivityEnterView.l0() ? f18 - chatActivityEnterView.U6 : f18) * f19;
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
                                if (a3i.e(360928)) {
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
                            if (chatActivityEnterView.l0()) {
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
                            e = a3i.e(360928);
                            bm0 bm0Var32 = this.n;
                            bm0 bm0Var222 = this.h;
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
                            f20 = (!chatActivityEnterView.l0() ? f18 - chatActivityEnterView.U6 : f18) * f19;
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
                            if (a3i.e(360928)) {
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
                                f84 = os2.C(f84, 0.6f, 0.4f, 0.0f);
                            }
                            t43 t43Var2 = t43.j;
                            float interpolation6 = t43Var2.getInterpolation(f85);
                            float interpolation7 = t43Var2.getInterpolation(f84);
                            if (!chatActivityEnterView.l0()) {
                                M = (pm.M(16.0f) * interpolation6) + f46;
                            } else if (chatActivityEnterView.U6 > f9) {
                                float M6 = pm.M(19.0f);
                                if (chatActivityEnterView.L0(fArr2)) {
                                    M6 = fArr2[i];
                                }
                                M = pm.V1(f46, M6, chatActivityEnterView.U6);
                            } else {
                                M = f46;
                            }
                            f4 = M * (1.0f - interpolation7);
                            if (a3i.e(360928)) {
                                float f86 = chatActivityEnterView.d5;
                                if (f86 > 0.6f) {
                                    f3 = 0.0f;
                                    f8 = Math.max(0.0f, 1.0f - ((f86 - 0.6f) / 0.4f));
                                    f6 = interpolation7;
                                    f5 = interpolation6;
                                    f7 = 0.0f;
                                    if (chatActivityEnterView.l0()) {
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
                                    e = a3i.e(360928);
                                    bm0 bm0Var322 = this.n;
                                    bm0 bm0Var2222 = this.h;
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
                                    f20 = (!chatActivityEnterView.l0() ? f18 - chatActivityEnterView.U6 : f18) * f19;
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
                                    if (a3i.e(360928)) {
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
                        if (chatActivityEnterView.l0()) {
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
                        e = a3i.e(360928);
                        bm0 bm0Var3222 = this.n;
                        bm0 bm0Var22222 = this.h;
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
                        f20 = (!chatActivityEnterView.l0() ? f18 - chatActivityEnterView.U6 : f18) * f19;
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
                        if (a3i.e(360928)) {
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
                boolean z9 = this.T;
                float f87 = this.U;
                float f88 = this.V;
                float f89 = this.W;
                if (z9 || nVar.d) {
                    nVar.d = z9;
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
            super.onMeasure(i, View.MeasureSpec.makeMeasureSpec(pm.M(194.0f), TLObject.FLAG_30));
            float measuredWidth = getMeasuredWidth() * 0.35f;
            if (measuredWidth > pm.M(140.0f)) {
                measuredWidth = pm.M(140.0f);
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
    /* compiled from: r8-map-id-bcf06262cfde7327881513c3839b00e8b54d10f5809a1186296eb4ff90dac55e */
    public class SlideTextView extends View {
        public StaticLayout H;
        public StaticLayout I;
        public boolean J;
        public boolean K;
        public final Rect L;
        public rq9 M;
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
            boolean z = pm.q.x <= pm.M(320.0f);
            this.O = z;
            TextPaint textPaint = new TextPaint(1);
            this.a = textPaint;
            textPaint.setTextSize(pm.M(z ? 13.0f : 15.0f));
            TextPaint textPaint2 = new TextPaint(1);
            this.b = textPaint2;
            dd8.n(textPaint2, pm.M(15.0f));
            int i = ave.Fl;
            float f = ChatActivityEnterView.s9;
            paint.setColor(ChatActivityEnterView.this.M0(i));
            paint.setStyle(Paint.Style.STROKE);
            paint.setStrokeWidth(pm.O(z ? 1.0f : 1.6f));
            paint.setStrokeCap(Paint.Cap.ROUND);
            paint.setStrokeJoin(Paint.Join.ROUND);
            String M0 = rf6.M0(2131744805, null);
            this.d = M0;
            String M02 = rf6.M0(2131752532, "Cancel");
            this.e = M02;
            this.x = M0.toLowerCase().indexOf(M02.toLowerCase());
            b();
        }

        public final void a() {
            this.r = 1.0f;
        }

        public final void b() {
            int i = ave.Yf;
            float f = ChatActivityEnterView.s9;
            ChatActivityEnterView chatActivityEnterView = ChatActivityEnterView.this;
            int M0 = chatActivityEnterView.M0(i);
            TextPaint textPaint = this.a;
            textPaint.setColor(M0);
            int i2 = ave.Xf;
            int M02 = chatActivityEnterView.M0(i2);
            this.b.setColor(M02);
            textPaint.getAlpha();
            this.s = r4.getAlpha();
            rq9 g0 = ave.g0(pm.M(60.0f), 0, en2.p(chatActivityEnterView.M0(i2), 26));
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
            rq9 rq9Var = this.M;
            if (rq9Var != null) {
                rq9Var.jumpToCurrentState();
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
                int M2 = pm.M(16.0f) + staticLayout.getWidth();
                int M0 = (pm.B(chatActivityEnterView.M0(ave.X5)) >= 0.5f || (lVar = chatActivityEnterView.G2) == null) ? chatActivityEnterView.M0(ave.Yf) : lVar.s.getColor();
                TextPaint textPaint = this.a;
                textPaint.setColor(M0);
                boolean q3 = chatActivityEnterView.q3();
                float alpha = Color.alpha(M0);
                float f9 = this.n;
                textPaint.setAlpha((int) (alpha * (q3 ? Utilities.i(1.0f - (f9 / 0.4f), 1.0f, 0.0f) : 1.0f - f9) * this.r));
                float f10 = this.s;
                float f11 = this.n;
                if (q3) {
                    f11 = Utilities.i((f11 - 0.4f) / 0.6f, 1.0f, 0.0f);
                }
                this.b.setAlpha((int) (f10 * f11));
                int color = textPaint.getColor();
                Paint paint = this.c;
                paint.setColor(color);
                boolean z = this.O;
                if (z) {
                    this.w = pm.M(16.0f);
                } else {
                    System.currentTimeMillis();
                    System.currentTimeMillis();
                    if (this.n == 0.0f && this.r > 0.8f) {
                        float currentTimeMillis = (System.currentTimeMillis() % 2000) / 2000.0f;
                        this.w = (-pm.M(6.0f)) * (currentTimeMillis < 0.5f ? (currentTimeMillis * 4.0f) - 1.0f : 3.0f - (currentTimeMillis * 4.0f));
                    }
                }
                int i3 = this.x;
                boolean z2 = i3 >= 0;
                int M3 = pm.M(5.0f) + ((int) ((getMeasuredWidth() - this.f) / 2.0f));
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
                float M4 = (((((1.0f - f14) * f13) * this.r) + f12) - (f * f14)) + pm.M(16.0f);
                float M5 = z2 ? 0.0f : this.n * pm.M(12.0f);
                if (this.n != 1.0f) {
                    boolean q32 = chatActivityEnterView.q3();
                    float translationX = (chatActivityEnterView.F2.getTranslationX() * 0.3f) + ((1.0f - this.r) * ((-getMeasuredWidth()) / 4.0f));
                    if (q32) {
                        float min = Math.min(0.0f, translationX);
                        float M6 = pm.M(110.0f);
                        float f15 = (1.0f - (1.0f / ((((-min) * 0.55f) / M6) + 1.0f))) * M6;
                        float f16 = ((1.0f - this.r) * ((-getMeasuredWidth()) / 4.0f)) - f15;
                        textPaint.setAlpha((int) (textPaint.getAlpha() * vp1.v(f15, pm.M(140.0f), 1.0f, 0.0f)));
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
                    if (!q32) {
                        ez1 ez1Var = chatActivityEnterView.c1;
                        canvas2.clipRect((ez1Var == null ? 0.0f : ez1Var.getLeftProperty()) + pm.M(f8), 0.0f, getMeasuredWidth(), getMeasuredHeight());
                    }
                    canvas2.save();
                    int i4 = (int) f4;
                    canvas2.translate((i4 - pm.M(z ? 7.0f : 10.0f)) + f7, f5);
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
                    M = (f4 + f2) - (pm.M(f6) * this.n);
                } else {
                    measuredHeight -= pm.M(12.0f) - f5;
                    M = i;
                }
                Rect rect = this.L;
                rect.set((int) M, (int) measuredHeight, (int) (this.I.getWidth() + M), (int) (this.I.getHeight() + measuredHeight));
                rect.inset(-pm.M(f6), -pm.M(f6));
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
                    path.setLastPoint(pm.O(2.5f), f - pm.O(3.12f));
                    this.y.lineTo(0.0f, f);
                    this.y.lineTo(pm.O(2.5f), pm.O(3.12f) + f);
                } else {
                    float f2 = measuredHeight2;
                    path.setLastPoint(pm.O(4.0f), f2 - pm.O(5.0f));
                    this.y.lineTo(0.0f, f2);
                    this.y.lineTo(pm.O(4.0f), pm.O(5.0f) + f2);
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
                    chatActivityEnterView.R3.c1(5, 0, chatActivityEnterView.S ? Integer.MAX_VALUE : 0, chatActivityEnterView.G8, 0L, true);
                    cx1 cx1Var = chatActivityEnterView.N0;
                    chatActivityEnterView.G8 = 0L;
                    cx1Var.setEffect(0L);
                } else {
                    chatActivityEnterView.R3.m0(0);
                    MediaController.x().A0(0, 0, false, chatActivityEnterView.S);
                }
                chatActivityEnterView.T3 = null;
                chatActivityEnterView.V3 = null;
                chatActivityEnterView.W3 = null;
                chatActivityEnterView.a2 = 0L;
                chatActivityEnterView.x3 = false;
                cw6 e0 = cw6.e0(chatActivityEnterView.U);
                long j2 = chatActivityEnterView.I3;
                wu1 wu1Var = chatActivityEnterView.H3;
                if (wu1Var != null && wu1Var.B4) {
                    j = wu1Var.b();
                }
                e0.F1(j2, j, null);
                chatActivityEnterView.L2(2, true);
                chatActivityEnterView.R(true);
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

    public ChatActivityEnterView(Activity activity, cqa cqaVar, wu1 wu1Var, boolean z, wue wueVar) {
        super(activity);
        String str;
        int i;
        vy1 vy1Var;
        this.h = 1.0f;
        this.n = 1.0f;
        this.r = 1.0f;
        this.s = 1.0f;
        this.I = 1.0f;
        this.J = 1.0f;
        this.M = 0.0f;
        byte b = 1;
        this.N = true;
        int i2 = zhf.w0;
        this.U = i2;
        this.V = l5.a(i2);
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
        this.t1 = new fw1(this, b);
        this.C1 = 1.0f;
        this.F1 = new SparseArray();
        this.Q1 = new Paint(1);
        this.T1 = new int[2];
        this.U1 = new int[2];
        this.Z1 = new ud(this, (byte) 19);
        this.n2 = 1.0f;
        this.X2 = -1;
        this.b3 = true;
        this.v3 = -1.0f;
        this.w3 = pm.M(80.0f);
        this.F3 = new int[2];
        this.Q3 = true;
        this.g4 = -1;
        this.i4 = true;
        this.j4 = new ex1(this, b2);
        this.k4 = new zg0(this);
        this.l4 = new qx1(Integer.class, "translationY", b2);
        this.m4 = new b(Float.class, "scale");
        this.n4 = new d(Float.class, "controlsScale");
        this.o4 = new Paint(1);
        this.B4 = new g(this);
        this.C4 = new ep((int[]) null);
        this.D4 = new Paint(1);
        this.J4 = new RectF();
        this.K4 = new Rect();
        this.L4 = new Rect();
        this.P4 = new ex1(this, (byte) 3);
        this.Q4 = new qw1(this, (byte) 4);
        this.R4 = new qw1(this, (byte) 0);
        this.S4 = new qw1(this, (byte) 1);
        this.T4 = new qw1(this, (byte) 2);
        this.U4 = new qw1(this, (byte) 3);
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
        this.B5 = new jri(b3);
        this.c6 = new Paint(2);
        this.e6 = new jv1(this, (byte) 7);
        this.h6 = 1.0f;
        this.i6 = 1.0f;
        this.j6 = 1.0f;
        this.l6 = true;
        this.o6 = new Paint();
        this.p6 = 1.0f;
        this.r6 = new jv1(this, (byte) 12);
        this.u6 = true;
        this.C6 = -1;
        this.K6 = new int[2];
        this.L6 = new int[2];
        this.M6 = new RectF();
        this.O6 = new RectF();
        this.Q6 = new RectF();
        this.Z6 = new jv1(this, b3);
        this.a7 = new ex1(this, (byte) 2);
        this.e7 = new float[2];
        this.f7 = new float[2];
        this.g7 = new int[2];
        this.l7 = new jv1(this, (byte) 23);
        t43 t43Var = t43.h;
        this.m7 = new un(this, 0L, 280L, t43Var);
        this.n7 = new un(this, 0L, 280L, t43Var);
        this.o7 = new gc(this, (byte) 4);
        this.r7 = new fn2[1];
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
        this.b9 = new un(this, 0L, 280L, t43Var);
        this.c9 = new un(this, 0L, 280L, t43Var);
        paint.setXfermode(new PorterDuffXfermode(PorterDuff.Mode.DST_OUT));
        paint.setShader(linearGradient);
        t43 t43Var2 = jb2.V;
        this.f9 = new la4(0, this, t43Var2, 250L);
        this.g9 = new zn0(1, this, t43Var2, 250L, false);
        this.h9 = new zn0(2, this, t43Var, 320L, false);
        this.i9 = new zn0(3, this, t43Var, 320L, false);
        this.m9 = new int[2];
        this.n9 = new int[2];
        this.N4 = wueVar;
        this.O4 = z;
        this.a3 = z && !pm.E && (wu1Var == null || !wu1Var.isInBubbleMode());
        Paint paint2 = new Paint(1);
        this.I2 = paint2;
        paint2.setColor(M0(ave.Mf));
        setFocusable(true);
        setFocusableInTouchMode(true);
        byte b4 = 0;
        setWillNotDraw(false);
        setClipChildren(false);
        ws7.f(this.U).b(this, ws7.n2);
        ws7.f(this.U).b(this, ws7.q2);
        ws7.f(this.U).b(this, ws7.r2);
        ws7.f(this.U).b(this, ws7.o2);
        ws7.f(this.U).b(this, ws7.d6);
        ws7.f(this.U).b(this, ws7.g4);
        ws7.f(this.U).b(this, ws7.p2);
        ws7.f(this.U).b(this, ws7.m2);
        ws7.f(this.U).b(this, ws7.s);
        ws7.f(this.U).b(this, ws7.t2);
        ws7.f(this.U).b(this, ws7.v2);
        ws7.f(this.U).b(this, ws7.g2);
        ws7.f(this.U).b(this, ws7.B0);
        ws7.f(this.U).b(this, ws7.K);
        ws7.f(this.U).b(this, ws7.p1);
        ws7.f(this.U).b(this, ws7.u2);
        ws7.f(this.U).b(this, ws7.U2);
        ws7.f(this.U).b(this, ws7.b3);
        ws7.f(this.U).b(this, ws7.o5);
        ws7.f(this.U).b(this, ws7.W3);
        ws7.e().b(this, ws7.r4);
        this.G3 = activity;
        this.H3 = wu1Var;
        if (wu1Var != null) {
            this.y3 = wu1Var.getClassGuid();
        }
        this.e2 = cqaVar;
        this.f2 = cqaVar;
        cqaVar.setDelegate(this);
        this.t3 = gg7.g1().getBoolean("send_by_enter", false);
        rw1 rw1Var = new rw1(this, activity, b4);
        this.r2 = rw1Var;
        rw1Var.setClipChildren(false);
        rw1Var.setClipToPadding(false);
        rw1Var.setPadding(0, pm.M(1.0f), 0, 0);
        addView(rw1Var, g2i.d(-1, -2.0f, 83, 0.0f, 1.0f, 0.0f, 0.0f));
        rw1 rw1Var2 = new rw1(this, activity, b);
        this.q2 = rw1Var2;
        rw1Var2.setClipChildren(false);
        rw1Var.addView(rw1Var2, g2i.d(-1, -2.0f, 80, 0.0f, 0.0f, 44.0f, 0.0f));
        tw1 tw1Var = new tw1(this, activity);
        this.U0 = tw1Var;
        tw1Var.setContentDescription(rf6.M0(2131754880, null));
        tw1Var.setFocusable(true);
        int M = pm.M(7.5f);
        tw1Var.setPadding(M, M, M, M);
        int i3 = ave.Fl;
        PorterDuff.Mode mode = PorterDuff.Mode.SRC_IN;
        bwe.s(tw1Var, i3, wueVar, mode);
        int i4 = ave.c6;
        int M0 = M0(i4);
        float M2 = pm.M(19.0f);
        int M3 = pm.M(1.0f);
        int M4 = pm.M(3.0f);
        tw1Var.setBackground(ave.U(M2, M0, M3, M4, M3, M4));
        tw1Var.setOnClickListener(new rv1(this, (byte) 3));
        rw1Var2.addView(tw1Var, g2i.d(44, 44.0f, 83, 2.0f, 0.0f, 0.0f, 0.0f));
        V1(false, false);
        ImageView imageView = new ImageView(activity);
        this.V0 = imageView;
        ImageView.ScaleType scaleType = ImageView.ScaleType.CENTER;
        imageView.setScaleType(scaleType);
        imageView.setImageResource(R.drawable.menu_delete_old);
        bwe.s(imageView, i3, wueVar, mode);
        int M02 = M0(i4);
        float M5 = pm.M(19.0f);
        int M6 = pm.M(1.0f);
        int M7 = pm.M(3.0f);
        imageView.setBackground(ave.U(M5, M02, M6, M7, M6, M7));
        imageView.setVisibility(8);
        imageView.setContentDescription(rf6.M0(2131753991, null));
        imageView.setOnClickListener(new sc1((Object) this, (Object) wueVar, (byte) 9));
        rw1Var2.addView(imageView, g2i.d(44, 44.0f, 83, 2.0f, 0.0f, 0.0f, 0.0f));
        if (z) {
            int i5 = wu1Var != null ? wu1Var.k4 : -1;
            nve nveVar = new nve((byte) 3, activity, this);
            this.h2 = nveVar;
            nveVar.setOrientation(0);
            nveVar.setEnabled(false);
            nveVar.setClipChildren(false);
            rw1Var2.addView(nveVar, g2i.d(-2, 44.0f, 85, 0.0f, 0.0f, 44.0f, 0.0f));
            if (i5 != 9) {
                ImageView imageView2 = new ImageView(activity);
                this.A2 = imageView2;
                l43 l43Var = new l43(activity, R.drawable.input_notify_on);
                this.i0 = l43Var;
                imageView2.setImageDrawable(l43Var);
                this.i0.a(this.Y2, false);
                if (this.Y2) {
                    str = "AccDescrChanSilentOn";
                    i = 2131754902;
                } else {
                    str = "AccDescrChanSilentOff";
                    i = 2131754903;
                }
                imageView2.setContentDescription(rf6.M0(i, str));
                bwe.s(imageView2, i3, wueVar, PorterDuff.Mode.MULTIPLY);
                imageView2.setScaleType(scaleType);
                rq9 d0 = ave.d0(M0(i4), 1, -1);
                xve M8 = bwe.M(i4);
                imageView2.setBackground(d0);
                bwe.j(imageView2, d0, null, M8, wueVar);
                imageView2.setVisibility((!this.Z2 || ((vy1Var = this.R3) != null && vy1Var.e0())) ? 8 : 0);
                nveVar.addView(imageView2, g2i.o(44, 44));
                imageView2.setOnClickListener(new uw1(this, wu1Var, activity, b4));
            }
            vw1 vw1Var = new vw1(this, activity, b4);
            this.j2 = vw1Var;
            vw1Var.setScaleType(scaleType);
            bwe.s(vw1Var, i3, wueVar, PorterDuff.Mode.MULTIPLY);
            vw1Var.setImageResource(R.drawable.msg_input_attach2);
            rq9 d02 = ave.d0(M0(i4), 1, -1);
            xve M9 = bwe.M(i4);
            vw1Var.setBackground(d02);
            bwe.j(vw1Var, d02, null, M9, wueVar);
            rw1Var2.addView(vw1Var, g2i.e(44, 44, 85));
            vw1Var.setOnClickListener(new rv1(this, (byte) 4));
            vw1Var.setContentDescription(rf6.M0(2131754917, null));
            H2(1);
        }
        ImageView imageView3 = new ImageView(activity);
        this.l2 = imageView3;
        sd sdVar = new sd(activity);
        this.k2 = sdVar;
        imageView3.setImageDrawable(sdVar);
        imageView3.setScaleType(scaleType);
        PorterDuff.Mode mode2 = PorterDuff.Mode.MULTIPLY;
        bwe.s(imageView3, i3, wueVar, mode2);
        rq9 d03 = ave.d0(M0(i4), 1, pm.M(16.0f));
        xve M10 = bwe.M(i4);
        imageView3.setBackground(d03);
        bwe.j(imageView3, d03, null, M10, wueVar);
        rw1Var.addView(imageView3, g2i.d(44, 44.0f, 51, 0.0f, 1.0f, 0.0f, 0.0f));
        imageView3.setContentDescription(rf6.M0(2131755003, null));
        u8i.a(imageView3);
        imageView3.setOnClickListener(new rv1(this, (byte) 8));
        imageView3.setVisibility(8);
        imageView3.setAlpha(0.0f);
        imageView3.setScaleX(0.6f);
        imageView3.setScaleY(0.6f);
        ImageView imageView4 = new ImageView(activity);
        this.m2 = imageView4;
        imageView4.setImageResource(R.drawable.iv_fullscreen);
        imageView4.setScaleType(scaleType);
        bwe.s(imageView4, i3, wueVar, mode2);
        rq9 d04 = ave.d0(M0(i4), 1, pm.M(16.0f));
        xve M11 = bwe.M(i4);
        imageView4.setBackground(d04);
        bwe.j(imageView4, d04, null, M11, wueVar);
        rw1Var.addView(imageView4, g2i.d(44, 44.0f, 53, 0.0f, 1.0f, 0.0f, 0.0f));
        imageView4.setContentDescription(rf6.M0(2131753986, null));
        u8i.a(imageView4);
        imageView4.setOnClickListener(new rv1(this, (byte) 10));
        imageView4.setVisibility(8);
        imageView4.setAlpha(0.0f);
        imageView4.setScaleX(0.6f);
        imageView4.setScaleY(0.6f);
        if (this.T3 != null) {
            e0();
        }
        ImageView imageView5 = new ImageView(activity);
        this.t2 = imageView5;
        imageView5.setImageResource(R.drawable.send_outline);
        imageView5.setScaleType(scaleType);
        imageView5.setVisibility(8);
        bwe.s(imageView5, ave.Ql, wueVar, mode);
        rw1Var.addView(imageView5, g2i.e(44, 44, 85));
        rw1 rw1Var3 = new rw1(this, activity, (byte) 2);
        this.s2 = rw1Var3;
        rw1Var3.setClipChildren(false);
        rw1Var3.setClipToPadding(false);
        rw1Var.addView(rw1Var3, g2i.e(100, 44, 85));
        a aVar = new a(this, activity, wueVar);
        this.d1 = aVar;
        aVar.setSoundEffectsEnabled(false);
        rw1Var3.addView(aVar, g2i.e(44, 44, 85));
        aVar.setFocusable(true);
        aVar.setImportantForAccessibility(1);
        Drawable mutate = getResources().getDrawable(R.drawable.input_mic).mutate();
        this.E4 = mutate;
        bwe.x(this, mutate, i3, wueVar, mode2);
        Drawable mutate2 = getResources().getDrawable(R.drawable.input_video).mutate();
        this.F4 = mutate2;
        bwe.x(this, mutate2, i3, wueVar, mode2);
        ax1 ax1Var = new ax1(this, activity);
        this.f1 = ax1Var;
        ax1Var.setImportantForAccessibility(2);
        int M12 = pm.M(10.0f);
        ax1Var.setPadding(M12, M12, M12, M12);
        aVar.addView(ax1Var, g2i.c(44.0f, 44));
        ImageView imageView6 = new ImageView(activity);
        this.T0 = imageView6;
        imageView6.setVisibility(4);
        imageView6.setScaleType(ImageView.ScaleType.CENTER_INSIDE);
        bx1 bx1Var = new bx1();
        this.H2 = bx1Var;
        imageView6.setImageDrawable(bx1Var);
        imageView6.setContentDescription(rf6.M0(2131752532, "Cancel"));
        imageView6.setSoundEffectsEnabled(false);
        imageView6.setScaleX(0.1f);
        imageView6.setScaleY(0.1f);
        imageView6.setAlpha(0.0f);
        rq9 d05 = ave.d0(M0(i4), 1, -1);
        xve M13 = bwe.M(i4);
        imageView6.setBackground(d05);
        bwe.j(imageView6, d05, null, M13, wueVar);
        rw1Var3.addView(imageView6, g2i.e(44, 44, 85));
        imageView6.setOnClickListener(new rv1(this, (byte) 12));
        cx1 cx1Var = new cx1(this, activity, e() ? R.drawable.input_schedule : R.drawable.send_plane_24, wueVar);
        this.N0 = cx1Var;
        cx1Var.setVisibility(4);
        cx1Var.setContentDescription(rf6.M0(2131745163, null));
        cx1Var.setSoundEffectsEnabled(false);
        cx1Var.setScaleX(0.1f);
        cx1Var.setScaleY(0.1f);
        cx1Var.setAlpha(0.0f);
        rw1Var3.addView(cx1Var, g2i.e(100, 44, 85));
        cx1Var.setOnClickListener(new rv1(this, (byte) 16));
        byte b5 = 1;
        cx1Var.setOnLongClickListener(new pv1(this, b5));
        if (pm.E1()) {
            rw1Var3.setOnLongClickListener(new pv1(this, b5));
        }
        i8a i8aVar = new i8a(activity, wueVar);
        this.M0 = i8aVar;
        i8aVar.setVisibility(4);
        i8aVar.setOnClickListener(new rv1(this, (byte) 19));
        rw1Var3.addView(i8aVar, g2i.e(44, 44, 85));
        cz1 cz1Var = new cz1(activity);
        kpa kpaVar = (kpa) cz1Var.c;
        this.J0 = cz1Var;
        kpaVar.setTextSize(16);
        cz1Var.invalidate();
        cz1Var.setVisibility(4);
        cz1Var.setSoundEffectsEnabled(false);
        cz1Var.setScaleX(0.1f);
        cz1Var.setScaleY(0.1f);
        cz1Var.setAlpha(0.0f);
        cz1Var.setPadding(pm.M(14.0f), 0, pm.M(14.0f), 0);
        kpaVar.setGravity(21);
        cz1Var.invalidate();
        kpaVar.setTextColor(M0(i3));
        cz1Var.invalidate();
        rw1Var3.addView(cz1Var, g2i.e(74, 44, 85));
        cz1Var.setOnClickListener(new rv1(this, (byte) 22));
        cz1Var.setOnLongClickListener(new pv1(this, b4));
        SharedPreferences f1 = gg7.f1();
        this.p3 = f1.getInt("kbd_height", pm.M(200.0f));
        this.q3 = f1.getInt("kbd_height_land3", pm.M(200.0f));
        e2(false, false);
        R(false);
        K();
        d0();
    }

    public static float A3(float f, float f2, float f3) {
        float i = Utilities.i((f3 - f) / (f2 - f), 1.0f, 0.0f);
        return loa.B(i, 2.0f, 3.0f, i * i);
    }

    public static float B3(float f, float f2, float f3, float f4, float f5, float f6) {
        return loa.A(f6, 0.2f, 0.9f, Utilities.i((((float) Math.hypot(f3 - f, f4 - f2)) / Math.max(1.0f, Math.abs(f5))) * 1.1f, 0.6f, 0.26f));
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
    public static boolean N(int i, long j, org.telegram.ui.ActionBar.e eVar, CharSequence charSequence) {
        pn[] pnVarArr;
        boolean z;
        int i2;
        int i3;
        lqb P0;
        dpd b0;
        Object obj;
        int i4;
        ArrayList<TLRPC.Document> arrayList;
        ArrayList<TLRPC.Document> arrayList2;
        Object obj2;
        ArrayList<TLRPC.Document> arrayList3;
        boolean z2 = false;
        if (charSequence != null && eVar != null && !zhf.h(i).p() && zhf.h(i).e() != j && (charSequence instanceof Spanned) && (pnVarArr = (pn[]) ((Spanned) charSequence).getSpans(0, charSequence.length(), pn.class)) != null) {
            int i5 = 0;
            while (i5 < pnVarArr.length) {
                pn pnVar = pnVarArr[i5];
                if (pnVar != null) {
                    TLRPC.Document document = pnVar.document;
                    if (document == null) {
                        i3 = i;
                        document = en.e(i3, pnVar.getDocumentId());
                    } else {
                        i3 = i;
                    }
                    long documentId = pnVarArr[i5].getDocumentId();
                    if (document == null) {
                        ArrayList u0 = cw6.e0(i3).u0(5);
                        int size = u0.size();
                        ?? r12 = z2;
                        ?? r6 = u0;
                        while (r12 < size) {
                            Object obj3 = r6.get(r12);
                            int i6 = r12 + 1;
                            dpd dpdVar = (dpd) obj3;
                            if (dpdVar != null && (arrayList3 = dpdVar.documents) != null && !arrayList3.isEmpty()) {
                                ArrayList<TLRPC.Document> arrayList4 = dpdVar.documents;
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
                        ArrayList arrayList5 = cw6.e0(i3).w0[1];
                        int size3 = arrayList5.size();
                        ?? r11 = z;
                        ?? r5 = arrayList5;
                        while (r11 < size3) {
                            Object obj4 = r5.get(r11);
                            int i8 = r11 + 1;
                            szc szcVar = (szc) obj4;
                            if (szcVar != null && (arrayList2 = szcVar.covers) != null && !arrayList2.isEmpty()) {
                                ArrayList<TLRPC.Document> arrayList6 = szcVar.covers;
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
                                if (szcVar instanceof uzc) {
                                    arrayList = ((uzc) szcVar).documents;
                                } else {
                                    if ((szcVar instanceof xzc) && szcVar.set != null) {
                                        a7c a7cVar = new a7c();
                                        a7cVar.id = szcVar.set.id;
                                        dpd o0 = cw6.e0(i3).o0(a7cVar, true);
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
                    if (document != null && (P0 = gg7.w1(i3).P0(-j)) != null && P0.emojiset != null && (b0 = cw6.e0(i3).b0(P0.emojiset)) != null) {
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
                    if (document == null || !z77.A3(document)) {
                        j41.b0(eVar).r(document, pm.X2(rf6.M0(2131743277, "UnlockPremiumEmojiHint")), rf6.M0(2131746566, "PremiumMore"), new rh0(eVar, (byte) 1)).j();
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

    public static void a2(View view, boolean z, Paint paint) {
        if (view != null) {
            if (z) {
                view.setLayerType(2, paint);
            } else if (view.getLayerType() != 0) {
                view.setLayerType(0, null);
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public z77 getThreadMessage() {
        wu1 wu1Var = this.H3;
        if (wu1Var != null) {
            return wu1Var.q4;
        }
        return null;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public int getThreadMessageId() {
        z77 z77Var;
        wu1 wu1Var = this.H3;
        if (wu1Var == null || (z77Var = wu1Var.q4) == null) {
            return 0;
        }
        return z77Var.j1();
    }

    private String getTopicKeyString() {
        wu1 wu1Var = this.H3;
        if (wu1Var == null || !wu1Var.B4) {
            return String.valueOf(this.I3);
        }
        return this.I3 + "_" + wu1Var.b();
    }

    public static ValueAnimator k3(ValueAnimator valueAnimator, float f, float f2, final float f3, float f4, ValueAnimator.AnimatorUpdateListener animatorUpdateListener) {
        if (valueAnimator != null) {
            valueAnimator.cancel();
        }
        ValueAnimator ofFloat = ValueAnimator.ofFloat(f, f2);
        ofFloat.addUpdateListener(animatorUpdateListener);
        final float f5 = 1.6f * f3;
        ofFloat.setDuration((long) (1000.0f * f5));
        ofFloat.setStartDelay(0L);
        final float f6 = 1.0f - f4;
        ofFloat.setInterpolator(new TimeInterpolator() { // from class: uv1
            @Override // android.animation.TimeInterpolator
            public final float getInterpolation(float f7) {
                float f8 = ChatActivityEnterView.s9;
                float d = knf.d(f5 * f7, f3, f6);
                if (f7 >= 1.0f) {
                    return 1.0f;
                }
                return d;
            }
        });
        ofFloat.start();
        return ofFloat;
    }

    public static float l3(View view) {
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
        Collections.sort(arrayList, cw6.j2);
        SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder(tq4.a(charSequence, false));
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
                    fec fecVar = (fec) arrayList.get(i);
                    if (fecVar.offset + fecVar.length <= spannableStringBuilder.length()) {
                        if (fecVar instanceof gec) {
                            if (fecVar.offset + fecVar.length < spannableStringBuilder.length() && spannableStringBuilder.charAt(fecVar.offset + fecVar.length) == ' ') {
                                fecVar.length++;
                            }
                            hff hffVar = new hff("" + ((gec) fecVar).user_id.user_id, 3, null);
                            int i2 = fecVar.offset;
                            spannableStringBuilder.setSpan(hffVar, i2, fecVar.length + i2, 33);
                        } else if (fecVar instanceof wec) {
                            if (fecVar.offset + fecVar.length < spannableStringBuilder.length() && spannableStringBuilder.charAt(fecVar.offset + fecVar.length) == ' ') {
                                fecVar.length++;
                            }
                            hff hffVar2 = new hff("" + ((wec) fecVar).user_id, 3, null);
                            int i3 = fecVar.offset;
                            spannableStringBuilder.setSpan(hffVar2, i3, fecVar.length + i3, 33);
                        } else if (fecVar instanceof mec) {
                            qte qteVar = new qte();
                            qteVar.a |= 4;
                            rte rteVar = new rte(qteVar, 0);
                            int i4 = fecVar.offset;
                            cw6.f(rteVar, i4, fecVar.length + i4, spannableStringBuilder, true);
                        } else if (!(fecVar instanceof yec)) {
                            if (fecVar instanceof jec) {
                                qte qteVar2 = new qte();
                                qteVar2.a |= 1;
                                rte rteVar2 = new rte(qteVar2, 0);
                                int i5 = fecVar.offset;
                                cw6.f(rteVar2, i5, fecVar.length + i5, spannableStringBuilder, true);
                            } else if (fecVar instanceof uec) {
                                qte qteVar3 = new qte();
                                qteVar3.a |= 2;
                                rte rteVar3 = new rte(qteVar3, 0);
                                int i6 = fecVar.offset;
                                cw6.f(rteVar3, i6, fecVar.length + i6, spannableStringBuilder, true);
                            } else if (fecVar instanceof afc) {
                                qte qteVar4 = new qte();
                                qteVar4.a |= 8;
                                rte rteVar4 = new rte(qteVar4, 0);
                                int i7 = fecVar.offset;
                                cw6.f(rteVar4, i7, fecVar.length + i7, spannableStringBuilder, true);
                            } else if (fecVar instanceof dfc) {
                                qte qteVar5 = new qte();
                                qteVar5.a |= 16;
                                rte rteVar5 = new rte(qteVar5, 0);
                                int i8 = fecVar.offset;
                                cw6.f(rteVar5, i8, fecVar.length + i8, spannableStringBuilder, true);
                            } else if (fecVar instanceof bfc) {
                                gff gffVar = new gff(fecVar.url, null);
                                int i9 = fecVar.offset;
                                spannableStringBuilder.setSpan(gffVar, i9, fecVar.length + i9, 33);
                            } else if (fecVar instanceof sec) {
                                qte qteVar6 = new qte();
                                qteVar6.a |= 128;
                                int i10 = fecVar.offset;
                                qteVar6.b = i10;
                                qteVar6.c = i10 + fecVar.length;
                                qteVar6.d = fecVar;
                                int i11 = fecVar.offset;
                                tq4 tq4Var = new tq4(spannableStringBuilder.subSequence(i11, fecVar.length + i11).toString(), qteVar6, (sec) fecVar);
                                int i12 = fecVar.offset;
                                spannableStringBuilder.setSpan(tq4Var, i12, fecVar.length + i12, 33);
                            } else if (fecVar instanceof zec) {
                                qte qteVar7 = new qte();
                                qteVar7.a |= 256;
                                rte rteVar6 = new rte(qteVar7, 0);
                                int i13 = fecVar.offset;
                                cw6.f(rteVar6, i13, fecVar.length + i13, spannableStringBuilder, true);
                            } else if (fecVar instanceof nec) {
                                nec necVar = (nec) fecVar;
                                pn pnVar = necVar.document != null ? new pn(necVar.document, fontMetricsInt) : new pn(necVar.document_id, fontMetricsInt);
                                int i14 = fecVar.offset;
                                spannableStringBuilder.setSpan(pnVar, i14, fecVar.length + i14, 33);
                            }
                        }
                    }
                } catch (Exception e) {
                    qe4.g(e, true);
                }
            }
        }
        if (arrayList != null) {
            TreeSet treeSet = new TreeSet();
            HashMap hashMap = new HashMap();
            for (int i15 = 0; i15 < arrayList.size(); i15++) {
                fec fecVar2 = (fec) arrayList.get(i15);
                if (fecVar2.offset + fecVar2.length <= spannableStringBuilder.length()) {
                    int i16 = fecVar2.offset;
                    int i17 = fecVar2.length + i16;
                    if (fecVar2 instanceof iec) {
                        treeSet.add(Integer.valueOf(i16));
                        treeSet.add(Integer.valueOf(i17));
                        hashMap.put(Integer.valueOf(i16), Integer.valueOf((hashMap.containsKey(Integer.valueOf(i16)) ? ((Integer) hashMap.get(Integer.valueOf(i16))).intValue() : 0) | (fecVar2.collapsed ? 16 : 1)));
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
                        q69.e(spannableStringBuilder, i18, i21, z4);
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
                q69.e(spannableStringBuilder, i18, spannableStringBuilder.length(), z4);
            }
        } else {
            z = true;
        }
        CharSequence m = wx3.m(new SpannableStringBuilder(spannableStringBuilder), fontMetricsInt, false, null, 0);
        if (arrayList != null) {
            try {
                for (int size = arrayList.size() - 1; size >= 0; size--) {
                    fec fecVar3 = (fec) arrayList.get(size);
                    if ((fecVar3 instanceof yec) && fecVar3.offset + fecVar3.length <= m.length()) {
                        if (!(m instanceof Spannable)) {
                            m = new SpannableStringBuilder(m);
                        }
                        ((SpannableStringBuilder) m).insert(fecVar3.offset + fecVar3.length, (CharSequence) "```\n");
                        SpannableStringBuilder spannableStringBuilder2 = (SpannableStringBuilder) m;
                        int i22 = fecVar3.offset;
                        StringBuilder sb = new StringBuilder();
                        sb.append("```");
                        String str = fecVar3.language;
                        if (str == null) {
                            str = "";
                        }
                        sb.append(str);
                        sb.append("\n");
                        spannableStringBuilder2.insert(i22, (CharSequence) sb.toString());
                    }
                }
            } catch (Exception e2) {
                qe4.g(e2, z);
            }
        }
        return m;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void setHintGlass(wj5 wj5Var) {
        wu1 wu1Var = this.H3;
        if (wu1Var != null) {
            wj5Var.l(wu1Var.P, null);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void setSlowModeButtonVisible(boolean z) {
        int i;
        int i2 = z ? 0 : 8;
        cz1 cz1Var = this.J0;
        cz1Var.setVisibility(i2);
        if (z) {
            i = pm.M(cz1Var.b ? 26.0f : 16.0f);
        } else {
            i = 0;
        }
        ux1 ux1Var = this.I0;
        if (ux1Var == null || ux1Var.getPaddingRight() == i) {
            return;
        }
        this.I0.setPadding(0, pm.M(9.0f), i, pm.M(10.0f));
    }

    public static int w3(int[] iArr, int i) {
        for (int i2 = 0; i2 < 7; i2++) {
            if (i <= iArr[i2]) {
                return i2;
            }
        }
        return 7;
    }

    public static float x3(int i) {
        int i2 = i * 668265261;
        int i3 = (i2 ^ (i2 >>> 15)) * (-2048144789);
        return ((i3 ^ (i3 >>> 13)) >>> 8) / 1.6777216E7f;
    }

    public static int y3(int i) {
        return (Color.blue(i) + ((Color.green(i) * 6) + (Color.red(i) * 3))) / 10;
    }

    public final AnimatorSet A() {
        AnimatorSet animatorSet = new AnimatorSet();
        nve nveVar = this.h2;
        animatorSet.playTogether(ObjectAnimator.ofFloat(nveVar, (Property<nve, Float>) View.SCALE_X, 1.0f), ObjectAnimator.ofFloat(nveVar, (Property<nve, Float>) View.SCALE_Y, 1.0f));
        return animatorSet;
    }

    /* JADX WARN: Code restructure failed: missing block: B:23:0x0114, code lost:
    
        if (r21.i0 != r3.size()) goto L28;
     */
    /* JADX WARN: Removed duplicated region for block: B:26:0x01a2  */
    /* JADX WARN: Removed duplicated region for block: B:29:0x0208  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void A0(Canvas canvas, fx1 fx1Var) {
        float f;
        Bitmap bitmap;
        Paint paint;
        long j = this.a2;
        if (j <= 0) {
            j = fx1Var.getVideoLength();
        }
        if (j <= 0 || fx1Var.getWidth() == 0) {
            return;
        }
        long h = loa.h((long) (Math.max(0.0f, fx1Var.getRightProgress() - fx1Var.getLeftProgress()) * j), 1000.0f, 1);
        if (h != this.F7 || this.E7 == null) {
            this.F7 = h;
            this.E7 = String.format(Locale.US, "%d:%02d", Long.valueOf(h / 60), Long.valueOf(h % 60));
        }
        float M = pm.M(12.0f);
        TextPaint textPaint = this.x7;
        textPaint.setTextSize(M);
        textPaint.setTypeface(pm.o());
        textPaint.setColor(-1);
        float O = pm.O(9.0f) + pm.O(24.0f) + textPaint.measureText(this.E7);
        float O2 = pm.O(22.0f);
        float width = fx1Var.getWidth() - pm.M(24.0f);
        float leftProgress = (fx1Var.getLeftProgress() * width) + pm.M(12.0f);
        float rightProgress = (fx1Var.getRightProgress() * width) + pm.M(12.0f);
        float f2 = (leftProgress + rightProgress) / 2.0f;
        float height = fx1Var.getHeight() / 2.0f;
        if (rightProgress - leftProgress >= pm.M(16.0f) + O) {
            RectF rectF = pm.P;
            float f3 = O / 2.0f;
            float f4 = O2 / 2.0f;
            rectF.set(f2 - f3, height - f4, f2 + f3, height + f4);
            canvas.save();
            this.C7.rewind();
            this.C7.addRoundRect(rectF, f4, f4, Path.Direction.CW);
            canvas.clipPath(this.C7);
            ArrayList arrayList = fx1Var.w;
            RectF rectF2 = fx1Var.j0;
            boolean z = fx1Var.S;
            RectF rectF3 = this.D7;
            if (z && !arrayList.isEmpty() && fx1Var.getMeasuredWidth() != 0) {
                fx1Var.g(rectF2);
                if (fx1Var.h0 != null) {
                    f = 2.0f;
                } else {
                    f = 2.0f;
                }
                int max = Math.max(8, (int) (rectF2.width() / 8.0f));
                int max2 = Math.max(4, (int) (rectF2.height() / 8.0f));
                try {
                    Bitmap bitmap2 = fx1Var.h0;
                    if (bitmap2 == null || bitmap2.getWidth() != max || fx1Var.h0.getHeight() != max2) {
                        Bitmap bitmap3 = fx1Var.h0;
                        if (bitmap3 != null) {
                            bitmap3.recycle();
                        }
                        fx1Var.h0 = Bitmap.createBitmap(max, max2, Bitmap.Config.ARGB_8888);
                    }
                    fx1Var.h0.eraseColor(0);
                    Canvas canvas2 = new Canvas(fx1Var.h0);
                    canvas2.scale(max / rectF2.width(), max2 / rectF2.height());
                    canvas2.translate(-rectF2.left, -rectF2.top);
                    fx1Var.b(canvas2, (int) rectF2.top, new Paint(2));
                    Utilities.stackBlurBitmap(fx1Var.h0, 3);
                    fx1Var.i0 = arrayList.size();
                    rectF3.set(rectF2);
                    bitmap = fx1Var.h0;
                } catch (Throwable th) {
                    qe4.g(th, true);
                }
                if (bitmap != null) {
                    canvas.drawBitmap(bitmap, (Rect) null, rectF3, this.A7);
                }
                canvas.drawColor(1711276032);
                canvas.restore();
                float O3 = pm.O(1.0f) + ((pm.O(6.0f) + (pm.O(7.0f) + rectF.left)) - pm.O(4.8f));
                float O4 = pm.O(11.0f);
                this.B7.rewind();
                float f5 = O4 / f;
                this.B7.moveTo(O3, height - f5);
                this.B7.lineTo(pm.O(9.6f) + O3, height);
                this.B7.lineTo(O3, f5 + height);
                this.B7.close();
                paint = this.y7;
                paint.setColor(-1);
                if (!(paint.getPathEffect() instanceof CornerPathEffect)) {
                    paint.setPathEffect(new CornerPathEffect(pm.O(1.6f)));
                }
                canvas.drawPath(this.B7, paint);
                canvas.drawText(this.E7, pm.O(24.0f) + rectF.left, height - ((textPaint.ascent() + textPaint.descent()) / f), textPaint);
            }
            f = 2.0f;
            bitmap = null;
            if (bitmap != null) {
            }
            canvas.drawColor(1711276032);
            canvas.restore();
            float O32 = pm.O(1.0f) + ((pm.O(6.0f) + (pm.O(7.0f) + rectF.left)) - pm.O(4.8f));
            float O42 = pm.O(11.0f);
            this.B7.rewind();
            float f52 = O42 / f;
            this.B7.moveTo(O32, height - f52);
            this.B7.lineTo(pm.O(9.6f) + O32, height);
            this.B7.lineTo(O32, f52 + height);
            this.B7.close();
            paint = this.y7;
            paint.setColor(-1);
            if (!(paint.getPathEffect() instanceof CornerPathEffect)) {
            }
            canvas.drawPath(this.B7, paint);
            canvas.drawText(this.E7, pm.O(24.0f) + rectF.left, height - ((textPaint.ascent() + textPaint.descent()) / f), textPaint);
        }
    }

    public final boolean A1() {
        return this.Z0 != null;
    }

    public final void A2() {
        z2();
        nve nveVar = this.h2;
        if (nveVar != null) {
            nveVar.setTranslationX(this.H + this.y + this.X8);
            nveVar.setAlpha(SystemClock.uptimeMillis() < this.W8 ? 0.0f : this.I * this.J);
            nveVar.setVisibility(nveVar.getAlpha() > 0.0f ? 0 : 8);
            vw1 vw1Var = this.j2;
            if (vw1Var != null && this.n6) {
                vw1Var.setAlpha(this.n2 * this.J);
            }
        }
        dx1 dx1Var = this.B2;
        if (dx1Var != null) {
            dx1Var.setTranslationX(dx1Var.a);
        }
    }

    public final boolean B() {
        sq0 sq0Var = this.p0;
        return sq0Var != null && sq0Var.w;
    }

    public final void B0(boolean z) {
        vw1 vw1Var = this.j2;
        if (vw1Var != null) {
            vw1Var.invalidate();
        }
        nve nveVar = this.h2;
        if (nveVar == null || this.Q2 || this.x3 || t3() || this.T3 != null) {
            return;
        }
        ux1 ux1Var = this.I0;
        if (ux1Var == null || ux1Var.length() <= 0) {
            this.W8 = 0L;
            if (z) {
                this.I = 0.0f;
                A2();
            }
            E1();
            this.y = 0.0f;
            this.X8 = pm.M(8.0f);
            A2();
            ValueAnimator ofFloat = ValueAnimator.ofFloat(pm.M(8.0f), 0.0f);
            ofFloat.addUpdateListener(new nv1(this, (byte) 18));
            AnimatorSet animatorSet = new AnimatorSet();
            animatorSet.playTogether(ObjectAnimator.ofFloat(nveVar, this.R4, 1.0f), ofFloat, A());
            if (vw1Var != null) {
                ViewPropertyAnimator viewPropertyAnimator = this.i2;
                if (viewPropertyAnimator != null) {
                    viewPropertyAnimator.cancel();
                    this.i2 = null;
                }
                if (z || vw1Var.getAlpha() < 0.05f) {
                    this.n2 = 0.0f;
                    vw1Var.setAlpha(0.0f);
                    vw1Var.setScaleX(0.88f);
                    vw1Var.setScaleY(0.88f);
                }
                this.n2 = 1.0f;
                animatorSet.playTogether(ObjectAnimator.ofFloat(vw1Var, (Property<vw1, Float>) View.ALPHA, 1.0f), ObjectAnimator.ofFloat(vw1Var, (Property<vw1, Float>) View.SCALE_X, 1.0f), ObjectAnimator.ofFloat(vw1Var, (Property<vw1, Float>) View.SCALE_Y, 1.0f));
            }
            animatorSet.setDuration(220L);
            animatorSet.setInterpolator(t43.h);
            animatorSet.start();
        }
    }

    public boolean B1() {
        return true;
    }

    /* JADX WARN: Code restructure failed: missing block: B:91:0x01b9, code lost:
    
        if (android.text.TextUtils.isEmpty(r1 == null ? "" : pm.q1(r1.getTextToUse())) == false) goto L120;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void B2(boolean z) {
        vw1 vw1Var;
        if (this.O4) {
            wu1 wu1Var = this.H3;
            boolean z2 = (wu1Var == null || wu1Var.k6) ? z : false;
            boolean N0 = N0();
            boolean z3 = this.p9 != 1 && this.I3 > 0;
            vw1 vw1Var2 = this.p2;
            boolean z4 = vw1Var2 != null && vw1Var2.getVisibility() == 0;
            byte b = 8;
            if (!N0 && !this.h3 && this.f3 == null) {
                vw1 vw1Var3 = this.p2;
                if (vw1Var3 != null) {
                    vw1Var3.setVisibility(8);
                }
            } else if (this.f3 != null) {
                if (a1() && this.X2 == 1 && this.f3.is_persistent) {
                    vw1 vw1Var4 = this.p2;
                    if (vw1Var4 != null && vw1Var4.getVisibility() != 8) {
                        this.p2.setVisibility(8);
                    }
                } else {
                    X();
                    if (this.p2.getVisibility() != 0) {
                        this.p2.setVisibility(0);
                    }
                    this.M2.a(R.drawable.input_bot2, true);
                    this.p2.setContentDescription(rf6.M0(2131754914, "AccDescrBotKeyboard"));
                }
            } else if (z3) {
                vw1 vw1Var5 = this.p2;
                if (vw1Var5 != null) {
                    vw1Var5.setVisibility(8);
                }
            } else {
                X();
                this.M2.a(R.drawable.input_bot1, true);
                this.p2.setContentDescription(rf6.M0(2131754915, "AccDescrBotCommands"));
                this.p2.setVisibility(0);
            }
            if (z3) {
                Y();
            }
            vw1 vw1Var6 = this.p2;
            boolean z5 = (vw1Var6 != null && vw1Var6.getVisibility() == 0) != z4;
            sq0 sq0Var = this.p0;
            byte b2 = 2;
            if (sq0Var != null) {
                boolean z6 = sq0Var.x;
                sq0Var.setWebView(this.p9 == 3);
                sq0 sq0Var2 = this.p0;
                String M0 = this.p9 == 2 ? rf6.M0(2131752834, null) : this.m0;
                if (M0 == null) {
                    sq0Var2.getClass();
                    M0 = rf6.M0(2131752834, null);
                }
                String str = sq0Var2.n;
                boolean z7 = str == null || !str.equals(M0);
                sq0Var2.n = M0;
                sq0Var2.r = null;
                sq0Var2.requestLayout();
                pm.Y3(this.p0, z3, 0.5f, true, z2);
                z5 = z5 || z7 || z6 != this.p0.x;
            }
            if (z5 && z2) {
                tw1 tw1Var = this.U0;
                Float valueOf = Float.valueOf(tw1Var.getX());
                HashMap hashMap = this.F0;
                hashMap.put(tw1Var, valueOf);
                ux1 ux1Var = this.I0;
                if (ux1Var != null) {
                    hashMap.put(ux1Var, Float.valueOf(ux1Var.getX()));
                }
                vw1 vw1Var7 = this.p2;
                boolean z8 = vw1Var7 != null && vw1Var7.getVisibility() == 0;
                if (z8 != z4 && (vw1Var = this.p2) != null) {
                    vw1Var.setVisibility(0);
                    if (z8) {
                        this.p2.setAlpha(0.0f);
                        this.p2.setScaleX(0.1f);
                        this.p2.setScaleY(0.1f);
                    } else if (!z8) {
                        this.p2.setAlpha(1.0f);
                        this.p2.setScaleX(1.0f);
                        this.p2.setScaleY(1.0f);
                    }
                    pm.X3(this.p2, z8, 0.1f, true, 1.0f, true, new nv1(this, b));
                }
            }
            vw1 vw1Var8 = this.p2;
            if (vw1Var8 != null && vw1Var8.getVisibility() == 0) {
                ux1 ux1Var2 = this.I0;
            }
            b2 = this.t7;
            H2(b2);
        }
    }

    public final boolean C() {
        uh2 D = D();
        return (TextUtils.equals((String) D.b, (String) this.U2.b) && cw6.N((ArrayList) this.U2.c, (ArrayList) D.c)) ? false : true;
    }

    public final ps0 C0(z77 z77Var, boolean z) {
        boolean z2 = true;
        ps0 ps0Var = new ps0(z77Var.K1, z77Var.k, z2, z2, (byte) 5);
        if (z) {
            ux1 ux1Var = this.I0;
            CharSequence[] charSequenceArr = {ux1Var == null ? "" : ux1Var.getTextToUse()};
            ArrayList Z = cw6.e0(this.U).Z(charSequenceArr, true, true);
            SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder(charSequenceArr[0].toString());
            z77.b(spannableStringBuilder, Z, true, true, false, true, 0);
            ps0Var.z = z77.Q5(wx3.m(spannableStringBuilder, ave.i2.getFontMetricsInt(), false, null, 0), Z, ave.i2.getFontMetricsInt(), false);
        }
        return ps0Var;
    }

    public final boolean C1() {
        if (this.s7 == 0) {
            return false;
        }
        if (SystemClock.uptimeMillis() < this.s7) {
            return true;
        }
        this.s7 = 0L;
        return false;
    }

    public final void C2() {
        int d;
        l86 l86Var;
        int K0;
        View m;
        sx1 sx1Var = this.q0;
        if (sx1Var != null) {
            int childCount = sx1Var.c.getChildCount();
            int i = 0;
            for (int i2 = 0; i2 < childCount; i2++) {
                View childAt = this.q0.c.getChildAt(i2);
                if (i2 < 4) {
                    i += childAt.getMeasuredHeight();
                }
            }
            cqa cqaVar = this.e2;
            if (i > 0) {
                d = c50.d(childCount > 4 ? 12.0f : 0.0f, (cqaVar.getMeasuredHeight() - i) - pm.M(8.0f), 0);
            } else {
                d = ((ArrayList) this.r0.d).size() > 4 ? c50.d(162.8f, cqaVar.getMeasuredHeight(), 0) : c50.d((Math.max(1, Math.min(4, ((ArrayList) this.r0.d).size())) * 36) + 8, cqaVar.getMeasuredHeight(), 0);
            }
            if (this.q0.c.getPaddingTop() != d) {
                this.q0.c.setTopGlowOffset(d);
                if (this.T8 == -1 && this.q0.getVisibility() == 0 && this.q0.c.getLayoutManager() != null && (K0 = (l86Var = (l86) this.q0.c.getLayoutManager()).K0()) >= 0 && (m = l86Var.m(K0)) != null) {
                    this.T8 = K0;
                    this.U8 = m.getTop() - this.q0.c.getPaddingTop();
                }
                this.q0.c.setPadding(0, d, 0, pm.M(8.0f));
            }
        }
    }

    public final uh2 D() {
        ux1 ux1Var = this.I0;
        boolean z = false;
        CharSequence[] charSequenceArr = {pm.q1(ux1Var == null ? "" : ux1Var.getTextToUse())};
        ArrayList Z = cw6.e0(this.U).Z(charSequenceArr, true, true);
        CharSequence charSequence = charSequenceArr[0];
        int size = Z.size();
        for (int i = 0; i < size; i++) {
            fec fecVar = (fec) Z.get(i);
            if (fecVar.offset + fecVar.length > charSequence.length()) {
                fecVar.length = charSequence.length() - fecVar.offset;
            }
        }
        uh2 uh2Var = new uh2((byte) 15, z);
        uh2Var.b = charSequence.toString();
        uh2Var.c = Z;
        return uh2Var;
    }

    public final void D0() {
        if (this.B6 != null || this.I0 == null) {
            return;
        }
        pp3 pp3Var = new pp3(this.I0);
        this.B6 = pp3Var;
        pp3Var.C = true;
        pp3Var.D = true;
        pp3Var.F = 0.0f;
        pp3Var.E = pm.M(5.0f);
        ma2 I0 = I0();
        if (I0 != null) {
            if (this.N6 == null) {
                this.N6 = new bp3();
            }
            if (I0.n == null) {
                I0.n = new o11((Object) this, (Object) I0, (byte) 20);
            }
        }
        int max = Math.max(this.I0.getWidth(), pm.q.x);
        pp3 pp3Var2 = this.B6;
        int M = pm.M(160.0f);
        pp3Var2.getClass();
        oya oyaVar = pp3Var2.c;
        if (max <= 0 || M <= 0) {
            return;
        }
        int M2 = (pm.M(4.0f) + max) * M;
        int[] iArr = pp3Var2.G;
        if (iArr == null || iArr.length < M2) {
            try {
                pp3Var2.G = new int[M2];
            } catch (Throwable unused) {
            }
        }
        try {
            Bitmap createBitmap = Bitmap.createBitmap(pm.M(24.0f), pm.M(12.0f), Bitmap.Config.ARGB_8888);
            Canvas canvas = new Canvas(createBitmap);
            canvas.drawColor(-16777216);
            int i = pp3Var2.w;
            int i2 = pp3Var2.x;
            pp3Var2.w = 0;
            pp3Var2.x = createBitmap.getHeight();
            int f = pp3Var2.f(64, createBitmap, true);
            for (int i3 = 0; i3 < f; i3++) {
                float[] fArr = pp3Var2.i;
                int i4 = i3 * 3;
                oyaVar.h(fArr[i4], fArr[i4 + 1], 1.0f, -1.0f, 0.05f, 0.0f);
            }
            oyaVar.b(canvas, 1.0f);
            oyaVar.a();
            pp3Var2.k = 0;
            pp3Var2.w = i;
            pp3Var2.x = i2;
            createBitmap.recycle();
        } catch (Throwable unused2) {
        }
    }

    public final void D1(wj5 wj5Var) {
        float f;
        cx1 cx1Var = this.N0;
        if (cx1Var == null || getWidth() == 0) {
            return;
        }
        ux1 ux1Var = this.I0;
        Editable text = ux1Var != null ? ux1Var.getText() : null;
        if (text == null || TextUtils.isEmpty(text.toString().trim())) {
            if (wj5Var.c0) {
                wj5Var.f(true);
                return;
            }
            return;
        }
        getLocationInWindow(this.K6);
        boolean z = cx1Var.getParent() instanceof View;
        int[] iArr = this.L6;
        if (z) {
            ((View) cx1Var.getParent()).getLocationInWindow(iArr);
            iArr[0] = cx1Var.getLeft() + iArr[0];
            iArr[1] = cx1Var.getTop() + iArr[1];
        } else {
            cx1Var.getLocationInWindow(iArr);
        }
        float width = cx1Var.getWidth() / 2.0f;
        RectF rectF = this.M6;
        cx1Var.c(rectF);
        if (rectF.width() > 0.0f) {
            float f2 = rectF.top;
            float centerX = rectF.centerX();
            f = f2;
            width = centerX;
        } else {
            f = 0.0f;
        }
        RectF rectF2 = cx1Var.B0;
        if (rectF2 != null && rectF2.width() > 0.0f && Math.abs(rectF2.width() - rectF2.height()) < 1.0f) {
            width = rectF2.centerX();
        }
        float f3 = (iArr[0] - r1[0]) + width;
        float M = ((iArr[1] - r1[1]) + f) - pm.M(5.0f);
        int max = Math.max(0, Math.min(pm.M(8.0f), (int) Math.floor((getWidth() - f3) - pm.M(28.0f))));
        if (wj5Var.getPaddingRight() != max) {
            wj5Var.setPadding(pm.M(8.0f), 0, max, 0);
        }
        wj5Var.q(1.0f, -((getWidth() - max) - f3));
        float M2 = M - pm.M(200.0f);
        if (Math.abs(wj5Var.getTranslationY() - M2) > 0.5f) {
            wj5Var.setTranslationY(M2);
        }
    }

    public final void D2(boolean z) {
        if (this.p9 != 1 && this.I3 > 0) {
            Y();
        }
        sq0 sq0Var = this.p0;
        if (sq0Var != null) {
            sq0Var.setWebView(N0());
        }
        B2(z);
    }

    public final float E(boolean z) {
        float f;
        float f2;
        zn0 zn0Var = this.g9;
        la4 la4Var = this.f9;
        if (z) {
            f = la4Var.h ? la4Var.g : la4Var.f;
            f2 = zn0Var.f ? 1.0f : 0.0f;
        } else {
            f = la4Var.f;
            f2 = zn0Var.e;
        }
        return ((this.y2 != null ? r2.getMeasuredHeight() : 0) * f2) + f;
    }

    public final xo3 E0() {
        xo3 xo3Var = this.m1;
        if (xo3Var != null) {
            return xo3Var;
        }
        xo3 xo3Var2 = new xo3(getContext(), new e(this));
        this.m1 = xo3Var2;
        return xo3Var2;
    }

    public final void E1() {
        nve nveVar = this.h2;
        if (nveVar != null) {
            boolean z = this.I < 0.05f || nveVar.getVisibility() != 0 || nveVar.getAlpha() < 0.05f;
            if (z && this.I >= 0.05f) {
                this.I = 0.0f;
                A2();
            }
            if (z && this.y > pm.M(8.0f)) {
                this.y = pm.M(8.0f);
                A2();
            }
            if (z) {
                nveVar.setPivotX(nveVar.getWidth());
                nveVar.setPivotY(nveVar.getHeight() / 2.0f);
                nveVar.setScaleX(0.88f);
                nveVar.setScaleY(0.88f);
            }
        }
    }

    public final void E2() {
        ux1 ux1Var = this.I0;
        boolean z = false;
        k2((ux1Var == null || ux1Var.getLineCount() <= 2 || this.I0.getText() == null || TextUtils.isEmpty(this.I0.getText().toString().trim())) ? false : true);
        ux1 ux1Var2 = this.I0;
        if (ux1Var2 != null && ux1Var2.getLineCount() > 2 && this.I0.getText() != null && !TextUtils.isEmpty(this.I0.getText().toString().trim())) {
            z = true;
        }
        r2(z);
    }

    public final boolean F() {
        ux1 ux1Var;
        Editable text;
        wu1 wu1Var = this.H3;
        if (wu1Var == null || wu1Var.B() || this.n6) {
            return false;
        }
        xo3 xo3Var = this.m1;
        if (xo3Var == null || !xo3Var.q()) {
            return this.v2 ? this.w2 != null : (this.T3 != null || (ux1Var = this.I0) == null || (text = ux1Var.getText()) == null || TextUtils.isEmpty(text.toString().trim())) ? false : true;
        }
        return false;
    }

    public final vwf F0() {
        vwf vwfVar = this.u1;
        if (vwfVar != null) {
            return vwfVar;
        }
        vwf vwfVar2 = new vwf(getContext(), new c(this));
        this.u1 = vwfVar2;
        return vwfVar2;
    }

    public final void F1(int i, int i2, CharSequence charSequence, boolean z) {
        if (this.I0 == null) {
            return;
        }
        try {
            SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder(this.I0.getText());
            spannableStringBuilder.replace(i, i2 + i, charSequence);
            if (z) {
                wx3.m(spannableStringBuilder, this.I0.getPaint().getFontMetricsInt(), false, null, 0);
            }
            this.I0.setText(spannableStringBuilder);
            this.I0.setSelection(i + charSequence.length());
        } catch (Exception e) {
            qe4.g(e, true);
        }
    }

    public final void F2() {
        float f = (1.0f - this.D1) * this.B1;
        float V1 = f > 0.0f ? pm.V1(1.0f, 0.6f, f) : 1.0f;
        float f2 = this.r * this.h * V1;
        tw1 tw1Var = this.U0;
        tw1Var.setScaleX(f2);
        tw1Var.setScaleY(this.r * this.h * V1);
        tw1Var.setAlpha((1.0f - f) * this.s * this.n);
    }

    public final void G() {
        c6 c6Var = this.h1;
        if (c6Var != null) {
            c6Var.setVisibility(8);
        }
        RecordCircle recordCircle = this.F2;
        if (recordCircle != null) {
            recordCircle.setVisibility(8);
        }
        this.l3 = null;
        this.b6 = false;
        e1();
        if (this.h2 != null) {
            this.y = 0.0f;
            A2();
        }
        SlideTextView slideTextView = this.c2;
        if (slideTextView != null) {
            slideTextView.setCancelToProgress(0.0f);
        }
        this.R3.i();
        Q2(true);
    }

    public final void G1() {
        h2(false, true, false, true);
        p2(0, 0, false, true);
        if (getEditField() != null && !TextUtils.isEmpty(getEditField().getText())) {
            getEditField().setText("");
        }
        this.x3 = false;
        ax1 ax1Var = this.f1;
        if (ax1Var != null) {
            ax1Var.setVisibility(0);
        }
        this.c3 = true;
        e1();
        G();
        U0();
        l lVar = this.G2;
        if (lVar != null) {
            lVar.setVisibility(8);
        }
        RecordCircle recordCircle = this.F2;
        if (recordCircle != null) {
            recordCircle.i();
        }
    }

    public final void G2(boolean z) {
        boolean z2;
        boolean z3;
        String str;
        fyb fybVar;
        String str2;
        z77 z77Var;
        TLRPC.ReplyMarkup replyMarkup;
        TLRPC.ReplyMarkup replyMarkup2;
        ux1 ux1Var = this.I0;
        if (ux1Var != null) {
            CharSequence charSequence = this.e;
            boolean z4 = false;
            if (charSequence != null) {
                ux1Var.s(charSequence, z);
                ux1 ux1Var2 = this.I0;
                String str3 = this.f;
                ov3 ov3Var = ux1Var2.y0;
                if (ov3Var != null) {
                    if (!rf6.a0 && z) {
                        z4 = true;
                    }
                    ov3Var.t(str3, z4, true);
                    return;
                }
                return;
            }
            if (!this.D0 && !Z0()) {
                SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder(" d ".concat(rf6.M0(2131746752, "PlainTextRestrictedHint")));
                spannableStringBuilder.setSpan(new fn2(R.drawable.msg_mini_lock3, 0), 1, 2, 0);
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
            S2();
            wu1 wu1Var = this.H3;
            boolean z5 = wu1Var != null && wu1Var.k4 == 8 && wu1Var.m4;
            long Q1 = wu1Var != null ? wu1Var.getMessagesController().Q1(wu1Var.a()) : 0L;
            if (Q1 > 0) {
                Q1 *= getMessagesCount();
            }
            int i2 = wu1Var != null ? wu1Var.k4 : -1;
            if (i2 == 9) {
                this.I0.setHintText(rf6.M0(2131742204, null));
                return;
            }
            if (i2 == 5) {
                if ("hello".equalsIgnoreCase(wu1Var.j4)) {
                    this.I0.setHintText(rf6.M0(2131752710, null));
                    return;
                }
                boolean equalsIgnoreCase = "away".equalsIgnoreCase(wu1Var.j4);
                ux1 ux1Var3 = this.I0;
                if (equalsIgnoreCase) {
                    ux1Var3.setHintText(rf6.M0(2131752779, null));
                    return;
                } else {
                    ux1Var3.setHintText(rf6.M0(2131752615, null));
                    return;
                }
            }
            fn2[] fn2VarArr = this.r7;
            if (z5) {
                this.I0.setHintText(Q1 > 0 ? n2b.c1(rf6.a0(null, null, 2131743816, rf6.E((int) Q1, ','), fn2VarArr)) : rf6.a0(null, null, 2131743817, new Object[0]));
                fn2 fn2Var = fn2VarArr[0];
                if (fn2Var != null) {
                    fn2Var.K = 0.9f;
                    return;
                }
                return;
            }
            if (this.T2 != null) {
                this.I0.setHintText(rf6.M0(2131752649, null));
                return;
            }
            z77 z77Var2 = this.L3;
            if (z77Var2 != null && (replyMarkup2 = z77Var2.k.reply_markup) != null && !TextUtils.isEmpty(replyMarkup2.placeholder)) {
                this.I0.s(this.L3.k.reply_markup.placeholder, z);
                return;
            }
            if (this.R2 != null) {
                this.I0.setHintText(this.S2 ? rf6.M0(2131752504, null) : rf6.M0(2131743341, null));
                return;
            }
            if (Q1 > 0) {
                this.I0.setHintText(n2b.h1(false, rf6.a0(null, null, 2131743339, rf6.E((int) Q1, ',')), fn2VarArr));
                fn2 fn2Var2 = fn2VarArr[0];
                if (fn2Var2 != null) {
                    fn2Var2.K = 0.9f;
                    return;
                }
                return;
            }
            if (this.b1 && (z77Var = this.e3) != null && (replyMarkup = z77Var.k.reply_markup) != null && !TextUtils.isEmpty(replyMarkup.placeholder)) {
                this.I0.s(this.e3.k.reply_markup.placeholder, z);
                return;
            }
            if (wu1Var != null && wu1Var.d8()) {
                z77 z77Var3 = this.M3;
                if (z77Var3 != null && (fybVar = z77Var3.j1) != null && (str2 = fybVar.title) != null) {
                    this.I0.s(rf6.a0(null, null, 2131743338, str2), z);
                    return;
                }
                fyb g = gg7.w1(this.U).m4.g(wu1Var.e.id, 1L);
                if (g == null || (str = g.title) == null) {
                    this.I0.s(rf6.M0(2131743341, null), z);
                    return;
                } else {
                    this.I0.s(rf6.a0(null, null, 2131743338, str), z);
                    return;
                }
            }
            if (nth.y(this.I3)) {
                iqb O0 = gg7.w1(this.V.a).O0(Long.valueOf(-this.I3));
                lqb P0 = gg7.w1(this.V.a).P0(-this.I3);
                z3 = gd2.V(O0);
                z2 = !z3 && gd2.M(O0, P0, false) == (-this.I3);
            } else {
                z2 = false;
                z3 = false;
            }
            if (z2) {
                this.I0.setHintText(rf6.M0(2131745161, "SendAnonymously"));
                return;
            }
            s8d b2 = gg7.w1(this.V.a).b2(Long.valueOf(this.I3));
            if (b2 != null && b2.bot_forum_view && !b2.bot_forum_can_manage_topics && wu1Var != null && !wu1Var.B4) {
                this.I0.setHintText(rf6.M0(2131745156, null));
                return;
            }
            if (wu1Var != null && wu1Var.u8() && !wu1Var.B4) {
                boolean z6 = wu1Var.q4 != null && wu1Var.z4;
                ux1 ux1Var4 = this.I0;
                if (z6) {
                    ux1Var4.setHintText(rf6.M0(2131751928, null));
                    return;
                } else {
                    ux1Var4.setHintText(rf6.M0(2131745792, "Reply"));
                    return;
                }
            }
            if (!z3) {
                this.I0.setHintText(rf6.M0(2131743341, null));
                return;
            }
            boolean z7 = this.Y2;
            ux1 ux1Var5 = this.I0;
            if (z7) {
                ux1Var5.s(rf6.M0(2131752216, "ChannelSilentBroadcast"), z);
            } else {
                ux1Var5.s(rf6.M0(2131752383, "ChannelBroadcast"), z);
            }
        }
    }

    public final void H() {
        if (this.W2 && this.g1) {
            this.R3.c1(5, 0, this.S ? Integer.MAX_VALUE : 0, this.G8, 0L, true);
            this.G8 = 0L;
            this.N0.setEffect(0L);
        } else {
            this.R3.m0(0);
            MediaController.x().A0(0, 0, false, false);
        }
        this.x3 = false;
        L2(2, true);
    }

    public final void H1() {
        if (this.M1 || this.V1 != null) {
            pm.r(this.Z1);
            ValueAnimator valueAnimator = this.Y1;
            if (valueAnimator != null) {
                valueAnimator.cancel();
                this.Y1 = null;
            }
            exf exfVar = this.V1;
            if (exfVar != null) {
                if (exfVar.c.hasFocus()) {
                    pm.x1(this.V1.c);
                    this.V1.c.clearFocus();
                }
                this.V1.setCollapsing(true);
            }
            this.W1 = false;
            this.d6 = false;
            c2(false);
            w(0.0f);
            ma9 ma9Var = this.l1;
            if (ma9Var != null) {
                ma9Var.setVisibility(8);
            }
            d79 d79Var = this.k1;
            if (d79Var != null) {
                d79Var.setVisibility(0);
            }
            l lVar = this.G2;
            if (lVar != null) {
                this.f6 = 0.0f;
                lVar.setTranslationY(this.g6 + this.l9);
            }
            cx1 cx1Var = this.N0;
            if (cx1Var != null) {
                pm.r(this.e6);
                cx1Var.setIconDimmed(false);
            }
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final void H2(int i) {
        ImageView imageView;
        dx1 dx1Var;
        int M;
        dx1 dx1Var2;
        vw1 vw1Var;
        xo3 xo3Var;
        int M2;
        a aVar;
        this.t7 = i;
        if (this.I0 != null) {
            z77 z77Var = this.R2;
            if (z77Var == null || z77Var.F5()) {
                FrameLayout.LayoutParams layoutParams = (FrameLayout.LayoutParams) this.I0.getLayoutParams();
                int i2 = layoutParams.rightMargin;
                boolean z = this.n6;
                cx1 cx1Var = this.N0;
                if (z && this.o9) {
                    layoutParams.rightMargin = Math.max(0, cx1Var.l() - pm.M(44.0f)) + pm.M(this.p5 ? 50.0f : 2.0f);
                } else if ((i == 1 || i == 2) && !(this.o1 && (xo3Var = this.m1) != null && xo3Var.r())) {
                    vw1 vw1Var2 = this.p2;
                    if (vw1Var2 == null || vw1Var2.getVisibility() != 0 || (dx1Var2 = this.B2) == null || dx1Var2.getVisibility() != 0 || (vw1Var = this.j2) == null || vw1Var.getVisibility() != 0) {
                        vw1 vw1Var3 = this.p2;
                        if ((vw1Var3 == null || vw1Var3.getVisibility() != 0) && (((imageView = this.A2) == null || imageView.getVisibility() != 0) && ((dx1Var = this.B2) == null || dx1Var.getTag() == null))) {
                            M = pm.M(50.0f);
                            layoutParams.rightMargin = M;
                        } else {
                            M = pm.M(98.0f);
                            layoutParams.rightMargin = M;
                        }
                    } else {
                        M = pm.M(146.0f);
                        layoutParams.rightMargin = M;
                    }
                    if (this.p5) {
                        layoutParams.rightMargin = pm.M(48.0f) + M;
                    }
                } else {
                    dx1 dx1Var3 = this.B2;
                    if (dx1Var3 == null || dx1Var3.getTag() == null) {
                        layoutParams.rightMargin = pm.M(2.0f);
                    } else {
                        layoutParams.rightMargin = pm.M(50.0f);
                    }
                }
                if (l0() && this.x3) {
                    ux1 ux1Var = this.I0;
                    View view = ux1Var == null ? null : (View) ux1Var.getParent();
                    if (view == null || view.getWidth() == 0 || (aVar = this.d1) == null || aVar.getWidth() == 0) {
                        M2 = pm.M(28.0f);
                    } else {
                        rw1 rw1Var = this.s2;
                        if (rw1Var != null && rw1Var.getWidth() > 0 && view.getParent() == rw1Var.getParent() && aVar.getParent() == rw1Var) {
                            M2 = Math.max(pm.M(2.0f), Math.round((view.getWidth() + view.getLeft()) - ((((aVar.getWidth() / 2.0f) + (aVar.getLeft() + rw1Var.getLeft())) - pm.O(41.0f)) - pm.M(8.0f))));
                        } else if (view.isAttachedToWindow() && aVar.isAttachedToWindow()) {
                            view.getLocationInWindow(new int[2]);
                            aVar.getLocationInWindow(new int[2]);
                            M2 = Math.max(pm.M(2.0f), Math.round((view.getWidth() + r2[0]) - ((((aVar.getWidth() / 2.0f) + (r3[0] - aVar.getTranslationX())) - pm.O(41.0f)) - pm.M(8.0f))));
                        } else {
                            M2 = pm.M(28.0f);
                        }
                    }
                    layoutParams.rightMargin = M2;
                }
                if (X0()) {
                    layoutParams.rightMargin = pm.M(14.0f) - pm.M(44.0f);
                } else {
                    layoutParams.rightMargin = Math.max(layoutParams.rightMargin, Math.max(0, cx1Var.l() - pm.M(44.0f)));
                    cx1 cx1Var2 = this.x2;
                    if (cx1Var2 != null && cx1Var2.getVisibility() == 0) {
                        layoutParams.rightMargin = Math.max(layoutParams.rightMargin, Math.max(0, this.x2.l() - pm.M(44.0f)));
                    }
                }
                if (i2 != layoutParams.rightMargin) {
                    this.I0.setLayoutParams(layoutParams);
                }
                rw1 rw1Var2 = this.i1;
                if (rw1Var2 != null) {
                    FrameLayout.LayoutParams layoutParams2 = (FrameLayout.LayoutParams) rw1Var2.getLayoutParams();
                    layoutParams2.rightMargin = this.R2 == null ? c50.d(44.0f, cx1Var.l(), 0) : 0;
                    this.i1.setLayoutParams(layoutParams2);
                }
            }
        }
    }

    public final void I() {
        vw1 vw1Var;
        wu1 wu1Var;
        if (this.P != null || (vw1Var = this.C2) == null || vw1Var.getRight() == 0 || (wu1Var = this.H3) == null || !gl0.e(wu1Var.z8)) {
            return;
        }
        if (gg7.w1(this.U).d4.getBoolean(Calendar.getInstance().get(1) + "bdayhint_" + wu1Var.a(), true)) {
            gg7.w1(this.U).d4.edit().putBoolean(Calendar.getInstance().get(1) + "bdayhint_" + wu1Var.a(), false).apply();
            wj5 wj5Var = new wj5(getContext(), 3);
            this.P = wj5Var;
            wj5Var.s(13.0f);
            setHintGlass(this.P);
            this.P.r(true);
            O1();
            this.P.setPadding(pm.M(12.0f), 0, pm.M(12.0f), 0);
            this.P.q(1.0f, -((getWidth() - pm.M(12.0f)) - ((this.C2.getMeasuredWidth() / 2.0f) + (this.C2.getX() + (this.h2.getX() + this.q2.getX())))));
            addView(this.P, g2i.d(-1, 200.0f, 48, 0.0f, -192.0f, 0.0f, 0.0f));
            wj5 wj5Var2 = this.P;
            wj5Var2.u0 = new jv1(this, (byte) 0);
            wj5Var2.d = 8000L;
            wj5Var2.y();
        }
    }

    public final ma2 I0() {
        for (ViewParent parent = getParent(); parent != null; parent = parent.getParent()) {
            if (parent instanceof ma2) {
                return (ma2) parent;
            }
        }
        return null;
    }

    public final void I1() {
        if (this.G7 && this.H7) {
            m3();
            this.x8 = SystemClock.uptimeMillis();
        }
        i3(true);
        ma9 ma9Var = this.l1;
        if (ma9Var != null) {
            ma9Var.setPlaying(false);
        }
        if (this.W3 != null) {
            this.R3.c1(2, 0, this.S ? Integer.MAX_VALUE : 0, this.G8, 0L, true);
            this.G8 = 0L;
            this.N0.setEffect(0L);
        } else {
            z77 z77Var = MediaController.x().y0;
            if (z77Var != null && z77Var == this.V3) {
                MediaController.x().l(true, true, false, false);
            }
        }
        if (this.U3 != null) {
            if (n21.a) {
                dd8.q(this.U3, new StringBuilder("delete file "));
            }
            new File(this.U3).delete();
        }
        MediaController.x().i(true);
        cw6 e0 = cw6.e0(this.U);
        long j = this.I3;
        wu1 wu1Var = this.H3;
        e0.F1(j, (wu1Var == null || !wu1Var.B4) ? 0L : wu1Var.b(), null);
        MediaController.x().A0(0, 0, false, false);
        this.a2 = 0L;
        T0(false);
        R(true);
    }

    /* JADX WARN: Code restructure failed: missing block: B:29:0x00a5, code lost:
    
        if (gg7.w1(r14.U).d4.getBoolean("show_gift_for_" + r14.H3.a(), true) == false) goto L33;
     */
    /* JADX WARN: Code restructure failed: missing block: B:57:0x00db, code lost:
    
        if (gg7.w1(r14.U).d4.getBoolean(java.util.Calendar.getInstance().get(1) + "show_gift_for_" + r14.H3.a(), true) == false) goto L37;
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
    public final void I2(boolean z) {
        boolean z2;
        wue wueVar;
        wj5 wj5Var;
        t8d t8dVar = getParentFragment() == null ? null : getParentFragment().z8;
        t8d c2 = gg7.w1(this.U).c2(zhf.h(this.U).e());
        s8d h = getParentFragment() == null ? null : getParentFragment().h();
        byte b = 1;
        if (!gg7.w1(this.U).S3() && getParentFragment() != null && h != null) {
            boolean z3 = n21.a;
            if ((!iif.D(h) || (c2 != null && c2.display_gifts_button)) && !iif.v(h) && !gg7.O2(h) && t8dVar != null) {
                if (!h.premium && gg7.w1(this.U).r4.U0.f && gg7.w1(this.U).r4.T0.f) {
                }
                if (gl0.d(t8dVar.birthday)) {
                }
                if (!t8dVar.display_gifts_button) {
                    if (c2 != null) {
                    }
                }
                ivb ivbVar = t8dVar.disallowed_stargifts;
                if (ivbVar != null) {
                    if (ivbVar.disallow_premium_gifts) {
                        if (ivbVar.disallow_limited_stargifts) {
                            if (ivbVar.disallow_unlimited_stargifts) {
                            }
                        }
                    }
                }
                wu1 wu1Var = this.H3;
                if (wu1Var != null && wu1Var.k4 == 0) {
                    z2 = true;
                    if (!z2 && (wj5Var = this.P) != null) {
                        wj5Var.f(true);
                    }
                    if (z2 && this.C2 == null) {
                        return;
                    }
                    wueVar = this.N4;
                    if (this.C2 == null && this.H3 != null) {
                        vw1 vw1Var = new vw1(this, getContext(), b);
                        this.C2 = vw1Var;
                        vw1Var.setImageResource(R.drawable.msg_input_gift);
                        bwe.s(this.C2, ave.Fl, wueVar, PorterDuff.Mode.MULTIPLY);
                        this.C2.setVisibility(8);
                        this.C2.setContentDescription(rf6.M0(2131749369, null));
                        this.C2.setScaleType(ImageView.ScaleType.CENTER);
                        vw1 vw1Var2 = this.C2;
                        int i = ave.c6;
                        bwe.R(vw1Var2, ave.d0(M0(i), 1, -1), null, bwe.M(i), wueVar);
                        this.h2.addView(this.C2, 0, g2i.e(44, 44, 21));
                        this.C2.setOnClickListener(new rv1(this, (byte) 20));
                    }
                    pm.X3(this.C2, z2, 1.0f, true, 1.0f, z, new nv1(this, (byte) 13));
                    if (z2) {
                        return;
                    }
                    I();
                    return;
                }
            }
        }
        z2 = false;
        if (!z2) {
            wj5Var.f(true);
        }
        if (z2) {
        }
        wueVar = this.N4;
        if (this.C2 == null) {
            vw1 vw1Var3 = new vw1(this, getContext(), b);
            this.C2 = vw1Var3;
            vw1Var3.setImageResource(R.drawable.msg_input_gift);
            bwe.s(this.C2, ave.Fl, wueVar, PorterDuff.Mode.MULTIPLY);
            this.C2.setVisibility(8);
            this.C2.setContentDescription(rf6.M0(2131749369, null));
            this.C2.setScaleType(ImageView.ScaleType.CENTER);
            vw1 vw1Var22 = this.C2;
            int i2 = ave.c6;
            bwe.R(vw1Var22, ave.d0(M0(i2), 1, -1), null, bwe.M(i2), wueVar);
            this.h2.addView(this.C2, 0, g2i.e(44, 44, 21));
            this.C2.setOnClickListener(new rv1(this, (byte) 20));
        }
        pm.X3(this.C2, z2, 1.0f, true, 1.0f, z, new nv1(this, (byte) 13));
        if (z2) {
        }
    }

    public final void J() {
        ux1 ux1Var = this.I0;
        boolean z = ((ux1Var != null && !TextUtils.isEmpty(ux1Var.getText())) || this.r3 || this.c4 || a1()) ? false : true;
        if (z) {
            Y();
        }
        sq0 sq0Var = this.p0;
        if (sq0Var != null) {
            boolean z2 = sq0Var.f;
            if (z2 != z) {
                sq0Var.f = z;
                sq0Var.requestLayout();
                sq0Var.invalidate();
            }
            if (z2 != this.p0.f) {
                tw1 tw1Var = this.U0;
                Float valueOf = Float.valueOf(tw1Var.getX());
                HashMap hashMap = this.F0;
                hashMap.put(tw1Var, valueOf);
                ux1 ux1Var2 = this.I0;
                if (ux1Var2 != null) {
                    hashMap.put(ux1Var2, Float.valueOf(ux1Var2.getX()));
                }
            }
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

    public final void J1(trc trcVar) {
        wu1 wu1Var = this.H3;
        if (wu1Var != null) {
            cw6.e0(this.U).W1(wu1Var.a(), wu1Var.U5(wu1Var.K5), "", null, null, null, null, 0L, false, false, trcVar);
        }
        setRichDraftPreview(trcVar);
    }

    public final void J2() {
        ux1 ux1Var = this.I0;
        if (ux1Var != null) {
            ux1Var.setTranslationX(this.L + this.K);
        }
    }

    public final void K() {
        wu1 wu1Var = this.H3;
        if (wu1Var == null) {
            return;
        }
        K2(wu1Var.e, wu1Var.z8);
    }

    public final boolean K0(int[] iArr) {
        int[] iArr2 = this.v7;
        a aVar = this.d1;
        if (aVar != null && aVar.getWidth() > 0 && (aVar.getParent() instanceof View)) {
            ((View) aVar.getParent()).getLocationInWindow(iArr2);
            iArr[0] = ((aVar.getWidth() / 2) + (aVar.getLeft() + iArr2[0])) - pm.M(12.0f);
            iArr[1] = ((aVar.getHeight() / 2) + (aVar.getTop() + iArr2[1])) - pm.M(97.0f);
            return true;
        }
        RecordCircle recordCircle = this.F2;
        if (recordCircle == null || recordCircle.getMeasuredWidth() == 0) {
            return false;
        }
        this.F2.getLocationInWindow(iArr2);
        iArr[0] = ((this.F2.getMeasuredWidth() + iArr2[0]) - pm.N(26.0f)) - pm.M(12.0f);
        iArr[1] = (pm.M(170.0f) + iArr2[1]) - pm.M(97.0f);
        return true;
    }

    public final void K1(SpannableStringBuilder spannableStringBuilder, boolean z, int i, int i2) {
        if (this.I0 == null) {
            return;
        }
        SpannableStringBuilder spannableStringBuilder2 = new SpannableStringBuilder(spannableStringBuilder);
        wx3.m(spannableStringBuilder2, this.I0.getPaint().getFontMetricsInt(), false, null, 0);
        pn[] pnVarArr = (pn[]) spannableStringBuilder2.getSpans(0, spannableStringBuilder2.length(), pn.class);
        if (pnVarArr != null) {
            for (pn pnVar : pnVarArr) {
                pnVar.applyFontMetrics(this.I0.getPaint().getFontMetricsInt(), en.f());
            }
        }
        q69.c(spannableStringBuilder2);
        V();
        setFieldText(spannableStringBuilder2);
        M1(z, i, i2, 0L, true);
    }

    public final void K2(iqb iqbVar, t8d t8dVar) {
        ny1 ny1Var;
        this.E0 = false;
        boolean z = true;
        this.b = true;
        this.D0 = true;
        this.B0 = true;
        this.C0 = true;
        if (iqbVar != null) {
            this.e1 = (gd2.v(iqbVar) || (gd2.s(iqbVar) && this.W2)) ? false : true;
            this.b = gd2.t(iqbVar);
            boolean q = gd2.q(iqbVar);
            this.D0 = q;
            boolean z2 = (this.b || q) ? false : true;
            this.E0 = z2;
            this.n = z2 ? 0.5f : 1.0f;
            F2();
            if (!this.E0 && (ny1Var = this.Y0) != null) {
                ny1Var.I(-this.I3, !this.D0, !this.b);
            }
            this.B0 = gd2.s(iqbVar);
            this.C0 = gd2.v(iqbVar);
        } else if (t8dVar != null) {
            this.e1 = t8dVar.voice_messages_forbidden;
            this.O = t8dVar;
        }
        if (iqbVar != null || t8dVar != null) {
            this.q1 = this.e1;
            this.n1 = iqbVar != null ? !gd2.v(iqbVar) : t8dVar.voice_messages_forbidden;
            this.r1 = iqbVar != null && gd2.s(iqbVar) && this.W2;
        }
        boolean z3 = this.n1 && this.D0 && !this.o9 && wth.a(getContext());
        this.o1 = z3;
        this.e1 = this.q1 && !z3;
        n0();
        if (this.n1 && !this.p1) {
            this.p1 = true;
            DictationAsr.p(this.t1);
            if (!np3.h()) {
                np3.k();
            }
        }
        float f = this.e1 ? 0.5f : 1.0f;
        a aVar = this.d1;
        aVar.setAlpha(f);
        aVar.invalidate();
        PorterDuffColorFilter porterDuffColorFilter = new PorterDuffColorFilter(this.e1 ? M0(ave.Fl) : -1, PorterDuff.Mode.SRC_IN);
        ax1 ax1Var = this.f1;
        ax1Var.setColorFilter(porterDuffColorFilter);
        ax1Var.invalidate();
        G2(false);
        boolean z4 = this.g1;
        if (!this.B0 && z4) {
            z4 = false;
        }
        if (this.o1 && this.r1) {
            z4 = gg7.g1().getBoolean("currentModeVideo", false);
        }
        if (this.C0 || z4 || this.o1) {
            z = z4;
        } else if (!this.W2) {
            z = false;
        }
        if (this.o1 && !this.r1) {
            z = false;
        }
        e2(z, false);
        az1 az1Var = this.d2;
        if (az1Var != null) {
            az1Var.e(l0());
        }
        ax1Var.invalidate();
    }

    public final void L() {
        wue wueVar;
        BlendMode blendMode;
        int i = Build.VERSION.SDK_INT;
        ArrayList arrayList = this.K8;
        ImageView imageView = this.A2;
        vw1 vw1Var = this.j2;
        tw1 tw1Var = this.U0;
        boolean z = false;
        if (i < 29 || ((wueVar = this.N4) == null ? !ave.I.o() : !wueVar.a())) {
            if (this.J8) {
                this.J8 = false;
                a2(tw1Var, false, null);
                a2(vw1Var, false, null);
                a2(this.p2, false, null);
                a2(imageView, false, null);
                int size = arrayList.size();
                int i2 = 0;
                while (i2 < size) {
                    Object obj = arrayList.get(i2);
                    i2++;
                    a2((View) obj, false, null);
                }
                a2(this.I0, false, null);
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
        this.H8.setAlpha(ws7.I2);
        this.H8.setColorFilter(new PorterDuffColorFilter(en2.f(0.2f, -1, M0(ave.Je) | (-16777216)), PorterDuff.Mode.SRC_IN));
        this.I8.setAlpha(ws7.T1);
        this.J8 = true;
        a2(tw1Var, true, this.H8);
        a2(vw1Var, true, this.H8);
        boolean h1 = ave.h1(wueVar);
        a2(this.p2, h1, this.H8);
        a2(imageView, h1, this.H8);
        int size2 = arrayList.size();
        int i4 = 0;
        while (i4 < size2) {
            Object obj2 = arrayList.get(i4);
            i4++;
            a2((View) obj2, h1, this.H8);
        }
        ux1 ux1Var = this.I0;
        if (ux1Var != null && ux1Var.length() == 0) {
            z = true;
        }
        a2(ux1Var, z, this.I8);
    }

    public final boolean L0(float[] fArr) {
        cx1 cx1Var = this.N0;
        if (cx1Var != null && cx1Var.s0) {
            int[] iArr = new int[2];
            cx1Var.getLocationInWindow(iArr);
            iArr[0] = iArr[0] - Math.round(cx1Var.getTranslationX());
            iArr[1] = iArr[1] - Math.round(cx1Var.getTranslationY());
            View rootView = cx1Var.getRootView();
            if (rootView == null || rootView.getWidth() <= 0 || ((iArr[0] + cx1Var.n0) - cx1Var.p0 <= rootView.getWidth() && iArr[0] + cx1Var.n0 + cx1Var.p0 >= 0.0f)) {
                fArr[0] = iArr[0] + cx1Var.n0;
                fArr[1] = iArr[1] + cx1Var.o0;
                fArr[2] = cx1Var.p0;
                fArr[3] = r4 + cx1Var.q0;
                fArr[4] = r0 + cx1Var.r0;
                return true;
            }
        }
        return false;
    }

    /* JADX WARN: Code restructure failed: missing block: B:35:0x006e, code lost:
    
        if (r7 == false) goto L37;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public boolean L1() {
        pd b;
        xo3 xo3Var = this.m1;
        byte b2 = 0;
        if (xo3Var != null && xo3Var.r == 4) {
            return false;
        }
        boolean z = this.E6;
        wu1 wu1Var = this.H3;
        if (!z) {
            if (this.D6) {
                return true;
            }
            if (this.I0 != null && this.R2 == null && !this.v2 && !e() && ((wu1Var == null || !wu1Var.B()) && (b = qd.b(this.U, n())) != null)) {
                Editable text = this.I0.getText();
                String obj = text == null ? "" : text.toString();
                if (!TextUtils.isEmpty(obj.trim()) && !obj.trim().startsWith("/")) {
                    String str = this.R6;
                    if (str != null) {
                        boolean equals = str.equals(obj);
                        this.R6 = null;
                    }
                    y2();
                    this.D6 = true;
                    od odVar = this.A6;
                    if (odVar != null) {
                        if (!odVar.d) {
                            odVar.d = true;
                            odVar.d();
                        }
                        this.A6.e(true);
                    }
                    SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder(text);
                    int i = this.U;
                    ye2 ye2Var = new ye2((Object) this, (Object) obj, (byte) 9);
                    TLRPC.TL_textWithEntities tL_textWithEntities = new TLRPC.TL_textWithEntities();
                    CharSequence[] charSequenceArr = {spannableStringBuilder};
                    tL_textWithEntities.entities = cw6.e0(i).Z(charSequenceArr, true, true);
                    CharSequence charSequence = charSequenceArr[0];
                    tL_textWithEntities.text = charSequence != null ? charSequence.toString() : "";
                    t7e t7eVar = new t7e();
                    t7eVar.text = tL_textWithEntities;
                    t7eVar.proofread = b.a;
                    t7eVar.emojify = b.b;
                    t7eVar.translate_to_lang = b.c;
                    lzb lzbVar = b.d;
                    if (!(lzbVar instanceof ozb)) {
                        lzbVar = qd.d(lzbVar);
                    }
                    t7eVar.tone = lzbVar;
                    this.C6 = ConnectionsManager.getInstance(i).sendRequestTyped(t7eVar, new mc(b2), new d(ye2Var, (byte) 8));
                    return true;
                }
            }
        }
        boolean z2 = this.v2;
        wue wueVar = this.N4;
        if (z2 && !zhf.h(this.U).p()) {
            zk9.y0(wueVar, getContext(), new fw1(this, (byte) 18), new fw1(this, (byte) 19));
            return true;
        }
        if (!e()) {
            return M1(true, 0, 0, 0L, true);
        }
        sk.I(this.G3, wu1Var.a(), new gx1(this, (byte) 3), wueVar);
        return true;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v102, types: [android.view.View, c6] */
    /* JADX WARN: Type inference failed for: r0v103, types: [android.view.View, org.telegram.ui.Components.ChatActivityEnterView$RecordCircle] */
    /* JADX WARN: Type inference failed for: r0v104, types: [android.view.View, org.telegram.ui.Components.l] */
    /* JADX WARN: Type inference failed for: r0v116, types: [org.telegram.ui.Components.ChatActivityEnterView$RecordCircle] */
    /* JADX WARN: Type inference failed for: r0v144, types: [pc1] */
    /* JADX WARN: Type inference failed for: r0v22, types: [wz1] */
    /* JADX WARN: Type inference failed for: r0v96, types: [ny1, w34] */
    /* JADX WARN: Type inference failed for: r0v99, types: [vy1] */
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
    /* JADX WARN: Type inference failed for: r15v62 */
    /* JADX WARN: Type inference failed for: r15v63 */
    /* JADX WARN: Type inference failed for: r15v64 */
    /* JADX WARN: Type inference failed for: r15v65 */
    /* JADX WARN: Type inference failed for: r3v28, types: [wz1] */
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
    public void L2(int i, boolean z) {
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
        ez1 ez1Var;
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
        hz1 hz1Var = hz1.a;
        hz1 hz1Var2 = hz1.b;
        Float valueOf = Float.valueOf(0.0f);
        if (i == 0 || i == 3) {
            j3();
        }
        if (i == 1 || i == 2 || i == 4 || i == 5) {
            i2 = 2;
            i3 = 4;
            i4 = 1;
            r14 = 0;
            i3(z);
        } else if (i == 0 && this.G7 && this.H7) {
            V2(false);
            i3 = 4;
            i4 = 1;
            i2 = 2;
            r14 = 0;
            b3(0.0f, 0L, 160L);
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
                    b3(0.0f, 640L, 120L);
                    r14 = z7;
                    i4 = z6;
                }
            }
        }
        this.K1 = SystemClock.uptimeMillis() + 1500;
        u3(i);
        Runnable runnable = this.j0;
        if (runnable != null) {
            pm.r(runnable);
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
                cw6 e0 = cw6.e0(this.U);
                long j2 = this.I3;
                wu1 wu1Var = this.H3;
                e0.i2(j2, (wu1Var == null || !wu1Var.B4) ? 0L : wu1Var.b(), this.S);
                this.a2 = 0L;
            }
            e0();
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
                qe4.f(e);
            }
            pm.h2(this.G3);
            ?? r02 = this.R3;
            if (r02 != 0) {
                r02.m0(r14);
            }
            AnimatorSet animatorSet = this.l3;
            if (animatorSet != null) {
                animatorSet.cancel();
            }
            AnimatorSet animatorSet2 = this.m3;
            if (animatorSet2 != null) {
                animatorSet2.cancel();
            }
            h0();
            ?? r03 = this.h1;
            if (r03 != 0) {
                r03.setVisibility(r14);
            }
            g0();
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
            az1 az1Var = this.d2;
            if (az1Var != null) {
                az1Var.d();
                this.d2.i();
                this.d2.setScaleX(0.0f);
                this.d2.setScaleY(0.0f);
                this.d2.e = i4;
            }
            this.l3 = new AnimatorSet();
            this.c1.setVisibility(l0() ? i3 : r14);
            SlideTextView slideTextView = this.c2;
            if (slideTextView != null) {
                slideTextView.setVisibility(l0() ? i3 : r14);
            }
            az1 az1Var2 = this.d2;
            if (az1Var2 != null) {
                az1Var2.e(l0());
            }
            this.c1.setTranslationX(pm.M(20.0f));
            this.c1.setAlpha(0.0f);
            byte b = this.u7;
            SlideTextView slideTextView2 = this.c2;
            if (b != 3) {
                slideTextView2.setTranslationX(pm.M(20.0f));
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
            e1();
            AnimatorSet animatorSet3 = new AnimatorSet();
            tw1 tw1Var = this.U0;
            qw1 qw1Var = this.Q4;
            float[] fArr = new float[i4];
            fArr[r14] = 0.0f;
            ObjectAnimator ofFloat = ObjectAnimator.ofFloat(tw1Var, qw1Var, fArr);
            tw1 tw1Var2 = this.U0;
            qw1 qw1Var2 = this.S4;
            float[] fArr2 = new float[i4];
            fArr2[r14] = 0.0f;
            ObjectAnimator ofFloat2 = ObjectAnimator.ofFloat(tw1Var2, qw1Var2, fArr2);
            az1 az1Var3 = this.d2;
            float[] fArr3 = new float[i4];
            fArr3[r14] = 1.0f;
            ObjectAnimator ofFloat3 = ObjectAnimator.ofFloat(az1Var3, (Property<az1, Float>) property4, fArr3);
            az1 az1Var4 = this.d2;
            float[] fArr4 = new float[i4];
            fArr4[r14] = 1.0f;
            ObjectAnimator ofFloat4 = ObjectAnimator.ofFloat(az1Var4, (Property<az1, Float>) property3, fArr4);
            ez1 ez1Var2 = this.c1;
            boolean z10 = r14;
            float[] fArr5 = new float[i4];
            fArr5[z10 ? 1 : 0] = 0.0f;
            ObjectAnimator ofFloat5 = ObjectAnimator.ofFloat(ez1Var2, (Property<ez1, Float>) property, fArr5);
            ez1 ez1Var3 = this.c1;
            float[] fArr6 = new float[i4];
            fArr6[z10 ? 1 : 0] = 1.0f;
            ObjectAnimator ofFloat6 = ObjectAnimator.ofFloat(ez1Var3, (Property<ez1, Float>) property2, fArr6);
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
            sq0 sq0Var = this.p0;
            if (sq0Var != null) {
                float[] fArr11 = new float[i4];
                fArr11[z10 ? 1 : 0] = f4;
                ObjectAnimator ofFloat11 = ObjectAnimator.ofFloat(sq0Var, (Property<sq0, Float>) property4, fArr11);
                sq0 sq0Var2 = this.p0;
                float[] fArr12 = new float[i4];
                fArr12[z10 ? 1 : 0] = f4;
                ObjectAnimator ofFloat12 = ObjectAnimator.ofFloat(sq0Var2, (Property<sq0, Float>) property3, fArr12);
                sq0 sq0Var3 = this.p0;
                float[] fArr13 = new float[i4];
                fArr13[z10 ? 1 : 0] = f4;
                ObjectAnimator ofFloat13 = ObjectAnimator.ofFloat(sq0Var3, (Property<sq0, Float>) property2, fArr13);
                Animator[] animatorArr6 = new Animator[3];
                animatorArr6[z10 ? 1 : 0] = ofFloat11;
                animatorArr6[i4] = ofFloat12;
                animatorArr6[i2] = ofFloat13;
                animatorSet3.playTogether(animatorArr6);
            }
            AnimatorSet animatorSet4 = new AnimatorSet();
            ux1 ux1Var = this.I0;
            float[] fArr14 = new float[i4];
            fArr14[z10 ? 1 : 0] = l0() ? 1.0f : 0.0f;
            ObjectAnimator ofFloat14 = ObjectAnimator.ofFloat(ux1Var, (Property<ux1, Float>) property2, fArr14);
            rw1 rw1Var = this.i1;
            float[] fArr15 = new float[i4];
            fArr15[z10 ? 1 : 0] = 1.0f;
            ObjectAnimator ofFloat15 = ObjectAnimator.ofFloat(rw1Var, (Property<rw1, Float>) property2, fArr15);
            Animator[] animatorArr7 = new Animator[i2];
            animatorArr7[z10 ? 1 : 0] = ofFloat14;
            animatorArr7[i4] = ofFloat15;
            animatorSet4.playTogether(animatorArr7);
            if (!l0()) {
                ux1 ux1Var2 = this.I0;
                qw1 qw1Var3 = this.U4;
                float[] fArr16 = new float[i4];
                fArr16[z10 ? 1 : 0] = pm.M(20.0f);
                ObjectAnimator ofFloat16 = ObjectAnimator.ofFloat(ux1Var2, qw1Var3, fArr16);
                Animator[] animatorArr8 = new Animator[i4];
                animatorArr8[z10 ? 1 : 0] = ofFloat16;
                animatorSet4.playTogether(animatorArr8);
            }
            if (r5 != false) {
                ma9 ma9Var = this.l1;
                float[] fArr17 = new float[i4];
                fArr17[z10 ? 1 : 0] = 0.0f;
                ObjectAnimator ofFloat17 = ObjectAnimator.ofFloat(ma9Var, (Property<ma9, Float>) property2, fArr17);
                Animator[] animatorArr9 = new Animator[i4];
                animatorArr9[z10 ? 1 : 0] = ofFloat17;
                animatorSet4.playTogether(animatorArr9);
                d79 d79Var = this.k1;
                float[] fArr18 = new float[i4];
                fArr18[z10 ? 1 : 0] = 0.0f;
                ObjectAnimator ofFloat18 = ObjectAnimator.ofFloat(d79Var, (Property<d79, Float>) property2, fArr18);
                Animator[] animatorArr10 = new Animator[i4];
                animatorArr10[z10 ? 1 : 0] = ofFloat18;
                animatorSet4.playTogether(animatorArr10);
                d79 d79Var2 = this.k1;
                float[] fArr19 = new float[i4];
                fArr19[z10 ? 1 : 0] = 0.0f;
                ObjectAnimator ofFloat19 = ObjectAnimator.ofFloat(d79Var2, (Property<d79, Float>) property3, fArr19);
                Animator[] animatorArr11 = new Animator[i4];
                animatorArr11[z10 ? 1 : 0] = ofFloat19;
                animatorSet4.playTogether(animatorArr11);
                d79 d79Var3 = this.k1;
                float[] fArr20 = new float[i4];
                fArr20[z10 ? 1 : 0] = 0.0f;
                ObjectAnimator ofFloat20 = ObjectAnimator.ofFloat(d79Var3, (Property<d79, Float>) property4, fArr20);
                Animator[] animatorArr12 = new Animator[i4];
                animatorArr12[z10 ? 1 : 0] = ofFloat20;
                animatorSet4.playTogether(animatorArr12);
                boolean q3 = q3();
                fx1 fx1Var = this.j1;
                if (q3) {
                    fx1Var.animate().cancel();
                    this.j1.animate().alpha(0.0f).setStartDelay(0L).setDuration(90L).setInterpolator(t43.g).start();
                } else {
                    float[] fArr21 = new float[i4];
                    fArr21[z10 ? 1 : 0] = 0.0f;
                    ObjectAnimator ofFloat21 = ObjectAnimator.ofFloat(fx1Var, (Property<fx1, Float>) property2, fArr21);
                    Animator[] animatorArr13 = new Animator[i4];
                    animatorArr13[z10 ? 1 : 0] = ofFloat21;
                    animatorSet4.playTogether(animatorArr13);
                }
            }
            if (this.B2 != null) {
                ValueAnimator p = p(pm.M(30.0f));
                dx1 dx1Var = this.B2;
                float[] fArr22 = new float[i4];
                fArr22[z10 ? 1 : 0] = 0.0f;
                ObjectAnimator ofFloat22 = ObjectAnimator.ofFloat(dx1Var, (Property<dx1, Float>) property2, fArr22);
                Animator[] animatorArr14 = new Animator[2];
                animatorArr14[z10 ? 1 : 0] = p;
                animatorArr14[i4] = ofFloat22;
                animatorSet4.playTogether(animatorArr14);
            }
            nve nveVar = this.h2;
            if (nveVar != null) {
                qw1 qw1Var4 = this.T4;
                float[] fArr23 = new float[i4];
                fArr23[z10 ? 1 : 0] = pm.M(30.0f);
                ObjectAnimator ofFloat23 = ObjectAnimator.ofFloat(nveVar, qw1Var4, fArr23);
                nve nveVar2 = this.h2;
                qw1 qw1Var5 = this.R4;
                float[] fArr24 = new float[i4];
                fArr24[z10 ? 1 : 0] = 0.0f;
                ObjectAnimator ofFloat24 = ObjectAnimator.ofFloat(nveVar2, qw1Var5, fArr24);
                Animator[] animatorArr15 = new Animator[2];
                animatorArr15[z10 ? 1 : 0] = ofFloat23;
                animatorArr15[i4] = ofFloat24;
                animatorSet4.playTogether(animatorArr15);
                ViewPropertyAnimator viewPropertyAnimator = this.i2;
                if (viewPropertyAnimator != null) {
                    viewPropertyAnimator.cancel();
                    this.i2 = null;
                }
                vw1 vw1Var = this.j2;
                this.n2 = 0.0f;
                float[] fArr25 = new float[i4];
                fArr25[z10 ? 1 : 0] = 0.0f;
                ObjectAnimator ofFloat25 = ObjectAnimator.ofFloat(vw1Var, (Property<vw1, Float>) property2, fArr25);
                vw1 vw1Var2 = this.j2;
                float[] fArr26 = new float[i4];
                fArr26[z10 ? 1 : 0] = 0.5f;
                ObjectAnimator ofFloat26 = ObjectAnimator.ofFloat(vw1Var2, (Property<vw1, Float>) property3, fArr26);
                vw1 vw1Var3 = this.j2;
                float[] fArr27 = new float[i4];
                fArr27[z10 ? 1 : 0] = 0.5f;
                ObjectAnimator ofFloat27 = ObjectAnimator.ofFloat(vw1Var3, (Property<vw1, Float>) property4, fArr27);
                Animator[] animatorArr16 = new Animator[3];
                animatorArr16[z10 ? 1 : 0] = ofFloat25;
                animatorArr16[i4] = ofFloat26;
                animatorArr16[2] = ofFloat27;
                animatorSet4.playTogether(animatorArr16);
            }
            wz1 wz1Var = this.e9;
            if (wz1Var != null) {
                wz1Var.e(z10 ? 1 : 0, z10, i4);
            }
            if (r5 != false && q3()) {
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
                    qe4.f(e2);
                }
            }
            pm.P3(this.G3);
            this.e4 = false;
            if (!this.o3) {
                this.u7 = i;
                return;
            }
            this.V.b().T4(this.I3, getThreadMessageId());
            this.o3 = false;
            ny1 ny1Var = this.Y0;
            if (ny1Var != null) {
                ny1Var.setEnabled(i4);
            }
            AnimatorSet animatorSet7 = this.l3;
            if (animatorSet7 != null) {
                z2 = animatorSet7.isRunning();
                ax1 ax1Var = this.f1;
                if (ax1Var != null) {
                    ax1Var.setScaleX(1.0f);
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
            ux1 ux1Var3 = this.I0;
            if (ux1Var3 != null) {
                ux1Var3.setVisibility(0);
            }
            this.l3 = new AnimatorSet();
            if (z2 || i == i3) {
                float f5 = 0.5f;
                ax1 ax1Var2 = this.f1;
                if (ax1Var2 != null) {
                    ax1Var2.setVisibility(0);
                }
                AnimatorSet animatorSet9 = this.l3;
                ObjectAnimator ofFloat28 = ObjectAnimator.ofFloat(this.U0, this.Q4, 1.0f);
                tw1 tw1Var3 = this.U0;
                qw1 qw1Var6 = this.S4;
                if (!this.E0) {
                    f5 = 1.0f;
                }
                animatorSet9.playTogether(ofFloat28, ObjectAnimator.ofFloat(tw1Var3, qw1Var6, f5), ObjectAnimator.ofFloat(this.d2, (Property<az1, Float>) property4, 0.0f), ObjectAnimator.ofFloat(this.d2, (Property<az1, Float>) property3, 0.0f), ObjectAnimator.ofFloat(this.F2, this.m4, 0.0f), ObjectAnimator.ofFloat(this.F2, this.n4, 0.0f), ObjectAnimator.ofFloat(this.d1, (Property<a, Float>) property2, 1.0f), ObjectAnimator.ofFloat(this.c1, (Property<ez1, Float>) property2, 0.0f), ObjectAnimator.ofFloat(this.d1, (Property<a, Float>) property2, 1.0f), ObjectAnimator.ofFloat(this.I0, (Property<ux1, Float>) property2, 1.0f), ObjectAnimator.ofFloat(this.I0, this.U4, 0.0f), ObjectAnimator.ofFloat(this, "slideToCancelProgress", 1.0f));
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
                sq0 sq0Var4 = this.p0;
                if (sq0Var4 != null) {
                    AnimatorSet animatorSet10 = this.l3;
                    float[] fArr30 = new float[i5];
                    f = 1.0f;
                    fArr30[c] = 1.0f;
                    ObjectAnimator ofFloat29 = ObjectAnimator.ofFloat(sq0Var4, (Property<sq0, Float>) property4, fArr30);
                    sq0 sq0Var5 = this.p0;
                    float[] fArr31 = new float[i5];
                    fArr31[c] = 1.0f;
                    ObjectAnimator ofFloat30 = ObjectAnimator.ofFloat(sq0Var5, (Property<sq0, Float>) property3, fArr31);
                    sq0 sq0Var6 = this.p0;
                    float[] fArr32 = new float[i5];
                    fArr32[c] = 1.0f;
                    ObjectAnimator ofFloat31 = ObjectAnimator.ofFloat(sq0Var6, (Property<sq0, Float>) property2, fArr32);
                    Animator[] animatorArr19 = new Animator[3];
                    animatorArr19[c] = ofFloat29;
                    animatorArr19[i5] = ofFloat30;
                    animatorArr19[2] = ofFloat31;
                    animatorSet10.playTogether(animatorArr19);
                } else {
                    f = 1.0f;
                }
                ax1 ax1Var3 = this.f1;
                if (ax1Var3 != null) {
                    ax1Var3.setScaleX(f);
                    this.f1.setScaleY(f);
                    i6 = 1;
                    this.l3.playTogether(ObjectAnimator.ofFloat(this.d1, (Property<a, Float>) property2, f));
                    this.f1.j(this.g1 ? hz1Var2 : hz1Var, true);
                } else {
                    i6 = 1;
                }
                if (this.B2 != null) {
                    AnimatorSet animatorSet11 = this.l3;
                    ValueAnimator p2 = p(0.0f);
                    dx1 dx1Var2 = this.B2;
                    float[] fArr33 = new float[i6];
                    fArr33[0] = 1.0f;
                    ObjectAnimator ofFloat32 = ObjectAnimator.ofFloat(dx1Var2, (Property<dx1, Float>) property2, fArr33);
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
                    E1();
                    z3 = true;
                    r142 = 0;
                    this.l3.playTogether(ObjectAnimator.ofFloat(this.h2, this.T4, 0.0f), ObjectAnimator.ofFloat(this.h2, this.R4, t3() ? 0.0f : 1.0f));
                    this.l3.playTogether(A());
                    AnimatorSet animatorSet12 = this.l3;
                    vw1 vw1Var4 = this.j2;
                    this.n2 = 1.0f;
                    animatorSet12.playTogether(ObjectAnimator.ofFloat(vw1Var4, (Property<vw1, Float>) property2, 1.0f), ObjectAnimator.ofFloat(this.j2, (Property<vw1, Float>) property3, 1.0f), ObjectAnimator.ofFloat(this.j2, (Property<vw1, Float>) property4, 1.0f));
                } else {
                    r142 = 0;
                    z3 = true;
                }
                ?? r06 = this.e9;
                if (r06 != 0) {
                    r06.e(r142, r142, z3);
                }
                this.c3 = z3;
                e1();
                this.l3.setDuration(150L);
            } else {
                if (i == 3) {
                    e0();
                    g0();
                    t(z);
                    SlideTextView slideTextView5 = this.c2;
                    if (slideTextView5 != null) {
                        slideTextView5.setEnabled(false);
                    }
                    if (this.g1) {
                        ma9 ma9Var2 = this.l1;
                        if (ma9Var2 != null) {
                            ma9Var2.setVisibility(8);
                        }
                        rw1 rw1Var2 = this.i1;
                        if (rw1Var2 != null) {
                            rw1Var2.setAlpha(1.0f);
                            this.i1.setVisibility(0);
                        }
                        d79 d79Var4 = this.k1;
                        if (d79Var4 != null) {
                            d79Var4.setProgress(0.0f);
                            this.k1.i();
                        }
                        f3 = 1.0f;
                    } else {
                        fx1 fx1Var2 = this.j1;
                        if (fx1Var2 != null) {
                            fx1Var2.setVisibility(8);
                            e1();
                        }
                        rw1 rw1Var3 = this.i1;
                        if (rw1Var3 != null) {
                            i12 = 0;
                            rw1Var3.setVisibility(0);
                            f3 = 1.0f;
                            this.i1.setAlpha(1.0f);
                        } else {
                            f3 = 1.0f;
                            i12 = 0;
                        }
                        ma9 ma9Var3 = this.l1;
                        if (ma9Var3 != null) {
                            ma9Var3.setVisibility(i12);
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
                    d79 d79Var5 = this.k1;
                    if (d79Var5 != null) {
                        d79Var5.setAlpha(0.0f);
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
                        FrameLayout.LayoutParams layoutParams2 = new FrameLayout.LayoutParams(viewGroup.getMeasuredWidth() - (this.R2 == null ? c50.d(44.0f, this.N0.l(), 0) : 0), pm.M(44.0f));
                        layoutParams2.gravity = 80;
                        layoutParams2.leftMargin = pm.M(7.0f);
                        layoutParams2.rightMargin = pm.M(7.0f);
                        this.e2.addView(this.i1, layoutParams2);
                        this.j1.setVisibility(8);
                    }
                    e1();
                    AnimatorSet animatorSet13 = new AnimatorSet();
                    if (z) {
                        this.l1.setAllowDraw(false);
                        ValueAnimator ofFloat33 = ValueAnimator.ofFloat(0.0f, 1.0f);
                        ofFloat33.addUpdateListener(new nv1(this, (byte) 15));
                        ofFloat33.addListener(new i(this));
                        ofFloat33.setDuration(this.g1 ? 490L : this.M1 ? 560L : 580L);
                        if (this.M1 && !this.g1) {
                            ofFloat33.setInterpolator(new LinearInterpolator());
                        }
                        AnimatorSet animatorSet14 = new AnimatorSet();
                        az1 az1Var5 = this.d2;
                        float[] fArr34 = new float[i4];
                        fArr34[0] = 0.0f;
                        ObjectAnimator ofFloat34 = ObjectAnimator.ofFloat(az1Var5, (Property<az1, Float>) property4, fArr34);
                        az1 az1Var6 = this.d2;
                        float[] fArr35 = new float[i4];
                        fArr35[0] = 0.0f;
                        ObjectAnimator ofFloat35 = ObjectAnimator.ofFloat(az1Var6, (Property<az1, Float>) property3, fArr35);
                        ez1 ez1Var4 = this.c1;
                        float[] fArr36 = new float[i4];
                        fArr36[0] = 0.0f;
                        ObjectAnimator ofFloat36 = ObjectAnimator.ofFloat(ez1Var4, (Property<ez1, Float>) property2, fArr36);
                        ObjectAnimator ofFloat37 = ObjectAnimator.ofFloat(this.c1, (Property<ez1, Float>) property, -pm.M(20.0f));
                        ObjectAnimator ofFloat38 = ObjectAnimator.ofFloat(this.c2, (Property<SlideTextView, Float>) property2, 0.0f);
                        ObjectAnimator ofFloat39 = ObjectAnimator.ofFloat(this.k1, (Property<d79, Float>) property2, 1.0f);
                        ObjectAnimator ofFloat40 = ObjectAnimator.ofFloat(this.k1, (Property<d79, Float>) property4, 1.0f);
                        ObjectAnimator ofFloat41 = ObjectAnimator.ofFloat(this.k1, (Property<d79, Float>) property3, 1.0f);
                        ObjectAnimator ofFloat42 = ObjectAnimator.ofFloat(this.U0, this.Q4, 0.0f);
                        ObjectAnimator ofFloat43 = ObjectAnimator.ofFloat(this.U0, this.S4, 0.0f);
                        ObjectAnimator ofFloat44 = ObjectAnimator.ofFloat(this.I0, (Property<ux1, Float>) property2, 0.0f);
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
                            float f6 = (q3() && this.g1) ? 1.0f : 0.0f;
                            this.k1.setAlpha(0.0f);
                            this.k1.setScaleX(f6);
                            this.k1.setScaleY(f6);
                        }
                        if (this.f1 != null) {
                            i13 = 1;
                            animatorSet14.playTogether(ObjectAnimator.ofFloat(this.d1, (Property<a, Float>) property2, 1.0f), ObjectAnimator.ofFloat(this.d1, (Property<a, Float>) property3, 1.0f), ObjectAnimator.ofFloat(this.d1, (Property<a, Float>) property4, 1.0f));
                            this.f1.j(this.g1 ? hz1Var2 : hz1Var, true);
                        } else {
                            i13 = 1;
                        }
                        sq0 sq0Var7 = this.p0;
                        if (sq0Var7 != null) {
                            float[] fArr37 = new float[i13];
                            fArr37[0] = 0.0f;
                            ObjectAnimator ofFloat45 = ObjectAnimator.ofFloat(sq0Var7, (Property<sq0, Float>) property2, fArr37);
                            sq0 sq0Var8 = this.p0;
                            float[] fArr38 = new float[i13];
                            fArr38[0] = 0.0f;
                            ObjectAnimator ofFloat46 = ObjectAnimator.ofFloat(sq0Var8, (Property<sq0, Float>) property3, fArr38);
                            sq0 sq0Var9 = this.p0;
                            float[] fArr39 = new float[i13];
                            fArr39[0] = 0.0f;
                            ObjectAnimator ofFloat47 = ObjectAnimator.ofFloat(sq0Var9, (Property<sq0, Float>) property4, fArr39);
                            Animator[] animatorArr22 = new Animator[3];
                            animatorArr22[0] = ofFloat45;
                            animatorArr22[i13] = ofFloat46;
                            animatorArr22[2] = ofFloat47;
                            animatorSet14.playTogether(animatorArr22);
                        }
                        animatorSet14.addListener(new pw1(this, (byte) 11));
                        boolean z11 = this.M1 && !this.g1;
                        animatorSet14.setDuration(z11 ? 120L : 150L);
                        animatorSet14.setStartDelay(z11 ? 0L : 150L);
                        if (this.g1) {
                            this.j1.animate().cancel();
                            this.j1.setAlpha(0.0f);
                            animatorSet13.playTogether(ObjectAnimator.ofFloat(this.j1, (Property<fx1, Float>) property2, 1.0f));
                            animatorSet13.setDuration(q3() ? 220L : 150L);
                            animatorSet13.setStartDelay(q3() ? 120L : 430L);
                        }
                        this.l3.playTogether(animatorSet14, ofFloat33, animatorSet13);
                        this.l3.addListener(new k8(this, viewGroup, layoutParams, (byte) 4));
                    } else {
                        h0();
                        this.m4.set(this.F2, Float.valueOf(1.0f));
                        this.F2.setTransformToSeekbar(1.0f);
                        if (!this.g1) {
                            float f7 = this.g5;
                            if (f7 != 0.0f && this.l1 != null) {
                                float interpolation = t43.j.getInterpolation(Math.max(0.0f, ((f7 - 0.38f) - 0.25f) / 0.37f));
                                ma9 ma9Var4 = this.l1;
                                if (this.M1) {
                                    interpolation = 1.0f;
                                }
                                ma9Var4.setAlpha(interpolation);
                                this.l1.invalidate();
                            }
                        }
                        this.d2.setScaleY(0.0f);
                        this.d2.setScaleX(0.0f);
                        this.c1.setAlpha(0.0f);
                        this.c1.setTranslationX(-pm.M(20.0f));
                        this.c2.setAlpha(0.0f);
                        this.k1.setAlpha(1.0f);
                        this.k1.setScaleY(1.0f);
                        this.k1.setScaleX(1.0f);
                        this.Q4.set(this.U0, valueOf);
                        this.S4.set(this.U0, valueOf);
                        this.I0.setAlpha(0.0f);
                        ax1 ax1Var4 = this.f1;
                        if (ax1Var4 != null) {
                            ax1Var4.j(this.g1 ? hz1Var2 : hz1Var, z);
                            this.d1.setAlpha(1.0f);
                            this.d1.setScaleX(1.0f);
                            this.d1.setScaleY(1.0f);
                        }
                        sq0 sq0Var10 = this.p0;
                        if (sq0Var10 != null) {
                            sq0Var10.setAlpha(0.0f);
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
                        F2();
                        e1();
                    }
                } else if (i == 2 || i == 5) {
                    ax1 ax1Var5 = this.f1;
                    if (ax1Var5 != null) {
                        ax1Var5.setVisibility(0);
                    }
                    this.c3 = true;
                    e1();
                    ValueAnimator f0 = f0();
                    if (f0 != null) {
                        pm.i3(new fw1(this, (byte) 23), 80L);
                    }
                    AnimatorSet animatorSet15 = new AnimatorSet();
                    if (f0 == null) {
                        c2 = 0;
                        i7 = 1;
                        animatorSet15.playTogether(ObjectAnimator.ofFloat(this.U0, this.Q4, 1.0f), ObjectAnimator.ofFloat(this.U0, this.S4, this.E0 ? 0.5f : 1.0f), ObjectAnimator.ofFloat(this.d2, (Property<az1, Float>) property4, 0.0f), ObjectAnimator.ofFloat(this.d2, (Property<az1, Float>) property3, 0.0f));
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
                        ofFloat48.setInterpolator(t43.g);
                        AnimatorSet animatorSet16 = this.l3;
                        Animator[] animatorArr23 = new Animator[i14];
                        animatorArr23[c2] = ofFloat48;
                        animatorSet16.playTogether(animatorArr23);
                        this.G2.h();
                    }
                    sq0 sq0Var11 = this.p0;
                    if (sq0Var11 != null) {
                        float[] fArr41 = new float[i14];
                        fArr41[c2] = 1.0f;
                        ObjectAnimator ofFloat49 = ObjectAnimator.ofFloat(sq0Var11, (Property<sq0, Float>) property4, fArr41);
                        sq0 sq0Var12 = this.p0;
                        float[] fArr42 = new float[i14];
                        fArr42[c2] = 1.0f;
                        ObjectAnimator ofFloat50 = ObjectAnimator.ofFloat(sq0Var12, (Property<sq0, Float>) property3, fArr42);
                        sq0 sq0Var13 = this.p0;
                        float[] fArr43 = new float[i14];
                        fArr43[c2] = 1.0f;
                        ObjectAnimator ofFloat51 = ObjectAnimator.ofFloat(sq0Var13, (Property<sq0, Float>) property2, fArr43);
                        Animator[] animatorArr24 = new Animator[3];
                        animatorArr24[c2] = ofFloat49;
                        animatorArr24[i14] = ofFloat50;
                        animatorArr24[2] = ofFloat51;
                        animatorSet15.playTogether(animatorArr24);
                    }
                    AnimatorSet animatorSet17 = new AnimatorSet();
                    if (f0 != null) {
                        SlideTextView slideTextView7 = this.c2;
                        float[] fArr44 = new float[i14];
                        fArr44[c2] = 0.0f;
                        ObjectAnimator ofFloat52 = ObjectAnimator.ofFloat(slideTextView7, (Property<SlideTextView, Float>) property2, fArr44);
                        Animator[] animatorArr25 = new Animator[i14];
                        animatorArr25[c2] = ofFloat52;
                        animatorSet17.playTogether(animatorArr25);
                        valueAnimator = f0;
                    } else {
                        ez1 ez1Var5 = this.c1;
                        float[] fArr45 = new float[i14];
                        fArr45[c2] = 0.0f;
                        ObjectAnimator ofFloat53 = ObjectAnimator.ofFloat(ez1Var5, (Property<ez1, Float>) property2, fArr45);
                        ez1 ez1Var6 = this.c1;
                        float[] fArr46 = new float[i14];
                        fArr46[c2] = -pm.M(20.0f);
                        ObjectAnimator ofFloat54 = ObjectAnimator.ofFloat(ez1Var6, (Property<ez1, Float>) property, fArr46);
                        SlideTextView slideTextView8 = this.c2;
                        float[] fArr47 = new float[i14];
                        fArr47[c2] = 0.0f;
                        ObjectAnimator ofFloat55 = ObjectAnimator.ofFloat(slideTextView8, (Property<SlideTextView, Float>) property2, fArr47);
                        SlideTextView slideTextView9 = this.c2;
                        valueAnimator = f0;
                        float[] fArr48 = new float[1];
                        fArr48[c2] = -pm.M(20.0f);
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
                        vw1 vw1Var5 = this.j2;
                        if (vw1Var5 != null && vw1Var5.getVisibility() == 0) {
                            this.j2.setScaleX(0.5f);
                            this.j2.setScaleY(0.5f);
                        }
                        vw1 vw1Var6 = this.p2;
                        if (vw1Var6 != null && vw1Var6.getVisibility() == 0) {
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
                            E1();
                            i10 = 1;
                            animatorSet15.playTogether(ObjectAnimator.ofFloat(this.h2, this.R4, (t3() || this.X6) ? 0.0f : 1.0f), ObjectAnimator.ofFloat(this.h2, this.T4, 0.0f));
                            animatorSet15.playTogether(A());
                            vw1 vw1Var7 = this.j2;
                            this.n2 = 1.0f;
                            z5 = false;
                            animatorSet15.playTogether(ObjectAnimator.ofFloat(vw1Var7, (Property<vw1, Float>) property2, 1.0f), ObjectAnimator.ofFloat(this.j2, (Property<vw1, Float>) property3, 1.0f), ObjectAnimator.ofFloat(this.j2, (Property<vw1, Float>) property4, 1.0f));
                        } else {
                            i10 = 1;
                            z5 = false;
                        }
                        wz1 wz1Var2 = this.e9;
                        boolean z12 = z5;
                        if (wz1Var2 != null) {
                            wz1Var2.e(z12 ? 1 : 0, z12, i10);
                        }
                        vw1 vw1Var8 = this.p2;
                        if (vw1Var8 != null) {
                            float[] fArr49 = new float[i10];
                            fArr49[z12 ? 1 : 0] = 1.0f;
                            ObjectAnimator ofFloat57 = ObjectAnimator.ofFloat(vw1Var8, (Property<vw1, Float>) property3, fArr49);
                            vw1 vw1Var9 = this.p2;
                            float[] fArr50 = new float[i10];
                            fArr50[z12 ? 1 : 0] = 1.0f;
                            ObjectAnimator ofFloat58 = ObjectAnimator.ofFloat(vw1Var9, (Property<vw1, Float>) property4, fArr50);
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
                            this.f1.j(this.g1 ? hz1Var2 : hz1Var, i10);
                        }
                        dx1 dx1Var3 = this.B2;
                        if (dx1Var3 != null) {
                            float[] fArr54 = new float[i10];
                            fArr54[0] = this.X6 ? 0.0f : 1.0f;
                            ObjectAnimator ofFloat62 = ObjectAnimator.ofFloat(dx1Var3, (Property<dx1, Float>) property2, fArr54);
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
                            E1();
                            r42 = true;
                            animatorSet18.playTogether(ObjectAnimator.ofFloat(this.h2, this.T4, 0.0f), ObjectAnimator.ofFloat(this.h2, this.R4, (t3() || this.X6) ? 0.0f : 1.0f));
                            animatorSet18.playTogether(A());
                            vw1 vw1Var10 = this.j2;
                            this.n2 = 1.0f;
                            z4 = false;
                            animatorSet18.playTogether(ObjectAnimator.ofFloat(vw1Var10, (Property<vw1, Float>) property2, 1.0f), ObjectAnimator.ofFloat(this.j2, (Property<vw1, Float>) property3, 1.0f), ObjectAnimator.ofFloat(this.j2, (Property<vw1, Float>) property4, 1.0f));
                        } else {
                            z4 = false;
                            r42 = true;
                        }
                        wz1 wz1Var3 = this.e9;
                        boolean z13 = z4;
                        int i15 = r42;
                        if (wz1Var3 != null) {
                            wz1Var3.e(z13 ? 1 : 0, z13, i15);
                        }
                        dx1 dx1Var4 = this.B2;
                        if (dx1Var4 != null) {
                            float[] fArr55 = new float[i15];
                            fArr55[z13 ? 1 : 0] = this.X6 ? 0.0f : 1.0f;
                            ObjectAnimator ofFloat63 = ObjectAnimator.ofFloat(dx1Var4, (Property<dx1, Float>) property2, fArr55);
                            ValueAnimator p4 = p(0.0f);
                            Animator[] animatorArr32 = new Animator[2];
                            animatorArr32[z13 ? 1 : 0] = ofFloat63;
                            animatorArr32[i15] = p4;
                            animatorSet18.playTogether(animatorArr32);
                        }
                        j = 150;
                        animatorSet18.setDuration(150L);
                        animatorSet18.setStartDelay(110L);
                        animatorSet18.addListener(new pw1(this, (byte) 12));
                        AnimatorSet animatorSet19 = this.l3;
                        Animator[] animatorArr33 = new Animator[i15];
                        animatorArr33[0] = animatorSet18;
                        animatorSet19.playTogether(animatorArr33);
                    }
                    animatorSet15.setDuration(j);
                    animatorSet15.setStartDelay(this.G1 ? 0L : 700L);
                    animatorSet17.setDuration(this.G1 ? 110L : valueAnimator != null ? 140L : 200L);
                    animatorSet17.setStartDelay((this.G1 || valueAnimator != null) ? 0L : 200L);
                    if (valueAnimator == null || (ez1Var = this.c1) == null) {
                        i8 = 1;
                        c3 = 0;
                    } else {
                        ez1Var.animate().cancel();
                        this.c1.setPivotX(0.0f);
                        this.c1.setPivotY(r4.getHeight() / 2.0f);
                        AnimatorSet animatorSet20 = new AnimatorSet();
                        i8 = 1;
                        c3 = 0;
                        ObjectAnimator ofFloat64 = ObjectAnimator.ofFloat(this.c1, (Property<ez1, Float>) property2, 0.0f);
                        ez1 ez1Var7 = this.c1;
                        animatorSet20.playTogether(ofFloat64, ObjectAnimator.ofFloat(ez1Var7, (Property<ez1, Float>) property, ez1Var7.getTranslationX() - pm.M(6.0f)), ObjectAnimator.ofFloat(this.c1, (Property<ez1, Float>) property3, 0.94f), ObjectAnimator.ofFloat(this.c1, (Property<ez1, Float>) property4, 0.94f));
                        animatorSet20.setDuration(140L);
                        animatorSet20.setInterpolator(t43.g);
                        this.l3.playTogether(animatorSet20);
                    }
                    this.K = 0.0f;
                    J2();
                    ux1 ux1Var4 = this.I0;
                    float[] fArr56 = new float[i8];
                    fArr56[c3] = 1.0f;
                    ObjectAnimator ofFloat65 = ObjectAnimator.ofFloat(ux1Var4, (Property<ux1, Float>) property2, fArr56);
                    ofFloat65.setStartDelay(this.G1 ? 110L : this.s == 1.0f ? 300L : 700L);
                    ofFloat65.setDuration(200L);
                    if (valueAnimator != null) {
                        ofFloat65.setStartDelay((long) Math.max(300.0f, this.X5 - 120.0f));
                        ofFloat65.setDuration(320L);
                        ofFloat65.setInterpolator(t43.g);
                        i9 = 1;
                        c4 = 0;
                        this.l3.playTogether(valueAnimator);
                        AnimatorSet z32 = z3();
                        if (z32 != null) {
                            this.l3.playTogether(z32);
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
                        duration6.setInterpolator(t43.j);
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
                    az1 az1Var7 = this.d2;
                    if (az1Var7 != null) {
                        if (this.G1) {
                            az1Var7.setScaleX(0.0f);
                            this.d2.setScaleY(0.0f);
                        } else if (valueAnimator == null) {
                            boolean q32 = q3();
                            az1 az1Var8 = this.d2;
                            if (q32) {
                                az1Var8.c();
                            } else {
                                az1Var8.b();
                            }
                        }
                    }
                } else {
                    ax1 ax1Var6 = this.f1;
                    if (ax1Var6 != null) {
                        ax1Var6.setVisibility(0);
                    }
                    AnimatorSet animatorSet23 = new AnimatorSet();
                    animatorSet23.playTogether(ObjectAnimator.ofFloat(this.U0, this.Q4, 1.0f), ObjectAnimator.ofFloat(this.U0, this.S4, this.E0 ? 0.5f : 1.0f), ObjectAnimator.ofFloat(this.d2, (Property<az1, Float>) property4, 0.0f), ObjectAnimator.ofFloat(this.d2, (Property<az1, Float>) property3, 0.0f), ObjectAnimator.ofFloat(this.d1, (Property<a, Float>) property2, 1.0f));
                    l lVar6 = this.G2;
                    if (lVar6 != null) {
                        animatorSet23.playTogether(ObjectAnimator.ofFloat(lVar6, (Property<l, Float>) property2, 0.0f));
                        this.G2.h();
                    }
                    sq0 sq0Var14 = this.p0;
                    if (sq0Var14 != null) {
                        f2 = 1.0f;
                        animatorSet23.playTogether(ObjectAnimator.ofFloat(sq0Var14, (Property<sq0, Float>) property4, 1.0f), ObjectAnimator.ofFloat(this.p0, (Property<sq0, Float>) property3, 1.0f), ObjectAnimator.ofFloat(this.p0, (Property<sq0, Float>) property2, 1.0f));
                    } else {
                        f2 = 1.0f;
                    }
                    ax1 ax1Var7 = this.f1;
                    if (ax1Var7 != null) {
                        ax1Var7.setScaleX(f2);
                        this.f1.setScaleY(f2);
                        animatorSet23.playTogether(ObjectAnimator.ofFloat(this.d1, (Property<a, Float>) property2, f2));
                        this.f1.j(this.g1 ? hz1Var2 : hz1Var, true);
                    }
                    if (this.h2 != null) {
                        ViewPropertyAnimator viewPropertyAnimator5 = this.i2;
                        if (viewPropertyAnimator5 != null) {
                            viewPropertyAnimator5.cancel();
                            this.i2 = null;
                        }
                        E1();
                        i11 = 1;
                        r143 = 0;
                        animatorSet23.playTogether(ObjectAnimator.ofFloat(this.h2, this.R4, (t3() || this.X6) ? 0.0f : 1.0f), ObjectAnimator.ofFloat(this.h2, this.T4, 0.0f));
                        animatorSet23.playTogether(A());
                        vw1 vw1Var11 = this.j2;
                        this.n2 = 1.0f;
                        animatorSet23.playTogether(ObjectAnimator.ofFloat(vw1Var11, (Property<vw1, Float>) property2, 1.0f), ObjectAnimator.ofFloat(this.j2, (Property<vw1, Float>) property3, 1.0f), ObjectAnimator.ofFloat(this.j2, (Property<vw1, Float>) property4, 1.0f));
                    } else {
                        r143 = 0;
                        i11 = 1;
                    }
                    ?? r3 = this.e9;
                    if (r3 != 0) {
                        r3.e(r143, r143, i11);
                    }
                    dx1 dx1Var5 = this.B2;
                    if (dx1Var5 != null) {
                        float[] fArr60 = new float[i11];
                        fArr60[r143] = this.X6 ? 0.0f : 1.0f;
                        ObjectAnimator ofFloat67 = ObjectAnimator.ofFloat(dx1Var5, (Property<dx1, Float>) property2, fArr60);
                        ValueAnimator p5 = p(0.0f);
                        Animator[] animatorArr36 = new Animator[2];
                        animatorArr36[r143] = ofFloat67;
                        animatorArr36[i11] = p5;
                        animatorSet23.playTogether(animatorArr36);
                    }
                    animatorSet23.setDuration(150L);
                    animatorSet23.setStartDelay(200L);
                    AnimatorSet animatorSet24 = new AnimatorSet();
                    ez1 ez1Var8 = this.c1;
                    float[] fArr61 = new float[i11];
                    fArr61[r143] = 0.0f;
                    ObjectAnimator ofFloat68 = ObjectAnimator.ofFloat(ez1Var8, (Property<ez1, Float>) property2, fArr61);
                    ez1 ez1Var9 = this.c1;
                    float[] fArr62 = new float[i11];
                    fArr62[r143] = pm.M(40.0f);
                    ObjectAnimator ofFloat69 = ObjectAnimator.ofFloat(ez1Var9, (Property<ez1, Float>) property, fArr62);
                    SlideTextView slideTextView10 = this.c2;
                    float[] fArr63 = new float[i11];
                    fArr63[r143] = 0.0f;
                    ObjectAnimator ofFloat70 = ObjectAnimator.ofFloat(slideTextView10, (Property<SlideTextView, Float>) property2, fArr63);
                    SlideTextView slideTextView11 = this.c2;
                    float[] fArr64 = new float[i11];
                    fArr64[r143] = pm.M(40.0f);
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
                    J2();
                    ux1 ux1Var5 = this.I0;
                    float[] fArr66 = new float[i11];
                    fArr66[r143] = 1.0f;
                    ObjectAnimator ofFloat73 = ObjectAnimator.ofFloat(ux1Var5, (Property<ux1, Float>) property2, fArr66);
                    ofFloat73.setStartDelay(this.s == 1.0f ? 150L : 450L);
                    ofFloat73.setDuration(200L);
                    this.l3.playTogether(animatorSet23, animatorSet24, ofFloat73, ofFloat72);
                }
            }
            this.l3.addListener(new j(this, i));
            this.l3.start();
            ez1 ez1Var10 = this.c1;
            if (ez1Var10 != null) {
                ez1Var10.c();
            }
        }
        this.R3.i();
        P2();
        this.u7 = i;
        t0();
        if (this.o1) {
            H2(this.t7);
        }
    }

    public final void M(boolean z) {
        z77 z77Var;
        boolean z2 = this.I3 < 0 && this.O4 && this.R2 == null && (u54.g(this.U).e(getEditText() != null ? getEditText().toString() : null, this.V8) > 0 || ((z77Var = this.L3) != null && z77.q3(z77Var.k)));
        zn0 zn0Var = this.i9;
        boolean z3 = zn0Var.f != z2;
        zn0Var.a(z2, z);
        cx1 cx1Var = this.N0;
        if (cx1Var != null) {
            cx1Var.y = z2;
            cx1Var.invalidate();
        }
        if (z3) {
            R(z);
        }
    }

    public final int M0(int i) {
        if (i == ave.Of) {
            i = ave.Je;
        }
        wue wueVar = this.N4;
        return wueVar != null ? wueVar.h(i) : ave.v0(null, i, false);
    }

    /*  JADX ERROR: JadxRuntimeException in pass: IfRegionVisitor
        jadx.core.utils.exceptions.JadxRuntimeException: Can't remove SSA var: r11v18 org.telegram.ui.Components.ChatActivityEnterView, still in use, count: 2, list:
          (r11v18 org.telegram.ui.Components.ChatActivityEnterView) from 0x00ee: INVOKE 
          (r11v18 org.telegram.ui.Components.ChatActivityEnterView)
          (wrap:xv1:0x00ea: CONSTRUCTOR 
          (r39v0 'this' org.telegram.ui.Components.ChatActivityEnterView A[IMMUTABLE_TYPE, THIS])
          (r40v0 boolean)
          (r41v0 int)
          (r42v0 int)
          (r43v0 long)
         A[MD:(org.telegram.ui.Components.ChatActivityEnterView, boolean, int, int, long):void (m), WRAPPED] (LINE:235) call: xv1.<init>(org.telegram.ui.Components.ChatActivityEnterView, boolean, int, int, long):void type: CONSTRUCTOR)
         VIRTUAL call: org.telegram.ui.Components.ChatActivityEnterView.n2(java.lang.Runnable):boolean A[MD:(java.lang.Runnable):boolean (m), WRAPPED] (LINE:239)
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
    /* JADX WARN: Type inference failed for: r3v10, types: [tcd, z77] */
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
    public boolean M1(final boolean r40, final int r41, final int r42, long r43, boolean r45) {
        /*
            Method dump skipped, instructions count: 1878
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: org.telegram.ui.Components.ChatActivityEnterView.M1(boolean, int, int, long, boolean):boolean");
    }

    public final void M2() {
        int M0 = M0(ave.Uf);
        int M02 = M0(ave.De);
        int M03 = M0(ave.Pf);
        d79 d79Var = this.k1;
        if (d79Var != null) {
            d79Var.h(M0, "Cup Red");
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

    public final boolean N0() {
        return this.p9 == 3;
    }

    public final void N1(boolean z, boolean z2, boolean z3) {
        if ((this.B3 != z || this.C3 != z2) && this.Y0 != null) {
            if (this.a1 && !z3) {
                this.y4 = true;
                R0(false);
            } else if (z3) {
                w1();
            }
        }
        this.A3 = true;
        this.B3 = z;
        this.C3 = z2;
        ny1 ny1Var = this.Y0;
        if (ny1Var != null) {
            ny1Var.G(true, z, z2, true);
        }
        V1(false, !this.b3);
    }

    public final void N2() {
        xn9 xn9Var = this.u2;
        if (xn9Var != null) {
            boolean z = this.v2;
            boolean z2 = this.w2 != null && this.R2 == null;
            this.v2 = z2;
            cx1 cx1Var = this.N0;
            ImageView imageView = this.V0;
            tw1 tw1Var = this.U0;
            if (z2) {
                xn9Var.setResourcesProvider(this.N4);
                this.u2.set(this.w2);
                this.u2.setVisibility(0);
                ux1 ux1Var = this.I0;
                if (ux1Var != null) {
                    ux1Var.setVisibility(8);
                }
                tw1Var.setVisibility(8);
                imageView.setVisibility(0);
                cx1Var.setLocked(!zhf.h(this.U).p());
            } else {
                xn9Var.setVisibility(8);
                ux1 ux1Var2 = this.I0;
                if (ux1Var2 != null) {
                    ux1Var2.setVisibility(0);
                }
                tw1Var.setVisibility(0);
                imageView.setVisibility(8);
                cx1Var.setLocked(false);
            }
            E2();
            if (z != this.v2) {
                R(true);
            }
        }
    }

    public final void O() {
        boolean z;
        boolean z2;
        jqb jqbVar;
        if (this.W2) {
            return;
        }
        if (this.h2 == null) {
            this.W2 = false;
            e2(false, false);
            return;
        }
        boolean z3 = true;
        this.W2 = true;
        this.B0 = true;
        this.C0 = true;
        if (nth.y(this.I3)) {
            iqb O0 = gg7.w1(this.V.a).O0(Long.valueOf(-this.I3));
            z = gd2.T(O0) && !O0.megagroup;
            if (z && !O0.creator && ((jqbVar = O0.admin_rights) == null || !jqbVar.post_messages)) {
                this.W2 = false;
            }
            this.B0 = gd2.s(O0);
            this.C0 = gd2.v(O0);
        } else {
            z = false;
        }
        if (!oia.t0) {
            this.W2 = false;
        }
        if (this.W2) {
            if (oia.L0) {
                CameraController.getInstance().initCamera(null);
            }
            z2 = gg7.g1().getBoolean(z ? "currentModeVideoChannel" : "currentModeVideo", z);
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
        e2(z3, false);
    }

    public final boolean O0() {
        ux1 ux1Var = this.I0;
        return ux1Var != null && ux1Var.length() > 0;
    }

    public final void O1() {
        wj5 wj5Var = this.P;
        if (wj5Var == null) {
            return;
        }
        wj5Var.v(wx3.p(pm.X2(rf6.a0(null, null, 2131743175, iif.k(this.H3.h(), true))), this.P.getTextPaint().getFontMetricsInt(), 20, new jv1(this, (byte) 11)));
        wj5 wj5Var2 = this.P;
        wj5Var2.h = wj5.a(wj5Var2.getText(), this.P.getTextPaint());
    }

    public final void O2(boolean z) {
        boolean z2;
        jqb jqbVar;
        boolean y = nth.y(this.I3);
        ImageView imageView = this.A2;
        if (y) {
            iqb O0 = gg7.w1(this.V.a).O0(Long.valueOf(-this.I3));
            this.Y2 = gg7.w1(this.U).c4.getBoolean("silent_" + this.I3, false);
            z2 = gd2.T(O0) && (O0.creator || ((jqbVar = O0.admin_rights) != null && jqbVar.post_messages)) && !O0.megagroup;
            this.Z2 = z2;
            if (imageView != null) {
                l43 l43Var = this.i0;
                if (l43Var == null) {
                    l43Var = new l43(getContext(), R.drawable.input_notify_on);
                    this.i0 = l43Var;
                }
                l43Var.a(this.Y2, false);
                imageView.setImageDrawable(this.i0);
            } else {
                z2 = false;
            }
            nve nveVar = this.h2;
            if (nveVar != null) {
                H2(nveVar.getVisibility() == 0 ? 1 : 0);
            }
        } else {
            z2 = false;
        }
        boolean z3 = (this.R3 == null || e() || !this.R3.e0()) ? false : true;
        boolean z4 = (!z3 || this.D2 || this.x3) ? false : true;
        if (z4) {
            i0();
        }
        dx1 dx1Var = this.B2;
        if (dx1Var != null) {
            if ((dx1Var.getTag() != null && z4) || (this.B2.getTag() == null && !z4)) {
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
            dx1 dx1Var2 = this.B2;
            if (dx1Var2 != null) {
                if (z4) {
                    dx1Var2.setVisibility(0);
                }
                this.B2.setPivotX(pm.M(24.0f));
                AnimatorSet animatorSet2 = new AnimatorSet();
                this.E2 = animatorSet2;
                animatorSet2.playTogether(ObjectAnimator.ofFloat(this.B2, (Property<dx1, Float>) View.ALPHA, z4 ? 1.0f : 0.0f), ObjectAnimator.ofFloat(this.B2, (Property<dx1, Float>) View.SCALE_X, z4 ? 1.0f : 0.1f), ObjectAnimator.ofFloat(this.B2, (Property<dx1, Float>) View.SCALE_Y, z4 ? 1.0f : 0.1f));
                this.E2.setDuration(180L);
                this.E2.addListener(new ow1(this, z4, (byte) 4));
                this.E2.start();
                return;
            }
            return;
        }
        dx1 dx1Var3 = this.B2;
        if (dx1Var3 == null) {
            if (imageView != null) {
                imageView.setVisibility(z2 ? 0 : 8);
                return;
            }
            return;
        }
        dx1Var3.setVisibility(z4 ? 0 : 8);
        this.B2.setAlpha(z4 ? 1.0f : 0.0f);
        this.B2.setScaleX(z4 ? 1.0f : 0.1f);
        this.B2.setScaleY(z4 ? 1.0f : 0.1f);
        if (imageView != null) {
            imageView.setVisibility((!z2 || this.B2.getVisibility() == 0) ? 8 : 0);
        }
        this.B2.setTranslationX(0.0f);
    }

    @Override // bqa
    public final void P(int i, boolean z) {
        z77 z77Var;
        ux1 ux1Var;
        TLRPC.TL_replyKeyboardMarkup tL_replyKeyboardMarkup;
        boolean z2;
        int i2;
        int i3;
        vbg vbgVar;
        boolean z3 = false;
        if (this.J2 != 0) {
            this.D3 = i;
            this.E3 = z;
            this.r3 = i > 0;
            J();
            return;
        }
        if (i > pm.M(50.0f) && this.r3 && !pm.E) {
            if (z) {
                this.q3 = i;
                gg7.f1().edit().putInt("kbd_height_land3", this.q3).commit();
            } else {
                this.p3 = i;
                gg7.f1().edit().putInt("kbd_height", this.p3).commit();
            }
        }
        if (this.r3 && this.a1 && this.Y0 == null) {
            this.a1 = false;
        }
        boolean a1 = a1();
        cqa cqaVar = this.e2;
        wu1 wu1Var = this.H3;
        if (a1) {
            int i4 = z ? this.q3 : this.p3;
            if (wu1Var != null && wu1Var.getParentLayout() != null) {
                i4 -= ((ActionBarLayout) wu1Var.getParentLayout()).u(false);
            }
            if (this.X2 == 1) {
                ky1 ky1Var = this.z2;
                if (!ky1Var.f) {
                    i4 = Math.min(ky1Var.getKeyboardHeight(), i4);
                }
            }
            int i5 = this.X2;
            View view = i5 == 0 ? this.Y0 : i5 == 1 ? this.z2 : null;
            ky1 ky1Var2 = this.z2;
            if (ky1Var2 != null) {
                ky1Var2.setPanelHeight(i4);
                vbg vbgVar2 = this.d9;
                if (vbgVar2 != null && i4 > 0 && this.X2 == 1) {
                    ((ybg) vbgVar2).h(i4);
                }
            }
            if (view != null) {
                FrameLayout.LayoutParams layoutParams = (FrameLayout.LayoutParams) view.getLayoutParams();
                if (!this.s4 && !this.r4 && (((i2 = layoutParams.width) != (i3 = pm.q.x) || layoutParams.height != i4) && ((vbgVar = this.d9) == null || i2 != -1 || layoutParams.height != -1))) {
                    if (vbgVar == null) {
                        layoutParams.width = i3;
                        layoutParams.height = i4;
                        view.setLayoutParams(layoutParams);
                    }
                    if (cqaVar != null) {
                        int i6 = this.s3;
                        this.s3 = layoutParams.height;
                        cqaVar.requestLayout();
                        s1();
                        if (this.a3 && !this.r3 && i6 != this.s3 && B1()) {
                            AnimatorSet animatorSet = new AnimatorSet();
                            this.Z0 = animatorSet;
                            if (this.d9 != null) {
                                animatorSet.playTogether(ValueAnimator.ofFloat(this.s3 - i6, 0.0f));
                            } else {
                                animatorSet.playTogether(ObjectAnimator.ofFloat(view, (Property<View, Float>) View.TRANSLATION_Y, this.s3 - i6, 0.0f));
                            }
                            this.Z0.setInterpolator(kb.w);
                            this.Z0.setDuration(250L);
                            this.Z0.addListener(new pw1(this, z3 ? 1 : 0));
                            pm.i3(this.P4, 50L);
                            this.C4.d();
                            requestLayout();
                        }
                    }
                }
            }
        }
        if (this.D3 == i && this.E3 == z) {
            s1();
            return;
        }
        this.D3 = i;
        this.E3 = z;
        boolean z4 = this.r3;
        this.r3 = i > 0;
        J();
        if (this.r3 && a1() && this.t4 == null) {
            p2(0, this.X2, true, true);
        } else if (!this.r3 && !a1() && (z77Var = this.e3) != null && this.L3 != z77Var && !N0() && !B() && !org.telegram.ui.ActionBar.e.hasSheets(wu1Var) && (((ux1Var = this.I0) == null || TextUtils.isEmpty(ux1Var.getText())) && (tL_replyKeyboardMarkup = this.f3) != null && !tL_replyKeyboardMarkup.rows.isEmpty())) {
            kb kbVar = cqaVar.L;
            if (kbVar.f) {
                kbVar.j();
            } else {
                kbVar.v = true;
            }
            p2(1, 1, false, true);
        }
        if (this.s3 != 0 && !(z2 = this.r3) && z2 != z4 && !a1()) {
            this.s3 = 0;
            cqaVar.requestLayout();
        }
        if (this.r3 && this.c4) {
            this.c4 = false;
            if (this.h4) {
                this.h4 = false;
                this.z2.setButtons(this.f3);
            }
            pm.r(this.j4);
        }
        s1();
    }

    public final void P0() {
        wj5 wj5Var = this.R;
        if (wj5Var != null) {
            wj5Var.f(true);
        }
        wj5 wj5Var2 = this.P;
        if (wj5Var2 != null) {
            wj5Var2.f(true);
        }
    }

    public final void P1(bm6 bm6Var, boolean z) {
        this.V8 = bm6Var;
        if (bm6Var.m() == 1 && ((qlb) bm6Var.n(0)).user_id == this.I3) {
            qlb qlbVar = (qlb) bm6Var.n(0);
            tmb tmbVar = qlbVar.menu_button;
            if (tmbVar instanceof umb) {
                umb umbVar = (umb) tmbVar;
                this.m0 = umbVar.text;
                this.n0 = umbVar.url;
                this.p9 = 3;
            } else if (qlbVar.commands.isEmpty()) {
                this.p9 = 1;
            } else {
                this.p9 = 2;
            }
        } else {
            this.p9 = 1;
        }
        rq0 rq0Var = this.r0;
        if (rq0Var != null) {
            rq0Var.F(bm6Var);
        }
        B2(z);
        M(z);
    }

    public final void P2() {
        Q2(true);
    }

    @Override // ka4
    public final void Q(int i, float f, float f2, la4 la4Var) {
        rw1 rw1Var;
        float f3 = 0.0f;
        if (i == 0) {
            exf exfVar = this.V1;
            if (exfVar != null) {
                exfVar.setVisibleHeight(f);
            }
            if (this.G2 != null) {
                if (this.M1 && this.d6 && (rw1Var = this.i1) != null && rw1Var.getVisibility() == 0) {
                    f3 = -Math.max(0.0f, f - pm.M(44.0f));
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
                i8a i8aVar = this.M0;
                i8aVar.setAlpha(f);
                i8aVar.setScaleX(pm.V1(0.5f, 1.0f, f));
                i8aVar.setScaleY(pm.V1(0.5f, 1.0f, f));
                i8aVar.setVisibility(f <= 0.0f ? 4 : 0);
            } else if (i == 3) {
                float V1 = pm.V1(1.0f, 0.79f, f);
                rw1 rw1Var2 = this.s2;
                rw1Var2.setScaleX(V1);
                rw1Var2.setScaleY(pm.V1(1.0f, 0.79f, f));
                float V12 = pm.V1(0.79f, 1.0f, f);
                ImageView imageView = this.t2;
                imageView.setScaleX(V12);
                imageView.setScaleY(pm.V1(0.79f, 1.0f, f));
                imageView.setVisibility(f <= 0.0f ? 8 : 0);
                imageView.setAlpha(f);
                cx1 cx1Var = this.N0;
                if (cx1Var != null) {
                    cx1Var.setSameWidthFactor(f);
                }
            }
        }
        invalidate();
    }

    public final void Q0() {
        S0(true, false, true);
    }

    public final void Q1(int i, boolean z, boolean z2) {
        this.g3 = i;
        if (this.h3 == z) {
            return;
        }
        this.h3 = z;
        B2(z2);
    }

    public void Q2(boolean z) {
        R2(false, z);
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
    public final void R(boolean z) {
        cx1 cx1Var;
        String str;
        a aVar;
        ImageView imageView;
        int i;
        boolean z2;
        AnimatorSet animatorSet;
        ?? r15;
        ImageView imageView2;
        boolean z3;
        vw1 vw1Var;
        vw1 vw1Var2;
        AnimatorSet animatorSet2;
        int i2;
        float f;
        vw1 vw1Var3;
        AnimatorSet animatorSet3;
        ImageView imageView3;
        int i3;
        boolean z4;
        ?? r3;
        ?? r152;
        if (this.R2 != null || this.x3 || C1()) {
            return;
        }
        boolean z5 = this.b3 ? false : z;
        S2();
        ux1 ux1Var = this.I0;
        CharSequence q1 = ux1Var == null ? "" : pm.q1(ux1Var.getTextToUse());
        int i4 = this.K0;
        cx1 cx1Var2 = this.N0;
        qw1 qw1Var = this.R4;
        a aVar2 = this.d1;
        Property property = View.SCALE_X;
        Property property2 = View.SCALE_Y;
        Property property3 = View.ALPHA;
        nve nveVar = this.h2;
        ax1 ax1Var = this.f1;
        cz1 cz1Var = this.J0;
        vw1 vw1Var4 = this.j2;
        ImageView imageView4 = this.T0;
        boolean z6 = z5;
        if (i4 <= 0 || i4 == Integer.MAX_VALUE || g1()) {
            int length = q1.length();
            zn0 zn0Var = this.h9;
            if (length > 0 || this.z3 || this.v2 || this.T3 != null || this.W3 != null || ((this.K0 == Integer.MAX_VALUE && !g1()) || ((this.o9 && getStarsPrice() > 0) || zn0Var.f))) {
                ux1 ux1Var2 = this.I0;
                String caption = ux1Var2 == null ? null : ux1Var2.getCaption();
                boolean z7 = caption != null && (getSendButtonInternal().getVisibility() == 0 || ((vw1Var2 = this.W0) != null && vw1Var2.getVisibility() == 0));
                boolean z8 = caption == null && (imageView4.getVisibility() == 0 || ((vw1Var = this.W0) != null && vw1Var.getVisibility() == 0));
                int M0 = (this.K0 != Integer.MAX_VALUE || g1()) ? M0(ave.Je) : M0(ave.Fl);
                boolean Y0 = Y0();
                cx1Var = cx1Var2;
                if (M0 != this.O0) {
                    this.O0 = M0;
                    Drawable background = cx1Var.getBackground();
                    int i5 = M0;
                    int red = Color.red(i5);
                    aVar = aVar2;
                    int green = Color.green(i5);
                    str = caption;
                    int blue = Color.blue(i5);
                    imageView = imageView4;
                    ave.G1(background, Color.argb(24, red, green, blue), true);
                } else {
                    str = caption;
                    aVar = aVar2;
                    imageView = imageView4;
                }
                if (aVar.getVisibility() != 0 && cz1Var.getVisibility() != 0 && !z7 && !z8 && !zn0Var.f) {
                    wz1 wz1Var = this.e9;
                    if (wz1Var != null) {
                        wz1Var.e(0, Y0 && !t3(), true);
                        if (vw1Var4 != null) {
                            ViewPropertyAnimator viewPropertyAnimator = this.i2;
                            if (viewPropertyAnimator != null) {
                                viewPropertyAnimator.cancel();
                                this.i2 = null;
                            }
                            ViewPropertyAnimator animate = vw1Var4.animate();
                            float f2 = z(Y0) ? 0.0f : 1.0f;
                            this.n2 = f2;
                            ViewPropertyAnimator duration = animate.alpha(f2).scaleX(z(Y0) ? 0.5f : 1.0f).scaleY(z(Y0) ? 0.5f : 1.0f).setInterpolator(t43.h).setDuration(320L);
                            this.i2 = duration;
                            duration.start();
                        }
                    }
                } else {
                    if (!z6) {
                        ImageView imageView5 = imageView;
                        String str2 = str;
                        ax1Var.setScaleX(0.1f);
                        ax1Var.setScaleY(0.1f);
                        ax1Var.setAlpha(0.0f);
                        aVar.setVisibility(8);
                        if (cz1Var.getVisibility() == 0) {
                            cz1Var.setScaleX(0.1f);
                            cz1Var.setScaleY(0.1f);
                            cz1Var.setAlpha(0.0f);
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
                        vw1 vw1Var5 = this.W0;
                        if (vw1Var5 == null || vw1Var5.getVisibility() != 0) {
                            i = 8;
                        } else {
                            this.W0.setScaleX(0.1f);
                            this.W0.setScaleY(0.1f);
                            this.W0.setAlpha(0.0f);
                            i = 8;
                            this.W0.setVisibility(8);
                        }
                        if (nveVar != null) {
                            nveVar.setVisibility(i);
                            if (this.R3 != null && getVisibility() == 0) {
                                this.R3.b0();
                            }
                            H2(0);
                            wz1 wz1Var2 = this.e9;
                            if (wz1Var2 != null) {
                                wz1Var2.e(0, Y0 && !t3(), true);
                                if (vw1Var4 != null) {
                                    float f3 = z(Y0) ? 0.0f : 1.0f;
                                    this.n2 = f3;
                                    vw1Var4.setAlpha(f3);
                                    vw1Var4.setScaleX(z(Y0) ? 0.5f : 1.0f);
                                    vw1Var4.setScaleY(z(Y0) ? 0.5f : 1.0f);
                                }
                            } else if (vw1Var4 != null) {
                                this.n2 = 0.0f;
                                vw1Var4.setAlpha(0.0f);
                                vw1Var4.setScaleX(0.5f);
                                vw1Var4.setScaleY(0.5f);
                            }
                        }
                        z2 = true;
                        this.D2 = true;
                        if (this.B2 != null) {
                            vy1 vy1Var = this.R3;
                            if (vy1Var != null && vy1Var.e0()) {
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
                            imageView3.animate().translationX(z3 ? -c50.d(64.0f, cx1Var.l(), 0) : pm.M(42.0f)).setDuration(320L).setInterpolator(t43.h).start();
                            return;
                        } else {
                            imageView3.setTranslationX(z3 ? -c50.d(64.0f, cx1Var.l(), 0) : pm.M(42.0f));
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
                    if (nveVar != null) {
                        this.k3 = new AnimatorSet();
                        ArrayList arrayList = new ArrayList();
                        arrayList.add(ObjectAnimator.ofFloat(nveVar, qw1Var, 0.0f));
                        arrayList.add(ObjectAnimator.ofFloat(nveVar, (Property<nve, Float>) property, 0.5f));
                        ViewPropertyAnimator viewPropertyAnimator2 = this.i2;
                        if (viewPropertyAnimator2 != null) {
                            viewPropertyAnimator2.cancel();
                            this.i2 = null;
                        }
                        wz1 wz1Var3 = this.e9;
                        if (wz1Var3 != null) {
                            wz1Var3.e(0, Y0 && !t3(), true);
                            if (vw1Var4 != null) {
                                float f4 = z(Y0) ? 0.0f : 1.0f;
                                this.n2 = f4;
                                arrayList.add(ObjectAnimator.ofFloat(vw1Var4, (Property<vw1, Float>) property3, f4));
                                arrayList.add(ObjectAnimator.ofFloat(vw1Var4, (Property<vw1, Float>) property, z(Y0) ? 0.5f : 1.0f));
                                arrayList.add(ObjectAnimator.ofFloat(vw1Var4, (Property<vw1, Float>) property2, z(Y0) ? 0.5f : 1.0f));
                            }
                        } else if (vw1Var4 != null) {
                            this.n2 = 0.0f;
                            arrayList.add(ObjectAnimator.ofFloat(vw1Var4, (Property<vw1, Float>) property3, 0.0f));
                            arrayList.add(ObjectAnimator.ofFloat(vw1Var4, (Property<vw1, Float>) property, 0.5f));
                            arrayList.add(ObjectAnimator.ofFloat(vw1Var4, (Property<vw1, Float>) property2, 0.5f));
                        }
                        vy1 vy1Var2 = this.R3;
                        boolean z10 = vy1Var2 != null && vy1Var2.e0();
                        this.D2 = true;
                        dx1 dx1Var = this.B2;
                        if (dx1Var != null) {
                            dx1Var.setScaleY(1.0f);
                            dx1 dx1Var2 = this.B2;
                            if (z10) {
                                dx1Var2.setTag(null);
                                arrayList.add(ObjectAnimator.ofFloat(this.B2, (Property<dx1, Float>) property3, 0.0f));
                                arrayList.add(ObjectAnimator.ofFloat(this.B2, (Property<dx1, Float>) property, 0.0f));
                                arrayList.add(p(0.0f));
                            } else {
                                dx1Var2.setAlpha(0.0f);
                                this.B2.setScaleX(0.0f);
                                this.B2.setTranslationX(0.0f);
                            }
                        }
                        this.k3.playTogether(arrayList);
                        this.k3.setDuration(100L);
                        this.k3.addListener(new ow1(this, z10, b2));
                        this.k3.start();
                        H2(0);
                        if (this.R3 != null && getVisibility() == 0) {
                            this.R3.b0();
                        }
                    }
                    this.j3 = new AnimatorSet();
                    ArrayList arrayList2 = new ArrayList();
                    if (aVar.getVisibility() == 0) {
                        r15 = 0;
                        arrayList2.add(ObjectAnimator.ofFloat(ax1Var, (Property<ax1, Float>) property, 0.1f));
                        arrayList2.add(ObjectAnimator.ofFloat(ax1Var, (Property<ax1, Float>) property2, 0.1f));
                        arrayList2.add(ObjectAnimator.ofFloat(ax1Var, (Property<ax1, Float>) property3, 0.0f));
                    } else {
                        r15 = 0;
                    }
                    vw1 vw1Var6 = this.W0;
                    if (vw1Var6 != null && vw1Var6.getVisibility() == 0) {
                        vw1 vw1Var7 = this.W0;
                        float[] fArr = new float[1];
                        fArr[r15] = 0.1f;
                        arrayList2.add(ObjectAnimator.ofFloat(vw1Var7, (Property<vw1, Float>) property, fArr));
                        vw1 vw1Var8 = this.W0;
                        float[] fArr2 = new float[1];
                        fArr2[r15] = 0.1f;
                        arrayList2.add(ObjectAnimator.ofFloat(vw1Var8, (Property<vw1, Float>) property2, fArr2));
                        vw1 vw1Var9 = this.W0;
                        float[] fArr3 = new float[1];
                        fArr3[r15] = 0.0f;
                        arrayList2.add(ObjectAnimator.ofFloat(vw1Var9, (Property<vw1, Float>) property3, fArr3));
                    }
                    if (cz1Var.getVisibility() == 0) {
                        float[] fArr4 = new float[1];
                        fArr4[r15] = 0.1f;
                        arrayList2.add(ObjectAnimator.ofFloat(cz1Var, (Property<cz1, Float>) property, fArr4));
                        float[] fArr5 = new float[1];
                        fArr5[r15] = 0.1f;
                        arrayList2.add(ObjectAnimator.ofFloat(cz1Var, (Property<cz1, Float>) property2, fArr5));
                        float[] fArr6 = new float[1];
                        fArr6[r15] = 0.0f;
                        arrayList2.add(ObjectAnimator.ofFloat(cz1Var, (Property<cz1, Float>) property3, fArr6));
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
                        this.j3.setInterpolator(t43.h);
                        this.j3.addListener(new w5((Object) this, (Object) str, (byte) 13));
                        this.j3.start();
                    }
                    imageView2 = imageView;
                    if (str == null) {
                    }
                    this.j3.playTogether(arrayList2);
                    this.j3.setDuration(220L);
                    this.j3.setInterpolator(t43.h);
                    this.j3.addListener(new w5((Object) this, (Object) str, (byte) 13));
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
            if (this.Y0 == null || !this.a1 || (!(this.p4 || (this.q4 && this.J2 == 2)) || pm.E || this.o9)) {
                if (getSendButtonInternal().getVisibility() == 0 || imageView4.getVisibility() == 0 || (((vw1Var3 = this.W0) != null && vw1Var3.getVisibility() == 0) || cz1Var.getVisibility() == 0)) {
                    if (!z6) {
                        cz1Var.setScaleX(0.1f);
                        cz1Var.setScaleY(0.1f);
                        cz1Var.setAlpha(0.0f);
                        setSlowModeButtonVisible(false);
                        getSendButtonInternal().setScaleX(0.1f);
                        getSendButtonInternal().setScaleY(0.1f);
                        getSendButtonInternal().setAlpha(0.0f);
                        getSendButtonInternal().setVisibility(8);
                        imageView4.setScaleX(0.1f);
                        imageView4.setScaleY(0.1f);
                        imageView4.setAlpha(0.0f);
                        imageView4.setVisibility(8);
                        vw1 vw1Var10 = this.W0;
                        if (vw1Var10 != null) {
                            vw1Var10.setScaleX(0.1f);
                            this.W0.setScaleY(0.1f);
                            this.W0.setAlpha(0.0f);
                            this.W0.setVisibility(8);
                        }
                        ax1Var.setScaleX(1.0f);
                        ax1Var.setScaleY(1.0f);
                        ax1Var.setAlpha(1.0f);
                        aVar2.setVisibility(0);
                        if (nveVar != null) {
                            if (getVisibility() == 0) {
                                this.R3.f1();
                            }
                            this.I = 1.0f;
                            A2();
                            nveVar.setScaleX(1.0f);
                            nveVar.setVisibility(0);
                            H2(1);
                        }
                        if (vw1Var4 != null) {
                            ViewPropertyAnimator viewPropertyAnimator3 = this.i2;
                            if (viewPropertyAnimator3 != null) {
                                viewPropertyAnimator3.cancel();
                                this.i2 = null;
                            }
                            this.n2 = 1.0f;
                            vw1Var4.setAlpha(1.0f);
                            vw1Var4.setScaleX(1.0f);
                            vw1Var4.setScaleY(1.0f);
                        }
                        this.D2 = false;
                        vy1 vy1Var3 = this.R3;
                        if (vy1Var3 != null && vy1Var3.e0()) {
                            i0();
                        }
                        if (this.B2 != null) {
                            vy1 vy1Var4 = this.R3;
                            if (vy1Var4 != null && vy1Var4.e0()) {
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
                        if (nveVar != null) {
                            if (nveVar.getVisibility() != 0) {
                                nveVar.setVisibility(0);
                                this.I = 0.0f;
                                A2();
                                nveVar.setScaleX(0.0f);
                            }
                            this.k3 = new AnimatorSet();
                            ArrayList arrayList3 = new ArrayList();
                            arrayList3.add(ObjectAnimator.ofFloat(nveVar, qw1Var, 1.0f));
                            arrayList3.add(ObjectAnimator.ofFloat(nveVar, (Property<nve, Float>) property, 1.0f));
                            wz1 wz1Var4 = this.e9;
                            if (wz1Var4 != null) {
                                wz1Var4.e(0, false, true);
                            }
                            if (vw1Var4 != null) {
                                ViewPropertyAnimator viewPropertyAnimator4 = this.i2;
                                if (viewPropertyAnimator4 != null) {
                                    viewPropertyAnimator4.cancel();
                                    this.i2 = null;
                                }
                                this.n2 = 1.0f;
                                arrayList3.add(ObjectAnimator.ofFloat(vw1Var4, (Property<vw1, Float>) property3, 1.0f));
                                arrayList3.add(ObjectAnimator.ofFloat(vw1Var4, (Property<vw1, Float>) property, 1.0f));
                                arrayList3.add(ObjectAnimator.ofFloat(vw1Var4, (Property<vw1, Float>) property2, 1.0f));
                            }
                            vy1 vy1Var5 = this.R3;
                            boolean z11 = vy1Var5 != null && vy1Var5.e0();
                            this.D2 = false;
                            if (z11) {
                                i0();
                            }
                            dx1 dx1Var3 = this.B2;
                            if (dx1Var3 != null) {
                                if (z11) {
                                    dx1Var3.setVisibility(0);
                                    this.B2.setTag(1);
                                    this.B2.setPivotX(pm.M(44.0f));
                                    arrayList3.add(ObjectAnimator.ofFloat(this.B2, (Property<dx1, Float>) property3, 1.0f));
                                    arrayList3.add(ObjectAnimator.ofFloat(this.B2, (Property<dx1, Float>) property, 1.0f));
                                    arrayList3.add(p(0.0f));
                                    ImageView imageView7 = this.A2;
                                    if (imageView7 != null && imageView7.getVisibility() == 0) {
                                        imageView7.setVisibility(8);
                                    }
                                } else {
                                    dx1Var3.setAlpha(1.0f);
                                    this.B2.setScaleX(1.0f);
                                    this.B2.setScaleY(1.0f);
                                    this.B2.setTranslationX(0.0f);
                                }
                            }
                            this.k3.playTogether(arrayList3);
                            this.k3.setDuration(100L);
                            this.k3.addListener(new pw1(this, (byte) 9));
                            this.k3.start();
                            H2(1);
                            if (getVisibility() == 0) {
                                this.R3.f1();
                            }
                        }
                        aVar2.setVisibility(0);
                        this.j3 = new AnimatorSet();
                        this.n3 = (byte) 2;
                        ArrayList arrayList4 = new ArrayList();
                        wu1 wu1Var = this.H3;
                        iqb g = wu1Var == null ? null : wu1Var.g();
                        t8d t8dVar = wu1Var == null ? this.O : wu1Var.z8;
                        if (g != null) {
                            if (!gd2.v(g)) {
                                if (!gd2.s(g)) {
                                }
                            }
                            f = 1.0f;
                        } else if (t8dVar != null) {
                            if (t8dVar.voice_messages_forbidden) {
                            }
                            f = 1.0f;
                        } else {
                            i2 = 1;
                            f = 1.0f;
                            float[] fArr13 = new float[i2];
                            fArr13[0] = 1.0f;
                            arrayList4.add(ObjectAnimator.ofFloat(ax1Var, (Property<ax1, Float>) property, fArr13));
                            float[] fArr14 = new float[i2];
                            fArr14[0] = 1.0f;
                            arrayList4.add(ObjectAnimator.ofFloat(ax1Var, (Property<ax1, Float>) property2, fArr14));
                            float[] fArr15 = new float[i2];
                            fArr15[0] = f;
                            arrayList4.add(ObjectAnimator.ofFloat(ax1Var, (Property<ax1, Float>) property3, fArr15));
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
                                vw1 vw1Var11 = this.W0;
                                if (vw1Var11 != null && vw1Var11.getVisibility() == 0) {
                                    vw1 vw1Var12 = this.W0;
                                    float[] fArr19 = new float[i2];
                                    fArr19[0] = 0.1f;
                                    arrayList4.add(ObjectAnimator.ofFloat(vw1Var12, (Property<vw1, Float>) property, fArr19));
                                    vw1 vw1Var13 = this.W0;
                                    float[] fArr20 = new float[i2];
                                    fArr20[0] = 0.1f;
                                    arrayList4.add(ObjectAnimator.ofFloat(vw1Var13, (Property<vw1, Float>) property2, fArr20));
                                    vw1 vw1Var14 = this.W0;
                                    float[] fArr21 = new float[i2];
                                    fArr21[0] = 0.0f;
                                    arrayList4.add(ObjectAnimator.ofFloat(vw1Var14, (Property<vw1, Float>) property3, fArr21));
                                } else if (cz1Var.getVisibility() == 0) {
                                    float[] fArr22 = new float[i2];
                                    fArr22[0] = 0.1f;
                                    arrayList4.add(ObjectAnimator.ofFloat(cz1Var, (Property<cz1, Float>) property, fArr22));
                                    float[] fArr23 = new float[i2];
                                    fArr23[0] = 0.1f;
                                    arrayList4.add(ObjectAnimator.ofFloat(cz1Var, (Property<cz1, Float>) property2, fArr23));
                                    float[] fArr24 = new float[i2];
                                    fArr24[0] = 0.0f;
                                    arrayList4.add(ObjectAnimator.ofFloat(cz1Var, (Property<cz1, Float>) property3, fArr24));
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
                            this.j3.addListener(new pw1(this, (byte) 10));
                            this.j3.start();
                        }
                        i2 = 1;
                        float[] fArr132 = new float[i2];
                        fArr132[0] = 1.0f;
                        arrayList4.add(ObjectAnimator.ofFloat(ax1Var, (Property<ax1, Float>) property, fArr132));
                        float[] fArr142 = new float[i2];
                        fArr142[0] = 1.0f;
                        arrayList4.add(ObjectAnimator.ofFloat(ax1Var, (Property<ax1, Float>) property2, fArr142));
                        float[] fArr152 = new float[i2];
                        fArr152[0] = f;
                        arrayList4.add(ObjectAnimator.ofFloat(ax1Var, (Property<ax1, Float>) property3, fArr152));
                        if (imageView4.getVisibility() != 0) {
                        }
                        this.j3.playTogether(arrayList4);
                        this.j3.setDuration(150L);
                        this.j3.addListener(new pw1(this, (byte) 10));
                        this.j3.start();
                    }
                }
            } else if (!z6) {
                cz1Var.setScaleX(0.1f);
                cz1Var.setScaleY(0.1f);
                cz1Var.setAlpha(0.0f);
                setSlowModeButtonVisible(false);
                getSendButtonInternal().setScaleX(0.1f);
                getSendButtonInternal().setScaleY(0.1f);
                getSendButtonInternal().setAlpha(0.0f);
                getSendButtonInternal().setVisibility(8);
                imageView4.setScaleX(0.1f);
                imageView4.setScaleY(0.1f);
                imageView4.setAlpha(0.0f);
                imageView4.setVisibility(8);
                ax1Var.setScaleX(0.1f);
                ax1Var.setScaleY(0.1f);
                ax1Var.setAlpha(0.0f);
                aVar2.setVisibility(8);
                c0();
                this.W0.setScaleX(1.0f);
                this.W0.setScaleY(1.0f);
                this.W0.setAlpha(1.0f);
                this.W0.setVisibility(0);
                if (nveVar != null) {
                    if (getVisibility() == 0) {
                        this.R3.f1();
                    }
                    nveVar.setVisibility(0);
                    H2(1);
                }
                this.D2 = false;
                vy1 vy1Var6 = this.R3;
                boolean z12 = vy1Var6 != null && vy1Var6.e0();
                if (z12) {
                    i0();
                }
                dx1 dx1Var4 = this.B2;
                if (dx1Var4 != null) {
                    if (z12) {
                        dx1Var4.setVisibility(0);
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
                if (nveVar != null && !this.o3) {
                    nveVar.setVisibility(0);
                    this.k3 = new AnimatorSet();
                    ArrayList arrayList5 = new ArrayList();
                    arrayList5.add(ObjectAnimator.ofFloat(nveVar, qw1Var, 1.0f));
                    arrayList5.add(ObjectAnimator.ofFloat(nveVar, (Property<nve, Float>) property, 1.0f));
                    wz1 wz1Var5 = this.e9;
                    if (wz1Var5 != null) {
                        wz1Var5.e(0, false, true);
                    }
                    if (vw1Var4 != null) {
                        ViewPropertyAnimator viewPropertyAnimator5 = this.i2;
                        if (viewPropertyAnimator5 != null) {
                            viewPropertyAnimator5.cancel();
                            this.i2 = null;
                        }
                        this.n2 = 1.0f;
                        arrayList5.add(ObjectAnimator.ofFloat(vw1Var4, (Property<vw1, Float>) property3, 1.0f));
                        arrayList5.add(ObjectAnimator.ofFloat(vw1Var4, (Property<vw1, Float>) property, 1.0f));
                        arrayList5.add(ObjectAnimator.ofFloat(vw1Var4, (Property<vw1, Float>) property2, 1.0f));
                    }
                    vy1 vy1Var7 = this.R3;
                    boolean z13 = vy1Var7 != null && vy1Var7.e0();
                    this.D2 = false;
                    if (z13) {
                        i0();
                    }
                    dx1 dx1Var5 = this.B2;
                    if (dx1Var5 != null) {
                        dx1Var5.setScaleY(1.0f);
                        dx1 dx1Var6 = this.B2;
                        if (z13) {
                            dx1Var6.setVisibility(0);
                            this.B2.setTag(1);
                            this.B2.setPivotX(pm.M(44.0f));
                            arrayList5.add(ObjectAnimator.ofFloat(this.B2, (Property<dx1, Float>) property3, 1.0f));
                            arrayList5.add(ObjectAnimator.ofFloat(this.B2, (Property<dx1, Float>) property, 1.0f));
                            arrayList5.add(p(0.0f));
                        } else {
                            dx1Var6.setAlpha(1.0f);
                            this.B2.setScaleX(1.0f);
                            this.B2.setTranslationX(0.0f);
                        }
                    }
                    this.k3.playTogether(arrayList5);
                    this.k3.setDuration(100L);
                    this.k3.addListener(new pw1(this, (byte) 7));
                    this.k3.start();
                    H2(1);
                    if (getVisibility() == 0) {
                        this.R3.f1();
                    }
                }
                c0();
                this.W0.setVisibility(0);
                this.j3 = new AnimatorSet();
                this.n3 = (byte) 4;
                ArrayList arrayList6 = new ArrayList();
                arrayList6.add(ObjectAnimator.ofFloat(this.W0, (Property<vw1, Float>) property, 1.0f));
                arrayList6.add(ObjectAnimator.ofFloat(this.W0, (Property<vw1, Float>) property2, 1.0f));
                arrayList6.add(ObjectAnimator.ofFloat(this.W0, (Property<vw1, Float>) property3, 1.0f));
                if (imageView4.getVisibility() == 0) {
                    arrayList6.add(ObjectAnimator.ofFloat(imageView4, (Property<ImageView, Float>) property, 0.1f));
                    arrayList6.add(ObjectAnimator.ofFloat(imageView4, (Property<ImageView, Float>) property2, 0.1f));
                    arrayList6.add(ObjectAnimator.ofFloat(imageView4, (Property<ImageView, Float>) property3, 0.0f));
                } else if (aVar2.getVisibility() == 0) {
                    arrayList6.add(ObjectAnimator.ofFloat(ax1Var, (Property<ax1, Float>) property, 0.1f));
                    arrayList6.add(ObjectAnimator.ofFloat(ax1Var, (Property<ax1, Float>) property2, 0.1f));
                    arrayList6.add(ObjectAnimator.ofFloat(ax1Var, (Property<ax1, Float>) property3, 0.0f));
                } else if (cz1Var.getVisibility() == 0) {
                    arrayList6.add(ObjectAnimator.ofFloat(cz1Var, (Property<cz1, Float>) property, 0.1f));
                    arrayList6.add(ObjectAnimator.ofFloat(cz1Var, (Property<cz1, Float>) property2, 0.1f));
                    arrayList6.add(ObjectAnimator.ofFloat(cz1Var, (Property<cz1, Float>) property3, 0.0f));
                } else {
                    arrayList6.add(ObjectAnimator.ofFloat(getSendButtonInternal(), (Property<View, Float>) property, 0.1f));
                    arrayList6.add(ObjectAnimator.ofFloat(getSendButtonInternal(), (Property<View, Float>) property2, 0.1f));
                    arrayList6.add(ObjectAnimator.ofFloat(getSendButtonInternal(), (Property<View, Float>) property3, 0.0f));
                }
                this.j3.playTogether(arrayList6);
                this.j3.setDuration(250L);
                this.j3.addListener(new pw1(this, (byte) 8));
                this.j3.start();
            }
        } else if (cz1Var.getVisibility() != 0) {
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
                if (nveVar != null) {
                    this.k3 = new AnimatorSet();
                    ArrayList arrayList7 = new ArrayList();
                    arrayList7.add(ObjectAnimator.ofFloat(nveVar, qw1Var, 0.0f));
                    arrayList7.add(ObjectAnimator.ofFloat(nveVar, (Property<nve, Float>) property, 0.5f));
                    this.D2 = false;
                    vy1 vy1Var8 = this.R3;
                    boolean z14 = vy1Var8 != null && vy1Var8.e0();
                    if (z14) {
                        i0();
                    }
                    wz1 wz1Var6 = this.e9;
                    if (wz1Var6 != null) {
                        wz1Var6.e(0, false, true);
                    }
                    if (vw1Var4 != null) {
                        this.n2 = 0.0f;
                        arrayList7.add(ObjectAnimator.ofFloat(vw1Var4, (Property<vw1, Float>) property3, 0.0f));
                        arrayList7.add(ObjectAnimator.ofFloat(vw1Var4, (Property<vw1, Float>) property, 0.5f));
                        arrayList7.add(ObjectAnimator.ofFloat(vw1Var4, (Property<vw1, Float>) property2, 0.5f));
                    }
                    dx1 dx1Var7 = this.B2;
                    if (dx1Var7 != null) {
                        dx1Var7.setScaleY(1.0f);
                        dx1 dx1Var8 = this.B2;
                        if (z14) {
                            dx1Var8.setVisibility(0);
                            this.B2.setTag(1);
                            this.B2.setPivotX(pm.M(44.0f));
                            arrayList7.add(p(0.0f));
                            arrayList7.add(ObjectAnimator.ofFloat(this.B2, (Property<dx1, Float>) property3, 1.0f));
                            arrayList7.add(ObjectAnimator.ofFloat(this.B2, (Property<dx1, Float>) property, 1.0f));
                        } else {
                            dx1Var8.setTranslationX(0.0f);
                            this.B2.setAlpha(1.0f);
                            this.B2.setScaleX(1.0f);
                        }
                    }
                    this.k3.playTogether(arrayList7);
                    this.k3.setDuration(100L);
                    this.k3.addListener(new pw1(this, (byte) 5));
                    this.k3.start();
                    H2(0);
                    if (this.R3 != null && getVisibility() == 0) {
                        this.R3.b0();
                    }
                    b3 = 5;
                }
                this.n3 = b3;
                this.j3 = new AnimatorSet();
                ArrayList arrayList8 = new ArrayList();
                if (aVar2.getVisibility() == 0) {
                    r152 = 0;
                    arrayList8.add(ObjectAnimator.ofFloat(ax1Var, (Property<ax1, Float>) property, 0.1f));
                    arrayList8.add(ObjectAnimator.ofFloat(ax1Var, (Property<ax1, Float>) property2, 0.1f));
                    arrayList8.add(ObjectAnimator.ofFloat(ax1Var, (Property<ax1, Float>) property3, 0.0f));
                } else {
                    r152 = 0;
                }
                vw1 vw1Var15 = this.W0;
                if (vw1Var15 != null && vw1Var15.getVisibility() == 0) {
                    vw1 vw1Var16 = this.W0;
                    float[] fArr28 = new float[1];
                    fArr28[r152] = 0.1f;
                    arrayList8.add(ObjectAnimator.ofFloat(vw1Var16, (Property<vw1, Float>) property, fArr28));
                    vw1 vw1Var17 = this.W0;
                    float[] fArr29 = new float[1];
                    fArr29[r152] = 0.1f;
                    arrayList8.add(ObjectAnimator.ofFloat(vw1Var17, (Property<vw1, Float>) property2, fArr29));
                    vw1 vw1Var18 = this.W0;
                    float[] fArr30 = new float[1];
                    fArr30[r152] = 0.0f;
                    arrayList8.add(ObjectAnimator.ofFloat(vw1Var18, (Property<vw1, Float>) property3, fArr30));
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
                arrayList8.add(ObjectAnimator.ofFloat(cz1Var, (Property<cz1, Float>) property, fArr34));
                float[] fArr35 = new float[1];
                fArr35[r152] = 1.0f;
                arrayList8.add(ObjectAnimator.ofFloat(cz1Var, (Property<cz1, Float>) property2, fArr35));
                float[] fArr36 = new float[1];
                fArr36[r152] = 1.0f;
                arrayList8.add(ObjectAnimator.ofFloat(cz1Var, (Property<cz1, Float>) property3, fArr36));
                setSlowModeButtonVisible(true);
                this.j3.playTogether(arrayList8);
                this.j3.setDuration(220L);
                this.j3.setInterpolator(t43.h);
                this.j3.addListener(new pw1(this, (byte) 6));
                this.j3.start();
            } else {
                cz1Var.setScaleX(1.0f);
                cz1Var.setScaleY(1.0f);
                cz1Var.setAlpha(1.0f);
                setSlowModeButtonVisible(true);
                ax1Var.setScaleX(0.1f);
                ax1Var.setScaleY(0.1f);
                ax1Var.setAlpha(0.0f);
                aVar2.setVisibility(8);
                getSendButtonInternal().setScaleX(0.1f);
                getSendButtonInternal().setScaleY(0.1f);
                getSendButtonInternal().setAlpha(0.0f);
                getSendButtonInternal().setVisibility(8);
                imageView4.setScaleX(0.1f);
                imageView4.setScaleY(0.1f);
                imageView4.setAlpha(0.0f);
                imageView4.setVisibility(8);
                vw1 vw1Var19 = this.W0;
                if (vw1Var19 == null || vw1Var19.getVisibility() != 0) {
                    i3 = 8;
                } else {
                    this.W0.setScaleX(0.1f);
                    this.W0.setScaleY(0.1f);
                    this.W0.setAlpha(0.0f);
                    i3 = 8;
                    this.W0.setVisibility(8);
                }
                if (nveVar != null) {
                    nveVar.setVisibility(i3);
                    if (this.R3 != null && getVisibility() == 0) {
                        this.R3.b0();
                    }
                    z4 = false;
                    H2(0);
                    wz1 wz1Var7 = this.e9;
                    if (wz1Var7 != null) {
                        wz1Var7.e(0, false, false);
                    }
                    if (vw1Var4 != null) {
                        this.n2 = 0.0f;
                        vw1Var4.setAlpha(0.0f);
                        vw1Var4.setScaleX(0.5f);
                        vw1Var4.setScaleY(0.5f);
                    }
                } else {
                    z4 = false;
                }
                this.D2 = z4;
                vy1 vy1Var9 = this.R3;
                boolean z15 = vy1Var9 != null && vy1Var9.e0();
                if (z15) {
                    i0();
                }
                dx1 dx1Var9 = this.B2;
                if (dx1Var9 != null) {
                    if (z15) {
                        dx1Var9.setVisibility(0);
                        this.B2.setTag(1);
                    }
                    this.B2.setTranslationX(0.0f);
                    this.B2.setAlpha(1.0f);
                    this.B2.setScaleX(1.0f);
                    this.B2.setScaleY(1.0f);
                }
            }
        }
        cx1Var = cx1Var2;
        z3 = false;
        if (this.n6) {
        }
    }

    public final void R0(boolean z) {
        S0(z, false, true);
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
    public final void R1(z77 z77Var, boolean z, boolean z2) {
        TLRPC.TL_replyKeyboardMarkup tL_replyKeyboardMarkup;
        ux1 ux1Var;
        z77 z77Var2 = this.L3;
        if (z77Var2 != null && z77Var2 == this.e3 && z77Var2 != z77Var) {
            this.O3 = z77Var;
            return;
        }
        z77 z77Var3 = this.e3;
        if (z77Var3 != null) {
            if (z77Var3 == z77Var) {
                return;
            }
        } else if (z77Var == null) {
            return;
        }
        if (this.z2 == null) {
            ky1 ky1Var = new ky1(this, this.G3, this.N4);
            this.z2 = ky1Var;
            ky1Var.setVisibility(8);
            this.b1 = false;
            this.z2.setDelegate(new gw1(this));
            this.f2.addView(this.z2);
        }
        this.e3 = z77Var;
        if (z77Var != null) {
            TLRPC.ReplyMarkup replyMarkup = z77Var.k.reply_markup;
            if (replyMarkup instanceof TLRPC.TL_replyKeyboardMarkup) {
                tL_replyKeyboardMarkup = (TLRPC.TL_replyKeyboardMarkup) replyMarkup;
                this.f3 = tL_replyKeyboardMarkup;
                ky1 ky1Var2 = this.z2;
                Point point = pm.q;
                ky1Var2.setPanelHeight(point.x <= point.y ? this.q3 : this.p3);
                if (this.f3 == null) {
                    SharedPreferences sharedPreferences = gg7.w1(this.U).d4;
                    if (this.e3 != this.L3 && z77Var != null) {
                        if (this.f3.single_use) {
                        }
                        if (!this.f3.is_persistent) {
                        }
                    }
                    boolean z3 = true;
                    boolean z4 = z ? z3 : false;
                    this.z2.setButtons(this.f3);
                    if (z4 && (((ux1Var = this.I0) == null || ux1Var.length() == 0) && !a1())) {
                        p2(1, 1, true, true);
                    }
                } else if (a1() && this.X2 == 1) {
                    if (z2) {
                        this.h4 = true;
                        w1();
                    } else {
                        p2(0, 1, true, true);
                    }
                }
                B2(true);
            }
        }
        tL_replyKeyboardMarkup = null;
        this.f3 = tL_replyKeyboardMarkup;
        ky1 ky1Var22 = this.z2;
        Point point2 = pm.q;
        ky1Var22.setPanelHeight(point2.x <= point2.y ? this.q3 : this.p3);
        if (this.f3 == null) {
        }
        B2(true);
    }

    public final void R2(boolean z, boolean z2) {
        iqb iqbVar;
        bnc bncVar;
        float f;
        float f2;
        float f3;
        ux1 ux1Var;
        sba sbaVar;
        sba sbaVar2;
        AnimatorSet animatorSet;
        rw1 rw1Var;
        if (this.R3 != null) {
            d0();
            if (this.o9) {
                bncVar = this.R3.t();
                iqbVar = null;
            } else {
                iqb O0 = gg7.w1(this.U).O0(Long.valueOf(-this.I3));
                lqb P0 = gg7.w1(this.U).P0(-this.I3);
                bnc bncVar2 = P0 != null ? P0.default_send_as : null;
                iqbVar = O0;
                bncVar = bncVar2;
            }
            if (bncVar == null && this.R3.L() != null && !this.R3.L().peers.isEmpty()) {
                bncVar = this.R3.L().peers.get(0).peer;
            }
            wu1 wu1Var = this.H3;
            boolean z3 = (z || bncVar == null || (this.R3.L() != null && this.R3.L().peers.size() <= 1) || Z0() || d1() || (((animatorSet = this.l3) != null && animatorSet.isRunning() && !this.b6) || (((rw1Var = this.i1) != null && rw1Var.getVisibility() == 0) || ((!this.o9 && ((gd2.V(iqbVar) && !gd2.k(iqbVar)) || gd2.p0(iqbVar))) || (wu1Var != null && wu1Var.k4 == 9))))) ? false : true;
            if (z3) {
                j0();
            }
            if (bncVar != null) {
                long j = bncVar.channel_id;
                int i = this.U;
                if (j != 0) {
                    iqb O02 = gg7.w1(i).O0(Long.valueOf(bncVar.channel_id));
                    if (O02 != null && (sbaVar2 = this.t0) != null) {
                        sbaVar2.setAvatar(O02);
                        this.t0.setContentDescription(rf6.a0(null, null, 2131754771, O02.title));
                    }
                } else {
                    s8d b2 = gg7.w1(i).b2(Long.valueOf(bncVar.user_id));
                    if (b2 != null && (sbaVar = this.t0) != null) {
                        sbaVar.setAvatar(b2);
                        this.t0.setContentDescription(rf6.a0(null, null, 2131754771, uv2.m(0, b2.first_name, b2.last_name)));
                    }
                }
            }
            sba sbaVar3 = this.t0;
            boolean z4 = sbaVar3 != null && sbaVar3.getVisibility() == 0;
            int M = pm.M(2.0f);
            float f4 = 1.0f;
            if (z3) {
                f = 0.0f;
            } else {
                f = 1.0f;
                f4 = 0.0f;
            }
            sba sbaVar4 = this.t0;
            if (sbaVar4 != null) {
                ViewGroup.MarginLayoutParams marginLayoutParams = (ViewGroup.MarginLayoutParams) sbaVar4.getLayoutParams();
                sba sbaVar5 = this.t0;
                if (z3) {
                    f3 = ((-sbaVar5.getLayoutParams().width) - marginLayoutParams.leftMargin) - M;
                    f2 = 0.0f;
                } else {
                    f2 = ((-sbaVar5.getLayoutParams().width) - marginLayoutParams.leftMargin) - M;
                    f3 = 0.0f;
                }
            } else {
                f2 = 0.0f;
                f3 = 0.0f;
            }
            if (z4 != z3) {
                sba sbaVar6 = this.t0;
                ValueAnimator valueAnimator = sbaVar6 == null ? null : (ValueAnimator) sbaVar6.getTag();
                if (valueAnimator != null) {
                    valueAnimator.cancel();
                    this.t0.setTag(null);
                }
                tw1 tw1Var = this.U0;
                if (!z3 && this.t0 != null && l0() && this.x3 && (ux1Var = this.I0) != null && z2) {
                    float translationX = this.I0.getTranslationX() + ux1Var.getLeft();
                    float translationX2 = tw1Var.getTranslationX() + tw1Var.getLeft();
                    this.t0.setVisibility(8);
                    this.t0.setTranslationX(0.0f);
                    this.t0.setAlpha(0.0f);
                    ux1 ux1Var2 = this.I0;
                    ux1Var2.getViewTreeObserver().addOnPreDrawListener(new iy1(this, ux1Var2, translationX, translationX2));
                    return;
                }
                if ((this.o9 || (wu1Var != null && wu1Var.k7() == 0 && wu1Var.l6)) && z2) {
                    ValueAnimator duration = ValueAnimator.ofFloat(0.0f, 1.0f).setDuration(150L);
                    sba sbaVar7 = this.t0;
                    if (sbaVar7 != null) {
                        sbaVar7.setTranslationX(f3);
                    }
                    this.K = f3;
                    J2();
                    float f5 = f2;
                    float f6 = f4;
                    float f7 = f3;
                    duration.addUpdateListener(new ov1(this, f7, f5, f, f6, (byte) 1));
                    duration.addListener(new jy1(this, z3, f, f7, f6, f5));
                    duration.start();
                    sba sbaVar8 = this.t0;
                    if (sbaVar8 != null) {
                        sbaVar8.setTag(duration);
                        return;
                    }
                    return;
                }
                float f8 = f4;
                boolean z5 = z3;
                float f9 = f2;
                if (z5) {
                    j0();
                }
                sba sbaVar9 = this.t0;
                if (sbaVar9 != null) {
                    sbaVar9.setVisibility(z5 ? 0 : 8);
                    this.t0.setTranslationX(f9);
                }
                float f10 = z5 ? f9 : 0.0f;
                tw1Var.setTranslationX(f10);
                this.K = f10;
                J2();
                sba sbaVar10 = this.t0;
                if (sbaVar10 != null) {
                    sbaVar10.setAlpha(f8);
                    this.t0.setTag(null);
                }
            }
        }
    }

    public final void S() {
        if (this.Y0 != null) {
            Point point = pm.q;
            int i = point.x > point.y ? this.q3 : this.p3;
            int M = ((((this.g2 - pm.m) - pm.n) - pm.M(6.0f)) - org.telegram.ui.ActionBar.a.getCurrentActionBarHeight()) - getHeight();
            if (this.J2 == 2) {
                M = Math.min(M, pm.M(175.0f) + i);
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
                qx1 qx1Var = this.l4;
                if (i2 > M) {
                    fw1 fw1Var = new fw1(this, b2);
                    this.Y0.setLayerType(2, null);
                    if (this.w) {
                        this.x = fw1Var;
                    } else {
                        AnimatorSet animatorSet2 = new AnimatorSet();
                        vbg vbgVar = this.d9;
                        int i3 = this.v4 - i;
                        if (vbgVar != null) {
                            animatorSet2.playTogether(ValueAnimator.ofInt(-i3), ValueAnimator.ofInt(-(this.v4 - i)));
                        } else {
                            animatorSet2.playTogether(ObjectAnimator.ofInt(this, qx1Var, -i3), ObjectAnimator.ofInt(this.Y0, qx1Var, -(this.v4 - i)));
                            ((ObjectAnimator) animatorSet2.getChildAnimations().get(0)).addUpdateListener(new nv1(this, (byte) 9));
                        }
                        animatorSet2.setDuration(300L);
                        animatorSet2.setInterpolator(t43.f);
                        animatorSet2.addListener(new w5((Object) this, (Object) fw1Var, (byte) 12));
                        this.t4 = animatorSet2;
                        animatorSet2.start();
                    }
                } else {
                    if (this.d9 == null) {
                        this.Y0.getLayoutParams().height = this.v4;
                    }
                    this.e2.requestLayout();
                    ux1 ux1Var = this.I0;
                    if (ux1Var != null) {
                        int selectionStart = ux1Var.getSelectionStart();
                        int selectionEnd = this.I0.getSelectionEnd();
                        ux1 ux1Var2 = this.I0;
                        ux1Var2.setText(ux1Var2.getText());
                        this.I0.setSelection(selectionStart, selectionEnd);
                    }
                    AnimatorSet animatorSet3 = new AnimatorSet();
                    vbg vbgVar2 = this.d9;
                    int i4 = this.v4 - i;
                    if (vbgVar2 != null) {
                        animatorSet3.playTogether(ValueAnimator.ofInt(-i4), ValueAnimator.ofInt(-(this.v4 - i)));
                    } else {
                        animatorSet3.playTogether(ObjectAnimator.ofInt(this, qx1Var, -i4), ObjectAnimator.ofInt(this.Y0, qx1Var, -(this.v4 - i)));
                        ((ObjectAnimator) animatorSet3.getChildAnimations().get(0)).addUpdateListener(new nv1(this, (byte) 10));
                    }
                    animatorSet3.setDuration(300L);
                    animatorSet3.setInterpolator(t43.f);
                    animatorSet3.addListener(new pw1(this, b));
                    this.t4 = animatorSet3;
                    this.Y0.setLayerType(2, null);
                    animatorSet3.start();
                }
                vbg vbgVar3 = this.d9;
                if (vbgVar3 != null) {
                    ((ybg) vbgVar3).h(M);
                }
            }
        }
    }

    public final boolean S0(boolean z, boolean z2, boolean z3) {
        TLRPC.TL_replyKeyboardMarkup tL_replyKeyboardMarkup;
        if (a1()) {
            if (this.X2 == 1 && (tL_replyKeyboardMarkup = this.f3) != null && z && this.e3 != null) {
                if (!tL_replyKeyboardMarkup.is_persistent) {
                    gg7.w1(this.U).d4.edit().putInt("closed_botkeyboard_" + getTopicKeyString(), this.e3.j1()).apply();
                }
            }
            if ((z && this.J2 != 0) || z2) {
                g2(0, true);
                ny1 ny1Var = this.Y0;
                if (ny1Var != null) {
                    ny1Var.r(true);
                }
                ux1 ux1Var = this.I0;
                if (ux1Var != null) {
                    ux1Var.requestFocus();
                }
                h2(false, true, false, true);
                if (this.q4) {
                    R(true);
                    return true;
                }
            } else {
                if (this.J2 == 0) {
                    if (this.r4) {
                        h2(false, true, false, true);
                        return true;
                    }
                    p2(0, 0, true, z3 && !z);
                    return true;
                }
                g2(0, false);
                this.Y0.r(false);
                ux1 ux1Var2 = this.I0;
                if (ux1Var2 != null) {
                    ux1Var2.requestFocus();
                }
            }
            return true;
        }
        return false;
    }

    public final void S1(z77 z77Var, String str, boolean z, boolean z2) {
        ux1 ux1Var;
        fba d;
        String str2;
        if (str == null || getVisibility() != 0 || (ux1Var = this.I0) == null) {
            return;
        }
        r16 = null;
        s8d s8dVar = null;
        if (!z) {
            if (this.K0 > 0 && !e()) {
                vy1 vy1Var = this.R3;
                if (vy1Var != null) {
                    cz1 cz1Var = this.J0;
                    vy1Var.H0(cz1Var, ((kpa) cz1Var.c).getText(), true);
                    return;
                }
                return;
            }
            s8d b2 = (z77Var == null || !nth.y(this.I3)) ? null : gg7.w1(this.V.a).b2(Long.valueOf(z77Var.k.from_id.user_id));
            if ((this.g3 != 1 || z2) && b2 != null && b2.bot && !str.contains("@")) {
                Locale locale = Locale.US;
                d = fba.d(zo6.o(str, "@", iif.p(b2)), this.I3, this.L3, getThreadMessage(), null, false, null, null, null, true, 0, 0, null, false);
            } else {
                d = fba.d(str, this.I3, this.L3, getThreadMessage(), null, false, null, null, null, true, 0, 0, null, false);
            }
            wu1 wu1Var = this.H3;
            d.K = wu1Var != null ? wu1Var.h7() : null;
            d.Q = this.G8;
            this.G8 = 0L;
            this.N0.setEffect(0L);
            v(d);
            hba.B(this.U).q0(d);
            return;
        }
        String obj = ux1Var.getText().toString();
        if (z77Var != null && nth.y(this.I3)) {
            s8dVar = gg7.w1(this.V.a).b2(Long.valueOf(z77Var.k.from_id.user_id));
        }
        s8d s8dVar2 = s8dVar;
        if ((this.g3 != 1 || z2) && s8dVar2 != null && s8dVar2.bot && !str.contains("@")) {
            Locale locale2 = Locale.US;
            str2 = zo6.o(str, "@", iif.p(s8dVar2)) + " " + obj.replaceFirst("^/[a-zA-Z@\\d_]{1,255}(\\s|$)", "");
        } else {
            StringBuilder l = c50.l(str, " ");
            l.append(obj.replaceFirst("^/[a-zA-Z@\\d_]{1,255}(\\s|$)", ""));
            str2 = l.toString();
        }
        this.J3 = true;
        this.I0.setText(str2);
        ux1 ux1Var2 = this.I0;
        ux1Var2.setSelection(ux1Var2.getText().length());
        this.J3 = false;
        vy1 vy1Var2 = this.R3;
        if (vy1Var2 != null) {
            vy1Var2.w0(this.I0.getText(), true, false);
        }
        if (this.r3 || this.X2 != -1) {
            return;
        }
        v1();
    }

    public final void S2() {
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
            H2(this.t7);
        }
        if (this.o9) {
            Z();
            boolean x = x();
            int i = this.U;
            if (x) {
                int[] iArr = gg7.w1(i).Z3;
                b = (iArr == null || iArr.length <= 2) ? 400 : iArr[2];
            } else {
                b = pj5.b(i, (int) starsPrice, 1);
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
                        this.f0.setTextColor(M0(i2 < 0 ? ave.j7 : ave.s6));
                        return;
                    }
                }
                NumberTextView numberTextView2 = this.f0;
                if (numberTextView2 != null) {
                    numberTextView2.animate().alpha(0.0f).scaleX(0.5f).scaleY(0.5f).setDuration(100L).setListener(new pw1(this, (byte) 3));
                }
            }
        }
    }

    public final void T() {
        this.k9 = E(true);
        t0();
        float E = E(false);
        if (this.j9 != E) {
            this.j9 = E;
            m1(E);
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
    public final void T0(boolean z) {
        ArrayList arrayList;
        int i;
        ux1 ux1Var;
        ArrayList arrayList2;
        AnimatorSet animatorSet;
        AnimatorSet animatorSet2;
        sq0 sq0Var;
        char c;
        AnimatorSet animatorSet3 = this.m3;
        if (animatorSet3 == null || !animatorSet3.isRunning()) {
            this.q7 = true;
            if (this.M1) {
                c2(true);
            }
            this.U3 = null;
            this.T3 = null;
            this.V3 = null;
            this.W3 = null;
            fx1 fx1Var = this.j1;
            if (fx1Var != null) {
                fx1Var.a(true);
            }
            ax1 ax1Var = this.f1;
            if (ax1Var != null) {
                ax1Var.setVisibility(0);
            }
            qw1 qw1Var = this.U4;
            qw1 qw1Var2 = this.Q4;
            qw1 qw1Var3 = this.S4;
            Property property = View.SCALE_Y;
            Property property2 = View.SCALE_X;
            tw1 tw1Var = this.U0;
            Property property3 = View.ALPHA;
            vw1 vw1Var = this.j2;
            if (z) {
                if (vw1Var != null) {
                    this.n2 = 0.0f;
                    vw1Var.setAlpha(0.0f);
                    vw1Var.setScaleX(0.0f);
                    vw1Var.setScaleY(0.0f);
                }
                this.n = 0.0f;
                this.h = 0.0f;
                F2();
                this.m3 = new AnimatorSet();
                ArrayList arrayList3 = new ArrayList();
                arrayList3.add(ObjectAnimator.ofFloat(tw1Var, qw1Var3, this.E0 ? 0.5f : 1.0f));
                arrayList3.add(ObjectAnimator.ofFloat(tw1Var, qw1Var2, 1.0f));
                arrayList3.add(ObjectAnimator.ofFloat(this.k1, (Property<d79, Float>) property3, 0.0f));
                arrayList3.add(ObjectAnimator.ofFloat(this.k1, (Property<d79, Float>) property2, 0.0f));
                arrayList3.add(ObjectAnimator.ofFloat(this.k1, (Property<d79, Float>) property, 0.0f));
                arrayList3.add(ObjectAnimator.ofFloat(this.i1, (Property<rw1, Float>) property3, 0.0f));
                if (vw1Var != null) {
                    ViewPropertyAnimator viewPropertyAnimator = this.i2;
                    if (viewPropertyAnimator != null) {
                        viewPropertyAnimator.cancel();
                        this.i2 = null;
                    }
                    this.n2 = 1.0f;
                    arrayList3.add(ObjectAnimator.ofFloat(vw1Var, (Property<vw1, Float>) property3, 1.0f));
                    arrayList3.add(ObjectAnimator.ofFloat(vw1Var, (Property<vw1, Float>) property2, 1.0f));
                    arrayList3.add(ObjectAnimator.ofFloat(vw1Var, (Property<vw1, Float>) property, 1.0f));
                }
                arrayList3.add(ObjectAnimator.ofFloat(this.I0, (Property<ux1, Float>) property3, 1.0f));
                arrayList3.add(ObjectAnimator.ofFloat(this.I0, qw1Var, 0.0f));
                l lVar = this.G2;
                if (lVar != null) {
                    arrayList3.add(ObjectAnimator.ofFloat(lVar, (Property<l, Float>) property3, 0.0f));
                    this.G2.h();
                }
                this.m3.playTogether(arrayList3);
                sq0 sq0Var2 = this.p0;
                if (sq0Var2 != null) {
                    sq0Var2.setAlpha(0.0f);
                    this.p0.setScaleY(0.0f);
                    this.p0.setScaleX(0.0f);
                    this.m3.playTogether(ObjectAnimator.ofFloat(this.p0, (Property<sq0, Float>) property3, 1.0f), ObjectAnimator.ofFloat(this.p0, (Property<sq0, Float>) property2, 1.0f), ObjectAnimator.ofFloat(this.p0, (Property<sq0, Float>) property, 1.0f));
                }
                this.m3.setDuration(150L);
                this.m3.addListener(new pw1(this, (byte) 4));
            } else {
                boolean z2 = this.C5;
                d79 d79Var = this.k1;
                if (d79Var != null && !z2) {
                    d79Var.d();
                }
                AnimatorSet animatorSet4 = new AnimatorSet();
                ArrayList arrayList4 = new ArrayList();
                boolean z3 = this.g1;
                long j = 600;
                Property property4 = View.TRANSLATION_X;
                if (z3) {
                    arrayList4.add(ObjectAnimator.ofFloat(this.j1, (Property<fx1, Float>) property3, 0.0f));
                    arrayList4.add(ObjectAnimator.ofFloat(this.j1, (Property<fx1, Float>) property4, -pm.M(20.0f)));
                    arrayList4.add(ObjectAnimator.ofFloat(this.I0, qw1Var, 0.0f));
                    l lVar2 = this.G2;
                    if (lVar2 != null) {
                        arrayList4.add(ObjectAnimator.ofFloat(lVar2, (Property<l, Float>) property3, 0.0f));
                        this.G2.h();
                    }
                    animatorSet4.playTogether(arrayList4);
                    float f = this.s;
                    ux1 ux1Var2 = this.I0;
                    if (f == 1.0f) {
                        animatorSet4.playTogether(ObjectAnimator.ofFloat(ux1Var2, (Property<ux1, Float>) property3, 1.0f));
                    } else {
                        ObjectAnimator ofFloat = ObjectAnimator.ofFloat(ux1Var2, (Property<ux1, Float>) property3, 1.0f);
                        ofFloat.setStartDelay(750L);
                        ofFloat.setDuration(200L);
                        animatorSet4.playTogether(ofFloat);
                    }
                } else {
                    ux1 ux1Var3 = this.I0;
                    if (ux1Var3 == null || this.s != 1.0f || z2) {
                        this.K = 0.0f;
                        J2();
                        if (z2 && (ux1Var = this.I0) != null) {
                            ux1Var.setAlpha(0.0f);
                        }
                        ObjectAnimator ofFloat2 = ObjectAnimator.ofFloat(this.I0, (Property<ux1, Float>) property3, 1.0f);
                        arrayList = arrayList4;
                        ofFloat2.setStartDelay(z2 ? 600L : 750L);
                        ofFloat2.setDuration(z2 ? 360L : 200L);
                        if (z2) {
                            ofFloat2.setInterpolator(t43.g);
                        }
                        i = 1;
                        animatorSet4.playTogether(ofFloat2);
                    } else {
                        ux1Var3.setAlpha(1.0f);
                        this.K = 0.0f;
                        J2();
                        arrayList = arrayList4;
                        i = 1;
                    }
                    if (z2) {
                        arrayList2 = arrayList;
                    } else {
                        ma9 ma9Var = this.l1;
                        float[] fArr = new float[i];
                        fArr[0] = 0.0f;
                        ObjectAnimator ofFloat3 = ObjectAnimator.ofFloat(ma9Var, (Property<ma9, Float>) property3, fArr);
                        arrayList2 = arrayList;
                        arrayList2.add(ofFloat3);
                        ma9 ma9Var2 = this.l1;
                        float[] fArr2 = new float[i];
                        fArr2[0] = -pm.M(20.0f);
                        arrayList2.add(ObjectAnimator.ofFloat(ma9Var2, (Property<ma9, Float>) property4, fArr2));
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
                    if (vw1Var != null) {
                        ViewPropertyAnimator viewPropertyAnimator2 = this.i2;
                        if (viewPropertyAnimator2 != null) {
                            viewPropertyAnimator2.cancel();
                            this.i2 = null;
                        }
                        this.n2 = 0.0f;
                        vw1Var.setAlpha(0.0f);
                    }
                    A2();
                    pm.i3(new jv1(this, (byte) 8), 260L);
                } else if (vw1Var != null) {
                    ViewPropertyAnimator viewPropertyAnimator3 = this.i2;
                    if (viewPropertyAnimator3 != null) {
                        viewPropertyAnimator3.cancel();
                        this.i2 = null;
                    }
                    this.n2 = 0.0f;
                    vw1Var.setAlpha(0.0f);
                    vw1Var.setScaleX(0.0f);
                    vw1Var.setScaleY(0.0f);
                    animatorSet = new AnimatorSet();
                    this.n2 = 1.0f;
                    animatorSet.playTogether(ObjectAnimator.ofFloat(vw1Var, (Property<vw1, Float>) property3, 1.0f), ObjectAnimator.ofFloat(vw1Var, (Property<vw1, Float>) property2, 1.0f), ObjectAnimator.ofFloat(vw1Var, (Property<vw1, Float>) property, 1.0f));
                    animatorSet.setDuration(150L);
                    this.n = 0.0f;
                    this.h = !z2 ? 0.6f : 0.0f;
                    F2();
                    AnimatorSet animatorSet5 = new AnimatorSet();
                    float f2 = z2 ? 0.6f : 0.0f;
                    animatorSet2 = animatorSet;
                    animatorSet5.playTogether(ObjectAnimator.ofFloat(this.k1, (Property<d79, Float>) property3, 0.0f), ObjectAnimator.ofFloat(this.k1, (Property<d79, Float>) property2, f2), ObjectAnimator.ofFloat(this.k1, (Property<d79, Float>) property, f2), ObjectAnimator.ofFloat(tw1Var, qw1Var3, !this.E0 ? 0.5f : 1.0f), ObjectAnimator.ofFloat(tw1Var, qw1Var2, 1.0f));
                    sq0Var = this.p0;
                    if (sq0Var != null) {
                        sq0Var.setAlpha(0.0f);
                        this.p0.setScaleY(0.0f);
                        this.p0.setScaleX(0.0f);
                        animatorSet5.playTogether(ObjectAnimator.ofFloat(this.p0, (Property<sq0, Float>) property3, 1.0f), ObjectAnimator.ofFloat(this.p0, (Property<sq0, Float>) property2, 1.0f), ObjectAnimator.ofFloat(this.p0, (Property<sq0, Float>) property, 1.0f));
                    }
                    animatorSet5.setDuration(!z2 ? 260L : 150L);
                    if (z2) {
                        animatorSet5.setInterpolator(t43.g);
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
                F2();
                AnimatorSet animatorSet52 = new AnimatorSet();
                if (z2) {
                }
                animatorSet2 = animatorSet;
                animatorSet52.playTogether(ObjectAnimator.ofFloat(this.k1, (Property<d79, Float>) property3, 0.0f), ObjectAnimator.ofFloat(this.k1, (Property<d79, Float>) property2, f2), ObjectAnimator.ofFloat(this.k1, (Property<d79, Float>) property, f2), ObjectAnimator.ofFloat(tw1Var, qw1Var3, !this.E0 ? 0.5f : 1.0f), ObjectAnimator.ofFloat(tw1Var, qw1Var2, 1.0f));
                sq0Var = this.p0;
                if (sq0Var != null) {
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

    public final void T1(int i, long j) {
        this.I3 = j;
        pm.h3(new fw1(this, (byte) 4));
        if (this.U != i) {
            this.C4.e();
            ws7 f = ws7.f(this.U);
            int i2 = ws7.n2;
            f.n(this, i2);
            ws7 f2 = ws7.f(this.U);
            int i3 = ws7.q2;
            f2.n(this, i3);
            ws7 f3 = ws7.f(this.U);
            int i4 = ws7.r2;
            f3.n(this, i4);
            ws7 f4 = ws7.f(this.U);
            int i5 = ws7.o2;
            f4.n(this, i5);
            ws7 f5 = ws7.f(this.U);
            int i6 = ws7.d6;
            f5.n(this, i6);
            ws7 f6 = ws7.f(this.U);
            int i7 = ws7.g4;
            f6.n(this, i7);
            ws7 f7 = ws7.f(this.U);
            int i8 = ws7.p2;
            f7.n(this, i8);
            ws7 f8 = ws7.f(this.U);
            int i9 = ws7.m2;
            f8.n(this, i9);
            ws7 f9 = ws7.f(this.U);
            int i10 = ws7.s;
            f9.n(this, i10);
            ws7 f10 = ws7.f(this.U);
            int i11 = ws7.t2;
            f10.n(this, i11);
            ws7 f11 = ws7.f(this.U);
            int i12 = ws7.v2;
            f11.n(this, i12);
            ws7 f12 = ws7.f(this.U);
            int i13 = ws7.g2;
            f12.n(this, i13);
            ws7 f13 = ws7.f(this.U);
            int i14 = ws7.B0;
            f13.n(this, i14);
            ws7 f14 = ws7.f(this.U);
            int i15 = ws7.K;
            f14.n(this, i15);
            ws7 f15 = ws7.f(this.U);
            int i16 = ws7.p1;
            f15.n(this, i16);
            ws7 f16 = ws7.f(this.U);
            int i17 = ws7.u2;
            f16.n(this, i17);
            ws7 f17 = ws7.f(this.U);
            int i18 = ws7.U2;
            f17.n(this, i18);
            ws7 f18 = ws7.f(this.U);
            int i19 = ws7.b3;
            f18.n(this, i19);
            ws7 f19 = ws7.f(this.U);
            int i20 = ws7.o5;
            f19.n(this, i20);
            ws7 f20 = ws7.f(this.U);
            int i21 = ws7.W3;
            f20.n(this, i21);
            this.U = i;
            this.V = l5.a(i);
            ws7.f(this.U).b(this, i2);
            ws7.f(this.U).b(this, i3);
            ws7.f(this.U).b(this, i4);
            ws7.f(this.U).b(this, i5);
            ws7.f(this.U).b(this, i6);
            ws7.f(this.U).b(this, i7);
            ws7.f(this.U).b(this, i8);
            ws7.f(this.U).b(this, i9);
            ws7.f(this.U).b(this, i10);
            ws7.f(this.U).b(this, i11);
            ws7.f(this.U).b(this, i12);
            ws7.f(this.U).b(this, i13);
            ws7.f(this.U).b(this, i14);
            ws7.f(this.U).b(this, i15);
            ws7.f(this.U).b(this, i16);
            ws7.f(this.U).b(this, i17);
            ws7.f(this.U).b(this, i18);
            ws7.f(this.U).b(this, i19);
            ws7.f(this.U).b(this, i20);
            ws7.f(this.U).b(this, i21);
        }
        this.D0 = true;
        if (nth.y(this.I3)) {
            this.D0 = gd2.q(gg7.w1(this.V.a).O0(Long.valueOf(-this.I3)));
        }
        O2(false);
        I2(false);
        x2();
        O();
        K();
        G2(false);
        if (this.I0 != null) {
            wu1 wu1Var = this.H3;
            Q2(wu1Var != null && wu1Var.getFragmentBeginToShow());
        }
    }

    /* JADX WARN: Code restructure failed: missing block: B:12:0x0056, code lost:
    
        if (((java.lang.Integer) hba.B(r9.U).f.g(r9.I3, 0)).intValue() > 0) goto L15;
     */
    /* JADX WARN: Removed duplicated region for block: B:23:0x00a4 A[ADDED_TO_REGION] */
    /* JADX WARN: Removed duplicated region for block: B:30:0x00df  */
    /* JADX WARN: Removed duplicated region for block: B:33:? A[RETURN, SYNTHETIC] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void T2() {
        int i;
        int currentTime = ConnectionsManager.getInstance(this.U).getCurrentTime();
        pm.r(this.L0);
        this.L0 = null;
        lqb lqbVar = this.V2;
        if (lqbVar != null && lqbVar.slowmode_seconds != 0 && lqbVar.slowmode_next_send_date <= currentTime) {
            boolean z = ((Integer) hba.B(this.U).h.g(this.I3, 0)).intValue() > 0;
            if (!z) {
            }
            if (!gd2.N(gg7.w1(this.V.a).O0(Long.valueOf(this.V2.id))) && !gd2.i0(this.V2)) {
                i = this.V2.slowmode_seconds;
                this.K0 = z ? ConnectionsManager.DEFAULT_DATACENTER_ID : 2147483646;
                if (this.K0 != 0 || i <= 0) {
                    this.K0 = 0;
                } else {
                    String i0 = pm.i0(Math.max(1, i), false);
                    cz1 cz1Var = this.J0;
                    ((kpa) cz1Var.c).l(i0, false);
                    cz1Var.invalidate();
                    vy1 vy1Var = this.R3;
                    if (vy1Var != null) {
                        vy1Var.H0(cz1Var, ((kpa) cz1Var.c).getText(), false);
                    }
                    fw1 fw1Var = new fw1(this, (byte) 2);
                    this.L0 = fw1Var;
                    pm.i3(fw1Var, 100L);
                }
                if (e()) {
                    R(true);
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
                gg7.w1(this.V.a).h3(0, this.V2.id, true);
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

    public final void U() {
        float f = this.g9.e;
        if (this.y2 != null) {
            float measuredHeight = getMeasuredHeight() - this.f9.f;
            this.y2.setTranslationY(measuredHeight - (r4.getMeasuredHeight() * f));
            this.y2.setVisibility(f > 0.0f ? 0 : 8);
        }
        boolean z = f > 0.0f;
        if (this.h7 != z) {
            rw1 rw1Var = this.r2;
            FrameLayout.LayoutParams layoutParams = (FrameLayout.LayoutParams) rw1Var.getLayoutParams();
            int i = z ? this.y2.getLayoutParams().height : 0;
            layoutParams.topMargin = i;
            layoutParams.topMargin = pm.M(9.0f) + i;
            rw1Var.setLayoutParams(layoutParams);
            this.h7 = z;
            setMinimumHeight(pm.M(44.0f) + (z ? this.y2.getLayoutParams().height : 0));
            if (this.r4) {
                if (this.J2 == 0) {
                    h2(false, true, false, true);
                } else {
                    S();
                }
            }
        }
    }

    public final void U0() {
        H1();
        this.U3 = null;
        this.T3 = null;
        this.V3 = null;
        this.W3 = null;
        fx1 fx1Var = this.j1;
        if (fx1Var != null) {
            fx1Var.a(true);
        }
        ma9 ma9Var = this.l1;
        if (ma9Var != null) {
            ma9Var.setAlpha(1.0f);
            this.l1.setTranslationX(0.0f);
        }
        fx1 fx1Var2 = this.j1;
        if (fx1Var2 != null) {
            fx1Var2.setAlpha(1.0f);
            this.j1.setTranslationX(0.0f);
        }
        ux1 ux1Var = this.I0;
        if (ux1Var != null) {
            ux1Var.setAlpha(1.0f);
            this.K = 0.0f;
            J2();
            this.I0.requestFocus();
        }
        rw1 rw1Var = this.i1;
        if (rw1Var != null) {
            rw1Var.setVisibility(8);
        }
        e1();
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
    public final void U1(z77 z77Var, u77 u77Var, boolean z) {
        float f;
        float f2;
        int i;
        rw1 rw1Var;
        CharSequence charSequence;
        CharSequence charSequence2;
        int i2;
        ux1 ux1Var;
        ux1 ux1Var2;
        rw1 rw1Var2;
        boolean z2;
        dx1 dx1Var;
        if (this.T3 == null && this.W3 == null && this.R2 != z77Var) {
            d0();
            byte b = 1;
            boolean z3 = this.R2 != null;
            this.R2 = z77Var;
            this.S2 = z;
            rw1 rw1Var3 = this.s2;
            nve nveVar = this.h2;
            ImageView imageView = this.T0;
            vw1 vw1Var = this.j2;
            a aVar = this.d1;
            if (z77Var != null) {
                this.F8 = u77Var != null ? u77Var.j : z77Var.k.invert_media;
                a0(false);
                this.x2.setOnClickListener(new rv1(this, (byte) 21));
                if (this.R2.F5()) {
                    long j = this.o5;
                    if (j > 0) {
                        this.x2.i(1, j, true);
                        this.x2.setLayoutParams(g2i.e(44, 44, 85));
                        this.x2.requestLayout();
                        rw1Var = rw1Var3;
                        this.x2.setOnLongClickListener(new r(this, z77Var, u77Var, b));
                        this.x2.setVisibility(0);
                        this.x2.setScaleX(0.1f);
                        this.x2.setScaleY(0.1f);
                        this.x2.setAlpha(0.0f);
                        this.x2.animate().alpha(1.0f).scaleX(1.0f).scaleY(1.0f).setDuration(150L).setInterpolator(t43.f).start();
                        l5 l5Var = this.V;
                        if (z) {
                            this.g0 = gg7.w1(l5Var.a).x1();
                            charSequence = this.R2.v;
                        } else {
                            this.g0 = gg7.w1(l5Var.a).J0();
                            charSequence = this.R2.z;
                        }
                        if (charSequence == null) {
                            ux1 ux1Var3 = this.I0;
                            TextPaint paint = ux1Var3 != null ? ux1Var3.getPaint() : null;
                            if (paint == null) {
                                paint = new TextPaint();
                                paint.setTextSize(pm.M(18.0f));
                            }
                            charSequence2 = s(this.R2.k.entities, charSequence, paint.getFontMetricsInt());
                        } else {
                            charSequence2 = "";
                        }
                        if (this.N2 == null && !z3) {
                            ux1 ux1Var4 = this.I0;
                            this.N2 = (ux1Var4 != null || ux1Var4.length() <= 0) ? null : this.I0.getText();
                            this.O2 = this.Q3;
                        }
                        z77 z77Var2 = this.R2;
                        mfc mfcVar = z77Var2.k.media;
                        this.Q3 = ((mfcVar instanceof ogc) || !mfcVar.manual) && ((i2 = z77Var2.D) == 0 || i2 == 19);
                        if (this.r3) {
                            xi1 xi1Var = new xi1(this, charSequence2, (byte) 29);
                            this.d0 = xi1Var;
                            pm.i3(xi1Var, 200L);
                        } else {
                            xi1 xi1Var2 = this.d0;
                            if (xi1Var2 != null) {
                                pm.r(xi1Var2);
                                this.d0 = null;
                            }
                            setFieldText(charSequence2);
                        }
                        ux1Var = this.I0;
                        if (ux1Var != null) {
                            ux1Var.requestFocus();
                        }
                        v1();
                        ux1Var2 = this.I0;
                        if (ux1Var2 != null) {
                            FrameLayout.LayoutParams layoutParams = (FrameLayout.LayoutParams) ux1Var2.getLayoutParams();
                            layoutParams.rightMargin = pm.M(4.0f);
                            this.I0.setLayoutParams(layoutParams);
                        }
                        rw1Var2 = this.i1;
                        if (rw1Var2 == null) {
                            FrameLayout.LayoutParams layoutParams2 = (FrameLayout.LayoutParams) rw1Var2.getLayoutParams();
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
                        nveVar.setVisibility(8);
                        if (vw1Var != null) {
                            this.n2 = 0.0f;
                            vw1Var.setAlpha(0.0f);
                            vw1Var.setScaleX(0.5f);
                            vw1Var.setScaleY(0.5f);
                        }
                        rw1Var.setVisibility(8);
                        dx1Var = this.B2;
                        if (dx1Var != null) {
                            dx1Var.setVisibility(8);
                        }
                    }
                }
                rw1Var = rw1Var3;
                this.x2.i(1, 0L, true);
                this.x2.setLayoutParams(g2i.e(44, 44, 85));
                this.x2.requestLayout();
                this.x2.setOnLongClickListener(new r(this, z77Var, u77Var, b));
                this.x2.setVisibility(0);
                this.x2.setScaleX(0.1f);
                this.x2.setScaleY(0.1f);
                this.x2.setAlpha(0.0f);
                this.x2.animate().alpha(1.0f).scaleX(1.0f).scaleY(1.0f).setDuration(150L).setInterpolator(t43.f).start();
                l5 l5Var2 = this.V;
                if (z) {
                }
                if (charSequence == null) {
                }
                if (this.N2 == null) {
                    ux1 ux1Var42 = this.I0;
                    this.N2 = (ux1Var42 != null || ux1Var42.length() <= 0) ? null : this.I0.getText();
                    this.O2 = this.Q3;
                }
                z77 z77Var22 = this.R2;
                mfc mfcVar2 = z77Var22.k.media;
                this.Q3 = ((mfcVar2 instanceof ogc) || !mfcVar2.manual) && ((i2 = z77Var22.D) == 0 || i2 == 19);
                if (this.r3) {
                }
                ux1Var = this.I0;
                if (ux1Var != null) {
                }
                v1();
                ux1Var2 = this.I0;
                if (ux1Var2 != null) {
                }
                rw1Var2 = this.i1;
                if (rw1Var2 == null) {
                }
                getSendButtonInternal().setVisibility(8);
                setSlowModeButtonVisible(z2);
                imageView.setVisibility(8);
                aVar.setVisibility(8);
                nveVar.setVisibility(8);
                if (vw1Var != null) {
                }
                rw1Var.setVisibility(8);
                dx1Var = this.B2;
                if (dx1Var != null) {
                }
            } else {
                xi1 xi1Var3 = this.d0;
                if (xi1Var3 != null) {
                    pm.r(xi1Var3);
                    this.d0 = null;
                }
                cx1 cx1Var = this.x2;
                if (cx1Var != null) {
                    cx1Var.setVisibility(8);
                }
                this.g0 = -1;
                this.R3.u();
                rw1Var3.setVisibility(0);
                imageView.setScaleX(0.1f);
                imageView.setScaleY(0.1f);
                imageView.setAlpha(0.0f);
                imageView.setVisibility(8);
                int i3 = this.K0;
                cz1 cz1Var = this.J0;
                if (i3 <= 0 || e()) {
                    getSendButtonInternal().setScaleX(0.1f);
                    getSendButtonInternal().setScaleY(0.1f);
                    getSendButtonInternal().setAlpha(0.0f);
                    getSendButtonInternal().setVisibility(8);
                    cz1Var.setScaleX(0.1f);
                    cz1Var.setScaleY(0.1f);
                    cz1Var.setAlpha(0.0f);
                    setSlowModeButtonVisible(false);
                    f = 1.0f;
                    nveVar.setScaleX(1.0f);
                    this.I = 1.0f;
                    A2();
                    nveVar.setVisibility(0);
                    if (vw1Var != null) {
                        this.n2 = 1.0f;
                        vw1Var.setAlpha(1.0f);
                        vw1Var.setScaleX(1.0f);
                        vw1Var.setScaleY(1.0f);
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
                        cz1Var.setScaleX(0.1f);
                        cz1Var.setScaleY(0.1f);
                        f2 = 0.0f;
                        cz1Var.setAlpha(0.0f);
                        setSlowModeButtonVisible(false);
                        i = 8;
                    } else {
                        f2 = 0.0f;
                        getSendButtonInternal().setScaleX(0.1f);
                        getSendButtonInternal().setScaleY(0.1f);
                        getSendButtonInternal().setAlpha(0.0f);
                        i = 8;
                        getSendButtonInternal().setVisibility(8);
                        cz1Var.setScaleX(1.0f);
                        cz1Var.setScaleY(1.0f);
                        cz1Var.setAlpha(1.0f);
                        setSlowModeButtonVisible(true);
                    }
                    nveVar.setScaleX(0.01f);
                    this.I = f2;
                    A2();
                    nveVar.setVisibility(i);
                    if (vw1Var != null) {
                        this.n2 = f2;
                        vw1Var.setAlpha(f2);
                        vw1Var.setScaleX(0.5f);
                        vw1Var.setScaleY(0.5f);
                    }
                    aVar.setScaleX(0.1f);
                    aVar.setScaleY(0.1f);
                    aVar.setAlpha(f2);
                    aVar.setVisibility(i);
                    f = 1.0f;
                }
                i0();
                dx1 dx1Var2 = this.B2;
                if (dx1Var2 != null && dx1Var2.getTag() != null) {
                    this.B2.setScaleX(f);
                    this.B2.setScaleY(f);
                    this.B2.setAlpha(f);
                    this.B2.setVisibility(0);
                }
                wu1 wu1Var = this.H3;
                if (wu1Var != null) {
                    wu1Var.M5 = null;
                    wu1Var.d6 = null;
                    d87 d87Var = wu1Var.C5;
                    if (d87Var != null) {
                        d87Var.e(this.U, null, "", null, null, null);
                    }
                    this.P3 = null;
                    this.Q3 = true;
                    wu1Var.L6();
                }
                d0();
                ux1 ux1Var5 = this.I0;
                if (ux1Var5 != null) {
                    ux1Var5.setText(this.N2);
                    ux1 ux1Var6 = this.I0;
                    ux1Var6.setSelection(ux1Var6.length());
                }
                this.N2 = null;
                this.Q3 = this.O2;
                if (getVisibility() == 0) {
                    this.R3.f1();
                }
                H2(1);
            }
            G2(true);
            Q2(true);
            E2();
            N2();
        }
    }

    public final void U2() {
        cx1 cx1Var = this.N0;
        if (cx1Var == null) {
            return;
        }
        boolean z = this.M1 && this.W1 && !this.x3 && !C1();
        jv1 jv1Var = this.e6;
        pm.r(jv1Var);
        if (z) {
            pm.i3(jv1Var, 250L);
        } else {
            cx1Var.setIconDimmed(false);
        }
    }

    public final void V() {
        wu1 wu1Var = this.H3;
        if (wu1Var != null) {
            cw6.e0(this.U).W1(wu1Var.a(), wu1Var.U5(wu1Var.K5), "", null, null, null, null, 0L, false, true, null);
        }
        setRichDraftPreview(null);
    }

    public void V0(boolean z) {
        if (this.y2 == null || !this.X3) {
            return;
        }
        fw1 fw1Var = this.c0;
        if (fw1Var != null) {
            pm.r(fw1Var);
        }
        this.X3 = false;
        this.Y3 = false;
        if (this.Z3) {
            this.g9.a(false, z);
        }
    }

    public final void V1(boolean z, boolean z2) {
        hz1 hz1Var;
        ux1 ux1Var;
        rw1 rw1Var;
        tw1 tw1Var = this.U0;
        if (tw1Var != null) {
            if (this.o3 || ((rw1Var = this.i1) != null && rw1Var.getVisibility() == 0)) {
                this.h = 0.0f;
                this.n = 0.0f;
                F2();
                z2 = false;
            }
            hz1 hz1Var2 = hz1.f;
            hz1 hz1Var3 = hz1.e;
            if (!z || this.X2 != 0) {
                ny1 ny1Var = this.Y0;
                int i = ny1Var == null ? gg7.f1().getInt("selected_page", 0) : ny1Var.getCurrentPage();
                hz1Var = (i == 0 || !((this.B3 || this.C3) && ((ux1Var = this.I0) == null || TextUtils.isEmpty(ux1Var.getText())))) ? hz1Var3 : i == 1 ? hz1.c : hz1Var2;
            } else if (!this.D0) {
                return;
            } else {
                hz1Var = hz1.d;
            }
            if (!this.D0 && hz1Var == hz1Var3) {
                hz1Var3 = hz1Var2;
            } else if (this.b || hz1Var == hz1Var3) {
                hz1Var3 = hz1Var;
            }
            tw1Var.j(hz1Var3, z2);
            if (hz1Var3 == hz1Var2 && this.Y0 == null) {
                cw6.e0(this.U).Z0(true, true, false, 0);
                ArrayList arrayList = gg7.w1(this.U).D3;
                int min = Math.min(10, arrayList.size());
                for (int i2 = 0; i2 < min; i2++) {
                    wx3.k((CharSequence) arrayList.get(i2));
                }
            }
        }
    }

    public final void V2(boolean z) {
        t43 t43Var;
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
            if (!e3(true)) {
                return;
            }
            this.G7 = true;
            this.M7 = 1.0f;
            o3(true);
            ValueAnimator valueAnimator = this.R7;
            if (valueAnimator != null) {
                valueAnimator.cancel();
            }
            ma2 I0 = I0();
            if (I0 != null) {
                I0.setInputBubbleExtraAlpha(0.0f);
            }
            cx1 cx1Var = this.N0;
            if (cx1Var != null) {
                cx1Var.invalidate();
            }
        }
        if (this.G7) {
            this.H7 = z;
            if (!z && (lVar = this.G2) != null) {
                lVar.h();
            }
            if (z) {
                t43Var = t43.g;
                f = 1.0f;
            } else {
                t43Var = t43.h;
                f = 0.0f;
            }
            LinearLayout linearLayout = this.d;
            if (linearLayout != null) {
                ViewPropertyAnimator startDelay = linearLayout.animate().alpha(z ? 0.0f : 1.0f).setStartDelay(z ? 0L : 110L);
                c = 1;
                f2 = f;
                startDelay.setDuration(z ? 80L : 180L).setInterpolator(t43Var).start();
            } else {
                c = 1;
                f2 = f;
            }
            SlideTextView slideTextView = this.c2;
            if (slideTextView != null) {
                slideTextView.animate().alpha(z ? 0.0f : 1.0f).setStartDelay(z ? 0L : 110L).setDuration(z ? 80L : 180L).setInterpolator(t43Var).start();
            }
            byte b = 3;
            byte b2 = 2;
            byte b3 = 4;
            if (!z) {
                float f5 = f2;
                this.N7 = k3(this.N7, this.I7, f5, 0.3f, 0.06f, new nv1(this, b2));
                this.S7 = AnimationUtils.currentAnimationTimeMillis();
                this.O7 = k3(this.O7, this.J7, f5, 0.4f, 0.06f, new nv1(this, b));
                ValueAnimator valueAnimator2 = this.P7;
                float f6 = this.K7;
                if (z) {
                    f3 = 0.44f;
                    f4 = 0.22f;
                } else {
                    f3 = 0.38f;
                    f4 = 0.1f;
                }
                this.P7 = k3(valueAnimator2, f6, f5, f3, f4, new nv1(this, b3));
                ValueAnimator k3 = k3(this.Q7, this.L7, f5, 0.46f, 0.2f, new nv1(this, (byte) 5));
                this.Q7 = k3;
                if (z) {
                    return;
                }
                k3.addListener(new pw1(this, (byte) 13));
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
            ofFloat.addUpdateListener(new ov1(this, f7, f8, f9, f10, (byte) 0));
            ofFloat.setDuration(360L);
            ofFloat.setInterpolator(z9);
            ofFloat.start();
            this.N7 = ofFloat;
        }
    }

    public final void W() {
        pm.x1(this.I0);
    }

    public final boolean W0() {
        return this.I3 > 0 && oc.c(this.U).f(this.I3);
    }

    public final void W1() {
        AccessibilityManager accessibilityManager = (AccessibilityManager) this.G3.getSystemService("accessibility");
        if (this.I0 == null || accessibilityManager.isTouchExplorationEnabled()) {
            return;
        }
        try {
            this.I0.requestFocus();
        } catch (Exception e) {
            qe4.g(e, true);
        }
    }

    public final void W2() {
        ma2 I0 = I0();
        boolean z = pm.B(M0(ave.X5)) < 0.5f;
        boolean z2 = s9 > 0.0f;
        cn0[] cn0VarArr = {I0 != null ? I0.r : null, this.V7, null};
        for (int i = 0; i < 3; i++) {
            cn0 cn0Var = cn0VarArr[i];
            if (cn0Var != null) {
                um0 um0Var = cn0Var.w;
                if (z2 && um0Var != null && !(um0Var instanceof fz1)) {
                    cn0Var.q(new fz1(um0Var, z));
                } else if (!z2 && (um0Var instanceof fz1)) {
                    cn0Var.q(((fz1) um0Var).a);
                }
                cn0Var.updateColors();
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

    public final void X() {
        if (this.p2 != null) {
            return;
        }
        vw1 vw1Var = new vw1(this, getContext(), (byte) 2);
        this.p2 = vw1Var;
        mf9 mf9Var = new mf9(getContext());
        this.M2 = mf9Var;
        vw1Var.setImageDrawable(mf9Var);
        vw1 vw1Var2 = this.p2;
        int i = ave.Fl;
        PorterDuff.Mode mode = PorterDuff.Mode.MULTIPLY;
        wue wueVar = this.N4;
        bwe.s(vw1Var2, i, wueVar, mode);
        this.M2.a(R.drawable.input_bot2, false);
        this.p2.setScaleType(ImageView.ScaleType.CENTER);
        vw1 vw1Var3 = this.p2;
        int i2 = ave.c6;
        bwe.R(vw1Var3, ave.d0(M0(i2), 1, -1), null, bwe.M(i2), wueVar);
        this.p2.setVisibility(8);
        pm.Y3(this.p2, false, 0.1f, true, false);
        if (this.J8 && ave.h1(wueVar)) {
            a2(this.p2, true, this.H8);
        }
        this.h2.addView(this.p2, 0, g2i.o(44, 44));
        this.p2.setOnClickListener(new rv1(this, (byte) 18));
    }

    public final boolean X0() {
        wc wcVar = this.j7;
        return wcVar != null && wcVar.getVisibility() == 0;
    }

    public final void X1(CharSequence charSequence, boolean z) {
        ux1 ux1Var = this.I0;
        if (ux1Var != null) {
            this.J3 = true;
            ux1Var.setText(charSequence);
            this.I0.g(true);
            ux1 ux1Var2 = this.I0;
            ux1Var2.setSelection(ux1Var2.getText().length());
            this.J3 = false;
            vy1 vy1Var = this.R3;
            if (vy1Var != null) {
                vy1Var.w0(this.I0.getText(), true, z);
            }
        }
    }

    public final boolean X2() {
        return this.J7 >= 0.999f && this.K7 >= 0.999f;
    }

    public final void Y() {
        if (this.p0 == null) {
            sq0 sq0Var = new sq0(getContext());
            this.p0 = sq0Var;
            sq0Var.setOnClickListener(new rv1(this, (byte) 9));
            this.q2.addView(this.p0, g2i.d(-2, 32.0f, 83, 8.0f, 6.0f, 8.0f, 6.0f));
            pm.Y3(this.p0, false, 1.0f, true, false);
            sq0 sq0Var2 = this.p0;
            if (!sq0Var2.f) {
                sq0Var2.f = true;
                sq0Var2.h = 1.0f;
                sq0Var2.requestLayout();
                sq0Var2.invalidate();
            }
        }
    }

    /* JADX WARN: Code restructure failed: missing block: B:14:0x0047, code lost:
    
        if ((r3.getLineRight(0) + r0) >= ((r5.getWidth() - r5.getPaddingLeft()) - r5.getPaddingRight())) goto L18;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final boolean Y0() {
        if (!X0()) {
            ux1 ux1Var = this.I0;
            if (ux1Var != null) {
                if (TextUtils.isEmpty(ux1Var.getCaption())) {
                    ux1 ux1Var2 = this.I0;
                    int M = pm.M(44.0f);
                    Layout layout = ux1Var2.getLayout();
                    if (layout != null) {
                        if (layout.getLineCount() > 0) {
                            if (layout.getLineCount() <= 1) {
                            }
                        }
                    }
                }
                return true;
            }
            if (rf6.a0) {
                return true;
            }
        }
        return false;
    }

    public final void Y1(boolean z, boolean z2) {
        this.z3 = z;
        R(z2);
    }

    public final float Y2() {
        return this.v8 ? t43.g.getInterpolation(Math.min(1.0f, (1.0f - this.M7) * 1.6f)) : Math.min(1.0f, (1.0f - this.M7) * 3.0f);
    }

    public final void Z() {
        if (this.f0 != null) {
            return;
        }
        NumberTextView numberTextView = new NumberTextView(getContext());
        this.f0 = numberTextView;
        numberTextView.setVisibility(8);
        this.f0.setTextSize(15);
        this.f0.setTextColor(M0(ave.s6));
        this.f0.setTypeface(pm.o());
        this.f0.setCenterAlign(true);
        addView(this.f0, Math.min(2, getChildCount()), g2i.d(44, 20.0f, 85, 3.0f, 0.0f, 0.0f, 44.0f));
    }

    public final boolean Z0() {
        return this.R2 != null;
    }

    public void Z1(float f, float f2, float f3, boolean z) {
        int M;
        float f4 = 1.0f - f3;
        float f5 = f * f4;
        float f6 = f2 * f4;
        this.r = (f3 * 0.5f) + 0.5f;
        this.s = f3;
        F2();
        float f7 = -f5;
        this.U0.setTranslationX(f7);
        if (this.I0 == null) {
            M = 0;
        } else {
            int M2 = pm.M(40.0f);
            sba sbaVar = this.t0;
            M = M2 + ((sbaVar == null || sbaVar.getVisibility() != 0) ? 0 : pm.M(18.0f));
        }
        this.L = f7 - (M * f4);
        d79 d79Var = this.k1;
        if (d79Var != null) {
            d79Var.setTranslationX(f7);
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
        rw1 rw1Var = this.s2;
        rw1Var.setTranslationX(f6);
        this.C1 = f3;
        rw1Var.setAlpha((1.0f - this.B1) * f3);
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
        A2();
        J2();
        float f8 = f5 * f4;
        if (this.M != f8) {
            this.M = f8;
            ma9 ma9Var = this.l1;
            if (ma9Var != null) {
                ma9Var.setTranslationX(f8);
                this.l1.invalidate();
            }
        }
        if (this.I0 != null) {
            float V1 = pm.V1(0.88f, 1.0f, f3);
            this.I0.setPivotX(0.0f);
            this.I0.setPivotY(r9.getMeasuredHeight() / 2.0f);
            this.I0.setScaleX(V1);
            this.I0.setScaleY(V1);
            this.I0.setHintRightOffset(pm.Y1(f3, pm.M(60.0f), 0));
        }
    }

    public final void Z2(Canvas canvas, RectF rectF, float f, float f2) {
        int M0 = M0(ave.Je);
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

    @Override // zhb
    public final boolean a() {
        xo3 xo3Var = this.m1;
        return xo3Var != null && xo3Var.s();
    }

    public final void a0(boolean z) {
        if (this.x2 != null) {
            return;
        }
        cx1 cx1Var = new cx1(this, getContext(), this.N4);
        this.x2 = cx1Var;
        cx1Var.setContentDescription(rf6.M0(2131751197, null));
        if (z) {
            u8i.a(this.x2);
        }
        this.r2.addView(this.x2, g2i.e(44, 44, 85));
    }

    public final boolean a1() {
        return this.a1 || this.b1;
    }

    public final void a3(Canvas canvas, float f, float f2) {
        float f3;
        if (this.t8 == null) {
            a79 a79Var = new a79(R.raw.chat_audio_record_delete_outline, pm.M(28.0f), pm.M(28.0f), false, null);
            this.t8 = a79Var;
            a79Var.F(true);
            this.t8.setCallback(this);
        }
        this.t8.setColorFilter(new PorterDuffColorFilter(M0(ave.Pf), PorterDuff.Mode.SRC_IN));
        if (this.v8) {
            long uptimeMillis = SystemClock.uptimeMillis() - this.u8;
            f3 = (uptimeMillis < 130 ? t43.g.getInterpolation(uptimeMillis / 130.0f) * 8.0f : uptimeMillis < 1000 ? zo6.e(uptimeMillis - 130, 22.0f, 870.0f, 8.0f) : Math.min(52.0f, (((uptimeMillis - 1000) * 22.0f) / 250.0f) + 30.0f)) / 52.0f;
        } else {
            f3 = 0.0f;
        }
        this.t8.P(false, f3);
        float M = pm.M(28.0f) * f2;
        a79 a79Var2 = this.t8;
        RectF rectF = this.Y7;
        float f4 = M / 2.0f;
        a79Var2.setBounds((int) (rectF.centerX() - f4), (int) (rectF.centerY() - f4), (int) (rectF.centerX() + f4), (int) (rectF.centerY() + f4));
        this.t8.setAlpha((int) (f * 255.0f));
        this.t8.draw(canvas);
        if (f3 <= 0.0f || f3 >= 1.0f) {
            return;
        }
        invalidate();
    }

    @Override // tue
    public final void addColorKeys(HashSet hashSet) {
        hashSet.add(Integer.valueOf(ave.De));
        hashSet.add(Integer.valueOf(ave.Pf));
        hashSet.add(Integer.valueOf(ave.j7));
        hashSet.add(Integer.valueOf(ave.s6));
        hashSet.add(Integer.valueOf(ave.Nf));
        hashSet.add(Integer.valueOf(ave.Mf));
        hashSet.add(Integer.valueOf(ave.Je));
    }

    @Override // i7b
    public final boolean b() {
        wu1 wu1Var = this.H3;
        return wu1Var != null && wu1Var.T4();
    }

    public final void b0() {
        ny1 ny1Var = this.Y0;
        if (ny1Var != null && ny1Var.g1 != zhf.w0) {
            this.f2.removeView(ny1Var);
            ny1Var = null;
            this.Y0 = null;
        }
        if (ny1Var != null) {
            return;
        }
        ny1 ny1Var2 = new ny1(this, this.H3, this.A3, getContext(), this.V2, this.e2, this.l6, this.N4, this.X0, this.d9 != null);
        this.Y0 = ny1Var2;
        ny1Var2.z0 = true;
        if (!this.l6) {
            ny1Var2.updateColors();
        }
        this.Y0.G(true, this.B3, this.C3, true);
        this.Y0.setVisibility(8);
        this.Y0.setShowing(false);
        if (this.d9 != null) {
            ny1 ny1Var3 = this.Y0;
            ny1Var3.A0 = false;
            ny1Var3.setShouldDrawBackground(false);
            this.Y0.Z0 = true;
        }
        this.Y0.setDelegate(new ry1(this));
        this.Y0.setDragListener(new lkf(this));
        ny1 ny1Var4 = this.Y0;
        if (ny1Var4 != null) {
            ny1Var4.I(-this.I3, !this.D0, !this.b);
        }
        y();
        K();
    }

    public final boolean b1(View view) {
        return view == this.z2 || view == this.Y0;
    }

    public final void b2(boolean z) {
        int i;
        if (this.o9 == z) {
            return;
        }
        this.o9 = z;
        this.j2.setVisibility(z ? 8 : 0);
        if (z) {
            pm.F2(this.A2);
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
            G1();
            this.g0 = -1;
            NumberTextView numberTextView = this.f0;
            if (numberTextView != null) {
                numberTextView.setVisibility(8);
            }
        }
        H2(this.t7);
        R(false);
    }

    public final void b3(float f, long j, long j2) {
        ValueAnimator valueAnimator = this.i8;
        if (valueAnimator != null) {
            valueAnimator.cancel();
        }
        ValueAnimator ofFloat = ValueAnimator.ofFloat(this.h8, f);
        this.i8 = ofFloat;
        ofFloat.addUpdateListener(new nv1(this, (byte) 1));
        this.i8.setStartDelay(j);
        this.i8.setDuration(j2);
        this.i8.setInterpolator(t43.h);
        this.i8.start();
    }

    @Override // zhb
    public final void c(TextWatcher textWatcher) {
        ux1 ux1Var = this.I0;
        if (ux1Var != null) {
            ux1Var.addTextChangedListener(textWatcher);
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
        if (this.W0 != null) {
            return;
        }
        vw1 vw1Var = new vw1(this, getContext(), (byte) 3);
        this.W0 = vw1Var;
        vw1Var.setScaleType(ImageView.ScaleType.CENTER);
        vw1 vw1Var2 = this.W0;
        AnimatedArrowDrawable animatedArrowDrawable = new AnimatedArrowDrawable(M0(ave.Fl), false);
        this.x4 = animatedArrowDrawable;
        vw1Var2.setImageDrawable(animatedArrowDrawable);
        this.W0.setVisibility(8);
        this.W0.setScaleX(0.1f);
        this.W0.setScaleY(0.1f);
        this.W0.setAlpha(0.0f);
        vw1 vw1Var3 = this.W0;
        int i = ave.c6;
        bwe.R(vw1Var3, ave.d0(M0(i), 1, -1), null, bwe.M(i), this.N4);
        this.s2.addView(this.W0, g2i.e(44, 44, 85));
        this.W0.setOnClickListener(new rv1(this, (byte) 7));
        this.W0.setContentDescription(rf6.M0(2131754879, "AccDescrExpandPanel"));
    }

    public final boolean c1() {
        return this.x3 && ChatActivityEnterView.this.m5;
    }

    public final void c2(boolean z) {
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
                ofFloat.addUpdateListener(new nv1(this, (byte) 7));
                this.S1.setDuration(200L);
                this.S1.setInterpolator(t43.g);
                this.S1.start();
                return;
            }
        }
        this.R1 = 0.0f;
        ma2 I0 = I0();
        if (I0 != null) {
            I0.setInputBubbleExtraAlpha(1.0f);
        }
        rw1 rw1Var = this.i1;
        if (rw1Var != null) {
            rw1Var.invalidate();
        }
    }

    public final void c3() {
        tw1 tw1Var = this.U0;
        if (tw1Var != null && tw1Var.getAlpha() != 1.0f) {
            tw1Var.setAlpha(1.0f);
        }
        o3(false);
        if (s9 != 0.0f) {
            s9 = 0.0f;
            W2();
        }
        this.G7 = false;
        this.H7 = false;
        this.L7 = 0.0f;
        this.K7 = 0.0f;
        this.J7 = 0.0f;
        this.I7 = 0.0f;
        this.h8 = 0.0f;
        h3();
        this.v8 = false;
        d79 d79Var = this.k1;
        if (d79Var != null) {
            d79Var.setAlpha(1.0f);
        }
        ValueAnimator valueAnimator = this.i8;
        if (valueAnimator != null) {
            valueAnimator.cancel();
        }
        this.M7 = 1.0f;
        ma2 I0 = I0();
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
        cx1 cx1Var = this.N0;
        if (cx1Var != null) {
            cx1Var.invalidate();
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
        post(new jv1(this, (byte) 9));
    }

    @Override // i7b
    public final void d(TLRPC.Document document, String str, Object obj, v77 v77Var, boolean z, boolean z2, int i, int i2) {
        if (this.o9) {
            return;
        }
        nu1 nu1Var = this.N3;
        wu1 wu1Var = this.H3;
        if (nu1Var != null && wu1Var != null && nu1Var.f) {
            wu1Var.Lc();
            return;
        }
        if (!e() || i != 0) {
            sk.X(this.U, this.I3, 1, new lv1(this, document, str, v77Var, z2, i, i2, obj, z));
            return;
        }
        sk.I(this.G3, wu1Var.a(), new kv1(this, document, str, obj, v77Var, z), this.N4);
    }

    public final void d0() {
        if (this.I0 != null) {
            return;
        }
        Context context = getContext();
        wue wueVar = this.N4;
        ux1 ux1Var = new ux1(this, context, wueVar);
        this.I0 = ux1Var;
        int i = Build.VERSION.SDK_INT;
        byte b = 0;
        if (i >= 28) {
            ux1Var.setFallbackLineSpacing(false);
        }
        if (i >= 35) {
            this.I0.setLocalePreferredLineHeightForMinimumUsed(false);
        }
        this.I0.setDelegate(new gw1(this));
        wu1 wu1Var = this.H3;
        if (wu1Var == null || wu1Var.getParentLayout() == null || !((ActionBarLayout) wu1Var.getParentLayout()).b) {
            this.I0.setWindowView(this.G3.getWindow().getDecorView());
        } else {
            this.I0.setWindowView(wu1Var.getParentLayout().getWindow().getDecorView());
        }
        TLRPC.EncryptedChat encryptedChat = wu1Var != null ? wu1Var.h : null;
        this.I0.setAllowTextEntitiesIntersection(v2());
        String string = Settings.Secure.getString(getContext().getContentResolver(), "default_input_method");
        int i2 = ((string == null || !string.startsWith("com.samsung")) && encryptedChat != null) ? 285212672 : TLObject.FLAG_28;
        this.I0.setIncludeFontPadding(false);
        this.I0.setImeOptions(i2);
        ux1 ux1Var2 = this.I0;
        int inputType = ux1Var2.getInputType() | 147456;
        this.a = inputType;
        ux1Var2.setInputType(inputType);
        G2(false);
        this.I0.setSingleLine(false);
        this.I0.setMaxLines(6);
        this.I0.setTextSize(1, 18.0f);
        this.I0.setGravity(80);
        this.I0.setPadding(0, pm.M(9.0f), 0, pm.M(10.0f));
        this.I0.setBackgroundDrawable(null);
        bwe.X(this.I0, ave.Fe, wueVar);
        bwe.G(this.I0, ave.Sc, wueVar);
        bwe.C(this.I0, ave.fg, wueVar);
        ux1 ux1Var3 = this.I0;
        int i3 = ave.Ge;
        bwe.A(ux1Var3, i3, wueVar);
        bwe.D(this.I0, i3, wueVar);
        bwe.v(this.I0, ave.He, wueVar);
        bwe.y(this.I0, ave.gg, wueVar);
        ux1 ux1Var4 = this.I0;
        boolean z = this.O4;
        FrameLayout.LayoutParams d = g2i.d(-1, -2.0f, 80, 52.0f, 0.0f, z ? 50.0f : 2.0f, 1.5f);
        rw1 rw1Var = this.q2;
        rw1Var.addView(ux1Var4, 1, d);
        xn9 xn9Var = new xn9(this.U, wueVar, getContext());
        this.u2 = xn9Var;
        xn9Var.setAllowActions(false);
        this.u2.setMaxHeight(pm.M(150.0f));
        this.u2.setMinHeight(pm.M(88.0f));
        this.u2.setVisibility(8);
        this.u2.setPadding(pm.M(8.0f), pm.M(9.0f), pm.M(8.0f), pm.M(10.0f));
        this.u2.setOnClickListener(new rv1(this, (byte) 11));
        rw1Var.addView(this.u2, 2, g2i.d(-1, -2.0f, 80, 44.0f, 0.0f, (z ? 50 : 2) - 8, 1.5f));
        x2();
        this.I0.setOnKeyListener(new vx1(this));
        this.I0.setOnEditorActionListener(new wx1(this, b));
        this.I0.addTextChangedListener(new xx1(this));
        this.I0.addTextChangedListener(new yx1(this));
        this.I0.addTextChangedListener(new tj());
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
        G2(false);
        Q2(wu1Var != null && wu1Var.getFragmentBeginToShow());
        if (wu1Var != null) {
            wu1Var.N4(false, false);
        }
        H2(this.t7);
    }

    public final boolean d1() {
        if (this.x3) {
            return true;
        }
        AnimatorSet animatorSet = this.l3;
        return (animatorSet == null || !animatorSet.isRunning() || this.c3) ? false : true;
    }

    public final void d2(CharSequence charSequence, boolean z) {
        this.e = charSequence;
        this.f = null;
        G2(z);
    }

    public final void d3() {
        if (!q3() || this.G2 == null) {
            return;
        }
        ValueAnimator valueAnimator = this.f8;
        if (valueAnimator != null) {
            valueAnimator.cancel();
        }
        l lVar = this.G2;
        ValueAnimator ofFloat = ValueAnimator.ofFloat(lVar.getAlpha(), 0.0f);
        this.f8 = ofFloat;
        ofFloat.addUpdateListener(new wl(lVar, (byte) 1));
        this.f8.setDuration(120L);
        this.f8.setInterpolator(t43.h);
        this.f8.start();
    }

    /* JADX WARN: Removed duplicated region for block: B:325:0x056f  */
    /* JADX WARN: Removed duplicated region for block: B:327:? A[RETURN, SYNTHETIC] */
    @Override // ss7
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void didReceivedNotification(int i, int i2, Object... objArr) {
        byte b;
        cx1 cx1Var;
        lqb lqbVar;
        iqb O0;
        double d;
        byte[] bArr;
        vw1 vw1Var;
        int i3 = ws7.p2;
        if (i == ws7.g4) {
            if (i2 == this.U) {
                x2();
                return;
            }
            return;
        }
        if (i == ws7.d6) {
            if (i2 == this.U && objArr.length > 0 && ((Long) objArr[0]).longValue() == n()) {
                y2();
                return;
            }
            return;
        }
        if (i == ws7.r4) {
            ny1 ny1Var = this.Y0;
            if (ny1Var != null) {
                ny1Var.T.n1();
            }
            ky1 ky1Var = this.z2;
            if (ky1Var != null) {
                ArrayList arrayList = ky1Var.n;
                while (r6 < arrayList.size()) {
                    ((zr0) arrayList.get(r6)).invalidate();
                    r6++;
                }
            }
            ux1 ux1Var = this.I0;
            if (ux1Var != null) {
                ux1Var.postInvalidate();
                this.I0.q();
                return;
            }
            return;
        }
        byte b2 = 7;
        if (i == ws7.m2) {
            if (((Integer) objArr[0]).intValue() == this.y3) {
                if (this.o3 && !this.e4 && !e()) {
                    this.e4 = true;
                    gg7.w1(this.V.a).U4(this.g1 ? 7 : 1, 0, this.I3, getThreadMessageId(), null);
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
        if (i == ws7.s) {
            ux1 ux1Var2 = this.I0;
            if (ux1Var2 == null || !ux1Var2.isFocused()) {
                return;
            }
            pm.x1(this.I0);
            return;
        }
        byte b3 = 5;
        if (i != ws7.o2 && i != i3) {
            if (i == ws7.n2) {
                if (((Integer) objArr[0]).intValue() == this.y3) {
                    boolean booleanValue = ((Boolean) objArr[1]).booleanValue();
                    this.g1 = !booleanValue;
                    ax1 ax1Var = this.f1;
                    if (ax1Var != null) {
                        ax1Var.j(booleanValue ? hz1.a : hz1.b, true);
                    }
                    if (this.x3) {
                        RecordCircle recordCircle2 = this.F2;
                        if (recordCircle2 != null) {
                            recordCircle2.M = true;
                        }
                    } else {
                        this.x3 = true;
                        L2(0, true);
                    }
                    ez1 ez1Var = this.c1;
                    if (ez1Var != null) {
                        ez1Var.b(this.a2);
                    }
                    az1 az1Var = this.d2;
                    if (az1Var != null) {
                        az1Var.e = false;
                        return;
                    }
                    return;
                }
                return;
            }
            if (i == ws7.q2) {
                this.x3 = false;
                this.T3 = null;
                this.W3 = null;
                long j = this.g1 ? 1500L : 800L;
                this.s7 = SystemClock.uptimeMillis() + j;
                pm.i3(new fw1(this, (byte) 9), j + 16);
                return;
            }
            if (i == ws7.r2) {
                this.s7 = 0L;
                this.T3 = null;
                this.W3 = null;
                ez1 ez1Var2 = this.c1;
                if (ez1Var2 != null) {
                    ez1Var2.b(this.a2);
                }
                R(true);
                this.x3 = true;
                L2(0, true);
                return;
            }
            if (i != ws7.t2) {
                if (i == ws7.v2) {
                    if (this.G3 != null) {
                        this.G3.setVolumeControlStream(((Boolean) objArr[0]).booleanValue() ? 0 : TLObject.FLAG_31);
                        return;
                    }
                    return;
                }
                if (i == ws7.g2) {
                    if (this.V3 == null || !MediaController.x().H(this.V3)) {
                        return;
                    }
                    z77 z77Var = MediaController.x().y0;
                    z77 z77Var2 = this.V3;
                    z77Var2.b0 = z77Var.b0;
                    z77Var2.i0 = z77Var.i0;
                    return;
                }
                if (i == ws7.B0) {
                    tw1 tw1Var = this.U0;
                    if (tw1Var != null) {
                        tw1Var.invalidate();
                        return;
                    }
                    return;
                }
                if (i == ws7.K) {
                    if (((Boolean) objArr[6]).booleanValue()) {
                        return;
                    }
                    long longValue = ((Long) objArr[3]).longValue();
                    Integer num = (Integer) objArr[1];
                    if (longValue != this.I3 || (lqbVar = this.V2) == null || lqbVar.slowmode_seconds == 0 || z77.t3(num.intValue()) || (O0 = gg7.w1(this.V.a).O0(Long.valueOf(this.V2.id))) == null || gd2.N(O0) || gd2.h0(O0)) {
                        return;
                    }
                    lqb lqbVar2 = this.V2;
                    int currentTime = ConnectionsManager.getInstance(this.U).getCurrentTime();
                    lqb lqbVar3 = this.V2;
                    lqbVar2.slowmode_next_send_date = currentTime + lqbVar3.slowmode_seconds;
                    lqbVar3.flags |= 262144;
                    setSlowModeTimer(lqbVar3.slowmode_next_send_date);
                    return;
                }
                if (i == ws7.p1) {
                    if (this.V2 != null) {
                        T2();
                        return;
                    }
                    return;
                }
                if (i == ws7.u2) {
                    this.T3 = null;
                    this.W3 = null;
                    L2(4, true);
                    return;
                }
                if (i != ws7.U2) {
                    if (i == ws7.b3) {
                        I2(true);
                        return;
                    }
                    if (i != ws7.o5) {
                        if (i == ws7.W3) {
                            q0();
                            return;
                        }
                        return;
                    } else {
                        if (this.v2 && (cx1Var = this.N0) != null) {
                            cx1Var.setLocked(!zhf.h(this.U).p());
                        }
                        q0();
                        return;
                    }
                }
                long longValue2 = ((Long) objArr[0]).longValue();
                tmb tmbVar = (tmb) objArr[1];
                if (longValue2 == this.I3) {
                    if (tmbVar instanceof umb) {
                        umb umbVar = (umb) tmbVar;
                        this.m0 = umbVar.text;
                        this.n0 = umbVar.url;
                        this.p9 = 3;
                    } else if (this.h3) {
                        this.p9 = 2;
                    } else {
                        this.p9 = 1;
                    }
                    B2(false);
                    return;
                }
                return;
            }
            if (((Integer) objArr[0]).intValue() == this.y3) {
                this.s7 = 0L;
                this.a2 = 0L;
                Object obj = objArr[1];
                if (obj instanceof bmf) {
                    this.W3 = (bmf) obj;
                    this.U3 = (String) objArr[2];
                    ArrayList<Bitmap> arrayList2 = (ArrayList) objArr[3];
                    if (this.p8 && this.o8 != null && !arrayList2.isEmpty()) {
                        int size = arrayList2.size();
                        int i4 = 0;
                        while (i4 < size) {
                            Bitmap bitmap = arrayList2.get(i4);
                            i4++;
                            bitmap.recycle();
                        }
                        arrayList2 = new ArrayList<>(this.o8);
                        this.p8 = false;
                    }
                    long j2 = this.W3.r;
                    this.a2 = j2;
                    fx1 fx1Var = this.j1;
                    if (fx1Var != null) {
                        String str = this.U3;
                        fx1Var.a(false);
                        fx1Var.b = 0.0f;
                        fx1Var.c = 1.0f;
                        fx1Var.a = j2;
                        Utilities.e.b(new i0f(fx1Var, str, fx1Var.k0, b3));
                        fx1Var.invalidate();
                        this.j1.setKeyframes(arrayList2);
                        this.j1.setVisibility(0);
                        this.j1.setMinProgressDiff(1000.0f / this.W3.r);
                        e1();
                    }
                    L2(3, true);
                    R(false);
                    return;
                }
                this.T3 = (TLRPC.TL_document) obj;
                this.U3 = (String) objArr[2];
                boolean z = objArr.length >= 4 && ((Boolean) objArr[3]).booleanValue();
                float floatValue = objArr.length >= 5 ? ((Float) objArr[4]).floatValue() : 0.0f;
                float floatValue2 = objArr.length >= 6 ? ((Float) objArr[5]).floatValue() : 1.0f;
                if (this.T3 == null) {
                    vy1 vy1Var = this.R3;
                    if (vy1Var != null) {
                        vy1Var.K(null, true, 0, 0, 0L);
                        return;
                    }
                    return;
                }
                e0();
                if (this.i1 != null) {
                    thc thcVar = new thc();
                    thcVar.out = true;
                    thcVar.id = 0;
                    thcVar.peer_id = new wnc();
                    wnc wncVar = new wnc();
                    thcVar.from_id = wncVar;
                    bnc bncVar = thcVar.peer_id;
                    long e = zhf.h(this.U).e();
                    wncVar.user_id = e;
                    bncVar.user_id = e;
                    thcVar.date = (int) (System.currentTimeMillis() / 1000);
                    thcVar.message = "";
                    thcVar.attachPath = this.U3;
                    rfc rfcVar = new rfc();
                    thcVar.media = rfcVar;
                    rfcVar.flags |= 3;
                    rfcVar.document = this.T3;
                    thcVar.flags |= 768;
                    this.V3 = new z77(zhf.w0, thcVar, false, true);
                    this.i1.setAlpha(1.0f);
                    this.i1.setVisibility(0);
                    this.k1.setVisibility(0);
                    this.k1.setAlpha(0.0f);
                    this.k1.setScaleY(0.0f);
                    this.k1.setScaleX(0.0f);
                    int i5 = 0;
                    while (true) {
                        if (i5 >= this.T3.attributes.size()) {
                            d = 0.0d;
                            break;
                        }
                        jvb jvbVar = this.T3.attributes.get(i5);
                        if (jvbVar instanceof TLRPC.TL_documentAttributeAudio) {
                            d = jvbVar.duration;
                            break;
                        }
                        i5++;
                    }
                    int i6 = 0;
                    while (true) {
                        if (i6 >= this.T3.attributes.size()) {
                            bArr = null;
                            break;
                        }
                        jvb jvbVar2 = this.T3.attributes.get(i6);
                        if (jvbVar2 instanceof TLRPC.TL_documentAttributeAudio) {
                            bArr = jvbVar2.waveform;
                            if (bArr == null || bArr.length == 0) {
                                bArr = MediaController.getWaveform(this.U3);
                                jvbVar2.waveform = bArr;
                            }
                        } else {
                            i6++;
                        }
                    }
                    if (z && (vw1Var = this.j2) != null) {
                        this.n2 = 0.0f;
                        vw1Var.setAlpha(0.0f);
                        this.j2.setScaleX(0.0f);
                        this.j2.setScaleY(0.0f);
                    }
                    this.a2 = (long) (1000.0d * d);
                    ma9 ma9Var = this.l1;
                    String str2 = this.U3;
                    if (!ma9Var.W) {
                        ma9Var.r = (float) d;
                        ma9Var.s = floatValue;
                        ma9Var.w = floatValue2;
                        ma9Var.x = false;
                        ma9Var.h.t(pm.h0((int) Math.round(Math.max(1.0d, d)), false, false), false, true);
                        ma9Var.f.a(false, false);
                        bof bofVar = ma9Var.n;
                        if (bofVar == null) {
                            bofVar = new bof();
                            ma9Var.n = bofVar;
                            bofVar.N = new je8(ma9Var, b2);
                        }
                        bofVar.i0(Uri.fromFile(new File(str2)), "other");
                        ma9Var.i(false);
                        ma9Var.O = 0;
                        ma9Var.P = bArr;
                        Bitmap bitmap2 = ma9Var.V0;
                        if (bitmap2 != null) {
                            bitmap2.recycle();
                            ma9Var.V0 = null;
                        }
                        ma9Var.Y0 = null;
                        ma9Var.Z0 = false;
                        ma9Var.S0 = -1;
                        ma9Var.L0.a();
                        ma9Var.K0.a();
                        ma9Var.invalidate();
                    }
                    R(false);
                    if (z) {
                        g0();
                        h0();
                        e0();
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
                    L2(3, !z);
                    if (!z || !gg7.g1().getBoolean("design_voice_live_field", true) || this.Q2 || this.T3 == null) {
                        return;
                    }
                    F0().v();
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
        if (i != i3) {
            L2(2, true);
            return;
        }
        Integer num2 = (Integer) objArr[1];
        if (num2.intValue() == 4) {
            b3 = 4;
        } else if (this.g1 && num2.intValue() == 5) {
            b3 = 1;
        } else if (num2.intValue() != 0) {
            if (num2.intValue() != 6) {
                b = 3;
                b3 = 3;
                if (b3 == b) {
                    L2(b3, true);
                    return;
                }
                return;
            }
            b3 = 2;
        }
        b = 3;
        if (b3 == b) {
        }
    }

    /* JADX WARN: Code restructure failed: missing block: B:111:0x0321, code lost:
    
        if (r14.width() <= pm.M(40.0f)) goto L81;
     */
    /* JADX WARN: Removed duplicated region for block: B:67:0x061f  */
    /* JADX WARN: Removed duplicated region for block: B:73:0x0629  */
    @Override // android.view.ViewGroup, android.view.View
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void dispatchDraw(Canvas canvas) {
        Canvas canvas2;
        float f;
        int i;
        ny1 ny1Var;
        ma9 ma9Var;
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
        ma2 I0;
        cn0 cn0Var;
        um0 um0Var;
        boolean z2 = this.G7;
        RectF rectF = this.a8;
        if (z2) {
            e3(false);
            float i5 = Utilities.i(this.I7, 1.2f, -0.2f);
            RectF rectF2 = this.W7;
            float f7 = rectF2.left;
            RectF rectF3 = this.Z7;
            float A = of4.A(rectF3.left, f7, i5, f7);
            float f8 = rectF2.top;
            float A2 = of4.A(rectF3.top, f8, i5, f8);
            float f9 = rectF2.right;
            float A3 = of4.A(rectF3.right, f9, i5, f9);
            float f10 = rectF2.bottom;
            float A4 = of4.A(rectF3.bottom, f10, i5, f10);
            RectF rectF4 = this.X7;
            rectF4.set(A, A2, A3, A4);
            cn0 cn0Var2 = this.V7;
            if (cn0Var2 == null && this.N1 != null && (I0 = I0()) != null && (cn0Var = I0.r) != null && (um0Var = cn0Var.w) != null) {
                cn0Var2 = this.N1.c(this, um0Var, false);
                this.V7 = cn0Var2;
            }
            cn0 cn0Var3 = cn0Var2;
            if (cn0Var3 != null) {
                cn0Var3.s(rectF4.height() / 2.0f);
                cn0Var3.setBounds((int) rectF4.left, (int) rectF4.top, (int) rectF4.right, (int) rectF4.bottom);
                boolean z3 = this.v8;
                float f11 = this.M7;
                if (z3) {
                    f11 = Math.min(f11, 1.0f - p3());
                }
                if (f11 < 1.0f) {
                    f = 2.0f;
                    canvas2 = canvas;
                    int saveLayerAlpha = canvas2.saveLayerAlpha(rectF4.left - pm.M(4.0f), rectF4.top - pm.M(4.0f), rectF4.right + pm.M(4.0f), rectF4.bottom + pm.M(4.0f), (int) (f11 * 255.0f));
                    cn0Var3.setAlpha(ws7.d4);
                    cn0Var3.draw(canvas2);
                    canvas2.restoreToCount(saveLayerAlpha);
                } else {
                    canvas2 = canvas;
                    f = 2.0f;
                    cn0Var3.setAlpha(ws7.d4);
                    cn0Var3.draw(canvas2);
                }
            } else {
                canvas2 = canvas;
                f = 2.0f;
            }
            float i6 = Utilities.i(this.I7, 1.0f, 0.0f) * this.h8 * this.M7;
            if (i6 > 0.01f) {
                boolean z4 = this.v8;
                RectF rectF5 = this.Y7;
                i = 0;
                RectF rectF6 = this.k8;
                Rect rect = this.m8;
                Paint paint = this.j8;
                RectF rectF7 = this.l8;
                if (z4) {
                    if (Utilities.i((((SystemClock.uptimeMillis() - this.u8) / 1000.0f) - 0.7f) / 0.4f, 1.0f, 0.0f) < 1.0f) {
                        invalidate();
                    }
                    int save = canvas2.save();
                    Bitmap bitmap = this.g8;
                    if (bitmap == null || bitmap.isRecycled()) {
                        f4 = 1.0f;
                        f5 = 0.0f;
                        f6 = 255.0f;
                    } else {
                        f4 = 1.0f;
                        f5 = 0.0f;
                        rectF7.set(rectF5.centerX() + pm.M(35.0f), rectF4.centerY() - pm.M(16.0f), rectF.left - pm.M(11.0f), rectF4.centerY() + pm.M(16.0f));
                        canvas2.save();
                        this.n8.rewind();
                        this.n8.addRoundRect(rectF7, pm.M(9.0f), pm.M(9.0f), Path.Direction.CW);
                        canvas2.clipPath(this.n8);
                        paint.setAlpha((int) loa.C(i6, 255.0f, 0.45f, 1.0f - p3()));
                        int width = this.g8.getWidth();
                        int height = this.g8.getHeight();
                        float M2 = pm.M(28.0f);
                        float height2 = rectF7.height();
                        float f12 = width;
                        f6 = 255.0f;
                        float f13 = height;
                        int min = (int) Math.min(f12, (f13 * M2) / height2);
                        int min2 = (int) Math.min(f13, (f12 * height2) / M2);
                        rect.set((width - min) / 2, (height - min2) / 2, (width + min) / 2, (height + min2) / 2);
                        float f14 = rectF7.left;
                        while (f14 < rectF7.right) {
                            float f15 = f14 + M2;
                            rectF6.set(f14, rectF7.top, f15, rectF7.bottom);
                            canvas2.drawBitmap(this.g8, rect, rectF6, paint);
                            f14 = f15;
                        }
                        canvas2.restore();
                    }
                    Bitmap bitmap2 = this.w8;
                    if (bitmap2 != null && !bitmap2.isRecycled()) {
                        float p3 = f4 - p3();
                        if (p3 <= f5) {
                            this.w8.recycle();
                            this.w8 = null;
                        } else {
                            Paint paint2 = this.A8;
                            paint2.setAlpha((int) (i6 * f6 * p3));
                            canvas2.drawBitmap(this.w8, (Rect) null, this.y8, paint2);
                            invalidate();
                        }
                    }
                    canvas2.restoreToCount(save);
                    a3(canvas2, i6, (((float) Math.sin(Utilities.i((r5 - 0.55f) / 0.45f, r2, f5) * 3.141592653589793d)) * 0.14f) + f4);
                } else {
                    fx1 fx1Var = this.j1;
                    View view = (fx1Var == null || !(fx1Var.getParent() instanceof View)) ? null : (View) this.j1.getParent();
                    View view2 = (view == null || view.getWidth() > 0 || !(view.getParent() instanceof View)) ? view : (View) view.getParent();
                    if (view2 != null && view2.getWidth() > 0 && (this.j1.getLayoutParams() instanceof FrameLayout.LayoutParams) && (view.getLayoutParams() instanceof FrameLayout.LayoutParams)) {
                        FrameLayout.LayoutParams layoutParams = (FrameLayout.LayoutParams) this.j1.getLayoutParams();
                        if (view2 == view) {
                            M = view.getHeight();
                            i4 = 0;
                        } else {
                            i4 = ((FrameLayout.LayoutParams) view.getLayoutParams()).rightMargin;
                            M = pm.M(44.0f);
                        }
                        int[] iArr = this.d8;
                        view2.getLocationInWindow(iArr);
                        int[] iArr2 = this.c8;
                        getLocationInWindow(iArr2);
                        int i7 = iArr[0] - iArr2[0];
                        int i8 = i4;
                        float f16 = i7 + layoutParams.leftMargin;
                        float width2 = ((view2.getWidth() + i7) - i8) - layoutParams.rightMargin;
                        float height3 = (iArr[1] - iArr2[1]) + (view2 == view ? M / f : view2.getHeight() - (M / f));
                        rectF7.set(f16, height3 - pm.M(16.0f), width2, height3 + pm.M(16.0f));
                    }
                    rectF7.set(rectF5.centerX() + pm.M(35.0f), rectF4.centerY() - pm.M(16.0f), rectF.left - pm.M(11.0f), rectF4.centerY() + pm.M(16.0f));
                    ArrayList arrayList = this.o8;
                    if (arrayList == null || arrayList.isEmpty()) {
                        Bitmap bitmap3 = this.g8;
                        if (bitmap3 != null && !bitmap3.isRecycled()) {
                            canvas2.save();
                            this.n8.rewind();
                            this.n8.addRoundRect(rectF7, pm.M(9.0f), pm.M(9.0f), Path.Direction.CW);
                            canvas2.clipPath(this.n8);
                            paint.setAlpha((int) (i6 * 255.0f));
                            int width3 = this.g8.getWidth();
                            int height4 = this.g8.getHeight();
                            float M3 = pm.M(28.0f);
                            float height5 = M3 / rectF7.height();
                            float f17 = width3;
                            float f18 = height4;
                            int min3 = (int) Math.min(f17, f18 * height5);
                            int min4 = (int) Math.min(f18, f17 / height5);
                            rect.set((width3 - min3) / 2, (height4 - min4) / 2, (width3 + min3) / 2, (height4 + min4) / 2);
                            float f19 = rectF7.left;
                            while (f19 < rectF7.right) {
                                float f20 = f19 + M3;
                                rectF6.set(f19, rectF7.top, f20, rectF7.bottom);
                                canvas2.drawBitmap(this.g8, rect, rectF6, paint);
                                f19 = f20;
                            }
                            canvas2.restore();
                        }
                    } else {
                        canvas2.save();
                        this.n8.rewind();
                        this.n8.addRoundRect(rectF7, pm.M(9.0f), pm.M(9.0f), Path.Direction.CW);
                        canvas2.clipPath(this.n8);
                        Paint paint3 = this.q8;
                        paint3.setAlpha((int) (i6 * 255.0f));
                        int M4 = pm.M(56.0f);
                        int size = this.o8.size();
                        int max = Math.max(1, (int) Math.ceil((rectF7.width() - pm.M(16.0f)) / (M4 / f)));
                        float f21 = size / max;
                        int M5 = pm.M(14.0f);
                        int M6 = pm.M(14.0f);
                        int M7 = pm.M(42.0f);
                        int M8 = pm.M(42.0f);
                        Rect rect2 = this.r8;
                        rect2.set(M5, M6, M7, M8);
                        int round = Math.round(rectF7.left);
                        int round2 = Math.round(rectF7.top);
                        int i9 = 0;
                        float f22 = 0.0f;
                        while (i9 < max) {
                            int i10 = M4;
                            int i11 = size;
                            Bitmap bitmap4 = (Bitmap) this.o8.get(Math.min(size - 1, (int) f22));
                            f22 += f21;
                            if (bitmap4 == null || bitmap4.isRecycled()) {
                                i2 = max;
                                f3 = f21;
                                i3 = round;
                            } else {
                                int i12 = ((i10 / 2) * i9) + round;
                                i2 = max;
                                float M9 = pm.M(28.0f) + i12;
                                f3 = f21;
                                float M10 = pm.M(32.0f) + round2;
                                i3 = round;
                                RectF rectF8 = this.s8;
                                rectF8.set(i12, round2, M9, M10);
                                canvas2.drawBitmap(bitmap4, rect2, rectF8, paint3);
                            }
                            i9++;
                            M4 = i10;
                            size = i11;
                            round = i3;
                            f21 = f3;
                            max = i2;
                        }
                        canvas2.restore();
                    }
                    long h = loa.h(this.a2, 1000.0f, 1);
                    float M11 = pm.M(12.0f);
                    TextPaint textPaint = this.x7;
                    dd8.n(textPaint, M11);
                    String format = String.format(Locale.US, "%d:%02d", Long.valueOf(h / 60), Long.valueOf(h % 60));
                    float O = pm.O(9.0f) + pm.O(24.0f) + textPaint.measureText(format);
                    float O2 = pm.O(22.0f);
                    float centerX = rectF7.centerX();
                    float centerY = rectF7.centerY();
                    RectF rectF9 = pm.P;
                    float f23 = O / f;
                    float f24 = O2 / f;
                    rectF9.set(centerX - f23, centerY - f24, centerX + f23, centerY + f24);
                    Paint paint4 = this.z7;
                    paint4.setColor(1711276032);
                    paint4.setAlpha((int) (102.0f * i6));
                    canvas2.drawRoundRect(rectF9, f24, f24, paint4);
                    float O3 = pm.O(1.0f) + ((pm.O(6.0f) + (pm.O(7.0f) + rectF9.left)) - pm.O(4.8f));
                    float O4 = pm.O(11.0f);
                    this.B7.rewind();
                    float f25 = O4 / f;
                    this.B7.moveTo(O3, centerY - f25);
                    this.B7.lineTo(pm.O(9.6f) + O3, centerY);
                    this.B7.lineTo(O3, f25 + centerY);
                    this.B7.close();
                    Paint paint5 = this.y7;
                    if (!(paint5.getPathEffect() instanceof CornerPathEffect)) {
                        paint5.setPathEffect(new CornerPathEffect(pm.O(1.6f)));
                    }
                    paint5.setColor(-1);
                    int i13 = (int) (i6 * 255.0f);
                    paint5.setAlpha(i13);
                    canvas2.drawPath(this.B7, paint5);
                    textPaint.setColor(-1);
                    textPaint.setAlpha(i13);
                    canvas2.drawText(format, pm.O(24.0f) + rectF9.left, centerY - ((textPaint.ascent() + textPaint.descent()) / f), textPaint);
                    textPaint.setAlpha(ws7.d4);
                    a3(canvas2, i6, 1.0f);
                }
                ny1Var = this.Y0;
                if (ny1Var == null && ny1Var.getVisibility() == 0 && this.Y0.getStickersExpandOffset() != 0.0f) {
                    canvas2.save();
                    canvas2.clipRect(i, pm.M(f), getMeasuredWidth(), getMeasuredHeight());
                    canvas2.translate(0.0f, -this.Y0.getStickersExpandOffset());
                    super.dispatchDraw(canvas);
                    canvas2.restore();
                    return;
                }
                super.dispatchDraw(canvas);
                if (this.G7 && (X2() || (this.J7 >= 0.999f && this.K7 >= 0.999f))) {
                    e3(false);
                    z = this.v8;
                    float f26 = this.M7;
                    if (z) {
                        f2 = 1.0f;
                    } else {
                        f2 = 1.0f;
                        f26 *= 1.0f - p3();
                    }
                    Z2(canvas2, rectF, f2, f26);
                    if (this.v8 && p3() < f2) {
                        invalidate();
                    }
                }
                if (this.M1 || (ma9Var = this.l1) == null || ma9Var.getTrimProgress() <= 0.0f) {
                    return;
                }
                int[] iArr3 = this.y5;
                getLocationInWindow(iArr3);
                float f27 = iArr3[0];
                float f28 = iArr3[1];
                z0(this, canvas, f27, f28, f28, 100000.0f);
                return;
            }
        } else {
            canvas2 = canvas;
            f = 2.0f;
        }
        i = 0;
        ny1Var = this.Y0;
        if (ny1Var == null) {
        }
        super.dispatchDraw(canvas);
        if (this.G7) {
            e3(false);
            z = this.v8;
            float f262 = this.M7;
            if (z) {
            }
            Z2(canvas2, rectF, f2, f262);
            if (this.v8) {
                invalidate();
            }
        }
        if (this.M1) {
        }
    }

    @Override // android.view.ViewGroup
    public final boolean drawChild(Canvas canvas, View view, long j) {
        rw1 rw1Var = this.r2;
        if (view != rw1Var || !this.v8 || !this.G7) {
            boolean z = view == this.y2 || view == rw1Var;
            if (z) {
                float measuredHeight = getMeasuredHeight() - this.f9.f;
                canvas.save();
                if (view == rw1Var) {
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
        float max = Math.max(Y2(), p3());
        tw1 tw1Var = this.U0;
        if (tw1Var != null) {
            tw1Var.setAlpha(Y2());
        }
        if (max < 1.0f) {
            invalidate();
        }
        if (max <= 0.001f) {
            return false;
        }
        int saveLayerAlpha = canvas.saveLayerAlpha(0.0f, 0.0f, getWidth(), getHeight(), (int) (255.0f * max));
        canvas.translate(0.0f, (1.0f - max) * pm.M(6.0f));
        boolean drawChild2 = super.drawChild(canvas, view, j);
        canvas.restoreToCount(saveLayerAlpha);
        return drawChild2;
    }

    @Override // i7b
    public final boolean e() {
        wu1 wu1Var = this.H3;
        return wu1Var != null && wu1Var.f8();
    }

    public final void e0() {
        if (this.i1 != null) {
            return;
        }
        rw1 rw1Var = new rw1(this, getContext(), (byte) 3);
        this.i1 = rw1Var;
        byte b = 0;
        rw1Var.setVisibility(this.T3 == null ? 8 : 0);
        this.i1.setFocusable(true);
        this.i1.setFocusableInTouchMode(true);
        this.i1.setClickable(true);
        this.q2.addView(this.i1, g2i.e(-1, 44, 80));
        d79 d79Var = new d79(getContext());
        this.k1 = d79Var;
        d79Var.setScaleType(ImageView.ScaleType.CENTER);
        this.k1.f(R.raw.chat_audio_record_delete_2, 28, 28, null);
        this.k1.getAnimatedDrawable().q0 = true;
        this.H5 = this.k1.getAnimatedDrawable();
        M2();
        this.k1.setContentDescription(rf6.M0(2131751521, "Delete"));
        d79 d79Var2 = this.k1;
        int i = ave.c6;
        rq9 d0 = ave.d0(M0(i), 1, -1);
        xve M = bwe.M(i);
        wue wueVar = this.N4;
        bwe.R(d79Var2, d0, null, M, wueVar);
        this.i1.addView(this.k1, g2i.c(44.0f, 44));
        this.k1.setOnClickListener(new rv1(this, (byte) 17));
        fx1 fx1Var = new fx1(this, getContext());
        this.j1 = fx1Var;
        fx1Var.setVisibility(4);
        fx1 fx1Var2 = this.j1;
        fx1Var2.W = !this.l6;
        fx1Var2.setRoundFrames(true);
        this.j1.setDelegate(new gx1(this, b));
        this.i1.addView(this.j1, g2i.d(-1, -1.0f, 19, 56.0f, 0.0f, 8.0f, 0.0f));
        Context context = getContext();
        mpf mpfVar = new mpf(context);
        TextPaint textPaint = new TextPaint(1);
        mpfVar.d = textPaint;
        mpfVar.e = -1L;
        textPaint.setTextSize(pm.M(14.0f));
        mpfVar.b = context.getDrawable(R.drawable.tooltip_arrow);
        mpfVar.a = ave.Z(pm.M(5.0f), ave.v0(null, ave.bg, false));
        mpfVar.b();
        mpfVar.setTime(0);
        this.j1.setTimeHintView(mpfVar);
        this.e2.addView(mpfVar, g2i.d(-1, -2.0f, 80, 0.0f, 0.0f, 0.0f, 52.0f));
        ma9 ma9Var = new ma9(getContext(), wueVar);
        this.l1 = ma9Var;
        this.i1.addView(ma9Var, g2i.d(-1, 32.0f, 19, 44.0f, 0.0f, 4.0f, 0.0f));
        H2(this.t7);
    }

    public final void e2(boolean z, boolean z2) {
        String M0;
        ax1 ax1Var = this.f1;
        if (ax1Var == null) {
            return;
        }
        boolean z3 = false;
        if (W0()) {
            z = false;
        }
        this.g1 = z;
        if (z2) {
            SharedPreferences g1 = gg7.g1();
            if (nth.y(this.I3)) {
                iqb O0 = gg7.w1(this.V.a).O0(Long.valueOf(-this.I3));
                if (gd2.T(O0) && !O0.megagroup) {
                    z3 = true;
                }
            }
            g1.edit().putBoolean(z3 ? "currentModeVideoChannel" : "currentModeVideo", z).apply();
        }
        ax1Var.j(this.g1 ? hz1.b : hz1.a, z2);
        ax1Var.setContentDescription(rf6.M0(this.g1 ? 2131754731 : 2131754729, null));
        if (l0()) {
            M0 = rf6.M0(2131754870, null);
        } else {
            M0 = rf6.M0(this.g1 ? 2131754731 : 2131754729, null);
        }
        this.d1.setContentDescription(M0);
        n0();
        az1 az1Var = this.d2;
        if (az1Var != null) {
            az1Var.e(l0());
        }
        ax1Var.sendAccessibilityEvent(8);
    }

    public final boolean e3(boolean z) {
        a aVar;
        ma2 I0 = I0();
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
        float M = rectF.left + pm.M(24.0f);
        d79 d79Var = this.k1;
        if (d79Var != null && d79Var.getWidth() > 0 && (this.k1.getParent() instanceof View)) {
            ((View) this.k1.getParent()).getLocationInWindow(iArr2);
            M = (this.k1.getWidth() / 2.0f) + this.k1.getLeft() + (iArr2[0] - iArr[0]);
        }
        float M2 = pm.M(14.0f);
        this.Y7.set(M - M2, centerY - M2, M + M2, M2 + centerY);
        this.Z7.set(rectF.left, rectF.top, pm.M(22.0f) + width, rectF.bottom);
        this.a8.set(width - pm.M(19.0f), centerY - pm.M(19.0f), width + pm.M(19.0f), centerY + pm.M(19.0f));
        return true;
    }

    public final ValueAnimator f0() {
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
        float x3;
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
        if (this.d2 == null || this.F2 == null || this.G1 || !a3i.e(360928) || !this.F2.isShown()) {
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
        float measuredHeight = ((this.d2.getMeasuredHeight() / 2.0f) - pm.M(3.0f)) + (r5[1] - r6[1]);
        RecordCircle recordCircle2 = this.F2;
        float f15 = recordCircle2.N;
        float f16 = recordCircle2.O;
        float max = (Math.max(recordCircle2.P, pm.M(10.0f)) * 1.5f) + pm.M(6.0f);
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
            int max2 = Math.max(1, Math.round(pm.p * 0.75f));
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
            int M0 = M0(ave.Of) | (-16777216);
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
                iArr2[i12] = en2.f(f19, M0, i7);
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
                        iArr4[i15] = y3(i17);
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
            oya oyaVar = this.O5;
            if (oyaVar == null) {
                oyaVar = new oya(2400);
                this.O5 = oyaVar;
            }
            oyaVar.a();
            this.O5.e(false);
            oya oyaVar2 = this.O5;
            oyaVar2.u = iArr2;
            oyaVar2.t = true;
            oyaVar2.v = ave.I.o() ? 0.12f : 0.0f;
            this.O5.U = 0L;
            float f20 = -pm.M(2400.0f);
            int i22 = i9;
            if (SystemClock.uptimeMillis() - this.L5 < 80) {
                f = this.N5;
                f2 = 0.0f;
            } else {
                f = 0.0f;
                f2 = 0.0f;
            }
            float max3 = Math.max(f20, Math.min(f2, f));
            boolean z = max3 < ((float) (-pm.M(150.0f)));
            this.P5 = z ? max3 : 0.0f;
            this.Q5 = AnimationUtils.currentAnimationTimeMillis();
            float f21 = z ? 0.12f : 0.2f;
            oya oyaVar3 = this.O5;
            oyaVar3.T = 0.0f;
            oyaVar3.S = 0.0f;
            float f22 = i22;
            float min = Math.min(1.0f, 1400.0f / f22);
            float f23 = pm.p;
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
                        if (x3(i32 + 3) > (((i30 * 0.7f) / 255.0f) + f25) * min) {
                            i6 = i23;
                            f13 = f18;
                            i25 = i31;
                        } else {
                            float x32 = x3(i32 + 11);
                            float x33 = x3(i32 + 12);
                            float x34 = x3(i32 + 14);
                            float f27 = i27 + f17;
                            float f28 = x32 - 0.5f;
                            i5 = i27;
                            float f29 = max2;
                            float f30 = (f28 * f29) + f27;
                            float f31 = i23 + f18;
                            i6 = i23;
                            float f32 = x33 - 0.5f;
                            float f33 = (f32 * f29) + f31;
                            float f34 = this.U5;
                            f10 = f21;
                            f11 = min;
                            float i33 = Utilities.i((f30 - f34) / (this.V5 - f34), 1.0f, 0.0f);
                            float f35 = (0.03f * x34) + (i33 * f10) + 0.04f;
                            float min2 = (Math.min(f35, 0.09f) * this.P5) + f30;
                            f12 = f24;
                            float y = c50.y(f32, 3.0f, f23, f12);
                            float y2 = c50.y(f28, 2.0f, f23, measuredHeight);
                            if (z2) {
                                A = B3(min2, f33, y, y2, max3, x3(i32 + 15));
                                f13 = f18;
                                f14 = f17;
                                this.O5.k(min2, f33, vp1.g(x32, 0.2f, 0.38f, min2 - y, y), Math.min(f33, measuredHeight) - (((x34 * 10.0f) + 6.0f) * f23), y, y2, A, f35, w3(iArr6, y3(i28)));
                                oya oyaVar4 = this.O5;
                                float abs = (Math.abs(y - min2) * 1.35f) / A;
                                oyaVar4.f(Math.max(-abs, Math.min(abs, max3)));
                            } else {
                                f13 = f18;
                                f14 = f17;
                                A = loa.A(i33, 0.16f, 0.92f, (x3(i32 + 15) * 0.16f) + 0.5f);
                                this.O5.k(min2, f33, vp1.g(x32, 0.25f, f25, f12 - min2, min2), Math.min(f33, measuredHeight) - (((x34 * 22.0f) + 8.0f) * f23), y, y2, A, f35, w3(iArr6, y3(i28)));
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
                        if (x3(i40 + 5) <= (((i39 * 0.7f) / 255.0f) + 0.3f) * f40) {
                            float x35 = x3(i40 + 6);
                            float x36 = x3(i40 + 7);
                            float x37 = x3(i40 + 8);
                            i = i8;
                            float f41 = x35 - 0.5f;
                            int i41 = i24;
                            float f42 = max2;
                            float f43 = (f41 * f42) + f38 + i36;
                            i3 = max2;
                            float f44 = f36 + i34;
                            i2 = i34;
                            float f45 = x36 - 0.5f;
                            float f46 = (f42 * f45) + f44;
                            float f47 = f43 - f3;
                            float f48 = f46 - f37;
                            float sqrt = (float) Math.sqrt((f48 * f48) + (f47 * f47));
                            if (sqrt < pm.M(1.0f)) {
                                double d = x37 * 3.141592653589793d * 2.0d;
                                float cos = (float) Math.cos(d);
                                f6 = (float) Math.sin(d);
                                f7 = cos;
                            } else {
                                f6 = f48 / sqrt;
                                f7 = f47 / sqrt;
                            }
                            float x38 = ((x3(i40 + 9) * 13.0f) + 7.0f) * f23 * (z2 ? 0.6f : 1.0f);
                            float f49 = x37 * 0.05f;
                            float f50 = f7;
                            float min4 = (Math.min(f49, 0.09f) * this.P5) + f43;
                            float y3 = c50.y(f45, 3.0f, f23, f39);
                            float y4 = c50.y(f41, 2.0f, f23, measuredHeight);
                            if (z2) {
                                f8 = f49;
                                f5 = max3;
                                x3 = B3(min4, f46, y3, y4, max3, x3(i40 + 10)) * 1.08f;
                                f4 = f23;
                                f9 = f6;
                                this.O5.k(min4, f46, vp1.g(x35, 0.2f, 0.38f, min4 - y3, y3), Math.min(f46, measuredHeight) - (((x36 * 10.0f) + 6.0f) * f4), y3, y4, x3, f8, w3(iArr6, y3(i38)));
                                oya oyaVar5 = this.O5;
                                float abs2 = (Math.abs(y3 - min4) * 1.35f) / x3;
                                oyaVar5.f(Math.max(-abs2, Math.min(abs2, f5)));
                            } else {
                                f8 = f49;
                                f4 = f23;
                                f9 = f6;
                                f5 = max3;
                                x3 = (x3(i40 + 10) * 0.2f) + 0.56f;
                                this.O5.k(min4, f46, vp1.g(x35, 0.25f, 0.3f, f39 - min4, min4), Math.min(f46, measuredHeight) - (((x36 * 22.0f) + 8.0f) * f4), y3, y4, x3, f8, w3(iArr6, y3(i38)));
                            }
                            oya oyaVar6 = this.O5;
                            int i42 = oyaVar6.D;
                            int i43 = ((i42 + r15) - 1) % oyaVar6.c;
                            oyaVar6.x[i43] = f50 * x38;
                            oyaVar6.y[i43] = f9 * x38;
                            i4 = i41 + 1;
                            fArr2[i41] = (x3 * 0.95f) + f8;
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
            F2();
            float f54 = this.Y5 + 260.0f + 16.0f;
            ValueAnimator ofFloat = ValueAnimator.ofFloat(0.0f, f54);
            ofFloat.setDuration((long) f54);
            ofFloat.setInterpolator(new LinearInterpolator());
            ofFloat.addUpdateListener(new sv1(this, this.d2, pm.M(3.0f) + pm.M(12.0f), this.F2));
            ofFloat.addListener(new ow1(this));
            return ofFloat;
        } catch (Throwable unused) {
            return null;
        }
    }

    public final boolean f1(View view) {
        if (view == null || view.getVisibility() != 0) {
            return false;
        }
        if (view != this.j2) {
            return view.getAlpha() > 0.01f && view.getScaleX() > 0.01f;
        }
        return true;
    }

    public final void f2(z77 z77Var, nu1 nu1Var, z77 z77Var2) {
        z77 z77Var3;
        wu1 wu1Var = this.H3;
        boolean z = (wu1Var == null || !wu1Var.d8() || this.M3 == z77Var2) ? false : true;
        if (z77Var != null) {
            if (this.O3 == null && (z77Var3 = this.e3) != this.L3) {
                this.O3 = z77Var3;
            }
            this.L3 = z77Var;
            this.N3 = nu1Var;
            this.M3 = z77Var2;
            if (wu1Var == null || !wu1Var.B4 || wu1Var.q4 != z77Var) {
                R1(z77Var, true, true);
            }
        } else if (this.L3 == this.e3) {
            this.L3 = null;
            this.M3 = null;
            this.N3 = null;
            R1(this.O3, true, false);
            this.O3 = null;
        } else {
            this.L3 = null;
            this.N3 = null;
            this.M3 = null;
        }
        M(true);
        vy1 vy1Var = this.R3;
        e0d r0 = vy1Var != null ? vy1Var.r0() : null;
        MediaController x = MediaController.x();
        z77 threadMessage = getThreadMessage();
        x.q1 = z77Var;
        x.r1 = threadMessage;
        x.s1 = r0;
        G2(z);
    }

    public final boolean f3() {
        vy1 vy1Var;
        return q3() && (vy1Var = this.R3) != null && !vy1Var.y0() && this.I3 == zhf.h(this.U).e();
    }

    public final void g0() {
        t9 = new WeakReference(this);
        l lVar = this.G2;
        cqa cqaVar = this.e2;
        if (lVar == null) {
            l lVar2 = new l(this, getContext());
            this.G2 = lVar2;
            lVar2.setVisibility(8);
            cqaVar.addView(this.G2, g2i.e(-1, -2, 80));
        }
        if (this.F2 != null) {
            return;
        }
        RecordCircle recordCircle = new RecordCircle(getContext());
        this.F2 = recordCircle;
        recordCircle.setVisibility(8);
        cqaVar.addView(this.F2, g2i.e(-1, -2, 80));
        n nVar = new n(this, getContext());
        this.U7 = nVar;
        cqaVar.addView(nVar, cqaVar.indexOfChild(this.F2), g2i.e(ws7.P2, ws7.P2, 51));
    }

    public final boolean g1() {
        return e() || this.i9.f;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final void g2(int i, boolean z) {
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
                ofFloat.addUpdateListener(new nv1(this, (byte) 11));
                this.z0.addListener(new ow1(this, z2, b));
                this.z0.setDuration(220L);
                this.z0.setInterpolator(t43.f);
                this.z0.start();
            } else {
                this.A0 = z2 ? 1.0f : 0.0f;
                ny1 ny1Var = this.Y0;
                if (ny1Var != null) {
                    ny1Var.Y();
                }
            }
        }
        this.J2 = i;
    }

    public final boolean g3() {
        return f3() ? this.w7 : this.S;
    }

    public kb getAdjustPanLayoutHelper() {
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

    public bv1 getBotWebViewButton() {
        if (this.o0 == null) {
            bv1 bv1Var = new bv1(getContext());
            this.o0 = bv1Var;
            bv1Var.setVisibility(8);
            Y();
            this.o0.setBotMenuButton(this.p0);
            this.q2.addView(this.o0, g2i.e(-1, -1, 80));
        }
        return this.o0;
    }

    public int getCursorPosition() {
        ux1 ux1Var = this.I0;
        if (ux1Var == null) {
            return 0;
        }
        return ux1Var.getSelectionStart();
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

    @Override // zhb
    public float getEditFieldBottomOffset() {
        if (this.I0 == null) {
            return 0.0f;
        }
        return ((FrameLayout.LayoutParams) r1.getLayoutParams()).bottomMargin - pm.M(1.5f);
    }

    @Override // zhb
    public Editable getEditText() {
        ux1 ux1Var = this.I0;
        if (ux1Var == null) {
            return null;
        }
        return ux1Var.getText();
    }

    public z77 getEditingMessageObject() {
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

    public w34 getEmojiView() {
        return this.Y0;
    }

    public float getExitTransition() {
        return this.d5;
    }

    @Override // zhb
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
        d87 d87Var;
        b87 b87Var;
        wu1 wu1Var = this.H3;
        int size = (wu1Var == null || (d87Var = wu1Var.C5) == null || (b87Var = d87Var.b) == null) ? 0 : b87Var.g.size();
        ux1 ux1Var = this.I0;
        if (ux1Var == null || TextUtils.isEmpty(ux1Var.getText())) {
            if (this.V3 == null) {
            }
            size++;
        } else {
            String obj = this.I0.getText().toString();
            tq3 tq3Var = hba.M;
            String trim = obj.trim();
            if (trim.length() != 0) {
                while (obj.startsWith("\n")) {
                    obj = obj.substring(1);
                }
                while (obj.endsWith("\n")) {
                    obj = os2.n(1, 0, obj);
                }
                trim = obj;
            }
            int x1 = gg7.w1(this.V.a).x1();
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
        ez1 ez1Var = this.c1;
        if (ez1Var == null || !ez1Var.a) {
            return 0L;
        }
        return ez1Var.d;
    }

    public z77 getReplyingMessageObject() {
        return this.L3;
    }

    public int getRestingFieldHeight() {
        ux1 ux1Var = this.I0;
        if (ux1Var == null) {
            return pm.M(44.0f);
        }
        FrameLayout.LayoutParams layoutParams = (FrameLayout.LayoutParams) ux1Var.getLayoutParams();
        return Math.max(pm.M(44.0f), this.I0.getLineHeight() + this.I0.getPaddingBottom() + this.I0.getPaddingTop() + layoutParams.topMargin + layoutParams.bottomMargin);
    }

    public int getSelectionLength() {
        ux1 ux1Var = this.I0;
        if (ux1Var == null) {
            return 0;
        }
        try {
            return ux1Var.getSelectionEnd() - this.I0.getSelectionStart();
        } catch (Exception e) {
            qe4.g(e, true);
            return 0;
        }
    }

    public View getSendButton() {
        return getSendButtonInternal().getVisibility() == 0 ? getSendButtonInternal() : this.d1;
    }

    public View getSendButtonInternal() {
        return this.N0;
    }

    public ha7 getSendMessageSuggestionParams() {
        wu1 wu1Var = this.H3;
        if (wu1Var != null) {
            return wu1Var.D5;
        }
        return null;
    }

    public long getSendMonoForumPeerId() {
        wu1 wu1Var = this.H3;
        if (wu1Var != null) {
            return wu1Var.t7();
        }
        return 0L;
    }

    public sba getSenderSelectView() {
        return this.t0;
    }

    public cqa getSizeNotifierLayout() {
        return this.e2;
    }

    public float getSlideToCancelProgress() {
        return this.a5;
    }

    public CharSequence getSlowModeTimer() {
        if (this.K0 > 0) {
            return ((kpa) this.J0.c).getText();
        }
        return null;
    }

    public long getStarsPrice() {
        wu1 wu1Var = this.H3;
        return wu1Var != null ? wu1Var.getMessagesController().Q1(wu1Var.a()) : gg7.w1(this.U).Q1(this.I3);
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
        tL_textWithEntities.entities = cw6.e0(zhf.w0).Z(charSequenceArr, true, true);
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

    public vcf getTrendingStickersAlert() {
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
        if (this.h1 != null || getContext() == null) {
            return;
        }
        c6 c6Var = new c6(getContext(), (byte) 6);
        this.h1 = c6Var;
        c6Var.setClipChildren(false);
        this.h1.setVisibility(8);
        this.q2.addView(this.h1, g2i.c(44.0f, -1));
        this.h1.setOnTouchListener(new s8((byte) 26));
        c6 c6Var2 = this.h1;
        SlideTextView slideTextView = new SlideTextView(getContext());
        this.c2 = slideTextView;
        c6Var2.addView(slideTextView, g2i.d(-1, -1.0f, 0, 45.0f, 0.0f, 0.0f, 0.0f));
        LinearLayout linearLayout = new LinearLayout(getContext());
        this.d = linearLayout;
        linearLayout.setOrientation(0);
        this.d.setPadding(pm.M(13.0f), 0, 0, 0);
        this.d.setFocusable(false);
        LinearLayout linearLayout2 = this.d;
        az1 az1Var = new az1(this, getContext());
        this.d2 = az1Var;
        linearLayout2.addView(az1Var, g2i.t(28, 28, 16, 0, 0, 0, 0));
        this.d2.e(l0());
        this.d2.setOnClickListener(new rv1(this, (byte) 0));
        LinearLayout linearLayout3 = this.d;
        ez1 ez1Var = new ez1(this, getContext());
        this.c1 = ez1Var;
        linearLayout3.addView(ez1Var, g2i.t(-1, -1, 16, 6, 0, 0, 0));
        this.h1.addView(this.d, g2i.e(-1, -1, 16));
    }

    public final boolean h1() {
        View view = this.y2;
        return view != null && view.getVisibility() == 0;
    }

    public final void h2(boolean z, boolean z2, boolean z3, boolean z4) {
        final byte b = 1;
        kb kbVar = this.b0;
        if ((kbVar != null && kbVar.f) || this.d4 || this.Y0 == null) {
            return;
        }
        if (z3 || this.r4 != z) {
            this.r4 = z;
            vy1 vy1Var = this.R3;
            if (vy1Var != null) {
                vy1Var.E0();
            }
            Point point = pm.q;
            final int i = point.x > point.y ? this.q3 : this.p3;
            AnimatorSet animatorSet = this.t4;
            if (animatorSet != null) {
                animatorSet.cancel();
                this.t4 = null;
            }
            boolean z5 = this.r4;
            byte b2 = 3;
            ep epVar = this.C4;
            byte b3 = 2;
            qx1 qx1Var = this.l4;
            final byte b4 = 0;
            cqa cqaVar = this.e2;
            if (z5) {
                if (z4) {
                    ws7.e().k(ws7.l1, 1);
                }
                int height = cqaVar.getHeight();
                this.g2 = height;
                int M = ((((height - pm.m) - pm.n) - pm.M(6.0f)) - org.telegram.ui.ActionBar.a.getCurrentActionBarHeight()) - getHeight();
                this.v4 = M;
                if (this.J2 == 2) {
                    this.v4 = Math.min(M, pm.M(175.0f) + i);
                }
                if (this.d9 == null) {
                    this.Y0.getLayoutParams().height = this.v4;
                }
                cqaVar.requestLayout();
                if (this.l6) {
                    cqaVar.setForeground(new ac1(this));
                }
                ux1 ux1Var = this.I0;
                if (ux1Var != null) {
                    int selectionStart = ux1Var.getSelectionStart();
                    int selectionEnd = this.I0.getSelectionEnd();
                    ux1 ux1Var2 = this.I0;
                    ux1Var2.setText(ux1Var2.getText());
                    this.I0.setSelection(selectionStart, selectionEnd);
                }
                if (z2) {
                    AnimatorSet animatorSet2 = new AnimatorSet();
                    vbg vbgVar = this.d9;
                    int i2 = this.v4 - i;
                    if (vbgVar != null) {
                        animatorSet2.playTogether(ValueAnimator.ofInt(-i2), ValueAnimator.ofInt(-(this.v4 - i)), ObjectAnimator.ofFloat(this.x4, "animationProgress", 1.0f));
                    } else {
                        animatorSet2.playTogether(ObjectAnimator.ofInt(this, qx1Var, -i2), ObjectAnimator.ofInt(this.Y0, qx1Var, -(this.v4 - i)), ObjectAnimator.ofFloat(this.x4, "animationProgress", 1.0f));
                    }
                    animatorSet2.setDuration(300L);
                    animatorSet2.setInterpolator(t43.f);
                    if (this.d9 == null) {
                        ((ObjectAnimator) animatorSet2.getChildAnimations().get(0)).addUpdateListener(new ValueAnimator.AnimatorUpdateListener(this) { // from class: ew1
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
                    animatorSet2.addListener(new pw1(this, b3));
                    this.t4 = animatorSet2;
                    this.Y0.setLayerType(2, null);
                    epVar.d();
                    this.u4 = 0.0f;
                    cqaVar.invalidate();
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
                vbg vbgVar2 = this.d9;
                if (vbgVar2 != null) {
                    ((ybg) vbgVar2).h(this.v4);
                }
            } else {
                if (z4) {
                    ws7.e().k(ws7.m1, 1);
                }
                if (z2) {
                    this.s4 = true;
                    AnimatorSet animatorSet3 = new AnimatorSet();
                    if (this.d9 != null) {
                        animatorSet3.playTogether(ValueAnimator.ofInt(0), ValueAnimator.ofInt(0), ObjectAnimator.ofFloat(this.x4, "animationProgress", 0.0f));
                    } else {
                        animatorSet3.playTogether(ObjectAnimator.ofInt(this, qx1Var, 0), ObjectAnimator.ofInt(this.Y0, qx1Var, 0), ObjectAnimator.ofFloat(this.x4, "animationProgress", 0.0f));
                    }
                    animatorSet3.setDuration(300L);
                    animatorSet3.setInterpolator(t43.f);
                    if (this.d9 == null) {
                        ((ObjectAnimator) animatorSet3.getChildAnimations().get(0)).addUpdateListener(new ValueAnimator.AnimatorUpdateListener(this) { // from class: ew1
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
                    animatorSet3.addListener(new so(this, i, b2));
                    this.u4 = 1.0f;
                    cqaVar.invalidate();
                    this.t4 = animatorSet3;
                    this.Y0.setLayerType(2, null);
                    epVar.d();
                    animatorSet3.start();
                } else {
                    this.u4 = 0.0f;
                    if (this.d9 == null) {
                        setTranslationY(0.0f);
                        this.Y0.setTranslationY(0.0f);
                        this.Y0.getLayoutParams().height = i;
                    }
                    cqaVar.requestLayout();
                    cqaVar.setForeground(null);
                    cqaVar.setWillNotDraw(false);
                    AnimatedArrowDrawable animatedArrowDrawable2 = this.x4;
                    if (animatedArrowDrawable2 != null) {
                        animatedArrowDrawable2.setAnimationProgress(0.0f);
                    }
                }
                vbg vbgVar3 = this.d9;
                if (vbgVar3 != null) {
                    ((ybg) vbgVar3).h(i);
                }
            }
            vw1 vw1Var = this.W0;
            if (vw1Var != null) {
                if (this.r4) {
                    vw1Var.setContentDescription(rf6.M0(2131754889, "AccDescrCollapsePanel"));
                } else {
                    vw1Var.setContentDescription(rf6.M0(2131754879, "AccDescrExpandPanel"));
                }
            }
        }
    }

    public final void h3() {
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

    @Override // android.view.View
    public final boolean hasOverlappingRendering() {
        return false;
    }

    public final void i0() {
        if (this.B2 != null || this.H3 == null) {
            return;
        }
        Drawable mutate = getContext().getResources().getDrawable(R.drawable.input_calendar1).mutate();
        Drawable mutate2 = getContext().getResources().getDrawable(R.drawable.input_calendar2).mutate();
        int i = ave.Fl;
        PorterDuff.Mode mode = PorterDuff.Mode.MULTIPLY;
        wue wueVar = this.N4;
        bwe.x(this, mutate, i, wueVar, mode);
        bwe.x(this, mutate2, ave.Uf, wueVar, mode);
        in2 in2Var = new in2(mutate, mutate2);
        dx1 dx1Var = new dx1(this, getContext());
        this.B2 = dx1Var;
        dx1Var.setImageDrawable(in2Var);
        this.B2.setVisibility(8);
        this.B2.setContentDescription(rf6.M0(2131745377, null));
        this.B2.setScaleType(ImageView.ScaleType.CENTER);
        dx1 dx1Var2 = this.B2;
        int i2 = ave.c6;
        bwe.R(dx1Var2, ave.d0(M0(i2), 1, -1), null, bwe.M(i2), wueVar);
        this.q2.addView(this.B2, 2, g2i.e(44, 44, 85));
        this.B2.setOnClickListener(new rv1(this, (byte) 5));
        this.B2.setTranslationX(0.0f);
    }

    public final void i1(TLRPC.Document document, String str, v77 v77Var, boolean z, int i, int i2, Object obj, Long l, boolean z2) {
        if (this.K0 > 0 && !e()) {
            vy1 vy1Var = this.R3;
            if (vy1Var != null) {
                cz1 cz1Var = this.J0;
                vy1Var.H0(cz1Var, ((kpa) cz1Var.c).getText(), true);
                return;
            }
            return;
        }
        if (this.J2 != 0) {
            g2(0, true);
            this.Y0.r(true);
            this.Y0.y();
        }
        h2(false, true, false, true);
        vy1 vy1Var2 = this.R3;
        e0d r0 = vy1Var2 != null ? vy1Var2.r0() : null;
        hba B = hba.B(this.U);
        long j = this.I3;
        z77 z77Var = this.L3;
        z77 threadMessage = getThreadMessage();
        nu1 nu1Var = this.N3;
        boolean z3 = obj instanceof dpd;
        wu1 wu1Var = this.H3;
        B.t0(document, str, j, z77Var, threadMessage, r0, nu1Var, v77Var, z, i, i2, z3, obj, wu1Var != null ? wu1Var.h7() : null, l.longValue(), getSendMonoForumPeerId(), getSendMessageSuggestionParams());
        vy1 vy1Var3 = this.R3;
        if (vy1Var3 != null) {
            vy1Var3.K(null, true, i, 0, 0L);
        }
        if (z2) {
            setFieldText("");
        }
        cw6.e0(this.U).d(0, obj, document, (int) (System.currentTimeMillis() / 1000), false);
    }

    public final void i2(boolean z, boolean z2) {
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
                int i = ave.Fl;
                PorterDuff.Mode mode = PorterDuff.Mode.MULTIPLY;
                wue wueVar = this.N4;
                bwe.s(imageView3, i, wueVar, mode);
                this.o2.setImageResource(R.drawable.input_suggest_paid_24);
                ImageView imageView4 = this.o2;
                int i2 = ave.c6;
                bwe.R(imageView4, ave.d0(M0(i2), 1, -1), null, bwe.M(i2), wueVar);
                if (this.o9) {
                    this.o2.setTranslationX(pm.M(42.0f));
                    this.r2.addView(this.o2, g2i.d(44, 44.0f, 85, 0.0f, 0.0f, 50.0f, 0.0f));
                } else {
                    this.h2.addView(this.o2, 0, g2i.o(44, 44));
                }
                this.o2.setOnClickListener(new rv1(this, b));
                this.o2.setContentDescription(rf6.M0(2131754917, null));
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
            ofFloat.addUpdateListener(new nv1(this, (byte) 16));
            this.q5.addListener(new ow1(this, z, b));
            this.q5.setDuration(220L);
            this.q5.setInterpolator(t43.h);
            this.q5.start();
        } else {
            this.o2.setScaleX(f);
            this.o2.setScaleY(f);
            this.o2.setAlpha(f2);
            if (this.o9) {
                this.o2.setVisibility(z ? 0 : 8);
            }
        }
        H2(this.t7);
        if (z3) {
            R(true);
        }
    }

    public final void i3(boolean z) {
        if (this.G7) {
            ValueAnimator[] valueAnimatorArr = {this.N7, this.O7, this.P7, this.Q7};
            for (int i = 0; i < 4; i++) {
                ValueAnimator valueAnimator = valueAnimatorArr[i];
                if (valueAnimator != null) {
                    valueAnimator.cancel();
                }
            }
            if (!z) {
                c3();
                return;
            }
            ma2 I0 = I0();
            if (I0 != null && !this.v8) {
                I0.setInputBubbleExtraAlpha(1.0f);
            }
            n3(this.v8 ? Math.max(0L, 1000 - (SystemClock.uptimeMillis() - this.u8)) : 0L);
        }
    }

    public final void j(TLRPC.Document document) {
        cw6.e0(this.U).c(document, (int) (System.currentTimeMillis() / 1000), true);
        ny1 ny1Var = this.Y0;
        if (ny1Var == null || document == null) {
            return;
        }
        boolean isEmpty = ny1Var.m1.isEmpty();
        ny1Var.W();
        if (isEmpty) {
            ny1Var.X(false);
        }
    }

    public final void j0() {
        if (this.t0 != null || getContext() == null) {
            return;
        }
        sba sbaVar = new sba(getContext());
        ImageReceiver imageReceiver = new ImageReceiver(sbaVar);
        sbaVar.a = imageReceiver;
        sbaVar.b = new nd0((wue) null);
        sbaVar.d = new Paint(1);
        Paint paint = new Paint(1);
        sbaVar.e = paint;
        imageReceiver.o0(pm.M(28.0f));
        paint.setStrokeWidth(pm.M(2.0f));
        paint.setStrokeCap(Paint.Cap.ROUND);
        paint.setStyle(Paint.Style.STROKE);
        sbaVar.updateColors();
        sbaVar.setContentDescription(rf6.a0("AccDescrSendAsPeer", null, 2131754770, ""));
        this.t0 = sbaVar;
        sbaVar.setOnClickListener(new rv1(this, (byte) 2));
        this.t0.setVisibility(8);
        this.q2.addView(this.t0, g2i.d(36, 36.0f, 83, 4.66f, 4.0f, 4.66f, 4.0f));
    }

    public final void j1(TL_keyboard.KeyboardButton keyboardButton) {
        wu1 wu1Var;
        boolean z = this.L3 != null && (wu1Var = this.H3) != null && wu1Var.B4 && wu1Var.b() == ((long) this.L3.j1());
        z77 z77Var = ((this.L3 == null || z) && !kr0.d(this.U, this.I3)) ? nth.y(this.I3) ? this.e3 : null : this.L3;
        z77 z77Var2 = this.L3;
        if (z77Var2 == null || z) {
            z77Var2 = this.e3;
        }
        boolean v0 = v0(keyboardButton, z77Var, z77Var2, null);
        if (this.L3 == null || z) {
            z77 z77Var3 = this.e3;
            if (z77Var3 != null && z77Var3.k.reply_markup.single_use) {
                if (v0) {
                    w1();
                } else {
                    p2(0, 0, true, true);
                }
                gg7.w1(this.U).d4.edit().putInt("answered_" + getTopicKeyString(), this.e3.j1()).commit();
            }
        } else {
            w1();
            R1(this.O3, true, false);
        }
        vy1 vy1Var = this.R3;
        if (vy1Var != null) {
            vy1Var.K(null, true, 0, 0, 0L);
        }
    }

    public final void j2(boolean z, boolean z2) {
        exf exfVar;
        if (!this.M1 || (exfVar = this.V1) == null) {
            this.W1 = false;
            return;
        }
        if (this.W1 == z && z2) {
            return;
        }
        this.W1 = z;
        ma9 ma9Var = this.l1;
        if (ma9Var != null) {
            exfVar.c(Math.round(Math.max(1.0f, (ma9Var.w - ma9Var.s) * ma9Var.r)));
        }
        if (z) {
            pm.r(this.Z1);
        } else if (this.V1.c.hasFocus()) {
            pm.x1(this.V1.c);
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
            ofFloat.addUpdateListener(new nv1(this, (byte) 17));
            this.Y1.setDuration(360L);
            this.Y1.setInterpolator(t43.h);
            this.Y1.start();
        } else {
            w(f);
        }
        U2();
        l lVar = this.G2;
        if (lVar != null) {
            lVar.invalidate();
        }
    }

    public final void j3() {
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

    public final void k(TLRPC.Document document) {
        b0();
        ny1 ny1Var = this.Y0;
        int i = ny1Var.g1;
        cw6.e0(i).d(0, null, document, (int) (System.currentTimeMillis() / 1000), false);
        boolean isEmpty = ny1Var.n1.isEmpty();
        ny1Var.n1 = cw6.e0(i).k0(0, true);
        p34 p34Var = ny1Var.C0;
        if (p34Var != null) {
            p34Var.f();
        }
        if (isEmpty) {
            ny1Var.X(false);
        }
    }

    public final void k0() {
        ValueAnimator valueAnimator = this.V6;
        if (valueAnimator != null) {
            valueAnimator.cancel();
            this.V6 = null;
        }
        if (!this.x3) {
            r0(false, false);
            return;
        }
        if (this.T6) {
            this.U6 = 1.0f;
            this.K1 = SystemClock.uptimeMillis() + 1500;
        }
        this.T6 = false;
    }

    public final sd k1() {
        sd sdVar = new sd(getContext());
        Drawable drawable = (Drawable) sdVar.b;
        sdVar.setBounds(0, 0, drawable.getIntrinsicWidth(), drawable.getIntrinsicHeight());
        pm.i3(new rd(sdVar, (byte) 2), 160L);
        return sdVar;
    }

    public final void k2(boolean z) {
        wu1 wu1Var;
        xo3 xo3Var;
        byte b = 1;
        boolean z2 = (z || this.v2) && (wu1Var = this.H3) != null && !wu1Var.B() && ((xo3Var = this.m1) == null || !xo3Var.q()) && !X0();
        if (this.w6 != z2) {
            if (z2) {
                gg7.w1(this.U).U1().b();
            }
            this.w6 = z2;
            ImageView imageView = this.l2;
            imageView.setVisibility(0);
            imageView.animate().alpha(z2 ? 1.0f : 0.0f).scaleX(z2 ? 1.0f : 0.6f).scaleY(z2 ? 1.0f : 0.6f).setInterpolator(t43.h).setDuration(420L).withEndAction(new tv1(this, z2, b)).start();
            if (!z2) {
                wj5 wj5Var = this.Q;
                if (wj5Var != null) {
                    wj5Var.f(true);
                    this.Q = null;
                    return;
                }
                return;
            }
            sd sdVar = this.k2;
            Objects.requireNonNull(sdVar);
            imageView.postDelayed(new rd(sdVar, (byte) 1), 220L);
            wj5 wj5Var2 = this.Q;
            if (wj5Var2 != null) {
                wj5Var2.f(true);
                this.Q = null;
            }
            if (gg7.g1().getInt("aihintshown", 0) < 3) {
                wj5 wj5Var3 = new wj5(getContext(), 3);
                this.Q = wj5Var3;
                wj5Var3.r(true);
                this.Q.v(rf6.M0(2131754989, null));
                setHintGlass(this.Q);
                this.Q.q(0.0f, (imageView.getWidth() / 2.0f) + pm.M(4.0f));
                addView(this.Q, g2i.d(-1, 200.0f, 48, 0.0f, -196.0f, 0.0f, 0.0f));
                wj5 wj5Var4 = this.Q;
                wj5Var4.u0 = new zv1(this, wj5Var3, b);
                wj5Var4.d = 4000L;
                wj5Var4.y();
                gg7.g1().edit().putInt("aihintshown", gg7.g1().getInt("aihintshown", 0) + 1).apply();
            }
        }
    }

    public final void l(ImageView imageView) {
        if (imageView != null) {
            ArrayList arrayList = this.K8;
            if (arrayList.contains(imageView)) {
                return;
            }
            arrayList.add(imageView);
            if (this.J8 && ave.h1(this.N4)) {
                imageView.setLayerType(2, this.H8);
            }
        }
    }

    public final boolean l0() {
        if (this.o1) {
            return (this.W2 && this.g1) ? false : true;
        }
        return false;
    }

    public final float l1(FrameLayout frameLayout) {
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
        return frameLayout.getHeight() - pm.M(44.0f);
    }

    public final void l2(boolean z) {
        if (this.Q2 || this.N0 == null || getWidth() == 0) {
            return;
        }
        ux1 ux1Var = this.I0;
        Editable text = ux1Var != null ? ux1Var.getText() : null;
        if (text == null || TextUtils.isEmpty(text.toString().trim()) || this.T3 != null || d1()) {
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
        SharedPreferences g1 = gg7.g1();
        if (g1.getInt(sb2, 0) < 2) {
            wj5 wj5Var = this.I6;
            if (wj5Var != null && wj5Var.c0 && this.J6 == z) {
                return;
            }
            byte b2 = 1;
            g1.edit().putInt(sb2, g1.getInt(sb2, 0) + 1).apply();
            this.J6 = z;
            wj5 wj5Var2 = this.I6;
            if (wj5Var2 != null) {
                wj5Var2.f(true);
                this.I6 = null;
            }
            wj5 wj5Var3 = new wj5(getContext(), 3);
            this.I6 = wj5Var3;
            wj5Var3.s(13.0f);
            setHintGlass(wj5Var3);
            wj5Var3.r(true);
            wj5Var3.v(pm.X2(rf6.M0(z ? 2131755005 : 2131755006, null)));
            addView(wj5Var3, g2i.d(-1, 200.0f, 48, 0.0f, 0.0f, 0.0f, 0.0f));
            D1(wj5Var3);
            getViewTreeObserver().addOnPreDrawListener(new y(this, wj5Var3, b2));
            wj5Var3.u0 = new zv1(this, wj5Var3, b);
            wj5Var3.d = 3500L;
            wj5Var3.y();
        }
    }

    public final void m(boolean z) {
        wu1 wu1Var;
        if (this.C6 >= 0) {
            ConnectionsManager.getInstance(this.U).cancelRequest(this.C6, true);
            this.C6 = -1;
        }
        ex1 ex1Var = this.F6;
        if (ex1Var != null) {
            pm.r(ex1Var);
            this.F6 = null;
        }
        this.D6 = false;
        od odVar = this.A6;
        if (odVar != null) {
            odVar.e(false);
        }
        o();
        if (!z || (wu1Var = this.H3) == null) {
            return;
        }
        j41.b0(wu1Var).Q(R.raw.error, 36, "Couldn't rewrite the message. It wasn't sent.").j();
    }

    public final boolean m0(View view, float[] fArr) {
        if (view == null || view.getWidth() <= 0 || !(view.getParent() instanceof View)) {
            return false;
        }
        ((View) view.getParent()).getLocationInWindow(this.g7);
        fArr[0] = (view.getWidth() / 2.0f) + view.getX() + r4[0];
        fArr[1] = (view.getHeight() / 2.0f) + view.getY() + r4[1];
        return true;
    }

    public final void m2() {
        wu1 wu1Var = this.H3;
        if (wu1Var == null || !gd2.V(wu1Var.e)) {
            return;
        }
        j41.b0(wu1Var).f(gg7.w1(this.U).r4.z1.f(), new jv1(this, (byte) 13)).j();
    }

    public final void m3() {
        RectF rectF = this.z8;
        RectF rectF2 = this.y8;
        int[] iArr = this.c8;
        int[] iArr2 = this.d8;
        Bitmap bitmap = this.w8;
        if (bitmap != null) {
            bitmap.recycle();
            this.w8 = null;
        }
        fx1 fx1Var = this.j1;
        if (fx1Var == null || fx1Var.getWidth() <= 0 || fx1Var.getHeight() <= 0 || !fx1Var.isShown()) {
            return;
        }
        try {
            this.w8 = Bitmap.createBitmap(fx1Var.getWidth(), fx1Var.getHeight(), Bitmap.Config.ARGB_8888);
            fx1Var.draw(new Canvas(this.w8));
            fx1Var.getLocationInWindow(iArr2);
            getLocationInWindow(iArr);
            rectF2.set(iArr2[0] - iArr[0], iArr2[1] - iArr[1], r7 + fx1Var.getWidth(), (iArr2[1] - iArr[1]) + fx1Var.getHeight());
            rectF.set(rectF2);
            if (fx1Var.a0) {
                fx1Var.g(rectF);
                float e = fx1Var.e();
                rectF.left = e;
                rectF.right = Math.max(e, fx1Var.f());
                rectF.offset(rectF2.left, rectF2.top);
            }
        } catch (Throwable unused) {
            this.w8 = null;
        }
    }

    public final long n() {
        wu1 wu1Var = this.H3;
        return wu1Var != null ? wu1Var.a() : this.I3;
    }

    public final void n0() {
        c6 c6Var = this.h1;
        if (c6Var == null || !(c6Var.getLayoutParams() instanceof FrameLayout.LayoutParams)) {
            return;
        }
        FrameLayout.LayoutParams layoutParams = (FrameLayout.LayoutParams) this.h1.getLayoutParams();
        int i = l0() ? 80 : 0;
        if (layoutParams.gravity != i) {
            layoutParams.gravity = i;
            this.h1.setLayoutParams(layoutParams);
        }
    }

    public final void n1() {
        m(false);
        vwf vwfVar = this.u1;
        byte b = 1;
        if (vwfVar != null) {
            vwfVar.j("destroy", true);
            ywf ywfVar = vwfVar.h;
            if (ywfVar != null) {
                pm.F2(ywfVar);
                vwfVar.h = null;
            }
            lwf lwfVar = vwfVar.R;
            if (lwfVar != null) {
                pm.F2(lwfVar);
                vwfVar.R = null;
            }
            this.u1 = null;
        }
        if (this.p1) {
            this.p1 = false;
            DictationAsr.t0(this.t1);
        }
        xo3 xo3Var = this.m1;
        if (xo3Var != null) {
            DictationAsr.t0(xo3Var.q0);
            xo3Var.n();
            gq3 gq3Var = xo3Var.I;
            if (gq3Var != null) {
                gq3Var.a();
            }
            ma2 ma2Var = xo3Var.e0;
            if (ma2Var != null) {
                ma2Var.f = null;
            }
            pm.F2(xo3Var.s);
            pm.F2(xo3Var.w);
            this.m1 = null;
        }
        ma9 ma9Var = this.l1;
        if (ma9Var != null) {
            ma9Var.W = true;
            bof bofVar = ma9Var.n;
            if (bofVar != null) {
                bofVar.t0(false);
                ma9Var.n.l0();
                ma9Var.n = null;
            }
        }
        if (this.l1 != null && this.T3 != null) {
            cw6 e0 = cw6.e0(this.U);
            long j = this.I3;
            wu1 wu1Var = this.H3;
            long b2 = (wu1Var == null || !wu1Var.B4) ? 0L : wu1Var.b();
            ma9 ma9Var2 = this.l1;
            float audioLeft = ma9Var2 == null ? 0.0f : ma9Var2.getAudioLeft();
            ma9 ma9Var3 = this.l1;
            e0.f2(audioLeft, ma9Var3 == null ? 1.0f : ma9Var3.getAudioRight(), j, b2);
        }
        this.Q2 = true;
        ws7.f(this.U).n(this, ws7.n2);
        ws7.f(this.U).n(this, ws7.q2);
        ws7.f(this.U).n(this, ws7.r2);
        ws7.f(this.U).n(this, ws7.o2);
        ws7.f(this.U).n(this, ws7.d6);
        ws7.f(this.U).n(this, ws7.g4);
        ws7.f(this.U).n(this, ws7.p2);
        ws7.f(this.U).n(this, ws7.m2);
        ws7.f(this.U).n(this, ws7.s);
        ws7.f(this.U).n(this, ws7.t2);
        ws7.f(this.U).n(this, ws7.v2);
        ws7.f(this.U).n(this, ws7.g2);
        ws7.f(this.U).n(this, ws7.B0);
        ws7.f(this.U).n(this, ws7.K);
        ws7.f(this.U).n(this, ws7.p1);
        ws7.f(this.U).n(this, ws7.u2);
        ws7.f(this.U).n(this, ws7.U2);
        ws7.f(this.U).n(this, ws7.b3);
        ws7.f(this.U).n(this, ws7.o5);
        ws7.f(this.U).n(this, ws7.W3);
        ws7.e().n(this, ws7.r4);
        ny1 ny1Var = this.Y0;
        if (ny1Var != null) {
            ny1Var.z();
        }
        fw1 fw1Var = this.L0;
        if (fw1Var != null) {
            pm.r(fw1Var);
            this.L0 = null;
        }
        PowerManager.WakeLock wakeLock = this.i3;
        if (wakeLock != null) {
            try {
                wakeLock.release();
                this.i3 = null;
            } catch (Exception e) {
                qe4.g(e, true);
            }
        }
        if (this.o3 && !this.g1) {
            pm.h3(new p9(this.G3, b));
        }
        cqa cqaVar = this.e2;
        if (cqaVar != null) {
            cqaVar.setDelegate(null);
        }
        kx1 kx1Var = this.u0;
        if (kx1Var != null) {
            kx1Var.e = false;
            kx1Var.dismiss();
        }
    }

    public boolean n2(Runnable runnable) {
        return false;
    }

    public final void n3(long j) {
        ValueAnimator valueAnimator = this.R7;
        if (valueAnimator != null) {
            valueAnimator.removeAllListeners();
            this.R7.removeAllUpdateListeners();
            this.R7.cancel();
        }
        this.M7 = 1.0f;
        ValueAnimator ofFloat = ValueAnimator.ofFloat(1.0f, 0.0f);
        this.R7 = ofFloat;
        ofFloat.addUpdateListener(new nv1(this, (byte) 0));
        this.R7.setStartDelay(j);
        this.R7.setDuration(this.v8 ? 250L : 200L);
        this.R7.setInterpolator(this.v8 ? t43.j : t43.h);
        this.R7.addListener(new pw1(this, (byte) 14));
        this.R7.start();
    }

    public final void o() {
        od odVar = this.A6;
        if (odVar == null || !odVar.d) {
            return;
        }
        odVar.d = false;
        odVar.d();
    }

    public final void o0() {
        RecordCircle recordCircle;
        if (this.x3 || ((recordCircle = this.F2) != null && ChatActivityEnterView.this.m5)) {
            this.x3 = false;
            this.a2 = 0L;
            this.G1 = true;
            try {
                L2(2, true);
                this.G1 = false;
                pm.i3(new fw1(this, (byte) 20), 120L);
            } catch (Throwable th) {
                this.G1 = false;
                throw th;
            }
        }
    }

    public final void o2() {
        p2(1, 0, true, true);
    }

    public final void o3(boolean z) {
        fx1 fx1Var = this.j1;
        if (fx1Var == null || !(fx1Var.getLayoutParams() instanceof FrameLayout.LayoutParams)) {
            return;
        }
        FrameLayout.LayoutParams layoutParams = (FrameLayout.LayoutParams) this.j1.getLayoutParams();
        int M = pm.M((z || this.M1) ? 45.0f : 56.0f);
        int M2 = pm.M((z || this.M1) ? 5.0f : 8.0f);
        if (layoutParams.leftMargin == M && layoutParams.rightMargin == M2) {
            return;
        }
        layoutParams.leftMargin = M;
        layoutParams.rightMargin = M2;
        this.j1.setLayoutParams(layoutParams);
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void onAttachedToWindow() {
        super.onAttachedToWindow();
        L();
    }

    @Override // android.view.View
    public final void onConfigurationChanged(Configuration configuration) {
        super.onConfigurationChanged(configuration);
        kx1 kx1Var = this.u0;
        if (kx1Var != null) {
            kx1Var.e = false;
            kx1Var.dismiss();
        }
    }

    @Override // android.view.View
    public final void onDraw(Canvas canvas) {
        x0(canvas, true);
    }

    @Override // android.view.ViewGroup
    public boolean onInterceptTouchEvent(MotionEvent motionEvent) {
        View Y;
        if (this.x3) {
            getParent().requestDisallowInterceptTouchEvent(true);
        }
        if (motionEvent.getAction() == 0 && (Y = pm.Y(this, motionEvent.getX(), motionEvent.getY())) != this.P && Y != this.Q) {
            P0();
        }
        return super.onInterceptTouchEvent(motionEvent);
    }

    @Override // android.widget.FrameLayout, android.view.ViewGroup, android.view.View
    public void onLayout(boolean z, int i, int i2, int i3, int i4) {
        sx1 sx1Var;
        super.onLayout(z, i, i2, i3, i4);
        if (this.T8 == -1 || (sx1Var = this.q0) == null) {
            return;
        }
        l86 l86Var = (l86) sx1Var.c.getLayoutManager();
        if (l86Var != null) {
            l86Var.g1(this.T8, this.U8);
        }
        this.T8 = -1;
    }

    @Override // android.widget.FrameLayout, android.view.View
    public final void onMeasure(int i, int i2) {
        rw1 rw1Var = this.r2;
        int measuredHeight = rw1Var.getMeasuredHeight();
        sq0 sq0Var = this.p0;
        ImageView imageView = this.V0;
        tw1 tw1Var = this.U0;
        int i3 = 0;
        if (sq0Var == null || sq0Var.getTag() == null) {
            sba sbaVar = this.t0;
            if (sbaVar == null || sbaVar.getVisibility() != 0) {
                ((ViewGroup.MarginLayoutParams) tw1Var.getLayoutParams()).leftMargin = pm.M(3.0f);
                if (imageView != null) {
                    ((ViewGroup.MarginLayoutParams) imageView.getLayoutParams()).leftMargin = pm.M(3.0f);
                }
                ux1 ux1Var = this.I0;
                if (ux1Var != null) {
                    ((ViewGroup.MarginLayoutParams) ux1Var.getLayoutParams()).leftMargin = pm.M(50.0f);
                }
                xn9 xn9Var = this.u2;
                if (xn9Var != null) {
                    ((ViewGroup.MarginLayoutParams) xn9Var.getLayoutParams()).leftMargin = pm.M(50.0f);
                }
            } else {
                int i4 = this.t0.getLayoutParams().width;
                this.t0.measure(View.MeasureSpec.makeMeasureSpec(i4, TLObject.FLAG_30), View.MeasureSpec.makeMeasureSpec(this.t0.getLayoutParams().height, TLObject.FLAG_30));
                ((ViewGroup.MarginLayoutParams) tw1Var.getLayoutParams()).leftMargin = pm.M(7.0f) + i4;
                if (imageView != null) {
                    ((ViewGroup.MarginLayoutParams) imageView.getLayoutParams()).leftMargin = pm.M(7.0f) + i4;
                }
                ux1 ux1Var2 = this.I0;
                if (ux1Var2 != null) {
                    ((ViewGroup.MarginLayoutParams) ux1Var2.getLayoutParams()).leftMargin = pm.M(54.0f) + i4;
                }
                xn9 xn9Var2 = this.u2;
                if (xn9Var2 != null) {
                    ((ViewGroup.MarginLayoutParams) xn9Var2.getLayoutParams()).leftMargin = pm.M(54.0f) + i4;
                }
            }
        } else {
            this.p0.measure(i, i2);
            ViewGroup.MarginLayoutParams marginLayoutParams = (ViewGroup.MarginLayoutParams) tw1Var.getLayoutParams();
            int M = pm.M(10.0f);
            sq0 sq0Var2 = this.p0;
            marginLayoutParams.leftMargin = M + (sq0Var2 == null ? 0 : sq0Var2.getMeasuredWidth());
            if (imageView != null) {
                ViewGroup.MarginLayoutParams marginLayoutParams2 = (ViewGroup.MarginLayoutParams) imageView.getLayoutParams();
                int M2 = pm.M(10.0f);
                sq0 sq0Var3 = this.p0;
                marginLayoutParams2.leftMargin = M2 + (sq0Var3 == null ? 0 : sq0Var3.getMeasuredWidth());
            }
            ux1 ux1Var3 = this.I0;
            if (ux1Var3 != null) {
                ViewGroup.MarginLayoutParams marginLayoutParams3 = (ViewGroup.MarginLayoutParams) ux1Var3.getLayoutParams();
                int M3 = pm.M(57.0f);
                sq0 sq0Var4 = this.p0;
                marginLayoutParams3.leftMargin = M3 + (sq0Var4 == null ? 0 : sq0Var4.getMeasuredWidth());
            }
            xn9 xn9Var3 = this.u2;
            if (xn9Var3 != null) {
                ViewGroup.MarginLayoutParams marginLayoutParams4 = (ViewGroup.MarginLayoutParams) xn9Var3.getLayoutParams();
                int M4 = pm.M(57.0f);
                sq0 sq0Var5 = this.p0;
                marginLayoutParams4.leftMargin = M4 + (sq0Var5 == null ? 0 : sq0Var5.getMeasuredWidth());
            }
        }
        if (X0() && !this.p7) {
            ((ViewGroup.MarginLayoutParams) this.j7.getLayoutParams()).leftMargin = pm.M(48.0f) + ((ViewGroup.MarginLayoutParams) tw1Var.getLayoutParams()).leftMargin;
            ux1 ux1Var4 = this.I0;
            if (ux1Var4 != null) {
                ((ViewGroup.MarginLayoutParams) ux1Var4.getLayoutParams()).leftMargin = pm.M(14.0f);
            }
            xn9 xn9Var4 = this.u2;
            if (xn9Var4 != null) {
                ((ViewGroup.MarginLayoutParams) xn9Var4.getLayoutParams()).leftMargin = pm.M(6.0f);
            }
        }
        C2();
        super.onMeasure(i, i2);
        bv1 bv1Var = this.o0;
        if (bv1Var != null) {
            sq0 sq0Var6 = this.p0;
            if (sq0Var6 != null) {
                bv1Var.setMeasuredButtonWidth(sq0Var6.getMeasuredWidth());
            }
            this.o0.getLayoutParams().height = getMeasuredHeight() - pm.M(2.0f);
            measureChild(this.o0, i, i2);
        }
        T();
        U();
        if (measuredHeight <= 0 || rw1Var.getMeasuredHeight() == measuredHeight) {
            return;
        }
        while (i3 < 2) {
            ImageView imageView2 = i3 == 0 ? this.l2 : this.m2;
            imageView2.setTranslationY((imageView2.getTranslationY() + rw1Var.getMeasuredHeight()) - measuredHeight);
            imageView2.animate().translationY(0.0f).setInterpolator(t43.h).setDuration(420L).start();
            i3++;
        }
        wj5 wj5Var = this.Q;
        if (wj5Var != null) {
            wj5Var.setTranslationY((wj5Var.getTranslationY() + rw1Var.getMeasuredHeight()) - measuredHeight);
            qp8.u(this.Q.animate().translationY(0.0f), t43.h, 420L);
        }
    }

    @Override // android.view.View
    public final void onSizeChanged(int i, int i2, int i3, int i4) {
        super.onSizeChanged(i, i2, i3, i4);
        if (i != i3 && this.r4) {
            g2(0, false);
            this.Y0.r(false);
            h2(false, false, false, true);
        }
        fx1 fx1Var = this.j1;
        if (fx1Var != null) {
            ArrayList arrayList = fx1Var.w;
            if (fx1Var.R.isEmpty()) {
                for (int i5 = 0; i5 < arrayList.size(); i5++) {
                    Bitmap bitmap = (Bitmap) arrayList.get(i5);
                    if (bitmap != null) {
                        bitmap.recycle();
                    }
                }
            }
            fx1Var.i0 = -1;
            arrayList.clear();
            lpf lpfVar = fx1Var.x;
            if (lpfVar != null) {
                lpfVar.cancel(true);
                fx1Var.x = null;
            }
            fx1Var.invalidate();
        }
    }

    public final ValueAnimator p(float f) {
        ValueAnimator ofFloat = ValueAnimator.ofFloat(this.B2.a, f);
        ofFloat.addUpdateListener(new nv1(this, (byte) 12));
        return ofFloat;
    }

    public final void p0() {
        ux1 ux1Var;
        k0();
        xo3 xo3Var = this.m1;
        if (xo3Var != null && xo3Var.s0 && xo3Var.r == 1) {
            xo3Var.x();
        }
        ux1 ux1Var2 = this.I0;
        if (ux1Var2 != null && ux1Var2.length() > 0) {
            qw1 qw1Var = this.Q4;
            qw1Var.getClass();
            ChatActivityEnterView chatActivityEnterView = qw1Var.b;
            chatActivityEnterView.h = 1.0f;
            chatActivityEnterView.F2();
            float f = this.E0 ? 0.5f : 1.0f;
            qw1 qw1Var2 = this.S4;
            qw1Var2.getClass();
            ChatActivityEnterView chatActivityEnterView2 = qw1Var2.b;
            chatActivityEnterView2.n = f;
            chatActivityEnterView2.F2();
        }
        this.X6 = this.x3 && (ux1Var = this.I0) != null && ux1Var.length() > 0;
        try {
            o0();
            this.X6 = false;
            tw1 tw1Var = this.U0;
            if (tw1Var != null) {
                tw1Var.invalidate();
            }
        } catch (Throwable th) {
            this.X6 = false;
            throw th;
        }
    }

    public final void p1() {
        this.b3 = true;
        vwf vwfVar = this.u1;
        if (vwfVar != null) {
            vwfVar.j("chat paused", true);
        }
        if (l0() && this.x3) {
            p0();
        }
        kx1 kx1Var = this.u0;
        if (kx1Var != null) {
            kx1Var.e = false;
            kx1Var.dismiss();
        }
        if (this.r3) {
            this.d3 = true;
        }
        fw1 fw1Var = new fw1(this, (byte) 12);
        this.i7 = fw1Var;
        pm.i3(fw1Var, 500L);
    }

    public final void p2(int i, int i2, boolean z, boolean z2) {
        byte b;
        boolean z3;
        boolean z4;
        int i3;
        ViewGroup viewGroup;
        int i4;
        float f;
        if (i != 2) {
            ep epVar = this.C4;
            ex1 ex1Var = this.P4;
            Property property = View.TRANSLATION_Y;
            boolean z5 = false;
            boolean z6 = false;
            if (i == 1) {
                if (i2 == 0) {
                    if (this.G3 == null && this.Y0 == null) {
                        return;
                    } else {
                        b0();
                    }
                }
                if (i2 == 0) {
                    y();
                    if (this.a1) {
                        this.Y0.getVisibility();
                    }
                    this.Y0.setVisibility(0);
                    this.a1 = true;
                    ky1 ky1Var = this.z2;
                    if (ky1Var == null || ky1Var.getVisibility() == 8) {
                        i3 = 0;
                    } else {
                        this.z2.setVisibility(8);
                        this.b1 = false;
                        i3 = this.z2.getMeasuredHeight();
                    }
                    this.Y0.setShowing(true);
                    ny1 ny1Var = this.Y0;
                    this.g4 = 0;
                    viewGroup = ny1Var;
                } else if (i2 == 1) {
                    if (this.b1) {
                        this.z2.getVisibility();
                    }
                    this.b1 = true;
                    ny1 ny1Var2 = this.Y0;
                    if (ny1Var2 == null || ny1Var2.getVisibility() == 8) {
                        i4 = 0;
                    } else {
                        this.f2.removeView(this.Y0);
                        this.Y0.setVisibility(8);
                        this.Y0.setShowing(false);
                        this.a1 = false;
                        i4 = this.Y0.getMeasuredHeight();
                    }
                    this.z2.setVisibility(0);
                    ky1 ky1Var2 = this.z2;
                    this.g4 = 1;
                    gg7.w1(this.U).d4.edit().remove("closed_botkeyboard_" + getTopicKeyString()).apply();
                    i3 = i4;
                    viewGroup = ky1Var2;
                } else {
                    i3 = 0;
                    viewGroup = null;
                }
                this.X2 = i2;
                if (this.p3 <= 0) {
                    f = 200.0f;
                    this.p3 = gg7.f1().getInt("kbd_height", pm.M(200.0f));
                } else {
                    f = 200.0f;
                }
                int i5 = this.q3;
                if (i5 <= 0) {
                    i5 = gg7.f1().getInt("kbd_height_land3", pm.M(f));
                    this.q3 = i5;
                }
                Point point = pm.q;
                if (point.x <= point.y) {
                    i5 = this.p3;
                }
                wu1 wu1Var = this.H3;
                if (wu1Var != null && wu1Var.getParentLayout() != null) {
                    i5 -= ((ActionBarLayout) wu1Var.getParentLayout()).u(false);
                }
                if (i2 == 1) {
                    i5 = Math.min(this.z2.getKeyboardHeight(), i5);
                }
                ky1 ky1Var3 = this.z2;
                if (ky1Var3 != null) {
                    ky1Var3.setPanelHeight(i5);
                }
                if (viewGroup != null && this.d9 == null) {
                    FrameLayout.LayoutParams layoutParams = (FrameLayout.LayoutParams) viewGroup.getLayoutParams();
                    layoutParams.height = i5;
                    viewGroup.setLayoutParams(layoutParams);
                }
                if (!pm.E) {
                    pm.x1(this.I0);
                }
                cqa cqaVar = this.e2;
                if (cqaVar != null) {
                    this.s3 = i5;
                    cqaVar.requestLayout();
                    V1(true, true);
                    B2(true);
                    s1();
                    if (this.a3 && !this.r3 && i5 != i3 && z) {
                        fw1 fw1Var = new fw1(this, (byte) 3);
                        if (this.w) {
                            this.x = fw1Var;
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
                            this.Z0.setInterpolator(kb.w);
                            this.Z0.setDuration(250L);
                            this.Z0.addListener(new w5((Object) this, (Object) fw1Var, (byte) 10));
                            pm.i3(ex1Var, 50L);
                            epVar.d();
                        }
                        requestLayout();
                    }
                }
                vbg vbgVar = this.d9;
                if (vbgVar != null) {
                    ((ybg) vbgVar).h(i5);
                }
            } else {
                if (this.U0 != null) {
                    V1(false, true);
                }
                this.X2 = -1;
                ny1 ny1Var3 = this.Y0;
                if (ny1Var3 != null) {
                    if (i == 2 && !pm.D && !pm.E) {
                        this.y4 = false;
                        vy1 vy1Var = this.R3;
                        if (vy1Var != null) {
                            vy1Var.v(0.0f);
                        }
                        this.f2.removeView(this.Y0);
                        this.Y0 = null;
                    } else if (!this.a3 || this.r3 || this.r4) {
                        vy1 vy1Var2 = this.R3;
                        if (vy1Var2 != null) {
                            vy1Var2.v(0.0f);
                        }
                        z5 = false;
                        this.s3 = 0;
                        this.f2.removeView(this.Y0);
                        this.Y0.setVisibility(8);
                        this.Y0.setShowing(false);
                    } else {
                        this.a1 = true;
                        this.g4 = 0;
                        ny1Var3.setShowing(false);
                        hw1 hw1Var = new hw1(this, i, z6 ? 1 : 0);
                        if (this.w) {
                            z3 = false;
                            this.x = hw1Var;
                        } else {
                            AnimatorSet animatorSet2 = new AnimatorSet();
                            this.Z0 = animatorSet2;
                            vbg vbgVar2 = this.d9;
                            ny1 ny1Var4 = this.Y0;
                            if (vbgVar2 != null) {
                                z3 = false;
                                animatorSet2.playTogether(ValueAnimator.ofFloat(ny1Var4.getMeasuredHeight()), ValueAnimator.ofFloat(0.0f, 1.0f));
                            } else {
                                z3 = false;
                                animatorSet2.playTogether(ObjectAnimator.ofFloat(ny1Var4, (Property<ny1, Float>) property, ny1Var4.getMeasuredHeight()));
                            }
                            this.Z0.setInterpolator(kb.w);
                            this.Z0.setDuration(250L);
                            epVar.d();
                            this.Z0.addListener(new w5((Object) this, (Object) hw1Var, (byte) 11));
                        }
                        pm.i3(ex1Var, 50L);
                        requestLayout();
                        z5 = z3;
                    }
                    this.a1 = z5;
                }
                ky1 ky1Var4 = this.z2;
                if (ky1Var4 != null && ky1Var4.getVisibility() == 0) {
                    if (i != 2 || pm.D || pm.E) {
                        if (this.a3 && !this.r3) {
                            if (this.b1) {
                                this.g4 = 1;
                            }
                            AnimatorSet animatorSet3 = new AnimatorSet();
                            this.Z0 = animatorSet3;
                            vbg vbgVar3 = this.d9;
                            ky1 ky1Var5 = this.z2;
                            if (vbgVar3 != null) {
                                b = 0;
                                animatorSet3.playTogether(ValueAnimator.ofFloat(ky1Var5.getMeasuredHeight()));
                            } else {
                                b = 0;
                                animatorSet3.playTogether(ObjectAnimator.ofFloat(ky1Var5, (Property<ky1, Float>) property, ky1Var5.getMeasuredHeight()));
                            }
                            this.Z0.setInterpolator(kb.w);
                            this.Z0.setDuration(250L);
                            this.Z0.addListener(new nw1(this, i, b));
                            epVar.d();
                            pm.i3(ex1Var, 50L);
                            requestLayout();
                        } else if (!this.c4) {
                            this.z2.setVisibility(8);
                        }
                    }
                    this.b1 = false;
                }
                if (i2 == 1 && this.e3 != null) {
                    gg7.w1(this.U).d4.edit().putInt("closed_botkeyboard_" + getTopicKeyString(), this.e3.j1()).apply();
                }
                B2(true);
                vbg vbgVar4 = this.d9;
                if (vbgVar4 != null) {
                    ((ybg) vbgVar4).i(z2);
                }
            }
            if (this.p4 || this.q4) {
                R(true);
            }
            if (!this.r4 || i == 1) {
                z4 = false;
            } else {
                z4 = false;
                h2(false, false, false, true);
            }
            G2(z4);
            J();
        }
    }

    public final float p3() {
        return t43.f.getInterpolation(Utilities.i(((SystemClock.uptimeMillis() - this.u8) - 60.0f) / 220.0f, 1.0f, 0.0f));
    }

    public final ValueAnimator q(boolean z) {
        final float alpha = getSendButtonInternal().getAlpha();
        final float f = z ? 1.0f : 0.0f;
        final float scaleX = getSendButtonInternal().getScaleX();
        final float f2 = z ? 1.0f : 0.1f;
        final float scaleY = getSendButtonInternal().getScaleY();
        final float f3 = z ? 1.0f : 0.1f;
        if (z && alpha < 0.25f && (getSendButtonInternal() instanceof bz1) && SystemClock.uptimeMillis() > this.K1) {
            bz1 bz1Var = (bz1) getSendButtonInternal();
            bz1Var.t0.f(true, 0.0f);
            bz1Var.invalidate();
        }
        ValueAnimator ofFloat = ValueAnimator.ofFloat(0.0f, 1.0f);
        ofFloat.addUpdateListener(new ValueAnimator.AnimatorUpdateListener() { // from class: iw1
            @Override // android.animation.ValueAnimator.AnimatorUpdateListener
            public final void onAnimationUpdate(ValueAnimator valueAnimator) {
                float f4 = ChatActivityEnterView.s9;
                float floatValue = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                ChatActivityEnterView chatActivityEnterView = ChatActivityEnterView.this;
                chatActivityEnterView.getSendButtonInternal().setAlpha(pm.V1(alpha, f, floatValue));
                chatActivityEnterView.getSendButtonInternal().setScaleX(pm.V1(scaleX, f2, floatValue));
                chatActivityEnterView.getSendButtonInternal().setScaleY(pm.V1(scaleY, f3, floatValue));
            }
        });
        return ofFloat;
    }

    public final void q0() {
        if (!this.n1 || this.Q2 || this.x3) {
            return;
        }
        xo3 xo3Var = this.m1;
        if (xo3Var == null || !xo3Var.q()) {
            if ((this.D0 && !this.o9 && wth.a(getContext())) != this.o1) {
                this.t1.run();
            }
        }
    }

    public final void q1() {
        ux1 ux1Var;
        this.b3 = false;
        if (gg7.g1().getBoolean("design_voice_live_field", true)) {
            long[] jArr = {150, 500, 1200};
            for (int i = 0; i < 3; i++) {
                pm.i3(new fw1(this, (byte) 6), jArr[i]);
            }
        }
        fw1 fw1Var = this.i7;
        if (fw1Var != null) {
            pm.r(fw1Var);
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
        vy1 vy1Var = this.R3;
        if (vy1Var != null) {
            vy1Var.B0();
        }
        if (this.J2 == 0 && (ux1Var = this.I0) != null) {
            ux1Var.requestFocus();
        }
        pm.J3(this.I0);
        if (pm.D || this.r3 || pm.E) {
            return;
        }
        this.c4 = true;
        ex1 ex1Var = this.j4;
        pm.r(ex1Var);
        pm.i3(ex1Var, 100L);
    }

    public final void q2() {
        vy1 vy1Var = this.R3;
        if ((vy1Var == null || !vy1Var.n()) && nth.y(this.I3)) {
            iqb O0 = gg7.w1(this.V.a).O0(Long.valueOf(-this.I3));
            j41 b0 = j41.b0(this.H3);
            StringBuilder sb = new StringBuilder();
            if (gd2.p(O0)) {
                sb.append(rf6.M0(2131745130, null));
            }
            if (gd2.u(O0)) {
                if (sb.length() > 0) {
                    sb.append(", ");
                }
                sb.append(rf6.M0(2131745127, null));
            }
            if (gd2.t(O0)) {
                if (sb.length() > 0) {
                    sb.append(", ");
                }
                sb.append(rf6.M0(2131745128, null));
            }
            if (gd2.o(O0)) {
                if (sb.length() > 0) {
                    sb.append(", ");
                }
                sb.append(rf6.M0(2131745131, null));
            }
            if (gd2.l(O0)) {
                if (sb.length() > 0) {
                    sb.append(", ");
                }
                sb.append(rf6.M0(2131745132, null));
            }
            if (gd2.v(O0)) {
                if (sb.length() > 0) {
                    sb.append(", ");
                }
                sb.append(rf6.M0(2131745126, null));
            }
            if (gd2.s(O0)) {
                if (sb.length() > 0) {
                    sb.append(", ");
                }
                sb.append(rf6.M0(2131745129, null));
            }
            if (gd2.m(O0)) {
                if (sb.length() > 0) {
                    sb.append(", ");
                }
                sb.append(rf6.M0(2131745133, null));
            }
            b0.G(R.raw.passcode_lock_close, 3, rf6.a0("SendPlainTextRestrictionHint", null, 2131745115, sb.toString())).j();
        }
    }

    public final boolean q3() {
        return this.g1 && this.W2;
    }

    public final void r() {
        float min;
        d79 d79Var = this.k1;
        if (d79Var == null || d79Var.getAnimatedDrawable() != this.G5) {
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
            float M = pm.M(12.0f);
            this.k1.setPivotX(r5.getWidth() / 2.0f);
            this.k1.setPivotY((r5.getHeight() / 2.0f) + M);
            this.k1.setRotation(f4);
            if (this.l1 != null) {
                double radians = Math.toRadians(f4);
                float M2 = M + pm.M(3.0f);
                ma9 ma9Var = this.l1;
                float sin = ((float) Math.sin(radians)) * M2;
                float cos = (1.0f - ((float) Math.cos(radians))) * M2;
                oya oyaVar = ma9Var.L0;
                oyaVar.S = sin;
                oyaVar.T = cos;
                ma9Var.invalidate();
            }
        }
    }

    public final void r0(boolean z, boolean z2) {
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
            ofFloat.addUpdateListener(new nv1(this, (byte) 14));
            this.V6.setDuration(220L);
            this.V6.setInterpolator(t43.g);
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
    public final boolean r1(View view) {
        s8d s8dVar;
        int measuredHeight;
        ux1 ux1Var;
        d87 d87Var;
        b87 b87Var;
        ArrayList arrayList;
        wue wueVar;
        byte b;
        s sVar;
        boolean z;
        d87 d87Var2;
        bz1 s;
        wx5 wx5Var;
        boolean z2;
        boolean z3;
        boolean z4;
        String str;
        ArrayList arrayList2;
        ux1 ux1Var2;
        byte b2 = 0;
        if (!e()) {
            byte b3 = 5;
            wu1 wu1Var = this.H3;
            if ((wu1Var == null || wu1Var.k4 != 5) && !this.i9.f) {
                boolean z5 = this.n6;
                cx1 cx1Var = this.N0;
                wue wueVar2 = this.N4;
                byte b4 = 1;
                if (z5 || !(((ux1Var = this.I0) != null && !TextUtils.isEmpty(ux1Var.getText())) || wu1Var == null || (d87Var = wu1Var.C5) == null || (b87Var = d87Var.b) == null || (arrayList = b87Var.e) == null || arrayList.isEmpty())) {
                    boolean z6 = wu1Var != null && iif.D(wu1Var.h());
                    if (this.S0 == null) {
                        ActionBarPopupWindow$ActionBarPopupWindowLayout actionBarPopupWindow$ActionBarPopupWindowLayout = new ActionBarPopupWindow$ActionBarPopupWindowLayout(this.G3, wueVar2);
                        this.S0 = actionBarPopupWindow$ActionBarPopupWindowLayout;
                        actionBarPopupWindow$ActionBarPopupWindowLayout.setAnimationEnabled(false);
                        this.S0.setOnTouchListener(new ox1(this));
                        this.S0.setDispatchKeyEventListener(new gw1(this));
                        this.S0.setShownFromBottom(false);
                        boolean z7 = wu1Var != null && wu1Var.T4();
                        boolean z8 = !z6 && (this.K0 <= 0 || e());
                        if (z7) {
                            boolean z10 = !z8;
                            c8 c8Var = new c8(0, this.N4, getContext(), true, z10);
                            this.s6 = c8Var;
                            if (z6) {
                                c8Var.k(rf6.M0(2131745037, null), R.drawable.msg_calendar2, null);
                            } else {
                                c8Var.k(rf6.M0(2131745388, null), R.drawable.msg_calendar2, null);
                            }
                            this.s6.setMinimumWidth(pm.M(196.0f));
                            this.s6.setOnClickListener(new rv1(this, (byte) 13));
                            this.S0.a(this.s6, g2i.o(-1, 44));
                            boolean z11 = oia.a;
                            SharedPreferences.Editor edit = gg7.g1().edit();
                            edit.putInt("scheduledHintShows", 3);
                            edit.apply();
                            if (!z6 && this.I3 > 0) {
                                c8 c8Var2 = new c8(0, this.N4, getContext(), true, z10);
                                this.c = c8Var2;
                                c8Var2.k(rf6.M0(2131745109, null), R.drawable.msg_online, null);
                                this.c.setMinimumWidth(pm.M(196.0f));
                                this.c.setOnClickListener(new rv1(this, (byte) 14));
                                this.S0.a(this.c, g2i.o(-1, 44));
                            }
                        }
                        if (z8) {
                            c8 c8Var3 = new c8(0, this.N4, getContext(), !z7, true);
                            s8dVar = null;
                            c8Var3.k(rf6.M0(2131745106, null), R.drawable.input_notify_off, null);
                            c8Var3.setMinimumWidth(pm.M(196.0f));
                            c8Var3.setOnClickListener(new rv1(this, (byte) 15));
                            this.S0.a(c8Var3, g2i.o(-1, 44));
                        } else {
                            s8dVar = null;
                        }
                        px1 px1Var = new px1(this, this.S0);
                        this.R0 = px1Var;
                        px1Var.b = false;
                        px1Var.setAnimationStyle(R.style.PopupContextAnimation2);
                        this.R0.setOutsideTouchable(true);
                        this.R0.setClippingEnabled(true);
                        this.R0.setInputMethodMode(2);
                        this.R0.setSoftInputMode(0);
                        this.R0.getContentView().setFocusableInTouchMode(true);
                        boolean z12 = oia.a;
                        SharedPreferences.Editor edit2 = gg7.g1().edit();
                        edit2.putInt("scheduledOrNoSoundHintShows", 3);
                        edit2.apply();
                        vy1 vy1Var = this.R3;
                        if (vy1Var != null) {
                            vy1Var.e1();
                        }
                    } else {
                        s8dVar = null;
                    }
                    c8 c8Var4 = this.s6;
                    if (c8Var4 != null) {
                        c8Var4.setVisibility(this.S ? 8 : 0);
                    }
                    if (this.c != null) {
                        s8d h = wu1Var == null ? s8dVar : wu1Var.h();
                        if (h != null && !h.bot) {
                            t9d t9dVar = h.status;
                            if (!(t9dVar instanceof u9d) && !(t9dVar instanceof aad) && !(t9dVar instanceof bad) && !(t9dVar instanceof v9d) && !(t9dVar instanceof x9d)) {
                                this.c.setVisibility(0);
                            }
                        }
                        this.c.setVisibility(8);
                    }
                    this.S0.setupRadialSelectors(M0(ave.C5));
                    this.S0.measure(View.MeasureSpec.makeMeasureSpec(pm.M(1000.0f), TLObject.FLAG_31), View.MeasureSpec.makeMeasureSpec(pm.M(1000.0f), TLObject.FLAG_31));
                    this.R0.setFocusable(true);
                    int[] iArr = this.F3;
                    view.getLocationInWindow(iArr);
                    if (this.r3) {
                        int measuredHeight2 = getMeasuredHeight();
                        View view2 = this.y2;
                        if (measuredHeight2 > pm.M((view2 == null || view2.getVisibility() != 0) ? 58.0f : 102.0f)) {
                            measuredHeight = view.getMeasuredHeight() + iArr[1];
                            this.R0.showAtLocation(view, 51, pm.M(8.0f) + ((view.getMeasuredWidth() + iArr[0]) - this.S0.getMeasuredWidth()), measuredHeight);
                            this.R0.b();
                            cx1Var.invalidate();
                            view.performHapticFeedback(3, 2);
                            return true;
                        }
                    }
                    measuredHeight = (iArr[1] - this.S0.getMeasuredHeight()) - pm.M(2.0f);
                    this.R0.showAtLocation(view, 51, pm.M(8.0f) + ((view.getMeasuredWidth() + iArr[0]) - this.S0.getMeasuredWidth()), measuredHeight);
                    this.R0.b();
                    cx1Var.invalidate();
                    view.performHapticFeedback(3, 2);
                    return true;
                }
                w97 w97Var = this.P0;
                if (w97Var != null) {
                    w97Var.f(false);
                }
                pm.r(this.r6);
                rx1 rx1Var = new rx1(this, getContext(), wueVar2, b2);
                this.P0 = rx1Var;
                rx1Var.setOnDismissListener(new bw1(this, b4));
                boolean z13 = (this.V3 == null && ((ux1Var2 = this.I0) == null || TextUtils.isEmpty(ux1Var2.getText()))) ? false : true;
                ArrayList arrayList3 = new ArrayList();
                if (this.w2 != null) {
                    thc thcVar = new thc();
                    thcVar.id = 0;
                    thcVar.out = true;
                    b = 16;
                    thcVar.peer_id = gg7.w1(this.U).C1(this.I3);
                    wueVar = wueVar2;
                    thcVar.from_id = gg7.w1(this.U).C1(zhf.h(this.U).e());
                    thcVar.rich_message = this.w2;
                    z77 z77Var = new z77(this.U, thcVar, false, true);
                    z77 z77Var2 = this.L3;
                    if (z77Var2 != null && !z77Var2.p) {
                        z77Var.C = z77Var2;
                    }
                    z77Var.d3 = Boolean.TRUE;
                    z77Var.o0(null);
                    z77Var.w1 = true;
                    z77Var.B0 = true;
                    arrayList3.add(z77Var);
                } else {
                    wueVar = wueVar2;
                    b = 16;
                    if (this.T3 != null) {
                        thc thcVar2 = new thc();
                        thcVar2.id = 0;
                        thcVar2.out = true;
                        thcVar2.peer_id = gg7.w1(this.U).C1(this.I3);
                        thcVar2.from_id = gg7.w1(this.U).C1(zhf.h(this.U).e());
                        rfc rfcVar = new rfc();
                        thcVar2.media = rfcVar;
                        rfcVar.voice = true;
                        rfcVar.document = this.T3;
                        thcVar2.send_state = 1;
                        thcVar2.attachPath = this.U3;
                        z77 z77Var3 = new z77(this.U, thcVar2, false, true);
                        z77 z77Var4 = this.L3;
                        if (z77Var4 != null && !z77Var4.p) {
                            z77Var3.C = z77Var4;
                        }
                        z77Var3.d3 = Boolean.TRUE;
                        z77Var3.o0(null);
                        z77Var3.w1 = true;
                        z77Var3.B0 = true;
                        arrayList3.add(z77Var3);
                    } else if (z13) {
                        thc thcVar3 = new thc();
                        thcVar3.id = 0;
                        thcVar3.out = true;
                        thcVar3.peer_id = gg7.w1(this.U).C1(this.I3);
                        thcVar3.from_id = gg7.w1(this.U).C1(zhf.h(this.U).e());
                        ux1 ux1Var3 = this.I0;
                        CharSequence[] charSequenceArr = {new SpannableStringBuilder(ux1Var3 == null ? "" : ux1Var3.getTextToUse())};
                        z77.d(charSequenceArr[0], true);
                        thcVar3.entities.addAll(cw6.e0(this.U).Z(charSequenceArr, true, true));
                        thcVar3.message = charSequenceArr[0].toString();
                        z77 z77Var5 = this.L3;
                        if (z77Var5 != null && !z77Var5.p) {
                            jhc jhcVar = new jhc();
                            z77 z77Var6 = this.M3;
                            if (z77Var6 != null) {
                                jhcVar.flags |= 2;
                                jhcVar.reply_to_top_id = z77Var6.j1();
                            }
                            jhcVar.flags |= 16;
                            jhcVar.reply_to_msg_id = this.L3.j1();
                            thcVar3.reply_to = jhcVar;
                        }
                        if (this.P3 != null) {
                            ogc ogcVar = new ogc();
                            ogcVar.webpage = this.P3;
                            if (wu1Var != null && (d87Var2 = wu1Var.C5) != null && d87Var2.o) {
                                boolean z14 = d87Var2.q;
                                ogcVar.force_small_media = z14;
                                ogcVar.force_large_media = !z14;
                                thcVar3.invert_media = d87Var2.r;
                            }
                            thcVar3.media = ogcVar;
                        }
                        z77 z77Var7 = new z77(this.U, thcVar3, false, false);
                        z77 z77Var8 = this.L3;
                        if (z77Var8 != null && !z77Var8.p) {
                            z77Var7.C = z77Var8;
                        }
                        z77Var7.B0 = true;
                        z77Var7.d3 = Boolean.TRUE;
                        z77Var7.D = 0;
                        z77Var7.o0(null);
                        z77Var7.w1 = true;
                        arrayList3.add(z77Var7);
                    } else if (wu1Var != null && (sVar = wu1Var.u3) != null && sVar.getTextureView() != null) {
                        w97 w97Var2 = this.P0;
                        TextureView textureView = wu1Var.u3.getTextureView();
                        w97Var2.getClass();
                        if (textureView != null) {
                            w97Var2.o0 = new RectF();
                            int[] iArr2 = new int[2];
                            textureView.getLocationOnScreen(iArr2);
                            w97Var2.o0.set(iArr2[0], iArr2[1], textureView.getWidth() + r10, textureView.getHeight() + iArr2[1]);
                        }
                        z = true;
                        this.P0.r(arrayList3);
                        if (z13 && this.T3 == null) {
                            w97 w97Var3 = this.P0;
                            ux1 ux1Var4 = this.I0;
                            d dVar = new d(this, (byte) 26);
                            jw1 jw1Var = new jw1(this, b2);
                            w97Var3.V = ux1Var4;
                            w97Var3.X = dVar;
                            w97Var3.Y = jw1Var;
                        }
                        s = this.P0.s(cx1Var, true, new y6(this, z13, b4));
                        if (s != null && this.A6 != null && z13 && this.T3 == null && qd.b(this.U, n()) != null) {
                            od odVar = this.A6;
                            s.k0 = odVar;
                            arrayList2 = odVar.Q;
                            if (!arrayList2.contains(s)) {
                                arrayList2.add(s);
                            }
                            s.invalidate();
                            this.P0.setOnDismissListener(new vg(this, this.A6, s, b3));
                        }
                        if ((!z13 || z) && this.I3 >= 0) {
                            this.P0.a(wu1Var);
                            this.P0.p(this.G8);
                        }
                        wx5 I = wx5.I(this, wueVar, cx1Var);
                        if (wu1Var == null && !wu1Var.B() && !this.n6 && n() != 0 && qd.b(this.U, n()) != null) {
                            I.a(0, k1(), rf6.M0(2131755004, null), null, ave.z8, ave.y8, new fw1(this, (byte) 17));
                            z2 = true;
                            wx5Var = I;
                        } else if (F()) {
                            wx5Var = I;
                            z2 = false;
                        } else {
                            I.a(0, k1(), rf6.M0(2131754948, null), null, ave.z8, ave.y8, new fw1(this, (byte) 13));
                            wx5Var = I;
                            z2 = true;
                        }
                        z3 = wu1Var == null && iif.D(wu1Var.h());
                        z4 = wu1Var == null && wu1Var.T4();
                        if (!z3 || (this.K0 > 0 && !e())) {
                            b4 = 0;
                        }
                        if (z2 && (z4 || b4 != 0 || (wu1Var != null && this.R3 != null && gd2.p0(wu1Var.e)))) {
                            wx5Var.k();
                        }
                        if (z4) {
                            wx5Var.b(R.drawable.msg_calendar2, rf6.M0(z3 ? 2131745037 : 2131745388, null), new fw1(this, (byte) 14), false);
                            if (!z3 && this.I3 > 0) {
                                wx5Var.b(R.drawable.msg_online, rf6.M0(2131745109, null), new fw1(this, (byte) 15), false);
                                this.c = wx5Var.B();
                            }
                        }
                        if (wu1Var == null && this.R3 != null && gd2.p0(wu1Var.e)) {
                            str = null;
                            wx5Var.b(R.drawable.input_suggest_paid_24, rf6.M0(2131746602, null), new fw1(this, b), false);
                        } else {
                            str = null;
                        }
                        if (b4 != 0) {
                            wx5Var.b(R.drawable.input_notify_off, rf6.M0(2131745106, str), new tv1(this, z13, (byte) 3), false);
                        }
                        wx5Var.b0();
                        if (this.c != null) {
                            s8d h2 = wu1Var == null ? null : wu1Var.h();
                            if (h2 != null && !h2.bot) {
                                t9d t9dVar2 = h2.status;
                                if (!(t9dVar2 instanceof u9d) && !(t9dVar2 instanceof aad) && !(t9dVar2 instanceof bad) && !(t9dVar2 instanceof v9d) && !(t9dVar2 instanceof x9d)) {
                                    this.c.setVisibility(0);
                                }
                            }
                            this.c.setVisibility(8);
                        }
                        this.P0.q(wx5Var);
                        this.P0.show();
                        view.performHapticFeedback(3, 2);
                        return false;
                    }
                }
                z = false;
                this.P0.r(arrayList3);
                if (z13) {
                    w97 w97Var32 = this.P0;
                    ux1 ux1Var42 = this.I0;
                    d dVar2 = new d(this, (byte) 26);
                    jw1 jw1Var2 = new jw1(this, b2);
                    w97Var32.V = ux1Var42;
                    w97Var32.X = dVar2;
                    w97Var32.Y = jw1Var2;
                }
                s = this.P0.s(cx1Var, true, new y6(this, z13, b4));
                if (s != null) {
                    od odVar2 = this.A6;
                    s.k0 = odVar2;
                    arrayList2 = odVar2.Q;
                    if (!arrayList2.contains(s)) {
                    }
                    s.invalidate();
                    this.P0.setOnDismissListener(new vg(this, this.A6, s, b3));
                }
                if (!z13) {
                }
                this.P0.a(wu1Var);
                this.P0.p(this.G8);
                wx5 I2 = wx5.I(this, wueVar, cx1Var);
                if (wu1Var == null) {
                }
                if (F()) {
                }
                if (wu1Var == null) {
                }
                if (wu1Var == null) {
                }
                if (!z3) {
                }
                b4 = 0;
                if (z2) {
                    wx5Var.k();
                }
                if (z4) {
                }
                if (wu1Var == null) {
                }
                str = null;
                if (b4 != 0) {
                }
                wx5Var.b0();
                if (this.c != null) {
                }
                this.P0.q(wx5Var);
                this.P0.show();
                view.performHapticFeedback(3, 2);
                return false;
            }
        }
        return false;
    }

    /* JADX WARN: Code restructure failed: missing block: B:17:0x0030, code lost:
    
        if (X0() != false) goto L20;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void r2(boolean z) {
        wu1 wu1Var;
        xo3 xo3Var = this.m1;
        boolean z2 = true;
        boolean z3 = xo3Var != null && xo3Var.q();
        if (!z3 && ((this.v2 || z) && (wu1Var = this.H3) != null && !wu1Var.B() && this.R2 == null)) {
            gg7.w1(this.U);
            boolean z4 = n21.a;
        }
        z2 = false;
        if (this.x6 == z2) {
            return;
        }
        this.x6 = z2;
        ImageView imageView = this.m2;
        imageView.setVisibility(0);
        imageView.animate().alpha(z2 ? 1.0f : 0.0f).scaleX(z2 ? 1.0f : z3 ? 0.85f : 0.6f).scaleY(z2 ? 1.0f : z3 ? 0.85f : 0.6f).setInterpolator(t43.h).setDuration((z3 || this.y6) ? 150L : 420L).withEndAction(new tv1(this, z2, (byte) 2)).start();
    }

    public final long r3(String str, Runnable runnable) {
        long j;
        qo1 qo1Var;
        RecordCircle recordCircle;
        if (!TextUtils.isEmpty(str)) {
            this.S6 = true;
        }
        try {
            if (!this.x3 && this.T3 != null) {
                I1();
                if (runnable == null) {
                    j = 420;
                    if (!this.x3 || ((recordCircle = this.F2) != null && ChatActivityEnterView.this.m5)) {
                        this.a2 = 0L;
                        this.G1 = true;
                        H();
                    }
                    qo1Var = new qo1((Object) this, str, (Object) runnable, (byte) 7);
                    if (j <= 0 || runnable == null) {
                        pm.i3(qo1Var, j);
                        return j;
                    }
                    qo1Var.run();
                    return j;
                }
            }
            H();
            qo1Var = new qo1((Object) this, str, (Object) runnable, (byte) 7);
            if (j <= 0) {
            }
            pm.i3(qo1Var, j);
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

    public final boolean s0() {
        xo3 xo3Var;
        ux1 ux1Var;
        if (this.c7) {
            return true;
        }
        if (!this.o1 || (xo3Var = this.m1) == null || !xo3Var.r() || this.x3) {
            return false;
        }
        return (!this.m1.s() || this.m1.r == 2) && (ux1Var = this.I0) != null && ux1Var.length() > 0;
    }

    public final void s1() {
        int height = this.e2.getHeight();
        if (!this.r3) {
            height -= this.s3;
        }
        vy1 vy1Var = this.R3;
        if (vy1Var != null) {
            vy1Var.X0(height);
        }
        if (this.y2 != null) {
            int currentActionBarHeight = org.telegram.ui.ActionBar.a.getCurrentActionBarHeight() + pm.M(72.0f);
            boolean z = this.Z3;
            zn0 zn0Var = this.g9;
            if (height < currentActionBarHeight) {
                if (z) {
                    this.Z3 = false;
                    if (this.Y3) {
                        zn0Var.a(false, false);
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
                zn0Var.a(true, false);
            }
        }
    }

    public final boolean s2() {
        ImageView imageView;
        if (this.R != null || (imageView = this.o2) == null || imageView.getVisibility() != 0 || gg7.g1().getInt("channelsuggesthint2", 0) >= 2) {
            return false;
        }
        wj5 wj5Var = new wj5(getContext(), 3);
        this.R = wj5Var;
        wj5Var.s(13.0f);
        setHintGlass(this.R);
        this.R.r(true);
        this.R.v(rf6.a0(null, null, 2131743835, xq4.h(this.U, this.I3)));
        this.R.setPadding(pm.M(12.0f), 0, pm.M(12.0f), 0);
        this.R.q(1.0f, -((getWidth() - pm.M(12.0f)) - ((this.o2.getMeasuredWidth() / 2.0f) + (this.o2.getX() + (this.h2.getX() + this.q2.getX())))));
        addView(this.R, g2i.d(-1, 200.0f, 48, 0.0f, -192.0f, 0.0f, 0.0f));
        wj5 wj5Var2 = this.R;
        wj5Var2.u0 = new fw1(this, (byte) 5);
        wj5Var2.d = 8000L;
        wj5Var2.y();
        gg7.g1().edit().putInt("channelsuggesthint2", gg7.g1().getInt("channelsuggesthint2", 0) + 1).apply();
        return true;
    }

    public final void s3() {
        bq3 bq3Var;
        if (this.u1 == null || this.S || nth.B(this.I3)) {
            return;
        }
        gk4 gk4Var = new gk4((byte) 12, false);
        vwf vwfVar = this.u1;
        af2 af2Var = new af2(gk4Var, (byte) 15);
        if (vwfVar.Q && vwfVar.c == 2) {
            if (vwfVar.L != null) {
                vwfVar.f(true);
            }
            if (gg7.g1().getBoolean("voice_field_save_text", true)) {
                n7 n7Var = vwfVar.e0;
                if (n7Var == null && vwfVar.m0 == null && (bq3Var = vwfVar.f) != null) {
                    vwfVar.f = null;
                    if (rei.a == vwfVar) {
                        rei.a = null;
                    }
                    oo3 oo3Var = vwfVar.d;
                    if (oo3Var != null) {
                        oo3Var.d();
                    }
                    vwfVar.K = bq3Var;
                    vwfVar.L = af2Var;
                    bq3Var.p();
                    pm.i3(vwfVar.M, 1200L);
                    qe4.b("VoiceLive: field: sent while listening, waiting for the last words");
                } else {
                    af2Var.a(vwfVar.n(0L, -1L, (n7Var == null || n7Var.getText() == null) ? vwfVar.n : vwfVar.e0.getText().toString()));
                }
            } else {
                af2Var.a(null);
            }
            MediaController.x().L1 = gk4Var;
        }
    }

    public void setAdjustPanLayoutHelper(kb kbVar) {
        this.b0 = kbVar;
    }

    public void setAnimatedTop(int i) {
        this.L2 = i;
    }

    public void setBotInfo(bm6 bm6Var) {
        P1(bm6Var, true);
    }

    public void setBotWebViewButtonOffsetX(float f) {
        this.U0.setTranslationX(f);
        if (this.I0 != null) {
            this.K = f;
            J2();
        }
        this.j2.setTranslationX(this.H + this.y + f);
        this.f1.setTranslationX(f);
        vw1 vw1Var = this.p2;
        if (vw1Var != null) {
            vw1Var.setTranslationX(f);
        }
    }

    public void setButtons(z77 z77Var) {
        R1(z77Var, true, true);
    }

    public void setCaption(String str) {
        ux1 ux1Var = this.I0;
        if (ux1Var != null) {
            ux1Var.setCaption(str);
            R(true);
        }
    }

    public void setChatInfo(lqb lqbVar) {
        this.V2 = lqbVar;
        ny1 ny1Var = this.Y0;
        if (ny1Var != null) {
            ny1Var.setChatInfo(lqbVar);
        }
        cz1 cz1Var = this.J0;
        if (cz1Var != null) {
            cz1Var.b = lqbVar != null && lqbVar.boosts_unrestrict > 0;
            cz1Var.invalidate();
        }
        if (gd2.i0(lqbVar)) {
            return;
        }
        setSlowModeTimer(lqbVar.slowmode_next_send_date);
    }

    public void setComposeShadowAlpha(float f) {
        this.p6 = f;
        invalidate();
    }

    public void setCustomWindowView(View view) {
        this.v6 = view;
        this.I0.setWindowView(view);
    }

    public void setDelegate(vy1 vy1Var) {
        this.R3 = vy1Var;
    }

    public void setEditingBusinessLink(lnb lnbVar) {
        String str;
        this.T2 = lnbVar;
        G2(false);
        if (this.T2 != null) {
            a0(true);
            this.x2.setOnClickListener(new rv1(this, (byte) 6));
            this.x2.setContentDescription(rf6.M0(2131751277, null));
            this.x2.setVisibility(0);
            this.x2.setScaleX(0.1f);
            this.x2.setScaleY(0.1f);
            this.x2.setAlpha(0.0f);
            this.x2.animate().alpha(1.0f).scaleX(1.0f).scaleY(1.0f).setDuration(150L).setInterpolator(t43.f).start();
            this.g0 = gg7.w1(this.V.a).x1();
            ux1 ux1Var = this.I0;
            TextPaint paint = ux1Var != null ? ux1Var.getPaint() : null;
            if (paint == null) {
                paint = new TextPaint();
                paint.setTextSize(pm.M(18.0f));
            }
            Paint.FontMetricsInt fontMetricsInt = paint.getFontMetricsInt();
            ArrayList<fec> arrayList = this.T2.entities;
            if (arrayList == null || (str = lnbVar.message) == null) {
                String str2 = lnbVar.message;
                if (str2 != null) {
                    setFieldText(str2);
                }
            } else {
                setFieldText(s(arrayList, str, fontMetricsInt));
            }
            this.U2 = D();
            N1(false, false, false);
            getSendButtonInternal().setVisibility(8);
            setSlowModeButtonVisible(false);
            this.T0.setVisibility(8);
            this.d1.setVisibility(8);
            nve nveVar = this.h2;
            if (nveVar != null) {
                nveVar.setVisibility(8);
            }
            vw1 vw1Var = this.j2;
            if (vw1Var != null) {
                this.n2 = 0.0f;
                vw1Var.setAlpha(0.0f);
                vw1Var.setScaleX(0.5f);
                vw1Var.setScaleY(0.5f);
            }
            this.s2.setVisibility(8);
            dx1 dx1Var = this.B2;
            if (dx1Var != null) {
                dx1Var.setVisibility(8);
            }
        }
    }

    public void setEffectId(long j) {
        this.G8 = j;
        cx1 cx1Var = this.N0;
        if (cx1Var != null) {
            cx1Var.setEffect(j);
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
            jv1 jv1Var = new jv1(this, (byte) 29);
            this.K2 = jv1Var;
            pm.i3(jv1Var, 600L);
            return;
        }
        ux1 ux1Var = this.I0;
        if (ux1Var == null || !ux1Var.isFocused()) {
            return;
        }
        if (!this.r3 || this.b3) {
            this.I0.clearFocus();
        }
    }

    @Override // zhb
    public void setFieldText(CharSequence charSequence) {
        X1(charSequence, false);
    }

    public void setInAppInsetsController(vbg vbgVar) {
        this.d9 = vbgVar;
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
            onLongClickListener = new pv1(this, (byte) 1);
        }
        this.N0.setOnLongClickListener(onLongClickListener);
    }

    public void setOverrideHint(CharSequence charSequence) {
        d2(charSequence, false);
    }

    public void setOverrideKeyboardAnimation(boolean z) {
        this.w = z;
    }

    public void setRichDraftPreview(trc trcVar) {
        if (this.u2 == null) {
            return;
        }
        gg7.w1(this.U);
        boolean z = n21.a;
        this.w2 = trcVar;
        N2();
    }

    public void setRoundVideoUiFrameClockActive(boolean z) {
        if (this.b2 != z) {
            this.b2 = z;
            ez1 ez1Var = this.c1;
            if (ez1Var != null) {
                ez1Var.setExternalFrameClock(z);
            }
            az1 az1Var = this.d2;
            if (az1Var != null) {
                az1Var.f = z;
                System.currentTimeMillis();
                az1Var.h = -1L;
                az1Var.invalidate();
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
        ux1 ux1Var = this.I0;
        if (ux1Var == null) {
            return;
        }
        ux1Var.setSelection(i, ux1Var.length());
    }

    public void setSideButtonsForAttach(wz1 wz1Var) {
        nve nveVar;
        wz1 wz1Var2 = this.e9;
        if (wz1Var2 != wz1Var) {
            if (wz1Var2 != null) {
                wz1Var2.e(0, false, true);
            }
            this.e9 = wz1Var;
            vw1 vw1Var = this.j2;
            if (vw1Var == null || (nveVar = this.h2) == null || nveVar.getVisibility() == 0) {
                return;
            }
            boolean z = wz1Var != null && Y0();
            boolean z2 = (wz1Var == null || z) ? false : true;
            if (wz1Var != null) {
                wz1Var.e(0, z && !t3(), true);
            }
            ViewPropertyAnimator viewPropertyAnimator = this.i2;
            if (viewPropertyAnimator != null) {
                viewPropertyAnimator.cancel();
            }
            ViewPropertyAnimator animate = vw1Var.animate();
            float f = z2 ? 1.0f : 0.0f;
            this.n2 = f;
            ViewPropertyAnimator duration = animate.alpha(f).scaleX(z2 ? 1.0f : 0.5f).scaleY(z2 ? 1.0f : 0.5f).setInterpolator(t43.h).setDuration(320L);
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
        if (measuredWidth > pm.M(140.0f)) {
            measuredWidth = pm.M(140.0f);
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
                this.N5 = of4.A(1.0f, (float) Math.exp((-j2) / 20.0f), (((this.n5 - this.M5) * 1000.0f) / j2) - f2, f2);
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
        T2();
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
        ux1 ux1Var = this.I0;
        if (ux1Var != null) {
            ux1Var.setEnabled(z);
        }
    }

    public void setVoiceDraft(xv6 xv6Var) {
        boolean z;
        File file;
        String str;
        String str2;
        if (xv6Var != null) {
            boolean z2 = xv6Var.c;
            this.S = z2;
            l lVar = this.G2;
            if (lVar != null) {
                lVar.H.f(1, z2, true);
            }
            vy1 vy1Var = this.R3;
            e0d r0 = vy1Var != null ? vy1Var.r0() : null;
            MediaController x = MediaController.x();
            int i = this.U;
            long j = this.I3;
            z77 z77Var = this.L3;
            z77 threadMessage = getThreadMessage();
            int i2 = this.y3;
            wu1 wu1Var = this.H3;
            v8a h7 = wu1Var != null ? wu1Var.h7() : null;
            long sendMonoForumPeerId = getSendMonoForumPeerId();
            ha7 sendMessageSuggestionParams = getSendMessageSuggestionParams();
            if (x.B1) {
                xv6 xv6Var2 = x.F1;
                z = true;
                if (xv6Var2 != null && (str2 = xv6Var.a) != null && str2.equals(xv6Var2.a)) {
                    x.F1 = xv6Var;
                    x.i1 = i2;
                    x.q1 = z77Var;
                    x.r1 = threadMessage;
                    x.s1 = r0;
                    x.t1 = h7;
                    x.o1 = sendMonoForumPeerId;
                    x.p1 = sendMessageSuggestionParams;
                    return;
                }
                if (x.z1 != null && x.z1.b() && x.h1 != null && (file = x.k1) != null && (str = xv6Var.a) != null && str.equals(file.getAbsolutePath())) {
                    x.i1 = i2;
                    x.q1 = z77Var;
                    x.r1 = threadMessage;
                    x.s1 = r0;
                    x.t1 = h7;
                    x.o1 = sendMonoForumPeerId;
                    x.p1 = sendMessageSuggestionParams;
                    ws7.f(x.j1).k(ws7.q2, new Object[0]);
                    ws7.f(x.j1).k(ws7.t2, Integer.valueOf(x.i1), x.h1, x.k1.getAbsolutePath(), Boolean.TRUE, Float.valueOf(xv6Var.d), Float.valueOf(xv6Var.e));
                    return;
                }
                if (!x.V()) {
                    return;
                }
            } else {
                z = true;
            }
            long j2 = threadMessage == null ? 0L : z77.j2(i, threadMessage.k, false, false);
            File file2 = xv6Var.a == null ? null : new File(xv6Var.a);
            if (file2 != null && file2.isFile()) {
                File file3 = file2;
                long j3 = xv6Var.b;
                if (j3 > 0) {
                    x.B1 = z;
                    x.C1 = false;
                    x.D1 = xv6Var.c;
                    x.F1 = xv6Var;
                    x.B0 = false;
                    x.v1 = (byte) 0;
                    x.j1 = i;
                    x.i1 = i2;
                    x.m1 = j;
                    long j4 = j2;
                    x.n1 = j4;
                    x.o1 = sendMonoForumPeerId;
                    x.p1 = sendMessageSuggestionParams;
                    x.q1 = z77Var;
                    x.r1 = threadMessage;
                    x.s1 = r0;
                    x.t1 = h7;
                    x.l1 = j3;
                    TLRPC.TL_document tL_document = new TLRPC.TL_document();
                    x.h1 = tL_document;
                    tL_document.file_reference = new byte[0];
                    tL_document.dc_id = TLObject.FLAG_31;
                    tL_document.id = oia.p();
                    x.h1.user_id = zhf.h(i).e();
                    x.h1.mime_type = "audio/ogg";
                    oia.z();
                    x.k1 = file3;
                    Set set = q80.a;
                    String absolutePath = file3.getAbsolutePath();
                    if (absolutePath != null) {
                        q80.a.add(absolutePath);
                    }
                    try {
                        x.z1 = new q40(org.telegram.messenger.a.b, le4.B(1), new pr6(x));
                        if (x.z1.c(xv6Var.b, file3)) {
                            return;
                        } else {
                            throw new IllegalStateException("Unable to restore AudioRecorderV2 draft");
                        }
                    } catch (Exception e) {
                        qe4.e("AudioRecorderV2 draft restore failed", e);
                        cw6.e0(i).F1(j, j4, null);
                        if (x.z1 != null) {
                            q40 q40Var = x.z1;
                            q40Var.b.q();
                            q40Var.i = true;
                            x.z1 = null;
                        }
                        String absolutePath2 = file3.getAbsolutePath();
                        if (absolutePath2 != null) {
                            q80.a.remove(absolutePath2);
                        }
                        x.X();
                        return;
                    }
                }
            }
            qe4.d("voice draft is unusable: path=" + xv6Var.a + ", durationMs=" + xv6Var.b);
            cw6.e0(i).F1(j, j2, null);
        }
    }

    public final void t(boolean z) {
        a79 a79Var;
        boolean z2 = (this.g1 || this.l1 == null) ? false : true;
        this.d6 = z2;
        boolean z3 = this.M1;
        ud udVar = this.Z1;
        if (z3 == z2) {
            if (!z2) {
                return;
            }
            if (this.V1 != null) {
                j2(false, false);
                c2(z);
                pm.r(udVar);
                pm.i3(udVar, 700L);
                return;
            }
        }
        this.M1 = z2;
        this.l1.setNewStyle(z2);
        FrameLayout.LayoutParams layoutParams = (FrameLayout.LayoutParams) this.l1.getLayoutParams();
        layoutParams.height = pm.M(32.0f);
        layoutParams.gravity = z2 ? 83 : 19;
        layoutParams.bottomMargin = z2 ? pm.M(6.0f) : 0;
        layoutParams.leftMargin = pm.M(z2 ? 45.0f : 44.0f);
        layoutParams.rightMargin = pm.M(z2 ? 5.0f : 4.0f);
        this.l1.setLayoutParams(layoutParams);
        fx1 fx1Var = this.j1;
        if (fx1Var != null) {
            FrameLayout.LayoutParams layoutParams2 = (FrameLayout.LayoutParams) fx1Var.getLayoutParams();
            layoutParams2.leftMargin = pm.M(z2 ? 45.0f : 56.0f);
            layoutParams2.rightMargin = pm.M(z2 ? 5.0f : 8.0f);
            this.j1.setLayoutParams(layoutParams2);
        }
        d79 d79Var = this.k1;
        if (d79Var != null) {
            FrameLayout.LayoutParams layoutParams3 = (FrameLayout.LayoutParams) d79Var.getLayoutParams();
            layoutParams3.gravity = z2 ? 83 : 51;
            this.k1.setLayoutParams(layoutParams3);
            if (z2) {
                if (this.G5 == null) {
                    a79 a79Var2 = new a79(R.raw.chat_audio_record_delete_outline, pm.M(28.0f), pm.M(28.0f), false, null);
                    this.G5 = a79Var2;
                    a79Var2.F(true);
                }
                a79Var = this.G5;
            } else {
                a79Var = this.H5;
            }
            if (a79Var != null && this.k1.getAnimatedDrawable() != a79Var) {
                this.k1.setAnimation(a79Var);
                a79Var.q0 = a79Var != this.G5;
                M2();
                this.k1.setProgress(0.0f);
            }
        }
        this.i1.setClipChildren(!z2);
        FrameLayout.LayoutParams layoutParams4 = (FrameLayout.LayoutParams) this.i1.getLayoutParams();
        layoutParams4.height = z2 ? -2 : pm.M(44.0f);
        this.i1.setLayoutParams(layoutParams4);
        this.i1.setMinimumHeight(z2 ? pm.M(44.0f) : 0);
        if (!z2) {
            c2(false);
            this.l1.setNewStyleDelegate(null);
            exf exfVar = this.V1;
            if (exfVar != null) {
                this.i1.removeView(exfVar);
                this.V1 = null;
                return;
            }
            return;
        }
        this.l1.setNewStyleDelegate(new hx1(this));
        if (this.V1 == null) {
            exf exfVar2 = new exf(getContext(), this.N4, new ix1(this));
            this.V1 = exfVar2;
            this.i1.addView(exfVar2, g2i.d(-1, -2.0f, 80, 48.0f, 0.0f, 0.0f, 0.0f));
        }
        j2(false, false);
        c2(z);
        pm.r(udVar);
        pm.i3(udVar, 700L);
    }

    public final void t0() {
        float f;
        ma2 I0;
        if (this.G2 != null) {
            if (l0() && this.x3) {
                RectF rectF = this.J4;
                if (!rectF.isEmpty() && this.G2.getHeight() > 0 && (I0 = I0()) != null) {
                    this.G2.getLocationInWindow(this.m9);
                    I0.getLocationInWindow(this.n9);
                    f = Math.min(0.0f, (((I0.getInputBubbleTop() + r3[1]) - pm.M(8.0f)) - pm.M(18.0f)) - (rectF.centerY() + (((r4[1] - this.G2.getTranslationY()) + this.f6) + this.g6)));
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

    public final void t1() {
        gg7.g1().edit().putInt("aihintshown", 3).apply();
        gg7.w1(this.U).U1().b();
        wu1 wu1Var = this.H3;
        long a = wu1Var != null ? wu1Var.a() : this.I3;
        if (!this.v2) {
            ux1 ux1Var = this.I0;
            if (ux1Var == null) {
                return;
            }
            u1(ux1Var.getText(), new jw1(this, (byte) 2));
            return;
        }
        if (this.w2 != null) {
            a1 a1Var = new a1(getContext(), this.N4);
            a1Var.k1(this.w2);
            a1Var.e2 = new jw1(this, (byte) 1);
            kw1 kw1Var = new kw1(this, a, (byte) 0);
            a1Var.f2 = a;
            a1Var.i2 = kw1Var;
            a1Var.show();
        }
    }

    public final void t2(boolean z, boolean z2) {
        if (this.y2 == null || this.X3 || getVisibility() != 0) {
            rw1 rw1Var = this.i1;
            if ((rw1Var == null || rw1Var.getVisibility() != 0) && !this.z3 && this.N3 == null && this.L3 == null) {
                v1();
                return;
            }
            return;
        }
        rw1 rw1Var2 = this.i1;
        boolean z3 = (rw1Var2 == null || rw1Var2.getVisibility() != 0) && !this.z3 && this.N3 == null && (this.f3 == null || this.R2 != null);
        if (!z2 && z && z3 && !this.r3 && !a1()) {
            v1();
            fw1 fw1Var = this.c0;
            if (fw1Var != null) {
                pm.r(fw1Var);
            }
            fw1 fw1Var2 = new fw1(this, (byte) 21);
            this.c0 = fw1Var2;
            pm.i3(fw1Var2, 200L);
            return;
        }
        this.Y3 = true;
        this.X3 = true;
        if (this.Z3) {
            this.g9.a(true, z);
            if (z3) {
                ux1 ux1Var = this.I0;
                if (ux1Var != null) {
                    ux1Var.requestFocus();
                }
                v1();
            }
        }
    }

    public final boolean t3() {
        ux1 ux1Var;
        if (this.S6) {
            return true;
        }
        if (this.v1 && ((ux1Var = this.I0) == null || ux1Var.length() == 0)) {
            this.v1 = false;
        }
        return this.v1;
    }

    public final void u(float f) {
        float i = Utilities.i((f - 0.1f) / 0.9f, 1.0f, 0.0f);
        this.n = A3(0.12f, 0.6f, f) * (this.E0 ? 0.5f : 1.0f);
        float i2 = Utilities.i(i, 1.0f, 0.0f) - 1.0f;
        this.h = pm.V1(0.55f, 1.0f, c50.y(i2, 1.1f, i2, (2.1f * i2 * i2 * i2) + 1.0f));
        F2();
        this.U0.setRotation((1.0f - t43.h.getInterpolation(i)) * (-20.0f));
    }

    public final boolean u0() {
        if (!DictationAsr.Z() || this.H3 == null || this.I0 == null) {
            return false;
        }
        if ((this.W2 && this.g1) || !this.C0 || this.o1) {
            return false;
        }
        return (qei.a() && gg7.g1().getBoolean("design_voice_live_field", true)) ? false : true;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final void u1(CharSequence charSequence, yjf yjfVar) {
        if (this.I0 == null) {
            return;
        }
        wu1 wu1Var = this.H3;
        long a = wu1Var != null ? wu1Var.a() : this.I3;
        Object[] objArr = 0;
        Object[] objArr2 = 0;
        byte b = 1;
        boolean z = qd.b(this.U, n()) != null;
        a1 a1Var = new a1(getContext(), this.N4);
        a1Var.J0 = new lw1(this, z, objArr2 == true ? 1 : 0);
        a1Var.l1(charSequence);
        a1Var.S2 = new fw1(this, (byte) 26);
        a1Var.d2 = new mw1(this, yjfVar, objArr == true ? 1 : 0);
        a1Var.j1(a, this.R2 != null, new kw1(this, a, b));
        a1Var.show();
    }

    public final void u2() {
        AnimatorSet animatorSet = new AnimatorSet();
        try {
            performHapticFeedback(3, 2);
        } catch (Exception unused) {
        }
        ObjectAnimator ofFloat = ObjectAnimator.ofFloat(this, "lockAnimatedTranslation", this.b5);
        ofFloat.setStartDelay(100L);
        ofFloat.setDuration(350L);
        ObjectAnimator ofFloat2 = ObjectAnimator.ofFloat(this, "snapAnimationProgress", 1.0f);
        ofFloat2.setInterpolator(t43.h);
        ofFloat2.setDuration(250L);
        boolean z = oia.a;
        SharedPreferences.Editor edit = gg7.g1().edit();
        edit.putInt("lockRecordAudioVideoHint", 3);
        edit.apply();
        animatorSet.playTogether(ofFloat2, ofFloat, ObjectAnimator.ofFloat(this, "slideToCancelProgress", 1.0f).setDuration(200L), ObjectAnimator.ofFloat(this.c2, "cancelToProgress", 1.0f));
        animatorSet.start();
        v3();
    }

    public final void u3(int i) {
        byte b;
        if (this.o1) {
            return;
        }
        if (this.u1 != null || gg7.g1().getBoolean("asr_live_text", true)) {
            vwf vwfVar = this.u1;
            byte b2 = 10;
            if (vwfVar != null && vwfVar.Q && ((b = vwfVar.c) == 2 || b == 4)) {
                if (i != 1 && i != 2 && i != 4 && i != 5) {
                    pm.h3(new jv1(this, b2));
                    return;
                }
                vwfVar.j("field: record state " + i, true);
                return;
            }
            if (vwfVar == null || vwfVar.c != 3) {
                if (i == 0) {
                    pm.h3(new jv1(this, b2));
                    return;
                } else {
                    if (vwfVar != null) {
                        vwfVar.j("record state " + i, true);
                        return;
                    }
                    return;
                }
            }
            if (i == 1 || i == 2 || i == 4 || i == 5 || i == 0) {
                vwfVar.j("review: record state " + i, true);
            }
        }
    }

    @Override // tue
    public final void updateColors() {
        TextPaint textPaint;
        wue wueVar = this.N4;
        try {
            ux1 ux1Var = this.I0;
            if (ux1Var != null) {
                bwe.l(ux1Var, 34, ave.Ge, wueVar);
                bwe.v(this.I0, ave.He, wueVar);
                bwe.y(this.I0, ave.gg, wueVar);
            }
            Paint paint = this.I2;
            if (paint != null) {
                paint.setColor(M0(ave.Mf));
            }
            cz1 cz1Var = this.J0;
            if (cz1Var != null) {
                ((kpa) cz1Var.c).setTextColor(M0(ave.Fl));
                cz1Var.invalidate();
            }
            AnimatedArrowDrawable animatedArrowDrawable = this.x4;
            if (animatedArrowDrawable != null) {
                animatedArrowDrawable.a.setColor(M0(ave.Fl));
                animatedArrowDrawable.invalidateSelf();
            }
            cx1 cx1Var = this.N0;
            if (cx1Var != null && this.O0 != 0 && cx1Var.getBackground() != null) {
                int M0 = M0((this.K0 != Integer.MAX_VALUE || g1()) ? ave.Je : ave.Fl);
                if (M0 != this.O0) {
                    this.O0 = M0;
                    ave.G1(cx1Var.getBackground(), Color.argb(24, Color.red(M0), Color.green(M0), Color.blue(M0)), true);
                }
            }
        } catch (Exception e) {
            qe4.g(e, true);
        }
        L();
        xo3 xo3Var = this.m1;
        if (xo3Var != null) {
            xo3Var.Q();
        }
        M2();
        RecordCircle recordCircle = this.F2;
        if (recordCircle != null) {
            recordCircle.j();
        }
        az1 az1Var = this.d2;
        if (az1Var != null) {
            az1Var.h();
        }
        SlideTextView slideTextView = this.c2;
        if (slideTextView != null) {
            slideTextView.b();
        }
        ez1 ez1Var = this.c1;
        if (ez1Var != null && (textPaint = ez1Var.J) != null) {
            textPaint.setColor(ez1Var.P.M0(ave.A6));
        }
        fx1 fx1Var = this.j1;
        if (fx1Var != null) {
            fx1Var.e.setColor(ave.v0(null, ave.U6, false));
            fx1Var.P = 0;
            mpf mpfVar = fx1Var.T;
            if (mpfVar != null) {
                mpfVar.b();
            }
        }
        NumberTextView numberTextView = this.f0;
        if (numberTextView != null && this.I0 != null) {
            if (this.h0 - this.g0 < 0) {
                numberTextView.setTextColor(M0(ave.j7));
            } else {
                numberTextView.setTextColor(M0(ave.s6));
            }
        }
        M0(ave.Nf);
        sx1 sx1Var = this.q0;
        if (sx1Var != null) {
            sx1Var.d.setColor(ave.v0(null, ave.rj, false));
            cn0 cn0Var = sx1Var.r;
            if (cn0Var != null) {
                cn0Var.updateColors();
            }
            sx1Var.invalidate();
        }
        ky1 ky1Var = this.z2;
        if (ky1Var != null) {
            ky1Var.d();
        }
        int M02 = this.e1 ? M0(ave.Fl) : -1;
        ax1 ax1Var = this.f1;
        if (ax1Var != null && (!this.N8 || M02 != this.L8)) {
            this.N8 = true;
            this.L8 = M02;
            ax1Var.setColorFilter(new PorterDuffColorFilter(M02, PorterDuff.Mode.SRC_IN));
        }
        int M03 = M0(ave.c6);
        if (this.O8 && M03 == this.M8) {
            return;
        }
        this.O8 = true;
        this.M8 = M03;
        tw1 tw1Var = this.U0;
        if (tw1Var != null) {
            tw1Var.setBackground(ave.d0(M03, 1, -1));
        }
        ImageView imageView = this.V0;
        if (imageView != null) {
            float M = pm.M(19.0f);
            int M2 = pm.M(1.0f);
            int M3 = pm.M(3.0f);
            imageView.setBackground(ave.U(M, M03, M2, M3, M2, M3));
        }
    }

    public final void v(fba fbaVar) {
        vy1 vy1Var = this.R3;
        if (vy1Var != null) {
            fbaVar.H = vy1Var.r0();
            fbaVar.J = this.R3.X();
        }
    }

    public final boolean v0(TL_keyboard.KeyboardButtonProto keyboardButtonProto, z77 z77Var, z77 z77Var2, tq1 tq1Var) {
        wu1 wu1Var;
        int i;
        int i2 = 0;
        if (keyboardButtonProto != null && z77Var2 != null && ((wu1Var = this.H3) == null || wu1Var.k4 != 5)) {
            TL_keyboard.TL_inlineButtonTypeCopy tL_inlineButtonTypeCopy = (TL_keyboard.TL_inlineButtonTypeCopy) jvd.a(keyboardButtonProto, TL_keyboard.TL_inlineButtonTypeCopy.class);
            TL_keyboard.TL_inlineButtonTypeUserProfile tL_inlineButtonTypeUserProfile = (TL_keyboard.TL_inlineButtonTypeUserProfile) jvd.a(keyboardButtonProto, TL_keyboard.TL_inlineButtonTypeUserProfile.class);
            TL_keyboard.TL_buttonTypeRequestPeer tL_buttonTypeRequestPeer = (TL_keyboard.TL_buttonTypeRequestPeer) jvd.a(keyboardButtonProto, TL_keyboard.TL_buttonTypeRequestPeer.class);
            TL_keyboard.TL_inlineButtonTypeSwitchInline tL_inlineButtonTypeSwitchInline = (TL_keyboard.TL_inlineButtonTypeSwitchInline) jvd.a(keyboardButtonProto, TL_keyboard.TL_inlineButtonTypeSwitchInline.class);
            TL_keyboard.TL_inlineButtonTypeUrl tL_inlineButtonTypeUrl = (TL_keyboard.TL_inlineButtonTypeUrl) jvd.a(keyboardButtonProto, TL_keyboard.TL_inlineButtonTypeUrl.class);
            if (tL_inlineButtonTypeCopy != null) {
                pm.g(tL_inlineButtonTypeCopy.copy_text);
                j41.b0(wu1Var).i(rf6.a0(null, null, 2131750807, tL_inlineButtonTypeCopy.copy_text)).k(true);
                return true;
            }
            if (keyboardButtonProto instanceof TL_keyboard.TL_keyboardButton) {
                TL_keyboard.TL_keyboardButton tL_keyboardButton = (TL_keyboard.TL_keyboardButton) keyboardButtonProto;
                if (tL_keyboardButton.type instanceof TL_keyboard.TL_buttonTypeDefault) {
                    fba d = fba.d(tL_keyboardButton.text, this.I3, z77Var, getThreadMessage(), null, false, null, null, null, true, 0, 0, null, false);
                    d.K = wu1Var != null ? wu1Var.h7() : null;
                    d.Q = this.G8;
                    this.G8 = 0L;
                    this.N0.setEffect(0L);
                    hba.B(this.U).q0(d);
                    return true;
                }
            }
            Activity activity = this.G3;
            if (tL_inlineButtonTypeUrl != null) {
                if (j4h.A(tL_inlineButtonTypeUrl.url)) {
                    j4h.s(activity, Uri.parse(tL_inlineButtonTypeUrl.url), true, true, tq1Var);
                    return true;
                }
                sk.o0(this.H3, tL_inlineButtonTypeUrl.url, false, true, true, false, tq1Var, null, this.N4);
                return true;
            }
            if (jvd.c(keyboardButtonProto, TL_keyboard.TL_buttonTypeRequestPhone.class)) {
                wu1Var.ic(2, z77Var2);
                return true;
            }
            if (!jvd.c(keyboardButtonProto, TL_keyboard.TL_buttonTypeRequestPoll.class)) {
                if (jvd.b(keyboardButtonProto)) {
                    fac facVar = z77Var2.k;
                    long j = facVar.via_bot_id;
                    if (j == 0) {
                        j = facVar.from_id.user_id;
                    }
                    long j2 = j;
                    ly1 ly1Var = new ly1(this, z77Var2, j2, keyboardButtonProto, z77Var, gg7.w1(this.U).b2(Long.valueOf(j)));
                    if (i9i.b(this.U, j2) || gg7.w1(this.U).Y3.contains(Long.valueOf(j2))) {
                        ly1Var.run();
                        return true;
                    }
                    sk.m(wu1Var, gg7.w1(this.U).b2(Long.valueOf(this.I3)), new bf2((Object) this, (Object) ly1Var, j2, (byte) 16), null);
                    return true;
                }
                if (jvd.c(keyboardButtonProto, TL_keyboard.TL_buttonTypeRequestGeoLocation.class)) {
                    AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(activity);
                    String M0 = rf6.M0(2131744946, "ShareYouLocationTitle");
                    bf bfVar = alertDialog$Builder.a;
                    bfVar.V = M0;
                    bfVar.X = rf6.M0(2131744948, "ShareYouLocationInfo");
                    alertDialog$Builder.j(rf6.M0(2131747363, "OK"), new cg((Object) this, (Object) z77Var2, (Object) keyboardButtonProto, (byte) 17));
                    alertDialog$Builder.g(rf6.M0(2131752532, "Cancel"), null);
                    wu1Var.showDialog(bfVar);
                    return true;
                }
                if (jvd.c(keyboardButtonProto, TL_keyboard.TL_inlineButtonTypeCallback.class) || jvd.c(keyboardButtonProto, TL_keyboard.TL_inlineButtonTypeGame.class) || jvd.c(keyboardButtonProto, TL_keyboard.TL_inlineButtonTypeBuy.class) || jvd.c(keyboardButtonProto, TL_keyboard.TL_inlineButtonTypeUrlAuth.class)) {
                    hba.B(this.U).m0(true, z77Var2, keyboardButtonProto, null, null, wu1Var);
                    return true;
                }
                if (tL_inlineButtonTypeSwitchInline != null) {
                    if (!wu1Var.fb(tL_inlineButtonTypeSwitchInline)) {
                        if (!tL_inlineButtonTypeSwitchInline.same_peer) {
                            Bundle l = of4.l(1, "onlySelect", "dialogsType", true);
                            if ((tL_inlineButtonTypeSwitchInline.flags & 2) != 0) {
                                l.putBoolean("allowGroups", false);
                                l.putBoolean("allowMegagroups", false);
                                l.putBoolean("allowLegacyGroups", false);
                                l.putBoolean("allowUsers", false);
                                l.putBoolean("allowChannels", false);
                                l.putBoolean("allowBots", false);
                                ArrayList<jzb> arrayList = tL_inlineButtonTypeSwitchInline.peer_types;
                                int size = arrayList.size();
                                while (i2 < size) {
                                    jzb jzbVar = arrayList.get(i2);
                                    i2++;
                                    jzb jzbVar2 = jzbVar;
                                    if (jzbVar2 == jzb.e) {
                                        l.putBoolean("allowUsers", true);
                                    } else if (jzbVar2 == jzb.a) {
                                        l.putBoolean("allowBots", true);
                                    } else if (jzbVar2 == jzb.b) {
                                        l.putBoolean("allowChannels", true);
                                    } else if (jzbVar2 == jzb.c) {
                                        l.putBoolean("allowLegacyGroups", true);
                                    } else if (jzbVar2 == jzb.d) {
                                        l.putBoolean("allowMegagroups", true);
                                    }
                                }
                            }
                            jl3 jl3Var = new jl3(l);
                            jl3Var.H2 = new cg((Object) this, (Object) z77Var2, (Object) tL_inlineButtonTypeSwitchInline, (byte) 18);
                            wu1Var.presentFragment(jl3Var);
                            return true;
                        }
                        fac facVar2 = z77Var2.k;
                        long j3 = facVar2.from_id.user_id;
                        long j4 = facVar2.via_bot_id;
                        if (j4 != 0) {
                            j3 = j4;
                        }
                        s8d b2 = gg7.w1(this.V.a).b2(Long.valueOf(j3));
                        if (b2 != null) {
                            setFieldText("@" + iif.p(b2) + " " + tL_inlineButtonTypeSwitchInline.query);
                            return true;
                        }
                    }
                } else if (tL_inlineButtonTypeUserProfile != null) {
                    if (gg7.w1(this.U).b2(Long.valueOf(tL_inlineButtonTypeUserProfile.user_id)) != null) {
                        Bundle bundle = new Bundle();
                        bundle.putLong("user_id", tL_inlineButtonTypeUserProfile.user_id);
                        wu1Var.presentFragment(new ProfileActivity(bundle, null));
                        return true;
                    }
                } else if (tL_buttonTypeRequestPeer != null) {
                    TLRPC.RequestPeerType requestPeerType = tL_buttonTypeRequestPeer.peer_type;
                    if (requestPeerType == null || z77Var2.k == null) {
                        qe4.d("button.peer_type is null");
                    } else {
                        if (!(requestPeerType instanceof TLRPC.TL_requestPeerTypeCreateBot)) {
                            if ((requestPeerType instanceof TLRPC.TL_requestPeerTypeUser) && (i = tL_buttonTypeRequestPeer.max_quantity) > 1) {
                                TLRPC.TL_requestPeerTypeUser tL_requestPeerTypeUser = (TLRPC.TL_requestPeerTypeUser) requestPeerType;
                                Boolean bool = tL_requestPeerTypeUser.bot;
                                Boolean bool2 = tL_requestPeerTypeUser.premium;
                                qv1 qv1Var = new qv1(this, z77Var2, tL_buttonTypeRequestPeer);
                                bm7 bm7Var = bm7.o2;
                                org.telegram.ui.ActionBar.e R = LaunchActivity.R();
                                if (R == null || bm7.o2 != null) {
                                    return false;
                                }
                                bm7 bm7Var2 = new bm7(R, i, bool, bool2, qv1Var);
                                bm7Var2.show();
                                bm7.o2 = bm7Var2;
                                return false;
                            }
                            Bundle l2 = of4.l(15, "onlySelect", "dialogsType", true);
                            fac facVar3 = z77Var2.k;
                            if (facVar3 != null) {
                                bnc bncVar = facVar3.from_id;
                                if (bncVar instanceof wnc) {
                                    l2.putLong("requestPeerBotId", bncVar.user_id);
                                }
                            }
                            try {
                                SerializedData serializedData = new SerializedData(tL_buttonTypeRequestPeer.peer_type.getObjectSize());
                                tL_buttonTypeRequestPeer.peer_type.serializeToStream(serializedData);
                                l2.putByteArray("requestPeerType", serializedData.toByteArray());
                                serializedData.cleanup();
                            } catch (Exception e) {
                                qe4.g(e, true);
                            }
                            jl3 jl3Var2 = new jl3(l2);
                            jl3Var2.H2 = new qv1(this, z77Var2, tL_buttonTypeRequestPeer);
                            wu1Var.presentFragment(jl3Var2);
                            return false;
                        }
                        s8d h = getParentFragment() != null ? getParentFragment().h() : gg7.w1(this.U).b2(Long.valueOf(this.I3));
                        if (h != null) {
                            b13.e(getContext(), this.U, h, (TLRPC.TL_requestPeerTypeCreateBot) tL_buttonTypeRequestPeer.peer_type, false, new qv0(this, z77Var2, tL_buttonTypeRequestPeer, h, false, (byte) 3), this.N4, null);
                            return false;
                        }
                    }
                }
                return true;
            }
            TL_keyboard.TL_buttonTypeRequestPoll tL_buttonTypeRequestPoll = (TL_keyboard.TL_buttonTypeRequestPoll) jvd.a(keyboardButtonProto, TL_keyboard.TL_buttonTypeRequestPoll.class);
            Boolean valueOf = (tL_buttonTypeRequestPoll.flags & 1) != 0 ? Boolean.valueOf(tL_buttonTypeRequestPoll.quiz) : null;
            wu1Var.xa();
            l51 l51Var = wu1Var.c2;
            if (l51Var != null) {
                l51Var.e2 = false;
                l51Var.E2.setVisibility(8);
                l51Var.f1(false, valueOf);
                return false;
            }
        }
        return false;
    }

    public void v1() {
        if ((N0() && B()) || org.telegram.ui.ActionBar.e.hasSheets(this.H3)) {
            return;
        }
        vy1 vy1Var = this.R3;
        if (vy1Var != null) {
            vy1Var.B0();
        }
        ux1 ux1Var = this.I0;
        if (ux1Var == null || pm.J3(ux1Var)) {
            return;
        }
        this.I0.clearFocus();
        this.I0.requestFocus();
    }

    public final boolean v2() {
        wu1 wu1Var = this.H3;
        TLRPC.EncryptedChat encryptedChat = wu1Var != null ? wu1Var.h : null;
        return encryptedChat == null || pm.Z0(encryptedChat.layer) >= 101;
    }

    public final void v3() {
        if ((this.u1 == null && !qei.a()) || this.Q2 || this.o1) {
            return;
        }
        F0().v();
    }

    public final void w(float f) {
        this.X1 = f;
        ma9 ma9Var = this.l1;
        if (ma9Var != null) {
            ma9Var.setNewContentAlpha(1.0f);
            this.l1.setAlpha(Math.max(0.0f, 1.0f - (1.8f * f)));
            float V1 = pm.V1(1.0f, 0.94f, f);
            this.l1.setPivotX(pm.M(17.0f));
            this.l1.setPivotY(r4.getHeight() / 2.0f);
            this.l1.setScaleX(V1);
            this.l1.setScaleY(V1);
            this.l1.setTranslationX((-pm.M(20.0f)) * f);
            this.l1.setVisibility(f >= 1.0f ? 4 : 0);
        }
        exf exfVar = this.V1;
        if (exfVar != null) {
            exfVar.setModeProgress(f);
            this.V1.setVisibility(f <= 0.0f ? 8 : 0);
        }
    }

    public final void w0() {
        d87 d87Var;
        ha7 b;
        iqb iqbVar;
        int i;
        ha7 b2;
        z77 z77Var = this.R2;
        if (z77Var != null) {
            boolean F5 = z77Var.F5();
            wu1 wu1Var = this.H3;
            if (F5 && !gd2.z(this.U, 24, z77.E0(this.R2.k))) {
                if (wu1Var == null || (b2 = wu1Var.D5) == null) {
                    b2 = ha7.b(this.R2.k.suggested_post);
                }
                if (!l0b.R(this.U, b2.a)) {
                    if (wu1Var != null) {
                        wu1Var.Nc(b2);
                        return;
                    }
                    return;
                }
            }
            if (this.g0 - this.h0 < 0) {
                NumberTextView numberTextView = this.f0;
                if (numberTextView != null) {
                    pm.F3(3.5f, numberTextView, null);
                    try {
                        this.f0.performHapticFeedback(3, 2);
                    } catch (Exception unused) {
                    }
                }
                if (gg7.w1(this.U).R3() || gg7.w1(this.U).r4.z1.f() <= this.h0) {
                    return;
                }
                m2();
                return;
            }
            byte b3 = 1;
            if (this.J2 != 0) {
                g2(0, true);
                this.Y0.r(false);
                if (this.r4) {
                    h2(false, true, false, true);
                    this.d4 = true;
                    pm.i3(new jv1(this, b3), 200L);
                }
            }
            ux1 ux1Var = this.I0;
            CharSequence textToUse = ux1Var == null ? "" : ux1Var.getTextToUse();
            z77 z77Var2 = this.R2;
            if (z77Var2 == null || z77Var2.D != 19) {
                textToUse = pm.q1(textToUse);
            }
            CharSequence[] charSequenceArr = {textToUse};
            if (TextUtils.isEmpty(charSequenceArr[0])) {
                mfc mfcVar = this.R2.k.media;
                if ((mfcVar instanceof ogc) || (mfcVar instanceof vfc) || mfcVar == null) {
                    pm.F3(-3.0f, this.I0, null);
                    dy0.H.a();
                    return;
                }
            }
            ArrayList Z = cw6.e0(this.U).Z(charSequenceArr, v2(), true);
            if (!TextUtils.equals(charSequenceArr[0], this.R2.v) || ((Z != null && !Z.isEmpty()) || !this.R2.k.entities.isEmpty() || (this.R2.k.media instanceof ogc))) {
                z77 z77Var3 = this.R2;
                z77Var3.y1 = charSequenceArr[0];
                z77Var3.z1 = Z;
                z77Var3.A1 = this.Q3;
                if (wu1Var != null && (iqbVar = wu1Var.e) != null && (((i = z77Var3.D) == 0 || i == 19) && !gd2.m(iqbVar))) {
                    z77 z77Var4 = this.R2;
                    z77Var4.A1 = false;
                    fac facVar = z77Var4.k;
                    facVar.flags &= -513;
                    facVar.media = null;
                } else if (wu1Var == null || (d87Var = wu1Var.C5) == null) {
                    z77 z77Var5 = this.R2;
                    z77Var5.A1 = false;
                    int i2 = z77Var5.D;
                    if (i2 == 0 || i2 == 19) {
                        fac facVar2 = z77Var5.k;
                        facVar2.flags |= 512;
                        facVar2.media = new vfc();
                    }
                } else {
                    if (wu1Var.d6 instanceof jdd) {
                        z77 z77Var6 = this.R2;
                        z77Var6.A1 = false;
                        int i3 = z77Var6.D;
                        if (i3 == 0 || i3 == 19) {
                            z77Var6.k.media = new vfc();
                            this.R2.k.flags |= 512;
                        }
                    } else {
                        tcd tcdVar = d87Var.v;
                        z77 z77Var7 = this.R2;
                        if (tcdVar != null) {
                            z77Var7.A1 = false;
                            fac facVar3 = z77Var7.k;
                            facVar3.flags |= 512;
                            facVar3.media = new ogc();
                            this.R2.k.media.webpage = wu1Var.C5.v;
                        } else {
                            z77Var7.A1 = false;
                            int i4 = z77Var7.D;
                            if (i4 == 0 || i4 == 19) {
                                fac facVar4 = z77Var7.k;
                                facVar4.flags |= 512;
                                facVar4.media = new vfc();
                            }
                        }
                    }
                    fac facVar5 = this.R2.k;
                    d87 d87Var2 = wu1Var.C5;
                    facVar5.invert_media = d87Var2.r;
                    if (d87Var2.o) {
                        mfc mfcVar2 = facVar5.media;
                        if (mfcVar2 instanceof ogc) {
                            boolean z = d87Var2.q;
                            mfcVar2.force_small_media = z;
                            mfcVar2.force_large_media = !z;
                        }
                    }
                }
                if (this.R2.F5()) {
                    fba a = fba.a(z77.E0(this.R2.k), this.R2.y1.toString());
                    if (wu1Var == null || (b = wu1Var.D5) == null) {
                        b = ha7.b(this.R2.k.suggested_post);
                    }
                    a.V = b;
                    a.T = nth.n(this.R2.k.saved_peer_id);
                    a.G = this.R2.E2();
                    z77 z77Var8 = this.R2;
                    a.r = z77Var8;
                    a.D = z77Var8;
                    boolean z2 = z77Var8.I0() instanceof TLRPC.TL_document;
                    z77 z77Var9 = this.R2;
                    if (z2) {
                        a.g = (TLRPC.TL_document) z77Var9.I0();
                        a.b = a.a;
                        a.a = null;
                    } else {
                        mfc mfcVar3 = z77Var9.k.media;
                        if (mfcVar3 != null && !(mfcVar3 instanceof vfc)) {
                            TLRPC.Photo photo = mfcVar3.photo;
                            if (photo instanceof TLRPC.TL_photo) {
                                a.d = (TLRPC.TL_photo) photo;
                            } else {
                                a.c = mfcVar3;
                            }
                            a.b = a.a;
                            a.a = null;
                        }
                    }
                    hba.B(this.U).q0(a);
                } else {
                    hba B = hba.B(this.U);
                    z77 z77Var10 = this.R2;
                    B.s(z77Var10, null, null, null, null, null, null, null, false, z77Var10.E2(), null);
                }
            }
            U1(null, null, false);
        }
    }

    public final void w1() {
        if (N0() && B()) {
            return;
        }
        wu1 wu1Var = this.H3;
        if (org.telegram.ui.ActionBar.e.hasSheets(wu1Var)) {
            return;
        }
        p2((pm.D || pm.E || (wu1Var != null && wu1Var.isInBubbleMode()) || this.b3) ? 0 : 2, 0, true, true);
        vy1 vy1Var = this.R3;
        if (vy1Var != null) {
            vy1Var.B0();
        }
        ux1 ux1Var = this.I0;
        if (ux1Var != null) {
            ux1Var.requestFocus();
        }
        pm.J3(this.I0);
        if (this.b3) {
            this.d3 = true;
            return;
        }
        if (pm.D || this.r3 || pm.E) {
            return;
        }
        if (wu1Var == null || !wu1Var.isInBubbleMode()) {
            this.c4 = true;
            ny1 ny1Var = this.Y0;
            if (ny1Var != null) {
                ny1Var.onTouchEvent(MotionEvent.obtain(SystemClock.uptimeMillis(), SystemClock.uptimeMillis(), 3, 0.0f, 0.0f, 0));
            }
            ex1 ex1Var = this.j4;
            pm.r(ex1Var);
            pm.i3(ex1Var, 100L);
        }
    }

    public final void w2() {
        if (this.I0 != null) {
            int M = pm.M(1.5f + ((!X0() || this.p7) ? 0 : 38));
            FrameLayout.LayoutParams layoutParams = (FrameLayout.LayoutParams) this.I0.getLayoutParams();
            if (layoutParams.bottomMargin != M) {
                layoutParams.bottomMargin = M;
                this.I0.setLayoutParams(layoutParams);
            }
            xn9 xn9Var = this.u2;
            if (xn9Var != null) {
                FrameLayout.LayoutParams layoutParams2 = (FrameLayout.LayoutParams) xn9Var.getLayoutParams();
                if (layoutParams2.bottomMargin != M) {
                    layoutParams2.bottomMargin = M;
                    this.u2.setLayoutParams(layoutParams2);
                }
            }
        }
    }

    public boolean x() {
        return false;
    }

    public final void x0(Canvas canvas, boolean z) {
        if (this.l6) {
            int A = (int) of4.A(1.0f, this.p6, ave.c3.getIntrinsicHeight(), this.L2);
            View view = this.y2;
            if (view != null && view.getVisibility() == 0) {
                A = (int) (((1.0f - getTopViewEnterProgress()) * this.y2.getLayoutParams().height) + A);
            }
            int intrinsicHeight = ave.c3.getIntrinsicHeight() + A;
            if (z) {
                ave.c3.setAlpha((int) (this.p6 * 255.0f));
                ave.c3.setBounds(0, A, getMeasuredWidth(), intrinsicHeight);
                ave.c3.draw(canvas);
            }
            int M0 = M0(ave.De);
            Paint paint = this.o6;
            paint.setColor(M0);
            canvas.drawRect(0.0f, intrinsicHeight, getWidth(), getHeight(), paint);
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:24:0x0067  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void x1() {
        wu1 wu1Var;
        Editable editable;
        zk9 zk9Var;
        CharSequence[] charSequenceArr;
        ArrayList Z;
        if (this.I0 == null || (wu1Var = this.H3) == null) {
            return;
        }
        gg7.w1(this.U);
        boolean z = n21.a;
        trc trcVar = this.w2;
        if (trcVar != null) {
            zk9Var = new zk9(trcVar);
        } else {
            Editable text = this.I0.getText();
            if (!TextUtils.isEmpty(text) && TextUtils.indexOf((CharSequence) text, '`') >= 0) {
                try {
                    charSequenceArr = new CharSequence[]{new SpannableStringBuilder(text)};
                    Z = cw6.e0(this.U).Z(charSequenceArr, true, true);
                } catch (Exception e) {
                    qe4.g(e, true);
                }
                if (Z != null && !Z.isEmpty()) {
                    editable = new SpannableStringBuilder(charSequenceArr[0]);
                    z77.b(editable, Z, false, false, false, false, 0);
                    zk9 zk9Var2 = new zk9(editable);
                    if (editable == text) {
                        int selectionStart = this.I0.getSelectionStart();
                        int selectionEnd = this.I0.getSelectionEnd();
                        if (selectionStart < 0) {
                            selectionStart = this.I0.length();
                        }
                        if (selectionEnd < 0) {
                            selectionEnd = selectionStart;
                        }
                        zk9Var2.c = selectionStart;
                        zk9Var2.d = selectionEnd;
                    }
                    zk9Var2.P = new fw1(this, (byte) 10);
                    zk9Var = zk9Var2;
                }
            }
            editable = text;
            zk9 zk9Var22 = new zk9(editable);
            if (editable == text) {
            }
            zk9Var22.P = new fw1(this, (byte) 10);
            zk9Var = zk9Var22;
        }
        zk9Var.setResourceProvider(this.N4);
        zk9Var.N = wu1Var;
        zk9Var.s = wu1Var.Y;
        zk9Var.w = wu1Var.e0;
        zk9Var.O = new fw1(this, (byte) 11);
        wu1Var.presentFragment(zk9Var);
    }

    public final void x2() {
        rw1 rw1Var;
        agd agdVar;
        if (this.I0 == null || (rw1Var = this.q2) == null) {
            return;
        }
        oc c = oc.c(this.U);
        long j = this.I3;
        if (j > 0 && c.f(j) && !c.e) {
            c.h();
        }
        int i = this.U;
        long j2 = this.I3;
        int i2 = wc.h;
        oc c2 = oc.c(i);
        boolean z = j2 > 0 && c2.f(j2) && (agdVar = (agd) c2.h) != null && !TextUtils.isEmpty(agdVar.active_provider);
        if (z && this.j7 == null) {
            wc wcVar = new wc(getContext(), this.U, this.H3, this.N4);
            this.j7 = wcVar;
            wcVar.setVisibility(8);
            rw1Var.addView(this.j7, g2i.d(-1, 44.0f, 83, 52.0f, 0.0f, 0.0f, 0.0f));
        }
        wc wcVar2 = this.j7;
        if (wcVar2 != null) {
            if ((wcVar2.getVisibility() == 0) != z) {
                this.j7.setVisibility(z ? 0 : 8);
                gc gcVar = this.o7;
                if (z) {
                    k2(false);
                    r2(false);
                    getViewTreeObserver().addOnPreDrawListener(gcVar);
                } else {
                    getViewTreeObserver().removeOnPreDrawListener(gcVar);
                }
                H2(this.t7);
                requestLayout();
            }
        }
        w2();
    }

    public final void y() {
        if (this.Y0.getParent() == null) {
            vbg vbgVar = this.d9;
            ViewGroup viewGroup = this.f2;
            ny1 ny1Var = this.Y0;
            if (vbgVar == null) {
                viewGroup.addView(ny1Var);
            } else {
                viewGroup.addView(ny1Var, g2i.c(-1.0f, -1));
            }
        }
    }

    public final boolean y0(Canvas canvas, qjf qjfVar) {
        float f;
        float f2;
        float f3;
        float f4;
        float e = this.b9.e(this.I0.canScrollVertically(-1));
        float e2 = this.c9.e(this.I0.canScrollVertically(1));
        if (e <= 0.0f && e2 <= 0.0f) {
            return ((Boolean) qjfVar.run()).booleanValue();
        }
        canvas.saveLayerAlpha(0.0f, 0.0f, this.I0.getX() + this.I0.getMeasuredWidth() + pm.M(5.0f), this.I0.getY() + this.I0.getMeasuredHeight() + pm.M(2.0f), ws7.d4, 31);
        boolean booleanValue = ((Boolean) qjfVar.run()).booleanValue();
        canvas.save();
        LinearGradient linearGradient = this.Z8;
        Paint paint = this.Y8;
        Matrix matrix = this.a9;
        if (e > 0.0f) {
            RectF rectF = pm.P;
            f3 = 255.0f;
            f4 = 16.0f;
            f = 0.0f;
            f2 = 5.0f;
            rectF.set(this.I0.getX() - pm.M(5.0f), (this.I0.getY() + this.L2) - 1.0f, this.I0.getX() + this.I0.getMeasuredWidth() + pm.M(5.0f), this.I0.getY() + this.L2 + pm.M(13.0f));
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
            RectF rectF2 = pm.P;
            rectF2.set(this.I0.getX() - pm.M(f2), (this.I0.getY() + this.I0.getMeasuredHeight()) - pm.M(15.0f), this.I0.getX() + this.I0.getMeasuredWidth() + pm.M(f2), this.I0.getY() + this.I0.getMeasuredHeight() + pm.M(2.0f) + 1.0f);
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

    public final void y1(CharSequence charSequence, CharSequence charSequence2, String str) {
        wu1 wu1Var;
        if (this.I0 == null || (wu1Var = this.H3) == null) {
            return;
        }
        gg7.w1(this.U);
        boolean z = n21.a;
        zk9 zk9Var = new zk9(str);
        zk9Var.h = charSequence;
        zk9Var.n = charSequence2;
        zk9Var.setResourceProvider(this.N4);
        zk9Var.N = wu1Var;
        zk9Var.s = wu1Var.Y;
        zk9Var.w = wu1Var.e0;
        zk9Var.P = new jv1(this, (byte) 21);
        zk9Var.O = new jv1(this, (byte) 22);
        wu1Var.presentFragment(zk9Var);
    }

    public final void y2() {
        cx1 cx1Var = this.N0;
        if (cx1Var != null) {
            boolean z = qd.b(this.U, n()) != null;
            od odVar = this.A6;
            if (odVar == null) {
                if (!z) {
                    return;
                }
                odVar = new od(cx1Var);
                this.A6 = odVar;
                cx1Var.k0 = odVar;
                cx1Var.m0 = this;
            }
            if (odVar.b != z) {
                odVar.b = z;
                odVar.d();
            }
            if (z) {
                D0();
            }
        }
    }

    public final boolean z(boolean z) {
        return SystemClock.uptimeMillis() < this.W8 || z || this.T3 != null || d1() || t3();
    }

    /* JADX WARN: Removed duplicated region for block: B:41:0x01f9  */
    /* JADX WARN: Removed duplicated region for block: B:43:0x0238  */
    /* JADX WARN: Removed duplicated region for block: B:46:0x023b  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void z0(FrameLayout frameLayout, Canvas canvas, float f, float f2, float f3, float f4) {
        cn0 cn0Var;
        ma9 ma9Var = this.l1;
        float trimProgress = (ma9Var == null || !this.M1) ? 0.0f : ma9Var.getTrimProgress();
        if (trimProgress <= 0.0f || this.l1.getVisibility() != 0) {
            return;
        }
        ma9 ma9Var2 = this.l1;
        if (ma9Var2.V0 == null && f4 > f3) {
            ma9Var2.getLocationInWindow(this.x5);
            float trimHandleX = this.l1.getTrimHandleX() + r10[0];
            float O = pm.O(6.0f);
            float O2 = pm.O(11.0f);
            float trimWindowTop = ((this.l1.getTrimWindowTop() + r10[1]) - pm.O(4.0f)) - O;
            vwf vwfVar = this.u1;
            cn0 cn0Var2 = null;
            lwf lwfVar = vwfVar != null ? vwfVar.R : null;
            float fieldBottomInWindow = lwfVar != null ? lwfVar.getFieldBottomInWindow() : Float.NaN;
            if (!Float.isNaN(fieldBottomInWindow) && trimWindowTop < pm.O(2.0f) + fieldBottomInWindow && trimWindowTop > fieldBottomInWindow - pm.O(40.0f)) {
                trimWindowTop = Math.min(pm.O(2.0f) + fieldBottomInWindow, (trimWindowTop + O) - pm.O(2.0f));
            }
            String trimBubbleText = this.l1.getTrimBubbleText();
            float M = pm.M(13.0f);
            TextPaint textPaint = this.r5;
            textPaint.setTextSize(M);
            textPaint.setTypeface(pm.r1("fonts/rmedium.ttf"));
            textPaint.setColor(-1);
            float measureText = textPaint.measureText(trimBubbleText);
            float O3 = pm.O(23.0f) + measureText;
            float O4 = pm.O(29.0f);
            float max = Math.max(pm.M(8.0f), Math.min((pm.q.x - pm.M(8.0f)) - O3, trimHandleX - (O3 / 2.0f)));
            RectF rectF = this.w5;
            rectF.set(max, trimWindowTop - O4, max + O3, trimWindowTop);
            float i = Utilities.i(trimHandleX, rectF.right - pm.M(16.0f), rectF.left + pm.M(16.0f));
            this.u5.rewind();
            float f5 = O4 / 2.0f;
            this.u5.addRoundRect(rectF, f5, f5, Path.Direction.CW);
            this.v5.rewind();
            float f6 = i - O2;
            this.v5.moveTo(f6, trimWindowTop - pm.O(2.0f));
            this.v5.lineTo(f6, trimWindowTop);
            float f7 = trimWindowTop + O;
            float f8 = trimWindowTop;
            this.v5.cubicTo(i - pm.O(6.5f), f8, i - pm.O(3.2f), f7, i, f7);
            Path path = this.v5;
            float O5 = pm.O(3.2f) + i;
            float O6 = pm.O(6.5f) + i;
            float f9 = i + O2;
            path.cubicTo(O5, f7, O6, f8, f9, f8);
            this.v5.lineTo(f9, f8 - pm.O(2.0f));
            this.v5.close();
            this.u5.op(this.v5, Path.Op.UNION);
            canvas.save();
            canvas.translate(-f, -f2);
            canvas.clipRect(-100000.0f, f3, 100000.0f, f4);
            float V1 = pm.V1(0.8f, 1.0f, trimProgress);
            canvas.scale(V1, V1, i, f7);
            canvas.translate(0.0f, (1.0f - trimProgress) * pm.M(6.0f));
            en0 en0Var = this.N1;
            if (en0Var != null) {
                boolean z = frameLayout != this;
                cn0Var2 = z ? this.z5 : this.A5;
                if (cn0Var2 == null) {
                    cn0Var = en0Var.c(frameLayout, this.B5, false);
                    cn0Var.s(0.0f);
                    cn0Var.a0 = 0.0f;
                    if (z) {
                        this.z5 = cn0Var;
                    } else {
                        this.A5 = cn0Var;
                    }
                    if (cn0Var != null) {
                        canvas.save();
                        canvas.clipPath(this.u5);
                        canvas.translate(f, f2);
                        cn0Var.setBounds((int) Math.floor(rectF.left - f), (int) Math.floor(rectF.top - f2), (int) Math.ceil(rectF.right - f), (int) Math.ceil(f7 - f2));
                        cn0Var.setAlpha((int) (trimProgress * 255.0f));
                        cn0Var.draw(canvas);
                        canvas.restore();
                    }
                    int q1 = ave.q1((cn0Var == null ? 0.5f : 0.6f) * trimProgress, -16777216);
                    Paint paint = this.s5;
                    paint.setColor(q1);
                    canvas.drawPath(this.u5, paint);
                    Paint.Style style = Paint.Style.STROKE;
                    Paint paint2 = this.t5;
                    paint2.setStyle(style);
                    paint2.setStrokeWidth(pm.O(0.66f));
                    paint2.setColor(ave.q1(0.16f * trimProgress, -1));
                    canvas.drawPath(this.u5, paint2);
                    textPaint.setAlpha((int) (trimProgress * 255.0f));
                    canvas.drawText(trimBubbleText, rectF.centerX() - (measureText / 2.0f), rectF.centerY() - ((textPaint.ascent() + textPaint.descent()) / 2.0f), textPaint);
                    canvas.restore();
                }
            }
            cn0Var = cn0Var2;
            if (cn0Var != null) {
            }
            int q12 = ave.q1((cn0Var == null ? 0.5f : 0.6f) * trimProgress, -16777216);
            Paint paint3 = this.s5;
            paint3.setColor(q12);
            canvas.drawPath(this.u5, paint3);
            Paint.Style style2 = Paint.Style.STROKE;
            Paint paint22 = this.t5;
            paint22.setStyle(style2);
            paint22.setStrokeWidth(pm.O(0.66f));
            paint22.setColor(ave.q1(0.16f * trimProgress, -1));
            canvas.drawPath(this.u5, paint22);
            textPaint.setAlpha((int) (trimProgress * 255.0f));
            canvas.drawText(trimBubbleText, rectF.centerX() - (measureText / 2.0f), rectF.centerY() - ((textPaint.ascent() + textPaint.descent()) / 2.0f), textPaint);
            canvas.restore();
        }
    }

    public final void z1() {
        jv1 jv1Var = new jv1(this, (byte) 4);
        if (i9i.b(this.U, this.I3) || gg7.w1(this.U).Y3.contains(Long.valueOf(this.I3))) {
            jv1Var.run();
            return;
        }
        sk.m(this.H3, gg7.w1(this.U).b2(Long.valueOf(this.I3)), new xi1(this, jv1Var, (byte) 25), new jv1(this, (byte) 5));
    }

    public final void z2() {
        float f;
        vw1 vw1Var = this.j2;
        if (vw1Var == null) {
            return;
        }
        float f2 = this.H + this.y + this.X8;
        cx1 cx1Var = this.N0;
        if (cx1Var != null) {
            f = cx1Var.getAlpha() * (-c50.d(56.0f, cx1Var.l(), 0));
        } else {
            f = 0.0f;
        }
        vw1Var.setTranslationX(f2 + f);
    }

    public final AnimatorSet z3() {
        ax1 ax1Var;
        a aVar = this.d1;
        if (aVar == null) {
            return null;
        }
        AnimatorSet animatorSet = new AnimatorSet();
        boolean z = this.g1;
        Property property = View.SCALE_Y;
        Property property2 = View.SCALE_X;
        Property property3 = View.ALPHA;
        if (!z || (ax1Var = this.f1) == null) {
            animatorSet.playTogether(ObjectAnimator.ofFloat(aVar, (Property<a, Float>) property3, 0.0f, 1.0f), ObjectAnimator.ofFloat(aVar, (Property<a, Float>) property2, 0.6f, 1.0f), ObjectAnimator.ofFloat(aVar, (Property<a, Float>) property, 0.6f, 1.0f));
        } else {
            aVar.setAlpha(1.0f);
            aVar.setScaleX(1.0f);
            aVar.setScaleY(1.0f);
            ax1Var.setAlpha(0.0f);
            animatorSet.playTogether(ObjectAnimator.ofFloat(ax1Var, (Property<ax1, Float>) property3, 0.0f, 1.0f), ObjectAnimator.ofFloat(ax1Var, (Property<ax1, Float>) property2, 0.6f, 1.0f), ObjectAnimator.ofFloat(ax1Var, (Property<ax1, Float>) property, 0.6f, 1.0f));
            animatorSet.addListener(new hz0(ax1Var, (byte) 12));
        }
        animatorSet.setStartDelay(60L);
        animatorSet.setDuration(200L);
        animatorSet.setInterpolator(t43.g);
        return animatorSet;
    }

    @Override // zhb
    public xv3 getEditField() {
        return this.I0;
    }

    @Override // zhb
    public wu1 getParentFragment() {
        return this.H3;
    }

    public void e1() {
    }

    public void H0(Menu menu) {
    }

    public void m1(float f) {
    }

    @Override // ka4
    public final void G0(float f, int i) {
    }

    public void o1(int i, int i2) {
    }
}
