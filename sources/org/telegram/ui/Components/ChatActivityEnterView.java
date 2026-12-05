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

/* compiled from: r8-map-id-e84016baf83ee6cb55ff22501fdcc2c2e94f3fd00bd2ab1c2437e097524e6461 */
/* loaded from: classes2.dex */
public class ChatActivityEnterView extends FrameLayout implements nt7, aua, wbb, hmb, sa4, evb {
    public static long X7;
    public static final /* synthetic */ int Y7 = 0;
    public boolean A0;
    public float A1;
    public boolean A2;
    public int A3;
    public final Paint A4;
    public fz1 A5;
    public tp3 A6;
    public int A7;
    public boolean B0;
    public int B1;
    public AnimatorSet B2;
    public boolean B3;
    public Drawable B4;
    public AnimatorSet B5;
    public int B6;
    public lm6 B7;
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
    public u89 D5;
    public boolean D6;
    public float D7;
    public float E;
    public boolean E0;
    public boolean E1;
    public final cy1 E2;
    public final bw1 E3;
    public Drawable E4;
    public u89 E5;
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
    public ok5 H6;
    public final um H7;
    public float I;
    public ow1 I0;
    public boolean I1;
    public int I2;
    public e97 I3;
    public final Rect I4;
    public long I5;
    public boolean I6;
    public final um I7;
    public float J;
    public final gba J0;
    public boolean J1;
    public nh9 J2;
    public e97 J3;
    public Drawable J4;
    public int J5;
    public final int[] J6;
    public zad J7;
    public boolean K;
    public final dy1 K0;
    public jm0 K1;
    public Editable K2;
    public qv1 K3;
    public final hvb K4;
    public float K5;
    public final int[] K6;
    public w02 K7;
    public TLRPC.UserFull L;
    public int L0;
    public hm0 L1;
    public boolean L2;
    public e97 L3;
    public final boolean L4;
    public s2b L5;
    public final RectF L6;
    public final ta4 L7;
    public ok5 M;
    public eb7 M0;
    public hm0 M1;
    public boolean M2;
    public TLRPC.WebPage M3;
    public final fy1 M4;
    public float M5;
    public hp3 M6;
    public final dn0 M7;
    public ok5 N;
    public long N0;
    public final Paint N1;
    public boolean N2;
    public boolean N3;
    public final sx1 N4;
    public long N5;
    public final RectF N6;
    public final dn0 N7;
    public ok5 O;
    public py1 O0;
    public float O1;
    public e97 O2;
    public zz1 O3;
    public final sx1 O4;
    public Bitmap O5;
    public svc O6;
    public final dn0 O7;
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
    public uvc S1;
    public TLRPC.ChatFull S2;
    public e97 S3;
    public boolean S4;
    public float S5;
    public qx3 S6;
    public final int[] S7;
    public boolean T;
    public xx1 T0;
    public boolean T1;
    public boolean T2;
    public emc T3;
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
    public final sc W1;
    public boolean W2;
    public boolean W3;
    public float W4;
    public float W5;
    public ValueAnimator W6;
    public int W7;
    public boolean X0;
    public long X1;
    public boolean X2;
    public e97 X3;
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
    public final bua b2;
    public e97 b3;
    public boolean b4;
    public float b5;
    public final ow1 b6;
    public final fy1 b7;
    public b8 c;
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
    public final zvb e2;
    public boolean e3;
    public boolean e4;
    public float e5;
    public float e6;
    public u89 e7;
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
    public ioc g1;
    public final xx1 g2;
    public AnimatorSet g3;
    public final fy1 g4;
    public boolean g5;
    public float g6;
    public final float[] g7;
    public float h;
    public boolean h0;
    public x89 h1;
    public final pc h2;
    public AnimatorSet h3;
    public final eg0 h4;
    public long h5;
    public boolean h6;
    public final int[] h7;
    public boolean i0;
    public oc9 i1;
    public final ImageView i2;
    public AnimatorSet i3;
    public final ry1 i4;
    public boolean i5;
    public boolean i6;
    public boolean i7;
    public String j0;
    public dp3 j1;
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
    public final no2[] k7;
    public fw1 l0;
    public boolean l1;
    public ImageView l2;
    public boolean l3;
    public final Paint l4;
    public long l5;
    public boolean l6;
    public long l7;
    public cq0 m0;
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
    public bq0 o0;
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
    public wea q0;
    public final ow1 q1;
    public final ImageView q2;
    public final boolean q3;
    public AnimatorSet q4;
    public final Paint q5;
    public final ow1 q6;
    public Paint q7;
    public float r;
    public ky1 r0;
    public lvc r1;
    public nq9 r2;
    public long r3;
    public float r4;
    private final Path r5;
    public b8 r6;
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
    public hm0 w5;
    public boolean w6;
    public boolean w7;
    public Runnable x;
    public float x0;
    public boolean x1;
    public final ImageView x2;
    public boolean x3;
    public boolean x4;
    public hm0 x5;
    public boolean x6;
    public pz x7;
    public float y;
    public boolean y0;
    public float y1;
    public ey1 y2;
    public boolean y3;
    public final g y4;
    public final tj5 y5;
    public rz4 y6;
    public ny5 y7;
    public boolean z0;
    public float z1;
    public xx1 z2;
    public boolean z3;
    public final co z4;
    public boolean z5;
    public lc z6;
    public int z7;

    /* compiled from: r8-map-id-e84016baf83ee6cb55ff22501fdcc2c2e94f3fd00bd2ab1c2437e097524e6461 */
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
        public final el0 h;
        public float h0;
        public float i0;
        public final el0 n;
        public final float r;
        public final float s;
        public final RectF w;
        public boolean x;
        public final m y;

        public RecordCircle(Context context) {
            super(context);
            el0 el0Var = new el0(11, 360928);
            this.h = el0Var;
            el0 el0Var2 = new el0(12, 360928);
            this.n = el0Var2;
            this.r = pl.O(41.0f);
            this.s = pl.M(30.0f);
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
            zoc.l(this, mVar);
            el0Var.a = pl.M(47.0f);
            el0Var.b = pl.M(55.0f);
            el0Var.b();
            el0Var2.a = pl.M(47.0f);
            el0Var2.b = pl.M(55.0f);
            el0Var2.b();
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
            return i < 0.5f ? wub.C(i, 4.0f, i, i) : 1.0f - (((float) Math.pow((i * (-2.0f)) + 2.0f, 3.0d)) / 2.0f);
        }

