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
import org.telegram.ui.ActionBar.ActionBarLayout;
import org.telegram.ui.ActionBar.ActionBarPopupWindow$ActionBarPopupWindowLayout;
import org.telegram.ui.ActionBar.AlertDialog$Builder;
import org.telegram.ui.Components.ChatActivityEnterView;
import org.telegram.ui.Dictation.DictationAsr;
import org.telegram.ui.LaunchActivity;
import org.telegram.ui.ProfileActivity;

/* compiled from: r8-map-id-71122512f85cf79503d3b766acc862758d2d9cffe6c1d809514d5c7faa936c6c */
/* loaded from: classes2.dex */
public class ChatActivityEnterView extends FrameLayout implements nu7, ava, xcb, hnb, za4, bwb {
    public static long V7;
    public static final /* synthetic */ int W7 = 0;
    public boolean A0;
    public float A1;
    public boolean A2;
    public int A3;
    public final Paint A4;
    public gz1 A5;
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
    public ly1 C6;
    public final Paint C7;
    public boolean D0;
    public boolean D1;
    public l D2;
    public final Activity D3;
    public Drawable D4;
    public z99 D5;
    public long D6;
    public final LinearGradient D7;
    public float E;
    public boolean E0;
    public boolean E1;
    public final iy1 E2;
    public final hw1 E3;
    public Drawable E4;
    public z99 E5;
    public long E6;
    public final Matrix E7;
    public float F;
    public az1 F0;
    public long F1;
    public final Paint F2;
    public long F3;
    public Drawable F4;
    public ValueAnimator F5;
    public xl5 F6;
    public final fn F7;
    public float G;
    public final j02 G0;
    public r63 G1;
    public byte G2;
    public boolean G3;
    public final RectF G4;
    public float G5;
    public boolean G6;
    public final fn G7;
    public float H;
    public int H0;
    public long H1;
    public uw1 H2;
    public byte H3;
    public final Rect H4;
    public float H5;
    public final int[] H6;
    public pbd H7;
    public float I;
    public uw1 I0;
    public boolean I1;
    public int I2;
    public ca7 I3;
    public final Rect I4;
    public long I5;
    public final int[] I6;
    public c12 I7;
    public float J;
    public final eca J0;
    public boolean J1;
    public si9 J2;
    public ca7 J3;
    public Drawable J4;
    public int J5;
    public final RectF J6;
    public final ab4 J7;
    public boolean K;
    public final jy1 K0;
    public tm0 K1;
    public Editable K2;
    public wv1 K3;
    public final ewb K4;
    public float K5;
    public op3 K6;
    public final on0 K7;
    public TLRPC.UserFull L;
    public int L0;
    public rm0 L1;
    public boolean L2;
    public ca7 L3;
    public final boolean L4;
    public s3b L5;
    public final RectF L6;
    public final on0 L7;
    public xl5 M;
    public dc7 M0;
    public rm0 M1;
    public boolean M2;
    public TLRPC.WebPage M3;
    public final ly1 M4;
    public float M5;
    public kwc M6;
    public final on0 M7;
    public xl5 N;
    public long N0;
    public final Paint N1;
    public boolean N2;
    public boolean N3;
    public final yx1 N4;
    public long N5;
    public final RectF N6;
    public float N7;
    public xl5 O;
    public vy1 O0;
    public float O1;
    public ca7 O2;
    public e02 O3;
    public final yx1 O4;
    public Bitmap O5;
    public String O6;
    public float O7;
    public boolean P;
    public ActionBarPopupWindow$ActionBarPopupWindowLayout P0;
    public ValueAnimator P1;
    public boolean P2;
    public wz1 P3;
    public final yx1 P4;
    public float P5;
    public long P6;
    public float P7;
    public boolean Q;
    public final ImageView Q0;
    public final int[] Q1;
    public TL_account.TL_businessChatLink Q2;
    public TLRPC.TL_document Q3;
    public final yx1 Q4;
    public float Q5;
    public wx3 Q6;
    public final int[] Q7;
    public int R;
    public final by1 R0;
    public final int[] R1;
    public zz1 R2;
    public String R3;
    public final yx1 R4;
    public float R5;
    public boolean R6;
    public final int[] R7;
    public k5 S;
    public final ImageView S0;
    public mwc S1;
    public TLRPC.ChatFull S2;
    public ca7 S3;
    public boolean S4;
    public float S5;
    public boolean S6;
    public boolean S7;
    public boolean T;
    public dy1 T0;
    public boolean T1;
    public boolean T2;
    public wmc T3;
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
    public ca7 X3;
    public float X4;
    public boolean X5;
    public int X6;
    public boolean Y0;
    public boolean Y1;
    public boolean Y2;
    public TL_keyboard.KeyboardButtonProto Y3;
    public float Y4;
    public boolean Y5;
    public final uw1 Y6;
    public l02 Z0;
    public SlideTextView Z1;
    public boolean Z2;
    public boolean Z3;
    public float Z4;
    public final Paint Z5;
    public final ly1 Z6;
    public int a;
    public ek1 a0;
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
    public final bva b2;
    public ca7 b3;
    public boolean b4;
    public float b5;
    public final uw1 b6;
    public boolean b7;
    public c8 c;
    public NumberTextView c0;
    public final hy1 c1;
    public ViewGroup c2;
    public TLRPC.TL_replyKeyboardMarkup c3;
    public boolean c4;
    public float c5;
    public float c6;
    public z99 c7;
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
    public final xwb e2;
    public boolean e3;
    public boolean e4;
    public float e5;
    public float e6;
    public final float[] e7;
    public String f;
    public j63 f0;
    public zx1 f1;
    public ViewPropertyAnimator f2;
    public PowerManager.WakeLock f3;
    public boolean f4;
    public float f5;
    public float f6;
    public final int[] f7;
    public Runnable g0;
    public zoc g1;
    public final dy1 g2;
    public AnimatorSet g3;
    public final ly1 g4;
    public boolean g5;
    public float g6;
    public boolean g7;
    public float h;
    public boolean h0;
    public ca9 h1;
    public final rc h2;
    public AnimatorSet h3;
    public final og0 h4;
    public long h5;
    public boolean h6;
    public mx1 h7;
    public boolean i0;
    public sd9 i1;
    public final ImageView i2;
    public AnimatorSet i3;
    public final xy1 i4;
    public boolean i5;
    public boolean i6;
    public final wo2[] i7;
    public String j0;
    public kp3 j1;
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
    public lw1 l0;
    public boolean l1;
    public ImageView l2;
    public boolean l3;
    public final Paint l4;
    public long l5;
    public final Paint l6;
    public byte l7;
    public nq0 m0;
    public boolean m1;
    public dy1 m2;
    public int m3;
    public boolean m4;
    public boolean m5;
    public float m6;
    public boolean m7;
    public float n;
    public yy1 n0;
    public boolean n1;
    public final zx1 n2;
    public int n3;
    public boolean n4;
    public ValueAnimator n5;
    public boolean n6;
    public long n7;
    public mq0 o0;
    public boolean o1;
    public final zx1 o2;
    public boolean o3;
    public boolean o4;
    public final TextPaint o5;
    public final uw1 o6;
    public Paint o7;
    public boolean p0;
    public Drawable p1;
    public final zx1 p2;
    public int p3;
    public boolean p4;
    public final Paint p5;
    public c8 p6;
    public Paint p7;
    public ufa q0;
    public final uw1 q1;
    public final ImageView q2;
    public final boolean q3;
    public AnimatorSet q4;
    public final Paint q5;
    public ArrayList q6;
    public boolean q7;
    public float r;
    public qy1 r0;
    public dwc r1;
    public mr9 r2;
    public long r3;
    public float r4;
    private final Path r5;
    public boolean r6;
    public int r7;
    public float s;
    public uw1 s0;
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
    public jy1 u2;
    public boolean u3;
    public AnimatedArrowDrawable u4;
    public final int[] u5;
    public boolean u6;
    public boolean u7;
    public uw1 v0;
    public float v1;
    public View v2;
    public int v3;
    public boolean v4;
    public final int[] v5;
    public boolean v6;
    public zz v7;
    public boolean w;
    public ValueAnimator w0;
    public float w1;
    public qz1 w2;
    public boolean w3;
    public boolean w4;
    public rm0 w5;
    public w05 w6;
    public uz5 w7;
    public Runnable x;
    public float x0;
    public boolean x1;
    public final ImageView x2;
    public boolean x3;
    public boolean x4;
    public rm0 x5;
    public nc x6;
    public int x7;
    public float y;
    public boolean y0;
    public float y1;
    public ky1 y2;
    public boolean y3;
    public final g y4;
    public final cl5 y5;
    public aq3 y6;
    public int y7;
    public boolean z0;
    public float z1;
    public dy1 z2;
    public boolean z3;
    public final po z4;
    public boolean z5;
    public int z6;
    public vn6 z7;

    /* compiled from: r8-map-id-71122512f85cf79503d3b766acc862758d2d9cffe6c1d809514d5c7faa936c6c */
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
        public final ql0 h;
        public float h0;
        public float i0;
        public final ql0 n;
        public final float r;
        public final float s;
        public final RectF w;
        public boolean x;
        public final m y;

        public RecordCircle(Context context) {
            super(context);
            ql0 ql0Var = new ql0(11, 360928);
            this.h = ql0Var;
            ql0 ql0Var2 = new ql0(12, 360928);
            this.n = ql0Var2;
            this.r = am.O(41.0f);
            this.s = am.M(30.0f);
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
            qpc.l(this, mVar);
            ql0Var.a = am.M(47.0f);
            ql0Var.b = am.M(55.0f);
            ql0Var.b();
            ql0Var2.a = am.M(47.0f);
            ql0Var2.b = am.M(55.0f);
            ql0Var2.b();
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
            return i < 0.5f ? gwb.C(i, 4.0f, i, i) : 1.0f - (((float) Math.pow((i * (-2.0f)) + 2.0f, 3.0d)) / 2.0f);
        }

        public static float g(float f) {
            float i = 1.0f - Utilities.i(f, 1.0f, 0.0f);
            return kq1.h(i, i, i, 1.0f);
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
            ewb ewbVar = chatActivityEnterView.K4;
            if (chatActivityEnterView.D4 != null) {
                return;
            }
            Drawable mutate = getResources().getDrawable(R.drawable.input_mic_pressed).mutate();
            chatActivityEnterView.D4 = mutate;
            int i = jwb.Tf;
            PorterDuff.Mode mode = PorterDuff.Mode.MULTIPLY;
            hxb.x(this, mutate, i, ewbVar, mode);
            Drawable mutate2 = getResources().getDrawable(R.drawable.input_video_pressed).mutate();
            chatActivityEnterView.E4 = mutate2;
            hxb.x(this, mutate2, i, ewbVar, mode);
            Drawable mutate3 = getResources().getDrawable(R.drawable.send_plane_24).mutate();
            chatActivityEnterView.F4 = mutate3;
            hxb.x(this, mutate3, i, ewbVar, mode);
            Drawable mutate4 = getResources().getDrawable(R.drawable.input_mic).mutate();
            chatActivityEnterView.B4 = mutate4;
            int i2 = jwb.Ll;
            hxb.x(this, mutate4, i2, ewbVar, mode);
            Drawable mutate5 = getResources().getDrawable(R.drawable.input_video).mutate();
            chatActivityEnterView.C4 = mutate5;
            hxb.x(this, mutate5, i2, ewbVar, mode);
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
                        drawable.setAlpha(ru7.d4);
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
            float min = Math.min(measuredHeight - y, am.M(32.0f));
            float f16 = (y + measuredHeight) / 2.0f;
            float O = am.O(19.0f);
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
                    f4 = ((aVar.getWidth() + (r9[0] - iArr5[0])) - am.O(3.0f)) - O;
                    f5 = ((aVar.getHeight() + (r9[1] - iArr5[1])) - am.O(3.0f)) - O;
                }
                z = false;
            }
            float f18 = f(f13 / 0.62f);
            float f19 = f13 - 0.5f;
            float max = 0.56f * Math.max(0.0f, f19);
            float k = k(max, 5.2f);
            float k2 = k(max - 0.02f, 4.4f);
            float f20 = ((0.07f * k * (1.0f - f(f19 / 0.32f))) + 1.0f) * am.U1(f3, O, f18);
            float U1 = am.U1(f, f4, f18);
            float U12 = am.U1(f2, f5, f18);
            float g = g(f13 / 0.58f);
            float f21 = f13 / 0.5f;
            float B = gwb.B(k2, 0.09f, 1.0f, am.U1(Math.min(min, f20 * 1.1f) * 0.8f, min, g(f21)));
            float M = am.M(16.0f);
            if (f13 < 0.5f) {
                f6 = B;
                cos = am.U1(U1 - (f20 * 0.35f), x2 - M, g(f21));
            } else {
                f6 = B;
                cos = x2 - (M * ((float) (Math.cos(((max * 3.141592653589793d) * 2.0d) * 2.6d) * Math.exp((-max) * 13.0f))));
            }
            float U13 = am.U1((U1 - (f20 * 0.35f)) - f6, x, f((f13 - 0.16f) / 0.6f)) - (am.M(5.0f) * k2);
            float U14 = am.U1(U12, f16, g);
            float min2 = Math.min(U13, cos - f6);
            float f22 = f6 / 2.0f;
            RectF rectF = this.U;
            rectF.set(min2, U14 - f22, cos, U14 + f22);
            int f23 = vo2.f(f((f13 - 0.6f) / 0.4f), chatActivityEnterView.I0(jwb.Uf), chatActivityEnterView.I0(jwb.Pe));
            Paint paint3 = this.T;
            paint3.setColor(f23);
            paint3.setAlpha((int) (this.E * 1.0f));
            this.S.rewind();
            Path path = this.S;
            Path.Direction direction = Path.Direction.CW;
            path.addCircle(U1, U12, f20, direction);
            float f24 = cos - f22;
            if (f13 < 0.5f) {
                paint = paint3;
                float max2 = Math.max(am.O(0.6f), 0.85f * f22 * ((float) Math.pow(1.0d - Math.pow(f21, 1.4d), 1.2d)));
                Path path2 = this.S;
                float f25 = U1 - f24;
                if (f25 <= 0.0f) {
                    iArr = iArr3;
                    iArr2 = iArr4;
                    f7 = U1;
                    f8 = U12;
                } else {
                    double i = (Utilities.i(1.0f - (((f25 - f22) - f20) / (f22 + f20)), 1.0f, 0.15f) * 45.0f) + 25.0f;
                    float radians = (float) Math.toRadians(i);
                    float radians2 = (float) Math.toRadians(i);
                    double d = radians;
                    float cos2 = (((float) Math.cos(d)) * f22) + f24;
                    float sin = U14 - (((float) Math.sin(d)) * f22);
                    f8 = U12;
                    float sin2 = (((float) Math.sin(d)) * f22) + U14;
                    double d2 = radians2;
                    float cos3 = U1 - (((float) Math.cos(d2)) * f20);
                    iArr2 = iArr4;
                    float sin3 = f8 - (((float) Math.sin(d2)) * f20);
                    f7 = U1;
                    float sin4 = (((float) Math.sin(d2)) * f20) + f8;
                    float f26 = (cos2 + cos3) / 2.0f;
                    float f27 = (U14 + f8) / 2.0f;
                    path2.moveTo(cos2, sin);
                    float f28 = f27 - max2;
                    iArr = iArr3;
                    path2.cubicTo(am.U1(cos2, f26, 0.55f), am.U1(sin, f28, 0.9f), am.U1(f26, cos2, 0.3f), f28, f26, f28);
                    path2.cubicTo(am.U1(f26, cos3, 0.3f), f28, am.U1(cos3, f26, 0.55f), am.U1(sin3, f28, 0.9f), cos3, sin3);
                    path2.lineTo(cos3, sin4);
                    float f29 = f27 + max2;
                    path2.cubicTo(am.U1(cos3, f26, 0.55f), am.U1(sin4, f29, 0.9f), am.U1(f26, cos3, 0.3f), f29, f26, f29);
                    path2.cubicTo(am.U1(f26, cos2, 0.3f), f29, am.U1(cos2, f26, 0.55f), am.U1(sin2, f29, 0.9f), cos2, sin2);
                    path2.close();
                }
            } else {
                iArr = iArr3;
                iArr2 = iArr4;
                f7 = U1;
                f8 = U12;
                paint = paint3;
            }
            boolean z2 = f13 >= 0.5f;
            RectF rectF2 = this.w;
            if (z2) {
                getLocationInWindow(iArr2);
                chatActivityEnterView.i1.getLocationInWindow(iArr);
                rectF2.set(rectF);
                rectF2.offset(r2[0] - r9[0], r2[1] - r9[1]);
                sd9 sd9Var = chatActivityEnterView.i1;
                float g2 = (g(f19 / 0.5f) * 0.65f) + 0.35f;
                sd9Var.Q.set(rectF2);
                sd9Var.R = g2;
                sd9Var.invalidate();
            } else {
                this.S.addRoundRect(rectF, f22, f22, direction);
                sd9 sd9Var2 = chatActivityEnterView.i1;
                sd9Var2.Q.set(rectF);
                sd9Var2.R = -1.0f;
                sd9Var2.invalidate();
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
                    centerX = am.U1(centerX, f33, f12);
                    f32 = am.U1(f32, f34, f12);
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
                sd9 sd9Var3 = chatActivityEnterView.i1;
                sd9Var3.Q.set(rectF2);
                sd9Var3.R = f11;
                sd9Var3.invalidate();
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
            int i = jwb.Uf;
            paint.setColor(chatActivityEnterView.I0(i));
            this.h.d.setColor(vo2.o(chatActivityEnterView.I0(i), 38));
            this.n.d.setColor(vo2.o(chatActivityEnterView.I0(i), 76));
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
            wb2 F0;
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
            sd9 sd9Var;
            sd9 sd9Var2;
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
                        float U1 = am.U1(chatActivityEnterView.R5, chatActivityEnterView.S5, i6);
                        if (i6 < 1.0f) {
                            canvas.save();
                            canvas.translate(Math.min(currentAnimationTimeMillis, 0.09f) * chatActivityEnterView.M5, 0.0f);
                            canvas.clipRect(U1, chatActivityEnterView.Q5, chatActivityEnterView.P5 + chatActivityEnterView.O5.getWidth(), chatActivityEnterView.Q5 + chatActivityEnterView.O5.getHeight());
                            paint4.setAlpha((int) ((1.0f - ChatActivityEnterView.T2(0.015f, 0.09f, currentAnimationTimeMillis)) * 255.0f));
                            canvas.drawBitmap(chatActivityEnterView.O5, chatActivityEnterView.P5, chatActivityEnterView.Q5, paint4);
                            canvas.restore();
                        }
                    }
                    s3b s3bVar = chatActivityEnterView.L5;
                    if (s3bVar != null && s3bVar.b(canvas, 1.0f)) {
                        invalidate();
                    }
                }
                this.d = System.currentTimeMillis();
                return;
            }
            int measuredWidth = getMeasuredWidth() - am.N(26.0f);
            int M2 = (int) (am.M(170.0f) + 0.0f);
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
            float interpolation = chatActivityEnterView.i5 ? r63.g.getInterpolation(1.0f - chatActivityEnterView.X4) * 0.7f : (chatActivityEnterView.X4 * 0.3f) + 0.7f;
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
                        B = ku2.B(f41, 0.38f, 0.25f, 0.0f);
                    }
                    this.e = Math.max(f28, ((chatActivityEnterView.d5 - 0.38f) - f29) / 0.37f);
                    r63 r63Var = r63.j;
                    float interpolation2 = r63Var.getInterpolation(f42);
                    float interpolation3 = r63Var.getInterpolation(B);
                    this.e = r63Var.getInterpolation(this.e);
                    float M3 = am.M(8.0f);
                    float A2 = ah4.A(1.0f, interpolation3, ((am.M(16.0f) * interpolation2) + f39) - M3, M3);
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
                            float M4 = am.M(19.0f);
                            if (chatActivityEnterView.H0(fArr2)) {
                                M4 = fArr2[i];
                            }
                            f11 = f5;
                            f4 = am.U1(f4, M4, chatActivityEnterView.T6);
                            if (this.e <= 0.0f) {
                                f12 = f39;
                                paint3.setColor(vo2.f(this.e, chatActivityEnterView.I0(jwb.Uf), chatActivityEnterView.I0(jwb.bg)));
                            } else {
                                f12 = f39;
                                paint3.setColor(chatActivityEnterView.I0(jwb.Uf));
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
                                rect2.set(i2 - am.M(12.0f), M2 - am.M(12.0f), am.M(12.0f) + i2, am.M(12.0f) + M2);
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
                                rect2.set(kq1.A(i7, i2, drawable), kq1.z(i7, M2, drawable), kq1.x(i7, i2, drawable), kq1.k(i7, M2, drawable));
                                if (drawable8 != null) {
                                    drawable8.setBounds(kq1.A(i7, i2, drawable8), kq1.z(i7, M2, drawable8), kq1.x(i7, i2, drawable8), kq1.k(i7, M2, drawable8));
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
                            e = ae6.e(360928);
                            ql0 ql0Var = this.n;
                            ql0 ql0Var2 = this.h;
                            if (e) {
                                c = 1;
                            } else {
                                ql0Var2.a = am.M(47.0f);
                                c = 1;
                                ql0Var2.b = (am.M(15.0f) * 0.6f) + am.M(47.0f);
                                ql0Var.a = am.M(50.0f);
                                ql0Var.b = (am.M(f15) * 0.6f) + am.M(50.0f);
                                ql0Var.f(currentTimeMillis);
                                ql0Var.e(ql0Var.t, 1.01f);
                                ql0Var2.f(currentTimeMillis);
                                ql0Var2.e(ql0Var2.t, 1.02f);
                            }
                            this.d = System.currentTimeMillis();
                            float f48 = chatActivityEnterView.X4;
                            float f49 = f48 <= 0.7f ? 1.0f : f48 / 0.7f;
                            if (chatActivityEnterView.E1) {
                                float f50 = chatActivityEnterView.a5;
                                if (f50 > 0.0f) {
                                    f18 = 1.0f;
                                    f19 = 1.0f - r63.g.getInterpolation(Math.min(1.0f, f50));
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
                                    c2 = (Build.VERSION.SDK_INT >= 33 || (lVar = chatActivityEnterView.D2) == null || !lVar.E0 || !jwb.I.o() || am.B(chatActivityEnterView.I0(jwb.d6)) >= 0.5f || (!chatActivityEnterView.u3 && chatActivityEnterView.a5 == 0.0f && chatActivityEnterView.d5 == 0.0f && !chatActivityEnterView.i5)) ? (char) 0 : c;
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
                                            kwc kwcVar = chatActivityEnterView.M6;
                                            if (kwcVar == null) {
                                                kwcVar = new kwc();
                                                chatActivityEnterView.M6 = kwcVar;
                                            }
                                            if (F0.h == null) {
                                                F0.h = new q11((Object) chatActivityEnterView, (Object) F0, (byte) 20);
                                            }
                                            kwcVar.e = uptimeMillis;
                                            kwcVar.c = 0.0f;
                                            kwcVar.d = uptimeMillis;
                                            for (int i9 = 0; i9 < 160; i9++) {
                                                kwcVar.o[i9] = false;
                                            }
                                            kwcVar.u = 0L;
                                            kwcVar.p = 0.0f;
                                        }
                                        float min = Math.min(50.0f, Math.max(0.0f, uptimeMillis - this.f0));
                                        kp3 kp3Var = chatActivityEnterView.j1;
                                        if (kp3Var == null || !kp3Var.q() || chatActivityEnterView.E1) {
                                            f24 = f49;
                                        } else {
                                            f24 = f49;
                                            this.h0 = kq1.w(min, f16, this.h0, 0.0f);
                                        }
                                        float c4 = c(f22) * r63.g.getInterpolation(c((uptimeMillis - this.g0) / 200.0f)) * this.h0;
                                        if (c4 > 0.0f || this.e0 > 0.0f) {
                                            F0.invalidate();
                                        }
                                        this.e0 = c4;
                                        this.f0 = uptimeMillis;
                                    }
                                    if (ae6.e(360928) && f14 != 1.0f && ((f17 < 0.4f || (chatActivityEnterView.E1 && f20 > 0.01f)) && f24 > 0.0f && !chatActivityEnterView.i5)) {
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
                                        A = ah4.A(!z2 ? 1.0f : 0.0f, f54, 0.18f, f54);
                                        this.Q = A;
                                        if (Math.abs((!z2 ? 1.0f : 0.0f) - A) > 0.01f) {
                                            invalidate();
                                        }
                                        if (!this.N && this.Q < 0.99f) {
                                            float interpolation4 = (1.0f - this.Q) * r63.g.getInterpolation(this.I);
                                            int save = canvas.save();
                                            float z3 = gwb.z(ql0Var.t, 1.4f, 0.878f, f20 * chatActivityEnterView.V4 * f21 * f24 * interpolation4);
                                            canvas.scale(z3, z3, i3 + chatActivityEnterView.k5, f30);
                                            ql0Var.a(i3 + chatActivityEnterView.k5, f30, canvas, ql0Var.d);
                                            canvas.restoreToCount(save);
                                            float z4 = gwb.z(ql0Var2.t, 1.4f, 0.926f, f20 * chatActivityEnterView.V4 * f21 * f24 * interpolation4);
                                            int save2 = canvas.save();
                                            canvas.scale(z4, z4, i3 + chatActivityEnterView.k5, f30);
                                            ql0Var2.a(i3 + chatActivityEnterView.k5, f30, canvas, ql0Var2.d);
                                            canvas.restoreToCount(save2);
                                        }
                                    }
                                    float max = (chatActivityEnterView.i5 || chatActivityEnterView.X4 >= 1.0f) ? f13 : Math.max(f13, am.M(19.0f));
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
                                            char c5 = (f55 == 0.0f || !chatActivityEnterView.J1 || chatActivityEnterView.d1 || (sd9Var2 = chatActivityEnterView.i1) == null || sd9Var2.S) ? (char) 0 : c;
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
                                                } else if (chatActivityEnterView.d1 || this.e <= 0.0f || (sd9Var = chatActivityEnterView.i1) == null || (chatActivityEnterView.J1 && sd9Var.S)) {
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
                                                    for (View view = (View) sd9Var.getParent(); view != getParent(); view = (View) view.getParent()) {
                                                        i11 = (int) (view.getY() + i11);
                                                        i10 = (int) (view.getX() + i10);
                                                    }
                                                    float f62 = i11;
                                                    float y = (sd9Var.getY() + f62) - getY();
                                                    float y2 = ((sd9Var.getY() + sd9Var.getMeasuredHeight()) + f62) - getY();
                                                    float f63 = i10;
                                                    float x = (((sd9Var.getX() + sd9Var.getMeasuredWidth()) + f63) - getX()) - chatActivityEnterView.J;
                                                    float x2 = ((sd9Var.getX() + f63) - getX()) + chatActivityEnterView.J;
                                                    rect = rect2;
                                                    if (!chatActivityEnterView.d1) {
                                                        sd9Var.getMeasuredHeight();
                                                    }
                                                    float U12 = am.U1(f58, y, this.e);
                                                    float U13 = am.U1(f57, y2, this.e);
                                                    float U14 = am.U1(f61, x2, this.e);
                                                    float U15 = am.U1(f60, x, this.e);
                                                    RectF rectF = this.w;
                                                    rectF.set(U14, U12, U15, U13);
                                                    if (chatActivityEnterView.J1) {
                                                        getLocationInWindow(iArr2);
                                                        chatActivityEnterView.i1.getLocationInWindow(iArr);
                                                        rectF.offset(r2[0] - r4[0], r2[c] - r4[c]);
                                                        sd9 sd9Var3 = chatActivityEnterView.i1;
                                                        float f64 = this.e;
                                                        sd9Var3.Q.set(rectF);
                                                        sd9Var3.R = f64;
                                                        sd9Var3.invalidate();
                                                    } else {
                                                        chatActivityEnterView.i1.a(canvas, rectF, this.e);
                                                    }
                                                }
                                                if (c3 != 0) {
                                                    int save3 = canvas.save();
                                                    float f65 = f27 - f17;
                                                    canvas.translate(chatActivityEnterView.k5, 0.0f);
                                                    this.d0 = c((max - am.M(19.0f)) / Math.max(f27, f2 - am.M(19.0f)));
                                                    int z5 = (int) ah4.z(f27, f14, f65, 255.0f);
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
                                                            int round = Math.round(am.U1(f68, f66, f70));
                                                            int round2 = Math.round(am.U1(f69, f67, f70));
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
                                                        float U16 = am.U1(0.6f, 1.0f, this.Q) * am.O(6.5f);
                                                        Paint paint5 = this.R;
                                                        paint5.setColor(-1);
                                                        paint5.setAlpha((int) (f72 * this.Q));
                                                        RectF rectF2 = am.P;
                                                        i4 = i3;
                                                        float f73 = i4;
                                                        rectF2.set(f73 - U16, f25 - U16, f73 + U16, U16 + f25);
                                                        canvas.drawRoundRect(rectF2, am.O(3.0f), am.O(3.0f), paint5);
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
                                                    this.d0 = c((max - am.M(19.0f)) / Math.max(1.0f, f2 - am.M(19.0f)));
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
                            if (ae6.e(360928)) {
                                if (this.J) {
                                }
                                float f542 = this.Q;
                                z2 = chatActivityEnterView.t1;
                                A = ah4.A(!z2 ? 1.0f : 0.0f, f542, 0.18f, f542);
                                this.Q = A;
                                if (Math.abs((!z2 ? 1.0f : 0.0f) - A) > 0.01f) {
                                }
                                if (!this.N) {
                                    float interpolation42 = (1.0f - this.Q) * r63.g.getInterpolation(this.I);
                                    int save5 = canvas.save();
                                    float z32 = gwb.z(ql0Var.t, 1.4f, 0.878f, f20 * chatActivityEnterView.V4 * f21 * f24 * interpolation42);
                                    canvas.scale(z32, z32, i3 + chatActivityEnterView.k5, f30);
                                    ql0Var.a(i3 + chatActivityEnterView.k5, f30, canvas, ql0Var.d);
                                    canvas.restoreToCount(save5);
                                    float z42 = gwb.z(ql0Var2.t, 1.4f, 0.926f, f20 * chatActivityEnterView.V4 * f21 * f24 * interpolation42);
                                    int save22 = canvas.save();
                                    canvas.scale(z42, z42, i3 + chatActivityEnterView.k5, f30);
                                    ql0Var2.a(i3 + chatActivityEnterView.k5, f30, canvas, ql0Var2.d);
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
                    e = ae6.e(360928);
                    ql0 ql0Var3 = this.n;
                    ql0 ql0Var22 = this.h;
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
                    if (ae6.e(360928)) {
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
                        f75 = ku2.B(f75, 0.6f, 0.4f, 0.0f);
                    }
                    r63 r63Var2 = r63.j;
                    f5 = r63Var2.getInterpolation(f76);
                    float interpolation5 = r63Var2.getInterpolation(f75);
                    if (!chatActivityEnterView.k0()) {
                        M = (am.M(16.0f) * f5) + f39;
                    } else if (chatActivityEnterView.T6 > f8) {
                        float M5 = am.M(19.0f);
                        if (chatActivityEnterView.H0(fArr2)) {
                            M5 = fArr2[i];
                        }
                        M = am.U1(f39, M5, chatActivityEnterView.T6);
                    } else {
                        M = f39;
                    }
                    f4 = M * (1.0f - interpolation5);
                    if (ae6.e(360928)) {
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
                e = ae6.e(360928);
                ql0 ql0Var32 = this.n;
                ql0 ql0Var222 = this.h;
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
                if (ae6.e(360928)) {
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
            e = ae6.e(360928);
            ql0 ql0Var322 = this.n;
            ql0 ql0Var2222 = this.h;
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
            if (ae6.e(360928)) {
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
            super.onMeasure(i, View.MeasureSpec.makeMeasureSpec(am.M(194.0f), TLObject.FLAG_30));
            float measuredWidth = getMeasuredWidth() * 0.35f;
            if (measuredWidth > am.M(140.0f)) {
                measuredWidth = am.M(140.0f);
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
    /* compiled from: r8-map-id-71122512f85cf79503d3b766acc862758d2d9cffe6c1d809514d5c7faa936c6c */
    public class SlideTextView extends View {
        public StaticLayout E;
        public StaticLayout F;
        public boolean G;
        public boolean H;
        public final Rect I;
        public pg0 J;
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
            boolean z = am.q.x <= am.M(320.0f);
            this.L = z;
            TextPaint textPaint = new TextPaint(1);
            this.a = textPaint;
            textPaint.setTextSize(am.M(z ? 13.0f : 15.0f));
            TextPaint textPaint2 = new TextPaint(1);
            this.b = textPaint2;
            gp9.p(textPaint2, am.M(15.0f));
            int i = jwb.Ll;
            int i2 = ChatActivityEnterView.W7;
            paint.setColor(ChatActivityEnterView.this.I0(i));
            paint.setStyle(Paint.Style.STROKE);
            paint.setStrokeWidth(am.O(z ? 1.0f : 1.6f));
            paint.setStrokeCap(Paint.Cap.ROUND);
            paint.setStrokeJoin(Paint.Join.ROUND);
            String M0 = jh6.M0(2131744963, null);
            this.d = M0;
            String M02 = jh6.M0(2131752564, "Cancel");
            this.e = M02;
            this.x = M0.toLowerCase().indexOf(M02.toLowerCase());
            b();
        }

        public final void a() {
            this.r = 1.0f;
        }

        public final void b() {
            int i = jwb.eg;
            int i2 = ChatActivityEnterView.W7;
            ChatActivityEnterView chatActivityEnterView = ChatActivityEnterView.this;
            int I0 = chatActivityEnterView.I0(i);
            TextPaint textPaint = this.a;
            textPaint.setColor(I0);
            int i3 = jwb.dg;
            int I02 = chatActivityEnterView.I0(i3);
            this.b.setColor(I02);
            textPaint.getAlpha();
            this.s = r4.getAlpha();
            pg0 h0 = jwb.h0(am.M(60.0f), 0, vo2.o(chatActivityEnterView.I0(i3), 26));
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
            pg0 pg0Var = this.J;
            if (pg0Var != null) {
                pg0Var.jumpToCurrentState();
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
                int M2 = am.M(16.0f) + staticLayout.getWidth();
                int I0 = (am.B(chatActivityEnterView.I0(jwb.d6)) >= 0.5f || (lVar = chatActivityEnterView.D2) == null) ? chatActivityEnterView.I0(jwb.eg) : lVar.s.getColor();
                TextPaint textPaint = this.a;
                textPaint.setColor(I0);
                textPaint.setAlpha((int) ((1.0f - this.n) * Color.alpha(I0) * this.r));
                this.b.setAlpha((int) (this.s * this.n));
                int color = textPaint.getColor();
                Paint paint = this.c;
                paint.setColor(color);
                boolean z = this.L;
                if (z) {
                    this.w = am.M(16.0f);
                } else {
                    System.currentTimeMillis();
                    System.currentTimeMillis();
                    if (this.n == 0.0f && this.r > 0.8f) {
                        float currentTimeMillis = (System.currentTimeMillis() % 2000) / 2000.0f;
                        this.w = (-am.M(6.0f)) * (currentTimeMillis < 0.5f ? (currentTimeMillis * 4.0f) - 1.0f : 3.0f - (currentTimeMillis * 4.0f));
                    }
                }
                int i4 = this.x;
                boolean z2 = i4 >= 0;
                int M3 = am.M(5.0f) + ((int) ((getMeasuredWidth() - this.f) / 2.0f));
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
                float M4 = (((((1.0f - f10) * f9) * this.r) + f8) - (f * f10)) + am.M(16.0f);
                float M5 = z2 ? 0.0f : this.n * am.M(12.0f);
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
                    l02 l02Var = chatActivityEnterView.Z0;
                    canvas2.clipRect((l02Var == null ? 0.0f : l02Var.getLeftProperty()) + am.M(f7), 0.0f, getMeasuredWidth(), getMeasuredHeight());
                    canvas2.save();
                    int i5 = (int) f6;
                    canvas2.translate((i5 - am.M(z ? 7.0f : 10.0f)) + i2, f3);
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
                    M = (f6 + f2) - (am.M(f4) * this.n);
                } else {
                    measuredHeight -= am.M(12.0f) - f3;
                    M = i;
                }
                Rect rect = this.I;
                rect.set((int) M, (int) measuredHeight, (int) (this.F.getWidth() + M), (int) (this.F.getHeight() + measuredHeight));
                rect.inset(-am.M(f4), -am.M(f4));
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
                    path.setLastPoint(am.O(2.5f), f - am.O(3.12f));
                    this.y.lineTo(0.0f, f);
                    this.y.lineTo(am.O(2.5f), am.O(3.12f) + f);
                } else {
                    float f2 = measuredHeight2;
                    path.setLastPoint(am.O(4.0f), f2 - am.O(5.0f));
                    this.y.lineTo(0.0f, f2);
                    this.y.lineTo(am.O(4.0f), am.O(5.0f) + f2);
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
                    chatActivityEnterView.O3.S1(5, 0, chatActivityEnterView.P ? Integer.MAX_VALUE : 0, chatActivityEnterView.n7, 0L, true);
                    jy1 jy1Var = chatActivityEnterView.K0;
                    chatActivityEnterView.n7 = 0L;
                    jy1Var.setEffect(0L);
                } else {
                    chatActivityEnterView.O3.D0(0);
                    MediaController.y().B0(0, 0, false, chatActivityEnterView.P);
                }
                chatActivityEnterView.Q3 = null;
                chatActivityEnterView.S3 = null;
                chatActivityEnterView.T3 = null;
                chatActivityEnterView.X1 = 0L;
                chatActivityEnterView.u3 = false;
                rx6 d0 = rx6.d0(chatActivityEnterView.R);
                long j2 = chatActivityEnterView.F3;
                hw1 hw1Var = chatActivityEnterView.E3;
                if (hw1Var != null && hw1Var.x4) {
                    j = hw1Var.c();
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

    public ChatActivityEnterView(Activity activity, bva bvaVar, hw1 hw1Var, boolean z, ewb ewbVar) {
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
        int i2 = djc.t0;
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
        this.q1 = new uw1(this, (byte) 28);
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
        this.t3 = am.M(80.0f);
        this.C3 = new int[2];
        this.N3 = true;
        this.d4 = -1;
        this.f4 = true;
        this.g4 = new ly1(this, (byte) 0);
        this.h4 = new og0(this);
        this.i4 = new xy1(Integer.class, "translationY", (byte) 0);
        this.j4 = new b(Float.class, "scale");
        this.k4 = new e(Float.class, "controlsScale");
        this.l4 = new Paint(1);
        this.y4 = new g(this);
        this.z4 = new po((int[]) null);
        this.A4 = new Paint(1);
        this.G4 = new RectF();
        this.H4 = new Rect();
        this.I4 = new Rect();
        this.M4 = new ly1(this, (byte) 3);
        this.N4 = new yx1(this, (byte) 4);
        this.O4 = new yx1(this, (byte) 0);
        this.P4 = new yx1(this, (byte) 1);
        this.Q4 = new yx1(this, (byte) 2);
        this.R4 = new yx1(this, (byte) 3);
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
        this.y5 = new cl5((byte) 15);
        this.Z5 = new Paint(2);
        this.b6 = new uw1(this, (byte) 5);
        this.e6 = 1.0f;
        this.f6 = 1.0f;
        this.g6 = 1.0f;
        this.i6 = true;
        this.l6 = new Paint();
        this.m6 = 1.0f;
        this.o6 = new uw1(this, (byte) 7);
        this.r6 = true;
        this.z6 = -1;
        this.H6 = new int[2];
        this.I6 = new int[2];
        this.J6 = new RectF();
        this.L6 = new RectF();
        this.N6 = new RectF();
        this.Y6 = new uw1(this, (byte) 11);
        this.Z6 = new ly1(this, (byte) 2);
        this.d7 = new float[2];
        this.e7 = new float[2];
        this.f7 = new int[2];
        this.i7 = new wo2[1];
        this.U7 = 1;
        this.x7 = -1;
        Paint paint = new Paint(1);
        this.C7 = paint;
        LinearGradient linearGradient = new LinearGradient(0.0f, 0.0f, 0.0f, 16.0f, new int[]{-1, 16777215}, new float[]{0.0f, 1.0f}, Shader.TileMode.CLAMP);
        this.D7 = linearGradient;
        this.E7 = new Matrix();
        r63 r63Var = r63.h;
        this.F7 = new fn(this, 0L, 280L, r63Var);
        this.G7 = new fn(this, 0L, 280L, r63Var);
        paint.setXfermode(new PorterDuffXfermode(PorterDuff.Mode.DST_OUT));
        paint.setShader(linearGradient);
        r63 r63Var2 = xc2.V;
        this.J7 = new ab4(0, this, r63Var2, 250L);
        this.K7 = new on0(1, this, r63Var2, 250L, false);
        this.L7 = new on0(2, this, r63Var, 320L, false);
        this.M7 = new on0(3, this, r63Var, 320L, false);
        this.Q7 = new int[2];
        this.R7 = new int[2];
        this.K4 = ewbVar;
        this.L4 = z;
        this.X2 = z && !am.E && (hw1Var == null || !hw1Var.isInBubbleMode());
        Paint paint2 = new Paint(1);
        this.F2 = paint2;
        paint2.setColor(I0(jwb.Sf));
        setFocusable(true);
        setFocusableInTouchMode(true);
        setWillNotDraw(false);
        setClipChildren(false);
        ru7.f(this.R).b(this, ru7.n2);
        ru7.f(this.R).b(this, ru7.q2);
        ru7.f(this.R).b(this, ru7.r2);
        ru7.f(this.R).b(this, ru7.o2);
        ru7.f(this.R).b(this, ru7.Z5);
        ru7.f(this.R).b(this, ru7.p2);
        ru7.f(this.R).b(this, ru7.m2);
        ru7.f(this.R).b(this, ru7.s);
        ru7.f(this.R).b(this, ru7.t2);
        ru7.f(this.R).b(this, ru7.v2);
        ru7.f(this.R).b(this, ru7.g2);
        ru7.f(this.R).b(this, ru7.B0);
        ru7.f(this.R).b(this, ru7.K);
        ru7.f(this.R).b(this, ru7.p1);
        ru7.f(this.R).b(this, ru7.u2);
        ru7.f(this.R).b(this, ru7.U2);
        ru7.f(this.R).b(this, ru7.b3);
        ru7.f(this.R).b(this, ru7.k5);
        ru7.f(this.R).b(this, ru7.T3);
        ru7.e().b(this, ru7.n4);
        this.D3 = activity;
        this.E3 = hw1Var;
        if (hw1Var != null) {
            this.v3 = hw1Var.getClassGuid();
        }
        this.b2 = bvaVar;
        this.c2 = bvaVar;
        bvaVar.setDelegate(this);
        this.q3 = li7.e1().getBoolean("send_by_enter", false);
        zx1 zx1Var = new zx1(this, activity, (byte) 0);
        this.o2 = zx1Var;
        zx1Var.setClipChildren(false);
        zx1Var.setClipToPadding(false);
        zx1Var.setPadding(0, am.M(1.0f), 0, 0);
        addView(zx1Var, b1f.d(-1, -2.0f, 83, 0.0f, 1.0f, 0.0f, 0.0f));
        zx1 zx1Var2 = new zx1(this, activity, b2);
        this.n2 = zx1Var2;
        zx1Var2.setClipChildren(false);
        zx1Var.addView(zx1Var2, b1f.d(-1, -2.0f, 80, 0.0f, 0.0f, 44.0f, 0.0f));
        by1 by1Var = new by1(this, activity);
        this.R0 = by1Var;
        by1Var.setContentDescription(jh6.M0(2131754880, null));
        by1Var.setFocusable(true);
        int M = am.M(7.5f);
        by1Var.setPadding(M, M, M, M);
        int i3 = jwb.Ll;
        PorterDuff.Mode mode = PorterDuff.Mode.SRC_IN;
        hxb.s(by1Var, i3, ewbVar, mode);
        int i4 = jwb.i6;
        int I0 = I0(i4);
        float M2 = am.M(19.0f);
        int M3 = am.M(1.0f);
        int M4 = am.M(3.0f);
        by1Var.setBackground(jwb.W(M2, I0, M3, M4, M3, M4));
        byte b3 = 3;
        by1Var.setOnClickListener(new xw1(this, b3));
        zx1Var2.addView(by1Var, b1f.d(44, 44.0f, 83, 2.0f, 0.0f, 0.0f, 0.0f));
        N1(false, false);
        ImageView imageView = new ImageView(activity);
        this.S0 = imageView;
        ImageView.ScaleType scaleType = ImageView.ScaleType.CENTER;
        imageView.setScaleType(scaleType);
        imageView.setImageResource(R.drawable.menu_delete_old);
        hxb.s(imageView, i3, ewbVar, mode);
        int I02 = I0(i4);
        float M5 = am.M(19.0f);
        int M6 = am.M(1.0f);
        int M7 = am.M(3.0f);
        imageView.setBackground(jwb.W(M5, I02, M6, M7, M6, M7));
        imageView.setVisibility(8);
        imageView.setContentDescription(jh6.M0(2131754023, null));
        imageView.setOnClickListener(new cd1((Object) this, (Object) ewbVar, (byte) 10));
        zx1Var2.addView(imageView, b1f.d(44, 44.0f, 83, 2.0f, 0.0f, 0.0f, 0.0f));
        if (z) {
            int i5 = hw1Var != null ? hw1Var.g4 : -1;
            xwb xwbVar = new xwb(b3, activity, this);
            this.e2 = xwbVar;
            xwbVar.setOrientation(0);
            xwbVar.setEnabled(false);
            xwbVar.setClipChildren(false);
            zx1Var2.addView(xwbVar, b1f.d(-2, 44.0f, 85, 0.0f, 0.0f, 44.0f, 0.0f));
            if (i5 != 9) {
                ImageView imageView2 = new ImageView(activity);
                this.x2 = imageView2;
                j63 j63Var = new j63(activity, R.drawable.input_notify_on, i3);
                this.f0 = j63Var;
                imageView2.setImageDrawable(j63Var);
                this.f0.a(this.V2, false);
                if (this.V2) {
                    str = "AccDescrChanSilentOn";
                    i = 2131754902;
                } else {
                    str = "AccDescrChanSilentOff";
                    i = 2131754903;
                }
                imageView2.setContentDescription(jh6.M0(i, str));
                hxb.s(imageView2, i3, ewbVar, PorterDuff.Mode.MULTIPLY);
                imageView2.setScaleType(scaleType);
                pg0 f0 = jwb.f0(I0(i4), 1, -1);
                dxb M8 = hxb.M(i4);
                imageView2.setBackground(f0);
                hxb.j(imageView2, f0, null, M8, ewbVar);
                imageView2.setVisibility((!this.W2 || ((e02Var = this.O3) != null && e02Var.a0())) ? 8 : 0);
                xwbVar.addView(imageView2, b1f.o(44, 44));
                imageView2.setOnClickListener(new cy1(this, hw1Var, activity));
            }
            dy1 dy1Var = new dy1(this, activity, (byte) 0);
            this.g2 = dy1Var;
            dy1Var.setScaleType(scaleType);
            hxb.s(dy1Var, i3, ewbVar, PorterDuff.Mode.MULTIPLY);
            dy1Var.setImageResource(R.drawable.msg_input_attach2);
            pg0 f02 = jwb.f0(I0(i4), 1, -1);
            dxb M9 = hxb.M(i4);
            dy1Var.setBackground(f02);
            hxb.j(dy1Var, f02, null, M9, ewbVar);
            zx1Var2.addView(dy1Var, b1f.e(44, 44, 85));
            b = 4;
            dy1Var.setOnClickListener(new xw1(this, b));
            dy1Var.setContentDescription(jh6.M0(2131754917, null));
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
        hxb.s(imageView3, i3, ewbVar, mode2);
        pg0 f03 = jwb.f0(I0(i4), 1, am.M(16.0f));
        dxb M10 = hxb.M(i4);
        imageView3.setBackground(f03);
        hxb.j(imageView3, f03, null, M10, ewbVar);
        zx1Var.addView(imageView3, b1f.d(44, 44.0f, 51, 0.0f, 1.0f, 0.0f, 0.0f));
        imageView3.setContentDescription(jh6.M0(2131755003, null));
        n7f.a(imageView3);
        imageView3.setOnClickListener(new xw1(this, (byte) 5));
        imageView3.setVisibility(8);
        imageView3.setAlpha(0.0f);
        imageView3.setScaleX(0.6f);
        imageView3.setScaleY(0.6f);
        ImageView imageView4 = new ImageView(activity);
        this.j2 = imageView4;
        imageView4.setImageResource(R.drawable.iv_fullscreen);
        imageView4.setScaleType(scaleType);
        hxb.s(imageView4, i3, ewbVar, mode2);
        pg0 f04 = jwb.f0(I0(i4), 1, am.M(16.0f));
        dxb M11 = hxb.M(i4);
        imageView4.setBackground(f04);
        hxb.j(imageView4, f04, null, M11, ewbVar);
        zx1Var.addView(imageView4, b1f.d(44, 44.0f, 53, 0.0f, 1.0f, 0.0f, 0.0f));
        imageView4.setContentDescription(jh6.M0(2131754018, null));
        n7f.a(imageView4);
        imageView4.setOnClickListener(new xw1(this, (byte) 6));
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
        hxb.s(imageView5, jwb.Wl, ewbVar, mode);
        zx1Var.addView(imageView5, b1f.e(44, 44, 85));
        zx1 zx1Var3 = new zx1(this, activity, (byte) 2);
        this.p2 = zx1Var3;
        zx1Var3.setClipChildren(false);
        zx1Var3.setClipToPadding(false);
        zx1Var.addView(zx1Var3, b1f.e(100, 44, 85));
        a aVar = new a(this, activity, ewbVar);
        this.a1 = aVar;
        aVar.setSoundEffectsEnabled(false);
        zx1Var3.addView(aVar, b1f.e(44, 44, 85));
        aVar.setFocusable(true);
        aVar.setImportantForAccessibility(1);
        Drawable mutate = getResources().getDrawable(R.drawable.input_mic).mutate();
        this.B4 = mutate;
        hxb.x(this, mutate, i3, ewbVar, mode2);
        Drawable mutate2 = getResources().getDrawable(R.drawable.input_video).mutate();
        this.C4 = mutate2;
        hxb.x(this, mutate2, i3, ewbVar, mode2);
        hy1 hy1Var = new hy1(this, activity);
        this.c1 = hy1Var;
        hy1Var.setImportantForAccessibility(2);
        int M12 = am.M(10.0f);
        hy1Var.setPadding(M12, M12, M12, M12);
        aVar.addView(hy1Var, b1f.c(44.0f, 44));
        ImageView imageView6 = new ImageView(activity);
        this.Q0 = imageView6;
        imageView6.setVisibility(b);
        imageView6.setScaleType(ImageView.ScaleType.CENTER_INSIDE);
        iy1 iy1Var = new iy1();
        this.E2 = iy1Var;
        imageView6.setImageDrawable(iy1Var);
        imageView6.setContentDescription(jh6.M0(2131752564, "Cancel"));
        imageView6.setSoundEffectsEnabled(false);
        imageView6.setScaleX(0.1f);
        imageView6.setScaleY(0.1f);
        imageView6.setAlpha(0.0f);
        pg0 f05 = jwb.f0(I0(i4), 1, -1);
        dxb M13 = hxb.M(i4);
        imageView6.setBackground(f05);
        hxb.j(imageView6, f05, null, M13, ewbVar);
        zx1Var3.addView(imageView6, b1f.e(44, 44, 85));
        imageView6.setOnClickListener(new xw1(this, (byte) 11));
        jy1 jy1Var = new jy1(this, activity, c() ? R.drawable.input_schedule : R.drawable.send_plane_24, ewbVar);
        this.K0 = jy1Var;
        jy1Var.setVisibility(b);
        jy1Var.setContentDescription(jh6.M0(2131745290, null));
        byte b4 = 0;
        jy1Var.setSoundEffectsEnabled(false);
        jy1Var.setScaleX(0.1f);
        jy1Var.setScaleY(0.1f);
        jy1Var.setAlpha(0.0f);
        zx1Var3.addView(jy1Var, b1f.e(100, 44, 85));
        jy1Var.setOnClickListener(new xw1(this, (byte) 12));
        jy1Var.setOnLongClickListener(new px1(this, b4));
        if (am.D1()) {
            zx1Var3.setOnLongClickListener(new px1(this, b4));
        }
        eca ecaVar = new eca(activity, ewbVar);
        this.J0 = ecaVar;
        ecaVar.setVisibility(b);
        ecaVar.setOnClickListener(new xw1(this, (byte) 17));
        zx1Var3.addView(ecaVar, b1f.e(44, 44, 85));
        j02 j02Var = new j02(activity);
        kua kuaVar = (kua) j02Var.c;
        this.G0 = j02Var;
        kuaVar.setTextSize(16);
        j02Var.invalidate();
        j02Var.setVisibility(b);
        j02Var.setSoundEffectsEnabled(false);
        j02Var.setScaleX(0.1f);
        j02Var.setScaleY(0.1f);
        j02Var.setAlpha(0.0f);
        j02Var.setPadding(am.M(14.0f), 0, am.M(14.0f), 0);
        kuaVar.setGravity(21);
        j02Var.invalidate();
        kuaVar.setTextColor(I0(i3));
        j02Var.invalidate();
        zx1Var3.addView(j02Var, b1f.e(74, 44, 85));
        j02Var.setOnClickListener(new xw1(this, (byte) 20));
        j02Var.setOnLongClickListener(new px1(this, b2));
        SharedPreferences d1 = li7.d1();
        this.m3 = d1.getInt("kbd_height", am.M(200.0f));
        this.n3 = d1.getInt("kbd_height_land3", am.M(200.0f));
        W1(false, false);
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
        an[] anVarArr;
        boolean z;
        int i2;
        int i3;
        TLRPC.ChatFull N0;
        TLRPC.TL_messages_stickerSet a0;
        Object obj;
        int i4;
        ArrayList<TLRPC.Document> arrayList;
        ArrayList<TLRPC.Document> arrayList2;
        Object obj2;
        ArrayList<TLRPC.Document> arrayList3;
        boolean z2 = false;
        if (charSequence != null && eVar != null && !djc.h(i).p() && djc.h(i).e() != j && (charSequence instanceof Spanned) && (anVarArr = (an[]) ((Spanned) charSequence).getSpans(0, charSequence.length(), an.class)) != null) {
            int i5 = 0;
            while (i5 < anVarArr.length) {
                an anVar = anVarArr[i5];
                if (anVar != null) {
                    TLRPC.Document document = anVar.document;
                    if (document == null) {
                        i3 = i;
                        document = pm.e(i3, anVar.getDocumentId());
                    } else {
                        i3 = i;
                    }
                    long documentId = anVarArr[i5].getDocumentId();
                    if (document == null) {
                        ArrayList t0 = rx6.d0(i3).t0(5);
                        int size = t0.size();
                        ?? r12 = z2;
                        ?? r6 = t0;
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
                        ArrayList arrayList5 = rx6.d0(i3).t0[1];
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
                                        TLRPC.TL_messages_stickerSet n0 = rx6.d0(i3).n0(tL_inputStickerSetID, true);
                                        if (n0 != null) {
                                            arrayList = n0.documents;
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
                    if (document != null && (N0 = li7.s1(i3).N0(-j)) != null && N0.emojiset != null && (a0 = rx6.d0(i3).a0(N0.emojiset)) != null) {
                        ArrayList<TLRPC.Document> arrayList7 = a0.documents;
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
                    if (document == null || !ca7.n3(document)) {
                        m41.b0(eVar).r(document, am.V2(jh6.M0(2131743438, "UnlockPremiumEmojiHint")), jh6.M0(2131746693, "PremiumMore"), new hh0(eVar, (byte) 1)).j();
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

    public static int P2(int[] iArr, int i) {
        for (int i2 = 0; i2 < 7; i2++) {
            if (i <= iArr[i2]) {
                return i2;
            }
        }
        return 7;
    }

    public static float Q2(int i) {
        int i2 = i * 668265261;
        int i3 = (i2 ^ (i2 >>> 15)) * (-2048144789);
        return ((i3 ^ (i3 >>> 13)) >>> 8) / 1.6777216E7f;
    }

    public static int R2(int i) {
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

    public static float T2(float f, float f2, float f3) {
        float i = Utilities.i((f3 - f) / (f2 - f), 1.0f, 0.0f);
        return gwb.B(i, 2.0f, 3.0f, i * i);
    }

    public static float U2(float f, float f2, float f3, float f4, float f5, float f6) {
        return gwb.z(f6, 0.2f, 0.9f, Utilities.i((((float) Math.hypot(f3 - f, f4 - f2)) / Math.max(1.0f, Math.abs(f5))) * 1.1f, 0.6f, 0.26f));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public ca7 getThreadMessage() {
        hw1 hw1Var = this.E3;
        if (hw1Var != null) {
            return hw1Var.m4;
        }
        return null;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public int getThreadMessageId() {
        ca7 ca7Var;
        hw1 hw1Var = this.E3;
        if (hw1Var == null || (ca7Var = hw1Var.m4) == null) {
            return 0;
        }
        return ca7Var.f1();
    }

    private String getTopicKeyString() {
        hw1 hw1Var = this.E3;
        if (hw1Var == null || !hw1Var.x4) {
            return String.valueOf(this.F3);
        }
        return this.F3 + "_" + hw1Var.c();
    }

    public static CharSequence r(Paint.FontMetricsInt fontMetricsInt, CharSequence charSequence, ArrayList arrayList) {
        boolean z;
        boolean z2;
        Collections.sort(arrayList, rx6.g2);
        SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder(vr4.a(charSequence, false));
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
                            ngc ngcVar = new ngc("" + ((TLRPC.TL_inputMessageEntityMentionName) messageEntity).user_id.user_id, 3, null);
                            int i2 = messageEntity.offset;
                            spannableStringBuilder.setSpan(ngcVar, i2, messageEntity.length + i2, 33);
                        } else if (messageEntity instanceof TLRPC.TL_messageEntityMentionName) {
                            if (messageEntity.offset + messageEntity.length < spannableStringBuilder.length() && spannableStringBuilder.charAt(messageEntity.offset + messageEntity.length) == ' ') {
                                messageEntity.length++;
                            }
                            ngc ngcVar2 = new ngc("" + ((TLRPC.TL_messageEntityMentionName) messageEntity).user_id, 3, null);
                            int i3 = messageEntity.offset;
                            spannableStringBuilder.setSpan(ngcVar2, i3, messageEntity.length + i3, 33);
                        } else if (messageEntity instanceof TLRPC.TL_messageEntityCode) {
                            bvb bvbVar = new bvb();
                            bvbVar.a |= 4;
                            cvb cvbVar = new cvb(bvbVar, 0);
                            int i4 = messageEntity.offset;
                            rx6.f(cvbVar, i4, messageEntity.length + i4, spannableStringBuilder, true);
                        } else if (!(messageEntity instanceof TLRPC.TL_messageEntityPre)) {
                            if (messageEntity instanceof TLRPC.TL_messageEntityBold) {
                                bvb bvbVar2 = new bvb();
                                bvbVar2.a |= 1;
                                cvb cvbVar2 = new cvb(bvbVar2, 0);
                                int i5 = messageEntity.offset;
                                rx6.f(cvbVar2, i5, messageEntity.length + i5, spannableStringBuilder, true);
                            } else if (messageEntity instanceof TLRPC.TL_messageEntityItalic) {
                                bvb bvbVar3 = new bvb();
                                bvbVar3.a |= 2;
                                cvb cvbVar3 = new cvb(bvbVar3, 0);
                                int i6 = messageEntity.offset;
                                rx6.f(cvbVar3, i6, messageEntity.length + i6, spannableStringBuilder, true);
                            } else if (messageEntity instanceof TLRPC.TL_messageEntityStrike) {
                                bvb bvbVar4 = new bvb();
                                bvbVar4.a |= 8;
                                cvb cvbVar4 = new cvb(bvbVar4, 0);
                                int i7 = messageEntity.offset;
                                rx6.f(cvbVar4, i7, messageEntity.length + i7, spannableStringBuilder, true);
                            } else if (messageEntity instanceof TLRPC.TL_messageEntityUnderline) {
                                bvb bvbVar5 = new bvb();
                                bvbVar5.a |= 16;
                                cvb cvbVar5 = new cvb(bvbVar5, 0);
                                int i8 = messageEntity.offset;
                                rx6.f(cvbVar5, i8, messageEntity.length + i8, spannableStringBuilder, true);
                            } else if (messageEntity instanceof TLRPC.TL_messageEntityTextUrl) {
                                mgc mgcVar = new mgc(messageEntity.url, null);
                                int i9 = messageEntity.offset;
                                spannableStringBuilder.setSpan(mgcVar, i9, messageEntity.length + i9, 33);
                            } else if (messageEntity instanceof TLRPC.TL_messageEntityFormattedDate) {
                                bvb bvbVar6 = new bvb();
                                bvbVar6.a |= 128;
                                int i10 = messageEntity.offset;
                                bvbVar6.b = i10;
                                bvbVar6.c = i10 + messageEntity.length;
                                bvbVar6.d = messageEntity;
                                int i11 = messageEntity.offset;
                                vr4 vr4Var = new vr4(spannableStringBuilder.subSequence(i11, messageEntity.length + i11).toString(), bvbVar6, (TLRPC.TL_messageEntityFormattedDate) messageEntity);
                                int i12 = messageEntity.offset;
                                spannableStringBuilder.setSpan(vr4Var, i12, messageEntity.length + i12, 33);
                            } else if (messageEntity instanceof TLRPC.TL_messageEntitySpoiler) {
                                bvb bvbVar7 = new bvb();
                                bvbVar7.a |= 256;
                                cvb cvbVar6 = new cvb(bvbVar7, 0);
                                int i13 = messageEntity.offset;
                                rx6.f(cvbVar6, i13, messageEntity.length + i13, spannableStringBuilder, true);
                            } else if (messageEntity instanceof TLRPC.TL_messageEntityCustomEmoji) {
                                TLRPC.TL_messageEntityCustomEmoji tL_messageEntityCustomEmoji = (TLRPC.TL_messageEntityCustomEmoji) messageEntity;
                                an anVar = tL_messageEntityCustomEmoji.document != null ? new an(tL_messageEntityCustomEmoji.document, fontMetricsInt) : new an(tL_messageEntityCustomEmoji.document_id, fontMetricsInt);
                                int i14 = messageEntity.offset;
                                spannableStringBuilder.setSpan(anVar, i14, messageEntity.length + i14, 33);
                            }
                        }
                    }
                } catch (Exception e) {
                    lf4.g(e, true);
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
                        p99.e(spannableStringBuilder, i18, i21, z4);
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
                p99.e(spannableStringBuilder, i18, spannableStringBuilder.length(), z4);
            }
        } else {
            z = true;
        }
        CharSequence m = ay3.m(new SpannableStringBuilder(spannableStringBuilder), fontMetricsInt, false, null, 0);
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
                lf4.g(e2, z);
            }
        }
        return m;
    }

    private void setHintGlass(xl5 xl5Var) {
        hw1 hw1Var = this.E3;
        if (hw1Var != null) {
            xl5Var.l(hw1Var.L);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void setSlowModeButtonVisible(boolean z) {
        int i;
        int i2 = z ? 0 : 8;
        j02 j02Var = this.G0;
        j02Var.setVisibility(i2);
        if (z) {
            i = am.M(j02Var.b ? 26.0f : 16.0f);
        } else {
            i = 0;
        }
        az1 az1Var = this.F0;
        if (az1Var == null || az1Var.getPaddingRight() == i) {
            return;
        }
        this.F0.setPadding(0, am.M(9.0f), i, am.M(10.0f));
    }

    public final boolean A() {
        nq0 nq0Var = this.m0;
        return nq0Var != null && nq0Var.w;
    }

    public final mz1 A0(ca7 ca7Var, boolean z) {
        mz1 mz1Var = new mz1(ca7Var.K1, ca7Var.k, true, true);
        if (z) {
            az1 az1Var = this.F0;
            CharSequence[] charSequenceArr = {az1Var == null ? "" : az1Var.getTextToUse()};
            ArrayList Y = rx6.d0(this.R).Y(charSequenceArr, true, true);
            SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder(charSequenceArr[0].toString());
            ca7.b(spannableStringBuilder, Y, true, true, false, true, 0);
            mz1Var.z = ca7.D5(ay3.m(spannableStringBuilder, jwb.o2.getFontMetricsInt(), false, null, 0), Y, jwb.o2.getFontMetricsInt(), false);
        }
        return mz1Var;
    }

    public final void A1() {
        sd9 sd9Var = this.i1;
        if (sd9Var != null) {
            sd9Var.setPlaying(false);
        }
        if (this.T3 != null) {
            this.O3.S1(2, 0, this.P ? Integer.MAX_VALUE : 0, this.n7, 0L, true);
            this.n7 = 0L;
            this.K0.setEffect(0L);
        } else {
            ca7 ca7Var = MediaController.y().v0;
            if (ca7Var != null && ca7Var == this.S3) {
                MediaController.y().l(true, true, false, false);
            }
        }
        if (this.R3 != null) {
            if (o21.a) {
                gp9.s(this.R3, new StringBuilder("delete file "));
            }
            new File(this.R3).delete();
        }
        MediaController.y().i(true);
        rx6 d0 = rx6.d0(this.R);
        long j = this.F3;
        hw1 hw1Var = this.E3;
        d0.E1(j, (hw1Var == null || !hw1Var.x4) ? 0L : hw1Var.c(), null);
        MediaController.y().B0(0, 0, false, false);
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
            this.b1 = (ve2.v(chat) || (ve2.s(chat) && this.T2)) ? false : true;
            this.b = ve2.t(chat);
            boolean q = ve2.q(chat);
            this.A0 = q;
            boolean z2 = (this.b || q) ? false : true;
            this.B0 = z2;
            this.n = z2 ? 0.5f : 1.0f;
            v2();
            if (!this.B0 && (tz1Var = this.V0) != null) {
                tz1Var.K(-this.F3, !this.A0, !this.b);
            }
            this.y0 = ve2.s(chat);
            this.z0 = ve2.v(chat);
        } else if (userFull != null) {
            this.b1 = userFull.voice_messages_forbidden;
            this.L = userFull;
        }
        if (chat != null || userFull != null) {
            this.n1 = this.b1;
            this.k1 = chat != null ? !ve2.v(chat) : userFull.voice_messages_forbidden;
            this.o1 = chat != null && ve2.s(chat) && this.T2;
        }
        boolean z3 = this.k1 && this.A0 && !this.S7 && sre.a(getContext());
        this.l1 = z3;
        this.b1 = this.n1 && !z3;
        m0();
        if (this.k1 && !this.m1) {
            this.m1 = true;
            DictationAsr.j(this.q1);
            if (!yp3.h()) {
                yp3.k();
            }
        }
        float f = this.b1 ? 0.5f : 1.0f;
        a aVar = this.a1;
        aVar.setAlpha(f);
        aVar.invalidate();
        PorterDuffColorFilter porterDuffColorFilter = new PorterDuffColorFilter(this.b1 ? I0(jwb.Ll) : -1, PorterDuff.Mode.SRC_IN);
        hy1 hy1Var = this.c1;
        hy1Var.setColorFilter(porterDuffColorFilter);
        hy1Var.invalidate();
        w2(false);
        boolean z4 = this.d1;
        if (!this.y0 && z4) {
            z4 = false;
        }
        if (this.l1 && this.o1) {
            z4 = li7.e1().getBoolean("currentModeVideo", false);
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
        hy1Var.invalidate();
    }

    public final boolean B() {
        zz1 C = C();
        return (TextUtils.equals(C.a, this.R2.a) && rx6.M(this.R2.b, C.b)) ? false : true;
    }

    public final void B0() {
        if (this.y6 != null || this.F0 == null) {
            return;
        }
        aq3 aq3Var = new aq3(this.F0);
        this.y6 = aq3Var;
        aq3Var.C = true;
        aq3Var.D = true;
        aq3Var.F = 0.0f;
        aq3Var.E = am.M(5.0f);
        wb2 F0 = F0();
        if (F0 != null) {
            if (this.K6 == null) {
                this.K6 = new op3();
            }
            if (F0.n == null) {
                F0.n = new q11((Object) this, (Object) F0, (byte) 20);
            }
        }
        int max = Math.max(this.F0.getWidth(), am.q.x);
        aq3 aq3Var2 = this.y6;
        int M = am.M(160.0f);
        aq3Var2.getClass();
        s3b s3bVar = aq3Var2.c;
        if (max <= 0 || M <= 0) {
            return;
        }
        int M2 = (am.M(4.0f) + max) * M;
        int[] iArr = aq3Var2.G;
        if (iArr == null || iArr.length < M2) {
            try {
                aq3Var2.G = new int[M2];
            } catch (Throwable unused) {
            }
        }
        try {
            Bitmap createBitmap = Bitmap.createBitmap(am.M(24.0f), am.M(12.0f), Bitmap.Config.ARGB_8888);
            Canvas canvas = new Canvas(createBitmap);
            canvas.drawColor(-16777216);
            int i = aq3Var2.w;
            int i2 = aq3Var2.x;
            aq3Var2.w = 0;
            aq3Var2.x = createBitmap.getHeight();
            int f = aq3Var2.f(64, createBitmap, true);
            for (int i3 = 0; i3 < f; i3++) {
                float[] fArr = aq3Var2.i;
                int i4 = i3 * 3;
                s3bVar.h(fArr[i4], fArr[i4 + 1], 1.0f, -1.0f, 0.05f, 0.0f);
            }
            s3bVar.b(canvas, 1.0f);
            s3bVar.a();
            aq3Var2.k = 0;
            aq3Var2.w = i;
            aq3Var2.x = i2;
            createBitmap.recycle();
        } catch (Throwable unused2) {
        }
    }

    public final void B1(TL_iv.RichMessage richMessage) {
        hw1 hw1Var = this.E3;
        if (hw1Var != null) {
            rx6.d0(this.R).U1(hw1Var.a(), hw1Var.O5(hw1Var.F5), "", null, null, null, null, 0L, false, false, richMessage);
        }
        setRichDraftPreview(richMessage);
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:190:0x12c5  */
    /* JADX WARN: Type inference failed for: r0v24, types: [c12] */
    /* JADX WARN: Type inference failed for: r13v11 */
    /* JADX WARN: Type inference failed for: r13v8 */
    /* JADX WARN: Type inference failed for: r38v2 */
    /* JADX WARN: Type inference failed for: r38v3 */
    /* JADX WARN: Type inference failed for: r38v4 */
    /* JADX WARN: Type inference failed for: r38v6 */
    /* JADX WARN: Type inference failed for: r38v7 */
    /* JADX WARN: Type inference failed for: r38v8 */
    /* JADX WARN: Type inference failed for: r41v0, types: [byte, int] */
    /* JADX WARN: Type inference failed for: r4v100, types: [c12] */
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
        l02 l02Var;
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
        l02 l02Var2;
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
        n02 n02Var = n02.a;
        n02 n02Var2 = n02.b;
        Float valueOf = Float.valueOf(0.0f);
        this.H1 = SystemClock.uptimeMillis() + 1500;
        N2(i);
        Runnable runnable = this.g0;
        if (runnable != null) {
            am.r(runnable);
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
                rx6 d0 = rx6.d0(this.R);
                long j = this.F3;
                hw1 hw1Var = this.E3;
                d0.h2(j, (hw1Var == null || !hw1Var.x4) ? 0L : hw1Var.c(), this.P);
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
                lf4.f(e);
            }
            am.g2(this.D3);
            e02 e02Var = this.O3;
            if (e02Var != null) {
                e02Var.D0(0);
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
            this.Z0.setTranslationX(am.M(20.0f));
            this.Z0.setAlpha(0.0f);
            byte b = this.l7;
            SlideTextView slideTextView2 = this.Z1;
            if (b != 3) {
                slideTextView2.setTranslationX(am.M(20.0f));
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
            animatorSet3.playTogether(ObjectAnimator.ofFloat(this.R0, this.N4, 0.0f), ObjectAnimator.ofFloat(this.R0, this.P4, 0.0f), ObjectAnimator.ofFloat(this.a2, (Property<g02, Float>) property4, 1.0f), ObjectAnimator.ofFloat(this.a2, (Property<g02, Float>) property3, 1.0f), ObjectAnimator.ofFloat(this.Z0, (Property<l02, Float>) property, 0.0f), ObjectAnimator.ofFloat(this.Z0, (Property<l02, Float>) property2, 1.0f));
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
            nq0 nq0Var = this.m0;
            if (nq0Var != null) {
                animatorSet3.playTogether(ObjectAnimator.ofFloat(nq0Var, (Property<nq0, Float>) property4, f4), ObjectAnimator.ofFloat(this.m0, (Property<nq0, Float>) property3, f4), ObjectAnimator.ofFloat(this.m0, (Property<nq0, Float>) property2, f4));
            }
            AnimatorSet animatorSet4 = new AnimatorSet();
            animatorSet4.playTogether(ObjectAnimator.ofFloat(this.F0, (Property<az1, Float>) property2, k0() ? 1.0f : 0.0f), ObjectAnimator.ofFloat(this.f1, (Property<zx1, Float>) property2, 1.0f));
            if (!k0()) {
                animatorSet4.playTogether(ObjectAnimator.ofFloat(this.F0, this.R4, am.M(20.0f)));
            }
            if (z7) {
                animatorSet4.playTogether(ObjectAnimator.ofFloat(this.i1, (Property<sd9, Float>) property2, 0.0f));
                animatorSet4.playTogether(ObjectAnimator.ofFloat(this.h1, (Property<ca9, Float>) property2, 0.0f));
                animatorSet4.playTogether(ObjectAnimator.ofFloat(this.h1, (Property<ca9, Float>) property3, 0.0f));
                animatorSet4.playTogether(ObjectAnimator.ofFloat(this.h1, (Property<ca9, Float>) property4, 0.0f));
                animatorSet4.playTogether(ObjectAnimator.ofFloat(this.g1, (Property<zoc, Float>) property2, 0.0f));
            }
            if (this.y2 != null) {
                animatorSet4.playTogether(n(am.M(30.0f)), ObjectAnimator.ofFloat(this.y2, (Property<ky1, Float>) property2, 0.0f));
            }
            xwb xwbVar = this.e2;
            if (xwbVar != null) {
                animatorSet4.playTogether(ObjectAnimator.ofFloat(xwbVar, this.Q4, am.M(30.0f)), ObjectAnimator.ofFloat(this.e2, this.O4, 0.0f));
                ViewPropertyAnimator viewPropertyAnimator = this.f2;
                if (viewPropertyAnimator != null) {
                    viewPropertyAnimator.cancel();
                    this.f2 = null;
                }
                dy1 dy1Var = this.g2;
                this.k2 = 0.0f;
                animatorSet4.playTogether(ObjectAnimator.ofFloat(dy1Var, (Property<dy1, Float>) property2, 0.0f), ObjectAnimator.ofFloat(this.g2, (Property<dy1, Float>) property3, 0.5f), ObjectAnimator.ofFloat(this.g2, (Property<dy1, Float>) property4, 0.5f));
            }
            c12 c12Var = this.I7;
            if (c12Var != null) {
                c12Var.e(0, false, true);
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
                    lf4.f(e2);
                }
            }
            am.N3(this.D3);
            this.b4 = false;
            if (!this.l3) {
                this.l7 = i;
                return;
            }
            n02 n02Var3 = n02Var;
            this.S.b().P4(this.F3, getThreadMessageId());
            this.l3 = false;
            tz1 tz1Var2 = this.V0;
            if (tz1Var2 != null) {
                tz1Var2.setEnabled(true);
            }
            AnimatorSet animatorSet5 = this.i3;
            if (animatorSet5 != null) {
                z2 = animatorSet5.isRunning();
                hy1 hy1Var = this.c1;
                if (hy1Var != null) {
                    hy1Var.setScaleX(1.0f);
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
                        sd9 sd9Var = this.i1;
                        if (sd9Var != null) {
                            sd9Var.setVisibility(8);
                        }
                        zx1 zx1Var = this.f1;
                        if (zx1Var != null) {
                            zx1Var.setAlpha(1.0f);
                            this.f1.setVisibility(0);
                        }
                        ca9 ca9Var = this.h1;
                        if (ca9Var != null) {
                            ca9Var.setProgress(0.0f);
                            this.h1.i();
                        }
                        f3 = 1.0f;
                    } else {
                        zoc zocVar = this.g1;
                        if (zocVar != null) {
                            zocVar.setVisibility(8);
                            X0();
                        }
                        zx1 zx1Var2 = this.f1;
                        if (zx1Var2 != null) {
                            zx1Var2.setVisibility(0);
                            f3 = 1.0f;
                            this.f1.setAlpha(1.0f);
                        } else {
                            f3 = 1.0f;
                        }
                        sd9 sd9Var2 = this.i1;
                        if (sd9Var2 != null) {
                            sd9Var2.setVisibility(0);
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
                    ca9 ca9Var2 = this.h1;
                    if (ca9Var2 != null) {
                        ca9Var2.setAlpha(0.0f);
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
                        FrameLayout.LayoutParams layoutParams2 = new FrameLayout.LayoutParams(viewGroup.getMeasuredWidth() - (this.O2 == null ? j10.d(44.0f, this.K0.l(), 0) : 0), am.M(44.0f));
                        layoutParams2.gravity = 80;
                        layoutParams2.leftMargin = am.M(7.0f);
                        layoutParams2.rightMargin = am.M(7.0f);
                        this.b2.addView(this.f1, layoutParams2);
                        this.g1.setVisibility(8);
                    }
                    X0();
                    AnimatorSet animatorSet7 = new AnimatorSet();
                    if (z) {
                        this.i1.setAllowDraw(false);
                        ValueAnimator ofFloat = ValueAnimator.ofFloat(0.0f, 1.0f);
                        ofFloat.addUpdateListener(new yw1(this, b2));
                        ofFloat.addListener(new i(this));
                        ofFloat.setDuration(this.d1 ? 490L : this.J1 ? 560L : 580L);
                        if (this.J1 && !this.d1) {
                            ofFloat.setInterpolator(new LinearInterpolator());
                        }
                        AnimatorSet animatorSet8 = new AnimatorSet();
                        ObjectAnimator ofFloat2 = ObjectAnimator.ofFloat(this.a2, (Property<g02, Float>) property4, 0.0f);
                        ObjectAnimator ofFloat3 = ObjectAnimator.ofFloat(this.a2, (Property<g02, Float>) property3, 0.0f);
                        ObjectAnimator ofFloat4 = ObjectAnimator.ofFloat(this.Z0, (Property<l02, Float>) property2, 0.0f);
                        ObjectAnimator ofFloat5 = ObjectAnimator.ofFloat(this.Z0, (Property<l02, Float>) property, -am.M(20.0f));
                        ObjectAnimator ofFloat6 = ObjectAnimator.ofFloat(this.Z1, (Property<SlideTextView, Float>) property2, 0.0f);
                        ObjectAnimator ofFloat7 = ObjectAnimator.ofFloat(this.h1, (Property<ca9, Float>) property2, 1.0f);
                        ObjectAnimator ofFloat8 = ObjectAnimator.ofFloat(this.h1, (Property<ca9, Float>) property4, 1.0f);
                        ObjectAnimator ofFloat9 = ObjectAnimator.ofFloat(this.h1, (Property<ca9, Float>) property3, 1.0f);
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
                        ca9 ca9Var3 = this.h1;
                        if (ca9Var3 != null) {
                            ca9Var3.setAlpha(0.0f);
                            this.h1.setScaleX(0.0f);
                            this.h1.setScaleY(0.0f);
                        }
                        if (this.c1 != null) {
                            i8 = 1;
                            animatorSet8.playTogether(ObjectAnimator.ofFloat(this.a1, (Property<a, Float>) property2, 1.0f), ObjectAnimator.ofFloat(this.a1, (Property<a, Float>) property3, 1.0f), ObjectAnimator.ofFloat(this.a1, (Property<a, Float>) property4, 1.0f));
                            hy1 hy1Var2 = this.c1;
                            if (this.d1) {
                                n02Var3 = n02Var2;
                            }
                            hy1Var2.j(n02Var3, true);
                        } else {
                            i8 = 1;
                        }
                        nq0 nq0Var2 = this.m0;
                        if (nq0Var2 != null) {
                            float[] fArr = new float[i8];
                            fArr[0] = 0.0f;
                            ObjectAnimator ofFloat13 = ObjectAnimator.ofFloat(nq0Var2, (Property<nq0, Float>) property2, fArr);
                            nq0 nq0Var3 = this.m0;
                            float[] fArr2 = new float[i8];
                            fArr2[0] = 0.0f;
                            ObjectAnimator ofFloat14 = ObjectAnimator.ofFloat(nq0Var3, (Property<nq0, Float>) property3, fArr2);
                            nq0 nq0Var4 = this.m0;
                            float[] fArr3 = new float[i8];
                            fArr3[0] = 0.0f;
                            ObjectAnimator ofFloat15 = ObjectAnimator.ofFloat(nq0Var4, (Property<nq0, Float>) property4, fArr3);
                            Animator[] animatorArr2 = new Animator[3];
                            animatorArr2[0] = ofFloat13;
                            animatorArr2[i8] = ofFloat14;
                            animatorArr2[2] = ofFloat15;
                            animatorSet8.playTogether(animatorArr2);
                        }
                        animatorSet8.addListener(new xx1(this, (byte) 11));
                        boolean z8 = this.J1 && !this.d1;
                        animatorSet8.setDuration(z8 ? 120L : 150L);
                        animatorSet8.setStartDelay(z8 ? 0L : 150L);
                        if (this.d1) {
                            this.g1.setAlpha(0.0f);
                            c8 = 1;
                            c9 = 0;
                            animatorSet7.playTogether(ObjectAnimator.ofFloat(this.g1, (Property<zoc, Float>) property2, 1.0f));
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
                                float interpolation = r63.j.getInterpolation(Math.max(0.0f, ((f5 - 0.38f) - 0.25f) / 0.37f));
                                sd9 sd9Var3 = this.i1;
                                if (this.J1) {
                                    interpolation = 1.0f;
                                }
                                sd9Var3.setAlpha(interpolation);
                                this.i1.invalidate();
                            }
                        }
                        this.a2.setScaleY(0.0f);
                        this.a2.setScaleX(0.0f);
                        this.Z0.setAlpha(0.0f);
                        this.Z0.setTranslationX(-am.M(20.0f));
                        this.Z1.setAlpha(0.0f);
                        this.h1.setAlpha(1.0f);
                        this.h1.setScaleY(1.0f);
                        this.h1.setScaleX(1.0f);
                        this.N4.set(this.R0, valueOf);
                        this.P4.set(this.R0, valueOf);
                        this.F0.setAlpha(0.0f);
                        hy1 hy1Var3 = this.c1;
                        if (hy1Var3 != null) {
                            if (this.d1) {
                                n02Var3 = n02Var2;
                            }
                            hy1Var3.j(n02Var3, z);
                            this.a1.setAlpha(1.0f);
                            this.a1.setScaleX(1.0f);
                            this.a1.setScaleY(1.0f);
                        }
                        nq0 nq0Var5 = this.m0;
                        if (nq0Var5 != null) {
                            nq0Var5.setAlpha(0.0f);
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
                    hy1 hy1Var4 = this.c1;
                    if (hy1Var4 != null) {
                        hy1Var4.setVisibility(0);
                    }
                    this.Z2 = true;
                    X0();
                    ValueAnimator e0 = e0();
                    if (e0 != null) {
                        am.g3(new mx1(this, (byte) 20), 80L);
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
                        ofFloat16.setInterpolator(r63.g);
                        AnimatorSet animatorSet11 = this.i3;
                        Animator[] animatorArr4 = new Animator[i9];
                        animatorArr4[c3] = ofFloat16;
                        animatorSet11.playTogether(animatorArr4);
                        this.D2.f();
                    }
                    nq0 nq0Var6 = this.m0;
                    if (nq0Var6 != null) {
                        float[] fArr5 = new float[i9];
                        fArr5[c3] = 1.0f;
                        ObjectAnimator ofFloat17 = ObjectAnimator.ofFloat(nq0Var6, (Property<nq0, Float>) property4, fArr5);
                        nq0 nq0Var7 = this.m0;
                        float[] fArr6 = new float[i9];
                        fArr6[c3] = 1.0f;
                        ObjectAnimator ofFloat18 = ObjectAnimator.ofFloat(nq0Var7, (Property<nq0, Float>) property3, fArr6);
                        nq0 nq0Var8 = this.m0;
                        float[] fArr7 = new float[i9];
                        fArr7[c3] = 1.0f;
                        ObjectAnimator ofFloat19 = ObjectAnimator.ofFloat(nq0Var8, (Property<nq0, Float>) property2, fArr7);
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
                        l02 l02Var3 = this.Z0;
                        float[] fArr9 = new float[i9];
                        fArr9[c3] = 0.0f;
                        ObjectAnimator ofFloat21 = ObjectAnimator.ofFloat(l02Var3, (Property<l02, Float>) property2, fArr9);
                        l02 l02Var4 = this.Z0;
                        float[] fArr10 = new float[i9];
                        fArr10[c3] = -am.M(20.0f);
                        ObjectAnimator ofFloat22 = ObjectAnimator.ofFloat(l02Var4, (Property<l02, Float>) property, fArr10);
                        SlideTextView slideTextView6 = this.Z1;
                        float[] fArr11 = new float[i9];
                        fArr11[c3] = 0.0f;
                        ObjectAnimator ofFloat23 = ObjectAnimator.ofFloat(slideTextView6, (Property<SlideTextView, Float>) property2, fArr11);
                        SlideTextView slideTextView7 = this.Z1;
                        float[] fArr12 = new float[1];
                        fArr12[c3] = -am.M(20.0f);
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
                        dy1 dy1Var2 = this.g2;
                        if (dy1Var2 != null && dy1Var2.getVisibility() == 0) {
                            this.g2.setScaleX(0.5f);
                            this.g2.setScaleY(0.5f);
                        }
                        dy1 dy1Var3 = this.m2;
                        if (dy1Var3 != null && dy1Var3.getVisibility() == 0) {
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
                            animatorSet10.playTogether(ObjectAnimator.ofFloat(this.e2, this.O4, (M2() || this.W6) ? 0.0f : 1.0f), ObjectAnimator.ofFloat(this.e2, this.Q4, 0.0f));
                            animatorSet10.playTogether(z());
                            dy1 dy1Var4 = this.g2;
                            this.k2 = 1.0f;
                            r382 = true;
                            animatorSet10.playTogether(ObjectAnimator.ofFloat(dy1Var4, (Property<dy1, Float>) property2, 1.0f), ObjectAnimator.ofFloat(this.g2, (Property<dy1, Float>) property3, 1.0f), ObjectAnimator.ofFloat(this.g2, (Property<dy1, Float>) property4, 1.0f));
                        } else {
                            z5 = false;
                            r382 = true;
                        }
                        c12 c12Var2 = this.I7;
                        boolean z9 = z5;
                        int i10 = r382;
                        if (c12Var2 != null) {
                            c12Var2.e(z9 ? 1 : 0, z9, i10);
                        }
                        dy1 dy1Var5 = this.m2;
                        if (dy1Var5 != null) {
                            float[] fArr13 = new float[i10];
                            fArr13[z9 ? 1 : 0] = 1.0f;
                            ObjectAnimator ofFloat25 = ObjectAnimator.ofFloat(dy1Var5, (Property<dy1, Float>) property3, fArr13);
                            dy1 dy1Var6 = this.m2;
                            float[] fArr14 = new float[i10];
                            fArr14[z9 ? 1 : 0] = 1.0f;
                            ObjectAnimator ofFloat26 = ObjectAnimator.ofFloat(dy1Var6, (Property<dy1, Float>) property4, fArr14);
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
                            hy1 hy1Var5 = this.c1;
                            if (this.d1) {
                                n02Var3 = n02Var2;
                            }
                            hy1Var5.j(n02Var3, i10);
                        }
                        ky1 ky1Var = this.y2;
                        if (ky1Var != null) {
                            float[] fArr18 = new float[i10];
                            fArr18[0] = this.W6 ? 0.0f : 1.0f;
                            ObjectAnimator ofFloat30 = ObjectAnimator.ofFloat(ky1Var, (Property<ky1, Float>) property2, fArr18);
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
                            animatorSet13.playTogether(ObjectAnimator.ofFloat(this.e2, this.Q4, 0.0f), ObjectAnimator.ofFloat(this.e2, this.O4, (M2() || this.W6) ? 0.0f : 1.0f));
                            animatorSet13.playTogether(z());
                            dy1 dy1Var7 = this.g2;
                            this.k2 = 1.0f;
                            z4 = false;
                            animatorSet13.playTogether(ObjectAnimator.ofFloat(dy1Var7, (Property<dy1, Float>) property2, 1.0f), ObjectAnimator.ofFloat(this.g2, (Property<dy1, Float>) property3, 1.0f), ObjectAnimator.ofFloat(this.g2, (Property<dy1, Float>) property4, 1.0f));
                        } else {
                            z4 = false;
                            r38 = true;
                        }
                        c12 c12Var3 = this.I7;
                        boolean z10 = z4;
                        int i11 = r38;
                        if (c12Var3 != null) {
                            c12Var3.e(z10 ? 1 : 0, z10, i11);
                        }
                        ky1 ky1Var2 = this.y2;
                        if (ky1Var2 != null) {
                            float[] fArr19 = new float[i11];
                            fArr19[z10 ? 1 : 0] = this.W6 ? 0.0f : 1.0f;
                            ObjectAnimator ofFloat31 = ObjectAnimator.ofFloat(ky1Var2, (Property<ky1, Float>) property2, fArr19);
                            ValueAnimator n2 = n(0.0f);
                            Animator[] animatorArr13 = new Animator[2];
                            animatorArr13[z10 ? 1 : 0] = ofFloat31;
                            animatorArr13[i11] = n2;
                            animatorSet13.playTogether(animatorArr13);
                        }
                        animatorSet13.setDuration(150L);
                        animatorSet13.setStartDelay(110L);
                        animatorSet13.addListener(new xx1(this, (byte) 12));
                        AnimatorSet animatorSet14 = this.i3;
                        Animator[] animatorArr14 = new Animator[i11];
                        animatorArr14[0] = animatorSet13;
                        animatorSet14.playTogether(animatorArr14);
                    }
                    animatorSet10.setDuration(150L);
                    animatorSet10.setStartDelay(this.D1 ? 0L : 700L);
                    animatorSet12.setDuration(this.D1 ? 110L : valueAnimator != null ? 140L : 200L);
                    animatorSet12.setStartDelay((this.D1 || valueAnimator != null) ? 0L : 200L);
                    if (valueAnimator == null || (l02Var2 = this.Z0) == null) {
                        i5 = 1;
                        c4 = 0;
                    } else {
                        l02Var2.animate().cancel();
                        this.Z0.setPivotX(0.0f);
                        this.Z0.setPivotY(r4.getHeight() / 2.0f);
                        AnimatorSet animatorSet15 = new AnimatorSet();
                        i5 = 1;
                        c4 = 0;
                        ObjectAnimator ofFloat32 = ObjectAnimator.ofFloat(this.Z0, (Property<l02, Float>) property2, 0.0f);
                        l02 l02Var5 = this.Z0;
                        animatorSet15.playTogether(ofFloat32, ObjectAnimator.ofFloat(l02Var5, (Property<l02, Float>) property, l02Var5.getTranslationX() - am.M(6.0f)), ObjectAnimator.ofFloat(this.Z0, (Property<l02, Float>) property3, 0.94f), ObjectAnimator.ofFloat(this.Z0, (Property<l02, Float>) property4, 0.94f));
                        animatorSet15.setDuration(140L);
                        animatorSet15.setInterpolator(r63.g);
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
                        ofFloat33.setInterpolator(r63.g);
                        i6 = 1;
                        c5 = 0;
                        this.i3.playTogether(valueAnimator);
                        AnimatorSet S2 = S2();
                        if (S2 != null) {
                            this.i3.playTogether(S2);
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
                        duration2.setInterpolator(r63.j);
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
                    hy1 hy1Var6 = this.c1;
                    if (hy1Var6 != null) {
                        hy1Var6.setVisibility(0);
                    }
                    AnimatorSet animatorSet18 = new AnimatorSet();
                    animatorSet18.playTogether(ObjectAnimator.ofFloat(this.R0, this.N4, 1.0f), ObjectAnimator.ofFloat(this.R0, this.P4, this.B0 ? 0.5f : 1.0f), ObjectAnimator.ofFloat(this.a2, (Property<g02, Float>) property4, 0.0f), ObjectAnimator.ofFloat(this.a2, (Property<g02, Float>) property3, 0.0f), ObjectAnimator.ofFloat(this.a1, (Property<a, Float>) property2, 1.0f));
                    l lVar6 = this.D2;
                    if (lVar6 != null) {
                        animatorSet18.playTogether(ObjectAnimator.ofFloat(lVar6, (Property<l, Float>) property2, 0.0f));
                        this.D2.f();
                    }
                    nq0 nq0Var9 = this.m0;
                    if (nq0Var9 != null) {
                        f2 = 1.0f;
                        animatorSet18.playTogether(ObjectAnimator.ofFloat(nq0Var9, (Property<nq0, Float>) property4, 1.0f), ObjectAnimator.ofFloat(this.m0, (Property<nq0, Float>) property3, 1.0f), ObjectAnimator.ofFloat(this.m0, (Property<nq0, Float>) property2, 1.0f));
                    } else {
                        f2 = 1.0f;
                    }
                    hy1 hy1Var7 = this.c1;
                    if (hy1Var7 != null) {
                        hy1Var7.setScaleX(f2);
                        this.c1.setScaleY(f2);
                        animatorSet18.playTogether(ObjectAnimator.ofFloat(this.a1, (Property<a, Float>) property2, f2));
                        hy1 hy1Var8 = this.c1;
                        if (this.d1) {
                            n02Var3 = n02Var2;
                        }
                        hy1Var8.j(n02Var3, true);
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
                        animatorSet18.playTogether(ObjectAnimator.ofFloat(this.e2, this.O4, (M2() || this.W6) ? 0.0f : 1.0f), ObjectAnimator.ofFloat(this.e2, this.Q4, 0.0f));
                        animatorSet18.playTogether(z());
                        dy1 dy1Var8 = this.g2;
                        this.k2 = 1.0f;
                        animatorSet18.playTogether(ObjectAnimator.ofFloat(dy1Var8, (Property<dy1, Float>) property2, 1.0f), ObjectAnimator.ofFloat(this.g2, (Property<dy1, Float>) property3, 1.0f), ObjectAnimator.ofFloat(this.g2, (Property<dy1, Float>) property4, 1.0f));
                    } else {
                        r9 = 0;
                        i7 = 1;
                    }
                    ?? r4 = this.I7;
                    if (r4 != 0) {
                        r4.e(r9, r9, i7);
                    }
                    ky1 ky1Var3 = this.y2;
                    if (ky1Var3 != null) {
                        float[] fArr24 = new float[i7];
                        fArr24[r9] = this.W6 ? 0.0f : 1.0f;
                        ObjectAnimator ofFloat35 = ObjectAnimator.ofFloat(ky1Var3, (Property<ky1, Float>) property2, fArr24);
                        ValueAnimator n3 = n(0.0f);
                        Animator[] animatorArr17 = new Animator[2];
                        animatorArr17[r9] = ofFloat35;
                        animatorArr17[i7] = n3;
                        animatorSet18.playTogether(animatorArr17);
                    }
                    animatorSet18.setDuration(150L);
                    animatorSet18.setStartDelay(200L);
                    AnimatorSet animatorSet19 = new AnimatorSet();
                    l02 l02Var6 = this.Z0;
                    float[] fArr25 = new float[i7];
                    fArr25[r9] = 0.0f;
                    ObjectAnimator ofFloat36 = ObjectAnimator.ofFloat(l02Var6, (Property<l02, Float>) property2, fArr25);
                    l02 l02Var7 = this.Z0;
                    float[] fArr26 = new float[i7];
                    fArr26[r9] = am.M(40.0f);
                    ObjectAnimator ofFloat37 = ObjectAnimator.ofFloat(l02Var7, (Property<l02, Float>) property, fArr26);
                    SlideTextView slideTextView8 = this.Z1;
                    float[] fArr27 = new float[i7];
                    fArr27[r9] = 0.0f;
                    ObjectAnimator ofFloat38 = ObjectAnimator.ofFloat(slideTextView8, (Property<SlideTextView, Float>) property2, fArr27);
                    SlideTextView slideTextView9 = this.Z1;
                    float[] fArr28 = new float[i7];
                    fArr28[r9] = am.M(40.0f);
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
                l02Var = this.Z0;
                if (l02Var != null) {
                    l02Var.b();
                }
            }
            float f6 = 0.5f;
            hy1 hy1Var9 = this.c1;
            if (hy1Var9 != null) {
                hy1Var9.setVisibility(0);
            }
            AnimatorSet animatorSet20 = this.i3;
            ObjectAnimator ofFloat42 = ObjectAnimator.ofFloat(this.R0, this.N4, 1.0f);
            by1 by1Var = this.R0;
            yx1 yx1Var = this.P4;
            if (!this.B0) {
                f6 = 1.0f;
            }
            ObjectAnimator ofFloat43 = ObjectAnimator.ofFloat(by1Var, yx1Var, f6);
            ObjectAnimator ofFloat44 = ObjectAnimator.ofFloat(this.a2, (Property<g02, Float>) property4, 0.0f);
            ObjectAnimator ofFloat45 = ObjectAnimator.ofFloat(this.a2, (Property<g02, Float>) property3, 0.0f);
            ObjectAnimator ofFloat46 = ObjectAnimator.ofFloat(this.C2, this.j4, 0.0f);
            ObjectAnimator ofFloat47 = ObjectAnimator.ofFloat(this.C2, this.k4, 0.0f);
            ObjectAnimator ofFloat48 = ObjectAnimator.ofFloat(this.a1, (Property<a, Float>) property2, 1.0f);
            ObjectAnimator ofFloat49 = ObjectAnimator.ofFloat(this.Z0, (Property<l02, Float>) property2, 0.0f);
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
            nq0 nq0Var10 = this.m0;
            if (nq0Var10 != null) {
                AnimatorSet animatorSet21 = this.i3;
                float[] fArr30 = new float[i2];
                f = 1.0f;
                fArr30[c2] = 1.0f;
                ObjectAnimator ofFloat54 = ObjectAnimator.ofFloat(nq0Var10, (Property<nq0, Float>) property4, fArr30);
                nq0 nq0Var11 = this.m0;
                float[] fArr31 = new float[i2];
                fArr31[c2] = 1.0f;
                ObjectAnimator ofFloat55 = ObjectAnimator.ofFloat(nq0Var11, (Property<nq0, Float>) property3, fArr31);
                nq0 nq0Var12 = this.m0;
                float[] fArr32 = new float[i2];
                fArr32[c2] = 1.0f;
                ObjectAnimator ofFloat56 = ObjectAnimator.ofFloat(nq0Var12, (Property<nq0, Float>) property2, fArr32);
                Animator[] animatorArr20 = new Animator[3];
                animatorArr20[c2] = ofFloat54;
                animatorArr20[i2] = ofFloat55;
                animatorArr20[2] = ofFloat56;
                animatorSet21.playTogether(animatorArr20);
            } else {
                f = 1.0f;
            }
            hy1 hy1Var10 = this.c1;
            if (hy1Var10 != null) {
                hy1Var10.setScaleX(f);
                this.c1.setScaleY(f);
                i3 = 1;
                this.i3.playTogether(ObjectAnimator.ofFloat(this.a1, (Property<a, Float>) property2, f));
                this.c1.j(this.d1 ? n02Var2 : n02Var3, true);
            } else {
                i3 = 1;
            }
            if (this.y2 != null) {
                AnimatorSet animatorSet22 = this.i3;
                ValueAnimator n4 = n(0.0f);
                ky1 ky1Var4 = this.y2;
                float[] fArr33 = new float[i3];
                fArr33[0] = 1.0f;
                ObjectAnimator ofFloat57 = ObjectAnimator.ofFloat(ky1Var4, (Property<ky1, Float>) property2, fArr33);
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
                this.i3.playTogether(ObjectAnimator.ofFloat(this.e2, this.Q4, 0.0f), ObjectAnimator.ofFloat(this.e2, this.O4, M2() ? 0.0f : 1.0f));
                this.i3.playTogether(z());
                AnimatorSet animatorSet23 = this.i3;
                dy1 dy1Var9 = this.g2;
                this.k2 = 1.0f;
                animatorSet23.playTogether(ObjectAnimator.ofFloat(dy1Var9, (Property<dy1, Float>) property2, 1.0f), ObjectAnimator.ofFloat(this.g2, (Property<dy1, Float>) property3, 1.0f), ObjectAnimator.ofFloat(this.g2, (Property<dy1, Float>) property4, 1.0f));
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
            l02Var = this.Z0;
            if (l02Var != null) {
            }
        }
        this.O3.c();
        F2();
        this.l7 = i;
        s0();
        if (this.l1) {
            x2(this.k7);
        }
    }

    public final zz1 C() {
        az1 az1Var = this.F0;
        CharSequence[] charSequenceArr = {am.p1(az1Var == null ? "" : az1Var.getTextToUse())};
        ArrayList Y = rx6.d0(this.R).Y(charSequenceArr, true, true);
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

    public final kp3 C0() {
        kp3 kp3Var = this.j1;
        if (kp3Var != null) {
            return kp3Var;
        }
        kp3 kp3Var2 = new kp3(getContext(), new d(this));
        this.j1 = kp3Var2;
        return kp3Var2;
    }

    public final void C1(SpannableStringBuilder spannableStringBuilder, boolean z, int i, int i2) {
        if (this.F0 == null) {
            return;
        }
        SpannableStringBuilder spannableStringBuilder2 = new SpannableStringBuilder(spannableStringBuilder);
        ay3.m(spannableStringBuilder2, this.F0.getPaint().getFontMetricsInt(), false, null, 0);
        an[] anVarArr = (an[]) spannableStringBuilder2.getSpans(0, spannableStringBuilder2.length(), an.class);
        if (anVarArr != null) {
            for (an anVar : anVarArr) {
                anVar.applyFontMetrics(this.F0.getPaint().getFontMetricsInt(), pm.f());
            }
        }
        p99.c(spannableStringBuilder2);
        U();
        setFieldText(spannableStringBuilder2);
        E1(z, i, i2, 0L, true);
    }

    public final void C2() {
        int I0 = I0(jwb.ag);
        int I02 = I0(jwb.Je);
        int I03 = I0(jwb.Vf);
        ca9 ca9Var = this.h1;
        if (ca9Var != null) {
            ca9Var.h(I0, "Cup Red");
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
        on0 on0Var = this.K7;
        ab4 ab4Var = this.J7;
        if (z) {
            f = ab4Var.h ? ab4Var.g : ab4Var.f;
            f2 = on0Var.f ? 1.0f : 0.0f;
        } else {
            f = ab4Var.f;
            f2 = on0Var.e;
        }
        return ((this.v2 != null ? r2.getMeasuredHeight() : 0) * f2) + f;
    }

    public final dwc D0() {
        dwc dwcVar = this.r1;
        if (dwcVar != null) {
            return dwcVar;
        }
        dwc dwcVar2 = new dwc(getContext(), new c(this));
        this.r1 = dwcVar2;
        return dwcVar2;
    }

    /* JADX WARN: Code restructure failed: missing block: B:35:0x006e, code lost:
    
        if (r7 == false) goto L37;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public boolean D1() {
        oc b;
        kp3 kp3Var = this.j1;
        byte b2 = 0;
        if (kp3Var != null && kp3Var.r == 4) {
            return false;
        }
        boolean z = this.B6;
        hw1 hw1Var = this.E3;
        if (!z) {
            if (this.A6) {
                return true;
            }
            if (this.F0 != null && this.O2 == null && !this.s2 && !c() && ((hw1Var == null || !hw1Var.z()) && (b = pc.b(this.R, l())) != null)) {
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
                    og2 og2Var = new og2(this, obj, b3);
                    TLRPC.TL_textWithEntities tL_textWithEntities = new TLRPC.TL_textWithEntities();
                    CharSequence[] charSequenceArr = {spannableStringBuilder};
                    tL_textWithEntities.entities = rx6.d0(i).Y(charSequenceArr, true, true);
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
                    this.z6 = ConnectionsManager.getInstance(i).sendRequestTyped(tL_messages_composeMessageWithAI, new sc(b2), new c(og2Var, b3));
                    return true;
                }
            }
        }
        boolean z2 = this.s2;
        ewb ewbVar = this.K4;
        if (z2 && !djc.h(this.R).p()) {
            ko9.s0(ewbVar, getContext(), new mx1(this, (byte) 15), new mx1(this, (byte) 16));
            return true;
        }
        if (!c()) {
            return E1(true, 0, 0, 0L, true);
        }
        ck.I(this.D3, hw1Var.a(), new my1(this, (byte) 3), ewbVar);
        return true;
    }

    public final void D2() {
        mr9 mr9Var = this.r2;
        if (mr9Var != null) {
            boolean z = this.s2;
            boolean z2 = this.t2 != null && this.O2 == null;
            this.s2 = z2;
            jy1 jy1Var = this.K0;
            ImageView imageView = this.S0;
            by1 by1Var = this.R0;
            if (z2) {
                mr9Var.setResourcesProvider(this.K4);
                this.r2.set(this.t2);
                this.r2.setVisibility(0);
                az1 az1Var = this.F0;
                if (az1Var != null) {
                    az1Var.setVisibility(8);
                }
                by1Var.setVisibility(8);
                imageView.setVisibility(0);
                jy1Var.setLocked(!djc.h(this.R).p());
            } else {
                mr9Var.setVisibility(8);
                az1 az1Var2 = this.F0;
                if (az1Var2 != null) {
                    az1Var2.setVisibility(0);
                }
                by1Var.setVisibility(0);
                imageView.setVisibility(8);
                jy1Var.setLocked(false);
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
        hw1 hw1Var = this.E3;
        if (hw1Var == null || hw1Var.z() || this.k6) {
            return false;
        }
        kp3 kp3Var = this.j1;
        if (kp3Var == null || !kp3Var.q()) {
            return this.s2 ? this.t2 != null : (this.Q3 != null || (az1Var = this.F0) == null || (text = az1Var.getText()) == null || TextUtils.isEmpty(text.toString().trim())) ? false : true;
        }
        return false;
    }

    /*  JADX ERROR: JadxRuntimeException in pass: IfRegionVisitor
        jadx.core.utils.exceptions.JadxRuntimeException: Can't remove SSA var: r11v37 org.telegram.ui.Components.ChatActivityEnterView, still in use, count: 2, list:
          (r11v37 org.telegram.ui.Components.ChatActivityEnterView) from 0x00ee: INVOKE 
          (r11v37 org.telegram.ui.Components.ChatActivityEnterView)
          (wrap:bx1:0x00ea: CONSTRUCTOR 
          (r37v0 'this' org.telegram.ui.Components.ChatActivityEnterView A[IMMUTABLE_TYPE, THIS])
          (r38v0 boolean)
          (r39v0 int)
          (r40v0 int)
          (r41v0 long)
         A[MD:(org.telegram.ui.Components.ChatActivityEnterView, boolean, int, int, long):void (m), WRAPPED] (LINE:235) call: bx1.<init>(org.telegram.ui.Components.ChatActivityEnterView, boolean, int, int, long):void type: CONSTRUCTOR)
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
    /* JADX WARN: Type inference failed for: r3v9, types: [ca7, org.telegram.tgnet.TLRPC$WebPage] */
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
        boolean y = fi3.y(this.F3);
        ImageView imageView = this.x2;
        if (y) {
            TLRPC.Chat M0 = li7.s1(this.S.a).M0(Long.valueOf(-this.F3));
            this.V2 = li7.s1(this.R).Z3.getBoolean("silent_" + this.F3, false);
            z2 = ve2.T(M0) && (M0.creator || ((tL_chatAdminRights = M0.admin_rights) != null && tL_chatAdminRights.post_messages)) && !M0.megagroup;
            this.W2 = z2;
            if (imageView != null) {
                j63 j63Var = this.f0;
                if (j63Var == null) {
                    j63Var = new j63(getContext(), R.drawable.input_notify_on, jwb.Ll);
                    this.f0 = j63Var;
                }
                j63Var.a(this.V2, false);
                imageView.setImageDrawable(this.f0);
            } else {
                z2 = false;
            }
            xwb xwbVar = this.e2;
            if (xwbVar != null) {
                x2(xwbVar.getVisibility() == 0 ? 1 : 0);
            }
        } else {
            z2 = false;
        }
        boolean z3 = (this.O3 == null || c() || !this.O3.a0()) ? false : true;
        boolean z4 = (!z3 || this.A2 || this.u3) ? false : true;
        if (z4) {
            h0();
        }
        ky1 ky1Var = this.y2;
        if (ky1Var != null) {
            if ((ky1Var.getTag() != null && z4) || (this.y2.getTag() == null && !z4)) {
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
            ky1 ky1Var2 = this.y2;
            if (ky1Var2 != null) {
                if (z4) {
                    ky1Var2.setVisibility(0);
                }
                this.y2.setPivotX(am.M(24.0f));
                AnimatorSet animatorSet2 = new AnimatorSet();
                this.B2 = animatorSet2;
                animatorSet2.playTogether(ObjectAnimator.ofFloat(this.y2, (Property<ky1, Float>) View.ALPHA, z4 ? 1.0f : 0.0f), ObjectAnimator.ofFloat(this.y2, (Property<ky1, Float>) View.SCALE_X, z4 ? 1.0f : 0.1f), ObjectAnimator.ofFloat(this.y2, (Property<ky1, Float>) View.SCALE_Y, z4 ? 1.0f : 0.1f));
                this.B2.setDuration(180L);
                this.B2.addListener(new wx1(this, z4, (byte) 4));
                this.B2.start();
                return;
            }
            return;
        }
        ky1 ky1Var3 = this.y2;
        if (ky1Var3 == null) {
            if (imageView != null) {
                imageView.setVisibility(z2 ? 0 : 8);
                return;
            }
            return;
        }
        ky1Var3.setVisibility(z4 ? 0 : 8);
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
        G2(true);
    }

    public final wb2 F0() {
        for (ViewParent parent = getParent(); parent != null; parent = parent.getParent()) {
            if (parent instanceof wb2) {
                return (wb2) parent;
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

    public final void F2() {
        G2(true);
    }

    public final void G() {
        if (this.T2 && this.d1) {
            this.O3.S1(5, 0, this.P ? Integer.MAX_VALUE : 0, this.n7, 0L, true);
            this.n7 = 0L;
            this.K0.setEffect(0L);
        } else {
            this.O3.D0(0);
            MediaController.y().B0(0, 0, false, false);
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
        xl5 xl5Var = this.M;
        if (xl5Var == null) {
            return;
        }
        xl5Var.u(ay3.o(am.V2(jh6.a0(null, null, 2131743336, rjc.k(this.E3.i(), true))), this.M.getTextPaint().getFontMetricsInt(), 20, new uw1(this, (byte) 10)));
        xl5 xl5Var2 = this.M;
        xl5Var2.h = xl5.a(xl5Var2.getText(), this.M.getTextPaint());
    }

    public void G2(boolean z) {
        H2(false, z);
    }

    public final void H() {
        dy1 dy1Var;
        hw1 hw1Var;
        if (this.M != null || (dy1Var = this.z2) == null || dy1Var.getRight() == 0 || (hw1Var = this.E3) == null || !zk0.d(hw1Var.t8)) {
            return;
        }
        if (li7.s1(this.R).a4.getBoolean(Calendar.getInstance().get(1) + "bdayhint_" + hw1Var.a(), true)) {
            li7.s1(this.R).a4.edit().putBoolean(Calendar.getInstance().get(1) + "bdayhint_" + hw1Var.a(), false).apply();
            xl5 xl5Var = new xl5(getContext(), 3);
            this.M = xl5Var;
            xl5Var.r(13.0f);
            setHintGlass(this.M);
            this.M.q(true);
            G1();
            this.M.setPadding(am.M(12.0f), 0, am.M(12.0f), 0);
            this.M.p(1.0f, -((getWidth() - am.M(12.0f)) - ((this.z2.getMeasuredWidth() / 2.0f) + (this.z2.getX() + (this.e2.getX() + this.n2.getX())))));
            addView(this.M, b1f.d(-1, 200.0f, 48, 0.0f, -192.0f, 0.0f, 0.0f));
            xl5 xl5Var2 = this.M;
            xl5Var2.r0 = new mx1(this, (byte) 24);
            xl5Var2.d = 8000L;
            xl5Var2.w();
        }
    }

    public final boolean H0(float[] fArr) {
        jy1 jy1Var = this.K0;
        if (jy1Var != null && jy1Var.p0) {
            int[] iArr = new int[2];
            jy1Var.getLocationInWindow(iArr);
            iArr[0] = iArr[0] - Math.round(jy1Var.getTranslationX());
            iArr[1] = iArr[1] - Math.round(jy1Var.getTranslationY());
            View rootView = jy1Var.getRootView();
            if (rootView == null || rootView.getWidth() <= 0 || ((iArr[0] + jy1Var.k0) - jy1Var.m0 <= rootView.getWidth() && iArr[0] + jy1Var.k0 + jy1Var.m0 >= 0.0f)) {
                fArr[0] = iArr[0] + jy1Var.k0;
                fArr[1] = iArr[1] + jy1Var.l0;
                fArr[2] = jy1Var.m0;
                fArr[3] = r4 + jy1Var.n0;
                fArr[4] = r0 + jy1Var.o0;
                return true;
            }
        }
        return false;
    }

    public final void H1(vn6 vn6Var, boolean z) {
        this.z7 = vn6Var;
        if (vn6Var.m() == 1 && ((TL_bots.BotInfo) vn6Var.n(0)).user_id == this.F3) {
            TL_bots.BotInfo botInfo = (TL_bots.BotInfo) vn6Var.n(0);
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
        mq0 mq0Var = this.o0;
        if (mq0Var != null) {
            mq0Var.E(vn6Var);
        }
        r2(z);
        N(z);
    }

    public final void H2(boolean z, boolean z2) {
        TLRPC.Chat chat;
        TLRPC.Peer peer;
        float f;
        float f2;
        float f3;
        az1 az1Var;
        ufa ufaVar;
        ufa ufaVar2;
        AnimatorSet animatorSet;
        zx1 zx1Var;
        if (this.O3 != null) {
            c0();
            if (this.S7) {
                peer = this.O3.j();
                chat = null;
            } else {
                TLRPC.Chat M0 = li7.s1(this.R).M0(Long.valueOf(-this.F3));
                TLRPC.ChatFull N0 = li7.s1(this.R).N0(-this.F3);
                TLRPC.Peer peer2 = N0 != null ? N0.default_send_as : null;
                chat = M0;
                peer = peer2;
            }
            if (peer == null && this.O3.w() != null && !this.O3.w().peers.isEmpty()) {
                peer = this.O3.w().peers.get(0).peer;
            }
            hw1 hw1Var = this.E3;
            boolean z3 = (z || peer == null || (this.O3.w() != null && this.O3.w().peers.size() <= 1) || S0() || W0() || (((animatorSet = this.i3) != null && animatorSet.isRunning() && !this.Y5) || (((zx1Var = this.f1) != null && zx1Var.getVisibility() == 0) || ((!this.S7 && ((ve2.V(chat) && !ve2.k(chat)) || ve2.p0(chat))) || (hw1Var != null && hw1Var.g4 == 9))))) ? false : true;
            if (z3) {
                i0();
            }
            if (peer != null) {
                long j = peer.channel_id;
                int i = this.R;
                if (j != 0) {
                    TLRPC.Chat M02 = li7.s1(i).M0(Long.valueOf(peer.channel_id));
                    if (M02 != null && (ufaVar2 = this.q0) != null) {
                        ufaVar2.setAvatar(M02);
                        this.q0.setContentDescription(jh6.a0(null, null, 2131754771, M02.title));
                    }
                } else {
                    TLRPC.User X1 = li7.s1(i).X1(Long.valueOf(peer.user_id));
                    if (X1 != null && (ufaVar = this.q0) != null) {
                        ufaVar.setAvatar(X1);
                        this.q0.setContentDescription(jh6.a0(null, null, 2131754771, px2.m(0, X1.first_name, X1.last_name)));
                    }
                }
            }
            ufa ufaVar3 = this.q0;
            boolean z4 = ufaVar3 != null && ufaVar3.getVisibility() == 0;
            int M = am.M(2.0f);
            float f4 = 1.0f;
            if (z3) {
                f = 0.0f;
            } else {
                f = 1.0f;
                f4 = 0.0f;
            }
            ufa ufaVar4 = this.q0;
            if (ufaVar4 != null) {
                ViewGroup.MarginLayoutParams marginLayoutParams = (ViewGroup.MarginLayoutParams) ufaVar4.getLayoutParams();
                ufa ufaVar5 = this.q0;
                if (z3) {
                    f3 = ((-ufaVar5.getLayoutParams().width) - marginLayoutParams.leftMargin) - M;
                    f2 = 0.0f;
                } else {
                    f2 = ((-ufaVar5.getLayoutParams().width) - marginLayoutParams.leftMargin) - M;
                    f3 = 0.0f;
                }
            } else {
                f2 = 0.0f;
                f3 = 0.0f;
            }
            if (z4 != z3) {
                ufa ufaVar6 = this.q0;
                ValueAnimator valueAnimator = ufaVar6 == null ? null : (ValueAnimator) ufaVar6.getTag();
                if (valueAnimator != null) {
                    valueAnimator.cancel();
                    this.q0.setTag(null);
                }
                by1 by1Var = this.R0;
                if (!z3 && this.q0 != null && k0() && this.u3 && (az1Var = this.F0) != null && z2) {
                    float translationX = this.F0.getTranslationX() + az1Var.getLeft();
                    float translationX2 = by1Var.getTranslationX() + by1Var.getLeft();
                    this.q0.setVisibility(8);
                    this.q0.setTranslationX(0.0f);
                    this.q0.setAlpha(0.0f);
                    az1 az1Var2 = this.F0;
                    az1Var2.getViewTreeObserver().addOnPreDrawListener(new oz1(this, az1Var2, translationX, translationX2));
                    return;
                }
                if ((this.S7 || (hw1Var != null && hw1Var.b7() == 0 && hw1Var.g6)) && z2) {
                    ValueAnimator duration = ValueAnimator.ofFloat(0.0f, 1.0f).setDuration(150L);
                    ufa ufaVar7 = this.q0;
                    if (ufaVar7 != null) {
                        ufaVar7.setTranslationX(f3);
                    }
                    this.H = f3;
                    z2();
                    float f5 = f2;
                    float f6 = f4;
                    float f7 = f3;
                    duration.addUpdateListener(new tm(this, f7, f5, f, f6, (byte) 2));
                    duration.addListener(new pz1(this, z3, f, f7, f6, f5));
                    duration.start();
                    ufa ufaVar8 = this.q0;
                    if (ufaVar8 != null) {
                        ufaVar8.setTag(duration);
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
                ufa ufaVar9 = this.q0;
                if (ufaVar9 != null) {
                    ufaVar9.setVisibility(z5 ? 0 : 8);
                    this.q0.setTranslationX(f9);
                }
                float f10 = z5 ? f9 : 0.0f;
                by1Var.setTranslationX(f10);
                this.H = f10;
                z2();
                ufa ufaVar10 = this.q0;
                if (ufaVar10 != null) {
                    ufaVar10.setAlpha(f8);
                    this.q0.setTag(null);
                }
            }
        }
    }

    public final int I0(int i) {
        if (i == jwb.Uf) {
            i = jwb.Pe;
        }
        ewb ewbVar = this.K4;
        return ewbVar != null ? ewbVar.j(i) : jwb.x0(null, i, false);
    }

    public final void I1(int i, boolean z, boolean z2) {
        this.d3 = i;
        if (this.e3 == z) {
            return;
        }
        this.e3 = z;
        r2(z2);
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
            x2(this.k7);
        }
        if (this.S7) {
            Y();
            boolean w = w();
            int i = this.R;
            if (w) {
                int[] iArr = li7.s1(i).W3;
                b = (iArr == null || iArr.length <= 2) ? 400 : iArr[2];
            } else {
                b = ql5.b(i, (int) starsPrice, 1);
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
                        this.c0.setTextColor(I0(i2 < 0 ? jwb.p7 : jwb.y6));
                        return;
                    }
                }
                NumberTextView numberTextView2 = this.c0;
                if (numberTextView2 != null) {
                    numberTextView2.animate().alpha(0.0f).scaleX(0.5f).scaleY(0.5f).setDuration(100L).setListener(new xx1(this, (byte) 3));
                }
            }
        }
    }

    public final void J() {
        az1 az1Var = this.F0;
        boolean z = ((az1Var != null && !TextUtils.isEmpty(az1Var.getText())) || this.o3 || this.Z3 || T0()) ? false : true;
        if (z) {
            X();
        }
        nq0 nq0Var = this.m0;
        if (nq0Var != null) {
            boolean z2 = nq0Var.f;
            if (z2 != z) {
                nq0Var.f = z;
                nq0Var.requestLayout();
                nq0Var.invalidate();
            }
            if (z2 != this.m0.f) {
                by1 by1Var = this.R0;
                Float valueOf = Float.valueOf(by1Var.getX());
                HashMap hashMap = this.C0;
                hashMap.put(by1Var, valueOf);
                az1 az1Var2 = this.F0;
                if (az1Var2 != null) {
                    hashMap.put(az1Var2, Float.valueOf(az1Var2.getX()));
                }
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
    public final void J1(ca7 ca7Var, boolean z, boolean z2) {
        TLRPC.TL_replyKeyboardMarkup tL_replyKeyboardMarkup;
        az1 az1Var;
        ca7 ca7Var2 = this.I3;
        if (ca7Var2 != null && ca7Var2 == this.b3 && ca7Var2 != ca7Var) {
            this.L3 = ca7Var;
            return;
        }
        ca7 ca7Var3 = this.b3;
        if (ca7Var3 != null) {
            if (ca7Var3 == ca7Var) {
                return;
            }
        } else if (ca7Var == null) {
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
        this.b3 = ca7Var;
        if (ca7Var != null) {
            TLRPC.ReplyMarkup replyMarkup = ca7Var.k.reply_markup;
            if (replyMarkup instanceof TLRPC.TL_replyKeyboardMarkup) {
                tL_replyKeyboardMarkup = (TLRPC.TL_replyKeyboardMarkup) replyMarkup;
                this.c3 = tL_replyKeyboardMarkup;
                qz1 qz1Var2 = this.w2;
                Point point = am.q;
                qz1Var2.setPanelHeight(point.x <= point.y ? this.n3 : this.m3);
                if (this.c3 == null) {
                    SharedPreferences sharedPreferences = li7.s1(this.R).a4;
                    if (this.b3 != this.I3 && ca7Var != null) {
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
        Point point2 = am.q;
        qz1Var22.setPanelHeight(point2.x <= point2.y ? this.n3 : this.m3);
        if (this.c3 == null) {
        }
        r2(true);
    }

    /* JADX WARN: Code restructure failed: missing block: B:12:0x0056, code lost:
    
        if (((java.lang.Integer) ifa.B(r9.R).f.g(r9.F3, 0)).intValue() > 0) goto L15;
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
        am.r(this.I0);
        this.I0 = null;
        TLRPC.ChatFull chatFull = this.S2;
        if (chatFull != null && chatFull.slowmode_seconds != 0 && chatFull.slowmode_next_send_date <= currentTime) {
            boolean z = ((Integer) ifa.B(this.R).h.g(this.F3, 0)).intValue() > 0;
            if (!z) {
            }
            if (!ve2.N(li7.s1(this.S.a).M0(Long.valueOf(this.S2.id))) && !ve2.i0(this.S2)) {
                i = this.S2.slowmode_seconds;
                this.H0 = z ? ConnectionsManager.DEFAULT_DATACENTER_ID : 2147483646;
                if (this.H0 != 0 || i <= 0) {
                    this.H0 = 0;
                } else {
                    String i0 = am.i0(Math.max(1, i), false);
                    j02 j02Var = this.G0;
                    ((kua) j02Var.c).l(i0, false);
                    j02Var.invalidate();
                    e02 e02Var = this.O3;
                    if (e02Var != null) {
                        e02Var.e1(j02Var, ((kua) j02Var.c).getText(), false);
                    }
                    uw1 uw1Var = new uw1(this, (byte) 29);
                    this.I0 = uw1Var;
                    am.g3(uw1Var, 100L);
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
                li7.s1(this.S.a).e3(0, this.S2.id, true);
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
        hw1 hw1Var = this.E3;
        if (hw1Var == null) {
            return;
        }
        A2(hw1Var.e, hw1Var.t8);
    }

    public final boolean K0() {
        az1 az1Var = this.F0;
        return az1Var != null && az1Var.length() > 0;
    }

    public final void K1(ca7 ca7Var, String str, boolean z, boolean z2) {
        az1 az1Var;
        gfa b;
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
                    j02 j02Var = this.G0;
                    e02Var.e1(j02Var, ((kua) j02Var.c).getText(), true);
                    return;
                }
                return;
            }
            TLRPC.User X1 = (ca7Var == null || !fi3.y(this.F3)) ? null : li7.s1(this.S.a).X1(Long.valueOf(ca7Var.k.from_id.user_id));
            if ((this.d3 != 1 || z2) && X1 != null && X1.bot && !str.contains("@")) {
                Locale locale = Locale.US;
                b = gfa.b(ah4.y(str, "@", rjc.p(X1)), this.F3, this.I3, getThreadMessage(), null, false, null, null, null, true, 0, 0, null, false);
            } else {
                b = gfa.b(str, this.F3, this.I3, getThreadMessage(), null, false, null, null, null, true, 0, 0, null, false);
            }
            hw1 hw1Var = this.E3;
            b.K = hw1Var != null ? hw1Var.Y6() : null;
            b.O = this.n7;
            this.n7 = 0L;
            this.K0.setEffect(0L);
            u(b);
            ifa.B(this.R).q0(b);
            return;
        }
        String obj = az1Var.getText().toString();
        if (ca7Var != null && fi3.y(this.F3)) {
            user = li7.s1(this.S.a).X1(Long.valueOf(ca7Var.k.from_id.user_id));
        }
        TLRPC.User user2 = user;
        if ((this.d3 != 1 || z2) && user2 != null && user2.bot && !str.contains("@")) {
            Locale locale2 = Locale.US;
            str2 = ah4.y(str, "@", rjc.p(user2)) + " " + obj.replaceFirst("^/[a-zA-Z@\\d_]{1,255}(\\s|$)", "");
        } else {
            StringBuilder l = j10.l(str, " ");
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
            e02Var2.U0(this.F0.getText(), true, false);
        }
        if (this.o3 || this.U2 != -1) {
            return;
        }
        n1();
    }

    public final void K2() {
        jy1 jy1Var = this.K0;
        if (jy1Var == null) {
            return;
        }
        boolean z = this.J1 && this.T1 && !this.u3 && !u1();
        uw1 uw1Var = this.b6;
        am.r(uw1Var);
        if (z) {
            am.g3(uw1Var, 250L);
        } else {
            jy1Var.setIconDimmed(false);
        }
    }

    public final void L() {
        ewb ewbVar;
        BlendMode blendMode;
        int i = Build.VERSION.SDK_INT;
        dy1 dy1Var = this.g2;
        by1 by1Var = this.R0;
        boolean z = false;
        if (i < 29 || ((ewbVar = this.K4) == null ? !jwb.I.o() : !ewbVar.b())) {
            if (this.q7) {
                this.q7 = false;
                S1(by1Var, false, null);
                S1(dy1Var, false, null);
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
        this.o7.setAlpha(ru7.I2);
        this.o7.setColorFilter(new PorterDuffColorFilter(vo2.f(0.2f, -1, I0(jwb.Pe) | (-16777216)), PorterDuff.Mode.SRC_IN));
        this.p7.setAlpha(ru7.T1);
        this.q7 = true;
        S1(by1Var, true, this.o7);
        S1(dy1Var, true, this.o7);
        az1 az1Var = this.F0;
        if (az1Var != null && az1Var.length() == 0) {
            z = true;
        }
        S1(az1Var, z, this.p7);
    }

    public final void L0() {
        xl5 xl5Var = this.O;
        if (xl5Var != null) {
            xl5Var.f(true);
        }
        xl5 xl5Var2 = this.M;
        if (xl5Var2 != null) {
            xl5Var2.f(true);
        }
    }

    public final void L1(int i, long j) {
        boolean z;
        this.F3 = j;
        am.f3(new mx1(this, (byte) 1));
        if (this.R != i) {
            this.z4.e();
            ru7 f = ru7.f(this.R);
            int i2 = ru7.n2;
            f.n(this, i2);
            ru7 f2 = ru7.f(this.R);
            int i3 = ru7.q2;
            f2.n(this, i3);
            ru7 f3 = ru7.f(this.R);
            int i4 = ru7.r2;
            f3.n(this, i4);
            ru7 f4 = ru7.f(this.R);
            int i5 = ru7.o2;
            f4.n(this, i5);
            ru7 f5 = ru7.f(this.R);
            int i6 = ru7.Z5;
            f5.n(this, i6);
            ru7 f6 = ru7.f(this.R);
            int i7 = ru7.p2;
            f6.n(this, i7);
            ru7 f7 = ru7.f(this.R);
            int i8 = ru7.m2;
            f7.n(this, i8);
            ru7 f8 = ru7.f(this.R);
            int i9 = ru7.s;
            f8.n(this, i9);
            ru7 f9 = ru7.f(this.R);
            int i10 = ru7.t2;
            f9.n(this, i10);
            ru7 f10 = ru7.f(this.R);
            int i11 = ru7.v2;
            f10.n(this, i11);
            ru7 f11 = ru7.f(this.R);
            int i12 = ru7.g2;
            f11.n(this, i12);
            ru7 f12 = ru7.f(this.R);
            int i13 = ru7.B0;
            f12.n(this, i13);
            ru7 f13 = ru7.f(this.R);
            int i14 = ru7.K;
            f13.n(this, i14);
            ru7 f14 = ru7.f(this.R);
            int i15 = ru7.p1;
            f14.n(this, i15);
            ru7 f15 = ru7.f(this.R);
            int i16 = ru7.u2;
            f15.n(this, i16);
            ru7 f16 = ru7.f(this.R);
            int i17 = ru7.U2;
            f16.n(this, i17);
            ru7 f17 = ru7.f(this.R);
            int i18 = ru7.b3;
            f17.n(this, i18);
            ru7 f18 = ru7.f(this.R);
            int i19 = ru7.k5;
            f18.n(this, i19);
            ru7 f19 = ru7.f(this.R);
            int i20 = ru7.T3;
            f19.n(this, i20);
            this.R = i;
            this.S = k5.a(i);
            ru7.f(this.R).b(this, i2);
            ru7.f(this.R).b(this, i3);
            ru7.f(this.R).b(this, i4);
            ru7.f(this.R).b(this, i5);
            ru7.f(this.R).b(this, i6);
            ru7.f(this.R).b(this, i7);
            ru7.f(this.R).b(this, i8);
            ru7.f(this.R).b(this, i9);
            ru7.f(this.R).b(this, i10);
            ru7.f(this.R).b(this, i11);
            ru7.f(this.R).b(this, i12);
            ru7.f(this.R).b(this, i13);
            ru7.f(this.R).b(this, i14);
            ru7.f(this.R).b(this, i15);
            ru7.f(this.R).b(this, i16);
            ru7.f(this.R).b(this, i17);
            ru7.f(this.R).b(this, i18);
            ru7.f(this.R).b(this, i19);
            ru7.f(this.R).b(this, i20);
            z = true;
        } else {
            z = true;
        }
        this.A0 = z;
        if (fi3.y(this.F3)) {
            this.A0 = ve2.q(li7.s1(this.S.a).M0(Long.valueOf(-this.F3)));
        }
        E2(false);
        y2(false);
        P();
        K();
        w2(false);
        if (this.F0 != null) {
            hw1 hw1Var = this.E3;
            G2((hw1Var == null || !hw1Var.getFragmentBeginToShow()) ? false : z);
        }
    }

    public final long L2(String str, Runnable runnable) {
        long j;
        wo1 wo1Var;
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
                    wo1Var = new wo1((Object) this, str, (Object) runnable, (byte) 8);
                    if (j <= 0 || runnable == null) {
                        am.g3(wo1Var, j);
                        return j;
                    }
                    wo1Var.run();
                    return j;
                }
            }
            G();
            wo1Var = new wo1((Object) this, str, (Object) runnable, (byte) 8);
            if (j <= 0) {
            }
            am.g3(wo1Var, j);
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

    @Override // ava
    public final void M(int i, boolean z) {
        ca7 ca7Var;
        az1 az1Var;
        TLRPC.TL_replyKeyboardMarkup tL_replyKeyboardMarkup;
        boolean z2;
        int i2;
        int i3;
        pbd pbdVar;
        boolean z3 = false;
        if (this.G2 != 0) {
            this.A3 = i;
            this.B3 = z;
            this.o3 = i > 0;
            J();
            return;
        }
        if (i > am.M(50.0f) && this.o3 && !am.E) {
            if (z) {
                this.n3 = i;
                li7.d1().edit().putInt("kbd_height_land3", this.n3).commit();
            } else {
                this.m3 = i;
                li7.d1().edit().putInt("kbd_height", this.m3).commit();
            }
        }
        if (this.o3 && this.X0 && this.V0 == null) {
            this.X0 = false;
        }
        boolean T0 = T0();
        bva bvaVar = this.b2;
        hw1 hw1Var = this.E3;
        if (T0) {
            int i4 = z ? this.n3 : this.m3;
            if (hw1Var != null && hw1Var.getParentLayout() != null) {
                i4 -= ((ActionBarLayout) hw1Var.getParentLayout()).t(false);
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
                pbd pbdVar2 = this.H7;
                if (pbdVar2 != null && i4 > 0 && this.U2 == 1) {
                    ((tbd) pbdVar2).h(i4);
                }
            }
            if (view != null) {
                FrameLayout.LayoutParams layoutParams = (FrameLayout.LayoutParams) view.getLayoutParams();
                if (!this.p4 && !this.o4 && (((i2 = layoutParams.width) != (i3 = am.q.x) || layoutParams.height != i4) && ((pbdVar = this.H7) == null || i2 != -1 || layoutParams.height != -1))) {
                    if (pbdVar == null) {
                        layoutParams.width = i3;
                        layoutParams.height = i4;
                        view.setLayoutParams(layoutParams);
                    }
                    if (bvaVar != null) {
                        int i6 = this.p3;
                        this.p3 = layoutParams.height;
                        bvaVar.requestLayout();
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
                            this.W0.addListener(new xx1(this, z3 ? 1 : 0));
                            am.g3(this.M4, 50L);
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
        J();
        if (this.o3 && T0() && this.q4 == null) {
            h2(0, this.U2, true, true);
        } else if (!this.o3 && !T0() && (ca7Var = this.b3) != null && this.I3 != ca7Var && !J0() && !A() && !org.telegram.ui.ActionBar.e.hasSheets(hw1Var) && (((az1Var = this.F0) == null || TextUtils.isEmpty(az1Var.getText())) && (tL_replyKeyboardMarkup = this.c3) != null && !tL_replyKeyboardMarkup.rows.isEmpty())) {
            jb jbVar = bvaVar.I;
            if (jbVar.f) {
                jbVar.j();
            } else {
                jbVar.v = true;
            }
            h2(1, 1, false, true);
        }
        if (this.p3 != 0 && !(z2 = this.o3) && z2 != z4 && !T0()) {
            this.p3 = 0;
            bvaVar.requestLayout();
        }
        if (this.o3 && this.Z3) {
            this.Z3 = false;
            if (this.e4) {
                this.e4 = false;
                this.w2.setButtons(this.c3);
            }
            am.r(this.g4);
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
    public final void M1(ca7 ca7Var, x97 x97Var, boolean z) {
        float f;
        float f2;
        int i;
        zx1 zx1Var;
        CharSequence charSequence;
        CharSequence charSequence2;
        int i2;
        az1 az1Var;
        az1 az1Var2;
        zx1 zx1Var2;
        boolean z2;
        ky1 ky1Var;
        if (this.Q3 == null && this.T3 == null && this.O2 != ca7Var) {
            c0();
            byte b = 1;
            boolean z3 = this.O2 != null;
            this.O2 = ca7Var;
            this.P2 = z;
            zx1 zx1Var3 = this.p2;
            xwb xwbVar = this.e2;
            ImageView imageView = this.Q0;
            dy1 dy1Var = this.g2;
            a aVar = this.a1;
            if (ca7Var != null) {
                this.m7 = x97Var != null ? x97Var.j : ca7Var.k.invert_media;
                Z(false);
                this.u2.setOnClickListener(new xw1(this, (byte) 22));
                if (this.O2.r5()) {
                    long j = this.l5;
                    if (j > 0) {
                        this.u2.i(1, j, true);
                        this.u2.setLayoutParams(b1f.e(44, 44, 85));
                        this.u2.requestLayout();
                        zx1Var = zx1Var3;
                        this.u2.setOnLongClickListener(new s(this, ca7Var, x97Var, b));
                        this.u2.setVisibility(0);
                        this.u2.setScaleX(0.1f);
                        this.u2.setScaleY(0.1f);
                        this.u2.setAlpha(0.0f);
                        this.u2.animate().alpha(1.0f).scaleX(1.0f).scaleY(1.0f).setDuration(150L).setInterpolator(r63.f).start();
                        k5 k5Var = this.S;
                        if (z) {
                            this.d0 = li7.s1(k5Var.a).t1();
                            charSequence = this.O2.v;
                        } else {
                            this.d0 = li7.s1(k5Var.a).H0();
                            charSequence = this.O2.z;
                        }
                        if (charSequence == null) {
                            az1 az1Var3 = this.F0;
                            TextPaint paint = az1Var3 != null ? az1Var3.getPaint() : null;
                            if (paint == null) {
                                paint = new TextPaint();
                                paint.setTextSize(am.M(18.0f));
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
                        ca7 ca7Var2 = this.O2;
                        TLRPC.MessageMedia messageMedia = ca7Var2.k.media;
                        this.N3 = ((messageMedia instanceof TLRPC.TL_messageMediaWebPage) || !messageMedia.manual) && ((i2 = ca7Var2.D) == 0 || i2 == 19);
                        if (this.o3) {
                            ek1 ek1Var = new ek1(this, charSequence2, (byte) 29);
                            this.a0 = ek1Var;
                            am.g3(ek1Var, 200L);
                        } else {
                            ek1 ek1Var2 = this.a0;
                            if (ek1Var2 != null) {
                                am.r(ek1Var2);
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
                            layoutParams.rightMargin = am.M(4.0f);
                            this.F0.setLayoutParams(layoutParams);
                        }
                        zx1Var2 = this.f1;
                        if (zx1Var2 == null) {
                            FrameLayout.LayoutParams layoutParams2 = (FrameLayout.LayoutParams) zx1Var2.getLayoutParams();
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
                        xwbVar.setVisibility(8);
                        if (dy1Var != null) {
                            this.k2 = 0.0f;
                            dy1Var.setAlpha(0.0f);
                            dy1Var.setScaleX(0.5f);
                            dy1Var.setScaleY(0.5f);
                        }
                        zx1Var.setVisibility(8);
                        ky1Var = this.y2;
                        if (ky1Var != null) {
                            ky1Var.setVisibility(8);
                        }
                    }
                }
                zx1Var = zx1Var3;
                this.u2.i(1, 0L, true);
                this.u2.setLayoutParams(b1f.e(44, 44, 85));
                this.u2.requestLayout();
                this.u2.setOnLongClickListener(new s(this, ca7Var, x97Var, b));
                this.u2.setVisibility(0);
                this.u2.setScaleX(0.1f);
                this.u2.setScaleY(0.1f);
                this.u2.setAlpha(0.0f);
                this.u2.animate().alpha(1.0f).scaleX(1.0f).scaleY(1.0f).setDuration(150L).setInterpolator(r63.f).start();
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
                ca7 ca7Var22 = this.O2;
                TLRPC.MessageMedia messageMedia2 = ca7Var22.k.media;
                this.N3 = ((messageMedia2 instanceof TLRPC.TL_messageMediaWebPage) || !messageMedia2.manual) && ((i2 = ca7Var22.D) == 0 || i2 == 19);
                if (this.o3) {
                }
                az1Var = this.F0;
                if (az1Var != null) {
                }
                n1();
                az1Var2 = this.F0;
                if (az1Var2 != null) {
                }
                zx1Var2 = this.f1;
                if (zx1Var2 == null) {
                }
                getSendButtonInternal().setVisibility(8);
                setSlowModeButtonVisible(z2);
                imageView.setVisibility(8);
                aVar.setVisibility(8);
                xwbVar.setVisibility(8);
                if (dy1Var != null) {
                }
                zx1Var.setVisibility(8);
                ky1Var = this.y2;
                if (ky1Var != null) {
                }
            } else {
                ek1 ek1Var3 = this.a0;
                if (ek1Var3 != null) {
                    am.r(ek1Var3);
                    this.a0 = null;
                }
                jy1 jy1Var = this.u2;
                if (jy1Var != null) {
                    jy1Var.setVisibility(8);
                }
                this.d0 = -1;
                this.O3.l();
                zx1Var3.setVisibility(0);
                imageView.setScaleX(0.1f);
                imageView.setScaleY(0.1f);
                imageView.setAlpha(0.0f);
                imageView.setVisibility(8);
                int i3 = this.H0;
                j02 j02Var = this.G0;
                if (i3 <= 0 || c()) {
                    getSendButtonInternal().setScaleX(0.1f);
                    getSendButtonInternal().setScaleY(0.1f);
                    getSendButtonInternal().setAlpha(0.0f);
                    getSendButtonInternal().setVisibility(8);
                    j02Var.setScaleX(0.1f);
                    j02Var.setScaleY(0.1f);
                    j02Var.setAlpha(0.0f);
                    setSlowModeButtonVisible(false);
                    f = 1.0f;
                    xwbVar.setScaleX(1.0f);
                    this.F = 1.0f;
                    q2();
                    xwbVar.setVisibility(0);
                    if (dy1Var != null) {
                        this.k2 = 1.0f;
                        dy1Var.setAlpha(1.0f);
                        dy1Var.setScaleX(1.0f);
                        dy1Var.setScaleY(1.0f);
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
                        j02Var.setScaleX(0.1f);
                        j02Var.setScaleY(0.1f);
                        f2 = 0.0f;
                        j02Var.setAlpha(0.0f);
                        setSlowModeButtonVisible(false);
                        i = 8;
                    } else {
                        f2 = 0.0f;
                        getSendButtonInternal().setScaleX(0.1f);
                        getSendButtonInternal().setScaleY(0.1f);
                        getSendButtonInternal().setAlpha(0.0f);
                        i = 8;
                        getSendButtonInternal().setVisibility(8);
                        j02Var.setScaleX(1.0f);
                        j02Var.setScaleY(1.0f);
                        j02Var.setAlpha(1.0f);
                        setSlowModeButtonVisible(true);
                    }
                    xwbVar.setScaleX(0.01f);
                    this.F = f2;
                    q2();
                    xwbVar.setVisibility(i);
                    if (dy1Var != null) {
                        this.k2 = f2;
                        dy1Var.setAlpha(f2);
                        dy1Var.setScaleX(0.5f);
                        dy1Var.setScaleY(0.5f);
                    }
                    aVar.setScaleX(0.1f);
                    aVar.setScaleY(0.1f);
                    aVar.setAlpha(f2);
                    aVar.setVisibility(i);
                    f = 1.0f;
                }
                h0();
                ky1 ky1Var2 = this.y2;
                if (ky1Var2 != null && ky1Var2.getTag() != null) {
                    this.y2.setScaleX(f);
                    this.y2.setScaleY(f);
                    this.y2.setAlpha(f);
                    this.y2.setVisibility(0);
                }
                hw1 hw1Var = this.E3;
                if (hw1Var != null) {
                    hw1Var.H5 = null;
                    hw1Var.Y5 = null;
                    ga7 ga7Var = hw1Var.x5;
                    if (ga7Var != null) {
                        ga7Var.e(this.R, null, "", null, null, null);
                    }
                    this.M3 = null;
                    this.N3 = true;
                    hw1Var.E6();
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
                    this.O3.Z1();
                }
                x2(1);
            }
            w2(true);
            G2(true);
            u2();
            D2();
        }
    }

    public final boolean M2() {
        az1 az1Var;
        if (this.R6) {
            return true;
        }
        if (this.s1 && ((az1Var = this.F0) == null || az1Var.length() == 0)) {
            this.s1 = false;
        }
        return this.s1;
    }

    public final void N(boolean z) {
        ca7 ca7Var;
        boolean z2 = this.F3 < 0 && this.L4 && this.O2 == null && (x64.g(this.R).e(getEditText() != null ? getEditText().toString() : null, this.z7) > 0 || ((ca7Var = this.I3) != null && ca7.d3(ca7Var.k)));
        on0 on0Var = this.M7;
        boolean z3 = on0Var.f != z2;
        on0Var.a(z2, z);
        jy1 jy1Var = this.K0;
        if (jy1Var != null) {
            jy1Var.y = z2;
            jy1Var.invalidate();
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
                    li7.s1(this.R).a4.edit().putInt("closed_botkeyboard_" + getTopicKeyString(), this.b3.f1()).apply();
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
        n02 n02Var;
        az1 az1Var;
        zx1 zx1Var;
        by1 by1Var = this.R0;
        if (by1Var != null) {
            if (this.l3 || ((zx1Var = this.f1) != null && zx1Var.getVisibility() == 0)) {
                this.h = 0.0f;
                this.n = 0.0f;
                v2();
                z2 = false;
            }
            n02 n02Var2 = n02.f;
            n02 n02Var3 = n02.e;
            if (!z || this.U2 != 0) {
                tz1 tz1Var = this.V0;
                int i = tz1Var == null ? li7.d1().getInt("selected_page", 0) : tz1Var.getCurrentPage();
                n02Var = (i == 0 || !((this.y3 || this.z3) && ((az1Var = this.F0) == null || TextUtils.isEmpty(az1Var.getText())))) ? n02Var3 : i == 1 ? n02.c : n02Var2;
            } else if (!this.A0) {
                return;
            } else {
                n02Var = n02.d;
            }
            if (!this.A0 && n02Var == n02Var3) {
                n02Var3 = n02Var2;
            } else if (this.b || n02Var == n02Var3) {
                n02Var3 = n02Var;
            }
            by1Var.j(n02Var3, z2);
            if (n02Var3 == n02Var2 && this.V0 == null) {
                rx6.d0(this.R).Y0(true, true, false, 0);
                ArrayList arrayList = li7.s1(this.R).A3;
                int min = Math.min(10, arrayList.size());
                for (int i2 = 0; i2 < min; i2++) {
                    ay3.k((CharSequence) arrayList.get(i2));
                }
            }
        }
    }

    public final void N2(int i) {
        byte b;
        if (this.l1) {
            return;
        }
        if (this.r1 != null || li7.e1().getBoolean("asr_live_text", true)) {
            dwc dwcVar = this.r1;
            byte b2 = 9;
            if (dwcVar != null && dwcVar.K && ((b = dwcVar.c) == 2 || b == 4)) {
                if (i != 1 && i != 2 && i != 4 && i != 5) {
                    am.f3(new uw1(this, b2));
                    return;
                }
                dwcVar.i("field: record state " + i, true);
                return;
            }
            if (dwcVar == null || dwcVar.c != 3) {
                if (i == 0) {
                    am.f3(new uw1(this, b2));
                    return;
                } else {
                    if (dwcVar != null) {
                        dwcVar.i("record state " + i, true);
                        return;
                    }
                    return;
                }
            }
            if (i == 1 || i == 2 || i == 4 || i == 5 || i == 0) {
                dwcVar.i("review: record state " + i, true);
            }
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
    public final void O0(boolean z) {
        ArrayList arrayList;
        int i;
        az1 az1Var;
        ArrayList arrayList2;
        long j;
        AnimatorSet animatorSet;
        long j2;
        AnimatorSet animatorSet2;
        nq0 nq0Var;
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
            zoc zocVar = this.g1;
            if (zocVar != null) {
                zocVar.a(true);
            }
            hy1 hy1Var = this.c1;
            if (hy1Var != null) {
                hy1Var.setVisibility(0);
            }
            yx1 yx1Var = this.R4;
            yx1 yx1Var2 = this.N4;
            yx1 yx1Var3 = this.P4;
            Property property = View.SCALE_Y;
            Property property2 = View.SCALE_X;
            by1 by1Var = this.R0;
            Property property3 = View.ALPHA;
            dy1 dy1Var = this.g2;
            if (z) {
                if (dy1Var != null) {
                    this.k2 = 0.0f;
                    dy1Var.setAlpha(0.0f);
                    dy1Var.setScaleX(0.0f);
                    dy1Var.setScaleY(0.0f);
                }
                this.n = 0.0f;
                this.h = 0.0f;
                v2();
                this.j3 = new AnimatorSet();
                ArrayList arrayList3 = new ArrayList();
                arrayList3.add(ObjectAnimator.ofFloat(by1Var, yx1Var3, this.B0 ? 0.5f : 1.0f));
                arrayList3.add(ObjectAnimator.ofFloat(by1Var, yx1Var2, 1.0f));
                arrayList3.add(ObjectAnimator.ofFloat(this.h1, (Property<ca9, Float>) property3, 0.0f));
                arrayList3.add(ObjectAnimator.ofFloat(this.h1, (Property<ca9, Float>) property2, 0.0f));
                arrayList3.add(ObjectAnimator.ofFloat(this.h1, (Property<ca9, Float>) property, 0.0f));
                arrayList3.add(ObjectAnimator.ofFloat(this.f1, (Property<zx1, Float>) property3, 0.0f));
                if (dy1Var != null) {
                    ViewPropertyAnimator viewPropertyAnimator = this.f2;
                    if (viewPropertyAnimator != null) {
                        viewPropertyAnimator.cancel();
                        this.f2 = null;
                    }
                    this.k2 = 1.0f;
                    arrayList3.add(ObjectAnimator.ofFloat(dy1Var, (Property<dy1, Float>) property3, 1.0f));
                    arrayList3.add(ObjectAnimator.ofFloat(dy1Var, (Property<dy1, Float>) property2, 1.0f));
                    arrayList3.add(ObjectAnimator.ofFloat(dy1Var, (Property<dy1, Float>) property, 1.0f));
                }
                arrayList3.add(ObjectAnimator.ofFloat(this.F0, (Property<az1, Float>) property3, 1.0f));
                arrayList3.add(ObjectAnimator.ofFloat(this.F0, yx1Var, 0.0f));
                l lVar = this.D2;
                if (lVar != null) {
                    arrayList3.add(ObjectAnimator.ofFloat(lVar, (Property<l, Float>) property3, 0.0f));
                    this.D2.f();
                }
                this.j3.playTogether(arrayList3);
                nq0 nq0Var2 = this.m0;
                if (nq0Var2 != null) {
                    nq0Var2.setAlpha(0.0f);
                    this.m0.setScaleY(0.0f);
                    this.m0.setScaleX(0.0f);
                    this.j3.playTogether(ObjectAnimator.ofFloat(this.m0, (Property<nq0, Float>) property3, 1.0f), ObjectAnimator.ofFloat(this.m0, (Property<nq0, Float>) property2, 1.0f), ObjectAnimator.ofFloat(this.m0, (Property<nq0, Float>) property, 1.0f));
                }
                this.j3.setDuration(150L);
                this.j3.addListener(new xx1(this, (byte) 4));
            } else {
                boolean z2 = this.z5;
                ca9 ca9Var = this.h1;
                if (ca9Var != null && !z2) {
                    ca9Var.d();
                }
                AnimatorSet animatorSet4 = new AnimatorSet();
                ArrayList arrayList4 = new ArrayList();
                boolean z3 = this.d1;
                long j3 = 600;
                Property property4 = View.TRANSLATION_X;
                if (z3) {
                    arrayList4.add(ObjectAnimator.ofFloat(this.g1, (Property<zoc, Float>) property3, 0.0f));
                    arrayList4.add(ObjectAnimator.ofFloat(this.g1, (Property<zoc, Float>) property4, -am.M(20.0f)));
                    arrayList4.add(ObjectAnimator.ofFloat(this.F0, yx1Var, 0.0f));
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
                            ofFloat2.setInterpolator(r63.g);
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
                        sd9 sd9Var = this.i1;
                        float[] fArr = new float[i];
                        fArr[0] = 0.0f;
                        ObjectAnimator ofFloat3 = ObjectAnimator.ofFloat(sd9Var, (Property<sd9, Float>) property3, fArr);
                        arrayList2 = arrayList;
                        arrayList2.add(ofFloat3);
                        sd9 sd9Var2 = this.i1;
                        float[] fArr2 = new float[i];
                        fArr2[0] = -am.M(20.0f);
                        arrayList2.add(ObjectAnimator.ofFloat(sd9Var2, (Property<sd9, Float>) property4, fArr2));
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
                    if (dy1Var != null) {
                        ViewPropertyAnimator viewPropertyAnimator2 = this.f2;
                        if (viewPropertyAnimator2 != null) {
                            viewPropertyAnimator2.cancel();
                            this.f2 = null;
                        }
                        this.k2 = 0.0f;
                        dy1Var.setAlpha(0.0f);
                    }
                    q2();
                    j = 260;
                    am.g3(new uw1(this, (byte) 8), 260L);
                } else {
                    j = 260;
                    if (dy1Var != null) {
                        ViewPropertyAnimator viewPropertyAnimator3 = this.f2;
                        if (viewPropertyAnimator3 != null) {
                            viewPropertyAnimator3.cancel();
                            this.f2 = null;
                        }
                        this.k2 = 0.0f;
                        dy1Var.setAlpha(0.0f);
                        dy1Var.setScaleX(0.0f);
                        dy1Var.setScaleY(0.0f);
                        animatorSet = new AnimatorSet();
                        this.k2 = 1.0f;
                        j2 = 260;
                        animatorSet.playTogether(ObjectAnimator.ofFloat(dy1Var, (Property<dy1, Float>) property3, 1.0f), ObjectAnimator.ofFloat(dy1Var, (Property<dy1, Float>) property2, 1.0f), ObjectAnimator.ofFloat(dy1Var, (Property<dy1, Float>) property, 1.0f));
                        animatorSet.setDuration(150L);
                        this.n = 0.0f;
                        this.h = !z2 ? 0.6f : 0.0f;
                        v2();
                        AnimatorSet animatorSet5 = new AnimatorSet();
                        float f2 = z2 ? 0.6f : 0.0f;
                        animatorSet2 = animatorSet;
                        animatorSet5.playTogether(ObjectAnimator.ofFloat(this.h1, (Property<ca9, Float>) property3, 0.0f), ObjectAnimator.ofFloat(this.h1, (Property<ca9, Float>) property2, f2), ObjectAnimator.ofFloat(this.h1, (Property<ca9, Float>) property, f2), ObjectAnimator.ofFloat(by1Var, yx1Var3, !this.B0 ? 0.5f : 1.0f), ObjectAnimator.ofFloat(by1Var, yx1Var2, 1.0f));
                        nq0Var = this.m0;
                        if (nq0Var != null) {
                            nq0Var.setAlpha(0.0f);
                            this.m0.setScaleY(0.0f);
                            this.m0.setScaleX(0.0f);
                            animatorSet5.playTogether(ObjectAnimator.ofFloat(this.m0, (Property<nq0, Float>) property3, 1.0f), ObjectAnimator.ofFloat(this.m0, (Property<nq0, Float>) property2, 1.0f), ObjectAnimator.ofFloat(this.m0, (Property<nq0, Float>) property, 1.0f));
                        }
                        animatorSet5.setDuration(!z2 ? j2 : 150L);
                        if (z2) {
                            animatorSet5.setInterpolator(r63.g);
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
                animatorSet52.playTogether(ObjectAnimator.ofFloat(this.h1, (Property<ca9, Float>) property3, 0.0f), ObjectAnimator.ofFloat(this.h1, (Property<ca9, Float>) property2, f2), ObjectAnimator.ofFloat(this.h1, (Property<ca9, Float>) property, f2), ObjectAnimator.ofFloat(by1Var, yx1Var3, !this.B0 ? 0.5f : 1.0f), ObjectAnimator.ofFloat(by1Var, yx1Var2, 1.0f));
                nq0Var = this.m0;
                if (nq0Var != null) {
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
            lf4.g(e, true);
        }
    }

    public final void O2() {
        if ((this.r1 == null && !vbf.a()) || this.N2 || this.l1) {
            return;
        }
        D0().t();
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
        if (fi3.y(this.F3)) {
            TLRPC.Chat M0 = li7.s1(this.S.a).M0(Long.valueOf(-this.F3));
            z = ve2.T(M0) && !M0.megagroup;
            if (z && !M0.creator && ((tL_chatAdminRights = M0.admin_rights) == null || !tL_chatAdminRights.post_messages)) {
                this.T2 = false;
            }
            this.y0 = ve2.s(M0);
            this.z0 = ve2.v(M0);
        } else {
            z = false;
        }
        if (!uma.u0) {
            this.T2 = false;
        }
        if (this.T2) {
            if (uma.K0) {
                CameraController.getInstance().initCamera(null);
            }
            z2 = li7.e1().getBoolean(z ? "currentModeVideoChannel" : "currentModeVideo", z);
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
        zoc zocVar = this.g1;
        if (zocVar != null) {
            zocVar.a(true);
        }
        sd9 sd9Var = this.i1;
        if (sd9Var != null) {
            sd9Var.setAlpha(1.0f);
            this.i1.setTranslationX(0.0f);
        }
        zoc zocVar2 = this.g1;
        if (zocVar2 != null) {
            zocVar2.setAlpha(1.0f);
            this.g1.setTranslationX(0.0f);
        }
        az1 az1Var = this.F0;
        if (az1Var != null) {
            az1Var.setAlpha(1.0f);
            this.H = 0.0f;
            z2();
            this.F0.requestFocus();
        }
        zx1 zx1Var = this.f1;
        if (zx1Var != null) {
            zx1Var.setVisibility(8);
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
                e02Var.U0(this.F0.getText(), true, z);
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
        jy1 jy1Var;
        String str;
        a aVar;
        ImageView imageView;
        int i;
        boolean z2;
        AnimatorSet animatorSet;
        ?? r15;
        ImageView imageView2;
        boolean z3;
        dy1 dy1Var;
        dy1 dy1Var2;
        AnimatorSet animatorSet2;
        int i2;
        float f;
        dy1 dy1Var3;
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
        I2();
        az1 az1Var = this.F0;
        CharSequence p1 = az1Var == null ? "" : am.p1(az1Var.getTextToUse());
        int i4 = this.H0;
        jy1 jy1Var2 = this.K0;
        yx1 yx1Var = this.O4;
        a aVar2 = this.a1;
        Property property = View.SCALE_X;
        Property property2 = View.SCALE_Y;
        Property property3 = View.ALPHA;
        xwb xwbVar = this.e2;
        hy1 hy1Var = this.c1;
        j02 j02Var = this.G0;
        dy1 dy1Var4 = this.g2;
        ImageView imageView4 = this.Q0;
        boolean z6 = z5;
        if (i4 <= 0 || i4 == Integer.MAX_VALUE || Y0()) {
            int length = p1.length();
            on0 on0Var = this.L7;
            if (length > 0 || this.w3 || this.s2 || this.Q3 != null || this.T3 != null || ((this.H0 == Integer.MAX_VALUE && !Y0()) || ((this.S7 && getStarsPrice() > 0) || on0Var.f))) {
                az1 az1Var2 = this.F0;
                String caption = az1Var2 == null ? null : az1Var2.getCaption();
                boolean z7 = caption != null && (getSendButtonInternal().getVisibility() == 0 || ((dy1Var2 = this.T0) != null && dy1Var2.getVisibility() == 0));
                boolean z8 = caption == null && (imageView4.getVisibility() == 0 || ((dy1Var = this.T0) != null && dy1Var.getVisibility() == 0));
                int I0 = (this.H0 != Integer.MAX_VALUE || Y0()) ? I0(jwb.Pe) : I0(jwb.Ll);
                boolean R0 = R0();
                jy1Var = jy1Var2;
                if (I0 != this.L0) {
                    this.L0 = I0;
                    Drawable background = jy1Var.getBackground();
                    int i5 = I0;
                    int red = Color.red(i5);
                    aVar = aVar2;
                    int green = Color.green(i5);
                    str = caption;
                    int blue = Color.blue(i5);
                    imageView = imageView4;
                    jwb.H1(background, Color.argb(24, red, green, blue), true);
                } else {
                    str = caption;
                    aVar = aVar2;
                    imageView = imageView4;
                }
                if (aVar.getVisibility() != 0 && j02Var.getVisibility() != 0 && !z7 && !z8 && !on0Var.f) {
                    c12 c12Var = this.I7;
                    if (c12Var != null) {
                        c12Var.e(0, R0 && !M2(), true);
                        if (dy1Var4 != null) {
                            ViewPropertyAnimator viewPropertyAnimator = this.f2;
                            if (viewPropertyAnimator != null) {
                                viewPropertyAnimator.cancel();
                                this.f2 = null;
                            }
                            ViewPropertyAnimator animate = dy1Var4.animate();
                            float f2 = y(R0) ? 0.0f : 1.0f;
                            this.k2 = f2;
                            ViewPropertyAnimator duration = animate.alpha(f2).scaleX(y(R0) ? 0.5f : 1.0f).scaleY(y(R0) ? 0.5f : 1.0f).setInterpolator(r63.h).setDuration(320L);
                            this.f2 = duration;
                            duration.start();
                        }
                    }
                } else {
                    if (!z6) {
                        ImageView imageView5 = imageView;
                        String str2 = str;
                        hy1Var.setScaleX(0.1f);
                        hy1Var.setScaleY(0.1f);
                        hy1Var.setAlpha(0.0f);
                        aVar.setVisibility(8);
                        if (j02Var.getVisibility() == 0) {
                            j02Var.setScaleX(0.1f);
                            j02Var.setScaleY(0.1f);
                            j02Var.setAlpha(0.0f);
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
                        dy1 dy1Var5 = this.T0;
                        if (dy1Var5 == null || dy1Var5.getVisibility() != 0) {
                            i = 8;
                        } else {
                            this.T0.setScaleX(0.1f);
                            this.T0.setScaleY(0.1f);
                            this.T0.setAlpha(0.0f);
                            i = 8;
                            this.T0.setVisibility(8);
                        }
                        if (xwbVar != null) {
                            xwbVar.setVisibility(i);
                            if (this.O3 != null && getVisibility() == 0) {
                                this.O3.K();
                            }
                            x2(0);
                            c12 c12Var2 = this.I7;
                            if (c12Var2 != null) {
                                c12Var2.e(0, R0 && !M2(), true);
                                if (dy1Var4 != null) {
                                    float f3 = y(R0) ? 0.0f : 1.0f;
                                    this.k2 = f3;
                                    dy1Var4.setAlpha(f3);
                                    dy1Var4.setScaleX(y(R0) ? 0.5f : 1.0f);
                                    dy1Var4.setScaleY(y(R0) ? 0.5f : 1.0f);
                                }
                            } else if (dy1Var4 != null) {
                                this.k2 = 0.0f;
                                dy1Var4.setAlpha(0.0f);
                                dy1Var4.setScaleX(0.5f);
                                dy1Var4.setScaleY(0.5f);
                            }
                        }
                        z2 = true;
                        this.A2 = true;
                        if (this.y2 != null) {
                            e02 e02Var = this.O3;
                            if (e02Var != null && e02Var.a0()) {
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
                            imageView3.animate().translationX(z3 ? -j10.d(64.0f, jy1Var.l(), 0) : am.M(42.0f)).setDuration(320L).setInterpolator(r63.h).start();
                            return;
                        } else {
                            imageView3.setTranslationX(z3 ? -j10.d(64.0f, jy1Var.l(), 0) : am.M(42.0f));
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
                    if (xwbVar != null) {
                        this.h3 = new AnimatorSet();
                        ArrayList arrayList = new ArrayList();
                        arrayList.add(ObjectAnimator.ofFloat(xwbVar, yx1Var, 0.0f));
                        arrayList.add(ObjectAnimator.ofFloat(xwbVar, (Property<xwb, Float>) property, 0.5f));
                        ViewPropertyAnimator viewPropertyAnimator2 = this.f2;
                        if (viewPropertyAnimator2 != null) {
                            viewPropertyAnimator2.cancel();
                            this.f2 = null;
                        }
                        c12 c12Var3 = this.I7;
                        if (c12Var3 != null) {
                            c12Var3.e(0, R0 && !M2(), true);
                            if (dy1Var4 != null) {
                                float f4 = y(R0) ? 0.0f : 1.0f;
                                this.k2 = f4;
                                arrayList.add(ObjectAnimator.ofFloat(dy1Var4, (Property<dy1, Float>) property3, f4));
                                arrayList.add(ObjectAnimator.ofFloat(dy1Var4, (Property<dy1, Float>) property, y(R0) ? 0.5f : 1.0f));
                                arrayList.add(ObjectAnimator.ofFloat(dy1Var4, (Property<dy1, Float>) property2, y(R0) ? 0.5f : 1.0f));
                            }
                        } else if (dy1Var4 != null) {
                            this.k2 = 0.0f;
                            arrayList.add(ObjectAnimator.ofFloat(dy1Var4, (Property<dy1, Float>) property3, 0.0f));
                            arrayList.add(ObjectAnimator.ofFloat(dy1Var4, (Property<dy1, Float>) property, 0.5f));
                            arrayList.add(ObjectAnimator.ofFloat(dy1Var4, (Property<dy1, Float>) property2, 0.5f));
                        }
                        e02 e02Var2 = this.O3;
                        boolean z9 = e02Var2 != null && e02Var2.a0();
                        this.A2 = true;
                        ky1 ky1Var = this.y2;
                        if (ky1Var != null) {
                            ky1Var.setScaleY(1.0f);
                            ky1 ky1Var2 = this.y2;
                            if (z9) {
                                ky1Var2.setTag(null);
                                arrayList.add(ObjectAnimator.ofFloat(this.y2, (Property<ky1, Float>) property3, 0.0f));
                                arrayList.add(ObjectAnimator.ofFloat(this.y2, (Property<ky1, Float>) property, 0.0f));
                                arrayList.add(n(0.0f));
                            } else {
                                ky1Var2.setAlpha(0.0f);
                                this.y2.setScaleX(0.0f);
                                this.y2.setTranslationX(0.0f);
                            }
                        }
                        this.h3.playTogether(arrayList);
                        this.h3.setDuration(100L);
                        this.h3.addListener(new wx1(this, z9, b2));
                        this.h3.start();
                        x2(0);
                        if (this.O3 != null && getVisibility() == 0) {
                            this.O3.K();
                        }
                    }
                    this.g3 = new AnimatorSet();
                    ArrayList arrayList2 = new ArrayList();
                    if (aVar.getVisibility() == 0) {
                        r15 = 0;
                        arrayList2.add(ObjectAnimator.ofFloat(hy1Var, (Property<hy1, Float>) property, 0.1f));
                        arrayList2.add(ObjectAnimator.ofFloat(hy1Var, (Property<hy1, Float>) property2, 0.1f));
                        arrayList2.add(ObjectAnimator.ofFloat(hy1Var, (Property<hy1, Float>) property3, 0.0f));
                    } else {
                        r15 = 0;
                    }
                    dy1 dy1Var6 = this.T0;
                    if (dy1Var6 != null && dy1Var6.getVisibility() == 0) {
                        dy1 dy1Var7 = this.T0;
                        float[] fArr = new float[1];
                        fArr[r15] = 0.1f;
                        arrayList2.add(ObjectAnimator.ofFloat(dy1Var7, (Property<dy1, Float>) property, fArr));
                        dy1 dy1Var8 = this.T0;
                        float[] fArr2 = new float[1];
                        fArr2[r15] = 0.1f;
                        arrayList2.add(ObjectAnimator.ofFloat(dy1Var8, (Property<dy1, Float>) property2, fArr2));
                        dy1 dy1Var9 = this.T0;
                        float[] fArr3 = new float[1];
                        fArr3[r15] = 0.0f;
                        arrayList2.add(ObjectAnimator.ofFloat(dy1Var9, (Property<dy1, Float>) property3, fArr3));
                    }
                    if (j02Var.getVisibility() == 0) {
                        float[] fArr4 = new float[1];
                        fArr4[r15] = 0.1f;
                        arrayList2.add(ObjectAnimator.ofFloat(j02Var, (Property<j02, Float>) property, fArr4));
                        float[] fArr5 = new float[1];
                        fArr5[r15] = 0.1f;
                        arrayList2.add(ObjectAnimator.ofFloat(j02Var, (Property<j02, Float>) property2, fArr5));
                        float[] fArr6 = new float[1];
                        fArr6[r15] = 0.0f;
                        arrayList2.add(ObjectAnimator.ofFloat(j02Var, (Property<j02, Float>) property3, fArr6));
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
                        this.g3.setInterpolator(r63.h);
                        this.g3.addListener(new v5(this, str, (byte) 11));
                        this.g3.start();
                    }
                    imageView2 = imageView;
                    if (str == null) {
                    }
                    this.g3.playTogether(arrayList2);
                    this.g3.setDuration(220L);
                    this.g3.setInterpolator(r63.h);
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
            if (this.V0 == null || !this.X0 || (!(this.m4 || (this.n4 && this.G2 == 2)) || am.E || this.S7)) {
                if (getSendButtonInternal().getVisibility() == 0 || imageView4.getVisibility() == 0 || (((dy1Var3 = this.T0) != null && dy1Var3.getVisibility() == 0) || j02Var.getVisibility() == 0)) {
                    if (!z6) {
                        j02Var.setScaleX(0.1f);
                        j02Var.setScaleY(0.1f);
                        j02Var.setAlpha(0.0f);
                        setSlowModeButtonVisible(false);
                        getSendButtonInternal().setScaleX(0.1f);
                        getSendButtonInternal().setScaleY(0.1f);
                        getSendButtonInternal().setAlpha(0.0f);
                        getSendButtonInternal().setVisibility(8);
                        imageView4.setScaleX(0.1f);
                        imageView4.setScaleY(0.1f);
                        imageView4.setAlpha(0.0f);
                        imageView4.setVisibility(8);
                        dy1 dy1Var10 = this.T0;
                        if (dy1Var10 != null) {
                            dy1Var10.setScaleX(0.1f);
                            this.T0.setScaleY(0.1f);
                            this.T0.setAlpha(0.0f);
                            this.T0.setVisibility(8);
                        }
                        hy1Var.setScaleX(1.0f);
                        hy1Var.setScaleY(1.0f);
                        hy1Var.setAlpha(1.0f);
                        aVar2.setVisibility(0);
                        if (xwbVar != null) {
                            if (getVisibility() == 0) {
                                this.O3.Z1();
                            }
                            this.F = 1.0f;
                            q2();
                            xwbVar.setScaleX(1.0f);
                            xwbVar.setVisibility(0);
                            x2(1);
                        }
                        if (dy1Var4 != null) {
                            ViewPropertyAnimator viewPropertyAnimator3 = this.f2;
                            if (viewPropertyAnimator3 != null) {
                                viewPropertyAnimator3.cancel();
                                this.f2 = null;
                            }
                            this.k2 = 1.0f;
                            dy1Var4.setAlpha(1.0f);
                            dy1Var4.setScaleX(1.0f);
                            dy1Var4.setScaleY(1.0f);
                        }
                        this.A2 = false;
                        e02 e02Var3 = this.O3;
                        if (e02Var3 != null && e02Var3.a0()) {
                            h0();
                        }
                        if (this.y2 != null) {
                            e02 e02Var4 = this.O3;
                            if (e02Var4 != null && e02Var4.a0()) {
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
                        if (xwbVar != null) {
                            if (xwbVar.getVisibility() != 0) {
                                xwbVar.setVisibility(0);
                                this.F = 0.0f;
                                q2();
                                xwbVar.setScaleX(0.0f);
                            }
                            this.h3 = new AnimatorSet();
                            ArrayList arrayList3 = new ArrayList();
                            arrayList3.add(ObjectAnimator.ofFloat(xwbVar, yx1Var, 1.0f));
                            arrayList3.add(ObjectAnimator.ofFloat(xwbVar, (Property<xwb, Float>) property, 1.0f));
                            c12 c12Var4 = this.I7;
                            if (c12Var4 != null) {
                                c12Var4.e(0, false, true);
                            }
                            if (dy1Var4 != null) {
                                ViewPropertyAnimator viewPropertyAnimator4 = this.f2;
                                if (viewPropertyAnimator4 != null) {
                                    viewPropertyAnimator4.cancel();
                                    this.f2 = null;
                                }
                                this.k2 = 1.0f;
                                arrayList3.add(ObjectAnimator.ofFloat(dy1Var4, (Property<dy1, Float>) property3, 1.0f));
                                arrayList3.add(ObjectAnimator.ofFloat(dy1Var4, (Property<dy1, Float>) property, 1.0f));
                                arrayList3.add(ObjectAnimator.ofFloat(dy1Var4, (Property<dy1, Float>) property2, 1.0f));
                            }
                            e02 e02Var5 = this.O3;
                            boolean z10 = e02Var5 != null && e02Var5.a0();
                            this.A2 = false;
                            if (z10) {
                                h0();
                            }
                            ky1 ky1Var3 = this.y2;
                            if (ky1Var3 != null) {
                                if (z10) {
                                    ky1Var3.setVisibility(0);
                                    this.y2.setTag(1);
                                    this.y2.setPivotX(am.M(44.0f));
                                    arrayList3.add(ObjectAnimator.ofFloat(this.y2, (Property<ky1, Float>) property3, 1.0f));
                                    arrayList3.add(ObjectAnimator.ofFloat(this.y2, (Property<ky1, Float>) property, 1.0f));
                                    arrayList3.add(n(0.0f));
                                    ImageView imageView7 = this.x2;
                                    if (imageView7 != null && imageView7.getVisibility() == 0) {
                                        imageView7.setVisibility(8);
                                    }
                                } else {
                                    ky1Var3.setAlpha(1.0f);
                                    this.y2.setScaleX(1.0f);
                                    this.y2.setScaleY(1.0f);
                                    this.y2.setTranslationX(0.0f);
                                }
                            }
                            this.h3.playTogether(arrayList3);
                            this.h3.setDuration(100L);
                            this.h3.addListener(new xx1(this, (byte) 9));
                            this.h3.start();
                            x2(1);
                            if (getVisibility() == 0) {
                                this.O3.Z1();
                            }
                        }
                        aVar2.setVisibility(0);
                        this.g3 = new AnimatorSet();
                        this.k3 = (byte) 2;
                        ArrayList arrayList4 = new ArrayList();
                        hw1 hw1Var = this.E3;
                        TLRPC.Chat f5 = hw1Var == null ? null : hw1Var.f();
                        TLRPC.UserFull userFull = hw1Var == null ? this.L : hw1Var.t8;
                        if (f5 != null) {
                            if (!ve2.v(f5)) {
                                if (!ve2.s(f5)) {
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
                            arrayList4.add(ObjectAnimator.ofFloat(hy1Var, (Property<hy1, Float>) property, fArr13));
                            float[] fArr14 = new float[i2];
                            fArr14[0] = 1.0f;
                            arrayList4.add(ObjectAnimator.ofFloat(hy1Var, (Property<hy1, Float>) property2, fArr14));
                            float[] fArr15 = new float[i2];
                            fArr15[0] = f;
                            arrayList4.add(ObjectAnimator.ofFloat(hy1Var, (Property<hy1, Float>) property3, fArr15));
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
                                dy1 dy1Var11 = this.T0;
                                if (dy1Var11 != null && dy1Var11.getVisibility() == 0) {
                                    dy1 dy1Var12 = this.T0;
                                    float[] fArr19 = new float[i2];
                                    fArr19[0] = 0.1f;
                                    arrayList4.add(ObjectAnimator.ofFloat(dy1Var12, (Property<dy1, Float>) property, fArr19));
                                    dy1 dy1Var13 = this.T0;
                                    float[] fArr20 = new float[i2];
                                    fArr20[0] = 0.1f;
                                    arrayList4.add(ObjectAnimator.ofFloat(dy1Var13, (Property<dy1, Float>) property2, fArr20));
                                    dy1 dy1Var14 = this.T0;
                                    float[] fArr21 = new float[i2];
                                    fArr21[0] = 0.0f;
                                    arrayList4.add(ObjectAnimator.ofFloat(dy1Var14, (Property<dy1, Float>) property3, fArr21));
                                } else if (j02Var.getVisibility() == 0) {
                                    float[] fArr22 = new float[i2];
                                    fArr22[0] = 0.1f;
                                    arrayList4.add(ObjectAnimator.ofFloat(j02Var, (Property<j02, Float>) property, fArr22));
                                    float[] fArr23 = new float[i2];
                                    fArr23[0] = 0.1f;
                                    arrayList4.add(ObjectAnimator.ofFloat(j02Var, (Property<j02, Float>) property2, fArr23));
                                    float[] fArr24 = new float[i2];
                                    fArr24[0] = 0.0f;
                                    arrayList4.add(ObjectAnimator.ofFloat(j02Var, (Property<j02, Float>) property3, fArr24));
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
                            this.g3.addListener(new xx1(this, (byte) 10));
                            this.g3.start();
                        }
                        i2 = 1;
                        float[] fArr132 = new float[i2];
                        fArr132[0] = 1.0f;
                        arrayList4.add(ObjectAnimator.ofFloat(hy1Var, (Property<hy1, Float>) property, fArr132));
                        float[] fArr142 = new float[i2];
                        fArr142[0] = 1.0f;
                        arrayList4.add(ObjectAnimator.ofFloat(hy1Var, (Property<hy1, Float>) property2, fArr142));
                        float[] fArr152 = new float[i2];
                        fArr152[0] = f;
                        arrayList4.add(ObjectAnimator.ofFloat(hy1Var, (Property<hy1, Float>) property3, fArr152));
                        if (imageView4.getVisibility() != 0) {
                        }
                        this.g3.playTogether(arrayList4);
                        this.g3.setDuration(150L);
                        this.g3.addListener(new xx1(this, (byte) 10));
                        this.g3.start();
                    }
                }
            } else if (!z6) {
                j02Var.setScaleX(0.1f);
                j02Var.setScaleY(0.1f);
                j02Var.setAlpha(0.0f);
                setSlowModeButtonVisible(false);
                getSendButtonInternal().setScaleX(0.1f);
                getSendButtonInternal().setScaleY(0.1f);
                getSendButtonInternal().setAlpha(0.0f);
                getSendButtonInternal().setVisibility(8);
                imageView4.setScaleX(0.1f);
                imageView4.setScaleY(0.1f);
                imageView4.setAlpha(0.0f);
                imageView4.setVisibility(8);
                hy1Var.setScaleX(0.1f);
                hy1Var.setScaleY(0.1f);
                hy1Var.setAlpha(0.0f);
                aVar2.setVisibility(8);
                b0();
                this.T0.setScaleX(1.0f);
                this.T0.setScaleY(1.0f);
                this.T0.setAlpha(1.0f);
                this.T0.setVisibility(0);
                if (xwbVar != null) {
                    if (getVisibility() == 0) {
                        this.O3.Z1();
                    }
                    xwbVar.setVisibility(0);
                    x2(1);
                }
                this.A2 = false;
                e02 e02Var6 = this.O3;
                boolean z11 = e02Var6 != null && e02Var6.a0();
                if (z11) {
                    h0();
                }
                ky1 ky1Var4 = this.y2;
                if (ky1Var4 != null) {
                    if (z11) {
                        ky1Var4.setVisibility(0);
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
                if (xwbVar != null && !this.l3) {
                    xwbVar.setVisibility(0);
                    this.h3 = new AnimatorSet();
                    ArrayList arrayList5 = new ArrayList();
                    arrayList5.add(ObjectAnimator.ofFloat(xwbVar, yx1Var, 1.0f));
                    arrayList5.add(ObjectAnimator.ofFloat(xwbVar, (Property<xwb, Float>) property, 1.0f));
                    c12 c12Var5 = this.I7;
                    if (c12Var5 != null) {
                        c12Var5.e(0, false, true);
                    }
                    if (dy1Var4 != null) {
                        ViewPropertyAnimator viewPropertyAnimator5 = this.f2;
                        if (viewPropertyAnimator5 != null) {
                            viewPropertyAnimator5.cancel();
                            this.f2 = null;
                        }
                        this.k2 = 1.0f;
                        arrayList5.add(ObjectAnimator.ofFloat(dy1Var4, (Property<dy1, Float>) property3, 1.0f));
                        arrayList5.add(ObjectAnimator.ofFloat(dy1Var4, (Property<dy1, Float>) property, 1.0f));
                        arrayList5.add(ObjectAnimator.ofFloat(dy1Var4, (Property<dy1, Float>) property2, 1.0f));
                    }
                    e02 e02Var7 = this.O3;
                    boolean z12 = e02Var7 != null && e02Var7.a0();
                    this.A2 = false;
                    if (z12) {
                        h0();
                    }
                    ky1 ky1Var5 = this.y2;
                    if (ky1Var5 != null) {
                        ky1Var5.setScaleY(1.0f);
                        ky1 ky1Var6 = this.y2;
                        if (z12) {
                            ky1Var6.setVisibility(0);
                            this.y2.setTag(1);
                            this.y2.setPivotX(am.M(44.0f));
                            arrayList5.add(ObjectAnimator.ofFloat(this.y2, (Property<ky1, Float>) property3, 1.0f));
                            arrayList5.add(ObjectAnimator.ofFloat(this.y2, (Property<ky1, Float>) property, 1.0f));
                            arrayList5.add(n(0.0f));
                        } else {
                            ky1Var6.setAlpha(1.0f);
                            this.y2.setScaleX(1.0f);
                            this.y2.setTranslationX(0.0f);
                        }
                    }
                    this.h3.playTogether(arrayList5);
                    this.h3.setDuration(100L);
                    this.h3.addListener(new xx1(this, (byte) 7));
                    this.h3.start();
                    x2(1);
                    if (getVisibility() == 0) {
                        this.O3.Z1();
                    }
                }
                b0();
                this.T0.setVisibility(0);
                this.g3 = new AnimatorSet();
                this.k3 = (byte) 4;
                ArrayList arrayList6 = new ArrayList();
                arrayList6.add(ObjectAnimator.ofFloat(this.T0, (Property<dy1, Float>) property, 1.0f));
                arrayList6.add(ObjectAnimator.ofFloat(this.T0, (Property<dy1, Float>) property2, 1.0f));
                arrayList6.add(ObjectAnimator.ofFloat(this.T0, (Property<dy1, Float>) property3, 1.0f));
                if (imageView4.getVisibility() == 0) {
                    arrayList6.add(ObjectAnimator.ofFloat(imageView4, (Property<ImageView, Float>) property, 0.1f));
                    arrayList6.add(ObjectAnimator.ofFloat(imageView4, (Property<ImageView, Float>) property2, 0.1f));
                    arrayList6.add(ObjectAnimator.ofFloat(imageView4, (Property<ImageView, Float>) property3, 0.0f));
                } else if (aVar2.getVisibility() == 0) {
                    arrayList6.add(ObjectAnimator.ofFloat(hy1Var, (Property<hy1, Float>) property, 0.1f));
                    arrayList6.add(ObjectAnimator.ofFloat(hy1Var, (Property<hy1, Float>) property2, 0.1f));
                    arrayList6.add(ObjectAnimator.ofFloat(hy1Var, (Property<hy1, Float>) property3, 0.0f));
                } else if (j02Var.getVisibility() == 0) {
                    arrayList6.add(ObjectAnimator.ofFloat(j02Var, (Property<j02, Float>) property, 0.1f));
                    arrayList6.add(ObjectAnimator.ofFloat(j02Var, (Property<j02, Float>) property2, 0.1f));
                    arrayList6.add(ObjectAnimator.ofFloat(j02Var, (Property<j02, Float>) property3, 0.0f));
                } else {
                    arrayList6.add(ObjectAnimator.ofFloat(getSendButtonInternal(), (Property<View, Float>) property, 0.1f));
                    arrayList6.add(ObjectAnimator.ofFloat(getSendButtonInternal(), (Property<View, Float>) property2, 0.1f));
                    arrayList6.add(ObjectAnimator.ofFloat(getSendButtonInternal(), (Property<View, Float>) property3, 0.0f));
                }
                this.g3.playTogether(arrayList6);
                this.g3.setDuration(250L);
                this.g3.addListener(new xx1(this, (byte) 8));
                this.g3.start();
            }
        } else if (j02Var.getVisibility() != 0) {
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
                if (xwbVar != null) {
                    this.h3 = new AnimatorSet();
                    ArrayList arrayList7 = new ArrayList();
                    arrayList7.add(ObjectAnimator.ofFloat(xwbVar, yx1Var, 0.0f));
                    arrayList7.add(ObjectAnimator.ofFloat(xwbVar, (Property<xwb, Float>) property, 0.5f));
                    this.A2 = false;
                    e02 e02Var8 = this.O3;
                    boolean z13 = e02Var8 != null && e02Var8.a0();
                    if (z13) {
                        h0();
                    }
                    c12 c12Var6 = this.I7;
                    if (c12Var6 != null) {
                        c12Var6.e(0, false, true);
                    }
                    if (dy1Var4 != null) {
                        this.k2 = 0.0f;
                        arrayList7.add(ObjectAnimator.ofFloat(dy1Var4, (Property<dy1, Float>) property3, 0.0f));
                        arrayList7.add(ObjectAnimator.ofFloat(dy1Var4, (Property<dy1, Float>) property, 0.5f));
                        arrayList7.add(ObjectAnimator.ofFloat(dy1Var4, (Property<dy1, Float>) property2, 0.5f));
                    }
                    ky1 ky1Var7 = this.y2;
                    if (ky1Var7 != null) {
                        ky1Var7.setScaleY(1.0f);
                        ky1 ky1Var8 = this.y2;
                        if (z13) {
                            ky1Var8.setVisibility(0);
                            this.y2.setTag(1);
                            this.y2.setPivotX(am.M(44.0f));
                            arrayList7.add(n(0.0f));
                            arrayList7.add(ObjectAnimator.ofFloat(this.y2, (Property<ky1, Float>) property3, 1.0f));
                            arrayList7.add(ObjectAnimator.ofFloat(this.y2, (Property<ky1, Float>) property, 1.0f));
                        } else {
                            ky1Var8.setTranslationX(0.0f);
                            this.y2.setAlpha(1.0f);
                            this.y2.setScaleX(1.0f);
                        }
                    }
                    this.h3.playTogether(arrayList7);
                    this.h3.setDuration(100L);
                    this.h3.addListener(new xx1(this, (byte) 5));
                    this.h3.start();
                    x2(0);
                    if (this.O3 != null && getVisibility() == 0) {
                        this.O3.K();
                    }
                    b3 = 5;
                }
                this.k3 = b3;
                this.g3 = new AnimatorSet();
                ArrayList arrayList8 = new ArrayList();
                if (aVar2.getVisibility() == 0) {
                    r152 = 0;
                    arrayList8.add(ObjectAnimator.ofFloat(hy1Var, (Property<hy1, Float>) property, 0.1f));
                    arrayList8.add(ObjectAnimator.ofFloat(hy1Var, (Property<hy1, Float>) property2, 0.1f));
                    arrayList8.add(ObjectAnimator.ofFloat(hy1Var, (Property<hy1, Float>) property3, 0.0f));
                } else {
                    r152 = 0;
                }
                dy1 dy1Var15 = this.T0;
                if (dy1Var15 != null && dy1Var15.getVisibility() == 0) {
                    dy1 dy1Var16 = this.T0;
                    float[] fArr28 = new float[1];
                    fArr28[r152] = 0.1f;
                    arrayList8.add(ObjectAnimator.ofFloat(dy1Var16, (Property<dy1, Float>) property, fArr28));
                    dy1 dy1Var17 = this.T0;
                    float[] fArr29 = new float[1];
                    fArr29[r152] = 0.1f;
                    arrayList8.add(ObjectAnimator.ofFloat(dy1Var17, (Property<dy1, Float>) property2, fArr29));
                    dy1 dy1Var18 = this.T0;
                    float[] fArr30 = new float[1];
                    fArr30[r152] = 0.0f;
                    arrayList8.add(ObjectAnimator.ofFloat(dy1Var18, (Property<dy1, Float>) property3, fArr30));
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
                arrayList8.add(ObjectAnimator.ofFloat(j02Var, (Property<j02, Float>) property, fArr34));
                float[] fArr35 = new float[1];
                fArr35[r152] = 1.0f;
                arrayList8.add(ObjectAnimator.ofFloat(j02Var, (Property<j02, Float>) property2, fArr35));
                float[] fArr36 = new float[1];
                fArr36[r152] = 1.0f;
                arrayList8.add(ObjectAnimator.ofFloat(j02Var, (Property<j02, Float>) property3, fArr36));
                setSlowModeButtonVisible(true);
                this.g3.playTogether(arrayList8);
                this.g3.setDuration(220L);
                this.g3.setInterpolator(r63.h);
                this.g3.addListener(new xx1(this, (byte) 6));
                this.g3.start();
            } else {
                j02Var.setScaleX(1.0f);
                j02Var.setScaleY(1.0f);
                j02Var.setAlpha(1.0f);
                setSlowModeButtonVisible(true);
                hy1Var.setScaleX(0.1f);
                hy1Var.setScaleY(0.1f);
                hy1Var.setAlpha(0.0f);
                aVar2.setVisibility(8);
                getSendButtonInternal().setScaleX(0.1f);
                getSendButtonInternal().setScaleY(0.1f);
                getSendButtonInternal().setAlpha(0.0f);
                getSendButtonInternal().setVisibility(8);
                imageView4.setScaleX(0.1f);
                imageView4.setScaleY(0.1f);
                imageView4.setAlpha(0.0f);
                imageView4.setVisibility(8);
                dy1 dy1Var19 = this.T0;
                if (dy1Var19 == null || dy1Var19.getVisibility() != 0) {
                    i3 = 8;
                } else {
                    this.T0.setScaleX(0.1f);
                    this.T0.setScaleY(0.1f);
                    this.T0.setAlpha(0.0f);
                    i3 = 8;
                    this.T0.setVisibility(8);
                }
                if (xwbVar != null) {
                    xwbVar.setVisibility(i3);
                    if (this.O3 != null && getVisibility() == 0) {
                        this.O3.K();
                    }
                    z4 = false;
                    x2(0);
                    c12 c12Var7 = this.I7;
                    if (c12Var7 != null) {
                        c12Var7.e(0, false, false);
                    }
                    if (dy1Var4 != null) {
                        this.k2 = 0.0f;
                        dy1Var4.setAlpha(0.0f);
                        dy1Var4.setScaleX(0.5f);
                        dy1Var4.setScaleY(0.5f);
                    }
                } else {
                    z4 = false;
                }
                this.A2 = z4;
                e02 e02Var9 = this.O3;
                boolean z14 = e02Var9 != null && e02Var9.a0();
                if (z14) {
                    h0();
                }
                ky1 ky1Var9 = this.y2;
                if (ky1Var9 != null) {
                    if (z14) {
                        ky1Var9.setVisibility(0);
                        this.y2.setTag(1);
                    }
                    this.y2.setTranslationX(0.0f);
                    this.y2.setAlpha(1.0f);
                    this.y2.setScaleX(1.0f);
                    this.y2.setScaleY(1.0f);
                }
            }
        }
        jy1Var = jy1Var2;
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
            am.r(mx1Var);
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
            Point point = am.q;
            int i = point.x > point.y ? this.n3 : this.m3;
            int M = ((((this.d2 - am.m) - am.n) - am.M(6.0f)) - org.telegram.ui.ActionBar.a.getCurrentActionBarHeight()) - getHeight();
            if (this.G2 == 2) {
                M = Math.min(M, am.M(175.0f) + i);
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
                xy1 xy1Var = this.i4;
                if (i2 > M) {
                    uw1 uw1Var = new uw1(this, (byte) 27);
                    this.V0.setLayerType(2, null);
                    if (this.w) {
                        this.x = uw1Var;
                    } else {
                        AnimatorSet animatorSet2 = new AnimatorSet();
                        pbd pbdVar = this.H7;
                        int i3 = this.s4 - i;
                        if (pbdVar != null) {
                            animatorSet2.playTogether(ValueAnimator.ofInt(-i3), ValueAnimator.ofInt(-(this.s4 - i)));
                        } else {
                            animatorSet2.playTogether(ObjectAnimator.ofInt(this, xy1Var, -i3), ObjectAnimator.ofInt(this.V0, xy1Var, -(this.s4 - i)));
                            ((ObjectAnimator) animatorSet2.getChildAnimations().get(0)).addUpdateListener(new yw1(this, (byte) 3));
                        }
                        animatorSet2.setDuration(300L);
                        animatorSet2.setInterpolator(r63.f);
                        animatorSet2.addListener(new v5(this, uw1Var, (byte) 10));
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
                    pbd pbdVar2 = this.H7;
                    int i4 = this.s4 - i;
                    if (pbdVar2 != null) {
                        animatorSet3.playTogether(ValueAnimator.ofInt(-i4), ValueAnimator.ofInt(-(this.s4 - i)));
                    } else {
                        animatorSet3.playTogether(ObjectAnimator.ofInt(this, xy1Var, -i4), ObjectAnimator.ofInt(this.V0, xy1Var, -(this.s4 - i)));
                        ((ObjectAnimator) animatorSet3.getChildAnimations().get(0)).addUpdateListener(new yw1(this, (byte) 4));
                    }
                    animatorSet3.setDuration(300L);
                    animatorSet3.setInterpolator(r63.f);
                    animatorSet3.addListener(new xx1(this, b));
                    this.q4 = animatorSet3;
                    this.V0.setLayerType(2, null);
                    animatorSet3.start();
                }
                pbd pbdVar3 = this.H7;
                if (pbdVar3 != null) {
                    ((tbd) pbdVar3).h(M);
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
                int M = am.M(44.0f);
                Layout layout = az1Var2.getLayout();
                if (layout != null) {
                    if (layout.getLineCount() > 0) {
                        if (layout.getLineCount() <= 1) {
                        }
                    }
                }
            }
        }
        return jh6.a0;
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
            int M2 = am.M(40.0f);
            ufa ufaVar = this.q0;
            M = M2 + ((ufaVar == null || ufaVar.getVisibility() != 0) ? 0 : am.M(18.0f));
        }
        this.I = f7 - (M * f4);
        ca9 ca9Var = this.h1;
        if (ca9Var != null) {
            ca9Var.setTranslationX(f7);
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
        zx1 zx1Var = this.p2;
        zx1Var.setTranslationX(f6);
        this.z1 = f3;
        zx1Var.setAlpha((1.0f - this.y1) * f3);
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
            sd9 sd9Var = this.i1;
            if (sd9Var != null) {
                sd9Var.setTranslationX(f8);
                this.i1.invalidate();
            }
        }
        if (this.F0 != null) {
            float U1 = am.U1(0.88f, 1.0f, f3);
            this.F0.setPivotX(0.0f);
            this.F0.setPivotY(r9.getMeasuredHeight() / 2.0f);
            this.F0.setScaleX(U1);
            this.F0.setScaleY(U1);
            this.F0.setHintRightOffset(am.X1(f3, am.M(60.0f), 0));
        }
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

    public final AnimatorSet S2() {
        a aVar = this.a1;
        if (aVar == null) {
            return null;
        }
        AnimatorSet animatorSet = new AnimatorSet();
        animatorSet.playTogether(ObjectAnimator.ofFloat(aVar, (Property<a, Float>) View.ALPHA, 0.0f, 1.0f), ObjectAnimator.ofFloat(aVar, (Property<a, Float>) View.SCALE_X, 0.6f, 1.0f), ObjectAnimator.ofFloat(aVar, (Property<a, Float>) View.SCALE_Y, 0.6f, 1.0f));
        animatorSet.setStartDelay(60L);
        animatorSet.setDuration(200L);
        animatorSet.setInterpolator(r63.g);
        return animatorSet;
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
            zx1 zx1Var = this.o2;
            FrameLayout.LayoutParams layoutParams = (FrameLayout.LayoutParams) zx1Var.getLayoutParams();
            int i = z ? this.v2.getLayoutParams().height : 0;
            layoutParams.topMargin = i;
            layoutParams.topMargin = am.M(9.0f) + i;
            zx1Var.setLayoutParams(layoutParams);
            this.g7 = z;
            setMinimumHeight(am.M(44.0f) + (z ? this.v2.getLayoutParams().height : 0));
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
            am.E2(this.x2);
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
        hw1 hw1Var = this.E3;
        if (hw1Var != null) {
            rx6.d0(this.R).U1(hw1Var.a(), hw1Var.O5(hw1Var.F5), "", null, null, null, null, 0L, false, true, null);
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
                ofFloat.addUpdateListener(new yw1(this, (byte) 1));
                this.P1.setDuration(200L);
                this.P1.setInterpolator(r63.g);
                this.P1.start();
                return;
            }
        }
        this.O1 = 0.0f;
        wb2 F0 = F0();
        if (F0 != null) {
            F0.setInputBubbleExtraAlpha(1.0f);
        }
        zx1 zx1Var = this.f1;
        if (zx1Var != null) {
            zx1Var.invalidate();
        }
    }

    public final void V() {
        am.w1(this.F0);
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
        dy1 dy1Var = new dy1(this, getContext(), (byte) 2);
        this.m2 = dy1Var;
        si9 si9Var = new si9(getContext());
        this.J2 = si9Var;
        dy1Var.setImageDrawable(si9Var);
        si9 si9Var2 = this.J2;
        int i = jwb.Ll;
        PorterDuff.Mode mode = PorterDuff.Mode.MULTIPLY;
        ewb ewbVar = this.K4;
        hxb.x(this, si9Var2, i, ewbVar, mode);
        this.J2.a(R.drawable.input_bot2, false);
        this.m2.setScaleType(ImageView.ScaleType.CENTER);
        dy1 dy1Var2 = this.m2;
        int i2 = jwb.i6;
        hxb.R(dy1Var2, jwb.f0(I0(i2), 1, -1), null, hxb.M(i2), ewbVar);
        this.m2.setVisibility(8);
        am.W3(this.m2, false, 0.1f, true, false);
        this.e2.addView(this.m2, 0, b1f.o(44, 44));
        this.m2.setOnClickListener(new xw1(this, (byte) 19));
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
        hy1 hy1Var = this.c1;
        if (hy1Var == null) {
            return;
        }
        this.d1 = z;
        if (z2) {
            SharedPreferences e1 = li7.e1();
            boolean z3 = false;
            if (fi3.y(this.F3)) {
                TLRPC.Chat M02 = li7.s1(this.S.a).M0(Long.valueOf(-this.F3));
                if (ve2.T(M02) && !M02.megagroup) {
                    z3 = true;
                }
            }
            e1.edit().putBoolean(z3 ? "currentModeVideoChannel" : "currentModeVideo", z).apply();
        }
        hy1Var.j(this.d1 ? n02.b : n02.a, z2);
        hy1Var.setContentDescription(jh6.M0(this.d1 ? 2131754731 : 2131754729, null));
        if (k0()) {
            M0 = jh6.M0(2131754870, null);
        } else {
            M0 = jh6.M0(this.d1 ? 2131754731 : 2131754729, null);
        }
        this.a1.setContentDescription(M0);
        m0();
        g02 g02Var = this.a2;
        if (g02Var != null) {
            g02Var.d(k0());
        }
        hy1Var.sendAccessibilityEvent(8);
    }

    public final void X() {
        if (this.m0 == null) {
            nq0 nq0Var = new nq0(getContext());
            this.m0 = nq0Var;
            nq0Var.setOnClickListener(new xw1(this, (byte) 10));
            this.n2.addView(this.m0, b1f.d(-2, 32.0f, 83, 8.0f, 6.0f, 8.0f, 6.0f));
            am.W3(this.m0, false, 1.0f, true, false);
            nq0 nq0Var2 = this.m0;
            if (!nq0Var2.f) {
                nq0Var2.f = true;
                nq0Var2.h = 1.0f;
                nq0Var2.requestLayout();
                nq0Var2.invalidate();
            }
        }
    }

    public final void X1(ca7 ca7Var, wv1 wv1Var, ca7 ca7Var2) {
        ca7 ca7Var3;
        hw1 hw1Var = this.E3;
        boolean z = (hw1Var == null || !hw1Var.V7() || this.J3 == ca7Var2) ? false : true;
        if (ca7Var != null) {
            if (this.L3 == null && (ca7Var3 = this.b3) != this.I3) {
                this.L3 = ca7Var3;
            }
            this.I3 = ca7Var;
            this.K3 = wv1Var;
            this.J3 = ca7Var2;
            if (hw1Var == null || !hw1Var.x4 || hw1Var.m4 != ca7Var) {
                J1(ca7Var, true, true);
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
        TL_stories.StoryItem L0 = e02Var != null ? e02Var.L0() : null;
        MediaController y = MediaController.y();
        ca7 threadMessage = getThreadMessage();
        y.n1 = ca7Var;
        y.o1 = threadMessage;
        y.p1 = L0;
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
        this.c0.setTextColor(I0(jwb.y6));
        this.c0.setTypeface(am.o());
        this.c0.setCenterAlign(true);
        addView(this.c0, Math.min(2, getChildCount()), b1f.d(44, 20.0f, 85, 3.0f, 0.0f, 0.0f, 44.0f));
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
                ofFloat.addUpdateListener(new yw1(this, (byte) 5));
                this.w0.addListener(new wx1(this, z2, b));
                this.w0.setDuration(220L);
                this.w0.setInterpolator(r63.f);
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
        jy1 jy1Var = new jy1(this, getContext(), this.K4);
        this.u2 = jy1Var;
        jy1Var.setContentDescription(jh6.M0(2131751233, null));
        if (z) {
            n7f.a(this.u2);
        }
        this.o2.addView(this.u2, b1f.e(44, 44, 85));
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
                e02Var.c1();
            }
            Point point = am.q;
            final int i = point.x > point.y ? this.n3 : this.m3;
            AnimatorSet animatorSet = this.q4;
            if (animatorSet != null) {
                animatorSet.cancel();
                this.q4 = null;
            }
            boolean z5 = this.o4;
            byte b2 = 3;
            po poVar = this.z4;
            byte b3 = 2;
            xy1 xy1Var = this.i4;
            final byte b4 = 0;
            bva bvaVar = this.b2;
            if (z5) {
                if (z4) {
                    ru7.e().k(ru7.l1, 1);
                }
                int height = bvaVar.getHeight();
                this.d2 = height;
                int M = ((((height - am.m) - am.n) - am.M(6.0f)) - org.telegram.ui.ActionBar.a.getCurrentActionBarHeight()) - getHeight();
                this.s4 = M;
                if (this.G2 == 2) {
                    this.s4 = Math.min(M, am.M(175.0f) + i);
                }
                if (this.H7 == null) {
                    this.V0.getLayoutParams().height = this.s4;
                }
                bvaVar.requestLayout();
                if (this.i6) {
                    bvaVar.setForeground(new jc1(this));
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
                    pbd pbdVar = this.H7;
                    int i2 = this.s4 - i;
                    if (pbdVar != null) {
                        animatorSet2.playTogether(ValueAnimator.ofInt(-i2), ValueAnimator.ofInt(-(this.s4 - i)), ObjectAnimator.ofFloat(this.u4, "animationProgress", 1.0f));
                    } else {
                        animatorSet2.playTogether(ObjectAnimator.ofInt(this, xy1Var, -i2), ObjectAnimator.ofInt(this.V0, xy1Var, -(this.s4 - i)), ObjectAnimator.ofFloat(this.u4, "animationProgress", 1.0f));
                    }
                    animatorSet2.setDuration(300L);
                    animatorSet2.setInterpolator(r63.f);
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
                    animatorSet2.addListener(new xx1(this, b3));
                    this.q4 = animatorSet2;
                    this.V0.setLayerType(2, null);
                    poVar.d();
                    this.r4 = 0.0f;
                    bvaVar.invalidate();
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
                pbd pbdVar2 = this.H7;
                if (pbdVar2 != null) {
                    ((tbd) pbdVar2).h(this.s4);
                }
            } else {
                if (z4) {
                    ru7.e().k(ru7.m1, 1);
                }
                if (z2) {
                    this.p4 = true;
                    AnimatorSet animatorSet3 = new AnimatorSet();
                    if (this.H7 != null) {
                        animatorSet3.playTogether(ValueAnimator.ofInt(0), ValueAnimator.ofInt(0), ObjectAnimator.ofFloat(this.u4, "animationProgress", 0.0f));
                    } else {
                        animatorSet3.playTogether(ObjectAnimator.ofInt(this, xy1Var, 0), ObjectAnimator.ofInt(this.V0, xy1Var, 0), ObjectAnimator.ofFloat(this.u4, "animationProgress", 0.0f));
                    }
                    animatorSet3.setDuration(300L);
                    animatorSet3.setInterpolator(r63.f);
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
                    animatorSet3.addListener(new co(this, i, b2));
                    this.r4 = 1.0f;
                    bvaVar.invalidate();
                    this.q4 = animatorSet3;
                    this.V0.setLayerType(2, null);
                    poVar.d();
                    animatorSet3.start();
                } else {
                    this.r4 = 0.0f;
                    if (this.H7 == null) {
                        setTranslationY(0.0f);
                        this.V0.setTranslationY(0.0f);
                        this.V0.getLayoutParams().height = i;
                    }
                    bvaVar.requestLayout();
                    bvaVar.setForeground(null);
                    bvaVar.setWillNotDraw(false);
                    AnimatedArrowDrawable animatedArrowDrawable2 = this.u4;
                    if (animatedArrowDrawable2 != null) {
                        animatedArrowDrawable2.setAnimationProgress(0.0f);
                    }
                }
                pbd pbdVar3 = this.H7;
                if (pbdVar3 != null) {
                    ((tbd) pbdVar3).h(i);
                }
            }
            dy1 dy1Var = this.T0;
            if (dy1Var != null) {
                if (this.o4) {
                    dy1Var.setContentDescription(jh6.M0(2131754889, "AccDescrCollapsePanel"));
                } else {
                    dy1Var.setContentDescription(jh6.M0(2131754879, "AccDescrExpandPanel"));
                }
            }
        }
    }

    @Override // hnb
    public final boolean a() {
        kp3 kp3Var = this.j1;
        return kp3Var != null && kp3Var.s();
    }

    public final void a0() {
        tz1 tz1Var = this.V0;
        if (tz1Var != null && tz1Var.d1 != djc.t0) {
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
        this.V0.setDragListener(new klc(this));
        tz1 tz1Var4 = this.V0;
        if (tz1Var4 != null) {
            tz1Var4.K(-this.F3, !this.A0, !this.b);
        }
        x();
        K();
    }

    public final void a1(TLRPC.Document document, String str, y97 y97Var, boolean z, int i, int i2, Object obj, Long l, boolean z2) {
        if (this.H0 > 0 && !c()) {
            e02 e02Var = this.O3;
            if (e02Var != null) {
                j02 j02Var = this.G0;
                e02Var.e1(j02Var, ((kua) j02Var.c).getText(), true);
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
        TL_stories.StoryItem L0 = e02Var2 != null ? e02Var2.L0() : null;
        ifa B = ifa.B(this.R);
        long j = this.F3;
        ca7 ca7Var = this.I3;
        ca7 threadMessage = getThreadMessage();
        wv1 wv1Var = this.K3;
        boolean z3 = obj instanceof TLRPC.TL_messages_stickerSet;
        hw1 hw1Var = this.E3;
        B.t0(document, str, j, ca7Var, threadMessage, L0, wv1Var, y97Var, z, i, i2, z3, obj, hw1Var != null ? hw1Var.Y6() : null, l.longValue(), getSendMonoForumPeerId(), getSendMessageSuggestionParams());
        e02 e02Var3 = this.O3;
        if (e02Var3 != null) {
            e02Var3.v(null, true, i, 0, 0L);
        }
        if (z2) {
            setFieldText("");
        }
        rx6.d0(this.R).d(0, obj, document, (int) (System.currentTimeMillis() / 1000), false);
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
                int i = jwb.Ll;
                PorterDuff.Mode mode = PorterDuff.Mode.MULTIPLY;
                ewb ewbVar = this.K4;
                hxb.s(imageView3, i, ewbVar, mode);
                this.l2.setImageResource(R.drawable.input_suggest_paid_24);
                ImageView imageView4 = this.l2;
                int i2 = jwb.i6;
                hxb.R(imageView4, jwb.f0(I0(i2), 1, -1), null, hxb.M(i2), ewbVar);
                if (this.S7) {
                    this.l2.setTranslationX(am.M(42.0f));
                    this.o2.addView(this.l2, b1f.d(44, 44.0f, 85, 0.0f, 0.0f, 50.0f, 0.0f));
                } else {
                    this.e2.addView(this.l2, 0, b1f.o(44, 44));
                }
                this.l2.setOnClickListener(new xw1(this, b));
                this.l2.setContentDescription(jh6.M0(2131754917, null));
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
            ofFloat.addUpdateListener(new yw1(this, (byte) 10));
            this.n5.addListener(new wx1(this, z, b));
            this.n5.setDuration(220L);
            this.n5.setInterpolator(r63.h);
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

    @Override // bwb
    public final void addColorKeys(HashSet hashSet) {
        hashSet.add(Integer.valueOf(jwb.Je));
        hashSet.add(Integer.valueOf(jwb.Vf));
        hashSet.add(Integer.valueOf(jwb.p7));
        hashSet.add(Integer.valueOf(jwb.y6));
        hashSet.add(Integer.valueOf(jwb.Tf));
        hashSet.add(Integer.valueOf(jwb.Sf));
        hashSet.add(Integer.valueOf(jwb.Pe));
    }

    @Override // xcb
    public final boolean b() {
        hw1 hw1Var = this.E3;
        return hw1Var != null && hw1Var.N4();
    }

    public final void b0() {
        if (this.T0 != null) {
            return;
        }
        dy1 dy1Var = new dy1(this, getContext(), (byte) 3);
        this.T0 = dy1Var;
        dy1Var.setScaleType(ImageView.ScaleType.CENTER);
        dy1 dy1Var2 = this.T0;
        AnimatedArrowDrawable animatedArrowDrawable = new AnimatedArrowDrawable(I0(jwb.Ll), false);
        this.u4 = animatedArrowDrawable;
        dy1Var2.setImageDrawable(animatedArrowDrawable);
        this.T0.setVisibility(8);
        this.T0.setScaleX(0.1f);
        this.T0.setScaleY(0.1f);
        this.T0.setAlpha(0.0f);
        dy1 dy1Var3 = this.T0;
        int i = jwb.i6;
        hxb.R(dy1Var3, jwb.f0(I0(i), 1, -1), null, hxb.M(i), this.K4);
        this.p2.addView(this.T0, b1f.e(44, 44, 85));
        this.T0.setOnClickListener(new xw1(this, (byte) 9));
        this.T0.setContentDescription(jh6.M0(2131754879, "AccDescrExpandPanel"));
    }

    public final void b1(TL_keyboard.KeyboardButton keyboardButton) {
        hw1 hw1Var;
        boolean z = this.I3 != null && (hw1Var = this.E3) != null && hw1Var.x4 && hw1Var.c() == ((long) this.I3.f1());
        ca7 ca7Var = ((this.I3 == null || z) && !fr0.d(this.R, this.F3)) ? fi3.y(this.F3) ? this.b3 : null : this.I3;
        ca7 ca7Var2 = this.I3;
        if (ca7Var2 == null || z) {
            ca7Var2 = this.b3;
        }
        boolean u0 = u0(keyboardButton, ca7Var, ca7Var2, null);
        if (this.I3 == null || z) {
            ca7 ca7Var3 = this.b3;
            if (ca7Var3 != null && ca7Var3.k.reply_markup.single_use) {
                if (u0) {
                    o1();
                } else {
                    h2(0, 0, true, true);
                }
                li7.s1(this.R).a4.edit().putInt("answered_" + getTopicKeyString(), this.b3.f1()).commit();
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
        mwc mwcVar;
        if (!this.J1 || (mwcVar = this.S1) == null) {
            this.T1 = false;
            return;
        }
        if (this.T1 == z && z2) {
            return;
        }
        this.T1 = z;
        sd9 sd9Var = this.i1;
        if (sd9Var != null) {
            mwcVar.c(Math.round(Math.max(1.0f, (sd9Var.w - sd9Var.s) * sd9Var.r)));
        }
        if (z) {
            am.r(this.W1);
        } else if (this.S1.c.hasFocus()) {
            am.w1(this.S1.c);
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
            ofFloat.addUpdateListener(new yw1(this, (byte) 11));
            this.V1.setDuration(360L);
            this.V1.setInterpolator(r63.h);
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

    @Override // xcb
    public final boolean c() {
        hw1 hw1Var = this.E3;
        return hw1Var != null && hw1Var.X7();
    }

    public final void c0() {
        if (this.F0 != null) {
            return;
        }
        Context context = getContext();
        ewb ewbVar = this.K4;
        az1 az1Var = new az1(this, context, ewbVar);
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
        hw1 hw1Var = this.E3;
        if (hw1Var == null || hw1Var.getParentLayout() == null || !((ActionBarLayout) hw1Var.getParentLayout()).b) {
            this.F0.setWindowView(this.D3.getWindow().getDecorView());
        } else {
            this.F0.setWindowView(hw1Var.getParentLayout().getWindow().getDecorView());
        }
        TLRPC.EncryptedChat encryptedChat = hw1Var != null ? hw1Var.h : null;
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
        this.F0.setPadding(0, am.M(9.0f), 0, am.M(10.0f));
        this.F0.setBackgroundDrawable(null);
        hxb.X(this.F0, jwb.Le, ewbVar);
        hxb.G(this.F0, jwb.Yc, ewbVar);
        hxb.C(this.F0, jwb.lg, ewbVar);
        az1 az1Var3 = this.F0;
        int i3 = jwb.Me;
        hxb.A(az1Var3, i3, ewbVar);
        hxb.D(this.F0, i3, ewbVar);
        hxb.v(this.F0, jwb.Ne, ewbVar);
        hxb.y(this.F0, jwb.mg, ewbVar);
        az1 az1Var4 = this.F0;
        boolean z = this.L4;
        FrameLayout.LayoutParams d = b1f.d(-1, -2.0f, 80, 52.0f, 0.0f, z ? 50.0f : 2.0f, 1.5f);
        zx1 zx1Var = this.n2;
        zx1Var.addView(az1Var4, 1, d);
        mr9 mr9Var = new mr9(this.R, ewbVar, getContext());
        this.r2 = mr9Var;
        mr9Var.setAllowActions(false);
        this.r2.setMaxHeight(am.M(150.0f));
        this.r2.setMinHeight(am.M(88.0f));
        this.r2.setVisibility(8);
        this.r2.setPadding(am.M(8.0f), am.M(9.0f), am.M(8.0f), am.M(10.0f));
        this.r2.setOnClickListener(new xw1(this, (byte) 13));
        zx1Var.addView(this.r2, 2, b1f.d(-1, -2.0f, 80, 44.0f, 0.0f, (z ? 50 : 2) - 8, 1.5f));
        this.F0.setOnKeyListener(new bz1(this));
        this.F0.setOnEditorActionListener(new cz1(this, b));
        this.F0.addTextChangedListener(new dz1(this));
        this.F0.addTextChangedListener(new ez1(this));
        this.F0.addTextChangedListener(new zi());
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
        G2(hw1Var != null && hw1Var.getFragmentBeginToShow());
        if (hw1Var != null) {
            hw1Var.I4(false, false);
        }
        x2(this.k7);
    }

    public final rc c1() {
        rc rcVar = new rc(getContext());
        Drawable drawable = (Drawable) rcVar.b;
        rcVar.setBounds(0, 0, drawable.getIntrinsicWidth(), drawable.getIntrinsicHeight());
        am.g3(new qc(rcVar, (byte) 2), 160L);
        return rcVar;
    }

    public final void c2(boolean z) {
        hw1 hw1Var;
        kp3 kp3Var;
        byte b = 1;
        boolean z2 = (z || this.s2) && (hw1Var = this.E3) != null && !hw1Var.z() && ((kp3Var = this.j1) == null || !kp3Var.q());
        if (this.t6 != z2) {
            if (z2) {
                li7.s1(this.R).Q1().b();
            }
            this.t6 = z2;
            ImageView imageView = this.i2;
            imageView.setVisibility(0);
            imageView.animate().alpha(z2 ? 1.0f : 0.0f).scaleX(z2 ? 1.0f : 0.6f).scaleY(z2 ? 1.0f : 0.6f).setInterpolator(r63.h).setDuration(420L).withEndAction(new dx1(this, z2, b)).start();
            if (!z2) {
                xl5 xl5Var = this.N;
                if (xl5Var != null) {
                    xl5Var.f(true);
                    this.N = null;
                    return;
                }
                return;
            }
            rc rcVar = this.h2;
            Objects.requireNonNull(rcVar);
            imageView.postDelayed(new qc(rcVar, (byte) 1), 220L);
            xl5 xl5Var2 = this.N;
            if (xl5Var2 != null) {
                xl5Var2.f(true);
                this.N = null;
            }
            if (li7.e1().getInt("aihintshown", 0) < 3) {
                xl5 xl5Var3 = new xl5(getContext(), 3);
                this.N = xl5Var3;
                xl5Var3.q(true);
                this.N.u(jh6.M0(2131754989, null));
                setHintGlass(this.N);
                this.N.p(0.0f, (imageView.getWidth() / 2.0f) + am.M(4.0f));
                addView(this.N, b1f.d(-1, 200.0f, 48, 0.0f, -196.0f, 0.0f, 0.0f));
                xl5 xl5Var4 = this.N;
                xl5Var4.r0 = new fx1(this, xl5Var3, b);
                xl5Var4.d = 4000L;
                xl5Var4.w();
                li7.e1().edit().putInt("aihintshown", li7.e1().getInt("aihintshown", 0) + 1).apply();
            }
        }
    }

    @Override // hnb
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
        zx1 zx1Var = new zx1(this, getContext(), (byte) 3);
        this.f1 = zx1Var;
        byte b = 0;
        zx1Var.setVisibility(this.Q3 == null ? 8 : 0);
        this.f1.setFocusable(true);
        this.f1.setFocusableInTouchMode(true);
        this.f1.setClickable(true);
        this.n2.addView(this.f1, b1f.e(-1, 44, 80));
        ca9 ca9Var = new ca9(getContext());
        this.h1 = ca9Var;
        ca9Var.setScaleType(ImageView.ScaleType.CENTER);
        this.h1.f(R.raw.chat_audio_record_delete_2, 28, 28, null);
        this.h1.getAnimatedDrawable().p0 = true;
        this.E5 = this.h1.getAnimatedDrawable();
        C2();
        this.h1.setContentDescription(jh6.M0(2131751557, "Delete"));
        ca9 ca9Var2 = this.h1;
        int i = jwb.i6;
        pg0 f0 = jwb.f0(I0(i), 1, -1);
        dxb M = hxb.M(i);
        ewb ewbVar = this.K4;
        hxb.R(ca9Var2, f0, null, M, ewbVar);
        this.f1.addView(this.h1, b1f.c(44.0f, 44));
        this.h1.setOnClickListener(new xw1(this, (byte) 18));
        zoc zocVar = new zoc(getContext());
        this.g1 = zocVar;
        zocVar.setVisibility(4);
        zoc zocVar2 = this.g1;
        zocVar2.T = !this.i6;
        zocVar2.setRoundFrames(true);
        this.g1.setDelegate(new my1(this, b));
        this.f1.addView(this.g1, b1f.d(-1, -1.0f, 19, 56.0f, 0.0f, 8.0f, 0.0f));
        Context context = getContext();
        xoc xocVar = new xoc(context);
        TextPaint textPaint = new TextPaint(1);
        xocVar.d = textPaint;
        xocVar.e = -1L;
        textPaint.setTextSize(am.M(14.0f));
        xocVar.b = context.getDrawable(R.drawable.tooltip_arrow);
        xocVar.a = jwb.b0(am.M(5.0f), jwb.x0(null, jwb.hg, false));
        xocVar.b();
        xocVar.setTime(0);
        this.g1.setTimeHintView(xocVar);
        this.b2.addView(xocVar, b1f.d(-1, -2.0f, 80, 0.0f, 0.0f, 0.0f, 52.0f));
        sd9 sd9Var = new sd9(getContext(), ewbVar);
        this.i1 = sd9Var;
        this.f1.addView(sd9Var, b1f.d(-1, 32.0f, 19, 44.0f, 0.0f, 4.0f, 0.0f));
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
        return frameLayout.getHeight() - am.M(44.0f);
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
        SharedPreferences e1 = li7.e1();
        if (e1.getInt(sb2, 0) < 2) {
            xl5 xl5Var = this.F6;
            if (xl5Var != null && xl5Var.W && this.G6 == z) {
                return;
            }
            byte b2 = 1;
            e1.edit().putInt(sb2, e1.getInt(sb2, 0) + 1).apply();
            this.G6 = z;
            xl5 xl5Var2 = this.F6;
            if (xl5Var2 != null) {
                xl5Var2.f(true);
                this.F6 = null;
            }
            xl5 xl5Var3 = new xl5(getContext(), 3);
            this.F6 = xl5Var3;
            xl5Var3.r(13.0f);
            setHintGlass(xl5Var3);
            xl5Var3.q(true);
            xl5Var3.u(am.V2(jh6.M0(z ? 2131755005 : 2131755006, null)));
            addView(xl5Var3, b1f.d(-1, 200.0f, 48, 0.0f, 0.0f, 0.0f, 0.0f));
            v1(xl5Var3);
            getViewTreeObserver().addOnPreDrawListener(new z(this, xl5Var3, b2));
            xl5Var3.r0 = new fx1(this, xl5Var3, b);
            xl5Var3.d = 3500L;
            xl5Var3.w();
        }
    }

    @Override // nu7
    public final void didReceivedNotification(int i, int i2, Object... objArr) {
        jy1 jy1Var;
        TLRPC.ChatFull chatFull;
        TLRPC.Chat M0;
        double d;
        byte[] bArr;
        dy1 dy1Var;
        if (i == ru7.Z5) {
            if (i2 == this.R && objArr.length > 0 && ((Long) objArr[0]).longValue() == l()) {
                o2();
                return;
            }
            return;
        }
        if (i == ru7.n4) {
            tz1 tz1Var = this.V0;
            if (tz1Var != null) {
                tz1Var.Q.m1();
            }
            qz1 qz1Var = this.w2;
            if (qz1Var != null) {
                ArrayList arrayList = qz1Var.n;
                while (r4 < arrayList.size()) {
                    ((vr0) arrayList.get(r4)).invalidate();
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
        if (i == ru7.m2) {
            if (((Integer) objArr[0]).intValue() == this.v3) {
                if (this.l3 && !this.b4 && !c()) {
                    this.b4 = true;
                    li7.s1(this.S.a).Q4(this.d1 ? 7 : 1, 0, this.F3, getThreadMessageId(), null);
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
        if (i == ru7.s) {
            az1 az1Var2 = this.F0;
            if (az1Var2 == null || !az1Var2.isFocused()) {
                return;
            }
            am.w1(this.F0);
            return;
        }
        int i3 = ru7.o2;
        int i4 = ru7.p2;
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
        if (i == ru7.n2) {
            if (((Integer) objArr[0]).intValue() == this.v3) {
                boolean booleanValue = ((Boolean) objArr[1]).booleanValue();
                this.d1 = !booleanValue;
                hy1 hy1Var = this.c1;
                if (hy1Var != null) {
                    hy1Var.j(booleanValue ? n02.a : n02.b, true);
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
                l02 l02Var = this.Z0;
                if (l02Var != null) {
                    l02Var.a(this.X1);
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
        if (i == ru7.q2) {
            this.u3 = false;
            this.Q3 = null;
            this.T3 = null;
            long j = this.d1 ? 1500L : 800L;
            this.j7 = SystemClock.uptimeMillis() + j;
            am.g3(new mx1(this, b), j + 16);
            return;
        }
        if (i == ru7.r2) {
            this.j7 = 0L;
            this.Q3 = null;
            this.T3 = null;
            l02 l02Var2 = this.Z0;
            if (l02Var2 != null) {
                l02Var2.a(this.X1);
            }
            Q(true);
            this.u3 = true;
            B2(0, true);
            return;
        }
        if (i != ru7.t2) {
            if (i == ru7.v2) {
                Activity activity = this.D3;
                if (activity != null) {
                    activity.setVolumeControlStream(((Boolean) objArr[0]).booleanValue() ? 0 : TLObject.FLAG_31);
                    return;
                }
                return;
            }
            if (i == ru7.g2) {
                if (this.S3 == null || !MediaController.y().I(this.S3)) {
                    return;
                }
                ca7 ca7Var = MediaController.y().v0;
                ca7 ca7Var2 = this.S3;
                ca7Var2.b0 = ca7Var.b0;
                ca7Var2.i0 = ca7Var.i0;
                return;
            }
            if (i == ru7.B0) {
                by1 by1Var = this.R0;
                if (by1Var != null) {
                    by1Var.invalidate();
                    return;
                }
                return;
            }
            if (i == ru7.K) {
                if (((Boolean) objArr[6]).booleanValue()) {
                    return;
                }
                long longValue = ((Long) objArr[3]).longValue();
                Integer num2 = (Integer) objArr[1];
                if (longValue != this.F3 || (chatFull = this.S2) == null || chatFull.slowmode_seconds == 0 || ca7.g3(num2.intValue()) || (M0 = li7.s1(this.S.a).M0(Long.valueOf(this.S2.id))) == null || ve2.N(M0) || ve2.h0(M0)) {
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
            if (i == ru7.p1) {
                if (this.S2 != null) {
                    J2();
                    return;
                }
                return;
            }
            if (i == ru7.u2) {
                this.Q3 = null;
                this.T3 = null;
                B2(4, true);
                return;
            }
            if (i != ru7.U2) {
                if (i == ru7.b3) {
                    y2(true);
                    return;
                }
                if (i != ru7.k5) {
                    if (i == ru7.T3) {
                        p0();
                        return;
                    }
                    return;
                } else {
                    if (this.s2 && (jy1Var = this.K0) != null) {
                        jy1Var.setLocked(!djc.h(this.R).p());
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
            if (obj instanceof wmc) {
                wmc wmcVar = (wmc) obj;
                this.T3 = wmcVar;
                String str = (String) objArr[2];
                this.R3 = str;
                ArrayList<Bitmap> arrayList2 = (ArrayList) objArr[3];
                this.X1 = wmcVar.r;
                zoc zocVar = this.g1;
                if (zocVar != null) {
                    zocVar.setVideoPath(str);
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
                long e = djc.h(this.R).e();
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
                this.S3 = new ca7(djc.t0, tL_message, false, true);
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
                if (z && (dy1Var = this.g2) != null) {
                    this.k2 = 0.0f;
                    dy1Var.setAlpha(0.0f);
                    dy1Var.setScaleX(0.0f);
                    dy1Var.setScaleY(0.0f);
                }
                this.X1 = (long) (1000.0d * d);
                sd9 sd9Var = this.i1;
                String str2 = this.R3;
                if (!sd9Var.T) {
                    sd9Var.r = (float) d;
                    sd9Var.s = floatValue;
                    sd9Var.w = floatValue2;
                    sd9Var.x = false;
                    sd9Var.h.t(am.h0((int) Math.round(Math.max(1.0d, d)), false, false), false, true);
                    sd9Var.f.a(false, false);
                    tnc tncVar = sd9Var.n;
                    if (tncVar == null) {
                        tncVar = new tnc();
                        sd9Var.n = tncVar;
                        tncVar.K = new av4(sd9Var);
                    }
                    tncVar.i0(Uri.fromFile(new File(str2)), "other");
                    sd9Var.i(false);
                    sd9Var.L = 0;
                    sd9Var.M = bArr;
                    Bitmap bitmap = sd9Var.S0;
                    if (bitmap != null) {
                        bitmap.recycle();
                        sd9Var.S0 = null;
                    }
                    sd9Var.V0 = null;
                    sd9Var.W0 = false;
                    sd9Var.P0 = -1;
                    sd9Var.I0.a();
                    sd9Var.H0.a();
                    sd9Var.invalidate();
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
                if (!z || !li7.e1().getBoolean("design_voice_live_field", true) || this.N2 || this.Q3 == null) {
                    return;
                }
                D0().t();
            }
        }
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void dispatchDraw(Canvas canvas) {
        sd9 sd9Var;
        tz1 tz1Var = this.V0;
        if (tz1Var != null && tz1Var.getVisibility() == 0 && this.V0.getStickersExpandOffset() != 0.0f) {
            canvas.save();
            canvas.clipRect(0, am.M(2.0f), getMeasuredWidth(), getMeasuredHeight());
            canvas.translate(0.0f, -this.V0.getStickersExpandOffset());
            super.dispatchDraw(canvas);
            canvas.restore();
            return;
        }
        super.dispatchDraw(canvas);
        if (!this.J1 || (sd9Var = this.i1) == null || sd9Var.getTrimProgress() <= 0.0f) {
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
        zx1 zx1Var = this.o2;
        boolean z = view == view2 || view == zx1Var;
        if (z) {
            float measuredHeight = getMeasuredHeight() - this.J7.f;
            canvas.save();
            if (view == zx1Var) {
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

    @Override // xcb
    public final void e(TLRPC.Document document, String str, Object obj, y97 y97Var, boolean z, boolean z2, int i, int i2) {
        if (this.S7) {
            return;
        }
        wv1 wv1Var = this.K3;
        hw1 hw1Var = this.E3;
        if (wv1Var != null && hw1Var != null && wv1Var.f) {
            hw1Var.wc();
            return;
        }
        if (!c() || i != 0) {
            ck.X(this.R, this.F3, 1, new vx1(this, document, str, y97Var, z2, i, i2, obj, z));
            return;
        }
        ck.I(this.D3, hw1Var.a(), new ux1(this, document, str, obj, y97Var, z), this.K4);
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
        float Q2;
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
        if (this.a2 == null || this.C2 == null || this.D1 || !ae6.e(360928) || !this.C2.isShown()) {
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
        float measuredHeight = ((this.a2.getMeasuredHeight() / 2.0f) - am.M(3.0f)) + (r5[1] - r6[1]);
        RecordCircle recordCircle2 = this.C2;
        float f14 = recordCircle2.K;
        float f15 = recordCircle2.L;
        float max = (Math.max(recordCircle2.M, am.M(10.0f)) * 1.5f) + am.M(6.0f);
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
            int max2 = Math.max(1, Math.round(am.p * 0.75f));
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
            int I0 = I0(jwb.Uf) | (-16777216);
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
                iArr2[i13] = vo2.f(f18, I0, i8);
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
                        iArr4[i16] = R2(i18);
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
            s3b s3bVar = this.L5;
            if (s3bVar == null) {
                s3bVar = new s3b(2400);
                this.L5 = s3bVar;
            }
            s3bVar.a();
            this.L5.e(false);
            s3b s3bVar2 = this.L5;
            s3bVar2.u = iArr2;
            s3bVar2.t = true;
            s3bVar2.v = jwb.I.o() ? 0.12f : 0.0f;
            float f19 = width;
            this.L5.U = 0L;
            float f20 = -am.M(2400.0f);
            if (SystemClock.uptimeMillis() - this.I5 < 80) {
                f = this.K5;
                f2 = 0.0f;
            } else {
                f = 0.0f;
                f2 = 0.0f;
            }
            float max3 = Math.max(f20, Math.min(f2, f));
            boolean z2 = max3 < ((float) (-am.M(150.0f)));
            this.M5 = z2 ? max3 : 0.0f;
            this.N5 = AnimationUtils.currentAnimationTimeMillis();
            float f21 = z2 ? 0.12f : 0.2f;
            s3b s3bVar3 = this.L5;
            s3bVar3.T = 0.0f;
            s3bVar3.S = 0.0f;
            float f22 = i10;
            float min = Math.min(1.0f, 1400.0f / f22);
            float f23 = am.p;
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
                        if (Q2(i32 + 3) > (((i30 * 0.7f) / 255.0f) + f24) * min) {
                            i7 = i23;
                            f12 = f17;
                            i25 = i31;
                        } else {
                            float Q22 = Q2(i32 + 11);
                            float Q23 = Q2(i32 + 12);
                            float Q24 = Q2(i32 + 14);
                            float f26 = i27 + f16;
                            float f27 = Q22 - 0.5f;
                            i6 = i27;
                            float f28 = max2;
                            float f29 = (f27 * f28) + f26;
                            float f30 = i23 + f17;
                            i7 = i23;
                            float f31 = Q23 - 0.5f;
                            float f32 = (f31 * f28) + f30;
                            float f33 = this.R5;
                            f9 = f15;
                            f10 = f21;
                            float i33 = Utilities.i((f29 - f33) / (this.S5 - f33), 1.0f, 0.0f);
                            float f34 = (0.03f * Q24) + (i33 * f10) + 0.04f;
                            float min2 = (Math.min(f34, 0.09f) * this.M5) + f29;
                            f11 = f3;
                            float x = j10.x(f31, 3.0f, f23, f11);
                            float x2 = j10.x(f27, 2.0f, f23, measuredHeight);
                            if (z3) {
                                z = U2(min2, f32, x, x2, max3, Q2(i32 + 15));
                                f12 = f17;
                                f13 = f16;
                                this.L5.k(min2, f32, kq1.i(Q22, 0.2f, 0.38f, min2 - x, x), Math.min(f32, measuredHeight) - (((Q24 * 10.0f) + 6.0f) * f23), x, x2, z, f34, P2(iArr6, R2(i28)));
                                s3b s3bVar4 = this.L5;
                                float abs = (Math.abs(x - min2) * 1.35f) / z;
                                s3bVar4.f(Math.max(-abs, Math.min(abs, max3)));
                            } else {
                                f12 = f17;
                                f13 = f16;
                                z = gwb.z(i33, 0.16f, 0.92f, (Q2(i32 + 15) * 0.16f) + 0.5f);
                                this.L5.k(min2, f32, kq1.i(Q22, 0.25f, f24, f11 - min2, min2), Math.min(f32, measuredHeight) - (((Q24 * 22.0f) + 8.0f) * f23), x, x2, z, f34, P2(iArr6, R2(i28)));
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
                        if (Q2(i40 + 5) <= (((i39 * 0.7f) / 255.0f) + 0.3f) * f39) {
                            float Q25 = Q2(i40 + 6);
                            float Q26 = Q2(i40 + 7);
                            float Q27 = Q2(i40 + 8);
                            i = i9;
                            float f40 = Q25 - 0.5f;
                            int i41 = i24;
                            float f41 = max2;
                            float f42 = (f40 * f41) + f38 + i37;
                            float f43 = f35 + i34;
                            i2 = i34;
                            float f44 = Q26 - 0.5f;
                            float f45 = (f41 * f44) + f43;
                            float f46 = f42 - f36;
                            float f47 = f45 - f37;
                            i4 = max2;
                            float sqrt = (float) Math.sqrt((f47 * f47) + (f46 * f46));
                            if (sqrt < am.M(1.0f)) {
                                double d = Q27 * 3.141592653589793d * 2.0d;
                                float cos = (float) Math.cos(d);
                                f6 = (float) Math.sin(d);
                                f7 = cos;
                            } else {
                                f6 = f47 / sqrt;
                                f7 = f46 / sqrt;
                            }
                            float Q28 = ((Q2(i40 + 9) * 13.0f) + 7.0f) * f23 * (z3 ? 0.6f : 1.0f);
                            float f48 = Q27 * 0.05f;
                            float f49 = f7;
                            float f50 = f6;
                            float min4 = (Math.min(f48, 0.09f) * this.M5) + f42;
                            float x3 = j10.x(f44, 3.0f, f23, f3);
                            float x4 = j10.x(f40, 2.0f, f23, measuredHeight);
                            if (z3) {
                                f5 = max3;
                                Q2 = U2(min4, f45, x3, x4, max3, Q2(i40 + 10)) * 1.08f;
                                f8 = f48;
                                i5 = i35;
                                this.L5.k(min4, f45, kq1.i(Q25, 0.2f, 0.38f, min4 - x3, x3), Math.min(f45, measuredHeight) - (((Q26 * 10.0f) + 6.0f) * f23), x3, x4, Q2, f8, P2(iArr6, R2(i38)));
                                s3b s3bVar5 = this.L5;
                                float abs2 = (Math.abs(x3 - min4) * 1.35f) / Q2;
                                s3bVar5.f(Math.max(-abs2, Math.min(abs2, f5)));
                            } else {
                                f8 = f48;
                                i5 = i35;
                                f5 = max3;
                                Q2 = (Q2(i40 + 10) * 0.2f) + 0.56f;
                                this.L5.k(min4, f45, kq1.i(Q25, 0.25f, 0.3f, f3 - min4, min4), Math.min(f45, measuredHeight) - (((Q26 * 22.0f) + 8.0f) * f23), x3, x4, Q2, f8, P2(iArr6, R2(i38)));
                            }
                            s3b s3bVar6 = this.L5;
                            int i42 = s3bVar6.D;
                            int i43 = ((i42 + r15) - 1) % s3bVar6.c;
                            s3bVar6.x[i43] = f49 * Q28;
                            s3bVar6.y[i43] = f50 * Q28;
                            i3 = i41 + 1;
                            fArr2[i41] = (Q2 * 0.95f) + f8;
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
            g02Var.s = am.U1(0.85f, 1.0f, f4) * am.M(5.0f);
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
            ofFloat.addUpdateListener(new zw1(this, this.a2, am.M(3.0f) + am.M(12.0f), this.C2));
            ofFloat.addListener(new wx1(this));
            return ofFloat;
        } catch (Throwable unused) {
            return null;
        }
    }

    public final void e2() {
        hw1 hw1Var = this.E3;
        if (hw1Var == null || !ve2.V(hw1Var.e)) {
            return;
        }
        m41.b0(hw1Var).f(li7.s1(this.R).n4.r1.f(), new uw1(this, (byte) 14)).j();
    }

    public final void f0() {
        l lVar = this.D2;
        bva bvaVar = this.b2;
        if (lVar == null) {
            l lVar2 = new l(this, getContext());
            this.D2 = lVar2;
            lVar2.setVisibility(8);
            bvaVar.addView(this.D2, b1f.e(-1, -2, 80));
        }
        if (this.C2 != null) {
            return;
        }
        RecordCircle recordCircle = new RecordCircle(getContext());
        this.C2 = recordCircle;
        recordCircle.setVisibility(8);
        bvaVar.addView(this.C2, b1f.e(-1, -2, 80));
    }

    public final void f1() {
        k(false);
        dwc dwcVar = this.r1;
        byte b = 1;
        if (dwcVar != null) {
            dwcVar.i("destroy", true);
            gwc gwcVar = dwcVar.h;
            if (gwcVar != null) {
                am.E2(gwcVar);
                dwcVar.h = null;
            }
            uvc uvcVar = dwcVar.L;
            if (uvcVar != null) {
                am.E2(uvcVar);
                dwcVar.L = null;
            }
            this.r1 = null;
        }
        if (this.m1) {
            this.m1 = false;
            DictationAsr.e0(this.q1);
        }
        kp3 kp3Var = this.j1;
        if (kp3Var != null) {
            DictationAsr.e0(kp3Var.n0);
            kp3Var.o();
            qq3 qq3Var = kp3Var.F;
            if (qq3Var != null) {
                qq3Var.a();
            }
            wb2 wb2Var = kp3Var.b0;
            if (wb2Var != null) {
                wb2Var.f = null;
            }
            am.E2(kp3Var.s);
            am.E2(kp3Var.w);
            this.j1 = null;
        }
        sd9 sd9Var = this.i1;
        if (sd9Var != null) {
            sd9Var.T = true;
            tnc tncVar = sd9Var.n;
            if (tncVar != null) {
                tncVar.t0(false);
                sd9Var.n.l0();
                sd9Var.n = null;
            }
        }
        if (this.i1 != null && this.Q3 != null) {
            rx6 d0 = rx6.d0(this.R);
            long j = this.F3;
            hw1 hw1Var = this.E3;
            long c = (hw1Var == null || !hw1Var.x4) ? 0L : hw1Var.c();
            sd9 sd9Var2 = this.i1;
            float audioLeft = sd9Var2 == null ? 0.0f : sd9Var2.getAudioLeft();
            sd9 sd9Var3 = this.i1;
            d0.e2(j, c, audioLeft, sd9Var3 == null ? 1.0f : sd9Var3.getAudioRight());
        }
        this.N2 = true;
        ru7.f(this.R).n(this, ru7.n2);
        ru7.f(this.R).n(this, ru7.q2);
        ru7.f(this.R).n(this, ru7.r2);
        ru7.f(this.R).n(this, ru7.o2);
        ru7.f(this.R).n(this, ru7.Z5);
        ru7.f(this.R).n(this, ru7.p2);
        ru7.f(this.R).n(this, ru7.m2);
        ru7.f(this.R).n(this, ru7.s);
        ru7.f(this.R).n(this, ru7.t2);
        ru7.f(this.R).n(this, ru7.v2);
        ru7.f(this.R).n(this, ru7.g2);
        ru7.f(this.R).n(this, ru7.B0);
        ru7.f(this.R).n(this, ru7.K);
        ru7.f(this.R).n(this, ru7.p1);
        ru7.f(this.R).n(this, ru7.u2);
        ru7.f(this.R).n(this, ru7.U2);
        ru7.f(this.R).n(this, ru7.b3);
        ru7.f(this.R).n(this, ru7.k5);
        ru7.f(this.R).n(this, ru7.T3);
        ru7.e().n(this, ru7.n4);
        tz1 tz1Var = this.V0;
        if (tz1Var != null) {
            tz1Var.A();
        }
        uw1 uw1Var = this.I0;
        if (uw1Var != null) {
            am.r(uw1Var);
            this.I0 = null;
        }
        PowerManager.WakeLock wakeLock = this.f3;
        if (wakeLock != null) {
            try {
                wakeLock.release();
                this.f3 = null;
            } catch (Exception e) {
                lf4.g(e, true);
            }
        }
        if (this.l3 && !this.d1) {
            am.f3(new o9(this.D3, b));
        }
        bva bvaVar = this.b2;
        if (bvaVar != null) {
            bvaVar.setDelegate(null);
        }
        qy1 qy1Var = this.r0;
        if (qy1Var != null) {
            qy1Var.e = false;
            qy1Var.dismiss();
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
        this.n2.addView(this.e1, b1f.c(44.0f, -1));
        this.e1.setOnTouchListener(new r8((byte) 26));
        b6 b6Var2 = this.e1;
        SlideTextView slideTextView = new SlideTextView(getContext());
        this.Z1 = slideTextView;
        b6Var2.addView(slideTextView, b1f.d(-1, -1.0f, 0, 45.0f, 0.0f, 0.0f, 0.0f));
        LinearLayout linearLayout = new LinearLayout(getContext());
        this.d = linearLayout;
        linearLayout.setOrientation(0);
        this.d.setPadding(am.M(13.0f), 0, 0, 0);
        this.d.setFocusable(false);
        LinearLayout linearLayout2 = this.d;
        g02 g02Var = new g02(this, getContext());
        this.a2 = g02Var;
        linearLayout2.addView(g02Var, b1f.t(28, 28, 16, 0, 0, 0, 0));
        this.a2.d(k0());
        this.a2.setOnClickListener(new xw1(this, (byte) 0));
        LinearLayout linearLayout3 = this.d;
        l02 l02Var = new l02(this, getContext());
        this.Z0 = l02Var;
        linearLayout3.addView(l02Var, b1f.t(-1, -1, 16, 6, 0, 0, 0));
        this.e1.addView(this.d, b1f.e(-1, -1, 16));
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

    public lw1 getBotWebViewButton() {
        if (this.l0 == null) {
            lw1 lw1Var = new lw1(getContext());
            this.l0 = lw1Var;
            lw1Var.setVisibility(8);
            X();
            this.l0.setBotMenuButton(this.m0);
            this.n2.addView(this.l0, b1f.e(-1, -1, 80));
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

    @Override // hnb
    public float getEditFieldBottomOffset() {
        if (this.F0 == null) {
            return 0.0f;
        }
        return ((FrameLayout.LayoutParams) r1.getLayoutParams()).bottomMargin - am.M(1.5f);
    }

    @Override // hnb
    public Editable getEditText() {
        az1 az1Var = this.F0;
        if (az1Var == null) {
            return null;
        }
        return az1Var.getText();
    }

    public ca7 getEditingMessageObject() {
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

    public y44 getEmojiView() {
        return this.V0;
    }

    public float getExitTransition() {
        return this.a5;
    }

    @Override // hnb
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
        ga7 ga7Var;
        ea7 ea7Var;
        hw1 hw1Var = this.E3;
        int size = (hw1Var == null || (ga7Var = hw1Var.x5) == null || (ea7Var = ga7Var.b) == null) ? 0 : ea7Var.g.size();
        az1 az1Var = this.F0;
        if (az1Var == null || TextUtils.isEmpty(az1Var.getText())) {
            if (this.S3 == null) {
            }
            size++;
        } else {
            String obj = this.F0.getText().toString();
            cr3 cr3Var = ifa.J;
            String trim = obj.trim();
            if (trim.length() != 0) {
                while (obj.startsWith("\n")) {
                    obj = obj.substring(1);
                }
                while (obj.endsWith("\n")) {
                    obj = ku2.m(1, 0, obj);
                }
                trim = obj;
            }
            int t1 = li7.s1(this.S.a).t1();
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
        l02 l02Var = this.Z0;
        if (l02Var == null || !l02Var.a) {
            return 0L;
        }
        return l02Var.d;
    }

    public ca7 getReplyingMessageObject() {
        return this.I3;
    }

    public int getRestingFieldHeight() {
        az1 az1Var = this.F0;
        if (az1Var == null) {
            return am.M(44.0f);
        }
        FrameLayout.LayoutParams layoutParams = (FrameLayout.LayoutParams) az1Var.getLayoutParams();
        return Math.max(am.M(44.0f), this.F0.getLineHeight() + this.F0.getPaddingBottom() + this.F0.getPaddingTop() + layoutParams.topMargin + layoutParams.bottomMargin);
    }

    public int getSelectionLength() {
        az1 az1Var = this.F0;
        if (az1Var == null) {
            return 0;
        }
        try {
            return az1Var.getSelectionEnd() - this.F0.getSelectionStart();
        } catch (Exception e) {
            lf4.g(e, true);
            return 0;
        }
    }

    public View getSendButton() {
        return getSendButtonInternal().getVisibility() == 0 ? getSendButtonInternal() : this.a1;
    }

    public View getSendButtonInternal() {
        return this.K0;
    }

    public pc7 getSendMessageSuggestionParams() {
        hw1 hw1Var = this.E3;
        if (hw1Var != null) {
            return hw1Var.y5;
        }
        return null;
    }

    public long getSendMonoForumPeerId() {
        hw1 hw1Var = this.E3;
        if (hw1Var != null) {
            return hw1Var.k7();
        }
        return 0L;
    }

    public ufa getSenderSelectView() {
        return this.q0;
    }

    public bva getSizeNotifierLayout() {
        return this.b2;
    }

    public float getSlideToCancelProgress() {
        return this.X4;
    }

    public CharSequence getSlowModeTimer() {
        if (this.H0 > 0) {
            return ((kua) this.G0.c).getText();
        }
        return null;
    }

    public long getStarsPrice() {
        hw1 hw1Var = this.E3;
        return hw1Var != null ? hw1Var.getMessagesController().M1(hw1Var.a()) : li7.s1(this.R).M1(this.F3);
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
        tL_textWithEntities.entities = rx6.d0(djc.t0).Y(charSequenceArr, true, true);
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

    public wdc getTrendingStickersAlert() {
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
        int i = jwb.Ll;
        PorterDuff.Mode mode = PorterDuff.Mode.MULTIPLY;
        ewb ewbVar = this.K4;
        hxb.x(this, mutate, i, ewbVar, mode);
        hxb.x(this, mutate2, jwb.ag, ewbVar, mode);
        zo2 zo2Var = new zo2(mutate, mutate2);
        ky1 ky1Var = new ky1(this, getContext());
        this.y2 = ky1Var;
        ky1Var.setImageDrawable(zo2Var);
        this.y2.setVisibility(8);
        this.y2.setContentDescription(jh6.M0(2131745504, null));
        this.y2.setScaleType(ImageView.ScaleType.CENTER);
        ky1 ky1Var2 = this.y2;
        int i2 = jwb.i6;
        hxb.R(ky1Var2, jwb.f0(I0(i2), 1, -1), null, hxb.M(i2), ewbVar);
        this.n2.addView(this.y2, 2, b1f.e(44, 44, 85));
        this.y2.setOnClickListener(new xw1(this, (byte) 7));
        this.y2.setTranslationX(0.0f);
    }

    public final void h1() {
        this.Y2 = true;
        dwc dwcVar = this.r1;
        if (dwcVar != null) {
            dwcVar.i("chat paused", true);
        }
        if (k0() && this.u3) {
            o0();
        }
        qy1 qy1Var = this.r0;
        if (qy1Var != null) {
            qy1Var.e = false;
            qy1Var.dismiss();
        }
        if (this.o3) {
            this.a3 = true;
        }
        mx1 mx1Var = new mx1(this, (byte) 9);
        this.h7 = mx1Var;
        am.g3(mx1Var, 500L);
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
            po poVar = this.z4;
            ly1 ly1Var = this.M4;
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
                    li7.s1(this.R).a4.edit().remove("closed_botkeyboard_" + getTopicKeyString()).apply();
                    i3 = i4;
                    viewGroup = qz1Var2;
                } else {
                    i3 = 0;
                    viewGroup = null;
                }
                this.U2 = i2;
                if (this.m3 <= 0) {
                    f = 200.0f;
                    this.m3 = li7.d1().getInt("kbd_height", am.M(200.0f));
                } else {
                    f = 200.0f;
                }
                int i5 = this.n3;
                if (i5 <= 0) {
                    i5 = li7.d1().getInt("kbd_height_land3", am.M(f));
                    this.n3 = i5;
                }
                Point point = am.q;
                if (point.x <= point.y) {
                    i5 = this.m3;
                }
                hw1 hw1Var = this.E3;
                if (hw1Var != null && hw1Var.getParentLayout() != null) {
                    i5 -= ((ActionBarLayout) hw1Var.getParentLayout()).t(false);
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
                if (!am.E) {
                    am.w1(this.F0);
                }
                bva bvaVar = this.b2;
                if (bvaVar != null) {
                    this.p3 = i5;
                    bvaVar.requestLayout();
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
                            am.g3(ly1Var, 50L);
                            poVar.d();
                        }
                        requestLayout();
                    }
                }
                pbd pbdVar = this.H7;
                if (pbdVar != null) {
                    ((tbd) pbdVar).h(i5);
                }
            } else {
                if (this.R0 != null) {
                    N1(false, true);
                }
                this.U2 = -1;
                tz1 tz1Var3 = this.V0;
                if (tz1Var3 != null) {
                    if (i == 2 && !am.D && !am.E) {
                        this.v4 = false;
                        e02 e02Var = this.O3;
                        if (e02Var != null) {
                            e02Var.m(0.0f);
                        }
                        this.c2.removeView(this.V0);
                        this.V0 = null;
                    } else if (!this.X2 || this.o3 || this.o4) {
                        e02 e02Var2 = this.O3;
                        if (e02Var2 != null) {
                            e02Var2.m(0.0f);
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
                            pbd pbdVar2 = this.H7;
                            tz1 tz1Var4 = this.V0;
                            if (pbdVar2 != null) {
                                z3 = false;
                                animatorSet2.playTogether(ValueAnimator.ofFloat(tz1Var4.getMeasuredHeight()), ValueAnimator.ofFloat(0.0f, 1.0f));
                            } else {
                                z3 = false;
                                animatorSet2.playTogether(ObjectAnimator.ofFloat(tz1Var4, (Property<tz1, Float>) property, tz1Var4.getMeasuredHeight()));
                            }
                            this.W0.setInterpolator(jb.w);
                            this.W0.setDuration(250L);
                            poVar.d();
                            this.W0.addListener(new v5(this, nx1Var, (byte) 14));
                        }
                        am.g3(ly1Var, 50L);
                        requestLayout();
                        z5 = z3;
                    }
                    this.X0 = z5;
                }
                qz1 qz1Var4 = this.w2;
                if (qz1Var4 != null && qz1Var4.getVisibility() == 0) {
                    if (i != 2 || am.D || am.E) {
                        if (this.X2 && !this.o3) {
                            if (this.Y0) {
                                this.d4 = 1;
                            }
                            AnimatorSet animatorSet3 = new AnimatorSet();
                            this.W0 = animatorSet3;
                            pbd pbdVar3 = this.H7;
                            qz1 qz1Var5 = this.w2;
                            if (pbdVar3 != null) {
                                b = 0;
                                animatorSet3.playTogether(ValueAnimator.ofFloat(qz1Var5.getMeasuredHeight()));
                            } else {
                                b = 0;
                                animatorSet3.playTogether(ObjectAnimator.ofFloat(qz1Var5, (Property<qz1, Float>) property, qz1Var5.getMeasuredHeight()));
                            }
                            this.W0.setInterpolator(jb.w);
                            this.W0.setDuration(250L);
                            this.W0.addListener(new yz1(this, i, b));
                            poVar.d();
                            am.g3(ly1Var, 50L);
                            requestLayout();
                        } else if (!this.Z3) {
                            this.w2.setVisibility(8);
                        }
                    }
                    this.Y0 = false;
                }
                if (i2 == 1 && this.b3 != null) {
                    li7.s1(this.R).a4.edit().putInt("closed_botkeyboard_" + getTopicKeyString(), this.b3.f1()).apply();
                }
                r2(true);
                pbd pbdVar4 = this.H7;
                if (pbdVar4 != null) {
                    ((tbd) pbdVar4).i(z2);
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
            J();
        }
    }

    @Override // android.view.View
    public final boolean hasOverlappingRendering() {
        return false;
    }

    public final void i(TLRPC.Document document) {
        rx6.d0(this.R).c(document, (int) (System.currentTimeMillis() / 1000), true);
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
        ufa ufaVar = new ufa(getContext());
        ImageReceiver imageReceiver = new ImageReceiver(ufaVar);
        ufaVar.a = imageReceiver;
        ufaVar.b = new zc0((ewb) null);
        ufaVar.d = new Paint(1);
        Paint paint = new Paint(1);
        ufaVar.e = paint;
        imageReceiver.q0(am.M(28.0f));
        paint.setStrokeWidth(am.M(2.0f));
        paint.setStrokeCap(Paint.Cap.ROUND);
        paint.setStyle(Paint.Style.STROKE);
        ufaVar.updateColors();
        ufaVar.setContentDescription(jh6.a0("AccDescrSendAsPeer", null, 2131754770, ""));
        this.q0 = ufaVar;
        ufaVar.setOnClickListener(new xw1(this, (byte) 2));
        this.q0.setVisibility(8);
        this.n2.addView(this.q0, b1f.d(36, 36.0f, 83, 4.66f, 4.0f, 4.66f, 4.0f));
    }

    public final void i1() {
        az1 az1Var;
        this.Y2 = false;
        if (li7.e1().getBoolean("design_voice_live_field", true)) {
            byte b = 3;
            long[] jArr = {150, 500, 1200};
            for (int i = 0; i < 3; i++) {
                am.g3(new mx1(this, b), jArr[i]);
            }
        }
        mx1 mx1Var = this.h7;
        if (mx1Var != null) {
            am.r(mx1Var);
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
            e02Var.a1();
        }
        if (this.G2 == 0 && (az1Var = this.F0) != null) {
            az1Var.requestFocus();
        }
        am.H3(this.F0);
        if (am.D || this.o3 || am.E) {
            return;
        }
        this.Z3 = true;
        ly1 ly1Var = this.g4;
        am.r(ly1Var);
        am.g3(ly1Var, 100L);
    }

    public final void i2() {
        e02 e02Var = this.O3;
        if ((e02Var == null || !e02Var.e()) && fi3.y(this.F3)) {
            TLRPC.Chat M0 = li7.s1(this.S.a).M0(Long.valueOf(-this.F3));
            m41 b0 = m41.b0(this.E3);
            StringBuilder sb = new StringBuilder();
            if (ve2.p(M0)) {
                sb.append(jh6.M0(2131745257, null));
            }
            if (ve2.u(M0)) {
                if (sb.length() > 0) {
                    sb.append(", ");
                }
                sb.append(jh6.M0(2131745254, null));
            }
            if (ve2.t(M0)) {
                if (sb.length() > 0) {
                    sb.append(", ");
                }
                sb.append(jh6.M0(2131745255, null));
            }
            if (ve2.o(M0)) {
                if (sb.length() > 0) {
                    sb.append(", ");
                }
                sb.append(jh6.M0(2131745258, null));
            }
            if (ve2.l(M0)) {
                if (sb.length() > 0) {
                    sb.append(", ");
                }
                sb.append(jh6.M0(2131745259, null));
            }
            if (ve2.v(M0)) {
                if (sb.length() > 0) {
                    sb.append(", ");
                }
                sb.append(jh6.M0(2131745253, null));
            }
            if (ve2.s(M0)) {
                if (sb.length() > 0) {
                    sb.append(", ");
                }
                sb.append(jh6.M0(2131745256, null));
            }
            if (ve2.m(M0)) {
                if (sb.length() > 0) {
                    sb.append(", ");
                }
                sb.append(jh6.M0(2131745260, null));
            }
            b0.G(R.raw.passcode_lock_close, 3, jh6.a0("SendPlainTextRestrictionHint", null, 2131745242, sb.toString())).j();
        }
    }

    public final void j(TLRPC.Document document) {
        a0();
        tz1 tz1Var = this.V0;
        int i = tz1Var.d1;
        rx6.d0(i).d(0, null, document, (int) (System.currentTimeMillis() / 1000), false);
        boolean isEmpty = tz1Var.k1.isEmpty();
        tz1Var.k1 = rx6.d0(i).j0(0, true);
        q44 q44Var = tz1Var.z0;
        if (q44Var != null) {
            q44Var.f();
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
        ga7 ga7Var;
        ea7 ea7Var;
        ArrayList arrayList;
        r rVar;
        boolean z;
        ga7 ga7Var2;
        i02 s;
        uz5 uz5Var;
        boolean z2;
        boolean z3;
        boolean z4;
        String str;
        ArrayList arrayList2;
        az1 az1Var2;
        byte b = 0;
        if (!c()) {
            byte b2 = 5;
            hw1 hw1Var = this.E3;
            if ((hw1Var == null || hw1Var.g4 != 5) && !this.M7.f) {
                boolean z5 = this.k6;
                byte b3 = 16;
                jy1 jy1Var = this.K0;
                ewb ewbVar = this.K4;
                byte b4 = 1;
                if (z5 || !(((az1Var = this.F0) != null && !TextUtils.isEmpty(az1Var.getText())) || hw1Var == null || (ga7Var = hw1Var.x5) == null || (ea7Var = ga7Var.b) == null || (arrayList = ea7Var.e) == null || arrayList.isEmpty())) {
                    boolean z6 = hw1Var != null && rjc.D(hw1Var.i());
                    if (this.P0 == null) {
                        ActionBarPopupWindow$ActionBarPopupWindowLayout actionBarPopupWindow$ActionBarPopupWindowLayout = new ActionBarPopupWindow$ActionBarPopupWindowLayout(this.D3, ewbVar);
                        this.P0 = actionBarPopupWindow$ActionBarPopupWindowLayout;
                        actionBarPopupWindow$ActionBarPopupWindowLayout.setAnimationEnabled(false);
                        this.P0.setOnTouchListener(new uy1(this));
                        this.P0.setDispatchKeyEventListener(new lx1(this));
                        this.P0.setShownFromBottom(false);
                        boolean z7 = hw1Var != null && hw1Var.N4();
                        boolean z8 = !z6 && (this.H0 <= 0 || c());
                        if (z7) {
                            boolean z9 = !z8;
                            c8 c8Var = new c8(0, this.K4, getContext(), true, z9);
                            this.p6 = c8Var;
                            if (z6) {
                                c8Var.k(jh6.M0(2131745164, null), R.drawable.msg_calendar2, null);
                            } else {
                                c8Var.k(jh6.M0(2131745515, null), R.drawable.msg_calendar2, null);
                            }
                            this.p6.setMinimumWidth(am.M(196.0f));
                            this.p6.setOnClickListener(new xw1(this, (byte) 14));
                            this.P0.a(this.p6, b1f.o(-1, 44));
                            boolean z10 = uma.a;
                            SharedPreferences.Editor edit = li7.e1().edit();
                            edit.putInt("scheduledHintShows", 3);
                            edit.apply();
                            if (!z6 && this.F3 > 0) {
                                c8 c8Var2 = new c8(0, this.K4, getContext(), true, z9);
                                this.c = c8Var2;
                                c8Var2.k(jh6.M0(2131745236, null), R.drawable.msg_online, null);
                                this.c.setMinimumWidth(am.M(196.0f));
                                this.c.setOnClickListener(new xw1(this, (byte) 15));
                                this.P0.a(this.c, b1f.o(-1, 44));
                            }
                        }
                        if (z8) {
                            c8 c8Var3 = new c8(0, this.K4, getContext(), !z7, true);
                            user = null;
                            c8Var3.k(jh6.M0(2131745233, null), R.drawable.input_notify_off, null);
                            c8Var3.setMinimumWidth(am.M(196.0f));
                            c8Var3.setOnClickListener(new xw1(this, b3));
                            this.P0.a(c8Var3, b1f.o(-1, 44));
                        } else {
                            user = null;
                        }
                        vy1 vy1Var = new vy1(this, this.P0);
                        this.O0 = vy1Var;
                        vy1Var.b = false;
                        vy1Var.setAnimationStyle(R.style.PopupContextAnimation2);
                        this.O0.setOutsideTouchable(true);
                        this.O0.setClippingEnabled(true);
                        this.O0.setInputMethodMode(2);
                        this.O0.setSoftInputMode(0);
                        this.O0.getContentView().setFocusableInTouchMode(true);
                        boolean z11 = uma.a;
                        SharedPreferences.Editor edit2 = li7.e1().edit();
                        edit2.putInt("scheduledOrNoSoundHintShows", 3);
                        edit2.apply();
                        e02 e02Var = this.O3;
                        if (e02Var != null) {
                            e02Var.X1();
                        }
                    } else {
                        user = null;
                    }
                    c8 c8Var4 = this.p6;
                    if (c8Var4 != null) {
                        c8Var4.setVisibility(this.P ? 8 : 0);
                    }
                    if (this.c != null) {
                        TLRPC.User i = hw1Var == null ? user : hw1Var.i();
                        if (i != null && !i.bot) {
                            TLRPC.UserStatus userStatus = i.status;
                            if (!(userStatus instanceof TLRPC.TL_userStatusEmpty) && !(userStatus instanceof TLRPC.TL_userStatusOnline) && !(userStatus instanceof TLRPC.TL_userStatusRecently) && !(userStatus instanceof TLRPC.TL_userStatusLastMonth) && !(userStatus instanceof TLRPC.TL_userStatusLastWeek)) {
                                this.c.setVisibility(0);
                            }
                        }
                        this.c.setVisibility(8);
                    }
                    this.P0.setupRadialSelectors(I0(jwb.I5));
                    this.P0.measure(View.MeasureSpec.makeMeasureSpec(am.M(1000.0f), TLObject.FLAG_31), View.MeasureSpec.makeMeasureSpec(am.M(1000.0f), TLObject.FLAG_31));
                    this.O0.setFocusable(true);
                    int[] iArr = this.C3;
                    view.getLocationInWindow(iArr);
                    if (this.o3) {
                        int measuredHeight2 = getMeasuredHeight();
                        View view2 = this.v2;
                        if (measuredHeight2 > am.M((view2 == null || view2.getVisibility() != 0) ? 58.0f : 102.0f)) {
                            measuredHeight = view.getMeasuredHeight() + iArr[1];
                            this.O0.showAtLocation(view, 51, am.M(8.0f) + ((view.getMeasuredWidth() + iArr[0]) - this.P0.getMeasuredWidth()), measuredHeight);
                            this.O0.b();
                            jy1Var.invalidate();
                            view.performHapticFeedback(3, 2);
                            return true;
                        }
                    }
                    measuredHeight = (iArr[1] - this.P0.getMeasuredHeight()) - am.M(2.0f);
                    this.O0.showAtLocation(view, 51, am.M(8.0f) + ((view.getMeasuredWidth() + iArr[0]) - this.P0.getMeasuredWidth()), measuredHeight);
                    this.O0.b();
                    jy1Var.invalidate();
                    view.performHapticFeedback(3, 2);
                    return true;
                }
                dc7 dc7Var = this.M0;
                if (dc7Var != null) {
                    dc7Var.f(false);
                }
                am.r(this.o6);
                wy1 wy1Var = new wy1(this, getContext(), ewbVar, b);
                this.M0 = wy1Var;
                wy1Var.setOnDismissListener(new hx1(this, b4));
                boolean z12 = (this.S3 == null && ((az1Var2 = this.F0) == null || TextUtils.isEmpty(az1Var2.getText()))) ? false : true;
                ArrayList arrayList3 = new ArrayList();
                if (this.t2 != null) {
                    TLRPC.TL_message tL_message = new TLRPC.TL_message();
                    tL_message.id = 0;
                    tL_message.out = true;
                    tL_message.peer_id = li7.s1(this.R).y1(this.F3);
                    tL_message.from_id = li7.s1(this.R).y1(djc.h(this.R).e());
                    tL_message.rich_message = this.t2;
                    ca7 ca7Var = new ca7(this.R, tL_message, false, true);
                    ca7 ca7Var2 = this.I3;
                    if (ca7Var2 != null && !ca7Var2.p) {
                        ca7Var.C = ca7Var2;
                    }
                    ca7Var.W2 = Boolean.TRUE;
                    ca7Var.n0(null);
                    ca7Var.w1 = true;
                    ca7Var.B0 = true;
                    arrayList3.add(ca7Var);
                } else if (this.Q3 != null) {
                    TLRPC.TL_message tL_message2 = new TLRPC.TL_message();
                    tL_message2.id = 0;
                    tL_message2.out = true;
                    tL_message2.peer_id = li7.s1(this.R).y1(this.F3);
                    tL_message2.from_id = li7.s1(this.R).y1(djc.h(this.R).e());
                    TLRPC.TL_messageMediaDocument tL_messageMediaDocument = new TLRPC.TL_messageMediaDocument();
                    tL_message2.media = tL_messageMediaDocument;
                    tL_messageMediaDocument.voice = true;
                    tL_messageMediaDocument.document = this.Q3;
                    tL_message2.send_state = 1;
                    tL_message2.attachPath = this.R3;
                    ca7 ca7Var3 = new ca7(this.R, tL_message2, false, true);
                    ca7 ca7Var4 = this.I3;
                    if (ca7Var4 != null && !ca7Var4.p) {
                        ca7Var3.C = ca7Var4;
                    }
                    ca7Var3.W2 = Boolean.TRUE;
                    ca7Var3.n0(null);
                    ca7Var3.w1 = true;
                    ca7Var3.B0 = true;
                    arrayList3.add(ca7Var3);
                } else if (z12) {
                    TLRPC.TL_message tL_message3 = new TLRPC.TL_message();
                    tL_message3.id = 0;
                    tL_message3.out = true;
                    tL_message3.peer_id = li7.s1(this.R).y1(this.F3);
                    tL_message3.from_id = li7.s1(this.R).y1(djc.h(this.R).e());
                    az1 az1Var3 = this.F0;
                    CharSequence[] charSequenceArr = {new SpannableStringBuilder(az1Var3 == null ? "" : az1Var3.getTextToUse())};
                    ca7.d(charSequenceArr[0], true);
                    tL_message3.entities.addAll(rx6.d0(this.R).Y(charSequenceArr, true, true));
                    tL_message3.message = charSequenceArr[0].toString();
                    ca7 ca7Var5 = this.I3;
                    if (ca7Var5 != null && !ca7Var5.p) {
                        TLRPC.TL_messageReplyHeader tL_messageReplyHeader = new TLRPC.TL_messageReplyHeader();
                        ca7 ca7Var6 = this.J3;
                        if (ca7Var6 != null) {
                            tL_messageReplyHeader.flags |= 2;
                            tL_messageReplyHeader.reply_to_top_id = ca7Var6.f1();
                        }
                        tL_messageReplyHeader.flags |= 16;
                        tL_messageReplyHeader.reply_to_msg_id = this.I3.f1();
                        tL_message3.reply_to = tL_messageReplyHeader;
                    }
                    if (this.M3 != null) {
                        TLRPC.TL_messageMediaWebPage tL_messageMediaWebPage = new TLRPC.TL_messageMediaWebPage();
                        tL_messageMediaWebPage.webpage = this.M3;
                        if (hw1Var != null && (ga7Var2 = hw1Var.x5) != null && ga7Var2.o) {
                            boolean z13 = ga7Var2.q;
                            tL_messageMediaWebPage.force_small_media = z13;
                            tL_messageMediaWebPage.force_large_media = !z13;
                            tL_message3.invert_media = ga7Var2.r;
                        }
                        tL_message3.media = tL_messageMediaWebPage;
                    }
                    ca7 ca7Var7 = new ca7(this.R, tL_message3, false, false);
                    ca7 ca7Var8 = this.I3;
                    if (ca7Var8 != null && !ca7Var8.p) {
                        ca7Var7.C = ca7Var8;
                    }
                    ca7Var7.B0 = true;
                    ca7Var7.W2 = Boolean.TRUE;
                    ca7Var7.D = 0;
                    ca7Var7.n0(null);
                    ca7Var7.w1 = true;
                    arrayList3.add(ca7Var7);
                } else if (hw1Var != null && (rVar = hw1Var.q3) != null && rVar.getTextureView() != null) {
                    dc7 dc7Var2 = this.M0;
                    TextureView textureView = hw1Var.q3.getTextureView();
                    dc7Var2.getClass();
                    if (textureView != null) {
                        dc7Var2.l0 = new RectF();
                        int[] iArr2 = new int[2];
                        textureView.getLocationOnScreen(iArr2);
                        dc7Var2.l0.set(iArr2[0], iArr2[1], textureView.getWidth() + r10, textureView.getHeight() + iArr2[1]);
                    }
                    z = true;
                    this.M0.r(arrayList3);
                    if (z12 && this.Q3 == null) {
                        dc7 dc7Var3 = this.M0;
                        az1 az1Var4 = this.F0;
                        c cVar = new c(this, (byte) 26);
                        qx1 qx1Var = new qx1(this, b);
                        dc7Var3.S = az1Var4;
                        dc7Var3.U = cVar;
                        dc7Var3.V = qx1Var;
                    }
                    s = this.M0.s(jy1Var, true, new x6(b4, this, z12));
                    if (s != null && this.x6 != null && z12 && this.Q3 == null && pc.b(this.R, l()) != null) {
                        nc ncVar = this.x6;
                        s.h0 = ncVar;
                        arrayList2 = ncVar.Q;
                        if (!arrayList2.contains(s)) {
                            arrayList2.add(s);
                        }
                        s.invalidate();
                        this.M0.setOnDismissListener(new wf(this, this.x6, s, b2));
                    }
                    if ((!z12 || z) && this.F3 >= 0) {
                        this.M0.a(hw1Var);
                        this.M0.p(this.n7);
                    }
                    uz5 I = uz5.I(this, ewbVar, jy1Var);
                    if (hw1Var == null && !hw1Var.z() && !this.k6 && l() != 0 && pc.b(this.R, l()) != null) {
                        I.a(0, c1(), jh6.M0(2131755004, null), null, jwb.F8, jwb.E8, new mx1(this, (byte) 14));
                        z2 = true;
                        uz5Var = I;
                    } else if (E()) {
                        uz5Var = I;
                        z2 = false;
                    } else {
                        I.a(0, c1(), jh6.M0(2131754948, null), null, jwb.F8, jwb.E8, new mx1(this, (byte) 10));
                        uz5Var = I;
                        z2 = true;
                    }
                    z3 = hw1Var == null && rjc.D(hw1Var.i());
                    z4 = hw1Var == null && hw1Var.N4();
                    if (!z3 || (this.H0 > 0 && !c())) {
                        b4 = 0;
                    }
                    if (z2 && (z4 || b4 != 0 || (hw1Var != null && this.O3 != null && ve2.p0(hw1Var.e)))) {
                        uz5Var.k();
                    }
                    if (z4) {
                        uz5Var.b(R.drawable.msg_calendar2, jh6.M0(z3 ? 2131745164 : 2131745515, null), new mx1(this, (byte) 11), false);
                        if (!z3 && this.F3 > 0) {
                            uz5Var.b(R.drawable.msg_online, jh6.M0(2131745236, null), new mx1(this, (byte) 12), false);
                            this.c = uz5Var.B();
                        }
                    }
                    if (hw1Var == null && this.O3 != null && ve2.p0(hw1Var.e)) {
                        str = null;
                        uz5Var.b(R.drawable.input_suggest_paid_24, jh6.M0(2131746729, null), new mx1(this, (byte) 13), false);
                    } else {
                        str = null;
                    }
                    if (b4 != 0) {
                        uz5Var.b(R.drawable.input_notify_off, jh6.M0(2131745233, str), new dx1(this, z12, (byte) 3), false);
                    }
                    uz5Var.b0();
                    if (this.c != null) {
                        TLRPC.User i2 = hw1Var == null ? null : hw1Var.i();
                        if (i2 != null && !i2.bot) {
                            TLRPC.UserStatus userStatus2 = i2.status;
                            if (!(userStatus2 instanceof TLRPC.TL_userStatusEmpty) && !(userStatus2 instanceof TLRPC.TL_userStatusOnline) && !(userStatus2 instanceof TLRPC.TL_userStatusRecently) && !(userStatus2 instanceof TLRPC.TL_userStatusLastMonth) && !(userStatus2 instanceof TLRPC.TL_userStatusLastWeek)) {
                                this.c.setVisibility(0);
                            }
                        }
                        this.c.setVisibility(8);
                    }
                    this.M0.q(uz5Var);
                    this.M0.show();
                    view.performHapticFeedback(3, 2);
                    return false;
                }
                z = false;
                this.M0.r(arrayList3);
                if (z12) {
                    dc7 dc7Var32 = this.M0;
                    az1 az1Var42 = this.F0;
                    c cVar2 = new c(this, (byte) 26);
                    qx1 qx1Var2 = new qx1(this, b);
                    dc7Var32.S = az1Var42;
                    dc7Var32.U = cVar2;
                    dc7Var32.V = qx1Var2;
                }
                s = this.M0.s(jy1Var, true, new x6(b4, this, z12));
                if (s != null) {
                    nc ncVar2 = this.x6;
                    s.h0 = ncVar2;
                    arrayList2 = ncVar2.Q;
                    if (!arrayList2.contains(s)) {
                    }
                    s.invalidate();
                    this.M0.setOnDismissListener(new wf(this, this.x6, s, b2));
                }
                if (!z12) {
                }
                this.M0.a(hw1Var);
                this.M0.p(this.n7);
                uz5 I2 = uz5.I(this, ewbVar, jy1Var);
                if (hw1Var == null) {
                }
                if (E()) {
                }
                if (hw1Var == null) {
                }
                if (hw1Var == null) {
                }
                if (!z3) {
                }
                b4 = 0;
                if (z2) {
                    uz5Var.k();
                }
                if (z4) {
                }
                if (hw1Var == null) {
                }
                str = null;
                if (b4 != 0) {
                }
                uz5Var.b0();
                if (this.c != null) {
                }
                this.M0.q(uz5Var);
                this.M0.show();
                view.performHapticFeedback(3, 2);
                return false;
            }
        }
        return false;
    }

    public final void j2(boolean z) {
        hw1 hw1Var;
        kp3 kp3Var = this.j1;
        boolean z2 = true;
        boolean z3 = kp3Var != null && kp3Var.q();
        if (z3 || (!(this.s2 || z) || (hw1Var = this.E3) == null || hw1Var.z() || this.O2 != null)) {
            z2 = false;
        } else {
            li7.s1(this.R);
            boolean z4 = o21.a;
        }
        if (this.u6 == z2) {
            return;
        }
        this.u6 = z2;
        ImageView imageView = this.j2;
        imageView.setVisibility(0);
        imageView.animate().alpha(z2 ? 1.0f : 0.0f).scaleX(z2 ? 1.0f : z3 ? 0.85f : 0.6f).scaleY(z2 ? 1.0f : z3 ? 0.85f : 0.6f).setInterpolator(r63.h).setDuration((z3 || this.v6) ? 150L : 420L).withEndAction(new dx1(this, z2, (byte) 2)).start();
    }

    public final void k(boolean z) {
        hw1 hw1Var;
        if (this.z6 >= 0) {
            ConnectionsManager.getInstance(this.R).cancelRequest(this.z6, true);
            this.z6 = -1;
        }
        ly1 ly1Var = this.C6;
        if (ly1Var != null) {
            am.r(ly1Var);
            this.C6 = null;
        }
        this.A6 = false;
        nc ncVar = this.x6;
        if (ncVar != null) {
            ncVar.e(false);
        }
        m();
        if (!z || (hw1Var = this.E3) == null) {
            return;
        }
        m41.b0(hw1Var).Q(R.raw.error, 36, "Couldn't rewrite the message. It wasn't sent.").j();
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
            e02Var.O1(height);
        }
        if (this.v2 != null) {
            int currentActionBarHeight = org.telegram.ui.ActionBar.a.getCurrentActionBarHeight() + am.M(72.0f);
            boolean z = this.W3;
            on0 on0Var = this.K7;
            if (height < currentActionBarHeight) {
                if (z) {
                    this.W3 = false;
                    if (this.V3) {
                        on0Var.a(false, false);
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
                on0Var.a(true, false);
            }
        }
    }

    public final boolean k2() {
        ImageView imageView;
        if (this.O == null && (imageView = this.l2) != null && imageView.getVisibility() == 0) {
            byte b = 2;
            if (li7.e1().getInt("channelsuggesthint2", 0) < 2) {
                xl5 xl5Var = new xl5(getContext(), 3);
                this.O = xl5Var;
                xl5Var.r(13.0f);
                setHintGlass(this.O);
                this.O.q(true);
                this.O.u(jh6.a0(null, null, 2131743994, zr4.i(this.R, this.F3)));
                this.O.setPadding(am.M(12.0f), 0, am.M(12.0f), 0);
                this.O.p(1.0f, -((getWidth() - am.M(12.0f)) - ((this.l2.getMeasuredWidth() / 2.0f) + (this.l2.getX() + (this.e2.getX() + this.n2.getX())))));
                addView(this.O, b1f.d(-1, 200.0f, 48, 0.0f, -192.0f, 0.0f, 0.0f));
                xl5 xl5Var2 = this.O;
                xl5Var2.r0 = new mx1(this, b);
                xl5Var2.d = 8000L;
                xl5Var2.w();
                li7.e1().edit().putInt("channelsuggesthint2", li7.e1().getInt("channelsuggesthint2", 0) + 1).apply();
                return true;
            }
        }
        return false;
    }

    public final long l() {
        hw1 hw1Var = this.E3;
        return hw1Var != null ? hw1Var.a() : this.F3;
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
        li7.e1().edit().putInt("aihintshown", 3).apply();
        li7.s1(this.R).Q1().b();
        hw1 hw1Var = this.E3;
        long a = hw1Var != null ? hw1Var.a() : this.F3;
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
            zx1 zx1Var = this.f1;
            if ((zx1Var == null || zx1Var.getVisibility() != 0) && !this.w3 && this.K3 == null && this.I3 == null) {
                n1();
                return;
            }
            return;
        }
        zx1 zx1Var2 = this.f1;
        boolean z3 = (zx1Var2 == null || zx1Var2.getVisibility() != 0) && !this.w3 && this.K3 == null && (this.c3 == null || this.O2 != null);
        if (!z2 && z && z3 && !this.o3 && !T0()) {
            n1();
            mx1 mx1Var = this.W;
            if (mx1Var != null) {
                am.r(mx1Var);
            }
            mx1 mx1Var2 = new mx1(this, (byte) 18);
            this.W = mx1Var2;
            am.g3(mx1Var2, 200L);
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
    public final void m1(CharSequence charSequence, xkc xkcVar) {
        if (this.F0 == null) {
            return;
        }
        hw1 hw1Var = this.E3;
        long a = hw1Var != null ? hw1Var.a() : this.F3;
        Object[] objArr = 0;
        Object[] objArr2 = 0;
        byte b = 1;
        boolean z = pc.b(this.R, l()) != null;
        b1 b1Var = new b1(getContext(), this.K4);
        b1Var.G0 = new sx1(this, z, objArr2 == true ? 1 : 0);
        b1Var.k1(charSequence);
        b1Var.P2 = new mx1(this, (byte) 23);
        b1Var.a2 = new tx1((Object) this, (Object) xkcVar, (byte) (objArr == true ? 1 : 0));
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
        ofFloat2.setInterpolator(r63.h);
        ofFloat2.setDuration(250L);
        boolean z = uma.a;
        SharedPreferences.Editor edit = li7.e1().edit();
        edit.putInt("lockRecordAudioVideoHint", 3);
        edit.apply();
        animatorSet.playTogether(ofFloat2, ofFloat, ObjectAnimator.ofFloat(this, "slideToCancelProgress", 1.0f).setDuration(200L), ObjectAnimator.ofFloat(this.Z1, "cancelToProgress", 1.0f));
        animatorSet.start();
        O2();
    }

    public final ValueAnimator n(float f) {
        ValueAnimator ofFloat = ValueAnimator.ofFloat(this.y2.a, f);
        ofFloat.addUpdateListener(new yw1(this, (byte) 6));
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
                am.g3(new mx1(this, (byte) 17), 120L);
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
            e02Var.a1();
        }
        az1 az1Var = this.F0;
        if (az1Var == null || am.H3(az1Var)) {
            return;
        }
        this.F0.clearFocus();
        this.F0.requestFocus();
    }

    public final boolean n2() {
        hw1 hw1Var = this.E3;
        TLRPC.EncryptedChat encryptedChat = hw1Var != null ? hw1Var.h : null;
        return encryptedChat == null || am.Y0(encryptedChat.layer) >= 101;
    }

    public final ValueAnimator o(boolean z) {
        final float alpha = getSendButtonInternal().getAlpha();
        final float f = z ? 1.0f : 0.0f;
        final float scaleX = getSendButtonInternal().getScaleX();
        final float f2 = z ? 1.0f : 0.1f;
        final float scaleY = getSendButtonInternal().getScaleY();
        final float f3 = z ? 1.0f : 0.1f;
        if (z && alpha < 0.25f && (getSendButtonInternal() instanceof i02) && SystemClock.uptimeMillis() > this.H1) {
            i02 i02Var = (i02) getSendButtonInternal();
            i02Var.q0.e(true, 0.0f);
            i02Var.invalidate();
        }
        ValueAnimator ofFloat = ValueAnimator.ofFloat(0.0f, 1.0f);
        ofFloat.addUpdateListener(new ValueAnimator.AnimatorUpdateListener() { // from class: ox1
            @Override // android.animation.ValueAnimator.AnimatorUpdateListener
            public final void onAnimationUpdate(ValueAnimator valueAnimator) {
                int i = ChatActivityEnterView.W7;
                float floatValue = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                ChatActivityEnterView chatActivityEnterView = ChatActivityEnterView.this;
                chatActivityEnterView.getSendButtonInternal().setAlpha(am.U1(alpha, f, floatValue));
                chatActivityEnterView.getSendButtonInternal().setScaleX(am.U1(scaleX, f2, floatValue));
                chatActivityEnterView.getSendButtonInternal().setScaleY(am.U1(scaleY, f3, floatValue));
            }
        });
        return ofFloat;
    }

    public final void o0() {
        az1 az1Var;
        j0();
        kp3 kp3Var = this.j1;
        if (kp3Var != null && kp3Var.p0 && kp3Var.r == 1) {
            kp3Var.w();
        }
        az1 az1Var2 = this.F0;
        if (az1Var2 != null && az1Var2.length() > 0) {
            yx1 yx1Var = this.N4;
            yx1Var.getClass();
            ChatActivityEnterView chatActivityEnterView = yx1Var.b;
            chatActivityEnterView.h = 1.0f;
            chatActivityEnterView.v2();
            float f = this.B0 ? 0.5f : 1.0f;
            yx1 yx1Var2 = this.P4;
            yx1Var2.getClass();
            ChatActivityEnterView chatActivityEnterView2 = yx1Var2.b;
            chatActivityEnterView2.n = f;
            chatActivityEnterView2.v2();
        }
        this.W6 = this.u3 && (az1Var = this.F0) != null && az1Var.length() > 0;
        try {
            n0();
            this.W6 = false;
            by1 by1Var = this.R0;
            if (by1Var != null) {
                by1Var.invalidate();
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
        hw1 hw1Var = this.E3;
        if (org.telegram.ui.ActionBar.e.hasSheets(hw1Var)) {
            return;
        }
        h2((am.D || am.E || (hw1Var != null && hw1Var.isInBubbleMode()) || this.Y2) ? 0 : 2, 0, true, true);
        e02 e02Var = this.O3;
        if (e02Var != null) {
            e02Var.a1();
        }
        az1 az1Var = this.F0;
        if (az1Var != null) {
            az1Var.requestFocus();
        }
        am.H3(this.F0);
        if (this.Y2) {
            this.a3 = true;
            return;
        }
        if (am.D || this.o3 || am.E) {
            return;
        }
        if (hw1Var == null || !hw1Var.isInBubbleMode()) {
            this.Z3 = true;
            tz1 tz1Var = this.V0;
            if (tz1Var != null) {
                tz1Var.onTouchEvent(MotionEvent.obtain(SystemClock.uptimeMillis(), SystemClock.uptimeMillis(), 3, 0.0f, 0.0f, 0));
            }
            ly1 ly1Var = this.g4;
            am.r(ly1Var);
            am.g3(ly1Var, 100L);
        }
    }

    public final void o2() {
        jy1 jy1Var = this.K0;
        if (jy1Var != null) {
            boolean z = pc.b(this.R, l()) != null;
            nc ncVar = this.x6;
            if (ncVar == null) {
                if (!z) {
                    return;
                }
                ncVar = new nc(jy1Var);
                this.x6 = ncVar;
                jy1Var.h0 = ncVar;
                jy1Var.j0 = this;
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
        qy1 qy1Var = this.r0;
        if (qy1Var != null) {
            qy1Var.e = false;
            qy1Var.dismiss();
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
        if (motionEvent.getAction() == 0 && (Y = am.Y(this, motionEvent.getX(), motionEvent.getY())) != this.M && Y != this.N) {
            L0();
        }
        return super.onInterceptTouchEvent(motionEvent);
    }

    @Override // android.widget.FrameLayout, android.view.ViewGroup, android.view.View
    public void onLayout(boolean z, int i, int i2, int i3, int i4) {
        yy1 yy1Var;
        super.onLayout(z, i, i2, i3, i4);
        if (this.x7 == -1 || (yy1Var = this.n0) == null) {
            return;
        }
        pa6 pa6Var = (pa6) yy1Var.c.getLayoutManager();
        if (pa6Var != null) {
            pa6Var.g1(this.x7, this.y7);
        }
        this.x7 = -1;
    }

    @Override // android.widget.FrameLayout, android.view.View
    public final void onMeasure(int i, int i2) {
        zx1 zx1Var = this.o2;
        int measuredHeight = zx1Var.getMeasuredHeight();
        nq0 nq0Var = this.m0;
        ImageView imageView = this.S0;
        by1 by1Var = this.R0;
        int i3 = 0;
        if (nq0Var == null || nq0Var.getTag() == null) {
            ufa ufaVar = this.q0;
            if (ufaVar == null || ufaVar.getVisibility() != 0) {
                ((ViewGroup.MarginLayoutParams) by1Var.getLayoutParams()).leftMargin = am.M(3.0f);
                if (imageView != null) {
                    ((ViewGroup.MarginLayoutParams) imageView.getLayoutParams()).leftMargin = am.M(3.0f);
                }
                az1 az1Var = this.F0;
                if (az1Var != null) {
                    ((ViewGroup.MarginLayoutParams) az1Var.getLayoutParams()).leftMargin = am.M(50.0f);
                }
                mr9 mr9Var = this.r2;
                if (mr9Var != null) {
                    ((ViewGroup.MarginLayoutParams) mr9Var.getLayoutParams()).leftMargin = am.M(50.0f);
                }
            } else {
                int i4 = this.q0.getLayoutParams().width;
                this.q0.measure(View.MeasureSpec.makeMeasureSpec(i4, TLObject.FLAG_30), View.MeasureSpec.makeMeasureSpec(this.q0.getLayoutParams().height, TLObject.FLAG_30));
                ((ViewGroup.MarginLayoutParams) by1Var.getLayoutParams()).leftMargin = am.M(7.0f) + i4;
                if (imageView != null) {
                    ((ViewGroup.MarginLayoutParams) imageView.getLayoutParams()).leftMargin = am.M(7.0f) + i4;
                }
                az1 az1Var2 = this.F0;
                if (az1Var2 != null) {
                    ((ViewGroup.MarginLayoutParams) az1Var2.getLayoutParams()).leftMargin = am.M(54.0f) + i4;
                }
                mr9 mr9Var2 = this.r2;
                if (mr9Var2 != null) {
                    ((ViewGroup.MarginLayoutParams) mr9Var2.getLayoutParams()).leftMargin = am.M(54.0f) + i4;
                }
            }
        } else {
            this.m0.measure(i, i2);
            ViewGroup.MarginLayoutParams marginLayoutParams = (ViewGroup.MarginLayoutParams) by1Var.getLayoutParams();
            int M = am.M(10.0f);
            nq0 nq0Var2 = this.m0;
            marginLayoutParams.leftMargin = M + (nq0Var2 == null ? 0 : nq0Var2.getMeasuredWidth());
            if (imageView != null) {
                ViewGroup.MarginLayoutParams marginLayoutParams2 = (ViewGroup.MarginLayoutParams) imageView.getLayoutParams();
                int M2 = am.M(10.0f);
                nq0 nq0Var3 = this.m0;
                marginLayoutParams2.leftMargin = M2 + (nq0Var3 == null ? 0 : nq0Var3.getMeasuredWidth());
            }
            az1 az1Var3 = this.F0;
            if (az1Var3 != null) {
                ViewGroup.MarginLayoutParams marginLayoutParams3 = (ViewGroup.MarginLayoutParams) az1Var3.getLayoutParams();
                int M3 = am.M(57.0f);
                nq0 nq0Var4 = this.m0;
                marginLayoutParams3.leftMargin = M3 + (nq0Var4 == null ? 0 : nq0Var4.getMeasuredWidth());
            }
            mr9 mr9Var3 = this.r2;
            if (mr9Var3 != null) {
                ViewGroup.MarginLayoutParams marginLayoutParams4 = (ViewGroup.MarginLayoutParams) mr9Var3.getLayoutParams();
                int M4 = am.M(57.0f);
                nq0 nq0Var5 = this.m0;
                marginLayoutParams4.leftMargin = M4 + (nq0Var5 == null ? 0 : nq0Var5.getMeasuredWidth());
            }
        }
        s2();
        super.onMeasure(i, i2);
        lw1 lw1Var = this.l0;
        if (lw1Var != null) {
            nq0 nq0Var6 = this.m0;
            if (nq0Var6 != null) {
                lw1Var.setMeasuredButtonWidth(nq0Var6.getMeasuredWidth());
            }
            this.l0.getLayoutParams().height = getMeasuredHeight() - am.M(2.0f);
            measureChild(this.l0, i, i2);
        }
        S();
        T();
        if (measuredHeight <= 0 || zx1Var.getMeasuredHeight() == measuredHeight) {
            return;
        }
        while (i3 < 2) {
            ImageView imageView2 = i3 == 0 ? this.i2 : this.j2;
            imageView2.setTranslationY((imageView2.getTranslationY() + zx1Var.getMeasuredHeight()) - measuredHeight);
            imageView2.animate().translationY(0.0f).setInterpolator(r63.h).setDuration(420L).start();
            i3++;
        }
        xl5 xl5Var = this.N;
        if (xl5Var != null) {
            xl5Var.setTranslationY((xl5Var.getTranslationY() + zx1Var.getMeasuredHeight()) - measuredHeight);
            zr8.t(this.N.animate().translationY(0.0f), r63.h, 420L);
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
        zoc zocVar = this.g1;
        if (zocVar != null) {
            ArrayList arrayList = zocVar.w;
            if (zocVar.O.isEmpty()) {
                for (int i5 = 0; i5 < arrayList.size(); i5++) {
                    Bitmap bitmap = (Bitmap) arrayList.get(i5);
                    if (bitmap != null) {
                        bitmap.recycle();
                    }
                }
            }
            arrayList.clear();
            woc wocVar = zocVar.x;
            if (wocVar != null) {
                wocVar.cancel(true);
                zocVar.x = null;
            }
            zocVar.invalidate();
        }
    }

    public final void p() {
        float min;
        ca9 ca9Var = this.h1;
        if (ca9Var == null || ca9Var.getAnimatedDrawable() != this.D5) {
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
            float M = am.M(12.0f);
            this.h1.setPivotX(r5.getWidth() / 2.0f);
            this.h1.setPivotY((r5.getHeight() / 2.0f) + M);
            this.h1.setRotation(f4);
            if (this.i1 != null) {
                double radians = Math.toRadians(f4);
                float M2 = M + am.M(3.0f);
                sd9 sd9Var = this.i1;
                float sin = ((float) Math.sin(radians)) * M2;
                float cos = (1.0f - ((float) Math.cos(radians))) * M2;
                s3b s3bVar = sd9Var.I0;
                s3bVar.S = sin;
                s3bVar.T = cos;
                sd9Var.invalidate();
            }
        }
    }

    public final void p0() {
        if (!this.k1 || this.N2 || this.u3) {
            return;
        }
        kp3 kp3Var = this.j1;
        if (kp3Var == null || !kp3Var.q()) {
            if ((this.A0 && !this.S7 && sre.a(getContext())) != this.l1) {
                this.q1.run();
            }
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:24:0x0067  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void p1() {
        hw1 hw1Var;
        Editable editable;
        ko9 ko9Var;
        CharSequence[] charSequenceArr;
        ArrayList Y;
        if (this.F0 == null || (hw1Var = this.E3) == null) {
            return;
        }
        li7.s1(this.R);
        boolean z = o21.a;
        TL_iv.RichMessage richMessage = this.t2;
        if (richMessage != null) {
            ko9Var = new ko9(richMessage);
        } else {
            Editable text = this.F0.getText();
            if (!TextUtils.isEmpty(text) && TextUtils.indexOf((CharSequence) text, '`') >= 0) {
                try {
                    charSequenceArr = new CharSequence[]{new SpannableStringBuilder(text)};
                    Y = rx6.d0(this.R).Y(charSequenceArr, true, true);
                } catch (Exception e) {
                    lf4.g(e, true);
                }
                if (Y != null && !Y.isEmpty()) {
                    editable = new SpannableStringBuilder(charSequenceArr[0]);
                    ca7.b(editable, Y, false, false, false, false, 0);
                    ko9 ko9Var2 = new ko9(editable);
                    if (editable == text) {
                        int selectionStart = this.F0.getSelectionStart();
                        int selectionEnd = this.F0.getSelectionEnd();
                        if (selectionStart < 0) {
                            selectionStart = this.F0.length();
                        }
                        if (selectionEnd < 0) {
                            selectionEnd = selectionStart;
                        }
                        ko9Var2.c = selectionStart;
                        ko9Var2.d = selectionEnd;
                    }
                    ko9Var2.M = new mx1(this, (byte) 7);
                    ko9Var = ko9Var2;
                }
            }
            editable = text;
            ko9 ko9Var22 = new ko9(editable);
            if (editable == text) {
            }
            ko9Var22.M = new mx1(this, (byte) 7);
            ko9Var = ko9Var22;
        }
        ko9Var.setResourceProvider(this.K4);
        ko9Var.K = hw1Var;
        ko9Var.s = hw1Var.U;
        ko9Var.w = hw1Var.a0;
        ko9Var.L = new mx1(this, (byte) 8);
        hw1Var.presentFragment(ko9Var);
    }

    public final void p2() {
        float f;
        dy1 dy1Var = this.g2;
        if (dy1Var == null) {
            return;
        }
        float f2 = this.E + this.y + this.B7;
        jy1 jy1Var = this.K0;
        if (jy1Var != null) {
            f = jy1Var.getAlpha() * (-j10.d(56.0f, jy1Var.l(), 0));
        } else {
            f = 0.0f;
        }
        dy1Var.setTranslationX(f2 + f);
    }

    @Override // za4
    public final void q(int i, float f, float f2, ab4 ab4Var) {
        zx1 zx1Var;
        float f3 = 0.0f;
        if (i == 0) {
            mwc mwcVar = this.S1;
            if (mwcVar != null) {
                mwcVar.setVisibleHeight(f);
            }
            if (this.D2 != null) {
                if (this.J1 && this.a6 && (zx1Var = this.f1) != null && zx1Var.getVisibility() == 0) {
                    f3 = -Math.max(0.0f, f - am.M(44.0f));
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
                eca ecaVar = this.J0;
                ecaVar.setAlpha(f);
                ecaVar.setScaleX(am.U1(0.5f, 1.0f, f));
                ecaVar.setScaleY(am.U1(0.5f, 1.0f, f));
                ecaVar.setVisibility(f <= 0.0f ? 4 : 0);
            } else if (i == 3) {
                float U1 = am.U1(1.0f, 0.79f, f);
                zx1 zx1Var2 = this.p2;
                zx1Var2.setScaleX(U1);
                zx1Var2.setScaleY(am.U1(1.0f, 0.79f, f));
                float U12 = am.U1(0.79f, 1.0f, f);
                ImageView imageView = this.q2;
                imageView.setScaleX(U12);
                imageView.setScaleY(am.U1(0.79f, 1.0f, f));
                imageView.setVisibility(f <= 0.0f ? 8 : 0);
                imageView.setAlpha(f);
                jy1 jy1Var = this.K0;
                if (jy1Var != null) {
                    jy1Var.setSameWidthFactor(f);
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
            ofFloat.addUpdateListener(new yw1(this, (byte) 8));
            this.U6.setDuration(220L);
            this.U6.setInterpolator(r63.g);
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
        hw1 hw1Var;
        if (this.F0 == null || (hw1Var = this.E3) == null) {
            return;
        }
        li7.s1(this.R);
        boolean z = o21.a;
        ko9 ko9Var = new ko9(str);
        ko9Var.h = charSequence;
        ko9Var.n = charSequence2;
        ko9Var.setResourceProvider(this.K4);
        ko9Var.K = hw1Var;
        ko9Var.s = hw1Var.U;
        ko9Var.w = hw1Var.a0;
        ko9Var.M = new uw1(this, (byte) 18);
        ko9Var.L = new uw1(this, (byte) 19);
        hw1Var.presentFragment(ko9Var);
    }

    public final void q2() {
        p2();
        xwb xwbVar = this.e2;
        if (xwbVar != null) {
            xwbVar.setTranslationX(this.E + this.y + this.B7);
            xwbVar.setAlpha(SystemClock.uptimeMillis() < this.A7 ? 0.0f : this.F * this.G);
            xwbVar.setVisibility(xwbVar.getAlpha() > 0.0f ? 0 : 8);
            dy1 dy1Var = this.g2;
            if (dy1Var != null && this.k6) {
                dy1Var.setAlpha(this.k2 * this.G);
            }
        }
        ky1 ky1Var = this.y2;
        if (ky1Var != null) {
            ky1Var.setTranslationX(ky1Var.a);
        }
    }

    public final boolean r0() {
        kp3 kp3Var;
        az1 az1Var;
        if (this.b7) {
            return true;
        }
        if (!this.l1 || (kp3Var = this.j1) == null || !kp3Var.r() || this.u3) {
            return false;
        }
        return (!this.j1.s() || this.j1.r == 2) && (az1Var = this.F0) != null && az1Var.length() > 0;
    }

    public final void r1() {
        uw1 uw1Var = new uw1(this, (byte) 3);
        if (a8f.b(this.R, this.F3) || li7.s1(this.R).V3.contains(Long.valueOf(this.F3))) {
            uw1Var.run();
            return;
        }
        ck.n(this.E3, li7.s1(this.R).X1(Long.valueOf(this.F3)), new ek1(this, uw1Var, (byte) 25), new uw1(this, (byte) 4));
    }

    /* JADX WARN: Code restructure failed: missing block: B:91:0x01b2, code lost:
    
        if (android.text.TextUtils.isEmpty(r15 == null ? "" : am.p1(r15.getTextToUse())) == false) goto L119;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void r2(boolean z) {
        dy1 dy1Var;
        if (this.L4) {
            hw1 hw1Var = this.E3;
            if (hw1Var != null && !hw1Var.f6) {
                z = false;
            }
            boolean J0 = J0();
            boolean z2 = this.T7 != 1 && this.F3 > 0;
            dy1 dy1Var2 = this.m2;
            boolean z3 = dy1Var2 != null && dy1Var2.getVisibility() == 0;
            if (!J0 && !this.e3 && this.c3 == null) {
                dy1 dy1Var3 = this.m2;
                if (dy1Var3 != null) {
                    dy1Var3.setVisibility(8);
                }
            } else if (this.c3 != null) {
                if (T0() && this.U2 == 1 && this.c3.is_persistent) {
                    dy1 dy1Var4 = this.m2;
                    if (dy1Var4 != null && dy1Var4.getVisibility() != 8) {
                        this.m2.setVisibility(8);
                    }
                } else {
                    W();
                    if (this.m2.getVisibility() != 0) {
                        this.m2.setVisibility(0);
                    }
                    this.J2.a(R.drawable.input_bot2, true);
                    this.m2.setContentDescription(jh6.M0(2131754914, "AccDescrBotKeyboard"));
                }
            } else if (z2) {
                dy1 dy1Var5 = this.m2;
                if (dy1Var5 != null) {
                    dy1Var5.setVisibility(8);
                }
            } else {
                W();
                this.J2.a(R.drawable.input_bot1, true);
                this.m2.setContentDescription(jh6.M0(2131754915, "AccDescrBotCommands"));
                this.m2.setVisibility(0);
            }
            if (z2) {
                X();
            }
            dy1 dy1Var6 = this.m2;
            boolean z4 = (dy1Var6 != null && dy1Var6.getVisibility() == 0) != z3;
            nq0 nq0Var = this.m0;
            byte b = 2;
            if (nq0Var != null) {
                boolean z5 = nq0Var.x;
                nq0Var.setWebView(this.T7 == 3);
                nq0 nq0Var2 = this.m0;
                String M0 = this.T7 == 2 ? jh6.M0(2131752866, null) : this.j0;
                if (M0 == null) {
                    nq0Var2.getClass();
                    M0 = jh6.M0(2131752866, null);
                }
                String str = nq0Var2.n;
                boolean z6 = str == null || !str.equals(M0);
                nq0Var2.n = M0;
                nq0Var2.r = null;
                nq0Var2.requestLayout();
                am.W3(this.m0, z2, 0.5f, true, z);
                z4 = z4 || z6 || z5 != this.m0.x;
            }
            if (z4 && z) {
                by1 by1Var = this.R0;
                Float valueOf = Float.valueOf(by1Var.getX());
                HashMap hashMap = this.C0;
                hashMap.put(by1Var, valueOf);
                az1 az1Var = this.F0;
                if (az1Var != null) {
                    hashMap.put(az1Var, Float.valueOf(az1Var.getX()));
                }
                dy1 dy1Var7 = this.m2;
                boolean z7 = dy1Var7 != null && dy1Var7.getVisibility() == 0;
                if (z7 != z3 && (dy1Var = this.m2) != null) {
                    dy1Var.setVisibility(0);
                    if (z7) {
                        this.m2.setAlpha(0.0f);
                        this.m2.setScaleX(0.1f);
                        this.m2.setScaleY(0.1f);
                    } else if (!z7) {
                        this.m2.setAlpha(1.0f);
                        this.m2.setScaleX(1.0f);
                        this.m2.setScaleY(1.0f);
                    }
                    am.V3(this.m2, z7, 0.1f, true, 1.0f, true, new yw1(this, b));
                }
            }
            dy1 dy1Var8 = this.m2;
            if (dy1Var8 != null && dy1Var8.getVisibility() == 0) {
                az1 az1Var2 = this.F0;
            }
            b = this.k7;
            x2(b);
        }
    }

    public final void s(boolean z) {
        z99 z99Var;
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
                am.r(ucVar);
                am.g3(ucVar, 700L);
                return;
            }
        }
        this.J1 = z2;
        this.i1.setNewStyle(z2);
        FrameLayout.LayoutParams layoutParams = (FrameLayout.LayoutParams) this.i1.getLayoutParams();
        layoutParams.height = am.M(32.0f);
        layoutParams.gravity = z2 ? 83 : 19;
        layoutParams.bottomMargin = z2 ? am.M(6.0f) : 0;
        layoutParams.leftMargin = am.M(z2 ? 45.0f : 44.0f);
        layoutParams.rightMargin = am.M(z2 ? 5.0f : 4.0f);
        this.i1.setLayoutParams(layoutParams);
        zoc zocVar = this.g1;
        if (zocVar != null) {
            FrameLayout.LayoutParams layoutParams2 = (FrameLayout.LayoutParams) zocVar.getLayoutParams();
            layoutParams2.leftMargin = am.M(z2 ? 45.0f : 56.0f);
            layoutParams2.rightMargin = am.M(z2 ? 5.0f : 8.0f);
            this.g1.setLayoutParams(layoutParams2);
        }
        ca9 ca9Var = this.h1;
        if (ca9Var != null) {
            FrameLayout.LayoutParams layoutParams3 = (FrameLayout.LayoutParams) ca9Var.getLayoutParams();
            layoutParams3.gravity = z2 ? 83 : 51;
            this.h1.setLayoutParams(layoutParams3);
            if (z2) {
                if (this.D5 == null) {
                    z99 z99Var2 = new z99(R.raw.chat_audio_record_delete_outline, am.M(28.0f), am.M(28.0f), false, null);
                    this.D5 = z99Var2;
                    z99Var2.F(true);
                }
                z99Var = this.D5;
            } else {
                z99Var = this.E5;
            }
            if (z99Var != null && this.h1.getAnimatedDrawable() != z99Var) {
                this.h1.setAnimation(z99Var);
                z99Var.p0 = z99Var != this.D5;
                C2();
                this.h1.setProgress(0.0f);
            }
        }
        this.f1.setClipChildren(!z2);
        FrameLayout.LayoutParams layoutParams4 = (FrameLayout.LayoutParams) this.f1.getLayoutParams();
        layoutParams4.height = z2 ? -2 : am.M(44.0f);
        this.f1.setLayoutParams(layoutParams4);
        this.f1.setMinimumHeight(z2 ? am.M(44.0f) : 0);
        if (!z2) {
            U1(false);
            this.i1.setNewStyleDelegate(null);
            mwc mwcVar = this.S1;
            if (mwcVar != null) {
                this.f1.removeView(mwcVar);
                this.S1 = null;
                return;
            }
            return;
        }
        this.i1.setNewStyleDelegate(new ny1(this));
        if (this.S1 == null) {
            mwc mwcVar2 = new mwc(getContext(), this.K4, new oy1(this));
            this.S1 = mwcVar2;
            this.f1.addView(mwcVar2, b1f.d(-1, -2.0f, 80, 48.0f, 0.0f, 0.0f, 0.0f));
        }
        b2(false, false);
        U1(z);
        am.r(ucVar);
        am.g3(ucVar, 700L);
    }

    public final void s0() {
        float f;
        wb2 F0;
        if (this.D2 != null) {
            if (k0() && this.u3) {
                RectF rectF = this.G4;
                if (!rectF.isEmpty() && this.D2.getHeight() > 0 && (F0 = F0()) != null) {
                    this.D2.getLocationInWindow(this.Q7);
                    F0.getLocationInWindow(this.R7);
                    f = Math.min(0.0f, (((F0.getInputBubbleTop() + r3[1]) - am.M(8.0f)) - am.M(18.0f)) - (rectF.centerY() + (((r4[1] - this.D2.getTranslationY()) + this.c6) + this.d6)));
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
        pa6 pa6Var;
        int K0;
        View m;
        yy1 yy1Var = this.n0;
        if (yy1Var != null) {
            int childCount = yy1Var.c.getChildCount();
            int i = 0;
            for (int i2 = 0; i2 < childCount; i2++) {
                View childAt = this.n0.c.getChildAt(i2);
                if (i2 < 4) {
                    i += childAt.getMeasuredHeight();
                }
            }
            bva bvaVar = this.b2;
            if (i > 0) {
                d = j10.d(childCount > 4 ? 12.0f : 0.0f, (bvaVar.getMeasuredHeight() - i) - am.M(8.0f), 0);
            } else {
                d = this.o0.c.size() > 4 ? j10.d(162.8f, bvaVar.getMeasuredHeight(), 0) : j10.d((Math.max(1, Math.min(4, this.o0.c.size())) * 36) + 8, bvaVar.getMeasuredHeight(), 0);
            }
            if (this.n0.c.getPaddingTop() != d) {
                this.n0.c.setTopGlowOffset(d);
                if (this.x7 == -1 && this.n0.getVisibility() == 0 && this.n0.c.getLayoutManager() != null && (K0 = (pa6Var = (pa6) this.n0.c.getLayoutManager()).K0()) >= 0 && (m = pa6Var.m(K0)) != null) {
                    this.x7 = K0;
                    this.y7 = m.getTop() - this.n0.c.getPaddingTop();
                }
                this.n0.c.setPadding(0, d, 0, am.M(8.0f));
            }
        }
    }

    public void setAdjustPanLayoutHelper(jb jbVar) {
        this.V = jbVar;
    }

    public void setAnimatedTop(int i) {
        this.I2 = i;
    }

    public void setBotInfo(vn6 vn6Var) {
        H1(vn6Var, true);
    }

    public void setBotWebViewButtonOffsetX(float f) {
        this.R0.setTranslationX(f);
        if (this.F0 != null) {
            this.H = f;
            z2();
        }
        this.g2.setTranslationX(this.E + this.y + f);
        this.c1.setTranslationX(f);
        dy1 dy1Var = this.m2;
        if (dy1Var != null) {
            dy1Var.setTranslationX(f);
        }
    }

    public void setButtons(ca7 ca7Var) {
        J1(ca7Var, true, true);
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
        j02 j02Var = this.G0;
        if (j02Var != null) {
            j02Var.b = chatFull != null && chatFull.boosts_unrestrict > 0;
            j02Var.invalidate();
        }
        if (ve2.i0(chatFull)) {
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
            this.u2.setOnClickListener(new xw1(this, (byte) 8));
            this.u2.setContentDescription(jh6.M0(2131751313, null));
            this.u2.setVisibility(0);
            this.u2.setScaleX(0.1f);
            this.u2.setScaleY(0.1f);
            this.u2.setAlpha(0.0f);
            this.u2.animate().alpha(1.0f).scaleX(1.0f).scaleY(1.0f).setDuration(150L).setInterpolator(r63.f).start();
            this.d0 = li7.s1(this.S.a).t1();
            az1 az1Var = this.F0;
            TextPaint paint = az1Var != null ? az1Var.getPaint() : null;
            if (paint == null) {
                paint = new TextPaint();
                paint.setTextSize(am.M(18.0f));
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
            xwb xwbVar = this.e2;
            if (xwbVar != null) {
                xwbVar.setVisibility(8);
            }
            dy1 dy1Var = this.g2;
            if (dy1Var != null) {
                this.k2 = 0.0f;
                dy1Var.setAlpha(0.0f);
                dy1Var.setScaleX(0.5f);
                dy1Var.setScaleY(0.5f);
            }
            this.p2.setVisibility(8);
            ky1 ky1Var = this.y2;
            if (ky1Var != null) {
                ky1Var.setVisibility(8);
            }
        }
    }

    public void setEffectId(long j) {
        this.n7 = j;
        jy1 jy1Var = this.K0;
        if (jy1Var != null) {
            jy1Var.setEffect(j);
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
            uw1 uw1Var = new uw1(this, (byte) 26);
            this.H2 = uw1Var;
            am.g3(uw1Var, 600L);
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

    @Override // hnb
    public void setFieldText(CharSequence charSequence) {
        P1(charSequence, false);
    }

    public void setInAppInsetsController(pbd pbdVar) {
        this.H7 = pbdVar;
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
        li7.s1(this.R);
        boolean z = o21.a;
        this.t2 = richMessage;
        D2();
    }

    public void setRoundVideoUiFrameClockActive(boolean z) {
        if (this.Y1 != z) {
            this.Y1 = z;
            l02 l02Var = this.Z0;
            if (l02Var != null) {
                l02Var.setExternalFrameClock(z);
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

    public void setSideButtonsForAttach(c12 c12Var) {
        xwb xwbVar;
        c12 c12Var2 = this.I7;
        if (c12Var2 != c12Var) {
            if (c12Var2 != null) {
                c12Var2.e(0, false, true);
            }
            this.I7 = c12Var;
            dy1 dy1Var = this.g2;
            if (dy1Var == null || (xwbVar = this.e2) == null || xwbVar.getVisibility() == 0) {
                return;
            }
            boolean z = c12Var != null && R0();
            boolean z2 = (c12Var == null || z) ? false : true;
            if (c12Var != null) {
                c12Var.e(0, z && !M2(), true);
            }
            ViewPropertyAnimator viewPropertyAnimator = this.f2;
            if (viewPropertyAnimator != null) {
                viewPropertyAnimator.cancel();
            }
            ViewPropertyAnimator animate = dy1Var.animate();
            float f = z2 ? 1.0f : 0.0f;
            this.k2 = f;
            ViewPropertyAnimator duration = animate.alpha(f).scaleX(z2 ? 1.0f : 0.5f).scaleY(z2 ? 1.0f : 0.5f).setInterpolator(r63.h).setDuration(320L);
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
        if (measuredWidth > am.M(140.0f)) {
            measuredWidth = am.M(140.0f);
        }
        this.k5 = (int) ((1.0f - this.X4) * (-measuredWidth));
        long uptimeMillis = SystemClock.uptimeMillis();
        long j = this.I5;
        long j2 = uptimeMillis - j;
        if (j != 0 && j2 <= 120) {
            if (j2 > 0) {
                float f2 = this.K5;
                this.K5 = ah4.A(1.0f, (float) Math.exp((-j2) / 20.0f), (((this.k5 - this.J5) * 1000.0f) / j2) - f2, f2);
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
        az1 az1Var = this.F0;
        if (az1Var != null) {
            az1Var.setEnabled(z);
        }
    }

    public void setVoiceDraft(mx6 mx6Var) {
        boolean z;
        File file;
        String str;
        String str2;
        if (mx6Var != null) {
            boolean z2 = mx6Var.c;
            this.P = z2;
            l lVar = this.D2;
            if (lVar != null) {
                lVar.E.f(1, z2, true);
            }
            e02 e02Var = this.O3;
            TL_stories.StoryItem L0 = e02Var != null ? e02Var.L0() : null;
            MediaController y = MediaController.y();
            int i = this.R;
            long j = this.F3;
            ca7 ca7Var = this.I3;
            ca7 threadMessage = getThreadMessage();
            int i2 = this.v3;
            hw1 hw1Var = this.E3;
            tca Y6 = hw1Var != null ? hw1Var.Y6() : null;
            long sendMonoForumPeerId = getSendMonoForumPeerId();
            pc7 sendMessageSuggestionParams = getSendMessageSuggestionParams();
            if (y.y1) {
                mx6 mx6Var2 = y.C1;
                z = true;
                if (mx6Var2 != null && (str2 = mx6Var.a) != null && str2.equals(mx6Var2.a)) {
                    y.C1 = mx6Var;
                    y.f1 = i2;
                    y.n1 = ca7Var;
                    y.o1 = threadMessage;
                    y.p1 = L0;
                    y.q1 = Y6;
                    y.l1 = sendMonoForumPeerId;
                    y.m1 = sendMessageSuggestionParams;
                    return;
                }
                b40 b40Var = y.w1;
                if (b40Var != null && b40Var.b() && y.e1 != null && (file = y.h1) != null && (str = mx6Var.a) != null && str.equals(file.getAbsolutePath())) {
                    y.f1 = i2;
                    y.n1 = ca7Var;
                    y.o1 = threadMessage;
                    y.p1 = L0;
                    y.q1 = Y6;
                    y.l1 = sendMonoForumPeerId;
                    y.m1 = sendMessageSuggestionParams;
                    ru7.f(y.g1).k(ru7.q2, new Object[0]);
                    ru7.f(y.g1).k(ru7.t2, Integer.valueOf(y.f1), y.e1, y.h1.getAbsolutePath(), Boolean.TRUE, Float.valueOf(mx6Var.d), Float.valueOf(mx6Var.e));
                    return;
                }
                if (!y.W()) {
                    return;
                }
            } else {
                z = true;
            }
            long c2 = threadMessage == null ? 0L : ca7.c2(i, threadMessage.k, false, false);
            File file2 = mx6Var.a == null ? null : new File(mx6Var.a);
            if (file2 != null && file2.isFile()) {
                File file3 = file2;
                long j2 = mx6Var.b;
                if (j2 > 0) {
                    y.y1 = z;
                    y.z1 = false;
                    y.A1 = mx6Var.c;
                    y.C1 = mx6Var;
                    y.y0 = false;
                    y.s1 = (byte) 0;
                    y.g1 = i;
                    y.f1 = i2;
                    y.j1 = j;
                    long j3 = c2;
                    y.k1 = j3;
                    y.l1 = sendMonoForumPeerId;
                    y.m1 = sendMessageSuggestionParams;
                    y.n1 = ca7Var;
                    y.o1 = threadMessage;
                    y.p1 = L0;
                    y.q1 = Y6;
                    y.i1 = j2;
                    TLRPC.TL_document tL_document = new TLRPC.TL_document();
                    y.e1 = tL_document;
                    tL_document.file_reference = new byte[0];
                    tL_document.dc_id = TLObject.FLAG_31;
                    tL_document.id = uma.p();
                    y.e1.user_id = djc.h(i).e();
                    y.e1.mime_type = "audio/ogg";
                    uma.x();
                    y.h1 = file3;
                    Set set = b80.a;
                    String absolutePath = file3.getAbsolutePath();
                    if (absolutePath != null) {
                        b80.a.add(absolutePath);
                    }
                    try {
                        b40 b40Var2 = new b40(org.telegram.messenger.a.b, gf4.A(1), new ft6(y));
                        y.w1 = b40Var2;
                        if (b40Var2.c(mx6Var.b, file3)) {
                            return;
                        } else {
                            throw new IllegalStateException("Unable to restore AudioRecorderV2 draft");
                        }
                    } catch (Exception e) {
                        lf4.e("AudioRecorderV2 draft restore failed", e);
                        rx6.d0(i).E1(j, j3, null);
                        b40 b40Var3 = y.w1;
                        if (b40Var3 != null) {
                            b40Var3.b.q();
                            b40Var3.h = true;
                            y.w1 = null;
                        }
                        String absolutePath2 = file3.getAbsolutePath();
                        if (absolutePath2 != null) {
                            b80.a.remove(absolutePath2);
                        }
                        y.Y();
                        return;
                    }
                }
            }
            lf4.d("voice draft is unusable: path=" + mx6Var.a + ", durationMs=" + mx6Var.b);
            rx6.d0(i).E1(j, c2, null);
        }
    }

    public final void t(float f) {
        float i = Utilities.i((f - 0.1f) / 0.9f, 1.0f, 0.0f);
        this.n = T2(0.12f, 0.6f, f) * (this.B0 ? 0.5f : 1.0f);
        float i2 = Utilities.i(i, 1.0f, 0.0f) - 1.0f;
        this.h = am.U1(0.55f, 1.0f, j10.x(i2, 1.1f, i2, (2.1f * i2 * i2 * i2) + 1.0f));
        v2();
        this.R0.setRotation((1.0f - r63.h.getInterpolation(i)) * (-20.0f));
    }

    public final boolean t0() {
        if (!DictationAsr.M() || this.E3 == null || this.F0 == null) {
            return false;
        }
        if ((this.T2 && this.d1) || !this.z0 || this.l1) {
            return false;
        }
        return (vbf.a() && li7.e1().getBoolean("design_voice_live_field", true)) ? false : true;
    }

    public boolean t1() {
        return true;
    }

    public final void t2(boolean z) {
        if (this.T7 != 1 && this.F3 > 0) {
            X();
        }
        nq0 nq0Var = this.m0;
        if (nq0Var != null) {
            nq0Var.setWebView(J0());
        }
        r2(z);
    }

    public final void u(gfa gfaVar) {
        e02 e02Var = this.O3;
        if (e02Var != null) {
            gfaVar.H = e02Var.L0();
            gfaVar.J = this.O3.I();
        }
    }

    public final boolean u0(TL_keyboard.KeyboardButtonProto keyboardButtonProto, ca7 ca7Var, ca7 ca7Var2, mr1 mr1Var) {
        hw1 hw1Var;
        int i;
        int i2 = 0;
        if (keyboardButtonProto != null && ca7Var2 != null && ((hw1Var = this.E3) == null || hw1Var.g4 != 5)) {
            TL_keyboard.TL_inlineButtonTypeCopy tL_inlineButtonTypeCopy = (TL_keyboard.TL_inlineButtonTypeCopy) npb.a(keyboardButtonProto, TL_keyboard.TL_inlineButtonTypeCopy.class);
            TL_keyboard.TL_inlineButtonTypeUserProfile tL_inlineButtonTypeUserProfile = (TL_keyboard.TL_inlineButtonTypeUserProfile) npb.a(keyboardButtonProto, TL_keyboard.TL_inlineButtonTypeUserProfile.class);
            TL_keyboard.TL_buttonTypeRequestPeer tL_buttonTypeRequestPeer = (TL_keyboard.TL_buttonTypeRequestPeer) npb.a(keyboardButtonProto, TL_keyboard.TL_buttonTypeRequestPeer.class);
            TL_keyboard.TL_inlineButtonTypeSwitchInline tL_inlineButtonTypeSwitchInline = (TL_keyboard.TL_inlineButtonTypeSwitchInline) npb.a(keyboardButtonProto, TL_keyboard.TL_inlineButtonTypeSwitchInline.class);
            TL_keyboard.TL_inlineButtonTypeUrl tL_inlineButtonTypeUrl = (TL_keyboard.TL_inlineButtonTypeUrl) npb.a(keyboardButtonProto, TL_keyboard.TL_inlineButtonTypeUrl.class);
            if (tL_inlineButtonTypeCopy != null) {
                am.g(tL_inlineButtonTypeCopy.copy_text);
                m41.b0(hw1Var).i(jh6.a0(null, null, 2131750843, tL_inlineButtonTypeCopy.copy_text)).k(true);
                return true;
            }
            if (keyboardButtonProto instanceof TL_keyboard.TL_keyboardButton) {
                TL_keyboard.TL_keyboardButton tL_keyboardButton = (TL_keyboard.TL_keyboardButton) keyboardButtonProto;
                if (tL_keyboardButton.type instanceof TL_keyboard.TL_buttonTypeDefault) {
                    gfa b = gfa.b(tL_keyboardButton.text, this.F3, ca7Var, getThreadMessage(), null, false, null, null, null, true, 0, 0, null, false);
                    b.K = hw1Var != null ? hw1Var.Y6() : null;
                    b.O = this.n7;
                    this.n7 = 0L;
                    this.K0.setEffect(0L);
                    ifa.B(this.R).q0(b);
                    return true;
                }
            }
            Activity activity = this.D3;
            if (tL_inlineButtonTypeUrl != null) {
                if (v11.A(tL_inlineButtonTypeUrl.url)) {
                    v11.s(activity, Uri.parse(tL_inlineButtonTypeUrl.url), true, true, mr1Var);
                    return true;
                }
                ck.o0(this.E3, tL_inlineButtonTypeUrl.url, false, true, true, false, mr1Var, null, this.K4);
                return true;
            }
            if (npb.c(keyboardButtonProto, TL_keyboard.TL_buttonTypeRequestPhone.class)) {
                hw1Var.Ub(2, ca7Var2);
                return true;
            }
            if (!npb.c(keyboardButtonProto, TL_keyboard.TL_buttonTypeRequestPoll.class)) {
                if (npb.b(keyboardButtonProto)) {
                    TLRPC.Message message = ca7Var2.k;
                    long j = message.via_bot_id;
                    if (j == 0) {
                        j = message.from_id.user_id;
                    }
                    long j2 = j;
                    rz1 rz1Var = new rz1(this, ca7Var2, j2, keyboardButtonProto, ca7Var, li7.s1(this.R).X1(Long.valueOf(j)));
                    if (a8f.b(this.R, j2) || li7.s1(this.R).V3.contains(Long.valueOf(j2))) {
                        rz1Var.run();
                        return true;
                    }
                    ck.n(hw1Var, li7.s1(this.R).X1(Long.valueOf(this.F3)), new sg2((Object) this, (Object) rz1Var, j2, (byte) 16), null);
                    return true;
                }
                if (npb.c(keyboardButtonProto, TL_keyboard.TL_buttonTypeRequestGeoLocation.class)) {
                    AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(activity);
                    String M0 = jh6.M0(2131745073, "ShareYouLocationTitle");
                    ce ceVar = alertDialog$Builder.a;
                    ceVar.S = M0;
                    ceVar.U = jh6.M0(2131745075, "ShareYouLocationInfo");
                    alertDialog$Builder.j(jh6.M0(2131747489, "OK"), new bf((Object) this, (Object) ca7Var2, (Object) keyboardButtonProto, (byte) 17));
                    alertDialog$Builder.g(jh6.M0(2131752564, "Cancel"), null);
                    hw1Var.showDialog(ceVar);
                    return true;
                }
                if (npb.c(keyboardButtonProto, TL_keyboard.TL_inlineButtonTypeCallback.class) || npb.c(keyboardButtonProto, TL_keyboard.TL_inlineButtonTypeGame.class) || npb.c(keyboardButtonProto, TL_keyboard.TL_inlineButtonTypeBuy.class) || npb.c(keyboardButtonProto, TL_keyboard.TL_inlineButtonTypeUrlAuth.class)) {
                    ifa.B(this.R).m0(true, ca7Var2, keyboardButtonProto, null, null, hw1Var);
                    return true;
                }
                if (tL_inlineButtonTypeSwitchInline != null) {
                    if (!hw1Var.Va(tL_inlineButtonTypeSwitchInline)) {
                        if (!tL_inlineButtonTypeSwitchInline.same_peer) {
                            Bundle j3 = ah4.j(1, "onlySelect", "dialogsType", true);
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
                            am3 am3Var = new am3(j3);
                            am3Var.E2 = new bf((Object) this, (Object) ca7Var2, (Object) tL_inlineButtonTypeSwitchInline, (byte) 18);
                            hw1Var.presentFragment(am3Var);
                            return true;
                        }
                        TLRPC.Message message2 = ca7Var2.k;
                        long j4 = message2.from_id.user_id;
                        long j5 = message2.via_bot_id;
                        if (j5 != 0) {
                            j4 = j5;
                        }
                        TLRPC.User X1 = li7.s1(this.S.a).X1(Long.valueOf(j4));
                        if (X1 != null) {
                            setFieldText("@" + rjc.p(X1) + " " + tL_inlineButtonTypeSwitchInline.query);
                            return true;
                        }
                    }
                } else if (tL_inlineButtonTypeUserProfile != null) {
                    if (li7.s1(this.R).X1(Long.valueOf(tL_inlineButtonTypeUserProfile.user_id)) != null) {
                        Bundle bundle = new Bundle();
                        bundle.putLong("user_id", tL_inlineButtonTypeUserProfile.user_id);
                        hw1Var.presentFragment(new ProfileActivity(bundle, null));
                        return true;
                    }
                } else if (tL_buttonTypeRequestPeer != null) {
                    TLRPC.RequestPeerType requestPeerType = tL_buttonTypeRequestPeer.peer_type;
                    if (requestPeerType == null || ca7Var2.k == null) {
                        lf4.d("button.peer_type is null");
                    } else {
                        if (!(requestPeerType instanceof TLRPC.TL_requestPeerTypeCreateBot)) {
                            if ((requestPeerType instanceof TLRPC.TL_requestPeerTypeUser) && (i = tL_buttonTypeRequestPeer.max_quantity) > 1) {
                                TLRPC.TL_requestPeerTypeUser tL_requestPeerTypeUser = (TLRPC.TL_requestPeerTypeUser) requestPeerType;
                                Boolean bool = tL_requestPeerTypeUser.bot;
                                Boolean bool2 = tL_requestPeerTypeUser.premium;
                                ww1 ww1Var = new ww1(this, ca7Var2, tL_buttonTypeRequestPeer);
                                co7 co7Var = co7.l2;
                                org.telegram.ui.ActionBar.e Q = LaunchActivity.Q();
                                if (Q == null || co7.l2 != null) {
                                    return false;
                                }
                                co7 co7Var2 = new co7(Q, i, bool, bool2, ww1Var);
                                co7Var2.show();
                                co7.l2 = co7Var2;
                                return false;
                            }
                            Bundle j6 = ah4.j(15, "onlySelect", "dialogsType", true);
                            TLRPC.Message message3 = ca7Var2.k;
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
                                lf4.g(e, true);
                            }
                            am3 am3Var2 = new am3(j6);
                            am3Var2.E2 = new ww1(this, ca7Var2, tL_buttonTypeRequestPeer);
                            hw1Var.presentFragment(am3Var2);
                            return false;
                        }
                        TLRPC.User i3 = getParentFragment() != null ? getParentFragment().i() : li7.s1(this.R).X1(Long.valueOf(this.F3));
                        if (i3 != null) {
                            y23.e(getContext(), this.R, i3, (TLRPC.TL_requestPeerTypeCreateBot) tL_buttonTypeRequestPeer.peer_type, false, new tv0(this, ca7Var2, tL_buttonTypeRequestPeer, i3), this.K4, null);
                            return false;
                        }
                    }
                }
                return true;
            }
            TL_keyboard.TL_buttonTypeRequestPoll tL_buttonTypeRequestPoll = (TL_keyboard.TL_buttonTypeRequestPoll) npb.a(keyboardButtonProto, TL_keyboard.TL_buttonTypeRequestPoll.class);
            Boolean valueOf = (tL_buttonTypeRequestPoll.flags & 1) != 0 ? Boolean.valueOf(tL_buttonTypeRequestPoll.quiz) : null;
            hw1Var.na();
            o51 o51Var = hw1Var.Y1;
            if (o51Var != null) {
                o51Var.b2 = false;
                o51Var.B2.setVisibility(8);
                o51Var.f1(false, valueOf);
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

    @Override // bwb
    public final void updateColors() {
        TextPaint textPaint;
        ewb ewbVar = this.K4;
        try {
            az1 az1Var = this.F0;
            if (az1Var != null) {
                hxb.l(az1Var, 34, jwb.Me, ewbVar);
                hxb.v(this.F0, jwb.Ne, ewbVar);
                hxb.y(this.F0, jwb.mg, ewbVar);
            }
            Paint paint = this.F2;
            if (paint != null) {
                paint.setColor(I0(jwb.Sf));
            }
            j02 j02Var = this.G0;
            if (j02Var != null) {
                ((kua) j02Var.c).setTextColor(I0(jwb.Ll));
                j02Var.invalidate();
            }
            AnimatedArrowDrawable animatedArrowDrawable = this.u4;
            if (animatedArrowDrawable != null) {
                animatedArrowDrawable.a.setColor(I0(jwb.Ll));
                animatedArrowDrawable.invalidateSelf();
            }
            jy1 jy1Var = this.K0;
            if (jy1Var != null && this.L0 != 0 && jy1Var.getBackground() != null) {
                int I0 = I0((this.H0 != Integer.MAX_VALUE || Y0()) ? jwb.Pe : jwb.Ll);
                if (I0 != this.L0) {
                    this.L0 = I0;
                    jwb.H1(jy1Var.getBackground(), Color.argb(24, Color.red(I0), Color.green(I0), Color.blue(I0)), true);
                }
            }
        } catch (Exception e) {
            lf4.g(e, true);
        }
        L();
        kp3 kp3Var = this.j1;
        if (kp3Var != null) {
            kp3Var.P();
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
        l02 l02Var = this.Z0;
        if (l02Var != null && (textPaint = l02Var.G) != null) {
            textPaint.setColor(l02Var.J.I0(jwb.G6));
        }
        zoc zocVar = this.g1;
        if (zocVar != null) {
            zocVar.e.setColor(jwb.x0(null, jwb.a7, false));
            zocVar.M = 0;
            xoc xocVar = zocVar.Q;
            if (xocVar != null) {
                xocVar.b();
            }
        }
        NumberTextView numberTextView = this.c0;
        if (numberTextView != null && this.F0 != null) {
            if (this.e0 - this.d0 < 0) {
                numberTextView.setTextColor(I0(jwb.p7));
            } else {
                numberTextView.setTextColor(I0(jwb.y6));
            }
        }
        I0(jwb.Tf);
        yy1 yy1Var = this.n0;
        if (yy1Var != null) {
            yy1Var.d.setColor(jwb.x0(null, jwb.xj, false));
            rm0 rm0Var = yy1Var.r;
            if (rm0Var != null) {
                rm0Var.updateColors();
            }
            yy1Var.invalidate();
        }
        qz1 qz1Var = this.w2;
        if (qz1Var != null) {
            qz1Var.d();
        }
        int I02 = this.b1 ? I0(jwb.Ll) : -1;
        hy1 hy1Var = this.c1;
        if (hy1Var != null && (!this.t7 || I02 != this.r7)) {
            this.t7 = true;
            this.r7 = I02;
            hy1Var.setColorFilter(new PorterDuffColorFilter(I02, PorterDuff.Mode.SRC_IN));
        }
        int I03 = I0(jwb.i6);
        if (this.u7 && I03 == this.s7) {
            return;
        }
        this.u7 = true;
        this.s7 = I03;
        by1 by1Var = this.R0;
        if (by1Var != null) {
            by1Var.setBackground(jwb.f0(I03, 1, -1));
        }
        ImageView imageView = this.S0;
        if (imageView != null) {
            float M = am.M(19.0f);
            int M2 = am.M(1.0f);
            int M3 = am.M(3.0f);
            imageView.setBackground(jwb.W(M, I03, M2, M3, M2, M3));
        }
    }

    public final void v(float f) {
        this.U1 = f;
        sd9 sd9Var = this.i1;
        if (sd9Var != null) {
            sd9Var.setNewContentAlpha(1.0f);
            this.i1.setAlpha(Math.max(0.0f, 1.0f - (1.8f * f)));
            float U1 = am.U1(1.0f, 0.94f, f);
            this.i1.setPivotX(am.M(17.0f));
            this.i1.setPivotY(r4.getHeight() / 2.0f);
            this.i1.setScaleX(U1);
            this.i1.setScaleY(U1);
            this.i1.setTranslationX((-am.M(20.0f)) * f);
            this.i1.setVisibility(f >= 1.0f ? 4 : 0);
        }
        mwc mwcVar = this.S1;
        if (mwcVar != null) {
            mwcVar.setModeProgress(f);
            this.S1.setVisibility(f <= 0.0f ? 8 : 0);
        }
    }

    public final void v0() {
        ga7 ga7Var;
        pc7 b;
        TLRPC.Chat chat;
        int i;
        pc7 b2;
        ca7 ca7Var = this.O2;
        if (ca7Var != null) {
            boolean r5 = ca7Var.r5();
            hw1 hw1Var = this.E3;
            if (r5 && !ve2.z(this.R, 24, ca7.B0(this.O2.k))) {
                if (hw1Var == null || (b2 = hw1Var.y5) == null) {
                    b2 = pc7.b(this.O2.k.suggested_post);
                }
                if (!o5b.R(this.R, b2.a)) {
                    if (hw1Var != null) {
                        hw1Var.yc(b2);
                        return;
                    }
                    return;
                }
            }
            if (this.d0 - this.e0 < 0) {
                NumberTextView numberTextView = this.c0;
                if (numberTextView != null) {
                    am.D3(3.5f, numberTextView, null);
                    try {
                        this.c0.performHapticFeedback(3, 2);
                    } catch (Exception unused) {
                    }
                }
                if (li7.s1(this.R).N3() || li7.s1(this.R).n4.r1.f() <= this.e0) {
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
                    am.g3(new uw1(this, b3), 200L);
                }
            }
            az1 az1Var = this.F0;
            CharSequence textToUse = az1Var == null ? "" : az1Var.getTextToUse();
            ca7 ca7Var2 = this.O2;
            if (ca7Var2 == null || ca7Var2.D != 19) {
                textToUse = am.p1(textToUse);
            }
            CharSequence[] charSequenceArr = {textToUse};
            if (TextUtils.isEmpty(charSequenceArr[0])) {
                TLRPC.MessageMedia messageMedia = this.O2.k.media;
                if ((messageMedia instanceof TLRPC.TL_messageMediaWebPage) || (messageMedia instanceof TLRPC.TL_messageMediaEmpty) || messageMedia == null) {
                    am.D3(-3.0f, this.F0, null);
                    gy0.E.a();
                    return;
                }
            }
            ArrayList Y = rx6.d0(this.R).Y(charSequenceArr, n2(), true);
            if (!TextUtils.equals(charSequenceArr[0], this.O2.v) || ((Y != null && !Y.isEmpty()) || !this.O2.k.entities.isEmpty() || (this.O2.k.media instanceof TLRPC.TL_messageMediaWebPage))) {
                ca7 ca7Var3 = this.O2;
                ca7Var3.y1 = charSequenceArr[0];
                ca7Var3.z1 = Y;
                ca7Var3.A1 = this.N3;
                if (hw1Var != null && (chat = hw1Var.e) != null && (((i = ca7Var3.D) == 0 || i == 19) && !ve2.m(chat))) {
                    ca7 ca7Var4 = this.O2;
                    ca7Var4.A1 = false;
                    TLRPC.Message message = ca7Var4.k;
                    message.flags &= -513;
                    message.media = null;
                } else if (hw1Var == null || (ga7Var = hw1Var.x5) == null) {
                    ca7 ca7Var5 = this.O2;
                    ca7Var5.A1 = false;
                    int i2 = ca7Var5.D;
                    if (i2 == 0 || i2 == 19) {
                        TLRPC.Message message2 = ca7Var5.k;
                        message2.flags |= 512;
                        message2.media = new TLRPC.TL_messageMediaEmpty();
                    }
                } else {
                    if (hw1Var.Y5 instanceof TLRPC.TL_webPagePending) {
                        ca7 ca7Var6 = this.O2;
                        ca7Var6.A1 = false;
                        int i3 = ca7Var6.D;
                        if (i3 == 0 || i3 == 19) {
                            ca7Var6.k.media = new TLRPC.TL_messageMediaEmpty();
                            this.O2.k.flags |= 512;
                        }
                    } else {
                        TLRPC.WebPage webPage = ga7Var.v;
                        ca7 ca7Var7 = this.O2;
                        if (webPage != null) {
                            ca7Var7.A1 = false;
                            TLRPC.Message message3 = ca7Var7.k;
                            message3.flags |= 512;
                            message3.media = new TLRPC.TL_messageMediaWebPage();
                            this.O2.k.media.webpage = hw1Var.x5.v;
                        } else {
                            ca7Var7.A1 = false;
                            int i4 = ca7Var7.D;
                            if (i4 == 0 || i4 == 19) {
                                TLRPC.Message message4 = ca7Var7.k;
                                message4.flags |= 512;
                                message4.media = new TLRPC.TL_messageMediaEmpty();
                            }
                        }
                    }
                    TLRPC.Message message5 = this.O2.k;
                    ga7 ga7Var2 = hw1Var.x5;
                    message5.invert_media = ga7Var2.r;
                    if (ga7Var2.o) {
                        TLRPC.MessageMedia messageMedia2 = message5.media;
                        if (messageMedia2 instanceof TLRPC.TL_messageMediaWebPage) {
                            boolean z = ga7Var2.q;
                            messageMedia2.force_small_media = z;
                            messageMedia2.force_large_media = !z;
                        }
                    }
                }
                if (this.O2.r5()) {
                    gfa a = gfa.a(ca7.B0(this.O2.k), this.O2.y1.toString());
                    if (hw1Var == null || (b = hw1Var.y5) == null) {
                        b = pc7.b(this.O2.k.suggested_post);
                    }
                    a.T = b;
                    a.R = fi3.n(this.O2.k.saved_peer_id);
                    a.G = this.O2.u2();
                    ca7 ca7Var8 = this.O2;
                    a.r = ca7Var8;
                    a.D = ca7Var8;
                    boolean z2 = ca7Var8.F0() instanceof TLRPC.TL_document;
                    ca7 ca7Var9 = this.O2;
                    if (z2) {
                        a.g = (TLRPC.TL_document) ca7Var9.F0();
                        a.b = a.a;
                        a.a = null;
                    } else {
                        TLRPC.MessageMedia messageMedia3 = ca7Var9.k.media;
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
                    ifa.B(this.R).q0(a);
                } else {
                    ifa B = ifa.B(this.R);
                    ca7 ca7Var10 = this.O2;
                    B.s(ca7Var10, null, null, null, null, null, null, null, false, ca7Var10.u2(), null);
                }
            }
            M1(null, null, false);
        }
    }

    public final void v1(xl5 xl5Var) {
        float f;
        jy1 jy1Var = this.K0;
        if (jy1Var == null || getWidth() == 0) {
            return;
        }
        az1 az1Var = this.F0;
        Editable text = az1Var != null ? az1Var.getText() : null;
        if (text == null || TextUtils.isEmpty(text.toString().trim())) {
            if (xl5Var.W) {
                xl5Var.f(true);
                return;
            }
            return;
        }
        getLocationInWindow(this.H6);
        boolean z = jy1Var.getParent() instanceof View;
        int[] iArr = this.I6;
        if (z) {
            ((View) jy1Var.getParent()).getLocationInWindow(iArr);
            iArr[0] = jy1Var.getLeft() + iArr[0];
            iArr[1] = jy1Var.getTop() + iArr[1];
        } else {
            jy1Var.getLocationInWindow(iArr);
        }
        float width = jy1Var.getWidth() / 2.0f;
        RectF rectF = this.J6;
        jy1Var.d(rectF);
        if (rectF.width() > 0.0f) {
            float f2 = rectF.top;
            float centerX = rectF.centerX();
            f = f2;
            width = centerX;
        } else {
            f = 0.0f;
        }
        RectF rectF2 = jy1Var.y0;
        if (rectF2 != null && rectF2.width() > 0.0f && Math.abs(rectF2.width() - rectF2.height()) < 1.0f) {
            width = rectF2.centerX();
        }
        float f3 = (iArr[0] - r1[0]) + width;
        float M = ((iArr[1] - r1[1]) + f) - am.M(5.0f);
        int max = Math.max(0, Math.min(am.M(8.0f), (int) Math.floor((getWidth() - f3) - am.M(28.0f))));
        if (xl5Var.getPaddingRight() != max) {
            xl5Var.setPadding(am.M(8.0f), 0, max, 0);
        }
        xl5Var.p(1.0f, -((getWidth() - max) - f3));
        float M2 = M - am.M(200.0f);
        if (Math.abs(xl5Var.getTranslationY() - M2) > 0.5f) {
            xl5Var.setTranslationY(M2);
        }
    }

    public final void v2() {
        float f = (1.0f - this.A1) * this.y1;
        float U1 = f > 0.0f ? am.U1(1.0f, 0.6f, f) : 1.0f;
        float f2 = this.r * this.h * U1;
        by1 by1Var = this.R0;
        by1Var.setScaleX(f2);
        by1Var.setScaleY(this.r * this.h * U1);
        by1Var.setAlpha((1.0f - f) * this.s * this.n);
    }

    public boolean w() {
        return false;
    }

    public final void w0(Canvas canvas, boolean z) {
        if (this.i6) {
            int A = (int) ah4.A(1.0f, this.m6, jwb.i3.getIntrinsicHeight(), this.I2);
            View view = this.v2;
            if (view != null && view.getVisibility() == 0) {
                A = (int) (((1.0f - getTopViewEnterProgress()) * this.v2.getLayoutParams().height) + A);
            }
            int intrinsicHeight = jwb.i3.getIntrinsicHeight() + A;
            if (z) {
                jwb.i3.setAlpha((int) (this.m6 * 255.0f));
                jwb.i3.setBounds(0, A, getMeasuredWidth(), intrinsicHeight);
                jwb.i3.draw(canvas);
            }
            int I0 = I0(jwb.Je);
            Paint paint = this.l6;
            paint.setColor(I0);
            canvas.drawRect(0.0f, intrinsicHeight, getWidth(), getHeight(), paint);
        }
    }

    public final void w1() {
        xwb xwbVar = this.e2;
        if (xwbVar != null) {
            boolean z = this.F < 0.05f || xwbVar.getVisibility() != 0 || xwbVar.getAlpha() < 0.05f;
            if (z && this.F >= 0.05f) {
                this.F = 0.0f;
                q2();
            }
            if (z && this.y > am.M(8.0f)) {
                this.y = am.M(8.0f);
                q2();
            }
            if (z) {
                xwbVar.setPivotX(xwbVar.getWidth());
                xwbVar.setPivotY(xwbVar.getHeight() / 2.0f);
                xwbVar.setScaleX(0.88f);
                xwbVar.setScaleY(0.88f);
            }
        }
    }

    public final void w2(boolean z) {
        boolean z2;
        boolean z3;
        String str;
        TLRPC.TL_forumTopic tL_forumTopic;
        String str2;
        ca7 ca7Var;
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
                zv3 zv3Var = az1Var2.v0;
                if (zv3Var != null) {
                    if (!jh6.a0 && z) {
                        z4 = true;
                    }
                    zv3Var.t(str3, z4, true);
                    return;
                }
                return;
            }
            if (!this.A0 && !S0()) {
                SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder(" d ".concat(jh6.M0(2131746879, "PlainTextRestrictedHint")));
                spannableStringBuilder.setSpan(new wo2(R.drawable.msg_mini_lock3, 0), 1, 2, 0);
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
            hw1 hw1Var = this.E3;
            boolean z5 = hw1Var != null && hw1Var.g4 == 8 && hw1Var.i4;
            long M1 = hw1Var != null ? hw1Var.getMessagesController().M1(hw1Var.a()) : 0L;
            if (M1 > 0) {
                M1 *= getMessagesCount();
            }
            int i2 = hw1Var != null ? hw1Var.g4 : -1;
            if (i2 == 9) {
                this.F0.setHintText(jh6.M0(2131742372, null));
                return;
            }
            if (i2 == 5) {
                if ("hello".equalsIgnoreCase(hw1Var.f4)) {
                    this.F0.setHintText(jh6.M0(2131752742, null));
                    return;
                }
                boolean equalsIgnoreCase = "away".equalsIgnoreCase(hw1Var.f4);
                az1 az1Var3 = this.F0;
                if (equalsIgnoreCase) {
                    az1Var3.setHintText(jh6.M0(2131752811, null));
                    return;
                } else {
                    az1Var3.setHintText(jh6.M0(2131752647, null));
                    return;
                }
            }
            wo2[] wo2VarArr = this.i7;
            if (z5) {
                this.F0.setHintText(M1 > 0 ? t7b.U0(jh6.a0(null, null, 2131743975, jh6.E((int) M1, ','), wo2VarArr)) : jh6.a0(null, null, 2131743976, new Object[0]));
                wo2 wo2Var = wo2VarArr[0];
                if (wo2Var != null) {
                    wo2Var.H = 0.9f;
                    return;
                }
                return;
            }
            if (this.Q2 != null) {
                this.F0.setHintText(jh6.M0(2131752681, null));
                return;
            }
            ca7 ca7Var2 = this.I3;
            if (ca7Var2 != null && (replyMarkup2 = ca7Var2.k.reply_markup) != null && !TextUtils.isEmpty(replyMarkup2.placeholder)) {
                this.F0.s(this.I3.k.reply_markup.placeholder, z);
                return;
            }
            if (this.O2 != null) {
                this.F0.setHintText(this.P2 ? jh6.M0(2131752536, null) : jh6.M0(2131743502, null));
                return;
            }
            if (M1 > 0) {
                this.F0.setHintText(t7b.a1(false, jh6.a0(null, null, 2131743500, jh6.E((int) M1, ',')), wo2VarArr));
                wo2 wo2Var2 = wo2VarArr[0];
                if (wo2Var2 != null) {
                    wo2Var2.H = 0.9f;
                    return;
                }
                return;
            }
            if (this.Y0 && (ca7Var = this.b3) != null && (replyMarkup = ca7Var.k.reply_markup) != null && !TextUtils.isEmpty(replyMarkup.placeholder)) {
                this.F0.s(this.b3.k.reply_markup.placeholder, z);
                return;
            }
            if (hw1Var != null && hw1Var.V7()) {
                ca7 ca7Var3 = this.J3;
                if (ca7Var3 != null && (tL_forumTopic = ca7Var3.j1) != null && (str2 = tL_forumTopic.title) != null) {
                    this.F0.s(jh6.a0(null, null, 2131743499, str2), z);
                    return;
                }
                TLRPC.TL_forumTopic f = li7.s1(this.R).j4.f(hw1Var.e.id, 1L);
                if (f == null || (str = f.title) == null) {
                    this.F0.s(jh6.M0(2131743502, null), z);
                    return;
                } else {
                    this.F0.s(jh6.a0(null, null, 2131743499, str), z);
                    return;
                }
            }
            if (fi3.y(this.F3)) {
                TLRPC.Chat M0 = li7.s1(this.S.a).M0(Long.valueOf(-this.F3));
                TLRPC.ChatFull N0 = li7.s1(this.S.a).N0(-this.F3);
                z3 = ve2.V(M0);
                z2 = !z3 && ve2.M(M0, N0, false) == (-this.F3);
            } else {
                z2 = false;
                z3 = false;
            }
            if (z2) {
                this.F0.setHintText(jh6.M0(2131745288, "SendAnonymously"));
                return;
            }
            TLRPC.User X1 = li7.s1(this.S.a).X1(Long.valueOf(this.F3));
            if (X1 != null && X1.bot_forum_view && !X1.bot_forum_can_manage_topics && hw1Var != null && !hw1Var.x4) {
                this.F0.setHintText(jh6.M0(2131745283, null));
                return;
            }
            if (hw1Var != null && hw1Var.k8() && !hw1Var.x4) {
                boolean z6 = hw1Var.m4 != null && hw1Var.v4;
                az1 az1Var4 = this.F0;
                if (z6) {
                    az1Var4.setHintText(jh6.M0(2131751964, null));
                    return;
                } else {
                    az1Var4.setHintText(jh6.M0(2131745919, "Reply"));
                    return;
                }
            }
            if (!z3) {
                this.F0.setHintText(jh6.M0(2131743502, null));
                return;
            }
            boolean z7 = this.V2;
            az1 az1Var5 = this.F0;
            if (z7) {
                az1Var5.s(jh6.M0(2131752251, "ChannelSilentBroadcast"), z);
            } else {
                az1Var5.s(jh6.M0(2131752415, "ChannelBroadcast"), z);
            }
        }
    }

    public final void x() {
        if (this.V0.getParent() == null) {
            pbd pbdVar = this.H7;
            ViewGroup viewGroup = this.c2;
            tz1 tz1Var = this.V0;
            if (pbdVar == null) {
                viewGroup.addView(tz1Var);
            } else {
                viewGroup.addView(tz1Var, b1f.c(-1.0f, -1));
            }
        }
    }

    public final boolean x0(Canvas canvas, pkc pkcVar) {
        float f;
        float f2;
        float f3;
        float f4;
        float d = this.F7.d(this.F0.canScrollVertically(-1));
        float d2 = this.G7.d(this.F0.canScrollVertically(1));
        if (d <= 0.0f && d2 <= 0.0f) {
            return ((Boolean) pkcVar.run()).booleanValue();
        }
        canvas.saveLayerAlpha(0.0f, 0.0f, this.F0.getX() + this.F0.getMeasuredWidth() + am.M(5.0f), this.F0.getY() + this.F0.getMeasuredHeight() + am.M(2.0f), ru7.d4, 31);
        boolean booleanValue = ((Boolean) pkcVar.run()).booleanValue();
        canvas.save();
        LinearGradient linearGradient = this.D7;
        Paint paint = this.C7;
        Matrix matrix = this.E7;
        if (d > 0.0f) {
            RectF rectF = am.P;
            f3 = 255.0f;
            f4 = 16.0f;
            f = 0.0f;
            f2 = 5.0f;
            rectF.set(this.F0.getX() - am.M(5.0f), (this.F0.getY() + this.I2) - 1.0f, this.F0.getX() + this.F0.getMeasuredWidth() + am.M(5.0f), this.F0.getY() + this.I2 + am.M(13.0f));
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
            RectF rectF2 = am.P;
            rectF2.set(this.F0.getX() - am.M(f2), (this.F0.getY() + this.F0.getMeasuredHeight()) - am.M(15.0f), this.F0.getX() + this.F0.getMeasuredWidth() + am.M(f2), this.F0.getY() + this.F0.getMeasuredHeight() + am.M(2.0f) + 1.0f);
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
                ay3.m(spannableStringBuilder, this.F0.getPaint().getFontMetricsInt(), false, null, 0);
            }
            this.F0.setText(spannableStringBuilder);
            this.F0.setSelection(i + charSequence.length());
        } catch (Exception e) {
            lf4.g(e, true);
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final void x2(int i) {
        ImageView imageView;
        ky1 ky1Var;
        int M;
        ky1 ky1Var2;
        dy1 dy1Var;
        kp3 kp3Var;
        int M2;
        a aVar;
        this.k7 = i;
        if (this.F0 != null) {
            ca7 ca7Var = this.O2;
            if (ca7Var == null || ca7Var.r5()) {
                FrameLayout.LayoutParams layoutParams = (FrameLayout.LayoutParams) this.F0.getLayoutParams();
                int i2 = layoutParams.rightMargin;
                boolean z = this.k6;
                jy1 jy1Var = this.K0;
                if (z && this.S7) {
                    layoutParams.rightMargin = Math.max(0, jy1Var.l() - am.M(44.0f)) + am.M(this.m5 ? 50.0f : 2.0f);
                } else if ((i == 1 || i == 2) && !(this.l1 && (kp3Var = this.j1) != null && kp3Var.r())) {
                    dy1 dy1Var2 = this.m2;
                    if (dy1Var2 == null || dy1Var2.getVisibility() != 0 || (ky1Var2 = this.y2) == null || ky1Var2.getVisibility() != 0 || (dy1Var = this.g2) == null || dy1Var.getVisibility() != 0) {
                        dy1 dy1Var3 = this.m2;
                        if ((dy1Var3 == null || dy1Var3.getVisibility() != 0) && (((imageView = this.x2) == null || imageView.getVisibility() != 0) && ((ky1Var = this.y2) == null || ky1Var.getTag() == null))) {
                            M = am.M(50.0f);
                            layoutParams.rightMargin = M;
                        } else {
                            M = am.M(98.0f);
                            layoutParams.rightMargin = M;
                        }
                    } else {
                        M = am.M(146.0f);
                        layoutParams.rightMargin = M;
                    }
                    if (this.m5) {
                        layoutParams.rightMargin = am.M(48.0f) + M;
                    }
                } else {
                    ky1 ky1Var3 = this.y2;
                    if (ky1Var3 == null || ky1Var3.getTag() == null) {
                        layoutParams.rightMargin = am.M(2.0f);
                    } else {
                        layoutParams.rightMargin = am.M(50.0f);
                    }
                }
                if (k0() && this.u3) {
                    az1 az1Var = this.F0;
                    View view = az1Var == null ? null : (View) az1Var.getParent();
                    if (view == null || view.getWidth() == 0 || (aVar = this.a1) == null || aVar.getWidth() == 0) {
                        M2 = am.M(28.0f);
                    } else {
                        zx1 zx1Var = this.p2;
                        if (zx1Var != null && zx1Var.getWidth() > 0 && view.getParent() == zx1Var.getParent() && aVar.getParent() == zx1Var) {
                            M2 = Math.max(am.M(2.0f), Math.round((view.getWidth() + view.getLeft()) - ((((aVar.getWidth() / 2.0f) + (aVar.getLeft() + zx1Var.getLeft())) - am.O(41.0f)) - am.M(8.0f))));
                        } else if (view.isAttachedToWindow() && aVar.isAttachedToWindow()) {
                            view.getLocationInWindow(new int[2]);
                            aVar.getLocationInWindow(new int[2]);
                            M2 = Math.max(am.M(2.0f), Math.round((view.getWidth() + r2[0]) - ((((aVar.getWidth() / 2.0f) + (r3[0] - aVar.getTranslationX())) - am.O(41.0f)) - am.M(8.0f))));
                        } else {
                            M2 = am.M(28.0f);
                        }
                    }
                    layoutParams.rightMargin = M2;
                }
                layoutParams.rightMargin = Math.max(layoutParams.rightMargin, Math.max(0, jy1Var.l() - am.M(44.0f)));
                jy1 jy1Var2 = this.u2;
                if (jy1Var2 != null && jy1Var2.getVisibility() == 0) {
                    layoutParams.rightMargin = Math.max(layoutParams.rightMargin, Math.max(0, this.u2.l() - am.M(44.0f)));
                }
                if (i2 != layoutParams.rightMargin) {
                    this.F0.setLayoutParams(layoutParams);
                }
                zx1 zx1Var2 = this.f1;
                if (zx1Var2 != null) {
                    FrameLayout.LayoutParams layoutParams2 = (FrameLayout.LayoutParams) zx1Var2.getLayoutParams();
                    layoutParams2.rightMargin = this.O2 == null ? j10.d(44.0f, jy1Var.l(), 0) : 0;
                    this.f1.setLayoutParams(layoutParams2);
                }
            }
        }
    }

    public final boolean y(boolean z) {
        return SystemClock.uptimeMillis() < this.A7 || z || this.Q3 != null || W0() || M2();
    }

    /* JADX WARN: Removed duplicated region for block: B:41:0x01f9  */
    /* JADX WARN: Removed duplicated region for block: B:43:0x0238  */
    /* JADX WARN: Removed duplicated region for block: B:46:0x023b  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void y0(FrameLayout frameLayout, Canvas canvas, float f, float f2, float f3, float f4) {
        rm0 rm0Var;
        sd9 sd9Var = this.i1;
        float trimProgress = (sd9Var == null || !this.J1) ? 0.0f : sd9Var.getTrimProgress();
        if (trimProgress <= 0.0f || this.i1.getVisibility() != 0) {
            return;
        }
        sd9 sd9Var2 = this.i1;
        if (sd9Var2.S0 == null && f4 > f3) {
            sd9Var2.getLocationInWindow(this.u5);
            float trimHandleX = this.i1.getTrimHandleX() + r10[0];
            float O = am.O(6.0f);
            float O2 = am.O(11.0f);
            float trimWindowTop = ((this.i1.getTrimWindowTop() + r10[1]) - am.O(4.0f)) - O;
            dwc dwcVar = this.r1;
            rm0 rm0Var2 = null;
            uvc uvcVar = dwcVar != null ? dwcVar.L : null;
            float fieldBottomInWindow = uvcVar != null ? uvcVar.getFieldBottomInWindow() : Float.NaN;
            if (!Float.isNaN(fieldBottomInWindow) && trimWindowTop < am.O(2.0f) + fieldBottomInWindow && trimWindowTop > fieldBottomInWindow - am.O(40.0f)) {
                trimWindowTop = Math.min(am.O(2.0f) + fieldBottomInWindow, (trimWindowTop + O) - am.O(2.0f));
            }
            String trimBubbleText = this.i1.getTrimBubbleText();
            float M = am.M(13.0f);
            TextPaint textPaint = this.o5;
            textPaint.setTextSize(M);
            textPaint.setTypeface(am.q1("fonts/rmedium.ttf"));
            textPaint.setColor(-1);
            float measureText = textPaint.measureText(trimBubbleText);
            float O3 = am.O(23.0f) + measureText;
            float O4 = am.O(29.0f);
            float max = Math.max(am.M(8.0f), Math.min((am.q.x - am.M(8.0f)) - O3, trimHandleX - (O3 / 2.0f)));
            RectF rectF = this.t5;
            rectF.set(max, trimWindowTop - O4, max + O3, trimWindowTop);
            float i = Utilities.i(trimHandleX, rectF.right - am.M(16.0f), rectF.left + am.M(16.0f));
            this.r5.rewind();
            float f5 = O4 / 2.0f;
            this.r5.addRoundRect(rectF, f5, f5, Path.Direction.CW);
            this.s5.rewind();
            float f6 = i - O2;
            this.s5.moveTo(f6, trimWindowTop - am.O(2.0f));
            this.s5.lineTo(f6, trimWindowTop);
            float f7 = trimWindowTop + O;
            float f8 = trimWindowTop;
            this.s5.cubicTo(i - am.O(6.5f), f8, i - am.O(3.2f), f7, i, f7);
            Path path = this.s5;
            float O5 = am.O(3.2f) + i;
            float O6 = am.O(6.5f) + i;
            float f9 = i + O2;
            path.cubicTo(O5, f7, O6, f8, f9, f8);
            this.s5.lineTo(f9, f8 - am.O(2.0f));
            this.s5.close();
            this.r5.op(this.s5, Path.Op.UNION);
            canvas.save();
            canvas.translate(-f, -f2);
            canvas.clipRect(-100000.0f, f3, 100000.0f, f4);
            float U1 = am.U1(0.8f, 1.0f, trimProgress);
            canvas.scale(U1, U1, i, f7);
            canvas.translate(0.0f, (1.0f - trimProgress) * am.M(6.0f));
            tm0 tm0Var = this.K1;
            if (tm0Var != null) {
                boolean z = frameLayout != this;
                rm0Var2 = z ? this.w5 : this.x5;
                if (rm0Var2 == null) {
                    rm0Var = tm0Var.c(frameLayout, this.y5, false);
                    rm0Var.s(0.0f);
                    rm0Var.Z = 0.0f;
                    if (z) {
                        this.w5 = rm0Var;
                    } else {
                        this.x5 = rm0Var;
                    }
                    if (rm0Var != null) {
                        canvas.save();
                        canvas.clipPath(this.r5);
                        canvas.translate(f, f2);
                        rm0Var.setBounds((int) Math.floor(rectF.left - f), (int) Math.floor(rectF.top - f2), (int) Math.ceil(rectF.right - f), (int) Math.ceil(f7 - f2));
                        rm0Var.setAlpha((int) (trimProgress * 255.0f));
                        rm0Var.draw(canvas);
                        canvas.restore();
                    }
                    int r1 = jwb.r1((rm0Var == null ? 0.5f : 0.6f) * trimProgress, -16777216);
                    Paint paint = this.p5;
                    paint.setColor(r1);
                    canvas.drawPath(this.r5, paint);
                    Paint.Style style = Paint.Style.STROKE;
                    Paint paint2 = this.q5;
                    paint2.setStyle(style);
                    paint2.setStrokeWidth(am.O(0.66f));
                    paint2.setColor(jwb.r1(0.16f * trimProgress, -1));
                    canvas.drawPath(this.r5, paint2);
                    textPaint.setAlpha((int) (trimProgress * 255.0f));
                    canvas.drawText(trimBubbleText, rectF.centerX() - (measureText / 2.0f), rectF.centerY() - ((textPaint.ascent() + textPaint.descent()) / 2.0f), textPaint);
                    canvas.restore();
                }
            }
            rm0Var = rm0Var2;
            if (rm0Var != null) {
            }
            int r12 = jwb.r1((rm0Var == null ? 0.5f : 0.6f) * trimProgress, -16777216);
            Paint paint3 = this.p5;
            paint3.setColor(r12);
            canvas.drawPath(this.r5, paint3);
            Paint.Style style2 = Paint.Style.STROKE;
            Paint paint22 = this.q5;
            paint22.setStyle(style2);
            paint22.setStrokeWidth(am.O(0.66f));
            paint22.setColor(jwb.r1(0.16f * trimProgress, -1));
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
        hy1 hy1Var = this.c1;
        if (hy1Var != null) {
            hy1Var.setVisibility(0);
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
    
        if (li7.s1(r14.R).a4.getBoolean("show_gift_for_" + r14.E3.a(), true) == false) goto L33;
     */
    /* JADX WARN: Code restructure failed: missing block: B:57:0x00db, code lost:
    
        if (li7.s1(r14.R).a4.getBoolean(java.util.Calendar.getInstance().get(1) + "show_gift_for_" + r14.E3.a(), true) == false) goto L37;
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
        ewb ewbVar;
        xl5 xl5Var;
        TLRPC.UserFull userFull = getParentFragment() == null ? null : getParentFragment().t8;
        TLRPC.UserFull Y1 = li7.s1(this.R).Y1(djc.h(this.R).e());
        TLRPC.User i = getParentFragment() == null ? null : getParentFragment().i();
        byte b = 1;
        if (!li7.s1(this.R).O3() && getParentFragment() != null && i != null) {
            boolean z3 = o21.a;
            if ((!rjc.D(i) || (Y1 != null && Y1.display_gifts_button)) && !rjc.v(i) && !li7.K2(i) && userFull != null) {
                if (!i.premium && li7.s1(this.R).n4.M0.f && li7.s1(this.R).n4.L0.f) {
                }
                if (zk0.e(userFull.birthday)) {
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
                hw1 hw1Var = this.E3;
                if (hw1Var != null && hw1Var.g4 == 0) {
                    z2 = true;
                    if (!z2 && (xl5Var = this.M) != null) {
                        xl5Var.f(true);
                    }
                    if (z2 && this.z2 == null) {
                        return;
                    }
                    ewbVar = this.K4;
                    if (this.z2 == null && this.E3 != null) {
                        dy1 dy1Var = new dy1(this, getContext(), b);
                        this.z2 = dy1Var;
                        dy1Var.setImageResource(R.drawable.msg_input_gift);
                        hxb.s(this.z2, jwb.Ll, ewbVar, PorterDuff.Mode.MULTIPLY);
                        this.z2.setVisibility(8);
                        this.z2.setContentDescription(jh6.M0(2131749445, null));
                        this.z2.setScaleType(ImageView.ScaleType.CENTER);
                        dy1 dy1Var2 = this.z2;
                        int i2 = jwb.i6;
                        hxb.R(dy1Var2, jwb.f0(I0(i2), 1, -1), null, hxb.M(i2), ewbVar);
                        this.e2.addView(this.z2, 0, b1f.e(44, 44, 21));
                        this.z2.setOnClickListener(new xw1(this, (byte) 21));
                    }
                    am.V3(this.z2, z2, 1.0f, true, 1.0f, z, new yw1(this, (byte) 7));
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
            xl5Var.f(true);
        }
        if (z2) {
        }
        ewbVar = this.K4;
        if (this.z2 == null) {
            dy1 dy1Var3 = new dy1(this, getContext(), b);
            this.z2 = dy1Var3;
            dy1Var3.setImageResource(R.drawable.msg_input_gift);
            hxb.s(this.z2, jwb.Ll, ewbVar, PorterDuff.Mode.MULTIPLY);
            this.z2.setVisibility(8);
            this.z2.setContentDescription(jh6.M0(2131749445, null));
            this.z2.setScaleType(ImageView.ScaleType.CENTER);
            dy1 dy1Var22 = this.z2;
            int i22 = jwb.i6;
            hxb.R(dy1Var22, jwb.f0(I0(i22), 1, -1), null, hxb.M(i22), ewbVar);
            this.e2.addView(this.z2, 0, b1f.e(44, 44, 21));
            this.z2.setOnClickListener(new xw1(this, (byte) 21));
        }
        am.V3(this.z2, z2, 1.0f, true, 1.0f, z, new yw1(this, (byte) 7));
        if (z2) {
        }
    }

    public final AnimatorSet z() {
        AnimatorSet animatorSet = new AnimatorSet();
        xwb xwbVar = this.e2;
        animatorSet.playTogether(ObjectAnimator.ofFloat(xwbVar, (Property<xwb, Float>) View.SCALE_X, 1.0f), ObjectAnimator.ofFloat(xwbVar, (Property<xwb, Float>) View.SCALE_Y, 1.0f));
        return animatorSet;
    }

    public final void z0(boolean z) {
        dy1 dy1Var = this.g2;
        if (dy1Var != null) {
            dy1Var.invalidate();
        }
        xwb xwbVar = this.e2;
        if (xwbVar == null || this.N2 || this.u3 || M2() || this.Q3 != null) {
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
            this.B7 = am.M(8.0f);
            q2();
            ValueAnimator ofFloat = ValueAnimator.ofFloat(am.M(8.0f), 0.0f);
            ofFloat.addUpdateListener(new yw1(this, (byte) 12));
            AnimatorSet animatorSet = new AnimatorSet();
            animatorSet.playTogether(ObjectAnimator.ofFloat(xwbVar, this.O4, 1.0f), ofFloat, z());
            if (dy1Var != null) {
                ViewPropertyAnimator viewPropertyAnimator = this.f2;
                if (viewPropertyAnimator != null) {
                    viewPropertyAnimator.cancel();
                    this.f2 = null;
                }
                if (z || dy1Var.getAlpha() < 0.05f) {
                    this.k2 = 0.0f;
                    dy1Var.setAlpha(0.0f);
                    dy1Var.setScaleX(0.88f);
                    dy1Var.setScaleY(0.88f);
                }
                this.k2 = 1.0f;
                animatorSet.playTogether(ObjectAnimator.ofFloat(dy1Var, (Property<dy1, Float>) View.ALPHA, 1.0f), ObjectAnimator.ofFloat(dy1Var, (Property<dy1, Float>) View.SCALE_X, 1.0f), ObjectAnimator.ofFloat(dy1Var, (Property<dy1, Float>) View.SCALE_Y, 1.0f));
            }
            animatorSet.setDuration(220L);
            animatorSet.setInterpolator(r63.h);
            animatorSet.start();
        }
    }

    public final void z1() {
        if (this.J1 || this.S1 != null) {
            am.r(this.W1);
            ValueAnimator valueAnimator = this.V1;
            if (valueAnimator != null) {
                valueAnimator.cancel();
                this.V1 = null;
            }
            mwc mwcVar = this.S1;
            if (mwcVar != null) {
                if (mwcVar.c.hasFocus()) {
                    am.w1(this.S1.c);
                    this.S1.c.clearFocus();
                }
                this.S1.setCollapsing(true);
            }
            this.T1 = false;
            this.a6 = false;
            U1(false);
            v(0.0f);
            sd9 sd9Var = this.i1;
            if (sd9Var != null) {
                sd9Var.setVisibility(8);
            }
            ca9 ca9Var = this.h1;
            if (ca9Var != null) {
                ca9Var.setVisibility(0);
            }
            l lVar = this.D2;
            if (lVar != null) {
                this.c6 = 0.0f;
                lVar.setTranslationY(this.d6 + this.P7);
            }
            jy1 jy1Var = this.K0;
            if (jy1Var != null) {
                am.r(this.b6);
                jy1Var.setIconDimmed(false);
            }
        }
    }

    public final void z2() {
        az1 az1Var = this.F0;
        if (az1Var != null) {
            az1Var.setTranslationX(this.I + this.H);
        }
    }

    @Override // hnb
    public hw3 getEditField() {
        return this.F0;
    }

    @Override // hnb
    public hw1 getParentFragment() {
        return this.E3;
    }

    public void E0(Menu menu) {
    }

    public void X0() {
    }

    public void e1(float f) {
    }

    @Override // za4
    public final void I(float f, int i) {
    }

    public void g1(int i, int i2) {
    }
}
