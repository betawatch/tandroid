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
import org.telegram.tgnet.tl.TL_agent;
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

/* compiled from: r8-map-id-1a46b3521d5945a76d6bd68a79ea490c1b2e54e2d391f8a8f1987de479b3e479 */
/* loaded from: classes2.dex */
public class ChatActivityEnterView extends FrameLayout implements kp7, qpa, m7b, yhb, v94, tqb {
    public static long e8;
    public static final /* synthetic */ int f8 = 0;
    public boolean A0;
    public float A1;
    public boolean A2;
    public int A3;
    public final Paint A4;
    public zy1 A5;
    public int A6;
    public int A7;
    public boolean B0;
    public int B1;
    public AnimatorSet B2;
    public boolean B3;
    public Drawable B4;
    public AnimatorSet B5;
    public boolean B6;
    public int B7;
    public final HashMap C0;
    public final SparseArray C1;
    public RecordCircle C2;
    public final int[] C3;
    public Drawable C4;
    public boolean C5;
    public boolean C6;
    public boolean C7;
    public boolean D0;
    public boolean D1;
    public l D2;
    public final Activity D3;
    public Drawable D4;
    public q49 D5;
    public ey1 D6;
    public boolean D7;
    public float E;
    public boolean E0;
    public boolean E1;
    public final by1 E2;
    public final zv1 E3;
    public Drawable E4;
    public q49 E5;
    public long E6;
    public pz E7;
    public float F;
    public ty1 F0;
    public long F1;
    public final Paint F2;
    public long F3;
    public Drawable F4;
    public ValueAnimator F5;
    public long F6;
    public bw5 F7;
    public float G;
    public final b02 G0;
    public r53 G1;
    public byte G2;
    public boolean G3;
    public final RectF G4;
    public float G5;
    public ei5 G6;
    public int G7;
    public float H;
    public int H0;
    public long H1;
    public ow1 H2;
    public byte H3;
    public final Rect H4;
    public float H5;
    public boolean H6;
    public int H7;
    public float I;
    public ix1 I0;
    public boolean I1;
    public int I2;
    public s67 I3;
    public final Rect I4;
    public long I5;
    public final int[] I6;
    public zj6 I7;
    public float J;
    public final f7a J0;
    public boolean J1;
    public qd9 J2;
    public s67 J3;
    public Drawable J4;
    public int J5;
    public final int[] J6;
    public long J7;
    public boolean K;
    public final cy1 K0;
    public lm0 K1;
    public Editable K2;
    public ov1 K3;
    public final wqb K4;
    public float K5;
    public final RectF K6;
    public float K7;
    public TLRPC.UserFull L;
    public int L0;
    public jm0 L1;
    public boolean L2;
    public s67 L3;
    public final boolean L4;
    public hya L5;
    public no3 L6;
    public final Paint L7;
    public ei5 M;
    public r87 M0;
    public jm0 M1;
    public boolean M2;
    public TLRPC.WebPage M3;
    public final ey1 M4;
    public float M5;
    public final RectF M6;
    public final LinearGradient M7;
    public ei5 N;
    public long N0;
    public final Paint N1;
    public boolean N2;
    public boolean N3;
    public final rx1 N4;
    public long N5;
    public drc N6;
    public final Matrix N7;
    public ei5 O;
    public oy1 O0;
    public float O1;
    public s67 O2;
    public xz1 O3;
    public final rx1 O4;
    public Bitmap O5;
    public final RectF O6;
    public final mn O7;
    public boolean P;
    public ActionBarPopupWindow$ActionBarPopupWindowLayout P0;
    public ValueAnimator P1;
    public boolean P2;
    public pz1 P3;
    public final rx1 P4;
    public float P5;
    public String P6;
    public final mn P7;
    public boolean Q;
    public final ImageView Q0;
    public final int[] Q1;
    public TL_account.TL_businessChatLink Q2;
    public TLRPC.TL_document Q3;
    public final rx1 Q4;
    public float Q5;
    public long Q6;
    public z5d Q7;
    public int R;
    public final ux1 R0;
    public final int[] R1;
    public sz1 R2;
    public String R3;
    public final rx1 R4;
    public float R5;
    public qw3 R6;
    public u02 R7;
    public k5 S;
    public final ImageView S0;
    public frc S1;
    public TLRPC.ChatFull S2;
    public s67 S3;
    public boolean S4;
    public float S5;
    public boolean S6;
    public final w94 S7;
    public boolean T;
    public wx1 T0;
    public boolean T1;
    public boolean T2;
    public qhc T3;
    public long T4;
    public float T5;
    public boolean T6;
    public final fn0 T7;
    public int U;
    public boolean U0;
    public float U1;
    public int U2;
    public boolean U3;
    public float U4;
    public float U5;
    public float U6;
    public final fn0 U7;
    public hb V;
    public mz1 V0;
    public ValueAnimator V1;
    public boolean V2;
    public boolean V3;
    public float V4;
    public float V5;
    public ValueAnimator V6;
    public final fn0 V7;
    public ix1 W;
    public AnimatorSet W0;
    public final kd W1;
    public boolean W2;
    public boolean W3;
    public float W4;
    public float W5;
    public byte W6;
    public float W7;
    public boolean X0;
    public long X1;
    public boolean X2;
    public s67 X3;
    public float X4;
    public boolean X5;
    public boolean X6;
    public float X7;
    public boolean Y0;
    public boolean Y1;
    public boolean Y2;
    public TL_keyboard.KeyboardButtonProto Y3;
    public float Y4;
    public final Paint Y5;
    public int Y6;
    public float Y7;
    public d02 Z0;
    public SlideTextView Z1;
    public boolean Z2;
    public boolean Z3;
    public float Z4;
    public boolean Z5;
    public final ow1 Z6;
    public final int[] Z7;
    public int a;
    public vj1 a0;
    public final a a1;
    public zz1 a2;
    public boolean a3;
    public boolean a4;
    public float a5;
    public final ow1 a6;
    public final ey1 a7;
    public final int[] a8;
    public boolean b;
    public boolean b0;
    public boolean b1;
    public final rpa b2;
    public s67 b3;
    public boolean b4;
    public float b5;
    public float b6;
    public ValueAnimator b7;
    public boolean b8;
    public a8 c;
    public NumberTextView c0;
    public final ay1 c1;
    public ViewGroup c2;
    public TLRPC.TL_replyKeyboardMarkup c3;
    public boolean c4;
    public float c5;
    public float c6;
    public boolean c7;
    public int c8;
    public LinearLayout d;
    public int d0;
    public boolean d1;
    public int d2;
    public int d3;
    public int d4;
    public float d5;
    public float d6;
    public q49 d7;
    public int d8;
    public CharSequence e;
    public int e0;
    public b6 e1;
    public final qrb e2;
    public boolean e3;
    public boolean e4;
    public float e5;
    public float e6;
    public final float[] e7;
    public String f;
    public j53 f0;
    public sx1 f1;
    public ViewPropertyAnimator f2;
    public PowerManager.WakeLock f3;
    public boolean f4;
    public float f5;
    public float f6;
    public final float[] f7;
    public Runnable g0;
    public sjc g1;
    public final wx1 g2;
    public AnimatorSet g3;
    public final ey1 g4;
    public boolean g5;
    public boolean g6;
    public final int[] g7;
    public float h;
    public boolean h0;
    public t49 h1;
    public final id h2;
    public AnimatorSet h3;
    public final gg0 h4;
    public long h5;
    public boolean h6;
    public boolean h7;
    public boolean i0;
    public m89 i1;
    public final ImageView i2;
    public AnimatorSet i3;
    public final qy1 i4;
    public boolean i5;
    public boolean i6;
    public ix1 i7;
    public String j0;
    public io3 j1;
    public final ImageView j2;
    public AnimatorSet j3;
    public final b j4;
    public boolean j5;
    public boolean j6;
    public uc j7;
    public String k0;
    public boolean k1;
    public float k2;
    public byte k3;
    public final e k4;
    public int k5;
    public boolean k6;
    public boolean k7;
    public dw1 l0;
    public boolean l1;
    public ImageView l2;
    public boolean l3;
    public final Paint l4;
    public long l5;
    public final Paint l6;
    public final ow1 l7;
    public eq0 m0;
    public boolean m1;
    public wx1 m2;
    public int m3;
    public boolean m4;
    public boolean m5;
    public float m6;
    public final mn m7;
    public float n;
    public ry1 n0;
    public boolean n1;
    public final sx1 n2;
    public int n3;
    public boolean n4;
    public ValueAnimator n5;
    public final Rect n6;
    public final mn n7;
    public dq0 o0;
    public boolean o1;
    public final sx1 o2;
    public boolean o3;
    public boolean o4;
    public final TextPaint o5;
    public boolean o6;
    public final dc o7;
    public boolean p0;
    public Drawable p1;
    public final sx1 p2;
    public int p3;
    public boolean p4;
    public final Paint p5;
    public final ow1 p6;
    public boolean p7;
    public vaa q0;
    public final ow1 q1;
    public final ImageView q2;
    public final boolean q3;
    public AnimatorSet q4;
    public final Paint q5;
    public a8 q6;
    public boolean q7;
    public float r;
    public jy1 r0;
    public wqc r1;
    public rm9 r2;
    public long r3;
    public float r4;
    private final Path r5;
    public ArrayList r6;
    public final do2[] r7;
    public float s;
    public ow1 s0;
    public boolean s1;
    public boolean s2;
    public float s3;
    public int s4;
    private final Path s5;
    public boolean s6;
    public long s7;
    public int t0;
    public boolean t1;
    public TL_iv.RichMessage t2;
    public float t3;
    public boolean t4;
    public final RectF t5;
    public View t6;
    public byte t7;
    public int u0;
    public float u1;
    public cy1 u2;
    public boolean u3;
    public AnimatedArrowDrawable u4;
    public final int[] u5;
    public boolean u6;
    public byte u7;
    public ow1 v0;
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
    public jz1 w2;
    public boolean w3;
    public boolean w4;
    public jm0 w5;
    public boolean w6;
    public long w7;
    public Runnable x;
    public float x0;
    public boolean x1;
    public final ImageView x2;
    public boolean x3;
    public boolean x4;
    public jm0 x5;
    public rx4 x6;
    public Paint x7;
    public float y;
    public boolean y0;
    public float y1;
    public dy1 y2;
    public boolean y3;
    public final g y4;
    public final jh5 y5;
    public ed y6;
    public Paint y7;
    public boolean z0;
    public float z1;
    public wx1 z2;
    public boolean z3;
    public final qo z4;
    public boolean z5;
    public zo3 z6;
    public boolean z7;

    /* compiled from: r8-map-id-1a46b3521d5945a76d6bd68a79ea490c1b2e54e2d391f8a8f1987de479b3e479 */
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
        public final gl0 h;
        public float h0;
        public float i0;
        public final gl0 n;
        public final float r;
        public final float s;
        public final RectF w;
        public boolean x;
        public final m y;

        public RecordCircle(Context context) {
            super(context);
            gl0 gl0Var = new gl0(11, 360928);
            this.h = gl0Var;
            gl0 gl0Var2 = new gl0(12, 360928);
            this.n = gl0Var2;
            this.r = hm.N(41.0f);
            this.s = hm.L(30.0f);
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
            lkc.l(this, mVar);
            gl0Var.a = hm.L(47.0f);
            gl0Var.b = hm.L(55.0f);
            gl0Var.b();
            gl0Var2.a = hm.L(47.0f);
            gl0Var2.b = hm.L(55.0f);
            gl0Var2.b();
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
            return i < 0.5f ? yqb.C(i, 4.0f, i, i) : 1.0f - (((float) Math.pow((i * (-2.0f)) + 2.0f, 3.0d)) / 2.0f);
        }

        public static float g(float f) {
            float i = 1.0f - Utilities.i(f, 1.0f, 0.0f);
            return bq1.v(i, i, i, 1.0f);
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
            wqb wqbVar = chatActivityEnterView.K4;
            if (chatActivityEnterView.D4 != null) {
                return;
            }
            Drawable mutate = getResources().getDrawable(R.drawable.input_mic_pressed).mutate();
            chatActivityEnterView.D4 = mutate;
            int i = brb.Tf;
            PorterDuff.Mode mode = PorterDuff.Mode.MULTIPLY;
            asb.x(this, mutate, i, wqbVar, mode);
            Drawable mutate2 = getResources().getDrawable(R.drawable.input_video_pressed).mutate();
            chatActivityEnterView.E4 = mutate2;
            asb.x(this, mutate2, i, wqbVar, mode);
            Drawable mutate3 = getResources().getDrawable(R.drawable.send_plane_24).mutate();
            chatActivityEnterView.F4 = mutate3;
            asb.x(this, mutate3, i, wqbVar, mode);
            Drawable mutate4 = getResources().getDrawable(R.drawable.input_mic).mutate();
            chatActivityEnterView.B4 = mutate4;
            int i2 = brb.Nl;
            asb.x(this, mutate4, i2, wqbVar, mode);
            Drawable mutate5 = getResources().getDrawable(R.drawable.input_video).mutate();
            chatActivityEnterView.C4 = mutate5;
            asb.x(this, mutate5, i2, wqbVar, mode);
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
                        drawable.setAlpha(op7.d4);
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
            float min = Math.min(measuredHeight - y, hm.L(32.0f));
            float f16 = (y + measuredHeight) / 2.0f;
            float N = hm.N(19.0f);
            float[] fArr = this.a0;
            boolean I0 = chatActivityEnterView.I0(fArr);
            int[] iArr5 = this.V;
            if (I0) {
                getLocationInWindow(iArr5);
                f4 = fArr[0] - iArr5[0];
                float f17 = fArr[1] - iArr5[1];
                N = fArr[2];
                f5 = f17;
                z = true;
            } else {
                if (aVar == null || aVar.getWidth() <= 0) {
                    f4 = f;
                    f5 = f2;
                } else {
                    getLocationInWindow(iArr5);
                    aVar.getLocationInWindow(this.W);
                    f4 = ((aVar.getWidth() + (r9[0] - iArr5[0])) - hm.N(3.0f)) - N;
                    f5 = ((aVar.getHeight() + (r9[1] - iArr5[1])) - hm.N(3.0f)) - N;
                }
                z = false;
            }
            float f18 = f(f13 / 0.62f);
            float f19 = f13 - 0.5f;
            float max = 0.56f * Math.max(0.0f, f19);
            float k = k(max, 5.2f);
            float k2 = k(max - 0.02f, 4.4f);
            float f20 = ((0.07f * k * (1.0f - f(f19 / 0.32f))) + 1.0f) * hm.R1(f3, N, f18);
            float R1 = hm.R1(f, f4, f18);
            float R12 = hm.R1(f2, f5, f18);
            float g = g(f13 / 0.58f);
            float f21 = f13 / 0.5f;
            float B = yqb.B(k2, 0.09f, 1.0f, hm.R1(Math.min(min, f20 * 1.1f) * 0.8f, min, g(f21)));
            float L = hm.L(16.0f);
            if (f13 < 0.5f) {
                f6 = B;
                cos = hm.R1(R1 - (f20 * 0.35f), x2 - L, g(f21));
            } else {
                f6 = B;
                cos = x2 - (L * ((float) (Math.cos(((max * 3.141592653589793d) * 2.0d) * 2.6d) * Math.exp((-max) * 13.0f))));
            }
            float R13 = hm.R1((R1 - (f20 * 0.35f)) - f6, x, f((f13 - 0.16f) / 0.6f)) - (hm.L(5.0f) * k2);
            float R14 = hm.R1(R12, f16, g);
            float min2 = Math.min(R13, cos - f6);
            float f22 = f6 / 2.0f;
            RectF rectF = this.U;
            rectF.set(min2, R14 - f22, cos, R14 + f22);
            int f23 = co2.f(f((f13 - 0.6f) / 0.4f), chatActivityEnterView.J0(brb.Uf), chatActivityEnterView.J0(brb.Pe));
            Paint paint3 = this.T;
            paint3.setColor(f23);
            paint3.setAlpha((int) (this.E * 1.0f));
            this.S.rewind();
            Path path = this.S;
            Path.Direction direction = Path.Direction.CW;
            path.addCircle(R1, R12, f20, direction);
            float f24 = cos - f22;
            if (f13 < 0.5f) {
                paint = paint3;
                float max2 = Math.max(hm.N(0.6f), 0.85f * f22 * ((float) Math.pow(1.0d - Math.pow(f21, 1.4d), 1.2d)));
                Path path2 = this.S;
                float f25 = R1 - f24;
                if (f25 <= 0.0f) {
                    iArr = iArr3;
                    iArr2 = iArr4;
                    f7 = R1;
                    f8 = R12;
                } else {
                    double i = (Utilities.i(1.0f - (((f25 - f22) - f20) / (f22 + f20)), 1.0f, 0.15f) * 45.0f) + 25.0f;
                    float radians = (float) Math.toRadians(i);
                    float radians2 = (float) Math.toRadians(i);
                    double d = radians;
                    float cos2 = (((float) Math.cos(d)) * f22) + f24;
                    float sin = R14 - (((float) Math.sin(d)) * f22);
                    f8 = R12;
                    float sin2 = (((float) Math.sin(d)) * f22) + R14;
                    double d2 = radians2;
                    float cos3 = R1 - (((float) Math.cos(d2)) * f20);
                    iArr2 = iArr4;
                    float sin3 = f8 - (((float) Math.sin(d2)) * f20);
                    f7 = R1;
                    float sin4 = (((float) Math.sin(d2)) * f20) + f8;
                    float f26 = (cos2 + cos3) / 2.0f;
                    float f27 = (R14 + f8) / 2.0f;
                    path2.moveTo(cos2, sin);
                    float f28 = f27 - max2;
                    iArr = iArr3;
                    path2.cubicTo(hm.R1(cos2, f26, 0.55f), hm.R1(sin, f28, 0.9f), hm.R1(f26, cos2, 0.3f), f28, f26, f28);
                    path2.cubicTo(hm.R1(f26, cos3, 0.3f), f28, hm.R1(cos3, f26, 0.55f), hm.R1(sin3, f28, 0.9f), cos3, sin3);
                    path2.lineTo(cos3, sin4);
                    float f29 = f27 + max2;
                    path2.cubicTo(hm.R1(cos3, f26, 0.55f), hm.R1(sin4, f29, 0.9f), hm.R1(f26, cos3, 0.3f), f29, f26, f29);
                    path2.cubicTo(hm.R1(f26, cos2, 0.3f), f29, hm.R1(cos2, f26, 0.55f), hm.R1(sin2, f29, 0.9f), cos2, sin2);
                    path2.close();
                }
            } else {
                iArr = iArr3;
                iArr2 = iArr4;
                f7 = R1;
                f8 = R12;
                paint = paint3;
            }
            boolean z2 = f13 >= 0.5f;
            RectF rectF2 = this.w;
            if (z2) {
                getLocationInWindow(iArr2);
                chatActivityEnterView.i1.getLocationInWindow(iArr);
                rectF2.set(rectF);
                rectF2.offset(r2[0] - r9[0], r2[1] - r9[1]);
                m89 m89Var = chatActivityEnterView.i1;
                float g2 = (g(f19 / 0.5f) * 0.65f) + 0.35f;
                m89Var.Q.set(rectF2);
                m89Var.R = g2;
                m89Var.invalidate();
            } else {
                this.S.addRoundRect(rectF, f22, f22, direction);
                m89 m89Var2 = chatActivityEnterView.i1;
                m89Var2.Q.set(rectF);
                m89Var2.R = -1.0f;
                m89Var2.invalidate();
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
                    centerX = hm.R1(centerX, f33, f12);
                    f32 = hm.R1(f32, f34, f12);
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
                m89 m89Var3 = chatActivityEnterView.i1;
                m89Var3.Q.set(rectF2);
                m89Var3.R = f11;
                m89Var3.invalidate();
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
            chatActivityEnterView.Z0();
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
            int i = brb.Uf;
            paint.setColor(chatActivityEnterView.J0(i));
            this.h.d.setColor(co2.p(chatActivityEnterView.J0(i), 38));
            this.n.d.setColor(co2.p(chatActivityEnterView.J0(i), 76));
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
            float L;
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
            db2 G0;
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
            m89 m89Var;
            m89 m89Var2;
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
                int i5 = ChatActivityEnterView.f8;
                Paint paint4 = chatActivityEnterView.Y5;
                if (chatActivityEnterView.X5) {
                    if (chatActivityEnterView.O5 != null) {
                        float currentAnimationTimeMillis = (chatActivityEnterView.M5 != 0.0f ? AnimationUtils.currentAnimationTimeMillis() - chatActivityEnterView.N5 : chatActivityEnterView.T5) / 1000.0f;
                        float i6 = Utilities.i((currentAnimationTimeMillis - 0.04f) / (chatActivityEnterView.M5 != 0.0f ? 0.12f : 0.2f), 1.0f, 0.0f);
                        float R1 = hm.R1(chatActivityEnterView.R5, chatActivityEnterView.S5, i6);
                        if (i6 < 1.0f) {
                            canvas.save();
                            canvas.translate(Math.min(currentAnimationTimeMillis, 0.09f) * chatActivityEnterView.M5, 0.0f);
                            canvas.clipRect(R1, chatActivityEnterView.Q5, chatActivityEnterView.P5 + chatActivityEnterView.O5.getWidth(), chatActivityEnterView.Q5 + chatActivityEnterView.O5.getHeight());
                            paint4.setAlpha((int) ((1.0f - ChatActivityEnterView.Z2(0.015f, 0.09f, currentAnimationTimeMillis)) * 255.0f));
                            canvas.drawBitmap(chatActivityEnterView.O5, chatActivityEnterView.P5, chatActivityEnterView.Q5, paint4);
                            canvas.restore();
                        }
                    }
                    hya hyaVar = chatActivityEnterView.L5;
                    if (hyaVar != null && hyaVar.b(canvas, 1.0f)) {
                        invalidate();
                    }
                }
                this.d = System.currentTimeMillis();
                return;
            }
            int measuredWidth = getMeasuredWidth() - hm.M(26.0f);
            int L2 = (int) (hm.L(170.0f) + 0.0f);
            this.K = chatActivityEnterView.k5 + measuredWidth;
            float f31 = L2;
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
            float interpolation = chatActivityEnterView.i5 ? r53.g.getInterpolation(1.0f - chatActivityEnterView.X4) * 0.7f : (chatActivityEnterView.X4 * 0.3f) + 0.7f;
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
                        f30 = bq1.f(f42, 0.38f, 0.25f, 0.0f);
                    }
                    this.e = Math.max(f28, ((chatActivityEnterView.d5 - 0.38f) - f29) / 0.37f);
                    r53 r53Var = r53.j;
                    float interpolation2 = r53Var.getInterpolation(f43);
                    float interpolation3 = r53Var.getInterpolation(f30);
                    this.e = r53Var.getInterpolation(this.e);
                    float L3 = hm.L(8.0f);
                    float A2 = te4.A(1.0f, interpolation3, ((hm.L(16.0f) * interpolation2) + f40) - L3, L3);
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
                            float L4 = hm.L(19.0f);
                            if (chatActivityEnterView.I0(fArr2)) {
                                L4 = fArr2[i];
                            }
                            f11 = f5;
                            f4 = hm.R1(f4, L4, chatActivityEnterView.U6);
                            if (this.e <= 0.0f) {
                                f12 = f40;
                                paint3.setColor(co2.f(this.e, chatActivityEnterView.J0(brb.Uf), chatActivityEnterView.J0(brb.bg)));
                            } else {
                                f12 = f40;
                                paint3.setColor(chatActivityEnterView.J0(brb.Uf));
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
                                rect2.set(i2 - hm.L(12.0f), L2 - hm.L(12.0f), hm.L(12.0f) + i2, hm.L(12.0f) + L2);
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
                                rect2.set(bq1.A(i7, i2, drawable), bq1.y(i7, L2, drawable), bq1.w(i7, i2, drawable), bq1.i(i7, L2, drawable));
                                if (drawable8 != null) {
                                    drawable8.setBounds(bq1.A(i7, i2, drawable8), bq1.y(i7, L2, drawable8), bq1.w(i7, i2, drawable8), bq1.i(i7, L2, drawable8));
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
                            e = ga6.e(360928);
                            gl0 gl0Var = this.n;
                            gl0 gl0Var2 = this.h;
                            if (e) {
                                c = 1;
                            } else {
                                gl0Var2.a = hm.L(47.0f);
                                c = 1;
                                gl0Var2.b = (hm.L(15.0f) * 0.6f) + hm.L(47.0f);
                                gl0Var.a = hm.L(50.0f);
                                gl0Var.b = (hm.L(f15) * 0.6f) + hm.L(50.0f);
                                gl0Var.f(currentTimeMillis);
                                gl0Var.e(gl0Var.t, 1.01f);
                                gl0Var2.f(currentTimeMillis);
                                gl0Var2.e(gl0Var2.t, 1.02f);
                            }
                            this.d = System.currentTimeMillis();
                            float f49 = chatActivityEnterView.X4;
                            float f50 = f49 <= 0.7f ? 1.0f : f49 / 0.7f;
                            if (chatActivityEnterView.E1) {
                                float f51 = chatActivityEnterView.a5;
                                if (f51 > 0.0f) {
                                    f18 = 1.0f;
                                    f19 = 1.0f - r53.g.getInterpolation(Math.min(1.0f, f51));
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
                                    c2 = (Build.VERSION.SDK_INT >= 33 || (lVar = chatActivityEnterView.D2) == null || !lVar.E0 || !brb.I.o() || hm.B(chatActivityEnterView.J0(brb.d6)) >= 0.5f || (!chatActivityEnterView.u3 && chatActivityEnterView.a5 == 0.0f && chatActivityEnterView.d5 == 0.0f && !chatActivityEnterView.i5)) ? (char) 0 : c;
                                    int i8 = ChatActivityEnterView.f8;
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
                                            drc drcVar = chatActivityEnterView.N6;
                                            if (drcVar == null) {
                                                drcVar = new drc();
                                                chatActivityEnterView.N6 = drcVar;
                                            }
                                            if (G0.h == null) {
                                                G0.h = new h11((Object) chatActivityEnterView, (Object) G0, (byte) 20);
                                            }
                                            drcVar.e = uptimeMillis;
                                            drcVar.c = 0.0f;
                                            drcVar.d = uptimeMillis;
                                            for (int i9 = 0; i9 < 160; i9++) {
                                                drcVar.o[i9] = false;
                                            }
                                            drcVar.u = 0L;
                                            drcVar.p = 0.0f;
                                        }
                                        float min = Math.min(50.0f, Math.max(0.0f, uptimeMillis - this.f0));
                                        io3 io3Var = chatActivityEnterView.j1;
                                        if (io3Var == null || !io3Var.q() || chatActivityEnterView.E1) {
                                            f24 = f50;
                                        } else {
                                            f24 = f50;
                                            this.h0 = bq1.x(min, f16, this.h0, 0.0f);
                                        }
                                        float c4 = c(f22) * r53.g.getInterpolation(c((uptimeMillis - this.g0) / 200.0f)) * this.h0;
                                        if (c4 > 0.0f || this.e0 > 0.0f) {
                                            G0.invalidate();
                                        }
                                        this.e0 = c4;
                                        this.f0 = uptimeMillis;
                                    }
                                    if (ga6.e(360928) && f14 != 1.0f && ((f17 < 0.4f || (chatActivityEnterView.E1 && f20 > 0.01f)) && f24 > 0.0f && !chatActivityEnterView.i5)) {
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
                                        A = te4.A(!z2 ? 1.0f : 0.0f, f55, 0.18f, f55);
                                        this.Q = A;
                                        if (Math.abs((!z2 ? 1.0f : 0.0f) - A) > 0.01f) {
                                            invalidate();
                                        }
                                        if (!this.N && this.Q < 0.99f) {
                                            float interpolation4 = (1.0f - this.Q) * r53.g.getInterpolation(this.I);
                                            canvas.save();
                                            float z3 = yqb.z(gl0Var.t, 1.4f, 0.878f, f20 * chatActivityEnterView.V4 * f21 * f24 * interpolation4);
                                            canvas.scale(z3, z3, i3 + chatActivityEnterView.k5, f31);
                                            gl0Var.a(i3 + chatActivityEnterView.k5, f31, canvas, gl0Var.d);
                                            canvas.restore();
                                            float f56 = ((gl0Var2.t * 1.4f) + 0.926f) * f20 * chatActivityEnterView.V4 * f21 * f24 * interpolation4;
                                            canvas.save();
                                            canvas.scale(f56, f56, i3 + chatActivityEnterView.k5, f31);
                                            gl0Var2.a(i3 + chatActivityEnterView.k5, f31, canvas, gl0Var2.d);
                                            canvas.restore();
                                        }
                                    }
                                    float max = (chatActivityEnterView.i5 || chatActivityEnterView.X4 >= 1.0f) ? f13 : Math.max(f13, hm.L(19.0f));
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
                                            char c5 = (f57 == 0.0f || !chatActivityEnterView.J1 || chatActivityEnterView.d1 || (m89Var2 = chatActivityEnterView.i1) == null || m89Var2.S) ? (char) 0 : c;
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
                                                } else if (chatActivityEnterView.d1 || this.e <= 0.0f || (m89Var = chatActivityEnterView.i1) == null || (chatActivityEnterView.J1 && m89Var.S)) {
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
                                                    for (View view = (View) m89Var.getParent(); view != getParent(); view = (View) view.getParent()) {
                                                        i11 = (int) (view.getY() + i11);
                                                        i10 = (int) (view.getX() + i10);
                                                    }
                                                    float f64 = i11;
                                                    float y = (m89Var.getY() + f64) - getY();
                                                    float y2 = ((m89Var.getY() + m89Var.getMeasuredHeight()) + f64) - getY();
                                                    float f65 = i10;
                                                    float x = (((m89Var.getX() + m89Var.getMeasuredWidth()) + f65) - getX()) - chatActivityEnterView.J;
                                                    float x2 = ((m89Var.getX() + f65) - getX()) + chatActivityEnterView.J;
                                                    rect = rect2;
                                                    if (!chatActivityEnterView.d1) {
                                                        m89Var.getMeasuredHeight();
                                                    }
                                                    float R12 = hm.R1(f60, y, this.e);
                                                    float R13 = hm.R1(f59, y2, this.e);
                                                    float R14 = hm.R1(f63, x2, this.e);
                                                    float R15 = hm.R1(f62, x, this.e);
                                                    RectF rectF = this.w;
                                                    rectF.set(R14, R12, R15, R13);
                                                    if (chatActivityEnterView.J1) {
                                                        getLocationInWindow(iArr2);
                                                        chatActivityEnterView.i1.getLocationInWindow(iArr);
                                                        rectF.offset(r2[0] - r4[0], r2[c] - r4[c]);
                                                        m89 m89Var3 = chatActivityEnterView.i1;
                                                        float f66 = this.e;
                                                        m89Var3.Q.set(rectF);
                                                        m89Var3.R = f66;
                                                        m89Var3.invalidate();
                                                    } else {
                                                        chatActivityEnterView.i1.a(canvas, rectF, this.e);
                                                    }
                                                }
                                                if (c3 != 0) {
                                                    canvas.save();
                                                    float f67 = f27 - f17;
                                                    canvas.translate(chatActivityEnterView.k5, 0.0f);
                                                    this.d0 = c((max - hm.L(19.0f)) / Math.max(f27, f2 - hm.L(19.0f)));
                                                    int z4 = (int) te4.z(f27, f14, f67, 255.0f);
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
                                                            int round = Math.round(hm.R1(f70, f68, f72));
                                                            int round2 = Math.round(hm.R1(f71, f69, f72));
                                                            drawable5.setBounds(round, round2, intrinsicWidth + round, intrinsicHeight + round2);
                                                            this.d0 = f26;
                                                            z4 = (int) (f67 * 255.0f);
                                                        }
                                                    }
                                                    float f73 = this.Q;
                                                    if (f73 <= 0.01f || chatActivityEnterView.d5 != 0.0f) {
                                                        i4 = i3;
                                                        drawable3 = drawable6;
                                                        Drawable drawable12 = drawable5;
                                                        int i12 = z4;
                                                        drawable4 = drawable12;
                                                        d(canvas, drawable4, drawable3, this.f, i12);
                                                    } else {
                                                        float f74 = z4;
                                                        int i13 = (int) ((1.0f - f73) * f74);
                                                        Drawable drawable13 = drawable5;
                                                        drawable3 = drawable6;
                                                        d(canvas, drawable13, drawable3, this.f, i13);
                                                        float R16 = hm.R1(0.6f, 1.0f, this.Q) * hm.N(6.5f);
                                                        Paint paint5 = this.R;
                                                        paint5.setColor(-1);
                                                        paint5.setAlpha((int) (f74 * this.Q));
                                                        RectF rectF2 = hm.P;
                                                        i4 = i3;
                                                        float f75 = i4;
                                                        rectF2.set(f75 - R16, f25 - R16, f75 + R16, R16 + f25);
                                                        canvas.drawRoundRect(rectF2, hm.N(3.0f), hm.N(3.0f), paint5);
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
                                                    this.d0 = c((max - hm.L(19.0f)) / Math.max(1.0f, f2 - hm.L(19.0f)));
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
                            int i82 = ChatActivityEnterView.f8;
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
                            if (ga6.e(360928)) {
                                if (this.J) {
                                }
                                float f552 = this.Q;
                                z2 = chatActivityEnterView.t1;
                                A = te4.A(!z2 ? 1.0f : 0.0f, f552, 0.18f, f552);
                                this.Q = A;
                                if (Math.abs((!z2 ? 1.0f : 0.0f) - A) > 0.01f) {
                                }
                                if (!this.N) {
                                    float interpolation42 = (1.0f - this.Q) * r53.g.getInterpolation(this.I);
                                    canvas.save();
                                    float z32 = yqb.z(gl0Var.t, 1.4f, 0.878f, f20 * chatActivityEnterView.V4 * f21 * f24 * interpolation42);
                                    canvas.scale(z32, z32, i3 + chatActivityEnterView.k5, f31);
                                    gl0Var.a(i3 + chatActivityEnterView.k5, f31, canvas, gl0Var.d);
                                    canvas.restore();
                                    float f562 = ((gl0Var2.t * 1.4f) + 0.926f) * f20 * chatActivityEnterView.V4 * f21 * f24 * interpolation42;
                                    canvas.save();
                                    canvas.scale(f562, f562, i3 + chatActivityEnterView.k5, f31);
                                    gl0Var2.a(i3 + chatActivityEnterView.k5, f31, canvas, gl0Var2.d);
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
                    e = ga6.e(360928);
                    gl0 gl0Var3 = this.n;
                    gl0 gl0Var22 = this.h;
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
                    int i822 = ChatActivityEnterView.f8;
                    G0 = chatActivityEnterView.G0();
                    i3 = i2;
                    if (c2 != 0) {
                    }
                    f24 = f50;
                    if (this.e0 > 0.0f) {
                    }
                    this.e0 = 0.0f;
                    this.g0 = 0L;
                    if (ga6.e(360928)) {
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
                        f77 = bq1.f(f77, 0.6f, 0.4f, 0.0f);
                    }
                    r53 r53Var2 = r53.j;
                    f5 = r53Var2.getInterpolation(f78);
                    float interpolation5 = r53Var2.getInterpolation(f77);
                    if (!chatActivityEnterView.k0()) {
                        L = (hm.L(16.0f) * f5) + f40;
                    } else if (chatActivityEnterView.U6 > f8) {
                        float L5 = hm.L(19.0f);
                        if (chatActivityEnterView.I0(fArr2)) {
                            L5 = fArr2[i];
                        }
                        L = hm.R1(f40, L5, chatActivityEnterView.U6);
                    } else {
                        L = f40;
                    }
                    f4 = L * (1.0f - interpolation5);
                    if (ga6.e(360928)) {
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
                e = ga6.e(360928);
                gl0 gl0Var32 = this.n;
                gl0 gl0Var222 = this.h;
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
                int i8222 = ChatActivityEnterView.f8;
                G0 = chatActivityEnterView.G0();
                i3 = i2;
                if (c2 != 0) {
                }
                f24 = f50;
                if (this.e0 > 0.0f) {
                }
                this.e0 = 0.0f;
                this.g0 = 0L;
                if (ga6.e(360928)) {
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
            e = ga6.e(360928);
            gl0 gl0Var322 = this.n;
            gl0 gl0Var2222 = this.h;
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
            int i82222 = ChatActivityEnterView.f8;
            G0 = chatActivityEnterView.G0();
            i3 = i2;
            if (c2 != 0) {
            }
            f24 = f50;
            if (this.e0 > 0.0f) {
            }
            this.e0 = 0.0f;
            this.g0 = 0L;
            if (ga6.e(360928)) {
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
            super.onMeasure(i, View.MeasureSpec.makeMeasureSpec(hm.L(194.0f), TLObject.FLAG_30));
            float measuredWidth = getMeasuredWidth() * 0.35f;
            if (measuredWidth > hm.L(140.0f)) {
                measuredWidth = hm.L(140.0f);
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

    /* JADX INFO: Access modifiers changed from: package-private */
    /* JADX INFO: Access modifiers changed from: private */
    /* compiled from: r8-map-id-1a46b3521d5945a76d6bd68a79ea490c1b2e54e2d391f8a8f1987de479b3e479 */
    public class SlideTextView extends View {
        public StaticLayout E;
        public StaticLayout F;
        public boolean G;
        public boolean H;
        public final Rect I;
        public hg0 J;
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
            boolean z = hm.q.x <= hm.L(320.0f);
            this.L = z;
            TextPaint textPaint = new TextPaint(1);
            this.a = textPaint;
            textPaint.setTextSize(hm.L(z ? 13.0f : 15.0f));
            TextPaint textPaint2 = new TextPaint(1);
            this.b = textPaint2;
            mk9.p(textPaint2, hm.L(15.0f));
            int i = brb.Nl;
            int i2 = ChatActivityEnterView.f8;
            paint.setColor(ChatActivityEnterView.this.J0(i));
            paint.setStyle(Paint.Style.STROKE);
            paint.setStrokeWidth(hm.N(z ? 1.0f : 1.6f));
            paint.setStrokeCap(Paint.Cap.ROUND);
            paint.setStrokeJoin(Paint.Join.ROUND);
            String M0 = nd6.M0(2131745009, null);
            this.d = M0;
            String M02 = nd6.M0(2131752538, "Cancel");
            this.e = M02;
            this.x = M0.toLowerCase().indexOf(M02.toLowerCase());
            b();
        }

        public final void a() {
            this.r = 1.0f;
        }

        public final void b() {
            int i = brb.eg;
            int i2 = ChatActivityEnterView.f8;
            ChatActivityEnterView chatActivityEnterView = ChatActivityEnterView.this;
            int J0 = chatActivityEnterView.J0(i);
            TextPaint textPaint = this.a;
            textPaint.setColor(J0);
            int i3 = brb.dg;
            int J02 = chatActivityEnterView.J0(i3);
            this.b.setColor(J02);
            textPaint.getAlpha();
            this.s = r4.getAlpha();
            hg0 h0 = brb.h0(hm.L(60.0f), 0, co2.p(chatActivityEnterView.J0(i3), 26));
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
            hg0 hg0Var = this.J;
            if (hg0Var != null) {
                hg0Var.jumpToCurrentState();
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
            float L;
            int i2;
            float f7;
            int i3;
            l lVar;
            if (this.E == null || (staticLayout = this.F) == null) {
                return;
            }
            ChatActivityEnterView chatActivityEnterView = ChatActivityEnterView.this;
            if (chatActivityEnterView.C2 != null) {
                int L2 = hm.L(16.0f) + staticLayout.getWidth();
                int J0 = (hm.B(chatActivityEnterView.J0(brb.d6)) >= 0.5f || (lVar = chatActivityEnterView.D2) == null) ? chatActivityEnterView.J0(brb.eg) : lVar.s.getColor();
                TextPaint textPaint = this.a;
                textPaint.setColor(J0);
                textPaint.setAlpha((int) ((1.0f - this.n) * Color.alpha(J0) * this.r));
                this.b.setAlpha((int) (this.s * this.n));
                int color = textPaint.getColor();
                Paint paint = this.c;
                paint.setColor(color);
                boolean z = this.L;
                if (z) {
                    this.w = hm.L(16.0f);
                } else {
                    System.currentTimeMillis();
                    System.currentTimeMillis();
                    if (this.n == 0.0f && this.r > 0.8f) {
                        float currentTimeMillis = (System.currentTimeMillis() % 2000) / 2000.0f;
                        this.w = (-hm.L(6.0f)) * (currentTimeMillis < 0.5f ? (currentTimeMillis * 4.0f) - 1.0f : 3.0f - (currentTimeMillis * 4.0f));
                    }
                }
                int i4 = this.x;
                boolean z2 = i4 >= 0;
                int L3 = hm.L(5.0f) + ((int) ((getMeasuredWidth() - this.f) / 2.0f));
                int measuredWidth = (int) ((getMeasuredWidth() - this.h) / 2.0f);
                if (z2) {
                    float primaryHorizontal = this.E.getPrimaryHorizontal(i4);
                    f = (L3 + primaryHorizontal) - measuredWidth;
                    f2 = primaryHorizontal;
                } else {
                    f = 0.0f;
                    f2 = 0.0f;
                }
                float f8 = L3;
                float f9 = this.w;
                float f10 = this.n;
                float L4 = (((((1.0f - f10) * f9) * this.r) + f8) - (f * f10)) + hm.L(16.0f);
                float L5 = z2 ? 0.0f : this.n * hm.L(12.0f);
                if (this.n != 1.0f) {
                    int translationX = (int) ((chatActivityEnterView.C2.getTranslationX() * 0.3f) + ((1.0f - this.r) * ((-getMeasuredWidth()) / 4)));
                    Paint paint2 = chatActivityEnterView.z7 ? chatActivityEnterView.x7 : null;
                    if (paint2 != null) {
                        f4 = 16.0f;
                        i = measuredWidth;
                        f5 = 1.0f;
                        f6 = L4;
                        i2 = translationX;
                        f7 = 4.0f;
                        f3 = L5;
                        canvas2 = canvas;
                        i3 = canvas2.saveLayer(0.0f, 0.0f, getMeasuredWidth(), getMeasuredHeight(), paint2);
                    } else {
                        i2 = translationX;
                        f4 = 16.0f;
                        f5 = 1.0f;
                        f7 = 4.0f;
                        f3 = L5;
                        i = measuredWidth;
                        f6 = L4;
                        canvas2 = canvas;
                        i3 = -1;
                    }
                    canvas2.save();
                    d02 d02Var = chatActivityEnterView.Z0;
                    canvas2.clipRect((d02Var == null ? 0.0f : d02Var.getLeftProperty()) + hm.L(f7), 0.0f, getMeasuredWidth(), getMeasuredHeight());
                    canvas2.save();
                    int i5 = (int) f6;
                    canvas2.translate((i5 - hm.L(z ? 7.0f : 10.0f)) + i2, f3);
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
                    f3 = L5;
                    f4 = 16.0f;
                    f5 = 1.0f;
                    canvas2 = canvas;
                    i = measuredWidth;
                    f6 = L4;
                }
                float measuredHeight = (getMeasuredHeight() - this.F.getHeight()) / 2.0f;
                if (z2) {
                    L = (f6 + f2) - (hm.L(f4) * this.n);
                } else {
                    measuredHeight -= hm.L(12.0f) - f3;
                    L = i;
                }
                Rect rect = this.I;
                rect.set((int) L, (int) measuredHeight, (int) (this.F.getWidth() + L), (int) (this.F.getHeight() + measuredHeight));
                rect.inset(-hm.L(f4), -hm.L(f4));
                if (this.n > 0.0f) {
                    this.J.setBounds((getMeasuredWidth() / 2) - L2, (getMeasuredHeight() / 2) - L2, (getMeasuredWidth() / 2) + L2, (getMeasuredHeight() / 2) + L2);
                    this.J.draw(canvas2);
                    canvas2.save();
                    canvas2.translate(L, measuredHeight);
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
                    path.setLastPoint(hm.N(2.5f), f - hm.N(3.12f));
                    this.y.lineTo(0.0f, f);
                    this.y.lineTo(hm.N(2.5f), hm.N(3.12f) + f);
                } else {
                    float f2 = measuredHeight2;
                    path.setLastPoint(hm.N(4.0f), f2 - hm.N(5.0f));
                    this.y.lineTo(0.0f, f2);
                    this.y.lineTo(hm.N(4.0f), hm.N(5.0f) + f2);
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
                    chatActivityEnterView.O3.H1(5, 0, chatActivityEnterView.P ? Integer.MAX_VALUE : 0, chatActivityEnterView.w7, 0L, true);
                    cy1 cy1Var = chatActivityEnterView.K0;
                    chatActivityEnterView.w7 = 0L;
                    cy1Var.setEffect(0L);
                } else {
                    chatActivityEnterView.O3.v0(0);
                    MediaController.z().F0(0, 0, false, chatActivityEnterView.P);
                }
                chatActivityEnterView.Q3 = null;
                chatActivityEnterView.S3 = null;
                chatActivityEnterView.T3 = null;
                chatActivityEnterView.X1 = 0L;
                chatActivityEnterView.u3 = false;
                iu6 d0 = iu6.d0(chatActivityEnterView.R);
                long j2 = chatActivityEnterView.F3;
                zv1 zv1Var = chatActivityEnterView.E3;
                if (zv1Var != null && zv1Var.x4) {
                    j = zv1Var.c();
                }
                d0.E1(j2, j, null);
                chatActivityEnterView.H2(2, true);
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

    public ChatActivityEnterView(Activity activity, rpa rpaVar, zv1 zv1Var, boolean z, wqb wqbVar) {
        super(activity);
        String str;
        int i;
        xz1 xz1Var;
        this.h = 1.0f;
        this.n = 1.0f;
        this.r = 1.0f;
        this.s = 1.0f;
        this.F = 1.0f;
        this.G = 1.0f;
        this.J = 0.0f;
        byte b = 1;
        this.K = true;
        int i2 = aec.t0;
        this.R = i2;
        this.S = k5.a(i2);
        this.U = 1;
        this.d0 = -1;
        this.c8 = 1;
        this.y0 = true;
        this.z0 = true;
        this.A0 = true;
        this.C0 = new HashMap();
        this.D0 = false;
        this.E0 = false;
        this.q1 = new ow1(this, (byte) 29);
        this.z1 = 1.0f;
        this.C1 = new SparseArray();
        this.N1 = new Paint(1);
        byte b2 = 2;
        this.Q1 = new int[2];
        this.R1 = new int[2];
        this.W1 = new kd(this, (byte) 19);
        this.k2 = 1.0f;
        this.U2 = -1;
        this.Y2 = true;
        this.s3 = -1.0f;
        this.t3 = hm.L(80.0f);
        this.C3 = new int[2];
        this.N3 = true;
        this.d4 = -1;
        this.f4 = true;
        this.g4 = new ey1(this, (byte) 0);
        this.h4 = new gg0(this);
        this.i4 = new qy1(Integer.class, "translationY", (byte) 0);
        this.j4 = new b(Float.class, "scale");
        this.k4 = new e(Float.class, "controlsScale");
        this.l4 = new Paint(1);
        this.y4 = new g(this);
        this.z4 = new qo((int[]) null);
        this.A4 = new Paint(1);
        this.G4 = new RectF();
        this.H4 = new Rect();
        this.I4 = new Rect();
        this.M4 = new ey1(this, (byte) 3);
        this.N4 = new rx1(this, (byte) 4);
        this.O4 = new rx1(this, (byte) 0);
        this.P4 = new rx1(this, (byte) 1);
        this.Q4 = new rx1(this, (byte) 2);
        this.R4 = new rx1(this, (byte) 3);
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
        this.y5 = new jh5((byte) 15);
        this.Y5 = new Paint(2);
        this.a6 = new ow1(this, (byte) 9);
        this.d6 = 1.0f;
        this.e6 = 1.0f;
        this.f6 = 1.0f;
        this.h6 = true;
        this.i6 = true;
        this.l6 = new Paint();
        this.m6 = 1.0f;
        this.n6 = new Rect();
        this.p6 = new ow1(this, (byte) 14);
        this.s6 = true;
        this.A6 = -1;
        this.I6 = new int[2];
        this.J6 = new int[2];
        this.K6 = new RectF();
        this.M6 = new RectF();
        this.O6 = new RectF();
        this.Z6 = new ow1(this, (byte) 20);
        this.a7 = new ey1(this, b2);
        this.e7 = new float[2];
        this.f7 = new float[2];
        this.g7 = new int[2];
        this.l7 = new ow1(this, (byte) 26);
        r53 r53Var = r53.h;
        this.m7 = new mn(this, 0L, 280L, r53Var);
        this.n7 = new mn(this, 0L, 280L, r53Var);
        this.o7 = new dc(this, b2);
        this.r7 = new do2[1];
        this.d8 = 1;
        this.G7 = -1;
        Paint paint = new Paint(1);
        this.L7 = paint;
        LinearGradient linearGradient = new LinearGradient(0.0f, 0.0f, 0.0f, 16.0f, new int[]{-1, 16777215}, new float[]{0.0f, 1.0f}, Shader.TileMode.CLAMP);
        this.M7 = linearGradient;
        this.N7 = new Matrix();
        this.O7 = new mn(this, 0L, 280L, r53Var);
        this.P7 = new mn(this, 0L, 280L, r53Var);
        paint.setXfermode(new PorterDuffXfermode(PorterDuff.Mode.DST_OUT));
        paint.setShader(linearGradient);
        r53 r53Var2 = fc2.V;
        this.S7 = new w94(0, this, r53Var2, 250L);
        this.T7 = new fn0(1, this, r53Var2, 250L, false);
        this.U7 = new fn0(2, this, r53Var, 320L, false);
        this.V7 = new fn0(3, this, r53Var, 320L, false);
        this.Z7 = new int[2];
        this.a8 = new int[2];
        this.K4 = wqbVar;
        this.L4 = z;
        this.X2 = z && !hm.E && (zv1Var == null || !zv1Var.isInBubbleMode());
        Paint paint2 = new Paint(1);
        this.F2 = paint2;
        paint2.setColor(J0(brb.Sf));
        setFocusable(true);
        setFocusableInTouchMode(true);
        setWillNotDraw(false);
        setClipChildren(false);
        op7.f(this.R).b(this, op7.l2);
        op7.f(this.R).b(this, op7.o2);
        op7.f(this.R).b(this, op7.p2);
        op7.f(this.R).b(this, op7.m2);
        op7.f(this.R).b(this, op7.X5);
        op7.f(this.R).b(this, op7.b4);
        op7.f(this.R).b(this, op7.n2);
        op7.f(this.R).b(this, op7.k2);
        op7.f(this.R).b(this, op7.s);
        op7.f(this.R).b(this, op7.r2);
        op7.f(this.R).b(this, op7.t2);
        op7.f(this.R).b(this, op7.e2);
        op7.f(this.R).b(this, op7.z0);
        op7.f(this.R).b(this, op7.K);
        op7.f(this.R).b(this, op7.n1);
        op7.f(this.R).b(this, op7.s2);
        op7.f(this.R).b(this, op7.S2);
        op7.f(this.R).b(this, op7.Z2);
        op7.f(this.R).b(this, op7.i5);
        op7.f(this.R).b(this, op7.R3);
        op7.e().b(this, op7.l4);
        this.D3 = activity;
        this.E3 = zv1Var;
        if (zv1Var != null) {
            this.v3 = zv1Var.getClassGuid();
        }
        this.b2 = rpaVar;
        this.c2 = rpaVar;
        rpaVar.setDelegate(this);
        this.q3 = ye7.f1().getBoolean("send_by_enter", false);
        sx1 sx1Var = new sx1(this, activity, (byte) 0);
        this.o2 = sx1Var;
        sx1Var.setClipChildren(false);
        sx1Var.setClipToPadding(false);
        sx1Var.setPadding(0, hm.L(1.0f), 0, 0);
        addView(sx1Var, dve.d(-1, -2.0f, 83, 0.0f, 1.0f, 0.0f, 0.0f));
        sx1 sx1Var2 = new sx1(this, activity, b);
        this.n2 = sx1Var2;
        sx1Var2.setClipChildren(false);
        sx1Var.addView(sx1Var2, dve.d(-1, -2.0f, 80, 0.0f, 0.0f, 44.0f, 0.0f));
        ux1 ux1Var = new ux1(this, activity);
        this.R0 = ux1Var;
        ux1Var.setContentDescription(nd6.M0(2131754880, null));
        ux1Var.setFocusable(true);
        int L = hm.L(7.5f);
        ux1Var.setPadding(L, L, L, L);
        int i3 = brb.Nl;
        PorterDuff.Mode mode = PorterDuff.Mode.SRC_IN;
        asb.s(ux1Var, i3, wqbVar, mode);
        int i4 = brb.i6;
        int J0 = J0(i4);
        float L2 = hm.L(19.0f);
        int L3 = hm.L(1.0f);
        int L4 = hm.L(3.0f);
        ux1Var.setBackground(brb.W(L2, J0, L3, L4, L3, L4));
        byte b3 = 3;
        ux1Var.setOnClickListener(new sw1(this, b3));
        sx1Var2.addView(ux1Var, dve.d(44, 44.0f, 83, 2.0f, 0.0f, 0.0f, 0.0f));
        Q1(false, false);
        ImageView imageView = new ImageView(activity);
        this.S0 = imageView;
        ImageView.ScaleType scaleType = ImageView.ScaleType.CENTER;
        imageView.setScaleType(scaleType);
        imageView.setImageResource(R.drawable.menu_delete_old);
        asb.s(imageView, i3, wqbVar, mode);
        int J02 = J0(i4);
        float L5 = hm.L(19.0f);
        int L6 = hm.L(1.0f);
        int L7 = hm.L(3.0f);
        imageView.setBackground(brb.W(L5, J02, L6, L7, L6, L7));
        imageView.setVisibility(8);
        imageView.setContentDescription(nd6.M0(2131753999, null));
        imageView.setOnClickListener(new tc1((Object) this, (Object) wqbVar, (byte) 10));
        sx1Var2.addView(imageView, dve.d(44, 44.0f, 83, 2.0f, 0.0f, 0.0f, 0.0f));
        if (z) {
            int i5 = zv1Var != null ? zv1Var.g4 : -1;
            qrb qrbVar = new qrb(b3, activity, this);
            this.e2 = qrbVar;
            qrbVar.setOrientation(0);
            qrbVar.setEnabled(false);
            qrbVar.setClipChildren(false);
            sx1Var2.addView(qrbVar, dve.d(-2, 44.0f, 85, 0.0f, 0.0f, 44.0f, 0.0f));
            if (i5 != 9) {
                ImageView imageView2 = new ImageView(activity);
                this.x2 = imageView2;
                j53 j53Var = new j53(activity, R.drawable.input_notify_on, i3);
                this.f0 = j53Var;
                imageView2.setImageDrawable(j53Var);
                this.f0.a(this.V2, false);
                if (this.V2) {
                    str = "AccDescrChanSilentOn";
                    i = 2131754902;
                } else {
                    str = "AccDescrChanSilentOff";
                    i = 2131754903;
                }
                imageView2.setContentDescription(nd6.M0(i, str));
                asb.s(imageView2, i3, wqbVar, PorterDuff.Mode.MULTIPLY);
                imageView2.setScaleType(scaleType);
                hg0 f0 = brb.f0(J0(i4), 1, -1);
                wrb M = asb.M(i4);
                imageView2.setBackground(f0);
                asb.j(imageView2, f0, null, M, wqbVar);
                imageView2.setVisibility((!this.W2 || ((xz1Var = this.O3) != null && xz1Var.V())) ? 8 : 0);
                qrbVar.addView(imageView2, dve.o(44, 44));
                imageView2.setOnClickListener(new vx1(this, zv1Var, activity));
            }
            wx1 wx1Var = new wx1(this, activity, (byte) 0);
            this.g2 = wx1Var;
            wx1Var.setScaleType(scaleType);
            asb.s(wx1Var, i3, wqbVar, PorterDuff.Mode.MULTIPLY);
            wx1Var.setImageResource(R.drawable.msg_input_attach2);
            hg0 f02 = brb.f0(J0(i4), 1, -1);
            wrb M2 = asb.M(i4);
            wx1Var.setBackground(f02);
            asb.j(wx1Var, f02, null, M2, wqbVar);
            sx1Var2.addView(wx1Var, dve.e(44, 44, 85));
            wx1Var.setOnClickListener(new sw1(this, (byte) 4));
            wx1Var.setContentDescription(nd6.M0(2131754917, null));
            D2(1);
        }
        ImageView imageView3 = new ImageView(activity);
        this.i2 = imageView3;
        id idVar = new id(activity);
        this.h2 = idVar;
        imageView3.setImageDrawable(idVar);
        imageView3.setScaleType(scaleType);
        PorterDuff.Mode mode2 = PorterDuff.Mode.MULTIPLY;
        asb.s(imageView3, i3, wqbVar, mode2);
        hg0 f03 = brb.f0(J0(i4), 1, hm.L(16.0f));
        wrb M3 = asb.M(i4);
        imageView3.setBackground(f03);
        asb.j(imageView3, f03, null, M3, wqbVar);
        sx1Var.addView(imageView3, dve.d(44, 44.0f, 51, 0.0f, 1.0f, 0.0f, 0.0f));
        imageView3.setContentDescription(nd6.M0(2131755003, null));
        s1f.a(imageView3);
        imageView3.setOnClickListener(new sw1(this, (byte) 8));
        imageView3.setVisibility(8);
        imageView3.setAlpha(0.0f);
        imageView3.setScaleX(0.6f);
        imageView3.setScaleY(0.6f);
        ImageView imageView4 = new ImageView(activity);
        this.j2 = imageView4;
        imageView4.setImageResource(R.drawable.iv_fullscreen);
        imageView4.setScaleType(scaleType);
        asb.s(imageView4, i3, wqbVar, mode2);
        hg0 f04 = brb.f0(J0(i4), 1, hm.L(16.0f));
        wrb M4 = asb.M(i4);
        imageView4.setBackground(f04);
        asb.j(imageView4, f04, null, M4, wqbVar);
        sx1Var.addView(imageView4, dve.d(44, 44.0f, 53, 0.0f, 1.0f, 0.0f, 0.0f));
        imageView4.setContentDescription(nd6.M0(2131753994, null));
        s1f.a(imageView4);
        imageView4.setOnClickListener(new sw1(this, (byte) 10));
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
        asb.s(imageView5, brb.Yl, wqbVar, mode);
        sx1Var.addView(imageView5, dve.e(44, 44, 85));
        sx1 sx1Var3 = new sx1(this, activity, (byte) 2);
        this.p2 = sx1Var3;
        sx1Var3.setClipChildren(false);
        sx1Var3.setClipToPadding(false);
        sx1Var.addView(sx1Var3, dve.e(100, 44, 85));
        a aVar = new a(this, activity, wqbVar);
        this.a1 = aVar;
        aVar.setSoundEffectsEnabled(false);
        sx1Var3.addView(aVar, dve.e(44, 44, 85));
        aVar.setFocusable(true);
        aVar.setImportantForAccessibility(1);
        Drawable mutate = getResources().getDrawable(R.drawable.input_mic).mutate();
        this.B4 = mutate;
        asb.x(this, mutate, i3, wqbVar, mode2);
        Drawable mutate2 = getResources().getDrawable(R.drawable.input_video).mutate();
        this.C4 = mutate2;
        asb.x(this, mutate2, i3, wqbVar, mode2);
        ay1 ay1Var = new ay1(this, activity);
        this.c1 = ay1Var;
        ay1Var.setImportantForAccessibility(2);
        int L8 = hm.L(10.0f);
        ay1Var.setPadding(L8, L8, L8, L8);
        aVar.addView(ay1Var, dve.c(44.0f, 44));
        ImageView imageView6 = new ImageView(activity);
        this.Q0 = imageView6;
        imageView6.setVisibility(4);
        imageView6.setScaleType(ImageView.ScaleType.CENTER_INSIDE);
        by1 by1Var = new by1();
        this.E2 = by1Var;
        imageView6.setImageDrawable(by1Var);
        imageView6.setContentDescription(nd6.M0(2131752538, "Cancel"));
        imageView6.setSoundEffectsEnabled(false);
        imageView6.setScaleX(0.1f);
        imageView6.setScaleY(0.1f);
        imageView6.setAlpha(0.0f);
        hg0 f05 = brb.f0(J0(i4), 1, -1);
        wrb M5 = asb.M(i4);
        imageView6.setBackground(f05);
        asb.j(imageView6, f05, null, M5, wqbVar);
        sx1Var3.addView(imageView6, dve.e(44, 44, 85));
        imageView6.setOnClickListener(new sw1(this, (byte) 12));
        cy1 cy1Var = new cy1(this, activity, c() ? R.drawable.input_schedule : R.drawable.send_plane_24, wqbVar);
        this.K0 = cy1Var;
        cy1Var.setVisibility(4);
        cy1Var.setContentDescription(nd6.M0(2131745336, null));
        cy1Var.setSoundEffectsEnabled(false);
        cy1Var.setScaleX(0.1f);
        cy1Var.setScaleY(0.1f);
        cy1Var.setAlpha(0.0f);
        sx1Var3.addView(cy1Var, dve.e(100, 44, 85));
        cy1Var.setOnClickListener(new sw1(this, (byte) 16));
        cy1Var.setOnLongClickListener(new qw1(this, b));
        if (hm.A1()) {
            sx1Var3.setOnLongClickListener(new qw1(this, b));
        }
        f7a f7aVar = new f7a(activity, wqbVar);
        this.J0 = f7aVar;
        f7aVar.setVisibility(4);
        f7aVar.setOnClickListener(new sw1(this, (byte) 19));
        sx1Var3.addView(f7aVar, dve.e(44, 44, 85));
        b02 b02Var = new b02(activity);
        yoa yoaVar = (yoa) b02Var.c;
        this.G0 = b02Var;
        yoaVar.setTextSize(16);
        b02Var.invalidate();
        b02Var.setVisibility(4);
        b02Var.setSoundEffectsEnabled(false);
        b02Var.setScaleX(0.1f);
        b02Var.setScaleY(0.1f);
        b02Var.setAlpha(0.0f);
        b02Var.setPadding(hm.L(14.0f), 0, hm.L(14.0f), 0);
        yoaVar.setGravity(21);
        b02Var.invalidate();
        yoaVar.setTextColor(J0(i3));
        b02Var.invalidate();
        sx1Var3.addView(b02Var, dve.e(74, 44, 85));
        b02Var.setOnClickListener(new sw1(this, (byte) 22));
        b02Var.setOnLongClickListener(new qw1(this, (byte) 0));
        SharedPreferences e1 = ye7.e1();
        this.m3 = e1.getInt("kbd_height", hm.L(200.0f));
        this.n3 = e1.getInt("kbd_height_land3", hm.L(200.0f));
        Z1(false, false);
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
        hn[] hnVarArr;
        int i2;
        int i3;
        TLRPC.ChatFull O0;
        TLRPC.TL_messages_stickerSet a0;
        ArrayList arrayList;
        int i4;
        ArrayList<TLRPC.Document> arrayList2;
        ArrayList<TLRPC.Document> arrayList3;
        Object obj;
        ArrayList<TLRPC.Document> arrayList4;
        boolean z = false;
        if (charSequence != null && eVar != null && !aec.h(i).p() && aec.h(i).e() != j && (charSequence instanceof Spanned) && (hnVarArr = (hn[]) ((Spanned) charSequence).getSpans(0, charSequence.length(), hn.class)) != null) {
            int i5 = 0;
            while (i5 < hnVarArr.length) {
                hn hnVar = hnVarArr[i5];
                if (hnVar != null) {
                    TLRPC.Document document = hnVar.document;
                    if (document == null) {
                        i3 = i;
                        document = wm.e(i3, hnVar.getDocumentId());
                    } else {
                        i3 = i;
                    }
                    long documentId = hnVarArr[i5].getDocumentId();
                    if (document == null) {
                        ArrayList t0 = iu6.d0(i3).t0(5);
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
                        ArrayList arrayList6 = iu6.d0(i3).t0[1];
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
                                        TLRPC.TL_messages_stickerSet n0 = iu6.d0(i3).n0(tL_inputStickerSetID, true);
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
                    if (document != null && (O0 = ye7.t1(i3).O0(-j)) != null && O0.emojiset != null && (a0 = iu6.d0(i3).a0(O0.emojiset)) != null) {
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
                    if (document == null || !s67.m3(document)) {
                        d41.b0(eVar).r(document, hm.S2(nd6.M0(2131743487, "UnlockPremiumEmojiHint")), nd6.M0(2131746730, "PremiumMore"), new bx1(eVar, (byte) 0)).j();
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

    public static void V1(View view, boolean z, Paint paint) {
        if (view != null) {
            if (z) {
                view.setLayerType(2, paint);
            } else if (view.getLayerType() != 0) {
                view.setLayerType(0, null);
            }
        }
    }

    public static int V2(int[] iArr, int i) {
        for (int i2 = 0; i2 < 7; i2++) {
            if (i <= iArr[i2]) {
                return i2;
            }
        }
        return 7;
    }

    public static float W2(int i) {
        int i2 = i * 668265261;
        int i3 = (i2 ^ (i2 >>> 15)) * (-2048144789);
        return ((i3 ^ (i3 >>> 13)) >>> 8) / 1.6777216E7f;
    }

    public static int X2(int i) {
        return (Color.blue(i) + ((Color.green(i) * 6) + (Color.red(i) * 3))) / 10;
    }

    public static float Z2(float f, float f2, float f3) {
        float i = Utilities.i((f3 - f) / (f2 - f), 1.0f, 0.0f);
        return yqb.B(i, 2.0f, 3.0f, i * i);
    }

    public static float a3(float f, float f2, float f3, float f4, float f5, float f6) {
        return yqb.z(f6, 0.2f, 0.9f, Utilities.i((((float) Math.hypot(f3 - f, f4 - f2)) / Math.max(1.0f, Math.abs(f5))) * 1.1f, 0.6f, 0.26f));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public s67 getThreadMessage() {
        zv1 zv1Var = this.E3;
        if (zv1Var != null) {
            return zv1Var.m4;
        }
        return null;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public int getThreadMessageId() {
        s67 s67Var;
        zv1 zv1Var = this.E3;
        if (zv1Var == null || (s67Var = zv1Var.m4) == null) {
            return 0;
        }
        return s67Var.e1();
    }

    private String getTopicKeyString() {
        zv1 zv1Var = this.E3;
        if (zv1Var == null || !zv1Var.x4) {
            return String.valueOf(this.F3);
        }
        return this.F3 + "_" + zv1Var.c();
    }

    public static CharSequence q(Paint.FontMetricsInt fontMetricsInt, CharSequence charSequence, ArrayList arrayList) {
        boolean z;
        boolean z2;
        Collections.sort(arrayList, iu6.g2);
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
                            lbc lbcVar = new lbc("" + ((TLRPC.TL_inputMessageEntityMentionName) messageEntity).user_id.user_id, 3, null);
                            int i2 = messageEntity.offset;
                            spannableStringBuilder.setSpan(lbcVar, i2, messageEntity.length + i2, 33);
                        } else if (messageEntity instanceof TLRPC.TL_messageEntityMentionName) {
                            if (messageEntity.offset + messageEntity.length < spannableStringBuilder.length() && spannableStringBuilder.charAt(messageEntity.offset + messageEntity.length) == ' ') {
                                messageEntity.length++;
                            }
                            lbc lbcVar2 = new lbc("" + ((TLRPC.TL_messageEntityMentionName) messageEntity).user_id, 3, null);
                            int i3 = messageEntity.offset;
                            spannableStringBuilder.setSpan(lbcVar2, i3, messageEntity.length + i3, 33);
                        } else if (messageEntity instanceof TLRPC.TL_messageEntityCode) {
                            spb spbVar = new spb();
                            spbVar.a |= 4;
                            tpb tpbVar = new tpb(spbVar, 0);
                            int i4 = messageEntity.offset;
                            iu6.f(tpbVar, i4, messageEntity.length + i4, spannableStringBuilder, true);
                        } else if (!(messageEntity instanceof TLRPC.TL_messageEntityPre)) {
                            if (messageEntity instanceof TLRPC.TL_messageEntityBold) {
                                spb spbVar2 = new spb();
                                spbVar2.a |= 1;
                                tpb tpbVar2 = new tpb(spbVar2, 0);
                                int i5 = messageEntity.offset;
                                iu6.f(tpbVar2, i5, messageEntity.length + i5, spannableStringBuilder, true);
                            } else if (messageEntity instanceof TLRPC.TL_messageEntityItalic) {
                                spb spbVar3 = new spb();
                                spbVar3.a |= 2;
                                tpb tpbVar3 = new tpb(spbVar3, 0);
                                int i6 = messageEntity.offset;
                                iu6.f(tpbVar3, i6, messageEntity.length + i6, spannableStringBuilder, true);
                            } else if (messageEntity instanceof TLRPC.TL_messageEntityStrike) {
                                spb spbVar4 = new spb();
                                spbVar4.a |= 8;
                                tpb tpbVar4 = new tpb(spbVar4, 0);
                                int i7 = messageEntity.offset;
                                iu6.f(tpbVar4, i7, messageEntity.length + i7, spannableStringBuilder, true);
                            } else if (messageEntity instanceof TLRPC.TL_messageEntityUnderline) {
                                spb spbVar5 = new spb();
                                spbVar5.a |= 16;
                                tpb tpbVar5 = new tpb(spbVar5, 0);
                                int i8 = messageEntity.offset;
                                iu6.f(tpbVar5, i8, messageEntity.length + i8, spannableStringBuilder, true);
                            } else if (messageEntity instanceof TLRPC.TL_messageEntityTextUrl) {
                                kbc kbcVar = new kbc(messageEntity.url, null);
                                int i9 = messageEntity.offset;
                                spannableStringBuilder.setSpan(kbcVar, i9, messageEntity.length + i9, 33);
                            } else if (messageEntity instanceof TLRPC.TL_messageEntityFormattedDate) {
                                spb spbVar6 = new spb();
                                spbVar6.a |= 128;
                                int i10 = messageEntity.offset;
                                spbVar6.b = i10;
                                spbVar6.c = i10 + messageEntity.length;
                                spbVar6.d = messageEntity;
                                int i11 = messageEntity.offset;
                                qp4 qp4Var = new qp4(spannableStringBuilder.subSequence(i11, messageEntity.length + i11).toString(), spbVar6, (TLRPC.TL_messageEntityFormattedDate) messageEntity);
                                int i12 = messageEntity.offset;
                                spannableStringBuilder.setSpan(qp4Var, i12, messageEntity.length + i12, 33);
                            } else if (messageEntity instanceof TLRPC.TL_messageEntitySpoiler) {
                                spb spbVar7 = new spb();
                                spbVar7.a |= 256;
                                tpb tpbVar6 = new tpb(spbVar7, 0);
                                int i13 = messageEntity.offset;
                                iu6.f(tpbVar6, i13, messageEntity.length + i13, spannableStringBuilder, true);
                            } else if (messageEntity instanceof TLRPC.TL_messageEntityCustomEmoji) {
                                TLRPC.TL_messageEntityCustomEmoji tL_messageEntityCustomEmoji = (TLRPC.TL_messageEntityCustomEmoji) messageEntity;
                                hn hnVar = tL_messageEntityCustomEmoji.document != null ? new hn(tL_messageEntityCustomEmoji.document, fontMetricsInt) : new hn(tL_messageEntityCustomEmoji.document_id, fontMetricsInt);
                                int i14 = messageEntity.offset;
                                spannableStringBuilder.setSpan(hnVar, i14, messageEntity.length + i14, 33);
                            }
                        }
                    }
                } catch (Exception e) {
                    fd4.g(e, true);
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
                        g49.e(spannableStringBuilder, i18, i21, z4);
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
                g49.e(spannableStringBuilder, i18, spannableStringBuilder.length(), z4);
            }
        } else {
            z = true;
        }
        CharSequence m = uw3.m(new SpannableStringBuilder(spannableStringBuilder), fontMetricsInt, false, null, 0);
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
                fd4.g(e2, z);
            }
        }
        return m;
    }

    private void setHintGlass(ei5 ei5Var) {
        zv1 zv1Var = this.E3;
        if (zv1Var != null) {
            ei5Var.l(zv1Var.L);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void setSlowModeButtonVisible(boolean z) {
        int i;
        int i2 = z ? 0 : 8;
        b02 b02Var = this.G0;
        b02Var.setVisibility(i2);
        if (z) {
            i = hm.L(b02Var.b ? 26.0f : 16.0f);
        } else {
            i = 0;
        }
        ty1 ty1Var = this.F0;
        if (ty1Var == null || ty1Var.getPaddingRight() == i) {
            return;
        }
        this.F0.setPadding(0, hm.L(9.0f), i, hm.L(10.0f));
    }

    public final boolean A() {
        sz1 C = C();
        return (TextUtils.equals(C.a, this.R2.a) && iu6.M(this.R2.b, C.b)) ? false : true;
    }

    public final void A0(boolean z) {
        wx1 wx1Var = this.g2;
        if (wx1Var != null) {
            wx1Var.invalidate();
        }
        qrb qrbVar = this.e2;
        if (qrbVar == null || this.N2 || this.u3 || S2() || this.Q3 != null) {
            return;
        }
        ty1 ty1Var = this.F0;
        if (ty1Var == null || ty1Var.length() <= 0) {
            this.J7 = 0L;
            if (z) {
                this.F = 0.0f;
                w2();
            }
            z1();
            this.y = 0.0f;
            this.K7 = hm.L(8.0f);
            w2();
            ValueAnimator ofFloat = ValueAnimator.ofFloat(hm.L(8.0f), 0.0f);
            ofFloat.addUpdateListener(new tw1(this, (byte) 12));
            AnimatorSet animatorSet = new AnimatorSet();
            animatorSet.playTogether(ObjectAnimator.ofFloat(qrbVar, this.O4, 1.0f), ofFloat, y());
            if (wx1Var != null) {
                ViewPropertyAnimator viewPropertyAnimator = this.f2;
                if (viewPropertyAnimator != null) {
                    viewPropertyAnimator.cancel();
                    this.f2 = null;
                }
                if (z || wx1Var.getAlpha() < 0.05f) {
                    this.k2 = 0.0f;
                    wx1Var.setAlpha(0.0f);
                    wx1Var.setScaleX(0.88f);
                    wx1Var.setScaleY(0.88f);
                }
                this.k2 = 1.0f;
                animatorSet.playTogether(ObjectAnimator.ofFloat(wx1Var, (Property<wx1, Float>) View.ALPHA, 1.0f), ObjectAnimator.ofFloat(wx1Var, (Property<wx1, Float>) View.SCALE_X, 1.0f), ObjectAnimator.ofFloat(wx1Var, (Property<wx1, Float>) View.SCALE_Y, 1.0f));
            }
            animatorSet.setDuration(220L);
            animatorSet.setInterpolator(r53.h);
            animatorSet.start();
        }
    }

    public final void A1(int i, int i2, CharSequence charSequence, boolean z) {
        if (this.F0 == null) {
            return;
        }
        try {
            SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder(this.F0.getText());
            spannableStringBuilder.replace(i, i2 + i, charSequence);
            if (z) {
                uw3.m(spannableStringBuilder, this.F0.getPaint().getFontMetricsInt(), false, null, 0);
            }
            this.F0.setText(spannableStringBuilder);
            this.F0.setSelection(i + charSequence.length());
        } catch (Exception e) {
            fd4.g(e, true);
        }
    }

    public final void A2() {
        ty1 ty1Var = this.F0;
        boolean z = false;
        f2((ty1Var == null || ty1Var.getLineCount() <= 2 || this.F0.getText() == null || TextUtils.isEmpty(this.F0.getText().toString().trim())) ? false : true);
        ty1 ty1Var2 = this.F0;
        if (ty1Var2 != null && ty1Var2.getLineCount() > 2 && this.F0.getText() != null && !TextUtils.isEmpty(this.F0.getText().toString().trim())) {
            z = true;
        }
        m2(z);
    }

    @Override // v94
    public final void B(int i, float f, float f2, w94 w94Var) {
        sx1 sx1Var;
        float f3 = 0.0f;
        if (i == 0) {
            frc frcVar = this.S1;
            if (frcVar != null) {
                frcVar.setVisibleHeight(f);
            }
            if (this.D2 != null) {
                if (this.J1 && this.Z5 && (sx1Var = this.f1) != null && sx1Var.getVisibility() == 0) {
                    f3 = -Math.max(0.0f, f - hm.L(44.0f));
                }
                this.b6 = f3;
                this.D2.setTranslationY(f3 + this.c6 + this.Y7);
            }
            R();
            S();
        } else if (i == 1) {
            R();
            S();
        } else {
            if (i == 2) {
                f7a f7aVar = this.J0;
                f7aVar.setAlpha(f);
                f7aVar.setScaleX(hm.R1(0.5f, 1.0f, f));
                f7aVar.setScaleY(hm.R1(0.5f, 1.0f, f));
                f7aVar.setVisibility(f <= 0.0f ? 4 : 0);
            } else if (i == 3) {
                float R1 = hm.R1(1.0f, 0.79f, f);
                sx1 sx1Var2 = this.p2;
                sx1Var2.setScaleX(R1);
                sx1Var2.setScaleY(hm.R1(1.0f, 0.79f, f));
                float R12 = hm.R1(0.79f, 1.0f, f);
                ImageView imageView = this.q2;
                imageView.setScaleX(R12);
                imageView.setScaleY(hm.R1(0.79f, 1.0f, f));
                imageView.setVisibility(f <= 0.0f ? 8 : 0);
                imageView.setAlpha(f);
                cy1 cy1Var = this.K0;
                if (cy1Var != null) {
                    cy1Var.setSameWidthFactor(f);
                }
            }
        }
        invalidate();
    }

    public final fz1 B0(s67 s67Var, boolean z) {
        fz1 fz1Var = new fz1(s67Var.K1, s67Var.k, true, true);
        if (z) {
            ty1 ty1Var = this.F0;
            CharSequence[] charSequenceArr = {ty1Var == null ? "" : ty1Var.getTextToUse()};
            ArrayList Y = iu6.d0(this.R).Y(charSequenceArr, true, true);
            SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder(charSequenceArr[0].toString());
            s67.b(spannableStringBuilder, Y, true, true, false, true, 0);
            fz1Var.z = s67.A5(uw3.m(spannableStringBuilder, brb.o2.getFontMetricsInt(), false, null, 0), Y, brb.o2.getFontMetricsInt(), false);
        }
        return fz1Var;
    }

    public final void B1() {
        c2(false, true, false, true);
        k2(0, 0, false, true);
        if (getEditField() != null && !TextUtils.isEmpty(getEditField().getText())) {
            getEditField().setText("");
        }
        this.u3 = false;
        ay1 ay1Var = this.c1;
        if (ay1Var != null) {
            ay1Var.setVisibility(0);
        }
        this.Z2 = true;
        Z0();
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

    public final void B2() {
        float f = (1.0f - this.A1) * this.y1;
        float R1 = f > 0.0f ? hm.R1(1.0f, 0.6f, f) : 1.0f;
        float f2 = this.r * this.h * R1;
        ux1 ux1Var = this.R0;
        ux1Var.setScaleX(f2);
        ux1Var.setScaleY(this.r * this.h * R1);
        ux1Var.setAlpha((1.0f - f) * this.s * this.n);
    }

    public final sz1 C() {
        ty1 ty1Var = this.F0;
        CharSequence[] charSequenceArr = {hm.m1(ty1Var == null ? "" : ty1Var.getTextToUse())};
        ArrayList Y = iu6.d0(this.R).Y(charSequenceArr, true, true);
        CharSequence charSequence = charSequenceArr[0];
        int size = Y.size();
        for (int i = 0; i < size; i++) {
            TLRPC.MessageEntity messageEntity = (TLRPC.MessageEntity) Y.get(i);
            if (messageEntity.offset + messageEntity.length > charSequence.length()) {
                messageEntity.length = charSequence.length() - messageEntity.offset;
            }
        }
        sz1 sz1Var = new sz1();
        sz1Var.a = charSequence.toString();
        sz1Var.b = Y;
        return sz1Var;
    }

    public final void C0() {
        if (this.z6 != null || this.F0 == null) {
            return;
        }
        zo3 zo3Var = new zo3(this.F0);
        this.z6 = zo3Var;
        zo3Var.C = true;
        zo3Var.D = true;
        zo3Var.F = 0.0f;
        zo3Var.E = hm.L(5.0f);
        db2 G0 = G0();
        if (G0 != null) {
            if (this.L6 == null) {
                this.L6 = new no3();
            }
            if (G0.n == null) {
                G0.n = new h11((Object) this, (Object) G0, (byte) 20);
            }
        }
        int max = Math.max(this.F0.getWidth(), hm.q.x);
        zo3 zo3Var2 = this.z6;
        int L = hm.L(160.0f);
        zo3Var2.getClass();
        hya hyaVar = zo3Var2.c;
        if (max <= 0 || L <= 0) {
            return;
        }
        int L2 = (hm.L(4.0f) + max) * L;
        int[] iArr = zo3Var2.G;
        if (iArr == null || iArr.length < L2) {
            try {
                zo3Var2.G = new int[L2];
            } catch (Throwable unused) {
            }
        }
        try {
            Bitmap createBitmap = Bitmap.createBitmap(hm.L(24.0f), hm.L(12.0f), Bitmap.Config.ARGB_8888);
            Canvas canvas = new Canvas(createBitmap);
            canvas.drawColor(-16777216);
            int i = zo3Var2.w;
            int i2 = zo3Var2.x;
            zo3Var2.w = 0;
            zo3Var2.x = createBitmap.getHeight();
            int f = zo3Var2.f(64, createBitmap, true);
            for (int i3 = 0; i3 < f; i3++) {
                float[] fArr = zo3Var2.i;
                int i4 = i3 * 3;
                hyaVar.h(fArr[i4], fArr[i4 + 1], 1.0f, -1.0f, 0.05f, 0.0f);
            }
            hyaVar.b(canvas, 1.0f);
            hyaVar.a();
            zo3Var2.k = 0;
            zo3Var2.w = i;
            zo3Var2.x = i2;
            createBitmap.recycle();
        } catch (Throwable unused2) {
        }
    }

    public final void C1() {
        if (this.J1 || this.S1 != null) {
            hm.r(this.W1);
            ValueAnimator valueAnimator = this.V1;
            if (valueAnimator != null) {
                valueAnimator.cancel();
                this.V1 = null;
            }
            frc frcVar = this.S1;
            if (frcVar != null) {
                if (frcVar.c.hasFocus()) {
                    hm.t1(this.S1.c);
                    this.S1.c.clearFocus();
                }
                this.S1.setCollapsing(true);
            }
            this.T1 = false;
            this.Z5 = false;
            X1(false);
            u(0.0f);
            m89 m89Var = this.i1;
            if (m89Var != null) {
                m89Var.setVisibility(8);
            }
            t49 t49Var = this.h1;
            if (t49Var != null) {
                t49Var.setVisibility(0);
            }
            l lVar = this.D2;
            if (lVar != null) {
                this.b6 = 0.0f;
                lVar.setTranslationY(this.c6 + this.Y7);
            }
            cy1 cy1Var = this.K0;
            if (cy1Var != null) {
                hm.r(this.a6);
                cy1Var.setIconDimmed(false);
            }
        }
    }

    public final void C2(boolean z) {
        boolean z2;
        boolean z3;
        String str;
        TLRPC.TL_forumTopic tL_forumTopic;
        String str2;
        s67 s67Var;
        TLRPC.ReplyMarkup replyMarkup;
        TLRPC.ReplyMarkup replyMarkup2;
        ty1 ty1Var = this.F0;
        if (ty1Var != null) {
            CharSequence charSequence = this.e;
            boolean z4 = false;
            if (charSequence != null) {
                ty1Var.r(charSequence, z);
                ty1 ty1Var2 = this.F0;
                String str3 = this.f;
                yu3 yu3Var = ty1Var2.v0;
                if (yu3Var != null) {
                    if (!nd6.a0 && z) {
                        z4 = true;
                    }
                    yu3Var.t(str3, z4, true);
                    return;
                }
                return;
            }
            if (!this.A0 && !U0()) {
                SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder(" d ".concat(nd6.M0(2131746916, "PlainTextRestrictedHint")));
                spannableStringBuilder.setSpan(new do2(R.drawable.msg_mini_lock3, 0), 1, 2, 0);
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
            O2();
            zv1 zv1Var = this.E3;
            boolean z5 = zv1Var != null && zv1Var.g4 == 8 && zv1Var.i4;
            long N1 = zv1Var != null ? zv1Var.getMessagesController().N1(zv1Var.a()) : 0L;
            if (N1 > 0) {
                N1 *= getMessagesCount();
            }
            int i2 = zv1Var != null ? zv1Var.g4 : -1;
            if (i2 == 9) {
                this.F0.setHintText(nd6.M0(2131742494, null));
                return;
            }
            if (i2 == 5) {
                if ("hello".equalsIgnoreCase(zv1Var.f4)) {
                    this.F0.setHintText(nd6.M0(2131752716, null));
                    return;
                }
                boolean equalsIgnoreCase = "away".equalsIgnoreCase(zv1Var.f4);
                ty1 ty1Var3 = this.F0;
                if (equalsIgnoreCase) {
                    ty1Var3.setHintText(nd6.M0(2131752785, null));
                    return;
                } else {
                    ty1Var3.setHintText(nd6.M0(2131752621, null));
                    return;
                }
            }
            do2[] do2VarArr = this.r7;
            if (z5) {
                this.F0.setHintText(N1 > 0 ? h2b.T0(nd6.a0(null, null, 2131744024, nd6.E((int) N1, ','), do2VarArr)) : nd6.a0(null, null, 2131744025, new Object[0]));
                do2 do2Var = do2VarArr[0];
                if (do2Var != null) {
                    do2Var.H = 0.9f;
                    return;
                }
                return;
            }
            if (this.Q2 != null) {
                this.F0.setHintText(nd6.M0(2131752655, null));
                return;
            }
            s67 s67Var2 = this.I3;
            if (s67Var2 != null && (replyMarkup2 = s67Var2.k.reply_markup) != null && !TextUtils.isEmpty(replyMarkup2.placeholder)) {
                this.F0.r(this.I3.k.reply_markup.placeholder, z);
                return;
            }
            if (this.O2 != null) {
                this.F0.setHintText(this.P2 ? nd6.M0(2131752510, null) : nd6.M0(2131743551, null));
                return;
            }
            if (N1 > 0) {
                this.F0.setHintText(h2b.Z0(false, nd6.a0(null, null, 2131743549, nd6.E((int) N1, ',')), do2VarArr));
                do2 do2Var2 = do2VarArr[0];
                if (do2Var2 != null) {
                    do2Var2.H = 0.9f;
                    return;
                }
                return;
            }
            if (this.Y0 && (s67Var = this.b3) != null && (replyMarkup = s67Var.k.reply_markup) != null && !TextUtils.isEmpty(replyMarkup.placeholder)) {
                this.F0.r(this.b3.k.reply_markup.placeholder, z);
                return;
            }
            if (zv1Var != null && zv1Var.V7()) {
                s67 s67Var3 = this.J3;
                if (s67Var3 != null && (tL_forumTopic = s67Var3.j1) != null && (str2 = tL_forumTopic.title) != null) {
                    this.F0.r(nd6.a0(null, null, 2131743548, str2), z);
                    return;
                }
                TLRPC.TL_forumTopic f = ye7.t1(this.R).h4.f(zv1Var.e.id, 1L);
                if (f == null || (str = f.title) == null) {
                    this.F0.r(nd6.M0(2131743551, null), z);
                    return;
                } else {
                    this.F0.r(nd6.a0(null, null, 2131743548, str), z);
                    return;
                }
            }
            if (fh3.y(this.F3)) {
                TLRPC.Chat N0 = ye7.t1(this.S.a).N0(Long.valueOf(-this.F3));
                TLRPC.ChatFull O0 = ye7.t1(this.S.a).O0(-this.F3);
                z3 = de2.V(N0);
                z2 = !z3 && de2.M(N0, O0, false) == (-this.F3);
            } else {
                z2 = false;
                z3 = false;
            }
            if (z2) {
                this.F0.setHintText(nd6.M0(2131745334, "SendAnonymously"));
                return;
            }
            TLRPC.User Y1 = ye7.t1(this.S.a).Y1(Long.valueOf(this.F3));
            if (Y1 != null && Y1.bot_forum_view && !Y1.bot_forum_can_manage_topics && zv1Var != null && !zv1Var.x4) {
                this.F0.setHintText(nd6.M0(2131745329, null));
                return;
            }
            if (zv1Var != null && zv1Var.k8() && !zv1Var.x4) {
                boolean z6 = zv1Var.m4 != null && zv1Var.v4;
                ty1 ty1Var4 = this.F0;
                if (z6) {
                    ty1Var4.setHintText(nd6.M0(2131751938, null));
                    return;
                } else {
                    ty1Var4.setHintText(nd6.M0(2131745958, "Reply"));
                    return;
                }
            }
            if (!z3) {
                this.F0.setHintText(nd6.M0(2131743551, null));
                return;
            }
            boolean z7 = this.V2;
            ty1 ty1Var5 = this.F0;
            if (z7) {
                ty1Var5.r(nd6.M0(2131752225, "ChannelSilentBroadcast"), z);
            } else {
                ty1Var5.r(nd6.M0(2131752389, "ChannelBroadcast"), z);
            }
        }
    }

    public final float D(boolean z) {
        float f;
        float f2;
        fn0 fn0Var = this.T7;
        w94 w94Var = this.S7;
        if (z) {
            f = w94Var.h ? w94Var.g : w94Var.f;
            f2 = fn0Var.f ? 1.0f : 0.0f;
        } else {
            f = w94Var.f;
            f2 = fn0Var.e;
        }
        return ((this.v2 != null ? r2.getMeasuredHeight() : 0) * f2) + f;
    }

    public final io3 D0() {
        io3 io3Var = this.j1;
        if (io3Var != null) {
            return io3Var;
        }
        io3 io3Var2 = new io3(getContext(), new d(this));
        this.j1 = io3Var2;
        return io3Var2;
    }

    public final void D1() {
        m89 m89Var = this.i1;
        if (m89Var != null) {
            m89Var.setPlaying(false);
        }
        if (this.T3 != null) {
            this.O3.H1(2, 0, this.P ? Integer.MAX_VALUE : 0, this.w7, 0L, true);
            this.w7 = 0L;
            this.K0.setEffect(0L);
        } else {
            s67 s67Var = MediaController.z().v0;
            if (s67Var != null && s67Var == this.S3) {
                MediaController.z().m(true, true, false, false);
            }
        }
        if (this.R3 != null) {
            if (f21.a) {
                mk9.s(this.R3, new StringBuilder("delete file "));
            }
            new File(this.R3).delete();
        }
        MediaController.z().j(true);
        iu6 d0 = iu6.d0(this.R);
        long j = this.F3;
        zv1 zv1Var = this.E3;
        d0.E1(j, (zv1Var == null || !zv1Var.x4) ? 0L : zv1Var.c(), null);
        MediaController.z().F0(0, 0, false, false);
        this.X1 = 0L;
        P0(false);
        P(true);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final void D2(int i) {
        ImageView imageView;
        dy1 dy1Var;
        int L;
        dy1 dy1Var2;
        wx1 wx1Var;
        int L2;
        a aVar;
        this.t7 = i;
        if (this.F0 != null) {
            s67 s67Var = this.O2;
            if (s67Var == null || s67Var.o5()) {
                FrameLayout.LayoutParams layoutParams = (FrameLayout.LayoutParams) this.F0.getLayoutParams();
                int i2 = layoutParams.rightMargin;
                boolean z = this.k6;
                cy1 cy1Var = this.K0;
                if (z && this.b8) {
                    layoutParams.rightMargin = Math.max(0, cy1Var.l() - hm.L(44.0f)) + hm.L(this.m5 ? 50.0f : 2.0f);
                } else if ((i == 1 || i == 2) && !s0()) {
                    wx1 wx1Var2 = this.m2;
                    if (wx1Var2 == null || wx1Var2.getVisibility() != 0 || (dy1Var2 = this.y2) == null || dy1Var2.getVisibility() != 0 || (wx1Var = this.g2) == null || wx1Var.getVisibility() != 0) {
                        wx1 wx1Var3 = this.m2;
                        if ((wx1Var3 == null || wx1Var3.getVisibility() != 0) && (((imageView = this.x2) == null || imageView.getVisibility() != 0) && ((dy1Var = this.y2) == null || dy1Var.getTag() == null))) {
                            L = hm.L(50.0f);
                            layoutParams.rightMargin = L;
                        } else {
                            L = hm.L(98.0f);
                            layoutParams.rightMargin = L;
                        }
                    } else {
                        L = hm.L(146.0f);
                        layoutParams.rightMargin = L;
                    }
                    if (this.m5) {
                        layoutParams.rightMargin = hm.L(48.0f) + L;
                    }
                } else {
                    dy1 dy1Var3 = this.y2;
                    if (dy1Var3 == null || dy1Var3.getTag() == null) {
                        layoutParams.rightMargin = hm.L(2.0f);
                    } else {
                        layoutParams.rightMargin = hm.L(50.0f);
                    }
                }
                if (s0() || (k0() && this.u3)) {
                    ty1 ty1Var = this.F0;
                    View view = ty1Var == null ? null : (View) ty1Var.getParent();
                    if (view == null || view.getWidth() == 0 || (aVar = this.a1) == null || aVar.getWidth() == 0) {
                        L2 = hm.L(28.0f);
                    } else {
                        view.getLocationInWindow(new int[2]);
                        aVar.getLocationInWindow(new int[2]);
                        L2 = Math.max(hm.L(2.0f), Math.round((view.getWidth() + r6[0]) - ((((aVar.getWidth() / 2.0f) + (r3[0] - aVar.getTranslationX())) - hm.N(41.0f)) - hm.L(8.0f))));
                    }
                    layoutParams.rightMargin = L2;
                }
                if (S0()) {
                    layoutParams.rightMargin = hm.L(14.0f) - hm.L(44.0f);
                } else {
                    layoutParams.rightMargin = Math.max(layoutParams.rightMargin, Math.max(0, cy1Var.l() - hm.L(44.0f)));
                    cy1 cy1Var2 = this.u2;
                    if (cy1Var2 != null && cy1Var2.getVisibility() == 0) {
                        layoutParams.rightMargin = Math.max(layoutParams.rightMargin, Math.max(0, this.u2.l() - hm.L(44.0f)));
                    }
                }
                if (i2 != layoutParams.rightMargin) {
                    this.F0.setLayoutParams(layoutParams);
                }
                sx1 sx1Var = this.f1;
                if (sx1Var != null) {
                    FrameLayout.LayoutParams layoutParams2 = (FrameLayout.LayoutParams) sx1Var.getLayoutParams();
                    layoutParams2.rightMargin = this.O2 == null ? b10.d(44.0f, cy1Var.l(), 0) : 0;
                    this.f1.setLayoutParams(layoutParams2);
                }
            }
        }
    }

    public final boolean E() {
        ty1 ty1Var;
        Editable text;
        zv1 zv1Var = this.E3;
        if (zv1Var == null || zv1Var.x() || this.k6) {
            return false;
        }
        io3 io3Var = this.j1;
        if (io3Var == null || !io3Var.q()) {
            return this.s2 ? this.t2 != null : (this.Q3 != null || (ty1Var = this.F0) == null || (text = ty1Var.getText()) == null || TextUtils.isEmpty(text.toString().trim())) ? false : true;
        }
        return false;
    }

    public final wqc E0() {
        wqc wqcVar = this.r1;
        if (wqcVar != null) {
            return wqcVar;
        }
        wqc wqcVar2 = new wqc(getContext(), new c(this));
        this.r1 = wqcVar2;
        return wqcVar2;
    }

    public final void E1(TL_iv.RichMessage richMessage) {
        zv1 zv1Var = this.E3;
        if (zv1Var != null) {
            iu6.d0(this.R).U1(zv1Var.a(), zv1Var.N5(zv1Var.F5), "", null, null, null, null, 0L, false, false, richMessage);
        }
        setRichDraftPreview(richMessage);
    }

    /* JADX WARN: Code restructure failed: missing block: B:29:0x00a5, code lost:
    
        if (ye7.t1(r14.R).Y3.getBoolean("show_gift_for_" + r14.E3.a(), true) == false) goto L33;
     */
    /* JADX WARN: Code restructure failed: missing block: B:57:0x00db, code lost:
    
        if (ye7.t1(r14.R).Y3.getBoolean(java.util.Calendar.getInstance().get(1) + "show_gift_for_" + r14.E3.a(), true) == false) goto L37;
     */
    /* JADX WARN: Code restructure failed: missing block: B:62:0x00e5, code lost:
    
        if (r2.display_gifts_button == false) goto L57;
     */
    /* JADX WARN: Code restructure failed: missing block: B:72:0x00f9, code lost:
    
        if (r0.disallow_unique_stargifts != false) goto L57;
     */
    /* JADX WARN: Removed duplicated region for block: B:51:0x0195  */
    /* JADX WARN: Removed duplicated region for block: B:53:? A[RETURN, SYNTHETIC] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void E2(boolean z) {
        boolean z2;
        wqb wqbVar;
        ei5 ei5Var;
        TLRPC.UserFull userFull = getParentFragment() == null ? null : getParentFragment().s8;
        TLRPC.UserFull Z1 = ye7.t1(this.R).Z1(aec.h(this.R).e());
        TLRPC.User i = getParentFragment() == null ? null : getParentFragment().i();
        byte b = 1;
        if (!ye7.t1(this.R).O3() && getParentFragment() != null && i != null) {
            boolean z3 = f21.a;
            if ((!nec.D(i) || (Z1 != null && Z1.display_gifts_button)) && !nec.v(i) && !ye7.L2(i) && userFull != null) {
                if (!i.premium && ye7.t1(this.R).m4.K0.f && ye7.t1(this.R).m4.J0.f) {
                }
                if (pk0.e(userFull.birthday)) {
                }
                if (!userFull.display_gifts_button) {
                    if (Z1 != null) {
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
                zv1 zv1Var = this.E3;
                if (zv1Var != null && zv1Var.g4 == 0) {
                    z2 = true;
                    if (!z2 && (ei5Var = this.M) != null) {
                        ei5Var.f(true);
                    }
                    if (z2 && this.z2 == null) {
                        return;
                    }
                    wqbVar = this.K4;
                    if (this.z2 == null && this.E3 != null) {
                        wx1 wx1Var = new wx1(this, getContext(), b);
                        this.z2 = wx1Var;
                        wx1Var.setImageResource(R.drawable.msg_input_gift);
                        asb.s(this.z2, brb.Nl, wqbVar, PorterDuff.Mode.MULTIPLY);
                        this.z2.setVisibility(8);
                        this.z2.setContentDescription(nd6.M0(2131749437, null));
                        this.z2.setScaleType(ImageView.ScaleType.CENTER);
                        wx1 wx1Var2 = this.z2;
                        int i2 = brb.i6;
                        asb.R(wx1Var2, brb.f0(J0(i2), 1, -1), null, asb.M(i2), wqbVar);
                        this.e2.addView(this.z2, 0, dve.e(44, 44, 21));
                        this.z2.setOnClickListener(new sw1(this, (byte) 20));
                    }
                    hm.S3(this.z2, z2, 1.0f, true, 1.0f, z, new tw1(this, (byte) 7));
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
            ei5Var.f(true);
        }
        if (z2) {
        }
        wqbVar = this.K4;
        if (this.z2 == null) {
            wx1 wx1Var3 = new wx1(this, getContext(), b);
            this.z2 = wx1Var3;
            wx1Var3.setImageResource(R.drawable.msg_input_gift);
            asb.s(this.z2, brb.Nl, wqbVar, PorterDuff.Mode.MULTIPLY);
            this.z2.setVisibility(8);
            this.z2.setContentDescription(nd6.M0(2131749437, null));
            this.z2.setScaleType(ImageView.ScaleType.CENTER);
            wx1 wx1Var22 = this.z2;
            int i22 = brb.i6;
            asb.R(wx1Var22, brb.f0(J0(i22), 1, -1), null, asb.M(i22), wqbVar);
            this.e2.addView(this.z2, 0, dve.e(44, 44, 21));
            this.z2.setOnClickListener(new sw1(this, (byte) 20));
        }
        hm.S3(this.z2, z2, 1.0f, true, 1.0f, z, new tw1(this, (byte) 7));
        if (z2) {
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
        Z0();
        if (this.e2 != null) {
            this.y = 0.0f;
            w2();
        }
        SlideTextView slideTextView = this.Z1;
        if (slideTextView != null) {
            slideTextView.setCancelToProgress(0.0f);
        }
        this.O3.a();
        M2(true);
    }

    public final void F1(SpannableStringBuilder spannableStringBuilder, boolean z, int i, int i2) {
        if (this.F0 == null) {
            return;
        }
        SpannableStringBuilder spannableStringBuilder2 = new SpannableStringBuilder(spannableStringBuilder);
        uw3.m(spannableStringBuilder2, this.F0.getPaint().getFontMetricsInt(), false, null, 0);
        hn[] hnVarArr = (hn[]) spannableStringBuilder2.getSpans(0, spannableStringBuilder2.length(), hn.class);
        if (hnVarArr != null) {
            for (hn hnVar : hnVarArr) {
                hnVar.applyFontMetrics(this.F0.getPaint().getFontMetricsInt(), wm.f());
            }
        }
        g49.c(spannableStringBuilder2);
        T();
        setFieldText(spannableStringBuilder2);
        H1(z, i, i2, 0L, true);
    }

    public final void F2() {
        ty1 ty1Var = this.F0;
        if (ty1Var != null) {
            ty1Var.setTranslationX(this.I + this.H);
        }
    }

    public final void G() {
        if (this.T2 && this.d1) {
            this.O3.H1(5, 0, this.P ? Integer.MAX_VALUE : 0, this.w7, 0L, true);
            this.w7 = 0L;
            this.K0.setEffect(0L);
        } else {
            this.O3.v0(0);
            MediaController.z().F0(0, 0, false, false);
        }
        this.u3 = false;
        H2(2, true);
    }

    public final db2 G0() {
        for (ViewParent parent = getParent(); parent != null; parent = parent.getParent()) {
            if (parent instanceof db2) {
                return (db2) parent;
            }
        }
        return null;
    }

    /* JADX WARN: Code restructure failed: missing block: B:35:0x006e, code lost:
    
        if (r7 == false) goto L37;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public boolean G1() {
        fd b;
        io3 io3Var = this.j1;
        byte b2 = 0;
        if (io3Var != null && io3Var.r == 4) {
            return false;
        }
        boolean z = this.C6;
        zv1 zv1Var = this.E3;
        if (!z) {
            if (this.B6) {
                return true;
            }
            if (this.F0 != null && this.O2 == null && !this.s2 && !c() && ((zv1Var == null || !zv1Var.x()) && (b = gd.b(this.R, l())) != null)) {
                Editable text = this.F0.getText();
                String obj = text == null ? "" : text.toString();
                if (!TextUtils.isEmpty(obj.trim()) && !obj.trim().startsWith("/")) {
                    String str = this.P6;
                    if (str != null) {
                        boolean equals = str.equals(obj);
                        this.P6 = null;
                    }
                    u2();
                    this.B6 = true;
                    ed edVar = this.y6;
                    if (edVar != null) {
                        if (!edVar.d) {
                            edVar.d = true;
                            edVar.d();
                        }
                        this.y6.e(true);
                    }
                    SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder(text);
                    int i = this.R;
                    wf2 wf2Var = new wf2((Object) this, (Object) obj, (byte) 10);
                    TLRPC.TL_textWithEntities tL_textWithEntities = new TLRPC.TL_textWithEntities();
                    CharSequence[] charSequenceArr = {spannableStringBuilder};
                    tL_textWithEntities.entities = iu6.d0(i).Y(charSequenceArr, true, true);
                    CharSequence charSequence = charSequenceArr[0];
                    tL_textWithEntities.text = charSequence != null ? charSequence.toString() : "";
                    TLRPC.TL_messages_composeMessageWithAI tL_messages_composeMessageWithAI = new TLRPC.TL_messages_composeMessageWithAI();
                    tL_messages_composeMessageWithAI.text = tL_textWithEntities;
                    tL_messages_composeMessageWithAI.proofread = b.a;
                    tL_messages_composeMessageWithAI.emojify = b.b;
                    tL_messages_composeMessageWithAI.translate_to_lang = b.c;
                    TL_aicompose.InputAiComposeTone inputAiComposeTone = b.d;
                    if (!(inputAiComposeTone instanceof TL_aicompose.inputAiComposeToneSingleUse)) {
                        inputAiComposeTone = gd.d(inputAiComposeTone);
                    }
                    tL_messages_composeMessageWithAI.tone = inputAiComposeTone;
                    this.A6 = ConnectionsManager.getInstance(i).sendRequestTyped(tL_messages_composeMessageWithAI, new lc(b2), new c(wf2Var, (byte) 8));
                    return true;
                }
            }
        }
        boolean z2 = this.s2;
        wqb wqbVar = this.K4;
        if (z2 && !aec.h(this.R).p()) {
            qj9.r0(wqbVar, getContext(), new ix1(this, (byte) 16), new ix1(this, (byte) 17));
            return true;
        }
        if (!c()) {
            return H1(true, 0, 0, 0L, true);
        }
        jk.J(this.D3, zv1Var.a(), new fy1(this, (byte) 3), wqbVar);
        return true;
    }

    public final void G2(TLRPC.Chat chat, TLRPC.UserFull userFull) {
        mz1 mz1Var;
        this.B0 = false;
        boolean z = true;
        this.b = true;
        this.A0 = true;
        this.y0 = true;
        this.z0 = true;
        if (chat != null) {
            this.b1 = (de2.v(chat) || (de2.s(chat) && this.T2)) ? false : true;
            this.b = de2.t(chat);
            boolean q = de2.q(chat);
            this.A0 = q;
            boolean z2 = (this.b || q) ? false : true;
            this.B0 = z2;
            this.n = z2 ? 0.5f : 1.0f;
            B2();
            if (!this.B0 && (mz1Var = this.V0) != null) {
                mz1Var.J(-this.F3, !this.A0, !this.b);
            }
            this.y0 = de2.s(chat);
            this.z0 = de2.v(chat);
        } else if (userFull != null) {
            this.b1 = userFull.voice_messages_forbidden;
            this.L = userFull;
        }
        if (chat != null || userFull != null) {
            this.n1 = this.b1;
            this.k1 = chat != null ? !de2.v(chat) : userFull.voice_messages_forbidden;
            this.o1 = chat != null && de2.s(chat) && this.T2;
        }
        boolean z3 = this.k1 && this.A0 && !this.b8 && zle.a(getContext());
        this.l1 = z3;
        this.b1 = this.n1 && !z3;
        m0();
        if (this.k1 && !this.m1) {
            this.m1 = true;
            DictationAsr.i(this.q1);
            if (!xo3.h()) {
                xo3.j();
            }
        }
        float f = this.b1 ? 0.5f : 1.0f;
        a aVar = this.a1;
        aVar.setAlpha(f);
        aVar.invalidate();
        PorterDuffColorFilter porterDuffColorFilter = new PorterDuffColorFilter(this.b1 ? J0(brb.Nl) : -1, PorterDuff.Mode.SRC_IN);
        ay1 ay1Var = this.c1;
        ay1Var.setColorFilter(porterDuffColorFilter);
        ay1Var.invalidate();
        C2(false);
        boolean z4 = this.d1;
        if (!this.y0 && z4) {
            z4 = false;
        }
        if (this.l1 && this.o1) {
            z4 = ye7.f1().getBoolean("currentModeVideo", false);
        }
        if (this.z0 || z4 || this.l1) {
            z = z4;
        } else if (!this.T2) {
            z = false;
        }
        if (this.l1 && !this.o1) {
            z = false;
        }
        Z1(z, false);
        zz1 zz1Var = this.a2;
        if (zz1Var != null) {
            zz1Var.d(k0());
        }
        ay1Var.invalidate();
    }

    public final void H() {
        wx1 wx1Var;
        zv1 zv1Var;
        if (this.M != null || (wx1Var = this.z2) == null || wx1Var.getRight() == 0 || (zv1Var = this.E3) == null || !pk0.d(zv1Var.s8)) {
            return;
        }
        if (ye7.t1(this.R).Y3.getBoolean(Calendar.getInstance().get(1) + "bdayhint_" + zv1Var.a(), true)) {
            ye7.t1(this.R).Y3.edit().putBoolean(Calendar.getInstance().get(1) + "bdayhint_" + zv1Var.a(), false).apply();
            ei5 ei5Var = new ei5(getContext(), 3);
            this.M = ei5Var;
            ei5Var.r(13.0f);
            setHintGlass(this.M);
            this.M.q(true);
            J1();
            this.M.setPadding(hm.L(12.0f), 0, hm.L(12.0f), 0);
            this.M.p(1.0f, -((getWidth() - hm.L(12.0f)) - ((this.z2.getMeasuredWidth() / 2.0f) + (this.z2.getX() + (this.e2.getX() + this.n2.getX())))));
            addView(this.M, dve.d(-1, 200.0f, 48, 0.0f, -192.0f, 0.0f, 0.0f));
            ei5 ei5Var2 = this.M;
            ei5Var2.r0 = new ix1(this, (byte) 25);
            ei5Var2.d = 8000L;
            ei5Var2.w();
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

    /*  JADX ERROR: JadxRuntimeException in pass: IfRegionVisitor
        jadx.core.utils.exceptions.JadxRuntimeException: Can't remove SSA var: r11v37 org.telegram.ui.Components.ChatActivityEnterView, still in use, count: 2, list:
          (r11v37 org.telegram.ui.Components.ChatActivityEnterView) from 0x00ee: INVOKE 
          (r11v37 org.telegram.ui.Components.ChatActivityEnterView)
          (wrap:yw1:0x00ea: CONSTRUCTOR 
          (r37v0 'this' org.telegram.ui.Components.ChatActivityEnterView A[IMMUTABLE_TYPE, THIS])
          (r38v0 boolean)
          (r39v0 int)
          (r40v0 int)
          (r41v0 long)
         A[MD:(org.telegram.ui.Components.ChatActivityEnterView, boolean, int, int, long):void (m), WRAPPED] (LINE:235) call: yw1.<init>(org.telegram.ui.Components.ChatActivityEnterView, boolean, int, int, long):void type: CONSTRUCTOR)
         VIRTUAL call: org.telegram.ui.Components.ChatActivityEnterView.i2(java.lang.Runnable):boolean A[MD:(java.lang.Runnable):boolean (m), WRAPPED] (LINE:239)
          (r11v37 org.telegram.ui.Components.ChatActivityEnterView) from 0x00f7: PHI (r11v1 org.telegram.ui.Components.ChatActivityEnterView) = (r11v0 org.telegram.ui.Components.ChatActivityEnterView), (r11v37 org.telegram.ui.Components.ChatActivityEnterView) binds: [B:350:0x00f6, B:60:0x00f2] A[DONT_GENERATE, DONT_INLINE]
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
    /* JADX WARN: Removed duplicated region for block: B:263:0x066d A[LOOP:1: B:202:0x0404->B:263:0x066d, LOOP_END] */
    /* JADX WARN: Removed duplicated region for block: B:264:0x0606 A[EDGE_INSN: B:264:0x0606->B:265:0x0606 BREAK  A[LOOP:1: B:202:0x0404->B:263:0x066d], SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:289:0x059d  */
    /* JADX WARN: Removed duplicated region for block: B:290:0x05a3  */
    /* JADX WARN: Removed duplicated region for block: B:310:0x054d  */
    /* JADX WARN: Type inference failed for: r0v0 */
    /* JADX WARN: Type inference failed for: r0v1 */
    /* JADX WARN: Type inference failed for: r0v72 */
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
    /* JADX WARN: Type inference failed for: r3v9, types: [org.telegram.tgnet.TLRPC$WebPage, s67] */
    /* JADX WARN: Type inference failed for: r5v2 */
    /* JADX WARN: Type inference failed for: r5v8 */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public boolean H1(final boolean r38, final int r39, final int r40, long r41, boolean r43) {
        /*
            Method dump skipped, instructions count: 1692
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: org.telegram.ui.Components.ChatActivityEnterView.H1(boolean, int, int, long, boolean):boolean");
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:190:0x12c5  */
    /* JADX WARN: Type inference failed for: r0v24, types: [u02] */
    /* JADX WARN: Type inference failed for: r13v11 */
    /* JADX WARN: Type inference failed for: r13v8 */
    /* JADX WARN: Type inference failed for: r38v2 */
    /* JADX WARN: Type inference failed for: r38v3 */
    /* JADX WARN: Type inference failed for: r38v4 */
    /* JADX WARN: Type inference failed for: r38v6 */
    /* JADX WARN: Type inference failed for: r38v7 */
    /* JADX WARN: Type inference failed for: r38v8 */
    /* JADX WARN: Type inference failed for: r41v0, types: [byte, int] */
    /* JADX WARN: Type inference failed for: r4v100, types: [u02] */
    /* JADX WARN: Type inference failed for: r7v6 */
    /* JADX WARN: Type inference failed for: r7v7, types: [boolean, int] */
    /* JADX WARN: Type inference failed for: r7v8 */
    /* JADX WARN: Type inference failed for: r9v58 */
    /* JADX WARN: Type inference failed for: r9v59, types: [boolean, int] */
    /* JADX WARN: Type inference failed for: r9v61 */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public void H2(int i, boolean z) {
        boolean z2;
        char c;
        d02 d02Var;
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
        d02 d02Var2;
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
        f02 f02Var = f02.a;
        f02 f02Var2 = f02.b;
        Float valueOf = Float.valueOf(0.0f);
        this.H1 = SystemClock.uptimeMillis() + 1500;
        T2(i);
        Runnable runnable = this.g0;
        if (runnable != null) {
            hm.r(runnable);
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
                this.u7 = i;
                return;
            }
            boolean z7 = this.u7 == 3;
            if (!z7) {
                this.P = false;
                l lVar = this.D2;
                if (lVar != null) {
                    lVar.E.f(1, false, false);
                }
                iu6 d0 = iu6.d0(this.R);
                long j = this.F3;
                zv1 zv1Var = this.E3;
                d0.h2(j, (zv1Var == null || !zv1Var.x4) ? 0L : zv1Var.c(), this.P);
                this.X1 = 0L;
            }
            d0();
            this.l3 = true;
            mz1 mz1Var = this.V0;
            if (mz1Var != null) {
                mz1Var.setEnabled(false);
            }
            try {
                if (this.f3 == null) {
                    PowerManager.WakeLock newWakeLock = ((PowerManager) org.telegram.messenger.a.b.getSystemService("power")).newWakeLock(536870918, "telegram:audio_record_lock");
                    this.f3 = newWakeLock;
                    newWakeLock.acquire();
                }
            } catch (Exception e) {
                fd4.f(e);
            }
            hm.d2(this.D3);
            xz1 xz1Var = this.O3;
            if (xz1Var != null) {
                xz1Var.v0(0);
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
            zz1 zz1Var = this.a2;
            if (zz1Var != null) {
                zz1Var.c();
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
            zz1 zz1Var2 = this.a2;
            if (zz1Var2 != null) {
                zz1Var2.d(k0());
            }
            this.Z0.setTranslationX(hm.L(20.0f));
            this.Z0.setAlpha(0.0f);
            byte b = this.u7;
            SlideTextView slideTextView2 = this.Z1;
            if (b != 3) {
                slideTextView2.setTranslationX(hm.L(20.0f));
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
            this.C2.h(this.u7 == 3);
            this.Z2 = false;
            Z0();
            AnimatorSet animatorSet3 = new AnimatorSet();
            animatorSet3.playTogether(ObjectAnimator.ofFloat(this.R0, this.N4, 0.0f), ObjectAnimator.ofFloat(this.R0, this.P4, 0.0f), ObjectAnimator.ofFloat(this.a2, (Property<zz1, Float>) property4, 1.0f), ObjectAnimator.ofFloat(this.a2, (Property<zz1, Float>) property3, 1.0f), ObjectAnimator.ofFloat(this.Z0, (Property<d02, Float>) property, 0.0f), ObjectAnimator.ofFloat(this.Z0, (Property<d02, Float>) property2, 1.0f));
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
            eq0 eq0Var = this.m0;
            if (eq0Var != null) {
                animatorSet3.playTogether(ObjectAnimator.ofFloat(eq0Var, (Property<eq0, Float>) property4, f4), ObjectAnimator.ofFloat(this.m0, (Property<eq0, Float>) property3, f4), ObjectAnimator.ofFloat(this.m0, (Property<eq0, Float>) property2, f4));
            }
            AnimatorSet animatorSet4 = new AnimatorSet();
            animatorSet4.playTogether(ObjectAnimator.ofFloat(this.F0, (Property<ty1, Float>) property2, k0() ? 1.0f : 0.0f), ObjectAnimator.ofFloat(this.f1, (Property<sx1, Float>) property2, 1.0f));
            if (!k0()) {
                animatorSet4.playTogether(ObjectAnimator.ofFloat(this.F0, this.R4, hm.L(20.0f)));
            }
            if (z7) {
                animatorSet4.playTogether(ObjectAnimator.ofFloat(this.i1, (Property<m89, Float>) property2, 0.0f));
                animatorSet4.playTogether(ObjectAnimator.ofFloat(this.h1, (Property<t49, Float>) property2, 0.0f));
                animatorSet4.playTogether(ObjectAnimator.ofFloat(this.h1, (Property<t49, Float>) property3, 0.0f));
                animatorSet4.playTogether(ObjectAnimator.ofFloat(this.h1, (Property<t49, Float>) property4, 0.0f));
                animatorSet4.playTogether(ObjectAnimator.ofFloat(this.g1, (Property<sjc, Float>) property2, 0.0f));
            }
            if (this.y2 != null) {
                animatorSet4.playTogether(n(hm.L(30.0f)), ObjectAnimator.ofFloat(this.y2, (Property<dy1, Float>) property2, 0.0f));
            }
            qrb qrbVar = this.e2;
            if (qrbVar != null) {
                animatorSet4.playTogether(ObjectAnimator.ofFloat(qrbVar, this.Q4, hm.L(30.0f)), ObjectAnimator.ofFloat(this.e2, this.O4, 0.0f));
                ViewPropertyAnimator viewPropertyAnimator = this.f2;
                if (viewPropertyAnimator != null) {
                    viewPropertyAnimator.cancel();
                    this.f2 = null;
                }
                wx1 wx1Var = this.g2;
                this.k2 = 0.0f;
                animatorSet4.playTogether(ObjectAnimator.ofFloat(wx1Var, (Property<wx1, Float>) property2, 0.0f), ObjectAnimator.ofFloat(this.g2, (Property<wx1, Float>) property3, 0.5f), ObjectAnimator.ofFloat(this.g2, (Property<wx1, Float>) property4, 0.5f));
            }
            u02 u02Var = this.R7;
            if (u02Var != null) {
                u02Var.e(0, false, true);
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
                    fd4.f(e2);
                }
            }
            hm.K3(this.D3);
            this.b4 = false;
            if (!this.l3) {
                this.u7 = i;
                return;
            }
            f02 f02Var3 = f02Var;
            this.S.b().P4(this.F3, getThreadMessageId());
            this.l3 = false;
            mz1 mz1Var2 = this.V0;
            if (mz1Var2 != null) {
                mz1Var2.setEnabled(true);
            }
            AnimatorSet animatorSet5 = this.i3;
            if (animatorSet5 != null) {
                z2 = animatorSet5.isRunning();
                ay1 ay1Var = this.c1;
                if (ay1Var != null) {
                    ay1Var.setScaleX(1.0f);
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
            ty1 ty1Var = this.F0;
            if (ty1Var != null) {
                ty1Var.setVisibility(0);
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
                        m89 m89Var = this.i1;
                        if (m89Var != null) {
                            m89Var.setVisibility(8);
                        }
                        sx1 sx1Var = this.f1;
                        if (sx1Var != null) {
                            sx1Var.setAlpha(1.0f);
                            this.f1.setVisibility(0);
                        }
                        t49 t49Var = this.h1;
                        if (t49Var != null) {
                            t49Var.setProgress(0.0f);
                            this.h1.i();
                        }
                        f3 = 1.0f;
                    } else {
                        sjc sjcVar = this.g1;
                        if (sjcVar != null) {
                            sjcVar.setVisibility(8);
                            Z0();
                        }
                        sx1 sx1Var2 = this.f1;
                        if (sx1Var2 != null) {
                            sx1Var2.setVisibility(0);
                            f3 = 1.0f;
                            this.f1.setAlpha(1.0f);
                        } else {
                            f3 = 1.0f;
                        }
                        m89 m89Var2 = this.i1;
                        if (m89Var2 != null) {
                            m89Var2.setVisibility(0);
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
                    t49 t49Var2 = this.h1;
                    if (t49Var2 != null) {
                        t49Var2.setAlpha(0.0f);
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
                        FrameLayout.LayoutParams layoutParams2 = new FrameLayout.LayoutParams(viewGroup.getMeasuredWidth() - (this.O2 == null ? b10.d(44.0f, this.K0.l(), 0) : 0), hm.L(44.0f));
                        layoutParams2.gravity = 80;
                        layoutParams2.leftMargin = hm.L(7.0f);
                        layoutParams2.rightMargin = hm.L(7.0f);
                        this.b2.addView(this.f1, layoutParams2);
                        this.g1.setVisibility(8);
                    }
                    Z0();
                    AnimatorSet animatorSet7 = new AnimatorSet();
                    if (z) {
                        this.i1.setAllowDraw(false);
                        ValueAnimator ofFloat = ValueAnimator.ofFloat(0.0f, 1.0f);
                        ofFloat.addUpdateListener(new tw1(this, b2));
                        ofFloat.addListener(new i(this));
                        ofFloat.setDuration(this.d1 ? 490L : this.J1 ? 560L : 580L);
                        if (this.J1 && !this.d1) {
                            ofFloat.setInterpolator(new LinearInterpolator());
                        }
                        AnimatorSet animatorSet8 = new AnimatorSet();
                        ObjectAnimator ofFloat2 = ObjectAnimator.ofFloat(this.a2, (Property<zz1, Float>) property4, 0.0f);
                        ObjectAnimator ofFloat3 = ObjectAnimator.ofFloat(this.a2, (Property<zz1, Float>) property3, 0.0f);
                        ObjectAnimator ofFloat4 = ObjectAnimator.ofFloat(this.Z0, (Property<d02, Float>) property2, 0.0f);
                        ObjectAnimator ofFloat5 = ObjectAnimator.ofFloat(this.Z0, (Property<d02, Float>) property, -hm.L(20.0f));
                        ObjectAnimator ofFloat6 = ObjectAnimator.ofFloat(this.Z1, (Property<SlideTextView, Float>) property2, 0.0f);
                        ObjectAnimator ofFloat7 = ObjectAnimator.ofFloat(this.h1, (Property<t49, Float>) property2, 1.0f);
                        ObjectAnimator ofFloat8 = ObjectAnimator.ofFloat(this.h1, (Property<t49, Float>) property4, 1.0f);
                        ObjectAnimator ofFloat9 = ObjectAnimator.ofFloat(this.h1, (Property<t49, Float>) property3, 1.0f);
                        ObjectAnimator ofFloat10 = ObjectAnimator.ofFloat(this.R0, this.N4, 0.0f);
                        ObjectAnimator ofFloat11 = ObjectAnimator.ofFloat(this.R0, this.P4, 0.0f);
                        ObjectAnimator ofFloat12 = ObjectAnimator.ofFloat(this.F0, (Property<ty1, Float>) property2, 0.0f);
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
                        t49 t49Var3 = this.h1;
                        if (t49Var3 != null) {
                            t49Var3.setAlpha(0.0f);
                            this.h1.setScaleX(0.0f);
                            this.h1.setScaleY(0.0f);
                        }
                        if (this.c1 != null) {
                            i8 = 1;
                            animatorSet8.playTogether(ObjectAnimator.ofFloat(this.a1, (Property<a, Float>) property2, 1.0f), ObjectAnimator.ofFloat(this.a1, (Property<a, Float>) property3, 1.0f), ObjectAnimator.ofFloat(this.a1, (Property<a, Float>) property4, 1.0f));
                            ay1 ay1Var2 = this.c1;
                            if (this.d1) {
                                f02Var3 = f02Var2;
                            }
                            ay1Var2.j(f02Var3, true);
                        } else {
                            i8 = 1;
                        }
                        eq0 eq0Var2 = this.m0;
                        if (eq0Var2 != null) {
                            float[] fArr = new float[i8];
                            fArr[0] = 0.0f;
                            ObjectAnimator ofFloat13 = ObjectAnimator.ofFloat(eq0Var2, (Property<eq0, Float>) property2, fArr);
                            eq0 eq0Var3 = this.m0;
                            float[] fArr2 = new float[i8];
                            fArr2[0] = 0.0f;
                            ObjectAnimator ofFloat14 = ObjectAnimator.ofFloat(eq0Var3, (Property<eq0, Float>) property3, fArr2);
                            eq0 eq0Var4 = this.m0;
                            float[] fArr3 = new float[i8];
                            fArr3[0] = 0.0f;
                            ObjectAnimator ofFloat15 = ObjectAnimator.ofFloat(eq0Var4, (Property<eq0, Float>) property4, fArr3);
                            Animator[] animatorArr2 = new Animator[3];
                            animatorArr2[0] = ofFloat13;
                            animatorArr2[i8] = ofFloat14;
                            animatorArr2[2] = ofFloat15;
                            animatorSet8.playTogether(animatorArr2);
                        }
                        animatorSet8.addListener(new qx1(this, (byte) 11));
                        boolean z8 = this.J1 && !this.d1;
                        animatorSet8.setDuration(z8 ? 120L : 150L);
                        animatorSet8.setStartDelay(z8 ? 0L : 150L);
                        if (this.d1) {
                            this.g1.setAlpha(0.0f);
                            c8 = 1;
                            c9 = 0;
                            animatorSet7.playTogether(ObjectAnimator.ofFloat(this.g1, (Property<sjc, Float>) property2, 1.0f));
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
                                float interpolation = r53.j.getInterpolation(Math.max(0.0f, ((f5 - 0.38f) - 0.25f) / 0.37f));
                                m89 m89Var3 = this.i1;
                                if (this.J1) {
                                    interpolation = 1.0f;
                                }
                                m89Var3.setAlpha(interpolation);
                                this.i1.invalidate();
                            }
                        }
                        this.a2.setScaleY(0.0f);
                        this.a2.setScaleX(0.0f);
                        this.Z0.setAlpha(0.0f);
                        this.Z0.setTranslationX(-hm.L(20.0f));
                        this.Z1.setAlpha(0.0f);
                        this.h1.setAlpha(1.0f);
                        this.h1.setScaleY(1.0f);
                        this.h1.setScaleX(1.0f);
                        this.N4.set(this.R0, valueOf);
                        this.P4.set(this.R0, valueOf);
                        this.F0.setAlpha(0.0f);
                        ay1 ay1Var3 = this.c1;
                        if (ay1Var3 != null) {
                            if (this.d1) {
                                f02Var3 = f02Var2;
                            }
                            ay1Var3.j(f02Var3, z);
                            this.a1.setAlpha(1.0f);
                            this.a1.setScaleX(1.0f);
                            this.a1.setScaleY(1.0f);
                        }
                        eq0 eq0Var5 = this.m0;
                        if (eq0Var5 != null) {
                            eq0Var5.setAlpha(0.0f);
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
                        B2();
                        Z0();
                    }
                } else if (i == 2 || i == 5) {
                    ay1 ay1Var4 = this.c1;
                    if (ay1Var4 != null) {
                        ay1Var4.setVisibility(0);
                    }
                    this.Z2 = true;
                    Z0();
                    ValueAnimator e0 = e0();
                    if (e0 != null) {
                        hm.d3(new ix1(this, (byte) 21), 80L);
                    }
                    AnimatorSet animatorSet10 = new AnimatorSet();
                    if (e0 == null) {
                        c3 = 0;
                        valueAnimator = e0;
                        i4 = 1;
                        animatorSet10.playTogether(ObjectAnimator.ofFloat(this.R0, this.N4, 1.0f), ObjectAnimator.ofFloat(this.R0, this.P4, this.B0 ? 0.5f : 1.0f), ObjectAnimator.ofFloat(this.a2, (Property<zz1, Float>) property4, 0.0f), ObjectAnimator.ofFloat(this.a2, (Property<zz1, Float>) property3, 0.0f));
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
                        ofFloat16.setInterpolator(r53.g);
                        AnimatorSet animatorSet11 = this.i3;
                        Animator[] animatorArr4 = new Animator[i9];
                        animatorArr4[c3] = ofFloat16;
                        animatorSet11.playTogether(animatorArr4);
                        this.D2.f();
                    }
                    eq0 eq0Var6 = this.m0;
                    if (eq0Var6 != null) {
                        float[] fArr5 = new float[i9];
                        fArr5[c3] = 1.0f;
                        ObjectAnimator ofFloat17 = ObjectAnimator.ofFloat(eq0Var6, (Property<eq0, Float>) property4, fArr5);
                        eq0 eq0Var7 = this.m0;
                        float[] fArr6 = new float[i9];
                        fArr6[c3] = 1.0f;
                        ObjectAnimator ofFloat18 = ObjectAnimator.ofFloat(eq0Var7, (Property<eq0, Float>) property3, fArr6);
                        eq0 eq0Var8 = this.m0;
                        float[] fArr7 = new float[i9];
                        fArr7[c3] = 1.0f;
                        ObjectAnimator ofFloat19 = ObjectAnimator.ofFloat(eq0Var8, (Property<eq0, Float>) property2, fArr7);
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
                        d02 d02Var3 = this.Z0;
                        float[] fArr9 = new float[i9];
                        fArr9[c3] = 0.0f;
                        ObjectAnimator ofFloat21 = ObjectAnimator.ofFloat(d02Var3, (Property<d02, Float>) property2, fArr9);
                        d02 d02Var4 = this.Z0;
                        float[] fArr10 = new float[i9];
                        fArr10[c3] = -hm.L(20.0f);
                        ObjectAnimator ofFloat22 = ObjectAnimator.ofFloat(d02Var4, (Property<d02, Float>) property, fArr10);
                        SlideTextView slideTextView6 = this.Z1;
                        float[] fArr11 = new float[i9];
                        fArr11[c3] = 0.0f;
                        ObjectAnimator ofFloat23 = ObjectAnimator.ofFloat(slideTextView6, (Property<SlideTextView, Float>) property2, fArr11);
                        SlideTextView slideTextView7 = this.Z1;
                        float[] fArr12 = new float[1];
                        fArr12[c3] = -hm.L(20.0f);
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
                        wx1 wx1Var2 = this.g2;
                        if (wx1Var2 != null && wx1Var2.getVisibility() == 0) {
                            this.g2.setScaleX(0.5f);
                            this.g2.setScaleY(0.5f);
                        }
                        wx1 wx1Var3 = this.m2;
                        if (wx1Var3 != null && wx1Var3.getVisibility() == 0) {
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
                            z1();
                            z5 = false;
                            animatorSet10.playTogether(ObjectAnimator.ofFloat(this.e2, this.O4, (S2() || this.X6) ? 0.0f : 1.0f), ObjectAnimator.ofFloat(this.e2, this.Q4, 0.0f));
                            animatorSet10.playTogether(y());
                            wx1 wx1Var4 = this.g2;
                            this.k2 = 1.0f;
                            r382 = true;
                            animatorSet10.playTogether(ObjectAnimator.ofFloat(wx1Var4, (Property<wx1, Float>) property2, 1.0f), ObjectAnimator.ofFloat(this.g2, (Property<wx1, Float>) property3, 1.0f), ObjectAnimator.ofFloat(this.g2, (Property<wx1, Float>) property4, 1.0f));
                        } else {
                            z5 = false;
                            r382 = true;
                        }
                        u02 u02Var2 = this.R7;
                        boolean z9 = z5;
                        int i10 = r382;
                        if (u02Var2 != null) {
                            u02Var2.e(z9 ? 1 : 0, z9, i10);
                        }
                        wx1 wx1Var5 = this.m2;
                        if (wx1Var5 != null) {
                            float[] fArr13 = new float[i10];
                            fArr13[z9 ? 1 : 0] = 1.0f;
                            ObjectAnimator ofFloat25 = ObjectAnimator.ofFloat(wx1Var5, (Property<wx1, Float>) property3, fArr13);
                            wx1 wx1Var6 = this.m2;
                            float[] fArr14 = new float[i10];
                            fArr14[z9 ? 1 : 0] = 1.0f;
                            ObjectAnimator ofFloat26 = ObjectAnimator.ofFloat(wx1Var6, (Property<wx1, Float>) property4, fArr14);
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
                            ay1 ay1Var5 = this.c1;
                            if (this.d1) {
                                f02Var3 = f02Var2;
                            }
                            ay1Var5.j(f02Var3, i10);
                        }
                        dy1 dy1Var = this.y2;
                        if (dy1Var != null) {
                            float[] fArr18 = new float[i10];
                            fArr18[0] = this.X6 ? 0.0f : 1.0f;
                            ObjectAnimator ofFloat30 = ObjectAnimator.ofFloat(dy1Var, (Property<dy1, Float>) property2, fArr18);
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
                            z1();
                            r38 = true;
                            animatorSet13.playTogether(ObjectAnimator.ofFloat(this.e2, this.Q4, 0.0f), ObjectAnimator.ofFloat(this.e2, this.O4, (S2() || this.X6) ? 0.0f : 1.0f));
                            animatorSet13.playTogether(y());
                            wx1 wx1Var7 = this.g2;
                            this.k2 = 1.0f;
                            z4 = false;
                            animatorSet13.playTogether(ObjectAnimator.ofFloat(wx1Var7, (Property<wx1, Float>) property2, 1.0f), ObjectAnimator.ofFloat(this.g2, (Property<wx1, Float>) property3, 1.0f), ObjectAnimator.ofFloat(this.g2, (Property<wx1, Float>) property4, 1.0f));
                        } else {
                            z4 = false;
                            r38 = true;
                        }
                        u02 u02Var3 = this.R7;
                        boolean z10 = z4;
                        int i11 = r38;
                        if (u02Var3 != null) {
                            u02Var3.e(z10 ? 1 : 0, z10, i11);
                        }
                        dy1 dy1Var2 = this.y2;
                        if (dy1Var2 != null) {
                            float[] fArr19 = new float[i11];
                            fArr19[z10 ? 1 : 0] = this.X6 ? 0.0f : 1.0f;
                            ObjectAnimator ofFloat31 = ObjectAnimator.ofFloat(dy1Var2, (Property<dy1, Float>) property2, fArr19);
                            ValueAnimator n2 = n(0.0f);
                            Animator[] animatorArr13 = new Animator[2];
                            animatorArr13[z10 ? 1 : 0] = ofFloat31;
                            animatorArr13[i11] = n2;
                            animatorSet13.playTogether(animatorArr13);
                        }
                        animatorSet13.setDuration(150L);
                        animatorSet13.setStartDelay(110L);
                        animatorSet13.addListener(new qx1(this, (byte) 12));
                        AnimatorSet animatorSet14 = this.i3;
                        Animator[] animatorArr14 = new Animator[i11];
                        animatorArr14[0] = animatorSet13;
                        animatorSet14.playTogether(animatorArr14);
                    }
                    animatorSet10.setDuration(150L);
                    animatorSet10.setStartDelay(this.D1 ? 0L : 700L);
                    animatorSet12.setDuration(this.D1 ? 110L : valueAnimator != null ? 140L : 200L);
                    animatorSet12.setStartDelay((this.D1 || valueAnimator != null) ? 0L : 200L);
                    if (valueAnimator == null || (d02Var2 = this.Z0) == null) {
                        i5 = 1;
                        c4 = 0;
                    } else {
                        d02Var2.animate().cancel();
                        this.Z0.setPivotX(0.0f);
                        this.Z0.setPivotY(r4.getHeight() / 2.0f);
                        AnimatorSet animatorSet15 = new AnimatorSet();
                        i5 = 1;
                        c4 = 0;
                        ObjectAnimator ofFloat32 = ObjectAnimator.ofFloat(this.Z0, (Property<d02, Float>) property2, 0.0f);
                        d02 d02Var5 = this.Z0;
                        animatorSet15.playTogether(ofFloat32, ObjectAnimator.ofFloat(d02Var5, (Property<d02, Float>) property, d02Var5.getTranslationX() - hm.L(6.0f)), ObjectAnimator.ofFloat(this.Z0, (Property<d02, Float>) property3, 0.94f), ObjectAnimator.ofFloat(this.Z0, (Property<d02, Float>) property4, 0.94f));
                        animatorSet15.setDuration(140L);
                        animatorSet15.setInterpolator(r53.g);
                        this.i3.playTogether(animatorSet15);
                    }
                    this.H = 0.0f;
                    F2();
                    ty1 ty1Var2 = this.F0;
                    float[] fArr20 = new float[i5];
                    fArr20[c4] = 1.0f;
                    ObjectAnimator ofFloat33 = ObjectAnimator.ofFloat(ty1Var2, (Property<ty1, Float>) property2, fArr20);
                    ofFloat33.setStartDelay(this.D1 ? 110L : this.s == 1.0f ? 300L : 700L);
                    ofFloat33.setDuration(200L);
                    if (valueAnimator != null) {
                        ofFloat33.setStartDelay((long) Math.max(300.0f, this.U5 - 120.0f));
                        ofFloat33.setDuration(320L);
                        ofFloat33.setInterpolator(r53.g);
                        i6 = 1;
                        c5 = 0;
                        this.i3.playTogether(valueAnimator);
                        AnimatorSet Y2 = Y2();
                        if (Y2 != null) {
                            this.i3.playTogether(Y2);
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
                        duration2.setInterpolator(r53.j);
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
                    zz1 zz1Var3 = this.a2;
                    if (zz1Var3 != null) {
                        if (this.D1) {
                            zz1Var3.setScaleX(0.0f);
                            this.a2.setScaleY(0.0f);
                        } else if (valueAnimator == null) {
                            zz1Var3.b();
                        }
                    }
                } else {
                    ay1 ay1Var6 = this.c1;
                    if (ay1Var6 != null) {
                        ay1Var6.setVisibility(0);
                    }
                    AnimatorSet animatorSet18 = new AnimatorSet();
                    animatorSet18.playTogether(ObjectAnimator.ofFloat(this.R0, this.N4, 1.0f), ObjectAnimator.ofFloat(this.R0, this.P4, this.B0 ? 0.5f : 1.0f), ObjectAnimator.ofFloat(this.a2, (Property<zz1, Float>) property4, 0.0f), ObjectAnimator.ofFloat(this.a2, (Property<zz1, Float>) property3, 0.0f), ObjectAnimator.ofFloat(this.a1, (Property<a, Float>) property2, 1.0f));
                    l lVar6 = this.D2;
                    if (lVar6 != null) {
                        animatorSet18.playTogether(ObjectAnimator.ofFloat(lVar6, (Property<l, Float>) property2, 0.0f));
                        this.D2.f();
                    }
                    eq0 eq0Var9 = this.m0;
                    if (eq0Var9 != null) {
                        f2 = 1.0f;
                        animatorSet18.playTogether(ObjectAnimator.ofFloat(eq0Var9, (Property<eq0, Float>) property4, 1.0f), ObjectAnimator.ofFloat(this.m0, (Property<eq0, Float>) property3, 1.0f), ObjectAnimator.ofFloat(this.m0, (Property<eq0, Float>) property2, 1.0f));
                    } else {
                        f2 = 1.0f;
                    }
                    ay1 ay1Var7 = this.c1;
                    if (ay1Var7 != null) {
                        ay1Var7.setScaleX(f2);
                        this.c1.setScaleY(f2);
                        animatorSet18.playTogether(ObjectAnimator.ofFloat(this.a1, (Property<a, Float>) property2, f2));
                        ay1 ay1Var8 = this.c1;
                        if (this.d1) {
                            f02Var3 = f02Var2;
                        }
                        ay1Var8.j(f02Var3, true);
                    }
                    if (this.e2 != null) {
                        ViewPropertyAnimator viewPropertyAnimator4 = this.f2;
                        if (viewPropertyAnimator4 != null) {
                            viewPropertyAnimator4.cancel();
                            this.f2 = null;
                        }
                        z1();
                        i7 = 1;
                        r9 = 0;
                        animatorSet18.playTogether(ObjectAnimator.ofFloat(this.e2, this.O4, (S2() || this.X6) ? 0.0f : 1.0f), ObjectAnimator.ofFloat(this.e2, this.Q4, 0.0f));
                        animatorSet18.playTogether(y());
                        wx1 wx1Var8 = this.g2;
                        this.k2 = 1.0f;
                        animatorSet18.playTogether(ObjectAnimator.ofFloat(wx1Var8, (Property<wx1, Float>) property2, 1.0f), ObjectAnimator.ofFloat(this.g2, (Property<wx1, Float>) property3, 1.0f), ObjectAnimator.ofFloat(this.g2, (Property<wx1, Float>) property4, 1.0f));
                    } else {
                        r9 = 0;
                        i7 = 1;
                    }
                    ?? r4 = this.R7;
                    if (r4 != 0) {
                        r4.e(r9, r9, i7);
                    }
                    dy1 dy1Var3 = this.y2;
                    if (dy1Var3 != null) {
                        float[] fArr24 = new float[i7];
                        fArr24[r9] = this.X6 ? 0.0f : 1.0f;
                        ObjectAnimator ofFloat35 = ObjectAnimator.ofFloat(dy1Var3, (Property<dy1, Float>) property2, fArr24);
                        ValueAnimator n3 = n(0.0f);
                        Animator[] animatorArr17 = new Animator[2];
                        animatorArr17[r9] = ofFloat35;
                        animatorArr17[i7] = n3;
                        animatorSet18.playTogether(animatorArr17);
                    }
                    animatorSet18.setDuration(150L);
                    animatorSet18.setStartDelay(200L);
                    AnimatorSet animatorSet19 = new AnimatorSet();
                    d02 d02Var6 = this.Z0;
                    float[] fArr25 = new float[i7];
                    fArr25[r9] = 0.0f;
                    ObjectAnimator ofFloat36 = ObjectAnimator.ofFloat(d02Var6, (Property<d02, Float>) property2, fArr25);
                    d02 d02Var7 = this.Z0;
                    float[] fArr26 = new float[i7];
                    fArr26[r9] = hm.L(40.0f);
                    ObjectAnimator ofFloat37 = ObjectAnimator.ofFloat(d02Var7, (Property<d02, Float>) property, fArr26);
                    SlideTextView slideTextView8 = this.Z1;
                    float[] fArr27 = new float[i7];
                    fArr27[r9] = 0.0f;
                    ObjectAnimator ofFloat38 = ObjectAnimator.ofFloat(slideTextView8, (Property<SlideTextView, Float>) property2, fArr27);
                    SlideTextView slideTextView9 = this.Z1;
                    float[] fArr28 = new float[i7];
                    fArr28[r9] = hm.L(40.0f);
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
                    F2();
                    ObjectAnimator ofFloat41 = ObjectAnimator.ofFloat(this.F0, (Property<ty1, Float>) property2, 1.0f);
                    ofFloat41.setStartDelay(this.s == 1.0f ? 150L : 450L);
                    ofFloat41.setDuration(200L);
                    this.i3.playTogether(animatorSet18, animatorSet19, ofFloat41, ofFloat40);
                }
                this.i3.addListener(new j(this, i));
                this.i3.start();
                d02Var = this.Z0;
                if (d02Var != null) {
                    d02Var.b();
                }
            }
            float f6 = 0.5f;
            ay1 ay1Var9 = this.c1;
            if (ay1Var9 != null) {
                ay1Var9.setVisibility(0);
            }
            AnimatorSet animatorSet20 = this.i3;
            ObjectAnimator ofFloat42 = ObjectAnimator.ofFloat(this.R0, this.N4, 1.0f);
            ux1 ux1Var = this.R0;
            rx1 rx1Var = this.P4;
            if (!this.B0) {
                f6 = 1.0f;
            }
            ObjectAnimator ofFloat43 = ObjectAnimator.ofFloat(ux1Var, rx1Var, f6);
            ObjectAnimator ofFloat44 = ObjectAnimator.ofFloat(this.a2, (Property<zz1, Float>) property4, 0.0f);
            ObjectAnimator ofFloat45 = ObjectAnimator.ofFloat(this.a2, (Property<zz1, Float>) property3, 0.0f);
            ObjectAnimator ofFloat46 = ObjectAnimator.ofFloat(this.C2, this.j4, 0.0f);
            ObjectAnimator ofFloat47 = ObjectAnimator.ofFloat(this.C2, this.k4, 0.0f);
            ObjectAnimator ofFloat48 = ObjectAnimator.ofFloat(this.a1, (Property<a, Float>) property2, 1.0f);
            ObjectAnimator ofFloat49 = ObjectAnimator.ofFloat(this.Z0, (Property<d02, Float>) property2, 0.0f);
            ObjectAnimator ofFloat50 = ObjectAnimator.ofFloat(this.a1, (Property<a, Float>) property2, 1.0f);
            ObjectAnimator ofFloat51 = ObjectAnimator.ofFloat(this.F0, (Property<ty1, Float>) property2, 1.0f);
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
            eq0 eq0Var10 = this.m0;
            if (eq0Var10 != null) {
                AnimatorSet animatorSet21 = this.i3;
                float[] fArr30 = new float[i2];
                f = 1.0f;
                fArr30[c2] = 1.0f;
                ObjectAnimator ofFloat54 = ObjectAnimator.ofFloat(eq0Var10, (Property<eq0, Float>) property4, fArr30);
                eq0 eq0Var11 = this.m0;
                float[] fArr31 = new float[i2];
                fArr31[c2] = 1.0f;
                ObjectAnimator ofFloat55 = ObjectAnimator.ofFloat(eq0Var11, (Property<eq0, Float>) property3, fArr31);
                eq0 eq0Var12 = this.m0;
                float[] fArr32 = new float[i2];
                fArr32[c2] = 1.0f;
                ObjectAnimator ofFloat56 = ObjectAnimator.ofFloat(eq0Var12, (Property<eq0, Float>) property2, fArr32);
                Animator[] animatorArr20 = new Animator[3];
                animatorArr20[c2] = ofFloat54;
                animatorArr20[i2] = ofFloat55;
                animatorArr20[2] = ofFloat56;
                animatorSet21.playTogether(animatorArr20);
            } else {
                f = 1.0f;
            }
            ay1 ay1Var10 = this.c1;
            if (ay1Var10 != null) {
                ay1Var10.setScaleX(f);
                this.c1.setScaleY(f);
                i3 = 1;
                this.i3.playTogether(ObjectAnimator.ofFloat(this.a1, (Property<a, Float>) property2, f));
                this.c1.j(this.d1 ? f02Var2 : f02Var3, true);
            } else {
                i3 = 1;
            }
            if (this.y2 != null) {
                AnimatorSet animatorSet22 = this.i3;
                ValueAnimator n4 = n(0.0f);
                dy1 dy1Var4 = this.y2;
                float[] fArr33 = new float[i3];
                fArr33[0] = 1.0f;
                ObjectAnimator ofFloat57 = ObjectAnimator.ofFloat(dy1Var4, (Property<dy1, Float>) property2, fArr33);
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
                z1();
                z3 = true;
                r7 = 0;
                this.i3.playTogether(ObjectAnimator.ofFloat(this.e2, this.Q4, 0.0f), ObjectAnimator.ofFloat(this.e2, this.O4, S2() ? 0.0f : 1.0f));
                this.i3.playTogether(y());
                AnimatorSet animatorSet23 = this.i3;
                wx1 wx1Var9 = this.g2;
                this.k2 = 1.0f;
                animatorSet23.playTogether(ObjectAnimator.ofFloat(wx1Var9, (Property<wx1, Float>) property2, 1.0f), ObjectAnimator.ofFloat(this.g2, (Property<wx1, Float>) property3, 1.0f), ObjectAnimator.ofFloat(this.g2, (Property<wx1, Float>) property4, 1.0f));
            } else {
                r7 = 0;
                z3 = true;
            }
            ?? r0 = this.R7;
            if (r0 != 0) {
                r0.e(r7, r7, z3);
            }
            this.Z2 = z3;
            Z0();
            this.i3.setDuration(150L);
            this.i3.addListener(new j(this, i));
            this.i3.start();
            d02Var = this.Z0;
            if (d02Var != null) {
            }
        }
        this.O3.a();
        L2();
        this.u7 = i;
        t0();
        if (this.l1) {
            D2(this.t7);
        }
    }

    public final void I() {
        ty1 ty1Var = this.F0;
        boolean z = ((ty1Var != null && !TextUtils.isEmpty(ty1Var.getText())) || this.o3 || this.Z3 || V0()) ? false : true;
        if (z) {
            W();
        }
        eq0 eq0Var = this.m0;
        if (eq0Var != null) {
            boolean z2 = eq0Var.f;
            if (z2 != z) {
                eq0Var.f = z;
                eq0Var.requestLayout();
                eq0Var.invalidate();
            }
            if (z2 != this.m0.f) {
                ux1 ux1Var = this.R0;
                Float valueOf = Float.valueOf(ux1Var.getX());
                HashMap hashMap = this.C0;
                hashMap.put(ux1Var, valueOf);
                ty1 ty1Var2 = this.F0;
                if (ty1Var2 != null) {
                    hashMap.put(ty1Var2, Float.valueOf(ty1Var2.getX()));
                }
            }
        }
    }

    public final boolean I0(float[] fArr) {
        cy1 cy1Var = this.K0;
        if (cy1Var != null && cy1Var.p0) {
            int[] iArr = new int[2];
            cy1Var.getLocationInWindow(iArr);
            iArr[0] = iArr[0] - Math.round(cy1Var.getTranslationX());
            iArr[1] = iArr[1] - Math.round(cy1Var.getTranslationY());
            View rootView = cy1Var.getRootView();
            if (rootView == null || rootView.getWidth() <= 0 || ((iArr[0] + cy1Var.k0) - cy1Var.m0 <= rootView.getWidth() && iArr[0] + cy1Var.k0 + cy1Var.m0 >= 0.0f)) {
                fArr[0] = iArr[0] + cy1Var.k0;
                fArr[1] = iArr[1] + cy1Var.l0;
                fArr[2] = cy1Var.m0;
                fArr[3] = r4 + cy1Var.n0;
                fArr[4] = r0 + cy1Var.o0;
                return true;
            }
        }
        return false;
    }

    public final void I1(boolean z, boolean z2, boolean z3) {
        if ((this.y3 != z || this.z3 != z2) && this.V0 != null) {
            if (this.X0 && !z3) {
                this.v4 = true;
                N0(false);
            } else if (z3) {
                r1();
            }
        }
        this.x3 = true;
        this.y3 = z;
        this.z3 = z2;
        mz1 mz1Var = this.V0;
        if (mz1Var != null) {
            mz1Var.H(true, z, z2, true);
        }
        Q1(false, !this.Y2);
    }

    public final void I2() {
        int J0 = J0(brb.ag);
        int J02 = J0(brb.Je);
        int J03 = J0(brb.Vf);
        t49 t49Var = this.h1;
        if (t49Var != null) {
            t49Var.h(J0, "Cup Red");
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

    public final void J() {
        zv1 zv1Var = this.E3;
        if (zv1Var == null) {
            return;
        }
        G2(zv1Var.e, zv1Var.s8);
    }

    public final int J0(int i) {
        if (i == brb.Uf) {
            i = brb.Pe;
        }
        wqb wqbVar = this.K4;
        return wqbVar != null ? wqbVar.h(i) : brb.w0(null, i, false);
    }

    public final void J1() {
        ei5 ei5Var = this.M;
        if (ei5Var == null) {
            return;
        }
        ei5Var.u(uw3.o(hm.S2(nd6.a0(null, null, 2131743385, nec.k(this.E3.i(), true))), this.M.getTextPaint().getFontMetricsInt(), 20, new ow1(this, (byte) 8)));
        ei5 ei5Var2 = this.M;
        ei5Var2.h = ei5.a(ei5Var2.getText(), this.M.getTextPaint());
    }

    public final void J2() {
        rm9 rm9Var = this.r2;
        if (rm9Var != null) {
            boolean z = this.s2;
            boolean z2 = this.t2 != null && this.O2 == null;
            this.s2 = z2;
            cy1 cy1Var = this.K0;
            ImageView imageView = this.S0;
            ux1 ux1Var = this.R0;
            if (z2) {
                rm9Var.setResourcesProvider(this.K4);
                this.r2.set(this.t2);
                this.r2.setVisibility(0);
                ty1 ty1Var = this.F0;
                if (ty1Var != null) {
                    ty1Var.setVisibility(8);
                }
                ux1Var.setVisibility(8);
                imageView.setVisibility(0);
                cy1Var.setLocked(!aec.h(this.R).p());
            } else {
                rm9Var.setVisibility(8);
                ty1 ty1Var2 = this.F0;
                if (ty1Var2 != null) {
                    ty1Var2.setVisibility(0);
                }
                ux1Var.setVisibility(0);
                imageView.setVisibility(8);
                cy1Var.setLocked(false);
            }
            A2();
            if (z != this.s2) {
                P(true);
            }
        }
    }

    public final void K() {
        wqb wqbVar;
        BlendMode blendMode;
        int i = Build.VERSION.SDK_INT;
        wx1 wx1Var = this.g2;
        ux1 ux1Var = this.R0;
        boolean z = false;
        if (i < 29 || ((wqbVar = this.K4) == null ? !brb.I.o() : !wqbVar.a())) {
            if (this.z7) {
                this.z7 = false;
                V1(ux1Var, false, null);
                V1(wx1Var, false, null);
                V1(this.F0, false, null);
                return;
            }
            return;
        }
        if (this.x7 == null) {
            this.x7 = new Paint();
        }
        Paint paint = this.y7;
        if (paint == null) {
            paint = new Paint();
            this.y7 = paint;
        }
        Paint[] paintArr = {this.x7, paint};
        for (int i2 = 0; i2 < 2; i2++) {
            Paint paint2 = paintArr[i2];
            blendMode = BlendMode.PLUS;
            paint2.setBlendMode(blendMode);
            paint2.setColorFilter(new PorterDuffColorFilter(-1, PorterDuff.Mode.SRC_IN));
        }
        this.x7.setAlpha(op7.I2);
        this.x7.setColorFilter(new PorterDuffColorFilter(co2.f(0.2f, -1, J0(brb.Pe) | (-16777216)), PorterDuff.Mode.SRC_IN));
        this.y7.setAlpha(op7.T1);
        this.z7 = true;
        V1(ux1Var, true, this.x7);
        V1(wx1Var, true, this.x7);
        ty1 ty1Var = this.F0;
        if (ty1Var != null && ty1Var.length() == 0) {
            z = true;
        }
        V1(ty1Var, z, this.y7);
    }

    public final boolean K0() {
        return this.c8 == 3;
    }

    public final void K1(zj6 zj6Var, boolean z) {
        this.I7 = zj6Var;
        if (zj6Var.m() == 1 && ((TL_bots.BotInfo) zj6Var.n(0)).user_id == this.F3) {
            TL_bots.BotInfo botInfo = (TL_bots.BotInfo) zj6Var.n(0);
            TL_bots.BotMenuButton botMenuButton = botInfo.menu_button;
            if (botMenuButton instanceof TL_bots.TL_botMenuButton) {
                TL_bots.TL_botMenuButton tL_botMenuButton = (TL_bots.TL_botMenuButton) botMenuButton;
                this.j0 = tL_botMenuButton.text;
                this.k0 = tL_botMenuButton.url;
                this.c8 = 3;
            } else if (botInfo.commands.isEmpty()) {
                this.c8 = 1;
            } else {
                this.c8 = 2;
            }
        } else {
            this.c8 = 1;
        }
        dq0 dq0Var = this.o0;
        if (dq0Var != null) {
            dq0Var.E(zj6Var);
        }
        x2(z);
        M(z);
    }

    public final void K2(boolean z) {
        boolean z2;
        TLRPC.TL_chatAdminRights tL_chatAdminRights;
        boolean y = fh3.y(this.F3);
        ImageView imageView = this.x2;
        if (y) {
            TLRPC.Chat N0 = ye7.t1(this.S.a).N0(Long.valueOf(-this.F3));
            this.V2 = ye7.t1(this.R).X3.getBoolean("silent_" + this.F3, false);
            z2 = de2.T(N0) && (N0.creator || ((tL_chatAdminRights = N0.admin_rights) != null && tL_chatAdminRights.post_messages)) && !N0.megagroup;
            this.W2 = z2;
            if (imageView != null) {
                j53 j53Var = this.f0;
                if (j53Var == null) {
                    j53Var = new j53(getContext(), R.drawable.input_notify_on, brb.Nl);
                    this.f0 = j53Var;
                }
                j53Var.a(this.V2, false);
                imageView.setImageDrawable(this.f0);
            } else {
                z2 = false;
            }
            qrb qrbVar = this.e2;
            if (qrbVar != null) {
                D2(qrbVar.getVisibility() == 0 ? 1 : 0);
            }
        } else {
            z2 = false;
        }
        boolean z3 = (this.O3 == null || c() || !this.O3.V()) ? false : true;
        boolean z4 = (!z3 || this.A2 || this.u3) ? false : true;
        if (z4) {
            h0();
        }
        dy1 dy1Var = this.y2;
        if (dy1Var != null) {
            if ((dy1Var.getTag() != null && z4) || (this.y2.getTag() == null && !z4)) {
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
            dy1 dy1Var2 = this.y2;
            if (dy1Var2 != null) {
                if (z4) {
                    dy1Var2.setVisibility(0);
                }
                this.y2.setPivotX(hm.L(24.0f));
                AnimatorSet animatorSet2 = new AnimatorSet();
                this.B2 = animatorSet2;
                animatorSet2.playTogether(ObjectAnimator.ofFloat(this.y2, (Property<dy1, Float>) View.ALPHA, z4 ? 1.0f : 0.0f), ObjectAnimator.ofFloat(this.y2, (Property<dy1, Float>) View.SCALE_X, z4 ? 1.0f : 0.1f), ObjectAnimator.ofFloat(this.y2, (Property<dy1, Float>) View.SCALE_Y, z4 ? 1.0f : 0.1f));
                this.B2.setDuration(180L);
                this.B2.addListener(new px1(this, z4, (byte) 4));
                this.B2.start();
                return;
            }
            return;
        }
        dy1 dy1Var3 = this.y2;
        if (dy1Var3 == null) {
            if (imageView != null) {
                imageView.setVisibility(z2 ? 0 : 8);
                return;
            }
            return;
        }
        dy1Var3.setVisibility(z4 ? 0 : 8);
        this.y2.setAlpha(z4 ? 1.0f : 0.0f);
        this.y2.setScaleX(z4 ? 1.0f : 0.1f);
        this.y2.setScaleY(z4 ? 1.0f : 0.1f);
        if (imageView != null) {
            imageView.setVisibility((!z2 || this.y2.getVisibility() == 0) ? 8 : 0);
        }
        this.y2.setTranslationX(0.0f);
    }

    @Override // qpa
    public final void L(int i, boolean z) {
        s67 s67Var;
        ty1 ty1Var;
        TLRPC.TL_replyKeyboardMarkup tL_replyKeyboardMarkup;
        boolean z2;
        int i2;
        int i3;
        z5d z5dVar;
        boolean z3 = false;
        if (this.G2 != 0) {
            this.A3 = i;
            this.B3 = z;
            this.o3 = i > 0;
            I();
            return;
        }
        if (i > hm.L(50.0f) && this.o3 && !hm.E) {
            if (z) {
                this.n3 = i;
                ye7.e1().edit().putInt("kbd_height_land3", this.n3).commit();
            } else {
                this.m3 = i;
                ye7.e1().edit().putInt("kbd_height", this.m3).commit();
            }
        }
        if (this.o3 && this.X0 && this.V0 == null) {
            this.X0 = false;
        }
        boolean V0 = V0();
        rpa rpaVar = this.b2;
        zv1 zv1Var = this.E3;
        if (V0) {
            int i4 = z ? this.n3 : this.m3;
            if (zv1Var != null && zv1Var.getParentLayout() != null) {
                i4 -= ((ActionBarLayout) zv1Var.getParentLayout()).u(false);
            }
            if (this.U2 == 1) {
                jz1 jz1Var = this.w2;
                if (!jz1Var.f) {
                    i4 = Math.min(jz1Var.getKeyboardHeight(), i4);
                }
            }
            int i5 = this.U2;
            View view = i5 == 0 ? this.V0 : i5 == 1 ? this.w2 : null;
            jz1 jz1Var2 = this.w2;
            if (jz1Var2 != null) {
                jz1Var2.setPanelHeight(i4);
                z5d z5dVar2 = this.Q7;
                if (z5dVar2 != null && i4 > 0 && this.U2 == 1) {
                    ((d6d) z5dVar2).h(i4);
                }
            }
            if (view != null) {
                FrameLayout.LayoutParams layoutParams = (FrameLayout.LayoutParams) view.getLayoutParams();
                if (!this.p4 && !this.o4 && (((i2 = layoutParams.width) != (i3 = hm.q.x) || layoutParams.height != i4) && ((z5dVar = this.Q7) == null || i2 != -1 || layoutParams.height != -1))) {
                    if (z5dVar == null) {
                        layoutParams.width = i3;
                        layoutParams.height = i4;
                        view.setLayoutParams(layoutParams);
                    }
                    if (rpaVar != null) {
                        int i6 = this.p3;
                        this.p3 = layoutParams.height;
                        rpaVar.requestLayout();
                        n1();
                        if (this.X2 && !this.o3 && i6 != this.p3 && w1()) {
                            AnimatorSet animatorSet = new AnimatorSet();
                            this.W0 = animatorSet;
                            if (this.Q7 != null) {
                                animatorSet.playTogether(ValueAnimator.ofFloat(this.p3 - i6, 0.0f));
                            } else {
                                animatorSet.playTogether(ObjectAnimator.ofFloat(view, (Property<View, Float>) View.TRANSLATION_Y, this.p3 - i6, 0.0f));
                            }
                            this.W0.setInterpolator(hb.w);
                            this.W0.setDuration(250L);
                            this.W0.addListener(new qx1(this, z3 ? 1 : 0));
                            hm.d3(this.M4, 50L);
                            this.z4.d();
                            requestLayout();
                        }
                    }
                }
            }
        }
        if (this.A3 == i && this.B3 == z) {
            n1();
            return;
        }
        this.A3 = i;
        this.B3 = z;
        boolean z4 = this.o3;
        this.o3 = i > 0;
        I();
        if (this.o3 && V0() && this.q4 == null) {
            k2(0, this.U2, true, true);
        } else if (!this.o3 && !V0() && (s67Var = this.b3) != null && this.I3 != s67Var && !K0() && !z() && !org.telegram.ui.ActionBar.e.hasSheets(zv1Var) && (((ty1Var = this.F0) == null || TextUtils.isEmpty(ty1Var.getText())) && (tL_replyKeyboardMarkup = this.c3) != null && !tL_replyKeyboardMarkup.rows.isEmpty())) {
            hb hbVar = rpaVar.I;
            if (hbVar.f) {
                hbVar.j();
            } else {
                hbVar.v = true;
            }
            k2(1, 1, false, true);
        }
        if (this.p3 != 0 && !(z2 = this.o3) && z2 != z4 && !V0()) {
            this.p3 = 0;
            rpaVar.requestLayout();
        }
        if (this.o3 && this.Z3) {
            this.Z3 = false;
            if (this.e4) {
                this.e4 = false;
                this.w2.setButtons(this.c3);
            }
            hm.r(this.g4);
        }
        n1();
    }

    public final boolean L0() {
        ty1 ty1Var = this.F0;
        return ty1Var != null && ty1Var.length() > 0;
    }

    public final void L1(int i, boolean z, boolean z2) {
        this.d3 = i;
        if (this.e3 == z) {
            return;
        }
        this.e3 = z;
        x2(z2);
    }

    public final void L2() {
        M2(true);
    }

    public final void M(boolean z) {
        s67 s67Var;
        boolean z2 = this.F3 < 0 && this.L4 && this.O2 == null && (t54.g(this.R).e(getEditText() != null ? getEditText().toString() : null, this.I7) > 0 || ((s67Var = this.I3) != null && s67.c3(s67Var.k)));
        fn0 fn0Var = this.V7;
        boolean z3 = fn0Var.f != z2;
        fn0Var.a(z2, z);
        cy1 cy1Var = this.K0;
        if (cy1Var != null) {
            cy1Var.y = z2;
            cy1Var.invalidate();
        }
        if (z3) {
            P(z);
        }
    }

    public final void M0() {
        ei5 ei5Var = this.O;
        if (ei5Var != null) {
            ei5Var.f(true);
        }
        ei5 ei5Var2 = this.M;
        if (ei5Var2 != null) {
            ei5Var2.f(true);
        }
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
    public final void M1(s67 s67Var, boolean z, boolean z2) {
        TLRPC.TL_replyKeyboardMarkup tL_replyKeyboardMarkup;
        ty1 ty1Var;
        s67 s67Var2 = this.I3;
        if (s67Var2 != null && s67Var2 == this.b3 && s67Var2 != s67Var) {
            this.L3 = s67Var;
            return;
        }
        s67 s67Var3 = this.b3;
        if (s67Var3 != null) {
            if (s67Var3 == s67Var) {
                return;
            }
        } else if (s67Var == null) {
            return;
        }
        if (this.w2 == null) {
            jz1 jz1Var = new jz1(this, this.D3, this.K4);
            this.w2 = jz1Var;
            jz1Var.setVisibility(8);
            this.Y0 = false;
            this.w2.setDelegate(new hx1(this));
            this.c2.addView(this.w2);
        }
        this.b3 = s67Var;
        if (s67Var != null) {
            TLRPC.ReplyMarkup replyMarkup = s67Var.k.reply_markup;
            if (replyMarkup instanceof TLRPC.TL_replyKeyboardMarkup) {
                tL_replyKeyboardMarkup = (TLRPC.TL_replyKeyboardMarkup) replyMarkup;
                this.c3 = tL_replyKeyboardMarkup;
                jz1 jz1Var2 = this.w2;
                Point point = hm.q;
                jz1Var2.setPanelHeight(point.x <= point.y ? this.n3 : this.m3);
                if (this.c3 == null) {
                    SharedPreferences sharedPreferences = ye7.t1(this.R).Y3;
                    if (this.b3 != this.I3 && s67Var != null) {
                        if (this.c3.single_use) {
                        }
                        if (!this.c3.is_persistent) {
                        }
                    }
                    boolean z3 = true;
                    boolean z4 = z ? z3 : false;
                    this.w2.setButtons(this.c3);
                    if (z4 && (((ty1Var = this.F0) == null || ty1Var.length() == 0) && !V0())) {
                        k2(1, 1, true, true);
                    }
                } else if (V0() && this.U2 == 1) {
                    if (z2) {
                        this.e4 = true;
                        r1();
                    } else {
                        k2(0, 1, true, true);
                    }
                }
                x2(true);
            }
        }
        tL_replyKeyboardMarkup = null;
        this.c3 = tL_replyKeyboardMarkup;
        jz1 jz1Var22 = this.w2;
        Point point2 = hm.q;
        jz1Var22.setPanelHeight(point2.x <= point2.y ? this.n3 : this.m3);
        if (this.c3 == null) {
        }
        x2(true);
    }

    public void M2(boolean z) {
        N2(false, z);
    }

    public final void N0(boolean z) {
        O0(z, false, true);
    }

    public final void N1(s67 s67Var, String str, boolean z, boolean z2) {
        ty1 ty1Var;
        haa b;
        String str2;
        if (str == null || getVisibility() != 0 || (ty1Var = this.F0) == null) {
            return;
        }
        r16 = null;
        TLRPC.User user = null;
        if (!z) {
            if (this.H0 > 0 && !c()) {
                xz1 xz1Var = this.O3;
                if (xz1Var != null) {
                    b02 b02Var = this.G0;
                    xz1Var.a1(b02Var, ((yoa) b02Var.c).getText(), true);
                    return;
                }
                return;
            }
            TLRPC.User Y1 = (s67Var == null || !fh3.y(this.F3)) ? null : ye7.t1(this.S.a).Y1(Long.valueOf(s67Var.k.from_id.user_id));
            if ((this.d3 != 1 || z2) && Y1 != null && Y1.bot && !str.contains("@")) {
                Locale locale = Locale.US;
                b = haa.b(te4.y(str, "@", nec.p(Y1)), this.F3, this.I3, getThreadMessage(), null, false, null, null, null, true, 0, 0, null, false);
            } else {
                b = haa.b(str, this.F3, this.I3, getThreadMessage(), null, false, null, null, null, true, 0, 0, null, false);
            }
            zv1 zv1Var = this.E3;
            b.K = zv1Var != null ? zv1Var.X6() : null;
            b.O = this.w7;
            this.w7 = 0L;
            this.K0.setEffect(0L);
            t(b);
            jaa.B(this.R).q0(b);
            return;
        }
        String obj = ty1Var.getText().toString();
        if (s67Var != null && fh3.y(this.F3)) {
            user = ye7.t1(this.S.a).Y1(Long.valueOf(s67Var.k.from_id.user_id));
        }
        TLRPC.User user2 = user;
        if ((this.d3 != 1 || z2) && user2 != null && user2.bot && !str.contains("@")) {
            Locale locale2 = Locale.US;
            str2 = te4.y(str, "@", nec.p(user2)) + " " + obj.replaceFirst("^/[a-zA-Z@\\d_]{1,255}(\\s|$)", "");
        } else {
            StringBuilder l = b10.l(str, " ");
            l.append(obj.replaceFirst("^/[a-zA-Z@\\d_]{1,255}(\\s|$)", ""));
            str2 = l.toString();
        }
        this.G3 = true;
        this.F0.setText(str2);
        ty1 ty1Var2 = this.F0;
        ty1Var2.setSelection(ty1Var2.getText().length());
        this.G3 = false;
        xz1 xz1Var2 = this.O3;
        if (xz1Var2 != null) {
            xz1Var2.L0(this.F0.getText(), true, false);
        }
        if (this.o3 || this.U2 != -1) {
            return;
        }
        q1();
    }

    public final void N2(boolean z, boolean z2) {
        TLRPC.Chat chat;
        TLRPC.Peer peer;
        float f;
        float f2;
        float f3;
        ty1 ty1Var;
        vaa vaaVar;
        vaa vaaVar2;
        sx1 sx1Var;
        if (this.O3 != null) {
            c0();
            if (this.b8) {
                peer = this.O3.l();
                chat = null;
            } else {
                TLRPC.Chat N0 = ye7.t1(this.R).N0(Long.valueOf(-this.F3));
                TLRPC.ChatFull O0 = ye7.t1(this.R).O0(-this.F3);
                TLRPC.Peer peer2 = O0 != null ? O0.default_send_as : null;
                chat = N0;
                peer = peer2;
            }
            if (peer == null && this.O3.x() != null && !this.O3.x().peers.isEmpty()) {
                peer = this.O3.x().peers.get(0).peer;
            }
            zv1 zv1Var = this.E3;
            boolean z3 = (z || peer == null || (this.O3.x() != null && this.O3.x().peers.size() <= 1) || U0() || Y0() || (((sx1Var = this.f1) != null && sx1Var.getVisibility() == 0) || ((!this.b8 && ((de2.V(chat) && !de2.k(chat)) || de2.p0(chat))) || (zv1Var != null && zv1Var.g4 == 9)))) ? false : true;
            if (z3) {
                i0();
            }
            if (peer != null) {
                long j = peer.channel_id;
                int i = this.R;
                if (j != 0) {
                    TLRPC.Chat N02 = ye7.t1(i).N0(Long.valueOf(peer.channel_id));
                    if (N02 != null && (vaaVar2 = this.q0) != null) {
                        vaaVar2.setAvatar(N02);
                        this.q0.setContentDescription(nd6.a0(null, null, 2131754771, N02.title));
                    }
                } else {
                    TLRPC.User Y1 = ye7.t1(i).Y1(Long.valueOf(peer.user_id));
                    if (Y1 != null && (vaaVar = this.q0) != null) {
                        vaaVar.setAvatar(Y1);
                        this.q0.setContentDescription(nd6.a0(null, null, 2131754771, rw2.m(0, Y1.first_name, Y1.last_name)));
                    }
                }
            }
            vaa vaaVar3 = this.q0;
            boolean z4 = vaaVar3 != null && vaaVar3.getVisibility() == 0;
            int L = hm.L(2.0f);
            float f4 = 1.0f;
            if (z3) {
                f = 0.0f;
            } else {
                f = 1.0f;
                f4 = 0.0f;
            }
            vaa vaaVar4 = this.q0;
            if (vaaVar4 != null) {
                ViewGroup.MarginLayoutParams marginLayoutParams = (ViewGroup.MarginLayoutParams) vaaVar4.getLayoutParams();
                vaa vaaVar5 = this.q0;
                if (z3) {
                    f3 = ((-vaaVar5.getLayoutParams().width) - marginLayoutParams.leftMargin) - L;
                    f2 = 0.0f;
                } else {
                    f2 = ((-vaaVar5.getLayoutParams().width) - marginLayoutParams.leftMargin) - L;
                    f3 = 0.0f;
                }
            } else {
                f2 = 0.0f;
                f3 = 0.0f;
            }
            if (z4 != z3) {
                vaa vaaVar6 = this.q0;
                ValueAnimator valueAnimator = vaaVar6 == null ? null : (ValueAnimator) vaaVar6.getTag();
                if (valueAnimator != null) {
                    valueAnimator.cancel();
                    this.q0.setTag(null);
                }
                ux1 ux1Var = this.R0;
                if (!z3 && this.q0 != null && k0() && this.u3 && (ty1Var = this.F0) != null && z2) {
                    float translationX = this.F0.getTranslationX() + ty1Var.getLeft();
                    float translationX2 = ux1Var.getTranslationX() + ux1Var.getLeft();
                    this.q0.setVisibility(8);
                    this.q0.setTranslationX(0.0f);
                    this.q0.setAlpha(0.0f);
                    ty1 ty1Var2 = this.F0;
                    ty1Var2.getViewTreeObserver().addOnPreDrawListener(new hz1(this, ty1Var2, translationX, translationX2));
                    return;
                }
                if ((this.b8 || (zv1Var != null && zv1Var.b7() == 0 && zv1Var.g6)) && z2) {
                    ValueAnimator duration = ValueAnimator.ofFloat(0.0f, 1.0f).setDuration(150L);
                    vaa vaaVar7 = this.q0;
                    if (vaaVar7 != null) {
                        vaaVar7.setTranslationX(f3);
                    }
                    this.H = f3;
                    F2();
                    float f5 = f2;
                    float f6 = f4;
                    float f7 = f3;
                    duration.addUpdateListener(new an(this, f7, f5, f, f6, (byte) 2));
                    duration.addListener(new iz1(this, z3, f, f7, f6, f5));
                    duration.start();
                    vaa vaaVar8 = this.q0;
                    if (vaaVar8 != null) {
                        vaaVar8.setTag(duration);
                        return;
                    }
                    return;
                }
                float f9 = f4;
                boolean z5 = z3;
                float f10 = f2;
                if (z5) {
                    i0();
                }
                vaa vaaVar9 = this.q0;
                if (vaaVar9 != null) {
                    vaaVar9.setVisibility(z5 ? 0 : 8);
                    this.q0.setTranslationX(f10);
                }
                float f11 = z5 ? f10 : 0.0f;
                ux1Var.setTranslationX(f11);
                this.H = f11;
                F2();
                vaa vaaVar10 = this.q0;
                if (vaaVar10 != null) {
                    vaaVar10.setAlpha(f9);
                    this.q0.setTag(null);
                }
            }
        }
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
            Z1(false, false);
            return;
        }
        boolean z3 = true;
        this.T2 = true;
        this.y0 = true;
        this.z0 = true;
        if (fh3.y(this.F3)) {
            TLRPC.Chat N0 = ye7.t1(this.S.a).N0(Long.valueOf(-this.F3));
            z = de2.T(N0) && !N0.megagroup;
            if (z && !N0.creator && ((tL_chatAdminRights = N0.admin_rights) == null || !tL_chatAdminRights.post_messages)) {
                this.T2 = false;
            }
            this.y0 = de2.s(N0);
            this.z0 = de2.v(N0);
        } else {
            z = false;
        }
        if (!rha.v0) {
            this.T2 = false;
        }
        if (this.T2) {
            if (rha.L0) {
                CameraController.getInstance().initCamera(null);
            }
            z2 = ye7.f1().getBoolean(z ? "currentModeVideoChannel" : "currentModeVideo", z);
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
        Z1(z3, false);
    }

    public final boolean O0(boolean z, boolean z2, boolean z3) {
        TLRPC.TL_replyKeyboardMarkup tL_replyKeyboardMarkup;
        if (V0()) {
            if (this.U2 == 1 && (tL_replyKeyboardMarkup = this.c3) != null && z && this.b3 != null) {
                if (!tL_replyKeyboardMarkup.is_persistent) {
                    ye7.t1(this.R).Y3.edit().putInt("closed_botkeyboard_" + getTopicKeyString(), this.b3.e1()).apply();
                }
            }
            if ((z && this.G2 != 0) || z2) {
                b2(0, true);
                mz1 mz1Var = this.V0;
                if (mz1Var != null) {
                    mz1Var.r(true);
                }
                ty1 ty1Var = this.F0;
                if (ty1Var != null) {
                    ty1Var.requestFocus();
                }
                c2(false, true, false, true);
                if (this.n4) {
                    P(true);
                    return true;
                }
            } else {
                if (this.G2 == 0) {
                    if (this.o4) {
                        c2(false, true, false, true);
                        return true;
                    }
                    k2(0, 0, true, z3 && !z);
                    return true;
                }
                b2(0, false);
                this.V0.r(false);
                ty1 ty1Var2 = this.F0;
                if (ty1Var2 != null) {
                    ty1Var2.requestFocus();
                }
            }
            return true;
        }
        return false;
    }

    public final void O1(int i, long j) {
        this.F3 = j;
        hm.c3(new ix1(this, (byte) 2));
        if (this.R != i) {
            this.z4.e();
            op7 f = op7.f(this.R);
            int i2 = op7.l2;
            f.n(this, i2);
            op7 f2 = op7.f(this.R);
            int i3 = op7.o2;
            f2.n(this, i3);
            op7 f3 = op7.f(this.R);
            int i4 = op7.p2;
            f3.n(this, i4);
            op7 f4 = op7.f(this.R);
            int i5 = op7.m2;
            f4.n(this, i5);
            op7 f5 = op7.f(this.R);
            int i6 = op7.X5;
            f5.n(this, i6);
            op7 f6 = op7.f(this.R);
            int i7 = op7.b4;
            f6.n(this, i7);
            op7 f7 = op7.f(this.R);
            int i8 = op7.n2;
            f7.n(this, i8);
            op7 f9 = op7.f(this.R);
            int i9 = op7.k2;
            f9.n(this, i9);
            op7 f10 = op7.f(this.R);
            int i10 = op7.s;
            f10.n(this, i10);
            op7 f11 = op7.f(this.R);
            int i11 = op7.r2;
            f11.n(this, i11);
            op7 f12 = op7.f(this.R);
            int i12 = op7.t2;
            f12.n(this, i12);
            op7 f13 = op7.f(this.R);
            int i13 = op7.e2;
            f13.n(this, i13);
            op7 f14 = op7.f(this.R);
            int i14 = op7.z0;
            f14.n(this, i14);
            op7 f15 = op7.f(this.R);
            int i15 = op7.K;
            f15.n(this, i15);
            op7 f16 = op7.f(this.R);
            int i16 = op7.n1;
            f16.n(this, i16);
            op7 f17 = op7.f(this.R);
            int i17 = op7.s2;
            f17.n(this, i17);
            op7 f18 = op7.f(this.R);
            int i18 = op7.S2;
            f18.n(this, i18);
            op7 f19 = op7.f(this.R);
            int i19 = op7.Z2;
            f19.n(this, i19);
            op7 f20 = op7.f(this.R);
            int i20 = op7.i5;
            f20.n(this, i20);
            op7 f21 = op7.f(this.R);
            int i21 = op7.R3;
            f21.n(this, i21);
            this.R = i;
            this.S = k5.a(i);
            op7.f(this.R).b(this, i2);
            op7.f(this.R).b(this, i3);
            op7.f(this.R).b(this, i4);
            op7.f(this.R).b(this, i5);
            op7.f(this.R).b(this, i6);
            op7.f(this.R).b(this, i7);
            op7.f(this.R).b(this, i8);
            op7.f(this.R).b(this, i9);
            op7.f(this.R).b(this, i10);
            op7.f(this.R).b(this, i11);
            op7.f(this.R).b(this, i12);
            op7.f(this.R).b(this, i13);
            op7.f(this.R).b(this, i14);
            op7.f(this.R).b(this, i15);
            op7.f(this.R).b(this, i16);
            op7.f(this.R).b(this, i17);
            op7.f(this.R).b(this, i18);
            op7.f(this.R).b(this, i19);
            op7.f(this.R).b(this, i20);
            op7.f(this.R).b(this, i21);
        }
        this.A0 = true;
        if (fh3.y(this.F3)) {
            this.A0 = de2.q(ye7.t1(this.S.a).N0(Long.valueOf(-this.F3)));
        }
        K2(false);
        E2(false);
        t2();
        O();
        J();
        C2(false);
        if (this.F0 != null) {
            zv1 zv1Var = this.E3;
            M2(zv1Var != null && zv1Var.getFragmentBeginToShow());
        }
    }

    public final void O2() {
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
            D2(this.t7);
        }
        if (this.b8) {
            Y();
            boolean v = v();
            int i = this.R;
            if (v) {
                int[] iArr = ye7.t1(i).U3;
                b = (iArr == null || iArr.length <= 2) ? 400 : iArr[2];
            } else {
                b = xh5.b(i, (int) starsPrice, 1);
            }
            if (this.d0 != b) {
                this.d0 = b;
                if (b > 0) {
                    int i2 = b - this.e0;
                    if (i2 <= (this.b8 ? 5 : 100)) {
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
                        this.c0.setTextColor(J0(i2 < 0 ? brb.p7 : brb.y6));
                        return;
                    }
                }
                NumberTextView numberTextView2 = this.c0;
                if (numberTextView2 != null) {
                    numberTextView2.animate().alpha(0.0f).scaleX(0.5f).scaleY(0.5f).setDuration(100L).setListener(new qx1(this, (byte) 3));
                }
            }
        }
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
        wx1 wx1Var;
        wx1 wx1Var2;
        AnimatorSet animatorSet2;
        int i2;
        float f;
        wx1 wx1Var3;
        AnimatorSet animatorSet3;
        ImageView imageView3;
        int i3;
        boolean z4;
        ?? r3;
        ?? r152;
        if (this.O2 != null || this.u3 || x1()) {
            return;
        }
        boolean z5 = this.Y2 ? false : z;
        O2();
        ty1 ty1Var = this.F0;
        CharSequence m1 = ty1Var == null ? "" : hm.m1(ty1Var.getTextToUse());
        int i4 = this.H0;
        cy1 cy1Var2 = this.K0;
        rx1 rx1Var = this.O4;
        a aVar2 = this.a1;
        Property property = View.SCALE_X;
        Property property2 = View.SCALE_Y;
        Property property3 = View.ALPHA;
        qrb qrbVar = this.e2;
        ay1 ay1Var = this.c1;
        b02 b02Var = this.G0;
        wx1 wx1Var4 = this.g2;
        ImageView imageView4 = this.Q0;
        boolean z6 = z5;
        if (i4 <= 0 || i4 == Integer.MAX_VALUE || b1()) {
            int length = m1.length();
            fn0 fn0Var = this.U7;
            if (length > 0 || this.w3 || this.s2 || this.Q3 != null || this.T3 != null || ((this.H0 == Integer.MAX_VALUE && !b1()) || ((this.b8 && getStarsPrice() > 0) || fn0Var.f))) {
                ty1 ty1Var2 = this.F0;
                String caption = ty1Var2 == null ? null : ty1Var2.getCaption();
                boolean z7 = caption != null && (getSendButtonInternal().getVisibility() == 0 || ((wx1Var2 = this.T0) != null && wx1Var2.getVisibility() == 0));
                boolean z8 = caption == null && (imageView4.getVisibility() == 0 || ((wx1Var = this.T0) != null && wx1Var.getVisibility() == 0));
                int J0 = (this.H0 != Integer.MAX_VALUE || b1()) ? J0(brb.Pe) : J0(brb.Nl);
                boolean T0 = T0();
                cy1Var = cy1Var2;
                if (J0 != this.L0) {
                    this.L0 = J0;
                    Drawable background = cy1Var.getBackground();
                    int i5 = J0;
                    int red = Color.red(i5);
                    aVar = aVar2;
                    int green = Color.green(i5);
                    str = caption;
                    int blue = Color.blue(i5);
                    imageView = imageView4;
                    brb.F1(background, Color.argb(24, red, green, blue), true);
                } else {
                    str = caption;
                    aVar = aVar2;
                    imageView = imageView4;
                }
                if (aVar.getVisibility() != 0 && b02Var.getVisibility() != 0 && !z7 && !z8 && !fn0Var.f) {
                    u02 u02Var = this.R7;
                    if (u02Var != null) {
                        u02Var.e(0, T0 && !S2(), true);
                        if (wx1Var4 != null) {
                            ViewPropertyAnimator viewPropertyAnimator = this.f2;
                            if (viewPropertyAnimator != null) {
                                viewPropertyAnimator.cancel();
                                this.f2 = null;
                            }
                            ViewPropertyAnimator animate = wx1Var4.animate();
                            float f2 = x(T0) ? 0.0f : 1.0f;
                            this.k2 = f2;
                            ViewPropertyAnimator duration = animate.alpha(f2).scaleX(x(T0) ? 0.5f : 1.0f).scaleY(x(T0) ? 0.5f : 1.0f).setInterpolator(r53.h).setDuration(320L);
                            this.f2 = duration;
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
                        if (b02Var.getVisibility() == 0) {
                            b02Var.setScaleX(0.1f);
                            b02Var.setScaleY(0.1f);
                            b02Var.setAlpha(0.0f);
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
                        wx1 wx1Var5 = this.T0;
                        if (wx1Var5 == null || wx1Var5.getVisibility() != 0) {
                            i = 8;
                        } else {
                            this.T0.setScaleX(0.1f);
                            this.T0.setScaleY(0.1f);
                            this.T0.setAlpha(0.0f);
                            i = 8;
                            this.T0.setVisibility(8);
                        }
                        if (qrbVar != null) {
                            qrbVar.setVisibility(i);
                            if (this.O3 != null && getVisibility() == 0) {
                                this.O3.R();
                            }
                            D2(0);
                            u02 u02Var2 = this.R7;
                            if (u02Var2 != null) {
                                u02Var2.e(0, T0 && !S2(), true);
                                if (wx1Var4 != null) {
                                    float f3 = x(T0) ? 0.0f : 1.0f;
                                    this.k2 = f3;
                                    wx1Var4.setAlpha(f3);
                                    wx1Var4.setScaleX(x(T0) ? 0.5f : 1.0f);
                                    wx1Var4.setScaleY(x(T0) ? 0.5f : 1.0f);
                                }
                            } else if (wx1Var4 != null) {
                                this.k2 = 0.0f;
                                wx1Var4.setAlpha(0.0f);
                                wx1Var4.setScaleX(0.5f);
                                wx1Var4.setScaleY(0.5f);
                            }
                        }
                        z2 = true;
                        this.A2 = true;
                        if (this.y2 != null) {
                            xz1 xz1Var = this.O3;
                            if (xz1Var != null && xz1Var.V()) {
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
                            imageView3.animate().translationX(z3 ? -b10.d(64.0f, cy1Var.l(), 0) : hm.L(42.0f)).setDuration(320L).setInterpolator(r53.h).start();
                            return;
                        } else {
                            imageView3.setTranslationX(z3 ? -b10.d(64.0f, cy1Var.l(), 0) : hm.L(42.0f));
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
                    if (qrbVar != null) {
                        this.h3 = new AnimatorSet();
                        ArrayList arrayList = new ArrayList();
                        arrayList.add(ObjectAnimator.ofFloat(qrbVar, rx1Var, 0.0f));
                        arrayList.add(ObjectAnimator.ofFloat(qrbVar, (Property<qrb, Float>) property, 0.5f));
                        ViewPropertyAnimator viewPropertyAnimator2 = this.f2;
                        if (viewPropertyAnimator2 != null) {
                            viewPropertyAnimator2.cancel();
                            this.f2 = null;
                        }
                        u02 u02Var3 = this.R7;
                        if (u02Var3 != null) {
                            u02Var3.e(0, T0 && !S2(), true);
                            if (wx1Var4 != null) {
                                float f4 = x(T0) ? 0.0f : 1.0f;
                                this.k2 = f4;
                                arrayList.add(ObjectAnimator.ofFloat(wx1Var4, (Property<wx1, Float>) property3, f4));
                                arrayList.add(ObjectAnimator.ofFloat(wx1Var4, (Property<wx1, Float>) property, x(T0) ? 0.5f : 1.0f));
                                arrayList.add(ObjectAnimator.ofFloat(wx1Var4, (Property<wx1, Float>) property2, x(T0) ? 0.5f : 1.0f));
                            }
                        } else if (wx1Var4 != null) {
                            this.k2 = 0.0f;
                            arrayList.add(ObjectAnimator.ofFloat(wx1Var4, (Property<wx1, Float>) property3, 0.0f));
                            arrayList.add(ObjectAnimator.ofFloat(wx1Var4, (Property<wx1, Float>) property, 0.5f));
                            arrayList.add(ObjectAnimator.ofFloat(wx1Var4, (Property<wx1, Float>) property2, 0.5f));
                        }
                        xz1 xz1Var2 = this.O3;
                        boolean z9 = xz1Var2 != null && xz1Var2.V();
                        this.A2 = true;
                        dy1 dy1Var = this.y2;
                        if (dy1Var != null) {
                            dy1Var.setScaleY(1.0f);
                            dy1 dy1Var2 = this.y2;
                            if (z9) {
                                dy1Var2.setTag(null);
                                arrayList.add(ObjectAnimator.ofFloat(this.y2, (Property<dy1, Float>) property3, 0.0f));
                                arrayList.add(ObjectAnimator.ofFloat(this.y2, (Property<dy1, Float>) property, 0.0f));
                                arrayList.add(n(0.0f));
                            } else {
                                dy1Var2.setAlpha(0.0f);
                                this.y2.setScaleX(0.0f);
                                this.y2.setTranslationX(0.0f);
                            }
                        }
                        this.h3.playTogether(arrayList);
                        this.h3.setDuration(100L);
                        this.h3.addListener(new px1(this, z9, b2));
                        this.h3.start();
                        D2(0);
                        if (this.O3 != null && getVisibility() == 0) {
                            this.O3.R();
                        }
                    }
                    this.g3 = new AnimatorSet();
                    ArrayList arrayList2 = new ArrayList();
                    if (aVar.getVisibility() == 0) {
                        r15 = 0;
                        arrayList2.add(ObjectAnimator.ofFloat(ay1Var, (Property<ay1, Float>) property, 0.1f));
                        arrayList2.add(ObjectAnimator.ofFloat(ay1Var, (Property<ay1, Float>) property2, 0.1f));
                        arrayList2.add(ObjectAnimator.ofFloat(ay1Var, (Property<ay1, Float>) property3, 0.0f));
                    } else {
                        r15 = 0;
                    }
                    wx1 wx1Var6 = this.T0;
                    if (wx1Var6 != null && wx1Var6.getVisibility() == 0) {
                        wx1 wx1Var7 = this.T0;
                        float[] fArr = new float[1];
                        fArr[r15] = 0.1f;
                        arrayList2.add(ObjectAnimator.ofFloat(wx1Var7, (Property<wx1, Float>) property, fArr));
                        wx1 wx1Var8 = this.T0;
                        float[] fArr2 = new float[1];
                        fArr2[r15] = 0.1f;
                        arrayList2.add(ObjectAnimator.ofFloat(wx1Var8, (Property<wx1, Float>) property2, fArr2));
                        wx1 wx1Var9 = this.T0;
                        float[] fArr3 = new float[1];
                        fArr3[r15] = 0.0f;
                        arrayList2.add(ObjectAnimator.ofFloat(wx1Var9, (Property<wx1, Float>) property3, fArr3));
                    }
                    if (b02Var.getVisibility() == 0) {
                        float[] fArr4 = new float[1];
                        fArr4[r15] = 0.1f;
                        arrayList2.add(ObjectAnimator.ofFloat(b02Var, (Property<b02, Float>) property, fArr4));
                        float[] fArr5 = new float[1];
                        fArr5[r15] = 0.1f;
                        arrayList2.add(ObjectAnimator.ofFloat(b02Var, (Property<b02, Float>) property2, fArr5));
                        float[] fArr6 = new float[1];
                        fArr6[r15] = 0.0f;
                        arrayList2.add(ObjectAnimator.ofFloat(b02Var, (Property<b02, Float>) property3, fArr6));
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
                        this.g3.setInterpolator(r53.h);
                        this.g3.addListener(new v5(this, str, (byte) 10));
                        this.g3.start();
                    }
                    imageView2 = imageView;
                    if (str == null) {
                    }
                    this.g3.playTogether(arrayList2);
                    this.g3.setDuration(220L);
                    this.g3.setInterpolator(r53.h);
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
            if (this.V0 == null || !this.X0 || (!(this.m4 || (this.n4 && this.G2 == 2)) || hm.E || this.b8)) {
                if (getSendButtonInternal().getVisibility() == 0 || imageView4.getVisibility() == 0 || (((wx1Var3 = this.T0) != null && wx1Var3.getVisibility() == 0) || b02Var.getVisibility() == 0)) {
                    if (!z6) {
                        b02Var.setScaleX(0.1f);
                        b02Var.setScaleY(0.1f);
                        b02Var.setAlpha(0.0f);
                        setSlowModeButtonVisible(false);
                        getSendButtonInternal().setScaleX(0.1f);
                        getSendButtonInternal().setScaleY(0.1f);
                        getSendButtonInternal().setAlpha(0.0f);
                        getSendButtonInternal().setVisibility(8);
                        imageView4.setScaleX(0.1f);
                        imageView4.setScaleY(0.1f);
                        imageView4.setAlpha(0.0f);
                        imageView4.setVisibility(8);
                        wx1 wx1Var10 = this.T0;
                        if (wx1Var10 != null) {
                            wx1Var10.setScaleX(0.1f);
                            this.T0.setScaleY(0.1f);
                            this.T0.setAlpha(0.0f);
                            this.T0.setVisibility(8);
                        }
                        ay1Var.setScaleX(1.0f);
                        ay1Var.setScaleY(1.0f);
                        ay1Var.setAlpha(1.0f);
                        aVar2.setVisibility(0);
                        if (qrbVar != null) {
                            if (getVisibility() == 0) {
                                this.O3.P1();
                            }
                            this.F = 1.0f;
                            w2();
                            qrbVar.setScaleX(1.0f);
                            qrbVar.setVisibility(0);
                            D2(1);
                        }
                        if (wx1Var4 != null) {
                            ViewPropertyAnimator viewPropertyAnimator3 = this.f2;
                            if (viewPropertyAnimator3 != null) {
                                viewPropertyAnimator3.cancel();
                                this.f2 = null;
                            }
                            this.k2 = 1.0f;
                            wx1Var4.setAlpha(1.0f);
                            wx1Var4.setScaleX(1.0f);
                            wx1Var4.setScaleY(1.0f);
                        }
                        this.A2 = false;
                        xz1 xz1Var3 = this.O3;
                        if (xz1Var3 != null && xz1Var3.V()) {
                            h0();
                        }
                        if (this.y2 != null) {
                            xz1 xz1Var4 = this.O3;
                            if (xz1Var4 != null && xz1Var4.V()) {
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
                        if (qrbVar != null) {
                            if (qrbVar.getVisibility() != 0) {
                                qrbVar.setVisibility(0);
                                this.F = 0.0f;
                                w2();
                                qrbVar.setScaleX(0.0f);
                            }
                            this.h3 = new AnimatorSet();
                            ArrayList arrayList3 = new ArrayList();
                            arrayList3.add(ObjectAnimator.ofFloat(qrbVar, rx1Var, 1.0f));
                            arrayList3.add(ObjectAnimator.ofFloat(qrbVar, (Property<qrb, Float>) property, 1.0f));
                            u02 u02Var4 = this.R7;
                            if (u02Var4 != null) {
                                u02Var4.e(0, false, true);
                            }
                            if (wx1Var4 != null) {
                                ViewPropertyAnimator viewPropertyAnimator4 = this.f2;
                                if (viewPropertyAnimator4 != null) {
                                    viewPropertyAnimator4.cancel();
                                    this.f2 = null;
                                }
                                this.k2 = 1.0f;
                                arrayList3.add(ObjectAnimator.ofFloat(wx1Var4, (Property<wx1, Float>) property3, 1.0f));
                                arrayList3.add(ObjectAnimator.ofFloat(wx1Var4, (Property<wx1, Float>) property, 1.0f));
                                arrayList3.add(ObjectAnimator.ofFloat(wx1Var4, (Property<wx1, Float>) property2, 1.0f));
                            }
                            xz1 xz1Var5 = this.O3;
                            boolean z10 = xz1Var5 != null && xz1Var5.V();
                            this.A2 = false;
                            if (z10) {
                                h0();
                            }
                            dy1 dy1Var3 = this.y2;
                            if (dy1Var3 != null) {
                                if (z10) {
                                    dy1Var3.setVisibility(0);
                                    this.y2.setTag(1);
                                    this.y2.setPivotX(hm.L(44.0f));
                                    arrayList3.add(ObjectAnimator.ofFloat(this.y2, (Property<dy1, Float>) property3, 1.0f));
                                    arrayList3.add(ObjectAnimator.ofFloat(this.y2, (Property<dy1, Float>) property, 1.0f));
                                    arrayList3.add(n(0.0f));
                                    ImageView imageView7 = this.x2;
                                    if (imageView7 != null && imageView7.getVisibility() == 0) {
                                        imageView7.setVisibility(8);
                                    }
                                } else {
                                    dy1Var3.setAlpha(1.0f);
                                    this.y2.setScaleX(1.0f);
                                    this.y2.setScaleY(1.0f);
                                    this.y2.setTranslationX(0.0f);
                                }
                            }
                            this.h3.playTogether(arrayList3);
                            this.h3.setDuration(100L);
                            this.h3.addListener(new qx1(this, (byte) 9));
                            this.h3.start();
                            D2(1);
                            if (getVisibility() == 0) {
                                this.O3.P1();
                            }
                        }
                        aVar2.setVisibility(0);
                        this.g3 = new AnimatorSet();
                        this.k3 = (byte) 2;
                        ArrayList arrayList4 = new ArrayList();
                        zv1 zv1Var = this.E3;
                        TLRPC.Chat e = zv1Var == null ? null : zv1Var.e();
                        TLRPC.UserFull userFull = zv1Var == null ? this.L : zv1Var.s8;
                        if (e != null) {
                            if (!de2.v(e)) {
                                if (!de2.s(e)) {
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
                                wx1 wx1Var11 = this.T0;
                                if (wx1Var11 != null && wx1Var11.getVisibility() == 0) {
                                    wx1 wx1Var12 = this.T0;
                                    float[] fArr19 = new float[i2];
                                    fArr19[0] = 0.1f;
                                    arrayList4.add(ObjectAnimator.ofFloat(wx1Var12, (Property<wx1, Float>) property, fArr19));
                                    wx1 wx1Var13 = this.T0;
                                    float[] fArr20 = new float[i2];
                                    fArr20[0] = 0.1f;
                                    arrayList4.add(ObjectAnimator.ofFloat(wx1Var13, (Property<wx1, Float>) property2, fArr20));
                                    wx1 wx1Var14 = this.T0;
                                    float[] fArr21 = new float[i2];
                                    fArr21[0] = 0.0f;
                                    arrayList4.add(ObjectAnimator.ofFloat(wx1Var14, (Property<wx1, Float>) property3, fArr21));
                                } else if (b02Var.getVisibility() == 0) {
                                    float[] fArr22 = new float[i2];
                                    fArr22[0] = 0.1f;
                                    arrayList4.add(ObjectAnimator.ofFloat(b02Var, (Property<b02, Float>) property, fArr22));
                                    float[] fArr23 = new float[i2];
                                    fArr23[0] = 0.1f;
                                    arrayList4.add(ObjectAnimator.ofFloat(b02Var, (Property<b02, Float>) property2, fArr23));
                                    float[] fArr24 = new float[i2];
                                    fArr24[0] = 0.0f;
                                    arrayList4.add(ObjectAnimator.ofFloat(b02Var, (Property<b02, Float>) property3, fArr24));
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
                            this.g3.addListener(new qx1(this, (byte) 10));
                            this.g3.start();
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
                        this.g3.playTogether(arrayList4);
                        this.g3.setDuration(150L);
                        this.g3.addListener(new qx1(this, (byte) 10));
                        this.g3.start();
                    }
                }
            } else if (!z6) {
                b02Var.setScaleX(0.1f);
                b02Var.setScaleY(0.1f);
                b02Var.setAlpha(0.0f);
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
                b0();
                this.T0.setScaleX(1.0f);
                this.T0.setScaleY(1.0f);
                this.T0.setAlpha(1.0f);
                this.T0.setVisibility(0);
                if (qrbVar != null) {
                    if (getVisibility() == 0) {
                        this.O3.P1();
                    }
                    qrbVar.setVisibility(0);
                    D2(1);
                }
                this.A2 = false;
                xz1 xz1Var6 = this.O3;
                boolean z11 = xz1Var6 != null && xz1Var6.V();
                if (z11) {
                    h0();
                }
                dy1 dy1Var4 = this.y2;
                if (dy1Var4 != null) {
                    if (z11) {
                        dy1Var4.setVisibility(0);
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
                if (qrbVar != null && !this.l3) {
                    qrbVar.setVisibility(0);
                    this.h3 = new AnimatorSet();
                    ArrayList arrayList5 = new ArrayList();
                    arrayList5.add(ObjectAnimator.ofFloat(qrbVar, rx1Var, 1.0f));
                    arrayList5.add(ObjectAnimator.ofFloat(qrbVar, (Property<qrb, Float>) property, 1.0f));
                    u02 u02Var5 = this.R7;
                    if (u02Var5 != null) {
                        u02Var5.e(0, false, true);
                    }
                    if (wx1Var4 != null) {
                        ViewPropertyAnimator viewPropertyAnimator5 = this.f2;
                        if (viewPropertyAnimator5 != null) {
                            viewPropertyAnimator5.cancel();
                            this.f2 = null;
                        }
                        this.k2 = 1.0f;
                        arrayList5.add(ObjectAnimator.ofFloat(wx1Var4, (Property<wx1, Float>) property3, 1.0f));
                        arrayList5.add(ObjectAnimator.ofFloat(wx1Var4, (Property<wx1, Float>) property, 1.0f));
                        arrayList5.add(ObjectAnimator.ofFloat(wx1Var4, (Property<wx1, Float>) property2, 1.0f));
                    }
                    xz1 xz1Var7 = this.O3;
                    boolean z12 = xz1Var7 != null && xz1Var7.V();
                    this.A2 = false;
                    if (z12) {
                        h0();
                    }
                    dy1 dy1Var5 = this.y2;
                    if (dy1Var5 != null) {
                        dy1Var5.setScaleY(1.0f);
                        dy1 dy1Var6 = this.y2;
                        if (z12) {
                            dy1Var6.setVisibility(0);
                            this.y2.setTag(1);
                            this.y2.setPivotX(hm.L(44.0f));
                            arrayList5.add(ObjectAnimator.ofFloat(this.y2, (Property<dy1, Float>) property3, 1.0f));
                            arrayList5.add(ObjectAnimator.ofFloat(this.y2, (Property<dy1, Float>) property, 1.0f));
                            arrayList5.add(n(0.0f));
                        } else {
                            dy1Var6.setAlpha(1.0f);
                            this.y2.setScaleX(1.0f);
                            this.y2.setTranslationX(0.0f);
                        }
                    }
                    this.h3.playTogether(arrayList5);
                    this.h3.setDuration(100L);
                    this.h3.addListener(new qx1(this, (byte) 7));
                    this.h3.start();
                    D2(1);
                    if (getVisibility() == 0) {
                        this.O3.P1();
                    }
                }
                b0();
                this.T0.setVisibility(0);
                this.g3 = new AnimatorSet();
                this.k3 = (byte) 4;
                ArrayList arrayList6 = new ArrayList();
                arrayList6.add(ObjectAnimator.ofFloat(this.T0, (Property<wx1, Float>) property, 1.0f));
                arrayList6.add(ObjectAnimator.ofFloat(this.T0, (Property<wx1, Float>) property2, 1.0f));
                arrayList6.add(ObjectAnimator.ofFloat(this.T0, (Property<wx1, Float>) property3, 1.0f));
                if (imageView4.getVisibility() == 0) {
                    arrayList6.add(ObjectAnimator.ofFloat(imageView4, (Property<ImageView, Float>) property, 0.1f));
                    arrayList6.add(ObjectAnimator.ofFloat(imageView4, (Property<ImageView, Float>) property2, 0.1f));
                    arrayList6.add(ObjectAnimator.ofFloat(imageView4, (Property<ImageView, Float>) property3, 0.0f));
                } else if (aVar2.getVisibility() == 0) {
                    arrayList6.add(ObjectAnimator.ofFloat(ay1Var, (Property<ay1, Float>) property, 0.1f));
                    arrayList6.add(ObjectAnimator.ofFloat(ay1Var, (Property<ay1, Float>) property2, 0.1f));
                    arrayList6.add(ObjectAnimator.ofFloat(ay1Var, (Property<ay1, Float>) property3, 0.0f));
                } else if (b02Var.getVisibility() == 0) {
                    arrayList6.add(ObjectAnimator.ofFloat(b02Var, (Property<b02, Float>) property, 0.1f));
                    arrayList6.add(ObjectAnimator.ofFloat(b02Var, (Property<b02, Float>) property2, 0.1f));
                    arrayList6.add(ObjectAnimator.ofFloat(b02Var, (Property<b02, Float>) property3, 0.0f));
                } else {
                    arrayList6.add(ObjectAnimator.ofFloat(getSendButtonInternal(), (Property<View, Float>) property, 0.1f));
                    arrayList6.add(ObjectAnimator.ofFloat(getSendButtonInternal(), (Property<View, Float>) property2, 0.1f));
                    arrayList6.add(ObjectAnimator.ofFloat(getSendButtonInternal(), (Property<View, Float>) property3, 0.0f));
                }
                this.g3.playTogether(arrayList6);
                this.g3.setDuration(250L);
                this.g3.addListener(new qx1(this, (byte) 8));
                this.g3.start();
            }
        } else if (b02Var.getVisibility() != 0) {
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
                if (qrbVar != null) {
                    this.h3 = new AnimatorSet();
                    ArrayList arrayList7 = new ArrayList();
                    arrayList7.add(ObjectAnimator.ofFloat(qrbVar, rx1Var, 0.0f));
                    arrayList7.add(ObjectAnimator.ofFloat(qrbVar, (Property<qrb, Float>) property, 0.5f));
                    this.A2 = false;
                    xz1 xz1Var8 = this.O3;
                    boolean z13 = xz1Var8 != null && xz1Var8.V();
                    if (z13) {
                        h0();
                    }
                    u02 u02Var6 = this.R7;
                    if (u02Var6 != null) {
                        u02Var6.e(0, false, true);
                    }
                    if (wx1Var4 != null) {
                        this.k2 = 0.0f;
                        arrayList7.add(ObjectAnimator.ofFloat(wx1Var4, (Property<wx1, Float>) property3, 0.0f));
                        arrayList7.add(ObjectAnimator.ofFloat(wx1Var4, (Property<wx1, Float>) property, 0.5f));
                        arrayList7.add(ObjectAnimator.ofFloat(wx1Var4, (Property<wx1, Float>) property2, 0.5f));
                    }
                    dy1 dy1Var7 = this.y2;
                    if (dy1Var7 != null) {
                        dy1Var7.setScaleY(1.0f);
                        dy1 dy1Var8 = this.y2;
                        if (z13) {
                            dy1Var8.setVisibility(0);
                            this.y2.setTag(1);
                            this.y2.setPivotX(hm.L(44.0f));
                            arrayList7.add(n(0.0f));
                            arrayList7.add(ObjectAnimator.ofFloat(this.y2, (Property<dy1, Float>) property3, 1.0f));
                            arrayList7.add(ObjectAnimator.ofFloat(this.y2, (Property<dy1, Float>) property, 1.0f));
                        } else {
                            dy1Var8.setTranslationX(0.0f);
                            this.y2.setAlpha(1.0f);
                            this.y2.setScaleX(1.0f);
                        }
                    }
                    this.h3.playTogether(arrayList7);
                    this.h3.setDuration(100L);
                    this.h3.addListener(new qx1(this, (byte) 5));
                    this.h3.start();
                    D2(0);
                    if (this.O3 != null && getVisibility() == 0) {
                        this.O3.R();
                    }
                    b3 = 5;
                }
                this.k3 = b3;
                this.g3 = new AnimatorSet();
                ArrayList arrayList8 = new ArrayList();
                if (aVar2.getVisibility() == 0) {
                    r152 = 0;
                    arrayList8.add(ObjectAnimator.ofFloat(ay1Var, (Property<ay1, Float>) property, 0.1f));
                    arrayList8.add(ObjectAnimator.ofFloat(ay1Var, (Property<ay1, Float>) property2, 0.1f));
                    arrayList8.add(ObjectAnimator.ofFloat(ay1Var, (Property<ay1, Float>) property3, 0.0f));
                } else {
                    r152 = 0;
                }
                wx1 wx1Var15 = this.T0;
                if (wx1Var15 != null && wx1Var15.getVisibility() == 0) {
                    wx1 wx1Var16 = this.T0;
                    float[] fArr28 = new float[1];
                    fArr28[r152] = 0.1f;
                    arrayList8.add(ObjectAnimator.ofFloat(wx1Var16, (Property<wx1, Float>) property, fArr28));
                    wx1 wx1Var17 = this.T0;
                    float[] fArr29 = new float[1];
                    fArr29[r152] = 0.1f;
                    arrayList8.add(ObjectAnimator.ofFloat(wx1Var17, (Property<wx1, Float>) property2, fArr29));
                    wx1 wx1Var18 = this.T0;
                    float[] fArr30 = new float[1];
                    fArr30[r152] = 0.0f;
                    arrayList8.add(ObjectAnimator.ofFloat(wx1Var18, (Property<wx1, Float>) property3, fArr30));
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
                arrayList8.add(ObjectAnimator.ofFloat(b02Var, (Property<b02, Float>) property, fArr34));
                float[] fArr35 = new float[1];
                fArr35[r152] = 1.0f;
                arrayList8.add(ObjectAnimator.ofFloat(b02Var, (Property<b02, Float>) property2, fArr35));
                float[] fArr36 = new float[1];
                fArr36[r152] = 1.0f;
                arrayList8.add(ObjectAnimator.ofFloat(b02Var, (Property<b02, Float>) property3, fArr36));
                setSlowModeButtonVisible(true);
                this.g3.playTogether(arrayList8);
                this.g3.setDuration(220L);
                this.g3.setInterpolator(r53.h);
                this.g3.addListener(new qx1(this, (byte) 6));
                this.g3.start();
            } else {
                b02Var.setScaleX(1.0f);
                b02Var.setScaleY(1.0f);
                b02Var.setAlpha(1.0f);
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
                wx1 wx1Var19 = this.T0;
                if (wx1Var19 == null || wx1Var19.getVisibility() != 0) {
                    i3 = 8;
                } else {
                    this.T0.setScaleX(0.1f);
                    this.T0.setScaleY(0.1f);
                    this.T0.setAlpha(0.0f);
                    i3 = 8;
                    this.T0.setVisibility(8);
                }
                if (qrbVar != null) {
                    qrbVar.setVisibility(i3);
                    if (this.O3 != null && getVisibility() == 0) {
                        this.O3.R();
                    }
                    z4 = false;
                    D2(0);
                    u02 u02Var7 = this.R7;
                    if (u02Var7 != null) {
                        u02Var7.e(0, false, false);
                    }
                    if (wx1Var4 != null) {
                        this.k2 = 0.0f;
                        wx1Var4.setAlpha(0.0f);
                        wx1Var4.setScaleX(0.5f);
                        wx1Var4.setScaleY(0.5f);
                    }
                } else {
                    z4 = false;
                }
                this.A2 = z4;
                xz1 xz1Var9 = this.O3;
                boolean z14 = xz1Var9 != null && xz1Var9.V();
                if (z14) {
                    h0();
                }
                dy1 dy1Var9 = this.y2;
                if (dy1Var9 != null) {
                    if (z14) {
                        dy1Var9.setVisibility(0);
                        this.y2.setTag(1);
                    }
                    this.y2.setTranslationX(0.0f);
                    this.y2.setAlpha(1.0f);
                    this.y2.setScaleX(1.0f);
                    this.y2.setScaleY(1.0f);
                }
            }
        }
        cy1Var = cy1Var2;
        z3 = false;
        if (this.k6) {
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:100:0x03e6  */
    /* JADX WARN: Removed duplicated region for block: B:101:0x037a  */
    /* JADX WARN: Removed duplicated region for block: B:102:0x0342  */
    /* JADX WARN: Removed duplicated region for block: B:71:0x0340  */
    /* JADX WARN: Removed duplicated region for block: B:74:0x034f  */
    /* JADX WARN: Removed duplicated region for block: B:77:0x0377  */
    /* JADX WARN: Removed duplicated region for block: B:80:0x03a6  */
    /* JADX WARN: Removed duplicated region for block: B:82:0x03e3  */
    /* JADX WARN: Removed duplicated region for block: B:85:0x03ed  */
    /* JADX WARN: Removed duplicated region for block: B:88:0x0402  */
    /* JADX WARN: Removed duplicated region for block: B:91:0x040f  */
    /* JADX WARN: Removed duplicated region for block: B:95:0x042a  */
    /* JADX WARN: Removed duplicated region for block: B:99:0x0409  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void P0(boolean z) {
        ArrayList arrayList;
        int i;
        ty1 ty1Var;
        ArrayList arrayList2;
        AnimatorSet animatorSet;
        AnimatorSet animatorSet2;
        eq0 eq0Var;
        char c;
        AnimatorSet animatorSet3 = this.j3;
        if (animatorSet3 == null || !animatorSet3.isRunning()) {
            this.q7 = true;
            if (this.J1) {
                X1(true);
            }
            this.R3 = null;
            this.Q3 = null;
            this.S3 = null;
            this.T3 = null;
            sjc sjcVar = this.g1;
            if (sjcVar != null) {
                sjcVar.a(true);
            }
            ay1 ay1Var = this.c1;
            if (ay1Var != null) {
                ay1Var.setVisibility(0);
            }
            rx1 rx1Var = this.R4;
            rx1 rx1Var2 = this.N4;
            rx1 rx1Var3 = this.P4;
            Property property = View.SCALE_Y;
            Property property2 = View.SCALE_X;
            ux1 ux1Var = this.R0;
            Property property3 = View.ALPHA;
            wx1 wx1Var = this.g2;
            if (z) {
                if (wx1Var != null) {
                    this.k2 = 0.0f;
                    wx1Var.setAlpha(0.0f);
                    wx1Var.setScaleX(0.0f);
                    wx1Var.setScaleY(0.0f);
                }
                this.n = 0.0f;
                this.h = 0.0f;
                B2();
                this.j3 = new AnimatorSet();
                ArrayList arrayList3 = new ArrayList();
                arrayList3.add(ObjectAnimator.ofFloat(ux1Var, rx1Var3, this.B0 ? 0.5f : 1.0f));
                arrayList3.add(ObjectAnimator.ofFloat(ux1Var, rx1Var2, 1.0f));
                arrayList3.add(ObjectAnimator.ofFloat(this.h1, (Property<t49, Float>) property3, 0.0f));
                arrayList3.add(ObjectAnimator.ofFloat(this.h1, (Property<t49, Float>) property2, 0.0f));
                arrayList3.add(ObjectAnimator.ofFloat(this.h1, (Property<t49, Float>) property, 0.0f));
                arrayList3.add(ObjectAnimator.ofFloat(this.f1, (Property<sx1, Float>) property3, 0.0f));
                if (wx1Var != null) {
                    ViewPropertyAnimator viewPropertyAnimator = this.f2;
                    if (viewPropertyAnimator != null) {
                        viewPropertyAnimator.cancel();
                        this.f2 = null;
                    }
                    this.k2 = 1.0f;
                    arrayList3.add(ObjectAnimator.ofFloat(wx1Var, (Property<wx1, Float>) property3, 1.0f));
                    arrayList3.add(ObjectAnimator.ofFloat(wx1Var, (Property<wx1, Float>) property2, 1.0f));
                    arrayList3.add(ObjectAnimator.ofFloat(wx1Var, (Property<wx1, Float>) property, 1.0f));
                }
                arrayList3.add(ObjectAnimator.ofFloat(this.F0, (Property<ty1, Float>) property3, 1.0f));
                arrayList3.add(ObjectAnimator.ofFloat(this.F0, rx1Var, 0.0f));
                l lVar = this.D2;
                if (lVar != null) {
                    arrayList3.add(ObjectAnimator.ofFloat(lVar, (Property<l, Float>) property3, 0.0f));
                    this.D2.f();
                }
                this.j3.playTogether(arrayList3);
                eq0 eq0Var2 = this.m0;
                if (eq0Var2 != null) {
                    eq0Var2.setAlpha(0.0f);
                    this.m0.setScaleY(0.0f);
                    this.m0.setScaleX(0.0f);
                    this.j3.playTogether(ObjectAnimator.ofFloat(this.m0, (Property<eq0, Float>) property3, 1.0f), ObjectAnimator.ofFloat(this.m0, (Property<eq0, Float>) property2, 1.0f), ObjectAnimator.ofFloat(this.m0, (Property<eq0, Float>) property, 1.0f));
                }
                this.j3.setDuration(150L);
                this.j3.addListener(new qx1(this, (byte) 4));
            } else {
                boolean z2 = this.z5;
                t49 t49Var = this.h1;
                if (t49Var != null && !z2) {
                    t49Var.d();
                }
                AnimatorSet animatorSet4 = new AnimatorSet();
                ArrayList arrayList4 = new ArrayList();
                boolean z3 = this.d1;
                long j = 600;
                Property property4 = View.TRANSLATION_X;
                if (z3) {
                    arrayList4.add(ObjectAnimator.ofFloat(this.g1, (Property<sjc, Float>) property3, 0.0f));
                    arrayList4.add(ObjectAnimator.ofFloat(this.g1, (Property<sjc, Float>) property4, -hm.L(20.0f)));
                    arrayList4.add(ObjectAnimator.ofFloat(this.F0, rx1Var, 0.0f));
                    l lVar2 = this.D2;
                    if (lVar2 != null) {
                        arrayList4.add(ObjectAnimator.ofFloat(lVar2, (Property<l, Float>) property3, 0.0f));
                        this.D2.f();
                    }
                    animatorSet4.playTogether(arrayList4);
                    float f = this.s;
                    ty1 ty1Var2 = this.F0;
                    if (f == 1.0f) {
                        animatorSet4.playTogether(ObjectAnimator.ofFloat(ty1Var2, (Property<ty1, Float>) property3, 1.0f));
                    } else {
                        ObjectAnimator ofFloat = ObjectAnimator.ofFloat(ty1Var2, (Property<ty1, Float>) property3, 1.0f);
                        ofFloat.setStartDelay(750L);
                        ofFloat.setDuration(200L);
                        animatorSet4.playTogether(ofFloat);
                    }
                } else {
                    ty1 ty1Var3 = this.F0;
                    if (ty1Var3 == null || this.s != 1.0f || z2) {
                        this.H = 0.0f;
                        F2();
                        if (z2 && (ty1Var = this.F0) != null) {
                            ty1Var.setAlpha(0.0f);
                        }
                        ObjectAnimator ofFloat2 = ObjectAnimator.ofFloat(this.F0, (Property<ty1, Float>) property3, 1.0f);
                        arrayList = arrayList4;
                        ofFloat2.setStartDelay(z2 ? 600L : 750L);
                        ofFloat2.setDuration(z2 ? 360L : 200L);
                        if (z2) {
                            ofFloat2.setInterpolator(r53.g);
                        }
                        i = 1;
                        animatorSet4.playTogether(ofFloat2);
                    } else {
                        ty1Var3.setAlpha(1.0f);
                        this.H = 0.0f;
                        F2();
                        arrayList = arrayList4;
                        i = 1;
                    }
                    if (z2) {
                        arrayList2 = arrayList;
                    } else {
                        m89 m89Var = this.i1;
                        float[] fArr = new float[i];
                        fArr[0] = 0.0f;
                        ObjectAnimator ofFloat3 = ObjectAnimator.ofFloat(m89Var, (Property<m89, Float>) property3, fArr);
                        arrayList2 = arrayList;
                        arrayList2.add(ofFloat3);
                        m89 m89Var2 = this.i1;
                        float[] fArr2 = new float[i];
                        fArr2[0] = -hm.L(20.0f);
                        arrayList2.add(ObjectAnimator.ofFloat(m89Var2, (Property<m89, Float>) property4, fArr2));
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
                    this.J7 = Math.max(this.J7, SystemClock.uptimeMillis() + 270);
                    if (wx1Var != null) {
                        ViewPropertyAnimator viewPropertyAnimator2 = this.f2;
                        if (viewPropertyAnimator2 != null) {
                            viewPropertyAnimator2.cancel();
                            this.f2 = null;
                        }
                        this.k2 = 0.0f;
                        wx1Var.setAlpha(0.0f);
                    }
                    w2();
                    hm.d3(new ow1(this, (byte) 6), 260L);
                } else if (wx1Var != null) {
                    ViewPropertyAnimator viewPropertyAnimator3 = this.f2;
                    if (viewPropertyAnimator3 != null) {
                        viewPropertyAnimator3.cancel();
                        this.f2 = null;
                    }
                    this.k2 = 0.0f;
                    wx1Var.setAlpha(0.0f);
                    wx1Var.setScaleX(0.0f);
                    wx1Var.setScaleY(0.0f);
                    animatorSet = new AnimatorSet();
                    this.k2 = 1.0f;
                    animatorSet.playTogether(ObjectAnimator.ofFloat(wx1Var, (Property<wx1, Float>) property3, 1.0f), ObjectAnimator.ofFloat(wx1Var, (Property<wx1, Float>) property2, 1.0f), ObjectAnimator.ofFloat(wx1Var, (Property<wx1, Float>) property, 1.0f));
                    animatorSet.setDuration(150L);
                    this.n = 0.0f;
                    this.h = !z2 ? 0.6f : 0.0f;
                    B2();
                    AnimatorSet animatorSet5 = new AnimatorSet();
                    float f2 = z2 ? 0.6f : 0.0f;
                    animatorSet2 = animatorSet;
                    animatorSet5.playTogether(ObjectAnimator.ofFloat(this.h1, (Property<t49, Float>) property3, 0.0f), ObjectAnimator.ofFloat(this.h1, (Property<t49, Float>) property2, f2), ObjectAnimator.ofFloat(this.h1, (Property<t49, Float>) property, f2), ObjectAnimator.ofFloat(ux1Var, rx1Var3, !this.B0 ? 0.5f : 1.0f), ObjectAnimator.ofFloat(ux1Var, rx1Var2, 1.0f));
                    eq0Var = this.m0;
                    if (eq0Var != null) {
                        eq0Var.setAlpha(0.0f);
                        this.m0.setScaleY(0.0f);
                        this.m0.setScaleX(0.0f);
                        animatorSet5.playTogether(ObjectAnimator.ofFloat(this.m0, (Property<eq0, Float>) property3, 1.0f), ObjectAnimator.ofFloat(this.m0, (Property<eq0, Float>) property2, 1.0f), ObjectAnimator.ofFloat(this.m0, (Property<eq0, Float>) property, 1.0f));
                    }
                    animatorSet5.setDuration(!z2 ? 260L : 150L);
                    if (z2) {
                        animatorSet5.setInterpolator(r53.g);
                        j = 0;
                    }
                    animatorSet5.setStartDelay(j);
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
                animatorSet = null;
                this.n = 0.0f;
                this.h = !z2 ? 0.6f : 0.0f;
                B2();
                AnimatorSet animatorSet52 = new AnimatorSet();
                if (z2) {
                }
                animatorSet2 = animatorSet;
                animatorSet52.playTogether(ObjectAnimator.ofFloat(this.h1, (Property<t49, Float>) property3, 0.0f), ObjectAnimator.ofFloat(this.h1, (Property<t49, Float>) property2, f2), ObjectAnimator.ofFloat(this.h1, (Property<t49, Float>) property, f2), ObjectAnimator.ofFloat(ux1Var, rx1Var3, !this.B0 ? 0.5f : 1.0f), ObjectAnimator.ofFloat(ux1Var, rx1Var2, 1.0f));
                eq0Var = this.m0;
                if (eq0Var != null) {
                }
                animatorSet52.setDuration(!z2 ? 260L : 150L);
                if (z2) {
                }
                animatorSet52.setStartDelay(j);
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
    public final void P1(s67 s67Var, n67 n67Var, boolean z) {
        float f;
        float f2;
        int i;
        sx1 sx1Var;
        CharSequence charSequence;
        CharSequence charSequence2;
        int i2;
        ty1 ty1Var;
        ty1 ty1Var2;
        sx1 sx1Var2;
        boolean z2;
        dy1 dy1Var;
        if (this.Q3 == null && this.T3 == null && this.O2 != s67Var) {
            c0();
            byte b = 1;
            boolean z3 = this.O2 != null;
            this.O2 = s67Var;
            this.P2 = z;
            sx1 sx1Var3 = this.p2;
            qrb qrbVar = this.e2;
            ImageView imageView = this.Q0;
            wx1 wx1Var = this.g2;
            a aVar = this.a1;
            if (s67Var != null) {
                this.v7 = n67Var != null ? n67Var.j : s67Var.k.invert_media;
                Z(false);
                this.u2.setOnClickListener(new sw1(this, (byte) 21));
                if (this.O2.o5()) {
                    long j = this.l5;
                    if (j > 0) {
                        this.u2.i(1, j, true);
                        this.u2.setLayoutParams(dve.e(44, 44, 85));
                        this.u2.requestLayout();
                        sx1Var = sx1Var3;
                        this.u2.setOnLongClickListener(new s(this, s67Var, n67Var, b));
                        this.u2.setVisibility(0);
                        this.u2.setScaleX(0.1f);
                        this.u2.setScaleY(0.1f);
                        this.u2.setAlpha(0.0f);
                        this.u2.animate().alpha(1.0f).scaleX(1.0f).scaleY(1.0f).setDuration(150L).setInterpolator(r53.f).start();
                        k5 k5Var = this.S;
                        if (z) {
                            this.d0 = ye7.t1(k5Var.a).u1();
                            charSequence = this.O2.v;
                        } else {
                            this.d0 = ye7.t1(k5Var.a).I0();
                            charSequence = this.O2.z;
                        }
                        if (charSequence == null) {
                            ty1 ty1Var3 = this.F0;
                            TextPaint paint = ty1Var3 != null ? ty1Var3.getPaint() : null;
                            if (paint == null) {
                                paint = new TextPaint();
                                paint.setTextSize(hm.L(18.0f));
                            }
                            charSequence2 = q(paint.getFontMetricsInt(), charSequence, this.O2.k.entities);
                        } else {
                            charSequence2 = "";
                        }
                        if (this.K2 == null && !z3) {
                            ty1 ty1Var4 = this.F0;
                            this.K2 = (ty1Var4 != null || ty1Var4.length() <= 0) ? null : this.F0.getText();
                            this.L2 = this.N3;
                        }
                        s67 s67Var2 = this.O2;
                        TLRPC.MessageMedia messageMedia = s67Var2.k.media;
                        this.N3 = ((messageMedia instanceof TLRPC.TL_messageMediaWebPage) || !messageMedia.manual) && ((i2 = s67Var2.D) == 0 || i2 == 19);
                        if (this.o3) {
                            vj1 vj1Var = new vj1(this, charSequence2, (byte) 29);
                            this.a0 = vj1Var;
                            hm.d3(vj1Var, 200L);
                        } else {
                            vj1 vj1Var2 = this.a0;
                            if (vj1Var2 != null) {
                                hm.r(vj1Var2);
                                this.a0 = null;
                            }
                            setFieldText(charSequence2);
                        }
                        ty1Var = this.F0;
                        if (ty1Var != null) {
                            ty1Var.requestFocus();
                        }
                        q1();
                        ty1Var2 = this.F0;
                        if (ty1Var2 != null) {
                            FrameLayout.LayoutParams layoutParams = (FrameLayout.LayoutParams) ty1Var2.getLayoutParams();
                            layoutParams.rightMargin = hm.L(4.0f);
                            this.F0.setLayoutParams(layoutParams);
                        }
                        sx1Var2 = this.f1;
                        if (sx1Var2 == null) {
                            FrameLayout.LayoutParams layoutParams2 = (FrameLayout.LayoutParams) sx1Var2.getLayoutParams();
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
                        qrbVar.setVisibility(8);
                        if (wx1Var != null) {
                            this.k2 = 0.0f;
                            wx1Var.setAlpha(0.0f);
                            wx1Var.setScaleX(0.5f);
                            wx1Var.setScaleY(0.5f);
                        }
                        sx1Var.setVisibility(8);
                        dy1Var = this.y2;
                        if (dy1Var != null) {
                            dy1Var.setVisibility(8);
                        }
                    }
                }
                sx1Var = sx1Var3;
                this.u2.i(1, 0L, true);
                this.u2.setLayoutParams(dve.e(44, 44, 85));
                this.u2.requestLayout();
                this.u2.setOnLongClickListener(new s(this, s67Var, n67Var, b));
                this.u2.setVisibility(0);
                this.u2.setScaleX(0.1f);
                this.u2.setScaleY(0.1f);
                this.u2.setAlpha(0.0f);
                this.u2.animate().alpha(1.0f).scaleX(1.0f).scaleY(1.0f).setDuration(150L).setInterpolator(r53.f).start();
                k5 k5Var2 = this.S;
                if (z) {
                }
                if (charSequence == null) {
                }
                if (this.K2 == null) {
                    ty1 ty1Var42 = this.F0;
                    this.K2 = (ty1Var42 != null || ty1Var42.length() <= 0) ? null : this.F0.getText();
                    this.L2 = this.N3;
                }
                s67 s67Var22 = this.O2;
                TLRPC.MessageMedia messageMedia2 = s67Var22.k.media;
                this.N3 = ((messageMedia2 instanceof TLRPC.TL_messageMediaWebPage) || !messageMedia2.manual) && ((i2 = s67Var22.D) == 0 || i2 == 19);
                if (this.o3) {
                }
                ty1Var = this.F0;
                if (ty1Var != null) {
                }
                q1();
                ty1Var2 = this.F0;
                if (ty1Var2 != null) {
                }
                sx1Var2 = this.f1;
                if (sx1Var2 == null) {
                }
                getSendButtonInternal().setVisibility(8);
                setSlowModeButtonVisible(z2);
                imageView.setVisibility(8);
                aVar.setVisibility(8);
                qrbVar.setVisibility(8);
                if (wx1Var != null) {
                }
                sx1Var.setVisibility(8);
                dy1Var = this.y2;
                if (dy1Var != null) {
                }
            } else {
                vj1 vj1Var3 = this.a0;
                if (vj1Var3 != null) {
                    hm.r(vj1Var3);
                    this.a0 = null;
                }
                cy1 cy1Var = this.u2;
                if (cy1Var != null) {
                    cy1Var.setVisibility(8);
                }
                this.d0 = -1;
                this.O3.n();
                sx1Var3.setVisibility(0);
                imageView.setScaleX(0.1f);
                imageView.setScaleY(0.1f);
                imageView.setAlpha(0.0f);
                imageView.setVisibility(8);
                int i3 = this.H0;
                b02 b02Var = this.G0;
                if (i3 <= 0 || c()) {
                    getSendButtonInternal().setScaleX(0.1f);
                    getSendButtonInternal().setScaleY(0.1f);
                    getSendButtonInternal().setAlpha(0.0f);
                    getSendButtonInternal().setVisibility(8);
                    b02Var.setScaleX(0.1f);
                    b02Var.setScaleY(0.1f);
                    b02Var.setAlpha(0.0f);
                    setSlowModeButtonVisible(false);
                    f = 1.0f;
                    qrbVar.setScaleX(1.0f);
                    this.F = 1.0f;
                    w2();
                    qrbVar.setVisibility(0);
                    if (wx1Var != null) {
                        this.k2 = 1.0f;
                        wx1Var.setAlpha(1.0f);
                        wx1Var.setScaleX(1.0f);
                        wx1Var.setScaleY(1.0f);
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
                        b02Var.setScaleX(0.1f);
                        b02Var.setScaleY(0.1f);
                        f2 = 0.0f;
                        b02Var.setAlpha(0.0f);
                        setSlowModeButtonVisible(false);
                        i = 8;
                    } else {
                        f2 = 0.0f;
                        getSendButtonInternal().setScaleX(0.1f);
                        getSendButtonInternal().setScaleY(0.1f);
                        getSendButtonInternal().setAlpha(0.0f);
                        i = 8;
                        getSendButtonInternal().setVisibility(8);
                        b02Var.setScaleX(1.0f);
                        b02Var.setScaleY(1.0f);
                        b02Var.setAlpha(1.0f);
                        setSlowModeButtonVisible(true);
                    }
                    qrbVar.setScaleX(0.01f);
                    this.F = f2;
                    w2();
                    qrbVar.setVisibility(i);
                    if (wx1Var != null) {
                        this.k2 = f2;
                        wx1Var.setAlpha(f2);
                        wx1Var.setScaleX(0.5f);
                        wx1Var.setScaleY(0.5f);
                    }
                    aVar.setScaleX(0.1f);
                    aVar.setScaleY(0.1f);
                    aVar.setAlpha(f2);
                    aVar.setVisibility(i);
                    f = 1.0f;
                }
                h0();
                dy1 dy1Var2 = this.y2;
                if (dy1Var2 != null && dy1Var2.getTag() != null) {
                    this.y2.setScaleX(f);
                    this.y2.setScaleY(f);
                    this.y2.setAlpha(f);
                    this.y2.setVisibility(0);
                }
                zv1 zv1Var = this.E3;
                if (zv1Var != null) {
                    zv1Var.H5 = null;
                    zv1Var.Y5 = null;
                    w67 w67Var = zv1Var.x5;
                    if (w67Var != null) {
                        w67Var.e(this.R, null, "", null, null, null);
                    }
                    this.M3 = null;
                    this.N3 = true;
                    zv1Var.D6();
                }
                c0();
                ty1 ty1Var5 = this.F0;
                if (ty1Var5 != null) {
                    ty1Var5.setText(this.K2);
                    ty1 ty1Var6 = this.F0;
                    ty1Var6.setSelection(ty1Var6.length());
                }
                this.K2 = null;
                this.N3 = this.L2;
                if (getVisibility() == 0) {
                    this.O3.P1();
                }
                D2(1);
            }
            C2(true);
            M2(true);
            A2();
            J2();
        }
    }

    /* JADX WARN: Code restructure failed: missing block: B:12:0x0056, code lost:
    
        if (((java.lang.Integer) jaa.B(r9.R).f.g(r9.F3, 0)).intValue() > 0) goto L15;
     */
    /* JADX WARN: Removed duplicated region for block: B:23:0x00a4 A[ADDED_TO_REGION] */
    /* JADX WARN: Removed duplicated region for block: B:30:0x00de  */
    /* JADX WARN: Removed duplicated region for block: B:33:? A[RETURN, SYNTHETIC] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void P2() {
        int i;
        byte b = 0;
        int currentTime = ConnectionsManager.getInstance(this.R).getCurrentTime();
        hm.r(this.I0);
        this.I0 = null;
        TLRPC.ChatFull chatFull = this.S2;
        if (chatFull != null && chatFull.slowmode_seconds != 0 && chatFull.slowmode_next_send_date <= currentTime) {
            boolean z = ((Integer) jaa.B(this.R).h.g(this.F3, 0)).intValue() > 0;
            if (!z) {
            }
            if (!de2.N(ye7.t1(this.S.a).N0(Long.valueOf(this.S2.id))) && !de2.i0(this.S2)) {
                i = this.S2.slowmode_seconds;
                this.H0 = z ? ConnectionsManager.DEFAULT_DATACENTER_ID : 2147483646;
                if (this.H0 != 0 || i <= 0) {
                    this.H0 = 0;
                } else {
                    String h0 = hm.h0(Math.max(1, i), false);
                    b02 b02Var = this.G0;
                    ((yoa) b02Var.c).l(h0, false);
                    b02Var.invalidate();
                    xz1 xz1Var = this.O3;
                    if (xz1Var != null) {
                        xz1Var.a1(b02Var, ((yoa) b02Var.c).getText(), false);
                    }
                    ix1 ix1Var = new ix1(this, b);
                    this.I0 = ix1Var;
                    hm.d3(ix1Var, 100L);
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
                ye7.t1(this.S.a).f3(0, this.S2.id, true);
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

    public final void Q() {
        if (this.V0 != null) {
            Point point = hm.q;
            int i = point.x > point.y ? this.n3 : this.m3;
            int L = ((((this.d2 - hm.m) - hm.n) - hm.L(6.0f)) - org.telegram.ui.ActionBar.a.getCurrentActionBarHeight()) - getHeight();
            if (this.G2 == 2) {
                L = Math.min(L, hm.L(175.0f) + i);
            }
            int i2 = this.V0.getLayoutParams().height;
            if (i2 != L) {
                AnimatorSet animatorSet = this.q4;
                if (animatorSet != null) {
                    animatorSet.cancel();
                    this.q4 = null;
                }
                this.s4 = L;
                byte b = 1;
                qy1 qy1Var = this.i4;
                if (i2 > L) {
                    ow1 ow1Var = new ow1(this, (byte) 28);
                    this.V0.setLayerType(2, null);
                    if (this.w) {
                        this.x = ow1Var;
                    } else {
                        AnimatorSet animatorSet2 = new AnimatorSet();
                        z5d z5dVar = this.Q7;
                        int i3 = this.s4 - i;
                        if (z5dVar != null) {
                            animatorSet2.playTogether(ValueAnimator.ofInt(-i3), ValueAnimator.ofInt(-(this.s4 - i)));
                        } else {
                            animatorSet2.playTogether(ObjectAnimator.ofInt(this, qy1Var, -i3), ObjectAnimator.ofInt(this.V0, qy1Var, -(this.s4 - i)));
                            ((ObjectAnimator) animatorSet2.getChildAnimations().get(0)).addUpdateListener(new tw1(this, (byte) 3));
                        }
                        animatorSet2.setDuration(300L);
                        animatorSet2.setInterpolator(r53.f);
                        animatorSet2.addListener(new v5(this, ow1Var, (byte) 9));
                        this.q4 = animatorSet2;
                        animatorSet2.start();
                    }
                } else {
                    if (this.Q7 == null) {
                        this.V0.getLayoutParams().height = this.s4;
                    }
                    this.b2.requestLayout();
                    ty1 ty1Var = this.F0;
                    if (ty1Var != null) {
                        int selectionStart = ty1Var.getSelectionStart();
                        int selectionEnd = this.F0.getSelectionEnd();
                        ty1 ty1Var2 = this.F0;
                        ty1Var2.setText(ty1Var2.getText());
                        this.F0.setSelection(selectionStart, selectionEnd);
                    }
                    AnimatorSet animatorSet3 = new AnimatorSet();
                    z5d z5dVar2 = this.Q7;
                    int i4 = this.s4 - i;
                    if (z5dVar2 != null) {
                        animatorSet3.playTogether(ValueAnimator.ofInt(-i4), ValueAnimator.ofInt(-(this.s4 - i)));
                    } else {
                        animatorSet3.playTogether(ObjectAnimator.ofInt(this, qy1Var, -i4), ObjectAnimator.ofInt(this.V0, qy1Var, -(this.s4 - i)));
                        ((ObjectAnimator) animatorSet3.getChildAnimations().get(0)).addUpdateListener(new tw1(this, (byte) 4));
                    }
                    animatorSet3.setDuration(300L);
                    animatorSet3.setInterpolator(r53.f);
                    animatorSet3.addListener(new qx1(this, b));
                    this.q4 = animatorSet3;
                    this.V0.setLayerType(2, null);
                    animatorSet3.start();
                }
                z5d z5dVar3 = this.Q7;
                if (z5dVar3 != null) {
                    ((d6d) z5dVar3).h(L);
                }
            }
        }
    }

    public final void Q0() {
        C1();
        this.R3 = null;
        this.Q3 = null;
        this.S3 = null;
        this.T3 = null;
        sjc sjcVar = this.g1;
        if (sjcVar != null) {
            sjcVar.a(true);
        }
        m89 m89Var = this.i1;
        if (m89Var != null) {
            m89Var.setAlpha(1.0f);
            this.i1.setTranslationX(0.0f);
        }
        sjc sjcVar2 = this.g1;
        if (sjcVar2 != null) {
            sjcVar2.setAlpha(1.0f);
            this.g1.setTranslationX(0.0f);
        }
        ty1 ty1Var = this.F0;
        if (ty1Var != null) {
            ty1Var.setAlpha(1.0f);
            this.H = 0.0f;
            F2();
            this.F0.requestFocus();
        }
        sx1 sx1Var = this.f1;
        if (sx1Var != null) {
            sx1Var.setVisibility(8);
        }
        Z0();
    }

    public final void Q1(boolean z, boolean z2) {
        f02 f02Var;
        ty1 ty1Var;
        sx1 sx1Var;
        ux1 ux1Var = this.R0;
        if (ux1Var != null) {
            if (this.l3 || ((sx1Var = this.f1) != null && sx1Var.getVisibility() == 0)) {
                this.h = 0.0f;
                this.n = 0.0f;
                B2();
                z2 = false;
            }
            f02 f02Var2 = f02.f;
            f02 f02Var3 = f02.e;
            if (!z || this.U2 != 0) {
                mz1 mz1Var = this.V0;
                int i = mz1Var == null ? ye7.e1().getInt("selected_page", 0) : mz1Var.getCurrentPage();
                f02Var = (i == 0 || !((this.y3 || this.z3) && ((ty1Var = this.F0) == null || TextUtils.isEmpty(ty1Var.getText())))) ? f02Var3 : i == 1 ? f02.c : f02Var2;
            } else if (!this.A0) {
                return;
            } else {
                f02Var = f02.d;
            }
            if (!this.A0 && f02Var == f02Var3) {
                f02Var3 = f02Var2;
            } else if (this.b || f02Var == f02Var3) {
                f02Var3 = f02Var;
            }
            ux1Var.j(f02Var3, z2);
            if (f02Var3 == f02Var2 && this.V0 == null) {
                iu6.d0(this.R).Y0(true, true, false, 0);
                ArrayList arrayList = ye7.t1(this.R).y3;
                int min = Math.min(10, arrayList.size());
                for (int i2 = 0; i2 < min; i2++) {
                    uw3.k((CharSequence) arrayList.get(i2));
                }
            }
        }
    }

    public final void Q2() {
        cy1 cy1Var = this.K0;
        if (cy1Var == null) {
            return;
        }
        boolean z = this.J1 && this.T1 && !this.u3 && !x1();
        ow1 ow1Var = this.a6;
        hm.r(ow1Var);
        if (z) {
            hm.d3(ow1Var, 250L);
        } else {
            cy1Var.setIconDimmed(false);
        }
    }

    public final void R() {
        this.X7 = D(true);
        t0();
        float D = D(false);
        if (this.W7 != D) {
            this.W7 = D;
            h1(D);
        }
    }

    public void R0(boolean z) {
        if (this.v2 == null || !this.U3) {
            return;
        }
        ix1 ix1Var = this.W;
        if (ix1Var != null) {
            hm.r(ix1Var);
        }
        this.U3 = false;
        this.V3 = false;
        if (this.W3) {
            this.T7.a(false, z);
        }
    }

    public final void R1() {
        AccessibilityManager accessibilityManager = (AccessibilityManager) this.D3.getSystemService("accessibility");
        if (this.F0 == null || accessibilityManager.isTouchExplorationEnabled()) {
            return;
        }
        try {
            this.F0.requestFocus();
        } catch (Exception e) {
            fd4.g(e, true);
        }
    }

    public final long R2(String str, Runnable runnable) {
        long j;
        RecordCircle recordCircle;
        if (!TextUtils.isEmpty(str)) {
            this.S6 = true;
        }
        if (this.u3 || this.Q3 == null) {
            j = 0;
        } else {
            D1();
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
        hm.d3(new oo1(this, str, runnable, (byte) 9), j);
        return j;
    }

    public final void S() {
        float f = this.T7.e;
        if (this.v2 != null) {
            float measuredHeight = getMeasuredHeight() - this.S7.f;
            this.v2.setTranslationY(measuredHeight - (r4.getMeasuredHeight() * f));
            this.v2.setVisibility(f > 0.0f ? 0 : 8);
        }
        boolean z = f > 0.0f;
        if (this.h7 != z) {
            sx1 sx1Var = this.o2;
            FrameLayout.LayoutParams layoutParams = (FrameLayout.LayoutParams) sx1Var.getLayoutParams();
            int i = z ? this.v2.getLayoutParams().height : 0;
            layoutParams.topMargin = i;
            layoutParams.topMargin = hm.L(9.0f) + i;
            sx1Var.setLayoutParams(layoutParams);
            this.h7 = z;
            setMinimumHeight(hm.L(44.0f) + (z ? this.v2.getLayoutParams().height : 0));
            if (this.o4) {
                if (this.G2 == 0) {
                    c2(false, true, false, true);
                } else {
                    Q();
                }
            }
        }
    }

    public final boolean S0() {
        uc ucVar = this.j7;
        return ucVar != null && ucVar.getVisibility() == 0;
    }

    public final void S1(CharSequence charSequence, boolean z) {
        ty1 ty1Var = this.F0;
        if (ty1Var != null) {
            this.G3 = true;
            ty1Var.setText(charSequence);
            this.F0.g(true);
            ty1 ty1Var2 = this.F0;
            ty1Var2.setSelection(ty1Var2.getText().length());
            this.G3 = false;
            xz1 xz1Var = this.O3;
            if (xz1Var != null) {
                xz1Var.L0(this.F0.getText(), true, z);
            }
        }
    }

    public final boolean S2() {
        ty1 ty1Var;
        if (this.S6) {
            return true;
        }
        if (this.s1 && ((ty1Var = this.F0) == null || ty1Var.length() == 0)) {
            this.s1 = false;
        }
        return this.s1;
    }

    public final void T() {
        zv1 zv1Var = this.E3;
        if (zv1Var != null) {
            iu6.d0(this.R).U1(zv1Var.a(), zv1Var.N5(zv1Var.F5), "", null, null, null, null, 0L, false, true, null);
        }
        setRichDraftPreview(null);
    }

    /* JADX WARN: Code restructure failed: missing block: B:14:0x0047, code lost:
    
        if ((r3.getLineRight(0) + r0) >= ((r5.getWidth() - r5.getPaddingLeft()) - r5.getPaddingRight())) goto L18;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final boolean T0() {
        if (!S0()) {
            ty1 ty1Var = this.F0;
            if (ty1Var != null) {
                if (TextUtils.isEmpty(ty1Var.getCaption())) {
                    ty1 ty1Var2 = this.F0;
                    int L = hm.L(44.0f);
                    Layout layout = ty1Var2.getLayout();
                    if (layout != null) {
                        if (layout.getLineCount() > 0) {
                            if (layout.getLineCount() <= 1) {
                            }
                        }
                    }
                }
                return true;
            }
            if (nd6.a0) {
                return true;
            }
        }
        return false;
    }

    public final void T1(boolean z, boolean z2) {
        this.w3 = z;
        P(z2);
    }

    public final void T2(int i) {
        byte b;
        if (this.l1) {
            return;
        }
        if (this.r1 != null || ye7.f1().getBoolean("asr_live_text", true)) {
            wqc wqcVar = this.r1;
            byte b2 = 7;
            if (wqcVar != null && wqcVar.K && ((b = wqcVar.c) == 2 || b == 4)) {
                if (i != 1 && i != 2 && i != 4 && i != 5) {
                    hm.c3(new ow1(this, b2));
                    return;
                }
                wqcVar.k("field: record state " + i, true);
                return;
            }
            if (wqcVar == null || wqcVar.c != 3) {
                if (i == 0) {
                    hm.c3(new ow1(this, b2));
                    return;
                } else {
                    if (wqcVar != null) {
                        wqcVar.k("record state " + i, true);
                        return;
                    }
                    return;
                }
            }
            if (i == 1 || i == 2 || i == 4 || i == 5 || i == 0) {
                wqcVar.k("review: record state " + i, true);
            }
        }
    }

    public final void U() {
        hm.t1(this.F0);
    }

    public final boolean U0() {
        return this.O2 != null;
    }

    public void U1(float f, float f2, float f3, boolean z) {
        int L;
        float f4 = 1.0f - f3;
        float f5 = f * f4;
        float f6 = f2 * f4;
        this.r = (f3 * 0.5f) + 0.5f;
        this.s = f3;
        B2();
        float f7 = -f5;
        this.R0.setTranslationX(f7);
        if (this.F0 == null) {
            L = 0;
        } else {
            int L2 = hm.L(40.0f);
            vaa vaaVar = this.q0;
            L = L2 + ((vaaVar == null || vaaVar.getVisibility() != 0) ? 0 : hm.L(18.0f));
        }
        this.I = f7 - (L * f4);
        t49 t49Var = this.h1;
        if (t49Var != null) {
            t49Var.setTranslationX(f7);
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
        sx1 sx1Var = this.p2;
        sx1Var.setTranslationX(f6);
        this.z1 = f3;
        sx1Var.setAlpha((1.0f - this.y1) * f3);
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
        w2();
        F2();
        float f9 = f5 * f4;
        if (this.J != f9) {
            this.J = f9;
            m89 m89Var = this.i1;
            if (m89Var != null) {
                m89Var.setTranslationX(f9);
                this.i1.invalidate();
            }
        }
        if (this.F0 != null) {
            float R1 = hm.R1(0.88f, 1.0f, f3);
            this.F0.setPivotX(0.0f);
            this.F0.setPivotY(r9.getMeasuredHeight() / 2.0f);
            this.F0.setScaleX(R1);
            this.F0.setScaleY(R1);
            this.F0.setHintRightOffset(hm.U1(f3, hm.L(60.0f), 0));
        }
    }

    public final void U2() {
        if ((this.r1 == null && !a6f.a()) || this.N2 || this.l1) {
            return;
        }
        E0().u();
    }

    public final void V() {
        if (this.m2 != null) {
            return;
        }
        wx1 wx1Var = new wx1(this, getContext(), (byte) 2);
        this.m2 = wx1Var;
        qd9 qd9Var = new qd9(getContext());
        this.J2 = qd9Var;
        wx1Var.setImageDrawable(qd9Var);
        qd9 qd9Var2 = this.J2;
        int i = brb.Nl;
        PorterDuff.Mode mode = PorterDuff.Mode.MULTIPLY;
        wqb wqbVar = this.K4;
        asb.x(this, qd9Var2, i, wqbVar, mode);
        this.J2.a(R.drawable.input_bot2, false);
        this.m2.setScaleType(ImageView.ScaleType.CENTER);
        wx1 wx1Var2 = this.m2;
        int i2 = brb.i6;
        asb.R(wx1Var2, brb.f0(J0(i2), 1, -1), null, asb.M(i2), wqbVar);
        this.m2.setVisibility(8);
        hm.T3(this.m2, false, 0.1f, true, false);
        this.e2.addView(this.m2, 0, dve.o(44, 44));
        this.m2.setOnClickListener(new sw1(this, (byte) 18));
    }

    public final boolean V0() {
        return this.X0 || this.Y0;
    }

    public final void W() {
        if (this.m0 == null) {
            eq0 eq0Var = new eq0(getContext());
            this.m0 = eq0Var;
            eq0Var.setOnClickListener(new sw1(this, (byte) 9));
            this.n2.addView(this.m0, dve.d(-2, 32.0f, 83, 8.0f, 6.0f, 8.0f, 6.0f));
            hm.T3(this.m0, false, 1.0f, true, false);
            eq0 eq0Var2 = this.m0;
            if (!eq0Var2.f) {
                eq0Var2.f = true;
                eq0Var2.h = 1.0f;
                eq0Var2.requestLayout();
                eq0Var2.invalidate();
            }
        }
    }

    public final boolean W0(View view) {
        return view == this.w2 || view == this.V0;
    }

    public final void W1(boolean z) {
        int i;
        if (this.b8 == z) {
            return;
        }
        this.b8 = z;
        this.g2.setVisibility(z ? 8 : 0);
        if (z) {
            hm.B2(this.x2);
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
            B1();
            this.d0 = -1;
            NumberTextView numberTextView = this.c0;
            if (numberTextView != null) {
                numberTextView.setVisibility(8);
            }
        }
        D2(this.t7);
        P(false);
    }

    public final boolean X0() {
        return this.u3 && ChatActivityEnterView.this.j5;
    }

    public final void X1(boolean z) {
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
                ofFloat.addUpdateListener(new tw1(this, (byte) 1));
                this.P1.setDuration(200L);
                this.P1.setInterpolator(r53.g);
                this.P1.start();
                return;
            }
        }
        this.O1 = 0.0f;
        db2 G0 = G0();
        if (G0 != null) {
            G0.setInputBubbleExtraAlpha(1.0f);
        }
        sx1 sx1Var = this.f1;
        if (sx1Var != null) {
            sx1Var.invalidate();
        }
    }

    public final void Y() {
        if (this.c0 != null) {
            return;
        }
        NumberTextView numberTextView = new NumberTextView(getContext());
        this.c0 = numberTextView;
        numberTextView.setVisibility(8);
        this.c0.setTextSize(15);
        this.c0.setTextColor(J0(brb.y6));
        this.c0.setTypeface(hm.o());
        this.c0.setCenterAlign(true);
        addView(this.c0, Math.min(2, getChildCount()), dve.d(44, 20.0f, 85, 3.0f, 0.0f, 0.0f, 44.0f));
    }

    public final boolean Y0() {
        if (this.u3) {
            return true;
        }
        AnimatorSet animatorSet = this.i3;
        return (animatorSet == null || !animatorSet.isRunning() || this.Z2) ? false : true;
    }

    public final void Y1(CharSequence charSequence, boolean z) {
        this.e = charSequence;
        this.f = null;
        C2(z);
    }

    public final AnimatorSet Y2() {
        a aVar = this.a1;
        if (aVar == null) {
            return null;
        }
        AnimatorSet animatorSet = new AnimatorSet();
        animatorSet.playTogether(ObjectAnimator.ofFloat(aVar, (Property<a, Float>) View.ALPHA, 0.0f, 1.0f), ObjectAnimator.ofFloat(aVar, (Property<a, Float>) View.SCALE_X, 0.6f, 1.0f), ObjectAnimator.ofFloat(aVar, (Property<a, Float>) View.SCALE_Y, 0.6f, 1.0f));
        animatorSet.setStartDelay(60L);
        animatorSet.setDuration(200L);
        animatorSet.setInterpolator(r53.g);
        return animatorSet;
    }

    public final void Z(boolean z) {
        if (this.u2 != null) {
            return;
        }
        cy1 cy1Var = new cy1(this, getContext(), this.K4);
        this.u2 = cy1Var;
        cy1Var.setContentDescription(nd6.M0(2131751207, null));
        if (z) {
            s1f.a(this.u2);
        }
        this.o2.addView(this.u2, dve.e(44, 44, 85));
    }

    public final void Z1(boolean z, boolean z2) {
        String M0;
        ay1 ay1Var = this.c1;
        if (ay1Var == null) {
            return;
        }
        this.d1 = z;
        if (z2) {
            SharedPreferences f1 = ye7.f1();
            boolean z3 = false;
            if (fh3.y(this.F3)) {
                TLRPC.Chat N0 = ye7.t1(this.S.a).N0(Long.valueOf(-this.F3));
                if (de2.T(N0) && !N0.megagroup) {
                    z3 = true;
                }
            }
            f1.edit().putBoolean(z3 ? "currentModeVideoChannel" : "currentModeVideo", z).apply();
        }
        ay1Var.j(this.d1 ? f02.b : f02.a, z2);
        ay1Var.setContentDescription(nd6.M0(this.d1 ? 2131754731 : 2131754729, null));
        if (k0()) {
            M0 = nd6.M0(2131754870, null);
        } else {
            M0 = nd6.M0(this.d1 ? 2131754731 : 2131754729, null);
        }
        this.a1.setContentDescription(M0);
        m0();
        zz1 zz1Var = this.a2;
        if (zz1Var != null) {
            zz1Var.d(k0());
        }
        ay1Var.sendAccessibilityEvent(8);
    }

    @Override // yhb
    public final boolean a() {
        io3 io3Var = this.j1;
        return io3Var != null && io3Var.s();
    }

    public final void a0() {
        mz1 mz1Var = this.V0;
        if (mz1Var != null && mz1Var.d1 != aec.t0) {
            this.c2.removeView(mz1Var);
            mz1Var = null;
            this.V0 = null;
        }
        if (mz1Var != null) {
            return;
        }
        mz1 mz1Var2 = new mz1(this, this.E3, this.x3, getContext(), this.S2, this.b2, this.i6, this.K4, this.U0, this.Q7 != null);
        this.V0 = mz1Var2;
        mz1Var2.w0 = true;
        if (!this.i6) {
            mz1Var2.updateColors();
        }
        this.V0.H(true, this.y3, this.z3, true);
        this.V0.setVisibility(8);
        this.V0.setShowing(false);
        if (this.Q7 != null) {
            mz1 mz1Var3 = this.V0;
            mz1Var3.x0 = false;
            mz1Var3.setShouldDrawBackground(false);
            this.V0.W0 = true;
        }
        this.V0.setDelegate(new qz1(this));
        this.V0.setDragListener(new egc(this));
        mz1 mz1Var4 = this.V0;
        if (mz1Var4 != null) {
            mz1Var4.J(-this.F3, !this.A0, !this.b);
        }
        w();
        J();
    }

    public final boolean a1(View view) {
        if (view == null || view.getVisibility() != 0) {
            return false;
        }
        if (view != this.g2) {
            return view.getAlpha() > 0.01f && view.getScaleX() > 0.01f;
        }
        return true;
    }

    public final void a2(s67 s67Var, ov1 ov1Var, s67 s67Var2) {
        s67 s67Var3;
        zv1 zv1Var = this.E3;
        boolean z = (zv1Var == null || !zv1Var.V7() || this.J3 == s67Var2) ? false : true;
        if (s67Var != null) {
            if (this.L3 == null && (s67Var3 = this.b3) != this.I3) {
                this.L3 = s67Var3;
            }
            this.I3 = s67Var;
            this.K3 = ov1Var;
            this.J3 = s67Var2;
            if (zv1Var == null || !zv1Var.x4 || zv1Var.m4 != s67Var) {
                M1(s67Var, true, true);
            }
        } else if (this.I3 == this.b3) {
            this.I3 = null;
            this.J3 = null;
            this.K3 = null;
            M1(this.L3, true, false);
            this.L3 = null;
        } else {
            this.I3 = null;
            this.K3 = null;
            this.J3 = null;
        }
        M(true);
        xz1 xz1Var = this.O3;
        TL_stories.StoryItem E0 = xz1Var != null ? xz1Var.E0() : null;
        MediaController z2 = MediaController.z();
        s67 threadMessage = getThreadMessage();
        z2.r1 = s67Var;
        z2.s1 = threadMessage;
        z2.t1 = E0;
        C2(z);
    }

    @Override // tqb
    public final void addColorKeys(HashSet hashSet) {
        hashSet.add(Integer.valueOf(brb.Je));
        hashSet.add(Integer.valueOf(brb.Vf));
        hashSet.add(Integer.valueOf(brb.p7));
        hashSet.add(Integer.valueOf(brb.y6));
        hashSet.add(Integer.valueOf(brb.Tf));
        hashSet.add(Integer.valueOf(brb.Sf));
        hashSet.add(Integer.valueOf(brb.Pe));
    }

    @Override // m7b
    public final boolean b() {
        zv1 zv1Var = this.E3;
        return zv1Var != null && zv1Var.M4();
    }

    public final void b0() {
        if (this.T0 != null) {
            return;
        }
        wx1 wx1Var = new wx1(this, getContext(), (byte) 3);
        this.T0 = wx1Var;
        wx1Var.setScaleType(ImageView.ScaleType.CENTER);
        wx1 wx1Var2 = this.T0;
        AnimatedArrowDrawable animatedArrowDrawable = new AnimatedArrowDrawable(J0(brb.Nl), false);
        this.u4 = animatedArrowDrawable;
        wx1Var2.setImageDrawable(animatedArrowDrawable);
        this.T0.setVisibility(8);
        this.T0.setScaleX(0.1f);
        this.T0.setScaleY(0.1f);
        this.T0.setAlpha(0.0f);
        wx1 wx1Var3 = this.T0;
        int i = brb.i6;
        asb.R(wx1Var3, brb.f0(J0(i), 1, -1), null, asb.M(i), this.K4);
        this.p2.addView(this.T0, dve.e(44, 44, 85));
        this.T0.setOnClickListener(new sw1(this, (byte) 7));
        this.T0.setContentDescription(nd6.M0(2131754879, "AccDescrExpandPanel"));
    }

    public final boolean b1() {
        return c() || this.V7.f;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final void b2(int i, boolean z) {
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
                ofFloat.addUpdateListener(new tw1(this, (byte) 5));
                this.w0.addListener(new px1(this, z2, b));
                this.w0.setDuration(220L);
                this.w0.setInterpolator(r53.f);
                this.w0.start();
            } else {
                this.x0 = z2 ? 1.0f : 0.0f;
                mz1 mz1Var = this.V0;
                if (mz1Var != null) {
                    mz1Var.Z();
                }
            }
        }
        this.G2 = i;
    }

    @Override // m7b
    public final boolean c() {
        zv1 zv1Var = this.E3;
        return zv1Var != null && zv1Var.X7();
    }

    public final void c0() {
        if (this.F0 != null) {
            return;
        }
        Context context = getContext();
        wqb wqbVar = this.K4;
        ty1 ty1Var = new ty1(this, context, wqbVar);
        this.F0 = ty1Var;
        int i = Build.VERSION.SDK_INT;
        byte b = 0;
        if (i >= 28) {
            ty1Var.setFallbackLineSpacing(false);
        }
        if (i >= 35) {
            this.F0.setLocalePreferredLineHeightForMinimumUsed(false);
        }
        this.F0.setDelegate(new hx1(this));
        zv1 zv1Var = this.E3;
        if (zv1Var == null || zv1Var.getParentLayout() == null || !((ActionBarLayout) zv1Var.getParentLayout()).b) {
            this.F0.setWindowView(this.D3.getWindow().getDecorView());
        } else {
            this.F0.setWindowView(zv1Var.getParentLayout().getWindow().getDecorView());
        }
        TLRPC.EncryptedChat encryptedChat = zv1Var != null ? zv1Var.h : null;
        this.F0.setAllowTextEntitiesIntersection(r2());
        String string = Settings.Secure.getString(getContext().getContentResolver(), "default_input_method");
        int i2 = ((string == null || !string.startsWith("com.samsung")) && encryptedChat != null) ? 285212672 : TLObject.FLAG_28;
        this.F0.setIncludeFontPadding(false);
        this.F0.setImeOptions(i2);
        ty1 ty1Var2 = this.F0;
        int inputType = ty1Var2.getInputType() | 147456;
        this.a = inputType;
        ty1Var2.setInputType(inputType);
        C2(false);
        this.F0.setSingleLine(false);
        this.F0.setMaxLines(6);
        this.F0.setTextSize(1, 18.0f);
        this.F0.setGravity(80);
        this.F0.setPadding(0, hm.L(9.0f), 0, hm.L(10.0f));
        this.F0.setBackgroundDrawable(null);
        asb.X(this.F0, brb.Le, wqbVar);
        asb.G(this.F0, brb.Yc, wqbVar);
        asb.C(this.F0, brb.lg, wqbVar);
        ty1 ty1Var3 = this.F0;
        int i3 = brb.Me;
        asb.A(ty1Var3, i3, wqbVar);
        asb.D(this.F0, i3, wqbVar);
        asb.v(this.F0, brb.Ne, wqbVar);
        asb.y(this.F0, brb.mg, wqbVar);
        ty1 ty1Var4 = this.F0;
        boolean z = this.L4;
        FrameLayout.LayoutParams d = dve.d(-1, -2.0f, 80, 52.0f, 0.0f, z ? 50.0f : 2.0f, 1.5f);
        sx1 sx1Var = this.n2;
        sx1Var.addView(ty1Var4, 1, d);
        rm9 rm9Var = new rm9(this.R, wqbVar, getContext());
        this.r2 = rm9Var;
        rm9Var.setAllowActions(false);
        this.r2.setMaxHeight(hm.L(150.0f));
        this.r2.setMinHeight(hm.L(88.0f));
        this.r2.setVisibility(8);
        this.r2.setPadding(hm.L(8.0f), hm.L(9.0f), hm.L(8.0f), hm.L(10.0f));
        this.r2.setOnClickListener(new sw1(this, (byte) 11));
        sx1Var.addView(this.r2, 2, dve.d(-1, -2.0f, 80, 44.0f, 0.0f, (z ? 50 : 2) - 8, 1.5f));
        t2();
        this.F0.setOnKeyListener(new uy1(this));
        this.F0.setOnEditorActionListener(new vy1(this, b));
        this.F0.addTextChangedListener(new wy1(this));
        this.F0.addTextChangedListener(new xy1(this));
        this.F0.addTextChangedListener(new gj());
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
        C2(false);
        M2(zv1Var != null && zv1Var.getFragmentBeginToShow());
        if (zv1Var != null) {
            zv1Var.H4(false, false);
        }
        D2(this.t7);
    }

    public final boolean c1() {
        View view = this.v2;
        return view != null && view.getVisibility() == 0;
    }

    public final void c2(boolean z, boolean z2, boolean z3, boolean z4) {
        final byte b = 1;
        hb hbVar = this.V;
        if ((hbVar != null && hbVar.f) || this.a4 || this.V0 == null) {
            return;
        }
        if (z3 || this.o4 != z) {
            this.o4 = z;
            xz1 xz1Var = this.O3;
            if (xz1Var != null) {
                xz1Var.Y0();
            }
            Point point = hm.q;
            final int i = point.x > point.y ? this.n3 : this.m3;
            AnimatorSet animatorSet = this.q4;
            if (animatorSet != null) {
                animatorSet.cancel();
                this.q4 = null;
            }
            boolean z5 = this.o4;
            byte b2 = 3;
            qo qoVar = this.z4;
            byte b3 = 2;
            qy1 qy1Var = this.i4;
            final byte b4 = 0;
            rpa rpaVar = this.b2;
            if (z5) {
                if (z4) {
                    op7.e().k(op7.j1, 1);
                }
                int height = rpaVar.getHeight();
                this.d2 = height;
                int L = ((((height - hm.m) - hm.n) - hm.L(6.0f)) - org.telegram.ui.ActionBar.a.getCurrentActionBarHeight()) - getHeight();
                this.s4 = L;
                if (this.G2 == 2) {
                    this.s4 = Math.min(L, hm.L(175.0f) + i);
                }
                if (this.Q7 == null) {
                    this.V0.getLayoutParams().height = this.s4;
                }
                rpaVar.requestLayout();
                if (this.i6) {
                    rpaVar.setForeground(new ac1(this));
                }
                ty1 ty1Var = this.F0;
                if (ty1Var != null) {
                    int selectionStart = ty1Var.getSelectionStart();
                    int selectionEnd = this.F0.getSelectionEnd();
                    ty1 ty1Var2 = this.F0;
                    ty1Var2.setText(ty1Var2.getText());
                    this.F0.setSelection(selectionStart, selectionEnd);
                }
                if (z2) {
                    AnimatorSet animatorSet2 = new AnimatorSet();
                    z5d z5dVar = this.Q7;
                    int i2 = this.s4 - i;
                    if (z5dVar != null) {
                        animatorSet2.playTogether(ValueAnimator.ofInt(-i2), ValueAnimator.ofInt(-(this.s4 - i)), ObjectAnimator.ofFloat(this.u4, "animationProgress", 1.0f));
                    } else {
                        animatorSet2.playTogether(ObjectAnimator.ofInt(this, qy1Var, -i2), ObjectAnimator.ofInt(this.V0, qy1Var, -(this.s4 - i)), ObjectAnimator.ofFloat(this.u4, "animationProgress", 1.0f));
                    }
                    animatorSet2.setDuration(300L);
                    animatorSet2.setInterpolator(r53.f);
                    if (this.Q7 == null) {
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
                                        int i4 = ChatActivityEnterView.f8;
                                        chatActivityEnterView.r4 = Math.abs(chatActivityEnterView.getTranslationY() / (-(chatActivityEnterView.s4 - i3)));
                                        chatActivityEnterView.b2.invalidate();
                                        break;
                                    default:
                                        int i5 = ChatActivityEnterView.f8;
                                        chatActivityEnterView.r4 = chatActivityEnterView.getTranslationY() / (-(chatActivityEnterView.s4 - i3));
                                        chatActivityEnterView.b2.invalidate();
                                        break;
                                }
                            }
                        });
                    }
                    animatorSet2.addListener(new qx1(this, b3));
                    this.q4 = animatorSet2;
                    this.V0.setLayerType(2, null);
                    qoVar.d();
                    this.r4 = 0.0f;
                    rpaVar.invalidate();
                    animatorSet2.start();
                } else {
                    this.r4 = 1.0f;
                    if (this.Q7 == null) {
                        setTranslationY(-(this.s4 - i));
                        this.V0.setTranslationY(-(this.s4 - i));
                    }
                    AnimatedArrowDrawable animatedArrowDrawable = this.u4;
                    if (animatedArrowDrawable != null) {
                        animatedArrowDrawable.setAnimationProgress(1.0f);
                    }
                }
                z5d z5dVar2 = this.Q7;
                if (z5dVar2 != null) {
                    ((d6d) z5dVar2).h(this.s4);
                }
            } else {
                if (z4) {
                    op7.e().k(op7.k1, 1);
                }
                if (z2) {
                    this.p4 = true;
                    AnimatorSet animatorSet3 = new AnimatorSet();
                    if (this.Q7 != null) {
                        animatorSet3.playTogether(ValueAnimator.ofInt(0), ValueAnimator.ofInt(0), ObjectAnimator.ofFloat(this.u4, "animationProgress", 0.0f));
                    } else {
                        animatorSet3.playTogether(ObjectAnimator.ofInt(this, qy1Var, 0), ObjectAnimator.ofInt(this.V0, qy1Var, 0), ObjectAnimator.ofFloat(this.u4, "animationProgress", 0.0f));
                    }
                    animatorSet3.setDuration(300L);
                    animatorSet3.setInterpolator(r53.f);
                    if (this.Q7 == null) {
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
                                        int i4 = ChatActivityEnterView.f8;
                                        chatActivityEnterView.r4 = Math.abs(chatActivityEnterView.getTranslationY() / (-(chatActivityEnterView.s4 - i3)));
                                        chatActivityEnterView.b2.invalidate();
                                        break;
                                    default:
                                        int i5 = ChatActivityEnterView.f8;
                                        chatActivityEnterView.r4 = chatActivityEnterView.getTranslationY() / (-(chatActivityEnterView.s4 - i3));
                                        chatActivityEnterView.b2.invalidate();
                                        break;
                                }
                            }
                        });
                    }
                    animatorSet3.addListener(new eo(this, i, b2));
                    this.r4 = 1.0f;
                    rpaVar.invalidate();
                    this.q4 = animatorSet3;
                    this.V0.setLayerType(2, null);
                    qoVar.d();
                    animatorSet3.start();
                } else {
                    this.r4 = 0.0f;
                    if (this.Q7 == null) {
                        setTranslationY(0.0f);
                        this.V0.setTranslationY(0.0f);
                        this.V0.getLayoutParams().height = i;
                    }
                    rpaVar.requestLayout();
                    rpaVar.setForeground(null);
                    rpaVar.setWillNotDraw(false);
                    AnimatedArrowDrawable animatedArrowDrawable2 = this.u4;
                    if (animatedArrowDrawable2 != null) {
                        animatedArrowDrawable2.setAnimationProgress(0.0f);
                    }
                }
                z5d z5dVar3 = this.Q7;
                if (z5dVar3 != null) {
                    ((d6d) z5dVar3).h(i);
                }
            }
            wx1 wx1Var = this.T0;
            if (wx1Var != null) {
                if (this.o4) {
                    wx1Var.setContentDescription(nd6.M0(2131754889, "AccDescrCollapsePanel"));
                } else {
                    wx1Var.setContentDescription(nd6.M0(2131754879, "AccDescrExpandPanel"));
                }
            }
        }
    }

    @Override // yhb
    public final void d(TextWatcher textWatcher) {
        ty1 ty1Var = this.F0;
        if (ty1Var != null) {
            ty1Var.addTextChangedListener(textWatcher);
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
        sx1 sx1Var = new sx1(this, getContext(), (byte) 3);
        this.f1 = sx1Var;
        byte b = 0;
        sx1Var.setVisibility(this.Q3 == null ? 8 : 0);
        this.f1.setFocusable(true);
        this.f1.setFocusableInTouchMode(true);
        this.f1.setClickable(true);
        this.n2.addView(this.f1, dve.e(-1, 44, 80));
        t49 t49Var = new t49(getContext());
        this.h1 = t49Var;
        t49Var.setScaleType(ImageView.ScaleType.CENTER);
        this.h1.f(R.raw.chat_audio_record_delete_2, 28, 28, null);
        this.h1.getAnimatedDrawable().p0 = true;
        this.E5 = this.h1.getAnimatedDrawable();
        I2();
        this.h1.setContentDescription(nd6.M0(2131751531, "Delete"));
        t49 t49Var2 = this.h1;
        int i = brb.i6;
        hg0 f0 = brb.f0(J0(i), 1, -1);
        wrb M = asb.M(i);
        wqb wqbVar = this.K4;
        asb.R(t49Var2, f0, null, M, wqbVar);
        this.f1.addView(this.h1, dve.c(44.0f, 44));
        this.h1.setOnClickListener(new sw1(this, (byte) 17));
        sjc sjcVar = new sjc(getContext());
        this.g1 = sjcVar;
        sjcVar.setVisibility(4);
        sjc sjcVar2 = this.g1;
        sjcVar2.T = !this.i6;
        sjcVar2.setRoundFrames(true);
        this.g1.setDelegate(new fy1(this, b));
        this.f1.addView(this.g1, dve.d(-1, -1.0f, 19, 56.0f, 0.0f, 8.0f, 0.0f));
        Context context = getContext();
        qjc qjcVar = new qjc(context);
        TextPaint textPaint = new TextPaint(1);
        qjcVar.d = textPaint;
        qjcVar.e = -1L;
        textPaint.setTextSize(hm.L(14.0f));
        qjcVar.b = context.getDrawable(R.drawable.tooltip_arrow);
        qjcVar.a = brb.b0(hm.L(5.0f), brb.w0(null, brb.hg, false));
        qjcVar.b();
        qjcVar.setTime(0);
        this.g1.setTimeHintView(qjcVar);
        this.b2.addView(qjcVar, dve.d(-1, -2.0f, 80, 0.0f, 0.0f, 0.0f, 52.0f));
        m89 m89Var = new m89(getContext(), wqbVar);
        this.i1 = m89Var;
        this.f1.addView(m89Var, dve.d(-1, 32.0f, 19, 44.0f, 0.0f, 4.0f, 0.0f));
        D2(this.t7);
    }

    public final void d1(TLRPC.Document document, String str, o67 o67Var, boolean z, int i, int i2, Object obj, Long l, boolean z2) {
        if (this.H0 > 0 && !c()) {
            xz1 xz1Var = this.O3;
            if (xz1Var != null) {
                b02 b02Var = this.G0;
                xz1Var.a1(b02Var, ((yoa) b02Var.c).getText(), true);
                return;
            }
            return;
        }
        if (this.G2 != 0) {
            b2(0, true);
            this.V0.r(true);
            this.V0.y();
        }
        c2(false, true, false, true);
        xz1 xz1Var2 = this.O3;
        TL_stories.StoryItem E0 = xz1Var2 != null ? xz1Var2.E0() : null;
        jaa B = jaa.B(this.R);
        long j = this.F3;
        s67 s67Var = this.I3;
        s67 threadMessage = getThreadMessage();
        ov1 ov1Var = this.K3;
        boolean z3 = obj instanceof TLRPC.TL_messages_stickerSet;
        zv1 zv1Var = this.E3;
        B.t0(document, str, j, s67Var, threadMessage, E0, ov1Var, o67Var, z, i, i2, z3, obj, zv1Var != null ? zv1Var.X6() : null, l.longValue(), getSendMonoForumPeerId(), getSendMessageSuggestionParams());
        xz1 xz1Var3 = this.O3;
        if (xz1Var3 != null) {
            xz1Var3.w(null, true, i, 0, 0L);
        }
        if (z2) {
            setFieldText("");
        }
        iu6.d0(this.R).d(0, obj, document, (int) (System.currentTimeMillis() / 1000), false);
    }

    public final void d2(boolean z, boolean z2) {
        float f;
        float f2;
        if (this.m5 == z && z2) {
            return;
        }
        ImageView imageView = this.l2;
        byte b = 1;
        if (imageView == null) {
            if (!z && !this.b8) {
                return;
            }
            if (imageView == null) {
                ImageView imageView2 = new ImageView(getContext());
                this.l2 = imageView2;
                imageView2.setScaleType(ImageView.ScaleType.CENTER);
                ImageView imageView3 = this.l2;
                int i = brb.Nl;
                PorterDuff.Mode mode = PorterDuff.Mode.MULTIPLY;
                wqb wqbVar = this.K4;
                asb.s(imageView3, i, wqbVar, mode);
                this.l2.setImageResource(R.drawable.input_suggest_paid_24);
                ImageView imageView4 = this.l2;
                int i2 = brb.i6;
                asb.R(imageView4, brb.f0(J0(i2), 1, -1), null, asb.M(i2), wqbVar);
                if (this.b8) {
                    this.l2.setTranslationX(hm.L(42.0f));
                    this.o2.addView(this.l2, dve.d(44, 44.0f, 85, 0.0f, 0.0f, 50.0f, 0.0f));
                } else {
                    this.e2.addView(this.l2, 0, dve.o(44, 44));
                }
                this.l2.setOnClickListener(new sw1(this, b));
                this.l2.setContentDescription(nd6.M0(2131754917, null));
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
            if (this.b8) {
                this.l2.setVisibility(0);
            }
            ValueAnimator ofFloat = ValueAnimator.ofFloat(this.l2.getAlpha(), f2);
            this.n5 = ofFloat;
            ofFloat.addUpdateListener(new tw1(this, (byte) 10));
            this.n5.addListener(new px1(this, z, b));
            this.n5.setDuration(220L);
            this.n5.setInterpolator(r53.h);
            this.n5.start();
        } else {
            this.l2.setScaleX(f);
            this.l2.setScaleY(f);
            this.l2.setAlpha(f2);
            if (this.b8) {
                this.l2.setVisibility(z ? 0 : 8);
            }
        }
        D2(this.t7);
        if (z3) {
            P(true);
        }
    }

    @Override // kp7
    public final void didReceivedNotification(int i, int i2, Object... objArr) {
        cy1 cy1Var;
        TLRPC.ChatFull chatFull;
        TLRPC.Chat N0;
        double d;
        byte[] bArr;
        wx1 wx1Var;
        if (i == op7.b4) {
            if (i2 == this.R) {
                t2();
                return;
            }
            return;
        }
        if (i == op7.X5) {
            if (i2 == this.R && objArr.length > 0 && ((Long) objArr[0]).longValue() == l()) {
                u2();
                return;
            }
            return;
        }
        if (i == op7.l4) {
            mz1 mz1Var = this.V0;
            if (mz1Var != null) {
                mz1Var.Q.j1();
            }
            jz1 jz1Var = this.w2;
            if (jz1Var != null) {
                ArrayList arrayList = jz1Var.n;
                while (r5 < arrayList.size()) {
                    ((mr0) arrayList.get(r5)).invalidate();
                    r5++;
                }
            }
            ty1 ty1Var = this.F0;
            if (ty1Var != null) {
                ty1Var.postInvalidate();
                this.F0.q();
                return;
            }
            return;
        }
        byte b = 7;
        if (i == op7.k2) {
            if (((Integer) objArr[0]).intValue() == this.v3) {
                if (this.l3 && !this.b4 && !c()) {
                    this.b4 = true;
                    ye7.t1(this.S.a).Q4(this.d1 ? 7 : 1, 0, this.F3, getThreadMessageId(), null);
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
        if (i == op7.s) {
            ty1 ty1Var2 = this.F0;
            if (ty1Var2 == null || !ty1Var2.isFocused()) {
                return;
            }
            hm.t1(this.F0);
            return;
        }
        int i3 = op7.m2;
        int i4 = op7.n2;
        int i5 = 5;
        byte b2 = 3;
        if (i == i3 || i == i4) {
            if (((Integer) objArr[0]).intValue() == this.v3) {
                this.s7 = 0L;
                if (this.u3) {
                    this.u3 = false;
                    if (i != i4) {
                        H2(2, true);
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
                        H2(i5, true);
                        return;
                    }
                    return;
                }
                return;
            }
            return;
        }
        if (i == op7.l2) {
            if (((Integer) objArr[0]).intValue() == this.v3) {
                boolean booleanValue = ((Boolean) objArr[1]).booleanValue();
                this.d1 = !booleanValue;
                ay1 ay1Var = this.c1;
                if (ay1Var != null) {
                    ay1Var.j(booleanValue ? f02.a : f02.b, true);
                }
                if (this.u3) {
                    RecordCircle recordCircle2 = this.C2;
                    if (recordCircle2 != null) {
                        recordCircle2.J = true;
                    }
                } else {
                    this.u3 = true;
                    H2(0, true);
                }
                d02 d02Var = this.Z0;
                if (d02Var != null) {
                    d02Var.a(this.X1);
                }
                zz1 zz1Var = this.a2;
                if (zz1Var != null) {
                    zz1Var.e = false;
                    return;
                }
                return;
            }
            return;
        }
        if (i == op7.o2) {
            this.u3 = false;
            this.Q3 = null;
            this.T3 = null;
            long j = this.d1 ? 1500L : 800L;
            this.s7 = SystemClock.uptimeMillis() + j;
            hm.d3(new ix1(this, b), j + 16);
            return;
        }
        if (i == op7.p2) {
            this.s7 = 0L;
            this.Q3 = null;
            this.T3 = null;
            d02 d02Var2 = this.Z0;
            if (d02Var2 != null) {
                d02Var2.a(this.X1);
            }
            P(true);
            this.u3 = true;
            H2(0, true);
            return;
        }
        if (i != op7.r2) {
            if (i == op7.t2) {
                Activity activity = this.D3;
                if (activity != null) {
                    activity.setVolumeControlStream(((Boolean) objArr[0]).booleanValue() ? 0 : TLObject.FLAG_31);
                    return;
                }
                return;
            }
            if (i == op7.e2) {
                if (this.S3 == null || !MediaController.z().H(this.S3)) {
                    return;
                }
                s67 s67Var = MediaController.z().v0;
                s67 s67Var2 = this.S3;
                s67Var2.b0 = s67Var.b0;
                s67Var2.i0 = s67Var.i0;
                return;
            }
            if (i == op7.z0) {
                ux1 ux1Var = this.R0;
                if (ux1Var != null) {
                    ux1Var.invalidate();
                    return;
                }
                return;
            }
            if (i == op7.K) {
                if (((Boolean) objArr[6]).booleanValue()) {
                    return;
                }
                long longValue = ((Long) objArr[3]).longValue();
                Integer num2 = (Integer) objArr[1];
                if (longValue != this.F3 || (chatFull = this.S2) == null || chatFull.slowmode_seconds == 0 || s67.f3(num2.intValue()) || (N0 = ye7.t1(this.S.a).N0(Long.valueOf(this.S2.id))) == null || de2.N(N0) || de2.h0(N0)) {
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
            if (i == op7.n1) {
                if (this.S2 != null) {
                    P2();
                    return;
                }
                return;
            }
            if (i == op7.s2) {
                this.Q3 = null;
                this.T3 = null;
                H2(4, true);
                return;
            }
            if (i != op7.S2) {
                if (i == op7.Z2) {
                    E2(true);
                    return;
                }
                if (i != op7.i5) {
                    if (i == op7.R3) {
                        p0();
                        return;
                    }
                    return;
                } else {
                    if (this.s2 && (cy1Var = this.K0) != null) {
                        cy1Var.setLocked(!aec.h(this.R).p());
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
                    this.c8 = 3;
                } else if (this.e3) {
                    this.c8 = 2;
                } else {
                    this.c8 = 1;
                }
                x2(false);
                return;
            }
            return;
        }
        if (((Integer) objArr[0]).intValue() == this.v3) {
            this.s7 = 0L;
            this.X1 = 0L;
            Object obj = objArr[1];
            if (obj instanceof qhc) {
                qhc qhcVar = (qhc) obj;
                this.T3 = qhcVar;
                String str = (String) objArr[2];
                this.R3 = str;
                ArrayList<Bitmap> arrayList2 = (ArrayList) objArr[3];
                this.X1 = qhcVar.r;
                sjc sjcVar = this.g1;
                if (sjcVar != null) {
                    sjcVar.setVideoPath(str);
                    this.g1.setKeyframes(arrayList2);
                    this.g1.setVisibility(0);
                    this.g1.setMinProgressDiff(1000.0f / this.T3.r);
                    Z0();
                }
                H2(3, true);
                P(false);
                return;
            }
            this.Q3 = (TLRPC.TL_document) obj;
            this.R3 = (String) objArr[2];
            boolean z = objArr.length >= 4 && ((Boolean) objArr[3]).booleanValue();
            float floatValue = objArr.length >= 5 ? ((Float) objArr[4]).floatValue() : 0.0f;
            float floatValue2 = objArr.length >= 6 ? ((Float) objArr[5]).floatValue() : 1.0f;
            if (this.Q3 == null) {
                xz1 xz1Var = this.O3;
                if (xz1Var != null) {
                    xz1Var.w(null, true, 0, 0, 0L);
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
                long e = aec.h(this.R).e();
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
                this.S3 = new s67(aec.t0, tL_message, false, true);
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
                if (z && (wx1Var = this.g2) != null) {
                    this.k2 = 0.0f;
                    wx1Var.setAlpha(0.0f);
                    wx1Var.setScaleX(0.0f);
                    wx1Var.setScaleY(0.0f);
                }
                this.X1 = (long) (1000.0d * d);
                m89 m89Var = this.i1;
                String str2 = this.R3;
                if (!m89Var.T) {
                    m89Var.r = (float) d;
                    m89Var.s = floatValue;
                    m89Var.w = floatValue2;
                    m89Var.x = false;
                    m89Var.h.t(hm.g0((int) Math.round(Math.max(1.0d, d)), false, false), false, true);
                    m89Var.f.a(false, false);
                    mic micVar = m89Var.n;
                    if (micVar == null) {
                        micVar = new mic();
                        m89Var.n = micVar;
                        micVar.K = new et8(m89Var, b2);
                    }
                    micVar.i0(Uri.fromFile(new File(str2)), "other");
                    m89Var.i(false);
                    m89Var.L = 0;
                    m89Var.M = bArr;
                    Bitmap bitmap = m89Var.S0;
                    if (bitmap != null) {
                        bitmap.recycle();
                        m89Var.S0 = null;
                    }
                    m89Var.V0 = null;
                    m89Var.W0 = false;
                    m89Var.P0 = -1;
                    m89Var.I0.a();
                    m89Var.H0.a();
                    m89Var.invalidate();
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
                H2(3, !z);
                if (!z || !ye7.f1().getBoolean("design_voice_live_field", true) || this.N2 || this.Q3 == null) {
                    return;
                }
                E0().u();
            }
        }
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void dispatchDraw(Canvas canvas) {
        m89 m89Var;
        mz1 mz1Var = this.V0;
        if (mz1Var != null && mz1Var.getVisibility() == 0 && this.V0.getStickersExpandOffset() != 0.0f) {
            canvas.save();
            canvas.clipRect(0, hm.L(2.0f), getMeasuredWidth(), getMeasuredHeight());
            canvas.translate(0.0f, -this.V0.getStickersExpandOffset());
            super.dispatchDraw(canvas);
            canvas.restore();
            return;
        }
        super.dispatchDraw(canvas);
        if (!this.J1 || (m89Var = this.i1) == null || m89Var.getTrimProgress() <= 0.0f) {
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
        sx1 sx1Var = this.o2;
        boolean z = view == view2 || view == sx1Var;
        if (z) {
            float measuredHeight = getMeasuredHeight() - this.S7.f;
            canvas.save();
            if (view == sx1Var) {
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

    @Override // m7b
    public final void e(TLRPC.Document document, String str, Object obj, o67 o67Var, boolean z, boolean z2, int i, int i2) {
        if (this.b8) {
            return;
        }
        ov1 ov1Var = this.K3;
        zv1 zv1Var = this.E3;
        if (ov1Var != null && zv1Var != null && ov1Var.f) {
            zv1Var.vc();
            return;
        }
        if (!c() || i != 0) {
            jk.X(this.R, this.F3, 1, new nw1(this, document, str, o67Var, z2, i, i2, obj, z));
            return;
        }
        jk.J(this.D3, zv1Var.a(), new mw1(this, document, str, obj, o67Var, z), this.K4);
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
        float f9;
        float f10;
        float W2;
        int i5;
        int i6;
        float f11;
        float f12;
        float f13;
        float f14;
        float f15;
        float z;
        int i7;
        if (this.a2 == null || this.C2 == null || this.D1 || !ga6.e(360928) || !this.C2.isShown()) {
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
        float measuredHeight = ((this.a2.getMeasuredHeight() / 2.0f) - hm.L(3.0f)) + (r5[1] - r6[1]);
        RecordCircle recordCircle2 = this.C2;
        float f16 = recordCircle2.K;
        float f17 = recordCircle2.L;
        float max = (Math.max(recordCircle2.M, hm.L(10.0f)) * 1.5f) + hm.L(6.0f);
        int ceil = (int) Math.ceil(max * 2.0f);
        try {
            Bitmap createBitmap = Bitmap.createBitmap(ceil, ceil, Bitmap.Config.ARGB_8888);
            float f18 = f16 - max;
            float f19 = f17 - max;
            Canvas canvas = new Canvas(createBitmap);
            canvas.translate(-f18, -f19);
            this.C2.draw(canvas);
            int[] iArr = new int[ceil * ceil];
            createBitmap.getPixels(iArr, 0, ceil, 0, 0, ceil, ceil);
            int i8 = ceil;
            int max2 = Math.max(1, Math.round(hm.p * 0.75f));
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
            int J0 = J0(brb.Uf) | (-16777216);
            float[] fArr = {-0.24f, -0.17f, -0.11f, -0.06f, -0.02f, 0.03f, 0.08f, 0.13f};
            int[] iArr2 = new int[8];
            int i12 = 0;
            for (int i13 = 8; i12 < i13; i13 = 8) {
                float f20 = fArr[i12];
                if (f20 < 0.0f) {
                    f20 = -f20;
                    i7 = -16777216;
                } else {
                    i7 = -1;
                }
                iArr2[i12] = co2.f(f20, J0, i7);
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
                        iArr4[i15] = X2(i17);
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
            hya hyaVar = this.L5;
            if (hyaVar == null) {
                hyaVar = new hya(2400);
                this.L5 = hyaVar;
            }
            hyaVar.a();
            this.L5.e(false);
            hya hyaVar2 = this.L5;
            hyaVar2.u = iArr2;
            hyaVar2.t = true;
            hyaVar2.v = brb.I.o() ? 0.12f : 0.0f;
            float f21 = width;
            this.L5.U = 0L;
            float f22 = -hm.L(2400.0f);
            if (SystemClock.uptimeMillis() - this.I5 < 80) {
                f = this.K5;
                f2 = 0.0f;
            } else {
                f = 0.0f;
                f2 = 0.0f;
            }
            float max3 = Math.max(f22, Math.min(f2, f));
            boolean z2 = max3 < ((float) (-hm.L(150.0f)));
            this.M5 = z2 ? max3 : 0.0f;
            this.N5 = AnimationUtils.currentAnimationTimeMillis();
            float f23 = z2 ? 0.12f : 0.2f;
            hya hyaVar3 = this.L5;
            hyaVar3.T = 0.0f;
            hyaVar3.S = 0.0f;
            float f24 = i9;
            float min = Math.min(1.0f, 1400.0f / f24);
            float f25 = hm.p;
            this.R5 = f18;
            boolean z3 = z2;
            this.S5 = i8 + f18;
            float[] fArr2 = new float[2400];
            int i22 = 0;
            int i23 = 0;
            int i24 = 0;
            while (true) {
                f3 = f21;
                if (i22 >= i8) {
                    break;
                }
                int i25 = 2400;
                float f26 = 0.3f;
                if (i23 >= 2400) {
                    break;
                }
                float f27 = f16;
                int i26 = 0;
                while (i26 < i8 && i23 < i25) {
                    int i27 = iArr[(i22 * i8) + i26];
                    int i28 = i23;
                    int i29 = i27 >>> 24;
                    if (i29 <= 24) {
                        i6 = i22;
                        f14 = f19;
                    } else {
                        int i30 = i24 + 1;
                        int i31 = i30 * 7;
                        if (W2(i31 + 3) > (((i29 * 0.7f) / 255.0f) + f26) * min) {
                            i6 = i22;
                            f14 = f19;
                            i24 = i30;
                        } else {
                            float W22 = W2(i31 + 11);
                            float W23 = W2(i31 + 12);
                            float W24 = W2(i31 + 14);
                            float f28 = i26 + f18;
                            float f29 = W22 - 0.5f;
                            i5 = i26;
                            float f30 = max2;
                            float f31 = (f29 * f30) + f28;
                            float f32 = i22 + f19;
                            i6 = i22;
                            float f33 = W23 - 0.5f;
                            float f34 = (f33 * f30) + f32;
                            float f35 = this.R5;
                            f11 = f17;
                            f12 = f23;
                            float i32 = Utilities.i((f31 - f35) / (this.S5 - f35), 1.0f, 0.0f);
                            float f36 = (0.03f * W24) + (i32 * f12) + 0.04f;
                            float min2 = (Math.min(f36, 0.09f) * this.M5) + f31;
                            f13 = f3;
                            float x = b10.x(f33, 3.0f, f25, f13);
                            float x2 = b10.x(f29, 2.0f, f25, measuredHeight);
                            if (z3) {
                                z = a3(min2, f34, x, x2, max3, W2(i31 + 15));
                                f14 = f19;
                                f15 = f18;
                                this.L5.k(min2, f34, bq1.g(W22, 0.2f, 0.38f, min2 - x, x), Math.min(f34, measuredHeight) - (((W24 * 10.0f) + 6.0f) * f25), x, x2, z, f36, V2(iArr6, X2(i27)));
                                hya hyaVar4 = this.L5;
                                float abs = (Math.abs(x - min2) * 1.35f) / z;
                                hyaVar4.f(Math.max(-abs, Math.min(abs, max3)));
                            } else {
                                f14 = f19;
                                f15 = f18;
                                z = yqb.z(i32, 0.16f, 0.92f, (W2(i31 + 15) * 0.16f) + 0.5f);
                                this.L5.k(min2, f34, bq1.g(W22, 0.25f, f26, f13 - min2, min2), Math.min(f34, measuredHeight) - (((W24 * 22.0f) + 8.0f) * f25), x, x2, z, f36, V2(iArr6, X2(i27)));
                            }
                            i23 = i28 + 1;
                            fArr2[i28] = (z * 0.95f) + f36;
                            i24 = i30;
                            i26 = i5 + max2;
                            f3 = f13;
                            i22 = i6;
                            f17 = f11;
                            f23 = f12;
                            f19 = f14;
                            f18 = f15;
                            i25 = 2400;
                            f26 = 0.3f;
                        }
                    }
                    i5 = i26;
                    f11 = f17;
                    f12 = f23;
                    f15 = f18;
                    f13 = f3;
                    i23 = i28;
                    i26 = i5 + max2;
                    f3 = f13;
                    i22 = i6;
                    f17 = f11;
                    f23 = f12;
                    f19 = f14;
                    f18 = f15;
                    i25 = 2400;
                    f26 = 0.3f;
                }
                i22 += max2;
                f21 = f3;
                f16 = f27;
                i23 = i23;
                f17 = f17;
                f23 = f23;
                f19 = f19;
                f18 = f18;
            }
            float f37 = f19;
            float f38 = f16;
            float f39 = f17;
            float f40 = f18;
            float min3 = Math.min(1.0f, 650.0f / f24);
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
                        if (W2(i40 + 5) <= (((i38 * 0.7f) / 255.0f) + 0.3f) * min3) {
                            float W25 = W2(i40 + 6);
                            float W26 = W2(i40 + 7);
                            float W27 = W2(i40 + 8);
                            f5 = min3;
                            float f41 = W25 - 0.5f;
                            int i41 = i23;
                            float f42 = max2;
                            float f43 = (f41 * f42) + f40 + i36;
                            float f44 = f37 + i33;
                            i = i33;
                            float f45 = W26 - 0.5f;
                            float f46 = (f42 * f45) + f44;
                            float f47 = f43 - f38;
                            float f48 = f46 - f39;
                            i3 = max2;
                            float sqrt = (float) Math.sqrt((f48 * f48) + (f47 * f47));
                            if (sqrt < hm.L(1.0f)) {
                                double d = W27 * 3.141592653589793d * 2.0d;
                                float cos = (float) Math.cos(d);
                                f7 = (float) Math.sin(d);
                                f9 = cos;
                            } else {
                                f7 = f48 / sqrt;
                                f9 = f47 / sqrt;
                            }
                            float W28 = ((W2(i40 + 9) * 13.0f) + 7.0f) * f25 * (z3 ? 0.6f : 1.0f);
                            float f49 = W27 * 0.05f;
                            float f50 = f9;
                            float f51 = f7;
                            float min4 = (Math.min(f49, 0.09f) * this.M5) + f43;
                            float x3 = b10.x(f45, 3.0f, f25, f3);
                            float x4 = b10.x(f41, 2.0f, f25, measuredHeight);
                            if (z3) {
                                f6 = max3;
                                W2 = a3(min4, f46, x3, x4, max3, W2(i40 + 10)) * 1.08f;
                                f10 = f49;
                                i4 = i34;
                                this.L5.k(min4, f46, bq1.g(W25, 0.2f, 0.38f, min4 - x3, x3), Math.min(f46, measuredHeight) - (((W26 * 10.0f) + 6.0f) * f25), x3, x4, W2, f10, V2(iArr6, X2(i37)));
                                hya hyaVar5 = this.L5;
                                float abs2 = (Math.abs(x3 - min4) * 1.35f) / W2;
                                hyaVar5.f(Math.max(-abs2, Math.min(abs2, f6)));
                            } else {
                                f10 = f49;
                                i4 = i34;
                                f6 = max3;
                                W2 = (W2(i40 + 10) * 0.2f) + 0.56f;
                                this.L5.k(min4, f46, bq1.g(W25, 0.25f, 0.3f, f3 - min4, min4), Math.min(f46, measuredHeight) - (((W26 * 22.0f) + 8.0f) * f25), x3, x4, W2, f10, V2(iArr6, X2(i37)));
                            }
                            hya hyaVar6 = this.L5;
                            int i42 = hyaVar6.D;
                            int i43 = ((i42 + r15) - 1) % hyaVar6.c;
                            hyaVar6.x[i43] = f50 * W28;
                            hyaVar6.y[i43] = f51 * W28;
                            i2 = i41 + 1;
                            fArr2[i41] = (W2 * 0.95f) + f10;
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
            float f52 = i23;
            this.U5 = fArr2[Math.min(i45, (int) (0.72f * f52))] * 1000.0f;
            float f53 = fArr2[Math.min(i45, (int) (f52 * 0.95f))] * 1000.0f;
            this.V5 = f53;
            float f54 = this.U5;
            this.W5 = (Math.max(60.0f, f53 - f54) * 0.7f) + f54;
            this.O5 = createBitmap;
            this.P5 = f40;
            this.Q5 = f37;
            this.T5 = 0.0f;
            if (z3) {
                this.L5.U = this.N5;
            }
            this.X5 = true;
            RecordCircle recordCircle3 = this.C2;
            recordCircle3.P = true;
            recordCircle3.invalidate();
            zz1 zz1Var = this.a2;
            zz1Var.getClass();
            long uptimeMillis = SystemClock.uptimeMillis();
            if (zz1Var.c || zz1Var.e) {
                f4 = 1.0f;
            } else if (zz1Var.f) {
                f4 = zz1Var.a;
            } else {
                long j = zz1Var.H;
                if (j < 0) {
                    j = uptimeMillis;
                }
                f4 = zz1.a(uptimeMillis - j);
            }
            zz1Var.s = hm.R1(0.85f, 1.0f, f4) * hm.L(5.0f);
            zz1Var.n = true;
            if (zz1Var.G) {
                uptimeMillis -= 240;
            }
            zz1Var.r = uptimeMillis;
            zz1Var.y = 0.0f;
            zz1Var.x = 0.0f;
            zz1Var.w = 0.0f;
            zz1Var.c = false;
            zz1Var.d.stop();
            zz1Var.g().O(true, 0.0f);
            zz1Var.invalidate();
            this.n = 0.0f;
            this.h = 0.55f;
            B2();
            float f55 = this.V5 + 260.0f + 16.0f;
            ValueAnimator ofFloat = ValueAnimator.ofFloat(0.0f, f55);
            ofFloat.setDuration((long) f55);
            ofFloat.setInterpolator(new LinearInterpolator());
            ofFloat.addUpdateListener(new uw1(this, this.a2, hm.L(3.0f) + hm.L(12.0f), this.C2));
            ofFloat.addListener(new px1(this));
            return ofFloat;
        } catch (Throwable unused) {
            return null;
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:23:0x00bf  */
    /* JADX WARN: Removed duplicated region for block: B:26:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:32:0x0089  */
    /* JADX WARN: Removed duplicated region for block: B:34:0x008d  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void e1(TL_keyboard.KeyboardButton keyboardButton) {
        boolean z;
        s67 s67Var;
        s67 s67Var2;
        boolean v0;
        s67 s67Var3;
        xz1 xz1Var;
        zv1 zv1Var;
        boolean z2 = this.I3 != null && (zv1Var = this.E3) != null && zv1Var.x4 && zv1Var.c() == ((long) this.I3.e1());
        if (this.I3 == null || z2) {
            int i = this.R;
            long j = this.F3;
            if (j > 0) {
                z = nec.w(ye7.t1(i).Y1(Long.valueOf(j)));
            } else {
                ye7.t1(i).N0(Long.valueOf(-j));
                z = false;
            }
            if (!z) {
                s67Var = fh3.y(this.F3) ? this.b3 : null;
                s67Var2 = this.I3;
                if (s67Var2 != null || z2) {
                    s67Var2 = this.b3;
                }
                v0 = v0(keyboardButton, s67Var, s67Var2, null);
                if (this.I3 != null || z2) {
                    s67Var3 = this.b3;
                    if (s67Var3 != null && s67Var3.k.reply_markup.single_use) {
                        if (v0) {
                            k2(0, 0, true, true);
                        } else {
                            r1();
                        }
                        ye7.t1(this.R).Y3.edit().putInt("answered_" + getTopicKeyString(), this.b3.e1()).commit();
                    }
                } else {
                    r1();
                    M1(this.L3, true, false);
                }
                xz1Var = this.O3;
                if (xz1Var == null) {
                    xz1Var.w(null, true, 0, 0, 0L);
                    return;
                }
                return;
            }
        }
        s67Var = this.I3;
        s67Var2 = this.I3;
        if (s67Var2 != null) {
        }
        s67Var2 = this.b3;
        v0 = v0(keyboardButton, s67Var, s67Var2, null);
        if (this.I3 != null) {
        }
        s67Var3 = this.b3;
        if (s67Var3 != null) {
            if (v0) {
            }
            ye7.t1(this.R).Y3.edit().putInt("answered_" + getTopicKeyString(), this.b3.e1()).commit();
        }
        xz1Var = this.O3;
        if (xz1Var == null) {
        }
    }

    public final void e2(boolean z, boolean z2) {
        frc frcVar;
        if (!this.J1 || (frcVar = this.S1) == null) {
            this.T1 = false;
            return;
        }
        if (this.T1 == z && z2) {
            return;
        }
        this.T1 = z;
        m89 m89Var = this.i1;
        if (m89Var != null) {
            frcVar.c(Math.round(Math.max(1.0f, (m89Var.w - m89Var.s) * m89Var.r)));
        }
        if (z) {
            hm.r(this.W1);
        } else if (this.S1.c.hasFocus()) {
            hm.t1(this.S1.c);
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
            ofFloat.addUpdateListener(new tw1(this, (byte) 11));
            this.V1.setDuration(360L);
            this.V1.setInterpolator(r53.h);
            this.V1.start();
        } else {
            u(f);
        }
        Q2();
        l lVar = this.D2;
        if (lVar != null) {
            lVar.invalidate();
        }
    }

    public final void f0() {
        l lVar = this.D2;
        rpa rpaVar = this.b2;
        if (lVar == null) {
            l lVar2 = new l(this, getContext());
            this.D2 = lVar2;
            lVar2.setVisibility(8);
            rpaVar.addView(this.D2, dve.e(-1, -2, 80));
        }
        if (this.C2 != null) {
            return;
        }
        RecordCircle recordCircle = new RecordCircle(getContext());
        this.C2 = recordCircle;
        recordCircle.setVisibility(8);
        rpaVar.addView(this.C2, dve.e(-1, -2, 80));
    }

    public final id f1() {
        id idVar = new id(getContext());
        Drawable drawable = (Drawable) idVar.b;
        idVar.setBounds(0, 0, drawable.getIntrinsicWidth(), drawable.getIntrinsicHeight());
        hm.d3(new hd(idVar, (byte) 2), 160L);
        return idVar;
    }

    public final void f2(boolean z) {
        zv1 zv1Var;
        io3 io3Var;
        byte b = 1;
        boolean z2 = (z || this.s2) && (zv1Var = this.E3) != null && !zv1Var.x() && ((io3Var = this.j1) == null || !io3Var.q()) && !S0();
        if (this.u6 != z2) {
            if (z2) {
                ye7.t1(this.R).R1().b();
            }
            this.u6 = z2;
            ImageView imageView = this.i2;
            imageView.setVisibility(0);
            imageView.animate().alpha(z2 ? 1.0f : 0.0f).scaleX(z2 ? 1.0f : 0.6f).scaleY(z2 ? 1.0f : 0.6f).setInterpolator(r53.h).setDuration(420L).withEndAction(new vw1(this, z2, b)).start();
            if (!z2) {
                ei5 ei5Var = this.N;
                if (ei5Var != null) {
                    ei5Var.f(true);
                    this.N = null;
                    return;
                }
                return;
            }
            id idVar = this.h2;
            Objects.requireNonNull(idVar);
            imageView.postDelayed(new hd(idVar, (byte) 1), 220L);
            ei5 ei5Var2 = this.N;
            if (ei5Var2 != null) {
                ei5Var2.f(true);
                this.N = null;
            }
            if (ye7.f1().getInt("aihintshown", 0) < 3) {
                ei5 ei5Var3 = new ei5(getContext(), 3);
                this.N = ei5Var3;
                ei5Var3.q(true);
                this.N.u(nd6.M0(2131754989, null));
                setHintGlass(this.N);
                this.N.p(0.0f, (imageView.getWidth() / 2.0f) + hm.L(4.0f));
                addView(this.N, dve.d(-1, 200.0f, 48, 0.0f, -196.0f, 0.0f, 0.0f));
                ei5 ei5Var4 = this.N;
                ei5Var4.r0 = new ax1(this, ei5Var3, b);
                ei5Var4.d = 4000L;
                ei5Var4.w();
                ye7.f1().edit().putInt("aihintshown", ye7.f1().getInt("aihintshown", 0) + 1).apply();
            }
        }
    }

    public final void g0() {
        if (this.e1 != null || getContext() == null) {
            return;
        }
        b6 b6Var = new b6(getContext(), (byte) 5);
        this.e1 = b6Var;
        b6Var.setClipChildren(false);
        this.e1.setVisibility(8);
        this.n2.addView(this.e1, dve.c(44.0f, -1));
        this.e1.setOnTouchListener(new p8((byte) 28));
        b6 b6Var2 = this.e1;
        SlideTextView slideTextView = new SlideTextView(getContext());
        this.Z1 = slideTextView;
        b6Var2.addView(slideTextView, dve.d(-1, -1.0f, 0, 45.0f, 0.0f, 0.0f, 0.0f));
        LinearLayout linearLayout = new LinearLayout(getContext());
        this.d = linearLayout;
        linearLayout.setOrientation(0);
        this.d.setPadding(hm.L(13.0f), 0, 0, 0);
        this.d.setFocusable(false);
        LinearLayout linearLayout2 = this.d;
        zz1 zz1Var = new zz1(this, getContext());
        this.a2 = zz1Var;
        linearLayout2.addView(zz1Var, dve.t(28, 28, 16, 0, 0, 0, 0));
        this.a2.d(k0());
        this.a2.setOnClickListener(new sw1(this, (byte) 0));
        LinearLayout linearLayout3 = this.d;
        d02 d02Var = new d02(this, getContext());
        this.Z0 = d02Var;
        linearLayout3.addView(d02Var, dve.t(-1, -1, 16, 6, 0, 0, 0));
        this.e1.addView(this.d, dve.e(-1, -1, 16));
    }

    public final float g1(FrameLayout frameLayout) {
        float measuredHeight = getMeasuredHeight() - this.S7.f;
        float f = 0.0f;
        View view = frameLayout;
        while (view != null) {
            if (view == this) {
                return measuredHeight - f;
            }
            f += view.getTranslationY() + view.getTop();
            view = view.getParent() instanceof View ? (View) view.getParent() : null;
        }
        return frameLayout.getHeight() - hm.L(44.0f);
    }

    public final void g2(boolean z) {
        if (this.N2 || this.K0 == null || getWidth() == 0) {
            return;
        }
        ty1 ty1Var = this.F0;
        Editable text = ty1Var != null ? ty1Var.getText() : null;
        if (text == null || TextUtils.isEmpty(text.toString().trim()) || this.Q3 != null || Y0()) {
            return;
        }
        StringBuilder sb = new StringBuilder(z ? "airewritehint_on_" : "airewritehint_off_");
        long j = e8;
        byte b = 0;
        if (j == 0) {
            try {
                j = org.telegram.messenger.a.b.getPackageManager().getPackageInfo(org.telegram.messenger.a.b.getPackageName(), 0).lastUpdateTime;
                e8 = j;
            } catch (Exception unused) {
                j = 1;
                e8 = 1L;
            }
        }
        sb.append(j);
        String sb2 = sb.toString();
        SharedPreferences f1 = ye7.f1();
        if (f1.getInt(sb2, 0) < 2) {
            ei5 ei5Var = this.G6;
            if (ei5Var != null && ei5Var.W && this.H6 == z) {
                return;
            }
            byte b2 = 1;
            f1.edit().putInt(sb2, f1.getInt(sb2, 0) + 1).apply();
            this.H6 = z;
            ei5 ei5Var2 = this.G6;
            if (ei5Var2 != null) {
                ei5Var2.f(true);
                this.G6 = null;
            }
            ei5 ei5Var3 = new ei5(getContext(), 3);
            this.G6 = ei5Var3;
            ei5Var3.r(13.0f);
            setHintGlass(ei5Var3);
            ei5Var3.q(true);
            ei5Var3.u(hm.S2(nd6.M0(z ? 2131755005 : 2131755006, null)));
            addView(ei5Var3, dve.d(-1, 200.0f, 48, 0.0f, 0.0f, 0.0f, 0.0f));
            y1(ei5Var3);
            getViewTreeObserver().addOnPreDrawListener(new z(this, ei5Var3, b2));
            ei5Var3.r0 = new ax1(this, ei5Var3, b);
            ei5Var3.d = 3500L;
            ei5Var3.w();
        }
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

    public dw1 getBotWebViewButton() {
        if (this.l0 == null) {
            dw1 dw1Var = new dw1(getContext());
            this.l0 = dw1Var;
            dw1Var.setVisibility(8);
            W();
            this.l0.setBotMenuButton(this.m0);
            this.n2.addView(this.l0, dve.e(-1, -1, 80));
        }
        return this.l0;
    }

    public int getCursorPosition() {
        ty1 ty1Var = this.F0;
        if (ty1Var == null) {
            return 0;
        }
        return ty1Var.getSelectionStart();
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

    @Override // yhb
    public float getEditFieldBottomOffset() {
        if (this.F0 == null) {
            return 0.0f;
        }
        return ((FrameLayout.LayoutParams) r1.getLayoutParams()).bottomMargin - hm.L(1.5f);
    }

    @Override // yhb
    public Editable getEditText() {
        ty1 ty1Var = this.F0;
        if (ty1Var == null) {
            return null;
        }
        return ty1Var.getText();
    }

    public s67 getEditingMessageObject() {
        return this.O2;
    }

    public long getEffectId() {
        return this.w7;
    }

    public View getEmojiButton() {
        return this.R0;
    }

    public int getEmojiPadding() {
        return this.p3;
    }

    public t34 getEmojiView() {
        return this.V0;
    }

    public float getExitTransition() {
        return this.a5;
    }

    @Override // yhb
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
        w67 w67Var;
        u67 u67Var;
        zv1 zv1Var = this.E3;
        int size = (zv1Var == null || (w67Var = zv1Var.x5) == null || (u67Var = w67Var.b) == null) ? 0 : u67Var.g.size();
        ty1 ty1Var = this.F0;
        if (ty1Var == null || TextUtils.isEmpty(ty1Var.getText())) {
            if (this.S3 == null) {
            }
            size++;
        } else {
            String obj = this.F0.getText().toString();
            aq3 aq3Var = jaa.J;
            String trim = obj.trim();
            if (trim.length() != 0) {
                while (obj.startsWith("\n")) {
                    obj = obj.substring(1);
                }
                while (obj.endsWith("\n")) {
                    obj = ht2.n(1, 0, obj);
                }
                trim = obj;
            }
            int u1 = ye7.t1(this.S.a).u1();
            if (trim.length() != 0) {
                size += (int) Math.ceil(trim.length() / u1);
            }
            size++;
        }
        return Math.max(1, size);
    }

    public RecordCircle getRecordCircle() {
        return this.C2;
    }

    public long getRecordTimerStartTime() {
        d02 d02Var = this.Z0;
        if (d02Var == null || !d02Var.a) {
            return 0L;
        }
        return d02Var.d;
    }

    public s67 getReplyingMessageObject() {
        return this.I3;
    }

    public int getRestingFieldHeight() {
        ty1 ty1Var = this.F0;
        if (ty1Var == null) {
            return hm.L(44.0f);
        }
        FrameLayout.LayoutParams layoutParams = (FrameLayout.LayoutParams) ty1Var.getLayoutParams();
        return Math.max(hm.L(44.0f), this.F0.getLineHeight() + this.F0.getPaddingBottom() + this.F0.getPaddingTop() + layoutParams.topMargin + layoutParams.bottomMargin);
    }

    public int getSelectionLength() {
        ty1 ty1Var = this.F0;
        if (ty1Var == null) {
            return 0;
        }
        try {
            return ty1Var.getSelectionEnd() - this.F0.getSelectionStart();
        } catch (Exception e) {
            fd4.g(e, true);
            return 0;
        }
    }

    public View getSendButton() {
        return getSendButtonInternal().getVisibility() == 0 ? getSendButtonInternal() : this.a1;
    }

    public View getSendButtonInternal() {
        return this.K0;
    }

    public e97 getSendMessageSuggestionParams() {
        zv1 zv1Var = this.E3;
        if (zv1Var != null) {
            return zv1Var.y5;
        }
        return null;
    }

    public long getSendMonoForumPeerId() {
        zv1 zv1Var = this.E3;
        if (zv1Var != null) {
            return zv1Var.k7();
        }
        return 0L;
    }

    public vaa getSenderSelectView() {
        return this.q0;
    }

    public rpa getSizeNotifierLayout() {
        return this.b2;
    }

    public float getSlideToCancelProgress() {
        return this.X4;
    }

    public CharSequence getSlowModeTimer() {
        if (this.H0 > 0) {
            return ((yoa) this.G0.c).getText();
        }
        return null;
    }

    public long getStarsPrice() {
        zv1 zv1Var = this.E3;
        return zv1Var != null ? zv1Var.getMessagesController().N1(zv1Var.a()) : ye7.t1(this.R).N1(this.F3);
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
        tL_textWithEntities.entities = iu6.d0(aec.t0).Y(charSequenceArr, true, true);
        tL_textWithEntities.text = charSequenceArr[0].toString();
        return tL_textWithEntities;
    }

    public float getTopViewEnterProgress() {
        return this.T7.e;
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

    public p8c getTrendingStickersAlert() {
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
        int i = brb.Nl;
        PorterDuff.Mode mode = PorterDuff.Mode.MULTIPLY;
        wqb wqbVar = this.K4;
        asb.x(this, mutate, i, wqbVar, mode);
        asb.x(this, mutate2, brb.ag, wqbVar, mode);
        go2 go2Var = new go2(mutate, mutate2);
        dy1 dy1Var = new dy1(this, getContext());
        this.y2 = dy1Var;
        dy1Var.setImageDrawable(go2Var);
        this.y2.setVisibility(8);
        this.y2.setContentDescription(nd6.M0(2131745544, null));
        this.y2.setScaleType(ImageView.ScaleType.CENTER);
        dy1 dy1Var2 = this.y2;
        int i2 = brb.i6;
        asb.R(dy1Var2, brb.f0(J0(i2), 1, -1), null, asb.M(i2), wqbVar);
        this.n2.addView(this.y2, 2, dve.e(44, 44, 85));
        this.y2.setOnClickListener(new sw1(this, (byte) 5));
        this.y2.setTranslationX(0.0f);
    }

    public final void h2() {
        zv1 zv1Var = this.E3;
        if (zv1Var == null || !de2.V(zv1Var.e)) {
            return;
        }
        d41.b0(zv1Var).f(ye7.t1(this.R).m4.p1.f(), new ow1(this, (byte) 10)).j();
    }

    @Override // android.view.View
    public final boolean hasOverlappingRendering() {
        return false;
    }

    public final void i(TLRPC.Document document) {
        iu6.d0(this.R).c(document, (int) (System.currentTimeMillis() / 1000), true);
        mz1 mz1Var = this.V0;
        if (mz1Var == null || document == null) {
            return;
        }
        boolean isEmpty = mz1Var.j1.isEmpty();
        mz1Var.W();
        if (isEmpty) {
            mz1Var.Y(false);
        }
    }

    public final void i0() {
        if (this.q0 != null || getContext() == null) {
            return;
        }
        vaa vaaVar = new vaa(getContext());
        ImageReceiver imageReceiver = new ImageReceiver(vaaVar);
        vaaVar.a = imageReceiver;
        vaaVar.b = new rc0((wqb) null);
        vaaVar.d = new Paint(1);
        Paint paint = new Paint(1);
        vaaVar.e = paint;
        imageReceiver.q0(hm.L(28.0f));
        paint.setStrokeWidth(hm.L(2.0f));
        paint.setStrokeCap(Paint.Cap.ROUND);
        paint.setStyle(Paint.Style.STROKE);
        vaaVar.updateColors();
        vaaVar.setContentDescription(nd6.a0("AccDescrSendAsPeer", null, 2131754770, ""));
        this.q0 = vaaVar;
        vaaVar.setOnClickListener(new sw1(this, (byte) 2));
        this.q0.setVisibility(8);
        this.n2.addView(this.q0, dve.d(36, 36.0f, 83, 4.66f, 4.0f, 4.66f, 4.0f));
    }

    public final void i1() {
        k(false);
        wqc wqcVar = this.r1;
        byte b = 1;
        if (wqcVar != null) {
            wqcVar.k("destroy", true);
            zqc zqcVar = wqcVar.h;
            if (zqcVar != null) {
                hm.B2(zqcVar);
                wqcVar.h = null;
            }
            oqc oqcVar = wqcVar.L;
            if (oqcVar != null) {
                hm.B2(oqcVar);
                wqcVar.L = null;
            }
            this.r1 = null;
        }
        if (this.m1) {
            this.m1 = false;
            DictationAsr.V(this.q1);
        }
        io3 io3Var = this.j1;
        if (io3Var != null) {
            DictationAsr.V(io3Var.n0);
            io3Var.o();
            op3 op3Var = io3Var.F;
            if (op3Var != null) {
                op3Var.a();
            }
            db2 db2Var = io3Var.b0;
            if (db2Var != null) {
                db2Var.f = null;
            }
            hm.B2(io3Var.s);
            hm.B2(io3Var.w);
            this.j1 = null;
        }
        m89 m89Var = this.i1;
        if (m89Var != null) {
            m89Var.T = true;
            mic micVar = m89Var.n;
            if (micVar != null) {
                micVar.t0(false);
                m89Var.n.l0();
                m89Var.n = null;
            }
        }
        if (this.i1 != null && this.Q3 != null) {
            iu6 d0 = iu6.d0(this.R);
            long j = this.F3;
            zv1 zv1Var = this.E3;
            long c = (zv1Var == null || !zv1Var.x4) ? 0L : zv1Var.c();
            m89 m89Var2 = this.i1;
            float audioLeft = m89Var2 == null ? 0.0f : m89Var2.getAudioLeft();
            m89 m89Var3 = this.i1;
            d0.e2(j, c, audioLeft, m89Var3 == null ? 1.0f : m89Var3.getAudioRight());
        }
        this.N2 = true;
        op7.f(this.R).n(this, op7.l2);
        op7.f(this.R).n(this, op7.o2);
        op7.f(this.R).n(this, op7.p2);
        op7.f(this.R).n(this, op7.m2);
        op7.f(this.R).n(this, op7.X5);
        op7.f(this.R).n(this, op7.b4);
        op7.f(this.R).n(this, op7.n2);
        op7.f(this.R).n(this, op7.k2);
        op7.f(this.R).n(this, op7.s);
        op7.f(this.R).n(this, op7.r2);
        op7.f(this.R).n(this, op7.t2);
        op7.f(this.R).n(this, op7.e2);
        op7.f(this.R).n(this, op7.z0);
        op7.f(this.R).n(this, op7.K);
        op7.f(this.R).n(this, op7.n1);
        op7.f(this.R).n(this, op7.s2);
        op7.f(this.R).n(this, op7.S2);
        op7.f(this.R).n(this, op7.Z2);
        op7.f(this.R).n(this, op7.i5);
        op7.f(this.R).n(this, op7.R3);
        op7.e().n(this, op7.l4);
        mz1 mz1Var = this.V0;
        if (mz1Var != null) {
            mz1Var.z();
        }
        ix1 ix1Var = this.I0;
        if (ix1Var != null) {
            hm.r(ix1Var);
            this.I0 = null;
        }
        PowerManager.WakeLock wakeLock = this.f3;
        if (wakeLock != null) {
            try {
                wakeLock.release();
                this.f3 = null;
            } catch (Exception e) {
                fd4.g(e, true);
            }
        }
        if (this.l3 && !this.d1) {
            hm.c3(new m9(this.D3, b));
        }
        rpa rpaVar = this.b2;
        if (rpaVar != null) {
            rpaVar.setDelegate(null);
        }
        jy1 jy1Var = this.r0;
        if (jy1Var != null) {
            jy1Var.e = false;
            jy1Var.dismiss();
        }
    }

    public boolean i2(Runnable runnable) {
        return false;
    }

    public final void j(TLRPC.Document document) {
        a0();
        mz1 mz1Var = this.V0;
        int i = mz1Var.d1;
        iu6.d0(i).d(0, null, document, (int) (System.currentTimeMillis() / 1000), false);
        boolean isEmpty = mz1Var.k1.isEmpty();
        mz1Var.k1 = iu6.d0(i).j0(0, true);
        l34 l34Var = mz1Var.z0;
        if (l34Var != null) {
            l34Var.f();
        }
        if (isEmpty) {
            mz1Var.Y(false);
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

    public final void j2() {
        k2(1, 0, true, true);
    }

    public final void k(boolean z) {
        zv1 zv1Var;
        if (this.A6 >= 0) {
            ConnectionsManager.getInstance(this.R).cancelRequest(this.A6, true);
            this.A6 = -1;
        }
        ey1 ey1Var = this.D6;
        if (ey1Var != null) {
            hm.r(ey1Var);
            this.D6 = null;
        }
        this.B6 = false;
        ed edVar = this.y6;
        if (edVar != null) {
            edVar.e(false);
        }
        m();
        if (!z || (zv1Var = this.E3) == null) {
            return;
        }
        d41.b0(zv1Var).Q(R.raw.error, 36, "Couldn't rewrite the message. It wasn't sent.").j();
    }

    public final boolean k0() {
        if (this.l1) {
            return (this.T2 && this.d1) ? false : true;
        }
        return false;
    }

    public final void k1() {
        this.Y2 = true;
        wqc wqcVar = this.r1;
        if (wqcVar != null) {
            wqcVar.k("chat paused", true);
        }
        if (k0() && this.u3) {
            o0();
        }
        jy1 jy1Var = this.r0;
        if (jy1Var != null) {
            jy1Var.e = false;
            jy1Var.dismiss();
        }
        if (this.o3) {
            this.a3 = true;
        }
        ix1 ix1Var = new ix1(this, (byte) 10);
        this.i7 = ix1Var;
        hm.d3(ix1Var, 500L);
    }

    public final void k2(int i, int i2, boolean z, boolean z2) {
        byte b;
        boolean z3;
        boolean z4;
        int i3;
        ViewGroup viewGroup;
        int i4;
        float f;
        if (i != 2) {
            qo qoVar = this.z4;
            ey1 ey1Var = this.M4;
            Property property = View.TRANSLATION_Y;
            byte b2 = 1;
            boolean z5 = false;
            boolean z6 = false;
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
                    jz1 jz1Var = this.w2;
                    if (jz1Var == null || jz1Var.getVisibility() == 8) {
                        i3 = 0;
                    } else {
                        this.w2.setVisibility(8);
                        this.Y0 = false;
                        i3 = this.w2.getMeasuredHeight();
                    }
                    this.V0.setShowing(true);
                    mz1 mz1Var = this.V0;
                    this.d4 = 0;
                    viewGroup = mz1Var;
                } else if (i2 == 1) {
                    if (this.Y0) {
                        this.w2.getVisibility();
                    }
                    this.Y0 = true;
                    mz1 mz1Var2 = this.V0;
                    if (mz1Var2 == null || mz1Var2.getVisibility() == 8) {
                        i4 = 0;
                    } else {
                        this.c2.removeView(this.V0);
                        this.V0.setVisibility(8);
                        this.V0.setShowing(false);
                        this.X0 = false;
                        i4 = this.V0.getMeasuredHeight();
                    }
                    this.w2.setVisibility(0);
                    jz1 jz1Var2 = this.w2;
                    this.d4 = 1;
                    ye7.t1(this.R).Y3.edit().remove("closed_botkeyboard_" + getTopicKeyString()).apply();
                    i3 = i4;
                    viewGroup = jz1Var2;
                } else {
                    i3 = 0;
                    viewGroup = null;
                }
                this.U2 = i2;
                if (this.m3 <= 0) {
                    f = 200.0f;
                    this.m3 = ye7.e1().getInt("kbd_height", hm.L(200.0f));
                } else {
                    f = 200.0f;
                }
                int i5 = this.n3;
                if (i5 <= 0) {
                    i5 = ye7.e1().getInt("kbd_height_land3", hm.L(f));
                    this.n3 = i5;
                }
                Point point = hm.q;
                if (point.x <= point.y) {
                    i5 = this.m3;
                }
                zv1 zv1Var = this.E3;
                if (zv1Var != null && zv1Var.getParentLayout() != null) {
                    i5 -= ((ActionBarLayout) zv1Var.getParentLayout()).u(false);
                }
                if (i2 == 1) {
                    i5 = Math.min(this.w2.getKeyboardHeight(), i5);
                }
                jz1 jz1Var3 = this.w2;
                if (jz1Var3 != null) {
                    jz1Var3.setPanelHeight(i5);
                }
                if (viewGroup != null && this.Q7 == null) {
                    FrameLayout.LayoutParams layoutParams = (FrameLayout.LayoutParams) viewGroup.getLayoutParams();
                    layoutParams.height = i5;
                    viewGroup.setLayoutParams(layoutParams);
                }
                if (!hm.E) {
                    hm.t1(this.F0);
                }
                rpa rpaVar = this.b2;
                if (rpaVar != null) {
                    this.p3 = i5;
                    rpaVar.requestLayout();
                    Q1(true, true);
                    x2(true);
                    n1();
                    if (this.X2 && !this.o3 && i5 != i3 && z) {
                        ix1 ix1Var = new ix1(this, b2);
                        if (this.w) {
                            this.x = ix1Var;
                        } else {
                            AnimatorSet animatorSet = new AnimatorSet();
                            this.W0 = animatorSet;
                            float f2 = i5 - i3;
                            if (this.Q7 != null) {
                                animatorSet.playTogether(ValueAnimator.ofFloat(f2, 0.0f));
                            } else {
                                viewGroup.setTranslationY(f2);
                                this.W0.playTogether(ObjectAnimator.ofFloat(viewGroup, (Property<ViewGroup, Float>) property, f2, 0.0f));
                            }
                            this.W0.setInterpolator(hb.w);
                            this.W0.setDuration(250L);
                            this.W0.addListener(new v5(this, ix1Var, (byte) 12));
                            hm.d3(ey1Var, 50L);
                            qoVar.d();
                        }
                        requestLayout();
                    }
                }
                z5d z5dVar = this.Q7;
                if (z5dVar != null) {
                    ((d6d) z5dVar).h(i5);
                }
            } else {
                if (this.R0 != null) {
                    Q1(false, true);
                }
                this.U2 = -1;
                mz1 mz1Var3 = this.V0;
                if (mz1Var3 != null) {
                    if (i == 2 && !hm.D && !hm.E) {
                        this.v4 = false;
                        xz1 xz1Var = this.O3;
                        if (xz1Var != null) {
                            xz1Var.o(0.0f);
                        }
                        this.c2.removeView(this.V0);
                        this.V0 = null;
                    } else if (!this.X2 || this.o3 || this.o4) {
                        xz1 xz1Var2 = this.O3;
                        if (xz1Var2 != null) {
                            xz1Var2.o(0.0f);
                        }
                        z5 = false;
                        this.p3 = 0;
                        this.c2.removeView(this.V0);
                        this.V0.setVisibility(8);
                        this.V0.setShowing(false);
                    } else {
                        this.X0 = true;
                        this.d4 = 0;
                        mz1Var3.setShowing(false);
                        jx1 jx1Var = new jx1(this, i, z6 ? 1 : 0);
                        if (this.w) {
                            z3 = false;
                            this.x = jx1Var;
                        } else {
                            AnimatorSet animatorSet2 = new AnimatorSet();
                            this.W0 = animatorSet2;
                            z5d z5dVar2 = this.Q7;
                            mz1 mz1Var4 = this.V0;
                            if (z5dVar2 != null) {
                                z3 = false;
                                animatorSet2.playTogether(ValueAnimator.ofFloat(mz1Var4.getMeasuredHeight()), ValueAnimator.ofFloat(0.0f, 1.0f));
                            } else {
                                z3 = false;
                                animatorSet2.playTogether(ObjectAnimator.ofFloat(mz1Var4, (Property<mz1, Float>) property, mz1Var4.getMeasuredHeight()));
                            }
                            this.W0.setInterpolator(hb.w);
                            this.W0.setDuration(250L);
                            qoVar.d();
                            this.W0.addListener(new v5(this, jx1Var, (byte) 13));
                        }
                        hm.d3(ey1Var, 50L);
                        requestLayout();
                        z5 = z3;
                    }
                    this.X0 = z5;
                }
                jz1 jz1Var4 = this.w2;
                if (jz1Var4 != null && jz1Var4.getVisibility() == 0) {
                    if (i != 2 || hm.D || hm.E) {
                        if (this.X2 && !this.o3) {
                            if (this.Y0) {
                                this.d4 = 1;
                            }
                            AnimatorSet animatorSet3 = new AnimatorSet();
                            this.W0 = animatorSet3;
                            z5d z5dVar3 = this.Q7;
                            jz1 jz1Var5 = this.w2;
                            if (z5dVar3 != null) {
                                b = 0;
                                animatorSet3.playTogether(ValueAnimator.ofFloat(jz1Var5.getMeasuredHeight()));
                            } else {
                                b = 0;
                                animatorSet3.playTogether(ObjectAnimator.ofFloat(jz1Var5, (Property<jz1, Float>) property, jz1Var5.getMeasuredHeight()));
                            }
                            this.W0.setInterpolator(hb.w);
                            this.W0.setDuration(250L);
                            this.W0.addListener(new rz1(this, i, b));
                            qoVar.d();
                            hm.d3(ey1Var, 50L);
                            requestLayout();
                        } else if (!this.Z3) {
                            this.w2.setVisibility(8);
                        }
                    }
                    this.Y0 = false;
                }
                if (i2 == 1 && this.b3 != null) {
                    ye7.t1(this.R).Y3.edit().putInt("closed_botkeyboard_" + getTopicKeyString(), this.b3.e1()).apply();
                }
                x2(true);
                z5d z5dVar4 = this.Q7;
                if (z5dVar4 != null) {
                    ((d6d) z5dVar4).i(z2);
                }
            }
            if (this.m4 || this.n4) {
                P(true);
            }
            if (!this.o4 || i == 1) {
                z4 = false;
            } else {
                z4 = false;
                c2(false, false, false, true);
            }
            C2(z4);
            I();
        }
    }

    public final long l() {
        zv1 zv1Var = this.E3;
        return zv1Var != null ? zv1Var.a() : this.F3;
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
        ty1 ty1Var;
        this.Y2 = false;
        if (ye7.f1().getBoolean("design_voice_live_field", true)) {
            long[] jArr = {150, 500, 1200};
            for (int i = 0; i < 3; i++) {
                hm.d3(new ix1(this, (byte) 4), jArr[i]);
            }
        }
        ix1 ix1Var = this.i7;
        if (ix1Var != null) {
            hm.r(ix1Var);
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
        xz1 xz1Var = this.O3;
        if (xz1Var != null) {
            xz1Var.W0();
        }
        if (this.G2 == 0 && (ty1Var = this.F0) != null) {
            ty1Var.requestFocus();
        }
        hm.E3(this.F0);
        if (hm.D || this.o3 || hm.E) {
            return;
        }
        this.Z3 = true;
        ey1 ey1Var = this.g4;
        hm.r(ey1Var);
        hm.d3(ey1Var, 100L);
    }

    public final void l2() {
        xz1 xz1Var = this.O3;
        if ((xz1Var == null || !xz1Var.g()) && fh3.y(this.F3)) {
            TLRPC.Chat N0 = ye7.t1(this.S.a).N0(Long.valueOf(-this.F3));
            d41 b0 = d41.b0(this.E3);
            StringBuilder sb = new StringBuilder();
            if (de2.p(N0)) {
                sb.append(nd6.M0(2131745303, null));
            }
            if (de2.u(N0)) {
                if (sb.length() > 0) {
                    sb.append(", ");
                }
                sb.append(nd6.M0(2131745300, null));
            }
            if (de2.t(N0)) {
                if (sb.length() > 0) {
                    sb.append(", ");
                }
                sb.append(nd6.M0(2131745301, null));
            }
            if (de2.o(N0)) {
                if (sb.length() > 0) {
                    sb.append(", ");
                }
                sb.append(nd6.M0(2131745304, null));
            }
            if (de2.l(N0)) {
                if (sb.length() > 0) {
                    sb.append(", ");
                }
                sb.append(nd6.M0(2131745305, null));
            }
            if (de2.v(N0)) {
                if (sb.length() > 0) {
                    sb.append(", ");
                }
                sb.append(nd6.M0(2131745299, null));
            }
            if (de2.s(N0)) {
                if (sb.length() > 0) {
                    sb.append(", ");
                }
                sb.append(nd6.M0(2131745302, null));
            }
            if (de2.m(N0)) {
                if (sb.length() > 0) {
                    sb.append(", ");
                }
                sb.append(nd6.M0(2131745306, null));
            }
            b0.G(R.raw.passcode_lock_close, 3, nd6.a0("SendPlainTextRestrictionHint", null, 2131745288, sb.toString())).j();
        }
    }

    public final void m() {
        ed edVar = this.y6;
        if (edVar == null || !edVar.d) {
            return;
        }
        edVar.d = false;
        edVar.d();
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
    public final boolean m1(View view) {
        TLRPC.User user;
        int measuredHeight;
        ty1 ty1Var;
        w67 w67Var;
        u67 u67Var;
        ArrayList arrayList;
        r rVar;
        boolean z;
        w67 w67Var2;
        a02 s;
        bw5 bw5Var;
        boolean z2;
        boolean z3;
        boolean z4;
        String str;
        ArrayList arrayList2;
        ty1 ty1Var2;
        byte b = 0;
        if (!c()) {
            byte b2 = 5;
            zv1 zv1Var = this.E3;
            if ((zv1Var == null || zv1Var.g4 != 5) && !this.V7.f) {
                boolean z5 = this.k6;
                cy1 cy1Var = this.K0;
                wqb wqbVar = this.K4;
                byte b3 = 1;
                if (z5 || !(((ty1Var = this.F0) != null && !TextUtils.isEmpty(ty1Var.getText())) || zv1Var == null || (w67Var = zv1Var.x5) == null || (u67Var = w67Var.b) == null || (arrayList = u67Var.e) == null || arrayList.isEmpty())) {
                    boolean z6 = zv1Var != null && nec.D(zv1Var.i());
                    if (this.P0 == null) {
                        ActionBarPopupWindow$ActionBarPopupWindowLayout actionBarPopupWindow$ActionBarPopupWindowLayout = new ActionBarPopupWindow$ActionBarPopupWindowLayout(this.D3, wqbVar);
                        this.P0 = actionBarPopupWindow$ActionBarPopupWindowLayout;
                        actionBarPopupWindow$ActionBarPopupWindowLayout.setAnimationEnabled(false);
                        this.P0.setOnTouchListener(new ny1(this));
                        this.P0.setDispatchKeyEventListener(new hx1(this));
                        this.P0.setShownFromBottom(false);
                        boolean z7 = zv1Var != null && zv1Var.M4();
                        boolean z8 = !z6 && (this.H0 <= 0 || c());
                        if (z7) {
                            boolean z9 = !z8;
                            a8 a8Var = new a8(0, this.K4, getContext(), true, z9);
                            this.q6 = a8Var;
                            if (z6) {
                                a8Var.j(nd6.M0(2131745210, null), R.drawable.msg_calendar2, null);
                            } else {
                                a8Var.j(nd6.M0(2131745555, null), R.drawable.msg_calendar2, null);
                            }
                            this.q6.setMinimumWidth(hm.L(196.0f));
                            this.q6.setOnClickListener(new sw1(this, (byte) 13));
                            this.P0.a(this.q6, dve.o(-1, 44));
                            boolean z10 = rha.a;
                            SharedPreferences.Editor edit = ye7.f1().edit();
                            edit.putInt("scheduledHintShows", 3);
                            edit.apply();
                            if (!z6 && this.F3 > 0) {
                                a8 a8Var2 = new a8(0, this.K4, getContext(), true, z9);
                                this.c = a8Var2;
                                a8Var2.j(nd6.M0(2131745282, null), R.drawable.msg_online, null);
                                this.c.setMinimumWidth(hm.L(196.0f));
                                this.c.setOnClickListener(new sw1(this, (byte) 14));
                                this.P0.a(this.c, dve.o(-1, 44));
                            }
                        }
                        if (z8) {
                            a8 a8Var3 = new a8(0, this.K4, getContext(), !z7, true);
                            user = null;
                            a8Var3.j(nd6.M0(2131745279, null), R.drawable.input_notify_off, null);
                            a8Var3.setMinimumWidth(hm.L(196.0f));
                            a8Var3.setOnClickListener(new sw1(this, (byte) 15));
                            this.P0.a(a8Var3, dve.o(-1, 44));
                        } else {
                            user = null;
                        }
                        oy1 oy1Var = new oy1(this, this.P0);
                        this.O0 = oy1Var;
                        oy1Var.b = false;
                        oy1Var.setAnimationStyle(R.style.PopupContextAnimation2);
                        this.O0.setOutsideTouchable(true);
                        this.O0.setClippingEnabled(true);
                        this.O0.setInputMethodMode(2);
                        this.O0.setSoftInputMode(0);
                        this.O0.getContentView().setFocusableInTouchMode(true);
                        boolean z11 = rha.a;
                        SharedPreferences.Editor edit2 = ye7.f1().edit();
                        edit2.putInt("scheduledOrNoSoundHintShows", 3);
                        edit2.apply();
                        xz1 xz1Var = this.O3;
                        if (xz1Var != null) {
                            xz1Var.O1();
                        }
                    } else {
                        user = null;
                    }
                    a8 a8Var4 = this.q6;
                    if (a8Var4 != null) {
                        a8Var4.setVisibility(this.P ? 8 : 0);
                    }
                    if (this.c != null) {
                        TLRPC.User i = zv1Var == null ? user : zv1Var.i();
                        if (i != null && !i.bot) {
                            TLRPC.UserStatus userStatus = i.status;
                            if (!(userStatus instanceof TLRPC.TL_userStatusEmpty) && !(userStatus instanceof TLRPC.TL_userStatusOnline) && !(userStatus instanceof TLRPC.TL_userStatusRecently) && !(userStatus instanceof TLRPC.TL_userStatusLastMonth) && !(userStatus instanceof TLRPC.TL_userStatusLastWeek)) {
                                this.c.setVisibility(0);
                            }
                        }
                        this.c.setVisibility(8);
                    }
                    this.P0.setupRadialSelectors(J0(brb.I5));
                    this.P0.measure(View.MeasureSpec.makeMeasureSpec(hm.L(1000.0f), TLObject.FLAG_31), View.MeasureSpec.makeMeasureSpec(hm.L(1000.0f), TLObject.FLAG_31));
                    this.O0.setFocusable(true);
                    int[] iArr = this.C3;
                    view.getLocationInWindow(iArr);
                    if (this.o3) {
                        int measuredHeight2 = getMeasuredHeight();
                        View view2 = this.v2;
                        if (measuredHeight2 > hm.L((view2 == null || view2.getVisibility() != 0) ? 58.0f : 102.0f)) {
                            measuredHeight = view.getMeasuredHeight() + iArr[1];
                            this.O0.showAtLocation(view, 51, hm.L(8.0f) + ((view.getMeasuredWidth() + iArr[0]) - this.P0.getMeasuredWidth()), measuredHeight);
                            this.O0.b();
                            cy1Var.invalidate();
                            view.performHapticFeedback(3, 2);
                            return true;
                        }
                    }
                    measuredHeight = (iArr[1] - this.P0.getMeasuredHeight()) - hm.L(2.0f);
                    this.O0.showAtLocation(view, 51, hm.L(8.0f) + ((view.getMeasuredWidth() + iArr[0]) - this.P0.getMeasuredWidth()), measuredHeight);
                    this.O0.b();
                    cy1Var.invalidate();
                    view.performHapticFeedback(3, 2);
                    return true;
                }
                r87 r87Var = this.M0;
                if (r87Var != null) {
                    r87Var.f(false);
                }
                hm.r(this.p6);
                py1 py1Var = new py1(this, getContext(), wqbVar, b);
                this.M0 = py1Var;
                py1Var.setOnDismissListener(new dx1(this, b3));
                boolean z12 = (this.S3 == null && ((ty1Var2 = this.F0) == null || TextUtils.isEmpty(ty1Var2.getText()))) ? false : true;
                ArrayList arrayList3 = new ArrayList();
                if (this.t2 != null) {
                    TLRPC.TL_message tL_message = new TLRPC.TL_message();
                    tL_message.id = 0;
                    tL_message.out = true;
                    tL_message.peer_id = ye7.t1(this.R).z1(this.F3);
                    tL_message.from_id = ye7.t1(this.R).z1(aec.h(this.R).e());
                    tL_message.rich_message = this.t2;
                    s67 s67Var = new s67(this.R, tL_message, false, true);
                    s67 s67Var2 = this.I3;
                    if (s67Var2 != null && !s67Var2.p) {
                        s67Var.C = s67Var2;
                    }
                    s67Var.W2 = Boolean.TRUE;
                    s67Var.n0(null);
                    s67Var.w1 = true;
                    s67Var.B0 = true;
                    arrayList3.add(s67Var);
                } else if (this.Q3 != null) {
                    TLRPC.TL_message tL_message2 = new TLRPC.TL_message();
                    tL_message2.id = 0;
                    tL_message2.out = true;
                    tL_message2.peer_id = ye7.t1(this.R).z1(this.F3);
                    tL_message2.from_id = ye7.t1(this.R).z1(aec.h(this.R).e());
                    TLRPC.TL_messageMediaDocument tL_messageMediaDocument = new TLRPC.TL_messageMediaDocument();
                    tL_message2.media = tL_messageMediaDocument;
                    tL_messageMediaDocument.voice = true;
                    tL_messageMediaDocument.document = this.Q3;
                    tL_message2.send_state = 1;
                    tL_message2.attachPath = this.R3;
                    s67 s67Var3 = new s67(this.R, tL_message2, false, true);
                    s67 s67Var4 = this.I3;
                    if (s67Var4 != null && !s67Var4.p) {
                        s67Var3.C = s67Var4;
                    }
                    s67Var3.W2 = Boolean.TRUE;
                    s67Var3.n0(null);
                    s67Var3.w1 = true;
                    s67Var3.B0 = true;
                    arrayList3.add(s67Var3);
                } else if (z12) {
                    TLRPC.TL_message tL_message3 = new TLRPC.TL_message();
                    tL_message3.id = 0;
                    tL_message3.out = true;
                    tL_message3.peer_id = ye7.t1(this.R).z1(this.F3);
                    tL_message3.from_id = ye7.t1(this.R).z1(aec.h(this.R).e());
                    ty1 ty1Var3 = this.F0;
                    CharSequence[] charSequenceArr = {new SpannableStringBuilder(ty1Var3 == null ? "" : ty1Var3.getTextToUse())};
                    s67.d(charSequenceArr[0], true);
                    tL_message3.entities.addAll(iu6.d0(this.R).Y(charSequenceArr, true, true));
                    tL_message3.message = charSequenceArr[0].toString();
                    s67 s67Var5 = this.I3;
                    if (s67Var5 != null && !s67Var5.p) {
                        TLRPC.TL_messageReplyHeader tL_messageReplyHeader = new TLRPC.TL_messageReplyHeader();
                        s67 s67Var6 = this.J3;
                        if (s67Var6 != null) {
                            tL_messageReplyHeader.flags |= 2;
                            tL_messageReplyHeader.reply_to_top_id = s67Var6.e1();
                        }
                        tL_messageReplyHeader.flags |= 16;
                        tL_messageReplyHeader.reply_to_msg_id = this.I3.e1();
                        tL_message3.reply_to = tL_messageReplyHeader;
                    }
                    if (this.M3 != null) {
                        TLRPC.TL_messageMediaWebPage tL_messageMediaWebPage = new TLRPC.TL_messageMediaWebPage();
                        tL_messageMediaWebPage.webpage = this.M3;
                        if (zv1Var != null && (w67Var2 = zv1Var.x5) != null && w67Var2.o) {
                            boolean z13 = w67Var2.q;
                            tL_messageMediaWebPage.force_small_media = z13;
                            tL_messageMediaWebPage.force_large_media = !z13;
                            tL_message3.invert_media = w67Var2.r;
                        }
                        tL_message3.media = tL_messageMediaWebPage;
                    }
                    s67 s67Var7 = new s67(this.R, tL_message3, false, false);
                    s67 s67Var8 = this.I3;
                    if (s67Var8 != null && !s67Var8.p) {
                        s67Var7.C = s67Var8;
                    }
                    s67Var7.B0 = true;
                    s67Var7.W2 = Boolean.TRUE;
                    s67Var7.D = 0;
                    s67Var7.n0(null);
                    s67Var7.w1 = true;
                    arrayList3.add(s67Var7);
                } else if (zv1Var != null && (rVar = zv1Var.q3) != null && rVar.getTextureView() != null) {
                    r87 r87Var2 = this.M0;
                    TextureView textureView = zv1Var.q3.getTextureView();
                    r87Var2.getClass();
                    if (textureView != null) {
                        r87Var2.l0 = new RectF();
                        int[] iArr2 = new int[2];
                        textureView.getLocationOnScreen(iArr2);
                        r87Var2.l0.set(iArr2[0], iArr2[1], textureView.getWidth() + r14, textureView.getHeight() + iArr2[1]);
                    }
                    z = true;
                    this.M0.r(arrayList3);
                    if (z12 && this.Q3 == null) {
                        r87 r87Var3 = this.M0;
                        ty1 ty1Var4 = this.F0;
                        c cVar = new c(this, (byte) 26);
                        lx1 lx1Var = new lx1(this, b);
                        r87Var3.S = ty1Var4;
                        r87Var3.U = cVar;
                        r87Var3.V = lx1Var;
                    }
                    s = this.M0.s(cy1Var, true, new v6(b3, this, z12));
                    if (s != null && this.y6 != null && z12 && this.Q3 == null && gd.b(this.R, l()) != null) {
                        ed edVar = this.y6;
                        s.h0 = edVar;
                        arrayList2 = edVar.Q;
                        if (!arrayList2.contains(s)) {
                            arrayList2.add(s);
                        }
                        s.invalidate();
                        this.M0.setOnDismissListener(new dg(this, this.y6, s, b2));
                    }
                    if ((!z12 || z) && this.F3 >= 0) {
                        this.M0.a(zv1Var);
                        this.M0.p(this.w7);
                    }
                    bw5 G = bw5.G(this, wqbVar, cy1Var);
                    if (zv1Var == null && !zv1Var.x() && !this.k6 && l() != 0 && gd.b(this.R, l()) != null) {
                        G.a(0, f1(), nd6.M0(2131755004, null), null, brb.F8, brb.E8, new ix1(this, (byte) 15));
                        z2 = true;
                        bw5Var = G;
                    } else if (E()) {
                        bw5Var = G;
                        z2 = false;
                    } else {
                        G.a(0, f1(), nd6.M0(2131754948, null), null, brb.F8, brb.E8, new ix1(this, (byte) 11));
                        bw5Var = G;
                        z2 = true;
                    }
                    z3 = zv1Var == null && nec.D(zv1Var.i());
                    z4 = zv1Var == null && zv1Var.M4();
                    if (!z3 || (this.H0 > 0 && !c())) {
                        b3 = 0;
                    }
                    if (z2 && (z4 || b3 != 0 || (zv1Var != null && this.O3 != null && de2.p0(zv1Var.e)))) {
                        bw5Var.j();
                    }
                    if (z4) {
                        bw5Var.b(R.drawable.msg_calendar2, nd6.M0(z3 ? 2131745210 : 2131745555, null), new ix1(this, (byte) 12), false);
                        if (!z3 && this.F3 > 0) {
                            bw5Var.b(R.drawable.msg_online, nd6.M0(2131745282, null), new ix1(this, (byte) 13), false);
                            this.c = bw5Var.z();
                        }
                    }
                    if (zv1Var == null && this.O3 != null && de2.p0(zv1Var.e)) {
                        str = null;
                        bw5Var.b(R.drawable.input_suggest_paid_24, nd6.M0(2131746766, null), new ix1(this, (byte) 14), false);
                    } else {
                        str = null;
                    }
                    if (b3 != 0) {
                        bw5Var.b(R.drawable.input_notify_off, nd6.M0(2131745279, str), new vw1(this, z12, (byte) 3), false);
                    }
                    bw5Var.Z();
                    if (this.c != null) {
                        TLRPC.User i2 = zv1Var == null ? null : zv1Var.i();
                        if (i2 != null && !i2.bot) {
                            TLRPC.UserStatus userStatus2 = i2.status;
                            if (!(userStatus2 instanceof TLRPC.TL_userStatusEmpty) && !(userStatus2 instanceof TLRPC.TL_userStatusOnline) && !(userStatus2 instanceof TLRPC.TL_userStatusRecently) && !(userStatus2 instanceof TLRPC.TL_userStatusLastMonth) && !(userStatus2 instanceof TLRPC.TL_userStatusLastWeek)) {
                                this.c.setVisibility(0);
                            }
                        }
                        this.c.setVisibility(8);
                    }
                    this.M0.q(bw5Var);
                    this.M0.show();
                    view.performHapticFeedback(3, 2);
                    return false;
                }
                z = false;
                this.M0.r(arrayList3);
                if (z12) {
                    r87 r87Var32 = this.M0;
                    ty1 ty1Var42 = this.F0;
                    c cVar2 = new c(this, (byte) 26);
                    lx1 lx1Var2 = new lx1(this, b);
                    r87Var32.S = ty1Var42;
                    r87Var32.U = cVar2;
                    r87Var32.V = lx1Var2;
                }
                s = this.M0.s(cy1Var, true, new v6(b3, this, z12));
                if (s != null) {
                    ed edVar2 = this.y6;
                    s.h0 = edVar2;
                    arrayList2 = edVar2.Q;
                    if (!arrayList2.contains(s)) {
                    }
                    s.invalidate();
                    this.M0.setOnDismissListener(new dg(this, this.y6, s, b2));
                }
                if (!z12) {
                }
                this.M0.a(zv1Var);
                this.M0.p(this.w7);
                bw5 G2 = bw5.G(this, wqbVar, cy1Var);
                if (zv1Var == null) {
                }
                if (E()) {
                }
                if (zv1Var == null) {
                }
                if (zv1Var == null) {
                }
                if (!z3) {
                }
                b3 = 0;
                if (z2) {
                    bw5Var.j();
                }
                if (z4) {
                }
                if (zv1Var == null) {
                }
                str = null;
                if (b3 != 0) {
                }
                bw5Var.Z();
                if (this.c != null) {
                }
                this.M0.q(bw5Var);
                this.M0.show();
                view.performHapticFeedback(3, 2);
                return false;
            }
        }
        return false;
    }

    /* JADX WARN: Code restructure failed: missing block: B:17:0x0030, code lost:
    
        if (S0() != false) goto L20;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void m2(boolean z) {
        zv1 zv1Var;
        io3 io3Var = this.j1;
        boolean z2 = true;
        boolean z3 = io3Var != null && io3Var.q();
        if (!z3 && ((this.s2 || z) && (zv1Var = this.E3) != null && !zv1Var.x() && this.O2 == null)) {
            ye7.t1(this.R);
            boolean z4 = f21.a;
        }
        z2 = false;
        if (this.v6 == z2) {
            return;
        }
        this.v6 = z2;
        ImageView imageView = this.j2;
        imageView.setVisibility(0);
        imageView.animate().alpha(z2 ? 1.0f : 0.0f).scaleX(z2 ? 1.0f : z3 ? 0.85f : 0.6f).scaleY(z2 ? 1.0f : z3 ? 0.85f : 0.6f).setInterpolator(r53.h).setDuration((z3 || this.w6) ? 150L : 420L).withEndAction(new vw1(this, z2, (byte) 2)).start();
    }

    public final ValueAnimator n(float f) {
        ValueAnimator ofFloat = ValueAnimator.ofFloat(this.y2.a, f);
        ofFloat.addUpdateListener(new tw1(this, (byte) 6));
        return ofFloat;
    }

    public final void n0() {
        RecordCircle recordCircle;
        if (this.u3 || ((recordCircle = this.C2) != null && ChatActivityEnterView.this.j5)) {
            this.u3 = false;
            this.X1 = 0L;
            this.D1 = true;
            try {
                H2(2, true);
                this.D1 = false;
                hm.d3(new ix1(this, (byte) 18), 120L);
            } catch (Throwable th) {
                this.D1 = false;
                throw th;
            }
        }
    }

    public final void n1() {
        int height = this.b2.getHeight();
        if (!this.o3) {
            height -= this.p3;
        }
        xz1 xz1Var = this.O3;
        if (xz1Var != null) {
            xz1Var.C1(height);
        }
        if (this.v2 != null) {
            int currentActionBarHeight = org.telegram.ui.ActionBar.a.getCurrentActionBarHeight() + hm.L(72.0f);
            boolean z = this.W3;
            fn0 fn0Var = this.T7;
            if (height < currentActionBarHeight) {
                if (z) {
                    this.W3 = false;
                    if (this.V3) {
                        fn0Var.a(false, false);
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
                fn0Var.a(true, false);
            }
        }
    }

    public final boolean n2() {
        ImageView imageView;
        if (this.O != null || (imageView = this.l2) == null || imageView.getVisibility() != 0 || ye7.f1().getInt("channelsuggesthint2", 0) >= 2) {
            return false;
        }
        ei5 ei5Var = new ei5(getContext(), 3);
        this.O = ei5Var;
        ei5Var.r(13.0f);
        setHintGlass(this.O);
        this.O.q(true);
        this.O.u(nd6.a0(null, null, 2131744043, up4.i(this.R, this.F3)));
        this.O.setPadding(hm.L(12.0f), 0, hm.L(12.0f), 0);
        this.O.p(1.0f, -((getWidth() - hm.L(12.0f)) - ((this.l2.getMeasuredWidth() / 2.0f) + (this.l2.getX() + (this.e2.getX() + this.n2.getX())))));
        addView(this.O, dve.d(-1, 200.0f, 48, 0.0f, -192.0f, 0.0f, 0.0f));
        ei5 ei5Var2 = this.O;
        ei5Var2.r0 = new ix1(this, (byte) 3);
        ei5Var2.d = 8000L;
        ei5Var2.w();
        ye7.f1().edit().putInt("channelsuggesthint2", ye7.f1().getInt("channelsuggesthint2", 0) + 1).apply();
        return true;
    }

    public final ValueAnimator o(boolean z) {
        final float alpha = getSendButtonInternal().getAlpha();
        final float f = z ? 1.0f : 0.0f;
        final float scaleX = getSendButtonInternal().getScaleX();
        final float f2 = z ? 1.0f : 0.1f;
        final float scaleY = getSendButtonInternal().getScaleY();
        final float f3 = z ? 1.0f : 0.1f;
        if (z && alpha < 0.25f && (getSendButtonInternal() instanceof a02) && SystemClock.uptimeMillis() > this.H1) {
            a02 a02Var = (a02) getSendButtonInternal();
            a02Var.q0.e(true, 0.0f);
            a02Var.invalidate();
        }
        ValueAnimator ofFloat = ValueAnimator.ofFloat(0.0f, 1.0f);
        ofFloat.addUpdateListener(new ValueAnimator.AnimatorUpdateListener() { // from class: kx1
            @Override // android.animation.ValueAnimator.AnimatorUpdateListener
            public final void onAnimationUpdate(ValueAnimator valueAnimator) {
                int i = ChatActivityEnterView.f8;
                float floatValue = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                ChatActivityEnterView chatActivityEnterView = ChatActivityEnterView.this;
                chatActivityEnterView.getSendButtonInternal().setAlpha(hm.R1(alpha, f, floatValue));
                chatActivityEnterView.getSendButtonInternal().setScaleX(hm.R1(scaleX, f2, floatValue));
                chatActivityEnterView.getSendButtonInternal().setScaleY(hm.R1(scaleY, f3, floatValue));
            }
        });
        return ofFloat;
    }

    public final void o0() {
        ty1 ty1Var;
        j0();
        io3 io3Var = this.j1;
        if (io3Var != null && io3Var.p0 && io3Var.r == 1) {
            io3Var.w();
        }
        ty1 ty1Var2 = this.F0;
        if (ty1Var2 != null && ty1Var2.length() > 0) {
            rx1 rx1Var = this.N4;
            rx1Var.getClass();
            ChatActivityEnterView chatActivityEnterView = rx1Var.b;
            chatActivityEnterView.h = 1.0f;
            chatActivityEnterView.B2();
            float f = this.B0 ? 0.5f : 1.0f;
            rx1 rx1Var2 = this.P4;
            rx1Var2.getClass();
            ChatActivityEnterView chatActivityEnterView2 = rx1Var2.b;
            chatActivityEnterView2.n = f;
            chatActivityEnterView2.B2();
        }
        this.X6 = this.u3 && (ty1Var = this.F0) != null && ty1Var.length() > 0;
        try {
            n0();
            this.X6 = false;
            ux1 ux1Var = this.R0;
            if (ux1Var != null) {
                ux1Var.invalidate();
            }
        } catch (Throwable th) {
            this.X6 = false;
            throw th;
        }
    }

    public final void o1() {
        ye7.f1().edit().putInt("aihintshown", 3).apply();
        ye7.t1(this.R).R1().b();
        zv1 zv1Var = this.E3;
        long a = zv1Var != null ? zv1Var.a() : this.F3;
        if (!this.s2) {
            ty1 ty1Var = this.F0;
            if (ty1Var == null) {
                return;
            }
            p1(ty1Var.getText(), new lx1(this, (byte) 2));
            return;
        }
        if (this.t2 != null) {
            b1 b1Var = new b1(getContext(), this.K4);
            b1Var.p1(this.t2);
            b1Var.f2 = new lx1(this, (byte) 1);
            mx1 mx1Var = new mx1(this, a, (byte) 0);
            b1Var.g2 = a;
            b1Var.j2 = mx1Var;
            b1Var.show();
        }
    }

    public final void o2() {
        p2(true, false);
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void onAttachedToWindow() {
        super.onAttachedToWindow();
        K();
    }

    @Override // android.view.View
    public final void onConfigurationChanged(Configuration configuration) {
        super.onConfigurationChanged(configuration);
        jy1 jy1Var = this.r0;
        if (jy1Var != null) {
            jy1Var.e = false;
            jy1Var.dismiss();
        }
    }

    @Override // android.view.View
    public final void onDraw(Canvas canvas) {
        x0(canvas, true);
    }

    @Override // android.view.ViewGroup
    public boolean onInterceptTouchEvent(MotionEvent motionEvent) {
        View X;
        if (this.u3) {
            getParent().requestDisallowInterceptTouchEvent(true);
        }
        if (motionEvent.getAction() == 0 && (X = hm.X(this, motionEvent.getX(), motionEvent.getY())) != this.M && X != this.N) {
            M0();
        }
        return super.onInterceptTouchEvent(motionEvent);
    }

    @Override // android.widget.FrameLayout, android.view.ViewGroup, android.view.View
    public final void onLayout(boolean z, int i, int i2, int i3, int i4) {
        ry1 ry1Var;
        super.onLayout(z, i, i2, i3, i4);
        if (this.G7 == -1 || (ry1Var = this.n0) == null) {
            return;
        }
        v66 v66Var = (v66) ry1Var.c.getLayoutManager();
        if (v66Var != null) {
            v66Var.g1(this.G7, this.H7);
        }
        this.G7 = -1;
    }

    @Override // android.widget.FrameLayout, android.view.View
    public final void onMeasure(int i, int i2) {
        sx1 sx1Var = this.o2;
        int measuredHeight = sx1Var.getMeasuredHeight();
        eq0 eq0Var = this.m0;
        ImageView imageView = this.S0;
        ux1 ux1Var = this.R0;
        int i3 = 0;
        if (eq0Var == null || eq0Var.getTag() == null) {
            vaa vaaVar = this.q0;
            if (vaaVar == null || vaaVar.getVisibility() != 0) {
                ((ViewGroup.MarginLayoutParams) ux1Var.getLayoutParams()).leftMargin = hm.L(3.0f);
                if (imageView != null) {
                    ((ViewGroup.MarginLayoutParams) imageView.getLayoutParams()).leftMargin = hm.L(3.0f);
                }
                ty1 ty1Var = this.F0;
                if (ty1Var != null) {
                    ((ViewGroup.MarginLayoutParams) ty1Var.getLayoutParams()).leftMargin = hm.L(50.0f);
                }
                rm9 rm9Var = this.r2;
                if (rm9Var != null) {
                    ((ViewGroup.MarginLayoutParams) rm9Var.getLayoutParams()).leftMargin = hm.L(50.0f);
                }
            } else {
                int i4 = this.q0.getLayoutParams().width;
                this.q0.measure(View.MeasureSpec.makeMeasureSpec(i4, TLObject.FLAG_30), View.MeasureSpec.makeMeasureSpec(this.q0.getLayoutParams().height, TLObject.FLAG_30));
                ((ViewGroup.MarginLayoutParams) ux1Var.getLayoutParams()).leftMargin = hm.L(7.0f) + i4;
                if (imageView != null) {
                    ((ViewGroup.MarginLayoutParams) imageView.getLayoutParams()).leftMargin = hm.L(7.0f) + i4;
                }
                ty1 ty1Var2 = this.F0;
                if (ty1Var2 != null) {
                    ((ViewGroup.MarginLayoutParams) ty1Var2.getLayoutParams()).leftMargin = hm.L(54.0f) + i4;
                }
                rm9 rm9Var2 = this.r2;
                if (rm9Var2 != null) {
                    ((ViewGroup.MarginLayoutParams) rm9Var2.getLayoutParams()).leftMargin = hm.L(54.0f) + i4;
                }
            }
        } else {
            this.m0.measure(i, i2);
            ViewGroup.MarginLayoutParams marginLayoutParams = (ViewGroup.MarginLayoutParams) ux1Var.getLayoutParams();
            int L = hm.L(10.0f);
            eq0 eq0Var2 = this.m0;
            marginLayoutParams.leftMargin = L + (eq0Var2 == null ? 0 : eq0Var2.getMeasuredWidth());
            if (imageView != null) {
                ViewGroup.MarginLayoutParams marginLayoutParams2 = (ViewGroup.MarginLayoutParams) imageView.getLayoutParams();
                int L2 = hm.L(10.0f);
                eq0 eq0Var3 = this.m0;
                marginLayoutParams2.leftMargin = L2 + (eq0Var3 == null ? 0 : eq0Var3.getMeasuredWidth());
            }
            ty1 ty1Var3 = this.F0;
            if (ty1Var3 != null) {
                ViewGroup.MarginLayoutParams marginLayoutParams3 = (ViewGroup.MarginLayoutParams) ty1Var3.getLayoutParams();
                int L3 = hm.L(57.0f);
                eq0 eq0Var4 = this.m0;
                marginLayoutParams3.leftMargin = L3 + (eq0Var4 == null ? 0 : eq0Var4.getMeasuredWidth());
            }
            rm9 rm9Var3 = this.r2;
            if (rm9Var3 != null) {
                ViewGroup.MarginLayoutParams marginLayoutParams4 = (ViewGroup.MarginLayoutParams) rm9Var3.getLayoutParams();
                int L4 = hm.L(57.0f);
                eq0 eq0Var5 = this.m0;
                marginLayoutParams4.leftMargin = L4 + (eq0Var5 == null ? 0 : eq0Var5.getMeasuredWidth());
            }
        }
        if (S0() && !this.p7) {
            ((ViewGroup.MarginLayoutParams) this.j7.getLayoutParams()).leftMargin = hm.L(48.0f) + ((ViewGroup.MarginLayoutParams) ux1Var.getLayoutParams()).leftMargin;
            ty1 ty1Var4 = this.F0;
            if (ty1Var4 != null) {
                ((ViewGroup.MarginLayoutParams) ty1Var4.getLayoutParams()).leftMargin = hm.L(14.0f);
            }
            rm9 rm9Var4 = this.r2;
            if (rm9Var4 != null) {
                ((ViewGroup.MarginLayoutParams) rm9Var4.getLayoutParams()).leftMargin = hm.L(6.0f);
            }
        }
        y2();
        super.onMeasure(i, i2);
        dw1 dw1Var = this.l0;
        if (dw1Var != null) {
            eq0 eq0Var6 = this.m0;
            if (eq0Var6 != null) {
                dw1Var.setMeasuredButtonWidth(eq0Var6.getMeasuredWidth());
            }
            this.l0.getLayoutParams().height = getMeasuredHeight() - hm.L(2.0f);
            measureChild(this.l0, i, i2);
        }
        R();
        S();
        if (measuredHeight <= 0 || sx1Var.getMeasuredHeight() == measuredHeight) {
            return;
        }
        while (i3 < 2) {
            ImageView imageView2 = i3 == 0 ? this.i2 : this.j2;
            imageView2.setTranslationY((imageView2.getTranslationY() + sx1Var.getMeasuredHeight()) - measuredHeight);
            imageView2.animate().translationY(0.0f).setInterpolator(r53.h).setDuration(420L).start();
            i3++;
        }
        ei5 ei5Var = this.N;
        if (ei5Var != null) {
            ei5Var.setTranslationY((ei5Var.getTranslationY() + sx1Var.getMeasuredHeight()) - measuredHeight);
            um8.t(this.N.animate().translationY(0.0f), r53.h, 420L);
        }
    }

    @Override // android.view.View
    public final void onSizeChanged(int i, int i2, int i3, int i4) {
        super.onSizeChanged(i, i2, i3, i4);
        if (i != i3 && this.o4) {
            b2(0, false);
            this.V0.r(false);
            c2(false, false, false, true);
        }
        sjc sjcVar = this.g1;
        if (sjcVar != null) {
            ArrayList arrayList = sjcVar.w;
            if (sjcVar.O.isEmpty()) {
                for (int i5 = 0; i5 < arrayList.size(); i5++) {
                    Bitmap bitmap = (Bitmap) arrayList.get(i5);
                    if (bitmap != null) {
                        bitmap.recycle();
                    }
                }
            }
            arrayList.clear();
            pjc pjcVar = sjcVar.x;
            if (pjcVar != null) {
                pjcVar.cancel(true);
                sjcVar.x = null;
            }
            sjcVar.invalidate();
        }
    }

    public final void p() {
        float min;
        t49 t49Var = this.h1;
        if (t49Var == null || t49Var.getAnimatedDrawable() != this.D5) {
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
            float L = hm.L(12.0f);
            this.h1.setPivotX(r5.getWidth() / 2.0f);
            this.h1.setPivotY((r5.getHeight() / 2.0f) + L);
            this.h1.setRotation(f4);
            if (this.i1 != null) {
                double radians = Math.toRadians(f4);
                float L2 = L + hm.L(3.0f);
                m89 m89Var = this.i1;
                float sin = ((float) Math.sin(radians)) * L2;
                float cos = (1.0f - ((float) Math.cos(radians))) * L2;
                hya hyaVar = m89Var.I0;
                hyaVar.S = sin;
                hyaVar.T = cos;
                m89Var.invalidate();
            }
        }
    }

    public final void p0() {
        if (!this.k1 || this.N2 || this.u3) {
            return;
        }
        io3 io3Var = this.j1;
        if (io3Var == null || !io3Var.q()) {
            if ((this.A0 && !this.b8 && zle.a(getContext())) != this.l1) {
                this.q1.run();
            }
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final void p1(CharSequence charSequence, rfc rfcVar) {
        if (this.F0 == null) {
            return;
        }
        zv1 zv1Var = this.E3;
        long a = zv1Var != null ? zv1Var.a() : this.F3;
        Object[] objArr = 0;
        Object[] objArr2 = 0;
        byte b = 1;
        boolean z = gd.b(this.R, l()) != null;
        b1 b1Var = new b1(getContext(), this.K4);
        b1Var.I0 = new nx1(this, z, objArr2 == true ? 1 : 0);
        b1Var.q1(charSequence);
        b1Var.T2 = new ix1(this, (byte) 24);
        b1Var.e2 = new ox1((Object) this, (Object) rfcVar, (byte) (objArr == true ? 1 : 0));
        b1Var.o1(a, this.O2 != null, new mx1(this, a, b));
        b1Var.show();
    }

    public final void p2(boolean z, boolean z2) {
        if (this.v2 == null || this.U3 || getVisibility() != 0) {
            sx1 sx1Var = this.f1;
            if ((sx1Var == null || sx1Var.getVisibility() != 0) && !this.w3 && this.K3 == null && this.I3 == null) {
                q1();
                return;
            }
            return;
        }
        sx1 sx1Var2 = this.f1;
        boolean z3 = (sx1Var2 == null || sx1Var2.getVisibility() != 0) && !this.w3 && this.K3 == null && (this.c3 == null || this.O2 != null);
        if (!z2 && z && z3 && !this.o3 && !V0()) {
            q1();
            ix1 ix1Var = this.W;
            if (ix1Var != null) {
                hm.r(ix1Var);
            }
            ix1 ix1Var2 = new ix1(this, (byte) 19);
            this.W = ix1Var2;
            hm.d3(ix1Var2, 200L);
            return;
        }
        this.V3 = true;
        this.U3 = true;
        if (this.W3) {
            this.T7.a(true, z);
            if (z3) {
                ty1 ty1Var = this.F0;
                if (ty1Var != null) {
                    ty1Var.requestFocus();
                }
                q1();
            }
        }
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
            ofFloat.addUpdateListener(new tw1(this, (byte) 8));
            this.V6.setDuration(220L);
            this.V6.setInterpolator(r53.g);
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

    public void q1() {
        if ((K0() && z()) || org.telegram.ui.ActionBar.e.hasSheets(this.E3)) {
            return;
        }
        xz1 xz1Var = this.O3;
        if (xz1Var != null) {
            xz1Var.W0();
        }
        ty1 ty1Var = this.F0;
        if (ty1Var == null || hm.E3(ty1Var)) {
            return;
        }
        this.F0.clearFocus();
        this.F0.requestFocus();
    }

    public final void q2() {
        AnimatorSet animatorSet = new AnimatorSet();
        try {
            performHapticFeedback(3, 2);
        } catch (Exception unused) {
        }
        ObjectAnimator ofFloat = ObjectAnimator.ofFloat(this, "lockAnimatedTranslation", this.Y4);
        ofFloat.setStartDelay(100L);
        ofFloat.setDuration(350L);
        ObjectAnimator ofFloat2 = ObjectAnimator.ofFloat(this, "snapAnimationProgress", 1.0f);
        ofFloat2.setInterpolator(r53.h);
        ofFloat2.setDuration(250L);
        boolean z = rha.a;
        SharedPreferences.Editor edit = ye7.f1().edit();
        edit.putInt("lockRecordAudioVideoHint", 3);
        edit.apply();
        animatorSet.playTogether(ofFloat2, ofFloat, ObjectAnimator.ofFloat(this, "slideToCancelProgress", 1.0f).setDuration(200L), ObjectAnimator.ofFloat(this.Z1, "cancelToProgress", 1.0f));
        animatorSet.start();
        U2();
    }

    public final void r(boolean z) {
        q49 q49Var;
        boolean z2 = (this.d1 || this.i1 == null) ? false : true;
        this.Z5 = z2;
        boolean z3 = this.J1;
        kd kdVar = this.W1;
        if (z3 == z2) {
            if (!z2) {
                return;
            }
            if (this.S1 != null) {
                e2(false, false);
                X1(z);
                hm.r(kdVar);
                hm.d3(kdVar, 700L);
                return;
            }
        }
        this.J1 = z2;
        this.i1.setNewStyle(z2);
        FrameLayout.LayoutParams layoutParams = (FrameLayout.LayoutParams) this.i1.getLayoutParams();
        layoutParams.height = hm.L(32.0f);
        layoutParams.gravity = z2 ? 83 : 19;
        layoutParams.bottomMargin = z2 ? hm.L(6.0f) : 0;
        layoutParams.leftMargin = hm.L(z2 ? 45.0f : 44.0f);
        layoutParams.rightMargin = hm.L(z2 ? 5.0f : 4.0f);
        this.i1.setLayoutParams(layoutParams);
        sjc sjcVar = this.g1;
        if (sjcVar != null) {
            FrameLayout.LayoutParams layoutParams2 = (FrameLayout.LayoutParams) sjcVar.getLayoutParams();
            layoutParams2.leftMargin = hm.L(z2 ? 45.0f : 56.0f);
            layoutParams2.rightMargin = hm.L(z2 ? 5.0f : 8.0f);
            this.g1.setLayoutParams(layoutParams2);
        }
        t49 t49Var = this.h1;
        if (t49Var != null) {
            FrameLayout.LayoutParams layoutParams3 = (FrameLayout.LayoutParams) t49Var.getLayoutParams();
            layoutParams3.gravity = z2 ? 83 : 51;
            this.h1.setLayoutParams(layoutParams3);
            if (z2) {
                if (this.D5 == null) {
                    q49 q49Var2 = new q49(R.raw.chat_audio_record_delete_outline, hm.L(28.0f), hm.L(28.0f), false, null);
                    this.D5 = q49Var2;
                    q49Var2.E(true);
                }
                q49Var = this.D5;
            } else {
                q49Var = this.E5;
            }
            if (q49Var != null && this.h1.getAnimatedDrawable() != q49Var) {
                this.h1.setAnimation(q49Var);
                q49Var.p0 = q49Var != this.D5;
                I2();
                this.h1.setProgress(0.0f);
            }
        }
        this.f1.setClipChildren(!z2);
        FrameLayout.LayoutParams layoutParams4 = (FrameLayout.LayoutParams) this.f1.getLayoutParams();
        layoutParams4.height = z2 ? -2 : hm.L(44.0f);
        this.f1.setLayoutParams(layoutParams4);
        this.f1.setMinimumHeight(z2 ? hm.L(44.0f) : 0);
        if (!z2) {
            X1(false);
            this.i1.setNewStyleDelegate(null);
            frc frcVar = this.S1;
            if (frcVar != null) {
                this.f1.removeView(frcVar);
                this.S1 = null;
                return;
            }
            return;
        }
        this.i1.setNewStyleDelegate(new gy1(this));
        if (this.S1 == null) {
            frc frcVar2 = new frc(getContext(), this.K4, new hy1(this));
            this.S1 = frcVar2;
            this.f1.addView(frcVar2, dve.d(-1, -2.0f, 80, 48.0f, 0.0f, 0.0f, 0.0f));
        }
        e2(false, false);
        X1(z);
        hm.r(kdVar);
        hm.d3(kdVar, 700L);
    }

    public final boolean r0() {
        io3 io3Var;
        ty1 ty1Var;
        if (this.c7) {
            return true;
        }
        if (!this.l1 || (io3Var = this.j1) == null || !io3Var.r() || this.u3) {
            return false;
        }
        return (!this.j1.s() || this.j1.r == 2) && (ty1Var = this.F0) != null && ty1Var.length() > 0;
    }

    public final void r1() {
        if (K0() && z()) {
            return;
        }
        zv1 zv1Var = this.E3;
        if (org.telegram.ui.ActionBar.e.hasSheets(zv1Var)) {
            return;
        }
        k2((hm.D || hm.E || (zv1Var != null && zv1Var.isInBubbleMode()) || this.Y2) ? 0 : 2, 0, true, true);
        xz1 xz1Var = this.O3;
        if (xz1Var != null) {
            xz1Var.W0();
        }
        ty1 ty1Var = this.F0;
        if (ty1Var != null) {
            ty1Var.requestFocus();
        }
        hm.E3(this.F0);
        if (this.Y2) {
            this.a3 = true;
            return;
        }
        if (hm.D || this.o3 || hm.E) {
            return;
        }
        if (zv1Var == null || !zv1Var.isInBubbleMode()) {
            this.Z3 = true;
            mz1 mz1Var = this.V0;
            if (mz1Var != null) {
                mz1Var.onTouchEvent(MotionEvent.obtain(SystemClock.uptimeMillis(), SystemClock.uptimeMillis(), 3, 0.0f, 0.0f, 0));
            }
            ey1 ey1Var = this.g4;
            hm.r(ey1Var);
            hm.d3(ey1Var, 100L);
        }
    }

    public final boolean r2() {
        zv1 zv1Var = this.E3;
        TLRPC.EncryptedChat encryptedChat = zv1Var != null ? zv1Var.h : null;
        return encryptedChat == null || hm.W0(encryptedChat.layer) >= 101;
    }

    public final void s(float f) {
        float i = Utilities.i((f - 0.1f) / 0.9f, 1.0f, 0.0f);
        this.n = Z2(0.12f, 0.6f, f) * (this.B0 ? 0.5f : 1.0f);
        float i2 = Utilities.i(i, 1.0f, 0.0f) - 1.0f;
        this.h = hm.R1(0.55f, 1.0f, b10.x(i2, 1.1f, i2, (2.1f * i2 * i2 * i2) + 1.0f));
        B2();
        this.R0.setRotation((1.0f - r53.h.getInterpolation(i)) * (-20.0f));
    }

    public final boolean s0() {
        io3 io3Var;
        return this.l1 && (io3Var = this.j1) != null && io3Var.r();
    }

    /* JADX WARN: Removed duplicated region for block: B:24:0x0067  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void s1() {
        zv1 zv1Var;
        Editable editable;
        qj9 qj9Var;
        CharSequence[] charSequenceArr;
        ArrayList Y;
        if (this.F0 == null || (zv1Var = this.E3) == null) {
            return;
        }
        ye7.t1(this.R);
        boolean z = f21.a;
        TL_iv.RichMessage richMessage = this.t2;
        if (richMessage != null) {
            qj9Var = new qj9(richMessage);
        } else {
            Editable text = this.F0.getText();
            if (!TextUtils.isEmpty(text) && TextUtils.indexOf((CharSequence) text, '`') >= 0) {
                try {
                    charSequenceArr = new CharSequence[]{new SpannableStringBuilder(text)};
                    Y = iu6.d0(this.R).Y(charSequenceArr, true, true);
                } catch (Exception e) {
                    fd4.g(e, true);
                }
                if (Y != null && !Y.isEmpty()) {
                    editable = new SpannableStringBuilder(charSequenceArr[0]);
                    s67.b(editable, Y, false, false, false, false, 0);
                    qj9 qj9Var2 = new qj9(editable);
                    if (editable == text) {
                        int selectionStart = this.F0.getSelectionStart();
                        int selectionEnd = this.F0.getSelectionEnd();
                        if (selectionStart < 0) {
                            selectionStart = this.F0.length();
                        }
                        if (selectionEnd < 0) {
                            selectionEnd = selectionStart;
                        }
                        qj9Var2.c = selectionStart;
                        qj9Var2.d = selectionEnd;
                    }
                    qj9Var2.M = new ix1(this, (byte) 8);
                    qj9Var = qj9Var2;
                }
            }
            editable = text;
            qj9 qj9Var22 = new qj9(editable);
            if (editable == text) {
            }
            qj9Var22.M = new ix1(this, (byte) 8);
            qj9Var = qj9Var22;
        }
        qj9Var.setResourceProvider(this.K4);
        qj9Var.K = zv1Var;
        qj9Var.s = zv1Var.U;
        qj9Var.w = zv1Var.a0;
        qj9Var.L = new ix1(this, (byte) 9);
        zv1Var.presentFragment(qj9Var);
    }

    public final void s2() {
        if (this.F0 != null) {
            int L = hm.L(1.5f + ((!S0() || this.p7) ? 0 : 38));
            FrameLayout.LayoutParams layoutParams = (FrameLayout.LayoutParams) this.F0.getLayoutParams();
            if (layoutParams.bottomMargin != L) {
                layoutParams.bottomMargin = L;
                this.F0.setLayoutParams(layoutParams);
            }
            rm9 rm9Var = this.r2;
            if (rm9Var != null) {
                FrameLayout.LayoutParams layoutParams2 = (FrameLayout.LayoutParams) rm9Var.getLayoutParams();
                if (layoutParams2.bottomMargin != L) {
                    layoutParams2.bottomMargin = L;
                    this.r2.setLayoutParams(layoutParams2);
                }
            }
        }
    }

    public void setAdjustPanLayoutHelper(hb hbVar) {
        this.V = hbVar;
    }

    public void setAnimatedTop(int i) {
        this.I2 = i;
    }

    public void setBotInfo(zj6 zj6Var) {
        K1(zj6Var, true);
    }

    public void setBotWebViewButtonOffsetX(float f) {
        this.R0.setTranslationX(f);
        if (this.F0 != null) {
            this.H = f;
            F2();
        }
        this.g2.setTranslationX(this.E + this.y + f);
        this.c1.setTranslationX(f);
        wx1 wx1Var = this.m2;
        if (wx1Var != null) {
            wx1Var.setTranslationX(f);
        }
    }

    public void setButtons(s67 s67Var) {
        M1(s67Var, true, true);
    }

    public void setCaption(String str) {
        ty1 ty1Var = this.F0;
        if (ty1Var != null) {
            ty1Var.setCaption(str);
            P(true);
        }
    }

    public void setChatInfo(TLRPC.ChatFull chatFull) {
        this.S2 = chatFull;
        mz1 mz1Var = this.V0;
        if (mz1Var != null) {
            mz1Var.setChatInfo(chatFull);
        }
        b02 b02Var = this.G0;
        if (b02Var != null) {
            b02Var.b = chatFull != null && chatFull.boosts_unrestrict > 0;
            b02Var.invalidate();
        }
        if (de2.i0(chatFull)) {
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

    public void setDelegate(xz1 xz1Var) {
        this.O3 = xz1Var;
    }

    public void setEditingBusinessLink(TL_account.TL_businessChatLink tL_businessChatLink) {
        String str;
        this.Q2 = tL_businessChatLink;
        C2(false);
        if (this.Q2 != null) {
            Z(true);
            this.u2.setOnClickListener(new sw1(this, (byte) 6));
            this.u2.setContentDescription(nd6.M0(2131751287, null));
            this.u2.setVisibility(0);
            this.u2.setScaleX(0.1f);
            this.u2.setScaleY(0.1f);
            this.u2.setAlpha(0.0f);
            this.u2.animate().alpha(1.0f).scaleX(1.0f).scaleY(1.0f).setDuration(150L).setInterpolator(r53.f).start();
            this.d0 = ye7.t1(this.S.a).u1();
            ty1 ty1Var = this.F0;
            TextPaint paint = ty1Var != null ? ty1Var.getPaint() : null;
            if (paint == null) {
                paint = new TextPaint();
                paint.setTextSize(hm.L(18.0f));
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
            I1(false, false, false);
            getSendButtonInternal().setVisibility(8);
            setSlowModeButtonVisible(false);
            this.Q0.setVisibility(8);
            this.a1.setVisibility(8);
            qrb qrbVar = this.e2;
            if (qrbVar != null) {
                qrbVar.setVisibility(8);
            }
            wx1 wx1Var = this.g2;
            if (wx1Var != null) {
                this.k2 = 0.0f;
                wx1Var.setAlpha(0.0f);
                wx1Var.setScaleX(0.5f);
                wx1Var.setScaleY(0.5f);
            }
            this.p2.setVisibility(8);
            dy1 dy1Var = this.y2;
            if (dy1Var != null) {
                dy1Var.setVisibility(8);
            }
        }
    }

    public void setEffectId(long j) {
        this.w7 = j;
        cy1 cy1Var = this.K0;
        if (cy1Var != null) {
            cy1Var.setEffect(j);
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
            ow1 ow1Var = new ow1(this, (byte) 27);
            this.H2 = ow1Var;
            hm.d3(ow1Var, 600L);
            return;
        }
        ty1 ty1Var = this.F0;
        if (ty1Var == null || !ty1Var.isFocused()) {
            return;
        }
        if (!this.o3 || this.Y2) {
            this.F0.clearFocus();
        }
    }

    @Override // yhb
    public void setFieldText(CharSequence charSequence) {
        S1(charSequence, false);
    }

    public void setInAppInsetsController(z5d z5dVar) {
        this.Q7 = z5dVar;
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
            onLongClickListener = new qw1(this, (byte) 1);
        }
        this.K0.setOnLongClickListener(onLongClickListener);
    }

    public void setOverrideHint(CharSequence charSequence) {
        Y1(charSequence, false);
    }

    public void setOverrideKeyboardAnimation(boolean z) {
        this.w = z;
    }

    public void setRichDraftPreview(TL_iv.RichMessage richMessage) {
        if (this.r2 == null) {
            return;
        }
        ye7.t1(this.R);
        boolean z = f21.a;
        this.t2 = richMessage;
        J2();
    }

    public void setRoundVideoUiFrameClockActive(boolean z) {
        if (this.Y1 != z) {
            this.Y1 = z;
            d02 d02Var = this.Z0;
            if (d02Var != null) {
                d02Var.setExternalFrameClock(z);
            }
            zz1 zz1Var = this.a2;
            if (zz1Var != null) {
                zz1Var.f = z;
                System.currentTimeMillis();
                zz1Var.h = -1L;
                zz1Var.invalidate();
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
        ty1 ty1Var = this.F0;
        if (ty1Var == null) {
            return;
        }
        ty1Var.setSelection(i, ty1Var.length());
    }

    public void setSideButtonsForAttach(u02 u02Var) {
        qrb qrbVar;
        u02 u02Var2 = this.R7;
        if (u02Var2 != u02Var) {
            if (u02Var2 != null) {
                u02Var2.e(0, false, true);
            }
            this.R7 = u02Var;
            wx1 wx1Var = this.g2;
            if (wx1Var == null || (qrbVar = this.e2) == null || qrbVar.getVisibility() == 0) {
                return;
            }
            boolean z = u02Var != null && T0();
            boolean z2 = (u02Var == null || z) ? false : true;
            if (u02Var != null) {
                u02Var.e(0, z && !S2(), true);
            }
            ViewPropertyAnimator viewPropertyAnimator = this.f2;
            if (viewPropertyAnimator != null) {
                viewPropertyAnimator.cancel();
            }
            ViewPropertyAnimator animate = wx1Var.animate();
            float f = z2 ? 1.0f : 0.0f;
            this.k2 = f;
            ViewPropertyAnimator duration = animate.alpha(f).scaleX(z2 ? 1.0f : 0.5f).scaleY(z2 ? 1.0f : 0.5f).setInterpolator(r53.h).setDuration(320L);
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
        if (measuredWidth > hm.L(140.0f)) {
            measuredWidth = hm.L(140.0f);
        }
        this.k5 = (int) ((1.0f - this.X4) * (-measuredWidth));
        long uptimeMillis = SystemClock.uptimeMillis();
        long j = this.I5;
        long j2 = uptimeMillis - j;
        if (j != 0 && j2 <= 120) {
            if (j2 > 0) {
                float f2 = this.K5;
                this.K5 = te4.A(1.0f, (float) Math.exp((-j2) / 20.0f), (((this.k5 - this.J5) * 1000.0f) / j2) - f2, f2);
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
        P2();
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
        ty1 ty1Var = this.F0;
        if (ty1Var != null) {
            ty1Var.setEnabled(z);
        }
    }

    public void setVoiceDraft(du6 du6Var) {
        File file;
        String str;
        if (du6Var != null) {
            boolean z = du6Var.g;
            this.P = z;
            l lVar = this.D2;
            if (lVar != null) {
                lVar.E.f(1, z, true);
            }
            xz1 xz1Var = this.O3;
            TL_stories.StoryItem E0 = xz1Var != null ? xz1Var.E0() : null;
            MediaController z2 = MediaController.z();
            int i = this.R;
            long j = this.F3;
            s67 s67Var = this.I3;
            s67 threadMessage = getThreadMessage();
            u7a u7aVar = null;
            int i2 = this.v3;
            zv1 zv1Var = this.E3;
            if (zv1Var != null) {
                u7aVar = zv1Var.X6();
            }
            long sendMonoForumPeerId = getSendMonoForumPeerId();
            e97 sendMessageSuggestionParams = getSendMessageSuggestionParams();
            aq3 aq3Var = z2.N1;
            if (z2.I1) {
                u30 u30Var = z2.G1;
                if (u30Var != null && u30Var.b() && z2.g1 != null && (file = z2.k1) != null && (str = du6Var.a) != null && str.equals(file.getAbsolutePath())) {
                    z2.h1 = i2;
                    z2.r1 = s67Var;
                    z2.s1 = threadMessage;
                    z2.t1 = E0;
                    z2.u1 = u7aVar;
                    z2.p1 = sendMonoForumPeerId;
                    z2.q1 = sendMessageSuggestionParams;
                    op7.f(z2.i1).k(op7.o2, new Object[0]);
                    op7.f(z2.i1).k(op7.r2, Integer.valueOf(z2.h1), z2.g1, z2.k1.getAbsolutePath(), Boolean.TRUE, Float.valueOf(du6Var.h), Float.valueOf(du6Var.i));
                    return;
                }
                if (!z2.a0()) {
                    return;
                }
            }
            z2.y0 = false;
            z2.b0(true);
            aq3Var.a(z2.M1);
            aq3Var.c(new dp6(z2, i2, du6Var, i, j, sendMonoForumPeerId, sendMessageSuggestionParams, threadMessage, s67Var, E0));
        }
    }

    public final void t(haa haaVar) {
        xz1 xz1Var = this.O3;
        if (xz1Var != null) {
            haaVar.H = xz1Var.E0();
            haaVar.J = this.O3.J();
        }
    }

    public final void t0() {
        float f;
        db2 G0;
        if (this.D2 != null) {
            if (k0() && this.u3) {
                RectF rectF = this.G4;
                if (!rectF.isEmpty() && this.D2.getHeight() > 0 && (G0 = G0()) != null) {
                    this.D2.getLocationInWindow(this.Z7);
                    G0.getLocationInWindow(this.a8);
                    f = Math.min(0.0f, (((G0.getInputBubbleTop() + r3[1]) - hm.L(8.0f)) - hm.L(18.0f)) - (rectF.centerY() + (((r4[1] - this.D2.getTranslationY()) + this.b6) + this.c6)));
                    if (Math.abs(f - this.Y7) < 0.5f || (f == 0.0f && this.Y7 != 0.0f)) {
                        this.Y7 = f;
                        this.D2.setTranslationY(this.b6 + this.c6 + f);
                    }
                    return;
                }
            }
            f = 0.0f;
            if (Math.abs(f - this.Y7) < 0.5f) {
            }
            this.Y7 = f;
            this.D2.setTranslationY(this.b6 + this.c6 + f);
        }
    }

    public final void t1(CharSequence charSequence, CharSequence charSequence2, String str) {
        zv1 zv1Var;
        if (this.F0 == null || (zv1Var = this.E3) == null) {
            return;
        }
        ye7.t1(this.R);
        boolean z = f21.a;
        qj9 qj9Var = new qj9(str);
        qj9Var.h = charSequence;
        qj9Var.n = charSequence2;
        qj9Var.setResourceProvider(this.K4);
        qj9Var.K = zv1Var;
        qj9Var.s = zv1Var.U;
        qj9Var.w = zv1Var.a0;
        qj9Var.M = new ow1(this, (byte) 17);
        qj9Var.L = new ow1(this, (byte) 18);
        zv1Var.presentFragment(qj9Var);
    }

    public final void t2() {
        sx1 sx1Var;
        TL_agent.settings settingsVar;
        if (this.F0 == null || (sx1Var = this.n2) == null) {
            return;
        }
        nc c = nc.c(this.R);
        long j = this.F3;
        if (j > 0 && c.f(j) && !c.e) {
            c.h();
        }
        int i = this.R;
        long j2 = this.F3;
        int i2 = uc.h;
        nc c2 = nc.c(i);
        boolean z = j2 > 0 && c2.f(j2) && (settingsVar = c2.d) != null && !TextUtils.isEmpty(settingsVar.active_provider);
        if (z && this.j7 == null) {
            uc ucVar = new uc(getContext(), this.R, this.E3, this.K4);
            this.j7 = ucVar;
            ucVar.setVisibility(8);
            sx1Var.addView(this.j7, dve.d(-1, 44.0f, 83, 52.0f, 0.0f, 0.0f, 0.0f));
        }
        uc ucVar2 = this.j7;
        if (ucVar2 != null) {
            if ((ucVar2.getVisibility() == 0) != z) {
                this.j7.setVisibility(z ? 0 : 8);
                dc dcVar = this.o7;
                if (z) {
                    f2(false);
                    m2(false);
                    getViewTreeObserver().addOnPreDrawListener(dcVar);
                } else {
                    getViewTreeObserver().removeOnPreDrawListener(dcVar);
                }
                D2(this.t7);
                requestLayout();
            }
        }
        s2();
    }

    public final void u(float f) {
        this.U1 = f;
        m89 m89Var = this.i1;
        if (m89Var != null) {
            m89Var.setNewContentAlpha(1.0f);
            this.i1.setAlpha(Math.max(0.0f, 1.0f - (1.8f * f)));
            float R1 = hm.R1(1.0f, 0.94f, f);
            this.i1.setPivotX(hm.L(17.0f));
            this.i1.setPivotY(r4.getHeight() / 2.0f);
            this.i1.setScaleX(R1);
            this.i1.setScaleY(R1);
            this.i1.setTranslationX((-hm.L(20.0f)) * f);
            this.i1.setVisibility(f >= 1.0f ? 4 : 0);
        }
        frc frcVar = this.S1;
        if (frcVar != null) {
            frcVar.setModeProgress(f);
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
        return (a6f.a() && ye7.f1().getBoolean("design_voice_live_field", true)) ? false : true;
    }

    public final void u1() {
        ow1 ow1Var = new ow1(this, (byte) 3);
        if (f2f.b(this.R, this.F3) || ye7.t1(this.R).T3.contains(Long.valueOf(this.F3))) {
            ow1Var.run();
            return;
        }
        jk.n(this.E3, ye7.t1(this.R).Y1(Long.valueOf(this.F3)), new vj1(this, ow1Var, (byte) 25), new ow1(this, (byte) 4));
    }

    public final void u2() {
        cy1 cy1Var = this.K0;
        if (cy1Var != null) {
            boolean z = gd.b(this.R, l()) != null;
            ed edVar = this.y6;
            if (edVar == null) {
                if (!z) {
                    return;
                }
                edVar = new ed(cy1Var);
                this.y6 = edVar;
                cy1Var.h0 = edVar;
                cy1Var.j0 = this;
            }
            if (edVar.b != z) {
                edVar.b = z;
                edVar.d();
            }
            if (z) {
                C0();
            }
        }
    }

    @Override // tqb
    public final void updateColors() {
        TextPaint textPaint;
        wqb wqbVar = this.K4;
        try {
            ty1 ty1Var = this.F0;
            if (ty1Var != null) {
                asb.l(ty1Var, 34, brb.Me, wqbVar);
                asb.v(this.F0, brb.Ne, wqbVar);
                asb.y(this.F0, brb.mg, wqbVar);
            }
            Paint paint = this.F2;
            if (paint != null) {
                paint.setColor(J0(brb.Sf));
            }
            b02 b02Var = this.G0;
            if (b02Var != null) {
                ((yoa) b02Var.c).setTextColor(J0(brb.Nl));
                b02Var.invalidate();
            }
            AnimatedArrowDrawable animatedArrowDrawable = this.u4;
            if (animatedArrowDrawable != null) {
                animatedArrowDrawable.a.setColor(J0(brb.Nl));
                animatedArrowDrawable.invalidateSelf();
            }
            cy1 cy1Var = this.K0;
            if (cy1Var != null && this.L0 != 0 && cy1Var.getBackground() != null) {
                int J0 = J0((this.H0 != Integer.MAX_VALUE || b1()) ? brb.Pe : brb.Nl);
                if (J0 != this.L0) {
                    this.L0 = J0;
                    brb.F1(cy1Var.getBackground(), Color.argb(24, Color.red(J0), Color.green(J0), Color.blue(J0)), true);
                }
            }
        } catch (Exception e) {
            fd4.g(e, true);
        }
        K();
        io3 io3Var = this.j1;
        if (io3Var != null) {
            io3Var.P();
        }
        I2();
        RecordCircle recordCircle = this.C2;
        if (recordCircle != null) {
            recordCircle.j();
        }
        zz1 zz1Var = this.a2;
        if (zz1Var != null) {
            zz1Var.f();
        }
        SlideTextView slideTextView = this.Z1;
        if (slideTextView != null) {
            slideTextView.b();
        }
        d02 d02Var = this.Z0;
        if (d02Var != null && (textPaint = d02Var.G) != null) {
            textPaint.setColor(d02Var.J.J0(brb.G6));
        }
        sjc sjcVar = this.g1;
        if (sjcVar != null) {
            sjcVar.e.setColor(brb.w0(null, brb.a7, false));
            sjcVar.M = 0;
            qjc qjcVar = sjcVar.Q;
            if (qjcVar != null) {
                qjcVar.b();
            }
        }
        NumberTextView numberTextView = this.c0;
        if (numberTextView != null && this.F0 != null) {
            if (this.e0 - this.d0 < 0) {
                numberTextView.setTextColor(J0(brb.p7));
            } else {
                numberTextView.setTextColor(J0(brb.y6));
            }
        }
        J0(brb.Tf);
        ry1 ry1Var = this.n0;
        if (ry1Var != null) {
            ry1Var.d.setColor(brb.w0(null, brb.zj, false));
            jm0 jm0Var = ry1Var.r;
            if (jm0Var != null) {
                jm0Var.updateColors();
            }
            ry1Var.invalidate();
        }
        jz1 jz1Var = this.w2;
        if (jz1Var != null) {
            jz1Var.d();
        }
        int J02 = this.b1 ? J0(brb.Nl) : -1;
        ay1 ay1Var = this.c1;
        if (ay1Var != null && (!this.C7 || J02 != this.A7)) {
            this.C7 = true;
            this.A7 = J02;
            ay1Var.setColorFilter(new PorterDuffColorFilter(J02, PorterDuff.Mode.SRC_IN));
        }
        int J03 = J0(brb.i6);
        if (this.D7 && J03 == this.B7) {
            return;
        }
        this.D7 = true;
        this.B7 = J03;
        ux1 ux1Var = this.R0;
        if (ux1Var != null) {
            ux1Var.setBackground(brb.f0(J03, 1, -1));
        }
        ImageView imageView = this.S0;
        if (imageView != null) {
            float L = hm.L(19.0f);
            int L2 = hm.L(1.0f);
            int L3 = hm.L(3.0f);
            imageView.setBackground(brb.W(L, J03, L2, L3, L2, L3));
        }
    }

    public boolean v() {
        return false;
    }

    public final boolean v0(TL_keyboard.KeyboardButtonProto keyboardButtonProto, s67 s67Var, s67 s67Var2, cr1 cr1Var) {
        zv1 zv1Var;
        int i;
        int i2 = 0;
        if (keyboardButtonProto != null && s67Var2 != null && ((zv1Var = this.E3) == null || zv1Var.g4 != 5)) {
            TL_keyboard.TL_inlineButtonTypeCopy tL_inlineButtonTypeCopy = (TL_keyboard.TL_inlineButtonTypeCopy) ekb.a(keyboardButtonProto, TL_keyboard.TL_inlineButtonTypeCopy.class);
            TL_keyboard.TL_inlineButtonTypeUserProfile tL_inlineButtonTypeUserProfile = (TL_keyboard.TL_inlineButtonTypeUserProfile) ekb.a(keyboardButtonProto, TL_keyboard.TL_inlineButtonTypeUserProfile.class);
            TL_keyboard.TL_buttonTypeRequestPeer tL_buttonTypeRequestPeer = (TL_keyboard.TL_buttonTypeRequestPeer) ekb.a(keyboardButtonProto, TL_keyboard.TL_buttonTypeRequestPeer.class);
            TL_keyboard.TL_inlineButtonTypeSwitchInline tL_inlineButtonTypeSwitchInline = (TL_keyboard.TL_inlineButtonTypeSwitchInline) ekb.a(keyboardButtonProto, TL_keyboard.TL_inlineButtonTypeSwitchInline.class);
            TL_keyboard.TL_inlineButtonTypeUrl tL_inlineButtonTypeUrl = (TL_keyboard.TL_inlineButtonTypeUrl) ekb.a(keyboardButtonProto, TL_keyboard.TL_inlineButtonTypeUrl.class);
            if (tL_inlineButtonTypeCopy != null) {
                hm.g(tL_inlineButtonTypeCopy.copy_text);
                d41.b0(zv1Var).i(nd6.a0(null, null, 2131750817, tL_inlineButtonTypeCopy.copy_text)).k(true);
                return true;
            }
            if (keyboardButtonProto instanceof TL_keyboard.TL_keyboardButton) {
                TL_keyboard.TL_keyboardButton tL_keyboardButton = (TL_keyboard.TL_keyboardButton) keyboardButtonProto;
                if (tL_keyboardButton.type instanceof TL_keyboard.TL_buttonTypeDefault) {
                    haa b = haa.b(tL_keyboardButton.text, this.F3, s67Var, getThreadMessage(), null, false, null, null, null, true, 0, 0, null, false);
                    b.K = zv1Var != null ? zv1Var.X6() : null;
                    b.O = this.w7;
                    this.w7 = 0L;
                    this.K0.setEffect(0L);
                    jaa.B(this.R).q0(b);
                    return true;
                }
            }
            Activity activity = this.D3;
            if (tL_inlineButtonTypeUrl != null) {
                if (m11.A(tL_inlineButtonTypeUrl.url)) {
                    m11.s(activity, Uri.parse(tL_inlineButtonTypeUrl.url), true, true, cr1Var);
                    return true;
                }
                jk.o0(this.E3, tL_inlineButtonTypeUrl.url, false, true, true, false, cr1Var, null, this.K4);
                return true;
            }
            if (ekb.c(keyboardButtonProto, TL_keyboard.TL_buttonTypeRequestPhone.class)) {
                zv1Var.Sb(2, s67Var2);
                return true;
            }
            if (!ekb.c(keyboardButtonProto, TL_keyboard.TL_buttonTypeRequestPoll.class)) {
                if (ekb.b(keyboardButtonProto)) {
                    TLRPC.Message message = s67Var2.k;
                    long j = message.via_bot_id;
                    if (j == 0) {
                        j = message.from_id.user_id;
                    }
                    long j2 = j;
                    kz1 kz1Var = new kz1(this, s67Var2, j2, keyboardButtonProto, s67Var, ye7.t1(this.R).Y1(Long.valueOf(j)));
                    if (f2f.b(this.R, j2) || ye7.t1(this.R).T3.contains(Long.valueOf(j2))) {
                        kz1Var.run();
                        return true;
                    }
                    jk.n(zv1Var, ye7.t1(this.R).Y1(Long.valueOf(this.F3)), new ag2((Object) this, (Object) kz1Var, j2, (byte) 16), null);
                    return true;
                }
                if (ekb.c(keyboardButtonProto, TL_keyboard.TL_buttonTypeRequestGeoLocation.class)) {
                    AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(activity);
                    String M0 = nd6.M0(2131745119, "ShareYouLocationTitle");
                    ie ieVar = alertDialog$Builder.a;
                    ieVar.S = M0;
                    ieVar.U = nd6.M0(2131745121, "ShareYouLocationInfo");
                    alertDialog$Builder.j(nd6.M0(2131747526, "OK"), new jf((Object) this, (Object) s67Var2, (Object) keyboardButtonProto, (byte) 17));
                    alertDialog$Builder.g(nd6.M0(2131752538, "Cancel"), null);
                    zv1Var.showDialog(ieVar);
                    return true;
                }
                if (ekb.c(keyboardButtonProto, TL_keyboard.TL_inlineButtonTypeCallback.class) || ekb.c(keyboardButtonProto, TL_keyboard.TL_inlineButtonTypeGame.class) || ekb.c(keyboardButtonProto, TL_keyboard.TL_inlineButtonTypeBuy.class) || ekb.c(keyboardButtonProto, TL_keyboard.TL_inlineButtonTypeUrlAuth.class)) {
                    jaa.B(this.R).m0(true, s67Var2, keyboardButtonProto, null, null, zv1Var);
                    return true;
                }
                if (tL_inlineButtonTypeSwitchInline != null) {
                    if (!zv1Var.Va(tL_inlineButtonTypeSwitchInline)) {
                        if (!tL_inlineButtonTypeSwitchInline.same_peer) {
                            Bundle j3 = te4.j(1, "onlySelect", "dialogsType", true);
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
                            bl3 bl3Var = new bl3(j3);
                            bl3Var.E2 = new jf((Object) this, (Object) s67Var2, (Object) tL_inlineButtonTypeSwitchInline, (byte) 18);
                            zv1Var.presentFragment(bl3Var);
                            return true;
                        }
                        TLRPC.Message message2 = s67Var2.k;
                        long j4 = message2.from_id.user_id;
                        long j5 = message2.via_bot_id;
                        if (j5 != 0) {
                            j4 = j5;
                        }
                        TLRPC.User Y1 = ye7.t1(this.S.a).Y1(Long.valueOf(j4));
                        if (Y1 != null) {
                            setFieldText("@" + nec.p(Y1) + " " + tL_inlineButtonTypeSwitchInline.query);
                            return true;
                        }
                    }
                } else if (tL_inlineButtonTypeUserProfile != null) {
                    if (ye7.t1(this.R).Y1(Long.valueOf(tL_inlineButtonTypeUserProfile.user_id)) != null) {
                        Bundle bundle = new Bundle();
                        bundle.putLong("user_id", tL_inlineButtonTypeUserProfile.user_id);
                        zv1Var.presentFragment(new ProfileActivity(bundle, null));
                        return true;
                    }
                } else if (tL_buttonTypeRequestPeer != null) {
                    TLRPC.RequestPeerType requestPeerType = tL_buttonTypeRequestPeer.peer_type;
                    if (requestPeerType == null || s67Var2.k == null) {
                        fd4.d("button.peer_type is null");
                    } else {
                        if (!(requestPeerType instanceof TLRPC.TL_requestPeerTypeCreateBot)) {
                            if ((requestPeerType instanceof TLRPC.TL_requestPeerTypeUser) && (i = tL_buttonTypeRequestPeer.max_quantity) > 1) {
                                TLRPC.TL_requestPeerTypeUser tL_requestPeerTypeUser = (TLRPC.TL_requestPeerTypeUser) requestPeerType;
                                Boolean bool = tL_requestPeerTypeUser.bot;
                                Boolean bool2 = tL_requestPeerTypeUser.premium;
                                rw1 rw1Var = new rw1(this, s67Var2, tL_buttonTypeRequestPeer);
                                uk7 uk7Var = uk7.p2;
                                org.telegram.ui.ActionBar.e Q = LaunchActivity.Q();
                                if (Q == null || uk7.p2 != null) {
                                    return false;
                                }
                                uk7 uk7Var2 = new uk7(Q, i, bool, bool2, rw1Var);
                                uk7Var2.show();
                                uk7.p2 = uk7Var2;
                                return false;
                            }
                            Bundle j6 = te4.j(15, "onlySelect", "dialogsType", true);
                            TLRPC.Message message3 = s67Var2.k;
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
                                fd4.g(e, true);
                            }
                            bl3 bl3Var2 = new bl3(j6);
                            bl3Var2.E2 = new rw1(this, s67Var2, tL_buttonTypeRequestPeer);
                            zv1Var.presentFragment(bl3Var2);
                            return false;
                        }
                        TLRPC.User i3 = getParentFragment() != null ? getParentFragment().i() : ye7.t1(this.R).Y1(Long.valueOf(this.F3));
                        if (i3 != null) {
                            y13.e(getContext(), this.R, i3, (TLRPC.TL_requestPeerTypeCreateBot) tL_buttonTypeRequestPeer.peer_type, false, new kv0(this, s67Var2, tL_buttonTypeRequestPeer, i3), this.K4, null);
                            return false;
                        }
                    }
                }
                return true;
            }
            TL_keyboard.TL_buttonTypeRequestPoll tL_buttonTypeRequestPoll = (TL_keyboard.TL_buttonTypeRequestPoll) ekb.a(keyboardButtonProto, TL_keyboard.TL_buttonTypeRequestPoll.class);
            Boolean valueOf = (tL_buttonTypeRequestPoll.flags & 1) != 0 ? Boolean.valueOf(tL_buttonTypeRequestPoll.quiz) : null;
            zv1Var.na();
            f51 f51Var = zv1Var.Y1;
            if (f51Var != null) {
                f51Var.P2 = false;
                f51Var.u3.setVisibility(8);
                f51Var.D1(false, valueOf);
                return false;
            }
        }
        return false;
    }

    public final boolean v1() {
        return this.W0 != null;
    }

    public final void v2() {
        float f;
        wx1 wx1Var = this.g2;
        if (wx1Var == null) {
            return;
        }
        float f2 = this.E + this.y + this.K7;
        cy1 cy1Var = this.K0;
        if (cy1Var != null) {
            f = cy1Var.getAlpha() * (-b10.d(56.0f, cy1Var.l(), 0));
        } else {
            f = 0.0f;
        }
        wx1Var.setTranslationX(f2 + f);
    }

    public final void w() {
        if (this.V0.getParent() == null) {
            z5d z5dVar = this.Q7;
            ViewGroup viewGroup = this.c2;
            mz1 mz1Var = this.V0;
            if (z5dVar == null) {
                viewGroup.addView(mz1Var);
            } else {
                viewGroup.addView(mz1Var, dve.c(-1.0f, -1));
            }
        }
    }

    public final void w0() {
        w67 w67Var;
        e97 b;
        TLRPC.Chat chat;
        int i;
        e97 b2;
        s67 s67Var = this.O2;
        if (s67Var != null) {
            boolean o5 = s67Var.o5();
            zv1 zv1Var = this.E3;
            if (o5 && !de2.z(this.R, 24, s67.B0(this.O2.k))) {
                if (zv1Var == null || (b2 = zv1Var.y5) == null) {
                    b2 = e97.b(this.O2.k.suggested_post);
                }
                if (!e0b.R(this.R, b2.a)) {
                    if (zv1Var != null) {
                        zv1Var.xc(b2);
                        return;
                    }
                    return;
                }
            }
            if (this.d0 - this.e0 < 0) {
                NumberTextView numberTextView = this.c0;
                if (numberTextView != null) {
                    hm.A3(3.5f, numberTextView, null);
                    try {
                        this.c0.performHapticFeedback(3, 2);
                    } catch (Exception unused) {
                    }
                }
                if (ye7.t1(this.R).N3() || ye7.t1(this.R).m4.p1.f() <= this.e0) {
                    return;
                }
                h2();
                return;
            }
            byte b3 = 0;
            if (this.G2 != 0) {
                b2(0, true);
                this.V0.r(false);
                if (this.o4) {
                    c2(false, true, false, true);
                    this.a4 = true;
                    hm.d3(new ow1(this, b3), 200L);
                }
            }
            ty1 ty1Var = this.F0;
            CharSequence textToUse = ty1Var == null ? "" : ty1Var.getTextToUse();
            s67 s67Var2 = this.O2;
            if (s67Var2 == null || s67Var2.D != 19) {
                textToUse = hm.m1(textToUse);
            }
            CharSequence[] charSequenceArr = {textToUse};
            if (TextUtils.isEmpty(charSequenceArr[0])) {
                TLRPC.MessageMedia messageMedia = this.O2.k.media;
                if ((messageMedia instanceof TLRPC.TL_messageMediaWebPage) || (messageMedia instanceof TLRPC.TL_messageMediaEmpty) || messageMedia == null) {
                    hm.A3(-3.0f, this.F0, null);
                    xx0.E.a();
                    return;
                }
            }
            ArrayList Y = iu6.d0(this.R).Y(charSequenceArr, r2(), true);
            if (!TextUtils.equals(charSequenceArr[0], this.O2.v) || ((Y != null && !Y.isEmpty()) || !this.O2.k.entities.isEmpty() || (this.O2.k.media instanceof TLRPC.TL_messageMediaWebPage))) {
                s67 s67Var3 = this.O2;
                s67Var3.y1 = charSequenceArr[0];
                s67Var3.z1 = Y;
                s67Var3.A1 = this.N3;
                if (zv1Var != null && (chat = zv1Var.e) != null && (((i = s67Var3.D) == 0 || i == 19) && !de2.m(chat))) {
                    s67 s67Var4 = this.O2;
                    s67Var4.A1 = false;
                    TLRPC.Message message = s67Var4.k;
                    message.flags &= -513;
                    message.media = null;
                } else if (zv1Var == null || (w67Var = zv1Var.x5) == null) {
                    s67 s67Var5 = this.O2;
                    s67Var5.A1 = false;
                    int i2 = s67Var5.D;
                    if (i2 == 0 || i2 == 19) {
                        TLRPC.Message message2 = s67Var5.k;
                        message2.flags |= 512;
                        message2.media = new TLRPC.TL_messageMediaEmpty();
                    }
                } else {
                    if (zv1Var.Y5 instanceof TLRPC.TL_webPagePending) {
                        s67 s67Var6 = this.O2;
                        s67Var6.A1 = false;
                        int i3 = s67Var6.D;
                        if (i3 == 0 || i3 == 19) {
                            s67Var6.k.media = new TLRPC.TL_messageMediaEmpty();
                            this.O2.k.flags |= 512;
                        }
                    } else {
                        TLRPC.WebPage webPage = w67Var.v;
                        s67 s67Var7 = this.O2;
                        if (webPage != null) {
                            s67Var7.A1 = false;
                            TLRPC.Message message3 = s67Var7.k;
                            message3.flags |= 512;
                            message3.media = new TLRPC.TL_messageMediaWebPage();
                            this.O2.k.media.webpage = zv1Var.x5.v;
                        } else {
                            s67Var7.A1 = false;
                            int i4 = s67Var7.D;
                            if (i4 == 0 || i4 == 19) {
                                TLRPC.Message message4 = s67Var7.k;
                                message4.flags |= 512;
                                message4.media = new TLRPC.TL_messageMediaEmpty();
                            }
                        }
                    }
                    TLRPC.Message message5 = this.O2.k;
                    w67 w67Var2 = zv1Var.x5;
                    message5.invert_media = w67Var2.r;
                    if (w67Var2.o) {
                        TLRPC.MessageMedia messageMedia2 = message5.media;
                        if (messageMedia2 instanceof TLRPC.TL_messageMediaWebPage) {
                            boolean z = w67Var2.q;
                            messageMedia2.force_small_media = z;
                            messageMedia2.force_large_media = !z;
                        }
                    }
                }
                if (this.O2.o5()) {
                    haa a = haa.a(s67.B0(this.O2.k), this.O2.y1.toString());
                    if (zv1Var == null || (b = zv1Var.y5) == null) {
                        b = e97.b(this.O2.k.suggested_post);
                    }
                    a.T = b;
                    a.R = fh3.n(this.O2.k.saved_peer_id);
                    a.G = this.O2.t2();
                    s67 s67Var8 = this.O2;
                    a.r = s67Var8;
                    a.D = s67Var8;
                    boolean z2 = s67Var8.F0() instanceof TLRPC.TL_document;
                    s67 s67Var9 = this.O2;
                    if (z2) {
                        a.g = (TLRPC.TL_document) s67Var9.F0();
                        a.b = a.a;
                        a.a = null;
                    } else {
                        TLRPC.MessageMedia messageMedia3 = s67Var9.k.media;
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
                    jaa.B(this.R).q0(a);
                } else {
                    jaa B = jaa.B(this.R);
                    s67 s67Var10 = this.O2;
                    B.s(s67Var10, null, null, null, null, null, null, null, false, s67Var10.t2(), null);
                }
            }
            P1(null, null, false);
        }
    }

    public boolean w1() {
        return true;
    }

    public final void w2() {
        v2();
        qrb qrbVar = this.e2;
        if (qrbVar != null) {
            qrbVar.setTranslationX(this.E + this.y + this.K7);
            qrbVar.setAlpha(SystemClock.uptimeMillis() < this.J7 ? 0.0f : this.F * this.G);
            qrbVar.setVisibility(qrbVar.getAlpha() > 0.0f ? 0 : 8);
            wx1 wx1Var = this.g2;
            if (wx1Var != null && this.k6) {
                wx1Var.setAlpha(this.k2 * this.G);
            }
        }
        dy1 dy1Var = this.y2;
        if (dy1Var != null) {
            dy1Var.setTranslationX(dy1Var.a);
        }
    }

    public final boolean x(boolean z) {
        return SystemClock.uptimeMillis() < this.J7 || z || this.Q3 != null || Y0() || S2();
    }

    public final void x0(Canvas canvas, boolean z) {
        if (this.i6) {
            int A = (int) te4.A(1.0f, this.m6, brb.i3.getIntrinsicHeight(), this.I2);
            View view = this.v2;
            if (view != null && view.getVisibility() == 0) {
                A = (int) (((1.0f - getTopViewEnterProgress()) * this.v2.getLayoutParams().height) + A);
            }
            int intrinsicHeight = brb.i3.getIntrinsicHeight() + A;
            if (z) {
                brb.i3.setAlpha((int) (this.m6 * 255.0f));
                brb.i3.setBounds(0, A, getMeasuredWidth(), intrinsicHeight);
                brb.i3.draw(canvas);
            }
            if (!this.h6) {
                float f = intrinsicHeight;
                float width = getWidth();
                float height = getHeight();
                wqb wqbVar = this.K4;
                Paint d = wqbVar != null ? wqbVar.d("paintChatComposeBackground") : null;
                if (d == null) {
                    d = brb.T0("paintChatComposeBackground");
                }
                canvas.drawRect(0.0f, f, width, height, d);
                return;
            }
            int J0 = J0(brb.Je);
            Paint paint = this.l6;
            paint.setColor(J0);
            if (!rha.f() || this.b2 == null) {
                canvas.drawRect(0.0f, intrinsicHeight, getWidth(), getHeight(), paint);
            } else {
                this.n6.set(0, intrinsicHeight, getWidth(), getHeight());
                this.b2.H(canvas, getTop(), this.n6, paint, false);
            }
        }
    }

    public final boolean x1() {
        if (this.s7 == 0) {
            return false;
        }
        if (SystemClock.uptimeMillis() < this.s7) {
            return true;
        }
        this.s7 = 0L;
        return false;
    }

    /* JADX WARN: Code restructure failed: missing block: B:91:0x01b2, code lost:
    
        if (android.text.TextUtils.isEmpty(r15 == null ? "" : hm.m1(r15.getTextToUse())) == false) goto L119;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void x2(boolean z) {
        wx1 wx1Var;
        if (this.L4) {
            zv1 zv1Var = this.E3;
            if (zv1Var != null && !zv1Var.f6) {
                z = false;
            }
            boolean K0 = K0();
            boolean z2 = this.c8 != 1 && this.F3 > 0;
            wx1 wx1Var2 = this.m2;
            boolean z3 = wx1Var2 != null && wx1Var2.getVisibility() == 0;
            if (!K0 && !this.e3 && this.c3 == null) {
                wx1 wx1Var3 = this.m2;
                if (wx1Var3 != null) {
                    wx1Var3.setVisibility(8);
                }
            } else if (this.c3 != null) {
                if (V0() && this.U2 == 1 && this.c3.is_persistent) {
                    wx1 wx1Var4 = this.m2;
                    if (wx1Var4 != null && wx1Var4.getVisibility() != 8) {
                        this.m2.setVisibility(8);
                    }
                } else {
                    V();
                    if (this.m2.getVisibility() != 0) {
                        this.m2.setVisibility(0);
                    }
                    this.J2.a(R.drawable.input_bot2, true);
                    this.m2.setContentDescription(nd6.M0(2131754914, "AccDescrBotKeyboard"));
                }
            } else if (z2) {
                wx1 wx1Var5 = this.m2;
                if (wx1Var5 != null) {
                    wx1Var5.setVisibility(8);
                }
            } else {
                V();
                this.J2.a(R.drawable.input_bot1, true);
                this.m2.setContentDescription(nd6.M0(2131754915, "AccDescrBotCommands"));
                this.m2.setVisibility(0);
            }
            if (z2) {
                W();
            }
            wx1 wx1Var6 = this.m2;
            boolean z4 = (wx1Var6 != null && wx1Var6.getVisibility() == 0) != z3;
            eq0 eq0Var = this.m0;
            byte b = 2;
            if (eq0Var != null) {
                boolean z5 = eq0Var.x;
                eq0Var.setWebView(this.c8 == 3);
                eq0 eq0Var2 = this.m0;
                String M0 = this.c8 == 2 ? nd6.M0(2131752840, null) : this.j0;
                if (M0 == null) {
                    eq0Var2.getClass();
                    M0 = nd6.M0(2131752840, null);
                }
                String str = eq0Var2.n;
                boolean z6 = str == null || !str.equals(M0);
                eq0Var2.n = M0;
                eq0Var2.r = null;
                eq0Var2.requestLayout();
                hm.T3(this.m0, z2, 0.5f, true, z);
                z4 = z4 || z6 || z5 != this.m0.x;
            }
            if (z4 && z) {
                ux1 ux1Var = this.R0;
                Float valueOf = Float.valueOf(ux1Var.getX());
                HashMap hashMap = this.C0;
                hashMap.put(ux1Var, valueOf);
                ty1 ty1Var = this.F0;
                if (ty1Var != null) {
                    hashMap.put(ty1Var, Float.valueOf(ty1Var.getX()));
                }
                wx1 wx1Var7 = this.m2;
                boolean z7 = wx1Var7 != null && wx1Var7.getVisibility() == 0;
                if (z7 != z3 && (wx1Var = this.m2) != null) {
                    wx1Var.setVisibility(0);
                    if (z7) {
                        this.m2.setAlpha(0.0f);
                        this.m2.setScaleX(0.1f);
                        this.m2.setScaleY(0.1f);
                    } else if (!z7) {
                        this.m2.setAlpha(1.0f);
                        this.m2.setScaleX(1.0f);
                        this.m2.setScaleY(1.0f);
                    }
                    hm.S3(this.m2, z7, 0.1f, true, 1.0f, true, new tw1(this, b));
                }
            }
            wx1 wx1Var8 = this.m2;
            if (wx1Var8 != null && wx1Var8.getVisibility() == 0) {
                ty1 ty1Var2 = this.F0;
            }
            b = this.t7;
            D2(b);
        }
    }

    public final AnimatorSet y() {
        AnimatorSet animatorSet = new AnimatorSet();
        qrb qrbVar = this.e2;
        animatorSet.playTogether(ObjectAnimator.ofFloat(qrbVar, (Property<qrb, Float>) View.SCALE_X, 1.0f), ObjectAnimator.ofFloat(qrbVar, (Property<qrb, Float>) View.SCALE_Y, 1.0f));
        return animatorSet;
    }

    public final boolean y0(Canvas canvas, jfc jfcVar) {
        float f;
        float f2;
        float f3;
        float f4;
        float d = this.O7.d(this.F0.canScrollVertically(-1));
        float d2 = this.P7.d(this.F0.canScrollVertically(1));
        if (d <= 0.0f && d2 <= 0.0f) {
            return ((Boolean) jfcVar.run()).booleanValue();
        }
        canvas.saveLayerAlpha(0.0f, 0.0f, this.F0.getX() + this.F0.getMeasuredWidth() + hm.L(5.0f), this.F0.getY() + this.F0.getMeasuredHeight() + hm.L(2.0f), op7.d4, 31);
        boolean booleanValue = ((Boolean) jfcVar.run()).booleanValue();
        canvas.save();
        LinearGradient linearGradient = this.M7;
        Paint paint = this.L7;
        Matrix matrix = this.N7;
        if (d > 0.0f) {
            RectF rectF = hm.P;
            f3 = 255.0f;
            f4 = 16.0f;
            f = 0.0f;
            f2 = 5.0f;
            rectF.set(this.F0.getX() - hm.L(5.0f), (this.F0.getY() + this.I2) - 1.0f, this.F0.getX() + this.F0.getMeasuredWidth() + hm.L(5.0f), this.F0.getY() + this.I2 + hm.L(13.0f));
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
            RectF rectF2 = hm.P;
            rectF2.set(this.F0.getX() - hm.L(f2), (this.F0.getY() + this.F0.getMeasuredHeight()) - hm.L(15.0f), this.F0.getX() + this.F0.getMeasuredWidth() + hm.L(f2), this.F0.getY() + this.F0.getMeasuredHeight() + hm.L(2.0f) + 1.0f);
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

    public final void y1(ei5 ei5Var) {
        float f;
        cy1 cy1Var = this.K0;
        if (cy1Var == null || getWidth() == 0) {
            return;
        }
        ty1 ty1Var = this.F0;
        Editable text = ty1Var != null ? ty1Var.getText() : null;
        if (text == null || TextUtils.isEmpty(text.toString().trim())) {
            if (ei5Var.W) {
                ei5Var.f(true);
                return;
            }
            return;
        }
        getLocationInWindow(this.I6);
        boolean z = cy1Var.getParent() instanceof View;
        int[] iArr = this.J6;
        if (z) {
            ((View) cy1Var.getParent()).getLocationInWindow(iArr);
            iArr[0] = cy1Var.getLeft() + iArr[0];
            iArr[1] = cy1Var.getTop() + iArr[1];
        } else {
            cy1Var.getLocationInWindow(iArr);
        }
        float width = cy1Var.getWidth() / 2.0f;
        RectF rectF = this.K6;
        cy1Var.e(rectF);
        if (rectF.width() > 0.0f) {
            float f2 = rectF.top;
            float centerX = rectF.centerX();
            f = f2;
            width = centerX;
        } else {
            f = 0.0f;
        }
        RectF rectF2 = cy1Var.y0;
        if (rectF2 != null && rectF2.width() > 0.0f && Math.abs(rectF2.width() - rectF2.height()) < 1.0f) {
            width = rectF2.centerX();
        }
        float f3 = (iArr[0] - r1[0]) + width;
        float L = ((iArr[1] - r1[1]) + f) - hm.L(5.0f);
        int max = Math.max(0, Math.min(hm.L(8.0f), (int) Math.floor((getWidth() - f3) - hm.L(28.0f))));
        if (ei5Var.getPaddingRight() != max) {
            ei5Var.setPadding(hm.L(8.0f), 0, max, 0);
        }
        ei5Var.p(1.0f, -((getWidth() - max) - f3));
        float L2 = L - hm.L(200.0f);
        if (Math.abs(ei5Var.getTranslationY() - L2) > 0.5f) {
            ei5Var.setTranslationY(L2);
        }
    }

    public final void y2() {
        int d;
        v66 v66Var;
        int K0;
        View m;
        ry1 ry1Var = this.n0;
        if (ry1Var != null) {
            int childCount = ry1Var.c.getChildCount();
            int i = 0;
            for (int i2 = 0; i2 < childCount; i2++) {
                View childAt = this.n0.c.getChildAt(i2);
                if (i2 < 4) {
                    i += childAt.getMeasuredHeight();
                }
            }
            rpa rpaVar = this.b2;
            if (i > 0) {
                d = b10.d(childCount > 4 ? 12.0f : 0.0f, (rpaVar.getMeasuredHeight() - i) - hm.L(8.0f), 0);
            } else {
                d = this.o0.c.size() > 4 ? b10.d(162.8f, rpaVar.getMeasuredHeight(), 0) : b10.d((Math.max(1, Math.min(4, this.o0.c.size())) * 36) + 8, rpaVar.getMeasuredHeight(), 0);
            }
            if (this.n0.c.getPaddingTop() != d) {
                this.n0.c.setTopGlowOffset(d);
                if (this.G7 == -1 && this.n0.getVisibility() == 0 && this.n0.c.getLayoutManager() != null && (K0 = (v66Var = (v66) this.n0.c.getLayoutManager()).K0()) >= 0 && (m = v66Var.m(K0)) != null) {
                    this.G7 = K0;
                    this.H7 = m.getTop() - this.n0.c.getPaddingTop();
                }
                this.n0.c.setPadding(0, d, 0, hm.L(8.0f));
            }
        }
    }

    public final boolean z() {
        eq0 eq0Var = this.m0;
        return eq0Var != null && eq0Var.w;
    }

    /* JADX WARN: Removed duplicated region for block: B:41:0x01f9  */
    /* JADX WARN: Removed duplicated region for block: B:43:0x0238  */
    /* JADX WARN: Removed duplicated region for block: B:46:0x023b  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void z0(FrameLayout frameLayout, Canvas canvas, float f, float f2, float f3, float f4) {
        jm0 jm0Var;
        m89 m89Var = this.i1;
        float trimProgress = (m89Var == null || !this.J1) ? 0.0f : m89Var.getTrimProgress();
        if (trimProgress <= 0.0f || this.i1.getVisibility() != 0) {
            return;
        }
        m89 m89Var2 = this.i1;
        if (m89Var2.S0 == null && f4 > f3) {
            m89Var2.getLocationInWindow(this.u5);
            float trimHandleX = this.i1.getTrimHandleX() + r10[0];
            float N = hm.N(6.0f);
            float N2 = hm.N(11.0f);
            float trimWindowTop = ((this.i1.getTrimWindowTop() + r10[1]) - hm.N(4.0f)) - N;
            wqc wqcVar = this.r1;
            jm0 jm0Var2 = null;
            oqc oqcVar = wqcVar != null ? wqcVar.L : null;
            float fieldBottomInWindow = oqcVar != null ? oqcVar.getFieldBottomInWindow() : Float.NaN;
            if (!Float.isNaN(fieldBottomInWindow) && trimWindowTop < hm.N(2.0f) + fieldBottomInWindow && trimWindowTop > fieldBottomInWindow - hm.N(40.0f)) {
                trimWindowTop = Math.min(hm.N(2.0f) + fieldBottomInWindow, (trimWindowTop + N) - hm.N(2.0f));
            }
            String trimBubbleText = this.i1.getTrimBubbleText();
            float L = hm.L(13.0f);
            TextPaint textPaint = this.o5;
            textPaint.setTextSize(L);
            textPaint.setTypeface(hm.n1("fonts/rmedium.ttf"));
            textPaint.setColor(-1);
            float measureText = textPaint.measureText(trimBubbleText);
            float N3 = hm.N(23.0f) + measureText;
            float N4 = hm.N(29.0f);
            float max = Math.max(hm.L(8.0f), Math.min((hm.q.x - hm.L(8.0f)) - N3, trimHandleX - (N3 / 2.0f)));
            RectF rectF = this.t5;
            rectF.set(max, trimWindowTop - N4, max + N3, trimWindowTop);
            float i = Utilities.i(trimHandleX, rectF.right - hm.L(16.0f), rectF.left + hm.L(16.0f));
            this.r5.rewind();
            float f5 = N4 / 2.0f;
            this.r5.addRoundRect(rectF, f5, f5, Path.Direction.CW);
            this.s5.rewind();
            float f6 = i - N2;
            this.s5.moveTo(f6, trimWindowTop - hm.N(2.0f));
            this.s5.lineTo(f6, trimWindowTop);
            float f7 = trimWindowTop + N;
            float f9 = trimWindowTop;
            this.s5.cubicTo(i - hm.N(6.5f), f9, i - hm.N(3.2f), f7, i, f7);
            Path path = this.s5;
            float N5 = hm.N(3.2f) + i;
            float N6 = hm.N(6.5f) + i;
            float f10 = i + N2;
            path.cubicTo(N5, f7, N6, f9, f10, f9);
            this.s5.lineTo(f10, f9 - hm.N(2.0f));
            this.s5.close();
            this.r5.op(this.s5, Path.Op.UNION);
            canvas.save();
            canvas.translate(-f, -f2);
            canvas.clipRect(-100000.0f, f3, 100000.0f, f4);
            float R1 = hm.R1(0.8f, 1.0f, trimProgress);
            canvas.scale(R1, R1, i, f7);
            canvas.translate(0.0f, (1.0f - trimProgress) * hm.L(6.0f));
            lm0 lm0Var = this.K1;
            if (lm0Var != null) {
                boolean z = frameLayout != this;
                jm0Var2 = z ? this.w5 : this.x5;
                if (jm0Var2 == null) {
                    jm0Var = lm0Var.c(frameLayout, this.y5, false);
                    jm0Var.s(0.0f);
                    jm0Var.X = 0.0f;
                    if (z) {
                        this.w5 = jm0Var;
                    } else {
                        this.x5 = jm0Var;
                    }
                    if (jm0Var != null) {
                        canvas.save();
                        canvas.clipPath(this.r5);
                        canvas.translate(f, f2);
                        jm0Var.setBounds((int) Math.floor(rectF.left - f), (int) Math.floor(rectF.top - f2), (int) Math.ceil(rectF.right - f), (int) Math.ceil(f7 - f2));
                        jm0Var.setAlpha((int) (trimProgress * 255.0f));
                        jm0Var.draw(canvas);
                        canvas.restore();
                    }
                    int p1 = brb.p1((jm0Var == null ? 0.5f : 0.6f) * trimProgress, -16777216);
                    Paint paint = this.p5;
                    paint.setColor(p1);
                    canvas.drawPath(this.r5, paint);
                    Paint.Style style = Paint.Style.STROKE;
                    Paint paint2 = this.q5;
                    paint2.setStyle(style);
                    paint2.setStrokeWidth(hm.N(0.66f));
                    paint2.setColor(brb.p1(0.16f * trimProgress, -1));
                    canvas.drawPath(this.r5, paint2);
                    textPaint.setAlpha((int) (trimProgress * 255.0f));
                    canvas.drawText(trimBubbleText, rectF.centerX() - (measureText / 2.0f), rectF.centerY() - ((textPaint.ascent() + textPaint.descent()) / 2.0f), textPaint);
                    canvas.restore();
                }
            }
            jm0Var = jm0Var2;
            if (jm0Var != null) {
            }
            int p12 = brb.p1((jm0Var == null ? 0.5f : 0.6f) * trimProgress, -16777216);
            Paint paint3 = this.p5;
            paint3.setColor(p12);
            canvas.drawPath(this.r5, paint3);
            Paint.Style style2 = Paint.Style.STROKE;
            Paint paint22 = this.q5;
            paint22.setStyle(style2);
            paint22.setStrokeWidth(hm.N(0.66f));
            paint22.setColor(brb.p1(0.16f * trimProgress, -1));
            canvas.drawPath(this.r5, paint22);
            textPaint.setAlpha((int) (trimProgress * 255.0f));
            canvas.drawText(trimBubbleText, rectF.centerX() - (measureText / 2.0f), rectF.centerY() - ((textPaint.ascent() + textPaint.descent()) / 2.0f), textPaint);
            canvas.restore();
        }
    }

    public final void z1() {
        qrb qrbVar = this.e2;
        if (qrbVar != null) {
            boolean z = this.F < 0.05f || qrbVar.getVisibility() != 0 || qrbVar.getAlpha() < 0.05f;
            if (z && this.F >= 0.05f) {
                this.F = 0.0f;
                w2();
            }
            if (z && this.y > hm.L(8.0f)) {
                this.y = hm.L(8.0f);
                w2();
            }
            if (z) {
                qrbVar.setPivotX(qrbVar.getWidth());
                qrbVar.setPivotY(qrbVar.getHeight() / 2.0f);
                qrbVar.setScaleX(0.88f);
                qrbVar.setScaleY(0.88f);
            }
        }
    }

    public final void z2(boolean z) {
        if (this.c8 != 1 && this.F3 > 0) {
            W();
        }
        eq0 eq0Var = this.m0;
        if (eq0Var != null) {
            eq0Var.setWebView(K0());
        }
        x2(z);
    }

    @Override // yhb
    public gv3 getEditField() {
        return this.F0;
    }

    @Override // yhb
    public zv1 getParentFragment() {
        return this.E3;
    }

    public void Z0() {
    }

    public void F0(Menu menu) {
    }

    public void h1(float f) {
    }

    @Override // v94
    public final void X(float f, int i) {
    }

    public void j1(int i, int i2) {
    }
}
