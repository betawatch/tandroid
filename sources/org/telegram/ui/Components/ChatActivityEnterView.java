package org.telegram.ui.Components;

import android.animation.Animator;
import android.animation.AnimatorSet;
import android.animation.ObjectAnimator;
import android.animation.ValueAnimator;
import android.app.Activity;
import android.content.Context;
import android.content.SharedPreferences;
import android.content.res.Configuration;
import android.graphics.Bitmap;
import android.graphics.BlendMode;
import android.graphics.Canvas;
import android.graphics.Color;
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
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Calendar;
import java.util.Collections;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.Locale;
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
import org.telegram.tgnet.tl.TL_account;
import org.telegram.tgnet.tl.TL_aicompose;
import org.telegram.tgnet.tl.TL_bots;
import org.telegram.tgnet.tl.TL_iv;
import org.telegram.tgnet.tl.TL_keyboard;
import org.telegram.tgnet.tl.TL_stories;
import org.telegram.ui.ActionBar.ActionBarLayout;
import org.telegram.ui.ActionBar.ActionBarPopupWindow$ActionBarPopupWindowLayout;
import org.telegram.ui.ActionBar.AlertDialog$Builder;
import org.telegram.ui.Components.ChatActivityEnterView;
import org.telegram.ui.Dictation.DictationAsr;
import org.telegram.ui.LaunchActivity;
import org.telegram.ui.ProfileActivity;

/* compiled from: r8-map-id-3add1f9a697af1b90a51a104c1d33d7a17d78b4e6d0fbd30b77c0ba26513afc3 */
/* loaded from: classes2.dex */
public class ChatActivityEnterView extends FrameLayout implements hq7, qqa, m8b, vib, d94, qrb {
    public static long W7;
    public static final /* synthetic */ int X7 = 0;
    public boolean A0;
    public float A1;
    public boolean A2;
    public int A3;
    public final Paint A4;
    public gy1 A5;
    public int A6;
    public ik6 A7;
    public boolean B0;
    public int B1;
    public AnimatorSet B2;
    public boolean B3;
    public Drawable B4;
    public AnimatorSet B5;
    public boolean B6;
    public long B7;
    public final HashMap C0;
    public final SparseArray C1;
    public RecordCircle C2;
    public final int[] C3;
    public Drawable C4;
    public boolean C5;
    public boolean C6;
    public float C7;
    public boolean D0;
    public boolean D1;
    public l D2;
    public final Activity D3;
    public Drawable D4;
    public p59 D5;
    public gx1 D6;
    public final Paint D7;
    public float E;
    public boolean E0;
    public boolean E1;
    public final dx1 E2;
    public final cv1 E3;
    public Drawable E4;
    public p59 E5;
    public long E6;
    public final LinearGradient E7;
    public float F;
    public wx1 F0;
    public long F1;
    public final Paint F2;
    public long F3;
    public Drawable F4;
    public ValueAnimator F5;
    public long F6;
    public final Matrix F7;
    public float G;
    public final fz1 G0;
    public v43 G1;
    public byte G2;
    public boolean G3;
    public final RectF G4;
    public float G5;
    public ni5 G6;
    public final mm G7;
    public float H;
    public int H0;
    public long H1;
    public pv1 H2;
    public byte H3;
    public final Rect H4;
    public float H5;
    public boolean H6;
    public final mm H7;
    public float I;
    public pv1 I0;
    public boolean I1;
    public int I2;
    public a77 I3;
    public final Rect I4;
    public long I5;
    public final int[] I6;
    public g7d I7;
    public float J;
    public final f8a J0;
    public boolean J1;
    public ne9 J2;
    public a77 J3;
    public Drawable J4;
    public int J5;
    public final int[] J6;
    public yz1 J7;
    public boolean K;
    public final ex1 K0;
    public ll0 K1;
    public Editable K2;
    public ru1 K3;
    public final trb K4;
    public float K5;
    public final RectF K6;
    public final e94 K7;
    public TLRPC.UserFull L;
    public int L0;
    public jl0 L1;
    public boolean L2;
    public a77 L3;
    public final boolean L4;
    public hza L5;
    public tn3 L6;
    public final fm0 L7;
    public ni5 M;
    public z87 M0;
    public jl0 M1;
    public boolean M2;
    public TLRPC.WebPage M3;
    public final gx1 M4;
    public float M5;
    public final RectF M6;
    public final fm0 M7;
    public ni5 N;
    public long N0;
    public final Paint N1;
    public boolean N2;
    public boolean N3;
    public final tw1 N4;
    public long N5;
    public dsc N6;
    public final fm0 N7;
    public ni5 O;
    public qx1 O0;
    public float O1;
    public a77 O2;
    public az1 O3;
    public final tw1 O4;
    public Bitmap O5;
    public final RectF O6;
    public float O7;
    public boolean P;
    public ActionBarPopupWindow$ActionBarPopupWindowLayout P0;
    public ValueAnimator P1;
    public boolean P2;
    public sy1 P3;
    public final tw1 P4;
    public float P5;
    public String P6;
    public float P7;
    public boolean Q;
    public final ImageView Q0;
    public final int[] Q1;
    public TL_account.TL_businessChatLink Q2;
    public TLRPC.TL_document Q3;
    public final tw1 Q4;
    public float Q5;
    public long Q6;
    public float Q7;
    public int R;
    public final ww1 R0;
    public final int[] R1;
    public vy1 R2;
    public String R3;
    public final tw1 R4;
    public float R5;
    public xv3 R6;
    public final int[] R7;
    public k5 S;
    public final ImageView S0;
    public fsc S1;
    public TLRPC.ChatFull S2;
    public a77 S3;
    public boolean S4;
    public float S5;
    public boolean S6;
    public final int[] S7;
    public boolean T;
    public yw1 T0;
    public boolean T1;
    public boolean T2;
    public nic T3;
    public long T4;
    public float T5;
    public boolean T6;
    public boolean T7;
    public int U;
    public boolean U0;
    public float U1;
    public int U2;
    public boolean U3;
    public float U4;
    public float U5;
    public float U6;
    public int U7;
    public hb V;
    public py1 V0;
    public ValueAnimator V1;
    public boolean V2;
    public boolean V3;
    public float V4;
    public float V5;
    public ValueAnimator V6;
    public int V7;
    public iw1 W;
    public AnimatorSet W0;
    public final kc W1;
    public boolean W2;
    public boolean W3;
    public float W4;
    public float W5;
    public byte W6;
    public boolean X0;
    public long X1;
    public boolean X2;
    public a77 X3;
    public float X4;
    public boolean X5;
    public boolean X6;
    public boolean Y0;
    public boolean Y1;
    public boolean Y2;
    public TL_keyboard.KeyboardButtonProto Y3;
    public float Y4;
    public final Paint Y5;
    public int Y6;
    public hz1 Z0;
    public SlideTextView Z1;
    public boolean Z2;
    public boolean Z3;
    public float Z4;
    public boolean Z5;
    public final pv1 Z6;
    public int a;
    public lj1 a0;
    public final a a1;
    public cz1 a2;
    public boolean a3;
    public boolean a4;
    public float a5;
    public final pv1 a6;
    public final gx1 a7;
    public boolean b;
    public boolean b0;
    public boolean b1;
    public final rqa b2;
    public a77 b3;
    public boolean b4;
    public float b5;
    public float b6;
    public ValueAnimator b7;
    public a8 c;
    public NumberTextView c0;
    public final cx1 c1;
    public ViewGroup c2;
    public TLRPC.TL_replyKeyboardMarkup c3;
    public boolean c4;
    public float c5;
    public float c6;
    public boolean c7;
    public LinearLayout d;
    public int d0;
    public boolean d1;
    public int d2;
    public int d3;
    public int d4;
    public float d5;
    public float d6;
    public p59 d7;
    public CharSequence e;
    public int e0;
    public b6 e1;
    public final lsb e2;
    public boolean e3;
    public boolean e4;
    public float e5;
    public float e6;
    public final float[] e7;
    public String f;
    public n43 f0;
    public uw1 f1;
    public ViewPropertyAnimator f2;
    public PowerManager.WakeLock f3;
    public boolean f4;
    public float f5;
    public float f6;
    public final float[] f7;
    public Runnable g0;
    public pkc g1;
    public final yw1 g2;
    public AnimatorSet g3;
    public final gx1 g4;
    public boolean g5;
    public boolean g6;
    public final int[] g7;
    public float h;
    public boolean h0;
    public s59 h1;
    public final hc h2;
    public AnimatorSet h3;
    public final gf0 h4;
    public long h5;
    public boolean h6;
    public boolean h7;
    public boolean i0;
    public l99 i1;
    public final ImageView i2;
    public AnimatorSet i3;
    public final sx1 i4;
    public boolean i5;
    public boolean i6;
    public iw1 i7;
    public String j0;
    public on3 j1;
    public final ImageView j2;
    public AnimatorSet j3;
    public final b j4;
    public boolean j5;
    public boolean j6;
    public final gn2[] j7;
    public String k0;
    public boolean k1;
    public float k2;
    public byte k3;
    public final e k4;
    public int k5;
    public boolean k6;
    public long k7;
    public gv1 l0;
    public boolean l1;
    public ImageView l2;
    public boolean l3;
    public final Paint l4;
    public long l5;
    public final Paint l6;
    public byte l7;
    public ep0 m0;
    public boolean m1;
    public yw1 m2;
    public int m3;
    public boolean m4;
    public boolean m5;
    public float m6;
    public byte m7;
    public float n;
    public tx1 n0;
    public boolean n1;
    public final uw1 n2;
    public int n3;
    public boolean n4;
    public ValueAnimator n5;
    public final Rect n6;
    public boolean n7;
    public dp0 o0;
    public boolean o1;
    public final uw1 o2;
    public boolean o3;
    public boolean o4;
    public final TextPaint o5;
    public boolean o6;
    public long o7;
    public boolean p0;
    public Drawable p1;
    public final uw1 p2;
    public int p3;
    public boolean p4;
    public final Paint p5;
    public final pv1 p6;
    public Paint p7;
    public vba q0;
    public final pv1 q1;
    public final ImageView q2;
    public final boolean q3;
    public AnimatorSet q4;
    public final Paint q5;
    public a8 q6;
    public Paint q7;
    public float r;
    public lx1 r0;
    public wrc r1;
    public on9 r2;
    public long r3;
    public float r4;
    private final Path r5;
    public ArrayList r6;
    public boolean r7;
    public float s;
    public pv1 s0;
    public boolean s1;
    public boolean s2;
    public float s3;
    public int s4;
    private final Path s5;
    public boolean s6;
    public int s7;
    public int t0;
    public boolean t1;
    public TL_iv.RichMessage t2;
    public float t3;
    public boolean t4;
    public final RectF t5;
    public View t6;
    public int t7;
    public int u0;
    public float u1;
    public ex1 u2;
    public boolean u3;
    public AnimatedArrowDrawable u4;
    public final int[] u5;
    public boolean u6;
    public boolean u7;
    public pv1 v0;
    public float v1;
    public View v2;
    public int v3;
    public boolean v4;
    public final int[] v5;
    public boolean v6;
    public boolean v7;
    public boolean w;
    public ValueAnimator w0;
    public float w1;
    public my1 w2;
    public boolean w3;
    public boolean w4;
    public jl0 w5;
    public boolean w6;
    public py w7;
    public Runnable x;
    public float x0;
    public boolean x1;
    public final ImageView x2;
    public boolean x3;
    public boolean x4;
    public jl0 x5;
    public rx4 x6;
    public jw5 x7;
    public float y;
    public boolean y0;
    public float y1;
    public fx1 y2;
    public boolean y3;
    public final g y4;
    public final sh5 y5;
    public dc y6;
    public int y7;
    public boolean z0;
    public float z1;
    public yw1 z2;
    public boolean z3;
    public final pn z4;
    public boolean z5;
    public fo3 z6;
    public int z7;

    /* compiled from: r8-map-id-3add1f9a697af1b90a51a104c1d33d7a17d78b4e6d0fbd30b77c0ba26513afc3 */
    public class RecordCircle extends View {
        public int E;
        public final float F;
        public float G;
        public float H;
        public float I;
        public boolean J;
        public float K;
        public float L;
        public float M;
        public boolean N;
        public boolean O;
        public boolean P;
        public float Q;
        public final Paint R;
        private final Path S;
        public final Paint T;
        public final RectF U;
        public final int[] V;
        public final int[] W;
        public float a;
        public final float[] a0;
        public float b;
        public final float[] b0;
        public float c;
        public final int[] c0;
        public long d;
        public float d0;
        public float e;
        public float e0;
        public float f;
        public long f0;
        public long g0;
        public final gk0 h;
        public float h0;
        public float i0;
        public final gk0 n;
        public final float r;
        public final float s;
        public final RectF w;
        public boolean x;
        public final m y;

        public RecordCircle(Context context) {
            super(context);
            gk0 gk0Var = new gk0(11, 360928);
            this.h = gk0Var;
            gk0 gk0Var2 = new gk0(12, 360928);
            this.n = gk0Var2;
            this.r = hl.O(41.0f);
            this.s = hl.M(30.0f);
            this.w = new RectF();
            this.I = 0.0f;
            this.J = true;
            this.R = new Paint(1);
            this.S = new Path();
            this.T = new Paint(1);
            this.U = new RectF();
            this.V = new int[2];
            this.W = new int[2];
            this.a0 = new float[5];
            this.b0 = new float[5];
            this.c0 = new int[2];
            this.h0 = 1.0f;
            this.i0 = -1.0f;
            m mVar = new m(this, this);
            this.y = mVar;
            hlc.l(this, mVar);
            gk0Var.a = hl.M(47.0f);
            gk0Var.b = hl.M(55.0f);
            gk0Var.b();
            gk0Var2.a = hl.M(47.0f);
            gk0Var2.b = hl.M(55.0f);
            gk0Var2.b();
            float scaledTouchSlop = ViewConfiguration.get(context).getScaledTouchSlop();
            this.F = scaledTouchSlop * scaledTouchSlop;
            j();
        }

        public static float c(float f) {
            if (f < 0.0f) {
                return 0.0f;
            }
            if (f > 1.0f) {
                return 1.0f;
            }
            return f;
        }

        public static float f(float f) {
            float i = Utilities.i(f, 1.0f, 0.0f);
            return i < 0.5f ? irb.C(i, 4.0f, i, i) : 1.0f - (((float) Math.pow((i * (-2.0f)) + 2.0f, 3.0d)) / 2.0f);
        }

        public static float g(float f) {
            float i = 1.0f - Utilities.i(f, 1.0f, 0.0f);
            return dp1.v(i, i, i, 1.0f);
        }

        public static float k(float f, float f2) {
            if (f <= 0.0f) {
                return 0.0f;
            }
            return (float) (Math.sin(f * 3.141592653589793d * 2.0d * f2) * Math.exp((-f) * 8.5d));
        }

        public final void a() {
            ChatActivityEnterView.this.i5 = true;
            this.i0 = -1.0f;
        }

        public final void b() {
            ChatActivityEnterView chatActivityEnterView = ChatActivityEnterView.this;
            trb trbVar = chatActivityEnterView.K4;
            if (chatActivityEnterView.D4 != null) {
                return;
            }
            Drawable mutate = getResources().getDrawable(R.drawable.input_mic_pressed).mutate();
            chatActivityEnterView.D4 = mutate;
            int i = xrb.Tf;
            PorterDuff.Mode mode = PorterDuff.Mode.MULTIPLY;
            vsb.x(this, mutate, i, trbVar, mode);
            Drawable mutate2 = getResources().getDrawable(R.drawable.input_video_pressed).mutate();
            chatActivityEnterView.E4 = mutate2;
            vsb.x(this, mutate2, i, trbVar, mode);
            Drawable mutate3 = getResources().getDrawable(R.drawable.send_plane_24).mutate();
            chatActivityEnterView.F4 = mutate3;
            vsb.x(this, mutate3, i, trbVar, mode);
            Drawable mutate4 = getResources().getDrawable(R.drawable.input_mic).mutate();
            chatActivityEnterView.B4 = mutate4;
            int i2 = xrb.Nl;
            vsb.x(this, mutate4, i2, trbVar, mode);
            Drawable mutate5 = getResources().getDrawable(R.drawable.input_video).mutate();
            chatActivityEnterView.C4 = mutate5;
            vsb.x(this, mutate5, i2, trbVar, mode);
        }

        public final void d(Canvas canvas, Drawable drawable, Drawable drawable2, float f, int i) {
            ChatActivityEnterView chatActivityEnterView = ChatActivityEnterView.this;
            float f2 = drawable == chatActivityEnterView.F4 ? (this.d0 * 0.1f) + 1.0f : 1.0f;
            if (f2 != 1.0f) {
                canvas.save();
                canvas.scale(f2, f2, drawable.getBounds().exactCenterX(), drawable.getBounds().exactCenterY());
            }
            b();
            if (f == 0.0f || f == 1.0f || drawable2 == null) {
                boolean z = chatActivityEnterView.i5;
                a aVar = chatActivityEnterView.a1;
                if (z) {
                    float f3 = chatActivityEnterView.X4;
                    if (f3 == 1.0f) {
                        chatActivityEnterView.c1.setAlpha(1.0f);
                        if (aVar != null) {
                            aVar.setAlpha(1.0f);
                            aVar.setScaleX(1.0f);
                            aVar.setScaleY(1.0f);
                        }
                        setVisibility(8);
                    } else if (f3 < 1.0f) {
                        drawable.setAlpha(lq7.d4);
                        drawable.draw(canvas);
                    }
                } else {
                    drawable.setAlpha(i);
                    drawable.draw(canvas);
                }
            } else {
                canvas.save();
                canvas.scale(f, f, drawable.getBounds().centerX(), drawable.getBounds().centerY());
                float f4 = i;
                drawable.setAlpha((int) (f4 * f));
                drawable.draw(canvas);
                canvas.restore();
                canvas.save();
                float f5 = 1.0f - f;
                canvas.scale(f5, f5, drawable.getBounds().centerX(), drawable.getBounds().centerY());
                drawable2.setAlpha((int) (f4 * f5));
                drawable2.draw(canvas);
                canvas.restore();
            }
            if (f2 != 1.0f) {
                canvas.restore();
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
            int[] iArr3 = chatActivityEnterView.R1;
            int[] iArr4 = chatActivityEnterView.Q1;
            a aVar = chatActivityEnterView.a1;
            float f13 = chatActivityEnterView.d5;
            View view = (View) chatActivityEnterView.i1.getParent();
            float f14 = 0.0f;
            float f15 = 0.0f;
            while (view != null && view != getParent()) {
                f14 += view.getY();
                f15 += view.getX();
                view = view.getParent() instanceof View ? (View) view.getParent() : null;
            }
            float y = (chatActivityEnterView.i1.getY() + f14) - getY();
            float measuredHeight = chatActivityEnterView.i1.getMeasuredHeight() + y;
            float x = ((chatActivityEnterView.i1.getX() + f15) - getX()) + chatActivityEnterView.J;
            float x2 = (((chatActivityEnterView.i1.getX() + chatActivityEnterView.i1.getMeasuredWidth()) + f15) - getX()) - chatActivityEnterView.J;
            float min = Math.min(measuredHeight - y, hl.M(32.0f));
            float f16 = (y + measuredHeight) / 2.0f;
            float O = hl.O(19.0f);
            float[] fArr = this.a0;
            boolean I0 = chatActivityEnterView.I0(fArr);
            int[] iArr5 = this.V;
            if (I0) {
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
                    aVar.getLocationInWindow(this.W);
                    f4 = ((aVar.getWidth() + (r9[0] - iArr5[0])) - hl.O(3.0f)) - O;
                    f5 = ((aVar.getHeight() + (r9[1] - iArr5[1])) - hl.O(3.0f)) - O;
                }
                z = false;
            }
            float f18 = f(f13 / 0.62f);
            float f19 = f13 - 0.5f;
            float max = 0.56f * Math.max(0.0f, f19);
            float k = k(max, 5.2f);
            float k2 = k(max - 0.02f, 4.4f);
            float f20 = ((0.07f * k * (1.0f - f(f19 / 0.32f))) + 1.0f) * hl.S1(f3, O, f18);
            float S1 = hl.S1(f, f4, f18);
            float S12 = hl.S1(f2, f5, f18);
            float g = g(f13 / 0.58f);
            float f21 = f13 / 0.5f;
            float B = irb.B(k2, 0.09f, 1.0f, hl.S1(Math.min(min, f20 * 1.1f) * 0.8f, min, g(f21)));
            float M = hl.M(16.0f);
            if (f13 < 0.5f) {
                f6 = B;
                cos = hl.S1(S1 - (f20 * 0.35f), x2 - M, g(f21));
            } else {
                f6 = B;
                cos = x2 - (M * ((float) (Math.cos(((max * 3.141592653589793d) * 2.0d) * 2.6d) * Math.exp((-max) * 13.0f))));
            }
            float S13 = hl.S1((S1 - (f20 * 0.35f)) - f6, x, f((f13 - 0.16f) / 0.6f)) - (hl.M(5.0f) * k2);
            float S14 = hl.S1(S12, f16, g);
            float min2 = Math.min(S13, cos - f6);
            float f22 = f6 / 2.0f;
            RectF rectF = this.U;
            rectF.set(min2, S14 - f22, cos, S14 + f22);
            int f23 = fn2.f(f((f13 - 0.6f) / 0.4f), chatActivityEnterView.J0(xrb.Uf), chatActivityEnterView.J0(xrb.Pe));
            Paint paint3 = this.T;
            paint3.setColor(f23);
            paint3.setAlpha((int) (this.E * 1.0f));
            this.S.rewind();
            Path path = this.S;
            Path.Direction direction = Path.Direction.CW;
            path.addCircle(S1, S12, f20, direction);
            float f24 = cos - f22;
            if (f13 < 0.5f) {
                paint = paint3;
                float max2 = Math.max(hl.O(0.6f), 0.85f * f22 * ((float) Math.pow(1.0d - Math.pow(f21, 1.4d), 1.2d)));
                Path path2 = this.S;
                float f25 = S1 - f24;
                if (f25 <= 0.0f) {
                    iArr = iArr3;
                    iArr2 = iArr4;
                    f7 = S1;
                    f8 = S12;
                } else {
                    double i = (Utilities.i(1.0f - (((f25 - f22) - f20) / (f22 + f20)), 1.0f, 0.15f) * 45.0f) + 25.0f;
                    float radians = (float) Math.toRadians(i);
                    float radians2 = (float) Math.toRadians(i);
                    double d = radians;
                    float cos2 = (((float) Math.cos(d)) * f22) + f24;
                    float sin = S14 - (((float) Math.sin(d)) * f22);
                    f8 = S12;
                    float sin2 = (((float) Math.sin(d)) * f22) + S14;
                    double d2 = radians2;
                    float cos3 = S1 - (((float) Math.cos(d2)) * f20);
                    iArr2 = iArr4;
                    float sin3 = f8 - (((float) Math.sin(d2)) * f20);
                    f7 = S1;
                    float sin4 = (((float) Math.sin(d2)) * f20) + f8;
                    float f26 = (cos2 + cos3) / 2.0f;
                    float f27 = (S14 + f8) / 2.0f;
                    path2.moveTo(cos2, sin);
                    float f28 = f27 - max2;
                    iArr = iArr3;
                    path2.cubicTo(hl.S1(cos2, f26, 0.55f), hl.S1(sin, f28, 0.9f), hl.S1(f26, cos2, 0.3f), f28, f26, f28);
                    path2.cubicTo(hl.S1(f26, cos3, 0.3f), f28, hl.S1(cos3, f26, 0.55f), hl.S1(sin3, f28, 0.9f), cos3, sin3);
                    path2.lineTo(cos3, sin4);
                    float f29 = f27 + max2;
                    path2.cubicTo(hl.S1(cos3, f26, 0.55f), hl.S1(sin4, f29, 0.9f), hl.S1(f26, cos3, 0.3f), f29, f26, f29);
                    path2.cubicTo(hl.S1(f26, cos2, 0.3f), f29, hl.S1(cos2, f26, 0.55f), hl.S1(sin2, f29, 0.9f), cos2, sin2);
                    path2.close();
                }
            } else {
                iArr = iArr3;
                iArr2 = iArr4;
                f7 = S1;
                f8 = S12;
                paint = paint3;
            }
            boolean z2 = f13 >= 0.5f;
            RectF rectF2 = this.w;
            if (z2) {
                getLocationInWindow(iArr2);
                chatActivityEnterView.i1.getLocationInWindow(iArr);
                rectF2.set(rectF);
                rectF2.offset(r2[0] - r9[0], r2[1] - r9[1]);
                l99 l99Var = chatActivityEnterView.i1;
                float g2 = (g(f19 / 0.5f) * 0.65f) + 0.35f;
                l99Var.Q.set(rectF2);
                l99Var.R = g2;
                l99Var.invalidate();
            } else {
                this.S.addRoundRect(rectF, f22, f22, direction);
                l99 l99Var2 = chatActivityEnterView.i1;
                l99Var2.Q.set(rectF);
                l99Var2.R = -1.0f;
                l99Var2.invalidate();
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
                this.S.rewind();
                if (!z2) {
                    this.S.addRoundRect(rectF, f22, f22, direction);
                }
            } else {
                canvas2 = canvas;
                f9 = f8;
                paint2 = paint;
                f10 = f7;
            }
            canvas2.drawPath(this.S, paint2);
            float f31 = f13 < 1.0f ? 1.0f : 0.0f;
            if (f31 > 0.0f) {
                canvas2.save();
                float centerX = f10 - drawable.getBounds().centerX();
                float f32 = f9 - f2;
                if (z) {
                    float f33 = (fArr[3] - iArr5[0]) - drawable.getBounds().left;
                    float f34 = (fArr[4] - iArr5[1]) - drawable.getBounds().top;
                    f12 = f18;
                    centerX = hl.S1(centerX, f33, f12);
                    f32 = hl.S1(f32, f34, f12);
                } else {
                    f12 = f18;
                }
                canvas2.translate(centerX, f32);
                f11 = 1.0f;
                this.d0 = Math.min(this.d0, 1.0f - f12);
                d(canvas2, drawable, drawable2, this.f, (int) (f31 * 255.0f));
                canvas.restore();
            } else {
                f11 = 1.0f;
            }
            if (f13 >= f11) {
                l99 l99Var3 = chatActivityEnterView.i1;
                l99Var3.Q.set(rectF2);
                l99Var3.R = f11;
                l99Var3.invalidate();
            }
        }

        public float getControlsScale() {
            return ChatActivityEnterView.this.W4;
        }

        public float getScale() {
            return ChatActivityEnterView.this.V4;
        }

        public float getTransformToSeekbarProgressStep3() {
            return this.e;
        }

        public final void h(boolean z) {
            this.P = false;
            ChatActivityEnterView chatActivityEnterView = ChatActivityEnterView.this;
            if (!z) {
                chatActivityEnterView.j5 = false;
                chatActivityEnterView.Z4 = -1.0f;
                chatActivityEnterView.Y4 = -1.0f;
                chatActivityEnterView.X4 = 1.0f;
                chatActivityEnterView.e5 = 1.0f;
                chatActivityEnterView.f5 = 1.0f;
                chatActivityEnterView.g5 = true;
                chatActivityEnterView.h5 = 0L;
                chatActivityEnterView.b5 = 0.0f;
                chatActivityEnterView.W4 = 0.0f;
            }
            invalidate();
            chatActivityEnterView.d5 = 0.0f;
            chatActivityEnterView.Y0();
            chatActivityEnterView.a5 = 0.0f;
            chatActivityEnterView.V4 = 0.0f;
            chatActivityEnterView.U4 = 0.0f;
            chatActivityEnterView.S4 = false;
            this.f = 0.0f;
            chatActivityEnterView.i5 = false;
            l lVar = chatActivityEnterView.D2;
            if (lVar != null) {
                lVar.invalidate();
            }
        }

        public final void i() {
            ChatActivityEnterView chatActivityEnterView = ChatActivityEnterView.this;
            chatActivityEnterView.j5 = false;
            invalidate();
            l lVar = chatActivityEnterView.D2;
            if (lVar != null) {
                lVar.invalidate();
            }
        }

        @Override // android.view.View
        public final void invalidate() {
            super.invalidate();
            l lVar = ChatActivityEnterView.this.D2;
            if (lVar != null) {
                lVar.invalidate();
            }
        }

        public final void j() {
            ChatActivityEnterView chatActivityEnterView = ChatActivityEnterView.this;
            Paint paint = chatActivityEnterView.A4;
            int i = xrb.Uf;
            paint.setColor(chatActivityEnterView.J0(i));
            this.h.d.setColor(fn2.o(chatActivityEnterView.J0(i), 38));
            this.n.d.setColor(fn2.o(chatActivityEnterView.J0(i), 76));
            this.E = paint.getAlpha();
        }

        /* JADX WARN: Removed duplicated region for block: B:100:0x0426  */
        /* JADX WARN: Removed duplicated region for block: B:105:0x0447  */
        /* JADX WARN: Removed duplicated region for block: B:108:0x045f  */
        /* JADX WARN: Removed duplicated region for block: B:113:0x046f  */
        /* JADX WARN: Removed duplicated region for block: B:119:0x04a5  */
        /* JADX WARN: Removed duplicated region for block: B:138:0x04ea A[ADDED_TO_REGION] */
        /* JADX WARN: Removed duplicated region for block: B:157:0x05ac  */
        /* JADX WARN: Removed duplicated region for block: B:171:0x05cf  */
        /* JADX WARN: Removed duplicated region for block: B:178:0x05e7  */
        /* JADX WARN: Removed duplicated region for block: B:181:0x05f6  */
        /* JADX WARN: Removed duplicated region for block: B:184:0x0603  */
        /* JADX WARN: Removed duplicated region for block: B:190:0x05f9  */
        /* JADX WARN: Removed duplicated region for block: B:191:0x05ea  */
        /* JADX WARN: Removed duplicated region for block: B:194:0x067a  */
        /* JADX WARN: Removed duplicated region for block: B:199:0x0696  */
        /* JADX WARN: Removed duplicated region for block: B:216:0x0819  */
        /* JADX WARN: Removed duplicated region for block: B:233:0x0930  */
        /* JADX WARN: Removed duplicated region for block: B:241:0x0912  */
        /* JADX WARN: Removed duplicated region for block: B:271:0x0920  */
        /* JADX WARN: Removed duplicated region for block: B:289:0x059b A[ADDED_TO_REGION] */
        /* JADX WARN: Removed duplicated region for block: B:293:0x0495  */
        /* JADX WARN: Removed duplicated region for block: B:294:0x044c  */
        /* JADX WARN: Removed duplicated region for block: B:296:0x0420  */
        /* JADX WARN: Removed duplicated region for block: B:297:0x040f  */
        /* JADX WARN: Removed duplicated region for block: B:298:0x03a9  */
        /* JADX WARN: Removed duplicated region for block: B:301:0x0356  */
        /* JADX WARN: Removed duplicated region for block: B:307:0x02e1  */
        /* JADX WARN: Removed duplicated region for block: B:309:0x02be  */
        /* JADX WARN: Removed duplicated region for block: B:59:0x0297  */
        /* JADX WARN: Removed duplicated region for block: B:69:0x02c9  */
        /* JADX WARN: Removed duplicated region for block: B:72:0x02f5  */
        /* JADX WARN: Removed duplicated region for block: B:89:0x039b  */
        /* JADX WARN: Removed duplicated region for block: B:94:0x03c3  */
        /* JADX WARN: Removed duplicated region for block: B:97:0x041d  */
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
            float M;
            float f9;
            float f10;
            float f11;
            float f12;
            float f13;
            Paint paint;
            float[] fArr;
            float f14;
            int i2;
            float f15;
            float f16;
            float f17;
            Drawable drawable;
            Drawable drawable2;
            boolean z;
            boolean e;
            char c;
            float f18;
            float f19;
            float f20;
            float f21;
            float f22;
            float f23;
            char c2;
            ha2 G0;
            int i3;
            float f24;
            float f25;
            Drawable drawable3;
            int i4;
            Paint paint2;
            Drawable drawable4;
            Drawable drawable5;
            Drawable drawable6;
            Rect rect;
            char c3;
            float f26;
            float f27;
            l99 l99Var;
            l99 l99Var2;
            boolean z2;
            float A;
            l lVar;
            float f28;
            float f29;
            float f30;
            ChatActivityEnterView chatActivityEnterView = ChatActivityEnterView.this;
            int[] iArr3 = chatActivityEnterView.R1;
            int[] iArr4 = chatActivityEnterView.Q1;
            Rect rect2 = chatActivityEnterView.H4;
            Paint paint3 = chatActivityEnterView.A4;
            if (this.O) {
                return;
            }
            if (this.P) {
                int i5 = ChatActivityEnterView.X7;
                Paint paint4 = chatActivityEnterView.Y5;
                if (chatActivityEnterView.X5) {
                    if (chatActivityEnterView.O5 != null) {
                        float currentAnimationTimeMillis = (chatActivityEnterView.M5 != 0.0f ? AnimationUtils.currentAnimationTimeMillis() - chatActivityEnterView.N5 : chatActivityEnterView.T5) / 1000.0f;
                        float i6 = Utilities.i((currentAnimationTimeMillis - 0.04f) / (chatActivityEnterView.M5 != 0.0f ? 0.12f : 0.2f), 1.0f, 0.0f);
                        float S1 = hl.S1(chatActivityEnterView.R5, chatActivityEnterView.S5, i6);
                        if (i6 < 1.0f) {
                            canvas.save();
                            canvas.translate(Math.min(currentAnimationTimeMillis, 0.09f) * chatActivityEnterView.M5, 0.0f);
                            canvas.clipRect(S1, chatActivityEnterView.Q5, chatActivityEnterView.P5 + chatActivityEnterView.O5.getWidth(), chatActivityEnterView.Q5 + chatActivityEnterView.O5.getHeight());
                            paint4.setAlpha((int) ((1.0f - ChatActivityEnterView.V2(0.015f, 0.09f, currentAnimationTimeMillis)) * 255.0f));
                            canvas.drawBitmap(chatActivityEnterView.O5, chatActivityEnterView.P5, chatActivityEnterView.Q5, paint4);
                            canvas.restore();
                        }
                    }
                    hza hzaVar = chatActivityEnterView.L5;
                    if (hzaVar != null && hzaVar.b(canvas, 1.0f)) {
                        invalidate();
                    }
                }
                this.d = System.currentTimeMillis();
                return;
            }
            int measuredWidth = getMeasuredWidth() - hl.N(26.0f);
            int M2 = (int) (hl.M(170.0f) + 0.0f);
            this.K = chatActivityEnterView.k5 + measuredWidth;
            float f31 = M2;
            this.L = f31;
            float f32 = chatActivityEnterView.V4;
            float f33 = f32 <= 0.5f ? f32 / 0.5f : f32 <= 0.75f ? 1.0f - (((f32 - 0.5f) / 0.25f) * 0.1f) : (((f32 - 0.75f) / 0.25f) * 0.1f) + 0.9f;
            long currentTimeMillis = System.currentTimeMillis() - this.d;
            float f34 = this.b;
            float f35 = this.a;
            if (f34 != f35) {
                float f36 = this.c;
                f = 0.0f;
                float f37 = (currentTimeMillis * f36) + f35;
                this.a = f37;
                if (f36 > 0.0f) {
                    if (f37 > f34) {
                        this.a = f34;
                    }
                } else if (f37 < f34) {
                    this.a = f34;
                }
                invalidate();
            } else {
                f = 0.0f;
            }
            float interpolation = chatActivityEnterView.i5 ? v43.g.getInterpolation(1.0f - chatActivityEnterView.X4) * 0.7f : (chatActivityEnterView.X4 * 0.3f) + 0.7f;
            float f38 = this.s * this.a;
            float f39 = this.r;
            float f40 = (f38 + f39) * f33 * interpolation;
            float f41 = f;
            this.e = f41;
            float f42 = chatActivityEnterView.d5;
            float[] fArr2 = this.b0;
            if (f42 != f41) {
                i = 2;
                if (chatActivityEnterView.i1 != null) {
                    float f43 = f42 > 0.38f ? 1.0f : f42 / 0.38f;
                    iArr = iArr3;
                    if (f42 > 0.63f) {
                        f2 = f39;
                        f30 = 1.0f;
                        f28 = 0.0f;
                        f29 = 0.25f;
                    } else {
                        f2 = f39;
                        f28 = 0.0f;
                        f29 = 0.25f;
                        f30 = dp1.f(f42, 0.38f, 0.25f, 0.0f);
                    }
                    this.e = Math.max(f28, ((chatActivityEnterView.d5 - 0.38f) - f29) / 0.37f);
                    v43 v43Var = v43.j;
                    float interpolation2 = v43Var.getInterpolation(f43);
                    float interpolation3 = v43Var.getInterpolation(f30);
                    this.e = v43Var.getInterpolation(this.e);
                    float M3 = hl.M(8.0f);
                    float A2 = se4.A(1.0f, interpolation3, ((hl.M(16.0f) * interpolation2) + f40) - M3, M3);
                    f3 = interpolation3;
                    f5 = interpolation2;
                    f6 = 0.0f;
                    f7 = 0.0f;
                    iArr2 = iArr4;
                    f4 = A2;
                    f9 = 1.0f;
                    if (chatActivityEnterView.k0()) {
                        f10 = f9;
                        if (chatActivityEnterView.U6 > f7 && chatActivityEnterView.a5 == f7) {
                            float M4 = hl.M(19.0f);
                            if (chatActivityEnterView.I0(fArr2)) {
                                M4 = fArr2[i];
                            }
                            f11 = f5;
                            f4 = hl.S1(f4, M4, chatActivityEnterView.U6);
                            if (this.e <= 0.0f) {
                                f12 = f40;
                                paint3.setColor(fn2.f(this.e, chatActivityEnterView.J0(xrb.Uf), chatActivityEnterView.J0(xrb.bg)));
                            } else {
                                f12 = f40;
                                paint3.setColor(chatActivityEnterView.J0(xrb.Uf));
                            }
                            b();
                            Drawable drawable7 = null;
                            if (chatActivityEnterView.j5) {
                                f13 = f4;
                                paint = paint3;
                                fArr = fArr2;
                                f14 = f3;
                                i2 = measuredWidth;
                                f15 = 12.0f;
                                f16 = 150.0f;
                                f17 = f6;
                                drawable = chatActivityEnterView.d1 ? chatActivityEnterView.E4 : chatActivityEnterView.D4;
                                rect2.set(i2 - hl.M(12.0f), M2 - hl.M(12.0f), hl.M(12.0f) + i2, hl.M(12.0f) + M2);
                                drawable2 = null;
                            } else {
                                float f44 = this.f;
                                f15 = 12.0f;
                                f16 = 150.0f;
                                if (f44 != 1.0f) {
                                    float f45 = (currentTimeMillis / 150.0f) + f44;
                                    this.f = f45;
                                    if (f45 > 1.0f) {
                                        this.f = 1.0f;
                                    }
                                    drawable7 = chatActivityEnterView.d1 ? chatActivityEnterView.E4 : chatActivityEnterView.D4;
                                }
                                Drawable drawable8 = drawable7;
                                drawable = chatActivityEnterView.F4;
                                i2 = measuredWidth;
                                f17 = f6;
                                int i7 = i;
                                fArr = fArr2;
                                f14 = f3;
                                paint = paint3;
                                f13 = f4;
                                rect2.set(dp1.A(i7, i2, drawable), dp1.y(i7, M2, drawable), dp1.w(i7, i2, drawable), dp1.i(i7, M2, drawable));
                                if (drawable8 != null) {
                                    drawable8.setBounds(dp1.A(i7, i2, drawable8), dp1.y(i7, M2, drawable8), dp1.w(i7, i2, drawable8), dp1.i(i7, M2, drawable8));
                                }
                                drawable2 = drawable8;
                            }
                            Drawable drawable9 = drawable;
                            drawable9.setBounds(rect2);
                            z = this.x;
                            float f46 = chatActivityEnterView.c5;
                            if (z) {
                                float f47 = f46 - 0.01f;
                                chatActivityEnterView.c5 = f47;
                                if (f47 < 0.0f) {
                                    this.x = true;
                                    chatActivityEnterView.c5 = 0.0f;
                                }
                            } else {
                                float f48 = f46 + 0.01f;
                                chatActivityEnterView.c5 = f48;
                                if (f48 > 1.0f) {
                                    this.x = false;
                                    chatActivityEnterView.c5 = 1.0f;
                                }
                            }
                            e = oa6.e(360928);
                            gk0 gk0Var = this.n;
                            gk0 gk0Var2 = this.h;
                            if (e) {
                                c = 1;
                            } else {
                                gk0Var2.a = hl.M(47.0f);
                                c = 1;
                                gk0Var2.b = (hl.M(15.0f) * 0.6f) + hl.M(47.0f);
                                gk0Var.a = hl.M(50.0f);
                                gk0Var.b = (hl.M(f15) * 0.6f) + hl.M(50.0f);
                                gk0Var.f(currentTimeMillis);
                                gk0Var.e(gk0Var.t, 1.01f);
                                gk0Var2.f(currentTimeMillis);
                                gk0Var2.e(gk0Var2.t, 1.02f);
                            }
                            this.d = System.currentTimeMillis();
                            float f49 = chatActivityEnterView.X4;
                            float f50 = f49 <= 0.7f ? 1.0f : f49 / 0.7f;
                            if (chatActivityEnterView.E1) {
                                float f51 = chatActivityEnterView.a5;
                                if (f51 > 0.0f) {
                                    f18 = 1.0f;
                                    f19 = 1.0f - v43.g.getInterpolation(Math.min(1.0f, f51));
                                    f20 = (chatActivityEnterView.k0() ? f18 - chatActivityEnterView.U6 : f18) * f19;
                                    f21 = f18 - f11;
                                    f22 = f20 * f21 * f50;
                                    f23 = chatActivityEnterView.d5;
                                    if (f23 != 0.0f && chatActivityEnterView.i1 == null) {
                                        f22 *= f18 - Math.min(f18, f23);
                                    }
                                    if (chatActivityEnterView.i5) {
                                        float f52 = this.i0;
                                        if (f52 < 0.0f) {
                                            f52 = Math.min(chatActivityEnterView.X4, 0.999f);
                                            this.i0 = f52;
                                        }
                                        f22 *= c((1.0f - chatActivityEnterView.X4) / (1.0f - Math.max(0.0f, f52)));
                                    } else {
                                        this.i0 = -1.0f;
                                    }
                                    long uptimeMillis = SystemClock.uptimeMillis();
                                    c2 = (Build.VERSION.SDK_INT >= 33 || (lVar = chatActivityEnterView.D2) == null || !lVar.E0 || !xrb.I.o() || hl.B(chatActivityEnterView.J0(xrb.d6)) >= 0.5f || (!chatActivityEnterView.u3 && chatActivityEnterView.a5 == 0.0f && chatActivityEnterView.d5 == 0.0f && !chatActivityEnterView.i5)) ? (char) 0 : c;
                                    int i8 = ChatActivityEnterView.X7;
                                    G0 = chatActivityEnterView.G0();
                                    i3 = i2;
                                    if (c2 != 0 || G0 == null) {
                                        f24 = f50;
                                        if (this.e0 > 0.0f && G0 != null) {
                                            G0.invalidate();
                                        }
                                        this.e0 = 0.0f;
                                        this.g0 = 0L;
                                    } else {
                                        if (this.g0 == 0 || uptimeMillis - this.f0 > 300) {
                                            this.g0 = uptimeMillis;
                                            this.h0 = 1.0f;
                                            dsc dscVar = chatActivityEnterView.N6;
                                            if (dscVar == null) {
                                                dscVar = new dsc();
                                                chatActivityEnterView.N6 = dscVar;
                                            }
                                            if (G0.h == null) {
                                                G0.h = new i01((Object) chatActivityEnterView, (Object) G0, (byte) 20);
                                            }
                                            dscVar.e = uptimeMillis;
                                            dscVar.c = 0.0f;
                                            dscVar.d = uptimeMillis;
                                            for (int i9 = 0; i9 < 160; i9++) {
                                                dscVar.o[i9] = false;
                                            }
                                            dscVar.u = 0L;
                                            dscVar.p = 0.0f;
                                        }
                                        float min = Math.min(50.0f, Math.max(0.0f, uptimeMillis - this.f0));
                                        on3 on3Var = chatActivityEnterView.j1;
                                        if (on3Var == null || !on3Var.q() || chatActivityEnterView.E1) {
                                            f24 = f50;
                                        } else {
                                            f24 = f50;
                                            this.h0 = dp1.x(min, f16, this.h0, 0.0f);
                                        }
                                        float c4 = c(f22) * v43.g.getInterpolation(c((uptimeMillis - this.g0) / 200.0f)) * this.h0;
                                        if (c4 > 0.0f || this.e0 > 0.0f) {
                                            G0.invalidate();
                                        }
                                        this.e0 = c4;
                                        this.f0 = uptimeMillis;
                                    }
                                    if (oa6.e(360928) && f14 != 1.0f && ((f17 < 0.4f || (chatActivityEnterView.E1 && f20 > 0.01f)) && f24 > 0.0f && !chatActivityEnterView.i5)) {
                                        if (this.J) {
                                            float f53 = this.I;
                                            if (f53 != 1.0f) {
                                                float f54 = f53 + 0.04f;
                                                this.I = f54;
                                                if (f54 > 1.0f) {
                                                    this.I = 1.0f;
                                                }
                                            }
                                        }
                                        float f55 = this.Q;
                                        z2 = chatActivityEnterView.t1;
                                        A = se4.A(!z2 ? 1.0f : 0.0f, f55, 0.18f, f55);
                                        this.Q = A;
                                        if (Math.abs((!z2 ? 1.0f : 0.0f) - A) > 0.01f) {
                                            invalidate();
                                        }
                                        if (!this.N && this.Q < 0.99f) {
                                            float interpolation4 = (1.0f - this.Q) * v43.g.getInterpolation(this.I);
                                            canvas.save();
                                            float A3 = irb.A(gk0Var.t, 1.4f, 0.878f, f20 * chatActivityEnterView.V4 * f21 * f24 * interpolation4);
                                            canvas.scale(A3, A3, i3 + chatActivityEnterView.k5, f31);
                                            gk0Var.a(i3 + chatActivityEnterView.k5, f31, canvas, gk0Var.d);
                                            canvas.restore();
                                            float f56 = ((gk0Var2.t * 1.4f) + 0.926f) * f20 * chatActivityEnterView.V4 * f21 * f24 * interpolation4;
                                            canvas.save();
                                            canvas.scale(f56, f56, i3 + chatActivityEnterView.k5, f31);
                                            gk0Var2.a(i3 + chatActivityEnterView.k5, f31, canvas, gk0Var2.d);
                                            canvas.restore();
                                        }
                                    }
                                    float max = (chatActivityEnterView.i5 || chatActivityEnterView.X4 >= 1.0f) ? f13 : Math.max(f13, hl.M(19.0f));
                                    if (this.N) {
                                        Drawable drawable10 = drawable2;
                                        f25 = f31;
                                        drawable3 = drawable10;
                                        i4 = i3;
                                        paint2 = paint;
                                    } else {
                                        paint2 = paint;
                                        paint2.setAlpha((int) (this.E * f10));
                                        if (chatActivityEnterView.V4 == 1.0f) {
                                            float f57 = chatActivityEnterView.d5;
                                            char c5 = (f57 == 0.0f || !chatActivityEnterView.J1 || chatActivityEnterView.d1 || (l99Var2 = chatActivityEnterView.i1) == null || l99Var2.S) ? (char) 0 : c;
                                            if (c5 == 0) {
                                                Drawable drawable11 = drawable2;
                                                f25 = f31;
                                                float f58 = f11;
                                                drawable5 = drawable9;
                                                if (f57 == 0.0f) {
                                                    drawable6 = drawable11;
                                                    rect = rect2;
                                                    c3 = c5;
                                                    f26 = f21;
                                                    f11 = f58;
                                                    f27 = 1.0f;
                                                    canvas.drawCircle(i3 + chatActivityEnterView.k5, f25, max, paint2);
                                                } else if (chatActivityEnterView.d1 || this.e <= 0.0f || (l99Var = chatActivityEnterView.i1) == null || (chatActivityEnterView.J1 && l99Var.S)) {
                                                    drawable6 = drawable11;
                                                    rect = rect2;
                                                    c3 = c5;
                                                    f26 = f21;
                                                    f11 = f58;
                                                    f27 = 1.0f;
                                                    canvas.drawCircle(i3 + chatActivityEnterView.k5, f25, (1.0f - this.e) * max, paint2);
                                                } else {
                                                    float f59 = f25 + max;
                                                    float f60 = f25 - max;
                                                    float f61 = i3 + chatActivityEnterView.k5;
                                                    float f62 = f61 + max;
                                                    float f63 = f61 - max;
                                                    drawable6 = drawable11;
                                                    f26 = f21;
                                                    f11 = f58;
                                                    int i10 = 0;
                                                    c3 = c5;
                                                    int i11 = 0;
                                                    for (View view = (View) l99Var.getParent(); view != getParent(); view = (View) view.getParent()) {
                                                        i11 = (int) (view.getY() + i11);
                                                        i10 = (int) (view.getX() + i10);
                                                    }
                                                    float f64 = i11;
                                                    float y = (l99Var.getY() + f64) - getY();
                                                    float y2 = ((l99Var.getY() + l99Var.getMeasuredHeight()) + f64) - getY();
                                                    float f65 = i10;
                                                    float x = (((l99Var.getX() + l99Var.getMeasuredWidth()) + f65) - getX()) - chatActivityEnterView.J;
                                                    float x2 = ((l99Var.getX() + f65) - getX()) + chatActivityEnterView.J;
                                                    rect = rect2;
                                                    if (!chatActivityEnterView.d1) {
                                                        l99Var.getMeasuredHeight();
                                                    }
                                                    float S12 = hl.S1(f60, y, this.e);
                                                    float S13 = hl.S1(f59, y2, this.e);
                                                    float S14 = hl.S1(f63, x2, this.e);
                                                    float S15 = hl.S1(f62, x, this.e);
                                                    RectF rectF = this.w;
                                                    rectF.set(S14, S12, S15, S13);
                                                    if (chatActivityEnterView.J1) {
                                                        getLocationInWindow(iArr2);
                                                        chatActivityEnterView.i1.getLocationInWindow(iArr);
                                                        rectF.offset(r2[0] - r4[0], r2[c] - r4[c]);
                                                        l99 l99Var3 = chatActivityEnterView.i1;
                                                        float f66 = this.e;
                                                        l99Var3.Q.set(rectF);
                                                        l99Var3.R = f66;
                                                        l99Var3.invalidate();
                                                    } else {
                                                        chatActivityEnterView.i1.a(canvas, rectF, this.e);
                                                    }
                                                }
                                                if (c3 != 0) {
                                                    canvas.save();
                                                    float f67 = f27 - f17;
                                                    canvas.translate(chatActivityEnterView.k5, 0.0f);
                                                    this.d0 = c((max - hl.M(19.0f)) / Math.max(f27, f2 - hl.M(19.0f)));
                                                    int z3 = (int) se4.z(f27, f14, f67, 255.0f);
                                                    if (chatActivityEnterView.d5 != 0.0f && drawable5 == chatActivityEnterView.F4 && chatActivityEnterView.J1) {
                                                        float[] fArr3 = fArr;
                                                        if (chatActivityEnterView.I0(fArr3)) {
                                                            getLocationInWindow(this.c0);
                                                            int intrinsicWidth = drawable5.getIntrinsicWidth();
                                                            int intrinsicHeight = drawable5.getIntrinsicHeight();
                                                            float f68 = (fArr3[3] - r2[0]) - chatActivityEnterView.k5;
                                                            float f69 = fArr3[4] - r2[c];
                                                            Rect rect3 = rect;
                                                            float f70 = rect3.left;
                                                            float f71 = rect3.top;
                                                            float f72 = f11;
                                                            int round = Math.round(hl.S1(f70, f68, f72));
                                                            int round2 = Math.round(hl.S1(f71, f69, f72));
                                                            drawable5.setBounds(round, round2, intrinsicWidth + round, intrinsicHeight + round2);
                                                            this.d0 = f26;
                                                            z3 = (int) (f67 * 255.0f);
                                                        }
                                                    }
                                                    float f73 = this.Q;
                                                    if (f73 <= 0.01f || chatActivityEnterView.d5 != 0.0f) {
                                                        i4 = i3;
                                                        drawable3 = drawable6;
                                                        Drawable drawable12 = drawable5;
                                                        int i12 = z3;
                                                        drawable4 = drawable12;
                                                        d(canvas, drawable4, drawable3, this.f, i12);
                                                    } else {
                                                        float f74 = z3;
                                                        int i13 = (int) ((1.0f - f73) * f74);
                                                        Drawable drawable13 = drawable5;
                                                        drawable3 = drawable6;
                                                        d(canvas, drawable13, drawable3, this.f, i13);
                                                        float S16 = hl.S1(0.6f, 1.0f, this.Q) * hl.O(6.5f);
                                                        Paint paint5 = this.R;
                                                        paint5.setColor(-1);
                                                        paint5.setAlpha((int) (f74 * this.Q));
                                                        RectF rectF2 = hl.P;
                                                        i4 = i3;
                                                        float f75 = i4;
                                                        rectF2.set(f75 - S16, f25 - S16, f75 + S16, S16 + f25);
                                                        canvas.drawRoundRect(rectF2, hl.O(3.0f), hl.O(3.0f), paint5);
                                                        drawable4 = drawable13;
                                                    }
                                                    canvas.restore();
                                                } else {
                                                    drawable4 = drawable5;
                                                    i4 = i3;
                                                    drawable3 = drawable6;
                                                }
                                                if (chatActivityEnterView.V4 != 1.0f) {
                                                    canvas.drawCircle(i4 + chatActivityEnterView.k5, f25, max, paint2);
                                                    float f76 = chatActivityEnterView.i5 ? 1.0f - chatActivityEnterView.X4 : 1.0f;
                                                    canvas.save();
                                                    canvas.translate(chatActivityEnterView.k5, 0.0f);
                                                    this.d0 = c((max - hl.M(19.0f)) / Math.max(1.0f, f2 - hl.M(19.0f)));
                                                    d(canvas, drawable4, drawable3, this.f, (int) (f76 * 255.0f));
                                                    canvas.restore();
                                                }
                                                this.M = max;
                                            }
                                            drawable5 = drawable9;
                                            e(canvas, i3 + chatActivityEnterView.k5, f31, f12, drawable5, drawable2);
                                            Drawable drawable14 = drawable2;
                                            f25 = f31;
                                            drawable6 = drawable14;
                                            rect = rect2;
                                            c3 = c5;
                                            f26 = f21;
                                            f27 = 1.0f;
                                            if (c3 != 0) {
                                            }
                                            if (chatActivityEnterView.V4 != 1.0f) {
                                            }
                                            this.M = max;
                                        }
                                        Drawable drawable15 = drawable2;
                                        f25 = f31;
                                        drawable3 = drawable15;
                                        i4 = i3;
                                    }
                                    drawable4 = drawable9;
                                    if (chatActivityEnterView.V4 != 1.0f) {
                                    }
                                    this.M = max;
                                }
                            }
                            f18 = 1.0f;
                            f19 = 1.0f;
                            f20 = (chatActivityEnterView.k0() ? f18 - chatActivityEnterView.U6 : f18) * f19;
                            f21 = f18 - f11;
                            f22 = f20 * f21 * f50;
                            f23 = chatActivityEnterView.d5;
                            if (f23 != 0.0f) {
                                f22 *= f18 - Math.min(f18, f23);
                            }
                            if (chatActivityEnterView.i5) {
                            }
                            long uptimeMillis2 = SystemClock.uptimeMillis();
                            if (Build.VERSION.SDK_INT >= 33) {
                            }
                            int i82 = ChatActivityEnterView.X7;
                            G0 = chatActivityEnterView.G0();
                            i3 = i2;
                            if (c2 != 0) {
                            }
                            f24 = f50;
                            if (this.e0 > 0.0f) {
                                G0.invalidate();
                            }
                            this.e0 = 0.0f;
                            this.g0 = 0L;
                            if (oa6.e(360928)) {
                                if (this.J) {
                                }
                                float f552 = this.Q;
                                z2 = chatActivityEnterView.t1;
                                A = se4.A(!z2 ? 1.0f : 0.0f, f552, 0.18f, f552);
                                this.Q = A;
                                if (Math.abs((!z2 ? 1.0f : 0.0f) - A) > 0.01f) {
                                }
                                if (!this.N) {
                                    float interpolation42 = (1.0f - this.Q) * v43.g.getInterpolation(this.I);
                                    canvas.save();
                                    float A32 = irb.A(gk0Var.t, 1.4f, 0.878f, f20 * chatActivityEnterView.V4 * f21 * f24 * interpolation42);
                                    canvas.scale(A32, A32, i3 + chatActivityEnterView.k5, f31);
                                    gk0Var.a(i3 + chatActivityEnterView.k5, f31, canvas, gk0Var.d);
                                    canvas.restore();
                                    float f562 = ((gk0Var2.t * 1.4f) + 0.926f) * f20 * chatActivityEnterView.V4 * f21 * f24 * interpolation42;
                                    canvas.save();
                                    canvas.scale(f562, f562, i3 + chatActivityEnterView.k5, f31);
                                    gk0Var2.a(i3 + chatActivityEnterView.k5, f31, canvas, gk0Var2.d);
                                    canvas.restore();
                                }
                            }
                            if (chatActivityEnterView.i5) {
                            }
                            if (this.N) {
                            }
                            drawable4 = drawable9;
                            if (chatActivityEnterView.V4 != 1.0f) {
                            }
                            this.M = max;
                        }
                    } else {
                        f10 = f9;
                    }
                    f11 = f5;
                    if (this.e <= 0.0f) {
                    }
                    b();
                    Drawable drawable72 = null;
                    if (chatActivityEnterView.j5) {
                    }
                    Drawable drawable92 = drawable;
                    drawable92.setBounds(rect2);
                    z = this.x;
                    float f462 = chatActivityEnterView.c5;
                    if (z) {
                    }
                    e = oa6.e(360928);
                    gk0 gk0Var3 = this.n;
                    gk0 gk0Var22 = this.h;
                    if (e) {
                    }
                    this.d = System.currentTimeMillis();
                    float f492 = chatActivityEnterView.X4;
                    if (f492 <= 0.7f) {
                    }
                    if (chatActivityEnterView.E1) {
                    }
                    f18 = 1.0f;
                    f19 = 1.0f;
                    f20 = (chatActivityEnterView.k0() ? f18 - chatActivityEnterView.U6 : f18) * f19;
                    f21 = f18 - f11;
                    f22 = f20 * f21 * f50;
                    f23 = chatActivityEnterView.d5;
                    if (f23 != 0.0f) {
                    }
                    if (chatActivityEnterView.i5) {
                    }
                    long uptimeMillis22 = SystemClock.uptimeMillis();
                    if (Build.VERSION.SDK_INT >= 33) {
                    }
                    int i822 = ChatActivityEnterView.X7;
                    G0 = chatActivityEnterView.G0();
                    i3 = i2;
                    if (c2 != 0) {
                    }
                    f24 = f50;
                    if (this.e0 > 0.0f) {
                    }
                    this.e0 = 0.0f;
                    this.g0 = 0L;
                    if (oa6.e(360928)) {
                    }
                    if (chatActivityEnterView.i5) {
                    }
                    if (this.N) {
                    }
                    drawable4 = drawable92;
                    if (chatActivityEnterView.V4 != 1.0f) {
                    }
                    this.M = max;
                }
            } else {
                i = 2;
            }
            iArr = iArr3;
            f2 = f39;
            float f77 = chatActivityEnterView.a5;
            if (f77 != 0.0f) {
                if (chatActivityEnterView.E1) {
                    iArr2 = iArr4;
                    f9 = 0.0f;
                    f5 = 0.0f;
                    f4 = 0.0f;
                    f6 = 1.0f;
                    f3 = 0.0f;
                    f7 = 0.0f;
                } else {
                    float f78 = f77 > 0.6f ? 1.0f : f77 / 0.6f;
                    iArr2 = iArr4;
                    if (chatActivityEnterView.h0) {
                        f8 = 0.0f;
                    } else {
                        f8 = 0.0f;
                        f77 = dp1.f(f77, 0.6f, 0.4f, 0.0f);
                    }
                    v43 v43Var2 = v43.j;
                    f5 = v43Var2.getInterpolation(f78);
                    float interpolation5 = v43Var2.getInterpolation(f77);
                    if (!chatActivityEnterView.k0()) {
                        M = (hl.M(16.0f) * f5) + f40;
                    } else if (chatActivityEnterView.U6 > f8) {
                        float M5 = hl.M(19.0f);
                        if (chatActivityEnterView.I0(fArr2)) {
                            M5 = fArr2[i];
                        }
                        M = hl.S1(f40, M5, chatActivityEnterView.U6);
                    } else {
                        M = f40;
                    }
                    f4 = M * (1.0f - interpolation5);
                    if (oa6.e(360928)) {
                        float f79 = chatActivityEnterView.a5;
                        if (f79 > 0.6f) {
                            f3 = 0.0f;
                            float max2 = Math.max(0.0f, 1.0f - ((f79 - 0.6f) / 0.4f));
                            f6 = interpolation5;
                            f9 = max2;
                            f7 = 0.0f;
                        }
                    }
                    f3 = 0.0f;
                    f6 = interpolation5;
                    f7 = 0.0f;
                }
                if (chatActivityEnterView.k0()) {
                }
                f11 = f5;
                if (this.e <= 0.0f) {
                }
                b();
                Drawable drawable722 = null;
                if (chatActivityEnterView.j5) {
                }
                Drawable drawable922 = drawable;
                drawable922.setBounds(rect2);
                z = this.x;
                float f4622 = chatActivityEnterView.c5;
                if (z) {
                }
                e = oa6.e(360928);
                gk0 gk0Var32 = this.n;
                gk0 gk0Var222 = this.h;
                if (e) {
                }
                this.d = System.currentTimeMillis();
                float f4922 = chatActivityEnterView.X4;
                if (f4922 <= 0.7f) {
                }
                if (chatActivityEnterView.E1) {
                }
                f18 = 1.0f;
                f19 = 1.0f;
                f20 = (chatActivityEnterView.k0() ? f18 - chatActivityEnterView.U6 : f18) * f19;
                f21 = f18 - f11;
                f22 = f20 * f21 * f50;
                f23 = chatActivityEnterView.d5;
                if (f23 != 0.0f) {
                }
                if (chatActivityEnterView.i5) {
                }
                long uptimeMillis222 = SystemClock.uptimeMillis();
                if (Build.VERSION.SDK_INT >= 33) {
                }
                int i8222 = ChatActivityEnterView.X7;
                G0 = chatActivityEnterView.G0();
                i3 = i2;
                if (c2 != 0) {
                }
                f24 = f50;
                if (this.e0 > 0.0f) {
                }
                this.e0 = 0.0f;
                this.g0 = 0L;
                if (oa6.e(360928)) {
                }
                if (chatActivityEnterView.i5) {
                }
                if (this.N) {
                }
                drawable4 = drawable922;
                if (chatActivityEnterView.V4 != 1.0f) {
                }
                this.M = max;
            }
            iArr2 = iArr4;
            f3 = 0.0f;
            f4 = f40;
            f5 = 0.0f;
            f6 = 0.0f;
            f7 = 0.0f;
            f9 = 1.0f;
            if (chatActivityEnterView.k0()) {
            }
            f11 = f5;
            if (this.e <= 0.0f) {
            }
            b();
            Drawable drawable7222 = null;
            if (chatActivityEnterView.j5) {
            }
            Drawable drawable9222 = drawable;
            drawable9222.setBounds(rect2);
            z = this.x;
            float f46222 = chatActivityEnterView.c5;
            if (z) {
            }
            e = oa6.e(360928);
            gk0 gk0Var322 = this.n;
            gk0 gk0Var2222 = this.h;
            if (e) {
            }
            this.d = System.currentTimeMillis();
            float f49222 = chatActivityEnterView.X4;
            if (f49222 <= 0.7f) {
            }
            if (chatActivityEnterView.E1) {
            }
            f18 = 1.0f;
            f19 = 1.0f;
            f20 = (chatActivityEnterView.k0() ? f18 - chatActivityEnterView.U6 : f18) * f19;
            f21 = f18 - f11;
            f22 = f20 * f21 * f50;
            f23 = chatActivityEnterView.d5;
            if (f23 != 0.0f) {
            }
            if (chatActivityEnterView.i5) {
            }
            long uptimeMillis2222 = SystemClock.uptimeMillis();
            if (Build.VERSION.SDK_INT >= 33) {
            }
            int i82222 = ChatActivityEnterView.X7;
            G0 = chatActivityEnterView.G0();
            i3 = i2;
            if (c2 != 0) {
            }
            f24 = f50;
            if (this.e0 > 0.0f) {
            }
            this.e0 = 0.0f;
            this.g0 = 0L;
            if (oa6.e(360928)) {
            }
            if (chatActivityEnterView.i5) {
            }
            if (this.N) {
            }
            drawable4 = drawable9222;
            if (chatActivityEnterView.V4 != 1.0f) {
            }
            this.M = max;
        }

        @Override // android.view.View
        public final void onMeasure(int i, int i2) {
            View.MeasureSpec.getSize(i);
            super.onMeasure(i, View.MeasureSpec.makeMeasureSpec(hl.M(194.0f), TLObject.FLAG_30));
            float measuredWidth = getMeasuredWidth() * 0.35f;
            if (measuredWidth > hl.M(140.0f)) {
                measuredWidth = hl.M(140.0f);
            }
            ChatActivityEnterView chatActivityEnterView = ChatActivityEnterView.this;
            chatActivityEnterView.k5 = (int) ((1.0f - chatActivityEnterView.X4) * (-measuredWidth));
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
            chatActivityEnterView.W4 = f;
            l lVar = chatActivityEnterView.D2;
            if (lVar != null) {
                lVar.invalidate();
            }
        }

        public void setScale(float f) {
            ChatActivityEnterView.this.V4 = f;
            invalidate();
        }

        public void setTransformToSeekbar(float f) {
            ChatActivityEnterView.this.d5 = f;
            invalidate();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* compiled from: r8-map-id-3add1f9a697af1b90a51a104c1d33d7a17d78b4e6d0fbd30b77c0ba26513afc3 */
    public class SlideTextView extends View {
        public StaticLayout E;
        public StaticLayout F;
        public boolean G;
        public boolean H;
        public final Rect I;
        public hf0 J;
        public int K;
        public final boolean L;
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
            this.I = new Rect();
            boolean z = hl.q.x <= hl.M(320.0f);
            this.L = z;
            TextPaint textPaint = new TextPaint(1);
            this.a = textPaint;
            textPaint.setTextSize(hl.M(z ? 13.0f : 15.0f));
            TextPaint textPaint2 = new TextPaint(1);
            this.b = textPaint2;
            jl9.o(textPaint2, hl.M(15.0f));
            int i = xrb.Nl;
            int i2 = ChatActivityEnterView.X7;
            paint.setColor(ChatActivityEnterView.this.J0(i));
            paint.setStyle(Paint.Style.STROKE);
            paint.setStrokeWidth(hl.O(z ? 1.0f : 1.6f));
            paint.setStrokeCap(Paint.Cap.ROUND);
            paint.setStrokeJoin(Paint.Join.ROUND);
            String M0 = xd6.M0(2131745033, null);
            this.d = M0;
            String M02 = xd6.M0(2131752562, "Cancel");
            this.e = M02;
            this.x = M0.toLowerCase().indexOf(M02.toLowerCase());
            b();
        }

        public final void a() {
            this.r = 1.0f;
        }

        public final void b() {
            int i = xrb.eg;
            int i2 = ChatActivityEnterView.X7;
            ChatActivityEnterView chatActivityEnterView = ChatActivityEnterView.this;
            int J0 = chatActivityEnterView.J0(i);
            TextPaint textPaint = this.a;
            textPaint.setColor(J0);
            int i3 = xrb.dg;
            int J02 = chatActivityEnterView.J0(i3);
            this.b.setColor(J02);
            textPaint.getAlpha();
            this.s = r4.getAlpha();
            hf0 h0 = xrb.h0(hl.M(60.0f), 0, fn2.o(chatActivityEnterView.J0(i3), 26));
            this.J = h0;
            h0.setCallback(this);
        }

        @Override // android.view.View
        public final void drawableStateChanged() {
            super.drawableStateChanged();
            this.J.setState(getDrawableState());
        }

        public float getSlideToCancelWidth() {
            return this.f;
        }

        @Override // android.view.View
        public final void jumpDrawablesToCurrentState() {
            super.jumpDrawablesToCurrentState();
            hf0 hf0Var = this.J;
            if (hf0Var != null) {
                hf0Var.jumpToCurrentState();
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
            Canvas canvas2;
            int i;
            float f6;
            float M;
            int i2;
            float f7;
            int i3;
            l lVar;
            if (this.E == null || (staticLayout = this.F) == null) {
                return;
            }
            ChatActivityEnterView chatActivityEnterView = ChatActivityEnterView.this;
            if (chatActivityEnterView.C2 != null) {
                int M2 = hl.M(16.0f) + staticLayout.getWidth();
                int J0 = (hl.B(chatActivityEnterView.J0(xrb.d6)) >= 0.5f || (lVar = chatActivityEnterView.D2) == null) ? chatActivityEnterView.J0(xrb.eg) : lVar.s.getColor();
                TextPaint textPaint = this.a;
                textPaint.setColor(J0);
                textPaint.setAlpha((int) ((1.0f - this.n) * Color.alpha(J0) * this.r));
                this.b.setAlpha((int) (this.s * this.n));
                int color = textPaint.getColor();
                Paint paint = this.c;
                paint.setColor(color);
                boolean z = this.L;
                if (z) {
                    this.w = hl.M(16.0f);
                } else {
                    System.currentTimeMillis();
                    System.currentTimeMillis();
                    if (this.n == 0.0f && this.r > 0.8f) {
                        float currentTimeMillis = (System.currentTimeMillis() % 2000) / 2000.0f;
                        this.w = (-hl.M(6.0f)) * (currentTimeMillis < 0.5f ? (currentTimeMillis * 4.0f) - 1.0f : 3.0f - (currentTimeMillis * 4.0f));
                    }
                }
                int i4 = this.x;
                boolean z2 = i4 >= 0;
                int M3 = hl.M(5.0f) + ((int) ((getMeasuredWidth() - this.f) / 2.0f));
                int measuredWidth = (int) ((getMeasuredWidth() - this.h) / 2.0f);
                if (z2) {
                    float primaryHorizontal = this.E.getPrimaryHorizontal(i4);
                    f = (M3 + primaryHorizontal) - measuredWidth;
                    f2 = primaryHorizontal;
                } else {
                    f = 0.0f;
                    f2 = 0.0f;
                }
                float f8 = M3;
                float f9 = this.w;
                float f10 = this.n;
                float M4 = (((((1.0f - f10) * f9) * this.r) + f8) - (f * f10)) + hl.M(16.0f);
                float M5 = z2 ? 0.0f : this.n * hl.M(12.0f);
                if (this.n != 1.0f) {
                    int translationX = (int) ((chatActivityEnterView.C2.getTranslationX() * 0.3f) + ((1.0f - this.r) * ((-getMeasuredWidth()) / 4)));
                    Paint paint2 = chatActivityEnterView.r7 ? chatActivityEnterView.p7 : null;
                    if (paint2 != null) {
                        f4 = 16.0f;
                        i = measuredWidth;
                        f5 = 1.0f;
                        f6 = M4;
                        i2 = translationX;
                        f7 = 4.0f;
                        f3 = M5;
                        canvas2 = canvas;
                        i3 = canvas2.saveLayer(0.0f, 0.0f, getMeasuredWidth(), getMeasuredHeight(), paint2);
                    } else {
                        i2 = translationX;
                        f4 = 16.0f;
                        f5 = 1.0f;
                        f7 = 4.0f;
                        f3 = M5;
                        i = measuredWidth;
                        f6 = M4;
                        canvas2 = canvas;
                        i3 = -1;
                    }
                    canvas2.save();
                    hz1 hz1Var = chatActivityEnterView.Z0;
                    canvas2.clipRect((hz1Var == null ? 0.0f : hz1Var.getLeftProperty()) + hl.M(f7), 0.0f, getMeasuredWidth(), getMeasuredHeight());
                    canvas2.save();
                    int i5 = (int) f6;
                    canvas2.translate((i5 - hl.M(z ? 7.0f : 10.0f)) + i2, f3);
                    canvas2.drawPath(this.y, paint);
                    canvas2.restore();
                    canvas2.save();
                    canvas2.translate(i5 + i2, ((getMeasuredHeight() - this.E.getHeight()) / 2.0f) + f3);
                    this.E.draw(canvas2);
                    canvas2.restore();
                    canvas2.restore();
                    if (i3 >= 0) {
                        canvas2.restoreToCount(i3);
                    }
                } else {
                    f3 = M5;
                    f4 = 16.0f;
                    f5 = 1.0f;
                    canvas2 = canvas;
                    i = measuredWidth;
                    f6 = M4;
                }
                float measuredHeight = (getMeasuredHeight() - this.F.getHeight()) / 2.0f;
                if (z2) {
                    M = (f6 + f2) - (hl.M(f4) * this.n);
                } else {
                    measuredHeight -= hl.M(12.0f) - f3;
                    M = i;
                }
                Rect rect = this.I;
                rect.set((int) M, (int) measuredHeight, (int) (this.F.getWidth() + M), (int) (this.F.getHeight() + measuredHeight));
                rect.inset(-hl.M(f4), -hl.M(f4));
                if (this.n > 0.0f) {
                    this.J.setBounds((getMeasuredWidth() / 2) - M2, (getMeasuredHeight() / 2) - M2, (getMeasuredWidth() / 2) + M2, (getMeasuredHeight() / 2) + M2);
                    this.J.draw(canvas2);
                    canvas2.save();
                    canvas2.translate(M, measuredHeight);
                    this.F.draw(canvas2);
                    canvas2.restore();
                } else {
                    setPressed(false);
                }
                if (this.n == f5 || this.H) {
                    return;
                }
                invalidate();
            }
        }

        @Override // android.view.View
        public final void onMeasure(int i, int i2) {
            super.onMeasure(i, i2);
            int measuredHeight = getMeasuredHeight() + (getMeasuredWidth() << 16);
            if (this.K != measuredHeight) {
                this.K = measuredHeight;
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
                if (this.L) {
                    float f = measuredHeight2;
                    path.setLastPoint(hl.O(2.5f), f - hl.O(3.12f));
                    this.y.lineTo(0.0f, f);
                    this.y.lineTo(hl.O(2.5f), hl.O(3.12f) + f);
                } else {
                    float f2 = measuredHeight2;
                    path.setLastPoint(hl.O(4.0f), f2 - hl.O(5.0f));
                    this.y.lineTo(0.0f, f2);
                    this.y.lineTo(hl.O(4.0f), hl.O(5.0f) + f2);
                }
                int i3 = (int) this.f;
                Layout.Alignment alignment = Layout.Alignment.ALIGN_NORMAL;
                this.E = new StaticLayout(this.d, textPaint, i3, alignment, 1.0f, 0.0f, false);
                this.F = new StaticLayout(this.e, textPaint2, (int) this.h, alignment, 1.0f, 0.0f, false);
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
            Rect rect = this.I;
            if (action == 0) {
                boolean contains = rect.contains(x, y);
                this.G = contains;
                if (contains) {
                    this.J.setHotspot(x, y);
                    setPressed(true);
                }
                return this.G;
            }
            boolean z = this.G;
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
                if (chatActivityEnterView.T2 && chatActivityEnterView.d1) {
                    chatActivityEnterView.O3.H1(5, 0, chatActivityEnterView.P ? Integer.MAX_VALUE : 0, chatActivityEnterView.o7, 0L, true);
                    ex1 ex1Var = chatActivityEnterView.K0;
                    chatActivityEnterView.o7 = 0L;
                    ex1Var.setEffect(0L);
                } else {
                    chatActivityEnterView.O3.z0(0);
                    MediaController.z().F0(0, 0, false, chatActivityEnterView.P);
                }
                chatActivityEnterView.Q3 = null;
                chatActivityEnterView.S3 = null;
                chatActivityEnterView.T3 = null;
                chatActivityEnterView.X1 = 0L;
                chatActivityEnterView.u3 = false;
                qu6 d0 = qu6.d0(chatActivityEnterView.R);
                long j2 = chatActivityEnterView.F3;
                cv1 cv1Var = chatActivityEnterView.E3;
                if (cv1Var != null && cv1Var.x4) {
                    j = cv1Var.c();
                }
                d0.E1(j2, j, null);
                chatActivityEnterView.D2(2, true);
                chatActivityEnterView.P(true);
            }
            return true;
        }

        public void setCancelToProgress(float f) {
            this.n = f;
        }

        @Override // android.view.View
        public final boolean verifyDrawable(Drawable drawable) {
            return this.J == drawable || super.verifyDrawable(drawable);
        }
    }

    public ChatActivityEnterView(Activity activity, rqa rqaVar, cv1 cv1Var, boolean z, trb trbVar) {
        super(activity);
        byte b;
        String str;
        int i;
        az1 az1Var;
        this.h = 1.0f;
        this.n = 1.0f;
        this.r = 1.0f;
        this.s = 1.0f;
        this.F = 1.0f;
        this.G = 1.0f;
        this.J = 0.0f;
        byte b2 = 1;
        this.K = true;
        int i2 = wec.t0;
        this.R = i2;
        this.S = k5.a(i2);
        this.U = 1;
        this.d0 = -1;
        this.U7 = 1;
        this.y0 = true;
        this.z0 = true;
        this.A0 = true;
        this.C0 = new HashMap();
        this.D0 = false;
        this.E0 = false;
        this.q1 = new pv1(this, (byte) 28);
        this.z1 = 1.0f;
        this.C1 = new SparseArray();
        this.N1 = new Paint(1);
        this.Q1 = new int[2];
        this.R1 = new int[2];
        this.W1 = new kc(this, (byte) 19);
        this.k2 = 1.0f;
        this.U2 = -1;
        this.Y2 = true;
        this.s3 = -1.0f;
        this.t3 = hl.M(80.0f);
        this.C3 = new int[2];
        this.N3 = true;
        this.d4 = -1;
        this.f4 = true;
        this.g4 = new gx1(this, (byte) 0);
        this.h4 = new gf0(this);
        this.i4 = new sx1(Integer.class, "translationY", (byte) 0);
        this.j4 = new b(Float.class, "scale");
        this.k4 = new e(Float.class, "controlsScale");
        this.l4 = new Paint(1);
        this.y4 = new g(this);
        this.z4 = new pn((int[]) null);
        this.A4 = new Paint(1);
        this.G4 = new RectF();
        this.H4 = new Rect();
        this.I4 = new Rect();
        this.M4 = new gx1(this, (byte) 3);
        this.N4 = new tw1(this, (byte) 4);
        this.O4 = new tw1(this, (byte) 0);
        this.P4 = new tw1(this, (byte) 1);
        this.Q4 = new tw1(this, (byte) 2);
        this.R4 = new tw1(this, (byte) 3);
        this.f5 = 1.0f;
        this.g5 = true;
        this.o5 = new TextPaint(1);
        this.p5 = new Paint(1);
        this.q5 = new Paint(1);
        this.r5 = new Path();
        this.s5 = new Path();
        this.t5 = new RectF();
        this.u5 = new int[2];
        this.v5 = new int[2];
        this.y5 = new sh5((byte) 15);
        this.Y5 = new Paint(2);
        this.a6 = new pv1(this, (byte) 5);
        this.d6 = 1.0f;
        this.e6 = 1.0f;
        this.f6 = 1.0f;
        this.h6 = true;
        this.i6 = true;
        this.l6 = new Paint();
        this.m6 = 1.0f;
        this.n6 = new Rect();
        this.p6 = new pv1(this, (byte) 7);
        this.s6 = true;
        this.A6 = -1;
        this.I6 = new int[2];
        this.J6 = new int[2];
        this.K6 = new RectF();
        this.M6 = new RectF();
        this.O6 = new RectF();
        this.Z6 = new pv1(this, (byte) 11);
        this.a7 = new gx1(this, (byte) 2);
        this.e7 = new float[2];
        this.f7 = new float[2];
        this.g7 = new int[2];
        this.j7 = new gn2[1];
        this.V7 = 1;
        this.y7 = -1;
        Paint paint = new Paint(1);
        this.D7 = paint;
        LinearGradient linearGradient = new LinearGradient(0.0f, 0.0f, 0.0f, 16.0f, new int[]{-1, 16777215}, new float[]{0.0f, 1.0f}, Shader.TileMode.CLAMP);
        this.E7 = linearGradient;
        this.F7 = new Matrix();
        v43 v43Var = v43.h;
        this.G7 = new mm(this, 0L, 280L, v43Var);
        this.H7 = new mm(this, 0L, 280L, v43Var);
        paint.setXfermode(new PorterDuffXfermode(PorterDuff.Mode.DST_OUT));
        paint.setShader(linearGradient);
        v43 v43Var2 = jb2.V;
        this.K7 = new e94(0, this, v43Var2, 250L);
        this.L7 = new fm0(1, this, v43Var2, 250L, false);
        this.M7 = new fm0(2, this, v43Var, 320L, false);
        this.N7 = new fm0(3, this, v43Var, 320L, false);
        this.R7 = new int[2];
        this.S7 = new int[2];
        this.K4 = trbVar;
        this.L4 = z;
        this.X2 = z && !hl.E && (cv1Var == null || !cv1Var.isInBubbleMode());
        Paint paint2 = new Paint(1);
        this.F2 = paint2;
        paint2.setColor(J0(xrb.Sf));
        setFocusable(true);
        setFocusableInTouchMode(true);
        setWillNotDraw(false);
        setClipChildren(false);
        lq7.f(this.R).b(this, lq7.l2);
        lq7.f(this.R).b(this, lq7.o2);
        lq7.f(this.R).b(this, lq7.p2);
        lq7.f(this.R).b(this, lq7.m2);
        lq7.f(this.R).b(this, lq7.X5);
        lq7.f(this.R).b(this, lq7.n2);
        lq7.f(this.R).b(this, lq7.k2);
        lq7.f(this.R).b(this, lq7.s);
        lq7.f(this.R).b(this, lq7.r2);
        lq7.f(this.R).b(this, lq7.t2);
        lq7.f(this.R).b(this, lq7.e2);
        lq7.f(this.R).b(this, lq7.z0);
        lq7.f(this.R).b(this, lq7.K);
        lq7.f(this.R).b(this, lq7.n1);
        lq7.f(this.R).b(this, lq7.s2);
        lq7.f(this.R).b(this, lq7.S2);
        lq7.f(this.R).b(this, lq7.Z2);
        lq7.f(this.R).b(this, lq7.i5);
        lq7.f(this.R).b(this, lq7.R3);
        lq7.e().b(this, lq7.l4);
        this.D3 = activity;
        this.E3 = cv1Var;
        if (cv1Var != null) {
            this.v3 = cv1Var.getClassGuid();
        }
        this.b2 = rqaVar;
        this.c2 = rqaVar;
        rqaVar.setDelegate(this);
        this.q3 = ef7.e1().getBoolean("send_by_enter", false);
        uw1 uw1Var = new uw1(this, activity, (byte) 0);
        this.o2 = uw1Var;
        uw1Var.setClipChildren(false);
        uw1Var.setClipToPadding(false);
        uw1Var.setPadding(0, hl.M(1.0f), 0, 0);
        addView(uw1Var, rwe.d(-1, -2.0f, 83, 0.0f, 1.0f, 0.0f, 0.0f));
        uw1 uw1Var2 = new uw1(this, activity, b2);
        this.n2 = uw1Var2;
        uw1Var2.setClipChildren(false);
        uw1Var.addView(uw1Var2, rwe.d(-1, -2.0f, 80, 0.0f, 0.0f, 44.0f, 0.0f));
        ww1 ww1Var = new ww1(this, activity);
        this.R0 = ww1Var;
        ww1Var.setContentDescription(xd6.M0(2131754880, null));
        ww1Var.setFocusable(true);
        int M = hl.M(7.5f);
        ww1Var.setPadding(M, M, M, M);
        int i3 = xrb.Nl;
        PorterDuff.Mode mode = PorterDuff.Mode.SRC_IN;
        vsb.s(ww1Var, i3, trbVar, mode);
        int i4 = xrb.i6;
        int J0 = J0(i4);
        float M2 = hl.M(19.0f);
        int M3 = hl.M(1.0f);
        int M4 = hl.M(3.0f);
        ww1Var.setBackground(xrb.W(M2, J0, M3, M4, M3, M4));
        byte b3 = 3;
        ww1Var.setOnClickListener(new sv1(this, b3));
        uw1Var2.addView(ww1Var, rwe.d(44, 44.0f, 83, 2.0f, 0.0f, 0.0f, 0.0f));
        O1(false, false);
        ImageView imageView = new ImageView(activity);
        this.S0 = imageView;
        ImageView.ScaleType scaleType = ImageView.ScaleType.CENTER;
        imageView.setScaleType(scaleType);
        imageView.setImageResource(R.drawable.menu_delete_old);
        vsb.s(imageView, i3, trbVar, mode);
        int J02 = J0(i4);
        float M5 = hl.M(19.0f);
        int M6 = hl.M(1.0f);
        int M7 = hl.M(3.0f);
        imageView.setBackground(xrb.W(M5, J02, M6, M7, M6, M7));
        imageView.setVisibility(8);
        imageView.setContentDescription(xd6.M0(2131754023, null));
        imageView.setOnClickListener(new ub1((Object) this, (Object) trbVar, (byte) 10));
        uw1Var2.addView(imageView, rwe.d(44, 44.0f, 83, 2.0f, 0.0f, 0.0f, 0.0f));
        if (z) {
            int i5 = cv1Var != null ? cv1Var.g4 : -1;
            lsb lsbVar = new lsb(b3, activity, this);
            this.e2 = lsbVar;
            lsbVar.setOrientation(0);
            lsbVar.setEnabled(false);
            lsbVar.setClipChildren(false);
            uw1Var2.addView(lsbVar, rwe.d(-2, 44.0f, 85, 0.0f, 0.0f, 44.0f, 0.0f));
            if (i5 != 9) {
                ImageView imageView2 = new ImageView(activity);
                this.x2 = imageView2;
                n43 n43Var = new n43(activity, R.drawable.input_notify_on, i3);
                this.f0 = n43Var;
                imageView2.setImageDrawable(n43Var);
                this.f0.a(this.V2, false);
                if (this.V2) {
                    str = "AccDescrChanSilentOn";
                    i = 2131754902;
                } else {
                    str = "AccDescrChanSilentOff";
                    i = 2131754903;
                }
                imageView2.setContentDescription(xd6.M0(i, str));
                vsb.s(imageView2, i3, trbVar, PorterDuff.Mode.MULTIPLY);
                imageView2.setScaleType(scaleType);
                hf0 f0 = xrb.f0(J0(i4), 1, -1);
                rsb M8 = vsb.M(i4);
                imageView2.setBackground(f0);
                vsb.j(imageView2, f0, null, M8, trbVar);
                imageView2.setVisibility((!this.W2 || ((az1Var = this.O3) != null && az1Var.e0())) ? 8 : 0);
                lsbVar.addView(imageView2, rwe.o(44, 44));
                imageView2.setOnClickListener(new xw1(this, cv1Var, activity));
            }
            yw1 yw1Var = new yw1(this, activity, (byte) 0);
            this.g2 = yw1Var;
            yw1Var.setScaleType(scaleType);
            vsb.s(yw1Var, i3, trbVar, PorterDuff.Mode.MULTIPLY);
            yw1Var.setImageResource(R.drawable.msg_input_attach2);
            hf0 f02 = xrb.f0(J0(i4), 1, -1);
            rsb M9 = vsb.M(i4);
            yw1Var.setBackground(f02);
            vsb.j(yw1Var, f02, null, M9, trbVar);
            uw1Var2.addView(yw1Var, rwe.e(44, 44, 85));
            b = 4;
            yw1Var.setOnClickListener(new sv1(this, b));
            yw1Var.setContentDescription(xd6.M0(2131754917, null));
            z2(1);
        } else {
            b = 4;
        }
        ImageView imageView3 = new ImageView(activity);
        this.i2 = imageView3;
        hc hcVar = new hc(activity);
        this.h2 = hcVar;
        imageView3.setImageDrawable(hcVar);
        imageView3.setScaleType(scaleType);
        PorterDuff.Mode mode2 = PorterDuff.Mode.MULTIPLY;
        vsb.s(imageView3, i3, trbVar, mode2);
        hf0 f03 = xrb.f0(J0(i4), 1, hl.M(16.0f));
        rsb M10 = vsb.M(i4);
        imageView3.setBackground(f03);
        vsb.j(imageView3, f03, null, M10, trbVar);
        uw1Var.addView(imageView3, rwe.d(44, 44.0f, 51, 0.0f, 1.0f, 0.0f, 0.0f));
        imageView3.setContentDescription(xd6.M0(2131755003, null));
        c3f.a(imageView3);
        imageView3.setOnClickListener(new sv1(this, (byte) 5));
        imageView3.setVisibility(8);
        imageView3.setAlpha(0.0f);
        imageView3.setScaleX(0.6f);
        imageView3.setScaleY(0.6f);
        ImageView imageView4 = new ImageView(activity);
        this.j2 = imageView4;
        imageView4.setImageResource(R.drawable.iv_fullscreen);
        imageView4.setScaleType(scaleType);
        vsb.s(imageView4, i3, trbVar, mode2);
        hf0 f04 = xrb.f0(J0(i4), 1, hl.M(16.0f));
        rsb M11 = vsb.M(i4);
        imageView4.setBackground(f04);
        vsb.j(imageView4, f04, null, M11, trbVar);
        uw1Var.addView(imageView4, rwe.d(44, 44.0f, 53, 0.0f, 1.0f, 0.0f, 0.0f));
        imageView4.setContentDescription(xd6.M0(2131754018, null));
        c3f.a(imageView4);
        imageView4.setOnClickListener(new sv1(this, (byte) 6));
        imageView4.setVisibility(8);
        imageView4.setAlpha(0.0f);
        imageView4.setScaleX(0.6f);
        imageView4.setScaleY(0.6f);
        if (this.Q3 != null) {
            d0();
        }
        ImageView imageView5 = new ImageView(activity);
        this.q2 = imageView5;
        imageView5.setImageResource(R.drawable.send_outline);
        imageView5.setScaleType(scaleType);
        imageView5.setVisibility(8);
        vsb.s(imageView5, xrb.Yl, trbVar, mode);
        uw1Var.addView(imageView5, rwe.e(44, 44, 85));
        uw1 uw1Var3 = new uw1(this, activity, (byte) 2);
        this.p2 = uw1Var3;
        uw1Var3.setClipChildren(false);
        uw1Var3.setClipToPadding(false);
        uw1Var.addView(uw1Var3, rwe.e(100, 44, 85));
        a aVar = new a(this, activity, trbVar);
        this.a1 = aVar;
        aVar.setSoundEffectsEnabled(false);
        uw1Var3.addView(aVar, rwe.e(44, 44, 85));
        aVar.setFocusable(true);
        aVar.setImportantForAccessibility(1);
        Drawable mutate = getResources().getDrawable(R.drawable.input_mic).mutate();
        this.B4 = mutate;
        vsb.x(this, mutate, i3, trbVar, mode2);
        Drawable mutate2 = getResources().getDrawable(R.drawable.input_video).mutate();
        this.C4 = mutate2;
        vsb.x(this, mutate2, i3, trbVar, mode2);
        cx1 cx1Var = new cx1(this, activity);
        this.c1 = cx1Var;
        cx1Var.setImportantForAccessibility(2);
        int M12 = hl.M(10.0f);
        cx1Var.setPadding(M12, M12, M12, M12);
        aVar.addView(cx1Var, rwe.c(44.0f, 44));
        ImageView imageView6 = new ImageView(activity);
        this.Q0 = imageView6;
        imageView6.setVisibility(b);
        imageView6.setScaleType(ImageView.ScaleType.CENTER_INSIDE);
        dx1 dx1Var = new dx1();
        this.E2 = dx1Var;
        imageView6.setImageDrawable(dx1Var);
        imageView6.setContentDescription(xd6.M0(2131752562, "Cancel"));
        imageView6.setSoundEffectsEnabled(false);
        imageView6.setScaleX(0.1f);
        imageView6.setScaleY(0.1f);
        imageView6.setAlpha(0.0f);
        hf0 f05 = xrb.f0(J0(i4), 1, -1);
        rsb M13 = vsb.M(i4);
        imageView6.setBackground(f05);
        vsb.j(imageView6, f05, null, M13, trbVar);
        uw1Var3.addView(imageView6, rwe.e(44, 44, 85));
        imageView6.setOnClickListener(new sv1(this, (byte) 11));
        ex1 ex1Var = new ex1(this, activity, c() ? R.drawable.input_schedule : R.drawable.send_plane_24, trbVar);
        this.K0 = ex1Var;
        ex1Var.setVisibility(b);
        ex1Var.setContentDescription(xd6.M0(2131745360, null));
        byte b4 = 0;
        ex1Var.setSoundEffectsEnabled(false);
        ex1Var.setScaleX(0.1f);
        ex1Var.setScaleY(0.1f);
        ex1Var.setAlpha(0.0f);
        uw1Var3.addView(ex1Var, rwe.e(100, 44, 85));
        ex1Var.setOnClickListener(new sv1(this, (byte) 12));
        ex1Var.setOnLongClickListener(new lw1(this, b4));
        if (hl.B1()) {
            uw1Var3.setOnLongClickListener(new lw1(this, b4));
        }
        f8a f8aVar = new f8a(activity, trbVar);
        this.J0 = f8aVar;
        f8aVar.setVisibility(b);
        f8aVar.setOnClickListener(new sv1(this, (byte) 17));
        uw1Var3.addView(f8aVar, rwe.e(44, 44, 85));
        fz1 fz1Var = new fz1(activity);
        xpa xpaVar = (xpa) fz1Var.c;
        this.G0 = fz1Var;
        xpaVar.setTextSize(16);
        fz1Var.invalidate();
        fz1Var.setVisibility(b);
        fz1Var.setSoundEffectsEnabled(false);
        fz1Var.setScaleX(0.1f);
        fz1Var.setScaleY(0.1f);
        fz1Var.setAlpha(0.0f);
        fz1Var.setPadding(hl.M(14.0f), 0, hl.M(14.0f), 0);
        xpaVar.setGravity(21);
        fz1Var.invalidate();
        xpaVar.setTextColor(J0(i3));
        fz1Var.invalidate();
        uw1Var3.addView(fz1Var, rwe.e(74, 44, 85));
        fz1Var.setOnClickListener(new sv1(this, (byte) 20));
        fz1Var.setOnLongClickListener(new lw1(this, b2));
        SharedPreferences d1 = ef7.d1();
        this.m3 = d1.getInt("kbd_height", hl.M(200.0f));
        this.n3 = d1.getInt("kbd_height_land3", hl.M(200.0f));
        X1(false, false);
        P(false);
        J();
        c0();
    }

    /* JADX WARN: Code restructure failed: missing block: B:82:0x0126, code lost:
    
        if (r4 != null) goto L72;
     */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r12v5 */
    /* JADX WARN: Type inference failed for: r12v6, types: [int] */
    /* JADX WARN: Type inference failed for: r12v8 */
    /* JADX WARN: Type inference failed for: r15v3 */
    /* JADX WARN: Type inference failed for: r15v4, types: [int] */
    /* JADX WARN: Type inference failed for: r15v6 */
    /* JADX WARN: Type inference failed for: r6v20, types: [java.util.ArrayList] */
    /* JADX WARN: Type inference failed for: r6v21 */
    /* JADX WARN: Type inference failed for: r6v22 */
    /* JADX WARN: Type inference failed for: r6v23 */
    /* JADX WARN: Type inference failed for: r6v24 */
    /* JADX WARN: Type inference failed for: r6v26 */
    /* JADX WARN: Type inference failed for: r6v27 */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static boolean N(int i, long j, org.telegram.ui.ActionBar.e eVar, CharSequence charSequence) {
        hm[] hmVarArr;
        int i2;
        int i3;
        TLRPC.ChatFull N0;
        TLRPC.TL_messages_stickerSet a0;
        ArrayList arrayList;
        int i4;
        ArrayList<TLRPC.Document> arrayList2;
        ArrayList<TLRPC.Document> arrayList3;
        Object obj;
        ArrayList<TLRPC.Document> arrayList4;
        boolean z = false;
        if (charSequence != null && eVar != null && !wec.h(i).p() && wec.h(i).e() != j && (charSequence instanceof Spanned) && (hmVarArr = (hm[]) ((Spanned) charSequence).getSpans(0, charSequence.length(), hm.class)) != null) {
            int i5 = 0;
            while (i5 < hmVarArr.length) {
                hm hmVar = hmVarArr[i5];
                if (hmVar != null) {
                    TLRPC.Document document = hmVar.document;
                    if (document == null) {
                        i3 = i;
                        document = wl.e(i3, hmVar.getDocumentId());
                    } else {
                        i3 = i;
                    }
                    long documentId = hmVarArr[i5].getDocumentId();
                    if (document == null) {
                        ArrayList t0 = qu6.d0(i3).t0(5);
                        int size = t0.size();
                        ?? r12 = z;
                        ?? r6 = t0;
                        while (r12 < size) {
                            Object obj2 = r6.get(r12);
                            int i6 = r12 + 1;
                            TLRPC.TL_messages_stickerSet tL_messages_stickerSet = (TLRPC.TL_messages_stickerSet) obj2;
                            if (tL_messages_stickerSet != null && (arrayList4 = tL_messages_stickerSet.documents) != null && !arrayList4.isEmpty()) {
                                ArrayList<TLRPC.Document> arrayList5 = tL_messages_stickerSet.documents;
                                int size2 = arrayList5.size();
                                ?? r15 = z;
                                r6 = r6;
                                while (r15 < size2) {
                                    TLRPC.Document document2 = arrayList5.get(r15);
                                    int i7 = r15 + 1;
                                    TLRPC.Document document3 = document2;
                                    i2 = i5;
                                    obj = r6;
                                    if (document3.id == documentId) {
                                        document = document3;
                                        break;
                                    }
                                    r6 = obj;
                                    i5 = i2;
                                    r15 = i7;
                                }
                            }
                            i2 = i5;
                            obj = r6;
                            if (document != null) {
                                break;
                            }
                            r6 = obj;
                            i5 = i2;
                            z = false;
                            r12 = i6;
                        }
                    }
                    i2 = i5;
                    if (document == null) {
                        ArrayList arrayList6 = qu6.d0(i3).t0[1];
                        int size3 = arrayList6.size();
                        int i8 = 0;
                        while (i8 < size3) {
                            Object obj3 = arrayList6.get(i8);
                            i8++;
                            TLRPC.StickerSetCovered stickerSetCovered = (TLRPC.StickerSetCovered) obj3;
                            if (stickerSetCovered != null && (arrayList3 = stickerSetCovered.covers) != null && !arrayList3.isEmpty()) {
                                ArrayList<TLRPC.Document> arrayList7 = stickerSetCovered.covers;
                                int size4 = arrayList7.size();
                                int i9 = 0;
                                while (i9 < size4) {
                                    TLRPC.Document document4 = arrayList7.get(i9);
                                    i9++;
                                    TLRPC.Document document5 = document4;
                                    arrayList = arrayList6;
                                    i4 = size3;
                                    if (document5.id == documentId) {
                                        document = document5;
                                        break;
                                    }
                                    arrayList6 = arrayList;
                                    size3 = i4;
                                }
                            }
                            arrayList = arrayList6;
                            i4 = size3;
                            if (document == null) {
                                if (stickerSetCovered instanceof TLRPC.TL_stickerSetFullCovered) {
                                    arrayList2 = ((TLRPC.TL_stickerSetFullCovered) stickerSetCovered).documents;
                                } else {
                                    if ((stickerSetCovered instanceof TLRPC.TL_stickerSetNoCovered) && stickerSetCovered.set != null) {
                                        TLRPC.TL_inputStickerSetID tL_inputStickerSetID = new TLRPC.TL_inputStickerSetID();
                                        tL_inputStickerSetID.id = stickerSetCovered.set.id;
                                        TLRPC.TL_messages_stickerSet n0 = qu6.d0(i3).n0(tL_inputStickerSetID, true);
                                        if (n0 != null) {
                                            arrayList2 = n0.documents;
                                        }
                                    }
                                    arrayList2 = null;
                                }
                                if (arrayList2 != null && !arrayList2.isEmpty()) {
                                    int size5 = arrayList2.size();
                                    int i10 = 0;
                                    while (true) {
                                        if (i10 >= size5) {
                                            break;
                                        }
                                        TLRPC.Document document6 = arrayList2.get(i10);
                                        i10++;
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
                                arrayList6 = arrayList;
                                size3 = i4;
                            } else {
                                break;
                            }
                        }
                    }
                    if (document != null && (N0 = ef7.s1(i3).N0(-j)) != null && N0.emojiset != null && (a0 = qu6.d0(i3).a0(N0.emojiset)) != null) {
                        ArrayList<TLRPC.Document> arrayList8 = a0.documents;
                        int size6 = arrayList8.size();
                        int i11 = 0;
                        while (i11 < size6) {
                            TLRPC.Document document8 = arrayList8.get(i11);
                            i11++;
                            if (document8.id == documentId) {
                                return false;
                            }
                        }
                    }
                    if (document == null || !a77.m3(document)) {
                        e31.b0(eVar).r(document, hl.T2(xd6.M0(2131743511, "UnlockPremiumEmojiHint")), xd6.M0(2131746754, "PremiumMore"), new bw1(eVar, (byte) 0)).j();
                        return true;
                    }
                } else {
                    i2 = i5;
                }
                i5 = i2 + 1;
                z = false;
            }
        }
        return z;
    }

    public static int R2(int[] iArr, int i) {
        for (int i2 = 0; i2 < 7; i2++) {
            if (i <= iArr[i2]) {
                return i2;
            }
        }
        return 7;
    }

    public static float S2(int i) {
        int i2 = i * 668265261;
        int i3 = (i2 ^ (i2 >>> 15)) * (-2048144789);
        return ((i3 ^ (i3 >>> 13)) >>> 8) / 1.6777216E7f;
    }

    public static void T1(View view, boolean z, Paint paint) {
        if (view != null) {
            if (z) {
                view.setLayerType(2, paint);
            } else if (view.getLayerType() != 0) {
                view.setLayerType(0, null);
            }
        }
    }

    public static int T2(int i) {
        return (Color.blue(i) + ((Color.green(i) * 6) + (Color.red(i) * 3))) / 10;
    }

    public static float V2(float f, float f2, float f3) {
        float i = Utilities.i((f3 - f) / (f2 - f), 1.0f, 0.0f);
        return irb.B(i, 2.0f, 3.0f, i * i);
    }

    public static float W2(float f, float f2, float f3, float f4, float f5, float f6) {
        return irb.A(f6, 0.2f, 0.9f, Utilities.i((((float) Math.hypot(f3 - f, f4 - f2)) / Math.max(1.0f, Math.abs(f5))) * 1.1f, 0.6f, 0.26f));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public a77 getThreadMessage() {
        cv1 cv1Var = this.E3;
        if (cv1Var != null) {
            return cv1Var.m4;
        }
        return null;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public int getThreadMessageId() {
        a77 a77Var;
        cv1 cv1Var = this.E3;
        if (cv1Var == null || (a77Var = cv1Var.m4) == null) {
            return 0;
        }
        return a77Var.e1();
    }

    private String getTopicKeyString() {
        cv1 cv1Var = this.E3;
        if (cv1Var == null || !cv1Var.x4) {
            return String.valueOf(this.F3);
        }
        return this.F3 + "_" + cv1Var.c();
    }

    public static CharSequence q(Paint.FontMetricsInt fontMetricsInt, CharSequence charSequence, ArrayList arrayList) {
        boolean z;
        boolean z2;
        Collections.sort(arrayList, qu6.g2);
        SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder(qp4.a(charSequence, false));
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
                            hcc hccVar = new hcc("" + ((TLRPC.TL_inputMessageEntityMentionName) messageEntity).user_id.user_id, 3, null);
                            int i2 = messageEntity.offset;
                            spannableStringBuilder.setSpan(hccVar, i2, messageEntity.length + i2, 33);
                        } else if (messageEntity instanceof TLRPC.TL_messageEntityMentionName) {
                            if (messageEntity.offset + messageEntity.length < spannableStringBuilder.length() && spannableStringBuilder.charAt(messageEntity.offset + messageEntity.length) == ' ') {
                                messageEntity.length++;
                            }
                            hcc hccVar2 = new hcc("" + ((TLRPC.TL_messageEntityMentionName) messageEntity).user_id, 3, null);
                            int i3 = messageEntity.offset;
                            spannableStringBuilder.setSpan(hccVar2, i3, messageEntity.length + i3, 33);
                        } else if (messageEntity instanceof TLRPC.TL_messageEntityCode) {
                            pqb pqbVar = new pqb();
                            pqbVar.a |= 4;
                            qqb qqbVar = new qqb(pqbVar, 0);
                            int i4 = messageEntity.offset;
                            qu6.f(qqbVar, i4, messageEntity.length + i4, spannableStringBuilder, true);
                        } else if (!(messageEntity instanceof TLRPC.TL_messageEntityPre)) {
                            if (messageEntity instanceof TLRPC.TL_messageEntityBold) {
                                pqb pqbVar2 = new pqb();
                                pqbVar2.a |= 1;
                                qqb qqbVar2 = new qqb(pqbVar2, 0);
                                int i5 = messageEntity.offset;
                                qu6.f(qqbVar2, i5, messageEntity.length + i5, spannableStringBuilder, true);
                            } else if (messageEntity instanceof TLRPC.TL_messageEntityItalic) {
                                pqb pqbVar3 = new pqb();
                                pqbVar3.a |= 2;
                                qqb qqbVar3 = new qqb(pqbVar3, 0);
                                int i6 = messageEntity.offset;
                                qu6.f(qqbVar3, i6, messageEntity.length + i6, spannableStringBuilder, true);
                            } else if (messageEntity instanceof TLRPC.TL_messageEntityStrike) {
                                pqb pqbVar4 = new pqb();
                                pqbVar4.a |= 8;
                                qqb qqbVar4 = new qqb(pqbVar4, 0);
                                int i7 = messageEntity.offset;
                                qu6.f(qqbVar4, i7, messageEntity.length + i7, spannableStringBuilder, true);
                            } else if (messageEntity instanceof TLRPC.TL_messageEntityUnderline) {
                                pqb pqbVar5 = new pqb();
                                pqbVar5.a |= 16;
                                qqb qqbVar5 = new qqb(pqbVar5, 0);
                                int i8 = messageEntity.offset;
                                qu6.f(qqbVar5, i8, messageEntity.length + i8, spannableStringBuilder, true);
                            } else if (messageEntity instanceof TLRPC.TL_messageEntityTextUrl) {
                                gcc gccVar = new gcc(messageEntity.url, null);
                                int i9 = messageEntity.offset;
                                spannableStringBuilder.setSpan(gccVar, i9, messageEntity.length + i9, 33);
                            } else if (messageEntity instanceof TLRPC.TL_messageEntityFormattedDate) {
                                pqb pqbVar6 = new pqb();
                                pqbVar6.a |= 128;
                                int i10 = messageEntity.offset;
                                pqbVar6.b = i10;
                                pqbVar6.c = i10 + messageEntity.length;
                                pqbVar6.d = messageEntity;
                                int i11 = messageEntity.offset;
                                qp4 qp4Var = new qp4(spannableStringBuilder.subSequence(i11, messageEntity.length + i11).toString(), pqbVar6, (TLRPC.TL_messageEntityFormattedDate) messageEntity);
                                int i12 = messageEntity.offset;
                                spannableStringBuilder.setSpan(qp4Var, i12, messageEntity.length + i12, 33);
                            } else if (messageEntity instanceof TLRPC.TL_messageEntitySpoiler) {
                                pqb pqbVar7 = new pqb();
                                pqbVar7.a |= 256;
                                qqb qqbVar6 = new qqb(pqbVar7, 0);
                                int i13 = messageEntity.offset;
                                qu6.f(qqbVar6, i13, messageEntity.length + i13, spannableStringBuilder, true);
                            } else if (messageEntity instanceof TLRPC.TL_messageEntityCustomEmoji) {
                                TLRPC.TL_messageEntityCustomEmoji tL_messageEntityCustomEmoji = (TLRPC.TL_messageEntityCustomEmoji) messageEntity;
                                hm hmVar = tL_messageEntityCustomEmoji.document != null ? new hm(tL_messageEntityCustomEmoji.document, fontMetricsInt) : new hm(tL_messageEntityCustomEmoji.document_id, fontMetricsInt);
                                int i14 = messageEntity.offset;
                                spannableStringBuilder.setSpan(hmVar, i14, messageEntity.length + i14, 33);
                            }
                        }
                    }
                } catch (Exception e) {
                    ed4.g(e, true);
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
                        f59.e(spannableStringBuilder, i18, i21, z4);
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
                f59.e(spannableStringBuilder, i18, spannableStringBuilder.length(), z4);
            }
        } else {
            z = true;
        }
        CharSequence m = bw3.m(new SpannableStringBuilder(spannableStringBuilder), fontMetricsInt, false, null, 0);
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
                ed4.g(e2, z);
            }
        }
        return m;
    }

    private void setHintGlass(ni5 ni5Var) {
        cv1 cv1Var = this.E3;
        if (cv1Var != null) {
            ni5Var.l(cv1Var.L);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void setSlowModeButtonVisible(boolean z) {
        int i;
        int i2 = z ? 0 : 8;
        fz1 fz1Var = this.G0;
        fz1Var.setVisibility(i2);
        if (z) {
            i = hl.M(fz1Var.b ? 26.0f : 16.0f);
        } else {
            i = 0;
        }
        wx1 wx1Var = this.F0;
        if (wx1Var == null || wx1Var.getPaddingRight() == i) {
            return;
        }
        this.F0.setPadding(0, hl.M(9.0f), i, hl.M(10.0f));
    }

    public final boolean A() {
        vy1 C = C();
        return (TextUtils.equals(C.a, this.R2.a) && qu6.M(this.R2.b, C.b)) ? false : true;
    }

    public final void A0(boolean z) {
        yw1 yw1Var = this.g2;
        if (yw1Var != null) {
            yw1Var.invalidate();
        }
        lsb lsbVar = this.e2;
        if (lsbVar == null || this.N2 || this.u3 || O2() || this.Q3 != null) {
            return;
        }
        wx1 wx1Var = this.F0;
        if (wx1Var == null || wx1Var.length() <= 0) {
            this.B7 = 0L;
            if (z) {
                this.F = 0.0f;
                s2();
            }
            x1();
            this.y = 0.0f;
            this.C7 = hl.M(8.0f);
            s2();
            ValueAnimator ofFloat = ValueAnimator.ofFloat(hl.M(8.0f), 0.0f);
            ofFloat.addUpdateListener(new tv1(this, (byte) 12));
            AnimatorSet animatorSet = new AnimatorSet();
            animatorSet.playTogether(ObjectAnimator.ofFloat(lsbVar, this.O4, 1.0f), ofFloat, y());
            if (yw1Var != null) {
                ViewPropertyAnimator viewPropertyAnimator = this.f2;
                if (viewPropertyAnimator != null) {
                    viewPropertyAnimator.cancel();
                    this.f2 = null;
                }
                if (z || yw1Var.getAlpha() < 0.05f) {
                    this.k2 = 0.0f;
                    yw1Var.setAlpha(0.0f);
                    yw1Var.setScaleX(0.88f);
                    yw1Var.setScaleY(0.88f);
                }
                this.k2 = 1.0f;
                animatorSet.playTogether(ObjectAnimator.ofFloat(yw1Var, (Property<yw1, Float>) View.ALPHA, 1.0f), ObjectAnimator.ofFloat(yw1Var, (Property<yw1, Float>) View.SCALE_X, 1.0f), ObjectAnimator.ofFloat(yw1Var, (Property<yw1, Float>) View.SCALE_Y, 1.0f));
            }
            animatorSet.setDuration(220L);
            animatorSet.setInterpolator(v43.h);
            animatorSet.start();
        }
    }

    public final void A1() {
        if (this.J1 || this.S1 != null) {
            hl.r(this.W1);
            ValueAnimator valueAnimator = this.V1;
            if (valueAnimator != null) {
                valueAnimator.cancel();
                this.V1 = null;
            }
            fsc fscVar = this.S1;
            if (fscVar != null) {
                if (fscVar.c.hasFocus()) {
                    hl.u1(this.S1.c);
                    this.S1.c.clearFocus();
                }
                this.S1.setCollapsing(true);
            }
            this.T1 = false;
            this.Z5 = false;
            V1(false);
            u(0.0f);
            l99 l99Var = this.i1;
            if (l99Var != null) {
                l99Var.setVisibility(8);
            }
            s59 s59Var = this.h1;
            if (s59Var != null) {
                s59Var.setVisibility(0);
            }
            l lVar = this.D2;
            if (lVar != null) {
                this.b6 = 0.0f;
                lVar.setTranslationY(this.c6 + this.Q7);
            }
            ex1 ex1Var = this.K0;
            if (ex1Var != null) {
                hl.r(this.a6);
                ex1Var.setIconDimmed(false);
            }
        }
    }

    /* JADX WARN: Code restructure failed: missing block: B:29:0x00a5, code lost:
    
        if (ef7.s1(r14.R).Y3.getBoolean("show_gift_for_" + r14.E3.a(), true) == false) goto L33;
     */
    /* JADX WARN: Code restructure failed: missing block: B:57:0x00db, code lost:
    
        if (ef7.s1(r14.R).Y3.getBoolean(java.util.Calendar.getInstance().get(1) + "show_gift_for_" + r14.E3.a(), true) == false) goto L37;
     */
    /* JADX WARN: Code restructure failed: missing block: B:62:0x00e5, code lost:
    
        if (r2.display_gifts_button == false) goto L57;
     */
    /* JADX WARN: Code restructure failed: missing block: B:72:0x00f9, code lost:
    
        if (r0.disallow_unique_stargifts != false) goto L57;
     */
    /* JADX WARN: Removed duplicated region for block: B:51:0x0193  */
    /* JADX WARN: Removed duplicated region for block: B:53:? A[RETURN, SYNTHETIC] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void A2(boolean z) {
        boolean z2;
        trb trbVar;
        ni5 ni5Var;
        TLRPC.UserFull userFull = getParentFragment() == null ? null : getParentFragment().t8;
        TLRPC.UserFull Y1 = ef7.s1(this.R).Y1(wec.h(this.R).e());
        TLRPC.User i = getParentFragment() == null ? null : getParentFragment().i();
        byte b = 1;
        if (!ef7.s1(this.R).N3() && getParentFragment() != null && i != null) {
            boolean z3 = g11.a;
            if ((!jfc.D(i) || (Y1 != null && Y1.display_gifts_button)) && !jfc.v(i) && !ef7.K2(i) && userFull != null) {
                if (!i.premium && ef7.s1(this.R).l4.L0.f && ef7.s1(this.R).l4.K0.f) {
                }
                if (pj0.e(userFull.birthday)) {
                }
                if (!userFull.display_gifts_button) {
                    if (Y1 != null) {
                    }
                }
                TLRPC.DisallowedGiftsSettings disallowedGiftsSettings = userFull.disallowed_stargifts;
                if (disallowedGiftsSettings != null) {
                    if (disallowedGiftsSettings.disallow_premium_gifts) {
                        if (disallowedGiftsSettings.disallow_limited_stargifts) {
                            if (disallowedGiftsSettings.disallow_unlimited_stargifts) {
                            }
                        }
                    }
                }
                cv1 cv1Var = this.E3;
                if (cv1Var != null && cv1Var.g4 == 0) {
                    z2 = true;
                    if (!z2 && (ni5Var = this.M) != null) {
                        ni5Var.f(true);
                    }
                    if (z2 && this.z2 == null) {
                        return;
                    }
                    trbVar = this.K4;
                    if (this.z2 == null && this.E3 != null) {
                        yw1 yw1Var = new yw1(this, getContext(), b);
                        this.z2 = yw1Var;
                        yw1Var.setImageResource(R.drawable.msg_input_gift);
                        vsb.s(this.z2, xrb.Nl, trbVar, PorterDuff.Mode.MULTIPLY);
                        this.z2.setVisibility(8);
                        this.z2.setContentDescription(xd6.M0(2131749461, null));
                        this.z2.setScaleType(ImageView.ScaleType.CENTER);
                        yw1 yw1Var2 = this.z2;
                        int i2 = xrb.i6;
                        vsb.R(yw1Var2, xrb.f0(J0(i2), 1, -1), null, vsb.M(i2), trbVar);
                        this.e2.addView(this.z2, 0, rwe.e(44, 44, 21));
                        this.z2.setOnClickListener(new sv1(this, (byte) 21));
                    }
                    hl.T3(this.z2, z2, 1.0f, true, 1.0f, z, new tv1(this, (byte) 7));
                    if (z2) {
                        return;
                    }
                    H();
                    return;
                }
            }
        }
        z2 = false;
        if (!z2) {
            ni5Var.f(true);
        }
        if (z2) {
        }
        trbVar = this.K4;
        if (this.z2 == null) {
            yw1 yw1Var3 = new yw1(this, getContext(), b);
            this.z2 = yw1Var3;
            yw1Var3.setImageResource(R.drawable.msg_input_gift);
            vsb.s(this.z2, xrb.Nl, trbVar, PorterDuff.Mode.MULTIPLY);
            this.z2.setVisibility(8);
            this.z2.setContentDescription(xd6.M0(2131749461, null));
            this.z2.setScaleType(ImageView.ScaleType.CENTER);
            yw1 yw1Var22 = this.z2;
            int i22 = xrb.i6;
            vsb.R(yw1Var22, xrb.f0(J0(i22), 1, -1), null, vsb.M(i22), trbVar);
            this.e2.addView(this.z2, 0, rwe.e(44, 44, 21));
            this.z2.setOnClickListener(new sv1(this, (byte) 21));
        }
        hl.T3(this.z2, z2, 1.0f, true, 1.0f, z, new tv1(this, (byte) 7));
        if (z2) {
        }
    }

    @Override // d94
    public final void B(int i, float f, float f2, e94 e94Var) {
        uw1 uw1Var;
        float f3 = 0.0f;
        if (i == 0) {
            fsc fscVar = this.S1;
            if (fscVar != null) {
                fscVar.setVisibleHeight(f);
            }
            if (this.D2 != null) {
                if (this.J1 && this.Z5 && (uw1Var = this.f1) != null && uw1Var.getVisibility() == 0) {
                    f3 = -Math.max(0.0f, f - hl.M(44.0f));
                }
                this.b6 = f3;
                this.D2.setTranslationY(f3 + this.c6 + this.Q7);
            }
            R();
            S();
        } else if (i == 1) {
            R();
            S();
        } else {
            if (i == 2) {
                f8a f8aVar = this.J0;
                f8aVar.setAlpha(f);
                f8aVar.setScaleX(hl.S1(0.5f, 1.0f, f));
                f8aVar.setScaleY(hl.S1(0.5f, 1.0f, f));
                f8aVar.setVisibility(f <= 0.0f ? 4 : 0);
            } else if (i == 3) {
                float S1 = hl.S1(1.0f, 0.79f, f);
                uw1 uw1Var2 = this.p2;
                uw1Var2.setScaleX(S1);
                uw1Var2.setScaleY(hl.S1(1.0f, 0.79f, f));
                float S12 = hl.S1(0.79f, 1.0f, f);
                ImageView imageView = this.q2;
                imageView.setScaleX(S12);
                imageView.setScaleY(hl.S1(0.79f, 1.0f, f));
                imageView.setVisibility(f <= 0.0f ? 8 : 0);
                imageView.setAlpha(f);
                ex1 ex1Var = this.K0;
                if (ex1Var != null) {
                    ex1Var.setSameWidthFactor(f);
                }
            }
        }
        invalidate();
    }

    public final iy1 B0(a77 a77Var, boolean z) {
        iy1 iy1Var = new iy1(a77Var.K1, a77Var.k, true, true);
        if (z) {
            wx1 wx1Var = this.F0;
            CharSequence[] charSequenceArr = {wx1Var == null ? "" : wx1Var.getTextToUse()};
            ArrayList Y = qu6.d0(this.R).Y(charSequenceArr, true, true);
            SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder(charSequenceArr[0].toString());
            a77.b(spannableStringBuilder, Y, true, true, false, true, 0);
            iy1Var.z = a77.A5(bw3.m(spannableStringBuilder, xrb.o2.getFontMetricsInt(), false, null, 0), Y, xrb.o2.getFontMetricsInt(), false);
        }
        return iy1Var;
    }

    public final void B1() {
        l99 l99Var = this.i1;
        if (l99Var != null) {
            l99Var.setPlaying(false);
        }
        if (this.T3 != null) {
            this.O3.H1(2, 0, this.P ? Integer.MAX_VALUE : 0, this.o7, 0L, true);
            this.o7 = 0L;
            this.K0.setEffect(0L);
        } else {
            a77 a77Var = MediaController.z().v0;
            if (a77Var != null && a77Var == this.S3) {
                MediaController.z().m(true, true, false, false);
            }
        }
        if (this.R3 != null) {
            if (g11.a) {
                jl9.r(this.R3, new StringBuilder("delete file "));
            }
            new File(this.R3).delete();
        }
        MediaController.z().j(true);
        qu6 d0 = qu6.d0(this.R);
        long j = this.F3;
        cv1 cv1Var = this.E3;
        d0.E1(j, (cv1Var == null || !cv1Var.x4) ? 0L : cv1Var.c(), null);
        MediaController.z().F0(0, 0, false, false);
        this.X1 = 0L;
        P0(false);
        P(true);
    }

    public final void B2() {
        wx1 wx1Var = this.F0;
        if (wx1Var != null) {
            wx1Var.setTranslationX(this.I + this.H);
        }
    }

    public final vy1 C() {
        wx1 wx1Var = this.F0;
        CharSequence[] charSequenceArr = {hl.n1(wx1Var == null ? "" : wx1Var.getTextToUse())};
        ArrayList Y = qu6.d0(this.R).Y(charSequenceArr, true, true);
        CharSequence charSequence = charSequenceArr[0];
        int size = Y.size();
        for (int i = 0; i < size; i++) {
            TLRPC.MessageEntity messageEntity = (TLRPC.MessageEntity) Y.get(i);
            if (messageEntity.offset + messageEntity.length > charSequence.length()) {
                messageEntity.length = charSequence.length() - messageEntity.offset;
            }
        }
        vy1 vy1Var = new vy1();
        vy1Var.a = charSequence.toString();
        vy1Var.b = Y;
        return vy1Var;
    }

    public final void C0() {
        if (this.z6 != null || this.F0 == null) {
            return;
        }
        fo3 fo3Var = new fo3(this.F0);
        this.z6 = fo3Var;
        fo3Var.C = true;
        fo3Var.D = true;
        fo3Var.F = 0.0f;
        fo3Var.E = hl.M(5.0f);
        ha2 G0 = G0();
        if (G0 != null) {
            if (this.L6 == null) {
                this.L6 = new tn3();
            }
            if (G0.n == null) {
                G0.n = new i01((Object) this, (Object) G0, (byte) 20);
            }
        }
        int max = Math.max(this.F0.getWidth(), hl.q.x);
        fo3 fo3Var2 = this.z6;
        int M = hl.M(160.0f);
        fo3Var2.getClass();
        hza hzaVar = fo3Var2.c;
        if (max <= 0 || M <= 0) {
            return;
        }
        int M2 = (hl.M(4.0f) + max) * M;
        int[] iArr = fo3Var2.G;
        if (iArr == null || iArr.length < M2) {
            try {
                fo3Var2.G = new int[M2];
            } catch (Throwable unused) {
            }
        }
        try {
            Bitmap createBitmap = Bitmap.createBitmap(hl.M(24.0f), hl.M(12.0f), Bitmap.Config.ARGB_8888);
            Canvas canvas = new Canvas(createBitmap);
            canvas.drawColor(-16777216);
            int i = fo3Var2.w;
            int i2 = fo3Var2.x;
            fo3Var2.w = 0;
            fo3Var2.x = createBitmap.getHeight();
            int f = fo3Var2.f(64, createBitmap, true);
            for (int i3 = 0; i3 < f; i3++) {
                float[] fArr = fo3Var2.i;
                int i4 = i3 * 3;
                hzaVar.h(fArr[i4], fArr[i4 + 1], 1.0f, -1.0f, 0.05f, 0.0f);
            }
            hzaVar.b(canvas, 1.0f);
            hzaVar.a();
            fo3Var2.k = 0;
            fo3Var2.w = i;
            fo3Var2.x = i2;
            createBitmap.recycle();
        } catch (Throwable unused2) {
        }
    }

    public final void C1(TL_iv.RichMessage richMessage) {
        cv1 cv1Var = this.E3;
        if (cv1Var != null) {
            qu6.d0(this.R).U1(cv1Var.a(), cv1Var.M5(cv1Var.F5), "", null, null, null, null, 0L, false, false, richMessage);
        }
        setRichDraftPreview(richMessage);
    }

    public final void C2(TLRPC.Chat chat, TLRPC.UserFull userFull) {
        py1 py1Var;
        this.B0 = false;
        boolean z = true;
        this.b = true;
        this.A0 = true;
        this.y0 = true;
        this.z0 = true;
        if (chat != null) {
            this.b1 = (gd2.v(chat) || (gd2.s(chat) && this.T2)) ? false : true;
            this.b = gd2.t(chat);
            boolean q = gd2.q(chat);
            this.A0 = q;
            boolean z2 = (this.b || q) ? false : true;
            this.B0 = z2;
            this.n = z2 ? 0.5f : 1.0f;
            x2();
            if (!this.B0 && (py1Var = this.V0) != null) {
                py1Var.J(-this.F3, !this.A0, !this.b);
            }
            this.y0 = gd2.s(chat);
            this.z0 = gd2.v(chat);
        } else if (userFull != null) {
            this.b1 = userFull.voice_messages_forbidden;
            this.L = userFull;
        }
        if (chat != null || userFull != null) {
            this.n1 = this.b1;
            this.k1 = chat != null ? !gd2.v(chat) : userFull.voice_messages_forbidden;
            this.o1 = chat != null && gd2.s(chat) && this.T2;
        }
        boolean z3 = this.k1 && this.A0 && !this.T7 && kne.a(getContext());
        this.l1 = z3;
        this.b1 = this.n1 && !z3;
        m0();
        if (this.k1 && !this.m1) {
            this.m1 = true;
            DictationAsr.i(this.q1);
            if (!do3.h()) {
                do3.j();
            }
        }
        float f = this.b1 ? 0.5f : 1.0f;
        a aVar = this.a1;
        aVar.setAlpha(f);
        aVar.invalidate();
        PorterDuffColorFilter porterDuffColorFilter = new PorterDuffColorFilter(this.b1 ? J0(xrb.Nl) : -1, PorterDuff.Mode.SRC_IN);
        cx1 cx1Var = this.c1;
        cx1Var.setColorFilter(porterDuffColorFilter);
        cx1Var.invalidate();
        y2(false);
        boolean z4 = this.d1;
        if (!this.y0 && z4) {
            z4 = false;
        }
        if (this.l1 && this.o1) {
            z4 = ef7.e1().getBoolean("currentModeVideo", false);
        }
        if (this.z0 || z4 || this.l1) {
            z = z4;
        } else if (!this.T2) {
            z = false;
        }
        if (this.l1 && !this.o1) {
            z = false;
        }
        X1(z, false);
        cz1 cz1Var = this.a2;
        if (cz1Var != null) {
            cz1Var.d(k0());
        }
        cx1Var.invalidate();
    }

    public final float D(boolean z) {
        float f;
        float f2;
        fm0 fm0Var = this.L7;
        e94 e94Var = this.K7;
        if (z) {
            f = e94Var.h ? e94Var.g : e94Var.f;
            f2 = fm0Var.f ? 1.0f : 0.0f;
        } else {
            f = e94Var.f;
            f2 = fm0Var.e;
        }
        return ((this.v2 != null ? r2.getMeasuredHeight() : 0) * f2) + f;
    }

    public final on3 D0() {
        on3 on3Var = this.j1;
        if (on3Var != null) {
            return on3Var;
        }
        on3 on3Var2 = new on3(getContext(), new d(this));
        this.j1 = on3Var2;
        return on3Var2;
    }

    public final void D1(SpannableStringBuilder spannableStringBuilder, boolean z, int i, int i2) {
        if (this.F0 == null) {
            return;
        }
        SpannableStringBuilder spannableStringBuilder2 = new SpannableStringBuilder(spannableStringBuilder);
        bw3.m(spannableStringBuilder2, this.F0.getPaint().getFontMetricsInt(), false, null, 0);
        hm[] hmVarArr = (hm[]) spannableStringBuilder2.getSpans(0, spannableStringBuilder2.length(), hm.class);
        if (hmVarArr != null) {
            for (hm hmVar : hmVarArr) {
                hmVar.applyFontMetrics(this.F0.getPaint().getFontMetricsInt(), wl.f());
            }
        }
        f59.c(spannableStringBuilder2);
        T();
        setFieldText(spannableStringBuilder2);
        F1(z, i, i2, 0L, true);
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:190:0x12c5  */
    /* JADX WARN: Type inference failed for: r0v24, types: [yz1] */
    /* JADX WARN: Type inference failed for: r13v11 */
    /* JADX WARN: Type inference failed for: r13v8 */
    /* JADX WARN: Type inference failed for: r38v2 */
    /* JADX WARN: Type inference failed for: r38v3 */
    /* JADX WARN: Type inference failed for: r38v4 */
    /* JADX WARN: Type inference failed for: r38v6 */
    /* JADX WARN: Type inference failed for: r38v7 */
    /* JADX WARN: Type inference failed for: r38v8 */
    /* JADX WARN: Type inference failed for: r41v0, types: [byte, int] */
    /* JADX WARN: Type inference failed for: r4v100, types: [yz1] */
    /* JADX WARN: Type inference failed for: r7v6 */
    /* JADX WARN: Type inference failed for: r7v7, types: [boolean, int] */
    /* JADX WARN: Type inference failed for: r7v8 */
    /* JADX WARN: Type inference failed for: r9v58 */
    /* JADX WARN: Type inference failed for: r9v59, types: [boolean, int] */
    /* JADX WARN: Type inference failed for: r9v61 */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public void D2(int i, boolean z) {
        boolean z2;
        char c;
        hz1 hz1Var;
        int i2;
        char c2;
        float f;
        int i3;
        ?? r7;
        boolean z3;
        ValueAnimator valueAnimator;
        char c3;
        int i4;
        boolean z4;
        ?? r38;
        int i5;
        char c4;
        int i6;
        char c5;
        hz1 hz1Var2;
        boolean z5;
        ?? r382;
        char c6;
        float f2;
        ?? r9;
        int i7;
        float f3;
        char c7;
        ViewGroup viewGroup;
        ViewGroup.LayoutParams layoutParams;
        int i8;
        char c8;
        char c9;
        float f4;
        jz1 jz1Var = jz1.a;
        jz1 jz1Var2 = jz1.b;
        Float valueOf = Float.valueOf(0.0f);
        this.H1 = SystemClock.uptimeMillis() + 1500;
        P2(i);
        Runnable runnable = this.g0;
        if (runnable != null) {
            hl.r(runnable);
            this.g0 = null;
        }
        RecordCircle recordCircle = this.C2;
        if (recordCircle != null) {
            recordCircle.N = false;
        }
        boolean z6 = this.u3;
        Property property = View.TRANSLATION_X;
        Property property2 = View.ALPHA;
        Property property3 = View.SCALE_X;
        Property property4 = View.SCALE_Y;
        if (z6) {
            if (this.l3) {
                this.m7 = i;
                return;
            }
            boolean z7 = this.m7 == 3;
            if (!z7) {
                this.P = false;
                l lVar = this.D2;
                if (lVar != null) {
                    lVar.E.f(1, false, false);
                }
                qu6 d0 = qu6.d0(this.R);
                long j = this.F3;
                cv1 cv1Var = this.E3;
                d0.h2(j, (cv1Var == null || !cv1Var.x4) ? 0L : cv1Var.c(), this.P);
                this.X1 = 0L;
            }
            d0();
            this.l3 = true;
            py1 py1Var = this.V0;
            if (py1Var != null) {
                py1Var.setEnabled(false);
            }
            try {
                if (this.f3 == null) {
                    PowerManager.WakeLock newWakeLock = ((PowerManager) org.telegram.messenger.a.b.getSystemService("power")).newWakeLock(536870918, "telegram:audio_record_lock");
                    this.f3 = newWakeLock;
                    newWakeLock.acquire();
                }
            } catch (Exception e) {
                ed4.f(e);
            }
            hl.e2(this.D3);
            az1 az1Var = this.O3;
            if (az1Var != null) {
                az1Var.z0(0);
            }
            AnimatorSet animatorSet = this.i3;
            if (animatorSet != null) {
                animatorSet.cancel();
            }
            AnimatorSet animatorSet2 = this.j3;
            if (animatorSet2 != null) {
                animatorSet2.cancel();
            }
            g0();
            b6 b6Var = this.e1;
            if (b6Var != null) {
                b6Var.setVisibility(0);
            }
            f0();
            RecordCircle recordCircle2 = this.C2;
            if (recordCircle2 != null) {
                recordCircle2.N = false;
                recordCircle2.setVisibility(0);
                this.C2.setAmplitude(0.0d);
            }
            l lVar2 = this.D2;
            if (lVar2 != null) {
                lVar2.setVisibility(0);
            }
            cz1 cz1Var = this.a2;
            if (cz1Var != null) {
                cz1Var.c();
                this.a2.g();
                this.a2.setScaleX(0.0f);
                this.a2.setScaleY(0.0f);
                this.a2.e = true;
            }
            this.i3 = new AnimatorSet();
            this.Z0.setVisibility(k0() ? 4 : 0);
            SlideTextView slideTextView = this.Z1;
            if (slideTextView != null) {
                slideTextView.setVisibility(k0() ? 4 : 0);
            }
            cz1 cz1Var2 = this.a2;
            if (cz1Var2 != null) {
                cz1Var2.d(k0());
            }
            this.Z0.setTranslationX(hl.M(20.0f));
            this.Z0.setAlpha(0.0f);
            byte b = this.m7;
            SlideTextView slideTextView2 = this.Z1;
            if (b != 3) {
                slideTextView2.setTranslationX(hl.M(20.0f));
                this.Z1.setAlpha(0.0f);
                this.Z1.setCancelToProgress(0.0f);
                this.Z1.a();
                this.Z1.setEnabled(true);
            } else {
                slideTextView2.setTranslationX(0.0f);
                this.Z1.setAlpha(0.0f);
                this.Z1.setCancelToProgress(1.0f);
                this.Z1.setEnabled(true);
            }
            this.C2.h(this.m7 == 3);
            this.Z2 = false;
            Y0();
            AnimatorSet animatorSet3 = new AnimatorSet();
            animatorSet3.playTogether(ObjectAnimator.ofFloat(this.R0, this.N4, 0.0f), ObjectAnimator.ofFloat(this.R0, this.P4, 0.0f), ObjectAnimator.ofFloat(this.a2, (Property<cz1, Float>) property4, 1.0f), ObjectAnimator.ofFloat(this.a2, (Property<cz1, Float>) property3, 1.0f), ObjectAnimator.ofFloat(this.Z0, (Property<hz1, Float>) property, 0.0f), ObjectAnimator.ofFloat(this.Z0, (Property<hz1, Float>) property2, 1.0f));
            animatorSet3.playTogether(ObjectAnimator.ofFloat(this.Z1, (Property<SlideTextView, Float>) property, 0.0f));
            animatorSet3.playTogether(ObjectAnimator.ofFloat(this.Z1, (Property<SlideTextView, Float>) property2, 1.0f));
            l lVar3 = this.D2;
            if (lVar3 != null) {
                animatorSet3.playTogether(ObjectAnimator.ofFloat(lVar3, (Property<l, Float>) property2, 1.0f));
            }
            if (this.c1 != null) {
                f4 = 0.0f;
                animatorSet3.playTogether(ObjectAnimator.ofFloat(this.a1, (Property<a, Float>) property2, 0.0f));
            } else {
                f4 = 0.0f;
            }
            ep0 ep0Var = this.m0;
            if (ep0Var != null) {
                animatorSet3.playTogether(ObjectAnimator.ofFloat(ep0Var, (Property<ep0, Float>) property4, f4), ObjectAnimator.ofFloat(this.m0, (Property<ep0, Float>) property3, f4), ObjectAnimator.ofFloat(this.m0, (Property<ep0, Float>) property2, f4));
            }
            AnimatorSet animatorSet4 = new AnimatorSet();
            animatorSet4.playTogether(ObjectAnimator.ofFloat(this.F0, (Property<wx1, Float>) property2, k0() ? 1.0f : 0.0f), ObjectAnimator.ofFloat(this.f1, (Property<uw1, Float>) property2, 1.0f));
            if (!k0()) {
                animatorSet4.playTogether(ObjectAnimator.ofFloat(this.F0, this.R4, hl.M(20.0f)));
            }
            if (z7) {
                animatorSet4.playTogether(ObjectAnimator.ofFloat(this.i1, (Property<l99, Float>) property2, 0.0f));
                animatorSet4.playTogether(ObjectAnimator.ofFloat(this.h1, (Property<s59, Float>) property2, 0.0f));
                animatorSet4.playTogether(ObjectAnimator.ofFloat(this.h1, (Property<s59, Float>) property3, 0.0f));
                animatorSet4.playTogether(ObjectAnimator.ofFloat(this.h1, (Property<s59, Float>) property4, 0.0f));
                animatorSet4.playTogether(ObjectAnimator.ofFloat(this.g1, (Property<pkc, Float>) property2, 0.0f));
            }
            if (this.y2 != null) {
                animatorSet4.playTogether(n(hl.M(30.0f)), ObjectAnimator.ofFloat(this.y2, (Property<fx1, Float>) property2, 0.0f));
            }
            lsb lsbVar = this.e2;
            if (lsbVar != null) {
                animatorSet4.playTogether(ObjectAnimator.ofFloat(lsbVar, this.Q4, hl.M(30.0f)), ObjectAnimator.ofFloat(this.e2, this.O4, 0.0f));
                ViewPropertyAnimator viewPropertyAnimator = this.f2;
                if (viewPropertyAnimator != null) {
                    viewPropertyAnimator.cancel();
                    this.f2 = null;
                }
                yw1 yw1Var = this.g2;
                this.k2 = 0.0f;
                animatorSet4.playTogether(ObjectAnimator.ofFloat(yw1Var, (Property<yw1, Float>) property2, 0.0f), ObjectAnimator.ofFloat(this.g2, (Property<yw1, Float>) property3, 0.5f), ObjectAnimator.ofFloat(this.g2, (Property<yw1, Float>) property4, 0.5f));
            }
            yz1 yz1Var = this.J7;
            if (yz1Var != null) {
                yz1Var.e(0, false, true);
            }
            this.i3.playTogether(animatorSet3.setDuration(150L), animatorSet4.setDuration(150L), ObjectAnimator.ofFloat(this.C2, this.j4, 1.0f).setDuration(300L));
            if (!z7) {
                this.i3.playTogether(ObjectAnimator.ofFloat(this.C2, this.k4, 1.0f).setDuration(300L));
            }
            this.i3.addListener(new h(this, z7));
            this.i3.setInterpolator(new DecelerateInterpolator());
            this.i3.start();
            this.Z0.a(this.X1);
        } else {
            if (this.Z2 && i == 3) {
                return;
            }
            PowerManager.WakeLock wakeLock = this.f3;
            if (wakeLock != null) {
                try {
                    wakeLock.release();
                    this.f3 = null;
                } catch (Exception e2) {
                    ed4.f(e2);
                }
            }
            hl.L3(this.D3);
            this.b4 = false;
            if (!this.l3) {
                this.m7 = i;
                return;
            }
            jz1 jz1Var3 = jz1Var;
            this.S.b().O4(this.F3, getThreadMessageId());
            this.l3 = false;
            py1 py1Var2 = this.V0;
            if (py1Var2 != null) {
                py1Var2.setEnabled(true);
            }
            AnimatorSet animatorSet5 = this.i3;
            if (animatorSet5 != null) {
                z2 = animatorSet5.isRunning();
                cx1 cx1Var = this.c1;
                if (cx1Var != null) {
                    cx1Var.setScaleX(1.0f);
                    this.c1.setScaleY(1.0f);
                }
                this.i3.removeAllListeners();
                this.i3.cancel();
            } else {
                z2 = false;
            }
            AnimatorSet animatorSet6 = this.j3;
            if (animatorSet6 != null) {
                animatorSet6.cancel();
            }
            wx1 wx1Var = this.F0;
            if (wx1Var != null) {
                wx1Var.setVisibility(0);
            }
            this.i3 = new AnimatorSet();
            byte b2 = 9;
            if (z2) {
                c = 7;
            } else if (i == 4) {
                c = 7;
            } else {
                if (i == 3) {
                    d0();
                    f0();
                    r(z);
                    SlideTextView slideTextView3 = this.Z1;
                    if (slideTextView3 != null) {
                        slideTextView3.setEnabled(false);
                    }
                    if (this.d1) {
                        l99 l99Var = this.i1;
                        if (l99Var != null) {
                            l99Var.setVisibility(8);
                        }
                        uw1 uw1Var = this.f1;
                        if (uw1Var != null) {
                            uw1Var.setAlpha(1.0f);
                            this.f1.setVisibility(0);
                        }
                        s59 s59Var = this.h1;
                        if (s59Var != null) {
                            s59Var.setProgress(0.0f);
                            this.h1.i();
                        }
                        f3 = 1.0f;
                    } else {
                        pkc pkcVar = this.g1;
                        if (pkcVar != null) {
                            pkcVar.setVisibility(8);
                            Y0();
                        }
                        uw1 uw1Var2 = this.f1;
                        if (uw1Var2 != null) {
                            uw1Var2.setVisibility(0);
                            f3 = 1.0f;
                            this.f1.setAlpha(1.0f);
                        } else {
                            f3 = 1.0f;
                        }
                        l99 l99Var2 = this.i1;
                        if (l99Var2 != null) {
                            l99Var2.setVisibility(0);
                            this.i1.setAlpha(0.0f);
                        }
                    }
                    this.j5 = true;
                    this.b5 = f3;
                    this.Z4 = this.Y4;
                    this.X4 = f3;
                    SlideTextView slideTextView4 = this.Z1;
                    if (slideTextView4 != null) {
                        slideTextView4.setCancelToProgress(f3);
                    }
                    l lVar4 = this.D2;
                    if (lVar4 != null) {
                        lVar4.invalidate();
                    }
                    s59 s59Var2 = this.h1;
                    if (s59Var2 != null) {
                        s59Var2.setAlpha(0.0f);
                        this.h1.setScaleX(0.0f);
                        this.h1.setScaleY(0.0f);
                        this.h1.setProgress(0.0f);
                        this.h1.i();
                    }
                    if (this.d1 || this.j6) {
                        c7 = 7;
                        this.g1.setVisibility(0);
                        viewGroup = null;
                        layoutParams = null;
                    } else {
                        viewGroup = (ViewGroup) this.f1.getParent();
                        layoutParams = this.f1.getLayoutParams();
                        viewGroup.removeView(this.f1);
                        c7 = 7;
                        FrameLayout.LayoutParams layoutParams2 = new FrameLayout.LayoutParams(viewGroup.getMeasuredWidth() - (this.O2 == null ? b00.d(44.0f, this.K0.l(), 0) : 0), hl.M(44.0f));
                        layoutParams2.gravity = 80;
                        layoutParams2.leftMargin = hl.M(7.0f);
                        layoutParams2.rightMargin = hl.M(7.0f);
                        this.b2.addView(this.f1, layoutParams2);
                        this.g1.setVisibility(8);
                    }
                    Y0();
                    AnimatorSet animatorSet7 = new AnimatorSet();
                    if (z) {
                        this.i1.setAllowDraw(false);
                        ValueAnimator ofFloat = ValueAnimator.ofFloat(0.0f, 1.0f);
                        ofFloat.addUpdateListener(new tv1(this, b2));
                        ofFloat.addListener(new i(this));
                        ofFloat.setDuration(this.d1 ? 490L : this.J1 ? 560L : 580L);
                        if (this.J1 && !this.d1) {
                            ofFloat.setInterpolator(new LinearInterpolator());
                        }
                        AnimatorSet animatorSet8 = new AnimatorSet();
                        ObjectAnimator ofFloat2 = ObjectAnimator.ofFloat(this.a2, (Property<cz1, Float>) property4, 0.0f);
                        ObjectAnimator ofFloat3 = ObjectAnimator.ofFloat(this.a2, (Property<cz1, Float>) property3, 0.0f);
                        ObjectAnimator ofFloat4 = ObjectAnimator.ofFloat(this.Z0, (Property<hz1, Float>) property2, 0.0f);
                        ObjectAnimator ofFloat5 = ObjectAnimator.ofFloat(this.Z0, (Property<hz1, Float>) property, -hl.M(20.0f));
                        ObjectAnimator ofFloat6 = ObjectAnimator.ofFloat(this.Z1, (Property<SlideTextView, Float>) property2, 0.0f);
                        ObjectAnimator ofFloat7 = ObjectAnimator.ofFloat(this.h1, (Property<s59, Float>) property2, 1.0f);
                        ObjectAnimator ofFloat8 = ObjectAnimator.ofFloat(this.h1, (Property<s59, Float>) property4, 1.0f);
                        ObjectAnimator ofFloat9 = ObjectAnimator.ofFloat(this.h1, (Property<s59, Float>) property3, 1.0f);
                        ObjectAnimator ofFloat10 = ObjectAnimator.ofFloat(this.R0, this.N4, 0.0f);
                        ObjectAnimator ofFloat11 = ObjectAnimator.ofFloat(this.R0, this.P4, 0.0f);
                        ObjectAnimator ofFloat12 = ObjectAnimator.ofFloat(this.F0, (Property<wx1, Float>) property2, 0.0f);
                        Animator[] animatorArr = new Animator[11];
                        animatorArr[0] = ofFloat2;
                        animatorArr[1] = ofFloat3;
                        animatorArr[2] = ofFloat4;
                        animatorArr[3] = ofFloat5;
                        animatorArr[4] = ofFloat6;
                        animatorArr[5] = ofFloat7;
                        animatorArr[6] = ofFloat8;
                        animatorArr[c7] = ofFloat9;
                        animatorArr[8] = ofFloat10;
                        animatorArr[9] = ofFloat11;
                        animatorArr[10] = ofFloat12;
                        animatorSet8.playTogether(animatorArr);
                        s59 s59Var3 = this.h1;
                        if (s59Var3 != null) {
                            s59Var3.setAlpha(0.0f);
                            this.h1.setScaleX(0.0f);
                            this.h1.setScaleY(0.0f);
                        }
                        if (this.c1 != null) {
                            i8 = 1;
                            animatorSet8.playTogether(ObjectAnimator.ofFloat(this.a1, (Property<a, Float>) property2, 1.0f), ObjectAnimator.ofFloat(this.a1, (Property<a, Float>) property3, 1.0f), ObjectAnimator.ofFloat(this.a1, (Property<a, Float>) property4, 1.0f));
                            cx1 cx1Var2 = this.c1;
                            if (this.d1) {
                                jz1Var3 = jz1Var2;
                            }
                            cx1Var2.j(jz1Var3, true);
                        } else {
                            i8 = 1;
                        }
                        ep0 ep0Var2 = this.m0;
                        if (ep0Var2 != null) {
                            float[] fArr = new float[i8];
                            fArr[0] = 0.0f;
                            ObjectAnimator ofFloat13 = ObjectAnimator.ofFloat(ep0Var2, (Property<ep0, Float>) property2, fArr);
                            ep0 ep0Var3 = this.m0;
                            float[] fArr2 = new float[i8];
                            fArr2[0] = 0.0f;
                            ObjectAnimator ofFloat14 = ObjectAnimator.ofFloat(ep0Var3, (Property<ep0, Float>) property3, fArr2);
                            ep0 ep0Var4 = this.m0;
                            float[] fArr3 = new float[i8];
                            fArr3[0] = 0.0f;
                            ObjectAnimator ofFloat15 = ObjectAnimator.ofFloat(ep0Var4, (Property<ep0, Float>) property4, fArr3);
                            Animator[] animatorArr2 = new Animator[3];
                            animatorArr2[0] = ofFloat13;
                            animatorArr2[i8] = ofFloat14;
                            animatorArr2[2] = ofFloat15;
                            animatorSet8.playTogether(animatorArr2);
                        }
                        animatorSet8.addListener(new sw1(this, (byte) 11));
                        boolean z8 = this.J1 && !this.d1;
                        animatorSet8.setDuration(z8 ? 120L : 150L);
                        animatorSet8.setStartDelay(z8 ? 0L : 150L);
                        if (this.d1) {
                            this.g1.setAlpha(0.0f);
                            c8 = 1;
                            c9 = 0;
                            animatorSet7.playTogether(ObjectAnimator.ofFloat(this.g1, (Property<pkc, Float>) property2, 1.0f));
                            animatorSet7.setDuration(150L);
                            animatorSet7.setStartDelay(430L);
                        } else {
                            c8 = 1;
                            c9 = 0;
                        }
                        AnimatorSet animatorSet9 = this.i3;
                        Animator[] animatorArr3 = new Animator[3];
                        animatorArr3[c9] = animatorSet8;
                        animatorArr3[c8] = ofFloat;
                        animatorArr3[2] = animatorSet7;
                        animatorSet9.playTogether(animatorArr3);
                        this.i3.addListener(new i8(this, viewGroup, layoutParams, (byte) 3));
                    } else {
                        g0();
                        this.j4.set(this.C2, Float.valueOf(1.0f));
                        this.C2.setTransformToSeekbar(1.0f);
                        if (!this.d1) {
                            float f5 = this.d5;
                            if (f5 != 0.0f && this.i1 != null) {
                                float interpolation = v43.j.getInterpolation(Math.max(0.0f, ((f5 - 0.38f) - 0.25f) / 0.37f));
                                l99 l99Var3 = this.i1;
                                if (this.J1) {
                                    interpolation = 1.0f;
                                }
                                l99Var3.setAlpha(interpolation);
                                this.i1.invalidate();
                            }
                        }
                        this.a2.setScaleY(0.0f);
                        this.a2.setScaleX(0.0f);
                        this.Z0.setAlpha(0.0f);
                        this.Z0.setTranslationX(-hl.M(20.0f));
                        this.Z1.setAlpha(0.0f);
                        this.h1.setAlpha(1.0f);
                        this.h1.setScaleY(1.0f);
                        this.h1.setScaleX(1.0f);
                        this.N4.set(this.R0, valueOf);
                        this.P4.set(this.R0, valueOf);
                        this.F0.setAlpha(0.0f);
                        cx1 cx1Var3 = this.c1;
                        if (cx1Var3 != null) {
                            if (this.d1) {
                                jz1Var3 = jz1Var2;
                            }
                            cx1Var3.j(jz1Var3, z);
                            this.a1.setAlpha(1.0f);
                            this.a1.setScaleX(1.0f);
                            this.a1.setScaleY(1.0f);
                        }
                        ep0 ep0Var5 = this.m0;
                        if (ep0Var5 != null) {
                            ep0Var5.setAlpha(0.0f);
                            this.m0.setScaleX(0.0f);
                            this.m0.setScaleY(0.0f);
                        }
                        if (this.d1) {
                            this.g1.setAlpha(1.0f);
                        }
                        if (viewGroup != null) {
                            this.b2.removeView(this.f1);
                            viewGroup.addView(this.f1, layoutParams);
                        }
                        this.f1.setAlpha(1.0f);
                        this.i1.setAlpha(1.0f);
                        this.h = 0.0f;
                        this.n = 0.0f;
                        x2();
                        Y0();
                    }
                } else if (i == 2 || i == 5) {
                    cx1 cx1Var4 = this.c1;
                    if (cx1Var4 != null) {
                        cx1Var4.setVisibility(0);
                    }
                    this.Z2 = true;
                    Y0();
                    ValueAnimator e0 = e0();
                    if (e0 != null) {
                        hl.e3(new iw1(this, (byte) 20), 80L);
                    }
                    AnimatorSet animatorSet10 = new AnimatorSet();
                    if (e0 == null) {
                        c3 = 0;
                        valueAnimator = e0;
                        i4 = 1;
                        animatorSet10.playTogether(ObjectAnimator.ofFloat(this.R0, this.N4, 1.0f), ObjectAnimator.ofFloat(this.R0, this.P4, this.B0 ? 0.5f : 1.0f), ObjectAnimator.ofFloat(this.a2, (Property<cz1, Float>) property4, 0.0f), ObjectAnimator.ofFloat(this.a2, (Property<cz1, Float>) property3, 0.0f));
                    } else {
                        valueAnimator = e0;
                        c3 = 0;
                        i4 = 1;
                    }
                    l lVar5 = this.D2;
                    int i9 = i4;
                    if (lVar5 != null) {
                        float[] fArr4 = new float[i9];
                        fArr4[c3] = 0.0f;
                        ObjectAnimator ofFloat16 = ObjectAnimator.ofFloat(lVar5, (Property<l, Float>) property2, fArr4);
                        ofFloat16.setDuration(160L);
                        ofFloat16.setInterpolator(v43.g);
                        AnimatorSet animatorSet11 = this.i3;
                        Animator[] animatorArr4 = new Animator[i9];
                        animatorArr4[c3] = ofFloat16;
                        animatorSet11.playTogether(animatorArr4);
                        this.D2.f();
                    }
                    ep0 ep0Var6 = this.m0;
                    if (ep0Var6 != null) {
                        float[] fArr5 = new float[i9];
                        fArr5[c3] = 1.0f;
                        ObjectAnimator ofFloat17 = ObjectAnimator.ofFloat(ep0Var6, (Property<ep0, Float>) property4, fArr5);
                        ep0 ep0Var7 = this.m0;
                        float[] fArr6 = new float[i9];
                        fArr6[c3] = 1.0f;
                        ObjectAnimator ofFloat18 = ObjectAnimator.ofFloat(ep0Var7, (Property<ep0, Float>) property3, fArr6);
                        ep0 ep0Var8 = this.m0;
                        float[] fArr7 = new float[i9];
                        fArr7[c3] = 1.0f;
                        ObjectAnimator ofFloat19 = ObjectAnimator.ofFloat(ep0Var8, (Property<ep0, Float>) property2, fArr7);
                        Animator[] animatorArr5 = new Animator[3];
                        animatorArr5[c3] = ofFloat17;
                        animatorArr5[i9] = ofFloat18;
                        animatorArr5[2] = ofFloat19;
                        animatorSet10.playTogether(animatorArr5);
                    }
                    AnimatorSet animatorSet12 = new AnimatorSet();
                    if (valueAnimator != null) {
                        SlideTextView slideTextView5 = this.Z1;
                        float[] fArr8 = new float[i9];
                        fArr8[c3] = 0.0f;
                        ObjectAnimator ofFloat20 = ObjectAnimator.ofFloat(slideTextView5, (Property<SlideTextView, Float>) property2, fArr8);
                        Animator[] animatorArr6 = new Animator[i9];
                        animatorArr6[c3] = ofFloat20;
                        animatorSet12.playTogether(animatorArr6);
                    } else {
                        hz1 hz1Var3 = this.Z0;
                        float[] fArr9 = new float[i9];
                        fArr9[c3] = 0.0f;
                        ObjectAnimator ofFloat21 = ObjectAnimator.ofFloat(hz1Var3, (Property<hz1, Float>) property2, fArr9);
                        hz1 hz1Var4 = this.Z0;
                        float[] fArr10 = new float[i9];
                        fArr10[c3] = -hl.M(20.0f);
                        ObjectAnimator ofFloat22 = ObjectAnimator.ofFloat(hz1Var4, (Property<hz1, Float>) property, fArr10);
                        SlideTextView slideTextView6 = this.Z1;
                        float[] fArr11 = new float[i9];
                        fArr11[c3] = 0.0f;
                        ObjectAnimator ofFloat23 = ObjectAnimator.ofFloat(slideTextView6, (Property<SlideTextView, Float>) property2, fArr11);
                        SlideTextView slideTextView7 = this.Z1;
                        float[] fArr12 = new float[1];
                        fArr12[c3] = -hl.M(20.0f);
                        ObjectAnimator ofFloat24 = ObjectAnimator.ofFloat(slideTextView7, (Property<SlideTextView, Float>) property, fArr12);
                        Animator[] animatorArr7 = new Animator[4];
                        animatorArr7[c3] = ofFloat21;
                        animatorArr7[1] = ofFloat22;
                        animatorArr7[2] = ofFloat23;
                        animatorArr7[3] = ofFloat24;
                        animatorSet12.playTogether(animatorArr7);
                    }
                    if (i != 5) {
                        this.a1.setScaleX(0.0f);
                        this.a1.setScaleY(0.0f);
                        yw1 yw1Var2 = this.g2;
                        if (yw1Var2 != null && yw1Var2.getVisibility() == 0) {
                            this.g2.setScaleX(0.5f);
                            this.g2.setScaleY(0.5f);
                        }
                        yw1 yw1Var3 = this.m2;
                        if (yw1Var3 != null && yw1Var3.getVisibility() == 0) {
                            this.m2.setScaleX(0.0f);
                            this.m2.setScaleY(0.0f);
                        }
                        animatorSet10.playTogether(ObjectAnimator.ofFloat(this, "slideToCancelProgress", 1.0f), ObjectAnimator.ofFloat(this.a1, (Property<a, Float>) property3, 1.0f), ObjectAnimator.ofFloat(this.a1, (Property<a, Float>) property4, 1.0f), ObjectAnimator.ofFloat(this.a1, (Property<a, Float>) property2, 1.0f));
                        if (this.e2 != null) {
                            ViewPropertyAnimator viewPropertyAnimator2 = this.f2;
                            if (viewPropertyAnimator2 != null) {
                                viewPropertyAnimator2.cancel();
                                this.f2 = null;
                            }
                            x1();
                            z5 = false;
                            animatorSet10.playTogether(ObjectAnimator.ofFloat(this.e2, this.O4, (O2() || this.X6) ? 0.0f : 1.0f), ObjectAnimator.ofFloat(this.e2, this.Q4, 0.0f));
                            animatorSet10.playTogether(y());
                            yw1 yw1Var4 = this.g2;
                            this.k2 = 1.0f;
                            r382 = true;
                            animatorSet10.playTogether(ObjectAnimator.ofFloat(yw1Var4, (Property<yw1, Float>) property2, 1.0f), ObjectAnimator.ofFloat(this.g2, (Property<yw1, Float>) property3, 1.0f), ObjectAnimator.ofFloat(this.g2, (Property<yw1, Float>) property4, 1.0f));
                        } else {
                            z5 = false;
                            r382 = true;
                        }
                        yz1 yz1Var2 = this.J7;
                        boolean z9 = z5;
                        int i10 = r382;
                        if (yz1Var2 != null) {
                            yz1Var2.e(z9 ? 1 : 0, z9, i10);
                        }
                        yw1 yw1Var5 = this.m2;
                        if (yw1Var5 != null) {
                            float[] fArr13 = new float[i10];
                            fArr13[z9 ? 1 : 0] = 1.0f;
                            ObjectAnimator ofFloat25 = ObjectAnimator.ofFloat(yw1Var5, (Property<yw1, Float>) property3, fArr13);
                            yw1 yw1Var6 = this.m2;
                            float[] fArr14 = new float[i10];
                            fArr14[z9 ? 1 : 0] = 1.0f;
                            ObjectAnimator ofFloat26 = ObjectAnimator.ofFloat(yw1Var6, (Property<yw1, Float>) property4, fArr14);
                            char c10 = z9 ? 1 : 0;
                            Animator[] animatorArr8 = new Animator[2];
                            animatorArr8[c10] = ofFloat25;
                            animatorArr8[i10] = ofFloat26;
                            animatorSet10.playTogether(animatorArr8);
                            c6 = c10;
                        } else {
                            c6 = z9 ? 1 : 0;
                        }
                        if (this.c1 != null) {
                            a aVar = this.a1;
                            float[] fArr15 = new float[i10];
                            fArr15[c6] = 1.0f;
                            ObjectAnimator ofFloat27 = ObjectAnimator.ofFloat(aVar, (Property<a, Float>) property2, fArr15);
                            Animator[] animatorArr9 = new Animator[i10];
                            animatorArr9[c6] = ofFloat27;
                            animatorSet10.playTogether(animatorArr9);
                            a aVar2 = this.a1;
                            float[] fArr16 = new float[i10];
                            fArr16[c6] = 1.0f;
                            ObjectAnimator ofFloat28 = ObjectAnimator.ofFloat(aVar2, (Property<a, Float>) property3, fArr16);
                            Animator[] animatorArr10 = new Animator[i10];
                            animatorArr10[c6] = ofFloat28;
                            animatorSet10.playTogether(animatorArr10);
                            a aVar3 = this.a1;
                            float[] fArr17 = new float[i10];
                            fArr17[c6] = 1.0f;
                            ObjectAnimator ofFloat29 = ObjectAnimator.ofFloat(aVar3, (Property<a, Float>) property4, fArr17);
                            Animator[] animatorArr11 = new Animator[i10];
                            animatorArr11[c6] = ofFloat29;
                            animatorSet10.playTogether(animatorArr11);
                            cx1 cx1Var5 = this.c1;
                            if (this.d1) {
                                jz1Var3 = jz1Var2;
                            }
                            cx1Var5.j(jz1Var3, i10);
                        }
                        fx1 fx1Var = this.y2;
                        if (fx1Var != null) {
                            float[] fArr18 = new float[i10];
                            fArr18[0] = this.X6 ? 0.0f : 1.0f;
                            ObjectAnimator ofFloat30 = ObjectAnimator.ofFloat(fx1Var, (Property<fx1, Float>) property2, fArr18);
                            ValueAnimator n = n(0.0f);
                            Animator[] animatorArr12 = new Animator[2];
                            animatorArr12[0] = ofFloat30;
                            animatorArr12[i10] = n;
                            animatorSet10.playTogether(animatorArr12);
                        }
                    } else {
                        AnimatorSet animatorSet13 = new AnimatorSet();
                        if (i != 5) {
                            animatorSet13.playTogether(ObjectAnimator.ofFloat(this.a1, (Property<a, Float>) property2, 1.0f));
                        }
                        if (this.e2 != null) {
                            ViewPropertyAnimator viewPropertyAnimator3 = this.f2;
                            if (viewPropertyAnimator3 != null) {
                                viewPropertyAnimator3.cancel();
                                this.f2 = null;
                            }
                            x1();
                            r38 = true;
                            animatorSet13.playTogether(ObjectAnimator.ofFloat(this.e2, this.Q4, 0.0f), ObjectAnimator.ofFloat(this.e2, this.O4, (O2() || this.X6) ? 0.0f : 1.0f));
                            animatorSet13.playTogether(y());
                            yw1 yw1Var7 = this.g2;
                            this.k2 = 1.0f;
                            z4 = false;
                            animatorSet13.playTogether(ObjectAnimator.ofFloat(yw1Var7, (Property<yw1, Float>) property2, 1.0f), ObjectAnimator.ofFloat(this.g2, (Property<yw1, Float>) property3, 1.0f), ObjectAnimator.ofFloat(this.g2, (Property<yw1, Float>) property4, 1.0f));
                        } else {
                            z4 = false;
                            r38 = true;
                        }
                        yz1 yz1Var3 = this.J7;
                        boolean z10 = z4;
                        int i11 = r38;
                        if (yz1Var3 != null) {
                            yz1Var3.e(z10 ? 1 : 0, z10, i11);
                        }
                        fx1 fx1Var2 = this.y2;
                        if (fx1Var2 != null) {
                            float[] fArr19 = new float[i11];
                            fArr19[z10 ? 1 : 0] = this.X6 ? 0.0f : 1.0f;
                            ObjectAnimator ofFloat31 = ObjectAnimator.ofFloat(fx1Var2, (Property<fx1, Float>) property2, fArr19);
                            ValueAnimator n2 = n(0.0f);
                            Animator[] animatorArr13 = new Animator[2];
                            animatorArr13[z10 ? 1 : 0] = ofFloat31;
                            animatorArr13[i11] = n2;
                            animatorSet13.playTogether(animatorArr13);
                        }
                        animatorSet13.setDuration(150L);
                        animatorSet13.setStartDelay(110L);
                        animatorSet13.addListener(new sw1(this, (byte) 12));
                        AnimatorSet animatorSet14 = this.i3;
                        Animator[] animatorArr14 = new Animator[i11];
                        animatorArr14[0] = animatorSet13;
                        animatorSet14.playTogether(animatorArr14);
                    }
                    animatorSet10.setDuration(150L);
                    animatorSet10.setStartDelay(this.D1 ? 0L : 700L);
                    animatorSet12.setDuration(this.D1 ? 110L : valueAnimator != null ? 140L : 200L);
                    animatorSet12.setStartDelay((this.D1 || valueAnimator != null) ? 0L : 200L);
                    if (valueAnimator == null || (hz1Var2 = this.Z0) == null) {
                        i5 = 1;
                        c4 = 0;
                    } else {
                        hz1Var2.animate().cancel();
                        this.Z0.setPivotX(0.0f);
                        this.Z0.setPivotY(r4.getHeight() / 2.0f);
                        AnimatorSet animatorSet15 = new AnimatorSet();
                        i5 = 1;
                        c4 = 0;
                        ObjectAnimator ofFloat32 = ObjectAnimator.ofFloat(this.Z0, (Property<hz1, Float>) property2, 0.0f);
                        hz1 hz1Var5 = this.Z0;
                        animatorSet15.playTogether(ofFloat32, ObjectAnimator.ofFloat(hz1Var5, (Property<hz1, Float>) property, hz1Var5.getTranslationX() - hl.M(6.0f)), ObjectAnimator.ofFloat(this.Z0, (Property<hz1, Float>) property3, 0.94f), ObjectAnimator.ofFloat(this.Z0, (Property<hz1, Float>) property4, 0.94f));
                        animatorSet15.setDuration(140L);
                        animatorSet15.setInterpolator(v43.g);
                        this.i3.playTogether(animatorSet15);
                    }
                    this.H = 0.0f;
                    B2();
                    wx1 wx1Var2 = this.F0;
                    float[] fArr20 = new float[i5];
                    fArr20[c4] = 1.0f;
                    ObjectAnimator ofFloat33 = ObjectAnimator.ofFloat(wx1Var2, (Property<wx1, Float>) property2, fArr20);
                    ofFloat33.setStartDelay(this.D1 ? 110L : this.s == 1.0f ? 300L : 700L);
                    ofFloat33.setDuration(200L);
                    if (valueAnimator != null) {
                        ofFloat33.setStartDelay((long) Math.max(300.0f, this.U5 - 120.0f));
                        ofFloat33.setDuration(320L);
                        ofFloat33.setInterpolator(v43.g);
                        i6 = 1;
                        c5 = 0;
                        this.i3.playTogether(valueAnimator);
                        AnimatorSet U2 = U2();
                        if (U2 != null) {
                            this.i3.playTogether(U2);
                        }
                    } else {
                        i6 = 1;
                        c5 = 0;
                    }
                    AnimatorSet animatorSet16 = this.i3;
                    float[] fArr21 = new float[i6];
                    fArr21[c5] = this.Y4;
                    ObjectAnimator duration = ObjectAnimator.ofFloat(this, "lockAnimatedTranslation", fArr21).setDuration(200L);
                    Animator[] animatorArr15 = new Animator[4];
                    animatorArr15[c5] = animatorSet10;
                    animatorArr15[i6] = animatorSet12;
                    animatorArr15[2] = ofFloat33;
                    animatorArr15[3] = duration;
                    animatorSet16.playTogether(animatorArr15);
                    if (i == 5) {
                        this.C2.a();
                        float[] fArr22 = new float[i6];
                        fArr22[c5] = 1.0f;
                        ObjectAnimator duration2 = ObjectAnimator.ofFloat(this, "slideToCancelProgress", fArr22).setDuration(200L);
                        duration2.setInterpolator(v43.j);
                        AnimatorSet animatorSet17 = this.i3;
                        Animator[] animatorArr16 = new Animator[i6];
                        animatorArr16[c5] = duration2;
                        animatorSet17.playTogether(animatorArr16);
                    } else {
                        float[] fArr23 = new float[i6];
                        fArr23[c5] = 1.0f;
                        ObjectAnimator ofFloat34 = ObjectAnimator.ofFloat(this, "exitTransition", fArr23);
                        ofFloat34.setDuration(this.D1 ? 280L : 360L);
                        ofFloat34.setStartDelay(this.D1 ? 0L : 490L);
                        this.i3.playTogether(ofFloat34);
                    }
                    cz1 cz1Var3 = this.a2;
                    if (cz1Var3 != null) {
                        if (this.D1) {
                            cz1Var3.setScaleX(0.0f);
                            this.a2.setScaleY(0.0f);
                        } else if (valueAnimator == null) {
                            cz1Var3.b();
                        }
                    }
                } else {
                    cx1 cx1Var6 = this.c1;
                    if (cx1Var6 != null) {
                        cx1Var6.setVisibility(0);
                    }
                    AnimatorSet animatorSet18 = new AnimatorSet();
                    animatorSet18.playTogether(ObjectAnimator.ofFloat(this.R0, this.N4, 1.0f), ObjectAnimator.ofFloat(this.R0, this.P4, this.B0 ? 0.5f : 1.0f), ObjectAnimator.ofFloat(this.a2, (Property<cz1, Float>) property4, 0.0f), ObjectAnimator.ofFloat(this.a2, (Property<cz1, Float>) property3, 0.0f), ObjectAnimator.ofFloat(this.a1, (Property<a, Float>) property2, 1.0f));
                    l lVar6 = this.D2;
                    if (lVar6 != null) {
                        animatorSet18.playTogether(ObjectAnimator.ofFloat(lVar6, (Property<l, Float>) property2, 0.0f));
                        this.D2.f();
                    }
                    ep0 ep0Var9 = this.m0;
                    if (ep0Var9 != null) {
                        f2 = 1.0f;
                        animatorSet18.playTogether(ObjectAnimator.ofFloat(ep0Var9, (Property<ep0, Float>) property4, 1.0f), ObjectAnimator.ofFloat(this.m0, (Property<ep0, Float>) property3, 1.0f), ObjectAnimator.ofFloat(this.m0, (Property<ep0, Float>) property2, 1.0f));
                    } else {
                        f2 = 1.0f;
                    }
                    cx1 cx1Var7 = this.c1;
                    if (cx1Var7 != null) {
                        cx1Var7.setScaleX(f2);
                        this.c1.setScaleY(f2);
                        animatorSet18.playTogether(ObjectAnimator.ofFloat(this.a1, (Property<a, Float>) property2, f2));
                        cx1 cx1Var8 = this.c1;
                        if (this.d1) {
                            jz1Var3 = jz1Var2;
                        }
                        cx1Var8.j(jz1Var3, true);
                    }
                    if (this.e2 != null) {
                        ViewPropertyAnimator viewPropertyAnimator4 = this.f2;
                        if (viewPropertyAnimator4 != null) {
                            viewPropertyAnimator4.cancel();
                            this.f2 = null;
                        }
                        x1();
                        i7 = 1;
                        r9 = 0;
                        animatorSet18.playTogether(ObjectAnimator.ofFloat(this.e2, this.O4, (O2() || this.X6) ? 0.0f : 1.0f), ObjectAnimator.ofFloat(this.e2, this.Q4, 0.0f));
                        animatorSet18.playTogether(y());
                        yw1 yw1Var8 = this.g2;
                        this.k2 = 1.0f;
                        animatorSet18.playTogether(ObjectAnimator.ofFloat(yw1Var8, (Property<yw1, Float>) property2, 1.0f), ObjectAnimator.ofFloat(this.g2, (Property<yw1, Float>) property3, 1.0f), ObjectAnimator.ofFloat(this.g2, (Property<yw1, Float>) property4, 1.0f));
                    } else {
                        r9 = 0;
                        i7 = 1;
                    }
                    ?? r4 = this.J7;
                    if (r4 != 0) {
                        r4.e(r9, r9, i7);
                    }
                    fx1 fx1Var3 = this.y2;
                    if (fx1Var3 != null) {
                        float[] fArr24 = new float[i7];
                        fArr24[r9] = this.X6 ? 0.0f : 1.0f;
                        ObjectAnimator ofFloat35 = ObjectAnimator.ofFloat(fx1Var3, (Property<fx1, Float>) property2, fArr24);
                        ValueAnimator n3 = n(0.0f);
                        Animator[] animatorArr17 = new Animator[2];
                        animatorArr17[r9] = ofFloat35;
                        animatorArr17[i7] = n3;
                        animatorSet18.playTogether(animatorArr17);
                    }
                    animatorSet18.setDuration(150L);
                    animatorSet18.setStartDelay(200L);
                    AnimatorSet animatorSet19 = new AnimatorSet();
                    hz1 hz1Var6 = this.Z0;
                    float[] fArr25 = new float[i7];
                    fArr25[r9] = 0.0f;
                    ObjectAnimator ofFloat36 = ObjectAnimator.ofFloat(hz1Var6, (Property<hz1, Float>) property2, fArr25);
                    hz1 hz1Var7 = this.Z0;
                    float[] fArr26 = new float[i7];
                    fArr26[r9] = hl.M(40.0f);
                    ObjectAnimator ofFloat37 = ObjectAnimator.ofFloat(hz1Var7, (Property<hz1, Float>) property, fArr26);
                    SlideTextView slideTextView8 = this.Z1;
                    float[] fArr27 = new float[i7];
                    fArr27[r9] = 0.0f;
                    ObjectAnimator ofFloat38 = ObjectAnimator.ofFloat(slideTextView8, (Property<SlideTextView, Float>) property2, fArr27);
                    SlideTextView slideTextView9 = this.Z1;
                    float[] fArr28 = new float[i7];
                    fArr28[r9] = hl.M(40.0f);
                    ObjectAnimator ofFloat39 = ObjectAnimator.ofFloat(slideTextView9, (Property<SlideTextView, Float>) property, fArr28);
                    Animator[] animatorArr18 = new Animator[4];
                    animatorArr18[r9] = ofFloat36;
                    animatorArr18[i7] = ofFloat37;
                    animatorArr18[2] = ofFloat38;
                    animatorArr18[3] = ofFloat39;
                    animatorSet19.playTogether(animatorArr18);
                    animatorSet19.setDuration(150L);
                    float[] fArr29 = new float[i7];
                    fArr29[r9] = 1.0f;
                    ObjectAnimator ofFloat40 = ObjectAnimator.ofFloat(this, "exitTransition", fArr29);
                    ofFloat40.setDuration(this.h0 ? 220L : 360L);
                    this.H = 0.0f;
                    B2();
                    ObjectAnimator ofFloat41 = ObjectAnimator.ofFloat(this.F0, (Property<wx1, Float>) property2, 1.0f);
                    ofFloat41.setStartDelay(this.s == 1.0f ? 150L : 450L);
                    ofFloat41.setDuration(200L);
                    this.i3.playTogether(animatorSet18, animatorSet19, ofFloat41, ofFloat40);
                }
                this.i3.addListener(new j(this, i));
                this.i3.start();
                hz1Var = this.Z0;
                if (hz1Var != null) {
                    hz1Var.b();
                }
            }
            float f6 = 0.5f;
            cx1 cx1Var9 = this.c1;
            if (cx1Var9 != null) {
                cx1Var9.setVisibility(0);
            }
            AnimatorSet animatorSet20 = this.i3;
            ObjectAnimator ofFloat42 = ObjectAnimator.ofFloat(this.R0, this.N4, 1.0f);
            ww1 ww1Var = this.R0;
            tw1 tw1Var = this.P4;
            if (!this.B0) {
                f6 = 1.0f;
            }
            ObjectAnimator ofFloat43 = ObjectAnimator.ofFloat(ww1Var, tw1Var, f6);
            ObjectAnimator ofFloat44 = ObjectAnimator.ofFloat(this.a2, (Property<cz1, Float>) property4, 0.0f);
            ObjectAnimator ofFloat45 = ObjectAnimator.ofFloat(this.a2, (Property<cz1, Float>) property3, 0.0f);
            ObjectAnimator ofFloat46 = ObjectAnimator.ofFloat(this.C2, this.j4, 0.0f);
            ObjectAnimator ofFloat47 = ObjectAnimator.ofFloat(this.C2, this.k4, 0.0f);
            ObjectAnimator ofFloat48 = ObjectAnimator.ofFloat(this.a1, (Property<a, Float>) property2, 1.0f);
            ObjectAnimator ofFloat49 = ObjectAnimator.ofFloat(this.Z0, (Property<hz1, Float>) property2, 0.0f);
            ObjectAnimator ofFloat50 = ObjectAnimator.ofFloat(this.a1, (Property<a, Float>) property2, 1.0f);
            ObjectAnimator ofFloat51 = ObjectAnimator.ofFloat(this.F0, (Property<wx1, Float>) property2, 1.0f);
            ObjectAnimator ofFloat52 = ObjectAnimator.ofFloat(this.F0, this.R4, 0.0f);
            ObjectAnimator ofFloat53 = ObjectAnimator.ofFloat(this, "slideToCancelProgress", 1.0f);
            Animator[] animatorArr19 = new Animator[12];
            animatorArr19[0] = ofFloat42;
            animatorArr19[1] = ofFloat43;
            animatorArr19[2] = ofFloat44;
            animatorArr19[3] = ofFloat45;
            animatorArr19[4] = ofFloat46;
            animatorArr19[5] = ofFloat47;
            animatorArr19[6] = ofFloat48;
            animatorArr19[c] = ofFloat49;
            animatorArr19[8] = ofFloat50;
            animatorArr19[9] = ofFloat51;
            animatorArr19[10] = ofFloat52;
            animatorArr19[11] = ofFloat53;
            animatorSet20.playTogether(animatorArr19);
            l lVar7 = this.D2;
            if (lVar7 != null) {
                i2 = 1;
                c2 = 0;
                this.i3.playTogether(ObjectAnimator.ofFloat(lVar7, (Property<l, Float>) property2, 0.0f));
                this.D2.f();
            } else {
                i2 = 1;
                c2 = 0;
            }
            ep0 ep0Var10 = this.m0;
            if (ep0Var10 != null) {
                AnimatorSet animatorSet21 = this.i3;
                float[] fArr30 = new float[i2];
                f = 1.0f;
                fArr30[c2] = 1.0f;
                ObjectAnimator ofFloat54 = ObjectAnimator.ofFloat(ep0Var10, (Property<ep0, Float>) property4, fArr30);
                ep0 ep0Var11 = this.m0;
                float[] fArr31 = new float[i2];
                fArr31[c2] = 1.0f;
                ObjectAnimator ofFloat55 = ObjectAnimator.ofFloat(ep0Var11, (Property<ep0, Float>) property3, fArr31);
                ep0 ep0Var12 = this.m0;
                float[] fArr32 = new float[i2];
                fArr32[c2] = 1.0f;
                ObjectAnimator ofFloat56 = ObjectAnimator.ofFloat(ep0Var12, (Property<ep0, Float>) property2, fArr32);
                Animator[] animatorArr20 = new Animator[3];
                animatorArr20[c2] = ofFloat54;
                animatorArr20[i2] = ofFloat55;
                animatorArr20[2] = ofFloat56;
                animatorSet21.playTogether(animatorArr20);
            } else {
                f = 1.0f;
            }
            cx1 cx1Var10 = this.c1;
            if (cx1Var10 != null) {
                cx1Var10.setScaleX(f);
                this.c1.setScaleY(f);
                i3 = 1;
                this.i3.playTogether(ObjectAnimator.ofFloat(this.a1, (Property<a, Float>) property2, f));
                this.c1.j(this.d1 ? jz1Var2 : jz1Var3, true);
            } else {
                i3 = 1;
            }
            if (this.y2 != null) {
                AnimatorSet animatorSet22 = this.i3;
                ValueAnimator n4 = n(0.0f);
                fx1 fx1Var4 = this.y2;
                float[] fArr33 = new float[i3];
                fArr33[0] = 1.0f;
                ObjectAnimator ofFloat57 = ObjectAnimator.ofFloat(fx1Var4, (Property<fx1, Float>) property2, fArr33);
                Animator[] animatorArr21 = new Animator[2];
                animatorArr21[0] = n4;
                animatorArr21[i3] = ofFloat57;
                animatorSet22.playTogether(animatorArr21);
            }
            if (this.e2 != null) {
                ViewPropertyAnimator viewPropertyAnimator5 = this.f2;
                if (viewPropertyAnimator5 != null) {
                    viewPropertyAnimator5.cancel();
                    this.f2 = null;
                }
                x1();
                z3 = true;
                r7 = 0;
                this.i3.playTogether(ObjectAnimator.ofFloat(this.e2, this.Q4, 0.0f), ObjectAnimator.ofFloat(this.e2, this.O4, O2() ? 0.0f : 1.0f));
                this.i3.playTogether(y());
                AnimatorSet animatorSet23 = this.i3;
                yw1 yw1Var9 = this.g2;
                this.k2 = 1.0f;
                animatorSet23.playTogether(ObjectAnimator.ofFloat(yw1Var9, (Property<yw1, Float>) property2, 1.0f), ObjectAnimator.ofFloat(this.g2, (Property<yw1, Float>) property3, 1.0f), ObjectAnimator.ofFloat(this.g2, (Property<yw1, Float>) property4, 1.0f));
            } else {
                r7 = 0;
                z3 = true;
            }
            ?? r0 = this.J7;
            if (r0 != 0) {
                r0.e(r7, r7, z3);
            }
            this.Z2 = z3;
            Y0();
            this.i3.setDuration(150L);
            this.i3.addListener(new j(this, i));
            this.i3.start();
            hz1Var = this.Z0;
            if (hz1Var != null) {
            }
        }
        this.O3.a();
        H2();
        this.m7 = i;
        t0();
        if (this.l1) {
            z2(this.l7);
        }
    }

    public final boolean E() {
        wx1 wx1Var;
        Editable text;
        cv1 cv1Var = this.E3;
        if (cv1Var == null || cv1Var.x() || this.k6) {
            return false;
        }
        on3 on3Var = this.j1;
        if (on3Var == null || !on3Var.q()) {
            return this.s2 ? this.t2 != null : (this.Q3 != null || (wx1Var = this.F0) == null || (text = wx1Var.getText()) == null || TextUtils.isEmpty(text.toString().trim())) ? false : true;
        }
        return false;
    }

    public final wrc E0() {
        wrc wrcVar = this.r1;
        if (wrcVar != null) {
            return wrcVar;
        }
        wrc wrcVar2 = new wrc(getContext(), new c(this));
        this.r1 = wrcVar2;
        return wrcVar2;
    }

    /* JADX WARN: Code restructure failed: missing block: B:35:0x006e, code lost:
    
        if (r7 == false) goto L37;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public boolean E1() {
        ec b;
        on3 on3Var = this.j1;
        byte b2 = 0;
        if (on3Var != null && on3Var.r == 4) {
            return false;
        }
        boolean z = this.C6;
        cv1 cv1Var = this.E3;
        if (!z) {
            if (this.B6) {
                return true;
            }
            if (this.F0 != null && this.O2 == null && !this.s2 && !c() && ((cv1Var == null || !cv1Var.x()) && (b = fc.b(this.R, l())) != null)) {
                Editable text = this.F0.getText();
                String obj = text == null ? "" : text.toString();
                if (!TextUtils.isEmpty(obj.trim()) && !obj.trim().startsWith("/")) {
                    String str = this.P6;
                    if (str != null) {
                        boolean equals = str.equals(obj);
                        this.P6 = null;
                    }
                    q2();
                    this.B6 = true;
                    dc dcVar = this.y6;
                    if (dcVar != null) {
                        if (!dcVar.d) {
                            dcVar.d = true;
                            dcVar.d();
                        }
                        this.y6.e(true);
                    }
                    SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder(text);
                    int i = this.R;
                    byte b3 = 8;
                    af2 af2Var = new af2(this, obj, b3);
                    TLRPC.TL_textWithEntities tL_textWithEntities = new TLRPC.TL_textWithEntities();
                    CharSequence[] charSequenceArr = {spannableStringBuilder};
                    tL_textWithEntities.entities = qu6.d0(i).Y(charSequenceArr, true, true);
                    CharSequence charSequence = charSequenceArr[0];
                    tL_textWithEntities.text = charSequence != null ? charSequence.toString() : "";
                    TLRPC.TL_messages_composeMessageWithAI tL_messages_composeMessageWithAI = new TLRPC.TL_messages_composeMessageWithAI();
                    tL_messages_composeMessageWithAI.text = tL_textWithEntities;
                    tL_messages_composeMessageWithAI.proofread = b.a;
                    tL_messages_composeMessageWithAI.emojify = b.b;
                    tL_messages_composeMessageWithAI.translate_to_lang = b.c;
                    TL_aicompose.InputAiComposeTone inputAiComposeTone = b.d;
                    if (!(inputAiComposeTone instanceof TL_aicompose.inputAiComposeToneSingleUse)) {
                        inputAiComposeTone = fc.d(inputAiComposeTone);
                    }
                    tL_messages_composeMessageWithAI.tone = inputAiComposeTone;
                    this.A6 = ConnectionsManager.getInstance(i).sendRequestTyped(tL_messages_composeMessageWithAI, new ic(b2), new c(af2Var, b3));
                    return true;
                }
            }
        }
        boolean z2 = this.s2;
        trb trbVar = this.K4;
        if (z2 && !wec.h(this.R).p()) {
            nk9.q0(trbVar, getContext(), new iw1(this, (byte) 15), new iw1(this, (byte) 16));
            return true;
        }
        if (!c()) {
            return F1(true, 0, 0, 0L, true);
        }
        jj.J(this.D3, cv1Var.a(), new hx1(this, (byte) 3), trbVar);
        return true;
    }

    public final void E2() {
        int J0 = J0(xrb.ag);
        int J02 = J0(xrb.Je);
        int J03 = J0(xrb.Vf);
        s59 s59Var = this.h1;
        if (s59Var != null) {
            s59Var.h(J0, "Cup Red");
            this.h1.h(J0, "Box Red");
            this.h1.h(J03, "Cup Grey");
            this.h1.h(J03, "Box Grey");
            this.h1.h(J03, "Box_Grey 2");
            this.h1.h(J03, "Line 1");
            this.h1.h(J03, "Line 2");
            this.h1.h(J03, "Line 3");
            this.h1.h(J02, "Line 1 Dup");
            this.h1.h(J02, "Line 2 Dup");
            this.h1.h(J02, "Line 3 Dup");
        }
    }

    public final void F() {
        b6 b6Var = this.e1;
        if (b6Var != null) {
            b6Var.setVisibility(8);
        }
        RecordCircle recordCircle = this.C2;
        if (recordCircle != null) {
            recordCircle.setVisibility(8);
        }
        this.i3 = null;
        Y0();
        if (this.e2 != null) {
            this.y = 0.0f;
            s2();
        }
        SlideTextView slideTextView = this.Z1;
        if (slideTextView != null) {
            slideTextView.setCancelToProgress(0.0f);
        }
        this.O3.a();
        I2(true);
    }

    /*  JADX ERROR: JadxRuntimeException in pass: IfRegionVisitor
        jadx.core.utils.exceptions.JadxRuntimeException: Can't remove SSA var: r11v37 org.telegram.ui.Components.ChatActivityEnterView, still in use, count: 2, list:
          (r11v37 org.telegram.ui.Components.ChatActivityEnterView) from 0x00ee: INVOKE 
          (r11v37 org.telegram.ui.Components.ChatActivityEnterView)
          (wrap:wv1:0x00ea: CONSTRUCTOR 
          (r37v0 'this' org.telegram.ui.Components.ChatActivityEnterView A[IMMUTABLE_TYPE, THIS])
          (r38v0 boolean)
          (r39v0 int)
          (r40v0 int)
          (r41v0 long)
         A[MD:(org.telegram.ui.Components.ChatActivityEnterView, boolean, int, int, long):void (m), WRAPPED] (LINE:235) call: wv1.<init>(org.telegram.ui.Components.ChatActivityEnterView, boolean, int, int, long):void type: CONSTRUCTOR)
         VIRTUAL call: org.telegram.ui.Components.ChatActivityEnterView.g2(java.lang.Runnable):boolean A[MD:(java.lang.Runnable):boolean (m), WRAPPED] (LINE:239)
          (r11v37 org.telegram.ui.Components.ChatActivityEnterView) from 0x00f7: PHI (r11v1 org.telegram.ui.Components.ChatActivityEnterView) = (r11v0 org.telegram.ui.Components.ChatActivityEnterView), (r11v37 org.telegram.ui.Components.ChatActivityEnterView) binds: [B:343:0x00f6, B:60:0x00f2] A[DONT_GENERATE, DONT_INLINE]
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
    /* JADX WARN: Removed duplicated region for block: B:241:0x0548  */
    /* JADX WARN: Removed duplicated region for block: B:257:0x05d1  */
    /* JADX WARN: Removed duplicated region for block: B:263:0x0653 A[LOOP:1: B:202:0x0404->B:263:0x0653, LOOP_END] */
    /* JADX WARN: Removed duplicated region for block: B:264:0x0606 A[EDGE_INSN: B:264:0x0606->B:265:0x0606 BREAK  A[LOOP:1: B:202:0x0404->B:263:0x0653], SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:282:0x059d  */
    /* JADX WARN: Removed duplicated region for block: B:283:0x05a3  */
    /* JADX WARN: Removed duplicated region for block: B:303:0x054d  */
    /* JADX WARN: Type inference failed for: r0v0 */
    /* JADX WARN: Type inference failed for: r0v1 */
    /* JADX WARN: Type inference failed for: r0v68 */
    /* JADX WARN: Type inference failed for: r16v0 */
    /* JADX WARN: Type inference failed for: r16v1 */
    /* JADX WARN: Type inference failed for: r16v2 */
    /* JADX WARN: Type inference failed for: r28v0 */
    /* JADX WARN: Type inference failed for: r28v1 */
    /* JADX WARN: Type inference failed for: r28v2 */
    /* JADX WARN: Type inference failed for: r3v15 */
    /* JADX WARN: Type inference failed for: r3v40 */
    /* JADX WARN: Type inference failed for: r3v41 */
    /* JADX WARN: Type inference failed for: r3v8 */
    /* JADX WARN: Type inference failed for: r3v9, types: [a77, org.telegram.tgnet.TLRPC$WebPage] */
    /* JADX WARN: Type inference failed for: r5v2 */
    /* JADX WARN: Type inference failed for: r5v8 */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public boolean F1(final boolean r38, final int r39, final int r40, long r41, boolean r43) {
        /*
            Method dump skipped, instructions count: 1666
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: org.telegram.ui.Components.ChatActivityEnterView.F1(boolean, int, int, long, boolean):boolean");
    }

    public final void F2() {
        on9 on9Var = this.r2;
        if (on9Var != null) {
            boolean z = this.s2;
            boolean z2 = this.t2 != null && this.O2 == null;
            this.s2 = z2;
            ex1 ex1Var = this.K0;
            ImageView imageView = this.S0;
            ww1 ww1Var = this.R0;
            if (z2) {
                on9Var.setResourcesProvider(this.K4);
                this.r2.set(this.t2);
                this.r2.setVisibility(0);
                wx1 wx1Var = this.F0;
                if (wx1Var != null) {
                    wx1Var.setVisibility(8);
                }
                ww1Var.setVisibility(8);
                imageView.setVisibility(0);
                ex1Var.setLocked(!wec.h(this.R).p());
            } else {
                on9Var.setVisibility(8);
                wx1 wx1Var2 = this.F0;
                if (wx1Var2 != null) {
                    wx1Var2.setVisibility(0);
                }
                ww1Var.setVisibility(0);
                imageView.setVisibility(8);
                ex1Var.setLocked(false);
            }
            w2();
            if (z != this.s2) {
                P(true);
            }
        }
    }

    public final void G() {
        if (this.T2 && this.d1) {
            this.O3.H1(5, 0, this.P ? Integer.MAX_VALUE : 0, this.o7, 0L, true);
            this.o7 = 0L;
            this.K0.setEffect(0L);
        } else {
            this.O3.z0(0);
            MediaController.z().F0(0, 0, false, false);
        }
        this.u3 = false;
        D2(2, true);
    }

    public final ha2 G0() {
        for (ViewParent parent = getParent(); parent != null; parent = parent.getParent()) {
            if (parent instanceof ha2) {
                return (ha2) parent;
            }
        }
        return null;
    }

    public final void G1(boolean z, boolean z2, boolean z3) {
        if ((this.y3 != z || this.z3 != z2) && this.V0 != null) {
            if (this.X0 && !z3) {
                this.v4 = true;
                N0(false);
            } else if (z3) {
                p1();
            }
        }
        this.x3 = true;
        this.y3 = z;
        this.z3 = z2;
        py1 py1Var = this.V0;
        if (py1Var != null) {
            py1Var.H(true, z, z2, true);
        }
        O1(false, !this.Y2);
    }

    public final void G2(boolean z) {
        boolean z2;
        TLRPC.TL_chatAdminRights tL_chatAdminRights;
        boolean y = ig3.y(this.F3);
        ImageView imageView = this.x2;
        if (y) {
            TLRPC.Chat M0 = ef7.s1(this.S.a).M0(Long.valueOf(-this.F3));
            this.V2 = ef7.s1(this.R).X3.getBoolean("silent_" + this.F3, false);
            z2 = gd2.T(M0) && (M0.creator || ((tL_chatAdminRights = M0.admin_rights) != null && tL_chatAdminRights.post_messages)) && !M0.megagroup;
            this.W2 = z2;
            if (imageView != null) {
                n43 n43Var = this.f0;
                if (n43Var == null) {
                    n43Var = new n43(getContext(), R.drawable.input_notify_on, xrb.Nl);
                    this.f0 = n43Var;
                }
                n43Var.a(this.V2, false);
                imageView.setImageDrawable(this.f0);
            } else {
                z2 = false;
            }
            lsb lsbVar = this.e2;
            if (lsbVar != null) {
                z2(lsbVar.getVisibility() == 0 ? 1 : 0);
            }
        } else {
            z2 = false;
        }
        boolean z3 = (this.O3 == null || c() || !this.O3.e0()) ? false : true;
        boolean z4 = (!z3 || this.A2 || this.u3) ? false : true;
        if (z4) {
            h0();
        }
        fx1 fx1Var = this.y2;
        if (fx1Var != null) {
            if ((fx1Var.getTag() != null && z4) || (this.y2.getTag() == null && !z4)) {
                if (imageView != null) {
                    int i = (z3 || !z2 || this.y2.getVisibility() == 0) ? 8 : 0;
                    if (i != imageView.getVisibility()) {
                        imageView.setVisibility(i);
                        return;
                    }
                    return;
                }
                return;
            }
            this.y2.setTag(z4 ? 1 : null);
        } else if (imageView != null) {
            int i2 = (z3 || !z2) ? 8 : 0;
            if (i2 != imageView.getVisibility()) {
                imageView.setVisibility(i2);
            }
        }
        AnimatorSet animatorSet = this.B2;
        if (animatorSet != null) {
            animatorSet.cancel();
            this.B2 = null;
        }
        if (z && !z2) {
            fx1 fx1Var2 = this.y2;
            if (fx1Var2 != null) {
                if (z4) {
                    fx1Var2.setVisibility(0);
                }
                this.y2.setPivotX(hl.M(24.0f));
                AnimatorSet animatorSet2 = new AnimatorSet();
                this.B2 = animatorSet2;
                animatorSet2.playTogether(ObjectAnimator.ofFloat(this.y2, (Property<fx1, Float>) View.ALPHA, z4 ? 1.0f : 0.0f), ObjectAnimator.ofFloat(this.y2, (Property<fx1, Float>) View.SCALE_X, z4 ? 1.0f : 0.1f), ObjectAnimator.ofFloat(this.y2, (Property<fx1, Float>) View.SCALE_Y, z4 ? 1.0f : 0.1f));
                this.B2.setDuration(180L);
                this.B2.addListener(new rw1(this, z4, (byte) 4));
                this.B2.start();
                return;
            }
            return;
        }
        fx1 fx1Var3 = this.y2;
        if (fx1Var3 == null) {
            if (imageView != null) {
                imageView.setVisibility(z2 ? 0 : 8);
                return;
            }
            return;
        }
        fx1Var3.setVisibility(z4 ? 0 : 8);
        this.y2.setAlpha(z4 ? 1.0f : 0.0f);
        this.y2.setScaleX(z4 ? 1.0f : 0.1f);
        this.y2.setScaleY(z4 ? 1.0f : 0.1f);
        if (imageView != null) {
            imageView.setVisibility((!z2 || this.y2.getVisibility() == 0) ? 8 : 0);
        }
        this.y2.setTranslationX(0.0f);
    }

    public final void H() {
        yw1 yw1Var;
        cv1 cv1Var;
        if (this.M != null || (yw1Var = this.z2) == null || yw1Var.getRight() == 0 || (cv1Var = this.E3) == null || !pj0.d(cv1Var.t8)) {
            return;
        }
        if (ef7.s1(this.R).Y3.getBoolean(Calendar.getInstance().get(1) + "bdayhint_" + cv1Var.a(), true)) {
            ef7.s1(this.R).Y3.edit().putBoolean(Calendar.getInstance().get(1) + "bdayhint_" + cv1Var.a(), false).apply();
            ni5 ni5Var = new ni5(getContext(), 3);
            this.M = ni5Var;
            ni5Var.r(13.0f);
            setHintGlass(this.M);
            this.M.q(true);
            H1();
            this.M.setPadding(hl.M(12.0f), 0, hl.M(12.0f), 0);
            this.M.p(1.0f, -((getWidth() - hl.M(12.0f)) - ((this.z2.getMeasuredWidth() / 2.0f) + (this.z2.getX() + (this.e2.getX() + this.n2.getX())))));
            addView(this.M, rwe.d(-1, 200.0f, 48, 0.0f, -192.0f, 0.0f, 0.0f));
            ni5 ni5Var2 = this.M;
            ni5Var2.r0 = new iw1(this, (byte) 24);
            ni5Var2.d = 8000L;
            ni5Var2.w();
        }
    }

    public final long H0() {
        if (this.F1 <= 0) {
            return 250L;
        }
        long uptimeMillis = SystemClock.uptimeMillis();
        long j = this.F1;
        if (uptimeMillis < j) {
            return Math.max(16L, j - SystemClock.uptimeMillis());
        }
        return 250L;
    }

    public final void H1() {
        ni5 ni5Var = this.M;
        if (ni5Var == null) {
            return;
        }
        ni5Var.u(bw3.o(hl.T2(xd6.a0(null, null, 2131743409, jfc.k(this.E3.i(), true))), this.M.getTextPaint().getFontMetricsInt(), 20, new pv1(this, (byte) 10)));
        ni5 ni5Var2 = this.M;
        ni5Var2.h = ni5.a(ni5Var2.getText(), this.M.getTextPaint());
    }

    public final void H2() {
        I2(true);
    }

    public final void I() {
        wx1 wx1Var = this.F0;
        boolean z = ((wx1Var != null && !TextUtils.isEmpty(wx1Var.getText())) || this.o3 || this.Z3 || U0()) ? false : true;
        if (z) {
            W();
        }
        ep0 ep0Var = this.m0;
        if (ep0Var != null) {
            boolean z2 = ep0Var.f;
            if (z2 != z) {
                ep0Var.f = z;
                ep0Var.requestLayout();
                ep0Var.invalidate();
            }
            if (z2 != this.m0.f) {
                ww1 ww1Var = this.R0;
                Float valueOf = Float.valueOf(ww1Var.getX());
                HashMap hashMap = this.C0;
                hashMap.put(ww1Var, valueOf);
                wx1 wx1Var2 = this.F0;
                if (wx1Var2 != null) {
                    hashMap.put(wx1Var2, Float.valueOf(wx1Var2.getX()));
                }
            }
        }
    }

    public final boolean I0(float[] fArr) {
        ex1 ex1Var = this.K0;
        if (ex1Var != null && ex1Var.p0) {
            int[] iArr = new int[2];
            ex1Var.getLocationInWindow(iArr);
            iArr[0] = iArr[0] - Math.round(ex1Var.getTranslationX());
            iArr[1] = iArr[1] - Math.round(ex1Var.getTranslationY());
            View rootView = ex1Var.getRootView();
            if (rootView == null || rootView.getWidth() <= 0 || ((iArr[0] + ex1Var.k0) - ex1Var.m0 <= rootView.getWidth() && iArr[0] + ex1Var.k0 + ex1Var.m0 >= 0.0f)) {
                fArr[0] = iArr[0] + ex1Var.k0;
                fArr[1] = iArr[1] + ex1Var.l0;
                fArr[2] = ex1Var.m0;
                fArr[3] = r4 + ex1Var.n0;
                fArr[4] = r0 + ex1Var.o0;
                return true;
            }
        }
        return false;
    }

    public final void I1(ik6 ik6Var, boolean z) {
        this.A7 = ik6Var;
        if (ik6Var.m() == 1 && ((TL_bots.BotInfo) ik6Var.n(0)).user_id == this.F3) {
            TL_bots.BotInfo botInfo = (TL_bots.BotInfo) ik6Var.n(0);
            TL_bots.BotMenuButton botMenuButton = botInfo.menu_button;
            if (botMenuButton instanceof TL_bots.TL_botMenuButton) {
                TL_bots.TL_botMenuButton tL_botMenuButton = (TL_bots.TL_botMenuButton) botMenuButton;
                this.j0 = tL_botMenuButton.text;
                this.k0 = tL_botMenuButton.url;
                this.U7 = 3;
            } else if (botInfo.commands.isEmpty()) {
                this.U7 = 1;
            } else {
                this.U7 = 2;
            }
        } else {
            this.U7 = 1;
        }
        dp0 dp0Var = this.o0;
        if (dp0Var != null) {
            dp0Var.E(ik6Var);
        }
        t2(z);
        M(z);
    }

    public void I2(boolean z) {
        J2(false, z);
    }

    public final void J() {
        cv1 cv1Var = this.E3;
        if (cv1Var == null) {
            return;
        }
        C2(cv1Var.e, cv1Var.t8);
    }

    public final int J0(int i) {
        if (i == xrb.Uf) {
            i = xrb.Pe;
        }
        trb trbVar = this.K4;
        return trbVar != null ? trbVar.h(i) : xrb.w0(null, i, false);
    }

    public final void J1(int i, boolean z, boolean z2) {
        this.d3 = i;
        if (this.e3 == z) {
            return;
        }
        this.e3 = z;
        t2(z2);
    }

    public final void J2(boolean z, boolean z2) {
        TLRPC.Chat chat;
        TLRPC.Peer peer;
        float f;
        float f2;
        float f3;
        wx1 wx1Var;
        vba vbaVar;
        vba vbaVar2;
        uw1 uw1Var;
        if (this.O3 != null) {
            c0();
            if (this.T7) {
                peer = this.O3.l();
                chat = null;
            } else {
                TLRPC.Chat M0 = ef7.s1(this.R).M0(Long.valueOf(-this.F3));
                TLRPC.ChatFull N0 = ef7.s1(this.R).N0(-this.F3);
                TLRPC.Peer peer2 = N0 != null ? N0.default_send_as : null;
                chat = M0;
                peer = peer2;
            }
            if (peer == null && this.O3.y() != null && !this.O3.y().peers.isEmpty()) {
                peer = this.O3.y().peers.get(0).peer;
            }
            cv1 cv1Var = this.E3;
            boolean z3 = (z || peer == null || (this.O3.y() != null && this.O3.y().peers.size() <= 1) || T0() || X0() || (((uw1Var = this.f1) != null && uw1Var.getVisibility() == 0) || ((!this.T7 && ((gd2.V(chat) && !gd2.k(chat)) || gd2.p0(chat))) || (cv1Var != null && cv1Var.g4 == 9)))) ? false : true;
            if (z3) {
                i0();
            }
            if (peer != null) {
                long j = peer.channel_id;
                int i = this.R;
                if (j != 0) {
                    TLRPC.Chat M02 = ef7.s1(i).M0(Long.valueOf(peer.channel_id));
                    if (M02 != null && (vbaVar2 = this.q0) != null) {
                        vbaVar2.setAvatar(M02);
                        this.q0.setContentDescription(xd6.a0(null, null, 2131754771, M02.title));
                    }
                } else {
                    TLRPC.User X1 = ef7.s1(i).X1(Long.valueOf(peer.user_id));
                    if (X1 != null && (vbaVar = this.q0) != null) {
                        vbaVar.setAvatar(X1);
                        this.q0.setContentDescription(xd6.a0(null, null, 2131754771, wv2.m(0, X1.first_name, X1.last_name)));
                    }
                }
            }
            vba vbaVar3 = this.q0;
            boolean z4 = vbaVar3 != null && vbaVar3.getVisibility() == 0;
            int M = hl.M(2.0f);
            float f4 = 1.0f;
            if (z3) {
                f = 0.0f;
            } else {
                f = 1.0f;
                f4 = 0.0f;
            }
            vba vbaVar4 = this.q0;
            if (vbaVar4 != null) {
                ViewGroup.MarginLayoutParams marginLayoutParams = (ViewGroup.MarginLayoutParams) vbaVar4.getLayoutParams();
                vba vbaVar5 = this.q0;
                if (z3) {
                    f3 = ((-vbaVar5.getLayoutParams().width) - marginLayoutParams.leftMargin) - M;
                    f2 = 0.0f;
                } else {
                    f2 = ((-vbaVar5.getLayoutParams().width) - marginLayoutParams.leftMargin) - M;
                    f3 = 0.0f;
                }
            } else {
                f2 = 0.0f;
                f3 = 0.0f;
            }
            if (z4 != z3) {
                vba vbaVar6 = this.q0;
                ValueAnimator valueAnimator = vbaVar6 == null ? null : (ValueAnimator) vbaVar6.getTag();
                if (valueAnimator != null) {
                    valueAnimator.cancel();
                    this.q0.setTag(null);
                }
                ww1 ww1Var = this.R0;
                if (!z3 && this.q0 != null && k0() && this.u3 && (wx1Var = this.F0) != null && z2) {
                    float translationX = this.F0.getTranslationX() + wx1Var.getLeft();
                    float translationX2 = ww1Var.getTranslationX() + ww1Var.getLeft();
                    this.q0.setVisibility(8);
                    this.q0.setTranslationX(0.0f);
                    this.q0.setAlpha(0.0f);
                    wx1 wx1Var2 = this.F0;
                    wx1Var2.getViewTreeObserver().addOnPreDrawListener(new ky1(this, wx1Var2, translationX, translationX2));
                    return;
                }
                if ((this.T7 || (cv1Var != null && cv1Var.Z6() == 0 && cv1Var.g6)) && z2) {
                    ValueAnimator duration = ValueAnimator.ofFloat(0.0f, 1.0f).setDuration(150L);
                    vba vbaVar7 = this.q0;
                    if (vbaVar7 != null) {
                        vbaVar7.setTranslationX(f3);
                    }
                    this.H = f3;
                    B2();
                    float f5 = f2;
                    float f6 = f4;
                    float f7 = f3;
                    duration.addUpdateListener(new am(this, f7, f5, f, f6, (byte) 2));
                    duration.addListener(new ly1(this, z3, f, f7, f6, f5));
                    duration.start();
                    vba vbaVar8 = this.q0;
                    if (vbaVar8 != null) {
                        vbaVar8.setTag(duration);
                        return;
                    }
                    return;
                }
                float f8 = f4;
                boolean z5 = z3;
                float f9 = f2;
                if (z5) {
                    i0();
                }
                vba vbaVar9 = this.q0;
                if (vbaVar9 != null) {
                    vbaVar9.setVisibility(z5 ? 0 : 8);
                    this.q0.setTranslationX(f9);
                }
                float f10 = z5 ? f9 : 0.0f;
                ww1Var.setTranslationX(f10);
                this.H = f10;
                B2();
                vba vbaVar10 = this.q0;
                if (vbaVar10 != null) {
                    vbaVar10.setAlpha(f8);
                    this.q0.setTag(null);
                }
            }
        }
    }

    @Override // qqa
    public final void K(int i, boolean z) {
        a77 a77Var;
        wx1 wx1Var;
        TLRPC.TL_replyKeyboardMarkup tL_replyKeyboardMarkup;
        boolean z2;
        int i2;
        int i3;
        g7d g7dVar;
        boolean z3 = false;
        if (this.G2 != 0) {
            this.A3 = i;
            this.B3 = z;
            this.o3 = i > 0;
            I();
            return;
        }
        if (i > hl.M(50.0f) && this.o3 && !hl.E) {
            if (z) {
                this.n3 = i;
                ef7.d1().edit().putInt("kbd_height_land3", this.n3).commit();
            } else {
                this.m3 = i;
                ef7.d1().edit().putInt("kbd_height", this.m3).commit();
            }
        }
        if (this.o3 && this.X0 && this.V0 == null) {
            this.X0 = false;
        }
        boolean U0 = U0();
        rqa rqaVar = this.b2;
        cv1 cv1Var = this.E3;
        if (U0) {
            int i4 = z ? this.n3 : this.m3;
            if (cv1Var != null && cv1Var.getParentLayout() != null) {
                i4 -= ((ActionBarLayout) cv1Var.getParentLayout()).u(false);
            }
            if (this.U2 == 1) {
                my1 my1Var = this.w2;
                if (!my1Var.f) {
                    i4 = Math.min(my1Var.getKeyboardHeight(), i4);
                }
            }
            int i5 = this.U2;
            View view = i5 == 0 ? this.V0 : i5 == 1 ? this.w2 : null;
            my1 my1Var2 = this.w2;
            if (my1Var2 != null) {
                my1Var2.setPanelHeight(i4);
                g7d g7dVar2 = this.I7;
                if (g7dVar2 != null && i4 > 0 && this.U2 == 1) {
                    ((k7d) g7dVar2).h(i4);
                }
            }
            if (view != null) {
                FrameLayout.LayoutParams layoutParams = (FrameLayout.LayoutParams) view.getLayoutParams();
                if (!this.p4 && !this.o4 && (((i2 = layoutParams.width) != (i3 = hl.q.x) || layoutParams.height != i4) && ((g7dVar = this.I7) == null || i2 != -1 || layoutParams.height != -1))) {
                    if (g7dVar == null) {
                        layoutParams.width = i3;
                        layoutParams.height = i4;
                        view.setLayoutParams(layoutParams);
                    }
                    if (rqaVar != null) {
                        int i6 = this.p3;
                        this.p3 = layoutParams.height;
                        rqaVar.requestLayout();
                        l1();
                        if (this.X2 && !this.o3 && i6 != this.p3 && u1()) {
                            AnimatorSet animatorSet = new AnimatorSet();
                            this.W0 = animatorSet;
                            if (this.I7 != null) {
                                animatorSet.playTogether(ValueAnimator.ofFloat(this.p3 - i6, 0.0f));
                            } else {
                                animatorSet.playTogether(ObjectAnimator.ofFloat(view, (Property<View, Float>) View.TRANSLATION_Y, this.p3 - i6, 0.0f));
                            }
                            this.W0.setInterpolator(hb.w);
                            this.W0.setDuration(250L);
                            this.W0.addListener(new sw1(this, z3 ? 1 : 0));
                            hl.e3(this.M4, 50L);
                            this.z4.d();
                            requestLayout();
                        }
                    }
                }
            }
        }
        if (this.A3 == i && this.B3 == z) {
            l1();
            return;
        }
        this.A3 = i;
        this.B3 = z;
        boolean z4 = this.o3;
        this.o3 = i > 0;
        I();
        if (this.o3 && U0() && this.q4 == null) {
            i2(0, this.U2, true, true);
        } else if (!this.o3 && !U0() && (a77Var = this.b3) != null && this.I3 != a77Var && !K0() && !z() && !org.telegram.ui.ActionBar.e.hasSheets(cv1Var) && (((wx1Var = this.F0) == null || TextUtils.isEmpty(wx1Var.getText())) && (tL_replyKeyboardMarkup = this.c3) != null && !tL_replyKeyboardMarkup.rows.isEmpty())) {
            hb hbVar = rqaVar.I;
            if (hbVar.f) {
                hbVar.j();
            } else {
                hbVar.v = true;
            }
            i2(1, 1, false, true);
        }
        if (this.p3 != 0 && !(z2 = this.o3) && z2 != z4 && !U0()) {
            this.p3 = 0;
            rqaVar.requestLayout();
        }
        if (this.o3 && this.Z3) {
            this.Z3 = false;
            if (this.e4) {
                this.e4 = false;
                this.w2.setButtons(this.c3);
            }
            hl.r(this.g4);
        }
        l1();
    }

    public final boolean K0() {
        return this.U7 == 3;
    }

    /* JADX WARN: Code restructure failed: missing block: B:32:0x0098, code lost:
    
        if (r7.getInt("answered_" + getTopicKeyString(), 0) != r5.e1()) goto L37;
     */
    /* JADX WARN: Code restructure failed: missing block: B:33:0x00bc, code lost:
    
        r5 = false;
     */
    /* JADX WARN: Code restructure failed: missing block: B:50:0x00ba, code lost:
    
        if (r7.getInt("closed_botkeyboard_" + getTopicKeyString(), 0) == r5.e1()) goto L41;
     */
    /* JADX WARN: Removed duplicated region for block: B:23:0x005b  */
    /* JADX WARN: Removed duplicated region for block: B:26:0x0068  */
    /* JADX WARN: Removed duplicated region for block: B:52:0x00df  */
    /* JADX WARN: Removed duplicated region for block: B:59:0x005e  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void K1(a77 a77Var, boolean z, boolean z2) {
        TLRPC.TL_replyKeyboardMarkup tL_replyKeyboardMarkup;
        wx1 wx1Var;
        a77 a77Var2 = this.I3;
        if (a77Var2 != null && a77Var2 == this.b3 && a77Var2 != a77Var) {
            this.L3 = a77Var;
            return;
        }
        a77 a77Var3 = this.b3;
        if (a77Var3 != null) {
            if (a77Var3 == a77Var) {
                return;
            }
        } else if (a77Var == null) {
            return;
        }
        if (this.w2 == null) {
            my1 my1Var = new my1(this, this.D3, this.K4);
            this.w2 = my1Var;
            my1Var.setVisibility(8);
            this.Y0 = false;
            this.w2.setDelegate(new hw1(this));
            this.c2.addView(this.w2);
        }
        this.b3 = a77Var;
        if (a77Var != null) {
            TLRPC.ReplyMarkup replyMarkup = a77Var.k.reply_markup;
            if (replyMarkup instanceof TLRPC.TL_replyKeyboardMarkup) {
                tL_replyKeyboardMarkup = (TLRPC.TL_replyKeyboardMarkup) replyMarkup;
                this.c3 = tL_replyKeyboardMarkup;
                my1 my1Var2 = this.w2;
                Point point = hl.q;
                my1Var2.setPanelHeight(point.x <= point.y ? this.n3 : this.m3);
                if (this.c3 == null) {
                    SharedPreferences sharedPreferences = ef7.s1(this.R).Y3;
                    if (this.b3 != this.I3 && a77Var != null) {
                        if (this.c3.single_use) {
                        }
                        if (!this.c3.is_persistent) {
                        }
                    }
                    boolean z3 = true;
                    boolean z4 = z ? z3 : false;
                    this.w2.setButtons(this.c3);
                    if (z4 && (((wx1Var = this.F0) == null || wx1Var.length() == 0) && !U0())) {
                        i2(1, 1, true, true);
                    }
                } else if (U0() && this.U2 == 1) {
                    if (z2) {
                        this.e4 = true;
                        p1();
                    } else {
                        i2(0, 1, true, true);
                    }
                }
                t2(true);
            }
        }
        tL_replyKeyboardMarkup = null;
        this.c3 = tL_replyKeyboardMarkup;
        my1 my1Var22 = this.w2;
        Point point2 = hl.q;
        my1Var22.setPanelHeight(point2.x <= point2.y ? this.n3 : this.m3);
        if (this.c3 == null) {
        }
        t2(true);
    }

    public final void K2() {
        int b;
        long starsPrice = getStarsPrice();
        if (starsPrice > 0) {
            starsPrice *= getMessagesCount();
        }
        if (this.l5 != starsPrice) {
            View sendButtonInternal = getSendButtonInternal();
            this.l5 = starsPrice;
            View sendButtonInternal2 = getSendButtonInternal();
            if (sendButtonInternal != sendButtonInternal2) {
                sendButtonInternal2.setVisibility(sendButtonInternal.getVisibility());
                sendButtonInternal2.setAlpha(sendButtonInternal.getAlpha());
                sendButtonInternal2.setScaleX(sendButtonInternal.getScaleX());
                sendButtonInternal2.setScaleY(sendButtonInternal.getScaleY());
                sendButtonInternal.setVisibility(8);
            }
            this.K0.i(1, starsPrice, true);
            z2(this.l7);
        }
        if (this.T7) {
            Y();
            boolean v = v();
            int i = this.R;
            if (v) {
                int[] iArr = ef7.s1(i).U3;
                b = (iArr == null || iArr.length <= 2) ? 400 : iArr[2];
            } else {
                b = gi5.b(i, (int) starsPrice, 1);
            }
            if (this.d0 != b) {
                this.d0 = b;
                if (b > 0) {
                    int i2 = b - this.e0;
                    if (i2 <= (this.T7 ? 5 : 100)) {
                        if (i2 < -9999) {
                            i2 = -9999;
                        }
                        Y();
                        NumberTextView numberTextView = this.c0;
                        numberTextView.a(i2, numberTextView.getVisibility() == 0);
                        if (this.c0.getVisibility() != 0) {
                            this.c0.setVisibility(0);
                            this.c0.setAlpha(0.0f);
                            this.c0.setScaleX(0.5f);
                            this.c0.setScaleY(0.5f);
                        }
                        this.c0.animate().setListener(null).cancel();
                        this.c0.animate().alpha(1.0f).scaleX(1.0f).scaleY(1.0f).setDuration(100L).start();
                        this.c0.setTextColor(J0(i2 < 0 ? xrb.p7 : xrb.y6));
                        return;
                    }
                }
                NumberTextView numberTextView2 = this.c0;
                if (numberTextView2 != null) {
                    numberTextView2.animate().alpha(0.0f).scaleX(0.5f).scaleY(0.5f).setDuration(100L).setListener(new sw1(this, (byte) 3));
                }
            }
        }
    }

    public final void L() {
        trb trbVar;
        BlendMode blendMode;
        int i = Build.VERSION.SDK_INT;
        yw1 yw1Var = this.g2;
        ww1 ww1Var = this.R0;
        boolean z = false;
        if (i < 29 || ((trbVar = this.K4) == null ? !xrb.I.o() : !trbVar.a())) {
            if (this.r7) {
                this.r7 = false;
                T1(ww1Var, false, null);
                T1(yw1Var, false, null);
                T1(this.F0, false, null);
                return;
            }
            return;
        }
        if (this.p7 == null) {
            this.p7 = new Paint();
        }
        Paint paint = this.q7;
        if (paint == null) {
            paint = new Paint();
            this.q7 = paint;
        }
        Paint[] paintArr = {this.p7, paint};
        for (int i2 = 0; i2 < 2; i2++) {
            Paint paint2 = paintArr[i2];
            blendMode = BlendMode.PLUS;
            paint2.setBlendMode(blendMode);
            paint2.setColorFilter(new PorterDuffColorFilter(-1, PorterDuff.Mode.SRC_IN));
        }
        this.p7.setAlpha(lq7.I2);
        this.p7.setColorFilter(new PorterDuffColorFilter(fn2.f(0.2f, -1, J0(xrb.Pe) | (-16777216)), PorterDuff.Mode.SRC_IN));
        this.q7.setAlpha(lq7.T1);
        this.r7 = true;
        T1(ww1Var, true, this.p7);
        T1(yw1Var, true, this.p7);
        wx1 wx1Var = this.F0;
        if (wx1Var != null && wx1Var.length() == 0) {
            z = true;
        }
        T1(wx1Var, z, this.q7);
    }

    public final boolean L0() {
        wx1 wx1Var = this.F0;
        return wx1Var != null && wx1Var.length() > 0;
    }

    public final void L1(a77 a77Var, String str, boolean z, boolean z2) {
        wx1 wx1Var;
        iba b;
        String str2;
        if (str == null || getVisibility() != 0 || (wx1Var = this.F0) == null) {
            return;
        }
        r16 = null;
        TLRPC.User user = null;
        if (!z) {
            if (this.H0 > 0 && !c()) {
                az1 az1Var = this.O3;
                if (az1Var != null) {
                    fz1 fz1Var = this.G0;
                    az1Var.b1(fz1Var, ((xpa) fz1Var.c).getText(), true);
                    return;
                }
                return;
            }
            TLRPC.User X1 = (a77Var == null || !ig3.y(this.F3)) ? null : ef7.s1(this.S.a).X1(Long.valueOf(a77Var.k.from_id.user_id));
            if ((this.d3 != 1 || z2) && X1 != null && X1.bot && !str.contains("@")) {
                Locale locale = Locale.US;
                b = iba.b(uv6.o(str, "@", jfc.p(X1)), this.F3, this.I3, getThreadMessage(), null, false, null, null, null, true, 0, 0, null, false);
            } else {
                b = iba.b(str, this.F3, this.I3, getThreadMessage(), null, false, null, null, null, true, 0, 0, null, false);
            }
            cv1 cv1Var = this.E3;
            b.K = cv1Var != null ? cv1Var.W6() : null;
            b.O = this.o7;
            this.o7 = 0L;
            this.K0.setEffect(0L);
            t(b);
            kba.B(this.R).q0(b);
            return;
        }
        String obj = wx1Var.getText().toString();
        if (a77Var != null && ig3.y(this.F3)) {
            user = ef7.s1(this.S.a).X1(Long.valueOf(a77Var.k.from_id.user_id));
        }
        TLRPC.User user2 = user;
        if ((this.d3 != 1 || z2) && user2 != null && user2.bot && !str.contains("@")) {
            Locale locale2 = Locale.US;
            str2 = uv6.o(str, "@", jfc.p(user2)) + " " + obj.replaceFirst("^/[a-zA-Z@\\d_]{1,255}(\\s|$)", "");
        } else {
            StringBuilder l = b00.l(str, " ");
            l.append(obj.replaceFirst("^/[a-zA-Z@\\d_]{1,255}(\\s|$)", ""));
            str2 = l.toString();
        }
        this.G3 = true;
        this.F0.setText(str2);
        wx1 wx1Var2 = this.F0;
        wx1Var2.setSelection(wx1Var2.getText().length());
        this.G3 = false;
        az1 az1Var2 = this.O3;
        if (az1Var2 != null) {
            az1Var2.R0(this.F0.getText(), true, false);
        }
        if (this.o3 || this.U2 != -1) {
            return;
        }
        o1();
    }

    /* JADX WARN: Code restructure failed: missing block: B:12:0x0056, code lost:
    
        if (((java.lang.Integer) kba.B(r9.R).f.g(r9.F3, 0)).intValue() > 0) goto L15;
     */
    /* JADX WARN: Removed duplicated region for block: B:23:0x00a4 A[ADDED_TO_REGION] */
    /* JADX WARN: Removed duplicated region for block: B:30:0x00e0  */
    /* JADX WARN: Removed duplicated region for block: B:33:? A[RETURN, SYNTHETIC] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void L2() {
        int i;
        int currentTime = ConnectionsManager.getInstance(this.R).getCurrentTime();
        hl.r(this.I0);
        this.I0 = null;
        TLRPC.ChatFull chatFull = this.S2;
        if (chatFull != null && chatFull.slowmode_seconds != 0 && chatFull.slowmode_next_send_date <= currentTime) {
            boolean z = ((Integer) kba.B(this.R).h.g(this.F3, 0)).intValue() > 0;
            if (!z) {
            }
            if (!gd2.N(ef7.s1(this.S.a).M0(Long.valueOf(this.S2.id))) && !gd2.i0(this.S2)) {
                i = this.S2.slowmode_seconds;
                this.H0 = z ? ConnectionsManager.DEFAULT_DATACENTER_ID : 2147483646;
                if (this.H0 != 0 || i <= 0) {
                    this.H0 = 0;
                } else {
                    String i0 = hl.i0(Math.max(1, i), false);
                    fz1 fz1Var = this.G0;
                    ((xpa) fz1Var.c).l(i0, false);
                    fz1Var.invalidate();
                    az1 az1Var = this.O3;
                    if (az1Var != null) {
                        az1Var.b1(fz1Var, ((xpa) fz1Var.c).getText(), false);
                    }
                    pv1 pv1Var = new pv1(this, (byte) 29);
                    this.I0 = pv1Var;
                    hl.e3(pv1Var, 100L);
                }
                if (c()) {
                    P(true);
                    return;
                }
                return;
            }
            i = 0;
            if (this.H0 != 0) {
            }
            this.H0 = 0;
            if (c()) {
            }
        }
        int i2 = this.H0;
        if (i2 >= 2147483646) {
            if (this.S2 != null) {
                ef7.s1(this.S.a).e3(0, this.S2.id, true);
            }
            i = 0;
            if (this.H0 != 0) {
            }
            this.H0 = 0;
            if (c()) {
            }
        } else {
            i = i2 - currentTime;
            if (this.H0 != 0) {
            }
            this.H0 = 0;
            if (c()) {
            }
        }
    }

    public final void M(boolean z) {
        a77 a77Var;
        boolean z2 = this.F3 < 0 && this.L4 && this.O2 == null && (a54.g(this.R).e(getEditText() != null ? getEditText().toString() : null, this.A7) > 0 || ((a77Var = this.I3) != null && a77.c3(a77Var.k)));
        fm0 fm0Var = this.N7;
        boolean z3 = fm0Var.f != z2;
        fm0Var.a(z2, z);
        ex1 ex1Var = this.K0;
        if (ex1Var != null) {
            ex1Var.y = z2;
            ex1Var.invalidate();
        }
        if (z3) {
            P(z);
        }
    }

    public final void M0() {
        ni5 ni5Var = this.O;
        if (ni5Var != null) {
            ni5Var.f(true);
        }
        ni5 ni5Var2 = this.M;
        if (ni5Var2 != null) {
            ni5Var2.f(true);
        }
    }

    public final void M1(int i, long j) {
        boolean z;
        this.F3 = j;
        hl.d3(new iw1(this, (byte) 1));
        if (this.R != i) {
            this.z4.e();
            lq7 f = lq7.f(this.R);
            int i2 = lq7.l2;
            f.n(this, i2);
            lq7 f2 = lq7.f(this.R);
            int i3 = lq7.o2;
            f2.n(this, i3);
            lq7 f3 = lq7.f(this.R);
            int i4 = lq7.p2;
            f3.n(this, i4);
            lq7 f4 = lq7.f(this.R);
            int i5 = lq7.m2;
            f4.n(this, i5);
            lq7 f5 = lq7.f(this.R);
            int i6 = lq7.X5;
            f5.n(this, i6);
            lq7 f6 = lq7.f(this.R);
            int i7 = lq7.n2;
            f6.n(this, i7);
            lq7 f7 = lq7.f(this.R);
            int i8 = lq7.k2;
            f7.n(this, i8);
            lq7 f8 = lq7.f(this.R);
            int i9 = lq7.s;
            f8.n(this, i9);
            lq7 f9 = lq7.f(this.R);
            int i10 = lq7.r2;
            f9.n(this, i10);
            lq7 f10 = lq7.f(this.R);
            int i11 = lq7.t2;
            f10.n(this, i11);
            lq7 f11 = lq7.f(this.R);
            int i12 = lq7.e2;
            f11.n(this, i12);
            lq7 f12 = lq7.f(this.R);
            int i13 = lq7.z0;
            f12.n(this, i13);
            lq7 f13 = lq7.f(this.R);
            int i14 = lq7.K;
            f13.n(this, i14);
            lq7 f14 = lq7.f(this.R);
            int i15 = lq7.n1;
            f14.n(this, i15);
            lq7 f15 = lq7.f(this.R);
            int i16 = lq7.s2;
            f15.n(this, i16);
            lq7 f16 = lq7.f(this.R);
            int i17 = lq7.S2;
            f16.n(this, i17);
            lq7 f17 = lq7.f(this.R);
            int i18 = lq7.Z2;
            f17.n(this, i18);
            lq7 f18 = lq7.f(this.R);
            int i19 = lq7.i5;
            f18.n(this, i19);
            lq7 f19 = lq7.f(this.R);
            int i20 = lq7.R3;
            f19.n(this, i20);
            this.R = i;
            this.S = k5.a(i);
            lq7.f(this.R).b(this, i2);
            lq7.f(this.R).b(this, i3);
            lq7.f(this.R).b(this, i4);
            lq7.f(this.R).b(this, i5);
            lq7.f(this.R).b(this, i6);
            lq7.f(this.R).b(this, i7);
            lq7.f(this.R).b(this, i8);
            lq7.f(this.R).b(this, i9);
            lq7.f(this.R).b(this, i10);
            lq7.f(this.R).b(this, i11);
            lq7.f(this.R).b(this, i12);
            lq7.f(this.R).b(this, i13);
            lq7.f(this.R).b(this, i14);
            lq7.f(this.R).b(this, i15);
            lq7.f(this.R).b(this, i16);
            lq7.f(this.R).b(this, i17);
            lq7.f(this.R).b(this, i18);
            lq7.f(this.R).b(this, i19);
            lq7.f(this.R).b(this, i20);
            z = true;
        } else {
            z = true;
        }
        this.A0 = z;
        if (ig3.y(this.F3)) {
            this.A0 = gd2.q(ef7.s1(this.S.a).M0(Long.valueOf(-this.F3)));
        }
        G2(false);
        A2(false);
        O();
        J();
        y2(false);
        if (this.F0 != null) {
            cv1 cv1Var = this.E3;
            I2((cv1Var == null || !cv1Var.getFragmentBeginToShow()) ? false : z);
        }
    }

    public final void M2() {
        ex1 ex1Var = this.K0;
        if (ex1Var == null) {
            return;
        }
        boolean z = this.J1 && this.T1 && !this.u3 && !v1();
        pv1 pv1Var = this.a6;
        hl.r(pv1Var);
        if (z) {
            hl.e3(pv1Var, 250L);
        } else {
            ex1Var.setIconDimmed(false);
        }
    }

    public final void N0(boolean z) {
        O0(z, false, true);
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
    public final void N1(a77 a77Var, v67 v67Var, boolean z) {
        float f;
        float f2;
        int i;
        uw1 uw1Var;
        CharSequence charSequence;
        CharSequence charSequence2;
        int i2;
        wx1 wx1Var;
        wx1 wx1Var2;
        uw1 uw1Var2;
        boolean z2;
        fx1 fx1Var;
        if (this.Q3 == null && this.T3 == null && this.O2 != a77Var) {
            c0();
            byte b = 1;
            boolean z3 = this.O2 != null;
            this.O2 = a77Var;
            this.P2 = z;
            uw1 uw1Var3 = this.p2;
            lsb lsbVar = this.e2;
            ImageView imageView = this.Q0;
            yw1 yw1Var = this.g2;
            a aVar = this.a1;
            if (a77Var != null) {
                this.n7 = v67Var != null ? v67Var.j : a77Var.k.invert_media;
                Z(false);
                this.u2.setOnClickListener(new sv1(this, (byte) 22));
                if (this.O2.o5()) {
                    long j = this.l5;
                    if (j > 0) {
                        this.u2.i(1, j, true);
                        this.u2.setLayoutParams(rwe.e(44, 44, 85));
                        this.u2.requestLayout();
                        uw1Var = uw1Var3;
                        this.u2.setOnLongClickListener(new s(this, a77Var, v67Var, b));
                        this.u2.setVisibility(0);
                        this.u2.setScaleX(0.1f);
                        this.u2.setScaleY(0.1f);
                        this.u2.setAlpha(0.0f);
                        this.u2.animate().alpha(1.0f).scaleX(1.0f).scaleY(1.0f).setDuration(150L).setInterpolator(v43.f).start();
                        k5 k5Var = this.S;
                        if (z) {
                            this.d0 = ef7.s1(k5Var.a).t1();
                            charSequence = this.O2.v;
                        } else {
                            this.d0 = ef7.s1(k5Var.a).H0();
                            charSequence = this.O2.z;
                        }
                        if (charSequence == null) {
                            wx1 wx1Var3 = this.F0;
                            TextPaint paint = wx1Var3 != null ? wx1Var3.getPaint() : null;
                            if (paint == null) {
                                paint = new TextPaint();
                                paint.setTextSize(hl.M(18.0f));
                            }
                            charSequence2 = q(paint.getFontMetricsInt(), charSequence, this.O2.k.entities);
                        } else {
                            charSequence2 = "";
                        }
                        if (this.K2 == null && !z3) {
                            wx1 wx1Var4 = this.F0;
                            this.K2 = (wx1Var4 != null || wx1Var4.length() <= 0) ? null : this.F0.getText();
                            this.L2 = this.N3;
                        }
                        a77 a77Var2 = this.O2;
                        TLRPC.MessageMedia messageMedia = a77Var2.k.media;
                        this.N3 = ((messageMedia instanceof TLRPC.TL_messageMediaWebPage) || !messageMedia.manual) && ((i2 = a77Var2.D) == 0 || i2 == 19);
                        if (this.o3) {
                            lj1 lj1Var = new lj1(this, charSequence2, (byte) 28);
                            this.a0 = lj1Var;
                            hl.e3(lj1Var, 200L);
                        } else {
                            lj1 lj1Var2 = this.a0;
                            if (lj1Var2 != null) {
                                hl.r(lj1Var2);
                                this.a0 = null;
                            }
                            setFieldText(charSequence2);
                        }
                        wx1Var = this.F0;
                        if (wx1Var != null) {
                            wx1Var.requestFocus();
                        }
                        o1();
                        wx1Var2 = this.F0;
                        if (wx1Var2 != null) {
                            FrameLayout.LayoutParams layoutParams = (FrameLayout.LayoutParams) wx1Var2.getLayoutParams();
                            layoutParams.rightMargin = hl.M(4.0f);
                            this.F0.setLayoutParams(layoutParams);
                        }
                        uw1Var2 = this.f1;
                        if (uw1Var2 == null) {
                            FrameLayout.LayoutParams layoutParams2 = (FrameLayout.LayoutParams) uw1Var2.getLayoutParams();
                            z2 = false;
                            layoutParams2.rightMargin = 0;
                            this.f1.setLayoutParams(layoutParams2);
                        } else {
                            z2 = false;
                        }
                        getSendButtonInternal().setVisibility(8);
                        setSlowModeButtonVisible(z2);
                        imageView.setVisibility(8);
                        aVar.setVisibility(8);
                        lsbVar.setVisibility(8);
                        if (yw1Var != null) {
                            this.k2 = 0.0f;
                            yw1Var.setAlpha(0.0f);
                            yw1Var.setScaleX(0.5f);
                            yw1Var.setScaleY(0.5f);
                        }
                        uw1Var.setVisibility(8);
                        fx1Var = this.y2;
                        if (fx1Var != null) {
                            fx1Var.setVisibility(8);
                        }
                    }
                }
                uw1Var = uw1Var3;
                this.u2.i(1, 0L, true);
                this.u2.setLayoutParams(rwe.e(44, 44, 85));
                this.u2.requestLayout();
                this.u2.setOnLongClickListener(new s(this, a77Var, v67Var, b));
                this.u2.setVisibility(0);
                this.u2.setScaleX(0.1f);
                this.u2.setScaleY(0.1f);
                this.u2.setAlpha(0.0f);
                this.u2.animate().alpha(1.0f).scaleX(1.0f).scaleY(1.0f).setDuration(150L).setInterpolator(v43.f).start();
                k5 k5Var2 = this.S;
                if (z) {
                }
                if (charSequence == null) {
                }
                if (this.K2 == null) {
                    wx1 wx1Var42 = this.F0;
                    this.K2 = (wx1Var42 != null || wx1Var42.length() <= 0) ? null : this.F0.getText();
                    this.L2 = this.N3;
                }
                a77 a77Var22 = this.O2;
                TLRPC.MessageMedia messageMedia2 = a77Var22.k.media;
                this.N3 = ((messageMedia2 instanceof TLRPC.TL_messageMediaWebPage) || !messageMedia2.manual) && ((i2 = a77Var22.D) == 0 || i2 == 19);
                if (this.o3) {
                }
                wx1Var = this.F0;
                if (wx1Var != null) {
                }
                o1();
                wx1Var2 = this.F0;
                if (wx1Var2 != null) {
                }
                uw1Var2 = this.f1;
                if (uw1Var2 == null) {
                }
                getSendButtonInternal().setVisibility(8);
                setSlowModeButtonVisible(z2);
                imageView.setVisibility(8);
                aVar.setVisibility(8);
                lsbVar.setVisibility(8);
                if (yw1Var != null) {
                }
                uw1Var.setVisibility(8);
                fx1Var = this.y2;
                if (fx1Var != null) {
                }
            } else {
                lj1 lj1Var3 = this.a0;
                if (lj1Var3 != null) {
                    hl.r(lj1Var3);
                    this.a0 = null;
                }
                ex1 ex1Var = this.u2;
                if (ex1Var != null) {
                    ex1Var.setVisibility(8);
                }
                this.d0 = -1;
                this.O3.n();
                uw1Var3.setVisibility(0);
                imageView.setScaleX(0.1f);
                imageView.setScaleY(0.1f);
                imageView.setAlpha(0.0f);
                imageView.setVisibility(8);
                int i3 = this.H0;
                fz1 fz1Var = this.G0;
                if (i3 <= 0 || c()) {
                    getSendButtonInternal().setScaleX(0.1f);
                    getSendButtonInternal().setScaleY(0.1f);
                    getSendButtonInternal().setAlpha(0.0f);
                    getSendButtonInternal().setVisibility(8);
                    fz1Var.setScaleX(0.1f);
                    fz1Var.setScaleY(0.1f);
                    fz1Var.setAlpha(0.0f);
                    setSlowModeButtonVisible(false);
                    f = 1.0f;
                    lsbVar.setScaleX(1.0f);
                    this.F = 1.0f;
                    s2();
                    lsbVar.setVisibility(0);
                    if (yw1Var != null) {
                        this.k2 = 1.0f;
                        yw1Var.setAlpha(1.0f);
                        yw1Var.setScaleX(1.0f);
                        yw1Var.setScaleY(1.0f);
                    }
                    aVar.setScaleX(1.0f);
                    aVar.setScaleY(1.0f);
                    aVar.setAlpha(1.0f);
                    aVar.setVisibility(0);
                } else {
                    if (this.H0 == Integer.MAX_VALUE) {
                        getSendButtonInternal().setScaleX(1.0f);
                        getSendButtonInternal().setScaleY(1.0f);
                        getSendButtonInternal().setAlpha(1.0f);
                        getSendButtonInternal().setVisibility(0);
                        fz1Var.setScaleX(0.1f);
                        fz1Var.setScaleY(0.1f);
                        f2 = 0.0f;
                        fz1Var.setAlpha(0.0f);
                        setSlowModeButtonVisible(false);
                        i = 8;
                    } else {
                        f2 = 0.0f;
                        getSendButtonInternal().setScaleX(0.1f);
                        getSendButtonInternal().setScaleY(0.1f);
                        getSendButtonInternal().setAlpha(0.0f);
                        i = 8;
                        getSendButtonInternal().setVisibility(8);
                        fz1Var.setScaleX(1.0f);
                        fz1Var.setScaleY(1.0f);
                        fz1Var.setAlpha(1.0f);
                        setSlowModeButtonVisible(true);
                    }
                    lsbVar.setScaleX(0.01f);
                    this.F = f2;
                    s2();
                    lsbVar.setVisibility(i);
                    if (yw1Var != null) {
                        this.k2 = f2;
                        yw1Var.setAlpha(f2);
                        yw1Var.setScaleX(0.5f);
                        yw1Var.setScaleY(0.5f);
                    }
                    aVar.setScaleX(0.1f);
                    aVar.setScaleY(0.1f);
                    aVar.setAlpha(f2);
                    aVar.setVisibility(i);
                    f = 1.0f;
                }
                h0();
                fx1 fx1Var2 = this.y2;
                if (fx1Var2 != null && fx1Var2.getTag() != null) {
                    this.y2.setScaleX(f);
                    this.y2.setScaleY(f);
                    this.y2.setAlpha(f);
                    this.y2.setVisibility(0);
                }
                cv1 cv1Var = this.E3;
                if (cv1Var != null) {
                    cv1Var.H5 = null;
                    cv1Var.Y5 = null;
                    e77 e77Var = cv1Var.x5;
                    if (e77Var != null) {
                        e77Var.e(this.R, null, "", null, null, null);
                    }
                    this.M3 = null;
                    this.N3 = true;
                    cv1Var.C6();
                }
                c0();
                wx1 wx1Var5 = this.F0;
                if (wx1Var5 != null) {
                    wx1Var5.setText(this.K2);
                    wx1 wx1Var6 = this.F0;
                    wx1Var6.setSelection(wx1Var6.length());
                }
                this.K2 = null;
                this.N3 = this.L2;
                if (getVisibility() == 0) {
                    this.O3.P1();
                }
                z2(1);
            }
            y2(true);
            I2(true);
            w2();
            F2();
        }
    }

    public final long N2(String str, Runnable runnable) {
        long j;
        RecordCircle recordCircle;
        if (!TextUtils.isEmpty(str)) {
            this.S6 = true;
        }
        if (this.u3 || this.Q3 == null) {
            j = 0;
        } else {
            B1();
            j = 420;
        }
        if (this.u3 || ((recordCircle = this.C2) != null && ChatActivityEnterView.this.j5)) {
            this.X1 = 0L;
            this.D1 = true;
            try {
                G();
            } finally {
                this.D1 = false;
            }
        }
        hl.e3(new qn1(this, str, runnable, (byte) 9), j);
        return j;
    }

    public final void O() {
        boolean z;
        boolean z2;
        TLRPC.TL_chatAdminRights tL_chatAdminRights;
        if (this.T2) {
            return;
        }
        if (this.e2 == null) {
            this.T2 = false;
            X1(false, false);
            return;
        }
        boolean z3 = true;
        this.T2 = true;
        this.y0 = true;
        this.z0 = true;
        if (ig3.y(this.F3)) {
            TLRPC.Chat M0 = ef7.s1(this.S.a).M0(Long.valueOf(-this.F3));
            z = gd2.T(M0) && !M0.megagroup;
            if (z && !M0.creator && ((tL_chatAdminRights = M0.admin_rights) == null || !tL_chatAdminRights.post_messages)) {
                this.T2 = false;
            }
            this.y0 = gd2.s(M0);
            this.z0 = gd2.v(M0);
        } else {
            z = false;
        }
        if (!qia.v0) {
            this.T2 = false;
        }
        if (this.T2) {
            if (qia.L0) {
                CameraController.getInstance().initCamera(null);
            }
            z2 = ef7.e1().getBoolean(z ? "currentModeVideoChannel" : "currentModeVideo", z);
        } else {
            z2 = false;
        }
        if (!this.y0 && z2) {
            z2 = false;
        }
        if (this.z0 || z2) {
            z3 = z2;
        } else if (!this.T2) {
            z3 = false;
        }
        X1(z3, false);
    }

    public final boolean O0(boolean z, boolean z2, boolean z3) {
        TLRPC.TL_replyKeyboardMarkup tL_replyKeyboardMarkup;
        if (U0()) {
            if (this.U2 == 1 && (tL_replyKeyboardMarkup = this.c3) != null && z && this.b3 != null) {
                if (!tL_replyKeyboardMarkup.is_persistent) {
                    ef7.s1(this.R).Y3.edit().putInt("closed_botkeyboard_" + getTopicKeyString(), this.b3.e1()).apply();
                }
            }
            if ((z && this.G2 != 0) || z2) {
                Z1(0, true);
                py1 py1Var = this.V0;
                if (py1Var != null) {
                    py1Var.r(true);
                }
                wx1 wx1Var = this.F0;
                if (wx1Var != null) {
                    wx1Var.requestFocus();
                }
                a2(false, true, false, true);
                if (this.n4) {
                    P(true);
                    return true;
                }
            } else {
                if (this.G2 == 0) {
                    if (this.o4) {
                        a2(false, true, false, true);
                        return true;
                    }
                    i2(0, 0, true, z3 && !z);
                    return true;
                }
                Z1(0, false);
                this.V0.r(false);
                wx1 wx1Var2 = this.F0;
                if (wx1Var2 != null) {
                    wx1Var2.requestFocus();
                }
            }
            return true;
        }
        return false;
    }

    public final void O1(boolean z, boolean z2) {
        jz1 jz1Var;
        wx1 wx1Var;
        uw1 uw1Var;
        ww1 ww1Var = this.R0;
        if (ww1Var != null) {
            if (this.l3 || ((uw1Var = this.f1) != null && uw1Var.getVisibility() == 0)) {
                this.h = 0.0f;
                this.n = 0.0f;
                x2();
                z2 = false;
            }
            jz1 jz1Var2 = jz1.f;
            jz1 jz1Var3 = jz1.e;
            if (!z || this.U2 != 0) {
                py1 py1Var = this.V0;
                int i = py1Var == null ? ef7.d1().getInt("selected_page", 0) : py1Var.getCurrentPage();
                jz1Var = (i == 0 || !((this.y3 || this.z3) && ((wx1Var = this.F0) == null || TextUtils.isEmpty(wx1Var.getText())))) ? jz1Var3 : i == 1 ? jz1.c : jz1Var2;
            } else if (!this.A0) {
                return;
            } else {
                jz1Var = jz1.d;
            }
            if (!this.A0 && jz1Var == jz1Var3) {
                jz1Var3 = jz1Var2;
            } else if (this.b || jz1Var == jz1Var3) {
                jz1Var3 = jz1Var;
            }
            ww1Var.j(jz1Var3, z2);
            if (jz1Var3 == jz1Var2 && this.V0 == null) {
                qu6.d0(this.R).Y0(true, true, false, 0);
                ArrayList arrayList = ef7.s1(this.R).y3;
                int min = Math.min(10, arrayList.size());
                for (int i2 = 0; i2 < min; i2++) {
                    bw3.k((CharSequence) arrayList.get(i2));
                }
            }
        }
    }

    public final boolean O2() {
        wx1 wx1Var;
        if (this.S6) {
            return true;
        }
        if (this.s1 && ((wx1Var = this.F0) == null || wx1Var.length() == 0)) {
            this.s1 = false;
        }
        return this.s1;
    }

    /* JADX WARN: Code restructure failed: missing block: B:300:0x080e, code lost:
    
        if (r27.l1 == false) goto L288;
     */
    /* JADX WARN: Code restructure failed: missing block: B:301:0x081b, code lost:
    
        r10 = 0.5f;
     */
    /* JADX WARN: Code restructure failed: missing block: B:321:0x0819, code lost:
    
        if (r27.l1 == false) goto L288;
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
    /* JADX WARN: Type inference failed for: r3v161 */
    /* JADX WARN: Type inference failed for: r3v162, types: [android.animation.AnimatorSet, android.view.ViewPropertyAnimator] */
    /* JADX WARN: Type inference failed for: r3v197 */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void P(boolean z) {
        ex1 ex1Var;
        String str;
        a aVar;
        ImageView imageView;
        int i;
        boolean z2;
        AnimatorSet animatorSet;
        ?? r15;
        ImageView imageView2;
        boolean z3;
        yw1 yw1Var;
        yw1 yw1Var2;
        AnimatorSet animatorSet2;
        int i2;
        float f;
        yw1 yw1Var3;
        AnimatorSet animatorSet3;
        ImageView imageView3;
        int i3;
        boolean z4;
        ?? r3;
        ?? r152;
        if (this.O2 != null || this.u3 || v1()) {
            return;
        }
        boolean z5 = this.Y2 ? false : z;
        K2();
        wx1 wx1Var = this.F0;
        CharSequence n1 = wx1Var == null ? "" : hl.n1(wx1Var.getTextToUse());
        int i4 = this.H0;
        ex1 ex1Var2 = this.K0;
        tw1 tw1Var = this.O4;
        a aVar2 = this.a1;
        Property property = View.SCALE_X;
        Property property2 = View.SCALE_Y;
        Property property3 = View.ALPHA;
        lsb lsbVar = this.e2;
        cx1 cx1Var = this.c1;
        fz1 fz1Var = this.G0;
        yw1 yw1Var4 = this.g2;
        ImageView imageView4 = this.Q0;
        boolean z6 = z5;
        if (i4 <= 0 || i4 == Integer.MAX_VALUE || Z0()) {
            int length = n1.length();
            fm0 fm0Var = this.M7;
            if (length > 0 || this.w3 || this.s2 || this.Q3 != null || this.T3 != null || ((this.H0 == Integer.MAX_VALUE && !Z0()) || ((this.T7 && getStarsPrice() > 0) || fm0Var.f))) {
                wx1 wx1Var2 = this.F0;
                String caption = wx1Var2 == null ? null : wx1Var2.getCaption();
                boolean z7 = caption != null && (getSendButtonInternal().getVisibility() == 0 || ((yw1Var2 = this.T0) != null && yw1Var2.getVisibility() == 0));
                boolean z8 = caption == null && (imageView4.getVisibility() == 0 || ((yw1Var = this.T0) != null && yw1Var.getVisibility() == 0));
                int J0 = (this.H0 != Integer.MAX_VALUE || Z0()) ? J0(xrb.Pe) : J0(xrb.Nl);
                boolean S0 = S0();
                ex1Var = ex1Var2;
                if (J0 != this.L0) {
                    this.L0 = J0;
                    Drawable background = ex1Var.getBackground();
                    int i5 = J0;
                    int red = Color.red(i5);
                    aVar = aVar2;
                    int green = Color.green(i5);
                    str = caption;
                    int blue = Color.blue(i5);
                    imageView = imageView4;
                    xrb.F1(background, Color.argb(24, red, green, blue), true);
                } else {
                    str = caption;
                    aVar = aVar2;
                    imageView = imageView4;
                }
                if (aVar.getVisibility() != 0 && fz1Var.getVisibility() != 0 && !z7 && !z8 && !fm0Var.f) {
                    yz1 yz1Var = this.J7;
                    if (yz1Var != null) {
                        yz1Var.e(0, S0 && !O2(), true);
                        if (yw1Var4 != null) {
                            ViewPropertyAnimator viewPropertyAnimator = this.f2;
                            if (viewPropertyAnimator != null) {
                                viewPropertyAnimator.cancel();
                                this.f2 = null;
                            }
                            ViewPropertyAnimator animate = yw1Var4.animate();
                            float f2 = x(S0) ? 0.0f : 1.0f;
                            this.k2 = f2;
                            ViewPropertyAnimator duration = animate.alpha(f2).scaleX(x(S0) ? 0.5f : 1.0f).scaleY(x(S0) ? 0.5f : 1.0f).setInterpolator(v43.h).setDuration(320L);
                            this.f2 = duration;
                            duration.start();
                        }
                    }
                } else {
                    if (!z6) {
                        ImageView imageView5 = imageView;
                        String str2 = str;
                        cx1Var.setScaleX(0.1f);
                        cx1Var.setScaleY(0.1f);
                        cx1Var.setAlpha(0.0f);
                        aVar.setVisibility(8);
                        if (fz1Var.getVisibility() == 0) {
                            fz1Var.setScaleX(0.1f);
                            fz1Var.setScaleY(0.1f);
                            fz1Var.setAlpha(0.0f);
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
                        yw1 yw1Var5 = this.T0;
                        if (yw1Var5 == null || yw1Var5.getVisibility() != 0) {
                            i = 8;
                        } else {
                            this.T0.setScaleX(0.1f);
                            this.T0.setScaleY(0.1f);
                            this.T0.setAlpha(0.0f);
                            i = 8;
                            this.T0.setVisibility(8);
                        }
                        if (lsbVar != null) {
                            lsbVar.setVisibility(i);
                            if (this.O3 != null && getVisibility() == 0) {
                                this.O3.V();
                            }
                            z2(0);
                            yz1 yz1Var2 = this.J7;
                            if (yz1Var2 != null) {
                                yz1Var2.e(0, S0 && !O2(), true);
                                if (yw1Var4 != null) {
                                    float f3 = x(S0) ? 0.0f : 1.0f;
                                    this.k2 = f3;
                                    yw1Var4.setAlpha(f3);
                                    yw1Var4.setScaleX(x(S0) ? 0.5f : 1.0f);
                                    yw1Var4.setScaleY(x(S0) ? 0.5f : 1.0f);
                                }
                            } else if (yw1Var4 != null) {
                                this.k2 = 0.0f;
                                yw1Var4.setAlpha(0.0f);
                                yw1Var4.setScaleX(0.5f);
                                yw1Var4.setScaleY(0.5f);
                            }
                        }
                        z2 = true;
                        this.A2 = true;
                        if (this.y2 != null) {
                            az1 az1Var = this.O3;
                            if (az1Var != null && az1Var.e0()) {
                                this.y2.setVisibility(8);
                                this.y2.setTag(null);
                            }
                            this.y2.setAlpha(0.0f);
                            this.y2.setScaleX(0.0f);
                            this.y2.setScaleY(1.0f);
                            this.y2.setTranslationX(0.0f);
                        }
                        z3 = z2;
                        if (!this.k6 || (imageView3 = this.l2) == null) {
                            return;
                        }
                        if (z6) {
                            imageView3.animate().translationX(z3 ? -b00.d(64.0f, ex1Var.l(), 0) : hl.M(42.0f)).setDuration(320L).setInterpolator(v43.h).start();
                            return;
                        } else {
                            imageView3.setTranslationX(z3 ? -b00.d(64.0f, ex1Var.l(), 0) : hl.M(42.0f));
                            return;
                        }
                    }
                    byte b = this.k3;
                    if (b == 1 && str == null) {
                        return;
                    }
                    byte b2 = 3;
                    if (b == 3 && str != null) {
                        return;
                    }
                    AnimatorSet animatorSet4 = this.g3;
                    if (animatorSet4 != null) {
                        animatorSet4.cancel();
                        animatorSet = null;
                        this.g3 = null;
                    } else {
                        animatorSet = null;
                    }
                    AnimatorSet animatorSet5 = this.h3;
                    if (animatorSet5 != null) {
                        animatorSet5.cancel();
                        this.h3 = animatorSet;
                    }
                    if (lsbVar != null) {
                        this.h3 = new AnimatorSet();
                        ArrayList arrayList = new ArrayList();
                        arrayList.add(ObjectAnimator.ofFloat(lsbVar, tw1Var, 0.0f));
                        arrayList.add(ObjectAnimator.ofFloat(lsbVar, (Property<lsb, Float>) property, 0.5f));
                        ViewPropertyAnimator viewPropertyAnimator2 = this.f2;
                        if (viewPropertyAnimator2 != null) {
                            viewPropertyAnimator2.cancel();
                            this.f2 = null;
                        }
                        yz1 yz1Var3 = this.J7;
                        if (yz1Var3 != null) {
                            yz1Var3.e(0, S0 && !O2(), true);
                            if (yw1Var4 != null) {
                                float f4 = x(S0) ? 0.0f : 1.0f;
                                this.k2 = f4;
                                arrayList.add(ObjectAnimator.ofFloat(yw1Var4, (Property<yw1, Float>) property3, f4));
                                arrayList.add(ObjectAnimator.ofFloat(yw1Var4, (Property<yw1, Float>) property, x(S0) ? 0.5f : 1.0f));
                                arrayList.add(ObjectAnimator.ofFloat(yw1Var4, (Property<yw1, Float>) property2, x(S0) ? 0.5f : 1.0f));
                            }
                        } else if (yw1Var4 != null) {
                            this.k2 = 0.0f;
                            arrayList.add(ObjectAnimator.ofFloat(yw1Var4, (Property<yw1, Float>) property3, 0.0f));
                            arrayList.add(ObjectAnimator.ofFloat(yw1Var4, (Property<yw1, Float>) property, 0.5f));
                            arrayList.add(ObjectAnimator.ofFloat(yw1Var4, (Property<yw1, Float>) property2, 0.5f));
                        }
                        az1 az1Var2 = this.O3;
                        boolean z9 = az1Var2 != null && az1Var2.e0();
                        this.A2 = true;
                        fx1 fx1Var = this.y2;
                        if (fx1Var != null) {
                            fx1Var.setScaleY(1.0f);
                            fx1 fx1Var2 = this.y2;
                            if (z9) {
                                fx1Var2.setTag(null);
                                arrayList.add(ObjectAnimator.ofFloat(this.y2, (Property<fx1, Float>) property3, 0.0f));
                                arrayList.add(ObjectAnimator.ofFloat(this.y2, (Property<fx1, Float>) property, 0.0f));
                                arrayList.add(n(0.0f));
                            } else {
                                fx1Var2.setAlpha(0.0f);
                                this.y2.setScaleX(0.0f);
                                this.y2.setTranslationX(0.0f);
                            }
                        }
                        this.h3.playTogether(arrayList);
                        this.h3.setDuration(100L);
                        this.h3.addListener(new rw1(this, z9, b2));
                        this.h3.start();
                        z2(0);
                        if (this.O3 != null && getVisibility() == 0) {
                            this.O3.V();
                        }
                    }
                    this.g3 = new AnimatorSet();
                    ArrayList arrayList2 = new ArrayList();
                    if (aVar.getVisibility() == 0) {
                        r15 = 0;
                        arrayList2.add(ObjectAnimator.ofFloat(cx1Var, (Property<cx1, Float>) property, 0.1f));
                        arrayList2.add(ObjectAnimator.ofFloat(cx1Var, (Property<cx1, Float>) property2, 0.1f));
                        arrayList2.add(ObjectAnimator.ofFloat(cx1Var, (Property<cx1, Float>) property3, 0.0f));
                    } else {
                        r15 = 0;
                    }
                    yw1 yw1Var6 = this.T0;
                    if (yw1Var6 != null && yw1Var6.getVisibility() == 0) {
                        yw1 yw1Var7 = this.T0;
                        float[] fArr = new float[1];
                        fArr[r15] = 0.1f;
                        arrayList2.add(ObjectAnimator.ofFloat(yw1Var7, (Property<yw1, Float>) property, fArr));
                        yw1 yw1Var8 = this.T0;
                        float[] fArr2 = new float[1];
                        fArr2[r15] = 0.1f;
                        arrayList2.add(ObjectAnimator.ofFloat(yw1Var8, (Property<yw1, Float>) property2, fArr2));
                        yw1 yw1Var9 = this.T0;
                        float[] fArr3 = new float[1];
                        fArr3[r15] = 0.0f;
                        arrayList2.add(ObjectAnimator.ofFloat(yw1Var9, (Property<yw1, Float>) property3, fArr3));
                    }
                    if (fz1Var.getVisibility() == 0) {
                        float[] fArr4 = new float[1];
                        fArr4[r15] = 0.1f;
                        arrayList2.add(ObjectAnimator.ofFloat(fz1Var, (Property<fz1, Float>) property, fArr4));
                        float[] fArr5 = new float[1];
                        fArr5[r15] = 0.1f;
                        arrayList2.add(ObjectAnimator.ofFloat(fz1Var, (Property<fz1, Float>) property2, fArr5));
                        float[] fArr6 = new float[1];
                        fArr6[r15] = 0.0f;
                        arrayList2.add(ObjectAnimator.ofFloat(fz1Var, (Property<fz1, Float>) property3, fArr6));
                    }
                    if (z7) {
                        arrayList2.add(o(r15));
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
                            this.k3 = (byte) 3;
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
                            this.k3 = (byte) 1;
                            arrayList2.add(o(true));
                            getSendButtonInternal().setVisibility(r15);
                        }
                        this.g3.playTogether(arrayList2);
                        this.g3.setDuration(220L);
                        this.g3.setInterpolator(v43.h);
                        this.g3.addListener(new v5(this, str, (byte) 10));
                        this.g3.start();
                    }
                    imageView2 = imageView;
                    if (str == null) {
                    }
                    this.g3.playTogether(arrayList2);
                    this.g3.setDuration(220L);
                    this.g3.setInterpolator(v43.h);
                    this.g3.addListener(new v5(this, str, (byte) 10));
                    this.g3.start();
                }
                z2 = true;
                z3 = z2;
                if (this.k6) {
                    return;
                } else {
                    return;
                }
            }
            if (this.V0 == null || !this.X0 || (!(this.m4 || (this.n4 && this.G2 == 2)) || hl.E || this.T7)) {
                if (getSendButtonInternal().getVisibility() == 0 || imageView4.getVisibility() == 0 || (((yw1Var3 = this.T0) != null && yw1Var3.getVisibility() == 0) || fz1Var.getVisibility() == 0)) {
                    if (!z6) {
                        fz1Var.setScaleX(0.1f);
                        fz1Var.setScaleY(0.1f);
                        fz1Var.setAlpha(0.0f);
                        setSlowModeButtonVisible(false);
                        getSendButtonInternal().setScaleX(0.1f);
                        getSendButtonInternal().setScaleY(0.1f);
                        getSendButtonInternal().setAlpha(0.0f);
                        getSendButtonInternal().setVisibility(8);
                        imageView4.setScaleX(0.1f);
                        imageView4.setScaleY(0.1f);
                        imageView4.setAlpha(0.0f);
                        imageView4.setVisibility(8);
                        yw1 yw1Var10 = this.T0;
                        if (yw1Var10 != null) {
                            yw1Var10.setScaleX(0.1f);
                            this.T0.setScaleY(0.1f);
                            this.T0.setAlpha(0.0f);
                            this.T0.setVisibility(8);
                        }
                        cx1Var.setScaleX(1.0f);
                        cx1Var.setScaleY(1.0f);
                        cx1Var.setAlpha(1.0f);
                        aVar2.setVisibility(0);
                        if (lsbVar != null) {
                            if (getVisibility() == 0) {
                                this.O3.P1();
                            }
                            this.F = 1.0f;
                            s2();
                            lsbVar.setScaleX(1.0f);
                            lsbVar.setVisibility(0);
                            z2(1);
                        }
                        if (yw1Var4 != null) {
                            ViewPropertyAnimator viewPropertyAnimator3 = this.f2;
                            if (viewPropertyAnimator3 != null) {
                                viewPropertyAnimator3.cancel();
                                this.f2 = null;
                            }
                            this.k2 = 1.0f;
                            yw1Var4.setAlpha(1.0f);
                            yw1Var4.setScaleX(1.0f);
                            yw1Var4.setScaleY(1.0f);
                        }
                        this.A2 = false;
                        az1 az1Var3 = this.O3;
                        if (az1Var3 != null && az1Var3.e0()) {
                            h0();
                        }
                        if (this.y2 != null) {
                            az1 az1Var4 = this.O3;
                            if (az1Var4 != null && az1Var4.e0()) {
                                this.y2.setVisibility(0);
                                this.y2.setTag(1);
                            }
                            this.y2.setAlpha(1.0f);
                            this.y2.setScaleX(1.0f);
                            this.y2.setScaleY(1.0f);
                            this.y2.setTranslationX(0.0f);
                        }
                    } else {
                        if (this.k3 == 2) {
                            return;
                        }
                        AnimatorSet animatorSet6 = this.g3;
                        if (animatorSet6 != null) {
                            animatorSet6.cancel();
                            animatorSet2 = null;
                            this.g3 = null;
                        } else {
                            animatorSet2 = null;
                        }
                        AnimatorSet animatorSet7 = this.h3;
                        if (animatorSet7 != null) {
                            animatorSet7.cancel();
                            this.h3 = animatorSet2;
                        }
                        if (lsbVar != null) {
                            if (lsbVar.getVisibility() != 0) {
                                lsbVar.setVisibility(0);
                                this.F = 0.0f;
                                s2();
                                lsbVar.setScaleX(0.0f);
                            }
                            this.h3 = new AnimatorSet();
                            ArrayList arrayList3 = new ArrayList();
                            arrayList3.add(ObjectAnimator.ofFloat(lsbVar, tw1Var, 1.0f));
                            arrayList3.add(ObjectAnimator.ofFloat(lsbVar, (Property<lsb, Float>) property, 1.0f));
                            yz1 yz1Var4 = this.J7;
                            if (yz1Var4 != null) {
                                yz1Var4.e(0, false, true);
                            }
                            if (yw1Var4 != null) {
                                ViewPropertyAnimator viewPropertyAnimator4 = this.f2;
                                if (viewPropertyAnimator4 != null) {
                                    viewPropertyAnimator4.cancel();
                                    this.f2 = null;
                                }
                                this.k2 = 1.0f;
                                arrayList3.add(ObjectAnimator.ofFloat(yw1Var4, (Property<yw1, Float>) property3, 1.0f));
                                arrayList3.add(ObjectAnimator.ofFloat(yw1Var4, (Property<yw1, Float>) property, 1.0f));
                                arrayList3.add(ObjectAnimator.ofFloat(yw1Var4, (Property<yw1, Float>) property2, 1.0f));
                            }
                            az1 az1Var5 = this.O3;
                            boolean z10 = az1Var5 != null && az1Var5.e0();
                            this.A2 = false;
                            if (z10) {
                                h0();
                            }
                            fx1 fx1Var3 = this.y2;
                            if (fx1Var3 != null) {
                                if (z10) {
                                    fx1Var3.setVisibility(0);
                                    this.y2.setTag(1);
                                    this.y2.setPivotX(hl.M(44.0f));
                                    arrayList3.add(ObjectAnimator.ofFloat(this.y2, (Property<fx1, Float>) property3, 1.0f));
                                    arrayList3.add(ObjectAnimator.ofFloat(this.y2, (Property<fx1, Float>) property, 1.0f));
                                    arrayList3.add(n(0.0f));
                                    ImageView imageView7 = this.x2;
                                    if (imageView7 != null && imageView7.getVisibility() == 0) {
                                        imageView7.setVisibility(8);
                                    }
                                } else {
                                    fx1Var3.setAlpha(1.0f);
                                    this.y2.setScaleX(1.0f);
                                    this.y2.setScaleY(1.0f);
                                    this.y2.setTranslationX(0.0f);
                                }
                            }
                            this.h3.playTogether(arrayList3);
                            this.h3.setDuration(100L);
                            this.h3.addListener(new sw1(this, (byte) 9));
                            this.h3.start();
                            z2(1);
                            if (getVisibility() == 0) {
                                this.O3.P1();
                            }
                        }
                        aVar2.setVisibility(0);
                        this.g3 = new AnimatorSet();
                        this.k3 = (byte) 2;
                        ArrayList arrayList4 = new ArrayList();
                        cv1 cv1Var = this.E3;
                        TLRPC.Chat e = cv1Var == null ? null : cv1Var.e();
                        TLRPC.UserFull userFull = cv1Var == null ? this.L : cv1Var.t8;
                        if (e != null) {
                            if (!gd2.v(e)) {
                                if (!gd2.s(e)) {
                                }
                            }
                            f = 1.0f;
                        } else if (userFull != null) {
                            if (userFull.voice_messages_forbidden) {
                            }
                            f = 1.0f;
                        } else {
                            i2 = 1;
                            f = 1.0f;
                            float[] fArr13 = new float[i2];
                            fArr13[0] = 1.0f;
                            arrayList4.add(ObjectAnimator.ofFloat(cx1Var, (Property<cx1, Float>) property, fArr13));
                            float[] fArr14 = new float[i2];
                            fArr14[0] = 1.0f;
                            arrayList4.add(ObjectAnimator.ofFloat(cx1Var, (Property<cx1, Float>) property2, fArr14));
                            float[] fArr15 = new float[i2];
                            fArr15[0] = f;
                            arrayList4.add(ObjectAnimator.ofFloat(cx1Var, (Property<cx1, Float>) property3, fArr15));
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
                                yw1 yw1Var11 = this.T0;
                                if (yw1Var11 != null && yw1Var11.getVisibility() == 0) {
                                    yw1 yw1Var12 = this.T0;
                                    float[] fArr19 = new float[i2];
                                    fArr19[0] = 0.1f;
                                    arrayList4.add(ObjectAnimator.ofFloat(yw1Var12, (Property<yw1, Float>) property, fArr19));
                                    yw1 yw1Var13 = this.T0;
                                    float[] fArr20 = new float[i2];
                                    fArr20[0] = 0.1f;
                                    arrayList4.add(ObjectAnimator.ofFloat(yw1Var13, (Property<yw1, Float>) property2, fArr20));
                                    yw1 yw1Var14 = this.T0;
                                    float[] fArr21 = new float[i2];
                                    fArr21[0] = 0.0f;
                                    arrayList4.add(ObjectAnimator.ofFloat(yw1Var14, (Property<yw1, Float>) property3, fArr21));
                                } else if (fz1Var.getVisibility() == 0) {
                                    float[] fArr22 = new float[i2];
                                    fArr22[0] = 0.1f;
                                    arrayList4.add(ObjectAnimator.ofFloat(fz1Var, (Property<fz1, Float>) property, fArr22));
                                    float[] fArr23 = new float[i2];
                                    fArr23[0] = 0.1f;
                                    arrayList4.add(ObjectAnimator.ofFloat(fz1Var, (Property<fz1, Float>) property2, fArr23));
                                    float[] fArr24 = new float[i2];
                                    fArr24[0] = 0.0f;
                                    arrayList4.add(ObjectAnimator.ofFloat(fz1Var, (Property<fz1, Float>) property3, fArr24));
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
                            this.g3.playTogether(arrayList4);
                            this.g3.setDuration(150L);
                            this.g3.addListener(new sw1(this, (byte) 10));
                            this.g3.start();
                        }
                        i2 = 1;
                        float[] fArr132 = new float[i2];
                        fArr132[0] = 1.0f;
                        arrayList4.add(ObjectAnimator.ofFloat(cx1Var, (Property<cx1, Float>) property, fArr132));
                        float[] fArr142 = new float[i2];
                        fArr142[0] = 1.0f;
                        arrayList4.add(ObjectAnimator.ofFloat(cx1Var, (Property<cx1, Float>) property2, fArr142));
                        float[] fArr152 = new float[i2];
                        fArr152[0] = f;
                        arrayList4.add(ObjectAnimator.ofFloat(cx1Var, (Property<cx1, Float>) property3, fArr152));
                        if (imageView4.getVisibility() != 0) {
                        }
                        this.g3.playTogether(arrayList4);
                        this.g3.setDuration(150L);
                        this.g3.addListener(new sw1(this, (byte) 10));
                        this.g3.start();
                    }
                }
            } else if (!z6) {
                fz1Var.setScaleX(0.1f);
                fz1Var.setScaleY(0.1f);
                fz1Var.setAlpha(0.0f);
                setSlowModeButtonVisible(false);
                getSendButtonInternal().setScaleX(0.1f);
                getSendButtonInternal().setScaleY(0.1f);
                getSendButtonInternal().setAlpha(0.0f);
                getSendButtonInternal().setVisibility(8);
                imageView4.setScaleX(0.1f);
                imageView4.setScaleY(0.1f);
                imageView4.setAlpha(0.0f);
                imageView4.setVisibility(8);
                cx1Var.setScaleX(0.1f);
                cx1Var.setScaleY(0.1f);
                cx1Var.setAlpha(0.0f);
                aVar2.setVisibility(8);
                b0();
                this.T0.setScaleX(1.0f);
                this.T0.setScaleY(1.0f);
                this.T0.setAlpha(1.0f);
                this.T0.setVisibility(0);
                if (lsbVar != null) {
                    if (getVisibility() == 0) {
                        this.O3.P1();
                    }
                    lsbVar.setVisibility(0);
                    z2(1);
                }
                this.A2 = false;
                az1 az1Var6 = this.O3;
                boolean z11 = az1Var6 != null && az1Var6.e0();
                if (z11) {
                    h0();
                }
                fx1 fx1Var4 = this.y2;
                if (fx1Var4 != null) {
                    if (z11) {
                        fx1Var4.setVisibility(0);
                        this.y2.setTag(1);
                    }
                    this.y2.setAlpha(1.0f);
                    this.y2.setScaleX(1.0f);
                    this.y2.setScaleY(1.0f);
                    this.y2.setTranslationX(0.0f);
                }
            } else {
                if (this.k3 == 4) {
                    return;
                }
                AnimatorSet animatorSet8 = this.g3;
                if (animatorSet8 != null) {
                    animatorSet8.cancel();
                    animatorSet3 = null;
                    this.g3 = null;
                } else {
                    animatorSet3 = null;
                }
                AnimatorSet animatorSet9 = this.h3;
                if (animatorSet9 != null) {
                    animatorSet9.cancel();
                    this.h3 = animatorSet3;
                }
                if (lsbVar != null && !this.l3) {
                    lsbVar.setVisibility(0);
                    this.h3 = new AnimatorSet();
                    ArrayList arrayList5 = new ArrayList();
                    arrayList5.add(ObjectAnimator.ofFloat(lsbVar, tw1Var, 1.0f));
                    arrayList5.add(ObjectAnimator.ofFloat(lsbVar, (Property<lsb, Float>) property, 1.0f));
                    yz1 yz1Var5 = this.J7;
                    if (yz1Var5 != null) {
                        yz1Var5.e(0, false, true);
                    }
                    if (yw1Var4 != null) {
                        ViewPropertyAnimator viewPropertyAnimator5 = this.f2;
                        if (viewPropertyAnimator5 != null) {
                            viewPropertyAnimator5.cancel();
                            this.f2 = null;
                        }
                        this.k2 = 1.0f;
                        arrayList5.add(ObjectAnimator.ofFloat(yw1Var4, (Property<yw1, Float>) property3, 1.0f));
                        arrayList5.add(ObjectAnimator.ofFloat(yw1Var4, (Property<yw1, Float>) property, 1.0f));
                        arrayList5.add(ObjectAnimator.ofFloat(yw1Var4, (Property<yw1, Float>) property2, 1.0f));
                    }
                    az1 az1Var7 = this.O3;
                    boolean z12 = az1Var7 != null && az1Var7.e0();
                    this.A2 = false;
                    if (z12) {
                        h0();
                    }
                    fx1 fx1Var5 = this.y2;
                    if (fx1Var5 != null) {
                        fx1Var5.setScaleY(1.0f);
                        fx1 fx1Var6 = this.y2;
                        if (z12) {
                            fx1Var6.setVisibility(0);
                            this.y2.setTag(1);
                            this.y2.setPivotX(hl.M(44.0f));
                            arrayList5.add(ObjectAnimator.ofFloat(this.y2, (Property<fx1, Float>) property3, 1.0f));
                            arrayList5.add(ObjectAnimator.ofFloat(this.y2, (Property<fx1, Float>) property, 1.0f));
                            arrayList5.add(n(0.0f));
                        } else {
                            fx1Var6.setAlpha(1.0f);
                            this.y2.setScaleX(1.0f);
                            this.y2.setTranslationX(0.0f);
                        }
                    }
                    this.h3.playTogether(arrayList5);
                    this.h3.setDuration(100L);
                    this.h3.addListener(new sw1(this, (byte) 7));
                    this.h3.start();
                    z2(1);
                    if (getVisibility() == 0) {
                        this.O3.P1();
                    }
                }
                b0();
                this.T0.setVisibility(0);
                this.g3 = new AnimatorSet();
                this.k3 = (byte) 4;
                ArrayList arrayList6 = new ArrayList();
                arrayList6.add(ObjectAnimator.ofFloat(this.T0, (Property<yw1, Float>) property, 1.0f));
                arrayList6.add(ObjectAnimator.ofFloat(this.T0, (Property<yw1, Float>) property2, 1.0f));
                arrayList6.add(ObjectAnimator.ofFloat(this.T0, (Property<yw1, Float>) property3, 1.0f));
                if (imageView4.getVisibility() == 0) {
                    arrayList6.add(ObjectAnimator.ofFloat(imageView4, (Property<ImageView, Float>) property, 0.1f));
                    arrayList6.add(ObjectAnimator.ofFloat(imageView4, (Property<ImageView, Float>) property2, 0.1f));
                    arrayList6.add(ObjectAnimator.ofFloat(imageView4, (Property<ImageView, Float>) property3, 0.0f));
                } else if (aVar2.getVisibility() == 0) {
                    arrayList6.add(ObjectAnimator.ofFloat(cx1Var, (Property<cx1, Float>) property, 0.1f));
                    arrayList6.add(ObjectAnimator.ofFloat(cx1Var, (Property<cx1, Float>) property2, 0.1f));
                    arrayList6.add(ObjectAnimator.ofFloat(cx1Var, (Property<cx1, Float>) property3, 0.0f));
                } else if (fz1Var.getVisibility() == 0) {
                    arrayList6.add(ObjectAnimator.ofFloat(fz1Var, (Property<fz1, Float>) property, 0.1f));
                    arrayList6.add(ObjectAnimator.ofFloat(fz1Var, (Property<fz1, Float>) property2, 0.1f));
                    arrayList6.add(ObjectAnimator.ofFloat(fz1Var, (Property<fz1, Float>) property3, 0.0f));
                } else {
                    arrayList6.add(ObjectAnimator.ofFloat(getSendButtonInternal(), (Property<View, Float>) property, 0.1f));
                    arrayList6.add(ObjectAnimator.ofFloat(getSendButtonInternal(), (Property<View, Float>) property2, 0.1f));
                    arrayList6.add(ObjectAnimator.ofFloat(getSendButtonInternal(), (Property<View, Float>) property3, 0.0f));
                }
                this.g3.playTogether(arrayList6);
                this.g3.setDuration(250L);
                this.g3.addListener(new sw1(this, (byte) 8));
                this.g3.start();
            }
        } else if (fz1Var.getVisibility() != 0) {
            if (z6) {
                byte b3 = 5;
                if (this.k3 == 5) {
                    return;
                }
                AnimatorSet animatorSet10 = this.g3;
                if (animatorSet10 != null) {
                    animatorSet10.cancel();
                    r3 = 0;
                    this.g3 = null;
                } else {
                    r3 = 0;
                }
                AnimatorSet animatorSet11 = this.h3;
                if (animatorSet11 != null) {
                    animatorSet11.cancel();
                    this.h3 = r3;
                }
                ViewPropertyAnimator viewPropertyAnimator6 = this.f2;
                if (viewPropertyAnimator6 != null) {
                    viewPropertyAnimator6.cancel();
                    this.f2 = r3;
                }
                if (lsbVar != null) {
                    this.h3 = new AnimatorSet();
                    ArrayList arrayList7 = new ArrayList();
                    arrayList7.add(ObjectAnimator.ofFloat(lsbVar, tw1Var, 0.0f));
                    arrayList7.add(ObjectAnimator.ofFloat(lsbVar, (Property<lsb, Float>) property, 0.5f));
                    this.A2 = false;
                    az1 az1Var8 = this.O3;
                    boolean z13 = az1Var8 != null && az1Var8.e0();
                    if (z13) {
                        h0();
                    }
                    yz1 yz1Var6 = this.J7;
                    if (yz1Var6 != null) {
                        yz1Var6.e(0, false, true);
                    }
                    if (yw1Var4 != null) {
                        this.k2 = 0.0f;
                        arrayList7.add(ObjectAnimator.ofFloat(yw1Var4, (Property<yw1, Float>) property3, 0.0f));
                        arrayList7.add(ObjectAnimator.ofFloat(yw1Var4, (Property<yw1, Float>) property, 0.5f));
                        arrayList7.add(ObjectAnimator.ofFloat(yw1Var4, (Property<yw1, Float>) property2, 0.5f));
                    }
                    fx1 fx1Var7 = this.y2;
                    if (fx1Var7 != null) {
                        fx1Var7.setScaleY(1.0f);
                        fx1 fx1Var8 = this.y2;
                        if (z13) {
                            fx1Var8.setVisibility(0);
                            this.y2.setTag(1);
                            this.y2.setPivotX(hl.M(44.0f));
                            arrayList7.add(n(0.0f));
                            arrayList7.add(ObjectAnimator.ofFloat(this.y2, (Property<fx1, Float>) property3, 1.0f));
                            arrayList7.add(ObjectAnimator.ofFloat(this.y2, (Property<fx1, Float>) property, 1.0f));
                        } else {
                            fx1Var8.setTranslationX(0.0f);
                            this.y2.setAlpha(1.0f);
                            this.y2.setScaleX(1.0f);
                        }
                    }
                    this.h3.playTogether(arrayList7);
                    this.h3.setDuration(100L);
                    this.h3.addListener(new sw1(this, (byte) 5));
                    this.h3.start();
                    z2(0);
                    if (this.O3 != null && getVisibility() == 0) {
                        this.O3.V();
                    }
                    b3 = 5;
                }
                this.k3 = b3;
                this.g3 = new AnimatorSet();
                ArrayList arrayList8 = new ArrayList();
                if (aVar2.getVisibility() == 0) {
                    r152 = 0;
                    arrayList8.add(ObjectAnimator.ofFloat(cx1Var, (Property<cx1, Float>) property, 0.1f));
                    arrayList8.add(ObjectAnimator.ofFloat(cx1Var, (Property<cx1, Float>) property2, 0.1f));
                    arrayList8.add(ObjectAnimator.ofFloat(cx1Var, (Property<cx1, Float>) property3, 0.0f));
                } else {
                    r152 = 0;
                }
                yw1 yw1Var15 = this.T0;
                if (yw1Var15 != null && yw1Var15.getVisibility() == 0) {
                    yw1 yw1Var16 = this.T0;
                    float[] fArr28 = new float[1];
                    fArr28[r152] = 0.1f;
                    arrayList8.add(ObjectAnimator.ofFloat(yw1Var16, (Property<yw1, Float>) property, fArr28));
                    yw1 yw1Var17 = this.T0;
                    float[] fArr29 = new float[1];
                    fArr29[r152] = 0.1f;
                    arrayList8.add(ObjectAnimator.ofFloat(yw1Var17, (Property<yw1, Float>) property2, fArr29));
                    yw1 yw1Var18 = this.T0;
                    float[] fArr30 = new float[1];
                    fArr30[r152] = 0.0f;
                    arrayList8.add(ObjectAnimator.ofFloat(yw1Var18, (Property<yw1, Float>) property3, fArr30));
                }
                if (getSendButtonInternal().getVisibility() == 0) {
                    arrayList8.add(o(r152));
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
                arrayList8.add(ObjectAnimator.ofFloat(fz1Var, (Property<fz1, Float>) property, fArr34));
                float[] fArr35 = new float[1];
                fArr35[r152] = 1.0f;
                arrayList8.add(ObjectAnimator.ofFloat(fz1Var, (Property<fz1, Float>) property2, fArr35));
                float[] fArr36 = new float[1];
                fArr36[r152] = 1.0f;
                arrayList8.add(ObjectAnimator.ofFloat(fz1Var, (Property<fz1, Float>) property3, fArr36));
                setSlowModeButtonVisible(true);
                this.g3.playTogether(arrayList8);
                this.g3.setDuration(220L);
                this.g3.setInterpolator(v43.h);
                this.g3.addListener(new sw1(this, (byte) 6));
                this.g3.start();
            } else {
                fz1Var.setScaleX(1.0f);
                fz1Var.setScaleY(1.0f);
                fz1Var.setAlpha(1.0f);
                setSlowModeButtonVisible(true);
                cx1Var.setScaleX(0.1f);
                cx1Var.setScaleY(0.1f);
                cx1Var.setAlpha(0.0f);
                aVar2.setVisibility(8);
                getSendButtonInternal().setScaleX(0.1f);
                getSendButtonInternal().setScaleY(0.1f);
                getSendButtonInternal().setAlpha(0.0f);
                getSendButtonInternal().setVisibility(8);
                imageView4.setScaleX(0.1f);
                imageView4.setScaleY(0.1f);
                imageView4.setAlpha(0.0f);
                imageView4.setVisibility(8);
                yw1 yw1Var19 = this.T0;
                if (yw1Var19 == null || yw1Var19.getVisibility() != 0) {
                    i3 = 8;
                } else {
                    this.T0.setScaleX(0.1f);
                    this.T0.setScaleY(0.1f);
                    this.T0.setAlpha(0.0f);
                    i3 = 8;
                    this.T0.setVisibility(8);
                }
                if (lsbVar != null) {
                    lsbVar.setVisibility(i3);
                    if (this.O3 != null && getVisibility() == 0) {
                        this.O3.V();
                    }
                    z4 = false;
                    z2(0);
                    yz1 yz1Var7 = this.J7;
                    if (yz1Var7 != null) {
                        yz1Var7.e(0, false, false);
                    }
                    if (yw1Var4 != null) {
                        this.k2 = 0.0f;
                        yw1Var4.setAlpha(0.0f);
                        yw1Var4.setScaleX(0.5f);
                        yw1Var4.setScaleY(0.5f);
                    }
                } else {
                    z4 = false;
                }
                this.A2 = z4;
                az1 az1Var9 = this.O3;
                boolean z14 = az1Var9 != null && az1Var9.e0();
                if (z14) {
                    h0();
                }
                fx1 fx1Var9 = this.y2;
                if (fx1Var9 != null) {
                    if (z14) {
                        fx1Var9.setVisibility(0);
                        this.y2.setTag(1);
                    }
                    this.y2.setTranslationX(0.0f);
                    this.y2.setAlpha(1.0f);
                    this.y2.setScaleX(1.0f);
                    this.y2.setScaleY(1.0f);
                }
            }
        }
        ex1Var = ex1Var2;
        z3 = false;
        if (this.k6) {
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:100:0x03ef  */
    /* JADX WARN: Removed duplicated region for block: B:101:0x0383  */
    /* JADX WARN: Removed duplicated region for block: B:102:0x034b  */
    /* JADX WARN: Removed duplicated region for block: B:71:0x0349  */
    /* JADX WARN: Removed duplicated region for block: B:74:0x0358  */
    /* JADX WARN: Removed duplicated region for block: B:77:0x0380  */
    /* JADX WARN: Removed duplicated region for block: B:80:0x03af  */
    /* JADX WARN: Removed duplicated region for block: B:82:0x03ec  */
    /* JADX WARN: Removed duplicated region for block: B:85:0x03f6  */
    /* JADX WARN: Removed duplicated region for block: B:88:0x040b  */
    /* JADX WARN: Removed duplicated region for block: B:91:0x0418  */
    /* JADX WARN: Removed duplicated region for block: B:95:0x0433  */
    /* JADX WARN: Removed duplicated region for block: B:99:0x0412  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void P0(boolean z) {
        ArrayList arrayList;
        int i;
        wx1 wx1Var;
        ArrayList arrayList2;
        long j;
        AnimatorSet animatorSet;
        long j2;
        AnimatorSet animatorSet2;
        ep0 ep0Var;
        char c;
        AnimatorSet animatorSet3 = this.j3;
        if (animatorSet3 == null || !animatorSet3.isRunning()) {
            if (this.J1) {
                V1(true);
            }
            this.R3 = null;
            this.Q3 = null;
            this.S3 = null;
            this.T3 = null;
            pkc pkcVar = this.g1;
            if (pkcVar != null) {
                pkcVar.a(true);
            }
            cx1 cx1Var = this.c1;
            if (cx1Var != null) {
                cx1Var.setVisibility(0);
            }
            tw1 tw1Var = this.R4;
            tw1 tw1Var2 = this.N4;
            tw1 tw1Var3 = this.P4;
            Property property = View.SCALE_Y;
            Property property2 = View.SCALE_X;
            ww1 ww1Var = this.R0;
            Property property3 = View.ALPHA;
            yw1 yw1Var = this.g2;
            if (z) {
                if (yw1Var != null) {
                    this.k2 = 0.0f;
                    yw1Var.setAlpha(0.0f);
                    yw1Var.setScaleX(0.0f);
                    yw1Var.setScaleY(0.0f);
                }
                this.n = 0.0f;
                this.h = 0.0f;
                x2();
                this.j3 = new AnimatorSet();
                ArrayList arrayList3 = new ArrayList();
                arrayList3.add(ObjectAnimator.ofFloat(ww1Var, tw1Var3, this.B0 ? 0.5f : 1.0f));
                arrayList3.add(ObjectAnimator.ofFloat(ww1Var, tw1Var2, 1.0f));
                arrayList3.add(ObjectAnimator.ofFloat(this.h1, (Property<s59, Float>) property3, 0.0f));
                arrayList3.add(ObjectAnimator.ofFloat(this.h1, (Property<s59, Float>) property2, 0.0f));
                arrayList3.add(ObjectAnimator.ofFloat(this.h1, (Property<s59, Float>) property, 0.0f));
                arrayList3.add(ObjectAnimator.ofFloat(this.f1, (Property<uw1, Float>) property3, 0.0f));
                if (yw1Var != null) {
                    ViewPropertyAnimator viewPropertyAnimator = this.f2;
                    if (viewPropertyAnimator != null) {
                        viewPropertyAnimator.cancel();
                        this.f2 = null;
                    }
                    this.k2 = 1.0f;
                    arrayList3.add(ObjectAnimator.ofFloat(yw1Var, (Property<yw1, Float>) property3, 1.0f));
                    arrayList3.add(ObjectAnimator.ofFloat(yw1Var, (Property<yw1, Float>) property2, 1.0f));
                    arrayList3.add(ObjectAnimator.ofFloat(yw1Var, (Property<yw1, Float>) property, 1.0f));
                }
                arrayList3.add(ObjectAnimator.ofFloat(this.F0, (Property<wx1, Float>) property3, 1.0f));
                arrayList3.add(ObjectAnimator.ofFloat(this.F0, tw1Var, 0.0f));
                l lVar = this.D2;
                if (lVar != null) {
                    arrayList3.add(ObjectAnimator.ofFloat(lVar, (Property<l, Float>) property3, 0.0f));
                    this.D2.f();
                }
                this.j3.playTogether(arrayList3);
                ep0 ep0Var2 = this.m0;
                if (ep0Var2 != null) {
                    ep0Var2.setAlpha(0.0f);
                    this.m0.setScaleY(0.0f);
                    this.m0.setScaleX(0.0f);
                    this.j3.playTogether(ObjectAnimator.ofFloat(this.m0, (Property<ep0, Float>) property3, 1.0f), ObjectAnimator.ofFloat(this.m0, (Property<ep0, Float>) property2, 1.0f), ObjectAnimator.ofFloat(this.m0, (Property<ep0, Float>) property, 1.0f));
                }
                this.j3.setDuration(150L);
                this.j3.addListener(new sw1(this, (byte) 4));
            } else {
                boolean z2 = this.z5;
                s59 s59Var = this.h1;
                if (s59Var != null && !z2) {
                    s59Var.d();
                }
                AnimatorSet animatorSet4 = new AnimatorSet();
                ArrayList arrayList4 = new ArrayList();
                boolean z3 = this.d1;
                long j3 = 600;
                Property property4 = View.TRANSLATION_X;
                if (z3) {
                    arrayList4.add(ObjectAnimator.ofFloat(this.g1, (Property<pkc, Float>) property3, 0.0f));
                    arrayList4.add(ObjectAnimator.ofFloat(this.g1, (Property<pkc, Float>) property4, -hl.M(20.0f)));
                    arrayList4.add(ObjectAnimator.ofFloat(this.F0, tw1Var, 0.0f));
                    l lVar2 = this.D2;
                    if (lVar2 != null) {
                        arrayList4.add(ObjectAnimator.ofFloat(lVar2, (Property<l, Float>) property3, 0.0f));
                        this.D2.f();
                    }
                    animatorSet4.playTogether(arrayList4);
                    float f = this.s;
                    wx1 wx1Var2 = this.F0;
                    if (f == 1.0f) {
                        animatorSet4.playTogether(ObjectAnimator.ofFloat(wx1Var2, (Property<wx1, Float>) property3, 1.0f));
                    } else {
                        ObjectAnimator ofFloat = ObjectAnimator.ofFloat(wx1Var2, (Property<wx1, Float>) property3, 1.0f);
                        ofFloat.setStartDelay(750L);
                        ofFloat.setDuration(200L);
                        animatorSet4.playTogether(ofFloat);
                    }
                } else {
                    wx1 wx1Var3 = this.F0;
                    if (wx1Var3 == null || this.s != 1.0f || z2) {
                        this.H = 0.0f;
                        B2();
                        if (z2 && (wx1Var = this.F0) != null) {
                            wx1Var.setAlpha(0.0f);
                        }
                        ObjectAnimator ofFloat2 = ObjectAnimator.ofFloat(this.F0, (Property<wx1, Float>) property3, 1.0f);
                        arrayList = arrayList4;
                        ofFloat2.setStartDelay(z2 ? 600L : 750L);
                        ofFloat2.setDuration(z2 ? 360L : 200L);
                        if (z2) {
                            ofFloat2.setInterpolator(v43.g);
                        }
                        i = 1;
                        animatorSet4.playTogether(ofFloat2);
                    } else {
                        wx1Var3.setAlpha(1.0f);
                        this.H = 0.0f;
                        B2();
                        arrayList = arrayList4;
                        i = 1;
                    }
                    if (z2) {
                        arrayList2 = arrayList;
                    } else {
                        l99 l99Var = this.i1;
                        float[] fArr = new float[i];
                        fArr[0] = 0.0f;
                        ObjectAnimator ofFloat3 = ObjectAnimator.ofFloat(l99Var, (Property<l99, Float>) property3, fArr);
                        arrayList2 = arrayList;
                        arrayList2.add(ofFloat3);
                        l99 l99Var2 = this.i1;
                        float[] fArr2 = new float[i];
                        fArr2[0] = -hl.M(20.0f);
                        arrayList2.add(ObjectAnimator.ofFloat(l99Var2, (Property<l99, Float>) property4, fArr2));
                    }
                    l lVar3 = this.D2;
                    if (lVar3 != null) {
                        float[] fArr3 = new float[i];
                        fArr3[0] = 0.0f;
                        arrayList2.add(ObjectAnimator.ofFloat(lVar3, (Property<l, Float>) property3, fArr3));
                        this.D2.f();
                    }
                    animatorSet4.playTogether(arrayList2);
                }
                animatorSet4.setDuration(200L);
                if (z2) {
                    this.F = 0.0f;
                    this.B7 = Math.max(this.B7, SystemClock.uptimeMillis() + 270);
                    if (yw1Var != null) {
                        ViewPropertyAnimator viewPropertyAnimator2 = this.f2;
                        if (viewPropertyAnimator2 != null) {
                            viewPropertyAnimator2.cancel();
                            this.f2 = null;
                        }
                        this.k2 = 0.0f;
                        yw1Var.setAlpha(0.0f);
                    }
                    s2();
                    j = 260;
                    hl.e3(new pv1(this, (byte) 8), 260L);
                } else {
                    j = 260;
                    if (yw1Var != null) {
                        ViewPropertyAnimator viewPropertyAnimator3 = this.f2;
                        if (viewPropertyAnimator3 != null) {
                            viewPropertyAnimator3.cancel();
                            this.f2 = null;
                        }
                        this.k2 = 0.0f;
                        yw1Var.setAlpha(0.0f);
                        yw1Var.setScaleX(0.0f);
                        yw1Var.setScaleY(0.0f);
                        animatorSet = new AnimatorSet();
                        this.k2 = 1.0f;
                        j2 = 260;
                        animatorSet.playTogether(ObjectAnimator.ofFloat(yw1Var, (Property<yw1, Float>) property3, 1.0f), ObjectAnimator.ofFloat(yw1Var, (Property<yw1, Float>) property2, 1.0f), ObjectAnimator.ofFloat(yw1Var, (Property<yw1, Float>) property, 1.0f));
                        animatorSet.setDuration(150L);
                        this.n = 0.0f;
                        this.h = !z2 ? 0.6f : 0.0f;
                        x2();
                        AnimatorSet animatorSet5 = new AnimatorSet();
                        float f2 = z2 ? 0.6f : 0.0f;
                        animatorSet2 = animatorSet;
                        animatorSet5.playTogether(ObjectAnimator.ofFloat(this.h1, (Property<s59, Float>) property3, 0.0f), ObjectAnimator.ofFloat(this.h1, (Property<s59, Float>) property2, f2), ObjectAnimator.ofFloat(this.h1, (Property<s59, Float>) property, f2), ObjectAnimator.ofFloat(ww1Var, tw1Var3, !this.B0 ? 0.5f : 1.0f), ObjectAnimator.ofFloat(ww1Var, tw1Var2, 1.0f));
                        ep0Var = this.m0;
                        if (ep0Var != null) {
                            ep0Var.setAlpha(0.0f);
                            this.m0.setScaleY(0.0f);
                            this.m0.setScaleX(0.0f);
                            animatorSet5.playTogether(ObjectAnimator.ofFloat(this.m0, (Property<ep0, Float>) property3, 1.0f), ObjectAnimator.ofFloat(this.m0, (Property<ep0, Float>) property2, 1.0f), ObjectAnimator.ofFloat(this.m0, (Property<ep0, Float>) property, 1.0f));
                        }
                        animatorSet5.setDuration(!z2 ? j2 : 150L);
                        if (z2) {
                            animatorSet5.setInterpolator(v43.g);
                            j3 = 0;
                        }
                        animatorSet5.setStartDelay(j3);
                        AnimatorSet animatorSet6 = new AnimatorSet();
                        this.j3 = animatorSet6;
                        if (z2) {
                            c = 0;
                        } else {
                            this.B5 = animatorSet5;
                            c = 0;
                            this.C5 = false;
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
                        this.j3.addListener(new f(this));
                    }
                }
                j2 = j;
                animatorSet = null;
                this.n = 0.0f;
                this.h = !z2 ? 0.6f : 0.0f;
                x2();
                AnimatorSet animatorSet52 = new AnimatorSet();
                if (z2) {
                }
                animatorSet2 = animatorSet;
                animatorSet52.playTogether(ObjectAnimator.ofFloat(this.h1, (Property<s59, Float>) property3, 0.0f), ObjectAnimator.ofFloat(this.h1, (Property<s59, Float>) property2, f2), ObjectAnimator.ofFloat(this.h1, (Property<s59, Float>) property, f2), ObjectAnimator.ofFloat(ww1Var, tw1Var3, !this.B0 ? 0.5f : 1.0f), ObjectAnimator.ofFloat(ww1Var, tw1Var2, 1.0f));
                ep0Var = this.m0;
                if (ep0Var != null) {
                }
                animatorSet52.setDuration(!z2 ? j2 : 150L);
                if (z2) {
                }
                animatorSet52.setStartDelay(j3);
                AnimatorSet animatorSet62 = new AnimatorSet();
                this.j3 = animatorSet62;
                if (z2) {
                }
                if (animatorSet2 == null) {
                }
                this.j3.addListener(new f(this));
            }
            AnimatorSet animatorSet7 = this.j3;
            if (animatorSet7 != null) {
                animatorSet7.start();
            }
            l lVar4 = this.D2;
            if (lVar4 != null) {
                lVar4.invalidate();
            }
        }
    }

    public final void P1() {
        AccessibilityManager accessibilityManager = (AccessibilityManager) this.D3.getSystemService("accessibility");
        if (this.F0 == null || accessibilityManager.isTouchExplorationEnabled()) {
            return;
        }
        try {
            this.F0.requestFocus();
        } catch (Exception e) {
            ed4.g(e, true);
        }
    }

    public final void P2(int i) {
        byte b;
        if (this.l1) {
            return;
        }
        if (this.r1 != null || ef7.e1().getBoolean("asr_live_text", true)) {
            wrc wrcVar = this.r1;
            byte b2 = 9;
            if (wrcVar != null && wrcVar.K && ((b = wrcVar.c) == 2 || b == 4)) {
                if (i != 1 && i != 2 && i != 4 && i != 5) {
                    hl.d3(new pv1(this, b2));
                    return;
                }
                wrcVar.k("field: record state " + i, true);
                return;
            }
            if (wrcVar == null || wrcVar.c != 3) {
                if (i == 0) {
                    hl.d3(new pv1(this, b2));
                    return;
                } else {
                    if (wrcVar != null) {
                        wrcVar.k("record state " + i, true);
                        return;
                    }
                    return;
                }
            }
            if (i == 1 || i == 2 || i == 4 || i == 5 || i == 0) {
                wrcVar.k("review: record state " + i, true);
            }
        }
    }

    public final void Q() {
        if (this.V0 != null) {
            Point point = hl.q;
            int i = point.x > point.y ? this.n3 : this.m3;
            int M = ((((this.d2 - hl.m) - hl.n) - hl.M(6.0f)) - org.telegram.ui.ActionBar.a.getCurrentActionBarHeight()) - getHeight();
            if (this.G2 == 2) {
                M = Math.min(M, hl.M(175.0f) + i);
            }
            int i2 = this.V0.getLayoutParams().height;
            if (i2 != M) {
                AnimatorSet animatorSet = this.q4;
                if (animatorSet != null) {
                    animatorSet.cancel();
                    this.q4 = null;
                }
                this.s4 = M;
                byte b = 1;
                sx1 sx1Var = this.i4;
                if (i2 > M) {
                    pv1 pv1Var = new pv1(this, (byte) 27);
                    this.V0.setLayerType(2, null);
                    if (this.w) {
                        this.x = pv1Var;
                    } else {
                        AnimatorSet animatorSet2 = new AnimatorSet();
                        g7d g7dVar = this.I7;
                        int i3 = this.s4 - i;
                        if (g7dVar != null) {
                            animatorSet2.playTogether(ValueAnimator.ofInt(-i3), ValueAnimator.ofInt(-(this.s4 - i)));
                        } else {
                            animatorSet2.playTogether(ObjectAnimator.ofInt(this, sx1Var, -i3), ObjectAnimator.ofInt(this.V0, sx1Var, -(this.s4 - i)));
                            ((ObjectAnimator) animatorSet2.getChildAnimations().get(0)).addUpdateListener(new tv1(this, (byte) 3));
                        }
                        animatorSet2.setDuration(300L);
                        animatorSet2.setInterpolator(v43.f);
                        animatorSet2.addListener(new v5(this, pv1Var, (byte) 9));
                        this.q4 = animatorSet2;
                        animatorSet2.start();
                    }
                } else {
                    if (this.I7 == null) {
                        this.V0.getLayoutParams().height = this.s4;
                    }
                    this.b2.requestLayout();
                    wx1 wx1Var = this.F0;
                    if (wx1Var != null) {
                        int selectionStart = wx1Var.getSelectionStart();
                        int selectionEnd = this.F0.getSelectionEnd();
                        wx1 wx1Var2 = this.F0;
                        wx1Var2.setText(wx1Var2.getText());
                        this.F0.setSelection(selectionStart, selectionEnd);
                    }
                    AnimatorSet animatorSet3 = new AnimatorSet();
                    g7d g7dVar2 = this.I7;
                    int i4 = this.s4 - i;
                    if (g7dVar2 != null) {
                        animatorSet3.playTogether(ValueAnimator.ofInt(-i4), ValueAnimator.ofInt(-(this.s4 - i)));
                    } else {
                        animatorSet3.playTogether(ObjectAnimator.ofInt(this, sx1Var, -i4), ObjectAnimator.ofInt(this.V0, sx1Var, -(this.s4 - i)));
                        ((ObjectAnimator) animatorSet3.getChildAnimations().get(0)).addUpdateListener(new tv1(this, (byte) 4));
                    }
                    animatorSet3.setDuration(300L);
                    animatorSet3.setInterpolator(v43.f);
                    animatorSet3.addListener(new sw1(this, b));
                    this.q4 = animatorSet3;
                    this.V0.setLayerType(2, null);
                    animatorSet3.start();
                }
                g7d g7dVar3 = this.I7;
                if (g7dVar3 != null) {
                    ((k7d) g7dVar3).h(M);
                }
            }
        }
    }

    public final void Q0() {
        A1();
        this.R3 = null;
        this.Q3 = null;
        this.S3 = null;
        this.T3 = null;
        pkc pkcVar = this.g1;
        if (pkcVar != null) {
            pkcVar.a(true);
        }
        l99 l99Var = this.i1;
        if (l99Var != null) {
            l99Var.setAlpha(1.0f);
            this.i1.setTranslationX(0.0f);
        }
        pkc pkcVar2 = this.g1;
        if (pkcVar2 != null) {
            pkcVar2.setAlpha(1.0f);
            this.g1.setTranslationX(0.0f);
        }
        wx1 wx1Var = this.F0;
        if (wx1Var != null) {
            wx1Var.setAlpha(1.0f);
            this.H = 0.0f;
            B2();
            this.F0.requestFocus();
        }
        uw1 uw1Var = this.f1;
        if (uw1Var != null) {
            uw1Var.setVisibility(8);
        }
        Y0();
    }

    public final void Q1(CharSequence charSequence, boolean z) {
        wx1 wx1Var = this.F0;
        if (wx1Var != null) {
            this.G3 = true;
            wx1Var.setText(charSequence);
            this.F0.g(true);
            wx1 wx1Var2 = this.F0;
            wx1Var2.setSelection(wx1Var2.getText().length());
            this.G3 = false;
            az1 az1Var = this.O3;
            if (az1Var != null) {
                az1Var.R0(this.F0.getText(), true, z);
            }
        }
    }

    public final void Q2() {
        if ((this.r1 == null && !h7f.a()) || this.N2 || this.l1) {
            return;
        }
        E0().u();
    }

    public final void R() {
        this.P7 = D(true);
        t0();
        float D = D(false);
        if (this.O7 != D) {
            this.O7 = D;
            f1(D);
        }
    }

    public void R0(boolean z) {
        if (this.v2 == null || !this.U3) {
            return;
        }
        iw1 iw1Var = this.W;
        if (iw1Var != null) {
            hl.r(iw1Var);
        }
        this.U3 = false;
        this.V3 = false;
        if (this.W3) {
            this.L7.a(false, z);
        }
    }

    public final void R1(boolean z, boolean z2) {
        this.w3 = z;
        P(z2);
    }

    public final void S() {
        float f = this.L7.e;
        if (this.v2 != null) {
            float measuredHeight = getMeasuredHeight() - this.K7.f;
            this.v2.setTranslationY(measuredHeight - (r4.getMeasuredHeight() * f));
            this.v2.setVisibility(f > 0.0f ? 0 : 8);
        }
        boolean z = f > 0.0f;
        if (this.h7 != z) {
            uw1 uw1Var = this.o2;
            FrameLayout.LayoutParams layoutParams = (FrameLayout.LayoutParams) uw1Var.getLayoutParams();
            int i = z ? this.v2.getLayoutParams().height : 0;
            layoutParams.topMargin = i;
            layoutParams.topMargin = hl.M(9.0f) + i;
            uw1Var.setLayoutParams(layoutParams);
            this.h7 = z;
            setMinimumHeight(hl.M(44.0f) + (z ? this.v2.getLayoutParams().height : 0));
            if (this.o4) {
                if (this.G2 == 0) {
                    a2(false, true, false, true);
                } else {
                    Q();
                }
            }
        }
    }

    /* JADX WARN: Code restructure failed: missing block: B:12:0x0041, code lost:
    
        if ((r3.getLineRight(0) + r0) >= ((r5.getWidth() - r5.getPaddingLeft()) - r5.getPaddingRight())) goto L16;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final boolean S0() {
        wx1 wx1Var = this.F0;
        if (wx1Var != null) {
            if (TextUtils.isEmpty(wx1Var.getCaption())) {
                wx1 wx1Var2 = this.F0;
                int M = hl.M(44.0f);
                Layout layout = wx1Var2.getLayout();
                if (layout != null) {
                    if (layout.getLineCount() > 0) {
                        if (layout.getLineCount() <= 1) {
                        }
                    }
                }
            }
        }
        return xd6.a0;
    }

    public void S1(float f, float f2, float f3, boolean z) {
        int M;
        float f4 = 1.0f - f3;
        float f5 = f * f4;
        float f6 = f2 * f4;
        this.r = (f3 * 0.5f) + 0.5f;
        this.s = f3;
        x2();
        float f7 = -f5;
        this.R0.setTranslationX(f7);
        if (this.F0 == null) {
            M = 0;
        } else {
            int M2 = hl.M(40.0f);
            vba vbaVar = this.q0;
            M = M2 + ((vbaVar == null || vbaVar.getVisibility() != 0) ? 0 : hl.M(18.0f));
        }
        this.I = f7 - (M * f4);
        s59 s59Var = this.h1;
        if (s59Var != null) {
            s59Var.setTranslationX(f7);
        }
        RecordCircle recordCircle = this.C2;
        if (recordCircle != null) {
            recordCircle.setTranslationX(f6);
        }
        l lVar = this.D2;
        if (lVar != null) {
            lVar.setTranslationX(f6);
        }
        LinearLayout linearLayout = this.d;
        if (linearLayout != null) {
            linearLayout.setTranslationX(f7);
        }
        uw1 uw1Var = this.p2;
        uw1Var.setTranslationX(f6);
        this.z1 = f3;
        uw1Var.setAlpha((1.0f - this.y1) * f3);
        ImageView imageView = this.l2;
        if (imageView != null) {
            imageView.setAlpha(imageView.getScaleX() > 0.7f ? f3 : 0.0f);
        }
        boolean z2 = true;
        if (z && f3 != 1.0f) {
            z2 = false;
        }
        this.K = z2;
        this.E = f6;
        this.G = f3;
        s2();
        B2();
        float f8 = f5 * f4;
        if (this.J != f8) {
            this.J = f8;
            l99 l99Var = this.i1;
            if (l99Var != null) {
                l99Var.setTranslationX(f8);
                this.i1.invalidate();
            }
        }
        if (this.F0 != null) {
            float S1 = hl.S1(0.88f, 1.0f, f3);
            this.F0.setPivotX(0.0f);
            this.F0.setPivotY(r9.getMeasuredHeight() / 2.0f);
            this.F0.setScaleX(S1);
            this.F0.setScaleY(S1);
            this.F0.setHintRightOffset(hl.V1(f3, hl.M(60.0f), 0));
        }
    }

    public final void T() {
        cv1 cv1Var = this.E3;
        if (cv1Var != null) {
            qu6.d0(this.R).U1(cv1Var.a(), cv1Var.M5(cv1Var.F5), "", null, null, null, null, 0L, false, true, null);
        }
        setRichDraftPreview(null);
    }

    public final boolean T0() {
        return this.O2 != null;
    }

    public final void U() {
        hl.u1(this.F0);
    }

    public final boolean U0() {
        return this.X0 || this.Y0;
    }

    public final void U1(boolean z) {
        int i;
        if (this.T7 == z) {
            return;
        }
        this.T7 = z;
        this.g2.setVisibility(z ? 8 : 0);
        if (z) {
            hl.C2(this.x2);
            i = 4;
        } else {
            i = 1;
        }
        a aVar = this.a1;
        aVar.setImportantForAccessibility(i);
        aVar.invalidate();
        if (z) {
            this.c1.setVisibility(8);
        } else {
            z1();
            this.d0 = -1;
            NumberTextView numberTextView = this.c0;
            if (numberTextView != null) {
                numberTextView.setVisibility(8);
            }
        }
        z2(this.l7);
        P(false);
    }

    public final AnimatorSet U2() {
        a aVar = this.a1;
        if (aVar == null) {
            return null;
        }
        AnimatorSet animatorSet = new AnimatorSet();
        animatorSet.playTogether(ObjectAnimator.ofFloat(aVar, (Property<a, Float>) View.ALPHA, 0.0f, 1.0f), ObjectAnimator.ofFloat(aVar, (Property<a, Float>) View.SCALE_X, 0.6f, 1.0f), ObjectAnimator.ofFloat(aVar, (Property<a, Float>) View.SCALE_Y, 0.6f, 1.0f));
        animatorSet.setStartDelay(60L);
        animatorSet.setDuration(200L);
        animatorSet.setInterpolator(v43.g);
        return animatorSet;
    }

    public final void V() {
        if (this.m2 != null) {
            return;
        }
        yw1 yw1Var = new yw1(this, getContext(), (byte) 2);
        this.m2 = yw1Var;
        ne9 ne9Var = new ne9(getContext());
        this.J2 = ne9Var;
        yw1Var.setImageDrawable(ne9Var);
        ne9 ne9Var2 = this.J2;
        int i = xrb.Nl;
        PorterDuff.Mode mode = PorterDuff.Mode.MULTIPLY;
        trb trbVar = this.K4;
        vsb.x(this, ne9Var2, i, trbVar, mode);
        this.J2.a(R.drawable.input_bot2, false);
        this.m2.setScaleType(ImageView.ScaleType.CENTER);
        yw1 yw1Var2 = this.m2;
        int i2 = xrb.i6;
        vsb.R(yw1Var2, xrb.f0(J0(i2), 1, -1), null, vsb.M(i2), trbVar);
        this.m2.setVisibility(8);
        hl.U3(this.m2, false, 0.1f, true, false);
        this.e2.addView(this.m2, 0, rwe.o(44, 44));
        this.m2.setOnClickListener(new sv1(this, (byte) 19));
    }

    public final boolean V0(View view) {
        return view == this.w2 || view == this.V0;
    }

    public final void V1(boolean z) {
        ValueAnimator valueAnimator = this.P1;
        if (valueAnimator != null) {
            valueAnimator.cancel();
            this.P1 = null;
        }
        if (z) {
            float f = this.O1;
            if (f != 0.0f) {
                ValueAnimator ofFloat = ValueAnimator.ofFloat(f, 0.0f);
                this.P1 = ofFloat;
                ofFloat.addUpdateListener(new tv1(this, (byte) 1));
                this.P1.setDuration(200L);
                this.P1.setInterpolator(v43.g);
                this.P1.start();
                return;
            }
        }
        this.O1 = 0.0f;
        ha2 G0 = G0();
        if (G0 != null) {
            G0.setInputBubbleExtraAlpha(1.0f);
        }
        uw1 uw1Var = this.f1;
        if (uw1Var != null) {
            uw1Var.invalidate();
        }
    }

    public final void W() {
        if (this.m0 == null) {
            ep0 ep0Var = new ep0(getContext());
            this.m0 = ep0Var;
            ep0Var.setOnClickListener(new sv1(this, (byte) 10));
            this.n2.addView(this.m0, rwe.d(-2, 32.0f, 83, 8.0f, 6.0f, 8.0f, 6.0f));
            hl.U3(this.m0, false, 1.0f, true, false);
            ep0 ep0Var2 = this.m0;
            if (!ep0Var2.f) {
                ep0Var2.f = true;
                ep0Var2.h = 1.0f;
                ep0Var2.requestLayout();
                ep0Var2.invalidate();
            }
        }
    }

    public final boolean W0() {
        return this.u3 && ChatActivityEnterView.this.j5;
    }

    public final void W1(CharSequence charSequence, boolean z) {
        this.e = charSequence;
        this.f = null;
        y2(z);
    }

    public final boolean X0() {
        if (this.u3) {
            return true;
        }
        AnimatorSet animatorSet = this.i3;
        return (animatorSet == null || !animatorSet.isRunning() || this.Z2) ? false : true;
    }

    public final void X1(boolean z, boolean z2) {
        String M0;
        cx1 cx1Var = this.c1;
        if (cx1Var == null) {
            return;
        }
        this.d1 = z;
        if (z2) {
            SharedPreferences e1 = ef7.e1();
            boolean z3 = false;
            if (ig3.y(this.F3)) {
                TLRPC.Chat M02 = ef7.s1(this.S.a).M0(Long.valueOf(-this.F3));
                if (gd2.T(M02) && !M02.megagroup) {
                    z3 = true;
                }
            }
            e1.edit().putBoolean(z3 ? "currentModeVideoChannel" : "currentModeVideo", z).apply();
        }
        cx1Var.j(this.d1 ? jz1.b : jz1.a, z2);
        cx1Var.setContentDescription(xd6.M0(this.d1 ? 2131754731 : 2131754729, null));
        if (k0()) {
            M0 = xd6.M0(2131754870, null);
        } else {
            M0 = xd6.M0(this.d1 ? 2131754731 : 2131754729, null);
        }
        this.a1.setContentDescription(M0);
        m0();
        cz1 cz1Var = this.a2;
        if (cz1Var != null) {
            cz1Var.d(k0());
        }
        cx1Var.sendAccessibilityEvent(8);
    }

    public final void Y() {
        if (this.c0 != null) {
            return;
        }
        NumberTextView numberTextView = new NumberTextView(getContext());
        this.c0 = numberTextView;
        numberTextView.setVisibility(8);
        this.c0.setTextSize(15);
        this.c0.setTextColor(J0(xrb.y6));
        this.c0.setTypeface(hl.o());
        this.c0.setCenterAlign(true);
        addView(this.c0, Math.min(2, getChildCount()), rwe.d(44, 20.0f, 85, 3.0f, 0.0f, 0.0f, 44.0f));
    }

    public final void Y1(a77 a77Var, ru1 ru1Var, a77 a77Var2) {
        a77 a77Var3;
        cv1 cv1Var = this.E3;
        boolean z = (cv1Var == null || !cv1Var.T7() || this.J3 == a77Var2) ? false : true;
        if (a77Var != null) {
            if (this.L3 == null && (a77Var3 = this.b3) != this.I3) {
                this.L3 = a77Var3;
            }
            this.I3 = a77Var;
            this.K3 = ru1Var;
            this.J3 = a77Var2;
            if (cv1Var == null || !cv1Var.x4 || cv1Var.m4 != a77Var) {
                K1(a77Var, true, true);
            }
        } else if (this.I3 == this.b3) {
            this.I3 = null;
            this.J3 = null;
            this.K3 = null;
            K1(this.L3, true, false);
            this.L3 = null;
        } else {
            this.I3 = null;
            this.K3 = null;
            this.J3 = null;
        }
        M(true);
        az1 az1Var = this.O3;
        TL_stories.StoryItem F0 = az1Var != null ? az1Var.F0() : null;
        MediaController z2 = MediaController.z();
        a77 threadMessage = getThreadMessage();
        z2.r1 = a77Var;
        z2.s1 = threadMessage;
        z2.t1 = F0;
        y2(z);
    }

    public final void Z(boolean z) {
        if (this.u2 != null) {
            return;
        }
        ex1 ex1Var = new ex1(this, getContext(), this.K4);
        this.u2 = ex1Var;
        ex1Var.setContentDescription(xd6.M0(2131751231, null));
        if (z) {
            c3f.a(this.u2);
        }
        this.o2.addView(this.u2, rwe.e(44, 44, 85));
    }

    public final boolean Z0() {
        return c() || this.N7.f;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final void Z1(int i, boolean z) {
        byte b = 0;
        boolean z2 = i != 0;
        if (z2 != (this.G2 != 0)) {
            ValueAnimator valueAnimator = this.w0;
            if (valueAnimator != null) {
                valueAnimator.removeAllListeners();
                this.w0.cancel();
            }
            if (z) {
                ValueAnimator ofFloat = ValueAnimator.ofFloat(this.x0, z2 ? 1.0f : 0.0f);
                this.w0 = ofFloat;
                ofFloat.addUpdateListener(new tv1(this, (byte) 5));
                this.w0.addListener(new rw1(this, z2, b));
                this.w0.setDuration(220L);
                this.w0.setInterpolator(v43.f);
                this.w0.start();
            } else {
                this.x0 = z2 ? 1.0f : 0.0f;
                py1 py1Var = this.V0;
                if (py1Var != null) {
                    py1Var.Z();
                }
            }
        }
        this.G2 = i;
    }

    @Override // vib
    public final boolean a() {
        on3 on3Var = this.j1;
        return on3Var != null && on3Var.s();
    }

    public final void a0() {
        py1 py1Var = this.V0;
        if (py1Var != null && py1Var.d1 != wec.t0) {
            this.c2.removeView(py1Var);
            py1Var = null;
            this.V0 = null;
        }
        if (py1Var != null) {
            return;
        }
        py1 py1Var2 = new py1(this, this.E3, this.x3, getContext(), this.S2, this.b2, this.i6, this.K4, this.U0, this.I7 != null);
        this.V0 = py1Var2;
        py1Var2.w0 = true;
        if (!this.i6) {
            py1Var2.updateColors();
        }
        this.V0.H(true, this.y3, this.z3, true);
        this.V0.setVisibility(8);
        this.V0.setShowing(false);
        if (this.I7 != null) {
            py1 py1Var3 = this.V0;
            py1Var3.x0 = false;
            py1Var3.setShouldDrawBackground(false);
            this.V0.W0 = true;
        }
        this.V0.setDelegate(new ty1(this));
        this.V0.setDragListener(new ahc(this));
        py1 py1Var4 = this.V0;
        if (py1Var4 != null) {
            py1Var4.J(-this.F3, !this.A0, !this.b);
        }
        w();
        J();
    }

    public final boolean a1() {
        View view = this.v2;
        return view != null && view.getVisibility() == 0;
    }

    public final void a2(boolean z, boolean z2, boolean z3, boolean z4) {
        final byte b = 1;
        hb hbVar = this.V;
        if ((hbVar != null && hbVar.f) || this.a4 || this.V0 == null) {
            return;
        }
        if (z3 || this.o4 != z) {
            this.o4 = z;
            az1 az1Var = this.O3;
            if (az1Var != null) {
                az1Var.Z0();
            }
            Point point = hl.q;
            final int i = point.x > point.y ? this.n3 : this.m3;
            AnimatorSet animatorSet = this.q4;
            if (animatorSet != null) {
                animatorSet.cancel();
                this.q4 = null;
            }
            boolean z5 = this.o4;
            byte b2 = 3;
            pn pnVar = this.z4;
            byte b3 = 2;
            sx1 sx1Var = this.i4;
            final byte b4 = 0;
            rqa rqaVar = this.b2;
            if (z5) {
                if (z4) {
                    lq7.e().k(lq7.j1, 1);
                }
                int height = rqaVar.getHeight();
                this.d2 = height;
                int M = ((((height - hl.m) - hl.n) - hl.M(6.0f)) - org.telegram.ui.ActionBar.a.getCurrentActionBarHeight()) - getHeight();
                this.s4 = M;
                if (this.G2 == 2) {
                    this.s4 = Math.min(M, hl.M(175.0f) + i);
                }
                if (this.I7 == null) {
                    this.V0.getLayoutParams().height = this.s4;
                }
                rqaVar.requestLayout();
                if (this.i6) {
                    rqaVar.setForeground(new ab1(this));
                }
                wx1 wx1Var = this.F0;
                if (wx1Var != null) {
                    int selectionStart = wx1Var.getSelectionStart();
                    int selectionEnd = this.F0.getSelectionEnd();
                    wx1 wx1Var2 = this.F0;
                    wx1Var2.setText(wx1Var2.getText());
                    this.F0.setSelection(selectionStart, selectionEnd);
                }
                if (z2) {
                    AnimatorSet animatorSet2 = new AnimatorSet();
                    g7d g7dVar = this.I7;
                    int i2 = this.s4 - i;
                    if (g7dVar != null) {
                        animatorSet2.playTogether(ValueAnimator.ofInt(-i2), ValueAnimator.ofInt(-(this.s4 - i)), ObjectAnimator.ofFloat(this.u4, "animationProgress", 1.0f));
                    } else {
                        animatorSet2.playTogether(ObjectAnimator.ofInt(this, sx1Var, -i2), ObjectAnimator.ofInt(this.V0, sx1Var, -(this.s4 - i)), ObjectAnimator.ofFloat(this.u4, "animationProgress", 1.0f));
                    }
                    animatorSet2.setDuration(300L);
                    animatorSet2.setInterpolator(v43.f);
                    if (this.I7 == null) {
                        ((ObjectAnimator) animatorSet2.getChildAnimations().get(0)).addUpdateListener(new ValueAnimator.AnimatorUpdateListener(this) { // from class: gw1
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
                                        int i4 = ChatActivityEnterView.X7;
                                        chatActivityEnterView.r4 = Math.abs(chatActivityEnterView.getTranslationY() / (-(chatActivityEnterView.s4 - i3)));
                                        chatActivityEnterView.b2.invalidate();
                                        break;
                                    default:
                                        int i5 = ChatActivityEnterView.X7;
                                        chatActivityEnterView.r4 = chatActivityEnterView.getTranslationY() / (-(chatActivityEnterView.s4 - i3));
                                        chatActivityEnterView.b2.invalidate();
                                        break;
                                }
                            }
                        });
                    }
                    animatorSet2.addListener(new sw1(this, b3));
                    this.q4 = animatorSet2;
                    this.V0.setLayerType(2, null);
                    pnVar.d();
                    this.r4 = 0.0f;
                    rqaVar.invalidate();
                    animatorSet2.start();
                } else {
                    this.r4 = 1.0f;
                    if (this.I7 == null) {
                        setTranslationY(-(this.s4 - i));
                        this.V0.setTranslationY(-(this.s4 - i));
                    }
                    AnimatedArrowDrawable animatedArrowDrawable = this.u4;
                    if (animatedArrowDrawable != null) {
                        animatedArrowDrawable.setAnimationProgress(1.0f);
                    }
                }
                g7d g7dVar2 = this.I7;
                if (g7dVar2 != null) {
                    ((k7d) g7dVar2).h(this.s4);
                }
            } else {
                if (z4) {
                    lq7.e().k(lq7.k1, 1);
                }
                if (z2) {
                    this.p4 = true;
                    AnimatorSet animatorSet3 = new AnimatorSet();
                    if (this.I7 != null) {
                        animatorSet3.playTogether(ValueAnimator.ofInt(0), ValueAnimator.ofInt(0), ObjectAnimator.ofFloat(this.u4, "animationProgress", 0.0f));
                    } else {
                        animatorSet3.playTogether(ObjectAnimator.ofInt(this, sx1Var, 0), ObjectAnimator.ofInt(this.V0, sx1Var, 0), ObjectAnimator.ofFloat(this.u4, "animationProgress", 0.0f));
                    }
                    animatorSet3.setDuration(300L);
                    animatorSet3.setInterpolator(v43.f);
                    if (this.I7 == null) {
                        ((ObjectAnimator) animatorSet3.getChildAnimations().get(0)).addUpdateListener(new ValueAnimator.AnimatorUpdateListener(this) { // from class: gw1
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
                                        int i4 = ChatActivityEnterView.X7;
                                        chatActivityEnterView.r4 = Math.abs(chatActivityEnterView.getTranslationY() / (-(chatActivityEnterView.s4 - i3)));
                                        chatActivityEnterView.b2.invalidate();
                                        break;
                                    default:
                                        int i5 = ChatActivityEnterView.X7;
                                        chatActivityEnterView.r4 = chatActivityEnterView.getTranslationY() / (-(chatActivityEnterView.s4 - i3));
                                        chatActivityEnterView.b2.invalidate();
                                        break;
                                }
                            }
                        });
                    }
                    animatorSet3.addListener(new dn(this, i, b2));
                    this.r4 = 1.0f;
                    rqaVar.invalidate();
                    this.q4 = animatorSet3;
                    this.V0.setLayerType(2, null);
                    pnVar.d();
                    animatorSet3.start();
                } else {
                    this.r4 = 0.0f;
                    if (this.I7 == null) {
                        setTranslationY(0.0f);
                        this.V0.setTranslationY(0.0f);
                        this.V0.getLayoutParams().height = i;
                    }
                    rqaVar.requestLayout();
                    rqaVar.setForeground(null);
                    rqaVar.setWillNotDraw(false);
                    AnimatedArrowDrawable animatedArrowDrawable2 = this.u4;
                    if (animatedArrowDrawable2 != null) {
                        animatedArrowDrawable2.setAnimationProgress(0.0f);
                    }
                }
                g7d g7dVar3 = this.I7;
                if (g7dVar3 != null) {
                    ((k7d) g7dVar3).h(i);
                }
            }
            yw1 yw1Var = this.T0;
            if (yw1Var != null) {
                if (this.o4) {
                    yw1Var.setContentDescription(xd6.M0(2131754889, "AccDescrCollapsePanel"));
                } else {
                    yw1Var.setContentDescription(xd6.M0(2131754879, "AccDescrExpandPanel"));
                }
            }
        }
    }

    @Override // qrb
    public final void addColorKeys(HashSet hashSet) {
        hashSet.add(Integer.valueOf(xrb.Je));
        hashSet.add(Integer.valueOf(xrb.Vf));
        hashSet.add(Integer.valueOf(xrb.p7));
        hashSet.add(Integer.valueOf(xrb.y6));
        hashSet.add(Integer.valueOf(xrb.Tf));
        hashSet.add(Integer.valueOf(xrb.Sf));
        hashSet.add(Integer.valueOf(xrb.Pe));
    }

    @Override // m8b
    public final boolean b() {
        cv1 cv1Var = this.E3;
        return cv1Var != null && cv1Var.L4();
    }

    public final void b0() {
        if (this.T0 != null) {
            return;
        }
        yw1 yw1Var = new yw1(this, getContext(), (byte) 3);
        this.T0 = yw1Var;
        yw1Var.setScaleType(ImageView.ScaleType.CENTER);
        yw1 yw1Var2 = this.T0;
        AnimatedArrowDrawable animatedArrowDrawable = new AnimatedArrowDrawable(J0(xrb.Nl), false);
        this.u4 = animatedArrowDrawable;
        yw1Var2.setImageDrawable(animatedArrowDrawable);
        this.T0.setVisibility(8);
        this.T0.setScaleX(0.1f);
        this.T0.setScaleY(0.1f);
        this.T0.setAlpha(0.0f);
        yw1 yw1Var3 = this.T0;
        int i = xrb.i6;
        vsb.R(yw1Var3, xrb.f0(J0(i), 1, -1), null, vsb.M(i), this.K4);
        this.p2.addView(this.T0, rwe.e(44, 44, 85));
        this.T0.setOnClickListener(new sv1(this, (byte) 9));
        this.T0.setContentDescription(xd6.M0(2131754879, "AccDescrExpandPanel"));
    }

    public final void b1(TLRPC.Document document, String str, w67 w67Var, boolean z, int i, int i2, Object obj, Long l, boolean z2) {
        if (this.H0 > 0 && !c()) {
            az1 az1Var = this.O3;
            if (az1Var != null) {
                fz1 fz1Var = this.G0;
                az1Var.b1(fz1Var, ((xpa) fz1Var.c).getText(), true);
                return;
            }
            return;
        }
        if (this.G2 != 0) {
            Z1(0, true);
            this.V0.r(true);
            this.V0.y();
        }
        a2(false, true, false, true);
        az1 az1Var2 = this.O3;
        TL_stories.StoryItem F0 = az1Var2 != null ? az1Var2.F0() : null;
        kba B = kba.B(this.R);
        long j = this.F3;
        a77 a77Var = this.I3;
        a77 threadMessage = getThreadMessage();
        ru1 ru1Var = this.K3;
        boolean z3 = obj instanceof TLRPC.TL_messages_stickerSet;
        cv1 cv1Var = this.E3;
        B.t0(document, str, j, a77Var, threadMessage, F0, ru1Var, w67Var, z, i, i2, z3, obj, cv1Var != null ? cv1Var.W6() : null, l.longValue(), getSendMonoForumPeerId(), getSendMessageSuggestionParams());
        az1 az1Var3 = this.O3;
        if (az1Var3 != null) {
            az1Var3.x(null, true, i, 0, 0L);
        }
        if (z2) {
            setFieldText("");
        }
        qu6.d0(this.R).d(0, obj, document, (int) (System.currentTimeMillis() / 1000), false);
    }

    public final void b2(boolean z, boolean z2) {
        float f;
        float f2;
        if (this.m5 == z && z2) {
            return;
        }
        ImageView imageView = this.l2;
        byte b = 1;
        if (imageView == null) {
            if (!z && !this.T7) {
                return;
            }
            if (imageView == null) {
                ImageView imageView2 = new ImageView(getContext());
                this.l2 = imageView2;
                imageView2.setScaleType(ImageView.ScaleType.CENTER);
                ImageView imageView3 = this.l2;
                int i = xrb.Nl;
                PorterDuff.Mode mode = PorterDuff.Mode.MULTIPLY;
                trb trbVar = this.K4;
                vsb.s(imageView3, i, trbVar, mode);
                this.l2.setImageResource(R.drawable.input_suggest_paid_24);
                ImageView imageView4 = this.l2;
                int i2 = xrb.i6;
                vsb.R(imageView4, xrb.f0(J0(i2), 1, -1), null, vsb.M(i2), trbVar);
                if (this.T7) {
                    this.l2.setTranslationX(hl.M(42.0f));
                    this.o2.addView(this.l2, rwe.d(44, 44.0f, 85, 0.0f, 0.0f, 50.0f, 0.0f));
                } else {
                    this.e2.addView(this.l2, 0, rwe.o(44, 44));
                }
                this.l2.setOnClickListener(new sv1(this, b));
                this.l2.setContentDescription(xd6.M0(2131754917, null));
            }
        }
        boolean z3 = this.m5 != z;
        this.m5 = z;
        if (z) {
            f2 = 1.0f;
            f = 1.0f;
        } else {
            f = 0.6f;
            f2 = 0.0f;
        }
        this.l2.setEnabled(z);
        this.l2.setClickable(z);
        ValueAnimator valueAnimator = this.n5;
        if (valueAnimator != null) {
            valueAnimator.cancel();
            this.n5 = null;
        }
        if (z2) {
            if (this.T7) {
                this.l2.setVisibility(0);
            }
            ValueAnimator ofFloat = ValueAnimator.ofFloat(this.l2.getAlpha(), f2);
            this.n5 = ofFloat;
            ofFloat.addUpdateListener(new tv1(this, (byte) 10));
            this.n5.addListener(new rw1(this, z, b));
            this.n5.setDuration(220L);
            this.n5.setInterpolator(v43.h);
            this.n5.start();
        } else {
            this.l2.setScaleX(f);
            this.l2.setScaleY(f);
            this.l2.setAlpha(f2);
            if (this.T7) {
                this.l2.setVisibility(z ? 0 : 8);
            }
        }
        z2(this.l7);
        if (z3) {
            P(true);
        }
    }

    @Override // m8b
    public final boolean c() {
        cv1 cv1Var = this.E3;
        return cv1Var != null && cv1Var.V7();
    }

    public final void c0() {
        if (this.F0 != null) {
            return;
        }
        Context context = getContext();
        trb trbVar = this.K4;
        wx1 wx1Var = new wx1(this, context, trbVar);
        this.F0 = wx1Var;
        int i = Build.VERSION.SDK_INT;
        byte b = 0;
        if (i >= 28) {
            wx1Var.setFallbackLineSpacing(false);
        }
        if (i >= 35) {
            this.F0.setLocalePreferredLineHeightForMinimumUsed(false);
        }
        this.F0.setDelegate(new hw1(this));
        cv1 cv1Var = this.E3;
        if (cv1Var == null || cv1Var.getParentLayout() == null || !((ActionBarLayout) cv1Var.getParentLayout()).b) {
            this.F0.setWindowView(this.D3.getWindow().getDecorView());
        } else {
            this.F0.setWindowView(cv1Var.getParentLayout().getWindow().getDecorView());
        }
        TLRPC.EncryptedChat encryptedChat = cv1Var != null ? cv1Var.h : null;
        this.F0.setAllowTextEntitiesIntersection(p2());
        String string = Settings.Secure.getString(getContext().getContentResolver(), "default_input_method");
        int i2 = ((string == null || !string.startsWith("com.samsung")) && encryptedChat != null) ? 285212672 : TLObject.FLAG_28;
        this.F0.setIncludeFontPadding(false);
        this.F0.setImeOptions(i2);
        wx1 wx1Var2 = this.F0;
        int inputType = wx1Var2.getInputType() | 147456;
        this.a = inputType;
        wx1Var2.setInputType(inputType);
        y2(false);
        this.F0.setSingleLine(false);
        this.F0.setMaxLines(6);
        this.F0.setTextSize(1, 18.0f);
        this.F0.setGravity(80);
        this.F0.setPadding(0, hl.M(9.0f), 0, hl.M(10.0f));
        this.F0.setBackgroundDrawable(null);
        vsb.X(this.F0, xrb.Le, trbVar);
        vsb.G(this.F0, xrb.Yc, trbVar);
        vsb.C(this.F0, xrb.lg, trbVar);
        wx1 wx1Var3 = this.F0;
        int i3 = xrb.Me;
        vsb.A(wx1Var3, i3, trbVar);
        vsb.D(this.F0, i3, trbVar);
        vsb.v(this.F0, xrb.Ne, trbVar);
        vsb.y(this.F0, xrb.mg, trbVar);
        wx1 wx1Var4 = this.F0;
        boolean z = this.L4;
        FrameLayout.LayoutParams d = rwe.d(-1, -2.0f, 80, 52.0f, 0.0f, z ? 50.0f : 2.0f, 1.5f);
        uw1 uw1Var = this.n2;
        uw1Var.addView(wx1Var4, 1, d);
        on9 on9Var = new on9(this.R, trbVar, getContext());
        this.r2 = on9Var;
        on9Var.setAllowActions(false);
        this.r2.setMaxHeight(hl.M(150.0f));
        this.r2.setMinHeight(hl.M(88.0f));
        this.r2.setVisibility(8);
        this.r2.setPadding(hl.M(8.0f), hl.M(9.0f), hl.M(8.0f), hl.M(10.0f));
        this.r2.setOnClickListener(new sv1(this, (byte) 13));
        uw1Var.addView(this.r2, 2, rwe.d(-1, -2.0f, 80, 44.0f, 0.0f, (z ? 50 : 2) - 8, 1.5f));
        this.F0.setOnKeyListener(new xx1(this));
        this.F0.setOnEditorActionListener(new yx1(this, b));
        this.F0.addTextChangedListener(new zx1(this));
        this.F0.addTextChangedListener(new ay1(this));
        this.F0.addTextChangedListener(new gi());
        this.F0.setEnabled(this.s6);
        ArrayList arrayList = this.r6;
        if (arrayList != null) {
            int size = arrayList.size();
            int i4 = 0;
            while (i4 < size) {
                Object obj = arrayList.get(i4);
                i4++;
                this.F0.addTextChangedListener((TextWatcher) obj);
            }
            this.r6.clear();
        }
        y2(false);
        I2(cv1Var != null && cv1Var.getFragmentBeginToShow());
        if (cv1Var != null) {
            cv1Var.G4(false, false);
        }
        z2(this.l7);
    }

    /* JADX WARN: Removed duplicated region for block: B:23:0x00bf  */
    /* JADX WARN: Removed duplicated region for block: B:26:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:32:0x0089  */
    /* JADX WARN: Removed duplicated region for block: B:34:0x008d  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void c1(TL_keyboard.KeyboardButton keyboardButton) {
        boolean z;
        a77 a77Var;
        a77 a77Var2;
        boolean v0;
        a77 a77Var3;
        az1 az1Var;
        cv1 cv1Var;
        boolean z2 = this.I3 != null && (cv1Var = this.E3) != null && cv1Var.x4 && cv1Var.c() == ((long) this.I3.e1());
        if (this.I3 == null || z2) {
            int i = this.R;
            long j = this.F3;
            if (j > 0) {
                z = jfc.w(ef7.s1(i).X1(Long.valueOf(j)));
            } else {
                ef7.s1(i).M0(Long.valueOf(-j));
                z = false;
            }
            if (!z) {
                a77Var = ig3.y(this.F3) ? this.b3 : null;
                a77Var2 = this.I3;
                if (a77Var2 != null || z2) {
                    a77Var2 = this.b3;
                }
                v0 = v0(keyboardButton, a77Var, a77Var2, null);
                if (this.I3 != null || z2) {
                    a77Var3 = this.b3;
                    if (a77Var3 != null && a77Var3.k.reply_markup.single_use) {
                        if (v0) {
                            i2(0, 0, true, true);
                        } else {
                            p1();
                        }
                        ef7.s1(this.R).Y3.edit().putInt("answered_" + getTopicKeyString(), this.b3.e1()).commit();
                    }
                } else {
                    p1();
                    K1(this.L3, true, false);
                }
                az1Var = this.O3;
                if (az1Var == null) {
                    az1Var.x(null, true, 0, 0, 0L);
                    return;
                }
                return;
            }
        }
        a77Var = this.I3;
        a77Var2 = this.I3;
        if (a77Var2 != null) {
        }
        a77Var2 = this.b3;
        v0 = v0(keyboardButton, a77Var, a77Var2, null);
        if (this.I3 != null) {
        }
        a77Var3 = this.b3;
        if (a77Var3 != null) {
            if (v0) {
            }
            ef7.s1(this.R).Y3.edit().putInt("answered_" + getTopicKeyString(), this.b3.e1()).commit();
        }
        az1Var = this.O3;
        if (az1Var == null) {
        }
    }

    public final void c2(boolean z, boolean z2) {
        fsc fscVar;
        if (!this.J1 || (fscVar = this.S1) == null) {
            this.T1 = false;
            return;
        }
        if (this.T1 == z && z2) {
            return;
        }
        this.T1 = z;
        l99 l99Var = this.i1;
        if (l99Var != null) {
            fscVar.c(Math.round(Math.max(1.0f, (l99Var.w - l99Var.s) * l99Var.r)));
        }
        if (z) {
            hl.r(this.W1);
        } else if (this.S1.c.hasFocus()) {
            hl.u1(this.S1.c);
            this.S1.c.clearFocus();
        }
        this.S1.setCollapsing(!z);
        this.S1.animate().cancel();
        this.S1.setAlpha(1.0f);
        this.S1.setVisibility(0);
        ValueAnimator valueAnimator = this.V1;
        if (valueAnimator != null) {
            valueAnimator.cancel();
            this.V1 = null;
        }
        float f = z ? 1.0f : 0.0f;
        if (z2) {
            ValueAnimator ofFloat = ValueAnimator.ofFloat(this.U1, f);
            this.V1 = ofFloat;
            ofFloat.addUpdateListener(new tv1(this, (byte) 11));
            this.V1.setDuration(360L);
            this.V1.setInterpolator(v43.h);
            this.V1.start();
        } else {
            u(f);
        }
        M2();
        l lVar = this.D2;
        if (lVar != null) {
            lVar.invalidate();
        }
    }

    @Override // vib
    public final void d(TextWatcher textWatcher) {
        wx1 wx1Var = this.F0;
        if (wx1Var != null) {
            wx1Var.addTextChangedListener(textWatcher);
            return;
        }
        ArrayList arrayList = this.r6;
        if (arrayList == null) {
            arrayList = new ArrayList();
            this.r6 = arrayList;
        }
        arrayList.add(textWatcher);
    }

    public final void d0() {
        if (this.f1 != null) {
            return;
        }
        uw1 uw1Var = new uw1(this, getContext(), (byte) 3);
        this.f1 = uw1Var;
        byte b = 0;
        uw1Var.setVisibility(this.Q3 == null ? 8 : 0);
        this.f1.setFocusable(true);
        this.f1.setFocusableInTouchMode(true);
        this.f1.setClickable(true);
        this.n2.addView(this.f1, rwe.e(-1, 44, 80));
        s59 s59Var = new s59(getContext());
        this.h1 = s59Var;
        s59Var.setScaleType(ImageView.ScaleType.CENTER);
        this.h1.f(R.raw.chat_audio_record_delete_2, 28, 28, null);
        this.h1.getAnimatedDrawable().p0 = true;
        this.E5 = this.h1.getAnimatedDrawable();
        E2();
        this.h1.setContentDescription(xd6.M0(2131751555, "Delete"));
        s59 s59Var2 = this.h1;
        int i = xrb.i6;
        hf0 f0 = xrb.f0(J0(i), 1, -1);
        rsb M = vsb.M(i);
        trb trbVar = this.K4;
        vsb.R(s59Var2, f0, null, M, trbVar);
        this.f1.addView(this.h1, rwe.c(44.0f, 44));
        this.h1.setOnClickListener(new sv1(this, (byte) 18));
        pkc pkcVar = new pkc(getContext());
        this.g1 = pkcVar;
        pkcVar.setVisibility(4);
        pkc pkcVar2 = this.g1;
        pkcVar2.T = !this.i6;
        pkcVar2.setRoundFrames(true);
        this.g1.setDelegate(new hx1(this, b));
        this.f1.addView(this.g1, rwe.d(-1, -1.0f, 19, 56.0f, 0.0f, 8.0f, 0.0f));
        Context context = getContext();
        nkc nkcVar = new nkc(context);
        TextPaint textPaint = new TextPaint(1);
        nkcVar.d = textPaint;
        nkcVar.e = -1L;
        textPaint.setTextSize(hl.M(14.0f));
        nkcVar.b = context.getDrawable(R.drawable.tooltip_arrow);
        nkcVar.a = xrb.b0(hl.M(5.0f), xrb.w0(null, xrb.hg, false));
        nkcVar.b();
        nkcVar.setTime(0);
        this.g1.setTimeHintView(nkcVar);
        this.b2.addView(nkcVar, rwe.d(-1, -2.0f, 80, 0.0f, 0.0f, 0.0f, 52.0f));
        l99 l99Var = new l99(getContext(), trbVar);
        this.i1 = l99Var;
        this.f1.addView(l99Var, rwe.d(-1, 32.0f, 19, 44.0f, 0.0f, 4.0f, 0.0f));
        z2(this.l7);
    }

    public final hc d1() {
        hc hcVar = new hc(getContext());
        Drawable drawable = (Drawable) hcVar.b;
        hcVar.setBounds(0, 0, drawable.getIntrinsicWidth(), drawable.getIntrinsicHeight());
        hl.e3(new gc(hcVar, (byte) 2), 160L);
        return hcVar;
    }

    public final void d2(boolean z) {
        cv1 cv1Var;
        on3 on3Var;
        byte b = 1;
        boolean z2 = (z || this.s2) && (cv1Var = this.E3) != null && !cv1Var.x() && ((on3Var = this.j1) == null || !on3Var.q());
        if (this.u6 != z2) {
            if (z2) {
                ef7.s1(this.R).Q1().b();
            }
            this.u6 = z2;
            ImageView imageView = this.i2;
            imageView.setVisibility(0);
            imageView.animate().alpha(z2 ? 1.0f : 0.0f).scaleX(z2 ? 1.0f : 0.6f).scaleY(z2 ? 1.0f : 0.6f).setInterpolator(v43.h).setDuration(420L).withEndAction(new yv1(this, z2, b)).start();
            if (!z2) {
                ni5 ni5Var = this.N;
                if (ni5Var != null) {
                    ni5Var.f(true);
                    this.N = null;
                    return;
                }
                return;
            }
            hc hcVar = this.h2;
            Objects.requireNonNull(hcVar);
            imageView.postDelayed(new gc(hcVar, (byte) 1), 220L);
            ni5 ni5Var2 = this.N;
            if (ni5Var2 != null) {
                ni5Var2.f(true);
                this.N = null;
            }
            if (ef7.e1().getInt("aihintshown", 0) < 3) {
                ni5 ni5Var3 = new ni5(getContext(), 3);
                this.N = ni5Var3;
                ni5Var3.q(true);
                this.N.u(xd6.M0(2131754989, null));
                setHintGlass(this.N);
                this.N.p(0.0f, (imageView.getWidth() / 2.0f) + hl.M(4.0f));
                addView(this.N, rwe.d(-1, 200.0f, 48, 0.0f, -196.0f, 0.0f, 0.0f));
                ni5 ni5Var4 = this.N;
                ni5Var4.r0 = new aw1(this, ni5Var3, b);
                ni5Var4.d = 4000L;
                ni5Var4.w();
                ef7.e1().edit().putInt("aihintshown", ef7.e1().getInt("aihintshown", 0) + 1).apply();
            }
        }
    }

    @Override // hq7
    public final void didReceivedNotification(int i, int i2, Object... objArr) {
        ex1 ex1Var;
        TLRPC.ChatFull chatFull;
        TLRPC.Chat M0;
        double d;
        byte[] bArr;
        yw1 yw1Var;
        if (i == lq7.X5) {
            if (i2 == this.R && objArr.length > 0 && ((Long) objArr[0]).longValue() == l()) {
                q2();
                return;
            }
            return;
        }
        if (i == lq7.l4) {
            py1 py1Var = this.V0;
            if (py1Var != null) {
                py1Var.Q.k1();
            }
            my1 my1Var = this.w2;
            if (my1Var != null) {
                ArrayList arrayList = my1Var.n;
                while (r4 < arrayList.size()) {
                    ((mq0) arrayList.get(r4)).invalidate();
                    r4++;
                }
            }
            wx1 wx1Var = this.F0;
            if (wx1Var != null) {
                wx1Var.postInvalidate();
                this.F0.q();
                return;
            }
            return;
        }
        if (i == lq7.k2) {
            if (((Integer) objArr[0]).intValue() == this.v3) {
                if (this.l3 && !this.b4 && !c()) {
                    this.b4 = true;
                    ef7.s1(this.S.a).P4(this.d1 ? 7 : 1, 0, this.F3, getThreadMessageId(), null);
                }
                RecordCircle recordCircle = this.C2;
                if (recordCircle != null) {
                    recordCircle.setAmplitude(((Double) objArr[1]).doubleValue());
                    return;
                }
                return;
            }
            return;
        }
        if (i == lq7.s) {
            wx1 wx1Var2 = this.F0;
            if (wx1Var2 == null || !wx1Var2.isFocused()) {
                return;
            }
            hl.u1(this.F0);
            return;
        }
        int i3 = lq7.m2;
        int i4 = lq7.n2;
        byte b = 6;
        int i5 = 5;
        byte b2 = 3;
        if (i == i3 || i == i4) {
            if (((Integer) objArr[0]).intValue() == this.v3) {
                this.k7 = 0L;
                if (this.u3) {
                    this.u3 = false;
                    if (i != i4) {
                        D2(2, true);
                        return;
                    }
                    Integer num = (Integer) objArr[1];
                    if (num.intValue() == 4) {
                        i5 = 4;
                    } else if (this.d1 && num.intValue() == 5) {
                        i5 = 1;
                    } else if (num.intValue() != 0) {
                        i5 = num.intValue() == 6 ? 2 : 3;
                    }
                    if (i5 != 3) {
                        D2(i5, true);
                        return;
                    }
                    return;
                }
                return;
            }
            return;
        }
        if (i == lq7.l2) {
            if (((Integer) objArr[0]).intValue() == this.v3) {
                boolean booleanValue = ((Boolean) objArr[1]).booleanValue();
                this.d1 = !booleanValue;
                cx1 cx1Var = this.c1;
                if (cx1Var != null) {
                    cx1Var.j(booleanValue ? jz1.a : jz1.b, true);
                }
                if (this.u3) {
                    RecordCircle recordCircle2 = this.C2;
                    if (recordCircle2 != null) {
                        recordCircle2.J = true;
                    }
                } else {
                    this.u3 = true;
                    D2(0, true);
                }
                hz1 hz1Var = this.Z0;
                if (hz1Var != null) {
                    hz1Var.a(this.X1);
                }
                cz1 cz1Var = this.a2;
                if (cz1Var != null) {
                    cz1Var.e = false;
                    return;
                }
                return;
            }
            return;
        }
        if (i == lq7.o2) {
            this.u3 = false;
            this.Q3 = null;
            this.T3 = null;
            long j = this.d1 ? 1500L : 800L;
            this.k7 = SystemClock.uptimeMillis() + j;
            hl.e3(new iw1(this, b), j + 16);
            return;
        }
        if (i == lq7.p2) {
            this.k7 = 0L;
            this.Q3 = null;
            this.T3 = null;
            hz1 hz1Var2 = this.Z0;
            if (hz1Var2 != null) {
                hz1Var2.a(this.X1);
            }
            P(true);
            this.u3 = true;
            D2(0, true);
            return;
        }
        if (i != lq7.r2) {
            if (i == lq7.t2) {
                Activity activity = this.D3;
                if (activity != null) {
                    activity.setVolumeControlStream(((Boolean) objArr[0]).booleanValue() ? 0 : TLObject.FLAG_31);
                    return;
                }
                return;
            }
            if (i == lq7.e2) {
                if (this.S3 == null || !MediaController.z().H(this.S3)) {
                    return;
                }
                a77 a77Var = MediaController.z().v0;
                a77 a77Var2 = this.S3;
                a77Var2.b0 = a77Var.b0;
                a77Var2.i0 = a77Var.i0;
                return;
            }
            if (i == lq7.z0) {
                ww1 ww1Var = this.R0;
                if (ww1Var != null) {
                    ww1Var.invalidate();
                    return;
                }
                return;
            }
            if (i == lq7.K) {
                if (((Boolean) objArr[6]).booleanValue()) {
                    return;
                }
                long longValue = ((Long) objArr[3]).longValue();
                Integer num2 = (Integer) objArr[1];
                if (longValue != this.F3 || (chatFull = this.S2) == null || chatFull.slowmode_seconds == 0 || a77.f3(num2.intValue()) || (M0 = ef7.s1(this.S.a).M0(Long.valueOf(this.S2.id))) == null || gd2.N(M0) || gd2.h0(M0)) {
                    return;
                }
                TLRPC.ChatFull chatFull2 = this.S2;
                int currentTime = ConnectionsManager.getInstance(this.R).getCurrentTime();
                TLRPC.ChatFull chatFull3 = this.S2;
                chatFull2.slowmode_next_send_date = currentTime + chatFull3.slowmode_seconds;
                chatFull3.flags |= 262144;
                setSlowModeTimer(chatFull3.slowmode_next_send_date);
                return;
            }
            if (i == lq7.n1) {
                if (this.S2 != null) {
                    L2();
                    return;
                }
                return;
            }
            if (i == lq7.s2) {
                this.Q3 = null;
                this.T3 = null;
                D2(4, true);
                return;
            }
            if (i != lq7.S2) {
                if (i == lq7.Z2) {
                    A2(true);
                    return;
                }
                if (i != lq7.i5) {
                    if (i == lq7.R3) {
                        p0();
                        return;
                    }
                    return;
                } else {
                    if (this.s2 && (ex1Var = this.K0) != null) {
                        ex1Var.setLocked(!wec.h(this.R).p());
                    }
                    p0();
                    return;
                }
            }
            long longValue2 = ((Long) objArr[0]).longValue();
            TL_bots.BotMenuButton botMenuButton = (TL_bots.BotMenuButton) objArr[1];
            if (longValue2 == this.F3) {
                if (botMenuButton instanceof TL_bots.TL_botMenuButton) {
                    TL_bots.TL_botMenuButton tL_botMenuButton = (TL_bots.TL_botMenuButton) botMenuButton;
                    this.j0 = tL_botMenuButton.text;
                    this.k0 = tL_botMenuButton.url;
                    this.U7 = 3;
                } else if (this.e3) {
                    this.U7 = 2;
                } else {
                    this.U7 = 1;
                }
                t2(false);
                return;
            }
            return;
        }
        if (((Integer) objArr[0]).intValue() == this.v3) {
            this.k7 = 0L;
            this.X1 = 0L;
            Object obj = objArr[1];
            if (obj instanceof nic) {
                nic nicVar = (nic) obj;
                this.T3 = nicVar;
                String str = (String) objArr[2];
                this.R3 = str;
                ArrayList<Bitmap> arrayList2 = (ArrayList) objArr[3];
                this.X1 = nicVar.r;
                pkc pkcVar = this.g1;
                if (pkcVar != null) {
                    pkcVar.setVideoPath(str);
                    this.g1.setKeyframes(arrayList2);
                    this.g1.setVisibility(0);
                    this.g1.setMinProgressDiff(1000.0f / this.T3.r);
                    Y0();
                }
                D2(3, true);
                P(false);
                return;
            }
            this.Q3 = (TLRPC.TL_document) obj;
            this.R3 = (String) objArr[2];
            boolean z = objArr.length >= 4 && ((Boolean) objArr[3]).booleanValue();
            float floatValue = objArr.length >= 5 ? ((Float) objArr[4]).floatValue() : 0.0f;
            float floatValue2 = objArr.length >= 6 ? ((Float) objArr[5]).floatValue() : 1.0f;
            if (this.Q3 == null) {
                az1 az1Var = this.O3;
                if (az1Var != null) {
                    az1Var.x(null, true, 0, 0, 0L);
                    return;
                }
                return;
            }
            d0();
            if (this.f1 != null) {
                TLRPC.TL_message tL_message = new TLRPC.TL_message();
                tL_message.out = true;
                tL_message.id = 0;
                tL_message.peer_id = new TLRPC.TL_peerUser();
                TLRPC.TL_peerUser tL_peerUser = new TLRPC.TL_peerUser();
                tL_message.from_id = tL_peerUser;
                TLRPC.Peer peer = tL_message.peer_id;
                long e = wec.h(this.R).e();
                tL_peerUser.user_id = e;
                peer.user_id = e;
                tL_message.date = (int) (System.currentTimeMillis() / 1000);
                tL_message.message = "";
                tL_message.attachPath = this.R3;
                TLRPC.TL_messageMediaDocument tL_messageMediaDocument = new TLRPC.TL_messageMediaDocument();
                tL_message.media = tL_messageMediaDocument;
                tL_messageMediaDocument.flags |= 3;
                tL_messageMediaDocument.document = this.Q3;
                tL_message.flags |= 768;
                this.S3 = new a77(wec.t0, tL_message, false, true);
                this.f1.setAlpha(1.0f);
                this.f1.setVisibility(0);
                this.h1.setVisibility(0);
                this.h1.setAlpha(0.0f);
                this.h1.setScaleY(0.0f);
                this.h1.setScaleX(0.0f);
                int i6 = 0;
                while (true) {
                    if (i6 >= this.Q3.attributes.size()) {
                        d = 0.0d;
                        break;
                    }
                    TLRPC.DocumentAttribute documentAttribute = this.Q3.attributes.get(i6);
                    if (documentAttribute instanceof TLRPC.TL_documentAttributeAudio) {
                        d = documentAttribute.duration;
                        break;
                    }
                    i6++;
                }
                int i7 = 0;
                while (true) {
                    if (i7 >= this.Q3.attributes.size()) {
                        bArr = null;
                        break;
                    }
                    TLRPC.DocumentAttribute documentAttribute2 = this.Q3.attributes.get(i7);
                    if (documentAttribute2 instanceof TLRPC.TL_documentAttributeAudio) {
                        bArr = documentAttribute2.waveform;
                        if (bArr == null || bArr.length == 0) {
                            bArr = MediaController.getWaveform(this.R3);
                            documentAttribute2.waveform = bArr;
                        }
                    } else {
                        i7++;
                    }
                }
                if (z && (yw1Var = this.g2) != null) {
                    this.k2 = 0.0f;
                    yw1Var.setAlpha(0.0f);
                    yw1Var.setScaleX(0.0f);
                    yw1Var.setScaleY(0.0f);
                }
                this.X1 = (long) (1000.0d * d);
                l99 l99Var = this.i1;
                String str2 = this.R3;
                if (!l99Var.T) {
                    l99Var.r = (float) d;
                    l99Var.s = floatValue;
                    l99Var.w = floatValue2;
                    l99Var.x = false;
                    l99Var.h.t(hl.h0((int) Math.round(Math.max(1.0d, d)), false, false), false, true);
                    l99Var.f.a(false, false);
                    jjc jjcVar = l99Var.n;
                    if (jjcVar == null) {
                        jjcVar = new jjc();
                        l99Var.n = jjcVar;
                        jjcVar.K = new du8(l99Var, b2);
                    }
                    jjcVar.i0(Uri.fromFile(new File(str2)), "other");
                    l99Var.i(false);
                    l99Var.L = 0;
                    l99Var.M = bArr;
                    Bitmap bitmap = l99Var.S0;
                    if (bitmap != null) {
                        bitmap.recycle();
                        l99Var.S0 = null;
                    }
                    l99Var.V0 = null;
                    l99Var.W0 = false;
                    l99Var.P0 = -1;
                    l99Var.I0.a();
                    l99Var.H0.a();
                    l99Var.invalidate();
                }
                P(false);
                if (z) {
                    f0();
                    g0();
                    d0();
                    this.l3 = true;
                    this.C2.h(false);
                    RecordCircle recordCircle3 = this.C2;
                    this.k4.getClass();
                    recordCircle3.setControlsScale(1.0f);
                    l lVar = this.D2;
                    if (lVar != null) {
                        lVar.setVisibility(0);
                        this.D2.setAlpha(1.0f);
                    }
                }
                D2(3, !z);
                if (!z || !ef7.e1().getBoolean("design_voice_live_field", true) || this.N2 || this.Q3 == null) {
                    return;
                }
                E0().u();
            }
        }
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void dispatchDraw(Canvas canvas) {
        l99 l99Var;
        py1 py1Var = this.V0;
        if (py1Var != null && py1Var.getVisibility() == 0 && this.V0.getStickersExpandOffset() != 0.0f) {
            canvas.save();
            canvas.clipRect(0, hl.M(2.0f), getMeasuredWidth(), getMeasuredHeight());
            canvas.translate(0.0f, -this.V0.getStickersExpandOffset());
            super.dispatchDraw(canvas);
            canvas.restore();
            return;
        }
        super.dispatchDraw(canvas);
        if (!this.J1 || (l99Var = this.i1) == null || l99Var.getTrimProgress() <= 0.0f) {
            return;
        }
        int[] iArr = this.v5;
        getLocationInWindow(iArr);
        float f = iArr[0];
        float f2 = iArr[1];
        z0(this, canvas, f, f2, f2, 100000.0f);
    }

    @Override // android.view.ViewGroup
    public final boolean drawChild(Canvas canvas, View view, long j) {
        View view2 = this.v2;
        uw1 uw1Var = this.o2;
        boolean z = view == view2 || view == uw1Var;
        if (z) {
            float measuredHeight = getMeasuredHeight() - this.K7.f;
            canvas.save();
            if (view == uw1Var) {
                canvas.clipRect(0.0f, measuredHeight, getMeasuredWidth(), getMeasuredHeight());
            }
            if (view == this.v2) {
                canvas.clipRect(0.0f, 0.0f, getMeasuredWidth(), measuredHeight);
            }
        }
        boolean drawChild = super.drawChild(canvas, view, j);
        if (z) {
            canvas.restore();
        }
        return drawChild;
    }

    @Override // m8b
    public final void e(TLRPC.Document document, String str, Object obj, w67 w67Var, boolean z, boolean z2, int i, int i2) {
        if (this.T7) {
            return;
        }
        ru1 ru1Var = this.K3;
        cv1 cv1Var = this.E3;
        if (ru1Var != null && cv1Var != null && ru1Var.f) {
            cv1Var.tc();
            return;
        }
        if (!c() || i != 0) {
            jj.X(this.R, this.F3, 1, new qw1(this, document, str, w67Var, z2, i, i2, obj, z));
            return;
        }
        jj.J(this.D3, cv1Var.a(), new pw1(this, document, str, obj, w67Var, z), this.K4);
    }

    public final ValueAnimator e0() {
        float f;
        float f2;
        float f3;
        float f4;
        float f5;
        int i;
        int i2;
        int i3;
        int i4;
        float f6;
        float f7;
        float f8;
        float f9;
        float S2;
        int i5;
        int i6;
        float f10;
        float f11;
        float f12;
        float f13;
        float f14;
        float A;
        int i7;
        if (this.a2 == null || this.C2 == null || this.D1 || !oa6.e(360928) || !this.C2.isShown()) {
            return null;
        }
        RecordCircle recordCircle = this.C2;
        if (recordCircle.O || recordCircle.getWidth() <= 0) {
            return null;
        }
        if (this.a2.getVisibility() != 0) {
            this.a2.setVisibility(0);
        }
        this.a2.animate().cancel();
        this.a2.setScaleX(1.0f);
        this.a2.setScaleY(1.0f);
        this.a2.getLocationInWindow(new int[2]);
        this.C2.getLocationInWindow(new int[2]);
        float width = (this.a2.getWidth() / 2.0f) + (r5[0] - r6[0]);
        float measuredHeight = ((this.a2.getMeasuredHeight() / 2.0f) - hl.M(3.0f)) + (r5[1] - r6[1]);
        RecordCircle recordCircle2 = this.C2;
        float f15 = recordCircle2.K;
        float f16 = recordCircle2.L;
        float max = (Math.max(recordCircle2.M, hl.M(10.0f)) * 1.5f) + hl.M(6.0f);
        int ceil = (int) Math.ceil(max * 2.0f);
        try {
            Bitmap createBitmap = Bitmap.createBitmap(ceil, ceil, Bitmap.Config.ARGB_8888);
            float f17 = f15 - max;
            float f18 = f16 - max;
            Canvas canvas = new Canvas(createBitmap);
            canvas.translate(-f17, -f18);
            this.C2.draw(canvas);
            int[] iArr = new int[ceil * ceil];
            createBitmap.getPixels(iArr, 0, ceil, 0, 0, ceil, ceil);
            int i8 = ceil;
            int max2 = Math.max(1, Math.round(hl.p * 0.75f));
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
            int J0 = J0(xrb.Uf) | (-16777216);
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
                iArr2[i12] = fn2.f(f19, J0, i7);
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
                        iArr4[i15] = T2(i17);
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
            hza hzaVar = this.L5;
            if (hzaVar == null) {
                hzaVar = new hza(2400);
                this.L5 = hzaVar;
            }
            hzaVar.a();
            this.L5.e(false);
            hza hzaVar2 = this.L5;
            hzaVar2.u = iArr2;
            hzaVar2.t = true;
            hzaVar2.v = xrb.I.o() ? 0.12f : 0.0f;
            float f20 = width;
            this.L5.U = 0L;
            float f21 = -hl.M(2400.0f);
            if (SystemClock.uptimeMillis() - this.I5 < 80) {
                f = this.K5;
                f2 = 0.0f;
            } else {
                f = 0.0f;
                f2 = 0.0f;
            }
            float max3 = Math.max(f21, Math.min(f2, f));
            boolean z = max3 < ((float) (-hl.M(150.0f)));
            this.M5 = z ? max3 : 0.0f;
            this.N5 = AnimationUtils.currentAnimationTimeMillis();
            float f22 = z ? 0.12f : 0.2f;
            hza hzaVar3 = this.L5;
            hzaVar3.T = 0.0f;
            hzaVar3.S = 0.0f;
            float f23 = i9;
            float min = Math.min(1.0f, 1400.0f / f23);
            float f24 = hl.p;
            this.R5 = f17;
            boolean z2 = z;
            this.S5 = i8 + f17;
            float[] fArr2 = new float[2400];
            int i22 = 0;
            int i23 = 0;
            int i24 = 0;
            while (true) {
                f3 = f20;
                if (i22 >= i8) {
                    break;
                }
                int i25 = 2400;
                float f25 = 0.3f;
                if (i23 >= 2400) {
                    break;
                }
                float f26 = f15;
                int i26 = 0;
                while (i26 < i8 && i23 < i25) {
                    int i27 = iArr[(i22 * i8) + i26];
                    int i28 = i23;
                    int i29 = i27 >>> 24;
                    if (i29 <= 24) {
                        i6 = i22;
                        f13 = f18;
                    } else {
                        int i30 = i24 + 1;
                        int i31 = i30 * 7;
                        if (S2(i31 + 3) > (((i29 * 0.7f) / 255.0f) + f25) * min) {
                            i6 = i22;
                            f13 = f18;
                            i24 = i30;
                        } else {
                            float S22 = S2(i31 + 11);
                            float S23 = S2(i31 + 12);
                            float S24 = S2(i31 + 14);
                            float f27 = i26 + f17;
                            float f28 = S22 - 0.5f;
                            i5 = i26;
                            float f29 = max2;
                            float f30 = (f28 * f29) + f27;
                            float f31 = i22 + f18;
                            i6 = i22;
                            float f32 = S23 - 0.5f;
                            float f33 = (f32 * f29) + f31;
                            float f34 = this.R5;
                            f10 = f16;
                            f11 = f22;
                            float i32 = Utilities.i((f30 - f34) / (this.S5 - f34), 1.0f, 0.0f);
                            float f35 = (0.03f * S24) + (i32 * f11) + 0.04f;
                            float min2 = (Math.min(f35, 0.09f) * this.M5) + f30;
                            f12 = f3;
                            float x = b00.x(f32, 3.0f, f24, f12);
                            float x2 = b00.x(f28, 2.0f, f24, measuredHeight);
                            if (z2) {
                                A = W2(min2, f33, x, x2, max3, S2(i31 + 15));
                                f13 = f18;
                                f14 = f17;
                                this.L5.k(min2, f33, dp1.g(S22, 0.2f, 0.38f, min2 - x, x), Math.min(f33, measuredHeight) - (((S24 * 10.0f) + 6.0f) * f24), x, x2, A, f35, R2(iArr6, T2(i27)));
                                hza hzaVar4 = this.L5;
                                float abs = (Math.abs(x - min2) * 1.35f) / A;
                                hzaVar4.f(Math.max(-abs, Math.min(abs, max3)));
                            } else {
                                f13 = f18;
                                f14 = f17;
                                A = irb.A(i32, 0.16f, 0.92f, (S2(i31 + 15) * 0.16f) + 0.5f);
                                this.L5.k(min2, f33, dp1.g(S22, 0.25f, f25, f12 - min2, min2), Math.min(f33, measuredHeight) - (((S24 * 22.0f) + 8.0f) * f24), x, x2, A, f35, R2(iArr6, T2(i27)));
                            }
                            i23 = i28 + 1;
                            fArr2[i28] = (A * 0.95f) + f35;
                            i24 = i30;
                            i26 = i5 + max2;
                            f3 = f12;
                            i22 = i6;
                            f16 = f10;
                            f22 = f11;
                            f18 = f13;
                            f17 = f14;
                            i25 = 2400;
                            f25 = 0.3f;
                        }
                    }
                    i5 = i26;
                    f10 = f16;
                    f11 = f22;
                    f14 = f17;
                    f12 = f3;
                    i23 = i28;
                    i26 = i5 + max2;
                    f3 = f12;
                    i22 = i6;
                    f16 = f10;
                    f22 = f11;
                    f18 = f13;
                    f17 = f14;
                    i25 = 2400;
                    f25 = 0.3f;
                }
                i22 += max2;
                f20 = f3;
                f15 = f26;
                i23 = i23;
                f16 = f16;
                f22 = f22;
                f18 = f18;
                f17 = f17;
            }
            float f36 = f18;
            float f37 = f15;
            float f38 = f16;
            float f39 = f17;
            float min3 = Math.min(1.0f, 650.0f / f23);
            int i33 = 0;
            int i34 = 0;
            while (i33 < i8) {
                int i35 = 2400;
                if (i23 >= 2400) {
                    break;
                }
                int i36 = 0;
                while (i36 < i8 && i23 < i35) {
                    int i37 = iArr[(i33 * i8) + i36];
                    int i38 = i37 >>> 24;
                    int i39 = i8;
                    if (i38 > 24) {
                        i34++;
                        int i40 = i34 * 13;
                        if (S2(i40 + 5) <= (((i38 * 0.7f) / 255.0f) + 0.3f) * min3) {
                            float S25 = S2(i40 + 6);
                            float S26 = S2(i40 + 7);
                            float S27 = S2(i40 + 8);
                            f5 = min3;
                            float f40 = S25 - 0.5f;
                            int i41 = i23;
                            float f41 = max2;
                            float f42 = (f40 * f41) + f39 + i36;
                            float f43 = f36 + i33;
                            i = i33;
                            float f44 = S26 - 0.5f;
                            float f45 = (f41 * f44) + f43;
                            float f46 = f42 - f37;
                            float f47 = f45 - f38;
                            i3 = max2;
                            float sqrt = (float) Math.sqrt((f47 * f47) + (f46 * f46));
                            if (sqrt < hl.M(1.0f)) {
                                double d = S27 * 3.141592653589793d * 2.0d;
                                float cos = (float) Math.cos(d);
                                f7 = (float) Math.sin(d);
                                f8 = cos;
                            } else {
                                f7 = f47 / sqrt;
                                f8 = f46 / sqrt;
                            }
                            float S28 = ((S2(i40 + 9) * 13.0f) + 7.0f) * f24 * (z2 ? 0.6f : 1.0f);
                            float f48 = S27 * 0.05f;
                            float f49 = f8;
                            float f50 = f7;
                            float min4 = (Math.min(f48, 0.09f) * this.M5) + f42;
                            float x3 = b00.x(f44, 3.0f, f24, f3);
                            float x4 = b00.x(f40, 2.0f, f24, measuredHeight);
                            if (z2) {
                                f6 = max3;
                                S2 = W2(min4, f45, x3, x4, max3, S2(i40 + 10)) * 1.08f;
                                f9 = f48;
                                i4 = i34;
                                this.L5.k(min4, f45, dp1.g(S25, 0.2f, 0.38f, min4 - x3, x3), Math.min(f45, measuredHeight) - (((S26 * 10.0f) + 6.0f) * f24), x3, x4, S2, f9, R2(iArr6, T2(i37)));
                                hza hzaVar5 = this.L5;
                                float abs2 = (Math.abs(x3 - min4) * 1.35f) / S2;
                                hzaVar5.f(Math.max(-abs2, Math.min(abs2, f6)));
                            } else {
                                f9 = f48;
                                i4 = i34;
                                f6 = max3;
                                S2 = (S2(i40 + 10) * 0.2f) + 0.56f;
                                this.L5.k(min4, f45, dp1.g(S25, 0.25f, 0.3f, f3 - min4, min4), Math.min(f45, measuredHeight) - (((S26 * 22.0f) + 8.0f) * f24), x3, x4, S2, f9, R2(iArr6, T2(i37)));
                            }
                            hza hzaVar6 = this.L5;
                            int i42 = hzaVar6.D;
                            int i43 = ((i42 + r15) - 1) % hzaVar6.c;
                            hzaVar6.x[i43] = f49 * S28;
                            hzaVar6.y[i43] = f50 * S28;
                            i2 = i41 + 1;
                            fArr2[i41] = (S2 * 0.95f) + f9;
                            i36 += i3;
                            max3 = f6;
                            i8 = i39;
                            i34 = i4;
                            i33 = i;
                            max2 = i3;
                            i35 = 2400;
                            i23 = i2;
                            min3 = f5;
                        }
                    }
                    f5 = min3;
                    i = i33;
                    i2 = i23;
                    i3 = max2;
                    i4 = i34;
                    f6 = max3;
                    i36 += i3;
                    max3 = f6;
                    i8 = i39;
                    i34 = i4;
                    i33 = i;
                    max2 = i3;
                    i35 = 2400;
                    i23 = i2;
                    min3 = f5;
                }
                int i44 = max2;
                i33 += i44;
                max3 = max3;
                i8 = i8;
                min3 = min3;
                i23 = i23;
                max2 = i44;
            }
            if (i23 == 0) {
                createBitmap.recycle();
                return null;
            }
            Arrays.sort(fArr2, 0, i23);
            int i45 = i23 - 1;
            float f51 = i23;
            this.U5 = fArr2[Math.min(i45, (int) (0.72f * f51))] * 1000.0f;
            float f52 = fArr2[Math.min(i45, (int) (f51 * 0.95f))] * 1000.0f;
            this.V5 = f52;
            float f53 = this.U5;
            this.W5 = (Math.max(60.0f, f52 - f53) * 0.7f) + f53;
            this.O5 = createBitmap;
            this.P5 = f39;
            this.Q5 = f36;
            this.T5 = 0.0f;
            if (z2) {
                this.L5.U = this.N5;
            }
            this.X5 = true;
            RecordCircle recordCircle3 = this.C2;
            recordCircle3.P = true;
            recordCircle3.invalidate();
            cz1 cz1Var = this.a2;
            cz1Var.getClass();
            long uptimeMillis = SystemClock.uptimeMillis();
            if (cz1Var.c || cz1Var.e) {
                f4 = 1.0f;
            } else if (cz1Var.f) {
                f4 = cz1Var.a;
            } else {
                long j = cz1Var.H;
                if (j < 0) {
                    j = uptimeMillis;
                }
                f4 = cz1.a(uptimeMillis - j);
            }
            cz1Var.s = hl.S1(0.85f, 1.0f, f4) * hl.M(5.0f);
            cz1Var.n = true;
            if (cz1Var.G) {
                uptimeMillis -= 240;
            }
            cz1Var.r = uptimeMillis;
            cz1Var.y = 0.0f;
            cz1Var.x = 0.0f;
            cz1Var.w = 0.0f;
            cz1Var.c = false;
            cz1Var.d.stop();
            cz1Var.g().O(true, 0.0f);
            cz1Var.invalidate();
            this.n = 0.0f;
            this.h = 0.55f;
            x2();
            float f54 = this.V5 + 260.0f + 16.0f;
            ValueAnimator ofFloat = ValueAnimator.ofFloat(0.0f, f54);
            ofFloat.setDuration((long) f54);
            ofFloat.setInterpolator(new LinearInterpolator());
            ofFloat.addUpdateListener(new uv1(this, this.a2, hl.M(3.0f) + hl.M(12.0f), this.C2));
            ofFloat.addListener(new rw1(this));
            return ofFloat;
        } catch (Throwable unused) {
            return null;
        }
    }

    public final float e1(FrameLayout frameLayout) {
        float measuredHeight = getMeasuredHeight() - this.K7.f;
        float f = 0.0f;
        View view = frameLayout;
        while (view != null) {
            if (view == this) {
                return measuredHeight - f;
            }
            f += view.getTranslationY() + view.getTop();
            view = view.getParent() instanceof View ? (View) view.getParent() : null;
        }
        return frameLayout.getHeight() - hl.M(44.0f);
    }

    public final void e2(boolean z) {
        if (this.N2 || this.K0 == null || getWidth() == 0) {
            return;
        }
        wx1 wx1Var = this.F0;
        Editable text = wx1Var != null ? wx1Var.getText() : null;
        if (text == null || TextUtils.isEmpty(text.toString().trim()) || this.Q3 != null || X0()) {
            return;
        }
        StringBuilder sb = new StringBuilder(z ? "airewritehint_on_" : "airewritehint_off_");
        long j = W7;
        byte b = 0;
        if (j == 0) {
            try {
                j = org.telegram.messenger.a.b.getPackageManager().getPackageInfo(org.telegram.messenger.a.b.getPackageName(), 0).lastUpdateTime;
                W7 = j;
            } catch (Exception unused) {
                j = 1;
                W7 = 1L;
            }
        }
        sb.append(j);
        String sb2 = sb.toString();
        SharedPreferences e1 = ef7.e1();
        if (e1.getInt(sb2, 0) < 2) {
            ni5 ni5Var = this.G6;
            if (ni5Var != null && ni5Var.W && this.H6 == z) {
                return;
            }
            byte b2 = 1;
            e1.edit().putInt(sb2, e1.getInt(sb2, 0) + 1).apply();
            this.H6 = z;
            ni5 ni5Var2 = this.G6;
            if (ni5Var2 != null) {
                ni5Var2.f(true);
                this.G6 = null;
            }
            ni5 ni5Var3 = new ni5(getContext(), 3);
            this.G6 = ni5Var3;
            ni5Var3.r(13.0f);
            setHintGlass(ni5Var3);
            ni5Var3.q(true);
            ni5Var3.u(hl.T2(xd6.M0(z ? 2131755005 : 2131755006, null)));
            addView(ni5Var3, rwe.d(-1, 200.0f, 48, 0.0f, 0.0f, 0.0f, 0.0f));
            w1(ni5Var3);
            getViewTreeObserver().addOnPreDrawListener(new z(this, ni5Var3, b2));
            ni5Var3.r0 = new aw1(this, ni5Var3, b);
            ni5Var3.d = 3500L;
            ni5Var3.w();
        }
    }

    public final void f0() {
        l lVar = this.D2;
        rqa rqaVar = this.b2;
        if (lVar == null) {
            l lVar2 = new l(this, getContext());
            this.D2 = lVar2;
            lVar2.setVisibility(8);
            rqaVar.addView(this.D2, rwe.e(-1, -2, 80));
        }
        if (this.C2 != null) {
            return;
        }
        RecordCircle recordCircle = new RecordCircle(getContext());
        this.C2 = recordCircle;
        recordCircle.setVisibility(8);
        rqaVar.addView(this.C2, rwe.e(-1, -2, 80));
    }

    public final void f2() {
        cv1 cv1Var = this.E3;
        if (cv1Var == null || !gd2.V(cv1Var.e)) {
            return;
        }
        e31.b0(cv1Var).f(ef7.s1(this.R).l4.q1.f(), new pv1(this, (byte) 14)).j();
    }

    public final void g0() {
        if (this.e1 != null || getContext() == null) {
            return;
        }
        b6 b6Var = new b6(getContext(), (byte) 5);
        this.e1 = b6Var;
        b6Var.setClipChildren(false);
        this.e1.setVisibility(8);
        this.n2.addView(this.e1, rwe.c(44.0f, -1));
        this.e1.setOnTouchListener(new p8((byte) 28));
        b6 b6Var2 = this.e1;
        SlideTextView slideTextView = new SlideTextView(getContext());
        this.Z1 = slideTextView;
        b6Var2.addView(slideTextView, rwe.d(-1, -1.0f, 0, 45.0f, 0.0f, 0.0f, 0.0f));
        LinearLayout linearLayout = new LinearLayout(getContext());
        this.d = linearLayout;
        linearLayout.setOrientation(0);
        this.d.setPadding(hl.M(13.0f), 0, 0, 0);
        this.d.setFocusable(false);
        LinearLayout linearLayout2 = this.d;
        cz1 cz1Var = new cz1(this, getContext());
        this.a2 = cz1Var;
        linearLayout2.addView(cz1Var, rwe.t(28, 28, 16, 0, 0, 0, 0));
        this.a2.d(k0());
        this.a2.setOnClickListener(new sv1(this, (byte) 0));
        LinearLayout linearLayout3 = this.d;
        hz1 hz1Var = new hz1(this, getContext());
        this.Z0 = hz1Var;
        linearLayout3.addView(hz1Var, rwe.t(-1, -1, 16, 6, 0, 0, 0));
        this.e1.addView(this.d, rwe.e(-1, -1, 16));
    }

    public final void g1() {
        k(false);
        wrc wrcVar = this.r1;
        byte b = 1;
        if (wrcVar != null) {
            wrcVar.k("destroy", true);
            zrc zrcVar = wrcVar.h;
            if (zrcVar != null) {
                hl.C2(zrcVar);
                wrcVar.h = null;
            }
            orc orcVar = wrcVar.L;
            if (orcVar != null) {
                hl.C2(orcVar);
                wrcVar.L = null;
            }
            this.r1 = null;
        }
        if (this.m1) {
            this.m1 = false;
            DictationAsr.W(this.q1);
        }
        on3 on3Var = this.j1;
        if (on3Var != null) {
            DictationAsr.W(on3Var.n0);
            on3Var.o();
            uo3 uo3Var = on3Var.F;
            if (uo3Var != null) {
                uo3Var.a();
            }
            ha2 ha2Var = on3Var.b0;
            if (ha2Var != null) {
                ha2Var.f = null;
            }
            hl.C2(on3Var.s);
            hl.C2(on3Var.w);
            this.j1 = null;
        }
        l99 l99Var = this.i1;
        if (l99Var != null) {
            l99Var.T = true;
            jjc jjcVar = l99Var.n;
            if (jjcVar != null) {
                jjcVar.t0(false);
                l99Var.n.l0();
                l99Var.n = null;
            }
        }
        if (this.i1 != null && this.Q3 != null) {
            qu6 d0 = qu6.d0(this.R);
            long j = this.F3;
            cv1 cv1Var = this.E3;
            long c = (cv1Var == null || !cv1Var.x4) ? 0L : cv1Var.c();
            l99 l99Var2 = this.i1;
            float audioLeft = l99Var2 == null ? 0.0f : l99Var2.getAudioLeft();
            l99 l99Var3 = this.i1;
            d0.e2(j, c, audioLeft, l99Var3 == null ? 1.0f : l99Var3.getAudioRight());
        }
        this.N2 = true;
        lq7.f(this.R).n(this, lq7.l2);
        lq7.f(this.R).n(this, lq7.o2);
        lq7.f(this.R).n(this, lq7.p2);
        lq7.f(this.R).n(this, lq7.m2);
        lq7.f(this.R).n(this, lq7.X5);
        lq7.f(this.R).n(this, lq7.n2);
        lq7.f(this.R).n(this, lq7.k2);
        lq7.f(this.R).n(this, lq7.s);
        lq7.f(this.R).n(this, lq7.r2);
        lq7.f(this.R).n(this, lq7.t2);
        lq7.f(this.R).n(this, lq7.e2);
        lq7.f(this.R).n(this, lq7.z0);
        lq7.f(this.R).n(this, lq7.K);
        lq7.f(this.R).n(this, lq7.n1);
        lq7.f(this.R).n(this, lq7.s2);
        lq7.f(this.R).n(this, lq7.S2);
        lq7.f(this.R).n(this, lq7.Z2);
        lq7.f(this.R).n(this, lq7.i5);
        lq7.f(this.R).n(this, lq7.R3);
        lq7.e().n(this, lq7.l4);
        py1 py1Var = this.V0;
        if (py1Var != null) {
            py1Var.z();
        }
        pv1 pv1Var = this.I0;
        if (pv1Var != null) {
            hl.r(pv1Var);
            this.I0 = null;
        }
        PowerManager.WakeLock wakeLock = this.f3;
        if (wakeLock != null) {
            try {
                wakeLock.release();
                this.f3 = null;
            } catch (Exception e) {
                ed4.g(e, true);
            }
        }
        if (this.l3 && !this.d1) {
            hl.d3(new m9(this.D3, b));
        }
        rqa rqaVar = this.b2;
        if (rqaVar != null) {
            rqaVar.setDelegate(null);
        }
        lx1 lx1Var = this.r0;
        if (lx1Var != null) {
            lx1Var.e = false;
            lx1Var.dismiss();
        }
    }

    public boolean g2(Runnable runnable) {
        return false;
    }

    public hb getAdjustPanLayoutHelper() {
        return this.V;
    }

    public int getAnimatedTop() {
        return this.I2;
    }

    public ImageView getAttachButton() {
        return this.g2;
    }

    public View getAudioVideoButtonContainer() {
        return this.a1;
    }

    public int getBackgroundTop() {
        int top = getTop();
        View view = this.v2;
        return (view == null || view.getVisibility() != 0) ? top : top + this.v2.getLayoutParams().height;
    }

    public gv1 getBotWebViewButton() {
        if (this.l0 == null) {
            gv1 gv1Var = new gv1(getContext());
            this.l0 = gv1Var;
            gv1Var.setVisibility(8);
            W();
            this.l0.setBotMenuButton(this.m0);
            this.n2.addView(this.l0, rwe.e(-1, -1, 80));
        }
        return this.l0;
    }

    public int getCursorPosition() {
        wx1 wx1Var = this.F0;
        if (wx1Var == null) {
            return 0;
        }
        return wx1Var.getSelectionStart();
    }

    public CharSequence getDraftMessage() {
        if (this.O2 != null) {
            if (TextUtils.isEmpty(this.K2)) {
                return null;
            }
            return this.K2;
        }
        if (this.F0 == null || !L0()) {
            return null;
        }
        return this.F0.getText();
    }

    @Override // vib
    public float getEditFieldBottomOffset() {
        if (this.F0 == null) {
            return 0.0f;
        }
        return ((FrameLayout.LayoutParams) r1.getLayoutParams()).bottomMargin - hl.M(1.5f);
    }

    @Override // vib
    public Editable getEditText() {
        wx1 wx1Var = this.F0;
        if (wx1Var == null) {
            return null;
        }
        return wx1Var.getText();
    }

    public a77 getEditingMessageObject() {
        return this.O2;
    }

    public long getEffectId() {
        return this.o7;
    }

    public View getEmojiButton() {
        return this.R0;
    }

    public int getEmojiPadding() {
        return this.p3;
    }

    public a34 getEmojiView() {
        return this.V0;
    }

    public float getExitTransition() {
        return this.a5;
    }

    @Override // vib
    public CharSequence getFieldText() {
        if (this.F0 == null || !L0()) {
            return null;
        }
        return this.F0.getText();
    }

    public int getHeightWithTopView() {
        int measuredHeight = getMeasuredHeight();
        View view = this.v2;
        return (view == null || view.getVisibility() != 0) ? measuredHeight : (int) (measuredHeight - ((1.0f - getTopViewEnterProgress()) * this.v2.getLayoutParams().height));
    }

    public long getLineAnimationDelay() {
        return 0L;
    }

    public float getLockAnimatedTranslation() {
        return this.Z4;
    }

    /* JADX WARN: Code restructure failed: missing block: B:33:0x007a, code lost:
    
        if (r6.T3 == null) goto L31;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public int getMessagesCount() {
        e77 e77Var;
        c77 c77Var;
        cv1 cv1Var = this.E3;
        int size = (cv1Var == null || (e77Var = cv1Var.x5) == null || (c77Var = e77Var.b) == null) ? 0 : c77Var.g.size();
        wx1 wx1Var = this.F0;
        if (wx1Var == null || TextUtils.isEmpty(wx1Var.getText())) {
            if (this.S3 == null) {
            }
            size++;
        } else {
            String obj = this.F0.getText().toString();
            gp3 gp3Var = kba.J;
            String trim = obj.trim();
            if (trim.length() != 0) {
                while (obj.startsWith("\n")) {
                    obj = obj.substring(1);
                }
                while (obj.endsWith("\n")) {
                    obj = ls2.m(1, 0, obj);
                }
                trim = obj;
            }
            int t1 = ef7.s1(this.S.a).t1();
            if (trim.length() != 0) {
                size += (int) Math.ceil(trim.length() / t1);
            }
            size++;
        }
        return Math.max(1, size);
    }

    public RecordCircle getRecordCircle() {
        return this.C2;
    }

    public long getRecordTimerStartTime() {
        hz1 hz1Var = this.Z0;
        if (hz1Var == null || !hz1Var.a) {
            return 0L;
        }
        return hz1Var.d;
    }

    public a77 getReplyingMessageObject() {
        return this.I3;
    }

    public int getRestingFieldHeight() {
        wx1 wx1Var = this.F0;
        if (wx1Var == null) {
            return hl.M(44.0f);
        }
        FrameLayout.LayoutParams layoutParams = (FrameLayout.LayoutParams) wx1Var.getLayoutParams();
        return Math.max(hl.M(44.0f), this.F0.getLineHeight() + this.F0.getPaddingBottom() + this.F0.getPaddingTop() + layoutParams.topMargin + layoutParams.bottomMargin);
    }

    public int getSelectionLength() {
        wx1 wx1Var = this.F0;
        if (wx1Var == null) {
            return 0;
        }
        try {
            return wx1Var.getSelectionEnd() - this.F0.getSelectionStart();
        } catch (Exception e) {
            ed4.g(e, true);
            return 0;
        }
    }

    public View getSendButton() {
        return getSendButtonInternal().getVisibility() == 0 ? getSendButtonInternal() : this.a1;
    }

    public View getSendButtonInternal() {
        return this.K0;
    }

    public k97 getSendMessageSuggestionParams() {
        cv1 cv1Var = this.E3;
        if (cv1Var != null) {
            return cv1Var.y5;
        }
        return null;
    }

    public long getSendMonoForumPeerId() {
        cv1 cv1Var = this.E3;
        if (cv1Var != null) {
            return cv1Var.i7();
        }
        return 0L;
    }

    public vba getSenderSelectView() {
        return this.q0;
    }

    public rqa getSizeNotifierLayout() {
        return this.b2;
    }

    public float getSlideToCancelProgress() {
        return this.X4;
    }

    public CharSequence getSlowModeTimer() {
        if (this.H0 > 0) {
            return ((xpa) this.G0.c).getText();
        }
        return null;
    }

    public long getStarsPrice() {
        cv1 cv1Var = this.E3;
        return cv1Var != null ? cv1Var.getMessagesController().M1(cv1Var.a()) : ef7.s1(this.R).M1(this.F3);
    }

    public Drawable getStickersArrowDrawable() {
        return this.u4;
    }

    public int getStickersExpandedHeight() {
        return this.s4;
    }

    public ImageView getSuggestButton() {
        return this.l2;
    }

    public TLRPC.TL_textWithEntities getTextWithEntities() {
        TLRPC.TL_textWithEntities tL_textWithEntities = new TLRPC.TL_textWithEntities();
        CharSequence[] charSequenceArr = {new SpannableStringBuilder(getEditText())};
        tL_textWithEntities.entities = qu6.d0(wec.t0).Y(charSequenceArr, true, true);
        tL_textWithEntities.text = charSequenceArr[0].toString();
        return tL_textWithEntities;
    }

    public float getTopViewEnterProgress() {
        return this.L7.e;
    }

    public float getTopViewHeight() {
        View view = this.v2;
        if (view == null || view.getVisibility() != 0) {
            return 0.0f;
        }
        return this.v2.getLayoutParams().height;
    }

    public float getTopViewTranslation() {
        View view = this.v2;
        if (view == null || view.getVisibility() == 8) {
            return 0.0f;
        }
        return this.v2.getTranslationY();
    }

    public m9c getTrendingStickersAlert() {
        return this.P3;
    }

    public int getVisibleEmojiPadding() {
        if (this.X0) {
            return this.p3;
        }
        return 0;
    }

    public float getVisualHeight() {
        float f = this.I2;
        View view = this.v2;
        if (view != null && view.getVisibility() == 0) {
            f += (1.0f - getTopViewEnterProgress()) * this.v2.getLayoutParams().height;
        }
        return getMeasuredHeight() - f;
    }

    public final void h0() {
        if (this.y2 != null || this.E3 == null) {
            return;
        }
        Drawable mutate = getContext().getResources().getDrawable(R.drawable.input_calendar1).mutate();
        Drawable mutate2 = getContext().getResources().getDrawable(R.drawable.input_calendar2).mutate();
        int i = xrb.Nl;
        PorterDuff.Mode mode = PorterDuff.Mode.MULTIPLY;
        trb trbVar = this.K4;
        vsb.x(this, mutate, i, trbVar, mode);
        vsb.x(this, mutate2, xrb.ag, trbVar, mode);
        jn2 jn2Var = new jn2(mutate, mutate2);
        fx1 fx1Var = new fx1(this, getContext());
        this.y2 = fx1Var;
        fx1Var.setImageDrawable(jn2Var);
        this.y2.setVisibility(8);
        this.y2.setContentDescription(xd6.M0(2131745568, null));
        this.y2.setScaleType(ImageView.ScaleType.CENTER);
        fx1 fx1Var2 = this.y2;
        int i2 = xrb.i6;
        vsb.R(fx1Var2, xrb.f0(J0(i2), 1, -1), null, vsb.M(i2), trbVar);
        this.n2.addView(this.y2, 2, rwe.e(44, 44, 85));
        this.y2.setOnClickListener(new sv1(this, (byte) 7));
        this.y2.setTranslationX(0.0f);
    }

    public final void h2() {
        i2(1, 0, true, true);
    }

    @Override // android.view.View
    public final boolean hasOverlappingRendering() {
        return false;
    }

    public final void i(TLRPC.Document document) {
        qu6.d0(this.R).c(document, (int) (System.currentTimeMillis() / 1000), true);
        py1 py1Var = this.V0;
        if (py1Var == null || document == null) {
            return;
        }
        boolean isEmpty = py1Var.j1.isEmpty();
        py1Var.W();
        if (isEmpty) {
            py1Var.Y(false);
        }
    }

    public final void i0() {
        if (this.q0 != null || getContext() == null) {
            return;
        }
        vba vbaVar = new vba(getContext());
        ImageReceiver imageReceiver = new ImageReceiver(vbaVar);
        vbaVar.a = imageReceiver;
        vbaVar.b = new rb0((trb) null);
        vbaVar.d = new Paint(1);
        Paint paint = new Paint(1);
        vbaVar.e = paint;
        imageReceiver.q0(hl.M(28.0f));
        paint.setStrokeWidth(hl.M(2.0f));
        paint.setStrokeCap(Paint.Cap.ROUND);
        paint.setStyle(Paint.Style.STROKE);
        vbaVar.updateColors();
        vbaVar.setContentDescription(xd6.a0("AccDescrSendAsPeer", null, 2131754770, ""));
        this.q0 = vbaVar;
        vbaVar.setOnClickListener(new sv1(this, (byte) 2));
        this.q0.setVisibility(8);
        this.n2.addView(this.q0, rwe.d(36, 36.0f, 83, 4.66f, 4.0f, 4.66f, 4.0f));
    }

    public final void i1() {
        this.Y2 = true;
        wrc wrcVar = this.r1;
        if (wrcVar != null) {
            wrcVar.k("chat paused", true);
        }
        if (k0() && this.u3) {
            o0();
        }
        lx1 lx1Var = this.r0;
        if (lx1Var != null) {
            lx1Var.e = false;
            lx1Var.dismiss();
        }
        if (this.o3) {
            this.a3 = true;
        }
        iw1 iw1Var = new iw1(this, (byte) 9);
        this.i7 = iw1Var;
        hl.e3(iw1Var, 500L);
    }

    public final void i2(int i, int i2, boolean z, boolean z2) {
        byte b;
        boolean z3;
        boolean z4;
        int i3;
        ViewGroup viewGroup;
        int i4;
        float f;
        if (i != 2) {
            pn pnVar = this.z4;
            gx1 gx1Var = this.M4;
            Property property = View.TRANSLATION_Y;
            boolean z5 = false;
            boolean z6 = false;
            boolean z7 = false;
            if (i == 1) {
                if (i2 == 0) {
                    if (this.D3 == null && this.V0 == null) {
                        return;
                    } else {
                        a0();
                    }
                }
                if (i2 == 0) {
                    w();
                    if (this.X0) {
                        this.V0.getVisibility();
                    }
                    this.V0.setVisibility(0);
                    this.X0 = true;
                    my1 my1Var = this.w2;
                    if (my1Var == null || my1Var.getVisibility() == 8) {
                        i3 = 0;
                    } else {
                        this.w2.setVisibility(8);
                        this.Y0 = false;
                        i3 = this.w2.getMeasuredHeight();
                    }
                    this.V0.setShowing(true);
                    py1 py1Var = this.V0;
                    this.d4 = 0;
                    viewGroup = py1Var;
                } else if (i2 == 1) {
                    if (this.Y0) {
                        this.w2.getVisibility();
                    }
                    this.Y0 = true;
                    py1 py1Var2 = this.V0;
                    if (py1Var2 == null || py1Var2.getVisibility() == 8) {
                        i4 = 0;
                    } else {
                        this.c2.removeView(this.V0);
                        this.V0.setVisibility(8);
                        this.V0.setShowing(false);
                        this.X0 = false;
                        i4 = this.V0.getMeasuredHeight();
                    }
                    this.w2.setVisibility(0);
                    my1 my1Var2 = this.w2;
                    this.d4 = 1;
                    ef7.s1(this.R).Y3.edit().remove("closed_botkeyboard_" + getTopicKeyString()).apply();
                    i3 = i4;
                    viewGroup = my1Var2;
                } else {
                    i3 = 0;
                    viewGroup = null;
                }
                this.U2 = i2;
                if (this.m3 <= 0) {
                    f = 200.0f;
                    this.m3 = ef7.d1().getInt("kbd_height", hl.M(200.0f));
                } else {
                    f = 200.0f;
                }
                int i5 = this.n3;
                if (i5 <= 0) {
                    i5 = ef7.d1().getInt("kbd_height_land3", hl.M(f));
                    this.n3 = i5;
                }
                Point point = hl.q;
                if (point.x <= point.y) {
                    i5 = this.m3;
                }
                cv1 cv1Var = this.E3;
                if (cv1Var != null && cv1Var.getParentLayout() != null) {
                    i5 -= ((ActionBarLayout) cv1Var.getParentLayout()).u(false);
                }
                if (i2 == 1) {
                    i5 = Math.min(this.w2.getKeyboardHeight(), i5);
                }
                my1 my1Var3 = this.w2;
                if (my1Var3 != null) {
                    my1Var3.setPanelHeight(i5);
                }
                if (viewGroup != null && this.I7 == null) {
                    FrameLayout.LayoutParams layoutParams = (FrameLayout.LayoutParams) viewGroup.getLayoutParams();
                    layoutParams.height = i5;
                    viewGroup.setLayoutParams(layoutParams);
                }
                if (!hl.E) {
                    hl.u1(this.F0);
                }
                rqa rqaVar = this.b2;
                if (rqaVar != null) {
                    this.p3 = i5;
                    rqaVar.requestLayout();
                    O1(true, true);
                    t2(true);
                    l1();
                    if (this.X2 && !this.o3 && i5 != i3 && z) {
                        iw1 iw1Var = new iw1(this, z7 ? 1 : 0);
                        if (this.w) {
                            this.x = iw1Var;
                        } else {
                            AnimatorSet animatorSet = new AnimatorSet();
                            this.W0 = animatorSet;
                            float f2 = i5 - i3;
                            if (this.I7 != null) {
                                animatorSet.playTogether(ValueAnimator.ofFloat(f2, 0.0f));
                            } else {
                                viewGroup.setTranslationY(f2);
                                this.W0.playTogether(ObjectAnimator.ofFloat(viewGroup, (Property<ViewGroup, Float>) property, f2, 0.0f));
                            }
                            this.W0.setInterpolator(hb.w);
                            this.W0.setDuration(250L);
                            this.W0.addListener(new v5(this, iw1Var, (byte) 12));
                            hl.e3(gx1Var, 50L);
                            pnVar.d();
                        }
                        requestLayout();
                    }
                }
                g7d g7dVar = this.I7;
                if (g7dVar != null) {
                    ((k7d) g7dVar).h(i5);
                }
            } else {
                if (this.R0 != null) {
                    O1(false, true);
                }
                this.U2 = -1;
                py1 py1Var3 = this.V0;
                if (py1Var3 != null) {
                    if (i == 2 && !hl.D && !hl.E) {
                        this.v4 = false;
                        az1 az1Var = this.O3;
                        if (az1Var != null) {
                            az1Var.o(0.0f);
                        }
                        this.c2.removeView(this.V0);
                        this.V0 = null;
                    } else if (!this.X2 || this.o3 || this.o4) {
                        az1 az1Var2 = this.O3;
                        if (az1Var2 != null) {
                            az1Var2.o(0.0f);
                        }
                        z5 = false;
                        this.p3 = 0;
                        this.c2.removeView(this.V0);
                        this.V0.setVisibility(8);
                        this.V0.setShowing(false);
                    } else {
                        this.X0 = true;
                        this.d4 = 0;
                        py1Var3.setShowing(false);
                        jw1 jw1Var = new jw1(this, i, z6 ? 1 : 0);
                        if (this.w) {
                            z3 = false;
                            this.x = jw1Var;
                        } else {
                            AnimatorSet animatorSet2 = new AnimatorSet();
                            this.W0 = animatorSet2;
                            g7d g7dVar2 = this.I7;
                            py1 py1Var4 = this.V0;
                            if (g7dVar2 != null) {
                                z3 = false;
                                animatorSet2.playTogether(ValueAnimator.ofFloat(py1Var4.getMeasuredHeight()), ValueAnimator.ofFloat(0.0f, 1.0f));
                            } else {
                                z3 = false;
                                animatorSet2.playTogether(ObjectAnimator.ofFloat(py1Var4, (Property<py1, Float>) property, py1Var4.getMeasuredHeight()));
                            }
                            this.W0.setInterpolator(hb.w);
                            this.W0.setDuration(250L);
                            pnVar.d();
                            this.W0.addListener(new v5(this, jw1Var, (byte) 13));
                        }
                        hl.e3(gx1Var, 50L);
                        requestLayout();
                        z5 = z3;
                    }
                    this.X0 = z5;
                }
                my1 my1Var4 = this.w2;
                if (my1Var4 != null && my1Var4.getVisibility() == 0) {
                    if (i != 2 || hl.D || hl.E) {
                        if (this.X2 && !this.o3) {
                            if (this.Y0) {
                                this.d4 = 1;
                            }
                            AnimatorSet animatorSet3 = new AnimatorSet();
                            this.W0 = animatorSet3;
                            g7d g7dVar3 = this.I7;
                            my1 my1Var5 = this.w2;
                            if (g7dVar3 != null) {
                                b = 0;
                                animatorSet3.playTogether(ValueAnimator.ofFloat(my1Var5.getMeasuredHeight()));
                            } else {
                                b = 0;
                                animatorSet3.playTogether(ObjectAnimator.ofFloat(my1Var5, (Property<my1, Float>) property, my1Var5.getMeasuredHeight()));
                            }
                            this.W0.setInterpolator(hb.w);
                            this.W0.setDuration(250L);
                            this.W0.addListener(new uy1(this, i, b));
                            pnVar.d();
                            hl.e3(gx1Var, 50L);
                            requestLayout();
                        } else if (!this.Z3) {
                            this.w2.setVisibility(8);
                        }
                    }
                    this.Y0 = false;
                }
                if (i2 == 1 && this.b3 != null) {
                    ef7.s1(this.R).Y3.edit().putInt("closed_botkeyboard_" + getTopicKeyString(), this.b3.e1()).apply();
                }
                t2(true);
                g7d g7dVar4 = this.I7;
                if (g7dVar4 != null) {
                    ((k7d) g7dVar4).i(z2);
                }
            }
            if (this.m4 || this.n4) {
                P(true);
            }
            if (!this.o4 || i == 1) {
                z4 = false;
            } else {
                z4 = false;
                a2(false, false, false, true);
            }
            y2(z4);
            I();
        }
    }

    public final void j(TLRPC.Document document) {
        a0();
        py1 py1Var = this.V0;
        int i = py1Var.d1;
        qu6.d0(i).d(0, null, document, (int) (System.currentTimeMillis() / 1000), false);
        boolean isEmpty = py1Var.k1.isEmpty();
        py1Var.k1 = qu6.d0(i).j0(0, true);
        s24 s24Var = py1Var.z0;
        if (s24Var != null) {
            s24Var.f();
        }
        if (isEmpty) {
            py1Var.Y(false);
        }
    }

    public final void j0() {
        ValueAnimator valueAnimator = this.V6;
        if (valueAnimator != null) {
            valueAnimator.cancel();
            this.V6 = null;
        }
        if (!this.u3) {
            q0(false, false);
            return;
        }
        if (this.T6) {
            this.U6 = 1.0f;
            this.H1 = SystemClock.uptimeMillis() + 1500;
        }
        this.T6 = false;
    }

    public final void j1() {
        wx1 wx1Var;
        this.Y2 = false;
        if (ef7.e1().getBoolean("design_voice_live_field", true)) {
            byte b = 3;
            long[] jArr = {150, 500, 1200};
            for (int i = 0; i < 3; i++) {
                hl.e3(new iw1(this, b), jArr[i]);
            }
        }
        iw1 iw1Var = this.i7;
        if (iw1Var != null) {
            hl.r(iw1Var);
            this.i7 = null;
        }
        if (K0() && z()) {
            return;
        }
        getVisibility();
        if (!this.a3 || org.telegram.ui.ActionBar.e.hasSheets(this.E3)) {
            return;
        }
        this.a3 = false;
        az1 az1Var = this.O3;
        if (az1Var != null) {
            az1Var.X0();
        }
        if (this.G2 == 0 && (wx1Var = this.F0) != null) {
            wx1Var.requestFocus();
        }
        hl.F3(this.F0);
        if (hl.D || this.o3 || hl.E) {
            return;
        }
        this.Z3 = true;
        gx1 gx1Var = this.g4;
        hl.r(gx1Var);
        hl.e3(gx1Var, 100L);
    }

    public final void j2() {
        az1 az1Var = this.O3;
        if ((az1Var == null || !az1Var.g()) && ig3.y(this.F3)) {
            TLRPC.Chat M0 = ef7.s1(this.S.a).M0(Long.valueOf(-this.F3));
            e31 b0 = e31.b0(this.E3);
            StringBuilder sb = new StringBuilder();
            if (gd2.p(M0)) {
                sb.append(xd6.M0(2131745327, null));
            }
            if (gd2.u(M0)) {
                if (sb.length() > 0) {
                    sb.append(", ");
                }
                sb.append(xd6.M0(2131745324, null));
            }
            if (gd2.t(M0)) {
                if (sb.length() > 0) {
                    sb.append(", ");
                }
                sb.append(xd6.M0(2131745325, null));
            }
            if (gd2.o(M0)) {
                if (sb.length() > 0) {
                    sb.append(", ");
                }
                sb.append(xd6.M0(2131745328, null));
            }
            if (gd2.l(M0)) {
                if (sb.length() > 0) {
                    sb.append(", ");
                }
                sb.append(xd6.M0(2131745329, null));
            }
            if (gd2.v(M0)) {
                if (sb.length() > 0) {
                    sb.append(", ");
                }
                sb.append(xd6.M0(2131745323, null));
            }
            if (gd2.s(M0)) {
                if (sb.length() > 0) {
                    sb.append(", ");
                }
                sb.append(xd6.M0(2131745326, null));
            }
            if (gd2.m(M0)) {
                if (sb.length() > 0) {
                    sb.append(", ");
                }
                sb.append(xd6.M0(2131745330, null));
            }
            b0.G(R.raw.passcode_lock_close, 3, xd6.a0("SendPlainTextRestrictionHint", null, 2131745312, sb.toString())).j();
        }
    }

    public final void k(boolean z) {
        cv1 cv1Var;
        if (this.A6 >= 0) {
            ConnectionsManager.getInstance(this.R).cancelRequest(this.A6, true);
            this.A6 = -1;
        }
        gx1 gx1Var = this.D6;
        if (gx1Var != null) {
            hl.r(gx1Var);
            this.D6 = null;
        }
        this.B6 = false;
        dc dcVar = this.y6;
        if (dcVar != null) {
            dcVar.e(false);
        }
        m();
        if (!z || (cv1Var = this.E3) == null) {
            return;
        }
        e31.b0(cv1Var).Q(R.raw.error, 36, "Couldn't rewrite the message. It wasn't sent.").j();
    }

    public final boolean k0() {
        if (this.l1) {
            return (this.T2 && this.d1) ? false : true;
        }
        return false;
    }

    /* JADX WARN: Can't wrap try/catch for region: R(14:(1:281)(1:202)|203|(8:205|(1:279)(1:209)|(1:278)(1:215)|216|(4:218|(1:220)(1:226)|221|(1:225))|(1:228)(1:277)|229|(1:231))(1:280)|232|(3:234|(1:236)(1:238)|237)|239|(3:(1:242)(1:258)|(2:246|(1:256))|257)|259|(4:261|(1:275)(1:265)|266|(5:268|269|270|271|272))|276|269|270|271|272) */
    /* JADX WARN: Can't wrap try/catch for region: R(35:15|(1:17)|18|(1:189)(1:24)|25|(3:27|(1:31)|32)(2:143|(3:145|(1:149)|150)(1:(9:152|(1:154)(1:179)|155|(3:159|(1:161)|162)|163|(3:165|(1:171)|172)|173|(1:177)|178)(1:(23:185|(1:187)|188|34|(1:38)|39|(3:48|(1:50)|51)|(1:142)|54|(2:136|(1:138)(1:139))(1:64)|(1:135)(1:68)|(1:134)(1:72)|(1:133)|(1:86)|(4:(1:89)(1:96)|90|91|(1:95))|(1:132)(1:102)|(1:104)|105|(3:(1:108)(1:124)|(2:112|(1:122))|123)|125|126|127|128))))|33|34|(2:36|38)|39|(6:41|44|46|48|(0)|51)|(0)|140|142|54|(1:56)|136|(0)(0)|(1:66)|135|(1:70)|134|(2:74|76)|133|(1:86)|(0)|(1:98)|132|(0)|105|(0)|125|126|127|128) */
    /* JADX WARN: Removed duplicated region for block: B:104:0x03e6  */
    /* JADX WARN: Removed duplicated region for block: B:107:0x0400  */
    /* JADX WARN: Removed duplicated region for block: B:138:0x031a  */
    /* JADX WARN: Removed duplicated region for block: B:139:0x033e  */
    /* JADX WARN: Removed duplicated region for block: B:50:0x02a4  */
    /* JADX WARN: Removed duplicated region for block: B:88:0x0381  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final boolean k1(View view) {
        TLRPC.User user;
        int measuredHeight;
        wx1 wx1Var;
        e77 e77Var;
        c77 c77Var;
        ArrayList arrayList;
        r rVar;
        boolean z;
        e77 e77Var2;
        ez1 s;
        jw5 jw5Var;
        boolean z2;
        boolean z3;
        boolean z4;
        String str;
        ArrayList arrayList2;
        wx1 wx1Var2;
        byte b = 0;
        if (!c()) {
            byte b2 = 5;
            cv1 cv1Var = this.E3;
            if ((cv1Var == null || cv1Var.g4 != 5) && !this.N7.f) {
                boolean z5 = this.k6;
                byte b3 = 16;
                ex1 ex1Var = this.K0;
                trb trbVar = this.K4;
                byte b4 = 1;
                if (z5 || !(((wx1Var = this.F0) != null && !TextUtils.isEmpty(wx1Var.getText())) || cv1Var == null || (e77Var = cv1Var.x5) == null || (c77Var = e77Var.b) == null || (arrayList = c77Var.e) == null || arrayList.isEmpty())) {
                    boolean z6 = cv1Var != null && jfc.D(cv1Var.i());
                    if (this.P0 == null) {
                        ActionBarPopupWindow$ActionBarPopupWindowLayout actionBarPopupWindow$ActionBarPopupWindowLayout = new ActionBarPopupWindow$ActionBarPopupWindowLayout(this.D3, trbVar);
                        this.P0 = actionBarPopupWindow$ActionBarPopupWindowLayout;
                        actionBarPopupWindow$ActionBarPopupWindowLayout.setAnimationEnabled(false);
                        this.P0.setOnTouchListener(new px1(this));
                        this.P0.setDispatchKeyEventListener(new hw1(this));
                        this.P0.setShownFromBottom(false);
                        boolean z7 = cv1Var != null && cv1Var.L4();
                        boolean z8 = !z6 && (this.H0 <= 0 || c());
                        if (z7) {
                            boolean z9 = !z8;
                            a8 a8Var = new a8(0, this.K4, getContext(), true, z9);
                            this.q6 = a8Var;
                            if (z6) {
                                a8Var.j(xd6.M0(2131745234, null), R.drawable.msg_calendar2, null);
                            } else {
                                a8Var.j(xd6.M0(2131745579, null), R.drawable.msg_calendar2, null);
                            }
                            this.q6.setMinimumWidth(hl.M(196.0f));
                            this.q6.setOnClickListener(new sv1(this, (byte) 14));
                            this.P0.a(this.q6, rwe.o(-1, 44));
                            boolean z10 = qia.a;
                            SharedPreferences.Editor edit = ef7.e1().edit();
                            edit.putInt("scheduledHintShows", 3);
                            edit.apply();
                            if (!z6 && this.F3 > 0) {
                                a8 a8Var2 = new a8(0, this.K4, getContext(), true, z9);
                                this.c = a8Var2;
                                a8Var2.j(xd6.M0(2131745306, null), R.drawable.msg_online, null);
                                this.c.setMinimumWidth(hl.M(196.0f));
                                this.c.setOnClickListener(new sv1(this, (byte) 15));
                                this.P0.a(this.c, rwe.o(-1, 44));
                            }
                        }
                        if (z8) {
                            a8 a8Var3 = new a8(0, this.K4, getContext(), !z7, true);
                            user = null;
                            a8Var3.j(xd6.M0(2131745303, null), R.drawable.input_notify_off, null);
                            a8Var3.setMinimumWidth(hl.M(196.0f));
                            a8Var3.setOnClickListener(new sv1(this, b3));
                            this.P0.a(a8Var3, rwe.o(-1, 44));
                        } else {
                            user = null;
                        }
                        qx1 qx1Var = new qx1(this, this.P0);
                        this.O0 = qx1Var;
                        qx1Var.b = false;
                        qx1Var.setAnimationStyle(R.style.PopupContextAnimation2);
                        this.O0.setOutsideTouchable(true);
                        this.O0.setClippingEnabled(true);
                        this.O0.setInputMethodMode(2);
                        this.O0.setSoftInputMode(0);
                        this.O0.getContentView().setFocusableInTouchMode(true);
                        boolean z11 = qia.a;
                        SharedPreferences.Editor edit2 = ef7.e1().edit();
                        edit2.putInt("scheduledOrNoSoundHintShows", 3);
                        edit2.apply();
                        az1 az1Var = this.O3;
                        if (az1Var != null) {
                            az1Var.O1();
                        }
                    } else {
                        user = null;
                    }
                    a8 a8Var4 = this.q6;
                    if (a8Var4 != null) {
                        a8Var4.setVisibility(this.P ? 8 : 0);
                    }
                    if (this.c != null) {
                        TLRPC.User i = cv1Var == null ? user : cv1Var.i();
                        if (i != null && !i.bot) {
                            TLRPC.UserStatus userStatus = i.status;
                            if (!(userStatus instanceof TLRPC.TL_userStatusEmpty) && !(userStatus instanceof TLRPC.TL_userStatusOnline) && !(userStatus instanceof TLRPC.TL_userStatusRecently) && !(userStatus instanceof TLRPC.TL_userStatusLastMonth) && !(userStatus instanceof TLRPC.TL_userStatusLastWeek)) {
                                this.c.setVisibility(0);
                            }
                        }
                        this.c.setVisibility(8);
                    }
                    this.P0.setupRadialSelectors(J0(xrb.I5));
                    this.P0.measure(View.MeasureSpec.makeMeasureSpec(hl.M(1000.0f), TLObject.FLAG_31), View.MeasureSpec.makeMeasureSpec(hl.M(1000.0f), TLObject.FLAG_31));
                    this.O0.setFocusable(true);
                    int[] iArr = this.C3;
                    view.getLocationInWindow(iArr);
                    if (this.o3) {
                        int measuredHeight2 = getMeasuredHeight();
                        View view2 = this.v2;
                        if (measuredHeight2 > hl.M((view2 == null || view2.getVisibility() != 0) ? 58.0f : 102.0f)) {
                            measuredHeight = view.getMeasuredHeight() + iArr[1];
                            this.O0.showAtLocation(view, 51, hl.M(8.0f) + ((view.getMeasuredWidth() + iArr[0]) - this.P0.getMeasuredWidth()), measuredHeight);
                            this.O0.b();
                            ex1Var.invalidate();
                            view.performHapticFeedback(3, 2);
                            return true;
                        }
                    }
                    measuredHeight = (iArr[1] - this.P0.getMeasuredHeight()) - hl.M(2.0f);
                    this.O0.showAtLocation(view, 51, hl.M(8.0f) + ((view.getMeasuredWidth() + iArr[0]) - this.P0.getMeasuredWidth()), measuredHeight);
                    this.O0.b();
                    ex1Var.invalidate();
                    view.performHapticFeedback(3, 2);
                    return true;
                }
                z87 z87Var = this.M0;
                if (z87Var != null) {
                    z87Var.f(false);
                }
                hl.r(this.p6);
                rx1 rx1Var = new rx1(this, getContext(), trbVar, b);
                this.M0 = rx1Var;
                rx1Var.setOnDismissListener(new dw1(this, b4));
                boolean z12 = (this.S3 == null && ((wx1Var2 = this.F0) == null || TextUtils.isEmpty(wx1Var2.getText()))) ? false : true;
                ArrayList arrayList3 = new ArrayList();
                if (this.t2 != null) {
                    TLRPC.TL_message tL_message = new TLRPC.TL_message();
                    tL_message.id = 0;
                    tL_message.out = true;
                    tL_message.peer_id = ef7.s1(this.R).y1(this.F3);
                    tL_message.from_id = ef7.s1(this.R).y1(wec.h(this.R).e());
                    tL_message.rich_message = this.t2;
                    a77 a77Var = new a77(this.R, tL_message, false, true);
                    a77 a77Var2 = this.I3;
                    if (a77Var2 != null && !a77Var2.p) {
                        a77Var.C = a77Var2;
                    }
                    a77Var.W2 = Boolean.TRUE;
                    a77Var.n0(null);
                    a77Var.w1 = true;
                    a77Var.B0 = true;
                    arrayList3.add(a77Var);
                } else if (this.Q3 != null) {
                    TLRPC.TL_message tL_message2 = new TLRPC.TL_message();
                    tL_message2.id = 0;
                    tL_message2.out = true;
                    tL_message2.peer_id = ef7.s1(this.R).y1(this.F3);
                    tL_message2.from_id = ef7.s1(this.R).y1(wec.h(this.R).e());
                    TLRPC.TL_messageMediaDocument tL_messageMediaDocument = new TLRPC.TL_messageMediaDocument();
                    tL_message2.media = tL_messageMediaDocument;
                    tL_messageMediaDocument.voice = true;
                    tL_messageMediaDocument.document = this.Q3;
                    tL_message2.send_state = 1;
                    tL_message2.attachPath = this.R3;
                    a77 a77Var3 = new a77(this.R, tL_message2, false, true);
                    a77 a77Var4 = this.I3;
                    if (a77Var4 != null && !a77Var4.p) {
                        a77Var3.C = a77Var4;
                    }
                    a77Var3.W2 = Boolean.TRUE;
                    a77Var3.n0(null);
                    a77Var3.w1 = true;
                    a77Var3.B0 = true;
                    arrayList3.add(a77Var3);
                } else if (z12) {
                    TLRPC.TL_message tL_message3 = new TLRPC.TL_message();
                    tL_message3.id = 0;
                    tL_message3.out = true;
                    tL_message3.peer_id = ef7.s1(this.R).y1(this.F3);
                    tL_message3.from_id = ef7.s1(this.R).y1(wec.h(this.R).e());
                    wx1 wx1Var3 = this.F0;
                    CharSequence[] charSequenceArr = {new SpannableStringBuilder(wx1Var3 == null ? "" : wx1Var3.getTextToUse())};
                    a77.d(charSequenceArr[0], true);
                    tL_message3.entities.addAll(qu6.d0(this.R).Y(charSequenceArr, true, true));
                    tL_message3.message = charSequenceArr[0].toString();
                    a77 a77Var5 = this.I3;
                    if (a77Var5 != null && !a77Var5.p) {
                        TLRPC.TL_messageReplyHeader tL_messageReplyHeader = new TLRPC.TL_messageReplyHeader();
                        a77 a77Var6 = this.J3;
                        if (a77Var6 != null) {
                            tL_messageReplyHeader.flags |= 2;
                            tL_messageReplyHeader.reply_to_top_id = a77Var6.e1();
                        }
                        tL_messageReplyHeader.flags |= 16;
                        tL_messageReplyHeader.reply_to_msg_id = this.I3.e1();
                        tL_message3.reply_to = tL_messageReplyHeader;
                    }
                    if (this.M3 != null) {
                        TLRPC.TL_messageMediaWebPage tL_messageMediaWebPage = new TLRPC.TL_messageMediaWebPage();
                        tL_messageMediaWebPage.webpage = this.M3;
                        if (cv1Var != null && (e77Var2 = cv1Var.x5) != null && e77Var2.o) {
                            boolean z13 = e77Var2.q;
                            tL_messageMediaWebPage.force_small_media = z13;
                            tL_messageMediaWebPage.force_large_media = !z13;
                            tL_message3.invert_media = e77Var2.r;
                        }
                        tL_message3.media = tL_messageMediaWebPage;
                    }
                    a77 a77Var7 = new a77(this.R, tL_message3, false, false);
                    a77 a77Var8 = this.I3;
                    if (a77Var8 != null && !a77Var8.p) {
                        a77Var7.C = a77Var8;
                    }
                    a77Var7.B0 = true;
                    a77Var7.W2 = Boolean.TRUE;
                    a77Var7.D = 0;
                    a77Var7.n0(null);
                    a77Var7.w1 = true;
                    arrayList3.add(a77Var7);
                } else if (cv1Var != null && (rVar = cv1Var.q3) != null && rVar.getTextureView() != null) {
                    z87 z87Var2 = this.M0;
                    TextureView textureView = cv1Var.q3.getTextureView();
                    z87Var2.getClass();
                    if (textureView != null) {
                        z87Var2.l0 = new RectF();
                        int[] iArr2 = new int[2];
                        textureView.getLocationOnScreen(iArr2);
                        z87Var2.l0.set(iArr2[0], iArr2[1], textureView.getWidth() + r10, textureView.getHeight() + iArr2[1]);
                    }
                    z = true;
                    this.M0.r(arrayList3);
                    if (z12 && this.Q3 == null) {
                        z87 z87Var3 = this.M0;
                        wx1 wx1Var4 = this.F0;
                        c cVar = new c(this, (byte) 26);
                        mw1 mw1Var = new mw1(this, b);
                        z87Var3.S = wx1Var4;
                        z87Var3.U = cVar;
                        z87Var3.V = mw1Var;
                    }
                    s = this.M0.s(ex1Var, true, new v6(b4, this, z12));
                    if (s != null && this.y6 != null && z12 && this.Q3 == null && fc.b(this.R, l()) != null) {
                        dc dcVar = this.y6;
                        s.h0 = dcVar;
                        arrayList2 = dcVar.Q;
                        if (!arrayList2.contains(s)) {
                            arrayList2.add(s);
                        }
                        s.invalidate();
                        this.M0.setOnDismissListener(new cf(this, this.y6, s, b2));
                    }
                    if ((!z12 || z) && this.F3 >= 0) {
                        this.M0.a(cv1Var);
                        this.M0.p(this.o7);
                    }
                    jw5 I = jw5.I(this, trbVar, ex1Var);
                    if (cv1Var == null && !cv1Var.x() && !this.k6 && l() != 0 && fc.b(this.R, l()) != null) {
                        I.a(0, d1(), xd6.M0(2131755004, null), null, xrb.F8, xrb.E8, new iw1(this, (byte) 14));
                        z2 = true;
                        jw5Var = I;
                    } else if (E()) {
                        jw5Var = I;
                        z2 = false;
                    } else {
                        I.a(0, d1(), xd6.M0(2131754948, null), null, xrb.F8, xrb.E8, new iw1(this, (byte) 10));
                        jw5Var = I;
                        z2 = true;
                    }
                    z3 = cv1Var == null && jfc.D(cv1Var.i());
                    z4 = cv1Var == null && cv1Var.L4();
                    if (!z3 || (this.H0 > 0 && !c())) {
                        b4 = 0;
                    }
                    if (z2 && (z4 || b4 != 0 || (cv1Var != null && this.O3 != null && gd2.p0(cv1Var.e)))) {
                        jw5Var.k();
                    }
                    if (z4) {
                        jw5Var.b(R.drawable.msg_calendar2, xd6.M0(z3 ? 2131745234 : 2131745579, null), new iw1(this, (byte) 11), false);
                        if (!z3 && this.F3 > 0) {
                            jw5Var.b(R.drawable.msg_online, xd6.M0(2131745306, null), new iw1(this, (byte) 12), false);
                            this.c = jw5Var.B();
                        }
                    }
                    if (cv1Var == null && this.O3 != null && gd2.p0(cv1Var.e)) {
                        str = null;
                        jw5Var.b(R.drawable.input_suggest_paid_24, xd6.M0(2131746790, null), new iw1(this, (byte) 13), false);
                    } else {
                        str = null;
                    }
                    if (b4 != 0) {
                        jw5Var.b(R.drawable.input_notify_off, xd6.M0(2131745303, str), new yv1(this, z12, (byte) 3), false);
                    }
                    jw5Var.b0();
                    if (this.c != null) {
                        TLRPC.User i2 = cv1Var == null ? null : cv1Var.i();
                        if (i2 != null && !i2.bot) {
                            TLRPC.UserStatus userStatus2 = i2.status;
                            if (!(userStatus2 instanceof TLRPC.TL_userStatusEmpty) && !(userStatus2 instanceof TLRPC.TL_userStatusOnline) && !(userStatus2 instanceof TLRPC.TL_userStatusRecently) && !(userStatus2 instanceof TLRPC.TL_userStatusLastMonth) && !(userStatus2 instanceof TLRPC.TL_userStatusLastWeek)) {
                                this.c.setVisibility(0);
                            }
                        }
                        this.c.setVisibility(8);
                    }
                    this.M0.q(jw5Var);
                    this.M0.show();
                    view.performHapticFeedback(3, 2);
                    return false;
                }
                z = false;
                this.M0.r(arrayList3);
                if (z12) {
                    z87 z87Var32 = this.M0;
                    wx1 wx1Var42 = this.F0;
                    c cVar2 = new c(this, (byte) 26);
                    mw1 mw1Var2 = new mw1(this, b);
                    z87Var32.S = wx1Var42;
                    z87Var32.U = cVar2;
                    z87Var32.V = mw1Var2;
                }
                s = this.M0.s(ex1Var, true, new v6(b4, this, z12));
                if (s != null) {
                    dc dcVar2 = this.y6;
                    s.h0 = dcVar2;
                    arrayList2 = dcVar2.Q;
                    if (!arrayList2.contains(s)) {
                    }
                    s.invalidate();
                    this.M0.setOnDismissListener(new cf(this, this.y6, s, b2));
                }
                if (!z12) {
                }
                this.M0.a(cv1Var);
                this.M0.p(this.o7);
                jw5 I2 = jw5.I(this, trbVar, ex1Var);
                if (cv1Var == null) {
                }
                if (E()) {
                }
                if (cv1Var == null) {
                }
                if (cv1Var == null) {
                }
                if (!z3) {
                }
                b4 = 0;
                if (z2) {
                    jw5Var.k();
                }
                if (z4) {
                }
                if (cv1Var == null) {
                }
                str = null;
                if (b4 != 0) {
                }
                jw5Var.b0();
                if (this.c != null) {
                }
                this.M0.q(jw5Var);
                this.M0.show();
                view.performHapticFeedback(3, 2);
                return false;
            }
        }
        return false;
    }

    public final void k2(boolean z) {
        cv1 cv1Var;
        on3 on3Var = this.j1;
        boolean z2 = true;
        boolean z3 = on3Var != null && on3Var.q();
        if (z3 || (!(this.s2 || z) || (cv1Var = this.E3) == null || cv1Var.x() || this.O2 != null)) {
            z2 = false;
        } else {
            ef7.s1(this.R);
            boolean z4 = g11.a;
        }
        if (this.v6 == z2) {
            return;
        }
        this.v6 = z2;
        ImageView imageView = this.j2;
        imageView.setVisibility(0);
        imageView.animate().alpha(z2 ? 1.0f : 0.0f).scaleX(z2 ? 1.0f : z3 ? 0.85f : 0.6f).scaleY(z2 ? 1.0f : z3 ? 0.85f : 0.6f).setInterpolator(v43.h).setDuration((z3 || this.w6) ? 150L : 420L).withEndAction(new yv1(this, z2, (byte) 2)).start();
    }

    public final long l() {
        cv1 cv1Var = this.E3;
        return cv1Var != null ? cv1Var.a() : this.F3;
    }

    public final boolean l0(View view, float[] fArr) {
        if (view == null || view.getWidth() <= 0 || !(view.getParent() instanceof View)) {
            return false;
        }
        ((View) view.getParent()).getLocationInWindow(this.g7);
        fArr[0] = (view.getWidth() / 2.0f) + view.getX() + r4[0];
        fArr[1] = (view.getHeight() / 2.0f) + view.getY() + r4[1];
        return true;
    }

    public final void l1() {
        int height = this.b2.getHeight();
        if (!this.o3) {
            height -= this.p3;
        }
        az1 az1Var = this.O3;
        if (az1Var != null) {
            az1Var.C1(height);
        }
        if (this.v2 != null) {
            int currentActionBarHeight = org.telegram.ui.ActionBar.a.getCurrentActionBarHeight() + hl.M(72.0f);
            boolean z = this.W3;
            fm0 fm0Var = this.L7;
            if (height < currentActionBarHeight) {
                if (z) {
                    this.W3 = false;
                    if (this.V3) {
                        fm0Var.a(false, false);
                        return;
                    }
                    return;
                }
                return;
            }
            if (z) {
                return;
            }
            this.W3 = true;
            if (this.V3) {
                fm0Var.a(true, false);
            }
        }
    }

    public final boolean l2() {
        ImageView imageView;
        if (this.O == null && (imageView = this.l2) != null && imageView.getVisibility() == 0) {
            byte b = 2;
            if (ef7.e1().getInt("channelsuggesthint2", 0) < 2) {
                ni5 ni5Var = new ni5(getContext(), 3);
                this.O = ni5Var;
                ni5Var.r(13.0f);
                setHintGlass(this.O);
                this.O.q(true);
                this.O.u(xd6.a0(null, null, 2131744067, up4.i(this.R, this.F3)));
                this.O.setPadding(hl.M(12.0f), 0, hl.M(12.0f), 0);
                this.O.p(1.0f, -((getWidth() - hl.M(12.0f)) - ((this.l2.getMeasuredWidth() / 2.0f) + (this.l2.getX() + (this.e2.getX() + this.n2.getX())))));
                addView(this.O, rwe.d(-1, 200.0f, 48, 0.0f, -192.0f, 0.0f, 0.0f));
                ni5 ni5Var2 = this.O;
                ni5Var2.r0 = new iw1(this, b);
                ni5Var2.d = 8000L;
                ni5Var2.w();
                ef7.e1().edit().putInt("channelsuggesthint2", ef7.e1().getInt("channelsuggesthint2", 0) + 1).apply();
                return true;
            }
        }
        return false;
    }

    public final void m() {
        dc dcVar = this.y6;
        if (dcVar == null || !dcVar.d) {
            return;
        }
        dcVar.d = false;
        dcVar.d();
    }

    public final void m0() {
        b6 b6Var = this.e1;
        if (b6Var == null || !(b6Var.getLayoutParams() instanceof FrameLayout.LayoutParams)) {
            return;
        }
        FrameLayout.LayoutParams layoutParams = (FrameLayout.LayoutParams) this.e1.getLayoutParams();
        int i = k0() ? 80 : 0;
        if (layoutParams.gravity != i) {
            layoutParams.gravity = i;
            this.e1.setLayoutParams(layoutParams);
        }
    }

    public final void m1() {
        ef7.e1().edit().putInt("aihintshown", 3).apply();
        ef7.s1(this.R).Q1().b();
        cv1 cv1Var = this.E3;
        long a = cv1Var != null ? cv1Var.a() : this.F3;
        if (!this.s2) {
            wx1 wx1Var = this.F0;
            if (wx1Var == null) {
                return;
            }
            n1(wx1Var.getText(), new mw1(this, (byte) 2));
            return;
        }
        if (this.t2 != null) {
            b1 b1Var = new b1(getContext(), this.K4);
            b1Var.p1(this.t2);
            b1Var.f2 = new mw1(this, (byte) 1);
            nw1 nw1Var = new nw1(this, a, (byte) 0);
            b1Var.g2 = a;
            b1Var.j2 = nw1Var;
            b1Var.show();
        }
    }

    public final void m2() {
        n2(true, false);
    }

    public final ValueAnimator n(float f) {
        ValueAnimator ofFloat = ValueAnimator.ofFloat(this.y2.a, f);
        ofFloat.addUpdateListener(new tv1(this, (byte) 6));
        return ofFloat;
    }

    public final void n0() {
        RecordCircle recordCircle;
        if (this.u3 || ((recordCircle = this.C2) != null && ChatActivityEnterView.this.j5)) {
            this.u3 = false;
            this.X1 = 0L;
            this.D1 = true;
            try {
                D2(2, true);
                this.D1 = false;
                hl.e3(new iw1(this, (byte) 17), 120L);
            } catch (Throwable th) {
                this.D1 = false;
                throw th;
            }
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final void n1(CharSequence charSequence, ngc ngcVar) {
        if (this.F0 == null) {
            return;
        }
        cv1 cv1Var = this.E3;
        long a = cv1Var != null ? cv1Var.a() : this.F3;
        Object[] objArr = 0;
        byte b = 1;
        boolean z = fc.b(this.R, l()) != null;
        b1 b1Var = new b1(getContext(), this.K4);
        b1Var.I0 = new ow1(this, z, objArr == true ? 1 : 0);
        b1Var.q1(charSequence);
        b1Var.T2 = new iw1(this, (byte) 23);
        b1Var.e2 = new y0(this, ngcVar, (byte) 29);
        b1Var.o1(a, this.O2 != null, new nw1(this, a, b));
        b1Var.show();
    }

    public final void n2(boolean z, boolean z2) {
        if (this.v2 == null || this.U3 || getVisibility() != 0) {
            uw1 uw1Var = this.f1;
            if ((uw1Var == null || uw1Var.getVisibility() != 0) && !this.w3 && this.K3 == null && this.I3 == null) {
                o1();
                return;
            }
            return;
        }
        uw1 uw1Var2 = this.f1;
        boolean z3 = (uw1Var2 == null || uw1Var2.getVisibility() != 0) && !this.w3 && this.K3 == null && (this.c3 == null || this.O2 != null);
        if (!z2 && z && z3 && !this.o3 && !U0()) {
            o1();
            iw1 iw1Var = this.W;
            if (iw1Var != null) {
                hl.r(iw1Var);
            }
            iw1 iw1Var2 = new iw1(this, (byte) 18);
            this.W = iw1Var2;
            hl.e3(iw1Var2, 200L);
            return;
        }
        this.V3 = true;
        this.U3 = true;
        if (this.W3) {
            this.L7.a(true, z);
            if (z3) {
                wx1 wx1Var = this.F0;
                if (wx1Var != null) {
                    wx1Var.requestFocus();
                }
                o1();
            }
        }
    }

    public final ValueAnimator o(boolean z) {
        final float alpha = getSendButtonInternal().getAlpha();
        final float f = z ? 1.0f : 0.0f;
        final float scaleX = getSendButtonInternal().getScaleX();
        final float f2 = z ? 1.0f : 0.1f;
        final float scaleY = getSendButtonInternal().getScaleY();
        final float f3 = z ? 1.0f : 0.1f;
        if (z && alpha < 0.25f && (getSendButtonInternal() instanceof ez1) && SystemClock.uptimeMillis() > this.H1) {
            ez1 ez1Var = (ez1) getSendButtonInternal();
            ez1Var.q0.e(true, 0.0f);
            ez1Var.invalidate();
        }
        ValueAnimator ofFloat = ValueAnimator.ofFloat(0.0f, 1.0f);
        ofFloat.addUpdateListener(new ValueAnimator.AnimatorUpdateListener() { // from class: kw1
            @Override // android.animation.ValueAnimator.AnimatorUpdateListener
            public final void onAnimationUpdate(ValueAnimator valueAnimator) {
                int i = ChatActivityEnterView.X7;
                float floatValue = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                ChatActivityEnterView chatActivityEnterView = ChatActivityEnterView.this;
                chatActivityEnterView.getSendButtonInternal().setAlpha(hl.S1(alpha, f, floatValue));
                chatActivityEnterView.getSendButtonInternal().setScaleX(hl.S1(scaleX, f2, floatValue));
                chatActivityEnterView.getSendButtonInternal().setScaleY(hl.S1(scaleY, f3, floatValue));
            }
        });
        return ofFloat;
    }

    public final void o0() {
        wx1 wx1Var;
        j0();
        on3 on3Var = this.j1;
        if (on3Var != null && on3Var.p0 && on3Var.r == 1) {
            on3Var.w();
        }
        wx1 wx1Var2 = this.F0;
        if (wx1Var2 != null && wx1Var2.length() > 0) {
            tw1 tw1Var = this.N4;
            tw1Var.getClass();
            ChatActivityEnterView chatActivityEnterView = tw1Var.b;
            chatActivityEnterView.h = 1.0f;
            chatActivityEnterView.x2();
            float f = this.B0 ? 0.5f : 1.0f;
            tw1 tw1Var2 = this.P4;
            tw1Var2.getClass();
            ChatActivityEnterView chatActivityEnterView2 = tw1Var2.b;
            chatActivityEnterView2.n = f;
            chatActivityEnterView2.x2();
        }
        this.X6 = this.u3 && (wx1Var = this.F0) != null && wx1Var.length() > 0;
        try {
            n0();
            this.X6 = false;
            ww1 ww1Var = this.R0;
            if (ww1Var != null) {
                ww1Var.invalidate();
            }
        } catch (Throwable th) {
            this.X6 = false;
            throw th;
        }
    }

    public void o1() {
        if ((K0() && z()) || org.telegram.ui.ActionBar.e.hasSheets(this.E3)) {
            return;
        }
        az1 az1Var = this.O3;
        if (az1Var != null) {
            az1Var.X0();
        }
        wx1 wx1Var = this.F0;
        if (wx1Var == null || hl.F3(wx1Var)) {
            return;
        }
        this.F0.clearFocus();
        this.F0.requestFocus();
    }

    public final void o2() {
        AnimatorSet animatorSet = new AnimatorSet();
        try {
            performHapticFeedback(3, 2);
        } catch (Exception unused) {
        }
        ObjectAnimator ofFloat = ObjectAnimator.ofFloat(this, "lockAnimatedTranslation", this.Y4);
        ofFloat.setStartDelay(100L);
        ofFloat.setDuration(350L);
        ObjectAnimator ofFloat2 = ObjectAnimator.ofFloat(this, "snapAnimationProgress", 1.0f);
        ofFloat2.setInterpolator(v43.h);
        ofFloat2.setDuration(250L);
        boolean z = qia.a;
        SharedPreferences.Editor edit = ef7.e1().edit();
        edit.putInt("lockRecordAudioVideoHint", 3);
        edit.apply();
        animatorSet.playTogether(ofFloat2, ofFloat, ObjectAnimator.ofFloat(this, "slideToCancelProgress", 1.0f).setDuration(200L), ObjectAnimator.ofFloat(this.Z1, "cancelToProgress", 1.0f));
        animatorSet.start();
        Q2();
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void onAttachedToWindow() {
        super.onAttachedToWindow();
        L();
    }

    @Override // android.view.View
    public final void onConfigurationChanged(Configuration configuration) {
        super.onConfigurationChanged(configuration);
        lx1 lx1Var = this.r0;
        if (lx1Var != null) {
            lx1Var.e = false;
            lx1Var.dismiss();
        }
    }

    @Override // android.view.View
    public final void onDraw(Canvas canvas) {
        x0(canvas, true);
    }

    @Override // android.view.ViewGroup
    public boolean onInterceptTouchEvent(MotionEvent motionEvent) {
        View Y;
        if (this.u3) {
            getParent().requestDisallowInterceptTouchEvent(true);
        }
        if (motionEvent.getAction() == 0 && (Y = hl.Y(this, motionEvent.getX(), motionEvent.getY())) != this.M && Y != this.N) {
            M0();
        }
        return super.onInterceptTouchEvent(motionEvent);
    }

    @Override // android.widget.FrameLayout, android.view.ViewGroup, android.view.View
    public final void onLayout(boolean z, int i, int i2, int i3, int i4) {
        tx1 tx1Var;
        super.onLayout(z, i, i2, i3, i4);
        if (this.y7 == -1 || (tx1Var = this.n0) == null) {
            return;
        }
        e76 e76Var = (e76) tx1Var.c.getLayoutManager();
        if (e76Var != null) {
            e76Var.g1(this.y7, this.z7);
        }
        this.y7 = -1;
    }

    @Override // android.widget.FrameLayout, android.view.View
    public final void onMeasure(int i, int i2) {
        uw1 uw1Var = this.o2;
        int measuredHeight = uw1Var.getMeasuredHeight();
        ep0 ep0Var = this.m0;
        ImageView imageView = this.S0;
        ww1 ww1Var = this.R0;
        int i3 = 0;
        if (ep0Var == null || ep0Var.getTag() == null) {
            vba vbaVar = this.q0;
            if (vbaVar == null || vbaVar.getVisibility() != 0) {
                ((ViewGroup.MarginLayoutParams) ww1Var.getLayoutParams()).leftMargin = hl.M(3.0f);
                if (imageView != null) {
                    ((ViewGroup.MarginLayoutParams) imageView.getLayoutParams()).leftMargin = hl.M(3.0f);
                }
                wx1 wx1Var = this.F0;
                if (wx1Var != null) {
                    ((ViewGroup.MarginLayoutParams) wx1Var.getLayoutParams()).leftMargin = hl.M(50.0f);
                }
                on9 on9Var = this.r2;
                if (on9Var != null) {
                    ((ViewGroup.MarginLayoutParams) on9Var.getLayoutParams()).leftMargin = hl.M(50.0f);
                }
            } else {
                int i4 = this.q0.getLayoutParams().width;
                this.q0.measure(View.MeasureSpec.makeMeasureSpec(i4, TLObject.FLAG_30), View.MeasureSpec.makeMeasureSpec(this.q0.getLayoutParams().height, TLObject.FLAG_30));
                ((ViewGroup.MarginLayoutParams) ww1Var.getLayoutParams()).leftMargin = hl.M(7.0f) + i4;
                if (imageView != null) {
                    ((ViewGroup.MarginLayoutParams) imageView.getLayoutParams()).leftMargin = hl.M(7.0f) + i4;
                }
                wx1 wx1Var2 = this.F0;
                if (wx1Var2 != null) {
                    ((ViewGroup.MarginLayoutParams) wx1Var2.getLayoutParams()).leftMargin = hl.M(54.0f) + i4;
                }
                on9 on9Var2 = this.r2;
                if (on9Var2 != null) {
                    ((ViewGroup.MarginLayoutParams) on9Var2.getLayoutParams()).leftMargin = hl.M(54.0f) + i4;
                }
            }
        } else {
            this.m0.measure(i, i2);
            ViewGroup.MarginLayoutParams marginLayoutParams = (ViewGroup.MarginLayoutParams) ww1Var.getLayoutParams();
            int M = hl.M(10.0f);
            ep0 ep0Var2 = this.m0;
            marginLayoutParams.leftMargin = M + (ep0Var2 == null ? 0 : ep0Var2.getMeasuredWidth());
            if (imageView != null) {
                ViewGroup.MarginLayoutParams marginLayoutParams2 = (ViewGroup.MarginLayoutParams) imageView.getLayoutParams();
                int M2 = hl.M(10.0f);
                ep0 ep0Var3 = this.m0;
                marginLayoutParams2.leftMargin = M2 + (ep0Var3 == null ? 0 : ep0Var3.getMeasuredWidth());
            }
            wx1 wx1Var3 = this.F0;
            if (wx1Var3 != null) {
                ViewGroup.MarginLayoutParams marginLayoutParams3 = (ViewGroup.MarginLayoutParams) wx1Var3.getLayoutParams();
                int M3 = hl.M(57.0f);
                ep0 ep0Var4 = this.m0;
                marginLayoutParams3.leftMargin = M3 + (ep0Var4 == null ? 0 : ep0Var4.getMeasuredWidth());
            }
            on9 on9Var3 = this.r2;
            if (on9Var3 != null) {
                ViewGroup.MarginLayoutParams marginLayoutParams4 = (ViewGroup.MarginLayoutParams) on9Var3.getLayoutParams();
                int M4 = hl.M(57.0f);
                ep0 ep0Var5 = this.m0;
                marginLayoutParams4.leftMargin = M4 + (ep0Var5 == null ? 0 : ep0Var5.getMeasuredWidth());
            }
        }
        u2();
        super.onMeasure(i, i2);
        gv1 gv1Var = this.l0;
        if (gv1Var != null) {
            ep0 ep0Var6 = this.m0;
            if (ep0Var6 != null) {
                gv1Var.setMeasuredButtonWidth(ep0Var6.getMeasuredWidth());
            }
            this.l0.getLayoutParams().height = getMeasuredHeight() - hl.M(2.0f);
            measureChild(this.l0, i, i2);
        }
        R();
        S();
        if (measuredHeight <= 0 || uw1Var.getMeasuredHeight() == measuredHeight) {
            return;
        }
        while (i3 < 2) {
            ImageView imageView2 = i3 == 0 ? this.i2 : this.j2;
            imageView2.setTranslationY((imageView2.getTranslationY() + uw1Var.getMeasuredHeight()) - measuredHeight);
            imageView2.animate().translationY(0.0f).setInterpolator(v43.h).setDuration(420L).start();
            i3++;
        }
        ni5 ni5Var = this.N;
        if (ni5Var != null) {
            ni5Var.setTranslationY((ni5Var.getTranslationY() + uw1Var.getMeasuredHeight()) - measuredHeight);
            tn8.t(this.N.animate().translationY(0.0f), v43.h, 420L);
        }
    }

    @Override // android.view.View
    public final void onSizeChanged(int i, int i2, int i3, int i4) {
        super.onSizeChanged(i, i2, i3, i4);
        if (i != i3 && this.o4) {
            Z1(0, false);
            this.V0.r(false);
            a2(false, false, false, true);
        }
        pkc pkcVar = this.g1;
        if (pkcVar != null) {
            ArrayList arrayList = pkcVar.w;
            if (pkcVar.O.isEmpty()) {
                for (int i5 = 0; i5 < arrayList.size(); i5++) {
                    Bitmap bitmap = (Bitmap) arrayList.get(i5);
                    if (bitmap != null) {
                        bitmap.recycle();
                    }
                }
            }
            arrayList.clear();
            mkc mkcVar = pkcVar.x;
            if (mkcVar != null) {
                mkcVar.cancel(true);
                pkcVar.x = null;
            }
            pkcVar.invalidate();
        }
    }

    public final void p() {
        float min;
        s59 s59Var = this.h1;
        if (s59Var == null || s59Var.getAnimatedDrawable() != this.D5) {
            return;
        }
        float f = this.H5;
        if (f < 0.72f) {
            float f2 = this.G5;
            min = ((f / 0.72f) * 22.0f * f2) + (8.0f * f2);
        } else {
            min = (Math.min(1.0f, (f - 0.72f) / 0.22999996f) * 14.0f) + 30.0f;
        }
        this.h1.setProgress(min / 52.0f);
        if (this.h1 != null) {
            float f3 = this.H5;
            float i = f3 < 0.72f ? this.G5 : 1.0f - Utilities.i((f3 - 0.72f) / 0.22999996f, 1.0f, 0.0f);
            float f4 = (3.0f - (i * 2.0f)) * i * i * 12.0f;
            float M = hl.M(12.0f);
            this.h1.setPivotX(r5.getWidth() / 2.0f);
            this.h1.setPivotY((r5.getHeight() / 2.0f) + M);
            this.h1.setRotation(f4);
            if (this.i1 != null) {
                double radians = Math.toRadians(f4);
                float M2 = M + hl.M(3.0f);
                l99 l99Var = this.i1;
                float sin = ((float) Math.sin(radians)) * M2;
                float cos = (1.0f - ((float) Math.cos(radians))) * M2;
                hza hzaVar = l99Var.I0;
                hzaVar.S = sin;
                hzaVar.T = cos;
                l99Var.invalidate();
            }
        }
    }

    public final void p0() {
        if (!this.k1 || this.N2 || this.u3) {
            return;
        }
        on3 on3Var = this.j1;
        if (on3Var == null || !on3Var.q()) {
            if ((this.A0 && !this.T7 && kne.a(getContext())) != this.l1) {
                this.q1.run();
            }
        }
    }

    public final void p1() {
        if (K0() && z()) {
            return;
        }
        cv1 cv1Var = this.E3;
        if (org.telegram.ui.ActionBar.e.hasSheets(cv1Var)) {
            return;
        }
        i2((hl.D || hl.E || (cv1Var != null && cv1Var.isInBubbleMode()) || this.Y2) ? 0 : 2, 0, true, true);
        az1 az1Var = this.O3;
        if (az1Var != null) {
            az1Var.X0();
        }
        wx1 wx1Var = this.F0;
        if (wx1Var != null) {
            wx1Var.requestFocus();
        }
        hl.F3(this.F0);
        if (this.Y2) {
            this.a3 = true;
            return;
        }
        if (hl.D || this.o3 || hl.E) {
            return;
        }
        if (cv1Var == null || !cv1Var.isInBubbleMode()) {
            this.Z3 = true;
            py1 py1Var = this.V0;
            if (py1Var != null) {
                py1Var.onTouchEvent(MotionEvent.obtain(SystemClock.uptimeMillis(), SystemClock.uptimeMillis(), 3, 0.0f, 0.0f, 0));
            }
            gx1 gx1Var = this.g4;
            hl.r(gx1Var);
            hl.e3(gx1Var, 100L);
        }
    }

    public final boolean p2() {
        cv1 cv1Var = this.E3;
        TLRPC.EncryptedChat encryptedChat = cv1Var != null ? cv1Var.h : null;
        return encryptedChat == null || hl.X0(encryptedChat.layer) >= 101;
    }

    public final void q0(boolean z, boolean z2) {
        ValueAnimator valueAnimator = this.V6;
        if (valueAnimator != null) {
            valueAnimator.cancel();
            this.V6 = null;
        }
        this.T6 = z;
        RecordCircle recordCircle = this.C2;
        if (recordCircle != null && this.u3 && z) {
            recordCircle.setAmplitude(0.0d);
        }
        if (z2) {
            ValueAnimator ofFloat = ValueAnimator.ofFloat(this.U6, z ? 1.0f : 0.0f);
            this.V6 = ofFloat;
            ofFloat.addUpdateListener(new tv1(this, (byte) 8));
            this.V6.setDuration(220L);
            this.V6.setInterpolator(v43.g);
            this.V6.start();
            return;
        }
        this.U6 = z ? 1.0f : 0.0f;
        l lVar = this.D2;
        if (lVar != null) {
            lVar.invalidate();
        }
        RecordCircle recordCircle2 = this.C2;
        if (recordCircle2 != null) {
            recordCircle2.invalidate();
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:24:0x0067  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void q1() {
        cv1 cv1Var;
        Editable editable;
        nk9 nk9Var;
        CharSequence[] charSequenceArr;
        ArrayList Y;
        if (this.F0 == null || (cv1Var = this.E3) == null) {
            return;
        }
        ef7.s1(this.R);
        boolean z = g11.a;
        TL_iv.RichMessage richMessage = this.t2;
        if (richMessage != null) {
            nk9Var = new nk9(richMessage);
        } else {
            Editable text = this.F0.getText();
            if (!TextUtils.isEmpty(text) && TextUtils.indexOf((CharSequence) text, '`') >= 0) {
                try {
                    charSequenceArr = new CharSequence[]{new SpannableStringBuilder(text)};
                    Y = qu6.d0(this.R).Y(charSequenceArr, true, true);
                } catch (Exception e) {
                    ed4.g(e, true);
                }
                if (Y != null && !Y.isEmpty()) {
                    editable = new SpannableStringBuilder(charSequenceArr[0]);
                    a77.b(editable, Y, false, false, false, false, 0);
                    nk9 nk9Var2 = new nk9(editable);
                    if (editable == text) {
                        int selectionStart = this.F0.getSelectionStart();
                        int selectionEnd = this.F0.getSelectionEnd();
                        if (selectionStart < 0) {
                            selectionStart = this.F0.length();
                        }
                        if (selectionEnd < 0) {
                            selectionEnd = selectionStart;
                        }
                        nk9Var2.c = selectionStart;
                        nk9Var2.d = selectionEnd;
                    }
                    nk9Var2.M = new iw1(this, (byte) 7);
                    nk9Var = nk9Var2;
                }
            }
            editable = text;
            nk9 nk9Var22 = new nk9(editable);
            if (editable == text) {
            }
            nk9Var22.M = new iw1(this, (byte) 7);
            nk9Var = nk9Var22;
        }
        nk9Var.setResourceProvider(this.K4);
        nk9Var.K = cv1Var;
        nk9Var.s = cv1Var.U;
        nk9Var.w = cv1Var.a0;
        nk9Var.L = new iw1(this, (byte) 8);
        cv1Var.presentFragment(nk9Var);
    }

    public final void q2() {
        ex1 ex1Var = this.K0;
        if (ex1Var != null) {
            boolean z = fc.b(this.R, l()) != null;
            dc dcVar = this.y6;
            if (dcVar == null) {
                if (!z) {
                    return;
                }
                dcVar = new dc(ex1Var);
                this.y6 = dcVar;
                ex1Var.h0 = dcVar;
                ex1Var.j0 = this;
            }
            if (dcVar.b != z) {
                dcVar.b = z;
                dcVar.d();
            }
            if (z) {
                C0();
            }
        }
    }

    public final void r(boolean z) {
        p59 p59Var;
        boolean z2 = (this.d1 || this.i1 == null) ? false : true;
        this.Z5 = z2;
        boolean z3 = this.J1;
        kc kcVar = this.W1;
        if (z3 == z2) {
            if (!z2) {
                return;
            }
            if (this.S1 != null) {
                c2(false, false);
                V1(z);
                hl.r(kcVar);
                hl.e3(kcVar, 700L);
                return;
            }
        }
        this.J1 = z2;
        this.i1.setNewStyle(z2);
        FrameLayout.LayoutParams layoutParams = (FrameLayout.LayoutParams) this.i1.getLayoutParams();
        layoutParams.height = hl.M(32.0f);
        layoutParams.gravity = z2 ? 83 : 19;
        layoutParams.bottomMargin = z2 ? hl.M(6.0f) : 0;
        layoutParams.leftMargin = hl.M(z2 ? 45.0f : 44.0f);
        layoutParams.rightMargin = hl.M(z2 ? 5.0f : 4.0f);
        this.i1.setLayoutParams(layoutParams);
        pkc pkcVar = this.g1;
        if (pkcVar != null) {
            FrameLayout.LayoutParams layoutParams2 = (FrameLayout.LayoutParams) pkcVar.getLayoutParams();
            layoutParams2.leftMargin = hl.M(z2 ? 45.0f : 56.0f);
            layoutParams2.rightMargin = hl.M(z2 ? 5.0f : 8.0f);
            this.g1.setLayoutParams(layoutParams2);
        }
        s59 s59Var = this.h1;
        if (s59Var != null) {
            FrameLayout.LayoutParams layoutParams3 = (FrameLayout.LayoutParams) s59Var.getLayoutParams();
            layoutParams3.gravity = z2 ? 83 : 51;
            this.h1.setLayoutParams(layoutParams3);
            if (z2) {
                if (this.D5 == null) {
                    p59 p59Var2 = new p59(R.raw.chat_audio_record_delete_outline, hl.M(28.0f), hl.M(28.0f), false, null);
                    this.D5 = p59Var2;
                    p59Var2.E(true);
                }
                p59Var = this.D5;
            } else {
                p59Var = this.E5;
            }
            if (p59Var != null && this.h1.getAnimatedDrawable() != p59Var) {
                this.h1.setAnimation(p59Var);
                p59Var.p0 = p59Var != this.D5;
                E2();
                this.h1.setProgress(0.0f);
            }
        }
        this.f1.setClipChildren(!z2);
        FrameLayout.LayoutParams layoutParams4 = (FrameLayout.LayoutParams) this.f1.getLayoutParams();
        layoutParams4.height = z2 ? -2 : hl.M(44.0f);
        this.f1.setLayoutParams(layoutParams4);
        this.f1.setMinimumHeight(z2 ? hl.M(44.0f) : 0);
        if (!z2) {
            V1(false);
            this.i1.setNewStyleDelegate(null);
            fsc fscVar = this.S1;
            if (fscVar != null) {
                this.f1.removeView(fscVar);
                this.S1 = null;
                return;
            }
            return;
        }
        this.i1.setNewStyleDelegate(new ix1(this));
        if (this.S1 == null) {
            fsc fscVar2 = new fsc(getContext(), this.K4, new jx1(this));
            this.S1 = fscVar2;
            this.f1.addView(fscVar2, rwe.d(-1, -2.0f, 80, 48.0f, 0.0f, 0.0f, 0.0f));
        }
        c2(false, false);
        V1(z);
        hl.r(kcVar);
        hl.e3(kcVar, 700L);
    }

    public final boolean r0() {
        on3 on3Var;
        wx1 wx1Var;
        if (this.c7) {
            return true;
        }
        if (!this.l1 || (on3Var = this.j1) == null || !on3Var.r() || this.u3) {
            return false;
        }
        return (!this.j1.s() || this.j1.r == 2) && (wx1Var = this.F0) != null && wx1Var.length() > 0;
    }

    public final void r1(CharSequence charSequence, CharSequence charSequence2, String str) {
        cv1 cv1Var;
        if (this.F0 == null || (cv1Var = this.E3) == null) {
            return;
        }
        ef7.s1(this.R);
        boolean z = g11.a;
        nk9 nk9Var = new nk9(str);
        nk9Var.h = charSequence;
        nk9Var.n = charSequence2;
        nk9Var.setResourceProvider(this.K4);
        nk9Var.K = cv1Var;
        nk9Var.s = cv1Var.U;
        nk9Var.w = cv1Var.a0;
        nk9Var.M = new pv1(this, (byte) 18);
        nk9Var.L = new pv1(this, (byte) 19);
        cv1Var.presentFragment(nk9Var);
    }

    public final void r2() {
        float f;
        yw1 yw1Var = this.g2;
        if (yw1Var == null) {
            return;
        }
        float f2 = this.E + this.y + this.C7;
        ex1 ex1Var = this.K0;
        if (ex1Var != null) {
            f = ex1Var.getAlpha() * (-b00.d(56.0f, ex1Var.l(), 0));
        } else {
            f = 0.0f;
        }
        yw1Var.setTranslationX(f2 + f);
    }

    public final void s(float f) {
        float i = Utilities.i((f - 0.1f) / 0.9f, 1.0f, 0.0f);
        this.n = V2(0.12f, 0.6f, f) * (this.B0 ? 0.5f : 1.0f);
        float i2 = Utilities.i(i, 1.0f, 0.0f) - 1.0f;
        this.h = hl.S1(0.55f, 1.0f, b00.x(i2, 1.1f, i2, (2.1f * i2 * i2 * i2) + 1.0f));
        x2();
        this.R0.setRotation((1.0f - v43.h.getInterpolation(i)) * (-20.0f));
    }

    public final boolean s0() {
        on3 on3Var;
        return this.l1 && (on3Var = this.j1) != null && on3Var.r();
    }

    public final void s1() {
        pv1 pv1Var = new pv1(this, (byte) 3);
        if (o3f.b(this.R, this.F3) || ef7.s1(this.R).T3.contains(Long.valueOf(this.F3))) {
            pv1Var.run();
            return;
        }
        jj.n(this.E3, ef7.s1(this.R).X1(Long.valueOf(this.F3)), new lj1(this, pv1Var, (byte) 24), new pv1(this, (byte) 4));
    }

    public final void s2() {
        r2();
        lsb lsbVar = this.e2;
        if (lsbVar != null) {
            lsbVar.setTranslationX(this.E + this.y + this.C7);
            lsbVar.setAlpha(SystemClock.uptimeMillis() < this.B7 ? 0.0f : this.F * this.G);
            lsbVar.setVisibility(lsbVar.getAlpha() > 0.0f ? 0 : 8);
            yw1 yw1Var = this.g2;
            if (yw1Var != null && this.k6) {
                yw1Var.setAlpha(this.k2 * this.G);
            }
        }
        fx1 fx1Var = this.y2;
        if (fx1Var != null) {
            fx1Var.setTranslationX(fx1Var.a);
        }
    }

    public void setAdjustPanLayoutHelper(hb hbVar) {
        this.V = hbVar;
    }

    public void setAnimatedTop(int i) {
        this.I2 = i;
    }

    public void setBotInfo(ik6 ik6Var) {
        I1(ik6Var, true);
    }

    public void setBotWebViewButtonOffsetX(float f) {
        this.R0.setTranslationX(f);
        if (this.F0 != null) {
            this.H = f;
            B2();
        }
        this.g2.setTranslationX(this.E + this.y + f);
        this.c1.setTranslationX(f);
        yw1 yw1Var = this.m2;
        if (yw1Var != null) {
            yw1Var.setTranslationX(f);
        }
    }

    public void setButtons(a77 a77Var) {
        K1(a77Var, true, true);
    }

    public void setCaption(String str) {
        wx1 wx1Var = this.F0;
        if (wx1Var != null) {
            wx1Var.setCaption(str);
            P(true);
        }
    }

    public void setChatInfo(TLRPC.ChatFull chatFull) {
        this.S2 = chatFull;
        py1 py1Var = this.V0;
        if (py1Var != null) {
            py1Var.setChatInfo(chatFull);
        }
        fz1 fz1Var = this.G0;
        if (fz1Var != null) {
            fz1Var.b = chatFull != null && chatFull.boosts_unrestrict > 0;
            fz1Var.invalidate();
        }
        if (gd2.i0(chatFull)) {
            return;
        }
        setSlowModeTimer(chatFull.slowmode_next_send_date);
    }

    public void setComposeShadowAlpha(float f) {
        this.m6 = f;
        invalidate();
    }

    public void setCustomWindowView(View view) {
        this.t6 = view;
        this.F0.setWindowView(view);
    }

    public void setDelegate(az1 az1Var) {
        this.O3 = az1Var;
    }

    public void setEditingBusinessLink(TL_account.TL_businessChatLink tL_businessChatLink) {
        String str;
        this.Q2 = tL_businessChatLink;
        y2(false);
        if (this.Q2 != null) {
            Z(true);
            this.u2.setOnClickListener(new sv1(this, (byte) 8));
            this.u2.setContentDescription(xd6.M0(2131751311, null));
            this.u2.setVisibility(0);
            this.u2.setScaleX(0.1f);
            this.u2.setScaleY(0.1f);
            this.u2.setAlpha(0.0f);
            this.u2.animate().alpha(1.0f).scaleX(1.0f).scaleY(1.0f).setDuration(150L).setInterpolator(v43.f).start();
            this.d0 = ef7.s1(this.S.a).t1();
            wx1 wx1Var = this.F0;
            TextPaint paint = wx1Var != null ? wx1Var.getPaint() : null;
            if (paint == null) {
                paint = new TextPaint();
                paint.setTextSize(hl.M(18.0f));
            }
            Paint.FontMetricsInt fontMetricsInt = paint.getFontMetricsInt();
            ArrayList<TLRPC.MessageEntity> arrayList = this.Q2.entities;
            if (arrayList == null || (str = tL_businessChatLink.message) == null) {
                String str2 = tL_businessChatLink.message;
                if (str2 != null) {
                    setFieldText(str2);
                }
            } else {
                setFieldText(q(fontMetricsInt, str, arrayList));
            }
            this.R2 = C();
            G1(false, false, false);
            getSendButtonInternal().setVisibility(8);
            setSlowModeButtonVisible(false);
            this.Q0.setVisibility(8);
            this.a1.setVisibility(8);
            lsb lsbVar = this.e2;
            if (lsbVar != null) {
                lsbVar.setVisibility(8);
            }
            yw1 yw1Var = this.g2;
            if (yw1Var != null) {
                this.k2 = 0.0f;
                yw1Var.setAlpha(0.0f);
                yw1Var.setScaleX(0.5f);
                yw1Var.setScaleY(0.5f);
            }
            this.p2.setVisibility(8);
            fx1 fx1Var = this.y2;
            if (fx1Var != null) {
                fx1Var.setVisibility(8);
            }
        }
    }

    public void setEffectId(long j) {
        this.o7 = j;
        ex1 ex1Var = this.K0;
        if (ex1Var != null) {
            ex1Var.setEffect(j);
        }
    }

    public void setExitTransition(float f) {
        this.a5 = f;
        RecordCircle recordCircle = this.C2;
        if (recordCircle != null) {
            recordCircle.invalidate();
        }
    }

    public void setFieldFocused(boolean z) {
        AccessibilityManager accessibilityManager = (AccessibilityManager) this.D3.getSystemService("accessibility");
        if (this.F0 == null || accessibilityManager.isTouchExplorationEnabled()) {
            return;
        }
        if (z && org.telegram.ui.ActionBar.e.hasSheets(this.E3)) {
            z = false;
        }
        if (z) {
            if (this.G2 != 0 || this.F0.isFocused()) {
                return;
            }
            pv1 pv1Var = new pv1(this, (byte) 26);
            this.H2 = pv1Var;
            hl.e3(pv1Var, 600L);
            return;
        }
        wx1 wx1Var = this.F0;
        if (wx1Var == null || !wx1Var.isFocused()) {
            return;
        }
        if (!this.o3 || this.Y2) {
            this.F0.clearFocus();
        }
    }

    @Override // vib
    public void setFieldText(CharSequence charSequence) {
        Q1(charSequence, false);
    }

    public void setInAppInsetsController(g7d g7dVar) {
        this.I7 = g7dVar;
    }

    public void setLockAnimatedTranslation(float f) {
        this.Z4 = f;
        RecordCircle recordCircle = this.C2;
        if (recordCircle != null) {
            recordCircle.invalidate();
        }
    }

    public void setOnSendButtonLongClick(View.OnLongClickListener onLongClickListener) {
        if (onLongClickListener == null) {
            onLongClickListener = new lw1(this, (byte) 0);
        }
        this.K0.setOnLongClickListener(onLongClickListener);
    }

    public void setOverrideHint(CharSequence charSequence) {
        W1(charSequence, false);
    }

    public void setOverrideKeyboardAnimation(boolean z) {
        this.w = z;
    }

    public void setRichDraftPreview(TL_iv.RichMessage richMessage) {
        if (this.r2 == null) {
            return;
        }
        ef7.s1(this.R);
        boolean z = g11.a;
        this.t2 = richMessage;
        F2();
    }

    public void setRoundVideoUiFrameClockActive(boolean z) {
        if (this.Y1 != z) {
            this.Y1 = z;
            hz1 hz1Var = this.Z0;
            if (hz1Var != null) {
                hz1Var.setExternalFrameClock(z);
            }
            cz1 cz1Var = this.a2;
            if (cz1Var != null) {
                cz1Var.f = z;
                System.currentTimeMillis();
                cz1Var.h = -1L;
                cz1Var.invalidate();
            }
            SlideTextView slideTextView = this.Z1;
            if (slideTextView != null) {
                slideTextView.H = z;
                System.currentTimeMillis();
                slideTextView.invalidate();
            }
        }
    }

    public void setSelection(int i) {
        wx1 wx1Var = this.F0;
        if (wx1Var == null) {
            return;
        }
        wx1Var.setSelection(i, wx1Var.length());
    }

    public void setSideButtonsForAttach(yz1 yz1Var) {
        lsb lsbVar;
        yz1 yz1Var2 = this.J7;
        if (yz1Var2 != yz1Var) {
            if (yz1Var2 != null) {
                yz1Var2.e(0, false, true);
            }
            this.J7 = yz1Var;
            yw1 yw1Var = this.g2;
            if (yw1Var == null || (lsbVar = this.e2) == null || lsbVar.getVisibility() == 0) {
                return;
            }
            boolean z = yz1Var != null && S0();
            boolean z2 = (yz1Var == null || z) ? false : true;
            if (yz1Var != null) {
                yz1Var.e(0, z && !O2(), true);
            }
            ViewPropertyAnimator viewPropertyAnimator = this.f2;
            if (viewPropertyAnimator != null) {
                viewPropertyAnimator.cancel();
            }
            ViewPropertyAnimator animate = yw1Var.animate();
            float f = z2 ? 1.0f : 0.0f;
            this.k2 = f;
            ViewPropertyAnimator duration = animate.alpha(f).scaleX(z2 ? 1.0f : 0.5f).scaleY(z2 ? 1.0f : 0.5f).setInterpolator(v43.h).setDuration(320L);
            this.f2 = duration;
            duration.start();
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:14:0x006b  */
    /* JADX WARN: Removed duplicated region for block: B:17:? A[RETURN, SYNTHETIC] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public void setSlideToCancelProgress(float f) {
        RecordCircle recordCircle;
        this.X4 = f;
        float measuredWidth = getMeasuredWidth() * 0.35f;
        if (measuredWidth > hl.M(140.0f)) {
            measuredWidth = hl.M(140.0f);
        }
        this.k5 = (int) ((1.0f - this.X4) * (-measuredWidth));
        long uptimeMillis = SystemClock.uptimeMillis();
        long j = this.I5;
        long j2 = uptimeMillis - j;
        if (j != 0 && j2 <= 120) {
            if (j2 > 0) {
                float f2 = this.K5;
                this.K5 = se4.A(1.0f, (float) Math.exp((-j2) / 20.0f), (((this.k5 - this.J5) * 1000.0f) / j2) - f2, f2);
            }
            recordCircle = this.C2;
            if (recordCircle == null) {
                recordCircle.invalidate();
                return;
            }
            return;
        }
        this.K5 = 0.0f;
        this.I5 = uptimeMillis;
        this.J5 = this.k5;
        recordCircle = this.C2;
        if (recordCircle == null) {
        }
    }

    public void setSlowModeTimer(int i) {
        this.H0 = i;
        L2();
    }

    public void setSnapAnimationProgress(float f) {
        this.b5 = f;
        invalidate();
    }

    public void setTextTransitionIsRunning(boolean z) {
        this.i0 = z;
        this.p2.invalidate();
    }

    public void setViewParentForEmoji(ViewGroup viewGroup) {
        this.c2 = viewGroup;
    }

    @Override // android.view.View
    public void setVisibility(int i) {
        super.setVisibility(i);
        boolean z = i == 0;
        this.s6 = z;
        wx1 wx1Var = this.F0;
        if (wx1Var != null) {
            wx1Var.setEnabled(z);
        }
    }

    public void setVoiceDraft(lu6 lu6Var) {
        File file;
        String str;
        if (lu6Var != null) {
            boolean z = lu6Var.g;
            this.P = z;
            l lVar = this.D2;
            if (lVar != null) {
                lVar.E.f(1, z, true);
            }
            az1 az1Var = this.O3;
            TL_stories.StoryItem F0 = az1Var != null ? az1Var.F0() : null;
            MediaController z2 = MediaController.z();
            int i = this.R;
            long j = this.F3;
            a77 a77Var = this.I3;
            a77 threadMessage = getThreadMessage();
            u8a u8aVar = null;
            int i2 = this.v3;
            cv1 cv1Var = this.E3;
            if (cv1Var != null) {
                u8aVar = cv1Var.W6();
            }
            long sendMonoForumPeerId = getSendMonoForumPeerId();
            k97 sendMessageSuggestionParams = getSendMessageSuggestionParams();
            gp3 gp3Var = z2.N1;
            if (z2.I1) {
                u20 u20Var = z2.G1;
                if (u20Var != null && u20Var.b() && z2.g1 != null && (file = z2.k1) != null && (str = lu6Var.a) != null && str.equals(file.getAbsolutePath())) {
                    z2.h1 = i2;
                    z2.r1 = a77Var;
                    z2.s1 = threadMessage;
                    z2.t1 = F0;
                    z2.u1 = u8aVar;
                    z2.p1 = sendMonoForumPeerId;
                    z2.q1 = sendMessageSuggestionParams;
                    lq7.f(z2.i1).k(lq7.o2, new Object[0]);
                    lq7.f(z2.i1).k(lq7.r2, Integer.valueOf(z2.h1), z2.g1, z2.k1.getAbsolutePath(), Boolean.TRUE, Float.valueOf(lu6Var.h), Float.valueOf(lu6Var.i));
                    return;
                }
                if (!z2.a0()) {
                    return;
                }
            }
            z2.y0 = false;
            z2.b0(true);
            gp3Var.a(z2.M1);
            gp3Var.c(new mp6(z2, i2, lu6Var, i, j, sendMonoForumPeerId, sendMessageSuggestionParams, threadMessage, a77Var, F0));
        }
    }

    public final void t(iba ibaVar) {
        az1 az1Var = this.O3;
        if (az1Var != null) {
            ibaVar.H = az1Var.F0();
            ibaVar.J = this.O3.R();
        }
    }

    public final void t0() {
        float f;
        ha2 G0;
        if (this.D2 != null) {
            if (k0() && this.u3) {
                RectF rectF = this.G4;
                if (!rectF.isEmpty() && this.D2.getHeight() > 0 && (G0 = G0()) != null) {
                    this.D2.getLocationInWindow(this.R7);
                    G0.getLocationInWindow(this.S7);
                    f = Math.min(0.0f, (((G0.getInputBubbleTop() + r3[1]) - hl.M(8.0f)) - hl.M(18.0f)) - (rectF.centerY() + (((r4[1] - this.D2.getTranslationY()) + this.b6) + this.c6)));
                    if (Math.abs(f - this.Q7) < 0.5f || (f == 0.0f && this.Q7 != 0.0f)) {
                        this.Q7 = f;
                        this.D2.setTranslationY(this.b6 + this.c6 + f);
                    }
                    return;
                }
            }
            f = 0.0f;
            if (Math.abs(f - this.Q7) < 0.5f) {
            }
            this.Q7 = f;
            this.D2.setTranslationY(this.b6 + this.c6 + f);
        }
    }

    public final boolean t1() {
        return this.W0 != null;
    }

    /* JADX WARN: Code restructure failed: missing block: B:91:0x01b2, code lost:
    
        if (android.text.TextUtils.isEmpty(r15 == null ? "" : hl.n1(r15.getTextToUse())) == false) goto L119;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void t2(boolean z) {
        yw1 yw1Var;
        if (this.L4) {
            cv1 cv1Var = this.E3;
            if (cv1Var != null && !cv1Var.f6) {
                z = false;
            }
            boolean K0 = K0();
            boolean z2 = this.U7 != 1 && this.F3 > 0;
            yw1 yw1Var2 = this.m2;
            boolean z3 = yw1Var2 != null && yw1Var2.getVisibility() == 0;
            if (!K0 && !this.e3 && this.c3 == null) {
                yw1 yw1Var3 = this.m2;
                if (yw1Var3 != null) {
                    yw1Var3.setVisibility(8);
                }
            } else if (this.c3 != null) {
                if (U0() && this.U2 == 1 && this.c3.is_persistent) {
                    yw1 yw1Var4 = this.m2;
                    if (yw1Var4 != null && yw1Var4.getVisibility() != 8) {
                        this.m2.setVisibility(8);
                    }
                } else {
                    V();
                    if (this.m2.getVisibility() != 0) {
                        this.m2.setVisibility(0);
                    }
                    this.J2.a(R.drawable.input_bot2, true);
                    this.m2.setContentDescription(xd6.M0(2131754914, "AccDescrBotKeyboard"));
                }
            } else if (z2) {
                yw1 yw1Var5 = this.m2;
                if (yw1Var5 != null) {
                    yw1Var5.setVisibility(8);
                }
            } else {
                V();
                this.J2.a(R.drawable.input_bot1, true);
                this.m2.setContentDescription(xd6.M0(2131754915, "AccDescrBotCommands"));
                this.m2.setVisibility(0);
            }
            if (z2) {
                W();
            }
            yw1 yw1Var6 = this.m2;
            boolean z4 = (yw1Var6 != null && yw1Var6.getVisibility() == 0) != z3;
            ep0 ep0Var = this.m0;
            byte b = 2;
            if (ep0Var != null) {
                boolean z5 = ep0Var.x;
                ep0Var.setWebView(this.U7 == 3);
                ep0 ep0Var2 = this.m0;
                String M0 = this.U7 == 2 ? xd6.M0(2131752864, null) : this.j0;
                if (M0 == null) {
                    ep0Var2.getClass();
                    M0 = xd6.M0(2131752864, null);
                }
                String str = ep0Var2.n;
                boolean z6 = str == null || !str.equals(M0);
                ep0Var2.n = M0;
                ep0Var2.r = null;
                ep0Var2.requestLayout();
                hl.U3(this.m0, z2, 0.5f, true, z);
                z4 = z4 || z6 || z5 != this.m0.x;
            }
            if (z4 && z) {
                ww1 ww1Var = this.R0;
                Float valueOf = Float.valueOf(ww1Var.getX());
                HashMap hashMap = this.C0;
                hashMap.put(ww1Var, valueOf);
                wx1 wx1Var = this.F0;
                if (wx1Var != null) {
                    hashMap.put(wx1Var, Float.valueOf(wx1Var.getX()));
                }
                yw1 yw1Var7 = this.m2;
                boolean z7 = yw1Var7 != null && yw1Var7.getVisibility() == 0;
                if (z7 != z3 && (yw1Var = this.m2) != null) {
                    yw1Var.setVisibility(0);
                    if (z7) {
                        this.m2.setAlpha(0.0f);
                        this.m2.setScaleX(0.1f);
                        this.m2.setScaleY(0.1f);
                    } else if (!z7) {
                        this.m2.setAlpha(1.0f);
                        this.m2.setScaleX(1.0f);
                        this.m2.setScaleY(1.0f);
                    }
                    hl.T3(this.m2, z7, 0.1f, true, 1.0f, true, new tv1(this, b));
                }
            }
            yw1 yw1Var8 = this.m2;
            if (yw1Var8 != null && yw1Var8.getVisibility() == 0) {
                wx1 wx1Var2 = this.F0;
            }
            b = this.l7;
            z2(b);
        }
    }

    public final void u(float f) {
        this.U1 = f;
        l99 l99Var = this.i1;
        if (l99Var != null) {
            l99Var.setNewContentAlpha(1.0f);
            this.i1.setAlpha(Math.max(0.0f, 1.0f - (1.8f * f)));
            float S1 = hl.S1(1.0f, 0.94f, f);
            this.i1.setPivotX(hl.M(17.0f));
            this.i1.setPivotY(r4.getHeight() / 2.0f);
            this.i1.setScaleX(S1);
            this.i1.setScaleY(S1);
            this.i1.setTranslationX((-hl.M(20.0f)) * f);
            this.i1.setVisibility(f >= 1.0f ? 4 : 0);
        }
        fsc fscVar = this.S1;
        if (fscVar != null) {
            fscVar.setModeProgress(f);
            this.S1.setVisibility(f <= 0.0f ? 8 : 0);
        }
    }

    public final boolean u0() {
        if (!DictationAsr.G() || this.E3 == null || this.F0 == null) {
            return false;
        }
        if ((this.T2 && this.d1) || !this.z0 || this.l1) {
            return false;
        }
        return (h7f.a() && ef7.e1().getBoolean("design_voice_live_field", true)) ? false : true;
    }

    public boolean u1() {
        return true;
    }

    public final void u2() {
        int d;
        e76 e76Var;
        int K0;
        View m;
        tx1 tx1Var = this.n0;
        if (tx1Var != null) {
            int childCount = tx1Var.c.getChildCount();
            int i = 0;
            for (int i2 = 0; i2 < childCount; i2++) {
                View childAt = this.n0.c.getChildAt(i2);
                if (i2 < 4) {
                    i += childAt.getMeasuredHeight();
                }
            }
            rqa rqaVar = this.b2;
            if (i > 0) {
                d = b00.d(childCount > 4 ? 12.0f : 0.0f, (rqaVar.getMeasuredHeight() - i) - hl.M(8.0f), 0);
            } else {
                d = this.o0.c.size() > 4 ? b00.d(162.8f, rqaVar.getMeasuredHeight(), 0) : b00.d((Math.max(1, Math.min(4, this.o0.c.size())) * 36) + 8, rqaVar.getMeasuredHeight(), 0);
            }
            if (this.n0.c.getPaddingTop() != d) {
                this.n0.c.setTopGlowOffset(d);
                if (this.y7 == -1 && this.n0.getVisibility() == 0 && this.n0.c.getLayoutManager() != null && (K0 = (e76Var = (e76) this.n0.c.getLayoutManager()).K0()) >= 0 && (m = e76Var.m(K0)) != null) {
                    this.y7 = K0;
                    this.z7 = m.getTop() - this.n0.c.getPaddingTop();
                }
                this.n0.c.setPadding(0, d, 0, hl.M(8.0f));
            }
        }
    }

    @Override // qrb
    public final void updateColors() {
        TextPaint textPaint;
        trb trbVar = this.K4;
        try {
            wx1 wx1Var = this.F0;
            if (wx1Var != null) {
                vsb.l(wx1Var, 34, xrb.Me, trbVar);
                vsb.v(this.F0, xrb.Ne, trbVar);
                vsb.y(this.F0, xrb.mg, trbVar);
            }
            Paint paint = this.F2;
            if (paint != null) {
                paint.setColor(J0(xrb.Sf));
            }
            fz1 fz1Var = this.G0;
            if (fz1Var != null) {
                ((xpa) fz1Var.c).setTextColor(J0(xrb.Nl));
                fz1Var.invalidate();
            }
            AnimatedArrowDrawable animatedArrowDrawable = this.u4;
            if (animatedArrowDrawable != null) {
                animatedArrowDrawable.a.setColor(J0(xrb.Nl));
                animatedArrowDrawable.invalidateSelf();
            }
            ex1 ex1Var = this.K0;
            if (ex1Var != null && this.L0 != 0 && ex1Var.getBackground() != null) {
                int J0 = J0((this.H0 != Integer.MAX_VALUE || Z0()) ? xrb.Pe : xrb.Nl);
                if (J0 != this.L0) {
                    this.L0 = J0;
                    xrb.F1(ex1Var.getBackground(), Color.argb(24, Color.red(J0), Color.green(J0), Color.blue(J0)), true);
                }
            }
        } catch (Exception e) {
            ed4.g(e, true);
        }
        L();
        on3 on3Var = this.j1;
        if (on3Var != null) {
            on3Var.P();
        }
        E2();
        RecordCircle recordCircle = this.C2;
        if (recordCircle != null) {
            recordCircle.j();
        }
        cz1 cz1Var = this.a2;
        if (cz1Var != null) {
            cz1Var.f();
        }
        SlideTextView slideTextView = this.Z1;
        if (slideTextView != null) {
            slideTextView.b();
        }
        hz1 hz1Var = this.Z0;
        if (hz1Var != null && (textPaint = hz1Var.G) != null) {
            textPaint.setColor(hz1Var.J.J0(xrb.G6));
        }
        pkc pkcVar = this.g1;
        if (pkcVar != null) {
            pkcVar.e.setColor(xrb.w0(null, xrb.a7, false));
            pkcVar.M = 0;
            nkc nkcVar = pkcVar.Q;
            if (nkcVar != null) {
                nkcVar.b();
            }
        }
        NumberTextView numberTextView = this.c0;
        if (numberTextView != null && this.F0 != null) {
            if (this.e0 - this.d0 < 0) {
                numberTextView.setTextColor(J0(xrb.p7));
            } else {
                numberTextView.setTextColor(J0(xrb.y6));
            }
        }
        J0(xrb.Tf);
        tx1 tx1Var = this.n0;
        if (tx1Var != null) {
            tx1Var.d.setColor(xrb.w0(null, xrb.zj, false));
            jl0 jl0Var = tx1Var.r;
            if (jl0Var != null) {
                jl0Var.updateColors();
            }
            tx1Var.invalidate();
        }
        my1 my1Var = this.w2;
        if (my1Var != null) {
            my1Var.d();
        }
        int J02 = this.b1 ? J0(xrb.Nl) : -1;
        cx1 cx1Var = this.c1;
        if (cx1Var != null && (!this.u7 || J02 != this.s7)) {
            this.u7 = true;
            this.s7 = J02;
            cx1Var.setColorFilter(new PorterDuffColorFilter(J02, PorterDuff.Mode.SRC_IN));
        }
        int J03 = J0(xrb.i6);
        if (this.v7 && J03 == this.t7) {
            return;
        }
        this.v7 = true;
        this.t7 = J03;
        ww1 ww1Var = this.R0;
        if (ww1Var != null) {
            ww1Var.setBackground(xrb.f0(J03, 1, -1));
        }
        ImageView imageView = this.S0;
        if (imageView != null) {
            float M = hl.M(19.0f);
            int M2 = hl.M(1.0f);
            int M3 = hl.M(3.0f);
            imageView.setBackground(xrb.W(M, J03, M2, M3, M2, M3));
        }
    }

    public boolean v() {
        return false;
    }

    public final boolean v0(TL_keyboard.KeyboardButtonProto keyboardButtonProto, a77 a77Var, a77 a77Var2, eq1 eq1Var) {
        cv1 cv1Var;
        int i;
        int i2 = 0;
        if (keyboardButtonProto != null && a77Var2 != null && ((cv1Var = this.E3) == null || cv1Var.g4 != 5)) {
            TL_keyboard.TL_inlineButtonTypeCopy tL_inlineButtonTypeCopy = (TL_keyboard.TL_inlineButtonTypeCopy) blb.a(keyboardButtonProto, TL_keyboard.TL_inlineButtonTypeCopy.class);
            TL_keyboard.TL_inlineButtonTypeUserProfile tL_inlineButtonTypeUserProfile = (TL_keyboard.TL_inlineButtonTypeUserProfile) blb.a(keyboardButtonProto, TL_keyboard.TL_inlineButtonTypeUserProfile.class);
            TL_keyboard.TL_buttonTypeRequestPeer tL_buttonTypeRequestPeer = (TL_keyboard.TL_buttonTypeRequestPeer) blb.a(keyboardButtonProto, TL_keyboard.TL_buttonTypeRequestPeer.class);
            TL_keyboard.TL_inlineButtonTypeSwitchInline tL_inlineButtonTypeSwitchInline = (TL_keyboard.TL_inlineButtonTypeSwitchInline) blb.a(keyboardButtonProto, TL_keyboard.TL_inlineButtonTypeSwitchInline.class);
            TL_keyboard.TL_inlineButtonTypeUrl tL_inlineButtonTypeUrl = (TL_keyboard.TL_inlineButtonTypeUrl) blb.a(keyboardButtonProto, TL_keyboard.TL_inlineButtonTypeUrl.class);
            if (tL_inlineButtonTypeCopy != null) {
                hl.g(tL_inlineButtonTypeCopy.copy_text);
                e31.b0(cv1Var).i(xd6.a0(null, null, 2131750841, tL_inlineButtonTypeCopy.copy_text)).k(true);
                return true;
            }
            if (keyboardButtonProto instanceof TL_keyboard.TL_keyboardButton) {
                TL_keyboard.TL_keyboardButton tL_keyboardButton = (TL_keyboard.TL_keyboardButton) keyboardButtonProto;
                if (tL_keyboardButton.type instanceof TL_keyboard.TL_buttonTypeDefault) {
                    iba b = iba.b(tL_keyboardButton.text, this.F3, a77Var, getThreadMessage(), null, false, null, null, null, true, 0, 0, null, false);
                    b.K = cv1Var != null ? cv1Var.W6() : null;
                    b.O = this.o7;
                    this.o7 = 0L;
                    this.K0.setEffect(0L);
                    kba.B(this.R).q0(b);
                    return true;
                }
            }
            Activity activity = this.D3;
            if (tL_inlineButtonTypeUrl != null) {
                if (n01.A(tL_inlineButtonTypeUrl.url)) {
                    n01.s(activity, Uri.parse(tL_inlineButtonTypeUrl.url), true, true, eq1Var);
                    return true;
                }
                jj.o0(this.E3, tL_inlineButtonTypeUrl.url, false, true, true, false, eq1Var, null, this.K4);
                return true;
            }
            if (blb.c(keyboardButtonProto, TL_keyboard.TL_buttonTypeRequestPhone.class)) {
                cv1Var.Rb(2, a77Var2);
                return true;
            }
            if (!blb.c(keyboardButtonProto, TL_keyboard.TL_buttonTypeRequestPoll.class)) {
                if (blb.b(keyboardButtonProto)) {
                    TLRPC.Message message = a77Var2.k;
                    long j = message.via_bot_id;
                    if (j == 0) {
                        j = message.from_id.user_id;
                    }
                    long j2 = j;
                    ny1 ny1Var = new ny1(this, a77Var2, j2, keyboardButtonProto, a77Var, ef7.s1(this.R).X1(Long.valueOf(j)));
                    if (o3f.b(this.R, j2) || ef7.s1(this.R).T3.contains(Long.valueOf(j2))) {
                        ny1Var.run();
                        return true;
                    }
                    jj.n(cv1Var, ef7.s1(this.R).X1(Long.valueOf(this.F3)), new ef2((Object) this, (Object) ny1Var, j2, (byte) 16), null);
                    return true;
                }
                if (blb.c(keyboardButtonProto, TL_keyboard.TL_buttonTypeRequestGeoLocation.class)) {
                    AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(activity);
                    String M0 = xd6.M0(2131745143, "ShareYouLocationTitle");
                    id idVar = alertDialog$Builder.a;
                    idVar.S = M0;
                    idVar.U = xd6.M0(2131745145, "ShareYouLocationInfo");
                    alertDialog$Builder.j(xd6.M0(2131747550, "OK"), new ie((Object) this, (Object) a77Var2, (Object) keyboardButtonProto, (byte) 17));
                    alertDialog$Builder.g(xd6.M0(2131752562, "Cancel"), null);
                    cv1Var.showDialog(idVar);
                    return true;
                }
                if (blb.c(keyboardButtonProto, TL_keyboard.TL_inlineButtonTypeCallback.class) || blb.c(keyboardButtonProto, TL_keyboard.TL_inlineButtonTypeGame.class) || blb.c(keyboardButtonProto, TL_keyboard.TL_inlineButtonTypeBuy.class) || blb.c(keyboardButtonProto, TL_keyboard.TL_inlineButtonTypeUrlAuth.class)) {
                    kba.B(this.R).m0(true, a77Var2, keyboardButtonProto, null, null, cv1Var);
                    return true;
                }
                if (tL_inlineButtonTypeSwitchInline != null) {
                    if (!cv1Var.Ta(tL_inlineButtonTypeSwitchInline)) {
                        if (!tL_inlineButtonTypeSwitchInline.same_peer) {
                            Bundle j3 = se4.j(1, "onlySelect", "dialogsType", true);
                            if ((tL_inlineButtonTypeSwitchInline.flags & 2) != 0) {
                                j3.putBoolean("allowGroups", false);
                                j3.putBoolean("allowMegagroups", false);
                                j3.putBoolean("allowLegacyGroups", false);
                                j3.putBoolean("allowUsers", false);
                                j3.putBoolean("allowChannels", false);
                                j3.putBoolean("allowBots", false);
                                ArrayList<TLRPC.InlineQueryPeerType> arrayList = tL_inlineButtonTypeSwitchInline.peer_types;
                                int size = arrayList.size();
                                while (i2 < size) {
                                    TLRPC.InlineQueryPeerType inlineQueryPeerType = arrayList.get(i2);
                                    i2++;
                                    TLRPC.InlineQueryPeerType inlineQueryPeerType2 = inlineQueryPeerType;
                                    if (inlineQueryPeerType2 instanceof TLRPC.TL_inlineQueryPeerTypePM) {
                                        j3.putBoolean("allowUsers", true);
                                    } else if (inlineQueryPeerType2 instanceof TLRPC.TL_inlineQueryPeerTypeBotPM) {
                                        j3.putBoolean("allowBots", true);
                                    } else if (inlineQueryPeerType2 instanceof TLRPC.TL_inlineQueryPeerTypeBroadcast) {
                                        j3.putBoolean("allowChannels", true);
                                    } else if (inlineQueryPeerType2 instanceof TLRPC.TL_inlineQueryPeerTypeChat) {
                                        j3.putBoolean("allowLegacyGroups", true);
                                    } else if (inlineQueryPeerType2 instanceof TLRPC.TL_inlineQueryPeerTypeMegagroup) {
                                        j3.putBoolean("allowMegagroups", true);
                                    }
                                }
                            }
                            gk3 gk3Var = new gk3(j3);
                            gk3Var.E2 = new ie((Object) this, (Object) a77Var2, (Object) tL_inlineButtonTypeSwitchInline, (byte) 18);
                            cv1Var.presentFragment(gk3Var);
                            return true;
                        }
                        TLRPC.Message message2 = a77Var2.k;
                        long j4 = message2.from_id.user_id;
                        long j5 = message2.via_bot_id;
                        if (j5 != 0) {
                            j4 = j5;
                        }
                        TLRPC.User X1 = ef7.s1(this.S.a).X1(Long.valueOf(j4));
                        if (X1 != null) {
                            setFieldText("@" + jfc.p(X1) + " " + tL_inlineButtonTypeSwitchInline.query);
                            return true;
                        }
                    }
                } else if (tL_inlineButtonTypeUserProfile != null) {
                    if (ef7.s1(this.R).X1(Long.valueOf(tL_inlineButtonTypeUserProfile.user_id)) != null) {
                        Bundle bundle = new Bundle();
                        bundle.putLong("user_id", tL_inlineButtonTypeUserProfile.user_id);
                        cv1Var.presentFragment(new ProfileActivity(bundle, null));
                        return true;
                    }
                } else if (tL_buttonTypeRequestPeer != null) {
                    TLRPC.RequestPeerType requestPeerType = tL_buttonTypeRequestPeer.peer_type;
                    if (requestPeerType == null || a77Var2.k == null) {
                        ed4.d("button.peer_type is null");
                    } else {
                        if (!(requestPeerType instanceof TLRPC.TL_requestPeerTypeCreateBot)) {
                            if ((requestPeerType instanceof TLRPC.TL_requestPeerTypeUser) && (i = tL_buttonTypeRequestPeer.max_quantity) > 1) {
                                TLRPC.TL_requestPeerTypeUser tL_requestPeerTypeUser = (TLRPC.TL_requestPeerTypeUser) requestPeerType;
                                Boolean bool = tL_requestPeerTypeUser.bot;
                                Boolean bool2 = tL_requestPeerTypeUser.premium;
                                rv1 rv1Var = new rv1(this, a77Var2, tL_buttonTypeRequestPeer);
                                bl7 bl7Var = bl7.p2;
                                org.telegram.ui.ActionBar.e Q = LaunchActivity.Q();
                                if (Q == null || bl7.p2 != null) {
                                    return false;
                                }
                                bl7 bl7Var2 = new bl7(Q, i, bool, bool2, rv1Var);
                                bl7Var2.show();
                                bl7.p2 = bl7Var2;
                                return false;
                            }
                            Bundle j6 = se4.j(15, "onlySelect", "dialogsType", true);
                            TLRPC.Message message3 = a77Var2.k;
                            if (message3 != null) {
                                TLRPC.Peer peer = message3.from_id;
                                if (peer instanceof TLRPC.TL_peerUser) {
                                    j6.putLong("requestPeerBotId", peer.user_id);
                                }
                            }
                            try {
                                SerializedData serializedData = new SerializedData(tL_buttonTypeRequestPeer.peer_type.getObjectSize());
                                tL_buttonTypeRequestPeer.peer_type.serializeToStream(serializedData);
                                j6.putByteArray("requestPeerType", serializedData.toByteArray());
                                serializedData.cleanup();
                            } catch (Exception e) {
                                ed4.g(e, true);
                            }
                            gk3 gk3Var2 = new gk3(j6);
                            gk3Var2.E2 = new rv1(this, a77Var2, tL_buttonTypeRequestPeer);
                            cv1Var.presentFragment(gk3Var2);
                            return false;
                        }
                        TLRPC.User i3 = getParentFragment() != null ? getParentFragment().i() : ef7.s1(this.R).X1(Long.valueOf(this.F3));
                        if (i3 != null) {
                            d13.e(getContext(), this.R, i3, (TLRPC.TL_requestPeerTypeCreateBot) tL_buttonTypeRequestPeer.peer_type, false, new ku0(this, a77Var2, tL_buttonTypeRequestPeer, i3), this.K4, null);
                            return false;
                        }
                    }
                }
                return true;
            }
            TL_keyboard.TL_buttonTypeRequestPoll tL_buttonTypeRequestPoll = (TL_keyboard.TL_buttonTypeRequestPoll) blb.a(keyboardButtonProto, TL_keyboard.TL_buttonTypeRequestPoll.class);
            Boolean valueOf = (tL_buttonTypeRequestPoll.flags & 1) != 0 ? Boolean.valueOf(tL_buttonTypeRequestPoll.quiz) : null;
            cv1Var.la();
            g41 g41Var = cv1Var.Y1;
            if (g41Var != null) {
                g41Var.P2 = false;
                g41Var.u3.setVisibility(8);
                g41Var.D1(false, valueOf);
                return false;
            }
        }
        return false;
    }

    public final boolean v1() {
        if (this.k7 == 0) {
            return false;
        }
        if (SystemClock.uptimeMillis() < this.k7) {
            return true;
        }
        this.k7 = 0L;
        return false;
    }

    public final void v2(boolean z) {
        if (this.U7 != 1 && this.F3 > 0) {
            W();
        }
        ep0 ep0Var = this.m0;
        if (ep0Var != null) {
            ep0Var.setWebView(K0());
        }
        t2(z);
    }

    public final void w() {
        if (this.V0.getParent() == null) {
            g7d g7dVar = this.I7;
            ViewGroup viewGroup = this.c2;
            py1 py1Var = this.V0;
            if (g7dVar == null) {
                viewGroup.addView(py1Var);
            } else {
                viewGroup.addView(py1Var, rwe.c(-1.0f, -1));
            }
        }
    }

    public final void w0() {
        e77 e77Var;
        k97 b;
        TLRPC.Chat chat;
        int i;
        k97 b2;
        a77 a77Var = this.O2;
        if (a77Var != null) {
            boolean o5 = a77Var.o5();
            cv1 cv1Var = this.E3;
            if (o5 && !gd2.z(this.R, 24, a77.B0(this.O2.k))) {
                if (cv1Var == null || (b2 = cv1Var.y5) == null) {
                    b2 = k97.b(this.O2.k.suggested_post);
                }
                if (!e1b.R(this.R, b2.a)) {
                    if (cv1Var != null) {
                        cv1Var.vc(b2);
                        return;
                    }
                    return;
                }
            }
            if (this.d0 - this.e0 < 0) {
                NumberTextView numberTextView = this.c0;
                if (numberTextView != null) {
                    hl.B3(3.5f, numberTextView, null);
                    try {
                        this.c0.performHapticFeedback(3, 2);
                    } catch (Exception unused) {
                    }
                }
                if (ef7.s1(this.R).M3() || ef7.s1(this.R).l4.q1.f() <= this.e0) {
                    return;
                }
                f2();
                return;
            }
            byte b3 = 0;
            if (this.G2 != 0) {
                Z1(0, true);
                this.V0.r(false);
                if (this.o4) {
                    a2(false, true, false, true);
                    this.a4 = true;
                    hl.e3(new pv1(this, b3), 200L);
                }
            }
            wx1 wx1Var = this.F0;
            CharSequence textToUse = wx1Var == null ? "" : wx1Var.getTextToUse();
            a77 a77Var2 = this.O2;
            if (a77Var2 == null || a77Var2.D != 19) {
                textToUse = hl.n1(textToUse);
            }
            CharSequence[] charSequenceArr = {textToUse};
            if (TextUtils.isEmpty(charSequenceArr[0])) {
                TLRPC.MessageMedia messageMedia = this.O2.k.media;
                if ((messageMedia instanceof TLRPC.TL_messageMediaWebPage) || (messageMedia instanceof TLRPC.TL_messageMediaEmpty) || messageMedia == null) {
                    hl.B3(-3.0f, this.F0, null);
                    yw0.E.a();
                    return;
                }
            }
            ArrayList Y = qu6.d0(this.R).Y(charSequenceArr, p2(), true);
            if (!TextUtils.equals(charSequenceArr[0], this.O2.v) || ((Y != null && !Y.isEmpty()) || !this.O2.k.entities.isEmpty() || (this.O2.k.media instanceof TLRPC.TL_messageMediaWebPage))) {
                a77 a77Var3 = this.O2;
                a77Var3.y1 = charSequenceArr[0];
                a77Var3.z1 = Y;
                a77Var3.A1 = this.N3;
                if (cv1Var != null && (chat = cv1Var.e) != null && (((i = a77Var3.D) == 0 || i == 19) && !gd2.m(chat))) {
                    a77 a77Var4 = this.O2;
                    a77Var4.A1 = false;
                    TLRPC.Message message = a77Var4.k;
                    message.flags &= -513;
                    message.media = null;
                } else if (cv1Var == null || (e77Var = cv1Var.x5) == null) {
                    a77 a77Var5 = this.O2;
                    a77Var5.A1 = false;
                    int i2 = a77Var5.D;
                    if (i2 == 0 || i2 == 19) {
                        TLRPC.Message message2 = a77Var5.k;
                        message2.flags |= 512;
                        message2.media = new TLRPC.TL_messageMediaEmpty();
                    }
                } else {
                    if (cv1Var.Y5 instanceof TLRPC.TL_webPagePending) {
                        a77 a77Var6 = this.O2;
                        a77Var6.A1 = false;
                        int i3 = a77Var6.D;
                        if (i3 == 0 || i3 == 19) {
                            a77Var6.k.media = new TLRPC.TL_messageMediaEmpty();
                            this.O2.k.flags |= 512;
                        }
                    } else {
                        TLRPC.WebPage webPage = e77Var.v;
                        a77 a77Var7 = this.O2;
                        if (webPage != null) {
                            a77Var7.A1 = false;
                            TLRPC.Message message3 = a77Var7.k;
                            message3.flags |= 512;
                            message3.media = new TLRPC.TL_messageMediaWebPage();
                            this.O2.k.media.webpage = cv1Var.x5.v;
                        } else {
                            a77Var7.A1 = false;
                            int i4 = a77Var7.D;
                            if (i4 == 0 || i4 == 19) {
                                TLRPC.Message message4 = a77Var7.k;
                                message4.flags |= 512;
                                message4.media = new TLRPC.TL_messageMediaEmpty();
                            }
                        }
                    }
                    TLRPC.Message message5 = this.O2.k;
                    e77 e77Var2 = cv1Var.x5;
                    message5.invert_media = e77Var2.r;
                    if (e77Var2.o) {
                        TLRPC.MessageMedia messageMedia2 = message5.media;
                        if (messageMedia2 instanceof TLRPC.TL_messageMediaWebPage) {
                            boolean z = e77Var2.q;
                            messageMedia2.force_small_media = z;
                            messageMedia2.force_large_media = !z;
                        }
                    }
                }
                if (this.O2.o5()) {
                    iba a = iba.a(a77.B0(this.O2.k), this.O2.y1.toString());
                    if (cv1Var == null || (b = cv1Var.y5) == null) {
                        b = k97.b(this.O2.k.suggested_post);
                    }
                    a.T = b;
                    a.R = ig3.n(this.O2.k.saved_peer_id);
                    a.G = this.O2.t2();
                    a77 a77Var8 = this.O2;
                    a.r = a77Var8;
                    a.D = a77Var8;
                    boolean z2 = a77Var8.F0() instanceof TLRPC.TL_document;
                    a77 a77Var9 = this.O2;
                    if (z2) {
                        a.g = (TLRPC.TL_document) a77Var9.F0();
                        a.b = a.a;
                        a.a = null;
                    } else {
                        TLRPC.MessageMedia messageMedia3 = a77Var9.k.media;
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
                    kba.B(this.R).q0(a);
                } else {
                    kba B = kba.B(this.R);
                    a77 a77Var10 = this.O2;
                    B.s(a77Var10, null, null, null, null, null, null, null, false, a77Var10.t2(), null);
                }
            }
            N1(null, null, false);
        }
    }

    public final void w1(ni5 ni5Var) {
        float f;
        ex1 ex1Var = this.K0;
        if (ex1Var == null || getWidth() == 0) {
            return;
        }
        wx1 wx1Var = this.F0;
        Editable text = wx1Var != null ? wx1Var.getText() : null;
        if (text == null || TextUtils.isEmpty(text.toString().trim())) {
            if (ni5Var.W) {
                ni5Var.f(true);
                return;
            }
            return;
        }
        getLocationInWindow(this.I6);
        boolean z = ex1Var.getParent() instanceof View;
        int[] iArr = this.J6;
        if (z) {
            ((View) ex1Var.getParent()).getLocationInWindow(iArr);
            iArr[0] = ex1Var.getLeft() + iArr[0];
            iArr[1] = ex1Var.getTop() + iArr[1];
        } else {
            ex1Var.getLocationInWindow(iArr);
        }
        float width = ex1Var.getWidth() / 2.0f;
        RectF rectF = this.K6;
        ex1Var.e(rectF);
        if (rectF.width() > 0.0f) {
            float f2 = rectF.top;
            float centerX = rectF.centerX();
            f = f2;
            width = centerX;
        } else {
            f = 0.0f;
        }
        RectF rectF2 = ex1Var.y0;
        if (rectF2 != null && rectF2.width() > 0.0f && Math.abs(rectF2.width() - rectF2.height()) < 1.0f) {
            width = rectF2.centerX();
        }
        float f3 = (iArr[0] - r1[0]) + width;
        float M = ((iArr[1] - r1[1]) + f) - hl.M(5.0f);
        int max = Math.max(0, Math.min(hl.M(8.0f), (int) Math.floor((getWidth() - f3) - hl.M(28.0f))));
        if (ni5Var.getPaddingRight() != max) {
            ni5Var.setPadding(hl.M(8.0f), 0, max, 0);
        }
        ni5Var.p(1.0f, -((getWidth() - max) - f3));
        float M2 = M - hl.M(200.0f);
        if (Math.abs(ni5Var.getTranslationY() - M2) > 0.5f) {
            ni5Var.setTranslationY(M2);
        }
    }

    public final void w2() {
        wx1 wx1Var = this.F0;
        boolean z = false;
        d2((wx1Var == null || wx1Var.getLineCount() <= 2 || this.F0.getText() == null || TextUtils.isEmpty(this.F0.getText().toString().trim())) ? false : true);
        wx1 wx1Var2 = this.F0;
        if (wx1Var2 != null && wx1Var2.getLineCount() > 2 && this.F0.getText() != null && !TextUtils.isEmpty(this.F0.getText().toString().trim())) {
            z = true;
        }
        k2(z);
    }

    public final boolean x(boolean z) {
        return SystemClock.uptimeMillis() < this.B7 || z || this.Q3 != null || X0() || O2();
    }

    public final void x0(Canvas canvas, boolean z) {
        if (this.i6) {
            int A = (int) se4.A(1.0f, this.m6, xrb.i3.getIntrinsicHeight(), this.I2);
            View view = this.v2;
            if (view != null && view.getVisibility() == 0) {
                A = (int) (((1.0f - getTopViewEnterProgress()) * this.v2.getLayoutParams().height) + A);
            }
            int intrinsicHeight = xrb.i3.getIntrinsicHeight() + A;
            if (z) {
                xrb.i3.setAlpha((int) (this.m6 * 255.0f));
                xrb.i3.setBounds(0, A, getMeasuredWidth(), intrinsicHeight);
                xrb.i3.draw(canvas);
            }
            if (!this.h6) {
                float f = intrinsicHeight;
                float width = getWidth();
                float height = getHeight();
                trb trbVar = this.K4;
                Paint d = trbVar != null ? trbVar.d("paintChatComposeBackground") : null;
                if (d == null) {
                    d = xrb.T0("paintChatComposeBackground");
                }
                canvas.drawRect(0.0f, f, width, height, d);
                return;
            }
            int J0 = J0(xrb.Je);
            Paint paint = this.l6;
            paint.setColor(J0);
            if (!qia.f() || this.b2 == null) {
                canvas.drawRect(0.0f, intrinsicHeight, getWidth(), getHeight(), paint);
            } else {
                this.n6.set(0, intrinsicHeight, getWidth(), getHeight());
                this.b2.H(canvas, getTop(), this.n6, paint, false);
            }
        }
    }

    public final void x1() {
        lsb lsbVar = this.e2;
        if (lsbVar != null) {
            boolean z = this.F < 0.05f || lsbVar.getVisibility() != 0 || lsbVar.getAlpha() < 0.05f;
            if (z && this.F >= 0.05f) {
                this.F = 0.0f;
                s2();
            }
            if (z && this.y > hl.M(8.0f)) {
                this.y = hl.M(8.0f);
                s2();
            }
            if (z) {
                lsbVar.setPivotX(lsbVar.getWidth());
                lsbVar.setPivotY(lsbVar.getHeight() / 2.0f);
                lsbVar.setScaleX(0.88f);
                lsbVar.setScaleY(0.88f);
            }
        }
    }

    public final void x2() {
        float f = (1.0f - this.A1) * this.y1;
        float S1 = f > 0.0f ? hl.S1(1.0f, 0.6f, f) : 1.0f;
        float f2 = this.r * this.h * S1;
        ww1 ww1Var = this.R0;
        ww1Var.setScaleX(f2);
        ww1Var.setScaleY(this.r * this.h * S1);
        ww1Var.setAlpha((1.0f - f) * this.s * this.n);
    }

    public final AnimatorSet y() {
        AnimatorSet animatorSet = new AnimatorSet();
        lsb lsbVar = this.e2;
        animatorSet.playTogether(ObjectAnimator.ofFloat(lsbVar, (Property<lsb, Float>) View.SCALE_X, 1.0f), ObjectAnimator.ofFloat(lsbVar, (Property<lsb, Float>) View.SCALE_Y, 1.0f));
        return animatorSet;
    }

    public final boolean y0(Canvas canvas, fgc fgcVar) {
        float f;
        float f2;
        float f3;
        float f4;
        float d = this.G7.d(this.F0.canScrollVertically(-1));
        float d2 = this.H7.d(this.F0.canScrollVertically(1));
        if (d <= 0.0f && d2 <= 0.0f) {
            return ((Boolean) fgcVar.run()).booleanValue();
        }
        canvas.saveLayerAlpha(0.0f, 0.0f, this.F0.getX() + this.F0.getMeasuredWidth() + hl.M(5.0f), this.F0.getY() + this.F0.getMeasuredHeight() + hl.M(2.0f), lq7.d4, 31);
        boolean booleanValue = ((Boolean) fgcVar.run()).booleanValue();
        canvas.save();
        LinearGradient linearGradient = this.E7;
        Paint paint = this.D7;
        Matrix matrix = this.F7;
        if (d > 0.0f) {
            RectF rectF = hl.P;
            f3 = 255.0f;
            f4 = 16.0f;
            f = 0.0f;
            f2 = 5.0f;
            rectF.set(this.F0.getX() - hl.M(5.0f), (this.F0.getY() + this.I2) - 1.0f, this.F0.getX() + this.F0.getMeasuredWidth() + hl.M(5.0f), this.F0.getY() + this.I2 + hl.M(13.0f));
            matrix.reset();
            matrix.postScale(1.0f, rectF.height() / 16.0f);
            matrix.postTranslate(rectF.left, rectF.top);
            linearGradient.setLocalMatrix(matrix);
            paint.setAlpha((int) (d * 255.0f));
            canvas.drawRect(rectF, paint);
        } else {
            f = 0.0f;
            f2 = 5.0f;
            f3 = 255.0f;
            f4 = 16.0f;
        }
        if (d2 > f) {
            RectF rectF2 = hl.P;
            rectF2.set(this.F0.getX() - hl.M(f2), (this.F0.getY() + this.F0.getMeasuredHeight()) - hl.M(15.0f), this.F0.getX() + this.F0.getMeasuredWidth() + hl.M(f2), this.F0.getY() + this.F0.getMeasuredHeight() + hl.M(2.0f) + 1.0f);
            matrix.reset();
            matrix.postScale(1.0f, rectF2.height() / f4);
            matrix.postRotate(180.0f);
            matrix.postTranslate(rectF2.left, rectF2.bottom);
            linearGradient.setLocalMatrix(matrix);
            paint.setAlpha((int) (d2 * f3));
            canvas.drawRect(rectF2, paint);
        }
        canvas.restore();
        canvas.restore();
        return booleanValue;
    }

    public final void y1(int i, int i2, CharSequence charSequence, boolean z) {
        if (this.F0 == null) {
            return;
        }
        try {
            SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder(this.F0.getText());
            spannableStringBuilder.replace(i, i2 + i, charSequence);
            if (z) {
                bw3.m(spannableStringBuilder, this.F0.getPaint().getFontMetricsInt(), false, null, 0);
            }
            this.F0.setText(spannableStringBuilder);
            this.F0.setSelection(i + charSequence.length());
        } catch (Exception e) {
            ed4.g(e, true);
        }
    }

    public final void y2(boolean z) {
        boolean z2;
        boolean z3;
        String str;
        TLRPC.TL_forumTopic tL_forumTopic;
        String str2;
        a77 a77Var;
        TLRPC.ReplyMarkup replyMarkup;
        TLRPC.ReplyMarkup replyMarkup2;
        wx1 wx1Var = this.F0;
        if (wx1Var != null) {
            CharSequence charSequence = this.e;
            boolean z4 = false;
            if (charSequence != null) {
                wx1Var.r(charSequence, z);
                wx1 wx1Var2 = this.F0;
                String str3 = this.f;
                du3 du3Var = wx1Var2.v0;
                if (du3Var != null) {
                    if (!xd6.a0 && z) {
                        z4 = true;
                    }
                    du3Var.t(str3, z4, true);
                    return;
                }
                return;
            }
            if (!this.A0 && !T0()) {
                SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder(" d ".concat(xd6.M0(2131746940, "PlainTextRestrictedHint")));
                spannableStringBuilder.setSpan(new gn2(R.drawable.msg_mini_lock3, 0), 1, 2, 0);
                this.F0.r(spannableStringBuilder, z);
                this.F0.setText((CharSequence) null);
                this.F0.setEnabled(false);
                this.F0.setInputType(1);
                return;
            }
            this.F0.setEnabled(true);
            int inputType = this.F0.getInputType();
            int i = this.a;
            if (inputType != i) {
                this.F0.setInputType(i);
            }
            K2();
            cv1 cv1Var = this.E3;
            boolean z5 = cv1Var != null && cv1Var.g4 == 8 && cv1Var.i4;
            long M1 = cv1Var != null ? cv1Var.getMessagesController().M1(cv1Var.a()) : 0L;
            if (M1 > 0) {
                M1 *= getMessagesCount();
            }
            int i2 = cv1Var != null ? cv1Var.g4 : -1;
            if (i2 == 9) {
                this.F0.setHintText(xd6.M0(2131742445, null));
                return;
            }
            if (i2 == 5) {
                if ("hello".equalsIgnoreCase(cv1Var.f4)) {
                    this.F0.setHintText(xd6.M0(2131752740, null));
                    return;
                }
                boolean equalsIgnoreCase = "away".equalsIgnoreCase(cv1Var.f4);
                wx1 wx1Var3 = this.F0;
                if (equalsIgnoreCase) {
                    wx1Var3.setHintText(xd6.M0(2131752809, null));
                    return;
                } else {
                    wx1Var3.setHintText(xd6.M0(2131752645, null));
                    return;
                }
            }
            gn2[] gn2VarArr = this.j7;
            if (z5) {
                this.F0.setHintText(M1 > 0 ? h3b.S0(xd6.a0(null, null, 2131744048, xd6.E((int) M1, ','), gn2VarArr)) : xd6.a0(null, null, 2131744049, new Object[0]));
                gn2 gn2Var = gn2VarArr[0];
                if (gn2Var != null) {
                    gn2Var.H = 0.9f;
                    return;
                }
                return;
            }
            if (this.Q2 != null) {
                this.F0.setHintText(xd6.M0(2131752679, null));
                return;
            }
            a77 a77Var2 = this.I3;
            if (a77Var2 != null && (replyMarkup2 = a77Var2.k.reply_markup) != null && !TextUtils.isEmpty(replyMarkup2.placeholder)) {
                this.F0.r(this.I3.k.reply_markup.placeholder, z);
                return;
            }
            if (this.O2 != null) {
                this.F0.setHintText(this.P2 ? xd6.M0(2131752534, null) : xd6.M0(2131743575, null));
                return;
            }
            if (M1 > 0) {
                this.F0.setHintText(h3b.Y0(false, xd6.a0(null, null, 2131743573, xd6.E((int) M1, ',')), gn2VarArr));
                gn2 gn2Var2 = gn2VarArr[0];
                if (gn2Var2 != null) {
                    gn2Var2.H = 0.9f;
                    return;
                }
                return;
            }
            if (this.Y0 && (a77Var = this.b3) != null && (replyMarkup = a77Var.k.reply_markup) != null && !TextUtils.isEmpty(replyMarkup.placeholder)) {
                this.F0.r(this.b3.k.reply_markup.placeholder, z);
                return;
            }
            if (cv1Var != null && cv1Var.T7()) {
                a77 a77Var3 = this.J3;
                if (a77Var3 != null && (tL_forumTopic = a77Var3.j1) != null && (str2 = tL_forumTopic.title) != null) {
                    this.F0.r(xd6.a0(null, null, 2131743572, str2), z);
                    return;
                }
                TLRPC.TL_forumTopic f = ef7.s1(this.R).h4.f(cv1Var.e.id, 1L);
                if (f == null || (str = f.title) == null) {
                    this.F0.r(xd6.M0(2131743575, null), z);
                    return;
                } else {
                    this.F0.r(xd6.a0(null, null, 2131743572, str), z);
                    return;
                }
            }
            if (ig3.y(this.F3)) {
                TLRPC.Chat M0 = ef7.s1(this.S.a).M0(Long.valueOf(-this.F3));
                TLRPC.ChatFull N0 = ef7.s1(this.S.a).N0(-this.F3);
                z3 = gd2.V(M0);
                z2 = !z3 && gd2.M(M0, N0, false) == (-this.F3);
            } else {
                z2 = false;
                z3 = false;
            }
            if (z2) {
                this.F0.setHintText(xd6.M0(2131745358, "SendAnonymously"));
                return;
            }
            TLRPC.User X1 = ef7.s1(this.S.a).X1(Long.valueOf(this.F3));
            if (X1 != null && X1.bot_forum_view && !X1.bot_forum_can_manage_topics && cv1Var != null && !cv1Var.x4) {
                this.F0.setHintText(xd6.M0(2131745353, null));
                return;
            }
            if (cv1Var != null && cv1Var.i8() && !cv1Var.x4) {
                boolean z6 = cv1Var.m4 != null && cv1Var.v4;
                wx1 wx1Var4 = this.F0;
                if (z6) {
                    wx1Var4.setHintText(xd6.M0(2131751962, null));
                    return;
                } else {
                    wx1Var4.setHintText(xd6.M0(2131745982, "Reply"));
                    return;
                }
            }
            if (!z3) {
                this.F0.setHintText(xd6.M0(2131743575, null));
                return;
            }
            boolean z7 = this.V2;
            wx1 wx1Var5 = this.F0;
            if (z7) {
                wx1Var5.r(xd6.M0(2131752249, "ChannelSilentBroadcast"), z);
            } else {
                wx1Var5.r(xd6.M0(2131752413, "ChannelBroadcast"), z);
            }
        }
    }

    public final boolean z() {
        ep0 ep0Var = this.m0;
        return ep0Var != null && ep0Var.w;
    }

    /* JADX WARN: Removed duplicated region for block: B:41:0x01f9  */
    /* JADX WARN: Removed duplicated region for block: B:43:0x0238  */
    /* JADX WARN: Removed duplicated region for block: B:46:0x023b  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void z0(FrameLayout frameLayout, Canvas canvas, float f, float f2, float f3, float f4) {
        jl0 jl0Var;
        l99 l99Var = this.i1;
        float trimProgress = (l99Var == null || !this.J1) ? 0.0f : l99Var.getTrimProgress();
        if (trimProgress <= 0.0f || this.i1.getVisibility() != 0) {
            return;
        }
        l99 l99Var2 = this.i1;
        if (l99Var2.S0 == null && f4 > f3) {
            l99Var2.getLocationInWindow(this.u5);
            float trimHandleX = this.i1.getTrimHandleX() + r10[0];
            float O = hl.O(6.0f);
            float O2 = hl.O(11.0f);
            float trimWindowTop = ((this.i1.getTrimWindowTop() + r10[1]) - hl.O(4.0f)) - O;
            wrc wrcVar = this.r1;
            jl0 jl0Var2 = null;
            orc orcVar = wrcVar != null ? wrcVar.L : null;
            float fieldBottomInWindow = orcVar != null ? orcVar.getFieldBottomInWindow() : Float.NaN;
            if (!Float.isNaN(fieldBottomInWindow) && trimWindowTop < hl.O(2.0f) + fieldBottomInWindow && trimWindowTop > fieldBottomInWindow - hl.O(40.0f)) {
                trimWindowTop = Math.min(hl.O(2.0f) + fieldBottomInWindow, (trimWindowTop + O) - hl.O(2.0f));
            }
            String trimBubbleText = this.i1.getTrimBubbleText();
            float M = hl.M(13.0f);
            TextPaint textPaint = this.o5;
            textPaint.setTextSize(M);
            textPaint.setTypeface(hl.o1("fonts/rmedium.ttf"));
            textPaint.setColor(-1);
            float measureText = textPaint.measureText(trimBubbleText);
            float O3 = hl.O(23.0f) + measureText;
            float O4 = hl.O(29.0f);
            float max = Math.max(hl.M(8.0f), Math.min((hl.q.x - hl.M(8.0f)) - O3, trimHandleX - (O3 / 2.0f)));
            RectF rectF = this.t5;
            rectF.set(max, trimWindowTop - O4, max + O3, trimWindowTop);
            float i = Utilities.i(trimHandleX, rectF.right - hl.M(16.0f), rectF.left + hl.M(16.0f));
            this.r5.rewind();
            float f5 = O4 / 2.0f;
            this.r5.addRoundRect(rectF, f5, f5, Path.Direction.CW);
            this.s5.rewind();
            float f6 = i - O2;
            this.s5.moveTo(f6, trimWindowTop - hl.O(2.0f));
            this.s5.lineTo(f6, trimWindowTop);
            float f7 = trimWindowTop + O;
            float f8 = trimWindowTop;
            this.s5.cubicTo(i - hl.O(6.5f), f8, i - hl.O(3.2f), f7, i, f7);
            Path path = this.s5;
            float O5 = hl.O(3.2f) + i;
            float O6 = hl.O(6.5f) + i;
            float f9 = i + O2;
            path.cubicTo(O5, f7, O6, f8, f9, f8);
            this.s5.lineTo(f9, f8 - hl.O(2.0f));
            this.s5.close();
            this.r5.op(this.s5, Path.Op.UNION);
            canvas.save();
            canvas.translate(-f, -f2);
            canvas.clipRect(-100000.0f, f3, 100000.0f, f4);
            float S1 = hl.S1(0.8f, 1.0f, trimProgress);
            canvas.scale(S1, S1, i, f7);
            canvas.translate(0.0f, (1.0f - trimProgress) * hl.M(6.0f));
            ll0 ll0Var = this.K1;
            if (ll0Var != null) {
                boolean z = frameLayout != this;
                jl0Var2 = z ? this.w5 : this.x5;
                if (jl0Var2 == null) {
                    jl0Var = ll0Var.c(frameLayout, this.y5, false);
                    jl0Var.s(0.0f);
                    jl0Var.X = 0.0f;
                    if (z) {
                        this.w5 = jl0Var;
                    } else {
                        this.x5 = jl0Var;
                    }
                    if (jl0Var != null) {
                        canvas.save();
                        canvas.clipPath(this.r5);
                        canvas.translate(f, f2);
                        jl0Var.setBounds((int) Math.floor(rectF.left - f), (int) Math.floor(rectF.top - f2), (int) Math.ceil(rectF.right - f), (int) Math.ceil(f7 - f2));
                        jl0Var.setAlpha((int) (trimProgress * 255.0f));
                        jl0Var.draw(canvas);
                        canvas.restore();
                    }
                    int p1 = xrb.p1((jl0Var == null ? 0.5f : 0.6f) * trimProgress, -16777216);
                    Paint paint = this.p5;
                    paint.setColor(p1);
                    canvas.drawPath(this.r5, paint);
                    Paint.Style style = Paint.Style.STROKE;
                    Paint paint2 = this.q5;
                    paint2.setStyle(style);
                    paint2.setStrokeWidth(hl.O(0.66f));
                    paint2.setColor(xrb.p1(0.16f * trimProgress, -1));
                    canvas.drawPath(this.r5, paint2);
                    textPaint.setAlpha((int) (trimProgress * 255.0f));
                    canvas.drawText(trimBubbleText, rectF.centerX() - (measureText / 2.0f), rectF.centerY() - ((textPaint.ascent() + textPaint.descent()) / 2.0f), textPaint);
                    canvas.restore();
                }
            }
            jl0Var = jl0Var2;
            if (jl0Var != null) {
            }
            int p12 = xrb.p1((jl0Var == null ? 0.5f : 0.6f) * trimProgress, -16777216);
            Paint paint3 = this.p5;
            paint3.setColor(p12);
            canvas.drawPath(this.r5, paint3);
            Paint.Style style2 = Paint.Style.STROKE;
            Paint paint22 = this.q5;
            paint22.setStyle(style2);
            paint22.setStrokeWidth(hl.O(0.66f));
            paint22.setColor(xrb.p1(0.16f * trimProgress, -1));
            canvas.drawPath(this.r5, paint22);
            textPaint.setAlpha((int) (trimProgress * 255.0f));
            canvas.drawText(trimBubbleText, rectF.centerX() - (measureText / 2.0f), rectF.centerY() - ((textPaint.ascent() + textPaint.descent()) / 2.0f), textPaint);
            canvas.restore();
        }
    }

    public final void z1() {
        a2(false, true, false, true);
        i2(0, 0, false, true);
        if (getEditField() != null && !TextUtils.isEmpty(getEditField().getText())) {
            getEditField().setText("");
        }
        this.u3 = false;
        cx1 cx1Var = this.c1;
        if (cx1Var != null) {
            cx1Var.setVisibility(0);
        }
        this.Z2 = true;
        Y0();
        F();
        Q0();
        l lVar = this.D2;
        if (lVar != null) {
            lVar.setVisibility(8);
        }
        RecordCircle recordCircle = this.C2;
        if (recordCircle != null) {
            recordCircle.i();
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final void z2(int i) {
        ImageView imageView;
        fx1 fx1Var;
        int M;
        fx1 fx1Var2;
        yw1 yw1Var;
        int M2;
        a aVar;
        this.l7 = i;
        if (this.F0 != null) {
            a77 a77Var = this.O2;
            if (a77Var == null || a77Var.o5()) {
                FrameLayout.LayoutParams layoutParams = (FrameLayout.LayoutParams) this.F0.getLayoutParams();
                int i2 = layoutParams.rightMargin;
                boolean z = this.k6;
                ex1 ex1Var = this.K0;
                if (z && this.T7) {
                    layoutParams.rightMargin = Math.max(0, ex1Var.l() - hl.M(44.0f)) + hl.M(this.m5 ? 50.0f : 2.0f);
                } else if ((i == 1 || i == 2) && !s0()) {
                    yw1 yw1Var2 = this.m2;
                    if (yw1Var2 == null || yw1Var2.getVisibility() != 0 || (fx1Var2 = this.y2) == null || fx1Var2.getVisibility() != 0 || (yw1Var = this.g2) == null || yw1Var.getVisibility() != 0) {
                        yw1 yw1Var3 = this.m2;
                        if ((yw1Var3 == null || yw1Var3.getVisibility() != 0) && (((imageView = this.x2) == null || imageView.getVisibility() != 0) && ((fx1Var = this.y2) == null || fx1Var.getTag() == null))) {
                            M = hl.M(50.0f);
                            layoutParams.rightMargin = M;
                        } else {
                            M = hl.M(98.0f);
                            layoutParams.rightMargin = M;
                        }
                    } else {
                        M = hl.M(146.0f);
                        layoutParams.rightMargin = M;
                    }
                    if (this.m5) {
                        layoutParams.rightMargin = hl.M(48.0f) + M;
                    }
                } else {
                    fx1 fx1Var3 = this.y2;
                    if (fx1Var3 == null || fx1Var3.getTag() == null) {
                        layoutParams.rightMargin = hl.M(2.0f);
                    } else {
                        layoutParams.rightMargin = hl.M(50.0f);
                    }
                }
                if (s0() || (k0() && this.u3)) {
                    wx1 wx1Var = this.F0;
                    View view = wx1Var == null ? null : (View) wx1Var.getParent();
                    if (view == null || view.getWidth() == 0 || (aVar = this.a1) == null || aVar.getWidth() == 0) {
                        M2 = hl.M(28.0f);
                    } else {
                        view.getLocationInWindow(new int[2]);
                        aVar.getLocationInWindow(new int[2]);
                        M2 = Math.max(hl.M(2.0f), Math.round((view.getWidth() + r6[0]) - ((((aVar.getWidth() / 2.0f) + (r3[0] - aVar.getTranslationX())) - hl.O(41.0f)) - hl.M(8.0f))));
                    }
                    layoutParams.rightMargin = M2;
                }
                layoutParams.rightMargin = Math.max(layoutParams.rightMargin, Math.max(0, ex1Var.l() - hl.M(44.0f)));
                ex1 ex1Var2 = this.u2;
                if (ex1Var2 != null && ex1Var2.getVisibility() == 0) {
                    layoutParams.rightMargin = Math.max(layoutParams.rightMargin, Math.max(0, this.u2.l() - hl.M(44.0f)));
                }
                if (i2 != layoutParams.rightMargin) {
                    this.F0.setLayoutParams(layoutParams);
                }
                uw1 uw1Var = this.f1;
                if (uw1Var != null) {
                    FrameLayout.LayoutParams layoutParams2 = (FrameLayout.LayoutParams) uw1Var.getLayoutParams();
                    layoutParams2.rightMargin = this.O2 == null ? b00.d(44.0f, ex1Var.l(), 0) : 0;
                    this.f1.setLayoutParams(layoutParams2);
                }
            }
        }
    }

    @Override // vib
    public lu3 getEditField() {
        return this.F0;
    }

    @Override // vib
    public cv1 getParentFragment() {
        return this.E3;
    }

    public void F0(Menu menu) {
    }

    public void Y0() {
    }

    public void f1(float f) {
    }

    @Override // d94
    public final void X(float f, int i) {
    }

    public void h1(int i, int i2) {
    }
}
