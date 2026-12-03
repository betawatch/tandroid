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

/* compiled from: r8-map-id-7bfe5b19638e8f1970d503d8f2e7d2c0354244465e818af8d3e4f652bc60daf6 */
/* loaded from: classes2.dex */
public class ChatActivityEnterView extends FrameLayout implements zr7, nsa, jab, tkb, sa4, otb {
    public static long X7;
    public static final /* synthetic */ int Y7 = 0;
    public boolean A0;
    public float A1;
    public boolean A2;
    public int A3;
    public final Paint A4;
    public fz1 A5;
    public sp3 A6;
    public int A7;
    public boolean B0;
    public int B1;
    public AnimatorSet B2;
    public boolean B3;
    public Drawable B4;
    public AnimatorSet B5;
    public int B6;
    public zl6 B7;
    public final HashMap C0;
    public final SparseArray C1;
    public RecordCircle C2;
    public final int[] C3;
    public Drawable C4;
    public boolean C5;
    public boolean C6;
    public long C7;
    public boolean D0;
    public boolean D1;
    public l D2;
    public final Activity D3;
    public Drawable D4;
    public k79 D5;
    public boolean D6;
    public float D7;
    public float E;
    public boolean E0;
    public boolean E1;
    public final cy1 E2;
    public final bw1 E3;
    public Drawable E4;
    public k79 E5;
    public fy1 E6;
    public final Paint E7;
    public float F;
    public vy1 F0;
    public long F1;
    public final Paint F2;
    public long F3;
    public Drawable F4;
    public ValueAnimator F5;
    public long F6;
    public final LinearGradient F7;
    public float G;
    public final d02 G0;
    public j63 G1;
    public byte G2;
    public boolean G3;
    public final RectF G4;
    public float G5;
    public long G6;
    public final Matrix G7;
    public float H;
    public int H0;
    public long H1;
    public ow1 H2;
    public byte H3;
    public final Rect H4;
    public float H5;
    public ek5 H6;
    public final tm H7;
    public float I;
    public ow1 I0;
    public boolean I1;
    public int I2;
    public s87 I3;
    public final Rect I4;
    public long I5;
    public boolean I6;
    public final tm I7;
    public float J;
    public final x9a J0;
    public boolean J1;
    public hg9 J2;
    public s87 J3;
    public Drawable J4;
    public int J5;
    public final int[] J6;
    public j9d J7;
    public boolean K;
    public final dy1 K0;
    public im0 K1;
    public Editable K2;
    public qv1 K3;
    public final rtb K4;
    public float K5;
    public final int[] K6;
    public w02 K7;
    public TLRPC.UserFull L;
    public int L0;
    public gm0 L1;
    public boolean L2;
    public s87 L3;
    public final boolean L4;
    public e1b L5;
    public final RectF L6;
    public final ta4 L7;
    public ek5 M;
    public sa7 M0;
    public gm0 M1;
    public boolean M2;
    public TLRPC.WebPage M3;
    public final fy1 M4;
    public float M5;
    public gp3 M6;
    public final cn0 M7;
    public ek5 N;
    public long N0;
    public final Paint N1;
    public boolean N2;
    public boolean N3;
    public final sx1 N4;
    public long N5;
    public final RectF N6;
    public final cn0 N7;
    public ek5 O;
    public py1 O0;
    public float O1;
    public s87 O2;
    public zz1 O3;
    public final sx1 O4;
    public Bitmap O5;
    public cuc O6;
    public final cn0 O7;
    public boolean P;
    public ActionBarPopupWindow$ActionBarPopupWindowLayout P0;
    public ValueAnimator P1;
    public boolean P2;
    public rz1 P3;
    public final sx1 P4;
    public float P5;
    public final RectF P6;
    public float P7;
    public boolean Q;
    public final ImageView Q0;
    public final int[] Q1;
    public TL_account.TL_businessChatLink Q2;
    public TLRPC.TL_document Q3;
    public final sx1 Q4;
    public float Q5;
    public String Q6;
    public float Q7;
    public int R;
    public final vx1 R0;
    public final int[] R1;
    public uz1 R2;
    public String R3;
    public final sx1 R4;
    public float R5;
    public long R6;
    public float R7;
    public k5 S;
    public final ImageView S0;
    public euc S1;
    public TLRPC.ChatFull S2;
    public s87 S3;
    public boolean S4;
    public float S5;
    public ox3 S6;
    public final int[] S7;
    public boolean T;
    public xx1 T0;
    public boolean T1;
    public boolean T2;
    public okc T3;
    public long T4;
    public float T5;
    public boolean T6;
    public final int[] T7;
    public int U;
    public boolean U0;
    public float U1;
    public int U2;
    public boolean U3;
    public float U4;
    public float U5;
    public boolean U6;
    public boolean U7;
    public hb V;
    public oz1 V0;
    public ValueAnimator V1;
    public boolean V2;
    public boolean V3;
    public float V4;
    public float V5;
    public float V6;
    public int V7;
    public hx1 W;
    public AnimatorSet W0;
    public final rc W1;
    public boolean W2;
    public boolean W3;
    public float W4;
    public float W5;
    public ValueAnimator W6;
    public int W7;
    public boolean X0;
    public long X1;
    public boolean X2;
    public s87 X3;
    public float X4;
    public boolean X5;
    public byte X6;
    public boolean Y0;
    public boolean Y1;
    public boolean Y2;
    public TL_keyboard.KeyboardButtonProto Y3;
    public float Y4;
    public boolean Y5;
    public boolean Y6;
    public f02 Z0;
    public SlideTextView Z1;
    public boolean Z2;
    public boolean Z3;
    public float Z4;
    public final Paint Z5;
    public int Z6;
    public int a;
    public kk1 a0;
    public final a a1;
    public b02 a2;
    public boolean a3;
    public boolean a4;
    public float a5;
    public boolean a6;
    public final ow1 a7;
    public boolean b;
    public boolean b0;
    public boolean b1;
    public final osa b2;
    public s87 b3;
    public boolean b4;
    public float b5;
    public final ow1 b6;
    public final fy1 b7;
    public a8 c;
    public NumberTextView c0;
    public final by1 c1;
    public ViewGroup c2;
    public TLRPC.TL_replyKeyboardMarkup c3;
    public boolean c4;
    public float c5;
    public float c6;
    public ValueAnimator c7;
    public LinearLayout d;
    public int d0;
    public boolean d1;
    public int d2;
    public int d3;
    public int d4;
    public float d5;
    public float d6;
    public boolean d7;
    public CharSequence e;
    public int e0;
    public b6 e1;
    public final kub e2;
    public boolean e3;
    public boolean e4;
    public float e5;
    public float e6;
    public k79 e7;
    public String f;
    public b63 f0;
    public tx1 f1;
    public ViewPropertyAnimator f2;
    public PowerManager.WakeLock f3;
    public boolean f4;
    public float f5;
    public float f6;
    public final float[] f7;
    public Runnable g0;
    public smc g1;
    public final xx1 g2;
    public AnimatorSet g3;
    public final fy1 g4;
    public boolean g5;
    public float g6;
    public final float[] g7;
    public float h;
    public boolean h0;
    public n79 h1;
    public final oc h2;
    public AnimatorSet h3;
    public final dg0 h4;
    public long h5;
    public boolean h6;
    public final int[] h7;
    public boolean i0;
    public fb9 i1;
    public final ImageView i2;
    public AnimatorSet i3;
    public final ry1 i4;
    public boolean i5;
    public boolean i6;
    public boolean i7;
    public String j0;
    public cp3 j1;
    public final ImageView j2;
    public AnimatorSet j3;
    public final b j4;
    public boolean j5;
    public boolean j6;
    public hx1 j7;
    public String k0;
    public boolean k1;
    public float k2;
    public byte k3;
    public final e k4;
    public int k5;
    public boolean k6;
    public final mo2[] k7;
    public fw1 l0;
    public boolean l1;
    public ImageView l2;
    public boolean l3;
    public final Paint l4;
    public long l5;
    public boolean l6;
    public long l7;
    public bq0 m0;
    public boolean m1;
    public xx1 m2;
    public int m3;
    public boolean m4;
    public boolean m5;
    public final Paint m6;
    public byte m7;
    public float n;
    public sy1 n0;
    public boolean n1;
    public final tx1 n2;
    public int n3;
    public boolean n4;
    public ValueAnimator n5;
    public float n6;
    public byte n7;
    public aq0 o0;
    public boolean o1;
    public final tx1 o2;
    public boolean o3;
    public boolean o4;
    public final TextPaint o5;
    public final Rect o6;
    public boolean o7;
    public boolean p0;
    public Drawable p1;
    public final tx1 p2;
    public int p3;
    public boolean p4;
    public final Paint p5;
    public boolean p6;
    public long p7;
    public oda q0;
    public final ow1 q1;
    public final ImageView q2;
    public final boolean q3;
    public AnimatorSet q4;
    public final Paint q5;
    public final ow1 q6;
    public Paint q7;
    public float r;
    public ky1 r0;
    public vtc r1;
    public ip9 r2;
    public long r3;
    public float r4;
    private final Path r5;
    public a8 r6;
    public Paint r7;
    public float s;
    public ow1 s0;
    public boolean s1;
    public boolean s2;
    public float s3;
    public int s4;
    private final Path s5;
    public ArrayList s6;
    public boolean s7;
    public int t0;
    public boolean t1;
    public TL_iv.RichMessage t2;
    public float t3;
    public boolean t4;
    public final RectF t5;
    public boolean t6;
    public int t7;
    public int u0;
    public float u1;
    public dy1 u2;
    public boolean u3;
    public AnimatedArrowDrawable u4;
    public final int[] u5;
    public View u6;
    public int u7;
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
    public lz1 w2;
    public boolean w3;
    public boolean w4;
    public gm0 w5;
    public boolean w6;
    public boolean w7;
    public Runnable x;
    public float x0;
    public boolean x1;
    public final ImageView x2;
    public boolean x3;
    public boolean x4;
    public gm0 x5;
    public boolean x6;
    public oz x7;
    public float y;
    public boolean y0;
    public float y1;
    public ey1 y2;
    public boolean y3;
    public final g y4;
    public final jj5 y5;
    public hz4 y6;
    public by5 y7;
    public boolean z0;
    public float z1;
    public xx1 z2;
    public boolean z3;
    public final bo z4;
    public boolean z5;
    public kc z6;
    public int z7;

    /* compiled from: r8-map-id-7bfe5b19638e8f1970d503d8f2e7d2c0354244465e818af8d3e4f652bc60daf6 */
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
        public final dl0 h;
        public float h0;
        public float i0;
        public final dl0 n;
        public final float r;
        public final float s;
        public final RectF w;
        public boolean x;
        public final m y;

        public RecordCircle(Context context) {
            super(context);
            dl0 dl0Var = new dl0(11, 360928);
            this.h = dl0Var;
            dl0 dl0Var2 = new dl0(12, 360928);
            this.n = dl0Var2;
            this.r = ol.O(41.0f);
            this.s = ol.M(30.0f);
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
            jnc.l(this, mVar);
            dl0Var.a = ol.M(47.0f);
            dl0Var.b = ol.M(55.0f);
            dl0Var.b();
            dl0Var2.a = ol.M(47.0f);
            dl0Var2.b = ol.M(55.0f);
            dl0Var2.b();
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
            return i < 0.5f ? ttb.C(i, 4.0f, i, i) : 1.0f - (((float) Math.pow((i * (-2.0f)) + 2.0f, 3.0d)) / 2.0f);
        }

        public static float g(float f) {
            float i = 1.0f - Utilities.i(f, 1.0f, 0.0f);
            return cq1.v(i, i, i, 1.0f);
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
            rtb rtbVar = chatActivityEnterView.K4;
            if (chatActivityEnterView.D4 != null) {
                return;
            }
            Drawable mutate = getResources().getDrawable(R.drawable.input_mic_pressed).mutate();
            chatActivityEnterView.D4 = mutate;
            int i = wtb.Tf;
            PorterDuff.Mode mode = PorterDuff.Mode.MULTIPLY;
            uub.x(this, mutate, i, rtbVar, mode);
            Drawable mutate2 = getResources().getDrawable(R.drawable.input_video_pressed).mutate();
            chatActivityEnterView.E4 = mutate2;
            uub.x(this, mutate2, i, rtbVar, mode);
            Drawable mutate3 = getResources().getDrawable(R.drawable.send_plane_24).mutate();
            chatActivityEnterView.F4 = mutate3;
            uub.x(this, mutate3, i, rtbVar, mode);
            Drawable mutate4 = getResources().getDrawable(R.drawable.input_mic).mutate();
            chatActivityEnterView.B4 = mutate4;
            int i2 = wtb.Nl;
            uub.x(this, mutate4, i2, rtbVar, mode);
            Drawable mutate5 = getResources().getDrawable(R.drawable.input_video).mutate();
            chatActivityEnterView.C4 = mutate5;
            uub.x(this, mutate5, i2, rtbVar, mode);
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
                        drawable.setAlpha(ds7.d4);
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
            float min = Math.min(measuredHeight - y, ol.M(32.0f));
            float f16 = (y + measuredHeight) / 2.0f;
            float O = ol.O(19.0f);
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
                    f4 = ((aVar.getWidth() + (r9[0] - iArr5[0])) - ol.O(3.0f)) - O;
                    f5 = ((aVar.getHeight() + (r9[1] - iArr5[1])) - ol.O(3.0f)) - O;
                }
                z = false;
            }
            float f18 = f(f13 / 0.62f);
            float f19 = f13 - 0.5f;
            float max = 0.56f * Math.max(0.0f, f19);
            float k = k(max, 5.2f);
            float k2 = k(max - 0.02f, 4.4f);
            float f20 = ((0.07f * k * (1.0f - f(f19 / 0.32f))) + 1.0f) * ol.S1(f3, O, f18);
            float S1 = ol.S1(f, f4, f18);
            float S12 = ol.S1(f2, f5, f18);
            float g = g(f13 / 0.58f);
            float f21 = f13 / 0.5f;
            float B = ttb.B(k2, 0.09f, 1.0f, ol.S1(Math.min(min, f20 * 1.1f) * 0.8f, min, g(f21)));
            float M = ol.M(16.0f);
            if (f13 < 0.5f) {
                f6 = B;
                cos = ol.S1(S1 - (f20 * 0.35f), x2 - M, g(f21));
            } else {
                f6 = B;
                cos = x2 - (M * ((float) (Math.cos(((max * 3.141592653589793d) * 2.0d) * 2.6d) * Math.exp((-max) * 13.0f))));
            }
            float S13 = ol.S1((S1 - (f20 * 0.35f)) - f6, x, f((f13 - 0.16f) / 0.6f)) - (ol.M(5.0f) * k2);
            float S14 = ol.S1(S12, f16, g);
            float min2 = Math.min(S13, cos - f6);
            float f22 = f6 / 2.0f;
            RectF rectF = this.U;
            rectF.set(min2, S14 - f22, cos, S14 + f22);
            int f23 = lo2.f(f((f13 - 0.6f) / 0.4f), chatActivityEnterView.J0(wtb.Uf), chatActivityEnterView.J0(wtb.Pe));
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
                float max2 = Math.max(ol.O(0.6f), 0.85f * f22 * ((float) Math.pow(1.0d - Math.pow(f21, 1.4d), 1.2d)));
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
                    path2.cubicTo(ol.S1(cos2, f26, 0.55f), ol.S1(sin, f28, 0.9f), ol.S1(f26, cos2, 0.3f), f28, f26, f28);
                    path2.cubicTo(ol.S1(f26, cos3, 0.3f), f28, ol.S1(cos3, f26, 0.55f), ol.S1(sin3, f28, 0.9f), cos3, sin3);
                    path2.lineTo(cos3, sin4);
                    float f29 = f27 + max2;
                    path2.cubicTo(ol.S1(cos3, f26, 0.55f), ol.S1(sin4, f29, 0.9f), ol.S1(f26, cos3, 0.3f), f29, f26, f29);
                    path2.cubicTo(ol.S1(f26, cos2, 0.3f), f29, ol.S1(cos2, f26, 0.55f), ol.S1(sin2, f29, 0.9f), cos2, sin2);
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
                fb9 fb9Var = chatActivityEnterView.i1;
                float g2 = (g(f19 / 0.5f) * 0.65f) + 0.35f;
                fb9Var.Q.set(rectF2);
                fb9Var.R = g2;
                fb9Var.invalidate();
            } else {
                this.S.addRoundRect(rectF, f22, f22, direction);
                fb9 fb9Var2 = chatActivityEnterView.i1;
                fb9Var2.Q.set(rectF);
                fb9Var2.R = -1.0f;
                fb9Var2.invalidate();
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
                    centerX = ol.S1(centerX, f33, f12);
                    f32 = ol.S1(f32, f34, f12);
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
                fb9 fb9Var3 = chatActivityEnterView.i1;
                fb9Var3.Q.set(rectF2);
                fb9Var3.R = f11;
                fb9Var3.invalidate();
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
            int i = wtb.Uf;
            paint.setColor(chatActivityEnterView.J0(i));
            this.h.d.setColor(lo2.o(chatActivityEnterView.J0(i), 38));
            this.n.d.setColor(lo2.o(chatActivityEnterView.J0(i), 76));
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
            ob2 G0;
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
            fb9 fb9Var;
            fb9 fb9Var2;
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
                int i5 = ChatActivityEnterView.Y7;
                Paint paint4 = chatActivityEnterView.Z5;
                if (chatActivityEnterView.X5) {
                    if (chatActivityEnterView.O5 != null) {
                        float currentAnimationTimeMillis = (chatActivityEnterView.M5 != 0.0f ? AnimationUtils.currentAnimationTimeMillis() - chatActivityEnterView.N5 : chatActivityEnterView.T5) / 1000.0f;
                        float i6 = Utilities.i((currentAnimationTimeMillis - 0.04f) / (chatActivityEnterView.M5 != 0.0f ? 0.12f : 0.2f), 1.0f, 0.0f);
                        float S1 = ol.S1(chatActivityEnterView.R5, chatActivityEnterView.S5, i6);
                        if (i6 < 1.0f) {
                            canvas.save();
                            canvas.translate(Math.min(currentAnimationTimeMillis, 0.09f) * chatActivityEnterView.M5, 0.0f);
                            canvas.clipRect(S1, chatActivityEnterView.Q5, chatActivityEnterView.P5 + chatActivityEnterView.O5.getWidth(), chatActivityEnterView.Q5 + chatActivityEnterView.O5.getHeight());
                            paint4.setAlpha((int) ((1.0f - ChatActivityEnterView.U2(0.015f, 0.09f, currentAnimationTimeMillis)) * 255.0f));
                            canvas.drawBitmap(chatActivityEnterView.O5, chatActivityEnterView.P5, chatActivityEnterView.Q5, paint4);
                            canvas.restore();
                        }
                    }
                    e1b e1bVar = chatActivityEnterView.L5;
                    if (e1bVar != null && e1bVar.b(canvas, 1.0f)) {
                        invalidate();
                    }
                }
                this.d = System.currentTimeMillis();
                return;
            }
            int measuredWidth = getMeasuredWidth() - ol.N(26.0f);
            int M2 = (int) (ol.M(170.0f) + 0.0f);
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
            float interpolation = chatActivityEnterView.i5 ? j63.g.getInterpolation(1.0f - chatActivityEnterView.X4) * 0.7f : (chatActivityEnterView.X4 * 0.3f) + 0.7f;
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
                        f30 = cq1.f(f42, 0.38f, 0.25f, 0.0f);
                    }
                    this.e = Math.max(f28, ((chatActivityEnterView.d5 - 0.38f) - f29) / 0.37f);
                    j63 j63Var = j63.j;
                    float interpolation2 = j63Var.getInterpolation(f43);
                    float interpolation3 = j63Var.getInterpolation(f30);
                    this.e = j63Var.getInterpolation(this.e);
                    float M3 = ol.M(8.0f);
                    float A2 = ig4.A(1.0f, interpolation3, ((ol.M(16.0f) * interpolation2) + f40) - M3, M3);
                    f3 = interpolation3;
                    f5 = interpolation2;
                    f6 = 0.0f;
                    f7 = 0.0f;
                    iArr2 = iArr4;
                    f4 = A2;
                    f9 = 1.0f;
                    if (chatActivityEnterView.k0()) {
                        f10 = f9;
                        if (chatActivityEnterView.V6 > f7 && chatActivityEnterView.a5 == f7) {
                            float M4 = ol.M(19.0f);
                            if (chatActivityEnterView.I0(fArr2)) {
                                M4 = fArr2[i];
                            }
                            f11 = f5;
                            f4 = ol.S1(f4, M4, chatActivityEnterView.V6);
                            if (this.e <= 0.0f) {
                                f12 = f40;
                                paint3.setColor(lo2.f(this.e, chatActivityEnterView.J0(wtb.Uf), chatActivityEnterView.J0(wtb.bg)));
                            } else {
                                f12 = f40;
                                paint3.setColor(chatActivityEnterView.J0(wtb.Uf));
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
                                rect2.set(i2 - ol.M(12.0f), M2 - ol.M(12.0f), ol.M(12.0f) + i2, ol.M(12.0f) + M2);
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
                                rect2.set(cq1.A(i7, i2, drawable), cq1.y(i7, M2, drawable), cq1.w(i7, i2, drawable), cq1.i(i7, M2, drawable));
                                if (drawable8 != null) {
                                    drawable8.setBounds(cq1.A(i7, i2, drawable8), cq1.y(i7, M2, drawable8), cq1.w(i7, i2, drawable8), cq1.i(i7, M2, drawable8));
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
                            e = fc6.e(360928);
                            dl0 dl0Var = this.n;
                            dl0 dl0Var2 = this.h;
                            if (e) {
                                c = 1;
                            } else {
                                dl0Var2.a = ol.M(47.0f);
                                c = 1;
                                dl0Var2.b = (ol.M(15.0f) * 0.6f) + ol.M(47.0f);
                                dl0Var.a = ol.M(50.0f);
                                dl0Var.b = (ol.M(f15) * 0.6f) + ol.M(50.0f);
                                dl0Var.f(currentTimeMillis);
                                dl0Var.e(dl0Var.t, 1.01f);
                                dl0Var2.f(currentTimeMillis);
                                dl0Var2.e(dl0Var2.t, 1.02f);
                            }
                            this.d = System.currentTimeMillis();
                            float f49 = chatActivityEnterView.X4;
                            float f50 = f49 <= 0.7f ? 1.0f : f49 / 0.7f;
                            if (chatActivityEnterView.E1) {
                                float f51 = chatActivityEnterView.a5;
                                if (f51 > 0.0f) {
                                    f18 = 1.0f;
                                    f19 = 1.0f - j63.g.getInterpolation(Math.min(1.0f, f51));
                                    f20 = (chatActivityEnterView.k0() ? f18 - chatActivityEnterView.V6 : f18) * f19;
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
                                    c2 = (Build.VERSION.SDK_INT >= 33 || (lVar = chatActivityEnterView.D2) == null || !lVar.E0 || !wtb.I.o() || ol.B(chatActivityEnterView.J0(wtb.d6)) >= 0.5f || (!chatActivityEnterView.u3 && chatActivityEnterView.a5 == 0.0f && chatActivityEnterView.d5 == 0.0f && !chatActivityEnterView.i5)) ? (char) 0 : c;
                                    int i8 = ChatActivityEnterView.Y7;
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
                                            cuc cucVar = chatActivityEnterView.O6;
                                            if (cucVar == null) {
                                                cucVar = new cuc();
                                                chatActivityEnterView.O6 = cucVar;
                                            }
                                            if (G0.h == null) {
                                                G0.h = new f11((Object) chatActivityEnterView, (Object) G0, (byte) 20);
                                            }
                                            cucVar.e = uptimeMillis;
                                            cucVar.c = 0.0f;
                                            cucVar.d = uptimeMillis;
                                            for (int i9 = 0; i9 < 160; i9++) {
                                                cucVar.o[i9] = false;
                                            }
                                            cucVar.u = 0L;
                                            cucVar.p = 0.0f;
                                        }
                                        float min = Math.min(50.0f, Math.max(0.0f, uptimeMillis - this.f0));
                                        cp3 cp3Var = chatActivityEnterView.j1;
                                        if (cp3Var == null || !cp3Var.q() || chatActivityEnterView.E1) {
                                            f24 = f50;
                                        } else {
                                            f24 = f50;
                                            this.h0 = cq1.x(min, f16, this.h0, 0.0f);
                                        }
                                        float c4 = c(f22) * j63.g.getInterpolation(c((uptimeMillis - this.g0) / 200.0f)) * this.h0;
                                        if (c4 > 0.0f || this.e0 > 0.0f) {
                                            G0.invalidate();
                                        }
                                        this.e0 = c4;
                                        this.f0 = uptimeMillis;
                                    }
                                    if (fc6.e(360928) && f14 != 1.0f && ((f17 < 0.4f || (chatActivityEnterView.E1 && f20 > 0.01f)) && f24 > 0.0f && !chatActivityEnterView.i5)) {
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
                                        A = ig4.A(!z2 ? 1.0f : 0.0f, f55, 0.18f, f55);
                                        this.Q = A;
                                        if (Math.abs((!z2 ? 1.0f : 0.0f) - A) > 0.01f) {
                                            invalidate();
                                        }
                                        if (!this.N && this.Q < 0.99f) {
                                            float interpolation4 = (1.0f - this.Q) * j63.g.getInterpolation(this.I);
                                            int save = canvas.save();
                                            float z3 = ttb.z(dl0Var.t, 1.4f, 0.878f, f20 * chatActivityEnterView.V4 * f21 * f24 * interpolation4);
                                            canvas.scale(z3, z3, i3 + chatActivityEnterView.k5, f31);
                                            dl0Var.a(i3 + chatActivityEnterView.k5, f31, canvas, dl0Var.d);
                                            canvas.restoreToCount(save);
                                            float z4 = ttb.z(dl0Var2.t, 1.4f, 0.926f, f20 * chatActivityEnterView.V4 * f21 * f24 * interpolation4);
                                            int save2 = canvas.save();
                                            canvas.scale(z4, z4, i3 + chatActivityEnterView.k5, f31);
                                            dl0Var2.a(i3 + chatActivityEnterView.k5, f31, canvas, dl0Var2.d);
                                            canvas.restoreToCount(save2);
                                        }
                                    }
                                    float max = (chatActivityEnterView.i5 || chatActivityEnterView.X4 >= 1.0f) ? f13 : Math.max(f13, ol.M(19.0f));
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
                                            float f56 = chatActivityEnterView.d5;
                                            char c5 = (f56 == 0.0f || !chatActivityEnterView.J1 || chatActivityEnterView.d1 || (fb9Var2 = chatActivityEnterView.i1) == null || fb9Var2.S) ? (char) 0 : c;
                                            if (c5 == 0) {
                                                Drawable drawable11 = drawable2;
                                                f25 = f31;
                                                float f57 = f11;
                                                drawable5 = drawable9;
                                                if (f56 == 0.0f) {
                                                    drawable6 = drawable11;
                                                    rect = rect2;
                                                    c3 = c5;
                                                    f26 = f21;
                                                    f11 = f57;
                                                    f27 = 1.0f;
                                                    canvas.drawCircle(i3 + chatActivityEnterView.k5, f25, max, paint2);
                                                } else if (chatActivityEnterView.d1 || this.e <= 0.0f || (fb9Var = chatActivityEnterView.i1) == null || (chatActivityEnterView.J1 && fb9Var.S)) {
                                                    drawable6 = drawable11;
                                                    rect = rect2;
                                                    c3 = c5;
                                                    f26 = f21;
                                                    f11 = f57;
                                                    f27 = 1.0f;
                                                    canvas.drawCircle(i3 + chatActivityEnterView.k5, f25, (1.0f - this.e) * max, paint2);
                                                } else {
                                                    float f58 = f25 + max;
                                                    float f59 = f25 - max;
                                                    float f60 = i3 + chatActivityEnterView.k5;
                                                    float f61 = f60 + max;
                                                    float f62 = f60 - max;
                                                    drawable6 = drawable11;
                                                    f26 = f21;
                                                    f11 = f57;
                                                    int i10 = 0;
                                                    c3 = c5;
                                                    int i11 = 0;
                                                    for (View view = (View) fb9Var.getParent(); view != getParent(); view = (View) view.getParent()) {
                                                        i11 = (int) (view.getY() + i11);
                                                        i10 = (int) (view.getX() + i10);
                                                    }
                                                    float f63 = i11;
                                                    float y = (fb9Var.getY() + f63) - getY();
                                                    float y2 = ((fb9Var.getY() + fb9Var.getMeasuredHeight()) + f63) - getY();
                                                    float f64 = i10;
                                                    float x = (((fb9Var.getX() + fb9Var.getMeasuredWidth()) + f64) - getX()) - chatActivityEnterView.J;
                                                    float x2 = ((fb9Var.getX() + f64) - getX()) + chatActivityEnterView.J;
                                                    rect = rect2;
                                                    if (!chatActivityEnterView.d1) {
                                                        fb9Var.getMeasuredHeight();
                                                    }
                                                    float S12 = ol.S1(f59, y, this.e);
                                                    float S13 = ol.S1(f58, y2, this.e);
                                                    float S14 = ol.S1(f62, x2, this.e);
                                                    float S15 = ol.S1(f61, x, this.e);
                                                    RectF rectF = this.w;
                                                    rectF.set(S14, S12, S15, S13);
                                                    if (chatActivityEnterView.J1) {
                                                        getLocationInWindow(iArr2);
                                                        chatActivityEnterView.i1.getLocationInWindow(iArr);
                                                        rectF.offset(r2[0] - r4[0], r2[c] - r4[c]);
                                                        fb9 fb9Var3 = chatActivityEnterView.i1;
                                                        float f65 = this.e;
                                                        fb9Var3.Q.set(rectF);
                                                        fb9Var3.R = f65;
                                                        fb9Var3.invalidate();
                                                    } else {
                                                        chatActivityEnterView.i1.a(canvas, rectF, this.e);
                                                    }
                                                }
                                                if (c3 != 0) {
                                                    int save3 = canvas.save();
                                                    float f66 = f27 - f17;
                                                    canvas.translate(chatActivityEnterView.k5, 0.0f);
                                                    this.d0 = c((max - ol.M(19.0f)) / Math.max(f27, f2 - ol.M(19.0f)));
                                                    int z5 = (int) ig4.z(f27, f14, f66, 255.0f);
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
                                                            int round = Math.round(ol.S1(f69, f67, f71));
                                                            int round2 = Math.round(ol.S1(f70, f68, f71));
                                                            drawable5.setBounds(round, round2, intrinsicWidth + round, intrinsicHeight + round2);
                                                            this.d0 = f26;
                                                            z5 = (int) (f66 * 255.0f);
                                                        }
                                                    }
                                                    float f72 = this.Q;
                                                    if (f72 <= 0.01f || chatActivityEnterView.d5 != 0.0f) {
                                                        i4 = i3;
                                                        drawable3 = drawable6;
                                                        Drawable drawable12 = drawable5;
                                                        int i12 = z5;
                                                        drawable4 = drawable12;
                                                        d(canvas, drawable4, drawable3, this.f, i12);
                                                    } else {
                                                        float f73 = z5;
                                                        int i13 = (int) ((1.0f - f72) * f73);
                                                        Drawable drawable13 = drawable5;
                                                        drawable3 = drawable6;
                                                        d(canvas, drawable13, drawable3, this.f, i13);
                                                        float S16 = ol.S1(0.6f, 1.0f, this.Q) * ol.O(6.5f);
                                                        Paint paint5 = this.R;
                                                        paint5.setColor(-1);
                                                        paint5.setAlpha((int) (f73 * this.Q));
                                                        RectF rectF2 = ol.P;
                                                        i4 = i3;
                                                        float f74 = i4;
                                                        rectF2.set(f74 - S16, f25 - S16, f74 + S16, S16 + f25);
                                                        canvas.drawRoundRect(rectF2, ol.O(3.0f), ol.O(3.0f), paint5);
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
                                                    this.d0 = c((max - ol.M(19.0f)) / Math.max(1.0f, f2 - ol.M(19.0f)));
                                                    d(canvas, drawable4, drawable3, this.f, (int) (f75 * 255.0f));
                                                    canvas.restoreToCount(save4);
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
                            f20 = (chatActivityEnterView.k0() ? f18 - chatActivityEnterView.V6 : f18) * f19;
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
                            int i82 = ChatActivityEnterView.Y7;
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
                            if (fc6.e(360928)) {
                                if (this.J) {
                                }
                                float f552 = this.Q;
                                z2 = chatActivityEnterView.t1;
                                A = ig4.A(!z2 ? 1.0f : 0.0f, f552, 0.18f, f552);
                                this.Q = A;
                                if (Math.abs((!z2 ? 1.0f : 0.0f) - A) > 0.01f) {
                                }
                                if (!this.N) {
                                    float interpolation42 = (1.0f - this.Q) * j63.g.getInterpolation(this.I);
                                    int save5 = canvas.save();
                                    float z32 = ttb.z(dl0Var.t, 1.4f, 0.878f, f20 * chatActivityEnterView.V4 * f21 * f24 * interpolation42);
                                    canvas.scale(z32, z32, i3 + chatActivityEnterView.k5, f31);
                                    dl0Var.a(i3 + chatActivityEnterView.k5, f31, canvas, dl0Var.d);
                                    canvas.restoreToCount(save5);
                                    float z42 = ttb.z(dl0Var2.t, 1.4f, 0.926f, f20 * chatActivityEnterView.V4 * f21 * f24 * interpolation42);
                                    int save22 = canvas.save();
                                    canvas.scale(z42, z42, i3 + chatActivityEnterView.k5, f31);
                                    dl0Var2.a(i3 + chatActivityEnterView.k5, f31, canvas, dl0Var2.d);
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
                    float f462 = chatActivityEnterView.c5;
                    if (z) {
                    }
                    e = fc6.e(360928);
                    dl0 dl0Var3 = this.n;
                    dl0 dl0Var22 = this.h;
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
                    f20 = (chatActivityEnterView.k0() ? f18 - chatActivityEnterView.V6 : f18) * f19;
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
                    int i822 = ChatActivityEnterView.Y7;
                    G0 = chatActivityEnterView.G0();
                    i3 = i2;
                    if (c2 != 0) {
                    }
                    f24 = f50;
                    if (this.e0 > 0.0f) {
                    }
                    this.e0 = 0.0f;
                    this.g0 = 0L;
                    if (fc6.e(360928)) {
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
                        f76 = cq1.f(f76, 0.6f, 0.4f, 0.0f);
                    }
                    j63 j63Var2 = j63.j;
                    f5 = j63Var2.getInterpolation(f77);
                    float interpolation5 = j63Var2.getInterpolation(f76);
                    if (!chatActivityEnterView.k0()) {
                        M = (ol.M(16.0f) * f5) + f40;
                    } else if (chatActivityEnterView.V6 > f8) {
                        float M5 = ol.M(19.0f);
                        if (chatActivityEnterView.I0(fArr2)) {
                            M5 = fArr2[i];
                        }
                        M = ol.S1(f40, M5, chatActivityEnterView.V6);
                    } else {
                        M = f40;
                    }
                    f4 = M * (1.0f - interpolation5);
                    if (fc6.e(360928)) {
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
                float f4622 = chatActivityEnterView.c5;
                if (z) {
                }
                e = fc6.e(360928);
                dl0 dl0Var32 = this.n;
                dl0 dl0Var222 = this.h;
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
                f20 = (chatActivityEnterView.k0() ? f18 - chatActivityEnterView.V6 : f18) * f19;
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
                int i8222 = ChatActivityEnterView.Y7;
                G0 = chatActivityEnterView.G0();
                i3 = i2;
                if (c2 != 0) {
                }
                f24 = f50;
                if (this.e0 > 0.0f) {
                }
                this.e0 = 0.0f;
                this.g0 = 0L;
                if (fc6.e(360928)) {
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
            e = fc6.e(360928);
            dl0 dl0Var322 = this.n;
            dl0 dl0Var2222 = this.h;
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
            f20 = (chatActivityEnterView.k0() ? f18 - chatActivityEnterView.V6 : f18) * f19;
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
            int i82222 = ChatActivityEnterView.Y7;
            G0 = chatActivityEnterView.G0();
            i3 = i2;
            if (c2 != 0) {
            }
            f24 = f50;
            if (this.e0 > 0.0f) {
            }
            this.e0 = 0.0f;
            this.g0 = 0L;
            if (fc6.e(360928)) {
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
            super.onMeasure(i, View.MeasureSpec.makeMeasureSpec(ol.M(194.0f), TLObject.FLAG_30));
            float measuredWidth = getMeasuredWidth() * 0.35f;
            if (measuredWidth > ol.M(140.0f)) {
                measuredWidth = ol.M(140.0f);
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
    /* compiled from: r8-map-id-7bfe5b19638e8f1970d503d8f2e7d2c0354244465e818af8d3e4f652bc60daf6 */
    public class SlideTextView extends View {
        public StaticLayout E;
        public StaticLayout F;
        public boolean G;
        public boolean H;
        public final Rect I;
        public eg0 J;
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
            boolean z = ol.q.x <= ol.M(320.0f);
            this.L = z;
            TextPaint textPaint = new TextPaint(1);
            this.a = textPaint;
            textPaint.setTextSize(ol.M(z ? 13.0f : 15.0f));
            TextPaint textPaint2 = new TextPaint(1);
            this.b = textPaint2;
            cn9.p(textPaint2, ol.M(15.0f));
            int i = wtb.Nl;
            int i2 = ChatActivityEnterView.Y7;
            paint.setColor(ChatActivityEnterView.this.J0(i));
            paint.setStyle(Paint.Style.STROKE);
            paint.setStrokeWidth(ol.O(z ? 1.0f : 1.6f));
            paint.setStrokeCap(Paint.Cap.ROUND);
            paint.setStrokeJoin(Paint.Join.ROUND);
            String M0 = of6.M0(2131745028, null);
            this.d = M0;
            String M02 = of6.M0(2131752562, "Cancel");
            this.e = M02;
            this.x = M0.toLowerCase().indexOf(M02.toLowerCase());
            b();
        }

        public final void a() {
            this.r = 1.0f;
        }

        public final void b() {
            int i = wtb.eg;
            int i2 = ChatActivityEnterView.Y7;
            ChatActivityEnterView chatActivityEnterView = ChatActivityEnterView.this;
            int J0 = chatActivityEnterView.J0(i);
            TextPaint textPaint = this.a;
            textPaint.setColor(J0);
            int i3 = wtb.dg;
            int J02 = chatActivityEnterView.J0(i3);
            this.b.setColor(J02);
            textPaint.getAlpha();
            this.s = r4.getAlpha();
            eg0 h0 = wtb.h0(ol.M(60.0f), 0, lo2.o(chatActivityEnterView.J0(i3), 26));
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
            eg0 eg0Var = this.J;
            if (eg0Var != null) {
                eg0Var.jumpToCurrentState();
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
                int M2 = ol.M(16.0f) + staticLayout.getWidth();
                int J0 = (ol.B(chatActivityEnterView.J0(wtb.d6)) >= 0.5f || (lVar = chatActivityEnterView.D2) == null) ? chatActivityEnterView.J0(wtb.eg) : lVar.s.getColor();
                TextPaint textPaint = this.a;
                textPaint.setColor(J0);
                textPaint.setAlpha((int) ((1.0f - this.n) * Color.alpha(J0) * this.r));
                this.b.setAlpha((int) (this.s * this.n));
                int color = textPaint.getColor();
                Paint paint = this.c;
                paint.setColor(color);
                boolean z = this.L;
                if (z) {
                    this.w = ol.M(16.0f);
                } else {
                    System.currentTimeMillis();
                    System.currentTimeMillis();
                    if (this.n == 0.0f && this.r > 0.8f) {
                        float currentTimeMillis = (System.currentTimeMillis() % 2000) / 2000.0f;
                        this.w = (-ol.M(6.0f)) * (currentTimeMillis < 0.5f ? (currentTimeMillis * 4.0f) - 1.0f : 3.0f - (currentTimeMillis * 4.0f));
                    }
                }
                int i4 = this.x;
                boolean z2 = i4 >= 0;
                int M3 = ol.M(5.0f) + ((int) ((getMeasuredWidth() - this.f) / 2.0f));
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
                float M4 = (((((1.0f - f10) * f9) * this.r) + f8) - (f * f10)) + ol.M(16.0f);
                float M5 = z2 ? 0.0f : this.n * ol.M(12.0f);
                if (this.n != 1.0f) {
                    int translationX = (int) ((chatActivityEnterView.C2.getTranslationX() * 0.3f) + ((1.0f - this.r) * ((-getMeasuredWidth()) / 4)));
                    Paint paint2 = chatActivityEnterView.s7 ? chatActivityEnterView.q7 : null;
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
                    f02 f02Var = chatActivityEnterView.Z0;
                    canvas2.clipRect((f02Var == null ? 0.0f : f02Var.getLeftProperty()) + ol.M(f7), 0.0f, getMeasuredWidth(), getMeasuredHeight());
                    canvas2.save();
                    int i5 = (int) f6;
                    canvas2.translate((i5 - ol.M(z ? 7.0f : 10.0f)) + i2, f3);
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
                    M = (f6 + f2) - (ol.M(f4) * this.n);
                } else {
                    measuredHeight -= ol.M(12.0f) - f3;
                    M = i;
                }
                Rect rect = this.I;
                rect.set((int) M, (int) measuredHeight, (int) (this.F.getWidth() + M), (int) (this.F.getHeight() + measuredHeight));
                rect.inset(-ol.M(f4), -ol.M(f4));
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
                    path.setLastPoint(ol.O(2.5f), f - ol.O(3.12f));
                    this.y.lineTo(0.0f, f);
                    this.y.lineTo(ol.O(2.5f), ol.O(3.12f) + f);
                } else {
                    float f2 = measuredHeight2;
                    path.setLastPoint(ol.O(4.0f), f2 - ol.O(5.0f));
                    this.y.lineTo(0.0f, f2);
                    this.y.lineTo(ol.O(4.0f), ol.O(5.0f) + f2);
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
                    chatActivityEnterView.O3.H1(5, 0, chatActivityEnterView.P ? Integer.MAX_VALUE : 0, chatActivityEnterView.p7, 0L, true);
                    dy1 dy1Var = chatActivityEnterView.K0;
                    chatActivityEnterView.p7 = 0L;
                    dy1Var.setEffect(0L);
                } else {
                    chatActivityEnterView.O3.z0(0);
                    MediaController.y().E0(0, 0, false, chatActivityEnterView.P);
                }
                chatActivityEnterView.Q3 = null;
                chatActivityEnterView.S3 = null;
                chatActivityEnterView.T3 = null;
                chatActivityEnterView.X1 = 0L;
                chatActivityEnterView.u3 = false;
                gw6 d0 = gw6.d0(chatActivityEnterView.R);
                long j2 = chatActivityEnterView.F3;
                bw1 bw1Var = chatActivityEnterView.E3;
                if (bw1Var != null && bw1Var.x4) {
                    j = bw1Var.c();
                }
                d0.E1(j2, j, null);
                chatActivityEnterView.D2(2, true);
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

    public ChatActivityEnterView(Activity activity, osa osaVar, bw1 bw1Var, boolean z, rtb rtbVar) {
        super(activity);
        byte b;
        String str;
        int i;
        zz1 zz1Var;
        this.h = 1.0f;
        this.n = 1.0f;
        this.r = 1.0f;
        this.s = 1.0f;
        this.F = 1.0f;
        this.G = 1.0f;
        this.J = 0.0f;
        byte b2 = 1;
        this.K = true;
        int i2 = xgc.t0;
        this.R = i2;
        this.S = k5.a(i2);
        this.U = 1;
        this.d0 = -1;
        this.V7 = 1;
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
        this.W1 = new rc(this, (byte) 19);
        this.k2 = 1.0f;
        this.U2 = -1;
        this.Y2 = true;
        this.s3 = -1.0f;
        this.t3 = ol.M(80.0f);
        this.C3 = new int[2];
        this.N3 = true;
        this.d4 = -1;
        this.f4 = true;
        this.g4 = new fy1(this, (byte) 0);
        this.h4 = new dg0(this);
        this.i4 = new ry1(Integer.class, "translationY", (byte) 0);
        this.j4 = new b(Float.class, "scale");
        this.k4 = new e(Float.class, "controlsScale");
        this.l4 = new Paint(1);
        this.y4 = new g(this);
        this.z4 = new bo((int[]) null);
        this.A4 = new Paint(1);
        this.G4 = new RectF();
        this.H4 = new Rect();
        this.I4 = new Rect();
        this.M4 = new fy1(this, (byte) 3);
        this.N4 = new sx1(this, (byte) 4);
        this.O4 = new sx1(this, (byte) 0);
        this.P4 = new sx1(this, (byte) 1);
        this.Q4 = new sx1(this, (byte) 2);
        this.R4 = new sx1(this, (byte) 3);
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
        this.y5 = new jj5((byte) 15);
        this.Z5 = new Paint(2);
        this.b6 = new ow1(this, (byte) 5);
        this.e6 = 1.0f;
        this.f6 = 1.0f;
        this.g6 = 1.0f;
        this.i6 = true;
        this.j6 = true;
        this.m6 = new Paint();
        this.n6 = 1.0f;
        this.o6 = new Rect();
        this.q6 = new ow1(this, (byte) 7);
        this.t6 = true;
        this.B6 = -1;
        this.J6 = new int[2];
        this.K6 = new int[2];
        this.L6 = new RectF();
        this.N6 = new RectF();
        this.P6 = new RectF();
        this.a7 = new ow1(this, (byte) 11);
        this.b7 = new fy1(this, (byte) 2);
        this.f7 = new float[2];
        this.g7 = new float[2];
        this.h7 = new int[2];
        this.k7 = new mo2[1];
        this.W7 = 1;
        this.z7 = -1;
        Paint paint = new Paint(1);
        this.E7 = paint;
        LinearGradient linearGradient = new LinearGradient(0.0f, 0.0f, 0.0f, 16.0f, new int[]{-1, 16777215}, new float[]{0.0f, 1.0f}, Shader.TileMode.CLAMP);
        this.F7 = linearGradient;
        this.G7 = new Matrix();
        j63 j63Var = j63.h;
        this.H7 = new tm(this, 0L, 280L, j63Var);
        this.I7 = new tm(this, 0L, 280L, j63Var);
        paint.setXfermode(new PorterDuffXfermode(PorterDuff.Mode.DST_OUT));
        paint.setShader(linearGradient);
        j63 j63Var2 = pc2.V;
        this.L7 = new ta4(0, this, j63Var2, 250L);
        this.M7 = new cn0(1, this, j63Var2, 250L, false);
        this.N7 = new cn0(2, this, j63Var, 320L, false);
        this.O7 = new cn0(3, this, j63Var, 320L, false);
        this.S7 = new int[2];
        this.T7 = new int[2];
        this.K4 = rtbVar;
        this.L4 = z;
        this.X2 = z && !ol.E && (bw1Var == null || !bw1Var.isInBubbleMode());
        Paint paint2 = new Paint(1);
        this.F2 = paint2;
        paint2.setColor(J0(wtb.Sf));
        setFocusable(true);
        setFocusableInTouchMode(true);
        setWillNotDraw(false);
        setClipChildren(false);
        ds7.f(this.R).b(this, ds7.l2);
        ds7.f(this.R).b(this, ds7.o2);
        ds7.f(this.R).b(this, ds7.p2);
        ds7.f(this.R).b(this, ds7.m2);
        ds7.f(this.R).b(this, ds7.X5);
        ds7.f(this.R).b(this, ds7.n2);
        ds7.f(this.R).b(this, ds7.k2);
        ds7.f(this.R).b(this, ds7.s);
        ds7.f(this.R).b(this, ds7.r2);
        ds7.f(this.R).b(this, ds7.t2);
        ds7.f(this.R).b(this, ds7.e2);
        ds7.f(this.R).b(this, ds7.z0);
        ds7.f(this.R).b(this, ds7.K);
        ds7.f(this.R).b(this, ds7.n1);
        ds7.f(this.R).b(this, ds7.s2);
        ds7.f(this.R).b(this, ds7.S2);
        ds7.f(this.R).b(this, ds7.Z2);
        ds7.f(this.R).b(this, ds7.i5);
        ds7.f(this.R).b(this, ds7.R3);
        ds7.e().b(this, ds7.l4);
        this.D3 = activity;
        this.E3 = bw1Var;
        if (bw1Var != null) {
            this.v3 = bw1Var.getClassGuid();
        }
        this.b2 = osaVar;
        this.c2 = osaVar;
        osaVar.setDelegate(this);
        this.q3 = yg7.e1().getBoolean("send_by_enter", false);
        tx1 tx1Var = new tx1(this, activity, (byte) 0);
        this.o2 = tx1Var;
        tx1Var.setClipChildren(false);
        tx1Var.setClipToPadding(false);
        tx1Var.setPadding(0, ol.M(1.0f), 0, 0);
        addView(tx1Var, sye.d(-1, -2.0f, 83, 0.0f, 1.0f, 0.0f, 0.0f));
        tx1 tx1Var2 = new tx1(this, activity, b2);
        this.n2 = tx1Var2;
        tx1Var2.setClipChildren(false);
        tx1Var.addView(tx1Var2, sye.d(-1, -2.0f, 80, 0.0f, 0.0f, 44.0f, 0.0f));
        vx1 vx1Var = new vx1(this, activity);
        this.R0 = vx1Var;
        vx1Var.setContentDescription(of6.M0(2131754880, null));
        vx1Var.setFocusable(true);
        int M = ol.M(7.5f);
        vx1Var.setPadding(M, M, M, M);
        int i3 = wtb.Nl;
        PorterDuff.Mode mode = PorterDuff.Mode.SRC_IN;
        uub.s(vx1Var, i3, rtbVar, mode);
        int i4 = wtb.i6;
        int J0 = J0(i4);
        float M2 = ol.M(19.0f);
        int M3 = ol.M(1.0f);
        int M4 = ol.M(3.0f);
        vx1Var.setBackground(wtb.W(M2, J0, M3, M4, M3, M4));
        byte b3 = 3;
        vx1Var.setOnClickListener(new rw1(this, b3));
        tx1Var2.addView(vx1Var, sye.d(44, 44.0f, 83, 2.0f, 0.0f, 0.0f, 0.0f));
        O1(false, false);
        ImageView imageView = new ImageView(activity);
        this.S0 = imageView;
        ImageView.ScaleType scaleType = ImageView.ScaleType.CENTER;
        imageView.setScaleType(scaleType);
        imageView.setImageResource(R.drawable.menu_delete_old);
        uub.s(imageView, i3, rtbVar, mode);
        int J02 = J0(i4);
        float M5 = ol.M(19.0f);
        int M6 = ol.M(1.0f);
        int M7 = ol.M(3.0f);
        imageView.setBackground(wtb.W(M5, J02, M6, M7, M6, M7));
        imageView.setVisibility(8);
        imageView.setContentDescription(of6.M0(2131754023, null));
        imageView.setOnClickListener(new rc1((Object) this, (Object) rtbVar, (byte) 10));
        tx1Var2.addView(imageView, sye.d(44, 44.0f, 83, 2.0f, 0.0f, 0.0f, 0.0f));
        if (z) {
            int i5 = bw1Var != null ? bw1Var.g4 : -1;
            kub kubVar = new kub(b3, activity, this);
            this.e2 = kubVar;
            kubVar.setOrientation(0);
            kubVar.setEnabled(false);
            kubVar.setClipChildren(false);
            tx1Var2.addView(kubVar, sye.d(-2, 44.0f, 85, 0.0f, 0.0f, 44.0f, 0.0f));
            if (i5 != 9) {
                ImageView imageView2 = new ImageView(activity);
                this.x2 = imageView2;
                b63 b63Var = new b63(activity, R.drawable.input_notify_on, i3);
                this.f0 = b63Var;
                imageView2.setImageDrawable(b63Var);
                this.f0.a(this.V2, false);
                if (this.V2) {
                    str = "AccDescrChanSilentOn";
                    i = 2131754902;
                } else {
                    str = "AccDescrChanSilentOff";
                    i = 2131754903;
                }
                imageView2.setContentDescription(of6.M0(i, str));
                uub.s(imageView2, i3, rtbVar, PorterDuff.Mode.MULTIPLY);
                imageView2.setScaleType(scaleType);
                eg0 f0 = wtb.f0(J0(i4), 1, -1);
                qub M8 = uub.M(i4);
                imageView2.setBackground(f0);
                uub.j(imageView2, f0, null, M8, rtbVar);
                imageView2.setVisibility((!this.W2 || ((zz1Var = this.O3) != null && zz1Var.b0())) ? 8 : 0);
                kubVar.addView(imageView2, sye.o(44, 44));
                imageView2.setOnClickListener(new wx1(this, bw1Var, activity));
            }
            xx1 xx1Var = new xx1(this, activity, (byte) 0);
            this.g2 = xx1Var;
            xx1Var.setScaleType(scaleType);
            uub.s(xx1Var, i3, rtbVar, PorterDuff.Mode.MULTIPLY);
            xx1Var.setImageResource(R.drawable.msg_input_attach2);
            eg0 f02 = wtb.f0(J0(i4), 1, -1);
            qub M9 = uub.M(i4);
            xx1Var.setBackground(f02);
            uub.j(xx1Var, f02, null, M9, rtbVar);
            tx1Var2.addView(xx1Var, sye.e(44, 44, 85));
            b = 4;
            xx1Var.setOnClickListener(new rw1(this, b));
            xx1Var.setContentDescription(of6.M0(2131754917, null));
            z2(1);
        } else {
            b = 4;
        }
        ImageView imageView3 = new ImageView(activity);
        this.i2 = imageView3;
        oc ocVar = new oc(activity);
        this.h2 = ocVar;
        imageView3.setImageDrawable(ocVar);
        imageView3.setScaleType(scaleType);
        PorterDuff.Mode mode2 = PorterDuff.Mode.MULTIPLY;
        uub.s(imageView3, i3, rtbVar, mode2);
        eg0 f03 = wtb.f0(J0(i4), 1, ol.M(16.0f));
        qub M10 = uub.M(i4);
        imageView3.setBackground(f03);
        uub.j(imageView3, f03, null, M10, rtbVar);
        tx1Var.addView(imageView3, sye.d(44, 44.0f, 51, 0.0f, 1.0f, 0.0f, 0.0f));
        imageView3.setContentDescription(of6.M0(2131755003, null));
        d5f.a(imageView3);
        imageView3.setOnClickListener(new rw1(this, (byte) 5));
        imageView3.setVisibility(8);
        imageView3.setAlpha(0.0f);
        imageView3.setScaleX(0.6f);
        imageView3.setScaleY(0.6f);
        ImageView imageView4 = new ImageView(activity);
        this.j2 = imageView4;
        imageView4.setImageResource(R.drawable.iv_fullscreen);
        imageView4.setScaleType(scaleType);
        uub.s(imageView4, i3, rtbVar, mode2);
        eg0 f04 = wtb.f0(J0(i4), 1, ol.M(16.0f));
        qub M11 = uub.M(i4);
        imageView4.setBackground(f04);
        uub.j(imageView4, f04, null, M11, rtbVar);
        tx1Var.addView(imageView4, sye.d(44, 44.0f, 53, 0.0f, 1.0f, 0.0f, 0.0f));
        imageView4.setContentDescription(of6.M0(2131754018, null));
        d5f.a(imageView4);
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
        uub.s(imageView5, wtb.Yl, rtbVar, mode);
        tx1Var.addView(imageView5, sye.e(44, 44, 85));
        tx1 tx1Var3 = new tx1(this, activity, (byte) 2);
        this.p2 = tx1Var3;
        tx1Var3.setClipChildren(false);
        tx1Var3.setClipToPadding(false);
        tx1Var.addView(tx1Var3, sye.e(100, 44, 85));
        a aVar = new a(this, activity, rtbVar);
        this.a1 = aVar;
        aVar.setSoundEffectsEnabled(false);
        tx1Var3.addView(aVar, sye.e(44, 44, 85));
        aVar.setFocusable(true);
        aVar.setImportantForAccessibility(1);
        Drawable mutate = getResources().getDrawable(R.drawable.input_mic).mutate();
        this.B4 = mutate;
        uub.x(this, mutate, i3, rtbVar, mode2);
        Drawable mutate2 = getResources().getDrawable(R.drawable.input_video).mutate();
        this.C4 = mutate2;
        uub.x(this, mutate2, i3, rtbVar, mode2);
        by1 by1Var = new by1(this, activity);
        this.c1 = by1Var;
        by1Var.setImportantForAccessibility(2);
        int M12 = ol.M(10.0f);
        by1Var.setPadding(M12, M12, M12, M12);
        aVar.addView(by1Var, sye.c(44.0f, 44));
        ImageView imageView6 = new ImageView(activity);
        this.Q0 = imageView6;
        imageView6.setVisibility(b);
        imageView6.setScaleType(ImageView.ScaleType.CENTER_INSIDE);
        cy1 cy1Var = new cy1();
        this.E2 = cy1Var;
        imageView6.setImageDrawable(cy1Var);
        imageView6.setContentDescription(of6.M0(2131752562, "Cancel"));
        imageView6.setSoundEffectsEnabled(false);
        imageView6.setScaleX(0.1f);
        imageView6.setScaleY(0.1f);
        imageView6.setAlpha(0.0f);
        eg0 f05 = wtb.f0(J0(i4), 1, -1);
        qub M13 = uub.M(i4);
        imageView6.setBackground(f05);
        uub.j(imageView6, f05, null, M13, rtbVar);
        tx1Var3.addView(imageView6, sye.e(44, 44, 85));
        imageView6.setOnClickListener(new rw1(this, (byte) 11));
        dy1 dy1Var = new dy1(this, activity, c() ? R.drawable.input_schedule : R.drawable.send_plane_24, rtbVar);
        this.K0 = dy1Var;
        dy1Var.setVisibility(b);
        dy1Var.setContentDescription(of6.M0(2131745355, null));
        byte b4 = 0;
        dy1Var.setSoundEffectsEnabled(false);
        dy1Var.setScaleX(0.1f);
        dy1Var.setScaleY(0.1f);
        dy1Var.setAlpha(0.0f);
        tx1Var3.addView(dy1Var, sye.e(100, 44, 85));
        dy1Var.setOnClickListener(new rw1(this, (byte) 12));
        dy1Var.setOnLongClickListener(new kx1(this, b4));
        if (ol.B1()) {
            tx1Var3.setOnLongClickListener(new kx1(this, b4));
        }
        x9a x9aVar = new x9a(activity, rtbVar);
        this.J0 = x9aVar;
        x9aVar.setVisibility(b);
        x9aVar.setOnClickListener(new rw1(this, (byte) 17));
        tx1Var3.addView(x9aVar, sye.e(44, 44, 85));
        d02 d02Var = new d02(activity);
        tra traVar = (tra) d02Var.c;
        this.G0 = d02Var;
        traVar.setTextSize(16);
        d02Var.invalidate();
        d02Var.setVisibility(b);
        d02Var.setSoundEffectsEnabled(false);
        d02Var.setScaleX(0.1f);
        d02Var.setScaleY(0.1f);
        d02Var.setAlpha(0.0f);
        d02Var.setPadding(ol.M(14.0f), 0, ol.M(14.0f), 0);
        traVar.setGravity(21);
        d02Var.invalidate();
        traVar.setTextColor(J0(i3));
        d02Var.invalidate();
        tx1Var3.addView(d02Var, sye.e(74, 44, 85));
        d02Var.setOnClickListener(new rw1(this, (byte) 20));
        d02Var.setOnLongClickListener(new kx1(this, b2));
        SharedPreferences d1 = yg7.d1();
        this.m3 = d1.getInt("kbd_height", ol.M(200.0f));
        this.n3 = d1.getInt("kbd_height_land3", ol.M(200.0f));
        X1(false, false);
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
        om[] omVarArr;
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
        if (charSequence != null && eVar != null && !xgc.h(i).p() && xgc.h(i).e() != j && (charSequence instanceof Spanned) && (omVarArr = (om[]) ((Spanned) charSequence).getSpans(0, charSequence.length(), om.class)) != null) {
            int i5 = 0;
            while (i5 < omVarArr.length) {
                om omVar = omVarArr[i5];
                if (omVar != null) {
                    TLRPC.Document document = omVar.document;
                    if (document == null) {
                        i3 = i;
                        document = dm.e(i3, omVar.getDocumentId());
                    } else {
                        i3 = i;
                    }
                    long documentId = omVarArr[i5].getDocumentId();
                    if (document == null) {
                        ArrayList t0 = gw6.d0(i3).t0(5);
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
                        ArrayList arrayList6 = gw6.d0(i3).t0[1];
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
                                        TLRPC.TL_messages_stickerSet n0 = gw6.d0(i3).n0(tL_inputStickerSetID, true);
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
                    if (document != null && (N0 = yg7.s1(i3).N0(-j)) != null && N0.emojiset != null && (a0 = gw6.d0(i3).a0(N0.emojiset)) != null) {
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
                    if (document == null || !s87.m3(document)) {
                        b41.b0(eVar).r(document, ol.T2(of6.M0(2131743505, "UnlockPremiumEmojiHint")), of6.M0(2131746749, "PremiumMore"), new ax1(eVar, (byte) 0)).j();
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
        return ttb.B(i, 2.0f, 3.0f, i * i);
    }

    public static float V2(float f, float f2, float f3, float f4, float f5, float f6) {
        return ttb.z(f6, 0.2f, 0.9f, Utilities.i((((float) Math.hypot(f3 - f, f4 - f2)) / Math.max(1.0f, Math.abs(f5))) * 1.1f, 0.6f, 0.26f));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public s87 getThreadMessage() {
        bw1 bw1Var = this.E3;
        if (bw1Var != null) {
            return bw1Var.m4;
        }
        return null;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public int getThreadMessageId() {
        s87 s87Var;
        bw1 bw1Var = this.E3;
        if (bw1Var == null || (s87Var = bw1Var.m4) == null) {
            return 0;
        }
        return s87Var.e1();
    }

    private String getTopicKeyString() {
        bw1 bw1Var = this.E3;
        if (bw1Var == null || !bw1Var.x4) {
            return String.valueOf(this.F3);
        }
        return this.F3 + "_" + bw1Var.c();
    }

    public static CharSequence q(Paint.FontMetricsInt fontMetricsInt, CharSequence charSequence, ArrayList arrayList) {
        boolean z;
        boolean z2;
        Collections.sort(arrayList, gw6.g2);
        SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder(fr4.a(charSequence, false));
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
                            iec iecVar = new iec("" + ((TLRPC.TL_inputMessageEntityMentionName) messageEntity).user_id.user_id, 3, null);
                            int i2 = messageEntity.offset;
                            spannableStringBuilder.setSpan(iecVar, i2, messageEntity.length + i2, 33);
                        } else if (messageEntity instanceof TLRPC.TL_messageEntityMentionName) {
                            if (messageEntity.offset + messageEntity.length < spannableStringBuilder.length() && spannableStringBuilder.charAt(messageEntity.offset + messageEntity.length) == ' ') {
                                messageEntity.length++;
                            }
                            iec iecVar2 = new iec("" + ((TLRPC.TL_messageEntityMentionName) messageEntity).user_id, 3, null);
                            int i3 = messageEntity.offset;
                            spannableStringBuilder.setSpan(iecVar2, i3, messageEntity.length + i3, 33);
                        } else if (messageEntity instanceof TLRPC.TL_messageEntityCode) {
                            osb osbVar = new osb();
                            osbVar.a |= 4;
                            psb psbVar = new psb(osbVar, 0);
                            int i4 = messageEntity.offset;
                            gw6.f(psbVar, i4, messageEntity.length + i4, spannableStringBuilder, true);
                        } else if (!(messageEntity instanceof TLRPC.TL_messageEntityPre)) {
                            if (messageEntity instanceof TLRPC.TL_messageEntityBold) {
                                osb osbVar2 = new osb();
                                osbVar2.a |= 1;
                                psb psbVar2 = new psb(osbVar2, 0);
                                int i5 = messageEntity.offset;
                                gw6.f(psbVar2, i5, messageEntity.length + i5, spannableStringBuilder, true);
                            } else if (messageEntity instanceof TLRPC.TL_messageEntityItalic) {
                                osb osbVar3 = new osb();
                                osbVar3.a |= 2;
                                psb psbVar3 = new psb(osbVar3, 0);
                                int i6 = messageEntity.offset;
                                gw6.f(psbVar3, i6, messageEntity.length + i6, spannableStringBuilder, true);
                            } else if (messageEntity instanceof TLRPC.TL_messageEntityStrike) {
                                osb osbVar4 = new osb();
                                osbVar4.a |= 8;
                                psb psbVar4 = new psb(osbVar4, 0);
                                int i7 = messageEntity.offset;
                                gw6.f(psbVar4, i7, messageEntity.length + i7, spannableStringBuilder, true);
                            } else if (messageEntity instanceof TLRPC.TL_messageEntityUnderline) {
                                osb osbVar5 = new osb();
                                osbVar5.a |= 16;
                                psb psbVar5 = new psb(osbVar5, 0);
                                int i8 = messageEntity.offset;
                                gw6.f(psbVar5, i8, messageEntity.length + i8, spannableStringBuilder, true);
                            } else if (messageEntity instanceof TLRPC.TL_messageEntityTextUrl) {
                                hec hecVar = new hec(messageEntity.url, null);
                                int i9 = messageEntity.offset;
                                spannableStringBuilder.setSpan(hecVar, i9, messageEntity.length + i9, 33);
                            } else if (messageEntity instanceof TLRPC.TL_messageEntityFormattedDate) {
                                osb osbVar6 = new osb();
                                osbVar6.a |= 128;
                                int i10 = messageEntity.offset;
                                osbVar6.b = i10;
                                osbVar6.c = i10 + messageEntity.length;
                                osbVar6.d = messageEntity;
                                int i11 = messageEntity.offset;
                                fr4 fr4Var = new fr4(spannableStringBuilder.subSequence(i11, messageEntity.length + i11).toString(), osbVar6, (TLRPC.TL_messageEntityFormattedDate) messageEntity);
                                int i12 = messageEntity.offset;
                                spannableStringBuilder.setSpan(fr4Var, i12, messageEntity.length + i12, 33);
                            } else if (messageEntity instanceof TLRPC.TL_messageEntitySpoiler) {
                                osb osbVar7 = new osb();
                                osbVar7.a |= 256;
                                psb psbVar6 = new psb(osbVar7, 0);
                                int i13 = messageEntity.offset;
                                gw6.f(psbVar6, i13, messageEntity.length + i13, spannableStringBuilder, true);
                            } else if (messageEntity instanceof TLRPC.TL_messageEntityCustomEmoji) {
                                TLRPC.TL_messageEntityCustomEmoji tL_messageEntityCustomEmoji = (TLRPC.TL_messageEntityCustomEmoji) messageEntity;
                                om omVar = tL_messageEntityCustomEmoji.document != null ? new om(tL_messageEntityCustomEmoji.document, fontMetricsInt) : new om(tL_messageEntityCustomEmoji.document_id, fontMetricsInt);
                                int i14 = messageEntity.offset;
                                spannableStringBuilder.setSpan(omVar, i14, messageEntity.length + i14, 33);
                            }
                        }
                    }
                } catch (Exception e) {
                    ue4.g(e, true);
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
                        a79.e(spannableStringBuilder, i18, i21, z4);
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
                a79.e(spannableStringBuilder, i18, spannableStringBuilder.length(), z4);
            }
        } else {
            z = true;
        }
        CharSequence m = sx3.m(new SpannableStringBuilder(spannableStringBuilder), fontMetricsInt, false, null, 0);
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
                ue4.g(e2, z);
            }
        }
        return m;
    }

    private void setHintGlass(ek5 ek5Var) {
        bw1 bw1Var = this.E3;
        if (bw1Var != null) {
            ek5Var.l(bw1Var.L);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void setSlowModeButtonVisible(boolean z) {
        int i;
        int i2 = z ? 0 : 8;
        d02 d02Var = this.G0;
        d02Var.setVisibility(i2);
        if (z) {
            i = ol.M(d02Var.b ? 26.0f : 16.0f);
        } else {
            i = 0;
        }
        vy1 vy1Var = this.F0;
        if (vy1Var == null || vy1Var.getPaddingRight() == i) {
            return;
        }
        this.F0.setPadding(0, ol.M(9.0f), i, ol.M(10.0f));
    }

    public final boolean A() {
        uz1 B = B();
        return (TextUtils.equals(B.a, this.R2.a) && gw6.M(this.R2.b, B.b)) ? false : true;
    }

    public final void A0(boolean z) {
        xx1 xx1Var = this.g2;
        if (xx1Var != null) {
            xx1Var.invalidate();
        }
        kub kubVar = this.e2;
        if (kubVar == null || this.N2 || this.u3 || N2() || this.Q3 != null) {
            return;
        }
        vy1 vy1Var = this.F0;
        if (vy1Var == null || vy1Var.length() <= 0) {
            this.C7 = 0L;
            if (z) {
                this.F = 0.0f;
                s2();
            }
            x1();
            this.y = 0.0f;
            this.D7 = ol.M(8.0f);
            s2();
            ValueAnimator ofFloat = ValueAnimator.ofFloat(ol.M(8.0f), 0.0f);
            ofFloat.addUpdateListener(new sw1(this, (byte) 12));
            AnimatorSet animatorSet = new AnimatorSet();
            animatorSet.playTogether(ObjectAnimator.ofFloat(kubVar, this.O4, 1.0f), ofFloat, y());
            if (xx1Var != null) {
                ViewPropertyAnimator viewPropertyAnimator = this.f2;
                if (viewPropertyAnimator != null) {
                    viewPropertyAnimator.cancel();
                    this.f2 = null;
                }
                if (z || xx1Var.getAlpha() < 0.05f) {
                    this.k2 = 0.0f;
                    xx1Var.setAlpha(0.0f);
                    xx1Var.setScaleX(0.88f);
                    xx1Var.setScaleY(0.88f);
                }
                this.k2 = 1.0f;
                animatorSet.playTogether(ObjectAnimator.ofFloat(xx1Var, (Property<xx1, Float>) View.ALPHA, 1.0f), ObjectAnimator.ofFloat(xx1Var, (Property<xx1, Float>) View.SCALE_X, 1.0f), ObjectAnimator.ofFloat(xx1Var, (Property<xx1, Float>) View.SCALE_Y, 1.0f));
            }
            animatorSet.setDuration(220L);
            animatorSet.setInterpolator(j63.h);
            animatorSet.start();
        }
    }

    public final void A1() {
        if (this.J1 || this.S1 != null) {
            ol.r(this.W1);
            ValueAnimator valueAnimator = this.V1;
            if (valueAnimator != null) {
                valueAnimator.cancel();
                this.V1 = null;
            }
            euc eucVar = this.S1;
            if (eucVar != null) {
                if (eucVar.c.hasFocus()) {
                    ol.u1(this.S1.c);
                    this.S1.c.clearFocus();
                }
                this.S1.setCollapsing(true);
            }
            this.T1 = false;
            this.a6 = false;
            V1(false);
            u(0.0f);
            fb9 fb9Var = this.i1;
            if (fb9Var != null) {
                fb9Var.setVisibility(8);
            }
            n79 n79Var = this.h1;
            if (n79Var != null) {
                n79Var.setVisibility(0);
            }
            l lVar = this.D2;
            if (lVar != null) {
                this.c6 = 0.0f;
                lVar.setTranslationY(this.d6 + this.R7);
            }
            dy1 dy1Var = this.K0;
            if (dy1Var != null) {
                ol.r(this.b6);
                dy1Var.setIconDimmed(false);
            }
        }
    }

    /* JADX WARN: Code restructure failed: missing block: B:29:0x00a5, code lost:
    
        if (yg7.s1(r14.R).Y3.getBoolean("show_gift_for_" + r14.E3.a(), true) == false) goto L33;
     */
    /* JADX WARN: Code restructure failed: missing block: B:57:0x00db, code lost:
    
        if (yg7.s1(r14.R).Y3.getBoolean(java.util.Calendar.getInstance().get(1) + "show_gift_for_" + r14.E3.a(), true) == false) goto L37;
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
        rtb rtbVar;
        ek5 ek5Var;
        TLRPC.UserFull userFull = getParentFragment() == null ? null : getParentFragment().t8;
        TLRPC.UserFull Y1 = yg7.s1(this.R).Y1(xgc.h(this.R).e());
        TLRPC.User i = getParentFragment() == null ? null : getParentFragment().i();
        byte b = 1;
        if (!yg7.s1(this.R).M3() && getParentFragment() != null && i != null) {
            boolean z3 = d21.a;
            if ((!lhc.D(i) || (Y1 != null && Y1.display_gifts_button)) && !lhc.v(i) && !yg7.J2(i) && userFull != null) {
                if (!i.premium && yg7.s1(this.R).l4.M0.f && yg7.s1(this.R).l4.L0.f) {
                }
                if (nk0.e(userFull.birthday)) {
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
                bw1 bw1Var = this.E3;
                if (bw1Var != null && bw1Var.g4 == 0) {
                    z2 = true;
                    if (!z2 && (ek5Var = this.M) != null) {
                        ek5Var.f(true);
                    }
                    if (z2 && this.z2 == null) {
                        return;
                    }
                    rtbVar = this.K4;
                    if (this.z2 == null && this.E3 != null) {
                        xx1 xx1Var = new xx1(this, getContext(), b);
                        this.z2 = xx1Var;
                        xx1Var.setImageResource(R.drawable.msg_input_gift);
                        uub.s(this.z2, wtb.Nl, rtbVar, PorterDuff.Mode.MULTIPLY);
                        this.z2.setVisibility(8);
                        this.z2.setContentDescription(of6.M0(2131749461, null));
                        this.z2.setScaleType(ImageView.ScaleType.CENTER);
                        xx1 xx1Var2 = this.z2;
                        int i2 = wtb.i6;
                        uub.R(xx1Var2, wtb.f0(J0(i2), 1, -1), null, uub.M(i2), rtbVar);
                        this.e2.addView(this.z2, 0, sye.e(44, 44, 21));
                        this.z2.setOnClickListener(new rw1(this, (byte) 21));
                    }
                    ol.T3(this.z2, z2, 1.0f, true, 1.0f, z, new sw1(this, (byte) 7));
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
            ek5Var.f(true);
        }
        if (z2) {
        }
        rtbVar = this.K4;
        if (this.z2 == null) {
            xx1 xx1Var3 = new xx1(this, getContext(), b);
            this.z2 = xx1Var3;
            xx1Var3.setImageResource(R.drawable.msg_input_gift);
            uub.s(this.z2, wtb.Nl, rtbVar, PorterDuff.Mode.MULTIPLY);
            this.z2.setVisibility(8);
            this.z2.setContentDescription(of6.M0(2131749461, null));
            this.z2.setScaleType(ImageView.ScaleType.CENTER);
            xx1 xx1Var22 = this.z2;
            int i22 = wtb.i6;
            uub.R(xx1Var22, wtb.f0(J0(i22), 1, -1), null, uub.M(i22), rtbVar);
            this.e2.addView(this.z2, 0, sye.e(44, 44, 21));
            this.z2.setOnClickListener(new rw1(this, (byte) 21));
        }
        ol.T3(this.z2, z2, 1.0f, true, 1.0f, z, new sw1(this, (byte) 7));
        if (z2) {
        }
    }

    public final uz1 B() {
        vy1 vy1Var = this.F0;
        CharSequence[] charSequenceArr = {ol.n1(vy1Var == null ? "" : vy1Var.getTextToUse())};
        ArrayList Y = gw6.d0(this.R).Y(charSequenceArr, true, true);
        CharSequence charSequence = charSequenceArr[0];
        int size = Y.size();
        for (int i = 0; i < size; i++) {
            TLRPC.MessageEntity messageEntity = (TLRPC.MessageEntity) Y.get(i);
            if (messageEntity.offset + messageEntity.length > charSequence.length()) {
                messageEntity.length = charSequence.length() - messageEntity.offset;
            }
        }
        uz1 uz1Var = new uz1();
        uz1Var.a = charSequence.toString();
        uz1Var.b = Y;
        return uz1Var;
    }

    public final hz1 B0(s87 s87Var, boolean z) {
        hz1 hz1Var = new hz1(s87Var.K1, s87Var.k, true, true);
        if (z) {
            vy1 vy1Var = this.F0;
            CharSequence[] charSequenceArr = {vy1Var == null ? "" : vy1Var.getTextToUse()};
            ArrayList Y = gw6.d0(this.R).Y(charSequenceArr, true, true);
            SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder(charSequenceArr[0].toString());
            s87.b(spannableStringBuilder, Y, true, true, false, true, 0);
            hz1Var.z = s87.B5(sx3.m(spannableStringBuilder, wtb.o2.getFontMetricsInt(), false, null, 0), Y, wtb.o2.getFontMetricsInt(), false);
        }
        return hz1Var;
    }

    public final void B1() {
        fb9 fb9Var = this.i1;
        if (fb9Var != null) {
            fb9Var.setPlaying(false);
        }
        if (this.T3 != null) {
            this.O3.H1(2, 0, this.P ? Integer.MAX_VALUE : 0, this.p7, 0L, true);
            this.p7 = 0L;
            this.K0.setEffect(0L);
        } else {
            s87 s87Var = MediaController.y().v0;
            if (s87Var != null && s87Var == this.S3) {
                MediaController.y().m(true, true, false, false);
            }
        }
        if (this.R3 != null) {
            if (d21.a) {
                cn9.s(this.R3, new StringBuilder("delete file "));
            }
            new File(this.R3).delete();
        }
        MediaController.y().j(true);
        gw6 d0 = gw6.d0(this.R);
        long j = this.F3;
        bw1 bw1Var = this.E3;
        d0.E1(j, (bw1Var == null || !bw1Var.x4) ? 0L : bw1Var.c(), null);
        MediaController.y().E0(0, 0, false, false);
        this.X1 = 0L;
        P0(false);
        Q(true);
    }

    public final void B2() {
        vy1 vy1Var = this.F0;
        if (vy1Var != null) {
            vy1Var.setTranslationX(this.I + this.H);
        }
    }

    public final float C(boolean z) {
        float f;
        float f2;
        cn0 cn0Var = this.M7;
        ta4 ta4Var = this.L7;
        if (z) {
            f = ta4Var.h ? ta4Var.g : ta4Var.f;
            f2 = cn0Var.f ? 1.0f : 0.0f;
        } else {
            f = ta4Var.f;
            f2 = cn0Var.e;
        }
        return ((this.v2 != null ? r2.getMeasuredHeight() : 0) * f2) + f;
    }

    public final void C0() {
        if (this.A6 != null || this.F0 == null) {
            return;
        }
        sp3 sp3Var = new sp3(this.F0);
        this.A6 = sp3Var;
        sp3Var.C = true;
        sp3Var.D = true;
        sp3Var.F = 0.0f;
        sp3Var.E = ol.M(5.0f);
        ob2 G0 = G0();
        if (G0 != null) {
            if (this.M6 == null) {
                this.M6 = new gp3();
            }
            if (G0.n == null) {
                G0.n = new f11((Object) this, (Object) G0, (byte) 20);
            }
        }
        int max = Math.max(this.F0.getWidth(), ol.q.x);
        sp3 sp3Var2 = this.A6;
        int M = ol.M(160.0f);
        sp3Var2.getClass();
        e1b e1bVar = sp3Var2.c;
        if (max <= 0 || M <= 0) {
            return;
        }
        int M2 = (ol.M(4.0f) + max) * M;
        int[] iArr = sp3Var2.G;
        if (iArr == null || iArr.length < M2) {
            try {
                sp3Var2.G = new int[M2];
            } catch (Throwable unused) {
            }
        }
        try {
            Bitmap createBitmap = Bitmap.createBitmap(ol.M(24.0f), ol.M(12.0f), Bitmap.Config.ARGB_8888);
            Canvas canvas = new Canvas(createBitmap);
            canvas.drawColor(-16777216);
            int i = sp3Var2.w;
            int i2 = sp3Var2.x;
            sp3Var2.w = 0;
            sp3Var2.x = createBitmap.getHeight();
            int f = sp3Var2.f(64, createBitmap, true);
            for (int i3 = 0; i3 < f; i3++) {
                float[] fArr = sp3Var2.i;
                int i4 = i3 * 3;
                e1bVar.h(fArr[i4], fArr[i4 + 1], 1.0f, -1.0f, 0.05f, 0.0f);
            }
            e1bVar.b(canvas, 1.0f);
            e1bVar.a();
            sp3Var2.k = 0;
            sp3Var2.w = i;
            sp3Var2.x = i2;
            createBitmap.recycle();
        } catch (Throwable unused2) {
        }
    }

    public final void C1(TL_iv.RichMessage richMessage) {
        bw1 bw1Var = this.E3;
        if (bw1Var != null) {
            gw6.d0(this.R).U1(bw1Var.a(), bw1Var.N5(bw1Var.F5), "", null, null, null, null, 0L, false, false, richMessage);
        }
        setRichDraftPreview(richMessage);
    }

    public final void C2(TLRPC.Chat chat, TLRPC.UserFull userFull) {
        oz1 oz1Var;
        this.B0 = false;
        boolean z = true;
        this.b = true;
        this.A0 = true;
        this.y0 = true;
        this.z0 = true;
        if (chat != null) {
            this.b1 = (ne2.v(chat) || (ne2.s(chat) && this.T2)) ? false : true;
            this.b = ne2.t(chat);
            boolean q = ne2.q(chat);
            this.A0 = q;
            boolean z2 = (this.b || q) ? false : true;
            this.B0 = z2;
            this.n = z2 ? 0.5f : 1.0f;
            x2();
            if (!this.B0 && (oz1Var = this.V0) != null) {
                oz1Var.K(-this.F3, !this.A0, !this.b);
            }
            this.y0 = ne2.s(chat);
            this.z0 = ne2.v(chat);
        } else if (userFull != null) {
            this.b1 = userFull.voice_messages_forbidden;
            this.L = userFull;
        }
        if (chat != null || userFull != null) {
            this.n1 = this.b1;
            this.k1 = chat != null ? !ne2.v(chat) : userFull.voice_messages_forbidden;
            this.o1 = chat != null && ne2.s(chat) && this.T2;
        }
        boolean z3 = this.k1 && this.A0 && !this.U7 && mpe.a(getContext());
        this.l1 = z3;
        this.b1 = this.n1 && !z3;
        m0();
        if (this.k1 && !this.m1) {
            this.m1 = true;
            DictationAsr.i(this.q1);
            if (!qp3.h()) {
                qp3.j();
            }
        }
        float f = this.b1 ? 0.5f : 1.0f;
        a aVar = this.a1;
        aVar.setAlpha(f);
        aVar.invalidate();
        PorterDuffColorFilter porterDuffColorFilter = new PorterDuffColorFilter(this.b1 ? J0(wtb.Nl) : -1, PorterDuff.Mode.SRC_IN);
        by1 by1Var = this.c1;
        by1Var.setColorFilter(porterDuffColorFilter);
        by1Var.invalidate();
        y2(false);
        boolean z4 = this.d1;
        if (!this.y0 && z4) {
            z4 = false;
        }
        if (this.l1 && this.o1) {
            z4 = yg7.e1().getBoolean("currentModeVideo", false);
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
        b02 b02Var = this.a2;
        if (b02Var != null) {
            b02Var.d(k0());
        }
        by1Var.invalidate();
    }

    @Override // sa4
    public final void D(int i, float f, float f2, ta4 ta4Var) {
        tx1 tx1Var;
        float f3 = 0.0f;
        if (i == 0) {
            euc eucVar = this.S1;
            if (eucVar != null) {
                eucVar.setVisibleHeight(f);
            }
            if (this.D2 != null) {
                if (this.J1 && this.a6 && (tx1Var = this.f1) != null && tx1Var.getVisibility() == 0) {
                    f3 = -Math.max(0.0f, f - ol.M(44.0f));
                }
                this.c6 = f3;
                this.D2.setTranslationY(f3 + this.d6 + this.R7);
            }
            S();
            T();
        } else if (i == 1) {
            S();
            T();
        } else {
            if (i == 2) {
                x9a x9aVar = this.J0;
                x9aVar.setAlpha(f);
                x9aVar.setScaleX(ol.S1(0.5f, 1.0f, f));
                x9aVar.setScaleY(ol.S1(0.5f, 1.0f, f));
                x9aVar.setVisibility(f <= 0.0f ? 4 : 0);
            } else if (i == 3) {
                float S1 = ol.S1(1.0f, 0.79f, f);
                tx1 tx1Var2 = this.p2;
                tx1Var2.setScaleX(S1);
                tx1Var2.setScaleY(ol.S1(1.0f, 0.79f, f));
                float S12 = ol.S1(0.79f, 1.0f, f);
                ImageView imageView = this.q2;
                imageView.setScaleX(S12);
                imageView.setScaleY(ol.S1(0.79f, 1.0f, f));
                imageView.setVisibility(f <= 0.0f ? 8 : 0);
                imageView.setAlpha(f);
                dy1 dy1Var = this.K0;
                if (dy1Var != null) {
                    dy1Var.setSameWidthFactor(f);
                }
            }
        }
        invalidate();
    }

    public final cp3 D0() {
        cp3 cp3Var = this.j1;
        if (cp3Var != null) {
            return cp3Var;
        }
        cp3 cp3Var2 = new cp3(getContext(), new d(this));
        this.j1 = cp3Var2;
        return cp3Var2;
    }

    public final void D1(SpannableStringBuilder spannableStringBuilder, boolean z, int i, int i2) {
        if (this.F0 == null) {
            return;
        }
        SpannableStringBuilder spannableStringBuilder2 = new SpannableStringBuilder(spannableStringBuilder);
        sx3.m(spannableStringBuilder2, this.F0.getPaint().getFontMetricsInt(), false, null, 0);
        om[] omVarArr = (om[]) spannableStringBuilder2.getSpans(0, spannableStringBuilder2.length(), om.class);
        if (omVarArr != null) {
            for (om omVar : omVarArr) {
                omVar.applyFontMetrics(this.F0.getPaint().getFontMetricsInt(), dm.f());
            }
        }
        a79.c(spannableStringBuilder2);
        U();
        setFieldText(spannableStringBuilder2);
        F1(z, i, i2, 0L, true);
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:190:0x12c5  */
    /* JADX WARN: Type inference failed for: r0v24, types: [w02] */
    /* JADX WARN: Type inference failed for: r13v11 */
    /* JADX WARN: Type inference failed for: r13v8 */
    /* JADX WARN: Type inference failed for: r38v2 */
    /* JADX WARN: Type inference failed for: r38v3 */
    /* JADX WARN: Type inference failed for: r38v4 */
    /* JADX WARN: Type inference failed for: r38v6 */
    /* JADX WARN: Type inference failed for: r38v7 */
    /* JADX WARN: Type inference failed for: r38v8 */
    /* JADX WARN: Type inference failed for: r41v0, types: [byte, int] */
    /* JADX WARN: Type inference failed for: r4v100, types: [w02] */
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
        f02 f02Var;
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
        f02 f02Var2;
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
        h02 h02Var = h02.a;
        h02 h02Var2 = h02.b;
        Float valueOf = Float.valueOf(0.0f);
        this.H1 = SystemClock.uptimeMillis() + 1500;
        O2(i);
        Runnable runnable = this.g0;
        if (runnable != null) {
            ol.r(runnable);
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
                this.n7 = i;
                return;
            }
            boolean z7 = this.n7 == 3;
            if (!z7) {
                this.P = false;
                l lVar = this.D2;
                if (lVar != null) {
                    lVar.E.f(1, false, false);
                }
                gw6 d0 = gw6.d0(this.R);
                long j = this.F3;
                bw1 bw1Var = this.E3;
                d0.h2(j, (bw1Var == null || !bw1Var.x4) ? 0L : bw1Var.c(), this.P);
                this.X1 = 0L;
            }
            d0();
            this.l3 = true;
            oz1 oz1Var = this.V0;
            if (oz1Var != null) {
                oz1Var.setEnabled(false);
            }
            try {
                if (this.f3 == null) {
                    PowerManager.WakeLock newWakeLock = ((PowerManager) org.telegram.messenger.a.b.getSystemService("power")).newWakeLock(536870918, "telegram:audio_record_lock");
                    this.f3 = newWakeLock;
                    newWakeLock.acquire();
                }
            } catch (Exception e) {
                ue4.f(e);
            }
            ol.e2(this.D3);
            zz1 zz1Var = this.O3;
            if (zz1Var != null) {
                zz1Var.z0(0);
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
            b02 b02Var = this.a2;
            if (b02Var != null) {
                b02Var.c();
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
            b02 b02Var2 = this.a2;
            if (b02Var2 != null) {
                b02Var2.d(k0());
            }
            this.Z0.setTranslationX(ol.M(20.0f));
            this.Z0.setAlpha(0.0f);
            byte b = this.n7;
            SlideTextView slideTextView2 = this.Z1;
            if (b != 3) {
                slideTextView2.setTranslationX(ol.M(20.0f));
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
            this.C2.h(this.n7 == 3);
            this.Z2 = false;
            Y0();
            AnimatorSet animatorSet3 = new AnimatorSet();
            animatorSet3.playTogether(ObjectAnimator.ofFloat(this.R0, this.N4, 0.0f), ObjectAnimator.ofFloat(this.R0, this.P4, 0.0f), ObjectAnimator.ofFloat(this.a2, (Property<b02, Float>) property4, 1.0f), ObjectAnimator.ofFloat(this.a2, (Property<b02, Float>) property3, 1.0f), ObjectAnimator.ofFloat(this.Z0, (Property<f02, Float>) property, 0.0f), ObjectAnimator.ofFloat(this.Z0, (Property<f02, Float>) property2, 1.0f));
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
            bq0 bq0Var = this.m0;
            if (bq0Var != null) {
                animatorSet3.playTogether(ObjectAnimator.ofFloat(bq0Var, (Property<bq0, Float>) property4, f4), ObjectAnimator.ofFloat(this.m0, (Property<bq0, Float>) property3, f4), ObjectAnimator.ofFloat(this.m0, (Property<bq0, Float>) property2, f4));
            }
            AnimatorSet animatorSet4 = new AnimatorSet();
            animatorSet4.playTogether(ObjectAnimator.ofFloat(this.F0, (Property<vy1, Float>) property2, k0() ? 1.0f : 0.0f), ObjectAnimator.ofFloat(this.f1, (Property<tx1, Float>) property2, 1.0f));
            if (!k0()) {
                animatorSet4.playTogether(ObjectAnimator.ofFloat(this.F0, this.R4, ol.M(20.0f)));
            }
            if (z7) {
                animatorSet4.playTogether(ObjectAnimator.ofFloat(this.i1, (Property<fb9, Float>) property2, 0.0f));
                animatorSet4.playTogether(ObjectAnimator.ofFloat(this.h1, (Property<n79, Float>) property2, 0.0f));
                animatorSet4.playTogether(ObjectAnimator.ofFloat(this.h1, (Property<n79, Float>) property3, 0.0f));
                animatorSet4.playTogether(ObjectAnimator.ofFloat(this.h1, (Property<n79, Float>) property4, 0.0f));
                animatorSet4.playTogether(ObjectAnimator.ofFloat(this.g1, (Property<smc, Float>) property2, 0.0f));
            }
            if (this.y2 != null) {
                animatorSet4.playTogether(n(ol.M(30.0f)), ObjectAnimator.ofFloat(this.y2, (Property<ey1, Float>) property2, 0.0f));
            }
            kub kubVar = this.e2;
            if (kubVar != null) {
                animatorSet4.playTogether(ObjectAnimator.ofFloat(kubVar, this.Q4, ol.M(30.0f)), ObjectAnimator.ofFloat(this.e2, this.O4, 0.0f));
                ViewPropertyAnimator viewPropertyAnimator = this.f2;
                if (viewPropertyAnimator != null) {
                    viewPropertyAnimator.cancel();
                    this.f2 = null;
                }
                xx1 xx1Var = this.g2;
                this.k2 = 0.0f;
                animatorSet4.playTogether(ObjectAnimator.ofFloat(xx1Var, (Property<xx1, Float>) property2, 0.0f), ObjectAnimator.ofFloat(this.g2, (Property<xx1, Float>) property3, 0.5f), ObjectAnimator.ofFloat(this.g2, (Property<xx1, Float>) property4, 0.5f));
            }
            w02 w02Var = this.K7;
            if (w02Var != null) {
                w02Var.e(0, false, true);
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
                    ue4.f(e2);
                }
            }
            ol.L3(this.D3);
            this.b4 = false;
            if (!this.l3) {
                this.n7 = i;
                return;
            }
            h02 h02Var3 = h02Var;
            this.S.b().N4(this.F3, getThreadMessageId());
            this.l3 = false;
            oz1 oz1Var2 = this.V0;
            if (oz1Var2 != null) {
                oz1Var2.setEnabled(true);
            }
            AnimatorSet animatorSet5 = this.i3;
            if (animatorSet5 != null) {
                z2 = animatorSet5.isRunning();
                by1 by1Var = this.c1;
                if (by1Var != null) {
                    by1Var.setScaleX(1.0f);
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
            vy1 vy1Var = this.F0;
            if (vy1Var != null) {
                vy1Var.setVisibility(0);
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
                        fb9 fb9Var = this.i1;
                        if (fb9Var != null) {
                            fb9Var.setVisibility(8);
                        }
                        tx1 tx1Var = this.f1;
                        if (tx1Var != null) {
                            tx1Var.setAlpha(1.0f);
                            this.f1.setVisibility(0);
                        }
                        n79 n79Var = this.h1;
                        if (n79Var != null) {
                            n79Var.setProgress(0.0f);
                            this.h1.i();
                        }
                        f3 = 1.0f;
                    } else {
                        smc smcVar = this.g1;
                        if (smcVar != null) {
                            smcVar.setVisibility(8);
                            Y0();
                        }
                        tx1 tx1Var2 = this.f1;
                        if (tx1Var2 != null) {
                            tx1Var2.setVisibility(0);
                            f3 = 1.0f;
                            this.f1.setAlpha(1.0f);
                        } else {
                            f3 = 1.0f;
                        }
                        fb9 fb9Var2 = this.i1;
                        if (fb9Var2 != null) {
                            fb9Var2.setVisibility(0);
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
                    n79 n79Var2 = this.h1;
                    if (n79Var2 != null) {
                        n79Var2.setAlpha(0.0f);
                        this.h1.setScaleX(0.0f);
                        this.h1.setScaleY(0.0f);
                        this.h1.setProgress(0.0f);
                        this.h1.i();
                    }
                    if (this.d1 || this.k6) {
                        c7 = 7;
                        this.g1.setVisibility(0);
                        viewGroup = null;
                        layoutParams = null;
                    } else {
                        viewGroup = (ViewGroup) this.f1.getParent();
                        layoutParams = this.f1.getLayoutParams();
                        viewGroup.removeView(this.f1);
                        c7 = 7;
                        FrameLayout.LayoutParams layoutParams2 = new FrameLayout.LayoutParams(viewGroup.getMeasuredWidth() - (this.O2 == null ? z00.d(44.0f, this.K0.l(), 0) : 0), ol.M(44.0f));
                        layoutParams2.gravity = 80;
                        layoutParams2.leftMargin = ol.M(7.0f);
                        layoutParams2.rightMargin = ol.M(7.0f);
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
                        ObjectAnimator ofFloat2 = ObjectAnimator.ofFloat(this.a2, (Property<b02, Float>) property4, 0.0f);
                        ObjectAnimator ofFloat3 = ObjectAnimator.ofFloat(this.a2, (Property<b02, Float>) property3, 0.0f);
                        ObjectAnimator ofFloat4 = ObjectAnimator.ofFloat(this.Z0, (Property<f02, Float>) property2, 0.0f);
                        ObjectAnimator ofFloat5 = ObjectAnimator.ofFloat(this.Z0, (Property<f02, Float>) property, -ol.M(20.0f));
                        ObjectAnimator ofFloat6 = ObjectAnimator.ofFloat(this.Z1, (Property<SlideTextView, Float>) property2, 0.0f);
                        ObjectAnimator ofFloat7 = ObjectAnimator.ofFloat(this.h1, (Property<n79, Float>) property2, 1.0f);
                        ObjectAnimator ofFloat8 = ObjectAnimator.ofFloat(this.h1, (Property<n79, Float>) property4, 1.0f);
                        ObjectAnimator ofFloat9 = ObjectAnimator.ofFloat(this.h1, (Property<n79, Float>) property3, 1.0f);
                        ObjectAnimator ofFloat10 = ObjectAnimator.ofFloat(this.R0, this.N4, 0.0f);
                        ObjectAnimator ofFloat11 = ObjectAnimator.ofFloat(this.R0, this.P4, 0.0f);
                        ObjectAnimator ofFloat12 = ObjectAnimator.ofFloat(this.F0, (Property<vy1, Float>) property2, 0.0f);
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
                        n79 n79Var3 = this.h1;
                        if (n79Var3 != null) {
                            n79Var3.setAlpha(0.0f);
                            this.h1.setScaleX(0.0f);
                            this.h1.setScaleY(0.0f);
                        }
                        if (this.c1 != null) {
                            i8 = 1;
                            animatorSet8.playTogether(ObjectAnimator.ofFloat(this.a1, (Property<a, Float>) property2, 1.0f), ObjectAnimator.ofFloat(this.a1, (Property<a, Float>) property3, 1.0f), ObjectAnimator.ofFloat(this.a1, (Property<a, Float>) property4, 1.0f));
                            by1 by1Var2 = this.c1;
                            if (this.d1) {
                                h02Var3 = h02Var2;
                            }
                            by1Var2.j(h02Var3, true);
                        } else {
                            i8 = 1;
                        }
                        bq0 bq0Var2 = this.m0;
                        if (bq0Var2 != null) {
                            float[] fArr = new float[i8];
                            fArr[0] = 0.0f;
                            ObjectAnimator ofFloat13 = ObjectAnimator.ofFloat(bq0Var2, (Property<bq0, Float>) property2, fArr);
                            bq0 bq0Var3 = this.m0;
                            float[] fArr2 = new float[i8];
                            fArr2[0] = 0.0f;
                            ObjectAnimator ofFloat14 = ObjectAnimator.ofFloat(bq0Var3, (Property<bq0, Float>) property3, fArr2);
                            bq0 bq0Var4 = this.m0;
                            float[] fArr3 = new float[i8];
                            fArr3[0] = 0.0f;
                            ObjectAnimator ofFloat15 = ObjectAnimator.ofFloat(bq0Var4, (Property<bq0, Float>) property4, fArr3);
                            Animator[] animatorArr2 = new Animator[3];
                            animatorArr2[0] = ofFloat13;
                            animatorArr2[i8] = ofFloat14;
                            animatorArr2[2] = ofFloat15;
                            animatorSet8.playTogether(animatorArr2);
                        }
                        animatorSet8.addListener(new rx1(this, (byte) 11));
                        boolean z8 = this.J1 && !this.d1;
                        animatorSet8.setDuration(z8 ? 120L : 150L);
                        animatorSet8.setStartDelay(z8 ? 0L : 150L);
                        if (this.d1) {
                            this.g1.setAlpha(0.0f);
                            c8 = 1;
                            c9 = 0;
                            animatorSet7.playTogether(ObjectAnimator.ofFloat(this.g1, (Property<smc, Float>) property2, 1.0f));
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
                                float interpolation = j63.j.getInterpolation(Math.max(0.0f, ((f5 - 0.38f) - 0.25f) / 0.37f));
                                fb9 fb9Var3 = this.i1;
                                if (this.J1) {
                                    interpolation = 1.0f;
                                }
                                fb9Var3.setAlpha(interpolation);
                                this.i1.invalidate();
                            }
                        }
                        this.a2.setScaleY(0.0f);
                        this.a2.setScaleX(0.0f);
                        this.Z0.setAlpha(0.0f);
                        this.Z0.setTranslationX(-ol.M(20.0f));
                        this.Z1.setAlpha(0.0f);
                        this.h1.setAlpha(1.0f);
                        this.h1.setScaleY(1.0f);
                        this.h1.setScaleX(1.0f);
                        this.N4.set(this.R0, valueOf);
                        this.P4.set(this.R0, valueOf);
                        this.F0.setAlpha(0.0f);
                        by1 by1Var3 = this.c1;
                        if (by1Var3 != null) {
                            if (this.d1) {
                                h02Var3 = h02Var2;
                            }
                            by1Var3.j(h02Var3, z);
                            this.a1.setAlpha(1.0f);
                            this.a1.setScaleX(1.0f);
                            this.a1.setScaleY(1.0f);
                        }
                        bq0 bq0Var5 = this.m0;
                        if (bq0Var5 != null) {
                            bq0Var5.setAlpha(0.0f);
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
                    by1 by1Var4 = this.c1;
                    if (by1Var4 != null) {
                        by1Var4.setVisibility(0);
                    }
                    this.Z2 = true;
                    Y0();
                    ValueAnimator e0 = e0();
                    if (e0 != null) {
                        ol.e3(new hx1(this, (byte) 20), 80L);
                    }
                    AnimatorSet animatorSet10 = new AnimatorSet();
                    if (e0 == null) {
                        c3 = 0;
                        valueAnimator = e0;
                        i4 = 1;
                        animatorSet10.playTogether(ObjectAnimator.ofFloat(this.R0, this.N4, 1.0f), ObjectAnimator.ofFloat(this.R0, this.P4, this.B0 ? 0.5f : 1.0f), ObjectAnimator.ofFloat(this.a2, (Property<b02, Float>) property4, 0.0f), ObjectAnimator.ofFloat(this.a2, (Property<b02, Float>) property3, 0.0f));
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
                        ofFloat16.setInterpolator(j63.g);
                        AnimatorSet animatorSet11 = this.i3;
                        Animator[] animatorArr4 = new Animator[i9];
                        animatorArr4[c3] = ofFloat16;
                        animatorSet11.playTogether(animatorArr4);
                        this.D2.f();
                    }
                    bq0 bq0Var6 = this.m0;
                    if (bq0Var6 != null) {
                        float[] fArr5 = new float[i9];
                        fArr5[c3] = 1.0f;
                        ObjectAnimator ofFloat17 = ObjectAnimator.ofFloat(bq0Var6, (Property<bq0, Float>) property4, fArr5);
                        bq0 bq0Var7 = this.m0;
                        float[] fArr6 = new float[i9];
                        fArr6[c3] = 1.0f;
                        ObjectAnimator ofFloat18 = ObjectAnimator.ofFloat(bq0Var7, (Property<bq0, Float>) property3, fArr6);
                        bq0 bq0Var8 = this.m0;
                        float[] fArr7 = new float[i9];
                        fArr7[c3] = 1.0f;
                        ObjectAnimator ofFloat19 = ObjectAnimator.ofFloat(bq0Var8, (Property<bq0, Float>) property2, fArr7);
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
                        f02 f02Var3 = this.Z0;
                        float[] fArr9 = new float[i9];
                        fArr9[c3] = 0.0f;
                        ObjectAnimator ofFloat21 = ObjectAnimator.ofFloat(f02Var3, (Property<f02, Float>) property2, fArr9);
                        f02 f02Var4 = this.Z0;
                        float[] fArr10 = new float[i9];
                        fArr10[c3] = -ol.M(20.0f);
                        ObjectAnimator ofFloat22 = ObjectAnimator.ofFloat(f02Var4, (Property<f02, Float>) property, fArr10);
                        SlideTextView slideTextView6 = this.Z1;
                        float[] fArr11 = new float[i9];
                        fArr11[c3] = 0.0f;
                        ObjectAnimator ofFloat23 = ObjectAnimator.ofFloat(slideTextView6, (Property<SlideTextView, Float>) property2, fArr11);
                        SlideTextView slideTextView7 = this.Z1;
                        float[] fArr12 = new float[1];
                        fArr12[c3] = -ol.M(20.0f);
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
                        xx1 xx1Var2 = this.g2;
                        if (xx1Var2 != null && xx1Var2.getVisibility() == 0) {
                            this.g2.setScaleX(0.5f);
                            this.g2.setScaleY(0.5f);
                        }
                        xx1 xx1Var3 = this.m2;
                        if (xx1Var3 != null && xx1Var3.getVisibility() == 0) {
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
                            animatorSet10.playTogether(ObjectAnimator.ofFloat(this.e2, this.O4, (N2() || this.Y6) ? 0.0f : 1.0f), ObjectAnimator.ofFloat(this.e2, this.Q4, 0.0f));
                            animatorSet10.playTogether(y());
                            xx1 xx1Var4 = this.g2;
                            this.k2 = 1.0f;
                            r382 = true;
                            animatorSet10.playTogether(ObjectAnimator.ofFloat(xx1Var4, (Property<xx1, Float>) property2, 1.0f), ObjectAnimator.ofFloat(this.g2, (Property<xx1, Float>) property3, 1.0f), ObjectAnimator.ofFloat(this.g2, (Property<xx1, Float>) property4, 1.0f));
                        } else {
                            z5 = false;
                            r382 = true;
                        }
                        w02 w02Var2 = this.K7;
                        boolean z9 = z5;
                        int i10 = r382;
                        if (w02Var2 != null) {
                            w02Var2.e(z9 ? 1 : 0, z9, i10);
                        }
                        xx1 xx1Var5 = this.m2;
                        if (xx1Var5 != null) {
                            float[] fArr13 = new float[i10];
                            fArr13[z9 ? 1 : 0] = 1.0f;
                            ObjectAnimator ofFloat25 = ObjectAnimator.ofFloat(xx1Var5, (Property<xx1, Float>) property3, fArr13);
                            xx1 xx1Var6 = this.m2;
                            float[] fArr14 = new float[i10];
                            fArr14[z9 ? 1 : 0] = 1.0f;
                            ObjectAnimator ofFloat26 = ObjectAnimator.ofFloat(xx1Var6, (Property<xx1, Float>) property4, fArr14);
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
                            by1 by1Var5 = this.c1;
                            if (this.d1) {
                                h02Var3 = h02Var2;
                            }
                            by1Var5.j(h02Var3, i10);
                        }
                        ey1 ey1Var = this.y2;
                        if (ey1Var != null) {
                            float[] fArr18 = new float[i10];
                            fArr18[0] = this.Y6 ? 0.0f : 1.0f;
                            ObjectAnimator ofFloat30 = ObjectAnimator.ofFloat(ey1Var, (Property<ey1, Float>) property2, fArr18);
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
                            animatorSet13.playTogether(ObjectAnimator.ofFloat(this.e2, this.Q4, 0.0f), ObjectAnimator.ofFloat(this.e2, this.O4, (N2() || this.Y6) ? 0.0f : 1.0f));
                            animatorSet13.playTogether(y());
                            xx1 xx1Var7 = this.g2;
                            this.k2 = 1.0f;
                            z4 = false;
                            animatorSet13.playTogether(ObjectAnimator.ofFloat(xx1Var7, (Property<xx1, Float>) property2, 1.0f), ObjectAnimator.ofFloat(this.g2, (Property<xx1, Float>) property3, 1.0f), ObjectAnimator.ofFloat(this.g2, (Property<xx1, Float>) property4, 1.0f));
                        } else {
                            z4 = false;
                            r38 = true;
                        }
                        w02 w02Var3 = this.K7;
                        boolean z10 = z4;
                        int i11 = r38;
                        if (w02Var3 != null) {
                            w02Var3.e(z10 ? 1 : 0, z10, i11);
                        }
                        ey1 ey1Var2 = this.y2;
                        if (ey1Var2 != null) {
                            float[] fArr19 = new float[i11];
                            fArr19[z10 ? 1 : 0] = this.Y6 ? 0.0f : 1.0f;
                            ObjectAnimator ofFloat31 = ObjectAnimator.ofFloat(ey1Var2, (Property<ey1, Float>) property2, fArr19);
                            ValueAnimator n2 = n(0.0f);
                            Animator[] animatorArr13 = new Animator[2];
                            animatorArr13[z10 ? 1 : 0] = ofFloat31;
                            animatorArr13[i11] = n2;
                            animatorSet13.playTogether(animatorArr13);
                        }
                        animatorSet13.setDuration(150L);
                        animatorSet13.setStartDelay(110L);
                        animatorSet13.addListener(new rx1(this, (byte) 12));
                        AnimatorSet animatorSet14 = this.i3;
                        Animator[] animatorArr14 = new Animator[i11];
                        animatorArr14[0] = animatorSet13;
                        animatorSet14.playTogether(animatorArr14);
                    }
                    animatorSet10.setDuration(150L);
                    animatorSet10.setStartDelay(this.D1 ? 0L : 700L);
                    animatorSet12.setDuration(this.D1 ? 110L : valueAnimator != null ? 140L : 200L);
                    animatorSet12.setStartDelay((this.D1 || valueAnimator != null) ? 0L : 200L);
                    if (valueAnimator == null || (f02Var2 = this.Z0) == null) {
                        i5 = 1;
                        c4 = 0;
                    } else {
                        f02Var2.animate().cancel();
                        this.Z0.setPivotX(0.0f);
                        this.Z0.setPivotY(r4.getHeight() / 2.0f);
                        AnimatorSet animatorSet15 = new AnimatorSet();
                        i5 = 1;
                        c4 = 0;
                        ObjectAnimator ofFloat32 = ObjectAnimator.ofFloat(this.Z0, (Property<f02, Float>) property2, 0.0f);
                        f02 f02Var5 = this.Z0;
                        animatorSet15.playTogether(ofFloat32, ObjectAnimator.ofFloat(f02Var5, (Property<f02, Float>) property, f02Var5.getTranslationX() - ol.M(6.0f)), ObjectAnimator.ofFloat(this.Z0, (Property<f02, Float>) property3, 0.94f), ObjectAnimator.ofFloat(this.Z0, (Property<f02, Float>) property4, 0.94f));
                        animatorSet15.setDuration(140L);
                        animatorSet15.setInterpolator(j63.g);
                        this.i3.playTogether(animatorSet15);
                    }
                    this.H = 0.0f;
                    B2();
                    vy1 vy1Var2 = this.F0;
                    float[] fArr20 = new float[i5];
                    fArr20[c4] = 1.0f;
                    ObjectAnimator ofFloat33 = ObjectAnimator.ofFloat(vy1Var2, (Property<vy1, Float>) property2, fArr20);
                    ofFloat33.setStartDelay(this.D1 ? 110L : this.s == 1.0f ? 300L : 700L);
                    ofFloat33.setDuration(200L);
                    if (valueAnimator != null) {
                        ofFloat33.setStartDelay((long) Math.max(300.0f, this.U5 - 120.0f));
                        ofFloat33.setDuration(320L);
                        ofFloat33.setInterpolator(j63.g);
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
                        duration2.setInterpolator(j63.j);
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
                    b02 b02Var3 = this.a2;
                    if (b02Var3 != null) {
                        if (this.D1) {
                            b02Var3.setScaleX(0.0f);
                            this.a2.setScaleY(0.0f);
                        } else if (valueAnimator == null) {
                            b02Var3.b();
                        }
                    }
                } else {
                    by1 by1Var6 = this.c1;
                    if (by1Var6 != null) {
                        by1Var6.setVisibility(0);
                    }
                    AnimatorSet animatorSet18 = new AnimatorSet();
                    animatorSet18.playTogether(ObjectAnimator.ofFloat(this.R0, this.N4, 1.0f), ObjectAnimator.ofFloat(this.R0, this.P4, this.B0 ? 0.5f : 1.0f), ObjectAnimator.ofFloat(this.a2, (Property<b02, Float>) property4, 0.0f), ObjectAnimator.ofFloat(this.a2, (Property<b02, Float>) property3, 0.0f), ObjectAnimator.ofFloat(this.a1, (Property<a, Float>) property2, 1.0f));
                    l lVar6 = this.D2;
                    if (lVar6 != null) {
                        animatorSet18.playTogether(ObjectAnimator.ofFloat(lVar6, (Property<l, Float>) property2, 0.0f));
                        this.D2.f();
                    }
                    bq0 bq0Var9 = this.m0;
                    if (bq0Var9 != null) {
                        f2 = 1.0f;
                        animatorSet18.playTogether(ObjectAnimator.ofFloat(bq0Var9, (Property<bq0, Float>) property4, 1.0f), ObjectAnimator.ofFloat(this.m0, (Property<bq0, Float>) property3, 1.0f), ObjectAnimator.ofFloat(this.m0, (Property<bq0, Float>) property2, 1.0f));
                    } else {
                        f2 = 1.0f;
                    }
                    by1 by1Var7 = this.c1;
                    if (by1Var7 != null) {
                        by1Var7.setScaleX(f2);
                        this.c1.setScaleY(f2);
                        animatorSet18.playTogether(ObjectAnimator.ofFloat(this.a1, (Property<a, Float>) property2, f2));
                        by1 by1Var8 = this.c1;
                        if (this.d1) {
                            h02Var3 = h02Var2;
                        }
                        by1Var8.j(h02Var3, true);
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
                        animatorSet18.playTogether(ObjectAnimator.ofFloat(this.e2, this.O4, (N2() || this.Y6) ? 0.0f : 1.0f), ObjectAnimator.ofFloat(this.e2, this.Q4, 0.0f));
                        animatorSet18.playTogether(y());
                        xx1 xx1Var8 = this.g2;
                        this.k2 = 1.0f;
                        animatorSet18.playTogether(ObjectAnimator.ofFloat(xx1Var8, (Property<xx1, Float>) property2, 1.0f), ObjectAnimator.ofFloat(this.g2, (Property<xx1, Float>) property3, 1.0f), ObjectAnimator.ofFloat(this.g2, (Property<xx1, Float>) property4, 1.0f));
                    } else {
                        r9 = 0;
                        i7 = 1;
                    }
                    ?? r4 = this.K7;
                    if (r4 != 0) {
                        r4.e(r9, r9, i7);
                    }
                    ey1 ey1Var3 = this.y2;
                    if (ey1Var3 != null) {
                        float[] fArr24 = new float[i7];
                        fArr24[r9] = this.Y6 ? 0.0f : 1.0f;
                        ObjectAnimator ofFloat35 = ObjectAnimator.ofFloat(ey1Var3, (Property<ey1, Float>) property2, fArr24);
                        ValueAnimator n3 = n(0.0f);
                        Animator[] animatorArr17 = new Animator[2];
                        animatorArr17[r9] = ofFloat35;
                        animatorArr17[i7] = n3;
                        animatorSet18.playTogether(animatorArr17);
                    }
                    animatorSet18.setDuration(150L);
                    animatorSet18.setStartDelay(200L);
                    AnimatorSet animatorSet19 = new AnimatorSet();
                    f02 f02Var6 = this.Z0;
                    float[] fArr25 = new float[i7];
                    fArr25[r9] = 0.0f;
                    ObjectAnimator ofFloat36 = ObjectAnimator.ofFloat(f02Var6, (Property<f02, Float>) property2, fArr25);
                    f02 f02Var7 = this.Z0;
                    float[] fArr26 = new float[i7];
                    fArr26[r9] = ol.M(40.0f);
                    ObjectAnimator ofFloat37 = ObjectAnimator.ofFloat(f02Var7, (Property<f02, Float>) property, fArr26);
                    SlideTextView slideTextView8 = this.Z1;
                    float[] fArr27 = new float[i7];
                    fArr27[r9] = 0.0f;
                    ObjectAnimator ofFloat38 = ObjectAnimator.ofFloat(slideTextView8, (Property<SlideTextView, Float>) property2, fArr27);
                    SlideTextView slideTextView9 = this.Z1;
                    float[] fArr28 = new float[i7];
                    fArr28[r9] = ol.M(40.0f);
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
                    ObjectAnimator ofFloat41 = ObjectAnimator.ofFloat(this.F0, (Property<vy1, Float>) property2, 1.0f);
                    ofFloat41.setStartDelay(this.s == 1.0f ? 150L : 450L);
                    ofFloat41.setDuration(200L);
                    this.i3.playTogether(animatorSet18, animatorSet19, ofFloat41, ofFloat40);
                }
                this.i3.addListener(new j(this, i));
                this.i3.start();
                f02Var = this.Z0;
                if (f02Var != null) {
                    f02Var.b();
                }
            }
            float f6 = 0.5f;
            by1 by1Var9 = this.c1;
            if (by1Var9 != null) {
                by1Var9.setVisibility(0);
            }
            AnimatorSet animatorSet20 = this.i3;
            ObjectAnimator ofFloat42 = ObjectAnimator.ofFloat(this.R0, this.N4, 1.0f);
            vx1 vx1Var = this.R0;
            sx1 sx1Var = this.P4;
            if (!this.B0) {
                f6 = 1.0f;
            }
            ObjectAnimator ofFloat43 = ObjectAnimator.ofFloat(vx1Var, sx1Var, f6);
            ObjectAnimator ofFloat44 = ObjectAnimator.ofFloat(this.a2, (Property<b02, Float>) property4, 0.0f);
            ObjectAnimator ofFloat45 = ObjectAnimator.ofFloat(this.a2, (Property<b02, Float>) property3, 0.0f);
            ObjectAnimator ofFloat46 = ObjectAnimator.ofFloat(this.C2, this.j4, 0.0f);
            ObjectAnimator ofFloat47 = ObjectAnimator.ofFloat(this.C2, this.k4, 0.0f);
            ObjectAnimator ofFloat48 = ObjectAnimator.ofFloat(this.a1, (Property<a, Float>) property2, 1.0f);
            ObjectAnimator ofFloat49 = ObjectAnimator.ofFloat(this.Z0, (Property<f02, Float>) property2, 0.0f);
            ObjectAnimator ofFloat50 = ObjectAnimator.ofFloat(this.a1, (Property<a, Float>) property2, 1.0f);
            ObjectAnimator ofFloat51 = ObjectAnimator.ofFloat(this.F0, (Property<vy1, Float>) property2, 1.0f);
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
            bq0 bq0Var10 = this.m0;
            if (bq0Var10 != null) {
                AnimatorSet animatorSet21 = this.i3;
                float[] fArr30 = new float[i2];
                f = 1.0f;
                fArr30[c2] = 1.0f;
                ObjectAnimator ofFloat54 = ObjectAnimator.ofFloat(bq0Var10, (Property<bq0, Float>) property4, fArr30);
                bq0 bq0Var11 = this.m0;
                float[] fArr31 = new float[i2];
                fArr31[c2] = 1.0f;
                ObjectAnimator ofFloat55 = ObjectAnimator.ofFloat(bq0Var11, (Property<bq0, Float>) property3, fArr31);
                bq0 bq0Var12 = this.m0;
                float[] fArr32 = new float[i2];
                fArr32[c2] = 1.0f;
                ObjectAnimator ofFloat56 = ObjectAnimator.ofFloat(bq0Var12, (Property<bq0, Float>) property2, fArr32);
                Animator[] animatorArr20 = new Animator[3];
                animatorArr20[c2] = ofFloat54;
                animatorArr20[i2] = ofFloat55;
                animatorArr20[2] = ofFloat56;
                animatorSet21.playTogether(animatorArr20);
            } else {
                f = 1.0f;
            }
            by1 by1Var10 = this.c1;
            if (by1Var10 != null) {
                by1Var10.setScaleX(f);
                this.c1.setScaleY(f);
                i3 = 1;
                this.i3.playTogether(ObjectAnimator.ofFloat(this.a1, (Property<a, Float>) property2, f));
                this.c1.j(this.d1 ? h02Var2 : h02Var3, true);
            } else {
                i3 = 1;
            }
            if (this.y2 != null) {
                AnimatorSet animatorSet22 = this.i3;
                ValueAnimator n4 = n(0.0f);
                ey1 ey1Var4 = this.y2;
                float[] fArr33 = new float[i3];
                fArr33[0] = 1.0f;
                ObjectAnimator ofFloat57 = ObjectAnimator.ofFloat(ey1Var4, (Property<ey1, Float>) property2, fArr33);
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
                this.i3.playTogether(ObjectAnimator.ofFloat(this.e2, this.Q4, 0.0f), ObjectAnimator.ofFloat(this.e2, this.O4, N2() ? 0.0f : 1.0f));
                this.i3.playTogether(y());
                AnimatorSet animatorSet23 = this.i3;
                xx1 xx1Var9 = this.g2;
                this.k2 = 1.0f;
                animatorSet23.playTogether(ObjectAnimator.ofFloat(xx1Var9, (Property<xx1, Float>) property2, 1.0f), ObjectAnimator.ofFloat(this.g2, (Property<xx1, Float>) property3, 1.0f), ObjectAnimator.ofFloat(this.g2, (Property<xx1, Float>) property4, 1.0f));
            } else {
                r7 = 0;
                z3 = true;
            }
            ?? r0 = this.K7;
            if (r0 != 0) {
                r0.e(r7, r7, z3);
            }
            this.Z2 = z3;
            Y0();
            this.i3.setDuration(150L);
            this.i3.addListener(new j(this, i));
            this.i3.start();
            f02Var = this.Z0;
            if (f02Var != null) {
            }
        }
        this.O3.a();
        H2(true);
        this.n7 = i;
        t0();
        if (this.l1) {
            z2(this.m7);
        }
    }

    public final boolean E() {
        vy1 vy1Var;
        Editable text;
        bw1 bw1Var = this.E3;
        if (bw1Var == null || bw1Var.y() || this.l6) {
            return false;
        }
        cp3 cp3Var = this.j1;
        if (cp3Var == null || !cp3Var.q()) {
            return this.s2 ? this.t2 != null : (this.Q3 != null || (vy1Var = this.F0) == null || (text = vy1Var.getText()) == null || TextUtils.isEmpty(text.toString().trim())) ? false : true;
        }
        return false;
    }

    public final vtc E0() {
        vtc vtcVar = this.r1;
        if (vtcVar != null) {
            return vtcVar;
        }
        vtc vtcVar2 = new vtc(getContext(), new c(this));
        this.r1 = vtcVar2;
        return vtcVar2;
    }

    /* JADX WARN: Code restructure failed: missing block: B:35:0x006e, code lost:
    
        if (r7 == false) goto L37;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public boolean E1() {
        lc b;
        cp3 cp3Var = this.j1;
        byte b2 = 0;
        if (cp3Var != null && cp3Var.r == 4) {
            return false;
        }
        boolean z = this.D6;
        bw1 bw1Var = this.E3;
        if (!z) {
            if (this.C6) {
                return true;
            }
            if (this.F0 != null && this.O2 == null && !this.s2 && !c() && ((bw1Var == null || !bw1Var.y()) && (b = mc.b(this.R, l())) != null)) {
                Editable text = this.F0.getText();
                String obj = text == null ? "" : text.toString();
                if (!TextUtils.isEmpty(obj.trim()) && !obj.trim().startsWith("/")) {
                    String str = this.Q6;
                    if (str != null) {
                        boolean equals = str.equals(obj);
                        this.Q6 = null;
                    }
                    q2();
                    this.C6 = true;
                    kc kcVar = this.z6;
                    if (kcVar != null) {
                        if (!kcVar.d) {
                            kcVar.d = true;
                            kcVar.d();
                        }
                        this.z6.e(true);
                    }
                    SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder(text);
                    int i = this.R;
                    byte b3 = 8;
                    gg2 gg2Var = new gg2(this, obj, b3);
                    TLRPC.TL_textWithEntities tL_textWithEntities = new TLRPC.TL_textWithEntities();
                    CharSequence[] charSequenceArr = {spannableStringBuilder};
                    tL_textWithEntities.entities = gw6.d0(i).Y(charSequenceArr, true, true);
                    CharSequence charSequence = charSequenceArr[0];
                    tL_textWithEntities.text = charSequence != null ? charSequence.toString() : "";
                    TLRPC.TL_messages_composeMessageWithAI tL_messages_composeMessageWithAI = new TLRPC.TL_messages_composeMessageWithAI();
                    tL_messages_composeMessageWithAI.text = tL_textWithEntities;
                    tL_messages_composeMessageWithAI.proofread = b.a;
                    tL_messages_composeMessageWithAI.emojify = b.b;
                    tL_messages_composeMessageWithAI.translate_to_lang = b.c;
                    TL_aicompose.InputAiComposeTone inputAiComposeTone = b.d;
                    if (!(inputAiComposeTone instanceof TL_aicompose.inputAiComposeToneSingleUse)) {
                        inputAiComposeTone = mc.d(inputAiComposeTone);
                    }
                    tL_messages_composeMessageWithAI.tone = inputAiComposeTone;
                    this.B6 = ConnectionsManager.getInstance(i).sendRequestTyped(tL_messages_composeMessageWithAI, new pc(b2), new c(gg2Var, b3));
                    return true;
                }
            }
        }
        boolean z2 = this.s2;
        rtb rtbVar = this.K4;
        if (z2 && !xgc.h(this.R).p()) {
            gm9.r0(rtbVar, getContext(), new hx1(this, (byte) 15), new hx1(this, (byte) 16));
            return true;
        }
        if (!c()) {
            return F1(true, 0, 0, 0L, true);
        }
        qj.I(this.D3, bw1Var.a(), new gy1(this, (byte) 3), rtbVar);
        return true;
    }

    public final void E2() {
        int J0 = J0(wtb.ag);
        int J02 = J0(wtb.Je);
        int J03 = J0(wtb.Vf);
        n79 n79Var = this.h1;
        if (n79Var != null) {
            n79Var.h(J0, "Cup Red");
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
        this.Y5 = false;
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
        H2(true);
    }

    /*  JADX ERROR: JadxRuntimeException in pass: IfRegionVisitor
        jadx.core.utils.exceptions.JadxRuntimeException: Can't remove SSA var: r11v37 org.telegram.ui.Components.ChatActivityEnterView, still in use, count: 2, list:
          (r11v37 org.telegram.ui.Components.ChatActivityEnterView) from 0x00ee: INVOKE 
          (r11v37 org.telegram.ui.Components.ChatActivityEnterView)
          (wrap:vw1:0x00ea: CONSTRUCTOR 
          (r37v0 'this' org.telegram.ui.Components.ChatActivityEnterView A[IMMUTABLE_TYPE, THIS])
          (r38v0 boolean)
          (r39v0 int)
          (r40v0 int)
          (r41v0 long)
         A[MD:(org.telegram.ui.Components.ChatActivityEnterView, boolean, int, int, long):void (m), WRAPPED] (LINE:235) call: vw1.<init>(org.telegram.ui.Components.ChatActivityEnterView, boolean, int, int, long):void type: CONSTRUCTOR)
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
    /* JADX WARN: Type inference failed for: r3v9, types: [org.telegram.tgnet.TLRPC$WebPage, s87] */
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
        ip9 ip9Var = this.r2;
        if (ip9Var != null) {
            boolean z = this.s2;
            boolean z2 = this.t2 != null && this.O2 == null;
            this.s2 = z2;
            dy1 dy1Var = this.K0;
            ImageView imageView = this.S0;
            vx1 vx1Var = this.R0;
            if (z2) {
                ip9Var.setResourcesProvider(this.K4);
                this.r2.set(this.t2);
                this.r2.setVisibility(0);
                vy1 vy1Var = this.F0;
                if (vy1Var != null) {
                    vy1Var.setVisibility(8);
                }
                vx1Var.setVisibility(8);
                imageView.setVisibility(0);
                dy1Var.setLocked(!xgc.h(this.R).p());
            } else {
                ip9Var.setVisibility(8);
                vy1 vy1Var2 = this.F0;
                if (vy1Var2 != null) {
                    vy1Var2.setVisibility(0);
                }
                vx1Var.setVisibility(0);
                imageView.setVisibility(8);
                dy1Var.setLocked(false);
            }
            w2();
            if (z != this.s2) {
                Q(true);
            }
        }
    }

    public final ob2 G0() {
        for (ViewParent parent = getParent(); parent != null; parent = parent.getParent()) {
            if (parent instanceof ob2) {
                return (ob2) parent;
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
        oz1 oz1Var = this.V0;
        if (oz1Var != null) {
            oz1Var.I(true, z, z2, true);
        }
        O1(false, !this.Y2);
    }

    public final void G2(boolean z) {
        boolean z2;
        TLRPC.TL_chatAdminRights tL_chatAdminRights;
        boolean y = uh3.y(this.F3);
        ImageView imageView = this.x2;
        if (y) {
            TLRPC.Chat M0 = yg7.s1(this.S.a).M0(Long.valueOf(-this.F3));
            this.V2 = yg7.s1(this.R).X3.getBoolean("silent_" + this.F3, false);
            z2 = ne2.T(M0) && (M0.creator || ((tL_chatAdminRights = M0.admin_rights) != null && tL_chatAdminRights.post_messages)) && !M0.megagroup;
            this.W2 = z2;
            if (imageView != null) {
                b63 b63Var = this.f0;
                if (b63Var == null) {
                    b63Var = new b63(getContext(), R.drawable.input_notify_on, wtb.Nl);
                    this.f0 = b63Var;
                }
                b63Var.a(this.V2, false);
                imageView.setImageDrawable(this.f0);
            } else {
                z2 = false;
            }
            kub kubVar = this.e2;
            if (kubVar != null) {
                z2(kubVar.getVisibility() == 0 ? 1 : 0);
            }
        } else {
            z2 = false;
        }
        boolean z3 = (this.O3 == null || c() || !this.O3.b0()) ? false : true;
        boolean z4 = (!z3 || this.A2 || this.u3) ? false : true;
        if (z4) {
            h0();
        }
        ey1 ey1Var = this.y2;
        if (ey1Var != null) {
            if ((ey1Var.getTag() != null && z4) || (this.y2.getTag() == null && !z4)) {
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
            ey1 ey1Var2 = this.y2;
            if (ey1Var2 != null) {
                if (z4) {
                    ey1Var2.setVisibility(0);
                }
                this.y2.setPivotX(ol.M(24.0f));
                AnimatorSet animatorSet2 = new AnimatorSet();
                this.B2 = animatorSet2;
                animatorSet2.playTogether(ObjectAnimator.ofFloat(this.y2, (Property<ey1, Float>) View.ALPHA, z4 ? 1.0f : 0.0f), ObjectAnimator.ofFloat(this.y2, (Property<ey1, Float>) View.SCALE_X, z4 ? 1.0f : 0.1f), ObjectAnimator.ofFloat(this.y2, (Property<ey1, Float>) View.SCALE_Y, z4 ? 1.0f : 0.1f));
                this.B2.setDuration(180L);
                this.B2.addListener(new qx1(this, z4, (byte) 4));
                this.B2.start();
                return;
            }
            return;
        }
        ey1 ey1Var3 = this.y2;
        if (ey1Var3 == null) {
            if (imageView != null) {
                imageView.setVisibility(z2 ? 0 : 8);
                return;
            }
            return;
        }
        ey1Var3.setVisibility(z4 ? 0 : 8);
        this.y2.setAlpha(z4 ? 1.0f : 0.0f);
        this.y2.setScaleX(z4 ? 1.0f : 0.1f);
        this.y2.setScaleY(z4 ? 1.0f : 0.1f);
        if (imageView != null) {
            imageView.setVisibility((!z2 || this.y2.getVisibility() == 0) ? 8 : 0);
        }
        this.y2.setTranslationX(0.0f);
    }

    public final void H() {
        if (this.T2 && this.d1) {
            this.O3.H1(5, 0, this.P ? Integer.MAX_VALUE : 0, this.p7, 0L, true);
            this.p7 = 0L;
            this.K0.setEffect(0L);
        } else {
            this.O3.z0(0);
            MediaController.y().E0(0, 0, false, false);
        }
        this.u3 = false;
        D2(2, true);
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
        ek5 ek5Var = this.M;
        if (ek5Var == null) {
            return;
        }
        ek5Var.u(sx3.o(ol.T2(of6.a0(null, null, 2131743403, lhc.k(this.E3.i(), true))), this.M.getTextPaint().getFontMetricsInt(), 20, new ow1(this, (byte) 10)));
        ek5 ek5Var2 = this.M;
        ek5Var2.h = ek5.a(ek5Var2.getText(), this.M.getTextPaint());
    }

    public void H2(boolean z) {
        I2(false, z);
    }

    public final void I() {
        xx1 xx1Var;
        bw1 bw1Var;
        if (this.M != null || (xx1Var = this.z2) == null || xx1Var.getRight() == 0 || (bw1Var = this.E3) == null || !nk0.d(bw1Var.t8)) {
            return;
        }
        if (yg7.s1(this.R).Y3.getBoolean(Calendar.getInstance().get(1) + "bdayhint_" + bw1Var.a(), true)) {
            yg7.s1(this.R).Y3.edit().putBoolean(Calendar.getInstance().get(1) + "bdayhint_" + bw1Var.a(), false).apply();
            ek5 ek5Var = new ek5(getContext(), 3);
            this.M = ek5Var;
            ek5Var.r(13.0f);
            setHintGlass(this.M);
            this.M.q(true);
            H1();
            this.M.setPadding(ol.M(12.0f), 0, ol.M(12.0f), 0);
            this.M.p(1.0f, -((getWidth() - ol.M(12.0f)) - ((this.z2.getMeasuredWidth() / 2.0f) + (this.z2.getX() + (this.e2.getX() + this.n2.getX())))));
            addView(this.M, sye.d(-1, 200.0f, 48, 0.0f, -192.0f, 0.0f, 0.0f));
            ek5 ek5Var2 = this.M;
            ek5Var2.r0 = new hx1(this, (byte) 24);
            ek5Var2.d = 8000L;
            ek5Var2.w();
        }
    }

    public final boolean I0(float[] fArr) {
        dy1 dy1Var = this.K0;
        if (dy1Var != null && dy1Var.p0) {
            int[] iArr = new int[2];
            dy1Var.getLocationInWindow(iArr);
            iArr[0] = iArr[0] - Math.round(dy1Var.getTranslationX());
            iArr[1] = iArr[1] - Math.round(dy1Var.getTranslationY());
            View rootView = dy1Var.getRootView();
            if (rootView == null || rootView.getWidth() <= 0 || ((iArr[0] + dy1Var.k0) - dy1Var.m0 <= rootView.getWidth() && iArr[0] + dy1Var.k0 + dy1Var.m0 >= 0.0f)) {
                fArr[0] = iArr[0] + dy1Var.k0;
                fArr[1] = iArr[1] + dy1Var.l0;
                fArr[2] = dy1Var.m0;
                fArr[3] = r4 + dy1Var.n0;
                fArr[4] = r0 + dy1Var.o0;
                return true;
            }
        }
        return false;
    }

    public final void I1(zl6 zl6Var, boolean z) {
        this.B7 = zl6Var;
        if (zl6Var.m() == 1 && ((TL_bots.BotInfo) zl6Var.n(0)).user_id == this.F3) {
            TL_bots.BotInfo botInfo = (TL_bots.BotInfo) zl6Var.n(0);
            TL_bots.BotMenuButton botMenuButton = botInfo.menu_button;
            if (botMenuButton instanceof TL_bots.TL_botMenuButton) {
                TL_bots.TL_botMenuButton tL_botMenuButton = (TL_bots.TL_botMenuButton) botMenuButton;
                this.j0 = tL_botMenuButton.text;
                this.k0 = tL_botMenuButton.url;
                this.V7 = 3;
            } else if (botInfo.commands.isEmpty()) {
                this.V7 = 1;
            } else {
                this.V7 = 2;
            }
        } else {
            this.V7 = 1;
        }
        aq0 aq0Var = this.o0;
        if (aq0Var != null) {
            aq0Var.E(zl6Var);
        }
        t2(z);
        N(z);
    }

    public final void I2(boolean z, boolean z2) {
        TLRPC.Chat chat;
        TLRPC.Peer peer;
        float f;
        float f2;
        float f3;
        vy1 vy1Var;
        oda odaVar;
        oda odaVar2;
        AnimatorSet animatorSet;
        tx1 tx1Var;
        if (this.O3 != null) {
            c0();
            if (this.U7) {
                peer = this.O3.k();
                chat = null;
            } else {
                TLRPC.Chat M0 = yg7.s1(this.R).M0(Long.valueOf(-this.F3));
                TLRPC.ChatFull N0 = yg7.s1(this.R).N0(-this.F3);
                TLRPC.Peer peer2 = N0 != null ? N0.default_send_as : null;
                chat = M0;
                peer = peer2;
            }
            if (peer == null && this.O3.x() != null && !this.O3.x().peers.isEmpty()) {
                peer = this.O3.x().peers.get(0).peer;
            }
            bw1 bw1Var = this.E3;
            boolean z3 = (z || peer == null || (this.O3.x() != null && this.O3.x().peers.size() <= 1) || T0() || X0() || (((animatorSet = this.i3) != null && animatorSet.isRunning() && !this.Y5) || (((tx1Var = this.f1) != null && tx1Var.getVisibility() == 0) || ((!this.U7 && ((ne2.V(chat) && !ne2.k(chat)) || ne2.p0(chat))) || (bw1Var != null && bw1Var.g4 == 9))))) ? false : true;
            if (z3) {
                i0();
            }
            if (peer != null) {
                long j = peer.channel_id;
                int i = this.R;
                if (j != 0) {
                    TLRPC.Chat M02 = yg7.s1(i).M0(Long.valueOf(peer.channel_id));
                    if (M02 != null && (odaVar2 = this.q0) != null) {
                        odaVar2.setAvatar(M02);
                        this.q0.setContentDescription(of6.a0(null, null, 2131754771, M02.title));
                    }
                } else {
                    TLRPC.User X1 = yg7.s1(i).X1(Long.valueOf(peer.user_id));
                    if (X1 != null && (odaVar = this.q0) != null) {
                        odaVar.setAvatar(X1);
                        this.q0.setContentDescription(of6.a0(null, null, 2131754771, ix2.m(0, X1.first_name, X1.last_name)));
                    }
                }
            }
            oda odaVar3 = this.q0;
            boolean z4 = odaVar3 != null && odaVar3.getVisibility() == 0;
            int M = ol.M(2.0f);
            float f4 = 1.0f;
            if (z3) {
                f = 0.0f;
            } else {
                f = 1.0f;
                f4 = 0.0f;
            }
            oda odaVar4 = this.q0;
            if (odaVar4 != null) {
                ViewGroup.MarginLayoutParams marginLayoutParams = (ViewGroup.MarginLayoutParams) odaVar4.getLayoutParams();
                oda odaVar5 = this.q0;
                if (z3) {
                    f3 = ((-odaVar5.getLayoutParams().width) - marginLayoutParams.leftMargin) - M;
                    f2 = 0.0f;
                } else {
                    f2 = ((-odaVar5.getLayoutParams().width) - marginLayoutParams.leftMargin) - M;
                    f3 = 0.0f;
                }
            } else {
                f2 = 0.0f;
                f3 = 0.0f;
            }
            if (z4 != z3) {
                oda odaVar6 = this.q0;
                ValueAnimator valueAnimator = odaVar6 == null ? null : (ValueAnimator) odaVar6.getTag();
                if (valueAnimator != null) {
                    valueAnimator.cancel();
                    this.q0.setTag(null);
                }
                vx1 vx1Var = this.R0;
                if (!z3 && this.q0 != null && k0() && this.u3 && (vy1Var = this.F0) != null && z2) {
                    float translationX = this.F0.getTranslationX() + vy1Var.getLeft();
                    float translationX2 = vx1Var.getTranslationX() + vx1Var.getLeft();
                    this.q0.setVisibility(8);
                    this.q0.setTranslationX(0.0f);
                    this.q0.setAlpha(0.0f);
                    vy1 vy1Var2 = this.F0;
                    vy1Var2.getViewTreeObserver().addOnPreDrawListener(new jz1(this, vy1Var2, translationX, translationX2));
                    return;
                }
                if ((this.U7 || (bw1Var != null && bw1Var.a7() == 0 && bw1Var.g6)) && z2) {
                    ValueAnimator duration = ValueAnimator.ofFloat(0.0f, 1.0f).setDuration(150L);
                    oda odaVar7 = this.q0;
                    if (odaVar7 != null) {
                        odaVar7.setTranslationX(f3);
                    }
                    this.H = f3;
                    B2();
                    float f5 = f2;
                    float f6 = f4;
                    float f7 = f3;
                    duration.addUpdateListener(new hm(this, f7, f5, f, f6, (byte) 2));
                    duration.addListener(new kz1(this, z3, f, f7, f6, f5));
                    duration.start();
                    oda odaVar8 = this.q0;
                    if (odaVar8 != null) {
                        odaVar8.setTag(duration);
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
                oda odaVar9 = this.q0;
                if (odaVar9 != null) {
                    odaVar9.setVisibility(z5 ? 0 : 8);
                    this.q0.setTranslationX(f9);
                }
                float f10 = z5 ? f9 : 0.0f;
                vx1Var.setTranslationX(f10);
                this.H = f10;
                B2();
                oda odaVar10 = this.q0;
                if (odaVar10 != null) {
                    odaVar10.setAlpha(f8);
                    this.q0.setTag(null);
                }
            }
        }
    }

    public final void J() {
        vy1 vy1Var = this.F0;
        boolean z = ((vy1Var != null && !TextUtils.isEmpty(vy1Var.getText())) || this.o3 || this.Z3 || U0()) ? false : true;
        if (z) {
            X();
        }
        bq0 bq0Var = this.m0;
        if (bq0Var != null) {
            boolean z2 = bq0Var.f;
            if (z2 != z) {
                bq0Var.f = z;
                bq0Var.requestLayout();
                bq0Var.invalidate();
            }
            if (z2 != this.m0.f) {
                vx1 vx1Var = this.R0;
                Float valueOf = Float.valueOf(vx1Var.getX());
                HashMap hashMap = this.C0;
                hashMap.put(vx1Var, valueOf);
                vy1 vy1Var2 = this.F0;
                if (vy1Var2 != null) {
                    hashMap.put(vy1Var2, Float.valueOf(vy1Var2.getX()));
                }
            }
        }
    }

    public final int J0(int i) {
        if (i == wtb.Uf) {
            i = wtb.Pe;
        }
        rtb rtbVar = this.K4;
        return rtbVar != null ? rtbVar.i(i) : wtb.w0(null, i, false);
    }

    public final void J1(int i, boolean z, boolean z2) {
        this.d3 = i;
        if (this.e3 == z) {
            return;
        }
        this.e3 = z;
        t2(z2);
    }

    public final void J2() {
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
            z2(this.m7);
        }
        if (this.U7) {
            Y();
            boolean v = v();
            int i = this.R;
            if (v) {
                int[] iArr = yg7.s1(i).U3;
                b = (iArr == null || iArr.length <= 2) ? 400 : iArr[2];
            } else {
                b = xj5.b(i, (int) starsPrice, 1);
            }
            if (this.d0 != b) {
                this.d0 = b;
                if (b > 0) {
                    int i2 = b - this.e0;
                    if (i2 <= (this.U7 ? 5 : 100)) {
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
                        this.c0.setTextColor(J0(i2 < 0 ? wtb.p7 : wtb.y6));
                        return;
                    }
                }
                NumberTextView numberTextView2 = this.c0;
                if (numberTextView2 != null) {
                    numberTextView2.animate().alpha(0.0f).scaleX(0.5f).scaleY(0.5f).setDuration(100L).setListener(new rx1(this, (byte) 3));
                }
            }
        }
    }

    public final void K() {
        bw1 bw1Var = this.E3;
        if (bw1Var == null) {
            return;
        }
        C2(bw1Var.e, bw1Var.t8);
    }

    public final boolean K0() {
        return this.V7 == 3;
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
    public final void K1(s87 s87Var, boolean z, boolean z2) {
        TLRPC.TL_replyKeyboardMarkup tL_replyKeyboardMarkup;
        vy1 vy1Var;
        s87 s87Var2 = this.I3;
        if (s87Var2 != null && s87Var2 == this.b3 && s87Var2 != s87Var) {
            this.L3 = s87Var;
            return;
        }
        s87 s87Var3 = this.b3;
        if (s87Var3 != null) {
            if (s87Var3 == s87Var) {
                return;
            }
        } else if (s87Var == null) {
            return;
        }
        if (this.w2 == null) {
            lz1 lz1Var = new lz1(this, this.D3, this.K4);
            this.w2 = lz1Var;
            lz1Var.setVisibility(8);
            this.Y0 = false;
            this.w2.setDelegate(new gx1(this));
            this.c2.addView(this.w2);
        }
        this.b3 = s87Var;
        if (s87Var != null) {
            TLRPC.ReplyMarkup replyMarkup = s87Var.k.reply_markup;
            if (replyMarkup instanceof TLRPC.TL_replyKeyboardMarkup) {
                tL_replyKeyboardMarkup = (TLRPC.TL_replyKeyboardMarkup) replyMarkup;
                this.c3 = tL_replyKeyboardMarkup;
                lz1 lz1Var2 = this.w2;
                Point point = ol.q;
                lz1Var2.setPanelHeight(point.x <= point.y ? this.n3 : this.m3);
                if (this.c3 == null) {
                    SharedPreferences sharedPreferences = yg7.s1(this.R).Y3;
                    if (this.b3 != this.I3 && s87Var != null) {
                        if (this.c3.single_use) {
                        }
                        if (!this.c3.is_persistent) {
                        }
                    }
                    boolean z3 = true;
                    boolean z4 = z ? z3 : false;
                    this.w2.setButtons(this.c3);
                    if (z4 && (((vy1Var = this.F0) == null || vy1Var.length() == 0) && !U0())) {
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
        lz1 lz1Var22 = this.w2;
        Point point2 = ol.q;
        lz1Var22.setPanelHeight(point2.x <= point2.y ? this.n3 : this.m3);
        if (this.c3 == null) {
        }
        t2(true);
    }

    /* JADX WARN: Code restructure failed: missing block: B:12:0x0056, code lost:
    
        if (((java.lang.Integer) cda.B(r9.R).f.g(r9.F3, 0)).intValue() > 0) goto L15;
     */
    /* JADX WARN: Removed duplicated region for block: B:23:0x00a4 A[ADDED_TO_REGION] */
    /* JADX WARN: Removed duplicated region for block: B:30:0x00e0  */
    /* JADX WARN: Removed duplicated region for block: B:33:? A[RETURN, SYNTHETIC] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void K2() {
        int i;
        int currentTime = ConnectionsManager.getInstance(this.R).getCurrentTime();
        ol.r(this.I0);
        this.I0 = null;
        TLRPC.ChatFull chatFull = this.S2;
        if (chatFull != null && chatFull.slowmode_seconds != 0 && chatFull.slowmode_next_send_date <= currentTime) {
            boolean z = ((Integer) cda.B(this.R).h.g(this.F3, 0)).intValue() > 0;
            if (!z) {
            }
            if (!ne2.N(yg7.s1(this.S.a).M0(Long.valueOf(this.S2.id))) && !ne2.i0(this.S2)) {
                i = this.S2.slowmode_seconds;
                this.H0 = z ? ConnectionsManager.DEFAULT_DATACENTER_ID : 2147483646;
                if (this.H0 != 0 || i <= 0) {
                    this.H0 = 0;
                } else {
                    String i0 = ol.i0(Math.max(1, i), false);
                    d02 d02Var = this.G0;
                    ((tra) d02Var.c).l(i0, false);
                    d02Var.invalidate();
                    zz1 zz1Var = this.O3;
                    if (zz1Var != null) {
                        zz1Var.a1(d02Var, ((tra) d02Var.c).getText(), false);
                    }
                    ow1 ow1Var = new ow1(this, (byte) 29);
                    this.I0 = ow1Var;
                    ol.e3(ow1Var, 100L);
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
                yg7.s1(this.S.a).d3(0, this.S2.id, true);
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

    public final void L() {
        rtb rtbVar;
        BlendMode blendMode;
        int i = Build.VERSION.SDK_INT;
        xx1 xx1Var = this.g2;
        vx1 vx1Var = this.R0;
        boolean z = false;
        if (i < 29 || ((rtbVar = this.K4) == null ? !wtb.I.o() : !rtbVar.b())) {
            if (this.s7) {
                this.s7 = false;
                T1(vx1Var, false, null);
                T1(xx1Var, false, null);
                T1(this.F0, false, null);
                return;
            }
            return;
        }
        if (this.q7 == null) {
            this.q7 = new Paint();
        }
        Paint paint = this.r7;
        if (paint == null) {
            paint = new Paint();
            this.r7 = paint;
        }
        Paint[] paintArr = {this.q7, paint};
        for (int i2 = 0; i2 < 2; i2++) {
            Paint paint2 = paintArr[i2];
            blendMode = BlendMode.PLUS;
            paint2.setBlendMode(blendMode);
            paint2.setColorFilter(new PorterDuffColorFilter(-1, PorterDuff.Mode.SRC_IN));
        }
        this.q7.setAlpha(ds7.I2);
        this.q7.setColorFilter(new PorterDuffColorFilter(lo2.f(0.2f, -1, J0(wtb.Pe) | (-16777216)), PorterDuff.Mode.SRC_IN));
        this.r7.setAlpha(ds7.T1);
        this.s7 = true;
        T1(vx1Var, true, this.q7);
        T1(xx1Var, true, this.q7);
        vy1 vy1Var = this.F0;
        if (vy1Var != null && vy1Var.length() == 0) {
            z = true;
        }
        T1(vy1Var, z, this.r7);
    }

    public final boolean L0() {
        vy1 vy1Var = this.F0;
        return vy1Var != null && vy1Var.length() > 0;
    }

    public final void L1(s87 s87Var, String str, boolean z, boolean z2) {
        vy1 vy1Var;
        ada b;
        String str2;
        if (str == null || getVisibility() != 0 || (vy1Var = this.F0) == null) {
            return;
        }
        r16 = null;
        TLRPC.User user = null;
        if (!z) {
            if (this.H0 > 0 && !c()) {
                zz1 zz1Var = this.O3;
                if (zz1Var != null) {
                    d02 d02Var = this.G0;
                    zz1Var.a1(d02Var, ((tra) d02Var.c).getText(), true);
                    return;
                }
                return;
            }
            TLRPC.User X1 = (s87Var == null || !uh3.y(this.F3)) ? null : yg7.s1(this.S.a).X1(Long.valueOf(s87Var.k.from_id.user_id));
            if ((this.d3 != 1 || z2) && X1 != null && X1.bot && !str.contains("@")) {
                Locale locale = Locale.US;
                b = ada.b(ig4.y(str, "@", lhc.p(X1)), this.F3, this.I3, getThreadMessage(), null, false, null, null, null, true, 0, 0, null, false);
            } else {
                b = ada.b(str, this.F3, this.I3, getThreadMessage(), null, false, null, null, null, true, 0, 0, null, false);
            }
            bw1 bw1Var = this.E3;
            b.K = bw1Var != null ? bw1Var.X6() : null;
            b.O = this.p7;
            this.p7 = 0L;
            this.K0.setEffect(0L);
            t(b);
            cda.B(this.R).q0(b);
            return;
        }
        String obj = vy1Var.getText().toString();
        if (s87Var != null && uh3.y(this.F3)) {
            user = yg7.s1(this.S.a).X1(Long.valueOf(s87Var.k.from_id.user_id));
        }
        TLRPC.User user2 = user;
        if ((this.d3 != 1 || z2) && user2 != null && user2.bot && !str.contains("@")) {
            Locale locale2 = Locale.US;
            str2 = ig4.y(str, "@", lhc.p(user2)) + " " + obj.replaceFirst("^/[a-zA-Z@\\d_]{1,255}(\\s|$)", "");
        } else {
            StringBuilder l = z00.l(str, " ");
            l.append(obj.replaceFirst("^/[a-zA-Z@\\d_]{1,255}(\\s|$)", ""));
            str2 = l.toString();
        }
        this.G3 = true;
        this.F0.setText(str2);
        vy1 vy1Var2 = this.F0;
        vy1Var2.setSelection(vy1Var2.getText().length());
        this.G3 = false;
        zz1 zz1Var2 = this.O3;
        if (zz1Var2 != null) {
            zz1Var2.L0(this.F0.getText(), true, false);
        }
        if (this.o3 || this.U2 != -1) {
            return;
        }
        o1();
    }

    public final void L2() {
        dy1 dy1Var = this.K0;
        if (dy1Var == null) {
            return;
        }
        boolean z = this.J1 && this.T1 && !this.u3 && !v1();
        ow1 ow1Var = this.b6;
        ol.r(ow1Var);
        if (z) {
            ol.e3(ow1Var, 250L);
        } else {
            dy1Var.setIconDimmed(false);
        }
    }

    @Override // nsa
    public final void M(int i, boolean z) {
        s87 s87Var;
        vy1 vy1Var;
        TLRPC.TL_replyKeyboardMarkup tL_replyKeyboardMarkup;
        boolean z2;
        int i2;
        int i3;
        j9d j9dVar;
        boolean z3 = false;
        if (this.G2 != 0) {
            this.A3 = i;
            this.B3 = z;
            this.o3 = i > 0;
            J();
            return;
        }
        if (i > ol.M(50.0f) && this.o3 && !ol.E) {
            if (z) {
                this.n3 = i;
                yg7.d1().edit().putInt("kbd_height_land3", this.n3).commit();
            } else {
                this.m3 = i;
                yg7.d1().edit().putInt("kbd_height", this.m3).commit();
            }
        }
        if (this.o3 && this.X0 && this.V0 == null) {
            this.X0 = false;
        }
        boolean U0 = U0();
        osa osaVar = this.b2;
        bw1 bw1Var = this.E3;
        if (U0) {
            int i4 = z ? this.n3 : this.m3;
            if (bw1Var != null && bw1Var.getParentLayout() != null) {
                i4 -= ((ActionBarLayout) bw1Var.getParentLayout()).u(false);
            }
            if (this.U2 == 1) {
                lz1 lz1Var = this.w2;
                if (!lz1Var.f) {
                    i4 = Math.min(lz1Var.getKeyboardHeight(), i4);
                }
            }
            int i5 = this.U2;
            View view = i5 == 0 ? this.V0 : i5 == 1 ? this.w2 : null;
            lz1 lz1Var2 = this.w2;
            if (lz1Var2 != null) {
                lz1Var2.setPanelHeight(i4);
                j9d j9dVar2 = this.J7;
                if (j9dVar2 != null && i4 > 0 && this.U2 == 1) {
                    ((n9d) j9dVar2).h(i4);
                }
            }
            if (view != null) {
                FrameLayout.LayoutParams layoutParams = (FrameLayout.LayoutParams) view.getLayoutParams();
                if (!this.p4 && !this.o4 && (((i2 = layoutParams.width) != (i3 = ol.q.x) || layoutParams.height != i4) && ((j9dVar = this.J7) == null || i2 != -1 || layoutParams.height != -1))) {
                    if (j9dVar == null) {
                        layoutParams.width = i3;
                        layoutParams.height = i4;
                        view.setLayoutParams(layoutParams);
                    }
                    if (osaVar != null) {
                        int i6 = this.p3;
                        this.p3 = layoutParams.height;
                        osaVar.requestLayout();
                        l1();
                        if (this.X2 && !this.o3 && i6 != this.p3 && u1()) {
                            AnimatorSet animatorSet = new AnimatorSet();
                            this.W0 = animatorSet;
                            if (this.J7 != null) {
                                animatorSet.playTogether(ValueAnimator.ofFloat(this.p3 - i6, 0.0f));
                            } else {
                                animatorSet.playTogether(ObjectAnimator.ofFloat(view, (Property<View, Float>) View.TRANSLATION_Y, this.p3 - i6, 0.0f));
                            }
                            this.W0.setInterpolator(hb.w);
                            this.W0.setDuration(250L);
                            this.W0.addListener(new rx1(this, z3 ? 1 : 0));
                            ol.e3(this.M4, 50L);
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
        } else if (!this.o3 && !U0() && (s87Var = this.b3) != null && this.I3 != s87Var && !K0() && !z() && !org.telegram.ui.ActionBar.e.hasSheets(bw1Var) && (((vy1Var = this.F0) == null || TextUtils.isEmpty(vy1Var.getText())) && (tL_replyKeyboardMarkup = this.c3) != null && !tL_replyKeyboardMarkup.rows.isEmpty())) {
            hb hbVar = osaVar.I;
            if (hbVar.f) {
                hbVar.j();
            } else {
                hbVar.v = true;
            }
            i2(1, 1, false, true);
        }
        if (this.p3 != 0 && !(z2 = this.o3) && z2 != z4 && !U0()) {
            this.p3 = 0;
            osaVar.requestLayout();
        }
        if (this.o3 && this.Z3) {
            this.Z3 = false;
            if (this.e4) {
                this.e4 = false;
                this.w2.setButtons(this.c3);
            }
            ol.r(this.g4);
        }
        l1();
    }

    public final void M0() {
        ek5 ek5Var = this.O;
        if (ek5Var != null) {
            ek5Var.f(true);
        }
        ek5 ek5Var2 = this.M;
        if (ek5Var2 != null) {
            ek5Var2.f(true);
        }
    }

    public final void M1(int i, long j) {
        boolean z;
        this.F3 = j;
        ol.d3(new hx1(this, (byte) 1));
        if (this.R != i) {
            this.z4.e();
            ds7 f = ds7.f(this.R);
            int i2 = ds7.l2;
            f.n(this, i2);
            ds7 f2 = ds7.f(this.R);
            int i3 = ds7.o2;
            f2.n(this, i3);
            ds7 f3 = ds7.f(this.R);
            int i4 = ds7.p2;
            f3.n(this, i4);
            ds7 f4 = ds7.f(this.R);
            int i5 = ds7.m2;
            f4.n(this, i5);
            ds7 f5 = ds7.f(this.R);
            int i6 = ds7.X5;
            f5.n(this, i6);
            ds7 f6 = ds7.f(this.R);
            int i7 = ds7.n2;
            f6.n(this, i7);
            ds7 f7 = ds7.f(this.R);
            int i8 = ds7.k2;
            f7.n(this, i8);
            ds7 f8 = ds7.f(this.R);
            int i9 = ds7.s;
            f8.n(this, i9);
            ds7 f9 = ds7.f(this.R);
            int i10 = ds7.r2;
            f9.n(this, i10);
            ds7 f10 = ds7.f(this.R);
            int i11 = ds7.t2;
            f10.n(this, i11);
            ds7 f11 = ds7.f(this.R);
            int i12 = ds7.e2;
            f11.n(this, i12);
            ds7 f12 = ds7.f(this.R);
            int i13 = ds7.z0;
            f12.n(this, i13);
            ds7 f13 = ds7.f(this.R);
            int i14 = ds7.K;
            f13.n(this, i14);
            ds7 f14 = ds7.f(this.R);
            int i15 = ds7.n1;
            f14.n(this, i15);
            ds7 f15 = ds7.f(this.R);
            int i16 = ds7.s2;
            f15.n(this, i16);
            ds7 f16 = ds7.f(this.R);
            int i17 = ds7.S2;
            f16.n(this, i17);
            ds7 f17 = ds7.f(this.R);
            int i18 = ds7.Z2;
            f17.n(this, i18);
            ds7 f18 = ds7.f(this.R);
            int i19 = ds7.i5;
            f18.n(this, i19);
            ds7 f19 = ds7.f(this.R);
            int i20 = ds7.R3;
            f19.n(this, i20);
            this.R = i;
            this.S = k5.a(i);
            ds7.f(this.R).b(this, i2);
            ds7.f(this.R).b(this, i3);
            ds7.f(this.R).b(this, i4);
            ds7.f(this.R).b(this, i5);
            ds7.f(this.R).b(this, i6);
            ds7.f(this.R).b(this, i7);
            ds7.f(this.R).b(this, i8);
            ds7.f(this.R).b(this, i9);
            ds7.f(this.R).b(this, i10);
            ds7.f(this.R).b(this, i11);
            ds7.f(this.R).b(this, i12);
            ds7.f(this.R).b(this, i13);
            ds7.f(this.R).b(this, i14);
            ds7.f(this.R).b(this, i15);
            ds7.f(this.R).b(this, i16);
            ds7.f(this.R).b(this, i17);
            ds7.f(this.R).b(this, i18);
            ds7.f(this.R).b(this, i19);
            ds7.f(this.R).b(this, i20);
            z = true;
        } else {
            z = true;
        }
        this.A0 = z;
        if (uh3.y(this.F3)) {
            this.A0 = ne2.q(yg7.s1(this.S.a).M0(Long.valueOf(-this.F3)));
        }
        G2(false);
        A2(false);
        P();
        K();
        y2(false);
        if (this.F0 != null) {
            bw1 bw1Var = this.E3;
            H2((bw1Var == null || !bw1Var.getFragmentBeginToShow()) ? false : z);
        }
    }

    public final long M2(String str, Runnable runnable) {
        long j;
        po1 po1Var;
        RecordCircle recordCircle;
        if (!TextUtils.isEmpty(str)) {
            this.T6 = true;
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
                    po1Var = new po1(this, str, runnable, (byte) 9);
                    if (j <= 0 || runnable == null) {
                        ol.e3(po1Var, j);
                        return j;
                    }
                    po1Var.run();
                    return j;
                }
            }
            H();
            po1Var = new po1(this, str, runnable, (byte) 9);
            if (j <= 0) {
            }
            ol.e3(po1Var, j);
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

    public final void N(boolean z) {
        s87 s87Var;
        boolean z2 = this.F3 < 0 && this.L4 && this.O2 == null && (q64.g(this.R).e(getEditText() != null ? getEditText().toString() : null, this.B7) > 0 || ((s87Var = this.I3) != null && s87.c3(s87Var.k)));
        cn0 cn0Var = this.O7;
        boolean z3 = cn0Var.f != z2;
        cn0Var.a(z2, z);
        dy1 dy1Var = this.K0;
        if (dy1Var != null) {
            dy1Var.y = z2;
            dy1Var.invalidate();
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
    public final void N1(s87 s87Var, n87 n87Var, boolean z) {
        float f;
        float f2;
        int i;
        tx1 tx1Var;
        CharSequence charSequence;
        CharSequence charSequence2;
        int i2;
        vy1 vy1Var;
        vy1 vy1Var2;
        tx1 tx1Var2;
        boolean z2;
        ey1 ey1Var;
        if (this.Q3 == null && this.T3 == null && this.O2 != s87Var) {
            c0();
            byte b = 1;
            boolean z3 = this.O2 != null;
            this.O2 = s87Var;
            this.P2 = z;
            tx1 tx1Var3 = this.p2;
            kub kubVar = this.e2;
            ImageView imageView = this.Q0;
            xx1 xx1Var = this.g2;
            a aVar = this.a1;
            if (s87Var != null) {
                this.o7 = n87Var != null ? n87Var.j : s87Var.k.invert_media;
                Z(false);
                this.u2.setOnClickListener(new rw1(this, (byte) 22));
                if (this.O2.p5()) {
                    long j = this.l5;
                    if (j > 0) {
                        this.u2.i(1, j, true);
                        this.u2.setLayoutParams(sye.e(44, 44, 85));
                        this.u2.requestLayout();
                        tx1Var = tx1Var3;
                        this.u2.setOnLongClickListener(new s(this, s87Var, n87Var, b));
                        this.u2.setVisibility(0);
                        this.u2.setScaleX(0.1f);
                        this.u2.setScaleY(0.1f);
                        this.u2.setAlpha(0.0f);
                        this.u2.animate().alpha(1.0f).scaleX(1.0f).scaleY(1.0f).setDuration(150L).setInterpolator(j63.f).start();
                        k5 k5Var = this.S;
                        if (z) {
                            this.d0 = yg7.s1(k5Var.a).t1();
                            charSequence = this.O2.v;
                        } else {
                            this.d0 = yg7.s1(k5Var.a).H0();
                            charSequence = this.O2.z;
                        }
                        if (charSequence == null) {
                            vy1 vy1Var3 = this.F0;
                            TextPaint paint = vy1Var3 != null ? vy1Var3.getPaint() : null;
                            if (paint == null) {
                                paint = new TextPaint();
                                paint.setTextSize(ol.M(18.0f));
                            }
                            charSequence2 = q(paint.getFontMetricsInt(), charSequence, this.O2.k.entities);
                        } else {
                            charSequence2 = "";
                        }
                        if (this.K2 == null && !z3) {
                            vy1 vy1Var4 = this.F0;
                            this.K2 = (vy1Var4 != null || vy1Var4.length() <= 0) ? null : this.F0.getText();
                            this.L2 = this.N3;
                        }
                        s87 s87Var2 = this.O2;
                        TLRPC.MessageMedia messageMedia = s87Var2.k.media;
                        this.N3 = ((messageMedia instanceof TLRPC.TL_messageMediaWebPage) || !messageMedia.manual) && ((i2 = s87Var2.D) == 0 || i2 == 19);
                        if (this.o3) {
                            kk1 kk1Var = new kk1(this, charSequence2, (byte) 28);
                            this.a0 = kk1Var;
                            ol.e3(kk1Var, 200L);
                        } else {
                            kk1 kk1Var2 = this.a0;
                            if (kk1Var2 != null) {
                                ol.r(kk1Var2);
                                this.a0 = null;
                            }
                            setFieldText(charSequence2);
                        }
                        vy1Var = this.F0;
                        if (vy1Var != null) {
                            vy1Var.requestFocus();
                        }
                        o1();
                        vy1Var2 = this.F0;
                        if (vy1Var2 != null) {
                            FrameLayout.LayoutParams layoutParams = (FrameLayout.LayoutParams) vy1Var2.getLayoutParams();
                            layoutParams.rightMargin = ol.M(4.0f);
                            this.F0.setLayoutParams(layoutParams);
                        }
                        tx1Var2 = this.f1;
                        if (tx1Var2 == null) {
                            FrameLayout.LayoutParams layoutParams2 = (FrameLayout.LayoutParams) tx1Var2.getLayoutParams();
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
                        kubVar.setVisibility(8);
                        if (xx1Var != null) {
                            this.k2 = 0.0f;
                            xx1Var.setAlpha(0.0f);
                            xx1Var.setScaleX(0.5f);
                            xx1Var.setScaleY(0.5f);
                        }
                        tx1Var.setVisibility(8);
                        ey1Var = this.y2;
                        if (ey1Var != null) {
                            ey1Var.setVisibility(8);
                        }
                    }
                }
                tx1Var = tx1Var3;
                this.u2.i(1, 0L, true);
                this.u2.setLayoutParams(sye.e(44, 44, 85));
                this.u2.requestLayout();
                this.u2.setOnLongClickListener(new s(this, s87Var, n87Var, b));
                this.u2.setVisibility(0);
                this.u2.setScaleX(0.1f);
                this.u2.setScaleY(0.1f);
                this.u2.setAlpha(0.0f);
                this.u2.animate().alpha(1.0f).scaleX(1.0f).scaleY(1.0f).setDuration(150L).setInterpolator(j63.f).start();
                k5 k5Var2 = this.S;
                if (z) {
                }
                if (charSequence == null) {
                }
                if (this.K2 == null) {
                    vy1 vy1Var42 = this.F0;
                    this.K2 = (vy1Var42 != null || vy1Var42.length() <= 0) ? null : this.F0.getText();
                    this.L2 = this.N3;
                }
                s87 s87Var22 = this.O2;
                TLRPC.MessageMedia messageMedia2 = s87Var22.k.media;
                this.N3 = ((messageMedia2 instanceof TLRPC.TL_messageMediaWebPage) || !messageMedia2.manual) && ((i2 = s87Var22.D) == 0 || i2 == 19);
                if (this.o3) {
                }
                vy1Var = this.F0;
                if (vy1Var != null) {
                }
                o1();
                vy1Var2 = this.F0;
                if (vy1Var2 != null) {
                }
                tx1Var2 = this.f1;
                if (tx1Var2 == null) {
                }
                getSendButtonInternal().setVisibility(8);
                setSlowModeButtonVisible(z2);
                imageView.setVisibility(8);
                aVar.setVisibility(8);
                kubVar.setVisibility(8);
                if (xx1Var != null) {
                }
                tx1Var.setVisibility(8);
                ey1Var = this.y2;
                if (ey1Var != null) {
                }
            } else {
                kk1 kk1Var3 = this.a0;
                if (kk1Var3 != null) {
                    ol.r(kk1Var3);
                    this.a0 = null;
                }
                dy1 dy1Var = this.u2;
                if (dy1Var != null) {
                    dy1Var.setVisibility(8);
                }
                this.d0 = -1;
                this.O3.m();
                tx1Var3.setVisibility(0);
                imageView.setScaleX(0.1f);
                imageView.setScaleY(0.1f);
                imageView.setAlpha(0.0f);
                imageView.setVisibility(8);
                int i3 = this.H0;
                d02 d02Var = this.G0;
                if (i3 <= 0 || c()) {
                    getSendButtonInternal().setScaleX(0.1f);
                    getSendButtonInternal().setScaleY(0.1f);
                    getSendButtonInternal().setAlpha(0.0f);
                    getSendButtonInternal().setVisibility(8);
                    d02Var.setScaleX(0.1f);
                    d02Var.setScaleY(0.1f);
                    d02Var.setAlpha(0.0f);
                    setSlowModeButtonVisible(false);
                    f = 1.0f;
                    kubVar.setScaleX(1.0f);
                    this.F = 1.0f;
                    s2();
                    kubVar.setVisibility(0);
                    if (xx1Var != null) {
                        this.k2 = 1.0f;
                        xx1Var.setAlpha(1.0f);
                        xx1Var.setScaleX(1.0f);
                        xx1Var.setScaleY(1.0f);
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
                        d02Var.setScaleX(0.1f);
                        d02Var.setScaleY(0.1f);
                        f2 = 0.0f;
                        d02Var.setAlpha(0.0f);
                        setSlowModeButtonVisible(false);
                        i = 8;
                    } else {
                        f2 = 0.0f;
                        getSendButtonInternal().setScaleX(0.1f);
                        getSendButtonInternal().setScaleY(0.1f);
                        getSendButtonInternal().setAlpha(0.0f);
                        i = 8;
                        getSendButtonInternal().setVisibility(8);
                        d02Var.setScaleX(1.0f);
                        d02Var.setScaleY(1.0f);
                        d02Var.setAlpha(1.0f);
                        setSlowModeButtonVisible(true);
                    }
                    kubVar.setScaleX(0.01f);
                    this.F = f2;
                    s2();
                    kubVar.setVisibility(i);
                    if (xx1Var != null) {
                        this.k2 = f2;
                        xx1Var.setAlpha(f2);
                        xx1Var.setScaleX(0.5f);
                        xx1Var.setScaleY(0.5f);
                    }
                    aVar.setScaleX(0.1f);
                    aVar.setScaleY(0.1f);
                    aVar.setAlpha(f2);
                    aVar.setVisibility(i);
                    f = 1.0f;
                }
                h0();
                ey1 ey1Var2 = this.y2;
                if (ey1Var2 != null && ey1Var2.getTag() != null) {
                    this.y2.setScaleX(f);
                    this.y2.setScaleY(f);
                    this.y2.setAlpha(f);
                    this.y2.setVisibility(0);
                }
                bw1 bw1Var = this.E3;
                if (bw1Var != null) {
                    bw1Var.H5 = null;
                    bw1Var.Y5 = null;
                    w87 w87Var = bw1Var.x5;
                    if (w87Var != null) {
                        w87Var.e(this.R, null, "", null, null, null);
                    }
                    this.M3 = null;
                    this.N3 = true;
                    bw1Var.D6();
                }
                c0();
                vy1 vy1Var5 = this.F0;
                if (vy1Var5 != null) {
                    vy1Var5.setText(this.K2);
                    vy1 vy1Var6 = this.F0;
                    vy1Var6.setSelection(vy1Var6.length());
                }
                this.K2 = null;
                this.N3 = this.L2;
                if (getVisibility() == 0) {
                    this.O3.P1();
                }
                z2(1);
            }
            y2(true);
            H2(true);
            w2();
            F2();
        }
    }

    public final boolean N2() {
        vy1 vy1Var;
        if (this.T6) {
            return true;
        }
        if (this.s1 && ((vy1Var = this.F0) == null || vy1Var.length() == 0)) {
            this.s1 = false;
        }
        return this.s1;
    }

    public final boolean O0(boolean z, boolean z2, boolean z3) {
        TLRPC.TL_replyKeyboardMarkup tL_replyKeyboardMarkup;
        if (U0()) {
            if (this.U2 == 1 && (tL_replyKeyboardMarkup = this.c3) != null && z && this.b3 != null) {
                if (!tL_replyKeyboardMarkup.is_persistent) {
                    yg7.s1(this.R).Y3.edit().putInt("closed_botkeyboard_" + getTopicKeyString(), this.b3.e1()).apply();
                }
            }
            if ((z && this.G2 != 0) || z2) {
                Z1(0, true);
                oz1 oz1Var = this.V0;
                if (oz1Var != null) {
                    oz1Var.r(true);
                }
                vy1 vy1Var = this.F0;
                if (vy1Var != null) {
                    vy1Var.requestFocus();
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
                vy1 vy1Var2 = this.F0;
                if (vy1Var2 != null) {
                    vy1Var2.requestFocus();
                }
            }
            return true;
        }
        return false;
    }

    public final void O1(boolean z, boolean z2) {
        h02 h02Var;
        vy1 vy1Var;
        tx1 tx1Var;
        vx1 vx1Var = this.R0;
        if (vx1Var != null) {
            if (this.l3 || ((tx1Var = this.f1) != null && tx1Var.getVisibility() == 0)) {
                this.h = 0.0f;
                this.n = 0.0f;
                x2();
                z2 = false;
            }
            h02 h02Var2 = h02.f;
            h02 h02Var3 = h02.e;
            if (!z || this.U2 != 0) {
                oz1 oz1Var = this.V0;
                int i = oz1Var == null ? yg7.d1().getInt("selected_page", 0) : oz1Var.getCurrentPage();
                h02Var = (i == 0 || !((this.y3 || this.z3) && ((vy1Var = this.F0) == null || TextUtils.isEmpty(vy1Var.getText())))) ? h02Var3 : i == 1 ? h02.c : h02Var2;
            } else if (!this.A0) {
                return;
            } else {
                h02Var = h02.d;
            }
            if (!this.A0 && h02Var == h02Var3) {
                h02Var3 = h02Var2;
            } else if (this.b || h02Var == h02Var3) {
                h02Var3 = h02Var;
            }
            vx1Var.j(h02Var3, z2);
            if (h02Var3 == h02Var2 && this.V0 == null) {
                gw6.d0(this.R).Y0(true, true, false, 0);
                ArrayList arrayList = yg7.s1(this.R).y3;
                int min = Math.min(10, arrayList.size());
                for (int i2 = 0; i2 < min; i2++) {
                    sx3.k((CharSequence) arrayList.get(i2));
                }
            }
        }
    }

    public final void O2(int i) {
        byte b;
        if (this.l1) {
            return;
        }
        if (this.r1 != null || yg7.e1().getBoolean("asr_live_text", true)) {
            vtc vtcVar = this.r1;
            byte b2 = 9;
            if (vtcVar != null && vtcVar.K && ((b = vtcVar.c) == 2 || b == 4)) {
                if (i != 1 && i != 2 && i != 4 && i != 5) {
                    ol.d3(new ow1(this, b2));
                    return;
                }
                vtcVar.k("field: record state " + i, true);
                return;
            }
            if (vtcVar == null || vtcVar.c != 3) {
                if (i == 0) {
                    ol.d3(new ow1(this, b2));
                    return;
                } else {
                    if (vtcVar != null) {
                        vtcVar.k("record state " + i, true);
                        return;
                    }
                    return;
                }
            }
            if (i == 1 || i == 2 || i == 4 || i == 5 || i == 0) {
                vtcVar.k("review: record state " + i, true);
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
        if (uh3.y(this.F3)) {
            TLRPC.Chat M0 = yg7.s1(this.S.a).M0(Long.valueOf(-this.F3));
            z = ne2.T(M0) && !M0.megagroup;
            if (z && !M0.creator && ((tL_chatAdminRights = M0.admin_rights) == null || !tL_chatAdminRights.post_messages)) {
                this.T2 = false;
            }
            this.y0 = ne2.s(M0);
            this.z0 = ne2.v(M0);
        } else {
            z = false;
        }
        if (!lka.u0) {
            this.T2 = false;
        }
        if (this.T2) {
            if (lka.K0) {
                CameraController.getInstance().initCamera(null);
            }
            z2 = yg7.e1().getBoolean(z ? "currentModeVideoChannel" : "currentModeVideo", z);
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
        vy1 vy1Var;
        ArrayList arrayList2;
        long j;
        AnimatorSet animatorSet;
        long j2;
        AnimatorSet animatorSet2;
        bq0 bq0Var;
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
            smc smcVar = this.g1;
            if (smcVar != null) {
                smcVar.a(true);
            }
            by1 by1Var = this.c1;
            if (by1Var != null) {
                by1Var.setVisibility(0);
            }
            sx1 sx1Var = this.R4;
            sx1 sx1Var2 = this.N4;
            sx1 sx1Var3 = this.P4;
            Property property = View.SCALE_Y;
            Property property2 = View.SCALE_X;
            vx1 vx1Var = this.R0;
            Property property3 = View.ALPHA;
            xx1 xx1Var = this.g2;
            if (z) {
                if (xx1Var != null) {
                    this.k2 = 0.0f;
                    xx1Var.setAlpha(0.0f);
                    xx1Var.setScaleX(0.0f);
                    xx1Var.setScaleY(0.0f);
                }
                this.n = 0.0f;
                this.h = 0.0f;
                x2();
                this.j3 = new AnimatorSet();
                ArrayList arrayList3 = new ArrayList();
                arrayList3.add(ObjectAnimator.ofFloat(vx1Var, sx1Var3, this.B0 ? 0.5f : 1.0f));
                arrayList3.add(ObjectAnimator.ofFloat(vx1Var, sx1Var2, 1.0f));
                arrayList3.add(ObjectAnimator.ofFloat(this.h1, (Property<n79, Float>) property3, 0.0f));
                arrayList3.add(ObjectAnimator.ofFloat(this.h1, (Property<n79, Float>) property2, 0.0f));
                arrayList3.add(ObjectAnimator.ofFloat(this.h1, (Property<n79, Float>) property, 0.0f));
                arrayList3.add(ObjectAnimator.ofFloat(this.f1, (Property<tx1, Float>) property3, 0.0f));
                if (xx1Var != null) {
                    ViewPropertyAnimator viewPropertyAnimator = this.f2;
                    if (viewPropertyAnimator != null) {
                        viewPropertyAnimator.cancel();
                        this.f2 = null;
                    }
                    this.k2 = 1.0f;
                    arrayList3.add(ObjectAnimator.ofFloat(xx1Var, (Property<xx1, Float>) property3, 1.0f));
                    arrayList3.add(ObjectAnimator.ofFloat(xx1Var, (Property<xx1, Float>) property2, 1.0f));
                    arrayList3.add(ObjectAnimator.ofFloat(xx1Var, (Property<xx1, Float>) property, 1.0f));
                }
                arrayList3.add(ObjectAnimator.ofFloat(this.F0, (Property<vy1, Float>) property3, 1.0f));
                arrayList3.add(ObjectAnimator.ofFloat(this.F0, sx1Var, 0.0f));
                l lVar = this.D2;
                if (lVar != null) {
                    arrayList3.add(ObjectAnimator.ofFloat(lVar, (Property<l, Float>) property3, 0.0f));
                    this.D2.f();
                }
                this.j3.playTogether(arrayList3);
                bq0 bq0Var2 = this.m0;
                if (bq0Var2 != null) {
                    bq0Var2.setAlpha(0.0f);
                    this.m0.setScaleY(0.0f);
                    this.m0.setScaleX(0.0f);
                    this.j3.playTogether(ObjectAnimator.ofFloat(this.m0, (Property<bq0, Float>) property3, 1.0f), ObjectAnimator.ofFloat(this.m0, (Property<bq0, Float>) property2, 1.0f), ObjectAnimator.ofFloat(this.m0, (Property<bq0, Float>) property, 1.0f));
                }
                this.j3.setDuration(150L);
                this.j3.addListener(new rx1(this, (byte) 4));
            } else {
                boolean z2 = this.z5;
                n79 n79Var = this.h1;
                if (n79Var != null && !z2) {
                    n79Var.d();
                }
                AnimatorSet animatorSet4 = new AnimatorSet();
                ArrayList arrayList4 = new ArrayList();
                boolean z3 = this.d1;
                long j3 = 600;
                Property property4 = View.TRANSLATION_X;
                if (z3) {
                    arrayList4.add(ObjectAnimator.ofFloat(this.g1, (Property<smc, Float>) property3, 0.0f));
                    arrayList4.add(ObjectAnimator.ofFloat(this.g1, (Property<smc, Float>) property4, -ol.M(20.0f)));
                    arrayList4.add(ObjectAnimator.ofFloat(this.F0, sx1Var, 0.0f));
                    l lVar2 = this.D2;
                    if (lVar2 != null) {
                        arrayList4.add(ObjectAnimator.ofFloat(lVar2, (Property<l, Float>) property3, 0.0f));
                        this.D2.f();
                    }
                    animatorSet4.playTogether(arrayList4);
                    float f = this.s;
                    vy1 vy1Var2 = this.F0;
                    if (f == 1.0f) {
                        animatorSet4.playTogether(ObjectAnimator.ofFloat(vy1Var2, (Property<vy1, Float>) property3, 1.0f));
                    } else {
                        ObjectAnimator ofFloat = ObjectAnimator.ofFloat(vy1Var2, (Property<vy1, Float>) property3, 1.0f);
                        ofFloat.setStartDelay(750L);
                        ofFloat.setDuration(200L);
                        animatorSet4.playTogether(ofFloat);
                    }
                } else {
                    vy1 vy1Var3 = this.F0;
                    if (vy1Var3 == null || this.s != 1.0f || z2) {
                        this.H = 0.0f;
                        B2();
                        if (z2 && (vy1Var = this.F0) != null) {
                            vy1Var.setAlpha(0.0f);
                        }
                        ObjectAnimator ofFloat2 = ObjectAnimator.ofFloat(this.F0, (Property<vy1, Float>) property3, 1.0f);
                        arrayList = arrayList4;
                        ofFloat2.setStartDelay(z2 ? 600L : 750L);
                        ofFloat2.setDuration(z2 ? 360L : 200L);
                        if (z2) {
                            ofFloat2.setInterpolator(j63.g);
                        }
                        i = 1;
                        animatorSet4.playTogether(ofFloat2);
                    } else {
                        vy1Var3.setAlpha(1.0f);
                        this.H = 0.0f;
                        B2();
                        arrayList = arrayList4;
                        i = 1;
                    }
                    if (z2) {
                        arrayList2 = arrayList;
                    } else {
                        fb9 fb9Var = this.i1;
                        float[] fArr = new float[i];
                        fArr[0] = 0.0f;
                        ObjectAnimator ofFloat3 = ObjectAnimator.ofFloat(fb9Var, (Property<fb9, Float>) property3, fArr);
                        arrayList2 = arrayList;
                        arrayList2.add(ofFloat3);
                        fb9 fb9Var2 = this.i1;
                        float[] fArr2 = new float[i];
                        fArr2[0] = -ol.M(20.0f);
                        arrayList2.add(ObjectAnimator.ofFloat(fb9Var2, (Property<fb9, Float>) property4, fArr2));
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
                    this.C7 = Math.max(this.C7, SystemClock.uptimeMillis() + 270);
                    if (xx1Var != null) {
                        ViewPropertyAnimator viewPropertyAnimator2 = this.f2;
                        if (viewPropertyAnimator2 != null) {
                            viewPropertyAnimator2.cancel();
                            this.f2 = null;
                        }
                        this.k2 = 0.0f;
                        xx1Var.setAlpha(0.0f);
                    }
                    s2();
                    j = 260;
                    ol.e3(new ow1(this, (byte) 8), 260L);
                } else {
                    j = 260;
                    if (xx1Var != null) {
                        ViewPropertyAnimator viewPropertyAnimator3 = this.f2;
                        if (viewPropertyAnimator3 != null) {
                            viewPropertyAnimator3.cancel();
                            this.f2 = null;
                        }
                        this.k2 = 0.0f;
                        xx1Var.setAlpha(0.0f);
                        xx1Var.setScaleX(0.0f);
                        xx1Var.setScaleY(0.0f);
                        animatorSet = new AnimatorSet();
                        this.k2 = 1.0f;
                        j2 = 260;
                        animatorSet.playTogether(ObjectAnimator.ofFloat(xx1Var, (Property<xx1, Float>) property3, 1.0f), ObjectAnimator.ofFloat(xx1Var, (Property<xx1, Float>) property2, 1.0f), ObjectAnimator.ofFloat(xx1Var, (Property<xx1, Float>) property, 1.0f));
                        animatorSet.setDuration(150L);
                        this.n = 0.0f;
                        this.h = !z2 ? 0.6f : 0.0f;
                        x2();
                        AnimatorSet animatorSet5 = new AnimatorSet();
                        float f2 = z2 ? 0.6f : 0.0f;
                        animatorSet2 = animatorSet;
                        animatorSet5.playTogether(ObjectAnimator.ofFloat(this.h1, (Property<n79, Float>) property3, 0.0f), ObjectAnimator.ofFloat(this.h1, (Property<n79, Float>) property2, f2), ObjectAnimator.ofFloat(this.h1, (Property<n79, Float>) property, f2), ObjectAnimator.ofFloat(vx1Var, sx1Var3, !this.B0 ? 0.5f : 1.0f), ObjectAnimator.ofFloat(vx1Var, sx1Var2, 1.0f));
                        bq0Var = this.m0;
                        if (bq0Var != null) {
                            bq0Var.setAlpha(0.0f);
                            this.m0.setScaleY(0.0f);
                            this.m0.setScaleX(0.0f);
                            animatorSet5.playTogether(ObjectAnimator.ofFloat(this.m0, (Property<bq0, Float>) property3, 1.0f), ObjectAnimator.ofFloat(this.m0, (Property<bq0, Float>) property2, 1.0f), ObjectAnimator.ofFloat(this.m0, (Property<bq0, Float>) property, 1.0f));
                        }
                        animatorSet5.setDuration(!z2 ? j2 : 150L);
                        if (z2) {
                            animatorSet5.setInterpolator(j63.g);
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
                animatorSet52.playTogether(ObjectAnimator.ofFloat(this.h1, (Property<n79, Float>) property3, 0.0f), ObjectAnimator.ofFloat(this.h1, (Property<n79, Float>) property2, f2), ObjectAnimator.ofFloat(this.h1, (Property<n79, Float>) property, f2), ObjectAnimator.ofFloat(vx1Var, sx1Var3, !this.B0 ? 0.5f : 1.0f), ObjectAnimator.ofFloat(vx1Var, sx1Var2, 1.0f));
                bq0Var = this.m0;
                if (bq0Var != null) {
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
            ue4.g(e, true);
        }
    }

    public final void P2() {
        if ((this.r1 == null && !l9f.a()) || this.N2 || this.l1) {
            return;
        }
        E0().t();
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
    public final void Q(boolean z) {
        dy1 dy1Var;
        String str;
        a aVar;
        ImageView imageView;
        int i;
        boolean z2;
        AnimatorSet animatorSet;
        ?? r15;
        ImageView imageView2;
        boolean z3;
        xx1 xx1Var;
        xx1 xx1Var2;
        AnimatorSet animatorSet2;
        int i2;
        float f;
        xx1 xx1Var3;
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
        J2();
        vy1 vy1Var = this.F0;
        CharSequence n1 = vy1Var == null ? "" : ol.n1(vy1Var.getTextToUse());
        int i4 = this.H0;
        dy1 dy1Var2 = this.K0;
        sx1 sx1Var = this.O4;
        a aVar2 = this.a1;
        Property property = View.SCALE_X;
        Property property2 = View.SCALE_Y;
        Property property3 = View.ALPHA;
        kub kubVar = this.e2;
        by1 by1Var = this.c1;
        d02 d02Var = this.G0;
        xx1 xx1Var4 = this.g2;
        ImageView imageView4 = this.Q0;
        boolean z6 = z5;
        if (i4 <= 0 || i4 == Integer.MAX_VALUE || Z0()) {
            int length = n1.length();
            cn0 cn0Var = this.N7;
            if (length > 0 || this.w3 || this.s2 || this.Q3 != null || this.T3 != null || ((this.H0 == Integer.MAX_VALUE && !Z0()) || ((this.U7 && getStarsPrice() > 0) || cn0Var.f))) {
                vy1 vy1Var2 = this.F0;
                String caption = vy1Var2 == null ? null : vy1Var2.getCaption();
                boolean z7 = caption != null && (getSendButtonInternal().getVisibility() == 0 || ((xx1Var2 = this.T0) != null && xx1Var2.getVisibility() == 0));
                boolean z8 = caption == null && (imageView4.getVisibility() == 0 || ((xx1Var = this.T0) != null && xx1Var.getVisibility() == 0));
                int J0 = (this.H0 != Integer.MAX_VALUE || Z0()) ? J0(wtb.Pe) : J0(wtb.Nl);
                boolean S0 = S0();
                dy1Var = dy1Var2;
                if (J0 != this.L0) {
                    this.L0 = J0;
                    Drawable background = dy1Var.getBackground();
                    int i5 = J0;
                    int red = Color.red(i5);
                    aVar = aVar2;
                    int green = Color.green(i5);
                    str = caption;
                    int blue = Color.blue(i5);
                    imageView = imageView4;
                    wtb.F1(background, Color.argb(24, red, green, blue), true);
                } else {
                    str = caption;
                    aVar = aVar2;
                    imageView = imageView4;
                }
                if (aVar.getVisibility() != 0 && d02Var.getVisibility() != 0 && !z7 && !z8 && !cn0Var.f) {
                    w02 w02Var = this.K7;
                    if (w02Var != null) {
                        w02Var.e(0, S0 && !N2(), true);
                        if (xx1Var4 != null) {
                            ViewPropertyAnimator viewPropertyAnimator = this.f2;
                            if (viewPropertyAnimator != null) {
                                viewPropertyAnimator.cancel();
                                this.f2 = null;
                            }
                            ViewPropertyAnimator animate = xx1Var4.animate();
                            float f2 = x(S0) ? 0.0f : 1.0f;
                            this.k2 = f2;
                            ViewPropertyAnimator duration = animate.alpha(f2).scaleX(x(S0) ? 0.5f : 1.0f).scaleY(x(S0) ? 0.5f : 1.0f).setInterpolator(j63.h).setDuration(320L);
                            this.f2 = duration;
                            duration.start();
                        }
                    }
                } else {
                    if (!z6) {
                        ImageView imageView5 = imageView;
                        String str2 = str;
                        by1Var.setScaleX(0.1f);
                        by1Var.setScaleY(0.1f);
                        by1Var.setAlpha(0.0f);
                        aVar.setVisibility(8);
                        if (d02Var.getVisibility() == 0) {
                            d02Var.setScaleX(0.1f);
                            d02Var.setScaleY(0.1f);
                            d02Var.setAlpha(0.0f);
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
                        xx1 xx1Var5 = this.T0;
                        if (xx1Var5 == null || xx1Var5.getVisibility() != 0) {
                            i = 8;
                        } else {
                            this.T0.setScaleX(0.1f);
                            this.T0.setScaleY(0.1f);
                            this.T0.setAlpha(0.0f);
                            i = 8;
                            this.T0.setVisibility(8);
                        }
                        if (kubVar != null) {
                            kubVar.setVisibility(i);
                            if (this.O3 != null && getVisibility() == 0) {
                                this.O3.R();
                            }
                            z2(0);
                            w02 w02Var2 = this.K7;
                            if (w02Var2 != null) {
                                w02Var2.e(0, S0 && !N2(), true);
                                if (xx1Var4 != null) {
                                    float f3 = x(S0) ? 0.0f : 1.0f;
                                    this.k2 = f3;
                                    xx1Var4.setAlpha(f3);
                                    xx1Var4.setScaleX(x(S0) ? 0.5f : 1.0f);
                                    xx1Var4.setScaleY(x(S0) ? 0.5f : 1.0f);
                                }
                            } else if (xx1Var4 != null) {
                                this.k2 = 0.0f;
                                xx1Var4.setAlpha(0.0f);
                                xx1Var4.setScaleX(0.5f);
                                xx1Var4.setScaleY(0.5f);
                            }
                        }
                        z2 = true;
                        this.A2 = true;
                        if (this.y2 != null) {
                            zz1 zz1Var = this.O3;
                            if (zz1Var != null && zz1Var.b0()) {
                                this.y2.setVisibility(8);
                                this.y2.setTag(null);
                            }
                            this.y2.setAlpha(0.0f);
                            this.y2.setScaleX(0.0f);
                            this.y2.setScaleY(1.0f);
                            this.y2.setTranslationX(0.0f);
                        }
                        z3 = z2;
                        if (!this.l6 || (imageView3 = this.l2) == null) {
                            return;
                        }
                        if (z6) {
                            imageView3.animate().translationX(z3 ? -z00.d(64.0f, dy1Var.l(), 0) : ol.M(42.0f)).setDuration(320L).setInterpolator(j63.h).start();
                            return;
                        } else {
                            imageView3.setTranslationX(z3 ? -z00.d(64.0f, dy1Var.l(), 0) : ol.M(42.0f));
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
                    if (kubVar != null) {
                        this.h3 = new AnimatorSet();
                        ArrayList arrayList = new ArrayList();
                        arrayList.add(ObjectAnimator.ofFloat(kubVar, sx1Var, 0.0f));
                        arrayList.add(ObjectAnimator.ofFloat(kubVar, (Property<kub, Float>) property, 0.5f));
                        ViewPropertyAnimator viewPropertyAnimator2 = this.f2;
                        if (viewPropertyAnimator2 != null) {
                            viewPropertyAnimator2.cancel();
                            this.f2 = null;
                        }
                        w02 w02Var3 = this.K7;
                        if (w02Var3 != null) {
                            w02Var3.e(0, S0 && !N2(), true);
                            if (xx1Var4 != null) {
                                float f4 = x(S0) ? 0.0f : 1.0f;
                                this.k2 = f4;
                                arrayList.add(ObjectAnimator.ofFloat(xx1Var4, (Property<xx1, Float>) property3, f4));
                                arrayList.add(ObjectAnimator.ofFloat(xx1Var4, (Property<xx1, Float>) property, x(S0) ? 0.5f : 1.0f));
                                arrayList.add(ObjectAnimator.ofFloat(xx1Var4, (Property<xx1, Float>) property2, x(S0) ? 0.5f : 1.0f));
                            }
                        } else if (xx1Var4 != null) {
                            this.k2 = 0.0f;
                            arrayList.add(ObjectAnimator.ofFloat(xx1Var4, (Property<xx1, Float>) property3, 0.0f));
                            arrayList.add(ObjectAnimator.ofFloat(xx1Var4, (Property<xx1, Float>) property, 0.5f));
                            arrayList.add(ObjectAnimator.ofFloat(xx1Var4, (Property<xx1, Float>) property2, 0.5f));
                        }
                        zz1 zz1Var2 = this.O3;
                        boolean z9 = zz1Var2 != null && zz1Var2.b0();
                        this.A2 = true;
                        ey1 ey1Var = this.y2;
                        if (ey1Var != null) {
                            ey1Var.setScaleY(1.0f);
                            ey1 ey1Var2 = this.y2;
                            if (z9) {
                                ey1Var2.setTag(null);
                                arrayList.add(ObjectAnimator.ofFloat(this.y2, (Property<ey1, Float>) property3, 0.0f));
                                arrayList.add(ObjectAnimator.ofFloat(this.y2, (Property<ey1, Float>) property, 0.0f));
                                arrayList.add(n(0.0f));
                            } else {
                                ey1Var2.setAlpha(0.0f);
                                this.y2.setScaleX(0.0f);
                                this.y2.setTranslationX(0.0f);
                            }
                        }
                        this.h3.playTogether(arrayList);
                        this.h3.setDuration(100L);
                        this.h3.addListener(new qx1(this, z9, b2));
                        this.h3.start();
                        z2(0);
                        if (this.O3 != null && getVisibility() == 0) {
                            this.O3.R();
                        }
                    }
                    this.g3 = new AnimatorSet();
                    ArrayList arrayList2 = new ArrayList();
                    if (aVar.getVisibility() == 0) {
                        r15 = 0;
                        arrayList2.add(ObjectAnimator.ofFloat(by1Var, (Property<by1, Float>) property, 0.1f));
                        arrayList2.add(ObjectAnimator.ofFloat(by1Var, (Property<by1, Float>) property2, 0.1f));
                        arrayList2.add(ObjectAnimator.ofFloat(by1Var, (Property<by1, Float>) property3, 0.0f));
                    } else {
                        r15 = 0;
                    }
                    xx1 xx1Var6 = this.T0;
                    if (xx1Var6 != null && xx1Var6.getVisibility() == 0) {
                        xx1 xx1Var7 = this.T0;
                        float[] fArr = new float[1];
                        fArr[r15] = 0.1f;
                        arrayList2.add(ObjectAnimator.ofFloat(xx1Var7, (Property<xx1, Float>) property, fArr));
                        xx1 xx1Var8 = this.T0;
                        float[] fArr2 = new float[1];
                        fArr2[r15] = 0.1f;
                        arrayList2.add(ObjectAnimator.ofFloat(xx1Var8, (Property<xx1, Float>) property2, fArr2));
                        xx1 xx1Var9 = this.T0;
                        float[] fArr3 = new float[1];
                        fArr3[r15] = 0.0f;
                        arrayList2.add(ObjectAnimator.ofFloat(xx1Var9, (Property<xx1, Float>) property3, fArr3));
                    }
                    if (d02Var.getVisibility() == 0) {
                        float[] fArr4 = new float[1];
                        fArr4[r15] = 0.1f;
                        arrayList2.add(ObjectAnimator.ofFloat(d02Var, (Property<d02, Float>) property, fArr4));
                        float[] fArr5 = new float[1];
                        fArr5[r15] = 0.1f;
                        arrayList2.add(ObjectAnimator.ofFloat(d02Var, (Property<d02, Float>) property2, fArr5));
                        float[] fArr6 = new float[1];
                        fArr6[r15] = 0.0f;
                        arrayList2.add(ObjectAnimator.ofFloat(d02Var, (Property<d02, Float>) property3, fArr6));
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
                        this.g3.setInterpolator(j63.h);
                        this.g3.addListener(new v5(this, str, (byte) 10));
                        this.g3.start();
                    }
                    imageView2 = imageView;
                    if (str == null) {
                    }
                    this.g3.playTogether(arrayList2);
                    this.g3.setDuration(220L);
                    this.g3.setInterpolator(j63.h);
                    this.g3.addListener(new v5(this, str, (byte) 10));
                    this.g3.start();
                }
                z2 = true;
                z3 = z2;
                if (this.l6) {
                    return;
                } else {
                    return;
                }
            }
            if (this.V0 == null || !this.X0 || (!(this.m4 || (this.n4 && this.G2 == 2)) || ol.E || this.U7)) {
                if (getSendButtonInternal().getVisibility() == 0 || imageView4.getVisibility() == 0 || (((xx1Var3 = this.T0) != null && xx1Var3.getVisibility() == 0) || d02Var.getVisibility() == 0)) {
                    if (!z6) {
                        d02Var.setScaleX(0.1f);
                        d02Var.setScaleY(0.1f);
                        d02Var.setAlpha(0.0f);
                        setSlowModeButtonVisible(false);
                        getSendButtonInternal().setScaleX(0.1f);
                        getSendButtonInternal().setScaleY(0.1f);
                        getSendButtonInternal().setAlpha(0.0f);
                        getSendButtonInternal().setVisibility(8);
                        imageView4.setScaleX(0.1f);
                        imageView4.setScaleY(0.1f);
                        imageView4.setAlpha(0.0f);
                        imageView4.setVisibility(8);
                        xx1 xx1Var10 = this.T0;
                        if (xx1Var10 != null) {
                            xx1Var10.setScaleX(0.1f);
                            this.T0.setScaleY(0.1f);
                            this.T0.setAlpha(0.0f);
                            this.T0.setVisibility(8);
                        }
                        by1Var.setScaleX(1.0f);
                        by1Var.setScaleY(1.0f);
                        by1Var.setAlpha(1.0f);
                        aVar2.setVisibility(0);
                        if (kubVar != null) {
                            if (getVisibility() == 0) {
                                this.O3.P1();
                            }
                            this.F = 1.0f;
                            s2();
                            kubVar.setScaleX(1.0f);
                            kubVar.setVisibility(0);
                            z2(1);
                        }
                        if (xx1Var4 != null) {
                            ViewPropertyAnimator viewPropertyAnimator3 = this.f2;
                            if (viewPropertyAnimator3 != null) {
                                viewPropertyAnimator3.cancel();
                                this.f2 = null;
                            }
                            this.k2 = 1.0f;
                            xx1Var4.setAlpha(1.0f);
                            xx1Var4.setScaleX(1.0f);
                            xx1Var4.setScaleY(1.0f);
                        }
                        this.A2 = false;
                        zz1 zz1Var3 = this.O3;
                        if (zz1Var3 != null && zz1Var3.b0()) {
                            h0();
                        }
                        if (this.y2 != null) {
                            zz1 zz1Var4 = this.O3;
                            if (zz1Var4 != null && zz1Var4.b0()) {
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
                        if (kubVar != null) {
                            if (kubVar.getVisibility() != 0) {
                                kubVar.setVisibility(0);
                                this.F = 0.0f;
                                s2();
                                kubVar.setScaleX(0.0f);
                            }
                            this.h3 = new AnimatorSet();
                            ArrayList arrayList3 = new ArrayList();
                            arrayList3.add(ObjectAnimator.ofFloat(kubVar, sx1Var, 1.0f));
                            arrayList3.add(ObjectAnimator.ofFloat(kubVar, (Property<kub, Float>) property, 1.0f));
                            w02 w02Var4 = this.K7;
                            if (w02Var4 != null) {
                                w02Var4.e(0, false, true);
                            }
                            if (xx1Var4 != null) {
                                ViewPropertyAnimator viewPropertyAnimator4 = this.f2;
                                if (viewPropertyAnimator4 != null) {
                                    viewPropertyAnimator4.cancel();
                                    this.f2 = null;
                                }
                                this.k2 = 1.0f;
                                arrayList3.add(ObjectAnimator.ofFloat(xx1Var4, (Property<xx1, Float>) property3, 1.0f));
                                arrayList3.add(ObjectAnimator.ofFloat(xx1Var4, (Property<xx1, Float>) property, 1.0f));
                                arrayList3.add(ObjectAnimator.ofFloat(xx1Var4, (Property<xx1, Float>) property2, 1.0f));
                            }
                            zz1 zz1Var5 = this.O3;
                            boolean z10 = zz1Var5 != null && zz1Var5.b0();
                            this.A2 = false;
                            if (z10) {
                                h0();
                            }
                            ey1 ey1Var3 = this.y2;
                            if (ey1Var3 != null) {
                                if (z10) {
                                    ey1Var3.setVisibility(0);
                                    this.y2.setTag(1);
                                    this.y2.setPivotX(ol.M(44.0f));
                                    arrayList3.add(ObjectAnimator.ofFloat(this.y2, (Property<ey1, Float>) property3, 1.0f));
                                    arrayList3.add(ObjectAnimator.ofFloat(this.y2, (Property<ey1, Float>) property, 1.0f));
                                    arrayList3.add(n(0.0f));
                                    ImageView imageView7 = this.x2;
                                    if (imageView7 != null && imageView7.getVisibility() == 0) {
                                        imageView7.setVisibility(8);
                                    }
                                } else {
                                    ey1Var3.setAlpha(1.0f);
                                    this.y2.setScaleX(1.0f);
                                    this.y2.setScaleY(1.0f);
                                    this.y2.setTranslationX(0.0f);
                                }
                            }
                            this.h3.playTogether(arrayList3);
                            this.h3.setDuration(100L);
                            this.h3.addListener(new rx1(this, (byte) 9));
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
                        bw1 bw1Var = this.E3;
                        TLRPC.Chat f5 = bw1Var == null ? null : bw1Var.f();
                        TLRPC.UserFull userFull = bw1Var == null ? this.L : bw1Var.t8;
                        if (f5 != null) {
                            if (!ne2.v(f5)) {
                                if (!ne2.s(f5)) {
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
                            arrayList4.add(ObjectAnimator.ofFloat(by1Var, (Property<by1, Float>) property, fArr13));
                            float[] fArr14 = new float[i2];
                            fArr14[0] = 1.0f;
                            arrayList4.add(ObjectAnimator.ofFloat(by1Var, (Property<by1, Float>) property2, fArr14));
                            float[] fArr15 = new float[i2];
                            fArr15[0] = f;
                            arrayList4.add(ObjectAnimator.ofFloat(by1Var, (Property<by1, Float>) property3, fArr15));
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
                                xx1 xx1Var11 = this.T0;
                                if (xx1Var11 != null && xx1Var11.getVisibility() == 0) {
                                    xx1 xx1Var12 = this.T0;
                                    float[] fArr19 = new float[i2];
                                    fArr19[0] = 0.1f;
                                    arrayList4.add(ObjectAnimator.ofFloat(xx1Var12, (Property<xx1, Float>) property, fArr19));
                                    xx1 xx1Var13 = this.T0;
                                    float[] fArr20 = new float[i2];
                                    fArr20[0] = 0.1f;
                                    arrayList4.add(ObjectAnimator.ofFloat(xx1Var13, (Property<xx1, Float>) property2, fArr20));
                                    xx1 xx1Var14 = this.T0;
                                    float[] fArr21 = new float[i2];
                                    fArr21[0] = 0.0f;
                                    arrayList4.add(ObjectAnimator.ofFloat(xx1Var14, (Property<xx1, Float>) property3, fArr21));
                                } else if (d02Var.getVisibility() == 0) {
                                    float[] fArr22 = new float[i2];
                                    fArr22[0] = 0.1f;
                                    arrayList4.add(ObjectAnimator.ofFloat(d02Var, (Property<d02, Float>) property, fArr22));
                                    float[] fArr23 = new float[i2];
                                    fArr23[0] = 0.1f;
                                    arrayList4.add(ObjectAnimator.ofFloat(d02Var, (Property<d02, Float>) property2, fArr23));
                                    float[] fArr24 = new float[i2];
                                    fArr24[0] = 0.0f;
                                    arrayList4.add(ObjectAnimator.ofFloat(d02Var, (Property<d02, Float>) property3, fArr24));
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
                            this.g3.addListener(new rx1(this, (byte) 10));
                            this.g3.start();
                        }
                        i2 = 1;
                        float[] fArr132 = new float[i2];
                        fArr132[0] = 1.0f;
                        arrayList4.add(ObjectAnimator.ofFloat(by1Var, (Property<by1, Float>) property, fArr132));
                        float[] fArr142 = new float[i2];
                        fArr142[0] = 1.0f;
                        arrayList4.add(ObjectAnimator.ofFloat(by1Var, (Property<by1, Float>) property2, fArr142));
                        float[] fArr152 = new float[i2];
                        fArr152[0] = f;
                        arrayList4.add(ObjectAnimator.ofFloat(by1Var, (Property<by1, Float>) property3, fArr152));
                        if (imageView4.getVisibility() != 0) {
                        }
                        this.g3.playTogether(arrayList4);
                        this.g3.setDuration(150L);
                        this.g3.addListener(new rx1(this, (byte) 10));
                        this.g3.start();
                    }
                }
            } else if (!z6) {
                d02Var.setScaleX(0.1f);
                d02Var.setScaleY(0.1f);
                d02Var.setAlpha(0.0f);
                setSlowModeButtonVisible(false);
                getSendButtonInternal().setScaleX(0.1f);
                getSendButtonInternal().setScaleY(0.1f);
                getSendButtonInternal().setAlpha(0.0f);
                getSendButtonInternal().setVisibility(8);
                imageView4.setScaleX(0.1f);
                imageView4.setScaleY(0.1f);
                imageView4.setAlpha(0.0f);
                imageView4.setVisibility(8);
                by1Var.setScaleX(0.1f);
                by1Var.setScaleY(0.1f);
                by1Var.setAlpha(0.0f);
                aVar2.setVisibility(8);
                b0();
                this.T0.setScaleX(1.0f);
                this.T0.setScaleY(1.0f);
                this.T0.setAlpha(1.0f);
                this.T0.setVisibility(0);
                if (kubVar != null) {
                    if (getVisibility() == 0) {
                        this.O3.P1();
                    }
                    kubVar.setVisibility(0);
                    z2(1);
                }
                this.A2 = false;
                zz1 zz1Var6 = this.O3;
                boolean z11 = zz1Var6 != null && zz1Var6.b0();
                if (z11) {
                    h0();
                }
                ey1 ey1Var4 = this.y2;
                if (ey1Var4 != null) {
                    if (z11) {
                        ey1Var4.setVisibility(0);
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
                if (kubVar != null && !this.l3) {
                    kubVar.setVisibility(0);
                    this.h3 = new AnimatorSet();
                    ArrayList arrayList5 = new ArrayList();
                    arrayList5.add(ObjectAnimator.ofFloat(kubVar, sx1Var, 1.0f));
                    arrayList5.add(ObjectAnimator.ofFloat(kubVar, (Property<kub, Float>) property, 1.0f));
                    w02 w02Var5 = this.K7;
                    if (w02Var5 != null) {
                        w02Var5.e(0, false, true);
                    }
                    if (xx1Var4 != null) {
                        ViewPropertyAnimator viewPropertyAnimator5 = this.f2;
                        if (viewPropertyAnimator5 != null) {
                            viewPropertyAnimator5.cancel();
                            this.f2 = null;
                        }
                        this.k2 = 1.0f;
                        arrayList5.add(ObjectAnimator.ofFloat(xx1Var4, (Property<xx1, Float>) property3, 1.0f));
                        arrayList5.add(ObjectAnimator.ofFloat(xx1Var4, (Property<xx1, Float>) property, 1.0f));
                        arrayList5.add(ObjectAnimator.ofFloat(xx1Var4, (Property<xx1, Float>) property2, 1.0f));
                    }
                    zz1 zz1Var7 = this.O3;
                    boolean z12 = zz1Var7 != null && zz1Var7.b0();
                    this.A2 = false;
                    if (z12) {
                        h0();
                    }
                    ey1 ey1Var5 = this.y2;
                    if (ey1Var5 != null) {
                        ey1Var5.setScaleY(1.0f);
                        ey1 ey1Var6 = this.y2;
                        if (z12) {
                            ey1Var6.setVisibility(0);
                            this.y2.setTag(1);
                            this.y2.setPivotX(ol.M(44.0f));
                            arrayList5.add(ObjectAnimator.ofFloat(this.y2, (Property<ey1, Float>) property3, 1.0f));
                            arrayList5.add(ObjectAnimator.ofFloat(this.y2, (Property<ey1, Float>) property, 1.0f));
                            arrayList5.add(n(0.0f));
                        } else {
                            ey1Var6.setAlpha(1.0f);
                            this.y2.setScaleX(1.0f);
                            this.y2.setTranslationX(0.0f);
                        }
                    }
                    this.h3.playTogether(arrayList5);
                    this.h3.setDuration(100L);
                    this.h3.addListener(new rx1(this, (byte) 7));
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
                arrayList6.add(ObjectAnimator.ofFloat(this.T0, (Property<xx1, Float>) property, 1.0f));
                arrayList6.add(ObjectAnimator.ofFloat(this.T0, (Property<xx1, Float>) property2, 1.0f));
                arrayList6.add(ObjectAnimator.ofFloat(this.T0, (Property<xx1, Float>) property3, 1.0f));
                if (imageView4.getVisibility() == 0) {
                    arrayList6.add(ObjectAnimator.ofFloat(imageView4, (Property<ImageView, Float>) property, 0.1f));
                    arrayList6.add(ObjectAnimator.ofFloat(imageView4, (Property<ImageView, Float>) property2, 0.1f));
                    arrayList6.add(ObjectAnimator.ofFloat(imageView4, (Property<ImageView, Float>) property3, 0.0f));
                } else if (aVar2.getVisibility() == 0) {
                    arrayList6.add(ObjectAnimator.ofFloat(by1Var, (Property<by1, Float>) property, 0.1f));
                    arrayList6.add(ObjectAnimator.ofFloat(by1Var, (Property<by1, Float>) property2, 0.1f));
                    arrayList6.add(ObjectAnimator.ofFloat(by1Var, (Property<by1, Float>) property3, 0.0f));
                } else if (d02Var.getVisibility() == 0) {
                    arrayList6.add(ObjectAnimator.ofFloat(d02Var, (Property<d02, Float>) property, 0.1f));
                    arrayList6.add(ObjectAnimator.ofFloat(d02Var, (Property<d02, Float>) property2, 0.1f));
                    arrayList6.add(ObjectAnimator.ofFloat(d02Var, (Property<d02, Float>) property3, 0.0f));
                } else {
                    arrayList6.add(ObjectAnimator.ofFloat(getSendButtonInternal(), (Property<View, Float>) property, 0.1f));
                    arrayList6.add(ObjectAnimator.ofFloat(getSendButtonInternal(), (Property<View, Float>) property2, 0.1f));
                    arrayList6.add(ObjectAnimator.ofFloat(getSendButtonInternal(), (Property<View, Float>) property3, 0.0f));
                }
                this.g3.playTogether(arrayList6);
                this.g3.setDuration(250L);
                this.g3.addListener(new rx1(this, (byte) 8));
                this.g3.start();
            }
        } else if (d02Var.getVisibility() != 0) {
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
                if (kubVar != null) {
                    this.h3 = new AnimatorSet();
                    ArrayList arrayList7 = new ArrayList();
                    arrayList7.add(ObjectAnimator.ofFloat(kubVar, sx1Var, 0.0f));
                    arrayList7.add(ObjectAnimator.ofFloat(kubVar, (Property<kub, Float>) property, 0.5f));
                    this.A2 = false;
                    zz1 zz1Var8 = this.O3;
                    boolean z13 = zz1Var8 != null && zz1Var8.b0();
                    if (z13) {
                        h0();
                    }
                    w02 w02Var6 = this.K7;
                    if (w02Var6 != null) {
                        w02Var6.e(0, false, true);
                    }
                    if (xx1Var4 != null) {
                        this.k2 = 0.0f;
                        arrayList7.add(ObjectAnimator.ofFloat(xx1Var4, (Property<xx1, Float>) property3, 0.0f));
                        arrayList7.add(ObjectAnimator.ofFloat(xx1Var4, (Property<xx1, Float>) property, 0.5f));
                        arrayList7.add(ObjectAnimator.ofFloat(xx1Var4, (Property<xx1, Float>) property2, 0.5f));
                    }
                    ey1 ey1Var7 = this.y2;
                    if (ey1Var7 != null) {
                        ey1Var7.setScaleY(1.0f);
                        ey1 ey1Var8 = this.y2;
                        if (z13) {
                            ey1Var8.setVisibility(0);
                            this.y2.setTag(1);
                            this.y2.setPivotX(ol.M(44.0f));
                            arrayList7.add(n(0.0f));
                            arrayList7.add(ObjectAnimator.ofFloat(this.y2, (Property<ey1, Float>) property3, 1.0f));
                            arrayList7.add(ObjectAnimator.ofFloat(this.y2, (Property<ey1, Float>) property, 1.0f));
                        } else {
                            ey1Var8.setTranslationX(0.0f);
                            this.y2.setAlpha(1.0f);
                            this.y2.setScaleX(1.0f);
                        }
                    }
                    this.h3.playTogether(arrayList7);
                    this.h3.setDuration(100L);
                    this.h3.addListener(new rx1(this, (byte) 5));
                    this.h3.start();
                    z2(0);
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
                    arrayList8.add(ObjectAnimator.ofFloat(by1Var, (Property<by1, Float>) property, 0.1f));
                    arrayList8.add(ObjectAnimator.ofFloat(by1Var, (Property<by1, Float>) property2, 0.1f));
                    arrayList8.add(ObjectAnimator.ofFloat(by1Var, (Property<by1, Float>) property3, 0.0f));
                } else {
                    r152 = 0;
                }
                xx1 xx1Var15 = this.T0;
                if (xx1Var15 != null && xx1Var15.getVisibility() == 0) {
                    xx1 xx1Var16 = this.T0;
                    float[] fArr28 = new float[1];
                    fArr28[r152] = 0.1f;
                    arrayList8.add(ObjectAnimator.ofFloat(xx1Var16, (Property<xx1, Float>) property, fArr28));
                    xx1 xx1Var17 = this.T0;
                    float[] fArr29 = new float[1];
                    fArr29[r152] = 0.1f;
                    arrayList8.add(ObjectAnimator.ofFloat(xx1Var17, (Property<xx1, Float>) property2, fArr29));
                    xx1 xx1Var18 = this.T0;
                    float[] fArr30 = new float[1];
                    fArr30[r152] = 0.0f;
                    arrayList8.add(ObjectAnimator.ofFloat(xx1Var18, (Property<xx1, Float>) property3, fArr30));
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
                arrayList8.add(ObjectAnimator.ofFloat(d02Var, (Property<d02, Float>) property, fArr34));
                float[] fArr35 = new float[1];
                fArr35[r152] = 1.0f;
                arrayList8.add(ObjectAnimator.ofFloat(d02Var, (Property<d02, Float>) property2, fArr35));
                float[] fArr36 = new float[1];
                fArr36[r152] = 1.0f;
                arrayList8.add(ObjectAnimator.ofFloat(d02Var, (Property<d02, Float>) property3, fArr36));
                setSlowModeButtonVisible(true);
                this.g3.playTogether(arrayList8);
                this.g3.setDuration(220L);
                this.g3.setInterpolator(j63.h);
                this.g3.addListener(new rx1(this, (byte) 6));
                this.g3.start();
            } else {
                d02Var.setScaleX(1.0f);
                d02Var.setScaleY(1.0f);
                d02Var.setAlpha(1.0f);
                setSlowModeButtonVisible(true);
                by1Var.setScaleX(0.1f);
                by1Var.setScaleY(0.1f);
                by1Var.setAlpha(0.0f);
                aVar2.setVisibility(8);
                getSendButtonInternal().setScaleX(0.1f);
                getSendButtonInternal().setScaleY(0.1f);
                getSendButtonInternal().setAlpha(0.0f);
                getSendButtonInternal().setVisibility(8);
                imageView4.setScaleX(0.1f);
                imageView4.setScaleY(0.1f);
                imageView4.setAlpha(0.0f);
                imageView4.setVisibility(8);
                xx1 xx1Var19 = this.T0;
                if (xx1Var19 == null || xx1Var19.getVisibility() != 0) {
                    i3 = 8;
                } else {
                    this.T0.setScaleX(0.1f);
                    this.T0.setScaleY(0.1f);
                    this.T0.setAlpha(0.0f);
                    i3 = 8;
                    this.T0.setVisibility(8);
                }
                if (kubVar != null) {
                    kubVar.setVisibility(i3);
                    if (this.O3 != null && getVisibility() == 0) {
                        this.O3.R();
                    }
                    z4 = false;
                    z2(0);
                    w02 w02Var7 = this.K7;
                    if (w02Var7 != null) {
                        w02Var7.e(0, false, false);
                    }
                    if (xx1Var4 != null) {
                        this.k2 = 0.0f;
                        xx1Var4.setAlpha(0.0f);
                        xx1Var4.setScaleX(0.5f);
                        xx1Var4.setScaleY(0.5f);
                    }
                } else {
                    z4 = false;
                }
                this.A2 = z4;
                zz1 zz1Var9 = this.O3;
                boolean z14 = zz1Var9 != null && zz1Var9.b0();
                if (z14) {
                    h0();
                }
                ey1 ey1Var9 = this.y2;
                if (ey1Var9 != null) {
                    if (z14) {
                        ey1Var9.setVisibility(0);
                        this.y2.setTag(1);
                    }
                    this.y2.setTranslationX(0.0f);
                    this.y2.setAlpha(1.0f);
                    this.y2.setScaleX(1.0f);
                    this.y2.setScaleY(1.0f);
                }
            }
        }
        dy1Var = dy1Var2;
        z3 = false;
        if (this.l6) {
        }
    }

    public final void Q0() {
        A1();
        this.R3 = null;
        this.Q3 = null;
        this.S3 = null;
        this.T3 = null;
        smc smcVar = this.g1;
        if (smcVar != null) {
            smcVar.a(true);
        }
        fb9 fb9Var = this.i1;
        if (fb9Var != null) {
            fb9Var.setAlpha(1.0f);
            this.i1.setTranslationX(0.0f);
        }
        smc smcVar2 = this.g1;
        if (smcVar2 != null) {
            smcVar2.setAlpha(1.0f);
            this.g1.setTranslationX(0.0f);
        }
        vy1 vy1Var = this.F0;
        if (vy1Var != null) {
            vy1Var.setAlpha(1.0f);
            this.H = 0.0f;
            B2();
            this.F0.requestFocus();
        }
        tx1 tx1Var = this.f1;
        if (tx1Var != null) {
            tx1Var.setVisibility(8);
        }
        Y0();
    }

    public final void Q1(CharSequence charSequence, boolean z) {
        vy1 vy1Var = this.F0;
        if (vy1Var != null) {
            this.G3 = true;
            vy1Var.setText(charSequence);
            this.F0.g(true);
            vy1 vy1Var2 = this.F0;
            vy1Var2.setSelection(vy1Var2.getText().length());
            this.G3 = false;
            zz1 zz1Var = this.O3;
            if (zz1Var != null) {
                zz1Var.L0(this.F0.getText(), true, z);
            }
        }
    }

    public final void R() {
        if (this.V0 != null) {
            Point point = ol.q;
            int i = point.x > point.y ? this.n3 : this.m3;
            int M = ((((this.d2 - ol.m) - ol.n) - ol.M(6.0f)) - org.telegram.ui.ActionBar.a.getCurrentActionBarHeight()) - getHeight();
            if (this.G2 == 2) {
                M = Math.min(M, ol.M(175.0f) + i);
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
                ry1 ry1Var = this.i4;
                if (i2 > M) {
                    ow1 ow1Var = new ow1(this, (byte) 27);
                    this.V0.setLayerType(2, null);
                    if (this.w) {
                        this.x = ow1Var;
                    } else {
                        AnimatorSet animatorSet2 = new AnimatorSet();
                        j9d j9dVar = this.J7;
                        int i3 = this.s4 - i;
                        if (j9dVar != null) {
                            animatorSet2.playTogether(ValueAnimator.ofInt(-i3), ValueAnimator.ofInt(-(this.s4 - i)));
                        } else {
                            animatorSet2.playTogether(ObjectAnimator.ofInt(this, ry1Var, -i3), ObjectAnimator.ofInt(this.V0, ry1Var, -(this.s4 - i)));
                            ((ObjectAnimator) animatorSet2.getChildAnimations().get(0)).addUpdateListener(new sw1(this, (byte) 3));
                        }
                        animatorSet2.setDuration(300L);
                        animatorSet2.setInterpolator(j63.f);
                        animatorSet2.addListener(new v5(this, ow1Var, (byte) 9));
                        this.q4 = animatorSet2;
                        animatorSet2.start();
                    }
                } else {
                    if (this.J7 == null) {
                        this.V0.getLayoutParams().height = this.s4;
                    }
                    this.b2.requestLayout();
                    vy1 vy1Var = this.F0;
                    if (vy1Var != null) {
                        int selectionStart = vy1Var.getSelectionStart();
                        int selectionEnd = this.F0.getSelectionEnd();
                        vy1 vy1Var2 = this.F0;
                        vy1Var2.setText(vy1Var2.getText());
                        this.F0.setSelection(selectionStart, selectionEnd);
                    }
                    AnimatorSet animatorSet3 = new AnimatorSet();
                    j9d j9dVar2 = this.J7;
                    int i4 = this.s4 - i;
                    if (j9dVar2 != null) {
                        animatorSet3.playTogether(ValueAnimator.ofInt(-i4), ValueAnimator.ofInt(-(this.s4 - i)));
                    } else {
                        animatorSet3.playTogether(ObjectAnimator.ofInt(this, ry1Var, -i4), ObjectAnimator.ofInt(this.V0, ry1Var, -(this.s4 - i)));
                        ((ObjectAnimator) animatorSet3.getChildAnimations().get(0)).addUpdateListener(new sw1(this, (byte) 4));
                    }
                    animatorSet3.setDuration(300L);
                    animatorSet3.setInterpolator(j63.f);
                    animatorSet3.addListener(new rx1(this, b));
                    this.q4 = animatorSet3;
                    this.V0.setLayerType(2, null);
                    animatorSet3.start();
                }
                j9d j9dVar3 = this.J7;
                if (j9dVar3 != null) {
                    ((n9d) j9dVar3).h(M);
                }
            }
        }
    }

    public void R0(boolean z) {
        if (this.v2 == null || !this.U3) {
            return;
        }
        hx1 hx1Var = this.W;
        if (hx1Var != null) {
            ol.r(hx1Var);
        }
        this.U3 = false;
        this.V3 = false;
        if (this.W3) {
            this.M7.a(false, z);
        }
    }

    public final void R1(boolean z, boolean z2) {
        this.w3 = z;
        Q(z2);
    }

    public final void S() {
        this.Q7 = C(true);
        t0();
        float C = C(false);
        if (this.P7 != C) {
            this.P7 = C;
            f1(C);
        }
    }

    /* JADX WARN: Code restructure failed: missing block: B:12:0x0041, code lost:
    
        if ((r3.getLineRight(0) + r0) >= ((r5.getWidth() - r5.getPaddingLeft()) - r5.getPaddingRight())) goto L16;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final boolean S0() {
        vy1 vy1Var = this.F0;
        if (vy1Var != null) {
            if (TextUtils.isEmpty(vy1Var.getCaption())) {
                vy1 vy1Var2 = this.F0;
                int M = ol.M(44.0f);
                Layout layout = vy1Var2.getLayout();
                if (layout != null) {
                    if (layout.getLineCount() > 0) {
                        if (layout.getLineCount() <= 1) {
                        }
                    }
                }
            }
        }
        return of6.a0;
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
            int M2 = ol.M(40.0f);
            oda odaVar = this.q0;
            M = M2 + ((odaVar == null || odaVar.getVisibility() != 0) ? 0 : ol.M(18.0f));
        }
        this.I = f7 - (M * f4);
        n79 n79Var = this.h1;
        if (n79Var != null) {
            n79Var.setTranslationX(f7);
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
        tx1 tx1Var = this.p2;
        tx1Var.setTranslationX(f6);
        this.z1 = f3;
        tx1Var.setAlpha((1.0f - this.y1) * f3);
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
            fb9 fb9Var = this.i1;
            if (fb9Var != null) {
                fb9Var.setTranslationX(f8);
                this.i1.invalidate();
            }
        }
        if (this.F0 != null) {
            float S1 = ol.S1(0.88f, 1.0f, f3);
            this.F0.setPivotX(0.0f);
            this.F0.setPivotY(r9.getMeasuredHeight() / 2.0f);
            this.F0.setScaleX(S1);
            this.F0.setScaleY(S1);
            this.F0.setHintRightOffset(ol.V1(f3, ol.M(60.0f), 0));
        }
    }

    public final void T() {
        float f = this.M7.e;
        if (this.v2 != null) {
            float measuredHeight = getMeasuredHeight() - this.L7.f;
            this.v2.setTranslationY(measuredHeight - (r4.getMeasuredHeight() * f));
            this.v2.setVisibility(f > 0.0f ? 0 : 8);
        }
        boolean z = f > 0.0f;
        if (this.i7 != z) {
            tx1 tx1Var = this.o2;
            FrameLayout.LayoutParams layoutParams = (FrameLayout.LayoutParams) tx1Var.getLayoutParams();
            int i = z ? this.v2.getLayoutParams().height : 0;
            layoutParams.topMargin = i;
            layoutParams.topMargin = ol.M(9.0f) + i;
            tx1Var.setLayoutParams(layoutParams);
            this.i7 = z;
            setMinimumHeight(ol.M(44.0f) + (z ? this.v2.getLayoutParams().height : 0));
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
        animatorSet.setInterpolator(j63.g);
        return animatorSet;
    }

    public final void U() {
        bw1 bw1Var = this.E3;
        if (bw1Var != null) {
            gw6.d0(this.R).U1(bw1Var.a(), bw1Var.N5(bw1Var.F5), "", null, null, null, null, 0L, false, true, null);
        }
        setRichDraftPreview(null);
    }

    public final boolean U0() {
        return this.X0 || this.Y0;
    }

    public final void U1(boolean z) {
        int i;
        if (this.U7 == z) {
            return;
        }
        this.U7 = z;
        this.g2.setVisibility(z ? 8 : 0);
        if (z) {
            ol.C2(this.x2);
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
        z2(this.m7);
        Q(false);
    }

    public final void V() {
        ol.u1(this.F0);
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
                this.P1.setInterpolator(j63.g);
                this.P1.start();
                return;
            }
        }
        this.O1 = 0.0f;
        ob2 G0 = G0();
        if (G0 != null) {
            G0.setInputBubbleExtraAlpha(1.0f);
        }
        tx1 tx1Var = this.f1;
        if (tx1Var != null) {
            tx1Var.invalidate();
        }
    }

    public final void W() {
        if (this.m2 != null) {
            return;
        }
        xx1 xx1Var = new xx1(this, getContext(), (byte) 2);
        this.m2 = xx1Var;
        hg9 hg9Var = new hg9(getContext());
        this.J2 = hg9Var;
        xx1Var.setImageDrawable(hg9Var);
        hg9 hg9Var2 = this.J2;
        int i = wtb.Nl;
        PorterDuff.Mode mode = PorterDuff.Mode.MULTIPLY;
        rtb rtbVar = this.K4;
        uub.x(this, hg9Var2, i, rtbVar, mode);
        this.J2.a(R.drawable.input_bot2, false);
        this.m2.setScaleType(ImageView.ScaleType.CENTER);
        xx1 xx1Var2 = this.m2;
        int i2 = wtb.i6;
        uub.R(xx1Var2, wtb.f0(J0(i2), 1, -1), null, uub.M(i2), rtbVar);
        this.m2.setVisibility(8);
        ol.U3(this.m2, false, 0.1f, true, false);
        this.e2.addView(this.m2, 0, sye.o(44, 44));
        this.m2.setOnClickListener(new rw1(this, (byte) 19));
    }

    public final boolean W0() {
        return this.u3 && ChatActivityEnterView.this.j5;
    }

    public final void W1(CharSequence charSequence, boolean z) {
        this.e = charSequence;
        this.f = null;
        y2(z);
    }

    public final void X() {
        if (this.m0 == null) {
            bq0 bq0Var = new bq0(getContext());
            this.m0 = bq0Var;
            bq0Var.setOnClickListener(new rw1(this, (byte) 10));
            this.n2.addView(this.m0, sye.d(-2, 32.0f, 83, 8.0f, 6.0f, 8.0f, 6.0f));
            ol.U3(this.m0, false, 1.0f, true, false);
            bq0 bq0Var2 = this.m0;
            if (!bq0Var2.f) {
                bq0Var2.f = true;
                bq0Var2.h = 1.0f;
                bq0Var2.requestLayout();
                bq0Var2.invalidate();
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
        by1 by1Var = this.c1;
        if (by1Var == null) {
            return;
        }
        this.d1 = z;
        if (z2) {
            SharedPreferences e1 = yg7.e1();
            boolean z3 = false;
            if (uh3.y(this.F3)) {
                TLRPC.Chat M02 = yg7.s1(this.S.a).M0(Long.valueOf(-this.F3));
                if (ne2.T(M02) && !M02.megagroup) {
                    z3 = true;
                }
            }
            e1.edit().putBoolean(z3 ? "currentModeVideoChannel" : "currentModeVideo", z).apply();
        }
        by1Var.j(this.d1 ? h02.b : h02.a, z2);
        by1Var.setContentDescription(of6.M0(this.d1 ? 2131754731 : 2131754729, null));
        if (k0()) {
            M0 = of6.M0(2131754870, null);
        } else {
            M0 = of6.M0(this.d1 ? 2131754731 : 2131754729, null);
        }
        this.a1.setContentDescription(M0);
        m0();
        b02 b02Var = this.a2;
        if (b02Var != null) {
            b02Var.d(k0());
        }
        by1Var.sendAccessibilityEvent(8);
    }

    public final void Y() {
        if (this.c0 != null) {
            return;
        }
        NumberTextView numberTextView = new NumberTextView(getContext());
        this.c0 = numberTextView;
        numberTextView.setVisibility(8);
        this.c0.setTextSize(15);
        this.c0.setTextColor(J0(wtb.y6));
        this.c0.setTypeface(ol.o());
        this.c0.setCenterAlign(true);
        addView(this.c0, Math.min(2, getChildCount()), sye.d(44, 20.0f, 85, 3.0f, 0.0f, 0.0f, 44.0f));
    }

    public final void Y1(s87 s87Var, qv1 qv1Var, s87 s87Var2) {
        s87 s87Var3;
        bw1 bw1Var = this.E3;
        boolean z = (bw1Var == null || !bw1Var.U7() || this.J3 == s87Var2) ? false : true;
        if (s87Var != null) {
            if (this.L3 == null && (s87Var3 = this.b3) != this.I3) {
                this.L3 = s87Var3;
            }
            this.I3 = s87Var;
            this.K3 = qv1Var;
            this.J3 = s87Var2;
            if (bw1Var == null || !bw1Var.x4 || bw1Var.m4 != s87Var) {
                K1(s87Var, true, true);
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
        zz1 zz1Var = this.O3;
        TL_stories.StoryItem E0 = zz1Var != null ? zz1Var.E0() : null;
        MediaController y = MediaController.y();
        s87 threadMessage = getThreadMessage();
        y.r1 = s87Var;
        y.s1 = threadMessage;
        y.t1 = E0;
        y2(z);
    }

    public final void Z(boolean z) {
        if (this.u2 != null) {
            return;
        }
        dy1 dy1Var = new dy1(this, getContext(), this.K4);
        this.u2 = dy1Var;
        dy1Var.setContentDescription(of6.M0(2131751231, null));
        if (z) {
            d5f.a(this.u2);
        }
        this.o2.addView(this.u2, sye.e(44, 44, 85));
    }

    public final boolean Z0() {
        return c() || this.O7.f;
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
                this.w0.addListener(new qx1(this, z2, b));
                this.w0.setDuration(220L);
                this.w0.setInterpolator(j63.f);
                this.w0.start();
            } else {
                this.x0 = z2 ? 1.0f : 0.0f;
                oz1 oz1Var = this.V0;
                if (oz1Var != null) {
                    oz1Var.Z();
                }
            }
        }
        this.G2 = i;
    }

    @Override // tkb
    public final boolean a() {
        cp3 cp3Var = this.j1;
        return cp3Var != null && cp3Var.s();
    }

    public final void a0() {
        oz1 oz1Var = this.V0;
        if (oz1Var != null && oz1Var.d1 != xgc.t0) {
            this.c2.removeView(oz1Var);
            oz1Var = null;
            this.V0 = null;
        }
        if (oz1Var != null) {
            return;
        }
        oz1 oz1Var2 = new oz1(this, this.E3, this.x3, getContext(), this.S2, this.b2, this.j6, this.K4, this.U0, this.J7 != null);
        this.V0 = oz1Var2;
        oz1Var2.w0 = true;
        if (!this.j6) {
            oz1Var2.updateColors();
        }
        this.V0.I(true, this.y3, this.z3, true);
        this.V0.setVisibility(8);
        this.V0.setShowing(false);
        if (this.J7 != null) {
            oz1 oz1Var3 = this.V0;
            oz1Var3.x0 = false;
            oz1Var3.setShouldDrawBackground(false);
            this.V0.W0 = true;
        }
        this.V0.setDelegate(new sz1(this));
        this.V0.setDragListener(new cjc(this));
        oz1 oz1Var4 = this.V0;
        if (oz1Var4 != null) {
            oz1Var4.K(-this.F3, !this.A0, !this.b);
        }
        w();
        K();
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
            zz1 zz1Var = this.O3;
            if (zz1Var != null) {
                zz1Var.Y0();
            }
            Point point = ol.q;
            final int i = point.x > point.y ? this.n3 : this.m3;
            AnimatorSet animatorSet = this.q4;
            if (animatorSet != null) {
                animatorSet.cancel();
                this.q4 = null;
            }
            boolean z5 = this.o4;
            byte b2 = 3;
            bo boVar = this.z4;
            byte b3 = 2;
            ry1 ry1Var = this.i4;
            final byte b4 = 0;
            osa osaVar = this.b2;
            if (z5) {
                if (z4) {
                    ds7.e().k(ds7.j1, 1);
                }
                int height = osaVar.getHeight();
                this.d2 = height;
                int M = ((((height - ol.m) - ol.n) - ol.M(6.0f)) - org.telegram.ui.ActionBar.a.getCurrentActionBarHeight()) - getHeight();
                this.s4 = M;
                if (this.G2 == 2) {
                    this.s4 = Math.min(M, ol.M(175.0f) + i);
                }
                if (this.J7 == null) {
                    this.V0.getLayoutParams().height = this.s4;
                }
                osaVar.requestLayout();
                if (this.j6) {
                    osaVar.setForeground(new yb1(this));
                }
                vy1 vy1Var = this.F0;
                if (vy1Var != null) {
                    int selectionStart = vy1Var.getSelectionStart();
                    int selectionEnd = this.F0.getSelectionEnd();
                    vy1 vy1Var2 = this.F0;
                    vy1Var2.setText(vy1Var2.getText());
                    this.F0.setSelection(selectionStart, selectionEnd);
                }
                if (z2) {
                    AnimatorSet animatorSet2 = new AnimatorSet();
                    j9d j9dVar = this.J7;
                    int i2 = this.s4 - i;
                    if (j9dVar != null) {
                        animatorSet2.playTogether(ValueAnimator.ofInt(-i2), ValueAnimator.ofInt(-(this.s4 - i)), ObjectAnimator.ofFloat(this.u4, "animationProgress", 1.0f));
                    } else {
                        animatorSet2.playTogether(ObjectAnimator.ofInt(this, ry1Var, -i2), ObjectAnimator.ofInt(this.V0, ry1Var, -(this.s4 - i)), ObjectAnimator.ofFloat(this.u4, "animationProgress", 1.0f));
                    }
                    animatorSet2.setDuration(300L);
                    animatorSet2.setInterpolator(j63.f);
                    if (this.J7 == null) {
                        ((ObjectAnimator) animatorSet2.getChildAnimations().get(0)).addUpdateListener(new ValueAnimator.AnimatorUpdateListener(this) { // from class: fx1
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
                                        int i4 = ChatActivityEnterView.Y7;
                                        chatActivityEnterView.r4 = Math.abs(chatActivityEnterView.getTranslationY() / (-(chatActivityEnterView.s4 - i3)));
                                        chatActivityEnterView.b2.invalidate();
                                        break;
                                    default:
                                        int i5 = ChatActivityEnterView.Y7;
                                        chatActivityEnterView.r4 = chatActivityEnterView.getTranslationY() / (-(chatActivityEnterView.s4 - i3));
                                        chatActivityEnterView.b2.invalidate();
                                        break;
                                }
                            }
                        });
                    }
                    animatorSet2.addListener(new rx1(this, b3));
                    this.q4 = animatorSet2;
                    this.V0.setLayerType(2, null);
                    boVar.d();
                    this.r4 = 0.0f;
                    osaVar.invalidate();
                    animatorSet2.start();
                } else {
                    this.r4 = 1.0f;
                    if (this.J7 == null) {
                        setTranslationY(-(this.s4 - i));
                        this.V0.setTranslationY(-(this.s4 - i));
                    }
                    AnimatedArrowDrawable animatedArrowDrawable = this.u4;
                    if (animatedArrowDrawable != null) {
                        animatedArrowDrawable.setAnimationProgress(1.0f);
                    }
                }
                j9d j9dVar2 = this.J7;
                if (j9dVar2 != null) {
                    ((n9d) j9dVar2).h(this.s4);
                }
            } else {
                if (z4) {
                    ds7.e().k(ds7.k1, 1);
                }
                if (z2) {
                    this.p4 = true;
                    AnimatorSet animatorSet3 = new AnimatorSet();
                    if (this.J7 != null) {
                        animatorSet3.playTogether(ValueAnimator.ofInt(0), ValueAnimator.ofInt(0), ObjectAnimator.ofFloat(this.u4, "animationProgress", 0.0f));
                    } else {
                        animatorSet3.playTogether(ObjectAnimator.ofInt(this, ry1Var, 0), ObjectAnimator.ofInt(this.V0, ry1Var, 0), ObjectAnimator.ofFloat(this.u4, "animationProgress", 0.0f));
                    }
                    animatorSet3.setDuration(300L);
                    animatorSet3.setInterpolator(j63.f);
                    if (this.J7 == null) {
                        ((ObjectAnimator) animatorSet3.getChildAnimations().get(0)).addUpdateListener(new ValueAnimator.AnimatorUpdateListener(this) { // from class: fx1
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
                                        int i4 = ChatActivityEnterView.Y7;
                                        chatActivityEnterView.r4 = Math.abs(chatActivityEnterView.getTranslationY() / (-(chatActivityEnterView.s4 - i3)));
                                        chatActivityEnterView.b2.invalidate();
                                        break;
                                    default:
                                        int i5 = ChatActivityEnterView.Y7;
                                        chatActivityEnterView.r4 = chatActivityEnterView.getTranslationY() / (-(chatActivityEnterView.s4 - i3));
                                        chatActivityEnterView.b2.invalidate();
                                        break;
                                }
                            }
                        });
                    }
                    animatorSet3.addListener(new pn(this, i, b2));
                    this.r4 = 1.0f;
                    osaVar.invalidate();
                    this.q4 = animatorSet3;
                    this.V0.setLayerType(2, null);
                    boVar.d();
                    animatorSet3.start();
                } else {
                    this.r4 = 0.0f;
                    if (this.J7 == null) {
                        setTranslationY(0.0f);
                        this.V0.setTranslationY(0.0f);
                        this.V0.getLayoutParams().height = i;
                    }
                    osaVar.requestLayout();
                    osaVar.setForeground(null);
                    osaVar.setWillNotDraw(false);
                    AnimatedArrowDrawable animatedArrowDrawable2 = this.u4;
                    if (animatedArrowDrawable2 != null) {
                        animatedArrowDrawable2.setAnimationProgress(0.0f);
                    }
                }
                j9d j9dVar3 = this.J7;
                if (j9dVar3 != null) {
                    ((n9d) j9dVar3).h(i);
                }
            }
            xx1 xx1Var = this.T0;
            if (xx1Var != null) {
                if (this.o4) {
                    xx1Var.setContentDescription(of6.M0(2131754889, "AccDescrCollapsePanel"));
                } else {
                    xx1Var.setContentDescription(of6.M0(2131754879, "AccDescrExpandPanel"));
                }
            }
        }
    }

    @Override // otb
    public final void addColorKeys(HashSet hashSet) {
        hashSet.add(Integer.valueOf(wtb.Je));
        hashSet.add(Integer.valueOf(wtb.Vf));
        hashSet.add(Integer.valueOf(wtb.p7));
        hashSet.add(Integer.valueOf(wtb.y6));
        hashSet.add(Integer.valueOf(wtb.Tf));
        hashSet.add(Integer.valueOf(wtb.Sf));
        hashSet.add(Integer.valueOf(wtb.Pe));
    }

    @Override // jab
    public final boolean b() {
        bw1 bw1Var = this.E3;
        return bw1Var != null && bw1Var.M4();
    }

    public final void b0() {
        if (this.T0 != null) {
            return;
        }
        xx1 xx1Var = new xx1(this, getContext(), (byte) 3);
        this.T0 = xx1Var;
        xx1Var.setScaleType(ImageView.ScaleType.CENTER);
        xx1 xx1Var2 = this.T0;
        AnimatedArrowDrawable animatedArrowDrawable = new AnimatedArrowDrawable(J0(wtb.Nl), false);
        this.u4 = animatedArrowDrawable;
        xx1Var2.setImageDrawable(animatedArrowDrawable);
        this.T0.setVisibility(8);
        this.T0.setScaleX(0.1f);
        this.T0.setScaleY(0.1f);
        this.T0.setAlpha(0.0f);
        xx1 xx1Var3 = this.T0;
        int i = wtb.i6;
        uub.R(xx1Var3, wtb.f0(J0(i), 1, -1), null, uub.M(i), this.K4);
        this.p2.addView(this.T0, sye.e(44, 44, 85));
        this.T0.setOnClickListener(new rw1(this, (byte) 9));
        this.T0.setContentDescription(of6.M0(2131754879, "AccDescrExpandPanel"));
    }

    public final void b1(TLRPC.Document document, String str, o87 o87Var, boolean z, int i, int i2, Object obj, Long l, boolean z2) {
        if (this.H0 > 0 && !c()) {
            zz1 zz1Var = this.O3;
            if (zz1Var != null) {
                d02 d02Var = this.G0;
                zz1Var.a1(d02Var, ((tra) d02Var.c).getText(), true);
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
        zz1 zz1Var2 = this.O3;
        TL_stories.StoryItem E0 = zz1Var2 != null ? zz1Var2.E0() : null;
        cda B = cda.B(this.R);
        long j = this.F3;
        s87 s87Var = this.I3;
        s87 threadMessage = getThreadMessage();
        qv1 qv1Var = this.K3;
        boolean z3 = obj instanceof TLRPC.TL_messages_stickerSet;
        bw1 bw1Var = this.E3;
        B.t0(document, str, j, s87Var, threadMessage, E0, qv1Var, o87Var, z, i, i2, z3, obj, bw1Var != null ? bw1Var.X6() : null, l.longValue(), getSendMonoForumPeerId(), getSendMessageSuggestionParams());
        zz1 zz1Var3 = this.O3;
        if (zz1Var3 != null) {
            zz1Var3.w(null, true, i, 0, 0L);
        }
        if (z2) {
            setFieldText("");
        }
        gw6.d0(this.R).d(0, obj, document, (int) (System.currentTimeMillis() / 1000), false);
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
            if (!z && !this.U7) {
                return;
            }
            if (imageView == null) {
                ImageView imageView2 = new ImageView(getContext());
                this.l2 = imageView2;
                imageView2.setScaleType(ImageView.ScaleType.CENTER);
                ImageView imageView3 = this.l2;
                int i = wtb.Nl;
                PorterDuff.Mode mode = PorterDuff.Mode.MULTIPLY;
                rtb rtbVar = this.K4;
                uub.s(imageView3, i, rtbVar, mode);
                this.l2.setImageResource(R.drawable.input_suggest_paid_24);
                ImageView imageView4 = this.l2;
                int i2 = wtb.i6;
                uub.R(imageView4, wtb.f0(J0(i2), 1, -1), null, uub.M(i2), rtbVar);
                if (this.U7) {
                    this.l2.setTranslationX(ol.M(42.0f));
                    this.o2.addView(this.l2, sye.d(44, 44.0f, 85, 0.0f, 0.0f, 50.0f, 0.0f));
                } else {
                    this.e2.addView(this.l2, 0, sye.o(44, 44));
                }
                this.l2.setOnClickListener(new rw1(this, b));
                this.l2.setContentDescription(of6.M0(2131754917, null));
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
            if (this.U7) {
                this.l2.setVisibility(0);
            }
            ValueAnimator ofFloat = ValueAnimator.ofFloat(this.l2.getAlpha(), f2);
            this.n5 = ofFloat;
            ofFloat.addUpdateListener(new sw1(this, (byte) 10));
            this.n5.addListener(new qx1(this, z, b));
            this.n5.setDuration(220L);
            this.n5.setInterpolator(j63.h);
            this.n5.start();
        } else {
            this.l2.setScaleX(f);
            this.l2.setScaleY(f);
            this.l2.setAlpha(f2);
            if (this.U7) {
                this.l2.setVisibility(z ? 0 : 8);
            }
        }
        z2(this.m7);
        if (z3) {
            Q(true);
        }
    }

    @Override // jab
    public final boolean c() {
        bw1 bw1Var = this.E3;
        return bw1Var != null && bw1Var.W7();
    }

    public final void c0() {
        if (this.F0 != null) {
            return;
        }
        Context context = getContext();
        rtb rtbVar = this.K4;
        vy1 vy1Var = new vy1(this, context, rtbVar);
        this.F0 = vy1Var;
        int i = Build.VERSION.SDK_INT;
        byte b = 0;
        if (i >= 28) {
            vy1Var.setFallbackLineSpacing(false);
        }
        if (i >= 35) {
            this.F0.setLocalePreferredLineHeightForMinimumUsed(false);
        }
        this.F0.setDelegate(new gx1(this));
        bw1 bw1Var = this.E3;
        if (bw1Var == null || bw1Var.getParentLayout() == null || !((ActionBarLayout) bw1Var.getParentLayout()).b) {
            this.F0.setWindowView(this.D3.getWindow().getDecorView());
        } else {
            this.F0.setWindowView(bw1Var.getParentLayout().getWindow().getDecorView());
        }
        TLRPC.EncryptedChat encryptedChat = bw1Var != null ? bw1Var.h : null;
        this.F0.setAllowTextEntitiesIntersection(p2());
        String string = Settings.Secure.getString(getContext().getContentResolver(), "default_input_method");
        int i2 = ((string == null || !string.startsWith("com.samsung")) && encryptedChat != null) ? 285212672 : TLObject.FLAG_28;
        this.F0.setIncludeFontPadding(false);
        this.F0.setImeOptions(i2);
        vy1 vy1Var2 = this.F0;
        int inputType = vy1Var2.getInputType() | 147456;
        this.a = inputType;
        vy1Var2.setInputType(inputType);
        y2(false);
        this.F0.setSingleLine(false);
        this.F0.setMaxLines(6);
        this.F0.setTextSize(1, 18.0f);
        this.F0.setGravity(80);
        this.F0.setPadding(0, ol.M(9.0f), 0, ol.M(10.0f));
        this.F0.setBackgroundDrawable(null);
        uub.X(this.F0, wtb.Le, rtbVar);
        uub.G(this.F0, wtb.Yc, rtbVar);
        uub.C(this.F0, wtb.lg, rtbVar);
        vy1 vy1Var3 = this.F0;
        int i3 = wtb.Me;
        uub.A(vy1Var3, i3, rtbVar);
        uub.D(this.F0, i3, rtbVar);
        uub.v(this.F0, wtb.Ne, rtbVar);
        uub.y(this.F0, wtb.mg, rtbVar);
        vy1 vy1Var4 = this.F0;
        boolean z = this.L4;
        FrameLayout.LayoutParams d = sye.d(-1, -2.0f, 80, 52.0f, 0.0f, z ? 50.0f : 2.0f, 1.5f);
        tx1 tx1Var = this.n2;
        tx1Var.addView(vy1Var4, 1, d);
        ip9 ip9Var = new ip9(this.R, rtbVar, getContext());
        this.r2 = ip9Var;
        ip9Var.setAllowActions(false);
        this.r2.setMaxHeight(ol.M(150.0f));
        this.r2.setMinHeight(ol.M(88.0f));
        this.r2.setVisibility(8);
        this.r2.setPadding(ol.M(8.0f), ol.M(9.0f), ol.M(8.0f), ol.M(10.0f));
        this.r2.setOnClickListener(new rw1(this, (byte) 13));
        tx1Var.addView(this.r2, 2, sye.d(-1, -2.0f, 80, 44.0f, 0.0f, (z ? 50 : 2) - 8, 1.5f));
        this.F0.setOnKeyListener(new wy1(this));
        this.F0.setOnEditorActionListener(new xy1(this, b));
        this.F0.addTextChangedListener(new yy1(this));
        this.F0.addTextChangedListener(new zy1(this));
        this.F0.addTextChangedListener(new ni());
        this.F0.setEnabled(this.t6);
        ArrayList arrayList = this.s6;
        if (arrayList != null) {
            int size = arrayList.size();
            int i4 = 0;
            while (i4 < size) {
                Object obj = arrayList.get(i4);
                i4++;
                this.F0.addTextChangedListener((TextWatcher) obj);
            }
            this.s6.clear();
        }
        y2(false);
        H2(bw1Var != null && bw1Var.getFragmentBeginToShow());
        if (bw1Var != null) {
            bw1Var.H4(false, false);
        }
        z2(this.m7);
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
        s87 s87Var;
        s87 s87Var2;
        boolean v0;
        s87 s87Var3;
        zz1 zz1Var;
        bw1 bw1Var;
        boolean z2 = this.I3 != null && (bw1Var = this.E3) != null && bw1Var.x4 && bw1Var.c() == ((long) this.I3.e1());
        if (this.I3 == null || z2) {
            int i = this.R;
            long j = this.F3;
            if (j > 0) {
                z = lhc.w(yg7.s1(i).X1(Long.valueOf(j)));
            } else {
                yg7.s1(i).M0(Long.valueOf(-j));
                z = false;
            }
            if (!z) {
                s87Var = uh3.y(this.F3) ? this.b3 : null;
                s87Var2 = this.I3;
                if (s87Var2 != null || z2) {
                    s87Var2 = this.b3;
                }
                v0 = v0(keyboardButton, s87Var, s87Var2, null);
                if (this.I3 != null || z2) {
                    s87Var3 = this.b3;
                    if (s87Var3 != null && s87Var3.k.reply_markup.single_use) {
                        if (v0) {
                            i2(0, 0, true, true);
                        } else {
                            p1();
                        }
                        yg7.s1(this.R).Y3.edit().putInt("answered_" + getTopicKeyString(), this.b3.e1()).commit();
                    }
                } else {
                    p1();
                    K1(this.L3, true, false);
                }
                zz1Var = this.O3;
                if (zz1Var == null) {
                    zz1Var.w(null, true, 0, 0, 0L);
                    return;
                }
                return;
            }
        }
        s87Var = this.I3;
        s87Var2 = this.I3;
        if (s87Var2 != null) {
        }
        s87Var2 = this.b3;
        v0 = v0(keyboardButton, s87Var, s87Var2, null);
        if (this.I3 != null) {
        }
        s87Var3 = this.b3;
        if (s87Var3 != null) {
            if (v0) {
            }
            yg7.s1(this.R).Y3.edit().putInt("answered_" + getTopicKeyString(), this.b3.e1()).commit();
        }
        zz1Var = this.O3;
        if (zz1Var == null) {
        }
    }

    public final void c2(boolean z, boolean z2) {
        euc eucVar;
        if (!this.J1 || (eucVar = this.S1) == null) {
            this.T1 = false;
            return;
        }
        if (this.T1 == z && z2) {
            return;
        }
        this.T1 = z;
        fb9 fb9Var = this.i1;
        if (fb9Var != null) {
            eucVar.c(Math.round(Math.max(1.0f, (fb9Var.w - fb9Var.s) * fb9Var.r)));
        }
        if (z) {
            ol.r(this.W1);
        } else if (this.S1.c.hasFocus()) {
            ol.u1(this.S1.c);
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
            this.V1.setInterpolator(j63.h);
            this.V1.start();
        } else {
            u(f);
        }
        L2();
        l lVar = this.D2;
        if (lVar != null) {
            lVar.invalidate();
        }
    }

    @Override // tkb
    public final void d(TextWatcher textWatcher) {
        vy1 vy1Var = this.F0;
        if (vy1Var != null) {
            vy1Var.addTextChangedListener(textWatcher);
            return;
        }
        ArrayList arrayList = this.s6;
        if (arrayList == null) {
            arrayList = new ArrayList();
            this.s6 = arrayList;
        }
        arrayList.add(textWatcher);
    }

    public final void d0() {
        if (this.f1 != null) {
            return;
        }
        tx1 tx1Var = new tx1(this, getContext(), (byte) 3);
        this.f1 = tx1Var;
        byte b = 0;
        tx1Var.setVisibility(this.Q3 == null ? 8 : 0);
        this.f1.setFocusable(true);
        this.f1.setFocusableInTouchMode(true);
        this.f1.setClickable(true);
        this.n2.addView(this.f1, sye.e(-1, 44, 80));
        n79 n79Var = new n79(getContext());
        this.h1 = n79Var;
        n79Var.setScaleType(ImageView.ScaleType.CENTER);
        this.h1.f(R.raw.chat_audio_record_delete_2, 28, 28, null);
        this.h1.getAnimatedDrawable().p0 = true;
        this.E5 = this.h1.getAnimatedDrawable();
        E2();
        this.h1.setContentDescription(of6.M0(2131751555, "Delete"));
        n79 n79Var2 = this.h1;
        int i = wtb.i6;
        eg0 f0 = wtb.f0(J0(i), 1, -1);
        qub M = uub.M(i);
        rtb rtbVar = this.K4;
        uub.R(n79Var2, f0, null, M, rtbVar);
        this.f1.addView(this.h1, sye.c(44.0f, 44));
        this.h1.setOnClickListener(new rw1(this, (byte) 18));
        smc smcVar = new smc(getContext());
        this.g1 = smcVar;
        smcVar.setVisibility(4);
        smc smcVar2 = this.g1;
        smcVar2.T = !this.j6;
        smcVar2.setRoundFrames(true);
        this.g1.setDelegate(new gy1(this, b));
        this.f1.addView(this.g1, sye.d(-1, -1.0f, 19, 56.0f, 0.0f, 8.0f, 0.0f));
        Context context = getContext();
        qmc qmcVar = new qmc(context);
        TextPaint textPaint = new TextPaint(1);
        qmcVar.d = textPaint;
        qmcVar.e = -1L;
        textPaint.setTextSize(ol.M(14.0f));
        qmcVar.b = context.getDrawable(R.drawable.tooltip_arrow);
        qmcVar.a = wtb.b0(ol.M(5.0f), wtb.w0(null, wtb.hg, false));
        qmcVar.b();
        qmcVar.setTime(0);
        this.g1.setTimeHintView(qmcVar);
        this.b2.addView(qmcVar, sye.d(-1, -2.0f, 80, 0.0f, 0.0f, 0.0f, 52.0f));
        fb9 fb9Var = new fb9(getContext(), rtbVar);
        this.i1 = fb9Var;
        this.f1.addView(fb9Var, sye.d(-1, 32.0f, 19, 44.0f, 0.0f, 4.0f, 0.0f));
        z2(this.m7);
    }

    public final oc d1() {
        oc ocVar = new oc(getContext());
        Drawable drawable = (Drawable) ocVar.b;
        ocVar.setBounds(0, 0, drawable.getIntrinsicWidth(), drawable.getIntrinsicHeight());
        ol.e3(new nc(ocVar, (byte) 2), 160L);
        return ocVar;
    }

    public final void d2(boolean z) {
        bw1 bw1Var;
        cp3 cp3Var;
        byte b = 1;
        boolean z2 = (z || this.s2) && (bw1Var = this.E3) != null && !bw1Var.y() && ((cp3Var = this.j1) == null || !cp3Var.q());
        if (this.v6 != z2) {
            if (z2) {
                yg7.s1(this.R).Q1().b();
            }
            this.v6 = z2;
            ImageView imageView = this.i2;
            imageView.setVisibility(0);
            imageView.animate().alpha(z2 ? 1.0f : 0.0f).scaleX(z2 ? 1.0f : 0.6f).scaleY(z2 ? 1.0f : 0.6f).setInterpolator(j63.h).setDuration(420L).withEndAction(new xw1(this, z2, b)).start();
            if (!z2) {
                ek5 ek5Var = this.N;
                if (ek5Var != null) {
                    ek5Var.f(true);
                    this.N = null;
                    return;
                }
                return;
            }
            oc ocVar = this.h2;
            Objects.requireNonNull(ocVar);
            imageView.postDelayed(new nc(ocVar, (byte) 1), 220L);
            ek5 ek5Var2 = this.N;
            if (ek5Var2 != null) {
                ek5Var2.f(true);
                this.N = null;
            }
            if (yg7.e1().getInt("aihintshown", 0) < 3) {
                ek5 ek5Var3 = new ek5(getContext(), 3);
                this.N = ek5Var3;
                ek5Var3.q(true);
                this.N.u(of6.M0(2131754989, null));
                setHintGlass(this.N);
                this.N.p(0.0f, (imageView.getWidth() / 2.0f) + ol.M(4.0f));
                addView(this.N, sye.d(-1, 200.0f, 48, 0.0f, -196.0f, 0.0f, 0.0f));
                ek5 ek5Var4 = this.N;
                ek5Var4.r0 = new zw1(this, ek5Var3, b);
                ek5Var4.d = 4000L;
                ek5Var4.w();
                yg7.e1().edit().putInt("aihintshown", yg7.e1().getInt("aihintshown", 0) + 1).apply();
            }
        }
    }

    @Override // zr7
    public final void didReceivedNotification(int i, int i2, Object... objArr) {
        dy1 dy1Var;
        TLRPC.ChatFull chatFull;
        TLRPC.Chat M0;
        double d;
        byte[] bArr;
        xx1 xx1Var;
        if (i == ds7.X5) {
            if (i2 == this.R && objArr.length > 0 && ((Long) objArr[0]).longValue() == l()) {
                q2();
                return;
            }
            return;
        }
        if (i == ds7.l4) {
            oz1 oz1Var = this.V0;
            if (oz1Var != null) {
                oz1Var.Q.m1();
            }
            lz1 lz1Var = this.w2;
            if (lz1Var != null) {
                ArrayList arrayList = lz1Var.n;
                while (r4 < arrayList.size()) {
                    ((jr0) arrayList.get(r4)).invalidate();
                    r4++;
                }
            }
            vy1 vy1Var = this.F0;
            if (vy1Var != null) {
                vy1Var.postInvalidate();
                this.F0.q();
                return;
            }
            return;
        }
        if (i == ds7.k2) {
            if (((Integer) objArr[0]).intValue() == this.v3) {
                if (this.l3 && !this.b4 && !c()) {
                    this.b4 = true;
                    yg7.s1(this.S.a).O4(this.d1 ? 7 : 1, 0, this.F3, getThreadMessageId(), null);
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
        if (i == ds7.s) {
            vy1 vy1Var2 = this.F0;
            if (vy1Var2 == null || !vy1Var2.isFocused()) {
                return;
            }
            ol.u1(this.F0);
            return;
        }
        int i3 = ds7.m2;
        int i4 = ds7.n2;
        byte b = 6;
        int i5 = 5;
        if (i == i3 || i == i4) {
            if (((Integer) objArr[0]).intValue() == this.v3) {
                this.l7 = 0L;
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
        if (i == ds7.l2) {
            if (((Integer) objArr[0]).intValue() == this.v3) {
                boolean booleanValue = ((Boolean) objArr[1]).booleanValue();
                this.d1 = !booleanValue;
                by1 by1Var = this.c1;
                if (by1Var != null) {
                    by1Var.j(booleanValue ? h02.a : h02.b, true);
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
                f02 f02Var = this.Z0;
                if (f02Var != null) {
                    f02Var.a(this.X1);
                }
                b02 b02Var = this.a2;
                if (b02Var != null) {
                    b02Var.e = false;
                    return;
                }
                return;
            }
            return;
        }
        if (i == ds7.o2) {
            this.u3 = false;
            this.Q3 = null;
            this.T3 = null;
            long j = this.d1 ? 1500L : 800L;
            this.l7 = SystemClock.uptimeMillis() + j;
            ol.e3(new hx1(this, b), j + 16);
            return;
        }
        if (i == ds7.p2) {
            this.l7 = 0L;
            this.Q3 = null;
            this.T3 = null;
            f02 f02Var2 = this.Z0;
            if (f02Var2 != null) {
                f02Var2.a(this.X1);
            }
            Q(true);
            this.u3 = true;
            D2(0, true);
            return;
        }
        if (i != ds7.r2) {
            if (i == ds7.t2) {
                Activity activity = this.D3;
                if (activity != null) {
                    activity.setVolumeControlStream(((Boolean) objArr[0]).booleanValue() ? 0 : TLObject.FLAG_31);
                    return;
                }
                return;
            }
            if (i == ds7.e2) {
                if (this.S3 == null || !MediaController.y().G(this.S3)) {
                    return;
                }
                s87 s87Var = MediaController.y().v0;
                s87 s87Var2 = this.S3;
                s87Var2.b0 = s87Var.b0;
                s87Var2.i0 = s87Var.i0;
                return;
            }
            if (i == ds7.z0) {
                vx1 vx1Var = this.R0;
                if (vx1Var != null) {
                    vx1Var.invalidate();
                    return;
                }
                return;
            }
            if (i == ds7.K) {
                if (((Boolean) objArr[6]).booleanValue()) {
                    return;
                }
                long longValue = ((Long) objArr[3]).longValue();
                Integer num2 = (Integer) objArr[1];
                if (longValue != this.F3 || (chatFull = this.S2) == null || chatFull.slowmode_seconds == 0 || s87.f3(num2.intValue()) || (M0 = yg7.s1(this.S.a).M0(Long.valueOf(this.S2.id))) == null || ne2.N(M0) || ne2.h0(M0)) {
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
            if (i == ds7.n1) {
                if (this.S2 != null) {
                    K2();
                    return;
                }
                return;
            }
            if (i == ds7.s2) {
                this.Q3 = null;
                this.T3 = null;
                D2(4, true);
                return;
            }
            if (i != ds7.S2) {
                if (i == ds7.Z2) {
                    A2(true);
                    return;
                }
                if (i != ds7.i5) {
                    if (i == ds7.R3) {
                        p0();
                        return;
                    }
                    return;
                } else {
                    if (this.s2 && (dy1Var = this.K0) != null) {
                        dy1Var.setLocked(!xgc.h(this.R).p());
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
                    this.V7 = 3;
                } else if (this.e3) {
                    this.V7 = 2;
                } else {
                    this.V7 = 1;
                }
                t2(false);
                return;
            }
            return;
        }
        if (((Integer) objArr[0]).intValue() == this.v3) {
            this.l7 = 0L;
            this.X1 = 0L;
            Object obj = objArr[1];
            if (obj instanceof okc) {
                okc okcVar = (okc) obj;
                this.T3 = okcVar;
                String str = (String) objArr[2];
                this.R3 = str;
                ArrayList<Bitmap> arrayList2 = (ArrayList) objArr[3];
                this.X1 = okcVar.r;
                smc smcVar = this.g1;
                if (smcVar != null) {
                    smcVar.setVideoPath(str);
                    this.g1.setKeyframes(arrayList2);
                    this.g1.setVisibility(0);
                    this.g1.setMinProgressDiff(1000.0f / this.T3.r);
                    Y0();
                }
                D2(3, true);
                Q(false);
                return;
            }
            this.Q3 = (TLRPC.TL_document) obj;
            this.R3 = (String) objArr[2];
            boolean z = objArr.length >= 4 && ((Boolean) objArr[3]).booleanValue();
            float floatValue = objArr.length >= 5 ? ((Float) objArr[4]).floatValue() : 0.0f;
            float floatValue2 = objArr.length >= 6 ? ((Float) objArr[5]).floatValue() : 1.0f;
            if (this.Q3 == null) {
                zz1 zz1Var = this.O3;
                if (zz1Var != null) {
                    zz1Var.w(null, true, 0, 0, 0L);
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
                long e = xgc.h(this.R).e();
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
                this.S3 = new s87(xgc.t0, tL_message, false, true);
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
                if (z && (xx1Var = this.g2) != null) {
                    this.k2 = 0.0f;
                    xx1Var.setAlpha(0.0f);
                    xx1Var.setScaleX(0.0f);
                    xx1Var.setScaleY(0.0f);
                }
                this.X1 = (long) (1000.0d * d);
                fb9 fb9Var = this.i1;
                String str2 = this.R3;
                if (!fb9Var.T) {
                    fb9Var.r = (float) d;
                    fb9Var.s = floatValue;
                    fb9Var.w = floatValue2;
                    fb9Var.x = false;
                    fb9Var.h.t(ol.h0((int) Math.round(Math.max(1.0d, d)), false, false), false, true);
                    fb9Var.f.a(false, false);
                    llc llcVar = fb9Var.n;
                    if (llcVar == null) {
                        llcVar = new llc();
                        fb9Var.n = llcVar;
                        llcVar.K = new zo3((Object) fb9Var, (byte) 29);
                    }
                    llcVar.i0(Uri.fromFile(new File(str2)), "other");
                    fb9Var.i(false);
                    fb9Var.L = 0;
                    fb9Var.M = bArr;
                    Bitmap bitmap = fb9Var.S0;
                    if (bitmap != null) {
                        bitmap.recycle();
                        fb9Var.S0 = null;
                    }
                    fb9Var.V0 = null;
                    fb9Var.W0 = false;
                    fb9Var.P0 = -1;
                    fb9Var.I0.a();
                    fb9Var.H0.a();
                    fb9Var.invalidate();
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
                D2(3, !z);
                if (!z || !yg7.e1().getBoolean("design_voice_live_field", true) || this.N2 || this.Q3 == null) {
                    return;
                }
                E0().t();
            }
        }
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void dispatchDraw(Canvas canvas) {
        fb9 fb9Var;
        oz1 oz1Var = this.V0;
        if (oz1Var != null && oz1Var.getVisibility() == 0 && this.V0.getStickersExpandOffset() != 0.0f) {
            canvas.save();
            canvas.clipRect(0, ol.M(2.0f), getMeasuredWidth(), getMeasuredHeight());
            canvas.translate(0.0f, -this.V0.getStickersExpandOffset());
            super.dispatchDraw(canvas);
            canvas.restore();
            return;
        }
        super.dispatchDraw(canvas);
        if (!this.J1 || (fb9Var = this.i1) == null || fb9Var.getTrimProgress() <= 0.0f) {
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
        tx1 tx1Var = this.o2;
        boolean z = view == view2 || view == tx1Var;
        if (z) {
            float measuredHeight = getMeasuredHeight() - this.L7.f;
            canvas.save();
            if (view == tx1Var) {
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

    @Override // jab
    public final void e(TLRPC.Document document, String str, Object obj, o87 o87Var, boolean z, boolean z2, int i, int i2) {
        if (this.U7) {
            return;
        }
        qv1 qv1Var = this.K3;
        bw1 bw1Var = this.E3;
        if (qv1Var != null && bw1Var != null && qv1Var.f) {
            bw1Var.uc();
            return;
        }
        if (!c() || i != 0) {
            qj.X(this.R, this.F3, 1, new px1(this, document, str, o87Var, z2, i, i2, obj, z));
            return;
        }
        qj.I(this.D3, bw1Var.a(), new ox1(this, document, str, obj, o87Var, z), this.K4);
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
        if (this.a2 == null || this.C2 == null || this.D1 || !fc6.e(360928) || !this.C2.isShown()) {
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
        float measuredHeight = ((this.a2.getMeasuredHeight() / 2.0f) - ol.M(3.0f)) + (r5[1] - r6[1]);
        RecordCircle recordCircle2 = this.C2;
        float f14 = recordCircle2.K;
        float f15 = recordCircle2.L;
        float max = (Math.max(recordCircle2.M, ol.M(10.0f)) * 1.5f) + ol.M(6.0f);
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
            int max2 = Math.max(1, Math.round(ol.p * 0.75f));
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
            int J0 = J0(wtb.Uf) | (-16777216);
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
                iArr2[i13] = lo2.f(f18, J0, i8);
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
            e1b e1bVar = this.L5;
            if (e1bVar == null) {
                e1bVar = new e1b(2400);
                this.L5 = e1bVar;
            }
            e1bVar.a();
            this.L5.e(false);
            e1b e1bVar2 = this.L5;
            e1bVar2.u = iArr2;
            e1bVar2.t = true;
            e1bVar2.v = wtb.I.o() ? 0.12f : 0.0f;
            float f19 = width;
            this.L5.U = 0L;
            float f20 = -ol.M(2400.0f);
            if (SystemClock.uptimeMillis() - this.I5 < 80) {
                f = this.K5;
                f2 = 0.0f;
            } else {
                f = 0.0f;
                f2 = 0.0f;
            }
            float max3 = Math.max(f20, Math.min(f2, f));
            boolean z2 = max3 < ((float) (-ol.M(150.0f)));
            this.M5 = z2 ? max3 : 0.0f;
            this.N5 = AnimationUtils.currentAnimationTimeMillis();
            float f21 = z2 ? 0.12f : 0.2f;
            e1b e1bVar3 = this.L5;
            e1bVar3.T = 0.0f;
            e1bVar3.S = 0.0f;
            float f22 = i10;
            float min = Math.min(1.0f, 1400.0f / f22);
            float f23 = ol.p;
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
                            float x = z00.x(f31, 3.0f, f23, f11);
                            float x2 = z00.x(f27, 2.0f, f23, measuredHeight);
                            if (z3) {
                                z = V2(min2, f32, x, x2, max3, R2(i32 + 15));
                                f12 = f17;
                                f13 = f16;
                                this.L5.k(min2, f32, cq1.g(R22, 0.2f, 0.38f, min2 - x, x), Math.min(f32, measuredHeight) - (((R24 * 10.0f) + 6.0f) * f23), x, x2, z, f34, Q2(iArr6, S2(i28)));
                                e1b e1bVar4 = this.L5;
                                float abs = (Math.abs(x - min2) * 1.35f) / z;
                                e1bVar4.f(Math.max(-abs, Math.min(abs, max3)));
                            } else {
                                f12 = f17;
                                f13 = f16;
                                z = ttb.z(i33, 0.16f, 0.92f, (R2(i32 + 15) * 0.16f) + 0.5f);
                                this.L5.k(min2, f32, cq1.g(R22, 0.25f, f24, f11 - min2, min2), Math.min(f32, measuredHeight) - (((R24 * 22.0f) + 8.0f) * f23), x, x2, z, f34, Q2(iArr6, S2(i28)));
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
                            if (sqrt < ol.M(1.0f)) {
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
                            float x3 = z00.x(f44, 3.0f, f23, f3);
                            float x4 = z00.x(f40, 2.0f, f23, measuredHeight);
                            if (z3) {
                                f5 = max3;
                                R2 = V2(min4, f45, x3, x4, max3, R2(i40 + 10)) * 1.08f;
                                f8 = f48;
                                i5 = i35;
                                this.L5.k(min4, f45, cq1.g(R25, 0.2f, 0.38f, min4 - x3, x3), Math.min(f45, measuredHeight) - (((R26 * 10.0f) + 6.0f) * f23), x3, x4, R2, f8, Q2(iArr6, S2(i38)));
                                e1b e1bVar5 = this.L5;
                                float abs2 = (Math.abs(x3 - min4) * 1.35f) / R2;
                                e1bVar5.f(Math.max(-abs2, Math.min(abs2, f5)));
                            } else {
                                f8 = f48;
                                i5 = i35;
                                f5 = max3;
                                R2 = (R2(i40 + 10) * 0.2f) + 0.56f;
                                this.L5.k(min4, f45, cq1.g(R25, 0.25f, 0.3f, f3 - min4, min4), Math.min(f45, measuredHeight) - (((R26 * 22.0f) + 8.0f) * f23), x3, x4, R2, f8, Q2(iArr6, S2(i38)));
                            }
                            e1b e1bVar6 = this.L5;
                            int i42 = e1bVar6.D;
                            int i43 = ((i42 + r15) - 1) % e1bVar6.c;
                            e1bVar6.x[i43] = f49 * R28;
                            e1bVar6.y[i43] = f50 * R28;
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
            b02 b02Var = this.a2;
            b02Var.getClass();
            long uptimeMillis = SystemClock.uptimeMillis();
            if (b02Var.c || b02Var.e) {
                f4 = 1.0f;
            } else if (b02Var.f) {
                f4 = b02Var.a;
            } else {
                long j = b02Var.H;
                if (j < 0) {
                    j = uptimeMillis;
                }
                f4 = b02.a(uptimeMillis - j);
            }
            b02Var.s = ol.S1(0.85f, 1.0f, f4) * ol.M(5.0f);
            b02Var.n = true;
            if (b02Var.G) {
                uptimeMillis -= 240;
            }
            b02Var.r = uptimeMillis;
            b02Var.y = 0.0f;
            b02Var.x = 0.0f;
            b02Var.w = 0.0f;
            b02Var.c = false;
            b02Var.d.stop();
            b02Var.g().P(true, 0.0f);
            b02Var.invalidate();
            this.n = 0.0f;
            this.h = 0.55f;
            x2();
            float f54 = this.V5 + 260.0f + 16.0f;
            ValueAnimator ofFloat = ValueAnimator.ofFloat(0.0f, f54);
            ofFloat.setDuration((long) f54);
            ofFloat.setInterpolator(new LinearInterpolator());
            ofFloat.addUpdateListener(new tw1(this, this.a2, ol.M(3.0f) + ol.M(12.0f), this.C2));
            ofFloat.addListener(new qx1(this));
            return ofFloat;
        } catch (Throwable unused) {
            return null;
        }
    }

    public final float e1(FrameLayout frameLayout) {
        float measuredHeight = getMeasuredHeight() - this.L7.f;
        float f = 0.0f;
        View view = frameLayout;
        while (view != null) {
            if (view == this) {
                return measuredHeight - f;
            }
            f += view.getTranslationY() + view.getTop();
            view = view.getParent() instanceof View ? (View) view.getParent() : null;
        }
        return frameLayout.getHeight() - ol.M(44.0f);
    }

    public final void e2(boolean z) {
        if (this.N2 || this.K0 == null || getWidth() == 0) {
            return;
        }
        vy1 vy1Var = this.F0;
        Editable text = vy1Var != null ? vy1Var.getText() : null;
        if (text == null || TextUtils.isEmpty(text.toString().trim()) || this.Q3 != null || X0()) {
            return;
        }
        StringBuilder sb = new StringBuilder(z ? "airewritehint_on_" : "airewritehint_off_");
        long j = X7;
        byte b = 0;
        if (j == 0) {
            try {
                j = org.telegram.messenger.a.b.getPackageManager().getPackageInfo(org.telegram.messenger.a.b.getPackageName(), 0).lastUpdateTime;
                X7 = j;
            } catch (Exception unused) {
                j = 1;
                X7 = 1L;
            }
        }
        sb.append(j);
        String sb2 = sb.toString();
        SharedPreferences e1 = yg7.e1();
        if (e1.getInt(sb2, 0) < 2) {
            ek5 ek5Var = this.H6;
            if (ek5Var != null && ek5Var.W && this.I6 == z) {
                return;
            }
            byte b2 = 1;
            e1.edit().putInt(sb2, e1.getInt(sb2, 0) + 1).apply();
            this.I6 = z;
            ek5 ek5Var2 = this.H6;
            if (ek5Var2 != null) {
                ek5Var2.f(true);
                this.H6 = null;
            }
            ek5 ek5Var3 = new ek5(getContext(), 3);
            this.H6 = ek5Var3;
            ek5Var3.r(13.0f);
            setHintGlass(ek5Var3);
            ek5Var3.q(true);
            ek5Var3.u(ol.T2(of6.M0(z ? 2131755005 : 2131755006, null)));
            addView(ek5Var3, sye.d(-1, 200.0f, 48, 0.0f, 0.0f, 0.0f, 0.0f));
            w1(ek5Var3);
            getViewTreeObserver().addOnPreDrawListener(new z(this, ek5Var3, b2));
            ek5Var3.r0 = new zw1(this, ek5Var3, b);
            ek5Var3.d = 3500L;
            ek5Var3.w();
        }
    }

    public final void f0() {
        l lVar = this.D2;
        osa osaVar = this.b2;
        if (lVar == null) {
            l lVar2 = new l(this, getContext());
            this.D2 = lVar2;
            lVar2.setVisibility(8);
            osaVar.addView(this.D2, sye.e(-1, -2, 80));
        }
        if (this.C2 != null) {
            return;
        }
        RecordCircle recordCircle = new RecordCircle(getContext());
        this.C2 = recordCircle;
        recordCircle.setVisibility(8);
        osaVar.addView(this.C2, sye.e(-1, -2, 80));
    }

    public final void f2() {
        bw1 bw1Var = this.E3;
        if (bw1Var == null || !ne2.V(bw1Var.e)) {
            return;
        }
        b41.b0(bw1Var).f(yg7.s1(this.R).l4.r1.f(), new ow1(this, (byte) 14)).j();
    }

    public final void g0() {
        if (this.e1 != null || getContext() == null) {
            return;
        }
        b6 b6Var = new b6(getContext(), (byte) 5);
        this.e1 = b6Var;
        b6Var.setClipChildren(false);
        this.e1.setVisibility(8);
        this.n2.addView(this.e1, sye.c(44.0f, -1));
        this.e1.setOnTouchListener(new p8((byte) 28));
        b6 b6Var2 = this.e1;
        SlideTextView slideTextView = new SlideTextView(getContext());
        this.Z1 = slideTextView;
        b6Var2.addView(slideTextView, sye.d(-1, -1.0f, 0, 45.0f, 0.0f, 0.0f, 0.0f));
        LinearLayout linearLayout = new LinearLayout(getContext());
        this.d = linearLayout;
        linearLayout.setOrientation(0);
        this.d.setPadding(ol.M(13.0f), 0, 0, 0);
        this.d.setFocusable(false);
        LinearLayout linearLayout2 = this.d;
        b02 b02Var = new b02(this, getContext());
        this.a2 = b02Var;
        linearLayout2.addView(b02Var, sye.t(28, 28, 16, 0, 0, 0, 0));
        this.a2.d(k0());
        this.a2.setOnClickListener(new rw1(this, (byte) 0));
        LinearLayout linearLayout3 = this.d;
        f02 f02Var = new f02(this, getContext());
        this.Z0 = f02Var;
        linearLayout3.addView(f02Var, sye.t(-1, -1, 16, 6, 0, 0, 0));
        this.e1.addView(this.d, sye.e(-1, -1, 16));
    }

    public final void g1() {
        k(false);
        vtc vtcVar = this.r1;
        byte b = 1;
        if (vtcVar != null) {
            vtcVar.k("destroy", true);
            ytc ytcVar = vtcVar.h;
            if (ytcVar != null) {
                ol.C2(ytcVar);
                vtcVar.h = null;
            }
            ntc ntcVar = vtcVar.L;
            if (ntcVar != null) {
                ol.C2(ntcVar);
                vtcVar.L = null;
            }
            this.r1 = null;
        }
        if (this.m1) {
            this.m1 = false;
            DictationAsr.a0(this.q1);
        }
        cp3 cp3Var = this.j1;
        if (cp3Var != null) {
            DictationAsr.a0(cp3Var.n0);
            cp3Var.o();
            iq3 iq3Var = cp3Var.F;
            if (iq3Var != null) {
                iq3Var.a();
            }
            ob2 ob2Var = cp3Var.b0;
            if (ob2Var != null) {
                ob2Var.f = null;
            }
            ol.C2(cp3Var.s);
            ol.C2(cp3Var.w);
            this.j1 = null;
        }
        fb9 fb9Var = this.i1;
        if (fb9Var != null) {
            fb9Var.T = true;
            llc llcVar = fb9Var.n;
            if (llcVar != null) {
                llcVar.t0(false);
                fb9Var.n.l0();
                fb9Var.n = null;
            }
        }
        if (this.i1 != null && this.Q3 != null) {
            gw6 d0 = gw6.d0(this.R);
            long j = this.F3;
            bw1 bw1Var = this.E3;
            long c = (bw1Var == null || !bw1Var.x4) ? 0L : bw1Var.c();
            fb9 fb9Var2 = this.i1;
            float audioLeft = fb9Var2 == null ? 0.0f : fb9Var2.getAudioLeft();
            fb9 fb9Var3 = this.i1;
            d0.e2(j, c, audioLeft, fb9Var3 == null ? 1.0f : fb9Var3.getAudioRight());
        }
        this.N2 = true;
        ds7.f(this.R).n(this, ds7.l2);
        ds7.f(this.R).n(this, ds7.o2);
        ds7.f(this.R).n(this, ds7.p2);
        ds7.f(this.R).n(this, ds7.m2);
        ds7.f(this.R).n(this, ds7.X5);
        ds7.f(this.R).n(this, ds7.n2);
        ds7.f(this.R).n(this, ds7.k2);
        ds7.f(this.R).n(this, ds7.s);
        ds7.f(this.R).n(this, ds7.r2);
        ds7.f(this.R).n(this, ds7.t2);
        ds7.f(this.R).n(this, ds7.e2);
        ds7.f(this.R).n(this, ds7.z0);
        ds7.f(this.R).n(this, ds7.K);
        ds7.f(this.R).n(this, ds7.n1);
        ds7.f(this.R).n(this, ds7.s2);
        ds7.f(this.R).n(this, ds7.S2);
        ds7.f(this.R).n(this, ds7.Z2);
        ds7.f(this.R).n(this, ds7.i5);
        ds7.f(this.R).n(this, ds7.R3);
        ds7.e().n(this, ds7.l4);
        oz1 oz1Var = this.V0;
        if (oz1Var != null) {
            oz1Var.z();
        }
        ow1 ow1Var = this.I0;
        if (ow1Var != null) {
            ol.r(ow1Var);
            this.I0 = null;
        }
        PowerManager.WakeLock wakeLock = this.f3;
        if (wakeLock != null) {
            try {
                wakeLock.release();
                this.f3 = null;
            } catch (Exception e) {
                ue4.g(e, true);
            }
        }
        if (this.l3 && !this.d1) {
            ol.d3(new m9(this.D3, b));
        }
        osa osaVar = this.b2;
        if (osaVar != null) {
            osaVar.setDelegate(null);
        }
        ky1 ky1Var = this.r0;
        if (ky1Var != null) {
            ky1Var.e = false;
            ky1Var.dismiss();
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

    public fw1 getBotWebViewButton() {
        if (this.l0 == null) {
            fw1 fw1Var = new fw1(getContext());
            this.l0 = fw1Var;
            fw1Var.setVisibility(8);
            X();
            this.l0.setBotMenuButton(this.m0);
            this.n2.addView(this.l0, sye.e(-1, -1, 80));
        }
        return this.l0;
    }

    public int getCursorPosition() {
        vy1 vy1Var = this.F0;
        if (vy1Var == null) {
            return 0;
        }
        return vy1Var.getSelectionStart();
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

    @Override // tkb
    public float getEditFieldBottomOffset() {
        if (this.F0 == null) {
            return 0.0f;
        }
        return ((FrameLayout.LayoutParams) r1.getLayoutParams()).bottomMargin - ol.M(1.5f);
    }

    @Override // tkb
    public Editable getEditText() {
        vy1 vy1Var = this.F0;
        if (vy1Var == null) {
            return null;
        }
        return vy1Var.getText();
    }

    public s87 getEditingMessageObject() {
        return this.O2;
    }

    public long getEffectId() {
        return this.p7;
    }

    public View getEmojiButton() {
        return this.R0;
    }

    public int getEmojiPadding() {
        return this.p3;
    }

    public r44 getEmojiView() {
        return this.V0;
    }

    public float getExitTransition() {
        return this.a5;
    }

    @Override // tkb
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
        w87 w87Var;
        u87 u87Var;
        bw1 bw1Var = this.E3;
        int size = (bw1Var == null || (w87Var = bw1Var.x5) == null || (u87Var = w87Var.b) == null) ? 0 : u87Var.g.size();
        vy1 vy1Var = this.F0;
        if (vy1Var == null || TextUtils.isEmpty(vy1Var.getText())) {
            if (this.S3 == null) {
            }
            size++;
        } else {
            String obj = this.F0.getText().toString();
            uq3 uq3Var = cda.J;
            String trim = obj.trim();
            if (trim.length() != 0) {
                while (obj.startsWith("\n")) {
                    obj = obj.substring(1);
                }
                while (obj.endsWith("\n")) {
                    obj = wt2.n(1, 0, obj);
                }
                trim = obj;
            }
            int t1 = yg7.s1(this.S.a).t1();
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
        f02 f02Var = this.Z0;
        if (f02Var == null || !f02Var.a) {
            return 0L;
        }
        return f02Var.d;
    }

    public s87 getReplyingMessageObject() {
        return this.I3;
    }

    public int getRestingFieldHeight() {
        vy1 vy1Var = this.F0;
        if (vy1Var == null) {
            return ol.M(44.0f);
        }
        FrameLayout.LayoutParams layoutParams = (FrameLayout.LayoutParams) vy1Var.getLayoutParams();
        return Math.max(ol.M(44.0f), this.F0.getLineHeight() + this.F0.getPaddingBottom() + this.F0.getPaddingTop() + layoutParams.topMargin + layoutParams.bottomMargin);
    }

    public int getSelectionLength() {
        vy1 vy1Var = this.F0;
        if (vy1Var == null) {
            return 0;
        }
        try {
            return vy1Var.getSelectionEnd() - this.F0.getSelectionStart();
        } catch (Exception e) {
            ue4.g(e, true);
            return 0;
        }
    }

    public View getSendButton() {
        return getSendButtonInternal().getVisibility() == 0 ? getSendButtonInternal() : this.a1;
    }

    public View getSendButtonInternal() {
        return this.K0;
    }

    public db7 getSendMessageSuggestionParams() {
        bw1 bw1Var = this.E3;
        if (bw1Var != null) {
            return bw1Var.y5;
        }
        return null;
    }

    public long getSendMonoForumPeerId() {
        bw1 bw1Var = this.E3;
        if (bw1Var != null) {
            return bw1Var.j7();
        }
        return 0L;
    }

    public oda getSenderSelectView() {
        return this.q0;
    }

    public osa getSizeNotifierLayout() {
        return this.b2;
    }

    public float getSlideToCancelProgress() {
        return this.X4;
    }

    public CharSequence getSlowModeTimer() {
        if (this.H0 > 0) {
            return ((tra) this.G0.c).getText();
        }
        return null;
    }

    public long getStarsPrice() {
        bw1 bw1Var = this.E3;
        return bw1Var != null ? bw1Var.getMessagesController().M1(bw1Var.a()) : yg7.s1(this.R).M1(this.F3);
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
        tL_textWithEntities.entities = gw6.d0(xgc.t0).Y(charSequenceArr, true, true);
        tL_textWithEntities.text = charSequenceArr[0].toString();
        return tL_textWithEntities;
    }

    public float getTopViewEnterProgress() {
        return this.M7.e;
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

    public mbc getTrendingStickersAlert() {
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
        int i = wtb.Nl;
        PorterDuff.Mode mode = PorterDuff.Mode.MULTIPLY;
        rtb rtbVar = this.K4;
        uub.x(this, mutate, i, rtbVar, mode);
        uub.x(this, mutate2, wtb.ag, rtbVar, mode);
        po2 po2Var = new po2(mutate, mutate2);
        ey1 ey1Var = new ey1(this, getContext());
        this.y2 = ey1Var;
        ey1Var.setImageDrawable(po2Var);
        this.y2.setVisibility(8);
        this.y2.setContentDescription(of6.M0(2131745563, null));
        this.y2.setScaleType(ImageView.ScaleType.CENTER);
        ey1 ey1Var2 = this.y2;
        int i2 = wtb.i6;
        uub.R(ey1Var2, wtb.f0(J0(i2), 1, -1), null, uub.M(i2), rtbVar);
        this.n2.addView(this.y2, 2, sye.e(44, 44, 85));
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
        gw6.d0(this.R).c(document, (int) (System.currentTimeMillis() / 1000), true);
        oz1 oz1Var = this.V0;
        if (oz1Var == null || document == null) {
            return;
        }
        boolean isEmpty = oz1Var.j1.isEmpty();
        oz1Var.X();
        if (isEmpty) {
            oz1Var.Y(false);
        }
    }

    public final void i0() {
        if (this.q0 != null || getContext() == null) {
            return;
        }
        oda odaVar = new oda(getContext());
        ImageReceiver imageReceiver = new ImageReceiver(odaVar);
        odaVar.a = imageReceiver;
        odaVar.b = new oc0((rtb) null);
        odaVar.d = new Paint(1);
        Paint paint = new Paint(1);
        odaVar.e = paint;
        imageReceiver.q0(ol.M(28.0f));
        paint.setStrokeWidth(ol.M(2.0f));
        paint.setStrokeCap(Paint.Cap.ROUND);
        paint.setStyle(Paint.Style.STROKE);
        odaVar.updateColors();
        odaVar.setContentDescription(of6.a0("AccDescrSendAsPeer", null, 2131754770, ""));
        this.q0 = odaVar;
        odaVar.setOnClickListener(new rw1(this, (byte) 2));
        this.q0.setVisibility(8);
        this.n2.addView(this.q0, sye.d(36, 36.0f, 83, 4.66f, 4.0f, 4.66f, 4.0f));
    }

    public final void i1() {
        this.Y2 = true;
        vtc vtcVar = this.r1;
        if (vtcVar != null) {
            vtcVar.k("chat paused", true);
        }
        if (k0() && this.u3) {
            o0();
        }
        ky1 ky1Var = this.r0;
        if (ky1Var != null) {
            ky1Var.e = false;
            ky1Var.dismiss();
        }
        if (this.o3) {
            this.a3 = true;
        }
        hx1 hx1Var = new hx1(this, (byte) 9);
        this.j7 = hx1Var;
        ol.e3(hx1Var, 500L);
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
            bo boVar = this.z4;
            fy1 fy1Var = this.M4;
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
                    lz1 lz1Var = this.w2;
                    if (lz1Var == null || lz1Var.getVisibility() == 8) {
                        i3 = 0;
                    } else {
                        this.w2.setVisibility(8);
                        this.Y0 = false;
                        i3 = this.w2.getMeasuredHeight();
                    }
                    this.V0.setShowing(true);
                    oz1 oz1Var = this.V0;
                    this.d4 = 0;
                    viewGroup = oz1Var;
                } else if (i2 == 1) {
                    if (this.Y0) {
                        this.w2.getVisibility();
                    }
                    this.Y0 = true;
                    oz1 oz1Var2 = this.V0;
                    if (oz1Var2 == null || oz1Var2.getVisibility() == 8) {
                        i4 = 0;
                    } else {
                        this.c2.removeView(this.V0);
                        this.V0.setVisibility(8);
                        this.V0.setShowing(false);
                        this.X0 = false;
                        i4 = this.V0.getMeasuredHeight();
                    }
                    this.w2.setVisibility(0);
                    lz1 lz1Var2 = this.w2;
                    this.d4 = 1;
                    yg7.s1(this.R).Y3.edit().remove("closed_botkeyboard_" + getTopicKeyString()).apply();
                    i3 = i4;
                    viewGroup = lz1Var2;
                } else {
                    i3 = 0;
                    viewGroup = null;
                }
                this.U2 = i2;
                if (this.m3 <= 0) {
                    f = 200.0f;
                    this.m3 = yg7.d1().getInt("kbd_height", ol.M(200.0f));
                } else {
                    f = 200.0f;
                }
                int i5 = this.n3;
                if (i5 <= 0) {
                    i5 = yg7.d1().getInt("kbd_height_land3", ol.M(f));
                    this.n3 = i5;
                }
                Point point = ol.q;
                if (point.x <= point.y) {
                    i5 = this.m3;
                }
                bw1 bw1Var = this.E3;
                if (bw1Var != null && bw1Var.getParentLayout() != null) {
                    i5 -= ((ActionBarLayout) bw1Var.getParentLayout()).u(false);
                }
                if (i2 == 1) {
                    i5 = Math.min(this.w2.getKeyboardHeight(), i5);
                }
                lz1 lz1Var3 = this.w2;
                if (lz1Var3 != null) {
                    lz1Var3.setPanelHeight(i5);
                }
                if (viewGroup != null && this.J7 == null) {
                    FrameLayout.LayoutParams layoutParams = (FrameLayout.LayoutParams) viewGroup.getLayoutParams();
                    layoutParams.height = i5;
                    viewGroup.setLayoutParams(layoutParams);
                }
                if (!ol.E) {
                    ol.u1(this.F0);
                }
                osa osaVar = this.b2;
                if (osaVar != null) {
                    this.p3 = i5;
                    osaVar.requestLayout();
                    O1(true, true);
                    t2(true);
                    l1();
                    if (this.X2 && !this.o3 && i5 != i3 && z) {
                        hx1 hx1Var = new hx1(this, z7 ? 1 : 0);
                        if (this.w) {
                            this.x = hx1Var;
                        } else {
                            AnimatorSet animatorSet = new AnimatorSet();
                            this.W0 = animatorSet;
                            float f2 = i5 - i3;
                            if (this.J7 != null) {
                                animatorSet.playTogether(ValueAnimator.ofFloat(f2, 0.0f));
                            } else {
                                viewGroup.setTranslationY(f2);
                                this.W0.playTogether(ObjectAnimator.ofFloat(viewGroup, (Property<ViewGroup, Float>) property, f2, 0.0f));
                            }
                            this.W0.setInterpolator(hb.w);
                            this.W0.setDuration(250L);
                            this.W0.addListener(new v5(this, hx1Var, (byte) 12));
                            ol.e3(fy1Var, 50L);
                            boVar.d();
                        }
                        requestLayout();
                    }
                }
                j9d j9dVar = this.J7;
                if (j9dVar != null) {
                    ((n9d) j9dVar).h(i5);
                }
            } else {
                if (this.R0 != null) {
                    O1(false, true);
                }
                this.U2 = -1;
                oz1 oz1Var3 = this.V0;
                if (oz1Var3 != null) {
                    if (i == 2 && !ol.D && !ol.E) {
                        this.v4 = false;
                        zz1 zz1Var = this.O3;
                        if (zz1Var != null) {
                            zz1Var.n(0.0f);
                        }
                        this.c2.removeView(this.V0);
                        this.V0 = null;
                    } else if (!this.X2 || this.o3 || this.o4) {
                        zz1 zz1Var2 = this.O3;
                        if (zz1Var2 != null) {
                            zz1Var2.n(0.0f);
                        }
                        z5 = false;
                        this.p3 = 0;
                        this.c2.removeView(this.V0);
                        this.V0.setVisibility(8);
                        this.V0.setShowing(false);
                    } else {
                        this.X0 = true;
                        this.d4 = 0;
                        oz1Var3.setShowing(false);
                        ix1 ix1Var = new ix1(this, i, z6 ? 1 : 0);
                        if (this.w) {
                            z3 = false;
                            this.x = ix1Var;
                        } else {
                            AnimatorSet animatorSet2 = new AnimatorSet();
                            this.W0 = animatorSet2;
                            j9d j9dVar2 = this.J7;
                            oz1 oz1Var4 = this.V0;
                            if (j9dVar2 != null) {
                                z3 = false;
                                animatorSet2.playTogether(ValueAnimator.ofFloat(oz1Var4.getMeasuredHeight()), ValueAnimator.ofFloat(0.0f, 1.0f));
                            } else {
                                z3 = false;
                                animatorSet2.playTogether(ObjectAnimator.ofFloat(oz1Var4, (Property<oz1, Float>) property, oz1Var4.getMeasuredHeight()));
                            }
                            this.W0.setInterpolator(hb.w);
                            this.W0.setDuration(250L);
                            boVar.d();
                            this.W0.addListener(new v5(this, ix1Var, (byte) 13));
                        }
                        ol.e3(fy1Var, 50L);
                        requestLayout();
                        z5 = z3;
                    }
                    this.X0 = z5;
                }
                lz1 lz1Var4 = this.w2;
                if (lz1Var4 != null && lz1Var4.getVisibility() == 0) {
                    if (i != 2 || ol.D || ol.E) {
                        if (this.X2 && !this.o3) {
                            if (this.Y0) {
                                this.d4 = 1;
                            }
                            AnimatorSet animatorSet3 = new AnimatorSet();
                            this.W0 = animatorSet3;
                            j9d j9dVar3 = this.J7;
                            lz1 lz1Var5 = this.w2;
                            if (j9dVar3 != null) {
                                b = 0;
                                animatorSet3.playTogether(ValueAnimator.ofFloat(lz1Var5.getMeasuredHeight()));
                            } else {
                                b = 0;
                                animatorSet3.playTogether(ObjectAnimator.ofFloat(lz1Var5, (Property<lz1, Float>) property, lz1Var5.getMeasuredHeight()));
                            }
                            this.W0.setInterpolator(hb.w);
                            this.W0.setDuration(250L);
                            this.W0.addListener(new tz1(this, i, b));
                            boVar.d();
                            ol.e3(fy1Var, 50L);
                            requestLayout();
                        } else if (!this.Z3) {
                            this.w2.setVisibility(8);
                        }
                    }
                    this.Y0 = false;
                }
                if (i2 == 1 && this.b3 != null) {
                    yg7.s1(this.R).Y3.edit().putInt("closed_botkeyboard_" + getTopicKeyString(), this.b3.e1()).apply();
                }
                t2(true);
                j9d j9dVar4 = this.J7;
                if (j9dVar4 != null) {
                    ((n9d) j9dVar4).i(z2);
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
            y2(z4);
            J();
        }
    }

    public final void j(TLRPC.Document document) {
        a0();
        oz1 oz1Var = this.V0;
        int i = oz1Var.d1;
        gw6.d0(i).d(0, null, document, (int) (System.currentTimeMillis() / 1000), false);
        boolean isEmpty = oz1Var.k1.isEmpty();
        oz1Var.k1 = gw6.d0(i).j0(0, true);
        j44 j44Var = oz1Var.z0;
        if (j44Var != null) {
            j44Var.f();
        }
        if (isEmpty) {
            oz1Var.Y(false);
        }
    }

    public final void j0() {
        ValueAnimator valueAnimator = this.W6;
        if (valueAnimator != null) {
            valueAnimator.cancel();
            this.W6 = null;
        }
        if (!this.u3) {
            q0(false, false);
            return;
        }
        if (this.U6) {
            this.V6 = 1.0f;
            this.H1 = SystemClock.uptimeMillis() + 1500;
        }
        this.U6 = false;
    }

    public final void j1() {
        vy1 vy1Var;
        this.Y2 = false;
        if (yg7.e1().getBoolean("design_voice_live_field", true)) {
            byte b = 3;
            long[] jArr = {150, 500, 1200};
            for (int i = 0; i < 3; i++) {
                ol.e3(new hx1(this, b), jArr[i]);
            }
        }
        hx1 hx1Var = this.j7;
        if (hx1Var != null) {
            ol.r(hx1Var);
            this.j7 = null;
        }
        if (K0() && z()) {
            return;
        }
        getVisibility();
        if (!this.a3 || org.telegram.ui.ActionBar.e.hasSheets(this.E3)) {
            return;
        }
        this.a3 = false;
        zz1 zz1Var = this.O3;
        if (zz1Var != null) {
            zz1Var.W0();
        }
        if (this.G2 == 0 && (vy1Var = this.F0) != null) {
            vy1Var.requestFocus();
        }
        ol.F3(this.F0);
        if (ol.D || this.o3 || ol.E) {
            return;
        }
        this.Z3 = true;
        fy1 fy1Var = this.g4;
        ol.r(fy1Var);
        ol.e3(fy1Var, 100L);
    }

    public final void j2() {
        zz1 zz1Var = this.O3;
        if ((zz1Var == null || !zz1Var.f()) && uh3.y(this.F3)) {
            TLRPC.Chat M0 = yg7.s1(this.S.a).M0(Long.valueOf(-this.F3));
            b41 b0 = b41.b0(this.E3);
            StringBuilder sb = new StringBuilder();
            if (ne2.p(M0)) {
                sb.append(of6.M0(2131745322, null));
            }
            if (ne2.u(M0)) {
                if (sb.length() > 0) {
                    sb.append(", ");
                }
                sb.append(of6.M0(2131745319, null));
            }
            if (ne2.t(M0)) {
                if (sb.length() > 0) {
                    sb.append(", ");
                }
                sb.append(of6.M0(2131745320, null));
            }
            if (ne2.o(M0)) {
                if (sb.length() > 0) {
                    sb.append(", ");
                }
                sb.append(of6.M0(2131745323, null));
            }
            if (ne2.l(M0)) {
                if (sb.length() > 0) {
                    sb.append(", ");
                }
                sb.append(of6.M0(2131745324, null));
            }
            if (ne2.v(M0)) {
                if (sb.length() > 0) {
                    sb.append(", ");
                }
                sb.append(of6.M0(2131745318, null));
            }
            if (ne2.s(M0)) {
                if (sb.length() > 0) {
                    sb.append(", ");
                }
                sb.append(of6.M0(2131745321, null));
            }
            if (ne2.m(M0)) {
                if (sb.length() > 0) {
                    sb.append(", ");
                }
                sb.append(of6.M0(2131745325, null));
            }
            b0.G(R.raw.passcode_lock_close, 3, of6.a0("SendPlainTextRestrictionHint", null, 2131745307, sb.toString())).j();
        }
    }

    public final void k(boolean z) {
        bw1 bw1Var;
        if (this.B6 >= 0) {
            ConnectionsManager.getInstance(this.R).cancelRequest(this.B6, true);
            this.B6 = -1;
        }
        fy1 fy1Var = this.E6;
        if (fy1Var != null) {
            ol.r(fy1Var);
            this.E6 = null;
        }
        this.C6 = false;
        kc kcVar = this.z6;
        if (kcVar != null) {
            kcVar.e(false);
        }
        m();
        if (!z || (bw1Var = this.E3) == null) {
            return;
        }
        b41.b0(bw1Var).Q(R.raw.error, 36, "Couldn't rewrite the message. It wasn't sent.").j();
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
        vy1 vy1Var;
        w87 w87Var;
        u87 u87Var;
        ArrayList arrayList;
        r rVar;
        boolean z;
        w87 w87Var2;
        c02 s;
        by5 by5Var;
        boolean z2;
        boolean z3;
        boolean z4;
        String str;
        ArrayList arrayList2;
        vy1 vy1Var2;
        byte b = 0;
        if (!c()) {
            byte b2 = 5;
            bw1 bw1Var = this.E3;
            if ((bw1Var == null || bw1Var.g4 != 5) && !this.O7.f) {
                boolean z5 = this.l6;
                byte b3 = 16;
                dy1 dy1Var = this.K0;
                rtb rtbVar = this.K4;
                byte b4 = 1;
                if (z5 || !(((vy1Var = this.F0) != null && !TextUtils.isEmpty(vy1Var.getText())) || bw1Var == null || (w87Var = bw1Var.x5) == null || (u87Var = w87Var.b) == null || (arrayList = u87Var.e) == null || arrayList.isEmpty())) {
                    boolean z6 = bw1Var != null && lhc.D(bw1Var.i());
                    if (this.P0 == null) {
                        ActionBarPopupWindow$ActionBarPopupWindowLayout actionBarPopupWindow$ActionBarPopupWindowLayout = new ActionBarPopupWindow$ActionBarPopupWindowLayout(this.D3, rtbVar);
                        this.P0 = actionBarPopupWindow$ActionBarPopupWindowLayout;
                        actionBarPopupWindow$ActionBarPopupWindowLayout.setAnimationEnabled(false);
                        this.P0.setOnTouchListener(new oy1(this));
                        this.P0.setDispatchKeyEventListener(new gx1(this));
                        this.P0.setShownFromBottom(false);
                        boolean z7 = bw1Var != null && bw1Var.M4();
                        boolean z8 = !z6 && (this.H0 <= 0 || c());
                        if (z7) {
                            boolean z9 = !z8;
                            a8 a8Var = new a8(0, this.K4, getContext(), true, z9);
                            this.r6 = a8Var;
                            if (z6) {
                                a8Var.j(of6.M0(2131745229, null), R.drawable.msg_calendar2, null);
                            } else {
                                a8Var.j(of6.M0(2131745574, null), R.drawable.msg_calendar2, null);
                            }
                            this.r6.setMinimumWidth(ol.M(196.0f));
                            this.r6.setOnClickListener(new rw1(this, (byte) 14));
                            this.P0.a(this.r6, sye.o(-1, 44));
                            boolean z10 = lka.a;
                            SharedPreferences.Editor edit = yg7.e1().edit();
                            edit.putInt("scheduledHintShows", 3);
                            edit.apply();
                            if (!z6 && this.F3 > 0) {
                                a8 a8Var2 = new a8(0, this.K4, getContext(), true, z9);
                                this.c = a8Var2;
                                a8Var2.j(of6.M0(2131745301, null), R.drawable.msg_online, null);
                                this.c.setMinimumWidth(ol.M(196.0f));
                                this.c.setOnClickListener(new rw1(this, (byte) 15));
                                this.P0.a(this.c, sye.o(-1, 44));
                            }
                        }
                        if (z8) {
                            a8 a8Var3 = new a8(0, this.K4, getContext(), !z7, true);
                            user = null;
                            a8Var3.j(of6.M0(2131745298, null), R.drawable.input_notify_off, null);
                            a8Var3.setMinimumWidth(ol.M(196.0f));
                            a8Var3.setOnClickListener(new rw1(this, b3));
                            this.P0.a(a8Var3, sye.o(-1, 44));
                        } else {
                            user = null;
                        }
                        py1 py1Var = new py1(this, this.P0);
                        this.O0 = py1Var;
                        py1Var.b = false;
                        py1Var.setAnimationStyle(R.style.PopupContextAnimation2);
                        this.O0.setOutsideTouchable(true);
                        this.O0.setClippingEnabled(true);
                        this.O0.setInputMethodMode(2);
                        this.O0.setSoftInputMode(0);
                        this.O0.getContentView().setFocusableInTouchMode(true);
                        boolean z11 = lka.a;
                        SharedPreferences.Editor edit2 = yg7.e1().edit();
                        edit2.putInt("scheduledOrNoSoundHintShows", 3);
                        edit2.apply();
                        zz1 zz1Var = this.O3;
                        if (zz1Var != null) {
                            zz1Var.O1();
                        }
                    } else {
                        user = null;
                    }
                    a8 a8Var4 = this.r6;
                    if (a8Var4 != null) {
                        a8Var4.setVisibility(this.P ? 8 : 0);
                    }
                    if (this.c != null) {
                        TLRPC.User i = bw1Var == null ? user : bw1Var.i();
                        if (i != null && !i.bot) {
                            TLRPC.UserStatus userStatus = i.status;
                            if (!(userStatus instanceof TLRPC.TL_userStatusEmpty) && !(userStatus instanceof TLRPC.TL_userStatusOnline) && !(userStatus instanceof TLRPC.TL_userStatusRecently) && !(userStatus instanceof TLRPC.TL_userStatusLastMonth) && !(userStatus instanceof TLRPC.TL_userStatusLastWeek)) {
                                this.c.setVisibility(0);
                            }
                        }
                        this.c.setVisibility(8);
                    }
                    this.P0.setupRadialSelectors(J0(wtb.I5));
                    this.P0.measure(View.MeasureSpec.makeMeasureSpec(ol.M(1000.0f), TLObject.FLAG_31), View.MeasureSpec.makeMeasureSpec(ol.M(1000.0f), TLObject.FLAG_31));
                    this.O0.setFocusable(true);
                    int[] iArr = this.C3;
                    view.getLocationInWindow(iArr);
                    if (this.o3) {
                        int measuredHeight2 = getMeasuredHeight();
                        View view2 = this.v2;
                        if (measuredHeight2 > ol.M((view2 == null || view2.getVisibility() != 0) ? 58.0f : 102.0f)) {
                            measuredHeight = view.getMeasuredHeight() + iArr[1];
                            this.O0.showAtLocation(view, 51, ol.M(8.0f) + ((view.getMeasuredWidth() + iArr[0]) - this.P0.getMeasuredWidth()), measuredHeight);
                            this.O0.b();
                            dy1Var.invalidate();
                            view.performHapticFeedback(3, 2);
                            return true;
                        }
                    }
                    measuredHeight = (iArr[1] - this.P0.getMeasuredHeight()) - ol.M(2.0f);
                    this.O0.showAtLocation(view, 51, ol.M(8.0f) + ((view.getMeasuredWidth() + iArr[0]) - this.P0.getMeasuredWidth()), measuredHeight);
                    this.O0.b();
                    dy1Var.invalidate();
                    view.performHapticFeedback(3, 2);
                    return true;
                }
                sa7 sa7Var = this.M0;
                if (sa7Var != null) {
                    sa7Var.f(false);
                }
                ol.r(this.q6);
                qy1 qy1Var = new qy1(this, getContext(), rtbVar, b);
                this.M0 = qy1Var;
                qy1Var.setOnDismissListener(new cx1(this, b4));
                boolean z12 = (this.S3 == null && ((vy1Var2 = this.F0) == null || TextUtils.isEmpty(vy1Var2.getText()))) ? false : true;
                ArrayList arrayList3 = new ArrayList();
                if (this.t2 != null) {
                    TLRPC.TL_message tL_message = new TLRPC.TL_message();
                    tL_message.id = 0;
                    tL_message.out = true;
                    tL_message.peer_id = yg7.s1(this.R).y1(this.F3);
                    tL_message.from_id = yg7.s1(this.R).y1(xgc.h(this.R).e());
                    tL_message.rich_message = this.t2;
                    s87 s87Var = new s87(this.R, tL_message, false, true);
                    s87 s87Var2 = this.I3;
                    if (s87Var2 != null && !s87Var2.p) {
                        s87Var.C = s87Var2;
                    }
                    s87Var.W2 = Boolean.TRUE;
                    s87Var.n0(null);
                    s87Var.w1 = true;
                    s87Var.B0 = true;
                    arrayList3.add(s87Var);
                } else if (this.Q3 != null) {
                    TLRPC.TL_message tL_message2 = new TLRPC.TL_message();
                    tL_message2.id = 0;
                    tL_message2.out = true;
                    tL_message2.peer_id = yg7.s1(this.R).y1(this.F3);
                    tL_message2.from_id = yg7.s1(this.R).y1(xgc.h(this.R).e());
                    TLRPC.TL_messageMediaDocument tL_messageMediaDocument = new TLRPC.TL_messageMediaDocument();
                    tL_message2.media = tL_messageMediaDocument;
                    tL_messageMediaDocument.voice = true;
                    tL_messageMediaDocument.document = this.Q3;
                    tL_message2.send_state = 1;
                    tL_message2.attachPath = this.R3;
                    s87 s87Var3 = new s87(this.R, tL_message2, false, true);
                    s87 s87Var4 = this.I3;
                    if (s87Var4 != null && !s87Var4.p) {
                        s87Var3.C = s87Var4;
                    }
                    s87Var3.W2 = Boolean.TRUE;
                    s87Var3.n0(null);
                    s87Var3.w1 = true;
                    s87Var3.B0 = true;
                    arrayList3.add(s87Var3);
                } else if (z12) {
                    TLRPC.TL_message tL_message3 = new TLRPC.TL_message();
                    tL_message3.id = 0;
                    tL_message3.out = true;
                    tL_message3.peer_id = yg7.s1(this.R).y1(this.F3);
                    tL_message3.from_id = yg7.s1(this.R).y1(xgc.h(this.R).e());
                    vy1 vy1Var3 = this.F0;
                    CharSequence[] charSequenceArr = {new SpannableStringBuilder(vy1Var3 == null ? "" : vy1Var3.getTextToUse())};
                    s87.d(charSequenceArr[0], true);
                    tL_message3.entities.addAll(gw6.d0(this.R).Y(charSequenceArr, true, true));
                    tL_message3.message = charSequenceArr[0].toString();
                    s87 s87Var5 = this.I3;
                    if (s87Var5 != null && !s87Var5.p) {
                        TLRPC.TL_messageReplyHeader tL_messageReplyHeader = new TLRPC.TL_messageReplyHeader();
                        s87 s87Var6 = this.J3;
                        if (s87Var6 != null) {
                            tL_messageReplyHeader.flags |= 2;
                            tL_messageReplyHeader.reply_to_top_id = s87Var6.e1();
                        }
                        tL_messageReplyHeader.flags |= 16;
                        tL_messageReplyHeader.reply_to_msg_id = this.I3.e1();
                        tL_message3.reply_to = tL_messageReplyHeader;
                    }
                    if (this.M3 != null) {
                        TLRPC.TL_messageMediaWebPage tL_messageMediaWebPage = new TLRPC.TL_messageMediaWebPage();
                        tL_messageMediaWebPage.webpage = this.M3;
                        if (bw1Var != null && (w87Var2 = bw1Var.x5) != null && w87Var2.o) {
                            boolean z13 = w87Var2.q;
                            tL_messageMediaWebPage.force_small_media = z13;
                            tL_messageMediaWebPage.force_large_media = !z13;
                            tL_message3.invert_media = w87Var2.r;
                        }
                        tL_message3.media = tL_messageMediaWebPage;
                    }
                    s87 s87Var7 = new s87(this.R, tL_message3, false, false);
                    s87 s87Var8 = this.I3;
                    if (s87Var8 != null && !s87Var8.p) {
                        s87Var7.C = s87Var8;
                    }
                    s87Var7.B0 = true;
                    s87Var7.W2 = Boolean.TRUE;
                    s87Var7.D = 0;
                    s87Var7.n0(null);
                    s87Var7.w1 = true;
                    arrayList3.add(s87Var7);
                } else if (bw1Var != null && (rVar = bw1Var.q3) != null && rVar.getTextureView() != null) {
                    sa7 sa7Var2 = this.M0;
                    TextureView textureView = bw1Var.q3.getTextureView();
                    sa7Var2.getClass();
                    if (textureView != null) {
                        sa7Var2.l0 = new RectF();
                        int[] iArr2 = new int[2];
                        textureView.getLocationOnScreen(iArr2);
                        sa7Var2.l0.set(iArr2[0], iArr2[1], textureView.getWidth() + r10, textureView.getHeight() + iArr2[1]);
                    }
                    z = true;
                    this.M0.r(arrayList3);
                    if (z12 && this.Q3 == null) {
                        sa7 sa7Var3 = this.M0;
                        vy1 vy1Var4 = this.F0;
                        c cVar = new c(this, (byte) 26);
                        lx1 lx1Var = new lx1(this, b);
                        sa7Var3.S = vy1Var4;
                        sa7Var3.U = cVar;
                        sa7Var3.V = lx1Var;
                    }
                    s = this.M0.s(dy1Var, true, new v6(b4, this, z12));
                    if (s != null && this.z6 != null && z12 && this.Q3 == null && mc.b(this.R, l()) != null) {
                        kc kcVar = this.z6;
                        s.h0 = kcVar;
                        arrayList2 = kcVar.Q;
                        if (!arrayList2.contains(s)) {
                            arrayList2.add(s);
                        }
                        s.invalidate();
                        this.M0.setOnDismissListener(new kf(this, this.z6, s, b2));
                    }
                    if ((!z12 || z) && this.F3 >= 0) {
                        this.M0.a(bw1Var);
                        this.M0.p(this.p7);
                    }
                    by5 I = by5.I(this, rtbVar, dy1Var);
                    if (bw1Var == null && !bw1Var.y() && !this.l6 && l() != 0 && mc.b(this.R, l()) != null) {
                        I.a(0, d1(), of6.M0(2131755004, null), null, wtb.F8, wtb.E8, new hx1(this, (byte) 14));
                        z2 = true;
                        by5Var = I;
                    } else if (E()) {
                        by5Var = I;
                        z2 = false;
                    } else {
                        I.a(0, d1(), of6.M0(2131754948, null), null, wtb.F8, wtb.E8, new hx1(this, (byte) 10));
                        by5Var = I;
                        z2 = true;
                    }
                    z3 = bw1Var == null && lhc.D(bw1Var.i());
                    z4 = bw1Var == null && bw1Var.M4();
                    if (!z3 || (this.H0 > 0 && !c())) {
                        b4 = 0;
                    }
                    if (z2 && (z4 || b4 != 0 || (bw1Var != null && this.O3 != null && ne2.p0(bw1Var.e)))) {
                        by5Var.k();
                    }
                    if (z4) {
                        by5Var.b(R.drawable.msg_calendar2, of6.M0(z3 ? 2131745229 : 2131745574, null), new hx1(this, (byte) 11), false);
                        if (!z3 && this.F3 > 0) {
                            by5Var.b(R.drawable.msg_online, of6.M0(2131745301, null), new hx1(this, (byte) 12), false);
                            this.c = by5Var.B();
                        }
                    }
                    if (bw1Var == null && this.O3 != null && ne2.p0(bw1Var.e)) {
                        str = null;
                        by5Var.b(R.drawable.input_suggest_paid_24, of6.M0(2131746785, null), new hx1(this, (byte) 13), false);
                    } else {
                        str = null;
                    }
                    if (b4 != 0) {
                        by5Var.b(R.drawable.input_notify_off, of6.M0(2131745298, str), new xw1(this, z12, (byte) 3), false);
                    }
                    by5Var.b0();
                    if (this.c != null) {
                        TLRPC.User i2 = bw1Var == null ? null : bw1Var.i();
                        if (i2 != null && !i2.bot) {
                            TLRPC.UserStatus userStatus2 = i2.status;
                            if (!(userStatus2 instanceof TLRPC.TL_userStatusEmpty) && !(userStatus2 instanceof TLRPC.TL_userStatusOnline) && !(userStatus2 instanceof TLRPC.TL_userStatusRecently) && !(userStatus2 instanceof TLRPC.TL_userStatusLastMonth) && !(userStatus2 instanceof TLRPC.TL_userStatusLastWeek)) {
                                this.c.setVisibility(0);
                            }
                        }
                        this.c.setVisibility(8);
                    }
                    this.M0.q(by5Var);
                    this.M0.show();
                    view.performHapticFeedback(3, 2);
                    return false;
                }
                z = false;
                this.M0.r(arrayList3);
                if (z12) {
                    sa7 sa7Var32 = this.M0;
                    vy1 vy1Var42 = this.F0;
                    c cVar2 = new c(this, (byte) 26);
                    lx1 lx1Var2 = new lx1(this, b);
                    sa7Var32.S = vy1Var42;
                    sa7Var32.U = cVar2;
                    sa7Var32.V = lx1Var2;
                }
                s = this.M0.s(dy1Var, true, new v6(b4, this, z12));
                if (s != null) {
                    kc kcVar2 = this.z6;
                    s.h0 = kcVar2;
                    arrayList2 = kcVar2.Q;
                    if (!arrayList2.contains(s)) {
                    }
                    s.invalidate();
                    this.M0.setOnDismissListener(new kf(this, this.z6, s, b2));
                }
                if (!z12) {
                }
                this.M0.a(bw1Var);
                this.M0.p(this.p7);
                by5 I2 = by5.I(this, rtbVar, dy1Var);
                if (bw1Var == null) {
                }
                if (E()) {
                }
                if (bw1Var == null) {
                }
                if (bw1Var == null) {
                }
                if (!z3) {
                }
                b4 = 0;
                if (z2) {
                    by5Var.k();
                }
                if (z4) {
                }
                if (bw1Var == null) {
                }
                str = null;
                if (b4 != 0) {
                }
                by5Var.b0();
                if (this.c != null) {
                }
                this.M0.q(by5Var);
                this.M0.show();
                view.performHapticFeedback(3, 2);
                return false;
            }
        }
        return false;
    }

    public final void k2(boolean z) {
        bw1 bw1Var;
        cp3 cp3Var = this.j1;
        boolean z2 = true;
        boolean z3 = cp3Var != null && cp3Var.q();
        if (z3 || (!(this.s2 || z) || (bw1Var = this.E3) == null || bw1Var.y() || this.O2 != null)) {
            z2 = false;
        } else {
            yg7.s1(this.R);
            boolean z4 = d21.a;
        }
        if (this.w6 == z2) {
            return;
        }
        this.w6 = z2;
        ImageView imageView = this.j2;
        imageView.setVisibility(0);
        imageView.animate().alpha(z2 ? 1.0f : 0.0f).scaleX(z2 ? 1.0f : z3 ? 0.85f : 0.6f).scaleY(z2 ? 1.0f : z3 ? 0.85f : 0.6f).setInterpolator(j63.h).setDuration((z3 || this.x6) ? 150L : 420L).withEndAction(new xw1(this, z2, (byte) 2)).start();
    }

    public final long l() {
        bw1 bw1Var = this.E3;
        return bw1Var != null ? bw1Var.a() : this.F3;
    }

    public final boolean l0(View view, float[] fArr) {
        if (view == null || view.getWidth() <= 0 || !(view.getParent() instanceof View)) {
            return false;
        }
        ((View) view.getParent()).getLocationInWindow(this.h7);
        fArr[0] = (view.getWidth() / 2.0f) + view.getX() + r4[0];
        fArr[1] = (view.getHeight() / 2.0f) + view.getY() + r4[1];
        return true;
    }

    public final void l1() {
        int height = this.b2.getHeight();
        if (!this.o3) {
            height -= this.p3;
        }
        zz1 zz1Var = this.O3;
        if (zz1Var != null) {
            zz1Var.C1(height);
        }
        if (this.v2 != null) {
            int currentActionBarHeight = org.telegram.ui.ActionBar.a.getCurrentActionBarHeight() + ol.M(72.0f);
            boolean z = this.W3;
            cn0 cn0Var = this.M7;
            if (height < currentActionBarHeight) {
                if (z) {
                    this.W3 = false;
                    if (this.V3) {
                        cn0Var.a(false, false);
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
                cn0Var.a(true, false);
            }
        }
    }

    public final boolean l2() {
        ImageView imageView;
        if (this.O == null && (imageView = this.l2) != null && imageView.getVisibility() == 0) {
            byte b = 2;
            if (yg7.e1().getInt("channelsuggesthint2", 0) < 2) {
                ek5 ek5Var = new ek5(getContext(), 3);
                this.O = ek5Var;
                ek5Var.r(13.0f);
                setHintGlass(this.O);
                this.O.q(true);
                this.O.u(of6.a0(null, null, 2131744061, jr4.i(this.R, this.F3)));
                this.O.setPadding(ol.M(12.0f), 0, ol.M(12.0f), 0);
                this.O.p(1.0f, -((getWidth() - ol.M(12.0f)) - ((this.l2.getMeasuredWidth() / 2.0f) + (this.l2.getX() + (this.e2.getX() + this.n2.getX())))));
                addView(this.O, sye.d(-1, 200.0f, 48, 0.0f, -192.0f, 0.0f, 0.0f));
                ek5 ek5Var2 = this.O;
                ek5Var2.r0 = new hx1(this, b);
                ek5Var2.d = 8000L;
                ek5Var2.w();
                yg7.e1().edit().putInt("channelsuggesthint2", yg7.e1().getInt("channelsuggesthint2", 0) + 1).apply();
                return true;
            }
        }
        return false;
    }

    public final void m() {
        kc kcVar = this.z6;
        if (kcVar == null || !kcVar.d) {
            return;
        }
        kcVar.d = false;
        kcVar.d();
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
        yg7.e1().edit().putInt("aihintshown", 3).apply();
        yg7.s1(this.R).Q1().b();
        bw1 bw1Var = this.E3;
        long a = bw1Var != null ? bw1Var.a() : this.F3;
        if (!this.s2) {
            vy1 vy1Var = this.F0;
            if (vy1Var == null) {
                return;
            }
            n1(vy1Var.getText(), new lx1(this, (byte) 2));
            return;
        }
        if (this.t2 != null) {
            b1 b1Var = new b1(getContext(), this.K4);
            b1Var.j1(this.t2);
            b1Var.b2 = new lx1(this, (byte) 1);
            mx1 mx1Var = new mx1(this, a, (byte) 0);
            b1Var.c2 = a;
            b1Var.f2 = mx1Var;
            b1Var.show();
        }
    }

    public final void m2() {
        n2(true, false);
    }

    public final ValueAnimator n(float f) {
        ValueAnimator ofFloat = ValueAnimator.ofFloat(this.y2.a, f);
        ofFloat.addUpdateListener(new sw1(this, (byte) 6));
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
                ol.e3(new hx1(this, (byte) 17), 120L);
            } catch (Throwable th) {
                this.D1 = false;
                throw th;
            }
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final void n1(CharSequence charSequence, pic picVar) {
        if (this.F0 == null) {
            return;
        }
        bw1 bw1Var = this.E3;
        long a = bw1Var != null ? bw1Var.a() : this.F3;
        Object[] objArr = 0;
        byte b = 1;
        boolean z = mc.b(this.R, l()) != null;
        b1 b1Var = new b1(getContext(), this.K4);
        b1Var.G0 = new nx1(this, z, objArr == true ? 1 : 0);
        b1Var.k1(charSequence);
        b1Var.P2 = new hx1(this, (byte) 23);
        b1Var.a2 = new y0(this, picVar, (byte) 29);
        b1Var.i1(a, this.O2 != null, new mx1(this, a, b));
        b1Var.show();
    }

    public final void n2(boolean z, boolean z2) {
        if (this.v2 == null || this.U3 || getVisibility() != 0) {
            tx1 tx1Var = this.f1;
            if ((tx1Var == null || tx1Var.getVisibility() != 0) && !this.w3 && this.K3 == null && this.I3 == null) {
                o1();
                return;
            }
            return;
        }
        tx1 tx1Var2 = this.f1;
        boolean z3 = (tx1Var2 == null || tx1Var2.getVisibility() != 0) && !this.w3 && this.K3 == null && (this.c3 == null || this.O2 != null);
        if (!z2 && z && z3 && !this.o3 && !U0()) {
            o1();
            hx1 hx1Var = this.W;
            if (hx1Var != null) {
                ol.r(hx1Var);
            }
            hx1 hx1Var2 = new hx1(this, (byte) 18);
            this.W = hx1Var2;
            ol.e3(hx1Var2, 200L);
            return;
        }
        this.V3 = true;
        this.U3 = true;
        if (this.W3) {
            this.M7.a(true, z);
            if (z3) {
                vy1 vy1Var = this.F0;
                if (vy1Var != null) {
                    vy1Var.requestFocus();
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
        if (z && alpha < 0.25f && (getSendButtonInternal() instanceof c02) && SystemClock.uptimeMillis() > this.H1) {
            c02 c02Var = (c02) getSendButtonInternal();
            c02Var.q0.e(true, 0.0f);
            c02Var.invalidate();
        }
        ValueAnimator ofFloat = ValueAnimator.ofFloat(0.0f, 1.0f);
        ofFloat.addUpdateListener(new ValueAnimator.AnimatorUpdateListener() { // from class: jx1
            @Override // android.animation.ValueAnimator.AnimatorUpdateListener
            public final void onAnimationUpdate(ValueAnimator valueAnimator) {
                int i = ChatActivityEnterView.Y7;
                float floatValue = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                ChatActivityEnterView chatActivityEnterView = ChatActivityEnterView.this;
                chatActivityEnterView.getSendButtonInternal().setAlpha(ol.S1(alpha, f, floatValue));
                chatActivityEnterView.getSendButtonInternal().setScaleX(ol.S1(scaleX, f2, floatValue));
                chatActivityEnterView.getSendButtonInternal().setScaleY(ol.S1(scaleY, f3, floatValue));
            }
        });
        return ofFloat;
    }

    public final void o0() {
        vy1 vy1Var;
        j0();
        cp3 cp3Var = this.j1;
        if (cp3Var != null && cp3Var.p0 && cp3Var.r == 1) {
            cp3Var.w();
        }
        vy1 vy1Var2 = this.F0;
        if (vy1Var2 != null && vy1Var2.length() > 0) {
            sx1 sx1Var = this.N4;
            sx1Var.getClass();
            ChatActivityEnterView chatActivityEnterView = sx1Var.b;
            chatActivityEnterView.h = 1.0f;
            chatActivityEnterView.x2();
            float f = this.B0 ? 0.5f : 1.0f;
            sx1 sx1Var2 = this.P4;
            sx1Var2.getClass();
            ChatActivityEnterView chatActivityEnterView2 = sx1Var2.b;
            chatActivityEnterView2.n = f;
            chatActivityEnterView2.x2();
        }
        this.Y6 = this.u3 && (vy1Var = this.F0) != null && vy1Var.length() > 0;
        try {
            n0();
            this.Y6 = false;
            vx1 vx1Var = this.R0;
            if (vx1Var != null) {
                vx1Var.invalidate();
            }
        } catch (Throwable th) {
            this.Y6 = false;
            throw th;
        }
    }

    public void o1() {
        if ((K0() && z()) || org.telegram.ui.ActionBar.e.hasSheets(this.E3)) {
            return;
        }
        zz1 zz1Var = this.O3;
        if (zz1Var != null) {
            zz1Var.W0();
        }
        vy1 vy1Var = this.F0;
        if (vy1Var == null || ol.F3(vy1Var)) {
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
        ofFloat2.setInterpolator(j63.h);
        ofFloat2.setDuration(250L);
        boolean z = lka.a;
        SharedPreferences.Editor edit = yg7.e1().edit();
        edit.putInt("lockRecordAudioVideoHint", 3);
        edit.apply();
        animatorSet.playTogether(ofFloat2, ofFloat, ObjectAnimator.ofFloat(this, "slideToCancelProgress", 1.0f).setDuration(200L), ObjectAnimator.ofFloat(this.Z1, "cancelToProgress", 1.0f));
        animatorSet.start();
        P2();
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void onAttachedToWindow() {
        super.onAttachedToWindow();
        L();
    }

    @Override // android.view.View
    public final void onConfigurationChanged(Configuration configuration) {
        super.onConfigurationChanged(configuration);
        ky1 ky1Var = this.r0;
        if (ky1Var != null) {
            ky1Var.e = false;
            ky1Var.dismiss();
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
        if (motionEvent.getAction() == 0 && (Y = ol.Y(this, motionEvent.getX(), motionEvent.getY())) != this.M && Y != this.N) {
            M0();
        }
        return super.onInterceptTouchEvent(motionEvent);
    }

    @Override // android.widget.FrameLayout, android.view.ViewGroup, android.view.View
    public final void onLayout(boolean z, int i, int i2, int i3, int i4) {
        sy1 sy1Var;
        super.onLayout(z, i, i2, i3, i4);
        if (this.z7 == -1 || (sy1Var = this.n0) == null) {
            return;
        }
        u86 u86Var = (u86) sy1Var.c.getLayoutManager();
        if (u86Var != null) {
            u86Var.g1(this.z7, this.A7);
        }
        this.z7 = -1;
    }

    @Override // android.widget.FrameLayout, android.view.View
    public final void onMeasure(int i, int i2) {
        tx1 tx1Var = this.o2;
        int measuredHeight = tx1Var.getMeasuredHeight();
        bq0 bq0Var = this.m0;
        ImageView imageView = this.S0;
        vx1 vx1Var = this.R0;
        int i3 = 0;
        if (bq0Var == null || bq0Var.getTag() == null) {
            oda odaVar = this.q0;
            if (odaVar == null || odaVar.getVisibility() != 0) {
                ((ViewGroup.MarginLayoutParams) vx1Var.getLayoutParams()).leftMargin = ol.M(3.0f);
                if (imageView != null) {
                    ((ViewGroup.MarginLayoutParams) imageView.getLayoutParams()).leftMargin = ol.M(3.0f);
                }
                vy1 vy1Var = this.F0;
                if (vy1Var != null) {
                    ((ViewGroup.MarginLayoutParams) vy1Var.getLayoutParams()).leftMargin = ol.M(50.0f);
                }
                ip9 ip9Var = this.r2;
                if (ip9Var != null) {
                    ((ViewGroup.MarginLayoutParams) ip9Var.getLayoutParams()).leftMargin = ol.M(50.0f);
                }
            } else {
                int i4 = this.q0.getLayoutParams().width;
                this.q0.measure(View.MeasureSpec.makeMeasureSpec(i4, TLObject.FLAG_30), View.MeasureSpec.makeMeasureSpec(this.q0.getLayoutParams().height, TLObject.FLAG_30));
                ((ViewGroup.MarginLayoutParams) vx1Var.getLayoutParams()).leftMargin = ol.M(7.0f) + i4;
                if (imageView != null) {
                    ((ViewGroup.MarginLayoutParams) imageView.getLayoutParams()).leftMargin = ol.M(7.0f) + i4;
                }
                vy1 vy1Var2 = this.F0;
                if (vy1Var2 != null) {
                    ((ViewGroup.MarginLayoutParams) vy1Var2.getLayoutParams()).leftMargin = ol.M(54.0f) + i4;
                }
                ip9 ip9Var2 = this.r2;
                if (ip9Var2 != null) {
                    ((ViewGroup.MarginLayoutParams) ip9Var2.getLayoutParams()).leftMargin = ol.M(54.0f) + i4;
                }
            }
        } else {
            this.m0.measure(i, i2);
            ViewGroup.MarginLayoutParams marginLayoutParams = (ViewGroup.MarginLayoutParams) vx1Var.getLayoutParams();
            int M = ol.M(10.0f);
            bq0 bq0Var2 = this.m0;
            marginLayoutParams.leftMargin = M + (bq0Var2 == null ? 0 : bq0Var2.getMeasuredWidth());
            if (imageView != null) {
                ViewGroup.MarginLayoutParams marginLayoutParams2 = (ViewGroup.MarginLayoutParams) imageView.getLayoutParams();
                int M2 = ol.M(10.0f);
                bq0 bq0Var3 = this.m0;
                marginLayoutParams2.leftMargin = M2 + (bq0Var3 == null ? 0 : bq0Var3.getMeasuredWidth());
            }
            vy1 vy1Var3 = this.F0;
            if (vy1Var3 != null) {
                ViewGroup.MarginLayoutParams marginLayoutParams3 = (ViewGroup.MarginLayoutParams) vy1Var3.getLayoutParams();
                int M3 = ol.M(57.0f);
                bq0 bq0Var4 = this.m0;
                marginLayoutParams3.leftMargin = M3 + (bq0Var4 == null ? 0 : bq0Var4.getMeasuredWidth());
            }
            ip9 ip9Var3 = this.r2;
            if (ip9Var3 != null) {
                ViewGroup.MarginLayoutParams marginLayoutParams4 = (ViewGroup.MarginLayoutParams) ip9Var3.getLayoutParams();
                int M4 = ol.M(57.0f);
                bq0 bq0Var5 = this.m0;
                marginLayoutParams4.leftMargin = M4 + (bq0Var5 == null ? 0 : bq0Var5.getMeasuredWidth());
            }
        }
        u2();
        super.onMeasure(i, i2);
        fw1 fw1Var = this.l0;
        if (fw1Var != null) {
            bq0 bq0Var6 = this.m0;
            if (bq0Var6 != null) {
                fw1Var.setMeasuredButtonWidth(bq0Var6.getMeasuredWidth());
            }
            this.l0.getLayoutParams().height = getMeasuredHeight() - ol.M(2.0f);
            measureChild(this.l0, i, i2);
        }
        S();
        T();
        if (measuredHeight <= 0 || tx1Var.getMeasuredHeight() == measuredHeight) {
            return;
        }
        while (i3 < 2) {
            ImageView imageView2 = i3 == 0 ? this.i2 : this.j2;
            imageView2.setTranslationY((imageView2.getTranslationY() + tx1Var.getMeasuredHeight()) - measuredHeight);
            imageView2.animate().translationY(0.0f).setInterpolator(j63.h).setDuration(420L).start();
            i3++;
        }
        ek5 ek5Var = this.N;
        if (ek5Var != null) {
            ek5Var.setTranslationY((ek5Var.getTranslationY() + tx1Var.getMeasuredHeight()) - measuredHeight);
            np8.t(this.N.animate().translationY(0.0f), j63.h, 420L);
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
        smc smcVar = this.g1;
        if (smcVar != null) {
            ArrayList arrayList = smcVar.w;
            if (smcVar.O.isEmpty()) {
                for (int i5 = 0; i5 < arrayList.size(); i5++) {
                    Bitmap bitmap = (Bitmap) arrayList.get(i5);
                    if (bitmap != null) {
                        bitmap.recycle();
                    }
                }
            }
            arrayList.clear();
            pmc pmcVar = smcVar.x;
            if (pmcVar != null) {
                pmcVar.cancel(true);
                smcVar.x = null;
            }
            smcVar.invalidate();
        }
    }

    public final void p() {
        float min;
        n79 n79Var = this.h1;
        if (n79Var == null || n79Var.getAnimatedDrawable() != this.D5) {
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
            float M = ol.M(12.0f);
            this.h1.setPivotX(r5.getWidth() / 2.0f);
            this.h1.setPivotY((r5.getHeight() / 2.0f) + M);
            this.h1.setRotation(f4);
            if (this.i1 != null) {
                double radians = Math.toRadians(f4);
                float M2 = M + ol.M(3.0f);
                fb9 fb9Var = this.i1;
                float sin = ((float) Math.sin(radians)) * M2;
                float cos = (1.0f - ((float) Math.cos(radians))) * M2;
                e1b e1bVar = fb9Var.I0;
                e1bVar.S = sin;
                e1bVar.T = cos;
                fb9Var.invalidate();
            }
        }
    }

    public final void p0() {
        if (!this.k1 || this.N2 || this.u3) {
            return;
        }
        cp3 cp3Var = this.j1;
        if (cp3Var == null || !cp3Var.q()) {
            if ((this.A0 && !this.U7 && mpe.a(getContext())) != this.l1) {
                this.q1.run();
            }
        }
    }

    public final void p1() {
        if (K0() && z()) {
            return;
        }
        bw1 bw1Var = this.E3;
        if (org.telegram.ui.ActionBar.e.hasSheets(bw1Var)) {
            return;
        }
        i2((ol.D || ol.E || (bw1Var != null && bw1Var.isInBubbleMode()) || this.Y2) ? 0 : 2, 0, true, true);
        zz1 zz1Var = this.O3;
        if (zz1Var != null) {
            zz1Var.W0();
        }
        vy1 vy1Var = this.F0;
        if (vy1Var != null) {
            vy1Var.requestFocus();
        }
        ol.F3(this.F0);
        if (this.Y2) {
            this.a3 = true;
            return;
        }
        if (ol.D || this.o3 || ol.E) {
            return;
        }
        if (bw1Var == null || !bw1Var.isInBubbleMode()) {
            this.Z3 = true;
            oz1 oz1Var = this.V0;
            if (oz1Var != null) {
                oz1Var.onTouchEvent(MotionEvent.obtain(SystemClock.uptimeMillis(), SystemClock.uptimeMillis(), 3, 0.0f, 0.0f, 0));
            }
            fy1 fy1Var = this.g4;
            ol.r(fy1Var);
            ol.e3(fy1Var, 100L);
        }
    }

    public final boolean p2() {
        bw1 bw1Var = this.E3;
        TLRPC.EncryptedChat encryptedChat = bw1Var != null ? bw1Var.h : null;
        return encryptedChat == null || ol.X0(encryptedChat.layer) >= 101;
    }

    public final void q0(boolean z, boolean z2) {
        ValueAnimator valueAnimator = this.W6;
        if (valueAnimator != null) {
            valueAnimator.cancel();
            this.W6 = null;
        }
        this.U6 = z;
        RecordCircle recordCircle = this.C2;
        if (recordCircle != null && this.u3 && z) {
            recordCircle.setAmplitude(0.0d);
        }
        if (z2) {
            ValueAnimator ofFloat = ValueAnimator.ofFloat(this.V6, z ? 1.0f : 0.0f);
            this.W6 = ofFloat;
            ofFloat.addUpdateListener(new sw1(this, (byte) 8));
            this.W6.setDuration(220L);
            this.W6.setInterpolator(j63.g);
            this.W6.start();
            return;
        }
        this.V6 = z ? 1.0f : 0.0f;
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
        bw1 bw1Var;
        Editable editable;
        gm9 gm9Var;
        CharSequence[] charSequenceArr;
        ArrayList Y;
        if (this.F0 == null || (bw1Var = this.E3) == null) {
            return;
        }
        yg7.s1(this.R);
        boolean z = d21.a;
        TL_iv.RichMessage richMessage = this.t2;
        if (richMessage != null) {
            gm9Var = new gm9(richMessage);
        } else {
            Editable text = this.F0.getText();
            if (!TextUtils.isEmpty(text) && TextUtils.indexOf((CharSequence) text, '`') >= 0) {
                try {
                    charSequenceArr = new CharSequence[]{new SpannableStringBuilder(text)};
                    Y = gw6.d0(this.R).Y(charSequenceArr, true, true);
                } catch (Exception e) {
                    ue4.g(e, true);
                }
                if (Y != null && !Y.isEmpty()) {
                    editable = new SpannableStringBuilder(charSequenceArr[0]);
                    s87.b(editable, Y, false, false, false, false, 0);
                    gm9 gm9Var2 = new gm9(editable);
                    if (editable == text) {
                        int selectionStart = this.F0.getSelectionStart();
                        int selectionEnd = this.F0.getSelectionEnd();
                        if (selectionStart < 0) {
                            selectionStart = this.F0.length();
                        }
                        if (selectionEnd < 0) {
                            selectionEnd = selectionStart;
                        }
                        gm9Var2.c = selectionStart;
                        gm9Var2.d = selectionEnd;
                    }
                    gm9Var2.M = new hx1(this, (byte) 7);
                    gm9Var = gm9Var2;
                }
            }
            editable = text;
            gm9 gm9Var22 = new gm9(editable);
            if (editable == text) {
            }
            gm9Var22.M = new hx1(this, (byte) 7);
            gm9Var = gm9Var22;
        }
        gm9Var.setResourceProvider(this.K4);
        gm9Var.K = bw1Var;
        gm9Var.s = bw1Var.U;
        gm9Var.w = bw1Var.a0;
        gm9Var.L = new hx1(this, (byte) 8);
        bw1Var.presentFragment(gm9Var);
    }

    public final void q2() {
        dy1 dy1Var = this.K0;
        if (dy1Var != null) {
            boolean z = mc.b(this.R, l()) != null;
            kc kcVar = this.z6;
            if (kcVar == null) {
                if (!z) {
                    return;
                }
                kcVar = new kc(dy1Var);
                this.z6 = kcVar;
                dy1Var.h0 = kcVar;
                dy1Var.j0 = this;
            }
            if (kcVar.b != z) {
                kcVar.b = z;
                kcVar.d();
            }
            if (z) {
                C0();
            }
        }
    }

    public final void r(boolean z) {
        k79 k79Var;
        boolean z2 = (this.d1 || this.i1 == null) ? false : true;
        this.a6 = z2;
        boolean z3 = this.J1;
        rc rcVar = this.W1;
        if (z3 == z2) {
            if (!z2) {
                return;
            }
            if (this.S1 != null) {
                c2(false, false);
                V1(z);
                ol.r(rcVar);
                ol.e3(rcVar, 700L);
                return;
            }
        }
        this.J1 = z2;
        this.i1.setNewStyle(z2);
        FrameLayout.LayoutParams layoutParams = (FrameLayout.LayoutParams) this.i1.getLayoutParams();
        layoutParams.height = ol.M(32.0f);
        layoutParams.gravity = z2 ? 83 : 19;
        layoutParams.bottomMargin = z2 ? ol.M(6.0f) : 0;
        layoutParams.leftMargin = ol.M(z2 ? 45.0f : 44.0f);
        layoutParams.rightMargin = ol.M(z2 ? 5.0f : 4.0f);
        this.i1.setLayoutParams(layoutParams);
        smc smcVar = this.g1;
        if (smcVar != null) {
            FrameLayout.LayoutParams layoutParams2 = (FrameLayout.LayoutParams) smcVar.getLayoutParams();
            layoutParams2.leftMargin = ol.M(z2 ? 45.0f : 56.0f);
            layoutParams2.rightMargin = ol.M(z2 ? 5.0f : 8.0f);
            this.g1.setLayoutParams(layoutParams2);
        }
        n79 n79Var = this.h1;
        if (n79Var != null) {
            FrameLayout.LayoutParams layoutParams3 = (FrameLayout.LayoutParams) n79Var.getLayoutParams();
            layoutParams3.gravity = z2 ? 83 : 51;
            this.h1.setLayoutParams(layoutParams3);
            if (z2) {
                if (this.D5 == null) {
                    k79 k79Var2 = new k79(R.raw.chat_audio_record_delete_outline, ol.M(28.0f), ol.M(28.0f), false, null);
                    this.D5 = k79Var2;
                    k79Var2.F(true);
                }
                k79Var = this.D5;
            } else {
                k79Var = this.E5;
            }
            if (k79Var != null && this.h1.getAnimatedDrawable() != k79Var) {
                this.h1.setAnimation(k79Var);
                k79Var.p0 = k79Var != this.D5;
                E2();
                this.h1.setProgress(0.0f);
            }
        }
        this.f1.setClipChildren(!z2);
        FrameLayout.LayoutParams layoutParams4 = (FrameLayout.LayoutParams) this.f1.getLayoutParams();
        layoutParams4.height = z2 ? -2 : ol.M(44.0f);
        this.f1.setLayoutParams(layoutParams4);
        this.f1.setMinimumHeight(z2 ? ol.M(44.0f) : 0);
        if (!z2) {
            V1(false);
            this.i1.setNewStyleDelegate(null);
            euc eucVar = this.S1;
            if (eucVar != null) {
                this.f1.removeView(eucVar);
                this.S1 = null;
                return;
            }
            return;
        }
        this.i1.setNewStyleDelegate(new hy1(this));
        if (this.S1 == null) {
            euc eucVar2 = new euc(getContext(), this.K4, new iy1(this));
            this.S1 = eucVar2;
            this.f1.addView(eucVar2, sye.d(-1, -2.0f, 80, 48.0f, 0.0f, 0.0f, 0.0f));
        }
        c2(false, false);
        V1(z);
        ol.r(rcVar);
        ol.e3(rcVar, 700L);
    }

    public final boolean r0() {
        cp3 cp3Var;
        vy1 vy1Var;
        if (this.d7) {
            return true;
        }
        if (!this.l1 || (cp3Var = this.j1) == null || !cp3Var.r() || this.u3) {
            return false;
        }
        return (!this.j1.s() || this.j1.r == 2) && (vy1Var = this.F0) != null && vy1Var.length() > 0;
    }

    public final void r1(CharSequence charSequence, CharSequence charSequence2, String str) {
        bw1 bw1Var;
        if (this.F0 == null || (bw1Var = this.E3) == null) {
            return;
        }
        yg7.s1(this.R);
        boolean z = d21.a;
        gm9 gm9Var = new gm9(str);
        gm9Var.h = charSequence;
        gm9Var.n = charSequence2;
        gm9Var.setResourceProvider(this.K4);
        gm9Var.K = bw1Var;
        gm9Var.s = bw1Var.U;
        gm9Var.w = bw1Var.a0;
        gm9Var.M = new ow1(this, (byte) 18);
        gm9Var.L = new ow1(this, (byte) 19);
        bw1Var.presentFragment(gm9Var);
    }

    public final void r2() {
        float f;
        xx1 xx1Var = this.g2;
        if (xx1Var == null) {
            return;
        }
        float f2 = this.E + this.y + this.D7;
        dy1 dy1Var = this.K0;
        if (dy1Var != null) {
            f = dy1Var.getAlpha() * (-z00.d(56.0f, dy1Var.l(), 0));
        } else {
            f = 0.0f;
        }
        xx1Var.setTranslationX(f2 + f);
    }

    public final void s(float f) {
        float i = Utilities.i((f - 0.1f) / 0.9f, 1.0f, 0.0f);
        this.n = U2(0.12f, 0.6f, f) * (this.B0 ? 0.5f : 1.0f);
        float i2 = Utilities.i(i, 1.0f, 0.0f) - 1.0f;
        this.h = ol.S1(0.55f, 1.0f, z00.x(i2, 1.1f, i2, (2.1f * i2 * i2 * i2) + 1.0f));
        x2();
        this.R0.setRotation((1.0f - j63.h.getInterpolation(i)) * (-20.0f));
    }

    public final boolean s0() {
        cp3 cp3Var;
        return this.l1 && (cp3Var = this.j1) != null && cp3Var.r();
    }

    public final void s1() {
        ow1 ow1Var = new ow1(this, (byte) 3);
        if (p5f.b(this.R, this.F3) || yg7.s1(this.R).T3.contains(Long.valueOf(this.F3))) {
            ow1Var.run();
            return;
        }
        qj.n(this.E3, yg7.s1(this.R).X1(Long.valueOf(this.F3)), new kk1(this, ow1Var, (byte) 24), new ow1(this, (byte) 4));
    }

    public final void s2() {
        r2();
        kub kubVar = this.e2;
        if (kubVar != null) {
            kubVar.setTranslationX(this.E + this.y + this.D7);
            kubVar.setAlpha(SystemClock.uptimeMillis() < this.C7 ? 0.0f : this.F * this.G);
            kubVar.setVisibility(kubVar.getAlpha() > 0.0f ? 0 : 8);
            xx1 xx1Var = this.g2;
            if (xx1Var != null && this.l6) {
                xx1Var.setAlpha(this.k2 * this.G);
            }
        }
        ey1 ey1Var = this.y2;
        if (ey1Var != null) {
            ey1Var.setTranslationX(ey1Var.a);
        }
    }

    public void setAdjustPanLayoutHelper(hb hbVar) {
        this.V = hbVar;
    }

    public void setAnimatedTop(int i) {
        this.I2 = i;
    }

    public void setBotInfo(zl6 zl6Var) {
        I1(zl6Var, true);
    }

    public void setBotWebViewButtonOffsetX(float f) {
        this.R0.setTranslationX(f);
        if (this.F0 != null) {
            this.H = f;
            B2();
        }
        this.g2.setTranslationX(this.E + this.y + f);
        this.c1.setTranslationX(f);
        xx1 xx1Var = this.m2;
        if (xx1Var != null) {
            xx1Var.setTranslationX(f);
        }
    }

    public void setButtons(s87 s87Var) {
        K1(s87Var, true, true);
    }

    public void setCaption(String str) {
        vy1 vy1Var = this.F0;
        if (vy1Var != null) {
            vy1Var.setCaption(str);
            Q(true);
        }
    }

    public void setChatInfo(TLRPC.ChatFull chatFull) {
        this.S2 = chatFull;
        oz1 oz1Var = this.V0;
        if (oz1Var != null) {
            oz1Var.setChatInfo(chatFull);
        }
        d02 d02Var = this.G0;
        if (d02Var != null) {
            d02Var.b = chatFull != null && chatFull.boosts_unrestrict > 0;
            d02Var.invalidate();
        }
        if (ne2.i0(chatFull)) {
            return;
        }
        setSlowModeTimer(chatFull.slowmode_next_send_date);
    }

    public void setComposeShadowAlpha(float f) {
        this.n6 = f;
        invalidate();
    }

    public void setCustomWindowView(View view) {
        this.u6 = view;
        this.F0.setWindowView(view);
    }

    public void setDelegate(zz1 zz1Var) {
        this.O3 = zz1Var;
    }

    public void setEditingBusinessLink(TL_account.TL_businessChatLink tL_businessChatLink) {
        String str;
        this.Q2 = tL_businessChatLink;
        y2(false);
        if (this.Q2 != null) {
            Z(true);
            this.u2.setOnClickListener(new rw1(this, (byte) 8));
            this.u2.setContentDescription(of6.M0(2131751311, null));
            this.u2.setVisibility(0);
            this.u2.setScaleX(0.1f);
            this.u2.setScaleY(0.1f);
            this.u2.setAlpha(0.0f);
            this.u2.animate().alpha(1.0f).scaleX(1.0f).scaleY(1.0f).setDuration(150L).setInterpolator(j63.f).start();
            this.d0 = yg7.s1(this.S.a).t1();
            vy1 vy1Var = this.F0;
            TextPaint paint = vy1Var != null ? vy1Var.getPaint() : null;
            if (paint == null) {
                paint = new TextPaint();
                paint.setTextSize(ol.M(18.0f));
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
            this.R2 = B();
            G1(false, false, false);
            getSendButtonInternal().setVisibility(8);
            setSlowModeButtonVisible(false);
            this.Q0.setVisibility(8);
            this.a1.setVisibility(8);
            kub kubVar = this.e2;
            if (kubVar != null) {
                kubVar.setVisibility(8);
            }
            xx1 xx1Var = this.g2;
            if (xx1Var != null) {
                this.k2 = 0.0f;
                xx1Var.setAlpha(0.0f);
                xx1Var.setScaleX(0.5f);
                xx1Var.setScaleY(0.5f);
            }
            this.p2.setVisibility(8);
            ey1 ey1Var = this.y2;
            if (ey1Var != null) {
                ey1Var.setVisibility(8);
            }
        }
    }

    public void setEffectId(long j) {
        this.p7 = j;
        dy1 dy1Var = this.K0;
        if (dy1Var != null) {
            dy1Var.setEffect(j);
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
            ol.e3(ow1Var, 600L);
            return;
        }
        vy1 vy1Var = this.F0;
        if (vy1Var == null || !vy1Var.isFocused()) {
            return;
        }
        if (!this.o3 || this.Y2) {
            this.F0.clearFocus();
        }
    }

    @Override // tkb
    public void setFieldText(CharSequence charSequence) {
        Q1(charSequence, false);
    }

    public void setInAppInsetsController(j9d j9dVar) {
        this.J7 = j9dVar;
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
            onLongClickListener = new kx1(this, (byte) 0);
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
        yg7.s1(this.R);
        boolean z = d21.a;
        this.t2 = richMessage;
        F2();
    }

    public void setRoundVideoUiFrameClockActive(boolean z) {
        if (this.Y1 != z) {
            this.Y1 = z;
            f02 f02Var = this.Z0;
            if (f02Var != null) {
                f02Var.setExternalFrameClock(z);
            }
            b02 b02Var = this.a2;
            if (b02Var != null) {
                b02Var.f = z;
                System.currentTimeMillis();
                b02Var.h = -1L;
                b02Var.invalidate();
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
        vy1 vy1Var = this.F0;
        if (vy1Var == null) {
            return;
        }
        vy1Var.setSelection(i, vy1Var.length());
    }

    public void setSideButtonsForAttach(w02 w02Var) {
        kub kubVar;
        w02 w02Var2 = this.K7;
        if (w02Var2 != w02Var) {
            if (w02Var2 != null) {
                w02Var2.e(0, false, true);
            }
            this.K7 = w02Var;
            xx1 xx1Var = this.g2;
            if (xx1Var == null || (kubVar = this.e2) == null || kubVar.getVisibility() == 0) {
                return;
            }
            boolean z = w02Var != null && S0();
            boolean z2 = (w02Var == null || z) ? false : true;
            if (w02Var != null) {
                w02Var.e(0, z && !N2(), true);
            }
            ViewPropertyAnimator viewPropertyAnimator = this.f2;
            if (viewPropertyAnimator != null) {
                viewPropertyAnimator.cancel();
            }
            ViewPropertyAnimator animate = xx1Var.animate();
            float f = z2 ? 1.0f : 0.0f;
            this.k2 = f;
            ViewPropertyAnimator duration = animate.alpha(f).scaleX(z2 ? 1.0f : 0.5f).scaleY(z2 ? 1.0f : 0.5f).setInterpolator(j63.h).setDuration(320L);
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
        if (measuredWidth > ol.M(140.0f)) {
            measuredWidth = ol.M(140.0f);
        }
        this.k5 = (int) ((1.0f - this.X4) * (-measuredWidth));
        long uptimeMillis = SystemClock.uptimeMillis();
        long j = this.I5;
        long j2 = uptimeMillis - j;
        if (j != 0 && j2 <= 120) {
            if (j2 > 0) {
                float f2 = this.K5;
                this.K5 = ig4.A(1.0f, (float) Math.exp((-j2) / 20.0f), (((this.k5 - this.J5) * 1000.0f) / j2) - f2, f2);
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
        K2();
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
        this.t6 = z;
        vy1 vy1Var = this.F0;
        if (vy1Var != null) {
            vy1Var.setEnabled(z);
        }
    }

    public void setVoiceDraft(bw6 bw6Var) {
        File file;
        String str;
        if (bw6Var != null) {
            boolean z = bw6Var.g;
            this.P = z;
            l lVar = this.D2;
            if (lVar != null) {
                lVar.E.f(1, z, true);
            }
            zz1 zz1Var = this.O3;
            TL_stories.StoryItem E0 = zz1Var != null ? zz1Var.E0() : null;
            MediaController y = MediaController.y();
            int i = this.R;
            long j = this.F3;
            s87 s87Var = this.I3;
            s87 threadMessage = getThreadMessage();
            maa maaVar = null;
            int i2 = this.v3;
            bw1 bw1Var = this.E3;
            if (bw1Var != null) {
                maaVar = bw1Var.X6();
            }
            long sendMonoForumPeerId = getSendMonoForumPeerId();
            db7 sendMessageSuggestionParams = getSendMessageSuggestionParams();
            uq3 uq3Var = y.N1;
            if (y.I1) {
                r30 r30Var = y.G1;
                if (r30Var != null && r30Var.b() && y.g1 != null && (file = y.k1) != null && (str = bw6Var.a) != null && str.equals(file.getAbsolutePath())) {
                    y.h1 = i2;
                    y.r1 = s87Var;
                    y.s1 = threadMessage;
                    y.t1 = E0;
                    y.u1 = maaVar;
                    y.p1 = sendMonoForumPeerId;
                    y.q1 = sendMessageSuggestionParams;
                    ds7.f(y.i1).k(ds7.o2, new Object[0]);
                    ds7.f(y.i1).k(ds7.r2, Integer.valueOf(y.h1), y.g1, y.k1.getAbsolutePath(), Boolean.TRUE, Float.valueOf(bw6Var.h), Float.valueOf(bw6Var.i));
                    return;
                }
                if (!y.Z()) {
                    return;
                }
            }
            y.y0 = false;
            y.a0(true);
            uq3Var.a(y.M1);
            uq3Var.c(new cr6(y, i2, bw6Var, i, j, sendMonoForumPeerId, sendMessageSuggestionParams, threadMessage, s87Var, E0));
        }
    }

    public final void t(ada adaVar) {
        zz1 zz1Var = this.O3;
        if (zz1Var != null) {
            adaVar.H = zz1Var.E0();
            adaVar.J = this.O3.J();
        }
    }

    public final void t0() {
        float f;
        ob2 G0;
        if (this.D2 != null) {
            if (k0() && this.u3) {
                RectF rectF = this.G4;
                if (!rectF.isEmpty() && this.D2.getHeight() > 0 && (G0 = G0()) != null) {
                    this.D2.getLocationInWindow(this.S7);
                    G0.getLocationInWindow(this.T7);
                    f = Math.min(0.0f, (((G0.getInputBubbleTop() + r3[1]) - ol.M(8.0f)) - ol.M(18.0f)) - (rectF.centerY() + (((r4[1] - this.D2.getTranslationY()) + this.c6) + this.d6)));
                    if (Math.abs(f - this.R7) < 0.5f || (f == 0.0f && this.R7 != 0.0f)) {
                        this.R7 = f;
                        this.D2.setTranslationY(this.c6 + this.d6 + f);
                    }
                    return;
                }
            }
            f = 0.0f;
            if (Math.abs(f - this.R7) < 0.5f) {
            }
            this.R7 = f;
            this.D2.setTranslationY(this.c6 + this.d6 + f);
        }
    }

    public final boolean t1() {
        return this.W0 != null;
    }

    /* JADX WARN: Code restructure failed: missing block: B:91:0x01b2, code lost:
    
        if (android.text.TextUtils.isEmpty(r15 == null ? "" : ol.n1(r15.getTextToUse())) == false) goto L119;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void t2(boolean z) {
        xx1 xx1Var;
        if (this.L4) {
            bw1 bw1Var = this.E3;
            if (bw1Var != null && !bw1Var.f6) {
                z = false;
            }
            boolean K0 = K0();
            boolean z2 = this.V7 != 1 && this.F3 > 0;
            xx1 xx1Var2 = this.m2;
            boolean z3 = xx1Var2 != null && xx1Var2.getVisibility() == 0;
            if (!K0 && !this.e3 && this.c3 == null) {
                xx1 xx1Var3 = this.m2;
                if (xx1Var3 != null) {
                    xx1Var3.setVisibility(8);
                }
            } else if (this.c3 != null) {
                if (U0() && this.U2 == 1 && this.c3.is_persistent) {
                    xx1 xx1Var4 = this.m2;
                    if (xx1Var4 != null && xx1Var4.getVisibility() != 8) {
                        this.m2.setVisibility(8);
                    }
                } else {
                    W();
                    if (this.m2.getVisibility() != 0) {
                        this.m2.setVisibility(0);
                    }
                    this.J2.a(R.drawable.input_bot2, true);
                    this.m2.setContentDescription(of6.M0(2131754914, "AccDescrBotKeyboard"));
                }
            } else if (z2) {
                xx1 xx1Var5 = this.m2;
                if (xx1Var5 != null) {
                    xx1Var5.setVisibility(8);
                }
            } else {
                W();
                this.J2.a(R.drawable.input_bot1, true);
                this.m2.setContentDescription(of6.M0(2131754915, "AccDescrBotCommands"));
                this.m2.setVisibility(0);
            }
            if (z2) {
                X();
            }
            xx1 xx1Var6 = this.m2;
            boolean z4 = (xx1Var6 != null && xx1Var6.getVisibility() == 0) != z3;
            bq0 bq0Var = this.m0;
            byte b = 2;
            if (bq0Var != null) {
                boolean z5 = bq0Var.x;
                bq0Var.setWebView(this.V7 == 3);
                bq0 bq0Var2 = this.m0;
                String M0 = this.V7 == 2 ? of6.M0(2131752864, null) : this.j0;
                if (M0 == null) {
                    bq0Var2.getClass();
                    M0 = of6.M0(2131752864, null);
                }
                String str = bq0Var2.n;
                boolean z6 = str == null || !str.equals(M0);
                bq0Var2.n = M0;
                bq0Var2.r = null;
                bq0Var2.requestLayout();
                ol.U3(this.m0, z2, 0.5f, true, z);
                z4 = z4 || z6 || z5 != this.m0.x;
            }
            if (z4 && z) {
                vx1 vx1Var = this.R0;
                Float valueOf = Float.valueOf(vx1Var.getX());
                HashMap hashMap = this.C0;
                hashMap.put(vx1Var, valueOf);
                vy1 vy1Var = this.F0;
                if (vy1Var != null) {
                    hashMap.put(vy1Var, Float.valueOf(vy1Var.getX()));
                }
                xx1 xx1Var7 = this.m2;
                boolean z7 = xx1Var7 != null && xx1Var7.getVisibility() == 0;
                if (z7 != z3 && (xx1Var = this.m2) != null) {
                    xx1Var.setVisibility(0);
                    if (z7) {
                        this.m2.setAlpha(0.0f);
                        this.m2.setScaleX(0.1f);
                        this.m2.setScaleY(0.1f);
                    } else if (!z7) {
                        this.m2.setAlpha(1.0f);
                        this.m2.setScaleX(1.0f);
                        this.m2.setScaleY(1.0f);
                    }
                    ol.T3(this.m2, z7, 0.1f, true, 1.0f, true, new sw1(this, b));
                }
            }
            xx1 xx1Var8 = this.m2;
            if (xx1Var8 != null && xx1Var8.getVisibility() == 0) {
                vy1 vy1Var2 = this.F0;
            }
            b = this.m7;
            z2(b);
        }
    }

    public final void u(float f) {
        this.U1 = f;
        fb9 fb9Var = this.i1;
        if (fb9Var != null) {
            fb9Var.setNewContentAlpha(1.0f);
            this.i1.setAlpha(Math.max(0.0f, 1.0f - (1.8f * f)));
            float S1 = ol.S1(1.0f, 0.94f, f);
            this.i1.setPivotX(ol.M(17.0f));
            this.i1.setPivotY(r4.getHeight() / 2.0f);
            this.i1.setScaleX(S1);
            this.i1.setScaleY(S1);
            this.i1.setTranslationX((-ol.M(20.0f)) * f);
            this.i1.setVisibility(f >= 1.0f ? 4 : 0);
        }
        euc eucVar = this.S1;
        if (eucVar != null) {
            eucVar.setModeProgress(f);
            this.S1.setVisibility(f <= 0.0f ? 8 : 0);
        }
    }

    public final boolean u0() {
        if (!DictationAsr.I() || this.E3 == null || this.F0 == null) {
            return false;
        }
        if ((this.T2 && this.d1) || !this.z0 || this.l1) {
            return false;
        }
        return (l9f.a() && yg7.e1().getBoolean("design_voice_live_field", true)) ? false : true;
    }

    public boolean u1() {
        return true;
    }

    public final void u2() {
        int d;
        u86 u86Var;
        int K0;
        View m;
        sy1 sy1Var = this.n0;
        if (sy1Var != null) {
            int childCount = sy1Var.c.getChildCount();
            int i = 0;
            for (int i2 = 0; i2 < childCount; i2++) {
                View childAt = this.n0.c.getChildAt(i2);
                if (i2 < 4) {
                    i += childAt.getMeasuredHeight();
                }
            }
            osa osaVar = this.b2;
            if (i > 0) {
                d = z00.d(childCount > 4 ? 12.0f : 0.0f, (osaVar.getMeasuredHeight() - i) - ol.M(8.0f), 0);
            } else {
                d = this.o0.c.size() > 4 ? z00.d(162.8f, osaVar.getMeasuredHeight(), 0) : z00.d((Math.max(1, Math.min(4, this.o0.c.size())) * 36) + 8, osaVar.getMeasuredHeight(), 0);
            }
            if (this.n0.c.getPaddingTop() != d) {
                this.n0.c.setTopGlowOffset(d);
                if (this.z7 == -1 && this.n0.getVisibility() == 0 && this.n0.c.getLayoutManager() != null && (K0 = (u86Var = (u86) this.n0.c.getLayoutManager()).K0()) >= 0 && (m = u86Var.m(K0)) != null) {
                    this.z7 = K0;
                    this.A7 = m.getTop() - this.n0.c.getPaddingTop();
                }
                this.n0.c.setPadding(0, d, 0, ol.M(8.0f));
            }
        }
    }

    @Override // otb
    public final void updateColors() {
        TextPaint textPaint;
        rtb rtbVar = this.K4;
        try {
            vy1 vy1Var = this.F0;
            if (vy1Var != null) {
                uub.l(vy1Var, 34, wtb.Me, rtbVar);
                uub.v(this.F0, wtb.Ne, rtbVar);
                uub.y(this.F0, wtb.mg, rtbVar);
            }
            Paint paint = this.F2;
            if (paint != null) {
                paint.setColor(J0(wtb.Sf));
            }
            d02 d02Var = this.G0;
            if (d02Var != null) {
                ((tra) d02Var.c).setTextColor(J0(wtb.Nl));
                d02Var.invalidate();
            }
            AnimatedArrowDrawable animatedArrowDrawable = this.u4;
            if (animatedArrowDrawable != null) {
                animatedArrowDrawable.a.setColor(J0(wtb.Nl));
                animatedArrowDrawable.invalidateSelf();
            }
            dy1 dy1Var = this.K0;
            if (dy1Var != null && this.L0 != 0 && dy1Var.getBackground() != null) {
                int J0 = J0((this.H0 != Integer.MAX_VALUE || Z0()) ? wtb.Pe : wtb.Nl);
                if (J0 != this.L0) {
                    this.L0 = J0;
                    wtb.F1(dy1Var.getBackground(), Color.argb(24, Color.red(J0), Color.green(J0), Color.blue(J0)), true);
                }
            }
        } catch (Exception e) {
            ue4.g(e, true);
        }
        L();
        cp3 cp3Var = this.j1;
        if (cp3Var != null) {
            cp3Var.P();
        }
        E2();
        RecordCircle recordCircle = this.C2;
        if (recordCircle != null) {
            recordCircle.j();
        }
        b02 b02Var = this.a2;
        if (b02Var != null) {
            b02Var.f();
        }
        SlideTextView slideTextView = this.Z1;
        if (slideTextView != null) {
            slideTextView.b();
        }
        f02 f02Var = this.Z0;
        if (f02Var != null && (textPaint = f02Var.G) != null) {
            textPaint.setColor(f02Var.J.J0(wtb.G6));
        }
        smc smcVar = this.g1;
        if (smcVar != null) {
            smcVar.e.setColor(wtb.w0(null, wtb.a7, false));
            smcVar.M = 0;
            qmc qmcVar = smcVar.Q;
            if (qmcVar != null) {
                qmcVar.b();
            }
        }
        NumberTextView numberTextView = this.c0;
        if (numberTextView != null && this.F0 != null) {
            if (this.e0 - this.d0 < 0) {
                numberTextView.setTextColor(J0(wtb.p7));
            } else {
                numberTextView.setTextColor(J0(wtb.y6));
            }
        }
        J0(wtb.Tf);
        sy1 sy1Var = this.n0;
        if (sy1Var != null) {
            sy1Var.d.setColor(wtb.w0(null, wtb.zj, false));
            gm0 gm0Var = sy1Var.r;
            if (gm0Var != null) {
                gm0Var.updateColors();
            }
            sy1Var.invalidate();
        }
        lz1 lz1Var = this.w2;
        if (lz1Var != null) {
            lz1Var.c();
        }
        int J02 = this.b1 ? J0(wtb.Nl) : -1;
        by1 by1Var = this.c1;
        if (by1Var != null && (!this.v7 || J02 != this.t7)) {
            this.v7 = true;
            this.t7 = J02;
            by1Var.setColorFilter(new PorterDuffColorFilter(J02, PorterDuff.Mode.SRC_IN));
        }
        int J03 = J0(wtb.i6);
        if (this.w7 && J03 == this.u7) {
            return;
        }
        this.w7 = true;
        this.u7 = J03;
        vx1 vx1Var = this.R0;
        if (vx1Var != null) {
            vx1Var.setBackground(wtb.f0(J03, 1, -1));
        }
        ImageView imageView = this.S0;
        if (imageView != null) {
            float M = ol.M(19.0f);
            int M2 = ol.M(1.0f);
            int M3 = ol.M(3.0f);
            imageView.setBackground(wtb.W(M, J03, M2, M3, M2, M3));
        }
    }

    public boolean v() {
        return false;
    }

    public final boolean v0(TL_keyboard.KeyboardButtonProto keyboardButtonProto, s87 s87Var, s87 s87Var2, dr1 dr1Var) {
        bw1 bw1Var;
        int i;
        int i2 = 0;
        if (keyboardButtonProto != null && s87Var2 != null && ((bw1Var = this.E3) == null || bw1Var.g4 != 5)) {
            TL_keyboard.TL_inlineButtonTypeCopy tL_inlineButtonTypeCopy = (TL_keyboard.TL_inlineButtonTypeCopy) zmb.a(keyboardButtonProto, TL_keyboard.TL_inlineButtonTypeCopy.class);
            TL_keyboard.TL_inlineButtonTypeUserProfile tL_inlineButtonTypeUserProfile = (TL_keyboard.TL_inlineButtonTypeUserProfile) zmb.a(keyboardButtonProto, TL_keyboard.TL_inlineButtonTypeUserProfile.class);
            TL_keyboard.TL_buttonTypeRequestPeer tL_buttonTypeRequestPeer = (TL_keyboard.TL_buttonTypeRequestPeer) zmb.a(keyboardButtonProto, TL_keyboard.TL_buttonTypeRequestPeer.class);
            TL_keyboard.TL_inlineButtonTypeSwitchInline tL_inlineButtonTypeSwitchInline = (TL_keyboard.TL_inlineButtonTypeSwitchInline) zmb.a(keyboardButtonProto, TL_keyboard.TL_inlineButtonTypeSwitchInline.class);
            TL_keyboard.TL_inlineButtonTypeUrl tL_inlineButtonTypeUrl = (TL_keyboard.TL_inlineButtonTypeUrl) zmb.a(keyboardButtonProto, TL_keyboard.TL_inlineButtonTypeUrl.class);
            if (tL_inlineButtonTypeCopy != null) {
                ol.g(tL_inlineButtonTypeCopy.copy_text);
                b41.b0(bw1Var).i(of6.a0(null, null, 2131750841, tL_inlineButtonTypeCopy.copy_text)).k(true);
                return true;
            }
            if (keyboardButtonProto instanceof TL_keyboard.TL_keyboardButton) {
                TL_keyboard.TL_keyboardButton tL_keyboardButton = (TL_keyboard.TL_keyboardButton) keyboardButtonProto;
                if (tL_keyboardButton.type instanceof TL_keyboard.TL_buttonTypeDefault) {
                    ada b = ada.b(tL_keyboardButton.text, this.F3, s87Var, getThreadMessage(), null, false, null, null, null, true, 0, 0, null, false);
                    b.K = bw1Var != null ? bw1Var.X6() : null;
                    b.O = this.p7;
                    this.p7 = 0L;
                    this.K0.setEffect(0L);
                    cda.B(this.R).q0(b);
                    return true;
                }
            }
            Activity activity = this.D3;
            if (tL_inlineButtonTypeUrl != null) {
                if (k11.A(tL_inlineButtonTypeUrl.url)) {
                    k11.s(activity, Uri.parse(tL_inlineButtonTypeUrl.url), true, true, dr1Var);
                    return true;
                }
                qj.o0(this.E3, tL_inlineButtonTypeUrl.url, false, true, true, false, dr1Var, null, this.K4);
                return true;
            }
            if (zmb.c(keyboardButtonProto, TL_keyboard.TL_buttonTypeRequestPhone.class)) {
                bw1Var.Sb(2, s87Var2);
                return true;
            }
            if (!zmb.c(keyboardButtonProto, TL_keyboard.TL_buttonTypeRequestPoll.class)) {
                if (zmb.b(keyboardButtonProto)) {
                    TLRPC.Message message = s87Var2.k;
                    long j = message.via_bot_id;
                    if (j == 0) {
                        j = message.from_id.user_id;
                    }
                    long j2 = j;
                    mz1 mz1Var = new mz1(this, s87Var2, j2, keyboardButtonProto, s87Var, yg7.s1(this.R).X1(Long.valueOf(j)));
                    if (p5f.b(this.R, j2) || yg7.s1(this.R).T3.contains(Long.valueOf(j2))) {
                        mz1Var.run();
                        return true;
                    }
                    qj.n(bw1Var, yg7.s1(this.R).X1(Long.valueOf(this.F3)), new kg2((Object) this, (Object) mz1Var, j2, (byte) 16), null);
                    return true;
                }
                if (zmb.c(keyboardButtonProto, TL_keyboard.TL_buttonTypeRequestGeoLocation.class)) {
                    AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(activity);
                    String M0 = of6.M0(2131745138, "ShareYouLocationTitle");
                    pd pdVar = alertDialog$Builder.a;
                    pdVar.S = M0;
                    pdVar.U = of6.M0(2131745140, "ShareYouLocationInfo");
                    alertDialog$Builder.j(of6.M0(2131747545, "OK"), new pe((Object) this, (Object) s87Var2, (Object) keyboardButtonProto, (byte) 17));
                    alertDialog$Builder.g(of6.M0(2131752562, "Cancel"), null);
                    bw1Var.showDialog(pdVar);
                    return true;
                }
                if (zmb.c(keyboardButtonProto, TL_keyboard.TL_inlineButtonTypeCallback.class) || zmb.c(keyboardButtonProto, TL_keyboard.TL_inlineButtonTypeGame.class) || zmb.c(keyboardButtonProto, TL_keyboard.TL_inlineButtonTypeBuy.class) || zmb.c(keyboardButtonProto, TL_keyboard.TL_inlineButtonTypeUrlAuth.class)) {
                    cda.B(this.R).m0(true, s87Var2, keyboardButtonProto, null, null, bw1Var);
                    return true;
                }
                if (tL_inlineButtonTypeSwitchInline != null) {
                    if (!bw1Var.Ua(tL_inlineButtonTypeSwitchInline)) {
                        if (!tL_inlineButtonTypeSwitchInline.same_peer) {
                            Bundle j3 = ig4.j(1, "onlySelect", "dialogsType", true);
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
                            rl3 rl3Var = new rl3(j3);
                            rl3Var.E2 = new pe((Object) this, (Object) s87Var2, (Object) tL_inlineButtonTypeSwitchInline, (byte) 18);
                            bw1Var.presentFragment(rl3Var);
                            return true;
                        }
                        TLRPC.Message message2 = s87Var2.k;
                        long j4 = message2.from_id.user_id;
                        long j5 = message2.via_bot_id;
                        if (j5 != 0) {
                            j4 = j5;
                        }
                        TLRPC.User X1 = yg7.s1(this.S.a).X1(Long.valueOf(j4));
                        if (X1 != null) {
                            setFieldText("@" + lhc.p(X1) + " " + tL_inlineButtonTypeSwitchInline.query);
                            return true;
                        }
                    }
                } else if (tL_inlineButtonTypeUserProfile != null) {
                    if (yg7.s1(this.R).X1(Long.valueOf(tL_inlineButtonTypeUserProfile.user_id)) != null) {
                        Bundle bundle = new Bundle();
                        bundle.putLong("user_id", tL_inlineButtonTypeUserProfile.user_id);
                        bw1Var.presentFragment(new ProfileActivity(bundle, null));
                        return true;
                    }
                } else if (tL_buttonTypeRequestPeer != null) {
                    TLRPC.RequestPeerType requestPeerType = tL_buttonTypeRequestPeer.peer_type;
                    if (requestPeerType == null || s87Var2.k == null) {
                        ue4.d("button.peer_type is null");
                    } else {
                        if (!(requestPeerType instanceof TLRPC.TL_requestPeerTypeCreateBot)) {
                            if ((requestPeerType instanceof TLRPC.TL_requestPeerTypeUser) && (i = tL_buttonTypeRequestPeer.max_quantity) > 1) {
                                TLRPC.TL_requestPeerTypeUser tL_requestPeerTypeUser = (TLRPC.TL_requestPeerTypeUser) requestPeerType;
                                Boolean bool = tL_requestPeerTypeUser.bot;
                                Boolean bool2 = tL_requestPeerTypeUser.premium;
                                qw1 qw1Var = new qw1(this, s87Var2, tL_buttonTypeRequestPeer);
                                qm7 qm7Var = qm7.l2;
                                org.telegram.ui.ActionBar.e Q = LaunchActivity.Q();
                                if (Q == null || qm7.l2 != null) {
                                    return false;
                                }
                                qm7 qm7Var2 = new qm7(Q, i, bool, bool2, qw1Var);
                                qm7Var2.show();
                                qm7.l2 = qm7Var2;
                                return false;
                            }
                            Bundle j6 = ig4.j(15, "onlySelect", "dialogsType", true);
                            TLRPC.Message message3 = s87Var2.k;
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
                                ue4.g(e, true);
                            }
                            rl3 rl3Var2 = new rl3(j6);
                            rl3Var2.E2 = new qw1(this, s87Var2, tL_buttonTypeRequestPeer);
                            bw1Var.presentFragment(rl3Var2);
                            return false;
                        }
                        TLRPC.User i3 = getParentFragment() != null ? getParentFragment().i() : yg7.s1(this.R).X1(Long.valueOf(this.F3));
                        if (i3 != null) {
                            p23.e(getContext(), this.R, i3, (TLRPC.TL_requestPeerTypeCreateBot) tL_buttonTypeRequestPeer.peer_type, false, new iv0(this, s87Var2, tL_buttonTypeRequestPeer, i3), this.K4, null);
                            return false;
                        }
                    }
                }
                return true;
            }
            TL_keyboard.TL_buttonTypeRequestPoll tL_buttonTypeRequestPoll = (TL_keyboard.TL_buttonTypeRequestPoll) zmb.a(keyboardButtonProto, TL_keyboard.TL_buttonTypeRequestPoll.class);
            Boolean valueOf = (tL_buttonTypeRequestPoll.flags & 1) != 0 ? Boolean.valueOf(tL_buttonTypeRequestPoll.quiz) : null;
            bw1Var.ma();
            d51 d51Var = bw1Var.Y1;
            if (d51Var != null) {
                d51Var.b2 = false;
                d51Var.B2.setVisibility(8);
                d51Var.f1(false, valueOf);
                return false;
            }
        }
        return false;
    }

    public final boolean v1() {
        if (this.l7 == 0) {
            return false;
        }
        if (SystemClock.uptimeMillis() < this.l7) {
            return true;
        }
        this.l7 = 0L;
        return false;
    }

    public final void v2(boolean z) {
        if (this.V7 != 1 && this.F3 > 0) {
            X();
        }
        bq0 bq0Var = this.m0;
        if (bq0Var != null) {
            bq0Var.setWebView(K0());
        }
        t2(z);
    }

    public final void w() {
        if (this.V0.getParent() == null) {
            j9d j9dVar = this.J7;
            ViewGroup viewGroup = this.c2;
            oz1 oz1Var = this.V0;
            if (j9dVar == null) {
                viewGroup.addView(oz1Var);
            } else {
                viewGroup.addView(oz1Var, sye.c(-1.0f, -1));
            }
        }
    }

    public final void w0() {
        w87 w87Var;
        db7 b;
        TLRPC.Chat chat;
        int i;
        db7 b2;
        s87 s87Var = this.O2;
        if (s87Var != null) {
            boolean p5 = s87Var.p5();
            bw1 bw1Var = this.E3;
            if (p5 && !ne2.z(this.R, 24, s87.B0(this.O2.k))) {
                if (bw1Var == null || (b2 = bw1Var.y5) == null) {
                    b2 = db7.b(this.O2.k.suggested_post);
                }
                if (!b3b.R(this.R, b2.a)) {
                    if (bw1Var != null) {
                        bw1Var.wc(b2);
                        return;
                    }
                    return;
                }
            }
            if (this.d0 - this.e0 < 0) {
                NumberTextView numberTextView = this.c0;
                if (numberTextView != null) {
                    ol.B3(3.5f, numberTextView, null);
                    try {
                        this.c0.performHapticFeedback(3, 2);
                    } catch (Exception unused) {
                    }
                }
                if (yg7.s1(this.R).L3() || yg7.s1(this.R).l4.r1.f() <= this.e0) {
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
                    ol.e3(new ow1(this, b3), 200L);
                }
            }
            vy1 vy1Var = this.F0;
            CharSequence textToUse = vy1Var == null ? "" : vy1Var.getTextToUse();
            s87 s87Var2 = this.O2;
            if (s87Var2 == null || s87Var2.D != 19) {
                textToUse = ol.n1(textToUse);
            }
            CharSequence[] charSequenceArr = {textToUse};
            if (TextUtils.isEmpty(charSequenceArr[0])) {
                TLRPC.MessageMedia messageMedia = this.O2.k.media;
                if ((messageMedia instanceof TLRPC.TL_messageMediaWebPage) || (messageMedia instanceof TLRPC.TL_messageMediaEmpty) || messageMedia == null) {
                    ol.B3(-3.0f, this.F0, null);
                    vx0.E.a();
                    return;
                }
            }
            ArrayList Y = gw6.d0(this.R).Y(charSequenceArr, p2(), true);
            if (!TextUtils.equals(charSequenceArr[0], this.O2.v) || ((Y != null && !Y.isEmpty()) || !this.O2.k.entities.isEmpty() || (this.O2.k.media instanceof TLRPC.TL_messageMediaWebPage))) {
                s87 s87Var3 = this.O2;
                s87Var3.y1 = charSequenceArr[0];
                s87Var3.z1 = Y;
                s87Var3.A1 = this.N3;
                if (bw1Var != null && (chat = bw1Var.e) != null && (((i = s87Var3.D) == 0 || i == 19) && !ne2.m(chat))) {
                    s87 s87Var4 = this.O2;
                    s87Var4.A1 = false;
                    TLRPC.Message message = s87Var4.k;
                    message.flags &= -513;
                    message.media = null;
                } else if (bw1Var == null || (w87Var = bw1Var.x5) == null) {
                    s87 s87Var5 = this.O2;
                    s87Var5.A1 = false;
                    int i2 = s87Var5.D;
                    if (i2 == 0 || i2 == 19) {
                        TLRPC.Message message2 = s87Var5.k;
                        message2.flags |= 512;
                        message2.media = new TLRPC.TL_messageMediaEmpty();
                    }
                } else {
                    if (bw1Var.Y5 instanceof TLRPC.TL_webPagePending) {
                        s87 s87Var6 = this.O2;
                        s87Var6.A1 = false;
                        int i3 = s87Var6.D;
                        if (i3 == 0 || i3 == 19) {
                            s87Var6.k.media = new TLRPC.TL_messageMediaEmpty();
                            this.O2.k.flags |= 512;
                        }
                    } else {
                        TLRPC.WebPage webPage = w87Var.v;
                        s87 s87Var7 = this.O2;
                        if (webPage != null) {
                            s87Var7.A1 = false;
                            TLRPC.Message message3 = s87Var7.k;
                            message3.flags |= 512;
                            message3.media = new TLRPC.TL_messageMediaWebPage();
                            this.O2.k.media.webpage = bw1Var.x5.v;
                        } else {
                            s87Var7.A1 = false;
                            int i4 = s87Var7.D;
                            if (i4 == 0 || i4 == 19) {
                                TLRPC.Message message4 = s87Var7.k;
                                message4.flags |= 512;
                                message4.media = new TLRPC.TL_messageMediaEmpty();
                            }
                        }
                    }
                    TLRPC.Message message5 = this.O2.k;
                    w87 w87Var2 = bw1Var.x5;
                    message5.invert_media = w87Var2.r;
                    if (w87Var2.o) {
                        TLRPC.MessageMedia messageMedia2 = message5.media;
                        if (messageMedia2 instanceof TLRPC.TL_messageMediaWebPage) {
                            boolean z = w87Var2.q;
                            messageMedia2.force_small_media = z;
                            messageMedia2.force_large_media = !z;
                        }
                    }
                }
                if (this.O2.p5()) {
                    ada a = ada.a(s87.B0(this.O2.k), this.O2.y1.toString());
                    if (bw1Var == null || (b = bw1Var.y5) == null) {
                        b = db7.b(this.O2.k.suggested_post);
                    }
                    a.T = b;
                    a.R = uh3.n(this.O2.k.saved_peer_id);
                    a.G = this.O2.t2();
                    s87 s87Var8 = this.O2;
                    a.r = s87Var8;
                    a.D = s87Var8;
                    boolean z2 = s87Var8.F0() instanceof TLRPC.TL_document;
                    s87 s87Var9 = this.O2;
                    if (z2) {
                        a.g = (TLRPC.TL_document) s87Var9.F0();
                        a.b = a.a;
                        a.a = null;
                    } else {
                        TLRPC.MessageMedia messageMedia3 = s87Var9.k.media;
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
                    cda.B(this.R).q0(a);
                } else {
                    cda B = cda.B(this.R);
                    s87 s87Var10 = this.O2;
                    B.s(s87Var10, null, null, null, null, null, null, null, false, s87Var10.t2(), null);
                }
            }
            N1(null, null, false);
        }
    }

    public final void w1(ek5 ek5Var) {
        float f;
        dy1 dy1Var = this.K0;
        if (dy1Var == null || getWidth() == 0) {
            return;
        }
        vy1 vy1Var = this.F0;
        Editable text = vy1Var != null ? vy1Var.getText() : null;
        if (text == null || TextUtils.isEmpty(text.toString().trim())) {
            if (ek5Var.W) {
                ek5Var.f(true);
                return;
            }
            return;
        }
        getLocationInWindow(this.J6);
        boolean z = dy1Var.getParent() instanceof View;
        int[] iArr = this.K6;
        if (z) {
            ((View) dy1Var.getParent()).getLocationInWindow(iArr);
            iArr[0] = dy1Var.getLeft() + iArr[0];
            iArr[1] = dy1Var.getTop() + iArr[1];
        } else {
            dy1Var.getLocationInWindow(iArr);
        }
        float width = dy1Var.getWidth() / 2.0f;
        RectF rectF = this.L6;
        dy1Var.e(rectF);
        if (rectF.width() > 0.0f) {
            float f2 = rectF.top;
            float centerX = rectF.centerX();
            f = f2;
            width = centerX;
        } else {
            f = 0.0f;
        }
        RectF rectF2 = dy1Var.y0;
        if (rectF2 != null && rectF2.width() > 0.0f && Math.abs(rectF2.width() - rectF2.height()) < 1.0f) {
            width = rectF2.centerX();
        }
        float f3 = (iArr[0] - r1[0]) + width;
        float M = ((iArr[1] - r1[1]) + f) - ol.M(5.0f);
        int max = Math.max(0, Math.min(ol.M(8.0f), (int) Math.floor((getWidth() - f3) - ol.M(28.0f))));
        if (ek5Var.getPaddingRight() != max) {
            ek5Var.setPadding(ol.M(8.0f), 0, max, 0);
        }
        ek5Var.p(1.0f, -((getWidth() - max) - f3));
        float M2 = M - ol.M(200.0f);
        if (Math.abs(ek5Var.getTranslationY() - M2) > 0.5f) {
            ek5Var.setTranslationY(M2);
        }
    }

    public final void w2() {
        vy1 vy1Var = this.F0;
        boolean z = false;
        d2((vy1Var == null || vy1Var.getLineCount() <= 2 || this.F0.getText() == null || TextUtils.isEmpty(this.F0.getText().toString().trim())) ? false : true);
        vy1 vy1Var2 = this.F0;
        if (vy1Var2 != null && vy1Var2.getLineCount() > 2 && this.F0.getText() != null && !TextUtils.isEmpty(this.F0.getText().toString().trim())) {
            z = true;
        }
        k2(z);
    }

    public final boolean x(boolean z) {
        return SystemClock.uptimeMillis() < this.C7 || z || this.Q3 != null || X0() || N2();
    }

    public final void x0(Canvas canvas, boolean z) {
        if (this.j6) {
            int A = (int) ig4.A(1.0f, this.n6, wtb.i3.getIntrinsicHeight(), this.I2);
            View view = this.v2;
            if (view != null && view.getVisibility() == 0) {
                A = (int) (((1.0f - getTopViewEnterProgress()) * this.v2.getLayoutParams().height) + A);
            }
            int intrinsicHeight = wtb.i3.getIntrinsicHeight() + A;
            if (z) {
                wtb.i3.setAlpha((int) (this.n6 * 255.0f));
                wtb.i3.setBounds(0, A, getMeasuredWidth(), intrinsicHeight);
                wtb.i3.draw(canvas);
            }
            if (!this.i6) {
                float f = intrinsicHeight;
                float width = getWidth();
                float height = getHeight();
                rtb rtbVar = this.K4;
                Paint e = rtbVar != null ? rtbVar.e("paintChatComposeBackground") : null;
                if (e == null) {
                    e = wtb.T0("paintChatComposeBackground");
                }
                canvas.drawRect(0.0f, f, width, height, e);
                return;
            }
            int J0 = J0(wtb.Je);
            Paint paint = this.m6;
            paint.setColor(J0);
            if (!lka.f() || this.b2 == null) {
                canvas.drawRect(0.0f, intrinsicHeight, getWidth(), getHeight(), paint);
            } else {
                this.o6.set(0, intrinsicHeight, getWidth(), getHeight());
                this.b2.I(canvas, getTop(), this.o6, paint, false);
            }
        }
    }

    public final void x1() {
        kub kubVar = this.e2;
        if (kubVar != null) {
            boolean z = this.F < 0.05f || kubVar.getVisibility() != 0 || kubVar.getAlpha() < 0.05f;
            if (z && this.F >= 0.05f) {
                this.F = 0.0f;
                s2();
            }
            if (z && this.y > ol.M(8.0f)) {
                this.y = ol.M(8.0f);
                s2();
            }
            if (z) {
                kubVar.setPivotX(kubVar.getWidth());
                kubVar.setPivotY(kubVar.getHeight() / 2.0f);
                kubVar.setScaleX(0.88f);
                kubVar.setScaleY(0.88f);
            }
        }
    }

    public final void x2() {
        float f = (1.0f - this.A1) * this.y1;
        float S1 = f > 0.0f ? ol.S1(1.0f, 0.6f, f) : 1.0f;
        float f2 = this.r * this.h * S1;
        vx1 vx1Var = this.R0;
        vx1Var.setScaleX(f2);
        vx1Var.setScaleY(this.r * this.h * S1);
        vx1Var.setAlpha((1.0f - f) * this.s * this.n);
    }

    public final AnimatorSet y() {
        AnimatorSet animatorSet = new AnimatorSet();
        kub kubVar = this.e2;
        animatorSet.playTogether(ObjectAnimator.ofFloat(kubVar, (Property<kub, Float>) View.SCALE_X, 1.0f), ObjectAnimator.ofFloat(kubVar, (Property<kub, Float>) View.SCALE_Y, 1.0f));
        return animatorSet;
    }

    public final boolean y0(Canvas canvas, hic hicVar) {
        float f;
        float f2;
        float f3;
        float f4;
        float d = this.H7.d(this.F0.canScrollVertically(-1));
        float d2 = this.I7.d(this.F0.canScrollVertically(1));
        if (d <= 0.0f && d2 <= 0.0f) {
            return ((Boolean) hicVar.run()).booleanValue();
        }
        canvas.saveLayerAlpha(0.0f, 0.0f, this.F0.getX() + this.F0.getMeasuredWidth() + ol.M(5.0f), this.F0.getY() + this.F0.getMeasuredHeight() + ol.M(2.0f), ds7.d4, 31);
        boolean booleanValue = ((Boolean) hicVar.run()).booleanValue();
        canvas.save();
        LinearGradient linearGradient = this.F7;
        Paint paint = this.E7;
        Matrix matrix = this.G7;
        if (d > 0.0f) {
            RectF rectF = ol.P;
            f3 = 255.0f;
            f4 = 16.0f;
            f = 0.0f;
            f2 = 5.0f;
            rectF.set(this.F0.getX() - ol.M(5.0f), (this.F0.getY() + this.I2) - 1.0f, this.F0.getX() + this.F0.getMeasuredWidth() + ol.M(5.0f), this.F0.getY() + this.I2 + ol.M(13.0f));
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
            RectF rectF2 = ol.P;
            rectF2.set(this.F0.getX() - ol.M(f2), (this.F0.getY() + this.F0.getMeasuredHeight()) - ol.M(15.0f), this.F0.getX() + this.F0.getMeasuredWidth() + ol.M(f2), this.F0.getY() + this.F0.getMeasuredHeight() + ol.M(2.0f) + 1.0f);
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
                sx3.m(spannableStringBuilder, this.F0.getPaint().getFontMetricsInt(), false, null, 0);
            }
            this.F0.setText(spannableStringBuilder);
            this.F0.setSelection(i + charSequence.length());
        } catch (Exception e) {
            ue4.g(e, true);
        }
    }

    public final void y2(boolean z) {
        boolean z2;
        boolean z3;
        String str;
        TLRPC.TL_forumTopic tL_forumTopic;
        String str2;
        s87 s87Var;
        TLRPC.ReplyMarkup replyMarkup;
        TLRPC.ReplyMarkup replyMarkup2;
        vy1 vy1Var = this.F0;
        if (vy1Var != null) {
            CharSequence charSequence = this.e;
            boolean z4 = false;
            if (charSequence != null) {
                vy1Var.s(charSequence, z);
                vy1 vy1Var2 = this.F0;
                String str3 = this.f;
                rv3 rv3Var = vy1Var2.v0;
                if (rv3Var != null) {
                    if (!of6.a0 && z) {
                        z4 = true;
                    }
                    rv3Var.t(str3, z4, true);
                    return;
                }
                return;
            }
            if (!this.A0 && !T0()) {
                SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder(" d ".concat(of6.M0(2131746935, "PlainTextRestrictedHint")));
                spannableStringBuilder.setSpan(new mo2(R.drawable.msg_mini_lock3, 0), 1, 2, 0);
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
            J2();
            bw1 bw1Var = this.E3;
            boolean z5 = bw1Var != null && bw1Var.g4 == 8 && bw1Var.i4;
            long M1 = bw1Var != null ? bw1Var.getMessagesController().M1(bw1Var.a()) : 0L;
            if (M1 > 0) {
                M1 *= getMessagesCount();
            }
            int i2 = bw1Var != null ? bw1Var.g4 : -1;
            if (i2 == 9) {
                this.F0.setHintText(of6.M0(2131742439, null));
                return;
            }
            if (i2 == 5) {
                if ("hello".equalsIgnoreCase(bw1Var.f4)) {
                    this.F0.setHintText(of6.M0(2131752740, null));
                    return;
                }
                boolean equalsIgnoreCase = "away".equalsIgnoreCase(bw1Var.f4);
                vy1 vy1Var3 = this.F0;
                if (equalsIgnoreCase) {
                    vy1Var3.setHintText(of6.M0(2131752809, null));
                    return;
                } else {
                    vy1Var3.setHintText(of6.M0(2131752645, null));
                    return;
                }
            }
            mo2[] mo2VarArr = this.k7;
            if (z5) {
                this.F0.setHintText(M1 > 0 ? e5b.T0(of6.a0(null, null, 2131744042, of6.E((int) M1, ','), mo2VarArr)) : of6.a0(null, null, 2131744043, new Object[0]));
                mo2 mo2Var = mo2VarArr[0];
                if (mo2Var != null) {
                    mo2Var.H = 0.9f;
                    return;
                }
                return;
            }
            if (this.Q2 != null) {
                this.F0.setHintText(of6.M0(2131752679, null));
                return;
            }
            s87 s87Var2 = this.I3;
            if (s87Var2 != null && (replyMarkup2 = s87Var2.k.reply_markup) != null && !TextUtils.isEmpty(replyMarkup2.placeholder)) {
                this.F0.s(this.I3.k.reply_markup.placeholder, z);
                return;
            }
            if (this.O2 != null) {
                this.F0.setHintText(this.P2 ? of6.M0(2131752534, null) : of6.M0(2131743569, null));
                return;
            }
            if (M1 > 0) {
                this.F0.setHintText(e5b.Z0(false, of6.a0(null, null, 2131743567, of6.E((int) M1, ',')), mo2VarArr));
                mo2 mo2Var2 = mo2VarArr[0];
                if (mo2Var2 != null) {
                    mo2Var2.H = 0.9f;
                    return;
                }
                return;
            }
            if (this.Y0 && (s87Var = this.b3) != null && (replyMarkup = s87Var.k.reply_markup) != null && !TextUtils.isEmpty(replyMarkup.placeholder)) {
                this.F0.s(this.b3.k.reply_markup.placeholder, z);
                return;
            }
            if (bw1Var != null && bw1Var.U7()) {
                s87 s87Var3 = this.J3;
                if (s87Var3 != null && (tL_forumTopic = s87Var3.j1) != null && (str2 = tL_forumTopic.title) != null) {
                    this.F0.s(of6.a0(null, null, 2131743566, str2), z);
                    return;
                }
                TLRPC.TL_forumTopic f = yg7.s1(this.R).h4.f(bw1Var.e.id, 1L);
                if (f == null || (str = f.title) == null) {
                    this.F0.s(of6.M0(2131743569, null), z);
                    return;
                } else {
                    this.F0.s(of6.a0(null, null, 2131743566, str), z);
                    return;
                }
            }
            if (uh3.y(this.F3)) {
                TLRPC.Chat M0 = yg7.s1(this.S.a).M0(Long.valueOf(-this.F3));
                TLRPC.ChatFull N0 = yg7.s1(this.S.a).N0(-this.F3);
                z3 = ne2.V(M0);
                z2 = !z3 && ne2.M(M0, N0, false) == (-this.F3);
            } else {
                z2 = false;
                z3 = false;
            }
            if (z2) {
                this.F0.setHintText(of6.M0(2131745353, "SendAnonymously"));
                return;
            }
            TLRPC.User X1 = yg7.s1(this.S.a).X1(Long.valueOf(this.F3));
            if (X1 != null && X1.bot_forum_view && !X1.bot_forum_can_manage_topics && bw1Var != null && !bw1Var.x4) {
                this.F0.setHintText(of6.M0(2131745348, null));
                return;
            }
            if (bw1Var != null && bw1Var.j8() && !bw1Var.x4) {
                boolean z6 = bw1Var.m4 != null && bw1Var.v4;
                vy1 vy1Var4 = this.F0;
                if (z6) {
                    vy1Var4.setHintText(of6.M0(2131751962, null));
                    return;
                } else {
                    vy1Var4.setHintText(of6.M0(2131745977, "Reply"));
                    return;
                }
            }
            if (!z3) {
                this.F0.setHintText(of6.M0(2131743569, null));
                return;
            }
            boolean z7 = this.V2;
            vy1 vy1Var5 = this.F0;
            if (z7) {
                vy1Var5.s(of6.M0(2131752249, "ChannelSilentBroadcast"), z);
            } else {
                vy1Var5.s(of6.M0(2131752413, "ChannelBroadcast"), z);
            }
        }
    }

    public final boolean z() {
        bq0 bq0Var = this.m0;
        return bq0Var != null && bq0Var.w;
    }

    /* JADX WARN: Removed duplicated region for block: B:41:0x01f9  */
    /* JADX WARN: Removed duplicated region for block: B:43:0x0238  */
    /* JADX WARN: Removed duplicated region for block: B:46:0x023b  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void z0(FrameLayout frameLayout, Canvas canvas, float f, float f2, float f3, float f4) {
        gm0 gm0Var;
        fb9 fb9Var = this.i1;
        float trimProgress = (fb9Var == null || !this.J1) ? 0.0f : fb9Var.getTrimProgress();
        if (trimProgress <= 0.0f || this.i1.getVisibility() != 0) {
            return;
        }
        fb9 fb9Var2 = this.i1;
        if (fb9Var2.S0 == null && f4 > f3) {
            fb9Var2.getLocationInWindow(this.u5);
            float trimHandleX = this.i1.getTrimHandleX() + r10[0];
            float O = ol.O(6.0f);
            float O2 = ol.O(11.0f);
            float trimWindowTop = ((this.i1.getTrimWindowTop() + r10[1]) - ol.O(4.0f)) - O;
            vtc vtcVar = this.r1;
            gm0 gm0Var2 = null;
            ntc ntcVar = vtcVar != null ? vtcVar.L : null;
            float fieldBottomInWindow = ntcVar != null ? ntcVar.getFieldBottomInWindow() : Float.NaN;
            if (!Float.isNaN(fieldBottomInWindow) && trimWindowTop < ol.O(2.0f) + fieldBottomInWindow && trimWindowTop > fieldBottomInWindow - ol.O(40.0f)) {
                trimWindowTop = Math.min(ol.O(2.0f) + fieldBottomInWindow, (trimWindowTop + O) - ol.O(2.0f));
            }
            String trimBubbleText = this.i1.getTrimBubbleText();
            float M = ol.M(13.0f);
            TextPaint textPaint = this.o5;
            textPaint.setTextSize(M);
            textPaint.setTypeface(ol.o1("fonts/rmedium.ttf"));
            textPaint.setColor(-1);
            float measureText = textPaint.measureText(trimBubbleText);
            float O3 = ol.O(23.0f) + measureText;
            float O4 = ol.O(29.0f);
            float max = Math.max(ol.M(8.0f), Math.min((ol.q.x - ol.M(8.0f)) - O3, trimHandleX - (O3 / 2.0f)));
            RectF rectF = this.t5;
            rectF.set(max, trimWindowTop - O4, max + O3, trimWindowTop);
            float i = Utilities.i(trimHandleX, rectF.right - ol.M(16.0f), rectF.left + ol.M(16.0f));
            this.r5.rewind();
            float f5 = O4 / 2.0f;
            this.r5.addRoundRect(rectF, f5, f5, Path.Direction.CW);
            this.s5.rewind();
            float f6 = i - O2;
            this.s5.moveTo(f6, trimWindowTop - ol.O(2.0f));
            this.s5.lineTo(f6, trimWindowTop);
            float f7 = trimWindowTop + O;
            float f8 = trimWindowTop;
            this.s5.cubicTo(i - ol.O(6.5f), f8, i - ol.O(3.2f), f7, i, f7);
            Path path = this.s5;
            float O5 = ol.O(3.2f) + i;
            float O6 = ol.O(6.5f) + i;
            float f9 = i + O2;
            path.cubicTo(O5, f7, O6, f8, f9, f8);
            this.s5.lineTo(f9, f8 - ol.O(2.0f));
            this.s5.close();
            this.r5.op(this.s5, Path.Op.UNION);
            canvas.save();
            canvas.translate(-f, -f2);
            canvas.clipRect(-100000.0f, f3, 100000.0f, f4);
            float S1 = ol.S1(0.8f, 1.0f, trimProgress);
            canvas.scale(S1, S1, i, f7);
            canvas.translate(0.0f, (1.0f - trimProgress) * ol.M(6.0f));
            im0 im0Var = this.K1;
            if (im0Var != null) {
                boolean z = frameLayout != this;
                gm0Var2 = z ? this.w5 : this.x5;
                if (gm0Var2 == null) {
                    gm0Var = im0Var.c(frameLayout, this.y5, false);
                    gm0Var.s(0.0f);
                    gm0Var.X = 0.0f;
                    if (z) {
                        this.w5 = gm0Var;
                    } else {
                        this.x5 = gm0Var;
                    }
                    if (gm0Var != null) {
                        canvas.save();
                        canvas.clipPath(this.r5);
                        canvas.translate(f, f2);
                        gm0Var.setBounds((int) Math.floor(rectF.left - f), (int) Math.floor(rectF.top - f2), (int) Math.ceil(rectF.right - f), (int) Math.ceil(f7 - f2));
                        gm0Var.setAlpha((int) (trimProgress * 255.0f));
                        gm0Var.draw(canvas);
                        canvas.restore();
                    }
                    int p1 = wtb.p1((gm0Var == null ? 0.5f : 0.6f) * trimProgress, -16777216);
                    Paint paint = this.p5;
                    paint.setColor(p1);
                    canvas.drawPath(this.r5, paint);
                    Paint.Style style = Paint.Style.STROKE;
                    Paint paint2 = this.q5;
                    paint2.setStyle(style);
                    paint2.setStrokeWidth(ol.O(0.66f));
                    paint2.setColor(wtb.p1(0.16f * trimProgress, -1));
                    canvas.drawPath(this.r5, paint2);
                    textPaint.setAlpha((int) (trimProgress * 255.0f));
                    canvas.drawText(trimBubbleText, rectF.centerX() - (measureText / 2.0f), rectF.centerY() - ((textPaint.ascent() + textPaint.descent()) / 2.0f), textPaint);
                    canvas.restore();
                }
            }
            gm0Var = gm0Var2;
            if (gm0Var != null) {
            }
            int p12 = wtb.p1((gm0Var == null ? 0.5f : 0.6f) * trimProgress, -16777216);
            Paint paint3 = this.p5;
            paint3.setColor(p12);
            canvas.drawPath(this.r5, paint3);
            Paint.Style style2 = Paint.Style.STROKE;
            Paint paint22 = this.q5;
            paint22.setStyle(style2);
            paint22.setStrokeWidth(ol.O(0.66f));
            paint22.setColor(wtb.p1(0.16f * trimProgress, -1));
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
        by1 by1Var = this.c1;
        if (by1Var != null) {
            by1Var.setVisibility(0);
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
        ey1 ey1Var;
        int M;
        ey1 ey1Var2;
        xx1 xx1Var;
        int M2;
        a aVar;
        this.m7 = i;
        if (this.F0 != null) {
            s87 s87Var = this.O2;
            if (s87Var == null || s87Var.p5()) {
                FrameLayout.LayoutParams layoutParams = (FrameLayout.LayoutParams) this.F0.getLayoutParams();
                int i2 = layoutParams.rightMargin;
                boolean z = this.l6;
                dy1 dy1Var = this.K0;
                if (z && this.U7) {
                    layoutParams.rightMargin = Math.max(0, dy1Var.l() - ol.M(44.0f)) + ol.M(this.m5 ? 50.0f : 2.0f);
                } else if ((i == 1 || i == 2) && !s0()) {
                    xx1 xx1Var2 = this.m2;
                    if (xx1Var2 == null || xx1Var2.getVisibility() != 0 || (ey1Var2 = this.y2) == null || ey1Var2.getVisibility() != 0 || (xx1Var = this.g2) == null || xx1Var.getVisibility() != 0) {
                        xx1 xx1Var3 = this.m2;
                        if ((xx1Var3 == null || xx1Var3.getVisibility() != 0) && (((imageView = this.x2) == null || imageView.getVisibility() != 0) && ((ey1Var = this.y2) == null || ey1Var.getTag() == null))) {
                            M = ol.M(50.0f);
                            layoutParams.rightMargin = M;
                        } else {
                            M = ol.M(98.0f);
                            layoutParams.rightMargin = M;
                        }
                    } else {
                        M = ol.M(146.0f);
                        layoutParams.rightMargin = M;
                    }
                    if (this.m5) {
                        layoutParams.rightMargin = ol.M(48.0f) + M;
                    }
                } else {
                    ey1 ey1Var3 = this.y2;
                    if (ey1Var3 == null || ey1Var3.getTag() == null) {
                        layoutParams.rightMargin = ol.M(2.0f);
                    } else {
                        layoutParams.rightMargin = ol.M(50.0f);
                    }
                }
                if (s0() || (k0() && this.u3)) {
                    vy1 vy1Var = this.F0;
                    View view = vy1Var == null ? null : (View) vy1Var.getParent();
                    if (view == null || view.getWidth() == 0 || (aVar = this.a1) == null || aVar.getWidth() == 0) {
                        M2 = ol.M(28.0f);
                    } else {
                        view.getLocationInWindow(new int[2]);
                        aVar.getLocationInWindow(new int[2]);
                        M2 = Math.max(ol.M(2.0f), Math.round((view.getWidth() + r6[0]) - ((((aVar.getWidth() / 2.0f) + (r3[0] - aVar.getTranslationX())) - ol.O(41.0f)) - ol.M(8.0f))));
                    }
                    layoutParams.rightMargin = M2;
                }
                layoutParams.rightMargin = Math.max(layoutParams.rightMargin, Math.max(0, dy1Var.l() - ol.M(44.0f)));
                dy1 dy1Var2 = this.u2;
                if (dy1Var2 != null && dy1Var2.getVisibility() == 0) {
                    layoutParams.rightMargin = Math.max(layoutParams.rightMargin, Math.max(0, this.u2.l() - ol.M(44.0f)));
                }
                if (i2 != layoutParams.rightMargin) {
                    this.F0.setLayoutParams(layoutParams);
                }
                tx1 tx1Var = this.f1;
                if (tx1Var != null) {
                    FrameLayout.LayoutParams layoutParams2 = (FrameLayout.LayoutParams) tx1Var.getLayoutParams();
                    layoutParams2.rightMargin = this.O2 == null ? z00.d(44.0f, dy1Var.l(), 0) : 0;
                    this.f1.setLayoutParams(layoutParams2);
                }
            }
        }
    }

    @Override // tkb
    public zv3 getEditField() {
        return this.F0;
    }

    @Override // tkb
    public bw1 getParentFragment() {
        return this.E3;
    }

    public void F0(Menu menu) {
    }

    public void Y0() {
    }

    public void f1(float f) {
    }

    @Override // sa4
    public final void G(float f, int i) {
    }

    public void h1(int i, int i2) {
    }
}
