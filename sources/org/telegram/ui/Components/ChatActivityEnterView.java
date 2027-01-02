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

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes2.dex */
public class ChatActivityEnterView extends FrameLayout implements fq7, fla, f2b, rcb, s84, xue {
    public static long r9 = 0;
    public static float s9 = 0.0f;
    public static WeakReference t9 = null;
    public static WeakReference u9 = null;
    public static LinearGradient v9 = null;
    public static float w9 = Float.NaN;
    public static float x9;
    public static boolean y9;
    public static final q33 z9 = new q33(0.3d, 0.0d, 0.15d, 1.0d);
    public float A0;
    public boolean A1;
    public final ImageView A2;
    public boolean A3;
    public boolean A4;
    public zm0 A5;
    public od A6;
    public final Paint A7;
    public final Paint A8;
    public boolean B0;
    public float B1;
    public rw1 B2;
    public boolean B3;
    public final g B4;
    public final cri B5;
    public go3 B6;
    private final Path B7;
    public float B8;
    public boolean C0;
    public float C1;
    public jw1 C2;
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
    public nx1 D5;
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
    public sw1 F6;
    public long F7;
    public boolean F8;
    public boolean G0;
    public boolean G1;
    public l G2;
    public final Activity G3;
    public Drawable G4;
    public n39 G5;
    public long G6;
    public boolean G7;
    public long G8;
    public float H;
    public boolean H0;
    public boolean H1;
    public final pw1 H2;
    public final ku1 H3;
    public Drawable H4;
    public n39 H5;
    public long H6;
    public boolean H7;
    public Paint H8;
    public float I;
    public hx1 I0;
    public long I1;
    public final Paint I2;
    public long I3;
    public Drawable I4;
    public ValueAnimator I5;
    public yh5 I6;
    public float I7;
    public Paint I8;
    public float J;
    public final py1 J0;
    public q33 J1;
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
    public xu1 K2;
    public byte K3;
    public final Rect K4;
    public float K5;
    public final int[] K6;
    public float K7;
    public final ArrayList K8;
    public float L;
    public tv1 L0;
    public boolean L1;
    public int L2;
    public n57 L3;
    public final Rect L4;
    public long L5;
    public final int[] L6;
    public float L7;
    public int L8;
    public float M;
    public final w3a M0;
    public boolean M1;
    public tb9 M2;
    public n57 M3;
    public Drawable M4;
    public int M5;
    public final RectF M6;
    public float M7;
    public int M8;
    public boolean N;
    public final qw1 N0;
    public bn0 N1;
    public Editable N2;
    public bu1 N3;
    public final ave N4;
    public float N5;
    public sn3 N6;
    public ValueAnimator N7;
    public boolean N8;
    public x8d O;
    public int O0;
    public zm0 O1;
    public boolean O2;
    public n57 O3;
    public final boolean O4;
    public qta O5;
    public final RectF O6;
    public ValueAnimator O7;
    public boolean O8;
    public yh5 P;
    public h77 P0;
    public zm0 P1;
    public boolean P2;
    public xcd P3;
    public final sw1 P4;
    public float P5;
    public axf P6;
    public ValueAnimator P7;
    public k00 P8;
    public yh5 Q;
    public long Q0;
    public final Paint Q1;
    public boolean Q2;
    public boolean Q3;
    public final ew1 Q4;
    public long Q5;
    public final RectF Q6;
    public ValueAnimator Q7;
    public uv5 Q8;
    public yh5 R;
    public dx1 R0;
    public float R1;
    public n57 R2;
    public iy1 R3;
    public final ew1 R4;
    public Bitmap R5;
    public String R6;
    public ValueAnimator R7;
    public float R8;
    public boolean S;
    public ActionBarPopupWindow$ActionBarPopupWindowLayout S0;
    public ValueAnimator S1;
    public boolean S2;
    public dy1 S3;
    public final ew1 S4;
    public float S5;
    public boolean S6;
    public long S7;
    public long S8;
    public boolean T;
    public final ImageView T0;
    public final int[] T1;
    public cib T2;
    public rsb T3;
    public final ew1 T4;
    public float T5;
    public boolean T6;
    public lnf T7;
    public int T8;
    public int U;
    public final hw1 U0;
    public final int[] U1;
    public yg2 U2;
    public String U3;
    public final ew1 U4;
    public float U5;
    public float U6;
    public n U7;
    public int U8;
    public l5 V;
    public final ImageView V0;
    public cxf V1;
    public nlb V2;
    public n57 V3;
    public boolean V4;
    public float V5;
    public ValueAnimator V6;
    public zm0 V7;
    public xj6 V8;
    public boolean W;
    public jw1 W0;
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
    public ay1 Y0;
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
    public final xu1 Z6;
    public final RectF Z7;
    public final LinearGradient Z8;
    public int a;
    public int a0;
    public boolean a1;
    public long a2;
    public boolean a3;
    public n57 a4;
    public float a5;
    public boolean a6;
    public final sw1 a7;
    public final RectF a8;
    public final Matrix a9;
    public boolean b;
    public kb b0;
    public boolean b1;
    public boolean b2;
    public boolean b3;
    public q7c b4;
    public float b5;
    public boolean b6;
    public ValueAnimator b7;
    public final Paint b8;
    public final un b9;
    public c8 c;
    public tv1 c0;
    public ry1 c1;
    public SlideTextView c2;
    public boolean c3;
    public boolean c4;
    public float c5;
    public final Paint c6;
    public boolean c7;
    public final int[] c8;
    public final un c9;
    public LinearLayout d;
    public qi1 d0;
    public final a d1;
    public ny1 d2;
    public boolean d3;
    public boolean d4;
    public float d5;
    public boolean d6;
    public n39 d7;
    public final int[] d8;
    public rbg d9;
    public CharSequence e;
    public boolean e0;
    public boolean e1;
    public final gla e2;
    public n57 e3;
    public boolean e4;
    public float e5;
    public final xu1 e6;
    public final float[] e7;
    public Drawable e8;
    public jz1 e9;
    public String f;
    public NumberTextView f0;
    public final ow1 f1;
    public ViewGroup f2;
    public xqc f3;
    public boolean f4;
    public float f5;
    public float f6;
    public final float[] f7;
    public ValueAnimator f8;
    public final t84 f9;
    public int g0;
    public boolean g1;
    public int g2;
    public int g3;
    public int g4;
    public float g5;
    public float g6;
    public final int[] g7;
    public Bitmap g8;
    public final wn0 g9;
    public float h;
    public int h0;
    public c6 h1;
    public final rve h2;
    public boolean h3;
    public boolean h4;
    public float h5;
    public float h6;
    public boolean h7;
    public float h8;
    public final wn0 h9;
    public i33 i0;
    public fw1 i1;
    public ViewPropertyAnimator i2;
    public PowerManager.WakeLock i3;
    public boolean i4;
    public float i5;
    public float i6;
    public tv1 i7;
    public ValueAnimator i8;
    public final wn0 i9;
    public Runnable j0;
    public tw1 j1;
    public final jw1 j2;
    public AnimatorSet j3;
    public final sw1 j4;
    public boolean j5;
    public float j6;
    public wc j7;
    public final Paint j8;
    public float j9;
    public boolean k0;
    public p39 k1;
    public final sd k2;
    public AnimatorSet k3;
    public final yg0 k4;
    public long k5;
    public boolean k6;
    public boolean k7;
    public final RectF k8;
    public float k9;
    public boolean l0;
    public w69 l1;
    public final ImageView l2;
    public AnimatorSet l3;
    public final ex1 l4;
    public boolean l5;
    public boolean l6;
    public final xu1 l7;
    public final RectF l8;
    public float l9;
    public String m0;
    public on3 m1;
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
    public pu1 o0;
    public boolean o1;
    public ImageView o2;
    public boolean o3;
    public final Paint o4;
    public long o5;
    public final Paint o6;
    public final gc o7;
    public ArrayList o8;
    public boolean o9;
    public pq0 p0;
    public boolean p1;
    public jw1 p2;
    public int p3;
    public boolean p4;
    public boolean p5;
    public float p6;
    public boolean p7;
    public boolean p8;
    public int p9;
    public gx1 q0;
    public boolean q1;
    public final fw1 q2;
    public int q3;
    public boolean q4;
    public ValueAnimator q5;
    public boolean q6;
    public boolean q7;
    public final Paint q8;
    public int q9;
    public float r;
    public oq0 r0;
    public boolean r1;
    public final fw1 r2;
    public boolean r3;
    public boolean r4;
    public final TextPaint r5;
    public final xu1 r6;
    public final jm2[] r7;
    public final Rect r8;
    public float s;
    public boolean s0;
    public Drawable s1;
    public final fw1 s2;
    public int s3;
    public boolean s4;
    public final Paint s5;
    public c8 s6;
    public long s7;
    public final RectF s8;
    public f7a t0;
    public final tv1 t1;
    public final ImageView t2;
    public final boolean t3;
    public AnimatorSet t4;
    public final Paint t5;
    public ArrayList t6;
    public byte t7;
    public n39 t8;
    public yw1 u0;
    public twf u1;
    public sj9 u2;
    public long u3;
    public float u4;
    private final Path u5;
    public boolean u6;
    public byte u7;
    public long u8;
    public xu1 v0;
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
    public prc w2;
    public float w3;
    public boolean w4;
    public final RectF w5;
    public boolean w6;
    public boolean w7;
    public Bitmap w8;
    public Runnable x;
    public int x0;
    public float x1;
    public qw1 x2;
    public boolean x3;
    public AnimatedArrowDrawable x4;
    public final int[] x5;
    public boolean x6;
    public final TextPaint x7;
    public long x8;
    public float y;
    public xu1 y0;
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
    public xx1 z2;
    public boolean z3;
    public boolean z4;
    public zm0 z5;
    public iy4 z6;
    public final Paint z7;
    public final RectF z8;

    /* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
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
        public final yl0 h;
        public final float[] h0;
        public final float[] i0;
        public final int[] j0;
        public float k0;
        public float l0;
        public long m0;
        public final yl0 n;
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
            yl0 yl0Var = new yl0(11, 360928);
            this.h = yl0Var;
            yl0 yl0Var2 = new yl0(12, 360928);
            this.n = yl0Var2;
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
            eqf.l(this, mVar);
            yl0Var.a = pm.M(47.0f);
            yl0Var.b = pm.M(55.0f);
            yl0Var.b();
            yl0Var2.a = pm.M(47.0f);
            yl0Var2.b = pm.M(55.0f);
            yl0Var2.b();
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
            return i < 0.5f ? dja.B(i, 4.0f, i, i) : 1.0f - (((float) Math.pow((i * (-2.0f)) + 2.0f, 3.0d)) / 2.0f);
        }

        public static float g(float f) {
            float i = 1.0f - Utilities.i(f, 1.0f, 0.0f);
            return op1.f(i, i, i, 1.0f);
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
            ave aveVar = chatActivityEnterView.N4;
            if (chatActivityEnterView.G4 != null) {
                return;
            }
            Drawable mutate = getResources().getDrawable(R.drawable.input_mic_pressed).mutate();
            chatActivityEnterView.G4 = mutate;
            int i = eve.Nf;
            PorterDuff.Mode mode = PorterDuff.Mode.MULTIPLY;
            fwe.x(this, mutate, i, aveVar, mode);
            Drawable mutate2 = getResources().getDrawable(R.drawable.input_video_pressed).mutate();
            chatActivityEnterView.H4 = mutate2;
            fwe.x(this, mutate2, i, aveVar, mode);
            Drawable mutate3 = getResources().getDrawable(R.drawable.send_plane_24).mutate();
            chatActivityEnterView.I4 = mutate3;
            fwe.x(this, mutate3, i, aveVar, mode);
            Drawable mutate4 = getResources().getDrawable(R.drawable.input_mic).mutate();
            chatActivityEnterView.E4 = mutate4;
            int i2 = eve.Fl;
            fwe.x(this, mutate4, i2, aveVar, mode);
            Drawable mutate5 = getResources().getDrawable(R.drawable.input_video).mutate();
            chatActivityEnterView.F4 = mutate5;
            fwe.x(this, mutate5, i2, aveVar, mode);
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
                        drawable.setAlpha(jq7.d4);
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
            float A = dja.A(k2, 0.09f, 1.0f, pm.V1(Math.min(min, f20 * 1.1f) * 0.8f, min, g(f21)));
            float M = pm.M(16.0f);
            if (f13 < 0.5f) {
                f6 = A;
                cos = pm.V1(V1 - (f20 * 0.35f), x2 - M, g(f21));
            } else {
                f6 = A;
                cos = x2 - (M * ((float) (Math.cos(((max * 3.141592653589793d) * 2.0d) * 2.6d) * Math.exp((-max) * 13.0f))));
            }
            float V13 = pm.V1((V1 - (f20 * 0.35f)) - f6, x, f((f13 - 0.16f) / 0.6f)) - (pm.M(5.0f) * k2);
            float V14 = pm.V1(V12, f16, g);
            float min2 = Math.min(V13, cos - f6);
            float f22 = f6 / 2.0f;
            RectF rectF = this.e0;
            rectF.set(min2, V14 - f22, cos, V14 + f22);
            int f23 = im2.f(f((f13 - 0.6f) / 0.4f), chatActivityEnterView.M0(eve.Of), chatActivityEnterView.M0(eve.Je));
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
                w69 w69Var = chatActivityEnterView.l1;
                float g2 = (g(f19 / 0.5f) * 0.65f) + 0.35f;
                w69Var.T.set(rectF2);
                w69Var.U = g2;
                w69Var.invalidate();
            } else {
                this.c0.addRoundRect(rectF, f22, f22, direction);
                w69 w69Var2 = chatActivityEnterView.l1;
                w69Var2.T.set(rectF);
                w69Var2.U = -1.0f;
                w69Var2.invalidate();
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
                w69 w69Var3 = chatActivityEnterView.l1;
                w69Var3.T.set(rectF2);
                w69Var3.U = f11;
                w69Var3.invalidate();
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
            int i = eve.Of;
            paint.setColor(chatActivityEnterView.M0(i));
            this.h.d.setColor(im2.p(chatActivityEnterView.M0(i), 38));
            this.n.d.setColor(im2.p(chatActivityEnterView.M0(i), 76));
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
            r92 I0;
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
            w69 w69Var;
            w69 w69Var2;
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
                        qta qtaVar = chatActivityEnterView.O5;
                        if (qtaVar != null && qtaVar.b(canvas, 1.0f)) {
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
                            lnf lnfVar = chatActivityEnterView.T7;
                            if (lnfVar == null) {
                                lnfVar = new lnf();
                                chatActivityEnterView.T7 = lnfVar;
                            }
                            lnfVar.a(V12, V13, pm.V1(1.0f, 0.3f, f33), Utilities.i(1.0f - f33, 1.0f, 0.0f), chatActivityEnterView.M0(eve.Je), canvas);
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
                        float interpolation = chatActivityEnterView.l5 ? q33.g.getInterpolation(1.0f - chatActivityEnterView.a5) * 0.7f : (chatActivityEnterView.a5 * 0.3f) + 0.7f;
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
                                    C = sr2.C(f48, 0.38f, 0.25f, 0.0f);
                                }
                                this.e = Math.max(f27, ((chatActivityEnterView.g5 - 0.38f) - f28) / 0.37f);
                                q33 q33Var = q33.j;
                                float interpolation2 = q33Var.getInterpolation(f49);
                                float interpolation3 = q33Var.getInterpolation(C);
                                this.e = q33Var.getInterpolation(this.e);
                                float M4 = pm.M(8.0f);
                                f4 = vd4.A(1.0f, interpolation3, ((pm.M(16.0f) * interpolation2) + f46) - M4, M4);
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
                                        float M5 = pm.M(19.0f);
                                        if (chatActivityEnterView.L0(fArr2)) {
                                            M5 = fArr2[i];
                                        }
                                        f11 = f6;
                                        f4 = pm.V1(f4, M5, chatActivityEnterView.U6);
                                        if (this.e > 0.0f) {
                                            f12 = f8;
                                            paint4.setColor(im2.f(this.e, chatActivityEnterView.M0(eve.Of), chatActivityEnterView.M0(eve.Vf)));
                                        } else {
                                            f12 = f8;
                                            paint4.setColor(chatActivityEnterView.M0(eve.Of));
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
                                            int z7 = op1.z(i5, measuredWidth2, drawable);
                                            fArr = fArr2;
                                            int y = op1.y(i5, M3, drawable);
                                            f14 = f3;
                                            int w = op1.w(i5, measuredWidth2, drawable);
                                            paint = paint4;
                                            int j = op1.j(i5, M3, drawable);
                                            rect = rect3;
                                            rect.set(z7, y, w, j);
                                            if (drawable8 != null) {
                                                drawable8.setBounds(op1.z(2, measuredWidth2, drawable8), op1.y(2, M3, drawable8), op1.w(2, measuredWidth2, drawable8), op1.j(2, M3, drawable8));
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
                                        yl0 yl0Var = this.n;
                                        yl0 yl0Var2 = this.h;
                                        if (e) {
                                            yl0Var2.a = pm.M(47.0f);
                                            f17 = 0.01f;
                                            yl0Var2.b = (pm.M(15.0f) * 0.6f) + pm.M(47.0f);
                                            yl0Var.a = pm.M(50.0f);
                                            yl0Var.b = (pm.M(f15) * 0.6f) + pm.M(50.0f);
                                            yl0Var.f(currentTimeMillis);
                                            yl0Var.e(yl0Var.t, 1.01f);
                                            yl0Var2.f(currentTimeMillis);
                                            yl0Var2.e(yl0Var2.t, 1.02f);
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
                                                f19 = 1.0f - q33.g.getInterpolation(Math.min(1.0f, f57));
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
                                                z2 = Build.VERSION.SDK_INT < 33 && (lVar = chatActivityEnterView.G2) != null && lVar.T0 && eve.I.o() && pm.B(chatActivityEnterView.M0(eve.X5)) < 0.5f && (chatActivityEnterView.x3 || chatActivityEnterView.d5 != 0.0f || chatActivityEnterView.g5 != 0.0f || chatActivityEnterView.l5);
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
                                                        axf axfVar = chatActivityEnterView.P6;
                                                        if (axfVar == null) {
                                                            axfVar = new axf();
                                                            chatActivityEnterView.P6 = axfVar;
                                                        }
                                                        if (I0.h == null) {
                                                            I0.h = new j11((Object) chatActivityEnterView, (Object) I0, (byte) 20);
                                                        }
                                                        axfVar.e = uptimeMillis;
                                                        axfVar.c = 0.0f;
                                                        axfVar.d = uptimeMillis;
                                                        for (int i6 = 0; i6 < 160; i6++) {
                                                            axfVar.o[i6] = false;
                                                        }
                                                        axfVar.u = 0L;
                                                        axfVar.p = 0.0f;
                                                    }
                                                    float min = Math.min(50.0f, Math.max(0.0f, uptimeMillis - this.m0));
                                                    on3 on3Var = chatActivityEnterView.m1;
                                                    if (on3Var == null || !on3Var.q() || chatActivityEnterView.H1) {
                                                        drawable3 = drawable;
                                                    } else {
                                                        drawable3 = drawable;
                                                        this.o0 = op1.v(min, f16, this.o0, 0.0f);
                                                    }
                                                    float c = c(f22) * q33.g.getInterpolation(c((uptimeMillis - this.n0) / 200.0f)) * this.o0;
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
                                                    A = vd4.A(!z4 ? 1.0f : 0.0f, f62, 0.18f, f62);
                                                    this.a0 = A;
                                                    if (Math.abs((!z4 ? 1.0f : 0.0f) - A) > f17) {
                                                        invalidate();
                                                    }
                                                    if (!q3 && !this.Q) {
                                                        float interpolation4 = q33.g.getInterpolation(this.L);
                                                        this.T = true;
                                                        this.U = i2 + chatActivityEnterView.n5;
                                                        this.V = f37;
                                                        this.W = f20 * chatActivityEnterView.Y4 * f21 * f24 * interpolation4;
                                                        if (this.L < 1.0f || this.l0 > 0.0f) {
                                                            invalidate();
                                                        }
                                                    } else if (!this.Q && this.a0 < 0.99f) {
                                                        float interpolation5 = (1.0f - this.a0) * q33.g.getInterpolation(this.L);
                                                        int save = canvas.save();
                                                        float z8 = dja.z(yl0Var.t, 1.4f, 0.878f, chatActivityEnterView.Y4 * f20 * f21 * f24 * interpolation5);
                                                        canvas.scale(z8, z8, i2 + chatActivityEnterView.n5, f37);
                                                        yl0Var.a(i2 + chatActivityEnterView.n5, f37, canvas, yl0Var.d);
                                                        canvas.restoreToCount(save);
                                                        float z9 = dja.z(yl0Var2.t, 1.4f, 0.926f, chatActivityEnterView.Y4 * f20 * f21 * f24 * interpolation5);
                                                        int save2 = canvas.save();
                                                        canvas.scale(z9, z9, i2 + chatActivityEnterView.n5, f37);
                                                        yl0Var2.a(i2 + chatActivityEnterView.n5, f37, canvas, yl0Var2.d);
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
                                                        boolean z10 = (f64 == 0.0f || !chatActivityEnterView.M1 || chatActivityEnterView.g1 || (w69Var2 = chatActivityEnterView.l1) == null || w69Var2.V) ? false : true;
                                                        if (z10) {
                                                            drawable6 = drawable3;
                                                            e(canvas, i2 + chatActivityEnterView.n5, f37, f13, drawable6, drawable10);
                                                            f37 = f37;
                                                            drawable10 = drawable10;
                                                            rect2 = rect;
                                                            z3 = z10;
                                                            f25 = f21;
                                                        } else {
                                                            float f65 = f10;
                                                            drawable6 = drawable3;
                                                            if (f64 == 0.0f) {
                                                                drawable10 = drawable10;
                                                                rect2 = rect;
                                                                z3 = z10;
                                                                f25 = f21;
                                                                i2 = i2;
                                                                f10 = f65;
                                                                f26 = 1.0f;
                                                                canvas.drawCircle(i2 + chatActivityEnterView.n5, f37, f63, paint2);
                                                            } else if (chatActivityEnterView.g1 || this.e <= 0.0f || (w69Var = chatActivityEnterView.l1) == null || (chatActivityEnterView.M1 && w69Var.V)) {
                                                                drawable10 = drawable10;
                                                                rect2 = rect;
                                                                z3 = z10;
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
                                                                z3 = z10;
                                                                i2 = i2;
                                                                f10 = f65;
                                                                int i7 = 0;
                                                                f25 = f21;
                                                                int i8 = 0;
                                                                for (View view = (View) w69Var.getParent(); view != getParent(); view = (View) view.getParent()) {
                                                                    i7 = (int) (view.getY() + i7);
                                                                    i8 = (int) (view.getX() + i8);
                                                                }
                                                                float f71 = i7;
                                                                float y2 = (w69Var.getY() + f71) - getY();
                                                                float y3 = ((w69Var.getY() + w69Var.getMeasuredHeight()) + f71) - getY();
                                                                float f72 = i8;
                                                                float x = (((w69Var.getX() + w69Var.getMeasuredWidth()) + f72) - getX()) - chatActivityEnterView.M;
                                                                float x2 = ((w69Var.getX() + f72) - getX()) + chatActivityEnterView.M;
                                                                rect2 = rect;
                                                                if (!chatActivityEnterView.g1) {
                                                                    w69Var.getMeasuredHeight();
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
                                                                    w69 w69Var3 = chatActivityEnterView.l1;
                                                                    float f73 = this.e;
                                                                    w69Var3.T.set(rectF3);
                                                                    w69Var3.U = f73;
                                                                    w69Var3.invalidate();
                                                                } else {
                                                                    chatActivityEnterView.l1.a(canvas, rectF3, this.e);
                                                                }
                                                            }
                                                            if (z3) {
                                                                int save3 = canvas.save();
                                                                float f74 = f26 - f11;
                                                                canvas.translate(chatActivityEnterView.n5, 0.0f);
                                                                this.k0 = c((f63 - pm.M(19.0f)) / Math.max(f26, f2 - pm.M(19.0f)));
                                                                int g = (int) vd4.g(f26, f14, f74, 255.0f);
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
                                        if (a3i.e(360928)) {
                                            if (this.M) {
                                            }
                                            float f622 = this.a0;
                                            z4 = chatActivityEnterView.w1;
                                            A = vd4.A(!z4 ? 1.0f : 0.0f, f622, 0.18f, f622);
                                            this.a0 = A;
                                            if (Math.abs((!z4 ? 1.0f : 0.0f) - A) > f17) {
                                            }
                                            if (!q3) {
                                            }
                                            if (!this.Q) {
                                                float interpolation52 = (1.0f - this.a0) * q33.g.getInterpolation(this.L);
                                                int save5 = canvas.save();
                                                float z82 = dja.z(yl0Var.t, 1.4f, 0.878f, chatActivityEnterView.Y4 * f20 * f21 * f24 * interpolation52);
                                                canvas.scale(z82, z82, i2 + chatActivityEnterView.n5, f37);
                                                yl0Var.a(i2 + chatActivityEnterView.n5, f37, canvas, yl0Var.d);
                                                canvas.restoreToCount(save5);
                                                float z92 = dja.z(yl0Var2.t, 1.4f, 0.926f, chatActivityEnterView.Y4 * f20 * f21 * f24 * interpolation52);
                                                int save22 = canvas.save();
                                                canvas.scale(z92, z92, i2 + chatActivityEnterView.n5, f37);
                                                yl0Var2.a(i2 + chatActivityEnterView.n5, f37, canvas, yl0Var2.d);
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
                                yl0 yl0Var3 = this.n;
                                yl0 yl0Var22 = this.h;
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
                            e = a3i.e(360928);
                            yl0 yl0Var32 = this.n;
                            yl0 yl0Var222 = this.h;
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
                                f84 = sr2.C(f84, 0.6f, 0.4f, 0.0f);
                            }
                            q33 q33Var2 = q33.j;
                            float interpolation6 = q33Var2.getInterpolation(f85);
                            float interpolation7 = q33Var2.getInterpolation(f84);
                            if (!chatActivityEnterView.m0()) {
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
                                    e = a3i.e(360928);
                                    yl0 yl0Var322 = this.n;
                                    yl0 yl0Var2222 = this.h;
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
                        e = a3i.e(360928);
                        yl0 yl0Var3222 = this.n;
                        yl0 yl0Var22222 = this.h;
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
                boolean z11 = this.T;
                float f87 = this.U;
                float f88 = this.V;
                float f89 = this.W;
                if (z11 || nVar.d) {
                    nVar.d = z11;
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

    /* JADX INFO: Access modifiers changed from: private */
    /* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
    public class SlideTextView extends View {
        public StaticLayout H;
        public StaticLayout I;
        public boolean J;
        public boolean K;
        public final Rect L;
        public km9 M;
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
            s98.n(textPaint2, pm.M(15.0f));
            int i = eve.Fl;
            float f = ChatActivityEnterView.s9;
            paint.setColor(ChatActivityEnterView.this.M0(i));
            paint.setStyle(Paint.Style.STROKE);
            paint.setStrokeWidth(pm.O(z ? 1.0f : 1.6f));
            paint.setStrokeCap(Paint.Cap.ROUND);
            paint.setStrokeJoin(Paint.Join.ROUND);
            String M0 = md6.M0(2131744805, null);
            this.d = M0;
            String M02 = md6.M0(2131752532, "Cancel");
            this.e = M02;
            this.x = M0.toLowerCase().indexOf(M02.toLowerCase());
            b();
        }

        public final void a() {
            this.r = 1.0f;
        }

        public final void b() {
            int i = eve.Yf;
            float f = ChatActivityEnterView.s9;
            ChatActivityEnterView chatActivityEnterView = ChatActivityEnterView.this;
            int M0 = chatActivityEnterView.M0(i);
            TextPaint textPaint = this.a;
            textPaint.setColor(M0);
            int i2 = eve.Xf;
            int M02 = chatActivityEnterView.M0(i2);
            this.b.setColor(M02);
            textPaint.getAlpha();
            this.s = r4.getAlpha();
            km9 g0 = eve.g0(pm.M(60.0f), 0, im2.p(chatActivityEnterView.M0(i2), 26));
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
            km9 km9Var = this.M;
            if (km9Var != null) {
                km9Var.jumpToCurrentState();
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
                int M0 = (pm.B(chatActivityEnterView.M0(eve.X5)) >= 0.5f || (lVar = chatActivityEnterView.G2) == null) ? chatActivityEnterView.M0(eve.Yf) : lVar.s.getColor();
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
                        textPaint.setAlpha((int) (textPaint.getAlpha() * op1.v(f15, pm.M(140.0f), 1.0f, 0.0f)));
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
                        ry1 ry1Var = chatActivityEnterView.c1;
                        canvas2.clipRect((ry1Var == null ? 0.0f : ry1Var.getLeftProperty()) + pm.M(f8), 0.0f, getMeasuredWidth(), getMeasuredHeight());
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
                    chatActivityEnterView.R3.r1(5, 0, chatActivityEnterView.S ? Integer.MAX_VALUE : 0, chatActivityEnterView.G8, 0L, true);
                    qw1 qw1Var = chatActivityEnterView.N0;
                    chatActivityEnterView.G8 = 0L;
                    qw1Var.setEffect(0L);
                } else {
                    chatActivityEnterView.R3.r0(0);
                    MediaController.x().A0(0, 0, false, chatActivityEnterView.S);
                }
                chatActivityEnterView.T3 = null;
                chatActivityEnterView.V3 = null;
                chatActivityEnterView.W3 = null;
                chatActivityEnterView.a2 = 0L;
                chatActivityEnterView.x3 = false;
                ut6 e0 = ut6.e0(chatActivityEnterView.U);
                long j2 = chatActivityEnterView.I3;
                ku1 ku1Var = chatActivityEnterView.H3;
                if (ku1Var != null && ku1Var.B4) {
                    j = ku1Var.b();
                }
                e0.F1(j2, j, null);
                chatActivityEnterView.L2(2, true);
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

    public ChatActivityEnterView(Activity activity, gla glaVar, ku1 ku1Var, boolean z, ave aveVar) {
        super(activity);
        byte b;
        String str;
        int i;
        iy1 iy1Var;
        this.h = 1.0f;
        this.n = 1.0f;
        this.r = 1.0f;
        this.s = 1.0f;
        this.I = 1.0f;
        this.J = 1.0f;
        this.M = 0.0f;
        byte b2 = 1;
        this.N = true;
        int i2 = yhf.w0;
        this.U = i2;
        this.V = l5.a(i2);
        this.a0 = 1;
        this.g0 = -1;
        this.p9 = 1;
        this.B0 = true;
        this.C0 = true;
        this.D0 = true;
        this.F0 = new HashMap();
        byte b3 = 0;
        this.G0 = false;
        this.H0 = false;
        this.t1 = new tv1(this, b2);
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
        this.j4 = new sw1(this, b3);
        this.k4 = new yg0(this);
        this.l4 = new ex1(Integer.class, "translationY", b3);
        this.m4 = new b(Float.class, "scale");
        this.n4 = new d(Float.class, "controlsScale");
        this.o4 = new Paint(1);
        this.B4 = new g(this);
        this.C4 = new ep((int[]) null);
        this.D4 = new Paint(1);
        this.J4 = new RectF();
        this.K4 = new Rect();
        this.L4 = new Rect();
        this.P4 = new sw1(this, (byte) 3);
        this.Q4 = new ew1(this, (byte) 4);
        this.R4 = new ew1(this, (byte) 0);
        this.S4 = new ew1(this, (byte) 1);
        this.T4 = new ew1(this, (byte) 2);
        this.U4 = new ew1(this, (byte) 3);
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
        this.B5 = new cri((byte) 15);
        this.c6 = new Paint(2);
        this.e6 = new xu1(this, (byte) 7);
        this.h6 = 1.0f;
        this.i6 = 1.0f;
        this.j6 = 1.0f;
        this.l6 = true;
        this.o6 = new Paint();
        this.p6 = 1.0f;
        this.r6 = new xu1(this, (byte) 12);
        this.u6 = true;
        this.C6 = -1;
        this.K6 = new int[2];
        this.L6 = new int[2];
        this.M6 = new RectF();
        this.O6 = new RectF();
        this.Q6 = new RectF();
        this.Z6 = new xu1(this, (byte) 16);
        this.a7 = new sw1(this, (byte) 2);
        this.e7 = new float[2];
        this.f7 = new float[2];
        this.g7 = new int[2];
        this.l7 = new xu1(this, (byte) 23);
        q33 q33Var = q33.h;
        this.m7 = new un(this, 0L, 280L, q33Var);
        this.n7 = new un(this, 0L, 280L, q33Var);
        this.o7 = new gc(this, (byte) 4);
        this.r7 = new jm2[1];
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
        this.b9 = new un(this, 0L, 280L, q33Var);
        this.c9 = new un(this, 0L, 280L, q33Var);
        paint.setXfermode(new PorterDuffXfermode(PorterDuff.Mode.DST_OUT));
        paint.setShader(linearGradient);
        q33 q33Var2 = oa2.V;
        this.f9 = new t84(0, this, q33Var2, 250L);
        this.g9 = new wn0(1, this, q33Var2, 250L, false);
        this.h9 = new wn0(2, this, q33Var, 320L, false);
        this.i9 = new wn0(3, this, q33Var, 320L, false);
        this.m9 = new int[2];
        this.n9 = new int[2];
        this.N4 = aveVar;
        this.O4 = z;
        this.a3 = z && !pm.E && (ku1Var == null || !ku1Var.isInBubbleMode());
        Paint paint2 = new Paint(1);
        this.I2 = paint2;
        paint2.setColor(M0(eve.Mf));
        setFocusable(true);
        setFocusableInTouchMode(true);
        setWillNotDraw(false);
        setClipChildren(false);
        jq7.f(this.U).b(this, jq7.n2);
        jq7.f(this.U).b(this, jq7.q2);
        jq7.f(this.U).b(this, jq7.r2);
        jq7.f(this.U).b(this, jq7.o2);
        jq7.f(this.U).b(this, jq7.d6);
        jq7.f(this.U).b(this, jq7.g4);
        jq7.f(this.U).b(this, jq7.p2);
        jq7.f(this.U).b(this, jq7.m2);
        jq7.f(this.U).b(this, jq7.s);
        jq7.f(this.U).b(this, jq7.t2);
        jq7.f(this.U).b(this, jq7.v2);
        jq7.f(this.U).b(this, jq7.g2);
        jq7.f(this.U).b(this, jq7.B0);
        jq7.f(this.U).b(this, jq7.K);
        jq7.f(this.U).b(this, jq7.p1);
        jq7.f(this.U).b(this, jq7.u2);
        jq7.f(this.U).b(this, jq7.U2);
        jq7.f(this.U).b(this, jq7.b3);
        jq7.f(this.U).b(this, jq7.o5);
        jq7.f(this.U).b(this, jq7.W3);
        jq7.e().b(this, jq7.r4);
        this.G3 = activity;
        this.H3 = ku1Var;
        if (ku1Var != null) {
            this.y3 = ku1Var.getClassGuid();
        }
        this.e2 = glaVar;
        this.f2 = glaVar;
        glaVar.setDelegate(this);
        this.t3 = rd7.g1().getBoolean("send_by_enter", false);
        fw1 fw1Var = new fw1(this, activity, (byte) 0);
        this.r2 = fw1Var;
        fw1Var.setClipChildren(false);
        fw1Var.setClipToPadding(false);
        fw1Var.setPadding(0, pm.M(1.0f), 0, 0);
        addView(fw1Var, f2i.d(-1, -2.0f, 83, 0.0f, 1.0f, 0.0f, 0.0f));
        fw1 fw1Var2 = new fw1(this, activity, b2);
        this.q2 = fw1Var2;
        fw1Var2.setClipChildren(false);
        fw1Var.addView(fw1Var2, f2i.d(-1, -2.0f, 80, 0.0f, 0.0f, 44.0f, 0.0f));
        hw1 hw1Var = new hw1(this, activity);
        this.U0 = hw1Var;
        hw1Var.setContentDescription(md6.M0(2131754880, null));
        hw1Var.setFocusable(true);
        int M = pm.M(7.5f);
        hw1Var.setPadding(M, M, M, M);
        int i3 = eve.Fl;
        PorterDuff.Mode mode = PorterDuff.Mode.SRC_IN;
        fwe.s(hw1Var, i3, aveVar, mode);
        int i4 = eve.c6;
        int M0 = M0(i4);
        float M2 = pm.M(19.0f);
        int M3 = pm.M(1.0f);
        int M4 = pm.M(3.0f);
        hw1Var.setBackground(eve.U(M2, M0, M3, M4, M3, M4));
        hw1Var.setOnClickListener(new fv1(this, (byte) 3));
        fw1Var2.addView(hw1Var, f2i.d(44, 44.0f, 83, 2.0f, 0.0f, 0.0f, 0.0f));
        V1(false, false);
        ImageView imageView = new ImageView(activity);
        this.V0 = imageView;
        ImageView.ScaleType scaleType = ImageView.ScaleType.CENTER;
        imageView.setScaleType(scaleType);
        imageView.setImageResource(R.drawable.menu_delete_old);
        fwe.s(imageView, i3, aveVar, mode);
        int M02 = M0(i4);
        float M5 = pm.M(19.0f);
        int M6 = pm.M(1.0f);
        int M7 = pm.M(3.0f);
        imageView.setBackground(eve.U(M5, M02, M6, M7, M6, M7));
        imageView.setVisibility(8);
        imageView.setContentDescription(md6.M0(2131753991, null));
        imageView.setOnClickListener(new mc1((Object) this, (Object) aveVar, (byte) 9));
        fw1Var2.addView(imageView, f2i.d(44, 44.0f, 83, 2.0f, 0.0f, 0.0f, 0.0f));
        if (z) {
            int i5 = ku1Var != null ? ku1Var.k4 : -1;
            rve rveVar = new rve((byte) 3, activity, this);
            this.h2 = rveVar;
            rveVar.setOrientation(0);
            rveVar.setEnabled(false);
            rveVar.setClipChildren(false);
            fw1Var2.addView(rveVar, f2i.d(-2, 44.0f, 85, 0.0f, 0.0f, 44.0f, 0.0f));
            if (i5 != 9) {
                ImageView imageView2 = new ImageView(activity);
                this.A2 = imageView2;
                i33 i33Var = new i33(activity, R.drawable.input_notify_on);
                this.i0 = i33Var;
                imageView2.setImageDrawable(i33Var);
                this.i0.a(this.Y2, false);
                if (this.Y2) {
                    str = "AccDescrChanSilentOn";
                    i = 2131754902;
                } else {
                    str = "AccDescrChanSilentOff";
                    i = 2131754903;
                }
                imageView2.setContentDescription(md6.M0(i, str));
                fwe.s(imageView2, i3, aveVar, PorterDuff.Mode.MULTIPLY);
                imageView2.setScaleType(scaleType);
                km9 d0 = eve.d0(M0(i4), 1, -1);
                bwe M8 = fwe.M(i4);
                imageView2.setBackground(d0);
                fwe.j(imageView2, d0, null, M8, aveVar);
                imageView2.setVisibility((!this.Z2 || ((iy1Var = this.R3) != null && iy1Var.j0())) ? 8 : 0);
                rveVar.addView(imageView2, f2i.o(44, 44));
                b = 0;
                imageView2.setOnClickListener(new iw1(this, ku1Var, activity, b));
            } else {
                b = 0;
            }
            jw1 jw1Var = new jw1(this, activity, b);
            this.j2 = jw1Var;
            jw1Var.setScaleType(scaleType);
            fwe.s(jw1Var, i3, aveVar, PorterDuff.Mode.MULTIPLY);
            jw1Var.setImageResource(R.drawable.msg_input_attach2);
            km9 d02 = eve.d0(M0(i4), 1, -1);
            bwe M9 = fwe.M(i4);
            jw1Var.setBackground(d02);
            fwe.j(jw1Var, d02, null, M9, aveVar);
            fw1Var2.addView(jw1Var, f2i.e(44, 44, 85));
            jw1Var.setOnClickListener(new fv1(this, (byte) 4));
            jw1Var.setContentDescription(md6.M0(2131754917, null));
            H2(1);
        }
        ImageView imageView3 = new ImageView(activity);
        this.l2 = imageView3;
        sd sdVar = new sd(activity);
        this.k2 = sdVar;
        imageView3.setImageDrawable(sdVar);
        imageView3.setScaleType(scaleType);
        PorterDuff.Mode mode2 = PorterDuff.Mode.MULTIPLY;
        fwe.s(imageView3, i3, aveVar, mode2);
        km9 d03 = eve.d0(M0(i4), 1, pm.M(16.0f));
        bwe M10 = fwe.M(i4);
        imageView3.setBackground(d03);
        fwe.j(imageView3, d03, null, M10, aveVar);
        fw1Var.addView(imageView3, f2i.d(44, 44.0f, 51, 0.0f, 1.0f, 0.0f, 0.0f));
        imageView3.setContentDescription(md6.M0(2131755003, null));
        bai.a(imageView3);
        imageView3.setOnClickListener(new fv1(this, (byte) 8));
        imageView3.setVisibility(8);
        imageView3.setAlpha(0.0f);
        imageView3.setScaleX(0.6f);
        imageView3.setScaleY(0.6f);
        ImageView imageView4 = new ImageView(activity);
        this.m2 = imageView4;
        imageView4.setImageResource(R.drawable.iv_fullscreen);
        imageView4.setScaleType(scaleType);
        fwe.s(imageView4, i3, aveVar, mode2);
        km9 d04 = eve.d0(M0(i4), 1, pm.M(16.0f));
        bwe M11 = fwe.M(i4);
        imageView4.setBackground(d04);
        fwe.j(imageView4, d04, null, M11, aveVar);
        fw1Var.addView(imageView4, f2i.d(44, 44.0f, 53, 0.0f, 1.0f, 0.0f, 0.0f));
        imageView4.setContentDescription(md6.M0(2131753986, null));
        bai.a(imageView4);
        imageView4.setOnClickListener(new fv1(this, (byte) 10));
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
        fwe.s(imageView5, eve.Ql, aveVar, mode);
        fw1Var.addView(imageView5, f2i.e(44, 44, 85));
        fw1 fw1Var3 = new fw1(this, activity, (byte) 2);
        this.s2 = fw1Var3;
        fw1Var3.setClipChildren(false);
        fw1Var3.setClipToPadding(false);
        fw1Var.addView(fw1Var3, f2i.e(100, 44, 85));
        a aVar = new a(this, activity, aveVar);
        this.d1 = aVar;
        aVar.setSoundEffectsEnabled(false);
        fw1Var3.addView(aVar, f2i.e(44, 44, 85));
        aVar.setFocusable(true);
        aVar.setImportantForAccessibility(1);
        Drawable mutate = getResources().getDrawable(R.drawable.input_mic).mutate();
        this.E4 = mutate;
        fwe.x(this, mutate, i3, aveVar, mode2);
        Drawable mutate2 = getResources().getDrawable(R.drawable.input_video).mutate();
        this.F4 = mutate2;
        fwe.x(this, mutate2, i3, aveVar, mode2);
        ow1 ow1Var = new ow1(this, activity);
        this.f1 = ow1Var;
        ow1Var.setImportantForAccessibility(2);
        int M12 = pm.M(10.0f);
        ow1Var.setPadding(M12, M12, M12, M12);
        aVar.addView(ow1Var, f2i.c(44.0f, 44));
        ImageView imageView6 = new ImageView(activity);
        this.T0 = imageView6;
        imageView6.setVisibility(4);
        imageView6.setScaleType(ImageView.ScaleType.CENTER_INSIDE);
        pw1 pw1Var = new pw1();
        this.H2 = pw1Var;
        imageView6.setImageDrawable(pw1Var);
        imageView6.setContentDescription(md6.M0(2131752532, "Cancel"));
        imageView6.setSoundEffectsEnabled(false);
        imageView6.setScaleX(0.1f);
        imageView6.setScaleY(0.1f);
        imageView6.setAlpha(0.0f);
        km9 d05 = eve.d0(M0(i4), 1, -1);
        bwe M13 = fwe.M(i4);
        imageView6.setBackground(d05);
        fwe.j(imageView6, d05, null, M13, aveVar);
        fw1Var3.addView(imageView6, f2i.e(44, 44, 85));
        imageView6.setOnClickListener(new fv1(this, (byte) 12));
        qw1 qw1Var = new qw1(this, activity, f() ? R.drawable.input_schedule : R.drawable.send_plane_24, aveVar);
        this.N0 = qw1Var;
        qw1Var.setVisibility(4);
        qw1Var.setContentDescription(md6.M0(2131745163, null));
        qw1Var.setSoundEffectsEnabled(false);
        qw1Var.setScaleX(0.1f);
        qw1Var.setScaleY(0.1f);
        qw1Var.setAlpha(0.0f);
        fw1Var3.addView(qw1Var, f2i.e(100, 44, 85));
        qw1Var.setOnClickListener(new fv1(this, (byte) 16));
        qw1Var.setOnLongClickListener(new bv1(this, b2));
        if (pm.E1()) {
            fw1Var3.setOnLongClickListener(new bv1(this, b2));
        }
        w3a w3aVar = new w3a(activity, aveVar);
        this.M0 = w3aVar;
        w3aVar.setVisibility(4);
        w3aVar.setOnClickListener(new fv1(this, (byte) 19));
        fw1Var3.addView(w3aVar, f2i.e(44, 44, 85));
        py1 py1Var = new py1(activity);
        nka nkaVar = (nka) py1Var.c;
        this.J0 = py1Var;
        nkaVar.setTextSize(16);
        py1Var.invalidate();
        py1Var.setVisibility(4);
        py1Var.setSoundEffectsEnabled(false);
        py1Var.setScaleX(0.1f);
        py1Var.setScaleY(0.1f);
        py1Var.setAlpha(0.0f);
        py1Var.setPadding(pm.M(14.0f), 0, pm.M(14.0f), 0);
        nkaVar.setGravity(21);
        py1Var.invalidate();
        nkaVar.setTextColor(M0(i3));
        py1Var.invalidate();
        fw1Var3.addView(py1Var, f2i.e(74, 44, 85));
        py1Var.setOnClickListener(new fv1(this, (byte) 22));
        py1Var.setOnLongClickListener(new bv1(this, (byte) 0));
        SharedPreferences f1 = rd7.f1();
        this.p3 = f1.getInt("kbd_height", pm.M(200.0f));
        this.q3 = f1.getInt("kbd_height_land3", pm.M(200.0f));
        e2(false, false);
        Q(false);
        L();
        d0();
    }

    public static float A3(float f, float f2, float f3) {
        float i = Utilities.i((f3 - f) / (f2 - f), 1.0f, 0.0f);
        return dja.A(i, 2.0f, 3.0f, i * i);
    }

    public static float B3(float f, float f2, float f3, float f4, float f5, float f6) {
        return dja.z(f6, 0.2f, 0.9f, Utilities.i((((float) Math.hypot(f3 - f, f4 - f2)) / Math.max(1.0f, Math.abs(f5))) * 1.1f, 0.6f, 0.26f));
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
        pn[] pnVarArr;
        boolean z;
        int i2;
        int i3;
        nlb P0;
        jpd b0;
        Object obj;
        int i4;
        ArrayList<dsb> arrayList;
        ArrayList<dsb> arrayList2;
        Object obj2;
        ArrayList<dsb> arrayList3;
        boolean z2 = false;
        if (charSequence != null && eVar != null && !yhf.h(i).p() && yhf.h(i).e() != j && (charSequence instanceof Spanned) && (pnVarArr = (pn[]) ((Spanned) charSequence).getSpans(0, charSequence.length(), pn.class)) != null) {
            int i5 = 0;
            while (i5 < pnVarArr.length) {
                pn pnVar = pnVarArr[i5];
                if (pnVar != null) {
                    dsb dsbVar = pnVar.document;
                    if (dsbVar == null) {
                        i3 = i;
                        dsbVar = en.e(i3, pnVar.getDocumentId());
                    } else {
                        i3 = i;
                    }
                    long documentId = pnVarArr[i5].getDocumentId();
                    if (dsbVar == null) {
                        ArrayList u0 = ut6.e0(i3).u0(5);
                        int size = u0.size();
                        ?? r12 = z2;
                        ?? r6 = u0;
                        while (r12 < size) {
                            Object obj3 = r6.get(r12);
                            int i6 = r12 + 1;
                            jpd jpdVar = (jpd) obj3;
                            if (jpdVar != null && (arrayList3 = jpdVar.documents) != null && !arrayList3.isEmpty()) {
                                ArrayList<dsb> arrayList4 = jpdVar.documents;
                                int size2 = arrayList4.size();
                                ?? r15 = z2;
                                r6 = r6;
                                while (r15 < size2) {
                                    dsb dsbVar2 = arrayList4.get(r15);
                                    int i7 = r15 + 1;
                                    z = z2;
                                    dsb dsbVar3 = dsbVar2;
                                    i2 = i5;
                                    obj2 = r6;
                                    if (dsbVar3.id == documentId) {
                                        dsbVar = dsbVar3;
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
                            if (dsbVar != null) {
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
                    if (dsbVar == null) {
                        ArrayList arrayList5 = ut6.e0(i3).w0[1];
                        int size3 = arrayList5.size();
                        ?? r11 = z;
                        ?? r5 = arrayList5;
                        while (r11 < size3) {
                            Object obj4 = r5.get(r11);
                            int i8 = r11 + 1;
                            vzc vzcVar = (vzc) obj4;
                            if (vzcVar != null && (arrayList2 = vzcVar.covers) != null && !arrayList2.isEmpty()) {
                                ArrayList<dsb> arrayList6 = vzcVar.covers;
                                int size4 = arrayList6.size();
                                ?? r152 = z;
                                r5 = r5;
                                while (r152 < size4) {
                                    dsb dsbVar4 = arrayList6.get(r152);
                                    int i9 = r152 + 1;
                                    dsb dsbVar5 = dsbVar4;
                                    obj = r5;
                                    i4 = size3;
                                    if (dsbVar5.id == documentId) {
                                        dsbVar = dsbVar5;
                                        break;
                                    }
                                    r5 = obj;
                                    size3 = i4;
                                    r152 = i9;
                                }
                            }
                            obj = r5;
                            i4 = size3;
                            if (dsbVar == null) {
                                if (vzcVar instanceof xzc) {
                                    arrayList = ((xzc) vzcVar).documents;
                                } else {
                                    if ((vzcVar instanceof a0d) && vzcVar.set != null) {
                                        k5c k5cVar = new k5c();
                                        k5cVar.id = vzcVar.set.id;
                                        jpd o0 = ut6.e0(i3).o0(k5cVar, true);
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
                                        dsb dsbVar6 = arrayList.get(r62);
                                        r62++;
                                        dsb dsbVar7 = dsbVar6;
                                        if (dsbVar7.id == documentId) {
                                            dsbVar = dsbVar7;
                                            break;
                                        }
                                    }
                                }
                                if (dsbVar != null) {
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
                    if (dsbVar != null && (P0 = rd7.w1(i3).P0(-j)) != null && P0.emojiset != null && (b0 = ut6.e0(i3).b0(P0.emojiset)) != null) {
                        ArrayList<dsb> arrayList7 = b0.documents;
                        int size6 = arrayList7.size();
                        ?? r63 = z;
                        while (r63 < size6) {
                            dsb dsbVar8 = arrayList7.get(r63);
                            r63++;
                            if (dsbVar8.id == documentId) {
                                return z;
                            }
                        }
                    }
                    if (dsbVar == null || !n57.A3(dsbVar)) {
                        d41.b0(eVar).r(dsbVar, pm.X2(md6.M0(2131743215, "UnlockPremiumEmojiHint")), md6.M0(2131746566, "PremiumMore"), new qh0(eVar, (byte) 1)).j();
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
    public n57 getThreadMessage() {
        ku1 ku1Var = this.H3;
        if (ku1Var != null) {
            return ku1Var.q4;
        }
        return null;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public int getThreadMessageId() {
        n57 n57Var;
        ku1 ku1Var = this.H3;
        if (ku1Var == null || (n57Var = ku1Var.q4) == null) {
            return 0;
        }
        return n57Var.j1();
    }

    private String getTopicKeyString() {
        ku1 ku1Var = this.H3;
        if (ku1Var == null || !ku1Var.B4) {
            return String.valueOf(this.I3);
        }
        return this.I3 + "_" + ku1Var.b();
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
        ofFloat.setInterpolator(new TimeInterpolator() { // from class: iv1
            @Override // android.animation.TimeInterpolator
            public final float getInterpolation(float f7) {
                float f8 = ChatActivityEnterView.s9;
                float d = jnf.d(f5 * f7, f3, f6);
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
        Collections.sort(arrayList, ut6.j2);
        SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder(zo4.a(charSequence, false));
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
                    wcc wccVar = (wcc) arrayList.get(i);
                    if (wccVar.offset + wccVar.length <= spannableStringBuilder.length()) {
                        if (wccVar instanceof xcc) {
                            if (wccVar.offset + wccVar.length < spannableStringBuilder.length() && spannableStringBuilder.charAt(wccVar.offset + wccVar.length) == ' ') {
                                wccVar.length++;
                            }
                            gff gffVar = new gff("" + ((xcc) wccVar).user_id.user_id, 3, null);
                            int i2 = wccVar.offset;
                            spannableStringBuilder.setSpan(gffVar, i2, wccVar.length + i2, 33);
                        } else if (wccVar instanceof odc) {
                            if (wccVar.offset + wccVar.length < spannableStringBuilder.length() && spannableStringBuilder.charAt(wccVar.offset + wccVar.length) == ' ') {
                                wccVar.length++;
                            }
                            gff gffVar2 = new gff("" + ((odc) wccVar).user_id, 3, null);
                            int i3 = wccVar.offset;
                            spannableStringBuilder.setSpan(gffVar2, i3, wccVar.length + i3, 33);
                        } else if (wccVar instanceof edc) {
                            ute uteVar = new ute();
                            uteVar.a |= 4;
                            vte vteVar = new vte(uteVar, 0);
                            int i4 = wccVar.offset;
                            ut6.f(vteVar, i4, wccVar.length + i4, spannableStringBuilder, true);
                        } else if (!(wccVar instanceof rdc)) {
                            if (wccVar instanceof bdc) {
                                ute uteVar2 = new ute();
                                uteVar2.a |= 1;
                                vte vteVar2 = new vte(uteVar2, 0);
                                int i5 = wccVar.offset;
                                ut6.f(vteVar2, i5, wccVar.length + i5, spannableStringBuilder, true);
                            } else if (wccVar instanceof mdc) {
                                ute uteVar3 = new ute();
                                uteVar3.a |= 2;
                                vte vteVar3 = new vte(uteVar3, 0);
                                int i6 = wccVar.offset;
                                ut6.f(vteVar3, i6, wccVar.length + i6, spannableStringBuilder, true);
                            } else if (wccVar instanceof tdc) {
                                ute uteVar4 = new ute();
                                uteVar4.a |= 8;
                                vte vteVar4 = new vte(uteVar4, 0);
                                int i7 = wccVar.offset;
                                ut6.f(vteVar4, i7, wccVar.length + i7, spannableStringBuilder, true);
                            } else if (wccVar instanceof wdc) {
                                ute uteVar5 = new ute();
                                uteVar5.a |= 16;
                                vte vteVar5 = new vte(uteVar5, 0);
                                int i8 = wccVar.offset;
                                ut6.f(vteVar5, i8, wccVar.length + i8, spannableStringBuilder, true);
                            } else if (wccVar instanceof udc) {
                                fff fffVar = new fff(wccVar.url, null);
                                int i9 = wccVar.offset;
                                spannableStringBuilder.setSpan(fffVar, i9, wccVar.length + i9, 33);
                            } else if (wccVar instanceof kdc) {
                                ute uteVar6 = new ute();
                                uteVar6.a |= 128;
                                int i10 = wccVar.offset;
                                uteVar6.b = i10;
                                uteVar6.c = i10 + wccVar.length;
                                uteVar6.d = wccVar;
                                int i11 = wccVar.offset;
                                zo4 zo4Var = new zo4(spannableStringBuilder.subSequence(i11, wccVar.length + i11).toString(), uteVar6, (kdc) wccVar);
                                int i12 = wccVar.offset;
                                spannableStringBuilder.setSpan(zo4Var, i12, wccVar.length + i12, 33);
                            } else if (wccVar instanceof sdc) {
                                ute uteVar7 = new ute();
                                uteVar7.a |= 256;
                                vte vteVar6 = new vte(uteVar7, 0);
                                int i13 = wccVar.offset;
                                ut6.f(vteVar6, i13, wccVar.length + i13, spannableStringBuilder, true);
                            } else if (wccVar instanceof fdc) {
                                fdc fdcVar = (fdc) wccVar;
                                pn pnVar = fdcVar.document != null ? new pn(fdcVar.document, fontMetricsInt) : new pn(fdcVar.document_id, fontMetricsInt);
                                int i14 = wccVar.offset;
                                spannableStringBuilder.setSpan(pnVar, i14, wccVar.length + i14, 33);
                            }
                        }
                    }
                } catch (Exception e) {
                    xc4.g(e, true);
                }
            }
        }
        if (arrayList != null) {
            TreeSet treeSet = new TreeSet();
            HashMap hashMap = new HashMap();
            for (int i15 = 0; i15 < arrayList.size(); i15++) {
                wcc wccVar2 = (wcc) arrayList.get(i15);
                if (wccVar2.offset + wccVar2.length <= spannableStringBuilder.length()) {
                    int i16 = wccVar2.offset;
                    int i17 = wccVar2.length + i16;
                    if (wccVar2 instanceof zcc) {
                        treeSet.add(Integer.valueOf(i16));
                        treeSet.add(Integer.valueOf(i17));
                        hashMap.put(Integer.valueOf(i16), Integer.valueOf((hashMap.containsKey(Integer.valueOf(i16)) ? ((Integer) hashMap.get(Integer.valueOf(i16))).intValue() : 0) | (wccVar2.collapsed ? 16 : 1)));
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
                        d39.e(spannableStringBuilder, i18, i21, z4);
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
                d39.e(spannableStringBuilder, i18, spannableStringBuilder.length(), z4);
            }
        } else {
            z = true;
        }
        CharSequence m = lw3.m(new SpannableStringBuilder(spannableStringBuilder), fontMetricsInt, false, null, 0);
        if (arrayList != null) {
            try {
                for (int size = arrayList.size() - 1; size >= 0; size--) {
                    wcc wccVar3 = (wcc) arrayList.get(size);
                    if ((wccVar3 instanceof rdc) && wccVar3.offset + wccVar3.length <= m.length()) {
                        if (!(m instanceof Spannable)) {
                            m = new SpannableStringBuilder(m);
                        }
                        ((SpannableStringBuilder) m).insert(wccVar3.offset + wccVar3.length, (CharSequence) "```\n");
                        SpannableStringBuilder spannableStringBuilder2 = (SpannableStringBuilder) m;
                        int i22 = wccVar3.offset;
                        StringBuilder sb = new StringBuilder();
                        sb.append("```");
                        String str = wccVar3.language;
                        if (str == null) {
                            str = "";
                        }
                        sb.append(str);
                        sb.append("\n");
                        spannableStringBuilder2.insert(i22, (CharSequence) sb.toString());
                    }
                }
            } catch (Exception e2) {
                xc4.g(e2, z);
            }
        }
        return m;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void setHintGlass(yh5 yh5Var) {
        ku1 ku1Var = this.H3;
        if (ku1Var != null) {
            yh5Var.l(ku1Var.P, null);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void setSlowModeButtonVisible(boolean z) {
        int i;
        int i2 = z ? 0 : 8;
        py1 py1Var = this.J0;
        py1Var.setVisibility(i2);
        if (z) {
            i = pm.M(py1Var.b ? 26.0f : 16.0f);
        } else {
            i = 0;
        }
        hx1 hx1Var = this.I0;
        if (hx1Var == null || hx1Var.getPaddingRight() == i) {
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
        rve rveVar = this.h2;
        animatorSet.playTogether(ObjectAnimator.ofFloat(rveVar, (Property<rve, Float>) View.SCALE_X, 1.0f), ObjectAnimator.ofFloat(rveVar, (Property<rve, Float>) View.SCALE_Y, 1.0f));
        return animatorSet;
    }

    /* JADX WARN: Removed duplicated region for block: B:41:0x01f9  */
    /* JADX WARN: Removed duplicated region for block: B:43:0x0238  */
    /* JADX WARN: Removed duplicated region for block: B:46:0x023b  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void A0(FrameLayout frameLayout, Canvas canvas, float f, float f2, float f3, float f4) {
        zm0 zm0Var;
        w69 w69Var = this.l1;
        float trimProgress = (w69Var == null || !this.M1) ? 0.0f : w69Var.getTrimProgress();
        if (trimProgress <= 0.0f || this.l1.getVisibility() != 0) {
            return;
        }
        w69 w69Var2 = this.l1;
        if (w69Var2.V0 == null && f4 > f3) {
            w69Var2.getLocationInWindow(this.x5);
            float trimHandleX = this.l1.getTrimHandleX() + r10[0];
            float O = pm.O(6.0f);
            float O2 = pm.O(11.0f);
            float trimWindowTop = ((this.l1.getTrimWindowTop() + r10[1]) - pm.O(4.0f)) - O;
            twf twfVar = this.u1;
            zm0 zm0Var2 = null;
            jwf jwfVar = twfVar != null ? twfVar.R : null;
            float fieldBottomInWindow = jwfVar != null ? jwfVar.getFieldBottomInWindow() : Float.NaN;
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
            bn0 bn0Var = this.N1;
            if (bn0Var != null) {
                boolean z = frameLayout != this;
                zm0Var2 = z ? this.z5 : this.A5;
                if (zm0Var2 == null) {
                    zm0Var = bn0Var.c(frameLayout, this.B5, false);
                    zm0Var.s(0.0f);
                    zm0Var.a0 = 0.0f;
                    if (z) {
                        this.z5 = zm0Var;
                    } else {
                        this.A5 = zm0Var;
                    }
                    if (zm0Var != null) {
                        canvas.save();
                        canvas.clipPath(this.u5);
                        canvas.translate(f, f2);
                        zm0Var.setBounds((int) Math.floor(rectF.left - f), (int) Math.floor(rectF.top - f2), (int) Math.ceil(rectF.right - f), (int) Math.ceil(f7 - f2));
                        zm0Var.setAlpha((int) (trimProgress * 255.0f));
                        zm0Var.draw(canvas);
                        canvas.restore();
                    }
                    int q1 = eve.q1((zm0Var == null ? 0.5f : 0.6f) * trimProgress, -16777216);
                    Paint paint = this.s5;
                    paint.setColor(q1);
                    canvas.drawPath(this.u5, paint);
                    Paint.Style style = Paint.Style.STROKE;
                    Paint paint2 = this.t5;
                    paint2.setStyle(style);
                    paint2.setStrokeWidth(pm.O(0.66f));
                    paint2.setColor(eve.q1(0.16f * trimProgress, -1));
                    canvas.drawPath(this.u5, paint2);
                    textPaint.setAlpha((int) (trimProgress * 255.0f));
                    canvas.drawText(trimBubbleText, rectF.centerX() - (measureText / 2.0f), rectF.centerY() - ((textPaint.ascent() + textPaint.descent()) / 2.0f), textPaint);
                    canvas.restore();
                }
            }
            zm0Var = zm0Var2;
            if (zm0Var != null) {
            }
            int q12 = eve.q1((zm0Var == null ? 0.5f : 0.6f) * trimProgress, -16777216);
            Paint paint3 = this.s5;
            paint3.setColor(q12);
            canvas.drawPath(this.u5, paint3);
            Paint.Style style2 = Paint.Style.STROKE;
            Paint paint22 = this.t5;
            paint22.setStyle(style2);
            paint22.setStrokeWidth(pm.O(0.66f));
            paint22.setColor(eve.q1(0.16f * trimProgress, -1));
            canvas.drawPath(this.u5, paint22);
            textPaint.setAlpha((int) (trimProgress * 255.0f));
            canvas.drawText(trimBubbleText, rectF.centerX() - (measureText / 2.0f), rectF.centerY() - ((textPaint.ascent() + textPaint.descent()) / 2.0f), textPaint);
            canvas.restore();
        }
    }

    public final boolean A1() {
        return this.Z0 != null;
    }

    public final void A2() {
        z2();
        rve rveVar = this.h2;
        if (rveVar != null) {
            rveVar.setTranslationX(this.H + this.y + this.X8);
            rveVar.setAlpha(SystemClock.uptimeMillis() < this.W8 ? 0.0f : this.I * this.J);
            rveVar.setVisibility(rveVar.getAlpha() > 0.0f ? 0 : 8);
            jw1 jw1Var = this.j2;
            if (jw1Var != null && this.n6) {
                jw1Var.setAlpha(this.n2 * this.J);
            }
        }
        rw1 rw1Var = this.B2;
        if (rw1Var != null) {
            rw1Var.setTranslationX(rw1Var.a);
        }
    }

    public final boolean B() {
        pq0 pq0Var = this.p0;
        return pq0Var != null && pq0Var.w;
    }

    /* JADX WARN: Code restructure failed: missing block: B:23:0x0114, code lost:
    
        if (r21.i0 != r3.size()) goto L28;
     */
    /* JADX WARN: Removed duplicated region for block: B:26:0x01a2  */
    /* JADX WARN: Removed duplicated region for block: B:29:0x0208  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void B0(Canvas canvas, tw1 tw1Var) {
        float f;
        Bitmap bitmap;
        Paint paint;
        long j = this.a2;
        if (j <= 0) {
            j = tw1Var.getVideoLength();
        }
        if (j <= 0 || tw1Var.getWidth() == 0) {
            return;
        }
        long f2 = dja.f((long) (Math.max(0.0f, tw1Var.getRightProgress() - tw1Var.getLeftProgress()) * j), 1000.0f, 1);
        if (f2 != this.F7 || this.E7 == null) {
            this.F7 = f2;
            this.E7 = String.format(Locale.US, "%d:%02d", Long.valueOf(f2 / 60), Long.valueOf(f2 % 60));
        }
        float M = pm.M(12.0f);
        TextPaint textPaint = this.x7;
        textPaint.setTextSize(M);
        textPaint.setTypeface(pm.o());
        textPaint.setColor(-1);
        float O = pm.O(9.0f) + pm.O(24.0f) + textPaint.measureText(this.E7);
        float O2 = pm.O(22.0f);
        float width = tw1Var.getWidth() - pm.M(24.0f);
        float leftProgress = (tw1Var.getLeftProgress() * width) + pm.M(12.0f);
        float rightProgress = (tw1Var.getRightProgress() * width) + pm.M(12.0f);
        float f3 = (leftProgress + rightProgress) / 2.0f;
        float height = tw1Var.getHeight() / 2.0f;
        if (rightProgress - leftProgress >= pm.M(16.0f) + O) {
            RectF rectF = pm.P;
            float f4 = O / 2.0f;
            float f5 = O2 / 2.0f;
            rectF.set(f3 - f4, height - f5, f3 + f4, height + f5);
            canvas.save();
            this.C7.rewind();
            this.C7.addRoundRect(rectF, f5, f5, Path.Direction.CW);
            canvas.clipPath(this.C7);
            ArrayList arrayList = tw1Var.w;
            RectF rectF2 = tw1Var.j0;
            boolean z = tw1Var.S;
            RectF rectF3 = this.D7;
            if (z && !arrayList.isEmpty() && tw1Var.getMeasuredWidth() != 0) {
                tw1Var.g(rectF2);
                if (tw1Var.h0 != null) {
                    f = 2.0f;
                } else {
                    f = 2.0f;
                }
                int max = Math.max(8, (int) (rectF2.width() / 8.0f));
                int max2 = Math.max(4, (int) (rectF2.height() / 8.0f));
                try {
                    Bitmap bitmap2 = tw1Var.h0;
                    if (bitmap2 == null || bitmap2.getWidth() != max || tw1Var.h0.getHeight() != max2) {
                        Bitmap bitmap3 = tw1Var.h0;
                        if (bitmap3 != null) {
                            bitmap3.recycle();
                        }
                        tw1Var.h0 = Bitmap.createBitmap(max, max2, Bitmap.Config.ARGB_8888);
                    }
                    tw1Var.h0.eraseColor(0);
                    Canvas canvas2 = new Canvas(tw1Var.h0);
                    canvas2.scale(max / rectF2.width(), max2 / rectF2.height());
                    canvas2.translate(-rectF2.left, -rectF2.top);
                    tw1Var.b(canvas2, (int) rectF2.top, new Paint(2));
                    Utilities.stackBlurBitmap(tw1Var.h0, 3);
                    tw1Var.i0 = arrayList.size();
                    rectF3.set(rectF2);
                    bitmap = tw1Var.h0;
                } catch (Throwable th) {
                    xc4.g(th, true);
                }
                if (bitmap != null) {
                    canvas.drawBitmap(bitmap, (Rect) null, rectF3, this.A7);
                }
                canvas.drawColor(1711276032);
                canvas.restore();
                float O3 = pm.O(1.0f) + ((pm.O(6.0f) + (pm.O(7.0f) + rectF.left)) - pm.O(4.8f));
                float O4 = pm.O(11.0f);
                this.B7.rewind();
                float f6 = O4 / f;
                this.B7.moveTo(O3, height - f6);
                this.B7.lineTo(pm.O(9.6f) + O3, height);
                this.B7.lineTo(O3, f6 + height);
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
            float f62 = O42 / f;
            this.B7.moveTo(O32, height - f62);
            this.B7.lineTo(pm.O(9.6f) + O32, height);
            this.B7.lineTo(O32, f62 + height);
            this.B7.close();
            paint = this.y7;
            paint.setColor(-1);
            if (!(paint.getPathEffect() instanceof CornerPathEffect)) {
            }
            canvas.drawPath(this.B7, paint);
            canvas.drawText(this.E7, pm.O(24.0f) + rectF.left, height - ((textPaint.ascent() + textPaint.descent()) / f), textPaint);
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
        jw1 jw1Var;
        if (this.O4) {
            ku1 ku1Var = this.H3;
            boolean z2 = (ku1Var == null || ku1Var.k6) ? z : false;
            boolean N0 = N0();
            boolean z3 = this.p9 != 1 && this.I3 > 0;
            jw1 jw1Var2 = this.p2;
            boolean z4 = jw1Var2 != null && jw1Var2.getVisibility() == 0;
            byte b = 8;
            if (!N0 && !this.h3 && this.f3 == null) {
                jw1 jw1Var3 = this.p2;
                if (jw1Var3 != null) {
                    jw1Var3.setVisibility(8);
                }
            } else if (this.f3 != null) {
                if (a1() && this.X2 == 1 && this.f3.is_persistent) {
                    jw1 jw1Var4 = this.p2;
                    if (jw1Var4 != null && jw1Var4.getVisibility() != 8) {
                        this.p2.setVisibility(8);
                    }
                } else {
                    X();
                    if (this.p2.getVisibility() != 0) {
                        this.p2.setVisibility(0);
                    }
                    this.M2.a(R.drawable.input_bot2, true);
                    this.p2.setContentDescription(md6.M0(2131754914, "AccDescrBotKeyboard"));
                }
            } else if (z3) {
                jw1 jw1Var5 = this.p2;
                if (jw1Var5 != null) {
                    jw1Var5.setVisibility(8);
                }
            } else {
                X();
                this.M2.a(R.drawable.input_bot1, true);
                this.p2.setContentDescription(md6.M0(2131754915, "AccDescrBotCommands"));
                this.p2.setVisibility(0);
            }
            if (z3) {
                Y();
            }
            jw1 jw1Var6 = this.p2;
            boolean z5 = (jw1Var6 != null && jw1Var6.getVisibility() == 0) != z4;
            pq0 pq0Var = this.p0;
            byte b2 = 2;
            if (pq0Var != null) {
                boolean z6 = pq0Var.x;
                pq0Var.setWebView(this.p9 == 3);
                pq0 pq0Var2 = this.p0;
                String M0 = this.p9 == 2 ? md6.M0(2131752834, null) : this.m0;
                if (M0 == null) {
                    pq0Var2.getClass();
                    M0 = md6.M0(2131752834, null);
                }
                String str = pq0Var2.n;
                boolean z7 = str == null || !str.equals(M0);
                pq0Var2.n = M0;
                pq0Var2.r = null;
                pq0Var2.requestLayout();
                pm.Y3(this.p0, z3, 0.5f, true, z2);
                z5 = z5 || z7 || z6 != this.p0.x;
            }
            if (z5 && z2) {
                hw1 hw1Var = this.U0;
                Float valueOf = Float.valueOf(hw1Var.getX());
                HashMap hashMap = this.F0;
                hashMap.put(hw1Var, valueOf);
                hx1 hx1Var = this.I0;
                if (hx1Var != null) {
                    hashMap.put(hx1Var, Float.valueOf(hx1Var.getX()));
                }
                jw1 jw1Var7 = this.p2;
                boolean z8 = jw1Var7 != null && jw1Var7.getVisibility() == 0;
                if (z8 != z4 && (jw1Var = this.p2) != null) {
                    jw1Var.setVisibility(0);
                    if (z8) {
                        this.p2.setAlpha(0.0f);
                        this.p2.setScaleX(0.1f);
                        this.p2.setScaleY(0.1f);
                    } else if (!z8) {
                        this.p2.setAlpha(1.0f);
                        this.p2.setScaleX(1.0f);
                        this.p2.setScaleY(1.0f);
                    }
                    pm.X3(this.p2, z8, 0.1f, true, 1.0f, true, new zu1(this, b));
                }
            }
            jw1 jw1Var8 = this.p2;
            if (jw1Var8 != null && jw1Var8.getVisibility() == 0) {
                hx1 hx1Var2 = this.I0;
            }
            b2 = this.t7;
            H2(b2);
        }
    }

    public final boolean C() {
        yg2 D = D();
        return (TextUtils.equals((String) D.b, (String) this.U2.b) && ut6.N((ArrayList) this.U2.c, (ArrayList) D.c)) ? false : true;
    }

    public final void C0(boolean z) {
        jw1 jw1Var = this.j2;
        if (jw1Var != null) {
            jw1Var.invalidate();
        }
        rve rveVar = this.h2;
        if (rveVar == null || this.Q2 || this.x3 || t3() || this.T3 != null) {
            return;
        }
        hx1 hx1Var = this.I0;
        if (hx1Var == null || hx1Var.length() <= 0) {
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
            ofFloat.addUpdateListener(new zu1(this, (byte) 18));
            AnimatorSet animatorSet = new AnimatorSet();
            animatorSet.playTogether(ObjectAnimator.ofFloat(rveVar, this.R4, 1.0f), ofFloat, A());
            if (jw1Var != null) {
                ViewPropertyAnimator viewPropertyAnimator = this.i2;
                if (viewPropertyAnimator != null) {
                    viewPropertyAnimator.cancel();
                    this.i2 = null;
                }
                if (z || jw1Var.getAlpha() < 0.05f) {
                    this.n2 = 0.0f;
                    jw1Var.setAlpha(0.0f);
                    jw1Var.setScaleX(0.88f);
                    jw1Var.setScaleY(0.88f);
                }
                this.n2 = 1.0f;
                animatorSet.playTogether(ObjectAnimator.ofFloat(jw1Var, (Property<jw1, Float>) View.ALPHA, 1.0f), ObjectAnimator.ofFloat(jw1Var, (Property<jw1, Float>) View.SCALE_X, 1.0f), ObjectAnimator.ofFloat(jw1Var, (Property<jw1, Float>) View.SCALE_Y, 1.0f));
            }
            animatorSet.setDuration(220L);
            animatorSet.setInterpolator(q33.h);
            animatorSet.start();
        }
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
        h66 h66Var;
        int K0;
        View m;
        gx1 gx1Var = this.q0;
        if (gx1Var != null) {
            int childCount = gx1Var.c.getChildCount();
            int i = 0;
            for (int i2 = 0; i2 < childCount; i2++) {
                View childAt = this.q0.c.getChildAt(i2);
                if (i2 < 4) {
                    i += childAt.getMeasuredHeight();
                }
            }
            gla glaVar = this.e2;
            if (i > 0) {
                d = b50.d(childCount > 4 ? 12.0f : 0.0f, (glaVar.getMeasuredHeight() - i) - pm.M(8.0f), 0);
            } else {
                d = ((ArrayList) this.r0.d).size() > 4 ? b50.d(162.8f, glaVar.getMeasuredHeight(), 0) : b50.d((Math.max(1, Math.min(4, ((ArrayList) this.r0.d).size())) * 36) + 8, glaVar.getMeasuredHeight(), 0);
            }
            if (this.q0.c.getPaddingTop() != d) {
                this.q0.c.setTopGlowOffset(d);
                if (this.T8 == -1 && this.q0.getVisibility() == 0 && this.q0.c.getLayoutManager() != null && (K0 = (h66Var = (h66) this.q0.c.getLayoutManager()).K0()) >= 0 && (m = h66Var.m(K0)) != null) {
                    this.T8 = K0;
                    this.U8 = m.getTop() - this.q0.c.getPaddingTop();
                }
                this.q0.c.setPadding(0, d, 0, pm.M(8.0f));
            }
        }
    }

    public final yg2 D() {
        hx1 hx1Var = this.I0;
        boolean z = false;
        CharSequence[] charSequenceArr = {pm.q1(hx1Var == null ? "" : hx1Var.getTextToUse())};
        ArrayList Z = ut6.e0(this.U).Z(charSequenceArr, true, true);
        CharSequence charSequence = charSequenceArr[0];
        int size = Z.size();
        for (int i = 0; i < size; i++) {
            wcc wccVar = (wcc) Z.get(i);
            if (wccVar.offset + wccVar.length > charSequence.length()) {
                wccVar.length = charSequence.length() - wccVar.offset;
            }
        }
        yg2 yg2Var = new yg2((byte) 15, z);
        yg2Var.b = charSequence.toString();
        yg2Var.c = Z;
        return yg2Var;
    }

    public final ms0 D0(n57 n57Var, boolean z) {
        boolean z2 = true;
        ms0 ms0Var = new ms0(n57Var.K1, n57Var.k, z2, z2, (byte) 5);
        if (z) {
            hx1 hx1Var = this.I0;
            CharSequence[] charSequenceArr = {hx1Var == null ? "" : hx1Var.getTextToUse()};
            ArrayList Z = ut6.e0(this.U).Z(charSequenceArr, true, true);
            SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder(charSequenceArr[0].toString());
            n57.b(spannableStringBuilder, Z, true, true, false, true, 0);
            ms0Var.z = n57.Q5(lw3.m(spannableStringBuilder, eve.i2.getFontMetricsInt(), false, null, 0), Z, eve.i2.getFontMetricsInt(), false);
        }
        return ms0Var;
    }

    public final void D1(yh5 yh5Var) {
        float f;
        qw1 qw1Var = this.N0;
        if (qw1Var == null || getWidth() == 0) {
            return;
        }
        hx1 hx1Var = this.I0;
        Editable text = hx1Var != null ? hx1Var.getText() : null;
        if (text == null || TextUtils.isEmpty(text.toString().trim())) {
            if (yh5Var.c0) {
                yh5Var.f(true);
                return;
            }
            return;
        }
        getLocationInWindow(this.K6);
        boolean z = qw1Var.getParent() instanceof View;
        int[] iArr = this.L6;
        if (z) {
            ((View) qw1Var.getParent()).getLocationInWindow(iArr);
            iArr[0] = qw1Var.getLeft() + iArr[0];
            iArr[1] = qw1Var.getTop() + iArr[1];
        } else {
            qw1Var.getLocationInWindow(iArr);
        }
        float width = qw1Var.getWidth() / 2.0f;
        RectF rectF = this.M6;
        qw1Var.c(rectF);
        if (rectF.width() > 0.0f) {
            float f2 = rectF.top;
            float centerX = rectF.centerX();
            f = f2;
            width = centerX;
        } else {
            f = 0.0f;
        }
        RectF rectF2 = qw1Var.B0;
        if (rectF2 != null && rectF2.width() > 0.0f && Math.abs(rectF2.width() - rectF2.height()) < 1.0f) {
            width = rectF2.centerX();
        }
        float f3 = (iArr[0] - r1[0]) + width;
        float M = ((iArr[1] - r1[1]) + f) - pm.M(5.0f);
        int max = Math.max(0, Math.min(pm.M(8.0f), (int) Math.floor((getWidth() - f3) - pm.M(28.0f))));
        if (yh5Var.getPaddingRight() != max) {
            yh5Var.setPadding(pm.M(8.0f), 0, max, 0);
        }
        yh5Var.q(1.0f, -((getWidth() - max) - f3));
        float M2 = M - pm.M(200.0f);
        if (Math.abs(yh5Var.getTranslationY() - M2) > 0.5f) {
            yh5Var.setTranslationY(M2);
        }
    }

    public final void D2(boolean z) {
        if (this.p9 != 1 && this.I3 > 0) {
            Y();
        }
        pq0 pq0Var = this.p0;
        if (pq0Var != null) {
            pq0Var.setWebView(N0());
        }
        B2(z);
    }

    public final float E(boolean z) {
        float f;
        float f2;
        wn0 wn0Var = this.g9;
        t84 t84Var = this.f9;
        if (z) {
            f = t84Var.h ? t84Var.g : t84Var.f;
            f2 = wn0Var.f ? 1.0f : 0.0f;
        } else {
            f = t84Var.f;
            f2 = wn0Var.e;
        }
        return ((this.y2 != null ? r2.getMeasuredHeight() : 0) * f2) + f;
    }

    public final void E0() {
        if (this.B6 != null || this.I0 == null) {
            return;
        }
        go3 go3Var = new go3(this.I0);
        this.B6 = go3Var;
        go3Var.C = true;
        go3Var.D = true;
        go3Var.F = 0.0f;
        go3Var.E = pm.M(5.0f);
        r92 I0 = I0();
        if (I0 != null) {
            if (this.N6 == null) {
                this.N6 = new sn3();
            }
            if (I0.n == null) {
                I0.n = new j11((Object) this, (Object) I0, (byte) 20);
            }
        }
        int max = Math.max(this.I0.getWidth(), pm.q.x);
        go3 go3Var2 = this.B6;
        int M = pm.M(160.0f);
        go3Var2.getClass();
        qta qtaVar = go3Var2.c;
        if (max <= 0 || M <= 0) {
            return;
        }
        int M2 = (pm.M(4.0f) + max) * M;
        int[] iArr = go3Var2.G;
        if (iArr == null || iArr.length < M2) {
            try {
                go3Var2.G = new int[M2];
            } catch (Throwable unused) {
            }
        }
        try {
            Bitmap createBitmap = Bitmap.createBitmap(pm.M(24.0f), pm.M(12.0f), Bitmap.Config.ARGB_8888);
            Canvas canvas = new Canvas(createBitmap);
            canvas.drawColor(-16777216);
            int i = go3Var2.w;
            int i2 = go3Var2.x;
            go3Var2.w = 0;
            go3Var2.x = createBitmap.getHeight();
            int f = go3Var2.f(64, createBitmap, true);
            for (int i3 = 0; i3 < f; i3++) {
                float[] fArr = go3Var2.i;
                int i4 = i3 * 3;
                qtaVar.h(fArr[i4], fArr[i4 + 1], 1.0f, -1.0f, 0.05f, 0.0f);
            }
            qtaVar.b(canvas, 1.0f);
            qtaVar.a();
            go3Var2.k = 0;
            go3Var2.w = i;
            go3Var2.x = i2;
            createBitmap.recycle();
        } catch (Throwable unused2) {
        }
    }

    public final void E1() {
        rve rveVar = this.h2;
        if (rveVar != null) {
            boolean z = this.I < 0.05f || rveVar.getVisibility() != 0 || rveVar.getAlpha() < 0.05f;
            if (z && this.I >= 0.05f) {
                this.I = 0.0f;
                A2();
            }
            if (z && this.y > pm.M(8.0f)) {
                this.y = pm.M(8.0f);
                A2();
            }
            if (z) {
                rveVar.setPivotX(rveVar.getWidth());
                rveVar.setPivotY(rveVar.getHeight() / 2.0f);
                rveVar.setScaleX(0.88f);
                rveVar.setScaleY(0.88f);
            }
        }
    }

    public final void E2() {
        hx1 hx1Var = this.I0;
        boolean z = false;
        k2((hx1Var == null || hx1Var.getLineCount() <= 2 || this.I0.getText() == null || TextUtils.isEmpty(this.I0.getText().toString().trim())) ? false : true);
        hx1 hx1Var2 = this.I0;
        if (hx1Var2 != null && hx1Var2.getLineCount() > 2 && this.I0.getText() != null && !TextUtils.isEmpty(this.I0.getText().toString().trim())) {
            z = true;
        }
        r2(z);
    }

    public final boolean F() {
        hx1 hx1Var;
        Editable text;
        ku1 ku1Var = this.H3;
        if (ku1Var == null || ku1Var.B() || this.n6) {
            return false;
        }
        on3 on3Var = this.m1;
        if (on3Var == null || !on3Var.q()) {
            return this.v2 ? this.w2 != null : (this.T3 != null || (hx1Var = this.I0) == null || (text = hx1Var.getText()) == null || TextUtils.isEmpty(text.toString().trim())) ? false : true;
        }
        return false;
    }

    public final on3 F0() {
        on3 on3Var = this.m1;
        if (on3Var != null) {
            return on3Var;
        }
        on3 on3Var2 = new on3(getContext(), new e(this));
        this.m1 = on3Var2;
        return on3Var2;
    }

    public final void F1(int i, int i2, CharSequence charSequence, boolean z) {
        if (this.I0 == null) {
            return;
        }
        try {
            SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder(this.I0.getText());
            spannableStringBuilder.replace(i, i2 + i, charSequence);
            if (z) {
                lw3.m(spannableStringBuilder, this.I0.getPaint().getFontMetricsInt(), false, null, 0);
            }
            this.I0.setText(spannableStringBuilder);
            this.I0.setSelection(i + charSequence.length());
        } catch (Exception e) {
            xc4.g(e, true);
        }
    }

    public final void F2() {
        float f = (1.0f - this.D1) * this.B1;
        float V1 = f > 0.0f ? pm.V1(1.0f, 0.6f, f) : 1.0f;
        float f2 = this.r * this.h * V1;
        hw1 hw1Var = this.U0;
        hw1Var.setScaleX(f2);
        hw1Var.setScaleY(this.r * this.h * V1);
        hw1Var.setAlpha((1.0f - f) * this.s * this.n);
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
        this.R3.l();
        Q2(true);
    }

    public final twf G0() {
        twf twfVar = this.u1;
        if (twfVar != null) {
            return twfVar;
        }
        twf twfVar2 = new twf(getContext(), new c(this));
        this.u1 = twfVar2;
        return twfVar2;
    }

    public final void G1() {
        h2(false, true, false, true);
        p2(0, 0, false, true);
        if (getEditField() != null && !TextUtils.isEmpty(getEditField().getText())) {
            getEditField().setText("");
        }
        this.x3 = false;
        ow1 ow1Var = this.f1;
        if (ow1Var != null) {
            ow1Var.setVisibility(0);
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
        xvb xvbVar;
        String str2;
        n57 n57Var;
        rqc rqcVar;
        rqc rqcVar2;
        hx1 hx1Var = this.I0;
        if (hx1Var != null) {
            CharSequence charSequence = this.e;
            boolean z4 = false;
            if (charSequence != null) {
                hx1Var.s(charSequence, z);
                hx1 hx1Var2 = this.I0;
                String str3 = this.f;
                fu3 fu3Var = hx1Var2.y0;
                if (fu3Var != null) {
                    if (!md6.a0 && z) {
                        z4 = true;
                    }
                    fu3Var.t(str3, z4, true);
                    return;
                }
                return;
            }
            if (!this.D0 && !Z0()) {
                SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder(" d ".concat(md6.M0(2131746752, "PlainTextRestrictedHint")));
                spannableStringBuilder.setSpan(new jm2(R.drawable.msg_mini_lock3, 0), 1, 2, 0);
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
            ku1 ku1Var = this.H3;
            boolean z5 = ku1Var != null && ku1Var.k4 == 8 && ku1Var.m4;
            long Q1 = ku1Var != null ? ku1Var.getMessagesController().Q1(ku1Var.a()) : 0L;
            if (Q1 > 0) {
                Q1 *= getMessagesCount();
            }
            int i2 = ku1Var != null ? ku1Var.k4 : -1;
            if (i2 == 9) {
                this.I0.setHintText(md6.M0(2131742142, null));
                return;
            }
            if (i2 == 5) {
                if ("hello".equalsIgnoreCase(ku1Var.j4)) {
                    this.I0.setHintText(md6.M0(2131752710, null));
                    return;
                }
                boolean equalsIgnoreCase = "away".equalsIgnoreCase(ku1Var.j4);
                hx1 hx1Var3 = this.I0;
                if (equalsIgnoreCase) {
                    hx1Var3.setHintText(md6.M0(2131752779, null));
                    return;
                } else {
                    hx1Var3.setHintText(md6.M0(2131752615, null));
                    return;
                }
            }
            jm2[] jm2VarArr = this.r7;
            if (z5) {
                this.I0.setHintText(Q1 > 0 ? oxa.c1(md6.a0(null, null, 2131743754, md6.E((int) Q1, ','), jm2VarArr)) : md6.a0(null, null, 2131743755, new Object[0]));
                jm2 jm2Var = jm2VarArr[0];
                if (jm2Var != null) {
                    jm2Var.K = 0.9f;
                    return;
                }
                return;
            }
            if (this.T2 != null) {
                this.I0.setHintText(md6.M0(2131752649, null));
                return;
            }
            n57 n57Var2 = this.L3;
            if (n57Var2 != null && (rqcVar2 = n57Var2.k.reply_markup) != null && !TextUtils.isEmpty(rqcVar2.placeholder)) {
                this.I0.s(this.L3.k.reply_markup.placeholder, z);
                return;
            }
            if (this.R2 != null) {
                this.I0.setHintText(this.S2 ? md6.M0(2131752504, null) : md6.M0(2131743279, null));
                return;
            }
            if (Q1 > 0) {
                this.I0.setHintText(oxa.h1(false, md6.a0(null, null, 2131743277, md6.E((int) Q1, ',')), jm2VarArr));
                jm2 jm2Var2 = jm2VarArr[0];
                if (jm2Var2 != null) {
                    jm2Var2.K = 0.9f;
                    return;
                }
                return;
            }
            if (this.b1 && (n57Var = this.e3) != null && (rqcVar = n57Var.k.reply_markup) != null && !TextUtils.isEmpty(rqcVar.placeholder)) {
                this.I0.s(this.e3.k.reply_markup.placeholder, z);
                return;
            }
            if (ku1Var != null && ku1Var.d8()) {
                n57 n57Var3 = this.M3;
                if (n57Var3 != null && (xvbVar = n57Var3.j1) != null && (str2 = xvbVar.title) != null) {
                    this.I0.s(md6.a0(null, null, 2131743276, str2), z);
                    return;
                }
                xvb g = rd7.w1(this.U).m4.g(ku1Var.e.id, 1L);
                if (g == null || (str = g.title) == null) {
                    this.I0.s(md6.M0(2131743279, null), z);
                    return;
                } else {
                    this.I0.s(md6.a0(null, null, 2131743276, str), z);
                    return;
                }
            }
            if (pth.y(this.I3)) {
                jlb O0 = rd7.w1(this.V.a).O0(Long.valueOf(-this.I3));
                nlb P0 = rd7.w1(this.V.a).P0(-this.I3);
                z3 = lc2.V(O0);
                z2 = !z3 && lc2.M(O0, P0, false) == (-this.I3);
            } else {
                z2 = false;
                z3 = false;
            }
            if (z2) {
                this.I0.setHintText(md6.M0(2131745161, "SendAnonymously"));
                return;
            }
            w8d b2 = rd7.w1(this.V.a).b2(Long.valueOf(this.I3));
            if (b2 != null && b2.bot_forum_view && !b2.bot_forum_can_manage_topics && ku1Var != null && !ku1Var.B4) {
                this.I0.setHintText(md6.M0(2131745156, null));
                return;
            }
            if (ku1Var != null && ku1Var.u8() && !ku1Var.B4) {
                boolean z6 = ku1Var.q4 != null && ku1Var.z4;
                hx1 hx1Var4 = this.I0;
                if (z6) {
                    hx1Var4.setHintText(md6.M0(2131751928, null));
                    return;
                } else {
                    hx1Var4.setHintText(md6.M0(2131745792, "Reply"));
                    return;
                }
            }
            if (!z3) {
                this.I0.setHintText(md6.M0(2131743279, null));
                return;
            }
            boolean z7 = this.Y2;
            hx1 hx1Var5 = this.I0;
            if (z7) {
                hx1Var5.s(md6.M0(2131752216, "ChannelSilentBroadcast"), z);
            } else {
                hx1Var5.s(md6.M0(2131752383, "ChannelBroadcast"), z);
            }
        }
    }

    public final void H() {
        if (this.W2 && this.g1) {
            this.R3.r1(5, 0, this.S ? Integer.MAX_VALUE : 0, this.G8, 0L, true);
            this.G8 = 0L;
            this.N0.setEffect(0L);
        } else {
            this.R3.r0(0);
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
            cxf cxfVar = this.V1;
            if (cxfVar != null) {
                if (cxfVar.c.hasFocus()) {
                    pm.x1(this.V1.c);
                    this.V1.c.clearFocus();
                }
                this.V1.setCollapsing(true);
            }
            this.W1 = false;
            this.d6 = false;
            c2(false);
            w(0.0f);
            w69 w69Var = this.l1;
            if (w69Var != null) {
                w69Var.setVisibility(8);
            }
            p39 p39Var = this.k1;
            if (p39Var != null) {
                p39Var.setVisibility(0);
            }
            l lVar = this.G2;
            if (lVar != null) {
                this.f6 = 0.0f;
                lVar.setTranslationY(this.g6 + this.l9);
            }
            qw1 qw1Var = this.N0;
            if (qw1Var != null) {
                pm.r(this.e6);
                qw1Var.setIconDimmed(false);
            }
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final void H2(int i) {
        ImageView imageView;
        rw1 rw1Var;
        int M;
        rw1 rw1Var2;
        jw1 jw1Var;
        on3 on3Var;
        int M2;
        a aVar;
        this.t7 = i;
        if (this.I0 != null) {
            n57 n57Var = this.R2;
            if (n57Var == null || n57Var.F5()) {
                FrameLayout.LayoutParams layoutParams = (FrameLayout.LayoutParams) this.I0.getLayoutParams();
                int i2 = layoutParams.rightMargin;
                boolean z = this.n6;
                qw1 qw1Var = this.N0;
                if (z && this.o9) {
                    layoutParams.rightMargin = Math.max(0, qw1Var.l() - pm.M(44.0f)) + pm.M(this.p5 ? 50.0f : 2.0f);
                } else if ((i == 1 || i == 2) && !(this.o1 && (on3Var = this.m1) != null && on3Var.r())) {
                    jw1 jw1Var2 = this.p2;
                    if (jw1Var2 == null || jw1Var2.getVisibility() != 0 || (rw1Var2 = this.B2) == null || rw1Var2.getVisibility() != 0 || (jw1Var = this.j2) == null || jw1Var.getVisibility() != 0) {
                        jw1 jw1Var3 = this.p2;
                        if ((jw1Var3 == null || jw1Var3.getVisibility() != 0) && (((imageView = this.A2) == null || imageView.getVisibility() != 0) && ((rw1Var = this.B2) == null || rw1Var.getTag() == null))) {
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
                    rw1 rw1Var3 = this.B2;
                    if (rw1Var3 == null || rw1Var3.getTag() == null) {
                        layoutParams.rightMargin = pm.M(2.0f);
                    } else {
                        layoutParams.rightMargin = pm.M(50.0f);
                    }
                }
                if (m0() && this.x3) {
                    hx1 hx1Var = this.I0;
                    View view = hx1Var == null ? null : (View) hx1Var.getParent();
                    if (view == null || view.getWidth() == 0 || (aVar = this.d1) == null || aVar.getWidth() == 0) {
                        M2 = pm.M(28.0f);
                    } else {
                        fw1 fw1Var = this.s2;
                        if (fw1Var != null && fw1Var.getWidth() > 0 && view.getParent() == fw1Var.getParent() && aVar.getParent() == fw1Var) {
                            M2 = Math.max(pm.M(2.0f), Math.round((view.getWidth() + view.getLeft()) - ((((aVar.getWidth() / 2.0f) + (aVar.getLeft() + fw1Var.getLeft())) - pm.O(41.0f)) - pm.M(8.0f))));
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
                    layoutParams.rightMargin = Math.max(layoutParams.rightMargin, Math.max(0, qw1Var.l() - pm.M(44.0f)));
                    qw1 qw1Var2 = this.x2;
                    if (qw1Var2 != null && qw1Var2.getVisibility() == 0) {
                        layoutParams.rightMargin = Math.max(layoutParams.rightMargin, Math.max(0, this.x2.l() - pm.M(44.0f)));
                    }
                }
                if (i2 != layoutParams.rightMargin) {
                    this.I0.setLayoutParams(layoutParams);
                }
                fw1 fw1Var2 = this.i1;
                if (fw1Var2 != null) {
                    FrameLayout.LayoutParams layoutParams2 = (FrameLayout.LayoutParams) fw1Var2.getLayoutParams();
                    layoutParams2.rightMargin = this.R2 == null ? b50.d(44.0f, qw1Var.l(), 0) : 0;
                    this.i1.setLayoutParams(layoutParams2);
                }
            }
        }
    }

    public final void I() {
        jw1 jw1Var;
        ku1 ku1Var;
        if (this.P != null || (jw1Var = this.C2) == null || jw1Var.getRight() == 0 || (ku1Var = this.H3) == null || !el0.e(ku1Var.z8)) {
            return;
        }
        if (rd7.w1(this.U).d4.getBoolean(Calendar.getInstance().get(1) + "bdayhint_" + ku1Var.a(), true)) {
            rd7.w1(this.U).d4.edit().putBoolean(Calendar.getInstance().get(1) + "bdayhint_" + ku1Var.a(), false).apply();
            yh5 yh5Var = new yh5(getContext(), 3);
            this.P = yh5Var;
            yh5Var.s(13.0f);
            setHintGlass(this.P);
            this.P.r(true);
            O1();
            this.P.setPadding(pm.M(12.0f), 0, pm.M(12.0f), 0);
            this.P.q(1.0f, -((getWidth() - pm.M(12.0f)) - ((this.C2.getMeasuredWidth() / 2.0f) + (this.C2.getX() + (this.h2.getX() + this.q2.getX())))));
            addView(this.P, f2i.d(-1, 200.0f, 48, 0.0f, -192.0f, 0.0f, 0.0f));
            yh5 yh5Var2 = this.P;
            yh5Var2.u0 = new xu1(this, (byte) 0);
            yh5Var2.d = 8000L;
            yh5Var2.y();
        }
    }

    public final r92 I0() {
        for (ViewParent parent = getParent(); parent != null; parent = parent.getParent()) {
            if (parent instanceof r92) {
                return (r92) parent;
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
        w69 w69Var = this.l1;
        if (w69Var != null) {
            w69Var.setPlaying(false);
        }
        if (this.W3 != null) {
            this.R3.r1(2, 0, this.S ? Integer.MAX_VALUE : 0, this.G8, 0L, true);
            this.G8 = 0L;
            this.N0.setEffect(0L);
        } else {
            n57 n57Var = MediaController.x().y0;
            if (n57Var != null && n57Var == this.V3) {
                MediaController.x().l(true, true, false, false);
            }
        }
        if (this.U3 != null) {
            if (i21.a) {
                s98.q(this.U3, new StringBuilder("delete file "));
            }
            new File(this.U3).delete();
        }
        MediaController.x().i(true);
        ut6 e0 = ut6.e0(this.U);
        long j = this.I3;
        ku1 ku1Var = this.H3;
        e0.F1(j, (ku1Var == null || !ku1Var.B4) ? 0L : ku1Var.b(), null);
        MediaController.x().A0(0, 0, false, false);
        this.a2 = 0L;
        T0(false);
        Q(true);
    }

    /* JADX WARN: Code restructure failed: missing block: B:29:0x00a5, code lost:
    
        if (rd7.w1(r14.U).d4.getBoolean("show_gift_for_" + r14.H3.a(), true) == false) goto L33;
     */
    /* JADX WARN: Code restructure failed: missing block: B:57:0x00db, code lost:
    
        if (rd7.w1(r14.U).d4.getBoolean(java.util.Calendar.getInstance().get(1) + "show_gift_for_" + r14.H3.a(), true) == false) goto L37;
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
        ave aveVar;
        yh5 yh5Var;
        x8d x8dVar = getParentFragment() == null ? null : getParentFragment().z8;
        x8d c2 = rd7.w1(this.U).c2(yhf.h(this.U).e());
        w8d l = getParentFragment() == null ? null : getParentFragment().l();
        byte b = 1;
        if (!rd7.w1(this.U).S3() && getParentFragment() != null && l != null) {
            boolean z3 = i21.a;
            if ((!hif.D(l) || (c2 != null && c2.display_gifts_button)) && !hif.v(l) && !rd7.O2(l) && x8dVar != null) {
                if (!l.premium && rd7.w1(this.U).r4.U0.f && rd7.w1(this.U).r4.T0.f) {
                }
                if (el0.d(x8dVar.birthday)) {
                }
                if (!x8dVar.display_gifts_button) {
                    if (c2 != null) {
                    }
                }
                csb csbVar = x8dVar.disallowed_stargifts;
                if (csbVar != null) {
                    if (csbVar.disallow_premium_gifts) {
                        if (csbVar.disallow_limited_stargifts) {
                            if (csbVar.disallow_unlimited_stargifts) {
                            }
                        }
                    }
                }
                ku1 ku1Var = this.H3;
                if (ku1Var != null && ku1Var.k4 == 0) {
                    z2 = true;
                    if (!z2 && (yh5Var = this.P) != null) {
                        yh5Var.f(true);
                    }
                    if (z2 && this.C2 == null) {
                        return;
                    }
                    aveVar = this.N4;
                    if (this.C2 == null && this.H3 != null) {
                        jw1 jw1Var = new jw1(this, getContext(), b);
                        this.C2 = jw1Var;
                        jw1Var.setImageResource(R.drawable.msg_input_gift);
                        fwe.s(this.C2, eve.Fl, aveVar, PorterDuff.Mode.MULTIPLY);
                        this.C2.setVisibility(8);
                        this.C2.setContentDescription(md6.M0(2131749369, null));
                        this.C2.setScaleType(ImageView.ScaleType.CENTER);
                        jw1 jw1Var2 = this.C2;
                        int i = eve.c6;
                        fwe.R(jw1Var2, eve.d0(M0(i), 1, -1), null, fwe.M(i), aveVar);
                        this.h2.addView(this.C2, 0, f2i.e(44, 44, 21));
                        this.C2.setOnClickListener(new fv1(this, (byte) 20));
                    }
                    pm.X3(this.C2, z2, 1.0f, true, 1.0f, z, new zu1(this, (byte) 13));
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
            yh5Var.f(true);
        }
        if (z2) {
        }
        aveVar = this.N4;
        if (this.C2 == null) {
            jw1 jw1Var3 = new jw1(this, getContext(), b);
            this.C2 = jw1Var3;
            jw1Var3.setImageResource(R.drawable.msg_input_gift);
            fwe.s(this.C2, eve.Fl, aveVar, PorterDuff.Mode.MULTIPLY);
            this.C2.setVisibility(8);
            this.C2.setContentDescription(md6.M0(2131749369, null));
            this.C2.setScaleType(ImageView.ScaleType.CENTER);
            jw1 jw1Var22 = this.C2;
            int i2 = eve.c6;
            fwe.R(jw1Var22, eve.d0(M0(i2), 1, -1), null, fwe.M(i2), aveVar);
            this.h2.addView(this.C2, 0, f2i.e(44, 44, 21));
            this.C2.setOnClickListener(new fv1(this, (byte) 20));
        }
        pm.X3(this.C2, z2, 1.0f, true, 1.0f, z, new zu1(this, (byte) 13));
        if (z2) {
        }
    }

    public final void J() {
        hx1 hx1Var = this.I0;
        boolean z = ((hx1Var != null && !TextUtils.isEmpty(hx1Var.getText())) || this.r3 || this.c4 || a1()) ? false : true;
        if (z) {
            Y();
        }
        pq0 pq0Var = this.p0;
        if (pq0Var != null) {
            boolean z2 = pq0Var.f;
            if (z2 != z) {
                pq0Var.f = z;
                pq0Var.requestLayout();
                pq0Var.invalidate();
            }
            if (z2 != this.p0.f) {
                hw1 hw1Var = this.U0;
                Float valueOf = Float.valueOf(hw1Var.getX());
                HashMap hashMap = this.F0;
                hashMap.put(hw1Var, valueOf);
                hx1 hx1Var2 = this.I0;
                if (hx1Var2 != null) {
                    hashMap.put(hx1Var2, Float.valueOf(hx1Var2.getX()));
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

    public final void J1(prc prcVar) {
        ku1 ku1Var = this.H3;
        if (ku1Var != null) {
            ut6.e0(this.U).W1(ku1Var.a(), ku1Var.U5(ku1Var.K5), "", null, null, null, null, 0L, false, false, prcVar);
        }
        setRichDraftPreview(prcVar);
    }

    public final void J2() {
        hx1 hx1Var = this.I0;
        if (hx1Var != null) {
            hx1Var.setTranslationX(this.L + this.K);
        }
    }

    @Override // s84
    public final void K(int i, float f, float f2, t84 t84Var) {
        fw1 fw1Var;
        float f3 = 0.0f;
        if (i == 0) {
            cxf cxfVar = this.V1;
            if (cxfVar != null) {
                cxfVar.setVisibleHeight(f);
            }
            if (this.G2 != null) {
                if (this.M1 && this.d6 && (fw1Var = this.i1) != null && fw1Var.getVisibility() == 0) {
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
                w3a w3aVar = this.M0;
                w3aVar.setAlpha(f);
                w3aVar.setScaleX(pm.V1(0.5f, 1.0f, f));
                w3aVar.setScaleY(pm.V1(0.5f, 1.0f, f));
                w3aVar.setVisibility(f <= 0.0f ? 4 : 0);
            } else if (i == 3) {
                float V1 = pm.V1(1.0f, 0.79f, f);
                fw1 fw1Var2 = this.s2;
                fw1Var2.setScaleX(V1);
                fw1Var2.setScaleY(pm.V1(1.0f, 0.79f, f));
                float V12 = pm.V1(0.79f, 1.0f, f);
                ImageView imageView = this.t2;
                imageView.setScaleX(V12);
                imageView.setScaleY(pm.V1(0.79f, 1.0f, f));
                imageView.setVisibility(f <= 0.0f ? 8 : 0);
                imageView.setAlpha(f);
                qw1 qw1Var = this.N0;
                if (qw1Var != null) {
                    qw1Var.setSameWidthFactor(f);
                }
            }
        }
        invalidate();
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
        lw3.m(spannableStringBuilder2, this.I0.getPaint().getFontMetricsInt(), false, null, 0);
        pn[] pnVarArr = (pn[]) spannableStringBuilder2.getSpans(0, spannableStringBuilder2.length(), pn.class);
        if (pnVarArr != null) {
            for (pn pnVar : pnVarArr) {
                pnVar.applyFontMetrics(this.I0.getPaint().getFontMetricsInt(), en.f());
            }
        }
        d39.c(spannableStringBuilder2);
        V();
        setFieldText(spannableStringBuilder2);
        M1(z, i, i2, 0L, true);
    }

    public final void K2(jlb jlbVar, x8d x8dVar) {
        ay1 ay1Var;
        this.E0 = false;
        boolean z = true;
        this.b = true;
        this.D0 = true;
        this.B0 = true;
        this.C0 = true;
        if (jlbVar != null) {
            this.e1 = (lc2.v(jlbVar) || (lc2.s(jlbVar) && this.W2)) ? false : true;
            this.b = lc2.t(jlbVar);
            boolean q = lc2.q(jlbVar);
            this.D0 = q;
            boolean z2 = (this.b || q) ? false : true;
            this.E0 = z2;
            this.n = z2 ? 0.5f : 1.0f;
            F2();
            if (!this.E0 && (ay1Var = this.Y0) != null) {
                ay1Var.I(-this.I3, !this.D0, !this.b);
            }
            this.B0 = lc2.s(jlbVar);
            this.C0 = lc2.v(jlbVar);
        } else if (x8dVar != null) {
            this.e1 = x8dVar.voice_messages_forbidden;
            this.O = x8dVar;
        }
        if (jlbVar != null || x8dVar != null) {
            this.q1 = this.e1;
            this.n1 = jlbVar != null ? !lc2.v(jlbVar) : x8dVar.voice_messages_forbidden;
            this.r1 = jlbVar != null && lc2.s(jlbVar) && this.W2;
        }
        boolean z3 = this.n1 && this.D0 && !this.o9 && wth.a(getContext());
        this.o1 = z3;
        this.e1 = this.q1 && !z3;
        o0();
        if (this.n1 && !this.p1) {
            this.p1 = true;
            DictationAsr.p(this.t1);
            if (!eo3.i()) {
                eo3.l();
            }
        }
        float f = this.e1 ? 0.5f : 1.0f;
        a aVar = this.d1;
        aVar.setAlpha(f);
        aVar.invalidate();
        PorterDuffColorFilter porterDuffColorFilter = new PorterDuffColorFilter(this.e1 ? M0(eve.Fl) : -1, PorterDuff.Mode.SRC_IN);
        ow1 ow1Var = this.f1;
        ow1Var.setColorFilter(porterDuffColorFilter);
        ow1Var.invalidate();
        G2(false);
        boolean z4 = this.g1;
        if (!this.B0 && z4) {
            z4 = false;
        }
        if (this.o1 && this.r1) {
            z4 = rd7.g1().getBoolean("currentModeVideo", false);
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
        ny1 ny1Var = this.d2;
        if (ny1Var != null) {
            ny1Var.e(m0());
        }
        ow1Var.invalidate();
    }

    public final void L() {
        ku1 ku1Var = this.H3;
        if (ku1Var == null) {
            return;
        }
        K2(ku1Var.e, ku1Var.z8);
    }

    public final boolean L0(float[] fArr) {
        qw1 qw1Var = this.N0;
        if (qw1Var != null && qw1Var.s0) {
            int[] iArr = new int[2];
            qw1Var.getLocationInWindow(iArr);
            iArr[0] = iArr[0] - Math.round(qw1Var.getTranslationX());
            iArr[1] = iArr[1] - Math.round(qw1Var.getTranslationY());
            View rootView = qw1Var.getRootView();
            if (rootView == null || rootView.getWidth() <= 0 || ((iArr[0] + qw1Var.n0) - qw1Var.p0 <= rootView.getWidth() && iArr[0] + qw1Var.n0 + qw1Var.p0 >= 0.0f)) {
                fArr[0] = iArr[0] + qw1Var.n0;
                fArr[1] = iArr[1] + qw1Var.o0;
                fArr[2] = qw1Var.p0;
                fArr[3] = r4 + qw1Var.q0;
                fArr[4] = r0 + qw1Var.r0;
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
        on3 on3Var = this.m1;
        byte b2 = 0;
        if (on3Var != null && on3Var.r == 4) {
            return false;
        }
        boolean z = this.E6;
        ku1 ku1Var = this.H3;
        if (!z) {
            if (this.D6) {
                return true;
            }
            if (this.I0 != null && this.R2 == null && !this.v2 && !f() && ((ku1Var == null || !ku1Var.B()) && (b = qd.b(this.U, m())) != null)) {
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
                    de2 de2Var = new de2((Object) this, (Object) obj, (byte) 9);
                    h1d h1dVar = new h1d();
                    CharSequence[] charSequenceArr = {spannableStringBuilder};
                    h1dVar.entities = ut6.e0(i).Z(charSequenceArr, true, true);
                    CharSequence charSequence = charSequenceArr[0];
                    h1dVar.text = charSequence != null ? charSequence.toString() : "";
                    y7e y7eVar = new y7e();
                    y7eVar.text = h1dVar;
                    y7eVar.proofread = b.a;
                    y7eVar.emojify = b.b;
                    y7eVar.translate_to_lang = b.c;
                    qxb qxbVar = b.d;
                    if (!(qxbVar instanceof txb)) {
                        qxbVar = qd.d(qxbVar);
                    }
                    y7eVar.tone = qxbVar;
                    this.C6 = ConnectionsManager.getInstance(i).sendRequestTyped(y7eVar, new mc(b2), new d(de2Var, (byte) 8));
                    return true;
                }
            }
        }
        boolean z2 = this.v2;
        ave aveVar = this.N4;
        if (z2 && !yhf.h(this.U).p()) {
            ch9.z0(aveVar, getContext(), new tv1(this, (byte) 18), new tv1(this, (byte) 19));
            return true;
        }
        if (!f()) {
            return M1(true, 0, 0, 0L, true);
        }
        sk.I(this.G3, ku1Var.a(), new uw1(this, (byte) 3), aveVar);
        return true;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v102, types: [android.view.View, c6] */
    /* JADX WARN: Type inference failed for: r0v103, types: [android.view.View, org.telegram.ui.Components.ChatActivityEnterView$RecordCircle] */
    /* JADX WARN: Type inference failed for: r0v104, types: [android.view.View, org.telegram.ui.Components.l] */
    /* JADX WARN: Type inference failed for: r0v116, types: [org.telegram.ui.Components.ChatActivityEnterView$RecordCircle] */
    /* JADX WARN: Type inference failed for: r0v144, types: [jc1] */
    /* JADX WARN: Type inference failed for: r0v22, types: [jz1] */
    /* JADX WARN: Type inference failed for: r0v96, types: [ay1, d24] */
    /* JADX WARN: Type inference failed for: r0v99, types: [iy1] */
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
    /* JADX WARN: Type inference failed for: r3v28, types: [jz1] */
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
        ry1 ry1Var;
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
        uy1 uy1Var = uy1.a;
        uy1 uy1Var2 = uy1.b;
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
                ut6 e0 = ut6.e0(this.U);
                long j2 = this.I3;
                ku1 ku1Var = this.H3;
                e0.i2(j2, (ku1Var == null || !ku1Var.B4) ? 0L : ku1Var.b(), this.S);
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
                xc4.f(e);
            }
            pm.h2(this.G3);
            ?? r02 = this.R3;
            if (r02 != 0) {
                r02.r0(r14);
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
            ny1 ny1Var = this.d2;
            if (ny1Var != null) {
                ny1Var.d();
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
            ny1 ny1Var2 = this.d2;
            if (ny1Var2 != null) {
                ny1Var2.e(m0());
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
            hw1 hw1Var = this.U0;
            ew1 ew1Var = this.Q4;
            float[] fArr = new float[i4];
            fArr[r14] = 0.0f;
            ObjectAnimator ofFloat = ObjectAnimator.ofFloat(hw1Var, ew1Var, fArr);
            hw1 hw1Var2 = this.U0;
            ew1 ew1Var2 = this.S4;
            float[] fArr2 = new float[i4];
            fArr2[r14] = 0.0f;
            ObjectAnimator ofFloat2 = ObjectAnimator.ofFloat(hw1Var2, ew1Var2, fArr2);
            ny1 ny1Var3 = this.d2;
            float[] fArr3 = new float[i4];
            fArr3[r14] = 1.0f;
            ObjectAnimator ofFloat3 = ObjectAnimator.ofFloat(ny1Var3, (Property<ny1, Float>) property4, fArr3);
            ny1 ny1Var4 = this.d2;
            float[] fArr4 = new float[i4];
            fArr4[r14] = 1.0f;
            ObjectAnimator ofFloat4 = ObjectAnimator.ofFloat(ny1Var4, (Property<ny1, Float>) property3, fArr4);
            ry1 ry1Var2 = this.c1;
            boolean z10 = r14;
            float[] fArr5 = new float[i4];
            fArr5[z10 ? 1 : 0] = 0.0f;
            ObjectAnimator ofFloat5 = ObjectAnimator.ofFloat(ry1Var2, (Property<ry1, Float>) property, fArr5);
            ry1 ry1Var3 = this.c1;
            float[] fArr6 = new float[i4];
            fArr6[z10 ? 1 : 0] = 1.0f;
            ObjectAnimator ofFloat6 = ObjectAnimator.ofFloat(ry1Var3, (Property<ry1, Float>) property2, fArr6);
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
            pq0 pq0Var = this.p0;
            if (pq0Var != null) {
                float[] fArr11 = new float[i4];
                fArr11[z10 ? 1 : 0] = f4;
                ObjectAnimator ofFloat11 = ObjectAnimator.ofFloat(pq0Var, (Property<pq0, Float>) property4, fArr11);
                pq0 pq0Var2 = this.p0;
                float[] fArr12 = new float[i4];
                fArr12[z10 ? 1 : 0] = f4;
                ObjectAnimator ofFloat12 = ObjectAnimator.ofFloat(pq0Var2, (Property<pq0, Float>) property3, fArr12);
                pq0 pq0Var3 = this.p0;
                float[] fArr13 = new float[i4];
                fArr13[z10 ? 1 : 0] = f4;
                ObjectAnimator ofFloat13 = ObjectAnimator.ofFloat(pq0Var3, (Property<pq0, Float>) property2, fArr13);
                Animator[] animatorArr6 = new Animator[3];
                animatorArr6[z10 ? 1 : 0] = ofFloat11;
                animatorArr6[i4] = ofFloat12;
                animatorArr6[i2] = ofFloat13;
                animatorSet3.playTogether(animatorArr6);
            }
            AnimatorSet animatorSet4 = new AnimatorSet();
            hx1 hx1Var = this.I0;
            float[] fArr14 = new float[i4];
            fArr14[z10 ? 1 : 0] = m0() ? 1.0f : 0.0f;
            ObjectAnimator ofFloat14 = ObjectAnimator.ofFloat(hx1Var, (Property<hx1, Float>) property2, fArr14);
            fw1 fw1Var = this.i1;
            float[] fArr15 = new float[i4];
            fArr15[z10 ? 1 : 0] = 1.0f;
            ObjectAnimator ofFloat15 = ObjectAnimator.ofFloat(fw1Var, (Property<fw1, Float>) property2, fArr15);
            Animator[] animatorArr7 = new Animator[i2];
            animatorArr7[z10 ? 1 : 0] = ofFloat14;
            animatorArr7[i4] = ofFloat15;
            animatorSet4.playTogether(animatorArr7);
            if (!m0()) {
                hx1 hx1Var2 = this.I0;
                ew1 ew1Var3 = this.U4;
                float[] fArr16 = new float[i4];
                fArr16[z10 ? 1 : 0] = pm.M(20.0f);
                ObjectAnimator ofFloat16 = ObjectAnimator.ofFloat(hx1Var2, ew1Var3, fArr16);
                Animator[] animatorArr8 = new Animator[i4];
                animatorArr8[z10 ? 1 : 0] = ofFloat16;
                animatorSet4.playTogether(animatorArr8);
            }
            if (r5 != false) {
                w69 w69Var = this.l1;
                float[] fArr17 = new float[i4];
                fArr17[z10 ? 1 : 0] = 0.0f;
                ObjectAnimator ofFloat17 = ObjectAnimator.ofFloat(w69Var, (Property<w69, Float>) property2, fArr17);
                Animator[] animatorArr9 = new Animator[i4];
                animatorArr9[z10 ? 1 : 0] = ofFloat17;
                animatorSet4.playTogether(animatorArr9);
                p39 p39Var = this.k1;
                float[] fArr18 = new float[i4];
                fArr18[z10 ? 1 : 0] = 0.0f;
                ObjectAnimator ofFloat18 = ObjectAnimator.ofFloat(p39Var, (Property<p39, Float>) property2, fArr18);
                Animator[] animatorArr10 = new Animator[i4];
                animatorArr10[z10 ? 1 : 0] = ofFloat18;
                animatorSet4.playTogether(animatorArr10);
                p39 p39Var2 = this.k1;
                float[] fArr19 = new float[i4];
                fArr19[z10 ? 1 : 0] = 0.0f;
                ObjectAnimator ofFloat19 = ObjectAnimator.ofFloat(p39Var2, (Property<p39, Float>) property3, fArr19);
                Animator[] animatorArr11 = new Animator[i4];
                animatorArr11[z10 ? 1 : 0] = ofFloat19;
                animatorSet4.playTogether(animatorArr11);
                p39 p39Var3 = this.k1;
                float[] fArr20 = new float[i4];
                fArr20[z10 ? 1 : 0] = 0.0f;
                ObjectAnimator ofFloat20 = ObjectAnimator.ofFloat(p39Var3, (Property<p39, Float>) property4, fArr20);
                Animator[] animatorArr12 = new Animator[i4];
                animatorArr12[z10 ? 1 : 0] = ofFloat20;
                animatorSet4.playTogether(animatorArr12);
                boolean q3 = q3();
                tw1 tw1Var = this.j1;
                if (q3) {
                    tw1Var.animate().cancel();
                    this.j1.animate().alpha(0.0f).setStartDelay(0L).setDuration(90L).setInterpolator(q33.g).start();
                } else {
                    float[] fArr21 = new float[i4];
                    fArr21[z10 ? 1 : 0] = 0.0f;
                    ObjectAnimator ofFloat21 = ObjectAnimator.ofFloat(tw1Var, (Property<tw1, Float>) property2, fArr21);
                    Animator[] animatorArr13 = new Animator[i4];
                    animatorArr13[z10 ? 1 : 0] = ofFloat21;
                    animatorSet4.playTogether(animatorArr13);
                }
            }
            if (this.B2 != null) {
                ValueAnimator o = o(pm.M(30.0f));
                rw1 rw1Var = this.B2;
                float[] fArr22 = new float[i4];
                fArr22[z10 ? 1 : 0] = 0.0f;
                ObjectAnimator ofFloat22 = ObjectAnimator.ofFloat(rw1Var, (Property<rw1, Float>) property2, fArr22);
                Animator[] animatorArr14 = new Animator[2];
                animatorArr14[z10 ? 1 : 0] = o;
                animatorArr14[i4] = ofFloat22;
                animatorSet4.playTogether(animatorArr14);
            }
            rve rveVar = this.h2;
            if (rveVar != null) {
                ew1 ew1Var4 = this.T4;
                float[] fArr23 = new float[i4];
                fArr23[z10 ? 1 : 0] = pm.M(30.0f);
                ObjectAnimator ofFloat23 = ObjectAnimator.ofFloat(rveVar, ew1Var4, fArr23);
                rve rveVar2 = this.h2;
                ew1 ew1Var5 = this.R4;
                float[] fArr24 = new float[i4];
                fArr24[z10 ? 1 : 0] = 0.0f;
                ObjectAnimator ofFloat24 = ObjectAnimator.ofFloat(rveVar2, ew1Var5, fArr24);
                Animator[] animatorArr15 = new Animator[2];
                animatorArr15[z10 ? 1 : 0] = ofFloat23;
                animatorArr15[i4] = ofFloat24;
                animatorSet4.playTogether(animatorArr15);
                ViewPropertyAnimator viewPropertyAnimator = this.i2;
                if (viewPropertyAnimator != null) {
                    viewPropertyAnimator.cancel();
                    this.i2 = null;
                }
                jw1 jw1Var = this.j2;
                this.n2 = 0.0f;
                float[] fArr25 = new float[i4];
                fArr25[z10 ? 1 : 0] = 0.0f;
                ObjectAnimator ofFloat25 = ObjectAnimator.ofFloat(jw1Var, (Property<jw1, Float>) property2, fArr25);
                jw1 jw1Var2 = this.j2;
                float[] fArr26 = new float[i4];
                fArr26[z10 ? 1 : 0] = 0.5f;
                ObjectAnimator ofFloat26 = ObjectAnimator.ofFloat(jw1Var2, (Property<jw1, Float>) property3, fArr26);
                jw1 jw1Var3 = this.j2;
                float[] fArr27 = new float[i4];
                fArr27[z10 ? 1 : 0] = 0.5f;
                ObjectAnimator ofFloat27 = ObjectAnimator.ofFloat(jw1Var3, (Property<jw1, Float>) property4, fArr27);
                Animator[] animatorArr16 = new Animator[3];
                animatorArr16[z10 ? 1 : 0] = ofFloat25;
                animatorArr16[i4] = ofFloat26;
                animatorArr16[2] = ofFloat27;
                animatorSet4.playTogether(animatorArr16);
            }
            jz1 jz1Var = this.e9;
            if (jz1Var != null) {
                jz1Var.e(z10 ? 1 : 0, z10, i4);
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
                    xc4.f(e2);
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
            ay1 ay1Var = this.Y0;
            if (ay1Var != null) {
                ay1Var.setEnabled(i4);
            }
            AnimatorSet animatorSet7 = this.l3;
            if (animatorSet7 != null) {
                z2 = animatorSet7.isRunning();
                ow1 ow1Var = this.f1;
                if (ow1Var != null) {
                    ow1Var.setScaleX(1.0f);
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
            hx1 hx1Var3 = this.I0;
            if (hx1Var3 != null) {
                hx1Var3.setVisibility(0);
            }
            this.l3 = new AnimatorSet();
            if (z2 || i == i3) {
                float f5 = 0.5f;
                ow1 ow1Var2 = this.f1;
                if (ow1Var2 != null) {
                    ow1Var2.setVisibility(0);
                }
                AnimatorSet animatorSet9 = this.l3;
                ObjectAnimator ofFloat28 = ObjectAnimator.ofFloat(this.U0, this.Q4, 1.0f);
                hw1 hw1Var3 = this.U0;
                ew1 ew1Var6 = this.S4;
                if (!this.E0) {
                    f5 = 1.0f;
                }
                animatorSet9.playTogether(ofFloat28, ObjectAnimator.ofFloat(hw1Var3, ew1Var6, f5), ObjectAnimator.ofFloat(this.d2, (Property<ny1, Float>) property4, 0.0f), ObjectAnimator.ofFloat(this.d2, (Property<ny1, Float>) property3, 0.0f), ObjectAnimator.ofFloat(this.F2, this.m4, 0.0f), ObjectAnimator.ofFloat(this.F2, this.n4, 0.0f), ObjectAnimator.ofFloat(this.d1, (Property<a, Float>) property2, 1.0f), ObjectAnimator.ofFloat(this.c1, (Property<ry1, Float>) property2, 0.0f), ObjectAnimator.ofFloat(this.d1, (Property<a, Float>) property2, 1.0f), ObjectAnimator.ofFloat(this.I0, (Property<hx1, Float>) property2, 1.0f), ObjectAnimator.ofFloat(this.I0, this.U4, 0.0f), ObjectAnimator.ofFloat(this, "slideToCancelProgress", 1.0f));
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
                pq0 pq0Var4 = this.p0;
                if (pq0Var4 != null) {
                    AnimatorSet animatorSet10 = this.l3;
                    float[] fArr30 = new float[i5];
                    f = 1.0f;
                    fArr30[c] = 1.0f;
                    ObjectAnimator ofFloat29 = ObjectAnimator.ofFloat(pq0Var4, (Property<pq0, Float>) property4, fArr30);
                    pq0 pq0Var5 = this.p0;
                    float[] fArr31 = new float[i5];
                    fArr31[c] = 1.0f;
                    ObjectAnimator ofFloat30 = ObjectAnimator.ofFloat(pq0Var5, (Property<pq0, Float>) property3, fArr31);
                    pq0 pq0Var6 = this.p0;
                    float[] fArr32 = new float[i5];
                    fArr32[c] = 1.0f;
                    ObjectAnimator ofFloat31 = ObjectAnimator.ofFloat(pq0Var6, (Property<pq0, Float>) property2, fArr32);
                    Animator[] animatorArr19 = new Animator[3];
                    animatorArr19[c] = ofFloat29;
                    animatorArr19[i5] = ofFloat30;
                    animatorArr19[2] = ofFloat31;
                    animatorSet10.playTogether(animatorArr19);
                } else {
                    f = 1.0f;
                }
                ow1 ow1Var3 = this.f1;
                if (ow1Var3 != null) {
                    ow1Var3.setScaleX(f);
                    this.f1.setScaleY(f);
                    i6 = 1;
                    this.l3.playTogether(ObjectAnimator.ofFloat(this.d1, (Property<a, Float>) property2, f));
                    this.f1.j(this.g1 ? uy1Var2 : uy1Var, true);
                } else {
                    i6 = 1;
                }
                if (this.B2 != null) {
                    AnimatorSet animatorSet11 = this.l3;
                    ValueAnimator o2 = o(0.0f);
                    rw1 rw1Var2 = this.B2;
                    float[] fArr33 = new float[i6];
                    fArr33[0] = 1.0f;
                    ObjectAnimator ofFloat32 = ObjectAnimator.ofFloat(rw1Var2, (Property<rw1, Float>) property2, fArr33);
                    Animator[] animatorArr20 = new Animator[2];
                    animatorArr20[0] = o2;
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
                    jw1 jw1Var4 = this.j2;
                    this.n2 = 1.0f;
                    animatorSet12.playTogether(ObjectAnimator.ofFloat(jw1Var4, (Property<jw1, Float>) property2, 1.0f), ObjectAnimator.ofFloat(this.j2, (Property<jw1, Float>) property3, 1.0f), ObjectAnimator.ofFloat(this.j2, (Property<jw1, Float>) property4, 1.0f));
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
                    h0();
                    t(z);
                    SlideTextView slideTextView5 = this.c2;
                    if (slideTextView5 != null) {
                        slideTextView5.setEnabled(false);
                    }
                    if (this.g1) {
                        w69 w69Var2 = this.l1;
                        if (w69Var2 != null) {
                            w69Var2.setVisibility(8);
                        }
                        fw1 fw1Var2 = this.i1;
                        if (fw1Var2 != null) {
                            fw1Var2.setAlpha(1.0f);
                            this.i1.setVisibility(0);
                        }
                        p39 p39Var4 = this.k1;
                        if (p39Var4 != null) {
                            p39Var4.setProgress(0.0f);
                            this.k1.i();
                        }
                        f3 = 1.0f;
                    } else {
                        tw1 tw1Var2 = this.j1;
                        if (tw1Var2 != null) {
                            tw1Var2.setVisibility(8);
                            e1();
                        }
                        fw1 fw1Var3 = this.i1;
                        if (fw1Var3 != null) {
                            i12 = 0;
                            fw1Var3.setVisibility(0);
                            f3 = 1.0f;
                            this.i1.setAlpha(1.0f);
                        } else {
                            f3 = 1.0f;
                            i12 = 0;
                        }
                        w69 w69Var3 = this.l1;
                        if (w69Var3 != null) {
                            w69Var3.setVisibility(i12);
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
                    p39 p39Var5 = this.k1;
                    if (p39Var5 != null) {
                        p39Var5.setAlpha(0.0f);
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
                        FrameLayout.LayoutParams layoutParams2 = new FrameLayout.LayoutParams(viewGroup.getMeasuredWidth() - (this.R2 == null ? b50.d(44.0f, this.N0.l(), 0) : 0), pm.M(44.0f));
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
                        ofFloat33.addUpdateListener(new zu1(this, (byte) 15));
                        ofFloat33.addListener(new i(this));
                        ofFloat33.setDuration(this.g1 ? 490L : this.M1 ? 560L : 580L);
                        if (this.M1 && !this.g1) {
                            ofFloat33.setInterpolator(new LinearInterpolator());
                        }
                        AnimatorSet animatorSet14 = new AnimatorSet();
                        ny1 ny1Var5 = this.d2;
                        float[] fArr34 = new float[i4];
                        fArr34[0] = 0.0f;
                        ObjectAnimator ofFloat34 = ObjectAnimator.ofFloat(ny1Var5, (Property<ny1, Float>) property4, fArr34);
                        ny1 ny1Var6 = this.d2;
                        float[] fArr35 = new float[i4];
                        fArr35[0] = 0.0f;
                        ObjectAnimator ofFloat35 = ObjectAnimator.ofFloat(ny1Var6, (Property<ny1, Float>) property3, fArr35);
                        ry1 ry1Var4 = this.c1;
                        float[] fArr36 = new float[i4];
                        fArr36[0] = 0.0f;
                        ObjectAnimator ofFloat36 = ObjectAnimator.ofFloat(ry1Var4, (Property<ry1, Float>) property2, fArr36);
                        ObjectAnimator ofFloat37 = ObjectAnimator.ofFloat(this.c1, (Property<ry1, Float>) property, -pm.M(20.0f));
                        ObjectAnimator ofFloat38 = ObjectAnimator.ofFloat(this.c2, (Property<SlideTextView, Float>) property2, 0.0f);
                        ObjectAnimator ofFloat39 = ObjectAnimator.ofFloat(this.k1, (Property<p39, Float>) property2, 1.0f);
                        ObjectAnimator ofFloat40 = ObjectAnimator.ofFloat(this.k1, (Property<p39, Float>) property4, 1.0f);
                        ObjectAnimator ofFloat41 = ObjectAnimator.ofFloat(this.k1, (Property<p39, Float>) property3, 1.0f);
                        ObjectAnimator ofFloat42 = ObjectAnimator.ofFloat(this.U0, this.Q4, 0.0f);
                        ObjectAnimator ofFloat43 = ObjectAnimator.ofFloat(this.U0, this.S4, 0.0f);
                        ObjectAnimator ofFloat44 = ObjectAnimator.ofFloat(this.I0, (Property<hx1, Float>) property2, 0.0f);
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
                            this.f1.j(this.g1 ? uy1Var2 : uy1Var, true);
                        } else {
                            i13 = 1;
                        }
                        pq0 pq0Var7 = this.p0;
                        if (pq0Var7 != null) {
                            float[] fArr37 = new float[i13];
                            fArr37[0] = 0.0f;
                            ObjectAnimator ofFloat45 = ObjectAnimator.ofFloat(pq0Var7, (Property<pq0, Float>) property2, fArr37);
                            pq0 pq0Var8 = this.p0;
                            float[] fArr38 = new float[i13];
                            fArr38[0] = 0.0f;
                            ObjectAnimator ofFloat46 = ObjectAnimator.ofFloat(pq0Var8, (Property<pq0, Float>) property3, fArr38);
                            pq0 pq0Var9 = this.p0;
                            float[] fArr39 = new float[i13];
                            fArr39[0] = 0.0f;
                            ObjectAnimator ofFloat47 = ObjectAnimator.ofFloat(pq0Var9, (Property<pq0, Float>) property4, fArr39);
                            Animator[] animatorArr22 = new Animator[3];
                            animatorArr22[0] = ofFloat45;
                            animatorArr22[i13] = ofFloat46;
                            animatorArr22[2] = ofFloat47;
                            animatorSet14.playTogether(animatorArr22);
                        }
                        animatorSet14.addListener(new dw1(this, (byte) 11));
                        boolean z11 = this.M1 && !this.g1;
                        animatorSet14.setDuration(z11 ? 120L : 150L);
                        animatorSet14.setStartDelay(z11 ? 0L : 150L);
                        if (this.g1) {
                            this.j1.animate().cancel();
                            this.j1.setAlpha(0.0f);
                            animatorSet13.playTogether(ObjectAnimator.ofFloat(this.j1, (Property<tw1, Float>) property2, 1.0f));
                            animatorSet13.setDuration(q3() ? 220L : 150L);
                            animatorSet13.setStartDelay(q3() ? 120L : 430L);
                        }
                        this.l3.playTogether(animatorSet14, ofFloat33, animatorSet13);
                        this.l3.addListener(new k8(this, viewGroup, layoutParams, (byte) 4));
                    } else {
                        i0();
                        this.m4.set(this.F2, Float.valueOf(1.0f));
                        this.F2.setTransformToSeekbar(1.0f);
                        if (!this.g1) {
                            float f7 = this.g5;
                            if (f7 != 0.0f && this.l1 != null) {
                                float interpolation = q33.j.getInterpolation(Math.max(0.0f, ((f7 - 0.38f) - 0.25f) / 0.37f));
                                w69 w69Var4 = this.l1;
                                if (this.M1) {
                                    interpolation = 1.0f;
                                }
                                w69Var4.setAlpha(interpolation);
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
                        ow1 ow1Var4 = this.f1;
                        if (ow1Var4 != null) {
                            ow1Var4.j(this.g1 ? uy1Var2 : uy1Var, z);
                            this.d1.setAlpha(1.0f);
                            this.d1.setScaleX(1.0f);
                            this.d1.setScaleY(1.0f);
                        }
                        pq0 pq0Var10 = this.p0;
                        if (pq0Var10 != null) {
                            pq0Var10.setAlpha(0.0f);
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
                    ow1 ow1Var5 = this.f1;
                    if (ow1Var5 != null) {
                        ow1Var5.setVisibility(0);
                    }
                    this.c3 = true;
                    e1();
                    ValueAnimator g0 = g0();
                    if (g0 != null) {
                        pm.i3(new tv1(this, (byte) 23), 80L);
                    }
                    AnimatorSet animatorSet15 = new AnimatorSet();
                    if (g0 == null) {
                        c2 = 0;
                        i7 = 1;
                        animatorSet15.playTogether(ObjectAnimator.ofFloat(this.U0, this.Q4, 1.0f), ObjectAnimator.ofFloat(this.U0, this.S4, this.E0 ? 0.5f : 1.0f), ObjectAnimator.ofFloat(this.d2, (Property<ny1, Float>) property4, 0.0f), ObjectAnimator.ofFloat(this.d2, (Property<ny1, Float>) property3, 0.0f));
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
                        ofFloat48.setInterpolator(q33.g);
                        AnimatorSet animatorSet16 = this.l3;
                        Animator[] animatorArr23 = new Animator[i14];
                        animatorArr23[c2] = ofFloat48;
                        animatorSet16.playTogether(animatorArr23);
                        this.G2.h();
                    }
                    pq0 pq0Var11 = this.p0;
                    if (pq0Var11 != null) {
                        float[] fArr41 = new float[i14];
                        fArr41[c2] = 1.0f;
                        ObjectAnimator ofFloat49 = ObjectAnimator.ofFloat(pq0Var11, (Property<pq0, Float>) property4, fArr41);
                        pq0 pq0Var12 = this.p0;
                        float[] fArr42 = new float[i14];
                        fArr42[c2] = 1.0f;
                        ObjectAnimator ofFloat50 = ObjectAnimator.ofFloat(pq0Var12, (Property<pq0, Float>) property3, fArr42);
                        pq0 pq0Var13 = this.p0;
                        float[] fArr43 = new float[i14];
                        fArr43[c2] = 1.0f;
                        ObjectAnimator ofFloat51 = ObjectAnimator.ofFloat(pq0Var13, (Property<pq0, Float>) property2, fArr43);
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
                        ry1 ry1Var5 = this.c1;
                        float[] fArr45 = new float[i14];
                        fArr45[c2] = 0.0f;
                        ObjectAnimator ofFloat53 = ObjectAnimator.ofFloat(ry1Var5, (Property<ry1, Float>) property2, fArr45);
                        ry1 ry1Var6 = this.c1;
                        float[] fArr46 = new float[i14];
                        fArr46[c2] = -pm.M(20.0f);
                        ObjectAnimator ofFloat54 = ObjectAnimator.ofFloat(ry1Var6, (Property<ry1, Float>) property, fArr46);
                        SlideTextView slideTextView8 = this.c2;
                        float[] fArr47 = new float[i14];
                        fArr47[c2] = 0.0f;
                        ObjectAnimator ofFloat55 = ObjectAnimator.ofFloat(slideTextView8, (Property<SlideTextView, Float>) property2, fArr47);
                        SlideTextView slideTextView9 = this.c2;
                        valueAnimator = g0;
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
                        jw1 jw1Var5 = this.j2;
                        if (jw1Var5 != null && jw1Var5.getVisibility() == 0) {
                            this.j2.setScaleX(0.5f);
                            this.j2.setScaleY(0.5f);
                        }
                        jw1 jw1Var6 = this.p2;
                        if (jw1Var6 != null && jw1Var6.getVisibility() == 0) {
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
                            jw1 jw1Var7 = this.j2;
                            this.n2 = 1.0f;
                            z5 = false;
                            animatorSet15.playTogether(ObjectAnimator.ofFloat(jw1Var7, (Property<jw1, Float>) property2, 1.0f), ObjectAnimator.ofFloat(this.j2, (Property<jw1, Float>) property3, 1.0f), ObjectAnimator.ofFloat(this.j2, (Property<jw1, Float>) property4, 1.0f));
                        } else {
                            i10 = 1;
                            z5 = false;
                        }
                        jz1 jz1Var2 = this.e9;
                        boolean z12 = z5;
                        if (jz1Var2 != null) {
                            jz1Var2.e(z12 ? 1 : 0, z12, i10);
                        }
                        jw1 jw1Var8 = this.p2;
                        if (jw1Var8 != null) {
                            float[] fArr49 = new float[i10];
                            fArr49[z12 ? 1 : 0] = 1.0f;
                            ObjectAnimator ofFloat57 = ObjectAnimator.ofFloat(jw1Var8, (Property<jw1, Float>) property3, fArr49);
                            jw1 jw1Var9 = this.p2;
                            float[] fArr50 = new float[i10];
                            fArr50[z12 ? 1 : 0] = 1.0f;
                            ObjectAnimator ofFloat58 = ObjectAnimator.ofFloat(jw1Var9, (Property<jw1, Float>) property4, fArr50);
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
                            this.f1.j(this.g1 ? uy1Var2 : uy1Var, i10);
                        }
                        rw1 rw1Var3 = this.B2;
                        if (rw1Var3 != null) {
                            float[] fArr54 = new float[i10];
                            fArr54[0] = this.X6 ? 0.0f : 1.0f;
                            ObjectAnimator ofFloat62 = ObjectAnimator.ofFloat(rw1Var3, (Property<rw1, Float>) property2, fArr54);
                            ValueAnimator o3 = o(0.0f);
                            Animator[] animatorArr31 = new Animator[2];
                            animatorArr31[0] = ofFloat62;
                            animatorArr31[i10] = o3;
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
                            jw1 jw1Var10 = this.j2;
                            this.n2 = 1.0f;
                            z4 = false;
                            animatorSet18.playTogether(ObjectAnimator.ofFloat(jw1Var10, (Property<jw1, Float>) property2, 1.0f), ObjectAnimator.ofFloat(this.j2, (Property<jw1, Float>) property3, 1.0f), ObjectAnimator.ofFloat(this.j2, (Property<jw1, Float>) property4, 1.0f));
                        } else {
                            z4 = false;
                            r42 = true;
                        }
                        jz1 jz1Var3 = this.e9;
                        boolean z13 = z4;
                        int i15 = r42;
                        if (jz1Var3 != null) {
                            jz1Var3.e(z13 ? 1 : 0, z13, i15);
                        }
                        rw1 rw1Var4 = this.B2;
                        if (rw1Var4 != null) {
                            float[] fArr55 = new float[i15];
                            fArr55[z13 ? 1 : 0] = this.X6 ? 0.0f : 1.0f;
                            ObjectAnimator ofFloat63 = ObjectAnimator.ofFloat(rw1Var4, (Property<rw1, Float>) property2, fArr55);
                            ValueAnimator o4 = o(0.0f);
                            Animator[] animatorArr32 = new Animator[2];
                            animatorArr32[z13 ? 1 : 0] = ofFloat63;
                            animatorArr32[i15] = o4;
                            animatorSet18.playTogether(animatorArr32);
                        }
                        j = 150;
                        animatorSet18.setDuration(150L);
                        animatorSet18.setStartDelay(110L);
                        animatorSet18.addListener(new dw1(this, (byte) 12));
                        AnimatorSet animatorSet19 = this.l3;
                        Animator[] animatorArr33 = new Animator[i15];
                        animatorArr33[0] = animatorSet18;
                        animatorSet19.playTogether(animatorArr33);
                    }
                    animatorSet15.setDuration(j);
                    animatorSet15.setStartDelay(this.G1 ? 0L : 700L);
                    animatorSet17.setDuration(this.G1 ? 110L : valueAnimator != null ? 140L : 200L);
                    animatorSet17.setStartDelay((this.G1 || valueAnimator != null) ? 0L : 200L);
                    if (valueAnimator == null || (ry1Var = this.c1) == null) {
                        i8 = 1;
                        c3 = 0;
                    } else {
                        ry1Var.animate().cancel();
                        this.c1.setPivotX(0.0f);
                        this.c1.setPivotY(r4.getHeight() / 2.0f);
                        AnimatorSet animatorSet20 = new AnimatorSet();
                        i8 = 1;
                        c3 = 0;
                        ObjectAnimator ofFloat64 = ObjectAnimator.ofFloat(this.c1, (Property<ry1, Float>) property2, 0.0f);
                        ry1 ry1Var7 = this.c1;
                        animatorSet20.playTogether(ofFloat64, ObjectAnimator.ofFloat(ry1Var7, (Property<ry1, Float>) property, ry1Var7.getTranslationX() - pm.M(6.0f)), ObjectAnimator.ofFloat(this.c1, (Property<ry1, Float>) property3, 0.94f), ObjectAnimator.ofFloat(this.c1, (Property<ry1, Float>) property4, 0.94f));
                        animatorSet20.setDuration(140L);
                        animatorSet20.setInterpolator(q33.g);
                        this.l3.playTogether(animatorSet20);
                    }
                    this.K = 0.0f;
                    J2();
                    hx1 hx1Var4 = this.I0;
                    float[] fArr56 = new float[i8];
                    fArr56[c3] = 1.0f;
                    ObjectAnimator ofFloat65 = ObjectAnimator.ofFloat(hx1Var4, (Property<hx1, Float>) property2, fArr56);
                    ofFloat65.setStartDelay(this.G1 ? 110L : this.s == 1.0f ? 300L : 700L);
                    ofFloat65.setDuration(200L);
                    if (valueAnimator != null) {
                        ofFloat65.setStartDelay((long) Math.max(300.0f, this.X5 - 120.0f));
                        ofFloat65.setDuration(320L);
                        ofFloat65.setInterpolator(q33.g);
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
                        duration6.setInterpolator(q33.j);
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
                    ny1 ny1Var7 = this.d2;
                    if (ny1Var7 != null) {
                        if (this.G1) {
                            ny1Var7.setScaleX(0.0f);
                            this.d2.setScaleY(0.0f);
                        } else if (valueAnimator == null) {
                            boolean q32 = q3();
                            ny1 ny1Var8 = this.d2;
                            if (q32) {
                                ny1Var8.c();
                            } else {
                                ny1Var8.b();
                            }
                        }
                    }
                } else {
                    ow1 ow1Var6 = this.f1;
                    if (ow1Var6 != null) {
                        ow1Var6.setVisibility(0);
                    }
                    AnimatorSet animatorSet23 = new AnimatorSet();
                    animatorSet23.playTogether(ObjectAnimator.ofFloat(this.U0, this.Q4, 1.0f), ObjectAnimator.ofFloat(this.U0, this.S4, this.E0 ? 0.5f : 1.0f), ObjectAnimator.ofFloat(this.d2, (Property<ny1, Float>) property4, 0.0f), ObjectAnimator.ofFloat(this.d2, (Property<ny1, Float>) property3, 0.0f), ObjectAnimator.ofFloat(this.d1, (Property<a, Float>) property2, 1.0f));
                    l lVar6 = this.G2;
                    if (lVar6 != null) {
                        animatorSet23.playTogether(ObjectAnimator.ofFloat(lVar6, (Property<l, Float>) property2, 0.0f));
                        this.G2.h();
                    }
                    pq0 pq0Var14 = this.p0;
                    if (pq0Var14 != null) {
                        f2 = 1.0f;
                        animatorSet23.playTogether(ObjectAnimator.ofFloat(pq0Var14, (Property<pq0, Float>) property4, 1.0f), ObjectAnimator.ofFloat(this.p0, (Property<pq0, Float>) property3, 1.0f), ObjectAnimator.ofFloat(this.p0, (Property<pq0, Float>) property2, 1.0f));
                    } else {
                        f2 = 1.0f;
                    }
                    ow1 ow1Var7 = this.f1;
                    if (ow1Var7 != null) {
                        ow1Var7.setScaleX(f2);
                        this.f1.setScaleY(f2);
                        animatorSet23.playTogether(ObjectAnimator.ofFloat(this.d1, (Property<a, Float>) property2, f2));
                        this.f1.j(this.g1 ? uy1Var2 : uy1Var, true);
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
                        jw1 jw1Var11 = this.j2;
                        this.n2 = 1.0f;
                        animatorSet23.playTogether(ObjectAnimator.ofFloat(jw1Var11, (Property<jw1, Float>) property2, 1.0f), ObjectAnimator.ofFloat(this.j2, (Property<jw1, Float>) property3, 1.0f), ObjectAnimator.ofFloat(this.j2, (Property<jw1, Float>) property4, 1.0f));
                    } else {
                        r143 = 0;
                        i11 = 1;
                    }
                    ?? r3 = this.e9;
                    if (r3 != 0) {
                        r3.e(r143, r143, i11);
                    }
                    rw1 rw1Var5 = this.B2;
                    if (rw1Var5 != null) {
                        float[] fArr60 = new float[i11];
                        fArr60[r143] = this.X6 ? 0.0f : 1.0f;
                        ObjectAnimator ofFloat67 = ObjectAnimator.ofFloat(rw1Var5, (Property<rw1, Float>) property2, fArr60);
                        ValueAnimator o5 = o(0.0f);
                        Animator[] animatorArr36 = new Animator[2];
                        animatorArr36[r143] = ofFloat67;
                        animatorArr36[i11] = o5;
                        animatorSet23.playTogether(animatorArr36);
                    }
                    animatorSet23.setDuration(150L);
                    animatorSet23.setStartDelay(200L);
                    AnimatorSet animatorSet24 = new AnimatorSet();
                    ry1 ry1Var8 = this.c1;
                    float[] fArr61 = new float[i11];
                    fArr61[r143] = 0.0f;
                    ObjectAnimator ofFloat68 = ObjectAnimator.ofFloat(ry1Var8, (Property<ry1, Float>) property2, fArr61);
                    ry1 ry1Var9 = this.c1;
                    float[] fArr62 = new float[i11];
                    fArr62[r143] = pm.M(40.0f);
                    ObjectAnimator ofFloat69 = ObjectAnimator.ofFloat(ry1Var9, (Property<ry1, Float>) property, fArr62);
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
                    hx1 hx1Var5 = this.I0;
                    float[] fArr66 = new float[i11];
                    fArr66[r143] = 1.0f;
                    ObjectAnimator ofFloat73 = ObjectAnimator.ofFloat(hx1Var5, (Property<hx1, Float>) property2, fArr66);
                    ofFloat73.setStartDelay(this.s == 1.0f ? 150L : 450L);
                    ofFloat73.setDuration(200L);
                    this.l3.playTogether(animatorSet23, animatorSet24, ofFloat73, ofFloat72);
                }
            }
            this.l3.addListener(new j(this, i));
            this.l3.start();
            ry1 ry1Var10 = this.c1;
            if (ry1Var10 != null) {
                ry1Var10.c();
            }
        }
        this.R3.l();
        P2();
        this.u7 = i;
        u0();
        if (this.o1) {
            H2(this.t7);
        }
    }

    public final void M() {
        ave aveVar;
        BlendMode blendMode;
        int i = Build.VERSION.SDK_INT;
        ArrayList arrayList = this.K8;
        ImageView imageView = this.A2;
        jw1 jw1Var = this.j2;
        hw1 hw1Var = this.U0;
        boolean z = false;
        if (i < 29 || ((aveVar = this.N4) == null ? !eve.I.o() : !aveVar.a())) {
            if (this.J8) {
                this.J8 = false;
                a2(hw1Var, false, null);
                a2(jw1Var, false, null);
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
        this.H8.setAlpha(jq7.I2);
        this.H8.setColorFilter(new PorterDuffColorFilter(im2.f(0.2f, -1, M0(eve.Je) | (-16777216)), PorterDuff.Mode.SRC_IN));
        this.I8.setAlpha(jq7.T1);
        this.J8 = true;
        a2(hw1Var, true, this.H8);
        a2(jw1Var, true, this.H8);
        boolean h1 = eve.h1(aveVar);
        a2(this.p2, h1, this.H8);
        a2(imageView, h1, this.H8);
        int size2 = arrayList.size();
        int i4 = 0;
        while (i4 < size2) {
            Object obj2 = arrayList.get(i4);
            i4++;
            a2((View) obj2, h1, this.H8);
        }
        hx1 hx1Var = this.I0;
        if (hx1Var != null && hx1Var.length() == 0) {
            z = true;
        }
        a2(hx1Var, z, this.I8);
    }

    public final int M0(int i) {
        if (i == eve.Of) {
            i = eve.Je;
        }
        ave aveVar = this.N4;
        return aveVar != null ? aveVar.h(i) : eve.v0(null, i, false);
    }

    /*  JADX ERROR: JadxRuntimeException in pass: IfRegionVisitor
        jadx.core.utils.exceptions.JadxRuntimeException: Can't remove SSA var: r11v18 org.telegram.ui.Components.ChatActivityEnterView, still in use, count: 2, list:
          (r11v18 org.telegram.ui.Components.ChatActivityEnterView) from 0x00ee: INVOKE 
          (r11v18 org.telegram.ui.Components.ChatActivityEnterView)
          (wrap:kv1:0x00ea: CONSTRUCTOR 
          (r39v0 'this' org.telegram.ui.Components.ChatActivityEnterView A[IMMUTABLE_TYPE, THIS])
          (r40v0 boolean)
          (r41v0 int)
          (r42v0 int)
          (r43v0 long)
         A[MD:(org.telegram.ui.Components.ChatActivityEnterView, boolean, int, int, long):void (m), WRAPPED] (LINE:235) call: kv1.<init>(org.telegram.ui.Components.ChatActivityEnterView, boolean, int, int, long):void type: CONSTRUCTOR)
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
    /* JADX WARN: Type inference failed for: r3v10, types: [n57, xcd] */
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
        int M0 = M0(eve.Uf);
        int M02 = M0(eve.De);
        int M03 = M0(eve.Pf);
        p39 p39Var = this.k1;
        if (p39Var != null) {
            p39Var.h(M0, "Cup Red");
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

    public final void N(boolean z) {
        n57 n57Var;
        boolean z2 = this.I3 < 0 && this.O4 && this.R2 == null && (d44.g(this.U).e(getEditText() != null ? getEditText().toString() : null, this.V8) > 0 || ((n57Var = this.L3) != null && n57.q3(n57Var.k)));
        wn0 wn0Var = this.i9;
        boolean z3 = wn0Var.f != z2;
        wn0Var.a(z2, z);
        qw1 qw1Var = this.N0;
        if (qw1Var != null) {
            qw1Var.y = z2;
            qw1Var.invalidate();
        }
        if (z3) {
            Q(z);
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
        ay1 ay1Var = this.Y0;
        if (ay1Var != null) {
            ay1Var.G(true, z, z2, true);
        }
        V1(false, !this.b3);
    }

    public final void N2() {
        sj9 sj9Var = this.u2;
        if (sj9Var != null) {
            boolean z = this.v2;
            boolean z2 = this.w2 != null && this.R2 == null;
            this.v2 = z2;
            qw1 qw1Var = this.N0;
            ImageView imageView = this.V0;
            hw1 hw1Var = this.U0;
            if (z2) {
                sj9Var.setResourcesProvider(this.N4);
                this.u2.set(this.w2);
                this.u2.setVisibility(0);
                hx1 hx1Var = this.I0;
                if (hx1Var != null) {
                    hx1Var.setVisibility(8);
                }
                hw1Var.setVisibility(8);
                imageView.setVisibility(0);
                qw1Var.setLocked(!yhf.h(this.U).p());
            } else {
                sj9Var.setVisibility(8);
                hx1 hx1Var2 = this.I0;
                if (hx1Var2 != null) {
                    hx1Var2.setVisibility(0);
                }
                hw1Var.setVisibility(0);
                imageView.setVisibility(8);
                qw1Var.setLocked(false);
            }
            E2();
            if (z != this.v2) {
                Q(true);
            }
        }
    }

    public final boolean O0() {
        hx1 hx1Var = this.I0;
        return hx1Var != null && hx1Var.length() > 0;
    }

    public final void O1() {
        yh5 yh5Var = this.P;
        if (yh5Var == null) {
            return;
        }
        yh5Var.v(lw3.p(pm.X2(md6.a0(null, null, 2131743113, hif.k(this.H3.l(), true))), this.P.getTextPaint().getFontMetricsInt(), 20, new xu1(this, (byte) 11)));
        yh5 yh5Var2 = this.P;
        yh5Var2.h = yh5.a(yh5Var2.getText(), this.P.getTextPaint());
    }

    public final void O2(boolean z) {
        boolean z2;
        klb klbVar;
        boolean y = pth.y(this.I3);
        ImageView imageView = this.A2;
        if (y) {
            jlb O0 = rd7.w1(this.V.a).O0(Long.valueOf(-this.I3));
            this.Y2 = rd7.w1(this.U).c4.getBoolean("silent_" + this.I3, false);
            z2 = lc2.T(O0) && (O0.creator || ((klbVar = O0.admin_rights) != null && klbVar.post_messages)) && !O0.megagroup;
            this.Z2 = z2;
            if (imageView != null) {
                i33 i33Var = this.i0;
                if (i33Var == null) {
                    i33Var = new i33(getContext(), R.drawable.input_notify_on);
                    this.i0 = i33Var;
                }
                i33Var.a(this.Y2, false);
                imageView.setImageDrawable(this.i0);
            } else {
                z2 = false;
            }
            rve rveVar = this.h2;
            if (rveVar != null) {
                H2(rveVar.getVisibility() == 0 ? 1 : 0);
            }
        } else {
            z2 = false;
        }
        boolean z3 = (this.R3 == null || f() || !this.R3.j0()) ? false : true;
        boolean z4 = (!z3 || this.D2 || this.x3) ? false : true;
        if (z4) {
            j0();
        }
        rw1 rw1Var = this.B2;
        if (rw1Var != null) {
            if ((rw1Var.getTag() != null && z4) || (this.B2.getTag() == null && !z4)) {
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
            rw1 rw1Var2 = this.B2;
            if (rw1Var2 != null) {
                if (z4) {
                    rw1Var2.setVisibility(0);
                }
                this.B2.setPivotX(pm.M(24.0f));
                AnimatorSet animatorSet2 = new AnimatorSet();
                this.E2 = animatorSet2;
                animatorSet2.playTogether(ObjectAnimator.ofFloat(this.B2, (Property<rw1, Float>) View.ALPHA, z4 ? 1.0f : 0.0f), ObjectAnimator.ofFloat(this.B2, (Property<rw1, Float>) View.SCALE_X, z4 ? 1.0f : 0.1f), ObjectAnimator.ofFloat(this.B2, (Property<rw1, Float>) View.SCALE_Y, z4 ? 1.0f : 0.1f));
                this.E2.setDuration(180L);
                this.E2.addListener(new cw1(this, z4, (byte) 4));
                this.E2.start();
                return;
            }
            return;
        }
        rw1 rw1Var3 = this.B2;
        if (rw1Var3 == null) {
            if (imageView != null) {
                imageView.setVisibility(z2 ? 0 : 8);
                return;
            }
            return;
        }
        rw1Var3.setVisibility(z4 ? 0 : 8);
        this.B2.setAlpha(z4 ? 1.0f : 0.0f);
        this.B2.setScaleX(z4 ? 1.0f : 0.1f);
        this.B2.setScaleY(z4 ? 1.0f : 0.1f);
        if (imageView != null) {
            imageView.setVisibility((!z2 || this.B2.getVisibility() == 0) ? 8 : 0);
        }
        this.B2.setTranslationX(0.0f);
    }

    public final void P() {
        boolean z;
        boolean z2;
        klb klbVar;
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
        if (pth.y(this.I3)) {
            jlb O0 = rd7.w1(this.V.a).O0(Long.valueOf(-this.I3));
            z = lc2.T(O0) && !O0.megagroup;
            if (z && !O0.creator && ((klbVar = O0.admin_rights) == null || !klbVar.post_messages)) {
                this.W2 = false;
            }
            this.B0 = lc2.s(O0);
            this.C0 = lc2.v(O0);
        } else {
            z = false;
        }
        if (!yda.t0) {
            this.W2 = false;
        }
        if (this.W2) {
            if (yda.L0) {
                CameraController.getInstance().initCamera(null);
            }
            z2 = rd7.g1().getBoolean(z ? "currentModeVideoChannel" : "currentModeVideo", z);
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

    public final void P0() {
        yh5 yh5Var = this.R;
        if (yh5Var != null) {
            yh5Var.f(true);
        }
        yh5 yh5Var2 = this.P;
        if (yh5Var2 != null) {
            yh5Var2.f(true);
        }
    }

    public final void P1(xj6 xj6Var, boolean z) {
        this.V8 = xj6Var;
        if (xj6Var.m() == 1 && ((igb) xj6Var.n(0)).user_id == this.I3) {
            igb igbVar = (igb) xj6Var.n(0);
            khb khbVar = igbVar.menu_button;
            if (khbVar instanceof lhb) {
                lhb lhbVar = (lhb) khbVar;
                this.m0 = lhbVar.text;
                this.n0 = lhbVar.url;
                this.p9 = 3;
            } else if (igbVar.commands.isEmpty()) {
                this.p9 = 1;
            } else {
                this.p9 = 2;
            }
        } else {
            this.p9 = 1;
        }
        oq0 oq0Var = this.r0;
        if (oq0Var != null) {
            oq0Var.F(xj6Var);
        }
        B2(z);
        N(z);
    }

    public final void P2() {
        Q2(true);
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
        qw1 qw1Var;
        String str;
        a aVar;
        ImageView imageView;
        int i;
        boolean z2;
        AnimatorSet animatorSet;
        ?? r15;
        ImageView imageView2;
        boolean z3;
        jw1 jw1Var;
        jw1 jw1Var2;
        AnimatorSet animatorSet2;
        int i2;
        float f;
        jw1 jw1Var3;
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
        hx1 hx1Var = this.I0;
        CharSequence q1 = hx1Var == null ? "" : pm.q1(hx1Var.getTextToUse());
        int i4 = this.K0;
        qw1 qw1Var2 = this.N0;
        ew1 ew1Var = this.R4;
        a aVar2 = this.d1;
        Property property = View.SCALE_X;
        Property property2 = View.SCALE_Y;
        Property property3 = View.ALPHA;
        rve rveVar = this.h2;
        ow1 ow1Var = this.f1;
        py1 py1Var = this.J0;
        jw1 jw1Var4 = this.j2;
        ImageView imageView4 = this.T0;
        boolean z6 = z5;
        if (i4 <= 0 || i4 == Integer.MAX_VALUE || g1()) {
            int length = q1.length();
            wn0 wn0Var = this.h9;
            if (length > 0 || this.z3 || this.v2 || this.T3 != null || this.W3 != null || ((this.K0 == Integer.MAX_VALUE && !g1()) || ((this.o9 && getStarsPrice() > 0) || wn0Var.f))) {
                hx1 hx1Var2 = this.I0;
                String caption = hx1Var2 == null ? null : hx1Var2.getCaption();
                boolean z7 = caption != null && (getSendButtonInternal().getVisibility() == 0 || ((jw1Var2 = this.W0) != null && jw1Var2.getVisibility() == 0));
                boolean z8 = caption == null && (imageView4.getVisibility() == 0 || ((jw1Var = this.W0) != null && jw1Var.getVisibility() == 0));
                int M0 = (this.K0 != Integer.MAX_VALUE || g1()) ? M0(eve.Je) : M0(eve.Fl);
                boolean Y0 = Y0();
                qw1Var = qw1Var2;
                if (M0 != this.O0) {
                    this.O0 = M0;
                    Drawable background = qw1Var.getBackground();
                    int i5 = M0;
                    int red = Color.red(i5);
                    aVar = aVar2;
                    int green = Color.green(i5);
                    str = caption;
                    int blue = Color.blue(i5);
                    imageView = imageView4;
                    eve.G1(background, Color.argb(24, red, green, blue), true);
                } else {
                    str = caption;
                    aVar = aVar2;
                    imageView = imageView4;
                }
                if (aVar.getVisibility() != 0 && py1Var.getVisibility() != 0 && !z7 && !z8 && !wn0Var.f) {
                    jz1 jz1Var = this.e9;
                    if (jz1Var != null) {
                        jz1Var.e(0, Y0 && !t3(), true);
                        if (jw1Var4 != null) {
                            ViewPropertyAnimator viewPropertyAnimator = this.i2;
                            if (viewPropertyAnimator != null) {
                                viewPropertyAnimator.cancel();
                                this.i2 = null;
                            }
                            ViewPropertyAnimator animate = jw1Var4.animate();
                            float f2 = z(Y0) ? 0.0f : 1.0f;
                            this.n2 = f2;
                            ViewPropertyAnimator duration = animate.alpha(f2).scaleX(z(Y0) ? 0.5f : 1.0f).scaleY(z(Y0) ? 0.5f : 1.0f).setInterpolator(q33.h).setDuration(320L);
                            this.i2 = duration;
                            duration.start();
                        }
                    }
                } else {
                    if (!z6) {
                        ImageView imageView5 = imageView;
                        String str2 = str;
                        ow1Var.setScaleX(0.1f);
                        ow1Var.setScaleY(0.1f);
                        ow1Var.setAlpha(0.0f);
                        aVar.setVisibility(8);
                        if (py1Var.getVisibility() == 0) {
                            py1Var.setScaleX(0.1f);
                            py1Var.setScaleY(0.1f);
                            py1Var.setAlpha(0.0f);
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
                        jw1 jw1Var5 = this.W0;
                        if (jw1Var5 == null || jw1Var5.getVisibility() != 0) {
                            i = 8;
                        } else {
                            this.W0.setScaleX(0.1f);
                            this.W0.setScaleY(0.1f);
                            this.W0.setAlpha(0.0f);
                            i = 8;
                            this.W0.setVisibility(8);
                        }
                        if (rveVar != null) {
                            rveVar.setVisibility(i);
                            if (this.R3 != null && getVisibility() == 0) {
                                this.R3.i0();
                            }
                            H2(0);
                            jz1 jz1Var2 = this.e9;
                            if (jz1Var2 != null) {
                                jz1Var2.e(0, Y0 && !t3(), true);
                                if (jw1Var4 != null) {
                                    float f3 = z(Y0) ? 0.0f : 1.0f;
                                    this.n2 = f3;
                                    jw1Var4.setAlpha(f3);
                                    jw1Var4.setScaleX(z(Y0) ? 0.5f : 1.0f);
                                    jw1Var4.setScaleY(z(Y0) ? 0.5f : 1.0f);
                                }
                            } else if (jw1Var4 != null) {
                                this.n2 = 0.0f;
                                jw1Var4.setAlpha(0.0f);
                                jw1Var4.setScaleX(0.5f);
                                jw1Var4.setScaleY(0.5f);
                            }
                        }
                        z2 = true;
                        this.D2 = true;
                        if (this.B2 != null) {
                            iy1 iy1Var = this.R3;
                            if (iy1Var != null && iy1Var.j0()) {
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
                            imageView3.animate().translationX(z3 ? -b50.d(64.0f, qw1Var.l(), 0) : pm.M(42.0f)).setDuration(320L).setInterpolator(q33.h).start();
                            return;
                        } else {
                            imageView3.setTranslationX(z3 ? -b50.d(64.0f, qw1Var.l(), 0) : pm.M(42.0f));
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
                    if (rveVar != null) {
                        this.k3 = new AnimatorSet();
                        ArrayList arrayList = new ArrayList();
                        arrayList.add(ObjectAnimator.ofFloat(rveVar, ew1Var, 0.0f));
                        arrayList.add(ObjectAnimator.ofFloat(rveVar, (Property<rve, Float>) property, 0.5f));
                        ViewPropertyAnimator viewPropertyAnimator2 = this.i2;
                        if (viewPropertyAnimator2 != null) {
                            viewPropertyAnimator2.cancel();
                            this.i2 = null;
                        }
                        jz1 jz1Var3 = this.e9;
                        if (jz1Var3 != null) {
                            jz1Var3.e(0, Y0 && !t3(), true);
                            if (jw1Var4 != null) {
                                float f4 = z(Y0) ? 0.0f : 1.0f;
                                this.n2 = f4;
                                arrayList.add(ObjectAnimator.ofFloat(jw1Var4, (Property<jw1, Float>) property3, f4));
                                arrayList.add(ObjectAnimator.ofFloat(jw1Var4, (Property<jw1, Float>) property, z(Y0) ? 0.5f : 1.0f));
                                arrayList.add(ObjectAnimator.ofFloat(jw1Var4, (Property<jw1, Float>) property2, z(Y0) ? 0.5f : 1.0f));
                            }
                        } else if (jw1Var4 != null) {
                            this.n2 = 0.0f;
                            arrayList.add(ObjectAnimator.ofFloat(jw1Var4, (Property<jw1, Float>) property3, 0.0f));
                            arrayList.add(ObjectAnimator.ofFloat(jw1Var4, (Property<jw1, Float>) property, 0.5f));
                            arrayList.add(ObjectAnimator.ofFloat(jw1Var4, (Property<jw1, Float>) property2, 0.5f));
                        }
                        iy1 iy1Var2 = this.R3;
                        boolean z10 = iy1Var2 != null && iy1Var2.j0();
                        this.D2 = true;
                        rw1 rw1Var = this.B2;
                        if (rw1Var != null) {
                            rw1Var.setScaleY(1.0f);
                            rw1 rw1Var2 = this.B2;
                            if (z10) {
                                rw1Var2.setTag(null);
                                arrayList.add(ObjectAnimator.ofFloat(this.B2, (Property<rw1, Float>) property3, 0.0f));
                                arrayList.add(ObjectAnimator.ofFloat(this.B2, (Property<rw1, Float>) property, 0.0f));
                                arrayList.add(o(0.0f));
                            } else {
                                rw1Var2.setAlpha(0.0f);
                                this.B2.setScaleX(0.0f);
                                this.B2.setTranslationX(0.0f);
                            }
                        }
                        this.k3.playTogether(arrayList);
                        this.k3.setDuration(100L);
                        this.k3.addListener(new cw1(this, z10, b2));
                        this.k3.start();
                        H2(0);
                        if (this.R3 != null && getVisibility() == 0) {
                            this.R3.i0();
                        }
                    }
                    this.j3 = new AnimatorSet();
                    ArrayList arrayList2 = new ArrayList();
                    if (aVar.getVisibility() == 0) {
                        r15 = 0;
                        arrayList2.add(ObjectAnimator.ofFloat(ow1Var, (Property<ow1, Float>) property, 0.1f));
                        arrayList2.add(ObjectAnimator.ofFloat(ow1Var, (Property<ow1, Float>) property2, 0.1f));
                        arrayList2.add(ObjectAnimator.ofFloat(ow1Var, (Property<ow1, Float>) property3, 0.0f));
                    } else {
                        r15 = 0;
                    }
                    jw1 jw1Var6 = this.W0;
                    if (jw1Var6 != null && jw1Var6.getVisibility() == 0) {
                        jw1 jw1Var7 = this.W0;
                        float[] fArr = new float[1];
                        fArr[r15] = 0.1f;
                        arrayList2.add(ObjectAnimator.ofFloat(jw1Var7, (Property<jw1, Float>) property, fArr));
                        jw1 jw1Var8 = this.W0;
                        float[] fArr2 = new float[1];
                        fArr2[r15] = 0.1f;
                        arrayList2.add(ObjectAnimator.ofFloat(jw1Var8, (Property<jw1, Float>) property2, fArr2));
                        jw1 jw1Var9 = this.W0;
                        float[] fArr3 = new float[1];
                        fArr3[r15] = 0.0f;
                        arrayList2.add(ObjectAnimator.ofFloat(jw1Var9, (Property<jw1, Float>) property3, fArr3));
                    }
                    if (py1Var.getVisibility() == 0) {
                        float[] fArr4 = new float[1];
                        fArr4[r15] = 0.1f;
                        arrayList2.add(ObjectAnimator.ofFloat(py1Var, (Property<py1, Float>) property, fArr4));
                        float[] fArr5 = new float[1];
                        fArr5[r15] = 0.1f;
                        arrayList2.add(ObjectAnimator.ofFloat(py1Var, (Property<py1, Float>) property2, fArr5));
                        float[] fArr6 = new float[1];
                        fArr6[r15] = 0.0f;
                        arrayList2.add(ObjectAnimator.ofFloat(py1Var, (Property<py1, Float>) property3, fArr6));
                    }
                    if (z7) {
                        arrayList2.add(p(r15));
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
                            arrayList2.add(p(true));
                            getSendButtonInternal().setVisibility(r15);
                        }
                        this.j3.playTogether(arrayList2);
                        this.j3.setDuration(220L);
                        this.j3.setInterpolator(q33.h);
                        this.j3.addListener(new w5((Object) this, (Object) str, (byte) 13));
                        this.j3.start();
                    }
                    imageView2 = imageView;
                    if (str == null) {
                    }
                    this.j3.playTogether(arrayList2);
                    this.j3.setDuration(220L);
                    this.j3.setInterpolator(q33.h);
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
                if (getSendButtonInternal().getVisibility() == 0 || imageView4.getVisibility() == 0 || (((jw1Var3 = this.W0) != null && jw1Var3.getVisibility() == 0) || py1Var.getVisibility() == 0)) {
                    if (!z6) {
                        py1Var.setScaleX(0.1f);
                        py1Var.setScaleY(0.1f);
                        py1Var.setAlpha(0.0f);
                        setSlowModeButtonVisible(false);
                        getSendButtonInternal().setScaleX(0.1f);
                        getSendButtonInternal().setScaleY(0.1f);
                        getSendButtonInternal().setAlpha(0.0f);
                        getSendButtonInternal().setVisibility(8);
                        imageView4.setScaleX(0.1f);
                        imageView4.setScaleY(0.1f);
                        imageView4.setAlpha(0.0f);
                        imageView4.setVisibility(8);
                        jw1 jw1Var10 = this.W0;
                        if (jw1Var10 != null) {
                            jw1Var10.setScaleX(0.1f);
                            this.W0.setScaleY(0.1f);
                            this.W0.setAlpha(0.0f);
                            this.W0.setVisibility(8);
                        }
                        ow1Var.setScaleX(1.0f);
                        ow1Var.setScaleY(1.0f);
                        ow1Var.setAlpha(1.0f);
                        aVar2.setVisibility(0);
                        if (rveVar != null) {
                            if (getVisibility() == 0) {
                                this.R3.v1();
                            }
                            this.I = 1.0f;
                            A2();
                            rveVar.setScaleX(1.0f);
                            rveVar.setVisibility(0);
                            H2(1);
                        }
                        if (jw1Var4 != null) {
                            ViewPropertyAnimator viewPropertyAnimator3 = this.i2;
                            if (viewPropertyAnimator3 != null) {
                                viewPropertyAnimator3.cancel();
                                this.i2 = null;
                            }
                            this.n2 = 1.0f;
                            jw1Var4.setAlpha(1.0f);
                            jw1Var4.setScaleX(1.0f);
                            jw1Var4.setScaleY(1.0f);
                        }
                        this.D2 = false;
                        iy1 iy1Var3 = this.R3;
                        if (iy1Var3 != null && iy1Var3.j0()) {
                            j0();
                        }
                        if (this.B2 != null) {
                            iy1 iy1Var4 = this.R3;
                            if (iy1Var4 != null && iy1Var4.j0()) {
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
                        if (rveVar != null) {
                            if (rveVar.getVisibility() != 0) {
                                rveVar.setVisibility(0);
                                this.I = 0.0f;
                                A2();
                                rveVar.setScaleX(0.0f);
                            }
                            this.k3 = new AnimatorSet();
                            ArrayList arrayList3 = new ArrayList();
                            arrayList3.add(ObjectAnimator.ofFloat(rveVar, ew1Var, 1.0f));
                            arrayList3.add(ObjectAnimator.ofFloat(rveVar, (Property<rve, Float>) property, 1.0f));
                            jz1 jz1Var4 = this.e9;
                            if (jz1Var4 != null) {
                                jz1Var4.e(0, false, true);
                            }
                            if (jw1Var4 != null) {
                                ViewPropertyAnimator viewPropertyAnimator4 = this.i2;
                                if (viewPropertyAnimator4 != null) {
                                    viewPropertyAnimator4.cancel();
                                    this.i2 = null;
                                }
                                this.n2 = 1.0f;
                                arrayList3.add(ObjectAnimator.ofFloat(jw1Var4, (Property<jw1, Float>) property3, 1.0f));
                                arrayList3.add(ObjectAnimator.ofFloat(jw1Var4, (Property<jw1, Float>) property, 1.0f));
                                arrayList3.add(ObjectAnimator.ofFloat(jw1Var4, (Property<jw1, Float>) property2, 1.0f));
                            }
                            iy1 iy1Var5 = this.R3;
                            boolean z11 = iy1Var5 != null && iy1Var5.j0();
                            this.D2 = false;
                            if (z11) {
                                j0();
                            }
                            rw1 rw1Var3 = this.B2;
                            if (rw1Var3 != null) {
                                if (z11) {
                                    rw1Var3.setVisibility(0);
                                    this.B2.setTag(1);
                                    this.B2.setPivotX(pm.M(44.0f));
                                    arrayList3.add(ObjectAnimator.ofFloat(this.B2, (Property<rw1, Float>) property3, 1.0f));
                                    arrayList3.add(ObjectAnimator.ofFloat(this.B2, (Property<rw1, Float>) property, 1.0f));
                                    arrayList3.add(o(0.0f));
                                    ImageView imageView7 = this.A2;
                                    if (imageView7 != null && imageView7.getVisibility() == 0) {
                                        imageView7.setVisibility(8);
                                    }
                                } else {
                                    rw1Var3.setAlpha(1.0f);
                                    this.B2.setScaleX(1.0f);
                                    this.B2.setScaleY(1.0f);
                                    this.B2.setTranslationX(0.0f);
                                }
                            }
                            this.k3.playTogether(arrayList3);
                            this.k3.setDuration(100L);
                            this.k3.addListener(new dw1(this, (byte) 9));
                            this.k3.start();
                            H2(1);
                            if (getVisibility() == 0) {
                                this.R3.v1();
                            }
                        }
                        aVar2.setVisibility(0);
                        this.j3 = new AnimatorSet();
                        this.n3 = (byte) 2;
                        ArrayList arrayList4 = new ArrayList();
                        ku1 ku1Var = this.H3;
                        jlb k = ku1Var == null ? null : ku1Var.k();
                        x8d x8dVar = ku1Var == null ? this.O : ku1Var.z8;
                        if (k != null) {
                            if (!lc2.v(k)) {
                                if (!lc2.s(k)) {
                                }
                            }
                            f = 1.0f;
                        } else if (x8dVar != null) {
                            if (x8dVar.voice_messages_forbidden) {
                            }
                            f = 1.0f;
                        } else {
                            i2 = 1;
                            f = 1.0f;
                            float[] fArr13 = new float[i2];
                            fArr13[0] = 1.0f;
                            arrayList4.add(ObjectAnimator.ofFloat(ow1Var, (Property<ow1, Float>) property, fArr13));
                            float[] fArr14 = new float[i2];
                            fArr14[0] = 1.0f;
                            arrayList4.add(ObjectAnimator.ofFloat(ow1Var, (Property<ow1, Float>) property2, fArr14));
                            float[] fArr15 = new float[i2];
                            fArr15[0] = f;
                            arrayList4.add(ObjectAnimator.ofFloat(ow1Var, (Property<ow1, Float>) property3, fArr15));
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
                                jw1 jw1Var11 = this.W0;
                                if (jw1Var11 != null && jw1Var11.getVisibility() == 0) {
                                    jw1 jw1Var12 = this.W0;
                                    float[] fArr19 = new float[i2];
                                    fArr19[0] = 0.1f;
                                    arrayList4.add(ObjectAnimator.ofFloat(jw1Var12, (Property<jw1, Float>) property, fArr19));
                                    jw1 jw1Var13 = this.W0;
                                    float[] fArr20 = new float[i2];
                                    fArr20[0] = 0.1f;
                                    arrayList4.add(ObjectAnimator.ofFloat(jw1Var13, (Property<jw1, Float>) property2, fArr20));
                                    jw1 jw1Var14 = this.W0;
                                    float[] fArr21 = new float[i2];
                                    fArr21[0] = 0.0f;
                                    arrayList4.add(ObjectAnimator.ofFloat(jw1Var14, (Property<jw1, Float>) property3, fArr21));
                                } else if (py1Var.getVisibility() == 0) {
                                    float[] fArr22 = new float[i2];
                                    fArr22[0] = 0.1f;
                                    arrayList4.add(ObjectAnimator.ofFloat(py1Var, (Property<py1, Float>) property, fArr22));
                                    float[] fArr23 = new float[i2];
                                    fArr23[0] = 0.1f;
                                    arrayList4.add(ObjectAnimator.ofFloat(py1Var, (Property<py1, Float>) property2, fArr23));
                                    float[] fArr24 = new float[i2];
                                    fArr24[0] = 0.0f;
                                    arrayList4.add(ObjectAnimator.ofFloat(py1Var, (Property<py1, Float>) property3, fArr24));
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
                            this.j3.addListener(new dw1(this, (byte) 10));
                            this.j3.start();
                        }
                        i2 = 1;
                        float[] fArr132 = new float[i2];
                        fArr132[0] = 1.0f;
                        arrayList4.add(ObjectAnimator.ofFloat(ow1Var, (Property<ow1, Float>) property, fArr132));
                        float[] fArr142 = new float[i2];
                        fArr142[0] = 1.0f;
                        arrayList4.add(ObjectAnimator.ofFloat(ow1Var, (Property<ow1, Float>) property2, fArr142));
                        float[] fArr152 = new float[i2];
                        fArr152[0] = f;
                        arrayList4.add(ObjectAnimator.ofFloat(ow1Var, (Property<ow1, Float>) property3, fArr152));
                        if (imageView4.getVisibility() != 0) {
                        }
                        this.j3.playTogether(arrayList4);
                        this.j3.setDuration(150L);
                        this.j3.addListener(new dw1(this, (byte) 10));
                        this.j3.start();
                    }
                }
            } else if (!z6) {
                py1Var.setScaleX(0.1f);
                py1Var.setScaleY(0.1f);
                py1Var.setAlpha(0.0f);
                setSlowModeButtonVisible(false);
                getSendButtonInternal().setScaleX(0.1f);
                getSendButtonInternal().setScaleY(0.1f);
                getSendButtonInternal().setAlpha(0.0f);
                getSendButtonInternal().setVisibility(8);
                imageView4.setScaleX(0.1f);
                imageView4.setScaleY(0.1f);
                imageView4.setAlpha(0.0f);
                imageView4.setVisibility(8);
                ow1Var.setScaleX(0.1f);
                ow1Var.setScaleY(0.1f);
                ow1Var.setAlpha(0.0f);
                aVar2.setVisibility(8);
                c0();
                this.W0.setScaleX(1.0f);
                this.W0.setScaleY(1.0f);
                this.W0.setAlpha(1.0f);
                this.W0.setVisibility(0);
                if (rveVar != null) {
                    if (getVisibility() == 0) {
                        this.R3.v1();
                    }
                    rveVar.setVisibility(0);
                    H2(1);
                }
                this.D2 = false;
                iy1 iy1Var6 = this.R3;
                boolean z12 = iy1Var6 != null && iy1Var6.j0();
                if (z12) {
                    j0();
                }
                rw1 rw1Var4 = this.B2;
                if (rw1Var4 != null) {
                    if (z12) {
                        rw1Var4.setVisibility(0);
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
                if (rveVar != null && !this.o3) {
                    rveVar.setVisibility(0);
                    this.k3 = new AnimatorSet();
                    ArrayList arrayList5 = new ArrayList();
                    arrayList5.add(ObjectAnimator.ofFloat(rveVar, ew1Var, 1.0f));
                    arrayList5.add(ObjectAnimator.ofFloat(rveVar, (Property<rve, Float>) property, 1.0f));
                    jz1 jz1Var5 = this.e9;
                    if (jz1Var5 != null) {
                        jz1Var5.e(0, false, true);
                    }
                    if (jw1Var4 != null) {
                        ViewPropertyAnimator viewPropertyAnimator5 = this.i2;
                        if (viewPropertyAnimator5 != null) {
                            viewPropertyAnimator5.cancel();
                            this.i2 = null;
                        }
                        this.n2 = 1.0f;
                        arrayList5.add(ObjectAnimator.ofFloat(jw1Var4, (Property<jw1, Float>) property3, 1.0f));
                        arrayList5.add(ObjectAnimator.ofFloat(jw1Var4, (Property<jw1, Float>) property, 1.0f));
                        arrayList5.add(ObjectAnimator.ofFloat(jw1Var4, (Property<jw1, Float>) property2, 1.0f));
                    }
                    iy1 iy1Var7 = this.R3;
                    boolean z13 = iy1Var7 != null && iy1Var7.j0();
                    this.D2 = false;
                    if (z13) {
                        j0();
                    }
                    rw1 rw1Var5 = this.B2;
                    if (rw1Var5 != null) {
                        rw1Var5.setScaleY(1.0f);
                        rw1 rw1Var6 = this.B2;
                        if (z13) {
                            rw1Var6.setVisibility(0);
                            this.B2.setTag(1);
                            this.B2.setPivotX(pm.M(44.0f));
                            arrayList5.add(ObjectAnimator.ofFloat(this.B2, (Property<rw1, Float>) property3, 1.0f));
                            arrayList5.add(ObjectAnimator.ofFloat(this.B2, (Property<rw1, Float>) property, 1.0f));
                            arrayList5.add(o(0.0f));
                        } else {
                            rw1Var6.setAlpha(1.0f);
                            this.B2.setScaleX(1.0f);
                            this.B2.setTranslationX(0.0f);
                        }
                    }
                    this.k3.playTogether(arrayList5);
                    this.k3.setDuration(100L);
                    this.k3.addListener(new dw1(this, (byte) 7));
                    this.k3.start();
                    H2(1);
                    if (getVisibility() == 0) {
                        this.R3.v1();
                    }
                }
                c0();
                this.W0.setVisibility(0);
                this.j3 = new AnimatorSet();
                this.n3 = (byte) 4;
                ArrayList arrayList6 = new ArrayList();
                arrayList6.add(ObjectAnimator.ofFloat(this.W0, (Property<jw1, Float>) property, 1.0f));
                arrayList6.add(ObjectAnimator.ofFloat(this.W0, (Property<jw1, Float>) property2, 1.0f));
                arrayList6.add(ObjectAnimator.ofFloat(this.W0, (Property<jw1, Float>) property3, 1.0f));
                if (imageView4.getVisibility() == 0) {
                    arrayList6.add(ObjectAnimator.ofFloat(imageView4, (Property<ImageView, Float>) property, 0.1f));
                    arrayList6.add(ObjectAnimator.ofFloat(imageView4, (Property<ImageView, Float>) property2, 0.1f));
                    arrayList6.add(ObjectAnimator.ofFloat(imageView4, (Property<ImageView, Float>) property3, 0.0f));
                } else if (aVar2.getVisibility() == 0) {
                    arrayList6.add(ObjectAnimator.ofFloat(ow1Var, (Property<ow1, Float>) property, 0.1f));
                    arrayList6.add(ObjectAnimator.ofFloat(ow1Var, (Property<ow1, Float>) property2, 0.1f));
                    arrayList6.add(ObjectAnimator.ofFloat(ow1Var, (Property<ow1, Float>) property3, 0.0f));
                } else if (py1Var.getVisibility() == 0) {
                    arrayList6.add(ObjectAnimator.ofFloat(py1Var, (Property<py1, Float>) property, 0.1f));
                    arrayList6.add(ObjectAnimator.ofFloat(py1Var, (Property<py1, Float>) property2, 0.1f));
                    arrayList6.add(ObjectAnimator.ofFloat(py1Var, (Property<py1, Float>) property3, 0.0f));
                } else {
                    arrayList6.add(ObjectAnimator.ofFloat(getSendButtonInternal(), (Property<View, Float>) property, 0.1f));
                    arrayList6.add(ObjectAnimator.ofFloat(getSendButtonInternal(), (Property<View, Float>) property2, 0.1f));
                    arrayList6.add(ObjectAnimator.ofFloat(getSendButtonInternal(), (Property<View, Float>) property3, 0.0f));
                }
                this.j3.playTogether(arrayList6);
                this.j3.setDuration(250L);
                this.j3.addListener(new dw1(this, (byte) 8));
                this.j3.start();
            }
        } else if (py1Var.getVisibility() != 0) {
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
                if (rveVar != null) {
                    this.k3 = new AnimatorSet();
                    ArrayList arrayList7 = new ArrayList();
                    arrayList7.add(ObjectAnimator.ofFloat(rveVar, ew1Var, 0.0f));
                    arrayList7.add(ObjectAnimator.ofFloat(rveVar, (Property<rve, Float>) property, 0.5f));
                    this.D2 = false;
                    iy1 iy1Var8 = this.R3;
                    boolean z14 = iy1Var8 != null && iy1Var8.j0();
                    if (z14) {
                        j0();
                    }
                    jz1 jz1Var6 = this.e9;
                    if (jz1Var6 != null) {
                        jz1Var6.e(0, false, true);
                    }
                    if (jw1Var4 != null) {
                        this.n2 = 0.0f;
                        arrayList7.add(ObjectAnimator.ofFloat(jw1Var4, (Property<jw1, Float>) property3, 0.0f));
                        arrayList7.add(ObjectAnimator.ofFloat(jw1Var4, (Property<jw1, Float>) property, 0.5f));
                        arrayList7.add(ObjectAnimator.ofFloat(jw1Var4, (Property<jw1, Float>) property2, 0.5f));
                    }
                    rw1 rw1Var7 = this.B2;
                    if (rw1Var7 != null) {
                        rw1Var7.setScaleY(1.0f);
                        rw1 rw1Var8 = this.B2;
                        if (z14) {
                            rw1Var8.setVisibility(0);
                            this.B2.setTag(1);
                            this.B2.setPivotX(pm.M(44.0f));
                            arrayList7.add(o(0.0f));
                            arrayList7.add(ObjectAnimator.ofFloat(this.B2, (Property<rw1, Float>) property3, 1.0f));
                            arrayList7.add(ObjectAnimator.ofFloat(this.B2, (Property<rw1, Float>) property, 1.0f));
                        } else {
                            rw1Var8.setTranslationX(0.0f);
                            this.B2.setAlpha(1.0f);
                            this.B2.setScaleX(1.0f);
                        }
                    }
                    this.k3.playTogether(arrayList7);
                    this.k3.setDuration(100L);
                    this.k3.addListener(new dw1(this, (byte) 5));
                    this.k3.start();
                    H2(0);
                    if (this.R3 != null && getVisibility() == 0) {
                        this.R3.i0();
                    }
                    b3 = 5;
                }
                this.n3 = b3;
                this.j3 = new AnimatorSet();
                ArrayList arrayList8 = new ArrayList();
                if (aVar2.getVisibility() == 0) {
                    r152 = 0;
                    arrayList8.add(ObjectAnimator.ofFloat(ow1Var, (Property<ow1, Float>) property, 0.1f));
                    arrayList8.add(ObjectAnimator.ofFloat(ow1Var, (Property<ow1, Float>) property2, 0.1f));
                    arrayList8.add(ObjectAnimator.ofFloat(ow1Var, (Property<ow1, Float>) property3, 0.0f));
                } else {
                    r152 = 0;
                }
                jw1 jw1Var15 = this.W0;
                if (jw1Var15 != null && jw1Var15.getVisibility() == 0) {
                    jw1 jw1Var16 = this.W0;
                    float[] fArr28 = new float[1];
                    fArr28[r152] = 0.1f;
                    arrayList8.add(ObjectAnimator.ofFloat(jw1Var16, (Property<jw1, Float>) property, fArr28));
                    jw1 jw1Var17 = this.W0;
                    float[] fArr29 = new float[1];
                    fArr29[r152] = 0.1f;
                    arrayList8.add(ObjectAnimator.ofFloat(jw1Var17, (Property<jw1, Float>) property2, fArr29));
                    jw1 jw1Var18 = this.W0;
                    float[] fArr30 = new float[1];
                    fArr30[r152] = 0.0f;
                    arrayList8.add(ObjectAnimator.ofFloat(jw1Var18, (Property<jw1, Float>) property3, fArr30));
                }
                if (getSendButtonInternal().getVisibility() == 0) {
                    arrayList8.add(p(r152));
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
                arrayList8.add(ObjectAnimator.ofFloat(py1Var, (Property<py1, Float>) property, fArr34));
                float[] fArr35 = new float[1];
                fArr35[r152] = 1.0f;
                arrayList8.add(ObjectAnimator.ofFloat(py1Var, (Property<py1, Float>) property2, fArr35));
                float[] fArr36 = new float[1];
                fArr36[r152] = 1.0f;
                arrayList8.add(ObjectAnimator.ofFloat(py1Var, (Property<py1, Float>) property3, fArr36));
                setSlowModeButtonVisible(true);
                this.j3.playTogether(arrayList8);
                this.j3.setDuration(220L);
                this.j3.setInterpolator(q33.h);
                this.j3.addListener(new dw1(this, (byte) 6));
                this.j3.start();
            } else {
                py1Var.setScaleX(1.0f);
                py1Var.setScaleY(1.0f);
                py1Var.setAlpha(1.0f);
                setSlowModeButtonVisible(true);
                ow1Var.setScaleX(0.1f);
                ow1Var.setScaleY(0.1f);
                ow1Var.setAlpha(0.0f);
                aVar2.setVisibility(8);
                getSendButtonInternal().setScaleX(0.1f);
                getSendButtonInternal().setScaleY(0.1f);
                getSendButtonInternal().setAlpha(0.0f);
                getSendButtonInternal().setVisibility(8);
                imageView4.setScaleX(0.1f);
                imageView4.setScaleY(0.1f);
                imageView4.setAlpha(0.0f);
                imageView4.setVisibility(8);
                jw1 jw1Var19 = this.W0;
                if (jw1Var19 == null || jw1Var19.getVisibility() != 0) {
                    i3 = 8;
                } else {
                    this.W0.setScaleX(0.1f);
                    this.W0.setScaleY(0.1f);
                    this.W0.setAlpha(0.0f);
                    i3 = 8;
                    this.W0.setVisibility(8);
                }
                if (rveVar != null) {
                    rveVar.setVisibility(i3);
                    if (this.R3 != null && getVisibility() == 0) {
                        this.R3.i0();
                    }
                    z4 = false;
                    H2(0);
                    jz1 jz1Var7 = this.e9;
                    if (jz1Var7 != null) {
                        jz1Var7.e(0, false, false);
                    }
                    if (jw1Var4 != null) {
                        this.n2 = 0.0f;
                        jw1Var4.setAlpha(0.0f);
                        jw1Var4.setScaleX(0.5f);
                        jw1Var4.setScaleY(0.5f);
                    }
                } else {
                    z4 = false;
                }
                this.D2 = z4;
                iy1 iy1Var9 = this.R3;
                boolean z15 = iy1Var9 != null && iy1Var9.j0();
                if (z15) {
                    j0();
                }
                rw1 rw1Var9 = this.B2;
                if (rw1Var9 != null) {
                    if (z15) {
                        rw1Var9.setVisibility(0);
                        this.B2.setTag(1);
                    }
                    this.B2.setTranslationX(0.0f);
                    this.B2.setAlpha(1.0f);
                    this.B2.setScaleX(1.0f);
                    this.B2.setScaleY(1.0f);
                }
            }
        }
        qw1Var = qw1Var2;
        z3 = false;
        if (this.n6) {
        }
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

    @Override // fla
    public final void R(int i, boolean z) {
        n57 n57Var;
        hx1 hx1Var;
        xqc xqcVar;
        boolean z2;
        int i2;
        int i3;
        rbg rbgVar;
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
                rd7.f1().edit().putInt("kbd_height_land3", this.q3).commit();
            } else {
                this.p3 = i;
                rd7.f1().edit().putInt("kbd_height", this.p3).commit();
            }
        }
        if (this.r3 && this.a1 && this.Y0 == null) {
            this.a1 = false;
        }
        boolean a1 = a1();
        gla glaVar = this.e2;
        ku1 ku1Var = this.H3;
        if (a1) {
            int i4 = z ? this.q3 : this.p3;
            if (ku1Var != null && ku1Var.getParentLayout() != null) {
                i4 -= ((ActionBarLayout) ku1Var.getParentLayout()).u(false);
            }
            if (this.X2 == 1) {
                xx1 xx1Var = this.z2;
                if (!xx1Var.f) {
                    i4 = Math.min(xx1Var.getKeyboardHeight(), i4);
                }
            }
            int i5 = this.X2;
            View view = i5 == 0 ? this.Y0 : i5 == 1 ? this.z2 : null;
            xx1 xx1Var2 = this.z2;
            if (xx1Var2 != null) {
                xx1Var2.setPanelHeight(i4);
                rbg rbgVar2 = this.d9;
                if (rbgVar2 != null && i4 > 0 && this.X2 == 1) {
                    ((vbg) rbgVar2).h(i4);
                }
            }
            if (view != null) {
                FrameLayout.LayoutParams layoutParams = (FrameLayout.LayoutParams) view.getLayoutParams();
                if (!this.s4 && !this.r4 && (((i2 = layoutParams.width) != (i3 = pm.q.x) || layoutParams.height != i4) && ((rbgVar = this.d9) == null || i2 != -1 || layoutParams.height != -1))) {
                    if (rbgVar == null) {
                        layoutParams.width = i3;
                        layoutParams.height = i4;
                        view.setLayoutParams(layoutParams);
                    }
                    if (glaVar != null) {
                        int i6 = this.s3;
                        this.s3 = layoutParams.height;
                        glaVar.requestLayout();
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
                            this.Z0.addListener(new dw1(this, z3 ? 1 : 0));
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
        } else if (!this.r3 && !a1() && (n57Var = this.e3) != null && this.L3 != n57Var && !N0() && !B() && !org.telegram.ui.ActionBar.e.hasSheets(ku1Var) && (((hx1Var = this.I0) == null || TextUtils.isEmpty(hx1Var.getText())) && (xqcVar = this.f3) != null && !xqcVar.rows.isEmpty())) {
            kb kbVar = glaVar.L;
            if (kbVar.f) {
                kbVar.j();
            } else {
                kbVar.v = true;
            }
            p2(1, 1, false, true);
        }
        if (this.s3 != 0 && !(z2 = this.r3) && z2 != z4 && !a1()) {
            this.s3 = 0;
            glaVar.requestLayout();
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
    public final void R1(n57 n57Var, boolean z, boolean z2) {
        xqc xqcVar;
        hx1 hx1Var;
        n57 n57Var2 = this.L3;
        if (n57Var2 != null && n57Var2 == this.e3 && n57Var2 != n57Var) {
            this.O3 = n57Var;
            return;
        }
        n57 n57Var3 = this.e3;
        if (n57Var3 != null) {
            if (n57Var3 == n57Var) {
                return;
            }
        } else if (n57Var == null) {
            return;
        }
        if (this.z2 == null) {
            xx1 xx1Var = new xx1(this, this.G3, this.N4);
            this.z2 = xx1Var;
            xx1Var.setVisibility(8);
            this.b1 = false;
            this.z2.setDelegate(new uv1(this));
            this.f2.addView(this.z2);
        }
        this.e3 = n57Var;
        if (n57Var != null) {
            rqc rqcVar = n57Var.k.reply_markup;
            if (rqcVar instanceof xqc) {
                xqcVar = (xqc) rqcVar;
                this.f3 = xqcVar;
                xx1 xx1Var2 = this.z2;
                Point point = pm.q;
                xx1Var2.setPanelHeight(point.x <= point.y ? this.q3 : this.p3);
                if (this.f3 == null) {
                    SharedPreferences sharedPreferences = rd7.w1(this.U).d4;
                    if (this.e3 != this.L3 && n57Var != null) {
                        if (this.f3.single_use) {
                        }
                        if (!this.f3.is_persistent) {
                        }
                    }
                    boolean z3 = true;
                    boolean z4 = z ? z3 : false;
                    this.z2.setButtons(this.f3);
                    if (z4 && (((hx1Var = this.I0) == null || hx1Var.length() == 0) && !a1())) {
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
        xqcVar = null;
        this.f3 = xqcVar;
        xx1 xx1Var22 = this.z2;
        Point point2 = pm.q;
        xx1Var22.setPanelHeight(point2.x <= point2.y ? this.q3 : this.p3);
        if (this.f3 == null) {
        }
        B2(true);
    }

    public final void R2(boolean z, boolean z2) {
        jlb jlbVar;
        ylc ylcVar;
        float f;
        float f2;
        float f3;
        hx1 hx1Var;
        f7a f7aVar;
        f7a f7aVar2;
        AnimatorSet animatorSet;
        fw1 fw1Var;
        if (this.R3 != null) {
            d0();
            if (this.o9) {
                ylcVar = this.R3.z();
                jlbVar = null;
            } else {
                jlb O0 = rd7.w1(this.U).O0(Long.valueOf(-this.I3));
                nlb P0 = rd7.w1(this.U).P0(-this.I3);
                ylc ylcVar2 = P0 != null ? P0.default_send_as : null;
                jlbVar = O0;
                ylcVar = ylcVar2;
            }
            if (ylcVar == null && this.R3.S() != null && !this.R3.S().peers.isEmpty()) {
                ylcVar = this.R3.S().peers.get(0).peer;
            }
            ku1 ku1Var = this.H3;
            boolean z3 = (z || ylcVar == null || (this.R3.S() != null && this.R3.S().peers.size() <= 1) || Z0() || d1() || (((animatorSet = this.l3) != null && animatorSet.isRunning() && !this.b6) || (((fw1Var = this.i1) != null && fw1Var.getVisibility() == 0) || ((!this.o9 && ((lc2.V(jlbVar) && !lc2.k(jlbVar)) || lc2.p0(jlbVar))) || (ku1Var != null && ku1Var.k4 == 9))))) ? false : true;
            if (z3) {
                k0();
            }
            if (ylcVar != null) {
                long j = ylcVar.channel_id;
                int i = this.U;
                if (j != 0) {
                    jlb O02 = rd7.w1(i).O0(Long.valueOf(ylcVar.channel_id));
                    if (O02 != null && (f7aVar2 = this.t0) != null) {
                        f7aVar2.setAvatar(O02);
                        this.t0.setContentDescription(md6.a0(null, null, 2131754771, O02.title));
                    }
                } else {
                    w8d b2 = rd7.w1(i).b2(Long.valueOf(ylcVar.user_id));
                    if (b2 != null && (f7aVar = this.t0) != null) {
                        f7aVar.setAvatar(b2);
                        this.t0.setContentDescription(md6.a0(null, null, 2131754771, wu2.m(0, b2.first_name, b2.last_name)));
                    }
                }
            }
            f7a f7aVar3 = this.t0;
            boolean z4 = f7aVar3 != null && f7aVar3.getVisibility() == 0;
            int M = pm.M(2.0f);
            float f4 = 1.0f;
            if (z3) {
                f = 0.0f;
            } else {
                f = 1.0f;
                f4 = 0.0f;
            }
            f7a f7aVar4 = this.t0;
            if (f7aVar4 != null) {
                ViewGroup.MarginLayoutParams marginLayoutParams = (ViewGroup.MarginLayoutParams) f7aVar4.getLayoutParams();
                f7a f7aVar5 = this.t0;
                if (z3) {
                    f3 = ((-f7aVar5.getLayoutParams().width) - marginLayoutParams.leftMargin) - M;
                    f2 = 0.0f;
                } else {
                    f2 = ((-f7aVar5.getLayoutParams().width) - marginLayoutParams.leftMargin) - M;
                    f3 = 0.0f;
                }
            } else {
                f2 = 0.0f;
                f3 = 0.0f;
            }
            if (z4 != z3) {
                f7a f7aVar6 = this.t0;
                ValueAnimator valueAnimator = f7aVar6 == null ? null : (ValueAnimator) f7aVar6.getTag();
                if (valueAnimator != null) {
                    valueAnimator.cancel();
                    this.t0.setTag(null);
                }
                hw1 hw1Var = this.U0;
                if (!z3 && this.t0 != null && m0() && this.x3 && (hx1Var = this.I0) != null && z2) {
                    float translationX = this.I0.getTranslationX() + hx1Var.getLeft();
                    float translationX2 = hw1Var.getTranslationX() + hw1Var.getLeft();
                    this.t0.setVisibility(8);
                    this.t0.setTranslationX(0.0f);
                    this.t0.setAlpha(0.0f);
                    hx1 hx1Var2 = this.I0;
                    hx1Var2.getViewTreeObserver().addOnPreDrawListener(new vx1(this, hx1Var2, translationX, translationX2));
                    return;
                }
                if ((this.o9 || (ku1Var != null && ku1Var.k7() == 0 && ku1Var.l6)) && z2) {
                    ValueAnimator duration = ValueAnimator.ofFloat(0.0f, 1.0f).setDuration(150L);
                    f7a f7aVar7 = this.t0;
                    if (f7aVar7 != null) {
                        f7aVar7.setTranslationX(f3);
                    }
                    this.K = f3;
                    J2();
                    float f5 = f2;
                    float f6 = f4;
                    float f7 = f3;
                    duration.addUpdateListener(new av1(this, f7, f5, f, f6, (byte) 1));
                    duration.addListener(new wx1(this, z3, f, f7, f6, f5));
                    duration.start();
                    f7a f7aVar8 = this.t0;
                    if (f7aVar8 != null) {
                        f7aVar8.setTag(duration);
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
                f7a f7aVar9 = this.t0;
                if (f7aVar9 != null) {
                    f7aVar9.setVisibility(z5 ? 0 : 8);
                    this.t0.setTranslationX(f9);
                }
                float f10 = z5 ? f9 : 0.0f;
                hw1Var.setTranslationX(f10);
                this.K = f10;
                J2();
                f7a f7aVar10 = this.t0;
                if (f7aVar10 != null) {
                    f7aVar10.setAlpha(f8);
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
                ex1 ex1Var = this.l4;
                if (i2 > M) {
                    tv1 tv1Var = new tv1(this, b2);
                    this.Y0.setLayerType(2, null);
                    if (this.w) {
                        this.x = tv1Var;
                    } else {
                        AnimatorSet animatorSet2 = new AnimatorSet();
                        rbg rbgVar = this.d9;
                        int i3 = this.v4 - i;
                        if (rbgVar != null) {
                            animatorSet2.playTogether(ValueAnimator.ofInt(-i3), ValueAnimator.ofInt(-(this.v4 - i)));
                        } else {
                            animatorSet2.playTogether(ObjectAnimator.ofInt(this, ex1Var, -i3), ObjectAnimator.ofInt(this.Y0, ex1Var, -(this.v4 - i)));
                            ((ObjectAnimator) animatorSet2.getChildAnimations().get(0)).addUpdateListener(new zu1(this, (byte) 9));
                        }
                        animatorSet2.setDuration(300L);
                        animatorSet2.setInterpolator(q33.f);
                        animatorSet2.addListener(new w5((Object) this, (Object) tv1Var, (byte) 12));
                        this.t4 = animatorSet2;
                        animatorSet2.start();
                    }
                } else {
                    if (this.d9 == null) {
                        this.Y0.getLayoutParams().height = this.v4;
                    }
                    this.e2.requestLayout();
                    hx1 hx1Var = this.I0;
                    if (hx1Var != null) {
                        int selectionStart = hx1Var.getSelectionStart();
                        int selectionEnd = this.I0.getSelectionEnd();
                        hx1 hx1Var2 = this.I0;
                        hx1Var2.setText(hx1Var2.getText());
                        this.I0.setSelection(selectionStart, selectionEnd);
                    }
                    AnimatorSet animatorSet3 = new AnimatorSet();
                    rbg rbgVar2 = this.d9;
                    int i4 = this.v4 - i;
                    if (rbgVar2 != null) {
                        animatorSet3.playTogether(ValueAnimator.ofInt(-i4), ValueAnimator.ofInt(-(this.v4 - i)));
                    } else {
                        animatorSet3.playTogether(ObjectAnimator.ofInt(this, ex1Var, -i4), ObjectAnimator.ofInt(this.Y0, ex1Var, -(this.v4 - i)));
                        ((ObjectAnimator) animatorSet3.getChildAnimations().get(0)).addUpdateListener(new zu1(this, (byte) 10));
                    }
                    animatorSet3.setDuration(300L);
                    animatorSet3.setInterpolator(q33.f);
                    animatorSet3.addListener(new dw1(this, b));
                    this.t4 = animatorSet3;
                    this.Y0.setLayerType(2, null);
                    animatorSet3.start();
                }
                rbg rbgVar3 = this.d9;
                if (rbgVar3 != null) {
                    ((vbg) rbgVar3).h(M);
                }
            }
        }
    }

    public final boolean S0(boolean z, boolean z2, boolean z3) {
        xqc xqcVar;
        if (a1()) {
            if (this.X2 == 1 && (xqcVar = this.f3) != null && z && this.e3 != null) {
                if (!xqcVar.is_persistent) {
                    rd7.w1(this.U).d4.edit().putInt("closed_botkeyboard_" + getTopicKeyString(), this.e3.j1()).apply();
                }
            }
            if ((z && this.J2 != 0) || z2) {
                g2(0, true);
                ay1 ay1Var = this.Y0;
                if (ay1Var != null) {
                    ay1Var.r(true);
                }
                hx1 hx1Var = this.I0;
                if (hx1Var != null) {
                    hx1Var.requestFocus();
                }
                h2(false, true, false, true);
                if (this.q4) {
                    Q(true);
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
                hx1 hx1Var2 = this.I0;
                if (hx1Var2 != null) {
                    hx1Var2.requestFocus();
                }
            }
            return true;
        }
        return false;
    }

    public final void S1(n57 n57Var, String str, boolean z, boolean z2) {
        hx1 hx1Var;
        s6a f;
        String str2;
        if (str == null || getVisibility() != 0 || (hx1Var = this.I0) == null) {
            return;
        }
        r16 = null;
        w8d w8dVar = null;
        if (!z) {
            if (this.K0 > 0 && !f()) {
                iy1 iy1Var = this.R3;
                if (iy1Var != null) {
                    py1 py1Var = this.J0;
                    iy1Var.R0(py1Var, ((nka) py1Var.c).getText(), true);
                    return;
                }
                return;
            }
            w8d b2 = (n57Var == null || !pth.y(this.I3)) ? null : rd7.w1(this.V.a).b2(Long.valueOf(n57Var.k.from_id.user_id));
            if ((this.g3 != 1 || z2) && b2 != null && b2.bot && !str.contains("@")) {
                Locale locale = Locale.US;
                f = s6a.f(tm6.p(str, "@", hif.p(b2)), this.I3, this.L3, getThreadMessage(), null, false, null, null, null, true, 0, 0, null, false);
            } else {
                f = s6a.f(str, this.I3, this.L3, getThreadMessage(), null, false, null, null, null, true, 0, 0, null, false);
            }
            ku1 ku1Var = this.H3;
            f.K = ku1Var != null ? ku1Var.h7() : null;
            f.Q = this.G8;
            this.G8 = 0L;
            this.N0.setEffect(0L);
            v(f);
            u6a.B(this.U).q0(f);
            return;
        }
        String obj = hx1Var.getText().toString();
        if (n57Var != null && pth.y(this.I3)) {
            w8dVar = rd7.w1(this.V.a).b2(Long.valueOf(n57Var.k.from_id.user_id));
        }
        w8d w8dVar2 = w8dVar;
        if ((this.g3 != 1 || z2) && w8dVar2 != null && w8dVar2.bot && !str.contains("@")) {
            Locale locale2 = Locale.US;
            str2 = tm6.p(str, "@", hif.p(w8dVar2)) + " " + obj.replaceFirst("^/[a-zA-Z@\\d_]{1,255}(\\s|$)", "");
        } else {
            StringBuilder l = b50.l(str, " ");
            l.append(obj.replaceFirst("^/[a-zA-Z@\\d_]{1,255}(\\s|$)", ""));
            str2 = l.toString();
        }
        this.J3 = true;
        this.I0.setText(str2);
        hx1 hx1Var2 = this.I0;
        hx1Var2.setSelection(hx1Var2.getText().length());
        this.J3 = false;
        iy1 iy1Var2 = this.R3;
        if (iy1Var2 != null) {
            iy1Var2.E0(this.I0.getText(), true, false);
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
                int[] iArr = rd7.w1(i).Z3;
                b = (iArr == null || iArr.length <= 2) ? 400 : iArr[2];
            } else {
                b = czh.b(i, (int) starsPrice, 1);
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
                        this.f0.setTextColor(M0(i2 < 0 ? eve.j7 : eve.s6));
                        return;
                    }
                }
                NumberTextView numberTextView2 = this.f0;
                if (numberTextView2 != null) {
                    numberTextView2.animate().alpha(0.0f).scaleX(0.5f).scaleY(0.5f).setDuration(100L).setListener(new dw1(this, (byte) 3));
                }
            }
        }
    }

    public final void T() {
        this.k9 = E(true);
        u0();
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
        hx1 hx1Var;
        ArrayList arrayList2;
        AnimatorSet animatorSet;
        AnimatorSet animatorSet2;
        pq0 pq0Var;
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
            tw1 tw1Var = this.j1;
            if (tw1Var != null) {
                tw1Var.a(true);
            }
            ow1 ow1Var = this.f1;
            if (ow1Var != null) {
                ow1Var.setVisibility(0);
            }
            ew1 ew1Var = this.U4;
            ew1 ew1Var2 = this.Q4;
            ew1 ew1Var3 = this.S4;
            Property property = View.SCALE_Y;
            Property property2 = View.SCALE_X;
            hw1 hw1Var = this.U0;
            Property property3 = View.ALPHA;
            jw1 jw1Var = this.j2;
            if (z) {
                if (jw1Var != null) {
                    this.n2 = 0.0f;
                    jw1Var.setAlpha(0.0f);
                    jw1Var.setScaleX(0.0f);
                    jw1Var.setScaleY(0.0f);
                }
                this.n = 0.0f;
                this.h = 0.0f;
                F2();
                this.m3 = new AnimatorSet();
                ArrayList arrayList3 = new ArrayList();
                arrayList3.add(ObjectAnimator.ofFloat(hw1Var, ew1Var3, this.E0 ? 0.5f : 1.0f));
                arrayList3.add(ObjectAnimator.ofFloat(hw1Var, ew1Var2, 1.0f));
                arrayList3.add(ObjectAnimator.ofFloat(this.k1, (Property<p39, Float>) property3, 0.0f));
                arrayList3.add(ObjectAnimator.ofFloat(this.k1, (Property<p39, Float>) property2, 0.0f));
                arrayList3.add(ObjectAnimator.ofFloat(this.k1, (Property<p39, Float>) property, 0.0f));
                arrayList3.add(ObjectAnimator.ofFloat(this.i1, (Property<fw1, Float>) property3, 0.0f));
                if (jw1Var != null) {
                    ViewPropertyAnimator viewPropertyAnimator = this.i2;
                    if (viewPropertyAnimator != null) {
                        viewPropertyAnimator.cancel();
                        this.i2 = null;
                    }
                    this.n2 = 1.0f;
                    arrayList3.add(ObjectAnimator.ofFloat(jw1Var, (Property<jw1, Float>) property3, 1.0f));
                    arrayList3.add(ObjectAnimator.ofFloat(jw1Var, (Property<jw1, Float>) property2, 1.0f));
                    arrayList3.add(ObjectAnimator.ofFloat(jw1Var, (Property<jw1, Float>) property, 1.0f));
                }
                arrayList3.add(ObjectAnimator.ofFloat(this.I0, (Property<hx1, Float>) property3, 1.0f));
                arrayList3.add(ObjectAnimator.ofFloat(this.I0, ew1Var, 0.0f));
                l lVar = this.G2;
                if (lVar != null) {
                    arrayList3.add(ObjectAnimator.ofFloat(lVar, (Property<l, Float>) property3, 0.0f));
                    this.G2.h();
                }
                this.m3.playTogether(arrayList3);
                pq0 pq0Var2 = this.p0;
                if (pq0Var2 != null) {
                    pq0Var2.setAlpha(0.0f);
                    this.p0.setScaleY(0.0f);
                    this.p0.setScaleX(0.0f);
                    this.m3.playTogether(ObjectAnimator.ofFloat(this.p0, (Property<pq0, Float>) property3, 1.0f), ObjectAnimator.ofFloat(this.p0, (Property<pq0, Float>) property2, 1.0f), ObjectAnimator.ofFloat(this.p0, (Property<pq0, Float>) property, 1.0f));
                }
                this.m3.setDuration(150L);
                this.m3.addListener(new dw1(this, (byte) 4));
            } else {
                boolean z2 = this.C5;
                p39 p39Var = this.k1;
                if (p39Var != null && !z2) {
                    p39Var.d();
                }
                AnimatorSet animatorSet4 = new AnimatorSet();
                ArrayList arrayList4 = new ArrayList();
                boolean z3 = this.g1;
                long j = 600;
                Property property4 = View.TRANSLATION_X;
                if (z3) {
                    arrayList4.add(ObjectAnimator.ofFloat(this.j1, (Property<tw1, Float>) property3, 0.0f));
                    arrayList4.add(ObjectAnimator.ofFloat(this.j1, (Property<tw1, Float>) property4, -pm.M(20.0f)));
                    arrayList4.add(ObjectAnimator.ofFloat(this.I0, ew1Var, 0.0f));
                    l lVar2 = this.G2;
                    if (lVar2 != null) {
                        arrayList4.add(ObjectAnimator.ofFloat(lVar2, (Property<l, Float>) property3, 0.0f));
                        this.G2.h();
                    }
                    animatorSet4.playTogether(arrayList4);
                    float f = this.s;
                    hx1 hx1Var2 = this.I0;
                    if (f == 1.0f) {
                        animatorSet4.playTogether(ObjectAnimator.ofFloat(hx1Var2, (Property<hx1, Float>) property3, 1.0f));
                    } else {
                        ObjectAnimator ofFloat = ObjectAnimator.ofFloat(hx1Var2, (Property<hx1, Float>) property3, 1.0f);
                        ofFloat.setStartDelay(750L);
                        ofFloat.setDuration(200L);
                        animatorSet4.playTogether(ofFloat);
                    }
                } else {
                    hx1 hx1Var3 = this.I0;
                    if (hx1Var3 == null || this.s != 1.0f || z2) {
                        this.K = 0.0f;
                        J2();
                        if (z2 && (hx1Var = this.I0) != null) {
                            hx1Var.setAlpha(0.0f);
                        }
                        ObjectAnimator ofFloat2 = ObjectAnimator.ofFloat(this.I0, (Property<hx1, Float>) property3, 1.0f);
                        arrayList = arrayList4;
                        ofFloat2.setStartDelay(z2 ? 600L : 750L);
                        ofFloat2.setDuration(z2 ? 360L : 200L);
                        if (z2) {
                            ofFloat2.setInterpolator(q33.g);
                        }
                        i = 1;
                        animatorSet4.playTogether(ofFloat2);
                    } else {
                        hx1Var3.setAlpha(1.0f);
                        this.K = 0.0f;
                        J2();
                        arrayList = arrayList4;
                        i = 1;
                    }
                    if (z2) {
                        arrayList2 = arrayList;
                    } else {
                        w69 w69Var = this.l1;
                        float[] fArr = new float[i];
                        fArr[0] = 0.0f;
                        ObjectAnimator ofFloat3 = ObjectAnimator.ofFloat(w69Var, (Property<w69, Float>) property3, fArr);
                        arrayList2 = arrayList;
                        arrayList2.add(ofFloat3);
                        w69 w69Var2 = this.l1;
                        float[] fArr2 = new float[i];
                        fArr2[0] = -pm.M(20.0f);
                        arrayList2.add(ObjectAnimator.ofFloat(w69Var2, (Property<w69, Float>) property4, fArr2));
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
                    if (jw1Var != null) {
                        ViewPropertyAnimator viewPropertyAnimator2 = this.i2;
                        if (viewPropertyAnimator2 != null) {
                            viewPropertyAnimator2.cancel();
                            this.i2 = null;
                        }
                        this.n2 = 0.0f;
                        jw1Var.setAlpha(0.0f);
                    }
                    A2();
                    pm.i3(new xu1(this, (byte) 8), 260L);
                } else if (jw1Var != null) {
                    ViewPropertyAnimator viewPropertyAnimator3 = this.i2;
                    if (viewPropertyAnimator3 != null) {
                        viewPropertyAnimator3.cancel();
                        this.i2 = null;
                    }
                    this.n2 = 0.0f;
                    jw1Var.setAlpha(0.0f);
                    jw1Var.setScaleX(0.0f);
                    jw1Var.setScaleY(0.0f);
                    animatorSet = new AnimatorSet();
                    this.n2 = 1.0f;
                    animatorSet.playTogether(ObjectAnimator.ofFloat(jw1Var, (Property<jw1, Float>) property3, 1.0f), ObjectAnimator.ofFloat(jw1Var, (Property<jw1, Float>) property2, 1.0f), ObjectAnimator.ofFloat(jw1Var, (Property<jw1, Float>) property, 1.0f));
                    animatorSet.setDuration(150L);
                    this.n = 0.0f;
                    this.h = !z2 ? 0.6f : 0.0f;
                    F2();
                    AnimatorSet animatorSet5 = new AnimatorSet();
                    float f2 = z2 ? 0.6f : 0.0f;
                    animatorSet2 = animatorSet;
                    animatorSet5.playTogether(ObjectAnimator.ofFloat(this.k1, (Property<p39, Float>) property3, 0.0f), ObjectAnimator.ofFloat(this.k1, (Property<p39, Float>) property2, f2), ObjectAnimator.ofFloat(this.k1, (Property<p39, Float>) property, f2), ObjectAnimator.ofFloat(hw1Var, ew1Var3, !this.E0 ? 0.5f : 1.0f), ObjectAnimator.ofFloat(hw1Var, ew1Var2, 1.0f));
                    pq0Var = this.p0;
                    if (pq0Var != null) {
                        pq0Var.setAlpha(0.0f);
                        this.p0.setScaleY(0.0f);
                        this.p0.setScaleX(0.0f);
                        animatorSet5.playTogether(ObjectAnimator.ofFloat(this.p0, (Property<pq0, Float>) property3, 1.0f), ObjectAnimator.ofFloat(this.p0, (Property<pq0, Float>) property2, 1.0f), ObjectAnimator.ofFloat(this.p0, (Property<pq0, Float>) property, 1.0f));
                    }
                    animatorSet5.setDuration(!z2 ? 260L : 150L);
                    if (z2) {
                        animatorSet5.setInterpolator(q33.g);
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
                animatorSet52.playTogether(ObjectAnimator.ofFloat(this.k1, (Property<p39, Float>) property3, 0.0f), ObjectAnimator.ofFloat(this.k1, (Property<p39, Float>) property2, f2), ObjectAnimator.ofFloat(this.k1, (Property<p39, Float>) property, f2), ObjectAnimator.ofFloat(hw1Var, ew1Var3, !this.E0 ? 0.5f : 1.0f), ObjectAnimator.ofFloat(hw1Var, ew1Var2, 1.0f));
                pq0Var = this.p0;
                if (pq0Var != null) {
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
        pm.h3(new tv1(this, (byte) 4));
        if (this.U != i) {
            this.C4.e();
            jq7 f = jq7.f(this.U);
            int i2 = jq7.n2;
            f.n(this, i2);
            jq7 f2 = jq7.f(this.U);
            int i3 = jq7.q2;
            f2.n(this, i3);
            jq7 f3 = jq7.f(this.U);
            int i4 = jq7.r2;
            f3.n(this, i4);
            jq7 f4 = jq7.f(this.U);
            int i5 = jq7.o2;
            f4.n(this, i5);
            jq7 f5 = jq7.f(this.U);
            int i6 = jq7.d6;
            f5.n(this, i6);
            jq7 f6 = jq7.f(this.U);
            int i7 = jq7.g4;
            f6.n(this, i7);
            jq7 f7 = jq7.f(this.U);
            int i8 = jq7.p2;
            f7.n(this, i8);
            jq7 f8 = jq7.f(this.U);
            int i9 = jq7.m2;
            f8.n(this, i9);
            jq7 f9 = jq7.f(this.U);
            int i10 = jq7.s;
            f9.n(this, i10);
            jq7 f10 = jq7.f(this.U);
            int i11 = jq7.t2;
            f10.n(this, i11);
            jq7 f11 = jq7.f(this.U);
            int i12 = jq7.v2;
            f11.n(this, i12);
            jq7 f12 = jq7.f(this.U);
            int i13 = jq7.g2;
            f12.n(this, i13);
            jq7 f13 = jq7.f(this.U);
            int i14 = jq7.B0;
            f13.n(this, i14);
            jq7 f14 = jq7.f(this.U);
            int i15 = jq7.K;
            f14.n(this, i15);
            jq7 f15 = jq7.f(this.U);
            int i16 = jq7.p1;
            f15.n(this, i16);
            jq7 f16 = jq7.f(this.U);
            int i17 = jq7.u2;
            f16.n(this, i17);
            jq7 f17 = jq7.f(this.U);
            int i18 = jq7.U2;
            f17.n(this, i18);
            jq7 f18 = jq7.f(this.U);
            int i19 = jq7.b3;
            f18.n(this, i19);
            jq7 f19 = jq7.f(this.U);
            int i20 = jq7.o5;
            f19.n(this, i20);
            jq7 f20 = jq7.f(this.U);
            int i21 = jq7.W3;
            f20.n(this, i21);
            this.U = i;
            this.V = l5.a(i);
            jq7.f(this.U).b(this, i2);
            jq7.f(this.U).b(this, i3);
            jq7.f(this.U).b(this, i4);
            jq7.f(this.U).b(this, i5);
            jq7.f(this.U).b(this, i6);
            jq7.f(this.U).b(this, i7);
            jq7.f(this.U).b(this, i8);
            jq7.f(this.U).b(this, i9);
            jq7.f(this.U).b(this, i10);
            jq7.f(this.U).b(this, i11);
            jq7.f(this.U).b(this, i12);
            jq7.f(this.U).b(this, i13);
            jq7.f(this.U).b(this, i14);
            jq7.f(this.U).b(this, i15);
            jq7.f(this.U).b(this, i16);
            jq7.f(this.U).b(this, i17);
            jq7.f(this.U).b(this, i18);
            jq7.f(this.U).b(this, i19);
            jq7.f(this.U).b(this, i20);
            jq7.f(this.U).b(this, i21);
        }
        this.D0 = true;
        if (pth.y(this.I3)) {
            this.D0 = lc2.q(rd7.w1(this.V.a).O0(Long.valueOf(-this.I3)));
        }
        O2(false);
        I2(false);
        x2();
        P();
        L();
        G2(false);
        if (this.I0 != null) {
            ku1 ku1Var = this.H3;
            Q2(ku1Var != null && ku1Var.getFragmentBeginToShow());
        }
    }

    /* JADX WARN: Code restructure failed: missing block: B:12:0x0056, code lost:
    
        if (((java.lang.Integer) u6a.B(r9.U).f.g(r9.I3, 0)).intValue() > 0) goto L15;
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
        nlb nlbVar = this.V2;
        if (nlbVar != null && nlbVar.slowmode_seconds != 0 && nlbVar.slowmode_next_send_date <= currentTime) {
            boolean z = ((Integer) u6a.B(this.U).h.g(this.I3, 0)).intValue() > 0;
            if (!z) {
            }
            if (!lc2.N(rd7.w1(this.V.a).O0(Long.valueOf(this.V2.id))) && !lc2.i0(this.V2)) {
                i = this.V2.slowmode_seconds;
                this.K0 = z ? ConnectionsManager.DEFAULT_DATACENTER_ID : 2147483646;
                if (this.K0 != 0 || i <= 0) {
                    this.K0 = 0;
                } else {
                    String i0 = pm.i0(Math.max(1, i), false);
                    py1 py1Var = this.J0;
                    ((nka) py1Var.c).l(i0, false);
                    py1Var.invalidate();
                    iy1 iy1Var = this.R3;
                    if (iy1Var != null) {
                        iy1Var.R0(py1Var, ((nka) py1Var.c).getText(), false);
                    }
                    tv1 tv1Var = new tv1(this, (byte) 2);
                    this.L0 = tv1Var;
                    pm.i3(tv1Var, 100L);
                }
                if (f()) {
                    Q(true);
                    return;
                }
                return;
            }
            i = 0;
            if (this.K0 != 0) {
            }
            this.K0 = 0;
            if (f()) {
            }
        }
        int i2 = this.K0;
        if (i2 >= 2147483646) {
            if (this.V2 != null) {
                rd7.w1(this.V.a).h3(0, this.V2.id, true);
            }
            i = 0;
            if (this.K0 != 0) {
            }
            this.K0 = 0;
            if (f()) {
            }
        } else {
            i = i2 - currentTime;
            if (this.K0 != 0) {
            }
            this.K0 = 0;
            if (f()) {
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
            fw1 fw1Var = this.r2;
            FrameLayout.LayoutParams layoutParams = (FrameLayout.LayoutParams) fw1Var.getLayoutParams();
            int i = z ? this.y2.getLayoutParams().height : 0;
            layoutParams.topMargin = i;
            layoutParams.topMargin = pm.M(9.0f) + i;
            fw1Var.setLayoutParams(layoutParams);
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
        tw1 tw1Var = this.j1;
        if (tw1Var != null) {
            tw1Var.a(true);
        }
        w69 w69Var = this.l1;
        if (w69Var != null) {
            w69Var.setAlpha(1.0f);
            this.l1.setTranslationX(0.0f);
        }
        tw1 tw1Var2 = this.j1;
        if (tw1Var2 != null) {
            tw1Var2.setAlpha(1.0f);
            this.j1.setTranslationX(0.0f);
        }
        hx1 hx1Var = this.I0;
        if (hx1Var != null) {
            hx1Var.setAlpha(1.0f);
            this.K = 0.0f;
            J2();
            this.I0.requestFocus();
        }
        fw1 fw1Var = this.i1;
        if (fw1Var != null) {
            fw1Var.setVisibility(8);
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
    public final void U1(n57 n57Var, i57 i57Var, boolean z) {
        float f;
        float f2;
        int i;
        fw1 fw1Var;
        CharSequence charSequence;
        CharSequence charSequence2;
        int i2;
        hx1 hx1Var;
        hx1 hx1Var2;
        fw1 fw1Var2;
        boolean z2;
        rw1 rw1Var;
        if (this.T3 == null && this.W3 == null && this.R2 != n57Var) {
            d0();
            byte b = 1;
            boolean z3 = this.R2 != null;
            this.R2 = n57Var;
            this.S2 = z;
            fw1 fw1Var3 = this.s2;
            rve rveVar = this.h2;
            ImageView imageView = this.T0;
            jw1 jw1Var = this.j2;
            a aVar = this.d1;
            if (n57Var != null) {
                this.F8 = i57Var != null ? i57Var.j : n57Var.k.invert_media;
                a0(false);
                this.x2.setOnClickListener(new fv1(this, (byte) 21));
                if (this.R2.F5()) {
                    long j = this.o5;
                    if (j > 0) {
                        this.x2.i(1, j, true);
                        this.x2.setLayoutParams(f2i.e(44, 44, 85));
                        this.x2.requestLayout();
                        fw1Var = fw1Var3;
                        this.x2.setOnLongClickListener(new r(this, n57Var, i57Var, b));
                        this.x2.setVisibility(0);
                        this.x2.setScaleX(0.1f);
                        this.x2.setScaleY(0.1f);
                        this.x2.setAlpha(0.0f);
                        this.x2.animate().alpha(1.0f).scaleX(1.0f).scaleY(1.0f).setDuration(150L).setInterpolator(q33.f).start();
                        l5 l5Var = this.V;
                        if (z) {
                            this.g0 = rd7.w1(l5Var.a).x1();
                            charSequence = this.R2.v;
                        } else {
                            this.g0 = rd7.w1(l5Var.a).J0();
                            charSequence = this.R2.z;
                        }
                        if (charSequence == null) {
                            hx1 hx1Var3 = this.I0;
                            TextPaint paint = hx1Var3 != null ? hx1Var3.getPaint() : null;
                            if (paint == null) {
                                paint = new TextPaint();
                                paint.setTextSize(pm.M(18.0f));
                            }
                            charSequence2 = s(this.R2.k.entities, charSequence, paint.getFontMetricsInt());
                        } else {
                            charSequence2 = "";
                        }
                        if (this.N2 == null && !z3) {
                            hx1 hx1Var4 = this.I0;
                            this.N2 = (hx1Var4 != null || hx1Var4.length() <= 0) ? null : this.I0.getText();
                            this.O2 = this.Q3;
                        }
                        n57 n57Var2 = this.R2;
                        fec fecVar = n57Var2.k.media;
                        this.Q3 = ((fecVar instanceof ifc) || !fecVar.manual) && ((i2 = n57Var2.D) == 0 || i2 == 19);
                        if (this.r3) {
                            qi1 qi1Var = new qi1(this, charSequence2, (byte) 29);
                            this.d0 = qi1Var;
                            pm.i3(qi1Var, 200L);
                        } else {
                            qi1 qi1Var2 = this.d0;
                            if (qi1Var2 != null) {
                                pm.r(qi1Var2);
                                this.d0 = null;
                            }
                            setFieldText(charSequence2);
                        }
                        hx1Var = this.I0;
                        if (hx1Var != null) {
                            hx1Var.requestFocus();
                        }
                        v1();
                        hx1Var2 = this.I0;
                        if (hx1Var2 != null) {
                            FrameLayout.LayoutParams layoutParams = (FrameLayout.LayoutParams) hx1Var2.getLayoutParams();
                            layoutParams.rightMargin = pm.M(4.0f);
                            this.I0.setLayoutParams(layoutParams);
                        }
                        fw1Var2 = this.i1;
                        if (fw1Var2 == null) {
                            FrameLayout.LayoutParams layoutParams2 = (FrameLayout.LayoutParams) fw1Var2.getLayoutParams();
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
                        rveVar.setVisibility(8);
                        if (jw1Var != null) {
                            this.n2 = 0.0f;
                            jw1Var.setAlpha(0.0f);
                            jw1Var.setScaleX(0.5f);
                            jw1Var.setScaleY(0.5f);
                        }
                        fw1Var.setVisibility(8);
                        rw1Var = this.B2;
                        if (rw1Var != null) {
                            rw1Var.setVisibility(8);
                        }
                    }
                }
                fw1Var = fw1Var3;
                this.x2.i(1, 0L, true);
                this.x2.setLayoutParams(f2i.e(44, 44, 85));
                this.x2.requestLayout();
                this.x2.setOnLongClickListener(new r(this, n57Var, i57Var, b));
                this.x2.setVisibility(0);
                this.x2.setScaleX(0.1f);
                this.x2.setScaleY(0.1f);
                this.x2.setAlpha(0.0f);
                this.x2.animate().alpha(1.0f).scaleX(1.0f).scaleY(1.0f).setDuration(150L).setInterpolator(q33.f).start();
                l5 l5Var2 = this.V;
                if (z) {
                }
                if (charSequence == null) {
                }
                if (this.N2 == null) {
                    hx1 hx1Var42 = this.I0;
                    this.N2 = (hx1Var42 != null || hx1Var42.length() <= 0) ? null : this.I0.getText();
                    this.O2 = this.Q3;
                }
                n57 n57Var22 = this.R2;
                fec fecVar2 = n57Var22.k.media;
                this.Q3 = ((fecVar2 instanceof ifc) || !fecVar2.manual) && ((i2 = n57Var22.D) == 0 || i2 == 19);
                if (this.r3) {
                }
                hx1Var = this.I0;
                if (hx1Var != null) {
                }
                v1();
                hx1Var2 = this.I0;
                if (hx1Var2 != null) {
                }
                fw1Var2 = this.i1;
                if (fw1Var2 == null) {
                }
                getSendButtonInternal().setVisibility(8);
                setSlowModeButtonVisible(z2);
                imageView.setVisibility(8);
                aVar.setVisibility(8);
                rveVar.setVisibility(8);
                if (jw1Var != null) {
                }
                fw1Var.setVisibility(8);
                rw1Var = this.B2;
                if (rw1Var != null) {
                }
            } else {
                qi1 qi1Var3 = this.d0;
                if (qi1Var3 != null) {
                    pm.r(qi1Var3);
                    this.d0 = null;
                }
                qw1 qw1Var = this.x2;
                if (qw1Var != null) {
                    qw1Var.setVisibility(8);
                }
                this.g0 = -1;
                this.R3.A();
                fw1Var3.setVisibility(0);
                imageView.setScaleX(0.1f);
                imageView.setScaleY(0.1f);
                imageView.setAlpha(0.0f);
                imageView.setVisibility(8);
                int i3 = this.K0;
                py1 py1Var = this.J0;
                if (i3 <= 0 || f()) {
                    getSendButtonInternal().setScaleX(0.1f);
                    getSendButtonInternal().setScaleY(0.1f);
                    getSendButtonInternal().setAlpha(0.0f);
                    getSendButtonInternal().setVisibility(8);
                    py1Var.setScaleX(0.1f);
                    py1Var.setScaleY(0.1f);
                    py1Var.setAlpha(0.0f);
                    setSlowModeButtonVisible(false);
                    f = 1.0f;
                    rveVar.setScaleX(1.0f);
                    this.I = 1.0f;
                    A2();
                    rveVar.setVisibility(0);
                    if (jw1Var != null) {
                        this.n2 = 1.0f;
                        jw1Var.setAlpha(1.0f);
                        jw1Var.setScaleX(1.0f);
                        jw1Var.setScaleY(1.0f);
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
                        py1Var.setScaleX(0.1f);
                        py1Var.setScaleY(0.1f);
                        f2 = 0.0f;
                        py1Var.setAlpha(0.0f);
                        setSlowModeButtonVisible(false);
                        i = 8;
                    } else {
                        f2 = 0.0f;
                        getSendButtonInternal().setScaleX(0.1f);
                        getSendButtonInternal().setScaleY(0.1f);
                        getSendButtonInternal().setAlpha(0.0f);
                        i = 8;
                        getSendButtonInternal().setVisibility(8);
                        py1Var.setScaleX(1.0f);
                        py1Var.setScaleY(1.0f);
                        py1Var.setAlpha(1.0f);
                        setSlowModeButtonVisible(true);
                    }
                    rveVar.setScaleX(0.01f);
                    this.I = f2;
                    A2();
                    rveVar.setVisibility(i);
                    if (jw1Var != null) {
                        this.n2 = f2;
                        jw1Var.setAlpha(f2);
                        jw1Var.setScaleX(0.5f);
                        jw1Var.setScaleY(0.5f);
                    }
                    aVar.setScaleX(0.1f);
                    aVar.setScaleY(0.1f);
                    aVar.setAlpha(f2);
                    aVar.setVisibility(i);
                    f = 1.0f;
                }
                j0();
                rw1 rw1Var2 = this.B2;
                if (rw1Var2 != null && rw1Var2.getTag() != null) {
                    this.B2.setScaleX(f);
                    this.B2.setScaleY(f);
                    this.B2.setAlpha(f);
                    this.B2.setVisibility(0);
                }
                ku1 ku1Var = this.H3;
                if (ku1Var != null) {
                    ku1Var.M5 = null;
                    ku1Var.d6 = null;
                    r57 r57Var = ku1Var.C5;
                    if (r57Var != null) {
                        r57Var.e(this.U, null, "", null, null, null);
                    }
                    this.P3 = null;
                    this.Q3 = true;
                    ku1Var.L6();
                }
                d0();
                hx1 hx1Var5 = this.I0;
                if (hx1Var5 != null) {
                    hx1Var5.setText(this.N2);
                    hx1 hx1Var6 = this.I0;
                    hx1Var6.setSelection(hx1Var6.length());
                }
                this.N2 = null;
                this.Q3 = this.O2;
                if (getVisibility() == 0) {
                    this.R3.v1();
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
        qw1 qw1Var = this.N0;
        if (qw1Var == null) {
            return;
        }
        boolean z = this.M1 && this.W1 && !this.x3 && !C1();
        xu1 xu1Var = this.e6;
        pm.r(xu1Var);
        if (z) {
            pm.i3(xu1Var, 250L);
        } else {
            qw1Var.setIconDimmed(false);
        }
    }

    public final void V() {
        ku1 ku1Var = this.H3;
        if (ku1Var != null) {
            ut6.e0(this.U).W1(ku1Var.a(), ku1Var.U5(ku1Var.K5), "", null, null, null, null, 0L, false, true, null);
        }
        setRichDraftPreview(null);
    }

    public void V0(boolean z) {
        if (this.y2 == null || !this.X3) {
            return;
        }
        tv1 tv1Var = this.c0;
        if (tv1Var != null) {
            pm.r(tv1Var);
        }
        this.X3 = false;
        this.Y3 = false;
        if (this.Z3) {
            this.g9.a(false, z);
        }
    }

    public final void V1(boolean z, boolean z2) {
        uy1 uy1Var;
        hx1 hx1Var;
        fw1 fw1Var;
        hw1 hw1Var = this.U0;
        if (hw1Var != null) {
            if (this.o3 || ((fw1Var = this.i1) != null && fw1Var.getVisibility() == 0)) {
                this.h = 0.0f;
                this.n = 0.0f;
                F2();
                z2 = false;
            }
            uy1 uy1Var2 = uy1.f;
            uy1 uy1Var3 = uy1.e;
            if (!z || this.X2 != 0) {
                ay1 ay1Var = this.Y0;
                int i = ay1Var == null ? rd7.f1().getInt("selected_page", 0) : ay1Var.getCurrentPage();
                uy1Var = (i == 0 || !((this.B3 || this.C3) && ((hx1Var = this.I0) == null || TextUtils.isEmpty(hx1Var.getText())))) ? uy1Var3 : i == 1 ? uy1.c : uy1Var2;
            } else if (!this.D0) {
                return;
            } else {
                uy1Var = uy1.d;
            }
            if (!this.D0 && uy1Var == uy1Var3) {
                uy1Var3 = uy1Var2;
            } else if (this.b || uy1Var == uy1Var3) {
                uy1Var3 = uy1Var;
            }
            hw1Var.j(uy1Var3, z2);
            if (uy1Var3 == uy1Var2 && this.Y0 == null) {
                ut6.e0(this.U).Z0(true, true, false, 0);
                ArrayList arrayList = rd7.w1(this.U).D3;
                int min = Math.min(10, arrayList.size());
                for (int i2 = 0; i2 < min; i2++) {
                    lw3.k((CharSequence) arrayList.get(i2));
                }
            }
        }
    }

    public final void V2(boolean z) {
        q33 q33Var;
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
            r92 I0 = I0();
            if (I0 != null) {
                I0.setInputBubbleExtraAlpha(0.0f);
            }
            qw1 qw1Var = this.N0;
            if (qw1Var != null) {
                qw1Var.invalidate();
            }
        }
        if (this.G7) {
            this.H7 = z;
            if (!z && (lVar = this.G2) != null) {
                lVar.h();
            }
            if (z) {
                q33Var = q33.g;
                f = 1.0f;
            } else {
                q33Var = q33.h;
                f = 0.0f;
            }
            LinearLayout linearLayout = this.d;
            if (linearLayout != null) {
                ViewPropertyAnimator startDelay = linearLayout.animate().alpha(z ? 0.0f : 1.0f).setStartDelay(z ? 0L : 110L);
                c = 1;
                f2 = f;
                startDelay.setDuration(z ? 80L : 180L).setInterpolator(q33Var).start();
            } else {
                c = 1;
                f2 = f;
            }
            SlideTextView slideTextView = this.c2;
            if (slideTextView != null) {
                slideTextView.animate().alpha(z ? 0.0f : 1.0f).setStartDelay(z ? 0L : 110L).setDuration(z ? 80L : 180L).setInterpolator(q33Var).start();
            }
            byte b = 3;
            byte b2 = 2;
            byte b3 = 4;
            if (!z) {
                float f5 = f2;
                this.N7 = k3(this.N7, this.I7, f5, 0.3f, 0.06f, new zu1(this, b2));
                this.S7 = AnimationUtils.currentAnimationTimeMillis();
                this.O7 = k3(this.O7, this.J7, f5, 0.4f, 0.06f, new zu1(this, b));
                ValueAnimator valueAnimator2 = this.P7;
                float f6 = this.K7;
                if (z) {
                    f3 = 0.44f;
                    f4 = 0.22f;
                } else {
                    f3 = 0.38f;
                    f4 = 0.1f;
                }
                this.P7 = k3(valueAnimator2, f6, f5, f3, f4, new zu1(this, b3));
                ValueAnimator k3 = k3(this.Q7, this.L7, f5, 0.46f, 0.2f, new zu1(this, (byte) 5));
                this.Q7 = k3;
                if (z) {
                    return;
                }
                k3.addListener(new dw1(this, (byte) 13));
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
            ofFloat.addUpdateListener(new av1(this, f7, f8, f9, f10, (byte) 0));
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
            xc4.g(e, true);
        }
    }

    public final void W2() {
        r92 I0 = I0();
        boolean z = pm.B(M0(eve.X5)) < 0.5f;
        boolean z2 = s9 > 0.0f;
        zm0[] zm0VarArr = {I0 != null ? I0.r : null, this.V7, null};
        for (int i = 0; i < 3; i++) {
            zm0 zm0Var = zm0VarArr[i];
            if (zm0Var != null) {
                rm0 rm0Var = zm0Var.w;
                if (z2 && rm0Var != null && !(rm0Var instanceof sy1)) {
                    zm0Var.q(new sy1(rm0Var, z));
                } else if (!z2 && (rm0Var instanceof sy1)) {
                    zm0Var.q(((sy1) rm0Var).a);
                }
                zm0Var.updateColors();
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
        jw1 jw1Var = new jw1(this, getContext(), (byte) 2);
        this.p2 = jw1Var;
        tb9 tb9Var = new tb9(getContext());
        this.M2 = tb9Var;
        jw1Var.setImageDrawable(tb9Var);
        jw1 jw1Var2 = this.p2;
        int i = eve.Fl;
        PorterDuff.Mode mode = PorterDuff.Mode.MULTIPLY;
        ave aveVar = this.N4;
        fwe.s(jw1Var2, i, aveVar, mode);
        this.M2.a(R.drawable.input_bot2, false);
        this.p2.setScaleType(ImageView.ScaleType.CENTER);
        jw1 jw1Var3 = this.p2;
        int i2 = eve.c6;
        fwe.R(jw1Var3, eve.d0(M0(i2), 1, -1), null, fwe.M(i2), aveVar);
        this.p2.setVisibility(8);
        pm.Y3(this.p2, false, 0.1f, true, false);
        if (this.J8 && eve.h1(aveVar)) {
            a2(this.p2, true, this.H8);
        }
        this.h2.addView(this.p2, 0, f2i.o(44, 44));
        this.p2.setOnClickListener(new fv1(this, (byte) 18));
    }

    public final boolean X0() {
        wc wcVar = this.j7;
        return wcVar != null && wcVar.getVisibility() == 0;
    }

    public final void X1(CharSequence charSequence, boolean z) {
        hx1 hx1Var = this.I0;
        if (hx1Var != null) {
            this.J3 = true;
            hx1Var.setText(charSequence);
            this.I0.g(true);
            hx1 hx1Var2 = this.I0;
            hx1Var2.setSelection(hx1Var2.getText().length());
            this.J3 = false;
            iy1 iy1Var = this.R3;
            if (iy1Var != null) {
                iy1Var.E0(this.I0.getText(), true, z);
            }
        }
    }

    public final boolean X2() {
        return this.J7 >= 0.999f && this.K7 >= 0.999f;
    }

    public final void Y() {
        if (this.p0 == null) {
            pq0 pq0Var = new pq0(getContext());
            this.p0 = pq0Var;
            pq0Var.setOnClickListener(new fv1(this, (byte) 9));
            this.q2.addView(this.p0, f2i.d(-2, 32.0f, 83, 8.0f, 6.0f, 8.0f, 6.0f));
            pm.Y3(this.p0, false, 1.0f, true, false);
            pq0 pq0Var2 = this.p0;
            if (!pq0Var2.f) {
                pq0Var2.f = true;
                pq0Var2.h = 1.0f;
                pq0Var2.requestLayout();
                pq0Var2.invalidate();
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
            hx1 hx1Var = this.I0;
            if (hx1Var != null) {
                if (TextUtils.isEmpty(hx1Var.getCaption())) {
                    hx1 hx1Var2 = this.I0;
                    int M = pm.M(44.0f);
                    Layout layout = hx1Var2.getLayout();
                    if (layout != null) {
                        if (layout.getLineCount() > 0) {
                            if (layout.getLineCount() <= 1) {
                            }
                        }
                    }
                }
                return true;
            }
            if (md6.a0) {
                return true;
            }
        }
        return false;
    }

    public final void Y1(boolean z, boolean z2) {
        this.z3 = z;
        Q(z2);
    }

    public final float Y2() {
        return this.v8 ? q33.g.getInterpolation(Math.min(1.0f, (1.0f - this.M7) * 1.6f)) : Math.min(1.0f, (1.0f - this.M7) * 3.0f);
    }

    public final void Z() {
        if (this.f0 != null) {
            return;
        }
        NumberTextView numberTextView = new NumberTextView(getContext());
        this.f0 = numberTextView;
        numberTextView.setVisibility(8);
        this.f0.setTextSize(15);
        this.f0.setTextColor(M0(eve.s6));
        this.f0.setTypeface(pm.o());
        this.f0.setCenterAlign(true);
        addView(this.f0, Math.min(2, getChildCount()), f2i.d(44, 20.0f, 85, 3.0f, 0.0f, 0.0f, 44.0f));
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
            f7a f7aVar = this.t0;
            M = M2 + ((f7aVar == null || f7aVar.getVisibility() != 0) ? 0 : pm.M(18.0f));
        }
        this.L = f7 - (M * f4);
        p39 p39Var = this.k1;
        if (p39Var != null) {
            p39Var.setTranslationX(f7);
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
        fw1 fw1Var = this.s2;
        fw1Var.setTranslationX(f6);
        this.C1 = f3;
        fw1Var.setAlpha((1.0f - this.B1) * f3);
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
            w69 w69Var = this.l1;
            if (w69Var != null) {
                w69Var.setTranslationX(f8);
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
        int M0 = M0(eve.Je);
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

    @Override // rcb
    public final boolean a() {
        on3 on3Var = this.m1;
        return on3Var != null && on3Var.s();
    }

    public final void a0(boolean z) {
        if (this.x2 != null) {
            return;
        }
        qw1 qw1Var = new qw1(this, getContext(), this.N4);
        this.x2 = qw1Var;
        qw1Var.setContentDescription(md6.M0(2131751197, null));
        if (z) {
            bai.a(this.x2);
        }
        this.r2.addView(this.x2, f2i.e(44, 44, 85));
    }

    public final boolean a1() {
        return this.a1 || this.b1;
    }

    public final void a3(Canvas canvas, float f, float f2) {
        float f3;
        if (this.t8 == null) {
            n39 n39Var = new n39(R.raw.chat_audio_record_delete_outline, pm.M(28.0f), pm.M(28.0f), false, null);
            this.t8 = n39Var;
            n39Var.F(true);
            this.t8.setCallback(this);
        }
        this.t8.setColorFilter(new PorterDuffColorFilter(M0(eve.Pf), PorterDuff.Mode.SRC_IN));
        if (this.v8) {
            long uptimeMillis = SystemClock.uptimeMillis() - this.u8;
            f3 = (uptimeMillis < 130 ? q33.g.getInterpolation(uptimeMillis / 130.0f) * 8.0f : uptimeMillis < 1000 ? tm6.f(uptimeMillis - 130, 22.0f, 870.0f, 8.0f) : Math.min(52.0f, (((uptimeMillis - 1000) * 22.0f) / 250.0f) + 30.0f)) / 52.0f;
        } else {
            f3 = 0.0f;
        }
        this.t8.P(false, f3);
        float M = pm.M(28.0f) * f2;
        n39 n39Var2 = this.t8;
        RectF rectF = this.Y7;
        float f4 = M / 2.0f;
        n39Var2.setBounds((int) (rectF.centerX() - f4), (int) (rectF.centerY() - f4), (int) (rectF.centerX() + f4), (int) (rectF.centerY() + f4));
        this.t8.setAlpha((int) (f * 255.0f));
        this.t8.draw(canvas);
        if (f3 <= 0.0f || f3 >= 1.0f) {
            return;
        }
        invalidate();
    }

    @Override // xue
    public final void addColorKeys(HashSet hashSet) {
        hashSet.add(Integer.valueOf(eve.De));
        hashSet.add(Integer.valueOf(eve.Pf));
        hashSet.add(Integer.valueOf(eve.j7));
        hashSet.add(Integer.valueOf(eve.s6));
        hashSet.add(Integer.valueOf(eve.Nf));
        hashSet.add(Integer.valueOf(eve.Mf));
        hashSet.add(Integer.valueOf(eve.Je));
    }

    @Override // f2b
    public final boolean b() {
        ku1 ku1Var = this.H3;
        return ku1Var != null && ku1Var.T4();
    }

    public final void b0() {
        ay1 ay1Var = this.Y0;
        if (ay1Var != null && ay1Var.g1 != yhf.w0) {
            this.f2.removeView(ay1Var);
            ay1Var = null;
            this.Y0 = null;
        }
        if (ay1Var != null) {
            return;
        }
        ay1 ay1Var2 = new ay1(this, this.H3, this.A3, getContext(), this.V2, this.e2, this.l6, this.N4, this.X0, this.d9 != null);
        this.Y0 = ay1Var2;
        ay1Var2.z0 = true;
        if (!this.l6) {
            ay1Var2.updateColors();
        }
        this.Y0.G(true, this.B3, this.C3, true);
        this.Y0.setVisibility(8);
        this.Y0.setShowing(false);
        if (this.d9 != null) {
            ay1 ay1Var3 = this.Y0;
            ay1Var3.A0 = false;
            ay1Var3.setShouldDrawBackground(false);
            this.Y0.Z0 = true;
        }
        this.Y0.setDelegate(new ey1(this));
        this.Y0.setDragListener(new kkf(this));
        ay1 ay1Var4 = this.Y0;
        if (ay1Var4 != null) {
            ay1Var4.I(-this.I3, !this.D0, !this.b);
        }
        y();
        L();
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
        Q(false);
    }

    public final void b3(float f, long j, long j2) {
        ValueAnimator valueAnimator = this.i8;
        if (valueAnimator != null) {
            valueAnimator.cancel();
        }
        ValueAnimator ofFloat = ValueAnimator.ofFloat(this.h8, f);
        this.i8 = ofFloat;
        ofFloat.addUpdateListener(new zu1(this, (byte) 1));
        this.i8.setStartDelay(j);
        this.i8.setDuration(j2);
        this.i8.setInterpolator(q33.h);
        this.i8.start();
    }

    @Override // rcb
    public final void c(TextWatcher textWatcher) {
        hx1 hx1Var = this.I0;
        if (hx1Var != null) {
            hx1Var.addTextChangedListener(textWatcher);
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
        jw1 jw1Var = new jw1(this, getContext(), (byte) 3);
        this.W0 = jw1Var;
        jw1Var.setScaleType(ImageView.ScaleType.CENTER);
        jw1 jw1Var2 = this.W0;
        AnimatedArrowDrawable animatedArrowDrawable = new AnimatedArrowDrawable(M0(eve.Fl), false);
        this.x4 = animatedArrowDrawable;
        jw1Var2.setImageDrawable(animatedArrowDrawable);
        this.W0.setVisibility(8);
        this.W0.setScaleX(0.1f);
        this.W0.setScaleY(0.1f);
        this.W0.setAlpha(0.0f);
        jw1 jw1Var3 = this.W0;
        int i = eve.c6;
        fwe.R(jw1Var3, eve.d0(M0(i), 1, -1), null, fwe.M(i), this.N4);
        this.s2.addView(this.W0, f2i.e(44, 44, 85));
        this.W0.setOnClickListener(new fv1(this, (byte) 7));
        this.W0.setContentDescription(md6.M0(2131754879, "AccDescrExpandPanel"));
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
                ofFloat.addUpdateListener(new zu1(this, (byte) 7));
                this.S1.setDuration(200L);
                this.S1.setInterpolator(q33.g);
                this.S1.start();
                return;
            }
        }
        this.R1 = 0.0f;
        r92 I0 = I0();
        if (I0 != null) {
            I0.setInputBubbleExtraAlpha(1.0f);
        }
        fw1 fw1Var = this.i1;
        if (fw1Var != null) {
            fw1Var.invalidate();
        }
    }

    public final void c3() {
        hw1 hw1Var = this.U0;
        if (hw1Var != null && hw1Var.getAlpha() != 1.0f) {
            hw1Var.setAlpha(1.0f);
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
        p39 p39Var = this.k1;
        if (p39Var != null) {
            p39Var.setAlpha(1.0f);
        }
        ValueAnimator valueAnimator = this.i8;
        if (valueAnimator != null) {
            valueAnimator.cancel();
        }
        this.M7 = 1.0f;
        r92 I0 = I0();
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
        qw1 qw1Var = this.N0;
        if (qw1Var != null) {
            qw1Var.invalidate();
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
        post(new xu1(this, (byte) 9));
    }

    public final void d0() {
        if (this.I0 != null) {
            return;
        }
        Context context = getContext();
        ave aveVar = this.N4;
        hx1 hx1Var = new hx1(this, context, aveVar);
        this.I0 = hx1Var;
        int i = Build.VERSION.SDK_INT;
        byte b = 0;
        if (i >= 28) {
            hx1Var.setFallbackLineSpacing(false);
        }
        if (i >= 35) {
            this.I0.setLocalePreferredLineHeightForMinimumUsed(false);
        }
        this.I0.setDelegate(new uv1(this));
        ku1 ku1Var = this.H3;
        if (ku1Var == null || ku1Var.getParentLayout() == null || !((ActionBarLayout) ku1Var.getParentLayout()).b) {
            this.I0.setWindowView(this.G3.getWindow().getDecorView());
        } else {
            this.I0.setWindowView(ku1Var.getParentLayout().getWindow().getDecorView());
        }
        eub eubVar = ku1Var != null ? ku1Var.h : null;
        this.I0.setAllowTextEntitiesIntersection(v2());
        String string = Settings.Secure.getString(getContext().getContentResolver(), "default_input_method");
        int i2 = ((string == null || !string.startsWith("com.samsung")) && eubVar != null) ? 285212672 : TLObject.FLAG_28;
        this.I0.setIncludeFontPadding(false);
        this.I0.setImeOptions(i2);
        hx1 hx1Var2 = this.I0;
        int inputType = hx1Var2.getInputType() | 147456;
        this.a = inputType;
        hx1Var2.setInputType(inputType);
        G2(false);
        this.I0.setSingleLine(false);
        this.I0.setMaxLines(6);
        this.I0.setTextSize(1, 18.0f);
        this.I0.setGravity(80);
        this.I0.setPadding(0, pm.M(9.0f), 0, pm.M(10.0f));
        this.I0.setBackgroundDrawable(null);
        fwe.X(this.I0, eve.Fe, aveVar);
        fwe.G(this.I0, eve.Sc, aveVar);
        fwe.C(this.I0, eve.fg, aveVar);
        hx1 hx1Var3 = this.I0;
        int i3 = eve.Ge;
        fwe.A(hx1Var3, i3, aveVar);
        fwe.D(this.I0, i3, aveVar);
        fwe.v(this.I0, eve.He, aveVar);
        fwe.y(this.I0, eve.gg, aveVar);
        hx1 hx1Var4 = this.I0;
        boolean z = this.O4;
        FrameLayout.LayoutParams d = f2i.d(-1, -2.0f, 80, 52.0f, 0.0f, z ? 50.0f : 2.0f, 1.5f);
        fw1 fw1Var = this.q2;
        fw1Var.addView(hx1Var4, 1, d);
        sj9 sj9Var = new sj9(this.U, aveVar, getContext());
        this.u2 = sj9Var;
        sj9Var.setAllowActions(false);
        this.u2.setMaxHeight(pm.M(150.0f));
        this.u2.setMinHeight(pm.M(88.0f));
        this.u2.setVisibility(8);
        this.u2.setPadding(pm.M(8.0f), pm.M(9.0f), pm.M(8.0f), pm.M(10.0f));
        this.u2.setOnClickListener(new fv1(this, (byte) 11));
        fw1Var.addView(this.u2, 2, f2i.d(-1, -2.0f, 80, 44.0f, 0.0f, (z ? 50 : 2) - 8, 1.5f));
        x2();
        this.I0.setOnKeyListener(new ix1(this));
        this.I0.setOnEditorActionListener(new jx1(this, b));
        this.I0.addTextChangedListener(new kx1(this));
        this.I0.addTextChangedListener(new lx1(this));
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
        Q2(ku1Var != null && ku1Var.getFragmentBeginToShow());
        if (ku1Var != null) {
            ku1Var.N4(false, false);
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
        this.f8.setInterpolator(q33.h);
        this.f8.start();
    }

    @Override // fq7
    public final void didReceivedNotification(int i, int i2, Object... objArr) {
        qw1 qw1Var;
        nlb nlbVar;
        jlb O0;
        double d;
        byte[] bArr;
        jw1 jw1Var;
        int i3 = jq7.p2;
        if (i == jq7.g4) {
            if (i2 == this.U) {
                x2();
                return;
            }
            return;
        }
        if (i == jq7.d6) {
            if (i2 == this.U && objArr.length > 0 && ((Long) objArr[0]).longValue() == m()) {
                y2();
                return;
            }
            return;
        }
        if (i == jq7.r4) {
            ay1 ay1Var = this.Y0;
            if (ay1Var != null) {
                ay1Var.T.n1();
            }
            xx1 xx1Var = this.z2;
            if (xx1Var != null) {
                ArrayList arrayList = xx1Var.n;
                while (r2 < arrayList.size()) {
                    ((wr0) arrayList.get(r2)).invalidate();
                    r2++;
                }
            }
            hx1 hx1Var = this.I0;
            if (hx1Var != null) {
                hx1Var.postInvalidate();
                this.I0.q();
                return;
            }
            return;
        }
        if (i == jq7.m2) {
            if (((Integer) objArr[0]).intValue() == this.y3) {
                if (this.o3 && !this.e4 && !f()) {
                    this.e4 = true;
                    rd7.w1(this.V.a).U4(this.g1 ? 7 : 1, 0, this.I3, getThreadMessageId(), null);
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
        if (i == jq7.s) {
            hx1 hx1Var2 = this.I0;
            if (hx1Var2 == null || !hx1Var2.isFocused()) {
                return;
            }
            pm.x1(this.I0);
            return;
        }
        byte b = 5;
        if (i == jq7.o2 || i == i3) {
            if (((Integer) objArr[0]).intValue() == this.y3) {
                this.s7 = 0L;
                if (this.x3) {
                    this.x3 = false;
                    if (i != i3) {
                        L2(2, true);
                        return;
                    }
                    Integer num = (Integer) objArr[1];
                    if (num.intValue() == 4) {
                        b = 4;
                    } else if (this.g1 && num.intValue() == 5) {
                        b = 1;
                    } else if (num.intValue() != 0) {
                        b = num.intValue() == 6 ? (byte) 2 : (byte) 3;
                    }
                    if (b != 3) {
                        L2(b, true);
                        return;
                    }
                    return;
                }
                return;
            }
            return;
        }
        if (i == jq7.n2) {
            if (((Integer) objArr[0]).intValue() == this.y3) {
                boolean booleanValue = ((Boolean) objArr[1]).booleanValue();
                this.g1 = !booleanValue;
                ow1 ow1Var = this.f1;
                if (ow1Var != null) {
                    ow1Var.j(booleanValue ? uy1.a : uy1.b, true);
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
                ry1 ry1Var = this.c1;
                if (ry1Var != null) {
                    ry1Var.b(this.a2);
                }
                ny1 ny1Var = this.d2;
                if (ny1Var != null) {
                    ny1Var.e = false;
                    return;
                }
                return;
            }
            return;
        }
        if (i == jq7.q2) {
            this.x3 = false;
            this.T3 = null;
            this.W3 = null;
            long j = this.g1 ? 1500L : 800L;
            this.s7 = SystemClock.uptimeMillis() + j;
            pm.i3(new tv1(this, (byte) 9), j + 16);
            return;
        }
        if (i == jq7.r2) {
            this.s7 = 0L;
            this.T3 = null;
            this.W3 = null;
            ry1 ry1Var2 = this.c1;
            if (ry1Var2 != null) {
                ry1Var2.b(this.a2);
            }
            Q(true);
            this.x3 = true;
            L2(0, true);
            return;
        }
        if (i != jq7.t2) {
            if (i == jq7.v2) {
                if (this.G3 != null) {
                    this.G3.setVolumeControlStream(((Boolean) objArr[0]).booleanValue() ? 0 : TLObject.FLAG_31);
                    return;
                }
                return;
            }
            if (i == jq7.g2) {
                if (this.V3 == null || !MediaController.x().H(this.V3)) {
                    return;
                }
                n57 n57Var = MediaController.x().y0;
                n57 n57Var2 = this.V3;
                n57Var2.b0 = n57Var.b0;
                n57Var2.i0 = n57Var.i0;
                return;
            }
            if (i == jq7.B0) {
                hw1 hw1Var = this.U0;
                if (hw1Var != null) {
                    hw1Var.invalidate();
                    return;
                }
                return;
            }
            if (i == jq7.K) {
                if (((Boolean) objArr[6]).booleanValue()) {
                    return;
                }
                long longValue = ((Long) objArr[3]).longValue();
                Integer num2 = (Integer) objArr[1];
                if (longValue != this.I3 || (nlbVar = this.V2) == null || nlbVar.slowmode_seconds == 0 || n57.t3(num2.intValue()) || (O0 = rd7.w1(this.V.a).O0(Long.valueOf(this.V2.id))) == null || lc2.N(O0) || lc2.h0(O0)) {
                    return;
                }
                nlb nlbVar2 = this.V2;
                int currentTime = ConnectionsManager.getInstance(this.U).getCurrentTime();
                nlb nlbVar3 = this.V2;
                nlbVar2.slowmode_next_send_date = currentTime + nlbVar3.slowmode_seconds;
                nlbVar3.flags |= 262144;
                setSlowModeTimer(nlbVar3.slowmode_next_send_date);
                return;
            }
            if (i == jq7.p1) {
                if (this.V2 != null) {
                    T2();
                    return;
                }
                return;
            }
            if (i == jq7.u2) {
                this.T3 = null;
                this.W3 = null;
                L2(4, true);
                return;
            }
            if (i != jq7.U2) {
                if (i == jq7.b3) {
                    I2(true);
                    return;
                }
                if (i != jq7.o5) {
                    if (i == jq7.W3) {
                        r0();
                        return;
                    }
                    return;
                } else {
                    if (this.v2 && (qw1Var = this.N0) != null) {
                        qw1Var.setLocked(!yhf.h(this.U).p());
                    }
                    r0();
                    return;
                }
            }
            long longValue2 = ((Long) objArr[0]).longValue();
            khb khbVar = (khb) objArr[1];
            if (longValue2 == this.I3) {
                if (khbVar instanceof lhb) {
                    lhb lhbVar = (lhb) khbVar;
                    this.m0 = lhbVar.text;
                    this.n0 = lhbVar.url;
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
                tw1 tw1Var = this.j1;
                if (tw1Var != null) {
                    String str = this.U3;
                    tw1Var.a(false);
                    tw1Var.b = 0.0f;
                    tw1Var.c = 1.0f;
                    tw1Var.a = j2;
                    Utilities.e.b(new m0f(tw1Var, str, tw1Var.k0, b));
                    tw1Var.invalidate();
                    this.j1.setKeyframes(arrayList2);
                    this.j1.setVisibility(0);
                    this.j1.setMinProgressDiff(1000.0f / this.W3.r);
                    e1();
                }
                L2(3, true);
                Q(false);
                return;
            }
            this.T3 = (rsb) obj;
            this.U3 = (String) objArr[2];
            boolean z = objArr.length >= 4 && ((Boolean) objArr[3]).booleanValue();
            float floatValue = objArr.length >= 5 ? ((Float) objArr[4]).floatValue() : 0.0f;
            float floatValue2 = objArr.length >= 6 ? ((Float) objArr[5]).floatValue() : 1.0f;
            if (this.T3 == null) {
                iy1 iy1Var = this.R3;
                if (iy1Var != null) {
                    iy1Var.P(null, true, 0, 0, 0L);
                    return;
                }
                return;
            }
            e0();
            if (this.i1 != null) {
                lgc lgcVar = new lgc();
                lgcVar.out = true;
                lgcVar.id = 0;
                lgcVar.peer_id = new umc();
                umc umcVar = new umc();
                lgcVar.from_id = umcVar;
                ylc ylcVar = lgcVar.peer_id;
                long e = yhf.h(this.U).e();
                umcVar.user_id = e;
                ylcVar.user_id = e;
                lgcVar.date = (int) (System.currentTimeMillis() / 1000);
                lgcVar.message = "";
                lgcVar.attachPath = this.U3;
                kec kecVar = new kec();
                lgcVar.media = kecVar;
                kecVar.flags |= 3;
                kecVar.document = this.T3;
                lgcVar.flags |= 768;
                this.V3 = new n57(yhf.w0, lgcVar, false, true);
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
                    esb esbVar = this.T3.attributes.get(i5);
                    if (esbVar instanceof gsb) {
                        d = esbVar.duration;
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
                    esb esbVar2 = this.T3.attributes.get(i6);
                    if (esbVar2 instanceof gsb) {
                        bArr = esbVar2.waveform;
                        if (bArr == null || bArr.length == 0) {
                            bArr = MediaController.getWaveform(this.U3);
                            esbVar2.waveform = bArr;
                        }
                    } else {
                        i6++;
                    }
                }
                if (z && (jw1Var = this.j2) != null) {
                    this.n2 = 0.0f;
                    jw1Var.setAlpha(0.0f);
                    this.j2.setScaleX(0.0f);
                    this.j2.setScaleY(0.0f);
                }
                this.a2 = (long) (1000.0d * d);
                w69 w69Var = this.l1;
                String str2 = this.U3;
                if (!w69Var.W) {
                    w69Var.r = (float) d;
                    w69Var.s = floatValue;
                    w69Var.w = floatValue2;
                    w69Var.x = false;
                    w69Var.h.t(pm.h0((int) Math.round(Math.max(1.0d, d)), false, false), false, true);
                    w69Var.f.a(false, false);
                    aof aofVar = w69Var.n;
                    if (aofVar == null) {
                        aofVar = new aof();
                        w69Var.n = aofVar;
                        aofVar.N = new mq6((Object) w69Var, (byte) 15);
                    }
                    aofVar.i0(Uri.fromFile(new File(str2)), "other");
                    w69Var.i(false);
                    w69Var.O = 0;
                    w69Var.P = bArr;
                    Bitmap bitmap2 = w69Var.V0;
                    if (bitmap2 != null) {
                        bitmap2.recycle();
                        w69Var.V0 = null;
                    }
                    w69Var.Y0 = null;
                    w69Var.Z0 = false;
                    w69Var.S0 = -1;
                    w69Var.L0.a();
                    w69Var.K0.a();
                    w69Var.invalidate();
                }
                Q(false);
                if (z) {
                    h0();
                    i0();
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
                if (!z || !rd7.g1().getBoolean("design_voice_live_field", true) || this.Q2 || this.T3 == null) {
                    return;
                }
                G0().w();
            }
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
        ay1 ay1Var;
        w69 w69Var;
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
        r92 I0;
        zm0 zm0Var;
        rm0 rm0Var;
        boolean z2 = this.G7;
        RectF rectF = this.a8;
        if (z2) {
            e3(false);
            float i5 = Utilities.i(this.I7, 1.2f, -0.2f);
            RectF rectF2 = this.W7;
            float f7 = rectF2.left;
            RectF rectF3 = this.Z7;
            float A = vd4.A(rectF3.left, f7, i5, f7);
            float f8 = rectF2.top;
            float A2 = vd4.A(rectF3.top, f8, i5, f8);
            float f9 = rectF2.right;
            float A3 = vd4.A(rectF3.right, f9, i5, f9);
            float f10 = rectF2.bottom;
            float A4 = vd4.A(rectF3.bottom, f10, i5, f10);
            RectF rectF4 = this.X7;
            rectF4.set(A, A2, A3, A4);
            zm0 zm0Var2 = this.V7;
            if (zm0Var2 == null && this.N1 != null && (I0 = I0()) != null && (zm0Var = I0.r) != null && (rm0Var = zm0Var.w) != null) {
                zm0Var2 = this.N1.c(this, rm0Var, false);
                this.V7 = zm0Var2;
            }
            zm0 zm0Var3 = zm0Var2;
            if (zm0Var3 != null) {
                zm0Var3.s(rectF4.height() / 2.0f);
                zm0Var3.setBounds((int) rectF4.left, (int) rectF4.top, (int) rectF4.right, (int) rectF4.bottom);
                boolean z3 = this.v8;
                float f11 = this.M7;
                if (z3) {
                    f11 = Math.min(f11, 1.0f - p3());
                }
                if (f11 < 1.0f) {
                    f = 2.0f;
                    canvas2 = canvas;
                    int saveLayerAlpha = canvas2.saveLayerAlpha(rectF4.left - pm.M(4.0f), rectF4.top - pm.M(4.0f), rectF4.right + pm.M(4.0f), rectF4.bottom + pm.M(4.0f), (int) (f11 * 255.0f));
                    zm0Var3.setAlpha(jq7.d4);
                    zm0Var3.draw(canvas2);
                    canvas2.restoreToCount(saveLayerAlpha);
                } else {
                    canvas2 = canvas;
                    f = 2.0f;
                    zm0Var3.setAlpha(jq7.d4);
                    zm0Var3.draw(canvas2);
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
                        paint.setAlpha((int) dja.B(i6, 255.0f, 0.45f, 1.0f - p3()));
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
                    tw1 tw1Var = this.j1;
                    View view = (tw1Var == null || !(tw1Var.getParent() instanceof View)) ? null : (View) this.j1.getParent();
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
                    long f23 = dja.f(this.a2, 1000.0f, 1);
                    float M11 = pm.M(12.0f);
                    TextPaint textPaint = this.x7;
                    s98.n(textPaint, M11);
                    String format = String.format(Locale.US, "%d:%02d", Long.valueOf(f23 / 60), Long.valueOf(f23 % 60));
                    float O = pm.O(9.0f) + pm.O(24.0f) + textPaint.measureText(format);
                    float O2 = pm.O(22.0f);
                    float centerX = rectF7.centerX();
                    float centerY = rectF7.centerY();
                    RectF rectF9 = pm.P;
                    float f24 = O / f;
                    float f25 = O2 / f;
                    rectF9.set(centerX - f24, centerY - f25, centerX + f24, centerY + f25);
                    Paint paint4 = this.z7;
                    paint4.setColor(1711276032);
                    paint4.setAlpha((int) (102.0f * i6));
                    canvas2.drawRoundRect(rectF9, f25, f25, paint4);
                    float O3 = pm.O(1.0f) + ((pm.O(6.0f) + (pm.O(7.0f) + rectF9.left)) - pm.O(4.8f));
                    float O4 = pm.O(11.0f);
                    this.B7.rewind();
                    float f26 = O4 / f;
                    this.B7.moveTo(O3, centerY - f26);
                    this.B7.lineTo(pm.O(9.6f) + O3, centerY);
                    this.B7.lineTo(O3, f26 + centerY);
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
                    textPaint.setAlpha(jq7.d4);
                    a3(canvas2, i6, 1.0f);
                }
                ay1Var = this.Y0;
                if (ay1Var == null && ay1Var.getVisibility() == 0 && this.Y0.getStickersExpandOffset() != 0.0f) {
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
                    float f27 = this.M7;
                    if (z) {
                        f2 = 1.0f;
                    } else {
                        f2 = 1.0f;
                        f27 *= 1.0f - p3();
                    }
                    Z2(canvas2, rectF, f2, f27);
                    if (this.v8 && p3() < f2) {
                        invalidate();
                    }
                }
                if (this.M1 || (w69Var = this.l1) == null || w69Var.getTrimProgress() <= 0.0f) {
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
        ay1Var = this.Y0;
        if (ay1Var == null) {
        }
        super.dispatchDraw(canvas);
        if (this.G7) {
            e3(false);
            z = this.v8;
            float f272 = this.M7;
            if (z) {
            }
            Z2(canvas2, rectF, f2, f272);
            if (this.v8) {
                invalidate();
            }
        }
        if (this.M1) {
        }
    }

    @Override // android.view.ViewGroup
    public final boolean drawChild(Canvas canvas, View view, long j) {
        fw1 fw1Var = this.r2;
        if (view != fw1Var || !this.v8 || !this.G7) {
            boolean z = view == this.y2 || view == fw1Var;
            if (z) {
                float measuredHeight = getMeasuredHeight() - this.f9.f;
                canvas.save();
                if (view == fw1Var) {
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
        hw1 hw1Var = this.U0;
        if (hw1Var != null) {
            hw1Var.setAlpha(Y2());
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

    public final void e0() {
        if (this.i1 != null) {
            return;
        }
        fw1 fw1Var = new fw1(this, getContext(), (byte) 3);
        this.i1 = fw1Var;
        byte b = 0;
        fw1Var.setVisibility(this.T3 == null ? 8 : 0);
        this.i1.setFocusable(true);
        this.i1.setFocusableInTouchMode(true);
        this.i1.setClickable(true);
        this.q2.addView(this.i1, f2i.e(-1, 44, 80));
        p39 p39Var = new p39(getContext());
        this.k1 = p39Var;
        p39Var.setScaleType(ImageView.ScaleType.CENTER);
        this.k1.f(R.raw.chat_audio_record_delete_2, 28, 28, null);
        this.k1.getAnimatedDrawable().q0 = true;
        this.H5 = this.k1.getAnimatedDrawable();
        M2();
        this.k1.setContentDescription(md6.M0(2131751521, "Delete"));
        p39 p39Var2 = this.k1;
        int i = eve.c6;
        km9 d0 = eve.d0(M0(i), 1, -1);
        bwe M = fwe.M(i);
        ave aveVar = this.N4;
        fwe.R(p39Var2, d0, null, M, aveVar);
        this.i1.addView(this.k1, f2i.c(44.0f, 44));
        this.k1.setOnClickListener(new fv1(this, (byte) 17));
        tw1 tw1Var = new tw1(this, getContext());
        this.j1 = tw1Var;
        tw1Var.setVisibility(4);
        tw1 tw1Var2 = this.j1;
        tw1Var2.W = !this.l6;
        tw1Var2.setRoundFrames(true);
        this.j1.setDelegate(new uw1(this, b));
        this.i1.addView(this.j1, f2i.d(-1, -1.0f, 19, 56.0f, 0.0f, 8.0f, 0.0f));
        Context context = getContext();
        lpf lpfVar = new lpf(context);
        TextPaint textPaint = new TextPaint(1);
        lpfVar.d = textPaint;
        lpfVar.e = -1L;
        textPaint.setTextSize(pm.M(14.0f));
        lpfVar.b = context.getDrawable(R.drawable.tooltip_arrow);
        lpfVar.a = eve.Z(pm.M(5.0f), eve.v0(null, eve.bg, false));
        lpfVar.b();
        lpfVar.setTime(0);
        this.j1.setTimeHintView(lpfVar);
        this.e2.addView(lpfVar, f2i.d(-1, -2.0f, 80, 0.0f, 0.0f, 0.0f, 52.0f));
        w69 w69Var = new w69(getContext(), aveVar);
        this.l1 = w69Var;
        this.i1.addView(w69Var, f2i.d(-1, 32.0f, 19, 44.0f, 0.0f, 4.0f, 0.0f));
        H2(this.t7);
    }

    public final void e2(boolean z, boolean z2) {
        String M0;
        ow1 ow1Var = this.f1;
        if (ow1Var == null) {
            return;
        }
        boolean z3 = false;
        if (W0()) {
            z = false;
        }
        this.g1 = z;
        if (z2) {
            SharedPreferences g1 = rd7.g1();
            if (pth.y(this.I3)) {
                jlb O0 = rd7.w1(this.V.a).O0(Long.valueOf(-this.I3));
                if (lc2.T(O0) && !O0.megagroup) {
                    z3 = true;
                }
            }
            g1.edit().putBoolean(z3 ? "currentModeVideoChannel" : "currentModeVideo", z).apply();
        }
        ow1Var.j(this.g1 ? uy1.b : uy1.a, z2);
        ow1Var.setContentDescription(md6.M0(this.g1 ? 2131754731 : 2131754729, null));
        if (m0()) {
            M0 = md6.M0(2131754870, null);
        } else {
            M0 = md6.M0(this.g1 ? 2131754731 : 2131754729, null);
        }
        this.d1.setContentDescription(M0);
        o0();
        ny1 ny1Var = this.d2;
        if (ny1Var != null) {
            ny1Var.e(m0());
        }
        ow1Var.sendAccessibilityEvent(8);
    }

    public final boolean e3(boolean z) {
        a aVar;
        r92 I0 = I0();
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
        p39 p39Var = this.k1;
        if (p39Var != null && p39Var.getWidth() > 0 && (this.k1.getParent() instanceof View)) {
            ((View) this.k1.getParent()).getLocationInWindow(iArr2);
            M = (this.k1.getWidth() / 2.0f) + this.k1.getLeft() + (iArr2[0] - iArr[0]);
        }
        float M2 = pm.M(14.0f);
        this.Y7.set(M - M2, centerY - M2, M + M2, M2 + centerY);
        this.Z7.set(rectF.left, rectF.top, pm.M(22.0f) + width, rectF.bottom);
        this.a8.set(width - pm.M(19.0f), centerY - pm.M(19.0f), width + pm.M(19.0f), centerY + pm.M(19.0f));
        return true;
    }

    @Override // f2b
    public final boolean f() {
        ku1 ku1Var = this.H3;
        return ku1Var != null && ku1Var.f8();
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

    public final void f2(n57 n57Var, bu1 bu1Var, n57 n57Var2) {
        n57 n57Var3;
        ku1 ku1Var = this.H3;
        boolean z = (ku1Var == null || !ku1Var.d8() || this.M3 == n57Var2) ? false : true;
        if (n57Var != null) {
            if (this.O3 == null && (n57Var3 = this.e3) != this.L3) {
                this.O3 = n57Var3;
            }
            this.L3 = n57Var;
            this.N3 = bu1Var;
            this.M3 = n57Var2;
            if (ku1Var == null || !ku1Var.B4 || ku1Var.q4 != n57Var) {
                R1(n57Var, true, true);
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
        N(true);
        iy1 iy1Var = this.R3;
        i0d w0 = iy1Var != null ? iy1Var.w0() : null;
        MediaController x = MediaController.x();
        n57 threadMessage = getThreadMessage();
        x.q1 = n57Var;
        x.r1 = threadMessage;
        x.s1 = w0;
        G2(z);
    }

    public final boolean f3() {
        iy1 iy1Var;
        return q3() && (iy1Var = this.R3) != null && !iy1Var.G0() && this.I3 == yhf.h(this.U).e();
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
        float x3;
        int i5;
        int i6;
        float f10;
        float f11;
        float f12;
        float f13;
        float f14;
        float z;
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
            int M0 = M0(eve.Of) | (-16777216);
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
                iArr2[i12] = im2.f(f19, M0, i7);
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
            qta qtaVar = this.O5;
            if (qtaVar == null) {
                qtaVar = new qta(2400);
                this.O5 = qtaVar;
            }
            qtaVar.a();
            this.O5.e(false);
            qta qtaVar2 = this.O5;
            qtaVar2.u = iArr2;
            qtaVar2.t = true;
            qtaVar2.v = eve.I.o() ? 0.12f : 0.0f;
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
            boolean z2 = max3 < ((float) (-pm.M(150.0f)));
            this.P5 = z2 ? max3 : 0.0f;
            this.Q5 = AnimationUtils.currentAnimationTimeMillis();
            float f21 = z2 ? 0.12f : 0.2f;
            qta qtaVar3 = this.O5;
            qtaVar3.T = 0.0f;
            qtaVar3.S = 0.0f;
            float f22 = i22;
            float min = Math.min(1.0f, 1400.0f / f22);
            float f23 = pm.p;
            this.U5 = f17;
            boolean z3 = z2;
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
                            float y = b50.y(f32, 3.0f, f23, f12);
                            float y2 = b50.y(f28, 2.0f, f23, measuredHeight);
                            if (z3) {
                                z = B3(min2, f33, y, y2, max3, x3(i32 + 15));
                                f13 = f18;
                                f14 = f17;
                                this.O5.k(min2, f33, op1.g(x32, 0.2f, 0.38f, min2 - y, y), Math.min(f33, measuredHeight) - (((x34 * 10.0f) + 6.0f) * f23), y, y2, z, f35, w3(iArr6, y3(i28)));
                                qta qtaVar4 = this.O5;
                                float abs = (Math.abs(y - min2) * 1.35f) / z;
                                qtaVar4.f(Math.max(-abs, Math.min(abs, max3)));
                            } else {
                                f13 = f18;
                                f14 = f17;
                                z = dja.z(i33, 0.16f, 0.92f, (x3(i32 + 15) * 0.16f) + 0.5f);
                                this.O5.k(min2, f33, op1.g(x32, 0.25f, f25, f12 - min2, min2), Math.min(f33, measuredHeight) - (((x34 * 22.0f) + 8.0f) * f23), y, y2, z, f35, w3(iArr6, y3(i28)));
                            }
                            i24 = i29 + 1;
                            fArr2[i29] = (z * 0.95f) + f35;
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
                            float x38 = ((x3(i40 + 9) * 13.0f) + 7.0f) * f23 * (z3 ? 0.6f : 1.0f);
                            float f49 = x37 * 0.05f;
                            float f50 = f7;
                            float min4 = (Math.min(f49, 0.09f) * this.P5) + f43;
                            float y3 = b50.y(f45, 3.0f, f23, f39);
                            float y4 = b50.y(f41, 2.0f, f23, measuredHeight);
                            if (z3) {
                                f8 = f49;
                                f5 = max3;
                                x3 = B3(min4, f46, y3, y4, max3, x3(i40 + 10)) * 1.08f;
                                f4 = f23;
                                f9 = f6;
                                this.O5.k(min4, f46, op1.g(x35, 0.2f, 0.38f, min4 - y3, y3), Math.min(f46, measuredHeight) - (((x36 * 10.0f) + 6.0f) * f4), y3, y4, x3, f8, w3(iArr6, y3(i38)));
                                qta qtaVar5 = this.O5;
                                float abs2 = (Math.abs(y3 - min4) * 1.35f) / x3;
                                qtaVar5.f(Math.max(-abs2, Math.min(abs2, f5)));
                            } else {
                                f8 = f49;
                                f4 = f23;
                                f9 = f6;
                                f5 = max3;
                                x3 = (x3(i40 + 10) * 0.2f) + 0.56f;
                                this.O5.k(min4, f46, op1.g(x35, 0.25f, 0.3f, f39 - min4, min4), Math.min(f46, measuredHeight) - (((x36 * 22.0f) + 8.0f) * f4), y3, y4, x3, f8, w3(iArr6, y3(i38)));
                            }
                            qta qtaVar6 = this.O5;
                            int i42 = qtaVar6.D;
                            int i43 = ((i42 + r15) - 1) % qtaVar6.c;
                            qtaVar6.x[i43] = f50 * x38;
                            qtaVar6.y[i43] = f9 * x38;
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
            if (z3) {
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
            ofFloat.addUpdateListener(new gv1(this, this.d2, pm.M(3.0f) + pm.M(12.0f), this.F2));
            ofFloat.addListener(new cw1(this));
            return ofFloat;
        } catch (Throwable unused) {
            return null;
        }
    }

    public final boolean g1() {
        return f() || this.i9.f;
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
                ofFloat.addUpdateListener(new zu1(this, (byte) 11));
                this.z0.addListener(new cw1(this, z2, b));
                this.z0.setDuration(220L);
                this.z0.setInterpolator(q33.f);
                this.z0.start();
            } else {
                this.A0 = z2 ? 1.0f : 0.0f;
                ay1 ay1Var = this.Y0;
                if (ay1Var != null) {
                    ay1Var.Y();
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

    public pu1 getBotWebViewButton() {
        if (this.o0 == null) {
            pu1 pu1Var = new pu1(getContext());
            this.o0 = pu1Var;
            pu1Var.setVisibility(8);
            Y();
            this.o0.setBotMenuButton(this.p0);
            this.q2.addView(this.o0, f2i.e(-1, -1, 80));
        }
        return this.o0;
    }

    public int getCursorPosition() {
        hx1 hx1Var = this.I0;
        if (hx1Var == null) {
            return 0;
        }
        return hx1Var.getSelectionStart();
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

    @Override // rcb
    public float getEditFieldBottomOffset() {
        if (this.I0 == null) {
            return 0.0f;
        }
        return ((FrameLayout.LayoutParams) r1.getLayoutParams()).bottomMargin - pm.M(1.5f);
    }

    @Override // rcb
    public Editable getEditText() {
        hx1 hx1Var = this.I0;
        if (hx1Var == null) {
            return null;
        }
        return hx1Var.getText();
    }

    public n57 getEditingMessageObject() {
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

    public d24 getEmojiView() {
        return this.Y0;
    }

    public float getExitTransition() {
        return this.d5;
    }

    @Override // rcb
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
        r57 r57Var;
        p57 p57Var;
        ku1 ku1Var = this.H3;
        int size = (ku1Var == null || (r57Var = ku1Var.C5) == null || (p57Var = r57Var.b) == null) ? 0 : p57Var.g.size();
        hx1 hx1Var = this.I0;
        if (hx1Var == null || TextUtils.isEmpty(hx1Var.getText())) {
            if (this.V3 == null) {
            }
            size++;
        } else {
            String obj = this.I0.getText().toString();
            kp3 kp3Var = u6a.M;
            String trim = obj.trim();
            if (trim.length() != 0) {
                while (obj.startsWith("\n")) {
                    obj = obj.substring(1);
                }
                while (obj.endsWith("\n")) {
                    obj = sr2.n(1, 0, obj);
                }
                trim = obj;
            }
            int x1 = rd7.w1(this.V.a).x1();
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
        ry1 ry1Var = this.c1;
        if (ry1Var == null || !ry1Var.a) {
            return 0L;
        }
        return ry1Var.d;
    }

    public n57 getReplyingMessageObject() {
        return this.L3;
    }

    public int getRestingFieldHeight() {
        hx1 hx1Var = this.I0;
        if (hx1Var == null) {
            return pm.M(44.0f);
        }
        FrameLayout.LayoutParams layoutParams = (FrameLayout.LayoutParams) hx1Var.getLayoutParams();
        return Math.max(pm.M(44.0f), this.I0.getLineHeight() + this.I0.getPaddingBottom() + this.I0.getPaddingTop() + layoutParams.topMargin + layoutParams.bottomMargin);
    }

    public int getSelectionLength() {
        hx1 hx1Var = this.I0;
        if (hx1Var == null) {
            return 0;
        }
        try {
            return hx1Var.getSelectionEnd() - this.I0.getSelectionStart();
        } catch (Exception e) {
            xc4.g(e, true);
            return 0;
        }
    }

    public View getSendButton() {
        return getSendButtonInternal().getVisibility() == 0 ? getSendButtonInternal() : this.d1;
    }

    public View getSendButtonInternal() {
        return this.N0;
    }

    public s77 getSendMessageSuggestionParams() {
        ku1 ku1Var = this.H3;
        if (ku1Var != null) {
            return ku1Var.D5;
        }
        return null;
    }

    public long getSendMonoForumPeerId() {
        ku1 ku1Var = this.H3;
        if (ku1Var != null) {
            return ku1Var.t7();
        }
        return 0L;
    }

    public f7a getSenderSelectView() {
        return this.t0;
    }

    public gla getSizeNotifierLayout() {
        return this.e2;
    }

    public float getSlideToCancelProgress() {
        return this.a5;
    }

    public CharSequence getSlowModeTimer() {
        if (this.K0 > 0) {
            return ((nka) this.J0.c).getText();
        }
        return null;
    }

    public long getStarsPrice() {
        ku1 ku1Var = this.H3;
        return ku1Var != null ? ku1Var.getMessagesController().Q1(ku1Var.a()) : rd7.w1(this.U).Q1(this.I3);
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

    public h1d getTextWithEntities() {
        h1d h1dVar = new h1d();
        CharSequence[] charSequenceArr = {new SpannableStringBuilder(getEditText())};
        h1dVar.entities = ut6.e0(yhf.w0).Z(charSequenceArr, true, true);
        h1dVar.text = charSequenceArr[0].toString();
        return h1dVar;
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

    public wcf getTrendingStickersAlert() {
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
        gla glaVar = this.e2;
        if (lVar == null) {
            l lVar2 = new l(this, getContext());
            this.G2 = lVar2;
            lVar2.setVisibility(8);
            glaVar.addView(this.G2, f2i.e(-1, -2, 80));
        }
        if (this.F2 != null) {
            return;
        }
        RecordCircle recordCircle = new RecordCircle(getContext());
        this.F2 = recordCircle;
        recordCircle.setVisibility(8);
        glaVar.addView(this.F2, f2i.e(-1, -2, 80));
        n nVar = new n(this, getContext());
        this.U7 = nVar;
        glaVar.addView(nVar, glaVar.indexOfChild(this.F2), f2i.e(jq7.P2, jq7.P2, 51));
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
            iy1 iy1Var = this.R3;
            if (iy1Var != null) {
                iy1Var.L0();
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
            ex1 ex1Var = this.l4;
            final byte b4 = 0;
            gla glaVar = this.e2;
            if (z5) {
                if (z4) {
                    jq7.e().k(jq7.l1, 1);
                }
                int height = glaVar.getHeight();
                this.g2 = height;
                int M = ((((height - pm.m) - pm.n) - pm.M(6.0f)) - org.telegram.ui.ActionBar.a.getCurrentActionBarHeight()) - getHeight();
                this.v4 = M;
                if (this.J2 == 2) {
                    this.v4 = Math.min(M, pm.M(175.0f) + i);
                }
                if (this.d9 == null) {
                    this.Y0.getLayoutParams().height = this.v4;
                }
                glaVar.requestLayout();
                if (this.l6) {
                    glaVar.setForeground(new ub1(this));
                }
                hx1 hx1Var = this.I0;
                if (hx1Var != null) {
                    int selectionStart = hx1Var.getSelectionStart();
                    int selectionEnd = this.I0.getSelectionEnd();
                    hx1 hx1Var2 = this.I0;
                    hx1Var2.setText(hx1Var2.getText());
                    this.I0.setSelection(selectionStart, selectionEnd);
                }
                if (z2) {
                    AnimatorSet animatorSet2 = new AnimatorSet();
                    rbg rbgVar = this.d9;
                    int i2 = this.v4 - i;
                    if (rbgVar != null) {
                        animatorSet2.playTogether(ValueAnimator.ofInt(-i2), ValueAnimator.ofInt(-(this.v4 - i)), ObjectAnimator.ofFloat(this.x4, "animationProgress", 1.0f));
                    } else {
                        animatorSet2.playTogether(ObjectAnimator.ofInt(this, ex1Var, -i2), ObjectAnimator.ofInt(this.Y0, ex1Var, -(this.v4 - i)), ObjectAnimator.ofFloat(this.x4, "animationProgress", 1.0f));
                    }
                    animatorSet2.setDuration(300L);
                    animatorSet2.setInterpolator(q33.f);
                    if (this.d9 == null) {
                        ((ObjectAnimator) animatorSet2.getChildAnimations().get(0)).addUpdateListener(new ValueAnimator.AnimatorUpdateListener(this) { // from class: sv1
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
                    animatorSet2.addListener(new dw1(this, b3));
                    this.t4 = animatorSet2;
                    this.Y0.setLayerType(2, null);
                    epVar.d();
                    this.u4 = 0.0f;
                    glaVar.invalidate();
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
                rbg rbgVar2 = this.d9;
                if (rbgVar2 != null) {
                    ((vbg) rbgVar2).h(this.v4);
                }
            } else {
                if (z4) {
                    jq7.e().k(jq7.m1, 1);
                }
                if (z2) {
                    this.s4 = true;
                    AnimatorSet animatorSet3 = new AnimatorSet();
                    if (this.d9 != null) {
                        animatorSet3.playTogether(ValueAnimator.ofInt(0), ValueAnimator.ofInt(0), ObjectAnimator.ofFloat(this.x4, "animationProgress", 0.0f));
                    } else {
                        animatorSet3.playTogether(ObjectAnimator.ofInt(this, ex1Var, 0), ObjectAnimator.ofInt(this.Y0, ex1Var, 0), ObjectAnimator.ofFloat(this.x4, "animationProgress", 0.0f));
                    }
                    animatorSet3.setDuration(300L);
                    animatorSet3.setInterpolator(q33.f);
                    if (this.d9 == null) {
                        ((ObjectAnimator) animatorSet3.getChildAnimations().get(0)).addUpdateListener(new ValueAnimator.AnimatorUpdateListener(this) { // from class: sv1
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
                    glaVar.invalidate();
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
                    glaVar.requestLayout();
                    glaVar.setForeground(null);
                    glaVar.setWillNotDraw(false);
                    AnimatedArrowDrawable animatedArrowDrawable2 = this.x4;
                    if (animatedArrowDrawable2 != null) {
                        animatedArrowDrawable2.setAnimationProgress(0.0f);
                    }
                }
                rbg rbgVar3 = this.d9;
                if (rbgVar3 != null) {
                    ((vbg) rbgVar3).h(i);
                }
            }
            jw1 jw1Var = this.W0;
            if (jw1Var != null) {
                if (this.r4) {
                    jw1Var.setContentDescription(md6.M0(2131754889, "AccDescrCollapsePanel"));
                } else {
                    jw1Var.setContentDescription(md6.M0(2131754879, "AccDescrExpandPanel"));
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

    public final void i(dsb dsbVar) {
        ut6.e0(this.U).c(dsbVar, (int) (System.currentTimeMillis() / 1000), true);
        ay1 ay1Var = this.Y0;
        if (ay1Var == null || dsbVar == null) {
            return;
        }
        boolean isEmpty = ay1Var.m1.isEmpty();
        ay1Var.W();
        if (isEmpty) {
            ay1Var.X(false);
        }
    }

    public final void i0() {
        if (this.h1 != null || getContext() == null) {
            return;
        }
        c6 c6Var = new c6(getContext(), (byte) 6);
        this.h1 = c6Var;
        c6Var.setClipChildren(false);
        this.h1.setVisibility(8);
        this.q2.addView(this.h1, f2i.c(44.0f, -1));
        this.h1.setOnTouchListener(new s8((byte) 26));
        c6 c6Var2 = this.h1;
        SlideTextView slideTextView = new SlideTextView(getContext());
        this.c2 = slideTextView;
        c6Var2.addView(slideTextView, f2i.d(-1, -1.0f, 0, 45.0f, 0.0f, 0.0f, 0.0f));
        LinearLayout linearLayout = new LinearLayout(getContext());
        this.d = linearLayout;
        linearLayout.setOrientation(0);
        this.d.setPadding(pm.M(13.0f), 0, 0, 0);
        this.d.setFocusable(false);
        LinearLayout linearLayout2 = this.d;
        ny1 ny1Var = new ny1(this, getContext());
        this.d2 = ny1Var;
        linearLayout2.addView(ny1Var, f2i.t(28, 28, 16, 0, 0, 0, 0));
        this.d2.e(m0());
        this.d2.setOnClickListener(new fv1(this, (byte) 0));
        LinearLayout linearLayout3 = this.d;
        ry1 ry1Var = new ry1(this, getContext());
        this.c1 = ry1Var;
        linearLayout3.addView(ry1Var, f2i.t(-1, -1, 16, 6, 0, 0, 0));
        this.h1.addView(this.d, f2i.e(-1, -1, 16));
    }

    public final void i1(dsb dsbVar, String str, j57 j57Var, boolean z, int i, int i2, Object obj, Long l, boolean z2) {
        if (this.K0 > 0 && !f()) {
            iy1 iy1Var = this.R3;
            if (iy1Var != null) {
                py1 py1Var = this.J0;
                iy1Var.R0(py1Var, ((nka) py1Var.c).getText(), true);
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
        iy1 iy1Var2 = this.R3;
        i0d w0 = iy1Var2 != null ? iy1Var2.w0() : null;
        u6a B = u6a.B(this.U);
        long j = this.I3;
        n57 n57Var = this.L3;
        n57 threadMessage = getThreadMessage();
        bu1 bu1Var = this.N3;
        boolean z3 = obj instanceof jpd;
        ku1 ku1Var = this.H3;
        B.t0(dsbVar, str, j, n57Var, threadMessage, w0, bu1Var, j57Var, z, i, i2, z3, obj, ku1Var != null ? ku1Var.h7() : null, l.longValue(), getSendMonoForumPeerId(), getSendMessageSuggestionParams());
        iy1 iy1Var3 = this.R3;
        if (iy1Var3 != null) {
            iy1Var3.P(null, true, i, 0, 0L);
        }
        if (z2) {
            setFieldText("");
        }
        ut6.e0(this.U).d(0, obj, dsbVar, (int) (System.currentTimeMillis() / 1000), false);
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
                int i = eve.Fl;
                PorterDuff.Mode mode = PorterDuff.Mode.MULTIPLY;
                ave aveVar = this.N4;
                fwe.s(imageView3, i, aveVar, mode);
                this.o2.setImageResource(R.drawable.input_suggest_paid_24);
                ImageView imageView4 = this.o2;
                int i2 = eve.c6;
                fwe.R(imageView4, eve.d0(M0(i2), 1, -1), null, fwe.M(i2), aveVar);
                if (this.o9) {
                    this.o2.setTranslationX(pm.M(42.0f));
                    this.r2.addView(this.o2, f2i.d(44, 44.0f, 85, 0.0f, 0.0f, 50.0f, 0.0f));
                } else {
                    this.h2.addView(this.o2, 0, f2i.o(44, 44));
                }
                this.o2.setOnClickListener(new fv1(this, b));
                this.o2.setContentDescription(md6.M0(2131754917, null));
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
            ofFloat.addUpdateListener(new zu1(this, (byte) 16));
            this.q5.addListener(new cw1(this, z, b));
            this.q5.setDuration(220L);
            this.q5.setInterpolator(q33.h);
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
            Q(true);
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
            r92 I0 = I0();
            if (I0 != null && !this.v8) {
                I0.setInputBubbleExtraAlpha(1.0f);
            }
            n3(this.v8 ? Math.max(0L, 1000 - (SystemClock.uptimeMillis() - this.u8)) : 0L);
        }
    }

    public final void j(dsb dsbVar) {
        b0();
        ay1 ay1Var = this.Y0;
        int i = ay1Var.g1;
        ut6.e0(i).d(0, null, dsbVar, (int) (System.currentTimeMillis() / 1000), false);
        boolean isEmpty = ay1Var.n1.isEmpty();
        ay1Var.n1 = ut6.e0(i).k0(0, true);
        w14 w14Var = ay1Var.C0;
        if (w14Var != null) {
            w14Var.f();
        }
        if (isEmpty) {
            ay1Var.X(false);
        }
    }

    public final void j0() {
        if (this.B2 != null || this.H3 == null) {
            return;
        }
        Drawable mutate = getContext().getResources().getDrawable(R.drawable.input_calendar1).mutate();
        Drawable mutate2 = getContext().getResources().getDrawable(R.drawable.input_calendar2).mutate();
        int i = eve.Fl;
        PorterDuff.Mode mode = PorterDuff.Mode.MULTIPLY;
        ave aveVar = this.N4;
        fwe.x(this, mutate, i, aveVar, mode);
        fwe.x(this, mutate2, eve.Uf, aveVar, mode);
        mm2 mm2Var = new mm2(mutate, mutate2);
        rw1 rw1Var = new rw1(this, getContext());
        this.B2 = rw1Var;
        rw1Var.setImageDrawable(mm2Var);
        this.B2.setVisibility(8);
        this.B2.setContentDescription(md6.M0(2131745377, null));
        this.B2.setScaleType(ImageView.ScaleType.CENTER);
        rw1 rw1Var2 = this.B2;
        int i2 = eve.c6;
        fwe.R(rw1Var2, eve.d0(M0(i2), 1, -1), null, fwe.M(i2), aveVar);
        this.q2.addView(this.B2, 2, f2i.e(44, 44, 85));
        this.B2.setOnClickListener(new fv1(this, (byte) 5));
        this.B2.setTranslationX(0.0f);
    }

    public final void j1(q7c q7cVar) {
        ku1 ku1Var;
        boolean z = this.L3 != null && (ku1Var = this.H3) != null && ku1Var.B4 && ku1Var.b() == ((long) this.L3.j1());
        n57 n57Var = ((this.L3 == null || z) && !hr0.d(this.U, this.I3)) ? pth.y(this.I3) ? this.e3 : null : this.L3;
        n57 n57Var2 = this.L3;
        if (n57Var2 == null || z) {
            n57Var2 = this.e3;
        }
        boolean w0 = w0(q7cVar, n57Var, n57Var2, null);
        if (this.L3 == null || z) {
            n57 n57Var3 = this.e3;
            if (n57Var3 != null && n57Var3.k.reply_markup.single_use) {
                if (w0) {
                    w1();
                } else {
                    p2(0, 0, true, true);
                }
                rd7.w1(this.U).d4.edit().putInt("answered_" + getTopicKeyString(), this.e3.j1()).commit();
            }
        } else {
            w1();
            R1(this.O3, true, false);
        }
        iy1 iy1Var = this.R3;
        if (iy1Var != null) {
            iy1Var.P(null, true, 0, 0, 0L);
        }
    }

    public final void j2(boolean z, boolean z2) {
        cxf cxfVar;
        if (!this.M1 || (cxfVar = this.V1) == null) {
            this.W1 = false;
            return;
        }
        if (this.W1 == z && z2) {
            return;
        }
        this.W1 = z;
        w69 w69Var = this.l1;
        if (w69Var != null) {
            cxfVar.c(Math.round(Math.max(1.0f, (w69Var.w - w69Var.s) * w69Var.r)));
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
            ofFloat.addUpdateListener(new zu1(this, (byte) 17));
            this.Y1.setDuration(360L);
            this.Y1.setInterpolator(q33.h);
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

    public final void k(ImageView imageView) {
        if (imageView != null) {
            ArrayList arrayList = this.K8;
            if (arrayList.contains(imageView)) {
                return;
            }
            arrayList.add(imageView);
            if (this.J8 && eve.h1(this.N4)) {
                imageView.setLayerType(2, this.H8);
            }
        }
    }

    public final void k0() {
        if (this.t0 != null || getContext() == null) {
            return;
        }
        f7a f7aVar = new f7a(getContext());
        ImageReceiver imageReceiver = new ImageReceiver(f7aVar);
        f7aVar.a = imageReceiver;
        f7aVar.b = new md0((ave) null);
        f7aVar.d = new Paint(1);
        Paint paint = new Paint(1);
        f7aVar.e = paint;
        imageReceiver.o0(pm.M(28.0f));
        paint.setStrokeWidth(pm.M(2.0f));
        paint.setStrokeCap(Paint.Cap.ROUND);
        paint.setStyle(Paint.Style.STROKE);
        f7aVar.updateColors();
        f7aVar.setContentDescription(md6.a0("AccDescrSendAsPeer", null, 2131754770, ""));
        this.t0 = f7aVar;
        f7aVar.setOnClickListener(new fv1(this, (byte) 2));
        this.t0.setVisibility(8);
        this.q2.addView(this.t0, f2i.d(36, 36.0f, 83, 4.66f, 4.0f, 4.66f, 4.0f));
    }

    public final sd k1() {
        sd sdVar = new sd(getContext());
        Drawable drawable = (Drawable) sdVar.b;
        sdVar.setBounds(0, 0, drawable.getIntrinsicWidth(), drawable.getIntrinsicHeight());
        pm.i3(new rd(sdVar, (byte) 2), 160L);
        return sdVar;
    }

    public final void k2(boolean z) {
        ku1 ku1Var;
        on3 on3Var;
        byte b = 1;
        boolean z2 = (z || this.v2) && (ku1Var = this.H3) != null && !ku1Var.B() && ((on3Var = this.m1) == null || !on3Var.q()) && !X0();
        if (this.w6 != z2) {
            if (z2) {
                rd7.w1(this.U).U1().b();
            }
            this.w6 = z2;
            ImageView imageView = this.l2;
            imageView.setVisibility(0);
            imageView.animate().alpha(z2 ? 1.0f : 0.0f).scaleX(z2 ? 1.0f : 0.6f).scaleY(z2 ? 1.0f : 0.6f).setInterpolator(q33.h).setDuration(420L).withEndAction(new hv1(this, z2, b)).start();
            if (!z2) {
                yh5 yh5Var = this.Q;
                if (yh5Var != null) {
                    yh5Var.f(true);
                    this.Q = null;
                    return;
                }
                return;
            }
            sd sdVar = this.k2;
            Objects.requireNonNull(sdVar);
            imageView.postDelayed(new rd(sdVar, (byte) 1), 220L);
            yh5 yh5Var2 = this.Q;
            if (yh5Var2 != null) {
                yh5Var2.f(true);
                this.Q = null;
            }
            if (rd7.g1().getInt("aihintshown", 0) < 3) {
                yh5 yh5Var3 = new yh5(getContext(), 3);
                this.Q = yh5Var3;
                yh5Var3.r(true);
                this.Q.v(md6.M0(2131754989, null));
                setHintGlass(this.Q);
                this.Q.q(0.0f, (imageView.getWidth() / 2.0f) + pm.M(4.0f));
                addView(this.Q, f2i.d(-1, 200.0f, 48, 0.0f, -196.0f, 0.0f, 0.0f));
                yh5 yh5Var4 = this.Q;
                yh5Var4.u0 = new nv1(this, yh5Var3, b);
                yh5Var4.d = 4000L;
                yh5Var4.y();
                rd7.g1().edit().putInt("aihintshown", rd7.g1().getInt("aihintshown", 0) + 1).apply();
            }
        }
    }

    public final void l(boolean z) {
        ku1 ku1Var;
        if (this.C6 >= 0) {
            ConnectionsManager.getInstance(this.U).cancelRequest(this.C6, true);
            this.C6 = -1;
        }
        sw1 sw1Var = this.F6;
        if (sw1Var != null) {
            pm.r(sw1Var);
            this.F6 = null;
        }
        this.D6 = false;
        od odVar = this.A6;
        if (odVar != null) {
            odVar.e(false);
        }
        n();
        if (!z || (ku1Var = this.H3) == null) {
            return;
        }
        d41.b0(ku1Var).Q(R.raw.error, 36, "Couldn't rewrite the message. It wasn't sent.").j();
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
        hx1 hx1Var = this.I0;
        Editable text = hx1Var != null ? hx1Var.getText() : null;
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
        SharedPreferences g1 = rd7.g1();
        if (g1.getInt(sb2, 0) < 2) {
            yh5 yh5Var = this.I6;
            if (yh5Var != null && yh5Var.c0 && this.J6 == z) {
                return;
            }
            byte b2 = 1;
            g1.edit().putInt(sb2, g1.getInt(sb2, 0) + 1).apply();
            this.J6 = z;
            yh5 yh5Var2 = this.I6;
            if (yh5Var2 != null) {
                yh5Var2.f(true);
                this.I6 = null;
            }
            yh5 yh5Var3 = new yh5(getContext(), 3);
            this.I6 = yh5Var3;
            yh5Var3.s(13.0f);
            setHintGlass(yh5Var3);
            yh5Var3.r(true);
            yh5Var3.v(pm.X2(md6.M0(z ? 2131755005 : 2131755006, null)));
            addView(yh5Var3, f2i.d(-1, 200.0f, 48, 0.0f, 0.0f, 0.0f, 0.0f));
            D1(yh5Var3);
            getViewTreeObserver().addOnPreDrawListener(new y(this, yh5Var3, b2));
            yh5Var3.u0 = new nv1(this, yh5Var3, b);
            yh5Var3.d = 3500L;
            yh5Var3.y();
        }
    }

    public final long m() {
        ku1 ku1Var = this.H3;
        return ku1Var != null ? ku1Var.a() : this.I3;
    }

    public final boolean m0() {
        if (this.o1) {
            return (this.W2 && this.g1) ? false : true;
        }
        return false;
    }

    public final void m2() {
        ku1 ku1Var = this.H3;
        if (ku1Var == null || !lc2.V(ku1Var.e)) {
            return;
        }
        d41.b0(ku1Var).f(rd7.w1(this.U).r4.z1.f(), new xu1(this, (byte) 13)).j();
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
        tw1 tw1Var = this.j1;
        if (tw1Var == null || tw1Var.getWidth() <= 0 || tw1Var.getHeight() <= 0 || !tw1Var.isShown()) {
            return;
        }
        try {
            this.w8 = Bitmap.createBitmap(tw1Var.getWidth(), tw1Var.getHeight(), Bitmap.Config.ARGB_8888);
            tw1Var.draw(new Canvas(this.w8));
            tw1Var.getLocationInWindow(iArr2);
            getLocationInWindow(iArr);
            rectF2.set(iArr2[0] - iArr[0], iArr2[1] - iArr[1], r7 + tw1Var.getWidth(), (iArr2[1] - iArr[1]) + tw1Var.getHeight());
            rectF.set(rectF2);
            if (tw1Var.a0) {
                tw1Var.g(rectF);
                float e = tw1Var.e();
                rectF.left = e;
                rectF.right = Math.max(e, tw1Var.f());
                rectF.offset(rectF2.left, rectF2.top);
            }
        } catch (Throwable unused) {
            this.w8 = null;
        }
    }

    public final void n() {
        od odVar = this.A6;
        if (odVar == null || !odVar.d) {
            return;
        }
        odVar.d = false;
        odVar.d();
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

    public final void n1() {
        l(false);
        twf twfVar = this.u1;
        byte b = 1;
        if (twfVar != null) {
            twfVar.i("destroy", true);
            wwf wwfVar = twfVar.h;
            if (wwfVar != null) {
                pm.F2(wwfVar);
                twfVar.h = null;
            }
            jwf jwfVar = twfVar.R;
            if (jwfVar != null) {
                pm.F2(jwfVar);
                twfVar.R = null;
            }
            this.u1 = null;
        }
        if (this.p1) {
            this.p1 = false;
            DictationAsr.t0(this.t1);
        }
        on3 on3Var = this.m1;
        if (on3Var != null) {
            DictationAsr.t0(on3Var.q0);
            on3Var.n();
            xo3 xo3Var = on3Var.I;
            if (xo3Var != null) {
                xo3Var.a();
            }
            r92 r92Var = on3Var.e0;
            if (r92Var != null) {
                r92Var.f = null;
            }
            pm.F2(on3Var.s);
            pm.F2(on3Var.w);
            this.m1 = null;
        }
        w69 w69Var = this.l1;
        if (w69Var != null) {
            w69Var.W = true;
            aof aofVar = w69Var.n;
            if (aofVar != null) {
                aofVar.t0(false);
                w69Var.n.l0();
                w69Var.n = null;
            }
        }
        if (this.l1 != null && this.T3 != null) {
            ut6 e0 = ut6.e0(this.U);
            long j = this.I3;
            ku1 ku1Var = this.H3;
            long b2 = (ku1Var == null || !ku1Var.B4) ? 0L : ku1Var.b();
            w69 w69Var2 = this.l1;
            float audioLeft = w69Var2 == null ? 0.0f : w69Var2.getAudioLeft();
            w69 w69Var3 = this.l1;
            e0.f2(audioLeft, w69Var3 == null ? 1.0f : w69Var3.getAudioRight(), j, b2);
        }
        this.Q2 = true;
        jq7.f(this.U).n(this, jq7.n2);
        jq7.f(this.U).n(this, jq7.q2);
        jq7.f(this.U).n(this, jq7.r2);
        jq7.f(this.U).n(this, jq7.o2);
        jq7.f(this.U).n(this, jq7.d6);
        jq7.f(this.U).n(this, jq7.g4);
        jq7.f(this.U).n(this, jq7.p2);
        jq7.f(this.U).n(this, jq7.m2);
        jq7.f(this.U).n(this, jq7.s);
        jq7.f(this.U).n(this, jq7.t2);
        jq7.f(this.U).n(this, jq7.v2);
        jq7.f(this.U).n(this, jq7.g2);
        jq7.f(this.U).n(this, jq7.B0);
        jq7.f(this.U).n(this, jq7.K);
        jq7.f(this.U).n(this, jq7.p1);
        jq7.f(this.U).n(this, jq7.u2);
        jq7.f(this.U).n(this, jq7.U2);
        jq7.f(this.U).n(this, jq7.b3);
        jq7.f(this.U).n(this, jq7.o5);
        jq7.f(this.U).n(this, jq7.W3);
        jq7.e().n(this, jq7.r4);
        ay1 ay1Var = this.Y0;
        if (ay1Var != null) {
            ay1Var.z();
        }
        tv1 tv1Var = this.L0;
        if (tv1Var != null) {
            pm.r(tv1Var);
            this.L0 = null;
        }
        PowerManager.WakeLock wakeLock = this.i3;
        if (wakeLock != null) {
            try {
                wakeLock.release();
                this.i3 = null;
            } catch (Exception e) {
                xc4.g(e, true);
            }
        }
        if (this.o3 && !this.g1) {
            pm.h3(new p9(this.G3, b));
        }
        gla glaVar = this.e2;
        if (glaVar != null) {
            glaVar.setDelegate(null);
        }
        yw1 yw1Var = this.u0;
        if (yw1Var != null) {
            yw1Var.e = false;
            yw1Var.dismiss();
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
        ofFloat.addUpdateListener(new zu1(this, (byte) 0));
        this.R7.setStartDelay(j);
        this.R7.setDuration(this.v8 ? 250L : 200L);
        this.R7.setInterpolator(this.v8 ? q33.j : q33.h);
        this.R7.addListener(new dw1(this, (byte) 14));
        this.R7.start();
    }

    public final ValueAnimator o(float f) {
        ValueAnimator ofFloat = ValueAnimator.ofFloat(this.B2.a, f);
        ofFloat.addUpdateListener(new zu1(this, (byte) 12));
        return ofFloat;
    }

    public final void o0() {
        c6 c6Var = this.h1;
        if (c6Var == null || !(c6Var.getLayoutParams() instanceof FrameLayout.LayoutParams)) {
            return;
        }
        FrameLayout.LayoutParams layoutParams = (FrameLayout.LayoutParams) this.h1.getLayoutParams();
        int i = m0() ? 80 : 0;
        if (layoutParams.gravity != i) {
            layoutParams.gravity = i;
            this.h1.setLayoutParams(layoutParams);
        }
    }

    public final void o2() {
        p2(1, 0, true, true);
    }

    public final void o3(boolean z) {
        tw1 tw1Var = this.j1;
        if (tw1Var == null || !(tw1Var.getLayoutParams() instanceof FrameLayout.LayoutParams)) {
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
        M();
    }

    @Override // android.view.View
    public final void onConfigurationChanged(Configuration configuration) {
        super.onConfigurationChanged(configuration);
        yw1 yw1Var = this.u0;
        if (yw1Var != null) {
            yw1Var.e = false;
            yw1Var.dismiss();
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
        if (motionEvent.getAction() == 0 && (Y = pm.Y(this, motionEvent.getX(), motionEvent.getY())) != this.P && Y != this.Q) {
            P0();
        }
        return super.onInterceptTouchEvent(motionEvent);
    }

    @Override // android.widget.FrameLayout, android.view.ViewGroup, android.view.View
    public void onLayout(boolean z, int i, int i2, int i3, int i4) {
        gx1 gx1Var;
        super.onLayout(z, i, i2, i3, i4);
        if (this.T8 == -1 || (gx1Var = this.q0) == null) {
            return;
        }
        h66 h66Var = (h66) gx1Var.c.getLayoutManager();
        if (h66Var != null) {
            h66Var.g1(this.T8, this.U8);
        }
        this.T8 = -1;
    }

    @Override // android.widget.FrameLayout, android.view.View
    public final void onMeasure(int i, int i2) {
        fw1 fw1Var = this.r2;
        int measuredHeight = fw1Var.getMeasuredHeight();
        pq0 pq0Var = this.p0;
        ImageView imageView = this.V0;
        hw1 hw1Var = this.U0;
        int i3 = 0;
        if (pq0Var == null || pq0Var.getTag() == null) {
            f7a f7aVar = this.t0;
            if (f7aVar == null || f7aVar.getVisibility() != 0) {
                ((ViewGroup.MarginLayoutParams) hw1Var.getLayoutParams()).leftMargin = pm.M(3.0f);
                if (imageView != null) {
                    ((ViewGroup.MarginLayoutParams) imageView.getLayoutParams()).leftMargin = pm.M(3.0f);
                }
                hx1 hx1Var = this.I0;
                if (hx1Var != null) {
                    ((ViewGroup.MarginLayoutParams) hx1Var.getLayoutParams()).leftMargin = pm.M(50.0f);
                }
                sj9 sj9Var = this.u2;
                if (sj9Var != null) {
                    ((ViewGroup.MarginLayoutParams) sj9Var.getLayoutParams()).leftMargin = pm.M(50.0f);
                }
            } else {
                int i4 = this.t0.getLayoutParams().width;
                this.t0.measure(View.MeasureSpec.makeMeasureSpec(i4, TLObject.FLAG_30), View.MeasureSpec.makeMeasureSpec(this.t0.getLayoutParams().height, TLObject.FLAG_30));
                ((ViewGroup.MarginLayoutParams) hw1Var.getLayoutParams()).leftMargin = pm.M(7.0f) + i4;
                if (imageView != null) {
                    ((ViewGroup.MarginLayoutParams) imageView.getLayoutParams()).leftMargin = pm.M(7.0f) + i4;
                }
                hx1 hx1Var2 = this.I0;
                if (hx1Var2 != null) {
                    ((ViewGroup.MarginLayoutParams) hx1Var2.getLayoutParams()).leftMargin = pm.M(54.0f) + i4;
                }
                sj9 sj9Var2 = this.u2;
                if (sj9Var2 != null) {
                    ((ViewGroup.MarginLayoutParams) sj9Var2.getLayoutParams()).leftMargin = pm.M(54.0f) + i4;
                }
            }
        } else {
            this.p0.measure(i, i2);
            ViewGroup.MarginLayoutParams marginLayoutParams = (ViewGroup.MarginLayoutParams) hw1Var.getLayoutParams();
            int M = pm.M(10.0f);
            pq0 pq0Var2 = this.p0;
            marginLayoutParams.leftMargin = M + (pq0Var2 == null ? 0 : pq0Var2.getMeasuredWidth());
            if (imageView != null) {
                ViewGroup.MarginLayoutParams marginLayoutParams2 = (ViewGroup.MarginLayoutParams) imageView.getLayoutParams();
                int M2 = pm.M(10.0f);
                pq0 pq0Var3 = this.p0;
                marginLayoutParams2.leftMargin = M2 + (pq0Var3 == null ? 0 : pq0Var3.getMeasuredWidth());
            }
            hx1 hx1Var3 = this.I0;
            if (hx1Var3 != null) {
                ViewGroup.MarginLayoutParams marginLayoutParams3 = (ViewGroup.MarginLayoutParams) hx1Var3.getLayoutParams();
                int M3 = pm.M(57.0f);
                pq0 pq0Var4 = this.p0;
                marginLayoutParams3.leftMargin = M3 + (pq0Var4 == null ? 0 : pq0Var4.getMeasuredWidth());
            }
            sj9 sj9Var3 = this.u2;
            if (sj9Var3 != null) {
                ViewGroup.MarginLayoutParams marginLayoutParams4 = (ViewGroup.MarginLayoutParams) sj9Var3.getLayoutParams();
                int M4 = pm.M(57.0f);
                pq0 pq0Var5 = this.p0;
                marginLayoutParams4.leftMargin = M4 + (pq0Var5 == null ? 0 : pq0Var5.getMeasuredWidth());
            }
        }
        if (X0() && !this.p7) {
            ((ViewGroup.MarginLayoutParams) this.j7.getLayoutParams()).leftMargin = pm.M(48.0f) + ((ViewGroup.MarginLayoutParams) hw1Var.getLayoutParams()).leftMargin;
            hx1 hx1Var4 = this.I0;
            if (hx1Var4 != null) {
                ((ViewGroup.MarginLayoutParams) hx1Var4.getLayoutParams()).leftMargin = pm.M(14.0f);
            }
            sj9 sj9Var4 = this.u2;
            if (sj9Var4 != null) {
                ((ViewGroup.MarginLayoutParams) sj9Var4.getLayoutParams()).leftMargin = pm.M(6.0f);
            }
        }
        C2();
        super.onMeasure(i, i2);
        pu1 pu1Var = this.o0;
        if (pu1Var != null) {
            pq0 pq0Var6 = this.p0;
            if (pq0Var6 != null) {
                pu1Var.setMeasuredButtonWidth(pq0Var6.getMeasuredWidth());
            }
            this.o0.getLayoutParams().height = getMeasuredHeight() - pm.M(2.0f);
            measureChild(this.o0, i, i2);
        }
        T();
        U();
        if (measuredHeight <= 0 || fw1Var.getMeasuredHeight() == measuredHeight) {
            return;
        }
        while (i3 < 2) {
            ImageView imageView2 = i3 == 0 ? this.l2 : this.m2;
            imageView2.setTranslationY((imageView2.getTranslationY() + fw1Var.getMeasuredHeight()) - measuredHeight);
            imageView2.animate().translationY(0.0f).setInterpolator(q33.h).setDuration(420L).start();
            i3++;
        }
        yh5 yh5Var = this.Q;
        if (yh5Var != null) {
            yh5Var.setTranslationY((yh5Var.getTranslationY() + fw1Var.getMeasuredHeight()) - measuredHeight);
            qm8.u(this.Q.animate().translationY(0.0f), q33.h, 420L);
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
        tw1 tw1Var = this.j1;
        if (tw1Var != null) {
            ArrayList arrayList = tw1Var.w;
            if (tw1Var.R.isEmpty()) {
                for (int i5 = 0; i5 < arrayList.size(); i5++) {
                    Bitmap bitmap = (Bitmap) arrayList.get(i5);
                    if (bitmap != null) {
                        bitmap.recycle();
                    }
                }
            }
            tw1Var.i0 = -1;
            arrayList.clear();
            kpf kpfVar = tw1Var.x;
            if (kpfVar != null) {
                kpfVar.cancel(true);
                tw1Var.x = null;
            }
            tw1Var.invalidate();
        }
    }

    public final ValueAnimator p(boolean z) {
        final float alpha = getSendButtonInternal().getAlpha();
        final float f = z ? 1.0f : 0.0f;
        final float scaleX = getSendButtonInternal().getScaleX();
        final float f2 = z ? 1.0f : 0.1f;
        final float scaleY = getSendButtonInternal().getScaleY();
        final float f3 = z ? 1.0f : 0.1f;
        if (z && alpha < 0.25f && (getSendButtonInternal() instanceof oy1) && SystemClock.uptimeMillis() > this.K1) {
            oy1 oy1Var = (oy1) getSendButtonInternal();
            oy1Var.t0.f(true, 0.0f);
            oy1Var.invalidate();
        }
        ValueAnimator ofFloat = ValueAnimator.ofFloat(0.0f, 1.0f);
        ofFloat.addUpdateListener(new ValueAnimator.AnimatorUpdateListener() { // from class: wv1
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

    public final void p0() {
        RecordCircle recordCircle;
        if (this.x3 || ((recordCircle = this.F2) != null && ChatActivityEnterView.this.m5)) {
            this.x3 = false;
            this.a2 = 0L;
            this.G1 = true;
            try {
                L2(2, true);
                this.G1 = false;
                pm.i3(new tv1(this, (byte) 20), 120L);
            } catch (Throwable th) {
                this.G1 = false;
                throw th;
            }
        }
    }

    public final void p1() {
        this.b3 = true;
        twf twfVar = this.u1;
        if (twfVar != null) {
            twfVar.i("chat paused", true);
        }
        if (m0() && this.x3) {
            q0();
        }
        yw1 yw1Var = this.u0;
        if (yw1Var != null) {
            yw1Var.e = false;
            yw1Var.dismiss();
        }
        if (this.r3) {
            this.d3 = true;
        }
        tv1 tv1Var = new tv1(this, (byte) 12);
        this.i7 = tv1Var;
        pm.i3(tv1Var, 500L);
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
            sw1 sw1Var = this.P4;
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
                    xx1 xx1Var = this.z2;
                    if (xx1Var == null || xx1Var.getVisibility() == 8) {
                        i3 = 0;
                    } else {
                        this.z2.setVisibility(8);
                        this.b1 = false;
                        i3 = this.z2.getMeasuredHeight();
                    }
                    this.Y0.setShowing(true);
                    ay1 ay1Var = this.Y0;
                    this.g4 = 0;
                    viewGroup = ay1Var;
                } else if (i2 == 1) {
                    if (this.b1) {
                        this.z2.getVisibility();
                    }
                    this.b1 = true;
                    ay1 ay1Var2 = this.Y0;
                    if (ay1Var2 == null || ay1Var2.getVisibility() == 8) {
                        i4 = 0;
                    } else {
                        this.f2.removeView(this.Y0);
                        this.Y0.setVisibility(8);
                        this.Y0.setShowing(false);
                        this.a1 = false;
                        i4 = this.Y0.getMeasuredHeight();
                    }
                    this.z2.setVisibility(0);
                    xx1 xx1Var2 = this.z2;
                    this.g4 = 1;
                    rd7.w1(this.U).d4.edit().remove("closed_botkeyboard_" + getTopicKeyString()).apply();
                    i3 = i4;
                    viewGroup = xx1Var2;
                } else {
                    i3 = 0;
                    viewGroup = null;
                }
                this.X2 = i2;
                if (this.p3 <= 0) {
                    f = 200.0f;
                    this.p3 = rd7.f1().getInt("kbd_height", pm.M(200.0f));
                } else {
                    f = 200.0f;
                }
                int i5 = this.q3;
                if (i5 <= 0) {
                    i5 = rd7.f1().getInt("kbd_height_land3", pm.M(f));
                    this.q3 = i5;
                }
                Point point = pm.q;
                if (point.x <= point.y) {
                    i5 = this.p3;
                }
                ku1 ku1Var = this.H3;
                if (ku1Var != null && ku1Var.getParentLayout() != null) {
                    i5 -= ((ActionBarLayout) ku1Var.getParentLayout()).u(false);
                }
                if (i2 == 1) {
                    i5 = Math.min(this.z2.getKeyboardHeight(), i5);
                }
                xx1 xx1Var3 = this.z2;
                if (xx1Var3 != null) {
                    xx1Var3.setPanelHeight(i5);
                }
                if (viewGroup != null && this.d9 == null) {
                    FrameLayout.LayoutParams layoutParams = (FrameLayout.LayoutParams) viewGroup.getLayoutParams();
                    layoutParams.height = i5;
                    viewGroup.setLayoutParams(layoutParams);
                }
                if (!pm.E) {
                    pm.x1(this.I0);
                }
                gla glaVar = this.e2;
                if (glaVar != null) {
                    this.s3 = i5;
                    glaVar.requestLayout();
                    V1(true, true);
                    B2(true);
                    s1();
                    if (this.a3 && !this.r3 && i5 != i3 && z) {
                        tv1 tv1Var = new tv1(this, (byte) 3);
                        if (this.w) {
                            this.x = tv1Var;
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
                            this.Z0.addListener(new w5((Object) this, (Object) tv1Var, (byte) 10));
                            pm.i3(sw1Var, 50L);
                            epVar.d();
                        }
                        requestLayout();
                    }
                }
                rbg rbgVar = this.d9;
                if (rbgVar != null) {
                    ((vbg) rbgVar).h(i5);
                }
            } else {
                if (this.U0 != null) {
                    V1(false, true);
                }
                this.X2 = -1;
                ay1 ay1Var3 = this.Y0;
                if (ay1Var3 != null) {
                    if (i == 2 && !pm.D && !pm.E) {
                        this.y4 = false;
                        iy1 iy1Var = this.R3;
                        if (iy1Var != null) {
                            iy1Var.B(0.0f);
                        }
                        this.f2.removeView(this.Y0);
                        this.Y0 = null;
                    } else if (!this.a3 || this.r3 || this.r4) {
                        iy1 iy1Var2 = this.R3;
                        if (iy1Var2 != null) {
                            iy1Var2.B(0.0f);
                        }
                        z5 = false;
                        this.s3 = 0;
                        this.f2.removeView(this.Y0);
                        this.Y0.setVisibility(8);
                        this.Y0.setShowing(false);
                    } else {
                        this.a1 = true;
                        this.g4 = 0;
                        ay1Var3.setShowing(false);
                        vv1 vv1Var = new vv1(this, i, z6 ? 1 : 0);
                        if (this.w) {
                            z3 = false;
                            this.x = vv1Var;
                        } else {
                            AnimatorSet animatorSet2 = new AnimatorSet();
                            this.Z0 = animatorSet2;
                            rbg rbgVar2 = this.d9;
                            ay1 ay1Var4 = this.Y0;
                            if (rbgVar2 != null) {
                                z3 = false;
                                animatorSet2.playTogether(ValueAnimator.ofFloat(ay1Var4.getMeasuredHeight()), ValueAnimator.ofFloat(0.0f, 1.0f));
                            } else {
                                z3 = false;
                                animatorSet2.playTogether(ObjectAnimator.ofFloat(ay1Var4, (Property<ay1, Float>) property, ay1Var4.getMeasuredHeight()));
                            }
                            this.Z0.setInterpolator(kb.w);
                            this.Z0.setDuration(250L);
                            epVar.d();
                            this.Z0.addListener(new w5((Object) this, (Object) vv1Var, (byte) 11));
                        }
                        pm.i3(sw1Var, 50L);
                        requestLayout();
                        z5 = z3;
                    }
                    this.a1 = z5;
                }
                xx1 xx1Var4 = this.z2;
                if (xx1Var4 != null && xx1Var4.getVisibility() == 0) {
                    if (i != 2 || pm.D || pm.E) {
                        if (this.a3 && !this.r3) {
                            if (this.b1) {
                                this.g4 = 1;
                            }
                            AnimatorSet animatorSet3 = new AnimatorSet();
                            this.Z0 = animatorSet3;
                            rbg rbgVar3 = this.d9;
                            xx1 xx1Var5 = this.z2;
                            if (rbgVar3 != null) {
                                b = 0;
                                animatorSet3.playTogether(ValueAnimator.ofFloat(xx1Var5.getMeasuredHeight()));
                            } else {
                                b = 0;
                                animatorSet3.playTogether(ObjectAnimator.ofFloat(xx1Var5, (Property<xx1, Float>) property, xx1Var5.getMeasuredHeight()));
                            }
                            this.Z0.setInterpolator(kb.w);
                            this.Z0.setDuration(250L);
                            this.Z0.addListener(new bw1(this, i, b));
                            epVar.d();
                            pm.i3(sw1Var, 50L);
                            requestLayout();
                        } else if (!this.c4) {
                            this.z2.setVisibility(8);
                        }
                    }
                    this.b1 = false;
                }
                if (i2 == 1 && this.e3 != null) {
                    rd7.w1(this.U).d4.edit().putInt("closed_botkeyboard_" + getTopicKeyString(), this.e3.j1()).apply();
                }
                B2(true);
                rbg rbgVar4 = this.d9;
                if (rbgVar4 != null) {
                    ((vbg) rbgVar4).i(z2);
                }
            }
            if (this.p4 || this.q4) {
                Q(true);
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
        return q33.f.getInterpolation(Utilities.i(((SystemClock.uptimeMillis() - this.u8) - 60.0f) / 220.0f, 1.0f, 0.0f));
    }

    public final void q() {
        float min;
        p39 p39Var = this.k1;
        if (p39Var == null || p39Var.getAnimatedDrawable() != this.G5) {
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
                w69 w69Var = this.l1;
                float sin = ((float) Math.sin(radians)) * M2;
                float cos = (1.0f - ((float) Math.cos(radians))) * M2;
                qta qtaVar = w69Var.L0;
                qtaVar.S = sin;
                qtaVar.T = cos;
                w69Var.invalidate();
            }
        }
    }

    public final void q0() {
        hx1 hx1Var;
        l0();
        on3 on3Var = this.m1;
        if (on3Var != null && on3Var.s0 && on3Var.r == 1) {
            on3Var.x();
        }
        hx1 hx1Var2 = this.I0;
        if (hx1Var2 != null && hx1Var2.length() > 0) {
            ew1 ew1Var = this.Q4;
            ew1Var.getClass();
            ChatActivityEnterView chatActivityEnterView = ew1Var.b;
            chatActivityEnterView.h = 1.0f;
            chatActivityEnterView.F2();
            float f = this.E0 ? 0.5f : 1.0f;
            ew1 ew1Var2 = this.S4;
            ew1Var2.getClass();
            ChatActivityEnterView chatActivityEnterView2 = ew1Var2.b;
            chatActivityEnterView2.n = f;
            chatActivityEnterView2.F2();
        }
        this.X6 = this.x3 && (hx1Var = this.I0) != null && hx1Var.length() > 0;
        try {
            p0();
            this.X6 = false;
            hw1 hw1Var = this.U0;
            if (hw1Var != null) {
                hw1Var.invalidate();
            }
        } catch (Throwable th) {
            this.X6 = false;
            throw th;
        }
    }

    public final void q1() {
        hx1 hx1Var;
        this.b3 = false;
        if (rd7.g1().getBoolean("design_voice_live_field", true)) {
            long[] jArr = {150, 500, 1200};
            for (int i = 0; i < 3; i++) {
                pm.i3(new tv1(this, (byte) 6), jArr[i]);
            }
        }
        tv1 tv1Var = this.i7;
        if (tv1Var != null) {
            pm.r(tv1Var);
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
        iy1 iy1Var = this.R3;
        if (iy1Var != null) {
            iy1Var.I0();
        }
        if (this.J2 == 0 && (hx1Var = this.I0) != null) {
            hx1Var.requestFocus();
        }
        pm.J3(this.I0);
        if (pm.D || this.r3 || pm.E) {
            return;
        }
        this.c4 = true;
        sw1 sw1Var = this.j4;
        pm.r(sw1Var);
        pm.i3(sw1Var, 100L);
    }

    public final void q2() {
        iy1 iy1Var = this.R3;
        if ((iy1Var == null || !iy1Var.s()) && pth.y(this.I3)) {
            jlb O0 = rd7.w1(this.V.a).O0(Long.valueOf(-this.I3));
            d41 b0 = d41.b0(this.H3);
            StringBuilder sb = new StringBuilder();
            if (lc2.p(O0)) {
                sb.append(md6.M0(2131745130, null));
            }
            if (lc2.u(O0)) {
                if (sb.length() > 0) {
                    sb.append(", ");
                }
                sb.append(md6.M0(2131745127, null));
            }
            if (lc2.t(O0)) {
                if (sb.length() > 0) {
                    sb.append(", ");
                }
                sb.append(md6.M0(2131745128, null));
            }
            if (lc2.o(O0)) {
                if (sb.length() > 0) {
                    sb.append(", ");
                }
                sb.append(md6.M0(2131745131, null));
            }
            if (lc2.l(O0)) {
                if (sb.length() > 0) {
                    sb.append(", ");
                }
                sb.append(md6.M0(2131745132, null));
            }
            if (lc2.v(O0)) {
                if (sb.length() > 0) {
                    sb.append(", ");
                }
                sb.append(md6.M0(2131745126, null));
            }
            if (lc2.s(O0)) {
                if (sb.length() > 0) {
                    sb.append(", ");
                }
                sb.append(md6.M0(2131745129, null));
            }
            if (lc2.m(O0)) {
                if (sb.length() > 0) {
                    sb.append(", ");
                }
                sb.append(md6.M0(2131745133, null));
            }
            b0.G(R.raw.passcode_lock_close, 3, md6.a0("SendPlainTextRestrictionHint", null, 2131745115, sb.toString())).j();
        }
    }

    public final boolean q3() {
        return this.g1 && this.W2;
    }

    @Override // f2b
    public final void r(dsb dsbVar, String str, Object obj, j57 j57Var, boolean z, boolean z2, int i, int i2) {
        if (this.o9) {
            return;
        }
        bu1 bu1Var = this.N3;
        ku1 ku1Var = this.H3;
        if (bu1Var != null && ku1Var != null && bu1Var.f) {
            ku1Var.Lc();
            return;
        }
        if (!f() || i != 0) {
            sk.X(this.U, this.I3, 1, new dv1(this, dsbVar, str, j57Var, z2, i, i2, obj, z));
            return;
        }
        sk.I(this.G3, ku1Var.a(), new cv1(this, dsbVar, str, obj, j57Var, z), this.N4);
    }

    public final void r0() {
        if (!this.n1 || this.Q2 || this.x3) {
            return;
        }
        on3 on3Var = this.m1;
        if (on3Var == null || !on3Var.q()) {
            if ((this.D0 && !this.o9 && wth.a(getContext())) != this.o1) {
                this.t1.run();
            }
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
        w8d w8dVar;
        int measuredHeight;
        hx1 hx1Var;
        r57 r57Var;
        p57 p57Var;
        ArrayList arrayList;
        ave aveVar;
        byte b;
        s sVar;
        boolean z;
        r57 r57Var2;
        oy1 s;
        uv5 uv5Var;
        boolean z2;
        boolean z3;
        boolean z4;
        String str;
        ArrayList arrayList2;
        hx1 hx1Var2;
        byte b2 = 0;
        if (!f()) {
            byte b3 = 5;
            ku1 ku1Var = this.H3;
            if ((ku1Var == null || ku1Var.k4 != 5) && !this.i9.f) {
                boolean z5 = this.n6;
                qw1 qw1Var = this.N0;
                ave aveVar2 = this.N4;
                byte b4 = 1;
                if (z5 || !(((hx1Var = this.I0) != null && !TextUtils.isEmpty(hx1Var.getText())) || ku1Var == null || (r57Var = ku1Var.C5) == null || (p57Var = r57Var.b) == null || (arrayList = p57Var.e) == null || arrayList.isEmpty())) {
                    boolean z6 = ku1Var != null && hif.D(ku1Var.l());
                    if (this.S0 == null) {
                        ActionBarPopupWindow$ActionBarPopupWindowLayout actionBarPopupWindow$ActionBarPopupWindowLayout = new ActionBarPopupWindow$ActionBarPopupWindowLayout(this.G3, aveVar2);
                        this.S0 = actionBarPopupWindow$ActionBarPopupWindowLayout;
                        actionBarPopupWindow$ActionBarPopupWindowLayout.setAnimationEnabled(false);
                        this.S0.setOnTouchListener(new cx1(this));
                        this.S0.setDispatchKeyEventListener(new uv1(this));
                        this.S0.setShownFromBottom(false);
                        boolean z7 = ku1Var != null && ku1Var.T4();
                        boolean z8 = !z6 && (this.K0 <= 0 || f());
                        if (z7) {
                            boolean z10 = !z8;
                            c8 c8Var = new c8(0, this.N4, getContext(), true, z10);
                            this.s6 = c8Var;
                            if (z6) {
                                c8Var.k(md6.M0(2131745037, null), R.drawable.msg_calendar2, null);
                            } else {
                                c8Var.k(md6.M0(2131745388, null), R.drawable.msg_calendar2, null);
                            }
                            this.s6.setMinimumWidth(pm.M(196.0f));
                            this.s6.setOnClickListener(new fv1(this, (byte) 13));
                            this.S0.a(this.s6, f2i.o(-1, 44));
                            boolean z11 = yda.a;
                            SharedPreferences.Editor edit = rd7.g1().edit();
                            edit.putInt("scheduledHintShows", 3);
                            edit.apply();
                            if (!z6 && this.I3 > 0) {
                                c8 c8Var2 = new c8(0, this.N4, getContext(), true, z10);
                                this.c = c8Var2;
                                c8Var2.k(md6.M0(2131745109, null), R.drawable.msg_online, null);
                                this.c.setMinimumWidth(pm.M(196.0f));
                                this.c.setOnClickListener(new fv1(this, (byte) 14));
                                this.S0.a(this.c, f2i.o(-1, 44));
                            }
                        }
                        if (z8) {
                            c8 c8Var3 = new c8(0, this.N4, getContext(), !z7, true);
                            w8dVar = null;
                            c8Var3.k(md6.M0(2131745106, null), R.drawable.input_notify_off, null);
                            c8Var3.setMinimumWidth(pm.M(196.0f));
                            c8Var3.setOnClickListener(new fv1(this, (byte) 15));
                            this.S0.a(c8Var3, f2i.o(-1, 44));
                        } else {
                            w8dVar = null;
                        }
                        dx1 dx1Var = new dx1(this, this.S0);
                        this.R0 = dx1Var;
                        dx1Var.b = false;
                        dx1Var.setAnimationStyle(R.style.PopupContextAnimation2);
                        this.R0.setOutsideTouchable(true);
                        this.R0.setClippingEnabled(true);
                        this.R0.setInputMethodMode(2);
                        this.R0.setSoftInputMode(0);
                        this.R0.getContentView().setFocusableInTouchMode(true);
                        boolean z12 = yda.a;
                        SharedPreferences.Editor edit2 = rd7.g1().edit();
                        edit2.putInt("scheduledOrNoSoundHintShows", 3);
                        edit2.apply();
                        iy1 iy1Var = this.R3;
                        if (iy1Var != null) {
                            iy1Var.s1();
                        }
                    } else {
                        w8dVar = null;
                    }
                    c8 c8Var4 = this.s6;
                    if (c8Var4 != null) {
                        c8Var4.setVisibility(this.S ? 8 : 0);
                    }
                    if (this.c != null) {
                        w8d l = ku1Var == null ? w8dVar : ku1Var.l();
                        if (l != null && !l.bot) {
                            x9d x9dVar = l.status;
                            if (!(x9dVar instanceof y9d) && !(x9dVar instanceof ead) && !(x9dVar instanceof fad) && !(x9dVar instanceof z9d) && !(x9dVar instanceof bad)) {
                                this.c.setVisibility(0);
                            }
                        }
                        this.c.setVisibility(8);
                    }
                    this.S0.setupRadialSelectors(M0(eve.C5));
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
                            qw1Var.invalidate();
                            view.performHapticFeedback(3, 2);
                            return true;
                        }
                    }
                    measuredHeight = (iArr[1] - this.S0.getMeasuredHeight()) - pm.M(2.0f);
                    this.R0.showAtLocation(view, 51, pm.M(8.0f) + ((view.getMeasuredWidth() + iArr[0]) - this.S0.getMeasuredWidth()), measuredHeight);
                    this.R0.b();
                    qw1Var.invalidate();
                    view.performHapticFeedback(3, 2);
                    return true;
                }
                h77 h77Var = this.P0;
                if (h77Var != null) {
                    h77Var.f(false);
                }
                pm.r(this.r6);
                fx1 fx1Var = new fx1(this, getContext(), aveVar2, b2);
                this.P0 = fx1Var;
                fx1Var.setOnDismissListener(new pv1(this, b4));
                boolean z13 = (this.V3 == null && ((hx1Var2 = this.I0) == null || TextUtils.isEmpty(hx1Var2.getText()))) ? false : true;
                ArrayList arrayList3 = new ArrayList();
                if (this.w2 != null) {
                    lgc lgcVar = new lgc();
                    lgcVar.id = 0;
                    lgcVar.out = true;
                    b = 16;
                    lgcVar.peer_id = rd7.w1(this.U).C1(this.I3);
                    aveVar = aveVar2;
                    lgcVar.from_id = rd7.w1(this.U).C1(yhf.h(this.U).e());
                    lgcVar.rich_message = this.w2;
                    n57 n57Var = new n57(this.U, lgcVar, false, true);
                    n57 n57Var2 = this.L3;
                    if (n57Var2 != null && !n57Var2.p) {
                        n57Var.C = n57Var2;
                    }
                    n57Var.d3 = Boolean.TRUE;
                    n57Var.o0(null);
                    n57Var.w1 = true;
                    n57Var.B0 = true;
                    arrayList3.add(n57Var);
                } else {
                    aveVar = aveVar2;
                    b = 16;
                    if (this.T3 != null) {
                        lgc lgcVar2 = new lgc();
                        lgcVar2.id = 0;
                        lgcVar2.out = true;
                        lgcVar2.peer_id = rd7.w1(this.U).C1(this.I3);
                        lgcVar2.from_id = rd7.w1(this.U).C1(yhf.h(this.U).e());
                        kec kecVar = new kec();
                        lgcVar2.media = kecVar;
                        kecVar.voice = true;
                        kecVar.document = this.T3;
                        lgcVar2.send_state = 1;
                        lgcVar2.attachPath = this.U3;
                        n57 n57Var3 = new n57(this.U, lgcVar2, false, true);
                        n57 n57Var4 = this.L3;
                        if (n57Var4 != null && !n57Var4.p) {
                            n57Var3.C = n57Var4;
                        }
                        n57Var3.d3 = Boolean.TRUE;
                        n57Var3.o0(null);
                        n57Var3.w1 = true;
                        n57Var3.B0 = true;
                        arrayList3.add(n57Var3);
                    } else if (z13) {
                        lgc lgcVar3 = new lgc();
                        lgcVar3.id = 0;
                        lgcVar3.out = true;
                        lgcVar3.peer_id = rd7.w1(this.U).C1(this.I3);
                        lgcVar3.from_id = rd7.w1(this.U).C1(yhf.h(this.U).e());
                        hx1 hx1Var3 = this.I0;
                        CharSequence[] charSequenceArr = {new SpannableStringBuilder(hx1Var3 == null ? "" : hx1Var3.getTextToUse())};
                        n57.d(charSequenceArr[0], true);
                        lgcVar3.entities.addAll(ut6.e0(this.U).Z(charSequenceArr, true, true));
                        lgcVar3.message = charSequenceArr[0].toString();
                        n57 n57Var5 = this.L3;
                        if (n57Var5 != null && !n57Var5.p) {
                            bgc bgcVar = new bgc();
                            n57 n57Var6 = this.M3;
                            if (n57Var6 != null) {
                                bgcVar.flags |= 2;
                                bgcVar.reply_to_top_id = n57Var6.j1();
                            }
                            bgcVar.flags |= 16;
                            bgcVar.reply_to_msg_id = this.L3.j1();
                            lgcVar3.reply_to = bgcVar;
                        }
                        if (this.P3 != null) {
                            ifc ifcVar = new ifc();
                            ifcVar.webpage = this.P3;
                            if (ku1Var != null && (r57Var2 = ku1Var.C5) != null && r57Var2.o) {
                                boolean z14 = r57Var2.q;
                                ifcVar.force_small_media = z14;
                                ifcVar.force_large_media = !z14;
                                lgcVar3.invert_media = r57Var2.r;
                            }
                            lgcVar3.media = ifcVar;
                        }
                        n57 n57Var7 = new n57(this.U, lgcVar3, false, false);
                        n57 n57Var8 = this.L3;
                        if (n57Var8 != null && !n57Var8.p) {
                            n57Var7.C = n57Var8;
                        }
                        n57Var7.B0 = true;
                        n57Var7.d3 = Boolean.TRUE;
                        n57Var7.D = 0;
                        n57Var7.o0(null);
                        n57Var7.w1 = true;
                        arrayList3.add(n57Var7);
                    } else if (ku1Var != null && (sVar = ku1Var.u3) != null && sVar.getTextureView() != null) {
                        h77 h77Var2 = this.P0;
                        TextureView textureView = ku1Var.u3.getTextureView();
                        h77Var2.getClass();
                        if (textureView != null) {
                            h77Var2.o0 = new RectF();
                            int[] iArr2 = new int[2];
                            textureView.getLocationOnScreen(iArr2);
                            h77Var2.o0.set(iArr2[0], iArr2[1], textureView.getWidth() + r10, textureView.getHeight() + iArr2[1]);
                        }
                        z = true;
                        this.P0.r(arrayList3);
                        if (z13 && this.T3 == null) {
                            h77 h77Var3 = this.P0;
                            hx1 hx1Var4 = this.I0;
                            d dVar = new d(this, (byte) 26);
                            xv1 xv1Var = new xv1(this, b2);
                            h77Var3.V = hx1Var4;
                            h77Var3.X = dVar;
                            h77Var3.Y = xv1Var;
                        }
                        s = this.P0.s(qw1Var, true, new y6(this, z13, b4));
                        if (s != null && this.A6 != null && z13 && this.T3 == null && qd.b(this.U, m()) != null) {
                            od odVar = this.A6;
                            s.k0 = odVar;
                            arrayList2 = odVar.Q;
                            if (!arrayList2.contains(s)) {
                                arrayList2.add(s);
                            }
                            s.invalidate();
                            this.P0.setOnDismissListener(new yg(this, this.A6, s, b3));
                        }
                        if ((!z13 || z) && this.I3 >= 0) {
                            this.P0.a(ku1Var);
                            this.P0.p(this.G8);
                        }
                        uv5 I = uv5.I(this, aveVar, qw1Var);
                        if (ku1Var == null && !ku1Var.B() && !this.n6 && m() != 0 && qd.b(this.U, m()) != null) {
                            I.a(0, k1(), md6.M0(2131755004, null), null, eve.z8, eve.y8, new tv1(this, (byte) 17));
                            z2 = true;
                            uv5Var = I;
                        } else if (F()) {
                            uv5Var = I;
                            z2 = false;
                        } else {
                            I.a(0, k1(), md6.M0(2131754948, null), null, eve.z8, eve.y8, new tv1(this, (byte) 13));
                            uv5Var = I;
                            z2 = true;
                        }
                        z3 = ku1Var == null && hif.D(ku1Var.l());
                        z4 = ku1Var == null && ku1Var.T4();
                        if (!z3 || (this.K0 > 0 && !f())) {
                            b4 = 0;
                        }
                        if (z2 && (z4 || b4 != 0 || (ku1Var != null && this.R3 != null && lc2.p0(ku1Var.e)))) {
                            uv5Var.k();
                        }
                        if (z4) {
                            uv5Var.b(R.drawable.msg_calendar2, md6.M0(z3 ? 2131745037 : 2131745388, null), new tv1(this, (byte) 14), false);
                            if (!z3 && this.I3 > 0) {
                                uv5Var.b(R.drawable.msg_online, md6.M0(2131745109, null), new tv1(this, (byte) 15), false);
                                this.c = uv5Var.B();
                            }
                        }
                        if (ku1Var == null && this.R3 != null && lc2.p0(ku1Var.e)) {
                            str = null;
                            uv5Var.b(R.drawable.input_suggest_paid_24, md6.M0(2131746602, null), new tv1(this, b), false);
                        } else {
                            str = null;
                        }
                        if (b4 != 0) {
                            uv5Var.b(R.drawable.input_notify_off, md6.M0(2131745106, str), new hv1(this, z13, (byte) 3), false);
                        }
                        uv5Var.b0();
                        if (this.c != null) {
                            w8d l2 = ku1Var == null ? null : ku1Var.l();
                            if (l2 != null && !l2.bot) {
                                x9d x9dVar2 = l2.status;
                                if (!(x9dVar2 instanceof y9d) && !(x9dVar2 instanceof ead) && !(x9dVar2 instanceof fad) && !(x9dVar2 instanceof z9d) && !(x9dVar2 instanceof bad)) {
                                    this.c.setVisibility(0);
                                }
                            }
                            this.c.setVisibility(8);
                        }
                        this.P0.q(uv5Var);
                        this.P0.show();
                        view.performHapticFeedback(3, 2);
                        return false;
                    }
                }
                z = false;
                this.P0.r(arrayList3);
                if (z13) {
                    h77 h77Var32 = this.P0;
                    hx1 hx1Var42 = this.I0;
                    d dVar2 = new d(this, (byte) 26);
                    xv1 xv1Var2 = new xv1(this, b2);
                    h77Var32.V = hx1Var42;
                    h77Var32.X = dVar2;
                    h77Var32.Y = xv1Var2;
                }
                s = this.P0.s(qw1Var, true, new y6(this, z13, b4));
                if (s != null) {
                    od odVar2 = this.A6;
                    s.k0 = odVar2;
                    arrayList2 = odVar2.Q;
                    if (!arrayList2.contains(s)) {
                    }
                    s.invalidate();
                    this.P0.setOnDismissListener(new yg(this, this.A6, s, b3));
                }
                if (!z13) {
                }
                this.P0.a(ku1Var);
                this.P0.p(this.G8);
                uv5 I2 = uv5.I(this, aveVar, qw1Var);
                if (ku1Var == null) {
                }
                if (F()) {
                }
                if (ku1Var == null) {
                }
                if (ku1Var == null) {
                }
                if (!z3) {
                }
                b4 = 0;
                if (z2) {
                    uv5Var.k();
                }
                if (z4) {
                }
                if (ku1Var == null) {
                }
                str = null;
                if (b4 != 0) {
                }
                uv5Var.b0();
                if (this.c != null) {
                }
                this.P0.q(uv5Var);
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
        ku1 ku1Var;
        on3 on3Var = this.m1;
        boolean z2 = true;
        boolean z3 = on3Var != null && on3Var.q();
        if (!z3 && ((this.v2 || z) && (ku1Var = this.H3) != null && !ku1Var.B() && this.R2 == null)) {
            rd7.w1(this.U);
            boolean z4 = i21.a;
        }
        z2 = false;
        if (this.x6 == z2) {
            return;
        }
        this.x6 = z2;
        ImageView imageView = this.m2;
        imageView.setVisibility(0);
        imageView.animate().alpha(z2 ? 1.0f : 0.0f).scaleX(z2 ? 1.0f : z3 ? 0.85f : 0.6f).scaleY(z2 ? 1.0f : z3 ? 0.85f : 0.6f).setInterpolator(q33.h).setDuration((z3 || this.y6) ? 150L : 420L).withEndAction(new hv1(this, z2, (byte) 2)).start();
    }

    public final long r3(String str, Runnable runnable) {
        long j;
        jo1 jo1Var;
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
                    jo1Var = new jo1((byte) 7, (Object) this, (Object) runnable, str);
                    if (j <= 0 || runnable == null) {
                        pm.i3(jo1Var, j);
                        return j;
                    }
                    jo1Var.run();
                    return j;
                }
            }
            H();
            jo1Var = new jo1((byte) 7, (Object) this, (Object) runnable, str);
            if (j <= 0) {
            }
            pm.i3(jo1Var, j);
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
            ofFloat.addUpdateListener(new zu1(this, (byte) 14));
            this.V6.setDuration(220L);
            this.V6.setInterpolator(q33.g);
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
        int height = this.e2.getHeight();
        if (!this.r3) {
            height -= this.s3;
        }
        iy1 iy1Var = this.R3;
        if (iy1Var != null) {
            iy1Var.j1(height);
        }
        if (this.y2 != null) {
            int currentActionBarHeight = org.telegram.ui.ActionBar.a.getCurrentActionBarHeight() + pm.M(72.0f);
            boolean z = this.Z3;
            wn0 wn0Var = this.g9;
            if (height < currentActionBarHeight) {
                if (z) {
                    this.Z3 = false;
                    if (this.Y3) {
                        wn0Var.a(false, false);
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
                wn0Var.a(true, false);
            }
        }
    }

    public final boolean s2() {
        ImageView imageView;
        if (this.R != null || (imageView = this.o2) == null || imageView.getVisibility() != 0 || rd7.g1().getInt("channelsuggesthint2", 0) >= 2) {
            return false;
        }
        yh5 yh5Var = new yh5(getContext(), 3);
        this.R = yh5Var;
        yh5Var.s(13.0f);
        setHintGlass(this.R);
        this.R.r(true);
        this.R.v(md6.a0(null, null, 2131743773, dp4.h(this.U, this.I3)));
        this.R.setPadding(pm.M(12.0f), 0, pm.M(12.0f), 0);
        this.R.q(1.0f, -((getWidth() - pm.M(12.0f)) - ((this.o2.getMeasuredWidth() / 2.0f) + (this.o2.getX() + (this.h2.getX() + this.q2.getX())))));
        addView(this.R, f2i.d(-1, 200.0f, 48, 0.0f, -192.0f, 0.0f, 0.0f));
        yh5 yh5Var2 = this.R;
        yh5Var2.u0 = new tv1(this, (byte) 5);
        yh5Var2.d = 8000L;
        yh5Var2.y();
        rd7.g1().edit().putInt("channelsuggesthint2", rd7.g1().getInt("channelsuggesthint2", 0) + 1).apply();
        return true;
    }

    public final void s3() {
        so3 so3Var;
        if (this.u1 == null || this.S || pth.B(this.I3)) {
            return;
        }
        mi4 mi4Var = new mi4((byte) 14, false);
        twf twfVar = this.u1;
        fe2 fe2Var = new fe2(mi4Var, (byte) 15);
        if (twfVar.Q && twfVar.c == 2) {
            if (twfVar.L != null) {
                twfVar.f(true);
            }
            if (rd7.g1().getBoolean("voice_field_save_text", true)) {
                n7 n7Var = twfVar.e0;
                if (n7Var == null && twfVar.m0 == null && (so3Var = twfVar.f) != null) {
                    twfVar.f = null;
                    if (hfi.a == twfVar) {
                        hfi.a = null;
                    }
                    en3 en3Var = twfVar.d;
                    if (en3Var != null) {
                        en3Var.d();
                    }
                    twfVar.K = so3Var;
                    twfVar.L = fe2Var;
                    so3Var.p();
                    pm.i3(twfVar.M, 1200L);
                    xc4.b("VoiceLive: field: sent while listening, waiting for the last words");
                } else {
                    fe2Var.a(twfVar.n(0L, -1L, (n7Var == null || n7Var.getText() == null) ? twfVar.n : twfVar.e0.getText().toString()));
                }
            } else {
                fe2Var.a(null);
            }
            MediaController.x().L1 = mi4Var;
        }
    }

    public void setAdjustPanLayoutHelper(kb kbVar) {
        this.b0 = kbVar;
    }

    public void setAnimatedTop(int i) {
        this.L2 = i;
    }

    public void setBotInfo(xj6 xj6Var) {
        P1(xj6Var, true);
    }

    public void setBotWebViewButtonOffsetX(float f) {
        this.U0.setTranslationX(f);
        if (this.I0 != null) {
            this.K = f;
            J2();
        }
        this.j2.setTranslationX(this.H + this.y + f);
        this.f1.setTranslationX(f);
        jw1 jw1Var = this.p2;
        if (jw1Var != null) {
            jw1Var.setTranslationX(f);
        }
    }

    public void setButtons(n57 n57Var) {
        R1(n57Var, true, true);
    }

    public void setCaption(String str) {
        hx1 hx1Var = this.I0;
        if (hx1Var != null) {
            hx1Var.setCaption(str);
            Q(true);
        }
    }

    public void setChatInfo(nlb nlbVar) {
        this.V2 = nlbVar;
        ay1 ay1Var = this.Y0;
        if (ay1Var != null) {
            ay1Var.setChatInfo(nlbVar);
        }
        py1 py1Var = this.J0;
        if (py1Var != null) {
            py1Var.b = nlbVar != null && nlbVar.boosts_unrestrict > 0;
            py1Var.invalidate();
        }
        if (lc2.i0(nlbVar)) {
            return;
        }
        setSlowModeTimer(nlbVar.slowmode_next_send_date);
    }

    public void setComposeShadowAlpha(float f) {
        this.p6 = f;
        invalidate();
    }

    public void setCustomWindowView(View view) {
        this.v6 = view;
        this.I0.setWindowView(view);
    }

    public void setDelegate(iy1 iy1Var) {
        this.R3 = iy1Var;
    }

    public void setEditingBusinessLink(cib cibVar) {
        String str;
        this.T2 = cibVar;
        G2(false);
        if (this.T2 != null) {
            a0(true);
            this.x2.setOnClickListener(new fv1(this, (byte) 6));
            this.x2.setContentDescription(md6.M0(2131751277, null));
            this.x2.setVisibility(0);
            this.x2.setScaleX(0.1f);
            this.x2.setScaleY(0.1f);
            this.x2.setAlpha(0.0f);
            this.x2.animate().alpha(1.0f).scaleX(1.0f).scaleY(1.0f).setDuration(150L).setInterpolator(q33.f).start();
            this.g0 = rd7.w1(this.V.a).x1();
            hx1 hx1Var = this.I0;
            TextPaint paint = hx1Var != null ? hx1Var.getPaint() : null;
            if (paint == null) {
                paint = new TextPaint();
                paint.setTextSize(pm.M(18.0f));
            }
            Paint.FontMetricsInt fontMetricsInt = paint.getFontMetricsInt();
            ArrayList<wcc> arrayList = this.T2.entities;
            if (arrayList == null || (str = cibVar.message) == null) {
                String str2 = cibVar.message;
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
            rve rveVar = this.h2;
            if (rveVar != null) {
                rveVar.setVisibility(8);
            }
            jw1 jw1Var = this.j2;
            if (jw1Var != null) {
                this.n2 = 0.0f;
                jw1Var.setAlpha(0.0f);
                jw1Var.setScaleX(0.5f);
                jw1Var.setScaleY(0.5f);
            }
            this.s2.setVisibility(8);
            rw1 rw1Var = this.B2;
            if (rw1Var != null) {
                rw1Var.setVisibility(8);
            }
        }
    }

    public void setEffectId(long j) {
        this.G8 = j;
        qw1 qw1Var = this.N0;
        if (qw1Var != null) {
            qw1Var.setEffect(j);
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
            xu1 xu1Var = new xu1(this, (byte) 29);
            this.K2 = xu1Var;
            pm.i3(xu1Var, 600L);
            return;
        }
        hx1 hx1Var = this.I0;
        if (hx1Var == null || !hx1Var.isFocused()) {
            return;
        }
        if (!this.r3 || this.b3) {
            this.I0.clearFocus();
        }
    }

    @Override // rcb
    public void setFieldText(CharSequence charSequence) {
        X1(charSequence, false);
    }

    public void setInAppInsetsController(rbg rbgVar) {
        this.d9 = rbgVar;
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
            onLongClickListener = new bv1(this, (byte) 1);
        }
        this.N0.setOnLongClickListener(onLongClickListener);
    }

    public void setOverrideHint(CharSequence charSequence) {
        d2(charSequence, false);
    }

    public void setOverrideKeyboardAnimation(boolean z) {
        this.w = z;
    }

    public void setRichDraftPreview(prc prcVar) {
        if (this.u2 == null) {
            return;
        }
        rd7.w1(this.U);
        boolean z = i21.a;
        this.w2 = prcVar;
        N2();
    }

    public void setRoundVideoUiFrameClockActive(boolean z) {
        if (this.b2 != z) {
            this.b2 = z;
            ry1 ry1Var = this.c1;
            if (ry1Var != null) {
                ry1Var.setExternalFrameClock(z);
            }
            ny1 ny1Var = this.d2;
            if (ny1Var != null) {
                ny1Var.f = z;
                System.currentTimeMillis();
                ny1Var.h = -1L;
                ny1Var.invalidate();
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
        hx1 hx1Var = this.I0;
        if (hx1Var == null) {
            return;
        }
        hx1Var.setSelection(i, hx1Var.length());
    }

    public void setSideButtonsForAttach(jz1 jz1Var) {
        rve rveVar;
        jz1 jz1Var2 = this.e9;
        if (jz1Var2 != jz1Var) {
            if (jz1Var2 != null) {
                jz1Var2.e(0, false, true);
            }
            this.e9 = jz1Var;
            jw1 jw1Var = this.j2;
            if (jw1Var == null || (rveVar = this.h2) == null || rveVar.getVisibility() == 0) {
                return;
            }
            boolean z = jz1Var != null && Y0();
            boolean z2 = (jz1Var == null || z) ? false : true;
            if (jz1Var != null) {
                jz1Var.e(0, z && !t3(), true);
            }
            ViewPropertyAnimator viewPropertyAnimator = this.i2;
            if (viewPropertyAnimator != null) {
                viewPropertyAnimator.cancel();
            }
            ViewPropertyAnimator animate = jw1Var.animate();
            float f = z2 ? 1.0f : 0.0f;
            this.n2 = f;
            ViewPropertyAnimator duration = animate.alpha(f).scaleX(z2 ? 1.0f : 0.5f).scaleY(z2 ? 1.0f : 0.5f).setInterpolator(q33.h).setDuration(320L);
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
                this.N5 = vd4.A(1.0f, (float) Math.exp((-j2) / 20.0f), (((this.n5 - this.M5) * 1000.0f) / j2) - f2, f2);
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
        hx1 hx1Var = this.I0;
        if (hx1Var != null) {
            hx1Var.setEnabled(z);
        }
    }

    public void setVoiceDraft(pt6 pt6Var) {
        boolean z;
        File file;
        String str;
        String str2;
        if (pt6Var != null) {
            boolean z2 = pt6Var.c;
            this.S = z2;
            l lVar = this.G2;
            if (lVar != null) {
                lVar.H.f(1, z2, true);
            }
            iy1 iy1Var = this.R3;
            i0d w0 = iy1Var != null ? iy1Var.w0() : null;
            MediaController x = MediaController.x();
            int i = this.U;
            long j = this.I3;
            n57 n57Var = this.L3;
            n57 threadMessage = getThreadMessage();
            int i2 = this.y3;
            ku1 ku1Var = this.H3;
            j4a h7 = ku1Var != null ? ku1Var.h7() : null;
            long sendMonoForumPeerId = getSendMonoForumPeerId();
            s77 sendMessageSuggestionParams = getSendMessageSuggestionParams();
            if (x.B1) {
                pt6 pt6Var2 = x.F1;
                z = true;
                if (pt6Var2 != null && (str2 = pt6Var.a) != null && str2.equals(pt6Var2.a)) {
                    x.F1 = pt6Var;
                    x.i1 = i2;
                    x.q1 = n57Var;
                    x.r1 = threadMessage;
                    x.s1 = w0;
                    x.t1 = h7;
                    x.o1 = sendMonoForumPeerId;
                    x.p1 = sendMessageSuggestionParams;
                    return;
                }
                if (x.z1 != null && x.z1.b() && x.h1 != null && (file = x.k1) != null && (str = pt6Var.a) != null && str.equals(file.getAbsolutePath())) {
                    x.i1 = i2;
                    x.q1 = n57Var;
                    x.r1 = threadMessage;
                    x.s1 = w0;
                    x.t1 = h7;
                    x.o1 = sendMonoForumPeerId;
                    x.p1 = sendMessageSuggestionParams;
                    jq7.f(x.j1).k(jq7.q2, new Object[0]);
                    jq7.f(x.j1).k(jq7.t2, Integer.valueOf(x.i1), x.h1, x.k1.getAbsolutePath(), Boolean.TRUE, Float.valueOf(pt6Var.d), Float.valueOf(pt6Var.e));
                    return;
                }
                if (!x.V()) {
                    return;
                }
            } else {
                z = true;
            }
            long j2 = threadMessage == null ? 0L : n57.j2(i, threadMessage.k, false, false);
            File file2 = pt6Var.a == null ? null : new File(pt6Var.a);
            if (file2 != null && file2.isFile()) {
                File file3 = file2;
                long j3 = pt6Var.b;
                if (j3 > 0) {
                    x.B1 = z;
                    x.C1 = false;
                    x.D1 = pt6Var.c;
                    x.F1 = pt6Var;
                    x.B0 = false;
                    x.v1 = (byte) 0;
                    x.j1 = i;
                    x.i1 = i2;
                    x.m1 = j;
                    long j4 = j2;
                    x.n1 = j4;
                    x.o1 = sendMonoForumPeerId;
                    x.p1 = sendMessageSuggestionParams;
                    x.q1 = n57Var;
                    x.r1 = threadMessage;
                    x.s1 = w0;
                    x.t1 = h7;
                    x.l1 = j3;
                    rsb rsbVar = new rsb();
                    x.h1 = rsbVar;
                    rsbVar.file_reference = new byte[0];
                    rsbVar.dc_id = TLObject.FLAG_31;
                    rsbVar.id = yda.p();
                    x.h1.user_id = yhf.h(i).e();
                    x.h1.mime_type = "audio/ogg";
                    yda.z();
                    x.k1 = file3;
                    Set set = p80.a;
                    String absolutePath = file3.getAbsolutePath();
                    if (absolutePath != null) {
                        p80.a.add(absolutePath);
                    }
                    try {
                        x.z1 = new p40(org.telegram.messenger.a.b, sc4.B(1), new ya3((Object) x, (byte) 26));
                        if (x.z1.c(pt6Var.b, file3)) {
                            return;
                        } else {
                            throw new IllegalStateException("Unable to restore AudioRecorderV2 draft");
                        }
                    } catch (Exception e) {
                        xc4.e("AudioRecorderV2 draft restore failed", e);
                        ut6.e0(i).F1(j, j4, null);
                        if (x.z1 != null) {
                            p40 p40Var = x.z1;
                            p40Var.b.q();
                            p40Var.i = true;
                            x.z1 = null;
                        }
                        String absolutePath2 = file3.getAbsolutePath();
                        if (absolutePath2 != null) {
                            p80.a.remove(absolutePath2);
                        }
                        x.X();
                        return;
                    }
                }
            }
            xc4.d("voice draft is unusable: path=" + pt6Var.a + ", durationMs=" + pt6Var.b);
            ut6.e0(i).F1(j, j2, null);
        }
    }

    public final void t(boolean z) {
        n39 n39Var;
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
        tw1 tw1Var = this.j1;
        if (tw1Var != null) {
            FrameLayout.LayoutParams layoutParams2 = (FrameLayout.LayoutParams) tw1Var.getLayoutParams();
            layoutParams2.leftMargin = pm.M(z2 ? 45.0f : 56.0f);
            layoutParams2.rightMargin = pm.M(z2 ? 5.0f : 8.0f);
            this.j1.setLayoutParams(layoutParams2);
        }
        p39 p39Var = this.k1;
        if (p39Var != null) {
            FrameLayout.LayoutParams layoutParams3 = (FrameLayout.LayoutParams) p39Var.getLayoutParams();
            layoutParams3.gravity = z2 ? 83 : 51;
            this.k1.setLayoutParams(layoutParams3);
            if (z2) {
                if (this.G5 == null) {
                    n39 n39Var2 = new n39(R.raw.chat_audio_record_delete_outline, pm.M(28.0f), pm.M(28.0f), false, null);
                    this.G5 = n39Var2;
                    n39Var2.F(true);
                }
                n39Var = this.G5;
            } else {
                n39Var = this.H5;
            }
            if (n39Var != null && this.k1.getAnimatedDrawable() != n39Var) {
                this.k1.setAnimation(n39Var);
                n39Var.q0 = n39Var != this.G5;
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
            cxf cxfVar = this.V1;
            if (cxfVar != null) {
                this.i1.removeView(cxfVar);
                this.V1 = null;
                return;
            }
            return;
        }
        this.l1.setNewStyleDelegate(new vw1(this));
        if (this.V1 == null) {
            cxf cxfVar2 = new cxf(getContext(), this.N4, new ww1(this));
            this.V1 = cxfVar2;
            this.i1.addView(cxfVar2, f2i.d(-1, -2.0f, 80, 48.0f, 0.0f, 0.0f, 0.0f));
        }
        j2(false, false);
        c2(z);
        pm.r(udVar);
        pm.i3(udVar, 700L);
    }

    public final boolean t0() {
        on3 on3Var;
        hx1 hx1Var;
        if (this.c7) {
            return true;
        }
        if (!this.o1 || (on3Var = this.m1) == null || !on3Var.r() || this.x3) {
            return false;
        }
        return (!this.m1.s() || this.m1.r == 2) && (hx1Var = this.I0) != null && hx1Var.length() > 0;
    }

    public final void t1() {
        rd7.g1().edit().putInt("aihintshown", 3).apply();
        rd7.w1(this.U).U1().b();
        ku1 ku1Var = this.H3;
        long a = ku1Var != null ? ku1Var.a() : this.I3;
        if (!this.v2) {
            hx1 hx1Var = this.I0;
            if (hx1Var == null) {
                return;
            }
            u1(hx1Var.getText(), new xv1(this, (byte) 2));
            return;
        }
        if (this.w2 != null) {
            a1 a1Var = new a1(getContext(), this.N4);
            a1Var.k1(this.w2);
            a1Var.e2 = new xv1(this, (byte) 1);
            yv1 yv1Var = new yv1(this, a, (byte) 0);
            a1Var.f2 = a;
            a1Var.i2 = yv1Var;
            a1Var.show();
        }
    }

    public final void t2(boolean z, boolean z2) {
        if (this.y2 == null || this.X3 || getVisibility() != 0) {
            fw1 fw1Var = this.i1;
            if ((fw1Var == null || fw1Var.getVisibility() != 0) && !this.z3 && this.N3 == null && this.L3 == null) {
                v1();
                return;
            }
            return;
        }
        fw1 fw1Var2 = this.i1;
        boolean z3 = (fw1Var2 == null || fw1Var2.getVisibility() != 0) && !this.z3 && this.N3 == null && (this.f3 == null || this.R2 != null);
        if (!z2 && z && z3 && !this.r3 && !a1()) {
            v1();
            tv1 tv1Var = this.c0;
            if (tv1Var != null) {
                pm.r(tv1Var);
            }
            tv1 tv1Var2 = new tv1(this, (byte) 21);
            this.c0 = tv1Var2;
            pm.i3(tv1Var2, 200L);
            return;
        }
        this.Y3 = true;
        this.X3 = true;
        if (this.Z3) {
            this.g9.a(true, z);
            if (z3) {
                hx1 hx1Var = this.I0;
                if (hx1Var != null) {
                    hx1Var.requestFocus();
                }
                v1();
            }
        }
    }

    public final boolean t3() {
        hx1 hx1Var;
        if (this.S6) {
            return true;
        }
        if (this.v1 && ((hx1Var = this.I0) == null || hx1Var.length() == 0)) {
            this.v1 = false;
        }
        return this.v1;
    }

    public final void u(float f) {
        float i = Utilities.i((f - 0.1f) / 0.9f, 1.0f, 0.0f);
        this.n = A3(0.12f, 0.6f, f) * (this.E0 ? 0.5f : 1.0f);
        float i2 = Utilities.i(i, 1.0f, 0.0f) - 1.0f;
        this.h = pm.V1(0.55f, 1.0f, b50.y(i2, 1.1f, i2, (2.1f * i2 * i2 * i2) + 1.0f));
        F2();
        this.U0.setRotation((1.0f - q33.h.getInterpolation(i)) * (-20.0f));
    }

    public final void u0() {
        float f;
        r92 I0;
        if (this.G2 != null) {
            if (m0() && this.x3) {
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

    /* JADX WARN: Multi-variable type inference failed */
    public final void u1(CharSequence charSequence, xjf xjfVar) {
        if (this.I0 == null) {
            return;
        }
        ku1 ku1Var = this.H3;
        long a = ku1Var != null ? ku1Var.a() : this.I3;
        Object[] objArr = 0;
        Object[] objArr2 = 0;
        byte b = 1;
        boolean z = qd.b(this.U, m()) != null;
        a1 a1Var = new a1(getContext(), this.N4);
        a1Var.J0 = new zv1(this, z, objArr2 == true ? 1 : 0);
        a1Var.l1(charSequence);
        a1Var.S2 = new tv1(this, (byte) 26);
        a1Var.d2 = new aw1(this, xjfVar, objArr == true ? 1 : 0);
        a1Var.j1(a, this.R2 != null, new yv1(this, a, b));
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
        ofFloat2.setInterpolator(q33.h);
        ofFloat2.setDuration(250L);
        boolean z = yda.a;
        SharedPreferences.Editor edit = rd7.g1().edit();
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
        if (this.u1 != null || rd7.g1().getBoolean("asr_live_text", true)) {
            twf twfVar = this.u1;
            byte b2 = 10;
            if (twfVar != null && twfVar.Q && ((b = twfVar.c) == 2 || b == 4)) {
                if (i != 1 && i != 2 && i != 4 && i != 5) {
                    pm.h3(new xu1(this, b2));
                    return;
                }
                twfVar.i("field: record state " + i, true);
                return;
            }
            if (twfVar == null || twfVar.c != 3) {
                if (i == 0) {
                    pm.h3(new xu1(this, b2));
                    return;
                } else {
                    if (twfVar != null) {
                        twfVar.i("record state " + i, true);
                        return;
                    }
                    return;
                }
            }
            if (i == 1 || i == 2 || i == 4 || i == 5 || i == 0) {
                twfVar.i("review: record state " + i, true);
            }
        }
    }

    @Override // xue
    public final void updateColors() {
        TextPaint textPaint;
        ave aveVar = this.N4;
        try {
            hx1 hx1Var = this.I0;
            if (hx1Var != null) {
                fwe.l(hx1Var, 34, eve.Ge, aveVar);
                fwe.v(this.I0, eve.He, aveVar);
                fwe.y(this.I0, eve.gg, aveVar);
            }
            Paint paint = this.I2;
            if (paint != null) {
                paint.setColor(M0(eve.Mf));
            }
            py1 py1Var = this.J0;
            if (py1Var != null) {
                ((nka) py1Var.c).setTextColor(M0(eve.Fl));
                py1Var.invalidate();
            }
            AnimatedArrowDrawable animatedArrowDrawable = this.x4;
            if (animatedArrowDrawable != null) {
                animatedArrowDrawable.a.setColor(M0(eve.Fl));
                animatedArrowDrawable.invalidateSelf();
            }
            qw1 qw1Var = this.N0;
            if (qw1Var != null && this.O0 != 0 && qw1Var.getBackground() != null) {
                int M0 = M0((this.K0 != Integer.MAX_VALUE || g1()) ? eve.Je : eve.Fl);
                if (M0 != this.O0) {
                    this.O0 = M0;
                    eve.G1(qw1Var.getBackground(), Color.argb(24, Color.red(M0), Color.green(M0), Color.blue(M0)), true);
                }
            }
        } catch (Exception e) {
            xc4.g(e, true);
        }
        M();
        on3 on3Var = this.m1;
        if (on3Var != null) {
            on3Var.Q();
        }
        M2();
        RecordCircle recordCircle = this.F2;
        if (recordCircle != null) {
            recordCircle.j();
        }
        ny1 ny1Var = this.d2;
        if (ny1Var != null) {
            ny1Var.h();
        }
        SlideTextView slideTextView = this.c2;
        if (slideTextView != null) {
            slideTextView.b();
        }
        ry1 ry1Var = this.c1;
        if (ry1Var != null && (textPaint = ry1Var.J) != null) {
            textPaint.setColor(ry1Var.P.M0(eve.A6));
        }
        tw1 tw1Var = this.j1;
        if (tw1Var != null) {
            tw1Var.e.setColor(eve.v0(null, eve.U6, false));
            tw1Var.P = 0;
            lpf lpfVar = tw1Var.T;
            if (lpfVar != null) {
                lpfVar.b();
            }
        }
        NumberTextView numberTextView = this.f0;
        if (numberTextView != null && this.I0 != null) {
            if (this.h0 - this.g0 < 0) {
                numberTextView.setTextColor(M0(eve.j7));
            } else {
                numberTextView.setTextColor(M0(eve.s6));
            }
        }
        M0(eve.Nf);
        gx1 gx1Var = this.q0;
        if (gx1Var != null) {
            gx1Var.d.setColor(eve.v0(null, eve.rj, false));
            zm0 zm0Var = gx1Var.r;
            if (zm0Var != null) {
                zm0Var.updateColors();
            }
            gx1Var.invalidate();
        }
        xx1 xx1Var = this.z2;
        if (xx1Var != null) {
            xx1Var.d();
        }
        int M02 = this.e1 ? M0(eve.Fl) : -1;
        ow1 ow1Var = this.f1;
        if (ow1Var != null && (!this.N8 || M02 != this.L8)) {
            this.N8 = true;
            this.L8 = M02;
            ow1Var.setColorFilter(new PorterDuffColorFilter(M02, PorterDuff.Mode.SRC_IN));
        }
        int M03 = M0(eve.c6);
        if (this.O8 && M03 == this.M8) {
            return;
        }
        this.O8 = true;
        this.M8 = M03;
        hw1 hw1Var = this.U0;
        if (hw1Var != null) {
            hw1Var.setBackground(eve.d0(M03, 1, -1));
        }
        ImageView imageView = this.V0;
        if (imageView != null) {
            float M = pm.M(19.0f);
            int M2 = pm.M(1.0f);
            int M3 = pm.M(3.0f);
            imageView.setBackground(eve.U(M, M03, M2, M3, M2, M3));
        }
    }

    public final void v(s6a s6aVar) {
        iy1 iy1Var = this.R3;
        if (iy1Var != null) {
            s6aVar.H = iy1Var.w0();
            s6aVar.J = this.R3.g0();
        }
    }

    public final boolean v0() {
        if (!DictationAsr.Y() || this.H3 == null || this.I0 == null) {
            return false;
        }
        if ((this.W2 && this.g1) || !this.C0 || this.o1) {
            return false;
        }
        return (ffi.a() && rd7.g1().getBoolean("design_voice_live_field", true)) ? false : true;
    }

    public void v1() {
        if ((N0() && B()) || org.telegram.ui.ActionBar.e.hasSheets(this.H3)) {
            return;
        }
        iy1 iy1Var = this.R3;
        if (iy1Var != null) {
            iy1Var.I0();
        }
        hx1 hx1Var = this.I0;
        if (hx1Var == null || pm.J3(hx1Var)) {
            return;
        }
        this.I0.clearFocus();
        this.I0.requestFocus();
    }

    public final boolean v2() {
        ku1 ku1Var = this.H3;
        eub eubVar = ku1Var != null ? ku1Var.h : null;
        return eubVar == null || pm.Z0(eubVar.layer) >= 101;
    }

    public final void v3() {
        if ((this.u1 == null && !ffi.a()) || this.Q2 || this.o1) {
            return;
        }
        G0().w();
    }

    public final void w(float f) {
        this.X1 = f;
        w69 w69Var = this.l1;
        if (w69Var != null) {
            w69Var.setNewContentAlpha(1.0f);
            this.l1.setAlpha(Math.max(0.0f, 1.0f - (1.8f * f)));
            float V1 = pm.V1(1.0f, 0.94f, f);
            this.l1.setPivotX(pm.M(17.0f));
            this.l1.setPivotY(r4.getHeight() / 2.0f);
            this.l1.setScaleX(V1);
            this.l1.setScaleY(V1);
            this.l1.setTranslationX((-pm.M(20.0f)) * f);
            this.l1.setVisibility(f >= 1.0f ? 4 : 0);
        }
        cxf cxfVar = this.V1;
        if (cxfVar != null) {
            cxfVar.setModeProgress(f);
            this.V1.setVisibility(f <= 0.0f ? 8 : 0);
        }
    }

    public final boolean w0(TL_keyboard.KeyboardButtonProto keyboardButtonProto, n57 n57Var, n57 n57Var2, mq1 mq1Var) {
        ku1 ku1Var;
        int i;
        int i2 = 0;
        if (keyboardButtonProto != null && n57Var2 != null && ((ku1Var = this.H3) == null || ku1Var.k4 != 5)) {
            exb exbVar = (exb) ovd.b(keyboardButtonProto, exb.class);
            kxb kxbVar = (kxb) ovd.b(keyboardButtonProto, kxb.class);
            mib mibVar = (mib) ovd.b(keyboardButtonProto, mib.class);
            hxb hxbVar = (hxb) ovd.b(keyboardButtonProto, hxb.class);
            ixb ixbVar = (ixb) ovd.b(keyboardButtonProto, ixb.class);
            if (exbVar != null) {
                pm.g(exbVar.copy_text);
                d41.b0(ku1Var).i(md6.a0(null, null, 2131750807, exbVar.copy_text)).k(true);
                return true;
            }
            if (keyboardButtonProto instanceof u7c) {
                u7c u7cVar = (u7c) keyboardButtonProto;
                if (u7cVar.type instanceof kib) {
                    s6a f = s6a.f(u7cVar.text, this.I3, n57Var, getThreadMessage(), null, false, null, null, null, true, 0, 0, null, false);
                    f.K = ku1Var != null ? ku1Var.h7() : null;
                    f.Q = this.G8;
                    this.G8 = 0L;
                    this.N0.setEffect(0L);
                    u6a.B(this.U).q0(f);
                    return true;
                }
            }
            Activity activity = this.G3;
            if (ixbVar != null) {
                if (i4h.A(ixbVar.url)) {
                    i4h.s(activity, Uri.parse(ixbVar.url), true, true, mq1Var);
                    return true;
                }
                sk.o0(this.H3, ixbVar.url, false, true, true, false, mq1Var, null, this.N4);
                return true;
            }
            if (ovd.d(keyboardButtonProto, nib.class)) {
                ku1Var.ic(2, n57Var2);
                return true;
            }
            if (!ovd.d(keyboardButtonProto, oib.class)) {
                if (ovd.c(keyboardButtonProto)) {
                    a9c a9cVar = n57Var2.k;
                    long j = a9cVar.via_bot_id;
                    if (j == 0) {
                        j = a9cVar.from_id.user_id;
                    }
                    long j2 = j;
                    yx1 yx1Var = new yx1(this, n57Var2, j2, keyboardButtonProto, n57Var, rd7.w1(this.U).b2(Long.valueOf(j)));
                    if (xai.b(this.U, j2) || rd7.w1(this.U).Y3.contains(Long.valueOf(j2))) {
                        yx1Var.run();
                        return true;
                    }
                    sk.m(ku1Var, rd7.w1(this.U).b2(Long.valueOf(this.I3)), new ge2((Object) this, (Object) yx1Var, j2, (byte) 16), null);
                    return true;
                }
                if (ovd.d(keyboardButtonProto, lib.class)) {
                    AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(activity);
                    String M0 = md6.M0(2131744946, "ShareYouLocationTitle");
                    bf bfVar = alertDialog$Builder.a;
                    bfVar.V = M0;
                    bfVar.X = md6.M0(2131744948, "ShareYouLocationInfo");
                    alertDialog$Builder.j(md6.M0(2131747363, "OK"), new eg((Object) this, (Object) n57Var2, keyboardButtonProto, (byte) 17));
                    alertDialog$Builder.g(md6.M0(2131752532, "Cancel"), null);
                    ku1Var.showDialog(bfVar);
                    return true;
                }
                if (ovd.d(keyboardButtonProto, dxb.class) || ovd.d(keyboardButtonProto, gxb.class) || ovd.d(keyboardButtonProto, cxb.class) || ovd.d(keyboardButtonProto, jxb.class)) {
                    u6a.B(this.U).m0(true, n57Var2, keyboardButtonProto, null, null, ku1Var);
                    return true;
                }
                if (hxbVar != null) {
                    if (!ku1Var.fb(hxbVar)) {
                        if (!hxbVar.same_peer) {
                            Bundle l = vd4.l(1, "onlySelect", "dialogsType", true);
                            if (hxbVar.peer_types != null) {
                                l.putBoolean("allowGroups", false);
                                l.putBoolean("allowMegagroups", false);
                                l.putBoolean("allowLegacyGroups", false);
                                l.putBoolean("allowUsers", false);
                                l.putBoolean("allowChannels", false);
                                l.putBoolean("allowBots", false);
                                ArrayList<oxb> arrayList = hxbVar.peer_types;
                                int size = arrayList.size();
                                while (i2 < size) {
                                    oxb oxbVar = arrayList.get(i2);
                                    i2++;
                                    oxb oxbVar2 = oxbVar;
                                    if (oxbVar2 == oxb.e) {
                                        l.putBoolean("allowUsers", true);
                                    } else if (oxbVar2 == oxb.a) {
                                        l.putBoolean("allowBots", true);
                                    } else if (oxbVar2 == oxb.b) {
                                        l.putBoolean("allowChannels", true);
                                    } else if (oxbVar2 == oxb.c) {
                                        l.putBoolean("allowLegacyGroups", true);
                                    } else if (oxbVar2 == oxb.d) {
                                        l.putBoolean("allowMegagroups", true);
                                    }
                                }
                            }
                            dk3 dk3Var = new dk3(l);
                            dk3Var.H2 = new eg((Object) this, (Object) n57Var2, (Object) hxbVar, (byte) 18);
                            ku1Var.presentFragment(dk3Var);
                            return true;
                        }
                        a9c a9cVar2 = n57Var2.k;
                        long j3 = a9cVar2.from_id.user_id;
                        long j4 = a9cVar2.via_bot_id;
                        if (j4 != 0) {
                            j3 = j4;
                        }
                        w8d b2 = rd7.w1(this.V.a).b2(Long.valueOf(j3));
                        if (b2 != null) {
                            setFieldText("@" + hif.p(b2) + " " + hxbVar.query);
                            return true;
                        }
                    }
                } else if (kxbVar != null) {
                    if (rd7.w1(this.U).b2(Long.valueOf(kxbVar.user_id)) != null) {
                        Bundle bundle = new Bundle();
                        bundle.putLong("user_id", kxbVar.user_id);
                        ku1Var.presentFragment(new ProfileActivity(bundle, null));
                        return true;
                    }
                } else if (mibVar != null) {
                    erc ercVar = mibVar.peer_type;
                    if (ercVar == null || n57Var2.k == null) {
                        xc4.d("button.peer_type is null");
                    } else {
                        if (!(ercVar instanceof hrc)) {
                            if ((ercVar instanceof irc) && (i = mibVar.max_quantity) > 1) {
                                irc ircVar = (irc) ercVar;
                                Boolean bool = ircVar.bot;
                                Boolean bool2 = ircVar.premium;
                                ev1 ev1Var = new ev1(this, n57Var2, mibVar);
                                mj7 mj7Var = mj7.o2;
                                org.telegram.ui.ActionBar.e R = LaunchActivity.R();
                                if (R == null || mj7.o2 != null) {
                                    return false;
                                }
                                mj7 mj7Var2 = new mj7(R, i, bool, bool2, ev1Var);
                                mj7Var2.show();
                                mj7.o2 = mj7Var2;
                                return false;
                            }
                            Bundle l2 = vd4.l(15, "onlySelect", "dialogsType", true);
                            a9c a9cVar3 = n57Var2.k;
                            if (a9cVar3 != null) {
                                ylc ylcVar = a9cVar3.from_id;
                                if (ylcVar instanceof umc) {
                                    l2.putLong("requestPeerBotId", ylcVar.user_id);
                                }
                            }
                            try {
                                SerializedData serializedData = new SerializedData(mibVar.peer_type.getObjectSize());
                                mibVar.peer_type.serializeToStream(serializedData);
                                l2.putByteArray("requestPeerType", serializedData.toByteArray());
                                serializedData.cleanup();
                            } catch (Exception e) {
                                xc4.g(e, true);
                            }
                            dk3 dk3Var2 = new dk3(l2);
                            dk3Var2.H2 = new ev1(this, n57Var2, mibVar);
                            ku1Var.presentFragment(dk3Var2);
                            return false;
                        }
                        w8d l3 = getParentFragment() != null ? getParentFragment().l() : rd7.w1(this.U).b2(Long.valueOf(this.I3));
                        if (l3 != null) {
                            brh.e(getContext(), this.U, l3, (hrc) mibVar.peer_type, false, new mv0(this, n57Var2, mibVar, l3, false, (byte) 3), this.N4, null);
                            return false;
                        }
                    }
                }
                return true;
            }
            Boolean bool3 = ((oib) ovd.b(keyboardButtonProto, oib.class)).quiz;
            ku1Var.xa();
            f51 f51Var = ku1Var.c2;
            if (f51Var != null) {
                f51Var.e2 = false;
                f51Var.E2.setVisibility(8);
                f51Var.f1(false, bool3);
                return false;
            }
        }
        return false;
    }

    public final void w1() {
        if (N0() && B()) {
            return;
        }
        ku1 ku1Var = this.H3;
        if (org.telegram.ui.ActionBar.e.hasSheets(ku1Var)) {
            return;
        }
        p2((pm.D || pm.E || (ku1Var != null && ku1Var.isInBubbleMode()) || this.b3) ? 0 : 2, 0, true, true);
        iy1 iy1Var = this.R3;
        if (iy1Var != null) {
            iy1Var.I0();
        }
        hx1 hx1Var = this.I0;
        if (hx1Var != null) {
            hx1Var.requestFocus();
        }
        pm.J3(this.I0);
        if (this.b3) {
            this.d3 = true;
            return;
        }
        if (pm.D || this.r3 || pm.E) {
            return;
        }
        if (ku1Var == null || !ku1Var.isInBubbleMode()) {
            this.c4 = true;
            ay1 ay1Var = this.Y0;
            if (ay1Var != null) {
                ay1Var.onTouchEvent(MotionEvent.obtain(SystemClock.uptimeMillis(), SystemClock.uptimeMillis(), 3, 0.0f, 0.0f, 0));
            }
            sw1 sw1Var = this.j4;
            pm.r(sw1Var);
            pm.i3(sw1Var, 100L);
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
            sj9 sj9Var = this.u2;
            if (sj9Var != null) {
                FrameLayout.LayoutParams layoutParams2 = (FrameLayout.LayoutParams) sj9Var.getLayoutParams();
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

    public final void x0() {
        r57 r57Var;
        s77 b;
        jlb jlbVar;
        int i;
        s77 b2;
        n57 n57Var = this.R2;
        if (n57Var != null) {
            boolean F5 = n57Var.F5();
            ku1 ku1Var = this.H3;
            if (F5 && !lc2.z(this.U, 24, n57.E0(this.R2.k))) {
                if (ku1Var == null || (b2 = ku1Var.D5) == null) {
                    b2 = s77.b(this.R2.k.suggested_post);
                }
                if (!nva.R(this.U, b2.a)) {
                    if (ku1Var != null) {
                        ku1Var.Nc(b2);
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
                if (rd7.w1(this.U).R3() || rd7.w1(this.U).r4.z1.f() <= this.h0) {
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
                    pm.i3(new xu1(this, b3), 200L);
                }
            }
            hx1 hx1Var = this.I0;
            CharSequence textToUse = hx1Var == null ? "" : hx1Var.getTextToUse();
            n57 n57Var2 = this.R2;
            if (n57Var2 == null || n57Var2.D != 19) {
                textToUse = pm.q1(textToUse);
            }
            CharSequence[] charSequenceArr = {textToUse};
            if (TextUtils.isEmpty(charSequenceArr[0])) {
                fec fecVar = this.R2.k.media;
                if ((fecVar instanceof ifc) || (fecVar instanceof nec) || fecVar == null) {
                    pm.F3(-3.0f, this.I0, null);
                    yx0.H.a();
                    return;
                }
            }
            ArrayList Z = ut6.e0(this.U).Z(charSequenceArr, v2(), true);
            if (!TextUtils.equals(charSequenceArr[0], this.R2.v) || ((Z != null && !Z.isEmpty()) || !this.R2.k.entities.isEmpty() || (this.R2.k.media instanceof ifc))) {
                n57 n57Var3 = this.R2;
                n57Var3.y1 = charSequenceArr[0];
                n57Var3.z1 = Z;
                n57Var3.A1 = this.Q3;
                if (ku1Var != null && (jlbVar = ku1Var.e) != null && (((i = n57Var3.D) == 0 || i == 19) && !lc2.m(jlbVar))) {
                    n57 n57Var4 = this.R2;
                    n57Var4.A1 = false;
                    a9c a9cVar = n57Var4.k;
                    a9cVar.flags &= -513;
                    a9cVar.media = null;
                } else if (ku1Var == null || (r57Var = ku1Var.C5) == null) {
                    n57 n57Var5 = this.R2;
                    n57Var5.A1 = false;
                    int i2 = n57Var5.D;
                    if (i2 == 0 || i2 == 19) {
                        a9c a9cVar2 = n57Var5.k;
                        a9cVar2.flags |= 512;
                        a9cVar2.media = new nec();
                    }
                } else {
                    if (ku1Var.d6 instanceof mdd) {
                        n57 n57Var6 = this.R2;
                        n57Var6.A1 = false;
                        int i3 = n57Var6.D;
                        if (i3 == 0 || i3 == 19) {
                            n57Var6.k.media = new nec();
                            this.R2.k.flags |= 512;
                        }
                    } else {
                        xcd xcdVar = r57Var.v;
                        n57 n57Var7 = this.R2;
                        if (xcdVar != null) {
                            n57Var7.A1 = false;
                            a9c a9cVar3 = n57Var7.k;
                            a9cVar3.flags |= 512;
                            a9cVar3.media = new ifc();
                            this.R2.k.media.webpage = ku1Var.C5.v;
                        } else {
                            n57Var7.A1 = false;
                            int i4 = n57Var7.D;
                            if (i4 == 0 || i4 == 19) {
                                a9c a9cVar4 = n57Var7.k;
                                a9cVar4.flags |= 512;
                                a9cVar4.media = new nec();
                            }
                        }
                    }
                    a9c a9cVar5 = this.R2.k;
                    r57 r57Var2 = ku1Var.C5;
                    a9cVar5.invert_media = r57Var2.r;
                    if (r57Var2.o) {
                        fec fecVar2 = a9cVar5.media;
                        if (fecVar2 instanceof ifc) {
                            boolean z = r57Var2.q;
                            fecVar2.force_small_media = z;
                            fecVar2.force_large_media = !z;
                        }
                    }
                }
                if (this.R2.F5()) {
                    s6a a = s6a.a(n57.E0(this.R2.k), this.R2.y1.toString());
                    if (ku1Var == null || (b = ku1Var.D5) == null) {
                        b = s77.b(this.R2.k.suggested_post);
                    }
                    a.V = b;
                    a.T = pth.n(this.R2.k.saved_peer_id);
                    a.G = this.R2.E2();
                    n57 n57Var8 = this.R2;
                    a.r = n57Var8;
                    a.D = n57Var8;
                    boolean z2 = n57Var8.I0() instanceof rsb;
                    n57 n57Var9 = this.R2;
                    if (z2) {
                        a.g = (rsb) n57Var9.I0();
                        a.b = a.a;
                        a.a = null;
                    } else {
                        fec fecVar3 = n57Var9.k.media;
                        if (fecVar3 != null && !(fecVar3 instanceof nec)) {
                            TLRPC.Photo photo = fecVar3.photo;
                            if (photo instanceof TLRPC.TL_photo) {
                                a.d = (TLRPC.TL_photo) photo;
                            } else {
                                a.c = fecVar3;
                            }
                            a.b = a.a;
                            a.a = null;
                        }
                    }
                    u6a.B(this.U).q0(a);
                } else {
                    u6a B = u6a.B(this.U);
                    n57 n57Var10 = this.R2;
                    B.s(n57Var10, null, null, null, null, null, null, null, false, n57Var10.E2(), null);
                }
            }
            U1(null, null, false);
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:24:0x0067  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void x1() {
        ku1 ku1Var;
        Editable editable;
        ch9 ch9Var;
        CharSequence[] charSequenceArr;
        ArrayList Z;
        if (this.I0 == null || (ku1Var = this.H3) == null) {
            return;
        }
        rd7.w1(this.U);
        boolean z = i21.a;
        prc prcVar = this.w2;
        if (prcVar != null) {
            ch9Var = new ch9(prcVar);
        } else {
            Editable text = this.I0.getText();
            if (!TextUtils.isEmpty(text) && TextUtils.indexOf((CharSequence) text, '`') >= 0) {
                try {
                    charSequenceArr = new CharSequence[]{new SpannableStringBuilder(text)};
                    Z = ut6.e0(this.U).Z(charSequenceArr, true, true);
                } catch (Exception e) {
                    xc4.g(e, true);
                }
                if (Z != null && !Z.isEmpty()) {
                    editable = new SpannableStringBuilder(charSequenceArr[0]);
                    n57.b(editable, Z, false, false, false, false, 0);
                    ch9 ch9Var2 = new ch9(editable);
                    if (editable == text) {
                        int selectionStart = this.I0.getSelectionStart();
                        int selectionEnd = this.I0.getSelectionEnd();
                        if (selectionStart < 0) {
                            selectionStart = this.I0.length();
                        }
                        if (selectionEnd < 0) {
                            selectionEnd = selectionStart;
                        }
                        ch9Var2.c = selectionStart;
                        ch9Var2.d = selectionEnd;
                    }
                    ch9Var2.P = new tv1(this, (byte) 10);
                    ch9Var = ch9Var2;
                }
            }
            editable = text;
            ch9 ch9Var22 = new ch9(editable);
            if (editable == text) {
            }
            ch9Var22.P = new tv1(this, (byte) 10);
            ch9Var = ch9Var22;
        }
        ch9Var.setResourceProvider(this.N4);
        ch9Var.N = ku1Var;
        ch9Var.s = ku1Var.Y;
        ch9Var.w = ku1Var.e0;
        ch9Var.O = new tv1(this, (byte) 11);
        ku1Var.presentFragment(ch9Var);
    }

    public final void x2() {
        fw1 fw1Var;
        dgd dgdVar;
        if (this.I0 == null || (fw1Var = this.q2) == null) {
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
        boolean z = j2 > 0 && c2.f(j2) && (dgdVar = (dgd) c2.h) != null && !TextUtils.isEmpty(dgdVar.active_provider);
        if (z && this.j7 == null) {
            wc wcVar = new wc(getContext(), this.U, this.H3, this.N4);
            this.j7 = wcVar;
            wcVar.setVisibility(8);
            fw1Var.addView(this.j7, f2i.d(-1, 44.0f, 83, 52.0f, 0.0f, 0.0f, 0.0f));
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
            rbg rbgVar = this.d9;
            ViewGroup viewGroup = this.f2;
            ay1 ay1Var = this.Y0;
            if (rbgVar == null) {
                viewGroup.addView(ay1Var);
            } else {
                viewGroup.addView(ay1Var, f2i.c(-1.0f, -1));
            }
        }
    }

    public final void y0(Canvas canvas, boolean z) {
        if (this.l6) {
            int A = (int) vd4.A(1.0f, this.p6, eve.c3.getIntrinsicHeight(), this.L2);
            View view = this.y2;
            if (view != null && view.getVisibility() == 0) {
                A = (int) (((1.0f - getTopViewEnterProgress()) * this.y2.getLayoutParams().height) + A);
            }
            int intrinsicHeight = eve.c3.getIntrinsicHeight() + A;
            if (z) {
                eve.c3.setAlpha((int) (this.p6 * 255.0f));
                eve.c3.setBounds(0, A, getMeasuredWidth(), intrinsicHeight);
                eve.c3.draw(canvas);
            }
            int M0 = M0(eve.De);
            Paint paint = this.o6;
            paint.setColor(M0);
            canvas.drawRect(0.0f, intrinsicHeight, getWidth(), getHeight(), paint);
        }
    }

    public final void y1(CharSequence charSequence, CharSequence charSequence2, String str) {
        ku1 ku1Var;
        if (this.I0 == null || (ku1Var = this.H3) == null) {
            return;
        }
        rd7.w1(this.U);
        boolean z = i21.a;
        ch9 ch9Var = new ch9(str);
        ch9Var.h = charSequence;
        ch9Var.n = charSequence2;
        ch9Var.setResourceProvider(this.N4);
        ch9Var.N = ku1Var;
        ch9Var.s = ku1Var.Y;
        ch9Var.w = ku1Var.e0;
        ch9Var.P = new xu1(this, (byte) 21);
        ch9Var.O = new xu1(this, (byte) 22);
        ku1Var.presentFragment(ch9Var);
    }

    public final void y2() {
        qw1 qw1Var = this.N0;
        if (qw1Var != null) {
            boolean z = qd.b(this.U, m()) != null;
            od odVar = this.A6;
            if (odVar == null) {
                if (!z) {
                    return;
                }
                odVar = new od(qw1Var);
                this.A6 = odVar;
                qw1Var.k0 = odVar;
                qw1Var.m0 = this;
            }
            if (odVar.b != z) {
                odVar.b = z;
                odVar.d();
            }
            if (z) {
                E0();
            }
        }
    }

    public final boolean z(boolean z) {
        return SystemClock.uptimeMillis() < this.W8 || z || this.T3 != null || d1() || t3();
    }

    public final boolean z0(Canvas canvas, pjf pjfVar) {
        float f;
        float f2;
        float f3;
        float f4;
        float e = this.b9.e(this.I0.canScrollVertically(-1));
        float e2 = this.c9.e(this.I0.canScrollVertically(1));
        if (e <= 0.0f && e2 <= 0.0f) {
            return ((Boolean) pjfVar.run()).booleanValue();
        }
        canvas.saveLayerAlpha(0.0f, 0.0f, this.I0.getX() + this.I0.getMeasuredWidth() + pm.M(5.0f), this.I0.getY() + this.I0.getMeasuredHeight() + pm.M(2.0f), jq7.d4, 31);
        boolean booleanValue = ((Boolean) pjfVar.run()).booleanValue();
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

    public final void z1() {
        xu1 xu1Var = new xu1(this, (byte) 4);
        if (xai.b(this.U, this.I3) || rd7.w1(this.U).Y3.contains(Long.valueOf(this.I3))) {
            xu1Var.run();
            return;
        }
        sk.m(this.H3, rd7.w1(this.U).b2(Long.valueOf(this.I3)), new qi1(this, xu1Var, (byte) 25), new xu1(this, (byte) 5));
    }

    public final void z2() {
        float f;
        jw1 jw1Var = this.j2;
        if (jw1Var == null) {
            return;
        }
        float f2 = this.H + this.y + this.X8;
        qw1 qw1Var = this.N0;
        if (qw1Var != null) {
            f = qw1Var.getAlpha() * (-b50.d(56.0f, qw1Var.l(), 0));
        } else {
            f = 0.0f;
        }
        jw1Var.setTranslationX(f2 + f);
    }

    public final AnimatorSet z3() {
        ow1 ow1Var;
        a aVar = this.d1;
        if (aVar == null) {
            return null;
        }
        AnimatorSet animatorSet = new AnimatorSet();
        boolean z = this.g1;
        Property property = View.SCALE_Y;
        Property property2 = View.SCALE_X;
        Property property3 = View.ALPHA;
        if (!z || (ow1Var = this.f1) == null) {
            animatorSet.playTogether(ObjectAnimator.ofFloat(aVar, (Property<a, Float>) property3, 0.0f, 1.0f), ObjectAnimator.ofFloat(aVar, (Property<a, Float>) property2, 0.6f, 1.0f), ObjectAnimator.ofFloat(aVar, (Property<a, Float>) property, 0.6f, 1.0f));
        } else {
            aVar.setAlpha(1.0f);
            aVar.setScaleX(1.0f);
            aVar.setScaleY(1.0f);
            ow1Var.setAlpha(0.0f);
            animatorSet.playTogether(ObjectAnimator.ofFloat(ow1Var, (Property<ow1, Float>) property3, 0.0f, 1.0f), ObjectAnimator.ofFloat(ow1Var, (Property<ow1, Float>) property2, 0.6f, 1.0f), ObjectAnimator.ofFloat(ow1Var, (Property<ow1, Float>) property, 0.6f, 1.0f));
            animatorSet.addListener(new cz0(ow1Var, (byte) 12));
        }
        animatorSet.setStartDelay(60L);
        animatorSet.setDuration(200L);
        animatorSet.setInterpolator(q33.g);
        return animatorSet;
    }

    @Override // rcb
    public ou3 getEditField() {
        return this.I0;
    }

    @Override // rcb
    public ku1 getParentFragment() {
        return this.H3;
    }

    public void e1() {
    }

    public void H0(Menu menu) {
    }

    public void m1(float f) {
    }

    @Override // s84
    public final void f0(float f, int i) {
    }

    public void o1(int i, int i2) {
    }
}
