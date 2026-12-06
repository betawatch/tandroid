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

/* compiled from: r8-map-id-5de51eeb0a9f20d882ec678c342273d82081a8075cb4f410cfa24668f2c1617a */
/* loaded from: classes2.dex */
public class ChatActivityEnterView extends FrameLayout implements ut7, jua, fcb, pmb, wa4, kvb {
    public static long V7;
    public static final /* synthetic */ int W7 = 0;
    public boolean A0;
    public float A1;
    public boolean A2;
    public int A3;
    public final Paint A4;
    public kz1 A5;
    public boolean A6;
    public long A7;
    public boolean B0;
    public int B1;
    public AnimatorSet B2;
    public boolean B3;
    public Drawable B4;
    public AnimatorSet B5;
    public boolean B6;
    public float B7;
    public final HashMap C0;
    public final SparseArray C1;
    public RecordCircle C2;
    public final int[] C3;
    public Drawable C4;
    public boolean C5;
    public ky1 C6;
    public final Paint C7;
    public boolean D0;
    public boolean D1;
    public l D2;
    public final Activity D3;
    public Drawable D4;
    public d99 D5;
    public long D6;
    public final LinearGradient D7;
    public float E;
    public boolean E0;
    public boolean E1;
    public final hy1 E2;
    public final gw1 E3;
    public Drawable E4;
    public d99 E5;
    public long E6;
    public final Matrix E7;
    public float F;
    public az1 F0;
    public long F1;
    public final Paint F2;
    public long F3;
    public Drawable F4;
    public ValueAnimator F5;
    public uk5 F6;
    public final zm F7;
    public float G;
    public final i02 G0;
    public n63 G1;
    public byte G2;
    public boolean G3;
    public final RectF G4;
    public float G5;
    public boolean G6;
    public final zm G7;
    public float H;
    public int H0;
    public long H1;
    public tw1 H2;
    public byte H3;
    public final Rect H4;
    public float H5;
    public final int[] H6;
    public fbd H7;
    public float I;
    public tw1 I0;
    public boolean I1;
    public int I2;
    public k97 I3;
    public final Rect I4;
    public long I5;
    public final int[] I6;
    public b12 I7;
    public float J;
    public final rba J0;
    public boolean J1;
    public yh9 J2;
    public k97 J3;
    public Drawable J4;
    public int J5;
    public final RectF J6;
    public final xa4 J7;
    public boolean K;
    public final iy1 K0;
    public nm0 K1;
    public Editable K2;
    public vv1 K3;
    public final nvb K4;
    public float K5;
    public mp3 K6;
    public final in0 K7;
    public TLRPC.UserFull L;
    public int L0;
    public lm0 L1;
    public boolean L2;
    public k97 L3;
    public final boolean L4;
    public b3b L5;
    public final RectF L6;
    public final in0 L7;
    public uk5 M;
    public kb7 M0;
    public lm0 M1;
    public boolean M2;
    public TLRPC.WebPage M3;
    public final ky1 M4;
    public float M5;
    public zvc M6;
    public final in0 M7;
    public uk5 N;
    public long N0;
    public final Paint N1;
    public boolean N2;
    public boolean N3;
    public final xx1 N4;
    public long N5;
    public final RectF N6;
    public float N7;
    public uk5 O;
    public uy1 O0;
    public float O1;
    public k97 O2;
    public e02 O3;
    public final xx1 O4;
    public Bitmap O5;
    public String O6;
    public float O7;
    public boolean P;
    public ActionBarPopupWindow$ActionBarPopupWindowLayout P0;
    public ValueAnimator P1;
    public boolean P2;
    public wz1 P3;
    public final xx1 P4;
    public float P5;
    public long P6;
    public float P7;
    public boolean Q;
    public final ImageView Q0;
    public final int[] Q1;
    public TL_account.TL_businessChatLink Q2;
    public TLRPC.TL_document Q3;
    public final xx1 Q4;
    public float Q5;
    public ux3 Q6;
    public final int[] Q7;
    public int R;
    public final ay1 R0;
    public final int[] R1;
    public zz1 R2;
    public String R3;
    public final xx1 R4;
    public float R5;
    public boolean R6;
    public final int[] R7;
    public k5 S;
    public final ImageView S0;
    public bwc S1;
    public TLRPC.ChatFull S2;
    public k97 S3;
    public boolean S4;
    public float S5;
    public boolean S6;
    public boolean S7;
    public boolean T;
    public cy1 T0;
    public boolean T1;
    public boolean T2;
    public lmc T3;
    public long T4;
    public float T5;
    public float T6;
    public int T7;
    public int U;
    public boolean U0;
    public float U1;
    public int U2;
    public boolean U3;
    public float U4;
    public float U5;
    public ValueAnimator U6;
    public int U7;
    public jb V;
    public tz1 V0;
    public ValueAnimator V1;
    public boolean V2;
    public boolean V3;
    public float V4;
    public float V5;
    public byte V6;
    public mx1 W;
    public AnimatorSet W0;
    public final uc W1;
    public boolean W2;
    public boolean W3;
    public float W4;
    public float W5;
    public boolean W6;
    public boolean X0;
    public long X1;
    public boolean X2;
    public k97 X3;
    public float X4;
    public boolean X5;
    public int X6;
    public boolean Y0;
    public boolean Y1;
    public boolean Y2;
    public TL_keyboard.KeyboardButtonProto Y3;
    public float Y4;
    public boolean Y5;
    public final tw1 Y6;
    public k02 Z0;
    public SlideTextView Z1;
    public boolean Z2;
    public boolean Z3;
    public float Z4;
    public final Paint Z5;
    public final ky1 Z6;
    public int a;
    public qk1 a0;
    public final a a1;
    public g02 a2;
    public boolean a3;
    public boolean a4;
    public float a5;
    public boolean a6;
    public ValueAnimator a7;
    public boolean b;
    public boolean b0;
    public boolean b1;
    public final kua b2;
    public k97 b3;
    public boolean b4;
    public float b5;
    public final tw1 b6;
    public boolean b7;
    public c8 c;
    public NumberTextView c0;
    public final gy1 c1;
    public ViewGroup c2;
    public TLRPC.TL_replyKeyboardMarkup c3;
    public boolean c4;
    public float c5;
    public float c6;
    public d99 c7;
    public LinearLayout d;
    public int d0;
    public boolean d1;
    public int d2;
    public int d3;
    public int d4;
    public float d5;
    public float d6;
    public final float[] d7;
    public CharSequence e;
    public int e0;
    public b6 e1;
    public final gwb e2;
    public boolean e3;
    public boolean e4;
    public float e5;
    public float e6;
    public final float[] e7;
    public String f;
    public f63 f0;
    public yx1 f1;
    public ViewPropertyAnimator f2;
    public PowerManager.WakeLock f3;
    public boolean f4;
    public float f5;
    public float f6;
    public final int[] f7;
    public Runnable g0;
    public poc g1;
    public final cy1 g2;
    public AnimatorSet g3;
    public final ky1 g4;
    public boolean g5;
    public float g6;
    public boolean g7;
    public float h;
    public boolean h0;
    public g99 h1;
    public final rc h2;
    public AnimatorSet h3;
    public final jg0 h4;
    public long h5;
    public boolean h6;
    public mx1 h7;
    public boolean i0;
    public wc9 i1;
    public final ImageView i2;
    public AnimatorSet i3;
    public final wy1 i4;
    public boolean i5;
    public boolean i6;
    public final ro2[] i7;
    public String j0;
    public ip3 j1;
    public final ImageView j2;
    public AnimatorSet j3;
    public final b j4;
    public boolean j5;
    public boolean j6;
    public long j7;
    public String k0;
    public boolean k1;
    public float k2;
    public byte k3;
    public final e k4;
    public int k5;
    public boolean k6;
    public byte k7;
    public kw1 l0;
    public boolean l1;
    public ImageView l2;
    public boolean l3;
    public final Paint l4;
    public long l5;
    public final Paint l6;
    public byte l7;
    public hq0 m0;
    public boolean m1;
    public cy1 m2;
    public int m3;
    public boolean m4;
    public boolean m5;
    public float m6;
    public boolean m7;
    public float n;
    public xy1 n0;
    public boolean n1;
    public final yx1 n2;
    public int n3;
    public boolean n4;
    public ValueAnimator n5;
    public boolean n6;
    public long n7;
    public gq0 o0;
    public boolean o1;
    public final yx1 o2;
    public boolean o3;
    public boolean o4;
    public final TextPaint o5;
    public final tw1 o6;
    public Paint o7;
    public boolean p0;
    public Drawable p1;
    public final yx1 p2;
    public int p3;
    public boolean p4;
    public final Paint p5;
    public c8 p6;
    public Paint p7;
    public hfa q0;
    public final tw1 q1;
    public final ImageView q2;
    public final boolean q3;
    public AnimatorSet q4;
    public final Paint q5;
    public ArrayList q6;
    public boolean q7;
    public float r;
    public py1 r0;
    public svc r1;
    public yq9 r2;
    public long r3;
    public float r4;
    private final Path r5;
    public boolean r6;
    public int r7;
    public float s;
    public tw1 s0;
    public boolean s1;
    public boolean s2;
    public float s3;
    public int s4;
    private final Path s5;
    public View s6;
    public int s7;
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
    public iy1 u2;
    public boolean u3;
    public AnimatedArrowDrawable u4;
    public final int[] u5;
    public boolean u6;
    public boolean u7;
    public tw1 v0;
    public float v1;
    public View v2;
    public int v3;
    public boolean v4;
    public final int[] v5;
    public boolean v6;
    public uz v7;
    public boolean w;
    public ValueAnimator w0;
    public float w1;
    public qz1 w2;
    public boolean w3;
    public boolean w4;
    public lm0 w5;
    public xz4 w6;
    public sy5 w7;
    public Runnable x;
    public float x0;
    public boolean x1;
    public final ImageView x2;
    public boolean x3;
    public boolean x4;
    public lm0 x5;
    public nc x6;
    public int x7;
    public float y;
    public boolean y0;
    public float y1;
    public jy1 y2;
    public boolean y3;
    public final g y4;
    public final zj5 y5;
    public yp3 y6;
    public int y7;
    public boolean z0;
    public float z1;
    public cy1 z2;
    public boolean z3;
    public final io z4;
    public boolean z5;
    public int z6;
    public qm6 z7;

    /* compiled from: r8-map-id-5de51eeb0a9f20d882ec678c342273d82081a8075cb4f410cfa24668f2c1617a */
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
        public final kl0 h;
        public float h0;
        public float i0;
        public final kl0 n;
        public final float r;
        public final float s;
        public final RectF w;
        public boolean x;
        public final m y;

        public RecordCircle(Context context) {
            super(context);
            kl0 kl0Var = new kl0(11, 360928);
            this.h = kl0Var;
            kl0 kl0Var2 = new kl0(12, 360928);
            this.n = kl0Var2;
            this.r = ul.O(41.0f);
            this.s = ul.M(30.0f);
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
            gpc.l(this, mVar);
            kl0Var.a = ul.M(47.0f);
            kl0Var.b = ul.M(55.0f);
            kl0Var.b();
            kl0Var2.a = ul.M(47.0f);
            kl0Var2.b = ul.M(55.0f);
            kl0Var2.b();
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
            return i < 0.5f ? pvb.C(i, 4.0f, i, i) : 1.0f - (((float) Math.pow((i * (-2.0f)) + 2.0f, 3.0d)) / 2.0f);
        }

        public static float g(float f) {
            float i = 1.0f - Utilities.i(f, 1.0f, 0.0f);
            return iq1.h(i, i, i, 1.0f);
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
            nvb nvbVar = chatActivityEnterView.K4;
            if (chatActivityEnterView.D4 != null) {
                return;
            }
            Drawable mutate = getResources().getDrawable(R.drawable.input_mic_pressed).mutate();
            chatActivityEnterView.D4 = mutate;
            int i = svb.Tf;
            PorterDuff.Mode mode = PorterDuff.Mode.MULTIPLY;
            qwb.x(this, mutate, i, nvbVar, mode);
            Drawable mutate2 = getResources().getDrawable(R.drawable.input_video_pressed).mutate();
            chatActivityEnterView.E4 = mutate2;
            qwb.x(this, mutate2, i, nvbVar, mode);
            Drawable mutate3 = getResources().getDrawable(R.drawable.send_plane_24).mutate();
            chatActivityEnterView.F4 = mutate3;
            qwb.x(this, mutate3, i, nvbVar, mode);
            Drawable mutate4 = getResources().getDrawable(R.drawable.input_mic).mutate();
            chatActivityEnterView.B4 = mutate4;
            int i2 = svb.Ll;
            qwb.x(this, mutate4, i2, nvbVar, mode);
            Drawable mutate5 = getResources().getDrawable(R.drawable.input_video).mutate();
            chatActivityEnterView.C4 = mutate5;
            qwb.x(this, mutate5, i2, nvbVar, mode);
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
                        drawable.setAlpha(yt7.d4);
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
            float min = Math.min(measuredHeight - y, ul.M(32.0f));
            float f16 = (y + measuredHeight) / 2.0f;
            float O = ul.O(19.0f);
            float[] fArr = this.a0;
            boolean H0 = chatActivityEnterView.H0(fArr);
            int[] iArr5 = this.V;
            if (H0) {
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
                    f4 = ((aVar.getWidth() + (r9[0] - iArr5[0])) - ul.O(3.0f)) - O;
                    f5 = ((aVar.getHeight() + (r9[1] - iArr5[1])) - ul.O(3.0f)) - O;
                }
                z = false;
            }
            float f18 = f(f13 / 0.62f);
            float f19 = f13 - 0.5f;
            float max = 0.56f * Math.max(0.0f, f19);
            float k = k(max, 5.2f);
            float k2 = k(max - 0.02f, 4.4f);
            float f20 = ((0.07f * k * (1.0f - f(f19 / 0.32f))) + 1.0f) * ul.T1(f3, O, f18);
            float T1 = ul.T1(f, f4, f18);
            float T12 = ul.T1(f2, f5, f18);
            float g = g(f13 / 0.58f);
            float f21 = f13 / 0.5f;
            float B = pvb.B(k2, 0.09f, 1.0f, ul.T1(Math.min(min, f20 * 1.1f) * 0.8f, min, g(f21)));
            float M = ul.M(16.0f);
            if (f13 < 0.5f) {
                f6 = B;
                cos = ul.T1(T1 - (f20 * 0.35f), x2 - M, g(f21));
            } else {
                f6 = B;
                cos = x2 - (M * ((float) (Math.cos(((max * 3.141592653589793d) * 2.0d) * 2.6d) * Math.exp((-max) * 13.0f))));
            }
            float T13 = ul.T1((T1 - (f20 * 0.35f)) - f6, x, f((f13 - 0.16f) / 0.6f)) - (ul.M(5.0f) * k2);
            float T14 = ul.T1(T12, f16, g);
            float min2 = Math.min(T13, cos - f6);
            float f22 = f6 / 2.0f;
            RectF rectF = this.U;
            rectF.set(min2, T14 - f22, cos, T14 + f22);
            int f23 = qo2.f(f((f13 - 0.6f) / 0.4f), chatActivityEnterView.I0(svb.Uf), chatActivityEnterView.I0(svb.Pe));
            Paint paint3 = this.T;
            paint3.setColor(f23);
            paint3.setAlpha((int) (this.E * 1.0f));
            this.S.rewind();
            Path path = this.S;
            Path.Direction direction = Path.Direction.CW;
            path.addCircle(T1, T12, f20, direction);
            float f24 = cos - f22;
            if (f13 < 0.5f) {
                paint = paint3;
                float max2 = Math.max(ul.O(0.6f), 0.85f * f22 * ((float) Math.pow(1.0d - Math.pow(f21, 1.4d), 1.2d)));
                Path path2 = this.S;
                float f25 = T1 - f24;
                if (f25 <= 0.0f) {
                    iArr = iArr3;
                    iArr2 = iArr4;
                    f7 = T1;
                    f8 = T12;
                } else {
                    double i = (Utilities.i(1.0f - (((f25 - f22) - f20) / (f22 + f20)), 1.0f, 0.15f) * 45.0f) + 25.0f;
                    float radians = (float) Math.toRadians(i);
                    float radians2 = (float) Math.toRadians(i);
                    double d = radians;
                    float cos2 = (((float) Math.cos(d)) * f22) + f24;
                    float sin = T14 - (((float) Math.sin(d)) * f22);
                    f8 = T12;
                    float sin2 = (((float) Math.sin(d)) * f22) + T14;
                    double d2 = radians2;
                    float cos3 = T1 - (((float) Math.cos(d2)) * f20);
                    iArr2 = iArr4;
                    float sin3 = f8 - (((float) Math.sin(d2)) * f20);
                    f7 = T1;
                    float sin4 = (((float) Math.sin(d2)) * f20) + f8;
                    float f26 = (cos2 + cos3) / 2.0f;
                    float f27 = (T14 + f8) / 2.0f;
                    path2.moveTo(cos2, sin);
                    float f28 = f27 - max2;
                    iArr = iArr3;
                    path2.cubicTo(ul.T1(cos2, f26, 0.55f), ul.T1(sin, f28, 0.9f), ul.T1(f26, cos2, 0.3f), f28, f26, f28);
                    path2.cubicTo(ul.T1(f26, cos3, 0.3f), f28, ul.T1(cos3, f26, 0.55f), ul.T1(sin3, f28, 0.9f), cos3, sin3);
                    path2.lineTo(cos3, sin4);
                    float f29 = f27 + max2;
                    path2.cubicTo(ul.T1(cos3, f26, 0.55f), ul.T1(sin4, f29, 0.9f), ul.T1(f26, cos3, 0.3f), f29, f26, f29);
                    path2.cubicTo(ul.T1(f26, cos2, 0.3f), f29, ul.T1(cos2, f26, 0.55f), ul.T1(sin2, f29, 0.9f), cos2, sin2);
                    path2.close();
                }
            } else {
                iArr = iArr3;
                iArr2 = iArr4;
                f7 = T1;
                f8 = T12;
                paint = paint3;
            }
            boolean z2 = f13 >= 0.5f;
            RectF rectF2 = this.w;
            if (z2) {
                getLocationInWindow(iArr2);
                chatActivityEnterView.i1.getLocationInWindow(iArr);
                rectF2.set(rectF);
                rectF2.offset(r2[0] - r9[0], r2[1] - r9[1]);
                wc9 wc9Var = chatActivityEnterView.i1;
                float g2 = (g(f19 / 0.5f) * 0.65f) + 0.35f;
                wc9Var.Q.set(rectF2);
                wc9Var.R = g2;
                wc9Var.invalidate();
            } else {
                this.S.addRoundRect(rectF, f22, f22, direction);
                wc9 wc9Var2 = chatActivityEnterView.i1;
                wc9Var2.Q.set(rectF);
                wc9Var2.R = -1.0f;
                wc9Var2.invalidate();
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
                    centerX = ul.T1(centerX, f33, f12);
                    f32 = ul.T1(f32, f34, f12);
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
                wc9 wc9Var3 = chatActivityEnterView.i1;
                wc9Var3.Q.set(rectF2);
                wc9Var3.R = f11;
                wc9Var3.invalidate();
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
            chatActivityEnterView.X0();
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
            int i = svb.Uf;
            paint.setColor(chatActivityEnterView.I0(i));
            this.h.d.setColor(qo2.o(chatActivityEnterView.I0(i), 38));
            this.n.d.setColor(qo2.o(chatActivityEnterView.I0(i), 76));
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
            tb2 F0;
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
            wc9 wc9Var;
            wc9 wc9Var2;
            boolean z2;
            float A;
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
                int i5 = ChatActivityEnterView.W7;
                Paint paint4 = chatActivityEnterView.Z5;
                if (chatActivityEnterView.X5) {
                    if (chatActivityEnterView.O5 != null) {
                        float currentAnimationTimeMillis = (chatActivityEnterView.M5 != 0.0f ? AnimationUtils.currentAnimationTimeMillis() - chatActivityEnterView.N5 : chatActivityEnterView.T5) / 1000.0f;
                        float i6 = Utilities.i((currentAnimationTimeMillis - 0.04f) / (chatActivityEnterView.M5 != 0.0f ? 0.12f : 0.2f), 1.0f, 0.0f);
                        float T1 = ul.T1(chatActivityEnterView.R5, chatActivityEnterView.S5, i6);
                        if (i6 < 1.0f) {
                            canvas.save();
                            canvas.translate(Math.min(currentAnimationTimeMillis, 0.09f) * chatActivityEnterView.M5, 0.0f);
                            canvas.clipRect(T1, chatActivityEnterView.Q5, chatActivityEnterView.P5 + chatActivityEnterView.O5.getWidth(), chatActivityEnterView.Q5 + chatActivityEnterView.O5.getHeight());
                            paint4.setAlpha((int) ((1.0f - ChatActivityEnterView.S2(0.015f, 0.09f, currentAnimationTimeMillis)) * 255.0f));
                            canvas.drawBitmap(chatActivityEnterView.O5, chatActivityEnterView.P5, chatActivityEnterView.Q5, paint4);
                            canvas.restore();
                        }
                    }
                    b3b b3bVar = chatActivityEnterView.L5;
                    if (b3bVar != null && b3bVar.b(canvas, 1.0f)) {
                        invalidate();
                    }
                }
                this.d = System.currentTimeMillis();
                return;
            }
            int measuredWidth = getMeasuredWidth() - ul.N(26.0f);
            int M2 = (int) (ul.M(170.0f) + 0.0f);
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
            float interpolation = chatActivityEnterView.i5 ? n63.g.getInterpolation(1.0f - chatActivityEnterView.X4) * 0.7f : (chatActivityEnterView.X4 * 0.3f) + 0.7f;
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
                        B = gu2.B(f41, 0.38f, 0.25f, 0.0f);
                    }
                    this.e = Math.max(f28, ((chatActivityEnterView.d5 - 0.38f) - f29) / 0.37f);
                    n63 n63Var = n63.j;
                    float interpolation2 = n63Var.getInterpolation(f42);
                    float interpolation3 = n63Var.getInterpolation(B);
                    this.e = n63Var.getInterpolation(this.e);
                    float M3 = ul.M(8.0f);
                    float A2 = xg4.A(1.0f, interpolation3, ((ul.M(16.0f) * interpolation2) + f39) - M3, M3);
                    f3 = interpolation3;
                    f5 = interpolation2;
                    f6 = 0.0f;
                    f7 = 0.0f;
                    iArr2 = iArr4;
                    f4 = A2;
                    f9 = 1.0f;
                    if (chatActivityEnterView.k0()) {
                        f10 = f9;
                        if (chatActivityEnterView.T6 > f7 && chatActivityEnterView.a5 == f7) {
                            float M4 = ul.M(19.0f);
                            if (chatActivityEnterView.H0(fArr2)) {
                                M4 = fArr2[i];
                            }
                            f11 = f5;
                            f4 = ul.T1(f4, M4, chatActivityEnterView.T6);
                            if (this.e <= 0.0f) {
                                f12 = f39;
                                paint3.setColor(qo2.f(this.e, chatActivityEnterView.I0(svb.Uf), chatActivityEnterView.I0(svb.bg)));
                            } else {
                                f12 = f39;
                                paint3.setColor(chatActivityEnterView.I0(svb.Uf));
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
                                rect2.set(i2 - ul.M(12.0f), M2 - ul.M(12.0f), ul.M(12.0f) + i2, ul.M(12.0f) + M2);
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
                                rect2.set(iq1.A(i7, i2, drawable), iq1.z(i7, M2, drawable), iq1.x(i7, i2, drawable), iq1.k(i7, M2, drawable));
                                if (drawable8 != null) {
                                    drawable8.setBounds(iq1.A(i7, i2, drawable8), iq1.z(i7, M2, drawable8), iq1.x(i7, i2, drawable8), iq1.k(i7, M2, drawable8));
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
                            e = wc6.e(360928);
                            kl0 kl0Var = this.n;
                            kl0 kl0Var2 = this.h;
                            if (e) {
                                c = 1;
                            } else {
                                kl0Var2.a = ul.M(47.0f);
                                c = 1;
                                kl0Var2.b = (ul.M(15.0f) * 0.6f) + ul.M(47.0f);
                                kl0Var.a = ul.M(50.0f);
                                kl0Var.b = (ul.M(f15) * 0.6f) + ul.M(50.0f);
                                kl0Var.f(currentTimeMillis);
                                kl0Var.e(kl0Var.t, 1.01f);
                                kl0Var2.f(currentTimeMillis);
                                kl0Var2.e(kl0Var2.t, 1.02f);
                            }
                            this.d = System.currentTimeMillis();
                            float f48 = chatActivityEnterView.X4;
                            float f49 = f48 <= 0.7f ? 1.0f : f48 / 0.7f;
                            if (chatActivityEnterView.E1) {
                                float f50 = chatActivityEnterView.a5;
                                if (f50 > 0.0f) {
                                    f18 = 1.0f;
                                    f19 = 1.0f - n63.g.getInterpolation(Math.min(1.0f, f50));
                                    f20 = (chatActivityEnterView.k0() ? f18 - chatActivityEnterView.T6 : f18) * f19;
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
                                    c2 = (Build.VERSION.SDK_INT >= 33 || (lVar = chatActivityEnterView.D2) == null || !lVar.E0 || !svb.I.o() || ul.B(chatActivityEnterView.I0(svb.d6)) >= 0.5f || (!chatActivityEnterView.u3 && chatActivityEnterView.a5 == 0.0f && chatActivityEnterView.d5 == 0.0f && !chatActivityEnterView.i5)) ? (char) 0 : c;
                                    int i8 = ChatActivityEnterView.W7;
                                    F0 = chatActivityEnterView.F0();
                                    i3 = i2;
                                    if (c2 != 0 || F0 == null) {
                                        f24 = f49;
                                        if (this.e0 > 0.0f && F0 != null) {
                                            F0.invalidate();
                                        }
                                        this.e0 = 0.0f;
                                        this.g0 = 0L;
                                    } else {
                                        if (this.g0 == 0 || uptimeMillis - this.f0 > 300) {
                                            this.g0 = uptimeMillis;
                                            this.h0 = 1.0f;
                                            zvc zvcVar = chatActivityEnterView.M6;
                                            if (zvcVar == null) {
                                                zvcVar = new zvc();
                                                chatActivityEnterView.M6 = zvcVar;
                                            }
                                            if (F0.h == null) {
                                                F0.h = new l11((Object) chatActivityEnterView, (Object) F0, (byte) 20);
                                            }
                                            zvcVar.e = uptimeMillis;
                                            zvcVar.c = 0.0f;
                                            zvcVar.d = uptimeMillis;
                                            for (int i9 = 0; i9 < 160; i9++) {
                                                zvcVar.o[i9] = false;
                                            }
                                            zvcVar.u = 0L;
                                            zvcVar.p = 0.0f;
                                        }
                                        float min = Math.min(50.0f, Math.max(0.0f, uptimeMillis - this.f0));
                                        ip3 ip3Var = chatActivityEnterView.j1;
                                        if (ip3Var == null || !ip3Var.q() || chatActivityEnterView.E1) {
                                            f24 = f49;
                                        } else {
                                            f24 = f49;
                                            this.h0 = iq1.w(min, f16, this.h0, 0.0f);
                                        }
                                        float c4 = c(f22) * n63.g.getInterpolation(c((uptimeMillis - this.g0) / 200.0f)) * this.h0;
                                        if (c4 > 0.0f || this.e0 > 0.0f) {
                                            F0.invalidate();
                                        }
                                        this.e0 = c4;
                                        this.f0 = uptimeMillis;
                                    }
                                    if (wc6.e(360928) && f14 != 1.0f && ((f17 < 0.4f || (chatActivityEnterView.E1 && f20 > 0.01f)) && f24 > 0.0f && !chatActivityEnterView.i5)) {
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
                                        A = xg4.A(!z2 ? 1.0f : 0.0f, f54, 0.18f, f54);
                                        this.Q = A;
                                        if (Math.abs((!z2 ? 1.0f : 0.0f) - A) > 0.01f) {
                                            invalidate();
                                        }
                                        if (!this.N && this.Q < 0.99f) {
                                            float interpolation4 = (1.0f - this.Q) * n63.g.getInterpolation(this.I);
                                            int save = canvas.save();
                                            float z3 = pvb.z(kl0Var.t, 1.4f, 0.878f, f20 * chatActivityEnterView.V4 * f21 * f24 * interpolation4);
                                            canvas.scale(z3, z3, i3 + chatActivityEnterView.k5, f30);
                                            kl0Var.a(i3 + chatActivityEnterView.k5, f30, canvas, kl0Var.d);
                                            canvas.restoreToCount(save);
                                            float z4 = pvb.z(kl0Var2.t, 1.4f, 0.926f, f20 * chatActivityEnterView.V4 * f21 * f24 * interpolation4);
                                            int save2 = canvas.save();
                                            canvas.scale(z4, z4, i3 + chatActivityEnterView.k5, f30);
                                            kl0Var2.a(i3 + chatActivityEnterView.k5, f30, canvas, kl0Var2.d);
                                            canvas.restoreToCount(save2);
                                        }
                                    }
                                    float max = (chatActivityEnterView.i5 || chatActivityEnterView.X4 >= 1.0f) ? f13 : Math.max(f13, ul.M(19.0f));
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
                                            char c5 = (f55 == 0.0f || !chatActivityEnterView.J1 || chatActivityEnterView.d1 || (wc9Var2 = chatActivityEnterView.i1) == null || wc9Var2.S) ? (char) 0 : c;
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
                                                } else if (chatActivityEnterView.d1 || this.e <= 0.0f || (wc9Var = chatActivityEnterView.i1) == null || (chatActivityEnterView.J1 && wc9Var.S)) {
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
                                                    for (View view = (View) wc9Var.getParent(); view != getParent(); view = (View) view.getParent()) {
                                                        i11 = (int) (view.getY() + i11);
                                                        i10 = (int) (view.getX() + i10);
                                                    }
                                                    float f62 = i11;
                                                    float y = (wc9Var.getY() + f62) - getY();
                                                    float y2 = ((wc9Var.getY() + wc9Var.getMeasuredHeight()) + f62) - getY();
                                                    float f63 = i10;
                                                    float x = (((wc9Var.getX() + wc9Var.getMeasuredWidth()) + f63) - getX()) - chatActivityEnterView.J;
                                                    float x2 = ((wc9Var.getX() + f63) - getX()) + chatActivityEnterView.J;
                                                    rect = rect2;
                                                    if (!chatActivityEnterView.d1) {
                                                        wc9Var.getMeasuredHeight();
                                                    }
                                                    float T12 = ul.T1(f58, y, this.e);
                                                    float T13 = ul.T1(f57, y2, this.e);
                                                    float T14 = ul.T1(f61, x2, this.e);
                                                    float T15 = ul.T1(f60, x, this.e);
                                                    RectF rectF = this.w;
                                                    rectF.set(T14, T12, T15, T13);
                                                    if (chatActivityEnterView.J1) {
                                                        getLocationInWindow(iArr2);
                                                        chatActivityEnterView.i1.getLocationInWindow(iArr);
                                                        rectF.offset(r2[0] - r4[0], r2[c] - r4[c]);
                                                        wc9 wc9Var3 = chatActivityEnterView.i1;
                                                        float f64 = this.e;
                                                        wc9Var3.Q.set(rectF);
                                                        wc9Var3.R = f64;
                                                        wc9Var3.invalidate();
                                                    } else {
                                                        chatActivityEnterView.i1.a(canvas, rectF, this.e);
                                                    }
                                                }
                                                if (c3 != 0) {
                                                    int save3 = canvas.save();
                                                    float f65 = f27 - f17;
                                                    canvas.translate(chatActivityEnterView.k5, 0.0f);
                                                    this.d0 = c((max - ul.M(19.0f)) / Math.max(f27, f2 - ul.M(19.0f)));
                                                    int z5 = (int) xg4.z(f27, f14, f65, 255.0f);
                                                    if (chatActivityEnterView.d5 != 0.0f && drawable5 == chatActivityEnterView.F4 && chatActivityEnterView.J1) {
                                                        float[] fArr3 = fArr;
                                                        if (chatActivityEnterView.H0(fArr3)) {
                                                            getLocationInWindow(this.c0);
                                                            int intrinsicWidth = drawable5.getIntrinsicWidth();
                                                            int intrinsicHeight = drawable5.getIntrinsicHeight();
                                                            float f66 = (fArr3[3] - r2[0]) - chatActivityEnterView.k5;
                                                            float f67 = fArr3[4] - r2[c];
                                                            Rect rect3 = rect;
                                                            float f68 = rect3.left;
                                                            float f69 = rect3.top;
                                                            float f70 = f11;
                                                            int round = Math.round(ul.T1(f68, f66, f70));
                                                            int round2 = Math.round(ul.T1(f69, f67, f70));
                                                            drawable5.setBounds(round, round2, intrinsicWidth + round, intrinsicHeight + round2);
                                                            this.d0 = f26;
                                                            z5 = (int) (f65 * 255.0f);
                                                        }
                                                    }
                                                    float f71 = this.Q;
                                                    if (f71 <= 0.01f || chatActivityEnterView.d5 != 0.0f) {
                                                        i4 = i3;
                                                        drawable3 = drawable6;
                                                        Drawable drawable12 = drawable5;
                                                        int i12 = z5;
                                                        drawable4 = drawable12;
                                                        d(canvas, drawable4, drawable3, this.f, i12);
                                                    } else {
                                                        float f72 = z5;
                                                        int i13 = (int) ((1.0f - f71) * f72);
                                                        Drawable drawable13 = drawable5;
                                                        drawable3 = drawable6;
                                                        d(canvas, drawable13, drawable3, this.f, i13);
                                                        float T16 = ul.T1(0.6f, 1.0f, this.Q) * ul.O(6.5f);
                                                        Paint paint5 = this.R;
                                                        paint5.setColor(-1);
                                                        paint5.setAlpha((int) (f72 * this.Q));
                                                        RectF rectF2 = ul.P;
                                                        i4 = i3;
                                                        float f73 = i4;
                                                        rectF2.set(f73 - T16, f25 - T16, f73 + T16, T16 + f25);
                                                        canvas.drawRoundRect(rectF2, ul.O(3.0f), ul.O(3.0f), paint5);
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
                                                    float f74 = chatActivityEnterView.i5 ? 1.0f - chatActivityEnterView.X4 : 1.0f;
                                                    int save4 = canvas.save();
                                                    canvas.translate(chatActivityEnterView.k5, 0.0f);
                                                    this.d0 = c((max - ul.M(19.0f)) / Math.max(1.0f, f2 - ul.M(19.0f)));
                                                    d(canvas, drawable4, drawable3, this.f, (int) (f74 * 255.0f));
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
                            f20 = (chatActivityEnterView.k0() ? f18 - chatActivityEnterView.T6 : f18) * f19;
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
                            int i82 = ChatActivityEnterView.W7;
                            F0 = chatActivityEnterView.F0();
                            i3 = i2;
                            if (c2 != 0) {
                            }
                            f24 = f49;
                            if (this.e0 > 0.0f) {
                                F0.invalidate();
                            }
                            this.e0 = 0.0f;
                            this.g0 = 0L;
                            if (wc6.e(360928)) {
                                if (this.J) {
                                }
                                float f542 = this.Q;
                                z2 = chatActivityEnterView.t1;
                                A = xg4.A(!z2 ? 1.0f : 0.0f, f542, 0.18f, f542);
                                this.Q = A;
                                if (Math.abs((!z2 ? 1.0f : 0.0f) - A) > 0.01f) {
                                }
                                if (!this.N) {
                                    float interpolation42 = (1.0f - this.Q) * n63.g.getInterpolation(this.I);
                                    int save5 = canvas.save();
                                    float z32 = pvb.z(kl0Var.t, 1.4f, 0.878f, f20 * chatActivityEnterView.V4 * f21 * f24 * interpolation42);
                                    canvas.scale(z32, z32, i3 + chatActivityEnterView.k5, f30);
                                    kl0Var.a(i3 + chatActivityEnterView.k5, f30, canvas, kl0Var.d);
                                    canvas.restoreToCount(save5);
                                    float z42 = pvb.z(kl0Var2.t, 1.4f, 0.926f, f20 * chatActivityEnterView.V4 * f21 * f24 * interpolation42);
                                    int save22 = canvas.save();
                                    canvas.scale(z42, z42, i3 + chatActivityEnterView.k5, f30);
                                    kl0Var2.a(i3 + chatActivityEnterView.k5, f30, canvas, kl0Var2.d);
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
                    e = wc6.e(360928);
                    kl0 kl0Var3 = this.n;
                    kl0 kl0Var22 = this.h;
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
                    f20 = (chatActivityEnterView.k0() ? f18 - chatActivityEnterView.T6 : f18) * f19;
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
                    int i822 = ChatActivityEnterView.W7;
                    F0 = chatActivityEnterView.F0();
                    i3 = i2;
                    if (c2 != 0) {
                    }
                    f24 = f49;
                    if (this.e0 > 0.0f) {
                    }
                    this.e0 = 0.0f;
                    this.g0 = 0L;
                    if (wc6.e(360928)) {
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
            float f75 = chatActivityEnterView.a5;
            if (f75 != 0.0f) {
                if (chatActivityEnterView.E1) {
                    iArr2 = iArr4;
                    f9 = 0.0f;
                    f5 = 0.0f;
                    f4 = 0.0f;
                    f6 = 1.0f;
                    f3 = 0.0f;
                    f7 = 0.0f;
                } else {
                    float f76 = f75 > 0.6f ? 1.0f : f75 / 0.6f;
                    iArr2 = iArr4;
                    if (chatActivityEnterView.h0) {
                        f8 = 0.0f;
                    } else {
                        f8 = 0.0f;
                        f75 = gu2.B(f75, 0.6f, 0.4f, 0.0f);
                    }
                    n63 n63Var2 = n63.j;
                    f5 = n63Var2.getInterpolation(f76);
                    float interpolation5 = n63Var2.getInterpolation(f75);
                    if (!chatActivityEnterView.k0()) {
                        M = (ul.M(16.0f) * f5) + f39;
                    } else if (chatActivityEnterView.T6 > f8) {
                        float M5 = ul.M(19.0f);
                        if (chatActivityEnterView.H0(fArr2)) {
                            M5 = fArr2[i];
                        }
                        M = ul.T1(f39, M5, chatActivityEnterView.T6);
                    } else {
                        M = f39;
                    }
                    f4 = M * (1.0f - interpolation5);
                    if (wc6.e(360928)) {
                        float f77 = chatActivityEnterView.a5;
                        if (f77 > 0.6f) {
                            f3 = 0.0f;
                            float max2 = Math.max(0.0f, 1.0f - ((f77 - 0.6f) / 0.4f));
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
                e = wc6.e(360928);
                kl0 kl0Var32 = this.n;
                kl0 kl0Var222 = this.h;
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
                f20 = (chatActivityEnterView.k0() ? f18 - chatActivityEnterView.T6 : f18) * f19;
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
                int i8222 = ChatActivityEnterView.W7;
                F0 = chatActivityEnterView.F0();
                i3 = i2;
                if (c2 != 0) {
                }
                f24 = f49;
                if (this.e0 > 0.0f) {
                }
                this.e0 = 0.0f;
                this.g0 = 0L;
                if (wc6.e(360928)) {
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
            e = wc6.e(360928);
            kl0 kl0Var322 = this.n;
            kl0 kl0Var2222 = this.h;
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
            f20 = (chatActivityEnterView.k0() ? f18 - chatActivityEnterView.T6 : f18) * f19;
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
            int i82222 = ChatActivityEnterView.W7;
            F0 = chatActivityEnterView.F0();
            i3 = i2;
            if (c2 != 0) {
            }
            f24 = f49;
            if (this.e0 > 0.0f) {
            }
            this.e0 = 0.0f;
            this.g0 = 0L;
            if (wc6.e(360928)) {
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
            super.onMeasure(i, View.MeasureSpec.makeMeasureSpec(ul.M(194.0f), TLObject.FLAG_30));
            float measuredWidth = getMeasuredWidth() * 0.35f;
            if (measuredWidth > ul.M(140.0f)) {
                measuredWidth = ul.M(140.0f);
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
    /* compiled from: r8-map-id-5de51eeb0a9f20d882ec678c342273d82081a8075cb4f410cfa24668f2c1617a */
    public class SlideTextView extends View {
        public StaticLayout E;
        public StaticLayout F;
        public boolean G;
        public boolean H;
        public final Rect I;
        public kg0 J;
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
            boolean z = ul.q.x <= ul.M(320.0f);
            this.L = z;
            TextPaint textPaint = new TextPaint(1);
            this.a = textPaint;
            textPaint.setTextSize(ul.M(z ? 13.0f : 15.0f));
            TextPaint textPaint2 = new TextPaint(1);
            this.b = textPaint2;
            to9.p(textPaint2, ul.M(15.0f));
            int i = svb.Ll;
            int i2 = ChatActivityEnterView.W7;
            paint.setColor(ChatActivityEnterView.this.I0(i));
            paint.setStyle(Paint.Style.STROKE);
            paint.setStrokeWidth(ul.O(z ? 1.0f : 1.6f));
            paint.setStrokeCap(Paint.Cap.ROUND);
            paint.setStrokeJoin(Paint.Join.ROUND);
            String M0 = fg6.M0(2131744986, null);
            this.d = M0;
            String M02 = fg6.M0(2131752563, "Cancel");
            this.e = M02;
            this.x = M0.toLowerCase().indexOf(M02.toLowerCase());
            b();
        }

        public final void a() {
            this.r = 1.0f;
        }

        public final void b() {
            int i = svb.eg;
            int i2 = ChatActivityEnterView.W7;
            ChatActivityEnterView chatActivityEnterView = ChatActivityEnterView.this;
            int I0 = chatActivityEnterView.I0(i);
            TextPaint textPaint = this.a;
            textPaint.setColor(I0);
            int i3 = svb.dg;
            int I02 = chatActivityEnterView.I0(i3);
            this.b.setColor(I02);
            textPaint.getAlpha();
            this.s = r4.getAlpha();
            kg0 h0 = svb.h0(ul.M(60.0f), 0, qo2.o(chatActivityEnterView.I0(i3), 26));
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
            kg0 kg0Var = this.J;
            if (kg0Var != null) {
                kg0Var.jumpToCurrentState();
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
                int M2 = ul.M(16.0f) + staticLayout.getWidth();
                int I0 = (ul.B(chatActivityEnterView.I0(svb.d6)) >= 0.5f || (lVar = chatActivityEnterView.D2) == null) ? chatActivityEnterView.I0(svb.eg) : lVar.s.getColor();
                TextPaint textPaint = this.a;
                textPaint.setColor(I0);
                textPaint.setAlpha((int) ((1.0f - this.n) * Color.alpha(I0) * this.r));
                this.b.setAlpha((int) (this.s * this.n));
                int color = textPaint.getColor();
                Paint paint = this.c;
                paint.setColor(color);
                boolean z = this.L;
                if (z) {
                    this.w = ul.M(16.0f);
                } else {
                    System.currentTimeMillis();
                    System.currentTimeMillis();
                    if (this.n == 0.0f && this.r > 0.8f) {
                        float currentTimeMillis = (System.currentTimeMillis() % 2000) / 2000.0f;
                        this.w = (-ul.M(6.0f)) * (currentTimeMillis < 0.5f ? (currentTimeMillis * 4.0f) - 1.0f : 3.0f - (currentTimeMillis * 4.0f));
                    }
                }
                int i4 = this.x;
                boolean z2 = i4 >= 0;
                int M3 = ul.M(5.0f) + ((int) ((getMeasuredWidth() - this.f) / 2.0f));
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
                float M4 = (((((1.0f - f10) * f9) * this.r) + f8) - (f * f10)) + ul.M(16.0f);
                float M5 = z2 ? 0.0f : this.n * ul.M(12.0f);
                if (this.n != 1.0f) {
                    int translationX = (int) ((chatActivityEnterView.C2.getTranslationX() * 0.3f) + ((1.0f - this.r) * ((-getMeasuredWidth()) / 4)));
                    Paint paint2 = chatActivityEnterView.q7 ? chatActivityEnterView.o7 : null;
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
                    k02 k02Var = chatActivityEnterView.Z0;
                    canvas2.clipRect((k02Var == null ? 0.0f : k02Var.getLeftProperty()) + ul.M(f7), 0.0f, getMeasuredWidth(), getMeasuredHeight());
                    canvas2.save();
                    int i5 = (int) f6;
                    canvas2.translate((i5 - ul.M(z ? 7.0f : 10.0f)) + i2, f3);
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
                    M = (f6 + f2) - (ul.M(f4) * this.n);
                } else {
                    measuredHeight -= ul.M(12.0f) - f3;
                    M = i;
                }
                Rect rect = this.I;
                rect.set((int) M, (int) measuredHeight, (int) (this.F.getWidth() + M), (int) (this.F.getHeight() + measuredHeight));
                rect.inset(-ul.M(f4), -ul.M(f4));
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
                    path.setLastPoint(ul.O(2.5f), f - ul.O(3.12f));
                    this.y.lineTo(0.0f, f);
                    this.y.lineTo(ul.O(2.5f), ul.O(3.12f) + f);
                } else {
                    float f2 = measuredHeight2;
                    path.setLastPoint(ul.O(4.0f), f2 - ul.O(5.0f));
                    this.y.lineTo(0.0f, f2);
                    this.y.lineTo(ul.O(4.0f), ul.O(5.0f) + f2);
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
                    chatActivityEnterView.O3.R1(5, 0, chatActivityEnterView.P ? Integer.MAX_VALUE : 0, chatActivityEnterView.n7, 0L, true);
                    iy1 iy1Var = chatActivityEnterView.K0;
                    chatActivityEnterView.n7 = 0L;
                    iy1Var.setEffect(0L);
                } else {
                    chatActivityEnterView.O3.C0(0);
                    MediaController.z().F0(0, 0, false, chatActivityEnterView.P);
                }
                chatActivityEnterView.Q3 = null;
                chatActivityEnterView.S3 = null;
                chatActivityEnterView.T3 = null;
                chatActivityEnterView.X1 = 0L;
                chatActivityEnterView.u3 = false;
                yw6 d0 = yw6.d0(chatActivityEnterView.R);
                long j2 = chatActivityEnterView.F3;
                gw1 gw1Var = chatActivityEnterView.E3;
                if (gw1Var != null && gw1Var.x4) {
                    j = gw1Var.c();
                }
                d0.E1(j2, j, null);
                chatActivityEnterView.B2(2, true);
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

    public ChatActivityEnterView(Activity activity, kua kuaVar, gw1 gw1Var, boolean z, nvb nvbVar) {
        super(activity);
        byte b;
        String str;
        int i;
        e02 e02Var;
        this.h = 1.0f;
        this.n = 1.0f;
        this.r = 1.0f;
        this.s = 1.0f;
        this.F = 1.0f;
        this.G = 1.0f;
        this.J = 0.0f;
        byte b2 = 1;
        this.K = true;
        int i2 = uic.t0;
        this.R = i2;
        this.S = k5.a(i2);
        this.U = 1;
        this.d0 = -1;
        this.T7 = 1;
        this.y0 = true;
        this.z0 = true;
        this.A0 = true;
        this.C0 = new HashMap();
        this.D0 = false;
        this.E0 = false;
        this.q1 = new tw1(this, (byte) 28);
        this.z1 = 1.0f;
        this.C1 = new SparseArray();
        this.N1 = new Paint(1);
        this.Q1 = new int[2];
        this.R1 = new int[2];
        this.W1 = new uc(this, (byte) 19);
        this.k2 = 1.0f;
        this.U2 = -1;
        this.Y2 = true;
        this.s3 = -1.0f;
        this.t3 = ul.M(80.0f);
        this.C3 = new int[2];
        this.N3 = true;
        this.d4 = -1;
        this.f4 = true;
        this.g4 = new ky1(this, (byte) 0);
        this.h4 = new jg0(this);
        this.i4 = new wy1(Integer.class, "translationY", (byte) 0);
        this.j4 = new b(Float.class, "scale");
        this.k4 = new e(Float.class, "controlsScale");
        this.l4 = new Paint(1);
        this.y4 = new g(this);
        this.z4 = new io((int[]) null);
        this.A4 = new Paint(1);
        this.G4 = new RectF();
        this.H4 = new Rect();
        this.I4 = new Rect();
        this.M4 = new ky1(this, (byte) 3);
        this.N4 = new xx1(this, (byte) 4);
        this.O4 = new xx1(this, (byte) 0);
        this.P4 = new xx1(this, (byte) 1);
        this.Q4 = new xx1(this, (byte) 2);
        this.R4 = new xx1(this, (byte) 3);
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
        this.y5 = new zj5((byte) 15);
        this.Z5 = new Paint(2);
        this.b6 = new tw1(this, (byte) 5);
        this.e6 = 1.0f;
        this.f6 = 1.0f;
        this.g6 = 1.0f;
        this.i6 = true;
        this.l6 = new Paint();
        this.m6 = 1.0f;
        this.o6 = new tw1(this, (byte) 7);
        this.r6 = true;
        this.z6 = -1;
        this.H6 = new int[2];
        this.I6 = new int[2];
        this.J6 = new RectF();
        this.L6 = new RectF();
        this.N6 = new RectF();
        this.Y6 = new tw1(this, (byte) 11);
        this.Z6 = new ky1(this, (byte) 2);
        this.d7 = new float[2];
        this.e7 = new float[2];
        this.f7 = new int[2];
        this.i7 = new ro2[1];
        this.U7 = 1;
        this.x7 = -1;
        Paint paint = new Paint(1);
        this.C7 = paint;
        LinearGradient linearGradient = new LinearGradient(0.0f, 0.0f, 0.0f, 16.0f, new int[]{-1, 16777215}, new float[]{0.0f, 1.0f}, Shader.TileMode.CLAMP);
        this.D7 = linearGradient;
        this.E7 = new Matrix();
        n63 n63Var = n63.h;
        this.F7 = new zm(this, 0L, 280L, n63Var);
        this.G7 = new zm(this, 0L, 280L, n63Var);
        paint.setXfermode(new PorterDuffXfermode(PorterDuff.Mode.DST_OUT));
        paint.setShader(linearGradient);
        n63 n63Var2 = uc2.V;
        this.J7 = new xa4(0, this, n63Var2, 250L);
        this.K7 = new in0(1, this, n63Var2, 250L, false);
        this.L7 = new in0(2, this, n63Var, 320L, false);
        this.M7 = new in0(3, this, n63Var, 320L, false);
        this.Q7 = new int[2];
        this.R7 = new int[2];
        this.K4 = nvbVar;
        this.L4 = z;
        this.X2 = z && !ul.E && (gw1Var == null || !gw1Var.isInBubbleMode());
        Paint paint2 = new Paint(1);
        this.F2 = paint2;
        paint2.setColor(I0(svb.Sf));
        setFocusable(true);
        setFocusableInTouchMode(true);
        setWillNotDraw(false);
        setClipChildren(false);
        yt7.f(this.R).b(this, yt7.n2);
        yt7.f(this.R).b(this, yt7.q2);
        yt7.f(this.R).b(this, yt7.r2);
        yt7.f(this.R).b(this, yt7.o2);
        yt7.f(this.R).b(this, yt7.Z5);
        yt7.f(this.R).b(this, yt7.p2);
        yt7.f(this.R).b(this, yt7.m2);
        yt7.f(this.R).b(this, yt7.s);
        yt7.f(this.R).b(this, yt7.t2);
        yt7.f(this.R).b(this, yt7.v2);
        yt7.f(this.R).b(this, yt7.g2);
        yt7.f(this.R).b(this, yt7.B0);
        yt7.f(this.R).b(this, yt7.K);
        yt7.f(this.R).b(this, yt7.p1);
        yt7.f(this.R).b(this, yt7.u2);
        yt7.f(this.R).b(this, yt7.U2);
        yt7.f(this.R).b(this, yt7.b3);
        yt7.f(this.R).b(this, yt7.k5);
        yt7.f(this.R).b(this, yt7.T3);
        yt7.e().b(this, yt7.n4);
        this.D3 = activity;
        this.E3 = gw1Var;
        if (gw1Var != null) {
            this.v3 = gw1Var.getClassGuid();
        }
        this.b2 = kuaVar;
        this.c2 = kuaVar;
        kuaVar.setDelegate(this);
        this.q3 = qh7.e1().getBoolean("send_by_enter", false);
        yx1 yx1Var = new yx1(this, activity, (byte) 0);
        this.o2 = yx1Var;
        yx1Var.setClipChildren(false);
        yx1Var.setClipToPadding(false);
        yx1Var.setPadding(0, ul.M(1.0f), 0, 0);
        addView(yx1Var, n0f.d(-1, -2.0f, 83, 0.0f, 1.0f, 0.0f, 0.0f));
        yx1 yx1Var2 = new yx1(this, activity, b2);
        this.n2 = yx1Var2;
        yx1Var2.setClipChildren(false);
        yx1Var.addView(yx1Var2, n0f.d(-1, -2.0f, 80, 0.0f, 0.0f, 44.0f, 0.0f));
        ay1 ay1Var = new ay1(this, activity);
        this.R0 = ay1Var;
        ay1Var.setContentDescription(fg6.M0(2131754880, null));
        ay1Var.setFocusable(true);
        int M = ul.M(7.5f);
        ay1Var.setPadding(M, M, M, M);
        int i3 = svb.Ll;
        PorterDuff.Mode mode = PorterDuff.Mode.SRC_IN;
        qwb.s(ay1Var, i3, nvbVar, mode);
        int i4 = svb.i6;
        int I0 = I0(i4);
        float M2 = ul.M(19.0f);
        int M3 = ul.M(1.0f);
        int M4 = ul.M(3.0f);
        ay1Var.setBackground(svb.W(M2, I0, M3, M4, M3, M4));
        byte b3 = 3;
        ay1Var.setOnClickListener(new ww1(this, b3));
        yx1Var2.addView(ay1Var, n0f.d(44, 44.0f, 83, 2.0f, 0.0f, 0.0f, 0.0f));
        N1(false, false);
        ImageView imageView = new ImageView(activity);
        this.S0 = imageView;
        ImageView.ScaleType scaleType = ImageView.ScaleType.CENTER;
        imageView.setScaleType(scaleType);
        imageView.setImageResource(R.drawable.menu_delete_old);
        qwb.s(imageView, i3, nvbVar, mode);
        int I02 = I0(i4);
        float M5 = ul.M(19.0f);
        int M6 = ul.M(1.0f);
        int M7 = ul.M(3.0f);
        imageView.setBackground(svb.W(M5, I02, M6, M7, M6, M7));
        imageView.setVisibility(8);
        imageView.setContentDescription(fg6.M0(2131754023, null));
        imageView.setOnClickListener(new xc1((Object) this, (Object) nvbVar, (byte) 10));
        yx1Var2.addView(imageView, n0f.d(44, 44.0f, 83, 2.0f, 0.0f, 0.0f, 0.0f));
        if (z) {
            int i5 = gw1Var != null ? gw1Var.g4 : -1;
            gwb gwbVar = new gwb(b3, activity, this);
            this.e2 = gwbVar;
            gwbVar.setOrientation(0);
            gwbVar.setEnabled(false);
            gwbVar.setClipChildren(false);
            yx1Var2.addView(gwbVar, n0f.d(-2, 44.0f, 85, 0.0f, 0.0f, 44.0f, 0.0f));
            if (i5 != 9) {
                ImageView imageView2 = new ImageView(activity);
                this.x2 = imageView2;
                f63 f63Var = new f63(activity, R.drawable.input_notify_on, i3);
                this.f0 = f63Var;
                imageView2.setImageDrawable(f63Var);
                this.f0.a(this.V2, false);
                if (this.V2) {
                    str = "AccDescrChanSilentOn";
                    i = 2131754902;
                } else {
                    str = "AccDescrChanSilentOff";
                    i = 2131754903;
                }
                imageView2.setContentDescription(fg6.M0(i, str));
                qwb.s(imageView2, i3, nvbVar, PorterDuff.Mode.MULTIPLY);
                imageView2.setScaleType(scaleType);
                kg0 f0 = svb.f0(I0(i4), 1, -1);
                mwb M8 = qwb.M(i4);
                imageView2.setBackground(f0);
                qwb.j(imageView2, f0, null, M8, nvbVar);
                imageView2.setVisibility((!this.W2 || ((e02Var = this.O3) != null && e02Var.e0())) ? 8 : 0);
                gwbVar.addView(imageView2, n0f.o(44, 44));
                imageView2.setOnClickListener(new by1(this, gw1Var, activity));
            }
            cy1 cy1Var = new cy1(this, activity, (byte) 0);
            this.g2 = cy1Var;
            cy1Var.setScaleType(scaleType);
            qwb.s(cy1Var, i3, nvbVar, PorterDuff.Mode.MULTIPLY);
            cy1Var.setImageResource(R.drawable.msg_input_attach2);
            kg0 f02 = svb.f0(I0(i4), 1, -1);
            mwb M9 = qwb.M(i4);
            cy1Var.setBackground(f02);
            qwb.j(cy1Var, f02, null, M9, nvbVar);
            yx1Var2.addView(cy1Var, n0f.e(44, 44, 85));
            b = 4;
            cy1Var.setOnClickListener(new ww1(this, b));
            cy1Var.setContentDescription(fg6.M0(2131754917, null));
            x2(1);
        } else {
            b = 4;
        }
        ImageView imageView3 = new ImageView(activity);
        this.i2 = imageView3;
        rc rcVar = new rc(activity);
        this.h2 = rcVar;
        imageView3.setImageDrawable(rcVar);
        imageView3.setScaleType(scaleType);
        PorterDuff.Mode mode2 = PorterDuff.Mode.MULTIPLY;
        qwb.s(imageView3, i3, nvbVar, mode2);
        kg0 f03 = svb.f0(I0(i4), 1, ul.M(16.0f));
        mwb M10 = qwb.M(i4);
        imageView3.setBackground(f03);
        qwb.j(imageView3, f03, null, M10, nvbVar);
        yx1Var.addView(imageView3, n0f.d(44, 44.0f, 51, 0.0f, 1.0f, 0.0f, 0.0f));
        imageView3.setContentDescription(fg6.M0(2131755003, null));
        b7f.a(imageView3);
        imageView3.setOnClickListener(new ww1(this, (byte) 5));
        imageView3.setVisibility(8);
        imageView3.setAlpha(0.0f);
        imageView3.setScaleX(0.6f);
        imageView3.setScaleY(0.6f);
        ImageView imageView4 = new ImageView(activity);
        this.j2 = imageView4;
        imageView4.setImageResource(R.drawable.iv_fullscreen);
        imageView4.setScaleType(scaleType);
        qwb.s(imageView4, i3, nvbVar, mode2);
        kg0 f04 = svb.f0(I0(i4), 1, ul.M(16.0f));
        mwb M11 = qwb.M(i4);
        imageView4.setBackground(f04);
        qwb.j(imageView4, f04, null, M11, nvbVar);
        yx1Var.addView(imageView4, n0f.d(44, 44.0f, 53, 0.0f, 1.0f, 0.0f, 0.0f));
        imageView4.setContentDescription(fg6.M0(2131754018, null));
        b7f.a(imageView4);
        imageView4.setOnClickListener(new ww1(this, (byte) 6));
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
        qwb.s(imageView5, svb.Wl, nvbVar, mode);
        yx1Var.addView(imageView5, n0f.e(44, 44, 85));
        yx1 yx1Var3 = new yx1(this, activity, (byte) 2);
        this.p2 = yx1Var3;
        yx1Var3.setClipChildren(false);
        yx1Var3.setClipToPadding(false);
        yx1Var.addView(yx1Var3, n0f.e(100, 44, 85));
        a aVar = new a(this, activity, nvbVar);
        this.a1 = aVar;
        aVar.setSoundEffectsEnabled(false);
        yx1Var3.addView(aVar, n0f.e(44, 44, 85));
        aVar.setFocusable(true);
        aVar.setImportantForAccessibility(1);
        Drawable mutate = getResources().getDrawable(R.drawable.input_mic).mutate();
        this.B4 = mutate;
        qwb.x(this, mutate, i3, nvbVar, mode2);
        Drawable mutate2 = getResources().getDrawable(R.drawable.input_video).mutate();
        this.C4 = mutate2;
        qwb.x(this, mutate2, i3, nvbVar, mode2);
        gy1 gy1Var = new gy1(this, activity);
        this.c1 = gy1Var;
        gy1Var.setImportantForAccessibility(2);
        int M12 = ul.M(10.0f);
        gy1Var.setPadding(M12, M12, M12, M12);
        aVar.addView(gy1Var, n0f.c(44.0f, 44));
        ImageView imageView6 = new ImageView(activity);
        this.Q0 = imageView6;
        imageView6.setVisibility(b);
        imageView6.setScaleType(ImageView.ScaleType.CENTER_INSIDE);
        hy1 hy1Var = new hy1();
        this.E2 = hy1Var;
        imageView6.setImageDrawable(hy1Var);
        imageView6.setContentDescription(fg6.M0(2131752563, "Cancel"));
        imageView6.setSoundEffectsEnabled(false);
        imageView6.setScaleX(0.1f);
        imageView6.setScaleY(0.1f);
        imageView6.setAlpha(0.0f);
        kg0 f05 = svb.f0(I0(i4), 1, -1);
        mwb M13 = qwb.M(i4);
        imageView6.setBackground(f05);
        qwb.j(imageView6, f05, null, M13, nvbVar);
        yx1Var3.addView(imageView6, n0f.e(44, 44, 85));
        imageView6.setOnClickListener(new ww1(this, (byte) 11));
        iy1 iy1Var = new iy1(this, activity, c() ? R.drawable.input_schedule : R.drawable.send_plane_24, nvbVar);
        this.K0 = iy1Var;
        iy1Var.setVisibility(b);
        iy1Var.setContentDescription(fg6.M0(2131745313, null));
        byte b4 = 0;
        iy1Var.setSoundEffectsEnabled(false);
        iy1Var.setScaleX(0.1f);
        iy1Var.setScaleY(0.1f);
        iy1Var.setAlpha(0.0f);
        yx1Var3.addView(iy1Var, n0f.e(100, 44, 85));
        iy1Var.setOnClickListener(new ww1(this, (byte) 12));
        iy1Var.setOnLongClickListener(new px1(this, b4));
        if (ul.C1()) {
            yx1Var3.setOnLongClickListener(new px1(this, b4));
        }
        rba rbaVar = new rba(activity, nvbVar);
        this.J0 = rbaVar;
        rbaVar.setVisibility(b);
        rbaVar.setOnClickListener(new ww1(this, (byte) 17));
        yx1Var3.addView(rbaVar, n0f.e(44, 44, 85));
        i02 i02Var = new i02(activity);
        tta ttaVar = (tta) i02Var.c;
        this.G0 = i02Var;
        ttaVar.setTextSize(16);
        i02Var.invalidate();
        i02Var.setVisibility(b);
        i02Var.setSoundEffectsEnabled(false);
        i02Var.setScaleX(0.1f);
        i02Var.setScaleY(0.1f);
        i02Var.setAlpha(0.0f);
        i02Var.setPadding(ul.M(14.0f), 0, ul.M(14.0f), 0);
        ttaVar.setGravity(21);
        i02Var.invalidate();
        ttaVar.setTextColor(I0(i3));
        i02Var.invalidate();
        yx1Var3.addView(i02Var, n0f.e(74, 44, 85));
        i02Var.setOnClickListener(new ww1(this, (byte) 20));
        i02Var.setOnLongClickListener(new px1(this, b2));
        SharedPreferences d1 = qh7.d1();
        this.m3 = d1.getInt("kbd_height", ul.M(200.0f));
        this.n3 = d1.getInt("kbd_height_land3", ul.M(200.0f));
        W1(false, false);
        Q(false);
        K();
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
    public static boolean O(int i, long j, org.telegram.ui.ActionBar.e eVar, CharSequence charSequence) {
        um[] umVarArr;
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
        if (charSequence != null && eVar != null && !uic.h(i).p() && uic.h(i).e() != j && (charSequence instanceof Spanned) && (umVarArr = (um[]) ((Spanned) charSequence).getSpans(0, charSequence.length(), um.class)) != null) {
            int i5 = 0;
            while (i5 < umVarArr.length) {
                um umVar = umVarArr[i5];
                if (umVar != null) {
                    TLRPC.Document document = umVar.document;
                    if (document == null) {
                        i3 = i;
                        document = jm.e(i3, umVar.getDocumentId());
                    } else {
                        i3 = i;
                    }
                    long documentId = umVarArr[i5].getDocumentId();
                    if (document == null) {
                        ArrayList t0 = yw6.d0(i3).t0(5);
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
                        ArrayList arrayList6 = yw6.d0(i3).t0[1];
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
                                        TLRPC.TL_messages_stickerSet n0 = yw6.d0(i3).n0(tL_inputStickerSetID, true);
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
                    if (document != null && (N0 = qh7.s1(i3).N0(-j)) != null && N0.emojiset != null && (a0 = yw6.d0(i3).a0(N0.emojiset)) != null) {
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
                    if (document == null || !k97.n3(document)) {
                        h41.b0(eVar).r(document, ul.U2(fg6.M0(2131743461, "UnlockPremiumEmojiHint")), fg6.M0(2131746710, "PremiumMore"), new fx1(eVar, (byte) 0)).j();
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

    public static int O2(int[] iArr, int i) {
        for (int i2 = 0; i2 < 7; i2++) {
            if (i <= iArr[i2]) {
                return i2;
            }
        }
        return 7;
    }

    public static float P2(int i) {
        int i2 = i * 668265261;
        int i3 = (i2 ^ (i2 >>> 15)) * (-2048144789);
        return ((i3 ^ (i3 >>> 13)) >>> 8) / 1.6777216E7f;
    }

    public static int Q2(int i) {
        return (Color.blue(i) + ((Color.green(i) * 6) + (Color.red(i) * 3))) / 10;
    }

    public static void S1(View view, boolean z, Paint paint) {
        if (view != null) {
            if (z) {
                view.setLayerType(2, paint);
            } else if (view.getLayerType() != 0) {
                view.setLayerType(0, null);
            }
        }
    }

    public static float S2(float f, float f2, float f3) {
        float i = Utilities.i((f3 - f) / (f2 - f), 1.0f, 0.0f);
        return pvb.B(i, 2.0f, 3.0f, i * i);
    }

    public static float T2(float f, float f2, float f3, float f4, float f5, float f6) {
        return pvb.z(f6, 0.2f, 0.9f, Utilities.i((((float) Math.hypot(f3 - f, f4 - f2)) / Math.max(1.0f, Math.abs(f5))) * 1.1f, 0.6f, 0.26f));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public k97 getThreadMessage() {
        gw1 gw1Var = this.E3;
        if (gw1Var != null) {
            return gw1Var.m4;
        }
        return null;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public int getThreadMessageId() {
        k97 k97Var;
        gw1 gw1Var = this.E3;
        if (gw1Var == null || (k97Var = gw1Var.m4) == null) {
            return 0;
        }
        return k97Var.f1();
    }

    private String getTopicKeyString() {
        gw1 gw1Var = this.E3;
        if (gw1Var == null || !gw1Var.x4) {
            return String.valueOf(this.F3);
        }
        return this.F3 + "_" + gw1Var.c();
    }

    public static CharSequence r(Paint.FontMetricsInt fontMetricsInt, CharSequence charSequence, ArrayList arrayList) {
        boolean z;
        boolean z2;
        Collections.sort(arrayList, yw6.g2);
        SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder(rr4.a(charSequence, false));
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
                            fgc fgcVar = new fgc("" + ((TLRPC.TL_inputMessageEntityMentionName) messageEntity).user_id.user_id, 3, null);
                            int i2 = messageEntity.offset;
                            spannableStringBuilder.setSpan(fgcVar, i2, messageEntity.length + i2, 33);
                        } else if (messageEntity instanceof TLRPC.TL_messageEntityMentionName) {
                            if (messageEntity.offset + messageEntity.length < spannableStringBuilder.length() && spannableStringBuilder.charAt(messageEntity.offset + messageEntity.length) == ' ') {
                                messageEntity.length++;
                            }
                            fgc fgcVar2 = new fgc("" + ((TLRPC.TL_messageEntityMentionName) messageEntity).user_id, 3, null);
                            int i3 = messageEntity.offset;
                            spannableStringBuilder.setSpan(fgcVar2, i3, messageEntity.length + i3, 33);
                        } else if (messageEntity instanceof TLRPC.TL_messageEntityCode) {
                            jub jubVar = new jub();
                            jubVar.a |= 4;
                            kub kubVar = new kub(jubVar, 0);
                            int i4 = messageEntity.offset;
                            yw6.f(kubVar, i4, messageEntity.length + i4, spannableStringBuilder, true);
                        } else if (!(messageEntity instanceof TLRPC.TL_messageEntityPre)) {
                            if (messageEntity instanceof TLRPC.TL_messageEntityBold) {
                                jub jubVar2 = new jub();
                                jubVar2.a |= 1;
                                kub kubVar2 = new kub(jubVar2, 0);
                                int i5 = messageEntity.offset;
                                yw6.f(kubVar2, i5, messageEntity.length + i5, spannableStringBuilder, true);
                            } else if (messageEntity instanceof TLRPC.TL_messageEntityItalic) {
                                jub jubVar3 = new jub();
                                jubVar3.a |= 2;
                                kub kubVar3 = new kub(jubVar3, 0);
                                int i6 = messageEntity.offset;
                                yw6.f(kubVar3, i6, messageEntity.length + i6, spannableStringBuilder, true);
                            } else if (messageEntity instanceof TLRPC.TL_messageEntityStrike) {
                                jub jubVar4 = new jub();
                                jubVar4.a |= 8;
                                kub kubVar4 = new kub(jubVar4, 0);
                                int i7 = messageEntity.offset;
                                yw6.f(kubVar4, i7, messageEntity.length + i7, spannableStringBuilder, true);
                            } else if (messageEntity instanceof TLRPC.TL_messageEntityUnderline) {
                                jub jubVar5 = new jub();
                                jubVar5.a |= 16;
                                kub kubVar5 = new kub(jubVar5, 0);
                                int i8 = messageEntity.offset;
                                yw6.f(kubVar5, i8, messageEntity.length + i8, spannableStringBuilder, true);
                            } else if (messageEntity instanceof TLRPC.TL_messageEntityTextUrl) {
                                egc egcVar = new egc(messageEntity.url, null);
                                int i9 = messageEntity.offset;
                                spannableStringBuilder.setSpan(egcVar, i9, messageEntity.length + i9, 33);
                            } else if (messageEntity instanceof TLRPC.TL_messageEntityFormattedDate) {
                                jub jubVar6 = new jub();
                                jubVar6.a |= 128;
                                int i10 = messageEntity.offset;
                                jubVar6.b = i10;
                                jubVar6.c = i10 + messageEntity.length;
                                jubVar6.d = messageEntity;
                                int i11 = messageEntity.offset;
                                rr4 rr4Var = new rr4(spannableStringBuilder.subSequence(i11, messageEntity.length + i11).toString(), jubVar6, (TLRPC.TL_messageEntityFormattedDate) messageEntity);
                                int i12 = messageEntity.offset;
                                spannableStringBuilder.setSpan(rr4Var, i12, messageEntity.length + i12, 33);
                            } else if (messageEntity instanceof TLRPC.TL_messageEntitySpoiler) {
                                jub jubVar7 = new jub();
                                jubVar7.a |= 256;
                                kub kubVar6 = new kub(jubVar7, 0);
                                int i13 = messageEntity.offset;
                                yw6.f(kubVar6, i13, messageEntity.length + i13, spannableStringBuilder, true);
                            } else if (messageEntity instanceof TLRPC.TL_messageEntityCustomEmoji) {
                                TLRPC.TL_messageEntityCustomEmoji tL_messageEntityCustomEmoji = (TLRPC.TL_messageEntityCustomEmoji) messageEntity;
                                um umVar = tL_messageEntityCustomEmoji.document != null ? new um(tL_messageEntityCustomEmoji.document, fontMetricsInt) : new um(tL_messageEntityCustomEmoji.document_id, fontMetricsInt);
                                int i14 = messageEntity.offset;
                                spannableStringBuilder.setSpan(umVar, i14, messageEntity.length + i14, 33);
                            }
                        }
                    }
                } catch (Exception e) {
                    if4.g(e, true);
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
                        t89.e(spannableStringBuilder, i18, i21, z4);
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
                t89.e(spannableStringBuilder, i18, spannableStringBuilder.length(), z4);
            }
        } else {
            z = true;
        }
        CharSequence m = yx3.m(new SpannableStringBuilder(spannableStringBuilder), fontMetricsInt, false, null, 0);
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
                if4.g(e2, z);
            }
        }
        return m;
    }

    private void setHintGlass(uk5 uk5Var) {
        gw1 gw1Var = this.E3;
        if (gw1Var != null) {
            uk5Var.l(gw1Var.L);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void setSlowModeButtonVisible(boolean z) {
        int i;
        int i2 = z ? 0 : 8;
        i02 i02Var = this.G0;
        i02Var.setVisibility(i2);
        if (z) {
            i = ul.M(i02Var.b ? 26.0f : 16.0f);
        } else {
            i = 0;
        }
        az1 az1Var = this.F0;
        if (az1Var == null || az1Var.getPaddingRight() == i) {
            return;
        }
        this.F0.setPadding(0, ul.M(9.0f), i, ul.M(10.0f));
    }

    public final boolean A() {
        hq0 hq0Var = this.m0;
        return hq0Var != null && hq0Var.w;
    }

    public final mz1 A0(k97 k97Var, boolean z) {
        mz1 mz1Var = new mz1(k97Var.K1, k97Var.k, true, true);
        if (z) {
            az1 az1Var = this.F0;
            CharSequence[] charSequenceArr = {az1Var == null ? "" : az1Var.getTextToUse()};
            ArrayList Y = yw6.d0(this.R).Y(charSequenceArr, true, true);
            SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder(charSequenceArr[0].toString());
            k97.b(spannableStringBuilder, Y, true, true, false, true, 0);
            mz1Var.z = k97.C5(yx3.m(spannableStringBuilder, svb.o2.getFontMetricsInt(), false, null, 0), Y, svb.o2.getFontMetricsInt(), false);
        }
        return mz1Var;
    }

    public final void A1() {
        wc9 wc9Var = this.i1;
        if (wc9Var != null) {
            wc9Var.setPlaying(false);
        }
        if (this.T3 != null) {
            this.O3.R1(2, 0, this.P ? Integer.MAX_VALUE : 0, this.n7, 0L, true);
            this.n7 = 0L;
            this.K0.setEffect(0L);
        } else {
            k97 k97Var = MediaController.z().v0;
            if (k97Var != null && k97Var == this.S3) {
                MediaController.z().m(true, true, false, false);
            }
        }
        if (this.R3 != null) {
            if (j21.a) {
                to9.s(this.R3, new StringBuilder("delete file "));
            }
            new File(this.R3).delete();
        }
        MediaController.z().j(true);
        yw6 d0 = yw6.d0(this.R);
        long j = this.F3;
        gw1 gw1Var = this.E3;
        d0.E1(j, (gw1Var == null || !gw1Var.x4) ? 0L : gw1Var.c(), null);
        MediaController.z().F0(0, 0, false, false);
        this.X1 = 0L;
        O0(false);
        Q(true);
    }

    public final void A2(TLRPC.Chat chat, TLRPC.UserFull userFull) {
        tz1 tz1Var;
        this.B0 = false;
        boolean z = true;
        this.b = true;
        this.A0 = true;
        this.y0 = true;
        this.z0 = true;
        if (chat != null) {
            this.b1 = (se2.v(chat) || (se2.s(chat) && this.T2)) ? false : true;
            this.b = se2.t(chat);
            boolean q = se2.q(chat);
            this.A0 = q;
            boolean z2 = (this.b || q) ? false : true;
            this.B0 = z2;
            this.n = z2 ? 0.5f : 1.0f;
            v2();
            if (!this.B0 && (tz1Var = this.V0) != null) {
                tz1Var.K(-this.F3, !this.A0, !this.b);
            }
            this.y0 = se2.s(chat);
            this.z0 = se2.v(chat);
        } else if (userFull != null) {
            this.b1 = userFull.voice_messages_forbidden;
            this.L = userFull;
        }
        if (chat != null || userFull != null) {
            this.n1 = this.b1;
            this.k1 = chat != null ? !se2.v(chat) : userFull.voice_messages_forbidden;
            this.o1 = chat != null && se2.s(chat) && this.T2;
        }
        boolean z3 = this.k1 && this.A0 && !this.S7 && hre.a(getContext());
        this.l1 = z3;
        this.b1 = this.n1 && !z3;
        m0();
        if (this.k1 && !this.m1) {
            this.m1 = true;
            DictationAsr.j(this.q1);
            if (!wp3.h()) {
                wp3.k();
            }
        }
        float f = this.b1 ? 0.5f : 1.0f;
        a aVar = this.a1;
        aVar.setAlpha(f);
        aVar.invalidate();
        PorterDuffColorFilter porterDuffColorFilter = new PorterDuffColorFilter(this.b1 ? I0(svb.Ll) : -1, PorterDuff.Mode.SRC_IN);
        gy1 gy1Var = this.c1;
        gy1Var.setColorFilter(porterDuffColorFilter);
        gy1Var.invalidate();
        w2(false);
        boolean z4 = this.d1;
        if (!this.y0 && z4) {
            z4 = false;
        }
        if (this.l1 && this.o1) {
            z4 = qh7.e1().getBoolean("currentModeVideo", false);
        }
        if (this.z0 || z4 || this.l1) {
            z = z4;
        } else if (!this.T2) {
            z = false;
        }
        if (this.l1 && !this.o1) {
            z = false;
        }
        W1(z, false);
        g02 g02Var = this.a2;
        if (g02Var != null) {
            g02Var.d(k0());
        }
        gy1Var.invalidate();
    }

    public final boolean B() {
        zz1 C = C();
        return (TextUtils.equals(C.a, this.R2.a) && yw6.M(this.R2.b, C.b)) ? false : true;
    }

    public final void B0() {
        if (this.y6 != null || this.F0 == null) {
            return;
        }
        yp3 yp3Var = new yp3(this.F0);
        this.y6 = yp3Var;
        yp3Var.C = true;
        yp3Var.D = true;
        yp3Var.F = 0.0f;
        yp3Var.E = ul.M(5.0f);
        tb2 F0 = F0();
        if (F0 != null) {
            if (this.K6 == null) {
                this.K6 = new mp3();
            }
            if (F0.n == null) {
                F0.n = new l11((Object) this, (Object) F0, (byte) 20);
            }
        }
        int max = Math.max(this.F0.getWidth(), ul.q.x);
        yp3 yp3Var2 = this.y6;
        int M = ul.M(160.0f);
        yp3Var2.getClass();
        b3b b3bVar = yp3Var2.c;
        if (max <= 0 || M <= 0) {
            return;
        }
        int M2 = (ul.M(4.0f) + max) * M;
        int[] iArr = yp3Var2.G;
        if (iArr == null || iArr.length < M2) {
            try {
                yp3Var2.G = new int[M2];
            } catch (Throwable unused) {
            }
        }
        try {
            Bitmap createBitmap = Bitmap.createBitmap(ul.M(24.0f), ul.M(12.0f), Bitmap.Config.ARGB_8888);
            Canvas canvas = new Canvas(createBitmap);
            canvas.drawColor(-16777216);
            int i = yp3Var2.w;
            int i2 = yp3Var2.x;
            yp3Var2.w = 0;
            yp3Var2.x = createBitmap.getHeight();
            int f = yp3Var2.f(64, createBitmap, true);
            for (int i3 = 0; i3 < f; i3++) {
                float[] fArr = yp3Var2.i;
                int i4 = i3 * 3;
                b3bVar.h(fArr[i4], fArr[i4 + 1], 1.0f, -1.0f, 0.05f, 0.0f);
            }
            b3bVar.b(canvas, 1.0f);
            b3bVar.a();
            yp3Var2.k = 0;
            yp3Var2.w = i;
            yp3Var2.x = i2;
            createBitmap.recycle();
        } catch (Throwable unused2) {
        }
    }

    public final void B1(TL_iv.RichMessage richMessage) {
        gw1 gw1Var = this.E3;
        if (gw1Var != null) {
            yw6.d0(this.R).U1(gw1Var.a(), gw1Var.N5(gw1Var.F5), "", null, null, null, null, 0L, false, false, richMessage);
        }
        setRichDraftPreview(richMessage);
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:190:0x12c5  */
    /* JADX WARN: Type inference failed for: r0v24, types: [b12] */
    /* JADX WARN: Type inference failed for: r13v11 */
    /* JADX WARN: Type inference failed for: r13v8 */
    /* JADX WARN: Type inference failed for: r38v2 */
    /* JADX WARN: Type inference failed for: r38v3 */
    /* JADX WARN: Type inference failed for: r38v4 */
    /* JADX WARN: Type inference failed for: r38v6 */
    /* JADX WARN: Type inference failed for: r38v7 */
    /* JADX WARN: Type inference failed for: r38v8 */
    /* JADX WARN: Type inference failed for: r41v0, types: [byte, int] */
    /* JADX WARN: Type inference failed for: r4v100, types: [b12] */
    /* JADX WARN: Type inference failed for: r7v6 */
    /* JADX WARN: Type inference failed for: r7v7, types: [boolean, int] */
    /* JADX WARN: Type inference failed for: r7v8 */
    /* JADX WARN: Type inference failed for: r9v58 */
    /* JADX WARN: Type inference failed for: r9v59, types: [boolean, int] */
    /* JADX WARN: Type inference failed for: r9v61 */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public void B2(int i, boolean z) {
        boolean z2;
        char c;
        k02 k02Var;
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
        k02 k02Var2;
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
        m02 m02Var = m02.a;
        m02 m02Var2 = m02.b;
        Float valueOf = Float.valueOf(0.0f);
        this.H1 = SystemClock.uptimeMillis() + 1500;
        M2(i);
        Runnable runnable = this.g0;
        if (runnable != null) {
            ul.r(runnable);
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
                this.l7 = i;
                return;
            }
            boolean z7 = this.l7 == 3;
            if (!z7) {
                this.P = false;
                l lVar = this.D2;
                if (lVar != null) {
                    lVar.E.f(1, false, false);
                }
                yw6 d0 = yw6.d0(this.R);
                long j = this.F3;
                gw1 gw1Var = this.E3;
                d0.h2(j, (gw1Var == null || !gw1Var.x4) ? 0L : gw1Var.c(), this.P);
                this.X1 = 0L;
            }
            d0();
            this.l3 = true;
            tz1 tz1Var = this.V0;
            if (tz1Var != null) {
                tz1Var.setEnabled(false);
            }
            try {
                if (this.f3 == null) {
                    PowerManager.WakeLock newWakeLock = ((PowerManager) org.telegram.messenger.a.b.getSystemService("power")).newWakeLock(536870918, "telegram:audio_record_lock");
                    this.f3 = newWakeLock;
                    newWakeLock.acquire();
                }
            } catch (Exception e) {
                if4.f(e);
            }
            ul.f2(this.D3);
            e02 e02Var = this.O3;
            if (e02Var != null) {
                e02Var.C0(0);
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
            g02 g02Var = this.a2;
            if (g02Var != null) {
                g02Var.c();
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
            g02 g02Var2 = this.a2;
            if (g02Var2 != null) {
                g02Var2.d(k0());
            }
            this.Z0.setTranslationX(ul.M(20.0f));
            this.Z0.setAlpha(0.0f);
            byte b = this.l7;
            SlideTextView slideTextView2 = this.Z1;
            if (b != 3) {
                slideTextView2.setTranslationX(ul.M(20.0f));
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
            this.C2.h(this.l7 == 3);
            this.Z2 = false;
            X0();
            AnimatorSet animatorSet3 = new AnimatorSet();
            animatorSet3.playTogether(ObjectAnimator.ofFloat(this.R0, this.N4, 0.0f), ObjectAnimator.ofFloat(this.R0, this.P4, 0.0f), ObjectAnimator.ofFloat(this.a2, (Property<g02, Float>) property4, 1.0f), ObjectAnimator.ofFloat(this.a2, (Property<g02, Float>) property3, 1.0f), ObjectAnimator.ofFloat(this.Z0, (Property<k02, Float>) property, 0.0f), ObjectAnimator.ofFloat(this.Z0, (Property<k02, Float>) property2, 1.0f));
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
            hq0 hq0Var = this.m0;
            if (hq0Var != null) {
                animatorSet3.playTogether(ObjectAnimator.ofFloat(hq0Var, (Property<hq0, Float>) property4, f4), ObjectAnimator.ofFloat(this.m0, (Property<hq0, Float>) property3, f4), ObjectAnimator.ofFloat(this.m0, (Property<hq0, Float>) property2, f4));
            }
            AnimatorSet animatorSet4 = new AnimatorSet();
            animatorSet4.playTogether(ObjectAnimator.ofFloat(this.F0, (Property<az1, Float>) property2, k0() ? 1.0f : 0.0f), ObjectAnimator.ofFloat(this.f1, (Property<yx1, Float>) property2, 1.0f));
            if (!k0()) {
                animatorSet4.playTogether(ObjectAnimator.ofFloat(this.F0, this.R4, ul.M(20.0f)));
            }
            if (z7) {
                animatorSet4.playTogether(ObjectAnimator.ofFloat(this.i1, (Property<wc9, Float>) property2, 0.0f));
                animatorSet4.playTogether(ObjectAnimator.ofFloat(this.h1, (Property<g99, Float>) property2, 0.0f));
                animatorSet4.playTogether(ObjectAnimator.ofFloat(this.h1, (Property<g99, Float>) property3, 0.0f));
                animatorSet4.playTogether(ObjectAnimator.ofFloat(this.h1, (Property<g99, Float>) property4, 0.0f));
                animatorSet4.playTogether(ObjectAnimator.ofFloat(this.g1, (Property<poc, Float>) property2, 0.0f));
            }
            if (this.y2 != null) {
                animatorSet4.playTogether(n(ul.M(30.0f)), ObjectAnimator.ofFloat(this.y2, (Property<jy1, Float>) property2, 0.0f));
            }
            gwb gwbVar = this.e2;
            if (gwbVar != null) {
                animatorSet4.playTogether(ObjectAnimator.ofFloat(gwbVar, this.Q4, ul.M(30.0f)), ObjectAnimator.ofFloat(this.e2, this.O4, 0.0f));
                ViewPropertyAnimator viewPropertyAnimator = this.f2;
                if (viewPropertyAnimator != null) {
                    viewPropertyAnimator.cancel();
                    this.f2 = null;
                }
                cy1 cy1Var = this.g2;
                this.k2 = 0.0f;
                animatorSet4.playTogether(ObjectAnimator.ofFloat(cy1Var, (Property<cy1, Float>) property2, 0.0f), ObjectAnimator.ofFloat(this.g2, (Property<cy1, Float>) property3, 0.5f), ObjectAnimator.ofFloat(this.g2, (Property<cy1, Float>) property4, 0.5f));
            }
            b12 b12Var = this.I7;
            if (b12Var != null) {
                b12Var.e(0, false, true);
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
                    if4.f(e2);
                }
            }
            ul.M3(this.D3);
            this.b4 = false;
            if (!this.l3) {
                this.l7 = i;
                return;
            }
            m02 m02Var3 = m02Var;
            this.S.b().P4(this.F3, getThreadMessageId());
            this.l3 = false;
            tz1 tz1Var2 = this.V0;
            if (tz1Var2 != null) {
                tz1Var2.setEnabled(true);
            }
            AnimatorSet animatorSet5 = this.i3;
            if (animatorSet5 != null) {
                z2 = animatorSet5.isRunning();
                gy1 gy1Var = this.c1;
                if (gy1Var != null) {
                    gy1Var.setScaleX(1.0f);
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
            az1 az1Var = this.F0;
            if (az1Var != null) {
                az1Var.setVisibility(0);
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
                        wc9 wc9Var = this.i1;
                        if (wc9Var != null) {
                            wc9Var.setVisibility(8);
                        }
                        yx1 yx1Var = this.f1;
                        if (yx1Var != null) {
                            yx1Var.setAlpha(1.0f);
                            this.f1.setVisibility(0);
                        }
                        g99 g99Var = this.h1;
                        if (g99Var != null) {
                            g99Var.setProgress(0.0f);
                            this.h1.i();
                        }
                        f3 = 1.0f;
                    } else {
                        poc pocVar = this.g1;
                        if (pocVar != null) {
                            pocVar.setVisibility(8);
                            X0();
                        }
                        yx1 yx1Var2 = this.f1;
                        if (yx1Var2 != null) {
                            yx1Var2.setVisibility(0);
                            f3 = 1.0f;
                            this.f1.setAlpha(1.0f);
                        } else {
                            f3 = 1.0f;
                        }
                        wc9 wc9Var2 = this.i1;
                        if (wc9Var2 != null) {
                            wc9Var2.setVisibility(0);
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
                    g99 g99Var2 = this.h1;
                    if (g99Var2 != null) {
                        g99Var2.setAlpha(0.0f);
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
                        FrameLayout.LayoutParams layoutParams2 = new FrameLayout.LayoutParams(viewGroup.getMeasuredWidth() - (this.O2 == null ? f10.d(44.0f, this.K0.l(), 0) : 0), ul.M(44.0f));
                        layoutParams2.gravity = 80;
                        layoutParams2.leftMargin = ul.M(7.0f);
                        layoutParams2.rightMargin = ul.M(7.0f);
                        this.b2.addView(this.f1, layoutParams2);
                        this.g1.setVisibility(8);
                    }
                    X0();
                    AnimatorSet animatorSet7 = new AnimatorSet();
                    if (z) {
                        this.i1.setAllowDraw(false);
                        ValueAnimator ofFloat = ValueAnimator.ofFloat(0.0f, 1.0f);
                        ofFloat.addUpdateListener(new xw1(this, b2));
                        ofFloat.addListener(new i(this));
                        ofFloat.setDuration(this.d1 ? 490L : this.J1 ? 560L : 580L);
                        if (this.J1 && !this.d1) {
                            ofFloat.setInterpolator(new LinearInterpolator());
                        }
                        AnimatorSet animatorSet8 = new AnimatorSet();
                        ObjectAnimator ofFloat2 = ObjectAnimator.ofFloat(this.a2, (Property<g02, Float>) property4, 0.0f);
                        ObjectAnimator ofFloat3 = ObjectAnimator.ofFloat(this.a2, (Property<g02, Float>) property3, 0.0f);
                        ObjectAnimator ofFloat4 = ObjectAnimator.ofFloat(this.Z0, (Property<k02, Float>) property2, 0.0f);
                        ObjectAnimator ofFloat5 = ObjectAnimator.ofFloat(this.Z0, (Property<k02, Float>) property, -ul.M(20.0f));
                        ObjectAnimator ofFloat6 = ObjectAnimator.ofFloat(this.Z1, (Property<SlideTextView, Float>) property2, 0.0f);
                        ObjectAnimator ofFloat7 = ObjectAnimator.ofFloat(this.h1, (Property<g99, Float>) property2, 1.0f);
                        ObjectAnimator ofFloat8 = ObjectAnimator.ofFloat(this.h1, (Property<g99, Float>) property4, 1.0f);
                        ObjectAnimator ofFloat9 = ObjectAnimator.ofFloat(this.h1, (Property<g99, Float>) property3, 1.0f);
                        ObjectAnimator ofFloat10 = ObjectAnimator.ofFloat(this.R0, this.N4, 0.0f);
                        ObjectAnimator ofFloat11 = ObjectAnimator.ofFloat(this.R0, this.P4, 0.0f);
                        ObjectAnimator ofFloat12 = ObjectAnimator.ofFloat(this.F0, (Property<az1, Float>) property2, 0.0f);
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
                        g99 g99Var3 = this.h1;
                        if (g99Var3 != null) {
                            g99Var3.setAlpha(0.0f);
                            this.h1.setScaleX(0.0f);
                            this.h1.setScaleY(0.0f);
                        }
                        if (this.c1 != null) {
                            i8 = 1;
                            animatorSet8.playTogether(ObjectAnimator.ofFloat(this.a1, (Property<a, Float>) property2, 1.0f), ObjectAnimator.ofFloat(this.a1, (Property<a, Float>) property3, 1.0f), ObjectAnimator.ofFloat(this.a1, (Property<a, Float>) property4, 1.0f));
                            gy1 gy1Var2 = this.c1;
                            if (this.d1) {
                                m02Var3 = m02Var2;
                            }
                            gy1Var2.j(m02Var3, true);
                        } else {
                            i8 = 1;
                        }
                        hq0 hq0Var2 = this.m0;
                        if (hq0Var2 != null) {
                            float[] fArr = new float[i8];
                            fArr[0] = 0.0f;
                            ObjectAnimator ofFloat13 = ObjectAnimator.ofFloat(hq0Var2, (Property<hq0, Float>) property2, fArr);
                            hq0 hq0Var3 = this.m0;
                            float[] fArr2 = new float[i8];
                            fArr2[0] = 0.0f;
                            ObjectAnimator ofFloat14 = ObjectAnimator.ofFloat(hq0Var3, (Property<hq0, Float>) property3, fArr2);
                            hq0 hq0Var4 = this.m0;
                            float[] fArr3 = new float[i8];
                            fArr3[0] = 0.0f;
                            ObjectAnimator ofFloat15 = ObjectAnimator.ofFloat(hq0Var4, (Property<hq0, Float>) property4, fArr3);
                            Animator[] animatorArr2 = new Animator[3];
                            animatorArr2[0] = ofFloat13;
                            animatorArr2[i8] = ofFloat14;
                            animatorArr2[2] = ofFloat15;
                            animatorSet8.playTogether(animatorArr2);
                        }
                        animatorSet8.addListener(new wx1(this, (byte) 11));
                        boolean z8 = this.J1 && !this.d1;
                        animatorSet8.setDuration(z8 ? 120L : 150L);
                        animatorSet8.setStartDelay(z8 ? 0L : 150L);
                        if (this.d1) {
                            this.g1.setAlpha(0.0f);
                            c8 = 1;
                            c9 = 0;
                            animatorSet7.playTogether(ObjectAnimator.ofFloat(this.g1, (Property<poc, Float>) property2, 1.0f));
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
                                float interpolation = n63.j.getInterpolation(Math.max(0.0f, ((f5 - 0.38f) - 0.25f) / 0.37f));
                                wc9 wc9Var3 = this.i1;
                                if (this.J1) {
                                    interpolation = 1.0f;
                                }
                                wc9Var3.setAlpha(interpolation);
                                this.i1.invalidate();
                            }
                        }
                        this.a2.setScaleY(0.0f);
                        this.a2.setScaleX(0.0f);
                        this.Z0.setAlpha(0.0f);
                        this.Z0.setTranslationX(-ul.M(20.0f));
                        this.Z1.setAlpha(0.0f);
                        this.h1.setAlpha(1.0f);
                        this.h1.setScaleY(1.0f);
                        this.h1.setScaleX(1.0f);
                        this.N4.set(this.R0, valueOf);
                        this.P4.set(this.R0, valueOf);
                        this.F0.setAlpha(0.0f);
                        gy1 gy1Var3 = this.c1;
                        if (gy1Var3 != null) {
                            if (this.d1) {
                                m02Var3 = m02Var2;
                            }
                            gy1Var3.j(m02Var3, z);
                            this.a1.setAlpha(1.0f);
                            this.a1.setScaleX(1.0f);
                            this.a1.setScaleY(1.0f);
                        }
                        hq0 hq0Var5 = this.m0;
                        if (hq0Var5 != null) {
                            hq0Var5.setAlpha(0.0f);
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
                        v2();
                        X0();
                    }
                } else if (i == 2 || i == 5) {
                    gy1 gy1Var4 = this.c1;
                    if (gy1Var4 != null) {
                        gy1Var4.setVisibility(0);
                    }
                    this.Z2 = true;
                    X0();
                    ValueAnimator e0 = e0();
                    if (e0 != null) {
                        ul.f3(new mx1(this, (byte) 20), 80L);
                    }
                    AnimatorSet animatorSet10 = new AnimatorSet();
                    if (e0 == null) {
                        c3 = 0;
                        valueAnimator = e0;
                        i4 = 1;
                        animatorSet10.playTogether(ObjectAnimator.ofFloat(this.R0, this.N4, 1.0f), ObjectAnimator.ofFloat(this.R0, this.P4, this.B0 ? 0.5f : 1.0f), ObjectAnimator.ofFloat(this.a2, (Property<g02, Float>) property4, 0.0f), ObjectAnimator.ofFloat(this.a2, (Property<g02, Float>) property3, 0.0f));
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
                        ofFloat16.setInterpolator(n63.g);
                        AnimatorSet animatorSet11 = this.i3;
                        Animator[] animatorArr4 = new Animator[i9];
                        animatorArr4[c3] = ofFloat16;
                        animatorSet11.playTogether(animatorArr4);
                        this.D2.f();
                    }
                    hq0 hq0Var6 = this.m0;
                    if (hq0Var6 != null) {
                        float[] fArr5 = new float[i9];
                        fArr5[c3] = 1.0f;
                        ObjectAnimator ofFloat17 = ObjectAnimator.ofFloat(hq0Var6, (Property<hq0, Float>) property4, fArr5);
                        hq0 hq0Var7 = this.m0;
                        float[] fArr6 = new float[i9];
                        fArr6[c3] = 1.0f;
                        ObjectAnimator ofFloat18 = ObjectAnimator.ofFloat(hq0Var7, (Property<hq0, Float>) property3, fArr6);
                        hq0 hq0Var8 = this.m0;
                        float[] fArr7 = new float[i9];
                        fArr7[c3] = 1.0f;
                        ObjectAnimator ofFloat19 = ObjectAnimator.ofFloat(hq0Var8, (Property<hq0, Float>) property2, fArr7);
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
                        k02 k02Var3 = this.Z0;
                        float[] fArr9 = new float[i9];
                        fArr9[c3] = 0.0f;
                        ObjectAnimator ofFloat21 = ObjectAnimator.ofFloat(k02Var3, (Property<k02, Float>) property2, fArr9);
                        k02 k02Var4 = this.Z0;
                        float[] fArr10 = new float[i9];
                        fArr10[c3] = -ul.M(20.0f);
                        ObjectAnimator ofFloat22 = ObjectAnimator.ofFloat(k02Var4, (Property<k02, Float>) property, fArr10);
                        SlideTextView slideTextView6 = this.Z1;
                        float[] fArr11 = new float[i9];
                        fArr11[c3] = 0.0f;
                        ObjectAnimator ofFloat23 = ObjectAnimator.ofFloat(slideTextView6, (Property<SlideTextView, Float>) property2, fArr11);
                        SlideTextView slideTextView7 = this.Z1;
                        float[] fArr12 = new float[1];
                        fArr12[c3] = -ul.M(20.0f);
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
                        cy1 cy1Var2 = this.g2;
                        if (cy1Var2 != null && cy1Var2.getVisibility() == 0) {
                            this.g2.setScaleX(0.5f);
                            this.g2.setScaleY(0.5f);
                        }
                        cy1 cy1Var3 = this.m2;
                        if (cy1Var3 != null && cy1Var3.getVisibility() == 0) {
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
                            w1();
                            z5 = false;
                            animatorSet10.playTogether(ObjectAnimator.ofFloat(this.e2, this.O4, (L2() || this.W6) ? 0.0f : 1.0f), ObjectAnimator.ofFloat(this.e2, this.Q4, 0.0f));
                            animatorSet10.playTogether(z());
                            cy1 cy1Var4 = this.g2;
                            this.k2 = 1.0f;
                            r382 = true;
                            animatorSet10.playTogether(ObjectAnimator.ofFloat(cy1Var4, (Property<cy1, Float>) property2, 1.0f), ObjectAnimator.ofFloat(this.g2, (Property<cy1, Float>) property3, 1.0f), ObjectAnimator.ofFloat(this.g2, (Property<cy1, Float>) property4, 1.0f));
                        } else {
                            z5 = false;
                            r382 = true;
                        }
                        b12 b12Var2 = this.I7;
                        boolean z9 = z5;
                        int i10 = r382;
                        if (b12Var2 != null) {
                            b12Var2.e(z9 ? 1 : 0, z9, i10);
                        }
                        cy1 cy1Var5 = this.m2;
                        if (cy1Var5 != null) {
                            float[] fArr13 = new float[i10];
                            fArr13[z9 ? 1 : 0] = 1.0f;
                            ObjectAnimator ofFloat25 = ObjectAnimator.ofFloat(cy1Var5, (Property<cy1, Float>) property3, fArr13);
                            cy1 cy1Var6 = this.m2;
                            float[] fArr14 = new float[i10];
                            fArr14[z9 ? 1 : 0] = 1.0f;
                            ObjectAnimator ofFloat26 = ObjectAnimator.ofFloat(cy1Var6, (Property<cy1, Float>) property4, fArr14);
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
                            gy1 gy1Var5 = this.c1;
                            if (this.d1) {
                                m02Var3 = m02Var2;
                            }
                            gy1Var5.j(m02Var3, i10);
                        }
                        jy1 jy1Var = this.y2;
                        if (jy1Var != null) {
                            float[] fArr18 = new float[i10];
                            fArr18[0] = this.W6 ? 0.0f : 1.0f;
                            ObjectAnimator ofFloat30 = ObjectAnimator.ofFloat(jy1Var, (Property<jy1, Float>) property2, fArr18);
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
                            w1();
                            r38 = true;
                            animatorSet13.playTogether(ObjectAnimator.ofFloat(this.e2, this.Q4, 0.0f), ObjectAnimator.ofFloat(this.e2, this.O4, (L2() || this.W6) ? 0.0f : 1.0f));
                            animatorSet13.playTogether(z());
                            cy1 cy1Var7 = this.g2;
                            this.k2 = 1.0f;
                            z4 = false;
                            animatorSet13.playTogether(ObjectAnimator.ofFloat(cy1Var7, (Property<cy1, Float>) property2, 1.0f), ObjectAnimator.ofFloat(this.g2, (Property<cy1, Float>) property3, 1.0f), ObjectAnimator.ofFloat(this.g2, (Property<cy1, Float>) property4, 1.0f));
                        } else {
                            z4 = false;
                            r38 = true;
                        }
                        b12 b12Var3 = this.I7;
                        boolean z10 = z4;
                        int i11 = r38;
                        if (b12Var3 != null) {
                            b12Var3.e(z10 ? 1 : 0, z10, i11);
                        }
                        jy1 jy1Var2 = this.y2;
                        if (jy1Var2 != null) {
                            float[] fArr19 = new float[i11];
                            fArr19[z10 ? 1 : 0] = this.W6 ? 0.0f : 1.0f;
                            ObjectAnimator ofFloat31 = ObjectAnimator.ofFloat(jy1Var2, (Property<jy1, Float>) property2, fArr19);
                            ValueAnimator n2 = n(0.0f);
                            Animator[] animatorArr13 = new Animator[2];
                            animatorArr13[z10 ? 1 : 0] = ofFloat31;
                            animatorArr13[i11] = n2;
                            animatorSet13.playTogether(animatorArr13);
                        }
                        animatorSet13.setDuration(150L);
                        animatorSet13.setStartDelay(110L);
                        animatorSet13.addListener(new wx1(this, (byte) 12));
                        AnimatorSet animatorSet14 = this.i3;
                        Animator[] animatorArr14 = new Animator[i11];
                        animatorArr14[0] = animatorSet13;
                        animatorSet14.playTogether(animatorArr14);
                    }
                    animatorSet10.setDuration(150L);
                    animatorSet10.setStartDelay(this.D1 ? 0L : 700L);
                    animatorSet12.setDuration(this.D1 ? 110L : valueAnimator != null ? 140L : 200L);
                    animatorSet12.setStartDelay((this.D1 || valueAnimator != null) ? 0L : 200L);
                    if (valueAnimator == null || (k02Var2 = this.Z0) == null) {
                        i5 = 1;
                        c4 = 0;
                    } else {
                        k02Var2.animate().cancel();
                        this.Z0.setPivotX(0.0f);
                        this.Z0.setPivotY(r4.getHeight() / 2.0f);
                        AnimatorSet animatorSet15 = new AnimatorSet();
                        i5 = 1;
                        c4 = 0;
                        ObjectAnimator ofFloat32 = ObjectAnimator.ofFloat(this.Z0, (Property<k02, Float>) property2, 0.0f);
                        k02 k02Var5 = this.Z0;
                        animatorSet15.playTogether(ofFloat32, ObjectAnimator.ofFloat(k02Var5, (Property<k02, Float>) property, k02Var5.getTranslationX() - ul.M(6.0f)), ObjectAnimator.ofFloat(this.Z0, (Property<k02, Float>) property3, 0.94f), ObjectAnimator.ofFloat(this.Z0, (Property<k02, Float>) property4, 0.94f));
                        animatorSet15.setDuration(140L);
                        animatorSet15.setInterpolator(n63.g);
                        this.i3.playTogether(animatorSet15);
                    }
                    this.H = 0.0f;
                    z2();
                    az1 az1Var2 = this.F0;
                    float[] fArr20 = new float[i5];
                    fArr20[c4] = 1.0f;
                    ObjectAnimator ofFloat33 = ObjectAnimator.ofFloat(az1Var2, (Property<az1, Float>) property2, fArr20);
                    ofFloat33.setStartDelay(this.D1 ? 110L : this.s == 1.0f ? 300L : 700L);
                    ofFloat33.setDuration(200L);
                    if (valueAnimator != null) {
                        ofFloat33.setStartDelay((long) Math.max(300.0f, this.U5 - 120.0f));
                        ofFloat33.setDuration(320L);
                        ofFloat33.setInterpolator(n63.g);
                        i6 = 1;
                        c5 = 0;
                        this.i3.playTogether(valueAnimator);
                        AnimatorSet R2 = R2();
                        if (R2 != null) {
                            this.i3.playTogether(R2);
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
                        duration2.setInterpolator(n63.j);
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
                    g02 g02Var3 = this.a2;
                    if (g02Var3 != null) {
                        if (this.D1) {
                            g02Var3.setScaleX(0.0f);
                            this.a2.setScaleY(0.0f);
                        } else if (valueAnimator == null) {
                            g02Var3.b();
                        }
                    }
                } else {
                    gy1 gy1Var6 = this.c1;
                    if (gy1Var6 != null) {
                        gy1Var6.setVisibility(0);
                    }
                    AnimatorSet animatorSet18 = new AnimatorSet();
                    animatorSet18.playTogether(ObjectAnimator.ofFloat(this.R0, this.N4, 1.0f), ObjectAnimator.ofFloat(this.R0, this.P4, this.B0 ? 0.5f : 1.0f), ObjectAnimator.ofFloat(this.a2, (Property<g02, Float>) property4, 0.0f), ObjectAnimator.ofFloat(this.a2, (Property<g02, Float>) property3, 0.0f), ObjectAnimator.ofFloat(this.a1, (Property<a, Float>) property2, 1.0f));
                    l lVar6 = this.D2;
                    if (lVar6 != null) {
                        animatorSet18.playTogether(ObjectAnimator.ofFloat(lVar6, (Property<l, Float>) property2, 0.0f));
                        this.D2.f();
                    }
                    hq0 hq0Var9 = this.m0;
                    if (hq0Var9 != null) {
                        f2 = 1.0f;
                        animatorSet18.playTogether(ObjectAnimator.ofFloat(hq0Var9, (Property<hq0, Float>) property4, 1.0f), ObjectAnimator.ofFloat(this.m0, (Property<hq0, Float>) property3, 1.0f), ObjectAnimator.ofFloat(this.m0, (Property<hq0, Float>) property2, 1.0f));
                    } else {
                        f2 = 1.0f;
                    }
                    gy1 gy1Var7 = this.c1;
                    if (gy1Var7 != null) {
                        gy1Var7.setScaleX(f2);
                        this.c1.setScaleY(f2);
                        animatorSet18.playTogether(ObjectAnimator.ofFloat(this.a1, (Property<a, Float>) property2, f2));
                        gy1 gy1Var8 = this.c1;
                        if (this.d1) {
                            m02Var3 = m02Var2;
                        }
                        gy1Var8.j(m02Var3, true);
                    }
                    if (this.e2 != null) {
                        ViewPropertyAnimator viewPropertyAnimator4 = this.f2;
                        if (viewPropertyAnimator4 != null) {
                            viewPropertyAnimator4.cancel();
                            this.f2 = null;
                        }
                        w1();
                        i7 = 1;
                        r9 = 0;
                        animatorSet18.playTogether(ObjectAnimator.ofFloat(this.e2, this.O4, (L2() || this.W6) ? 0.0f : 1.0f), ObjectAnimator.ofFloat(this.e2, this.Q4, 0.0f));
                        animatorSet18.playTogether(z());
                        cy1 cy1Var8 = this.g2;
                        this.k2 = 1.0f;
                        animatorSet18.playTogether(ObjectAnimator.ofFloat(cy1Var8, (Property<cy1, Float>) property2, 1.0f), ObjectAnimator.ofFloat(this.g2, (Property<cy1, Float>) property3, 1.0f), ObjectAnimator.ofFloat(this.g2, (Property<cy1, Float>) property4, 1.0f));
                    } else {
                        r9 = 0;
                        i7 = 1;
                    }
                    ?? r4 = this.I7;
                    if (r4 != 0) {
                        r4.e(r9, r9, i7);
                    }
                    jy1 jy1Var3 = this.y2;
                    if (jy1Var3 != null) {
                        float[] fArr24 = new float[i7];
                        fArr24[r9] = this.W6 ? 0.0f : 1.0f;
                        ObjectAnimator ofFloat35 = ObjectAnimator.ofFloat(jy1Var3, (Property<jy1, Float>) property2, fArr24);
                        ValueAnimator n3 = n(0.0f);
                        Animator[] animatorArr17 = new Animator[2];
                        animatorArr17[r9] = ofFloat35;
                        animatorArr17[i7] = n3;
                        animatorSet18.playTogether(animatorArr17);
                    }
                    animatorSet18.setDuration(150L);
                    animatorSet18.setStartDelay(200L);
                    AnimatorSet animatorSet19 = new AnimatorSet();
                    k02 k02Var6 = this.Z0;
                    float[] fArr25 = new float[i7];
                    fArr25[r9] = 0.0f;
                    ObjectAnimator ofFloat36 = ObjectAnimator.ofFloat(k02Var6, (Property<k02, Float>) property2, fArr25);
                    k02 k02Var7 = this.Z0;
                    float[] fArr26 = new float[i7];
                    fArr26[r9] = ul.M(40.0f);
                    ObjectAnimator ofFloat37 = ObjectAnimator.ofFloat(k02Var7, (Property<k02, Float>) property, fArr26);
                    SlideTextView slideTextView8 = this.Z1;
                    float[] fArr27 = new float[i7];
                    fArr27[r9] = 0.0f;
                    ObjectAnimator ofFloat38 = ObjectAnimator.ofFloat(slideTextView8, (Property<SlideTextView, Float>) property2, fArr27);
                    SlideTextView slideTextView9 = this.Z1;
                    float[] fArr28 = new float[i7];
                    fArr28[r9] = ul.M(40.0f);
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
                    z2();
                    ObjectAnimator ofFloat41 = ObjectAnimator.ofFloat(this.F0, (Property<az1, Float>) property2, 1.0f);
                    ofFloat41.setStartDelay(this.s == 1.0f ? 150L : 450L);
                    ofFloat41.setDuration(200L);
                    this.i3.playTogether(animatorSet18, animatorSet19, ofFloat41, ofFloat40);
                }
                this.i3.addListener(new j(this, i));
                this.i3.start();
                k02Var = this.Z0;
                if (k02Var != null) {
                    k02Var.b();
                }
            }
            float f6 = 0.5f;
            gy1 gy1Var9 = this.c1;
            if (gy1Var9 != null) {
                gy1Var9.setVisibility(0);
            }
            AnimatorSet animatorSet20 = this.i3;
            ObjectAnimator ofFloat42 = ObjectAnimator.ofFloat(this.R0, this.N4, 1.0f);
            ay1 ay1Var = this.R0;
            xx1 xx1Var = this.P4;
            if (!this.B0) {
                f6 = 1.0f;
            }
            ObjectAnimator ofFloat43 = ObjectAnimator.ofFloat(ay1Var, xx1Var, f6);
            ObjectAnimator ofFloat44 = ObjectAnimator.ofFloat(this.a2, (Property<g02, Float>) property4, 0.0f);
            ObjectAnimator ofFloat45 = ObjectAnimator.ofFloat(this.a2, (Property<g02, Float>) property3, 0.0f);
            ObjectAnimator ofFloat46 = ObjectAnimator.ofFloat(this.C2, this.j4, 0.0f);
            ObjectAnimator ofFloat47 = ObjectAnimator.ofFloat(this.C2, this.k4, 0.0f);
            ObjectAnimator ofFloat48 = ObjectAnimator.ofFloat(this.a1, (Property<a, Float>) property2, 1.0f);
            ObjectAnimator ofFloat49 = ObjectAnimator.ofFloat(this.Z0, (Property<k02, Float>) property2, 0.0f);
            ObjectAnimator ofFloat50 = ObjectAnimator.ofFloat(this.a1, (Property<a, Float>) property2, 1.0f);
            ObjectAnimator ofFloat51 = ObjectAnimator.ofFloat(this.F0, (Property<az1, Float>) property2, 1.0f);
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
            hq0 hq0Var10 = this.m0;
            if (hq0Var10 != null) {
                AnimatorSet animatorSet21 = this.i3;
                float[] fArr30 = new float[i2];
                f = 1.0f;
                fArr30[c2] = 1.0f;
                ObjectAnimator ofFloat54 = ObjectAnimator.ofFloat(hq0Var10, (Property<hq0, Float>) property4, fArr30);
                hq0 hq0Var11 = this.m0;
                float[] fArr31 = new float[i2];
                fArr31[c2] = 1.0f;
                ObjectAnimator ofFloat55 = ObjectAnimator.ofFloat(hq0Var11, (Property<hq0, Float>) property3, fArr31);
                hq0 hq0Var12 = this.m0;
                float[] fArr32 = new float[i2];
                fArr32[c2] = 1.0f;
                ObjectAnimator ofFloat56 = ObjectAnimator.ofFloat(hq0Var12, (Property<hq0, Float>) property2, fArr32);
                Animator[] animatorArr20 = new Animator[3];
                animatorArr20[c2] = ofFloat54;
                animatorArr20[i2] = ofFloat55;
                animatorArr20[2] = ofFloat56;
                animatorSet21.playTogether(animatorArr20);
            } else {
                f = 1.0f;
            }
            gy1 gy1Var10 = this.c1;
            if (gy1Var10 != null) {
                gy1Var10.setScaleX(f);
                this.c1.setScaleY(f);
                i3 = 1;
                this.i3.playTogether(ObjectAnimator.ofFloat(this.a1, (Property<a, Float>) property2, f));
                this.c1.j(this.d1 ? m02Var2 : m02Var3, true);
            } else {
                i3 = 1;
            }
            if (this.y2 != null) {
                AnimatorSet animatorSet22 = this.i3;
                ValueAnimator n4 = n(0.0f);
                jy1 jy1Var4 = this.y2;
                float[] fArr33 = new float[i3];
                fArr33[0] = 1.0f;
                ObjectAnimator ofFloat57 = ObjectAnimator.ofFloat(jy1Var4, (Property<jy1, Float>) property2, fArr33);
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
                w1();
                z3 = true;
                r7 = 0;
                this.i3.playTogether(ObjectAnimator.ofFloat(this.e2, this.Q4, 0.0f), ObjectAnimator.ofFloat(this.e2, this.O4, L2() ? 0.0f : 1.0f));
                this.i3.playTogether(z());
                AnimatorSet animatorSet23 = this.i3;
                cy1 cy1Var9 = this.g2;
                this.k2 = 1.0f;
                animatorSet23.playTogether(ObjectAnimator.ofFloat(cy1Var9, (Property<cy1, Float>) property2, 1.0f), ObjectAnimator.ofFloat(this.g2, (Property<cy1, Float>) property3, 1.0f), ObjectAnimator.ofFloat(this.g2, (Property<cy1, Float>) property4, 1.0f));
            } else {
                r7 = 0;
                z3 = true;
            }
            ?? r0 = this.I7;
            if (r0 != 0) {
                r0.e(r7, r7, z3);
            }
            this.Z2 = z3;
            X0();
            this.i3.setDuration(150L);
            this.i3.addListener(new j(this, i));
            this.i3.start();
            k02Var = this.Z0;
            if (k02Var != null) {
            }
        }
        this.O3.c();
        F2(true);
        this.l7 = i;
        s0();
        if (this.l1) {
            x2(this.k7);
        }
    }

    public final zz1 C() {
        az1 az1Var = this.F0;
        CharSequence[] charSequenceArr = {ul.o1(az1Var == null ? "" : az1Var.getTextToUse())};
        ArrayList Y = yw6.d0(this.R).Y(charSequenceArr, true, true);
        CharSequence charSequence = charSequenceArr[0];
        int size = Y.size();
        for (int i = 0; i < size; i++) {
            TLRPC.MessageEntity messageEntity = (TLRPC.MessageEntity) Y.get(i);
            if (messageEntity.offset + messageEntity.length > charSequence.length()) {
                messageEntity.length = charSequence.length() - messageEntity.offset;
            }
        }
        zz1 zz1Var = new zz1();
        zz1Var.a = charSequence.toString();
        zz1Var.b = Y;
        return zz1Var;
    }

    public final ip3 C0() {
        ip3 ip3Var = this.j1;
        if (ip3Var != null) {
            return ip3Var;
        }
        ip3 ip3Var2 = new ip3(getContext(), new d(this));
        this.j1 = ip3Var2;
        return ip3Var2;
    }

    public final void C1(SpannableStringBuilder spannableStringBuilder, boolean z, int i, int i2) {
        if (this.F0 == null) {
            return;
        }
        SpannableStringBuilder spannableStringBuilder2 = new SpannableStringBuilder(spannableStringBuilder);
        yx3.m(spannableStringBuilder2, this.F0.getPaint().getFontMetricsInt(), false, null, 0);
        um[] umVarArr = (um[]) spannableStringBuilder2.getSpans(0, spannableStringBuilder2.length(), um.class);
        if (umVarArr != null) {
            for (um umVar : umVarArr) {
                umVar.applyFontMetrics(this.F0.getPaint().getFontMetricsInt(), jm.f());
            }
        }
        t89.c(spannableStringBuilder2);
        U();
        setFieldText(spannableStringBuilder2);
        E1(z, i, i2, 0L, true);
    }

    public final void C2() {
        int I0 = I0(svb.ag);
        int I02 = I0(svb.Je);
        int I03 = I0(svb.Vf);
        g99 g99Var = this.h1;
        if (g99Var != null) {
            g99Var.h(I0, "Cup Red");
            this.h1.h(I0, "Box Red");
            this.h1.h(I03, "Cup Grey");
            this.h1.h(I03, "Box Grey");
            this.h1.h(I03, "Box_Grey 2");
            this.h1.h(I03, "Line 1");
            this.h1.h(I03, "Line 2");
            this.h1.h(I03, "Line 3");
            this.h1.h(I02, "Line 1 Dup");
            this.h1.h(I02, "Line 2 Dup");
            this.h1.h(I02, "Line 3 Dup");
        }
    }

    public final float D(boolean z) {
        float f;
        float f2;
        in0 in0Var = this.K7;
        xa4 xa4Var = this.J7;
        if (z) {
            f = xa4Var.h ? xa4Var.g : xa4Var.f;
            f2 = in0Var.f ? 1.0f : 0.0f;
        } else {
            f = xa4Var.f;
            f2 = in0Var.e;
        }
        return ((this.v2 != null ? r2.getMeasuredHeight() : 0) * f2) + f;
    }

    public final svc D0() {
        svc svcVar = this.r1;
        if (svcVar != null) {
            return svcVar;
        }
        svc svcVar2 = new svc(getContext(), new c(this));
        this.r1 = svcVar2;
        return svcVar2;
    }

    /* JADX WARN: Code restructure failed: missing block: B:35:0x006e, code lost:
    
        if (r7 == false) goto L37;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public boolean D1() {
        oc b;
        ip3 ip3Var = this.j1;
        byte b2 = 0;
        if (ip3Var != null && ip3Var.r == 4) {
            return false;
        }
        boolean z = this.B6;
        gw1 gw1Var = this.E3;
        if (!z) {
            if (this.A6) {
                return true;
            }
            if (this.F0 != null && this.O2 == null && !this.s2 && !c() && ((gw1Var == null || !gw1Var.z()) && (b = pc.b(this.R, l())) != null)) {
                Editable text = this.F0.getText();
                String obj = text == null ? "" : text.toString();
                if (!TextUtils.isEmpty(obj.trim()) && !obj.trim().startsWith("/")) {
                    String str = this.O6;
                    if (str != null) {
                        boolean equals = str.equals(obj);
                        this.O6 = null;
                    }
                    o2();
                    this.A6 = true;
                    nc ncVar = this.x6;
                    if (ncVar != null) {
                        if (!ncVar.d) {
                            ncVar.d = true;
                            ncVar.d();
                        }
                        this.x6.e(true);
                    }
                    SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder(text);
                    int i = this.R;
                    byte b3 = 8;
                    lg2 lg2Var = new lg2(this, obj, b3);
                    TLRPC.TL_textWithEntities tL_textWithEntities = new TLRPC.TL_textWithEntities();
                    CharSequence[] charSequenceArr = {spannableStringBuilder};
                    tL_textWithEntities.entities = yw6.d0(i).Y(charSequenceArr, true, true);
                    CharSequence charSequence = charSequenceArr[0];
                    tL_textWithEntities.text = charSequence != null ? charSequence.toString() : "";
                    TLRPC.TL_messages_composeMessageWithAI tL_messages_composeMessageWithAI = new TLRPC.TL_messages_composeMessageWithAI();
                    tL_messages_composeMessageWithAI.text = tL_textWithEntities;
                    tL_messages_composeMessageWithAI.proofread = b.a;
                    tL_messages_composeMessageWithAI.emojify = b.b;
                    tL_messages_composeMessageWithAI.translate_to_lang = b.c;
                    TL_aicompose.InputAiComposeTone inputAiComposeTone = b.d;
                    if (!(inputAiComposeTone instanceof TL_aicompose.inputAiComposeToneSingleUse)) {
                        inputAiComposeTone = pc.d(inputAiComposeTone);
                    }
                    tL_messages_composeMessageWithAI.tone = inputAiComposeTone;
                    this.z6 = ConnectionsManager.getInstance(i).sendRequestTyped(tL_messages_composeMessageWithAI, new sc(b2), new c(lg2Var, b3));
                    return true;
                }
            }
        }
        boolean z2 = this.s2;
        nvb nvbVar = this.K4;
        if (z2 && !uic.h(this.R).p()) {
            yn9.r0(nvbVar, getContext(), new mx1(this, (byte) 15), new mx1(this, (byte) 16));
            return true;
        }
        if (!c()) {
            return E1(true, 0, 0, 0L, true);
        }
        xj.I(this.D3, gw1Var.a(), new ly1(this, (byte) 3), nvbVar);
        return true;
    }

    public final void D2() {
        yq9 yq9Var = this.r2;
        if (yq9Var != null) {
            boolean z = this.s2;
            boolean z2 = this.t2 != null && this.O2 == null;
            this.s2 = z2;
            iy1 iy1Var = this.K0;
            ImageView imageView = this.S0;
            ay1 ay1Var = this.R0;
            if (z2) {
                yq9Var.setResourcesProvider(this.K4);
                this.r2.set(this.t2);
                this.r2.setVisibility(0);
                az1 az1Var = this.F0;
                if (az1Var != null) {
                    az1Var.setVisibility(8);
                }
                ay1Var.setVisibility(8);
                imageView.setVisibility(0);
                iy1Var.setLocked(!uic.h(this.R).p());
            } else {
                yq9Var.setVisibility(8);
                az1 az1Var2 = this.F0;
                if (az1Var2 != null) {
                    az1Var2.setVisibility(0);
                }
                ay1Var.setVisibility(0);
                imageView.setVisibility(8);
                iy1Var.setLocked(false);
            }
            u2();
            if (z != this.s2) {
                Q(true);
            }
        }
    }

    public final boolean E() {
        az1 az1Var;
        Editable text;
        gw1 gw1Var = this.E3;
        if (gw1Var == null || gw1Var.z() || this.k6) {
            return false;
        }
        ip3 ip3Var = this.j1;
        if (ip3Var == null || !ip3Var.q()) {
            return this.s2 ? this.t2 != null : (this.Q3 != null || (az1Var = this.F0) == null || (text = az1Var.getText()) == null || TextUtils.isEmpty(text.toString().trim())) ? false : true;
        }
        return false;
    }

    /*  JADX ERROR: JadxRuntimeException in pass: IfRegionVisitor
        jadx.core.utils.exceptions.JadxRuntimeException: Can't remove SSA var: r11v37 org.telegram.ui.Components.ChatActivityEnterView, still in use, count: 2, list:
          (r11v37 org.telegram.ui.Components.ChatActivityEnterView) from 0x00ee: INVOKE 
          (r11v37 org.telegram.ui.Components.ChatActivityEnterView)
          (wrap:ax1:0x00ea: CONSTRUCTOR 
          (r37v0 'this' org.telegram.ui.Components.ChatActivityEnterView A[IMMUTABLE_TYPE, THIS])
          (r38v0 boolean)
          (r39v0 int)
          (r40v0 int)
          (r41v0 long)
         A[MD:(org.telegram.ui.Components.ChatActivityEnterView, boolean, int, int, long):void (m), WRAPPED] (LINE:235) call: ax1.<init>(org.telegram.ui.Components.ChatActivityEnterView, boolean, int, int, long):void type: CONSTRUCTOR)
         VIRTUAL call: org.telegram.ui.Components.ChatActivityEnterView.f2(java.lang.Runnable):boolean A[MD:(java.lang.Runnable):boolean (m), WRAPPED] (LINE:239)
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
    /* JADX WARN: Type inference failed for: r3v9, types: [k97, org.telegram.tgnet.TLRPC$WebPage] */
    /* JADX WARN: Type inference failed for: r5v2 */
    /* JADX WARN: Type inference failed for: r5v8 */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public boolean E1(final boolean r38, final int r39, final int r40, long r41, boolean r43) {
        /*
            Method dump skipped, instructions count: 1666
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: org.telegram.ui.Components.ChatActivityEnterView.E1(boolean, int, int, long, boolean):boolean");
    }

    public final void E2(boolean z) {
        boolean z2;
        TLRPC.TL_chatAdminRights tL_chatAdminRights;
        boolean y = ai3.y(this.F3);
        ImageView imageView = this.x2;
        if (y) {
            TLRPC.Chat M0 = qh7.s1(this.S.a).M0(Long.valueOf(-this.F3));
            this.V2 = qh7.s1(this.R).Z3.getBoolean("silent_" + this.F3, false);
            z2 = se2.T(M0) && (M0.creator || ((tL_chatAdminRights = M0.admin_rights) != null && tL_chatAdminRights.post_messages)) && !M0.megagroup;
            this.W2 = z2;
            if (imageView != null) {
                f63 f63Var = this.f0;
                if (f63Var == null) {
                    f63Var = new f63(getContext(), R.drawable.input_notify_on, svb.Ll);
                    this.f0 = f63Var;
                }
                f63Var.a(this.V2, false);
                imageView.setImageDrawable(this.f0);
            } else {
                z2 = false;
            }
            gwb gwbVar = this.e2;
            if (gwbVar != null) {
                x2(gwbVar.getVisibility() == 0 ? 1 : 0);
            }
        } else {
            z2 = false;
        }
        boolean z3 = (this.O3 == null || c() || !this.O3.e0()) ? false : true;
        boolean z4 = (!z3 || this.A2 || this.u3) ? false : true;
        if (z4) {
            h0();
        }
        jy1 jy1Var = this.y2;
        if (jy1Var != null) {
            if ((jy1Var.getTag() != null && z4) || (this.y2.getTag() == null && !z4)) {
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
            jy1 jy1Var2 = this.y2;
            if (jy1Var2 != null) {
                if (z4) {
                    jy1Var2.setVisibility(0);
                }
                this.y2.setPivotX(ul.M(24.0f));
                AnimatorSet animatorSet2 = new AnimatorSet();
                this.B2 = animatorSet2;
                animatorSet2.playTogether(ObjectAnimator.ofFloat(this.y2, (Property<jy1, Float>) View.ALPHA, z4 ? 1.0f : 0.0f), ObjectAnimator.ofFloat(this.y2, (Property<jy1, Float>) View.SCALE_X, z4 ? 1.0f : 0.1f), ObjectAnimator.ofFloat(this.y2, (Property<jy1, Float>) View.SCALE_Y, z4 ? 1.0f : 0.1f));
                this.B2.setDuration(180L);
                this.B2.addListener(new vx1(this, z4, (byte) 4));
                this.B2.start();
                return;
            }
            return;
        }
        jy1 jy1Var3 = this.y2;
        if (jy1Var3 == null) {
            if (imageView != null) {
                imageView.setVisibility(z2 ? 0 : 8);
                return;
            }
            return;
        }
        jy1Var3.setVisibility(z4 ? 0 : 8);
        this.y2.setAlpha(z4 ? 1.0f : 0.0f);
        this.y2.setScaleX(z4 ? 1.0f : 0.1f);
        this.y2.setScaleY(z4 ? 1.0f : 0.1f);
        if (imageView != null) {
            imageView.setVisibility((!z2 || this.y2.getVisibility() == 0) ? 8 : 0);
        }
        this.y2.setTranslationX(0.0f);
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
        this.Y5 = false;
        X0();
        if (this.e2 != null) {
            this.y = 0.0f;
            q2();
        }
        SlideTextView slideTextView = this.Z1;
        if (slideTextView != null) {
            slideTextView.setCancelToProgress(0.0f);
        }
        this.O3.c();
        F2(true);
    }

    public final tb2 F0() {
        for (ViewParent parent = getParent(); parent != null; parent = parent.getParent()) {
            if (parent instanceof tb2) {
                return (tb2) parent;
            }
        }
        return null;
    }

    public final void F1(boolean z, boolean z2, boolean z3) {
        if ((this.y3 != z || this.z3 != z2) && this.V0 != null) {
            if (this.X0 && !z3) {
                this.v4 = true;
                M0(false);
            } else if (z3) {
                o1();
            }
        }
        this.x3 = true;
        this.y3 = z;
        this.z3 = z2;
        tz1 tz1Var = this.V0;
        if (tz1Var != null) {
            tz1Var.H(true, z, z2, true);
        }
        N1(false, !this.Y2);
    }

    public void F2(boolean z) {
        G2(false, z);
    }

    public final void G() {
        if (this.T2 && this.d1) {
            this.O3.R1(5, 0, this.P ? Integer.MAX_VALUE : 0, this.n7, 0L, true);
            this.n7 = 0L;
            this.K0.setEffect(0L);
        } else {
            this.O3.C0(0);
            MediaController.z().F0(0, 0, false, false);
        }
        this.u3 = false;
        B2(2, true);
    }

    public final long G0() {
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

    public final void G1() {
        uk5 uk5Var = this.M;
        if (uk5Var == null) {
            return;
        }
        uk5Var.u(yx3.o(ul.U2(fg6.a0(null, null, 2131743359, ijc.k(this.E3.i(), true))), this.M.getTextPaint().getFontMetricsInt(), 20, new tw1(this, (byte) 10)));
        uk5 uk5Var2 = this.M;
        uk5Var2.h = uk5.a(uk5Var2.getText(), this.M.getTextPaint());
    }

    public final void G2(boolean z, boolean z2) {
        TLRPC.Chat chat;
        TLRPC.Peer peer;
        float f;
        float f2;
        float f3;
        az1 az1Var;
        hfa hfaVar;
        hfa hfaVar2;
        AnimatorSet animatorSet;
        yx1 yx1Var;
        if (this.O3 != null) {
            c0();
            if (this.S7) {
                peer = this.O3.j();
                chat = null;
            } else {
                TLRPC.Chat M0 = qh7.s1(this.R).M0(Long.valueOf(-this.F3));
                TLRPC.ChatFull N0 = qh7.s1(this.R).N0(-this.F3);
                TLRPC.Peer peer2 = N0 != null ? N0.default_send_as : null;
                chat = M0;
                peer = peer2;
            }
            if (peer == null && this.O3.w() != null && !this.O3.w().peers.isEmpty()) {
                peer = this.O3.w().peers.get(0).peer;
            }
            gw1 gw1Var = this.E3;
            boolean z3 = (z || peer == null || (this.O3.w() != null && this.O3.w().peers.size() <= 1) || S0() || W0() || (((animatorSet = this.i3) != null && animatorSet.isRunning() && !this.Y5) || (((yx1Var = this.f1) != null && yx1Var.getVisibility() == 0) || ((!this.S7 && ((se2.V(chat) && !se2.k(chat)) || se2.p0(chat))) || (gw1Var != null && gw1Var.g4 == 9))))) ? false : true;
            if (z3) {
                i0();
            }
            if (peer != null) {
                long j = peer.channel_id;
                int i = this.R;
                if (j != 0) {
                    TLRPC.Chat M02 = qh7.s1(i).M0(Long.valueOf(peer.channel_id));
                    if (M02 != null && (hfaVar2 = this.q0) != null) {
                        hfaVar2.setAvatar(M02);
                        this.q0.setContentDescription(fg6.a0(null, null, 2131754771, M02.title));
                    }
                } else {
                    TLRPC.User X1 = qh7.s1(i).X1(Long.valueOf(peer.user_id));
                    if (X1 != null && (hfaVar = this.q0) != null) {
                        hfaVar.setAvatar(X1);
                        this.q0.setContentDescription(fg6.a0(null, null, 2131754771, nx2.m(0, X1.first_name, X1.last_name)));
                    }
                }
            }
            hfa hfaVar3 = this.q0;
            boolean z4 = hfaVar3 != null && hfaVar3.getVisibility() == 0;
            int M = ul.M(2.0f);
            float f4 = 1.0f;
            if (z3) {
                f = 0.0f;
            } else {
                f = 1.0f;
                f4 = 0.0f;
            }
            hfa hfaVar4 = this.q0;
            if (hfaVar4 != null) {
                ViewGroup.MarginLayoutParams marginLayoutParams = (ViewGroup.MarginLayoutParams) hfaVar4.getLayoutParams();
                hfa hfaVar5 = this.q0;
                if (z3) {
                    f3 = ((-hfaVar5.getLayoutParams().width) - marginLayoutParams.leftMargin) - M;
                    f2 = 0.0f;
                } else {
                    f2 = ((-hfaVar5.getLayoutParams().width) - marginLayoutParams.leftMargin) - M;
                    f3 = 0.0f;
                }
            } else {
                f2 = 0.0f;
                f3 = 0.0f;
            }
            if (z4 != z3) {
                hfa hfaVar6 = this.q0;
                ValueAnimator valueAnimator = hfaVar6 == null ? null : (ValueAnimator) hfaVar6.getTag();
                if (valueAnimator != null) {
                    valueAnimator.cancel();
                    this.q0.setTag(null);
                }
                ay1 ay1Var = this.R0;
                if (!z3 && this.q0 != null && k0() && this.u3 && (az1Var = this.F0) != null && z2) {
                    float translationX = this.F0.getTranslationX() + az1Var.getLeft();
                    float translationX2 = ay1Var.getTranslationX() + ay1Var.getLeft();
                    this.q0.setVisibility(8);
                    this.q0.setTranslationX(0.0f);
                    this.q0.setAlpha(0.0f);
                    az1 az1Var2 = this.F0;
                    az1Var2.getViewTreeObserver().addOnPreDrawListener(new oz1(this, az1Var2, translationX, translationX2));
                    return;
                }
                if ((this.S7 || (gw1Var != null && gw1Var.a7() == 0 && gw1Var.g6)) && z2) {
                    ValueAnimator duration = ValueAnimator.ofFloat(0.0f, 1.0f).setDuration(150L);
                    hfa hfaVar7 = this.q0;
                    if (hfaVar7 != null) {
                        hfaVar7.setTranslationX(f3);
                    }
                    this.H = f3;
                    z2();
                    float f5 = f2;
                    float f6 = f4;
                    float f7 = f3;
                    duration.addUpdateListener(new nm(this, f7, f5, f, f6, (byte) 2));
                    duration.addListener(new pz1(this, z3, f, f7, f6, f5));
                    duration.start();
                    hfa hfaVar8 = this.q0;
                    if (hfaVar8 != null) {
                        hfaVar8.setTag(duration);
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
                hfa hfaVar9 = this.q0;
                if (hfaVar9 != null) {
                    hfaVar9.setVisibility(z5 ? 0 : 8);
                    this.q0.setTranslationX(f9);
                }
                float f10 = z5 ? f9 : 0.0f;
                ay1Var.setTranslationX(f10);
                this.H = f10;
                z2();
                hfa hfaVar10 = this.q0;
                if (hfaVar10 != null) {
                    hfaVar10.setAlpha(f8);
                    this.q0.setTag(null);
                }
            }
        }
    }

    public final void H() {
        cy1 cy1Var;
        gw1 gw1Var;
        if (this.M != null || (cy1Var = this.z2) == null || cy1Var.getRight() == 0 || (gw1Var = this.E3) == null || !tk0.d(gw1Var.t8)) {
            return;
        }
        if (qh7.s1(this.R).a4.getBoolean(Calendar.getInstance().get(1) + "bdayhint_" + gw1Var.a(), true)) {
            qh7.s1(this.R).a4.edit().putBoolean(Calendar.getInstance().get(1) + "bdayhint_" + gw1Var.a(), false).apply();
            uk5 uk5Var = new uk5(getContext(), 3);
            this.M = uk5Var;
            uk5Var.r(13.0f);
            setHintGlass(this.M);
            this.M.q(true);
            G1();
            this.M.setPadding(ul.M(12.0f), 0, ul.M(12.0f), 0);
            this.M.p(1.0f, -((getWidth() - ul.M(12.0f)) - ((this.z2.getMeasuredWidth() / 2.0f) + (this.z2.getX() + (this.e2.getX() + this.n2.getX())))));
            addView(this.M, n0f.d(-1, 200.0f, 48, 0.0f, -192.0f, 0.0f, 0.0f));
            uk5 uk5Var2 = this.M;
            uk5Var2.r0 = new mx1(this, (byte) 24);
            uk5Var2.d = 8000L;
            uk5Var2.w();
        }
    }

    public final boolean H0(float[] fArr) {
        iy1 iy1Var = this.K0;
        if (iy1Var != null && iy1Var.p0) {
            int[] iArr = new int[2];
            iy1Var.getLocationInWindow(iArr);
            iArr[0] = iArr[0] - Math.round(iy1Var.getTranslationX());
            iArr[1] = iArr[1] - Math.round(iy1Var.getTranslationY());
            View rootView = iy1Var.getRootView();
            if (rootView == null || rootView.getWidth() <= 0 || ((iArr[0] + iy1Var.k0) - iy1Var.m0 <= rootView.getWidth() && iArr[0] + iy1Var.k0 + iy1Var.m0 >= 0.0f)) {
                fArr[0] = iArr[0] + iy1Var.k0;
                fArr[1] = iArr[1] + iy1Var.l0;
                fArr[2] = iy1Var.m0;
                fArr[3] = r4 + iy1Var.n0;
                fArr[4] = r0 + iy1Var.o0;
                return true;
            }
        }
        return false;
    }

    public final void H1(qm6 qm6Var, boolean z) {
        this.z7 = qm6Var;
        if (qm6Var.m() == 1 && ((TL_bots.BotInfo) qm6Var.n(0)).user_id == this.F3) {
            TL_bots.BotInfo botInfo = (TL_bots.BotInfo) qm6Var.n(0);
            TL_bots.BotMenuButton botMenuButton = botInfo.menu_button;
            if (botMenuButton instanceof TL_bots.TL_botMenuButton) {
                TL_bots.TL_botMenuButton tL_botMenuButton = (TL_bots.TL_botMenuButton) botMenuButton;
                this.j0 = tL_botMenuButton.text;
                this.k0 = tL_botMenuButton.url;
                this.T7 = 3;
            } else if (botInfo.commands.isEmpty()) {
                this.T7 = 1;
            } else {
                this.T7 = 2;
            }
        } else {
            this.T7 = 1;
        }
        gq0 gq0Var = this.o0;
        if (gq0Var != null) {
            gq0Var.E(qm6Var);
        }
        r2(z);
        N(z);
    }

    public final void H2() {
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
            x2(this.k7);
        }
        if (this.S7) {
            Y();
            boolean w = w();
            int i = this.R;
            if (w) {
                int[] iArr = qh7.s1(i).W3;
                b = (iArr == null || iArr.length <= 2) ? 400 : iArr[2];
            } else {
                b = nk5.b(i, (int) starsPrice, 1);
            }
            if (this.d0 != b) {
                this.d0 = b;
                if (b > 0) {
                    int i2 = b - this.e0;
                    if (i2 <= (this.S7 ? 5 : 100)) {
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
                        this.c0.setTextColor(I0(i2 < 0 ? svb.p7 : svb.y6));
                        return;
                    }
                }
                NumberTextView numberTextView2 = this.c0;
                if (numberTextView2 != null) {
                    numberTextView2.animate().alpha(0.0f).scaleX(0.5f).scaleY(0.5f).setDuration(100L).setListener(new wx1(this, (byte) 3));
                }
            }
        }
    }

    public final void I() {
        az1 az1Var = this.F0;
        boolean z = ((az1Var != null && !TextUtils.isEmpty(az1Var.getText())) || this.o3 || this.Z3 || T0()) ? false : true;
        if (z) {
            X();
        }
        hq0 hq0Var = this.m0;
        if (hq0Var != null) {
            boolean z2 = hq0Var.f;
            if (z2 != z) {
                hq0Var.f = z;
                hq0Var.requestLayout();
                hq0Var.invalidate();
            }
            if (z2 != this.m0.f) {
                ay1 ay1Var = this.R0;
                Float valueOf = Float.valueOf(ay1Var.getX());
                HashMap hashMap = this.C0;
                hashMap.put(ay1Var, valueOf);
                az1 az1Var2 = this.F0;
                if (az1Var2 != null) {
                    hashMap.put(az1Var2, Float.valueOf(az1Var2.getX()));
                }
            }
        }
    }

    public final int I0(int i) {
        if (i == svb.Uf) {
            i = svb.Pe;
        }
        nvb nvbVar = this.K4;
        return nvbVar != null ? nvbVar.j(i) : svb.x0(null, i, false);
    }

    public final void I1(int i, boolean z, boolean z2) {
        this.d3 = i;
        if (this.e3 == z) {
            return;
        }
        this.e3 = z;
        r2(z2);
    }

    /* JADX WARN: Code restructure failed: missing block: B:12:0x0056, code lost:
    
        if (((java.lang.Integer) vea.B(r9.R).f.g(r9.F3, 0)).intValue() > 0) goto L15;
     */
    /* JADX WARN: Removed duplicated region for block: B:23:0x00a4 A[ADDED_TO_REGION] */
    /* JADX WARN: Removed duplicated region for block: B:30:0x00e0  */
    /* JADX WARN: Removed duplicated region for block: B:33:? A[RETURN, SYNTHETIC] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void I2() {
        int i;
        int currentTime = ConnectionsManager.getInstance(this.R).getCurrentTime();
        ul.r(this.I0);
        this.I0 = null;
        TLRPC.ChatFull chatFull = this.S2;
        if (chatFull != null && chatFull.slowmode_seconds != 0 && chatFull.slowmode_next_send_date <= currentTime) {
            boolean z = ((Integer) vea.B(this.R).h.g(this.F3, 0)).intValue() > 0;
            if (!z) {
            }
            if (!se2.N(qh7.s1(this.S.a).M0(Long.valueOf(this.S2.id))) && !se2.i0(this.S2)) {
                i = this.S2.slowmode_seconds;
                this.H0 = z ? ConnectionsManager.DEFAULT_DATACENTER_ID : 2147483646;
                if (this.H0 != 0 || i <= 0) {
                    this.H0 = 0;
                } else {
                    String i0 = ul.i0(Math.max(1, i), false);
                    i02 i02Var = this.G0;
                    ((tta) i02Var.c).l(i0, false);
                    i02Var.invalidate();
                    e02 e02Var = this.O3;
                    if (e02Var != null) {
                        e02Var.d1(i02Var, ((tta) i02Var.c).getText(), false);
                    }
                    tw1 tw1Var = new tw1(this, (byte) 29);
                    this.I0 = tw1Var;
                    ul.f3(tw1Var, 100L);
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
                qh7.s1(this.S.a).e3(0, this.S2.id, true);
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

    public final boolean J0() {
        return this.T7 == 3;
    }

    /* JADX WARN: Code restructure failed: missing block: B:32:0x0098, code lost:
    
        if (r7.getInt("answered_" + getTopicKeyString(), 0) != r5.f1()) goto L37;
     */
    /* JADX WARN: Code restructure failed: missing block: B:33:0x00bc, code lost:
    
        r5 = false;
     */
    /* JADX WARN: Code restructure failed: missing block: B:50:0x00ba, code lost:
    
        if (r7.getInt("closed_botkeyboard_" + getTopicKeyString(), 0) == r5.f1()) goto L41;
     */
    /* JADX WARN: Removed duplicated region for block: B:23:0x005b  */
    /* JADX WARN: Removed duplicated region for block: B:26:0x0068  */
    /* JADX WARN: Removed duplicated region for block: B:52:0x00df  */
    /* JADX WARN: Removed duplicated region for block: B:59:0x005e  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void J1(k97 k97Var, boolean z, boolean z2) {
        TLRPC.TL_replyKeyboardMarkup tL_replyKeyboardMarkup;
        az1 az1Var;
        k97 k97Var2 = this.I3;
        if (k97Var2 != null && k97Var2 == this.b3 && k97Var2 != k97Var) {
            this.L3 = k97Var;
            return;
        }
        k97 k97Var3 = this.b3;
        if (k97Var3 != null) {
            if (k97Var3 == k97Var) {
                return;
            }
        } else if (k97Var == null) {
            return;
        }
        if (this.w2 == null) {
            qz1 qz1Var = new qz1(this, this.D3, this.K4);
            this.w2 = qz1Var;
            qz1Var.setVisibility(8);
            this.Y0 = false;
            this.w2.setDelegate(new lx1(this));
            this.c2.addView(this.w2);
        }
        this.b3 = k97Var;
        if (k97Var != null) {
            TLRPC.ReplyMarkup replyMarkup = k97Var.k.reply_markup;
            if (replyMarkup instanceof TLRPC.TL_replyKeyboardMarkup) {
                tL_replyKeyboardMarkup = (TLRPC.TL_replyKeyboardMarkup) replyMarkup;
                this.c3 = tL_replyKeyboardMarkup;
                qz1 qz1Var2 = this.w2;
                Point point = ul.q;
                qz1Var2.setPanelHeight(point.x <= point.y ? this.n3 : this.m3);
                if (this.c3 == null) {
                    SharedPreferences sharedPreferences = qh7.s1(this.R).a4;
                    if (this.b3 != this.I3 && k97Var != null) {
                        if (this.c3.single_use) {
                        }
                        if (!this.c3.is_persistent) {
                        }
                    }
                    boolean z3 = true;
                    boolean z4 = z ? z3 : false;
                    this.w2.setButtons(this.c3);
                    if (z4 && (((az1Var = this.F0) == null || az1Var.length() == 0) && !T0())) {
                        h2(1, 1, true, true);
                    }
                } else if (T0() && this.U2 == 1) {
                    if (z2) {
                        this.e4 = true;
                        o1();
                    } else {
                        h2(0, 1, true, true);
                    }
                }
                r2(true);
            }
        }
        tL_replyKeyboardMarkup = null;
        this.c3 = tL_replyKeyboardMarkup;
        qz1 qz1Var22 = this.w2;
        Point point2 = ul.q;
        qz1Var22.setPanelHeight(point2.x <= point2.y ? this.n3 : this.m3);
        if (this.c3 == null) {
        }
        r2(true);
    }

    public final void J2() {
        iy1 iy1Var = this.K0;
        if (iy1Var == null) {
            return;
        }
        boolean z = this.J1 && this.T1 && !this.u3 && !u1();
        tw1 tw1Var = this.b6;
        ul.r(tw1Var);
        if (z) {
            ul.f3(tw1Var, 250L);
        } else {
            iy1Var.setIconDimmed(false);
        }
    }

    public final void K() {
        gw1 gw1Var = this.E3;
        if (gw1Var == null) {
            return;
        }
        A2(gw1Var.e, gw1Var.t8);
    }

    public final boolean K0() {
        az1 az1Var = this.F0;
        return az1Var != null && az1Var.length() > 0;
    }

    public final void K1(k97 k97Var, String str, boolean z, boolean z2) {
        az1 az1Var;
        tea b;
        String str2;
        if (str == null || getVisibility() != 0 || (az1Var = this.F0) == null) {
            return;
        }
        r16 = null;
        TLRPC.User user = null;
        if (!z) {
            if (this.H0 > 0 && !c()) {
                e02 e02Var = this.O3;
                if (e02Var != null) {
                    i02 i02Var = this.G0;
                    e02Var.d1(i02Var, ((tta) i02Var.c).getText(), true);
                    return;
                }
                return;
            }
            TLRPC.User X1 = (k97Var == null || !ai3.y(this.F3)) ? null : qh7.s1(this.S.a).X1(Long.valueOf(k97Var.k.from_id.user_id));
            if ((this.d3 != 1 || z2) && X1 != null && X1.bot && !str.contains("@")) {
                Locale locale = Locale.US;
                b = tea.b(xg4.y(str, "@", ijc.p(X1)), this.F3, this.I3, getThreadMessage(), null, false, null, null, null, true, 0, 0, null, false);
            } else {
                b = tea.b(str, this.F3, this.I3, getThreadMessage(), null, false, null, null, null, true, 0, 0, null, false);
            }
            gw1 gw1Var = this.E3;
            b.K = gw1Var != null ? gw1Var.X6() : null;
            b.O = this.n7;
            this.n7 = 0L;
            this.K0.setEffect(0L);
            u(b);
            vea.B(this.R).q0(b);
            return;
        }
        String obj = az1Var.getText().toString();
        if (k97Var != null && ai3.y(this.F3)) {
            user = qh7.s1(this.S.a).X1(Long.valueOf(k97Var.k.from_id.user_id));
        }
        TLRPC.User user2 = user;
        if ((this.d3 != 1 || z2) && user2 != null && user2.bot && !str.contains("@")) {
            Locale locale2 = Locale.US;
            str2 = xg4.y(str, "@", ijc.p(user2)) + " " + obj.replaceFirst("^/[a-zA-Z@\\d_]{1,255}(\\s|$)", "");
        } else {
            StringBuilder l = f10.l(str, " ");
            l.append(obj.replaceFirst("^/[a-zA-Z@\\d_]{1,255}(\\s|$)", ""));
            str2 = l.toString();
        }
        this.G3 = true;
        this.F0.setText(str2);
        az1 az1Var2 = this.F0;
        az1Var2.setSelection(az1Var2.getText().length());
        this.G3 = false;
        e02 e02Var2 = this.O3;
        if (e02Var2 != null) {
            e02Var2.T0(this.F0.getText(), true, false);
        }
        if (this.o3 || this.U2 != -1) {
            return;
        }
        n1();
    }

    public final long K2(String str, Runnable runnable) {
        long j;
        to1 to1Var;
        RecordCircle recordCircle;
        if (!TextUtils.isEmpty(str)) {
            this.R6 = true;
        }
        try {
            if (!this.u3 && this.Q3 != null) {
                A1();
                if (runnable == null) {
                    j = 420;
                    if (!this.u3 || ((recordCircle = this.C2) != null && ChatActivityEnterView.this.j5)) {
                        this.X1 = 0L;
                        this.D1 = true;
                        G();
                    }
                    to1Var = new to1(this, str, runnable, (byte) 9);
                    if (j <= 0 || runnable == null) {
                        ul.f3(to1Var, j);
                        return j;
                    }
                    to1Var.run();
                    return j;
                }
            }
            G();
            to1Var = new to1(this, str, runnable, (byte) 9);
            if (j <= 0) {
            }
            ul.f3(to1Var, j);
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

    public final void L() {
        nvb nvbVar;
        BlendMode blendMode;
        int i = Build.VERSION.SDK_INT;
        cy1 cy1Var = this.g2;
        ay1 ay1Var = this.R0;
        boolean z = false;
        if (i < 29 || ((nvbVar = this.K4) == null ? !svb.I.o() : !nvbVar.b())) {
            if (this.q7) {
                this.q7 = false;
                S1(ay1Var, false, null);
                S1(cy1Var, false, null);
                S1(this.F0, false, null);
                return;
            }
            return;
        }
        if (this.o7 == null) {
            this.o7 = new Paint();
        }
        Paint paint = this.p7;
        if (paint == null) {
            paint = new Paint();
            this.p7 = paint;
        }
        Paint[] paintArr = {this.o7, paint};
        for (int i2 = 0; i2 < 2; i2++) {
            Paint paint2 = paintArr[i2];
            blendMode = BlendMode.PLUS;
            paint2.setBlendMode(blendMode);
            paint2.setColorFilter(new PorterDuffColorFilter(-1, PorterDuff.Mode.SRC_IN));
        }
        this.o7.setAlpha(yt7.I2);
        this.o7.setColorFilter(new PorterDuffColorFilter(qo2.f(0.2f, -1, I0(svb.Pe) | (-16777216)), PorterDuff.Mode.SRC_IN));
        this.p7.setAlpha(yt7.T1);
        this.q7 = true;
        S1(ay1Var, true, this.o7);
        S1(cy1Var, true, this.o7);
        az1 az1Var = this.F0;
        if (az1Var != null && az1Var.length() == 0) {
            z = true;
        }
        S1(az1Var, z, this.p7);
    }

    public final void L0() {
        uk5 uk5Var = this.O;
        if (uk5Var != null) {
            uk5Var.f(true);
        }
        uk5 uk5Var2 = this.M;
        if (uk5Var2 != null) {
            uk5Var2.f(true);
        }
    }

    public final void L1(int i, long j) {
        boolean z;
        this.F3 = j;
        ul.e3(new mx1(this, (byte) 1));
        if (this.R != i) {
            this.z4.e();
            yt7 f = yt7.f(this.R);
            int i2 = yt7.n2;
            f.n(this, i2);
            yt7 f2 = yt7.f(this.R);
            int i3 = yt7.q2;
            f2.n(this, i3);
            yt7 f3 = yt7.f(this.R);
            int i4 = yt7.r2;
            f3.n(this, i4);
            yt7 f4 = yt7.f(this.R);
            int i5 = yt7.o2;
            f4.n(this, i5);
            yt7 f5 = yt7.f(this.R);
            int i6 = yt7.Z5;
            f5.n(this, i6);
            yt7 f6 = yt7.f(this.R);
            int i7 = yt7.p2;
            f6.n(this, i7);
            yt7 f7 = yt7.f(this.R);
            int i8 = yt7.m2;
            f7.n(this, i8);
            yt7 f8 = yt7.f(this.R);
            int i9 = yt7.s;
            f8.n(this, i9);
            yt7 f9 = yt7.f(this.R);
            int i10 = yt7.t2;
            f9.n(this, i10);
            yt7 f10 = yt7.f(this.R);
            int i11 = yt7.v2;
            f10.n(this, i11);
            yt7 f11 = yt7.f(this.R);
            int i12 = yt7.g2;
            f11.n(this, i12);
            yt7 f12 = yt7.f(this.R);
            int i13 = yt7.B0;
            f12.n(this, i13);
            yt7 f13 = yt7.f(this.R);
            int i14 = yt7.K;
            f13.n(this, i14);
            yt7 f14 = yt7.f(this.R);
            int i15 = yt7.p1;
            f14.n(this, i15);
            yt7 f15 = yt7.f(this.R);
            int i16 = yt7.u2;
            f15.n(this, i16);
            yt7 f16 = yt7.f(this.R);
            int i17 = yt7.U2;
            f16.n(this, i17);
            yt7 f17 = yt7.f(this.R);
            int i18 = yt7.b3;
            f17.n(this, i18);
            yt7 f18 = yt7.f(this.R);
            int i19 = yt7.k5;
            f18.n(this, i19);
            yt7 f19 = yt7.f(this.R);
            int i20 = yt7.T3;
            f19.n(this, i20);
            this.R = i;
            this.S = k5.a(i);
            yt7.f(this.R).b(this, i2);
            yt7.f(this.R).b(this, i3);
            yt7.f(this.R).b(this, i4);
            yt7.f(this.R).b(this, i5);
            yt7.f(this.R).b(this, i6);
            yt7.f(this.R).b(this, i7);
            yt7.f(this.R).b(this, i8);
            yt7.f(this.R).b(this, i9);
            yt7.f(this.R).b(this, i10);
            yt7.f(this.R).b(this, i11);
            yt7.f(this.R).b(this, i12);
            yt7.f(this.R).b(this, i13);
            yt7.f(this.R).b(this, i14);
            yt7.f(this.R).b(this, i15);
            yt7.f(this.R).b(this, i16);
            yt7.f(this.R).b(this, i17);
            yt7.f(this.R).b(this, i18);
            yt7.f(this.R).b(this, i19);
            yt7.f(this.R).b(this, i20);
            z = true;
        } else {
            z = true;
        }
        this.A0 = z;
        if (ai3.y(this.F3)) {
            this.A0 = se2.q(qh7.s1(this.S.a).M0(Long.valueOf(-this.F3)));
        }
        E2(false);
        y2(false);
        P();
        K();
        w2(false);
        if (this.F0 != null) {
            gw1 gw1Var = this.E3;
            F2((gw1Var == null || !gw1Var.getFragmentBeginToShow()) ? false : z);
        }
    }

    public final boolean L2() {
        az1 az1Var;
        if (this.R6) {
            return true;
        }
        if (this.s1 && ((az1Var = this.F0) == null || az1Var.length() == 0)) {
            this.s1 = false;
        }
        return this.s1;
    }

    @Override // jua
    public final void M(int i, boolean z) {
        k97 k97Var;
        az1 az1Var;
        TLRPC.TL_replyKeyboardMarkup tL_replyKeyboardMarkup;
        boolean z2;
        int i2;
        int i3;
        fbd fbdVar;
        boolean z3 = false;
        if (this.G2 != 0) {
            this.A3 = i;
            this.B3 = z;
            this.o3 = i > 0;
            I();
            return;
        }
        if (i > ul.M(50.0f) && this.o3 && !ul.E) {
            if (z) {
                this.n3 = i;
                qh7.d1().edit().putInt("kbd_height_land3", this.n3).commit();
            } else {
                this.m3 = i;
                qh7.d1().edit().putInt("kbd_height", this.m3).commit();
            }
        }
        if (this.o3 && this.X0 && this.V0 == null) {
            this.X0 = false;
        }
        boolean T0 = T0();
        kua kuaVar = this.b2;
        gw1 gw1Var = this.E3;
        if (T0) {
            int i4 = z ? this.n3 : this.m3;
            if (gw1Var != null && gw1Var.getParentLayout() != null) {
                i4 -= ((ActionBarLayout) gw1Var.getParentLayout()).u(false);
            }
            if (this.U2 == 1) {
                qz1 qz1Var = this.w2;
                if (!qz1Var.f) {
                    i4 = Math.min(qz1Var.getKeyboardHeight(), i4);
                }
            }
            int i5 = this.U2;
            View view = i5 == 0 ? this.V0 : i5 == 1 ? this.w2 : null;
            qz1 qz1Var2 = this.w2;
            if (qz1Var2 != null) {
                qz1Var2.setPanelHeight(i4);
                fbd fbdVar2 = this.H7;
                if (fbdVar2 != null && i4 > 0 && this.U2 == 1) {
                    ((ibd) fbdVar2).h(i4);
                }
            }
            if (view != null) {
                FrameLayout.LayoutParams layoutParams = (FrameLayout.LayoutParams) view.getLayoutParams();
                if (!this.p4 && !this.o4 && (((i2 = layoutParams.width) != (i3 = ul.q.x) || layoutParams.height != i4) && ((fbdVar = this.H7) == null || i2 != -1 || layoutParams.height != -1))) {
                    if (fbdVar == null) {
                        layoutParams.width = i3;
                        layoutParams.height = i4;
                        view.setLayoutParams(layoutParams);
                    }
                    if (kuaVar != null) {
                        int i6 = this.p3;
                        this.p3 = layoutParams.height;
                        kuaVar.requestLayout();
                        k1();
                        if (this.X2 && !this.o3 && i6 != this.p3 && t1()) {
                            AnimatorSet animatorSet = new AnimatorSet();
                            this.W0 = animatorSet;
                            if (this.H7 != null) {
                                animatorSet.playTogether(ValueAnimator.ofFloat(this.p3 - i6, 0.0f));
                            } else {
                                animatorSet.playTogether(ObjectAnimator.ofFloat(view, (Property<View, Float>) View.TRANSLATION_Y, this.p3 - i6, 0.0f));
                            }
                            this.W0.setInterpolator(jb.w);
                            this.W0.setDuration(250L);
                            this.W0.addListener(new wx1(this, z3 ? 1 : 0));
                            ul.f3(this.M4, 50L);
                            this.z4.d();
                            requestLayout();
                        }
                    }
                }
            }
        }
        if (this.A3 == i && this.B3 == z) {
            k1();
            return;
        }
        this.A3 = i;
        this.B3 = z;
        boolean z4 = this.o3;
        this.o3 = i > 0;
        I();
        if (this.o3 && T0() && this.q4 == null) {
            h2(0, this.U2, true, true);
        } else if (!this.o3 && !T0() && (k97Var = this.b3) != null && this.I3 != k97Var && !J0() && !A() && !org.telegram.ui.ActionBar.e.hasSheets(gw1Var) && (((az1Var = this.F0) == null || TextUtils.isEmpty(az1Var.getText())) && (tL_replyKeyboardMarkup = this.c3) != null && !tL_replyKeyboardMarkup.rows.isEmpty())) {
            jb jbVar = kuaVar.I;
            if (jbVar.f) {
                jbVar.j();
            } else {
                jbVar.v = true;
            }
            h2(1, 1, false, true);
        }
        if (this.p3 != 0 && !(z2 = this.o3) && z2 != z4 && !T0()) {
            this.p3 = 0;
            kuaVar.requestLayout();
        }
        if (this.o3 && this.Z3) {
            this.Z3 = false;
            if (this.e4) {
                this.e4 = false;
                this.w2.setButtons(this.c3);
            }
            ul.r(this.g4);
        }
        k1();
    }

    public final void M0(boolean z) {
        N0(z, false, true);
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
    public final void M1(k97 k97Var, f97 f97Var, boolean z) {
        float f;
        float f2;
        int i;
        yx1 yx1Var;
        CharSequence charSequence;
        CharSequence charSequence2;
        int i2;
        az1 az1Var;
        az1 az1Var2;
        yx1 yx1Var2;
        boolean z2;
        jy1 jy1Var;
        if (this.Q3 == null && this.T3 == null && this.O2 != k97Var) {
            c0();
            byte b = 1;
            boolean z3 = this.O2 != null;
            this.O2 = k97Var;
            this.P2 = z;
            yx1 yx1Var3 = this.p2;
            gwb gwbVar = this.e2;
            ImageView imageView = this.Q0;
            cy1 cy1Var = this.g2;
            a aVar = this.a1;
            if (k97Var != null) {
                this.m7 = f97Var != null ? f97Var.j : k97Var.k.invert_media;
                Z(false);
                this.u2.setOnClickListener(new ww1(this, (byte) 22));
                if (this.O2.q5()) {
                    long j = this.l5;
                    if (j > 0) {
                        this.u2.i(1, j, true);
                        this.u2.setLayoutParams(n0f.e(44, 44, 85));
                        this.u2.requestLayout();
                        yx1Var = yx1Var3;
                        this.u2.setOnLongClickListener(new s(this, k97Var, f97Var, b));
                        this.u2.setVisibility(0);
                        this.u2.setScaleX(0.1f);
                        this.u2.setScaleY(0.1f);
                        this.u2.setAlpha(0.0f);
                        this.u2.animate().alpha(1.0f).scaleX(1.0f).scaleY(1.0f).setDuration(150L).setInterpolator(n63.f).start();
                        k5 k5Var = this.S;
                        if (z) {
                            this.d0 = qh7.s1(k5Var.a).t1();
                            charSequence = this.O2.v;
                        } else {
                            this.d0 = qh7.s1(k5Var.a).H0();
                            charSequence = this.O2.z;
                        }
                        if (charSequence == null) {
                            az1 az1Var3 = this.F0;
                            TextPaint paint = az1Var3 != null ? az1Var3.getPaint() : null;
                            if (paint == null) {
                                paint = new TextPaint();
                                paint.setTextSize(ul.M(18.0f));
                            }
                            charSequence2 = r(paint.getFontMetricsInt(), charSequence, this.O2.k.entities);
                        } else {
                            charSequence2 = "";
                        }
                        if (this.K2 == null && !z3) {
                            az1 az1Var4 = this.F0;
                            this.K2 = (az1Var4 != null || az1Var4.length() <= 0) ? null : this.F0.getText();
                            this.L2 = this.N3;
                        }
                        k97 k97Var2 = this.O2;
                        TLRPC.MessageMedia messageMedia = k97Var2.k.media;
                        this.N3 = ((messageMedia instanceof TLRPC.TL_messageMediaWebPage) || !messageMedia.manual) && ((i2 = k97Var2.D) == 0 || i2 == 19);
                        if (this.o3) {
                            qk1 qk1Var = new qk1(this, charSequence2, (byte) 28);
                            this.a0 = qk1Var;
                            ul.f3(qk1Var, 200L);
                        } else {
                            qk1 qk1Var2 = this.a0;
                            if (qk1Var2 != null) {
                                ul.r(qk1Var2);
                                this.a0 = null;
                            }
                            setFieldText(charSequence2);
                        }
                        az1Var = this.F0;
                        if (az1Var != null) {
                            az1Var.requestFocus();
                        }
                        n1();
                        az1Var2 = this.F0;
                        if (az1Var2 != null) {
                            FrameLayout.LayoutParams layoutParams = (FrameLayout.LayoutParams) az1Var2.getLayoutParams();
                            layoutParams.rightMargin = ul.M(4.0f);
                            this.F0.setLayoutParams(layoutParams);
                        }
                        yx1Var2 = this.f1;
                        if (yx1Var2 == null) {
                            FrameLayout.LayoutParams layoutParams2 = (FrameLayout.LayoutParams) yx1Var2.getLayoutParams();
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
                        gwbVar.setVisibility(8);
                        if (cy1Var != null) {
                            this.k2 = 0.0f;
                            cy1Var.setAlpha(0.0f);
                            cy1Var.setScaleX(0.5f);
                            cy1Var.setScaleY(0.5f);
                        }
                        yx1Var.setVisibility(8);
                        jy1Var = this.y2;
                        if (jy1Var != null) {
                            jy1Var.setVisibility(8);
                        }
                    }
                }
                yx1Var = yx1Var3;
                this.u2.i(1, 0L, true);
                this.u2.setLayoutParams(n0f.e(44, 44, 85));
                this.u2.requestLayout();
                this.u2.setOnLongClickListener(new s(this, k97Var, f97Var, b));
                this.u2.setVisibility(0);
                this.u2.setScaleX(0.1f);
                this.u2.setScaleY(0.1f);
                this.u2.setAlpha(0.0f);
                this.u2.animate().alpha(1.0f).scaleX(1.0f).scaleY(1.0f).setDuration(150L).setInterpolator(n63.f).start();
                k5 k5Var2 = this.S;
                if (z) {
                }
                if (charSequence == null) {
                }
                if (this.K2 == null) {
                    az1 az1Var42 = this.F0;
                    this.K2 = (az1Var42 != null || az1Var42.length() <= 0) ? null : this.F0.getText();
                    this.L2 = this.N3;
                }
                k97 k97Var22 = this.O2;
                TLRPC.MessageMedia messageMedia2 = k97Var22.k.media;
                this.N3 = ((messageMedia2 instanceof TLRPC.TL_messageMediaWebPage) || !messageMedia2.manual) && ((i2 = k97Var22.D) == 0 || i2 == 19);
                if (this.o3) {
                }
                az1Var = this.F0;
                if (az1Var != null) {
                }
                n1();
                az1Var2 = this.F0;
                if (az1Var2 != null) {
                }
                yx1Var2 = this.f1;
                if (yx1Var2 == null) {
                }
                getSendButtonInternal().setVisibility(8);
                setSlowModeButtonVisible(z2);
                imageView.setVisibility(8);
                aVar.setVisibility(8);
                gwbVar.setVisibility(8);
                if (cy1Var != null) {
                }
                yx1Var.setVisibility(8);
                jy1Var = this.y2;
                if (jy1Var != null) {
                }
            } else {
                qk1 qk1Var3 = this.a0;
                if (qk1Var3 != null) {
                    ul.r(qk1Var3);
                    this.a0 = null;
                }
                iy1 iy1Var = this.u2;
                if (iy1Var != null) {
                    iy1Var.setVisibility(8);
                }
                this.d0 = -1;
                this.O3.l();
                yx1Var3.setVisibility(0);
                imageView.setScaleX(0.1f);
                imageView.setScaleY(0.1f);
                imageView.setAlpha(0.0f);
                imageView.setVisibility(8);
                int i3 = this.H0;
                i02 i02Var = this.G0;
                if (i3 <= 0 || c()) {
                    getSendButtonInternal().setScaleX(0.1f);
                    getSendButtonInternal().setScaleY(0.1f);
                    getSendButtonInternal().setAlpha(0.0f);
                    getSendButtonInternal().setVisibility(8);
                    i02Var.setScaleX(0.1f);
                    i02Var.setScaleY(0.1f);
                    i02Var.setAlpha(0.0f);
                    setSlowModeButtonVisible(false);
                    f = 1.0f;
                    gwbVar.setScaleX(1.0f);
                    this.F = 1.0f;
                    q2();
                    gwbVar.setVisibility(0);
                    if (cy1Var != null) {
                        this.k2 = 1.0f;
                        cy1Var.setAlpha(1.0f);
                        cy1Var.setScaleX(1.0f);
                        cy1Var.setScaleY(1.0f);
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
                        i02Var.setScaleX(0.1f);
                        i02Var.setScaleY(0.1f);
                        f2 = 0.0f;
                        i02Var.setAlpha(0.0f);
                        setSlowModeButtonVisible(false);
                        i = 8;
                    } else {
                        f2 = 0.0f;
                        getSendButtonInternal().setScaleX(0.1f);
                        getSendButtonInternal().setScaleY(0.1f);
                        getSendButtonInternal().setAlpha(0.0f);
                        i = 8;
                        getSendButtonInternal().setVisibility(8);
                        i02Var.setScaleX(1.0f);
                        i02Var.setScaleY(1.0f);
                        i02Var.setAlpha(1.0f);
                        setSlowModeButtonVisible(true);
                    }
                    gwbVar.setScaleX(0.01f);
                    this.F = f2;
                    q2();
                    gwbVar.setVisibility(i);
                    if (cy1Var != null) {
                        this.k2 = f2;
                        cy1Var.setAlpha(f2);
                        cy1Var.setScaleX(0.5f);
                        cy1Var.setScaleY(0.5f);
                    }
                    aVar.setScaleX(0.1f);
                    aVar.setScaleY(0.1f);
                    aVar.setAlpha(f2);
                    aVar.setVisibility(i);
                    f = 1.0f;
                }
                h0();
                jy1 jy1Var2 = this.y2;
                if (jy1Var2 != null && jy1Var2.getTag() != null) {
                    this.y2.setScaleX(f);
                    this.y2.setScaleY(f);
                    this.y2.setAlpha(f);
                    this.y2.setVisibility(0);
                }
                gw1 gw1Var = this.E3;
                if (gw1Var != null) {
                    gw1Var.H5 = null;
                    gw1Var.Y5 = null;
                    o97 o97Var = gw1Var.x5;
                    if (o97Var != null) {
                        o97Var.e(this.R, null, "", null, null, null);
                    }
                    this.M3 = null;
                    this.N3 = true;
                    gw1Var.D6();
                }
                c0();
                az1 az1Var5 = this.F0;
                if (az1Var5 != null) {
                    az1Var5.setText(this.K2);
                    az1 az1Var6 = this.F0;
                    az1Var6.setSelection(az1Var6.length());
                }
                this.K2 = null;
                this.N3 = this.L2;
                if (getVisibility() == 0) {
                    this.O3.Y1();
                }
                x2(1);
            }
            w2(true);
            F2(true);
            u2();
            D2();
        }
    }

    public final void M2(int i) {
        byte b;
        if (this.l1) {
            return;
        }
        if (this.r1 != null || qh7.e1().getBoolean("asr_live_text", true)) {
            svc svcVar = this.r1;
            byte b2 = 9;
            if (svcVar != null && svcVar.K && ((b = svcVar.c) == 2 || b == 4)) {
                if (i != 1 && i != 2 && i != 4 && i != 5) {
                    ul.e3(new tw1(this, b2));
                    return;
                }
                svcVar.k("field: record state " + i, true);
                return;
            }
            if (svcVar == null || svcVar.c != 3) {
                if (i == 0) {
                    ul.e3(new tw1(this, b2));
                    return;
                } else {
                    if (svcVar != null) {
                        svcVar.k("record state " + i, true);
                        return;
                    }
                    return;
                }
            }
            if (i == 1 || i == 2 || i == 4 || i == 5 || i == 0) {
                svcVar.k("review: record state " + i, true);
            }
        }
    }

    public final void N(boolean z) {
        k97 k97Var;
        boolean z2 = this.F3 < 0 && this.L4 && this.O2 == null && (u64.g(this.R).e(getEditText() != null ? getEditText().toString() : null, this.z7) > 0 || ((k97Var = this.I3) != null && k97.d3(k97Var.k)));
        in0 in0Var = this.M7;
        boolean z3 = in0Var.f != z2;
        in0Var.a(z2, z);
        iy1 iy1Var = this.K0;
        if (iy1Var != null) {
            iy1Var.y = z2;
            iy1Var.invalidate();
        }
        if (z3) {
            Q(z);
        }
    }

    public final boolean N0(boolean z, boolean z2, boolean z3) {
        TLRPC.TL_replyKeyboardMarkup tL_replyKeyboardMarkup;
        if (T0()) {
            if (this.U2 == 1 && (tL_replyKeyboardMarkup = this.c3) != null && z && this.b3 != null) {
                if (!tL_replyKeyboardMarkup.is_persistent) {
                    qh7.s1(this.R).a4.edit().putInt("closed_botkeyboard_" + getTopicKeyString(), this.b3.f1()).apply();
                }
            }
            if ((z && this.G2 != 0) || z2) {
                Y1(0, true);
                tz1 tz1Var = this.V0;
                if (tz1Var != null) {
                    tz1Var.s(true);
                }
                az1 az1Var = this.F0;
                if (az1Var != null) {
                    az1Var.requestFocus();
                }
                Z1(false, true, false, true);
                if (this.n4) {
                    Q(true);
                    return true;
                }
            } else {
                if (this.G2 == 0) {
                    if (this.o4) {
                        Z1(false, true, false, true);
                        return true;
                    }
                    h2(0, 0, true, z3 && !z);
                    return true;
                }
                Y1(0, false);
                this.V0.s(false);
                az1 az1Var2 = this.F0;
                if (az1Var2 != null) {
                    az1Var2.requestFocus();
                }
            }
            return true;
        }
        return false;
    }

    public final void N1(boolean z, boolean z2) {
        m02 m02Var;
        az1 az1Var;
        yx1 yx1Var;
        ay1 ay1Var = this.R0;
        if (ay1Var != null) {
            if (this.l3 || ((yx1Var = this.f1) != null && yx1Var.getVisibility() == 0)) {
                this.h = 0.0f;
                this.n = 0.0f;
                v2();
                z2 = false;
            }
            m02 m02Var2 = m02.f;
            m02 m02Var3 = m02.e;
            if (!z || this.U2 != 0) {
                tz1 tz1Var = this.V0;
                int i = tz1Var == null ? qh7.d1().getInt("selected_page", 0) : tz1Var.getCurrentPage();
                m02Var = (i == 0 || !((this.y3 || this.z3) && ((az1Var = this.F0) == null || TextUtils.isEmpty(az1Var.getText())))) ? m02Var3 : i == 1 ? m02.c : m02Var2;
            } else if (!this.A0) {
                return;
            } else {
                m02Var = m02.d;
            }
            if (!this.A0 && m02Var == m02Var3) {
                m02Var3 = m02Var2;
            } else if (this.b || m02Var == m02Var3) {
                m02Var3 = m02Var;
            }
            ay1Var.j(m02Var3, z2);
            if (m02Var3 == m02Var2 && this.V0 == null) {
                yw6.d0(this.R).Y0(true, true, false, 0);
                ArrayList arrayList = qh7.s1(this.R).A3;
                int min = Math.min(10, arrayList.size());
                for (int i2 = 0; i2 < min; i2++) {
                    yx3.k((CharSequence) arrayList.get(i2));
                }
            }
        }
    }

    public final void N2() {
        if ((this.r1 == null && !jbf.a()) || this.N2 || this.l1) {
            return;
        }
        D0().t();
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
    public final void O0(boolean z) {
        ArrayList arrayList;
        int i;
        az1 az1Var;
        ArrayList arrayList2;
        long j;
        AnimatorSet animatorSet;
        long j2;
        AnimatorSet animatorSet2;
        hq0 hq0Var;
        char c;
        AnimatorSet animatorSet3 = this.j3;
        if (animatorSet3 == null || !animatorSet3.isRunning()) {
            if (this.J1) {
                U1(true);
            }
            this.R3 = null;
            this.Q3 = null;
            this.S3 = null;
            this.T3 = null;
            poc pocVar = this.g1;
            if (pocVar != null) {
                pocVar.a(true);
            }
            gy1 gy1Var = this.c1;
            if (gy1Var != null) {
                gy1Var.setVisibility(0);
            }
            xx1 xx1Var = this.R4;
            xx1 xx1Var2 = this.N4;
            xx1 xx1Var3 = this.P4;
            Property property = View.SCALE_Y;
            Property property2 = View.SCALE_X;
            ay1 ay1Var = this.R0;
            Property property3 = View.ALPHA;
            cy1 cy1Var = this.g2;
            if (z) {
                if (cy1Var != null) {
                    this.k2 = 0.0f;
                    cy1Var.setAlpha(0.0f);
                    cy1Var.setScaleX(0.0f);
                    cy1Var.setScaleY(0.0f);
                }
                this.n = 0.0f;
                this.h = 0.0f;
                v2();
                this.j3 = new AnimatorSet();
                ArrayList arrayList3 = new ArrayList();
                arrayList3.add(ObjectAnimator.ofFloat(ay1Var, xx1Var3, this.B0 ? 0.5f : 1.0f));
                arrayList3.add(ObjectAnimator.ofFloat(ay1Var, xx1Var2, 1.0f));
                arrayList3.add(ObjectAnimator.ofFloat(this.h1, (Property<g99, Float>) property3, 0.0f));
                arrayList3.add(ObjectAnimator.ofFloat(this.h1, (Property<g99, Float>) property2, 0.0f));
                arrayList3.add(ObjectAnimator.ofFloat(this.h1, (Property<g99, Float>) property, 0.0f));
                arrayList3.add(ObjectAnimator.ofFloat(this.f1, (Property<yx1, Float>) property3, 0.0f));
                if (cy1Var != null) {
                    ViewPropertyAnimator viewPropertyAnimator = this.f2;
                    if (viewPropertyAnimator != null) {
                        viewPropertyAnimator.cancel();
                        this.f2 = null;
                    }
                    this.k2 = 1.0f;
                    arrayList3.add(ObjectAnimator.ofFloat(cy1Var, (Property<cy1, Float>) property3, 1.0f));
                    arrayList3.add(ObjectAnimator.ofFloat(cy1Var, (Property<cy1, Float>) property2, 1.0f));
                    arrayList3.add(ObjectAnimator.ofFloat(cy1Var, (Property<cy1, Float>) property, 1.0f));
                }
                arrayList3.add(ObjectAnimator.ofFloat(this.F0, (Property<az1, Float>) property3, 1.0f));
                arrayList3.add(ObjectAnimator.ofFloat(this.F0, xx1Var, 0.0f));
                l lVar = this.D2;
                if (lVar != null) {
                    arrayList3.add(ObjectAnimator.ofFloat(lVar, (Property<l, Float>) property3, 0.0f));
                    this.D2.f();
                }
                this.j3.playTogether(arrayList3);
                hq0 hq0Var2 = this.m0;
                if (hq0Var2 != null) {
                    hq0Var2.setAlpha(0.0f);
                    this.m0.setScaleY(0.0f);
                    this.m0.setScaleX(0.0f);
                    this.j3.playTogether(ObjectAnimator.ofFloat(this.m0, (Property<hq0, Float>) property3, 1.0f), ObjectAnimator.ofFloat(this.m0, (Property<hq0, Float>) property2, 1.0f), ObjectAnimator.ofFloat(this.m0, (Property<hq0, Float>) property, 1.0f));
                }
                this.j3.setDuration(150L);
                this.j3.addListener(new wx1(this, (byte) 4));
            } else {
                boolean z2 = this.z5;
                g99 g99Var = this.h1;
                if (g99Var != null && !z2) {
                    g99Var.d();
                }
                AnimatorSet animatorSet4 = new AnimatorSet();
                ArrayList arrayList4 = new ArrayList();
                boolean z3 = this.d1;
                long j3 = 600;
                Property property4 = View.TRANSLATION_X;
                if (z3) {
                    arrayList4.add(ObjectAnimator.ofFloat(this.g1, (Property<poc, Float>) property3, 0.0f));
                    arrayList4.add(ObjectAnimator.ofFloat(this.g1, (Property<poc, Float>) property4, -ul.M(20.0f)));
                    arrayList4.add(ObjectAnimator.ofFloat(this.F0, xx1Var, 0.0f));
                    l lVar2 = this.D2;
                    if (lVar2 != null) {
                        arrayList4.add(ObjectAnimator.ofFloat(lVar2, (Property<l, Float>) property3, 0.0f));
                        this.D2.f();
                    }
                    animatorSet4.playTogether(arrayList4);
                    float f = this.s;
                    az1 az1Var2 = this.F0;
                    if (f == 1.0f) {
                        animatorSet4.playTogether(ObjectAnimator.ofFloat(az1Var2, (Property<az1, Float>) property3, 1.0f));
                    } else {
                        ObjectAnimator ofFloat = ObjectAnimator.ofFloat(az1Var2, (Property<az1, Float>) property3, 1.0f);
                        ofFloat.setStartDelay(750L);
                        ofFloat.setDuration(200L);
                        animatorSet4.playTogether(ofFloat);
                    }
                } else {
                    az1 az1Var3 = this.F0;
                    if (az1Var3 == null || this.s != 1.0f || z2) {
                        this.H = 0.0f;
                        z2();
                        if (z2 && (az1Var = this.F0) != null) {
                            az1Var.setAlpha(0.0f);
                        }
                        ObjectAnimator ofFloat2 = ObjectAnimator.ofFloat(this.F0, (Property<az1, Float>) property3, 1.0f);
                        arrayList = arrayList4;
                        ofFloat2.setStartDelay(z2 ? 600L : 750L);
                        ofFloat2.setDuration(z2 ? 360L : 200L);
                        if (z2) {
                            ofFloat2.setInterpolator(n63.g);
                        }
                        i = 1;
                        animatorSet4.playTogether(ofFloat2);
                    } else {
                        az1Var3.setAlpha(1.0f);
                        this.H = 0.0f;
                        z2();
                        arrayList = arrayList4;
                        i = 1;
                    }
                    if (z2) {
                        arrayList2 = arrayList;
                    } else {
                        wc9 wc9Var = this.i1;
                        float[] fArr = new float[i];
                        fArr[0] = 0.0f;
                        ObjectAnimator ofFloat3 = ObjectAnimator.ofFloat(wc9Var, (Property<wc9, Float>) property3, fArr);
                        arrayList2 = arrayList;
                        arrayList2.add(ofFloat3);
                        wc9 wc9Var2 = this.i1;
                        float[] fArr2 = new float[i];
                        fArr2[0] = -ul.M(20.0f);
                        arrayList2.add(ObjectAnimator.ofFloat(wc9Var2, (Property<wc9, Float>) property4, fArr2));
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
                    this.A7 = Math.max(this.A7, SystemClock.uptimeMillis() + 270);
                    if (cy1Var != null) {
                        ViewPropertyAnimator viewPropertyAnimator2 = this.f2;
                        if (viewPropertyAnimator2 != null) {
                            viewPropertyAnimator2.cancel();
                            this.f2 = null;
                        }
                        this.k2 = 0.0f;
                        cy1Var.setAlpha(0.0f);
                    }
                    q2();
                    j = 260;
                    ul.f3(new tw1(this, (byte) 8), 260L);
                } else {
                    j = 260;
                    if (cy1Var != null) {
                        ViewPropertyAnimator viewPropertyAnimator3 = this.f2;
                        if (viewPropertyAnimator3 != null) {
                            viewPropertyAnimator3.cancel();
                            this.f2 = null;
                        }
                        this.k2 = 0.0f;
                        cy1Var.setAlpha(0.0f);
                        cy1Var.setScaleX(0.0f);
                        cy1Var.setScaleY(0.0f);
                        animatorSet = new AnimatorSet();
                        this.k2 = 1.0f;
                        j2 = 260;
                        animatorSet.playTogether(ObjectAnimator.ofFloat(cy1Var, (Property<cy1, Float>) property3, 1.0f), ObjectAnimator.ofFloat(cy1Var, (Property<cy1, Float>) property2, 1.0f), ObjectAnimator.ofFloat(cy1Var, (Property<cy1, Float>) property, 1.0f));
                        animatorSet.setDuration(150L);
                        this.n = 0.0f;
                        this.h = !z2 ? 0.6f : 0.0f;
                        v2();
                        AnimatorSet animatorSet5 = new AnimatorSet();
                        float f2 = z2 ? 0.6f : 0.0f;
                        animatorSet2 = animatorSet;
                        animatorSet5.playTogether(ObjectAnimator.ofFloat(this.h1, (Property<g99, Float>) property3, 0.0f), ObjectAnimator.ofFloat(this.h1, (Property<g99, Float>) property2, f2), ObjectAnimator.ofFloat(this.h1, (Property<g99, Float>) property, f2), ObjectAnimator.ofFloat(ay1Var, xx1Var3, !this.B0 ? 0.5f : 1.0f), ObjectAnimator.ofFloat(ay1Var, xx1Var2, 1.0f));
                        hq0Var = this.m0;
                        if (hq0Var != null) {
                            hq0Var.setAlpha(0.0f);
                            this.m0.setScaleY(0.0f);
                            this.m0.setScaleX(0.0f);
                            animatorSet5.playTogether(ObjectAnimator.ofFloat(this.m0, (Property<hq0, Float>) property3, 1.0f), ObjectAnimator.ofFloat(this.m0, (Property<hq0, Float>) property2, 1.0f), ObjectAnimator.ofFloat(this.m0, (Property<hq0, Float>) property, 1.0f));
                        }
                        animatorSet5.setDuration(!z2 ? j2 : 150L);
                        if (z2) {
                            animatorSet5.setInterpolator(n63.g);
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
                v2();
                AnimatorSet animatorSet52 = new AnimatorSet();
                if (z2) {
                }
                animatorSet2 = animatorSet;
                animatorSet52.playTogether(ObjectAnimator.ofFloat(this.h1, (Property<g99, Float>) property3, 0.0f), ObjectAnimator.ofFloat(this.h1, (Property<g99, Float>) property2, f2), ObjectAnimator.ofFloat(this.h1, (Property<g99, Float>) property, f2), ObjectAnimator.ofFloat(ay1Var, xx1Var3, !this.B0 ? 0.5f : 1.0f), ObjectAnimator.ofFloat(ay1Var, xx1Var2, 1.0f));
                hq0Var = this.m0;
                if (hq0Var != null) {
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

    public final void O1() {
        AccessibilityManager accessibilityManager = (AccessibilityManager) this.D3.getSystemService("accessibility");
        if (this.F0 == null || accessibilityManager.isTouchExplorationEnabled()) {
            return;
        }
        try {
            this.F0.requestFocus();
        } catch (Exception e) {
            if4.g(e, true);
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
            W1(false, false);
            return;
        }
        boolean z3 = true;
        this.T2 = true;
        this.y0 = true;
        this.z0 = true;
        if (ai3.y(this.F3)) {
            TLRPC.Chat M0 = qh7.s1(this.S.a).M0(Long.valueOf(-this.F3));
            z = se2.T(M0) && !M0.megagroup;
            if (z && !M0.creator && ((tL_chatAdminRights = M0.admin_rights) == null || !tL_chatAdminRights.post_messages)) {
                this.T2 = false;
            }
            this.y0 = se2.s(M0);
            this.z0 = se2.v(M0);
        } else {
            z = false;
        }
        if (!fma.u0) {
            this.T2 = false;
        }
        if (this.T2) {
            if (fma.K0) {
                CameraController.getInstance().initCamera(null);
            }
            z2 = qh7.e1().getBoolean(z ? "currentModeVideoChannel" : "currentModeVideo", z);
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
        W1(z3, false);
    }

    public final void P0() {
        z1();
        this.R3 = null;
        this.Q3 = null;
        this.S3 = null;
        this.T3 = null;
        poc pocVar = this.g1;
        if (pocVar != null) {
            pocVar.a(true);
        }
        wc9 wc9Var = this.i1;
        if (wc9Var != null) {
            wc9Var.setAlpha(1.0f);
            this.i1.setTranslationX(0.0f);
        }
        poc pocVar2 = this.g1;
        if (pocVar2 != null) {
            pocVar2.setAlpha(1.0f);
            this.g1.setTranslationX(0.0f);
        }
        az1 az1Var = this.F0;
        if (az1Var != null) {
            az1Var.setAlpha(1.0f);
            this.H = 0.0f;
            z2();
            this.F0.requestFocus();
        }
        yx1 yx1Var = this.f1;
        if (yx1Var != null) {
            yx1Var.setVisibility(8);
        }
        X0();
    }

    public final void P1(CharSequence charSequence, boolean z) {
        az1 az1Var = this.F0;
        if (az1Var != null) {
            this.G3 = true;
            az1Var.setText(charSequence);
            this.F0.g(true);
            az1 az1Var2 = this.F0;
            az1Var2.setSelection(az1Var2.getText().length());
            this.G3 = false;
            e02 e02Var = this.O3;
            if (e02Var != null) {
                e02Var.T0(this.F0.getText(), true, z);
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
    /* JADX WARN: Type inference failed for: r3v158 */
    /* JADX WARN: Type inference failed for: r3v159, types: [android.animation.AnimatorSet, android.view.ViewPropertyAnimator] */
    /* JADX WARN: Type inference failed for: r3v194 */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void Q(boolean z) {
        iy1 iy1Var;
        String str;
        a aVar;
        ImageView imageView;
        int i;
        boolean z2;
        AnimatorSet animatorSet;
        ?? r15;
        ImageView imageView2;
        boolean z3;
        cy1 cy1Var;
        cy1 cy1Var2;
        AnimatorSet animatorSet2;
        int i2;
        float f;
        cy1 cy1Var3;
        AnimatorSet animatorSet3;
        ImageView imageView3;
        int i3;
        boolean z4;
        ?? r3;
        ?? r152;
        if (this.O2 != null || this.u3 || u1()) {
            return;
        }
        boolean z5 = this.Y2 ? false : z;
        H2();
        az1 az1Var = this.F0;
        CharSequence o1 = az1Var == null ? "" : ul.o1(az1Var.getTextToUse());
        int i4 = this.H0;
        iy1 iy1Var2 = this.K0;
        xx1 xx1Var = this.O4;
        a aVar2 = this.a1;
        Property property = View.SCALE_X;
        Property property2 = View.SCALE_Y;
        Property property3 = View.ALPHA;
        gwb gwbVar = this.e2;
        gy1 gy1Var = this.c1;
        i02 i02Var = this.G0;
        cy1 cy1Var4 = this.g2;
        ImageView imageView4 = this.Q0;
        boolean z6 = z5;
        if (i4 <= 0 || i4 == Integer.MAX_VALUE || Y0()) {
            int length = o1.length();
            in0 in0Var = this.L7;
            if (length > 0 || this.w3 || this.s2 || this.Q3 != null || this.T3 != null || ((this.H0 == Integer.MAX_VALUE && !Y0()) || ((this.S7 && getStarsPrice() > 0) || in0Var.f))) {
                az1 az1Var2 = this.F0;
                String caption = az1Var2 == null ? null : az1Var2.getCaption();
                boolean z7 = caption != null && (getSendButtonInternal().getVisibility() == 0 || ((cy1Var2 = this.T0) != null && cy1Var2.getVisibility() == 0));
                boolean z8 = caption == null && (imageView4.getVisibility() == 0 || ((cy1Var = this.T0) != null && cy1Var.getVisibility() == 0));
                int I0 = (this.H0 != Integer.MAX_VALUE || Y0()) ? I0(svb.Pe) : I0(svb.Ll);
                boolean R0 = R0();
                iy1Var = iy1Var2;
                if (I0 != this.L0) {
                    this.L0 = I0;
                    Drawable background = iy1Var.getBackground();
                    int i5 = I0;
                    int red = Color.red(i5);
                    aVar = aVar2;
                    int green = Color.green(i5);
                    str = caption;
                    int blue = Color.blue(i5);
                    imageView = imageView4;
                    svb.H1(background, Color.argb(24, red, green, blue), true);
                } else {
                    str = caption;
                    aVar = aVar2;
                    imageView = imageView4;
                }
                if (aVar.getVisibility() != 0 && i02Var.getVisibility() != 0 && !z7 && !z8 && !in0Var.f) {
                    b12 b12Var = this.I7;
                    if (b12Var != null) {
                        b12Var.e(0, R0 && !L2(), true);
                        if (cy1Var4 != null) {
                            ViewPropertyAnimator viewPropertyAnimator = this.f2;
                            if (viewPropertyAnimator != null) {
                                viewPropertyAnimator.cancel();
                                this.f2 = null;
                            }
                            ViewPropertyAnimator animate = cy1Var4.animate();
                            float f2 = y(R0) ? 0.0f : 1.0f;
                            this.k2 = f2;
                            ViewPropertyAnimator duration = animate.alpha(f2).scaleX(y(R0) ? 0.5f : 1.0f).scaleY(y(R0) ? 0.5f : 1.0f).setInterpolator(n63.h).setDuration(320L);
                            this.f2 = duration;
                            duration.start();
                        }
                    }
                } else {
                    if (!z6) {
                        ImageView imageView5 = imageView;
                        String str2 = str;
                        gy1Var.setScaleX(0.1f);
                        gy1Var.setScaleY(0.1f);
                        gy1Var.setAlpha(0.0f);
                        aVar.setVisibility(8);
                        if (i02Var.getVisibility() == 0) {
                            i02Var.setScaleX(0.1f);
                            i02Var.setScaleY(0.1f);
                            i02Var.setAlpha(0.0f);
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
                        cy1 cy1Var5 = this.T0;
                        if (cy1Var5 == null || cy1Var5.getVisibility() != 0) {
                            i = 8;
                        } else {
                            this.T0.setScaleX(0.1f);
                            this.T0.setScaleY(0.1f);
                            this.T0.setAlpha(0.0f);
                            i = 8;
                            this.T0.setVisibility(8);
                        }
                        if (gwbVar != null) {
                            gwbVar.setVisibility(i);
                            if (this.O3 != null && getVisibility() == 0) {
                                this.O3.Q();
                            }
                            x2(0);
                            b12 b12Var2 = this.I7;
                            if (b12Var2 != null) {
                                b12Var2.e(0, R0 && !L2(), true);
                                if (cy1Var4 != null) {
                                    float f3 = y(R0) ? 0.0f : 1.0f;
                                    this.k2 = f3;
                                    cy1Var4.setAlpha(f3);
                                    cy1Var4.setScaleX(y(R0) ? 0.5f : 1.0f);
                                    cy1Var4.setScaleY(y(R0) ? 0.5f : 1.0f);
                                }
                            } else if (cy1Var4 != null) {
                                this.k2 = 0.0f;
                                cy1Var4.setAlpha(0.0f);
                                cy1Var4.setScaleX(0.5f);
                                cy1Var4.setScaleY(0.5f);
                            }
                        }
                        z2 = true;
                        this.A2 = true;
                        if (this.y2 != null) {
                            e02 e02Var = this.O3;
                            if (e02Var != null && e02Var.e0()) {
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
                            imageView3.animate().translationX(z3 ? -f10.d(64.0f, iy1Var.l(), 0) : ul.M(42.0f)).setDuration(320L).setInterpolator(n63.h).start();
                            return;
                        } else {
                            imageView3.setTranslationX(z3 ? -f10.d(64.0f, iy1Var.l(), 0) : ul.M(42.0f));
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
                    if (gwbVar != null) {
                        this.h3 = new AnimatorSet();
                        ArrayList arrayList = new ArrayList();
                        arrayList.add(ObjectAnimator.ofFloat(gwbVar, xx1Var, 0.0f));
                        arrayList.add(ObjectAnimator.ofFloat(gwbVar, (Property<gwb, Float>) property, 0.5f));
                        ViewPropertyAnimator viewPropertyAnimator2 = this.f2;
                        if (viewPropertyAnimator2 != null) {
                            viewPropertyAnimator2.cancel();
                            this.f2 = null;
                        }
                        b12 b12Var3 = this.I7;
                        if (b12Var3 != null) {
                            b12Var3.e(0, R0 && !L2(), true);
                            if (cy1Var4 != null) {
                                float f4 = y(R0) ? 0.0f : 1.0f;
                                this.k2 = f4;
                                arrayList.add(ObjectAnimator.ofFloat(cy1Var4, (Property<cy1, Float>) property3, f4));
                                arrayList.add(ObjectAnimator.ofFloat(cy1Var4, (Property<cy1, Float>) property, y(R0) ? 0.5f : 1.0f));
                                arrayList.add(ObjectAnimator.ofFloat(cy1Var4, (Property<cy1, Float>) property2, y(R0) ? 0.5f : 1.0f));
                            }
                        } else if (cy1Var4 != null) {
                            this.k2 = 0.0f;
                            arrayList.add(ObjectAnimator.ofFloat(cy1Var4, (Property<cy1, Float>) property3, 0.0f));
                            arrayList.add(ObjectAnimator.ofFloat(cy1Var4, (Property<cy1, Float>) property, 0.5f));
                            arrayList.add(ObjectAnimator.ofFloat(cy1Var4, (Property<cy1, Float>) property2, 0.5f));
                        }
                        e02 e02Var2 = this.O3;
                        boolean z9 = e02Var2 != null && e02Var2.e0();
                        this.A2 = true;
                        jy1 jy1Var = this.y2;
                        if (jy1Var != null) {
                            jy1Var.setScaleY(1.0f);
                            jy1 jy1Var2 = this.y2;
                            if (z9) {
                                jy1Var2.setTag(null);
                                arrayList.add(ObjectAnimator.ofFloat(this.y2, (Property<jy1, Float>) property3, 0.0f));
                                arrayList.add(ObjectAnimator.ofFloat(this.y2, (Property<jy1, Float>) property, 0.0f));
                                arrayList.add(n(0.0f));
                            } else {
                                jy1Var2.setAlpha(0.0f);
                                this.y2.setScaleX(0.0f);
                                this.y2.setTranslationX(0.0f);
                            }
                        }
                        this.h3.playTogether(arrayList);
                        this.h3.setDuration(100L);
                        this.h3.addListener(new vx1(this, z9, b2));
                        this.h3.start();
                        x2(0);
                        if (this.O3 != null && getVisibility() == 0) {
                            this.O3.Q();
                        }
                    }
                    this.g3 = new AnimatorSet();
                    ArrayList arrayList2 = new ArrayList();
                    if (aVar.getVisibility() == 0) {
                        r15 = 0;
                        arrayList2.add(ObjectAnimator.ofFloat(gy1Var, (Property<gy1, Float>) property, 0.1f));
                        arrayList2.add(ObjectAnimator.ofFloat(gy1Var, (Property<gy1, Float>) property2, 0.1f));
                        arrayList2.add(ObjectAnimator.ofFloat(gy1Var, (Property<gy1, Float>) property3, 0.0f));
                    } else {
                        r15 = 0;
                    }
                    cy1 cy1Var6 = this.T0;
                    if (cy1Var6 != null && cy1Var6.getVisibility() == 0) {
                        cy1 cy1Var7 = this.T0;
                        float[] fArr = new float[1];
                        fArr[r15] = 0.1f;
                        arrayList2.add(ObjectAnimator.ofFloat(cy1Var7, (Property<cy1, Float>) property, fArr));
                        cy1 cy1Var8 = this.T0;
                        float[] fArr2 = new float[1];
                        fArr2[r15] = 0.1f;
                        arrayList2.add(ObjectAnimator.ofFloat(cy1Var8, (Property<cy1, Float>) property2, fArr2));
                        cy1 cy1Var9 = this.T0;
                        float[] fArr3 = new float[1];
                        fArr3[r15] = 0.0f;
                        arrayList2.add(ObjectAnimator.ofFloat(cy1Var9, (Property<cy1, Float>) property3, fArr3));
                    }
                    if (i02Var.getVisibility() == 0) {
                        float[] fArr4 = new float[1];
                        fArr4[r15] = 0.1f;
                        arrayList2.add(ObjectAnimator.ofFloat(i02Var, (Property<i02, Float>) property, fArr4));
                        float[] fArr5 = new float[1];
                        fArr5[r15] = 0.1f;
                        arrayList2.add(ObjectAnimator.ofFloat(i02Var, (Property<i02, Float>) property2, fArr5));
                        float[] fArr6 = new float[1];
                        fArr6[r15] = 0.0f;
                        arrayList2.add(ObjectAnimator.ofFloat(i02Var, (Property<i02, Float>) property3, fArr6));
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
                        this.g3.setInterpolator(n63.h);
                        this.g3.addListener(new v5(this, str, (byte) 11));
                        this.g3.start();
                    }
                    imageView2 = imageView;
                    if (str == null) {
                    }
                    this.g3.playTogether(arrayList2);
                    this.g3.setDuration(220L);
                    this.g3.setInterpolator(n63.h);
                    this.g3.addListener(new v5(this, str, (byte) 11));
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
            if (this.V0 == null || !this.X0 || (!(this.m4 || (this.n4 && this.G2 == 2)) || ul.E || this.S7)) {
                if (getSendButtonInternal().getVisibility() == 0 || imageView4.getVisibility() == 0 || (((cy1Var3 = this.T0) != null && cy1Var3.getVisibility() == 0) || i02Var.getVisibility() == 0)) {
                    if (!z6) {
                        i02Var.setScaleX(0.1f);
                        i02Var.setScaleY(0.1f);
                        i02Var.setAlpha(0.0f);
                        setSlowModeButtonVisible(false);
                        getSendButtonInternal().setScaleX(0.1f);
                        getSendButtonInternal().setScaleY(0.1f);
                        getSendButtonInternal().setAlpha(0.0f);
                        getSendButtonInternal().setVisibility(8);
                        imageView4.setScaleX(0.1f);
                        imageView4.setScaleY(0.1f);
                        imageView4.setAlpha(0.0f);
                        imageView4.setVisibility(8);
                        cy1 cy1Var10 = this.T0;
                        if (cy1Var10 != null) {
                            cy1Var10.setScaleX(0.1f);
                            this.T0.setScaleY(0.1f);
                            this.T0.setAlpha(0.0f);
                            this.T0.setVisibility(8);
                        }
                        gy1Var.setScaleX(1.0f);
                        gy1Var.setScaleY(1.0f);
                        gy1Var.setAlpha(1.0f);
                        aVar2.setVisibility(0);
                        if (gwbVar != null) {
                            if (getVisibility() == 0) {
                                this.O3.Y1();
                            }
                            this.F = 1.0f;
                            q2();
                            gwbVar.setScaleX(1.0f);
                            gwbVar.setVisibility(0);
                            x2(1);
                        }
                        if (cy1Var4 != null) {
                            ViewPropertyAnimator viewPropertyAnimator3 = this.f2;
                            if (viewPropertyAnimator3 != null) {
                                viewPropertyAnimator3.cancel();
                                this.f2 = null;
                            }
                            this.k2 = 1.0f;
                            cy1Var4.setAlpha(1.0f);
                            cy1Var4.setScaleX(1.0f);
                            cy1Var4.setScaleY(1.0f);
                        }
                        this.A2 = false;
                        e02 e02Var3 = this.O3;
                        if (e02Var3 != null && e02Var3.e0()) {
                            h0();
                        }
                        if (this.y2 != null) {
                            e02 e02Var4 = this.O3;
                            if (e02Var4 != null && e02Var4.e0()) {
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
                        if (gwbVar != null) {
                            if (gwbVar.getVisibility() != 0) {
                                gwbVar.setVisibility(0);
                                this.F = 0.0f;
                                q2();
                                gwbVar.setScaleX(0.0f);
                            }
                            this.h3 = new AnimatorSet();
                            ArrayList arrayList3 = new ArrayList();
                            arrayList3.add(ObjectAnimator.ofFloat(gwbVar, xx1Var, 1.0f));
                            arrayList3.add(ObjectAnimator.ofFloat(gwbVar, (Property<gwb, Float>) property, 1.0f));
                            b12 b12Var4 = this.I7;
                            if (b12Var4 != null) {
                                b12Var4.e(0, false, true);
                            }
                            if (cy1Var4 != null) {
                                ViewPropertyAnimator viewPropertyAnimator4 = this.f2;
                                if (viewPropertyAnimator4 != null) {
                                    viewPropertyAnimator4.cancel();
                                    this.f2 = null;
                                }
                                this.k2 = 1.0f;
                                arrayList3.add(ObjectAnimator.ofFloat(cy1Var4, (Property<cy1, Float>) property3, 1.0f));
                                arrayList3.add(ObjectAnimator.ofFloat(cy1Var4, (Property<cy1, Float>) property, 1.0f));
                                arrayList3.add(ObjectAnimator.ofFloat(cy1Var4, (Property<cy1, Float>) property2, 1.0f));
                            }
                            e02 e02Var5 = this.O3;
                            boolean z10 = e02Var5 != null && e02Var5.e0();
                            this.A2 = false;
                            if (z10) {
                                h0();
                            }
                            jy1 jy1Var3 = this.y2;
                            if (jy1Var3 != null) {
                                if (z10) {
                                    jy1Var3.setVisibility(0);
                                    this.y2.setTag(1);
                                    this.y2.setPivotX(ul.M(44.0f));
                                    arrayList3.add(ObjectAnimator.ofFloat(this.y2, (Property<jy1, Float>) property3, 1.0f));
                                    arrayList3.add(ObjectAnimator.ofFloat(this.y2, (Property<jy1, Float>) property, 1.0f));
                                    arrayList3.add(n(0.0f));
                                    ImageView imageView7 = this.x2;
                                    if (imageView7 != null && imageView7.getVisibility() == 0) {
                                        imageView7.setVisibility(8);
                                    }
                                } else {
                                    jy1Var3.setAlpha(1.0f);
                                    this.y2.setScaleX(1.0f);
                                    this.y2.setScaleY(1.0f);
                                    this.y2.setTranslationX(0.0f);
                                }
                            }
                            this.h3.playTogether(arrayList3);
                            this.h3.setDuration(100L);
                            this.h3.addListener(new wx1(this, (byte) 9));
                            this.h3.start();
                            x2(1);
                            if (getVisibility() == 0) {
                                this.O3.Y1();
                            }
                        }
                        aVar2.setVisibility(0);
                        this.g3 = new AnimatorSet();
                        this.k3 = (byte) 2;
                        ArrayList arrayList4 = new ArrayList();
                        gw1 gw1Var = this.E3;
                        TLRPC.Chat f5 = gw1Var == null ? null : gw1Var.f();
                        TLRPC.UserFull userFull = gw1Var == null ? this.L : gw1Var.t8;
                        if (f5 != null) {
                            if (!se2.v(f5)) {
                                if (!se2.s(f5)) {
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
                            arrayList4.add(ObjectAnimator.ofFloat(gy1Var, (Property<gy1, Float>) property, fArr13));
                            float[] fArr14 = new float[i2];
                            fArr14[0] = 1.0f;
                            arrayList4.add(ObjectAnimator.ofFloat(gy1Var, (Property<gy1, Float>) property2, fArr14));
                            float[] fArr15 = new float[i2];
                            fArr15[0] = f;
                            arrayList4.add(ObjectAnimator.ofFloat(gy1Var, (Property<gy1, Float>) property3, fArr15));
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
                                cy1 cy1Var11 = this.T0;
                                if (cy1Var11 != null && cy1Var11.getVisibility() == 0) {
                                    cy1 cy1Var12 = this.T0;
                                    float[] fArr19 = new float[i2];
                                    fArr19[0] = 0.1f;
                                    arrayList4.add(ObjectAnimator.ofFloat(cy1Var12, (Property<cy1, Float>) property, fArr19));
                                    cy1 cy1Var13 = this.T0;
                                    float[] fArr20 = new float[i2];
                                    fArr20[0] = 0.1f;
                                    arrayList4.add(ObjectAnimator.ofFloat(cy1Var13, (Property<cy1, Float>) property2, fArr20));
                                    cy1 cy1Var14 = this.T0;
                                    float[] fArr21 = new float[i2];
                                    fArr21[0] = 0.0f;
                                    arrayList4.add(ObjectAnimator.ofFloat(cy1Var14, (Property<cy1, Float>) property3, fArr21));
                                } else if (i02Var.getVisibility() == 0) {
                                    float[] fArr22 = new float[i2];
                                    fArr22[0] = 0.1f;
                                    arrayList4.add(ObjectAnimator.ofFloat(i02Var, (Property<i02, Float>) property, fArr22));
                                    float[] fArr23 = new float[i2];
                                    fArr23[0] = 0.1f;
                                    arrayList4.add(ObjectAnimator.ofFloat(i02Var, (Property<i02, Float>) property2, fArr23));
                                    float[] fArr24 = new float[i2];
                                    fArr24[0] = 0.0f;
                                    arrayList4.add(ObjectAnimator.ofFloat(i02Var, (Property<i02, Float>) property3, fArr24));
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
                            this.g3.addListener(new wx1(this, (byte) 10));
                            this.g3.start();
                        }
                        i2 = 1;
                        float[] fArr132 = new float[i2];
                        fArr132[0] = 1.0f;
                        arrayList4.add(ObjectAnimator.ofFloat(gy1Var, (Property<gy1, Float>) property, fArr132));
                        float[] fArr142 = new float[i2];
                        fArr142[0] = 1.0f;
                        arrayList4.add(ObjectAnimator.ofFloat(gy1Var, (Property<gy1, Float>) property2, fArr142));
                        float[] fArr152 = new float[i2];
                        fArr152[0] = f;
                        arrayList4.add(ObjectAnimator.ofFloat(gy1Var, (Property<gy1, Float>) property3, fArr152));
                        if (imageView4.getVisibility() != 0) {
                        }
                        this.g3.playTogether(arrayList4);
                        this.g3.setDuration(150L);
                        this.g3.addListener(new wx1(this, (byte) 10));
                        this.g3.start();
                    }
                }
            } else if (!z6) {
                i02Var.setScaleX(0.1f);
                i02Var.setScaleY(0.1f);
                i02Var.setAlpha(0.0f);
                setSlowModeButtonVisible(false);
                getSendButtonInternal().setScaleX(0.1f);
                getSendButtonInternal().setScaleY(0.1f);
                getSendButtonInternal().setAlpha(0.0f);
                getSendButtonInternal().setVisibility(8);
                imageView4.setScaleX(0.1f);
                imageView4.setScaleY(0.1f);
                imageView4.setAlpha(0.0f);
                imageView4.setVisibility(8);
                gy1Var.setScaleX(0.1f);
                gy1Var.setScaleY(0.1f);
                gy1Var.setAlpha(0.0f);
                aVar2.setVisibility(8);
                b0();
                this.T0.setScaleX(1.0f);
                this.T0.setScaleY(1.0f);
                this.T0.setAlpha(1.0f);
                this.T0.setVisibility(0);
                if (gwbVar != null) {
                    if (getVisibility() == 0) {
                        this.O3.Y1();
                    }
                    gwbVar.setVisibility(0);
                    x2(1);
                }
                this.A2 = false;
                e02 e02Var6 = this.O3;
                boolean z11 = e02Var6 != null && e02Var6.e0();
                if (z11) {
                    h0();
                }
                jy1 jy1Var4 = this.y2;
                if (jy1Var4 != null) {
                    if (z11) {
                        jy1Var4.setVisibility(0);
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
                if (gwbVar != null && !this.l3) {
                    gwbVar.setVisibility(0);
                    this.h3 = new AnimatorSet();
                    ArrayList arrayList5 = new ArrayList();
                    arrayList5.add(ObjectAnimator.ofFloat(gwbVar, xx1Var, 1.0f));
                    arrayList5.add(ObjectAnimator.ofFloat(gwbVar, (Property<gwb, Float>) property, 1.0f));
                    b12 b12Var5 = this.I7;
                    if (b12Var5 != null) {
                        b12Var5.e(0, false, true);
                    }
                    if (cy1Var4 != null) {
                        ViewPropertyAnimator viewPropertyAnimator5 = this.f2;
                        if (viewPropertyAnimator5 != null) {
                            viewPropertyAnimator5.cancel();
                            this.f2 = null;
                        }
                        this.k2 = 1.0f;
                        arrayList5.add(ObjectAnimator.ofFloat(cy1Var4, (Property<cy1, Float>) property3, 1.0f));
                        arrayList5.add(ObjectAnimator.ofFloat(cy1Var4, (Property<cy1, Float>) property, 1.0f));
                        arrayList5.add(ObjectAnimator.ofFloat(cy1Var4, (Property<cy1, Float>) property2, 1.0f));
                    }
                    e02 e02Var7 = this.O3;
                    boolean z12 = e02Var7 != null && e02Var7.e0();
                    this.A2 = false;
                    if (z12) {
                        h0();
                    }
                    jy1 jy1Var5 = this.y2;
                    if (jy1Var5 != null) {
                        jy1Var5.setScaleY(1.0f);
                        jy1 jy1Var6 = this.y2;
                        if (z12) {
                            jy1Var6.setVisibility(0);
                            this.y2.setTag(1);
                            this.y2.setPivotX(ul.M(44.0f));
                            arrayList5.add(ObjectAnimator.ofFloat(this.y2, (Property<jy1, Float>) property3, 1.0f));
                            arrayList5.add(ObjectAnimator.ofFloat(this.y2, (Property<jy1, Float>) property, 1.0f));
                            arrayList5.add(n(0.0f));
                        } else {
                            jy1Var6.setAlpha(1.0f);
                            this.y2.setScaleX(1.0f);
                            this.y2.setTranslationX(0.0f);
                        }
                    }
                    this.h3.playTogether(arrayList5);
                    this.h3.setDuration(100L);
                    this.h3.addListener(new wx1(this, (byte) 7));
                    this.h3.start();
                    x2(1);
                    if (getVisibility() == 0) {
                        this.O3.Y1();
                    }
                }
                b0();
                this.T0.setVisibility(0);
                this.g3 = new AnimatorSet();
                this.k3 = (byte) 4;
                ArrayList arrayList6 = new ArrayList();
                arrayList6.add(ObjectAnimator.ofFloat(this.T0, (Property<cy1, Float>) property, 1.0f));
                arrayList6.add(ObjectAnimator.ofFloat(this.T0, (Property<cy1, Float>) property2, 1.0f));
                arrayList6.add(ObjectAnimator.ofFloat(this.T0, (Property<cy1, Float>) property3, 1.0f));
                if (imageView4.getVisibility() == 0) {
                    arrayList6.add(ObjectAnimator.ofFloat(imageView4, (Property<ImageView, Float>) property, 0.1f));
                    arrayList6.add(ObjectAnimator.ofFloat(imageView4, (Property<ImageView, Float>) property2, 0.1f));
                    arrayList6.add(ObjectAnimator.ofFloat(imageView4, (Property<ImageView, Float>) property3, 0.0f));
                } else if (aVar2.getVisibility() == 0) {
                    arrayList6.add(ObjectAnimator.ofFloat(gy1Var, (Property<gy1, Float>) property, 0.1f));
                    arrayList6.add(ObjectAnimator.ofFloat(gy1Var, (Property<gy1, Float>) property2, 0.1f));
                    arrayList6.add(ObjectAnimator.ofFloat(gy1Var, (Property<gy1, Float>) property3, 0.0f));
                } else if (i02Var.getVisibility() == 0) {
                    arrayList6.add(ObjectAnimator.ofFloat(i02Var, (Property<i02, Float>) property, 0.1f));
                    arrayList6.add(ObjectAnimator.ofFloat(i02Var, (Property<i02, Float>) property2, 0.1f));
                    arrayList6.add(ObjectAnimator.ofFloat(i02Var, (Property<i02, Float>) property3, 0.0f));
                } else {
                    arrayList6.add(ObjectAnimator.ofFloat(getSendButtonInternal(), (Property<View, Float>) property, 0.1f));
                    arrayList6.add(ObjectAnimator.ofFloat(getSendButtonInternal(), (Property<View, Float>) property2, 0.1f));
                    arrayList6.add(ObjectAnimator.ofFloat(getSendButtonInternal(), (Property<View, Float>) property3, 0.0f));
                }
                this.g3.playTogether(arrayList6);
                this.g3.setDuration(250L);
                this.g3.addListener(new wx1(this, (byte) 8));
                this.g3.start();
            }
        } else if (i02Var.getVisibility() != 0) {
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
                if (gwbVar != null) {
                    this.h3 = new AnimatorSet();
                    ArrayList arrayList7 = new ArrayList();
                    arrayList7.add(ObjectAnimator.ofFloat(gwbVar, xx1Var, 0.0f));
                    arrayList7.add(ObjectAnimator.ofFloat(gwbVar, (Property<gwb, Float>) property, 0.5f));
                    this.A2 = false;
                    e02 e02Var8 = this.O3;
                    boolean z13 = e02Var8 != null && e02Var8.e0();
                    if (z13) {
                        h0();
                    }
                    b12 b12Var6 = this.I7;
                    if (b12Var6 != null) {
                        b12Var6.e(0, false, true);
                    }
                    if (cy1Var4 != null) {
                        this.k2 = 0.0f;
                        arrayList7.add(ObjectAnimator.ofFloat(cy1Var4, (Property<cy1, Float>) property3, 0.0f));
                        arrayList7.add(ObjectAnimator.ofFloat(cy1Var4, (Property<cy1, Float>) property, 0.5f));
                        arrayList7.add(ObjectAnimator.ofFloat(cy1Var4, (Property<cy1, Float>) property2, 0.5f));
                    }
                    jy1 jy1Var7 = this.y2;
                    if (jy1Var7 != null) {
                        jy1Var7.setScaleY(1.0f);
                        jy1 jy1Var8 = this.y2;
                        if (z13) {
                            jy1Var8.setVisibility(0);
                            this.y2.setTag(1);
                            this.y2.setPivotX(ul.M(44.0f));
                            arrayList7.add(n(0.0f));
                            arrayList7.add(ObjectAnimator.ofFloat(this.y2, (Property<jy1, Float>) property3, 1.0f));
                            arrayList7.add(ObjectAnimator.ofFloat(this.y2, (Property<jy1, Float>) property, 1.0f));
                        } else {
                            jy1Var8.setTranslationX(0.0f);
                            this.y2.setAlpha(1.0f);
                            this.y2.setScaleX(1.0f);
                        }
                    }
                    this.h3.playTogether(arrayList7);
                    this.h3.setDuration(100L);
                    this.h3.addListener(new wx1(this, (byte) 5));
                    this.h3.start();
                    x2(0);
                    if (this.O3 != null && getVisibility() == 0) {
                        this.O3.Q();
                    }
                    b3 = 5;
                }
                this.k3 = b3;
                this.g3 = new AnimatorSet();
                ArrayList arrayList8 = new ArrayList();
                if (aVar2.getVisibility() == 0) {
                    r152 = 0;
                    arrayList8.add(ObjectAnimator.ofFloat(gy1Var, (Property<gy1, Float>) property, 0.1f));
                    arrayList8.add(ObjectAnimator.ofFloat(gy1Var, (Property<gy1, Float>) property2, 0.1f));
                    arrayList8.add(ObjectAnimator.ofFloat(gy1Var, (Property<gy1, Float>) property3, 0.0f));
                } else {
                    r152 = 0;
                }
                cy1 cy1Var15 = this.T0;
                if (cy1Var15 != null && cy1Var15.getVisibility() == 0) {
                    cy1 cy1Var16 = this.T0;
                    float[] fArr28 = new float[1];
                    fArr28[r152] = 0.1f;
                    arrayList8.add(ObjectAnimator.ofFloat(cy1Var16, (Property<cy1, Float>) property, fArr28));
                    cy1 cy1Var17 = this.T0;
                    float[] fArr29 = new float[1];
                    fArr29[r152] = 0.1f;
                    arrayList8.add(ObjectAnimator.ofFloat(cy1Var17, (Property<cy1, Float>) property2, fArr29));
                    cy1 cy1Var18 = this.T0;
                    float[] fArr30 = new float[1];
                    fArr30[r152] = 0.0f;
                    arrayList8.add(ObjectAnimator.ofFloat(cy1Var18, (Property<cy1, Float>) property3, fArr30));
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
                arrayList8.add(ObjectAnimator.ofFloat(i02Var, (Property<i02, Float>) property, fArr34));
                float[] fArr35 = new float[1];
                fArr35[r152] = 1.0f;
                arrayList8.add(ObjectAnimator.ofFloat(i02Var, (Property<i02, Float>) property2, fArr35));
                float[] fArr36 = new float[1];
                fArr36[r152] = 1.0f;
                arrayList8.add(ObjectAnimator.ofFloat(i02Var, (Property<i02, Float>) property3, fArr36));
                setSlowModeButtonVisible(true);
                this.g3.playTogether(arrayList8);
                this.g3.setDuration(220L);
                this.g3.setInterpolator(n63.h);
                this.g3.addListener(new wx1(this, (byte) 6));
                this.g3.start();
            } else {
                i02Var.setScaleX(1.0f);
                i02Var.setScaleY(1.0f);
                i02Var.setAlpha(1.0f);
                setSlowModeButtonVisible(true);
                gy1Var.setScaleX(0.1f);
                gy1Var.setScaleY(0.1f);
                gy1Var.setAlpha(0.0f);
                aVar2.setVisibility(8);
                getSendButtonInternal().setScaleX(0.1f);
                getSendButtonInternal().setScaleY(0.1f);
                getSendButtonInternal().setAlpha(0.0f);
                getSendButtonInternal().setVisibility(8);
                imageView4.setScaleX(0.1f);
                imageView4.setScaleY(0.1f);
                imageView4.setAlpha(0.0f);
                imageView4.setVisibility(8);
                cy1 cy1Var19 = this.T0;
                if (cy1Var19 == null || cy1Var19.getVisibility() != 0) {
                    i3 = 8;
                } else {
                    this.T0.setScaleX(0.1f);
                    this.T0.setScaleY(0.1f);
                    this.T0.setAlpha(0.0f);
                    i3 = 8;
                    this.T0.setVisibility(8);
                }
                if (gwbVar != null) {
                    gwbVar.setVisibility(i3);
                    if (this.O3 != null && getVisibility() == 0) {
                        this.O3.Q();
                    }
                    z4 = false;
                    x2(0);
                    b12 b12Var7 = this.I7;
                    if (b12Var7 != null) {
                        b12Var7.e(0, false, false);
                    }
                    if (cy1Var4 != null) {
                        this.k2 = 0.0f;
                        cy1Var4.setAlpha(0.0f);
                        cy1Var4.setScaleX(0.5f);
                        cy1Var4.setScaleY(0.5f);
                    }
                } else {
                    z4 = false;
                }
                this.A2 = z4;
                e02 e02Var9 = this.O3;
                boolean z14 = e02Var9 != null && e02Var9.e0();
                if (z14) {
                    h0();
                }
                jy1 jy1Var9 = this.y2;
                if (jy1Var9 != null) {
                    if (z14) {
                        jy1Var9.setVisibility(0);
                        this.y2.setTag(1);
                    }
                    this.y2.setTranslationX(0.0f);
                    this.y2.setAlpha(1.0f);
                    this.y2.setScaleX(1.0f);
                    this.y2.setScaleY(1.0f);
                }
            }
        }
        iy1Var = iy1Var2;
        z3 = false;
        if (this.k6) {
        }
    }

    public void Q0(boolean z) {
        if (this.v2 == null || !this.U3) {
            return;
        }
        mx1 mx1Var = this.W;
        if (mx1Var != null) {
            ul.r(mx1Var);
        }
        this.U3 = false;
        this.V3 = false;
        if (this.W3) {
            this.K7.a(false, z);
        }
    }

    public final void Q1(boolean z, boolean z2) {
        this.w3 = z;
        Q(z2);
    }

    public final void R() {
        if (this.V0 != null) {
            Point point = ul.q;
            int i = point.x > point.y ? this.n3 : this.m3;
            int M = ((((this.d2 - ul.m) - ul.n) - ul.M(6.0f)) - org.telegram.ui.ActionBar.a.getCurrentActionBarHeight()) - getHeight();
            if (this.G2 == 2) {
                M = Math.min(M, ul.M(175.0f) + i);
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
                wy1 wy1Var = this.i4;
                if (i2 > M) {
                    tw1 tw1Var = new tw1(this, (byte) 27);
                    this.V0.setLayerType(2, null);
                    if (this.w) {
                        this.x = tw1Var;
                    } else {
                        AnimatorSet animatorSet2 = new AnimatorSet();
                        fbd fbdVar = this.H7;
                        int i3 = this.s4 - i;
                        if (fbdVar != null) {
                            animatorSet2.playTogether(ValueAnimator.ofInt(-i3), ValueAnimator.ofInt(-(this.s4 - i)));
                        } else {
                            animatorSet2.playTogether(ObjectAnimator.ofInt(this, wy1Var, -i3), ObjectAnimator.ofInt(this.V0, wy1Var, -(this.s4 - i)));
                            ((ObjectAnimator) animatorSet2.getChildAnimations().get(0)).addUpdateListener(new xw1(this, (byte) 3));
                        }
                        animatorSet2.setDuration(300L);
                        animatorSet2.setInterpolator(n63.f);
                        animatorSet2.addListener(new v5(this, tw1Var, (byte) 10));
                        this.q4 = animatorSet2;
                        animatorSet2.start();
                    }
                } else {
                    if (this.H7 == null) {
                        this.V0.getLayoutParams().height = this.s4;
                    }
                    this.b2.requestLayout();
                    az1 az1Var = this.F0;
                    if (az1Var != null) {
                        int selectionStart = az1Var.getSelectionStart();
                        int selectionEnd = this.F0.getSelectionEnd();
                        az1 az1Var2 = this.F0;
                        az1Var2.setText(az1Var2.getText());
                        this.F0.setSelection(selectionStart, selectionEnd);
                    }
                    AnimatorSet animatorSet3 = new AnimatorSet();
                    fbd fbdVar2 = this.H7;
                    int i4 = this.s4 - i;
                    if (fbdVar2 != null) {
                        animatorSet3.playTogether(ValueAnimator.ofInt(-i4), ValueAnimator.ofInt(-(this.s4 - i)));
                    } else {
                        animatorSet3.playTogether(ObjectAnimator.ofInt(this, wy1Var, -i4), ObjectAnimator.ofInt(this.V0, wy1Var, -(this.s4 - i)));
                        ((ObjectAnimator) animatorSet3.getChildAnimations().get(0)).addUpdateListener(new xw1(this, (byte) 4));
                    }
                    animatorSet3.setDuration(300L);
                    animatorSet3.setInterpolator(n63.f);
                    animatorSet3.addListener(new wx1(this, b));
                    this.q4 = animatorSet3;
                    this.V0.setLayerType(2, null);
                    animatorSet3.start();
                }
                fbd fbdVar3 = this.H7;
                if (fbdVar3 != null) {
                    ((ibd) fbdVar3).h(M);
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
    public final boolean R0() {
        az1 az1Var = this.F0;
        if (az1Var != null) {
            if (TextUtils.isEmpty(az1Var.getCaption())) {
                az1 az1Var2 = this.F0;
                int M = ul.M(44.0f);
                Layout layout = az1Var2.getLayout();
                if (layout != null) {
                    if (layout.getLineCount() > 0) {
                        if (layout.getLineCount() <= 1) {
                        }
                    }
                }
            }
        }
        return fg6.a0;
    }

    public void R1(float f, float f2, float f3, boolean z) {
        int M;
        float f4 = 1.0f - f3;
        float f5 = f * f4;
        float f6 = f2 * f4;
        this.r = (f3 * 0.5f) + 0.5f;
        this.s = f3;
        v2();
        float f7 = -f5;
        this.R0.setTranslationX(f7);
        if (this.F0 == null) {
            M = 0;
        } else {
            int M2 = ul.M(40.0f);
            hfa hfaVar = this.q0;
            M = M2 + ((hfaVar == null || hfaVar.getVisibility() != 0) ? 0 : ul.M(18.0f));
        }
        this.I = f7 - (M * f4);
        g99 g99Var = this.h1;
        if (g99Var != null) {
            g99Var.setTranslationX(f7);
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
        yx1 yx1Var = this.p2;
        yx1Var.setTranslationX(f6);
        this.z1 = f3;
        yx1Var.setAlpha((1.0f - this.y1) * f3);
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
        q2();
        z2();
        float f8 = f5 * f4;
        if (this.J != f8) {
            this.J = f8;
            wc9 wc9Var = this.i1;
            if (wc9Var != null) {
                wc9Var.setTranslationX(f8);
                this.i1.invalidate();
            }
        }
        if (this.F0 != null) {
            float T1 = ul.T1(0.88f, 1.0f, f3);
            this.F0.setPivotX(0.0f);
            this.F0.setPivotY(r9.getMeasuredHeight() / 2.0f);
            this.F0.setScaleX(T1);
            this.F0.setScaleY(T1);
            this.F0.setHintRightOffset(ul.W1(f3, ul.M(60.0f), 0));
        }
    }

    public final AnimatorSet R2() {
        a aVar = this.a1;
        if (aVar == null) {
            return null;
        }
        AnimatorSet animatorSet = new AnimatorSet();
        animatorSet.playTogether(ObjectAnimator.ofFloat(aVar, (Property<a, Float>) View.ALPHA, 0.0f, 1.0f), ObjectAnimator.ofFloat(aVar, (Property<a, Float>) View.SCALE_X, 0.6f, 1.0f), ObjectAnimator.ofFloat(aVar, (Property<a, Float>) View.SCALE_Y, 0.6f, 1.0f));
        animatorSet.setStartDelay(60L);
        animatorSet.setDuration(200L);
        animatorSet.setInterpolator(n63.g);
        return animatorSet;
    }

    public final void S() {
        this.O7 = D(true);
        s0();
        float D = D(false);
        if (this.N7 != D) {
            this.N7 = D;
            e1(D);
        }
    }

    public final boolean S0() {
        return this.O2 != null;
    }

    public final void T() {
        float f = this.K7.e;
        if (this.v2 != null) {
            float measuredHeight = getMeasuredHeight() - this.J7.f;
            this.v2.setTranslationY(measuredHeight - (r4.getMeasuredHeight() * f));
            this.v2.setVisibility(f > 0.0f ? 0 : 8);
        }
        boolean z = f > 0.0f;
        if (this.g7 != z) {
            yx1 yx1Var = this.o2;
            FrameLayout.LayoutParams layoutParams = (FrameLayout.LayoutParams) yx1Var.getLayoutParams();
            int i = z ? this.v2.getLayoutParams().height : 0;
            layoutParams.topMargin = i;
            layoutParams.topMargin = ul.M(9.0f) + i;
            yx1Var.setLayoutParams(layoutParams);
            this.g7 = z;
            setMinimumHeight(ul.M(44.0f) + (z ? this.v2.getLayoutParams().height : 0));
            if (this.o4) {
                if (this.G2 == 0) {
                    Z1(false, true, false, true);
                } else {
                    R();
                }
            }
        }
    }

    public final boolean T0() {
        return this.X0 || this.Y0;
    }

    public final void T1(boolean z) {
        int i;
        if (this.S7 == z) {
            return;
        }
        this.S7 = z;
        this.g2.setVisibility(z ? 8 : 0);
        if (z) {
            ul.D2(this.x2);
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
            y1();
            this.d0 = -1;
            NumberTextView numberTextView = this.c0;
            if (numberTextView != null) {
                numberTextView.setVisibility(8);
            }
        }
        x2(this.k7);
        Q(false);
    }

    public final void U() {
        gw1 gw1Var = this.E3;
        if (gw1Var != null) {
            yw6.d0(this.R).U1(gw1Var.a(), gw1Var.N5(gw1Var.F5), "", null, null, null, null, 0L, false, true, null);
        }
        setRichDraftPreview(null);
    }

    public final boolean U0(View view) {
        return view == this.w2 || view == this.V0;
    }

    public final void U1(boolean z) {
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
                ofFloat.addUpdateListener(new xw1(this, (byte) 1));
                this.P1.setDuration(200L);
                this.P1.setInterpolator(n63.g);
                this.P1.start();
                return;
            }
        }
        this.O1 = 0.0f;
        tb2 F0 = F0();
        if (F0 != null) {
            F0.setInputBubbleExtraAlpha(1.0f);
        }
        yx1 yx1Var = this.f1;
        if (yx1Var != null) {
            yx1Var.invalidate();
        }
    }

    public final void V() {
        ul.v1(this.F0);
    }

    public final boolean V0() {
        return this.u3 && ChatActivityEnterView.this.j5;
    }

    public final void V1(CharSequence charSequence, boolean z) {
        this.e = charSequence;
        this.f = null;
        w2(z);
    }

    public final void W() {
        if (this.m2 != null) {
            return;
        }
        cy1 cy1Var = new cy1(this, getContext(), (byte) 2);
        this.m2 = cy1Var;
        yh9 yh9Var = new yh9(getContext());
        this.J2 = yh9Var;
        cy1Var.setImageDrawable(yh9Var);
        yh9 yh9Var2 = this.J2;
        int i = svb.Ll;
        PorterDuff.Mode mode = PorterDuff.Mode.MULTIPLY;
        nvb nvbVar = this.K4;
        qwb.x(this, yh9Var2, i, nvbVar, mode);
        this.J2.a(R.drawable.input_bot2, false);
        this.m2.setScaleType(ImageView.ScaleType.CENTER);
        cy1 cy1Var2 = this.m2;
        int i2 = svb.i6;
        qwb.R(cy1Var2, svb.f0(I0(i2), 1, -1), null, qwb.M(i2), nvbVar);
        this.m2.setVisibility(8);
        ul.V3(this.m2, false, 0.1f, true, false);
        this.e2.addView(this.m2, 0, n0f.o(44, 44));
        this.m2.setOnClickListener(new ww1(this, (byte) 19));
    }

    public final boolean W0() {
        if (this.u3) {
            return true;
        }
        AnimatorSet animatorSet = this.i3;
        return (animatorSet == null || !animatorSet.isRunning() || this.Z2) ? false : true;
    }

    public final void W1(boolean z, boolean z2) {
        String M0;
        gy1 gy1Var = this.c1;
        if (gy1Var == null) {
            return;
        }
        this.d1 = z;
        if (z2) {
            SharedPreferences e1 = qh7.e1();
            boolean z3 = false;
            if (ai3.y(this.F3)) {
                TLRPC.Chat M02 = qh7.s1(this.S.a).M0(Long.valueOf(-this.F3));
                if (se2.T(M02) && !M02.megagroup) {
                    z3 = true;
                }
            }
            e1.edit().putBoolean(z3 ? "currentModeVideoChannel" : "currentModeVideo", z).apply();
        }
        gy1Var.j(this.d1 ? m02.b : m02.a, z2);
        gy1Var.setContentDescription(fg6.M0(this.d1 ? 2131754731 : 2131754729, null));
        if (k0()) {
            M0 = fg6.M0(2131754870, null);
        } else {
            M0 = fg6.M0(this.d1 ? 2131754731 : 2131754729, null);
        }
        this.a1.setContentDescription(M0);
        m0();
        g02 g02Var = this.a2;
        if (g02Var != null) {
            g02Var.d(k0());
        }
        gy1Var.sendAccessibilityEvent(8);
    }

    public final void X() {
        if (this.m0 == null) {
            hq0 hq0Var = new hq0(getContext());
            this.m0 = hq0Var;
            hq0Var.setOnClickListener(new ww1(this, (byte) 10));
            this.n2.addView(this.m0, n0f.d(-2, 32.0f, 83, 8.0f, 6.0f, 8.0f, 6.0f));
            ul.V3(this.m0, false, 1.0f, true, false);
            hq0 hq0Var2 = this.m0;
            if (!hq0Var2.f) {
                hq0Var2.f = true;
                hq0Var2.h = 1.0f;
                hq0Var2.requestLayout();
                hq0Var2.invalidate();
            }
        }
    }

    public final void X1(k97 k97Var, vv1 vv1Var, k97 k97Var2) {
        k97 k97Var3;
        gw1 gw1Var = this.E3;
        boolean z = (gw1Var == null || !gw1Var.U7() || this.J3 == k97Var2) ? false : true;
        if (k97Var != null) {
            if (this.L3 == null && (k97Var3 = this.b3) != this.I3) {
                this.L3 = k97Var3;
            }
            this.I3 = k97Var;
            this.K3 = vv1Var;
            this.J3 = k97Var2;
            if (gw1Var == null || !gw1Var.x4 || gw1Var.m4 != k97Var) {
                J1(k97Var, true, true);
            }
        } else if (this.I3 == this.b3) {
            this.I3 = null;
            this.J3 = null;
            this.K3 = null;
            J1(this.L3, true, false);
            this.L3 = null;
        } else {
            this.I3 = null;
            this.K3 = null;
            this.J3 = null;
        }
        N(true);
        e02 e02Var = this.O3;
        TL_stories.StoryItem K0 = e02Var != null ? e02Var.K0() : null;
        MediaController z2 = MediaController.z();
        k97 threadMessage = getThreadMessage();
        z2.r1 = k97Var;
        z2.s1 = threadMessage;
        z2.t1 = K0;
        w2(z);
    }

    public final void Y() {
        if (this.c0 != null) {
            return;
        }
        NumberTextView numberTextView = new NumberTextView(getContext());
        this.c0 = numberTextView;
        numberTextView.setVisibility(8);
        this.c0.setTextSize(15);
        this.c0.setTextColor(I0(svb.y6));
        this.c0.setTypeface(ul.o());
        this.c0.setCenterAlign(true);
        addView(this.c0, Math.min(2, getChildCount()), n0f.d(44, 20.0f, 85, 3.0f, 0.0f, 0.0f, 44.0f));
    }

    public final boolean Y0() {
        return c() || this.M7.f;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final void Y1(int i, boolean z) {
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
                ofFloat.addUpdateListener(new xw1(this, (byte) 5));
                this.w0.addListener(new vx1(this, z2, b));
                this.w0.setDuration(220L);
                this.w0.setInterpolator(n63.f);
                this.w0.start();
            } else {
                this.x0 = z2 ? 1.0f : 0.0f;
                tz1 tz1Var = this.V0;
                if (tz1Var != null) {
                    tz1Var.Z();
                }
            }
        }
        this.G2 = i;
    }

    public final void Z(boolean z) {
        if (this.u2 != null) {
            return;
        }
        iy1 iy1Var = new iy1(this, getContext(), this.K4);
        this.u2 = iy1Var;
        iy1Var.setContentDescription(fg6.M0(2131751232, null));
        if (z) {
            b7f.a(this.u2);
        }
        this.o2.addView(this.u2, n0f.e(44, 44, 85));
    }

    public final boolean Z0() {
        View view = this.v2;
        return view != null && view.getVisibility() == 0;
    }

    public final void Z1(boolean z, boolean z2, boolean z3, boolean z4) {
        final byte b = 1;
        jb jbVar = this.V;
        if ((jbVar != null && jbVar.f) || this.a4 || this.V0 == null) {
            return;
        }
        if (z3 || this.o4 != z) {
            this.o4 = z;
            e02 e02Var = this.O3;
            if (e02Var != null) {
                e02Var.b1();
            }
            Point point = ul.q;
            final int i = point.x > point.y ? this.n3 : this.m3;
            AnimatorSet animatorSet = this.q4;
            if (animatorSet != null) {
                animatorSet.cancel();
                this.q4 = null;
            }
            boolean z5 = this.o4;
            byte b2 = 3;
            io ioVar = this.z4;
            byte b3 = 2;
            wy1 wy1Var = this.i4;
            final byte b4 = 0;
            kua kuaVar = this.b2;
            if (z5) {
                if (z4) {
                    yt7.e().k(yt7.l1, 1);
                }
                int height = kuaVar.getHeight();
                this.d2 = height;
                int M = ((((height - ul.m) - ul.n) - ul.M(6.0f)) - org.telegram.ui.ActionBar.a.getCurrentActionBarHeight()) - getHeight();
                this.s4 = M;
                if (this.G2 == 2) {
                    this.s4 = Math.min(M, ul.M(175.0f) + i);
                }
                if (this.H7 == null) {
                    this.V0.getLayoutParams().height = this.s4;
                }
                kuaVar.requestLayout();
                if (this.i6) {
                    kuaVar.setForeground(new ec1(this));
                }
                az1 az1Var = this.F0;
                if (az1Var != null) {
                    int selectionStart = az1Var.getSelectionStart();
                    int selectionEnd = this.F0.getSelectionEnd();
                    az1 az1Var2 = this.F0;
                    az1Var2.setText(az1Var2.getText());
                    this.F0.setSelection(selectionStart, selectionEnd);
                }
                if (z2) {
                    AnimatorSet animatorSet2 = new AnimatorSet();
                    fbd fbdVar = this.H7;
                    int i2 = this.s4 - i;
                    if (fbdVar != null) {
                        animatorSet2.playTogether(ValueAnimator.ofInt(-i2), ValueAnimator.ofInt(-(this.s4 - i)), ObjectAnimator.ofFloat(this.u4, "animationProgress", 1.0f));
                    } else {
                        animatorSet2.playTogether(ObjectAnimator.ofInt(this, wy1Var, -i2), ObjectAnimator.ofInt(this.V0, wy1Var, -(this.s4 - i)), ObjectAnimator.ofFloat(this.u4, "animationProgress", 1.0f));
                    }
                    animatorSet2.setDuration(300L);
                    animatorSet2.setInterpolator(n63.f);
                    if (this.H7 == null) {
                        ((ObjectAnimator) animatorSet2.getChildAnimations().get(0)).addUpdateListener(new ValueAnimator.AnimatorUpdateListener(this) { // from class: kx1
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
                                        int i4 = ChatActivityEnterView.W7;
                                        chatActivityEnterView.r4 = Math.abs(chatActivityEnterView.getTranslationY() / (-(chatActivityEnterView.s4 - i3)));
                                        chatActivityEnterView.b2.invalidate();
                                        break;
                                    default:
                                        int i5 = ChatActivityEnterView.W7;
                                        chatActivityEnterView.r4 = chatActivityEnterView.getTranslationY() / (-(chatActivityEnterView.s4 - i3));
                                        chatActivityEnterView.b2.invalidate();
                                        break;
                                }
                            }
                        });
                    }
                    animatorSet2.addListener(new wx1(this, b3));
                    this.q4 = animatorSet2;
                    this.V0.setLayerType(2, null);
                    ioVar.d();
                    this.r4 = 0.0f;
                    kuaVar.invalidate();
                    animatorSet2.start();
                } else {
                    this.r4 = 1.0f;
                    if (this.H7 == null) {
                        setTranslationY(-(this.s4 - i));
                        this.V0.setTranslationY(-(this.s4 - i));
                    }
                    AnimatedArrowDrawable animatedArrowDrawable = this.u4;
                    if (animatedArrowDrawable != null) {
                        animatedArrowDrawable.setAnimationProgress(1.0f);
                    }
                }
                fbd fbdVar2 = this.H7;
                if (fbdVar2 != null) {
                    ((ibd) fbdVar2).h(this.s4);
                }
            } else {
                if (z4) {
                    yt7.e().k(yt7.m1, 1);
                }
                if (z2) {
                    this.p4 = true;
                    AnimatorSet animatorSet3 = new AnimatorSet();
                    if (this.H7 != null) {
                        animatorSet3.playTogether(ValueAnimator.ofInt(0), ValueAnimator.ofInt(0), ObjectAnimator.ofFloat(this.u4, "animationProgress", 0.0f));
                    } else {
                        animatorSet3.playTogether(ObjectAnimator.ofInt(this, wy1Var, 0), ObjectAnimator.ofInt(this.V0, wy1Var, 0), ObjectAnimator.ofFloat(this.u4, "animationProgress", 0.0f));
                    }
                    animatorSet3.setDuration(300L);
                    animatorSet3.setInterpolator(n63.f);
                    if (this.H7 == null) {
                        ((ObjectAnimator) animatorSet3.getChildAnimations().get(0)).addUpdateListener(new ValueAnimator.AnimatorUpdateListener(this) { // from class: kx1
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
                                        int i4 = ChatActivityEnterView.W7;
                                        chatActivityEnterView.r4 = Math.abs(chatActivityEnterView.getTranslationY() / (-(chatActivityEnterView.s4 - i3)));
                                        chatActivityEnterView.b2.invalidate();
                                        break;
                                    default:
                                        int i5 = ChatActivityEnterView.W7;
                                        chatActivityEnterView.r4 = chatActivityEnterView.getTranslationY() / (-(chatActivityEnterView.s4 - i3));
                                        chatActivityEnterView.b2.invalidate();
                                        break;
                                }
                            }
                        });
                    }
                    animatorSet3.addListener(new vn(this, i, b2));
                    this.r4 = 1.0f;
                    kuaVar.invalidate();
                    this.q4 = animatorSet3;
                    this.V0.setLayerType(2, null);
                    ioVar.d();
                    animatorSet3.start();
                } else {
                    this.r4 = 0.0f;
                    if (this.H7 == null) {
                        setTranslationY(0.0f);
                        this.V0.setTranslationY(0.0f);
                        this.V0.getLayoutParams().height = i;
                    }
                    kuaVar.requestLayout();
                    kuaVar.setForeground(null);
                    kuaVar.setWillNotDraw(false);
                    AnimatedArrowDrawable animatedArrowDrawable2 = this.u4;
                    if (animatedArrowDrawable2 != null) {
                        animatedArrowDrawable2.setAnimationProgress(0.0f);
                    }
                }
                fbd fbdVar3 = this.H7;
                if (fbdVar3 != null) {
                    ((ibd) fbdVar3).h(i);
                }
            }
            cy1 cy1Var = this.T0;
            if (cy1Var != null) {
                if (this.o4) {
                    cy1Var.setContentDescription(fg6.M0(2131754889, "AccDescrCollapsePanel"));
                } else {
                    cy1Var.setContentDescription(fg6.M0(2131754879, "AccDescrExpandPanel"));
                }
            }
        }
    }

    @Override // pmb
    public final boolean a() {
        ip3 ip3Var = this.j1;
        return ip3Var != null && ip3Var.s();
    }

    public final void a0() {
        tz1 tz1Var = this.V0;
        if (tz1Var != null && tz1Var.d1 != uic.t0) {
            this.c2.removeView(tz1Var);
            tz1Var = null;
            this.V0 = null;
        }
        if (tz1Var != null) {
            return;
        }
        tz1 tz1Var2 = new tz1(this, this.E3, this.x3, getContext(), this.S2, this.b2, this.i6, this.K4, this.U0, this.H7 != null);
        this.V0 = tz1Var2;
        tz1Var2.w0 = true;
        if (!this.i6) {
            tz1Var2.updateColors();
        }
        this.V0.H(true, this.y3, this.z3, true);
        this.V0.setVisibility(8);
        this.V0.setShowing(false);
        if (this.H7 != null) {
            tz1 tz1Var3 = this.V0;
            tz1Var3.x0 = false;
            tz1Var3.setShouldDrawBackground(false);
            this.V0.W0 = true;
        }
        this.V0.setDelegate(new xz1(this));
        this.V0.setDragListener(new zkc(this));
        tz1 tz1Var4 = this.V0;
        if (tz1Var4 != null) {
            tz1Var4.K(-this.F3, !this.A0, !this.b);
        }
        x();
        K();
    }

    public final void a1(TLRPC.Document document, String str, g97 g97Var, boolean z, int i, int i2, Object obj, Long l, boolean z2) {
        if (this.H0 > 0 && !c()) {
            e02 e02Var = this.O3;
            if (e02Var != null) {
                i02 i02Var = this.G0;
                e02Var.d1(i02Var, ((tta) i02Var.c).getText(), true);
                return;
            }
            return;
        }
        if (this.G2 != 0) {
            Y1(0, true);
            this.V0.s(true);
            this.V0.z();
        }
        Z1(false, true, false, true);
        e02 e02Var2 = this.O3;
        TL_stories.StoryItem K0 = e02Var2 != null ? e02Var2.K0() : null;
        vea B = vea.B(this.R);
        long j = this.F3;
        k97 k97Var = this.I3;
        k97 threadMessage = getThreadMessage();
        vv1 vv1Var = this.K3;
        boolean z3 = obj instanceof TLRPC.TL_messages_stickerSet;
        gw1 gw1Var = this.E3;
        B.t0(document, str, j, k97Var, threadMessage, K0, vv1Var, g97Var, z, i, i2, z3, obj, gw1Var != null ? gw1Var.X6() : null, l.longValue(), getSendMonoForumPeerId(), getSendMessageSuggestionParams());
        e02 e02Var3 = this.O3;
        if (e02Var3 != null) {
            e02Var3.v(null, true, i, 0, 0L);
        }
        if (z2) {
            setFieldText("");
        }
        yw6.d0(this.R).d(0, obj, document, (int) (System.currentTimeMillis() / 1000), false);
    }

    public final void a2(boolean z, boolean z2) {
        float f;
        float f2;
        if (this.m5 == z && z2) {
            return;
        }
        ImageView imageView = this.l2;
        byte b = 1;
        if (imageView == null) {
            if (!z && !this.S7) {
                return;
            }
            if (imageView == null) {
                ImageView imageView2 = new ImageView(getContext());
                this.l2 = imageView2;
                imageView2.setScaleType(ImageView.ScaleType.CENTER);
                ImageView imageView3 = this.l2;
                int i = svb.Ll;
                PorterDuff.Mode mode = PorterDuff.Mode.MULTIPLY;
                nvb nvbVar = this.K4;
                qwb.s(imageView3, i, nvbVar, mode);
                this.l2.setImageResource(R.drawable.input_suggest_paid_24);
                ImageView imageView4 = this.l2;
                int i2 = svb.i6;
                qwb.R(imageView4, svb.f0(I0(i2), 1, -1), null, qwb.M(i2), nvbVar);
                if (this.S7) {
                    this.l2.setTranslationX(ul.M(42.0f));
                    this.o2.addView(this.l2, n0f.d(44, 44.0f, 85, 0.0f, 0.0f, 50.0f, 0.0f));
                } else {
                    this.e2.addView(this.l2, 0, n0f.o(44, 44));
                }
                this.l2.setOnClickListener(new ww1(this, b));
                this.l2.setContentDescription(fg6.M0(2131754917, null));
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
            if (this.S7) {
                this.l2.setVisibility(0);
            }
            ValueAnimator ofFloat = ValueAnimator.ofFloat(this.l2.getAlpha(), f2);
            this.n5 = ofFloat;
            ofFloat.addUpdateListener(new xw1(this, (byte) 10));
            this.n5.addListener(new vx1(this, z, b));
            this.n5.setDuration(220L);
            this.n5.setInterpolator(n63.h);
            this.n5.start();
        } else {
            this.l2.setScaleX(f);
            this.l2.setScaleY(f);
            this.l2.setAlpha(f2);
            if (this.S7) {
                this.l2.setVisibility(z ? 0 : 8);
            }
        }
        x2(this.k7);
        if (z3) {
            Q(true);
        }
    }

    @Override // kvb
    public final void addColorKeys(HashSet hashSet) {
        hashSet.add(Integer.valueOf(svb.Je));
        hashSet.add(Integer.valueOf(svb.Vf));
        hashSet.add(Integer.valueOf(svb.p7));
        hashSet.add(Integer.valueOf(svb.y6));
        hashSet.add(Integer.valueOf(svb.Tf));
        hashSet.add(Integer.valueOf(svb.Sf));
        hashSet.add(Integer.valueOf(svb.Pe));
    }

    @Override // fcb
    public final boolean b() {
        gw1 gw1Var = this.E3;
        return gw1Var != null && gw1Var.M4();
    }

    public final void b0() {
        if (this.T0 != null) {
            return;
        }
        cy1 cy1Var = new cy1(this, getContext(), (byte) 3);
        this.T0 = cy1Var;
        cy1Var.setScaleType(ImageView.ScaleType.CENTER);
        cy1 cy1Var2 = this.T0;
        AnimatedArrowDrawable animatedArrowDrawable = new AnimatedArrowDrawable(I0(svb.Ll), false);
        this.u4 = animatedArrowDrawable;
        cy1Var2.setImageDrawable(animatedArrowDrawable);
        this.T0.setVisibility(8);
        this.T0.setScaleX(0.1f);
        this.T0.setScaleY(0.1f);
        this.T0.setAlpha(0.0f);
        cy1 cy1Var3 = this.T0;
        int i = svb.i6;
        qwb.R(cy1Var3, svb.f0(I0(i), 1, -1), null, qwb.M(i), this.K4);
        this.p2.addView(this.T0, n0f.e(44, 44, 85));
        this.T0.setOnClickListener(new ww1(this, (byte) 9));
        this.T0.setContentDescription(fg6.M0(2131754879, "AccDescrExpandPanel"));
    }

    public final void b1(TL_keyboard.KeyboardButton keyboardButton) {
        gw1 gw1Var;
        boolean z = this.I3 != null && (gw1Var = this.E3) != null && gw1Var.x4 && gw1Var.c() == ((long) this.I3.f1());
        k97 k97Var = ((this.I3 == null || z) && !zq0.d(this.R, this.F3)) ? ai3.y(this.F3) ? this.b3 : null : this.I3;
        k97 k97Var2 = this.I3;
        if (k97Var2 == null || z) {
            k97Var2 = this.b3;
        }
        boolean u0 = u0(keyboardButton, k97Var, k97Var2, null);
        if (this.I3 == null || z) {
            k97 k97Var3 = this.b3;
            if (k97Var3 != null && k97Var3.k.reply_markup.single_use) {
                if (u0) {
                    o1();
                } else {
                    h2(0, 0, true, true);
                }
                qh7.s1(this.R).a4.edit().putInt("answered_" + getTopicKeyString(), this.b3.f1()).commit();
            }
        } else {
            o1();
            J1(this.L3, true, false);
        }
        e02 e02Var = this.O3;
        if (e02Var != null) {
            e02Var.v(null, true, 0, 0, 0L);
        }
    }

    public final void b2(boolean z, boolean z2) {
        bwc bwcVar;
        if (!this.J1 || (bwcVar = this.S1) == null) {
            this.T1 = false;
            return;
        }
        if (this.T1 == z && z2) {
            return;
        }
        this.T1 = z;
        wc9 wc9Var = this.i1;
        if (wc9Var != null) {
            bwcVar.c(Math.round(Math.max(1.0f, (wc9Var.w - wc9Var.s) * wc9Var.r)));
        }
        if (z) {
            ul.r(this.W1);
        } else if (this.S1.c.hasFocus()) {
            ul.v1(this.S1.c);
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
            ofFloat.addUpdateListener(new xw1(this, (byte) 11));
            this.V1.setDuration(360L);
            this.V1.setInterpolator(n63.h);
            this.V1.start();
        } else {
            v(f);
        }
        J2();
        l lVar = this.D2;
        if (lVar != null) {
            lVar.invalidate();
        }
    }

    @Override // fcb
    public final boolean c() {
        gw1 gw1Var = this.E3;
        return gw1Var != null && gw1Var.W7();
    }

    public final void c0() {
        if (this.F0 != null) {
            return;
        }
        Context context = getContext();
        nvb nvbVar = this.K4;
        az1 az1Var = new az1(this, context, nvbVar);
        this.F0 = az1Var;
        int i = Build.VERSION.SDK_INT;
        byte b = 0;
        if (i >= 28) {
            az1Var.setFallbackLineSpacing(false);
        }
        if (i >= 35) {
            this.F0.setLocalePreferredLineHeightForMinimumUsed(false);
        }
        this.F0.setDelegate(new lx1(this));
        gw1 gw1Var = this.E3;
        if (gw1Var == null || gw1Var.getParentLayout() == null || !((ActionBarLayout) gw1Var.getParentLayout()).b) {
            this.F0.setWindowView(this.D3.getWindow().getDecorView());
        } else {
            this.F0.setWindowView(gw1Var.getParentLayout().getWindow().getDecorView());
        }
        TLRPC.EncryptedChat encryptedChat = gw1Var != null ? gw1Var.h : null;
        this.F0.setAllowTextEntitiesIntersection(n2());
        String string = Settings.Secure.getString(getContext().getContentResolver(), "default_input_method");
        int i2 = ((string == null || !string.startsWith("com.samsung")) && encryptedChat != null) ? 285212672 : TLObject.FLAG_28;
        this.F0.setIncludeFontPadding(false);
        this.F0.setImeOptions(i2);
        az1 az1Var2 = this.F0;
        int inputType = az1Var2.getInputType() | 147456;
        this.a = inputType;
        az1Var2.setInputType(inputType);
        w2(false);
        this.F0.setSingleLine(false);
        this.F0.setMaxLines(6);
        this.F0.setTextSize(1, 18.0f);
        this.F0.setGravity(80);
        this.F0.setPadding(0, ul.M(9.0f), 0, ul.M(10.0f));
        this.F0.setBackgroundDrawable(null);
        qwb.X(this.F0, svb.Le, nvbVar);
        qwb.G(this.F0, svb.Yc, nvbVar);
        qwb.C(this.F0, svb.lg, nvbVar);
        az1 az1Var3 = this.F0;
        int i3 = svb.Me;
        qwb.A(az1Var3, i3, nvbVar);
        qwb.D(this.F0, i3, nvbVar);
        qwb.v(this.F0, svb.Ne, nvbVar);
        qwb.y(this.F0, svb.mg, nvbVar);
        az1 az1Var4 = this.F0;
        boolean z = this.L4;
        FrameLayout.LayoutParams d = n0f.d(-1, -2.0f, 80, 52.0f, 0.0f, z ? 50.0f : 2.0f, 1.5f);
        yx1 yx1Var = this.n2;
        yx1Var.addView(az1Var4, 1, d);
        yq9 yq9Var = new yq9(this.R, nvbVar, getContext());
        this.r2 = yq9Var;
        yq9Var.setAllowActions(false);
        this.r2.setMaxHeight(ul.M(150.0f));
        this.r2.setMinHeight(ul.M(88.0f));
        this.r2.setVisibility(8);
        this.r2.setPadding(ul.M(8.0f), ul.M(9.0f), ul.M(8.0f), ul.M(10.0f));
        this.r2.setOnClickListener(new ww1(this, (byte) 13));
        yx1Var.addView(this.r2, 2, n0f.d(-1, -2.0f, 80, 44.0f, 0.0f, (z ? 50 : 2) - 8, 1.5f));
        this.F0.setOnKeyListener(new bz1(this));
        this.F0.setOnEditorActionListener(new cz1(this, b));
        this.F0.addTextChangedListener(new dz1(this));
        this.F0.addTextChangedListener(new ez1(this));
        this.F0.addTextChangedListener(new ui());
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
        w2(false);
        F2(gw1Var != null && gw1Var.getFragmentBeginToShow());
        if (gw1Var != null) {
            gw1Var.H4(false, false);
        }
        x2(this.k7);
    }

    public final rc c1() {
        rc rcVar = new rc(getContext());
        Drawable drawable = (Drawable) rcVar.b;
        rcVar.setBounds(0, 0, drawable.getIntrinsicWidth(), drawable.getIntrinsicHeight());
        ul.f3(new qc(rcVar, (byte) 2), 160L);
        return rcVar;
    }

    public final void c2(boolean z) {
        gw1 gw1Var;
        ip3 ip3Var;
        byte b = 1;
        boolean z2 = (z || this.s2) && (gw1Var = this.E3) != null && !gw1Var.z() && ((ip3Var = this.j1) == null || !ip3Var.q());
        if (this.t6 != z2) {
            if (z2) {
                qh7.s1(this.R).Q1().b();
            }
            this.t6 = z2;
            ImageView imageView = this.i2;
            imageView.setVisibility(0);
            imageView.animate().alpha(z2 ? 1.0f : 0.0f).scaleX(z2 ? 1.0f : 0.6f).scaleY(z2 ? 1.0f : 0.6f).setInterpolator(n63.h).setDuration(420L).withEndAction(new cx1(this, z2, b)).start();
            if (!z2) {
                uk5 uk5Var = this.N;
                if (uk5Var != null) {
                    uk5Var.f(true);
                    this.N = null;
                    return;
                }
                return;
            }
            rc rcVar = this.h2;
            Objects.requireNonNull(rcVar);
            imageView.postDelayed(new qc(rcVar, (byte) 1), 220L);
            uk5 uk5Var2 = this.N;
            if (uk5Var2 != null) {
                uk5Var2.f(true);
                this.N = null;
            }
            if (qh7.e1().getInt("aihintshown", 0) < 3) {
                uk5 uk5Var3 = new uk5(getContext(), 3);
                this.N = uk5Var3;
                uk5Var3.q(true);
                this.N.u(fg6.M0(2131754989, null));
                setHintGlass(this.N);
                this.N.p(0.0f, (imageView.getWidth() / 2.0f) + ul.M(4.0f));
                addView(this.N, n0f.d(-1, 200.0f, 48, 0.0f, -196.0f, 0.0f, 0.0f));
                uk5 uk5Var4 = this.N;
                uk5Var4.r0 = new ex1(this, uk5Var3, b);
                uk5Var4.d = 4000L;
                uk5Var4.w();
                qh7.e1().edit().putInt("aihintshown", qh7.e1().getInt("aihintshown", 0) + 1).apply();
            }
        }
    }

    @Override // pmb
    public final void d(TextWatcher textWatcher) {
        az1 az1Var = this.F0;
        if (az1Var != null) {
            az1Var.addTextChangedListener(textWatcher);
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
        yx1 yx1Var = new yx1(this, getContext(), (byte) 3);
        this.f1 = yx1Var;
        byte b = 0;
        yx1Var.setVisibility(this.Q3 == null ? 8 : 0);
        this.f1.setFocusable(true);
        this.f1.setFocusableInTouchMode(true);
        this.f1.setClickable(true);
        this.n2.addView(this.f1, n0f.e(-1, 44, 80));
        g99 g99Var = new g99(getContext());
        this.h1 = g99Var;
        g99Var.setScaleType(ImageView.ScaleType.CENTER);
        this.h1.f(R.raw.chat_audio_record_delete_2, 28, 28, null);
        this.h1.getAnimatedDrawable().p0 = true;
        this.E5 = this.h1.getAnimatedDrawable();
        C2();
        this.h1.setContentDescription(fg6.M0(2131751556, "Delete"));
        g99 g99Var2 = this.h1;
        int i = svb.i6;
        kg0 f0 = svb.f0(I0(i), 1, -1);
        mwb M = qwb.M(i);
        nvb nvbVar = this.K4;
        qwb.R(g99Var2, f0, null, M, nvbVar);
        this.f1.addView(this.h1, n0f.c(44.0f, 44));
        this.h1.setOnClickListener(new ww1(this, (byte) 18));
        poc pocVar = new poc(getContext());
        this.g1 = pocVar;
        pocVar.setVisibility(4);
        poc pocVar2 = this.g1;
        pocVar2.T = !this.i6;
        pocVar2.setRoundFrames(true);
        this.g1.setDelegate(new ly1(this, b));
        this.f1.addView(this.g1, n0f.d(-1, -1.0f, 19, 56.0f, 0.0f, 8.0f, 0.0f));
        Context context = getContext();
        noc nocVar = new noc(context);
        TextPaint textPaint = new TextPaint(1);
        nocVar.d = textPaint;
        nocVar.e = -1L;
        textPaint.setTextSize(ul.M(14.0f));
        nocVar.b = context.getDrawable(R.drawable.tooltip_arrow);
        nocVar.a = svb.b0(ul.M(5.0f), svb.x0(null, svb.hg, false));
        nocVar.b();
        nocVar.setTime(0);
        this.g1.setTimeHintView(nocVar);
        this.b2.addView(nocVar, n0f.d(-1, -2.0f, 80, 0.0f, 0.0f, 0.0f, 52.0f));
        wc9 wc9Var = new wc9(getContext(), nvbVar);
        this.i1 = wc9Var;
        this.f1.addView(wc9Var, n0f.d(-1, 32.0f, 19, 44.0f, 0.0f, 4.0f, 0.0f));
        x2(this.k7);
    }

    public final float d1(FrameLayout frameLayout) {
        float measuredHeight = getMeasuredHeight() - this.J7.f;
        float f = 0.0f;
        View view = frameLayout;
        while (view != null) {
            if (view == this) {
                return measuredHeight - f;
            }
            f += view.getTranslationY() + view.getTop();
            view = view.getParent() instanceof View ? (View) view.getParent() : null;
        }
        return frameLayout.getHeight() - ul.M(44.0f);
    }

    public final void d2(boolean z) {
        if (this.N2 || this.K0 == null || getWidth() == 0) {
            return;
        }
        az1 az1Var = this.F0;
        Editable text = az1Var != null ? az1Var.getText() : null;
        if (text == null || TextUtils.isEmpty(text.toString().trim()) || this.Q3 != null || W0()) {
            return;
        }
        StringBuilder sb = new StringBuilder(z ? "airewritehint_on_" : "airewritehint_off_");
        long j = V7;
        byte b = 0;
        if (j == 0) {
            try {
                j = org.telegram.messenger.a.b.getPackageManager().getPackageInfo(org.telegram.messenger.a.b.getPackageName(), 0).lastUpdateTime;
                V7 = j;
            } catch (Exception unused) {
                j = 1;
                V7 = 1L;
            }
        }
        sb.append(j);
        String sb2 = sb.toString();
        SharedPreferences e1 = qh7.e1();
        if (e1.getInt(sb2, 0) < 2) {
            uk5 uk5Var = this.F6;
            if (uk5Var != null && uk5Var.W && this.G6 == z) {
                return;
            }
            byte b2 = 1;
            e1.edit().putInt(sb2, e1.getInt(sb2, 0) + 1).apply();
            this.G6 = z;
            uk5 uk5Var2 = this.F6;
            if (uk5Var2 != null) {
                uk5Var2.f(true);
                this.F6 = null;
            }
            uk5 uk5Var3 = new uk5(getContext(), 3);
            this.F6 = uk5Var3;
            uk5Var3.r(13.0f);
            setHintGlass(uk5Var3);
            uk5Var3.q(true);
            uk5Var3.u(ul.U2(fg6.M0(z ? 2131755005 : 2131755006, null)));
            addView(uk5Var3, n0f.d(-1, 200.0f, 48, 0.0f, 0.0f, 0.0f, 0.0f));
            v1(uk5Var3);
            getViewTreeObserver().addOnPreDrawListener(new z(this, uk5Var3, b2));
            uk5Var3.r0 = new ex1(this, uk5Var3, b);
            uk5Var3.d = 3500L;
            uk5Var3.w();
        }
    }

    @Override // ut7
    public final void didReceivedNotification(int i, int i2, Object... objArr) {
        iy1 iy1Var;
        TLRPC.ChatFull chatFull;
        TLRPC.Chat M0;
        double d;
        byte[] bArr;
        cy1 cy1Var;
        if (i == yt7.Z5) {
            if (i2 == this.R && objArr.length > 0 && ((Long) objArr[0]).longValue() == l()) {
                o2();
                return;
            }
            return;
        }
        if (i == yt7.n4) {
            tz1 tz1Var = this.V0;
            if (tz1Var != null) {
                tz1Var.Q.m1();
            }
            qz1 qz1Var = this.w2;
            if (qz1Var != null) {
                ArrayList arrayList = qz1Var.n;
                while (r4 < arrayList.size()) {
                    ((pr0) arrayList.get(r4)).invalidate();
                    r4++;
                }
            }
            az1 az1Var = this.F0;
            if (az1Var != null) {
                az1Var.postInvalidate();
                this.F0.q();
                return;
            }
            return;
        }
        if (i == yt7.m2) {
            if (((Integer) objArr[0]).intValue() == this.v3) {
                if (this.l3 && !this.b4 && !c()) {
                    this.b4 = true;
                    qh7.s1(this.S.a).Q4(this.d1 ? 7 : 1, 0, this.F3, getThreadMessageId(), null);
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
        if (i == yt7.s) {
            az1 az1Var2 = this.F0;
            if (az1Var2 == null || !az1Var2.isFocused()) {
                return;
            }
            ul.v1(this.F0);
            return;
        }
        int i3 = yt7.o2;
        int i4 = yt7.p2;
        byte b = 6;
        int i5 = 5;
        if (i == i3 || i == i4) {
            if (((Integer) objArr[0]).intValue() == this.v3) {
                this.j7 = 0L;
                if (this.u3) {
                    this.u3 = false;
                    if (i != i4) {
                        B2(2, true);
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
                        B2(i5, true);
                        return;
                    }
                    return;
                }
                return;
            }
            return;
        }
        if (i == yt7.n2) {
            if (((Integer) objArr[0]).intValue() == this.v3) {
                boolean booleanValue = ((Boolean) objArr[1]).booleanValue();
                this.d1 = !booleanValue;
                gy1 gy1Var = this.c1;
                if (gy1Var != null) {
                    gy1Var.j(booleanValue ? m02.a : m02.b, true);
                }
                if (this.u3) {
                    RecordCircle recordCircle2 = this.C2;
                    if (recordCircle2 != null) {
                        recordCircle2.J = true;
                    }
                } else {
                    this.u3 = true;
                    B2(0, true);
                }
                k02 k02Var = this.Z0;
                if (k02Var != null) {
                    k02Var.a(this.X1);
                }
                g02 g02Var = this.a2;
                if (g02Var != null) {
                    g02Var.e = false;
                    return;
                }
                return;
            }
            return;
        }
        if (i == yt7.q2) {
            this.u3 = false;
            this.Q3 = null;
            this.T3 = null;
            long j = this.d1 ? 1500L : 800L;
            this.j7 = SystemClock.uptimeMillis() + j;
            ul.f3(new mx1(this, b), j + 16);
            return;
        }
        if (i == yt7.r2) {
            this.j7 = 0L;
            this.Q3 = null;
            this.T3 = null;
            k02 k02Var2 = this.Z0;
            if (k02Var2 != null) {
                k02Var2.a(this.X1);
            }
            Q(true);
            this.u3 = true;
            B2(0, true);
            return;
        }
        if (i != yt7.t2) {
            if (i == yt7.v2) {
                Activity activity = this.D3;
                if (activity != null) {
                    activity.setVolumeControlStream(((Boolean) objArr[0]).booleanValue() ? 0 : TLObject.FLAG_31);
                    return;
                }
                return;
            }
            if (i == yt7.g2) {
                if (this.S3 == null || !MediaController.z().H(this.S3)) {
                    return;
                }
                k97 k97Var = MediaController.z().v0;
                k97 k97Var2 = this.S3;
                k97Var2.b0 = k97Var.b0;
                k97Var2.i0 = k97Var.i0;
                return;
            }
            if (i == yt7.B0) {
                ay1 ay1Var = this.R0;
                if (ay1Var != null) {
                    ay1Var.invalidate();
                    return;
                }
                return;
            }
            if (i == yt7.K) {
                if (((Boolean) objArr[6]).booleanValue()) {
                    return;
                }
                long longValue = ((Long) objArr[3]).longValue();
                Integer num2 = (Integer) objArr[1];
                if (longValue != this.F3 || (chatFull = this.S2) == null || chatFull.slowmode_seconds == 0 || k97.g3(num2.intValue()) || (M0 = qh7.s1(this.S.a).M0(Long.valueOf(this.S2.id))) == null || se2.N(M0) || se2.h0(M0)) {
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
            if (i == yt7.p1) {
                if (this.S2 != null) {
                    I2();
                    return;
                }
                return;
            }
            if (i == yt7.u2) {
                this.Q3 = null;
                this.T3 = null;
                B2(4, true);
                return;
            }
            if (i != yt7.U2) {
                if (i == yt7.b3) {
                    y2(true);
                    return;
                }
                if (i != yt7.k5) {
                    if (i == yt7.T3) {
                        p0();
                        return;
                    }
                    return;
                } else {
                    if (this.s2 && (iy1Var = this.K0) != null) {
                        iy1Var.setLocked(!uic.h(this.R).p());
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
                    this.T7 = 3;
                } else if (this.e3) {
                    this.T7 = 2;
                } else {
                    this.T7 = 1;
                }
                r2(false);
                return;
            }
            return;
        }
        if (((Integer) objArr[0]).intValue() == this.v3) {
            this.j7 = 0L;
            this.X1 = 0L;
            Object obj = objArr[1];
            if (obj instanceof lmc) {
                lmc lmcVar = (lmc) obj;
                this.T3 = lmcVar;
                String str = (String) objArr[2];
                this.R3 = str;
                ArrayList<Bitmap> arrayList2 = (ArrayList) objArr[3];
                this.X1 = lmcVar.r;
                poc pocVar = this.g1;
                if (pocVar != null) {
                    pocVar.setVideoPath(str);
                    this.g1.setKeyframes(arrayList2);
                    this.g1.setVisibility(0);
                    this.g1.setMinProgressDiff(1000.0f / this.T3.r);
                    X0();
                }
                B2(3, true);
                Q(false);
                return;
            }
            this.Q3 = (TLRPC.TL_document) obj;
            this.R3 = (String) objArr[2];
            boolean z = objArr.length >= 4 && ((Boolean) objArr[3]).booleanValue();
            float floatValue = objArr.length >= 5 ? ((Float) objArr[4]).floatValue() : 0.0f;
            float floatValue2 = objArr.length >= 6 ? ((Float) objArr[5]).floatValue() : 1.0f;
            if (this.Q3 == null) {
                e02 e02Var = this.O3;
                if (e02Var != null) {
                    e02Var.v(null, true, 0, 0, 0L);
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
                long e = uic.h(this.R).e();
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
                this.S3 = new k97(uic.t0, tL_message, false, true);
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
                if (z && (cy1Var = this.g2) != null) {
                    this.k2 = 0.0f;
                    cy1Var.setAlpha(0.0f);
                    cy1Var.setScaleX(0.0f);
                    cy1Var.setScaleY(0.0f);
                }
                this.X1 = (long) (1000.0d * d);
                wc9 wc9Var = this.i1;
                String str2 = this.R3;
                if (!wc9Var.T) {
                    wc9Var.r = (float) d;
                    wc9Var.s = floatValue;
                    wc9Var.w = floatValue2;
                    wc9Var.x = false;
                    wc9Var.h.t(ul.h0((int) Math.round(Math.max(1.0d, d)), false, false), false, true);
                    wc9Var.f.a(false, false);
                    inc incVar = wc9Var.n;
                    if (incVar == null) {
                        incVar = new inc();
                        wc9Var.n = incVar;
                        incVar.K = new pm4(wc9Var);
                    }
                    incVar.i0(Uri.fromFile(new File(str2)), "other");
                    wc9Var.i(false);
                    wc9Var.L = 0;
                    wc9Var.M = bArr;
                    Bitmap bitmap = wc9Var.S0;
                    if (bitmap != null) {
                        bitmap.recycle();
                        wc9Var.S0 = null;
                    }
                    wc9Var.V0 = null;
                    wc9Var.W0 = false;
                    wc9Var.P0 = -1;
                    wc9Var.I0.a();
                    wc9Var.H0.a();
                    wc9Var.invalidate();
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
                B2(3, !z);
                if (!z || !qh7.e1().getBoolean("design_voice_live_field", true) || this.N2 || this.Q3 == null) {
                    return;
                }
                D0().t();
            }
        }
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void dispatchDraw(Canvas canvas) {
        wc9 wc9Var;
        tz1 tz1Var = this.V0;
        if (tz1Var != null && tz1Var.getVisibility() == 0 && this.V0.getStickersExpandOffset() != 0.0f) {
            canvas.save();
            canvas.clipRect(0, ul.M(2.0f), getMeasuredWidth(), getMeasuredHeight());
            canvas.translate(0.0f, -this.V0.getStickersExpandOffset());
            super.dispatchDraw(canvas);
            canvas.restore();
            return;
        }
        super.dispatchDraw(canvas);
        if (!this.J1 || (wc9Var = this.i1) == null || wc9Var.getTrimProgress() <= 0.0f) {
            return;
        }
        int[] iArr = this.v5;
        getLocationInWindow(iArr);
        float f = iArr[0];
        float f2 = iArr[1];
        y0(this, canvas, f, f2, f2, 100000.0f);
    }

    @Override // android.view.ViewGroup
    public final boolean drawChild(Canvas canvas, View view, long j) {
        View view2 = this.v2;
        yx1 yx1Var = this.o2;
        boolean z = view == view2 || view == yx1Var;
        if (z) {
            float measuredHeight = getMeasuredHeight() - this.J7.f;
            canvas.save();
            if (view == yx1Var) {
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

    @Override // fcb
    public final void e(TLRPC.Document document, String str, Object obj, g97 g97Var, boolean z, boolean z2, int i, int i2) {
        if (this.S7) {
            return;
        }
        vv1 vv1Var = this.K3;
        gw1 gw1Var = this.E3;
        if (vv1Var != null && gw1Var != null && vv1Var.f) {
            gw1Var.vc();
            return;
        }
        if (!c() || i != 0) {
            xj.X(this.R, this.F3, 1, new ux1(this, document, str, g97Var, z2, i, i2, obj, z));
            return;
        }
        xj.I(this.D3, gw1Var.a(), new tx1(this, document, str, obj, g97Var, z), this.K4);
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
        float P2;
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
        if (this.a2 == null || this.C2 == null || this.D1 || !wc6.e(360928) || !this.C2.isShown()) {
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
        float measuredHeight = ((this.a2.getMeasuredHeight() / 2.0f) - ul.M(3.0f)) + (r5[1] - r6[1]);
        RecordCircle recordCircle2 = this.C2;
        float f14 = recordCircle2.K;
        float f15 = recordCircle2.L;
        float max = (Math.max(recordCircle2.M, ul.M(10.0f)) * 1.5f) + ul.M(6.0f);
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
            int max2 = Math.max(1, Math.round(ul.p * 0.75f));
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
            int I0 = I0(svb.Uf) | (-16777216);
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
                iArr2[i13] = qo2.f(f18, I0, i8);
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
                        iArr4[i16] = Q2(i18);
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
            b3b b3bVar = this.L5;
            if (b3bVar == null) {
                b3bVar = new b3b(2400);
                this.L5 = b3bVar;
            }
            b3bVar.a();
            this.L5.e(false);
            b3b b3bVar2 = this.L5;
            b3bVar2.u = iArr2;
            b3bVar2.t = true;
            b3bVar2.v = svb.I.o() ? 0.12f : 0.0f;
            float f19 = width;
            this.L5.U = 0L;
            float f20 = -ul.M(2400.0f);
            if (SystemClock.uptimeMillis() - this.I5 < 80) {
                f = this.K5;
                f2 = 0.0f;
            } else {
                f = 0.0f;
                f2 = 0.0f;
            }
            float max3 = Math.max(f20, Math.min(f2, f));
            boolean z2 = max3 < ((float) (-ul.M(150.0f)));
            this.M5 = z2 ? max3 : 0.0f;
            this.N5 = AnimationUtils.currentAnimationTimeMillis();
            float f21 = z2 ? 0.12f : 0.2f;
            b3b b3bVar3 = this.L5;
            b3bVar3.T = 0.0f;
            b3bVar3.S = 0.0f;
            float f22 = i10;
            float min = Math.min(1.0f, 1400.0f / f22);
            float f23 = ul.p;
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
                        if (P2(i32 + 3) > (((i30 * 0.7f) / 255.0f) + f24) * min) {
                            i7 = i23;
                            f12 = f17;
                            i25 = i31;
                        } else {
                            float P22 = P2(i32 + 11);
                            float P23 = P2(i32 + 12);
                            float P24 = P2(i32 + 14);
                            float f26 = i27 + f16;
                            float f27 = P22 - 0.5f;
                            i6 = i27;
                            float f28 = max2;
                            float f29 = (f27 * f28) + f26;
                            float f30 = i23 + f17;
                            i7 = i23;
                            float f31 = P23 - 0.5f;
                            float f32 = (f31 * f28) + f30;
                            float f33 = this.R5;
                            f9 = f15;
                            f10 = f21;
                            float i33 = Utilities.i((f29 - f33) / (this.S5 - f33), 1.0f, 0.0f);
                            float f34 = (0.03f * P24) + (i33 * f10) + 0.04f;
                            float min2 = (Math.min(f34, 0.09f) * this.M5) + f29;
                            f11 = f3;
                            float x = f10.x(f31, 3.0f, f23, f11);
                            float x2 = f10.x(f27, 2.0f, f23, measuredHeight);
                            if (z3) {
                                z = T2(min2, f32, x, x2, max3, P2(i32 + 15));
                                f12 = f17;
                                f13 = f16;
                                this.L5.k(min2, f32, iq1.i(P22, 0.2f, 0.38f, min2 - x, x), Math.min(f32, measuredHeight) - (((P24 * 10.0f) + 6.0f) * f23), x, x2, z, f34, O2(iArr6, Q2(i28)));
                                b3b b3bVar4 = this.L5;
                                float abs = (Math.abs(x - min2) * 1.35f) / z;
                                b3bVar4.f(Math.max(-abs, Math.min(abs, max3)));
                            } else {
                                f12 = f17;
                                f13 = f16;
                                z = pvb.z(i33, 0.16f, 0.92f, (P2(i32 + 15) * 0.16f) + 0.5f);
                                this.L5.k(min2, f32, iq1.i(P22, 0.25f, f24, f11 - min2, min2), Math.min(f32, measuredHeight) - (((P24 * 22.0f) + 8.0f) * f23), x, x2, z, f34, O2(iArr6, Q2(i28)));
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
                        if (P2(i40 + 5) <= (((i39 * 0.7f) / 255.0f) + 0.3f) * f39) {
                            float P25 = P2(i40 + 6);
                            float P26 = P2(i40 + 7);
                            float P27 = P2(i40 + 8);
                            i = i9;
                            float f40 = P25 - 0.5f;
                            int i41 = i24;
                            float f41 = max2;
                            float f42 = (f40 * f41) + f38 + i37;
                            float f43 = f35 + i34;
                            i2 = i34;
                            float f44 = P26 - 0.5f;
                            float f45 = (f41 * f44) + f43;
                            float f46 = f42 - f36;
                            float f47 = f45 - f37;
                            i4 = max2;
                            float sqrt = (float) Math.sqrt((f47 * f47) + (f46 * f46));
                            if (sqrt < ul.M(1.0f)) {
                                double d = P27 * 3.141592653589793d * 2.0d;
                                float cos = (float) Math.cos(d);
                                f6 = (float) Math.sin(d);
                                f7 = cos;
                            } else {
                                f6 = f47 / sqrt;
                                f7 = f46 / sqrt;
                            }
                            float P28 = ((P2(i40 + 9) * 13.0f) + 7.0f) * f23 * (z3 ? 0.6f : 1.0f);
                            float f48 = P27 * 0.05f;
                            float f49 = f7;
                            float f50 = f6;
                            float min4 = (Math.min(f48, 0.09f) * this.M5) + f42;
                            float x3 = f10.x(f44, 3.0f, f23, f3);
                            float x4 = f10.x(f40, 2.0f, f23, measuredHeight);
                            if (z3) {
                                f5 = max3;
                                P2 = T2(min4, f45, x3, x4, max3, P2(i40 + 10)) * 1.08f;
                                f8 = f48;
                                i5 = i35;
                                this.L5.k(min4, f45, iq1.i(P25, 0.2f, 0.38f, min4 - x3, x3), Math.min(f45, measuredHeight) - (((P26 * 10.0f) + 6.0f) * f23), x3, x4, P2, f8, O2(iArr6, Q2(i38)));
                                b3b b3bVar5 = this.L5;
                                float abs2 = (Math.abs(x3 - min4) * 1.35f) / P2;
                                b3bVar5.f(Math.max(-abs2, Math.min(abs2, f5)));
                            } else {
                                f8 = f48;
                                i5 = i35;
                                f5 = max3;
                                P2 = (P2(i40 + 10) * 0.2f) + 0.56f;
                                this.L5.k(min4, f45, iq1.i(P25, 0.25f, 0.3f, f3 - min4, min4), Math.min(f45, measuredHeight) - (((P26 * 22.0f) + 8.0f) * f23), x3, x4, P2, f8, O2(iArr6, Q2(i38)));
                            }
                            b3b b3bVar6 = this.L5;
                            int i42 = b3bVar6.D;
                            int i43 = ((i42 + r15) - 1) % b3bVar6.c;
                            b3bVar6.x[i43] = f49 * P28;
                            b3bVar6.y[i43] = f50 * P28;
                            i3 = i41 + 1;
                            fArr2[i41] = (P2 * 0.95f) + f8;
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
            g02 g02Var = this.a2;
            g02Var.getClass();
            long uptimeMillis = SystemClock.uptimeMillis();
            if (g02Var.c || g02Var.e) {
                f4 = 1.0f;
            } else if (g02Var.f) {
                f4 = g02Var.a;
            } else {
                long j = g02Var.H;
                if (j < 0) {
                    j = uptimeMillis;
                }
                f4 = g02.a(uptimeMillis - j);
            }
            g02Var.s = ul.T1(0.85f, 1.0f, f4) * ul.M(5.0f);
            g02Var.n = true;
            if (g02Var.G) {
                uptimeMillis -= 240;
            }
            g02Var.r = uptimeMillis;
            g02Var.y = 0.0f;
            g02Var.x = 0.0f;
            g02Var.w = 0.0f;
            g02Var.c = false;
            g02Var.d.stop();
            g02Var.g().P(true, 0.0f);
            g02Var.invalidate();
            this.n = 0.0f;
            this.h = 0.55f;
            v2();
            float f54 = this.V5 + 260.0f + 16.0f;
            ValueAnimator ofFloat = ValueAnimator.ofFloat(0.0f, f54);
            ofFloat.setDuration((long) f54);
            ofFloat.setInterpolator(new LinearInterpolator());
            ofFloat.addUpdateListener(new yw1(this, this.a2, ul.M(3.0f) + ul.M(12.0f), this.C2));
            ofFloat.addListener(new vx1(this));
            return ofFloat;
        } catch (Throwable unused) {
            return null;
        }
    }

    public final void e2() {
        gw1 gw1Var = this.E3;
        if (gw1Var == null || !se2.V(gw1Var.e)) {
            return;
        }
        h41.b0(gw1Var).f(qh7.s1(this.R).n4.s1.f(), new tw1(this, (byte) 14)).j();
    }

    public final void f0() {
        l lVar = this.D2;
        kua kuaVar = this.b2;
        if (lVar == null) {
            l lVar2 = new l(this, getContext());
            this.D2 = lVar2;
            lVar2.setVisibility(8);
            kuaVar.addView(this.D2, n0f.e(-1, -2, 80));
        }
        if (this.C2 != null) {
            return;
        }
        RecordCircle recordCircle = new RecordCircle(getContext());
        this.C2 = recordCircle;
        recordCircle.setVisibility(8);
        kuaVar.addView(this.C2, n0f.e(-1, -2, 80));
    }

    public final void f1() {
        k(false);
        svc svcVar = this.r1;
        byte b = 1;
        if (svcVar != null) {
            svcVar.k("destroy", true);
            vvc vvcVar = svcVar.h;
            if (vvcVar != null) {
                ul.D2(vvcVar);
                svcVar.h = null;
            }
            kvc kvcVar = svcVar.L;
            if (kvcVar != null) {
                ul.D2(kvcVar);
                svcVar.L = null;
            }
            this.r1 = null;
        }
        if (this.m1) {
            this.m1 = false;
            DictationAsr.e0(this.q1);
        }
        ip3 ip3Var = this.j1;
        if (ip3Var != null) {
            DictationAsr.e0(ip3Var.n0);
            ip3Var.o();
            oq3 oq3Var = ip3Var.F;
            if (oq3Var != null) {
                oq3Var.a();
            }
            tb2 tb2Var = ip3Var.b0;
            if (tb2Var != null) {
                tb2Var.f = null;
            }
            ul.D2(ip3Var.s);
            ul.D2(ip3Var.w);
            this.j1 = null;
        }
        wc9 wc9Var = this.i1;
        if (wc9Var != null) {
            wc9Var.T = true;
            inc incVar = wc9Var.n;
            if (incVar != null) {
                incVar.t0(false);
                wc9Var.n.l0();
                wc9Var.n = null;
            }
        }
        if (this.i1 != null && this.Q3 != null) {
            yw6 d0 = yw6.d0(this.R);
            long j = this.F3;
            gw1 gw1Var = this.E3;
            long c = (gw1Var == null || !gw1Var.x4) ? 0L : gw1Var.c();
            wc9 wc9Var2 = this.i1;
            float audioLeft = wc9Var2 == null ? 0.0f : wc9Var2.getAudioLeft();
            wc9 wc9Var3 = this.i1;
            d0.e2(j, c, audioLeft, wc9Var3 == null ? 1.0f : wc9Var3.getAudioRight());
        }
        this.N2 = true;
        yt7.f(this.R).n(this, yt7.n2);
        yt7.f(this.R).n(this, yt7.q2);
        yt7.f(this.R).n(this, yt7.r2);
        yt7.f(this.R).n(this, yt7.o2);
        yt7.f(this.R).n(this, yt7.Z5);
        yt7.f(this.R).n(this, yt7.p2);
        yt7.f(this.R).n(this, yt7.m2);
        yt7.f(this.R).n(this, yt7.s);
        yt7.f(this.R).n(this, yt7.t2);
        yt7.f(this.R).n(this, yt7.v2);
        yt7.f(this.R).n(this, yt7.g2);
        yt7.f(this.R).n(this, yt7.B0);
        yt7.f(this.R).n(this, yt7.K);
        yt7.f(this.R).n(this, yt7.p1);
        yt7.f(this.R).n(this, yt7.u2);
        yt7.f(this.R).n(this, yt7.U2);
        yt7.f(this.R).n(this, yt7.b3);
        yt7.f(this.R).n(this, yt7.k5);
        yt7.f(this.R).n(this, yt7.T3);
        yt7.e().n(this, yt7.n4);
        tz1 tz1Var = this.V0;
        if (tz1Var != null) {
            tz1Var.A();
        }
        tw1 tw1Var = this.I0;
        if (tw1Var != null) {
            ul.r(tw1Var);
            this.I0 = null;
        }
        PowerManager.WakeLock wakeLock = this.f3;
        if (wakeLock != null) {
            try {
                wakeLock.release();
                this.f3 = null;
            } catch (Exception e) {
                if4.g(e, true);
            }
        }
        if (this.l3 && !this.d1) {
            ul.e3(new o9(this.D3, b));
        }
        kua kuaVar = this.b2;
        if (kuaVar != null) {
            kuaVar.setDelegate(null);
        }
        py1 py1Var = this.r0;
        if (py1Var != null) {
            py1Var.e = false;
            py1Var.dismiss();
        }
    }

    public boolean f2(Runnable runnable) {
        return false;
    }

    public final void g0() {
        if (this.e1 != null || getContext() == null) {
            return;
        }
        b6 b6Var = new b6(getContext(), (byte) 5);
        this.e1 = b6Var;
        b6Var.setClipChildren(false);
        this.e1.setVisibility(8);
        this.n2.addView(this.e1, n0f.c(44.0f, -1));
        this.e1.setOnTouchListener(new r8((byte) 28));
        b6 b6Var2 = this.e1;
        SlideTextView slideTextView = new SlideTextView(getContext());
        this.Z1 = slideTextView;
        b6Var2.addView(slideTextView, n0f.d(-1, -1.0f, 0, 45.0f, 0.0f, 0.0f, 0.0f));
        LinearLayout linearLayout = new LinearLayout(getContext());
        this.d = linearLayout;
        linearLayout.setOrientation(0);
        this.d.setPadding(ul.M(13.0f), 0, 0, 0);
        this.d.setFocusable(false);
        LinearLayout linearLayout2 = this.d;
        g02 g02Var = new g02(this, getContext());
        this.a2 = g02Var;
        linearLayout2.addView(g02Var, n0f.t(28, 28, 16, 0, 0, 0, 0));
        this.a2.d(k0());
        this.a2.setOnClickListener(new ww1(this, (byte) 0));
        LinearLayout linearLayout3 = this.d;
        k02 k02Var = new k02(this, getContext());
        this.Z0 = k02Var;
        linearLayout3.addView(k02Var, n0f.t(-1, -1, 16, 6, 0, 0, 0));
        this.e1.addView(this.d, n0f.e(-1, -1, 16));
    }

    public final void g2() {
        h2(1, 0, true, true);
    }

    public jb getAdjustPanLayoutHelper() {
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

    public kw1 getBotWebViewButton() {
        if (this.l0 == null) {
            kw1 kw1Var = new kw1(getContext());
            this.l0 = kw1Var;
            kw1Var.setVisibility(8);
            X();
            this.l0.setBotMenuButton(this.m0);
            this.n2.addView(this.l0, n0f.e(-1, -1, 80));
        }
        return this.l0;
    }

    public int getCursorPosition() {
        az1 az1Var = this.F0;
        if (az1Var == null) {
            return 0;
        }
        return az1Var.getSelectionStart();
    }

    public CharSequence getDraftMessage() {
        if (this.O2 != null) {
            if (TextUtils.isEmpty(this.K2)) {
                return null;
            }
            return this.K2;
        }
        if (this.F0 == null || !K0()) {
            return null;
        }
        return this.F0.getText();
    }

    @Override // pmb
    public float getEditFieldBottomOffset() {
        if (this.F0 == null) {
            return 0.0f;
        }
        return ((FrameLayout.LayoutParams) r1.getLayoutParams()).bottomMargin - ul.M(1.5f);
    }

    @Override // pmb
    public Editable getEditText() {
        az1 az1Var = this.F0;
        if (az1Var == null) {
            return null;
        }
        return az1Var.getText();
    }

    public k97 getEditingMessageObject() {
        return this.O2;
    }

    public long getEffectId() {
        return this.n7;
    }

    public View getEmojiButton() {
        return this.R0;
    }

    public int getEmojiPadding() {
        return this.p3;
    }

    public w44 getEmojiView() {
        return this.V0;
    }

    public float getExitTransition() {
        return this.a5;
    }

    @Override // pmb
    public CharSequence getFieldText() {
        if (this.F0 == null || !K0()) {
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
        o97 o97Var;
        m97 m97Var;
        gw1 gw1Var = this.E3;
        int size = (gw1Var == null || (o97Var = gw1Var.x5) == null || (m97Var = o97Var.b) == null) ? 0 : m97Var.g.size();
        az1 az1Var = this.F0;
        if (az1Var == null || TextUtils.isEmpty(az1Var.getText())) {
            if (this.S3 == null) {
            }
            size++;
        } else {
            String obj = this.F0.getText().toString();
            ar3 ar3Var = vea.J;
            String trim = obj.trim();
            if (trim.length() != 0) {
                while (obj.startsWith("\n")) {
                    obj = obj.substring(1);
                }
                while (obj.endsWith("\n")) {
                    obj = gu2.m(1, 0, obj);
                }
                trim = obj;
            }
            int t1 = qh7.s1(this.S.a).t1();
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
        k02 k02Var = this.Z0;
        if (k02Var == null || !k02Var.a) {
            return 0L;
        }
        return k02Var.d;
    }

    public k97 getReplyingMessageObject() {
        return this.I3;
    }

    public int getRestingFieldHeight() {
        az1 az1Var = this.F0;
        if (az1Var == null) {
            return ul.M(44.0f);
        }
        FrameLayout.LayoutParams layoutParams = (FrameLayout.LayoutParams) az1Var.getLayoutParams();
        return Math.max(ul.M(44.0f), this.F0.getLineHeight() + this.F0.getPaddingBottom() + this.F0.getPaddingTop() + layoutParams.topMargin + layoutParams.bottomMargin);
    }

    public int getSelectionLength() {
        az1 az1Var = this.F0;
        if (az1Var == null) {
            return 0;
        }
        try {
            return az1Var.getSelectionEnd() - this.F0.getSelectionStart();
        } catch (Exception e) {
            if4.g(e, true);
            return 0;
        }
    }

    public View getSendButton() {
        return getSendButtonInternal().getVisibility() == 0 ? getSendButtonInternal() : this.a1;
    }

    public View getSendButtonInternal() {
        return this.K0;
    }

    public wb7 getSendMessageSuggestionParams() {
        gw1 gw1Var = this.E3;
        if (gw1Var != null) {
            return gw1Var.y5;
        }
        return null;
    }

    public long getSendMonoForumPeerId() {
        gw1 gw1Var = this.E3;
        if (gw1Var != null) {
            return gw1Var.j7();
        }
        return 0L;
    }

    public hfa getSenderSelectView() {
        return this.q0;
    }

    public kua getSizeNotifierLayout() {
        return this.b2;
    }

    public float getSlideToCancelProgress() {
        return this.X4;
    }

    public CharSequence getSlowModeTimer() {
        if (this.H0 > 0) {
            return ((tta) this.G0.c).getText();
        }
        return null;
    }

    public long getStarsPrice() {
        gw1 gw1Var = this.E3;
        return gw1Var != null ? gw1Var.getMessagesController().M1(gw1Var.a()) : qh7.s1(this.R).M1(this.F3);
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
        tL_textWithEntities.entities = yw6.d0(uic.t0).Y(charSequenceArr, true, true);
        tL_textWithEntities.text = charSequenceArr[0].toString();
        return tL_textWithEntities;
    }

    public float getTopViewEnterProgress() {
        return this.K7.e;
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

    public hdc getTrendingStickersAlert() {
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
        int i = svb.Ll;
        PorterDuff.Mode mode = PorterDuff.Mode.MULTIPLY;
        nvb nvbVar = this.K4;
        qwb.x(this, mutate, i, nvbVar, mode);
        qwb.x(this, mutate2, svb.ag, nvbVar, mode);
        uo2 uo2Var = new uo2(mutate, mutate2);
        jy1 jy1Var = new jy1(this, getContext());
        this.y2 = jy1Var;
        jy1Var.setImageDrawable(uo2Var);
        this.y2.setVisibility(8);
        this.y2.setContentDescription(fg6.M0(2131745521, null));
        this.y2.setScaleType(ImageView.ScaleType.CENTER);
        jy1 jy1Var2 = this.y2;
        int i2 = svb.i6;
        qwb.R(jy1Var2, svb.f0(I0(i2), 1, -1), null, qwb.M(i2), nvbVar);
        this.n2.addView(this.y2, 2, n0f.e(44, 44, 85));
        this.y2.setOnClickListener(new ww1(this, (byte) 7));
        this.y2.setTranslationX(0.0f);
    }

    public final void h1() {
        this.Y2 = true;
        svc svcVar = this.r1;
        if (svcVar != null) {
            svcVar.k("chat paused", true);
        }
        if (k0() && this.u3) {
            o0();
        }
        py1 py1Var = this.r0;
        if (py1Var != null) {
            py1Var.e = false;
            py1Var.dismiss();
        }
        if (this.o3) {
            this.a3 = true;
        }
        mx1 mx1Var = new mx1(this, (byte) 9);
        this.h7 = mx1Var;
        ul.f3(mx1Var, 500L);
    }

    public final void h2(int i, int i2, boolean z, boolean z2) {
        byte b;
        boolean z3;
        boolean z4;
        int i3;
        ViewGroup viewGroup;
        int i4;
        float f;
        if (i != 2) {
            io ioVar = this.z4;
            ky1 ky1Var = this.M4;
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
                    qz1 qz1Var = this.w2;
                    if (qz1Var == null || qz1Var.getVisibility() == 8) {
                        i3 = 0;
                    } else {
                        this.w2.setVisibility(8);
                        this.Y0 = false;
                        i3 = this.w2.getMeasuredHeight();
                    }
                    this.V0.setShowing(true);
                    tz1 tz1Var = this.V0;
                    this.d4 = 0;
                    viewGroup = tz1Var;
                } else if (i2 == 1) {
                    if (this.Y0) {
                        this.w2.getVisibility();
                    }
                    this.Y0 = true;
                    tz1 tz1Var2 = this.V0;
                    if (tz1Var2 == null || tz1Var2.getVisibility() == 8) {
                        i4 = 0;
                    } else {
                        this.c2.removeView(this.V0);
                        this.V0.setVisibility(8);
                        this.V0.setShowing(false);
                        this.X0 = false;
                        i4 = this.V0.getMeasuredHeight();
                    }
                    this.w2.setVisibility(0);
                    qz1 qz1Var2 = this.w2;
                    this.d4 = 1;
                    qh7.s1(this.R).a4.edit().remove("closed_botkeyboard_" + getTopicKeyString()).apply();
                    i3 = i4;
                    viewGroup = qz1Var2;
                } else {
                    i3 = 0;
                    viewGroup = null;
                }
                this.U2 = i2;
                if (this.m3 <= 0) {
                    f = 200.0f;
                    this.m3 = qh7.d1().getInt("kbd_height", ul.M(200.0f));
                } else {
                    f = 200.0f;
                }
                int i5 = this.n3;
                if (i5 <= 0) {
                    i5 = qh7.d1().getInt("kbd_height_land3", ul.M(f));
                    this.n3 = i5;
                }
                Point point = ul.q;
                if (point.x <= point.y) {
                    i5 = this.m3;
                }
                gw1 gw1Var = this.E3;
                if (gw1Var != null && gw1Var.getParentLayout() != null) {
                    i5 -= ((ActionBarLayout) gw1Var.getParentLayout()).u(false);
                }
                if (i2 == 1) {
                    i5 = Math.min(this.w2.getKeyboardHeight(), i5);
                }
                qz1 qz1Var3 = this.w2;
                if (qz1Var3 != null) {
                    qz1Var3.setPanelHeight(i5);
                }
                if (viewGroup != null && this.H7 == null) {
                    FrameLayout.LayoutParams layoutParams = (FrameLayout.LayoutParams) viewGroup.getLayoutParams();
                    layoutParams.height = i5;
                    viewGroup.setLayoutParams(layoutParams);
                }
                if (!ul.E) {
                    ul.v1(this.F0);
                }
                kua kuaVar = this.b2;
                if (kuaVar != null) {
                    this.p3 = i5;
                    kuaVar.requestLayout();
                    N1(true, true);
                    r2(true);
                    k1();
                    if (this.X2 && !this.o3 && i5 != i3 && z) {
                        mx1 mx1Var = new mx1(this, z7 ? 1 : 0);
                        if (this.w) {
                            this.x = mx1Var;
                        } else {
                            AnimatorSet animatorSet = new AnimatorSet();
                            this.W0 = animatorSet;
                            float f2 = i5 - i3;
                            if (this.H7 != null) {
                                animatorSet.playTogether(ValueAnimator.ofFloat(f2, 0.0f));
                            } else {
                                viewGroup.setTranslationY(f2);
                                this.W0.playTogether(ObjectAnimator.ofFloat(viewGroup, (Property<ViewGroup, Float>) property, f2, 0.0f));
                            }
                            this.W0.setInterpolator(jb.w);
                            this.W0.setDuration(250L);
                            this.W0.addListener(new v5(this, mx1Var, (byte) 13));
                            ul.f3(ky1Var, 50L);
                            ioVar.d();
                        }
                        requestLayout();
                    }
                }
                fbd fbdVar = this.H7;
                if (fbdVar != null) {
                    ((ibd) fbdVar).h(i5);
                }
            } else {
                if (this.R0 != null) {
                    N1(false, true);
                }
                this.U2 = -1;
                tz1 tz1Var3 = this.V0;
                if (tz1Var3 != null) {
                    if (i == 2 && !ul.D && !ul.E) {
                        this.v4 = false;
                        e02 e02Var = this.O3;
                        if (e02Var != null) {
                            e02Var.n(0.0f);
                        }
                        this.c2.removeView(this.V0);
                        this.V0 = null;
                    } else if (!this.X2 || this.o3 || this.o4) {
                        e02 e02Var2 = this.O3;
                        if (e02Var2 != null) {
                            e02Var2.n(0.0f);
                        }
                        z5 = false;
                        this.p3 = 0;
                        this.c2.removeView(this.V0);
                        this.V0.setVisibility(8);
                        this.V0.setShowing(false);
                    } else {
                        this.X0 = true;
                        this.d4 = 0;
                        tz1Var3.setShowing(false);
                        nx1 nx1Var = new nx1(this, i, z6 ? 1 : 0);
                        if (this.w) {
                            z3 = false;
                            this.x = nx1Var;
                        } else {
                            AnimatorSet animatorSet2 = new AnimatorSet();
                            this.W0 = animatorSet2;
                            fbd fbdVar2 = this.H7;
                            tz1 tz1Var4 = this.V0;
                            if (fbdVar2 != null) {
                                z3 = false;
                                animatorSet2.playTogether(ValueAnimator.ofFloat(tz1Var4.getMeasuredHeight()), ValueAnimator.ofFloat(0.0f, 1.0f));
                            } else {
                                z3 = false;
                                animatorSet2.playTogether(ObjectAnimator.ofFloat(tz1Var4, (Property<tz1, Float>) property, tz1Var4.getMeasuredHeight()));
                            }
                            this.W0.setInterpolator(jb.w);
                            this.W0.setDuration(250L);
                            ioVar.d();
                            this.W0.addListener(new v5(this, nx1Var, (byte) 14));
                        }
                        ul.f3(ky1Var, 50L);
                        requestLayout();
                        z5 = z3;
                    }
                    this.X0 = z5;
                }
                qz1 qz1Var4 = this.w2;
                if (qz1Var4 != null && qz1Var4.getVisibility() == 0) {
                    if (i != 2 || ul.D || ul.E) {
                        if (this.X2 && !this.o3) {
                            if (this.Y0) {
                                this.d4 = 1;
                            }
                            AnimatorSet animatorSet3 = new AnimatorSet();
                            this.W0 = animatorSet3;
                            fbd fbdVar3 = this.H7;
                            qz1 qz1Var5 = this.w2;
                            if (fbdVar3 != null) {
                                b = 0;
                                animatorSet3.playTogether(ValueAnimator.ofFloat(qz1Var5.getMeasuredHeight()));
                            } else {
                                b = 0;
                                animatorSet3.playTogether(ObjectAnimator.ofFloat(qz1Var5, (Property<qz1, Float>) property, qz1Var5.getMeasuredHeight()));
                            }
                            this.W0.setInterpolator(jb.w);
                            this.W0.setDuration(250L);
                            this.W0.addListener(new yz1(this, i, b));
                            ioVar.d();
                            ul.f3(ky1Var, 50L);
                            requestLayout();
                        } else if (!this.Z3) {
                            this.w2.setVisibility(8);
                        }
                    }
                    this.Y0 = false;
                }
                if (i2 == 1 && this.b3 != null) {
                    qh7.s1(this.R).a4.edit().putInt("closed_botkeyboard_" + getTopicKeyString(), this.b3.f1()).apply();
                }
                r2(true);
                fbd fbdVar4 = this.H7;
                if (fbdVar4 != null) {
                    ((ibd) fbdVar4).i(z2);
                }
            }
            if (this.m4 || this.n4) {
                Q(true);
            }
            if (!this.o4 || i == 1) {
                z4 = false;
            } else {
                z4 = false;
                Z1(false, false, false, true);
            }
            w2(z4);
            I();
        }
    }

    @Override // android.view.View
    public final boolean hasOverlappingRendering() {
        return false;
    }

    public final void i(TLRPC.Document document) {
        yw6.d0(this.R).c(document, (int) (System.currentTimeMillis() / 1000), true);
        tz1 tz1Var = this.V0;
        if (tz1Var == null || document == null) {
            return;
        }
        boolean isEmpty = tz1Var.j1.isEmpty();
        tz1Var.X();
        if (isEmpty) {
            tz1Var.Y(false);
        }
    }

    public final void i0() {
        if (this.q0 != null || getContext() == null) {
            return;
        }
        hfa hfaVar = new hfa(getContext());
        ImageReceiver imageReceiver = new ImageReceiver(hfaVar);
        hfaVar.a = imageReceiver;
        hfaVar.b = new uc0((nvb) null);
        hfaVar.d = new Paint(1);
        Paint paint = new Paint(1);
        hfaVar.e = paint;
        imageReceiver.q0(ul.M(28.0f));
        paint.setStrokeWidth(ul.M(2.0f));
        paint.setStrokeCap(Paint.Cap.ROUND);
        paint.setStyle(Paint.Style.STROKE);
        hfaVar.updateColors();
        hfaVar.setContentDescription(fg6.a0("AccDescrSendAsPeer", null, 2131754770, ""));
        this.q0 = hfaVar;
        hfaVar.setOnClickListener(new ww1(this, (byte) 2));
        this.q0.setVisibility(8);
        this.n2.addView(this.q0, n0f.d(36, 36.0f, 83, 4.66f, 4.0f, 4.66f, 4.0f));
    }

    public final void i1() {
        az1 az1Var;
        this.Y2 = false;
        if (qh7.e1().getBoolean("design_voice_live_field", true)) {
            byte b = 3;
            long[] jArr = {150, 500, 1200};
            for (int i = 0; i < 3; i++) {
                ul.f3(new mx1(this, b), jArr[i]);
            }
        }
        mx1 mx1Var = this.h7;
        if (mx1Var != null) {
            ul.r(mx1Var);
            this.h7 = null;
        }
        if (J0() && A()) {
            return;
        }
        getVisibility();
        if (!this.a3 || org.telegram.ui.ActionBar.e.hasSheets(this.E3)) {
            return;
        }
        this.a3 = false;
        e02 e02Var = this.O3;
        if (e02Var != null) {
            e02Var.Z0();
        }
        if (this.G2 == 0 && (az1Var = this.F0) != null) {
            az1Var.requestFocus();
        }
        ul.G3(this.F0);
        if (ul.D || this.o3 || ul.E) {
            return;
        }
        this.Z3 = true;
        ky1 ky1Var = this.g4;
        ul.r(ky1Var);
        ul.f3(ky1Var, 100L);
    }

    public final void i2() {
        e02 e02Var = this.O3;
        if ((e02Var == null || !e02Var.e()) && ai3.y(this.F3)) {
            TLRPC.Chat M0 = qh7.s1(this.S.a).M0(Long.valueOf(-this.F3));
            h41 b0 = h41.b0(this.E3);
            StringBuilder sb = new StringBuilder();
            if (se2.p(M0)) {
                sb.append(fg6.M0(2131745280, null));
            }
            if (se2.u(M0)) {
                if (sb.length() > 0) {
                    sb.append(", ");
                }
                sb.append(fg6.M0(2131745277, null));
            }
            if (se2.t(M0)) {
                if (sb.length() > 0) {
                    sb.append(", ");
                }
                sb.append(fg6.M0(2131745278, null));
            }
            if (se2.o(M0)) {
                if (sb.length() > 0) {
                    sb.append(", ");
                }
                sb.append(fg6.M0(2131745281, null));
            }
            if (se2.l(M0)) {
                if (sb.length() > 0) {
                    sb.append(", ");
                }
                sb.append(fg6.M0(2131745282, null));
            }
            if (se2.v(M0)) {
                if (sb.length() > 0) {
                    sb.append(", ");
                }
                sb.append(fg6.M0(2131745276, null));
            }
            if (se2.s(M0)) {
                if (sb.length() > 0) {
                    sb.append(", ");
                }
                sb.append(fg6.M0(2131745279, null));
            }
            if (se2.m(M0)) {
                if (sb.length() > 0) {
                    sb.append(", ");
                }
                sb.append(fg6.M0(2131745283, null));
            }
            b0.G(R.raw.passcode_lock_close, 3, fg6.a0("SendPlainTextRestrictionHint", null, 2131745265, sb.toString())).j();
        }
    }

    public final void j(TLRPC.Document document) {
        a0();
        tz1 tz1Var = this.V0;
        int i = tz1Var.d1;
        yw6.d0(i).d(0, null, document, (int) (System.currentTimeMillis() / 1000), false);
        boolean isEmpty = tz1Var.k1.isEmpty();
        tz1Var.k1 = yw6.d0(i).j0(0, true);
        o44 o44Var = tz1Var.z0;
        if (o44Var != null) {
            o44Var.f();
        }
        if (isEmpty) {
            tz1Var.Y(false);
        }
    }

    public final void j0() {
        ValueAnimator valueAnimator = this.U6;
        if (valueAnimator != null) {
            valueAnimator.cancel();
            this.U6 = null;
        }
        if (!this.u3) {
            q0(false, false);
            return;
        }
        if (this.S6) {
            this.T6 = 1.0f;
            this.H1 = SystemClock.uptimeMillis() + 1500;
        }
        this.S6 = false;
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
    public final boolean j1(View view) {
        TLRPC.User user;
        int measuredHeight;
        az1 az1Var;
        o97 o97Var;
        m97 m97Var;
        ArrayList arrayList;
        r rVar;
        boolean z;
        o97 o97Var2;
        h02 s;
        sy5 sy5Var;
        boolean z2;
        boolean z3;
        boolean z4;
        String str;
        ArrayList arrayList2;
        az1 az1Var2;
        byte b = 0;
        if (!c()) {
            byte b2 = 5;
            gw1 gw1Var = this.E3;
            if ((gw1Var == null || gw1Var.g4 != 5) && !this.M7.f) {
                boolean z5 = this.k6;
                byte b3 = 16;
                iy1 iy1Var = this.K0;
                nvb nvbVar = this.K4;
                byte b4 = 1;
                if (z5 || !(((az1Var = this.F0) != null && !TextUtils.isEmpty(az1Var.getText())) || gw1Var == null || (o97Var = gw1Var.x5) == null || (m97Var = o97Var.b) == null || (arrayList = m97Var.e) == null || arrayList.isEmpty())) {
                    boolean z6 = gw1Var != null && ijc.D(gw1Var.i());
                    if (this.P0 == null) {
                        ActionBarPopupWindow$ActionBarPopupWindowLayout actionBarPopupWindow$ActionBarPopupWindowLayout = new ActionBarPopupWindow$ActionBarPopupWindowLayout(this.D3, nvbVar);
                        this.P0 = actionBarPopupWindow$ActionBarPopupWindowLayout;
                        actionBarPopupWindow$ActionBarPopupWindowLayout.setAnimationEnabled(false);
                        this.P0.setOnTouchListener(new ty1(this));
                        this.P0.setDispatchKeyEventListener(new lx1(this));
                        this.P0.setShownFromBottom(false);
                        boolean z7 = gw1Var != null && gw1Var.M4();
                        boolean z8 = !z6 && (this.H0 <= 0 || c());
                        if (z7) {
                            boolean z9 = !z8;
                            c8 c8Var = new c8(0, this.K4, getContext(), true, z9);
                            this.p6 = c8Var;
                            if (z6) {
                                c8Var.k(fg6.M0(2131745187, null), R.drawable.msg_calendar2, null);
                            } else {
                                c8Var.k(fg6.M0(2131745532, null), R.drawable.msg_calendar2, null);
                            }
                            this.p6.setMinimumWidth(ul.M(196.0f));
                            this.p6.setOnClickListener(new ww1(this, (byte) 14));
                            this.P0.a(this.p6, n0f.o(-1, 44));
                            boolean z10 = fma.a;
                            SharedPreferences.Editor edit = qh7.e1().edit();
                            edit.putInt("scheduledHintShows", 3);
                            edit.apply();
                            if (!z6 && this.F3 > 0) {
                                c8 c8Var2 = new c8(0, this.K4, getContext(), true, z9);
                                this.c = c8Var2;
                                c8Var2.k(fg6.M0(2131745259, null), R.drawable.msg_online, null);
                                this.c.setMinimumWidth(ul.M(196.0f));
                                this.c.setOnClickListener(new ww1(this, (byte) 15));
                                this.P0.a(this.c, n0f.o(-1, 44));
                            }
                        }
                        if (z8) {
                            c8 c8Var3 = new c8(0, this.K4, getContext(), !z7, true);
                            user = null;
                            c8Var3.k(fg6.M0(2131745256, null), R.drawable.input_notify_off, null);
                            c8Var3.setMinimumWidth(ul.M(196.0f));
                            c8Var3.setOnClickListener(new ww1(this, b3));
                            this.P0.a(c8Var3, n0f.o(-1, 44));
                        } else {
                            user = null;
                        }
                        uy1 uy1Var = new uy1(this, this.P0);
                        this.O0 = uy1Var;
                        uy1Var.b = false;
                        uy1Var.setAnimationStyle(R.style.PopupContextAnimation2);
                        this.O0.setOutsideTouchable(true);
                        this.O0.setClippingEnabled(true);
                        this.O0.setInputMethodMode(2);
                        this.O0.setSoftInputMode(0);
                        this.O0.getContentView().setFocusableInTouchMode(true);
                        boolean z11 = fma.a;
                        SharedPreferences.Editor edit2 = qh7.e1().edit();
                        edit2.putInt("scheduledOrNoSoundHintShows", 3);
                        edit2.apply();
                        e02 e02Var = this.O3;
                        if (e02Var != null) {
                            e02Var.W1();
                        }
                    } else {
                        user = null;
                    }
                    c8 c8Var4 = this.p6;
                    if (c8Var4 != null) {
                        c8Var4.setVisibility(this.P ? 8 : 0);
                    }
                    if (this.c != null) {
                        TLRPC.User i = gw1Var == null ? user : gw1Var.i();
                        if (i != null && !i.bot) {
                            TLRPC.UserStatus userStatus = i.status;
                            if (!(userStatus instanceof TLRPC.TL_userStatusEmpty) && !(userStatus instanceof TLRPC.TL_userStatusOnline) && !(userStatus instanceof TLRPC.TL_userStatusRecently) && !(userStatus instanceof TLRPC.TL_userStatusLastMonth) && !(userStatus instanceof TLRPC.TL_userStatusLastWeek)) {
                                this.c.setVisibility(0);
                            }
                        }
                        this.c.setVisibility(8);
                    }
                    this.P0.setupRadialSelectors(I0(svb.I5));
                    this.P0.measure(View.MeasureSpec.makeMeasureSpec(ul.M(1000.0f), TLObject.FLAG_31), View.MeasureSpec.makeMeasureSpec(ul.M(1000.0f), TLObject.FLAG_31));
                    this.O0.setFocusable(true);
                    int[] iArr = this.C3;
                    view.getLocationInWindow(iArr);
                    if (this.o3) {
                        int measuredHeight2 = getMeasuredHeight();
                        View view2 = this.v2;
                        if (measuredHeight2 > ul.M((view2 == null || view2.getVisibility() != 0) ? 58.0f : 102.0f)) {
                            measuredHeight = view.getMeasuredHeight() + iArr[1];
                            this.O0.showAtLocation(view, 51, ul.M(8.0f) + ((view.getMeasuredWidth() + iArr[0]) - this.P0.getMeasuredWidth()), measuredHeight);
                            this.O0.b();
                            iy1Var.invalidate();
                            view.performHapticFeedback(3, 2);
                            return true;
                        }
                    }
                    measuredHeight = (iArr[1] - this.P0.getMeasuredHeight()) - ul.M(2.0f);
                    this.O0.showAtLocation(view, 51, ul.M(8.0f) + ((view.getMeasuredWidth() + iArr[0]) - this.P0.getMeasuredWidth()), measuredHeight);
                    this.O0.b();
                    iy1Var.invalidate();
                    view.performHapticFeedback(3, 2);
                    return true;
                }
                kb7 kb7Var = this.M0;
                if (kb7Var != null) {
                    kb7Var.f(false);
                }
                ul.r(this.o6);
                vy1 vy1Var = new vy1(this, getContext(), nvbVar, b);
                this.M0 = vy1Var;
                vy1Var.setOnDismissListener(new hx1(this, b4));
                boolean z12 = (this.S3 == null && ((az1Var2 = this.F0) == null || TextUtils.isEmpty(az1Var2.getText()))) ? false : true;
                ArrayList arrayList3 = new ArrayList();
                if (this.t2 != null) {
                    TLRPC.TL_message tL_message = new TLRPC.TL_message();
                    tL_message.id = 0;
                    tL_message.out = true;
                    tL_message.peer_id = qh7.s1(this.R).y1(this.F3);
                    tL_message.from_id = qh7.s1(this.R).y1(uic.h(this.R).e());
                    tL_message.rich_message = this.t2;
                    k97 k97Var = new k97(this.R, tL_message, false, true);
                    k97 k97Var2 = this.I3;
                    if (k97Var2 != null && !k97Var2.p) {
                        k97Var.C = k97Var2;
                    }
                    k97Var.W2 = Boolean.TRUE;
                    k97Var.n0(null);
                    k97Var.w1 = true;
                    k97Var.B0 = true;
                    arrayList3.add(k97Var);
                } else if (this.Q3 != null) {
                    TLRPC.TL_message tL_message2 = new TLRPC.TL_message();
                    tL_message2.id = 0;
                    tL_message2.out = true;
                    tL_message2.peer_id = qh7.s1(this.R).y1(this.F3);
                    tL_message2.from_id = qh7.s1(this.R).y1(uic.h(this.R).e());
                    TLRPC.TL_messageMediaDocument tL_messageMediaDocument = new TLRPC.TL_messageMediaDocument();
                    tL_message2.media = tL_messageMediaDocument;
                    tL_messageMediaDocument.voice = true;
                    tL_messageMediaDocument.document = this.Q3;
                    tL_message2.send_state = 1;
                    tL_message2.attachPath = this.R3;
                    k97 k97Var3 = new k97(this.R, tL_message2, false, true);
                    k97 k97Var4 = this.I3;
                    if (k97Var4 != null && !k97Var4.p) {
                        k97Var3.C = k97Var4;
                    }
                    k97Var3.W2 = Boolean.TRUE;
                    k97Var3.n0(null);
                    k97Var3.w1 = true;
                    k97Var3.B0 = true;
                    arrayList3.add(k97Var3);
                } else if (z12) {
                    TLRPC.TL_message tL_message3 = new TLRPC.TL_message();
                    tL_message3.id = 0;
                    tL_message3.out = true;
                    tL_message3.peer_id = qh7.s1(this.R).y1(this.F3);
                    tL_message3.from_id = qh7.s1(this.R).y1(uic.h(this.R).e());
                    az1 az1Var3 = this.F0;
                    CharSequence[] charSequenceArr = {new SpannableStringBuilder(az1Var3 == null ? "" : az1Var3.getTextToUse())};
                    k97.d(charSequenceArr[0], true);
                    tL_message3.entities.addAll(yw6.d0(this.R).Y(charSequenceArr, true, true));
                    tL_message3.message = charSequenceArr[0].toString();
                    k97 k97Var5 = this.I3;
                    if (k97Var5 != null && !k97Var5.p) {
                        TLRPC.TL_messageReplyHeader tL_messageReplyHeader = new TLRPC.TL_messageReplyHeader();
                        k97 k97Var6 = this.J3;
                        if (k97Var6 != null) {
                            tL_messageReplyHeader.flags |= 2;
                            tL_messageReplyHeader.reply_to_top_id = k97Var6.f1();
                        }
                        tL_messageReplyHeader.flags |= 16;
                        tL_messageReplyHeader.reply_to_msg_id = this.I3.f1();
                        tL_message3.reply_to = tL_messageReplyHeader;
                    }
                    if (this.M3 != null) {
                        TLRPC.TL_messageMediaWebPage tL_messageMediaWebPage = new TLRPC.TL_messageMediaWebPage();
                        tL_messageMediaWebPage.webpage = this.M3;
                        if (gw1Var != null && (o97Var2 = gw1Var.x5) != null && o97Var2.o) {
                            boolean z13 = o97Var2.q;
                            tL_messageMediaWebPage.force_small_media = z13;
                            tL_messageMediaWebPage.force_large_media = !z13;
                            tL_message3.invert_media = o97Var2.r;
                        }
                        tL_message3.media = tL_messageMediaWebPage;
                    }
                    k97 k97Var7 = new k97(this.R, tL_message3, false, false);
                    k97 k97Var8 = this.I3;
                    if (k97Var8 != null && !k97Var8.p) {
                        k97Var7.C = k97Var8;
                    }
                    k97Var7.B0 = true;
                    k97Var7.W2 = Boolean.TRUE;
                    k97Var7.D = 0;
                    k97Var7.n0(null);
                    k97Var7.w1 = true;
                    arrayList3.add(k97Var7);
                } else if (gw1Var != null && (rVar = gw1Var.q3) != null && rVar.getTextureView() != null) {
                    kb7 kb7Var2 = this.M0;
                    TextureView textureView = gw1Var.q3.getTextureView();
                    kb7Var2.getClass();
                    if (textureView != null) {
                        kb7Var2.l0 = new RectF();
                        int[] iArr2 = new int[2];
                        textureView.getLocationOnScreen(iArr2);
                        kb7Var2.l0.set(iArr2[0], iArr2[1], textureView.getWidth() + r10, textureView.getHeight() + iArr2[1]);
                    }
                    z = true;
                    this.M0.r(arrayList3);
                    if (z12 && this.Q3 == null) {
                        kb7 kb7Var3 = this.M0;
                        az1 az1Var4 = this.F0;
                        c cVar = new c(this, (byte) 26);
                        qx1 qx1Var = new qx1(this, b);
                        kb7Var3.S = az1Var4;
                        kb7Var3.U = cVar;
                        kb7Var3.V = qx1Var;
                    }
                    s = this.M0.s(iy1Var, true, new x6(b4, this, z12));
                    if (s != null && this.x6 != null && z12 && this.Q3 == null && pc.b(this.R, l()) != null) {
                        nc ncVar = this.x6;
                        s.h0 = ncVar;
                        arrayList2 = ncVar.Q;
                        if (!arrayList2.contains(s)) {
                            arrayList2.add(s);
                        }
                        s.invalidate();
                        this.M0.setOnDismissListener(new rf(this, this.x6, s, b2));
                    }
                    if ((!z12 || z) && this.F3 >= 0) {
                        this.M0.a(gw1Var);
                        this.M0.p(this.n7);
                    }
                    sy5 I = sy5.I(this, nvbVar, iy1Var);
                    if (gw1Var == null && !gw1Var.z() && !this.k6 && l() != 0 && pc.b(this.R, l()) != null) {
                        I.a(0, c1(), fg6.M0(2131755004, null), null, svb.F8, svb.E8, new mx1(this, (byte) 14));
                        z2 = true;
                        sy5Var = I;
                    } else if (E()) {
                        sy5Var = I;
                        z2 = false;
                    } else {
                        I.a(0, c1(), fg6.M0(2131754948, null), null, svb.F8, svb.E8, new mx1(this, (byte) 10));
                        sy5Var = I;
                        z2 = true;
                    }
                    z3 = gw1Var == null && ijc.D(gw1Var.i());
                    z4 = gw1Var == null && gw1Var.M4();
                    if (!z3 || (this.H0 > 0 && !c())) {
                        b4 = 0;
                    }
                    if (z2 && (z4 || b4 != 0 || (gw1Var != null && this.O3 != null && se2.p0(gw1Var.e)))) {
                        sy5Var.k();
                    }
                    if (z4) {
                        sy5Var.b(R.drawable.msg_calendar2, fg6.M0(z3 ? 2131745187 : 2131745532, null), new mx1(this, (byte) 11), false);
                        if (!z3 && this.F3 > 0) {
                            sy5Var.b(R.drawable.msg_online, fg6.M0(2131745259, null), new mx1(this, (byte) 12), false);
                            this.c = sy5Var.B();
                        }
                    }
                    if (gw1Var == null && this.O3 != null && se2.p0(gw1Var.e)) {
                        str = null;
                        sy5Var.b(R.drawable.input_suggest_paid_24, fg6.M0(2131746746, null), new mx1(this, (byte) 13), false);
                    } else {
                        str = null;
                    }
                    if (b4 != 0) {
                        sy5Var.b(R.drawable.input_notify_off, fg6.M0(2131745256, str), new cx1(this, z12, (byte) 3), false);
                    }
                    sy5Var.b0();
                    if (this.c != null) {
                        TLRPC.User i2 = gw1Var == null ? null : gw1Var.i();
                        if (i2 != null && !i2.bot) {
                            TLRPC.UserStatus userStatus2 = i2.status;
                            if (!(userStatus2 instanceof TLRPC.TL_userStatusEmpty) && !(userStatus2 instanceof TLRPC.TL_userStatusOnline) && !(userStatus2 instanceof TLRPC.TL_userStatusRecently) && !(userStatus2 instanceof TLRPC.TL_userStatusLastMonth) && !(userStatus2 instanceof TLRPC.TL_userStatusLastWeek)) {
                                this.c.setVisibility(0);
                            }
                        }
                        this.c.setVisibility(8);
                    }
                    this.M0.q(sy5Var);
                    this.M0.show();
                    view.performHapticFeedback(3, 2);
                    return false;
                }
                z = false;
                this.M0.r(arrayList3);
                if (z12) {
                    kb7 kb7Var32 = this.M0;
                    az1 az1Var42 = this.F0;
                    c cVar2 = new c(this, (byte) 26);
                    qx1 qx1Var2 = new qx1(this, b);
                    kb7Var32.S = az1Var42;
                    kb7Var32.U = cVar2;
                    kb7Var32.V = qx1Var2;
                }
                s = this.M0.s(iy1Var, true, new x6(b4, this, z12));
                if (s != null) {
                    nc ncVar2 = this.x6;
                    s.h0 = ncVar2;
                    arrayList2 = ncVar2.Q;
                    if (!arrayList2.contains(s)) {
                    }
                    s.invalidate();
                    this.M0.setOnDismissListener(new rf(this, this.x6, s, b2));
                }
                if (!z12) {
                }
                this.M0.a(gw1Var);
                this.M0.p(this.n7);
                sy5 I2 = sy5.I(this, nvbVar, iy1Var);
                if (gw1Var == null) {
                }
                if (E()) {
                }
                if (gw1Var == null) {
                }
                if (gw1Var == null) {
                }
                if (!z3) {
                }
                b4 = 0;
                if (z2) {
                    sy5Var.k();
                }
                if (z4) {
                }
                if (gw1Var == null) {
                }
                str = null;
                if (b4 != 0) {
                }
                sy5Var.b0();
                if (this.c != null) {
                }
                this.M0.q(sy5Var);
                this.M0.show();
                view.performHapticFeedback(3, 2);
                return false;
            }
        }
        return false;
    }

    public final void j2(boolean z) {
        gw1 gw1Var;
        ip3 ip3Var = this.j1;
        boolean z2 = true;
        boolean z3 = ip3Var != null && ip3Var.q();
        if (z3 || (!(this.s2 || z) || (gw1Var = this.E3) == null || gw1Var.z() || this.O2 != null)) {
            z2 = false;
        } else {
            qh7.s1(this.R);
            boolean z4 = j21.a;
        }
        if (this.u6 == z2) {
            return;
        }
        this.u6 = z2;
        ImageView imageView = this.j2;
        imageView.setVisibility(0);
        imageView.animate().alpha(z2 ? 1.0f : 0.0f).scaleX(z2 ? 1.0f : z3 ? 0.85f : 0.6f).scaleY(z2 ? 1.0f : z3 ? 0.85f : 0.6f).setInterpolator(n63.h).setDuration((z3 || this.v6) ? 150L : 420L).withEndAction(new cx1(this, z2, (byte) 2)).start();
    }

    public final void k(boolean z) {
        gw1 gw1Var;
        if (this.z6 >= 0) {
            ConnectionsManager.getInstance(this.R).cancelRequest(this.z6, true);
            this.z6 = -1;
        }
        ky1 ky1Var = this.C6;
        if (ky1Var != null) {
            ul.r(ky1Var);
            this.C6 = null;
        }
        this.A6 = false;
        nc ncVar = this.x6;
        if (ncVar != null) {
            ncVar.e(false);
        }
        m();
        if (!z || (gw1Var = this.E3) == null) {
            return;
        }
        h41.b0(gw1Var).Q(R.raw.error, 36, "Couldn't rewrite the message. It wasn't sent.").j();
    }

    public final boolean k0() {
        if (this.l1) {
            return (this.T2 && this.d1) ? false : true;
        }
        return false;
    }

    public final void k1() {
        int height = this.b2.getHeight();
        if (!this.o3) {
            height -= this.p3;
        }
        e02 e02Var = this.O3;
        if (e02Var != null) {
            e02Var.N1(height);
        }
        if (this.v2 != null) {
            int currentActionBarHeight = org.telegram.ui.ActionBar.a.getCurrentActionBarHeight() + ul.M(72.0f);
            boolean z = this.W3;
            in0 in0Var = this.K7;
            if (height < currentActionBarHeight) {
                if (z) {
                    this.W3 = false;
                    if (this.V3) {
                        in0Var.a(false, false);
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
                in0Var.a(true, false);
            }
        }
    }

    public final boolean k2() {
        ImageView imageView;
        if (this.O == null && (imageView = this.l2) != null && imageView.getVisibility() == 0) {
            byte b = 2;
            if (qh7.e1().getInt("channelsuggesthint2", 0) < 2) {
                uk5 uk5Var = new uk5(getContext(), 3);
                this.O = uk5Var;
                uk5Var.r(13.0f);
                setHintGlass(this.O);
                this.O.q(true);
                this.O.u(fg6.a0(null, null, 2131744017, vr4.i(this.R, this.F3)));
                this.O.setPadding(ul.M(12.0f), 0, ul.M(12.0f), 0);
                this.O.p(1.0f, -((getWidth() - ul.M(12.0f)) - ((this.l2.getMeasuredWidth() / 2.0f) + (this.l2.getX() + (this.e2.getX() + this.n2.getX())))));
                addView(this.O, n0f.d(-1, 200.0f, 48, 0.0f, -192.0f, 0.0f, 0.0f));
                uk5 uk5Var2 = this.O;
                uk5Var2.r0 = new mx1(this, b);
                uk5Var2.d = 8000L;
                uk5Var2.w();
                qh7.e1().edit().putInt("channelsuggesthint2", qh7.e1().getInt("channelsuggesthint2", 0) + 1).apply();
                return true;
            }
        }
        return false;
    }

    public final long l() {
        gw1 gw1Var = this.E3;
        return gw1Var != null ? gw1Var.a() : this.F3;
    }

    public final boolean l0(View view, float[] fArr) {
        if (view == null || view.getWidth() <= 0 || !(view.getParent() instanceof View)) {
            return false;
        }
        ((View) view.getParent()).getLocationInWindow(this.f7);
        fArr[0] = (view.getWidth() / 2.0f) + view.getX() + r4[0];
        fArr[1] = (view.getHeight() / 2.0f) + view.getY() + r4[1];
        return true;
    }

    public final void l1() {
        qh7.e1().edit().putInt("aihintshown", 3).apply();
        qh7.s1(this.R).Q1().b();
        gw1 gw1Var = this.E3;
        long a = gw1Var != null ? gw1Var.a() : this.F3;
        if (!this.s2) {
            az1 az1Var = this.F0;
            if (az1Var == null) {
                return;
            }
            m1(az1Var.getText(), new qx1(this, (byte) 2));
            return;
        }
        if (this.t2 != null) {
            b1 b1Var = new b1(getContext(), this.K4);
            b1Var.j1(this.t2);
            b1Var.b2 = new qx1(this, (byte) 1);
            rx1 rx1Var = new rx1(this, a, (byte) 0);
            b1Var.c2 = a;
            b1Var.f2 = rx1Var;
            b1Var.show();
        }
    }

    public final void l2(boolean z, boolean z2) {
        if (this.v2 == null || this.U3 || getVisibility() != 0) {
            yx1 yx1Var = this.f1;
            if ((yx1Var == null || yx1Var.getVisibility() != 0) && !this.w3 && this.K3 == null && this.I3 == null) {
                n1();
                return;
            }
            return;
        }
        yx1 yx1Var2 = this.f1;
        boolean z3 = (yx1Var2 == null || yx1Var2.getVisibility() != 0) && !this.w3 && this.K3 == null && (this.c3 == null || this.O2 != null);
        if (!z2 && z && z3 && !this.o3 && !T0()) {
            n1();
            mx1 mx1Var = this.W;
            if (mx1Var != null) {
                ul.r(mx1Var);
            }
            mx1 mx1Var2 = new mx1(this, (byte) 18);
            this.W = mx1Var2;
            ul.f3(mx1Var2, 200L);
            return;
        }
        this.V3 = true;
        this.U3 = true;
        if (this.W3) {
            this.K7.a(true, z);
            if (z3) {
                az1 az1Var = this.F0;
                if (az1Var != null) {
                    az1Var.requestFocus();
                }
                n1();
            }
        }
    }

    public final void m() {
        nc ncVar = this.x6;
        if (ncVar == null || !ncVar.d) {
            return;
        }
        ncVar.d = false;
        ncVar.d();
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

    /* JADX WARN: Multi-variable type inference failed */
    public final void m1(CharSequence charSequence, mkc mkcVar) {
        if (this.F0 == null) {
            return;
        }
        gw1 gw1Var = this.E3;
        long a = gw1Var != null ? gw1Var.a() : this.F3;
        Object[] objArr = 0;
        byte b = 1;
        boolean z = pc.b(this.R, l()) != null;
        b1 b1Var = new b1(getContext(), this.K4);
        b1Var.G0 = new sx1(this, z, objArr == true ? 1 : 0);
        b1Var.k1(charSequence);
        b1Var.P2 = new mx1(this, (byte) 23);
        b1Var.a2 = new y0(this, mkcVar, (byte) 29);
        b1Var.i1(a, this.O2 != null, new rx1(this, a, b));
        b1Var.show();
    }

    public final void m2() {
        AnimatorSet animatorSet = new AnimatorSet();
        try {
            performHapticFeedback(3, 2);
        } catch (Exception unused) {
        }
        ObjectAnimator ofFloat = ObjectAnimator.ofFloat(this, "lockAnimatedTranslation", this.Y4);
        ofFloat.setStartDelay(100L);
        ofFloat.setDuration(350L);
        ObjectAnimator ofFloat2 = ObjectAnimator.ofFloat(this, "snapAnimationProgress", 1.0f);
        ofFloat2.setInterpolator(n63.h);
        ofFloat2.setDuration(250L);
        boolean z = fma.a;
        SharedPreferences.Editor edit = qh7.e1().edit();
        edit.putInt("lockRecordAudioVideoHint", 3);
        edit.apply();
        animatorSet.playTogether(ofFloat2, ofFloat, ObjectAnimator.ofFloat(this, "slideToCancelProgress", 1.0f).setDuration(200L), ObjectAnimator.ofFloat(this.Z1, "cancelToProgress", 1.0f));
        animatorSet.start();
        N2();
    }

    public final ValueAnimator n(float f) {
        ValueAnimator ofFloat = ValueAnimator.ofFloat(this.y2.a, f);
        ofFloat.addUpdateListener(new xw1(this, (byte) 6));
        return ofFloat;
    }

    public final void n0() {
        RecordCircle recordCircle;
        if (this.u3 || ((recordCircle = this.C2) != null && ChatActivityEnterView.this.j5)) {
            this.u3 = false;
            this.X1 = 0L;
            this.D1 = true;
            try {
                B2(2, true);
                this.D1 = false;
                ul.f3(new mx1(this, (byte) 17), 120L);
            } catch (Throwable th) {
                this.D1 = false;
                throw th;
            }
        }
    }

    public void n1() {
        if ((J0() && A()) || org.telegram.ui.ActionBar.e.hasSheets(this.E3)) {
            return;
        }
        e02 e02Var = this.O3;
        if (e02Var != null) {
            e02Var.Z0();
        }
        az1 az1Var = this.F0;
        if (az1Var == null || ul.G3(az1Var)) {
            return;
        }
        this.F0.clearFocus();
        this.F0.requestFocus();
    }

    public final boolean n2() {
        gw1 gw1Var = this.E3;
        TLRPC.EncryptedChat encryptedChat = gw1Var != null ? gw1Var.h : null;
        return encryptedChat == null || ul.X0(encryptedChat.layer) >= 101;
    }

    public final ValueAnimator o(boolean z) {
        final float alpha = getSendButtonInternal().getAlpha();
        final float f = z ? 1.0f : 0.0f;
        final float scaleX = getSendButtonInternal().getScaleX();
        final float f2 = z ? 1.0f : 0.1f;
        final float scaleY = getSendButtonInternal().getScaleY();
        final float f3 = z ? 1.0f : 0.1f;
        if (z && alpha < 0.25f && (getSendButtonInternal() instanceof h02) && SystemClock.uptimeMillis() > this.H1) {
            h02 h02Var = (h02) getSendButtonInternal();
            h02Var.q0.e(true, 0.0f);
            h02Var.invalidate();
        }
        ValueAnimator ofFloat = ValueAnimator.ofFloat(0.0f, 1.0f);
        ofFloat.addUpdateListener(new ValueAnimator.AnimatorUpdateListener() { // from class: ox1
            @Override // android.animation.ValueAnimator.AnimatorUpdateListener
            public final void onAnimationUpdate(ValueAnimator valueAnimator) {
                int i = ChatActivityEnterView.W7;
                float floatValue = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                ChatActivityEnterView chatActivityEnterView = ChatActivityEnterView.this;
                chatActivityEnterView.getSendButtonInternal().setAlpha(ul.T1(alpha, f, floatValue));
                chatActivityEnterView.getSendButtonInternal().setScaleX(ul.T1(scaleX, f2, floatValue));
                chatActivityEnterView.getSendButtonInternal().setScaleY(ul.T1(scaleY, f3, floatValue));
            }
        });
        return ofFloat;
    }

    public final void o0() {
        az1 az1Var;
        j0();
        ip3 ip3Var = this.j1;
        if (ip3Var != null && ip3Var.p0 && ip3Var.r == 1) {
            ip3Var.w();
        }
        az1 az1Var2 = this.F0;
        if (az1Var2 != null && az1Var2.length() > 0) {
            xx1 xx1Var = this.N4;
            xx1Var.getClass();
            ChatActivityEnterView chatActivityEnterView = xx1Var.b;
            chatActivityEnterView.h = 1.0f;
            chatActivityEnterView.v2();
            float f = this.B0 ? 0.5f : 1.0f;
            xx1 xx1Var2 = this.P4;
            xx1Var2.getClass();
            ChatActivityEnterView chatActivityEnterView2 = xx1Var2.b;
            chatActivityEnterView2.n = f;
            chatActivityEnterView2.v2();
        }
        this.W6 = this.u3 && (az1Var = this.F0) != null && az1Var.length() > 0;
        try {
            n0();
            this.W6 = false;
            ay1 ay1Var = this.R0;
            if (ay1Var != null) {
                ay1Var.invalidate();
            }
        } catch (Throwable th) {
            this.W6 = false;
            throw th;
        }
    }

    public final void o1() {
        if (J0() && A()) {
            return;
        }
        gw1 gw1Var = this.E3;
        if (org.telegram.ui.ActionBar.e.hasSheets(gw1Var)) {
            return;
        }
        h2((ul.D || ul.E || (gw1Var != null && gw1Var.isInBubbleMode()) || this.Y2) ? 0 : 2, 0, true, true);
        e02 e02Var = this.O3;
        if (e02Var != null) {
            e02Var.Z0();
        }
        az1 az1Var = this.F0;
        if (az1Var != null) {
            az1Var.requestFocus();
        }
        ul.G3(this.F0);
        if (this.Y2) {
            this.a3 = true;
            return;
        }
        if (ul.D || this.o3 || ul.E) {
            return;
        }
        if (gw1Var == null || !gw1Var.isInBubbleMode()) {
            this.Z3 = true;
            tz1 tz1Var = this.V0;
            if (tz1Var != null) {
                tz1Var.onTouchEvent(MotionEvent.obtain(SystemClock.uptimeMillis(), SystemClock.uptimeMillis(), 3, 0.0f, 0.0f, 0));
            }
            ky1 ky1Var = this.g4;
            ul.r(ky1Var);
            ul.f3(ky1Var, 100L);
        }
    }

    public final void o2() {
        iy1 iy1Var = this.K0;
        if (iy1Var != null) {
            boolean z = pc.b(this.R, l()) != null;
            nc ncVar = this.x6;
            if (ncVar == null) {
                if (!z) {
                    return;
                }
                ncVar = new nc(iy1Var);
                this.x6 = ncVar;
                iy1Var.h0 = ncVar;
                iy1Var.j0 = this;
            }
            if (ncVar.b != z) {
                ncVar.b = z;
                ncVar.d();
            }
            if (z) {
                B0();
            }
        }
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void onAttachedToWindow() {
        super.onAttachedToWindow();
        L();
    }

    @Override // android.view.View
    public final void onConfigurationChanged(Configuration configuration) {
        super.onConfigurationChanged(configuration);
        py1 py1Var = this.r0;
        if (py1Var != null) {
            py1Var.e = false;
            py1Var.dismiss();
        }
    }

    @Override // android.view.View
    public final void onDraw(Canvas canvas) {
        w0(canvas, true);
    }

    @Override // android.view.ViewGroup
    public boolean onInterceptTouchEvent(MotionEvent motionEvent) {
        View Y;
        if (this.u3) {
            getParent().requestDisallowInterceptTouchEvent(true);
        }
        if (motionEvent.getAction() == 0 && (Y = ul.Y(this, motionEvent.getX(), motionEvent.getY())) != this.M && Y != this.N) {
            L0();
        }
        return super.onInterceptTouchEvent(motionEvent);
    }

    @Override // android.widget.FrameLayout, android.view.ViewGroup, android.view.View
    public void onLayout(boolean z, int i, int i2, int i3, int i4) {
        xy1 xy1Var;
        super.onLayout(z, i, i2, i3, i4);
        if (this.x7 == -1 || (xy1Var = this.n0) == null) {
            return;
        }
        l96 l96Var = (l96) xy1Var.c.getLayoutManager();
        if (l96Var != null) {
            l96Var.g1(this.x7, this.y7);
        }
        this.x7 = -1;
    }

    @Override // android.widget.FrameLayout, android.view.View
    public final void onMeasure(int i, int i2) {
        yx1 yx1Var = this.o2;
        int measuredHeight = yx1Var.getMeasuredHeight();
        hq0 hq0Var = this.m0;
        ImageView imageView = this.S0;
        ay1 ay1Var = this.R0;
        int i3 = 0;
        if (hq0Var == null || hq0Var.getTag() == null) {
            hfa hfaVar = this.q0;
            if (hfaVar == null || hfaVar.getVisibility() != 0) {
                ((ViewGroup.MarginLayoutParams) ay1Var.getLayoutParams()).leftMargin = ul.M(3.0f);
                if (imageView != null) {
                    ((ViewGroup.MarginLayoutParams) imageView.getLayoutParams()).leftMargin = ul.M(3.0f);
                }
                az1 az1Var = this.F0;
                if (az1Var != null) {
                    ((ViewGroup.MarginLayoutParams) az1Var.getLayoutParams()).leftMargin = ul.M(50.0f);
                }
                yq9 yq9Var = this.r2;
                if (yq9Var != null) {
                    ((ViewGroup.MarginLayoutParams) yq9Var.getLayoutParams()).leftMargin = ul.M(50.0f);
                }
            } else {
                int i4 = this.q0.getLayoutParams().width;
                this.q0.measure(View.MeasureSpec.makeMeasureSpec(i4, TLObject.FLAG_30), View.MeasureSpec.makeMeasureSpec(this.q0.getLayoutParams().height, TLObject.FLAG_30));
                ((ViewGroup.MarginLayoutParams) ay1Var.getLayoutParams()).leftMargin = ul.M(7.0f) + i4;
                if (imageView != null) {
                    ((ViewGroup.MarginLayoutParams) imageView.getLayoutParams()).leftMargin = ul.M(7.0f) + i4;
                }
                az1 az1Var2 = this.F0;
                if (az1Var2 != null) {
                    ((ViewGroup.MarginLayoutParams) az1Var2.getLayoutParams()).leftMargin = ul.M(54.0f) + i4;
                }
                yq9 yq9Var2 = this.r2;
                if (yq9Var2 != null) {
                    ((ViewGroup.MarginLayoutParams) yq9Var2.getLayoutParams()).leftMargin = ul.M(54.0f) + i4;
                }
            }
        } else {
            this.m0.measure(i, i2);
            ViewGroup.MarginLayoutParams marginLayoutParams = (ViewGroup.MarginLayoutParams) ay1Var.getLayoutParams();
            int M = ul.M(10.0f);
            hq0 hq0Var2 = this.m0;
            marginLayoutParams.leftMargin = M + (hq0Var2 == null ? 0 : hq0Var2.getMeasuredWidth());
            if (imageView != null) {
                ViewGroup.MarginLayoutParams marginLayoutParams2 = (ViewGroup.MarginLayoutParams) imageView.getLayoutParams();
                int M2 = ul.M(10.0f);
                hq0 hq0Var3 = this.m0;
                marginLayoutParams2.leftMargin = M2 + (hq0Var3 == null ? 0 : hq0Var3.getMeasuredWidth());
            }
            az1 az1Var3 = this.F0;
            if (az1Var3 != null) {
                ViewGroup.MarginLayoutParams marginLayoutParams3 = (ViewGroup.MarginLayoutParams) az1Var3.getLayoutParams();
                int M3 = ul.M(57.0f);
                hq0 hq0Var4 = this.m0;
                marginLayoutParams3.leftMargin = M3 + (hq0Var4 == null ? 0 : hq0Var4.getMeasuredWidth());
            }
            yq9 yq9Var3 = this.r2;
            if (yq9Var3 != null) {
                ViewGroup.MarginLayoutParams marginLayoutParams4 = (ViewGroup.MarginLayoutParams) yq9Var3.getLayoutParams();
                int M4 = ul.M(57.0f);
                hq0 hq0Var5 = this.m0;
                marginLayoutParams4.leftMargin = M4 + (hq0Var5 == null ? 0 : hq0Var5.getMeasuredWidth());
            }
        }
        s2();
        super.onMeasure(i, i2);
        kw1 kw1Var = this.l0;
        if (kw1Var != null) {
            hq0 hq0Var6 = this.m0;
            if (hq0Var6 != null) {
                kw1Var.setMeasuredButtonWidth(hq0Var6.getMeasuredWidth());
            }
            this.l0.getLayoutParams().height = getMeasuredHeight() - ul.M(2.0f);
            measureChild(this.l0, i, i2);
        }
        S();
        T();
        if (measuredHeight <= 0 || yx1Var.getMeasuredHeight() == measuredHeight) {
            return;
        }
        while (i3 < 2) {
            ImageView imageView2 = i3 == 0 ? this.i2 : this.j2;
            imageView2.setTranslationY((imageView2.getTranslationY() + yx1Var.getMeasuredHeight()) - measuredHeight);
            imageView2.animate().translationY(0.0f).setInterpolator(n63.h).setDuration(420L).start();
            i3++;
        }
        uk5 uk5Var = this.N;
        if (uk5Var != null) {
            uk5Var.setTranslationY((uk5Var.getTranslationY() + yx1Var.getMeasuredHeight()) - measuredHeight);
            er8.t(this.N.animate().translationY(0.0f), n63.h, 420L);
        }
    }

    @Override // android.view.View
    public final void onSizeChanged(int i, int i2, int i3, int i4) {
        super.onSizeChanged(i, i2, i3, i4);
        if (i != i3 && this.o4) {
            Y1(0, false);
            this.V0.s(false);
            Z1(false, false, false, true);
        }
        poc pocVar = this.g1;
        if (pocVar != null) {
            ArrayList arrayList = pocVar.w;
            if (pocVar.O.isEmpty()) {
                for (int i5 = 0; i5 < arrayList.size(); i5++) {
                    Bitmap bitmap = (Bitmap) arrayList.get(i5);
                    if (bitmap != null) {
                        bitmap.recycle();
                    }
                }
            }
            arrayList.clear();
            moc mocVar = pocVar.x;
            if (mocVar != null) {
                mocVar.cancel(true);
                pocVar.x = null;
            }
            pocVar.invalidate();
        }
    }

    public final void p() {
        float min;
        g99 g99Var = this.h1;
        if (g99Var == null || g99Var.getAnimatedDrawable() != this.D5) {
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
            float M = ul.M(12.0f);
            this.h1.setPivotX(r5.getWidth() / 2.0f);
            this.h1.setPivotY((r5.getHeight() / 2.0f) + M);
            this.h1.setRotation(f4);
            if (this.i1 != null) {
                double radians = Math.toRadians(f4);
                float M2 = M + ul.M(3.0f);
                wc9 wc9Var = this.i1;
                float sin = ((float) Math.sin(radians)) * M2;
                float cos = (1.0f - ((float) Math.cos(radians))) * M2;
                b3b b3bVar = wc9Var.I0;
                b3bVar.S = sin;
                b3bVar.T = cos;
                wc9Var.invalidate();
            }
        }
    }

    public final void p0() {
        if (!this.k1 || this.N2 || this.u3) {
            return;
        }
        ip3 ip3Var = this.j1;
        if (ip3Var == null || !ip3Var.q()) {
            if ((this.A0 && !this.S7 && hre.a(getContext())) != this.l1) {
                this.q1.run();
            }
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:24:0x0067  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void p1() {
        gw1 gw1Var;
        Editable editable;
        yn9 yn9Var;
        CharSequence[] charSequenceArr;
        ArrayList Y;
        if (this.F0 == null || (gw1Var = this.E3) == null) {
            return;
        }
        qh7.s1(this.R);
        boolean z = j21.a;
        TL_iv.RichMessage richMessage = this.t2;
        if (richMessage != null) {
            yn9Var = new yn9(richMessage);
        } else {
            Editable text = this.F0.getText();
            if (!TextUtils.isEmpty(text) && TextUtils.indexOf((CharSequence) text, '`') >= 0) {
                try {
                    charSequenceArr = new CharSequence[]{new SpannableStringBuilder(text)};
                    Y = yw6.d0(this.R).Y(charSequenceArr, true, true);
                } catch (Exception e) {
                    if4.g(e, true);
                }
                if (Y != null && !Y.isEmpty()) {
                    editable = new SpannableStringBuilder(charSequenceArr[0]);
                    k97.b(editable, Y, false, false, false, false, 0);
                    yn9 yn9Var2 = new yn9(editable);
                    if (editable == text) {
                        int selectionStart = this.F0.getSelectionStart();
                        int selectionEnd = this.F0.getSelectionEnd();
                        if (selectionStart < 0) {
                            selectionStart = this.F0.length();
                        }
                        if (selectionEnd < 0) {
                            selectionEnd = selectionStart;
                        }
                        yn9Var2.c = selectionStart;
                        yn9Var2.d = selectionEnd;
                    }
                    yn9Var2.M = new mx1(this, (byte) 7);
                    yn9Var = yn9Var2;
                }
            }
            editable = text;
            yn9 yn9Var22 = new yn9(editable);
            if (editable == text) {
            }
            yn9Var22.M = new mx1(this, (byte) 7);
            yn9Var = yn9Var22;
        }
        yn9Var.setResourceProvider(this.K4);
        yn9Var.K = gw1Var;
        yn9Var.s = gw1Var.U;
        yn9Var.w = gw1Var.a0;
        yn9Var.L = new mx1(this, (byte) 8);
        gw1Var.presentFragment(yn9Var);
    }

    public final void p2() {
        float f;
        cy1 cy1Var = this.g2;
        if (cy1Var == null) {
            return;
        }
        float f2 = this.E + this.y + this.B7;
        iy1 iy1Var = this.K0;
        if (iy1Var != null) {
            f = iy1Var.getAlpha() * (-f10.d(56.0f, iy1Var.l(), 0));
        } else {
            f = 0.0f;
        }
        cy1Var.setTranslationX(f2 + f);
    }

    @Override // wa4
    public final void q(int i, float f, float f2, xa4 xa4Var) {
        yx1 yx1Var;
        float f3 = 0.0f;
        if (i == 0) {
            bwc bwcVar = this.S1;
            if (bwcVar != null) {
                bwcVar.setVisibleHeight(f);
            }
            if (this.D2 != null) {
                if (this.J1 && this.a6 && (yx1Var = this.f1) != null && yx1Var.getVisibility() == 0) {
                    f3 = -Math.max(0.0f, f - ul.M(44.0f));
                }
                this.c6 = f3;
                this.D2.setTranslationY(f3 + this.d6 + this.P7);
            }
            S();
            T();
        } else if (i == 1) {
            S();
            T();
        } else {
            if (i == 2) {
                rba rbaVar = this.J0;
                rbaVar.setAlpha(f);
                rbaVar.setScaleX(ul.T1(0.5f, 1.0f, f));
                rbaVar.setScaleY(ul.T1(0.5f, 1.0f, f));
                rbaVar.setVisibility(f <= 0.0f ? 4 : 0);
            } else if (i == 3) {
                float T1 = ul.T1(1.0f, 0.79f, f);
                yx1 yx1Var2 = this.p2;
                yx1Var2.setScaleX(T1);
                yx1Var2.setScaleY(ul.T1(1.0f, 0.79f, f));
                float T12 = ul.T1(0.79f, 1.0f, f);
                ImageView imageView = this.q2;
                imageView.setScaleX(T12);
                imageView.setScaleY(ul.T1(0.79f, 1.0f, f));
                imageView.setVisibility(f <= 0.0f ? 8 : 0);
                imageView.setAlpha(f);
                iy1 iy1Var = this.K0;
                if (iy1Var != null) {
                    iy1Var.setSameWidthFactor(f);
                }
            }
        }
        invalidate();
    }

    public final void q0(boolean z, boolean z2) {
        ValueAnimator valueAnimator = this.U6;
        if (valueAnimator != null) {
            valueAnimator.cancel();
            this.U6 = null;
        }
        this.S6 = z;
        RecordCircle recordCircle = this.C2;
        if (recordCircle != null && this.u3 && z) {
            recordCircle.setAmplitude(0.0d);
        }
        if (z2) {
            ValueAnimator ofFloat = ValueAnimator.ofFloat(this.T6, z ? 1.0f : 0.0f);
            this.U6 = ofFloat;
            ofFloat.addUpdateListener(new xw1(this, (byte) 8));
            this.U6.setDuration(220L);
            this.U6.setInterpolator(n63.g);
            this.U6.start();
            return;
        }
        this.T6 = z ? 1.0f : 0.0f;
        l lVar = this.D2;
        if (lVar != null) {
            lVar.invalidate();
        }
        RecordCircle recordCircle2 = this.C2;
        if (recordCircle2 != null) {
            recordCircle2.invalidate();
        }
    }

    public final void q1(CharSequence charSequence, CharSequence charSequence2, String str) {
        gw1 gw1Var;
        if (this.F0 == null || (gw1Var = this.E3) == null) {
            return;
        }
        qh7.s1(this.R);
        boolean z = j21.a;
        yn9 yn9Var = new yn9(str);
        yn9Var.h = charSequence;
        yn9Var.n = charSequence2;
        yn9Var.setResourceProvider(this.K4);
        yn9Var.K = gw1Var;
        yn9Var.s = gw1Var.U;
        yn9Var.w = gw1Var.a0;
        yn9Var.M = new tw1(this, (byte) 18);
        yn9Var.L = new tw1(this, (byte) 19);
        gw1Var.presentFragment(yn9Var);
    }

    public final void q2() {
        p2();
        gwb gwbVar = this.e2;
        if (gwbVar != null) {
            gwbVar.setTranslationX(this.E + this.y + this.B7);
            gwbVar.setAlpha(SystemClock.uptimeMillis() < this.A7 ? 0.0f : this.F * this.G);
            gwbVar.setVisibility(gwbVar.getAlpha() > 0.0f ? 0 : 8);
            cy1 cy1Var = this.g2;
            if (cy1Var != null && this.k6) {
                cy1Var.setAlpha(this.k2 * this.G);
            }
        }
        jy1 jy1Var = this.y2;
        if (jy1Var != null) {
            jy1Var.setTranslationX(jy1Var.a);
        }
    }

    public final boolean r0() {
        ip3 ip3Var;
        az1 az1Var;
        if (this.b7) {
            return true;
        }
        if (!this.l1 || (ip3Var = this.j1) == null || !ip3Var.r() || this.u3) {
            return false;
        }
        return (!this.j1.s() || this.j1.r == 2) && (az1Var = this.F0) != null && az1Var.length() > 0;
    }

    public final void r1() {
        tw1 tw1Var = new tw1(this, (byte) 3);
        if (n7f.b(this.R, this.F3) || qh7.s1(this.R).V3.contains(Long.valueOf(this.F3))) {
            tw1Var.run();
            return;
        }
        xj.n(this.E3, qh7.s1(this.R).X1(Long.valueOf(this.F3)), new qk1(this, tw1Var, (byte) 24), new tw1(this, (byte) 4));
    }

    /* JADX WARN: Code restructure failed: missing block: B:91:0x01b2, code lost:
    
        if (android.text.TextUtils.isEmpty(r15 == null ? "" : ul.o1(r15.getTextToUse())) == false) goto L119;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void r2(boolean z) {
        cy1 cy1Var;
        if (this.L4) {
            gw1 gw1Var = this.E3;
            if (gw1Var != null && !gw1Var.f6) {
                z = false;
            }
            boolean J0 = J0();
            boolean z2 = this.T7 != 1 && this.F3 > 0;
            cy1 cy1Var2 = this.m2;
            boolean z3 = cy1Var2 != null && cy1Var2.getVisibility() == 0;
            if (!J0 && !this.e3 && this.c3 == null) {
                cy1 cy1Var3 = this.m2;
                if (cy1Var3 != null) {
                    cy1Var3.setVisibility(8);
                }
            } else if (this.c3 != null) {
                if (T0() && this.U2 == 1 && this.c3.is_persistent) {
                    cy1 cy1Var4 = this.m2;
                    if (cy1Var4 != null && cy1Var4.getVisibility() != 8) {
                        this.m2.setVisibility(8);
                    }
                } else {
                    W();
                    if (this.m2.getVisibility() != 0) {
                        this.m2.setVisibility(0);
                    }
                    this.J2.a(R.drawable.input_bot2, true);
                    this.m2.setContentDescription(fg6.M0(2131754914, "AccDescrBotKeyboard"));
                }
            } else if (z2) {
                cy1 cy1Var5 = this.m2;
                if (cy1Var5 != null) {
                    cy1Var5.setVisibility(8);
                }
            } else {
                W();
                this.J2.a(R.drawable.input_bot1, true);
                this.m2.setContentDescription(fg6.M0(2131754915, "AccDescrBotCommands"));
                this.m2.setVisibility(0);
            }
            if (z2) {
                X();
            }
            cy1 cy1Var6 = this.m2;
            boolean z4 = (cy1Var6 != null && cy1Var6.getVisibility() == 0) != z3;
            hq0 hq0Var = this.m0;
            byte b = 2;
            if (hq0Var != null) {
                boolean z5 = hq0Var.x;
                hq0Var.setWebView(this.T7 == 3);
                hq0 hq0Var2 = this.m0;
                String M0 = this.T7 == 2 ? fg6.M0(2131752865, null) : this.j0;
                if (M0 == null) {
                    hq0Var2.getClass();
                    M0 = fg6.M0(2131752865, null);
                }
                String str = hq0Var2.n;
                boolean z6 = str == null || !str.equals(M0);
                hq0Var2.n = M0;
                hq0Var2.r = null;
                hq0Var2.requestLayout();
                ul.V3(this.m0, z2, 0.5f, true, z);
                z4 = z4 || z6 || z5 != this.m0.x;
            }
            if (z4 && z) {
                ay1 ay1Var = this.R0;
                Float valueOf = Float.valueOf(ay1Var.getX());
                HashMap hashMap = this.C0;
                hashMap.put(ay1Var, valueOf);
                az1 az1Var = this.F0;
                if (az1Var != null) {
                    hashMap.put(az1Var, Float.valueOf(az1Var.getX()));
                }
                cy1 cy1Var7 = this.m2;
                boolean z7 = cy1Var7 != null && cy1Var7.getVisibility() == 0;
                if (z7 != z3 && (cy1Var = this.m2) != null) {
                    cy1Var.setVisibility(0);
                    if (z7) {
                        this.m2.setAlpha(0.0f);
                        this.m2.setScaleX(0.1f);
                        this.m2.setScaleY(0.1f);
                    } else if (!z7) {
                        this.m2.setAlpha(1.0f);
                        this.m2.setScaleX(1.0f);
                        this.m2.setScaleY(1.0f);
                    }
                    ul.U3(this.m2, z7, 0.1f, true, 1.0f, true, new xw1(this, b));
                }
            }
            cy1 cy1Var8 = this.m2;
            if (cy1Var8 != null && cy1Var8.getVisibility() == 0) {
                az1 az1Var2 = this.F0;
            }
            b = this.k7;
            x2(b);
        }
    }

    public final void s(boolean z) {
        d99 d99Var;
        boolean z2 = (this.d1 || this.i1 == null) ? false : true;
        this.a6 = z2;
        boolean z3 = this.J1;
        uc ucVar = this.W1;
        if (z3 == z2) {
            if (!z2) {
                return;
            }
            if (this.S1 != null) {
                b2(false, false);
                U1(z);
                ul.r(ucVar);
                ul.f3(ucVar, 700L);
                return;
            }
        }
        this.J1 = z2;
        this.i1.setNewStyle(z2);
        FrameLayout.LayoutParams layoutParams = (FrameLayout.LayoutParams) this.i1.getLayoutParams();
        layoutParams.height = ul.M(32.0f);
        layoutParams.gravity = z2 ? 83 : 19;
        layoutParams.bottomMargin = z2 ? ul.M(6.0f) : 0;
        layoutParams.leftMargin = ul.M(z2 ? 45.0f : 44.0f);
        layoutParams.rightMargin = ul.M(z2 ? 5.0f : 4.0f);
        this.i1.setLayoutParams(layoutParams);
        poc pocVar = this.g1;
        if (pocVar != null) {
            FrameLayout.LayoutParams layoutParams2 = (FrameLayout.LayoutParams) pocVar.getLayoutParams();
            layoutParams2.leftMargin = ul.M(z2 ? 45.0f : 56.0f);
            layoutParams2.rightMargin = ul.M(z2 ? 5.0f : 8.0f);
            this.g1.setLayoutParams(layoutParams2);
        }
        g99 g99Var = this.h1;
        if (g99Var != null) {
            FrameLayout.LayoutParams layoutParams3 = (FrameLayout.LayoutParams) g99Var.getLayoutParams();
            layoutParams3.gravity = z2 ? 83 : 51;
            this.h1.setLayoutParams(layoutParams3);
            if (z2) {
                if (this.D5 == null) {
                    d99 d99Var2 = new d99(R.raw.chat_audio_record_delete_outline, ul.M(28.0f), ul.M(28.0f), false, null);
                    this.D5 = d99Var2;
                    d99Var2.F(true);
                }
                d99Var = this.D5;
            } else {
                d99Var = this.E5;
            }
            if (d99Var != null && this.h1.getAnimatedDrawable() != d99Var) {
                this.h1.setAnimation(d99Var);
                d99Var.p0 = d99Var != this.D5;
                C2();
                this.h1.setProgress(0.0f);
            }
        }
        this.f1.setClipChildren(!z2);
        FrameLayout.LayoutParams layoutParams4 = (FrameLayout.LayoutParams) this.f1.getLayoutParams();
        layoutParams4.height = z2 ? -2 : ul.M(44.0f);
        this.f1.setLayoutParams(layoutParams4);
        this.f1.setMinimumHeight(z2 ? ul.M(44.0f) : 0);
        if (!z2) {
            U1(false);
            this.i1.setNewStyleDelegate(null);
            bwc bwcVar = this.S1;
            if (bwcVar != null) {
                this.f1.removeView(bwcVar);
                this.S1 = null;
                return;
            }
            return;
        }
        this.i1.setNewStyleDelegate(new my1(this));
        if (this.S1 == null) {
            bwc bwcVar2 = new bwc(getContext(), this.K4, new ny1(this));
            this.S1 = bwcVar2;
            this.f1.addView(bwcVar2, n0f.d(-1, -2.0f, 80, 48.0f, 0.0f, 0.0f, 0.0f));
        }
        b2(false, false);
        U1(z);
        ul.r(ucVar);
        ul.f3(ucVar, 700L);
    }

    public final void s0() {
        float f;
        tb2 F0;
        if (this.D2 != null) {
            if (k0() && this.u3) {
                RectF rectF = this.G4;
                if (!rectF.isEmpty() && this.D2.getHeight() > 0 && (F0 = F0()) != null) {
                    this.D2.getLocationInWindow(this.Q7);
                    F0.getLocationInWindow(this.R7);
                    f = Math.min(0.0f, (((F0.getInputBubbleTop() + r3[1]) - ul.M(8.0f)) - ul.M(18.0f)) - (rectF.centerY() + (((r4[1] - this.D2.getTranslationY()) + this.c6) + this.d6)));
                    if (Math.abs(f - this.P7) < 0.5f || (f == 0.0f && this.P7 != 0.0f)) {
                        this.P7 = f;
                        this.D2.setTranslationY(this.c6 + this.d6 + f);
                    }
                    return;
                }
            }
            f = 0.0f;
            if (Math.abs(f - this.P7) < 0.5f) {
            }
            this.P7 = f;
            this.D2.setTranslationY(this.c6 + this.d6 + f);
        }
    }

    public final boolean s1() {
        return this.W0 != null;
    }

    public final void s2() {
        int d;
        l96 l96Var;
        int K0;
        View m;
        xy1 xy1Var = this.n0;
        if (xy1Var != null) {
            int childCount = xy1Var.c.getChildCount();
            int i = 0;
            for (int i2 = 0; i2 < childCount; i2++) {
                View childAt = this.n0.c.getChildAt(i2);
                if (i2 < 4) {
                    i += childAt.getMeasuredHeight();
                }
            }
            kua kuaVar = this.b2;
            if (i > 0) {
                d = f10.d(childCount > 4 ? 12.0f : 0.0f, (kuaVar.getMeasuredHeight() - i) - ul.M(8.0f), 0);
            } else {
                d = this.o0.c.size() > 4 ? f10.d(162.8f, kuaVar.getMeasuredHeight(), 0) : f10.d((Math.max(1, Math.min(4, this.o0.c.size())) * 36) + 8, kuaVar.getMeasuredHeight(), 0);
            }
            if (this.n0.c.getPaddingTop() != d) {
                this.n0.c.setTopGlowOffset(d);
                if (this.x7 == -1 && this.n0.getVisibility() == 0 && this.n0.c.getLayoutManager() != null && (K0 = (l96Var = (l96) this.n0.c.getLayoutManager()).K0()) >= 0 && (m = l96Var.m(K0)) != null) {
                    this.x7 = K0;
                    this.y7 = m.getTop() - this.n0.c.getPaddingTop();
                }
                this.n0.c.setPadding(0, d, 0, ul.M(8.0f));
            }
        }
    }

    public void setAdjustPanLayoutHelper(jb jbVar) {
        this.V = jbVar;
    }

    public void setAnimatedTop(int i) {
        this.I2 = i;
    }

    public void setBotInfo(qm6 qm6Var) {
        H1(qm6Var, true);
    }

    public void setBotWebViewButtonOffsetX(float f) {
        this.R0.setTranslationX(f);
        if (this.F0 != null) {
            this.H = f;
            z2();
        }
        this.g2.setTranslationX(this.E + this.y + f);
        this.c1.setTranslationX(f);
        cy1 cy1Var = this.m2;
        if (cy1Var != null) {
            cy1Var.setTranslationX(f);
        }
    }

    public void setButtons(k97 k97Var) {
        J1(k97Var, true, true);
    }

    public void setCaption(String str) {
        az1 az1Var = this.F0;
        if (az1Var != null) {
            az1Var.setCaption(str);
            Q(true);
        }
    }

    public void setChatInfo(TLRPC.ChatFull chatFull) {
        this.S2 = chatFull;
        tz1 tz1Var = this.V0;
        if (tz1Var != null) {
            tz1Var.setChatInfo(chatFull);
        }
        i02 i02Var = this.G0;
        if (i02Var != null) {
            i02Var.b = chatFull != null && chatFull.boosts_unrestrict > 0;
            i02Var.invalidate();
        }
        if (se2.i0(chatFull)) {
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

    public void setDelegate(e02 e02Var) {
        this.O3 = e02Var;
    }

    public void setEditingBusinessLink(TL_account.TL_businessChatLink tL_businessChatLink) {
        String str;
        this.Q2 = tL_businessChatLink;
        w2(false);
        if (this.Q2 != null) {
            Z(true);
            this.u2.setOnClickListener(new ww1(this, (byte) 8));
            this.u2.setContentDescription(fg6.M0(2131751312, null));
            this.u2.setVisibility(0);
            this.u2.setScaleX(0.1f);
            this.u2.setScaleY(0.1f);
            this.u2.setAlpha(0.0f);
            this.u2.animate().alpha(1.0f).scaleX(1.0f).scaleY(1.0f).setDuration(150L).setInterpolator(n63.f).start();
            this.d0 = qh7.s1(this.S.a).t1();
            az1 az1Var = this.F0;
            TextPaint paint = az1Var != null ? az1Var.getPaint() : null;
            if (paint == null) {
                paint = new TextPaint();
                paint.setTextSize(ul.M(18.0f));
            }
            Paint.FontMetricsInt fontMetricsInt = paint.getFontMetricsInt();
            ArrayList<TLRPC.MessageEntity> arrayList = this.Q2.entities;
            if (arrayList == null || (str = tL_businessChatLink.message) == null) {
                String str2 = tL_businessChatLink.message;
                if (str2 != null) {
                    setFieldText(str2);
                }
            } else {
                setFieldText(r(fontMetricsInt, str, arrayList));
            }
            this.R2 = C();
            F1(false, false, false);
            getSendButtonInternal().setVisibility(8);
            setSlowModeButtonVisible(false);
            this.Q0.setVisibility(8);
            this.a1.setVisibility(8);
            gwb gwbVar = this.e2;
            if (gwbVar != null) {
                gwbVar.setVisibility(8);
            }
            cy1 cy1Var = this.g2;
            if (cy1Var != null) {
                this.k2 = 0.0f;
                cy1Var.setAlpha(0.0f);
                cy1Var.setScaleX(0.5f);
                cy1Var.setScaleY(0.5f);
            }
            this.p2.setVisibility(8);
            jy1 jy1Var = this.y2;
            if (jy1Var != null) {
                jy1Var.setVisibility(8);
            }
        }
    }

    public void setEffectId(long j) {
        this.n7 = j;
        iy1 iy1Var = this.K0;
        if (iy1Var != null) {
            iy1Var.setEffect(j);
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
            tw1 tw1Var = new tw1(this, (byte) 26);
            this.H2 = tw1Var;
            ul.f3(tw1Var, 600L);
            return;
        }
        az1 az1Var = this.F0;
        if (az1Var == null || !az1Var.isFocused()) {
            return;
        }
        if (!this.o3 || this.Y2) {
            this.F0.clearFocus();
        }
    }

    @Override // pmb
    public void setFieldText(CharSequence charSequence) {
        P1(charSequence, false);
    }

    public void setInAppInsetsController(fbd fbdVar) {
        this.H7 = fbdVar;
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
            onLongClickListener = new px1(this, (byte) 0);
        }
        this.K0.setOnLongClickListener(onLongClickListener);
    }

    public void setOverrideHint(CharSequence charSequence) {
        V1(charSequence, false);
    }

    public void setOverrideKeyboardAnimation(boolean z) {
        this.w = z;
    }

    public void setRichDraftPreview(TL_iv.RichMessage richMessage) {
        if (this.r2 == null) {
            return;
        }
        qh7.s1(this.R);
        boolean z = j21.a;
        this.t2 = richMessage;
        D2();
    }

    public void setRoundVideoUiFrameClockActive(boolean z) {
        if (this.Y1 != z) {
            this.Y1 = z;
            k02 k02Var = this.Z0;
            if (k02Var != null) {
                k02Var.setExternalFrameClock(z);
            }
            g02 g02Var = this.a2;
            if (g02Var != null) {
                g02Var.f = z;
                System.currentTimeMillis();
                g02Var.h = -1L;
                g02Var.invalidate();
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
        az1 az1Var = this.F0;
        if (az1Var == null) {
            return;
        }
        az1Var.setSelection(i, az1Var.length());
    }

    public void setSideButtonsForAttach(b12 b12Var) {
        gwb gwbVar;
        b12 b12Var2 = this.I7;
        if (b12Var2 != b12Var) {
            if (b12Var2 != null) {
                b12Var2.e(0, false, true);
            }
            this.I7 = b12Var;
            cy1 cy1Var = this.g2;
            if (cy1Var == null || (gwbVar = this.e2) == null || gwbVar.getVisibility() == 0) {
                return;
            }
            boolean z = b12Var != null && R0();
            boolean z2 = (b12Var == null || z) ? false : true;
            if (b12Var != null) {
                b12Var.e(0, z && !L2(), true);
            }
            ViewPropertyAnimator viewPropertyAnimator = this.f2;
            if (viewPropertyAnimator != null) {
                viewPropertyAnimator.cancel();
            }
            ViewPropertyAnimator animate = cy1Var.animate();
            float f = z2 ? 1.0f : 0.0f;
            this.k2 = f;
            ViewPropertyAnimator duration = animate.alpha(f).scaleX(z2 ? 1.0f : 0.5f).scaleY(z2 ? 1.0f : 0.5f).setInterpolator(n63.h).setDuration(320L);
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
        if (measuredWidth > ul.M(140.0f)) {
            measuredWidth = ul.M(140.0f);
        }
        this.k5 = (int) ((1.0f - this.X4) * (-measuredWidth));
        long uptimeMillis = SystemClock.uptimeMillis();
        long j = this.I5;
        long j2 = uptimeMillis - j;
        if (j != 0 && j2 <= 120) {
            if (j2 > 0) {
                float f2 = this.K5;
                this.K5 = xg4.A(1.0f, (float) Math.exp((-j2) / 20.0f), (((this.k5 - this.J5) * 1000.0f) / j2) - f2, f2);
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
        I2();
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
        az1 az1Var = this.F0;
        if (az1Var != null) {
            az1Var.setEnabled(z);
        }
    }

    public void setVoiceDraft(tw6 tw6Var) {
        File file;
        String str;
        if (tw6Var != null) {
            boolean z = tw6Var.g;
            this.P = z;
            l lVar = this.D2;
            if (lVar != null) {
                lVar.E.f(1, z, true);
            }
            e02 e02Var = this.O3;
            TL_stories.StoryItem K0 = e02Var != null ? e02Var.K0() : null;
            MediaController z2 = MediaController.z();
            int i = this.R;
            long j = this.F3;
            k97 k97Var = this.I3;
            k97 threadMessage = getThreadMessage();
            gca gcaVar = null;
            int i2 = this.v3;
            gw1 gw1Var = this.E3;
            if (gw1Var != null) {
                gcaVar = gw1Var.X6();
            }
            long sendMonoForumPeerId = getSendMonoForumPeerId();
            wb7 sendMessageSuggestionParams = getSendMessageSuggestionParams();
            ar3 ar3Var = z2.N1;
            if (z2.I1) {
                x30 x30Var = z2.G1;
                if (x30Var != null && x30Var.b() && z2.g1 != null && (file = z2.k1) != null && (str = tw6Var.a) != null && str.equals(file.getAbsolutePath())) {
                    z2.h1 = i2;
                    z2.r1 = k97Var;
                    z2.s1 = threadMessage;
                    z2.t1 = K0;
                    z2.u1 = gcaVar;
                    z2.p1 = sendMonoForumPeerId;
                    z2.q1 = sendMessageSuggestionParams;
                    yt7.f(z2.i1).k(yt7.q2, new Object[0]);
                    yt7.f(z2.i1).k(yt7.t2, Integer.valueOf(z2.h1), z2.g1, z2.k1.getAbsolutePath(), Boolean.TRUE, Float.valueOf(tw6Var.h), Float.valueOf(tw6Var.i));
                    return;
                }
                if (!z2.a0()) {
                    return;
                }
            }
            z2.y0 = false;
            z2.b0(true);
            ar3Var.a(z2.M1);
            ar3Var.b(new vr6(z2, i2, tw6Var, i, j, sendMonoForumPeerId, sendMessageSuggestionParams, threadMessage, k97Var, K0));
        }
    }

    public final void t(float f) {
        float i = Utilities.i((f - 0.1f) / 0.9f, 1.0f, 0.0f);
        this.n = S2(0.12f, 0.6f, f) * (this.B0 ? 0.5f : 1.0f);
        float i2 = Utilities.i(i, 1.0f, 0.0f) - 1.0f;
        this.h = ul.T1(0.55f, 1.0f, f10.x(i2, 1.1f, i2, (2.1f * i2 * i2 * i2) + 1.0f));
        v2();
        this.R0.setRotation((1.0f - n63.h.getInterpolation(i)) * (-20.0f));
    }

    public final boolean t0() {
        if (!DictationAsr.M() || this.E3 == null || this.F0 == null) {
            return false;
        }
        if ((this.T2 && this.d1) || !this.z0 || this.l1) {
            return false;
        }
        return (jbf.a() && qh7.e1().getBoolean("design_voice_live_field", true)) ? false : true;
    }

    public boolean t1() {
        return true;
    }

    public final void t2(boolean z) {
        if (this.T7 != 1 && this.F3 > 0) {
            X();
        }
        hq0 hq0Var = this.m0;
        if (hq0Var != null) {
            hq0Var.setWebView(J0());
        }
        r2(z);
    }

    public final void u(tea teaVar) {
        e02 e02Var = this.O3;
        if (e02Var != null) {
            teaVar.H = e02Var.K0();
            teaVar.J = this.O3.D();
        }
    }

    public final boolean u0(TL_keyboard.KeyboardButtonProto keyboardButtonProto, k97 k97Var, k97 k97Var2, jr1 jr1Var) {
        gw1 gw1Var;
        int i;
        int i2 = 0;
        if (keyboardButtonProto != null && k97Var2 != null && ((gw1Var = this.E3) == null || gw1Var.g4 != 5)) {
            TL_keyboard.TL_inlineButtonTypeCopy tL_inlineButtonTypeCopy = (TL_keyboard.TL_inlineButtonTypeCopy) vob.a(keyboardButtonProto, TL_keyboard.TL_inlineButtonTypeCopy.class);
            TL_keyboard.TL_inlineButtonTypeUserProfile tL_inlineButtonTypeUserProfile = (TL_keyboard.TL_inlineButtonTypeUserProfile) vob.a(keyboardButtonProto, TL_keyboard.TL_inlineButtonTypeUserProfile.class);
            TL_keyboard.TL_buttonTypeRequestPeer tL_buttonTypeRequestPeer = (TL_keyboard.TL_buttonTypeRequestPeer) vob.a(keyboardButtonProto, TL_keyboard.TL_buttonTypeRequestPeer.class);
            TL_keyboard.TL_inlineButtonTypeSwitchInline tL_inlineButtonTypeSwitchInline = (TL_keyboard.TL_inlineButtonTypeSwitchInline) vob.a(keyboardButtonProto, TL_keyboard.TL_inlineButtonTypeSwitchInline.class);
            TL_keyboard.TL_inlineButtonTypeUrl tL_inlineButtonTypeUrl = (TL_keyboard.TL_inlineButtonTypeUrl) vob.a(keyboardButtonProto, TL_keyboard.TL_inlineButtonTypeUrl.class);
            if (tL_inlineButtonTypeCopy != null) {
                ul.g(tL_inlineButtonTypeCopy.copy_text);
                h41.b0(gw1Var).i(fg6.a0(null, null, 2131750842, tL_inlineButtonTypeCopy.copy_text)).k(true);
                return true;
            }
            if (keyboardButtonProto instanceof TL_keyboard.TL_keyboardButton) {
                TL_keyboard.TL_keyboardButton tL_keyboardButton = (TL_keyboard.TL_keyboardButton) keyboardButtonProto;
                if (tL_keyboardButton.type instanceof TL_keyboard.TL_buttonTypeDefault) {
                    tea b = tea.b(tL_keyboardButton.text, this.F3, k97Var, getThreadMessage(), null, false, null, null, null, true, 0, 0, null, false);
                    b.K = gw1Var != null ? gw1Var.X6() : null;
                    b.O = this.n7;
                    this.n7 = 0L;
                    this.K0.setEffect(0L);
                    vea.B(this.R).q0(b);
                    return true;
                }
            }
            Activity activity = this.D3;
            if (tL_inlineButtonTypeUrl != null) {
                if (q11.A(tL_inlineButtonTypeUrl.url)) {
                    q11.s(activity, Uri.parse(tL_inlineButtonTypeUrl.url), true, true, jr1Var);
                    return true;
                }
                xj.o0(this.E3, tL_inlineButtonTypeUrl.url, false, true, true, false, jr1Var, null, this.K4);
                return true;
            }
            if (vob.c(keyboardButtonProto, TL_keyboard.TL_buttonTypeRequestPhone.class)) {
                gw1Var.Tb(2, k97Var2);
                return true;
            }
            if (!vob.c(keyboardButtonProto, TL_keyboard.TL_buttonTypeRequestPoll.class)) {
                if (vob.b(keyboardButtonProto)) {
                    TLRPC.Message message = k97Var2.k;
                    long j = message.via_bot_id;
                    if (j == 0) {
                        j = message.from_id.user_id;
                    }
                    long j2 = j;
                    rz1 rz1Var = new rz1(this, k97Var2, j2, keyboardButtonProto, k97Var, qh7.s1(this.R).X1(Long.valueOf(j)));
                    if (n7f.b(this.R, j2) || qh7.s1(this.R).V3.contains(Long.valueOf(j2))) {
                        rz1Var.run();
                        return true;
                    }
                    xj.n(gw1Var, qh7.s1(this.R).X1(Long.valueOf(this.F3)), new pg2((Object) this, (Object) rz1Var, j2, (byte) 16), null);
                    return true;
                }
                if (vob.c(keyboardButtonProto, TL_keyboard.TL_buttonTypeRequestGeoLocation.class)) {
                    AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(activity);
                    String M0 = fg6.M0(2131745096, "ShareYouLocationTitle");
                    wd wdVar = alertDialog$Builder.a;
                    wdVar.S = M0;
                    wdVar.U = fg6.M0(2131745098, "ShareYouLocationInfo");
                    alertDialog$Builder.j(fg6.M0(2131747506, "OK"), new we((Object) this, (Object) k97Var2, (Object) keyboardButtonProto, (byte) 17));
                    alertDialog$Builder.g(fg6.M0(2131752563, "Cancel"), null);
                    gw1Var.showDialog(wdVar);
                    return true;
                }
                if (vob.c(keyboardButtonProto, TL_keyboard.TL_inlineButtonTypeCallback.class) || vob.c(keyboardButtonProto, TL_keyboard.TL_inlineButtonTypeGame.class) || vob.c(keyboardButtonProto, TL_keyboard.TL_inlineButtonTypeBuy.class) || vob.c(keyboardButtonProto, TL_keyboard.TL_inlineButtonTypeUrlAuth.class)) {
                    vea.B(this.R).m0(true, k97Var2, keyboardButtonProto, null, null, gw1Var);
                    return true;
                }
                if (tL_inlineButtonTypeSwitchInline != null) {
                    if (!gw1Var.Ua(tL_inlineButtonTypeSwitchInline)) {
                        if (!tL_inlineButtonTypeSwitchInline.same_peer) {
                            Bundle j3 = xg4.j(1, "onlySelect", "dialogsType", true);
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
                            xl3 xl3Var = new xl3(j3);
                            xl3Var.E2 = new we((Object) this, (Object) k97Var2, (Object) tL_inlineButtonTypeSwitchInline, (byte) 18);
                            gw1Var.presentFragment(xl3Var);
                            return true;
                        }
                        TLRPC.Message message2 = k97Var2.k;
                        long j4 = message2.from_id.user_id;
                        long j5 = message2.via_bot_id;
                        if (j5 != 0) {
                            j4 = j5;
                        }
                        TLRPC.User X1 = qh7.s1(this.S.a).X1(Long.valueOf(j4));
                        if (X1 != null) {
                            setFieldText("@" + ijc.p(X1) + " " + tL_inlineButtonTypeSwitchInline.query);
                            return true;
                        }
                    }
                } else if (tL_inlineButtonTypeUserProfile != null) {
                    if (qh7.s1(this.R).X1(Long.valueOf(tL_inlineButtonTypeUserProfile.user_id)) != null) {
                        Bundle bundle = new Bundle();
                        bundle.putLong("user_id", tL_inlineButtonTypeUserProfile.user_id);
                        gw1Var.presentFragment(new ProfileActivity(bundle, null));
                        return true;
                    }
                } else if (tL_buttonTypeRequestPeer != null) {
                    TLRPC.RequestPeerType requestPeerType = tL_buttonTypeRequestPeer.peer_type;
                    if (requestPeerType == null || k97Var2.k == null) {
                        if4.d("button.peer_type is null");
                    } else {
                        if (!(requestPeerType instanceof TLRPC.TL_requestPeerTypeCreateBot)) {
                            if ((requestPeerType instanceof TLRPC.TL_requestPeerTypeUser) && (i = tL_buttonTypeRequestPeer.max_quantity) > 1) {
                                TLRPC.TL_requestPeerTypeUser tL_requestPeerTypeUser = (TLRPC.TL_requestPeerTypeUser) requestPeerType;
                                Boolean bool = tL_requestPeerTypeUser.bot;
                                Boolean bool2 = tL_requestPeerTypeUser.premium;
                                vw1 vw1Var = new vw1(this, k97Var2, tL_buttonTypeRequestPeer);
                                in7 in7Var = in7.l2;
                                org.telegram.ui.ActionBar.e Q = LaunchActivity.Q();
                                if (Q == null || in7.l2 != null) {
                                    return false;
                                }
                                in7 in7Var2 = new in7(Q, i, bool, bool2, vw1Var);
                                in7Var2.show();
                                in7.l2 = in7Var2;
                                return false;
                            }
                            Bundle j6 = xg4.j(15, "onlySelect", "dialogsType", true);
                            TLRPC.Message message3 = k97Var2.k;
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
                                if4.g(e, true);
                            }
                            xl3 xl3Var2 = new xl3(j6);
                            xl3Var2.E2 = new vw1(this, k97Var2, tL_buttonTypeRequestPeer);
                            gw1Var.presentFragment(xl3Var2);
                            return false;
                        }
                        TLRPC.User i3 = getParentFragment() != null ? getParentFragment().i() : qh7.s1(this.R).X1(Long.valueOf(this.F3));
                        if (i3 != null) {
                            u23.e(getContext(), this.R, i3, (TLRPC.TL_requestPeerTypeCreateBot) tL_buttonTypeRequestPeer.peer_type, false, new ov0(this, k97Var2, tL_buttonTypeRequestPeer, i3), this.K4, null);
                            return false;
                        }
                    }
                }
                return true;
            }
            TL_keyboard.TL_buttonTypeRequestPoll tL_buttonTypeRequestPoll = (TL_keyboard.TL_buttonTypeRequestPoll) vob.a(keyboardButtonProto, TL_keyboard.TL_buttonTypeRequestPoll.class);
            Boolean valueOf = (tL_buttonTypeRequestPoll.flags & 1) != 0 ? Boolean.valueOf(tL_buttonTypeRequestPoll.quiz) : null;
            gw1Var.ma();
            j51 j51Var = gw1Var.Y1;
            if (j51Var != null) {
                j51Var.b2 = false;
                j51Var.B2.setVisibility(8);
                j51Var.f1(false, valueOf);
                return false;
            }
        }
        return false;
    }

    public final boolean u1() {
        if (this.j7 == 0) {
            return false;
        }
        if (SystemClock.uptimeMillis() < this.j7) {
            return true;
        }
        this.j7 = 0L;
        return false;
    }

    public final void u2() {
        az1 az1Var = this.F0;
        boolean z = false;
        c2((az1Var == null || az1Var.getLineCount() <= 2 || this.F0.getText() == null || TextUtils.isEmpty(this.F0.getText().toString().trim())) ? false : true);
        az1 az1Var2 = this.F0;
        if (az1Var2 != null && az1Var2.getLineCount() > 2 && this.F0.getText() != null && !TextUtils.isEmpty(this.F0.getText().toString().trim())) {
            z = true;
        }
        j2(z);
    }

    @Override // kvb
    public final void updateColors() {
        TextPaint textPaint;
        nvb nvbVar = this.K4;
        try {
            az1 az1Var = this.F0;
            if (az1Var != null) {
                qwb.l(az1Var, 34, svb.Me, nvbVar);
                qwb.v(this.F0, svb.Ne, nvbVar);
                qwb.y(this.F0, svb.mg, nvbVar);
            }
            Paint paint = this.F2;
            if (paint != null) {
                paint.setColor(I0(svb.Sf));
            }
            i02 i02Var = this.G0;
            if (i02Var != null) {
                ((tta) i02Var.c).setTextColor(I0(svb.Ll));
                i02Var.invalidate();
            }
            AnimatedArrowDrawable animatedArrowDrawable = this.u4;
            if (animatedArrowDrawable != null) {
                animatedArrowDrawable.a.setColor(I0(svb.Ll));
                animatedArrowDrawable.invalidateSelf();
            }
            iy1 iy1Var = this.K0;
            if (iy1Var != null && this.L0 != 0 && iy1Var.getBackground() != null) {
                int I0 = I0((this.H0 != Integer.MAX_VALUE || Y0()) ? svb.Pe : svb.Ll);
                if (I0 != this.L0) {
                    this.L0 = I0;
                    svb.H1(iy1Var.getBackground(), Color.argb(24, Color.red(I0), Color.green(I0), Color.blue(I0)), true);
                }
            }
        } catch (Exception e) {
            if4.g(e, true);
        }
        L();
        ip3 ip3Var = this.j1;
        if (ip3Var != null) {
            ip3Var.P();
        }
        C2();
        RecordCircle recordCircle = this.C2;
        if (recordCircle != null) {
            recordCircle.j();
        }
        g02 g02Var = this.a2;
        if (g02Var != null) {
            g02Var.f();
        }
        SlideTextView slideTextView = this.Z1;
        if (slideTextView != null) {
            slideTextView.b();
        }
        k02 k02Var = this.Z0;
        if (k02Var != null && (textPaint = k02Var.G) != null) {
            textPaint.setColor(k02Var.J.I0(svb.G6));
        }
        poc pocVar = this.g1;
        if (pocVar != null) {
            pocVar.e.setColor(svb.x0(null, svb.a7, false));
            pocVar.M = 0;
            noc nocVar = pocVar.Q;
            if (nocVar != null) {
                nocVar.b();
            }
        }
        NumberTextView numberTextView = this.c0;
        if (numberTextView != null && this.F0 != null) {
            if (this.e0 - this.d0 < 0) {
                numberTextView.setTextColor(I0(svb.p7));
            } else {
                numberTextView.setTextColor(I0(svb.y6));
            }
        }
        I0(svb.Tf);
        xy1 xy1Var = this.n0;
        if (xy1Var != null) {
            xy1Var.d.setColor(svb.x0(null, svb.xj, false));
            lm0 lm0Var = xy1Var.r;
            if (lm0Var != null) {
                lm0Var.updateColors();
            }
            xy1Var.invalidate();
        }
        qz1 qz1Var = this.w2;
        if (qz1Var != null) {
            qz1Var.d();
        }
        int I02 = this.b1 ? I0(svb.Ll) : -1;
        gy1 gy1Var = this.c1;
        if (gy1Var != null && (!this.t7 || I02 != this.r7)) {
            this.t7 = true;
            this.r7 = I02;
            gy1Var.setColorFilter(new PorterDuffColorFilter(I02, PorterDuff.Mode.SRC_IN));
        }
        int I03 = I0(svb.i6);
        if (this.u7 && I03 == this.s7) {
            return;
        }
        this.u7 = true;
        this.s7 = I03;
        ay1 ay1Var = this.R0;
        if (ay1Var != null) {
            ay1Var.setBackground(svb.f0(I03, 1, -1));
        }
        ImageView imageView = this.S0;
        if (imageView != null) {
            float M = ul.M(19.0f);
            int M2 = ul.M(1.0f);
            int M3 = ul.M(3.0f);
            imageView.setBackground(svb.W(M, I03, M2, M3, M2, M3));
        }
    }

    public final void v(float f) {
        this.U1 = f;
        wc9 wc9Var = this.i1;
        if (wc9Var != null) {
            wc9Var.setNewContentAlpha(1.0f);
            this.i1.setAlpha(Math.max(0.0f, 1.0f - (1.8f * f)));
            float T1 = ul.T1(1.0f, 0.94f, f);
            this.i1.setPivotX(ul.M(17.0f));
            this.i1.setPivotY(r4.getHeight() / 2.0f);
            this.i1.setScaleX(T1);
            this.i1.setScaleY(T1);
            this.i1.setTranslationX((-ul.M(20.0f)) * f);
            this.i1.setVisibility(f >= 1.0f ? 4 : 0);
        }
        bwc bwcVar = this.S1;
        if (bwcVar != null) {
            bwcVar.setModeProgress(f);
            this.S1.setVisibility(f <= 0.0f ? 8 : 0);
        }
    }

    public final void v0() {
        o97 o97Var;
        wb7 b;
        TLRPC.Chat chat;
        int i;
        wb7 b2;
        k97 k97Var = this.O2;
        if (k97Var != null) {
            boolean q5 = k97Var.q5();
            gw1 gw1Var = this.E3;
            if (q5 && !se2.z(this.R, 24, k97.B0(this.O2.k))) {
                if (gw1Var == null || (b2 = gw1Var.y5) == null) {
                    b2 = wb7.b(this.O2.k.suggested_post);
                }
                if (!x4b.R(this.R, b2.a)) {
                    if (gw1Var != null) {
                        gw1Var.xc(b2);
                        return;
                    }
                    return;
                }
            }
            if (this.d0 - this.e0 < 0) {
                NumberTextView numberTextView = this.c0;
                if (numberTextView != null) {
                    ul.C3(3.5f, numberTextView, null);
                    try {
                        this.c0.performHapticFeedback(3, 2);
                    } catch (Exception unused) {
                    }
                }
                if (qh7.s1(this.R).N3() || qh7.s1(this.R).n4.s1.f() <= this.e0) {
                    return;
                }
                e2();
                return;
            }
            byte b3 = 0;
            if (this.G2 != 0) {
                Y1(0, true);
                this.V0.s(false);
                if (this.o4) {
                    Z1(false, true, false, true);
                    this.a4 = true;
                    ul.f3(new tw1(this, b3), 200L);
                }
            }
            az1 az1Var = this.F0;
            CharSequence textToUse = az1Var == null ? "" : az1Var.getTextToUse();
            k97 k97Var2 = this.O2;
            if (k97Var2 == null || k97Var2.D != 19) {
                textToUse = ul.o1(textToUse);
            }
            CharSequence[] charSequenceArr = {textToUse};
            if (TextUtils.isEmpty(charSequenceArr[0])) {
                TLRPC.MessageMedia messageMedia = this.O2.k.media;
                if ((messageMedia instanceof TLRPC.TL_messageMediaWebPage) || (messageMedia instanceof TLRPC.TL_messageMediaEmpty) || messageMedia == null) {
                    ul.C3(-3.0f, this.F0, null);
                    by0.E.a();
                    return;
                }
            }
            ArrayList Y = yw6.d0(this.R).Y(charSequenceArr, n2(), true);
            if (!TextUtils.equals(charSequenceArr[0], this.O2.v) || ((Y != null && !Y.isEmpty()) || !this.O2.k.entities.isEmpty() || (this.O2.k.media instanceof TLRPC.TL_messageMediaWebPage))) {
                k97 k97Var3 = this.O2;
                k97Var3.y1 = charSequenceArr[0];
                k97Var3.z1 = Y;
                k97Var3.A1 = this.N3;
                if (gw1Var != null && (chat = gw1Var.e) != null && (((i = k97Var3.D) == 0 || i == 19) && !se2.m(chat))) {
                    k97 k97Var4 = this.O2;
                    k97Var4.A1 = false;
                    TLRPC.Message message = k97Var4.k;
                    message.flags &= -513;
                    message.media = null;
                } else if (gw1Var == null || (o97Var = gw1Var.x5) == null) {
                    k97 k97Var5 = this.O2;
                    k97Var5.A1 = false;
                    int i2 = k97Var5.D;
                    if (i2 == 0 || i2 == 19) {
                        TLRPC.Message message2 = k97Var5.k;
                        message2.flags |= 512;
                        message2.media = new TLRPC.TL_messageMediaEmpty();
                    }
                } else {
                    if (gw1Var.Y5 instanceof TLRPC.TL_webPagePending) {
                        k97 k97Var6 = this.O2;
                        k97Var6.A1 = false;
                        int i3 = k97Var6.D;
                        if (i3 == 0 || i3 == 19) {
                            k97Var6.k.media = new TLRPC.TL_messageMediaEmpty();
                            this.O2.k.flags |= 512;
                        }
                    } else {
                        TLRPC.WebPage webPage = o97Var.v;
                        k97 k97Var7 = this.O2;
                        if (webPage != null) {
                            k97Var7.A1 = false;
                            TLRPC.Message message3 = k97Var7.k;
                            message3.flags |= 512;
                            message3.media = new TLRPC.TL_messageMediaWebPage();
                            this.O2.k.media.webpage = gw1Var.x5.v;
                        } else {
                            k97Var7.A1 = false;
                            int i4 = k97Var7.D;
                            if (i4 == 0 || i4 == 19) {
                                TLRPC.Message message4 = k97Var7.k;
                                message4.flags |= 512;
                                message4.media = new TLRPC.TL_messageMediaEmpty();
                            }
                        }
                    }
                    TLRPC.Message message5 = this.O2.k;
                    o97 o97Var2 = gw1Var.x5;
                    message5.invert_media = o97Var2.r;
                    if (o97Var2.o) {
                        TLRPC.MessageMedia messageMedia2 = message5.media;
                        if (messageMedia2 instanceof TLRPC.TL_messageMediaWebPage) {
                            boolean z = o97Var2.q;
                            messageMedia2.force_small_media = z;
                            messageMedia2.force_large_media = !z;
                        }
                    }
                }
                if (this.O2.q5()) {
                    tea a = tea.a(k97.B0(this.O2.k), this.O2.y1.toString());
                    if (gw1Var == null || (b = gw1Var.y5) == null) {
                        b = wb7.b(this.O2.k.suggested_post);
                    }
                    a.T = b;
                    a.R = ai3.n(this.O2.k.saved_peer_id);
                    a.G = this.O2.u2();
                    k97 k97Var8 = this.O2;
                    a.r = k97Var8;
                    a.D = k97Var8;
                    boolean z2 = k97Var8.F0() instanceof TLRPC.TL_document;
                    k97 k97Var9 = this.O2;
                    if (z2) {
                        a.g = (TLRPC.TL_document) k97Var9.F0();
                        a.b = a.a;
                        a.a = null;
                    } else {
                        TLRPC.MessageMedia messageMedia3 = k97Var9.k.media;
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
                    vea.B(this.R).q0(a);
                } else {
                    vea B = vea.B(this.R);
                    k97 k97Var10 = this.O2;
                    B.s(k97Var10, null, null, null, null, null, null, null, false, k97Var10.u2(), null);
                }
            }
            M1(null, null, false);
        }
    }

    public final void v1(uk5 uk5Var) {
        float f;
        iy1 iy1Var = this.K0;
        if (iy1Var == null || getWidth() == 0) {
            return;
        }
        az1 az1Var = this.F0;
        Editable text = az1Var != null ? az1Var.getText() : null;
        if (text == null || TextUtils.isEmpty(text.toString().trim())) {
            if (uk5Var.W) {
                uk5Var.f(true);
                return;
            }
            return;
        }
        getLocationInWindow(this.H6);
        boolean z = iy1Var.getParent() instanceof View;
        int[] iArr = this.I6;
        if (z) {
            ((View) iy1Var.getParent()).getLocationInWindow(iArr);
            iArr[0] = iy1Var.getLeft() + iArr[0];
            iArr[1] = iy1Var.getTop() + iArr[1];
        } else {
            iy1Var.getLocationInWindow(iArr);
        }
        float width = iy1Var.getWidth() / 2.0f;
        RectF rectF = this.J6;
        iy1Var.d(rectF);
        if (rectF.width() > 0.0f) {
            float f2 = rectF.top;
            float centerX = rectF.centerX();
            f = f2;
            width = centerX;
        } else {
            f = 0.0f;
        }
        RectF rectF2 = iy1Var.y0;
        if (rectF2 != null && rectF2.width() > 0.0f && Math.abs(rectF2.width() - rectF2.height()) < 1.0f) {
            width = rectF2.centerX();
        }
        float f3 = (iArr[0] - r1[0]) + width;
        float M = ((iArr[1] - r1[1]) + f) - ul.M(5.0f);
        int max = Math.max(0, Math.min(ul.M(8.0f), (int) Math.floor((getWidth() - f3) - ul.M(28.0f))));
        if (uk5Var.getPaddingRight() != max) {
            uk5Var.setPadding(ul.M(8.0f), 0, max, 0);
        }
        uk5Var.p(1.0f, -((getWidth() - max) - f3));
        float M2 = M - ul.M(200.0f);
        if (Math.abs(uk5Var.getTranslationY() - M2) > 0.5f) {
            uk5Var.setTranslationY(M2);
        }
    }

    public final void v2() {
        float f = (1.0f - this.A1) * this.y1;
        float T1 = f > 0.0f ? ul.T1(1.0f, 0.6f, f) : 1.0f;
        float f2 = this.r * this.h * T1;
        ay1 ay1Var = this.R0;
        ay1Var.setScaleX(f2);
        ay1Var.setScaleY(this.r * this.h * T1);
        ay1Var.setAlpha((1.0f - f) * this.s * this.n);
    }

    public boolean w() {
        return false;
    }

    public final void w0(Canvas canvas, boolean z) {
        if (this.i6) {
            int A = (int) xg4.A(1.0f, this.m6, svb.i3.getIntrinsicHeight(), this.I2);
            View view = this.v2;
            if (view != null && view.getVisibility() == 0) {
                A = (int) (((1.0f - getTopViewEnterProgress()) * this.v2.getLayoutParams().height) + A);
            }
            int intrinsicHeight = svb.i3.getIntrinsicHeight() + A;
            if (z) {
                svb.i3.setAlpha((int) (this.m6 * 255.0f));
                svb.i3.setBounds(0, A, getMeasuredWidth(), intrinsicHeight);
                svb.i3.draw(canvas);
            }
            int I0 = I0(svb.Je);
            Paint paint = this.l6;
            paint.setColor(I0);
            canvas.drawRect(0.0f, intrinsicHeight, getWidth(), getHeight(), paint);
        }
    }

    public final void w1() {
        gwb gwbVar = this.e2;
        if (gwbVar != null) {
            boolean z = this.F < 0.05f || gwbVar.getVisibility() != 0 || gwbVar.getAlpha() < 0.05f;
            if (z && this.F >= 0.05f) {
                this.F = 0.0f;
                q2();
            }
            if (z && this.y > ul.M(8.0f)) {
                this.y = ul.M(8.0f);
                q2();
            }
            if (z) {
                gwbVar.setPivotX(gwbVar.getWidth());
                gwbVar.setPivotY(gwbVar.getHeight() / 2.0f);
                gwbVar.setScaleX(0.88f);
                gwbVar.setScaleY(0.88f);
            }
        }
    }

    public final void w2(boolean z) {
        boolean z2;
        boolean z3;
        String str;
        TLRPC.TL_forumTopic tL_forumTopic;
        String str2;
        k97 k97Var;
        TLRPC.ReplyMarkup replyMarkup;
        TLRPC.ReplyMarkup replyMarkup2;
        az1 az1Var = this.F0;
        if (az1Var != null) {
            CharSequence charSequence = this.e;
            boolean z4 = false;
            if (charSequence != null) {
                az1Var.s(charSequence, z);
                az1 az1Var2 = this.F0;
                String str3 = this.f;
                xv3 xv3Var = az1Var2.v0;
                if (xv3Var != null) {
                    if (!fg6.a0 && z) {
                        z4 = true;
                    }
                    xv3Var.t(str3, z4, true);
                    return;
                }
                return;
            }
            if (!this.A0 && !S0()) {
                SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder(" d ".concat(fg6.M0(2131746896, "PlainTextRestrictedHint")));
                spannableStringBuilder.setSpan(new ro2(R.drawable.msg_mini_lock3, 0), 1, 2, 0);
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
            H2();
            gw1 gw1Var = this.E3;
            boolean z5 = gw1Var != null && gw1Var.g4 == 8 && gw1Var.i4;
            long M1 = gw1Var != null ? gw1Var.getMessagesController().M1(gw1Var.a()) : 0L;
            if (M1 > 0) {
                M1 *= getMessagesCount();
            }
            int i2 = gw1Var != null ? gw1Var.g4 : -1;
            if (i2 == 9) {
                this.F0.setHintText(fg6.M0(2131742395, null));
                return;
            }
            if (i2 == 5) {
                if ("hello".equalsIgnoreCase(gw1Var.f4)) {
                    this.F0.setHintText(fg6.M0(2131752741, null));
                    return;
                }
                boolean equalsIgnoreCase = "away".equalsIgnoreCase(gw1Var.f4);
                az1 az1Var3 = this.F0;
                if (equalsIgnoreCase) {
                    az1Var3.setHintText(fg6.M0(2131752810, null));
                    return;
                } else {
                    az1Var3.setHintText(fg6.M0(2131752646, null));
                    return;
                }
            }
            ro2[] ro2VarArr = this.i7;
            if (z5) {
                this.F0.setHintText(M1 > 0 ? c7b.T0(fg6.a0(null, null, 2131743998, fg6.E((int) M1, ','), ro2VarArr)) : fg6.a0(null, null, 2131743999, new Object[0]));
                ro2 ro2Var = ro2VarArr[0];
                if (ro2Var != null) {
                    ro2Var.H = 0.9f;
                    return;
                }
                return;
            }
            if (this.Q2 != null) {
                this.F0.setHintText(fg6.M0(2131752680, null));
                return;
            }
            k97 k97Var2 = this.I3;
            if (k97Var2 != null && (replyMarkup2 = k97Var2.k.reply_markup) != null && !TextUtils.isEmpty(replyMarkup2.placeholder)) {
                this.F0.s(this.I3.k.reply_markup.placeholder, z);
                return;
            }
            if (this.O2 != null) {
                this.F0.setHintText(this.P2 ? fg6.M0(2131752535, null) : fg6.M0(2131743525, null));
                return;
            }
            if (M1 > 0) {
                this.F0.setHintText(c7b.Z0(false, fg6.a0(null, null, 2131743523, fg6.E((int) M1, ',')), ro2VarArr));
                ro2 ro2Var2 = ro2VarArr[0];
                if (ro2Var2 != null) {
                    ro2Var2.H = 0.9f;
                    return;
                }
                return;
            }
            if (this.Y0 && (k97Var = this.b3) != null && (replyMarkup = k97Var.k.reply_markup) != null && !TextUtils.isEmpty(replyMarkup.placeholder)) {
                this.F0.s(this.b3.k.reply_markup.placeholder, z);
                return;
            }
            if (gw1Var != null && gw1Var.U7()) {
                k97 k97Var3 = this.J3;
                if (k97Var3 != null && (tL_forumTopic = k97Var3.j1) != null && (str2 = tL_forumTopic.title) != null) {
                    this.F0.s(fg6.a0(null, null, 2131743522, str2), z);
                    return;
                }
                TLRPC.TL_forumTopic f = qh7.s1(this.R).j4.f(gw1Var.e.id, 1L);
                if (f == null || (str = f.title) == null) {
                    this.F0.s(fg6.M0(2131743525, null), z);
                    return;
                } else {
                    this.F0.s(fg6.a0(null, null, 2131743522, str), z);
                    return;
                }
            }
            if (ai3.y(this.F3)) {
                TLRPC.Chat M0 = qh7.s1(this.S.a).M0(Long.valueOf(-this.F3));
                TLRPC.ChatFull N0 = qh7.s1(this.S.a).N0(-this.F3);
                z3 = se2.V(M0);
                z2 = !z3 && se2.M(M0, N0, false) == (-this.F3);
            } else {
                z2 = false;
                z3 = false;
            }
            if (z2) {
                this.F0.setHintText(fg6.M0(2131745311, "SendAnonymously"));
                return;
            }
            TLRPC.User X1 = qh7.s1(this.S.a).X1(Long.valueOf(this.F3));
            if (X1 != null && X1.bot_forum_view && !X1.bot_forum_can_manage_topics && gw1Var != null && !gw1Var.x4) {
                this.F0.setHintText(fg6.M0(2131745306, null));
                return;
            }
            if (gw1Var != null && gw1Var.j8() && !gw1Var.x4) {
                boolean z6 = gw1Var.m4 != null && gw1Var.v4;
                az1 az1Var4 = this.F0;
                if (z6) {
                    az1Var4.setHintText(fg6.M0(2131751963, null));
                    return;
                } else {
                    az1Var4.setHintText(fg6.M0(2131745936, "Reply"));
                    return;
                }
            }
            if (!z3) {
                this.F0.setHintText(fg6.M0(2131743525, null));
                return;
            }
            boolean z7 = this.V2;
            az1 az1Var5 = this.F0;
            if (z7) {
                az1Var5.s(fg6.M0(2131752250, "ChannelSilentBroadcast"), z);
            } else {
                az1Var5.s(fg6.M0(2131752414, "ChannelBroadcast"), z);
            }
        }
    }

    public final void x() {
        if (this.V0.getParent() == null) {
            fbd fbdVar = this.H7;
            ViewGroup viewGroup = this.c2;
            tz1 tz1Var = this.V0;
            if (fbdVar == null) {
                viewGroup.addView(tz1Var);
            } else {
                viewGroup.addView(tz1Var, n0f.c(-1.0f, -1));
            }
        }
    }

    public final boolean x0(Canvas canvas, ekc ekcVar) {
        float f;
        float f2;
        float f3;
        float f4;
        float d = this.F7.d(this.F0.canScrollVertically(-1));
        float d2 = this.G7.d(this.F0.canScrollVertically(1));
        if (d <= 0.0f && d2 <= 0.0f) {
            return ((Boolean) ekcVar.run()).booleanValue();
        }
        canvas.saveLayerAlpha(0.0f, 0.0f, this.F0.getX() + this.F0.getMeasuredWidth() + ul.M(5.0f), this.F0.getY() + this.F0.getMeasuredHeight() + ul.M(2.0f), yt7.d4, 31);
        boolean booleanValue = ((Boolean) ekcVar.run()).booleanValue();
        canvas.save();
        LinearGradient linearGradient = this.D7;
        Paint paint = this.C7;
        Matrix matrix = this.E7;
        if (d > 0.0f) {
            RectF rectF = ul.P;
            f3 = 255.0f;
            f4 = 16.0f;
            f = 0.0f;
            f2 = 5.0f;
            rectF.set(this.F0.getX() - ul.M(5.0f), (this.F0.getY() + this.I2) - 1.0f, this.F0.getX() + this.F0.getMeasuredWidth() + ul.M(5.0f), this.F0.getY() + this.I2 + ul.M(13.0f));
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
            RectF rectF2 = ul.P;
            rectF2.set(this.F0.getX() - ul.M(f2), (this.F0.getY() + this.F0.getMeasuredHeight()) - ul.M(15.0f), this.F0.getX() + this.F0.getMeasuredWidth() + ul.M(f2), this.F0.getY() + this.F0.getMeasuredHeight() + ul.M(2.0f) + 1.0f);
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

    public final void x1(int i, int i2, CharSequence charSequence, boolean z) {
        if (this.F0 == null) {
            return;
        }
        try {
            SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder(this.F0.getText());
            spannableStringBuilder.replace(i, i2 + i, charSequence);
            if (z) {
                yx3.m(spannableStringBuilder, this.F0.getPaint().getFontMetricsInt(), false, null, 0);
            }
            this.F0.setText(spannableStringBuilder);
            this.F0.setSelection(i + charSequence.length());
        } catch (Exception e) {
            if4.g(e, true);
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final void x2(int i) {
        ImageView imageView;
        jy1 jy1Var;
        int M;
        jy1 jy1Var2;
        cy1 cy1Var;
        ip3 ip3Var;
        int M2;
        a aVar;
        this.k7 = i;
        if (this.F0 != null) {
            k97 k97Var = this.O2;
            if (k97Var == null || k97Var.q5()) {
                FrameLayout.LayoutParams layoutParams = (FrameLayout.LayoutParams) this.F0.getLayoutParams();
                int i2 = layoutParams.rightMargin;
                boolean z = this.k6;
                iy1 iy1Var = this.K0;
                if (z && this.S7) {
                    layoutParams.rightMargin = Math.max(0, iy1Var.l() - ul.M(44.0f)) + ul.M(this.m5 ? 50.0f : 2.0f);
                } else if ((i == 1 || i == 2) && !(this.l1 && (ip3Var = this.j1) != null && ip3Var.r())) {
                    cy1 cy1Var2 = this.m2;
                    if (cy1Var2 == null || cy1Var2.getVisibility() != 0 || (jy1Var2 = this.y2) == null || jy1Var2.getVisibility() != 0 || (cy1Var = this.g2) == null || cy1Var.getVisibility() != 0) {
                        cy1 cy1Var3 = this.m2;
                        if ((cy1Var3 == null || cy1Var3.getVisibility() != 0) && (((imageView = this.x2) == null || imageView.getVisibility() != 0) && ((jy1Var = this.y2) == null || jy1Var.getTag() == null))) {
                            M = ul.M(50.0f);
                            layoutParams.rightMargin = M;
                        } else {
                            M = ul.M(98.0f);
                            layoutParams.rightMargin = M;
                        }
                    } else {
                        M = ul.M(146.0f);
                        layoutParams.rightMargin = M;
                    }
                    if (this.m5) {
                        layoutParams.rightMargin = ul.M(48.0f) + M;
                    }
                } else {
                    jy1 jy1Var3 = this.y2;
                    if (jy1Var3 == null || jy1Var3.getTag() == null) {
                        layoutParams.rightMargin = ul.M(2.0f);
                    } else {
                        layoutParams.rightMargin = ul.M(50.0f);
                    }
                }
                if (k0() && this.u3) {
                    az1 az1Var = this.F0;
                    View view = az1Var == null ? null : (View) az1Var.getParent();
                    if (view == null || view.getWidth() == 0 || (aVar = this.a1) == null || aVar.getWidth() == 0) {
                        M2 = ul.M(28.0f);
                    } else {
                        yx1 yx1Var = this.p2;
                        if (yx1Var != null && yx1Var.getWidth() > 0 && view.getParent() == yx1Var.getParent() && aVar.getParent() == yx1Var) {
                            M2 = Math.max(ul.M(2.0f), Math.round((view.getWidth() + view.getLeft()) - ((((aVar.getWidth() / 2.0f) + (aVar.getLeft() + yx1Var.getLeft())) - ul.O(41.0f)) - ul.M(8.0f))));
                        } else if (view.isAttachedToWindow() && aVar.isAttachedToWindow()) {
                            view.getLocationInWindow(new int[2]);
                            aVar.getLocationInWindow(new int[2]);
                            M2 = Math.max(ul.M(2.0f), Math.round((view.getWidth() + r2[0]) - ((((aVar.getWidth() / 2.0f) + (r3[0] - aVar.getTranslationX())) - ul.O(41.0f)) - ul.M(8.0f))));
                        } else {
                            M2 = ul.M(28.0f);
                        }
                    }
                    layoutParams.rightMargin = M2;
                }
                layoutParams.rightMargin = Math.max(layoutParams.rightMargin, Math.max(0, iy1Var.l() - ul.M(44.0f)));
                iy1 iy1Var2 = this.u2;
                if (iy1Var2 != null && iy1Var2.getVisibility() == 0) {
                    layoutParams.rightMargin = Math.max(layoutParams.rightMargin, Math.max(0, this.u2.l() - ul.M(44.0f)));
                }
                if (i2 != layoutParams.rightMargin) {
                    this.F0.setLayoutParams(layoutParams);
                }
                yx1 yx1Var2 = this.f1;
                if (yx1Var2 != null) {
                    FrameLayout.LayoutParams layoutParams2 = (FrameLayout.LayoutParams) yx1Var2.getLayoutParams();
                    layoutParams2.rightMargin = this.O2 == null ? f10.d(44.0f, iy1Var.l(), 0) : 0;
                    this.f1.setLayoutParams(layoutParams2);
                }
            }
        }
    }

    public final boolean y(boolean z) {
        return SystemClock.uptimeMillis() < this.A7 || z || this.Q3 != null || W0() || L2();
    }

    /* JADX WARN: Removed duplicated region for block: B:41:0x01f9  */
    /* JADX WARN: Removed duplicated region for block: B:43:0x0238  */
    /* JADX WARN: Removed duplicated region for block: B:46:0x023b  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void y0(FrameLayout frameLayout, Canvas canvas, float f, float f2, float f3, float f4) {
        lm0 lm0Var;
        wc9 wc9Var = this.i1;
        float trimProgress = (wc9Var == null || !this.J1) ? 0.0f : wc9Var.getTrimProgress();
        if (trimProgress <= 0.0f || this.i1.getVisibility() != 0) {
            return;
        }
        wc9 wc9Var2 = this.i1;
        if (wc9Var2.S0 == null && f4 > f3) {
            wc9Var2.getLocationInWindow(this.u5);
            float trimHandleX = this.i1.getTrimHandleX() + r10[0];
            float O = ul.O(6.0f);
            float O2 = ul.O(11.0f);
            float trimWindowTop = ((this.i1.getTrimWindowTop() + r10[1]) - ul.O(4.0f)) - O;
            svc svcVar = this.r1;
            lm0 lm0Var2 = null;
            kvc kvcVar = svcVar != null ? svcVar.L : null;
            float fieldBottomInWindow = kvcVar != null ? kvcVar.getFieldBottomInWindow() : Float.NaN;
            if (!Float.isNaN(fieldBottomInWindow) && trimWindowTop < ul.O(2.0f) + fieldBottomInWindow && trimWindowTop > fieldBottomInWindow - ul.O(40.0f)) {
                trimWindowTop = Math.min(ul.O(2.0f) + fieldBottomInWindow, (trimWindowTop + O) - ul.O(2.0f));
            }
            String trimBubbleText = this.i1.getTrimBubbleText();
            float M = ul.M(13.0f);
            TextPaint textPaint = this.o5;
            textPaint.setTextSize(M);
            textPaint.setTypeface(ul.p1("fonts/rmedium.ttf"));
            textPaint.setColor(-1);
            float measureText = textPaint.measureText(trimBubbleText);
            float O3 = ul.O(23.0f) + measureText;
            float O4 = ul.O(29.0f);
            float max = Math.max(ul.M(8.0f), Math.min((ul.q.x - ul.M(8.0f)) - O3, trimHandleX - (O3 / 2.0f)));
            RectF rectF = this.t5;
            rectF.set(max, trimWindowTop - O4, max + O3, trimWindowTop);
            float i = Utilities.i(trimHandleX, rectF.right - ul.M(16.0f), rectF.left + ul.M(16.0f));
            this.r5.rewind();
            float f5 = O4 / 2.0f;
            this.r5.addRoundRect(rectF, f5, f5, Path.Direction.CW);
            this.s5.rewind();
            float f6 = i - O2;
            this.s5.moveTo(f6, trimWindowTop - ul.O(2.0f));
            this.s5.lineTo(f6, trimWindowTop);
            float f7 = trimWindowTop + O;
            float f8 = trimWindowTop;
            this.s5.cubicTo(i - ul.O(6.5f), f8, i - ul.O(3.2f), f7, i, f7);
            Path path = this.s5;
            float O5 = ul.O(3.2f) + i;
            float O6 = ul.O(6.5f) + i;
            float f9 = i + O2;
            path.cubicTo(O5, f7, O6, f8, f9, f8);
            this.s5.lineTo(f9, f8 - ul.O(2.0f));
            this.s5.close();
            this.r5.op(this.s5, Path.Op.UNION);
            canvas.save();
            canvas.translate(-f, -f2);
            canvas.clipRect(-100000.0f, f3, 100000.0f, f4);
            float T1 = ul.T1(0.8f, 1.0f, trimProgress);
            canvas.scale(T1, T1, i, f7);
            canvas.translate(0.0f, (1.0f - trimProgress) * ul.M(6.0f));
            nm0 nm0Var = this.K1;
            if (nm0Var != null) {
                boolean z = frameLayout != this;
                lm0Var2 = z ? this.w5 : this.x5;
                if (lm0Var2 == null) {
                    lm0Var = nm0Var.c(frameLayout, this.y5, false);
                    lm0Var.s(0.0f);
                    lm0Var.Z = 0.0f;
                    if (z) {
                        this.w5 = lm0Var;
                    } else {
                        this.x5 = lm0Var;
                    }
                    if (lm0Var != null) {
                        canvas.save();
                        canvas.clipPath(this.r5);
                        canvas.translate(f, f2);
                        lm0Var.setBounds((int) Math.floor(rectF.left - f), (int) Math.floor(rectF.top - f2), (int) Math.ceil(rectF.right - f), (int) Math.ceil(f7 - f2));
                        lm0Var.setAlpha((int) (trimProgress * 255.0f));
                        lm0Var.draw(canvas);
                        canvas.restore();
                    }
                    int r1 = svb.r1((lm0Var == null ? 0.5f : 0.6f) * trimProgress, -16777216);
                    Paint paint = this.p5;
                    paint.setColor(r1);
                    canvas.drawPath(this.r5, paint);
                    Paint.Style style = Paint.Style.STROKE;
                    Paint paint2 = this.q5;
                    paint2.setStyle(style);
                    paint2.setStrokeWidth(ul.O(0.66f));
                    paint2.setColor(svb.r1(0.16f * trimProgress, -1));
                    canvas.drawPath(this.r5, paint2);
                    textPaint.setAlpha((int) (trimProgress * 255.0f));
                    canvas.drawText(trimBubbleText, rectF.centerX() - (measureText / 2.0f), rectF.centerY() - ((textPaint.ascent() + textPaint.descent()) / 2.0f), textPaint);
                    canvas.restore();
                }
            }
            lm0Var = lm0Var2;
            if (lm0Var != null) {
            }
            int r12 = svb.r1((lm0Var == null ? 0.5f : 0.6f) * trimProgress, -16777216);
            Paint paint3 = this.p5;
            paint3.setColor(r12);
            canvas.drawPath(this.r5, paint3);
            Paint.Style style2 = Paint.Style.STROKE;
            Paint paint22 = this.q5;
            paint22.setStyle(style2);
            paint22.setStrokeWidth(ul.O(0.66f));
            paint22.setColor(svb.r1(0.16f * trimProgress, -1));
            canvas.drawPath(this.r5, paint22);
            textPaint.setAlpha((int) (trimProgress * 255.0f));
            canvas.drawText(trimBubbleText, rectF.centerX() - (measureText / 2.0f), rectF.centerY() - ((textPaint.ascent() + textPaint.descent()) / 2.0f), textPaint);
            canvas.restore();
        }
    }

    public final void y1() {
        Z1(false, true, false, true);
        h2(0, 0, false, true);
        if (getEditField() != null && !TextUtils.isEmpty(getEditField().getText())) {
            getEditField().setText("");
        }
        this.u3 = false;
        gy1 gy1Var = this.c1;
        if (gy1Var != null) {
            gy1Var.setVisibility(0);
        }
        this.Z2 = true;
        X0();
        F();
        P0();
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
    
        if (qh7.s1(r14.R).a4.getBoolean("show_gift_for_" + r14.E3.a(), true) == false) goto L33;
     */
    /* JADX WARN: Code restructure failed: missing block: B:57:0x00db, code lost:
    
        if (qh7.s1(r14.R).a4.getBoolean(java.util.Calendar.getInstance().get(1) + "show_gift_for_" + r14.E3.a(), true) == false) goto L37;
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
    public final void y2(boolean z) {
        boolean z2;
        nvb nvbVar;
        uk5 uk5Var;
        TLRPC.UserFull userFull = getParentFragment() == null ? null : getParentFragment().t8;
        TLRPC.UserFull Y1 = qh7.s1(this.R).Y1(uic.h(this.R).e());
        TLRPC.User i = getParentFragment() == null ? null : getParentFragment().i();
        byte b = 1;
        if (!qh7.s1(this.R).O3() && getParentFragment() != null && i != null) {
            boolean z3 = j21.a;
            if ((!ijc.D(i) || (Y1 != null && Y1.display_gifts_button)) && !ijc.v(i) && !qh7.K2(i) && userFull != null) {
                if (!i.premium && qh7.s1(this.R).n4.N0.f && qh7.s1(this.R).n4.M0.f) {
                }
                if (tk0.e(userFull.birthday)) {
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
                gw1 gw1Var = this.E3;
                if (gw1Var != null && gw1Var.g4 == 0) {
                    z2 = true;
                    if (!z2 && (uk5Var = this.M) != null) {
                        uk5Var.f(true);
                    }
                    if (z2 && this.z2 == null) {
                        return;
                    }
                    nvbVar = this.K4;
                    if (this.z2 == null && this.E3 != null) {
                        cy1 cy1Var = new cy1(this, getContext(), b);
                        this.z2 = cy1Var;
                        cy1Var.setImageResource(R.drawable.msg_input_gift);
                        qwb.s(this.z2, svb.Ll, nvbVar, PorterDuff.Mode.MULTIPLY);
                        this.z2.setVisibility(8);
                        this.z2.setContentDescription(fg6.M0(2131749462, null));
                        this.z2.setScaleType(ImageView.ScaleType.CENTER);
                        cy1 cy1Var2 = this.z2;
                        int i2 = svb.i6;
                        qwb.R(cy1Var2, svb.f0(I0(i2), 1, -1), null, qwb.M(i2), nvbVar);
                        this.e2.addView(this.z2, 0, n0f.e(44, 44, 21));
                        this.z2.setOnClickListener(new ww1(this, (byte) 21));
                    }
                    ul.U3(this.z2, z2, 1.0f, true, 1.0f, z, new xw1(this, (byte) 7));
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
            uk5Var.f(true);
        }
        if (z2) {
        }
        nvbVar = this.K4;
        if (this.z2 == null) {
            cy1 cy1Var3 = new cy1(this, getContext(), b);
            this.z2 = cy1Var3;
            cy1Var3.setImageResource(R.drawable.msg_input_gift);
            qwb.s(this.z2, svb.Ll, nvbVar, PorterDuff.Mode.MULTIPLY);
            this.z2.setVisibility(8);
            this.z2.setContentDescription(fg6.M0(2131749462, null));
            this.z2.setScaleType(ImageView.ScaleType.CENTER);
            cy1 cy1Var22 = this.z2;
            int i22 = svb.i6;
            qwb.R(cy1Var22, svb.f0(I0(i22), 1, -1), null, qwb.M(i22), nvbVar);
            this.e2.addView(this.z2, 0, n0f.e(44, 44, 21));
            this.z2.setOnClickListener(new ww1(this, (byte) 21));
        }
        ul.U3(this.z2, z2, 1.0f, true, 1.0f, z, new xw1(this, (byte) 7));
        if (z2) {
        }
    }

    public final AnimatorSet z() {
        AnimatorSet animatorSet = new AnimatorSet();
        gwb gwbVar = this.e2;
        animatorSet.playTogether(ObjectAnimator.ofFloat(gwbVar, (Property<gwb, Float>) View.SCALE_X, 1.0f), ObjectAnimator.ofFloat(gwbVar, (Property<gwb, Float>) View.SCALE_Y, 1.0f));
        return animatorSet;
    }

    public final void z0(boolean z) {
        cy1 cy1Var = this.g2;
        if (cy1Var != null) {
            cy1Var.invalidate();
        }
        gwb gwbVar = this.e2;
        if (gwbVar == null || this.N2 || this.u3 || L2() || this.Q3 != null) {
            return;
        }
        az1 az1Var = this.F0;
        if (az1Var == null || az1Var.length() <= 0) {
            this.A7 = 0L;
            if (z) {
                this.F = 0.0f;
                q2();
            }
            w1();
            this.y = 0.0f;
            this.B7 = ul.M(8.0f);
            q2();
            ValueAnimator ofFloat = ValueAnimator.ofFloat(ul.M(8.0f), 0.0f);
            ofFloat.addUpdateListener(new xw1(this, (byte) 12));
            AnimatorSet animatorSet = new AnimatorSet();
            animatorSet.playTogether(ObjectAnimator.ofFloat(gwbVar, this.O4, 1.0f), ofFloat, z());
            if (cy1Var != null) {
                ViewPropertyAnimator viewPropertyAnimator = this.f2;
                if (viewPropertyAnimator != null) {
                    viewPropertyAnimator.cancel();
                    this.f2 = null;
                }
                if (z || cy1Var.getAlpha() < 0.05f) {
                    this.k2 = 0.0f;
                    cy1Var.setAlpha(0.0f);
                    cy1Var.setScaleX(0.88f);
                    cy1Var.setScaleY(0.88f);
                }
                this.k2 = 1.0f;
                animatorSet.playTogether(ObjectAnimator.ofFloat(cy1Var, (Property<cy1, Float>) View.ALPHA, 1.0f), ObjectAnimator.ofFloat(cy1Var, (Property<cy1, Float>) View.SCALE_X, 1.0f), ObjectAnimator.ofFloat(cy1Var, (Property<cy1, Float>) View.SCALE_Y, 1.0f));
            }
            animatorSet.setDuration(220L);
            animatorSet.setInterpolator(n63.h);
            animatorSet.start();
        }
    }

    public final void z1() {
        if (this.J1 || this.S1 != null) {
            ul.r(this.W1);
            ValueAnimator valueAnimator = this.V1;
            if (valueAnimator != null) {
                valueAnimator.cancel();
                this.V1 = null;
            }
            bwc bwcVar = this.S1;
            if (bwcVar != null) {
                if (bwcVar.c.hasFocus()) {
                    ul.v1(this.S1.c);
                    this.S1.c.clearFocus();
                }
                this.S1.setCollapsing(true);
            }
            this.T1 = false;
            this.a6 = false;
            U1(false);
            v(0.0f);
            wc9 wc9Var = this.i1;
            if (wc9Var != null) {
                wc9Var.setVisibility(8);
            }
            g99 g99Var = this.h1;
            if (g99Var != null) {
                g99Var.setVisibility(0);
            }
            l lVar = this.D2;
            if (lVar != null) {
                this.c6 = 0.0f;
                lVar.setTranslationY(this.d6 + this.P7);
            }
            iy1 iy1Var = this.K0;
            if (iy1Var != null) {
                ul.r(this.b6);
                iy1Var.setIconDimmed(false);
            }
        }
    }

    public final void z2() {
        az1 az1Var = this.F0;
        if (az1Var != null) {
            az1Var.setTranslationX(this.I + this.H);
        }
    }

    @Override // pmb
    public fw3 getEditField() {
        return this.F0;
    }

    @Override // pmb
    public gw1 getParentFragment() {
        return this.E3;
    }

    public void E0(Menu menu) {
    }

    public void X0() {
    }

    public void e1(float f) {
    }

    @Override // wa4
    public final void J(float f, int i) {
    }

    public void g1(int i, int i2) {
    }
}