        public static float g(float f) {
            float i = 1.0f - Utilities.i(f, 1.0f, 0.0f);
            return cq1.g(i, i, i, 1.0f);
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
            hvb hvbVar = chatActivityEnterView.K4;
            if (chatActivityEnterView.D4 != null) {
                return;
            }
            Drawable mutate = getResources().getDrawable(R.drawable.input_mic_pressed).mutate();
            chatActivityEnterView.D4 = mutate;
            int i = lvb.Tf;
            PorterDuff.Mode mode = PorterDuff.Mode.MULTIPLY;
            jwb.x(this, mutate, i, hvbVar, mode);
            Drawable mutate2 = getResources().getDrawable(R.drawable.input_video_pressed).mutate();
            chatActivityEnterView.E4 = mutate2;
            jwb.x(this, mutate2, i, hvbVar, mode);
            Drawable mutate3 = getResources().getDrawable(R.drawable.send_plane_24).mutate();
            chatActivityEnterView.F4 = mutate3;
            jwb.x(this, mutate3, i, hvbVar, mode);
            Drawable mutate4 = getResources().getDrawable(R.drawable.input_mic).mutate();
            chatActivityEnterView.B4 = mutate4;
            int i2 = lvb.Nl;
            jwb.x(this, mutate4, i2, hvbVar, mode);
            Drawable mutate5 = getResources().getDrawable(R.drawable.input_video).mutate();
            chatActivityEnterView.C4 = mutate5;
            jwb.x(this, mutate5, i2, hvbVar, mode);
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
                        drawable.setAlpha(rt7.d4);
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
            float min = Math.min(measuredHeight - y, pl.M(32.0f));
            float f16 = (y + measuredHeight) / 2.0f;
            float O = pl.O(19.0f);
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
                    f4 = ((aVar.getWidth() + (r9[0] - iArr5[0])) - pl.O(3.0f)) - O;
                    f5 = ((aVar.getHeight() + (r9[1] - iArr5[1])) - pl.O(3.0f)) - O;
                }
                z = false;
            }
            float f18 = f(f13 / 0.62f);
            float f19 = f13 - 0.5f;
            float max = 0.56f * Math.max(0.0f, f19);
            float k = k(max, 5.2f);
            float k2 = k(max - 0.02f, 4.4f);
            float f20 = ((0.07f * k * (1.0f - f(f19 / 0.32f))) + 1.0f) * pl.T1(f3, O, f18);
            float T1 = pl.T1(f, f4, f18);
            float T12 = pl.T1(f2, f5, f18);
            float g = g(f13 / 0.58f);
            float f21 = f13 / 0.5f;
            float B = wub.B(k2, 0.09f, 1.0f, pl.T1(Math.min(min, f20 * 1.1f) * 0.8f, min, g(f21)));
            float M = pl.M(16.0f);
            if (f13 < 0.5f) {
                f6 = B;
                cos = pl.T1(T1 - (f20 * 0.35f), x2 - M, g(f21));
            } else {
                f6 = B;
                cos = x2 - (M * ((float) (Math.cos(((max * 3.141592653589793d) * 2.0d) * 2.6d) * Math.exp((-max) * 13.0f))));
            }
            float T13 = pl.T1((T1 - (f20 * 0.35f)) - f6, x, f((f13 - 0.16f) / 0.6f)) - (pl.M(5.0f) * k2);
            float T14 = pl.T1(T12, f16, g);
            float min2 = Math.min(T13, cos - f6);
            float f22 = f6 / 2.0f;
            RectF rectF = this.U;
            rectF.set(min2, T14 - f22, cos, T14 + f22);
            int f23 = mo2.f(f((f13 - 0.6f) / 0.4f), chatActivityEnterView.I0(lvb.Uf), chatActivityEnterView.I0(lvb.Pe));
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
                float max2 = Math.max(pl.O(0.6f), 0.85f * f22 * ((float) Math.pow(1.0d - Math.pow(f21, 1.4d), 1.2d)));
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
                    path2.cubicTo(pl.T1(cos2, f26, 0.55f), pl.T1(sin, f28, 0.9f), pl.T1(f26, cos2, 0.3f), f28, f26, f28);
                    path2.cubicTo(pl.T1(f26, cos3, 0.3f), f28, pl.T1(cos3, f26, 0.55f), pl.T1(sin3, f28, 0.9f), cos3, sin3);
                    path2.lineTo(cos3, sin4);
                    float f29 = f27 + max2;
                    path2.cubicTo(pl.T1(cos3, f26, 0.55f), pl.T1(sin4, f29, 0.9f), pl.T1(f26, cos3, 0.3f), f29, f26, f29);
                    path2.cubicTo(pl.T1(f26, cos2, 0.3f), f29, pl.T1(cos2, f26, 0.55f), pl.T1(sin2, f29, 0.9f), cos2, sin2);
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
                oc9 oc9Var = chatActivityEnterView.i1;
                float g2 = (g(f19 / 0.5f) * 0.65f) + 0.35f;
                oc9Var.Q.set(rectF2);
                oc9Var.R = g2;
                oc9Var.invalidate();
            } else {
                this.S.addRoundRect(rectF, f22, f22, direction);
                oc9 oc9Var2 = chatActivityEnterView.i1;
                oc9Var2.Q.set(rectF);
                oc9Var2.R = -1.0f;
                oc9Var2.invalidate();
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
                    centerX = pl.T1(centerX, f33, f12);
                    f32 = pl.T1(f32, f34, f12);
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
                oc9 oc9Var3 = chatActivityEnterView.i1;
                oc9Var3.Q.set(rectF2);
                oc9Var3.R = f11;
                oc9Var3.invalidate();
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
            int i = lvb.Uf;
            paint.setColor(chatActivityEnterView.I0(i));
            this.h.d.setColor(mo2.o(chatActivityEnterView.I0(i), 38));
            this.n.d.setColor(mo2.o(chatActivityEnterView.I0(i), 76));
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
            ob2 F0;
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
            oc9 oc9Var;
            oc9 oc9Var2;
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
                int i5 = ChatActivityEnterView.Y7;
                Paint paint4 = chatActivityEnterView.Z5;
                if (chatActivityEnterView.X5) {
                    if (chatActivityEnterView.O5 != null) {
                        float currentAnimationTimeMillis = (chatActivityEnterView.M5 != 0.0f ? AnimationUtils.currentAnimationTimeMillis() - chatActivityEnterView.N5 : chatActivityEnterView.T5) / 1000.0f;
                        float i6 = Utilities.i((currentAnimationTimeMillis - 0.04f) / (chatActivityEnterView.M5 != 0.0f ? 0.12f : 0.2f), 1.0f, 0.0f);
                        float T1 = pl.T1(chatActivityEnterView.R5, chatActivityEnterView.S5, i6);
                        if (i6 < 1.0f) {
                            canvas.save();
                            canvas.translate(Math.min(currentAnimationTimeMillis, 0.09f) * chatActivityEnterView.M5, 0.0f);
                            canvas.clipRect(T1, chatActivityEnterView.Q5, chatActivityEnterView.P5 + chatActivityEnterView.O5.getWidth(), chatActivityEnterView.Q5 + chatActivityEnterView.O5.getHeight());
                            paint4.setAlpha((int) ((1.0f - ChatActivityEnterView.S2(0.015f, 0.09f, currentAnimationTimeMillis)) * 255.0f));
                            canvas.drawBitmap(chatActivityEnterView.O5, chatActivityEnterView.P5, chatActivityEnterView.Q5, paint4);
                            canvas.restore();
                        }
                    }
                    s2b s2bVar = chatActivityEnterView.L5;
                    if (s2bVar != null && s2bVar.b(canvas, 1.0f)) {
                        invalidate();
                    }
                }
                this.d = System.currentTimeMillis();
                return;
            }
            int measuredWidth = getMeasuredWidth() - pl.N(26.0f);
            int M2 = (int) (pl.M(170.0f) + 0.0f);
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
            float interpolation = chatActivityEnterView.i5 ? j63.g.getInterpolation(1.0f - chatActivityEnterView.X4) * 0.7f : (chatActivityEnterView.X4 * 0.3f) + 0.7f;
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
                        B = zt2.B(f41, 0.38f, 0.25f, 0.0f);
                    }
                    this.e = Math.max(f28, ((chatActivityEnterView.d5 - 0.38f) - f29) / 0.37f);
                    j63 j63Var = j63.j;
                    float interpolation2 = j63Var.getInterpolation(f42);
                    float interpolation3 = j63Var.getInterpolation(B);
                    this.e = j63Var.getInterpolation(this.e);
                    float M3 = pl.M(8.0f);
                    float A2 = tg4.A(1.0f, interpolation3, ((pl.M(16.0f) * interpolation2) + f39) - M3, M3);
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
                            float M4 = pl.M(19.0f);
                            if (chatActivityEnterView.H0(fArr2)) {
                                M4 = fArr2[i];
                            }
                            f11 = f5;
                            f4 = pl.T1(f4, M4, chatActivityEnterView.V6);
                            if (this.e <= 0.0f) {
                                f12 = f39;
                                paint3.setColor(mo2.f(this.e, chatActivityEnterView.I0(lvb.Uf), chatActivityEnterView.I0(lvb.bg)));
                            } else {
                                f12 = f39;
                                paint3.setColor(chatActivityEnterView.I0(lvb.Uf));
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
                                rect2.set(i2 - pl.M(12.0f), M2 - pl.M(12.0f), pl.M(12.0f) + i2, pl.M(12.0f) + M2);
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
                                rect2.set(cq1.A(i7, i2, drawable), cq1.z(i7, M2, drawable), cq1.x(i7, i2, drawable), cq1.j(i7, M2, drawable));
                                if (drawable8 != null) {
                                    drawable8.setBounds(cq1.A(i7, i2, drawable8), cq1.z(i7, M2, drawable8), cq1.x(i7, i2, drawable8), cq1.j(i7, M2, drawable8));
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
                            e = rc6.e(360928);
                            el0 el0Var = this.n;
                            el0 el0Var2 = this.h;
                            if (e) {
                                c = 1;
                            } else {
                                el0Var2.a = pl.M(47.0f);
                                c = 1;
                                el0Var2.b = (pl.M(15.0f) * 0.6f) + pl.M(47.0f);
                                el0Var.a = pl.M(50.0f);
                                el0Var.b = (pl.M(f15) * 0.6f) + pl.M(50.0f);
                                el0Var.f(currentTimeMillis);
                                el0Var.e(el0Var.t, 1.01f);
                                el0Var2.f(currentTimeMillis);
                                el0Var2.e(el0Var2.t, 1.02f);
                            }
                            this.d = System.currentTimeMillis();
                            float f48 = chatActivityEnterView.X4;
                            float f49 = f48 <= 0.7f ? 1.0f : f48 / 0.7f;
                            if (chatActivityEnterView.E1) {
                                float f50 = chatActivityEnterView.a5;
                                if (f50 > 0.0f) {
                                    f18 = 1.0f;
                                    f19 = 1.0f - j63.g.getInterpolation(Math.min(1.0f, f50));
                                    f20 = (chatActivityEnterView.k0() ? f18 - chatActivityEnterView.V6 : f18) * f19;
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
                                    c2 = (Build.VERSION.SDK_INT >= 33 || (lVar = chatActivityEnterView.D2) == null || !lVar.E0 || !lvb.I.o() || pl.B(chatActivityEnterView.I0(lvb.d6)) >= 0.5f || (!chatActivityEnterView.u3 && chatActivityEnterView.a5 == 0.0f && chatActivityEnterView.d5 == 0.0f && !chatActivityEnterView.i5)) ? (char) 0 : c;
                                    int i8 = ChatActivityEnterView.Y7;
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
                                            svc svcVar = chatActivityEnterView.O6;
                                            if (svcVar == null) {
                                                svcVar = new svc();
                                                chatActivityEnterView.O6 = svcVar;
                                            }
                                            if (F0.h == null) {
                                                F0.h = new g11((Object) chatActivityEnterView, (Object) F0, (byte) 20);
                                            }
                                            svcVar.e = uptimeMillis;
                                            svcVar.c = 0.0f;
                                            svcVar.d = uptimeMillis;
                                            for (int i9 = 0; i9 < 160; i9++) {
                                                svcVar.o[i9] = false;
                                            }
                                            svcVar.u = 0L;
                                            svcVar.p = 0.0f;
                                        }
                                        float min = Math.min(50.0f, Math.max(0.0f, uptimeMillis - this.f0));
                                        dp3 dp3Var = chatActivityEnterView.j1;
                                        if (dp3Var == null || !dp3Var.q() || chatActivityEnterView.E1) {
                                            f24 = f49;
                                        } else {
                                            f24 = f49;
                                            this.h0 = cq1.w(min, f16, this.h0, 0.0f);
                                        }
                                        float c4 = c(f22) * j63.g.getInterpolation(c((uptimeMillis - this.g0) / 200.0f)) * this.h0;
                                        if (c4 > 0.0f || this.e0 > 0.0f) {
                                            F0.invalidate();
                                        }
                                        this.e0 = c4;
                                        this.f0 = uptimeMillis;
                                    }
                                    if (rc6.e(360928) && f14 != 1.0f && ((f17 < 0.4f || (chatActivityEnterView.E1 && f20 > 0.01f)) && f24 > 0.0f && !chatActivityEnterView.i5)) {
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
                                        A = tg4.A(!z2 ? 1.0f : 0.0f, f54, 0.18f, f54);
                                        this.Q = A;
                                        if (Math.abs((!z2 ? 1.0f : 0.0f) - A) > 0.01f) {
                                            invalidate();
                                        }
                                        if (!this.N && this.Q < 0.99f) {
                                            float interpolation4 = (1.0f - this.Q) * j63.g.getInterpolation(this.I);
                                            int save = canvas.save();
                                            float A3 = wub.A(el0Var.t, 1.4f, 0.878f, f20 * chatActivityEnterView.V4 * f21 * f24 * interpolation4);
                                            canvas.scale(A3, A3, i3 + chatActivityEnterView.k5, f30);
                                            el0Var.a(i3 + chatActivityEnterView.k5, f30, canvas, el0Var.d);
                                            canvas.restoreToCount(save);
                                            float A4 = wub.A(el0Var2.t, 1.4f, 0.926f, f20 * chatActivityEnterView.V4 * f21 * f24 * interpolation4);
                                            int save2 = canvas.save();
                                            canvas.scale(A4, A4, i3 + chatActivityEnterView.k5, f30);
                                            el0Var2.a(i3 + chatActivityEnterView.k5, f30, canvas, el0Var2.d);
                                            canvas.restoreToCount(save2);
                                        }
                                    }
                                    float max = (chatActivityEnterView.i5 || chatActivityEnterView.X4 >= 1.0f) ? f13 : Math.max(f13, pl.M(19.0f));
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
                                            char c5 = (f55 == 0.0f || !chatActivityEnterView.J1 || chatActivityEnterView.d1 || (oc9Var2 = chatActivityEnterView.i1) == null || oc9Var2.S) ? (char) 0 : c;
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
                                                } else if (chatActivityEnterView.d1 || this.e <= 0.0f || (oc9Var = chatActivityEnterView.i1) == null || (chatActivityEnterView.J1 && oc9Var.S)) {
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
                                                    for (View view = (View) oc9Var.getParent(); view != getParent(); view = (View) view.getParent()) {
                                                        i11 = (int) (view.getY() + i11);
                                                        i10 = (int) (view.getX() + i10);
                                                    }
                                                    float f62 = i11;
                                                    float y = (oc9Var.getY() + f62) - getY();
                                                    float y2 = ((oc9Var.getY() + oc9Var.getMeasuredHeight()) + f62) - getY();
                                                    float f63 = i10;
                                                    float x = (((oc9Var.getX() + oc9Var.getMeasuredWidth()) + f63) - getX()) - chatActivityEnterView.J;
                                                    float x2 = ((oc9Var.getX() + f63) - getX()) + chatActivityEnterView.J;
                                                    rect = rect2;
                                                    if (!chatActivityEnterView.d1) {
                                                        oc9Var.getMeasuredHeight();
                                                    }
                                                    float T12 = pl.T1(f58, y, this.e);
                                                    float T13 = pl.T1(f57, y2, this.e);
                                                    float T14 = pl.T1(f61, x2, this.e);
                                                    float T15 = pl.T1(f60, x, this.e);
                                                    RectF rectF = this.w;
                                                    rectF.set(T14, T12, T15, T13);
                                                    if (chatActivityEnterView.J1) {
                                                        getLocationInWindow(iArr2);
                                                        chatActivityEnterView.i1.getLocationInWindow(iArr);
                                                        rectF.offset(r2[0] - r4[0], r2[c] - r4[c]);
                                                        oc9 oc9Var3 = chatActivityEnterView.i1;
                                                        float f64 = this.e;
                                                        oc9Var3.Q.set(rectF);
                                                        oc9Var3.R = f64;
                                                        oc9Var3.invalidate();
                                                    } else {
                                                        chatActivityEnterView.i1.a(canvas, rectF, this.e);
                                                    }
                                                }
                                                if (c3 != 0) {
                                                    int save3 = canvas.save();
                                                    float f65 = f27 - f17;
                                                    canvas.translate(chatActivityEnterView.k5, 0.0f);
                                                    this.d0 = c((max - pl.M(19.0f)) / Math.max(f27, f2 - pl.M(19.0f)));
                                                    int z3 = (int) tg4.z(f27, f14, f65, 255.0f);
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
                                                            int round = Math.round(pl.T1(f68, f66, f70));
                                                            int round2 = Math.round(pl.T1(f69, f67, f70));
                                                            drawable5.setBounds(round, round2, intrinsicWidth + round, intrinsicHeight + round2);
                                                            this.d0 = f26;
                                                            z3 = (int) (f65 * 255.0f);
                                                        }
                                                    }
                                                    float f71 = this.Q;
                                                    if (f71 <= 0.01f || chatActivityEnterView.d5 != 0.0f) {
                                                        i4 = i3;
                                                        drawable3 = drawable6;
                                                        Drawable drawable12 = drawable5;
                                                        int i12 = z3;
                                                        drawable4 = drawable12;
                                                        d(canvas, drawable4, drawable3, this.f, i12);
                                                    } else {
                                                        float f72 = z3;
                                                        int i13 = (int) ((1.0f - f71) * f72);
                                                        Drawable drawable13 = drawable5;
                                                        drawable3 = drawable6;
                                                        d(canvas, drawable13, drawable3, this.f, i13);
                                                        float T16 = pl.T1(0.6f, 1.0f, this.Q) * pl.O(6.5f);
                                                        Paint paint5 = this.R;
                                                        paint5.setColor(-1);
                                                        paint5.setAlpha((int) (f72 * this.Q));
                                                        RectF rectF2 = pl.P;
                                                        i4 = i3;
                                                        float f73 = i4;
                                                        rectF2.set(f73 - T16, f25 - T16, f73 + T16, T16 + f25);
                                                        canvas.drawRoundRect(rectF2, pl.O(3.0f), pl.O(3.0f), paint5);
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
                                                    this.d0 = c((max - pl.M(19.0f)) / Math.max(1.0f, f2 - pl.M(19.0f)));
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
                            f20 = (chatActivityEnterView.k0() ? f18 - chatActivityEnterView.V6 : f18) * f19;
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
                            int i82 = ChatActivityEnterView.Y7;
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
                            if (rc6.e(360928)) {
                                if (this.J) {
                                }
                                float f542 = this.Q;
                                z2 = chatActivityEnterView.t1;
                                A = tg4.A(!z2 ? 1.0f : 0.0f, f542, 0.18f, f542);
                                this.Q = A;
                                if (Math.abs((!z2 ? 1.0f : 0.0f) - A) > 0.01f) {
                                }
                                if (!this.N) {
                                    float interpolation42 = (1.0f - this.Q) * j63.g.getInterpolation(this.I);
                                    int save5 = canvas.save();
                                    float A32 = wub.A(el0Var.t, 1.4f, 0.878f, f20 * chatActivityEnterView.V4 * f21 * f24 * interpolation42);
                                    canvas.scale(A32, A32, i3 + chatActivityEnterView.k5, f30);
                                    el0Var.a(i3 + chatActivityEnterView.k5, f30, canvas, el0Var.d);
                                    canvas.restoreToCount(save5);
                                    float A42 = wub.A(el0Var2.t, 1.4f, 0.926f, f20 * chatActivityEnterView.V4 * f21 * f24 * interpolation42);
                                    int save22 = canvas.save();
                                    canvas.scale(A42, A42, i3 + chatActivityEnterView.k5, f30);
                                    el0Var2.a(i3 + chatActivityEnterView.k5, f30, canvas, el0Var2.d);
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
                    e = rc6.e(360928);
                    el0 el0Var3 = this.n;
                    el0 el0Var22 = this.h;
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
                    f20 = (chatActivityEnterView.k0() ? f18 - chatActivityEnterView.V6 : f18) * f19;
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
                    int i822 = ChatActivityEnterView.Y7;
                    F0 = chatActivityEnterView.F0();
                    i3 = i2;
                    if (c2 != 0) {
                    }
                    f24 = f49;
                    if (this.e0 > 0.0f) {
                    }
                    this.e0 = 0.0f;
                    this.g0 = 0L;
                    if (rc6.e(360928)) {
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
                        f75 = zt2.B(f75, 0.6f, 0.4f, 0.0f);
                    }
                    j63 j63Var2 = j63.j;
                    f5 = j63Var2.getInterpolation(f76);
                    float interpolation5 = j63Var2.getInterpolation(f75);
                    if (!chatActivityEnterView.k0()) {
                        M = (pl.M(16.0f) * f5) + f39;
                    } else if (chatActivityEnterView.V6 > f8) {
                        float M5 = pl.M(19.0f);
                        if (chatActivityEnterView.H0(fArr2)) {
                            M5 = fArr2[i];
                        }
                        M = pl.T1(f39, M5, chatActivityEnterView.V6);
                    } else {
                        M = f39;
                    }
                    f4 = M * (1.0f - interpolation5);
                    if (rc6.e(360928)) {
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
                e = rc6.e(360928);
                el0 el0Var32 = this.n;
                el0 el0Var222 = this.h;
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
                f20 = (chatActivityEnterView.k0() ? f18 - chatActivityEnterView.V6 : f18) * f19;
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
                int i8222 = ChatActivityEnterView.Y7;
                F0 = chatActivityEnterView.F0();
                i3 = i2;
                if (c2 != 0) {
                }
                f24 = f49;
                if (this.e0 > 0.0f) {
                }
                this.e0 = 0.0f;
                this.g0 = 0L;
                if (rc6.e(360928)) {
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
            e = rc6.e(360928);
            el0 el0Var322 = this.n;
            el0 el0Var2222 = this.h;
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
            f20 = (chatActivityEnterView.k0() ? f18 - chatActivityEnterView.V6 : f18) * f19;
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
            int i82222 = ChatActivityEnterView.Y7;
            F0 = chatActivityEnterView.F0();
            i3 = i2;
            if (c2 != 0) {
            }
            f24 = f49;
            if (this.e0 > 0.0f) {
            }
            this.e0 = 0.0f;
            this.g0 = 0L;
            if (rc6.e(360928)) {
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
            super.onMeasure(i, View.MeasureSpec.makeMeasureSpec(pl.M(194.0f), TLObject.FLAG_30));
            float measuredWidth = getMeasuredWidth() * 0.35f;
            if (measuredWidth > pl.M(140.0f)) {
                measuredWidth = pl.M(140.0f);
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
    /* compiled from: r8-map-id-e84016baf83ee6cb55ff22501fdcc2c2e94f3fd00bd2ab1c2437e097524e6461 */
    public class SlideTextView extends View {
        public StaticLayout E;
        public StaticLayout F;
        public boolean G;
        public boolean H;
        public final Rect I;
        public fg0 J;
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
            boolean z = pl.q.x <= pl.M(320.0f);
            this.L = z;
            TextPaint textPaint = new TextPaint(1);
            this.a = textPaint;
            textPaint.setTextSize(pl.M(z ? 13.0f : 15.0f));
            TextPaint textPaint2 = new TextPaint(1);
            this.b = textPaint2;
            io9.o(textPaint2, pl.M(15.0f));
            int i = lvb.Nl;
            int i2 = ChatActivityEnterView.Y7;
            paint.setColor(ChatActivityEnterView.this.I0(i));
            paint.setStyle(Paint.Style.STROKE);
            paint.setStrokeWidth(pl.O(z ? 1.0f : 1.6f));
            paint.setStrokeCap(Paint.Cap.ROUND);
            paint.setStrokeJoin(Paint.Join.ROUND);
            String M0 = ag6.M0(2131744985, null);
            this.d = M0;
            String M02 = ag6.M0(2131752562, "Cancel");
            this.e = M02;
            this.x = M0.toLowerCase().indexOf(M02.toLowerCase());
            b();
        }

        public final void a() {
            this.r = 1.0f;
        }

        public final void b() {
            int i = lvb.eg;
            int i2 = ChatActivityEnterView.Y7;
            ChatActivityEnterView chatActivityEnterView = ChatActivityEnterView.this;
            int I0 = chatActivityEnterView.I0(i);
            TextPaint textPaint = this.a;
            textPaint.setColor(I0);
            int i3 = lvb.dg;
            int I02 = chatActivityEnterView.I0(i3);
            this.b.setColor(I02);
            textPaint.getAlpha();
            this.s = r4.getAlpha();
            fg0 h0 = lvb.h0(pl.M(60.0f), 0, mo2.o(chatActivityEnterView.I0(i3), 26));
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
            fg0 fg0Var = this.J;
            if (fg0Var != null) {
                fg0Var.jumpToCurrentState();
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
                int M2 = pl.M(16.0f) + staticLayout.getWidth();
                int I0 = (pl.B(chatActivityEnterView.I0(lvb.d6)) >= 0.5f || (lVar = chatActivityEnterView.D2) == null) ? chatActivityEnterView.I0(lvb.eg) : lVar.s.getColor();
                TextPaint textPaint = this.a;
                textPaint.setColor(I0);
                textPaint.setAlpha((int) ((1.0f - this.n) * Color.alpha(I0) * this.r));
                this.b.setAlpha((int) (this.s * this.n));
                int color = textPaint.getColor();
                Paint paint = this.c;
                paint.setColor(color);
                boolean z = this.L;
                if (z) {
                    this.w = pl.M(16.0f);
                } else {
                    System.currentTimeMillis();
                    System.currentTimeMillis();
                    if (this.n == 0.0f && this.r > 0.8f) {
                        float currentTimeMillis = (System.currentTimeMillis() % 2000) / 2000.0f;
                        this.w = (-pl.M(6.0f)) * (currentTimeMillis < 0.5f ? (currentTimeMillis * 4.0f) - 1.0f : 3.0f - (currentTimeMillis * 4.0f));
                    }
                }
                int i4 = this.x;
                boolean z2 = i4 >= 0;
                int M3 = pl.M(5.0f) + ((int) ((getMeasuredWidth() - this.f) / 2.0f));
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
                float M4 = (((((1.0f - f10) * f9) * this.r) + f8) - (f * f10)) + pl.M(16.0f);
                float M5 = z2 ? 0.0f : this.n * pl.M(12.0f);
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
                    canvas2.clipRect((f02Var == null ? 0.0f : f02Var.getLeftProperty()) + pl.M(f7), 0.0f, getMeasuredWidth(), getMeasuredHeight());
                    canvas2.save();
                    int i5 = (int) f6;
                    canvas2.translate((i5 - pl.M(z ? 7.0f : 10.0f)) + i2, f3);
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
                    M = (f6 + f2) - (pl.M(f4) * this.n);
                } else {
                    measuredHeight -= pl.M(12.0f) - f3;
                    M = i;
                }
                Rect rect = this.I;
                rect.set((int) M, (int) measuredHeight, (int) (this.F.getWidth() + M), (int) (this.F.getHeight() + measuredHeight));
                rect.inset(-pl.M(f4), -pl.M(f4));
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
                    path.setLastPoint(pl.O(2.5f), f - pl.O(3.12f));
                    this.y.lineTo(0.0f, f);
                    this.y.lineTo(pl.O(2.5f), pl.O(3.12f) + f);
                } else {
                    float f2 = measuredHeight2;
                    path.setLastPoint(pl.O(4.0f), f2 - pl.O(5.0f));
                    this.y.lineTo(0.0f, f2);
                    this.y.lineTo(pl.O(4.0f), pl.O(5.0f) + f2);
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
                    chatActivityEnterView.O3.F1(5, 0, chatActivityEnterView.P ? Integer.MAX_VALUE : 0, chatActivityEnterView.p7, 0L, true);
                    dy1 dy1Var = chatActivityEnterView.K0;
                    chatActivityEnterView.p7 = 0L;
                    dy1Var.setEffect(0L);
                } else {
                    chatActivityEnterView.O3.z0(0);
                    MediaController.z().F0(0, 0, false, chatActivityEnterView.P);
                }
                chatActivityEnterView.Q3 = null;
                chatActivityEnterView.S3 = null;
                chatActivityEnterView.T3 = null;
                chatActivityEnterView.X1 = 0L;
                chatActivityEnterView.u3 = false;
                sw6 d0 = sw6.d0(chatActivityEnterView.R);
                long j2 = chatActivityEnterView.F3;
                bw1 bw1Var = chatActivityEnterView.E3;
                if (bw1Var != null && bw1Var.x4) {
                    j = bw1Var.c();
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

    public ChatActivityEnterView(Activity activity, bua buaVar, bw1 bw1Var, boolean z, hvb hvbVar) {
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
        int i2 = nic.t0;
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
        this.W1 = new sc(this, (byte) 19);
        this.k2 = 1.0f;
        this.U2 = -1;
        this.Y2 = true;
        this.s3 = -1.0f;
        this.t3 = pl.M(80.0f);
        this.C3 = new int[2];
        this.N3 = true;
        this.d4 = -1;
        this.f4 = true;
        this.g4 = new fy1(this, (byte) 0);
        this.h4 = new eg0(this);
        this.i4 = new ry1(Integer.class, "translationY", (byte) 0);
        this.j4 = new b(Float.class, "scale");
        this.k4 = new e(Float.class, "controlsScale");
        this.l4 = new Paint(1);
        this.y4 = new g(this);
        this.z4 = new co((int[]) null);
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
        this.y5 = new tj5((byte) 15);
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
        this.k7 = new no2[1];
        this.W7 = 1;
        this.z7 = -1;
        Paint paint = new Paint(1);
        this.E7 = paint;
        LinearGradient linearGradient = new LinearGradient(0.0f, 0.0f, 0.0f, 16.0f, new int[]{-1, 16777215}, new float[]{0.0f, 1.0f}, Shader.TileMode.CLAMP);
        this.F7 = linearGradient;
        this.G7 = new Matrix();
        j63 j63Var = j63.h;
        this.H7 = new um(this, 0L, 280L, j63Var);
        this.I7 = new um(this, 0L, 280L, j63Var);
        paint.setXfermode(new PorterDuffXfermode(PorterDuff.Mode.DST_OUT));
        paint.setShader(linearGradient);
        j63 j63Var2 = pc2.V;
        this.L7 = new ta4(0, this, j63Var2, 250L);
        this.M7 = new dn0(1, this, j63Var2, 250L, false);
        this.N7 = new dn0(2, this, j63Var, 320L, false);
        this.O7 = new dn0(3, this, j63Var, 320L, false);
        this.S7 = new int[2];
        this.T7 = new int[2];
        this.K4 = hvbVar;
        this.L4 = z;
        this.X2 = z && !pl.E && (bw1Var == null || !bw1Var.isInBubbleMode());
        Paint paint2 = new Paint(1);
        this.F2 = paint2;
        paint2.setColor(I0(lvb.Sf));
        setFocusable(true);
        setFocusableInTouchMode(true);
        setWillNotDraw(false);
        setClipChildren(false);
        rt7.f(this.R).b(this, rt7.n2);
        rt7.f(this.R).b(this, rt7.q2);
        rt7.f(this.R).b(this, rt7.r2);
        rt7.f(this.R).b(this, rt7.o2);
        rt7.f(this.R).b(this, rt7.Z5);
        rt7.f(this.R).b(this, rt7.p2);
        rt7.f(this.R).b(this, rt7.m2);
        rt7.f(this.R).b(this, rt7.s);
        rt7.f(this.R).b(this, rt7.t2);
        rt7.f(this.R).b(this, rt7.v2);
        rt7.f(this.R).b(this, rt7.g2);
        rt7.f(this.R).b(this, rt7.B0);
        rt7.f(this.R).b(this, rt7.K);
        rt7.f(this.R).b(this, rt7.p1);
        rt7.f(this.R).b(this, rt7.u2);
        rt7.f(this.R).b(this, rt7.U2);
        rt7.f(this.R).b(this, rt7.b3);
        rt7.f(this.R).b(this, rt7.k5);
        rt7.f(this.R).b(this, rt7.T3);
        rt7.e().b(this, rt7.n4);
        this.D3 = activity;
        this.E3 = bw1Var;
        if (bw1Var != null) {
            this.v3 = bw1Var.getClassGuid();
        }
        this.b2 = buaVar;
        this.c2 = buaVar;
        buaVar.setDelegate(this);
        this.q3 = kh7.e1().getBoolean("send_by_enter", false);
        tx1 tx1Var = new tx1(this, activity, (byte) 0);
        this.o2 = tx1Var;
        tx1Var.setClipChildren(false);
        tx1Var.setClipToPadding(false);
        tx1Var.setPadding(0, pl.M(1.0f), 0, 0);
        addView(tx1Var, j0f.d(-1, -2.0f, 83, 0.0f, 1.0f, 0.0f, 0.0f));
        tx1 tx1Var2 = new tx1(this, activity, b2);
        this.n2 = tx1Var2;
        tx1Var2.setClipChildren(false);
        tx1Var.addView(tx1Var2, j0f.d(-1, -2.0f, 80, 0.0f, 0.0f, 44.0f, 0.0f));
        vx1 vx1Var = new vx1(this, activity);
        this.R0 = vx1Var;
        vx1Var.setContentDescription(ag6.M0(2131754880, null));
        vx1Var.setFocusable(true);
        int M = pl.M(7.5f);
        vx1Var.setPadding(M, M, M, M);
        int i3 = lvb.Nl;
        PorterDuff.Mode mode = PorterDuff.Mode.SRC_IN;
        jwb.s(vx1Var, i3, hvbVar, mode);
        int i4 = lvb.i6;
        int I0 = I0(i4);
        float M2 = pl.M(19.0f);
        int M3 = pl.M(1.0f);
        int M4 = pl.M(3.0f);
        vx1Var.setBackground(lvb.W(M2, I0, M3, M4, M3, M4));
        byte b3 = 3;
        vx1Var.setOnClickListener(new rw1(this, b3));
        tx1Var2.addView(vx1Var, j0f.d(44, 44.0f, 83, 2.0f, 0.0f, 0.0f, 0.0f));
        N1(false, false);
        ImageView imageView = new ImageView(activity);
        this.S0 = imageView;
        ImageView.ScaleType scaleType = ImageView.ScaleType.CENTER;
        imageView.setScaleType(scaleType);
        imageView.setImageResource(R.drawable.menu_delete_old);
        jwb.s(imageView, i3, hvbVar, mode);
        int I02 = I0(i4);
        float M5 = pl.M(19.0f);
        int M6 = pl.M(1.0f);
        int M7 = pl.M(3.0f);
        imageView.setBackground(lvb.W(M5, I02, M6, M7, M6, M7));
        imageView.setVisibility(8);
        imageView.setContentDescription(ag6.M0(2131754023, null));
        imageView.setOnClickListener(new sc1((Object) this, (Object) hvbVar, (byte) 10));
        tx1Var2.addView(imageView, j0f.d(44, 44.0f, 83, 2.0f, 0.0f, 0.0f, 0.0f));
        if (z) {
            int i5 = bw1Var != null ? bw1Var.g4 : -1;
            zvb zvbVar = new zvb(b3, activity, this);
            this.e2 = zvbVar;
            zvbVar.setOrientation(0);
            zvbVar.setEnabled(false);
            zvbVar.setClipChildren(false);
            tx1Var2.addView(zvbVar, j0f.d(-2, 44.0f, 85, 0.0f, 0.0f, 44.0f, 0.0f));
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
                imageView2.setContentDescription(ag6.M0(i, str));
                jwb.s(imageView2, i3, hvbVar, PorterDuff.Mode.MULTIPLY);
                imageView2.setScaleType(scaleType);
                fg0 f0 = lvb.f0(I0(i4), 1, -1);
                fwb M8 = jwb.M(i4);
                imageView2.setBackground(f0);
                jwb.j(imageView2, f0, null, M8, hvbVar);
                imageView2.setVisibility((!this.W2 || ((zz1Var = this.O3) != null && zz1Var.b0())) ? 8 : 0);
                zvbVar.addView(imageView2, j0f.o(44, 44));
                imageView2.setOnClickListener(new wx1(this, bw1Var, activity));
            }
            xx1 xx1Var = new xx1(this, activity, (byte) 0);
            this.g2 = xx1Var;
            xx1Var.setScaleType(scaleType);
            jwb.s(xx1Var, i3, hvbVar, PorterDuff.Mode.MULTIPLY);
            xx1Var.setImageResource(R.drawable.msg_input_attach2);
            fg0 f02 = lvb.f0(I0(i4), 1, -1);
            fwb M9 = jwb.M(i4);
            xx1Var.setBackground(f02);
            jwb.j(xx1Var, f02, null, M9, hvbVar);
            tx1Var2.addView(xx1Var, j0f.e(44, 44, 85));
            b = 4;
            xx1Var.setOnClickListener(new rw1(this, b));
            xx1Var.setContentDescription(ag6.M0(2131754917, null));
            x2(1);
        } else {
            b = 4;
        }
        ImageView imageView3 = new ImageView(activity);
        this.i2 = imageView3;
        pc pcVar = new pc(activity);
        this.h2 = pcVar;
        imageView3.setImageDrawable(pcVar);
        imageView3.setScaleType(scaleType);
        PorterDuff.Mode mode2 = PorterDuff.Mode.MULTIPLY;
        jwb.s(imageView3, i3, hvbVar, mode2);
        fg0 f03 = lvb.f0(I0(i4), 1, pl.M(16.0f));
        fwb M10 = jwb.M(i4);
        imageView3.setBackground(f03);
        jwb.j(imageView3, f03, null, M10, hvbVar);
        tx1Var.addView(imageView3, j0f.d(44, 44.0f, 51, 0.0f, 1.0f, 0.0f, 0.0f));
        imageView3.setContentDescription(ag6.M0(2131755003, null));
        x6f.a(imageView3);
        imageView3.setOnClickListener(new rw1(this, (byte) 5));
        imageView3.setVisibility(8);
        imageView3.setAlpha(0.0f);
        imageView3.setScaleX(0.6f);
        imageView3.setScaleY(0.6f);
        ImageView imageView4 = new ImageView(activity);
        this.j2 = imageView4;
        imageView4.setImageResource(R.drawable.iv_fullscreen);
        imageView4.setScaleType(scaleType);
        jwb.s(imageView4, i3, hvbVar, mode2);
        fg0 f04 = lvb.f0(I0(i4), 1, pl.M(16.0f));
        fwb M11 = jwb.M(i4);
        imageView4.setBackground(f04);
        jwb.j(imageView4, f04, null, M11, hvbVar);
        tx1Var.addView(imageView4, j0f.d(44, 44.0f, 53, 0.0f, 1.0f, 0.0f, 0.0f));
        imageView4.setContentDescription(ag6.M0(2131754018, null));
        x6f.a(imageView4);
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
        jwb.s(imageView5, lvb.Yl, hvbVar, mode);
        tx1Var.addView(imageView5, j0f.e(44, 44, 85));
        tx1 tx1Var3 = new tx1(this, activity, (byte) 2);
        this.p2 = tx1Var3;
        tx1Var3.setClipChildren(false);
        tx1Var3.setClipToPadding(false);
        tx1Var.addView(tx1Var3, j0f.e(100, 44, 85));
        a aVar = new a(this, activity, hvbVar);
        this.a1 = aVar;
        aVar.setSoundEffectsEnabled(false);
        tx1Var3.addView(aVar, j0f.e(44, 44, 85));
        aVar.setFocusable(true);
        aVar.setImportantForAccessibility(1);
        Drawable mutate = getResources().getDrawable(R.drawable.input_mic).mutate();
        this.B4 = mutate;
        jwb.x(this, mutate, i3, hvbVar, mode2);
        Drawable mutate2 = getResources().getDrawable(R.drawable.input_video).mutate();
        this.C4 = mutate2;
        jwb.x(this, mutate2, i3, hvbVar, mode2);
        by1 by1Var = new by1(this, activity);
        this.c1 = by1Var;
        by1Var.setImportantForAccessibility(2);
        int M12 = pl.M(10.0f);
        by1Var.setPadding(M12, M12, M12, M12);
        aVar.addView(by1Var, j0f.c(44.0f, 44));
        ImageView imageView6 = new ImageView(activity);
        this.Q0 = imageView6;
        imageView6.setVisibility(b);
        imageView6.setScaleType(ImageView.ScaleType.CENTER_INSIDE);
        cy1 cy1Var = new cy1();
        this.E2 = cy1Var;
        imageView6.setImageDrawable(cy1Var);
        imageView6.setContentDescription(ag6.M0(2131752562, "Cancel"));
        imageView6.setSoundEffectsEnabled(false);
        imageView6.setScaleX(0.1f);
        imageView6.setScaleY(0.1f);
        imageView6.setAlpha(0.0f);
        fg0 f05 = lvb.f0(I0(i4), 1, -1);
        fwb M13 = jwb.M(i4);
        imageView6.setBackground(f05);
        jwb.j(imageView6, f05, null, M13, hvbVar);
        tx1Var3.addView(imageView6, j0f.e(44, 44, 85));
        imageView6.setOnClickListener(new rw1(this, (byte) 11));
        dy1 dy1Var = new dy1(this, activity, c() ? R.drawable.input_schedule : R.drawable.send_plane_24, hvbVar);
        this.K0 = dy1Var;
        dy1Var.setVisibility(b);
        dy1Var.setContentDescription(ag6.M0(2131745312, null));
        byte b4 = 0;
        dy1Var.setSoundEffectsEnabled(false);
        dy1Var.setScaleX(0.1f);
        dy1Var.setScaleY(0.1f);
        dy1Var.setAlpha(0.0f);
        tx1Var3.addView(dy1Var, j0f.e(100, 44, 85));
        dy1Var.setOnClickListener(new rw1(this, (byte) 12));
        dy1Var.setOnLongClickListener(new kx1(this, b4));
        if (pl.C1()) {
            tx1Var3.setOnLongClickListener(new kx1(this, b4));
        }
        gba gbaVar = new gba(activity, hvbVar);
        this.J0 = gbaVar;
        gbaVar.setVisibility(b);
        gbaVar.setOnClickListener(new rw1(this, (byte) 17));
        tx1Var3.addView(gbaVar, j0f.e(44, 44, 85));
        d02 d02Var = new d02(activity);
        gta gtaVar = (gta) d02Var.c;
        this.G0 = d02Var;
        gtaVar.setTextSize(16);
        d02Var.invalidate();
        d02Var.setVisibility(b);
        d02Var.setSoundEffectsEnabled(false);
        d02Var.setScaleX(0.1f);
        d02Var.setScaleY(0.1f);
        d02Var.setAlpha(0.0f);
        d02Var.setPadding(pl.M(14.0f), 0, pl.M(14.0f), 0);
        gtaVar.setGravity(21);
        d02Var.invalidate();
        gtaVar.setTextColor(I0(i3));
        d02Var.invalidate();
        tx1Var3.addView(d02Var, j0f.e(74, 44, 85));
        d02Var.setOnClickListener(new rw1(this, (byte) 20));
        d02Var.setOnLongClickListener(new kx1(this, b2));
        SharedPreferences d1 = kh7.d1();
        this.m3 = d1.getInt("kbd_height", pl.M(200.0f));
        this.n3 = d1.getInt("kbd_height_land3", pl.M(200.0f));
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
        pm[] pmVarArr;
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
        if (charSequence != null && eVar != null && !nic.h(i).p() && nic.h(i).e() != j && (charSequence instanceof Spanned) && (pmVarArr = (pm[]) ((Spanned) charSequence).getSpans(0, charSequence.length(), pm.class)) != null) {
            int i5 = 0;
            while (i5 < pmVarArr.length) {
                pm pmVar = pmVarArr[i5];
                if (pmVar != null) {
                    TLRPC.Document document = pmVar.document;
                    if (document == null) {
                        i3 = i;
                        document = em.e(i3, pmVar.getDocumentId());
                    } else {
                        i3 = i;
                    }
                    long documentId = pmVarArr[i5].getDocumentId();
                    if (document == null) {
                        ArrayList t0 = sw6.d0(i3).t0(5);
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
                        ArrayList arrayList6 = sw6.d0(i3).t0[1];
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
                                        TLRPC.TL_messages_stickerSet n0 = sw6.d0(i3).n0(tL_inputStickerSetID, true);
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
                    if (document != null && (N0 = kh7.s1(i3).N0(-j)) != null && N0.emojiset != null && (a0 = sw6.d0(i3).a0(N0.emojiset)) != null) {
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
                    if (document == null || !e97.n3(document)) {
                        c41.b0(eVar).r(document, pl.U2(ag6.M0(2131743460, "UnlockPremiumEmojiHint")), ag6.M0(2131746709, "PremiumMore"), new ax1(eVar, (byte) 0)).j();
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
        return wub.B(i, 2.0f, 3.0f, i * i);
    }

    public static float T2(float f, float f2, float f3, float f4, float f5, float f6) {
        return wub.A(f6, 0.2f, 0.9f, Utilities.i((((float) Math.hypot(f3 - f, f4 - f2)) / Math.max(1.0f, Math.abs(f5))) * 1.1f, 0.6f, 0.26f));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public e97 getThreadMessage() {
        bw1 bw1Var = this.E3;
        if (bw1Var != null) {
            return bw1Var.m4;
        }
        return null;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public int getThreadMessageId() {
        e97 e97Var;
        bw1 bw1Var = this.E3;
        if (bw1Var == null || (e97Var = bw1Var.m4) == null) {
            return 0;
        }
        return e97Var.f1();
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
        Collections.sort(arrayList, sw6.g2);
        SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder(pr4.a(charSequence, false));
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
                            yfc yfcVar = new yfc("" + ((TLRPC.TL_inputMessageEntityMentionName) messageEntity).user_id.user_id, 3, null);
                            int i2 = messageEntity.offset;
                            spannableStringBuilder.setSpan(yfcVar, i2, messageEntity.length + i2, 33);
                        } else if (messageEntity instanceof TLRPC.TL_messageEntityMentionName) {
                            if (messageEntity.offset + messageEntity.length < spannableStringBuilder.length() && spannableStringBuilder.charAt(messageEntity.offset + messageEntity.length) == ' ') {
                                messageEntity.length++;
                            }
                            yfc yfcVar2 = new yfc("" + ((TLRPC.TL_messageEntityMentionName) messageEntity).user_id, 3, null);
                            int i3 = messageEntity.offset;
                            spannableStringBuilder.setSpan(yfcVar2, i3, messageEntity.length + i3, 33);
                        } else if (messageEntity instanceof TLRPC.TL_messageEntityCode) {
                            cub cubVar = new cub();
                            cubVar.a |= 4;
                            dub dubVar = new dub(cubVar, 0);
                            int i4 = messageEntity.offset;
                            sw6.f(dubVar, i4, messageEntity.length + i4, spannableStringBuilder, true);
                        } else if (!(messageEntity instanceof TLRPC.TL_messageEntityPre)) {
                            if (messageEntity instanceof TLRPC.TL_messageEntityBold) {
                                cub cubVar2 = new cub();
                                cubVar2.a |= 1;
                                dub dubVar2 = new dub(cubVar2, 0);
                                int i5 = messageEntity.offset;
                                sw6.f(dubVar2, i5, messageEntity.length + i5, spannableStringBuilder, true);
                            } else if (messageEntity instanceof TLRPC.TL_messageEntityItalic) {
                                cub cubVar3 = new cub();
                                cubVar3.a |= 2;
                                dub dubVar3 = new dub(cubVar3, 0);
                                int i6 = messageEntity.offset;
                                sw6.f(dubVar3, i6, messageEntity.length + i6, spannableStringBuilder, true);
                            } else if (messageEntity instanceof TLRPC.TL_messageEntityStrike) {
                                cub cubVar4 = new cub();
                                cubVar4.a |= 8;
                                dub dubVar4 = new dub(cubVar4, 0);
                                int i7 = messageEntity.offset;
                                sw6.f(dubVar4, i7, messageEntity.length + i7, spannableStringBuilder, true);
                            } else if (messageEntity instanceof TLRPC.TL_messageEntityUnderline) {
                                cub cubVar5 = new cub();
                                cubVar5.a |= 16;
                                dub dubVar5 = new dub(cubVar5, 0);
                                int i8 = messageEntity.offset;
                                sw6.f(dubVar5, i8, messageEntity.length + i8, spannableStringBuilder, true);
                            } else if (messageEntity instanceof TLRPC.TL_messageEntityTextUrl) {
                                xfc xfcVar = new xfc(messageEntity.url, null);
                                int i9 = messageEntity.offset;
                                spannableStringBuilder.setSpan(xfcVar, i9, messageEntity.length + i9, 33);
                            } else if (messageEntity instanceof TLRPC.TL_messageEntityFormattedDate) {
                                cub cubVar6 = new cub();
                                cubVar6.a |= 128;
                                int i10 = messageEntity.offset;
                                cubVar6.b = i10;
                                cubVar6.c = i10 + messageEntity.length;
                                cubVar6.d = messageEntity;
                                int i11 = messageEntity.offset;
                                pr4 pr4Var = new pr4(spannableStringBuilder.subSequence(i11, messageEntity.length + i11).toString(), cubVar6, (TLRPC.TL_messageEntityFormattedDate) messageEntity);
                                int i12 = messageEntity.offset;
                                spannableStringBuilder.setSpan(pr4Var, i12, messageEntity.length + i12, 33);
                            } else if (messageEntity instanceof TLRPC.TL_messageEntitySpoiler) {
                                cub cubVar7 = new cub();
                                cubVar7.a |= 256;
                                dub dubVar6 = new dub(cubVar7, 0);
                                int i13 = messageEntity.offset;
                                sw6.f(dubVar6, i13, messageEntity.length + i13, spannableStringBuilder, true);
                            } else if (messageEntity instanceof TLRPC.TL_messageEntityCustomEmoji) {
                                TLRPC.TL_messageEntityCustomEmoji tL_messageEntityCustomEmoji = (TLRPC.TL_messageEntityCustomEmoji) messageEntity;
                                pm pmVar = tL_messageEntityCustomEmoji.document != null ? new pm(tL_messageEntityCustomEmoji.document, fontMetricsInt) : new pm(tL_messageEntityCustomEmoji.document_id, fontMetricsInt);
                                int i14 = messageEntity.offset;
                                spannableStringBuilder.setSpan(pmVar, i14, messageEntity.length + i14, 33);
                            }
                        }
                    }
                } catch (Exception e) {
                    ef4.g(e, true);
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
                        k89.e(spannableStringBuilder, i18, i21, z4);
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
                k89.e(spannableStringBuilder, i18, spannableStringBuilder.length(), z4);
            }
        } else {
            z = true;
        }
        CharSequence m = ux3.m(new SpannableStringBuilder(spannableStringBuilder), fontMetricsInt, false, null, 0);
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
                ef4.g(e2, z);
            }
        }
        return m;
    }

    private void setHintGlass(ok5 ok5Var) {
        bw1 bw1Var = this.E3;
        if (bw1Var != null) {
            ok5Var.l(bw1Var.L);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void setSlowModeButtonVisible(boolean z) {
        int i;
        int i2 = z ? 0 : 8;
        d02 d02Var = this.G0;
        d02Var.setVisibility(i2);
        if (z) {
            i = pl.M(d02Var.b ? 26.0f : 16.0f);
        } else {
            i = 0;
        }
        vy1 vy1Var = this.F0;
        if (vy1Var == null || vy1Var.getPaddingRight() == i) {
            return;
        }
        this.F0.setPadding(0, pl.M(9.0f), i, pl.M(10.0f));
    }

    @Override // sa4
    public final void A(int i, float f, float f2, ta4 ta4Var) {
        tx1 tx1Var;
        float f3 = 0.0f;
        if (i == 0) {
            uvc uvcVar = this.S1;
            if (uvcVar != null) {
                uvcVar.setVisibleHeight(f);
            }
            if (this.D2 != null) {
                if (this.J1 && this.a6 && (tx1Var = this.f1) != null && tx1Var.getVisibility() == 0) {
                    f3 = -Math.max(0.0f, f - pl.M(44.0f));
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
                gba gbaVar = this.J0;
                gbaVar.setAlpha(f);
                gbaVar.setScaleX(pl.T1(0.5f, 1.0f, f));
                gbaVar.setScaleY(pl.T1(0.5f, 1.0f, f));
                gbaVar.setVisibility(f <= 0.0f ? 4 : 0);
            } else if (i == 3) {
                float T1 = pl.T1(1.0f, 0.79f, f);
                tx1 tx1Var2 = this.p2;
                tx1Var2.setScaleX(T1);
                tx1Var2.setScaleY(pl.T1(1.0f, 0.79f, f));
                float T12 = pl.T1(0.79f, 1.0f, f);
                ImageView imageView = this.q2;
                imageView.setScaleX(T12);
                imageView.setScaleY(pl.T1(0.79f, 1.0f, f));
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

    public final hz1 A0(e97 e97Var, boolean z) {
        hz1 hz1Var = new hz1(e97Var.K1, e97Var.k, true, true);
        if (z) {
            vy1 vy1Var = this.F0;
            CharSequence[] charSequenceArr = {vy1Var == null ? "" : vy1Var.getTextToUse()};
            ArrayList Y = sw6.d0(this.R).Y(charSequenceArr, true, true);
            SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder(charSequenceArr[0].toString());
            e97.b(spannableStringBuilder, Y, true, true, false, true, 0);
            hz1Var.z = e97.C5(ux3.m(spannableStringBuilder, lvb.o2.getFontMetricsInt(), false, null, 0), Y, lvb.o2.getFontMetricsInt(), false);
        }
        return hz1Var;
    }

    public final void A1() {
        oc9 oc9Var = this.i1;
        if (oc9Var != null) {
            oc9Var.setPlaying(false);
        }
        if (this.T3 != null) {
            this.O3.F1(2, 0, this.P ? Integer.MAX_VALUE : 0, this.p7, 0L, true);
            this.p7 = 0L;
            this.K0.setEffect(0L);
        } else {
            e97 e97Var = MediaController.z().v0;
            if (e97Var != null && e97Var == this.S3) {
                MediaController.z().m(true, true, false, false);
            }
        }
        if (this.R3 != null) {
            if (e21.a) {
                io9.r(this.R3, new StringBuilder("delete file "));
            }
            new File(this.R3).delete();
        }
        MediaController.z().j(true);
        sw6 d0 = sw6.d0(this.R);
        long j = this.F3;
        bw1 bw1Var = this.E3;
        d0.E1(j, (bw1Var == null || !bw1Var.x4) ? 0L : bw1Var.c(), null);
        MediaController.z().F0(0, 0, false, false);
        this.X1 = 0L;
        O0(false);
        Q(true);
    }

    public final void A2(TLRPC.Chat chat, TLRPC.UserFull userFull) {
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
            v2();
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
        boolean z3 = this.k1 && this.A0 && !this.U7 && cre.a(getContext());
        this.l1 = z3;
        this.b1 = this.n1 && !z3;
        m0();
        if (this.k1 && !this.m1) {
            this.m1 = true;
            DictationAsr.j(this.q1);
            if (!rp3.h()) {
                rp3.k();
            }
        }
        float f = this.b1 ? 0.5f : 1.0f;
        a aVar = this.a1;
        aVar.setAlpha(f);
        aVar.invalidate();
        PorterDuffColorFilter porterDuffColorFilter = new PorterDuffColorFilter(this.b1 ? I0(lvb.Nl) : -1, PorterDuff.Mode.SRC_IN);
        by1 by1Var = this.c1;
        by1Var.setColorFilter(porterDuffColorFilter);
        by1Var.invalidate();
        w2(false);
        boolean z4 = this.d1;
        if (!this.y0 && z4) {
            z4 = false;
        }
        if (this.l1 && this.o1) {
            z4 = kh7.e1().getBoolean("currentModeVideo", false);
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
        b02 b02Var = this.a2;
        if (b02Var != null) {
            b02Var.d(k0());
        }
        by1Var.invalidate();
    }

    public final boolean B() {
        uz1 C = C();
        return (TextUtils.equals(C.a, this.R2.a) && sw6.M(this.R2.b, C.b)) ? false : true;
    }

    public final void B0() {
        if (this.A6 != null || this.F0 == null) {
            return;
        }
        tp3 tp3Var = new tp3(this.F0);
        this.A6 = tp3Var;
        tp3Var.C = true;
        tp3Var.D = true;
        tp3Var.F = 0.0f;
        tp3Var.E = pl.M(5.0f);
        ob2 F0 = F0();
        if (F0 != null) {
            if (this.M6 == null) {
                this.M6 = new hp3();
            }
            if (F0.n == null) {
                F0.n = new g11((Object) this, (Object) F0, (byte) 20);
            }
        }
        int max = Math.max(this.F0.getWidth(), pl.q.x);
        tp3 tp3Var2 = this.A6;
        int M = pl.M(160.0f);
        tp3Var2.getClass();
        s2b s2bVar = tp3Var2.c;
        if (max <= 0 || M <= 0) {
            return;
        }
        int M2 = (pl.M(4.0f) + max) * M;
        int[] iArr = tp3Var2.G;
        if (iArr == null || iArr.length < M2) {
            try {
                tp3Var2.G = new int[M2];
            } catch (Throwable unused) {
            }
        }
        try {
            Bitmap createBitmap = Bitmap.createBitmap(pl.M(24.0f), pl.M(12.0f), Bitmap.Config.ARGB_8888);
            Canvas canvas = new Canvas(createBitmap);
            canvas.drawColor(-16777216);
            int i = tp3Var2.w;
            int i2 = tp3Var2.x;
            tp3Var2.w = 0;
            tp3Var2.x = createBitmap.getHeight();
            int f = tp3Var2.f(64, createBitmap, true);
            for (int i3 = 0; i3 < f; i3++) {
                float[] fArr = tp3Var2.i;
                int i4 = i3 * 3;
                s2bVar.h(fArr[i4], fArr[i4 + 1], 1.0f, -1.0f, 0.05f, 0.0f);
            }
            s2bVar.b(canvas, 1.0f);
            s2bVar.a();
            tp3Var2.k = 0;
            tp3Var2.w = i;
            tp3Var2.x = i2;
            createBitmap.recycle();
        } catch (Throwable unused2) {
        }
    }

    public final void B1(TL_iv.RichMessage richMessage) {
        bw1 bw1Var = this.E3;
        if (bw1Var != null) {
            sw6.d0(this.R).U1(bw1Var.a(), bw1Var.N5(bw1Var.F5), "", null, null, null, null, 0L, false, false, richMessage);
        }
        setRichDraftPreview(richMessage);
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
    public void B2(int i, boolean z) {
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
        M2(i);
        Runnable runnable = this.g0;
        if (runnable != null) {
            pl.r(runnable);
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
                sw6 d0 = sw6.d0(this.R);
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
                ef4.f(e);
            }
            pl.f2(this.D3);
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
            this.Z0.setTranslationX(pl.M(20.0f));
            this.Z0.setAlpha(0.0f);
            byte b = this.n7;
            SlideTextView slideTextView2 = this.Z1;
            if (b != 3) {
                slideTextView2.setTranslationX(pl.M(20.0f));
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
            X0();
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
            cq0 cq0Var = this.m0;
            if (cq0Var != null) {
                animatorSet3.playTogether(ObjectAnimator.ofFloat(cq0Var, (Property<cq0, Float>) property4, f4), ObjectAnimator.ofFloat(this.m0, (Property<cq0, Float>) property3, f4), ObjectAnimator.ofFloat(this.m0, (Property<cq0, Float>) property2, f4));
            }
            AnimatorSet animatorSet4 = new AnimatorSet();
            animatorSet4.playTogether(ObjectAnimator.ofFloat(this.F0, (Property<vy1, Float>) property2, k0() ? 1.0f : 0.0f), ObjectAnimator.ofFloat(this.f1, (Property<tx1, Float>) property2, 1.0f));
            if (!k0()) {
                animatorSet4.playTogether(ObjectAnimator.ofFloat(this.F0, this.R4, pl.M(20.0f)));
            }
            if (z7) {
                animatorSet4.playTogether(ObjectAnimator.ofFloat(this.i1, (Property<oc9, Float>) property2, 0.0f));
                animatorSet4.playTogether(ObjectAnimator.ofFloat(this.h1, (Property<x89, Float>) property2, 0.0f));
                animatorSet4.playTogether(ObjectAnimator.ofFloat(this.h1, (Property<x89, Float>) property3, 0.0f));
                animatorSet4.playTogether(ObjectAnimator.ofFloat(this.h1, (Property<x89, Float>) property4, 0.0f));
                animatorSet4.playTogether(ObjectAnimator.ofFloat(this.g1, (Property<ioc, Float>) property2, 0.0f));
            }
            if (this.y2 != null) {
                animatorSet4.playTogether(n(pl.M(30.0f)), ObjectAnimator.ofFloat(this.y2, (Property<ey1, Float>) property2, 0.0f));
            }
            zvb zvbVar = this.e2;
            if (zvbVar != null) {
                animatorSet4.playTogether(ObjectAnimator.ofFloat(zvbVar, this.Q4, pl.M(30.0f)), ObjectAnimator.ofFloat(this.e2, this.O4, 0.0f));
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
                    ef4.f(e2);
                }
            }
            pl.M3(this.D3);
            this.b4 = false;
            if (!this.l3) {
                this.n7 = i;
                return;
            }
            h02 h02Var3 = h02Var;
            this.S.b().P4(this.F3, getThreadMessageId());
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
                        oc9 oc9Var = this.i1;
                        if (oc9Var != null) {
                            oc9Var.setVisibility(8);
                        }
                        tx1 tx1Var = this.f1;
                        if (tx1Var != null) {
                            tx1Var.setAlpha(1.0f);
                            this.f1.setVisibility(0);
                        }
                        x89 x89Var = this.h1;
                        if (x89Var != null) {
                            x89Var.setProgress(0.0f);
                            this.h1.i();
                        }
                        f3 = 1.0f;
                    } else {
                        ioc iocVar = this.g1;
                        if (iocVar != null) {
                            iocVar.setVisibility(8);
                            X0();
                        }
                        tx1 tx1Var2 = this.f1;
                        if (tx1Var2 != null) {
                            tx1Var2.setVisibility(0);
                            f3 = 1.0f;
                            this.f1.setAlpha(1.0f);
                        } else {
                            f3 = 1.0f;
                        }
                        oc9 oc9Var2 = this.i1;
                        if (oc9Var2 != null) {
                            oc9Var2.setVisibility(0);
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
                    x89 x89Var2 = this.h1;
                    if (x89Var2 != null) {
                        x89Var2.setAlpha(0.0f);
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
                        FrameLayout.LayoutParams layoutParams2 = new FrameLayout.LayoutParams(viewGroup.getMeasuredWidth() - (this.O2 == null ? a10.d(44.0f, this.K0.l(), 0) : 0), pl.M(44.0f));
                        layoutParams2.gravity = 80;
                        layoutParams2.leftMargin = pl.M(7.0f);
                        layoutParams2.rightMargin = pl.M(7.0f);
                        this.b2.addView(this.f1, layoutParams2);
                        this.g1.setVisibility(8);
                    }
                    X0();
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
                        ObjectAnimator ofFloat5 = ObjectAnimator.ofFloat(this.Z0, (Property<f02, Float>) property, -pl.M(20.0f));
                        ObjectAnimator ofFloat6 = ObjectAnimator.ofFloat(this.Z1, (Property<SlideTextView, Float>) property2, 0.0f);
                        ObjectAnimator ofFloat7 = ObjectAnimator.ofFloat(this.h1, (Property<x89, Float>) property2, 1.0f);
                        ObjectAnimator ofFloat8 = ObjectAnimator.ofFloat(this.h1, (Property<x89, Float>) property4, 1.0f);
                        ObjectAnimator ofFloat9 = ObjectAnimator.ofFloat(this.h1, (Property<x89, Float>) property3, 1.0f);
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
                        x89 x89Var3 = this.h1;
                        if (x89Var3 != null) {
                            x89Var3.setAlpha(0.0f);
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
                        cq0 cq0Var2 = this.m0;
                        if (cq0Var2 != null) {
                            float[] fArr = new float[i8];
                            fArr[0] = 0.0f;
                            ObjectAnimator ofFloat13 = ObjectAnimator.ofFloat(cq0Var2, (Property<cq0, Float>) property2, fArr);
                            cq0 cq0Var3 = this.m0;
                            float[] fArr2 = new float[i8];
                            fArr2[0] = 0.0f;
                            ObjectAnimator ofFloat14 = ObjectAnimator.ofFloat(cq0Var3, (Property<cq0, Float>) property3, fArr2);
                            cq0 cq0Var4 = this.m0;
                            float[] fArr3 = new float[i8];
                            fArr3[0] = 0.0f;
                            ObjectAnimator ofFloat15 = ObjectAnimator.ofFloat(cq0Var4, (Property<cq0, Float>) property4, fArr3);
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
                            animatorSet7.playTogether(ObjectAnimator.ofFloat(this.g1, (Property<ioc, Float>) property2, 1.0f));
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
                        this.i3.addListener(new j8(this, viewGroup, layoutParams, (byte) 3));
                    } else {
                        g0();
                        this.j4.set(this.C2, Float.valueOf(1.0f));
                        this.C2.setTransformToSeekbar(1.0f);
                        if (!this.d1) {
                            float f5 = this.d5;
                            if (f5 != 0.0f && this.i1 != null) {
                                float interpolation = j63.j.getInterpolation(Math.max(0.0f, ((f5 - 0.38f) - 0.25f) / 0.37f));
                                oc9 oc9Var3 = this.i1;
                                if (this.J1) {
                                    interpolation = 1.0f;
                                }
                                oc9Var3.setAlpha(interpolation);
                                this.i1.invalidate();
                            }
                        }
                        this.a2.setScaleY(0.0f);
                        this.a2.setScaleX(0.0f);
                        this.Z0.setAlpha(0.0f);
                        this.Z0.setTranslationX(-pl.M(20.0f));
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
                        cq0 cq0Var5 = this.m0;
                        if (cq0Var5 != null) {
                            cq0Var5.setAlpha(0.0f);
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
                    by1 by1Var4 = this.c1;
                    if (by1Var4 != null) {
                        by1Var4.setVisibility(0);
                    }
                    this.Z2 = true;
                    X0();
                    ValueAnimator e0 = e0();
                    if (e0 != null) {
                        pl.f3(new hx1(this, (byte) 20), 80L);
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
                    cq0 cq0Var6 = this.m0;
                    if (cq0Var6 != null) {
                        float[] fArr5 = new float[i9];
                        fArr5[c3] = 1.0f;
                        ObjectAnimator ofFloat17 = ObjectAnimator.ofFloat(cq0Var6, (Property<cq0, Float>) property4, fArr5);
                        cq0 cq0Var7 = this.m0;
                        float[] fArr6 = new float[i9];
                        fArr6[c3] = 1.0f;
                        ObjectAnimator ofFloat18 = ObjectAnimator.ofFloat(cq0Var7, (Property<cq0, Float>) property3, fArr6);
                        cq0 cq0Var8 = this.m0;
                        float[] fArr7 = new float[i9];
                        fArr7[c3] = 1.0f;
                        ObjectAnimator ofFloat19 = ObjectAnimator.ofFloat(cq0Var8, (Property<cq0, Float>) property2, fArr7);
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
                        fArr10[c3] = -pl.M(20.0f);
                        ObjectAnimator ofFloat22 = ObjectAnimator.ofFloat(f02Var4, (Property<f02, Float>) property, fArr10);
                        SlideTextView slideTextView6 = this.Z1;
                        float[] fArr11 = new float[i9];
                        fArr11[c3] = 0.0f;
                        ObjectAnimator ofFloat23 = ObjectAnimator.ofFloat(slideTextView6, (Property<SlideTextView, Float>) property2, fArr11);
                        SlideTextView slideTextView7 = this.Z1;
                        float[] fArr12 = new float[1];
                        fArr12[c3] = -pl.M(20.0f);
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
                            w1();
                            z5 = false;
                            animatorSet10.playTogether(ObjectAnimator.ofFloat(this.e2, this.O4, (L2() || this.Y6) ? 0.0f : 1.0f), ObjectAnimator.ofFloat(this.e2, this.Q4, 0.0f));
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
                            w1();
                            r38 = true;
                            animatorSet13.playTogether(ObjectAnimator.ofFloat(this.e2, this.Q4, 0.0f), ObjectAnimator.ofFloat(this.e2, this.O4, (L2() || this.Y6) ? 0.0f : 1.0f));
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
                        animatorSet15.playTogether(ofFloat32, ObjectAnimator.ofFloat(f02Var5, (Property<f02, Float>) property, f02Var5.getTranslationX() - pl.M(6.0f)), ObjectAnimator.ofFloat(this.Z0, (Property<f02, Float>) property3, 0.94f), ObjectAnimator.ofFloat(this.Z0, (Property<f02, Float>) property4, 0.94f));
                        animatorSet15.setDuration(140L);
                        animatorSet15.setInterpolator(j63.g);
                        this.i3.playTogether(animatorSet15);
                    }
                    this.H = 0.0f;
                    z2();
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
                    cq0 cq0Var9 = this.m0;
                    if (cq0Var9 != null) {
                        f2 = 1.0f;
                        animatorSet18.playTogether(ObjectAnimator.ofFloat(cq0Var9, (Property<cq0, Float>) property4, 1.0f), ObjectAnimator.ofFloat(this.m0, (Property<cq0, Float>) property3, 1.0f), ObjectAnimator.ofFloat(this.m0, (Property<cq0, Float>) property2, 1.0f));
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
                        w1();
                        i7 = 1;
                        r9 = 0;
                        animatorSet18.playTogether(ObjectAnimator.ofFloat(this.e2, this.O4, (L2() || this.Y6) ? 0.0f : 1.0f), ObjectAnimator.ofFloat(this.e2, this.Q4, 0.0f));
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
                    fArr26[r9] = pl.M(40.0f);
                    ObjectAnimator ofFloat37 = ObjectAnimator.ofFloat(f02Var7, (Property<f02, Float>) property, fArr26);
                    SlideTextView slideTextView8 = this.Z1;
                    float[] fArr27 = new float[i7];
                    fArr27[r9] = 0.0f;
                    ObjectAnimator ofFloat38 = ObjectAnimator.ofFloat(slideTextView8, (Property<SlideTextView, Float>) property2, fArr27);
                    SlideTextView slideTextView9 = this.Z1;
                    float[] fArr28 = new float[i7];
                    fArr28[r9] = pl.M(40.0f);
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
            cq0 cq0Var10 = this.m0;
            if (cq0Var10 != null) {
                AnimatorSet animatorSet21 = this.i3;
                float[] fArr30 = new float[i2];
                f = 1.0f;
                fArr30[c2] = 1.0f;
                ObjectAnimator ofFloat54 = ObjectAnimator.ofFloat(cq0Var10, (Property<cq0, Float>) property4, fArr30);
                cq0 cq0Var11 = this.m0;
                float[] fArr31 = new float[i2];
                fArr31[c2] = 1.0f;
                ObjectAnimator ofFloat55 = ObjectAnimator.ofFloat(cq0Var11, (Property<cq0, Float>) property3, fArr31);
                cq0 cq0Var12 = this.m0;
                float[] fArr32 = new float[i2];
                fArr32[c2] = 1.0f;
                ObjectAnimator ofFloat56 = ObjectAnimator.ofFloat(cq0Var12, (Property<cq0, Float>) property2, fArr32);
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
                w1();
                z3 = true;
                r7 = 0;
                this.i3.playTogether(ObjectAnimator.ofFloat(this.e2, this.Q4, 0.0f), ObjectAnimator.ofFloat(this.e2, this.O4, L2() ? 0.0f : 1.0f));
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
            X0();
            this.i3.setDuration(150L);
            this.i3.addListener(new j(this, i));
            this.i3.start();
            f02Var = this.Z0;
            if (f02Var != null) {
            }
        }
        this.O3.c();
        F2(true);
        this.n7 = i;
        s0();
        if (this.l1) {
            x2(this.m7);
        }
    }

    public final uz1 C() {
        vy1 vy1Var = this.F0;
        CharSequence[] charSequenceArr = {pl.o1(vy1Var == null ? "" : vy1Var.getTextToUse())};
        ArrayList Y = sw6.d0(this.R).Y(charSequenceArr, true, true);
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

    public final dp3 C0() {
        dp3 dp3Var = this.j1;
        if (dp3Var != null) {
            return dp3Var;
        }
        dp3 dp3Var2 = new dp3(getContext(), new d(this));
        this.j1 = dp3Var2;
        return dp3Var2;
    }

    public final void C1(SpannableStringBuilder spannableStringBuilder, boolean z, int i, int i2) {
        if (this.F0 == null) {
            return;
        }
        SpannableStringBuilder spannableStringBuilder2 = new SpannableStringBuilder(spannableStringBuilder);
        ux3.m(spannableStringBuilder2, this.F0.getPaint().getFontMetricsInt(), false, null, 0);
        pm[] pmVarArr = (pm[]) spannableStringBuilder2.getSpans(0, spannableStringBuilder2.length(), pm.class);
        if (pmVarArr != null) {
            for (pm pmVar : pmVarArr) {
                pmVar.applyFontMetrics(this.F0.getPaint().getFontMetricsInt(), em.f());
            }
        }
        k89.c(spannableStringBuilder2);
        U();
        setFieldText(spannableStringBuilder2);
        E1(z, i, i2, 0L, true);
    }

    public final void C2() {
        int I0 = I0(lvb.ag);
        int I02 = I0(lvb.Je);
        int I03 = I0(lvb.Vf);
        x89 x89Var = this.h1;
        if (x89Var != null) {
            x89Var.h(I0, "Cup Red");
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
        dn0 dn0Var = this.M7;
        ta4 ta4Var = this.L7;
        if (z) {
            f = ta4Var.h ? ta4Var.g : ta4Var.f;
            f2 = dn0Var.f ? 1.0f : 0.0f;
        } else {
            f = ta4Var.f;
            f2 = dn0Var.e;
        }
        return ((this.v2 != null ? r2.getMeasuredHeight() : 0) * f2) + f;
    }

    public final lvc D0() {
        lvc lvcVar = this.r1;
        if (lvcVar != null) {
            return lvcVar;
        }
        lvc lvcVar2 = new lvc(getContext(), new c(this));
        this.r1 = lvcVar2;
        return lvcVar2;
    }

    /* JADX WARN: Code restructure failed: missing block: B:35:0x006e, code lost:
    
        if (r7 == false) goto L37;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public boolean D1() {
        mc b;
        dp3 dp3Var = this.j1;
        byte b2 = 0;
        if (dp3Var != null && dp3Var.r == 4) {
            return false;
        }
        boolean z = this.D6;
        bw1 bw1Var = this.E3;
        if (!z) {
            if (this.C6) {
                return true;
            }
            if (this.F0 != null && this.O2 == null && !this.s2 && !c() && ((bw1Var == null || !bw1Var.y()) && (b = nc.b(this.R, l())) != null)) {
                Editable text = this.F0.getText();
                String obj = text == null ? "" : text.toString();
                if (!TextUtils.isEmpty(obj.trim()) && !obj.trim().startsWith("/")) {
                    String str = this.Q6;
                    if (str != null) {
                        boolean equals = str.equals(obj);
                        this.Q6 = null;
                    }
                    o2();
                    this.C6 = true;
                    lc lcVar = this.z6;
                    if (lcVar != null) {
                        if (!lcVar.d) {
                            lcVar.d = true;
                            lcVar.d();
                        }
                        this.z6.e(true);
                    }
                    SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder(text);
                    int i = this.R;
                    byte b3 = 8;
                    gg2 gg2Var = new gg2(this, obj, b3);
                    TLRPC.TL_textWithEntities tL_textWithEntities = new TLRPC.TL_textWithEntities();
                    CharSequence[] charSequenceArr = {spannableStringBuilder};
                    tL_textWithEntities.entities = sw6.d0(i).Y(charSequenceArr, true, true);
                    CharSequence charSequence = charSequenceArr[0];
                    tL_textWithEntities.text = charSequence != null ? charSequence.toString() : "";
                    TLRPC.TL_messages_composeMessageWithAI tL_messages_composeMessageWithAI = new TLRPC.TL_messages_composeMessageWithAI();
                    tL_messages_composeMessageWithAI.text = tL_textWithEntities;
                    tL_messages_composeMessageWithAI.proofread = b.a;
                    tL_messages_composeMessageWithAI.emojify = b.b;
                    tL_messages_composeMessageWithAI.translate_to_lang = b.c;
                    TL_aicompose.InputAiComposeTone inputAiComposeTone = b.d;
                    if (!(inputAiComposeTone instanceof TL_aicompose.inputAiComposeToneSingleUse)) {
                        inputAiComposeTone = nc.d(inputAiComposeTone);
                    }
                    tL_messages_composeMessageWithAI.tone = inputAiComposeTone;
                    this.B6 = ConnectionsManager.getInstance(i).sendRequestTyped(tL_messages_composeMessageWithAI, new qc(b2), new c(gg2Var, b3));
                    return true;
                }
            }
        }
        boolean z2 = this.s2;
        hvb hvbVar = this.K4;
        if (z2 && !nic.h(this.R).p()) {
            nn9.r0(hvbVar, getContext(), new hx1(this, (byte) 15), new hx1(this, (byte) 16));
            return true;
        }
        if (!c()) {
            return E1(true, 0, 0, 0L, true);
        }
        rj.I(this.D3, bw1Var.a(), new gy1(this, (byte) 3), hvbVar);
        return true;
    }

    public final void D2() {
        nq9 nq9Var = this.r2;
        if (nq9Var != null) {
            boolean z = this.s2;
            boolean z2 = this.t2 != null && this.O2 == null;
            this.s2 = z2;
            dy1 dy1Var = this.K0;
            ImageView imageView = this.S0;
            vx1 vx1Var = this.R0;
            if (z2) {
                nq9Var.setResourcesProvider(this.K4);
                this.r2.set(this.t2);
                this.r2.setVisibility(0);
                vy1 vy1Var = this.F0;
                if (vy1Var != null) {
                    vy1Var.setVisibility(8);
                }
                vx1Var.setVisibility(8);
                imageView.setVisibility(0);
                dy1Var.setLocked(!nic.h(this.R).p());
            } else {
                nq9Var.setVisibility(8);
                vy1 vy1Var2 = this.F0;
                if (vy1Var2 != null) {
                    vy1Var2.setVisibility(0);
                }
                vx1Var.setVisibility(0);
                imageView.setVisibility(8);
                dy1Var.setLocked(false);
            }
            u2();
            if (z != this.s2) {
                Q(true);
            }
        }
    }

    public final boolean E() {
        vy1 vy1Var;
        Editable text;
        bw1 bw1Var = this.E3;
        if (bw1Var == null || bw1Var.y() || this.l6) {
            return false;
        }
        dp3 dp3Var = this.j1;
        if (dp3Var == null || !dp3Var.q()) {
            return this.s2 ? this.t2 != null : (this.Q3 != null || (vy1Var = this.F0) == null || (text = vy1Var.getText()) == null || TextUtils.isEmpty(text.toString().trim())) ? false : true;
        }
        return false;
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
    /* JADX WARN: Type inference failed for: r3v9, types: [e97, org.telegram.tgnet.TLRPC$WebPage] */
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
        boolean y = uh3.y(this.F3);
        ImageView imageView = this.x2;
        if (y) {
            TLRPC.Chat M0 = kh7.s1(this.S.a).M0(Long.valueOf(-this.F3));
            this.V2 = kh7.s1(this.R).Z3.getBoolean("silent_" + this.F3, false);
            z2 = ne2.T(M0) && (M0.creator || ((tL_chatAdminRights = M0.admin_rights) != null && tL_chatAdminRights.post_messages)) && !M0.megagroup;
            this.W2 = z2;
            if (imageView != null) {
                b63 b63Var = this.f0;
                if (b63Var == null) {
                    b63Var = new b63(getContext(), R.drawable.input_notify_on, lvb.Nl);
                    this.f0 = b63Var;
                }
                b63Var.a(this.V2, false);
                imageView.setImageDrawable(this.f0);
            } else {
                z2 = false;
            }
            zvb zvbVar = this.e2;
            if (zvbVar != null) {
                x2(zvbVar.getVisibility() == 0 ? 1 : 0);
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
                this.y2.setPivotX(pl.M(24.0f));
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

    public final ob2 F0() {
        for (ViewParent parent = getParent(); parent != null; parent = parent.getParent()) {
            if (parent instanceof ob2) {
                return (ob2) parent;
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
        oz1 oz1Var = this.V0;
        if (oz1Var != null) {
            oz1Var.H(true, z, z2, true);
        }
        N1(false, !this.Y2);
    }

    public void F2(boolean z) {
        G2(false, z);
    }

    public final void G() {
        if (this.T2 && this.d1) {
            this.O3.F1(5, 0, this.P ? Integer.MAX_VALUE : 0, this.p7, 0L, true);
            this.p7 = 0L;
            this.K0.setEffect(0L);
        } else {
            this.O3.z0(0);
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
        ok5 ok5Var = this.M;
        if (ok5Var == null) {
            return;
        }
        ok5Var.u(ux3.o(pl.U2(ag6.a0(null, null, 2131743358, bjc.k(this.E3.h(), true))), this.M.getTextPaint().getFontMetricsInt(), 20, new ow1(this, (byte) 10)));
        ok5 ok5Var2 = this.M;
        ok5Var2.h = ok5.a(ok5Var2.getText(), this.M.getTextPaint());
    }

    public final void G2(boolean z, boolean z2) {
        TLRPC.Chat chat;
        TLRPC.Peer peer;
        float f;
        float f2;
        float f3;
        vy1 vy1Var;
        wea weaVar;
        wea weaVar2;
        AnimatorSet animatorSet;
        tx1 tx1Var;
        if (this.O3 != null) {
            c0();
            if (this.U7) {
                peer = this.O3.k();
                chat = null;
            } else {
                TLRPC.Chat M0 = kh7.s1(this.R).M0(Long.valueOf(-this.F3));
                TLRPC.ChatFull N0 = kh7.s1(this.R).N0(-this.F3);
                TLRPC.Peer peer2 = N0 != null ? N0.default_send_as : null;
                chat = M0;
                peer = peer2;
            }
            if (peer == null && this.O3.x() != null && !this.O3.x().peers.isEmpty()) {
                peer = this.O3.x().peers.get(0).peer;
            }
            bw1 bw1Var = this.E3;
            boolean z3 = (z || peer == null || (this.O3.x() != null && this.O3.x().peers.size() <= 1) || S0() || W0() || (((animatorSet = this.i3) != null && animatorSet.isRunning() && !this.Y5) || (((tx1Var = this.f1) != null && tx1Var.getVisibility() == 0) || ((!this.U7 && ((ne2.V(chat) && !ne2.k(chat)) || ne2.p0(chat))) || (bw1Var != null && bw1Var.g4 == 9))))) ? false : true;
            if (z3) {
                i0();
            }
            if (peer != null) {
                long j = peer.channel_id;
                int i = this.R;
                if (j != 0) {
                    TLRPC.Chat M02 = kh7.s1(i).M0(Long.valueOf(peer.channel_id));
                    if (M02 != null && (weaVar2 = this.q0) != null) {
                        weaVar2.setAvatar(M02);
                        this.q0.setContentDescription(ag6.a0(null, null, 2131754771, M02.title));
                    }
                } else {
                    TLRPC.User X1 = kh7.s1(i).X1(Long.valueOf(peer.user_id));
                    if (X1 != null && (weaVar = this.q0) != null) {
                        weaVar.setAvatar(X1);
                        this.q0.setContentDescription(ag6.a0(null, null, 2131754771, ix2.m(0, X1.first_name, X1.last_name)));
                    }
                }
            }
            wea weaVar3 = this.q0;
            boolean z4 = weaVar3 != null && weaVar3.getVisibility() == 0;
            int M = pl.M(2.0f);
            float f4 = 1.0f;
            if (z3) {
                f = 0.0f;
            } else {
                f = 1.0f;
                f4 = 0.0f;
            }
            wea weaVar4 = this.q0;
            if (weaVar4 != null) {
                ViewGroup.MarginLayoutParams marginLayoutParams = (ViewGroup.MarginLayoutParams) weaVar4.getLayoutParams();
                wea weaVar5 = this.q0;
                if (z3) {
                    f3 = ((-weaVar5.getLayoutParams().width) - marginLayoutParams.leftMargin) - M;
                    f2 = 0.0f;
                } else {
                    f2 = ((-weaVar5.getLayoutParams().width) - marginLayoutParams.leftMargin) - M;
                    f3 = 0.0f;
                }
            } else {
                f2 = 0.0f;
                f3 = 0.0f;
            }
            if (z4 != z3) {
                wea weaVar6 = this.q0;
                ValueAnimator valueAnimator = weaVar6 == null ? null : (ValueAnimator) weaVar6.getTag();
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
                    wea weaVar7 = this.q0;
                    if (weaVar7 != null) {
                        weaVar7.setTranslationX(f3);
                    }
                    this.H = f3;
                    z2();
                    float f5 = f2;
                    float f6 = f4;
                    float f7 = f3;
                    duration.addUpdateListener(new im(this, f7, f5, f, f6, (byte) 2));
                    duration.addListener(new kz1(this, z3, f, f7, f6, f5));
                    duration.start();
                    wea weaVar8 = this.q0;
                    if (weaVar8 != null) {
                        weaVar8.setTag(duration);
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
                wea weaVar9 = this.q0;
                if (weaVar9 != null) {
                    weaVar9.setVisibility(z5 ? 0 : 8);
                    this.q0.setTranslationX(f9);
                }
                float f10 = z5 ? f9 : 0.0f;
                vx1Var.setTranslationX(f10);
                this.H = f10;
                z2();
                wea weaVar10 = this.q0;
                if (weaVar10 != null) {
                    weaVar10.setAlpha(f8);
                    this.q0.setTag(null);
                }
            }
        }
    }

    public final void H() {
        xx1 xx1Var;
        bw1 bw1Var;
        if (this.M != null || (xx1Var = this.z2) == null || xx1Var.getRight() == 0 || (bw1Var = this.E3) == null || !ok0.d(bw1Var.t8)) {
            return;
        }
        if (kh7.s1(this.R).a4.getBoolean(Calendar.getInstance().get(1) + "bdayhint_" + bw1Var.a(), true)) {
            kh7.s1(this.R).a4.edit().putBoolean(Calendar.getInstance().get(1) + "bdayhint_" + bw1Var.a(), false).apply();
            ok5 ok5Var = new ok5(getContext(), 3);
            this.M = ok5Var;
            ok5Var.r(13.0f);
            setHintGlass(this.M);
            this.M.q(true);
            G1();
            this.M.setPadding(pl.M(12.0f), 0, pl.M(12.0f), 0);
            this.M.p(1.0f, -((getWidth() - pl.M(12.0f)) - ((this.z2.getMeasuredWidth() / 2.0f) + (this.z2.getX() + (this.e2.getX() + this.n2.getX())))));
            addView(this.M, j0f.d(-1, 200.0f, 48, 0.0f, -192.0f, 0.0f, 0.0f));
            ok5 ok5Var2 = this.M;
            ok5Var2.r0 = new hx1(this, (byte) 24);
            ok5Var2.d = 8000L;
            ok5Var2.w();
        }
    }

    public final boolean H0(float[] fArr) {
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

    public final void H1(lm6 lm6Var, boolean z) {
        this.B7 = lm6Var;
        if (lm6Var.m() == 1 && ((TL_bots.BotInfo) lm6Var.n(0)).user_id == this.F3) {
            TL_bots.BotInfo botInfo = (TL_bots.BotInfo) lm6Var.n(0);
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
        bq0 bq0Var = this.o0;
        if (bq0Var != null) {
            bq0Var.E(lm6Var);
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
            x2(this.m7);
        }
        if (this.U7) {
            Y();
            boolean v = v();
            int i = this.R;
            if (v) {
                int[] iArr = kh7.s1(i).W3;
                b = (iArr == null || iArr.length <= 2) ? 400 : iArr[2];
            } else {
                b = hk5.b(i, (int) starsPrice, 1);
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
                        this.c0.setTextColor(I0(i2 < 0 ? lvb.p7 : lvb.y6));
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

    public final void I() {
        vy1 vy1Var = this.F0;
        boolean z = ((vy1Var != null && !TextUtils.isEmpty(vy1Var.getText())) || this.o3 || this.Z3 || T0()) ? false : true;
        if (z) {
            X();
        }
        cq0 cq0Var = this.m0;
        if (cq0Var != null) {
            boolean z2 = cq0Var.f;
            if (z2 != z) {
                cq0Var.f = z;
                cq0Var.requestLayout();
                cq0Var.invalidate();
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

    public final int I0(int i) {
        if (i == lvb.Uf) {
            i = lvb.Pe;
        }
        hvb hvbVar = this.K4;
        return hvbVar != null ? hvbVar.i(i) : lvb.w0(null, i, false);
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
    
        if (((java.lang.Integer) kea.B(r9.R).f.g(r9.F3, 0)).intValue() > 0) goto L15;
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
        pl.r(this.I0);
        this.I0 = null;
        TLRPC.ChatFull chatFull = this.S2;
        if (chatFull != null && chatFull.slowmode_seconds != 0 && chatFull.slowmode_next_send_date <= currentTime) {
            boolean z = ((Integer) kea.B(this.R).h.g(this.F3, 0)).intValue() > 0;
            if (!z) {
            }
            if (!ne2.N(kh7.s1(this.S.a).M0(Long.valueOf(this.S2.id))) && !ne2.i0(this.S2)) {
                i = this.S2.slowmode_seconds;
                this.H0 = z ? ConnectionsManager.DEFAULT_DATACENTER_ID : 2147483646;
                if (this.H0 != 0 || i <= 0) {
                    this.H0 = 0;
                } else {
                    String i0 = pl.i0(Math.max(1, i), false);
                    d02 d02Var = this.G0;
                    ((gta) d02Var.c).l(i0, false);
                    d02Var.invalidate();
                    zz1 zz1Var = this.O3;
                    if (zz1Var != null) {
                        zz1Var.a1(d02Var, ((gta) d02Var.c).getText(), false);
                    }
                    ow1 ow1Var = new ow1(this, (byte) 29);
                    this.I0 = ow1Var;
                    pl.f3(ow1Var, 100L);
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
                kh7.s1(this.S.a).e3(0, this.S2.id, true);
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
        return this.V7 == 3;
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
    public final void J1(e97 e97Var, boolean z, boolean z2) {
        TLRPC.TL_replyKeyboardMarkup tL_replyKeyboardMarkup;
        vy1 vy1Var;
        e97 e97Var2 = this.I3;
        if (e97Var2 != null && e97Var2 == this.b3 && e97Var2 != e97Var) {
            this.L3 = e97Var;
            return;
        }
        e97 e97Var3 = this.b3;
        if (e97Var3 != null) {
            if (e97Var3 == e97Var) {
                return;
            }
        } else if (e97Var == null) {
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
        this.b3 = e97Var;
        if (e97Var != null) {
            TLRPC.ReplyMarkup replyMarkup = e97Var.k.reply_markup;
            if (replyMarkup instanceof TLRPC.TL_replyKeyboardMarkup) {
                tL_replyKeyboardMarkup = (TLRPC.TL_replyKeyboardMarkup) replyMarkup;
                this.c3 = tL_replyKeyboardMarkup;
                lz1 lz1Var2 = this.w2;
                Point point = pl.q;
                lz1Var2.setPanelHeight(point.x <= point.y ? this.n3 : this.m3);
                if (this.c3 == null) {
                    SharedPreferences sharedPreferences = kh7.s1(this.R).a4;
                    if (this.b3 != this.I3 && e97Var != null) {
                        if (this.c3.single_use) {
                        }
                        if (!this.c3.is_persistent) {
                        }
                    }
                    boolean z3 = true;
                    boolean z4 = z ? z3 : false;
                    this.w2.setButtons(this.c3);
                    if (z4 && (((vy1Var = this.F0) == null || vy1Var.length() == 0) && !T0())) {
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
        lz1 lz1Var22 = this.w2;
        Point point2 = pl.q;
        lz1Var22.setPanelHeight(point2.x <= point2.y ? this.n3 : this.m3);
        if (this.c3 == null) {
        }
        r2(true);
    }

    public final void J2() {
        dy1 dy1Var = this.K0;
        if (dy1Var == null) {
            return;
        }
        boolean z = this.J1 && this.T1 && !this.u3 && !u1();
        ow1 ow1Var = this.b6;
        pl.r(ow1Var);
        if (z) {
            pl.f3(ow1Var, 250L);
        } else {
            dy1Var.setIconDimmed(false);
        }
    }

    public final void K() {
        bw1 bw1Var = this.E3;
        if (bw1Var == null) {
            return;
        }
        A2(bw1Var.e, bw1Var.t8);
    }

    public final boolean K0() {
        vy1 vy1Var = this.F0;
        return vy1Var != null && vy1Var.length() > 0;
    }

    public final void K1(e97 e97Var, String str, boolean z, boolean z2) {
        vy1 vy1Var;
        iea b;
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
                    zz1Var.a1(d02Var, ((gta) d02Var.c).getText(), true);
                    return;
                }
                return;
            }
            TLRPC.User X1 = (e97Var == null || !uh3.y(this.F3)) ? null : kh7.s1(this.S.a).X1(Long.valueOf(e97Var.k.from_id.user_id));
            if ((this.d3 != 1 || z2) && X1 != null && X1.bot && !str.contains("@")) {
                Locale locale = Locale.US;
                b = iea.b(wx6.o(str, "@", bjc.p(X1)), this.F3, this.I3, getThreadMessage(), null, false, null, null, null, true, 0, 0, null, false);
            } else {
                b = iea.b(str, this.F3, this.I3, getThreadMessage(), null, false, null, null, null, true, 0, 0, null, false);
            }
            bw1 bw1Var = this.E3;
            b.K = bw1Var != null ? bw1Var.X6() : null;
            b.O = this.p7;
            this.p7 = 0L;
            this.K0.setEffect(0L);
            t(b);
            kea.B(this.R).q0(b);
            return;
        }
        String obj = vy1Var.getText().toString();
        if (e97Var != null && uh3.y(this.F3)) {
            user = kh7.s1(this.S.a).X1(Long.valueOf(e97Var.k.from_id.user_id));
        }
        TLRPC.User user2 = user;
        if ((this.d3 != 1 || z2) && user2 != null && user2.bot && !str.contains("@")) {
            Locale locale2 = Locale.US;
            str2 = wx6.o(str, "@", bjc.p(user2)) + " " + obj.replaceFirst("^/[a-zA-Z@\\d_]{1,255}(\\s|$)", "");
        } else {
            StringBuilder l = a10.l(str, " ");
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
            zz1Var2.I0(this.F0.getText(), true, false);
        }
        if (this.o3 || this.U2 != -1) {
            return;
        }
        n1();
    }

    public final long K2(String str, Runnable runnable) {
        long j;
        no1 no1Var;
        RecordCircle recordCircle;
        if (!TextUtils.isEmpty(str)) {
            this.T6 = true;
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
                    no1Var = new no1(this, str, runnable, (byte) 9);
                    if (j <= 0 || runnable == null) {
                        pl.f3(no1Var, j);
                        return j;
                    }
                    no1Var.run();
                    return j;
                }
            }
            G();
            no1Var = new no1(this, str, runnable, (byte) 9);
            if (j <= 0) {
            }
            pl.f3(no1Var, j);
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
        hvb hvbVar;
        BlendMode blendMode;
        int i = Build.VERSION.SDK_INT;
        xx1 xx1Var = this.g2;
        vx1 vx1Var = this.R0;
        boolean z = false;
        if (i < 29 || ((hvbVar = this.K4) == null ? !lvb.I.o() : !hvbVar.b())) {
            if (this.s7) {
                this.s7 = false;
                S1(vx1Var, false, null);
                S1(xx1Var, false, null);
                S1(this.F0, false, null);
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
        this.q7.setAlpha(rt7.I2);
        this.q7.setColorFilter(new PorterDuffColorFilter(mo2.f(0.2f, -1, I0(lvb.Pe) | (-16777216)), PorterDuff.Mode.SRC_IN));
        this.r7.setAlpha(rt7.T1);
        this.s7 = true;
        S1(vx1Var, true, this.q7);
        S1(xx1Var, true, this.q7);
        vy1 vy1Var = this.F0;
        if (vy1Var != null && vy1Var.length() == 0) {
            z = true;
        }
        S1(vy1Var, z, this.r7);
    }

    public final void L0() {
        ok5 ok5Var = this.O;
        if (ok5Var != null) {
            ok5Var.f(true);
        }
        ok5 ok5Var2 = this.M;
        if (ok5Var2 != null) {
            ok5Var2.f(true);
        }
    }

    public final void L1(int i, long j) {
        boolean z;
        this.F3 = j;
        pl.e3(new hx1(this, (byte) 1));
        if (this.R != i) {
            this.z4.e();
            rt7 f = rt7.f(this.R);
            int i2 = rt7.n2;
            f.n(this, i2);
            rt7 f2 = rt7.f(this.R);
            int i3 = rt7.q2;
            f2.n(this, i3);
            rt7 f3 = rt7.f(this.R);
            int i4 = rt7.r2;
            f3.n(this, i4);
            rt7 f4 = rt7.f(this.R);
            int i5 = rt7.o2;
            f4.n(this, i5);
            rt7 f5 = rt7.f(this.R);
            int i6 = rt7.Z5;
            f5.n(this, i6);
            rt7 f6 = rt7.f(this.R);
            int i7 = rt7.p2;
            f6.n(this, i7);
            rt7 f7 = rt7.f(this.R);
            int i8 = rt7.m2;
            f7.n(this, i8);
            rt7 f8 = rt7.f(this.R);
            int i9 = rt7.s;
            f8.n(this, i9);
            rt7 f9 = rt7.f(this.R);
            int i10 = rt7.t2;
            f9.n(this, i10);
            rt7 f10 = rt7.f(this.R);
            int i11 = rt7.v2;
            f10.n(this, i11);
            rt7 f11 = rt7.f(this.R);
            int i12 = rt7.g2;
            f11.n(this, i12);
            rt7 f12 = rt7.f(this.R);
            int i13 = rt7.B0;
            f12.n(this, i13);
            rt7 f13 = rt7.f(this.R);
            int i14 = rt7.K;
            f13.n(this, i14);
            rt7 f14 = rt7.f(this.R);
            int i15 = rt7.p1;
            f14.n(this, i15);
            rt7 f15 = rt7.f(this.R);
            int i16 = rt7.u2;
            f15.n(this, i16);
            rt7 f16 = rt7.f(this.R);
            int i17 = rt7.U2;
            f16.n(this, i17);
            rt7 f17 = rt7.f(this.R);
            int i18 = rt7.b3;
            f17.n(this, i18);
            rt7 f18 = rt7.f(this.R);
            int i19 = rt7.k5;
            f18.n(this, i19);
            rt7 f19 = rt7.f(this.R);
            int i20 = rt7.T3;
            f19.n(this, i20);
            this.R = i;
            this.S = k5.a(i);
            rt7.f(this.R).b(this, i2);
            rt7.f(this.R).b(this, i3);
            rt7.f(this.R).b(this, i4);
            rt7.f(this.R).b(this, i5);
            rt7.f(this.R).b(this, i6);
            rt7.f(this.R).b(this, i7);
            rt7.f(this.R).b(this, i8);
            rt7.f(this.R).b(this, i9);
            rt7.f(this.R).b(this, i10);
            rt7.f(this.R).b(this, i11);
            rt7.f(this.R).b(this, i12);
            rt7.f(this.R).b(this, i13);
            rt7.f(this.R).b(this, i14);
            rt7.f(this.R).b(this, i15);
            rt7.f(this.R).b(this, i16);
            rt7.f(this.R).b(this, i17);
            rt7.f(this.R).b(this, i18);
            rt7.f(this.R).b(this, i19);
            rt7.f(this.R).b(this, i20);
            z = true;
        } else {
            z = true;
        }
        this.A0 = z;
        if (uh3.y(this.F3)) {
            this.A0 = ne2.q(kh7.s1(this.S.a).M0(Long.valueOf(-this.F3)));
        }
        E2(false);
        y2(false);
        P();
        K();
        w2(false);
        if (this.F0 != null) {
            bw1 bw1Var = this.E3;
            F2((bw1Var == null || !bw1Var.getFragmentBeginToShow()) ? false : z);
        }
    }

    public final boolean L2() {
        vy1 vy1Var;
        if (this.T6) {
            return true;
        }
        if (this.s1 && ((vy1Var = this.F0) == null || vy1Var.length() == 0)) {
            this.s1 = false;
        }
        return this.s1;
    }

    @Override // aua
    public final void M(int i, boolean z) {
        e97 e97Var;
        vy1 vy1Var;
        TLRPC.TL_replyKeyboardMarkup tL_replyKeyboardMarkup;
        boolean z2;
        int i2;
        int i3;
        zad zadVar;
        boolean z3 = false;
        if (this.G2 != 0) {
            this.A3 = i;
            this.B3 = z;
            this.o3 = i > 0;
            I();
            return;
        }
        if (i > pl.M(50.0f) && this.o3 && !pl.E) {
            if (z) {
                this.n3 = i;
                kh7.d1().edit().putInt("kbd_height_land3", this.n3).commit();
            } else {
                this.m3 = i;
                kh7.d1().edit().putInt("kbd_height", this.m3).commit();
            }
        }
        if (this.o3 && this.X0 && this.V0 == null) {
            this.X0 = false;
        }
        boolean T0 = T0();
        bua buaVar = this.b2;
        bw1 bw1Var = this.E3;
        if (T0) {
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
                zad zadVar2 = this.J7;
                if (zadVar2 != null && i4 > 0 && this.U2 == 1) {
                    ((cbd) zadVar2).h(i4);
                }
            }
            if (view != null) {
                FrameLayout.LayoutParams layoutParams = (FrameLayout.LayoutParams) view.getLayoutParams();
                if (!this.p4 && !this.o4 && (((i2 = layoutParams.width) != (i3 = pl.q.x) || layoutParams.height != i4) && ((zadVar = this.J7) == null || i2 != -1 || layoutParams.height != -1))) {
                    if (zadVar == null) {
                        layoutParams.width = i3;
                        layoutParams.height = i4;
                        view.setLayoutParams(layoutParams);
                    }
                    if (buaVar != null) {
                        int i6 = this.p3;
                        this.p3 = layoutParams.height;
                        buaVar.requestLayout();
                        k1();
                        if (this.X2 && !this.o3 && i6 != this.p3 && t1()) {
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
                            pl.f3(this.M4, 50L);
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
        } else if (!this.o3 && !T0() && (e97Var = this.b3) != null && this.I3 != e97Var && !J0() && !z() && !org.telegram.ui.ActionBar.e.hasSheets(bw1Var) && (((vy1Var = this.F0) == null || TextUtils.isEmpty(vy1Var.getText())) && (tL_replyKeyboardMarkup = this.c3) != null && !tL_replyKeyboardMarkup.rows.isEmpty())) {
            hb hbVar = buaVar.I;
            if (hbVar.f) {
                hbVar.j();
            } else {
                hbVar.v = true;
            }
            h2(1, 1, false, true);
        }
        if (this.p3 != 0 && !(z2 = this.o3) && z2 != z4 && !T0()) {
            this.p3 = 0;
            buaVar.requestLayout();
        }
        if (this.o3 && this.Z3) {
            this.Z3 = false;
            if (this.e4) {
                this.e4 = false;
                this.w2.setButtons(this.c3);
            }
            pl.r(this.g4);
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
    public final void M1(e97 e97Var, z87 z87Var, boolean z) {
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
        if (this.Q3 == null && this.T3 == null && this.O2 != e97Var) {
            c0();
            byte b = 1;
            boolean z3 = this.O2 != null;
            this.O2 = e97Var;
            this.P2 = z;
            tx1 tx1Var3 = this.p2;
            zvb zvbVar = this.e2;
            ImageView imageView = this.Q0;
            xx1 xx1Var = this.g2;
            a aVar = this.a1;
            if (e97Var != null) {
                this.o7 = z87Var != null ? z87Var.j : e97Var.k.invert_media;
                Z(false);
                this.u2.setOnClickListener(new rw1(this, (byte) 22));
                if (this.O2.q5()) {
                    long j = this.l5;
                    if (j > 0) {
                        this.u2.i(1, j, true);
                        this.u2.setLayoutParams(j0f.e(44, 44, 85));
                        this.u2.requestLayout();
                        tx1Var = tx1Var3;
                        this.u2.setOnLongClickListener(new s(this, e97Var, z87Var, b));
                        this.u2.setVisibility(0);
                        this.u2.setScaleX(0.1f);
                        this.u2.setScaleY(0.1f);
                        this.u2.setAlpha(0.0f);
                        this.u2.animate().alpha(1.0f).scaleX(1.0f).scaleY(1.0f).setDuration(150L).setInterpolator(j63.f).start();
                        k5 k5Var = this.S;
                        if (z) {
                            this.d0 = kh7.s1(k5Var.a).t1();
                            charSequence = this.O2.v;
                        } else {
                            this.d0 = kh7.s1(k5Var.a).H0();
                            charSequence = this.O2.z;
                        }
                        if (charSequence == null) {
                            vy1 vy1Var3 = this.F0;
                            TextPaint paint = vy1Var3 != null ? vy1Var3.getPaint() : null;
                            if (paint == null) {
                                paint = new TextPaint();
                                paint.setTextSize(pl.M(18.0f));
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
                        e97 e97Var2 = this.O2;
                        TLRPC.MessageMedia messageMedia = e97Var2.k.media;
                        this.N3 = ((messageMedia instanceof TLRPC.TL_messageMediaWebPage) || !messageMedia.manual) && ((i2 = e97Var2.D) == 0 || i2 == 19);
                        if (this.o3) {
                            kk1 kk1Var = new kk1(this, charSequence2, (byte) 28);
                            this.a0 = kk1Var;
                            pl.f3(kk1Var, 200L);
                        } else {
                            kk1 kk1Var2 = this.a0;
                            if (kk1Var2 != null) {
                                pl.r(kk1Var2);
                                this.a0 = null;
                            }
                            setFieldText(charSequence2);
                        }
                        vy1Var = this.F0;
                        if (vy1Var != null) {
                            vy1Var.requestFocus();
                        }
                        n1();
                        vy1Var2 = this.F0;
                        if (vy1Var2 != null) {
                            FrameLayout.LayoutParams layoutParams = (FrameLayout.LayoutParams) vy1Var2.getLayoutParams();
                            layoutParams.rightMargin = pl.M(4.0f);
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
                        zvbVar.setVisibility(8);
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
                this.u2.setLayoutParams(j0f.e(44, 44, 85));
                this.u2.requestLayout();
                this.u2.setOnLongClickListener(new s(this, e97Var, z87Var, b));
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
                e97 e97Var22 = this.O2;
                TLRPC.MessageMedia messageMedia2 = e97Var22.k.media;
                this.N3 = ((messageMedia2 instanceof TLRPC.TL_messageMediaWebPage) || !messageMedia2.manual) && ((i2 = e97Var22.D) == 0 || i2 == 19);
                if (this.o3) {
                }
                vy1Var = this.F0;
                if (vy1Var != null) {
                }
                n1();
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
                zvbVar.setVisibility(8);
                if (xx1Var != null) {
                }
                tx1Var.setVisibility(8);
                ey1Var = this.y2;
                if (ey1Var != null) {
                }
            } else {
                kk1 kk1Var3 = this.a0;
                if (kk1Var3 != null) {
                    pl.r(kk1Var3);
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
                    zvbVar.setScaleX(1.0f);
                    this.F = 1.0f;
                    q2();
                    zvbVar.setVisibility(0);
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
                    zvbVar.setScaleX(0.01f);
                    this.F = f2;
                    q2();
                    zvbVar.setVisibility(i);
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
                    i97 i97Var = bw1Var.x5;
                    if (i97Var != null) {
                        i97Var.e(this.R, null, "", null, null, null);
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
        if (this.r1 != null || kh7.e1().getBoolean("asr_live_text", true)) {
            lvc lvcVar = this.r1;
            byte b2 = 9;
            if (lvcVar != null && lvcVar.K && ((b = lvcVar.c) == 2 || b == 4)) {
                if (i != 1 && i != 2 && i != 4 && i != 5) {
                    pl.e3(new ow1(this, b2));
                    return;
                }
                lvcVar.i("field: record state " + i, true);
                return;
            }
            if (lvcVar == null || lvcVar.c != 3) {
                if (i == 0) {
                    pl.e3(new ow1(this, b2));
                    return;
                } else {
                    if (lvcVar != null) {
                        lvcVar.i("record state " + i, true);
                        return;
                    }
                    return;
                }
            }
            if (i == 1 || i == 2 || i == 4 || i == 5 || i == 0) {
                lvcVar.i("review: record state " + i, true);
            }
        }
    }

    public final void N(boolean z) {
        e97 e97Var;
        boolean z2 = this.F3 < 0 && this.L4 && this.O2 == null && (q64.g(this.R).e(getEditText() != null ? getEditText().toString() : null, this.B7) > 0 || ((e97Var = this.I3) != null && e97.d3(e97Var.k)));
        dn0 dn0Var = this.O7;
        boolean z3 = dn0Var.f != z2;
        dn0Var.a(z2, z);
        dy1 dy1Var = this.K0;
        if (dy1Var != null) {
            dy1Var.y = z2;
            dy1Var.invalidate();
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
                    kh7.s1(this.R).a4.edit().putInt("closed_botkeyboard_" + getTopicKeyString(), this.b3.f1()).apply();
                }
            }
            if ((z && this.G2 != 0) || z2) {
                Y1(0, true);
                oz1 oz1Var = this.V0;
                if (oz1Var != null) {
                    oz1Var.r(true);
                }
                vy1 vy1Var = this.F0;
                if (vy1Var != null) {
                    vy1Var.requestFocus();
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

    public final void N1(boolean z, boolean z2) {
        h02 h02Var;
        vy1 vy1Var;
        tx1 tx1Var;
        vx1 vx1Var = this.R0;
        if (vx1Var != null) {
            if (this.l3 || ((tx1Var = this.f1) != null && tx1Var.getVisibility() == 0)) {
                this.h = 0.0f;
                this.n = 0.0f;
                v2();
                z2 = false;
            }
            h02 h02Var2 = h02.f;
            h02 h02Var3 = h02.e;
            if (!z || this.U2 != 0) {
                oz1 oz1Var = this.V0;
                int i = oz1Var == null ? kh7.d1().getInt("selected_page", 0) : oz1Var.getCurrentPage();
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
                sw6.d0(this.R).Y0(true, true, false, 0);
                ArrayList arrayList = kh7.s1(this.R).A3;
                int min = Math.min(10, arrayList.size());
                for (int i2 = 0; i2 < min; i2++) {
                    ux3.k((CharSequence) arrayList.get(i2));
                }
            }
        }
    }

    public final void N2() {
        if ((this.r1 == null && !dbf.a()) || this.N2 || this.l1) {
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
        vy1 vy1Var;
        ArrayList arrayList2;
        long j;
        AnimatorSet animatorSet;
        long j2;
        AnimatorSet animatorSet2;
        cq0 cq0Var;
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
            ioc iocVar = this.g1;
            if (iocVar != null) {
                iocVar.a(true);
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
                v2();
                this.j3 = new AnimatorSet();
                ArrayList arrayList3 = new ArrayList();
                arrayList3.add(ObjectAnimator.ofFloat(vx1Var, sx1Var3, this.B0 ? 0.5f : 1.0f));
                arrayList3.add(ObjectAnimator.ofFloat(vx1Var, sx1Var2, 1.0f));
                arrayList3.add(ObjectAnimator.ofFloat(this.h1, (Property<x89, Float>) property3, 0.0f));
                arrayList3.add(ObjectAnimator.ofFloat(this.h1, (Property<x89, Float>) property2, 0.0f));
                arrayList3.add(ObjectAnimator.ofFloat(this.h1, (Property<x89, Float>) property, 0.0f));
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
                cq0 cq0Var2 = this.m0;
                if (cq0Var2 != null) {
                    cq0Var2.setAlpha(0.0f);
                    this.m0.setScaleY(0.0f);
                    this.m0.setScaleX(0.0f);
                    this.j3.playTogether(ObjectAnimator.ofFloat(this.m0, (Property<cq0, Float>) property3, 1.0f), ObjectAnimator.ofFloat(this.m0, (Property<cq0, Float>) property2, 1.0f), ObjectAnimator.ofFloat(this.m0, (Property<cq0, Float>) property, 1.0f));
                }
                this.j3.setDuration(150L);
                this.j3.addListener(new rx1(this, (byte) 4));
            } else {
                boolean z2 = this.z5;
                x89 x89Var = this.h1;
                if (x89Var != null && !z2) {
                    x89Var.d();
                }
                AnimatorSet animatorSet4 = new AnimatorSet();
                ArrayList arrayList4 = new ArrayList();
                boolean z3 = this.d1;
                long j3 = 600;
                Property property4 = View.TRANSLATION_X;
                if (z3) {
                    arrayList4.add(ObjectAnimator.ofFloat(this.g1, (Property<ioc, Float>) property3, 0.0f));
                    arrayList4.add(ObjectAnimator.ofFloat(this.g1, (Property<ioc, Float>) property4, -pl.M(20.0f)));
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
                        z2();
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
                        z2();
                        arrayList = arrayList4;
                        i = 1;
                    }
                    if (z2) {
                        arrayList2 = arrayList;
                    } else {
                        oc9 oc9Var = this.i1;
                        float[] fArr = new float[i];
                        fArr[0] = 0.0f;
                        ObjectAnimator ofFloat3 = ObjectAnimator.ofFloat(oc9Var, (Property<oc9, Float>) property3, fArr);
                        arrayList2 = arrayList;
                        arrayList2.add(ofFloat3);
                        oc9 oc9Var2 = this.i1;
                        float[] fArr2 = new float[i];
                        fArr2[0] = -pl.M(20.0f);
                        arrayList2.add(ObjectAnimator.ofFloat(oc9Var2, (Property<oc9, Float>) property4, fArr2));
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
                    q2();
                    j = 260;
                    pl.f3(new ow1(this, (byte) 8), 260L);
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
                        v2();
                        AnimatorSet animatorSet5 = new AnimatorSet();
                        float f2 = z2 ? 0.6f : 0.0f;
                        animatorSet2 = animatorSet;
                        animatorSet5.playTogether(ObjectAnimator.ofFloat(this.h1, (Property<x89, Float>) property3, 0.0f), ObjectAnimator.ofFloat(this.h1, (Property<x89, Float>) property2, f2), ObjectAnimator.ofFloat(this.h1, (Property<x89, Float>) property, f2), ObjectAnimator.ofFloat(vx1Var, sx1Var3, !this.B0 ? 0.5f : 1.0f), ObjectAnimator.ofFloat(vx1Var, sx1Var2, 1.0f));
                        cq0Var = this.m0;
                        if (cq0Var != null) {
                            cq0Var.setAlpha(0.0f);
                            this.m0.setScaleY(0.0f);
                            this.m0.setScaleX(0.0f);
                            animatorSet5.playTogether(ObjectAnimator.ofFloat(this.m0, (Property<cq0, Float>) property3, 1.0f), ObjectAnimator.ofFloat(this.m0, (Property<cq0, Float>) property2, 1.0f), ObjectAnimator.ofFloat(this.m0, (Property<cq0, Float>) property, 1.0f));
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
                v2();
                AnimatorSet animatorSet52 = new AnimatorSet();
                if (z2) {
                }
                animatorSet2 = animatorSet;
                animatorSet52.playTogether(ObjectAnimator.ofFloat(this.h1, (Property<x89, Float>) property3, 0.0f), ObjectAnimator.ofFloat(this.h1, (Property<x89, Float>) property2, f2), ObjectAnimator.ofFloat(this.h1, (Property<x89, Float>) property, f2), ObjectAnimator.ofFloat(vx1Var, sx1Var3, !this.B0 ? 0.5f : 1.0f), ObjectAnimator.ofFloat(vx1Var, sx1Var2, 1.0f));
                cq0Var = this.m0;
                if (cq0Var != null) {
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
            ef4.g(e, true);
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
        if (uh3.y(this.F3)) {
            TLRPC.Chat M0 = kh7.s1(this.S.a).M0(Long.valueOf(-this.F3));
            z = ne2.T(M0) && !M0.megagroup;
            if (z && !M0.creator && ((tL_chatAdminRights = M0.admin_rights) == null || !tL_chatAdminRights.post_messages)) {
                this.T2 = false;
            }
            this.y0 = ne2.s(M0);
            this.z0 = ne2.v(M0);
        } else {
            z = false;
        }
        if (!tla.u0) {
            this.T2 = false;
        }
        if (this.T2) {
            if (tla.K0) {
                CameraController.getInstance().initCamera(null);
            }
            z2 = kh7.e1().getBoolean(z ? "currentModeVideoChannel" : "currentModeVideo", z);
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
        ioc iocVar = this.g1;
        if (iocVar != null) {
            iocVar.a(true);
        }
        oc9 oc9Var = this.i1;
        if (oc9Var != null) {
            oc9Var.setAlpha(1.0f);
            this.i1.setTranslationX(0.0f);
        }
        ioc iocVar2 = this.g1;
        if (iocVar2 != null) {
            iocVar2.setAlpha(1.0f);
            this.g1.setTranslationX(0.0f);
        }
        vy1 vy1Var = this.F0;
        if (vy1Var != null) {
            vy1Var.setAlpha(1.0f);
            this.H = 0.0f;
            z2();
            this.F0.requestFocus();
        }
        tx1 tx1Var = this.f1;
        if (tx1Var != null) {
            tx1Var.setVisibility(8);
        }
        X0();
    }

    public final void P1(CharSequence charSequence, boolean z) {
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
                zz1Var.I0(this.F0.getText(), true, z);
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
        if (this.O2 != null || this.u3 || u1()) {
            return;
        }
        boolean z5 = this.Y2 ? false : z;
        H2();
        vy1 vy1Var = this.F0;
        CharSequence o1 = vy1Var == null ? "" : pl.o1(vy1Var.getTextToUse());
        int i4 = this.H0;
        dy1 dy1Var2 = this.K0;
        sx1 sx1Var = this.O4;
        a aVar2 = this.a1;
        Property property = View.SCALE_X;
        Property property2 = View.SCALE_Y;
        Property property3 = View.ALPHA;
        zvb zvbVar = this.e2;
        by1 by1Var = this.c1;
        d02 d02Var = this.G0;
        xx1 xx1Var4 = this.g2;
        ImageView imageView4 = this.Q0;
        boolean z6 = z5;
        if (i4 <= 0 || i4 == Integer.MAX_VALUE || Y0()) {
            int length = o1.length();
            dn0 dn0Var = this.N7;
            if (length > 0 || this.w3 || this.s2 || this.Q3 != null || this.T3 != null || ((this.H0 == Integer.MAX_VALUE && !Y0()) || ((this.U7 && getStarsPrice() > 0) || dn0Var.f))) {
                vy1 vy1Var2 = this.F0;
                String caption = vy1Var2 == null ? null : vy1Var2.getCaption();
                boolean z7 = caption != null && (getSendButtonInternal().getVisibility() == 0 || ((xx1Var2 = this.T0) != null && xx1Var2.getVisibility() == 0));
                boolean z8 = caption == null && (imageView4.getVisibility() == 0 || ((xx1Var = this.T0) != null && xx1Var.getVisibility() == 0));
                int I0 = (this.H0 != Integer.MAX_VALUE || Y0()) ? I0(lvb.Pe) : I0(lvb.Nl);
                boolean R0 = R0();
                dy1Var = dy1Var2;
                if (I0 != this.L0) {
                    this.L0 = I0;
                    Drawable background = dy1Var.getBackground();
                    int i5 = I0;
                    int red = Color.red(i5);
                    aVar = aVar2;
                    int green = Color.green(i5);
                    str = caption;
                    int blue = Color.blue(i5);
                    imageView = imageView4;
                    lvb.F1(background, Color.argb(24, red, green, blue), true);
                } else {
                    str = caption;
                    aVar = aVar2;
                    imageView = imageView4;
                }
                if (aVar.getVisibility() != 0 && d02Var.getVisibility() != 0 && !z7 && !z8 && !dn0Var.f) {
                    w02 w02Var = this.K7;
                    if (w02Var != null) {
                        w02Var.e(0, R0 && !L2(), true);
                        if (xx1Var4 != null) {
                            ViewPropertyAnimator viewPropertyAnimator = this.f2;
                            if (viewPropertyAnimator != null) {
                                viewPropertyAnimator.cancel();
                                this.f2 = null;
                            }
                            ViewPropertyAnimator animate = xx1Var4.animate();
                            float f2 = x(R0) ? 0.0f : 1.0f;
                            this.k2 = f2;
                            ViewPropertyAnimator duration = animate.alpha(f2).scaleX(x(R0) ? 0.5f : 1.0f).scaleY(x(R0) ? 0.5f : 1.0f).setInterpolator(j63.h).setDuration(320L);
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
                        if (zvbVar != null) {
                            zvbVar.setVisibility(i);
                            if (this.O3 != null && getVisibility() == 0) {
                                this.O3.L();
                            }
                            x2(0);
                            w02 w02Var2 = this.K7;
                            if (w02Var2 != null) {
                                w02Var2.e(0, R0 && !L2(), true);
                                if (xx1Var4 != null) {
                                    float f3 = x(R0) ? 0.0f : 1.0f;
                                    this.k2 = f3;
                                    xx1Var4.setAlpha(f3);
                                    xx1Var4.setScaleX(x(R0) ? 0.5f : 1.0f);
                                    xx1Var4.setScaleY(x(R0) ? 0.5f : 1.0f);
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
                            imageView3.animate().translationX(z3 ? -a10.d(64.0f, dy1Var.l(), 0) : pl.M(42.0f)).setDuration(320L).setInterpolator(j63.h).start();
                            return;
                        } else {
                            imageView3.setTranslationX(z3 ? -a10.d(64.0f, dy1Var.l(), 0) : pl.M(42.0f));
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
                    if (zvbVar != null) {
                        this.h3 = new AnimatorSet();
                        ArrayList arrayList = new ArrayList();
                        arrayList.add(ObjectAnimator.ofFloat(zvbVar, sx1Var, 0.0f));
                        arrayList.add(ObjectAnimator.ofFloat(zvbVar, (Property<zvb, Float>) property, 0.5f));
                        ViewPropertyAnimator viewPropertyAnimator2 = this.f2;
                        if (viewPropertyAnimator2 != null) {
                            viewPropertyAnimator2.cancel();
                            this.f2 = null;
                        }
                        w02 w02Var3 = this.K7;
                        if (w02Var3 != null) {
                            w02Var3.e(0, R0 && !L2(), true);
                            if (xx1Var4 != null) {
                                float f4 = x(R0) ? 0.0f : 1.0f;
                                this.k2 = f4;
                                arrayList.add(ObjectAnimator.ofFloat(xx1Var4, (Property<xx1, Float>) property3, f4));
                                arrayList.add(ObjectAnimator.ofFloat(xx1Var4, (Property<xx1, Float>) property, x(R0) ? 0.5f : 1.0f));
                                arrayList.add(ObjectAnimator.ofFloat(xx1Var4, (Property<xx1, Float>) property2, x(R0) ? 0.5f : 1.0f));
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
                        x2(0);
                        if (this.O3 != null && getVisibility() == 0) {
                            this.O3.L();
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
            if (this.V0 == null || !this.X0 || (!(this.m4 || (this.n4 && this.G2 == 2)) || pl.E || this.U7)) {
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
                        if (zvbVar != null) {
                            if (getVisibility() == 0) {
                                this.O3.P1();
                            }
                            this.F = 1.0f;
                            q2();
                            zvbVar.setScaleX(1.0f);
                            zvbVar.setVisibility(0);
                            x2(1);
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
                        if (zvbVar != null) {
                            if (zvbVar.getVisibility() != 0) {
                                zvbVar.setVisibility(0);
                                this.F = 0.0f;
                                q2();
                                zvbVar.setScaleX(0.0f);
                            }
                            this.h3 = new AnimatorSet();
                            ArrayList arrayList3 = new ArrayList();
                            arrayList3.add(ObjectAnimator.ofFloat(zvbVar, sx1Var, 1.0f));
                            arrayList3.add(ObjectAnimator.ofFloat(zvbVar, (Property<zvb, Float>) property, 1.0f));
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
                                    this.y2.setPivotX(pl.M(44.0f));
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
                            x2(1);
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
                if (zvbVar != null) {
                    if (getVisibility() == 0) {
                        this.O3.P1();
                    }
                    zvbVar.setVisibility(0);
                    x2(1);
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
                if (zvbVar != null && !this.l3) {
                    zvbVar.setVisibility(0);
                    this.h3 = new AnimatorSet();
                    ArrayList arrayList5 = new ArrayList();
                    arrayList5.add(ObjectAnimator.ofFloat(zvbVar, sx1Var, 1.0f));
                    arrayList5.add(ObjectAnimator.ofFloat(zvbVar, (Property<zvb, Float>) property, 1.0f));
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
                            this.y2.setPivotX(pl.M(44.0f));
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
                    x2(1);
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
                if (zvbVar != null) {
                    this.h3 = new AnimatorSet();
                    ArrayList arrayList7 = new ArrayList();
                    arrayList7.add(ObjectAnimator.ofFloat(zvbVar, sx1Var, 0.0f));
                    arrayList7.add(ObjectAnimator.ofFloat(zvbVar, (Property<zvb, Float>) property, 0.5f));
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
                            this.y2.setPivotX(pl.M(44.0f));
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
                    x2(0);
                    if (this.O3 != null && getVisibility() == 0) {
                        this.O3.L();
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
                if (zvbVar != null) {
                    zvbVar.setVisibility(i3);
                    if (this.O3 != null && getVisibility() == 0) {
                        this.O3.L();
                    }
                    z4 = false;
                    x2(0);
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

    public void Q0(boolean z) {
        if (this.v2 == null || !this.U3) {
            return;
        }
        hx1 hx1Var = this.W;
        if (hx1Var != null) {
            pl.r(hx1Var);
        }
        this.U3 = false;
        this.V3 = false;
        if (this.W3) {
            this.M7.a(false, z);
        }
    }

    public final void Q1(boolean z, boolean z2) {
        this.w3 = z;
        Q(z2);
    }

    public final void R() {
        if (this.V0 != null) {
            Point point = pl.q;
            int i = point.x > point.y ? this.n3 : this.m3;
            int M = ((((this.d2 - pl.m) - pl.n) - pl.M(6.0f)) - org.telegram.ui.ActionBar.a.getCurrentActionBarHeight()) - getHeight();
            if (this.G2 == 2) {
                M = Math.min(M, pl.M(175.0f) + i);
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
                        zad zadVar = this.J7;
                        int i3 = this.s4 - i;
                        if (zadVar != null) {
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
                    zad zadVar2 = this.J7;
                    int i4 = this.s4 - i;
                    if (zadVar2 != null) {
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
                zad zadVar3 = this.J7;
                if (zadVar3 != null) {
                    ((cbd) zadVar3).h(M);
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
        vy1 vy1Var = this.F0;
        if (vy1Var != null) {
            if (TextUtils.isEmpty(vy1Var.getCaption())) {
                vy1 vy1Var2 = this.F0;
                int M = pl.M(44.0f);
                Layout layout = vy1Var2.getLayout();
                if (layout != null) {
                    if (layout.getLineCount() > 0) {
                        if (layout.getLineCount() <= 1) {
                        }
                    }
                }
            }
        }
        return ag6.a0;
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
            int M2 = pl.M(40.0f);
            wea weaVar = this.q0;
            M = M2 + ((weaVar == null || weaVar.getVisibility() != 0) ? 0 : pl.M(18.0f));
        }
        this.I = f7 - (M * f4);
        x89 x89Var = this.h1;
        if (x89Var != null) {
            x89Var.setTranslationX(f7);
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
        q2();
        z2();
        float f8 = f5 * f4;
        if (this.J != f8) {
            this.J = f8;
            oc9 oc9Var = this.i1;
            if (oc9Var != null) {
                oc9Var.setTranslationX(f8);
                this.i1.invalidate();
            }
        }
        if (this.F0 != null) {
            float T1 = pl.T1(0.88f, 1.0f, f3);
            this.F0.setPivotX(0.0f);
            this.F0.setPivotY(r9.getMeasuredHeight() / 2.0f);
            this.F0.setScaleX(T1);
            this.F0.setScaleY(T1);
            this.F0.setHintRightOffset(pl.W1(f3, pl.M(60.0f), 0));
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
        animatorSet.setInterpolator(j63.g);
        return animatorSet;
    }

    public final void S() {
        this.Q7 = D(true);
        s0();
        float D = D(false);
        if (this.P7 != D) {
            this.P7 = D;
            e1(D);
        }
    }

    public final boolean S0() {
        return this.O2 != null;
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
            layoutParams.topMargin = pl.M(9.0f) + i;
            tx1Var.setLayoutParams(layoutParams);
            this.i7 = z;
            setMinimumHeight(pl.M(44.0f) + (z ? this.v2.getLayoutParams().height : 0));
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
        if (this.U7 == z) {
            return;
        }
        this.U7 = z;
        this.g2.setVisibility(z ? 8 : 0);
        if (z) {
            pl.D2(this.x2);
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
        x2(this.m7);
        Q(false);
    }

    public final void U() {
        bw1 bw1Var = this.E3;
        if (bw1Var != null) {
            sw6.d0(this.R).U1(bw1Var.a(), bw1Var.N5(bw1Var.F5), "", null, null, null, null, 0L, false, true, null);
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
                ofFloat.addUpdateListener(new sw1(this, (byte) 1));
                this.P1.setDuration(200L);
                this.P1.setInterpolator(j63.g);
                this.P1.start();
                return;
            }
        }
        this.O1 = 0.0f;
        ob2 F0 = F0();
        if (F0 != null) {
            F0.setInputBubbleExtraAlpha(1.0f);
        }
        tx1 tx1Var = this.f1;
        if (tx1Var != null) {
            tx1Var.invalidate();
        }
    }

    public final void V() {
        pl.v1(this.F0);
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
        xx1 xx1Var = new xx1(this, getContext(), (byte) 2);
        this.m2 = xx1Var;
        nh9 nh9Var = new nh9(getContext());
        this.J2 = nh9Var;
        xx1Var.setImageDrawable(nh9Var);
        nh9 nh9Var2 = this.J2;
        int i = lvb.Nl;
        PorterDuff.Mode mode = PorterDuff.Mode.MULTIPLY;
        hvb hvbVar = this.K4;
        jwb.x(this, nh9Var2, i, hvbVar, mode);
        this.J2.a(R.drawable.input_bot2, false);
        this.m2.setScaleType(ImageView.ScaleType.CENTER);
        xx1 xx1Var2 = this.m2;
        int i2 = lvb.i6;
        jwb.R(xx1Var2, lvb.f0(I0(i2), 1, -1), null, jwb.M(i2), hvbVar);
        this.m2.setVisibility(8);
        pl.V3(this.m2, false, 0.1f, true, false);
        this.e2.addView(this.m2, 0, j0f.o(44, 44));
        this.m2.setOnClickListener(new rw1(this, (byte) 19));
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
        by1 by1Var = this.c1;
        if (by1Var == null) {
            return;
        }
        this.d1 = z;
        if (z2) {
            SharedPreferences e1 = kh7.e1();
            boolean z3 = false;
            if (uh3.y(this.F3)) {
                TLRPC.Chat M02 = kh7.s1(this.S.a).M0(Long.valueOf(-this.F3));
                if (ne2.T(M02) && !M02.megagroup) {
                    z3 = true;
                }
            }
            e1.edit().putBoolean(z3 ? "currentModeVideoChannel" : "currentModeVideo", z).apply();
        }
        by1Var.j(this.d1 ? h02.b : h02.a, z2);
        by1Var.setContentDescription(ag6.M0(this.d1 ? 2131754731 : 2131754729, null));
        if (k0()) {
            M0 = ag6.M0(2131754870, null);
        } else {
            M0 = ag6.M0(this.d1 ? 2131754731 : 2131754729, null);
        }
        this.a1.setContentDescription(M0);
        m0();
        b02 b02Var = this.a2;
        if (b02Var != null) {
            b02Var.d(k0());
        }
        by1Var.sendAccessibilityEvent(8);
    }

    public final void X() {
        if (this.m0 == null) {
            cq0 cq0Var = new cq0(getContext());
            this.m0 = cq0Var;
            cq0Var.setOnClickListener(new rw1(this, (byte) 10));
            this.n2.addView(this.m0, j0f.d(-2, 32.0f, 83, 8.0f, 6.0f, 8.0f, 6.0f));
            pl.V3(this.m0, false, 1.0f, true, false);
            cq0 cq0Var2 = this.m0;
            if (!cq0Var2.f) {
                cq0Var2.f = true;
                cq0Var2.h = 1.0f;
                cq0Var2.requestLayout();
                cq0Var2.invalidate();
            }
        }
    }

    public final void X1(e97 e97Var, qv1 qv1Var, e97 e97Var2) {
        e97 e97Var3;
        bw1 bw1Var = this.E3;
        boolean z = (bw1Var == null || !bw1Var.U7() || this.J3 == e97Var2) ? false : true;
        if (e97Var != null) {
            if (this.L3 == null && (e97Var3 = this.b3) != this.I3) {
                this.L3 = e97Var3;
            }
            this.I3 = e97Var;
            this.K3 = qv1Var;
            this.J3 = e97Var2;
            if (bw1Var == null || !bw1Var.x4 || bw1Var.m4 != e97Var) {
                J1(e97Var, true, true);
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
        zz1 zz1Var = this.O3;
        TL_stories.StoryItem E0 = zz1Var != null ? zz1Var.E0() : null;
        MediaController z2 = MediaController.z();
        e97 threadMessage = getThreadMessage();
        z2.r1 = e97Var;
        z2.s1 = threadMessage;
        z2.t1 = E0;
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
        this.c0.setTextColor(I0(lvb.y6));
        this.c0.setTypeface(pl.o());
        this.c0.setCenterAlign(true);
        addView(this.c0, Math.min(2, getChildCount()), j0f.d(44, 20.0f, 85, 3.0f, 0.0f, 0.0f, 44.0f));
    }

    public final boolean Y0() {
        return c() || this.O7.f;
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

    public final void Z(boolean z) {
        if (this.u2 != null) {
            return;
        }
        dy1 dy1Var = new dy1(this, getContext(), this.K4);
        this.u2 = dy1Var;
        dy1Var.setContentDescription(ag6.M0(2131751231, null));
        if (z) {
            x6f.a(this.u2);
        }
        this.o2.addView(this.u2, j0f.e(44, 44, 85));
    }

    public final boolean Z0() {
        View view = this.v2;
        return view != null && view.getVisibility() == 0;
    }

    public final void Z1(boolean z, boolean z2, boolean z3, boolean z4) {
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
            Point point = pl.q;
            final int i = point.x > point.y ? this.n3 : this.m3;
            AnimatorSet animatorSet = this.q4;
            if (animatorSet != null) {
                animatorSet.cancel();
                this.q4 = null;
            }
            boolean z5 = this.o4;
            byte b2 = 3;
            co coVar = this.z4;
            byte b3 = 2;
            ry1 ry1Var = this.i4;
            final byte b4 = 0;
            bua buaVar = this.b2;
            if (z5) {
                if (z4) {
                    rt7.e().k(rt7.l1, 1);
                }
                int height = buaVar.getHeight();
                this.d2 = height;
                int M = ((((height - pl.m) - pl.n) - pl.M(6.0f)) - org.telegram.ui.ActionBar.a.getCurrentActionBarHeight()) - getHeight();
                this.s4 = M;
                if (this.G2 == 2) {
                    this.s4 = Math.min(M, pl.M(175.0f) + i);
                }
                if (this.J7 == null) {
                    this.V0.getLayoutParams().height = this.s4;
                }
                buaVar.requestLayout();
                if (this.j6) {
                    buaVar.setForeground(new zb1(this));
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
                    zad zadVar = this.J7;
                    int i2 = this.s4 - i;
                    if (zadVar != null) {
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
                    coVar.d();
                    this.r4 = 0.0f;
                    buaVar.invalidate();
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
                zad zadVar2 = this.J7;
                if (zadVar2 != null) {
                    ((cbd) zadVar2).h(this.s4);
                }
            } else {
                if (z4) {
                    rt7.e().k(rt7.m1, 1);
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
                    animatorSet3.addListener(new qn(this, i, b2));
                    this.r4 = 1.0f;
                    buaVar.invalidate();
                    this.q4 = animatorSet3;
                    this.V0.setLayerType(2, null);
                    coVar.d();
                    animatorSet3.start();
                } else {
                    this.r4 = 0.0f;
                    if (this.J7 == null) {
                        setTranslationY(0.0f);
                        this.V0.setTranslationY(0.0f);
                        this.V0.getLayoutParams().height = i;
                    }
                    buaVar.requestLayout();
                    buaVar.setForeground(null);
                    buaVar.setWillNotDraw(false);
                    AnimatedArrowDrawable animatedArrowDrawable2 = this.u4;
                    if (animatedArrowDrawable2 != null) {
                        animatedArrowDrawable2.setAnimationProgress(0.0f);
                    }
                }
                zad zadVar3 = this.J7;
                if (zadVar3 != null) {
                    ((cbd) zadVar3).h(i);
                }
            }
            xx1 xx1Var = this.T0;
            if (xx1Var != null) {
                if (this.o4) {
                    xx1Var.setContentDescription(ag6.M0(2131754889, "AccDescrCollapsePanel"));
                } else {
                    xx1Var.setContentDescription(ag6.M0(2131754879, "AccDescrExpandPanel"));
                }
            }
        }
    }

    @Override // hmb
    public final boolean a() {
        dp3 dp3Var = this.j1;
        return dp3Var != null && dp3Var.s();
    }

    public final void a0() {
        oz1 oz1Var = this.V0;
        if (oz1Var != null && oz1Var.d1 != nic.t0) {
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
        this.V0.H(true, this.y3, this.z3, true);
        this.V0.setVisibility(8);
        this.V0.setShowing(false);
        if (this.J7 != null) {
            oz1 oz1Var3 = this.V0;
            oz1Var3.x0 = false;
            oz1Var3.setShouldDrawBackground(false);
            this.V0.W0 = true;
        }
        this.V0.setDelegate(new sz1(this));
        this.V0.setDragListener(new skc(this));
        oz1 oz1Var4 = this.V0;
        if (oz1Var4 != null) {
            oz1Var4.K(-this.F3, !this.A0, !this.b);
        }
        w();
        K();
    }

    public final void a1(TLRPC.Document document, String str, a97 a97Var, boolean z, int i, int i2, Object obj, Long l, boolean z2) {
        if (this.H0 > 0 && !c()) {
            zz1 zz1Var = this.O3;
            if (zz1Var != null) {
                d02 d02Var = this.G0;
                zz1Var.a1(d02Var, ((gta) d02Var.c).getText(), true);
                return;
            }
            return;
        }
        if (this.G2 != 0) {
            Y1(0, true);
            this.V0.r(true);
            this.V0.y();
        }
        Z1(false, true, false, true);
        zz1 zz1Var2 = this.O3;
        TL_stories.StoryItem E0 = zz1Var2 != null ? zz1Var2.E0() : null;
        kea B = kea.B(this.R);
        long j = this.F3;
        e97 e97Var = this.I3;
        e97 threadMessage = getThreadMessage();
        qv1 qv1Var = this.K3;
        boolean z3 = obj instanceof TLRPC.TL_messages_stickerSet;
        bw1 bw1Var = this.E3;
        B.t0(document, str, j, e97Var, threadMessage, E0, qv1Var, a97Var, z, i, i2, z3, obj, bw1Var != null ? bw1Var.X6() : null, l.longValue(), getSendMonoForumPeerId(), getSendMessageSuggestionParams());
        zz1 zz1Var3 = this.O3;
        if (zz1Var3 != null) {
            zz1Var3.w(null, true, i, 0, 0L);
        }
        if (z2) {
            setFieldText("");
        }
        sw6.d0(this.R).d(0, obj, document, (int) (System.currentTimeMillis() / 1000), false);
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
            if (!z && !this.U7) {
                return;
            }
            if (imageView == null) {
                ImageView imageView2 = new ImageView(getContext());
                this.l2 = imageView2;
                imageView2.setScaleType(ImageView.ScaleType.CENTER);
                ImageView imageView3 = this.l2;
                int i = lvb.Nl;
                PorterDuff.Mode mode = PorterDuff.Mode.MULTIPLY;
                hvb hvbVar = this.K4;
                jwb.s(imageView3, i, hvbVar, mode);
                this.l2.setImageResource(R.drawable.input_suggest_paid_24);
                ImageView imageView4 = this.l2;
                int i2 = lvb.i6;
                jwb.R(imageView4, lvb.f0(I0(i2), 1, -1), null, jwb.M(i2), hvbVar);
                if (this.U7) {
                    this.l2.setTranslationX(pl.M(42.0f));
                    this.o2.addView(this.l2, j0f.d(44, 44.0f, 85, 0.0f, 0.0f, 50.0f, 0.0f));
                } else {
                    this.e2.addView(this.l2, 0, j0f.o(44, 44));
                }
                this.l2.setOnClickListener(new rw1(this, b));
                this.l2.setContentDescription(ag6.M0(2131754917, null));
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
        x2(this.m7);
        if (z3) {
            Q(true);
        }
    }

    @Override // evb
    public final void addColorKeys(HashSet hashSet) {
        hashSet.add(Integer.valueOf(lvb.Je));
        hashSet.add(Integer.valueOf(lvb.Vf));
        hashSet.add(Integer.valueOf(lvb.p7));
        hashSet.add(Integer.valueOf(lvb.y6));
        hashSet.add(Integer.valueOf(lvb.Tf));
        hashSet.add(Integer.valueOf(lvb.Sf));
        hashSet.add(Integer.valueOf(lvb.Pe));
    }

    @Override // wbb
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
        AnimatedArrowDrawable animatedArrowDrawable = new AnimatedArrowDrawable(I0(lvb.Nl), false);
        this.u4 = animatedArrowDrawable;
        xx1Var2.setImageDrawable(animatedArrowDrawable);
        this.T0.setVisibility(8);
        this.T0.setScaleX(0.1f);
        this.T0.setScaleY(0.1f);
        this.T0.setAlpha(0.0f);
        xx1 xx1Var3 = this.T0;
        int i = lvb.i6;
        jwb.R(xx1Var3, lvb.f0(I0(i), 1, -1), null, jwb.M(i), this.K4);
        this.p2.addView(this.T0, j0f.e(44, 44, 85));
        this.T0.setOnClickListener(new rw1(this, (byte) 9));
        this.T0.setContentDescription(ag6.M0(2131754879, "AccDescrExpandPanel"));
    }

    public final void b1(TL_keyboard.KeyboardButton keyboardButton) {
        bw1 bw1Var;
        boolean z = this.I3 != null && (bw1Var = this.E3) != null && bw1Var.x4 && bw1Var.c() == ((long) this.I3.f1());
        e97 e97Var = ((this.I3 == null || z) && !uq0.d(this.R, this.F3)) ? uh3.y(this.F3) ? this.b3 : null : this.I3;
        e97 e97Var2 = this.I3;
        if (e97Var2 == null || z) {
            e97Var2 = this.b3;
        }
        boolean u0 = u0(keyboardButton, e97Var, e97Var2, null);
        if (this.I3 == null || z) {
            e97 e97Var3 = this.b3;
            if (e97Var3 != null && e97Var3.k.reply_markup.single_use) {
                if (u0) {
                    o1();
                } else {
                    h2(0, 0, true, true);
                }
                kh7.s1(this.R).a4.edit().putInt("answered_" + getTopicKeyString(), this.b3.f1()).commit();
            }
        } else {
            o1();
            J1(this.L3, true, false);
        }
        zz1 zz1Var = this.O3;
        if (zz1Var != null) {
            zz1Var.w(null, true, 0, 0, 0L);
        }
    }

    public final void b2(boolean z, boolean z2) {
        uvc uvcVar;
        if (!this.J1 || (uvcVar = this.S1) == null) {
            this.T1 = false;
            return;
        }
        if (this.T1 == z && z2) {
            return;
        }
        this.T1 = z;
        oc9 oc9Var = this.i1;
        if (oc9Var != null) {
            uvcVar.c(Math.round(Math.max(1.0f, (oc9Var.w - oc9Var.s) * oc9Var.r)));
        }
        if (z) {
            pl.r(this.W1);
        } else if (this.S1.c.hasFocus()) {
            pl.v1(this.S1.c);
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
        J2();
        l lVar = this.D2;
        if (lVar != null) {
            lVar.invalidate();
        }
    }

    @Override // wbb
    public final boolean c() {
        bw1 bw1Var = this.E3;
        return bw1Var != null && bw1Var.W7();
    }

    public final void c0() {
        if (this.F0 != null) {
            return;
        }
        Context context = getContext();
        hvb hvbVar = this.K4;
        vy1 vy1Var = new vy1(this, context, hvbVar);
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
        this.F0.setAllowTextEntitiesIntersection(n2());
        String string = Settings.Secure.getString(getContext().getContentResolver(), "default_input_method");
        int i2 = ((string == null || !string.startsWith("com.samsung")) && encryptedChat != null) ? 285212672 : TLObject.FLAG_28;
        this.F0.setIncludeFontPadding(false);
        this.F0.setImeOptions(i2);
        vy1 vy1Var2 = this.F0;
        int inputType = vy1Var2.getInputType() | 147456;
        this.a = inputType;
        vy1Var2.setInputType(inputType);
        w2(false);
        this.F0.setSingleLine(false);
        this.F0.setMaxLines(6);
        this.F0.setTextSize(1, 18.0f);
        this.F0.setGravity(80);
        this.F0.setPadding(0, pl.M(9.0f), 0, pl.M(10.0f));
        this.F0.setBackgroundDrawable(null);
        jwb.X(this.F0, lvb.Le, hvbVar);
        jwb.G(this.F0, lvb.Yc, hvbVar);
        jwb.C(this.F0, lvb.lg, hvbVar);
        vy1 vy1Var3 = this.F0;
        int i3 = lvb.Me;
        jwb.A(vy1Var3, i3, hvbVar);
        jwb.D(this.F0, i3, hvbVar);
        jwb.v(this.F0, lvb.Ne, hvbVar);
        jwb.y(this.F0, lvb.mg, hvbVar);
        vy1 vy1Var4 = this.F0;
        boolean z = this.L4;
        FrameLayout.LayoutParams d = j0f.d(-1, -2.0f, 80, 52.0f, 0.0f, z ? 50.0f : 2.0f, 1.5f);
        tx1 tx1Var = this.n2;
        tx1Var.addView(vy1Var4, 1, d);
        nq9 nq9Var = new nq9(this.R, hvbVar, getContext());
        this.r2 = nq9Var;
        nq9Var.setAllowActions(false);
        this.r2.setMaxHeight(pl.M(150.0f));
        this.r2.setMinHeight(pl.M(88.0f));
        this.r2.setVisibility(8);
        this.r2.setPadding(pl.M(8.0f), pl.M(9.0f), pl.M(8.0f), pl.M(10.0f));
        this.r2.setOnClickListener(new rw1(this, (byte) 13));
        tx1Var.addView(this.r2, 2, j0f.d(-1, -2.0f, 80, 44.0f, 0.0f, (z ? 50 : 2) - 8, 1.5f));
        this.F0.setOnKeyListener(new wy1(this));
        this.F0.setOnEditorActionListener(new xy1(this, b));
        this.F0.addTextChangedListener(new yy1(this));
        this.F0.addTextChangedListener(new zy1(this));
        this.F0.addTextChangedListener(new oi());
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
        w2(false);
        F2(bw1Var != null && bw1Var.getFragmentBeginToShow());
        if (bw1Var != null) {
            bw1Var.H4(false, false);
        }
        x2(this.m7);
    }

    public final pc c1() {
        pc pcVar = new pc(getContext());
        Drawable drawable = (Drawable) pcVar.b;
        pcVar.setBounds(0, 0, drawable.getIntrinsicWidth(), drawable.getIntrinsicHeight());
        pl.f3(new oc(pcVar, (byte) 2), 160L);
        return pcVar;
    }

    public final void c2(boolean z) {
        bw1 bw1Var;
        dp3 dp3Var;
        byte b = 1;
        boolean z2 = (z || this.s2) && (bw1Var = this.E3) != null && !bw1Var.y() && ((dp3Var = this.j1) == null || !dp3Var.q());
        if (this.v6 != z2) {
            if (z2) {
                kh7.s1(this.R).Q1().b();
            }
            this.v6 = z2;
            ImageView imageView = this.i2;
            imageView.setVisibility(0);
            imageView.animate().alpha(z2 ? 1.0f : 0.0f).scaleX(z2 ? 1.0f : 0.6f).scaleY(z2 ? 1.0f : 0.6f).setInterpolator(j63.h).setDuration(420L).withEndAction(new xw1(this, z2, b)).start();
            if (!z2) {
                ok5 ok5Var = this.N;
                if (ok5Var != null) {
                    ok5Var.f(true);
                    this.N = null;
                    return;
                }
                return;
            }
            pc pcVar = this.h2;
            Objects.requireNonNull(pcVar);
            imageView.postDelayed(new oc(pcVar, (byte) 1), 220L);
            ok5 ok5Var2 = this.N;
            if (ok5Var2 != null) {
                ok5Var2.f(true);
                this.N = null;
            }
            if (kh7.e1().getInt("aihintshown", 0) < 3) {
                ok5 ok5Var3 = new ok5(getContext(), 3);
                this.N = ok5Var3;
                ok5Var3.q(true);
                this.N.u(ag6.M0(2131754989, null));
                setHintGlass(this.N);
                this.N.p(0.0f, (imageView.getWidth() / 2.0f) + pl.M(4.0f));
                addView(this.N, j0f.d(-1, 200.0f, 48, 0.0f, -196.0f, 0.0f, 0.0f));
                ok5 ok5Var4 = this.N;
                ok5Var4.r0 = new zw1(this, ok5Var3, b);
                ok5Var4.d = 4000L;
                ok5Var4.w();
                kh7.e1().edit().putInt("aihintshown", kh7.e1().getInt("aihintshown", 0) + 1).apply();
            }
        }
    }

    @Override // hmb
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
        this.n2.addView(this.f1, j0f.e(-1, 44, 80));
        x89 x89Var = new x89(getContext());
        this.h1 = x89Var;
        x89Var.setScaleType(ImageView.ScaleType.CENTER);
        this.h1.f(R.raw.chat_audio_record_delete_2, 28, 28, null);
        this.h1.getAnimatedDrawable().p0 = true;
        this.E5 = this.h1.getAnimatedDrawable();
        C2();
        this.h1.setContentDescription(ag6.M0(2131751555, "Delete"));
        x89 x89Var2 = this.h1;
        int i = lvb.i6;
        fg0 f0 = lvb.f0(I0(i), 1, -1);
        fwb M = jwb.M(i);
        hvb hvbVar = this.K4;
        jwb.R(x89Var2, f0, null, M, hvbVar);
        this.f1.addView(this.h1, j0f.c(44.0f, 44));
        this.h1.setOnClickListener(new rw1(this, (byte) 18));
        ioc iocVar = new ioc(getContext());
        this.g1 = iocVar;
        iocVar.setVisibility(4);
        ioc iocVar2 = this.g1;
        iocVar2.T = !this.j6;
        iocVar2.setRoundFrames(true);
        this.g1.setDelegate(new gy1(this, b));
        this.f1.addView(this.g1, j0f.d(-1, -1.0f, 19, 56.0f, 0.0f, 8.0f, 0.0f));
        Context context = getContext();
        goc gocVar = new goc(context);
        TextPaint textPaint = new TextPaint(1);
        gocVar.d = textPaint;
        gocVar.e = -1L;
        textPaint.setTextSize(pl.M(14.0f));
        gocVar.b = context.getDrawable(R.drawable.tooltip_arrow);
        gocVar.a = lvb.b0(pl.M(5.0f), lvb.w0(null, lvb.hg, false));
        gocVar.b();
        gocVar.setTime(0);
        this.g1.setTimeHintView(gocVar);
        this.b2.addView(gocVar, j0f.d(-1, -2.0f, 80, 0.0f, 0.0f, 0.0f, 52.0f));
        oc9 oc9Var = new oc9(getContext(), hvbVar);
        this.i1 = oc9Var;
        this.f1.addView(oc9Var, j0f.d(-1, 32.0f, 19, 44.0f, 0.0f, 4.0f, 0.0f));
        x2(this.m7);
    }

    public final float d1(FrameLayout frameLayout) {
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
        return frameLayout.getHeight() - pl.M(44.0f);
    }

    public final void d2(boolean z) {
        if (this.N2 || this.K0 == null || getWidth() == 0) {
            return;
        }
        vy1 vy1Var = this.F0;
        Editable text = vy1Var != null ? vy1Var.getText() : null;
        if (text == null || TextUtils.isEmpty(text.toString().trim()) || this.Q3 != null || W0()) {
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
        SharedPreferences e1 = kh7.e1();
        if (e1.getInt(sb2, 0) < 2) {
            ok5 ok5Var = this.H6;
            if (ok5Var != null && ok5Var.W && this.I6 == z) {
                return;
            }
            byte b2 = 1;
            e1.edit().putInt(sb2, e1.getInt(sb2, 0) + 1).apply();
            this.I6 = z;
            ok5 ok5Var2 = this.H6;
            if (ok5Var2 != null) {
                ok5Var2.f(true);
                this.H6 = null;
            }
            ok5 ok5Var3 = new ok5(getContext(), 3);
            this.H6 = ok5Var3;
            ok5Var3.r(13.0f);
            setHintGlass(ok5Var3);
            ok5Var3.q(true);
            ok5Var3.u(pl.U2(ag6.M0(z ? 2131755005 : 2131755006, null)));
            addView(ok5Var3, j0f.d(-1, 200.0f, 48, 0.0f, 0.0f, 0.0f, 0.0f));
            v1(ok5Var3);
            getViewTreeObserver().addOnPreDrawListener(new z(this, ok5Var3, b2));
            ok5Var3.r0 = new zw1(this, ok5Var3, b);
            ok5Var3.d = 3500L;
            ok5Var3.w();
        }
    }

    @Override // nt7
    public final void didReceivedNotification(int i, int i2, Object... objArr) {
        dy1 dy1Var;
        TLRPC.ChatFull chatFull;
        TLRPC.Chat M0;
        double d;
        byte[] bArr;
        xx1 xx1Var;
        if (i == rt7.Z5) {
            if (i2 == this.R && objArr.length > 0 && ((Long) objArr[0]).longValue() == l()) {
                o2();
                return;
            }
            return;
        }
        if (i == rt7.n4) {
            oz1 oz1Var = this.V0;
            if (oz1Var != null) {
                oz1Var.Q.l1();
            }
            lz1 lz1Var = this.w2;
            if (lz1Var != null) {
                ArrayList arrayList = lz1Var.n;
                for (int i3 = 0; i3 < arrayList.size(); i3++) {
                    ((kr0) arrayList.get(i3)).invalidate();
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
        if (i == rt7.m2) {
            if (((Integer) objArr[0]).intValue() == this.v3) {
                if (this.l3 && !this.b4 && !c()) {
                    this.b4 = true;
                    kh7.s1(this.S.a).Q4(this.d1 ? 7 : 1, 0, this.F3, getThreadMessageId(), null);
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
        if (i == rt7.s) {
            vy1 vy1Var2 = this.F0;
            if (vy1Var2 == null || !vy1Var2.isFocused()) {
                return;
            }
            pl.v1(this.F0);
            return;
        }
        int i4 = rt7.o2;
        int i5 = rt7.p2;
        byte b = 6;
        int i6 = 5;
        if (i == i4 || i == i5) {
            if (((Integer) objArr[0]).intValue() == this.v3) {
                this.l7 = 0L;
                if (this.u3) {
                    this.u3 = false;
                    if (i != i5) {
                        B2(2, true);
                        return;
                    }
                    Integer num = (Integer) objArr[1];
                    if (num.intValue() == 4) {
                        i6 = 4;
                    } else if (this.d1 && num.intValue() == 5) {
                        i6 = 1;
                    } else if (num.intValue() != 0) {
                        i6 = num.intValue() == 6 ? 2 : 3;
                    }
                    if (i6 != 3) {
                        B2(i6, true);
                        return;
                    }
                    return;
                }
                return;
            }
            return;
        }
        if (i == rt7.n2) {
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
                    B2(0, true);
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
        if (i == rt7.q2) {
            this.u3 = false;
            this.Q3 = null;
            this.T3 = null;
            long j = this.d1 ? 1500L : 800L;
            this.l7 = SystemClock.uptimeMillis() + j;
            pl.f3(new hx1(this, b), j + 16);
            return;
        }
        if (i == rt7.r2) {
            this.l7 = 0L;
            this.Q3 = null;
            this.T3 = null;
            f02 f02Var2 = this.Z0;
            if (f02Var2 != null) {
                f02Var2.a(this.X1);
            }
            Q(true);
            this.u3 = true;
            B2(0, true);
            return;
        }
        if (i != rt7.t2) {
            if (i == rt7.v2) {
                Activity activity = this.D3;
                if (activity != null) {
                    activity.setVolumeControlStream(((Boolean) objArr[0]).booleanValue() ? (byte) 0 : ConnectionsManager.USE_IPV4_ONLY);
                    return;
                }
                return;
            }
            if (i == rt7.g2) {
                if (this.S3 == null || !MediaController.z().H(this.S3)) {
                    return;
                }
                e97 e97Var = MediaController.z().v0;
                e97 e97Var2 = this.S3;
                e97Var2.b0 = e97Var.b0;
                e97Var2.i0 = e97Var.i0;
                return;
            }
            if (i == rt7.B0) {
                vx1 vx1Var = this.R0;
                if (vx1Var != null) {
                    vx1Var.invalidate();
                    return;
                }
                return;
            }
            if (i == rt7.K) {
                if (((Boolean) objArr[6]).booleanValue()) {
                    return;
                }
                long longValue = ((Long) objArr[3]).longValue();
                Integer num2 = (Integer) objArr[1];
                if (longValue != this.F3 || (chatFull = this.S2) == null || chatFull.slowmode_seconds == 0 || e97.g3(num2.intValue()) || (M0 = kh7.s1(this.S.a).M0(Long.valueOf(this.S2.id))) == null || ne2.N(M0) || ne2.h0(M0)) {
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
            if (i == rt7.p1) {
                if (this.S2 != null) {
                    I2();
                    return;
                }
                return;
            }
            if (i == rt7.u2) {
                this.Q3 = null;
                this.T3 = null;
                B2(4, true);
                return;
            }
            if (i != rt7.U2) {
                if (i == rt7.b3) {
                    y2(true);
                    return;
                }
                if (i != rt7.k5) {
                    if (i == rt7.T3) {
                        p0();
                        return;
                    }
                    return;
                } else {
                    if (this.s2 && (dy1Var = this.K0) != null) {
                        dy1Var.setLocked(!nic.h(this.R).p());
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
                r2(false);
                return;
            }
            return;
        }
        if (((Integer) objArr[0]).intValue() == this.v3) {
            this.l7 = 0L;
            this.X1 = 0L;
            Object obj = objArr[1];
            if (obj instanceof emc) {
                emc emcVar = (emc) obj;
                this.T3 = emcVar;
                String str = (String) objArr[2];
                this.R3 = str;
                ArrayList<Bitmap> arrayList2 = (ArrayList) objArr[3];
                this.X1 = emcVar.r;
                ioc iocVar = this.g1;
                if (iocVar != null) {
                    iocVar.setVideoPath(str);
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
                long e = nic.h(this.R).e();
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
                this.S3 = new e97(nic.t0, tL_message, false, true);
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
                if (z && (xx1Var = this.g2) != null) {
                    this.k2 = 0.0f;
                    xx1Var.setAlpha(0.0f);
                    xx1Var.setScaleX(0.0f);
                    xx1Var.setScaleY(0.0f);
                }
                this.X1 = (long) (1000.0d * d);
                oc9 oc9Var = this.i1;
                String str2 = this.R3;
                if (!oc9Var.T) {
                    oc9Var.r = (float) d;
                    oc9Var.s = floatValue;
                    oc9Var.w = floatValue2;
                    oc9Var.x = false;
                    oc9Var.h.t(pl.h0((int) Math.round(Math.max(1.0d, d)), false, false), false, true);
                    oc9Var.f.a(false, false);
                    bnc bncVar = oc9Var.n;
                    if (bncVar == null) {
                        bncVar = new bnc();
                        oc9Var.n = bncVar;
                        bncVar.K = new mc9(oc9Var, r4);
                    }
                    bncVar.i0(Uri.fromFile(new File(str2)), "other");
                    oc9Var.i(false);
                    oc9Var.L = 0;
                    oc9Var.M = bArr;
                    Bitmap bitmap = oc9Var.S0;
                    if (bitmap != null) {
                        bitmap.recycle();
                        oc9Var.S0 = null;
                    }
                    oc9Var.V0 = null;
                    oc9Var.W0 = false;
                    oc9Var.P0 = -1;
                    oc9Var.I0.a();
                    oc9Var.H0.a();
                    oc9Var.invalidate();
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
                if (!z || !kh7.e1().getBoolean("design_voice_live_field", true) || this.N2 || this.Q3 == null) {
                    return;
                }
                D0().t();
            }
        }
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void dispatchDraw(Canvas canvas) {
        oc9 oc9Var;
        oz1 oz1Var = this.V0;
        if (oz1Var != null && oz1Var.getVisibility() == 0 && this.V0.getStickersExpandOffset() != 0.0f) {
            canvas.save();
            canvas.clipRect(0, pl.M(2.0f), getMeasuredWidth(), getMeasuredHeight());
            canvas.translate(0.0f, -this.V0.getStickersExpandOffset());
            super.dispatchDraw(canvas);
            canvas.restore();
            return;
        }
        super.dispatchDraw(canvas);
        if (!this.J1 || (oc9Var = this.i1) == null || oc9Var.getTrimProgress() <= 0.0f) {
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

    @Override // wbb
    public final void e(TLRPC.Document document, String str, Object obj, a97 a97Var, boolean z, boolean z2, int i, int i2) {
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
            rj.X(this.R, this.F3, 1, new px1(this, document, str, a97Var, z2, i, i2, obj, z));
            return;
        }
        rj.I(this.D3, bw1Var.a(), new ox1(this, document, str, obj, a97Var, z), this.K4);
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
        float A;
        int i8;
        this.Y5 = false;
        if (this.a2 == null || this.C2 == null || this.D1 || !rc6.e(360928) || !this.C2.isShown()) {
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
        float measuredHeight = ((this.a2.getMeasuredHeight() / 2.0f) - pl.M(3.0f)) + (r5[1] - r6[1]);
        RecordCircle recordCircle2 = this.C2;
        float f14 = recordCircle2.K;
        float f15 = recordCircle2.L;
        float max = (Math.max(recordCircle2.M, pl.M(10.0f)) * 1.5f) + pl.M(6.0f);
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
            int max2 = Math.max(1, Math.round(pl.p * 0.75f));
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
            int I0 = I0(lvb.Uf) | (-16777216);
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
                iArr2[i13] = mo2.f(f18, I0, i8);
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
            s2b s2bVar = this.L5;
            if (s2bVar == null) {
                s2bVar = new s2b(2400);
                this.L5 = s2bVar;
            }
            s2bVar.a();
            this.L5.e(false);
            s2b s2bVar2 = this.L5;
            s2bVar2.u = iArr2;
            s2bVar2.t = true;
            s2bVar2.v = lvb.I.o() ? 0.12f : 0.0f;
            float f19 = width;
            this.L5.U = 0L;
            float f20 = -pl.M(2400.0f);
            if (SystemClock.uptimeMillis() - this.I5 < 80) {
                f = this.K5;
                f2 = 0.0f;
            } else {
                f = 0.0f;
                f2 = 0.0f;
            }
            float max3 = Math.max(f20, Math.min(f2, f));
            boolean z = max3 < ((float) (-pl.M(150.0f)));
            this.M5 = z ? max3 : 0.0f;
            this.N5 = AnimationUtils.currentAnimationTimeMillis();
            float f21 = z ? 0.12f : 0.2f;
            s2b s2bVar3 = this.L5;
            s2bVar3.T = 0.0f;
            s2bVar3.S = 0.0f;
            float f22 = i10;
            float min = Math.min(1.0f, 1400.0f / f22);
            float f23 = pl.p;
            this.R5 = f16;
            boolean z2 = z;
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
                            float x = a10.x(f31, 3.0f, f23, f11);
                            float x2 = a10.x(f27, 2.0f, f23, measuredHeight);
                            if (z2) {
                                A = T2(min2, f32, x, x2, max3, P2(i32 + 15));
                                f12 = f17;
                                f13 = f16;
                                this.L5.k(min2, f32, cq1.h(P22, 0.2f, 0.38f, min2 - x, x), Math.min(f32, measuredHeight) - (((P24 * 10.0f) + 6.0f) * f23), x, x2, A, f34, O2(iArr6, Q2(i28)));
                                s2b s2bVar4 = this.L5;
                                float abs = (Math.abs(x - min2) * 1.35f) / A;
                                s2bVar4.f(Math.max(-abs, Math.min(abs, max3)));
                            } else {
                                f12 = f17;
                                f13 = f16;
                                A = wub.A(i33, 0.16f, 0.92f, (P2(i32 + 15) * 0.16f) + 0.5f);
                                this.L5.k(min2, f32, cq1.h(P22, 0.25f, f24, f11 - min2, min2), Math.min(f32, measuredHeight) - (((P24 * 22.0f) + 8.0f) * f23), x, x2, A, f34, O2(iArr6, Q2(i28)));
                            }
                            i24 = i29 + 1;
                            fArr2[i29] = (A * 0.95f) + f34;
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
                            if (sqrt < pl.M(1.0f)) {
                                double d = P27 * 3.141592653589793d * 2.0d;
                                float cos = (float) Math.cos(d);
                                f6 = (float) Math.sin(d);
                                f7 = cos;
                            } else {
                                f6 = f47 / sqrt;
                                f7 = f46 / sqrt;
                            }
                            float P28 = ((P2(i40 + 9) * 13.0f) + 7.0f) * f23 * (z2 ? 0.6f : 1.0f);
                            float f48 = P27 * 0.05f;
                            float f49 = f7;
                            float f50 = f6;
                            float min4 = (Math.min(f48, 0.09f) * this.M5) + f42;
                            float x3 = a10.x(f44, 3.0f, f23, f3);
                            float x4 = a10.x(f40, 2.0f, f23, measuredHeight);
                            if (z2) {
                                f5 = max3;
                                P2 = T2(min4, f45, x3, x4, max3, P2(i40 + 10)) * 1.08f;
                                f8 = f48;
                                i5 = i35;
                                this.L5.k(min4, f45, cq1.h(P25, 0.2f, 0.38f, min4 - x3, x3), Math.min(f45, measuredHeight) - (((P26 * 10.0f) + 6.0f) * f23), x3, x4, P2, f8, O2(iArr6, Q2(i38)));
                                s2b s2bVar5 = this.L5;
                                float abs2 = (Math.abs(x3 - min4) * 1.35f) / P2;
                                s2bVar5.f(Math.max(-abs2, Math.min(abs2, f5)));
                            } else {
                                f8 = f48;
                                i5 = i35;
                                f5 = max3;
                                P2 = (P2(i40 + 10) * 0.2f) + 0.56f;
                                this.L5.k(min4, f45, cq1.h(P25, 0.25f, 0.3f, f3 - min4, min4), Math.min(f45, measuredHeight) - (((P26 * 22.0f) + 8.0f) * f23), x3, x4, P2, f8, O2(iArr6, Q2(i38)));
                            }
                            s2b s2bVar6 = this.L5;
                            int i42 = s2bVar6.D;
                            int i43 = ((i42 + r15) - 1) % s2bVar6.c;
                            s2bVar6.x[i43] = f49 * P28;
                            s2bVar6.y[i43] = f50 * P28;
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
            if (z2) {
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
            b02Var.s = pl.T1(0.85f, 1.0f, f4) * pl.M(5.0f);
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
            v2();
            float f54 = this.V5 + 260.0f + 16.0f;
            ValueAnimator ofFloat = ValueAnimator.ofFloat(0.0f, f54);
            ofFloat.setDuration((long) f54);
            ofFloat.setInterpolator(new LinearInterpolator());
            ofFloat.addUpdateListener(new tw1(this, this.a2, pl.M(3.0f) + pl.M(12.0f), this.C2));
            ofFloat.addListener(new qx1(this));
            return ofFloat;
        } catch (Throwable unused) {
            return null;
        }
    }

    public final void e2() {
        bw1 bw1Var = this.E3;
        if (bw1Var == null || !ne2.V(bw1Var.e)) {
            return;
        }
        c41.b0(bw1Var).f(kh7.s1(this.R).n4.s1.f(), new ow1(this, (byte) 14)).j();
    }

    public final void f0() {
        l lVar = this.D2;
        bua buaVar = this.b2;
        if (lVar == null) {
            l lVar2 = new l(this, getContext());
            this.D2 = lVar2;
            lVar2.setVisibility(8);
            buaVar.addView(this.D2, j0f.e(-1, -2, 80));
        }
        if (this.C2 != null) {
            return;
        }
        RecordCircle recordCircle = new RecordCircle(getContext());
        this.C2 = recordCircle;
        recordCircle.setVisibility(8);
        buaVar.addView(this.C2, j0f.e(-1, -2, 80));
    }

    public final void f1() {
        k(false);
        lvc lvcVar = this.r1;
        byte b = 1;
        if (lvcVar != null) {
            lvcVar.i("destroy", true);
            ovc ovcVar = lvcVar.h;
            if (ovcVar != null) {
                pl.D2(ovcVar);
                lvcVar.h = null;
            }
            dvc dvcVar = lvcVar.L;
            if (dvcVar != null) {
                pl.D2(dvcVar);
                lvcVar.L = null;
            }
            this.r1 = null;
        }
        if (this.m1) {
            this.m1 = false;
            DictationAsr.e0(this.q1);
        }
        dp3 dp3Var = this.j1;
        if (dp3Var != null) {
            DictationAsr.e0(dp3Var.n0);
            dp3Var.o();
            jq3 jq3Var = dp3Var.F;
            if (jq3Var != null) {
                jq3Var.a();
            }
            ob2 ob2Var = dp3Var.b0;
            if (ob2Var != null) {
                ob2Var.f = null;
            }
            pl.D2(dp3Var.s);
            pl.D2(dp3Var.w);
            this.j1 = null;
        }
        oc9 oc9Var = this.i1;
        if (oc9Var != null) {
            oc9Var.T = true;
            bnc bncVar = oc9Var.n;
            if (bncVar != null) {
                bncVar.t0(false);
                oc9Var.n.l0();
                oc9Var.n = null;
            }
        }
        if (this.i1 != null && this.Q3 != null) {
            sw6 d0 = sw6.d0(this.R);
            long j = this.F3;
            bw1 bw1Var = this.E3;
            long c = (bw1Var == null || !bw1Var.x4) ? 0L : bw1Var.c();
            oc9 oc9Var2 = this.i1;
            float audioLeft = oc9Var2 == null ? 0.0f : oc9Var2.getAudioLeft();
            oc9 oc9Var3 = this.i1;
            d0.e2(j, c, audioLeft, oc9Var3 == null ? 1.0f : oc9Var3.getAudioRight());
        }
        this.N2 = true;
        rt7.f(this.R).n(this, rt7.n2);
        rt7.f(this.R).n(this, rt7.q2);
        rt7.f(this.R).n(this, rt7.r2);
        rt7.f(this.R).n(this, rt7.o2);
        rt7.f(this.R).n(this, rt7.Z5);
        rt7.f(this.R).n(this, rt7.p2);
        rt7.f(this.R).n(this, rt7.m2);
        rt7.f(this.R).n(this, rt7.s);
        rt7.f(this.R).n(this, rt7.t2);
        rt7.f(this.R).n(this, rt7.v2);
        rt7.f(this.R).n(this, rt7.g2);
        rt7.f(this.R).n(this, rt7.B0);
        rt7.f(this.R).n(this, rt7.K);
        rt7.f(this.R).n(this, rt7.p1);
        rt7.f(this.R).n(this, rt7.u2);
        rt7.f(this.R).n(this, rt7.U2);
        rt7.f(this.R).n(this, rt7.b3);
        rt7.f(this.R).n(this, rt7.k5);
        rt7.f(this.R).n(this, rt7.T3);
        rt7.e().n(this, rt7.n4);
        oz1 oz1Var = this.V0;
        if (oz1Var != null) {
            oz1Var.z();
        }
        ow1 ow1Var = this.I0;
        if (ow1Var != null) {
            pl.r(ow1Var);
            this.I0 = null;
        }
        PowerManager.WakeLock wakeLock = this.f3;
        if (wakeLock != null) {
            try {
                wakeLock.release();
                this.f3 = null;
            } catch (Exception e) {
                ef4.g(e, true);
            }
        }
        if (this.l3 && !this.d1) {
            pl.e3(new n9(this.D3, b));
        }
        bua buaVar = this.b2;
        if (buaVar != null) {
            buaVar.setDelegate(null);
        }
        ky1 ky1Var = this.r0;
        if (ky1Var != null) {
            ky1Var.e = false;
            ky1Var.dismiss();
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
        this.n2.addView(this.e1, j0f.c(44.0f, -1));
        this.e1.setOnTouchListener(new q8((byte) 28));
        b6 b6Var2 = this.e1;
        SlideTextView slideTextView = new SlideTextView(getContext());
        this.Z1 = slideTextView;
        b6Var2.addView(slideTextView, j0f.d(-1, -1.0f, 0, 45.0f, 0.0f, 0.0f, 0.0f));
        LinearLayout linearLayout = new LinearLayout(getContext());
        this.d = linearLayout;
        linearLayout.setOrientation(0);
        this.d.setPadding(pl.M(13.0f), 0, 0, 0);
        this.d.setFocusable(false);
        LinearLayout linearLayout2 = this.d;
        b02 b02Var = new b02(this, getContext());
        this.a2 = b02Var;
        linearLayout2.addView(b02Var, j0f.t(28, 28, 16, 0, 0, 0, 0));
        this.a2.d(k0());
        this.a2.setOnClickListener(new rw1(this, (byte) 0));
        LinearLayout linearLayout3 = this.d;
        f02 f02Var = new f02(this, getContext());
        this.Z0 = f02Var;
        linearLayout3.addView(f02Var, j0f.t(-1, -1, 16, 6, 0, 0, 0));
        this.e1.addView(this.d, j0f.e(-1, -1, 16));
    }

    public final void g2() {
        h2(1, 0, true, true);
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
            this.n2.addView(this.l0, j0f.e(-1, -1, 80));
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
        if (this.F0 == null || !K0()) {
            return null;
        }
        return this.F0.getText();
    }

    @Override // hmb
    public float getEditFieldBottomOffset() {
        if (this.F0 == null) {
            return 0.0f;
        }
        return ((FrameLayout.LayoutParams) r1.getLayoutParams()).bottomMargin - pl.M(1.5f);
    }

    @Override // hmb
    public Editable getEditText() {
        vy1 vy1Var = this.F0;
        if (vy1Var == null) {
            return null;
        }
        return vy1Var.getText();
    }

    public e97 getEditingMessageObject() {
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

    public s44 getEmojiView() {
        return this.V0;
    }

    public float getExitTransition() {
        return this.a5;
    }

    @Override // hmb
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
        i97 i97Var;
        g97 g97Var;
        bw1 bw1Var = this.E3;
        int size = (bw1Var == null || (i97Var = bw1Var.x5) == null || (g97Var = i97Var.b) == null) ? 0 : g97Var.g.size();
        vy1 vy1Var = this.F0;
        if (vy1Var == null || TextUtils.isEmpty(vy1Var.getText())) {
            if (this.S3 == null) {
            }
            size++;
        } else {
            String obj = this.F0.getText().toString();
            vq3 vq3Var = kea.J;
            String trim = obj.trim();
            if (trim.length() != 0) {
                while (obj.startsWith("\n")) {
                    obj = obj.substring(1);
                }
                while (obj.endsWith("\n")) {
                    obj = zt2.m(1, 0, obj);
                }
                trim = obj;
            }
            int t1 = kh7.s1(this.S.a).t1();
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

    public e97 getReplyingMessageObject() {
        return this.I3;
    }

    public int getRestingFieldHeight() {
        vy1 vy1Var = this.F0;
        if (vy1Var == null) {
            return pl.M(44.0f);
        }
        FrameLayout.LayoutParams layoutParams = (FrameLayout.LayoutParams) vy1Var.getLayoutParams();
        return Math.max(pl.M(44.0f), this.F0.getLineHeight() + this.F0.getPaddingBottom() + this.F0.getPaddingTop() + layoutParams.topMargin + layoutParams.bottomMargin);
    }

    public int getSelectionLength() {
        vy1 vy1Var = this.F0;
        if (vy1Var == null) {
            return 0;
        }
        try {
            return vy1Var.getSelectionEnd() - this.F0.getSelectionStart();
        } catch (Exception e) {
            ef4.g(e, true);
            return 0;
        }
    }

    public View getSendButton() {
        return getSendButtonInternal().getVisibility() == 0 ? getSendButtonInternal() : this.a1;
    }

    public View getSendButtonInternal() {
        return this.K0;
    }

    public qb7 getSendMessageSuggestionParams() {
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

    public wea getSenderSelectView() {
        return this.q0;
    }

    public bua getSizeNotifierLayout() {
        return this.b2;
    }

    public float getSlideToCancelProgress() {
        return this.X4;
    }

    public CharSequence getSlowModeTimer() {
        if (this.H0 > 0) {
            return ((gta) this.G0.c).getText();
        }
        return null;
    }

    public long getStarsPrice() {
        bw1 bw1Var = this.E3;
        return bw1Var != null ? bw1Var.getMessagesController().M1(bw1Var.a()) : kh7.s1(this.R).M1(this.F3);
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
        tL_textWithEntities.entities = sw6.d0(nic.t0).Y(charSequenceArr, true, true);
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

    public cdc getTrendingStickersAlert() {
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
        int i = lvb.Nl;
        PorterDuff.Mode mode = PorterDuff.Mode.MULTIPLY;
        hvb hvbVar = this.K4;
        jwb.x(this, mutate, i, hvbVar, mode);
        jwb.x(this, mutate2, lvb.ag, hvbVar, mode);
        qo2 qo2Var = new qo2(mutate, mutate2);
        ey1 ey1Var = new ey1(this, getContext());
        this.y2 = ey1Var;
        ey1Var.setImageDrawable(qo2Var);
        this.y2.setVisibility(8);
        this.y2.setContentDescription(ag6.M0(2131745520, null));
        this.y2.setScaleType(ImageView.ScaleType.CENTER);
        ey1 ey1Var2 = this.y2;
        int i2 = lvb.i6;
        jwb.R(ey1Var2, lvb.f0(I0(i2), 1, -1), null, jwb.M(i2), hvbVar);
        this.n2.addView(this.y2, 2, j0f.e(44, 44, 85));
        this.y2.setOnClickListener(new rw1(this, (byte) 7));
        this.y2.setTranslationX(0.0f);
    }

    public final void h1() {
        this.Y2 = true;
        lvc lvcVar = this.r1;
        if (lvcVar != null) {
            lvcVar.i("chat paused", true);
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
        pl.f3(hx1Var, 500L);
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
            co coVar = this.z4;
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
                    kh7.s1(this.R).a4.edit().remove("closed_botkeyboard_" + getTopicKeyString()).apply();
                    i3 = i4;
                    viewGroup = lz1Var2;
                } else {
                    i3 = 0;
                    viewGroup = null;
                }
                this.U2 = i2;
                if (this.m3 <= 0) {
                    f = 200.0f;
                    this.m3 = kh7.d1().getInt("kbd_height", pl.M(200.0f));
                } else {
                    f = 200.0f;
                }
                int i5 = this.n3;
                if (i5 <= 0) {
                    i5 = kh7.d1().getInt("kbd_height_land3", pl.M(f));
                    this.n3 = i5;
                }
                Point point = pl.q;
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
                if (!pl.E) {
                    pl.v1(this.F0);
                }
                bua buaVar = this.b2;
                if (buaVar != null) {
                    this.p3 = i5;
                    buaVar.requestLayout();
                    N1(true, true);
                    r2(true);
                    k1();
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
                            pl.f3(fy1Var, 50L);
                            coVar.d();
                        }
                        requestLayout();
                    }
                }
                zad zadVar = this.J7;
                if (zadVar != null) {
                    ((cbd) zadVar).h(i5);
                }
            } else {
                if (this.R0 != null) {
                    N1(false, true);
                }
                this.U2 = -1;
                oz1 oz1Var3 = this.V0;
                if (oz1Var3 != null) {
                    if (i == 2 && !pl.D && !pl.E) {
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
                            zad zadVar2 = this.J7;
                            oz1 oz1Var4 = this.V0;
                            if (zadVar2 != null) {
                                z3 = false;
                                animatorSet2.playTogether(ValueAnimator.ofFloat(oz1Var4.getMeasuredHeight()), ValueAnimator.ofFloat(0.0f, 1.0f));
                            } else {
                                z3 = false;
                                animatorSet2.playTogether(ObjectAnimator.ofFloat(oz1Var4, (Property<oz1, Float>) property, oz1Var4.getMeasuredHeight()));
                            }
                            this.W0.setInterpolator(hb.w);
                            this.W0.setDuration(250L);
                            coVar.d();
                            this.W0.addListener(new v5(this, ix1Var, (byte) 13));
                        }
                        pl.f3(fy1Var, 50L);
                        requestLayout();
                        z5 = z3;
                    }
                    this.X0 = z5;
                }
                lz1 lz1Var4 = this.w2;
                if (lz1Var4 != null && lz1Var4.getVisibility() == 0) {
                    if (i != 2 || pl.D || pl.E) {
                        if (this.X2 && !this.o3) {
                            if (this.Y0) {
                                this.d4 = 1;
                            }
                            AnimatorSet animatorSet3 = new AnimatorSet();
                            this.W0 = animatorSet3;
                            zad zadVar3 = this.J7;
                            lz1 lz1Var5 = this.w2;
                            if (zadVar3 != null) {
                                b = 0;
                                animatorSet3.playTogether(ValueAnimator.ofFloat(lz1Var5.getMeasuredHeight()));
                            } else {
                                b = 0;
                                animatorSet3.playTogether(ObjectAnimator.ofFloat(lz1Var5, (Property<lz1, Float>) property, lz1Var5.getMeasuredHeight()));
                            }
                            this.W0.setInterpolator(hb.w);
                            this.W0.setDuration(250L);
                            this.W0.addListener(new tz1(this, i, b));
                            coVar.d();
                            pl.f3(fy1Var, 50L);
                            requestLayout();
                        } else if (!this.Z3) {
                            this.w2.setVisibility(8);
                        }
                    }
                    this.Y0 = false;
                }
                if (i2 == 1 && this.b3 != null) {
                    kh7.s1(this.R).a4.edit().putInt("closed_botkeyboard_" + getTopicKeyString(), this.b3.f1()).apply();
                }
                r2(true);
                zad zadVar4 = this.J7;
                if (zadVar4 != null) {
                    ((cbd) zadVar4).i(z2);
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
        sw6.d0(this.R).c(document, (int) (System.currentTimeMillis() / 1000), true);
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
        wea weaVar = new wea(getContext());
        ImageReceiver imageReceiver = new ImageReceiver(weaVar);
        weaVar.a = imageReceiver;
        weaVar.b = new pc0((hvb) null);
        weaVar.d = new Paint(1);
        Paint paint = new Paint(1);
        weaVar.e = paint;
        imageReceiver.q0(pl.M(28.0f));
        paint.setStrokeWidth(pl.M(2.0f));
        paint.setStrokeCap(Paint.Cap.ROUND);
        paint.setStyle(Paint.Style.STROKE);
        weaVar.updateColors();
        weaVar.setContentDescription(ag6.a0("AccDescrSendAsPeer", null, 2131754770, ""));
        this.q0 = weaVar;
        weaVar.setOnClickListener(new rw1(this, (byte) 2));
        this.q0.setVisibility(8);
        this.n2.addView(this.q0, j0f.d(36, 36.0f, 83, 4.66f, 4.0f, 4.66f, 4.0f));
    }

    public final void i1() {
        vy1 vy1Var;
        this.Y2 = false;
        if (kh7.e1().getBoolean("design_voice_live_field", true)) {
            byte b = 3;
            long[] jArr = {150, 500, 1200};
            for (int i = 0; i < 3; i++) {
                pl.f3(new hx1(this, b), jArr[i]);
            }
        }
        hx1 hx1Var = this.j7;
        if (hx1Var != null) {
            pl.r(hx1Var);
            this.j7 = null;
        }
        if (J0() && z()) {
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
        pl.G3(this.F0);
        if (pl.D || this.o3 || pl.E) {
            return;
        }
        this.Z3 = true;
        fy1 fy1Var = this.g4;
        pl.r(fy1Var);
        pl.f3(fy1Var, 100L);
    }

    public final void i2() {
        zz1 zz1Var = this.O3;
        if ((zz1Var == null || !zz1Var.i()) && uh3.y(this.F3)) {
            TLRPC.Chat M0 = kh7.s1(this.S.a).M0(Long.valueOf(-this.F3));
            c41 b0 = c41.b0(this.E3);
            StringBuilder sb = new StringBuilder();
            if (ne2.p(M0)) {
                sb.append(ag6.M0(2131745279, null));
            }
            if (ne2.u(M0)) {
                if (sb.length() > 0) {
                    sb.append(", ");
                }
                sb.append(ag6.M0(2131745276, null));
            }
            if (ne2.t(M0)) {
                if (sb.length() > 0) {
                    sb.append(", ");
                }
                sb.append(ag6.M0(2131745277, null));
            }
            if (ne2.o(M0)) {
                if (sb.length() > 0) {
                    sb.append(", ");
                }
                sb.append(ag6.M0(2131745280, null));
            }
            if (ne2.l(M0)) {
                if (sb.length() > 0) {
                    sb.append(", ");
                }
                sb.append(ag6.M0(2131745281, null));
            }
            if (ne2.v(M0)) {
                if (sb.length() > 0) {
                    sb.append(", ");
                }
                sb.append(ag6.M0(2131745275, null));
            }
            if (ne2.s(M0)) {
                if (sb.length() > 0) {
                    sb.append(", ");
                }
                sb.append(ag6.M0(2131745278, null));
            }
            if (ne2.m(M0)) {
                if (sb.length() > 0) {
                    sb.append(", ");
                }
                sb.append(ag6.M0(2131745282, null));
            }
            b0.G(R.raw.passcode_lock_close, 3, ag6.a0("SendPlainTextRestrictionHint", null, 2131745264, sb.toString())).j();
        }
    }

    public final void j(TLRPC.Document document) {
        a0();
        oz1 oz1Var = this.V0;
        int i = oz1Var.d1;
        sw6.d0(i).d(0, null, document, (int) (System.currentTimeMillis() / 1000), false);
        boolean isEmpty = oz1Var.k1.isEmpty();
        oz1Var.k1 = sw6.d0(i).j0(0, true);
        k44 k44Var = oz1Var.z0;
        if (k44Var != null) {
            k44Var.f();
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
        vy1 vy1Var;
        i97 i97Var;
        g97 g97Var;
        ArrayList arrayList;
        r rVar;
        boolean z;
        i97 i97Var2;
        c02 s;
        ny5 ny5Var;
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
                hvb hvbVar = this.K4;
                byte b4 = 1;
                if (z5 || !(((vy1Var = this.F0) != null && !TextUtils.isEmpty(vy1Var.getText())) || bw1Var == null || (i97Var = bw1Var.x5) == null || (g97Var = i97Var.b) == null || (arrayList = g97Var.e) == null || arrayList.isEmpty())) {
                    boolean z6 = bw1Var != null && bjc.D(bw1Var.h());
                    if (this.P0 == null) {
                        ActionBarPopupWindow$ActionBarPopupWindowLayout actionBarPopupWindow$ActionBarPopupWindowLayout = new ActionBarPopupWindow$ActionBarPopupWindowLayout(this.D3, hvbVar);
                        this.P0 = actionBarPopupWindow$ActionBarPopupWindowLayout;
                        actionBarPopupWindow$ActionBarPopupWindowLayout.setAnimationEnabled(false);
                        this.P0.setOnTouchListener(new oy1(this));
                        this.P0.setDispatchKeyEventListener(new gx1(this));
                        this.P0.setShownFromBottom(false);
                        boolean z7 = bw1Var != null && bw1Var.M4();
                        boolean z8 = !z6 && (this.H0 <= 0 || c());
                        if (z7) {
                            boolean z9 = !z8;
                            b8 b8Var = new b8(0, this.K4, getContext(), true, z9);
                            this.r6 = b8Var;
                            if (z6) {
                                b8Var.j(ag6.M0(2131745186, null), R.drawable.msg_calendar2, null);
                            } else {
                                b8Var.j(ag6.M0(2131745531, null), R.drawable.msg_calendar2, null);
                            }
                            this.r6.setMinimumWidth(pl.M(196.0f));
                            this.r6.setOnClickListener(new rw1(this, (byte) 14));
                            this.P0.a(this.r6, j0f.o(-1, 44));
                            boolean z10 = tla.a;
                            SharedPreferences.Editor edit = kh7.e1().edit();
                            edit.putInt("scheduledHintShows", 3);
                            edit.apply();
                            if (!z6 && this.F3 > 0) {
                                b8 b8Var2 = new b8(0, this.K4, getContext(), true, z9);
                                this.c = b8Var2;
                                b8Var2.j(ag6.M0(2131745258, null), R.drawable.msg_online, null);
                                this.c.setMinimumWidth(pl.M(196.0f));
                                this.c.setOnClickListener(new rw1(this, (byte) 15));
                                this.P0.a(this.c, j0f.o(-1, 44));
                            }
                        }
                        if (z8) {
                            b8 b8Var3 = new b8(0, this.K4, getContext(), !z7, true);
                            user = null;
                            b8Var3.j(ag6.M0(2131745255, null), R.drawable.input_notify_off, null);
                            b8Var3.setMinimumWidth(pl.M(196.0f));
                            b8Var3.setOnClickListener(new rw1(this, b3));
                            this.P0.a(b8Var3, j0f.o(-1, 44));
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
                        boolean z11 = tla.a;
                        SharedPreferences.Editor edit2 = kh7.e1().edit();
                        edit2.putInt("scheduledOrNoSoundHintShows", 3);
                        edit2.apply();
                        zz1 zz1Var = this.O3;
                        if (zz1Var != null) {
                            zz1Var.I1();
                        }
                    } else {
                        user = null;
                    }
                    b8 b8Var4 = this.r6;
                    if (b8Var4 != null) {
                        b8Var4.setVisibility(this.P ? 8 : 0);
                    }
                    if (this.c != null) {
                        TLRPC.User h = bw1Var == null ? user : bw1Var.h();
                        if (h != null && !h.bot) {
                            TLRPC.UserStatus userStatus = h.status;
                            if (!(userStatus instanceof TLRPC.TL_userStatusEmpty) && !(userStatus instanceof TLRPC.TL_userStatusOnline) && !(userStatus instanceof TLRPC.TL_userStatusRecently) && !(userStatus instanceof TLRPC.TL_userStatusLastMonth) && !(userStatus instanceof TLRPC.TL_userStatusLastWeek)) {
                                this.c.setVisibility(0);
                            }
                        }
                        this.c.setVisibility(8);
                    }
                    this.P0.setupRadialSelectors(I0(lvb.I5));
                    this.P0.measure(View.MeasureSpec.makeMeasureSpec(pl.M(1000.0f), TLObject.FLAG_31), View.MeasureSpec.makeMeasureSpec(pl.M(1000.0f), TLObject.FLAG_31));
                    this.O0.setFocusable(true);
                    int[] iArr = this.C3;
                    view.getLocationInWindow(iArr);
                    if (this.o3) {
                        int measuredHeight2 = getMeasuredHeight();
                        View view2 = this.v2;
                        if (measuredHeight2 > pl.M((view2 == null || view2.getVisibility() != 0) ? 58.0f : 102.0f)) {
                            measuredHeight = view.getMeasuredHeight() + iArr[1];
                            this.O0.showAtLocation(view, 51, pl.M(8.0f) + ((view.getMeasuredWidth() + iArr[0]) - this.P0.getMeasuredWidth()), measuredHeight);
                            this.O0.b();
                            dy1Var.invalidate();
                            view.performHapticFeedback(3, 2);
                            return true;
                        }
                    }
                    measuredHeight = (iArr[1] - this.P0.getMeasuredHeight()) - pl.M(2.0f);
                    this.O0.showAtLocation(view, 51, pl.M(8.0f) + ((view.getMeasuredWidth() + iArr[0]) - this.P0.getMeasuredWidth()), measuredHeight);
                    this.O0.b();
                    dy1Var.invalidate();
                    view.performHapticFeedback(3, 2);
                    return true;
                }
                eb7 eb7Var = this.M0;
                if (eb7Var != null) {
                    eb7Var.f(false);
                }
                pl.r(this.q6);
                qy1 qy1Var = new qy1(this, getContext(), hvbVar, b);
                this.M0 = qy1Var;
                qy1Var.setOnDismissListener(new cx1(this, b4));
                boolean z12 = (this.S3 == null && ((vy1Var2 = this.F0) == null || TextUtils.isEmpty(vy1Var2.getText()))) ? false : true;
                ArrayList arrayList3 = new ArrayList();
                if (this.t2 != null) {
                    TLRPC.TL_message tL_message = new TLRPC.TL_message();
                    tL_message.id = 0;
                    tL_message.out = true;
                    tL_message.peer_id = kh7.s1(this.R).y1(this.F3);
                    tL_message.from_id = kh7.s1(this.R).y1(nic.h(this.R).e());
                    tL_message.rich_message = this.t2;
                    e97 e97Var = new e97(this.R, tL_message, false, true);
                    e97 e97Var2 = this.I3;
                    if (e97Var2 != null && !e97Var2.p) {
                        e97Var.C = e97Var2;
                    }
                    e97Var.W2 = Boolean.TRUE;
                    e97Var.n0(null);
                    e97Var.w1 = true;
                    e97Var.B0 = true;
                    arrayList3.add(e97Var);
                } else if (this.Q3 != null) {
                    TLRPC.TL_message tL_message2 = new TLRPC.TL_message();
                    tL_message2.id = 0;
                    tL_message2.out = true;
                    tL_message2.peer_id = kh7.s1(this.R).y1(this.F3);
                    tL_message2.from_id = kh7.s1(this.R).y1(nic.h(this.R).e());
                    TLRPC.TL_messageMediaDocument tL_messageMediaDocument = new TLRPC.TL_messageMediaDocument();
                    tL_message2.media = tL_messageMediaDocument;
                    tL_messageMediaDocument.voice = true;
                    tL_messageMediaDocument.document = this.Q3;
                    tL_message2.send_state = 1;
                    tL_message2.attachPath = this.R3;
                    e97 e97Var3 = new e97(this.R, tL_message2, false, true);
                    e97 e97Var4 = this.I3;
                    if (e97Var4 != null && !e97Var4.p) {
                        e97Var3.C = e97Var4;
                    }
                    e97Var3.W2 = Boolean.TRUE;
                    e97Var3.n0(null);
                    e97Var3.w1 = true;
                    e97Var3.B0 = true;
                    arrayList3.add(e97Var3);
                } else if (z12) {
                    TLRPC.TL_message tL_message3 = new TLRPC.TL_message();
                    tL_message3.id = 0;
                    tL_message3.out = true;
                    tL_message3.peer_id = kh7.s1(this.R).y1(this.F3);
                    tL_message3.from_id = kh7.s1(this.R).y1(nic.h(this.R).e());
                    vy1 vy1Var3 = this.F0;
                    CharSequence[] charSequenceArr = {new SpannableStringBuilder(vy1Var3 == null ? "" : vy1Var3.getTextToUse())};
                    e97.d(charSequenceArr[0], true);
                    tL_message3.entities.addAll(sw6.d0(this.R).Y(charSequenceArr, true, true));
                    tL_message3.message = charSequenceArr[0].toString();
                    e97 e97Var5 = this.I3;
                    if (e97Var5 != null && !e97Var5.p) {
                        TLRPC.TL_messageReplyHeader tL_messageReplyHeader = new TLRPC.TL_messageReplyHeader();
                        e97 e97Var6 = this.J3;
                        if (e97Var6 != null) {
                            tL_messageReplyHeader.flags |= 2;
                            tL_messageReplyHeader.reply_to_top_id = e97Var6.f1();
                        }
                        tL_messageReplyHeader.flags |= 16;
                        tL_messageReplyHeader.reply_to_msg_id = this.I3.f1();
                        tL_message3.reply_to = tL_messageReplyHeader;
                    }
                    if (this.M3 != null) {
                        TLRPC.TL_messageMediaWebPage tL_messageMediaWebPage = new TLRPC.TL_messageMediaWebPage();
                        tL_messageMediaWebPage.webpage = this.M3;
                        if (bw1Var != null && (i97Var2 = bw1Var.x5) != null && i97Var2.o) {
                            boolean z13 = i97Var2.q;
                            tL_messageMediaWebPage.force_small_media = z13;
                            tL_messageMediaWebPage.force_large_media = !z13;
                            tL_message3.invert_media = i97Var2.r;
                        }
                        tL_message3.media = tL_messageMediaWebPage;
                    }
                    e97 e97Var7 = new e97(this.R, tL_message3, false, false);
                    e97 e97Var8 = this.I3;
                    if (e97Var8 != null && !e97Var8.p) {
                        e97Var7.C = e97Var8;
                    }
                    e97Var7.B0 = true;
                    e97Var7.W2 = Boolean.TRUE;
                    e97Var7.D = 0;
                    e97Var7.n0(null);
                    e97Var7.w1 = true;
                    arrayList3.add(e97Var7);
                } else if (bw1Var != null && (rVar = bw1Var.q3) != null && rVar.getTextureView() != null) {
                    eb7 eb7Var2 = this.M0;
                    TextureView textureView = bw1Var.q3.getTextureView();
                    eb7Var2.getClass();
                    if (textureView != null) {
                        eb7Var2.l0 = new RectF();
                        int[] iArr2 = new int[2];
                        textureView.getLocationOnScreen(iArr2);
                        eb7Var2.l0.set(iArr2[0], iArr2[1], textureView.getWidth() + r10, textureView.getHeight() + iArr2[1]);
                    }
                    z = true;
                    this.M0.r(arrayList3);
                    if (z12 && this.Q3 == null) {
                        eb7 eb7Var3 = this.M0;
                        vy1 vy1Var4 = this.F0;
                        c cVar = new c(this, (byte) 26);
                        lx1 lx1Var = new lx1(this, b);
                        eb7Var3.S = vy1Var4;
                        eb7Var3.U = cVar;
                        eb7Var3.V = lx1Var;
                    }
                    s = this.M0.s(dy1Var, true, new w6(b4, this, z12));
                    if (s != null && this.z6 != null && z12 && this.Q3 == null && nc.b(this.R, l()) != null) {
                        lc lcVar = this.z6;
                        s.h0 = lcVar;
                        arrayList2 = lcVar.Q;
                        if (!arrayList2.contains(s)) {
                            arrayList2.add(s);
                        }
                        s.invalidate();
                        this.M0.setOnDismissListener(new lf(this, this.z6, s, b2));
                    }
                    if ((!z12 || z) && this.F3 >= 0) {
                        this.M0.a(bw1Var);
                        this.M0.p(this.p7);
                    }
                    ny5 I = ny5.I(this, hvbVar, dy1Var);
                    if (bw1Var == null && !bw1Var.y() && !this.l6 && l() != 0 && nc.b(this.R, l()) != null) {
                        I.a(0, c1(), ag6.M0(2131755004, null), null, lvb.F8, lvb.E8, new hx1(this, (byte) 14));
                        z2 = true;
                        ny5Var = I;
                    } else if (E()) {
                        ny5Var = I;
                        z2 = false;
                    } else {
                        I.a(0, c1(), ag6.M0(2131754948, null), null, lvb.F8, lvb.E8, new hx1(this, (byte) 10));
                        ny5Var = I;
                        z2 = true;
                    }
                    z3 = bw1Var == null && bjc.D(bw1Var.h());
                    z4 = bw1Var == null && bw1Var.M4();
                    if (!z3 || (this.H0 > 0 && !c())) {
                        b4 = 0;
                    }
                    if (z2 && (z4 || b4 != 0 || (bw1Var != null && this.O3 != null && ne2.p0(bw1Var.e)))) {
                        ny5Var.k();
                    }
                    if (z4) {
                        ny5Var.b(R.drawable.msg_calendar2, ag6.M0(z3 ? 2131745186 : 2131745531, null), new hx1(this, (byte) 11), false);
                        if (!z3 && this.F3 > 0) {
                            ny5Var.b(R.drawable.msg_online, ag6.M0(2131745258, null), new hx1(this, (byte) 12), false);
                            this.c = ny5Var.B();
                        }
                    }
                    if (bw1Var == null && this.O3 != null && ne2.p0(bw1Var.e)) {
                        str = null;
                        ny5Var.b(R.drawable.input_suggest_paid_24, ag6.M0(2131746745, null), new hx1(this, (byte) 13), false);
                    } else {
                        str = null;
                    }
                    if (b4 != 0) {
                        ny5Var.b(R.drawable.input_notify_off, ag6.M0(2131745255, str), new xw1(this, z12, (byte) 3), false);
                    }
                    ny5Var.b0();
                    if (this.c != null) {
                        TLRPC.User h2 = bw1Var == null ? null : bw1Var.h();
                        if (h2 != null && !h2.bot) {
                            TLRPC.UserStatus userStatus2 = h2.status;
                            if (!(userStatus2 instanceof TLRPC.TL_userStatusEmpty) && !(userStatus2 instanceof TLRPC.TL_userStatusOnline) && !(userStatus2 instanceof TLRPC.TL_userStatusRecently) && !(userStatus2 instanceof TLRPC.TL_userStatusLastMonth) && !(userStatus2 instanceof TLRPC.TL_userStatusLastWeek)) {
                                this.c.setVisibility(0);
                            }
                        }
                        this.c.setVisibility(8);
                    }
                    this.M0.q(ny5Var);
                    this.M0.show();
                    view.performHapticFeedback(3, 2);
                    return false;
                }
                z = false;
                this.M0.r(arrayList3);
                if (z12) {
                    eb7 eb7Var32 = this.M0;
                    vy1 vy1Var42 = this.F0;
                    c cVar2 = new c(this, (byte) 26);
                    lx1 lx1Var2 = new lx1(this, b);
                    eb7Var32.S = vy1Var42;
                    eb7Var32.U = cVar2;
                    eb7Var32.V = lx1Var2;
                }
                s = this.M0.s(dy1Var, true, new w6(b4, this, z12));
                if (s != null) {
                    lc lcVar2 = this.z6;
                    s.h0 = lcVar2;
                    arrayList2 = lcVar2.Q;
                    if (!arrayList2.contains(s)) {
                    }
                    s.invalidate();
                    this.M0.setOnDismissListener(new lf(this, this.z6, s, b2));
                }
                if (!z12) {
                }
                this.M0.a(bw1Var);
                this.M0.p(this.p7);
                ny5 I2 = ny5.I(this, hvbVar, dy1Var);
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
                    ny5Var.k();
                }
                if (z4) {
                }
                if (bw1Var == null) {
                }
                str = null;
                if (b4 != 0) {
                }
                ny5Var.b0();
                if (this.c != null) {
                }
                this.M0.q(ny5Var);
                this.M0.show();
                view.performHapticFeedback(3, 2);
                return false;
            }
        }
        return false;
    }

    public final void j2(boolean z) {
        bw1 bw1Var;
        dp3 dp3Var = this.j1;
        boolean z2 = true;
        boolean z3 = dp3Var != null && dp3Var.q();
        if (z3 || (!(this.s2 || z) || (bw1Var = this.E3) == null || bw1Var.y() || this.O2 != null)) {
            z2 = false;
        } else {
            kh7.s1(this.R);
            boolean z4 = e21.a;
        }
        if (this.w6 == z2) {
            return;
        }
        this.w6 = z2;
        ImageView imageView = this.j2;
        imageView.setVisibility(0);
        imageView.animate().alpha(z2 ? 1.0f : 0.0f).scaleX(z2 ? 1.0f : z3 ? 0.85f : 0.6f).scaleY(z2 ? 1.0f : z3 ? 0.85f : 0.6f).setInterpolator(j63.h).setDuration((z3 || this.x6) ? 150L : 420L).withEndAction(new xw1(this, z2, (byte) 2)).start();
    }

    public final void k(boolean z) {
        bw1 bw1Var;
        if (this.B6 >= 0) {
            ConnectionsManager.getInstance(this.R).cancelRequest(this.B6, true);
            this.B6 = -1;
        }
        fy1 fy1Var = this.E6;
        if (fy1Var != null) {
            pl.r(fy1Var);
            this.E6 = null;
        }
        this.C6 = false;
        lc lcVar = this.z6;
        if (lcVar != null) {
            lcVar.e(false);
        }
        m();
        if (!z || (bw1Var = this.E3) == null) {
            return;
        }
        c41.b0(bw1Var).Q(R.raw.error, 36, "Couldn't rewrite the message. It wasn't sent.").j();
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
        zz1 zz1Var = this.O3;
        if (zz1Var != null) {
            zz1Var.C1(height);
        }
        if (this.v2 != null) {
            int currentActionBarHeight = org.telegram.ui.ActionBar.a.getCurrentActionBarHeight() + pl.M(72.0f);
            boolean z = this.W3;
            dn0 dn0Var = this.M7;
            if (height < currentActionBarHeight) {
                if (z) {
                    this.W3 = false;
                    if (this.V3) {
                        dn0Var.a(false, false);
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
                dn0Var.a(true, false);
            }
        }
    }

    public final boolean k2() {
        ImageView imageView;
        if (this.O == null && (imageView = this.l2) != null && imageView.getVisibility() == 0) {
            byte b = 2;
            if (kh7.e1().getInt("channelsuggesthint2", 0) < 2) {
                ok5 ok5Var = new ok5(getContext(), 3);
                this.O = ok5Var;
                ok5Var.r(13.0f);
                setHintGlass(this.O);
                this.O.q(true);
                this.O.u(ag6.a0(null, null, 2131744016, tr4.i(this.R, this.F3)));
                this.O.setPadding(pl.M(12.0f), 0, pl.M(12.0f), 0);
                this.O.p(1.0f, -((getWidth() - pl.M(12.0f)) - ((this.l2.getMeasuredWidth() / 2.0f) + (this.l2.getX() + (this.e2.getX() + this.n2.getX())))));
                addView(this.O, j0f.d(-1, 200.0f, 48, 0.0f, -192.0f, 0.0f, 0.0f));
                ok5 ok5Var2 = this.O;
                ok5Var2.r0 = new hx1(this, b);
                ok5Var2.d = 8000L;
                ok5Var2.w();
                kh7.e1().edit().putInt("channelsuggesthint2", kh7.e1().getInt("channelsuggesthint2", 0) + 1).apply();
                return true;
            }
        }
        return false;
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
        kh7.e1().edit().putInt("aihintshown", 3).apply();
        kh7.s1(this.R).Q1().b();
        bw1 bw1Var = this.E3;
        long a = bw1Var != null ? bw1Var.a() : this.F3;
        if (!this.s2) {
            vy1 vy1Var = this.F0;
            if (vy1Var == null) {
                return;
            }
            m1(vy1Var.getText(), new lx1(this, (byte) 2));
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

    public final void l2(boolean z, boolean z2) {
        if (this.v2 == null || this.U3 || getVisibility() != 0) {
            tx1 tx1Var = this.f1;
            if ((tx1Var == null || tx1Var.getVisibility() != 0) && !this.w3 && this.K3 == null && this.I3 == null) {
                n1();
                return;
            }
            return;
        }
        tx1 tx1Var2 = this.f1;
        boolean z3 = (tx1Var2 == null || tx1Var2.getVisibility() != 0) && !this.w3 && this.K3 == null && (this.c3 == null || this.O2 != null);
        if (!z2 && z && z3 && !this.o3 && !T0()) {
            n1();
            hx1 hx1Var = this.W;
            if (hx1Var != null) {
                pl.r(hx1Var);
            }
            hx1 hx1Var2 = new hx1(this, (byte) 18);
            this.W = hx1Var2;
            pl.f3(hx1Var2, 200L);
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
                n1();
            }
        }
    }

    public final void m() {
        lc lcVar = this.z6;
        if (lcVar == null || !lcVar.d) {
            return;
        }
        lcVar.d = false;
        lcVar.d();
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
    public final void m1(CharSequence charSequence, fkc fkcVar) {
        if (this.F0 == null) {
            return;
        }
        bw1 bw1Var = this.E3;
        long a = bw1Var != null ? bw1Var.a() : this.F3;
        Object[] objArr = 0;
        byte b = 1;
        boolean z = nc.b(this.R, l()) != null;
        b1 b1Var = new b1(getContext(), this.K4);
        b1Var.G0 = new nx1(this, z, objArr == true ? 1 : 0);
        b1Var.k1(charSequence);
        b1Var.P2 = new hx1(this, (byte) 23);
        b1Var.a2 = new y0(this, fkcVar, (byte) 29);
        b1Var.i1(a, this.O2 != null, new mx1(this, a, b));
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
        ofFloat2.setInterpolator(j63.h);
        ofFloat2.setDuration(250L);
        boolean z = tla.a;
        SharedPreferences.Editor edit = kh7.e1().edit();
        edit.putInt("lockRecordAudioVideoHint", 3);
        edit.apply();
        animatorSet.playTogether(ofFloat2, ofFloat, ObjectAnimator.ofFloat(this, "slideToCancelProgress", 1.0f).setDuration(200L), ObjectAnimator.ofFloat(this.Z1, "cancelToProgress", 1.0f));
        animatorSet.start();
        N2();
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
                B2(2, true);
                this.D1 = false;
                pl.f3(new hx1(this, (byte) 17), 120L);
            } catch (Throwable th) {
                this.D1 = false;
                throw th;
            }
        }
    }

    public void n1() {
        if ((J0() && z()) || org.telegram.ui.ActionBar.e.hasSheets(this.E3)) {
            return;
        }
        zz1 zz1Var = this.O3;
        if (zz1Var != null) {
            zz1Var.W0();
        }
        vy1 vy1Var = this.F0;
        if (vy1Var == null || pl.G3(vy1Var)) {
            return;
        }
        this.F0.clearFocus();
        this.F0.requestFocus();
    }

    public final boolean n2() {
        bw1 bw1Var = this.E3;
        TLRPC.EncryptedChat encryptedChat = bw1Var != null ? bw1Var.h : null;
        return encryptedChat == null || pl.X0(encryptedChat.layer) >= 101;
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
                chatActivityEnterView.getSendButtonInternal().setAlpha(pl.T1(alpha, f, floatValue));
                chatActivityEnterView.getSendButtonInternal().setScaleX(pl.T1(scaleX, f2, floatValue));
                chatActivityEnterView.getSendButtonInternal().setScaleY(pl.T1(scaleY, f3, floatValue));
            }
        });
        return ofFloat;
    }

    public final void o0() {
        vy1 vy1Var;
        j0();
        dp3 dp3Var = this.j1;
        if (dp3Var != null && dp3Var.p0 && dp3Var.r == 1) {
            dp3Var.w();
        }
        vy1 vy1Var2 = this.F0;
        if (vy1Var2 != null && vy1Var2.length() > 0) {
            sx1 sx1Var = this.N4;
            sx1Var.getClass();
            ChatActivityEnterView chatActivityEnterView = sx1Var.b;
            chatActivityEnterView.h = 1.0f;
            chatActivityEnterView.v2();
            float f = this.B0 ? 0.5f : 1.0f;
            sx1 sx1Var2 = this.P4;
            sx1Var2.getClass();
            ChatActivityEnterView chatActivityEnterView2 = sx1Var2.b;
            chatActivityEnterView2.n = f;
            chatActivityEnterView2.v2();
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

    public final void o1() {
        if (J0() && z()) {
            return;
        }
        bw1 bw1Var = this.E3;
        if (org.telegram.ui.ActionBar.e.hasSheets(bw1Var)) {
            return;
        }
        h2((pl.D || pl.E || (bw1Var != null && bw1Var.isInBubbleMode()) || this.Y2) ? 0 : 2, 0, true, true);
        zz1 zz1Var = this.O3;
        if (zz1Var != null) {
            zz1Var.W0();
        }
        vy1 vy1Var = this.F0;
        if (vy1Var != null) {
            vy1Var.requestFocus();
        }
        pl.G3(this.F0);
        if (this.Y2) {
            this.a3 = true;
            return;
        }
        if (pl.D || this.o3 || pl.E) {
            return;
        }
        if (bw1Var == null || !bw1Var.isInBubbleMode()) {
            this.Z3 = true;
            oz1 oz1Var = this.V0;
            if (oz1Var != null) {
                oz1Var.onTouchEvent(MotionEvent.obtain(SystemClock.uptimeMillis(), SystemClock.uptimeMillis(), 3, 0.0f, 0.0f, 0));
            }
            fy1 fy1Var = this.g4;
            pl.r(fy1Var);
            pl.f3(fy1Var, 100L);
        }
    }

    public final void o2() {
        dy1 dy1Var = this.K0;
        if (dy1Var != null) {
            boolean z = nc.b(this.R, l()) != null;
            lc lcVar = this.z6;
            if (lcVar == null) {
                if (!z) {
                    return;
                }
                lcVar = new lc(dy1Var);
                this.z6 = lcVar;
                dy1Var.h0 = lcVar;
                dy1Var.j0 = this;
            }
            if (lcVar.b != z) {
                lcVar.b = z;
                lcVar.d();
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
        ky1 ky1Var = this.r0;
        if (ky1Var != null) {
            ky1Var.e = false;
            ky1Var.dismiss();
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
        if (motionEvent.getAction() == 0 && (Y = pl.Y(this, motionEvent.getX(), motionEvent.getY())) != this.M && Y != this.N) {
            L0();
        }
        return super.onInterceptTouchEvent(motionEvent);
    }

    @Override // android.widget.FrameLayout, android.view.ViewGroup, android.view.View
    public void onLayout(boolean z, int i, int i2, int i3, int i4) {
        sy1 sy1Var;
        super.onLayout(z, i, i2, i3, i4);
        if (this.z7 == -1 || (sy1Var = this.n0) == null) {
            return;
        }
        g96 g96Var = (g96) sy1Var.c.getLayoutManager();
        if (g96Var != null) {
            g96Var.g1(this.z7, this.A7);
        }
        this.z7 = -1;
    }

    @Override // android.widget.FrameLayout, android.view.View
    public final void onMeasure(int i, int i2) {
        tx1 tx1Var = this.o2;
        int measuredHeight = tx1Var.getMeasuredHeight();
        cq0 cq0Var = this.m0;
        ImageView imageView = this.S0;
        vx1 vx1Var = this.R0;
        int i3 = 0;
        if (cq0Var == null || cq0Var.getTag() == null) {
            wea weaVar = this.q0;
            if (weaVar == null || weaVar.getVisibility() != 0) {
                ((ViewGroup.MarginLayoutParams) vx1Var.getLayoutParams()).leftMargin = pl.M(3.0f);
                if (imageView != null) {
                    ((ViewGroup.MarginLayoutParams) imageView.getLayoutParams()).leftMargin = pl.M(3.0f);
                }
                vy1 vy1Var = this.F0;
                if (vy1Var != null) {
                    ((ViewGroup.MarginLayoutParams) vy1Var.getLayoutParams()).leftMargin = pl.M(50.0f);
                }
                nq9 nq9Var = this.r2;
                if (nq9Var != null) {
                    ((ViewGroup.MarginLayoutParams) nq9Var.getLayoutParams()).leftMargin = pl.M(50.0f);
                }
            } else {
                int i4 = this.q0.getLayoutParams().width;
                this.q0.measure(View.MeasureSpec.makeMeasureSpec(i4, TLObject.FLAG_30), View.MeasureSpec.makeMeasureSpec(this.q0.getLayoutParams().height, TLObject.FLAG_30));
                ((ViewGroup.MarginLayoutParams) vx1Var.getLayoutParams()).leftMargin = pl.M(7.0f) + i4;
                if (imageView != null) {
                    ((ViewGroup.MarginLayoutParams) imageView.getLayoutParams()).leftMargin = pl.M(7.0f) + i4;
                }
                vy1 vy1Var2 = this.F0;
                if (vy1Var2 != null) {
                    ((ViewGroup.MarginLayoutParams) vy1Var2.getLayoutParams()).leftMargin = pl.M(54.0f) + i4;
                }
                nq9 nq9Var2 = this.r2;
                if (nq9Var2 != null) {
                    ((ViewGroup.MarginLayoutParams) nq9Var2.getLayoutParams()).leftMargin = pl.M(54.0f) + i4;
                }
            }
        } else {
            this.m0.measure(i, i2);
            ViewGroup.MarginLayoutParams marginLayoutParams = (ViewGroup.MarginLayoutParams) vx1Var.getLayoutParams();
            int M = pl.M(10.0f);
            cq0 cq0Var2 = this.m0;
            marginLayoutParams.leftMargin = M + (cq0Var2 == null ? 0 : cq0Var2.getMeasuredWidth());
            if (imageView != null) {
                ViewGroup.MarginLayoutParams marginLayoutParams2 = (ViewGroup.MarginLayoutParams) imageView.getLayoutParams();
                int M2 = pl.M(10.0f);
                cq0 cq0Var3 = this.m0;
                marginLayoutParams2.leftMargin = M2 + (cq0Var3 == null ? 0 : cq0Var3.getMeasuredWidth());
            }
            vy1 vy1Var3 = this.F0;
            if (vy1Var3 != null) {
                ViewGroup.MarginLayoutParams marginLayoutParams3 = (ViewGroup.MarginLayoutParams) vy1Var3.getLayoutParams();
                int M3 = pl.M(57.0f);
                cq0 cq0Var4 = this.m0;
                marginLayoutParams3.leftMargin = M3 + (cq0Var4 == null ? 0 : cq0Var4.getMeasuredWidth());
            }
            nq9 nq9Var3 = this.r2;
            if (nq9Var3 != null) {
                ViewGroup.MarginLayoutParams marginLayoutParams4 = (ViewGroup.MarginLayoutParams) nq9Var3.getLayoutParams();
                int M4 = pl.M(57.0f);
                cq0 cq0Var5 = this.m0;
                marginLayoutParams4.leftMargin = M4 + (cq0Var5 == null ? 0 : cq0Var5.getMeasuredWidth());
            }
        }
        s2();
        super.onMeasure(i, i2);
        fw1 fw1Var = this.l0;
        if (fw1Var != null) {
            cq0 cq0Var6 = this.m0;
            if (cq0Var6 != null) {
                fw1Var.setMeasuredButtonWidth(cq0Var6.getMeasuredWidth());
            }
            this.l0.getLayoutParams().height = getMeasuredHeight() - pl.M(2.0f);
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
        ok5 ok5Var = this.N;
        if (ok5Var != null) {
            ok5Var.setTranslationY((ok5Var.getTranslationY() + tx1Var.getMeasuredHeight()) - measuredHeight);
            xq8.t(this.N.animate().translationY(0.0f), j63.h, 420L);
        }
    }

    @Override // android.view.View
    public final void onSizeChanged(int i, int i2, int i3, int i4) {
        super.onSizeChanged(i, i2, i3, i4);
        if (i != i3 && this.o4) {
            Y1(0, false);
            this.V0.r(false);
            Z1(false, false, false, true);
        }
        ioc iocVar = this.g1;
        if (iocVar != null) {
            ArrayList arrayList = iocVar.w;
            if (iocVar.O.isEmpty()) {
                for (int i5 = 0; i5 < arrayList.size(); i5++) {
                    Bitmap bitmap = (Bitmap) arrayList.get(i5);
                    if (bitmap != null) {
                        bitmap.recycle();
                    }
                }
            }
            arrayList.clear();
            foc focVar = iocVar.x;
            if (focVar != null) {
                focVar.cancel(true);
                iocVar.x = null;
            }
            iocVar.invalidate();
        }
    }

    public final void p() {
        float min;
        x89 x89Var = this.h1;
        if (x89Var == null || x89Var.getAnimatedDrawable() != this.D5) {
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
            float M = pl.M(12.0f);
            this.h1.setPivotX(r5.getWidth() / 2.0f);
            this.h1.setPivotY((r5.getHeight() / 2.0f) + M);
            this.h1.setRotation(f4);
            if (this.i1 != null) {
                double radians = Math.toRadians(f4);
                float M2 = M + pl.M(3.0f);
                oc9 oc9Var = this.i1;
                float sin = ((float) Math.sin(radians)) * M2;
                float cos = (1.0f - ((float) Math.cos(radians))) * M2;
                s2b s2bVar = oc9Var.I0;
                s2bVar.S = sin;
                s2bVar.T = cos;
                oc9Var.invalidate();
            }
        }
    }

    public final void p0() {
        if (!this.k1 || this.N2 || this.u3) {
            return;
        }
        dp3 dp3Var = this.j1;
        if (dp3Var == null || !dp3Var.q()) {
            if ((this.A0 && !this.U7 && cre.a(getContext())) != this.l1) {
                this.q1.run();
            }
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:24:0x0067  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void p1() {
        bw1 bw1Var;
        Editable editable;
        nn9 nn9Var;
        CharSequence[] charSequenceArr;
        ArrayList Y;
        if (this.F0 == null || (bw1Var = this.E3) == null) {
            return;
        }
        kh7.s1(this.R);
        boolean z = e21.a;
        TL_iv.RichMessage richMessage = this.t2;
        if (richMessage != null) {
            nn9Var = new nn9(richMessage);
        } else {
            Editable text = this.F0.getText();
            if (!TextUtils.isEmpty(text) && TextUtils.indexOf((CharSequence) text, '`') >= 0) {
                try {
                    charSequenceArr = new CharSequence[]{new SpannableStringBuilder(text)};
                    Y = sw6.d0(this.R).Y(charSequenceArr, true, true);
                } catch (Exception e) {
                    ef4.g(e, true);
                }
                if (Y != null && !Y.isEmpty()) {
                    editable = new SpannableStringBuilder(charSequenceArr[0]);
                    e97.b(editable, Y, false, false, false, false, 0);
                    nn9 nn9Var2 = new nn9(editable);
                    if (editable == text) {
                        int selectionStart = this.F0.getSelectionStart();
                        int selectionEnd = this.F0.getSelectionEnd();
                        if (selectionStart < 0) {
                            selectionStart = this.F0.length();
                        }
                        if (selectionEnd < 0) {
                            selectionEnd = selectionStart;
                        }
                        nn9Var2.c = selectionStart;
                        nn9Var2.d = selectionEnd;
                    }
                    nn9Var2.M = new hx1(this, (byte) 7);
                    nn9Var = nn9Var2;
                }
            }
            editable = text;
            nn9 nn9Var22 = new nn9(editable);
            if (editable == text) {
            }
            nn9Var22.M = new hx1(this, (byte) 7);
            nn9Var = nn9Var22;
        }
        nn9Var.setResourceProvider(this.K4);
        nn9Var.K = bw1Var;
        nn9Var.s = bw1Var.U;
        nn9Var.w = bw1Var.a0;
        nn9Var.L = new hx1(this, (byte) 8);
        bw1Var.presentFragment(nn9Var);
    }

    public final void p2() {
        float f;
        xx1 xx1Var = this.g2;
        if (xx1Var == null) {
            return;
        }
        float f2 = this.E + this.y + this.D7;
        dy1 dy1Var = this.K0;
        if (dy1Var != null) {
            f = dy1Var.getAlpha() * (-a10.d(56.0f, dy1Var.l(), 0));
        } else {
            f = 0.0f;
        }
        xx1Var.setTranslationX(f2 + f);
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

    public final void q1(CharSequence charSequence, CharSequence charSequence2, String str) {
        bw1 bw1Var;
        if (this.F0 == null || (bw1Var = this.E3) == null) {
            return;
        }
        kh7.s1(this.R);
        boolean z = e21.a;
        nn9 nn9Var = new nn9(str);
        nn9Var.h = charSequence;
        nn9Var.n = charSequence2;
        nn9Var.setResourceProvider(this.K4);
        nn9Var.K = bw1Var;
        nn9Var.s = bw1Var.U;
        nn9Var.w = bw1Var.a0;
        nn9Var.M = new ow1(this, (byte) 18);
        nn9Var.L = new ow1(this, (byte) 19);
        bw1Var.presentFragment(nn9Var);
    }

    public final void q2() {
        p2();
        zvb zvbVar = this.e2;
        if (zvbVar != null) {
            zvbVar.setTranslationX(this.E + this.y + this.D7);
            zvbVar.setAlpha(SystemClock.uptimeMillis() < this.C7 ? 0.0f : this.F * this.G);
            zvbVar.setVisibility(zvbVar.getAlpha() > 0.0f ? 0 : 8);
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

    public final void r(boolean z) {
        u89 u89Var;
        boolean z2 = (this.d1 || this.i1 == null) ? false : true;
        this.a6 = z2;
        boolean z3 = this.J1;
        sc scVar = this.W1;
        if (z3 == z2) {
            if (!z2) {
                return;
            }
            if (this.S1 != null) {
                b2(false, false);
                U1(z);
                pl.r(scVar);
                pl.f3(scVar, 700L);
                return;
            }
        }
        this.J1 = z2;
        this.i1.setNewStyle(z2);
        FrameLayout.LayoutParams layoutParams = (FrameLayout.LayoutParams) this.i1.getLayoutParams();
        layoutParams.height = pl.M(32.0f);
        layoutParams.gravity = z2 ? 83 : 19;
        layoutParams.bottomMargin = z2 ? pl.M(6.0f) : 0;
        layoutParams.leftMargin = pl.M(z2 ? 45.0f : 44.0f);
        layoutParams.rightMargin = pl.M(z2 ? 5.0f : 4.0f);
        this.i1.setLayoutParams(layoutParams);
        ioc iocVar = this.g1;
        if (iocVar != null) {
            FrameLayout.LayoutParams layoutParams2 = (FrameLayout.LayoutParams) iocVar.getLayoutParams();
            layoutParams2.leftMargin = pl.M(z2 ? 45.0f : 56.0f);
            layoutParams2.rightMargin = pl.M(z2 ? 5.0f : 8.0f);
            this.g1.setLayoutParams(layoutParams2);
        }
        x89 x89Var = this.h1;
        if (x89Var != null) {
            FrameLayout.LayoutParams layoutParams3 = (FrameLayout.LayoutParams) x89Var.getLayoutParams();
            layoutParams3.gravity = z2 ? 83 : 51;
            this.h1.setLayoutParams(layoutParams3);
            if (z2) {
                if (this.D5 == null) {
                    u89 u89Var2 = new u89(R.raw.chat_audio_record_delete_outline, pl.M(28.0f), pl.M(28.0f), false, null);
                    this.D5 = u89Var2;
                    u89Var2.F(true);
                }
                u89Var = this.D5;
            } else {
                u89Var = this.E5;
            }
            if (u89Var != null && this.h1.getAnimatedDrawable() != u89Var) {
                this.h1.setAnimation(u89Var);
                u89Var.p0 = u89Var != this.D5;
                C2();
                this.h1.setProgress(0.0f);
            }
        }
        this.f1.setClipChildren(!z2);
        FrameLayout.LayoutParams layoutParams4 = (FrameLayout.LayoutParams) this.f1.getLayoutParams();
        layoutParams4.height = z2 ? -2 : pl.M(44.0f);
        this.f1.setLayoutParams(layoutParams4);
        this.f1.setMinimumHeight(z2 ? pl.M(44.0f) : 0);
        if (!z2) {
            U1(false);
            this.i1.setNewStyleDelegate(null);
            uvc uvcVar = this.S1;
            if (uvcVar != null) {
                this.f1.removeView(uvcVar);
                this.S1 = null;
                return;
            }
            return;
        }
        this.i1.setNewStyleDelegate(new hy1(this));
        if (this.S1 == null) {
            uvc uvcVar2 = new uvc(getContext(), this.K4, new iy1(this));
            this.S1 = uvcVar2;
            this.f1.addView(uvcVar2, j0f.d(-1, -2.0f, 80, 48.0f, 0.0f, 0.0f, 0.0f));
        }
        b2(false, false);
        U1(z);
        pl.r(scVar);
        pl.f3(scVar, 700L);
    }

    public final boolean r0() {
        dp3 dp3Var;
        vy1 vy1Var;
        if (this.d7) {
            return true;
        }
        if (!this.l1 || (dp3Var = this.j1) == null || !dp3Var.r() || this.u3) {
            return false;
        }
        return (!this.j1.s() || this.j1.r == 2) && (vy1Var = this.F0) != null && vy1Var.length() > 0;
    }

    public final void r1() {
        ow1 ow1Var = new ow1(this, (byte) 3);
        if (j7f.b(this.R, this.F3) || kh7.s1(this.R).V3.contains(Long.valueOf(this.F3))) {
            ow1Var.run();
            return;
        }
        rj.n(this.E3, kh7.s1(this.R).X1(Long.valueOf(this.F3)), new kk1(this, ow1Var, (byte) 24), new ow1(this, (byte) 4));
    }

    /* JADX WARN: Code restructure failed: missing block: B:91:0x01b2, code lost:
    
        if (android.text.TextUtils.isEmpty(r15 == null ? "" : pl.o1(r15.getTextToUse())) == false) goto L119;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void r2(boolean z) {
        xx1 xx1Var;
        if (this.L4) {
            bw1 bw1Var = this.E3;
            if (bw1Var != null && !bw1Var.f6) {
                z = false;
            }
            boolean J0 = J0();
            boolean z2 = this.V7 != 1 && this.F3 > 0;
            xx1 xx1Var2 = this.m2;
            boolean z3 = xx1Var2 != null && xx1Var2.getVisibility() == 0;
            if (!J0 && !this.e3 && this.c3 == null) {
                xx1 xx1Var3 = this.m2;
                if (xx1Var3 != null) {
                    xx1Var3.setVisibility(8);
                }
            } else if (this.c3 != null) {
                if (T0() && this.U2 == 1 && this.c3.is_persistent) {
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
                    this.m2.setContentDescription(ag6.M0(2131754914, "AccDescrBotKeyboard"));
                }
            } else if (z2) {
                xx1 xx1Var5 = this.m2;
                if (xx1Var5 != null) {
                    xx1Var5.setVisibility(8);
                }
            } else {
                W();
                this.J2.a(R.drawable.input_bot1, true);
                this.m2.setContentDescription(ag6.M0(2131754915, "AccDescrBotCommands"));
                this.m2.setVisibility(0);
            }
            if (z2) {
                X();
            }
            xx1 xx1Var6 = this.m2;
            boolean z4 = (xx1Var6 != null && xx1Var6.getVisibility() == 0) != z3;
            cq0 cq0Var = this.m0;
            byte b = 2;
            if (cq0Var != null) {
                boolean z5 = cq0Var.x;
                cq0Var.setWebView(this.V7 == 3);
                cq0 cq0Var2 = this.m0;
                String M0 = this.V7 == 2 ? ag6.M0(2131752864, null) : this.j0;
                if (M0 == null) {
                    cq0Var2.getClass();
                    M0 = ag6.M0(2131752864, null);
                }
                String str = cq0Var2.n;
                boolean z6 = str == null || !str.equals(M0);
                cq0Var2.n = M0;
                cq0Var2.r = null;
                cq0Var2.requestLayout();
                pl.V3(this.m0, z2, 0.5f, true, z);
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
                    pl.U3(this.m2, z7, 0.1f, true, 1.0f, true, new sw1(this, b));
                }
            }
            xx1 xx1Var8 = this.m2;
            if (xx1Var8 != null && xx1Var8.getVisibility() == 0) {
                vy1 vy1Var2 = this.F0;
            }
            b = this.m7;
            x2(b);
        }
    }

    public final void s(float f) {
        float i = Utilities.i((f - 0.1f) / 0.9f, 1.0f, 0.0f);
        this.n = S2(0.12f, 0.6f, f) * (this.B0 ? 0.5f : 1.0f);
        float i2 = Utilities.i(i, 1.0f, 0.0f) - 1.0f;
        this.h = pl.T1(0.55f, 1.0f, a10.x(i2, 1.1f, i2, (2.1f * i2 * i2 * i2) + 1.0f));
        v2();
        this.R0.setRotation((1.0f - j63.h.getInterpolation(i)) * (-20.0f));
    }

    public final void s0() {
        float f;
        ob2 F0;
        if (this.D2 != null) {
            if (k0() && this.u3) {
                RectF rectF = this.G4;
                if (!rectF.isEmpty() && this.D2.getHeight() > 0 && (F0 = F0()) != null) {
                    this.D2.getLocationInWindow(this.S7);
                    F0.getLocationInWindow(this.T7);
                    f = Math.min(0.0f, (((F0.getInputBubbleTop() + r3[1]) - pl.M(8.0f)) - pl.M(18.0f)) - (rectF.centerY() + (((r4[1] - this.D2.getTranslationY()) + this.c6) + this.d6)));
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

    public final boolean s1() {
        return this.W0 != null;
    }

    public final void s2() {
        int d;
        g96 g96Var;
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
            bua buaVar = this.b2;
            if (i > 0) {
                d = a10.d(childCount > 4 ? 12.0f : 0.0f, (buaVar.getMeasuredHeight() - i) - pl.M(8.0f), 0);
            } else {
                d = this.o0.c.size() > 4 ? a10.d(162.8f, buaVar.getMeasuredHeight(), 0) : a10.d((Math.max(1, Math.min(4, this.o0.c.size())) * 36) + 8, buaVar.getMeasuredHeight(), 0);
            }
            if (this.n0.c.getPaddingTop() != d) {
                this.n0.c.setTopGlowOffset(d);
                if (this.z7 == -1 && this.n0.getVisibility() == 0 && this.n0.c.getLayoutManager() != null && (K0 = (g96Var = (g96) this.n0.c.getLayoutManager()).K0()) >= 0 && (m = g96Var.m(K0)) != null) {
                    this.z7 = K0;
                    this.A7 = m.getTop() - this.n0.c.getPaddingTop();
                }
                this.n0.c.setPadding(0, d, 0, pl.M(8.0f));
            }
        }
    }

    public void setAdjustPanLayoutHelper(hb hbVar) {
        this.V = hbVar;
    }

    public void setAnimatedTop(int i) {
        this.I2 = i;
    }

    public void setBotInfo(lm6 lm6Var) {
        H1(lm6Var, true);
    }

    public void setBotWebViewButtonOffsetX(float f) {
        this.R0.setTranslationX(f);
        if (this.F0 != null) {
            this.H = f;
            z2();
        }
        this.g2.setTranslationX(this.E + this.y + f);
        this.c1.setTranslationX(f);
        xx1 xx1Var = this.m2;
        if (xx1Var != null) {
            xx1Var.setTranslationX(f);
        }
    }

    public void setButtons(e97 e97Var) {
        J1(e97Var, true, true);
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
        w2(false);
        if (this.Q2 != null) {
            Z(true);
            this.u2.setOnClickListener(new rw1(this, (byte) 8));
            this.u2.setContentDescription(ag6.M0(2131751311, null));
            this.u2.setVisibility(0);
            this.u2.setScaleX(0.1f);
            this.u2.setScaleY(0.1f);
            this.u2.setAlpha(0.0f);
            this.u2.animate().alpha(1.0f).scaleX(1.0f).scaleY(1.0f).setDuration(150L).setInterpolator(j63.f).start();
            this.d0 = kh7.s1(this.S.a).t1();
            vy1 vy1Var = this.F0;
            TextPaint paint = vy1Var != null ? vy1Var.getPaint() : null;
            if (paint == null) {
                paint = new TextPaint();
                paint.setTextSize(pl.M(18.0f));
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
            F1(false, false, false);
            getSendButtonInternal().setVisibility(8);
            setSlowModeButtonVisible(false);
            this.Q0.setVisibility(8);
            this.a1.setVisibility(8);
            zvb zvbVar = this.e2;
            if (zvbVar != null) {
                zvbVar.setVisibility(8);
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
            pl.f3(ow1Var, 600L);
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

    @Override // hmb
    public void setFieldText(CharSequence charSequence) {
        P1(charSequence, false);
    }

    public void setInAppInsetsController(zad zadVar) {
        this.J7 = zadVar;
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
        V1(charSequence, false);
    }

    public void setOverrideKeyboardAnimation(boolean z) {
        this.w = z;
    }

    public void setRichDraftPreview(TL_iv.RichMessage richMessage) {
        if (this.r2 == null) {
            return;
        }
        kh7.s1(this.R);
        boolean z = e21.a;
        this.t2 = richMessage;
        D2();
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
        zvb zvbVar;
        w02 w02Var2 = this.K7;
        if (w02Var2 != w02Var) {
            if (w02Var2 != null) {
                w02Var2.e(0, false, true);
            }
            this.K7 = w02Var;
            xx1 xx1Var = this.g2;
            if (xx1Var == null || (zvbVar = this.e2) == null || zvbVar.getVisibility() == 0) {
                return;
            }
            boolean z = w02Var != null && R0();
            boolean z2 = (w02Var == null || z) ? false : true;
            if (w02Var != null) {
                w02Var.e(0, z && !L2(), true);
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
        if (measuredWidth > pl.M(140.0f)) {
            measuredWidth = pl.M(140.0f);
        }
        this.k5 = (int) ((1.0f - this.X4) * (-measuredWidth));
        long uptimeMillis = SystemClock.uptimeMillis();
        long j = this.I5;
        long j2 = uptimeMillis - j;
        if (j != 0 && j2 <= 120) {
            if (j2 > 0) {
                float f2 = this.K5;
                this.K5 = tg4.A(1.0f, (float) Math.exp((-j2) / 20.0f), (((this.k5 - this.J5) * 1000.0f) / j2) - f2, f2);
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
        this.t6 = z;
        vy1 vy1Var = this.F0;
        if (vy1Var != null) {
            vy1Var.setEnabled(z);
        }
    }

    public void setVoiceDraft(nw6 nw6Var) {
        File file;
        String str;
        if (nw6Var != null) {
            boolean z = nw6Var.g;
            this.P = z;
            l lVar = this.D2;
            if (lVar != null) {
                lVar.E.f(1, z, true);
            }
            zz1 zz1Var = this.O3;
            TL_stories.StoryItem E0 = zz1Var != null ? zz1Var.E0() : null;
            MediaController z2 = MediaController.z();
            int i = this.R;
            long j = this.F3;
            e97 e97Var = this.I3;
            e97 threadMessage = getThreadMessage();
            vba vbaVar = null;
            int i2 = this.v3;
            bw1 bw1Var = this.E3;
            if (bw1Var != null) {
                vbaVar = bw1Var.X6();
            }
            long sendMonoForumPeerId = getSendMonoForumPeerId();
            qb7 sendMessageSuggestionParams = getSendMessageSuggestionParams();
            vq3 vq3Var = z2.N1;
            if (z2.I1) {
                s30 s30Var = z2.G1;
                if (s30Var != null && s30Var.b() && z2.g1 != null && (file = z2.k1) != null && (str = nw6Var.a) != null && str.equals(file.getAbsolutePath())) {
                    z2.h1 = i2;
                    z2.r1 = e97Var;
                    z2.s1 = threadMessage;
                    z2.t1 = E0;
                    z2.u1 = vbaVar;
                    z2.p1 = sendMonoForumPeerId;
                    z2.q1 = sendMessageSuggestionParams;
                    rt7.f(z2.i1).k(rt7.q2, new Object[0]);
                    rt7.f(z2.i1).k(rt7.t2, Integer.valueOf(z2.h1), z2.g1, z2.k1.getAbsolutePath(), Boolean.TRUE, Float.valueOf(nw6Var.h), Float.valueOf(nw6Var.i));
                    return;
                }
                if (!z2.a0()) {
                    return;
                }
            }
            z2.y0 = false;
            z2.b0(true);
            vq3Var.a(z2.M1);
            vq3Var.b(new pr6(z2, i2, nw6Var, i, j, sendMonoForumPeerId, sendMessageSuggestionParams, threadMessage, e97Var, E0));
        }
    }

    public final void t(iea ieaVar) {
        zz1 zz1Var = this.O3;
        if (zz1Var != null) {
            ieaVar.H = zz1Var.E0();
            ieaVar.J = this.O3.J();
        }
    }

    public final boolean t0() {
        if (!DictationAsr.M() || this.E3 == null || this.F0 == null) {
            return false;
        }
        if ((this.T2 && this.d1) || !this.z0 || this.l1) {
            return false;
        }
        return (dbf.a() && kh7.e1().getBoolean("design_voice_live_field", true)) ? false : true;
    }

    public boolean t1() {
        return true;
    }

    public final void t2(boolean z) {
        if (this.V7 != 1 && this.F3 > 0) {
            X();
        }
        cq0 cq0Var = this.m0;
        if (cq0Var != null) {
            cq0Var.setWebView(J0());
        }
        r2(z);
    }

    public final void u(float f) {
        this.U1 = f;
        oc9 oc9Var = this.i1;
        if (oc9Var != null) {
            oc9Var.setNewContentAlpha(1.0f);
            this.i1.setAlpha(Math.max(0.0f, 1.0f - (1.8f * f)));
            float T1 = pl.T1(1.0f, 0.94f, f);
            this.i1.setPivotX(pl.M(17.0f));
            this.i1.setPivotY(r4.getHeight() / 2.0f);
            this.i1.setScaleX(T1);
            this.i1.setScaleY(T1);
            this.i1.setTranslationX((-pl.M(20.0f)) * f);
            this.i1.setVisibility(f >= 1.0f ? 4 : 0);
        }
        uvc uvcVar = this.S1;
        if (uvcVar != null) {
            uvcVar.setModeProgress(f);
            this.S1.setVisibility(f <= 0.0f ? 8 : 0);
        }
    }

    public final boolean u0(TL_keyboard.KeyboardButtonProto keyboardButtonProto, e97 e97Var, e97 e97Var2, dr1 dr1Var) {
        bw1 bw1Var;
        int i;
        int i2 = 0;
        if (keyboardButtonProto != null && e97Var2 != null && ((bw1Var = this.E3) == null || bw1Var.g4 != 5)) {
            TL_keyboard.TL_inlineButtonTypeCopy tL_inlineButtonTypeCopy = (TL_keyboard.TL_inlineButtonTypeCopy) nob.a(keyboardButtonProto, TL_keyboard.TL_inlineButtonTypeCopy.class);
            TL_keyboard.TL_inlineButtonTypeUserProfile tL_inlineButtonTypeUserProfile = (TL_keyboard.TL_inlineButtonTypeUserProfile) nob.a(keyboardButtonProto, TL_keyboard.TL_inlineButtonTypeUserProfile.class);
            TL_keyboard.TL_buttonTypeRequestPeer tL_buttonTypeRequestPeer = (TL_keyboard.TL_buttonTypeRequestPeer) nob.a(keyboardButtonProto, TL_keyboard.TL_buttonTypeRequestPeer.class);
            TL_keyboard.TL_inlineButtonTypeSwitchInline tL_inlineButtonTypeSwitchInline = (TL_keyboard.TL_inlineButtonTypeSwitchInline) nob.a(keyboardButtonProto, TL_keyboard.TL_inlineButtonTypeSwitchInline.class);
            TL_keyboard.TL_inlineButtonTypeUrl tL_inlineButtonTypeUrl = (TL_keyboard.TL_inlineButtonTypeUrl) nob.a(keyboardButtonProto, TL_keyboard.TL_inlineButtonTypeUrl.class);
            if (tL_inlineButtonTypeCopy != null) {
                pl.g(tL_inlineButtonTypeCopy.copy_text);
                c41.b0(bw1Var).i(ag6.a0(null, null, 2131750841, tL_inlineButtonTypeCopy.copy_text)).k(true);
                return true;
            }
            if (keyboardButtonProto instanceof TL_keyboard.TL_keyboardButton) {
                TL_keyboard.TL_keyboardButton tL_keyboardButton = (TL_keyboard.TL_keyboardButton) keyboardButtonProto;
                if (tL_keyboardButton.type instanceof TL_keyboard.TL_buttonTypeDefault) {
                    iea b = iea.b(tL_keyboardButton.text, this.F3, e97Var, getThreadMessage(), null, false, null, null, null, true, 0, 0, null, false);
                    b.K = bw1Var != null ? bw1Var.X6() : null;
                    b.O = this.p7;
                    this.p7 = 0L;
                    this.K0.setEffect(0L);
                    kea.B(this.R).q0(b);
                    return true;
                }
            }
            Activity activity = this.D3;
            if (tL_inlineButtonTypeUrl != null) {
                if (l11.A(tL_inlineButtonTypeUrl.url)) {
                    l11.s(activity, Uri.parse(tL_inlineButtonTypeUrl.url), true, true, dr1Var);
                    return true;
                }
                rj.o0(this.E3, tL_inlineButtonTypeUrl.url, false, true, true, false, dr1Var, null, this.K4);
                return true;
            }
            if (nob.c(keyboardButtonProto, TL_keyboard.TL_buttonTypeRequestPhone.class)) {
                bw1Var.Tb(2, e97Var2);
                return true;
            }
            if (!nob.c(keyboardButtonProto, TL_keyboard.TL_buttonTypeRequestPoll.class)) {
                if (nob.b(keyboardButtonProto)) {
                    TLRPC.Message message = e97Var2.k;
                    long j = message.via_bot_id;
                    if (j == 0) {
                        j = message.from_id.user_id;
                    }
                    long j2 = j;
                    mz1 mz1Var = new mz1(this, e97Var2, j2, keyboardButtonProto, e97Var, kh7.s1(this.R).X1(Long.valueOf(j)));
                    if (j7f.b(this.R, j2) || kh7.s1(this.R).V3.contains(Long.valueOf(j2))) {
                        mz1Var.run();
                        return true;
                    }
                    rj.n(bw1Var, kh7.s1(this.R).X1(Long.valueOf(this.F3)), new kg2((Object) this, (Object) mz1Var, j2, (byte) 16), null);
                    return true;
                }
                if (nob.c(keyboardButtonProto, TL_keyboard.TL_buttonTypeRequestGeoLocation.class)) {
                    AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(activity);
                    String M0 = ag6.M0(2131745095, "ShareYouLocationTitle");
                    qd qdVar = alertDialog$Builder.a;
                    qdVar.S = M0;
                    qdVar.U = ag6.M0(2131745097, "ShareYouLocationInfo");
                    alertDialog$Builder.j(ag6.M0(2131747505, "OK"), new qe((Object) this, (Object) e97Var2, (Object) keyboardButtonProto, (byte) 17));
                    alertDialog$Builder.g(ag6.M0(2131752562, "Cancel"), null);
                    bw1Var.showDialog(qdVar);
                    return true;
                }
                if (nob.c(keyboardButtonProto, TL_keyboard.TL_inlineButtonTypeCallback.class) || nob.c(keyboardButtonProto, TL_keyboard.TL_inlineButtonTypeGame.class) || nob.c(keyboardButtonProto, TL_keyboard.TL_inlineButtonTypeBuy.class) || nob.c(keyboardButtonProto, TL_keyboard.TL_inlineButtonTypeUrlAuth.class)) {
                    kea.B(this.R).m0(true, e97Var2, keyboardButtonProto, null, null, bw1Var);
                    return true;
                }
                if (tL_inlineButtonTypeSwitchInline != null) {
                    if (!bw1Var.Ua(tL_inlineButtonTypeSwitchInline)) {
                        if (!tL_inlineButtonTypeSwitchInline.same_peer) {
                            Bundle j3 = tg4.j(1, "onlySelect", "dialogsType", true);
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
                            rl3Var.E2 = new qe((Object) this, (Object) e97Var2, (Object) tL_inlineButtonTypeSwitchInline, (byte) 18);
                            bw1Var.presentFragment(rl3Var);
                            return true;
                        }
                        TLRPC.Message message2 = e97Var2.k;
                        long j4 = message2.from_id.user_id;
                        long j5 = message2.via_bot_id;
                        if (j5 != 0) {
                            j4 = j5;
                        }
                        TLRPC.User X1 = kh7.s1(this.S.a).X1(Long.valueOf(j4));
                        if (X1 != null) {
                            setFieldText("@" + bjc.p(X1) + " " + tL_inlineButtonTypeSwitchInline.query);
                            return true;
                        }
                    }
                } else if (tL_inlineButtonTypeUserProfile != null) {
                    if (kh7.s1(this.R).X1(Long.valueOf(tL_inlineButtonTypeUserProfile.user_id)) != null) {
                        Bundle bundle = new Bundle();
                        bundle.putLong("user_id", tL_inlineButtonTypeUserProfile.user_id);
                        bw1Var.presentFragment(new ProfileActivity(bundle, null));
                        return true;
                    }
                } else if (tL_buttonTypeRequestPeer != null) {
                    TLRPC.RequestPeerType requestPeerType = tL_buttonTypeRequestPeer.peer_type;
                    if (requestPeerType == null || e97Var2.k == null) {
                        ef4.d("button.peer_type is null");
                    } else {
                        if (!(requestPeerType instanceof TLRPC.TL_requestPeerTypeCreateBot)) {
                            if ((requestPeerType instanceof TLRPC.TL_requestPeerTypeUser) && (i = tL_buttonTypeRequestPeer.max_quantity) > 1) {
                                TLRPC.TL_requestPeerTypeUser tL_requestPeerTypeUser = (TLRPC.TL_requestPeerTypeUser) requestPeerType;
                                Boolean bool = tL_requestPeerTypeUser.bot;
                                Boolean bool2 = tL_requestPeerTypeUser.premium;
                                qw1 qw1Var = new qw1(this, e97Var2, tL_buttonTypeRequestPeer);
                                cn7 cn7Var = cn7.l2;
                                org.telegram.ui.ActionBar.e Q = LaunchActivity.Q();
                                if (Q == null || cn7.l2 != null) {
                                    return false;
                                }
                                cn7 cn7Var2 = new cn7(Q, i, bool, bool2, qw1Var);
                                cn7Var2.show();
                                cn7.l2 = cn7Var2;
                                return false;
                            }
                            Bundle j6 = tg4.j(15, "onlySelect", "dialogsType", true);
                            TLRPC.Message message3 = e97Var2.k;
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
                                ef4.g(e, true);
                            }
                            rl3 rl3Var2 = new rl3(j6);
                            rl3Var2.E2 = new qw1(this, e97Var2, tL_buttonTypeRequestPeer);
                            bw1Var.presentFragment(rl3Var2);
                            return false;
                        }
                        TLRPC.User h = getParentFragment() != null ? getParentFragment().h() : kh7.s1(this.R).X1(Long.valueOf(this.F3));
                        if (h != null) {
                            p23.e(getContext(), this.R, h, (TLRPC.TL_requestPeerTypeCreateBot) tL_buttonTypeRequestPeer.peer_type, false, new jv0(this, e97Var2, tL_buttonTypeRequestPeer, h), this.K4, null);
                            return false;
                        }
                    }
                }
                return true;
            }
            TL_keyboard.TL_buttonTypeRequestPoll tL_buttonTypeRequestPoll = (TL_keyboard.TL_buttonTypeRequestPoll) nob.a(keyboardButtonProto, TL_keyboard.TL_buttonTypeRequestPoll.class);
            Boolean valueOf = (tL_buttonTypeRequestPoll.flags & 1) != 0 ? Boolean.valueOf(tL_buttonTypeRequestPoll.quiz) : null;
            bw1Var.ma();
            e51 e51Var = bw1Var.Y1;
            if (e51Var != null) {
                e51Var.b2 = false;
                e51Var.B2.setVisibility(8);
                e51Var.f1(false, valueOf);
                return false;
            }
        }
        return false;
    }

    public final boolean u1() {
        if (this.l7 == 0) {
            return false;
        }
        if (SystemClock.uptimeMillis() < this.l7) {
            return true;
        }
        this.l7 = 0L;
        return false;
    }

    public final void u2() {
        vy1 vy1Var = this.F0;
        boolean z = false;
        c2((vy1Var == null || vy1Var.getLineCount() <= 2 || this.F0.getText() == null || TextUtils.isEmpty(this.F0.getText().toString().trim())) ? false : true);
        vy1 vy1Var2 = this.F0;
        if (vy1Var2 != null && vy1Var2.getLineCount() > 2 && this.F0.getText() != null && !TextUtils.isEmpty(this.F0.getText().toString().trim())) {
            z = true;
        }
        j2(z);
    }

    @Override // evb
    public final void updateColors() {
        TextPaint textPaint;
        hvb hvbVar = this.K4;
        try {
            vy1 vy1Var = this.F0;
            if (vy1Var != null) {
                jwb.l(vy1Var, 34, lvb.Me, hvbVar);
                jwb.v(this.F0, lvb.Ne, hvbVar);
                jwb.y(this.F0, lvb.mg, hvbVar);
            }
            Paint paint = this.F2;
            if (paint != null) {
                paint.setColor(I0(lvb.Sf));
            }
            d02 d02Var = this.G0;
            if (d02Var != null) {
                ((gta) d02Var.c).setTextColor(I0(lvb.Nl));
                d02Var.invalidate();
            }
            AnimatedArrowDrawable animatedArrowDrawable = this.u4;
            if (animatedArrowDrawable != null) {
                animatedArrowDrawable.a.setColor(I0(lvb.Nl));
                animatedArrowDrawable.invalidateSelf();
            }
            dy1 dy1Var = this.K0;
            if (dy1Var != null && this.L0 != 0 && dy1Var.getBackground() != null) {
                int I0 = I0((this.H0 != Integer.MAX_VALUE || Y0()) ? lvb.Pe : lvb.Nl);
                if (I0 != this.L0) {
                    this.L0 = I0;
                    lvb.F1(dy1Var.getBackground(), Color.argb(24, Color.red(I0), Color.green(I0), Color.blue(I0)), true);
                }
            }
        } catch (Exception e) {
            ef4.g(e, true);
        }
        L();
        dp3 dp3Var = this.j1;
        if (dp3Var != null) {
            dp3Var.P();
        }
        C2();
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
            textPaint.setColor(f02Var.J.I0(lvb.G6));
        }
        ioc iocVar = this.g1;
        if (iocVar != null) {
            iocVar.e.setColor(lvb.w0(null, lvb.a7, false));
            iocVar.M = 0;
            goc gocVar = iocVar.Q;
            if (gocVar != null) {
                gocVar.b();
            }
        }
        NumberTextView numberTextView = this.c0;
        if (numberTextView != null && this.F0 != null) {
            if (this.e0 - this.d0 < 0) {
                numberTextView.setTextColor(I0(lvb.p7));
            } else {
                numberTextView.setTextColor(I0(lvb.y6));
            }
        }
        I0(lvb.Tf);
        sy1 sy1Var = this.n0;
        if (sy1Var != null) {
            sy1Var.d.setColor(lvb.w0(null, lvb.zj, false));
            hm0 hm0Var = sy1Var.r;
            if (hm0Var != null) {
                hm0Var.updateColors();
            }
            sy1Var.invalidate();
        }
        lz1 lz1Var = this.w2;
        if (lz1Var != null) {
            lz1Var.c();
        }
        int I02 = this.b1 ? I0(lvb.Nl) : -1;
        by1 by1Var = this.c1;
        if (by1Var != null && (!this.v7 || I02 != this.t7)) {
            this.v7 = true;
            this.t7 = I02;
            by1Var.setColorFilter(new PorterDuffColorFilter(I02, PorterDuff.Mode.SRC_IN));
        }
        int I03 = I0(lvb.i6);
        if (this.w7 && I03 == this.u7) {
            return;
        }
        this.w7 = true;
        this.u7 = I03;
        vx1 vx1Var = this.R0;
        if (vx1Var != null) {
            vx1Var.setBackground(lvb.f0(I03, 1, -1));
        }
        ImageView imageView = this.S0;
        if (imageView != null) {
            float M = pl.M(19.0f);
            int M2 = pl.M(1.0f);
            int M3 = pl.M(3.0f);
            imageView.setBackground(lvb.W(M, I03, M2, M3, M2, M3));
        }
    }

    public boolean v() {
        return false;
    }

    public final void v0() {
        i97 i97Var;
        qb7 b;
        TLRPC.Chat chat;
        int i;
        qb7 b2;
        e97 e97Var = this.O2;
        if (e97Var != null) {
            boolean q5 = e97Var.q5();
            bw1 bw1Var = this.E3;
            if (q5 && !ne2.z(this.R, 24, e97.B0(this.O2.k))) {
                if (bw1Var == null || (b2 = bw1Var.y5) == null) {
                    b2 = qb7.b(this.O2.k.suggested_post);
                }
                if (!o4b.R(this.R, b2.a)) {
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
                    pl.C3(3.5f, numberTextView, null);
                    try {
                        this.c0.performHapticFeedback(3, 2);
                    } catch (Exception unused) {
                    }
                }
                if (kh7.s1(this.R).N3() || kh7.s1(this.R).n4.s1.f() <= this.e0) {
                    return;
                }
                e2();
                return;
            }
            byte b3 = 0;
            if (this.G2 != 0) {
                Y1(0, true);
                this.V0.r(false);
                if (this.o4) {
                    Z1(false, true, false, true);
                    this.a4 = true;
                    pl.f3(new ow1(this, b3), 200L);
                }
            }
            vy1 vy1Var = this.F0;
            CharSequence textToUse = vy1Var == null ? "" : vy1Var.getTextToUse();
            e97 e97Var2 = this.O2;
            if (e97Var2 == null || e97Var2.D != 19) {
                textToUse = pl.o1(textToUse);
            }
            CharSequence[] charSequenceArr = {textToUse};
            if (TextUtils.isEmpty(charSequenceArr[0])) {
                TLRPC.MessageMedia messageMedia = this.O2.k.media;
                if ((messageMedia instanceof TLRPC.TL_messageMediaWebPage) || (messageMedia instanceof TLRPC.TL_messageMediaEmpty) || messageMedia == null) {
                    pl.C3(-3.0f, this.F0, null);
                    wx0.E.a();
                    return;
                }
            }
            ArrayList Y = sw6.d0(this.R).Y(charSequenceArr, n2(), true);
            if (!TextUtils.equals(charSequenceArr[0], this.O2.v) || ((Y != null && !Y.isEmpty()) || !this.O2.k.entities.isEmpty() || (this.O2.k.media instanceof TLRPC.TL_messageMediaWebPage))) {
                e97 e97Var3 = this.O2;
                e97Var3.y1 = charSequenceArr[0];
                e97Var3.z1 = Y;
                e97Var3.A1 = this.N3;
                if (bw1Var != null && (chat = bw1Var.e) != null && (((i = e97Var3.D) == 0 || i == 19) && !ne2.m(chat))) {
                    e97 e97Var4 = this.O2;
                    e97Var4.A1 = false;
                    TLRPC.Message message = e97Var4.k;
                    message.flags &= -513;
                    message.media = null;
                } else if (bw1Var == null || (i97Var = bw1Var.x5) == null) {
                    e97 e97Var5 = this.O2;
                    e97Var5.A1 = false;
                    int i2 = e97Var5.D;
                    if (i2 == 0 || i2 == 19) {
                        TLRPC.Message message2 = e97Var5.k;
                        message2.flags |= 512;
                        message2.media = new TLRPC.TL_messageMediaEmpty();
                    }
                } else {
                    if (bw1Var.Y5 instanceof TLRPC.TL_webPagePending) {
                        e97 e97Var6 = this.O2;
                        e97Var6.A1 = false;
                        int i3 = e97Var6.D;
                        if (i3 == 0 || i3 == 19) {
                            e97Var6.k.media = new TLRPC.TL_messageMediaEmpty();
                            this.O2.k.flags |= 512;
                        }
                    } else {
                        TLRPC.WebPage webPage = i97Var.v;
                        e97 e97Var7 = this.O2;
                        if (webPage != null) {
                            e97Var7.A1 = false;
                            TLRPC.Message message3 = e97Var7.k;
                            message3.flags |= 512;
                            message3.media = new TLRPC.TL_messageMediaWebPage();
                            this.O2.k.media.webpage = bw1Var.x5.v;
                        } else {
                            e97Var7.A1 = false;
                            int i4 = e97Var7.D;
                            if (i4 == 0 || i4 == 19) {
                                TLRPC.Message message4 = e97Var7.k;
                                message4.flags |= 512;
                                message4.media = new TLRPC.TL_messageMediaEmpty();
                            }
                        }
                    }
                    TLRPC.Message message5 = this.O2.k;
                    i97 i97Var2 = bw1Var.x5;
                    message5.invert_media = i97Var2.r;
                    if (i97Var2.o) {
                        TLRPC.MessageMedia messageMedia2 = message5.media;
                        if (messageMedia2 instanceof TLRPC.TL_messageMediaWebPage) {
                            boolean z = i97Var2.q;
                            messageMedia2.force_small_media = z;
                            messageMedia2.force_large_media = !z;
                        }
                    }
                }
                if (this.O2.q5()) {
                    iea a = iea.a(e97.B0(this.O2.k), this.O2.y1.toString());
                    if (bw1Var == null || (b = bw1Var.y5) == null) {
                        b = qb7.b(this.O2.k.suggested_post);
                    }
                    a.T = b;
                    a.R = uh3.n(this.O2.k.saved_peer_id);
                    a.G = this.O2.u2();
                    e97 e97Var8 = this.O2;
                    a.r = e97Var8;
                    a.D = e97Var8;
                    boolean z2 = e97Var8.F0() instanceof TLRPC.TL_document;
                    e97 e97Var9 = this.O2;
                    if (z2) {
                        a.g = (TLRPC.TL_document) e97Var9.F0();
                        a.b = a.a;
                        a.a = null;
                    } else {
                        TLRPC.MessageMedia messageMedia3 = e97Var9.k.media;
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
                    kea.B(this.R).q0(a);
                } else {
                    kea B = kea.B(this.R);
                    e97 e97Var10 = this.O2;
                    B.s(e97Var10, null, null, null, null, null, null, null, false, e97Var10.u2(), null);
                }
            }
            M1(null, null, false);
        }
    }

    public final void v1(ok5 ok5Var) {
        float f;
        dy1 dy1Var = this.K0;
        if (dy1Var == null || getWidth() == 0) {
            return;
        }
        vy1 vy1Var = this.F0;
        Editable text = vy1Var != null ? vy1Var.getText() : null;
        if (text == null || TextUtils.isEmpty(text.toString().trim())) {
            if (ok5Var.W) {
                ok5Var.f(true);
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
        float M = ((iArr[1] - r1[1]) + f) - pl.M(5.0f);
        int max = Math.max(0, Math.min(pl.M(8.0f), (int) Math.floor((getWidth() - f3) - pl.M(28.0f))));
        if (ok5Var.getPaddingRight() != max) {
            ok5Var.setPadding(pl.M(8.0f), 0, max, 0);
        }
        ok5Var.p(1.0f, -((getWidth() - max) - f3));
        float M2 = M - pl.M(200.0f);
        if (Math.abs(ok5Var.getTranslationY() - M2) > 0.5f) {
            ok5Var.setTranslationY(M2);
        }
    }

    public final void v2() {
        float f = (1.0f - this.A1) * this.y1;
        float T1 = f > 0.0f ? pl.T1(1.0f, 0.6f, f) : 1.0f;
        float f2 = this.r * this.h * T1;
        vx1 vx1Var = this.R0;
        vx1Var.setScaleX(f2);
        vx1Var.setScaleY(this.r * this.h * T1);
        vx1Var.setAlpha((1.0f - f) * this.s * this.n);
    }

    public final void w() {
        if (this.V0.getParent() == null) {
            zad zadVar = this.J7;
            ViewGroup viewGroup = this.c2;
            oz1 oz1Var = this.V0;
            if (zadVar == null) {
                viewGroup.addView(oz1Var);
            } else {
                viewGroup.addView(oz1Var, j0f.c(-1.0f, -1));
            }
        }
    }

    public final void w0(Canvas canvas, boolean z) {
        if (this.j6) {
            int A = (int) tg4.A(1.0f, this.n6, lvb.i3.getIntrinsicHeight(), this.I2);
            View view = this.v2;
            if (view != null && view.getVisibility() == 0) {
                A = (int) (((1.0f - getTopViewEnterProgress()) * this.v2.getLayoutParams().height) + A);
            }
            int intrinsicHeight = lvb.i3.getIntrinsicHeight() + A;
            if (z) {
                lvb.i3.setAlpha((int) (this.n6 * 255.0f));
                lvb.i3.setBounds(0, A, getMeasuredWidth(), intrinsicHeight);
                lvb.i3.draw(canvas);
            }
            if (!this.i6) {
                float f = intrinsicHeight;
                float width = getWidth();
                float height = getHeight();
                hvb hvbVar = this.K4;
                Paint e = hvbVar != null ? hvbVar.e("paintChatComposeBackground") : null;
                if (e == null) {
                    e = lvb.T0("paintChatComposeBackground");
                }
                canvas.drawRect(0.0f, f, width, height, e);
                return;
            }
            int I0 = I0(lvb.Je);
            Paint paint = this.m6;
            paint.setColor(I0);
            if (!tla.f() || this.b2 == null) {
                canvas.drawRect(0.0f, intrinsicHeight, getWidth(), getHeight(), paint);
            } else {
                this.o6.set(0, intrinsicHeight, getWidth(), getHeight());
                this.b2.I(canvas, getTop(), this.o6, paint, false);
            }
        }
    }

    public final void w1() {
        zvb zvbVar = this.e2;
        if (zvbVar != null) {
            boolean z = this.F < 0.05f || zvbVar.getVisibility() != 0 || zvbVar.getAlpha() < 0.05f;
            if (z && this.F >= 0.05f) {
                this.F = 0.0f;
                q2();
            }
            if (z && this.y > pl.M(8.0f)) {
                this.y = pl.M(8.0f);
                q2();
            }
            if (z) {
                zvbVar.setPivotX(zvbVar.getWidth());
                zvbVar.setPivotY(zvbVar.getHeight() / 2.0f);
                zvbVar.setScaleX(0.88f);
                zvbVar.setScaleY(0.88f);
            }
        }
    }

    public final void w2(boolean z) {
        boolean z2;
        boolean z3;
        String str;
        TLRPC.TL_forumTopic tL_forumTopic;
        String str2;
        e97 e97Var;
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
                tv3 tv3Var = vy1Var2.v0;
                if (tv3Var != null) {
                    if (!ag6.a0 && z) {
                        z4 = true;
                    }
                    tv3Var.t(str3, z4, true);
                    return;
                }
                return;
            }
            if (!this.A0 && !S0()) {
                SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder(" d ".concat(ag6.M0(2131746895, "PlainTextRestrictedHint")));
                spannableStringBuilder.setSpan(new no2(R.drawable.msg_mini_lock3, 0), 1, 2, 0);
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
            bw1 bw1Var = this.E3;
            boolean z5 = bw1Var != null && bw1Var.g4 == 8 && bw1Var.i4;
            long M1 = bw1Var != null ? bw1Var.getMessagesController().M1(bw1Var.a()) : 0L;
            if (M1 > 0) {
                M1 *= getMessagesCount();
            }
            int i2 = bw1Var != null ? bw1Var.g4 : -1;
            if (i2 == 9) {
                this.F0.setHintText(ag6.M0(2131742394, null));
                return;
            }
            if (i2 == 5) {
                if ("hello".equalsIgnoreCase(bw1Var.f4)) {
                    this.F0.setHintText(ag6.M0(2131752740, null));
                    return;
                }
                boolean equalsIgnoreCase = "away".equalsIgnoreCase(bw1Var.f4);
                vy1 vy1Var3 = this.F0;
                if (equalsIgnoreCase) {
                    vy1Var3.setHintText(ag6.M0(2131752809, null));
                    return;
                } else {
                    vy1Var3.setHintText(ag6.M0(2131752645, null));
                    return;
                }
            }
            no2[] no2VarArr = this.k7;
            if (z5) {
                this.F0.setHintText(M1 > 0 ? t6b.T0(ag6.a0(null, null, 2131743997, ag6.E((int) M1, ','), no2VarArr)) : ag6.a0(null, null, 2131743998, new Object[0]));
                no2 no2Var = no2VarArr[0];
                if (no2Var != null) {
                    no2Var.H = 0.9f;
                    return;
                }
                return;
            }
            if (this.Q2 != null) {
                this.F0.setHintText(ag6.M0(2131752679, null));
                return;
            }
            e97 e97Var2 = this.I3;
            if (e97Var2 != null && (replyMarkup2 = e97Var2.k.reply_markup) != null && !TextUtils.isEmpty(replyMarkup2.placeholder)) {
                this.F0.s(this.I3.k.reply_markup.placeholder, z);
                return;
            }
            if (this.O2 != null) {
                this.F0.setHintText(this.P2 ? ag6.M0(2131752534, null) : ag6.M0(2131743524, null));
                return;
            }
            if (M1 > 0) {
                this.F0.setHintText(t6b.Z0(false, ag6.a0(null, null, 2131743522, ag6.E((int) M1, ',')), no2VarArr));
                no2 no2Var2 = no2VarArr[0];
                if (no2Var2 != null) {
                    no2Var2.H = 0.9f;
                    return;
                }
                return;
            }
            if (this.Y0 && (e97Var = this.b3) != null && (replyMarkup = e97Var.k.reply_markup) != null && !TextUtils.isEmpty(replyMarkup.placeholder)) {
                this.F0.s(this.b3.k.reply_markup.placeholder, z);
                return;
            }
            if (bw1Var != null && bw1Var.U7()) {
                e97 e97Var3 = this.J3;
                if (e97Var3 != null && (tL_forumTopic = e97Var3.j1) != null && (str2 = tL_forumTopic.title) != null) {
                    this.F0.s(ag6.a0(null, null, 2131743521, str2), z);
                    return;
                }
                TLRPC.TL_forumTopic f = kh7.s1(this.R).j4.f(bw1Var.e.id, 1L);
                if (f == null || (str = f.title) == null) {
                    this.F0.s(ag6.M0(2131743524, null), z);
                    return;
                } else {
                    this.F0.s(ag6.a0(null, null, 2131743521, str), z);
                    return;
                }
            }
            if (uh3.y(this.F3)) {
                TLRPC.Chat M0 = kh7.s1(this.S.a).M0(Long.valueOf(-this.F3));
                TLRPC.ChatFull N0 = kh7.s1(this.S.a).N0(-this.F3);
                z3 = ne2.V(M0);
                z2 = !z3 && ne2.M(M0, N0, false) == (-this.F3);
            } else {
                z2 = false;
                z3 = false;
            }
            if (z2) {
                this.F0.setHintText(ag6.M0(2131745310, "SendAnonymously"));
                return;
            }
            TLRPC.User X1 = kh7.s1(this.S.a).X1(Long.valueOf(this.F3));
            if (X1 != null && X1.bot_forum_view && !X1.bot_forum_can_manage_topics && bw1Var != null && !bw1Var.x4) {
                this.F0.setHintText(ag6.M0(2131745305, null));
                return;
            }
            if (bw1Var != null && bw1Var.j8() && !bw1Var.x4) {
                boolean z6 = bw1Var.m4 != null && bw1Var.v4;
                vy1 vy1Var4 = this.F0;
                if (z6) {
                    vy1Var4.setHintText(ag6.M0(2131751962, null));
                    return;
                } else {
                    vy1Var4.setHintText(ag6.M0(2131745935, "Reply"));
                    return;
                }
            }
            if (!z3) {
                this.F0.setHintText(ag6.M0(2131743524, null));
                return;
            }
            boolean z7 = this.V2;
            vy1 vy1Var5 = this.F0;
            if (z7) {
                vy1Var5.s(ag6.M0(2131752249, "ChannelSilentBroadcast"), z);
            } else {
                vy1Var5.s(ag6.M0(2131752413, "ChannelBroadcast"), z);
            }
        }
    }

    public final boolean x(boolean z) {
        return SystemClock.uptimeMillis() < this.C7 || z || this.Q3 != null || W0() || L2();
    }

    public final boolean x0(Canvas canvas, xjc xjcVar) {
        float f;
        float f2;
        float f3;
        float f4;
        float d = this.H7.d(this.F0.canScrollVertically(-1));
        float d2 = this.I7.d(this.F0.canScrollVertically(1));
        if (d <= 0.0f && d2 <= 0.0f) {
            return ((Boolean) xjcVar.run()).booleanValue();
        }
        canvas.saveLayerAlpha(0.0f, 0.0f, this.F0.getX() + this.F0.getMeasuredWidth() + pl.M(5.0f), this.F0.getY() + this.F0.getMeasuredHeight() + pl.M(2.0f), rt7.d4, 31);
        boolean booleanValue = ((Boolean) xjcVar.run()).booleanValue();
        canvas.save();
        LinearGradient linearGradient = this.F7;
        Paint paint = this.E7;
        Matrix matrix = this.G7;
        if (d > 0.0f) {
            RectF rectF = pl.P;
            f3 = 255.0f;
            f4 = 16.0f;
            f = 0.0f;
            f2 = 5.0f;
            rectF.set(this.F0.getX() - pl.M(5.0f), (this.F0.getY() + this.I2) - 1.0f, this.F0.getX() + this.F0.getMeasuredWidth() + pl.M(5.0f), this.F0.getY() + this.I2 + pl.M(13.0f));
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
            RectF rectF2 = pl.P;
            rectF2.set(this.F0.getX() - pl.M(f2), (this.F0.getY() + this.F0.getMeasuredHeight()) - pl.M(15.0f), this.F0.getX() + this.F0.getMeasuredWidth() + pl.M(f2), this.F0.getY() + this.F0.getMeasuredHeight() + pl.M(2.0f) + 1.0f);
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
                ux3.m(spannableStringBuilder, this.F0.getPaint().getFontMetricsInt(), false, null, 0);
            }
            this.F0.setText(spannableStringBuilder);
            this.F0.setSelection(i + charSequence.length());
        } catch (Exception e) {
            ef4.g(e, true);
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final void x2(int i) {
        ImageView imageView;
        ey1 ey1Var;
        int M;
        ey1 ey1Var2;
        xx1 xx1Var;
        dp3 dp3Var;
        int M2;
        a aVar;
        this.m7 = i;
        if (this.F0 != null) {
            e97 e97Var = this.O2;
            if (e97Var == null || e97Var.q5()) {
                FrameLayout.LayoutParams layoutParams = (FrameLayout.LayoutParams) this.F0.getLayoutParams();
                int i2 = layoutParams.rightMargin;
                boolean z = this.l6;
                dy1 dy1Var = this.K0;
                if (z && this.U7) {
                    layoutParams.rightMargin = Math.max(0, dy1Var.l() - pl.M(44.0f)) + pl.M(this.m5 ? 50.0f : 2.0f);
                } else if ((i == 1 || i == 2) && !(this.l1 && (dp3Var = this.j1) != null && dp3Var.r())) {
                    xx1 xx1Var2 = this.m2;
                    if (xx1Var2 == null || xx1Var2.getVisibility() != 0 || (ey1Var2 = this.y2) == null || ey1Var2.getVisibility() != 0 || (xx1Var = this.g2) == null || xx1Var.getVisibility() != 0) {
                        xx1 xx1Var3 = this.m2;
                        if ((xx1Var3 == null || xx1Var3.getVisibility() != 0) && (((imageView = this.x2) == null || imageView.getVisibility() != 0) && ((ey1Var = this.y2) == null || ey1Var.getTag() == null))) {
                            M = pl.M(50.0f);
                            layoutParams.rightMargin = M;
                        } else {
                            M = pl.M(98.0f);
                            layoutParams.rightMargin = M;
                        }
                    } else {
                        M = pl.M(146.0f);
                        layoutParams.rightMargin = M;
                    }
                    if (this.m5) {
                        layoutParams.rightMargin = pl.M(48.0f) + M;
                    }
                } else {
                    ey1 ey1Var3 = this.y2;
                    if (ey1Var3 == null || ey1Var3.getTag() == null) {
                        layoutParams.rightMargin = pl.M(2.0f);
                    } else {
                        layoutParams.rightMargin = pl.M(50.0f);
                    }
                }
                if (k0() && this.u3) {
                    vy1 vy1Var = this.F0;
                    View view = vy1Var == null ? null : (View) vy1Var.getParent();
                    if (view == null || view.getWidth() == 0 || (aVar = this.a1) == null || aVar.getWidth() == 0) {
                        M2 = pl.M(28.0f);
                    } else {
                        tx1 tx1Var = this.p2;
                        if (tx1Var != null && tx1Var.getWidth() > 0 && view.getParent() == tx1Var.getParent() && aVar.getParent() == tx1Var) {
                            M2 = Math.max(pl.M(2.0f), Math.round((view.getWidth() + view.getLeft()) - ((((aVar.getWidth() / 2.0f) + (aVar.getLeft() + tx1Var.getLeft())) - pl.O(41.0f)) - pl.M(8.0f))));
                        } else if (view.isAttachedToWindow() && aVar.isAttachedToWindow()) {
                            view.getLocationInWindow(new int[2]);
                            aVar.getLocationInWindow(new int[2]);
                            M2 = Math.max(pl.M(2.0f), Math.round((view.getWidth() + r2[0]) - ((((aVar.getWidth() / 2.0f) + (r3[0] - aVar.getTranslationX())) - pl.O(41.0f)) - pl.M(8.0f))));
                        } else {
                            M2 = pl.M(28.0f);
                        }
                    }
                    layoutParams.rightMargin = M2;
                }
                layoutParams.rightMargin = Math.max(layoutParams.rightMargin, Math.max(0, dy1Var.l() - pl.M(44.0f)));
                dy1 dy1Var2 = this.u2;
                if (dy1Var2 != null && dy1Var2.getVisibility() == 0) {
                    layoutParams.rightMargin = Math.max(layoutParams.rightMargin, Math.max(0, this.u2.l() - pl.M(44.0f)));
                }
                if (i2 != layoutParams.rightMargin) {
                    this.F0.setLayoutParams(layoutParams);
                }
                tx1 tx1Var2 = this.f1;
                if (tx1Var2 != null) {
                    FrameLayout.LayoutParams layoutParams2 = (FrameLayout.LayoutParams) tx1Var2.getLayoutParams();
                    layoutParams2.rightMargin = this.O2 == null ? a10.d(44.0f, dy1Var.l(), 0) : 0;
                    this.f1.setLayoutParams(layoutParams2);
                }
            }
        }
    }

    public final AnimatorSet y() {
        AnimatorSet animatorSet = new AnimatorSet();
        zvb zvbVar = this.e2;
        animatorSet.playTogether(ObjectAnimator.ofFloat(zvbVar, (Property<zvb, Float>) View.SCALE_X, 1.0f), ObjectAnimator.ofFloat(zvbVar, (Property<zvb, Float>) View.SCALE_Y, 1.0f));
        return animatorSet;
    }

    /* JADX WARN: Removed duplicated region for block: B:41:0x01f9  */
    /* JADX WARN: Removed duplicated region for block: B:43:0x0238  */
    /* JADX WARN: Removed duplicated region for block: B:46:0x023b  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void y0(FrameLayout frameLayout, Canvas canvas, float f, float f2, float f3, float f4) {
        hm0 hm0Var;
        oc9 oc9Var = this.i1;
        float trimProgress = (oc9Var == null || !this.J1) ? 0.0f : oc9Var.getTrimProgress();
        if (trimProgress <= 0.0f || this.i1.getVisibility() != 0) {
            return;
        }
        oc9 oc9Var2 = this.i1;
        if (oc9Var2.S0 == null && f4 > f3) {
            oc9Var2.getLocationInWindow(this.u5);
            float trimHandleX = this.i1.getTrimHandleX() + r10[0];
            float O = pl.O(6.0f);
            float O2 = pl.O(11.0f);
            float trimWindowTop = ((this.i1.getTrimWindowTop() + r10[1]) - pl.O(4.0f)) - O;
            lvc lvcVar = this.r1;
            hm0 hm0Var2 = null;
            dvc dvcVar = lvcVar != null ? lvcVar.L : null;
            float fieldBottomInWindow = dvcVar != null ? dvcVar.getFieldBottomInWindow() : Float.NaN;
            if (!Float.isNaN(fieldBottomInWindow) && trimWindowTop < pl.O(2.0f) + fieldBottomInWindow && trimWindowTop > fieldBottomInWindow - pl.O(40.0f)) {
                trimWindowTop = Math.min(pl.O(2.0f) + fieldBottomInWindow, (trimWindowTop + O) - pl.O(2.0f));
            }
            String trimBubbleText = this.i1.getTrimBubbleText();
            float M = pl.M(13.0f);
            TextPaint textPaint = this.o5;
            textPaint.setTextSize(M);
            textPaint.setTypeface(pl.p1("fonts/rmedium.ttf"));
            textPaint.setColor(-1);
            float measureText = textPaint.measureText(trimBubbleText);
            float O3 = pl.O(23.0f) + measureText;
            float O4 = pl.O(29.0f);
            float max = Math.max(pl.M(8.0f), Math.min((pl.q.x - pl.M(8.0f)) - O3, trimHandleX - (O3 / 2.0f)));
            RectF rectF = this.t5;
            rectF.set(max, trimWindowTop - O4, max + O3, trimWindowTop);
            float i = Utilities.i(trimHandleX, rectF.right - pl.M(16.0f), rectF.left + pl.M(16.0f));
            this.r5.rewind();
            float f5 = O4 / 2.0f;
            this.r5.addRoundRect(rectF, f5, f5, Path.Direction.CW);
            this.s5.rewind();
            float f6 = i - O2;
            this.s5.moveTo(f6, trimWindowTop - pl.O(2.0f));
            this.s5.lineTo(f6, trimWindowTop);
            float f7 = trimWindowTop + O;
            float f8 = trimWindowTop;
            this.s5.cubicTo(i - pl.O(6.5f), f8, i - pl.O(3.2f), f7, i, f7);
            Path path = this.s5;
            float O5 = pl.O(3.2f) + i;
            float O6 = pl.O(6.5f) + i;
            float f9 = i + O2;
            path.cubicTo(O5, f7, O6, f8, f9, f8);
            this.s5.lineTo(f9, f8 - pl.O(2.0f));
            this.s5.close();
            this.r5.op(this.s5, Path.Op.UNION);
            canvas.save();
            canvas.translate(-f, -f2);
            canvas.clipRect(-100000.0f, f3, 100000.0f, f4);
            float T1 = pl.T1(0.8f, 1.0f, trimProgress);
            canvas.scale(T1, T1, i, f7);
            canvas.translate(0.0f, (1.0f - trimProgress) * pl.M(6.0f));
            jm0 jm0Var = this.K1;
            if (jm0Var != null) {
                boolean z = frameLayout != this;
                hm0Var2 = z ? this.w5 : this.x5;
                if (hm0Var2 == null) {
                    hm0Var = jm0Var.c(frameLayout, this.y5, false);
                    hm0Var.s(0.0f);
                    hm0Var.X = 0.0f;
                    if (z) {
                        this.w5 = hm0Var;
                    } else {
                        this.x5 = hm0Var;
                    }
                    if (hm0Var != null) {
                        canvas.save();
                        canvas.clipPath(this.r5);
                        canvas.translate(f, f2);
                        hm0Var.setBounds((int) Math.floor(rectF.left - f), (int) Math.floor(rectF.top - f2), (int) Math.ceil(rectF.right - f), (int) Math.ceil(f7 - f2));
                        hm0Var.setAlpha((int) (trimProgress * 255.0f));
                        hm0Var.draw(canvas);
                        canvas.restore();
                    }
                    int p1 = lvb.p1((hm0Var == null ? 0.5f : 0.6f) * trimProgress, -16777216);
                    Paint paint = this.p5;
                    paint.setColor(p1);
                    canvas.drawPath(this.r5, paint);
                    Paint.Style style = Paint.Style.STROKE;
                    Paint paint2 = this.q5;
                    paint2.setStyle(style);
                    paint2.setStrokeWidth(pl.O(0.66f));
                    paint2.setColor(lvb.p1(0.16f * trimProgress, -1));
                    canvas.drawPath(this.r5, paint2);
                    textPaint.setAlpha((int) (trimProgress * 255.0f));
                    canvas.drawText(trimBubbleText, rectF.centerX() - (measureText / 2.0f), rectF.centerY() - ((textPaint.ascent() + textPaint.descent()) / 2.0f), textPaint);
                    canvas.restore();
                }
            }
            hm0Var = hm0Var2;
            if (hm0Var != null) {
            }
            int p12 = lvb.p1((hm0Var == null ? 0.5f : 0.6f) * trimProgress, -16777216);
            Paint paint3 = this.p5;
            paint3.setColor(p12);
            canvas.drawPath(this.r5, paint3);
            Paint.Style style2 = Paint.Style.STROKE;
            Paint paint22 = this.q5;
            paint22.setStyle(style2);
            paint22.setStrokeWidth(pl.O(0.66f));
            paint22.setColor(lvb.p1(0.16f * trimProgress, -1));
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
        by1 by1Var = this.c1;
        if (by1Var != null) {
            by1Var.setVisibility(0);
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
    
        if (kh7.s1(r14.R).a4.getBoolean("show_gift_for_" + r14.E3.a(), true) == false) goto L33;
     */
    /* JADX WARN: Code restructure failed: missing block: B:57:0x00db, code lost:
    
        if (kh7.s1(r14.R).a4.getBoolean(java.util.Calendar.getInstance().get(1) + "show_gift_for_" + r14.E3.a(), true) == false) goto L37;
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
        hvb hvbVar;
        ok5 ok5Var;
        TLRPC.UserFull userFull = getParentFragment() == null ? null : getParentFragment().t8;
        TLRPC.UserFull Y1 = kh7.s1(this.R).Y1(nic.h(this.R).e());
        TLRPC.User h = getParentFragment() == null ? null : getParentFragment().h();
        byte b = 1;
        if (!kh7.s1(this.R).O3() && getParentFragment() != null && h != null) {
            boolean z3 = e21.a;
            if ((!bjc.D(h) || (Y1 != null && Y1.display_gifts_button)) && !bjc.v(h) && !kh7.K2(h) && userFull != null) {
                if (!h.premium && kh7.s1(this.R).n4.N0.f && kh7.s1(this.R).n4.M0.f) {
                }
                if (ok0.e(userFull.birthday)) {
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
                    if (!z2 && (ok5Var = this.M) != null) {
                        ok5Var.f(true);
                    }
                    if (z2 && this.z2 == null) {
                        return;
                    }
                    hvbVar = this.K4;
                    if (this.z2 == null && this.E3 != null) {
                        xx1 xx1Var = new xx1(this, getContext(), b);
                        this.z2 = xx1Var;
                        xx1Var.setImageResource(R.drawable.msg_input_gift);
                        jwb.s(this.z2, lvb.Nl, hvbVar, PorterDuff.Mode.MULTIPLY);
                        this.z2.setVisibility(8);
                        this.z2.setContentDescription(ag6.M0(2131749461, null));
                        this.z2.setScaleType(ImageView.ScaleType.CENTER);
                        xx1 xx1Var2 = this.z2;
                        int i = lvb.i6;
                        jwb.R(xx1Var2, lvb.f0(I0(i), 1, -1), null, jwb.M(i), hvbVar);
                        this.e2.addView(this.z2, 0, j0f.e(44, 44, 21));
                        this.z2.setOnClickListener(new rw1(this, (byte) 21));
                    }
                    pl.U3(this.z2, z2, 1.0f, true, 1.0f, z, new sw1(this, (byte) 7));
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
            ok5Var.f(true);
        }
        if (z2) {
        }
        hvbVar = this.K4;
        if (this.z2 == null) {
            xx1 xx1Var3 = new xx1(this, getContext(), b);
            this.z2 = xx1Var3;
            xx1Var3.setImageResource(R.drawable.msg_input_gift);
            jwb.s(this.z2, lvb.Nl, hvbVar, PorterDuff.Mode.MULTIPLY);
            this.z2.setVisibility(8);
            this.z2.setContentDescription(ag6.M0(2131749461, null));
            this.z2.setScaleType(ImageView.ScaleType.CENTER);
            xx1 xx1Var22 = this.z2;
            int i2 = lvb.i6;
            jwb.R(xx1Var22, lvb.f0(I0(i2), 1, -1), null, jwb.M(i2), hvbVar);
            this.e2.addView(this.z2, 0, j0f.e(44, 44, 21));
            this.z2.setOnClickListener(new rw1(this, (byte) 21));
        }
        pl.U3(this.z2, z2, 1.0f, true, 1.0f, z, new sw1(this, (byte) 7));
        if (z2) {
        }
    }

    public final boolean z() {
        cq0 cq0Var = this.m0;
        return cq0Var != null && cq0Var.w;
    }

    public final void z0(boolean z) {
        xx1 xx1Var = this.g2;
        if (xx1Var != null) {
            xx1Var.invalidate();
        }
        zvb zvbVar = this.e2;
        if (zvbVar == null || this.N2 || this.u3 || L2() || this.Q3 != null) {
            return;
        }
        vy1 vy1Var = this.F0;
        if (vy1Var == null || vy1Var.length() <= 0) {
            this.C7 = 0L;
            if (z) {
                this.F = 0.0f;
                q2();
            }
            w1();
            this.y = 0.0f;
            this.D7 = pl.M(8.0f);
            q2();
            ValueAnimator ofFloat = ValueAnimator.ofFloat(pl.M(8.0f), 0.0f);
            ofFloat.addUpdateListener(new sw1(this, (byte) 12));
            AnimatorSet animatorSet = new AnimatorSet();
            animatorSet.playTogether(ObjectAnimator.ofFloat(zvbVar, this.O4, 1.0f), ofFloat, y());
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

    public final void z1() {
        if (this.J1 || this.S1 != null) {
            pl.r(this.W1);
            ValueAnimator valueAnimator = this.V1;
            if (valueAnimator != null) {
                valueAnimator.cancel();
                this.V1 = null;
            }
            uvc uvcVar = this.S1;
            if (uvcVar != null) {
                if (uvcVar.c.hasFocus()) {
                    pl.v1(this.S1.c);
                    this.S1.c.clearFocus();
                }
                this.S1.setCollapsing(true);
            }
            this.T1 = false;
            this.a6 = false;
            U1(false);
            u(0.0f);
            oc9 oc9Var = this.i1;
            if (oc9Var != null) {
                oc9Var.setVisibility(8);
            }
            x89 x89Var = this.h1;
            if (x89Var != null) {
                x89Var.setVisibility(0);
            }
            l lVar = this.D2;
            if (lVar != null) {
                this.c6 = 0.0f;
                lVar.setTranslationY(this.d6 + this.R7);
            }
            dy1 dy1Var = this.K0;
            if (dy1Var != null) {
                pl.r(this.b6);
                dy1Var.setIconDimmed(false);
            }
        }
    }

    public final void z2() {
        vy1 vy1Var = this.F0;
        if (vy1Var != null) {
            vy1Var.setTranslationX(this.I + this.H);
        }
    }

    @Override // hmb
    public bw3 getEditField() {
        return this.F0;
    }

    @Override // hmb
    public bw1 getParentFragment() {
        return this.E3;
    }

    public void E0(Menu menu) {
    }

    public void X0() {
    }

    public void e1(float f) {
    }

    @Override // sa4
    public final void J(float f, int i) {
    }

    public void g1(int i, int i2) {
    }
}
