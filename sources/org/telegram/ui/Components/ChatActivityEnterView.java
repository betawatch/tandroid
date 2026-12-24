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
import org.telegram.tgnet.tl.TL_account;
import org.telegram.tgnet.tl.TL_aicompose;
import org.telegram.tgnet.tl.TL_bots;
import org.telegram.tgnet.tl.TL_iv;
import org.telegram.tgnet.tl.TL_keyboard;
import org.telegram.tgnet.tl.TL_stories;
import org.telegram.tlgen.TLMethod_messages_composeMessageWithAI;
import org.telegram.ui.ActionBar.ActionBarLayout;
import org.telegram.ui.ActionBar.ActionBarPopupWindow$ActionBarPopupWindowLayout;
import org.telegram.ui.ActionBar.AlertDialog$Builder;
import org.telegram.ui.Components.ChatActivityEnterView;
import org.telegram.ui.Dictation.DictationAsr;
import org.telegram.ui.LaunchActivity;
import org.telegram.ui.ProfileActivity;

/* compiled from: r8-map-id-966ff092c166fcf646599837fc6418284695b081f7ae8b15f032729deb3f92b2 */
/* loaded from: classes2.dex */
public class ChatActivityEnterView extends FrameLayout implements tw7, nya, kgb, lrb, nb4, h0c {
    public static long U7;
    public static final /* synthetic */ int V7 = 0;
    public boolean A0;
    public float A1;
    public boolean A2;
    public int A3;
    public final Paint A4;
    public dz1 A5;
    public boolean A6;
    public float A7;
    public boolean B0;
    public int B1;
    public AnimatorSet B2;
    public boolean B3;
    public Drawable B4;
    public AnimatorSet B5;
    public boolean B6;
    public final Paint B7;
    public final HashMap C0;
    public final SparseArray C1;
    public RecordCircle C2;
    public final int[] C3;
    public Drawable C4;
    public boolean C5;
    public ey1 C6;
    public final LinearGradient C7;
    public boolean D0;
    public boolean D1;
    public l D2;
    public final Activity D3;
    public Drawable D4;
    public cd9 D5;
    public long D6;
    public final Matrix D7;
    public float E;
    public boolean E0;
    public boolean E1;
    public final by1 E2;
    public final zv1 E3;
    public Drawable E4;
    public cd9 E5;
    public long E6;
    public final gn E7;
    public float F;
    public ty1 F0;
    public long F1;
    public final Paint F2;
    public long F3;
    public Drawable F4;
    public ValueAnimator F5;
    public in5 F6;
    public final gn F7;
    public float G;
    public final c02 G0;
    public a73 G1;
    public byte G2;
    public boolean G3;
    public final RectF G4;
    public float G5;
    public boolean G6;
    public ghd G7;
    public float H;
    public int H0;
    public long H1;
    public ow1 H2;
    public byte H3;
    public final Rect H4;
    public float H5;
    public final int[] H6;
    public v02 H7;
    public float I;
    public ow1 I0;
    public boolean I1;
    public int I2;
    public fc7 I3;
    public final Rect I4;
    public long I5;
    public final int[] I6;
    public final ob4 I7;
    public float J;
    public final kfa J0;
    public boolean J1;
    public vl9 J2;
    public fc7 J3;
    public Drawable J4;
    public int J5;
    public final RectF J6;
    public final mn0 J7;
    public boolean K;
    public final cy1 K0;
    public sm0 K1;
    public Editable K2;
    public ov1 K3;
    public final k0c K4;
    public float K5;
    public gq3 K6;
    public final mn0 K7;
    public TLRPC.UserFull L;
    public int L0;
    public qm0 L1;
    public boolean L2;
    public fc7 L3;
    public final boolean L4;
    public e7b L5;
    public final RectF L6;
    public final mn0 L7;
    public in5 M;
    public fe7 M0;
    public qm0 M1;
    public boolean M2;
    public TLRPC.WebPage M3;
    public final ey1 M4;
    public float M5;
    public x1d M6;
    public float M7;
    public in5 N;
    public long N0;
    public final Paint N1;
    public boolean N2;
    public boolean N3;
    public final rx1 N4;
    public long N5;
    public final RectF N6;
    public float N7;
    public in5 O;
    public oy1 O0;
    public float O1;
    public fc7 O2;
    public xz1 O3;
    public final rx1 O4;
    public Bitmap O5;
    public String O6;
    public float O7;
    public boolean P;
    public ActionBarPopupWindow$ActionBarPopupWindowLayout P0;
    public ValueAnimator P1;
    public boolean P2;
    public pz1 P3;
    public final rx1 P4;
    public float P5;
    public boolean P6;
    public final int[] P7;
    public boolean Q;
    public final ImageView Q0;
    public final int[] Q1;
    public TL_account.TL_businessChatLink Q2;
    public TLRPC.TL_document Q3;
    public final rx1 Q4;
    public float Q5;
    public boolean Q6;
    public final int[] Q7;
    public int R;
    public final ux1 R0;
    public final int[] R1;
    public sz1 R2;
    public String R3;
    public final rx1 R4;
    public float R5;
    public float R6;
    public boolean R7;
    public k5 S;
    public final ImageView S0;
    public z1d S1;
    public TLRPC.ChatFull S2;
    public fc7 S3;
    public boolean S4;
    public float S5;
    public ValueAnimator S6;
    public int S7;
    public boolean T;
    public wx1 T0;
    public boolean T1;
    public boolean T2;
    public fsc T3;
    public long T4;
    public float T5;
    public byte T6;
    public int T7;
    public int U;
    public boolean U0;
    public float U1;
    public int U2;
    public boolean U3;
    public float U4;
    public float U5;
    public boolean U6;
    public kb V;
    public mz1 V0;
    public ValueAnimator V1;
    public boolean V2;
    public boolean V3;
    public float V4;
    public float V5;
    public int V6;
    public gx1 W;
    public AnimatorSet W0;
    public final vc W1;
    public boolean W2;
    public boolean W3;
    public float W4;
    public float W5;
    public final ow1 W6;
    public boolean X0;
    public long X1;
    public boolean X2;
    public fc7 X3;
    public float X4;
    public boolean X5;
    public final ey1 X6;
    public boolean Y0;
    public boolean Y1;
    public boolean Y2;
    public TL_keyboard.KeyboardButtonProto Y3;
    public float Y4;
    public boolean Y5;
    public ValueAnimator Y6;
    public e02 Z0;
    public SlideTextView Z1;
    public boolean Z2;
    public boolean Z3;
    public float Z4;
    public final Paint Z5;
    public boolean Z6;
    public int a;
    public ek1 a0;
    public final a a1;
    public zz1 a2;
    public boolean a3;
    public boolean a4;
    public float a5;
    public boolean a6;
    public cd9 a7;
    public boolean b;
    public boolean b0;
    public boolean b1;
    public final oya b2;
    public fc7 b3;
    public boolean b4;
    public float b5;
    public final ow1 b6;
    public final float[] b7;
    public c8 c;
    public NumberTextView c0;
    public final ay1 c1;
    public ViewGroup c2;
    public TLRPC.TL_replyKeyboardMarkup c3;
    public boolean c4;
    public float c5;
    public float c6;
    public final float[] c7;
    public LinearLayout d;
    public int d0;
    public boolean d1;
    public int d2;
    public int d3;
    public int d4;
    public float d5;
    public float d6;
    public final int[] d7;
    public CharSequence e;
    public int e0;
    public b6 e1;
    public final d1c e2;
    public boolean e3;
    public boolean e4;
    public float e5;
    public float e6;
    public boolean e7;
    public String f;
    public s63 f0;
    public sx1 f1;
    public ViewPropertyAnimator f2;
    public PowerManager.WakeLock f3;
    public boolean f4;
    public float f5;
    public float f6;
    public gx1 f7;
    public Runnable g0;
    public luc g1;
    public final wx1 g2;
    public AnimatorSet g3;
    public final ey1 g4;
    public boolean g5;
    public float g6;
    public final gp2[] g7;
    public float h;
    public boolean h0;
    public fd9 h1;
    public final sc h2;
    public AnimatorSet h3;
    public final pg0 h4;
    public long h5;
    public boolean h6;
    public long h7;
    public boolean i0;
    public vg9 i1;
    public final ImageView i2;
    public AnimatorSet i3;
    public final qy1 i4;
    public boolean i5;
    public boolean i6;
    public byte i7;
    public String j0;
    public cq3 j1;
    public final ImageView j2;
    public AnimatorSet j3;
    public final b j4;
    public boolean j5;
    public boolean j6;
    public byte j7;
    public String k0;
    public boolean k1;
    public float k2;
    public byte k3;
    public final e k4;
    public int k5;
    public boolean k6;
    public boolean k7;
    public ew1 l0;
    public boolean l1;
    public ImageView l2;
    public boolean l3;
    public final Paint l4;
    public long l5;
    public final Paint l6;
    public long l7;
    public lq0 m0;
    public boolean m1;
    public wx1 m2;
    public int m3;
    public boolean m4;
    public boolean m5;
    public float m6;
    public Paint m7;
    public float n;
    public ry1 n0;
    public boolean n1;
    public final sx1 n2;
    public int n3;
    public boolean n4;
    public ValueAnimator n5;
    public boolean n6;
    public Paint n7;
    public kq0 o0;
    public boolean o1;
    public final sx1 o2;
    public boolean o3;
    public boolean o4;
    public final TextPaint o5;
    public final ow1 o6;
    public boolean o7;
    public boolean p0;
    public Drawable p1;
    public final sx1 p2;
    public int p3;
    public boolean p4;
    public final Paint p5;
    public c8 p6;
    public final ArrayList p7;
    public bja q0;
    public final ow1 q1;
    public final ImageView q2;
    public final boolean q3;
    public AnimatorSet q4;
    public final Paint q5;
    public ArrayList q6;
    public int q7;
    public float r;
    public jy1 r0;
    public q1d r1;
    public su9 r2;
    public long r3;
    public float r4;
    private final Path r5;
    public boolean r6;
    public int r7;
    public float s;
    public ow1 s0;
    public boolean s1;
    public boolean s2;
    public float s3;
    public int s4;
    private final Path s5;
    public View s6;
    public boolean s7;
    public int t0;
    public boolean t1;
    public TL_iv.RichMessage t2;
    public float t3;
    public boolean t4;
    public final RectF t5;
    public boolean t6;
    public boolean t7;
    public int u0;
    public float u1;
    public cy1 u2;
    public boolean u3;
    public AnimatedArrowDrawable u4;
    public final int[] u5;
    public boolean u6;
    public b00 u7;
    public ow1 v0;
    public float v1;
    public View v2;
    public int v3;
    public boolean v4;
    public final int[] v5;
    public boolean v6;
    public g16 v7;
    public boolean w;
    public ValueAnimator w0;
    public float w1;
    public jz1 w2;
    public boolean w3;
    public boolean w4;
    public qm0 w5;
    public y15 w6;
    public int w7;
    public Runnable x;
    public float x0;
    public boolean x1;
    public final ImageView x2;
    public boolean x3;
    public boolean x4;
    public qm0 x5;
    public oc x6;
    public int x7;
    public float y;
    public boolean y0;
    public float y1;
    public dy1 y2;
    public boolean y3;
    public final g y4;
    public final nm5 y5;
    public tq3 y6;
    public kp6 y7;
    public boolean z0;
    public float z1;
    public wx1 z2;
    public boolean z3;
    public final qo z4;
    public boolean z5;
    public int z6;
    public long z7;

    /* compiled from: r8-map-id-966ff092c166fcf646599837fc6418284695b081f7ae8b15f032729deb3f92b2 */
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
        public final pl0 h;
        public float h0;
        public float i0;
        public final pl0 n;
        public final float r;
        public final float s;
        public final RectF w;
        public boolean x;
        public final m y;

        public RecordCircle(Context context) {
            super(context);
            pl0 pl0Var = new pl0(11, 360928);
            this.h = pl0Var;
            pl0 pl0Var2 = new pl0(12, 360928);
            this.n = pl0Var2;
            this.r = bm.O(41.0f);
            this.s = bm.M(30.0f);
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
            cvc.l(this, mVar);
            pl0Var.a = bm.M(47.0f);
            pl0Var.b = bm.M(55.0f);
            pl0Var.b();
            pl0Var2.a = bm.M(47.0f);
            pl0Var2.b = bm.M(55.0f);
            pl0Var2.b();
            float scaledTouchSlop = ViewConfiguration.get(context).getScaledTouchSlop();
            this.F = scaledTouchSlop * scaledTouchSlop;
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
            return i < 0.5f ? m0c.C(i, 4.0f, i, i) : 1.0f - (((float) Math.pow((i * (-2.0f)) + 2.0f, 3.0d)) / 2.0f);
        }

        public static float g(float f) {
            float i = 1.0f - Utilities.i(f, 1.0f, 0.0f);
            return xr1.i(i, i, i, 1.0f);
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
            k0c k0cVar = chatActivityEnterView.K4;
            if (chatActivityEnterView.D4 != null) {
                return;
            }
            Drawable mutate = getResources().getDrawable(R.drawable.input_mic_pressed).mutate();
            chatActivityEnterView.D4 = mutate;
            int i = p0c.Nf;
            PorterDuff.Mode mode = PorterDuff.Mode.MULTIPLY;
            r1c.x(this, mutate, i, k0cVar, mode);
            Drawable mutate2 = getResources().getDrawable(R.drawable.input_video_pressed).mutate();
            chatActivityEnterView.E4 = mutate2;
            r1c.x(this, mutate2, i, k0cVar, mode);
            Drawable mutate3 = getResources().getDrawable(R.drawable.send_plane_24).mutate();
            chatActivityEnterView.F4 = mutate3;
            r1c.x(this, mutate3, i, k0cVar, mode);
            Drawable mutate4 = getResources().getDrawable(R.drawable.input_mic).mutate();
            chatActivityEnterView.B4 = mutate4;
            int i2 = p0c.Fl;
            r1c.x(this, mutate4, i2, k0cVar, mode);
            Drawable mutate5 = getResources().getDrawable(R.drawable.input_video).mutate();
            chatActivityEnterView.C4 = mutate5;
            r1c.x(this, mutate5, i2, k0cVar, mode);
        }

        public final void d(Canvas canvas, Drawable drawable, Drawable drawable2, float f, int i) {
            ChatActivityEnterView chatActivityEnterView = ChatActivityEnterView.this;
            float f2 = drawable == chatActivityEnterView.F4 ? (this.d0 * 0.1f) + 1.0f : 1.0f;
            int save = f2 != 1.0f ? canvas.save() : -1;
            if (save >= 0) {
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
                        drawable.setAlpha(xw7.d4);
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
            float min = Math.min(measuredHeight - y, bm.M(32.0f));
            float f16 = (y + measuredHeight) / 2.0f;
            float O = bm.O(19.0f);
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
                    f4 = ((aVar.getWidth() + (r9[0] - iArr5[0])) - bm.O(3.0f)) - O;
                    f5 = ((aVar.getHeight() + (r9[1] - iArr5[1])) - bm.O(3.0f)) - O;
                }
                z = false;
            }
            float f18 = f(f13 / 0.62f);
            float f19 = f13 - 0.5f;
            float max = 0.56f * Math.max(0.0f, f19);
            float k = k(max, 5.2f);
            float k2 = k(max - 0.02f, 4.4f);
            float f20 = ((0.07f * k * (1.0f - f(f19 / 0.32f))) + 1.0f) * bm.V1(f3, O, f18);
            float V1 = bm.V1(f, f4, f18);
            float V12 = bm.V1(f2, f5, f18);
            float g = g(f13 / 0.58f);
            float f21 = f13 / 0.5f;
            float B = m0c.B(k2, 0.09f, 1.0f, bm.V1(Math.min(min, f20 * 1.1f) * 0.8f, min, g(f21)));
            float M = bm.M(16.0f);
            if (f13 < 0.5f) {
                f6 = B;
                cos = bm.V1(V1 - (f20 * 0.35f), x2 - M, g(f21));
            } else {
                f6 = B;
                cos = x2 - (M * ((float) (Math.cos(((max * 3.141592653589793d) * 2.0d) * 2.6d) * Math.exp((-max) * 13.0f))));
            }
            float V13 = bm.V1((V1 - (f20 * 0.35f)) - f6, x, f((f13 - 0.16f) / 0.6f)) - (bm.M(5.0f) * k2);
            float V14 = bm.V1(V12, f16, g);
            float min2 = Math.min(V13, cos - f6);
            float f22 = f6 / 2.0f;
            RectF rectF = this.U;
            rectF.set(min2, V14 - f22, cos, V14 + f22);
            int f23 = fp2.f(f((f13 - 0.6f) / 0.4f), chatActivityEnterView.J0(p0c.Of), chatActivityEnterView.J0(p0c.Je));
            Paint paint3 = this.T;
            paint3.setColor(f23);
            paint3.setAlpha((int) (this.E * 1.0f));
            this.S.rewind();
            Path path = this.S;
            Path.Direction direction = Path.Direction.CW;
            path.addCircle(V1, V12, f20, direction);
            float f24 = cos - f22;
            if (f13 < 0.5f) {
                paint = paint3;
                float max2 = Math.max(bm.O(0.6f), 0.85f * f22 * ((float) Math.pow(1.0d - Math.pow(f21, 1.4d), 1.2d)));
                Path path2 = this.S;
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
                    path2.cubicTo(bm.V1(cos2, f26, 0.55f), bm.V1(sin, f28, 0.9f), bm.V1(f26, cos2, 0.3f), f28, f26, f28);
                    path2.cubicTo(bm.V1(f26, cos3, 0.3f), f28, bm.V1(cos3, f26, 0.55f), bm.V1(sin3, f28, 0.9f), cos3, sin3);
                    path2.lineTo(cos3, sin4);
                    float f29 = f27 + max2;
                    path2.cubicTo(bm.V1(cos3, f26, 0.55f), bm.V1(sin4, f29, 0.9f), bm.V1(f26, cos3, 0.3f), f29, f26, f29);
                    path2.cubicTo(bm.V1(f26, cos2, 0.3f), f29, bm.V1(cos2, f26, 0.55f), bm.V1(sin2, f29, 0.9f), cos2, sin2);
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
                chatActivityEnterView.i1.getLocationInWindow(iArr);
                rectF2.set(rectF);
                rectF2.offset(r2[0] - r9[0], r2[1] - r9[1]);
                vg9 vg9Var = chatActivityEnterView.i1;
                float g2 = (g(f19 / 0.5f) * 0.65f) + 0.35f;
                vg9Var.Q.set(rectF2);
                vg9Var.R = g2;
                vg9Var.invalidate();
            } else {
                this.S.addRoundRect(rectF, f22, f22, direction);
                vg9 vg9Var2 = chatActivityEnterView.i1;
                vg9Var2.Q.set(rectF);
                vg9Var2.R = -1.0f;
                vg9Var2.invalidate();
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
                int save = canvas2.save();
                float centerX = f10 - drawable.getBounds().centerX();
                float f32 = f9 - f2;
                if (z) {
                    float f33 = (fArr[3] - iArr5[0]) - drawable.getBounds().left;
                    float f34 = (fArr[4] - iArr5[1]) - drawable.getBounds().top;
                    f12 = f18;
                    centerX = bm.V1(centerX, f33, f12);
                    f32 = bm.V1(f32, f34, f12);
                } else {
                    f12 = f18;
                }
                canvas2.translate(centerX, f32);
                f11 = 1.0f;
                this.d0 = Math.min(this.d0, 1.0f - f12);
                Canvas canvas3 = canvas2;
                d(canvas3, drawable, drawable2, this.f, (int) (f31 * 255.0f));
                canvas3.restoreToCount(save);
            } else {
                f11 = 1.0f;
            }
            if (f13 >= f11) {
                vg9 vg9Var3 = chatActivityEnterView.i1;
                vg9Var3.Q.set(rectF2);
                vg9Var3.R = f11;
                vg9Var3.invalidate();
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
            int i = p0c.Of;
            paint.setColor(chatActivityEnterView.J0(i));
            this.h.d.setColor(fp2.p(chatActivityEnterView.J0(i), 38));
            this.n.d.setColor(fp2.p(chatActivityEnterView.J0(i), 76));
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
        /* JADX WARN: Removed duplicated region for block: B:194:0x067d  */
        /* JADX WARN: Removed duplicated region for block: B:199:0x0699  */
        /* JADX WARN: Removed duplicated region for block: B:216:0x081c  */
        /* JADX WARN: Removed duplicated region for block: B:233:0x0934  */
        /* JADX WARN: Removed duplicated region for block: B:241:0x0916  */
        /* JADX WARN: Removed duplicated region for block: B:271:0x0924  */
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
            zb2 G0;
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
            vg9 vg9Var;
            vg9 vg9Var2;
            boolean z2;
            float z3;
            l lVar;
            float f28;
            float f29;
            float B;
            ChatActivityEnterView chatActivityEnterView = ChatActivityEnterView.this;
            int[] iArr3 = chatActivityEnterView.R1;
            int[] iArr4 = chatActivityEnterView.Q1;
            Rect rect2 = chatActivityEnterView.H4;
            Paint paint3 = chatActivityEnterView.A4;
            if (this.O) {
                return;
            }
            if (this.P) {
                int i5 = ChatActivityEnterView.V7;
                Paint paint4 = chatActivityEnterView.Z5;
                if (chatActivityEnterView.X5) {
                    if (chatActivityEnterView.O5 != null) {
                        float currentAnimationTimeMillis = (chatActivityEnterView.M5 != 0.0f ? AnimationUtils.currentAnimationTimeMillis() - chatActivityEnterView.N5 : chatActivityEnterView.T5) / 1000.0f;
                        float i6 = Utilities.i((currentAnimationTimeMillis - 0.04f) / (chatActivityEnterView.M5 != 0.0f ? 0.12f : 0.2f), 1.0f, 0.0f);
                        float V1 = bm.V1(chatActivityEnterView.R5, chatActivityEnterView.S5, i6);
                        if (i6 < 1.0f) {
                            canvas.save();
                            canvas.translate(Math.min(currentAnimationTimeMillis, 0.09f) * chatActivityEnterView.M5, 0.0f);
                            canvas.clipRect(V1, chatActivityEnterView.Q5, chatActivityEnterView.P5 + chatActivityEnterView.O5.getWidth(), chatActivityEnterView.Q5 + chatActivityEnterView.O5.getHeight());
                            paint4.setAlpha((int) ((1.0f - ChatActivityEnterView.U2(0.015f, 0.09f, currentAnimationTimeMillis)) * 255.0f));
                            canvas.drawBitmap(chatActivityEnterView.O5, chatActivityEnterView.P5, chatActivityEnterView.Q5, paint4);
                            canvas.restore();
                        }
                    }
                    e7b e7bVar = chatActivityEnterView.L5;
                    if (e7bVar != null && e7bVar.b(canvas, 1.0f)) {
                        invalidate();
                    }
                }
                this.d = System.currentTimeMillis();
                return;
            }
            int measuredWidth = getMeasuredWidth() - bm.N(26.0f);
            int M2 = (int) (bm.M(170.0f) + 0.0f);
            this.K = chatActivityEnterView.k5 + measuredWidth;
            float f30 = M2;
            this.L = f30;
            float f31 = chatActivityEnterView.V4;
            float f32 = f31 <= 0.5f ? f31 / 0.5f : f31 <= 0.75f ? 1.0f - (((f31 - 0.5f) / 0.25f) * 0.1f) : (((f31 - 0.75f) / 0.25f) * 0.1f) + 0.9f;
            long currentTimeMillis = System.currentTimeMillis() - this.d;
            float f33 = this.b;
            float f34 = this.a;
            if (f33 != f34) {
                float f35 = this.c;
                f = 0.0f;
                float f36 = (currentTimeMillis * f35) + f34;
                this.a = f36;
                if (f35 > 0.0f) {
                    if (f36 > f33) {
                        this.a = f33;
                    }
                } else if (f36 < f33) {
                    this.a = f33;
                }
                invalidate();
            } else {
                f = 0.0f;
            }
            float interpolation = chatActivityEnterView.i5 ? a73.g.getInterpolation(1.0f - chatActivityEnterView.X4) * 0.7f : (chatActivityEnterView.X4 * 0.3f) + 0.7f;
            float f37 = this.s * this.a;
            float f38 = this.r;
            float f39 = (f37 + f38) * f32 * interpolation;
            float f40 = f;
            this.e = f40;
            float f41 = chatActivityEnterView.d5;
            float[] fArr2 = this.b0;
            if (f41 != f40) {
                i = 2;
                if (chatActivityEnterView.i1 != null) {
                    float f42 = f41 > 0.38f ? 1.0f : f41 / 0.38f;
                    iArr = iArr3;
                    if (f41 > 0.63f) {
                        f2 = f38;
                        B = 1.0f;
                        f28 = 0.0f;
                        f29 = 0.25f;
                    } else {
                        f2 = f38;
                        f28 = 0.0f;
                        f29 = 0.25f;
                        B = xu2.B(f41, 0.38f, 0.25f, 0.0f);
                    }
                    this.e = Math.max(f28, ((chatActivityEnterView.d5 - 0.38f) - f29) / 0.37f);
                    a73 a73Var = a73.j;
                    float interpolation2 = a73Var.getInterpolation(f42);
                    float interpolation3 = a73Var.getInterpolation(B);
                    this.e = a73Var.getInterpolation(this.e);
                    float M3 = bm.M(8.0f);
                    float z4 = ho4.z(1.0f, interpolation3, ((bm.M(16.0f) * interpolation2) + f39) - M3, M3);
                    f3 = interpolation3;
                    f5 = interpolation2;
                    f6 = 0.0f;
                    f7 = 0.0f;
                    iArr2 = iArr4;
                    f4 = z4;
                    f9 = 1.0f;
                    if (chatActivityEnterView.k0()) {
                        f10 = f9;
                        if (chatActivityEnterView.R6 > f7 && chatActivityEnterView.a5 == f7) {
                            float M4 = bm.M(19.0f);
                            if (chatActivityEnterView.I0(fArr2)) {
                                M4 = fArr2[i];
                            }
                            f11 = f5;
                            f4 = bm.V1(f4, M4, chatActivityEnterView.R6);
                            if (this.e <= 0.0f) {
                                f12 = f39;
                                paint3.setColor(fp2.f(this.e, chatActivityEnterView.J0(p0c.Of), chatActivityEnterView.J0(p0c.Vf)));
                            } else {
                                f12 = f39;
                                paint3.setColor(chatActivityEnterView.J0(p0c.Of));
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
                                rect2.set(i2 - bm.M(12.0f), M2 - bm.M(12.0f), bm.M(12.0f) + i2, bm.M(12.0f) + M2);
                                drawable2 = null;
                            } else {
                                float f43 = this.f;
                                f15 = 12.0f;
                                f16 = 150.0f;
                                if (f43 != 1.0f) {
                                    float f44 = (currentTimeMillis / 150.0f) + f43;
                                    this.f = f44;
                                    if (f44 > 1.0f) {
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
                                rect2.set(xr1.A(i7, i2, drawable), xr1.z(i7, M2, drawable), xr1.x(i7, i2, drawable), xr1.m(i7, M2, drawable));
                                if (drawable8 != null) {
                                    drawable8.setBounds(xr1.A(i7, i2, drawable8), xr1.z(i7, M2, drawable8), xr1.x(i7, i2, drawable8), xr1.m(i7, M2, drawable8));
                                }
                                drawable2 = drawable8;
                            }
                            Drawable drawable9 = drawable;
                            drawable9.setBounds(rect2);
                            z = this.x;
                            float f45 = chatActivityEnterView.c5;
                            if (z) {
                                float f46 = f45 - 0.01f;
                                chatActivityEnterView.c5 = f46;
                                if (f46 < 0.0f) {
                                    this.x = true;
                                    chatActivityEnterView.c5 = 0.0f;
                                }
                            } else {
                                float f47 = f45 + 0.01f;
                                chatActivityEnterView.c5 = f47;
                                if (f47 > 1.0f) {
                                    this.x = false;
                                    chatActivityEnterView.c5 = 1.0f;
                                }
                            }
                            e = nf6.e(360928);
                            pl0 pl0Var = this.n;
                            pl0 pl0Var2 = this.h;
                            if (e) {
                                c = 1;
                            } else {
                                pl0Var2.a = bm.M(47.0f);
                                c = 1;
                                pl0Var2.b = (bm.M(15.0f) * 0.6f) + bm.M(47.0f);
                                pl0Var.a = bm.M(50.0f);
                                pl0Var.b = (bm.M(f15) * 0.6f) + bm.M(50.0f);
                                pl0Var.f(currentTimeMillis);
                                pl0Var.e(pl0Var.t, 1.01f);
                                pl0Var2.f(currentTimeMillis);
                                pl0Var2.e(pl0Var2.t, 1.02f);
                            }
                            this.d = System.currentTimeMillis();
                            float f48 = chatActivityEnterView.X4;
                            float f49 = f48 <= 0.7f ? 1.0f : f48 / 0.7f;
                            if (chatActivityEnterView.E1) {
                                float f50 = chatActivityEnterView.a5;
                                if (f50 > 0.0f) {
                                    f18 = 1.0f;
                                    f19 = 1.0f - a73.g.getInterpolation(Math.min(1.0f, f50));
                                    f20 = (chatActivityEnterView.k0() ? f18 - chatActivityEnterView.R6 : f18) * f19;
                                    f21 = f18 - f11;
                                    f22 = f20 * f21 * f49;
                                    f23 = chatActivityEnterView.d5;
                                    if (f23 != 0.0f && chatActivityEnterView.i1 == null) {
                                        f22 *= f18 - Math.min(f18, f23);
                                    }
                                    if (chatActivityEnterView.i5) {
                                        float f51 = this.i0;
                                        if (f51 < 0.0f) {
                                            f51 = Math.min(chatActivityEnterView.X4, 0.999f);
                                            this.i0 = f51;
                                        }
                                        f22 *= c((1.0f - chatActivityEnterView.X4) / (1.0f - Math.max(0.0f, f51)));
                                    } else {
                                        this.i0 = -1.0f;
                                    }
                                    long uptimeMillis = SystemClock.uptimeMillis();
                                    c2 = (Build.VERSION.SDK_INT >= 33 || (lVar = chatActivityEnterView.D2) == null || !lVar.E0 || !p0c.I.o() || bm.B(chatActivityEnterView.J0(p0c.X5)) >= 0.5f || (!chatActivityEnterView.u3 && chatActivityEnterView.a5 == 0.0f && chatActivityEnterView.d5 == 0.0f && !chatActivityEnterView.i5)) ? (char) 0 : c;
                                    int i8 = ChatActivityEnterView.V7;
                                    G0 = chatActivityEnterView.G0();
                                    i3 = i2;
                                    if (c2 != 0 || G0 == null) {
                                        f24 = f49;
                                        if (this.e0 > 0.0f && G0 != null) {
                                            G0.invalidate();
                                        }
                                        this.e0 = 0.0f;
                                        this.g0 = 0L;
                                    } else {
                                        if (this.g0 == 0 || uptimeMillis - this.f0 > 300) {
                                            this.g0 = uptimeMillis;
                                            this.h0 = 1.0f;
                                            x1d x1dVar = chatActivityEnterView.M6;
                                            if (x1dVar == null) {
                                                x1dVar = new x1d();
                                                chatActivityEnterView.M6 = x1dVar;
                                            }
                                            if (G0.h == null) {
                                                G0.h = new n11((Object) chatActivityEnterView, (Object) G0, (byte) 20);
                                            }
                                            x1dVar.e = uptimeMillis;
                                            x1dVar.c = 0.0f;
                                            x1dVar.d = uptimeMillis;
                                            for (int i9 = 0; i9 < 160; i9++) {
                                                x1dVar.o[i9] = false;
                                            }
                                            x1dVar.u = 0L;
                                            x1dVar.p = 0.0f;
                                        }
                                        float min = Math.min(50.0f, Math.max(0.0f, uptimeMillis - this.f0));
                                        cq3 cq3Var = chatActivityEnterView.j1;
                                        if (cq3Var == null || !cq3Var.q() || chatActivityEnterView.E1) {
                                            f24 = f49;
                                        } else {
                                            f24 = f49;
                                            this.h0 = xr1.w(min, f16, this.h0, 0.0f);
                                        }
                                        float c4 = c(f22) * a73.g.getInterpolation(c((uptimeMillis - this.g0) / 200.0f)) * this.h0;
                                        if (c4 > 0.0f || this.e0 > 0.0f) {
                                            G0.invalidate();
                                        }
                                        this.e0 = c4;
                                        this.f0 = uptimeMillis;
                                    }
                                    if (nf6.e(360928) && f14 != 1.0f && ((f17 < 0.4f || (chatActivityEnterView.E1 && f20 > 0.01f)) && f24 > 0.0f && !chatActivityEnterView.i5)) {
                                        if (this.J) {
                                            float f52 = this.I;
                                            if (f52 != 1.0f) {
                                                float f53 = f52 + 0.04f;
                                                this.I = f53;
                                                if (f53 > 1.0f) {
                                                    this.I = 1.0f;
                                                }
                                            }
                                        }
                                        float f54 = this.Q;
                                        z2 = chatActivityEnterView.t1;
                                        z3 = ho4.z(!z2 ? 1.0f : 0.0f, f54, 0.18f, f54);
                                        this.Q = z3;
                                        if (Math.abs((!z2 ? 1.0f : 0.0f) - z3) > 0.01f) {
                                            invalidate();
                                        }
                                        if (!this.N && this.Q < 0.99f) {
                                            float interpolation4 = (1.0f - this.Q) * a73.g.getInterpolation(this.I);
                                            int save = canvas.save();
                                            float z5 = m0c.z(pl0Var.t, 1.4f, 0.878f, f20 * chatActivityEnterView.V4 * f21 * f24 * interpolation4);
                                            canvas.scale(z5, z5, i3 + chatActivityEnterView.k5, f30);
                                            pl0Var.a(i3 + chatActivityEnterView.k5, f30, canvas, pl0Var.d);
                                            canvas.restoreToCount(save);
                                            float z6 = m0c.z(pl0Var2.t, 1.4f, 0.926f, f20 * chatActivityEnterView.V4 * f21 * f24 * interpolation4);
                                            int save2 = canvas.save();
                                            canvas.scale(z6, z6, i3 + chatActivityEnterView.k5, f30);
                                            pl0Var2.a(i3 + chatActivityEnterView.k5, f30, canvas, pl0Var2.d);
                                            canvas.restoreToCount(save2);
                                        }
                                    }
                                    float max = (chatActivityEnterView.i5 || chatActivityEnterView.X4 >= 1.0f) ? f13 : Math.max(f13, bm.M(19.0f));
                                    if (this.N) {
                                        Drawable drawable10 = drawable2;
                                        f25 = f30;
                                        drawable3 = drawable10;
                                        i4 = i3;
                                        paint2 = paint;
                                    } else {
                                        paint2 = paint;
                                        paint2.setAlpha((int) (this.E * f10));
                                        if (chatActivityEnterView.V4 == 1.0f) {
                                            float f55 = chatActivityEnterView.d5;
                                            char c5 = (f55 == 0.0f || !chatActivityEnterView.J1 || chatActivityEnterView.d1 || (vg9Var2 = chatActivityEnterView.i1) == null || vg9Var2.S) ? (char) 0 : c;
                                            if (c5 == 0) {
                                                Drawable drawable11 = drawable2;
                                                f25 = f30;
                                                float f56 = f11;
                                                drawable5 = drawable9;
                                                if (f55 == 0.0f) {
                                                    drawable6 = drawable11;
                                                    rect = rect2;
                                                    c3 = c5;
                                                    f26 = f21;
                                                    f11 = f56;
                                                    f27 = 1.0f;
                                                    canvas.drawCircle(i3 + chatActivityEnterView.k5, f25, max, paint2);
                                                } else if (chatActivityEnterView.d1 || this.e <= 0.0f || (vg9Var = chatActivityEnterView.i1) == null || (chatActivityEnterView.J1 && vg9Var.S)) {
                                                    drawable6 = drawable11;
                                                    rect = rect2;
                                                    c3 = c5;
                                                    f26 = f21;
                                                    f11 = f56;
                                                    f27 = 1.0f;
                                                    canvas.drawCircle(i3 + chatActivityEnterView.k5, f25, (1.0f - this.e) * max, paint2);
                                                } else {
                                                    float f57 = f25 + max;
                                                    float f58 = f25 - max;
                                                    float f59 = i3 + chatActivityEnterView.k5;
                                                    float f60 = f59 + max;
                                                    float f61 = f59 - max;
                                                    drawable6 = drawable11;
                                                    f26 = f21;
                                                    f11 = f56;
                                                    int i10 = 0;
                                                    c3 = c5;
                                                    int i11 = 0;
                                                    for (View view = (View) vg9Var.getParent(); view != getParent(); view = (View) view.getParent()) {
                                                        i11 = (int) (view.getY() + i11);
                                                        i10 = (int) (view.getX() + i10);
                                                    }
                                                    float f62 = i11;
                                                    float y = (vg9Var.getY() + f62) - getY();
                                                    float y2 = ((vg9Var.getY() + vg9Var.getMeasuredHeight()) + f62) - getY();
                                                    float f63 = i10;
                                                    float x = (((vg9Var.getX() + vg9Var.getMeasuredWidth()) + f63) - getX()) - chatActivityEnterView.J;
                                                    float x2 = ((vg9Var.getX() + f63) - getX()) + chatActivityEnterView.J;
                                                    rect = rect2;
                                                    if (!chatActivityEnterView.d1) {
                                                        vg9Var.getMeasuredHeight();
                                                    }
                                                    float V12 = bm.V1(f58, y, this.e);
                                                    float V13 = bm.V1(f57, y2, this.e);
                                                    float V14 = bm.V1(f61, x2, this.e);
                                                    float V15 = bm.V1(f60, x, this.e);
                                                    RectF rectF = this.w;
                                                    rectF.set(V14, V12, V15, V13);
                                                    if (chatActivityEnterView.J1) {
                                                        getLocationInWindow(iArr2);
                                                        chatActivityEnterView.i1.getLocationInWindow(iArr);
                                                        rectF.offset(r2[0] - r4[0], r2[c] - r4[c]);
                                                        vg9 vg9Var3 = chatActivityEnterView.i1;
                                                        float f64 = this.e;
                                                        vg9Var3.Q.set(rectF);
                                                        vg9Var3.R = f64;
                                                        vg9Var3.invalidate();
                                                    } else {
                                                        chatActivityEnterView.i1.a(canvas, rectF, this.e);
                                                    }
                                                }
                                                if (c3 != 0) {
                                                    int save3 = canvas.save();
                                                    float f65 = f27 - f17;
                                                    canvas.translate(chatActivityEnterView.k5, 0.0f);
                                                    this.d0 = c((max - bm.M(19.0f)) / Math.max(f27, f2 - bm.M(19.0f)));
                                                    int f66 = (int) ho4.f(f27, f14, f65, 255.0f);
                                                    if (chatActivityEnterView.d5 != 0.0f && drawable5 == chatActivityEnterView.F4 && chatActivityEnterView.J1) {
                                                        float[] fArr3 = fArr;
                                                        if (chatActivityEnterView.I0(fArr3)) {
                                                            getLocationInWindow(this.c0);
                                                            int intrinsicWidth = drawable5.getIntrinsicWidth();
                                                            int intrinsicHeight = drawable5.getIntrinsicHeight();
                                                            float f67 = (fArr3[3] - r2[0]) - chatActivityEnterView.k5;
                                                            float f68 = fArr3[4] - r2[c];
                                                            Rect rect3 = rect;
                                                            float f69 = rect3.left;
                                                            float f70 = rect3.top;
                                                            float f71 = f11;
                                                            int round = Math.round(bm.V1(f69, f67, f71));
                                                            int round2 = Math.round(bm.V1(f70, f68, f71));
                                                            drawable5.setBounds(round, round2, intrinsicWidth + round, intrinsicHeight + round2);
                                                            this.d0 = f26;
                                                            f66 = (int) (f65 * 255.0f);
                                                        }
                                                    }
                                                    float f72 = this.Q;
                                                    if (f72 <= 0.01f || chatActivityEnterView.d5 != 0.0f) {
                                                        i4 = i3;
                                                        drawable3 = drawable6;
                                                        Drawable drawable12 = drawable5;
                                                        int i12 = f66;
                                                        drawable4 = drawable12;
                                                        d(canvas, drawable4, drawable3, this.f, i12);
                                                    } else {
                                                        float f73 = f66;
                                                        int i13 = (int) ((1.0f - f72) * f73);
                                                        Drawable drawable13 = drawable5;
                                                        drawable3 = drawable6;
                                                        d(canvas, drawable13, drawable3, this.f, i13);
                                                        float V16 = bm.V1(0.6f, 1.0f, this.Q) * bm.O(6.5f);
                                                        Paint paint5 = this.R;
                                                        paint5.setColor(-1);
                                                        paint5.setAlpha((int) (f73 * this.Q));
                                                        RectF rectF2 = bm.P;
                                                        i4 = i3;
                                                        float f74 = i4;
                                                        rectF2.set(f74 - V16, f25 - V16, f74 + V16, V16 + f25);
                                                        canvas.drawRoundRect(rectF2, bm.O(3.0f), bm.O(3.0f), paint5);
                                                        drawable4 = drawable13;
                                                    }
                                                    canvas.restoreToCount(save3);
                                                } else {
                                                    drawable4 = drawable5;
                                                    i4 = i3;
                                                    drawable3 = drawable6;
                                                }
                                                if (chatActivityEnterView.V4 != 1.0f) {
                                                    canvas.drawCircle(i4 + chatActivityEnterView.k5, f25, max, paint2);
                                                    float f75 = chatActivityEnterView.i5 ? 1.0f - chatActivityEnterView.X4 : 1.0f;
                                                    int save4 = canvas.save();
                                                    canvas.translate(chatActivityEnterView.k5, 0.0f);
                                                    this.d0 = c((max - bm.M(19.0f)) / Math.max(1.0f, f2 - bm.M(19.0f)));
                                                    d(canvas, drawable4, drawable3, this.f, (int) (f75 * 255.0f));
                                                    canvas.restoreToCount(save4);
                                                }
                                                this.M = max;
                                            }
                                            drawable5 = drawable9;
                                            e(canvas, i3 + chatActivityEnterView.k5, f30, f12, drawable5, drawable2);
                                            Drawable drawable14 = drawable2;
                                            f25 = f30;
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
                                        f25 = f30;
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
                            f20 = (chatActivityEnterView.k0() ? f18 - chatActivityEnterView.R6 : f18) * f19;
                            f21 = f18 - f11;
                            f22 = f20 * f21 * f49;
                            f23 = chatActivityEnterView.d5;
                            if (f23 != 0.0f) {
                                f22 *= f18 - Math.min(f18, f23);
                            }
                            if (chatActivityEnterView.i5) {
                            }
                            long uptimeMillis2 = SystemClock.uptimeMillis();
                            if (Build.VERSION.SDK_INT >= 33) {
                            }
                            int i82 = ChatActivityEnterView.V7;
                            G0 = chatActivityEnterView.G0();
                            i3 = i2;
                            if (c2 != 0) {
                            }
                            f24 = f49;
                            if (this.e0 > 0.0f) {
                                G0.invalidate();
                            }
                            this.e0 = 0.0f;
                            this.g0 = 0L;
                            if (nf6.e(360928)) {
                                if (this.J) {
                                }
                                float f542 = this.Q;
                                z2 = chatActivityEnterView.t1;
                                z3 = ho4.z(!z2 ? 1.0f : 0.0f, f542, 0.18f, f542);
                                this.Q = z3;
                                if (Math.abs((!z2 ? 1.0f : 0.0f) - z3) > 0.01f) {
                                }
                                if (!this.N) {
                                    float interpolation42 = (1.0f - this.Q) * a73.g.getInterpolation(this.I);
                                    int save5 = canvas.save();
                                    float z52 = m0c.z(pl0Var.t, 1.4f, 0.878f, f20 * chatActivityEnterView.V4 * f21 * f24 * interpolation42);
                                    canvas.scale(z52, z52, i3 + chatActivityEnterView.k5, f30);
                                    pl0Var.a(i3 + chatActivityEnterView.k5, f30, canvas, pl0Var.d);
                                    canvas.restoreToCount(save5);
                                    float z62 = m0c.z(pl0Var2.t, 1.4f, 0.926f, f20 * chatActivityEnterView.V4 * f21 * f24 * interpolation42);
                                    int save22 = canvas.save();
                                    canvas.scale(z62, z62, i3 + chatActivityEnterView.k5, f30);
                                    pl0Var2.a(i3 + chatActivityEnterView.k5, f30, canvas, pl0Var2.d);
                                    canvas.restoreToCount(save22);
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
                    float f452 = chatActivityEnterView.c5;
                    if (z) {
                    }
                    e = nf6.e(360928);
                    pl0 pl0Var3 = this.n;
                    pl0 pl0Var22 = this.h;
                    if (e) {
                    }
                    this.d = System.currentTimeMillis();
                    float f482 = chatActivityEnterView.X4;
                    if (f482 <= 0.7f) {
                    }
                    if (chatActivityEnterView.E1) {
                    }
                    f18 = 1.0f;
                    f19 = 1.0f;
                    f20 = (chatActivityEnterView.k0() ? f18 - chatActivityEnterView.R6 : f18) * f19;
                    f21 = f18 - f11;
                    f22 = f20 * f21 * f49;
                    f23 = chatActivityEnterView.d5;
                    if (f23 != 0.0f) {
                    }
                    if (chatActivityEnterView.i5) {
                    }
                    long uptimeMillis22 = SystemClock.uptimeMillis();
                    if (Build.VERSION.SDK_INT >= 33) {
                    }
                    int i822 = ChatActivityEnterView.V7;
                    G0 = chatActivityEnterView.G0();
                    i3 = i2;
                    if (c2 != 0) {
                    }
                    f24 = f49;
                    if (this.e0 > 0.0f) {
                    }
                    this.e0 = 0.0f;
                    this.g0 = 0L;
                    if (nf6.e(360928)) {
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
            f2 = f38;
            float f76 = chatActivityEnterView.a5;
            if (f76 != 0.0f) {
                if (chatActivityEnterView.E1) {
                    iArr2 = iArr4;
                    f9 = 0.0f;
                    f5 = 0.0f;
                    f4 = 0.0f;
                    f6 = 1.0f;
                    f3 = 0.0f;
                    f7 = 0.0f;
                } else {
                    float f77 = f76 > 0.6f ? 1.0f : f76 / 0.6f;
                    iArr2 = iArr4;
                    if (chatActivityEnterView.h0) {
                        f8 = 0.0f;
                    } else {
                        f8 = 0.0f;
                        f76 = xu2.B(f76, 0.6f, 0.4f, 0.0f);
                    }
                    a73 a73Var2 = a73.j;
                    f5 = a73Var2.getInterpolation(f77);
                    float interpolation5 = a73Var2.getInterpolation(f76);
                    if (!chatActivityEnterView.k0()) {
                        M = (bm.M(16.0f) * f5) + f39;
                    } else if (chatActivityEnterView.R6 > f8) {
                        float M5 = bm.M(19.0f);
                        if (chatActivityEnterView.I0(fArr2)) {
                            M5 = fArr2[i];
                        }
                        M = bm.V1(f39, M5, chatActivityEnterView.R6);
                    } else {
                        M = f39;
                    }
                    f4 = M * (1.0f - interpolation5);
                    if (nf6.e(360928)) {
                        float f78 = chatActivityEnterView.a5;
                        if (f78 > 0.6f) {
                            f3 = 0.0f;
                            float max2 = Math.max(0.0f, 1.0f - ((f78 - 0.6f) / 0.4f));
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
                float f4522 = chatActivityEnterView.c5;
                if (z) {
                }
                e = nf6.e(360928);
                pl0 pl0Var32 = this.n;
                pl0 pl0Var222 = this.h;
                if (e) {
                }
                this.d = System.currentTimeMillis();
                float f4822 = chatActivityEnterView.X4;
                if (f4822 <= 0.7f) {
                }
                if (chatActivityEnterView.E1) {
                }
                f18 = 1.0f;
                f19 = 1.0f;
                f20 = (chatActivityEnterView.k0() ? f18 - chatActivityEnterView.R6 : f18) * f19;
                f21 = f18 - f11;
                f22 = f20 * f21 * f49;
                f23 = chatActivityEnterView.d5;
                if (f23 != 0.0f) {
                }
                if (chatActivityEnterView.i5) {
                }
                long uptimeMillis222 = SystemClock.uptimeMillis();
                if (Build.VERSION.SDK_INT >= 33) {
                }
                int i8222 = ChatActivityEnterView.V7;
                G0 = chatActivityEnterView.G0();
                i3 = i2;
                if (c2 != 0) {
                }
                f24 = f49;
                if (this.e0 > 0.0f) {
                }
                this.e0 = 0.0f;
                this.g0 = 0L;
                if (nf6.e(360928)) {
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
            f4 = f39;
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
            float f45222 = chatActivityEnterView.c5;
            if (z) {
            }
            e = nf6.e(360928);
            pl0 pl0Var322 = this.n;
            pl0 pl0Var2222 = this.h;
            if (e) {
            }
            this.d = System.currentTimeMillis();
            float f48222 = chatActivityEnterView.X4;
            if (f48222 <= 0.7f) {
            }
            if (chatActivityEnterView.E1) {
            }
            f18 = 1.0f;
            f19 = 1.0f;
            f20 = (chatActivityEnterView.k0() ? f18 - chatActivityEnterView.R6 : f18) * f19;
            f21 = f18 - f11;
            f22 = f20 * f21 * f49;
            f23 = chatActivityEnterView.d5;
            if (f23 != 0.0f) {
            }
            if (chatActivityEnterView.i5) {
            }
            long uptimeMillis2222 = SystemClock.uptimeMillis();
            if (Build.VERSION.SDK_INT >= 33) {
            }
            int i82222 = ChatActivityEnterView.V7;
            G0 = chatActivityEnterView.G0();
            i3 = i2;
            if (c2 != 0) {
            }
            f24 = f49;
            if (this.e0 > 0.0f) {
            }
            this.e0 = 0.0f;
            this.g0 = 0L;
            if (nf6.e(360928)) {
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
            super.onMeasure(i, View.MeasureSpec.makeMeasureSpec(bm.M(194.0f), TLObject.FLAG_30));
            float measuredWidth = getMeasuredWidth() * 0.35f;
            if (measuredWidth > bm.M(140.0f)) {
                measuredWidth = bm.M(140.0f);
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
    /* compiled from: r8-map-id-966ff092c166fcf646599837fc6418284695b081f7ae8b15f032729deb3f92b2 */
    public class SlideTextView extends View {
        public StaticLayout E;
        public StaticLayout F;
        public boolean G;
        public boolean H;
        public final Rect I;
        public tx9 J;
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
            boolean z = bm.q.x <= bm.M(320.0f);
            this.L = z;
            TextPaint textPaint = new TextPaint(1);
            this.a = textPaint;
            textPaint.setTextSize(bm.M(z ? 13.0f : 15.0f));
            TextPaint textPaint2 = new TextPaint(1);
            this.b = textPaint2;
            nu9.p(textPaint2, bm.M(15.0f));
            int i = p0c.Fl;
            int i2 = ChatActivityEnterView.V7;
            paint.setColor(ChatActivityEnterView.this.J0(i));
            paint.setStyle(Paint.Style.STROKE);
            paint.setStrokeWidth(bm.O(z ? 1.0f : 1.6f));
            paint.setStrokeCap(Paint.Cap.ROUND);
            paint.setStrokeJoin(Paint.Join.ROUND);
            String M0 = wi6.M0(2131744868, null);
            this.d = M0;
            String M02 = wi6.M0(2131752564, "Cancel");
            this.e = M02;
            this.x = M0.toLowerCase().indexOf(M02.toLowerCase());
            b();
        }

        public final void a() {
            this.r = 1.0f;
        }

        public final void b() {
            int i = p0c.Yf;
            int i2 = ChatActivityEnterView.V7;
            ChatActivityEnterView chatActivityEnterView = ChatActivityEnterView.this;
            int J0 = chatActivityEnterView.J0(i);
            TextPaint textPaint = this.a;
            textPaint.setColor(J0);
            int i3 = p0c.Xf;
            int J02 = chatActivityEnterView.J0(i3);
            this.b.setColor(J02);
            textPaint.getAlpha();
            this.s = r4.getAlpha();
            tx9 g0 = p0c.g0(bm.M(60.0f), 0, fp2.p(chatActivityEnterView.J0(i3), 26));
            this.J = g0;
            g0.setCallback(this);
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
            tx9 tx9Var = this.J;
            if (tx9Var != null) {
                tx9Var.jumpToCurrentState();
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
                int M2 = bm.M(16.0f) + staticLayout.getWidth();
                int J0 = (bm.B(chatActivityEnterView.J0(p0c.X5)) >= 0.5f || (lVar = chatActivityEnterView.D2) == null) ? chatActivityEnterView.J0(p0c.Yf) : lVar.s.getColor();
                TextPaint textPaint = this.a;
                textPaint.setColor(J0);
                textPaint.setAlpha((int) ((1.0f - this.n) * Color.alpha(J0) * this.r));
                this.b.setAlpha((int) (this.s * this.n));
                int color = textPaint.getColor();
                Paint paint = this.c;
                paint.setColor(color);
                boolean z = this.L;
                if (z) {
                    this.w = bm.M(16.0f);
                } else {
                    System.currentTimeMillis();
                    System.currentTimeMillis();
                    if (this.n == 0.0f && this.r > 0.8f) {
                        float currentTimeMillis = (System.currentTimeMillis() % 2000) / 2000.0f;
                        this.w = (-bm.M(6.0f)) * (currentTimeMillis < 0.5f ? (currentTimeMillis * 4.0f) - 1.0f : 3.0f - (currentTimeMillis * 4.0f));
                    }
                }
                int i4 = this.x;
                boolean z2 = i4 >= 0;
                int M3 = bm.M(5.0f) + ((int) ((getMeasuredWidth() - this.f) / 2.0f));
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
                float M4 = (((((1.0f - f10) * f9) * this.r) + f8) - (f * f10)) + bm.M(16.0f);
                float M5 = z2 ? 0.0f : this.n * bm.M(12.0f);
                if (this.n != 1.0f) {
                    int translationX = (int) ((chatActivityEnterView.C2.getTranslationX() * 0.3f) + ((1.0f - this.r) * ((-getMeasuredWidth()) / 4)));
                    Paint paint2 = chatActivityEnterView.o7 ? chatActivityEnterView.m7 : null;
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
                    e02 e02Var = chatActivityEnterView.Z0;
                    canvas2.clipRect((e02Var == null ? 0.0f : e02Var.getLeftProperty()) + bm.M(f7), 0.0f, getMeasuredWidth(), getMeasuredHeight());
                    canvas2.save();
                    int i5 = (int) f6;
                    canvas2.translate((i5 - bm.M(z ? 7.0f : 10.0f)) + i2, f3);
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
                    M = (f6 + f2) - (bm.M(f4) * this.n);
                } else {
                    measuredHeight -= bm.M(12.0f) - f3;
                    M = i;
                }
                Rect rect = this.I;
                rect.set((int) M, (int) measuredHeight, (int) (this.F.getWidth() + M), (int) (this.F.getHeight() + measuredHeight));
                rect.inset(-bm.M(f4), -bm.M(f4));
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
                    path.setLastPoint(bm.O(2.5f), f - bm.O(3.12f));
                    this.y.lineTo(0.0f, f);
                    this.y.lineTo(bm.O(2.5f), bm.O(3.12f) + f);
                } else {
                    float f2 = measuredHeight2;
                    path.setLastPoint(bm.O(4.0f), f2 - bm.O(5.0f));
                    this.y.lineTo(0.0f, f2);
                    this.y.lineTo(bm.O(4.0f), bm.O(5.0f) + f2);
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
                    chatActivityEnterView.O3.u1(5, 0, chatActivityEnterView.P ? Integer.MAX_VALUE : 0, chatActivityEnterView.l7, 0L, true);
                    cy1 cy1Var = chatActivityEnterView.K0;
                    chatActivityEnterView.l7 = 0L;
                    cy1Var.setEffect(0L);
                } else {
                    chatActivityEnterView.O3.j0(0);
                    MediaController.y().A0(0, 0, false, chatActivityEnterView.P);
                }
                chatActivityEnterView.Q3 = null;
                chatActivityEnterView.S3 = null;
                chatActivityEnterView.T3 = null;
                chatActivityEnterView.X1 = 0L;
                chatActivityEnterView.u3 = false;
                uz6 e0 = uz6.e0(chatActivityEnterView.R);
                long j2 = chatActivityEnterView.F3;
                zv1 zv1Var = chatActivityEnterView.E3;
                if (zv1Var != null && zv1Var.y4) {
                    j = zv1Var.c();
                }
                e0.F1(j2, j, null);
                chatActivityEnterView.C2(2, true);
                chatActivityEnterView.Q(true);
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

    public ChatActivityEnterView(Activity activity, oya oyaVar, zv1 zv1Var, boolean z, k0c k0cVar) {
        super(activity);
        byte b;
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
        byte b2 = 1;
        this.K = true;
        int i2 = znc.t0;
        this.R = i2;
        this.S = k5.a(i2);
        this.U = 1;
        this.d0 = -1;
        this.S7 = 1;
        this.y0 = true;
        this.z0 = true;
        this.A0 = true;
        this.C0 = new HashMap();
        this.D0 = false;
        this.E0 = false;
        this.q1 = new ow1(this, (byte) 28);
        this.z1 = 1.0f;
        this.C1 = new SparseArray();
        this.N1 = new Paint(1);
        this.Q1 = new int[2];
        this.R1 = new int[2];
        this.W1 = new vc(this, (byte) 19);
        this.k2 = 1.0f;
        this.U2 = -1;
        this.Y2 = true;
        this.s3 = -1.0f;
        this.t3 = bm.M(80.0f);
        this.C3 = new int[2];
        this.N3 = true;
        this.d4 = -1;
        this.f4 = true;
        this.g4 = new ey1(this, (byte) 0);
        this.h4 = new pg0(this);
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
        this.y5 = new nm5((byte) 15);
        this.Z5 = new Paint(2);
        this.b6 = new ow1(this, (byte) 5);
        this.e6 = 1.0f;
        this.f6 = 1.0f;
        this.g6 = 1.0f;
        this.i6 = true;
        this.l6 = new Paint();
        this.m6 = 1.0f;
        this.o6 = new ow1(this, (byte) 7);
        this.r6 = true;
        this.z6 = -1;
        this.H6 = new int[2];
        this.I6 = new int[2];
        this.J6 = new RectF();
        this.L6 = new RectF();
        this.N6 = new RectF();
        this.W6 = new ow1(this, (byte) 11);
        this.X6 = new ey1(this, (byte) 2);
        this.b7 = new float[2];
        this.c7 = new float[2];
        this.d7 = new int[2];
        this.g7 = new gp2[1];
        this.T7 = 1;
        this.p7 = new ArrayList();
        this.w7 = -1;
        Paint paint = new Paint(1);
        this.B7 = paint;
        LinearGradient linearGradient = new LinearGradient(0.0f, 0.0f, 0.0f, 16.0f, new int[]{-1, 16777215}, new float[]{0.0f, 1.0f}, Shader.TileMode.CLAMP);
        this.C7 = linearGradient;
        this.D7 = new Matrix();
        a73 a73Var = a73.h;
        this.E7 = new gn(this, 0L, 280L, a73Var);
        this.F7 = new gn(this, 0L, 280L, a73Var);
        paint.setXfermode(new PorterDuffXfermode(PorterDuff.Mode.DST_OUT));
        paint.setShader(linearGradient);
        a73 a73Var2 = bd2.V;
        this.I7 = new ob4(0, this, a73Var2, 250L);
        this.J7 = new mn0(1, this, a73Var2, 250L, false);
        this.K7 = new mn0(2, this, a73Var, 320L, false);
        this.L7 = new mn0(3, this, a73Var, 320L, false);
        this.P7 = new int[2];
        this.Q7 = new int[2];
        this.K4 = k0cVar;
        this.L4 = z;
        this.X2 = z && !bm.E && (zv1Var == null || !zv1Var.isInBubbleMode());
        Paint paint2 = new Paint(1);
        this.F2 = paint2;
        paint2.setColor(J0(p0c.Mf));
        setFocusable(true);
        setFocusableInTouchMode(true);
        setWillNotDraw(false);
        setClipChildren(false);
        xw7.f(this.R).b(this, xw7.n2);
        xw7.f(this.R).b(this, xw7.q2);
        xw7.f(this.R).b(this, xw7.r2);
        xw7.f(this.R).b(this, xw7.o2);
        xw7.f(this.R).b(this, xw7.c6);
        xw7.f(this.R).b(this, xw7.p2);
        xw7.f(this.R).b(this, xw7.m2);
        xw7.f(this.R).b(this, xw7.s);
        xw7.f(this.R).b(this, xw7.t2);
        xw7.f(this.R).b(this, xw7.v2);
        xw7.f(this.R).b(this, xw7.g2);
        xw7.f(this.R).b(this, xw7.B0);
        xw7.f(this.R).b(this, xw7.K);
        xw7.f(this.R).b(this, xw7.p1);
        xw7.f(this.R).b(this, xw7.u2);
        xw7.f(this.R).b(this, xw7.U2);
        xw7.f(this.R).b(this, xw7.b3);
        xw7.f(this.R).b(this, xw7.n5);
        xw7.f(this.R).b(this, xw7.W3);
        xw7.e().b(this, xw7.q4);
        this.D3 = activity;
        this.E3 = zv1Var;
        if (zv1Var != null) {
            this.v3 = zv1Var.getClassGuid();
        }
        this.b2 = oyaVar;
        this.c2 = oyaVar;
        oyaVar.setDelegate(this);
        this.q3 = pk7.e1().getBoolean("send_by_enter", false);
        sx1 sx1Var = new sx1(this, activity, (byte) 0);
        this.o2 = sx1Var;
        sx1Var.setClipChildren(false);
        sx1Var.setClipToPadding(false);
        sx1Var.setPadding(0, bm.M(1.0f), 0, 0);
        addView(sx1Var, o6f.d(-1, -2.0f, 83, 0.0f, 1.0f, 0.0f, 0.0f));
        sx1 sx1Var2 = new sx1(this, activity, b2);
        this.n2 = sx1Var2;
        sx1Var2.setClipChildren(false);
        sx1Var.addView(sx1Var2, o6f.d(-1, -2.0f, 80, 0.0f, 0.0f, 44.0f, 0.0f));
        ux1 ux1Var = new ux1(this, activity);
        this.R0 = ux1Var;
        ux1Var.setContentDescription(wi6.M0(2131754880, null));
        ux1Var.setFocusable(true);
        int M = bm.M(7.5f);
        ux1Var.setPadding(M, M, M, M);
        int i3 = p0c.Fl;
        PorterDuff.Mode mode = PorterDuff.Mode.SRC_IN;
        r1c.s(ux1Var, i3, k0cVar, mode);
        int i4 = p0c.c6;
        int J0 = J0(i4);
        float M2 = bm.M(19.0f);
        int M3 = bm.M(1.0f);
        int M4 = bm.M(3.0f);
        ux1Var.setBackground(p0c.U(M2, J0, M3, M4, M3, M4));
        byte b3 = 3;
        ux1Var.setOnClickListener(new rw1(this, b3));
        sx1Var2.addView(ux1Var, o6f.d(44, 44.0f, 83, 2.0f, 0.0f, 0.0f, 0.0f));
        O1(false, false);
        ImageView imageView = new ImageView(activity);
        this.S0 = imageView;
        ImageView.ScaleType scaleType = ImageView.ScaleType.CENTER;
        imageView.setScaleType(scaleType);
        imageView.setImageResource(R.drawable.menu_delete_old);
        r1c.s(imageView, i3, k0cVar, mode);
        int J02 = J0(i4);
        float M5 = bm.M(19.0f);
        int M6 = bm.M(1.0f);
        int M7 = bm.M(3.0f);
        imageView.setBackground(p0c.U(M5, J02, M6, M7, M6, M7));
        imageView.setVisibility(8);
        imageView.setContentDescription(wi6.M0(2131754023, null));
        imageView.setOnClickListener(new cd1((Object) this, (Object) k0cVar, (byte) 10));
        sx1Var2.addView(imageView, o6f.d(44, 44.0f, 83, 2.0f, 0.0f, 0.0f, 0.0f));
        if (z) {
            int i5 = zv1Var != null ? zv1Var.h4 : -1;
            d1c d1cVar = new d1c(b3, activity, this);
            this.e2 = d1cVar;
            d1cVar.setOrientation(0);
            d1cVar.setEnabled(false);
            d1cVar.setClipChildren(false);
            sx1Var2.addView(d1cVar, o6f.d(-2, 44.0f, 85, 0.0f, 0.0f, 44.0f, 0.0f));
            if (i5 != 9) {
                ImageView imageView2 = new ImageView(activity);
                this.x2 = imageView2;
                s63 s63Var = new s63(activity, R.drawable.input_notify_on);
                this.f0 = s63Var;
                imageView2.setImageDrawable(s63Var);
                this.f0.a(this.V2, false);
                if (this.V2) {
                    str = "AccDescrChanSilentOn";
                    i = 2131754902;
                } else {
                    str = "AccDescrChanSilentOff";
                    i = 2131754903;
                }
                imageView2.setContentDescription(wi6.M0(i, str));
                r1c.s(imageView2, i3, k0cVar, PorterDuff.Mode.MULTIPLY);
                imageView2.setScaleType(scaleType);
                tx9 d0 = p0c.d0(J0(i4), 1, -1);
                n1c M8 = r1c.M(i4);
                imageView2.setBackground(d0);
                r1c.j(imageView2, d0, null, M8, k0cVar);
                imageView2.setVisibility((!this.W2 || ((xz1Var = this.O3) != null && xz1Var.M())) ? 8 : 0);
                d1cVar.addView(imageView2, o6f.o(44, 44));
                imageView2.setOnClickListener(new vx1(this, zv1Var, activity));
            }
            wx1 wx1Var = new wx1(this, activity, (byte) 0);
            this.g2 = wx1Var;
            wx1Var.setScaleType(scaleType);
            r1c.s(wx1Var, i3, k0cVar, PorterDuff.Mode.MULTIPLY);
            wx1Var.setImageResource(R.drawable.msg_input_attach2);
            tx9 d02 = p0c.d0(J0(i4), 1, -1);
            n1c M9 = r1c.M(i4);
            wx1Var.setBackground(d02);
            r1c.j(wx1Var, d02, null, M9, k0cVar);
            sx1Var2.addView(wx1Var, o6f.e(44, 44, 85));
            b = 4;
            wx1Var.setOnClickListener(new rw1(this, b));
            wx1Var.setContentDescription(wi6.M0(2131754917, null));
            y2(1);
        } else {
            b = 4;
        }
        ImageView imageView3 = new ImageView(activity);
        this.i2 = imageView3;
        sc scVar = new sc(activity);
        this.h2 = scVar;
        imageView3.setImageDrawable(scVar);
        imageView3.setScaleType(scaleType);
        PorterDuff.Mode mode2 = PorterDuff.Mode.MULTIPLY;
        r1c.s(imageView3, i3, k0cVar, mode2);
        tx9 d03 = p0c.d0(J0(i4), 1, bm.M(16.0f));
        n1c M10 = r1c.M(i4);
        imageView3.setBackground(d03);
        r1c.j(imageView3, d03, null, M10, k0cVar);
        sx1Var.addView(imageView3, o6f.d(44, 44.0f, 51, 0.0f, 1.0f, 0.0f, 0.0f));
        imageView3.setContentDescription(wi6.M0(2131755003, null));
        cdf.a(imageView3);
        imageView3.setOnClickListener(new rw1(this, (byte) 5));
        imageView3.setVisibility(8);
        imageView3.setAlpha(0.0f);
        imageView3.setScaleX(0.6f);
        imageView3.setScaleY(0.6f);
        ImageView imageView4 = new ImageView(activity);
        this.j2 = imageView4;
        imageView4.setImageResource(R.drawable.iv_fullscreen);
        imageView4.setScaleType(scaleType);
        r1c.s(imageView4, i3, k0cVar, mode2);
        tx9 d04 = p0c.d0(J0(i4), 1, bm.M(16.0f));
        n1c M11 = r1c.M(i4);
        imageView4.setBackground(d04);
        r1c.j(imageView4, d04, null, M11, k0cVar);
        sx1Var.addView(imageView4, o6f.d(44, 44.0f, 53, 0.0f, 1.0f, 0.0f, 0.0f));
        imageView4.setContentDescription(wi6.M0(2131754018, null));
        cdf.a(imageView4);
        imageView4.setOnClickListener(new rw1(this, (byte) 6));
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
        r1c.s(imageView5, p0c.Ql, k0cVar, mode);
        sx1Var.addView(imageView5, o6f.e(44, 44, 85));
        sx1 sx1Var3 = new sx1(this, activity, (byte) 2);
        this.p2 = sx1Var3;
        sx1Var3.setClipChildren(false);
        sx1Var3.setClipToPadding(false);
        sx1Var.addView(sx1Var3, o6f.e(100, 44, 85));
        a aVar = new a(this, activity, k0cVar);
        this.a1 = aVar;
        aVar.setSoundEffectsEnabled(false);
        sx1Var3.addView(aVar, o6f.e(44, 44, 85));
        aVar.setFocusable(true);
        aVar.setImportantForAccessibility(1);
        Drawable mutate = getResources().getDrawable(R.drawable.input_mic).mutate();
        this.B4 = mutate;
        r1c.x(this, mutate, i3, k0cVar, mode2);
        Drawable mutate2 = getResources().getDrawable(R.drawable.input_video).mutate();
        this.C4 = mutate2;
        r1c.x(this, mutate2, i3, k0cVar, mode2);
        ay1 ay1Var = new ay1(this, activity);
        this.c1 = ay1Var;
        ay1Var.setImportantForAccessibility(2);
        int M12 = bm.M(10.0f);
        ay1Var.setPadding(M12, M12, M12, M12);
        aVar.addView(ay1Var, o6f.c(44.0f, 44));
        ImageView imageView6 = new ImageView(activity);
        this.Q0 = imageView6;
        imageView6.setVisibility(b);
        imageView6.setScaleType(ImageView.ScaleType.CENTER_INSIDE);
        by1 by1Var = new by1();
        this.E2 = by1Var;
        imageView6.setImageDrawable(by1Var);
        imageView6.setContentDescription(wi6.M0(2131752564, "Cancel"));
        imageView6.setSoundEffectsEnabled(false);
        imageView6.setScaleX(0.1f);
        imageView6.setScaleY(0.1f);
        imageView6.setAlpha(0.0f);
        tx9 d05 = p0c.d0(J0(i4), 1, -1);
        n1c M13 = r1c.M(i4);
        imageView6.setBackground(d05);
        r1c.j(imageView6, d05, null, M13, k0cVar);
        sx1Var3.addView(imageView6, o6f.e(44, 44, 85));
        imageView6.setOnClickListener(new rw1(this, (byte) 11));
        cy1 cy1Var = new cy1(this, activity, c() ? R.drawable.input_schedule : R.drawable.send_plane_24, k0cVar);
        this.K0 = cy1Var;
        cy1Var.setVisibility(b);
        cy1Var.setContentDescription(wi6.M0(2131745224, null));
        byte b4 = 0;
        cy1Var.setSoundEffectsEnabled(false);
        cy1Var.setScaleX(0.1f);
        cy1Var.setScaleY(0.1f);
        cy1Var.setAlpha(0.0f);
        sx1Var3.addView(cy1Var, o6f.e(100, 44, 85));
        cy1Var.setOnClickListener(new rw1(this, (byte) 12));
        cy1Var.setOnLongClickListener(new jx1(this, b4));
        if (bm.E1()) {
            sx1Var3.setOnLongClickListener(new jx1(this, b4));
        }
        kfa kfaVar = new kfa(activity, k0cVar);
        this.J0 = kfaVar;
        kfaVar.setVisibility(b);
        kfaVar.setOnClickListener(new rw1(this, (byte) 17));
        sx1Var3.addView(kfaVar, o6f.e(44, 44, 85));
        c02 c02Var = new c02(activity);
        xxa xxaVar = (xxa) c02Var.c;
        this.G0 = c02Var;
        xxaVar.setTextSize(16);
        c02Var.invalidate();
        c02Var.setVisibility(b);
        c02Var.setSoundEffectsEnabled(false);
        c02Var.setScaleX(0.1f);
        c02Var.setScaleY(0.1f);
        c02Var.setAlpha(0.0f);
        c02Var.setPadding(bm.M(14.0f), 0, bm.M(14.0f), 0);
        xxaVar.setGravity(21);
        c02Var.invalidate();
        xxaVar.setTextColor(J0(i3));
        c02Var.invalidate();
        sx1Var3.addView(c02Var, o6f.e(74, 44, 85));
        c02Var.setOnClickListener(new rw1(this, (byte) 20));
        c02Var.setOnLongClickListener(new jx1(this, b2));
        SharedPreferences d1 = pk7.d1();
        this.m3 = d1.getInt("kbd_height", bm.M(200.0f));
        this.n3 = d1.getInt("kbd_height_land3", bm.M(200.0f));
        X1(false, false);
        Q(false);
        K();
        c0();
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
        bn[] bnVarArr;
        boolean z;
        int i2;
        int i3;
        TLRPC.ChatFull N0;
        TLRPC.TL_messages_stickerSet b0;
        Object obj;
        int i4;
        ArrayList<TLRPC.Document> arrayList;
        ArrayList<TLRPC.Document> arrayList2;
        Object obj2;
        ArrayList<TLRPC.Document> arrayList3;
        boolean z2 = false;
        if (charSequence != null && eVar != null && !znc.h(i).p() && znc.h(i).e() != j && (charSequence instanceof Spanned) && (bnVarArr = (bn[]) ((Spanned) charSequence).getSpans(0, charSequence.length(), bn.class)) != null) {
            int i5 = 0;
            while (i5 < bnVarArr.length) {
                bn bnVar = bnVarArr[i5];
                if (bnVar != null) {
                    TLRPC.Document document = bnVar.document;
                    if (document == null) {
                        i3 = i;
                        document = qm.e(i3, bnVar.getDocumentId());
                    } else {
                        i3 = i;
                    }
                    long documentId = bnVarArr[i5].getDocumentId();
                    if (document == null) {
                        ArrayList u0 = uz6.e0(i3).u0(5);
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
                        ArrayList arrayList5 = uz6.e0(i3).t0[1];
                        int size3 = arrayList5.size();
                        ?? r11 = z;
                        ?? r5 = arrayList5;
                        while (r11 < size3) {
                            Object obj4 = r5.get(r11);
                            int i8 = r11 + 1;
                            TLRPC.StickerSetCovered stickerSetCovered = (TLRPC.StickerSetCovered) obj4;
                            if (stickerSetCovered != null && (arrayList2 = stickerSetCovered.covers) != null && !arrayList2.isEmpty()) {
                                ArrayList<TLRPC.Document> arrayList6 = stickerSetCovered.covers;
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
                                if (stickerSetCovered instanceof TLRPC.TL_stickerSetFullCovered) {
                                    arrayList = ((TLRPC.TL_stickerSetFullCovered) stickerSetCovered).documents;
                                } else {
                                    if ((stickerSetCovered instanceof TLRPC.TL_stickerSetNoCovered) && stickerSetCovered.set != null) {
                                        TLRPC.TL_inputStickerSetID tL_inputStickerSetID = new TLRPC.TL_inputStickerSetID();
                                        tL_inputStickerSetID.id = stickerSetCovered.set.id;
                                        TLRPC.TL_messages_stickerSet o0 = uz6.e0(i3).o0(tL_inputStickerSetID, true);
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
                    if (document != null && (N0 = pk7.u1(i3).N0(-j)) != null && N0.emojiset != null && (b0 = uz6.e0(i3).b0(N0.emojiset)) != null) {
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
                    if (document == null || !fc7.w3(document)) {
                        j41.b0(eVar).r(document, bm.W2(wi6.M0(2131743341, "UnlockPremiumEmojiHint")), wi6.M0(2131746627, "PremiumMore"), new hh0(eVar, (byte) 1)).j();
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

    public static int Q2(int[] iArr, int i) {
        for (int i2 = 0; i2 < 7; i2++) {
            if (i <= iArr[i2]) {
                return i2;
            }
        }
        return 7;
    }

    public static float R2(int i) {
        int i2 = i * 668265261;
        int i3 = (i2 ^ (i2 >>> 15)) * (-2048144789);
        return ((i3 ^ (i3 >>> 13)) >>> 8) / 1.6777216E7f;
    }

    public static int S2(int i) {
        return (Color.blue(i) + ((Color.green(i) * 6) + (Color.red(i) * 3))) / 10;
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

    public static float U2(float f, float f2, float f3) {
        float i = Utilities.i((f3 - f) / (f2 - f), 1.0f, 0.0f);
        return m0c.B(i, 2.0f, 3.0f, i * i);
    }

    public static float V2(float f, float f2, float f3, float f4, float f5, float f6) {
        return m0c.z(f6, 0.2f, 0.9f, Utilities.i((((float) Math.hypot(f3 - f, f4 - f2)) / Math.max(1.0f, Math.abs(f5))) * 1.1f, 0.6f, 0.26f));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public fc7 getThreadMessage() {
        zv1 zv1Var = this.E3;
        if (zv1Var != null) {
            return zv1Var.n4;
        }
        return null;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public int getThreadMessageId() {
        fc7 fc7Var;
        zv1 zv1Var = this.E3;
        if (zv1Var == null || (fc7Var = zv1Var.n4) == null) {
            return 0;
        }
        return fc7Var.i1();
    }

    private String getTopicKeyString() {
        zv1 zv1Var = this.E3;
        if (zv1Var == null || !zv1Var.y4) {
            return String.valueOf(this.F3);
        }
        return this.F3 + "_" + zv1Var.c();
    }

    public static CharSequence r(ArrayList arrayList, CharSequence charSequence, Paint.FontMetricsInt fontMetricsInt) {
        boolean z;
        boolean z2;
        Collections.sort(arrayList, uz6.g2);
        SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder(ls4.a(charSequence, false));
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
                            flc flcVar = new flc("" + ((TLRPC.TL_inputMessageEntityMentionName) messageEntity).user_id.user_id, 3, null);
                            int i2 = messageEntity.offset;
                            spannableStringBuilder.setSpan(flcVar, i2, messageEntity.length + i2, 33);
                        } else if (messageEntity instanceof TLRPC.TL_messageEntityMentionName) {
                            if (messageEntity.offset + messageEntity.length < spannableStringBuilder.length() && spannableStringBuilder.charAt(messageEntity.offset + messageEntity.length) == ' ') {
                                messageEntity.length++;
                            }
                            flc flcVar2 = new flc("" + ((TLRPC.TL_messageEntityMentionName) messageEntity).user_id, 3, null);
                            int i3 = messageEntity.offset;
                            spannableStringBuilder.setSpan(flcVar2, i3, messageEntity.length + i3, 33);
                        } else if (messageEntity instanceof TLRPC.TL_messageEntityCode) {
                            gzb gzbVar = new gzb();
                            gzbVar.a |= 4;
                            hzb hzbVar = new hzb(gzbVar, 0);
                            int i4 = messageEntity.offset;
                            uz6.f(hzbVar, i4, messageEntity.length + i4, spannableStringBuilder, true);
                        } else if (!(messageEntity instanceof TLRPC.TL_messageEntityPre)) {
                            if (messageEntity instanceof TLRPC.TL_messageEntityBold) {
                                gzb gzbVar2 = new gzb();
                                gzbVar2.a |= 1;
                                hzb hzbVar2 = new hzb(gzbVar2, 0);
                                int i5 = messageEntity.offset;
                                uz6.f(hzbVar2, i5, messageEntity.length + i5, spannableStringBuilder, true);
                            } else if (messageEntity instanceof TLRPC.TL_messageEntityItalic) {
                                gzb gzbVar3 = new gzb();
                                gzbVar3.a |= 2;
                                hzb hzbVar3 = new hzb(gzbVar3, 0);
                                int i6 = messageEntity.offset;
                                uz6.f(hzbVar3, i6, messageEntity.length + i6, spannableStringBuilder, true);
                            } else if (messageEntity instanceof TLRPC.TL_messageEntityStrike) {
                                gzb gzbVar4 = new gzb();
                                gzbVar4.a |= 8;
                                hzb hzbVar4 = new hzb(gzbVar4, 0);
                                int i7 = messageEntity.offset;
                                uz6.f(hzbVar4, i7, messageEntity.length + i7, spannableStringBuilder, true);
                            } else if (messageEntity instanceof TLRPC.TL_messageEntityUnderline) {
                                gzb gzbVar5 = new gzb();
                                gzbVar5.a |= 16;
                                hzb hzbVar5 = new hzb(gzbVar5, 0);
                                int i8 = messageEntity.offset;
                                uz6.f(hzbVar5, i8, messageEntity.length + i8, spannableStringBuilder, true);
                            } else if (messageEntity instanceof TLRPC.TL_messageEntityTextUrl) {
                                elc elcVar = new elc(messageEntity.url, null);
                                int i9 = messageEntity.offset;
                                spannableStringBuilder.setSpan(elcVar, i9, messageEntity.length + i9, 33);
                            } else if (messageEntity instanceof TLRPC.TL_messageEntityFormattedDate) {
                                gzb gzbVar6 = new gzb();
                                gzbVar6.a |= 128;
                                int i10 = messageEntity.offset;
                                gzbVar6.b = i10;
                                gzbVar6.c = i10 + messageEntity.length;
                                gzbVar6.d = messageEntity;
                                int i11 = messageEntity.offset;
                                ls4 ls4Var = new ls4(spannableStringBuilder.subSequence(i11, messageEntity.length + i11).toString(), gzbVar6, (TLRPC.TL_messageEntityFormattedDate) messageEntity);
                                int i12 = messageEntity.offset;
                                spannableStringBuilder.setSpan(ls4Var, i12, messageEntity.length + i12, 33);
                            } else if (messageEntity instanceof TLRPC.TL_messageEntitySpoiler) {
                                gzb gzbVar7 = new gzb();
                                gzbVar7.a |= 256;
                                hzb hzbVar6 = new hzb(gzbVar7, 0);
                                int i13 = messageEntity.offset;
                                uz6.f(hzbVar6, i13, messageEntity.length + i13, spannableStringBuilder, true);
                            } else if (messageEntity instanceof TLRPC.TL_messageEntityCustomEmoji) {
                                TLRPC.TL_messageEntityCustomEmoji tL_messageEntityCustomEmoji = (TLRPC.TL_messageEntityCustomEmoji) messageEntity;
                                bn bnVar = tL_messageEntityCustomEmoji.document != null ? new bn(tL_messageEntityCustomEmoji.document, fontMetricsInt) : new bn(tL_messageEntityCustomEmoji.document_id, fontMetricsInt);
                                int i14 = messageEntity.offset;
                                spannableStringBuilder.setSpan(bnVar, i14, messageEntity.length + i14, 33);
                            }
                        }
                    }
                } catch (Exception e) {
                    zf4.g(e, true);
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
                        rc9.e(spannableStringBuilder, i18, i21, z4);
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
                rc9.e(spannableStringBuilder, i18, spannableStringBuilder.length(), z4);
            }
        } else {
            z = true;
        }
        CharSequence m = sy3.m(new SpannableStringBuilder(spannableStringBuilder), fontMetricsInt, false, null, 0);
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
                zf4.g(e2, z);
            }
        }
        return m;
    }

    private void setHintGlass(in5 in5Var) {
        zv1 zv1Var = this.E3;
        if (zv1Var != null) {
            in5Var.l(zv1Var.M);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void setSlowModeButtonVisible(boolean z) {
        int i;
        int i2 = z ? 0 : 8;
        c02 c02Var = this.G0;
        c02Var.setVisibility(i2);
        if (z) {
            i = bm.M(c02Var.b ? 26.0f : 16.0f);
        } else {
            i = 0;
        }
        ty1 ty1Var = this.F0;
        if (ty1Var == null || ty1Var.getPaddingRight() == i) {
            return;
        }
        this.F0.setPadding(0, bm.M(9.0f), i, bm.M(10.0f));
    }

    public final AnimatorSet A() {
        AnimatorSet animatorSet = new AnimatorSet();
        d1c d1cVar = this.e2;
        animatorSet.playTogether(ObjectAnimator.ofFloat(d1cVar, (Property<d1c, Float>) View.SCALE_X, 1.0f), ObjectAnimator.ofFloat(d1cVar, (Property<d1c, Float>) View.SCALE_Y, 1.0f));
        return animatorSet;
    }

    public final void A0(boolean z) {
        wx1 wx1Var = this.g2;
        if (wx1Var != null) {
            wx1Var.invalidate();
        }
        d1c d1cVar = this.e2;
        if (d1cVar == null || this.N2 || this.u3 || N2() || this.Q3 != null) {
            return;
        }
        ty1 ty1Var = this.F0;
        if (ty1Var == null || ty1Var.length() <= 0) {
            this.z7 = 0L;
            if (z) {
                this.F = 0.0f;
                r2();
            }
            x1();
            this.y = 0.0f;
            this.A7 = bm.M(8.0f);
            r2();
            ValueAnimator ofFloat = ValueAnimator.ofFloat(bm.M(8.0f), 0.0f);
            ofFloat.addUpdateListener(new sw1(this, (byte) 12));
            AnimatorSet animatorSet = new AnimatorSet();
            animatorSet.playTogether(ObjectAnimator.ofFloat(d1cVar, this.O4, 1.0f), ofFloat, A());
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
            animatorSet.setInterpolator(a73.h);
            animatorSet.start();
        }
    }

    public final void A1() {
        if (this.J1 || this.S1 != null) {
            bm.r(this.W1);
            ValueAnimator valueAnimator = this.V1;
            if (valueAnimator != null) {
                valueAnimator.cancel();
                this.V1 = null;
            }
            z1d z1dVar = this.S1;
            if (z1dVar != null) {
                if (z1dVar.c.hasFocus()) {
                    bm.x1(this.S1.c);
                    this.S1.c.clearFocus();
                }
                this.S1.setCollapsing(true);
            }
            this.T1 = false;
            this.a6 = false;
            V1(false);
            v(0.0f);
            vg9 vg9Var = this.i1;
            if (vg9Var != null) {
                vg9Var.setVisibility(8);
            }
            fd9 fd9Var = this.h1;
            if (fd9Var != null) {
                fd9Var.setVisibility(0);
            }
            l lVar = this.D2;
            if (lVar != null) {
                this.c6 = 0.0f;
                lVar.setTranslationY(this.d6 + this.O7);
            }
            cy1 cy1Var = this.K0;
            if (cy1Var != null) {
                bm.r(this.b6);
                cy1Var.setIconDimmed(false);
            }
        }
    }

    public final void A2() {
        ty1 ty1Var = this.F0;
        if (ty1Var != null) {
            ty1Var.setTranslationX(this.I + this.H);
        }
    }

    public final boolean B() {
        lq0 lq0Var = this.m0;
        return lq0Var != null && lq0Var.w;
    }

    public final fz1 B0(fc7 fc7Var, boolean z) {
        fz1 fz1Var = new fz1(fc7Var.K1, fc7Var.k, true, true);
        if (z) {
            ty1 ty1Var = this.F0;
            CharSequence[] charSequenceArr = {ty1Var == null ? "" : ty1Var.getTextToUse()};
            ArrayList Z = uz6.e0(this.R).Z(charSequenceArr, true, true);
            SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder(charSequenceArr[0].toString());
            fc7.b(spannableStringBuilder, Z, true, true, false, true, 0);
            fz1Var.z = fc7.M5(sy3.m(spannableStringBuilder, p0c.i2.getFontMetricsInt(), false, null, 0), Z, p0c.i2.getFontMetricsInt(), false);
        }
        return fz1Var;
    }

    public final void B1() {
        vg9 vg9Var = this.i1;
        if (vg9Var != null) {
            vg9Var.setPlaying(false);
        }
        if (this.T3 != null) {
            this.O3.u1(2, 0, this.P ? Integer.MAX_VALUE : 0, this.l7, 0L, true);
            this.l7 = 0L;
            this.K0.setEffect(0L);
        } else {
            fc7 fc7Var = MediaController.y().v0;
            if (fc7Var != null && fc7Var == this.S3) {
                MediaController.y().l(true, true, false, false);
            }
        }
        if (this.R3 != null) {
            if (l21.a) {
                nu9.s(this.R3, new StringBuilder("delete file "));
            }
            new File(this.R3).delete();
        }
        MediaController.y().i(true);
        uz6 e0 = uz6.e0(this.R);
        long j = this.F3;
        zv1 zv1Var = this.E3;
        e0.F1(j, (zv1Var == null || !zv1Var.y4) ? 0L : zv1Var.c(), null);
        MediaController.y().A0(0, 0, false, false);
        this.X1 = 0L;
        P0(false);
        Q(true);
    }

    public final void B2(TLRPC.Chat chat, TLRPC.UserFull userFull) {
        mz1 mz1Var;
        this.B0 = false;
        boolean z = true;
        this.b = true;
        this.A0 = true;
        this.y0 = true;
        this.z0 = true;
        if (chat != null) {
            this.b1 = (bf2.v(chat) || (bf2.s(chat) && this.T2)) ? false : true;
            this.b = bf2.t(chat);
            boolean q = bf2.q(chat);
            this.A0 = q;
            boolean z2 = (this.b || q) ? false : true;
            this.B0 = z2;
            this.n = z2 ? 0.5f : 1.0f;
            w2();
            if (!this.B0 && (mz1Var = this.V0) != null) {
                mz1Var.J(-this.F3, !this.A0, !this.b);
            }
            this.y0 = bf2.s(chat);
            this.z0 = bf2.v(chat);
        } else if (userFull != null) {
            this.b1 = userFull.voice_messages_forbidden;
            this.L = userFull;
        }
        if (chat != null || userFull != null) {
            this.n1 = this.b1;
            this.k1 = chat != null ? !bf2.v(chat) : userFull.voice_messages_forbidden;
            this.o1 = chat != null && bf2.s(chat) && this.T2;
        }
        boolean z3 = this.k1 && this.A0 && !this.R7 && gxe.a(getContext());
        this.l1 = z3;
        this.b1 = this.n1 && !z3;
        m0();
        if (this.k1 && !this.m1) {
            this.m1 = true;
            DictationAsr.p(this.q1);
            if (!rq3.h()) {
                rq3.k();
            }
        }
        float f = this.b1 ? 0.5f : 1.0f;
        a aVar = this.a1;
        aVar.setAlpha(f);
        aVar.invalidate();
        PorterDuffColorFilter porterDuffColorFilter = new PorterDuffColorFilter(this.b1 ? J0(p0c.Fl) : -1, PorterDuff.Mode.SRC_IN);
        ay1 ay1Var = this.c1;
        ay1Var.setColorFilter(porterDuffColorFilter);
        ay1Var.invalidate();
        x2(false);
        boolean z4 = this.d1;
        if (!this.y0 && z4) {
            z4 = false;
        }
        if (this.l1 && this.o1) {
            z4 = pk7.e1().getBoolean("currentModeVideo", false);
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
        zz1 zz1Var = this.a2;
        if (zz1Var != null) {
            zz1Var.d(k0());
        }
        ay1Var.invalidate();
    }

    public final boolean C() {
        sz1 D = D();
        return (TextUtils.equals(D.a, this.R2.a) && uz6.N(this.R2.b, D.b)) ? false : true;
    }

    public final void C0() {
        if (this.y6 != null || this.F0 == null) {
            return;
        }
        tq3 tq3Var = new tq3(this.F0);
        this.y6 = tq3Var;
        tq3Var.C = true;
        tq3Var.D = true;
        tq3Var.F = 0.0f;
        tq3Var.E = bm.M(5.0f);
        zb2 G0 = G0();
        if (G0 != null) {
            if (this.K6 == null) {
                this.K6 = new gq3();
            }
            if (G0.n == null) {
                G0.n = new n11((Object) this, (Object) G0, (byte) 20);
            }
        }
        int max = Math.max(this.F0.getWidth(), bm.q.x);
        tq3 tq3Var2 = this.y6;
        int M = bm.M(160.0f);
        tq3Var2.getClass();
        e7b e7bVar = tq3Var2.c;
        if (max <= 0 || M <= 0) {
            return;
        }
        int M2 = (bm.M(4.0f) + max) * M;
        int[] iArr = tq3Var2.G;
        if (iArr == null || iArr.length < M2) {
            try {
                tq3Var2.G = new int[M2];
            } catch (Throwable unused) {
            }
        }
        try {
            Bitmap createBitmap = Bitmap.createBitmap(bm.M(24.0f), bm.M(12.0f), Bitmap.Config.ARGB_8888);
            Canvas canvas = new Canvas(createBitmap);
            canvas.drawColor(-16777216);
            int i = tq3Var2.w;
            int i2 = tq3Var2.x;
            tq3Var2.w = 0;
            tq3Var2.x = createBitmap.getHeight();
            int f = tq3Var2.f(64, createBitmap, true);
            for (int i3 = 0; i3 < f; i3++) {
                float[] fArr = tq3Var2.i;
                int i4 = i3 * 3;
                e7bVar.h(fArr[i4], fArr[i4 + 1], 1.0f, -1.0f, 0.05f, 0.0f);
            }
            e7bVar.b(canvas, 1.0f);
            e7bVar.a();
            tq3Var2.k = 0;
            tq3Var2.w = i;
            tq3Var2.x = i2;
            createBitmap.recycle();
        } catch (Throwable unused2) {
        }
    }

    public final void C1(TL_iv.RichMessage richMessage) {
        zv1 zv1Var = this.E3;
        if (zv1Var != null) {
            uz6.e0(this.R).V1(zv1Var.a(), zv1Var.M5(zv1Var.G5), "", null, null, null, null, 0L, false, false, richMessage);
        }
        setRichDraftPreview(richMessage);
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:190:0x12c5  */
    /* JADX WARN: Type inference failed for: r0v24, types: [v02] */
    /* JADX WARN: Type inference failed for: r13v11 */
    /* JADX WARN: Type inference failed for: r13v8 */
    /* JADX WARN: Type inference failed for: r38v2 */
    /* JADX WARN: Type inference failed for: r38v3 */
    /* JADX WARN: Type inference failed for: r38v4 */
    /* JADX WARN: Type inference failed for: r38v6 */
    /* JADX WARN: Type inference failed for: r38v7 */
    /* JADX WARN: Type inference failed for: r38v8 */
    /* JADX WARN: Type inference failed for: r41v0, types: [byte, int] */
    /* JADX WARN: Type inference failed for: r4v100, types: [v02] */
    /* JADX WARN: Type inference failed for: r7v6 */
    /* JADX WARN: Type inference failed for: r7v7, types: [boolean, int] */
    /* JADX WARN: Type inference failed for: r7v8 */
    /* JADX WARN: Type inference failed for: r9v58 */
    /* JADX WARN: Type inference failed for: r9v59, types: [boolean, int] */
    /* JADX WARN: Type inference failed for: r9v61 */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public void C2(int i, boolean z) {
        boolean z2;
        char c;
        e02 e02Var;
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
        e02 e02Var2;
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
        g02 g02Var = g02.a;
        g02 g02Var2 = g02.b;
        Float valueOf = Float.valueOf(0.0f);
        this.H1 = SystemClock.uptimeMillis() + 1500;
        O2(i);
        Runnable runnable = this.g0;
        if (runnable != null) {
            bm.r(runnable);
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
                this.j7 = i;
                return;
            }
            boolean z7 = this.j7 == 3;
            if (!z7) {
                this.P = false;
                l lVar = this.D2;
                if (lVar != null) {
                    lVar.E.f(1, false, false);
                }
                uz6 e0 = uz6.e0(this.R);
                long j = this.F3;
                zv1 zv1Var = this.E3;
                e0.i2(j, (zv1Var == null || !zv1Var.y4) ? 0L : zv1Var.c(), this.P);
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
                zf4.f(e);
            }
            bm.h2(this.D3);
            xz1 xz1Var = this.O3;
            if (xz1Var != null) {
                xz1Var.j0(0);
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
            this.Z0.setTranslationX(bm.M(20.0f));
            this.Z0.setAlpha(0.0f);
            byte b = this.j7;
            SlideTextView slideTextView2 = this.Z1;
            if (b != 3) {
                slideTextView2.setTranslationX(bm.M(20.0f));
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
            this.C2.h(this.j7 == 3);
            this.Z2 = false;
            Y0();
            AnimatorSet animatorSet3 = new AnimatorSet();
            animatorSet3.playTogether(ObjectAnimator.ofFloat(this.R0, this.N4, 0.0f), ObjectAnimator.ofFloat(this.R0, this.P4, 0.0f), ObjectAnimator.ofFloat(this.a2, (Property<zz1, Float>) property4, 1.0f), ObjectAnimator.ofFloat(this.a2, (Property<zz1, Float>) property3, 1.0f), ObjectAnimator.ofFloat(this.Z0, (Property<e02, Float>) property, 0.0f), ObjectAnimator.ofFloat(this.Z0, (Property<e02, Float>) property2, 1.0f));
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
            lq0 lq0Var = this.m0;
            if (lq0Var != null) {
                animatorSet3.playTogether(ObjectAnimator.ofFloat(lq0Var, (Property<lq0, Float>) property4, f4), ObjectAnimator.ofFloat(this.m0, (Property<lq0, Float>) property3, f4), ObjectAnimator.ofFloat(this.m0, (Property<lq0, Float>) property2, f4));
            }
            AnimatorSet animatorSet4 = new AnimatorSet();
            animatorSet4.playTogether(ObjectAnimator.ofFloat(this.F0, (Property<ty1, Float>) property2, k0() ? 1.0f : 0.0f), ObjectAnimator.ofFloat(this.f1, (Property<sx1, Float>) property2, 1.0f));
            if (!k0()) {
                animatorSet4.playTogether(ObjectAnimator.ofFloat(this.F0, this.R4, bm.M(20.0f)));
            }
            if (z7) {
                animatorSet4.playTogether(ObjectAnimator.ofFloat(this.i1, (Property<vg9, Float>) property2, 0.0f));
                animatorSet4.playTogether(ObjectAnimator.ofFloat(this.h1, (Property<fd9, Float>) property2, 0.0f));
                animatorSet4.playTogether(ObjectAnimator.ofFloat(this.h1, (Property<fd9, Float>) property3, 0.0f));
                animatorSet4.playTogether(ObjectAnimator.ofFloat(this.h1, (Property<fd9, Float>) property4, 0.0f));
                animatorSet4.playTogether(ObjectAnimator.ofFloat(this.g1, (Property<luc, Float>) property2, 0.0f));
            }
            if (this.y2 != null) {
                animatorSet4.playTogether(o(bm.M(30.0f)), ObjectAnimator.ofFloat(this.y2, (Property<dy1, Float>) property2, 0.0f));
            }
            d1c d1cVar = this.e2;
            if (d1cVar != null) {
                animatorSet4.playTogether(ObjectAnimator.ofFloat(d1cVar, this.Q4, bm.M(30.0f)), ObjectAnimator.ofFloat(this.e2, this.O4, 0.0f));
                ViewPropertyAnimator viewPropertyAnimator = this.f2;
                if (viewPropertyAnimator != null) {
                    viewPropertyAnimator.cancel();
                    this.f2 = null;
                }
                wx1 wx1Var = this.g2;
                this.k2 = 0.0f;
                animatorSet4.playTogether(ObjectAnimator.ofFloat(wx1Var, (Property<wx1, Float>) property2, 0.0f), ObjectAnimator.ofFloat(this.g2, (Property<wx1, Float>) property3, 0.5f), ObjectAnimator.ofFloat(this.g2, (Property<wx1, Float>) property4, 0.5f));
            }
            v02 v02Var = this.H7;
            if (v02Var != null) {
                v02Var.e(0, false, true);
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
                    zf4.f(e2);
                }
            }
            bm.O3(this.D3);
            this.b4 = false;
            if (!this.l3) {
                this.j7 = i;
                return;
            }
            g02 g02Var3 = g02Var;
            this.S.b().R4(this.F3, getThreadMessageId());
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
                    s(z);
                    SlideTextView slideTextView3 = this.Z1;
                    if (slideTextView3 != null) {
                        slideTextView3.setEnabled(false);
                    }
                    if (this.d1) {
                        vg9 vg9Var = this.i1;
                        if (vg9Var != null) {
                            vg9Var.setVisibility(8);
                        }
                        sx1 sx1Var = this.f1;
                        if (sx1Var != null) {
                            sx1Var.setAlpha(1.0f);
                            this.f1.setVisibility(0);
                        }
                        fd9 fd9Var = this.h1;
                        if (fd9Var != null) {
                            fd9Var.setProgress(0.0f);
                            this.h1.i();
                        }
                        f3 = 1.0f;
                    } else {
                        luc lucVar = this.g1;
                        if (lucVar != null) {
                            lucVar.setVisibility(8);
                            Y0();
                        }
                        sx1 sx1Var2 = this.f1;
                        if (sx1Var2 != null) {
                            sx1Var2.setVisibility(0);
                            f3 = 1.0f;
                            this.f1.setAlpha(1.0f);
                        } else {
                            f3 = 1.0f;
                        }
                        vg9 vg9Var2 = this.i1;
                        if (vg9Var2 != null) {
                            vg9Var2.setVisibility(0);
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
                    fd9 fd9Var2 = this.h1;
                    if (fd9Var2 != null) {
                        fd9Var2.setAlpha(0.0f);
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
                        FrameLayout.LayoutParams layoutParams2 = new FrameLayout.LayoutParams(viewGroup.getMeasuredWidth() - (this.O2 == null ? o40.d(44.0f, this.K0.l(), 0) : 0), bm.M(44.0f));
                        layoutParams2.gravity = 80;
                        layoutParams2.leftMargin = bm.M(7.0f);
                        layoutParams2.rightMargin = bm.M(7.0f);
                        this.b2.addView(this.f1, layoutParams2);
                        this.g1.setVisibility(8);
                    }
                    Y0();
                    AnimatorSet animatorSet7 = new AnimatorSet();
                    if (z) {
                        this.i1.setAllowDraw(false);
                        ValueAnimator ofFloat = ValueAnimator.ofFloat(0.0f, 1.0f);
                        ofFloat.addUpdateListener(new sw1(this, b2));
                        ofFloat.addListener(new i(this));
                        ofFloat.setDuration(this.d1 ? 490L : this.J1 ? 560L : 580L);
                        if (this.J1 && !this.d1) {
                            ofFloat.setInterpolator(new LinearInterpolator());
                        }
                        AnimatorSet animatorSet8 = new AnimatorSet();
                        ObjectAnimator ofFloat2 = ObjectAnimator.ofFloat(this.a2, (Property<zz1, Float>) property4, 0.0f);
                        ObjectAnimator ofFloat3 = ObjectAnimator.ofFloat(this.a2, (Property<zz1, Float>) property3, 0.0f);
                        ObjectAnimator ofFloat4 = ObjectAnimator.ofFloat(this.Z0, (Property<e02, Float>) property2, 0.0f);
                        ObjectAnimator ofFloat5 = ObjectAnimator.ofFloat(this.Z0, (Property<e02, Float>) property, -bm.M(20.0f));
                        ObjectAnimator ofFloat6 = ObjectAnimator.ofFloat(this.Z1, (Property<SlideTextView, Float>) property2, 0.0f);
                        ObjectAnimator ofFloat7 = ObjectAnimator.ofFloat(this.h1, (Property<fd9, Float>) property2, 1.0f);
                        ObjectAnimator ofFloat8 = ObjectAnimator.ofFloat(this.h1, (Property<fd9, Float>) property4, 1.0f);
                        ObjectAnimator ofFloat9 = ObjectAnimator.ofFloat(this.h1, (Property<fd9, Float>) property3, 1.0f);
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
                        fd9 fd9Var3 = this.h1;
                        if (fd9Var3 != null) {
                            fd9Var3.setAlpha(0.0f);
                            this.h1.setScaleX(0.0f);
                            this.h1.setScaleY(0.0f);
                        }
                        if (this.c1 != null) {
                            i8 = 1;
                            animatorSet8.playTogether(ObjectAnimator.ofFloat(this.a1, (Property<a, Float>) property2, 1.0f), ObjectAnimator.ofFloat(this.a1, (Property<a, Float>) property3, 1.0f), ObjectAnimator.ofFloat(this.a1, (Property<a, Float>) property4, 1.0f));
                            ay1 ay1Var2 = this.c1;
                            if (this.d1) {
                                g02Var3 = g02Var2;
                            }
                            ay1Var2.j(g02Var3, true);
                        } else {
                            i8 = 1;
                        }
                        lq0 lq0Var2 = this.m0;
                        if (lq0Var2 != null) {
                            float[] fArr = new float[i8];
                            fArr[0] = 0.0f;
                            ObjectAnimator ofFloat13 = ObjectAnimator.ofFloat(lq0Var2, (Property<lq0, Float>) property2, fArr);
                            lq0 lq0Var3 = this.m0;
                            float[] fArr2 = new float[i8];
                            fArr2[0] = 0.0f;
                            ObjectAnimator ofFloat14 = ObjectAnimator.ofFloat(lq0Var3, (Property<lq0, Float>) property3, fArr2);
                            lq0 lq0Var4 = this.m0;
                            float[] fArr3 = new float[i8];
                            fArr3[0] = 0.0f;
                            ObjectAnimator ofFloat15 = ObjectAnimator.ofFloat(lq0Var4, (Property<lq0, Float>) property4, fArr3);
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
                            animatorSet7.playTogether(ObjectAnimator.ofFloat(this.g1, (Property<luc, Float>) property2, 1.0f));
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
                        this.i3.addListener(new k8(this, viewGroup, layoutParams, (byte) 3));
                    } else {
                        g0();
                        this.j4.set(this.C2, Float.valueOf(1.0f));
                        this.C2.setTransformToSeekbar(1.0f);
                        if (!this.d1) {
                            float f5 = this.d5;
                            if (f5 != 0.0f && this.i1 != null) {
                                float interpolation = a73.j.getInterpolation(Math.max(0.0f, ((f5 - 0.38f) - 0.25f) / 0.37f));
                                vg9 vg9Var3 = this.i1;
                                if (this.J1) {
                                    interpolation = 1.0f;
                                }
                                vg9Var3.setAlpha(interpolation);
                                this.i1.invalidate();
                            }
                        }
                        this.a2.setScaleY(0.0f);
                        this.a2.setScaleX(0.0f);
                        this.Z0.setAlpha(0.0f);
                        this.Z0.setTranslationX(-bm.M(20.0f));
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
                                g02Var3 = g02Var2;
                            }
                            ay1Var3.j(g02Var3, z);
                            this.a1.setAlpha(1.0f);
                            this.a1.setScaleX(1.0f);
                            this.a1.setScaleY(1.0f);
                        }
                        lq0 lq0Var5 = this.m0;
                        if (lq0Var5 != null) {
                            lq0Var5.setAlpha(0.0f);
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
                        w2();
                        Y0();
                    }
                } else if (i == 2 || i == 5) {
                    ay1 ay1Var4 = this.c1;
                    if (ay1Var4 != null) {
                        ay1Var4.setVisibility(0);
                    }
                    this.Z2 = true;
                    Y0();
                    ValueAnimator e02 = e0();
                    if (e02 != null) {
                        bm.h3(new gx1(this, (byte) 20), 80L);
                    }
                    AnimatorSet animatorSet10 = new AnimatorSet();
                    if (e02 == null) {
                        c3 = 0;
                        valueAnimator = e02;
                        i4 = 1;
                        animatorSet10.playTogether(ObjectAnimator.ofFloat(this.R0, this.N4, 1.0f), ObjectAnimator.ofFloat(this.R0, this.P4, this.B0 ? 0.5f : 1.0f), ObjectAnimator.ofFloat(this.a2, (Property<zz1, Float>) property4, 0.0f), ObjectAnimator.ofFloat(this.a2, (Property<zz1, Float>) property3, 0.0f));
                    } else {
                        valueAnimator = e02;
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
                        ofFloat16.setInterpolator(a73.g);
                        AnimatorSet animatorSet11 = this.i3;
                        Animator[] animatorArr4 = new Animator[i9];
                        animatorArr4[c3] = ofFloat16;
                        animatorSet11.playTogether(animatorArr4);
                        this.D2.f();
                    }
                    lq0 lq0Var6 = this.m0;
                    if (lq0Var6 != null) {
                        float[] fArr5 = new float[i9];
                        fArr5[c3] = 1.0f;
                        ObjectAnimator ofFloat17 = ObjectAnimator.ofFloat(lq0Var6, (Property<lq0, Float>) property4, fArr5);
                        lq0 lq0Var7 = this.m0;
                        float[] fArr6 = new float[i9];
                        fArr6[c3] = 1.0f;
                        ObjectAnimator ofFloat18 = ObjectAnimator.ofFloat(lq0Var7, (Property<lq0, Float>) property3, fArr6);
                        lq0 lq0Var8 = this.m0;
                        float[] fArr7 = new float[i9];
                        fArr7[c3] = 1.0f;
                        ObjectAnimator ofFloat19 = ObjectAnimator.ofFloat(lq0Var8, (Property<lq0, Float>) property2, fArr7);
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
                        e02 e02Var3 = this.Z0;
                        float[] fArr9 = new float[i9];
                        fArr9[c3] = 0.0f;
                        ObjectAnimator ofFloat21 = ObjectAnimator.ofFloat(e02Var3, (Property<e02, Float>) property2, fArr9);
                        e02 e02Var4 = this.Z0;
                        float[] fArr10 = new float[i9];
                        fArr10[c3] = -bm.M(20.0f);
                        ObjectAnimator ofFloat22 = ObjectAnimator.ofFloat(e02Var4, (Property<e02, Float>) property, fArr10);
                        SlideTextView slideTextView6 = this.Z1;
                        float[] fArr11 = new float[i9];
                        fArr11[c3] = 0.0f;
                        ObjectAnimator ofFloat23 = ObjectAnimator.ofFloat(slideTextView6, (Property<SlideTextView, Float>) property2, fArr11);
                        SlideTextView slideTextView7 = this.Z1;
                        float[] fArr12 = new float[1];
                        fArr12[c3] = -bm.M(20.0f);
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
                            x1();
                            z5 = false;
                            animatorSet10.playTogether(ObjectAnimator.ofFloat(this.e2, this.O4, (N2() || this.U6) ? 0.0f : 1.0f), ObjectAnimator.ofFloat(this.e2, this.Q4, 0.0f));
                            animatorSet10.playTogether(A());
                            wx1 wx1Var4 = this.g2;
                            this.k2 = 1.0f;
                            r382 = true;
                            animatorSet10.playTogether(ObjectAnimator.ofFloat(wx1Var4, (Property<wx1, Float>) property2, 1.0f), ObjectAnimator.ofFloat(this.g2, (Property<wx1, Float>) property3, 1.0f), ObjectAnimator.ofFloat(this.g2, (Property<wx1, Float>) property4, 1.0f));
                        } else {
                            z5 = false;
                            r382 = true;
                        }
                        v02 v02Var2 = this.H7;
                        boolean z9 = z5;
                        int i10 = r382;
                        if (v02Var2 != null) {
                            v02Var2.e(z9 ? 1 : 0, z9, i10);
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
                                g02Var3 = g02Var2;
                            }
                            ay1Var5.j(g02Var3, i10);
                        }
                        dy1 dy1Var = this.y2;
                        if (dy1Var != null) {
                            float[] fArr18 = new float[i10];
                            fArr18[0] = this.U6 ? 0.0f : 1.0f;
                            ObjectAnimator ofFloat30 = ObjectAnimator.ofFloat(dy1Var, (Property<dy1, Float>) property2, fArr18);
                            ValueAnimator o = o(0.0f);
                            Animator[] animatorArr12 = new Animator[2];
                            animatorArr12[0] = ofFloat30;
                            animatorArr12[i10] = o;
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
                            animatorSet13.playTogether(ObjectAnimator.ofFloat(this.e2, this.Q4, 0.0f), ObjectAnimator.ofFloat(this.e2, this.O4, (N2() || this.U6) ? 0.0f : 1.0f));
                            animatorSet13.playTogether(A());
                            wx1 wx1Var7 = this.g2;
                            this.k2 = 1.0f;
                            z4 = false;
                            animatorSet13.playTogether(ObjectAnimator.ofFloat(wx1Var7, (Property<wx1, Float>) property2, 1.0f), ObjectAnimator.ofFloat(this.g2, (Property<wx1, Float>) property3, 1.0f), ObjectAnimator.ofFloat(this.g2, (Property<wx1, Float>) property4, 1.0f));
                        } else {
                            z4 = false;
                            r38 = true;
                        }
                        v02 v02Var3 = this.H7;
                        boolean z10 = z4;
                        int i11 = r38;
                        if (v02Var3 != null) {
                            v02Var3.e(z10 ? 1 : 0, z10, i11);
                        }
                        dy1 dy1Var2 = this.y2;
                        if (dy1Var2 != null) {
                            float[] fArr19 = new float[i11];
                            fArr19[z10 ? 1 : 0] = this.U6 ? 0.0f : 1.0f;
                            ObjectAnimator ofFloat31 = ObjectAnimator.ofFloat(dy1Var2, (Property<dy1, Float>) property2, fArr19);
                            ValueAnimator o2 = o(0.0f);
                            Animator[] animatorArr13 = new Animator[2];
                            animatorArr13[z10 ? 1 : 0] = ofFloat31;
                            animatorArr13[i11] = o2;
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
                    if (valueAnimator == null || (e02Var2 = this.Z0) == null) {
                        i5 = 1;
                        c4 = 0;
                    } else {
                        e02Var2.animate().cancel();
                        this.Z0.setPivotX(0.0f);
                        this.Z0.setPivotY(r4.getHeight() / 2.0f);
                        AnimatorSet animatorSet15 = new AnimatorSet();
                        i5 = 1;
                        c4 = 0;
                        ObjectAnimator ofFloat32 = ObjectAnimator.ofFloat(this.Z0, (Property<e02, Float>) property2, 0.0f);
                        e02 e02Var5 = this.Z0;
                        animatorSet15.playTogether(ofFloat32, ObjectAnimator.ofFloat(e02Var5, (Property<e02, Float>) property, e02Var5.getTranslationX() - bm.M(6.0f)), ObjectAnimator.ofFloat(this.Z0, (Property<e02, Float>) property3, 0.94f), ObjectAnimator.ofFloat(this.Z0, (Property<e02, Float>) property4, 0.94f));
                        animatorSet15.setDuration(140L);
                        animatorSet15.setInterpolator(a73.g);
                        this.i3.playTogether(animatorSet15);
                    }
                    this.H = 0.0f;
                    A2();
                    ty1 ty1Var2 = this.F0;
                    float[] fArr20 = new float[i5];
                    fArr20[c4] = 1.0f;
                    ObjectAnimator ofFloat33 = ObjectAnimator.ofFloat(ty1Var2, (Property<ty1, Float>) property2, fArr20);
                    ofFloat33.setStartDelay(this.D1 ? 110L : this.s == 1.0f ? 300L : 700L);
                    ofFloat33.setDuration(200L);
                    if (valueAnimator != null) {
                        ofFloat33.setStartDelay((long) Math.max(300.0f, this.U5 - 120.0f));
                        ofFloat33.setDuration(320L);
                        ofFloat33.setInterpolator(a73.g);
                        i6 = 1;
                        c5 = 0;
                        this.i3.playTogether(valueAnimator);
                        AnimatorSet T2 = T2();
                        if (T2 != null) {
                            this.i3.playTogether(T2);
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
                        duration2.setInterpolator(a73.j);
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
                    lq0 lq0Var9 = this.m0;
                    if (lq0Var9 != null) {
                        f2 = 1.0f;
                        animatorSet18.playTogether(ObjectAnimator.ofFloat(lq0Var9, (Property<lq0, Float>) property4, 1.0f), ObjectAnimator.ofFloat(this.m0, (Property<lq0, Float>) property3, 1.0f), ObjectAnimator.ofFloat(this.m0, (Property<lq0, Float>) property2, 1.0f));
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
                            g02Var3 = g02Var2;
                        }
                        ay1Var8.j(g02Var3, true);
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
                        animatorSet18.playTogether(ObjectAnimator.ofFloat(this.e2, this.O4, (N2() || this.U6) ? 0.0f : 1.0f), ObjectAnimator.ofFloat(this.e2, this.Q4, 0.0f));
                        animatorSet18.playTogether(A());
                        wx1 wx1Var8 = this.g2;
                        this.k2 = 1.0f;
                        animatorSet18.playTogether(ObjectAnimator.ofFloat(wx1Var8, (Property<wx1, Float>) property2, 1.0f), ObjectAnimator.ofFloat(this.g2, (Property<wx1, Float>) property3, 1.0f), ObjectAnimator.ofFloat(this.g2, (Property<wx1, Float>) property4, 1.0f));
                    } else {
                        r9 = 0;
                        i7 = 1;
                    }
                    ?? r4 = this.H7;
                    if (r4 != 0) {
                        r4.e(r9, r9, i7);
                    }
                    dy1 dy1Var3 = this.y2;
                    if (dy1Var3 != null) {
                        float[] fArr24 = new float[i7];
                        fArr24[r9] = this.U6 ? 0.0f : 1.0f;
                        ObjectAnimator ofFloat35 = ObjectAnimator.ofFloat(dy1Var3, (Property<dy1, Float>) property2, fArr24);
                        ValueAnimator o3 = o(0.0f);
                        Animator[] animatorArr17 = new Animator[2];
                        animatorArr17[r9] = ofFloat35;
                        animatorArr17[i7] = o3;
                        animatorSet18.playTogether(animatorArr17);
                    }
                    animatorSet18.setDuration(150L);
                    animatorSet18.setStartDelay(200L);
                    AnimatorSet animatorSet19 = new AnimatorSet();
                    e02 e02Var6 = this.Z0;
                    float[] fArr25 = new float[i7];
                    fArr25[r9] = 0.0f;
                    ObjectAnimator ofFloat36 = ObjectAnimator.ofFloat(e02Var6, (Property<e02, Float>) property2, fArr25);
                    e02 e02Var7 = this.Z0;
                    float[] fArr26 = new float[i7];
                    fArr26[r9] = bm.M(40.0f);
                    ObjectAnimator ofFloat37 = ObjectAnimator.ofFloat(e02Var7, (Property<e02, Float>) property, fArr26);
                    SlideTextView slideTextView8 = this.Z1;
                    float[] fArr27 = new float[i7];
                    fArr27[r9] = 0.0f;
                    ObjectAnimator ofFloat38 = ObjectAnimator.ofFloat(slideTextView8, (Property<SlideTextView, Float>) property2, fArr27);
                    SlideTextView slideTextView9 = this.Z1;
                    float[] fArr28 = new float[i7];
                    fArr28[r9] = bm.M(40.0f);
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
                    A2();
                    ObjectAnimator ofFloat41 = ObjectAnimator.ofFloat(this.F0, (Property<ty1, Float>) property2, 1.0f);
                    ofFloat41.setStartDelay(this.s == 1.0f ? 150L : 450L);
                    ofFloat41.setDuration(200L);
                    this.i3.playTogether(animatorSet18, animatorSet19, ofFloat41, ofFloat40);
                }
                this.i3.addListener(new j(this, i));
                this.i3.start();
                e02Var = this.Z0;
                if (e02Var != null) {
                    e02Var.b();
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
            ObjectAnimator ofFloat49 = ObjectAnimator.ofFloat(this.Z0, (Property<e02, Float>) property2, 0.0f);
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
            lq0 lq0Var10 = this.m0;
            if (lq0Var10 != null) {
                AnimatorSet animatorSet21 = this.i3;
                float[] fArr30 = new float[i2];
                f = 1.0f;
                fArr30[c2] = 1.0f;
                ObjectAnimator ofFloat54 = ObjectAnimator.ofFloat(lq0Var10, (Property<lq0, Float>) property4, fArr30);
                lq0 lq0Var11 = this.m0;
                float[] fArr31 = new float[i2];
                fArr31[c2] = 1.0f;
                ObjectAnimator ofFloat55 = ObjectAnimator.ofFloat(lq0Var11, (Property<lq0, Float>) property3, fArr31);
                lq0 lq0Var12 = this.m0;
                float[] fArr32 = new float[i2];
                fArr32[c2] = 1.0f;
                ObjectAnimator ofFloat56 = ObjectAnimator.ofFloat(lq0Var12, (Property<lq0, Float>) property2, fArr32);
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
                this.c1.j(this.d1 ? g02Var2 : g02Var3, true);
            } else {
                i3 = 1;
            }
            if (this.y2 != null) {
                AnimatorSet animatorSet22 = this.i3;
                ValueAnimator o4 = o(0.0f);
                dy1 dy1Var4 = this.y2;
                float[] fArr33 = new float[i3];
                fArr33[0] = 1.0f;
                ObjectAnimator ofFloat57 = ObjectAnimator.ofFloat(dy1Var4, (Property<dy1, Float>) property2, fArr33);
                Animator[] animatorArr21 = new Animator[2];
                animatorArr21[0] = o4;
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
                this.i3.playTogether(ObjectAnimator.ofFloat(this.e2, this.Q4, 0.0f), ObjectAnimator.ofFloat(this.e2, this.O4, N2() ? 0.0f : 1.0f));
                this.i3.playTogether(A());
                AnimatorSet animatorSet23 = this.i3;
                wx1 wx1Var9 = this.g2;
                this.k2 = 1.0f;
                animatorSet23.playTogether(ObjectAnimator.ofFloat(wx1Var9, (Property<wx1, Float>) property2, 1.0f), ObjectAnimator.ofFloat(this.g2, (Property<wx1, Float>) property3, 1.0f), ObjectAnimator.ofFloat(this.g2, (Property<wx1, Float>) property4, 1.0f));
            } else {
                r7 = 0;
                z3 = true;
            }
            ?? r0 = this.H7;
            if (r0 != 0) {
                r0.e(r7, r7, z3);
            }
            this.Z2 = z3;
            Y0();
            this.i3.setDuration(150L);
            this.i3.addListener(new j(this, i));
            this.i3.start();
            e02Var = this.Z0;
            if (e02Var != null) {
            }
        }
        this.O3.c();
        G2(true);
        this.j7 = i;
        t0();
        if (this.l1) {
            y2(this.i7);
        }
    }

    public final sz1 D() {
        ty1 ty1Var = this.F0;
        CharSequence[] charSequenceArr = {bm.q1(ty1Var == null ? "" : ty1Var.getTextToUse())};
        ArrayList Z = uz6.e0(this.R).Z(charSequenceArr, true, true);
        CharSequence charSequence = charSequenceArr[0];
        int size = Z.size();
        for (int i = 0; i < size; i++) {
            TLRPC.MessageEntity messageEntity = (TLRPC.MessageEntity) Z.get(i);
            if (messageEntity.offset + messageEntity.length > charSequence.length()) {
                messageEntity.length = charSequence.length() - messageEntity.offset;
            }
        }
        sz1 sz1Var = new sz1();
        sz1Var.a = charSequence.toString();
        sz1Var.b = Z;
        return sz1Var;
    }

    public final cq3 D0() {
        cq3 cq3Var = this.j1;
        if (cq3Var != null) {
            return cq3Var;
        }
        cq3 cq3Var2 = new cq3(getContext(), new d(this));
        this.j1 = cq3Var2;
        return cq3Var2;
    }

    public final void D1(SpannableStringBuilder spannableStringBuilder, boolean z, int i, int i2) {
        if (this.F0 == null) {
            return;
        }
        SpannableStringBuilder spannableStringBuilder2 = new SpannableStringBuilder(spannableStringBuilder);
        sy3.m(spannableStringBuilder2, this.F0.getPaint().getFontMetricsInt(), false, null, 0);
        bn[] bnVarArr = (bn[]) spannableStringBuilder2.getSpans(0, spannableStringBuilder2.length(), bn.class);
        if (bnVarArr != null) {
            for (bn bnVar : bnVarArr) {
                bnVar.applyFontMetrics(this.F0.getPaint().getFontMetricsInt(), qm.f());
            }
        }
        rc9.c(spannableStringBuilder2);
        U();
        setFieldText(spannableStringBuilder2);
        F1(z, i, i2, 0L, true);
    }

    public final void D2() {
        int J0 = J0(p0c.Uf);
        int J02 = J0(p0c.De);
        int J03 = J0(p0c.Pf);
        fd9 fd9Var = this.h1;
        if (fd9Var != null) {
            fd9Var.h(J0, "Cup Red");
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

    public final float E(boolean z) {
        float f;
        float f2;
        mn0 mn0Var = this.J7;
        ob4 ob4Var = this.I7;
        if (z) {
            f = ob4Var.h ? ob4Var.g : ob4Var.f;
            f2 = mn0Var.f ? 1.0f : 0.0f;
        } else {
            f = ob4Var.f;
            f2 = mn0Var.e;
        }
        return ((this.v2 != null ? r2.getMeasuredHeight() : 0) * f2) + f;
    }

    public final q1d E0() {
        q1d q1dVar = this.r1;
        if (q1dVar != null) {
            return q1dVar;
        }
        q1d q1dVar2 = new q1d(getContext(), new c(this));
        this.r1 = q1dVar2;
        return q1dVar2;
    }

    /* JADX WARN: Code restructure failed: missing block: B:35:0x006e, code lost:
    
        if (r7 == false) goto L37;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public boolean E1() {
        pc b;
        cq3 cq3Var = this.j1;
        byte b2 = 0;
        if (cq3Var != null && cq3Var.r == 4) {
            return false;
        }
        boolean z = this.B6;
        zv1 zv1Var = this.E3;
        if (!z) {
            if (this.A6) {
                return true;
            }
            if (this.F0 != null && this.O2 == null && !this.s2 && !c() && ((zv1Var == null || !zv1Var.z()) && (b = qc.b(this.R, m())) != null)) {
                Editable text = this.F0.getText();
                String obj = text == null ? "" : text.toString();
                if (!TextUtils.isEmpty(obj.trim()) && !obj.trim().startsWith("/")) {
                    String str = this.O6;
                    if (str != null) {
                        boolean equals = str.equals(obj);
                        this.O6 = null;
                    }
                    p2();
                    this.A6 = true;
                    oc ocVar = this.x6;
                    if (ocVar != null) {
                        if (!ocVar.d) {
                            ocVar.d = true;
                            ocVar.d();
                        }
                        this.x6.e(true);
                    }
                    SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder(text);
                    int i = this.R;
                    xg2 xg2Var = new xg2((Object) this, (Object) obj, (byte) 7);
                    TLRPC.TL_textWithEntities tL_textWithEntities = new TLRPC.TL_textWithEntities();
                    CharSequence[] charSequenceArr = {spannableStringBuilder};
                    tL_textWithEntities.entities = uz6.e0(i).Z(charSequenceArr, true, true);
                    CharSequence charSequence = charSequenceArr[0];
                    tL_textWithEntities.text = charSequence != null ? charSequence.toString() : "";
                    TLMethod_messages_composeMessageWithAI tLMethod_messages_composeMessageWithAI = new TLMethod_messages_composeMessageWithAI();
                    tLMethod_messages_composeMessageWithAI.text = tL_textWithEntities;
                    tLMethod_messages_composeMessageWithAI.proofread = b.a;
                    tLMethod_messages_composeMessageWithAI.emojify = b.b;
                    tLMethod_messages_composeMessageWithAI.translate_to_lang = b.c;
                    TL_aicompose.InputAiComposeTone inputAiComposeTone = b.d;
                    if (!(inputAiComposeTone instanceof TL_aicompose.inputAiComposeToneSingleUse)) {
                        inputAiComposeTone = qc.d(inputAiComposeTone);
                    }
                    tLMethod_messages_composeMessageWithAI.tone = inputAiComposeTone;
                    this.z6 = ConnectionsManager.getInstance(i).sendRequestTyped(tLMethod_messages_composeMessageWithAI, new tc(b2), new c(xg2Var, (byte) 8));
                    return true;
                }
            }
        }
        boolean z2 = this.s2;
        k0c k0cVar = this.K4;
        if (z2 && !znc.h(this.R).p()) {
            sr9.s0(k0cVar, getContext(), new gx1(this, (byte) 15), new gx1(this, (byte) 16));
            return true;
        }
        if (!c()) {
            return F1(true, 0, 0, 0L, true);
        }
        dk.I(this.D3, zv1Var.a(), new fy1(this, (byte) 3), k0cVar);
        return true;
    }

    public final void E2() {
        su9 su9Var = this.r2;
        if (su9Var != null) {
            boolean z = this.s2;
            boolean z2 = this.t2 != null && this.O2 == null;
            this.s2 = z2;
            cy1 cy1Var = this.K0;
            ImageView imageView = this.S0;
            ux1 ux1Var = this.R0;
            if (z2) {
                su9Var.setResourcesProvider(this.K4);
                this.r2.set(this.t2);
                this.r2.setVisibility(0);
                ty1 ty1Var = this.F0;
                if (ty1Var != null) {
                    ty1Var.setVisibility(8);
                }
                ux1Var.setVisibility(8);
                imageView.setVisibility(0);
                cy1Var.setLocked(!znc.h(this.R).p());
            } else {
                su9Var.setVisibility(8);
                ty1 ty1Var2 = this.F0;
                if (ty1Var2 != null) {
                    ty1Var2.setVisibility(0);
                }
                ux1Var.setVisibility(0);
                imageView.setVisibility(8);
                cy1Var.setLocked(false);
            }
            v2();
            if (z != this.s2) {
                Q(true);
            }
        }
    }

    public final boolean F() {
        ty1 ty1Var;
        Editable text;
        zv1 zv1Var = this.E3;
        if (zv1Var == null || zv1Var.z() || this.k6) {
            return false;
        }
        cq3 cq3Var = this.j1;
        if (cq3Var == null || !cq3Var.q()) {
            return this.s2 ? this.t2 != null : (this.Q3 != null || (ty1Var = this.F0) == null || (text = ty1Var.getText()) == null || TextUtils.isEmpty(text.toString().trim())) ? false : true;
        }
        return false;
    }

    /*  JADX ERROR: JadxRuntimeException in pass: IfRegionVisitor
        jadx.core.utils.exceptions.JadxRuntimeException: Can't remove SSA var: r11v18 org.telegram.ui.Components.ChatActivityEnterView, still in use, count: 2, list:
          (r11v18 org.telegram.ui.Components.ChatActivityEnterView) from 0x00ee: INVOKE 
          (r11v18 org.telegram.ui.Components.ChatActivityEnterView)
          (wrap:uw1:0x00ea: CONSTRUCTOR 
          (r39v0 'this' org.telegram.ui.Components.ChatActivityEnterView A[IMMUTABLE_TYPE, THIS])
          (r40v0 boolean)
          (r41v0 int)
          (r42v0 int)
          (r43v0 long)
         A[MD:(org.telegram.ui.Components.ChatActivityEnterView, boolean, int, int, long):void (m), WRAPPED] (LINE:235) call: uw1.<init>(org.telegram.ui.Components.ChatActivityEnterView, boolean, int, int, long):void type: CONSTRUCTOR)
         VIRTUAL call: org.telegram.ui.Components.ChatActivityEnterView.g2(java.lang.Runnable):boolean A[MD:(java.lang.Runnable):boolean (m), WRAPPED] (LINE:239)
          (r11v18 org.telegram.ui.Components.ChatActivityEnterView) from 0x00f7: PHI (r11v1 org.telegram.ui.Components.ChatActivityEnterView) = (r11v0 org.telegram.ui.Components.ChatActivityEnterView), (r11v18 org.telegram.ui.Components.ChatActivityEnterView) binds: [B:388:0x00f6, B:60:0x00f2] A[DONT_GENERATE, DONT_INLINE]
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
    /* JADX WARN: Removed duplicated region for block: B:127:0x023c A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:148:0x029c  */
    /* JADX WARN: Removed duplicated region for block: B:151:0x02a4  */
    /* JADX WARN: Removed duplicated region for block: B:154:0x02c6  */
    /* JADX WARN: Removed duplicated region for block: B:163:0x02f6  */
    /* JADX WARN: Removed duplicated region for block: B:166:0x0325  */
    /* JADX WARN: Removed duplicated region for block: B:173:0x034e  */
    /* JADX WARN: Removed duplicated region for block: B:175:0x02fb  */
    /* JADX WARN: Removed duplicated region for block: B:176:0x02f2  */
    /* JADX WARN: Removed duplicated region for block: B:177:0x02a8  */
    /* JADX WARN: Removed duplicated region for block: B:178:0x029f  */
    /* JADX WARN: Type inference failed for: r13v1 */
    /* JADX WARN: Type inference failed for: r13v16 */
    /* JADX WARN: Type inference failed for: r13v23 */
    /* JADX WARN: Type inference failed for: r3v10, types: [fc7, org.telegram.tgnet.TLRPC$WebPage] */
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
    public boolean F1(final boolean r40, final int r41, final int r42, long r43, boolean r45) {
        /*
            Method dump skipped, instructions count: 1849
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: org.telegram.ui.Components.ChatActivityEnterView.F1(boolean, int, int, long, boolean):boolean");
    }

    public final void F2(boolean z) {
        boolean z2;
        TLRPC.TL_chatAdminRights tL_chatAdminRights;
        boolean y = qi3.y(this.F3);
        ImageView imageView = this.x2;
        if (y) {
            TLRPC.Chat M0 = pk7.u1(this.S.a).M0(Long.valueOf(-this.F3));
            this.V2 = pk7.u1(this.R).Z3.getBoolean("silent_" + this.F3, false);
            z2 = bf2.T(M0) && (M0.creator || ((tL_chatAdminRights = M0.admin_rights) != null && tL_chatAdminRights.post_messages)) && !M0.megagroup;
            this.W2 = z2;
            if (imageView != null) {
                s63 s63Var = this.f0;
                if (s63Var == null) {
                    s63Var = new s63(getContext(), R.drawable.input_notify_on);
                    this.f0 = s63Var;
                }
                s63Var.a(this.V2, false);
                imageView.setImageDrawable(this.f0);
            } else {
                z2 = false;
            }
            d1c d1cVar = this.e2;
            if (d1cVar != null) {
                y2(d1cVar.getVisibility() == 0 ? 1 : 0);
            }
        } else {
            z2 = false;
        }
        boolean z3 = (this.O3 == null || c() || !this.O3.M()) ? false : true;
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
                this.y2.setPivotX(bm.M(24.0f));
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

    public final void G() {
        b6 b6Var = this.e1;
        if (b6Var != null) {
            b6Var.setVisibility(8);
        }
        RecordCircle recordCircle = this.C2;
        if (recordCircle != null) {
            recordCircle.setVisibility(8);
        }
        this.i3 = null;
        this.Y5 = false;
        Y0();
        if (this.e2 != null) {
            this.y = 0.0f;
            r2();
        }
        SlideTextView slideTextView = this.Z1;
        if (slideTextView != null) {
            slideTextView.setCancelToProgress(0.0f);
        }
        this.O3.c();
        G2(true);
    }

    public final zb2 G0() {
        for (ViewParent parent = getParent(); parent != null; parent = parent.getParent()) {
            if (parent instanceof zb2) {
                return (zb2) parent;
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
        mz1 mz1Var = this.V0;
        if (mz1Var != null) {
            mz1Var.H(true, z, z2, true);
        }
        O1(false, !this.Y2);
    }

    public void G2(boolean z) {
        H2(false, z);
    }

    public final void H() {
        if (this.T2 && this.d1) {
            this.O3.u1(5, 0, this.P ? Integer.MAX_VALUE : 0, this.l7, 0L, true);
            this.l7 = 0L;
            this.K0.setEffect(0L);
        } else {
            this.O3.j0(0);
            MediaController.y().A0(0, 0, false, false);
        }
        this.u3 = false;
        C2(2, true);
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
        in5 in5Var = this.M;
        if (in5Var == null) {
            return;
        }
        in5Var.u(sy3.p(bm.W2(wi6.a0(null, null, 2131743239, moc.k(this.E3.i(), true))), this.M.getTextPaint().getFontMetricsInt(), 20, new ow1(this, (byte) 10)));
        in5 in5Var2 = this.M;
        in5Var2.h = in5.a(in5Var2.getText(), this.M.getTextPaint());
    }

    public final void H2(boolean z, boolean z2) {
        TLRPC.Chat chat;
        TLRPC.Peer peer;
        float f;
        float f2;
        float f3;
        ty1 ty1Var;
        bja bjaVar;
        bja bjaVar2;
        AnimatorSet animatorSet;
        sx1 sx1Var;
        if (this.O3 != null) {
            c0();
            if (this.R7) {
                peer = this.O3.h();
                chat = null;
            } else {
                TLRPC.Chat M0 = pk7.u1(this.R).M0(Long.valueOf(-this.F3));
                TLRPC.ChatFull N0 = pk7.u1(this.R).N0(-this.F3);
                TLRPC.Peer peer2 = N0 != null ? N0.default_send_as : null;
                chat = M0;
                peer = peer2;
            }
            if (peer == null && this.O3.v() != null && !this.O3.v().peers.isEmpty()) {
                peer = this.O3.v().peers.get(0).peer;
            }
            zv1 zv1Var = this.E3;
            boolean z3 = (z || peer == null || (this.O3.v() != null && this.O3.v().peers.size() <= 1) || T0() || X0() || (((animatorSet = this.i3) != null && animatorSet.isRunning() && !this.Y5) || (((sx1Var = this.f1) != null && sx1Var.getVisibility() == 0) || ((!this.R7 && ((bf2.V(chat) && !bf2.k(chat)) || bf2.p0(chat))) || (zv1Var != null && zv1Var.h4 == 9))))) ? false : true;
            if (z3) {
                i0();
            }
            if (peer != null) {
                long j = peer.channel_id;
                int i = this.R;
                if (j != 0) {
                    TLRPC.Chat M02 = pk7.u1(i).M0(Long.valueOf(peer.channel_id));
                    if (M02 != null && (bjaVar2 = this.q0) != null) {
                        bjaVar2.setAvatar(M02);
                        this.q0.setContentDescription(wi6.a0(null, null, 2131754771, M02.title));
                    }
                } else {
                    TLRPC.User Z1 = pk7.u1(i).Z1(Long.valueOf(peer.user_id));
                    if (Z1 != null && (bjaVar = this.q0) != null) {
                        bjaVar.setAvatar(Z1);
                        this.q0.setContentDescription(wi6.a0(null, null, 2131754771, yx2.m(0, Z1.first_name, Z1.last_name)));
                    }
                }
            }
            bja bjaVar3 = this.q0;
            boolean z4 = bjaVar3 != null && bjaVar3.getVisibility() == 0;
            int M = bm.M(2.0f);
            float f4 = 1.0f;
            if (z3) {
                f = 0.0f;
            } else {
                f = 1.0f;
                f4 = 0.0f;
            }
            bja bjaVar4 = this.q0;
            if (bjaVar4 != null) {
                ViewGroup.MarginLayoutParams marginLayoutParams = (ViewGroup.MarginLayoutParams) bjaVar4.getLayoutParams();
                bja bjaVar5 = this.q0;
                if (z3) {
                    f3 = ((-bjaVar5.getLayoutParams().width) - marginLayoutParams.leftMargin) - M;
                    f2 = 0.0f;
                } else {
                    f2 = ((-bjaVar5.getLayoutParams().width) - marginLayoutParams.leftMargin) - M;
                    f3 = 0.0f;
                }
            } else {
                f2 = 0.0f;
                f3 = 0.0f;
            }
            if (z4 != z3) {
                bja bjaVar6 = this.q0;
                ValueAnimator valueAnimator = bjaVar6 == null ? null : (ValueAnimator) bjaVar6.getTag();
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
                if ((this.R7 || (zv1Var != null && zv1Var.Z6() == 0 && zv1Var.h6)) && z2) {
                    ValueAnimator duration = ValueAnimator.ofFloat(0.0f, 1.0f).setDuration(150L);
                    bja bjaVar7 = this.q0;
                    if (bjaVar7 != null) {
                        bjaVar7.setTranslationX(f3);
                    }
                    this.H = f3;
                    A2();
                    float f5 = f2;
                    float f6 = f4;
                    float f7 = f3;
                    duration.addUpdateListener(new um(this, f7, f5, f, f6, (byte) 2));
                    duration.addListener(new iz1(this, z3, f, f7, f6, f5));
                    duration.start();
                    bja bjaVar8 = this.q0;
                    if (bjaVar8 != null) {
                        bjaVar8.setTag(duration);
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
                bja bjaVar9 = this.q0;
                if (bjaVar9 != null) {
                    bjaVar9.setVisibility(z5 ? 0 : 8);
                    this.q0.setTranslationX(f9);
                }
                float f10 = z5 ? f9 : 0.0f;
                ux1Var.setTranslationX(f10);
                this.H = f10;
                A2();
                bja bjaVar10 = this.q0;
                if (bjaVar10 != null) {
                    bjaVar10.setAlpha(f8);
                    this.q0.setTag(null);
                }
            }
        }
    }

    public final void I() {
        wx1 wx1Var;
        zv1 zv1Var;
        if (this.M != null || (wx1Var = this.z2) == null || wx1Var.getRight() == 0 || (zv1Var = this.E3) == null || !yk0.d(zv1Var.v8)) {
            return;
        }
        if (pk7.u1(this.R).a4.getBoolean(Calendar.getInstance().get(1) + "bdayhint_" + zv1Var.a(), true)) {
            pk7.u1(this.R).a4.edit().putBoolean(Calendar.getInstance().get(1) + "bdayhint_" + zv1Var.a(), false).apply();
            in5 in5Var = new in5(getContext(), 3);
            this.M = in5Var;
            in5Var.r(13.0f);
            setHintGlass(this.M);
            this.M.q(true);
            H1();
            this.M.setPadding(bm.M(12.0f), 0, bm.M(12.0f), 0);
            this.M.p(1.0f, -((getWidth() - bm.M(12.0f)) - ((this.z2.getMeasuredWidth() / 2.0f) + (this.z2.getX() + (this.e2.getX() + this.n2.getX())))));
            addView(this.M, o6f.d(-1, 200.0f, 48, 0.0f, -192.0f, 0.0f, 0.0f));
            in5 in5Var2 = this.M;
            in5Var2.r0 = new gx1(this, (byte) 24);
            in5Var2.d = 8000L;
            in5Var2.x();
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

    public final void I1(kp6 kp6Var, boolean z) {
        this.y7 = kp6Var;
        if (kp6Var.m() == 1 && ((TL_bots.BotInfo) kp6Var.n(0)).user_id == this.F3) {
            TL_bots.BotInfo botInfo = (TL_bots.BotInfo) kp6Var.n(0);
            TL_bots.BotMenuButton botMenuButton = botInfo.menu_button;
            if (botMenuButton instanceof TL_bots.TL_botMenuButton) {
                TL_bots.TL_botMenuButton tL_botMenuButton = (TL_bots.TL_botMenuButton) botMenuButton;
                this.j0 = tL_botMenuButton.text;
                this.k0 = tL_botMenuButton.url;
                this.S7 = 3;
            } else if (botInfo.commands.isEmpty()) {
                this.S7 = 1;
            } else {
                this.S7 = 2;
            }
        } else {
            this.S7 = 1;
        }
        kq0 kq0Var = this.o0;
        if (kq0Var != null) {
            kq0Var.E(kp6Var);
        }
        s2(z);
        N(z);
    }

    public final void I2() {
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
            y2(this.i7);
        }
        if (this.R7) {
            Y();
            boolean w = w();
            int i = this.R;
            if (w) {
                int[] iArr = pk7.u1(i).W3;
                b = (iArr == null || iArr.length <= 2) ? 400 : iArr[2];
            } else {
                b = bn5.b(i, (int) starsPrice, 1);
            }
            if (this.d0 != b) {
                this.d0 = b;
                if (b > 0) {
                    int i2 = b - this.e0;
                    if (i2 <= (this.R7 ? 5 : 100)) {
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
                        this.c0.setTextColor(J0(i2 < 0 ? p0c.j7 : p0c.s6));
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

    public final void J() {
        ty1 ty1Var = this.F0;
        boolean z = ((ty1Var != null && !TextUtils.isEmpty(ty1Var.getText())) || this.o3 || this.Z3 || U0()) ? false : true;
        if (z) {
            X();
        }
        lq0 lq0Var = this.m0;
        if (lq0Var != null) {
            boolean z2 = lq0Var.f;
            if (z2 != z) {
                lq0Var.f = z;
                lq0Var.requestLayout();
                lq0Var.invalidate();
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

    public final int J0(int i) {
        if (i == p0c.Of) {
            i = p0c.Je;
        }
        k0c k0cVar = this.K4;
        return k0cVar != null ? k0cVar.h(i) : p0c.v0(null, i, false);
    }

    public final void J1(int i, boolean z, boolean z2) {
        this.d3 = i;
        if (this.e3 == z) {
            return;
        }
        this.e3 = z;
        s2(z2);
    }

    /* JADX WARN: Code restructure failed: missing block: B:12:0x0056, code lost:
    
        if (((java.lang.Integer) pia.B(r9.R).f.g(r9.F3, 0)).intValue() > 0) goto L15;
     */
    /* JADX WARN: Removed duplicated region for block: B:23:0x00a4 A[ADDED_TO_REGION] */
    /* JADX WARN: Removed duplicated region for block: B:30:0x00e0  */
    /* JADX WARN: Removed duplicated region for block: B:33:? A[RETURN, SYNTHETIC] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void J2() {
        int i;
        int currentTime = ConnectionsManager.getInstance(this.R).getCurrentTime();
        bm.r(this.I0);
        this.I0 = null;
        TLRPC.ChatFull chatFull = this.S2;
        if (chatFull != null && chatFull.slowmode_seconds != 0 && chatFull.slowmode_next_send_date <= currentTime) {
            boolean z = ((Integer) pia.B(this.R).h.g(this.F3, 0)).intValue() > 0;
            if (!z) {
            }
            if (!bf2.N(pk7.u1(this.S.a).M0(Long.valueOf(this.S2.id))) && !bf2.i0(this.S2)) {
                i = this.S2.slowmode_seconds;
                this.H0 = z ? ConnectionsManager.DEFAULT_DATACENTER_ID : 2147483646;
                if (this.H0 != 0 || i <= 0) {
                    this.H0 = 0;
                } else {
                    String i0 = bm.i0(Math.max(1, i), false);
                    c02 c02Var = this.G0;
                    ((xxa) c02Var.c).l(i0, false);
                    c02Var.invalidate();
                    xz1 xz1Var = this.O3;
                    if (xz1Var != null) {
                        xz1Var.N0(c02Var, ((xxa) c02Var.c).getText(), false);
                    }
                    ow1 ow1Var = new ow1(this, (byte) 29);
                    this.I0 = ow1Var;
                    bm.h3(ow1Var, 100L);
                }
                if (c()) {
                    Q(true);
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
                pk7.u1(this.S.a).g3(0, this.S2.id, true);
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

    public final void K() {
        zv1 zv1Var = this.E3;
        if (zv1Var == null) {
            return;
        }
        B2(zv1Var.e, zv1Var.v8);
    }

    public final boolean K0() {
        return this.S7 == 3;
    }

    /* JADX WARN: Code restructure failed: missing block: B:32:0x0098, code lost:
    
        if (r7.getInt("answered_" + getTopicKeyString(), 0) != r5.i1()) goto L37;
     */
    /* JADX WARN: Code restructure failed: missing block: B:33:0x00bc, code lost:
    
        r5 = false;
     */
    /* JADX WARN: Code restructure failed: missing block: B:50:0x00ba, code lost:
    
        if (r7.getInt("closed_botkeyboard_" + getTopicKeyString(), 0) == r5.i1()) goto L41;
     */
    /* JADX WARN: Removed duplicated region for block: B:23:0x005b  */
    /* JADX WARN: Removed duplicated region for block: B:26:0x0068  */
    /* JADX WARN: Removed duplicated region for block: B:52:0x00df  */
    /* JADX WARN: Removed duplicated region for block: B:59:0x005e  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void K1(fc7 fc7Var, boolean z, boolean z2) {
        TLRPC.TL_replyKeyboardMarkup tL_replyKeyboardMarkup;
        ty1 ty1Var;
        fc7 fc7Var2 = this.I3;
        if (fc7Var2 != null && fc7Var2 == this.b3 && fc7Var2 != fc7Var) {
            this.L3 = fc7Var;
            return;
        }
        fc7 fc7Var3 = this.b3;
        if (fc7Var3 != null) {
            if (fc7Var3 == fc7Var) {
                return;
            }
        } else if (fc7Var == null) {
            return;
        }
        if (this.w2 == null) {
            jz1 jz1Var = new jz1(this, this.D3, this.K4);
            this.w2 = jz1Var;
            jz1Var.setVisibility(8);
            this.Y0 = false;
            this.w2.setDelegate(new fx1(this));
            this.c2.addView(this.w2);
        }
        this.b3 = fc7Var;
        if (fc7Var != null) {
            TLRPC.ReplyMarkup replyMarkup = fc7Var.k.reply_markup;
            if (replyMarkup instanceof TLRPC.TL_replyKeyboardMarkup) {
                tL_replyKeyboardMarkup = (TLRPC.TL_replyKeyboardMarkup) replyMarkup;
                this.c3 = tL_replyKeyboardMarkup;
                jz1 jz1Var2 = this.w2;
                Point point = bm.q;
                jz1Var2.setPanelHeight(point.x <= point.y ? this.n3 : this.m3);
                if (this.c3 == null) {
                    SharedPreferences sharedPreferences = pk7.u1(this.R).a4;
                    if (this.b3 != this.I3 && fc7Var != null) {
                        if (this.c3.single_use) {
                        }
                        if (!this.c3.is_persistent) {
                        }
                    }
                    boolean z3 = true;
                    boolean z4 = z ? z3 : false;
                    this.w2.setButtons(this.c3);
                    if (z4 && (((ty1Var = this.F0) == null || ty1Var.length() == 0) && !U0())) {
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
                s2(true);
            }
        }
        tL_replyKeyboardMarkup = null;
        this.c3 = tL_replyKeyboardMarkup;
        jz1 jz1Var22 = this.w2;
        Point point2 = bm.q;
        jz1Var22.setPanelHeight(point2.x <= point2.y ? this.n3 : this.m3);
        if (this.c3 == null) {
        }
        s2(true);
    }

    public final void K2() {
        cy1 cy1Var = this.K0;
        if (cy1Var == null) {
            return;
        }
        boolean z = this.J1 && this.T1 && !this.u3 && !v1();
        ow1 ow1Var = this.b6;
        bm.r(ow1Var);
        if (z) {
            bm.h3(ow1Var, 250L);
        } else {
            cy1Var.setIconDimmed(false);
        }
    }

    @Override // nya
    public final void L(int i, boolean z) {
        fc7 fc7Var;
        ty1 ty1Var;
        TLRPC.TL_replyKeyboardMarkup tL_replyKeyboardMarkup;
        boolean z2;
        int i2;
        int i3;
        ghd ghdVar;
        boolean z3 = false;
        if (this.G2 != 0) {
            this.A3 = i;
            this.B3 = z;
            this.o3 = i > 0;
            J();
            return;
        }
        if (i > bm.M(50.0f) && this.o3 && !bm.E) {
            if (z) {
                this.n3 = i;
                pk7.d1().edit().putInt("kbd_height_land3", this.n3).commit();
            } else {
                this.m3 = i;
                pk7.d1().edit().putInt("kbd_height", this.m3).commit();
            }
        }
        if (this.o3 && this.X0 && this.V0 == null) {
            this.X0 = false;
        }
        boolean U0 = U0();
        oya oyaVar = this.b2;
        zv1 zv1Var = this.E3;
        if (U0) {
            int i4 = z ? this.n3 : this.m3;
            if (zv1Var != null && zv1Var.getParentLayout() != null) {
                i4 -= ((ActionBarLayout) zv1Var.getParentLayout()).t(false);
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
                ghd ghdVar2 = this.G7;
                if (ghdVar2 != null && i4 > 0 && this.U2 == 1) {
                    ((jhd) ghdVar2).h(i4);
                }
            }
            if (view != null) {
                FrameLayout.LayoutParams layoutParams = (FrameLayout.LayoutParams) view.getLayoutParams();
                if (!this.p4 && !this.o4 && (((i2 = layoutParams.width) != (i3 = bm.q.x) || layoutParams.height != i4) && ((ghdVar = this.G7) == null || i2 != -1 || layoutParams.height != -1))) {
                    if (ghdVar == null) {
                        layoutParams.width = i3;
                        layoutParams.height = i4;
                        view.setLayoutParams(layoutParams);
                    }
                    if (oyaVar != null) {
                        int i6 = this.p3;
                        this.p3 = layoutParams.height;
                        oyaVar.requestLayout();
                        l1();
                        if (this.X2 && !this.o3 && i6 != this.p3 && u1()) {
                            AnimatorSet animatorSet = new AnimatorSet();
                            this.W0 = animatorSet;
                            if (this.G7 != null) {
                                animatorSet.playTogether(ValueAnimator.ofFloat(this.p3 - i6, 0.0f));
                            } else {
                                animatorSet.playTogether(ObjectAnimator.ofFloat(view, (Property<View, Float>) View.TRANSLATION_Y, this.p3 - i6, 0.0f));
                            }
                            this.W0.setInterpolator(kb.w);
                            this.W0.setDuration(250L);
                            this.W0.addListener(new qx1(this, z3 ? 1 : 0));
                            bm.h3(this.M4, 50L);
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
        J();
        if (this.o3 && U0() && this.q4 == null) {
            i2(0, this.U2, true, true);
        } else if (!this.o3 && !U0() && (fc7Var = this.b3) != null && this.I3 != fc7Var && !K0() && !B() && !org.telegram.ui.ActionBar.e.hasSheets(zv1Var) && (((ty1Var = this.F0) == null || TextUtils.isEmpty(ty1Var.getText())) && (tL_replyKeyboardMarkup = this.c3) != null && !tL_replyKeyboardMarkup.rows.isEmpty())) {
            kb kbVar = oyaVar.I;
            if (kbVar.f) {
                kbVar.j();
            } else {
                kbVar.v = true;
            }
            i2(1, 1, false, true);
        }
        if (this.p3 != 0 && !(z2 = this.o3) && z2 != z4 && !U0()) {
            this.p3 = 0;
            oyaVar.requestLayout();
        }
        if (this.o3 && this.Z3) {
            this.Z3 = false;
            if (this.e4) {
                this.e4 = false;
                this.w2.setButtons(this.c3);
            }
            bm.r(this.g4);
        }
        l1();
    }

    public final boolean L0() {
        ty1 ty1Var = this.F0;
        return ty1Var != null && ty1Var.length() > 0;
    }

    public final void L1(fc7 fc7Var, String str, boolean z, boolean z2) {
        ty1 ty1Var;
        nia b;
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
                    c02 c02Var = this.G0;
                    xz1Var.N0(c02Var, ((xxa) c02Var.c).getText(), true);
                    return;
                }
                return;
            }
            TLRPC.User Z1 = (fc7Var == null || !qi3.y(this.F3)) ? null : pk7.u1(this.S.a).Z1(Long.valueOf(fc7Var.k.from_id.user_id));
            if ((this.d3 != 1 || z2) && Z1 != null && Z1.bot && !str.contains("@")) {
                Locale locale = Locale.US;
                b = nia.b(ho4.x(str, "@", moc.p(Z1)), this.F3, this.I3, getThreadMessage(), null, false, null, null, null, true, 0, 0, null, false);
            } else {
                b = nia.b(str, this.F3, this.I3, getThreadMessage(), null, false, null, null, null, true, 0, 0, null, false);
            }
            zv1 zv1Var = this.E3;
            b.K = zv1Var != null ? zv1Var.W6() : null;
            b.Q = this.l7;
            this.l7 = 0L;
            this.K0.setEffect(0L);
            u(b);
            pia.B(this.R).q0(b);
            return;
        }
        String obj = ty1Var.getText().toString();
        if (fc7Var != null && qi3.y(this.F3)) {
            user = pk7.u1(this.S.a).Z1(Long.valueOf(fc7Var.k.from_id.user_id));
        }
        TLRPC.User user2 = user;
        if ((this.d3 != 1 || z2) && user2 != null && user2.bot && !str.contains("@")) {
            Locale locale2 = Locale.US;
            str2 = ho4.x(str, "@", moc.p(user2)) + " " + obj.replaceFirst("^/[a-zA-Z@\\d_]{1,255}(\\s|$)", "");
        } else {
            StringBuilder m = o40.m(str, " ");
            m.append(obj.replaceFirst("^/[a-zA-Z@\\d_]{1,255}(\\s|$)", ""));
            str2 = m.toString();
        }
        this.G3 = true;
        this.F0.setText(str2);
        ty1 ty1Var2 = this.F0;
        ty1Var2.setSelection(ty1Var2.getText().length());
        this.G3 = false;
        xz1 xz1Var2 = this.O3;
        if (xz1Var2 != null) {
            xz1Var2.D0(this.F0.getText(), true, false);
        }
        if (this.o3 || this.U2 != -1) {
            return;
        }
        o1();
    }

    public final long L2(String str, Runnable runnable) {
        long j;
        op1 op1Var;
        RecordCircle recordCircle;
        if (!TextUtils.isEmpty(str)) {
            this.P6 = true;
        }
        try {
            if (!this.u3 && this.Q3 != null) {
                B1();
                if (runnable == null) {
                    j = 420;
                    if (!this.u3 || ((recordCircle = this.C2) != null && ChatActivityEnterView.this.j5)) {
                        this.X1 = 0L;
                        this.D1 = true;
                        H();
                    }
                    op1Var = new op1(this, str, runnable, (byte) 6);
                    if (j <= 0 || runnable == null) {
                        bm.h3(op1Var, j);
                        return j;
                    }
                    op1Var.run();
                    return j;
                }
            }
            H();
            op1Var = new op1(this, str, runnable, (byte) 6);
            if (j <= 0) {
            }
            bm.h3(op1Var, j);
            return j;
        } finally {
            this.D1 = false;
        }
        j = 0;
        if (!this.u3) {
        }
        this.X1 = 0L;
        this.D1 = true;
    }

    public final void M() {
        k0c k0cVar;
        BlendMode blendMode;
        int i = Build.VERSION.SDK_INT;
        ArrayList arrayList = this.p7;
        ImageView imageView = this.x2;
        wx1 wx1Var = this.g2;
        ux1 ux1Var = this.R0;
        boolean z = false;
        if (i < 29 || ((k0cVar = this.K4) == null ? !p0c.I.o() : !k0cVar.a())) {
            if (this.o7) {
                this.o7 = false;
                T1(ux1Var, false, null);
                T1(wx1Var, false, null);
                T1(this.m2, false, null);
                T1(imageView, false, null);
                int size = arrayList.size();
                int i2 = 0;
                while (i2 < size) {
                    Object obj = arrayList.get(i2);
                    i2++;
                    T1((View) obj, false, null);
                }
                T1(this.F0, false, null);
                return;
            }
            return;
        }
        if (this.m7 == null) {
            this.m7 = new Paint();
        }
        Paint paint = this.n7;
        if (paint == null) {
            paint = new Paint();
            this.n7 = paint;
        }
        Paint[] paintArr = {this.m7, paint};
        for (int i3 = 0; i3 < 2; i3++) {
            Paint paint2 = paintArr[i3];
            blendMode = BlendMode.PLUS;
            paint2.setBlendMode(blendMode);
            paint2.setColorFilter(new PorterDuffColorFilter(-1, PorterDuff.Mode.SRC_IN));
        }
        this.m7.setAlpha(xw7.I2);
        this.m7.setColorFilter(new PorterDuffColorFilter(fp2.f(0.2f, -1, J0(p0c.Je) | (-16777216)), PorterDuff.Mode.SRC_IN));
        this.n7.setAlpha(xw7.T1);
        this.o7 = true;
        T1(ux1Var, true, this.m7);
        T1(wx1Var, true, this.m7);
        boolean g1 = p0c.g1(k0cVar);
        T1(this.m2, g1, this.m7);
        T1(imageView, g1, this.m7);
        int size2 = arrayList.size();
        int i4 = 0;
        while (i4 < size2) {
            Object obj2 = arrayList.get(i4);
            i4++;
            T1((View) obj2, g1, this.m7);
        }
        ty1 ty1Var = this.F0;
        if (ty1Var != null && ty1Var.length() == 0) {
            z = true;
        }
        T1(ty1Var, z, this.n7);
    }

    public final void M0() {
        in5 in5Var = this.O;
        if (in5Var != null) {
            in5Var.f(true);
        }
        in5 in5Var2 = this.M;
        if (in5Var2 != null) {
            in5Var2.f(true);
        }
    }

    public final void M1(int i, long j) {
        boolean z;
        this.F3 = j;
        bm.g3(new gx1(this, (byte) 1));
        if (this.R != i) {
            this.z4.e();
            xw7 f = xw7.f(this.R);
            int i2 = xw7.n2;
            f.n(this, i2);
            xw7 f2 = xw7.f(this.R);
            int i3 = xw7.q2;
            f2.n(this, i3);
            xw7 f3 = xw7.f(this.R);
            int i4 = xw7.r2;
            f3.n(this, i4);
            xw7 f4 = xw7.f(this.R);
            int i5 = xw7.o2;
            f4.n(this, i5);
            xw7 f5 = xw7.f(this.R);
            int i6 = xw7.c6;
            f5.n(this, i6);
            xw7 f6 = xw7.f(this.R);
            int i7 = xw7.p2;
            f6.n(this, i7);
            xw7 f7 = xw7.f(this.R);
            int i8 = xw7.m2;
            f7.n(this, i8);
            xw7 f8 = xw7.f(this.R);
            int i9 = xw7.s;
            f8.n(this, i9);
            xw7 f9 = xw7.f(this.R);
            int i10 = xw7.t2;
            f9.n(this, i10);
            xw7 f10 = xw7.f(this.R);
            int i11 = xw7.v2;
            f10.n(this, i11);
            xw7 f11 = xw7.f(this.R);
            int i12 = xw7.g2;
            f11.n(this, i12);
            xw7 f12 = xw7.f(this.R);
            int i13 = xw7.B0;
            f12.n(this, i13);
            xw7 f13 = xw7.f(this.R);
            int i14 = xw7.K;
            f13.n(this, i14);
            xw7 f14 = xw7.f(this.R);
            int i15 = xw7.p1;
            f14.n(this, i15);
            xw7 f15 = xw7.f(this.R);
            int i16 = xw7.u2;
            f15.n(this, i16);
            xw7 f16 = xw7.f(this.R);
            int i17 = xw7.U2;
            f16.n(this, i17);
            xw7 f17 = xw7.f(this.R);
            int i18 = xw7.b3;
            f17.n(this, i18);
            xw7 f18 = xw7.f(this.R);
            int i19 = xw7.n5;
            f18.n(this, i19);
            xw7 f19 = xw7.f(this.R);
            int i20 = xw7.W3;
            f19.n(this, i20);
            this.R = i;
            this.S = k5.a(i);
            xw7.f(this.R).b(this, i2);
            xw7.f(this.R).b(this, i3);
            xw7.f(this.R).b(this, i4);
            xw7.f(this.R).b(this, i5);
            xw7.f(this.R).b(this, i6);
            xw7.f(this.R).b(this, i7);
            xw7.f(this.R).b(this, i8);
            xw7.f(this.R).b(this, i9);
            xw7.f(this.R).b(this, i10);
            xw7.f(this.R).b(this, i11);
            xw7.f(this.R).b(this, i12);
            xw7.f(this.R).b(this, i13);
            xw7.f(this.R).b(this, i14);
            xw7.f(this.R).b(this, i15);
            xw7.f(this.R).b(this, i16);
            xw7.f(this.R).b(this, i17);
            xw7.f(this.R).b(this, i18);
            xw7.f(this.R).b(this, i19);
            xw7.f(this.R).b(this, i20);
            z = true;
        } else {
            z = true;
        }
        this.A0 = z;
        if (qi3.y(this.F3)) {
            this.A0 = bf2.q(pk7.u1(this.S.a).M0(Long.valueOf(-this.F3)));
        }
        F2(false);
        z2(false);
        P();
        K();
        x2(false);
        if (this.F0 != null) {
            zv1 zv1Var = this.E3;
            G2((zv1Var == null || !zv1Var.getFragmentBeginToShow()) ? false : z);
        }
    }

    public final void M2() {
        fr3 fr3Var;
        if (this.r1 == null || this.P || qi3.B(this.F3)) {
            return;
        }
        vv6 vv6Var = new vv6();
        q1d q1dVar = this.r1;
        ah2 ah2Var = new ah2(vv6Var, (byte) 16);
        if (q1dVar.N && q1dVar.c == 2) {
            if (q1dVar.I != null) {
                q1dVar.k(true);
            }
            if (pk7.e1().getBoolean("voice_field_save_text", true)) {
                n7 n7Var = q1dVar.b0;
                if (n7Var == null && q1dVar.j0 == null && (fr3Var = q1dVar.f) != null) {
                    q1dVar.f = null;
                    if (khf.a == q1dVar) {
                        khf.a = null;
                    }
                    tp3 tp3Var = q1dVar.d;
                    if (tp3Var != null) {
                        tp3Var.d();
                    }
                    q1dVar.H = fr3Var;
                    q1dVar.I = ah2Var;
                    fr3Var.p();
                    bm.h3(q1dVar.J, 1200L);
                    zf4.b("VoiceLive: field: sent while listening, waiting for the last words");
                } else {
                    ah2Var.a(q1dVar.o(0L, -1L, (n7Var == null || n7Var.getText() == null) ? q1dVar.n : q1dVar.b0.getText().toString()));
                }
            } else {
                ah2Var.a(null);
            }
            MediaController.y().I1 = vv6Var;
        }
    }

    public final void N(boolean z) {
        fc7 fc7Var;
        boolean z2 = this.F3 < 0 && this.L4 && this.O2 == null && (l74.g(this.R).e(getEditText() != null ? getEditText().toString() : null, this.y7) > 0 || ((fc7Var = this.I3) != null && fc7.m3(fc7Var.k)));
        mn0 mn0Var = this.L7;
        boolean z3 = mn0Var.f != z2;
        mn0Var.a(z2, z);
        cy1 cy1Var = this.K0;
        if (cy1Var != null) {
            cy1Var.y = z2;
            cy1Var.invalidate();
        }
        if (z3) {
            Q(z);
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
    public final void N1(fc7 fc7Var, ac7 ac7Var, boolean z) {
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
        if (this.Q3 == null && this.T3 == null && this.O2 != fc7Var) {
            c0();
            byte b = 1;
            boolean z3 = this.O2 != null;
            this.O2 = fc7Var;
            this.P2 = z;
            sx1 sx1Var3 = this.p2;
            d1c d1cVar = this.e2;
            ImageView imageView = this.Q0;
            wx1 wx1Var = this.g2;
            a aVar = this.a1;
            if (fc7Var != null) {
                this.k7 = ac7Var != null ? ac7Var.j : fc7Var.k.invert_media;
                Z(false);
                this.u2.setOnClickListener(new rw1(this, (byte) 22));
                if (this.O2.B5()) {
                    long j = this.l5;
                    if (j > 0) {
                        this.u2.i(1, j, true);
                        this.u2.setLayoutParams(o6f.e(44, 44, 85));
                        this.u2.requestLayout();
                        sx1Var = sx1Var3;
                        this.u2.setOnLongClickListener(new s(this, fc7Var, ac7Var, b));
                        this.u2.setVisibility(0);
                        this.u2.setScaleX(0.1f);
                        this.u2.setScaleY(0.1f);
                        this.u2.setAlpha(0.0f);
                        this.u2.animate().alpha(1.0f).scaleX(1.0f).scaleY(1.0f).setDuration(150L).setInterpolator(a73.f).start();
                        k5 k5Var = this.S;
                        if (z) {
                            this.d0 = pk7.u1(k5Var.a).v1();
                            charSequence = this.O2.v;
                        } else {
                            this.d0 = pk7.u1(k5Var.a).H0();
                            charSequence = this.O2.z;
                        }
                        if (charSequence == null) {
                            ty1 ty1Var3 = this.F0;
                            TextPaint paint = ty1Var3 != null ? ty1Var3.getPaint() : null;
                            if (paint == null) {
                                paint = new TextPaint();
                                paint.setTextSize(bm.M(18.0f));
                            }
                            charSequence2 = r(this.O2.k.entities, charSequence, paint.getFontMetricsInt());
                        } else {
                            charSequence2 = "";
                        }
                        if (this.K2 == null && !z3) {
                            ty1 ty1Var4 = this.F0;
                            this.K2 = (ty1Var4 != null || ty1Var4.length() <= 0) ? null : this.F0.getText();
                            this.L2 = this.N3;
                        }
                        fc7 fc7Var2 = this.O2;
                        TLRPC.MessageMedia messageMedia = fc7Var2.k.media;
                        this.N3 = ((messageMedia instanceof TLRPC.TL_messageMediaWebPage) || !messageMedia.manual) && ((i2 = fc7Var2.D) == 0 || i2 == 19);
                        if (this.o3) {
                            ek1 ek1Var = new ek1(this, charSequence2, (byte) 27);
                            this.a0 = ek1Var;
                            bm.h3(ek1Var, 200L);
                        } else {
                            ek1 ek1Var2 = this.a0;
                            if (ek1Var2 != null) {
                                bm.r(ek1Var2);
                                this.a0 = null;
                            }
                            setFieldText(charSequence2);
                        }
                        ty1Var = this.F0;
                        if (ty1Var != null) {
                            ty1Var.requestFocus();
                        }
                        o1();
                        ty1Var2 = this.F0;
                        if (ty1Var2 != null) {
                            FrameLayout.LayoutParams layoutParams = (FrameLayout.LayoutParams) ty1Var2.getLayoutParams();
                            layoutParams.rightMargin = bm.M(4.0f);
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
                        d1cVar.setVisibility(8);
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
                this.u2.setLayoutParams(o6f.e(44, 44, 85));
                this.u2.requestLayout();
                this.u2.setOnLongClickListener(new s(this, fc7Var, ac7Var, b));
                this.u2.setVisibility(0);
                this.u2.setScaleX(0.1f);
                this.u2.setScaleY(0.1f);
                this.u2.setAlpha(0.0f);
                this.u2.animate().alpha(1.0f).scaleX(1.0f).scaleY(1.0f).setDuration(150L).setInterpolator(a73.f).start();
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
                fc7 fc7Var22 = this.O2;
                TLRPC.MessageMedia messageMedia2 = fc7Var22.k.media;
                this.N3 = ((messageMedia2 instanceof TLRPC.TL_messageMediaWebPage) || !messageMedia2.manual) && ((i2 = fc7Var22.D) == 0 || i2 == 19);
                if (this.o3) {
                }
                ty1Var = this.F0;
                if (ty1Var != null) {
                }
                o1();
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
                d1cVar.setVisibility(8);
                if (wx1Var != null) {
                }
                sx1Var.setVisibility(8);
                dy1Var = this.y2;
                if (dy1Var != null) {
                }
            } else {
                ek1 ek1Var3 = this.a0;
                if (ek1Var3 != null) {
                    bm.r(ek1Var3);
                    this.a0 = null;
                }
                cy1 cy1Var = this.u2;
                if (cy1Var != null) {
                    cy1Var.setVisibility(8);
                }
                this.d0 = -1;
                this.O3.l();
                sx1Var3.setVisibility(0);
                imageView.setScaleX(0.1f);
                imageView.setScaleY(0.1f);
                imageView.setAlpha(0.0f);
                imageView.setVisibility(8);
                int i3 = this.H0;
                c02 c02Var = this.G0;
                if (i3 <= 0 || c()) {
                    getSendButtonInternal().setScaleX(0.1f);
                    getSendButtonInternal().setScaleY(0.1f);
                    getSendButtonInternal().setAlpha(0.0f);
                    getSendButtonInternal().setVisibility(8);
                    c02Var.setScaleX(0.1f);
                    c02Var.setScaleY(0.1f);
                    c02Var.setAlpha(0.0f);
                    setSlowModeButtonVisible(false);
                    f = 1.0f;
                    d1cVar.setScaleX(1.0f);
                    this.F = 1.0f;
                    r2();
                    d1cVar.setVisibility(0);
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
                        c02Var.setScaleX(0.1f);
                        c02Var.setScaleY(0.1f);
                        f2 = 0.0f;
                        c02Var.setAlpha(0.0f);
                        setSlowModeButtonVisible(false);
                        i = 8;
                    } else {
                        f2 = 0.0f;
                        getSendButtonInternal().setScaleX(0.1f);
                        getSendButtonInternal().setScaleY(0.1f);
                        getSendButtonInternal().setAlpha(0.0f);
                        i = 8;
                        getSendButtonInternal().setVisibility(8);
                        c02Var.setScaleX(1.0f);
                        c02Var.setScaleY(1.0f);
                        c02Var.setAlpha(1.0f);
                        setSlowModeButtonVisible(true);
                    }
                    d1cVar.setScaleX(0.01f);
                    this.F = f2;
                    r2();
                    d1cVar.setVisibility(i);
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
                    zv1Var.I5 = null;
                    zv1Var.Z5 = null;
                    jc7 jc7Var = zv1Var.y5;
                    if (jc7Var != null) {
                        jc7Var.e(this.R, null, "", null, null, null);
                    }
                    this.M3 = null;
                    this.N3 = true;
                    zv1Var.C6();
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
                    this.O3.z1();
                }
                y2(1);
            }
            x2(true);
            G2(true);
            v2();
            E2();
        }
    }

    public final boolean N2() {
        ty1 ty1Var;
        if (this.P6) {
            return true;
        }
        if (this.s1 && ((ty1Var = this.F0) == null || ty1Var.length() == 0)) {
            this.s1 = false;
        }
        return this.s1;
    }

    public final boolean O0(boolean z, boolean z2, boolean z3) {
        TLRPC.TL_replyKeyboardMarkup tL_replyKeyboardMarkup;
        if (U0()) {
            if (this.U2 == 1 && (tL_replyKeyboardMarkup = this.c3) != null && z && this.b3 != null) {
                if (!tL_replyKeyboardMarkup.is_persistent) {
                    pk7.u1(this.R).a4.edit().putInt("closed_botkeyboard_" + getTopicKeyString(), this.b3.i1()).apply();
                }
            }
            if ((z && this.G2 != 0) || z2) {
                Z1(0, true);
                mz1 mz1Var = this.V0;
                if (mz1Var != null) {
                    mz1Var.r(true);
                }
                ty1 ty1Var = this.F0;
                if (ty1Var != null) {
                    ty1Var.requestFocus();
                }
                a2(false, true, false, true);
                if (this.n4) {
                    Q(true);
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
                ty1 ty1Var2 = this.F0;
                if (ty1Var2 != null) {
                    ty1Var2.requestFocus();
                }
            }
            return true;
        }
        return false;
    }

    public final void O1(boolean z, boolean z2) {
        g02 g02Var;
        ty1 ty1Var;
        sx1 sx1Var;
        ux1 ux1Var = this.R0;
        if (ux1Var != null) {
            if (this.l3 || ((sx1Var = this.f1) != null && sx1Var.getVisibility() == 0)) {
                this.h = 0.0f;
                this.n = 0.0f;
                w2();
                z2 = false;
            }
            g02 g02Var2 = g02.f;
            g02 g02Var3 = g02.e;
            if (!z || this.U2 != 0) {
                mz1 mz1Var = this.V0;
                int i = mz1Var == null ? pk7.d1().getInt("selected_page", 0) : mz1Var.getCurrentPage();
                g02Var = (i == 0 || !((this.y3 || this.z3) && ((ty1Var = this.F0) == null || TextUtils.isEmpty(ty1Var.getText())))) ? g02Var3 : i == 1 ? g02.c : g02Var2;
            } else if (!this.A0) {
                return;
            } else {
                g02Var = g02.d;
            }
            if (!this.A0 && g02Var == g02Var3) {
                g02Var3 = g02Var2;
            } else if (this.b || g02Var == g02Var3) {
                g02Var3 = g02Var;
            }
            ux1Var.j(g02Var3, z2);
            if (g02Var3 == g02Var2 && this.V0 == null) {
                uz6.e0(this.R).Z0(true, true, false, 0);
                ArrayList arrayList = pk7.u1(this.R).A3;
                int min = Math.min(10, arrayList.size());
                for (int i2 = 0; i2 < min; i2++) {
                    sy3.k((CharSequence) arrayList.get(i2));
                }
            }
        }
    }

    public final void O2(int i) {
        byte b;
        if (this.l1) {
            return;
        }
        if (this.r1 != null || pk7.e1().getBoolean("asr_live_text", true)) {
            q1d q1dVar = this.r1;
            byte b2 = 9;
            if (q1dVar != null && q1dVar.N && ((b = q1dVar.c) == 2 || b == 4)) {
                if (i != 1 && i != 2 && i != 4 && i != 5) {
                    bm.g3(new ow1(this, b2));
                    return;
                }
                q1dVar.l("field: record state " + i, true);
                return;
            }
            if (q1dVar == null || q1dVar.c != 3) {
                if (i == 0) {
                    bm.g3(new ow1(this, b2));
                    return;
                } else {
                    if (q1dVar != null) {
                        q1dVar.l("record state " + i, true);
                        return;
                    }
                    return;
                }
            }
            if (i == 1 || i == 2 || i == 4 || i == 5 || i == 0) {
                q1dVar.l("review: record state " + i, true);
            }
        }
    }

    public final void P() {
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
        if (qi3.y(this.F3)) {
            TLRPC.Chat M0 = pk7.u1(this.S.a).M0(Long.valueOf(-this.F3));
            z = bf2.T(M0) && !M0.megagroup;
            if (z && !M0.creator && ((tL_chatAdminRights = M0.admin_rights) == null || !tL_chatAdminRights.post_messages)) {
                this.T2 = false;
            }
            this.y0 = bf2.s(M0);
            this.z0 = bf2.v(M0);
        } else {
            z = false;
        }
        if (!hqa.t0) {
            this.T2 = false;
        }
        if (this.T2) {
            if (hqa.M0) {
                CameraController.getInstance().initCamera(null);
            }
            z2 = pk7.e1().getBoolean(z ? "currentModeVideoChannel" : "currentModeVideo", z);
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
        ty1 ty1Var;
        ArrayList arrayList2;
        long j;
        AnimatorSet animatorSet;
        long j2;
        AnimatorSet animatorSet2;
        lq0 lq0Var;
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
            luc lucVar = this.g1;
            if (lucVar != null) {
                lucVar.a(true);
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
                w2();
                this.j3 = new AnimatorSet();
                ArrayList arrayList3 = new ArrayList();
                arrayList3.add(ObjectAnimator.ofFloat(ux1Var, rx1Var3, this.B0 ? 0.5f : 1.0f));
                arrayList3.add(ObjectAnimator.ofFloat(ux1Var, rx1Var2, 1.0f));
                arrayList3.add(ObjectAnimator.ofFloat(this.h1, (Property<fd9, Float>) property3, 0.0f));
                arrayList3.add(ObjectAnimator.ofFloat(this.h1, (Property<fd9, Float>) property2, 0.0f));
                arrayList3.add(ObjectAnimator.ofFloat(this.h1, (Property<fd9, Float>) property, 0.0f));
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
                lq0 lq0Var2 = this.m0;
                if (lq0Var2 != null) {
                    lq0Var2.setAlpha(0.0f);
                    this.m0.setScaleY(0.0f);
                    this.m0.setScaleX(0.0f);
                    this.j3.playTogether(ObjectAnimator.ofFloat(this.m0, (Property<lq0, Float>) property3, 1.0f), ObjectAnimator.ofFloat(this.m0, (Property<lq0, Float>) property2, 1.0f), ObjectAnimator.ofFloat(this.m0, (Property<lq0, Float>) property, 1.0f));
                }
                this.j3.setDuration(150L);
                this.j3.addListener(new qx1(this, (byte) 4));
            } else {
                boolean z2 = this.z5;
                fd9 fd9Var = this.h1;
                if (fd9Var != null && !z2) {
                    fd9Var.d();
                }
                AnimatorSet animatorSet4 = new AnimatorSet();
                ArrayList arrayList4 = new ArrayList();
                boolean z3 = this.d1;
                long j3 = 600;
                Property property4 = View.TRANSLATION_X;
                if (z3) {
                    arrayList4.add(ObjectAnimator.ofFloat(this.g1, (Property<luc, Float>) property3, 0.0f));
                    arrayList4.add(ObjectAnimator.ofFloat(this.g1, (Property<luc, Float>) property4, -bm.M(20.0f)));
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
                        A2();
                        if (z2 && (ty1Var = this.F0) != null) {
                            ty1Var.setAlpha(0.0f);
                        }
                        ObjectAnimator ofFloat2 = ObjectAnimator.ofFloat(this.F0, (Property<ty1, Float>) property3, 1.0f);
                        arrayList = arrayList4;
                        ofFloat2.setStartDelay(z2 ? 600L : 750L);
                        ofFloat2.setDuration(z2 ? 360L : 200L);
                        if (z2) {
                            ofFloat2.setInterpolator(a73.g);
                        }
                        i = 1;
                        animatorSet4.playTogether(ofFloat2);
                    } else {
                        ty1Var3.setAlpha(1.0f);
                        this.H = 0.0f;
                        A2();
                        arrayList = arrayList4;
                        i = 1;
                    }
                    if (z2) {
                        arrayList2 = arrayList;
                    } else {
                        vg9 vg9Var = this.i1;
                        float[] fArr = new float[i];
                        fArr[0] = 0.0f;
                        ObjectAnimator ofFloat3 = ObjectAnimator.ofFloat(vg9Var, (Property<vg9, Float>) property3, fArr);
                        arrayList2 = arrayList;
                        arrayList2.add(ofFloat3);
                        vg9 vg9Var2 = this.i1;
                        float[] fArr2 = new float[i];
                        fArr2[0] = -bm.M(20.0f);
                        arrayList2.add(ObjectAnimator.ofFloat(vg9Var2, (Property<vg9, Float>) property4, fArr2));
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
                    this.z7 = Math.max(this.z7, SystemClock.uptimeMillis() + 270);
                    if (wx1Var != null) {
                        ViewPropertyAnimator viewPropertyAnimator2 = this.f2;
                        if (viewPropertyAnimator2 != null) {
                            viewPropertyAnimator2.cancel();
                            this.f2 = null;
                        }
                        this.k2 = 0.0f;
                        wx1Var.setAlpha(0.0f);
                    }
                    r2();
                    j = 260;
                    bm.h3(new ow1(this, (byte) 8), 260L);
                } else {
                    j = 260;
                    if (wx1Var != null) {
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
                        j2 = 260;
                        animatorSet.playTogether(ObjectAnimator.ofFloat(wx1Var, (Property<wx1, Float>) property3, 1.0f), ObjectAnimator.ofFloat(wx1Var, (Property<wx1, Float>) property2, 1.0f), ObjectAnimator.ofFloat(wx1Var, (Property<wx1, Float>) property, 1.0f));
                        animatorSet.setDuration(150L);
                        this.n = 0.0f;
                        this.h = !z2 ? 0.6f : 0.0f;
                        w2();
                        AnimatorSet animatorSet5 = new AnimatorSet();
                        float f2 = z2 ? 0.6f : 0.0f;
                        animatorSet2 = animatorSet;
                        animatorSet5.playTogether(ObjectAnimator.ofFloat(this.h1, (Property<fd9, Float>) property3, 0.0f), ObjectAnimator.ofFloat(this.h1, (Property<fd9, Float>) property2, f2), ObjectAnimator.ofFloat(this.h1, (Property<fd9, Float>) property, f2), ObjectAnimator.ofFloat(ux1Var, rx1Var3, !this.B0 ? 0.5f : 1.0f), ObjectAnimator.ofFloat(ux1Var, rx1Var2, 1.0f));
                        lq0Var = this.m0;
                        if (lq0Var != null) {
                            lq0Var.setAlpha(0.0f);
                            this.m0.setScaleY(0.0f);
                            this.m0.setScaleX(0.0f);
                            animatorSet5.playTogether(ObjectAnimator.ofFloat(this.m0, (Property<lq0, Float>) property3, 1.0f), ObjectAnimator.ofFloat(this.m0, (Property<lq0, Float>) property2, 1.0f), ObjectAnimator.ofFloat(this.m0, (Property<lq0, Float>) property, 1.0f));
                        }
                        animatorSet5.setDuration(!z2 ? j2 : 150L);
                        if (z2) {
                            animatorSet5.setInterpolator(a73.g);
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
                w2();
                AnimatorSet animatorSet52 = new AnimatorSet();
                if (z2) {
                }
                animatorSet2 = animatorSet;
                animatorSet52.playTogether(ObjectAnimator.ofFloat(this.h1, (Property<fd9, Float>) property3, 0.0f), ObjectAnimator.ofFloat(this.h1, (Property<fd9, Float>) property2, f2), ObjectAnimator.ofFloat(this.h1, (Property<fd9, Float>) property, f2), ObjectAnimator.ofFloat(ux1Var, rx1Var3, !this.B0 ? 0.5f : 1.0f), ObjectAnimator.ofFloat(ux1Var, rx1Var2, 1.0f));
                lq0Var = this.m0;
                if (lq0Var != null) {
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
            zf4.g(e, true);
        }
    }

    public final void P2() {
        if ((this.r1 == null && !jhf.a()) || this.N2 || this.l1) {
            return;
        }
        E0().v();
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
        if (this.O2 != null || this.u3 || v1()) {
            return;
        }
        boolean z5 = this.Y2 ? false : z;
        I2();
        ty1 ty1Var = this.F0;
        CharSequence q1 = ty1Var == null ? "" : bm.q1(ty1Var.getTextToUse());
        int i4 = this.H0;
        cy1 cy1Var2 = this.K0;
        rx1 rx1Var = this.O4;
        a aVar2 = this.a1;
        Property property = View.SCALE_X;
        Property property2 = View.SCALE_Y;
        Property property3 = View.ALPHA;
        d1c d1cVar = this.e2;
        ay1 ay1Var = this.c1;
        c02 c02Var = this.G0;
        wx1 wx1Var4 = this.g2;
        ImageView imageView4 = this.Q0;
        boolean z6 = z5;
        if (i4 <= 0 || i4 == Integer.MAX_VALUE || Z0()) {
            int length = q1.length();
            mn0 mn0Var = this.K7;
            if (length > 0 || this.w3 || this.s2 || this.Q3 != null || this.T3 != null || ((this.H0 == Integer.MAX_VALUE && !Z0()) || ((this.R7 && getStarsPrice() > 0) || mn0Var.f))) {
                ty1 ty1Var2 = this.F0;
                String caption = ty1Var2 == null ? null : ty1Var2.getCaption();
                boolean z7 = caption != null && (getSendButtonInternal().getVisibility() == 0 || ((wx1Var2 = this.T0) != null && wx1Var2.getVisibility() == 0));
                boolean z8 = caption == null && (imageView4.getVisibility() == 0 || ((wx1Var = this.T0) != null && wx1Var.getVisibility() == 0));
                int J0 = (this.H0 != Integer.MAX_VALUE || Z0()) ? J0(p0c.Je) : J0(p0c.Fl);
                boolean S0 = S0();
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
                    p0c.F1(background, Color.argb(24, red, green, blue), true);
                } else {
                    str = caption;
                    aVar = aVar2;
                    imageView = imageView4;
                }
                if (aVar.getVisibility() != 0 && c02Var.getVisibility() != 0 && !z7 && !z8 && !mn0Var.f) {
                    v02 v02Var = this.H7;
                    if (v02Var != null) {
                        v02Var.e(0, S0 && !N2(), true);
                        if (wx1Var4 != null) {
                            ViewPropertyAnimator viewPropertyAnimator = this.f2;
                            if (viewPropertyAnimator != null) {
                                viewPropertyAnimator.cancel();
                                this.f2 = null;
                            }
                            ViewPropertyAnimator animate = wx1Var4.animate();
                            float f2 = z(S0) ? 0.0f : 1.0f;
                            this.k2 = f2;
                            ViewPropertyAnimator duration = animate.alpha(f2).scaleX(z(S0) ? 0.5f : 1.0f).scaleY(z(S0) ? 0.5f : 1.0f).setInterpolator(a73.h).setDuration(320L);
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
                        if (c02Var.getVisibility() == 0) {
                            c02Var.setScaleX(0.1f);
                            c02Var.setScaleY(0.1f);
                            c02Var.setAlpha(0.0f);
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
                        if (d1cVar != null) {
                            d1cVar.setVisibility(i);
                            if (this.O3 != null && getVisibility() == 0) {
                                this.O3.J();
                            }
                            y2(0);
                            v02 v02Var2 = this.H7;
                            if (v02Var2 != null) {
                                v02Var2.e(0, S0 && !N2(), true);
                                if (wx1Var4 != null) {
                                    float f3 = z(S0) ? 0.0f : 1.0f;
                                    this.k2 = f3;
                                    wx1Var4.setAlpha(f3);
                                    wx1Var4.setScaleX(z(S0) ? 0.5f : 1.0f);
                                    wx1Var4.setScaleY(z(S0) ? 0.5f : 1.0f);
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
                            if (xz1Var != null && xz1Var.M()) {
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
                            imageView3.animate().translationX(z3 ? -o40.d(64.0f, cy1Var.l(), 0) : bm.M(42.0f)).setDuration(320L).setInterpolator(a73.h).start();
                            return;
                        } else {
                            imageView3.setTranslationX(z3 ? -o40.d(64.0f, cy1Var.l(), 0) : bm.M(42.0f));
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
                    if (d1cVar != null) {
                        this.h3 = new AnimatorSet();
                        ArrayList arrayList = new ArrayList();
                        arrayList.add(ObjectAnimator.ofFloat(d1cVar, rx1Var, 0.0f));
                        arrayList.add(ObjectAnimator.ofFloat(d1cVar, (Property<d1c, Float>) property, 0.5f));
                        ViewPropertyAnimator viewPropertyAnimator2 = this.f2;
                        if (viewPropertyAnimator2 != null) {
                            viewPropertyAnimator2.cancel();
                            this.f2 = null;
                        }
                        v02 v02Var3 = this.H7;
                        if (v02Var3 != null) {
                            v02Var3.e(0, S0 && !N2(), true);
                            if (wx1Var4 != null) {
                                float f4 = z(S0) ? 0.0f : 1.0f;
                                this.k2 = f4;
                                arrayList.add(ObjectAnimator.ofFloat(wx1Var4, (Property<wx1, Float>) property3, f4));
                                arrayList.add(ObjectAnimator.ofFloat(wx1Var4, (Property<wx1, Float>) property, z(S0) ? 0.5f : 1.0f));
                                arrayList.add(ObjectAnimator.ofFloat(wx1Var4, (Property<wx1, Float>) property2, z(S0) ? 0.5f : 1.0f));
                            }
                        } else if (wx1Var4 != null) {
                            this.k2 = 0.0f;
                            arrayList.add(ObjectAnimator.ofFloat(wx1Var4, (Property<wx1, Float>) property3, 0.0f));
                            arrayList.add(ObjectAnimator.ofFloat(wx1Var4, (Property<wx1, Float>) property, 0.5f));
                            arrayList.add(ObjectAnimator.ofFloat(wx1Var4, (Property<wx1, Float>) property2, 0.5f));
                        }
                        xz1 xz1Var2 = this.O3;
                        boolean z9 = xz1Var2 != null && xz1Var2.M();
                        this.A2 = true;
                        dy1 dy1Var = this.y2;
                        if (dy1Var != null) {
                            dy1Var.setScaleY(1.0f);
                            dy1 dy1Var2 = this.y2;
                            if (z9) {
                                dy1Var2.setTag(null);
                                arrayList.add(ObjectAnimator.ofFloat(this.y2, (Property<dy1, Float>) property3, 0.0f));
                                arrayList.add(ObjectAnimator.ofFloat(this.y2, (Property<dy1, Float>) property, 0.0f));
                                arrayList.add(o(0.0f));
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
                        y2(0);
                        if (this.O3 != null && getVisibility() == 0) {
                            this.O3.J();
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
                    if (c02Var.getVisibility() == 0) {
                        float[] fArr4 = new float[1];
                        fArr4[r15] = 0.1f;
                        arrayList2.add(ObjectAnimator.ofFloat(c02Var, (Property<c02, Float>) property, fArr4));
                        float[] fArr5 = new float[1];
                        fArr5[r15] = 0.1f;
                        arrayList2.add(ObjectAnimator.ofFloat(c02Var, (Property<c02, Float>) property2, fArr5));
                        float[] fArr6 = new float[1];
                        fArr6[r15] = 0.0f;
                        arrayList2.add(ObjectAnimator.ofFloat(c02Var, (Property<c02, Float>) property3, fArr6));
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
                            arrayList2.add(p(true));
                            getSendButtonInternal().setVisibility(r15);
                        }
                        this.g3.playTogether(arrayList2);
                        this.g3.setDuration(220L);
                        this.g3.setInterpolator(a73.h);
                        this.g3.addListener(new v5((Object) this, (Object) str, (byte) 11));
                        this.g3.start();
                    }
                    imageView2 = imageView;
                    if (str == null) {
                    }
                    this.g3.playTogether(arrayList2);
                    this.g3.setDuration(220L);
                    this.g3.setInterpolator(a73.h);
                    this.g3.addListener(new v5((Object) this, (Object) str, (byte) 11));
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
            if (this.V0 == null || !this.X0 || (!(this.m4 || (this.n4 && this.G2 == 2)) || bm.E || this.R7)) {
                if (getSendButtonInternal().getVisibility() == 0 || imageView4.getVisibility() == 0 || (((wx1Var3 = this.T0) != null && wx1Var3.getVisibility() == 0) || c02Var.getVisibility() == 0)) {
                    if (!z6) {
                        c02Var.setScaleX(0.1f);
                        c02Var.setScaleY(0.1f);
                        c02Var.setAlpha(0.0f);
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
                        if (d1cVar != null) {
                            if (getVisibility() == 0) {
                                this.O3.z1();
                            }
                            this.F = 1.0f;
                            r2();
                            d1cVar.setScaleX(1.0f);
                            d1cVar.setVisibility(0);
                            y2(1);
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
                        if (xz1Var3 != null && xz1Var3.M()) {
                            h0();
                        }
                        if (this.y2 != null) {
                            xz1 xz1Var4 = this.O3;
                            if (xz1Var4 != null && xz1Var4.M()) {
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
                        if (d1cVar != null) {
                            if (d1cVar.getVisibility() != 0) {
                                d1cVar.setVisibility(0);
                                this.F = 0.0f;
                                r2();
                                d1cVar.setScaleX(0.0f);
                            }
                            this.h3 = new AnimatorSet();
                            ArrayList arrayList3 = new ArrayList();
                            arrayList3.add(ObjectAnimator.ofFloat(d1cVar, rx1Var, 1.0f));
                            arrayList3.add(ObjectAnimator.ofFloat(d1cVar, (Property<d1c, Float>) property, 1.0f));
                            v02 v02Var4 = this.H7;
                            if (v02Var4 != null) {
                                v02Var4.e(0, false, true);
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
                            boolean z10 = xz1Var5 != null && xz1Var5.M();
                            this.A2 = false;
                            if (z10) {
                                h0();
                            }
                            dy1 dy1Var3 = this.y2;
                            if (dy1Var3 != null) {
                                if (z10) {
                                    dy1Var3.setVisibility(0);
                                    this.y2.setTag(1);
                                    this.y2.setPivotX(bm.M(44.0f));
                                    arrayList3.add(ObjectAnimator.ofFloat(this.y2, (Property<dy1, Float>) property3, 1.0f));
                                    arrayList3.add(ObjectAnimator.ofFloat(this.y2, (Property<dy1, Float>) property, 1.0f));
                                    arrayList3.add(o(0.0f));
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
                            y2(1);
                            if (getVisibility() == 0) {
                                this.O3.z1();
                            }
                        }
                        aVar2.setVisibility(0);
                        this.g3 = new AnimatorSet();
                        this.k3 = (byte) 2;
                        ArrayList arrayList4 = new ArrayList();
                        zv1 zv1Var = this.E3;
                        TLRPC.Chat f5 = zv1Var == null ? null : zv1Var.f();
                        TLRPC.UserFull userFull = zv1Var == null ? this.L : zv1Var.v8;
                        if (f5 != null) {
                            if (!bf2.v(f5)) {
                                if (!bf2.s(f5)) {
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
                                } else if (c02Var.getVisibility() == 0) {
                                    float[] fArr22 = new float[i2];
                                    fArr22[0] = 0.1f;
                                    arrayList4.add(ObjectAnimator.ofFloat(c02Var, (Property<c02, Float>) property, fArr22));
                                    float[] fArr23 = new float[i2];
                                    fArr23[0] = 0.1f;
                                    arrayList4.add(ObjectAnimator.ofFloat(c02Var, (Property<c02, Float>) property2, fArr23));
                                    float[] fArr24 = new float[i2];
                                    fArr24[0] = 0.0f;
                                    arrayList4.add(ObjectAnimator.ofFloat(c02Var, (Property<c02, Float>) property3, fArr24));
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
                c02Var.setScaleX(0.1f);
                c02Var.setScaleY(0.1f);
                c02Var.setAlpha(0.0f);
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
                if (d1cVar != null) {
                    if (getVisibility() == 0) {
                        this.O3.z1();
                    }
                    d1cVar.setVisibility(0);
                    y2(1);
                }
                this.A2 = false;
                xz1 xz1Var6 = this.O3;
                boolean z11 = xz1Var6 != null && xz1Var6.M();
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
                if (d1cVar != null && !this.l3) {
                    d1cVar.setVisibility(0);
                    this.h3 = new AnimatorSet();
                    ArrayList arrayList5 = new ArrayList();
                    arrayList5.add(ObjectAnimator.ofFloat(d1cVar, rx1Var, 1.0f));
                    arrayList5.add(ObjectAnimator.ofFloat(d1cVar, (Property<d1c, Float>) property, 1.0f));
                    v02 v02Var5 = this.H7;
                    if (v02Var5 != null) {
                        v02Var5.e(0, false, true);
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
                    boolean z12 = xz1Var7 != null && xz1Var7.M();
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
                            this.y2.setPivotX(bm.M(44.0f));
                            arrayList5.add(ObjectAnimator.ofFloat(this.y2, (Property<dy1, Float>) property3, 1.0f));
                            arrayList5.add(ObjectAnimator.ofFloat(this.y2, (Property<dy1, Float>) property, 1.0f));
                            arrayList5.add(o(0.0f));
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
                    y2(1);
                    if (getVisibility() == 0) {
                        this.O3.z1();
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
                } else if (c02Var.getVisibility() == 0) {
                    arrayList6.add(ObjectAnimator.ofFloat(c02Var, (Property<c02, Float>) property, 0.1f));
                    arrayList6.add(ObjectAnimator.ofFloat(c02Var, (Property<c02, Float>) property2, 0.1f));
                    arrayList6.add(ObjectAnimator.ofFloat(c02Var, (Property<c02, Float>) property3, 0.0f));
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
        } else if (c02Var.getVisibility() != 0) {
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
                if (d1cVar != null) {
                    this.h3 = new AnimatorSet();
                    ArrayList arrayList7 = new ArrayList();
                    arrayList7.add(ObjectAnimator.ofFloat(d1cVar, rx1Var, 0.0f));
                    arrayList7.add(ObjectAnimator.ofFloat(d1cVar, (Property<d1c, Float>) property, 0.5f));
                    this.A2 = false;
                    xz1 xz1Var8 = this.O3;
                    boolean z13 = xz1Var8 != null && xz1Var8.M();
                    if (z13) {
                        h0();
                    }
                    v02 v02Var6 = this.H7;
                    if (v02Var6 != null) {
                        v02Var6.e(0, false, true);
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
                            this.y2.setPivotX(bm.M(44.0f));
                            arrayList7.add(o(0.0f));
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
                    y2(0);
                    if (this.O3 != null && getVisibility() == 0) {
                        this.O3.J();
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
                arrayList8.add(ObjectAnimator.ofFloat(c02Var, (Property<c02, Float>) property, fArr34));
                float[] fArr35 = new float[1];
                fArr35[r152] = 1.0f;
                arrayList8.add(ObjectAnimator.ofFloat(c02Var, (Property<c02, Float>) property2, fArr35));
                float[] fArr36 = new float[1];
                fArr36[r152] = 1.0f;
                arrayList8.add(ObjectAnimator.ofFloat(c02Var, (Property<c02, Float>) property3, fArr36));
                setSlowModeButtonVisible(true);
                this.g3.playTogether(arrayList8);
                this.g3.setDuration(220L);
                this.g3.setInterpolator(a73.h);
                this.g3.addListener(new qx1(this, (byte) 6));
                this.g3.start();
            } else {
                c02Var.setScaleX(1.0f);
                c02Var.setScaleY(1.0f);
                c02Var.setAlpha(1.0f);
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
                if (d1cVar != null) {
                    d1cVar.setVisibility(i3);
                    if (this.O3 != null && getVisibility() == 0) {
                        this.O3.J();
                    }
                    z4 = false;
                    y2(0);
                    v02 v02Var7 = this.H7;
                    if (v02Var7 != null) {
                        v02Var7.e(0, false, false);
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
                boolean z14 = xz1Var9 != null && xz1Var9.M();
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

    public final void Q0() {
        A1();
        this.R3 = null;
        this.Q3 = null;
        this.S3 = null;
        this.T3 = null;
        luc lucVar = this.g1;
        if (lucVar != null) {
            lucVar.a(true);
        }
        vg9 vg9Var = this.i1;
        if (vg9Var != null) {
            vg9Var.setAlpha(1.0f);
            this.i1.setTranslationX(0.0f);
        }
        luc lucVar2 = this.g1;
        if (lucVar2 != null) {
            lucVar2.setAlpha(1.0f);
            this.g1.setTranslationX(0.0f);
        }
        ty1 ty1Var = this.F0;
        if (ty1Var != null) {
            ty1Var.setAlpha(1.0f);
            this.H = 0.0f;
            A2();
            this.F0.requestFocus();
        }
        sx1 sx1Var = this.f1;
        if (sx1Var != null) {
            sx1Var.setVisibility(8);
        }
        Y0();
    }

    public final void Q1(CharSequence charSequence, boolean z) {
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
                xz1Var.D0(this.F0.getText(), true, z);
            }
        }
    }

    public final void R() {
        if (this.V0 != null) {
            Point point = bm.q;
            int i = point.x > point.y ? this.n3 : this.m3;
            int M = ((((this.d2 - bm.m) - bm.n) - bm.M(6.0f)) - org.telegram.ui.ActionBar.a.getCurrentActionBarHeight()) - getHeight();
            if (this.G2 == 2) {
                M = Math.min(M, bm.M(175.0f) + i);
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
                qy1 qy1Var = this.i4;
                if (i2 > M) {
                    ow1 ow1Var = new ow1(this, (byte) 27);
                    this.V0.setLayerType(2, null);
                    if (this.w) {
                        this.x = ow1Var;
                    } else {
                        AnimatorSet animatorSet2 = new AnimatorSet();
                        ghd ghdVar = this.G7;
                        int i3 = this.s4 - i;
                        if (ghdVar != null) {
                            animatorSet2.playTogether(ValueAnimator.ofInt(-i3), ValueAnimator.ofInt(-(this.s4 - i)));
                        } else {
                            animatorSet2.playTogether(ObjectAnimator.ofInt(this, qy1Var, -i3), ObjectAnimator.ofInt(this.V0, qy1Var, -(this.s4 - i)));
                            ((ObjectAnimator) animatorSet2.getChildAnimations().get(0)).addUpdateListener(new sw1(this, (byte) 3));
                        }
                        animatorSet2.setDuration(300L);
                        animatorSet2.setInterpolator(a73.f);
                        animatorSet2.addListener(new v5((Object) this, (Object) ow1Var, (byte) 10));
                        this.q4 = animatorSet2;
                        animatorSet2.start();
                    }
                } else {
                    if (this.G7 == null) {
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
                    ghd ghdVar2 = this.G7;
                    int i4 = this.s4 - i;
                    if (ghdVar2 != null) {
                        animatorSet3.playTogether(ValueAnimator.ofInt(-i4), ValueAnimator.ofInt(-(this.s4 - i)));
                    } else {
                        animatorSet3.playTogether(ObjectAnimator.ofInt(this, qy1Var, -i4), ObjectAnimator.ofInt(this.V0, qy1Var, -(this.s4 - i)));
                        ((ObjectAnimator) animatorSet3.getChildAnimations().get(0)).addUpdateListener(new sw1(this, (byte) 4));
                    }
                    animatorSet3.setDuration(300L);
                    animatorSet3.setInterpolator(a73.f);
                    animatorSet3.addListener(new qx1(this, b));
                    this.q4 = animatorSet3;
                    this.V0.setLayerType(2, null);
                    animatorSet3.start();
                }
                ghd ghdVar3 = this.G7;
                if (ghdVar3 != null) {
                    ((jhd) ghdVar3).h(M);
                }
            }
        }
    }

    public void R0(boolean z) {
        if (this.v2 == null || !this.U3) {
            return;
        }
        gx1 gx1Var = this.W;
        if (gx1Var != null) {
            bm.r(gx1Var);
        }
        this.U3 = false;
        this.V3 = false;
        if (this.W3) {
            this.J7.a(false, z);
        }
    }

    public final void R1(boolean z, boolean z2) {
        this.w3 = z;
        Q(z2);
    }

    public final void S() {
        this.N7 = E(true);
        t0();
        float E = E(false);
        if (this.M7 != E) {
            this.M7 = E;
            f1(E);
        }
    }

    /* JADX WARN: Code restructure failed: missing block: B:12:0x0041, code lost:
    
        if ((r3.getLineRight(0) + r0) >= ((r5.getWidth() - r5.getPaddingLeft()) - r5.getPaddingRight())) goto L16;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final boolean S0() {
        ty1 ty1Var = this.F0;
        if (ty1Var != null) {
            if (TextUtils.isEmpty(ty1Var.getCaption())) {
                ty1 ty1Var2 = this.F0;
                int M = bm.M(44.0f);
                Layout layout = ty1Var2.getLayout();
                if (layout != null) {
                    if (layout.getLineCount() > 0) {
                        if (layout.getLineCount() <= 1) {
                        }
                    }
                }
            }
        }
        return wi6.a0;
    }

    public void S1(float f, float f2, float f3, boolean z) {
        int M;
        float f4 = 1.0f - f3;
        float f5 = f * f4;
        float f6 = f2 * f4;
        this.r = (f3 * 0.5f) + 0.5f;
        this.s = f3;
        w2();
        float f7 = -f5;
        this.R0.setTranslationX(f7);
        if (this.F0 == null) {
            M = 0;
        } else {
            int M2 = bm.M(40.0f);
            bja bjaVar = this.q0;
            M = M2 + ((bjaVar == null || bjaVar.getVisibility() != 0) ? 0 : bm.M(18.0f));
        }
        this.I = f7 - (M * f4);
        fd9 fd9Var = this.h1;
        if (fd9Var != null) {
            fd9Var.setTranslationX(f7);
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
        r2();
        A2();
        float f8 = f5 * f4;
        if (this.J != f8) {
            this.J = f8;
            vg9 vg9Var = this.i1;
            if (vg9Var != null) {
                vg9Var.setTranslationX(f8);
                this.i1.invalidate();
            }
        }
        if (this.F0 != null) {
            float V1 = bm.V1(0.88f, 1.0f, f3);
            this.F0.setPivotX(0.0f);
            this.F0.setPivotY(r9.getMeasuredHeight() / 2.0f);
            this.F0.setScaleX(V1);
            this.F0.setScaleY(V1);
            this.F0.setHintRightOffset(bm.Y1(f3, bm.M(60.0f), 0));
        }
    }

    public final void T() {
        float f = this.J7.e;
        if (this.v2 != null) {
            float measuredHeight = getMeasuredHeight() - this.I7.f;
            this.v2.setTranslationY(measuredHeight - (r4.getMeasuredHeight() * f));
            this.v2.setVisibility(f > 0.0f ? 0 : 8);
        }
        boolean z = f > 0.0f;
        if (this.e7 != z) {
            sx1 sx1Var = this.o2;
            FrameLayout.LayoutParams layoutParams = (FrameLayout.LayoutParams) sx1Var.getLayoutParams();
            int i = z ? this.v2.getLayoutParams().height : 0;
            layoutParams.topMargin = i;
            layoutParams.topMargin = bm.M(9.0f) + i;
            sx1Var.setLayoutParams(layoutParams);
            this.e7 = z;
            setMinimumHeight(bm.M(44.0f) + (z ? this.v2.getLayoutParams().height : 0));
            if (this.o4) {
                if (this.G2 == 0) {
                    a2(false, true, false, true);
                } else {
                    R();
                }
            }
        }
    }

    public final boolean T0() {
        return this.O2 != null;
    }

    public final AnimatorSet T2() {
        a aVar = this.a1;
        if (aVar == null) {
            return null;
        }
        AnimatorSet animatorSet = new AnimatorSet();
        animatorSet.playTogether(ObjectAnimator.ofFloat(aVar, (Property<a, Float>) View.ALPHA, 0.0f, 1.0f), ObjectAnimator.ofFloat(aVar, (Property<a, Float>) View.SCALE_X, 0.6f, 1.0f), ObjectAnimator.ofFloat(aVar, (Property<a, Float>) View.SCALE_Y, 0.6f, 1.0f));
        animatorSet.setStartDelay(60L);
        animatorSet.setDuration(200L);
        animatorSet.setInterpolator(a73.g);
        return animatorSet;
    }

    public final void U() {
        zv1 zv1Var = this.E3;
        if (zv1Var != null) {
            uz6.e0(this.R).V1(zv1Var.a(), zv1Var.M5(zv1Var.G5), "", null, null, null, null, 0L, false, true, null);
        }
        setRichDraftPreview(null);
    }

    public final boolean U0() {
        return this.X0 || this.Y0;
    }

    public final void U1(boolean z) {
        int i;
        if (this.R7 == z) {
            return;
        }
        this.R7 = z;
        this.g2.setVisibility(z ? 8 : 0);
        if (z) {
            bm.F2(this.x2);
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
        y2(this.i7);
        Q(false);
    }

    public final void V() {
        bm.x1(this.F0);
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
                ofFloat.addUpdateListener(new sw1(this, (byte) 1));
                this.P1.setDuration(200L);
                this.P1.setInterpolator(a73.g);
                this.P1.start();
                return;
            }
        }
        this.O1 = 0.0f;
        zb2 G0 = G0();
        if (G0 != null) {
            G0.setInputBubbleExtraAlpha(1.0f);
        }
        sx1 sx1Var = this.f1;
        if (sx1Var != null) {
            sx1Var.invalidate();
        }
    }

    public final void W() {
        if (this.m2 != null) {
            return;
        }
        wx1 wx1Var = new wx1(this, getContext(), (byte) 2);
        this.m2 = wx1Var;
        vl9 vl9Var = new vl9(getContext());
        this.J2 = vl9Var;
        wx1Var.setImageDrawable(vl9Var);
        wx1 wx1Var2 = this.m2;
        int i = p0c.Fl;
        PorterDuff.Mode mode = PorterDuff.Mode.MULTIPLY;
        k0c k0cVar = this.K4;
        r1c.s(wx1Var2, i, k0cVar, mode);
        this.J2.a(R.drawable.input_bot2, false);
        this.m2.setScaleType(ImageView.ScaleType.CENTER);
        wx1 wx1Var3 = this.m2;
        int i2 = p0c.c6;
        r1c.R(wx1Var3, p0c.d0(J0(i2), 1, -1), null, r1c.M(i2), k0cVar);
        this.m2.setVisibility(8);
        bm.X3(this.m2, false, 0.1f, true, false);
        if (this.o7 && p0c.g1(k0cVar)) {
            T1(this.m2, true, this.m7);
        }
        this.e2.addView(this.m2, 0, o6f.o(44, 44));
        this.m2.setOnClickListener(new rw1(this, (byte) 19));
    }

    public final boolean W0() {
        return this.u3 && ChatActivityEnterView.this.j5;
    }

    public final void W1(CharSequence charSequence, boolean z) {
        this.e = charSequence;
        this.f = null;
        x2(z);
    }

    public final void X() {
        if (this.m0 == null) {
            lq0 lq0Var = new lq0(getContext());
            this.m0 = lq0Var;
            lq0Var.setOnClickListener(new rw1(this, (byte) 10));
            this.n2.addView(this.m0, o6f.d(-2, 32.0f, 83, 8.0f, 6.0f, 8.0f, 6.0f));
            bm.X3(this.m0, false, 1.0f, true, false);
            lq0 lq0Var2 = this.m0;
            if (!lq0Var2.f) {
                lq0Var2.f = true;
                lq0Var2.h = 1.0f;
                lq0Var2.requestLayout();
                lq0Var2.invalidate();
            }
        }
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
        ay1 ay1Var = this.c1;
        if (ay1Var == null) {
            return;
        }
        this.d1 = z;
        if (z2) {
            SharedPreferences e1 = pk7.e1();
            boolean z3 = false;
            if (qi3.y(this.F3)) {
                TLRPC.Chat M02 = pk7.u1(this.S.a).M0(Long.valueOf(-this.F3));
                if (bf2.T(M02) && !M02.megagroup) {
                    z3 = true;
                }
            }
            e1.edit().putBoolean(z3 ? "currentModeVideoChannel" : "currentModeVideo", z).apply();
        }
        ay1Var.j(this.d1 ? g02.b : g02.a, z2);
        ay1Var.setContentDescription(wi6.M0(this.d1 ? 2131754731 : 2131754729, null));
        if (k0()) {
            M0 = wi6.M0(2131754870, null);
        } else {
            M0 = wi6.M0(this.d1 ? 2131754731 : 2131754729, null);
        }
        this.a1.setContentDescription(M0);
        m0();
        zz1 zz1Var = this.a2;
        if (zz1Var != null) {
            zz1Var.d(k0());
        }
        ay1Var.sendAccessibilityEvent(8);
    }

    public final void Y() {
        if (this.c0 != null) {
            return;
        }
        NumberTextView numberTextView = new NumberTextView(getContext());
        this.c0 = numberTextView;
        numberTextView.setVisibility(8);
        this.c0.setTextSize(15);
        this.c0.setTextColor(J0(p0c.s6));
        this.c0.setTypeface(bm.o());
        this.c0.setCenterAlign(true);
        addView(this.c0, Math.min(2, getChildCount()), o6f.d(44, 20.0f, 85, 3.0f, 0.0f, 0.0f, 44.0f));
    }

    public final void Y1(fc7 fc7Var, ov1 ov1Var, fc7 fc7Var2) {
        fc7 fc7Var3;
        zv1 zv1Var = this.E3;
        boolean z = (zv1Var == null || !zv1Var.S7() || this.J3 == fc7Var2) ? false : true;
        if (fc7Var != null) {
            if (this.L3 == null && (fc7Var3 = this.b3) != this.I3) {
                this.L3 = fc7Var3;
            }
            this.I3 = fc7Var;
            this.K3 = ov1Var;
            this.J3 = fc7Var2;
            if (zv1Var == null || !zv1Var.y4 || zv1Var.n4 != fc7Var) {
                K1(fc7Var, true, true);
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
        N(true);
        xz1 xz1Var = this.O3;
        TL_stories.StoryItem o0 = xz1Var != null ? xz1Var.o0() : null;
        MediaController y = MediaController.y();
        fc7 threadMessage = getThreadMessage();
        y.n1 = fc7Var;
        y.o1 = threadMessage;
        y.p1 = o0;
        x2(z);
    }

    public final void Z(boolean z) {
        if (this.u2 != null) {
            return;
        }
        cy1 cy1Var = new cy1(this, getContext(), this.K4);
        this.u2 = cy1Var;
        cy1Var.setContentDescription(wi6.M0(2131751230, null));
        if (z) {
            cdf.a(this.u2);
        }
        this.o2.addView(this.u2, o6f.e(44, 44, 85));
    }

    public final boolean Z0() {
        return c() || this.L7.f;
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
                ofFloat.addUpdateListener(new sw1(this, (byte) 5));
                this.w0.addListener(new px1(this, z2, b));
                this.w0.setDuration(220L);
                this.w0.setInterpolator(a73.f);
                this.w0.start();
            } else {
                this.x0 = z2 ? 1.0f : 0.0f;
                mz1 mz1Var = this.V0;
                if (mz1Var != null) {
                    mz1Var.Y();
                }
            }
        }
        this.G2 = i;
    }

    @Override // lrb
    public final boolean a() {
        cq3 cq3Var = this.j1;
        return cq3Var != null && cq3Var.s();
    }

    public final void a0() {
        mz1 mz1Var = this.V0;
        if (mz1Var != null && mz1Var.d1 != znc.t0) {
            this.c2.removeView(mz1Var);
            mz1Var = null;
            this.V0 = null;
        }
        if (mz1Var != null) {
            return;
        }
        mz1 mz1Var2 = new mz1(this, this.E3, this.x3, getContext(), this.S2, this.b2, this.i6, this.K4, this.U0, this.G7 != null);
        this.V0 = mz1Var2;
        mz1Var2.w0 = true;
        if (!this.i6) {
            mz1Var2.updateColors();
        }
        this.V0.H(true, this.y3, this.z3, true);
        this.V0.setVisibility(8);
        this.V0.setShowing(false);
        if (this.G7 != null) {
            mz1 mz1Var3 = this.V0;
            mz1Var3.x0 = false;
            mz1Var3.setShouldDrawBackground(false);
            this.V0.W0 = true;
        }
        this.V0.setDelegate(new qz1(this));
        this.V0.setDragListener(new pqc(this));
        mz1 mz1Var4 = this.V0;
        if (mz1Var4 != null) {
            mz1Var4.J(-this.F3, !this.A0, !this.b);
        }
        x();
        K();
    }

    public final boolean a1() {
        View view = this.v2;
        return view != null && view.getVisibility() == 0;
    }

    public final void a2(boolean z, boolean z2, boolean z3, boolean z4) {
        final byte b = 1;
        kb kbVar = this.V;
        if ((kbVar != null && kbVar.f) || this.a4 || this.V0 == null) {
            return;
        }
        if (z3 || this.o4 != z) {
            this.o4 = z;
            xz1 xz1Var = this.O3;
            if (xz1Var != null) {
                xz1Var.M0();
            }
            Point point = bm.q;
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
            oya oyaVar = this.b2;
            if (z5) {
                if (z4) {
                    xw7.e().k(xw7.l1, 1);
                }
                int height = oyaVar.getHeight();
                this.d2 = height;
                int M = ((((height - bm.m) - bm.n) - bm.M(6.0f)) - org.telegram.ui.ActionBar.a.getCurrentActionBarHeight()) - getHeight();
                this.s4 = M;
                if (this.G2 == 2) {
                    this.s4 = Math.min(M, bm.M(175.0f) + i);
                }
                if (this.G7 == null) {
                    this.V0.getLayoutParams().height = this.s4;
                }
                oyaVar.requestLayout();
                if (this.i6) {
                    oyaVar.setForeground(new jc1(this));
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
                    ghd ghdVar = this.G7;
                    int i2 = this.s4 - i;
                    if (ghdVar != null) {
                        animatorSet2.playTogether(ValueAnimator.ofInt(-i2), ValueAnimator.ofInt(-(this.s4 - i)), ObjectAnimator.ofFloat(this.u4, "animationProgress", 1.0f));
                    } else {
                        animatorSet2.playTogether(ObjectAnimator.ofInt(this, qy1Var, -i2), ObjectAnimator.ofInt(this.V0, qy1Var, -(this.s4 - i)), ObjectAnimator.ofFloat(this.u4, "animationProgress", 1.0f));
                    }
                    animatorSet2.setDuration(300L);
                    animatorSet2.setInterpolator(a73.f);
                    if (this.G7 == null) {
                        ((ObjectAnimator) animatorSet2.getChildAnimations().get(0)).addUpdateListener(new ValueAnimator.AnimatorUpdateListener(this) { // from class: ex1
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
                                        int i4 = ChatActivityEnterView.V7;
                                        chatActivityEnterView.r4 = Math.abs(chatActivityEnterView.getTranslationY() / (-(chatActivityEnterView.s4 - i3)));
                                        chatActivityEnterView.b2.invalidate();
                                        break;
                                    default:
                                        int i5 = ChatActivityEnterView.V7;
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
                    oyaVar.invalidate();
                    animatorSet2.start();
                } else {
                    this.r4 = 1.0f;
                    if (this.G7 == null) {
                        setTranslationY(-(this.s4 - i));
                        this.V0.setTranslationY(-(this.s4 - i));
                    }
                    AnimatedArrowDrawable animatedArrowDrawable = this.u4;
                    if (animatedArrowDrawable != null) {
                        animatedArrowDrawable.setAnimationProgress(1.0f);
                    }
                }
                ghd ghdVar2 = this.G7;
                if (ghdVar2 != null) {
                    ((jhd) ghdVar2).h(this.s4);
                }
            } else {
                if (z4) {
                    xw7.e().k(xw7.m1, 1);
                }
                if (z2) {
                    this.p4 = true;
                    AnimatorSet animatorSet3 = new AnimatorSet();
                    if (this.G7 != null) {
                        animatorSet3.playTogether(ValueAnimator.ofInt(0), ValueAnimator.ofInt(0), ObjectAnimator.ofFloat(this.u4, "animationProgress", 0.0f));
                    } else {
                        animatorSet3.playTogether(ObjectAnimator.ofInt(this, qy1Var, 0), ObjectAnimator.ofInt(this.V0, qy1Var, 0), ObjectAnimator.ofFloat(this.u4, "animationProgress", 0.0f));
                    }
                    animatorSet3.setDuration(300L);
                    animatorSet3.setInterpolator(a73.f);
                    if (this.G7 == null) {
                        ((ObjectAnimator) animatorSet3.getChildAnimations().get(0)).addUpdateListener(new ValueAnimator.AnimatorUpdateListener(this) { // from class: ex1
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
                                        int i4 = ChatActivityEnterView.V7;
                                        chatActivityEnterView.r4 = Math.abs(chatActivityEnterView.getTranslationY() / (-(chatActivityEnterView.s4 - i3)));
                                        chatActivityEnterView.b2.invalidate();
                                        break;
                                    default:
                                        int i5 = ChatActivityEnterView.V7;
                                        chatActivityEnterView.r4 = chatActivityEnterView.getTranslationY() / (-(chatActivityEnterView.s4 - i3));
                                        chatActivityEnterView.b2.invalidate();
                                        break;
                                }
                            }
                        });
                    }
                    animatorSet3.addListener(new eo(this, i, b2));
                    this.r4 = 1.0f;
                    oyaVar.invalidate();
                    this.q4 = animatorSet3;
                    this.V0.setLayerType(2, null);
                    qoVar.d();
                    animatorSet3.start();
                } else {
                    this.r4 = 0.0f;
                    if (this.G7 == null) {
                        setTranslationY(0.0f);
                        this.V0.setTranslationY(0.0f);
                        this.V0.getLayoutParams().height = i;
                    }
                    oyaVar.requestLayout();
                    oyaVar.setForeground(null);
                    oyaVar.setWillNotDraw(false);
                    AnimatedArrowDrawable animatedArrowDrawable2 = this.u4;
                    if (animatedArrowDrawable2 != null) {
                        animatedArrowDrawable2.setAnimationProgress(0.0f);
                    }
                }
                ghd ghdVar3 = this.G7;
                if (ghdVar3 != null) {
                    ((jhd) ghdVar3).h(i);
                }
            }
            wx1 wx1Var = this.T0;
            if (wx1Var != null) {
                if (this.o4) {
                    wx1Var.setContentDescription(wi6.M0(2131754889, "AccDescrCollapsePanel"));
                } else {
                    wx1Var.setContentDescription(wi6.M0(2131754879, "AccDescrExpandPanel"));
                }
            }
        }
    }

    @Override // h0c
    public final void addColorKeys(HashSet hashSet) {
        hashSet.add(Integer.valueOf(p0c.De));
        hashSet.add(Integer.valueOf(p0c.Pf));
        hashSet.add(Integer.valueOf(p0c.j7));
        hashSet.add(Integer.valueOf(p0c.s6));
        hashSet.add(Integer.valueOf(p0c.Nf));
        hashSet.add(Integer.valueOf(p0c.Mf));
        hashSet.add(Integer.valueOf(p0c.Je));
    }

    @Override // kgb
    public final boolean b() {
        zv1 zv1Var = this.E3;
        return zv1Var != null && zv1Var.L4();
    }

    public final void b0() {
        if (this.T0 != null) {
            return;
        }
        wx1 wx1Var = new wx1(this, getContext(), (byte) 3);
        this.T0 = wx1Var;
        wx1Var.setScaleType(ImageView.ScaleType.CENTER);
        wx1 wx1Var2 = this.T0;
        AnimatedArrowDrawable animatedArrowDrawable = new AnimatedArrowDrawable(J0(p0c.Fl), false);
        this.u4 = animatedArrowDrawable;
        wx1Var2.setImageDrawable(animatedArrowDrawable);
        this.T0.setVisibility(8);
        this.T0.setScaleX(0.1f);
        this.T0.setScaleY(0.1f);
        this.T0.setAlpha(0.0f);
        wx1 wx1Var3 = this.T0;
        int i = p0c.c6;
        r1c.R(wx1Var3, p0c.d0(J0(i), 1, -1), null, r1c.M(i), this.K4);
        this.p2.addView(this.T0, o6f.e(44, 44, 85));
        this.T0.setOnClickListener(new rw1(this, (byte) 9));
        this.T0.setContentDescription(wi6.M0(2131754879, "AccDescrExpandPanel"));
    }

    public final void b1(TLRPC.Document document, String str, bc7 bc7Var, boolean z, int i, int i2, Object obj, Long l, boolean z2) {
        if (this.H0 > 0 && !c()) {
            xz1 xz1Var = this.O3;
            if (xz1Var != null) {
                c02 c02Var = this.G0;
                xz1Var.N0(c02Var, ((xxa) c02Var.c).getText(), true);
                return;
            }
            return;
        }
        if (this.G2 != 0) {
            Z1(0, true);
            this.V0.r(true);
            this.V0.z();
        }
        a2(false, true, false, true);
        xz1 xz1Var2 = this.O3;
        TL_stories.StoryItem o0 = xz1Var2 != null ? xz1Var2.o0() : null;
        pia B = pia.B(this.R);
        long j = this.F3;
        fc7 fc7Var = this.I3;
        fc7 threadMessage = getThreadMessage();
        ov1 ov1Var = this.K3;
        boolean z3 = obj instanceof TLRPC.TL_messages_stickerSet;
        zv1 zv1Var = this.E3;
        B.t0(document, str, j, fc7Var, threadMessage, o0, ov1Var, bc7Var, z, i, i2, z3, obj, zv1Var != null ? zv1Var.W6() : null, l.longValue(), getSendMonoForumPeerId(), getSendMessageSuggestionParams());
        xz1 xz1Var3 = this.O3;
        if (xz1Var3 != null) {
            xz1Var3.u(null, true, i, 0, 0L);
        }
        if (z2) {
            setFieldText("");
        }
        uz6.e0(this.R).d(0, obj, document, (int) (System.currentTimeMillis() / 1000), false);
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
            if (!z && !this.R7) {
                return;
            }
            if (imageView == null) {
                ImageView imageView2 = new ImageView(getContext());
                this.l2 = imageView2;
                imageView2.setScaleType(ImageView.ScaleType.CENTER);
                ImageView imageView3 = this.l2;
                int i = p0c.Fl;
                PorterDuff.Mode mode = PorterDuff.Mode.MULTIPLY;
                k0c k0cVar = this.K4;
                r1c.s(imageView3, i, k0cVar, mode);
                this.l2.setImageResource(R.drawable.input_suggest_paid_24);
                ImageView imageView4 = this.l2;
                int i2 = p0c.c6;
                r1c.R(imageView4, p0c.d0(J0(i2), 1, -1), null, r1c.M(i2), k0cVar);
                if (this.R7) {
                    this.l2.setTranslationX(bm.M(42.0f));
                    this.o2.addView(this.l2, o6f.d(44, 44.0f, 85, 0.0f, 0.0f, 50.0f, 0.0f));
                } else {
                    this.e2.addView(this.l2, 0, o6f.o(44, 44));
                }
                this.l2.setOnClickListener(new rw1(this, b));
                this.l2.setContentDescription(wi6.M0(2131754917, null));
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
            if (this.R7) {
                this.l2.setVisibility(0);
            }
            ValueAnimator ofFloat = ValueAnimator.ofFloat(this.l2.getAlpha(), f2);
            this.n5 = ofFloat;
            ofFloat.addUpdateListener(new sw1(this, (byte) 10));
            this.n5.addListener(new px1(this, z, b));
            this.n5.setDuration(220L);
            this.n5.setInterpolator(a73.h);
            this.n5.start();
        } else {
            this.l2.setScaleX(f);
            this.l2.setScaleY(f);
            this.l2.setAlpha(f2);
            if (this.R7) {
                this.l2.setVisibility(z ? 0 : 8);
            }
        }
        y2(this.i7);
        if (z3) {
            Q(true);
        }
    }

    @Override // kgb
    public final boolean c() {
        zv1 zv1Var = this.E3;
        return zv1Var != null && zv1Var.U7();
    }

    public final void c0() {
        if (this.F0 != null) {
            return;
        }
        Context context = getContext();
        k0c k0cVar = this.K4;
        ty1 ty1Var = new ty1(this, context, k0cVar);
        this.F0 = ty1Var;
        int i = Build.VERSION.SDK_INT;
        byte b = 0;
        if (i >= 28) {
            ty1Var.setFallbackLineSpacing(false);
        }
        if (i >= 35) {
            this.F0.setLocalePreferredLineHeightForMinimumUsed(false);
        }
        this.F0.setDelegate(new fx1(this));
        zv1 zv1Var = this.E3;
        if (zv1Var == null || zv1Var.getParentLayout() == null || !((ActionBarLayout) zv1Var.getParentLayout()).b) {
            this.F0.setWindowView(this.D3.getWindow().getDecorView());
        } else {
            this.F0.setWindowView(zv1Var.getParentLayout().getWindow().getDecorView());
        }
        TLRPC.EncryptedChat encryptedChat = zv1Var != null ? zv1Var.h : null;
        this.F0.setAllowTextEntitiesIntersection(o2());
        String string = Settings.Secure.getString(getContext().getContentResolver(), "default_input_method");
        int i2 = ((string == null || !string.startsWith("com.samsung")) && encryptedChat != null) ? 285212672 : TLObject.FLAG_28;
        this.F0.setIncludeFontPadding(false);
        this.F0.setImeOptions(i2);
        ty1 ty1Var2 = this.F0;
        int inputType = ty1Var2.getInputType() | 147456;
        this.a = inputType;
        ty1Var2.setInputType(inputType);
        x2(false);
        this.F0.setSingleLine(false);
        this.F0.setMaxLines(6);
        this.F0.setTextSize(1, 18.0f);
        this.F0.setGravity(80);
        this.F0.setPadding(0, bm.M(9.0f), 0, bm.M(10.0f));
        this.F0.setBackgroundDrawable(null);
        r1c.X(this.F0, p0c.Fe, k0cVar);
        r1c.G(this.F0, p0c.Sc, k0cVar);
        r1c.C(this.F0, p0c.fg, k0cVar);
        ty1 ty1Var3 = this.F0;
        int i3 = p0c.Ge;
        r1c.A(ty1Var3, i3, k0cVar);
        r1c.D(this.F0, i3, k0cVar);
        r1c.v(this.F0, p0c.He, k0cVar);
        r1c.y(this.F0, p0c.gg, k0cVar);
        ty1 ty1Var4 = this.F0;
        boolean z = this.L4;
        FrameLayout.LayoutParams d = o6f.d(-1, -2.0f, 80, 52.0f, 0.0f, z ? 50.0f : 2.0f, 1.5f);
        sx1 sx1Var = this.n2;
        sx1Var.addView(ty1Var4, 1, d);
        su9 su9Var = new su9(this.R, k0cVar, getContext());
        this.r2 = su9Var;
        su9Var.setAllowActions(false);
        this.r2.setMaxHeight(bm.M(150.0f));
        this.r2.setMinHeight(bm.M(88.0f));
        this.r2.setVisibility(8);
        this.r2.setPadding(bm.M(8.0f), bm.M(9.0f), bm.M(8.0f), bm.M(10.0f));
        this.r2.setOnClickListener(new rw1(this, (byte) 13));
        sx1Var.addView(this.r2, 2, o6f.d(-1, -2.0f, 80, 44.0f, 0.0f, (z ? 50 : 2) - 8, 1.5f));
        this.F0.setOnKeyListener(new uy1(this));
        this.F0.setOnEditorActionListener(new vy1(this, b));
        this.F0.addTextChangedListener(new wy1(this));
        this.F0.addTextChangedListener(new xy1(this));
        this.F0.addTextChangedListener(new aj());
        this.F0.setEnabled(this.r6);
        ArrayList arrayList = this.q6;
        if (arrayList != null) {
            int size = arrayList.size();
            int i4 = 0;
            while (i4 < size) {
                Object obj = arrayList.get(i4);
                i4++;
                this.F0.addTextChangedListener((TextWatcher) obj);
            }
            this.q6.clear();
        }
        x2(false);
        G2(zv1Var != null && zv1Var.getFragmentBeginToShow());
        if (zv1Var != null) {
            zv1Var.G4(false, false);
        }
        y2(this.i7);
    }

    public final void c1(TL_keyboard.KeyboardButton keyboardButton) {
        zv1 zv1Var;
        boolean z = this.I3 != null && (zv1Var = this.E3) != null && zv1Var.y4 && zv1Var.c() == ((long) this.I3.i1());
        fc7 fc7Var = ((this.I3 == null || z) && !dr0.d(this.R, this.F3)) ? qi3.y(this.F3) ? this.b3 : null : this.I3;
        fc7 fc7Var2 = this.I3;
        if (fc7Var2 == null || z) {
            fc7Var2 = this.b3;
        }
        boolean v0 = v0(keyboardButton, fc7Var, fc7Var2, null);
        if (this.I3 == null || z) {
            fc7 fc7Var3 = this.b3;
            if (fc7Var3 != null && fc7Var3.k.reply_markup.single_use) {
                if (v0) {
                    p1();
                } else {
                    i2(0, 0, true, true);
                }
                pk7.u1(this.R).a4.edit().putInt("answered_" + getTopicKeyString(), this.b3.i1()).commit();
            }
        } else {
            p1();
            K1(this.L3, true, false);
        }
        xz1 xz1Var = this.O3;
        if (xz1Var != null) {
            xz1Var.u(null, true, 0, 0, 0L);
        }
    }

    public final void c2(boolean z, boolean z2) {
        z1d z1dVar;
        if (!this.J1 || (z1dVar = this.S1) == null) {
            this.T1 = false;
            return;
        }
        if (this.T1 == z && z2) {
            return;
        }
        this.T1 = z;
        vg9 vg9Var = this.i1;
        if (vg9Var != null) {
            z1dVar.c(Math.round(Math.max(1.0f, (vg9Var.w - vg9Var.s) * vg9Var.r)));
        }
        if (z) {
            bm.r(this.W1);
        } else if (this.S1.c.hasFocus()) {
            bm.x1(this.S1.c);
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
            ofFloat.addUpdateListener(new sw1(this, (byte) 11));
            this.V1.setDuration(360L);
            this.V1.setInterpolator(a73.h);
            this.V1.start();
        } else {
            v(f);
        }
        K2();
        l lVar = this.D2;
        if (lVar != null) {
            lVar.invalidate();
        }
    }

    @Override // lrb
    public final void d(TextWatcher textWatcher) {
        ty1 ty1Var = this.F0;
        if (ty1Var != null) {
            ty1Var.addTextChangedListener(textWatcher);
            return;
        }
        ArrayList arrayList = this.q6;
        if (arrayList == null) {
            arrayList = new ArrayList();
            this.q6 = arrayList;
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
        this.n2.addView(this.f1, o6f.e(-1, 44, 80));
        fd9 fd9Var = new fd9(getContext());
        this.h1 = fd9Var;
        fd9Var.setScaleType(ImageView.ScaleType.CENTER);
        this.h1.f(R.raw.chat_audio_record_delete_2, 28, 28, null);
        this.h1.getAnimatedDrawable().n0 = true;
        this.E5 = this.h1.getAnimatedDrawable();
        D2();
        this.h1.setContentDescription(wi6.M0(2131751554, "Delete"));
        fd9 fd9Var2 = this.h1;
        int i = p0c.c6;
        tx9 d0 = p0c.d0(J0(i), 1, -1);
        n1c M = r1c.M(i);
        k0c k0cVar = this.K4;
        r1c.R(fd9Var2, d0, null, M, k0cVar);
        this.f1.addView(this.h1, o6f.c(44.0f, 44));
        this.h1.setOnClickListener(new rw1(this, (byte) 18));
        luc lucVar = new luc(getContext());
        this.g1 = lucVar;
        lucVar.setVisibility(4);
        luc lucVar2 = this.g1;
        lucVar2.T = !this.i6;
        lucVar2.setRoundFrames(true);
        this.g1.setDelegate(new fy1(this, b));
        this.f1.addView(this.g1, o6f.d(-1, -1.0f, 19, 56.0f, 0.0f, 8.0f, 0.0f));
        Context context = getContext();
        juc jucVar = new juc(context);
        TextPaint textPaint = new TextPaint(1);
        jucVar.d = textPaint;
        jucVar.e = -1L;
        textPaint.setTextSize(bm.M(14.0f));
        jucVar.b = context.getDrawable(R.drawable.tooltip_arrow);
        jucVar.a = p0c.Z(bm.M(5.0f), p0c.v0(null, p0c.bg, false));
        jucVar.b();
        jucVar.setTime(0);
        this.g1.setTimeHintView(jucVar);
        this.b2.addView(jucVar, o6f.d(-1, -2.0f, 80, 0.0f, 0.0f, 0.0f, 52.0f));
        vg9 vg9Var = new vg9(getContext(), k0cVar);
        this.i1 = vg9Var;
        this.f1.addView(vg9Var, o6f.d(-1, 32.0f, 19, 44.0f, 0.0f, 4.0f, 0.0f));
        y2(this.i7);
    }

    public final sc d1() {
        sc scVar = new sc(getContext());
        Drawable drawable = (Drawable) scVar.b;
        scVar.setBounds(0, 0, drawable.getIntrinsicWidth(), drawable.getIntrinsicHeight());
        bm.h3(new rc(scVar, (byte) 2), 160L);
        return scVar;
    }

    public final void d2(boolean z) {
        zv1 zv1Var;
        cq3 cq3Var;
        byte b = 1;
        boolean z2 = (z || this.s2) && (zv1Var = this.E3) != null && !zv1Var.z() && ((cq3Var = this.j1) == null || !cq3Var.q());
        if (this.t6 != z2) {
            if (z2) {
                pk7.u1(this.R).S1().b();
            }
            this.t6 = z2;
            ImageView imageView = this.i2;
            imageView.setVisibility(0);
            imageView.animate().alpha(z2 ? 1.0f : 0.0f).scaleX(z2 ? 1.0f : 0.6f).scaleY(z2 ? 1.0f : 0.6f).setInterpolator(a73.h).setDuration(420L).withEndAction(new ww1(this, z2, b)).start();
            if (!z2) {
                in5 in5Var = this.N;
                if (in5Var != null) {
                    in5Var.f(true);
                    this.N = null;
                    return;
                }
                return;
            }
            sc scVar = this.h2;
            Objects.requireNonNull(scVar);
            imageView.postDelayed(new rc(scVar, (byte) 1), 220L);
            in5 in5Var2 = this.N;
            if (in5Var2 != null) {
                in5Var2.f(true);
                this.N = null;
            }
            if (pk7.e1().getInt("aihintshown", 0) < 3) {
                in5 in5Var3 = new in5(getContext(), 3);
                this.N = in5Var3;
                in5Var3.q(true);
                this.N.u(wi6.M0(2131754989, null));
                setHintGlass(this.N);
                this.N.p(0.0f, (imageView.getWidth() / 2.0f) + bm.M(4.0f));
                addView(this.N, o6f.d(-1, 200.0f, 48, 0.0f, -196.0f, 0.0f, 0.0f));
                in5 in5Var4 = this.N;
                in5Var4.r0 = new zw1(this, in5Var3, b);
                in5Var4.d = 4000L;
                in5Var4.x();
                pk7.e1().edit().putInt("aihintshown", pk7.e1().getInt("aihintshown", 0) + 1).apply();
            }
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:307:0x0517  */
    /* JADX WARN: Removed duplicated region for block: B:309:? A[RETURN, SYNTHETIC] */
    @Override // tw7
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void didReceivedNotification(int i, int i2, Object... objArr) {
        int i3;
        cy1 cy1Var;
        TLRPC.ChatFull chatFull;
        TLRPC.Chat M0;
        double d;
        byte[] bArr;
        wx1 wx1Var;
        if (i == xw7.c6) {
            if (i2 == this.R && objArr.length > 0 && ((Long) objArr[0]).longValue() == m()) {
                p2();
                return;
            }
            return;
        }
        if (i == xw7.q4) {
            mz1 mz1Var = this.V0;
            if (mz1Var != null) {
                mz1Var.Q.n1();
            }
            jz1 jz1Var = this.w2;
            if (jz1Var != null) {
                ArrayList arrayList = jz1Var.n;
                while (r4 < arrayList.size()) {
                    ((tr0) arrayList.get(r4)).invalidate();
                    r4++;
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
        if (i == xw7.m2) {
            if (((Integer) objArr[0]).intValue() == this.v3) {
                if (this.l3 && !this.b4 && !c()) {
                    this.b4 = true;
                    pk7.u1(this.S.a).S4(this.d1 ? 7 : 1, 0, this.F3, getThreadMessageId(), null);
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
        if (i == xw7.s) {
            ty1 ty1Var2 = this.F0;
            if (ty1Var2 == null || !ty1Var2.isFocused()) {
                return;
            }
            bm.x1(this.F0);
            return;
        }
        int i4 = xw7.o2;
        int i5 = xw7.p2;
        byte b = 6;
        int i6 = 5;
        byte b2 = 2;
        if (i != i4 && i != i5) {
            if (i == xw7.n2) {
                if (((Integer) objArr[0]).intValue() == this.v3) {
                    boolean booleanValue = ((Boolean) objArr[1]).booleanValue();
                    this.d1 = !booleanValue;
                    ay1 ay1Var = this.c1;
                    if (ay1Var != null) {
                        ay1Var.j(booleanValue ? g02.a : g02.b, true);
                    }
                    if (this.u3) {
                        RecordCircle recordCircle2 = this.C2;
                        if (recordCircle2 != null) {
                            recordCircle2.J = true;
                        }
                    } else {
                        this.u3 = true;
                        C2(0, true);
                    }
                    e02 e02Var = this.Z0;
                    if (e02Var != null) {
                        e02Var.a(this.X1);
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
            if (i == xw7.q2) {
                this.u3 = false;
                this.Q3 = null;
                this.T3 = null;
                long j = this.d1 ? 1500L : 800L;
                this.h7 = SystemClock.uptimeMillis() + j;
                bm.h3(new gx1(this, b), j + 16);
                return;
            }
            if (i == xw7.r2) {
                this.h7 = 0L;
                this.Q3 = null;
                this.T3 = null;
                e02 e02Var2 = this.Z0;
                if (e02Var2 != null) {
                    e02Var2.a(this.X1);
                }
                Q(true);
                this.u3 = true;
                C2(0, true);
                return;
            }
            if (i != xw7.t2) {
                if (i == xw7.v2) {
                    Activity activity = this.D3;
                    if (activity != null) {
                        activity.setVolumeControlStream(((Boolean) objArr[0]).booleanValue() ? 0 : TLObject.FLAG_31);
                        return;
                    }
                    return;
                }
                if (i == xw7.g2) {
                    if (this.S3 == null || !MediaController.y().H(this.S3)) {
                        return;
                    }
                    fc7 fc7Var = MediaController.y().v0;
                    fc7 fc7Var2 = this.S3;
                    fc7Var2.b0 = fc7Var.b0;
                    fc7Var2.i0 = fc7Var.i0;
                    return;
                }
                if (i == xw7.B0) {
                    ux1 ux1Var = this.R0;
                    if (ux1Var != null) {
                        ux1Var.invalidate();
                        return;
                    }
                    return;
                }
                if (i == xw7.K) {
                    if (((Boolean) objArr[6]).booleanValue()) {
                        return;
                    }
                    long longValue = ((Long) objArr[3]).longValue();
                    Integer num = (Integer) objArr[1];
                    if (longValue != this.F3 || (chatFull = this.S2) == null || chatFull.slowmode_seconds == 0 || fc7.p3(num.intValue()) || (M0 = pk7.u1(this.S.a).M0(Long.valueOf(this.S2.id))) == null || bf2.N(M0) || bf2.h0(M0)) {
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
                if (i == xw7.p1) {
                    if (this.S2 != null) {
                        J2();
                        return;
                    }
                    return;
                }
                if (i == xw7.u2) {
                    this.Q3 = null;
                    this.T3 = null;
                    C2(4, true);
                    return;
                }
                if (i != xw7.U2) {
                    if (i == xw7.b3) {
                        z2(true);
                        return;
                    }
                    if (i != xw7.n5) {
                        if (i == xw7.W3) {
                            q0();
                            return;
                        }
                        return;
                    } else {
                        if (this.s2 && (cy1Var = this.K0) != null) {
                            cy1Var.setLocked(!znc.h(this.R).p());
                        }
                        q0();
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
                        this.S7 = 3;
                    } else if (this.e3) {
                        this.S7 = 2;
                    } else {
                        this.S7 = 1;
                    }
                    s2(false);
                    return;
                }
                return;
            }
            if (((Integer) objArr[0]).intValue() == this.v3) {
                this.h7 = 0L;
                this.X1 = 0L;
                Object obj = objArr[1];
                if (obj instanceof fsc) {
                    fsc fscVar = (fsc) obj;
                    this.T3 = fscVar;
                    String str = (String) objArr[2];
                    this.R3 = str;
                    ArrayList<Bitmap> arrayList2 = (ArrayList) objArr[3];
                    this.X1 = fscVar.r;
                    luc lucVar = this.g1;
                    if (lucVar != null) {
                        lucVar.setVideoPath(str);
                        this.g1.setKeyframes(arrayList2);
                        this.g1.setVisibility(0);
                        this.g1.setMinProgressDiff(1000.0f / this.T3.r);
                        Y0();
                    }
                    C2(3, true);
                    Q(false);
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
                        xz1Var.u(null, true, 0, 0, 0L);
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
                    long e = znc.h(this.R).e();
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
                    this.S3 = new fc7(znc.t0, tL_message, false, true);
                    this.f1.setAlpha(1.0f);
                    this.f1.setVisibility(0);
                    this.h1.setVisibility(0);
                    this.h1.setAlpha(0.0f);
                    this.h1.setScaleY(0.0f);
                    this.h1.setScaleX(0.0f);
                    int i7 = 0;
                    while (true) {
                        if (i7 >= this.Q3.attributes.size()) {
                            d = 0.0d;
                            break;
                        }
                        TLRPC.DocumentAttribute documentAttribute = this.Q3.attributes.get(i7);
                        if (documentAttribute instanceof TLRPC.TL_documentAttributeAudio) {
                            d = documentAttribute.duration;
                            break;
                        }
                        i7++;
                    }
                    int i8 = 0;
                    while (true) {
                        if (i8 >= this.Q3.attributes.size()) {
                            bArr = null;
                            break;
                        }
                        TLRPC.DocumentAttribute documentAttribute2 = this.Q3.attributes.get(i8);
                        if (documentAttribute2 instanceof TLRPC.TL_documentAttributeAudio) {
                            bArr = documentAttribute2.waveform;
                            if (bArr == null || bArr.length == 0) {
                                bArr = MediaController.getWaveform(this.R3);
                                documentAttribute2.waveform = bArr;
                            }
                        } else {
                            i8++;
                        }
                    }
                    if (z && (wx1Var = this.g2) != null) {
                        this.k2 = 0.0f;
                        wx1Var.setAlpha(0.0f);
                        wx1Var.setScaleX(0.0f);
                        wx1Var.setScaleY(0.0f);
                    }
                    this.X1 = (long) (1000.0d * d);
                    vg9 vg9Var = this.i1;
                    String str2 = this.R3;
                    if (!vg9Var.T) {
                        vg9Var.r = (float) d;
                        vg9Var.s = floatValue;
                        vg9Var.w = floatValue2;
                        vg9Var.x = false;
                        vg9Var.h.t(bm.h0((int) Math.round(Math.max(1.0d, d)), false, false), false, true);
                        vg9Var.f.a(false, false);
                        ctc ctcVar = vg9Var.n;
                        if (ctcVar == null) {
                            ctcVar = new ctc();
                            vg9Var.n = ctcVar;
                            ctcVar.K = new k59(vg9Var, b2);
                        }
                        ctcVar.i0(Uri.fromFile(new File(str2)), "other");
                        vg9Var.i(false);
                        vg9Var.L = 0;
                        vg9Var.M = bArr;
                        Bitmap bitmap = vg9Var.S0;
                        if (bitmap != null) {
                            bitmap.recycle();
                            vg9Var.S0 = null;
                        }
                        vg9Var.V0 = null;
                        vg9Var.W0 = false;
                        vg9Var.P0 = -1;
                        vg9Var.I0.a();
                        vg9Var.H0.a();
                        vg9Var.invalidate();
                    }
                    Q(false);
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
                    C2(3, !z);
                    if (!z || !pk7.e1().getBoolean("design_voice_live_field", true) || this.N2 || this.Q3 == null) {
                        return;
                    }
                    E0().v();
                    return;
                }
                return;
            }
            return;
        }
        if (((Integer) objArr[0]).intValue() != this.v3) {
            return;
        }
        this.h7 = 0L;
        if (!this.u3) {
            return;
        }
        this.u3 = false;
        if (i != i5) {
            C2(2, true);
            return;
        }
        Integer num2 = (Integer) objArr[1];
        if (num2.intValue() == 4) {
            i6 = 4;
        } else if (this.d1 && num2.intValue() == 5) {
            i6 = 1;
        } else if (num2.intValue() != 0) {
            if (num2.intValue() != 6) {
                i3 = 3;
                i6 = 3;
                if (i6 == i3) {
                    C2(i6, true);
                    return;
                }
                return;
            }
            i6 = 2;
        }
        i3 = 3;
        if (i6 == i3) {
        }
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void dispatchDraw(Canvas canvas) {
        vg9 vg9Var;
        mz1 mz1Var = this.V0;
        if (mz1Var != null && mz1Var.getVisibility() == 0 && this.V0.getStickersExpandOffset() != 0.0f) {
            canvas.save();
            canvas.clipRect(0, bm.M(2.0f), getMeasuredWidth(), getMeasuredHeight());
            canvas.translate(0.0f, -this.V0.getStickersExpandOffset());
            super.dispatchDraw(canvas);
            canvas.restore();
            return;
        }
        super.dispatchDraw(canvas);
        if (!this.J1 || (vg9Var = this.i1) == null || vg9Var.getTrimProgress() <= 0.0f) {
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
            float measuredHeight = getMeasuredHeight() - this.I7.f;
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

    @Override // kgb
    public final void e(TLRPC.Document document, String str, Object obj, bc7 bc7Var, boolean z, boolean z2, int i, int i2) {
        if (this.R7) {
            return;
        }
        ov1 ov1Var = this.K3;
        zv1 zv1Var = this.E3;
        if (ov1Var != null && zv1Var != null && ov1Var.f) {
            zv1Var.wc();
            return;
        }
        if (!c() || i != 0) {
            dk.X(this.R, this.F3, 1, new nw1(this, document, str, bc7Var, z2, i, i2, obj, z));
            return;
        }
        dk.I(this.D3, zv1Var.a(), new ox1(this, document, str, obj, bc7Var, z), this.K4);
    }

    public final ValueAnimator e0() {
        float f;
        float f2;
        float f3;
        float f4;
        int i;
        int i2;
        int i3;
        int i4;
        int i5;
        float f5;
        float f6;
        float f7;
        float f8;
        float R2;
        int i6;
        int i7;
        float f9;
        float f10;
        float f11;
        float f12;
        float f13;
        float z;
        int i8;
        this.Y5 = false;
        if (this.a2 == null || this.C2 == null || this.D1 || !nf6.e(360928) || !this.C2.isShown()) {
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
        float measuredHeight = ((this.a2.getMeasuredHeight() / 2.0f) - bm.M(3.0f)) + (r5[1] - r6[1]);
        RecordCircle recordCircle2 = this.C2;
        float f14 = recordCircle2.K;
        float f15 = recordCircle2.L;
        float max = (Math.max(recordCircle2.M, bm.M(10.0f)) * 1.5f) + bm.M(6.0f);
        int ceil = (int) Math.ceil(max * 2.0f);
        try {
            Bitmap createBitmap = Bitmap.createBitmap(ceil, ceil, Bitmap.Config.ARGB_8888);
            float f16 = f14 - max;
            float f17 = f15 - max;
            Canvas canvas = new Canvas(createBitmap);
            canvas.translate(-f16, -f17);
            this.C2.draw(canvas);
            int[] iArr = new int[ceil * ceil];
            createBitmap.getPixels(iArr, 0, ceil, 0, 0, ceil, ceil);
            int i9 = ceil;
            int max2 = Math.max(1, Math.round(bm.p * 0.75f));
            int i10 = 0;
            for (int i11 = 0; i11 < i9; i11 += max2) {
                for (int i12 = 0; i12 < i9; i12 += max2) {
                    if ((iArr[(i11 * i9) + i12] >>> 24) > 24) {
                        i10++;
                    }
                }
            }
            if (i10 == 0) {
                createBitmap.recycle();
                return null;
            }
            int J0 = J0(p0c.Of) | (-16777216);
            float[] fArr = {-0.24f, -0.17f, -0.11f, -0.06f, -0.02f, 0.03f, 0.08f, 0.13f};
            int[] iArr2 = new int[8];
            int i13 = 0;
            for (int i14 = 8; i13 < i14; i14 = 8) {
                float f18 = fArr[i13];
                if (f18 < 0.0f) {
                    f18 = -f18;
                    i8 = -16777216;
                } else {
                    i8 = -1;
                }
                iArr2[i13] = fp2.f(f18, J0, i8);
                i13++;
            }
            int[] iArr3 = new int[i10];
            int i15 = 0;
            int i16 = 0;
            while (i15 < i9) {
                int i17 = 0;
                while (i17 < i9) {
                    int i18 = iArr[(i15 * i9) + i17];
                    int[] iArr4 = iArr3;
                    int i19 = i15;
                    if ((i18 >>> 24) > 24) {
                        iArr4[i16] = S2(i18);
                        i16++;
                    }
                    i17 += max2;
                    iArr3 = iArr4;
                    i15 = i19;
                }
                i15 += max2;
            }
            int[] iArr5 = iArr3;
            Arrays.sort(iArr5);
            int[] iArr6 = new int[8];
            int i20 = 0;
            for (int i21 = 8; i20 < i21; i21 = i21) {
                int i22 = i20 + 1;
                iArr6[i20] = iArr5[Math.min(i10 - 1, (i22 * i10) / 8)];
                i20 = i22;
            }
            e7b e7bVar = this.L5;
            if (e7bVar == null) {
                e7bVar = new e7b(2400);
                this.L5 = e7bVar;
            }
            e7bVar.a();
            this.L5.e(false);
            e7b e7bVar2 = this.L5;
            e7bVar2.u = iArr2;
            e7bVar2.t = true;
            e7bVar2.v = p0c.I.o() ? 0.12f : 0.0f;
            float f19 = width;
            this.L5.U = 0L;
            float f20 = -bm.M(2400.0f);
            if (SystemClock.uptimeMillis() - this.I5 < 80) {
                f = this.K5;
                f2 = 0.0f;
            } else {
                f = 0.0f;
                f2 = 0.0f;
            }
            float max3 = Math.max(f20, Math.min(f2, f));
            boolean z2 = max3 < ((float) (-bm.M(150.0f)));
            this.M5 = z2 ? max3 : 0.0f;
            this.N5 = AnimationUtils.currentAnimationTimeMillis();
            float f21 = z2 ? 0.12f : 0.2f;
            e7b e7bVar3 = this.L5;
            e7bVar3.T = 0.0f;
            e7bVar3.S = 0.0f;
            float f22 = i10;
            float min = Math.min(1.0f, 1400.0f / f22);
            float f23 = bm.p;
            this.R5 = f16;
            boolean z3 = z2;
            this.S5 = i9 + f16;
            float[] fArr2 = new float[2400];
            int i23 = 0;
            int i24 = 0;
            int i25 = 0;
            while (true) {
                f3 = f19;
                if (i23 >= i9) {
                    break;
                }
                int i26 = 2400;
                float f24 = 0.3f;
                if (i24 >= 2400) {
                    break;
                }
                float f25 = f14;
                int i27 = 0;
                while (i27 < i9 && i24 < i26) {
                    int i28 = iArr[(i23 * i9) + i27];
                    int i29 = i24;
                    int i30 = i28 >>> 24;
                    if (i30 <= 24) {
                        i7 = i23;
                        f12 = f17;
                    } else {
                        int i31 = i25 + 1;
                        int i32 = i31 * 7;
                        if (R2(i32 + 3) > (((i30 * 0.7f) / 255.0f) + f24) * min) {
                            i7 = i23;
                            f12 = f17;
                            i25 = i31;
                        } else {
                            float R22 = R2(i32 + 11);
                            float R23 = R2(i32 + 12);
                            float R24 = R2(i32 + 14);
                            float f26 = i27 + f16;
                            float f27 = R22 - 0.5f;
                            i6 = i27;
                            float f28 = max2;
                            float f29 = (f27 * f28) + f26;
                            float f30 = i23 + f17;
                            i7 = i23;
                            float f31 = R23 - 0.5f;
                            float f32 = (f31 * f28) + f30;
                            float f33 = this.R5;
                            f9 = f15;
                            f10 = f21;
                            float i33 = Utilities.i((f29 - f33) / (this.S5 - f33), 1.0f, 0.0f);
                            float f34 = (0.03f * R24) + (i33 * f10) + 0.04f;
                            float min2 = (Math.min(f34, 0.09f) * this.M5) + f29;
                            f11 = f3;
                            float y = o40.y(f31, 3.0f, f23, f11);
                            float y2 = o40.y(f27, 2.0f, f23, measuredHeight);
                            if (z3) {
                                z = V2(min2, f32, y, y2, max3, R2(i32 + 15));
                                f12 = f17;
                                f13 = f16;
                                this.L5.k(min2, f32, xr1.j(R22, 0.2f, 0.38f, min2 - y, y), Math.min(f32, measuredHeight) - (((R24 * 10.0f) + 6.0f) * f23), y, y2, z, f34, Q2(iArr6, S2(i28)));
                                e7b e7bVar4 = this.L5;
                                float abs = (Math.abs(y - min2) * 1.35f) / z;
                                e7bVar4.f(Math.max(-abs, Math.min(abs, max3)));
                            } else {
                                f12 = f17;
                                f13 = f16;
                                z = m0c.z(i33, 0.16f, 0.92f, (R2(i32 + 15) * 0.16f) + 0.5f);
                                this.L5.k(min2, f32, xr1.j(R22, 0.25f, f24, f11 - min2, min2), Math.min(f32, measuredHeight) - (((R24 * 22.0f) + 8.0f) * f23), y, y2, z, f34, Q2(iArr6, S2(i28)));
                            }
                            i24 = i29 + 1;
                            fArr2[i29] = (z * 0.95f) + f34;
                            i25 = i31;
                            i27 = i6 + max2;
                            f3 = f11;
                            i23 = i7;
                            f15 = f9;
                            f21 = f10;
                            f17 = f12;
                            f16 = f13;
                            i26 = 2400;
                            f24 = 0.3f;
                        }
                    }
                    i6 = i27;
                    f9 = f15;
                    f10 = f21;
                    f13 = f16;
                    f11 = f3;
                    i24 = i29;
                    i27 = i6 + max2;
                    f3 = f11;
                    i23 = i7;
                    f15 = f9;
                    f21 = f10;
                    f17 = f12;
                    f16 = f13;
                    i26 = 2400;
                    f24 = 0.3f;
                }
                i23 += max2;
                f19 = f3;
                f14 = f25;
                i24 = i24;
                f15 = f15;
                f21 = f21;
                f17 = f17;
                f16 = f16;
            }
            float f35 = f17;
            float f36 = f14;
            float f37 = f15;
            float f38 = f16;
            float min3 = Math.min(1.0f, 650.0f / f22);
            int i34 = 0;
            int i35 = 0;
            while (i34 < i9) {
                int i36 = 2400;
                if (i24 >= 2400) {
                    break;
                }
                int i37 = 0;
                while (i37 < i9 && i24 < i36) {
                    int i38 = iArr[(i34 * i9) + i37];
                    int i39 = i38 >>> 24;
                    float f39 = min3;
                    if (i39 > 24) {
                        i35++;
                        int i40 = i35 * 13;
                        if (R2(i40 + 5) <= (((i39 * 0.7f) / 255.0f) + 0.3f) * f39) {
                            float R25 = R2(i40 + 6);
                            float R26 = R2(i40 + 7);
                            float R27 = R2(i40 + 8);
                            i = i9;
                            float f40 = R25 - 0.5f;
                            int i41 = i24;
                            float f41 = max2;
                            float f42 = (f40 * f41) + f38 + i37;
                            float f43 = f35 + i34;
                            i2 = i34;
                            float f44 = R26 - 0.5f;
                            float f45 = (f41 * f44) + f43;
                            float f46 = f42 - f36;
                            float f47 = f45 - f37;
                            i4 = max2;
                            float sqrt = (float) Math.sqrt((f47 * f47) + (f46 * f46));
                            if (sqrt < bm.M(1.0f)) {
                                double d = R27 * 3.141592653589793d * 2.0d;
                                float cos = (float) Math.cos(d);
                                f6 = (float) Math.sin(d);
                                f7 = cos;
                            } else {
                                f6 = f47 / sqrt;
                                f7 = f46 / sqrt;
                            }
                            float R28 = ((R2(i40 + 9) * 13.0f) + 7.0f) * f23 * (z3 ? 0.6f : 1.0f);
                            float f48 = R27 * 0.05f;
                            float f49 = f7;
                            float f50 = f6;
                            float min4 = (Math.min(f48, 0.09f) * this.M5) + f42;
                            float y3 = o40.y(f44, 3.0f, f23, f3);
                            float y4 = o40.y(f40, 2.0f, f23, measuredHeight);
                            if (z3) {
                                f5 = max3;
                                R2 = V2(min4, f45, y3, y4, max3, R2(i40 + 10)) * 1.08f;
                                f8 = f48;
                                i5 = i35;
                                this.L5.k(min4, f45, xr1.j(R25, 0.2f, 0.38f, min4 - y3, y3), Math.min(f45, measuredHeight) - (((R26 * 10.0f) + 6.0f) * f23), y3, y4, R2, f8, Q2(iArr6, S2(i38)));
                                e7b e7bVar5 = this.L5;
                                float abs2 = (Math.abs(y3 - min4) * 1.35f) / R2;
                                e7bVar5.f(Math.max(-abs2, Math.min(abs2, f5)));
                            } else {
                                f8 = f48;
                                i5 = i35;
                                f5 = max3;
                                R2 = (R2(i40 + 10) * 0.2f) + 0.56f;
                                this.L5.k(min4, f45, xr1.j(R25, 0.25f, 0.3f, f3 - min4, min4), Math.min(f45, measuredHeight) - (((R26 * 22.0f) + 8.0f) * f23), y3, y4, R2, f8, Q2(iArr6, S2(i38)));
                            }
                            e7b e7bVar6 = this.L5;
                            int i42 = e7bVar6.D;
                            int i43 = ((i42 + r15) - 1) % e7bVar6.c;
                            e7bVar6.x[i43] = f49 * R28;
                            e7bVar6.y[i43] = f50 * R28;
                            i3 = i41 + 1;
                            fArr2[i41] = (R2 * 0.95f) + f8;
                            i37 += i4;
                            max3 = f5;
                            min3 = f39;
                            i35 = i5;
                            i34 = i2;
                            max2 = i4;
                            i36 = 2400;
                            i24 = i3;
                            i9 = i;
                        }
                    }
                    i = i9;
                    i2 = i34;
                    i3 = i24;
                    i4 = max2;
                    i5 = i35;
                    f5 = max3;
                    i37 += i4;
                    max3 = f5;
                    min3 = f39;
                    i35 = i5;
                    i34 = i2;
                    max2 = i4;
                    i36 = 2400;
                    i24 = i3;
                    i9 = i;
                }
                int i44 = max2;
                i34 += i44;
                max3 = max3;
                min3 = min3;
                i9 = i9;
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
            this.U5 = fArr2[Math.min(i45, (int) (0.72f * f51))] * 1000.0f;
            float f52 = fArr2[Math.min(i45, (int) (f51 * 0.95f))] * 1000.0f;
            this.V5 = f52;
            float f53 = this.U5;
            this.W5 = (Math.max(60.0f, f52 - f53) * 0.7f) + f53;
            this.O5 = createBitmap;
            this.P5 = f38;
            this.Q5 = f35;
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
            zz1Var.s = bm.V1(0.85f, 1.0f, f4) * bm.M(5.0f);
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
            zz1Var.g().P(true, 0.0f);
            zz1Var.invalidate();
            this.n = 0.0f;
            this.h = 0.55f;
            w2();
            float f54 = this.V5 + 260.0f + 16.0f;
            ValueAnimator ofFloat = ValueAnimator.ofFloat(0.0f, f54);
            ofFloat.setDuration((long) f54);
            ofFloat.setInterpolator(new LinearInterpolator());
            ofFloat.addUpdateListener(new tw1(this, this.a2, bm.M(3.0f) + bm.M(12.0f), this.C2));
            ofFloat.addListener(new px1(this));
            return ofFloat;
        } catch (Throwable unused) {
            return null;
        }
    }

    public final float e1(FrameLayout frameLayout) {
        float measuredHeight = getMeasuredHeight() - this.I7.f;
        float f = 0.0f;
        View view = frameLayout;
        while (view != null) {
            if (view == this) {
                return measuredHeight - f;
            }
            f += view.getTranslationY() + view.getTop();
            view = view.getParent() instanceof View ? (View) view.getParent() : null;
        }
        return frameLayout.getHeight() - bm.M(44.0f);
    }

    public final void e2(boolean z) {
        if (this.N2 || this.K0 == null || getWidth() == 0) {
            return;
        }
        ty1 ty1Var = this.F0;
        Editable text = ty1Var != null ? ty1Var.getText() : null;
        if (text == null || TextUtils.isEmpty(text.toString().trim()) || this.Q3 != null || X0()) {
            return;
        }
        StringBuilder sb = new StringBuilder(z ? "airewritehint_on_" : "airewritehint_off_");
        long j = U7;
        byte b = 0;
        if (j == 0) {
            try {
                j = org.telegram.messenger.a.b.getPackageManager().getPackageInfo(org.telegram.messenger.a.b.getPackageName(), 0).lastUpdateTime;
                U7 = j;
            } catch (Exception unused) {
                j = 1;
                U7 = 1L;
            }
        }
        sb.append(j);
        String sb2 = sb.toString();
        SharedPreferences e1 = pk7.e1();
        if (e1.getInt(sb2, 0) < 2) {
            in5 in5Var = this.F6;
            if (in5Var != null && in5Var.W && this.G6 == z) {
                return;
            }
            byte b2 = 1;
            e1.edit().putInt(sb2, e1.getInt(sb2, 0) + 1).apply();
            this.G6 = z;
            in5 in5Var2 = this.F6;
            if (in5Var2 != null) {
                in5Var2.f(true);
                this.F6 = null;
            }
            in5 in5Var3 = new in5(getContext(), 3);
            this.F6 = in5Var3;
            in5Var3.r(13.0f);
            setHintGlass(in5Var3);
            in5Var3.q(true);
            in5Var3.u(bm.W2(wi6.M0(z ? 2131755005 : 2131755006, null)));
            addView(in5Var3, o6f.d(-1, 200.0f, 48, 0.0f, 0.0f, 0.0f, 0.0f));
            w1(in5Var3);
            getViewTreeObserver().addOnPreDrawListener(new z(this, in5Var3, b2));
            in5Var3.r0 = new zw1(this, in5Var3, b);
            in5Var3.d = 3500L;
            in5Var3.x();
        }
    }

    public final void f0() {
        l lVar = this.D2;
        oya oyaVar = this.b2;
        if (lVar == null) {
            l lVar2 = new l(this, getContext());
            this.D2 = lVar2;
            lVar2.setVisibility(8);
            oyaVar.addView(this.D2, o6f.e(-1, -2, 80));
        }
        if (this.C2 != null) {
            return;
        }
        RecordCircle recordCircle = new RecordCircle(getContext());
        this.C2 = recordCircle;
        recordCircle.setVisibility(8);
        oyaVar.addView(this.C2, o6f.e(-1, -2, 80));
    }

    public final void f2() {
        zv1 zv1Var = this.E3;
        if (zv1Var == null || !bf2.V(zv1Var.e)) {
            return;
        }
        j41.b0(zv1Var).f(pk7.u1(this.R).n4.w1.f(), new ow1(this, (byte) 14)).j();
    }

    public final void g0() {
        if (this.e1 != null || getContext() == null) {
            return;
        }
        b6 b6Var = new b6(getContext(), (byte) 5);
        this.e1 = b6Var;
        b6Var.setClipChildren(false);
        this.e1.setVisibility(8);
        this.n2.addView(this.e1, o6f.c(44.0f, -1));
        this.e1.setOnTouchListener(new s8((byte) 26));
        b6 b6Var2 = this.e1;
        SlideTextView slideTextView = new SlideTextView(getContext());
        this.Z1 = slideTextView;
        b6Var2.addView(slideTextView, o6f.d(-1, -1.0f, 0, 45.0f, 0.0f, 0.0f, 0.0f));
        LinearLayout linearLayout = new LinearLayout(getContext());
        this.d = linearLayout;
        linearLayout.setOrientation(0);
        this.d.setPadding(bm.M(13.0f), 0, 0, 0);
        this.d.setFocusable(false);
        LinearLayout linearLayout2 = this.d;
        zz1 zz1Var = new zz1(this, getContext());
        this.a2 = zz1Var;
        linearLayout2.addView(zz1Var, o6f.t(28, 28, 16, 0, 0, 0, 0));
        this.a2.d(k0());
        this.a2.setOnClickListener(new rw1(this, (byte) 0));
        LinearLayout linearLayout3 = this.d;
        e02 e02Var = new e02(this, getContext());
        this.Z0 = e02Var;
        linearLayout3.addView(e02Var, o6f.t(-1, -1, 16, 6, 0, 0, 0));
        this.e1.addView(this.d, o6f.e(-1, -1, 16));
    }

    public final void g1() {
        l(false);
        q1d q1dVar = this.r1;
        byte b = 1;
        if (q1dVar != null) {
            q1dVar.l("destroy", true);
            t1d t1dVar = q1dVar.h;
            if (t1dVar != null) {
                bm.F2(t1dVar);
                q1dVar.h = null;
            }
            h1d h1dVar = q1dVar.O;
            if (h1dVar != null) {
                bm.F2(h1dVar);
                q1dVar.O = null;
            }
            this.r1 = null;
        }
        if (this.m1) {
            this.m1 = false;
            DictationAsr.t0(this.q1);
        }
        cq3 cq3Var = this.j1;
        if (cq3Var != null) {
            DictationAsr.t0(cq3Var.n0);
            cq3Var.o();
            kr3 kr3Var = cq3Var.F;
            if (kr3Var != null) {
                kr3Var.a();
            }
            zb2 zb2Var = cq3Var.b0;
            if (zb2Var != null) {
                zb2Var.f = null;
            }
            bm.F2(cq3Var.s);
            bm.F2(cq3Var.w);
            this.j1 = null;
        }
        vg9 vg9Var = this.i1;
        if (vg9Var != null) {
            vg9Var.T = true;
            ctc ctcVar = vg9Var.n;
            if (ctcVar != null) {
                ctcVar.t0(false);
                vg9Var.n.l0();
                vg9Var.n = null;
            }
        }
        if (this.i1 != null && this.Q3 != null) {
            uz6 e0 = uz6.e0(this.R);
            long j = this.F3;
            zv1 zv1Var = this.E3;
            long c = (zv1Var == null || !zv1Var.y4) ? 0L : zv1Var.c();
            vg9 vg9Var2 = this.i1;
            float audioLeft = vg9Var2 == null ? 0.0f : vg9Var2.getAudioLeft();
            vg9 vg9Var3 = this.i1;
            e0.f2(audioLeft, vg9Var3 == null ? 1.0f : vg9Var3.getAudioRight(), j, c);
        }
        this.N2 = true;
        xw7.f(this.R).n(this, xw7.n2);
        xw7.f(this.R).n(this, xw7.q2);
        xw7.f(this.R).n(this, xw7.r2);
        xw7.f(this.R).n(this, xw7.o2);
        xw7.f(this.R).n(this, xw7.c6);
        xw7.f(this.R).n(this, xw7.p2);
        xw7.f(this.R).n(this, xw7.m2);
        xw7.f(this.R).n(this, xw7.s);
        xw7.f(this.R).n(this, xw7.t2);
        xw7.f(this.R).n(this, xw7.v2);
        xw7.f(this.R).n(this, xw7.g2);
        xw7.f(this.R).n(this, xw7.B0);
        xw7.f(this.R).n(this, xw7.K);
        xw7.f(this.R).n(this, xw7.p1);
        xw7.f(this.R).n(this, xw7.u2);
        xw7.f(this.R).n(this, xw7.U2);
        xw7.f(this.R).n(this, xw7.b3);
        xw7.f(this.R).n(this, xw7.n5);
        xw7.f(this.R).n(this, xw7.W3);
        xw7.e().n(this, xw7.q4);
        mz1 mz1Var = this.V0;
        if (mz1Var != null) {
            mz1Var.A();
        }
        ow1 ow1Var = this.I0;
        if (ow1Var != null) {
            bm.r(ow1Var);
            this.I0 = null;
        }
        PowerManager.WakeLock wakeLock = this.f3;
        if (wakeLock != null) {
            try {
                wakeLock.release();
                this.f3 = null;
            } catch (Exception e) {
                zf4.g(e, true);
            }
        }
        if (this.l3 && !this.d1) {
            bm.g3(new p9(this.D3, b));
        }
        oya oyaVar = this.b2;
        if (oyaVar != null) {
            oyaVar.setDelegate(null);
        }
        jy1 jy1Var = this.r0;
        if (jy1Var != null) {
            jy1Var.e = false;
            jy1Var.dismiss();
        }
    }

    public boolean g2(Runnable runnable) {
        return false;
    }

    public kb getAdjustPanLayoutHelper() {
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

    public ew1 getBotWebViewButton() {
        if (this.l0 == null) {
            ew1 ew1Var = new ew1(getContext());
            this.l0 = ew1Var;
            ew1Var.setVisibility(8);
            X();
            this.l0.setBotMenuButton(this.m0);
            this.n2.addView(this.l0, o6f.e(-1, -1, 80));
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

    @Override // lrb
    public float getEditFieldBottomOffset() {
        if (this.F0 == null) {
            return 0.0f;
        }
        return ((FrameLayout.LayoutParams) r1.getLayoutParams()).bottomMargin - bm.M(1.5f);
    }

    @Override // lrb
    public Editable getEditText() {
        ty1 ty1Var = this.F0;
        if (ty1Var == null) {
            return null;
        }
        return ty1Var.getText();
    }

    public fc7 getEditingMessageObject() {
        return this.O2;
    }

    public long getEffectId() {
        return this.l7;
    }

    public View getEmojiButton() {
        return this.R0;
    }

    public int getEmojiPadding() {
        return this.p3;
    }

    public n54 getEmojiView() {
        return this.V0;
    }

    public float getExitTransition() {
        return this.a5;
    }

    @Override // lrb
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
        jc7 jc7Var;
        hc7 hc7Var;
        zv1 zv1Var = this.E3;
        int size = (zv1Var == null || (jc7Var = zv1Var.y5) == null || (hc7Var = jc7Var.b) == null) ? 0 : hc7Var.g.size();
        ty1 ty1Var = this.F0;
        if (ty1Var == null || TextUtils.isEmpty(ty1Var.getText())) {
            if (this.S3 == null) {
            }
            size++;
        } else {
            String obj = this.F0.getText().toString();
            wr3 wr3Var = pia.J;
            String trim = obj.trim();
            if (trim.length() != 0) {
                while (obj.startsWith("\n")) {
                    obj = obj.substring(1);
                }
                while (obj.endsWith("\n")) {
                    obj = xu2.l(1, 0, obj);
                }
                trim = obj;
            }
            int v1 = pk7.u1(this.S.a).v1();
            if (trim.length() != 0) {
                size += (int) Math.ceil(trim.length() / v1);
            }
            size++;
        }
        return Math.max(1, size);
    }

    public RecordCircle getRecordCircle() {
        return this.C2;
    }

    public long getRecordTimerStartTime() {
        e02 e02Var = this.Z0;
        if (e02Var == null || !e02Var.a) {
            return 0L;
        }
        return e02Var.d;
    }

    public fc7 getReplyingMessageObject() {
        return this.I3;
    }

    public int getRestingFieldHeight() {
        ty1 ty1Var = this.F0;
        if (ty1Var == null) {
            return bm.M(44.0f);
        }
        FrameLayout.LayoutParams layoutParams = (FrameLayout.LayoutParams) ty1Var.getLayoutParams();
        return Math.max(bm.M(44.0f), this.F0.getLineHeight() + this.F0.getPaddingBottom() + this.F0.getPaddingTop() + layoutParams.topMargin + layoutParams.bottomMargin);
    }

    public int getSelectionLength() {
        ty1 ty1Var = this.F0;
        if (ty1Var == null) {
            return 0;
        }
        try {
            return ty1Var.getSelectionEnd() - this.F0.getSelectionStart();
        } catch (Exception e) {
            zf4.g(e, true);
            return 0;
        }
    }

    public View getSendButton() {
        return getSendButtonInternal().getVisibility() == 0 ? getSendButtonInternal() : this.a1;
    }

    public View getSendButtonInternal() {
        return this.K0;
    }

    public te7 getSendMessageSuggestionParams() {
        zv1 zv1Var = this.E3;
        if (zv1Var != null) {
            return zv1Var.z5;
        }
        return null;
    }

    public long getSendMonoForumPeerId() {
        zv1 zv1Var = this.E3;
        if (zv1Var != null) {
            return zv1Var.i7();
        }
        return 0L;
    }

    public bja getSenderSelectView() {
        return this.q0;
    }

    public oya getSizeNotifierLayout() {
        return this.b2;
    }

    public float getSlideToCancelProgress() {
        return this.X4;
    }

    public CharSequence getSlowModeTimer() {
        if (this.H0 > 0) {
            return ((xxa) this.G0.c).getText();
        }
        return null;
    }

    public long getStarsPrice() {
        zv1 zv1Var = this.E3;
        return zv1Var != null ? zv1Var.getMessagesController().O1(zv1Var.a()) : pk7.u1(this.R).O1(this.F3);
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
        tL_textWithEntities.entities = uz6.e0(znc.t0).Z(charSequenceArr, true, true);
        tL_textWithEntities.text = charSequenceArr[0].toString();
        return tL_textWithEntities;
    }

    public float getTopViewEnterProgress() {
        return this.J7.e;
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

    public pic getTrendingStickersAlert() {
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
        int i = p0c.Fl;
        PorterDuff.Mode mode = PorterDuff.Mode.MULTIPLY;
        k0c k0cVar = this.K4;
        r1c.x(this, mutate, i, k0cVar, mode);
        r1c.x(this, mutate2, p0c.Uf, k0cVar, mode);
        jp2 jp2Var = new jp2(mutate, mutate2);
        dy1 dy1Var = new dy1(this, getContext());
        this.y2 = dy1Var;
        dy1Var.setImageDrawable(jp2Var);
        this.y2.setVisibility(8);
        this.y2.setContentDescription(wi6.M0(2131745438, null));
        this.y2.setScaleType(ImageView.ScaleType.CENTER);
        dy1 dy1Var2 = this.y2;
        int i2 = p0c.c6;
        r1c.R(dy1Var2, p0c.d0(J0(i2), 1, -1), null, r1c.M(i2), k0cVar);
        this.n2.addView(this.y2, 2, o6f.e(44, 44, 85));
        this.y2.setOnClickListener(new rw1(this, (byte) 7));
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
        uz6.e0(this.R).c(document, (int) (System.currentTimeMillis() / 1000), true);
        mz1 mz1Var = this.V0;
        if (mz1Var == null || document == null) {
            return;
        }
        boolean isEmpty = mz1Var.j1.isEmpty();
        mz1Var.W();
        if (isEmpty) {
            mz1Var.X(false);
        }
    }

    public final void i0() {
        if (this.q0 != null || getContext() == null) {
            return;
        }
        bja bjaVar = new bja(getContext());
        ImageReceiver imageReceiver = new ImageReceiver(bjaVar);
        bjaVar.a = imageReceiver;
        bjaVar.b = new ad0((k0c) null);
        bjaVar.d = new Paint(1);
        Paint paint = new Paint(1);
        bjaVar.e = paint;
        imageReceiver.o0(bm.M(28.0f));
        paint.setStrokeWidth(bm.M(2.0f));
        paint.setStrokeCap(Paint.Cap.ROUND);
        paint.setStyle(Paint.Style.STROKE);
        bjaVar.updateColors();
        bjaVar.setContentDescription(wi6.a0("AccDescrSendAsPeer", null, 2131754770, ""));
        this.q0 = bjaVar;
        bjaVar.setOnClickListener(new rw1(this, (byte) 2));
        this.q0.setVisibility(8);
        this.n2.addView(this.q0, o6f.d(36, 36.0f, 83, 4.66f, 4.0f, 4.66f, 4.0f));
    }

    public final void i1() {
        this.Y2 = true;
        q1d q1dVar = this.r1;
        if (q1dVar != null) {
            q1dVar.l("chat paused", true);
        }
        if (k0() && this.u3) {
            p0();
        }
        jy1 jy1Var = this.r0;
        if (jy1Var != null) {
            jy1Var.e = false;
            jy1Var.dismiss();
        }
        if (this.o3) {
            this.a3 = true;
        }
        gx1 gx1Var = new gx1(this, (byte) 9);
        this.f7 = gx1Var;
        bm.h3(gx1Var, 500L);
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
            qo qoVar = this.z4;
            ey1 ey1Var = this.M4;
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
                    x();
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
                    pk7.u1(this.R).a4.edit().remove("closed_botkeyboard_" + getTopicKeyString()).apply();
                    i3 = i4;
                    viewGroup = jz1Var2;
                } else {
                    i3 = 0;
                    viewGroup = null;
                }
                this.U2 = i2;
                if (this.m3 <= 0) {
                    f = 200.0f;
                    this.m3 = pk7.d1().getInt("kbd_height", bm.M(200.0f));
                } else {
                    f = 200.0f;
                }
                int i5 = this.n3;
                if (i5 <= 0) {
                    i5 = pk7.d1().getInt("kbd_height_land3", bm.M(f));
                    this.n3 = i5;
                }
                Point point = bm.q;
                if (point.x <= point.y) {
                    i5 = this.m3;
                }
                zv1 zv1Var = this.E3;
                if (zv1Var != null && zv1Var.getParentLayout() != null) {
                    i5 -= ((ActionBarLayout) zv1Var.getParentLayout()).t(false);
                }
                if (i2 == 1) {
                    i5 = Math.min(this.w2.getKeyboardHeight(), i5);
                }
                jz1 jz1Var3 = this.w2;
                if (jz1Var3 != null) {
                    jz1Var3.setPanelHeight(i5);
                }
                if (viewGroup != null && this.G7 == null) {
                    FrameLayout.LayoutParams layoutParams = (FrameLayout.LayoutParams) viewGroup.getLayoutParams();
                    layoutParams.height = i5;
                    viewGroup.setLayoutParams(layoutParams);
                }
                if (!bm.E) {
                    bm.x1(this.F0);
                }
                oya oyaVar = this.b2;
                if (oyaVar != null) {
                    this.p3 = i5;
                    oyaVar.requestLayout();
                    O1(true, true);
                    s2(true);
                    l1();
                    if (this.X2 && !this.o3 && i5 != i3 && z) {
                        gx1 gx1Var = new gx1(this, z7 ? 1 : 0);
                        if (this.w) {
                            this.x = gx1Var;
                        } else {
                            AnimatorSet animatorSet = new AnimatorSet();
                            this.W0 = animatorSet;
                            float f2 = i5 - i3;
                            if (this.G7 != null) {
                                animatorSet.playTogether(ValueAnimator.ofFloat(f2, 0.0f));
                            } else {
                                viewGroup.setTranslationY(f2);
                                this.W0.playTogether(ObjectAnimator.ofFloat(viewGroup, (Property<ViewGroup, Float>) property, f2, 0.0f));
                            }
                            this.W0.setInterpolator(kb.w);
                            this.W0.setDuration(250L);
                            this.W0.addListener(new v5((Object) this, (Object) gx1Var, (byte) 13));
                            bm.h3(ey1Var, 50L);
                            qoVar.d();
                        }
                        requestLayout();
                    }
                }
                ghd ghdVar = this.G7;
                if (ghdVar != null) {
                    ((jhd) ghdVar).h(i5);
                }
            } else {
                if (this.R0 != null) {
                    O1(false, true);
                }
                this.U2 = -1;
                mz1 mz1Var3 = this.V0;
                if (mz1Var3 != null) {
                    if (i == 2 && !bm.D && !bm.E) {
                        this.v4 = false;
                        xz1 xz1Var = this.O3;
                        if (xz1Var != null) {
                            xz1Var.m(0.0f);
                        }
                        this.c2.removeView(this.V0);
                        this.V0 = null;
                    } else if (!this.X2 || this.o3 || this.o4) {
                        xz1 xz1Var2 = this.O3;
                        if (xz1Var2 != null) {
                            xz1Var2.m(0.0f);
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
                        hx1 hx1Var = new hx1(this, i, z6 ? 1 : 0);
                        if (this.w) {
                            z3 = false;
                            this.x = hx1Var;
                        } else {
                            AnimatorSet animatorSet2 = new AnimatorSet();
                            this.W0 = animatorSet2;
                            ghd ghdVar2 = this.G7;
                            mz1 mz1Var4 = this.V0;
                            if (ghdVar2 != null) {
                                z3 = false;
                                animatorSet2.playTogether(ValueAnimator.ofFloat(mz1Var4.getMeasuredHeight()), ValueAnimator.ofFloat(0.0f, 1.0f));
                            } else {
                                z3 = false;
                                animatorSet2.playTogether(ObjectAnimator.ofFloat(mz1Var4, (Property<mz1, Float>) property, mz1Var4.getMeasuredHeight()));
                            }
                            this.W0.setInterpolator(kb.w);
                            this.W0.setDuration(250L);
                            qoVar.d();
                            this.W0.addListener(new v5((Object) this, (Object) hx1Var, (byte) 14));
                        }
                        bm.h3(ey1Var, 50L);
                        requestLayout();
                        z5 = z3;
                    }
                    this.X0 = z5;
                }
                jz1 jz1Var4 = this.w2;
                if (jz1Var4 != null && jz1Var4.getVisibility() == 0) {
                    if (i != 2 || bm.D || bm.E) {
                        if (this.X2 && !this.o3) {
                            if (this.Y0) {
                                this.d4 = 1;
                            }
                            AnimatorSet animatorSet3 = new AnimatorSet();
                            this.W0 = animatorSet3;
                            ghd ghdVar3 = this.G7;
                            jz1 jz1Var5 = this.w2;
                            if (ghdVar3 != null) {
                                b = 0;
                                animatorSet3.playTogether(ValueAnimator.ofFloat(jz1Var5.getMeasuredHeight()));
                            } else {
                                b = 0;
                                animatorSet3.playTogether(ObjectAnimator.ofFloat(jz1Var5, (Property<jz1, Float>) property, jz1Var5.getMeasuredHeight()));
                            }
                            this.W0.setInterpolator(kb.w);
                            this.W0.setDuration(250L);
                            this.W0.addListener(new rz1(this, i, b));
                            qoVar.d();
                            bm.h3(ey1Var, 50L);
                            requestLayout();
                        } else if (!this.Z3) {
                            this.w2.setVisibility(8);
                        }
                    }
                    this.Y0 = false;
                }
                if (i2 == 1 && this.b3 != null) {
                    pk7.u1(this.R).a4.edit().putInt("closed_botkeyboard_" + getTopicKeyString(), this.b3.i1()).apply();
                }
                s2(true);
                ghd ghdVar4 = this.G7;
                if (ghdVar4 != null) {
                    ((jhd) ghdVar4).i(z2);
                }
            }
            if (this.m4 || this.n4) {
                Q(true);
            }
            if (!this.o4 || i == 1) {
                z4 = false;
            } else {
                z4 = false;
                a2(false, false, false, true);
            }
            x2(z4);
            J();
        }
    }

    public final void j(TLRPC.Document document) {
        a0();
        mz1 mz1Var = this.V0;
        int i = mz1Var.d1;
        uz6.e0(i).d(0, null, document, (int) (System.currentTimeMillis() / 1000), false);
        boolean isEmpty = mz1Var.k1.isEmpty();
        mz1Var.k1 = uz6.e0(i).k0(0, true);
        f54 f54Var = mz1Var.z0;
        if (f54Var != null) {
            f54Var.f();
        }
        if (isEmpty) {
            mz1Var.X(false);
        }
    }

    public final void j0() {
        ValueAnimator valueAnimator = this.S6;
        if (valueAnimator != null) {
            valueAnimator.cancel();
            this.S6 = null;
        }
        if (!this.u3) {
            r0(false, false);
            return;
        }
        if (this.Q6) {
            this.R6 = 1.0f;
            this.H1 = SystemClock.uptimeMillis() + 1500;
        }
        this.Q6 = false;
    }

    public final void j1() {
        ty1 ty1Var;
        this.Y2 = false;
        if (pk7.e1().getBoolean("design_voice_live_field", true)) {
            byte b = 3;
            long[] jArr = {150, 500, 1200};
            for (int i = 0; i < 3; i++) {
                bm.h3(new gx1(this, b), jArr[i]);
            }
        }
        gx1 gx1Var = this.f7;
        if (gx1Var != null) {
            bm.r(gx1Var);
            this.f7 = null;
        }
        if (K0() && B()) {
            return;
        }
        getVisibility();
        if (!this.a3 || org.telegram.ui.ActionBar.e.hasSheets(this.E3)) {
            return;
        }
        this.a3 = false;
        xz1 xz1Var = this.O3;
        if (xz1Var != null) {
            xz1Var.K0();
        }
        if (this.G2 == 0 && (ty1Var = this.F0) != null) {
            ty1Var.requestFocus();
        }
        bm.I3(this.F0);
        if (bm.D || this.o3 || bm.E) {
            return;
        }
        this.Z3 = true;
        ey1 ey1Var = this.g4;
        bm.r(ey1Var);
        bm.h3(ey1Var, 100L);
    }

    public final void j2() {
        xz1 xz1Var = this.O3;
        if ((xz1Var == null || !xz1Var.f()) && qi3.y(this.F3)) {
            TLRPC.Chat M0 = pk7.u1(this.S.a).M0(Long.valueOf(-this.F3));
            j41 b0 = j41.b0(this.E3);
            StringBuilder sb = new StringBuilder();
            if (bf2.p(M0)) {
                sb.append(wi6.M0(2131745191, null));
            }
            if (bf2.u(M0)) {
                if (sb.length() > 0) {
                    sb.append(", ");
                }
                sb.append(wi6.M0(2131745188, null));
            }
            if (bf2.t(M0)) {
                if (sb.length() > 0) {
                    sb.append(", ");
                }
                sb.append(wi6.M0(2131745189, null));
            }
            if (bf2.o(M0)) {
                if (sb.length() > 0) {
                    sb.append(", ");
                }
                sb.append(wi6.M0(2131745192, null));
            }
            if (bf2.l(M0)) {
                if (sb.length() > 0) {
                    sb.append(", ");
                }
                sb.append(wi6.M0(2131745193, null));
            }
            if (bf2.v(M0)) {
                if (sb.length() > 0) {
                    sb.append(", ");
                }
                sb.append(wi6.M0(2131745187, null));
            }
            if (bf2.s(M0)) {
                if (sb.length() > 0) {
                    sb.append(", ");
                }
                sb.append(wi6.M0(2131745190, null));
            }
            if (bf2.m(M0)) {
                if (sb.length() > 0) {
                    sb.append(", ");
                }
                sb.append(wi6.M0(2131745194, null));
            }
            b0.G(R.raw.passcode_lock_close, 3, wi6.a0("SendPlainTextRestrictionHint", null, 2131745176, sb.toString())).j();
        }
    }

    public final void k(ImageView imageView) {
        if (imageView != null) {
            ArrayList arrayList = this.p7;
            if (arrayList.contains(imageView)) {
                return;
            }
            arrayList.add(imageView);
            if (this.o7 && p0c.g1(this.K4)) {
                imageView.setLayerType(2, this.m7);
            }
        }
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
        ty1 ty1Var;
        jc7 jc7Var;
        hc7 hc7Var;
        ArrayList arrayList;
        r rVar;
        boolean z;
        jc7 jc7Var2;
        b02 s;
        g16 g16Var;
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
            if ((zv1Var == null || zv1Var.h4 != 5) && !this.L7.f) {
                boolean z5 = this.k6;
                byte b3 = 16;
                cy1 cy1Var = this.K0;
                k0c k0cVar = this.K4;
                byte b4 = 1;
                if (z5 || !(((ty1Var = this.F0) != null && !TextUtils.isEmpty(ty1Var.getText())) || zv1Var == null || (jc7Var = zv1Var.y5) == null || (hc7Var = jc7Var.b) == null || (arrayList = hc7Var.e) == null || arrayList.isEmpty())) {
                    boolean z6 = zv1Var != null && moc.D(zv1Var.i());
                    if (this.P0 == null) {
                        ActionBarPopupWindow$ActionBarPopupWindowLayout actionBarPopupWindow$ActionBarPopupWindowLayout = new ActionBarPopupWindow$ActionBarPopupWindowLayout(this.D3, k0cVar);
                        this.P0 = actionBarPopupWindow$ActionBarPopupWindowLayout;
                        actionBarPopupWindow$ActionBarPopupWindowLayout.setAnimationEnabled(false);
                        this.P0.setOnTouchListener(new ny1(this));
                        this.P0.setDispatchKeyEventListener(new fx1(this));
                        this.P0.setShownFromBottom(false);
                        boolean z7 = zv1Var != null && zv1Var.L4();
                        boolean z8 = !z6 && (this.H0 <= 0 || c());
                        if (z7) {
                            boolean z9 = !z8;
                            c8 c8Var = new c8(0, this.K4, getContext(), true, z9);
                            this.p6 = c8Var;
                            if (z6) {
                                c8Var.k(wi6.M0(2131745098, null), R.drawable.msg_calendar2, null);
                            } else {
                                c8Var.k(wi6.M0(2131745449, null), R.drawable.msg_calendar2, null);
                            }
                            this.p6.setMinimumWidth(bm.M(196.0f));
                            this.p6.setOnClickListener(new rw1(this, (byte) 14));
                            this.P0.a(this.p6, o6f.o(-1, 44));
                            boolean z10 = hqa.a;
                            SharedPreferences.Editor edit = pk7.e1().edit();
                            edit.putInt("scheduledHintShows", 3);
                            edit.apply();
                            if (!z6 && this.F3 > 0) {
                                c8 c8Var2 = new c8(0, this.K4, getContext(), true, z9);
                                this.c = c8Var2;
                                c8Var2.k(wi6.M0(2131745170, null), R.drawable.msg_online, null);
                                this.c.setMinimumWidth(bm.M(196.0f));
                                this.c.setOnClickListener(new rw1(this, (byte) 15));
                                this.P0.a(this.c, o6f.o(-1, 44));
                            }
                        }
                        if (z8) {
                            c8 c8Var3 = new c8(0, this.K4, getContext(), !z7, true);
                            user = null;
                            c8Var3.k(wi6.M0(2131745167, null), R.drawable.input_notify_off, null);
                            c8Var3.setMinimumWidth(bm.M(196.0f));
                            c8Var3.setOnClickListener(new rw1(this, b3));
                            this.P0.a(c8Var3, o6f.o(-1, 44));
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
                        boolean z11 = hqa.a;
                        SharedPreferences.Editor edit2 = pk7.e1().edit();
                        edit2.putInt("scheduledOrNoSoundHintShows", 3);
                        edit2.apply();
                        xz1 xz1Var = this.O3;
                        if (xz1Var != null) {
                            xz1Var.w1();
                        }
                    } else {
                        user = null;
                    }
                    c8 c8Var4 = this.p6;
                    if (c8Var4 != null) {
                        c8Var4.setVisibility(this.P ? 8 : 0);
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
                    this.P0.setupRadialSelectors(J0(p0c.C5));
                    this.P0.measure(View.MeasureSpec.makeMeasureSpec(bm.M(1000.0f), TLObject.FLAG_31), View.MeasureSpec.makeMeasureSpec(bm.M(1000.0f), TLObject.FLAG_31));
                    this.O0.setFocusable(true);
                    int[] iArr = this.C3;
                    view.getLocationInWindow(iArr);
                    if (this.o3) {
                        int measuredHeight2 = getMeasuredHeight();
                        View view2 = this.v2;
                        if (measuredHeight2 > bm.M((view2 == null || view2.getVisibility() != 0) ? 58.0f : 102.0f)) {
                            measuredHeight = view.getMeasuredHeight() + iArr[1];
                            this.O0.showAtLocation(view, 51, bm.M(8.0f) + ((view.getMeasuredWidth() + iArr[0]) - this.P0.getMeasuredWidth()), measuredHeight);
                            this.O0.b();
                            cy1Var.invalidate();
                            view.performHapticFeedback(3, 2);
                            return true;
                        }
                    }
                    measuredHeight = (iArr[1] - this.P0.getMeasuredHeight()) - bm.M(2.0f);
                    this.O0.showAtLocation(view, 51, bm.M(8.0f) + ((view.getMeasuredWidth() + iArr[0]) - this.P0.getMeasuredWidth()), measuredHeight);
                    this.O0.b();
                    cy1Var.invalidate();
                    view.performHapticFeedback(3, 2);
                    return true;
                }
                fe7 fe7Var = this.M0;
                if (fe7Var != null) {
                    fe7Var.f(false);
                }
                bm.r(this.o6);
                py1 py1Var = new py1(this, getContext(), k0cVar, b);
                this.M0 = py1Var;
                py1Var.setOnDismissListener(new bx1(this, b4));
                boolean z12 = (this.S3 == null && ((ty1Var2 = this.F0) == null || TextUtils.isEmpty(ty1Var2.getText()))) ? false : true;
                ArrayList arrayList3 = new ArrayList();
                if (this.t2 != null) {
                    TLRPC.TL_message tL_message = new TLRPC.TL_message();
                    tL_message.id = 0;
                    tL_message.out = true;
                    tL_message.peer_id = pk7.u1(this.R).A1(this.F3);
                    tL_message.from_id = pk7.u1(this.R).A1(znc.h(this.R).e());
                    tL_message.rich_message = this.t2;
                    fc7 fc7Var = new fc7(this.R, tL_message, false, true);
                    fc7 fc7Var2 = this.I3;
                    if (fc7Var2 != null && !fc7Var2.p) {
                        fc7Var.C = fc7Var2;
                    }
                    fc7Var.d3 = Boolean.TRUE;
                    fc7Var.o0(null);
                    fc7Var.w1 = true;
                    fc7Var.B0 = true;
                    arrayList3.add(fc7Var);
                } else if (this.Q3 != null) {
                    TLRPC.TL_message tL_message2 = new TLRPC.TL_message();
                    tL_message2.id = 0;
                    tL_message2.out = true;
                    tL_message2.peer_id = pk7.u1(this.R).A1(this.F3);
                    tL_message2.from_id = pk7.u1(this.R).A1(znc.h(this.R).e());
                    TLRPC.TL_messageMediaDocument tL_messageMediaDocument = new TLRPC.TL_messageMediaDocument();
                    tL_message2.media = tL_messageMediaDocument;
                    tL_messageMediaDocument.voice = true;
                    tL_messageMediaDocument.document = this.Q3;
                    tL_message2.send_state = 1;
                    tL_message2.attachPath = this.R3;
                    fc7 fc7Var3 = new fc7(this.R, tL_message2, false, true);
                    fc7 fc7Var4 = this.I3;
                    if (fc7Var4 != null && !fc7Var4.p) {
                        fc7Var3.C = fc7Var4;
                    }
                    fc7Var3.d3 = Boolean.TRUE;
                    fc7Var3.o0(null);
                    fc7Var3.w1 = true;
                    fc7Var3.B0 = true;
                    arrayList3.add(fc7Var3);
                } else if (z12) {
                    TLRPC.TL_message tL_message3 = new TLRPC.TL_message();
                    tL_message3.id = 0;
                    tL_message3.out = true;
                    tL_message3.peer_id = pk7.u1(this.R).A1(this.F3);
                    tL_message3.from_id = pk7.u1(this.R).A1(znc.h(this.R).e());
                    ty1 ty1Var3 = this.F0;
                    CharSequence[] charSequenceArr = {new SpannableStringBuilder(ty1Var3 == null ? "" : ty1Var3.getTextToUse())};
                    fc7.d(charSequenceArr[0], true);
                    tL_message3.entities.addAll(uz6.e0(this.R).Z(charSequenceArr, true, true));
                    tL_message3.message = charSequenceArr[0].toString();
                    fc7 fc7Var5 = this.I3;
                    if (fc7Var5 != null && !fc7Var5.p) {
                        TLRPC.TL_messageReplyHeader tL_messageReplyHeader = new TLRPC.TL_messageReplyHeader();
                        fc7 fc7Var6 = this.J3;
                        if (fc7Var6 != null) {
                            tL_messageReplyHeader.flags |= 2;
                            tL_messageReplyHeader.reply_to_top_id = fc7Var6.i1();
                        }
                        tL_messageReplyHeader.flags |= 16;
                        tL_messageReplyHeader.reply_to_msg_id = this.I3.i1();
                        tL_message3.reply_to = tL_messageReplyHeader;
                    }
                    if (this.M3 != null) {
                        TLRPC.TL_messageMediaWebPage tL_messageMediaWebPage = new TLRPC.TL_messageMediaWebPage();
                        tL_messageMediaWebPage.webpage = this.M3;
                        if (zv1Var != null && (jc7Var2 = zv1Var.y5) != null && jc7Var2.o) {
                            boolean z13 = jc7Var2.q;
                            tL_messageMediaWebPage.force_small_media = z13;
                            tL_messageMediaWebPage.force_large_media = !z13;
                            tL_message3.invert_media = jc7Var2.r;
                        }
                        tL_message3.media = tL_messageMediaWebPage;
                    }
                    fc7 fc7Var7 = new fc7(this.R, tL_message3, false, false);
                    fc7 fc7Var8 = this.I3;
                    if (fc7Var8 != null && !fc7Var8.p) {
                        fc7Var7.C = fc7Var8;
                    }
                    fc7Var7.B0 = true;
                    fc7Var7.d3 = Boolean.TRUE;
                    fc7Var7.D = 0;
                    fc7Var7.o0(null);
                    fc7Var7.w1 = true;
                    arrayList3.add(fc7Var7);
                } else if (zv1Var != null && (rVar = zv1Var.r3) != null && rVar.getTextureView() != null) {
                    fe7 fe7Var2 = this.M0;
                    TextureView textureView = zv1Var.r3.getTextureView();
                    fe7Var2.getClass();
                    if (textureView != null) {
                        fe7Var2.l0 = new RectF();
                        int[] iArr2 = new int[2];
                        textureView.getLocationOnScreen(iArr2);
                        fe7Var2.l0.set(iArr2[0], iArr2[1], textureView.getWidth() + r10, textureView.getHeight() + iArr2[1]);
                    }
                    z = true;
                    this.M0.r(arrayList3);
                    if (z12 && this.Q3 == null) {
                        fe7 fe7Var3 = this.M0;
                        ty1 ty1Var4 = this.F0;
                        c cVar = new c(this, (byte) 26);
                        kx1 kx1Var = new kx1(this, b);
                        fe7Var3.S = ty1Var4;
                        fe7Var3.U = cVar;
                        fe7Var3.V = kx1Var;
                    }
                    s = this.M0.s(cy1Var, true, new x6(b4, this, z12));
                    if (s != null && this.x6 != null && z12 && this.Q3 == null && qc.b(this.R, m()) != null) {
                        oc ocVar = this.x6;
                        s.h0 = ocVar;
                        arrayList2 = ocVar.Q;
                        if (!arrayList2.contains(s)) {
                            arrayList2.add(s);
                        }
                        s.invalidate();
                        this.M0.setOnDismissListener(new xf(this, this.x6, s, b2));
                    }
                    if ((!z12 || z) && this.F3 >= 0) {
                        this.M0.a(zv1Var);
                        this.M0.p(this.l7);
                    }
                    g16 I = g16.I(this, k0cVar, cy1Var);
                    if (zv1Var == null && !zv1Var.z() && !this.k6 && m() != 0 && qc.b(this.R, m()) != null) {
                        I.a(0, d1(), wi6.M0(2131755004, null), null, p0c.z8, p0c.y8, new gx1(this, (byte) 14));
                        z2 = true;
                        g16Var = I;
                    } else if (F()) {
                        g16Var = I;
                        z2 = false;
                    } else {
                        I.a(0, d1(), wi6.M0(2131754948, null), null, p0c.z8, p0c.y8, new gx1(this, (byte) 10));
                        g16Var = I;
                        z2 = true;
                    }
                    z3 = zv1Var == null && moc.D(zv1Var.i());
                    z4 = zv1Var == null && zv1Var.L4();
                    if (!z3 || (this.H0 > 0 && !c())) {
                        b4 = 0;
                    }
                    if (z2 && (z4 || b4 != 0 || (zv1Var != null && this.O3 != null && bf2.p0(zv1Var.e)))) {
                        g16Var.k();
                    }
                    if (z4) {
                        g16Var.b(R.drawable.msg_calendar2, wi6.M0(z3 ? 2131745098 : 2131745449, null), new gx1(this, (byte) 11), false);
                        if (!z3 && this.F3 > 0) {
                            g16Var.b(R.drawable.msg_online, wi6.M0(2131745170, null), new gx1(this, (byte) 12), false);
                            this.c = g16Var.B();
                        }
                    }
                    if (zv1Var == null && this.O3 != null && bf2.p0(zv1Var.e)) {
                        str = null;
                        g16Var.b(R.drawable.input_suggest_paid_24, wi6.M0(2131746663, null), new gx1(this, (byte) 13), false);
                    } else {
                        str = null;
                    }
                    if (b4 != 0) {
                        g16Var.b(R.drawable.input_notify_off, wi6.M0(2131745167, str), new ww1(this, z12, (byte) 3), false);
                    }
                    g16Var.b0();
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
                    this.M0.q(g16Var);
                    this.M0.show();
                    view.performHapticFeedback(3, 2);
                    return false;
                }
                z = false;
                this.M0.r(arrayList3);
                if (z12) {
                    fe7 fe7Var32 = this.M0;
                    ty1 ty1Var42 = this.F0;
                    c cVar2 = new c(this, (byte) 26);
                    kx1 kx1Var2 = new kx1(this, b);
                    fe7Var32.S = ty1Var42;
                    fe7Var32.U = cVar2;
                    fe7Var32.V = kx1Var2;
                }
                s = this.M0.s(cy1Var, true, new x6(b4, this, z12));
                if (s != null) {
                    oc ocVar2 = this.x6;
                    s.h0 = ocVar2;
                    arrayList2 = ocVar2.Q;
                    if (!arrayList2.contains(s)) {
                    }
                    s.invalidate();
                    this.M0.setOnDismissListener(new xf(this, this.x6, s, b2));
                }
                if (!z12) {
                }
                this.M0.a(zv1Var);
                this.M0.p(this.l7);
                g16 I2 = g16.I(this, k0cVar, cy1Var);
                if (zv1Var == null) {
                }
                if (F()) {
                }
                if (zv1Var == null) {
                }
                if (zv1Var == null) {
                }
                if (!z3) {
                }
                b4 = 0;
                if (z2) {
                    g16Var.k();
                }
                if (z4) {
                }
                if (zv1Var == null) {
                }
                str = null;
                if (b4 != 0) {
                }
                g16Var.b0();
                if (this.c != null) {
                }
                this.M0.q(g16Var);
                this.M0.show();
                view.performHapticFeedback(3, 2);
                return false;
            }
        }
        return false;
    }

    public final void k2(boolean z) {
        zv1 zv1Var;
        cq3 cq3Var = this.j1;
        boolean z2 = true;
        boolean z3 = cq3Var != null && cq3Var.q();
        if (z3 || (!(this.s2 || z) || (zv1Var = this.E3) == null || zv1Var.z() || this.O2 != null)) {
            z2 = false;
        } else {
            pk7.u1(this.R);
            boolean z4 = l21.a;
        }
        if (this.u6 == z2) {
            return;
        }
        this.u6 = z2;
        ImageView imageView = this.j2;
        imageView.setVisibility(0);
        imageView.animate().alpha(z2 ? 1.0f : 0.0f).scaleX(z2 ? 1.0f : z3 ? 0.85f : 0.6f).scaleY(z2 ? 1.0f : z3 ? 0.85f : 0.6f).setInterpolator(a73.h).setDuration((z3 || this.v6) ? 150L : 420L).withEndAction(new ww1(this, z2, (byte) 2)).start();
    }

    public final void l(boolean z) {
        zv1 zv1Var;
        if (this.z6 >= 0) {
            ConnectionsManager.getInstance(this.R).cancelRequest(this.z6, true);
            this.z6 = -1;
        }
        ey1 ey1Var = this.C6;
        if (ey1Var != null) {
            bm.r(ey1Var);
            this.C6 = null;
        }
        this.A6 = false;
        oc ocVar = this.x6;
        if (ocVar != null) {
            ocVar.e(false);
        }
        n();
        if (!z || (zv1Var = this.E3) == null) {
            return;
        }
        j41.b0(zv1Var).Q(R.raw.error, 36, "Couldn't rewrite the message. It wasn't sent.").j();
    }

    public final boolean l0(View view, float[] fArr) {
        if (view == null || view.getWidth() <= 0 || !(view.getParent() instanceof View)) {
            return false;
        }
        ((View) view.getParent()).getLocationInWindow(this.d7);
        fArr[0] = (view.getWidth() / 2.0f) + view.getX() + r4[0];
        fArr[1] = (view.getHeight() / 2.0f) + view.getY() + r4[1];
        return true;
    }

    public final void l1() {
        int height = this.b2.getHeight();
        if (!this.o3) {
            height -= this.p3;
        }
        xz1 xz1Var = this.O3;
        if (xz1Var != null) {
            xz1Var.l1(height);
        }
        if (this.v2 != null) {
            int currentActionBarHeight = org.telegram.ui.ActionBar.a.getCurrentActionBarHeight() + bm.M(72.0f);
            boolean z = this.W3;
            mn0 mn0Var = this.J7;
            if (height < currentActionBarHeight) {
                if (z) {
                    this.W3 = false;
                    if (this.V3) {
                        mn0Var.a(false, false);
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
                mn0Var.a(true, false);
            }
        }
    }

    public final boolean l2() {
        ImageView imageView;
        if (this.O == null && (imageView = this.l2) != null && imageView.getVisibility() == 0) {
            byte b = 2;
            if (pk7.e1().getInt("channelsuggesthint2", 0) < 2) {
                in5 in5Var = new in5(getContext(), 3);
                this.O = in5Var;
                in5Var.r(13.0f);
                setHintGlass(this.O);
                this.O.q(true);
                this.O.u(wi6.a0(null, null, 2131743899, ps4.h(this.R, this.F3)));
                this.O.setPadding(bm.M(12.0f), 0, bm.M(12.0f), 0);
                this.O.p(1.0f, -((getWidth() - bm.M(12.0f)) - ((this.l2.getMeasuredWidth() / 2.0f) + (this.l2.getX() + (this.e2.getX() + this.n2.getX())))));
                addView(this.O, o6f.d(-1, 200.0f, 48, 0.0f, -192.0f, 0.0f, 0.0f));
                in5 in5Var2 = this.O;
                in5Var2.r0 = new gx1(this, b);
                in5Var2.d = 8000L;
                in5Var2.x();
                pk7.e1().edit().putInt("channelsuggesthint2", pk7.e1().getInt("channelsuggesthint2", 0) + 1).apply();
                return true;
            }
        }
        return false;
    }

    public final long m() {
        zv1 zv1Var = this.E3;
        return zv1Var != null ? zv1Var.a() : this.F3;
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
        pk7.e1().edit().putInt("aihintshown", 3).apply();
        pk7.u1(this.R).S1().b();
        zv1 zv1Var = this.E3;
        long a = zv1Var != null ? zv1Var.a() : this.F3;
        if (!this.s2) {
            ty1 ty1Var = this.F0;
            if (ty1Var == null) {
                return;
            }
            n1(ty1Var.getText(), new kx1(this, (byte) 2));
            return;
        }
        if (this.t2 != null) {
            b1 b1Var = new b1(getContext(), this.K4);
            b1Var.k1(this.t2);
            b1Var.b2 = new kx1(this, (byte) 1);
            lx1 lx1Var = new lx1(this, a, (byte) 0);
            b1Var.c2 = a;
            b1Var.f2 = lx1Var;
            b1Var.show();
        }
    }

    public final void m2(boolean z, boolean z2) {
        if (this.v2 == null || this.U3 || getVisibility() != 0) {
            sx1 sx1Var = this.f1;
            if ((sx1Var == null || sx1Var.getVisibility() != 0) && !this.w3 && this.K3 == null && this.I3 == null) {
                o1();
                return;
            }
            return;
        }
        sx1 sx1Var2 = this.f1;
        boolean z3 = (sx1Var2 == null || sx1Var2.getVisibility() != 0) && !this.w3 && this.K3 == null && (this.c3 == null || this.O2 != null);
        if (!z2 && z && z3 && !this.o3 && !U0()) {
            o1();
            gx1 gx1Var = this.W;
            if (gx1Var != null) {
                bm.r(gx1Var);
            }
            gx1 gx1Var2 = new gx1(this, (byte) 18);
            this.W = gx1Var2;
            bm.h3(gx1Var2, 200L);
            return;
        }
        this.V3 = true;
        this.U3 = true;
        if (this.W3) {
            this.J7.a(true, z);
            if (z3) {
                ty1 ty1Var = this.F0;
                if (ty1Var != null) {
                    ty1Var.requestFocus();
                }
                o1();
            }
        }
    }

    public final void n() {
        oc ocVar = this.x6;
        if (ocVar == null || !ocVar.d) {
            return;
        }
        ocVar.d = false;
        ocVar.d();
    }

    public final void n0() {
        RecordCircle recordCircle;
        if (this.u3 || ((recordCircle = this.C2) != null && ChatActivityEnterView.this.j5)) {
            this.u3 = false;
            this.X1 = 0L;
            this.D1 = true;
            try {
                C2(2, true);
                this.D1 = false;
                bm.h3(new gx1(this, (byte) 17), 120L);
            } catch (Throwable th) {
                this.D1 = false;
                throw th;
            }
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final void n1(CharSequence charSequence, cqc cqcVar) {
        if (this.F0 == null) {
            return;
        }
        zv1 zv1Var = this.E3;
        long a = zv1Var != null ? zv1Var.a() : this.F3;
        Object[] objArr = 0;
        Object[] objArr2 = 0;
        byte b = 1;
        boolean z = qc.b(this.R, m()) != null;
        b1 b1Var = new b1(getContext(), this.K4);
        b1Var.G0 = new mx1(this, z, objArr2 == true ? 1 : 0);
        b1Var.l1(charSequence);
        b1Var.P2 = new gx1(this, (byte) 23);
        b1Var.a2 = new nx1(this, cqcVar, objArr == true ? 1 : 0);
        b1Var.j1(a, this.O2 != null, new lx1(this, a, b));
        b1Var.show();
    }

    public final void n2() {
        AnimatorSet animatorSet = new AnimatorSet();
        try {
            performHapticFeedback(3, 2);
        } catch (Exception unused) {
        }
        ObjectAnimator ofFloat = ObjectAnimator.ofFloat(this, "lockAnimatedTranslation", this.Y4);
        ofFloat.setStartDelay(100L);
        ofFloat.setDuration(350L);
        ObjectAnimator ofFloat2 = ObjectAnimator.ofFloat(this, "snapAnimationProgress", 1.0f);
        ofFloat2.setInterpolator(a73.h);
        ofFloat2.setDuration(250L);
        boolean z = hqa.a;
        SharedPreferences.Editor edit = pk7.e1().edit();
        edit.putInt("lockRecordAudioVideoHint", 3);
        edit.apply();
        animatorSet.playTogether(ofFloat2, ofFloat, ObjectAnimator.ofFloat(this, "slideToCancelProgress", 1.0f).setDuration(200L), ObjectAnimator.ofFloat(this.Z1, "cancelToProgress", 1.0f));
        animatorSet.start();
        P2();
    }

    public final ValueAnimator o(float f) {
        ValueAnimator ofFloat = ValueAnimator.ofFloat(this.y2.a, f);
        ofFloat.addUpdateListener(new sw1(this, (byte) 6));
        return ofFloat;
    }

    public void o1() {
        if ((K0() && B()) || org.telegram.ui.ActionBar.e.hasSheets(this.E3)) {
            return;
        }
        xz1 xz1Var = this.O3;
        if (xz1Var != null) {
            xz1Var.K0();
        }
        ty1 ty1Var = this.F0;
        if (ty1Var == null || bm.I3(ty1Var)) {
            return;
        }
        this.F0.clearFocus();
        this.F0.requestFocus();
    }

    public final boolean o2() {
        zv1 zv1Var = this.E3;
        TLRPC.EncryptedChat encryptedChat = zv1Var != null ? zv1Var.h : null;
        return encryptedChat == null || bm.Z0(encryptedChat.layer) >= 101;
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void onAttachedToWindow() {
        super.onAttachedToWindow();
        M();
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
        View Y;
        if (this.u3) {
            getParent().requestDisallowInterceptTouchEvent(true);
        }
        if (motionEvent.getAction() == 0 && (Y = bm.Y(this, motionEvent.getX(), motionEvent.getY())) != this.M && Y != this.N) {
            M0();
        }
        return super.onInterceptTouchEvent(motionEvent);
    }

    @Override // android.widget.FrameLayout, android.view.ViewGroup, android.view.View
    public void onLayout(boolean z, int i, int i2, int i3, int i4) {
        ry1 ry1Var;
        super.onLayout(z, i, i2, i3, i4);
        if (this.w7 == -1 || (ry1Var = this.n0) == null) {
            return;
        }
        cc6 cc6Var = (cc6) ry1Var.c.getLayoutManager();
        if (cc6Var != null) {
            cc6Var.g1(this.w7, this.x7);
        }
        this.w7 = -1;
    }

    @Override // android.widget.FrameLayout, android.view.View
    public final void onMeasure(int i, int i2) {
        sx1 sx1Var = this.o2;
        int measuredHeight = sx1Var.getMeasuredHeight();
        lq0 lq0Var = this.m0;
        ImageView imageView = this.S0;
        ux1 ux1Var = this.R0;
        int i3 = 0;
        if (lq0Var == null || lq0Var.getTag() == null) {
            bja bjaVar = this.q0;
            if (bjaVar == null || bjaVar.getVisibility() != 0) {
                ((ViewGroup.MarginLayoutParams) ux1Var.getLayoutParams()).leftMargin = bm.M(3.0f);
                if (imageView != null) {
                    ((ViewGroup.MarginLayoutParams) imageView.getLayoutParams()).leftMargin = bm.M(3.0f);
                }
                ty1 ty1Var = this.F0;
                if (ty1Var != null) {
                    ((ViewGroup.MarginLayoutParams) ty1Var.getLayoutParams()).leftMargin = bm.M(50.0f);
                }
                su9 su9Var = this.r2;
                if (su9Var != null) {
                    ((ViewGroup.MarginLayoutParams) su9Var.getLayoutParams()).leftMargin = bm.M(50.0f);
                }
            } else {
                int i4 = this.q0.getLayoutParams().width;
                this.q0.measure(View.MeasureSpec.makeMeasureSpec(i4, TLObject.FLAG_30), View.MeasureSpec.makeMeasureSpec(this.q0.getLayoutParams().height, TLObject.FLAG_30));
                ((ViewGroup.MarginLayoutParams) ux1Var.getLayoutParams()).leftMargin = bm.M(7.0f) + i4;
                if (imageView != null) {
                    ((ViewGroup.MarginLayoutParams) imageView.getLayoutParams()).leftMargin = bm.M(7.0f) + i4;
                }
                ty1 ty1Var2 = this.F0;
                if (ty1Var2 != null) {
                    ((ViewGroup.MarginLayoutParams) ty1Var2.getLayoutParams()).leftMargin = bm.M(54.0f) + i4;
                }
                su9 su9Var2 = this.r2;
                if (su9Var2 != null) {
                    ((ViewGroup.MarginLayoutParams) su9Var2.getLayoutParams()).leftMargin = bm.M(54.0f) + i4;
                }
            }
        } else {
            this.m0.measure(i, i2);
            ViewGroup.MarginLayoutParams marginLayoutParams = (ViewGroup.MarginLayoutParams) ux1Var.getLayoutParams();
            int M = bm.M(10.0f);
            lq0 lq0Var2 = this.m0;
            marginLayoutParams.leftMargin = M + (lq0Var2 == null ? 0 : lq0Var2.getMeasuredWidth());
            if (imageView != null) {
                ViewGroup.MarginLayoutParams marginLayoutParams2 = (ViewGroup.MarginLayoutParams) imageView.getLayoutParams();
                int M2 = bm.M(10.0f);
                lq0 lq0Var3 = this.m0;
                marginLayoutParams2.leftMargin = M2 + (lq0Var3 == null ? 0 : lq0Var3.getMeasuredWidth());
            }
            ty1 ty1Var3 = this.F0;
            if (ty1Var3 != null) {
                ViewGroup.MarginLayoutParams marginLayoutParams3 = (ViewGroup.MarginLayoutParams) ty1Var3.getLayoutParams();
                int M3 = bm.M(57.0f);
                lq0 lq0Var4 = this.m0;
                marginLayoutParams3.leftMargin = M3 + (lq0Var4 == null ? 0 : lq0Var4.getMeasuredWidth());
            }
            su9 su9Var3 = this.r2;
            if (su9Var3 != null) {
                ViewGroup.MarginLayoutParams marginLayoutParams4 = (ViewGroup.MarginLayoutParams) su9Var3.getLayoutParams();
                int M4 = bm.M(57.0f);
                lq0 lq0Var5 = this.m0;
                marginLayoutParams4.leftMargin = M4 + (lq0Var5 == null ? 0 : lq0Var5.getMeasuredWidth());
            }
        }
        t2();
        super.onMeasure(i, i2);
        ew1 ew1Var = this.l0;
        if (ew1Var != null) {
            lq0 lq0Var6 = this.m0;
            if (lq0Var6 != null) {
                ew1Var.setMeasuredButtonWidth(lq0Var6.getMeasuredWidth());
            }
            this.l0.getLayoutParams().height = getMeasuredHeight() - bm.M(2.0f);
            measureChild(this.l0, i, i2);
        }
        S();
        T();
        if (measuredHeight <= 0 || sx1Var.getMeasuredHeight() == measuredHeight) {
            return;
        }
        while (i3 < 2) {
            ImageView imageView2 = i3 == 0 ? this.i2 : this.j2;
            imageView2.setTranslationY((imageView2.getTranslationY() + sx1Var.getMeasuredHeight()) - measuredHeight);
            imageView2.animate().translationY(0.0f).setInterpolator(a73.h).setDuration(420L).start();
            i3++;
        }
        in5 in5Var = this.N;
        if (in5Var != null) {
            in5Var.setTranslationY((in5Var.getTranslationY() + sx1Var.getMeasuredHeight()) - measuredHeight);
            vu8.u(this.N.animate().translationY(0.0f), a73.h, 420L);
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
        luc lucVar = this.g1;
        if (lucVar != null) {
            ArrayList arrayList = lucVar.w;
            if (lucVar.O.isEmpty()) {
                for (int i5 = 0; i5 < arrayList.size(); i5++) {
                    Bitmap bitmap = (Bitmap) arrayList.get(i5);
                    if (bitmap != null) {
                        bitmap.recycle();
                    }
                }
            }
            arrayList.clear();
            iuc iucVar = lucVar.x;
            if (iucVar != null) {
                iucVar.cancel(true);
                lucVar.x = null;
            }
            lucVar.invalidate();
        }
    }

    public final ValueAnimator p(boolean z) {
        final float alpha = getSendButtonInternal().getAlpha();
        final float f = z ? 1.0f : 0.0f;
        final float scaleX = getSendButtonInternal().getScaleX();
        final float f2 = z ? 1.0f : 0.1f;
        final float scaleY = getSendButtonInternal().getScaleY();
        final float f3 = z ? 1.0f : 0.1f;
        if (z && alpha < 0.25f && (getSendButtonInternal() instanceof b02) && SystemClock.uptimeMillis() > this.H1) {
            b02 b02Var = (b02) getSendButtonInternal();
            b02Var.q0.f(true, 0.0f);
            b02Var.invalidate();
        }
        ValueAnimator ofFloat = ValueAnimator.ofFloat(0.0f, 1.0f);
        ofFloat.addUpdateListener(new ValueAnimator.AnimatorUpdateListener() { // from class: ix1
            @Override // android.animation.ValueAnimator.AnimatorUpdateListener
            public final void onAnimationUpdate(ValueAnimator valueAnimator) {
                int i = ChatActivityEnterView.V7;
                float floatValue = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                ChatActivityEnterView chatActivityEnterView = ChatActivityEnterView.this;
                chatActivityEnterView.getSendButtonInternal().setAlpha(bm.V1(alpha, f, floatValue));
                chatActivityEnterView.getSendButtonInternal().setScaleX(bm.V1(scaleX, f2, floatValue));
                chatActivityEnterView.getSendButtonInternal().setScaleY(bm.V1(scaleY, f3, floatValue));
            }
        });
        return ofFloat;
    }

    public final void p0() {
        ty1 ty1Var;
        j0();
        cq3 cq3Var = this.j1;
        if (cq3Var != null && cq3Var.p0 && cq3Var.r == 1) {
            cq3Var.w();
        }
        ty1 ty1Var2 = this.F0;
        if (ty1Var2 != null && ty1Var2.length() > 0) {
            rx1 rx1Var = this.N4;
            rx1Var.getClass();
            ChatActivityEnterView chatActivityEnterView = rx1Var.b;
            chatActivityEnterView.h = 1.0f;
            chatActivityEnterView.w2();
            float f = this.B0 ? 0.5f : 1.0f;
            rx1 rx1Var2 = this.P4;
            rx1Var2.getClass();
            ChatActivityEnterView chatActivityEnterView2 = rx1Var2.b;
            chatActivityEnterView2.n = f;
            chatActivityEnterView2.w2();
        }
        this.U6 = this.u3 && (ty1Var = this.F0) != null && ty1Var.length() > 0;
        try {
            n0();
            this.U6 = false;
            ux1 ux1Var = this.R0;
            if (ux1Var != null) {
                ux1Var.invalidate();
            }
        } catch (Throwable th) {
            this.U6 = false;
            throw th;
        }
    }

    public final void p1() {
        if (K0() && B()) {
            return;
        }
        zv1 zv1Var = this.E3;
        if (org.telegram.ui.ActionBar.e.hasSheets(zv1Var)) {
            return;
        }
        i2((bm.D || bm.E || (zv1Var != null && zv1Var.isInBubbleMode()) || this.Y2) ? 0 : 2, 0, true, true);
        xz1 xz1Var = this.O3;
        if (xz1Var != null) {
            xz1Var.K0();
        }
        ty1 ty1Var = this.F0;
        if (ty1Var != null) {
            ty1Var.requestFocus();
        }
        bm.I3(this.F0);
        if (this.Y2) {
            this.a3 = true;
            return;
        }
        if (bm.D || this.o3 || bm.E) {
            return;
        }
        if (zv1Var == null || !zv1Var.isInBubbleMode()) {
            this.Z3 = true;
            mz1 mz1Var = this.V0;
            if (mz1Var != null) {
                mz1Var.onTouchEvent(MotionEvent.obtain(SystemClock.uptimeMillis(), SystemClock.uptimeMillis(), 3, 0.0f, 0.0f, 0));
            }
            ey1 ey1Var = this.g4;
            bm.r(ey1Var);
            bm.h3(ey1Var, 100L);
        }
    }

    public final void p2() {
        cy1 cy1Var = this.K0;
        if (cy1Var != null) {
            boolean z = qc.b(this.R, m()) != null;
            oc ocVar = this.x6;
            if (ocVar == null) {
                if (!z) {
                    return;
                }
                ocVar = new oc(cy1Var);
                this.x6 = ocVar;
                cy1Var.h0 = ocVar;
                cy1Var.j0 = this;
            }
            if (ocVar.b != z) {
                ocVar.b = z;
                ocVar.d();
            }
            if (z) {
                C0();
            }
        }
    }

    public final void q() {
        float min;
        fd9 fd9Var = this.h1;
        if (fd9Var == null || fd9Var.getAnimatedDrawable() != this.D5) {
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
            float M = bm.M(12.0f);
            this.h1.setPivotX(r5.getWidth() / 2.0f);
            this.h1.setPivotY((r5.getHeight() / 2.0f) + M);
            this.h1.setRotation(f4);
            if (this.i1 != null) {
                double radians = Math.toRadians(f4);
                float M2 = M + bm.M(3.0f);
                vg9 vg9Var = this.i1;
                float sin = ((float) Math.sin(radians)) * M2;
                float cos = (1.0f - ((float) Math.cos(radians))) * M2;
                e7b e7bVar = vg9Var.I0;
                e7bVar.S = sin;
                e7bVar.T = cos;
                vg9Var.invalidate();
            }
        }
    }

    public final void q0() {
        if (!this.k1 || this.N2 || this.u3) {
            return;
        }
        cq3 cq3Var = this.j1;
        if (cq3Var == null || !cq3Var.q()) {
            if ((this.A0 && !this.R7 && gxe.a(getContext())) != this.l1) {
                this.q1.run();
            }
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:24:0x0067  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void q1() {
        zv1 zv1Var;
        Editable editable;
        sr9 sr9Var;
        CharSequence[] charSequenceArr;
        ArrayList Z;
        if (this.F0 == null || (zv1Var = this.E3) == null) {
            return;
        }
        pk7.u1(this.R);
        boolean z = l21.a;
        TL_iv.RichMessage richMessage = this.t2;
        if (richMessage != null) {
            sr9Var = new sr9(richMessage);
        } else {
            Editable text = this.F0.getText();
            if (!TextUtils.isEmpty(text) && TextUtils.indexOf((CharSequence) text, '`') >= 0) {
                try {
                    charSequenceArr = new CharSequence[]{new SpannableStringBuilder(text)};
                    Z = uz6.e0(this.R).Z(charSequenceArr, true, true);
                } catch (Exception e) {
                    zf4.g(e, true);
                }
                if (Z != null && !Z.isEmpty()) {
                    editable = new SpannableStringBuilder(charSequenceArr[0]);
                    fc7.b(editable, Z, false, false, false, false, 0);
                    sr9 sr9Var2 = new sr9(editable);
                    if (editable == text) {
                        int selectionStart = this.F0.getSelectionStart();
                        int selectionEnd = this.F0.getSelectionEnd();
                        if (selectionStart < 0) {
                            selectionStart = this.F0.length();
                        }
                        if (selectionEnd < 0) {
                            selectionEnd = selectionStart;
                        }
                        sr9Var2.c = selectionStart;
                        sr9Var2.d = selectionEnd;
                    }
                    sr9Var2.M = new gx1(this, (byte) 7);
                    sr9Var = sr9Var2;
                }
            }
            editable = text;
            sr9 sr9Var22 = new sr9(editable);
            if (editable == text) {
            }
            sr9Var22.M = new gx1(this, (byte) 7);
            sr9Var = sr9Var22;
        }
        sr9Var.setResourceProvider(this.K4);
        sr9Var.K = zv1Var;
        sr9Var.s = zv1Var.V;
        sr9Var.w = zv1Var.b0;
        sr9Var.L = new gx1(this, (byte) 8);
        zv1Var.presentFragment(sr9Var);
    }

    public final void q2() {
        float f;
        wx1 wx1Var = this.g2;
        if (wx1Var == null) {
            return;
        }
        float f2 = this.E + this.y + this.A7;
        cy1 cy1Var = this.K0;
        if (cy1Var != null) {
            f = cy1Var.getAlpha() * (-o40.d(56.0f, cy1Var.l(), 0));
        } else {
            f = 0.0f;
        }
        wx1Var.setTranslationX(f2 + f);
    }

    public final void r0(boolean z, boolean z2) {
        ValueAnimator valueAnimator = this.S6;
        if (valueAnimator != null) {
            valueAnimator.cancel();
            this.S6 = null;
        }
        this.Q6 = z;
        RecordCircle recordCircle = this.C2;
        if (recordCircle != null && this.u3 && z) {
            recordCircle.setAmplitude(0.0d);
        }
        if (z2) {
            ValueAnimator ofFloat = ValueAnimator.ofFloat(this.R6, z ? 1.0f : 0.0f);
            this.S6 = ofFloat;
            ofFloat.addUpdateListener(new sw1(this, (byte) 8));
            this.S6.setDuration(220L);
            this.S6.setInterpolator(a73.g);
            this.S6.start();
            return;
        }
        this.R6 = z ? 1.0f : 0.0f;
        l lVar = this.D2;
        if (lVar != null) {
            lVar.invalidate();
        }
        RecordCircle recordCircle2 = this.C2;
        if (recordCircle2 != null) {
            recordCircle2.invalidate();
        }
    }

    public final void r1(CharSequence charSequence, CharSequence charSequence2, String str) {
        zv1 zv1Var;
        if (this.F0 == null || (zv1Var = this.E3) == null) {
            return;
        }
        pk7.u1(this.R);
        boolean z = l21.a;
        sr9 sr9Var = new sr9(str);
        sr9Var.h = charSequence;
        sr9Var.n = charSequence2;
        sr9Var.setResourceProvider(this.K4);
        sr9Var.K = zv1Var;
        sr9Var.s = zv1Var.V;
        sr9Var.w = zv1Var.b0;
        sr9Var.M = new ow1(this, (byte) 18);
        sr9Var.L = new ow1(this, (byte) 19);
        zv1Var.presentFragment(sr9Var);
    }

    public final void r2() {
        q2();
        d1c d1cVar = this.e2;
        if (d1cVar != null) {
            d1cVar.setTranslationX(this.E + this.y + this.A7);
            d1cVar.setAlpha(SystemClock.uptimeMillis() < this.z7 ? 0.0f : this.F * this.G);
            d1cVar.setVisibility(d1cVar.getAlpha() > 0.0f ? 0 : 8);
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

    public final void s(boolean z) {
        cd9 cd9Var;
        boolean z2 = (this.d1 || this.i1 == null) ? false : true;
        this.a6 = z2;
        boolean z3 = this.J1;
        vc vcVar = this.W1;
        if (z3 == z2) {
            if (!z2) {
                return;
            }
            if (this.S1 != null) {
                c2(false, false);
                V1(z);
                bm.r(vcVar);
                bm.h3(vcVar, 700L);
                return;
            }
        }
        this.J1 = z2;
        this.i1.setNewStyle(z2);
        FrameLayout.LayoutParams layoutParams = (FrameLayout.LayoutParams) this.i1.getLayoutParams();
        layoutParams.height = bm.M(32.0f);
        layoutParams.gravity = z2 ? 83 : 19;
        layoutParams.bottomMargin = z2 ? bm.M(6.0f) : 0;
        layoutParams.leftMargin = bm.M(z2 ? 45.0f : 44.0f);
        layoutParams.rightMargin = bm.M(z2 ? 5.0f : 4.0f);
        this.i1.setLayoutParams(layoutParams);
        luc lucVar = this.g1;
        if (lucVar != null) {
            FrameLayout.LayoutParams layoutParams2 = (FrameLayout.LayoutParams) lucVar.getLayoutParams();
            layoutParams2.leftMargin = bm.M(z2 ? 45.0f : 56.0f);
            layoutParams2.rightMargin = bm.M(z2 ? 5.0f : 8.0f);
            this.g1.setLayoutParams(layoutParams2);
        }
        fd9 fd9Var = this.h1;
        if (fd9Var != null) {
            FrameLayout.LayoutParams layoutParams3 = (FrameLayout.LayoutParams) fd9Var.getLayoutParams();
            layoutParams3.gravity = z2 ? 83 : 51;
            this.h1.setLayoutParams(layoutParams3);
            if (z2) {
                if (this.D5 == null) {
                    cd9 cd9Var2 = new cd9(R.raw.chat_audio_record_delete_outline, bm.M(28.0f), bm.M(28.0f), false, null);
                    this.D5 = cd9Var2;
                    cd9Var2.F(true);
                }
                cd9Var = this.D5;
            } else {
                cd9Var = this.E5;
            }
            if (cd9Var != null && this.h1.getAnimatedDrawable() != cd9Var) {
                this.h1.setAnimation(cd9Var);
                cd9Var.n0 = cd9Var != this.D5;
                D2();
                this.h1.setProgress(0.0f);
            }
        }
        this.f1.setClipChildren(!z2);
        FrameLayout.LayoutParams layoutParams4 = (FrameLayout.LayoutParams) this.f1.getLayoutParams();
        layoutParams4.height = z2 ? -2 : bm.M(44.0f);
        this.f1.setLayoutParams(layoutParams4);
        this.f1.setMinimumHeight(z2 ? bm.M(44.0f) : 0);
        if (!z2) {
            V1(false);
            this.i1.setNewStyleDelegate(null);
            z1d z1dVar = this.S1;
            if (z1dVar != null) {
                this.f1.removeView(z1dVar);
                this.S1 = null;
                return;
            }
            return;
        }
        this.i1.setNewStyleDelegate(new gy1(this));
        if (this.S1 == null) {
            z1d z1dVar2 = new z1d(getContext(), this.K4, new hy1(this));
            this.S1 = z1dVar2;
            this.f1.addView(z1dVar2, o6f.d(-1, -2.0f, 80, 48.0f, 0.0f, 0.0f, 0.0f));
        }
        c2(false, false);
        V1(z);
        bm.r(vcVar);
        bm.h3(vcVar, 700L);
    }

    public final boolean s0() {
        cq3 cq3Var;
        ty1 ty1Var;
        if (this.Z6) {
            return true;
        }
        if (!this.l1 || (cq3Var = this.j1) == null || !cq3Var.r() || this.u3) {
            return false;
        }
        return (!this.j1.s() || this.j1.r == 2) && (ty1Var = this.F0) != null && ty1Var.length() > 0;
    }

    public final void s1() {
        ow1 ow1Var = new ow1(this, (byte) 3);
        if (odf.b(this.R, this.F3) || pk7.u1(this.R).V3.contains(Long.valueOf(this.F3))) {
            ow1Var.run();
            return;
        }
        dk.n(this.E3, pk7.u1(this.R).Z1(Long.valueOf(this.F3)), new ek1(this, ow1Var, (byte) 23), new ow1(this, (byte) 4));
    }

    /* JADX WARN: Code restructure failed: missing block: B:91:0x01b2, code lost:
    
        if (android.text.TextUtils.isEmpty(r15 == null ? "" : bm.q1(r15.getTextToUse())) == false) goto L119;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void s2(boolean z) {
        wx1 wx1Var;
        if (this.L4) {
            zv1 zv1Var = this.E3;
            if (zv1Var != null && !zv1Var.g6) {
                z = false;
            }
            boolean K0 = K0();
            boolean z2 = this.S7 != 1 && this.F3 > 0;
            wx1 wx1Var2 = this.m2;
            boolean z3 = wx1Var2 != null && wx1Var2.getVisibility() == 0;
            if (!K0 && !this.e3 && this.c3 == null) {
                wx1 wx1Var3 = this.m2;
                if (wx1Var3 != null) {
                    wx1Var3.setVisibility(8);
                }
            } else if (this.c3 != null) {
                if (U0() && this.U2 == 1 && this.c3.is_persistent) {
                    wx1 wx1Var4 = this.m2;
                    if (wx1Var4 != null && wx1Var4.getVisibility() != 8) {
                        this.m2.setVisibility(8);
                    }
                } else {
                    W();
                    if (this.m2.getVisibility() != 0) {
                        this.m2.setVisibility(0);
                    }
                    this.J2.a(R.drawable.input_bot2, true);
                    this.m2.setContentDescription(wi6.M0(2131754914, "AccDescrBotKeyboard"));
                }
            } else if (z2) {
                wx1 wx1Var5 = this.m2;
                if (wx1Var5 != null) {
                    wx1Var5.setVisibility(8);
                }
            } else {
                W();
                this.J2.a(R.drawable.input_bot1, true);
                this.m2.setContentDescription(wi6.M0(2131754915, "AccDescrBotCommands"));
                this.m2.setVisibility(0);
            }
            if (z2) {
                X();
            }
            wx1 wx1Var6 = this.m2;
            boolean z4 = (wx1Var6 != null && wx1Var6.getVisibility() == 0) != z3;
            lq0 lq0Var = this.m0;
            byte b = 2;
            if (lq0Var != null) {
                boolean z5 = lq0Var.x;
                lq0Var.setWebView(this.S7 == 3);
                lq0 lq0Var2 = this.m0;
                String M0 = this.S7 == 2 ? wi6.M0(2131752866, null) : this.j0;
                if (M0 == null) {
                    lq0Var2.getClass();
                    M0 = wi6.M0(2131752866, null);
                }
                String str = lq0Var2.n;
                boolean z6 = str == null || !str.equals(M0);
                lq0Var2.n = M0;
                lq0Var2.r = null;
                lq0Var2.requestLayout();
                bm.X3(this.m0, z2, 0.5f, true, z);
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
                    bm.W3(this.m2, z7, 0.1f, true, 1.0f, true, new sw1(this, b));
                }
            }
            wx1 wx1Var8 = this.m2;
            if (wx1Var8 != null && wx1Var8.getVisibility() == 0) {
                ty1 ty1Var2 = this.F0;
            }
            b = this.i7;
            y2(b);
        }
    }

    public void setAdjustPanLayoutHelper(kb kbVar) {
        this.V = kbVar;
    }

    public void setAnimatedTop(int i) {
        this.I2 = i;
    }

    public void setBotInfo(kp6 kp6Var) {
        I1(kp6Var, true);
    }

    public void setBotWebViewButtonOffsetX(float f) {
        this.R0.setTranslationX(f);
        if (this.F0 != null) {
            this.H = f;
            A2();
        }
        this.g2.setTranslationX(this.E + this.y + f);
        this.c1.setTranslationX(f);
        wx1 wx1Var = this.m2;
        if (wx1Var != null) {
            wx1Var.setTranslationX(f);
        }
    }

    public void setButtons(fc7 fc7Var) {
        K1(fc7Var, true, true);
    }

    public void setCaption(String str) {
        ty1 ty1Var = this.F0;
        if (ty1Var != null) {
            ty1Var.setCaption(str);
            Q(true);
        }
    }

    public void setChatInfo(TLRPC.ChatFull chatFull) {
        this.S2 = chatFull;
        mz1 mz1Var = this.V0;
        if (mz1Var != null) {
            mz1Var.setChatInfo(chatFull);
        }
        c02 c02Var = this.G0;
        if (c02Var != null) {
            c02Var.b = chatFull != null && chatFull.boosts_unrestrict > 0;
            c02Var.invalidate();
        }
        if (bf2.i0(chatFull)) {
            return;
        }
        setSlowModeTimer(chatFull.slowmode_next_send_date);
    }

    public void setComposeShadowAlpha(float f) {
        this.m6 = f;
        invalidate();
    }

    public void setCustomWindowView(View view) {
        this.s6 = view;
        this.F0.setWindowView(view);
    }

    public void setDelegate(xz1 xz1Var) {
        this.O3 = xz1Var;
    }

    public void setEditingBusinessLink(TL_account.TL_businessChatLink tL_businessChatLink) {
        String str;
        this.Q2 = tL_businessChatLink;
        x2(false);
        if (this.Q2 != null) {
            Z(true);
            this.u2.setOnClickListener(new rw1(this, (byte) 8));
            this.u2.setContentDescription(wi6.M0(2131751310, null));
            this.u2.setVisibility(0);
            this.u2.setScaleX(0.1f);
            this.u2.setScaleY(0.1f);
            this.u2.setAlpha(0.0f);
            this.u2.animate().alpha(1.0f).scaleX(1.0f).scaleY(1.0f).setDuration(150L).setInterpolator(a73.f).start();
            this.d0 = pk7.u1(this.S.a).v1();
            ty1 ty1Var = this.F0;
            TextPaint paint = ty1Var != null ? ty1Var.getPaint() : null;
            if (paint == null) {
                paint = new TextPaint();
                paint.setTextSize(bm.M(18.0f));
            }
            Paint.FontMetricsInt fontMetricsInt = paint.getFontMetricsInt();
            ArrayList<TLRPC.MessageEntity> arrayList = this.Q2.entities;
            if (arrayList == null || (str = tL_businessChatLink.message) == null) {
                String str2 = tL_businessChatLink.message;
                if (str2 != null) {
                    setFieldText(str2);
                }
            } else {
                setFieldText(r(arrayList, str, fontMetricsInt));
            }
            this.R2 = D();
            G1(false, false, false);
            getSendButtonInternal().setVisibility(8);
            setSlowModeButtonVisible(false);
            this.Q0.setVisibility(8);
            this.a1.setVisibility(8);
            d1c d1cVar = this.e2;
            if (d1cVar != null) {
                d1cVar.setVisibility(8);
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
        this.l7 = j;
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
            ow1 ow1Var = new ow1(this, (byte) 26);
            this.H2 = ow1Var;
            bm.h3(ow1Var, 600L);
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

    @Override // lrb
    public void setFieldText(CharSequence charSequence) {
        Q1(charSequence, false);
    }

    public void setInAppInsetsController(ghd ghdVar) {
        this.G7 = ghdVar;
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
            onLongClickListener = new jx1(this, (byte) 0);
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
        pk7.u1(this.R);
        boolean z = l21.a;
        this.t2 = richMessage;
        E2();
    }

    public void setRoundVideoUiFrameClockActive(boolean z) {
        if (this.Y1 != z) {
            this.Y1 = z;
            e02 e02Var = this.Z0;
            if (e02Var != null) {
                e02Var.setExternalFrameClock(z);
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

    public void setSideButtonsForAttach(v02 v02Var) {
        d1c d1cVar;
        v02 v02Var2 = this.H7;
        if (v02Var2 != v02Var) {
            if (v02Var2 != null) {
                v02Var2.e(0, false, true);
            }
            this.H7 = v02Var;
            wx1 wx1Var = this.g2;
            if (wx1Var == null || (d1cVar = this.e2) == null || d1cVar.getVisibility() == 0) {
                return;
            }
            boolean z = v02Var != null && S0();
            boolean z2 = (v02Var == null || z) ? false : true;
            if (v02Var != null) {
                v02Var.e(0, z && !N2(), true);
            }
            ViewPropertyAnimator viewPropertyAnimator = this.f2;
            if (viewPropertyAnimator != null) {
                viewPropertyAnimator.cancel();
            }
            ViewPropertyAnimator animate = wx1Var.animate();
            float f = z2 ? 1.0f : 0.0f;
            this.k2 = f;
            ViewPropertyAnimator duration = animate.alpha(f).scaleX(z2 ? 1.0f : 0.5f).scaleY(z2 ? 1.0f : 0.5f).setInterpolator(a73.h).setDuration(320L);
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
        if (measuredWidth > bm.M(140.0f)) {
            measuredWidth = bm.M(140.0f);
        }
        this.k5 = (int) ((1.0f - this.X4) * (-measuredWidth));
        long uptimeMillis = SystemClock.uptimeMillis();
        long j = this.I5;
        long j2 = uptimeMillis - j;
        if (j != 0 && j2 <= 120) {
            if (j2 > 0) {
                float f2 = this.K5;
                this.K5 = ho4.z(1.0f, (float) Math.exp((-j2) / 20.0f), (((this.k5 - this.J5) * 1000.0f) / j2) - f2, f2);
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
        J2();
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
        this.r6 = z;
        ty1 ty1Var = this.F0;
        if (ty1Var != null) {
            ty1Var.setEnabled(z);
        }
    }

    public void setVoiceDraft(pz6 pz6Var) {
        boolean z;
        File file;
        String str;
        String str2;
        if (pz6Var != null) {
            boolean z2 = pz6Var.c;
            this.P = z2;
            l lVar = this.D2;
            if (lVar != null) {
                lVar.E.f(1, z2, true);
            }
            xz1 xz1Var = this.O3;
            TL_stories.StoryItem o0 = xz1Var != null ? xz1Var.o0() : null;
            MediaController y = MediaController.y();
            int i = this.R;
            long j = this.F3;
            fc7 fc7Var = this.I3;
            fc7 threadMessage = getThreadMessage();
            int i2 = this.v3;
            zv1 zv1Var = this.E3;
            zfa W6 = zv1Var != null ? zv1Var.W6() : null;
            long sendMonoForumPeerId = getSendMonoForumPeerId();
            te7 sendMessageSuggestionParams = getSendMessageSuggestionParams();
            if (y.y1) {
                pz6 pz6Var2 = y.C1;
                z = true;
                if (pz6Var2 != null && (str2 = pz6Var.a) != null && str2.equals(pz6Var2.a)) {
                    y.C1 = pz6Var;
                    y.f1 = i2;
                    y.n1 = fc7Var;
                    y.o1 = threadMessage;
                    y.p1 = o0;
                    y.q1 = W6;
                    y.l1 = sendMonoForumPeerId;
                    y.m1 = sendMessageSuggestionParams;
                    return;
                }
                if (y.w1 != null && y.w1.b() && y.e1 != null && (file = y.h1) != null && (str = pz6Var.a) != null && str.equals(file.getAbsolutePath())) {
                    y.f1 = i2;
                    y.n1 = fc7Var;
                    y.o1 = threadMessage;
                    y.p1 = o0;
                    y.q1 = W6;
                    y.l1 = sendMonoForumPeerId;
                    y.m1 = sendMessageSuggestionParams;
                    xw7.f(y.g1).k(xw7.q2, new Object[0]);
                    xw7.f(y.g1).k(xw7.t2, Integer.valueOf(y.f1), y.e1, y.h1.getAbsolutePath(), Boolean.TRUE, Float.valueOf(pz6Var.d), Float.valueOf(pz6Var.e));
                    return;
                }
                if (!y.V()) {
                    return;
                }
            } else {
                z = true;
            }
            long f2 = threadMessage == null ? 0L : fc7.f2(i, threadMessage.k, false, false);
            File file2 = pz6Var.a == null ? null : new File(pz6Var.a);
            if (file2 != null && file2.isFile()) {
                File file3 = file2;
                long j2 = pz6Var.b;
                if (j2 > 0) {
                    y.y1 = z;
                    y.z1 = false;
                    y.A1 = pz6Var.c;
                    y.C1 = pz6Var;
                    y.y0 = false;
                    y.s1 = (byte) 0;
                    y.g1 = i;
                    y.f1 = i2;
                    y.j1 = j;
                    long j3 = f2;
                    y.k1 = j3;
                    y.l1 = sendMonoForumPeerId;
                    y.m1 = sendMessageSuggestionParams;
                    y.n1 = fc7Var;
                    y.o1 = threadMessage;
                    y.p1 = o0;
                    y.q1 = W6;
                    y.i1 = j2;
                    TLRPC.TL_document tL_document = new TLRPC.TL_document();
                    y.e1 = tL_document;
                    tL_document.file_reference = new byte[0];
                    tL_document.dc_id = TLObject.FLAG_31;
                    tL_document.id = hqa.p();
                    y.e1.user_id = znc.h(i).e();
                    y.e1.mime_type = "audio/ogg";
                    hqa.z();
                    y.h1 = file3;
                    Set set = c80.a;
                    String absolutePath = file3.getAbsolutePath();
                    if (absolutePath != null) {
                        c80.a.add(absolutePath);
                    }
                    try {
                        y.w1 = new b40(org.telegram.messenger.a.b, uf4.B(1), new gv6(y));
                        if (y.w1.c(pz6Var.b, file3)) {
                            return;
                        } else {
                            throw new IllegalStateException("Unable to restore AudioRecorderV2 draft");
                        }
                    } catch (Exception e) {
                        zf4.e("AudioRecorderV2 draft restore failed", e);
                        uz6.e0(i).F1(j, j3, null);
                        if (y.w1 != null) {
                            b40 b40Var = y.w1;
                            b40Var.b.q();
                            b40Var.i = true;
                            y.w1 = null;
                        }
                        String absolutePath2 = file3.getAbsolutePath();
                        if (absolutePath2 != null) {
                            c80.a.remove(absolutePath2);
                        }
                        y.X();
                        return;
                    }
                }
            }
            zf4.d("voice draft is unusable: path=" + pz6Var.a + ", durationMs=" + pz6Var.b);
            uz6.e0(i).F1(j, f2, null);
        }
    }

    public final void t(float f) {
        float i = Utilities.i((f - 0.1f) / 0.9f, 1.0f, 0.0f);
        this.n = U2(0.12f, 0.6f, f) * (this.B0 ? 0.5f : 1.0f);
        float i2 = Utilities.i(i, 1.0f, 0.0f) - 1.0f;
        this.h = bm.V1(0.55f, 1.0f, o40.y(i2, 1.1f, i2, (2.1f * i2 * i2 * i2) + 1.0f));
        w2();
        this.R0.setRotation((1.0f - a73.h.getInterpolation(i)) * (-20.0f));
    }

    public final void t0() {
        float f;
        zb2 G0;
        if (this.D2 != null) {
            if (k0() && this.u3) {
                RectF rectF = this.G4;
                if (!rectF.isEmpty() && this.D2.getHeight() > 0 && (G0 = G0()) != null) {
                    this.D2.getLocationInWindow(this.P7);
                    G0.getLocationInWindow(this.Q7);
                    f = Math.min(0.0f, (((G0.getInputBubbleTop() + r3[1]) - bm.M(8.0f)) - bm.M(18.0f)) - (rectF.centerY() + (((r4[1] - this.D2.getTranslationY()) + this.c6) + this.d6)));
                    if (Math.abs(f - this.O7) < 0.5f || (f == 0.0f && this.O7 != 0.0f)) {
                        this.O7 = f;
                        this.D2.setTranslationY(this.c6 + this.d6 + f);
                    }
                    return;
                }
            }
            f = 0.0f;
            if (Math.abs(f - this.O7) < 0.5f) {
            }
            this.O7 = f;
            this.D2.setTranslationY(this.c6 + this.d6 + f);
        }
    }

    public final boolean t1() {
        return this.W0 != null;
    }

    public final void t2() {
        int d;
        cc6 cc6Var;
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
            oya oyaVar = this.b2;
            if (i > 0) {
                d = o40.d(childCount > 4 ? 12.0f : 0.0f, (oyaVar.getMeasuredHeight() - i) - bm.M(8.0f), 0);
            } else {
                d = this.o0.c.size() > 4 ? o40.d(162.8f, oyaVar.getMeasuredHeight(), 0) : o40.d((Math.max(1, Math.min(4, this.o0.c.size())) * 36) + 8, oyaVar.getMeasuredHeight(), 0);
            }
            if (this.n0.c.getPaddingTop() != d) {
                this.n0.c.setTopGlowOffset(d);
                if (this.w7 == -1 && this.n0.getVisibility() == 0 && this.n0.c.getLayoutManager() != null && (K0 = (cc6Var = (cc6) this.n0.c.getLayoutManager()).K0()) >= 0 && (m = cc6Var.m(K0)) != null) {
                    this.w7 = K0;
                    this.x7 = m.getTop() - this.n0.c.getPaddingTop();
                }
                this.n0.c.setPadding(0, d, 0, bm.M(8.0f));
            }
        }
    }

    public final void u(nia niaVar) {
        xz1 xz1Var = this.O3;
        if (xz1Var != null) {
            niaVar.H = xz1Var.o0();
            niaVar.J = this.O3.I();
        }
    }

    public final boolean u0() {
        if (!DictationAsr.Z() || this.E3 == null || this.F0 == null) {
            return false;
        }
        if ((this.T2 && this.d1) || !this.z0 || this.l1) {
            return false;
        }
        return (jhf.a() && pk7.e1().getBoolean("design_voice_live_field", true)) ? false : true;
    }

    public boolean u1() {
        return true;
    }

    public final void u2(boolean z) {
        if (this.S7 != 1 && this.F3 > 0) {
            X();
        }
        lq0 lq0Var = this.m0;
        if (lq0Var != null) {
            lq0Var.setWebView(K0());
        }
        s2(z);
    }

    @Override // h0c
    public final void updateColors() {
        TextPaint textPaint;
        k0c k0cVar = this.K4;
        try {
            ty1 ty1Var = this.F0;
            if (ty1Var != null) {
                r1c.l(ty1Var, 34, p0c.Ge, k0cVar);
                r1c.v(this.F0, p0c.He, k0cVar);
                r1c.y(this.F0, p0c.gg, k0cVar);
            }
            Paint paint = this.F2;
            if (paint != null) {
                paint.setColor(J0(p0c.Mf));
            }
            c02 c02Var = this.G0;
            if (c02Var != null) {
                ((xxa) c02Var.c).setTextColor(J0(p0c.Fl));
                c02Var.invalidate();
            }
            AnimatedArrowDrawable animatedArrowDrawable = this.u4;
            if (animatedArrowDrawable != null) {
                animatedArrowDrawable.a.setColor(J0(p0c.Fl));
                animatedArrowDrawable.invalidateSelf();
            }
            cy1 cy1Var = this.K0;
            if (cy1Var != null && this.L0 != 0 && cy1Var.getBackground() != null) {
                int J0 = J0((this.H0 != Integer.MAX_VALUE || Z0()) ? p0c.Je : p0c.Fl);
                if (J0 != this.L0) {
                    this.L0 = J0;
                    p0c.F1(cy1Var.getBackground(), Color.argb(24, Color.red(J0), Color.green(J0), Color.blue(J0)), true);
                }
            }
        } catch (Exception e) {
            zf4.g(e, true);
        }
        M();
        cq3 cq3Var = this.j1;
        if (cq3Var != null) {
            cq3Var.P();
        }
        D2();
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
        e02 e02Var = this.Z0;
        if (e02Var != null && (textPaint = e02Var.G) != null) {
            textPaint.setColor(e02Var.J.J0(p0c.A6));
        }
        luc lucVar = this.g1;
        if (lucVar != null) {
            lucVar.e.setColor(p0c.v0(null, p0c.U6, false));
            lucVar.M = 0;
            juc jucVar = lucVar.Q;
            if (jucVar != null) {
                jucVar.b();
            }
        }
        NumberTextView numberTextView = this.c0;
        if (numberTextView != null && this.F0 != null) {
            if (this.e0 - this.d0 < 0) {
                numberTextView.setTextColor(J0(p0c.j7));
            } else {
                numberTextView.setTextColor(J0(p0c.s6));
            }
        }
        J0(p0c.Nf);
        ry1 ry1Var = this.n0;
        if (ry1Var != null) {
            ry1Var.d.setColor(p0c.v0(null, p0c.rj, false));
            qm0 qm0Var = ry1Var.r;
            if (qm0Var != null) {
                qm0Var.updateColors();
            }
            ry1Var.invalidate();
        }
        jz1 jz1Var = this.w2;
        if (jz1Var != null) {
            jz1Var.e();
        }
        int J02 = this.b1 ? J0(p0c.Fl) : -1;
        ay1 ay1Var = this.c1;
        if (ay1Var != null && (!this.s7 || J02 != this.q7)) {
            this.s7 = true;
            this.q7 = J02;
            ay1Var.setColorFilter(new PorterDuffColorFilter(J02, PorterDuff.Mode.SRC_IN));
        }
        int J03 = J0(p0c.c6);
        if (this.t7 && J03 == this.r7) {
            return;
        }
        this.t7 = true;
        this.r7 = J03;
        ux1 ux1Var = this.R0;
        if (ux1Var != null) {
            ux1Var.setBackground(p0c.d0(J03, 1, -1));
        }
        ImageView imageView = this.S0;
        if (imageView != null) {
            float M = bm.M(19.0f);
            int M2 = bm.M(1.0f);
            int M3 = bm.M(3.0f);
            imageView.setBackground(p0c.U(M, J03, M2, M3, M2, M3));
        }
    }

    public final void v(float f) {
        this.U1 = f;
        vg9 vg9Var = this.i1;
        if (vg9Var != null) {
            vg9Var.setNewContentAlpha(1.0f);
            this.i1.setAlpha(Math.max(0.0f, 1.0f - (1.8f * f)));
            float V1 = bm.V1(1.0f, 0.94f, f);
            this.i1.setPivotX(bm.M(17.0f));
            this.i1.setPivotY(r4.getHeight() / 2.0f);
            this.i1.setScaleX(V1);
            this.i1.setScaleY(V1);
            this.i1.setTranslationX((-bm.M(20.0f)) * f);
            this.i1.setVisibility(f >= 1.0f ? 4 : 0);
        }
        z1d z1dVar = this.S1;
        if (z1dVar != null) {
            z1dVar.setModeProgress(f);
            this.S1.setVisibility(f <= 0.0f ? 8 : 0);
        }
    }

    public final boolean v0(TL_keyboard.KeyboardButtonProto keyboardButtonProto, fc7 fc7Var, fc7 fc7Var2, er1 er1Var) {
        zv1 zv1Var;
        int i;
        int i2 = 0;
        if (keyboardButtonProto != null && fc7Var2 != null && ((zv1Var = this.E3) == null || zv1Var.h4 != 5)) {
            TL_keyboard.TL_inlineButtonTypeCopy tL_inlineButtonTypeCopy = (TL_keyboard.TL_inlineButtonTypeCopy) rtb.a(keyboardButtonProto, TL_keyboard.TL_inlineButtonTypeCopy.class);
            TL_keyboard.TL_inlineButtonTypeUserProfile tL_inlineButtonTypeUserProfile = (TL_keyboard.TL_inlineButtonTypeUserProfile) rtb.a(keyboardButtonProto, TL_keyboard.TL_inlineButtonTypeUserProfile.class);
            TL_keyboard.TL_buttonTypeRequestPeer tL_buttonTypeRequestPeer = (TL_keyboard.TL_buttonTypeRequestPeer) rtb.a(keyboardButtonProto, TL_keyboard.TL_buttonTypeRequestPeer.class);
            TL_keyboard.TL_inlineButtonTypeSwitchInline tL_inlineButtonTypeSwitchInline = (TL_keyboard.TL_inlineButtonTypeSwitchInline) rtb.a(keyboardButtonProto, TL_keyboard.TL_inlineButtonTypeSwitchInline.class);
            TL_keyboard.TL_inlineButtonTypeUrl tL_inlineButtonTypeUrl = (TL_keyboard.TL_inlineButtonTypeUrl) rtb.a(keyboardButtonProto, TL_keyboard.TL_inlineButtonTypeUrl.class);
            if (tL_inlineButtonTypeCopy != null) {
                bm.g(tL_inlineButtonTypeCopy.copy_text);
                j41.b0(zv1Var).i(wi6.a0(null, null, 2131750840, tL_inlineButtonTypeCopy.copy_text)).k(true);
                return true;
            }
            if (keyboardButtonProto instanceof TL_keyboard.TL_keyboardButton) {
                TL_keyboard.TL_keyboardButton tL_keyboardButton = (TL_keyboard.TL_keyboardButton) keyboardButtonProto;
                if (tL_keyboardButton.type instanceof TL_keyboard.TL_buttonTypeDefault) {
                    nia b = nia.b(tL_keyboardButton.text, this.F3, fc7Var, getThreadMessage(), null, false, null, null, null, true, 0, 0, null, false);
                    b.K = zv1Var != null ? zv1Var.W6() : null;
                    b.Q = this.l7;
                    this.l7 = 0L;
                    this.K0.setEffect(0L);
                    pia.B(this.R).q0(b);
                    return true;
                }
            }
            Activity activity = this.D3;
            if (tL_inlineButtonTypeUrl != null) {
                if (s11.A(tL_inlineButtonTypeUrl.url)) {
                    s11.s(activity, Uri.parse(tL_inlineButtonTypeUrl.url), true, true, er1Var);
                    return true;
                }
                dk.o0(this.E3, tL_inlineButtonTypeUrl.url, false, true, true, false, er1Var, null, this.K4);
                return true;
            }
            if (rtb.c(keyboardButtonProto, TL_keyboard.TL_buttonTypeRequestPhone.class)) {
                zv1Var.Ub(2, fc7Var2);
                return true;
            }
            if (!rtb.c(keyboardButtonProto, TL_keyboard.TL_buttonTypeRequestPoll.class)) {
                if (rtb.b(keyboardButtonProto)) {
                    TLRPC.Message message = fc7Var2.k;
                    long j = message.via_bot_id;
                    if (j == 0) {
                        j = message.from_id.user_id;
                    }
                    long j2 = j;
                    kz1 kz1Var = new kz1(this, fc7Var2, j2, keyboardButtonProto, fc7Var, pk7.u1(this.R).Z1(Long.valueOf(j)));
                    if (odf.b(this.R, j2) || pk7.u1(this.R).V3.contains(Long.valueOf(j2))) {
                        kz1Var.run();
                        return true;
                    }
                    dk.n(zv1Var, pk7.u1(this.R).Z1(Long.valueOf(this.F3)), new bh2((Object) this, (Object) kz1Var, j2, (byte) 16), null);
                    return true;
                }
                if (rtb.c(keyboardButtonProto, TL_keyboard.TL_buttonTypeRequestGeoLocation.class)) {
                    AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(activity);
                    String M0 = wi6.M0(2131745007, "ShareYouLocationTitle");
                    de deVar = alertDialog$Builder.a;
                    deVar.S = M0;
                    deVar.U = wi6.M0(2131745009, "ShareYouLocationInfo");
                    alertDialog$Builder.j(wi6.M0(2131747424, "OK"), new cf((Object) this, (Object) fc7Var2, (Object) keyboardButtonProto, (byte) 17));
                    alertDialog$Builder.g(wi6.M0(2131752564, "Cancel"), null);
                    zv1Var.showDialog(deVar);
                    return true;
                }
                if (rtb.c(keyboardButtonProto, TL_keyboard.TL_inlineButtonTypeCallback.class) || rtb.c(keyboardButtonProto, TL_keyboard.TL_inlineButtonTypeGame.class) || rtb.c(keyboardButtonProto, TL_keyboard.TL_inlineButtonTypeBuy.class) || rtb.c(keyboardButtonProto, TL_keyboard.TL_inlineButtonTypeUrlAuth.class)) {
                    pia.B(this.R).m0(true, fc7Var2, keyboardButtonProto, null, null, zv1Var);
                    return true;
                }
                if (tL_inlineButtonTypeSwitchInline != null) {
                    if (!zv1Var.Ta(tL_inlineButtonTypeSwitchInline)) {
                        if (!tL_inlineButtonTypeSwitchInline.same_peer) {
                            Bundle j3 = ho4.j(1, "onlySelect", "dialogsType", true);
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
                            om3 om3Var = new om3(j3);
                            om3Var.E2 = new cf((Object) this, (Object) fc7Var2, (Object) tL_inlineButtonTypeSwitchInline, (byte) 18);
                            zv1Var.presentFragment(om3Var);
                            return true;
                        }
                        TLRPC.Message message2 = fc7Var2.k;
                        long j4 = message2.from_id.user_id;
                        long j5 = message2.via_bot_id;
                        if (j5 != 0) {
                            j4 = j5;
                        }
                        TLRPC.User Z1 = pk7.u1(this.S.a).Z1(Long.valueOf(j4));
                        if (Z1 != null) {
                            setFieldText("@" + moc.p(Z1) + " " + tL_inlineButtonTypeSwitchInline.query);
                            return true;
                        }
                    }
                } else if (tL_inlineButtonTypeUserProfile != null) {
                    if (pk7.u1(this.R).Z1(Long.valueOf(tL_inlineButtonTypeUserProfile.user_id)) != null) {
                        Bundle bundle = new Bundle();
                        bundle.putLong("user_id", tL_inlineButtonTypeUserProfile.user_id);
                        zv1Var.presentFragment(new ProfileActivity(bundle, null));
                        return true;
                    }
                } else if (tL_buttonTypeRequestPeer != null) {
                    TLRPC.RequestPeerType requestPeerType = tL_buttonTypeRequestPeer.peer_type;
                    if (requestPeerType == null || fc7Var2.k == null) {
                        zf4.d("button.peer_type is null");
                    } else {
                        if (!(requestPeerType instanceof TLRPC.TL_requestPeerTypeCreateBot)) {
                            if ((requestPeerType instanceof TLRPC.TL_requestPeerTypeUser) && (i = tL_buttonTypeRequestPeer.max_quantity) > 1) {
                                TLRPC.TL_requestPeerTypeUser tL_requestPeerTypeUser = (TLRPC.TL_requestPeerTypeUser) requestPeerType;
                                Boolean bool = tL_requestPeerTypeUser.bot;
                                Boolean bool2 = tL_requestPeerTypeUser.premium;
                                qw1 qw1Var = new qw1(this, fc7Var2, tL_buttonTypeRequestPeer);
                                gq7 gq7Var = gq7.l2;
                                org.telegram.ui.ActionBar.e R = LaunchActivity.R();
                                if (R == null || gq7.l2 != null) {
                                    return false;
                                }
                                gq7 gq7Var2 = new gq7(R, i, bool, bool2, qw1Var);
                                gq7Var2.show();
                                gq7.l2 = gq7Var2;
                                return false;
                            }
                            Bundle j6 = ho4.j(15, "onlySelect", "dialogsType", true);
                            TLRPC.Message message3 = fc7Var2.k;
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
                                zf4.g(e, true);
                            }
                            om3 om3Var2 = new om3(j6);
                            om3Var2.E2 = new qw1(this, fc7Var2, tL_buttonTypeRequestPeer);
                            zv1Var.presentFragment(om3Var2);
                            return false;
                        }
                        TLRPC.User i3 = getParentFragment() != null ? getParentFragment().i() : pk7.u1(this.R).Z1(Long.valueOf(this.F3));
                        if (i3 != null) {
                            i33.e(getContext(), this.R, i3, (TLRPC.TL_requestPeerTypeCreateBot) tL_buttonTypeRequestPeer.peer_type, false, new pv0(this, fc7Var2, tL_buttonTypeRequestPeer, i3), this.K4, null);
                            return false;
                        }
                    }
                }
                return true;
            }
            TL_keyboard.TL_buttonTypeRequestPoll tL_buttonTypeRequestPoll = (TL_keyboard.TL_buttonTypeRequestPoll) rtb.a(keyboardButtonProto, TL_keyboard.TL_buttonTypeRequestPoll.class);
            Boolean valueOf = (tL_buttonTypeRequestPoll.flags & 1) != 0 ? Boolean.valueOf(tL_buttonTypeRequestPoll.quiz) : null;
            zv1Var.la();
            l51 l51Var = zv1Var.Z1;
            if (l51Var != null) {
                l51Var.b2 = false;
                l51Var.B2.setVisibility(8);
                l51Var.f1(false, valueOf);
                return false;
            }
        }
        return false;
    }

    public final boolean v1() {
        if (this.h7 == 0) {
            return false;
        }
        if (SystemClock.uptimeMillis() < this.h7) {
            return true;
        }
        this.h7 = 0L;
        return false;
    }

    public final void v2() {
        ty1 ty1Var = this.F0;
        boolean z = false;
        d2((ty1Var == null || ty1Var.getLineCount() <= 2 || this.F0.getText() == null || TextUtils.isEmpty(this.F0.getText().toString().trim())) ? false : true);
        ty1 ty1Var2 = this.F0;
        if (ty1Var2 != null && ty1Var2.getLineCount() > 2 && this.F0.getText() != null && !TextUtils.isEmpty(this.F0.getText().toString().trim())) {
            z = true;
        }
        k2(z);
    }

    public boolean w() {
        return false;
    }

    public final void w0() {
        jc7 jc7Var;
        te7 b;
        TLRPC.Chat chat;
        int i;
        te7 b2;
        fc7 fc7Var = this.O2;
        if (fc7Var != null) {
            boolean B5 = fc7Var.B5();
            zv1 zv1Var = this.E3;
            if (B5 && !bf2.z(this.R, 24, fc7.E0(this.O2.k))) {
                if (zv1Var == null || (b2 = zv1Var.z5) == null) {
                    b2 = te7.b(this.O2.k.suggested_post);
                }
                if (!a9b.R(this.R, b2.a)) {
                    if (zv1Var != null) {
                        zv1Var.yc(b2);
                        return;
                    }
                    return;
                }
            }
            if (this.d0 - this.e0 < 0) {
                NumberTextView numberTextView = this.c0;
                if (numberTextView != null) {
                    bm.E3(3.5f, numberTextView, null);
                    try {
                        this.c0.performHapticFeedback(3, 2);
                    } catch (Exception unused) {
                    }
                }
                if (pk7.u1(this.R).P3() || pk7.u1(this.R).n4.w1.f() <= this.e0) {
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
                    bm.h3(new ow1(this, b3), 200L);
                }
            }
            ty1 ty1Var = this.F0;
            CharSequence textToUse = ty1Var == null ? "" : ty1Var.getTextToUse();
            fc7 fc7Var2 = this.O2;
            if (fc7Var2 == null || fc7Var2.D != 19) {
                textToUse = bm.q1(textToUse);
            }
            CharSequence[] charSequenceArr = {textToUse};
            if (TextUtils.isEmpty(charSequenceArr[0])) {
                TLRPC.MessageMedia messageMedia = this.O2.k.media;
                if ((messageMedia instanceof TLRPC.TL_messageMediaWebPage) || (messageMedia instanceof TLRPC.TL_messageMediaEmpty) || messageMedia == null) {
                    bm.E3(-3.0f, this.F0, null);
                    cy0.E.a();
                    return;
                }
            }
            ArrayList Z = uz6.e0(this.R).Z(charSequenceArr, o2(), true);
            if (!TextUtils.equals(charSequenceArr[0], this.O2.v) || ((Z != null && !Z.isEmpty()) || !this.O2.k.entities.isEmpty() || (this.O2.k.media instanceof TLRPC.TL_messageMediaWebPage))) {
                fc7 fc7Var3 = this.O2;
                fc7Var3.y1 = charSequenceArr[0];
                fc7Var3.z1 = Z;
                fc7Var3.A1 = this.N3;
                if (zv1Var != null && (chat = zv1Var.e) != null && (((i = fc7Var3.D) == 0 || i == 19) && !bf2.m(chat))) {
                    fc7 fc7Var4 = this.O2;
                    fc7Var4.A1 = false;
                    TLRPC.Message message = fc7Var4.k;
                    message.flags &= -513;
                    message.media = null;
                } else if (zv1Var == null || (jc7Var = zv1Var.y5) == null) {
                    fc7 fc7Var5 = this.O2;
                    fc7Var5.A1 = false;
                    int i2 = fc7Var5.D;
                    if (i2 == 0 || i2 == 19) {
                        TLRPC.Message message2 = fc7Var5.k;
                        message2.flags |= 512;
                        message2.media = new TLRPC.TL_messageMediaEmpty();
                    }
                } else {
                    if (zv1Var.Z5 instanceof TLRPC.TL_webPagePending) {
                        fc7 fc7Var6 = this.O2;
                        fc7Var6.A1 = false;
                        int i3 = fc7Var6.D;
                        if (i3 == 0 || i3 == 19) {
                            fc7Var6.k.media = new TLRPC.TL_messageMediaEmpty();
                            this.O2.k.flags |= 512;
                        }
                    } else {
                        TLRPC.WebPage webPage = jc7Var.v;
                        fc7 fc7Var7 = this.O2;
                        if (webPage != null) {
                            fc7Var7.A1 = false;
                            TLRPC.Message message3 = fc7Var7.k;
                            message3.flags |= 512;
                            message3.media = new TLRPC.TL_messageMediaWebPage();
                            this.O2.k.media.webpage = zv1Var.y5.v;
                        } else {
                            fc7Var7.A1 = false;
                            int i4 = fc7Var7.D;
                            if (i4 == 0 || i4 == 19) {
                                TLRPC.Message message4 = fc7Var7.k;
                                message4.flags |= 512;
                                message4.media = new TLRPC.TL_messageMediaEmpty();
                            }
                        }
                    }
                    TLRPC.Message message5 = this.O2.k;
                    jc7 jc7Var2 = zv1Var.y5;
                    message5.invert_media = jc7Var2.r;
                    if (jc7Var2.o) {
                        TLRPC.MessageMedia messageMedia2 = message5.media;
                        if (messageMedia2 instanceof TLRPC.TL_messageMediaWebPage) {
                            boolean z = jc7Var2.q;
                            messageMedia2.force_small_media = z;
                            messageMedia2.force_large_media = !z;
                        }
                    }
                }
                if (this.O2.B5()) {
                    nia a = nia.a(fc7.E0(this.O2.k), this.O2.y1.toString());
                    if (zv1Var == null || (b = zv1Var.z5) == null) {
                        b = te7.b(this.O2.k.suggested_post);
                    }
                    a.V = b;
                    a.T = qi3.n(this.O2.k.saved_peer_id);
                    a.G = this.O2.y2();
                    fc7 fc7Var8 = this.O2;
                    a.r = fc7Var8;
                    a.D = fc7Var8;
                    boolean z2 = fc7Var8.I0() instanceof TLRPC.TL_document;
                    fc7 fc7Var9 = this.O2;
                    if (z2) {
                        a.g = (TLRPC.TL_document) fc7Var9.I0();
                        a.b = a.a;
                        a.a = null;
                    } else {
                        TLRPC.MessageMedia messageMedia3 = fc7Var9.k.media;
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
                    pia.B(this.R).q0(a);
                } else {
                    pia B = pia.B(this.R);
                    fc7 fc7Var10 = this.O2;
                    B.s(fc7Var10, null, null, null, null, null, null, null, false, fc7Var10.y2(), null);
                }
            }
            N1(null, null, false);
        }
    }

    public final void w1(in5 in5Var) {
        float f;
        cy1 cy1Var = this.K0;
        if (cy1Var == null || getWidth() == 0) {
            return;
        }
        ty1 ty1Var = this.F0;
        Editable text = ty1Var != null ? ty1Var.getText() : null;
        if (text == null || TextUtils.isEmpty(text.toString().trim())) {
            if (in5Var.W) {
                in5Var.f(true);
                return;
            }
            return;
        }
        getLocationInWindow(this.H6);
        boolean z = cy1Var.getParent() instanceof View;
        int[] iArr = this.I6;
        if (z) {
            ((View) cy1Var.getParent()).getLocationInWindow(iArr);
            iArr[0] = cy1Var.getLeft() + iArr[0];
            iArr[1] = cy1Var.getTop() + iArr[1];
        } else {
            cy1Var.getLocationInWindow(iArr);
        }
        float width = cy1Var.getWidth() / 2.0f;
        RectF rectF = this.J6;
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
        float M = ((iArr[1] - r1[1]) + f) - bm.M(5.0f);
        int max = Math.max(0, Math.min(bm.M(8.0f), (int) Math.floor((getWidth() - f3) - bm.M(28.0f))));
        if (in5Var.getPaddingRight() != max) {
            in5Var.setPadding(bm.M(8.0f), 0, max, 0);
        }
        in5Var.p(1.0f, -((getWidth() - max) - f3));
        float M2 = M - bm.M(200.0f);
        if (Math.abs(in5Var.getTranslationY() - M2) > 0.5f) {
            in5Var.setTranslationY(M2);
        }
    }

    public final void w2() {
        float f = (1.0f - this.A1) * this.y1;
        float V1 = f > 0.0f ? bm.V1(1.0f, 0.6f, f) : 1.0f;
        float f2 = this.r * this.h * V1;
        ux1 ux1Var = this.R0;
        ux1Var.setScaleX(f2);
        ux1Var.setScaleY(this.r * this.h * V1);
        ux1Var.setAlpha((1.0f - f) * this.s * this.n);
    }

    public final void x() {
        if (this.V0.getParent() == null) {
            ghd ghdVar = this.G7;
            ViewGroup viewGroup = this.c2;
            mz1 mz1Var = this.V0;
            if (ghdVar == null) {
                viewGroup.addView(mz1Var);
            } else {
                viewGroup.addView(mz1Var, o6f.c(-1.0f, -1));
            }
        }
    }

    public final void x0(Canvas canvas, boolean z) {
        if (this.i6) {
            int z2 = (int) ho4.z(1.0f, this.m6, p0c.c3.getIntrinsicHeight(), this.I2);
            View view = this.v2;
            if (view != null && view.getVisibility() == 0) {
                z2 = (int) (((1.0f - getTopViewEnterProgress()) * this.v2.getLayoutParams().height) + z2);
            }
            int intrinsicHeight = p0c.c3.getIntrinsicHeight() + z2;
            if (z) {
                p0c.c3.setAlpha((int) (this.m6 * 255.0f));
                p0c.c3.setBounds(0, z2, getMeasuredWidth(), intrinsicHeight);
                p0c.c3.draw(canvas);
            }
            int J0 = J0(p0c.De);
            Paint paint = this.l6;
            paint.setColor(J0);
            canvas.drawRect(0.0f, intrinsicHeight, getWidth(), getHeight(), paint);
        }
    }

    public final void x1() {
        d1c d1cVar = this.e2;
        if (d1cVar != null) {
            boolean z = this.F < 0.05f || d1cVar.getVisibility() != 0 || d1cVar.getAlpha() < 0.05f;
            if (z && this.F >= 0.05f) {
                this.F = 0.0f;
                r2();
            }
            if (z && this.y > bm.M(8.0f)) {
                this.y = bm.M(8.0f);
                r2();
            }
            if (z) {
                d1cVar.setPivotX(d1cVar.getWidth());
                d1cVar.setPivotY(d1cVar.getHeight() / 2.0f);
                d1cVar.setScaleX(0.88f);
                d1cVar.setScaleY(0.88f);
            }
        }
    }

    public final void x2(boolean z) {
        boolean z2;
        boolean z3;
        String str;
        TLRPC.TL_forumTopic tL_forumTopic;
        String str2;
        fc7 fc7Var;
        TLRPC.ReplyMarkup replyMarkup;
        TLRPC.ReplyMarkup replyMarkup2;
        ty1 ty1Var = this.F0;
        if (ty1Var != null) {
            CharSequence charSequence = this.e;
            boolean z4 = false;
            if (charSequence != null) {
                ty1Var.s(charSequence, z);
                ty1 ty1Var2 = this.F0;
                String str3 = this.f;
                rw3 rw3Var = ty1Var2.v0;
                if (rw3Var != null) {
                    if (!wi6.a0 && z) {
                        z4 = true;
                    }
                    rw3Var.t(str3, z4, true);
                    return;
                }
                return;
            }
            if (!this.A0 && !T0()) {
                SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder(" d ".concat(wi6.M0(2131746813, "PlainTextRestrictedHint")));
                spannableStringBuilder.setSpan(new gp2(R.drawable.msg_mini_lock3, 0), 1, 2, 0);
                this.F0.s(spannableStringBuilder, z);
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
            I2();
            zv1 zv1Var = this.E3;
            boolean z5 = zv1Var != null && zv1Var.h4 == 8 && zv1Var.j4;
            long O1 = zv1Var != null ? zv1Var.getMessagesController().O1(zv1Var.a()) : 0L;
            if (O1 > 0) {
                O1 *= getMessagesCount();
            }
            int i2 = zv1Var != null ? zv1Var.h4 : -1;
            if (i2 == 9) {
                this.F0.setHintText(wi6.M0(2131742269, null));
                return;
            }
            if (i2 == 5) {
                if ("hello".equalsIgnoreCase(zv1Var.g4)) {
                    this.F0.setHintText(wi6.M0(2131752742, null));
                    return;
                }
                boolean equalsIgnoreCase = "away".equalsIgnoreCase(zv1Var.g4);
                ty1 ty1Var3 = this.F0;
                if (equalsIgnoreCase) {
                    ty1Var3.setHintText(wi6.M0(2131752811, null));
                    return;
                } else {
                    ty1Var3.setHintText(wi6.M0(2131752647, null));
                    return;
                }
            }
            gp2[] gp2VarArr = this.g7;
            if (z5) {
                this.F0.setHintText(O1 > 0 ? fbb.U0(wi6.a0(null, null, 2131743880, wi6.E((int) O1, ','), gp2VarArr)) : wi6.a0(null, null, 2131743881, new Object[0]));
                gp2 gp2Var = gp2VarArr[0];
                if (gp2Var != null) {
                    gp2Var.H = 0.9f;
                    return;
                }
                return;
            }
            if (this.Q2 != null) {
                this.F0.setHintText(wi6.M0(2131752681, null));
                return;
            }
            fc7 fc7Var2 = this.I3;
            if (fc7Var2 != null && (replyMarkup2 = fc7Var2.k.reply_markup) != null && !TextUtils.isEmpty(replyMarkup2.placeholder)) {
                this.F0.s(this.I3.k.reply_markup.placeholder, z);
                return;
            }
            if (this.O2 != null) {
                this.F0.setHintText(this.P2 ? wi6.M0(2131752536, null) : wi6.M0(2131743405, null));
                return;
            }
            if (O1 > 0) {
                this.F0.setHintText(fbb.a1(false, wi6.a0(null, null, 2131743403, wi6.E((int) O1, ',')), gp2VarArr));
                gp2 gp2Var2 = gp2VarArr[0];
                if (gp2Var2 != null) {
                    gp2Var2.H = 0.9f;
                    return;
                }
                return;
            }
            if (this.Y0 && (fc7Var = this.b3) != null && (replyMarkup = fc7Var.k.reply_markup) != null && !TextUtils.isEmpty(replyMarkup.placeholder)) {
                this.F0.s(this.b3.k.reply_markup.placeholder, z);
                return;
            }
            if (zv1Var != null && zv1Var.S7()) {
                fc7 fc7Var3 = this.J3;
                if (fc7Var3 != null && (tL_forumTopic = fc7Var3.j1) != null && (str2 = tL_forumTopic.title) != null) {
                    this.F0.s(wi6.a0(null, null, 2131743402, str2), z);
                    return;
                }
                TLRPC.TL_forumTopic g = pk7.u1(this.R).j4.g(zv1Var.e.id, 1L);
                if (g == null || (str = g.title) == null) {
                    this.F0.s(wi6.M0(2131743405, null), z);
                    return;
                } else {
                    this.F0.s(wi6.a0(null, null, 2131743402, str), z);
                    return;
                }
            }
            if (qi3.y(this.F3)) {
                TLRPC.Chat M0 = pk7.u1(this.S.a).M0(Long.valueOf(-this.F3));
                TLRPC.ChatFull N0 = pk7.u1(this.S.a).N0(-this.F3);
                z3 = bf2.V(M0);
                z2 = !z3 && bf2.M(M0, N0, false) == (-this.F3);
            } else {
                z2 = false;
                z3 = false;
            }
            if (z2) {
                this.F0.setHintText(wi6.M0(2131745222, "SendAnonymously"));
                return;
            }
            TLRPC.User Z1 = pk7.u1(this.S.a).Z1(Long.valueOf(this.F3));
            if (Z1 != null && Z1.bot_forum_view && !Z1.bot_forum_can_manage_topics && zv1Var != null && !zv1Var.y4) {
                this.F0.setHintText(wi6.M0(2131745217, null));
                return;
            }
            if (zv1Var != null && zv1Var.i8() && !zv1Var.y4) {
                boolean z6 = zv1Var.n4 != null && zv1Var.w4;
                ty1 ty1Var4 = this.F0;
                if (z6) {
                    ty1Var4.setHintText(wi6.M0(2131751961, null));
                    return;
                } else {
                    ty1Var4.setHintText(wi6.M0(2131745853, "Reply"));
                    return;
                }
            }
            if (!z3) {
                this.F0.setHintText(wi6.M0(2131743405, null));
                return;
            }
            boolean z7 = this.V2;
            ty1 ty1Var5 = this.F0;
            if (z7) {
                ty1Var5.s(wi6.M0(2131752248, "ChannelSilentBroadcast"), z);
            } else {
                ty1Var5.s(wi6.M0(2131752415, "ChannelBroadcast"), z);
            }
        }
    }

    @Override // nb4
    public final void y(int i, float f, float f2, ob4 ob4Var) {
        sx1 sx1Var;
        float f3 = 0.0f;
        if (i == 0) {
            z1d z1dVar = this.S1;
            if (z1dVar != null) {
                z1dVar.setVisibleHeight(f);
            }
            if (this.D2 != null) {
                if (this.J1 && this.a6 && (sx1Var = this.f1) != null && sx1Var.getVisibility() == 0) {
                    f3 = -Math.max(0.0f, f - bm.M(44.0f));
                }
                this.c6 = f3;
                this.D2.setTranslationY(f3 + this.d6 + this.O7);
            }
            S();
            T();
        } else if (i == 1) {
            S();
            T();
        } else {
            if (i == 2) {
                kfa kfaVar = this.J0;
                kfaVar.setAlpha(f);
                kfaVar.setScaleX(bm.V1(0.5f, 1.0f, f));
                kfaVar.setScaleY(bm.V1(0.5f, 1.0f, f));
                kfaVar.setVisibility(f <= 0.0f ? 4 : 0);
            } else if (i == 3) {
                float V1 = bm.V1(1.0f, 0.79f, f);
                sx1 sx1Var2 = this.p2;
                sx1Var2.setScaleX(V1);
                sx1Var2.setScaleY(bm.V1(1.0f, 0.79f, f));
                float V12 = bm.V1(0.79f, 1.0f, f);
                ImageView imageView = this.q2;
                imageView.setScaleX(V12);
                imageView.setScaleY(bm.V1(0.79f, 1.0f, f));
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

    public final boolean y0(Canvas canvas, upc upcVar) {
        float f;
        float f2;
        float f3;
        float f4;
        float e = this.E7.e(this.F0.canScrollVertically(-1));
        float e2 = this.F7.e(this.F0.canScrollVertically(1));
        if (e <= 0.0f && e2 <= 0.0f) {
            return ((Boolean) upcVar.run()).booleanValue();
        }
        canvas.saveLayerAlpha(0.0f, 0.0f, this.F0.getX() + this.F0.getMeasuredWidth() + bm.M(5.0f), this.F0.getY() + this.F0.getMeasuredHeight() + bm.M(2.0f), xw7.d4, 31);
        boolean booleanValue = ((Boolean) upcVar.run()).booleanValue();
        canvas.save();
        LinearGradient linearGradient = this.C7;
        Paint paint = this.B7;
        Matrix matrix = this.D7;
        if (e > 0.0f) {
            RectF rectF = bm.P;
            f3 = 255.0f;
            f4 = 16.0f;
            f = 0.0f;
            f2 = 5.0f;
            rectF.set(this.F0.getX() - bm.M(5.0f), (this.F0.getY() + this.I2) - 1.0f, this.F0.getX() + this.F0.getMeasuredWidth() + bm.M(5.0f), this.F0.getY() + this.I2 + bm.M(13.0f));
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
            RectF rectF2 = bm.P;
            rectF2.set(this.F0.getX() - bm.M(f2), (this.F0.getY() + this.F0.getMeasuredHeight()) - bm.M(15.0f), this.F0.getX() + this.F0.getMeasuredWidth() + bm.M(f2), this.F0.getY() + this.F0.getMeasuredHeight() + bm.M(2.0f) + 1.0f);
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

    public final void y1(int i, int i2, CharSequence charSequence, boolean z) {
        if (this.F0 == null) {
            return;
        }
        try {
            SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder(this.F0.getText());
            spannableStringBuilder.replace(i, i2 + i, charSequence);
            if (z) {
                sy3.m(spannableStringBuilder, this.F0.getPaint().getFontMetricsInt(), false, null, 0);
            }
            this.F0.setText(spannableStringBuilder);
            this.F0.setSelection(i + charSequence.length());
        } catch (Exception e) {
            zf4.g(e, true);
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final void y2(int i) {
        ImageView imageView;
        dy1 dy1Var;
        int M;
        dy1 dy1Var2;
        wx1 wx1Var;
        cq3 cq3Var;
        int M2;
        a aVar;
        this.i7 = i;
        if (this.F0 != null) {
            fc7 fc7Var = this.O2;
            if (fc7Var == null || fc7Var.B5()) {
                FrameLayout.LayoutParams layoutParams = (FrameLayout.LayoutParams) this.F0.getLayoutParams();
                int i2 = layoutParams.rightMargin;
                boolean z = this.k6;
                cy1 cy1Var = this.K0;
                if (z && this.R7) {
                    layoutParams.rightMargin = Math.max(0, cy1Var.l() - bm.M(44.0f)) + bm.M(this.m5 ? 50.0f : 2.0f);
                } else if ((i == 1 || i == 2) && !(this.l1 && (cq3Var = this.j1) != null && cq3Var.r())) {
                    wx1 wx1Var2 = this.m2;
                    if (wx1Var2 == null || wx1Var2.getVisibility() != 0 || (dy1Var2 = this.y2) == null || dy1Var2.getVisibility() != 0 || (wx1Var = this.g2) == null || wx1Var.getVisibility() != 0) {
                        wx1 wx1Var3 = this.m2;
                        if ((wx1Var3 == null || wx1Var3.getVisibility() != 0) && (((imageView = this.x2) == null || imageView.getVisibility() != 0) && ((dy1Var = this.y2) == null || dy1Var.getTag() == null))) {
                            M = bm.M(50.0f);
                            layoutParams.rightMargin = M;
                        } else {
                            M = bm.M(98.0f);
                            layoutParams.rightMargin = M;
                        }
                    } else {
                        M = bm.M(146.0f);
                        layoutParams.rightMargin = M;
                    }
                    if (this.m5) {
                        layoutParams.rightMargin = bm.M(48.0f) + M;
                    }
                } else {
                    dy1 dy1Var3 = this.y2;
                    if (dy1Var3 == null || dy1Var3.getTag() == null) {
                        layoutParams.rightMargin = bm.M(2.0f);
                    } else {
                        layoutParams.rightMargin = bm.M(50.0f);
                    }
                }
                if (k0() && this.u3) {
                    ty1 ty1Var = this.F0;
                    View view = ty1Var == null ? null : (View) ty1Var.getParent();
                    if (view == null || view.getWidth() == 0 || (aVar = this.a1) == null || aVar.getWidth() == 0) {
                        M2 = bm.M(28.0f);
                    } else {
                        sx1 sx1Var = this.p2;
                        if (sx1Var != null && sx1Var.getWidth() > 0 && view.getParent() == sx1Var.getParent() && aVar.getParent() == sx1Var) {
                            M2 = Math.max(bm.M(2.0f), Math.round((view.getWidth() + view.getLeft()) - ((((aVar.getWidth() / 2.0f) + (aVar.getLeft() + sx1Var.getLeft())) - bm.O(41.0f)) - bm.M(8.0f))));
                        } else if (view.isAttachedToWindow() && aVar.isAttachedToWindow()) {
                            view.getLocationInWindow(new int[2]);
                            aVar.getLocationInWindow(new int[2]);
                            M2 = Math.max(bm.M(2.0f), Math.round((view.getWidth() + r2[0]) - ((((aVar.getWidth() / 2.0f) + (r3[0] - aVar.getTranslationX())) - bm.O(41.0f)) - bm.M(8.0f))));
                        } else {
                            M2 = bm.M(28.0f);
                        }
                    }
                    layoutParams.rightMargin = M2;
                }
                layoutParams.rightMargin = Math.max(layoutParams.rightMargin, Math.max(0, cy1Var.l() - bm.M(44.0f)));
                cy1 cy1Var2 = this.u2;
                if (cy1Var2 != null && cy1Var2.getVisibility() == 0) {
                    layoutParams.rightMargin = Math.max(layoutParams.rightMargin, Math.max(0, this.u2.l() - bm.M(44.0f)));
                }
                if (i2 != layoutParams.rightMargin) {
                    this.F0.setLayoutParams(layoutParams);
                }
                sx1 sx1Var2 = this.f1;
                if (sx1Var2 != null) {
                    FrameLayout.LayoutParams layoutParams2 = (FrameLayout.LayoutParams) sx1Var2.getLayoutParams();
                    layoutParams2.rightMargin = this.O2 == null ? o40.d(44.0f, cy1Var.l(), 0) : 0;
                    this.f1.setLayoutParams(layoutParams2);
                }
            }
        }
    }

    public final boolean z(boolean z) {
        return SystemClock.uptimeMillis() < this.z7 || z || this.Q3 != null || X0() || N2();
    }

    /* JADX WARN: Removed duplicated region for block: B:41:0x01f9  */
    /* JADX WARN: Removed duplicated region for block: B:43:0x0238  */
    /* JADX WARN: Removed duplicated region for block: B:46:0x023b  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void z0(FrameLayout frameLayout, Canvas canvas, float f, float f2, float f3, float f4) {
        qm0 qm0Var;
        vg9 vg9Var = this.i1;
        float trimProgress = (vg9Var == null || !this.J1) ? 0.0f : vg9Var.getTrimProgress();
        if (trimProgress <= 0.0f || this.i1.getVisibility() != 0) {
            return;
        }
        vg9 vg9Var2 = this.i1;
        if (vg9Var2.S0 == null && f4 > f3) {
            vg9Var2.getLocationInWindow(this.u5);
            float trimHandleX = this.i1.getTrimHandleX() + r10[0];
            float O = bm.O(6.0f);
            float O2 = bm.O(11.0f);
            float trimWindowTop = ((this.i1.getTrimWindowTop() + r10[1]) - bm.O(4.0f)) - O;
            q1d q1dVar = this.r1;
            qm0 qm0Var2 = null;
            h1d h1dVar = q1dVar != null ? q1dVar.O : null;
            float fieldBottomInWindow = h1dVar != null ? h1dVar.getFieldBottomInWindow() : Float.NaN;
            if (!Float.isNaN(fieldBottomInWindow) && trimWindowTop < bm.O(2.0f) + fieldBottomInWindow && trimWindowTop > fieldBottomInWindow - bm.O(40.0f)) {
                trimWindowTop = Math.min(bm.O(2.0f) + fieldBottomInWindow, (trimWindowTop + O) - bm.O(2.0f));
            }
            String trimBubbleText = this.i1.getTrimBubbleText();
            float M = bm.M(13.0f);
            TextPaint textPaint = this.o5;
            textPaint.setTextSize(M);
            textPaint.setTypeface(bm.r1("fonts/rmedium.ttf"));
            textPaint.setColor(-1);
            float measureText = textPaint.measureText(trimBubbleText);
            float O3 = bm.O(23.0f) + measureText;
            float O4 = bm.O(29.0f);
            float max = Math.max(bm.M(8.0f), Math.min((bm.q.x - bm.M(8.0f)) - O3, trimHandleX - (O3 / 2.0f)));
            RectF rectF = this.t5;
            rectF.set(max, trimWindowTop - O4, max + O3, trimWindowTop);
            float i = Utilities.i(trimHandleX, rectF.right - bm.M(16.0f), rectF.left + bm.M(16.0f));
            this.r5.rewind();
            float f5 = O4 / 2.0f;
            this.r5.addRoundRect(rectF, f5, f5, Path.Direction.CW);
            this.s5.rewind();
            float f6 = i - O2;
            this.s5.moveTo(f6, trimWindowTop - bm.O(2.0f));
            this.s5.lineTo(f6, trimWindowTop);
            float f7 = trimWindowTop + O;
            float f8 = trimWindowTop;
            this.s5.cubicTo(i - bm.O(6.5f), f8, i - bm.O(3.2f), f7, i, f7);
            Path path = this.s5;
            float O5 = bm.O(3.2f) + i;
            float O6 = bm.O(6.5f) + i;
            float f9 = i + O2;
            path.cubicTo(O5, f7, O6, f8, f9, f8);
            this.s5.lineTo(f9, f8 - bm.O(2.0f));
            this.s5.close();
            this.r5.op(this.s5, Path.Op.UNION);
            canvas.save();
            canvas.translate(-f, -f2);
            canvas.clipRect(-100000.0f, f3, 100000.0f, f4);
            float V1 = bm.V1(0.8f, 1.0f, trimProgress);
            canvas.scale(V1, V1, i, f7);
            canvas.translate(0.0f, (1.0f - trimProgress) * bm.M(6.0f));
            sm0 sm0Var = this.K1;
            if (sm0Var != null) {
                boolean z = frameLayout != this;
                qm0Var2 = z ? this.w5 : this.x5;
                if (qm0Var2 == null) {
                    qm0Var = sm0Var.c(frameLayout, this.y5, false);
                    qm0Var.s(0.0f);
                    qm0Var.X = 0.0f;
                    if (z) {
                        this.w5 = qm0Var;
                    } else {
                        this.x5 = qm0Var;
                    }
                    if (qm0Var != null) {
                        canvas.save();
                        canvas.clipPath(this.r5);
                        canvas.translate(f, f2);
                        qm0Var.setBounds((int) Math.floor(rectF.left - f), (int) Math.floor(rectF.top - f2), (int) Math.ceil(rectF.right - f), (int) Math.ceil(f7 - f2));
                        qm0Var.setAlpha((int) (trimProgress * 255.0f));
                        qm0Var.draw(canvas);
                        canvas.restore();
                    }
                    int p1 = p0c.p1((qm0Var == null ? 0.5f : 0.6f) * trimProgress, -16777216);
                    Paint paint = this.p5;
                    paint.setColor(p1);
                    canvas.drawPath(this.r5, paint);
                    Paint.Style style = Paint.Style.STROKE;
                    Paint paint2 = this.q5;
                    paint2.setStyle(style);
                    paint2.setStrokeWidth(bm.O(0.66f));
                    paint2.setColor(p0c.p1(0.16f * trimProgress, -1));
                    canvas.drawPath(this.r5, paint2);
                    textPaint.setAlpha((int) (trimProgress * 255.0f));
                    canvas.drawText(trimBubbleText, rectF.centerX() - (measureText / 2.0f), rectF.centerY() - ((textPaint.ascent() + textPaint.descent()) / 2.0f), textPaint);
                    canvas.restore();
                }
            }
            qm0Var = qm0Var2;
            if (qm0Var != null) {
            }
            int p12 = p0c.p1((qm0Var == null ? 0.5f : 0.6f) * trimProgress, -16777216);
            Paint paint3 = this.p5;
            paint3.setColor(p12);
            canvas.drawPath(this.r5, paint3);
            Paint.Style style2 = Paint.Style.STROKE;
            Paint paint22 = this.q5;
            paint22.setStyle(style2);
            paint22.setStrokeWidth(bm.O(0.66f));
            paint22.setColor(p0c.p1(0.16f * trimProgress, -1));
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
        ay1 ay1Var = this.c1;
        if (ay1Var != null) {
            ay1Var.setVisibility(0);
        }
        this.Z2 = true;
        Y0();
        G();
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

    /* JADX WARN: Code restructure failed: missing block: B:29:0x00a5, code lost:
    
        if (pk7.u1(r14.R).a4.getBoolean("show_gift_for_" + r14.E3.a(), true) == false) goto L33;
     */
    /* JADX WARN: Code restructure failed: missing block: B:57:0x00db, code lost:
    
        if (pk7.u1(r14.R).a4.getBoolean(java.util.Calendar.getInstance().get(1) + "show_gift_for_" + r14.E3.a(), true) == false) goto L37;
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
    public final void z2(boolean z) {
        boolean z2;
        k0c k0cVar;
        in5 in5Var;
        TLRPC.UserFull userFull = getParentFragment() == null ? null : getParentFragment().v8;
        TLRPC.UserFull a2 = pk7.u1(this.R).a2(znc.h(this.R).e());
        TLRPC.User i = getParentFragment() == null ? null : getParentFragment().i();
        byte b = 1;
        if (!pk7.u1(this.R).Q3() && getParentFragment() != null && i != null) {
            boolean z3 = l21.a;
            if ((!moc.D(i) || (a2 != null && a2.display_gifts_button)) && !moc.v(i) && !pk7.L2(i) && userFull != null) {
                if (!i.premium && pk7.u1(this.R).n4.R0.f && pk7.u1(this.R).n4.Q0.f) {
                }
                if (yk0.e(userFull.birthday)) {
                }
                if (!userFull.display_gifts_button) {
                    if (a2 != null) {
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
                if (zv1Var != null && zv1Var.h4 == 0) {
                    z2 = true;
                    if (!z2 && (in5Var = this.M) != null) {
                        in5Var.f(true);
                    }
                    if (z2 && this.z2 == null) {
                        return;
                    }
                    k0cVar = this.K4;
                    if (this.z2 == null && this.E3 != null) {
                        wx1 wx1Var = new wx1(this, getContext(), b);
                        this.z2 = wx1Var;
                        wx1Var.setImageResource(R.drawable.msg_input_gift);
                        r1c.s(this.z2, p0c.Fl, k0cVar, PorterDuff.Mode.MULTIPLY);
                        this.z2.setVisibility(8);
                        this.z2.setContentDescription(wi6.M0(2131749399, null));
                        this.z2.setScaleType(ImageView.ScaleType.CENTER);
                        wx1 wx1Var2 = this.z2;
                        int i2 = p0c.c6;
                        r1c.R(wx1Var2, p0c.d0(J0(i2), 1, -1), null, r1c.M(i2), k0cVar);
                        this.e2.addView(this.z2, 0, o6f.e(44, 44, 21));
                        this.z2.setOnClickListener(new rw1(this, (byte) 21));
                    }
                    bm.W3(this.z2, z2, 1.0f, true, 1.0f, z, new sw1(this, (byte) 7));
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
            in5Var.f(true);
        }
        if (z2) {
        }
        k0cVar = this.K4;
        if (this.z2 == null) {
            wx1 wx1Var3 = new wx1(this, getContext(), b);
            this.z2 = wx1Var3;
            wx1Var3.setImageResource(R.drawable.msg_input_gift);
            r1c.s(this.z2, p0c.Fl, k0cVar, PorterDuff.Mode.MULTIPLY);
            this.z2.setVisibility(8);
            this.z2.setContentDescription(wi6.M0(2131749399, null));
            this.z2.setScaleType(ImageView.ScaleType.CENTER);
            wx1 wx1Var22 = this.z2;
            int i22 = p0c.c6;
            r1c.R(wx1Var22, p0c.d0(J0(i22), 1, -1), null, r1c.M(i22), k0cVar);
            this.e2.addView(this.z2, 0, o6f.e(44, 44, 21));
            this.z2.setOnClickListener(new rw1(this, (byte) 21));
        }
        bm.W3(this.z2, z2, 1.0f, true, 1.0f, z, new sw1(this, (byte) 7));
        if (z2) {
        }
    }

    @Override // lrb
    public zw3 getEditField() {
        return this.F0;
    }

    @Override // lrb
    public zv1 getParentFragment() {
        return this.E3;
    }

    public void Y0() {
    }

    public void F0(Menu menu) {
    }

    public void f1(float f) {
    }

    public void h1(int i, int i2) {
    }

    @Override // nb4
    public final void o0(float f, int i) {
    }
}
