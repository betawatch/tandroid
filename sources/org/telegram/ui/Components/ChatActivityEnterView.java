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
import org.telegram.tgnet.tl.TL_account;
import org.telegram.tgnet.tl.TL_agent;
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

/* compiled from: r8-map-id-91fc5936baae86a6e7268a75c25593473f6f95633d1974227af35a8af3c87efe */
/* loaded from: classes2.dex */
public class ChatActivityEnterView extends FrameLayout implements r28, i5b, gnb, ayb, fg4, w6c {
    public static long r9 = 0;
    public static float s9 = 0.0f;
    public static WeakReference t9 = null;
    public static WeakReference u9 = null;
    public static LinearGradient v9 = null;
    public static float w9 = Float.NaN;
    public static float x9;
    public static boolean y9;
    public static final k93 z9 = new k93(0.3d, 0.0d, 0.15d, 1.0d);
    public float A0;
    public boolean A1;
    public final ImageView A2;
    public boolean A3;
    public boolean A4;
    public ho0 A5;
    public qd A6;
    public final Paint A7;
    public final Paint A8;
    public boolean B0;
    public float B1;
    public d02 B2;
    public boolean B3;
    public final g B4;
    public final ntf B5;
    public ju3 B6;
    private final Path B7;
    public float B8;
    public boolean C0;
    public float C1;
    public vz1 C2;
    public boolean C3;
    public final rp C4;
    public boolean C5;
    public int C6;
    private final Path C7;
    public final int[] C8;
    public boolean D0;
    public float D1;
    public boolean D2;
    public int D3;
    public final Paint D4;
    public a12 D5;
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
    public e02 F6;
    public long F7;
    public boolean F8;
    public boolean G0;
    public boolean G1;
    public l G2;
    public final Activity G3;
    public Drawable G4;
    public vi9 G5;
    public long G6;
    public boolean G7;
    public long G8;
    public float H;
    public boolean H0;
    public boolean H1;
    public final b02 H2;
    public final wx1 H3;
    public Drawable H4;
    public vi9 H5;
    public long H6;
    public boolean H7;
    public Paint H8;
    public float I;
    public u02 I0;
    public long I1;
    public final Paint I2;
    public long I3;
    public Drawable I4;
    public ValueAnimator I5;
    public ss5 I6;
    public float I7;
    public Paint I8;
    public float J;
    public final f22 J0;
    public k93 J1;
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
    public ky1 K2;
    public byte K3;
    public final Rect K4;
    public float K5;
    public final int[] K6;
    public float K7;
    public final ArrayList K8;
    public float L;
    public gz1 L0;
    public boolean L1;
    public int L2;
    public qh7 L3;
    public final Rect L4;
    public long L5;
    public final int[] L6;
    public float L7;
    public int L8;
    public float M;
    public final ama M0;
    public boolean M1;
    public pr9 M2;
    public qh7 M3;
    public Drawable M4;
    public int M5;
    public final RectF M6;
    public float M7;
    public int M8;
    public boolean N;
    public final c02 N0;
    public jo0 N1;
    public Editable N2;
    public lx1 N3;
    public final z6c N4;
    public float N5;
    public wt3 N6;
    public ValueAnimator N7;
    public boolean N8;
    public TLRPC.UserFull O;
    public int O0;
    public ho0 O1;
    public boolean O2;
    public qh7 O3;
    public final boolean O4;
    public ceb O5;
    public final RectF O6;
    public ValueAnimator O7;
    public boolean O8;
    public ss5 P;
    public qj7 P0;
    public ho0 P1;
    public boolean P2;
    public TLRPC.WebPage P3;
    public final e02 P4;
    public float P5;
    public bad P6;
    public ValueAnimator P7;
    public g10 P8;
    public ss5 Q;
    public long Q0;
    public final Paint Q1;
    public boolean Q2;
    public boolean Q3;
    public final qz1 Q4;
    public long Q5;
    public final RectF Q6;
    public ValueAnimator Q7;
    public d76 Q8;
    public ss5 R;
    public p02 R0;
    public float R1;
    public qh7 R2;
    public y12 R3;
    public final qz1 R4;
    public Bitmap R5;
    public String R6;
    public ValueAnimator R7;
    public float R8;
    public boolean S;
    public ActionBarPopupWindow$ActionBarPopupWindowLayout S0;
    public ValueAnimator S1;
    public boolean S2;
    public r12 S3;
    public final qz1 S4;
    public float S5;
    public boolean S6;
    public long S7;
    public long S8;
    public boolean T;
    public final ImageView T0;
    public final int[] T1;
    public TL_account.TL_businessChatLink T2;
    public TLRPC.TL_document T3;
    public final qz1 T4;
    public float T5;
    public boolean T6;
    public l0d T7;
    public int T8;
    public int U;
    public final tz1 U0;
    public final int[] U1;
    public t12 U2;
    public String U3;
    public final qz1 U4;
    public float U5;
    public float U6;
    public n U7;
    public int U8;
    public k5 V;
    public final ImageView V0;
    public dad V1;
    public TLRPC.ChatFull V2;
    public qh7 V3;
    public boolean V4;
    public float V5;
    public ValueAnimator V6;
    public ho0 V7;
    public jv6 V8;
    public boolean W;
    public vz1 W0;
    public boolean W1;
    public boolean W2;
    public bzc W3;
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
    public o12 Y0;
    public ValueAnimator Y1;
    public boolean Y2;
    public boolean Y3;
    public float Y4;
    public float Y5;
    public int Y6;
    public final RectF Y7;
    public final Paint Y8;
    public AnimatorSet Z0;
    public final wd Z1;
    public boolean Z2;
    public boolean Z3;
    public float Z4;
    public float Z5;
    public final ky1 Z6;
    public final RectF Z7;
    public final LinearGradient Z8;
    public int a;
    public int a0;
    public boolean a1;
    public long a2;
    public boolean a3;
    public qh7 a4;
    public float a5;
    public boolean a6;
    public final e02 a7;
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
    public final io b9;
    public c8 c;
    public gz1 c0;
    public h22 c1;
    public SlideTextView c2;
    public boolean c3;
    public boolean c4;
    public float c5;
    public final Paint c6;
    public boolean c7;
    public final int[] c8;
    public final io c9;
    public LinearLayout d;
    public bl1 d0;
    public final a d1;
    public d22 d2;
    public boolean d3;
    public boolean d4;
    public float d5;
    public boolean d6;
    public vi9 d7;
    public final int[] d8;
    public npd d9;
    public CharSequence e;
    public boolean e0;
    public boolean e1;
    public final j5b e2;
    public qh7 e3;
    public boolean e4;
    public float e5;
    public final ky1 e6;
    public final float[] e7;
    public Drawable e8;
    public z22 e9;
    public String f;
    public NumberTextView f0;
    public final a02 f1;
    public ViewGroup f2;
    public TLRPC.TL_replyKeyboardMarkup f3;
    public boolean f4;
    public float f5;
    public float f6;
    public final float[] f7;
    public ValueAnimator f8;
    public final gg4 f9;
    public int g0;
    public boolean g1;
    public int g2;
    public int g3;
    public int g4;
    public float g5;
    public float g6;
    public final int[] g7;
    public Bitmap g8;
    public final ep0 g9;
    public float h;
    public int h0;
    public b6 h1;
    public final r7c h2;
    public boolean h3;
    public boolean h4;
    public float h5;
    public float h6;
    public boolean h7;
    public float h8;
    public final ep0 h9;
    public c93 i0;
    public rz1 i1;
    public ViewPropertyAnimator i2;
    public PowerManager.WakeLock i3;
    public boolean i4;
    public float i5;
    public float i6;
    public gz1 i7;
    public ValueAnimator i8;
    public final ep0 i9;
    public Runnable j0;
    public f02 j1;
    public final vz1 j2;
    public AnimatorSet j3;
    public final e02 j4;
    public boolean j5;
    public float j6;
    public yc j7;
    public final Paint j8;
    public float j9;
    public boolean k0;
    public yi9 k1;
    public final ud k2;
    public AnimatorSet k3;
    public final bi0 k4;
    public long k5;
    public boolean k6;
    public boolean k7;
    public final RectF k8;
    public float k9;
    public boolean l0;
    public pm9 l1;
    public final ImageView l2;
    public AnimatorSet l3;
    public final q02 l4;
    public boolean l5;
    public boolean l6;
    public final ky1 l7;
    public final RectF l8;
    public float l9;
    public String m0;
    public st3 m1;
    public final ImageView m2;
    public AnimatorSet m3;
    public final b m4;
    public boolean m5;
    public boolean m6;
    public final io m7;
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
    public final io n7;
    private final Path n8;
    public final int[] n9;
    public by1 o0;
    public boolean o1;
    public ImageView o2;
    public boolean o3;
    public final Paint o4;
    public long o5;
    public final Paint o6;
    public final gc o7;
    public ArrayList o8;
    public boolean o9;
    public cs0 p0;
    public boolean p1;
    public vz1 p2;
    public int p3;
    public boolean p4;
    public boolean p5;
    public float p6;
    public boolean p7;
    public boolean p8;
    public int p9;
    public s02 q0;
    public boolean q1;
    public final rz1 q2;
    public int q3;
    public boolean q4;
    public ValueAnimator q5;
    public boolean q6;
    public boolean q7;
    public final Paint q8;
    public int q9;
    public float r;
    public bs0 r0;
    public boolean r1;
    public final rz1 r2;
    public boolean r3;
    public boolean r4;
    public final TextPaint r5;
    public final ky1 r6;
    public final nr2[] r7;
    public final Rect r8;
    public float s;
    public boolean s0;
    public Drawable s1;
    public final rz1 s2;
    public int s3;
    public boolean s4;
    public final Paint s5;
    public c8 s6;
    public long s7;
    public final RectF s8;
    public qpa t0;
    public final gz1 t1;
    public final ImageView t2;
    public final boolean t3;
    public AnimatorSet t4;
    public final Paint t5;
    public ArrayList t6;
    public byte t7;
    public vi9 t8;
    public k02 u0;
    public u9d u1;
    public k0a u2;
    public long u3;
    public float u4;
    private final Path u5;
    public boolean u6;
    public byte u7;
    public long u8;
    public ky1 v0;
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
    public TL_iv.RichMessage w2;
    public float w3;
    public boolean w4;
    public final RectF w5;
    public boolean w6;
    public boolean w7;
    public Bitmap w8;
    public Runnable x;
    public int x0;
    public float x1;
    public c02 x2;
    public boolean x3;
    public AnimatedArrowDrawable x4;
    public final int[] x5;
    public boolean x6;
    public final TextPaint x7;
    public long x8;
    public float y;
    public ky1 y0;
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
    public l12 z2;
    public boolean z3;
    public boolean z4;
    public ho0 z5;
    public w65 z6;
    public final Paint z7;
    public final RectF z8;

    /* compiled from: r8-map-id-91fc5936baae86a6e7268a75c25593473f6f95633d1974227af35a8af3c87efe */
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
        public final gn0 h;
        public final float[] h0;
        public final float[] i0;
        public final int[] j0;
        public float k0;
        public float l0;
        public long m0;
        public final gn0 n;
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
            gn0 gn0Var = new gn0(11, 360928);
            this.h = gn0Var;
            gn0 gn0Var2 = new gn0(12, 360928);
            this.n = gn0Var2;
            this.r = cn.O(41.0f);
            this.s = cn.M(30.0f);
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
            b3d.l(this, mVar);
            gn0Var.a = cn.M(47.0f);
            gn0Var.b = cn.M(55.0f);
            gn0Var.b();
            gn0Var2.a = cn.M(47.0f);
            gn0Var2.b = cn.M(55.0f);
            gn0Var2.b();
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
            return i < 0.5f ? bxb.C(i, 4.0f, i, i) : 1.0f - (((float) Math.pow((i * (-2.0f)) + 2.0f, 3.0d)) / 2.0f);
        }

        public static float g(float f) {
            float i = 1.0f - Utilities.i(f, 1.0f, 0.0f);
            return bs1.f(i, i, i, 1.0f);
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
            z6c z6cVar = chatActivityEnterView.N4;
            if (chatActivityEnterView.G4 != null) {
                return;
            }
            Drawable mutate = getResources().getDrawable(R.drawable.input_mic_pressed).mutate();
            chatActivityEnterView.G4 = mutate;
            int i = d7c.Nf;
            PorterDuff.Mode mode = PorterDuff.Mode.MULTIPLY;
            f8c.x(this, mutate, i, z6cVar, mode);
            Drawable mutate2 = getResources().getDrawable(R.drawable.input_video_pressed).mutate();
            chatActivityEnterView.H4 = mutate2;
            f8c.x(this, mutate2, i, z6cVar, mode);
            Drawable mutate3 = getResources().getDrawable(R.drawable.send_plane_24).mutate();
            chatActivityEnterView.I4 = mutate3;
            f8c.x(this, mutate3, i, z6cVar, mode);
            Drawable mutate4 = getResources().getDrawable(R.drawable.input_mic).mutate();
            chatActivityEnterView.E4 = mutate4;
            int i2 = d7c.Fl;
            f8c.x(this, mutate4, i2, z6cVar, mode);
            Drawable mutate5 = getResources().getDrawable(R.drawable.input_video).mutate();
            chatActivityEnterView.F4 = mutate5;
            f8c.x(this, mutate5, i2, z6cVar, mode);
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
                        drawable.setAlpha(v28.d4);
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
            float min = Math.min(measuredHeight - y, cn.M(32.0f));
            float f16 = (y + measuredHeight) / 2.0f;
            float O = cn.O(19.0f);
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
                    f4 = ((aVar.getWidth() + (r9[0] - iArr5[0])) - cn.O(3.0f)) - O;
                    f5 = ((aVar.getHeight() + (r9[1] - iArr5[1])) - cn.O(3.0f)) - O;
                }
                z = false;
            }
            float f18 = f(f13 / 0.62f);
            float f19 = f13 - 0.5f;
            float max = 0.56f * Math.max(0.0f, f19);
            float k = k(max, 5.2f);
            float k2 = k(max - 0.02f, 4.4f);
            float f20 = ((0.07f * k * (1.0f - f(f19 / 0.32f))) + 1.0f) * cn.V1(f3, O, f18);
            float V1 = cn.V1(f, f4, f18);
            float V12 = cn.V1(f2, f5, f18);
            float g = g(f13 / 0.58f);
            float f21 = f13 / 0.5f;
            float B = bxb.B(k2, 0.09f, 1.0f, cn.V1(Math.min(min, f20 * 1.1f) * 0.8f, min, g(f21)));
            float M = cn.M(16.0f);
            if (f13 < 0.5f) {
                f6 = B;
                cos = cn.V1(V1 - (f20 * 0.35f), x2 - M, g(f21));
            } else {
                f6 = B;
                cos = x2 - (M * ((float) (Math.cos(((max * 3.141592653589793d) * 2.0d) * 2.6d) * Math.exp((-max) * 13.0f))));
            }
            float V13 = cn.V1((V1 - (f20 * 0.35f)) - f6, x, f((f13 - 0.16f) / 0.6f)) - (cn.M(5.0f) * k2);
            float V14 = cn.V1(V12, f16, g);
            float min2 = Math.min(V13, cos - f6);
            float f22 = f6 / 2.0f;
            RectF rectF = this.e0;
            rectF.set(min2, V14 - f22, cos, V14 + f22);
            int f23 = mr2.f(f((f13 - 0.6f) / 0.4f), chatActivityEnterView.M0(d7c.Of), chatActivityEnterView.M0(d7c.Je));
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
                float max2 = Math.max(cn.O(0.6f), 0.85f * f22 * ((float) Math.pow(1.0d - Math.pow(f21, 1.4d), 1.2d)));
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
                    path2.cubicTo(cn.V1(cos2, f26, 0.55f), cn.V1(sin, f28, 0.9f), cn.V1(f26, cos2, 0.3f), f28, f26, f28);
                    path2.cubicTo(cn.V1(f26, cos3, 0.3f), f28, cn.V1(cos3, f26, 0.55f), cn.V1(sin3, f28, 0.9f), cos3, sin3);
                    path2.lineTo(cos3, sin4);
                    float f29 = f27 + max2;
                    path2.cubicTo(cn.V1(cos3, f26, 0.55f), cn.V1(sin4, f29, 0.9f), cn.V1(f26, cos3, 0.3f), f29, f26, f29);
                    path2.cubicTo(cn.V1(f26, cos2, 0.3f), f29, cn.V1(cos2, f26, 0.55f), cn.V1(sin2, f29, 0.9f), cos2, sin2);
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
                pm9 pm9Var = chatActivityEnterView.l1;
                float g2 = (g(f19 / 0.5f) * 0.65f) + 0.35f;
                pm9Var.T.set(rectF2);
                pm9Var.U = g2;
                pm9Var.invalidate();
            } else {
                this.c0.addRoundRect(rectF, f22, f22, direction);
                pm9 pm9Var2 = chatActivityEnterView.l1;
                pm9Var2.T.set(rectF);
                pm9Var2.U = -1.0f;
                pm9Var2.invalidate();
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
                    centerX = cn.V1(centerX, f33, f12);
                    f32 = cn.V1(f32, f34, f12);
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
                pm9 pm9Var3 = chatActivityEnterView.l1;
                pm9Var3.T.set(rectF2);
                pm9Var3.U = f11;
                pm9Var3.invalidate();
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
            int i = d7c.Of;
            paint.setColor(chatActivityEnterView.M0(i));
            this.h.d.setColor(mr2.p(chatActivityEnterView.M0(i), 38));
            this.n.d.setColor(mr2.p(chatActivityEnterView.M0(i), 76));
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
            de2 I0;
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
            pm9 pm9Var;
            pm9 pm9Var2;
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
                            float V1 = cn.V1(chatActivityEnterView.U5, chatActivityEnterView.V5, i4);
                            if (i4 < 1.0f) {
                                canvas.save();
                                canvas.translate(Math.min(currentAnimationTimeMillis, 0.09f) * chatActivityEnterView.P5, 0.0f);
                                canvas.clipRect(V1, chatActivityEnterView.T5, chatActivityEnterView.S5 + chatActivityEnterView.R5.getWidth(), chatActivityEnterView.T5 + chatActivityEnterView.R5.getHeight());
                                paint3.setAlpha((int) ((1.0f - ChatActivityEnterView.z3(0.015f, 0.09f, currentAnimationTimeMillis)) * 255.0f));
                                canvas.drawBitmap(chatActivityEnterView.R5, chatActivityEnterView.S5, chatActivityEnterView.T5, paint3);
                                canvas.restore();
                            }
                        }
                        ceb cebVar = chatActivityEnterView.O5;
                        if (cebVar != null && cebVar.b(canvas, 1.0f)) {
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
                        if (!chatActivityEnterView.W2() || (chatActivityEnterView.H7 && AnimationUtils.currentAnimationTimeMillis() - chatActivityEnterView.S7 < 480)) {
                            float measuredWidth = getMeasuredWidth() - cn.N(26.0f);
                            float M2 = cn.M(170.0f);
                            chatActivityEnterView.d3(false);
                            int[] iArr5 = chatActivityEnterView.d8;
                            getLocationInWindow(iArr5);
                            int[] iArr6 = chatActivityEnterView.c8;
                            chatActivityEnterView.getLocationInWindow(iArr6);
                            float f30 = iArr6[0] - iArr5[0];
                            float f31 = iArr6[1] - iArr5[1];
                            float f32 = chatActivityEnterView.J7;
                            float f33 = chatActivityEnterView.K7;
                            float O = cn.O(45.0f);
                            RectF rectF = chatActivityEnterView.a8;
                            float V12 = cn.V1(measuredWidth, rectF.centerX() + f30, f32);
                            float V13 = cn.V1(M2, rectF.centerY() + f31, f32);
                            l0d l0dVar = chatActivityEnterView.T7;
                            if (l0dVar == null) {
                                l0dVar = new l0d();
                                chatActivityEnterView.T7 = l0dVar;
                            }
                            l0dVar.a(V12, V13, cn.V1(1.0f, 0.3f, f33), Utilities.i(1.0f - f33, 1.0f, 0.0f), chatActivityEnterView.M0(d7c.Je), canvas);
                            float f34 = O * 2.0f;
                            float V14 = cn.V1(f34, cn.M(38.0f), f33);
                            float V15 = cn.V1(f34, cn.M(38.0f), f33);
                            RectF rectF2 = chatActivityEnterView.E8;
                            float f35 = V14 / 2.0f;
                            float f36 = V15 / 2.0f;
                            rectF2.set(V12 - f35, V13 - f36, V12 + f35, V13 + f36);
                            chatActivityEnterView.Y2(canvas, rectF2, cn.V1(1.4f, 1.0f, f33), chatActivityEnterView.W2() ? chatActivityEnterView.M7 : 1.0f);
                            invalidate();
                            chatActivityEnterView.invalidate();
                        }
                        this.d = System.currentTimeMillis();
                    } else {
                        int measuredWidth2 = getMeasuredWidth() - cn.N(26.0f);
                        int M3 = (int) (cn.M(170.0f) + 0.0f);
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
                            if (!chatActivityEnterView.p3() || this.l0 > 0.0f) {
                                invalidate();
                            }
                        } else {
                            f = 0.0f;
                        }
                        float interpolation = chatActivityEnterView.l5 ? k93.g.getInterpolation(1.0f - chatActivityEnterView.a5) * 0.7f : (chatActivityEnterView.a5 * 0.3f) + 0.7f;
                        float f44 = this.s * this.a;
                        float f45 = this.r;
                        float f46 = (f44 + f45) * f39 * interpolation;
                        boolean p3 = chatActivityEnterView.p3();
                        if (p3) {
                            f46 = cn.O(45.0f) * f39 * interpolation;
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
                                    C = yw2.C(f48, 0.38f, 0.25f, 0.0f);
                                }
                                this.e = Math.max(f27, ((chatActivityEnterView.g5 - 0.38f) - f28) / 0.37f);
                                k93 k93Var = k93.j;
                                float interpolation2 = k93Var.getInterpolation(f49);
                                float interpolation3 = k93Var.getInterpolation(C);
                                this.e = k93Var.getInterpolation(this.e);
                                float M4 = cn.M(8.0f);
                                f4 = pl4.z(1.0f, interpolation3, ((cn.M(16.0f) * interpolation2) + f46) - M4, M4);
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
                                        float M5 = cn.M(19.0f);
                                        if (chatActivityEnterView.L0(fArr2)) {
                                            M5 = fArr2[i];
                                        }
                                        f11 = f6;
                                        f4 = cn.V1(f4, M5, chatActivityEnterView.U6);
                                        if (this.e > 0.0f) {
                                            f12 = f8;
                                            paint4.setColor(mr2.f(this.e, chatActivityEnterView.M0(d7c.Of), chatActivityEnterView.M0(d7c.Vf)));
                                        } else {
                                            f12 = f8;
                                            paint4.setColor(chatActivityEnterView.M0(d7c.Of));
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
                                            int z8 = bs1.z(i5, measuredWidth2, drawable);
                                            fArr = fArr2;
                                            int y = bs1.y(i5, M3, drawable);
                                            f14 = f3;
                                            int w = bs1.w(i5, measuredWidth2, drawable);
                                            paint = paint4;
                                            int j = bs1.j(i5, M3, drawable);
                                            rect = rect3;
                                            rect.set(z8, y, w, j);
                                            if (drawable8 != null) {
                                                drawable8.setBounds(bs1.z(2, measuredWidth2, drawable8), bs1.y(2, M3, drawable8), bs1.w(2, measuredWidth2, drawable8), bs1.j(2, M3, drawable8));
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
                                            rect.set(measuredWidth2 - cn.M(12.0f), M3 - cn.M(12.0f), cn.M(12.0f) + measuredWidth2, cn.M(12.0f) + M3);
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
                                        e = ml6.e(360928);
                                        gn0 gn0Var = this.n;
                                        gn0 gn0Var2 = this.h;
                                        if (e) {
                                            gn0Var2.a = cn.M(47.0f);
                                            f17 = 0.01f;
                                            gn0Var2.b = (cn.M(15.0f) * 0.6f) + cn.M(47.0f);
                                            gn0Var.a = cn.M(50.0f);
                                            gn0Var.b = (cn.M(f15) * 0.6f) + cn.M(50.0f);
                                            gn0Var.f(currentTimeMillis);
                                            gn0Var.e(gn0Var.t, 1.01f);
                                            gn0Var2.f(currentTimeMillis);
                                            gn0Var2.e(gn0Var2.t, 1.02f);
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
                                                f19 = 1.0f - k93.g.getInterpolation(Math.min(1.0f, f57));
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
                                                z2 = Build.VERSION.SDK_INT < 33 && (lVar = chatActivityEnterView.G2) != null && lVar.T0 && d7c.I.o() && cn.B(chatActivityEnterView.M0(d7c.X5)) < 0.5f && (chatActivityEnterView.x3 || chatActivityEnterView.d5 != 0.0f || chatActivityEnterView.g5 != 0.0f || chatActivityEnterView.l5);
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
                                                        bad badVar = chatActivityEnterView.P6;
                                                        if (badVar == null) {
                                                            badVar = new bad();
                                                            chatActivityEnterView.P6 = badVar;
                                                        }
                                                        if (I0.h == null) {
                                                            I0.h = new e31((Object) chatActivityEnterView, (Object) I0, (byte) 20);
                                                        }
                                                        badVar.e = uptimeMillis;
                                                        badVar.c = 0.0f;
                                                        badVar.d = uptimeMillis;
                                                        for (int i6 = 0; i6 < 160; i6++) {
                                                            badVar.o[i6] = false;
                                                        }
                                                        badVar.u = 0L;
                                                        badVar.p = 0.0f;
                                                    }
                                                    float min = Math.min(50.0f, Math.max(0.0f, uptimeMillis - this.m0));
                                                    st3 st3Var = chatActivityEnterView.m1;
                                                    if (st3Var == null || !st3Var.q() || chatActivityEnterView.H1) {
                                                        drawable3 = drawable;
                                                    } else {
                                                        drawable3 = drawable;
                                                        this.o0 = bs1.v(min, f16, this.o0, 0.0f);
                                                    }
                                                    float c = c(f22) * k93.g.getInterpolation(c((uptimeMillis - this.n0) / 200.0f)) * this.o0;
                                                    if (c > 0.0f || this.l0 > 0.0f) {
                                                        I0.invalidate();
                                                    }
                                                    this.l0 = c;
                                                    this.m0 = uptimeMillis;
                                                }
                                                if (ml6.e(360928) && f14 != 1.0f && ((f11 < 0.4f || (chatActivityEnterView.H1 && f20 > f17)) && f24 > 0.0f && !chatActivityEnterView.l5)) {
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
                                                    z5 = pl4.z(!z4 ? 1.0f : 0.0f, f62, 0.18f, f62);
                                                    this.a0 = z5;
                                                    if (Math.abs((!z4 ? 1.0f : 0.0f) - z5) > f17) {
                                                        invalidate();
                                                    }
                                                    if (!p3 && !this.Q) {
                                                        float interpolation4 = k93.g.getInterpolation(this.L);
                                                        this.T = true;
                                                        this.U = i2 + chatActivityEnterView.n5;
                                                        this.V = f37;
                                                        this.W = f20 * chatActivityEnterView.Y4 * f21 * f24 * interpolation4;
                                                        if (this.L < 1.0f || this.l0 > 0.0f) {
                                                            invalidate();
                                                        }
                                                    } else if (!this.Q && this.a0 < 0.99f) {
                                                        float interpolation5 = (1.0f - this.a0) * k93.g.getInterpolation(this.L);
                                                        int save = canvas.save();
                                                        float A = bxb.A(gn0Var.t, 1.4f, 0.878f, chatActivityEnterView.Y4 * f20 * f21 * f24 * interpolation5);
                                                        canvas.scale(A, A, i2 + chatActivityEnterView.n5, f37);
                                                        gn0Var.a(i2 + chatActivityEnterView.n5, f37, canvas, gn0Var.d);
                                                        canvas.restoreToCount(save);
                                                        float A2 = bxb.A(gn0Var2.t, 1.4f, 0.926f, chatActivityEnterView.Y4 * f20 * f21 * f24 * interpolation5);
                                                        int save2 = canvas.save();
                                                        canvas.scale(A2, A2, i2 + chatActivityEnterView.n5, f37);
                                                        gn0Var2.a(i2 + chatActivityEnterView.n5, f37, canvas, gn0Var2.d);
                                                        canvas.restoreToCount(save2);
                                                    }
                                                }
                                                if (chatActivityEnterView.l5 && chatActivityEnterView.a5 < 1.0f) {
                                                    f4 = Math.max(f4, cn.M(19.0f));
                                                }
                                                float f63 = f4;
                                                if (this.Q) {
                                                    paint2 = paint;
                                                    paint2.setAlpha((int) (this.H * f12));
                                                    if (chatActivityEnterView.Y4 == 1.0f) {
                                                        float f64 = chatActivityEnterView.g5;
                                                        boolean z9 = (f64 == 0.0f || !chatActivityEnterView.M1 || chatActivityEnterView.g1 || (pm9Var2 = chatActivityEnterView.l1) == null || pm9Var2.V) ? false : true;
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
                                                            } else if (chatActivityEnterView.g1 || this.e <= 0.0f || (pm9Var = chatActivityEnterView.l1) == null || (chatActivityEnterView.M1 && pm9Var.V)) {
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
                                                                for (View view = (View) pm9Var.getParent(); view != getParent(); view = (View) view.getParent()) {
                                                                    i7 = (int) (view.getY() + i7);
                                                                    i8 = (int) (view.getX() + i8);
                                                                }
                                                                float f71 = i7;
                                                                float y2 = (pm9Var.getY() + f71) - getY();
                                                                float y3 = ((pm9Var.getY() + pm9Var.getMeasuredHeight()) + f71) - getY();
                                                                float f72 = i8;
                                                                float x = (((pm9Var.getX() + pm9Var.getMeasuredWidth()) + f72) - getX()) - chatActivityEnterView.M;
                                                                float x2 = ((pm9Var.getX() + f72) - getX()) + chatActivityEnterView.M;
                                                                rect2 = rect;
                                                                if (!chatActivityEnterView.g1) {
                                                                    pm9Var.getMeasuredHeight();
                                                                }
                                                                float V16 = cn.V1(f67, y2, this.e);
                                                                float V17 = cn.V1(f66, y3, this.e);
                                                                float V18 = cn.V1(f70, x2, this.e);
                                                                float V19 = cn.V1(f69, x, this.e);
                                                                RectF rectF3 = this.w;
                                                                rectF3.set(V18, V16, V19, V17);
                                                                if (chatActivityEnterView.M1) {
                                                                    getLocationInWindow(iArr2);
                                                                    chatActivityEnterView.l1.getLocationInWindow(iArr);
                                                                    rectF3.offset(r2[0] - r4[0], r2[1] - r4[1]);
                                                                    pm9 pm9Var3 = chatActivityEnterView.l1;
                                                                    float f73 = this.e;
                                                                    pm9Var3.T.set(rectF3);
                                                                    pm9Var3.U = f73;
                                                                    pm9Var3.invalidate();
                                                                } else {
                                                                    chatActivityEnterView.l1.a(canvas, rectF3, this.e);
                                                                }
                                                            }
                                                            if (z3) {
                                                                int save3 = canvas.save();
                                                                float f74 = f26 - f11;
                                                                canvas.translate(chatActivityEnterView.n5, 0.0f);
                                                                this.k0 = c((f63 - cn.M(19.0f)) / Math.max(f26, f2 - cn.M(19.0f)));
                                                                int h = (int) pl4.h(f26, f14, f74, 255.0f);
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
                                                                        int round = Math.round(cn.V1(f77, f75, f79));
                                                                        int round2 = Math.round(cn.V1(f78, f76, f79));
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
                                                                    float V110 = cn.V1(0.6f, 1.0f, this.a0) * cn.O(6.5f);
                                                                    Paint paint5 = this.b0;
                                                                    paint5.setColor(-1);
                                                                    paint5.setAlpha((int) (f81 * this.a0));
                                                                    RectF rectF4 = cn.P;
                                                                    i3 = i2;
                                                                    float f82 = i3;
                                                                    rectF4.set(f82 - V110, f37 - V110, f82 + V110, V110 + f37);
                                                                    canvas.drawRoundRect(rectF4, cn.O(3.0f), cn.O(3.0f), paint5);
                                                                    drawable4 = drawable12;
                                                                }
                                                                canvas.restoreToCount(save3);
                                                                if (chatActivityEnterView.Y4 != 1.0f) {
                                                                    canvas.drawCircle(chatActivityEnterView.n5 + i3, f37, f63, paint2);
                                                                    float f83 = chatActivityEnterView.l5 ? 1.0f - chatActivityEnterView.a5 : 1.0f;
                                                                    int save4 = canvas.save();
                                                                    canvas.translate(chatActivityEnterView.n5, 0.0f);
                                                                    this.k0 = c((f63 - cn.M(19.0f)) / Math.max(1.0f, f2 - cn.M(19.0f)));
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
                                        if (ml6.e(360928)) {
                                            if (this.M) {
                                            }
                                            float f622 = this.a0;
                                            z4 = chatActivityEnterView.w1;
                                            z5 = pl4.z(!z4 ? 1.0f : 0.0f, f622, 0.18f, f622);
                                            this.a0 = z5;
                                            if (Math.abs((!z4 ? 1.0f : 0.0f) - z5) > f17) {
                                            }
                                            if (!p3) {
                                            }
                                            if (!this.Q) {
                                                float interpolation52 = (1.0f - this.a0) * k93.g.getInterpolation(this.L);
                                                int save5 = canvas.save();
                                                float A3 = bxb.A(gn0Var.t, 1.4f, 0.878f, chatActivityEnterView.Y4 * f20 * f21 * f24 * interpolation52);
                                                canvas.scale(A3, A3, i2 + chatActivityEnterView.n5, f37);
                                                gn0Var.a(i2 + chatActivityEnterView.n5, f37, canvas, gn0Var.d);
                                                canvas.restoreToCount(save5);
                                                float A22 = bxb.A(gn0Var2.t, 1.4f, 0.926f, chatActivityEnterView.Y4 * f20 * f21 * f24 * interpolation52);
                                                int save22 = canvas.save();
                                                canvas.scale(A22, A22, i2 + chatActivityEnterView.n5, f37);
                                                gn0Var2.a(i2 + chatActivityEnterView.n5, f37, canvas, gn0Var2.d);
                                                canvas.restoreToCount(save22);
                                            }
                                        }
                                        if (chatActivityEnterView.l5) {
                                            f4 = Math.max(f4, cn.M(19.0f));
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
                                e = ml6.e(360928);
                                gn0 gn0Var3 = this.n;
                                gn0 gn0Var22 = this.h;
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
                                if (ml6.e(360928)) {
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
                            e = ml6.e(360928);
                            gn0 gn0Var32 = this.n;
                            gn0 gn0Var222 = this.h;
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
                            if (ml6.e(360928)) {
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
                                f84 = yw2.C(f84, 0.6f, 0.4f, 0.0f);
                            }
                            k93 k93Var2 = k93.j;
                            float interpolation6 = k93Var2.getInterpolation(f85);
                            float interpolation7 = k93Var2.getInterpolation(f84);
                            if (!chatActivityEnterView.l0()) {
                                M = (cn.M(16.0f) * interpolation6) + f46;
                            } else if (chatActivityEnterView.U6 > f9) {
                                float M6 = cn.M(19.0f);
                                if (chatActivityEnterView.L0(fArr2)) {
                                    M6 = fArr2[i];
                                }
                                M = cn.V1(f46, M6, chatActivityEnterView.U6);
                            } else {
                                M = f46;
                            }
                            f4 = M * (1.0f - interpolation7);
                            if (ml6.e(360928)) {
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
                                    e = ml6.e(360928);
                                    gn0 gn0Var322 = this.n;
                                    gn0 gn0Var2222 = this.h;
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
                                    if (ml6.e(360928)) {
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
                        e = ml6.e(360928);
                        gn0 gn0Var3222 = this.n;
                        gn0 gn0Var22222 = this.h;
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
                        if (ml6.e(360928)) {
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
            super.onMeasure(i, View.MeasureSpec.makeMeasureSpec(cn.M(194.0f), TLObject.FLAG_30));
            float measuredWidth = getMeasuredWidth() * 0.35f;
            if (measuredWidth > cn.M(140.0f)) {
                measuredWidth = cn.M(140.0f);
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
    /* compiled from: r8-map-id-91fc5936baae86a6e7268a75c25593473f6f95633d1974227af35a8af3c87efe */
    public class SlideTextView extends View {
        public StaticLayout H;
        public StaticLayout I;
        public boolean J;
        public boolean K;
        public final Rect L;
        public k3a M;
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
            boolean z = cn.q.x <= cn.M(320.0f);
            this.O = z;
            TextPaint textPaint = new TextPaint(1);
            this.a = textPaint;
            textPaint.setTextSize(cn.M(z ? 13.0f : 15.0f));
            TextPaint textPaint2 = new TextPaint(1);
            this.b = textPaint2;
            hd9.o(textPaint2, cn.M(15.0f));
            int i = d7c.Fl;
            float f = ChatActivityEnterView.s9;
            paint.setColor(ChatActivityEnterView.this.M0(i));
            paint.setStyle(Paint.Style.STROKE);
            paint.setStrokeWidth(cn.O(z ? 1.0f : 1.6f));
            paint.setStrokeCap(Paint.Cap.ROUND);
            paint.setStrokeJoin(Paint.Join.ROUND);
            String M0 = uo6.M0(2131744840, null);
            this.d = M0;
            String M02 = uo6.M0(2131752532, "Cancel");
            this.e = M02;
            this.x = M0.toLowerCase().indexOf(M02.toLowerCase());
            b();
        }

        public final void a() {
            this.r = 1.0f;
        }

        public final void b() {
            int i = d7c.Yf;
            float f = ChatActivityEnterView.s9;
            ChatActivityEnterView chatActivityEnterView = ChatActivityEnterView.this;
            int M0 = chatActivityEnterView.M0(i);
            TextPaint textPaint = this.a;
            textPaint.setColor(M0);
            int i2 = d7c.Xf;
            int M02 = chatActivityEnterView.M0(i2);
            this.b.setColor(M02);
            textPaint.getAlpha();
            this.s = r4.getAlpha();
            k3a g0 = d7c.g0(cn.M(60.0f), 0, mr2.p(chatActivityEnterView.M0(i2), 26));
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
            k3a k3aVar = this.M;
            if (k3aVar != null) {
                k3aVar.jumpToCurrentState();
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
                int M2 = cn.M(16.0f) + staticLayout.getWidth();
                int M0 = (cn.B(chatActivityEnterView.M0(d7c.X5)) >= 0.5f || (lVar = chatActivityEnterView.G2) == null) ? chatActivityEnterView.M0(d7c.Yf) : lVar.s.getColor();
                TextPaint textPaint = this.a;
                textPaint.setColor(M0);
                boolean p3 = chatActivityEnterView.p3();
                float alpha = Color.alpha(M0);
                float f9 = this.n;
                textPaint.setAlpha((int) (alpha * (p3 ? Utilities.i(1.0f - (f9 / 0.4f), 1.0f, 0.0f) : 1.0f - f9) * this.r));
                float f10 = this.s;
                float f11 = this.n;
                if (p3) {
                    f11 = Utilities.i((f11 - 0.4f) / 0.6f, 1.0f, 0.0f);
                }
                this.b.setAlpha((int) (f10 * f11));
                int color = textPaint.getColor();
                Paint paint = this.c;
                paint.setColor(color);
                boolean z = this.O;
                if (z) {
                    this.w = cn.M(16.0f);
                } else {
                    System.currentTimeMillis();
                    System.currentTimeMillis();
                    if (this.n == 0.0f && this.r > 0.8f) {
                        float currentTimeMillis = (System.currentTimeMillis() % 2000) / 2000.0f;
                        this.w = (-cn.M(6.0f)) * (currentTimeMillis < 0.5f ? (currentTimeMillis * 4.0f) - 1.0f : 3.0f - (currentTimeMillis * 4.0f));
                    }
                }
                int i3 = this.x;
                boolean z2 = i3 >= 0;
                int M3 = cn.M(5.0f) + ((int) ((getMeasuredWidth() - this.f) / 2.0f));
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
                float M4 = (((((1.0f - f14) * f13) * this.r) + f12) - (f * f14)) + cn.M(16.0f);
                float M5 = z2 ? 0.0f : this.n * cn.M(12.0f);
                if (this.n != 1.0f) {
                    boolean p32 = chatActivityEnterView.p3();
                    float translationX = (chatActivityEnterView.F2.getTranslationX() * 0.3f) + ((1.0f - this.r) * ((-getMeasuredWidth()) / 4.0f));
                    if (p32) {
                        float min = Math.min(0.0f, translationX);
                        float M6 = cn.M(110.0f);
                        float f15 = (1.0f - (1.0f / ((((-min) * 0.55f) / M6) + 1.0f))) * M6;
                        float f16 = ((1.0f - this.r) * ((-getMeasuredWidth()) / 4.0f)) - f15;
                        textPaint.setAlpha((int) (textPaint.getAlpha() * bs1.v(f15, cn.M(140.0f), 1.0f, 0.0f)));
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
                    if (!p32) {
                        h22 h22Var = chatActivityEnterView.c1;
                        canvas2.clipRect((h22Var == null ? 0.0f : h22Var.getLeftProperty()) + cn.M(f8), 0.0f, getMeasuredWidth(), getMeasuredHeight());
                    }
                    canvas2.save();
                    int i4 = (int) f4;
                    canvas2.translate((i4 - cn.M(z ? 7.0f : 10.0f)) + f7, f5);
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
                    M = (f4 + f2) - (cn.M(f6) * this.n);
                } else {
                    measuredHeight -= cn.M(12.0f) - f5;
                    M = i;
                }
                Rect rect = this.L;
                rect.set((int) M, (int) measuredHeight, (int) (this.I.getWidth() + M), (int) (this.I.getHeight() + measuredHeight));
                rect.inset(-cn.M(f6), -cn.M(f6));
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
                    path.setLastPoint(cn.O(2.5f), f - cn.O(3.12f));
                    this.y.lineTo(0.0f, f);
                    this.y.lineTo(cn.O(2.5f), cn.O(3.12f) + f);
                } else {
                    float f2 = measuredHeight2;
                    path.setLastPoint(cn.O(4.0f), f2 - cn.O(5.0f));
                    this.y.lineTo(0.0f, f2);
                    this.y.lineTo(cn.O(4.0f), cn.O(5.0f) + f2);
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
                    chatActivityEnterView.R3.v1(5, 0, chatActivityEnterView.S ? Integer.MAX_VALUE : 0, chatActivityEnterView.G8, 0L, true);
                    c02 c02Var = chatActivityEnterView.N0;
                    chatActivityEnterView.G8 = 0L;
                    c02Var.setEffect(0L);
                } else {
                    chatActivityEnterView.R3.u0(0);
                    MediaController.x().A0(0, 0, false, chatActivityEnterView.S);
                }
                chatActivityEnterView.T3 = null;
                chatActivityEnterView.V3 = null;
                chatActivityEnterView.W3 = null;
                chatActivityEnterView.a2 = 0L;
                chatActivityEnterView.x3 = false;
                i57 e0 = i57.e0(chatActivityEnterView.U);
                long j2 = chatActivityEnterView.I3;
                wx1 wx1Var = chatActivityEnterView.H3;
                if (wx1Var != null && wx1Var.B4) {
                    j = wx1Var.c();
                }
                e0.F1(j2, j, null);
                chatActivityEnterView.K2(2, true);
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

    public ChatActivityEnterView(Activity activity, j5b j5bVar, wx1 wx1Var, boolean z, z6c z6cVar) {
        super(activity);
        String str;
        int i;
        y12 y12Var;
        this.h = 1.0f;
        this.n = 1.0f;
        this.r = 1.0f;
        this.s = 1.0f;
        this.I = 1.0f;
        this.J = 1.0f;
        this.M = 0.0f;
        byte b = 1;
        this.N = true;
        int i2 = yuc.w0;
        this.U = i2;
        this.V = k5.a(i2);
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
        this.t1 = new gz1(this, b);
        this.C1 = 1.0f;
        this.F1 = new SparseArray();
        this.Q1 = new Paint(1);
        this.T1 = new int[2];
        this.U1 = new int[2];
        this.Z1 = new wd(this, (byte) 19);
        this.n2 = 1.0f;
        this.X2 = -1;
        this.b3 = true;
        this.v3 = -1.0f;
        this.w3 = cn.M(80.0f);
        this.F3 = new int[2];
        this.Q3 = true;
        this.g4 = -1;
        this.i4 = true;
        this.j4 = new e02(this, b2);
        this.k4 = new bi0(this);
        this.l4 = new q02(Integer.class, "translationY", b2);
        this.m4 = new b(Float.class, "scale");
        this.n4 = new d(Float.class, "controlsScale");
        this.o4 = new Paint(1);
        this.B4 = new g(this);
        this.C4 = new rp((int[]) null);
        this.D4 = new Paint(1);
        this.J4 = new RectF();
        this.K4 = new Rect();
        this.L4 = new Rect();
        this.P4 = new e02(this, (byte) 3);
        this.Q4 = new qz1(this, (byte) 4);
        this.R4 = new qz1(this, (byte) 0);
        this.S4 = new qz1(this, (byte) 1);
        this.T4 = new qz1(this, (byte) 2);
        this.U4 = new qz1(this, (byte) 3);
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
        this.B5 = new ntf(b3);
        this.c6 = new Paint(2);
        this.e6 = new ky1(this, (byte) 7);
        this.h6 = 1.0f;
        this.i6 = 1.0f;
        this.j6 = 1.0f;
        this.l6 = true;
        this.o6 = new Paint();
        this.p6 = 1.0f;
        this.r6 = new ky1(this, (byte) 12);
        this.u6 = true;
        this.C6 = -1;
        this.K6 = new int[2];
        this.L6 = new int[2];
        this.M6 = new RectF();
        this.O6 = new RectF();
        this.Q6 = new RectF();
        this.Z6 = new ky1(this, b3);
        this.a7 = new e02(this, (byte) 2);
        this.e7 = new float[2];
        this.f7 = new float[2];
        this.g7 = new int[2];
        this.l7 = new ky1(this, (byte) 23);
        k93 k93Var = k93.h;
        this.m7 = new io(this, 0L, 280L, k93Var);
        this.n7 = new io(this, 0L, 280L, k93Var);
        this.o7 = new gc(this, (byte) 4);
        this.r7 = new nr2[1];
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
        this.b9 = new io(this, 0L, 280L, k93Var);
        this.c9 = new io(this, 0L, 280L, k93Var);
        paint.setXfermode(new PorterDuffXfermode(PorterDuff.Mode.DST_OUT));
        paint.setShader(linearGradient);
        k93 k93Var2 = ff2.V;
        this.f9 = new gg4(0, this, k93Var2, 250L);
        this.g9 = new ep0(1, this, k93Var2, 250L, false);
        this.h9 = new ep0(2, this, k93Var, 320L, false);
        this.i9 = new ep0(3, this, k93Var, 320L, false);
        this.m9 = new int[2];
        this.n9 = new int[2];
        this.N4 = z6cVar;
        this.O4 = z;
        this.a3 = z && !cn.E && (wx1Var == null || !wx1Var.isInBubbleMode());
        Paint paint2 = new Paint(1);
        this.I2 = paint2;
        paint2.setColor(M0(d7c.Mf));
        setFocusable(true);
        setFocusableInTouchMode(true);
        byte b4 = 0;
        setWillNotDraw(false);
        setClipChildren(false);
        v28.f(this.U).b(this, v28.n2);
        v28.f(this.U).b(this, v28.q2);
        v28.f(this.U).b(this, v28.r2);
        v28.f(this.U).b(this, v28.o2);
        v28.f(this.U).b(this, v28.d6);
        v28.f(this.U).b(this, v28.g4);
        v28.f(this.U).b(this, v28.p2);
        v28.f(this.U).b(this, v28.m2);
        v28.f(this.U).b(this, v28.s);
        v28.f(this.U).b(this, v28.t2);
        v28.f(this.U).b(this, v28.v2);
        v28.f(this.U).b(this, v28.g2);
        v28.f(this.U).b(this, v28.B0);
        v28.f(this.U).b(this, v28.K);
        v28.f(this.U).b(this, v28.p1);
        v28.f(this.U).b(this, v28.u2);
        v28.f(this.U).b(this, v28.U2);
        v28.f(this.U).b(this, v28.b3);
        v28.f(this.U).b(this, v28.o5);
        v28.f(this.U).b(this, v28.W3);
        v28.e().b(this, v28.r4);
        this.G3 = activity;
        this.H3 = wx1Var;
        if (wx1Var != null) {
            this.y3 = wx1Var.getClassGuid();
        }
        this.e2 = j5bVar;
        this.f2 = j5bVar;
        j5bVar.setDelegate(this);
        this.t3 = cq7.g1().getBoolean("send_by_enter", false);
        rz1 rz1Var = new rz1(this, activity, b4);
        this.r2 = rz1Var;
        rz1Var.setClipChildren(false);
        rz1Var.setClipToPadding(false);
        rz1Var.setPadding(0, cn.M(1.0f), 0, 0);
        addView(rz1Var, eff.d(-1, -2.0f, 83, 0.0f, 1.0f, 0.0f, 0.0f));
        rz1 rz1Var2 = new rz1(this, activity, b);
        this.q2 = rz1Var2;
        rz1Var2.setClipChildren(false);
        rz1Var.addView(rz1Var2, eff.d(-1, -2.0f, 80, 0.0f, 0.0f, 44.0f, 0.0f));
        tz1 tz1Var = new tz1(this, activity);
        this.U0 = tz1Var;
        tz1Var.setContentDescription(uo6.M0(2131754880, null));
        tz1Var.setFocusable(true);
        int M = cn.M(7.5f);
        tz1Var.setPadding(M, M, M, M);
        int i3 = d7c.Fl;
        PorterDuff.Mode mode = PorterDuff.Mode.SRC_IN;
        f8c.s(tz1Var, i3, z6cVar, mode);
        int i4 = d7c.c6;
        int M0 = M0(i4);
        float M2 = cn.M(19.0f);
        int M3 = cn.M(1.0f);
        int M4 = cn.M(3.0f);
        tz1Var.setBackground(d7c.U(M2, M0, M3, M4, M3, M4));
        tz1Var.setOnClickListener(new sy1(this, (byte) 3));
        rz1Var2.addView(tz1Var, eff.d(44, 44.0f, 83, 2.0f, 0.0f, 0.0f, 0.0f));
        U1(false, false);
        ImageView imageView = new ImageView(activity);
        this.V0 = imageView;
        ImageView.ScaleType scaleType = ImageView.ScaleType.CENTER;
        imageView.setScaleType(scaleType);
        imageView.setImageResource(R.drawable.menu_delete_old);
        f8c.s(imageView, i3, z6cVar, mode);
        int M02 = M0(i4);
        float M5 = cn.M(19.0f);
        int M6 = cn.M(1.0f);
        int M7 = cn.M(3.0f);
        imageView.setBackground(d7c.U(M5, M02, M6, M7, M6, M7));
        imageView.setVisibility(8);
        imageView.setContentDescription(uo6.M0(2131753991, null));
        imageView.setOnClickListener(new te1((Object) this, (Object) z6cVar, (byte) 10));
        rz1Var2.addView(imageView, eff.d(44, 44.0f, 83, 2.0f, 0.0f, 0.0f, 0.0f));
        if (z) {
            int i5 = wx1Var != null ? wx1Var.k4 : -1;
            r7c r7cVar = new r7c((byte) 3, activity, this);
            this.h2 = r7cVar;
            r7cVar.setOrientation(0);
            r7cVar.setEnabled(false);
            r7cVar.setClipChildren(false);
            rz1Var2.addView(r7cVar, eff.d(-2, 44.0f, 85, 0.0f, 0.0f, 44.0f, 0.0f));
            if (i5 != 9) {
                ImageView imageView2 = new ImageView(activity);
                this.A2 = imageView2;
                c93 c93Var = new c93(activity, R.drawable.input_notify_on);
                this.i0 = c93Var;
                imageView2.setImageDrawable(c93Var);
                this.i0.a(this.Y2, false);
                if (this.Y2) {
                    str = "AccDescrChanSilentOn";
                    i = 2131754902;
                } else {
                    str = "AccDescrChanSilentOff";
                    i = 2131754903;
                }
                imageView2.setContentDescription(uo6.M0(i, str));
                f8c.s(imageView2, i3, z6cVar, PorterDuff.Mode.MULTIPLY);
                imageView2.setScaleType(scaleType);
                k3a d0 = d7c.d0(M0(i4), 1, -1);
                b8c M8 = f8c.M(i4);
                imageView2.setBackground(d0);
                f8c.j(imageView2, d0, null, M8, z6cVar);
                imageView2.setVisibility((!this.Z2 || ((y12Var = this.R3) != null && y12Var.Z())) ? 8 : 0);
                r7cVar.addView(imageView2, eff.o(44, 44));
                imageView2.setOnClickListener(new uz1(this, wx1Var, activity));
            }
            vz1 vz1Var = new vz1(this, activity, b4);
            this.j2 = vz1Var;
            vz1Var.setScaleType(scaleType);
            f8c.s(vz1Var, i3, z6cVar, PorterDuff.Mode.MULTIPLY);
            vz1Var.setImageResource(R.drawable.msg_input_attach2);
            k3a d02 = d7c.d0(M0(i4), 1, -1);
            b8c M9 = f8c.M(i4);
            vz1Var.setBackground(d02);
            f8c.j(vz1Var, d02, null, M9, z6cVar);
            rz1Var2.addView(vz1Var, eff.e(44, 44, 85));
            vz1Var.setOnClickListener(new sy1(this, (byte) 4));
            vz1Var.setContentDescription(uo6.M0(2131754917, null));
            G2(1);
        }
        ImageView imageView3 = new ImageView(activity);
        this.l2 = imageView3;
        ud udVar = new ud(activity);
        this.k2 = udVar;
        imageView3.setImageDrawable(udVar);
        imageView3.setScaleType(scaleType);
        PorterDuff.Mode mode2 = PorterDuff.Mode.MULTIPLY;
        f8c.s(imageView3, i3, z6cVar, mode2);
        k3a d03 = d7c.d0(M0(i4), 1, cn.M(16.0f));
        b8c M10 = f8c.M(i4);
        imageView3.setBackground(d03);
        f8c.j(imageView3, d03, null, M10, z6cVar);
        rz1Var.addView(imageView3, eff.d(44, 44.0f, 51, 0.0f, 1.0f, 0.0f, 0.0f));
        imageView3.setContentDescription(uo6.M0(2131755003, null));
        slf.a(imageView3);
        imageView3.setOnClickListener(new sy1(this, (byte) 8));
        imageView3.setVisibility(8);
        imageView3.setAlpha(0.0f);
        imageView3.setScaleX(0.6f);
        imageView3.setScaleY(0.6f);
        ImageView imageView4 = new ImageView(activity);
        this.m2 = imageView4;
        imageView4.setImageResource(R.drawable.iv_fullscreen);
        imageView4.setScaleType(scaleType);
        f8c.s(imageView4, i3, z6cVar, mode2);
        k3a d04 = d7c.d0(M0(i4), 1, cn.M(16.0f));
        b8c M11 = f8c.M(i4);
        imageView4.setBackground(d04);
        f8c.j(imageView4, d04, null, M11, z6cVar);
        rz1Var.addView(imageView4, eff.d(44, 44.0f, 53, 0.0f, 1.0f, 0.0f, 0.0f));
        imageView4.setContentDescription(uo6.M0(2131753986, null));
        slf.a(imageView4);
        imageView4.setOnClickListener(new sy1(this, (byte) 10));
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
        f8c.s(imageView5, d7c.Ql, z6cVar, mode);
        rz1Var.addView(imageView5, eff.e(44, 44, 85));
        rz1 rz1Var3 = new rz1(this, activity, (byte) 2);
        this.s2 = rz1Var3;
        rz1Var3.setClipChildren(false);
        rz1Var3.setClipToPadding(false);
        rz1Var.addView(rz1Var3, eff.e(100, 44, 85));
        a aVar = new a(this, activity, z6cVar);
        this.d1 = aVar;
        aVar.setSoundEffectsEnabled(false);
        rz1Var3.addView(aVar, eff.e(44, 44, 85));
        aVar.setFocusable(true);
        aVar.setImportantForAccessibility(1);
        Drawable mutate = getResources().getDrawable(R.drawable.input_mic).mutate();
        this.E4 = mutate;
        f8c.x(this, mutate, i3, z6cVar, mode2);
        Drawable mutate2 = getResources().getDrawable(R.drawable.input_video).mutate();
        this.F4 = mutate2;
        f8c.x(this, mutate2, i3, z6cVar, mode2);
        a02 a02Var = new a02(this, activity);
        this.f1 = a02Var;
        a02Var.setImportantForAccessibility(2);
        int M12 = cn.M(10.0f);
        a02Var.setPadding(M12, M12, M12, M12);
        aVar.addView(a02Var, eff.c(44.0f, 44));
        ImageView imageView6 = new ImageView(activity);
        this.T0 = imageView6;
        imageView6.setVisibility(4);
        imageView6.setScaleType(ImageView.ScaleType.CENTER_INSIDE);
        b02 b02Var = new b02();
        this.H2 = b02Var;
        imageView6.setImageDrawable(b02Var);
        imageView6.setContentDescription(uo6.M0(2131752532, "Cancel"));
        imageView6.setSoundEffectsEnabled(false);
        imageView6.setScaleX(0.1f);
        imageView6.setScaleY(0.1f);
        imageView6.setAlpha(0.0f);
        k3a d05 = d7c.d0(M0(i4), 1, -1);
        b8c M13 = f8c.M(i4);
        imageView6.setBackground(d05);
        f8c.j(imageView6, d05, null, M13, z6cVar);
        rz1Var3.addView(imageView6, eff.e(44, 44, 85));
        imageView6.setOnClickListener(new sy1(this, (byte) 12));
        c02 c02Var = new c02(this, activity, d() ? R.drawable.input_schedule : R.drawable.send_plane_24, z6cVar);
        this.N0 = c02Var;
        c02Var.setVisibility(4);
        c02Var.setContentDescription(uo6.M0(2131745196, null));
        c02Var.setSoundEffectsEnabled(false);
        c02Var.setScaleX(0.1f);
        c02Var.setScaleY(0.1f);
        c02Var.setAlpha(0.0f);
        rz1Var3.addView(c02Var, eff.e(100, 44, 85));
        c02Var.setOnClickListener(new sy1(this, (byte) 16));
        byte b5 = 1;
        c02Var.setOnLongClickListener(new qy1(this, b5));
        if (cn.E1()) {
            rz1Var3.setOnLongClickListener(new qy1(this, b5));
        }
        ama amaVar = new ama(activity, z6cVar);
        this.M0 = amaVar;
        amaVar.setVisibility(4);
        amaVar.setOnClickListener(new sy1(this, (byte) 19));
        rz1Var3.addView(amaVar, eff.e(44, 44, 85));
        f22 f22Var = new f22(activity);
        q4b q4bVar = (q4b) f22Var.c;
        this.J0 = f22Var;
        q4bVar.setTextSize(16);
        f22Var.invalidate();
        f22Var.setVisibility(4);
        f22Var.setSoundEffectsEnabled(false);
        f22Var.setScaleX(0.1f);
        f22Var.setScaleY(0.1f);
        f22Var.setAlpha(0.0f);
        f22Var.setPadding(cn.M(14.0f), 0, cn.M(14.0f), 0);
        q4bVar.setGravity(21);
        f22Var.invalidate();
        q4bVar.setTextColor(M0(i3));
        f22Var.invalidate();
        rz1Var3.addView(f22Var, eff.e(74, 44, 85));
        f22Var.setOnClickListener(new sy1(this, (byte) 22));
        f22Var.setOnLongClickListener(new qy1(this, b4));
        SharedPreferences f1 = cq7.f1();
        this.p3 = f1.getInt("kbd_height", cn.M(200.0f));
        this.q3 = f1.getInt("kbd_height_land3", cn.M(200.0f));
        d2(false, false);
        R(false);
        L();
        d0();
    }

    public static float A3(float f, float f2, float f3, float f4, float f5, float f6) {
        return bxb.A(f6, 0.2f, 0.9f, Utilities.i((((float) Math.hypot(f3 - f, f4 - f2)) / Math.max(1.0f, Math.abs(f5))) * 1.1f, 0.6f, 0.26f));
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
        co[] coVarArr;
        boolean z;
        int i2;
        int i3;
        TLRPC.ChatFull P0;
        TLRPC.TL_messages_stickerSet b0;
        Object obj;
        int i4;
        ArrayList<TLRPC.Document> arrayList;
        ArrayList<TLRPC.Document> arrayList2;
        Object obj2;
        ArrayList<TLRPC.Document> arrayList3;
        boolean z2 = false;
        if (charSequence != null && eVar != null && !yuc.h(i).p() && yuc.h(i).e() != j && (charSequence instanceof Spanned) && (coVarArr = (co[]) ((Spanned) charSequence).getSpans(0, charSequence.length(), co.class)) != null) {
            int i5 = 0;
            while (i5 < coVarArr.length) {
                co coVar = coVarArr[i5];
                if (coVar != null) {
                    TLRPC.Document document = coVar.document;
                    if (document == null) {
                        i3 = i;
                        document = rn.e(i3, coVar.getDocumentId());
                    } else {
                        i3 = i;
                    }
                    long documentId = coVarArr[i5].getDocumentId();
                    if (document == null) {
                        ArrayList u0 = i57.e0(i3).u0(5);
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
                        ArrayList arrayList5 = i57.e0(i3).w0[1];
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
                                        TLRPC.TL_messages_stickerSet o0 = i57.e0(i3).o0(tL_inputStickerSetID, true);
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
                    if (document != null && (P0 = cq7.w1(i3).P0(-j)) != null && P0.emojiset != null && (b0 = i57.e0(i3).b0(P0.emojiset)) != null) {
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
                    if (document == null || !qh7.y3(document)) {
                        b61.b0(eVar).r(document, cn.W2(uo6.M0(2131743313, "UnlockPremiumEmojiHint")), uo6.M0(2131746599, "PremiumMore"), new ti0(eVar, (byte) 1)).j();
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
    public qh7 getThreadMessage() {
        wx1 wx1Var = this.H3;
        if (wx1Var != null) {
            return wx1Var.q4;
        }
        return null;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public int getThreadMessageId() {
        qh7 qh7Var;
        wx1 wx1Var = this.H3;
        if (wx1Var == null || (qh7Var = wx1Var.q4) == null) {
            return 0;
        }
        return qh7Var.i1();
    }

    private String getTopicKeyString() {
        wx1 wx1Var = this.H3;
        if (wx1Var == null || !wx1Var.B4) {
            return String.valueOf(this.I3);
        }
        return this.I3 + "_" + wx1Var.c();
    }

    public static ValueAnimator j3(ValueAnimator valueAnimator, float f, float f2, final float f3, float f4, ValueAnimator.AnimatorUpdateListener animatorUpdateListener) {
        if (valueAnimator != null) {
            valueAnimator.cancel();
        }
        ValueAnimator ofFloat = ValueAnimator.ofFloat(f, f2);
        ofFloat.addUpdateListener(animatorUpdateListener);
        final float f5 = 1.6f * f3;
        ofFloat.setDuration((long) (1000.0f * f5));
        ofFloat.setStartDelay(0L);
        final float f6 = 1.0f - f4;
        ofFloat.setInterpolator(new TimeInterpolator() { // from class: vy1
            @Override // android.animation.TimeInterpolator
            public final float getInterpolation(float f7) {
                float f8 = ChatActivityEnterView.s9;
                float d = j0d.d(f5 * f7, f3, f6);
                if (f7 >= 1.0f) {
                    return 1.0f;
                }
                return d;
            }
        });
        ofFloat.start();
        return ofFloat;
    }

    public static float k3(View view) {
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
        Collections.sort(arrayList, i57.j2);
        SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder(jx4.a(charSequence, false));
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
                            fsc fscVar = new fsc("" + ((TLRPC.TL_inputMessageEntityMentionName) messageEntity).user_id.user_id, 3, null);
                            int i2 = messageEntity.offset;
                            spannableStringBuilder.setSpan(fscVar, i2, messageEntity.length + i2, 33);
                        } else if (messageEntity instanceof TLRPC.TL_messageEntityMentionName) {
                            if (messageEntity.offset + messageEntity.length < spannableStringBuilder.length() && spannableStringBuilder.charAt(messageEntity.offset + messageEntity.length) == ' ') {
                                messageEntity.length++;
                            }
                            fsc fscVar2 = new fsc("" + ((TLRPC.TL_messageEntityMentionName) messageEntity).user_id, 3, null);
                            int i3 = messageEntity.offset;
                            spannableStringBuilder.setSpan(fscVar2, i3, messageEntity.length + i3, 33);
                        } else if (messageEntity instanceof TLRPC.TL_messageEntityCode) {
                            v5c v5cVar = new v5c();
                            v5cVar.a |= 4;
                            w5c w5cVar = new w5c(v5cVar, 0);
                            int i4 = messageEntity.offset;
                            i57.f(w5cVar, i4, messageEntity.length + i4, spannableStringBuilder, true);
                        } else if (!(messageEntity instanceof TLRPC.TL_messageEntityPre)) {
                            if (messageEntity instanceof TLRPC.TL_messageEntityBold) {
                                v5c v5cVar2 = new v5c();
                                v5cVar2.a |= 1;
                                w5c w5cVar2 = new w5c(v5cVar2, 0);
                                int i5 = messageEntity.offset;
                                i57.f(w5cVar2, i5, messageEntity.length + i5, spannableStringBuilder, true);
                            } else if (messageEntity instanceof TLRPC.TL_messageEntityItalic) {
                                v5c v5cVar3 = new v5c();
                                v5cVar3.a |= 2;
                                w5c w5cVar3 = new w5c(v5cVar3, 0);
                                int i6 = messageEntity.offset;
                                i57.f(w5cVar3, i6, messageEntity.length + i6, spannableStringBuilder, true);
                            } else if (messageEntity instanceof TLRPC.TL_messageEntityStrike) {
                                v5c v5cVar4 = new v5c();
                                v5cVar4.a |= 8;
                                w5c w5cVar4 = new w5c(v5cVar4, 0);
                                int i7 = messageEntity.offset;
                                i57.f(w5cVar4, i7, messageEntity.length + i7, spannableStringBuilder, true);
                            } else if (messageEntity instanceof TLRPC.TL_messageEntityUnderline) {
                                v5c v5cVar5 = new v5c();
                                v5cVar5.a |= 16;
                                w5c w5cVar5 = new w5c(v5cVar5, 0);
                                int i8 = messageEntity.offset;
                                i57.f(w5cVar5, i8, messageEntity.length + i8, spannableStringBuilder, true);
                            } else if (messageEntity instanceof TLRPC.TL_messageEntityTextUrl) {
                                esc escVar = new esc(messageEntity.url, null);
                                int i9 = messageEntity.offset;
                                spannableStringBuilder.setSpan(escVar, i9, messageEntity.length + i9, 33);
                            } else if (messageEntity instanceof TLRPC.TL_messageEntityFormattedDate) {
                                v5c v5cVar6 = new v5c();
                                v5cVar6.a |= 128;
                                int i10 = messageEntity.offset;
                                v5cVar6.b = i10;
                                v5cVar6.c = i10 + messageEntity.length;
                                v5cVar6.d = messageEntity;
                                int i11 = messageEntity.offset;
                                jx4 jx4Var = new jx4(spannableStringBuilder.subSequence(i11, messageEntity.length + i11).toString(), v5cVar6, (TLRPC.TL_messageEntityFormattedDate) messageEntity);
                                int i12 = messageEntity.offset;
                                spannableStringBuilder.setSpan(jx4Var, i12, messageEntity.length + i12, 33);
                            } else if (messageEntity instanceof TLRPC.TL_messageEntitySpoiler) {
                                v5c v5cVar7 = new v5c();
                                v5cVar7.a |= 256;
                                w5c w5cVar6 = new w5c(v5cVar7, 0);
                                int i13 = messageEntity.offset;
                                i57.f(w5cVar6, i13, messageEntity.length + i13, spannableStringBuilder, true);
                            } else if (messageEntity instanceof TLRPC.TL_messageEntityCustomEmoji) {
                                TLRPC.TL_messageEntityCustomEmoji tL_messageEntityCustomEmoji = (TLRPC.TL_messageEntityCustomEmoji) messageEntity;
                                co coVar = tL_messageEntityCustomEmoji.document != null ? new co(tL_messageEntityCustomEmoji.document, fontMetricsInt) : new co(tL_messageEntityCustomEmoji.document_id, fontMetricsInt);
                                int i14 = messageEntity.offset;
                                spannableStringBuilder.setSpan(coVar, i14, messageEntity.length + i14, 33);
                            }
                        }
                    }
                } catch (Exception e) {
                    rk4.g(e, true);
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
                        li9.e(spannableStringBuilder, i18, i21, z4);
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
                li9.e(spannableStringBuilder, i18, spannableStringBuilder.length(), z4);
            }
        } else {
            z = true;
        }
        CharSequence m = s24.m(new SpannableStringBuilder(spannableStringBuilder), fontMetricsInt, false, null, 0);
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
                rk4.g(e2, z);
            }
        }
        return m;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void setHintGlass(ss5 ss5Var) {
        wx1 wx1Var = this.H3;
        if (wx1Var != null) {
            ss5Var.l(wx1Var.P, null);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void setSlowModeButtonVisible(boolean z) {
        int i;
        int i2 = z ? 0 : 8;
        f22 f22Var = this.J0;
        f22Var.setVisibility(i2);
        if (z) {
            i = cn.M(f22Var.b ? 26.0f : 16.0f);
        } else {
            i = 0;
        }
        u02 u02Var = this.I0;
        if (u02Var == null || u02Var.getPaddingRight() == i) {
            return;
        }
        this.I0.setPadding(0, cn.M(9.0f), i, cn.M(10.0f));
    }

    public static int v3(int[] iArr, int i) {
        for (int i2 = 0; i2 < 7; i2++) {
            if (i <= iArr[i2]) {
                return i2;
            }
        }
        return 7;
    }

    public static float w3(int i) {
        int i2 = i * 668265261;
        int i3 = (i2 ^ (i2 >>> 15)) * (-2048144789);
        return ((i3 ^ (i3 >>> 13)) >>> 8) / 1.6777216E7f;
    }

    public static int x3(int i) {
        return (Color.blue(i) + ((Color.green(i) * 6) + (Color.red(i) * 3))) / 10;
    }

    public static float z3(float f, float f2, float f3) {
        float i = Utilities.i((f3 - f) / (f2 - f), 1.0f, 0.0f);
        return bxb.B(i, 2.0f, 3.0f, i * i);
    }

    public final boolean A(boolean z) {
        return SystemClock.uptimeMillis() < this.W8 || z || this.T3 != null || c1() || s3();
    }

    /* JADX WARN: Removed duplicated region for block: B:41:0x01f9  */
    /* JADX WARN: Removed duplicated region for block: B:43:0x0238  */
    /* JADX WARN: Removed duplicated region for block: B:46:0x023b  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void A0(FrameLayout frameLayout, Canvas canvas, float f, float f2, float f3, float f4) {
        ho0 ho0Var;
        pm9 pm9Var = this.l1;
        float trimProgress = (pm9Var == null || !this.M1) ? 0.0f : pm9Var.getTrimProgress();
        if (trimProgress <= 0.0f || this.l1.getVisibility() != 0) {
            return;
        }
        pm9 pm9Var2 = this.l1;
        if (pm9Var2.V0 == null && f4 > f3) {
            pm9Var2.getLocationInWindow(this.x5);
            float trimHandleX = this.l1.getTrimHandleX() + r10[0];
            float O = cn.O(6.0f);
            float O2 = cn.O(11.0f);
            float trimWindowTop = ((this.l1.getTrimWindowTop() + r10[1]) - cn.O(4.0f)) - O;
            u9d u9dVar = this.u1;
            ho0 ho0Var2 = null;
            j9d j9dVar = u9dVar != null ? u9dVar.R : null;
            float fieldBottomInWindow = j9dVar != null ? j9dVar.getFieldBottomInWindow() : Float.NaN;
            if (!Float.isNaN(fieldBottomInWindow) && trimWindowTop < cn.O(2.0f) + fieldBottomInWindow && trimWindowTop > fieldBottomInWindow - cn.O(40.0f)) {
                trimWindowTop = Math.min(cn.O(2.0f) + fieldBottomInWindow, (trimWindowTop + O) - cn.O(2.0f));
            }
            String trimBubbleText = this.l1.getTrimBubbleText();
            float M = cn.M(13.0f);
            TextPaint textPaint = this.r5;
            textPaint.setTextSize(M);
            textPaint.setTypeface(cn.r1("fonts/rmedium.ttf"));
            textPaint.setColor(-1);
            float measureText = textPaint.measureText(trimBubbleText);
            float O3 = cn.O(23.0f) + measureText;
            float O4 = cn.O(29.0f);
            float max = Math.max(cn.M(8.0f), Math.min((cn.q.x - cn.M(8.0f)) - O3, trimHandleX - (O3 / 2.0f)));
            RectF rectF = this.w5;
            rectF.set(max, trimWindowTop - O4, max + O3, trimWindowTop);
            float i = Utilities.i(trimHandleX, rectF.right - cn.M(16.0f), rectF.left + cn.M(16.0f));
            this.u5.rewind();
            float f5 = O4 / 2.0f;
            this.u5.addRoundRect(rectF, f5, f5, Path.Direction.CW);
            this.v5.rewind();
            float f6 = i - O2;
            this.v5.moveTo(f6, trimWindowTop - cn.O(2.0f));
            this.v5.lineTo(f6, trimWindowTop);
            float f7 = trimWindowTop + O;
            float f8 = trimWindowTop;
            this.v5.cubicTo(i - cn.O(6.5f), f8, i - cn.O(3.2f), f7, i, f7);
            Path path = this.v5;
            float O5 = cn.O(3.2f) + i;
            float O6 = cn.O(6.5f) + i;
            float f9 = i + O2;
            path.cubicTo(O5, f7, O6, f8, f9, f8);
            this.v5.lineTo(f9, f8 - cn.O(2.0f));
            this.v5.close();
            this.u5.op(this.v5, Path.Op.UNION);
            canvas.save();
            canvas.translate(-f, -f2);
            canvas.clipRect(-100000.0f, f3, 100000.0f, f4);
            float V1 = cn.V1(0.8f, 1.0f, trimProgress);
            canvas.scale(V1, V1, i, f7);
            canvas.translate(0.0f, (1.0f - trimProgress) * cn.M(6.0f));
            jo0 jo0Var = this.N1;
            if (jo0Var != null) {
                boolean z = frameLayout != this;
                ho0Var2 = z ? this.z5 : this.A5;
                if (ho0Var2 == null) {
                    ho0Var = jo0Var.c(frameLayout, this.B5, false);
                    ho0Var.s(0.0f);
                    ho0Var.a0 = 0.0f;
                    if (z) {
                        this.z5 = ho0Var;
                    } else {
                        this.A5 = ho0Var;
                    }
                    if (ho0Var != null) {
                        canvas.save();
                        canvas.clipPath(this.u5);
                        canvas.translate(f, f2);
                        ho0Var.setBounds((int) Math.floor(rectF.left - f), (int) Math.floor(rectF.top - f2), (int) Math.ceil(rectF.right - f), (int) Math.ceil(f7 - f2));
                        ho0Var.setAlpha((int) (trimProgress * 255.0f));
                        ho0Var.draw(canvas);
                        canvas.restore();
                    }
                    int q1 = d7c.q1((ho0Var == null ? 0.5f : 0.6f) * trimProgress, -16777216);
                    Paint paint = this.s5;
                    paint.setColor(q1);
                    canvas.drawPath(this.u5, paint);
                    Paint.Style style = Paint.Style.STROKE;
                    Paint paint2 = this.t5;
                    paint2.setStyle(style);
                    paint2.setStrokeWidth(cn.O(0.66f));
                    paint2.setColor(d7c.q1(0.16f * trimProgress, -1));
                    canvas.drawPath(this.u5, paint2);
                    textPaint.setAlpha((int) (trimProgress * 255.0f));
                    canvas.drawText(trimBubbleText, rectF.centerX() - (measureText / 2.0f), rectF.centerY() - ((textPaint.ascent() + textPaint.descent()) / 2.0f), textPaint);
                    canvas.restore();
                }
            }
            ho0Var = ho0Var2;
            if (ho0Var != null) {
            }
            int q12 = d7c.q1((ho0Var == null ? 0.5f : 0.6f) * trimProgress, -16777216);
            Paint paint3 = this.s5;
            paint3.setColor(q12);
            canvas.drawPath(this.u5, paint3);
            Paint.Style style2 = Paint.Style.STROKE;
            Paint paint22 = this.t5;
            paint22.setStyle(style2);
            paint22.setStrokeWidth(cn.O(0.66f));
            paint22.setColor(d7c.q1(0.16f * trimProgress, -1));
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
    
        if (android.text.TextUtils.isEmpty(r1 == null ? "" : cn.q1(r1.getTextToUse())) == false) goto L120;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void A2(boolean z) {
        vz1 vz1Var;
        if (this.O4) {
            wx1 wx1Var = this.H3;
            boolean z2 = (wx1Var == null || wx1Var.j6) ? z : false;
            boolean N0 = N0();
            boolean z3 = this.p9 != 1 && this.I3 > 0;
            vz1 vz1Var2 = this.p2;
            boolean z4 = vz1Var2 != null && vz1Var2.getVisibility() == 0;
            byte b = 8;
            if (!N0 && !this.h3 && this.f3 == null) {
                vz1 vz1Var3 = this.p2;
                if (vz1Var3 != null) {
                    vz1Var3.setVisibility(8);
                }
            } else if (this.f3 != null) {
                if (Z0() && this.X2 == 1 && this.f3.is_persistent) {
                    vz1 vz1Var4 = this.p2;
                    if (vz1Var4 != null && vz1Var4.getVisibility() != 8) {
                        this.p2.setVisibility(8);
                    }
                } else {
                    X();
                    if (this.p2.getVisibility() != 0) {
                        this.p2.setVisibility(0);
                    }
                    this.M2.a(R.drawable.input_bot2, true);
                    this.p2.setContentDescription(uo6.M0(2131754914, "AccDescrBotKeyboard"));
                }
            } else if (z3) {
                vz1 vz1Var5 = this.p2;
                if (vz1Var5 != null) {
                    vz1Var5.setVisibility(8);
                }
            } else {
                X();
                this.M2.a(R.drawable.input_bot1, true);
                this.p2.setContentDescription(uo6.M0(2131754915, "AccDescrBotCommands"));
                this.p2.setVisibility(0);
            }
            if (z3) {
                Y();
            }
            vz1 vz1Var6 = this.p2;
            boolean z5 = (vz1Var6 != null && vz1Var6.getVisibility() == 0) != z4;
            cs0 cs0Var = this.p0;
            byte b2 = 2;
            if (cs0Var != null) {
                boolean z6 = cs0Var.x;
                cs0Var.setWebView(this.p9 == 3);
                cs0 cs0Var2 = this.p0;
                String M0 = this.p9 == 2 ? uo6.M0(2131752834, null) : this.m0;
                if (M0 == null) {
                    cs0Var2.getClass();
                    M0 = uo6.M0(2131752834, null);
                }
                String str = cs0Var2.n;
                boolean z7 = str == null || !str.equals(M0);
                cs0Var2.n = M0;
                cs0Var2.r = null;
                cs0Var2.requestLayout();
                cn.X3(this.p0, z3, 0.5f, true, z2);
                z5 = z5 || z7 || z6 != this.p0.x;
            }
            if (z5 && z2) {
                tz1 tz1Var = this.U0;
                Float valueOf = Float.valueOf(tz1Var.getX());
                HashMap hashMap = this.F0;
                hashMap.put(tz1Var, valueOf);
                u02 u02Var = this.I0;
                if (u02Var != null) {
                    hashMap.put(u02Var, Float.valueOf(u02Var.getX()));
                }
                vz1 vz1Var7 = this.p2;
                boolean z8 = vz1Var7 != null && vz1Var7.getVisibility() == 0;
                if (z8 != z4 && (vz1Var = this.p2) != null) {
                    vz1Var.setVisibility(0);
                    if (z8) {
                        this.p2.setAlpha(0.0f);
                        this.p2.setScaleX(0.1f);
                        this.p2.setScaleY(0.1f);
                    } else if (!z8) {
                        this.p2.setAlpha(1.0f);
                        this.p2.setScaleX(1.0f);
                        this.p2.setScaleY(1.0f);
                    }
                    cn.W3(this.p2, z8, 0.1f, true, 1.0f, true, new oy1(this, b));
                }
            }
            vz1 vz1Var8 = this.p2;
            if (vz1Var8 != null && vz1Var8.getVisibility() == 0) {
                u02 u02Var2 = this.I0;
            }
            b2 = this.t7;
            G2(b2);
        }
    }

    public final AnimatorSet B() {
        AnimatorSet animatorSet = new AnimatorSet();
        r7c r7cVar = this.h2;
        animatorSet.playTogether(ObjectAnimator.ofFloat(r7cVar, (Property<r7c, Float>) View.SCALE_X, 1.0f), ObjectAnimator.ofFloat(r7cVar, (Property<r7c, Float>) View.SCALE_Y, 1.0f));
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
    public final void B0(Canvas canvas, f02 f02Var) {
        float f;
        Bitmap bitmap;
        Paint paint;
        long j = this.a2;
        if (j <= 0) {
            j = f02Var.getVideoLength();
        }
        if (j <= 0 || f02Var.getWidth() == 0) {
            return;
        }
        long e = hd9.e((long) (Math.max(0.0f, f02Var.getRightProgress() - f02Var.getLeftProgress()) * j), 1000.0f, 1);
        if (e != this.F7 || this.E7 == null) {
            this.F7 = e;
            this.E7 = String.format(Locale.US, "%d:%02d", Long.valueOf(e / 60), Long.valueOf(e % 60));
        }
        float M = cn.M(12.0f);
        TextPaint textPaint = this.x7;
        textPaint.setTextSize(M);
        textPaint.setTypeface(cn.o());
        textPaint.setColor(-1);
        float O = cn.O(9.0f) + cn.O(24.0f) + textPaint.measureText(this.E7);
        float O2 = cn.O(22.0f);
        float width = f02Var.getWidth() - cn.M(24.0f);
        float leftProgress = (f02Var.getLeftProgress() * width) + cn.M(12.0f);
        float rightProgress = (f02Var.getRightProgress() * width) + cn.M(12.0f);
        float f2 = (leftProgress + rightProgress) / 2.0f;
        float height = f02Var.getHeight() / 2.0f;
        if (rightProgress - leftProgress >= cn.M(16.0f) + O) {
            RectF rectF = cn.P;
            float f3 = O / 2.0f;
            float f4 = O2 / 2.0f;
            rectF.set(f2 - f3, height - f4, f2 + f3, height + f4);
            canvas.save();
            this.C7.rewind();
            this.C7.addRoundRect(rectF, f4, f4, Path.Direction.CW);
            canvas.clipPath(this.C7);
            ArrayList arrayList = f02Var.w;
            RectF rectF2 = f02Var.j0;
            boolean z = f02Var.S;
            RectF rectF3 = this.D7;
            if (z && !arrayList.isEmpty() && f02Var.getMeasuredWidth() != 0) {
                f02Var.g(rectF2);
                if (f02Var.h0 != null) {
                    f = 2.0f;
                } else {
                    f = 2.0f;
                }
                int max = Math.max(8, (int) (rectF2.width() / 8.0f));
                int max2 = Math.max(4, (int) (rectF2.height() / 8.0f));
                try {
                    Bitmap bitmap2 = f02Var.h0;
                    if (bitmap2 == null || bitmap2.getWidth() != max || f02Var.h0.getHeight() != max2) {
                        Bitmap bitmap3 = f02Var.h0;
                        if (bitmap3 != null) {
                            bitmap3.recycle();
                        }
                        f02Var.h0 = Bitmap.createBitmap(max, max2, Bitmap.Config.ARGB_8888);
                    }
                    f02Var.h0.eraseColor(0);
                    Canvas canvas2 = new Canvas(f02Var.h0);
                    canvas2.scale(max / rectF2.width(), max2 / rectF2.height());
                    canvas2.translate(-rectF2.left, -rectF2.top);
                    f02Var.b(canvas2, (int) rectF2.top, new Paint(2));
                    Utilities.stackBlurBitmap(f02Var.h0, 3);
                    f02Var.i0 = arrayList.size();
                    rectF3.set(rectF2);
                    bitmap = f02Var.h0;
                } catch (Throwable th) {
                    rk4.g(th, true);
                }
                if (bitmap != null) {
                    canvas.drawBitmap(bitmap, (Rect) null, rectF3, this.A7);
                }
                canvas.drawColor(1711276032);
                canvas.restore();
                float O3 = cn.O(1.0f) + ((cn.O(6.0f) + (cn.O(7.0f) + rectF.left)) - cn.O(4.8f));
                float O4 = cn.O(11.0f);
                this.B7.rewind();
                float f5 = O4 / f;
                this.B7.moveTo(O3, height - f5);
                this.B7.lineTo(cn.O(9.6f) + O3, height);
                this.B7.lineTo(O3, f5 + height);
                this.B7.close();
                paint = this.y7;
                paint.setColor(-1);
                if (!(paint.getPathEffect() instanceof CornerPathEffect)) {
                    paint.setPathEffect(new CornerPathEffect(cn.O(1.6f)));
                }
                canvas.drawPath(this.B7, paint);
                canvas.drawText(this.E7, cn.O(24.0f) + rectF.left, height - ((textPaint.ascent() + textPaint.descent()) / f), textPaint);
            }
            f = 2.0f;
            bitmap = null;
            if (bitmap != null) {
            }
            canvas.drawColor(1711276032);
            canvas.restore();
            float O32 = cn.O(1.0f) + ((cn.O(6.0f) + (cn.O(7.0f) + rectF.left)) - cn.O(4.8f));
            float O42 = cn.O(11.0f);
            this.B7.rewind();
            float f52 = O42 / f;
            this.B7.moveTo(O32, height - f52);
            this.B7.lineTo(cn.O(9.6f) + O32, height);
            this.B7.lineTo(O32, f52 + height);
            this.B7.close();
            paint = this.y7;
            paint.setColor(-1);
            if (!(paint.getPathEffect() instanceof CornerPathEffect)) {
            }
            canvas.drawPath(this.B7, paint);
            canvas.drawText(this.E7, cn.O(24.0f) + rectF.left, height - ((textPaint.ascent() + textPaint.descent()) / f), textPaint);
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
        bi6 bi6Var;
        int K0;
        View m;
        s02 s02Var = this.q0;
        if (s02Var != null) {
            int childCount = s02Var.c.getChildCount();
            int i = 0;
            for (int i2 = 0; i2 < childCount; i2++) {
                View childAt = this.q0.c.getChildAt(i2);
                if (i2 < 4) {
                    i += childAt.getMeasuredHeight();
                }
            }
            j5b j5bVar = this.e2;
            if (i > 0) {
                d = y50.d(childCount > 4 ? 12.0f : 0.0f, (j5bVar.getMeasuredHeight() - i) - cn.M(8.0f), 0);
            } else {
                d = this.r0.c.size() > 4 ? y50.d(162.8f, j5bVar.getMeasuredHeight(), 0) : y50.d((Math.max(1, Math.min(4, this.r0.c.size())) * 36) + 8, j5bVar.getMeasuredHeight(), 0);
            }
            if (this.q0.c.getPaddingTop() != d) {
                this.q0.c.setTopGlowOffset(d);
                if (this.T8 == -1 && this.q0.getVisibility() == 0 && this.q0.c.getLayoutManager() != null && (K0 = (bi6Var = (bi6) this.q0.c.getLayoutManager()).K0()) >= 0 && (m = bi6Var.m(K0)) != null) {
                    this.T8 = K0;
                    this.U8 = m.getTop() - this.q0.c.getPaddingTop();
                }
                this.q0.c.setPadding(0, d, 0, cn.M(8.0f));
            }
        }
    }

    public final boolean C() {
        cs0 cs0Var = this.p0;
        return cs0Var != null && cs0Var.w;
    }

    public final void C0(boolean z) {
        vz1 vz1Var = this.j2;
        if (vz1Var != null) {
            vz1Var.invalidate();
        }
        r7c r7cVar = this.h2;
        if (r7cVar == null || this.Q2 || this.x3 || s3() || this.T3 != null) {
            return;
        }
        u02 u02Var = this.I0;
        if (u02Var == null || u02Var.length() <= 0) {
            this.W8 = 0L;
            if (z) {
                this.I = 0.0f;
                z2();
            }
            D1();
            this.y = 0.0f;
            this.X8 = cn.M(8.0f);
            z2();
            ValueAnimator ofFloat = ValueAnimator.ofFloat(cn.M(8.0f), 0.0f);
            ofFloat.addUpdateListener(new oy1(this, (byte) 18));
            AnimatorSet animatorSet = new AnimatorSet();
            animatorSet.playTogether(ObjectAnimator.ofFloat(r7cVar, this.R4, 1.0f), ofFloat, B());
            if (vz1Var != null) {
                ViewPropertyAnimator viewPropertyAnimator = this.i2;
                if (viewPropertyAnimator != null) {
                    viewPropertyAnimator.cancel();
                    this.i2 = null;
                }
                if (z || vz1Var.getAlpha() < 0.05f) {
                    this.n2 = 0.0f;
                    vz1Var.setAlpha(0.0f);
                    vz1Var.setScaleX(0.88f);
                    vz1Var.setScaleY(0.88f);
                }
                this.n2 = 1.0f;
                animatorSet.playTogether(ObjectAnimator.ofFloat(vz1Var, (Property<vz1, Float>) View.ALPHA, 1.0f), ObjectAnimator.ofFloat(vz1Var, (Property<vz1, Float>) View.SCALE_X, 1.0f), ObjectAnimator.ofFloat(vz1Var, (Property<vz1, Float>) View.SCALE_Y, 1.0f));
            }
            animatorSet.setDuration(220L);
            animatorSet.setInterpolator(k93.h);
            animatorSet.start();
        }
    }

    public final void C1(ss5 ss5Var) {
        float f;
        c02 c02Var = this.N0;
        if (c02Var == null || getWidth() == 0) {
            return;
        }
        u02 u02Var = this.I0;
        Editable text = u02Var != null ? u02Var.getText() : null;
        if (text == null || TextUtils.isEmpty(text.toString().trim())) {
            if (ss5Var.c0) {
                ss5Var.f(true);
                return;
            }
            return;
        }
        getLocationInWindow(this.K6);
        boolean z = c02Var.getParent() instanceof View;
        int[] iArr = this.L6;
        if (z) {
            ((View) c02Var.getParent()).getLocationInWindow(iArr);
            iArr[0] = c02Var.getLeft() + iArr[0];
            iArr[1] = c02Var.getTop() + iArr[1];
        } else {
            c02Var.getLocationInWindow(iArr);
        }
        float width = c02Var.getWidth() / 2.0f;
        RectF rectF = this.M6;
        c02Var.d(rectF);
        if (rectF.width() > 0.0f) {
            float f2 = rectF.top;
            float centerX = rectF.centerX();
            f = f2;
            width = centerX;
        } else {
            f = 0.0f;
        }
        RectF rectF2 = c02Var.B0;
        if (rectF2 != null && rectF2.width() > 0.0f && Math.abs(rectF2.width() - rectF2.height()) < 1.0f) {
            width = rectF2.centerX();
        }
        float f3 = (iArr[0] - r1[0]) + width;
        float M = ((iArr[1] - r1[1]) + f) - cn.M(5.0f);
        int max = Math.max(0, Math.min(cn.M(8.0f), (int) Math.floor((getWidth() - f3) - cn.M(28.0f))));
        if (ss5Var.getPaddingRight() != max) {
            ss5Var.setPadding(cn.M(8.0f), 0, max, 0);
        }
        ss5Var.q(1.0f, -((getWidth() - max) - f3));
        float M2 = M - cn.M(200.0f);
        if (Math.abs(ss5Var.getTranslationY() - M2) > 0.5f) {
            ss5Var.setTranslationY(M2);
        }
    }

    public final void C2(boolean z) {
        if (this.p9 != 1 && this.I3 > 0) {
            Y();
        }
        cs0 cs0Var = this.p0;
        if (cs0Var != null) {
            cs0Var.setWebView(N0());
        }
        A2(z);
    }

    public final boolean D() {
        t12 E = E();
        return (TextUtils.equals(E.a, this.U2.a) && i57.N(this.U2.b, E.b)) ? false : true;
    }

    public final h12 D0(qh7 qh7Var, boolean z) {
        h12 h12Var = new h12(qh7Var.K1, qh7Var.k, true, true);
        if (z) {
            u02 u02Var = this.I0;
            CharSequence[] charSequenceArr = {u02Var == null ? "" : u02Var.getTextToUse()};
            ArrayList Z = i57.e0(this.U).Z(charSequenceArr, true, true);
            SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder(charSequenceArr[0].toString());
            qh7.b(spannableStringBuilder, Z, true, true, false, true, 0);
            h12Var.z = qh7.O5(s24.m(spannableStringBuilder, d7c.i2.getFontMetricsInt(), false, null, 0), Z, d7c.i2.getFontMetricsInt(), false);
        }
        return h12Var;
    }

    public final void D1() {
        r7c r7cVar = this.h2;
        if (r7cVar != null) {
            boolean z = this.I < 0.05f || r7cVar.getVisibility() != 0 || r7cVar.getAlpha() < 0.05f;
            if (z && this.I >= 0.05f) {
                this.I = 0.0f;
                z2();
            }
            if (z && this.y > cn.M(8.0f)) {
                this.y = cn.M(8.0f);
                z2();
            }
            if (z) {
                r7cVar.setPivotX(r7cVar.getWidth());
                r7cVar.setPivotY(r7cVar.getHeight() / 2.0f);
                r7cVar.setScaleX(0.88f);
                r7cVar.setScaleY(0.88f);
            }
        }
    }

    public final void D2() {
        u02 u02Var = this.I0;
        boolean z = false;
        j2((u02Var == null || u02Var.getLineCount() <= 2 || this.I0.getText() == null || TextUtils.isEmpty(this.I0.getText().toString().trim())) ? false : true);
        u02 u02Var2 = this.I0;
        if (u02Var2 != null && u02Var2.getLineCount() > 2 && this.I0.getText() != null && !TextUtils.isEmpty(this.I0.getText().toString().trim())) {
            z = true;
        }
        q2(z);
    }

    public final t12 E() {
        u02 u02Var = this.I0;
        CharSequence[] charSequenceArr = {cn.q1(u02Var == null ? "" : u02Var.getTextToUse())};
        ArrayList Z = i57.e0(this.U).Z(charSequenceArr, true, true);
        CharSequence charSequence = charSequenceArr[0];
        int size = Z.size();
        for (int i = 0; i < size; i++) {
            TLRPC.MessageEntity messageEntity = (TLRPC.MessageEntity) Z.get(i);
            if (messageEntity.offset + messageEntity.length > charSequence.length()) {
                messageEntity.length = charSequence.length() - messageEntity.offset;
            }
        }
        t12 t12Var = new t12();
        t12Var.a = charSequence.toString();
        t12Var.b = Z;
        return t12Var;
    }

    public final void E0() {
        if (this.B6 != null || this.I0 == null) {
            return;
        }
        ju3 ju3Var = new ju3(this.I0);
        this.B6 = ju3Var;
        ju3Var.C = true;
        ju3Var.D = true;
        ju3Var.F = 0.0f;
        ju3Var.E = cn.M(5.0f);
        de2 I0 = I0();
        if (I0 != null) {
            if (this.N6 == null) {
                this.N6 = new wt3();
            }
            if (I0.n == null) {
                I0.n = new e31((Object) this, (Object) I0, (byte) 20);
            }
        }
        int max = Math.max(this.I0.getWidth(), cn.q.x);
        ju3 ju3Var2 = this.B6;
        int M = cn.M(160.0f);
        ju3Var2.getClass();
        ceb cebVar = ju3Var2.c;
        if (max <= 0 || M <= 0) {
            return;
        }
        int M2 = (cn.M(4.0f) + max) * M;
        int[] iArr = ju3Var2.G;
        if (iArr == null || iArr.length < M2) {
            try {
                ju3Var2.G = new int[M2];
            } catch (Throwable unused) {
            }
        }
        try {
            Bitmap createBitmap = Bitmap.createBitmap(cn.M(24.0f), cn.M(12.0f), Bitmap.Config.ARGB_8888);
            Canvas canvas = new Canvas(createBitmap);
            canvas.drawColor(-16777216);
            int i = ju3Var2.w;
            int i2 = ju3Var2.x;
            ju3Var2.w = 0;
            ju3Var2.x = createBitmap.getHeight();
            int f = ju3Var2.f(64, createBitmap, true);
            for (int i3 = 0; i3 < f; i3++) {
                float[] fArr = ju3Var2.i;
                int i4 = i3 * 3;
                cebVar.h(fArr[i4], fArr[i4 + 1], 1.0f, -1.0f, 0.05f, 0.0f);
            }
            cebVar.b(canvas, 1.0f);
            cebVar.a();
            ju3Var2.k = 0;
            ju3Var2.w = i;
            ju3Var2.x = i2;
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
                s24.m(spannableStringBuilder, this.I0.getPaint().getFontMetricsInt(), false, null, 0);
            }
            this.I0.setText(spannableStringBuilder);
            this.I0.setSelection(i + charSequence.length());
        } catch (Exception e) {
            rk4.g(e, true);
        }
    }

    public final void E2() {
        float f = (1.0f - this.D1) * this.B1;
        float V1 = f > 0.0f ? cn.V1(1.0f, 0.6f, f) : 1.0f;
        float f2 = this.r * this.h * V1;
        tz1 tz1Var = this.U0;
        tz1Var.setScaleX(f2);
        tz1Var.setScaleY(this.r * this.h * V1);
        tz1Var.setAlpha((1.0f - f) * this.s * this.n);
    }

    public final float F(boolean z) {
        float f;
        float f2;
        ep0 ep0Var = this.g9;
        gg4 gg4Var = this.f9;
        if (z) {
            f = gg4Var.h ? gg4Var.g : gg4Var.f;
            f2 = ep0Var.f ? 1.0f : 0.0f;
        } else {
            f = gg4Var.f;
            f2 = ep0Var.e;
        }
        return ((this.y2 != null ? r2.getMeasuredHeight() : 0) * f2) + f;
    }

    public final st3 F0() {
        st3 st3Var = this.m1;
        if (st3Var != null) {
            return st3Var;
        }
        st3 st3Var2 = new st3(getContext(), new e(this));
        this.m1 = st3Var2;
        return st3Var2;
    }

    public final void F1() {
        g2(false, true, false, true);
        o2(0, 0, false, true);
        if (getEditField() != null && !TextUtils.isEmpty(getEditField().getText())) {
            getEditField().setText("");
        }
        this.x3 = false;
        a02 a02Var = this.f1;
        if (a02Var != null) {
            a02Var.setVisibility(0);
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
        qh7 qh7Var;
        TLRPC.ReplyMarkup replyMarkup;
        TLRPC.ReplyMarkup replyMarkup2;
        u02 u02Var = this.I0;
        if (u02Var != null) {
            CharSequence charSequence = this.e;
            boolean z4 = false;
            if (charSequence != null) {
                u02Var.s(charSequence, z);
                u02 u02Var2 = this.I0;
                String str3 = this.f;
                j04 j04Var = u02Var2.y0;
                if (j04Var != null) {
                    if (!uo6.a0 && z) {
                        z4 = true;
                    }
                    j04Var.t(str3, z4, true);
                    return;
                }
                return;
            }
            if (!this.D0 && !Y0()) {
                SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder(" d ".concat(uo6.M0(2131746785, "PlainTextRestrictedHint")));
                spannableStringBuilder.setSpan(new nr2(R.drawable.msg_mini_lock3, 0), 1, 2, 0);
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
            R2();
            wx1 wx1Var = this.H3;
            boolean z5 = wx1Var != null && wx1Var.k4 == 8 && wx1Var.m4;
            long Q1 = wx1Var != null ? wx1Var.getMessagesController().Q1(wx1Var.a()) : 0L;
            if (Q1 > 0) {
                Q1 *= getMessagesCount();
            }
            int i2 = wx1Var != null ? wx1Var.k4 : -1;
            if (i2 == 9) {
                this.I0.setHintText(uo6.M0(2131742241, null));
                return;
            }
            if (i2 == 5) {
                if ("hello".equalsIgnoreCase(wx1Var.j4)) {
                    this.I0.setHintText(uo6.M0(2131752710, null));
                    return;
                }
                boolean equalsIgnoreCase = "away".equalsIgnoreCase(wx1Var.j4);
                u02 u02Var3 = this.I0;
                if (equalsIgnoreCase) {
                    u02Var3.setHintText(uo6.M0(2131752779, null));
                    return;
                } else {
                    u02Var3.setHintText(uo6.M0(2131752615, null));
                    return;
                }
            }
            nr2[] nr2VarArr = this.r7;
            if (z5) {
                this.I0.setHintText(Q1 > 0 ? eib.b1(uo6.a0(null, null, 2131743852, uo6.E((int) Q1, ','), nr2VarArr)) : uo6.a0(null, null, 2131743853, new Object[0]));
                nr2 nr2Var = nr2VarArr[0];
                if (nr2Var != null) {
                    nr2Var.K = 0.9f;
                    return;
                }
                return;
            }
            if (this.T2 != null) {
                this.I0.setHintText(uo6.M0(2131752649, null));
                return;
            }
            qh7 qh7Var2 = this.L3;
            if (qh7Var2 != null && (replyMarkup2 = qh7Var2.k.reply_markup) != null && !TextUtils.isEmpty(replyMarkup2.placeholder)) {
                this.I0.s(this.L3.k.reply_markup.placeholder, z);
                return;
            }
            if (this.R2 != null) {
                this.I0.setHintText(this.S2 ? uo6.M0(2131752504, null) : uo6.M0(2131743377, null));
                return;
            }
            if (Q1 > 0) {
                this.I0.setHintText(eib.h1(false, uo6.a0(null, null, 2131743375, uo6.E((int) Q1, ',')), nr2VarArr));
                nr2 nr2Var2 = nr2VarArr[0];
                if (nr2Var2 != null) {
                    nr2Var2.K = 0.9f;
                    return;
                }
                return;
            }
            if (this.b1 && (qh7Var = this.e3) != null && (replyMarkup = qh7Var.k.reply_markup) != null && !TextUtils.isEmpty(replyMarkup.placeholder)) {
                this.I0.s(this.e3.k.reply_markup.placeholder, z);
                return;
            }
            if (wx1Var != null && wx1Var.a8()) {
                qh7 qh7Var3 = this.M3;
                if (qh7Var3 != null && (tL_forumTopic = qh7Var3.j1) != null && (str2 = tL_forumTopic.title) != null) {
                    this.I0.s(uo6.a0(null, null, 2131743374, str2), z);
                    return;
                }
                TLRPC.TL_forumTopic g = cq7.w1(this.U).m4.g(wx1Var.e.id, 1L);
                if (g == null || (str = g.title) == null) {
                    this.I0.s(uo6.M0(2131743377, null), z);
                    return;
                } else {
                    this.I0.s(uo6.a0(null, null, 2131743374, str), z);
                    return;
                }
            }
            if (im3.y(this.I3)) {
                TLRPC.Chat O0 = cq7.w1(this.V.a).O0(Long.valueOf(-this.I3));
                TLRPC.ChatFull P0 = cq7.w1(this.V.a).P0(-this.I3);
                z3 = fh2.V(O0);
                z2 = !z3 && fh2.M(O0, P0, false) == (-this.I3);
            } else {
                z2 = false;
                z3 = false;
            }
            if (z2) {
                this.I0.setHintText(uo6.M0(2131745194, "SendAnonymously"));
                return;
            }
            TLRPC.User b2 = cq7.w1(this.V.a).b2(Long.valueOf(this.I3));
            if (b2 != null && b2.bot_forum_view && !b2.bot_forum_can_manage_topics && wx1Var != null && !wx1Var.B4) {
                this.I0.setHintText(uo6.M0(2131745189, null));
                return;
            }
            if (wx1Var != null && wx1Var.r8() && !wx1Var.B4) {
                boolean z6 = wx1Var.q4 != null && wx1Var.z4;
                u02 u02Var4 = this.I0;
                if (z6) {
                    u02Var4.setHintText(uo6.M0(2131751928, null));
                    return;
                } else {
                    u02Var4.setHintText(uo6.M0(2131745825, "Reply"));
                    return;
                }
            }
            if (!z3) {
                this.I0.setHintText(uo6.M0(2131743377, null));
                return;
            }
            boolean z7 = this.Y2;
            u02 u02Var5 = this.I0;
            if (z7) {
                u02Var5.s(uo6.M0(2131752216, "ChannelSilentBroadcast"), z);
            } else {
                u02Var5.s(uo6.M0(2131752383, "ChannelBroadcast"), z);
            }
        }
    }

    public final boolean G() {
        u02 u02Var;
        Editable text;
        wx1 wx1Var = this.H3;
        if (wx1Var == null || wx1Var.B() || this.n6) {
            return false;
        }
        st3 st3Var = this.m1;
        if (st3Var == null || !st3Var.q()) {
            return this.v2 ? this.w2 != null : (this.T3 != null || (u02Var = this.I0) == null || (text = u02Var.getText()) == null || TextUtils.isEmpty(text.toString().trim())) ? false : true;
        }
        return false;
    }

    public final u9d G0() {
        u9d u9dVar = this.u1;
        if (u9dVar != null) {
            return u9dVar;
        }
        u9d u9dVar2 = new u9d(getContext(), new c(this));
        this.u1 = u9dVar2;
        return u9dVar2;
    }

    public final void G1() {
        if (this.M1 || this.V1 != null) {
            cn.r(this.Z1);
            ValueAnimator valueAnimator = this.Y1;
            if (valueAnimator != null) {
                valueAnimator.cancel();
                this.Y1 = null;
            }
            dad dadVar = this.V1;
            if (dadVar != null) {
                if (dadVar.c.hasFocus()) {
                    cn.x1(this.V1.c);
                    this.V1.c.clearFocus();
                }
                this.V1.setCollapsing(true);
            }
            this.W1 = false;
            this.d6 = false;
            b2(false);
            x(0.0f);
            pm9 pm9Var = this.l1;
            if (pm9Var != null) {
                pm9Var.setVisibility(8);
            }
            yi9 yi9Var = this.k1;
            if (yi9Var != null) {
                yi9Var.setVisibility(0);
            }
            l lVar = this.G2;
            if (lVar != null) {
                this.f6 = 0.0f;
                lVar.setTranslationY(this.g6 + this.l9);
            }
            c02 c02Var = this.N0;
            if (c02Var != null) {
                cn.r(this.e6);
                c02Var.setIconDimmed(false);
            }
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final void G2(int i) {
        ImageView imageView;
        d02 d02Var;
        int M;
        d02 d02Var2;
        vz1 vz1Var;
        st3 st3Var;
        int M2;
        a aVar;
        this.t7 = i;
        if (this.I0 != null) {
            qh7 qh7Var = this.R2;
            if (qh7Var == null || qh7Var.D5()) {
                FrameLayout.LayoutParams layoutParams = (FrameLayout.LayoutParams) this.I0.getLayoutParams();
                int i2 = layoutParams.rightMargin;
                boolean z = this.n6;
                c02 c02Var = this.N0;
                if (z && this.o9) {
                    layoutParams.rightMargin = Math.max(0, c02Var.l() - cn.M(44.0f)) + cn.M(this.p5 ? 50.0f : 2.0f);
                } else if ((i == 1 || i == 2) && !(this.o1 && (st3Var = this.m1) != null && st3Var.r())) {
                    vz1 vz1Var2 = this.p2;
                    if (vz1Var2 == null || vz1Var2.getVisibility() != 0 || (d02Var2 = this.B2) == null || d02Var2.getVisibility() != 0 || (vz1Var = this.j2) == null || vz1Var.getVisibility() != 0) {
                        vz1 vz1Var3 = this.p2;
                        if ((vz1Var3 == null || vz1Var3.getVisibility() != 0) && (((imageView = this.A2) == null || imageView.getVisibility() != 0) && ((d02Var = this.B2) == null || d02Var.getTag() == null))) {
                            M = cn.M(50.0f);
                            layoutParams.rightMargin = M;
                        } else {
                            M = cn.M(98.0f);
                            layoutParams.rightMargin = M;
                        }
                    } else {
                        M = cn.M(146.0f);
                        layoutParams.rightMargin = M;
                    }
                    if (this.p5) {
                        layoutParams.rightMargin = cn.M(48.0f) + M;
                    }
                } else {
                    d02 d02Var3 = this.B2;
                    if (d02Var3 == null || d02Var3.getTag() == null) {
                        layoutParams.rightMargin = cn.M(2.0f);
                    } else {
                        layoutParams.rightMargin = cn.M(50.0f);
                    }
                }
                if (l0() && this.x3) {
                    u02 u02Var = this.I0;
                    View view = u02Var == null ? null : (View) u02Var.getParent();
                    if (view == null || view.getWidth() == 0 || (aVar = this.d1) == null || aVar.getWidth() == 0) {
                        M2 = cn.M(28.0f);
                    } else {
                        rz1 rz1Var = this.s2;
                        if (rz1Var != null && rz1Var.getWidth() > 0 && view.getParent() == rz1Var.getParent() && aVar.getParent() == rz1Var) {
                            M2 = Math.max(cn.M(2.0f), Math.round((view.getWidth() + view.getLeft()) - ((((aVar.getWidth() / 2.0f) + (aVar.getLeft() + rz1Var.getLeft())) - cn.O(41.0f)) - cn.M(8.0f))));
                        } else if (view.isAttachedToWindow() && aVar.isAttachedToWindow()) {
                            view.getLocationInWindow(new int[2]);
                            aVar.getLocationInWindow(new int[2]);
                            M2 = Math.max(cn.M(2.0f), Math.round((view.getWidth() + r2[0]) - ((((aVar.getWidth() / 2.0f) + (r3[0] - aVar.getTranslationX())) - cn.O(41.0f)) - cn.M(8.0f))));
                        } else {
                            M2 = cn.M(28.0f);
                        }
                    }
                    layoutParams.rightMargin = M2;
                }
                if (W0()) {
                    layoutParams.rightMargin = cn.M(14.0f) - cn.M(44.0f);
                } else {
                    layoutParams.rightMargin = Math.max(layoutParams.rightMargin, Math.max(0, c02Var.l() - cn.M(44.0f)));
                    c02 c02Var2 = this.x2;
                    if (c02Var2 != null && c02Var2.getVisibility() == 0) {
                        layoutParams.rightMargin = Math.max(layoutParams.rightMargin, Math.max(0, this.x2.l() - cn.M(44.0f)));
                    }
                }
                if (i2 != layoutParams.rightMargin) {
                    this.I0.setLayoutParams(layoutParams);
                }
                rz1 rz1Var2 = this.i1;
                if (rz1Var2 != null) {
                    FrameLayout.LayoutParams layoutParams2 = (FrameLayout.LayoutParams) rz1Var2.getLayoutParams();
                    layoutParams2.rightMargin = this.R2 == null ? y50.d(44.0f, c02Var.l(), 0) : 0;
                    this.i1.setLayoutParams(layoutParams2);
                }
            }
        }
    }

    public final void H() {
        b6 b6Var = this.h1;
        if (b6Var != null) {
            b6Var.setVisibility(8);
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
        P2(true);
    }

    public final void H1() {
        if (this.G7 && this.H7) {
            l3();
            this.x8 = SystemClock.uptimeMillis();
        }
        h3(true);
        pm9 pm9Var = this.l1;
        if (pm9Var != null) {
            pm9Var.setPlaying(false);
        }
        if (this.W3 != null) {
            this.R3.v1(2, 0, this.S ? Integer.MAX_VALUE : 0, this.G8, 0L, true);
            this.G8 = 0L;
            this.N0.setEffect(0L);
        } else {
            qh7 qh7Var = MediaController.x().y0;
            if (qh7Var != null && qh7Var == this.V3) {
                MediaController.x().l(true, true, false, false);
            }
        }
        if (this.U3 != null) {
            if (e41.a) {
                hd9.r(this.U3, new StringBuilder("delete file "));
            }
            new File(this.U3).delete();
        }
        MediaController.x().i(true);
        i57 e0 = i57.e0(this.U);
        long j = this.I3;
        wx1 wx1Var = this.H3;
        e0.F1(j, (wx1Var == null || !wx1Var.B4) ? 0L : wx1Var.c(), null);
        MediaController.x().A0(0, 0, false, false);
        this.a2 = 0L;
        S0(false);
        R(true);
    }

    /* JADX WARN: Code restructure failed: missing block: B:29:0x00a5, code lost:
    
        if (cq7.w1(r14.U).d4.getBoolean("show_gift_for_" + r14.H3.a(), true) == false) goto L33;
     */
    /* JADX WARN: Code restructure failed: missing block: B:57:0x00db, code lost:
    
        if (cq7.w1(r14.U).d4.getBoolean(java.util.Calendar.getInstance().get(1) + "show_gift_for_" + r14.H3.a(), true) == false) goto L37;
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
        z6c z6cVar;
        ss5 ss5Var;
        TLRPC.UserFull userFull = getParentFragment() == null ? null : getParentFragment().y8;
        TLRPC.UserFull c2 = cq7.w1(this.U).c2(yuc.h(this.U).e());
        TLRPC.User j = getParentFragment() == null ? null : getParentFragment().j();
        byte b = 1;
        if (!cq7.w1(this.U).T3() && getParentFragment() != null && j != null) {
            boolean z3 = e41.a;
            if ((!lvc.D(j) || (c2 != null && c2.display_gifts_button)) && !lvc.v(j) && !cq7.O2(j) && userFull != null) {
                if (!j.premium && cq7.w1(this.U).r4.R0.f && cq7.w1(this.U).r4.Q0.f) {
                }
                if (km0.e(userFull.birthday)) {
                }
                if (!userFull.display_gifts_button) {
                    if (c2 != null) {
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
                wx1 wx1Var = this.H3;
                if (wx1Var != null && wx1Var.k4 == 0) {
                    z2 = true;
                    if (!z2 && (ss5Var = this.P) != null) {
                        ss5Var.f(true);
                    }
                    if (z2 && this.C2 == null) {
                        return;
                    }
                    z6cVar = this.N4;
                    if (this.C2 == null && this.H3 != null) {
                        vz1 vz1Var = new vz1(this, getContext(), b);
                        this.C2 = vz1Var;
                        vz1Var.setImageResource(R.drawable.msg_input_gift);
                        f8c.s(this.C2, d7c.Fl, z6cVar, PorterDuff.Mode.MULTIPLY);
                        this.C2.setVisibility(8);
                        this.C2.setContentDescription(uo6.M0(2131749369, null));
                        this.C2.setScaleType(ImageView.ScaleType.CENTER);
                        vz1 vz1Var2 = this.C2;
                        int i = d7c.c6;
                        f8c.R(vz1Var2, d7c.d0(M0(i), 1, -1), null, f8c.M(i), z6cVar);
                        this.h2.addView(this.C2, 0, eff.e(44, 44, 21));
                        this.C2.setOnClickListener(new sy1(this, (byte) 20));
                    }
                    cn.W3(this.C2, z2, 1.0f, true, 1.0f, z, new oy1(this, (byte) 13));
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
            ss5Var.f(true);
        }
        if (z2) {
        }
        z6cVar = this.N4;
        if (this.C2 == null) {
            vz1 vz1Var3 = new vz1(this, getContext(), b);
            this.C2 = vz1Var3;
            vz1Var3.setImageResource(R.drawable.msg_input_gift);
            f8c.s(this.C2, d7c.Fl, z6cVar, PorterDuff.Mode.MULTIPLY);
            this.C2.setVisibility(8);
            this.C2.setContentDescription(uo6.M0(2131749369, null));
            this.C2.setScaleType(ImageView.ScaleType.CENTER);
            vz1 vz1Var22 = this.C2;
            int i2 = d7c.c6;
            f8c.R(vz1Var22, d7c.d0(M0(i2), 1, -1), null, f8c.M(i2), z6cVar);
            this.h2.addView(this.C2, 0, eff.e(44, 44, 21));
            this.C2.setOnClickListener(new sy1(this, (byte) 20));
        }
        cn.W3(this.C2, z2, 1.0f, true, 1.0f, z, new oy1(this, (byte) 13));
        if (z2) {
        }
    }

    public final void I() {
        if (this.W2 && this.g1) {
            this.R3.v1(5, 0, this.S ? Integer.MAX_VALUE : 0, this.G8, 0L, true);
            this.G8 = 0L;
            this.N0.setEffect(0L);
        } else {
            this.R3.u0(0);
            MediaController.x().A0(0, 0, false, false);
        }
        this.x3 = false;
        K2(2, true);
    }

    public final de2 I0() {
        for (ViewParent parent = getParent(); parent != null; parent = parent.getParent()) {
            if (parent instanceof de2) {
                return (de2) parent;
            }
        }
        return null;
    }

    public final void I1(TL_iv.RichMessage richMessage) {
        wx1 wx1Var = this.H3;
        if (wx1Var != null) {
            i57.e0(this.U).V1(wx1Var.a(), wx1Var.T5(wx1Var.J5), "", null, null, null, null, 0L, false, false, richMessage);
        }
        setRichDraftPreview(richMessage);
    }

    public final void I2() {
        u02 u02Var = this.I0;
        if (u02Var != null) {
            u02Var.setTranslationX(this.L + this.K);
        }
    }

    public final void J() {
        vz1 vz1Var;
        wx1 wx1Var;
        if (this.P != null || (vz1Var = this.C2) == null || vz1Var.getRight() == 0 || (wx1Var = this.H3) == null || !km0.d(wx1Var.y8)) {
            return;
        }
        if (cq7.w1(this.U).d4.getBoolean(Calendar.getInstance().get(1) + "bdayhint_" + wx1Var.a(), true)) {
            cq7.w1(this.U).d4.edit().putBoolean(Calendar.getInstance().get(1) + "bdayhint_" + wx1Var.a(), false).apply();
            ss5 ss5Var = new ss5(getContext(), 3);
            this.P = ss5Var;
            ss5Var.s(13.0f);
            setHintGlass(this.P);
            this.P.r(true);
            N1();
            this.P.setPadding(cn.M(12.0f), 0, cn.M(12.0f), 0);
            this.P.q(1.0f, -((getWidth() - cn.M(12.0f)) - ((this.C2.getMeasuredWidth() / 2.0f) + (this.C2.getX() + (this.h2.getX() + this.q2.getX())))));
            addView(this.P, eff.d(-1, 200.0f, 48, 0.0f, -192.0f, 0.0f, 0.0f));
            ss5 ss5Var2 = this.P;
            ss5Var2.u0 = new ky1(this, (byte) 0);
            ss5Var2.d = 8000L;
            ss5Var2.y();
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
        s24.m(spannableStringBuilder2, this.I0.getPaint().getFontMetricsInt(), false, null, 0);
        co[] coVarArr = (co[]) spannableStringBuilder2.getSpans(0, spannableStringBuilder2.length(), co.class);
        if (coVarArr != null) {
            for (co coVar : coVarArr) {
                coVar.applyFontMetrics(this.I0.getPaint().getFontMetricsInt(), rn.f());
            }
        }
        li9.c(spannableStringBuilder2);
        V();
        setFieldText(spannableStringBuilder2);
        L1(z, i, i2, 0L, true);
    }

    public final void J2(TLRPC.Chat chat, TLRPC.UserFull userFull) {
        o12 o12Var;
        this.E0 = false;
        boolean z = true;
        this.b = true;
        this.D0 = true;
        this.B0 = true;
        this.C0 = true;
        if (chat != null) {
            this.e1 = (fh2.v(chat) || (fh2.s(chat) && this.W2)) ? false : true;
            this.b = fh2.t(chat);
            boolean q = fh2.q(chat);
            this.D0 = q;
            boolean z2 = (this.b || q) ? false : true;
            this.E0 = z2;
            this.n = z2 ? 0.5f : 1.0f;
            E2();
            if (!this.E0 && (o12Var = this.Y0) != null) {
                o12Var.J(-this.I3, !this.D0, !this.b);
            }
            this.B0 = fh2.s(chat);
            this.C0 = fh2.v(chat);
        } else if (userFull != null) {
            this.e1 = userFull.voice_messages_forbidden;
            this.O = userFull;
        }
        if (chat != null || userFull != null) {
            this.q1 = this.e1;
            this.n1 = chat != null ? !fh2.v(chat) : userFull.voice_messages_forbidden;
            this.r1 = chat != null && fh2.s(chat) && this.W2;
        }
        boolean z3 = this.n1 && this.D0 && !this.o9 && b6f.a(getContext());
        this.o1 = z3;
        this.e1 = this.q1 && !z3;
        n0();
        if (this.n1 && !this.p1) {
            this.p1 = true;
            DictationAsr.p(this.t1);
            if (!hu3.h()) {
                hu3.k();
            }
        }
        float f = this.e1 ? 0.5f : 1.0f;
        a aVar = this.d1;
        aVar.setAlpha(f);
        aVar.invalidate();
        PorterDuffColorFilter porterDuffColorFilter = new PorterDuffColorFilter(this.e1 ? M0(d7c.Fl) : -1, PorterDuff.Mode.SRC_IN);
        a02 a02Var = this.f1;
        a02Var.setColorFilter(porterDuffColorFilter);
        a02Var.invalidate();
        F2(false);
        boolean z4 = this.g1;
        if (!this.B0 && z4) {
            z4 = false;
        }
        if (this.o1 && this.r1) {
            z4 = cq7.g1().getBoolean("currentModeVideo", false);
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
        d22 d22Var = this.d2;
        if (d22Var != null) {
            d22Var.e(l0());
        }
        a02Var.invalidate();
    }

    public final void K() {
        u02 u02Var = this.I0;
        boolean z = ((u02Var != null && !TextUtils.isEmpty(u02Var.getText())) || this.r3 || this.c4 || Z0()) ? false : true;
        if (z) {
            Y();
        }
        cs0 cs0Var = this.p0;
        if (cs0Var != null) {
            boolean z2 = cs0Var.f;
            if (z2 != z) {
                cs0Var.f = z;
                cs0Var.requestLayout();
                cs0Var.invalidate();
            }
            if (z2 != this.p0.f) {
                tz1 tz1Var = this.U0;
                Float valueOf = Float.valueOf(tz1Var.getX());
                HashMap hashMap = this.F0;
                hashMap.put(tz1Var, valueOf);
                u02 u02Var2 = this.I0;
                if (u02Var2 != null) {
                    hashMap.put(u02Var2, Float.valueOf(u02Var2.getX()));
                }
            }
        }
    }

    public final boolean K0(int[] iArr) {
        int[] iArr2 = this.v7;
        a aVar = this.d1;
        if (aVar != null && aVar.getWidth() > 0 && (aVar.getParent() instanceof View)) {
            ((View) aVar.getParent()).getLocationInWindow(iArr2);
            iArr[0] = ((aVar.getWidth() / 2) + (aVar.getLeft() + iArr2[0])) - cn.M(12.0f);
            iArr[1] = ((aVar.getHeight() / 2) + (aVar.getTop() + iArr2[1])) - cn.M(97.0f);
            return true;
        }
        RecordCircle recordCircle = this.F2;
        if (recordCircle == null || recordCircle.getMeasuredWidth() == 0) {
            return false;
        }
        this.F2.getLocationInWindow(iArr2);
        iArr[0] = ((this.F2.getMeasuredWidth() + iArr2[0]) - cn.N(26.0f)) - cn.M(12.0f);
        iArr[1] = (cn.M(170.0f) + iArr2[1]) - cn.M(97.0f);
        return true;
    }

    /* JADX WARN: Code restructure failed: missing block: B:35:0x006e, code lost:
    
        if (r7 == false) goto L37;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public boolean K1() {
        rd b;
        st3 st3Var = this.m1;
        byte b2 = 0;
        if (st3Var != null && st3Var.r == 4) {
            return false;
        }
        boolean z = this.E6;
        wx1 wx1Var = this.H3;
        if (!z) {
            if (this.D6) {
                return true;
            }
            if (this.I0 != null && this.R2 == null && !this.v2 && !d() && ((wx1Var == null || !wx1Var.B()) && (b = sd.b(this.U, n())) != null)) {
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
                    qd qdVar = this.A6;
                    if (qdVar != null) {
                        if (!qdVar.d) {
                            qdVar.d = true;
                            qdVar.d();
                        }
                        this.A6.e(true);
                    }
                    SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder(text);
                    int i = this.U;
                    cj2 cj2Var = new cj2((Object) this, (Object) obj, (byte) 9);
                    TLRPC.TL_textWithEntities tL_textWithEntities = new TLRPC.TL_textWithEntities();
                    CharSequence[] charSequenceArr = {spannableStringBuilder};
                    tL_textWithEntities.entities = i57.e0(i).Z(charSequenceArr, true, true);
                    CharSequence charSequence = charSequenceArr[0];
                    tL_textWithEntities.text = charSequence != null ? charSequence.toString() : "";
                    TLMethod_messages_composeMessageWithAI tLMethod_messages_composeMessageWithAI = new TLMethod_messages_composeMessageWithAI();
                    tLMethod_messages_composeMessageWithAI.text = tL_textWithEntities;
                    tLMethod_messages_composeMessageWithAI.proofread = b.a;
                    tLMethod_messages_composeMessageWithAI.emojify = b.b;
                    tLMethod_messages_composeMessageWithAI.translate_to_lang = b.c;
                    TL_aicompose.InputAiComposeTone inputAiComposeTone = b.d;
                    if (!(inputAiComposeTone instanceof TL_aicompose.inputAiComposeToneSingleUse)) {
                        inputAiComposeTone = sd.d(inputAiComposeTone);
                    }
                    tLMethod_messages_composeMessageWithAI.tone = inputAiComposeTone;
                    this.C6 = ConnectionsManager.getInstance(i).sendRequestTyped(tLMethod_messages_composeMessageWithAI, new oc(b2), new c(cj2Var, (byte) 8));
                    return true;
                }
            }
        }
        boolean z2 = this.v2;
        z6c z6cVar = this.N4;
        if (z2 && !yuc.h(this.U).p()) {
            kx9.z0(z6cVar, getContext(), new gz1(this, (byte) 18), new gz1(this, (byte) 19));
            return true;
        }
        if (!d()) {
            return L1(true, 0, 0, 0L, true);
        }
        el.I(this.G3, wx1Var.a(), new g02(this, (byte) 3), z6cVar);
        return true;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v102, types: [android.view.View, b6] */
    /* JADX WARN: Type inference failed for: r0v103, types: [android.view.View, org.telegram.ui.Components.ChatActivityEnterView$RecordCircle] */
    /* JADX WARN: Type inference failed for: r0v104, types: [android.view.View, org.telegram.ui.Components.l] */
    /* JADX WARN: Type inference failed for: r0v116, types: [org.telegram.ui.Components.ChatActivityEnterView$RecordCircle] */
    /* JADX WARN: Type inference failed for: r0v144, types: [qe1] */
    /* JADX WARN: Type inference failed for: r0v22, types: [z22] */
    /* JADX WARN: Type inference failed for: r0v96, types: [n94, o12] */
    /* JADX WARN: Type inference failed for: r0v99, types: [y12] */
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
    /* JADX WARN: Type inference failed for: r3v28, types: [z22] */
    /* JADX WARN: Type inference failed for: r42v2 */
    /* JADX WARN: Type inference failed for: r42v3 */
    /* JADX WARN: Type inference failed for: r42v4 */
    /* JADX WARN: Type inference failed for: r44v0, types: [byte, int] */
    /* JADX WARN: Type inference failed for: r5v88 */
    /* JADX WARN: Type inference failed for: r5v89, types: [boolean] */
    /* JADX WARN: Type inference failed for: r5v90 */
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
        h22 h22Var;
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
        k22 k22Var = k22.a;
        k22 k22Var2 = k22.b;
        Float valueOf = Float.valueOf(0.0f);
        if (i == 0 || i == 3) {
            i3();
        }
        if (i == 1 || i == 2 || i == 4 || i == 5) {
            i2 = 2;
            i3 = 4;
            i4 = 1;
            r14 = 0;
            h3(z);
        } else if (i == 0 && this.G7 && this.H7) {
            U2(false);
            i3 = 4;
            i4 = 1;
            i2 = 2;
            r14 = 0;
            a3(0.0f, 0L, 160L);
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
                    a3(0.0f, 640L, 120L);
                    r14 = z7;
                    i4 = z6;
                }
            }
        }
        this.K1 = SystemClock.uptimeMillis() + 1500;
        t3(i);
        Runnable runnable = this.j0;
        if (runnable != null) {
            cn.r(runnable);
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
                i57 e0 = i57.e0(this.U);
                long j2 = this.I3;
                wx1 wx1Var = this.H3;
                e0.i2(j2, (wx1Var == null || !wx1Var.B4) ? 0L : wx1Var.c(), this.S);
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
                rk4.f(e);
            }
            cn.h2(this.G3);
            ?? r02 = this.R3;
            if (r02 != 0) {
                r02.u0(r14);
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
            d22 d22Var = this.d2;
            if (d22Var != null) {
                d22Var.d();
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
            d22 d22Var2 = this.d2;
            if (d22Var2 != null) {
                d22Var2.e(l0());
            }
            this.c1.setTranslationX(cn.M(20.0f));
            this.c1.setAlpha(0.0f);
            byte b = this.u7;
            SlideTextView slideTextView2 = this.c2;
            if (b != 3) {
                slideTextView2.setTranslationX(cn.M(20.0f));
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
            tz1 tz1Var = this.U0;
            qz1 qz1Var = this.Q4;
            float[] fArr = new float[i4];
            fArr[r14] = 0.0f;
            ObjectAnimator ofFloat = ObjectAnimator.ofFloat(tz1Var, qz1Var, fArr);
            tz1 tz1Var2 = this.U0;
            qz1 qz1Var2 = this.S4;
            float[] fArr2 = new float[i4];
            fArr2[r14] = 0.0f;
            ObjectAnimator ofFloat2 = ObjectAnimator.ofFloat(tz1Var2, qz1Var2, fArr2);
            d22 d22Var3 = this.d2;
            float[] fArr3 = new float[i4];
            fArr3[r14] = 1.0f;
            ObjectAnimator ofFloat3 = ObjectAnimator.ofFloat(d22Var3, (Property<d22, Float>) property4, fArr3);
            d22 d22Var4 = this.d2;
            float[] fArr4 = new float[i4];
            fArr4[r14] = 1.0f;
            ObjectAnimator ofFloat4 = ObjectAnimator.ofFloat(d22Var4, (Property<d22, Float>) property3, fArr4);
            h22 h22Var2 = this.c1;
            boolean z10 = r14;
            float[] fArr5 = new float[i4];
            fArr5[z10 ? 1 : 0] = 0.0f;
            ObjectAnimator ofFloat5 = ObjectAnimator.ofFloat(h22Var2, (Property<h22, Float>) property, fArr5);
            h22 h22Var3 = this.c1;
            float[] fArr6 = new float[i4];
            fArr6[z10 ? 1 : 0] = 1.0f;
            ObjectAnimator ofFloat6 = ObjectAnimator.ofFloat(h22Var3, (Property<h22, Float>) property2, fArr6);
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
            cs0 cs0Var = this.p0;
            if (cs0Var != null) {
                float[] fArr11 = new float[i4];
                fArr11[z10 ? 1 : 0] = f4;
                ObjectAnimator ofFloat11 = ObjectAnimator.ofFloat(cs0Var, (Property<cs0, Float>) property4, fArr11);
                cs0 cs0Var2 = this.p0;
                float[] fArr12 = new float[i4];
                fArr12[z10 ? 1 : 0] = f4;
                ObjectAnimator ofFloat12 = ObjectAnimator.ofFloat(cs0Var2, (Property<cs0, Float>) property3, fArr12);
                cs0 cs0Var3 = this.p0;
                float[] fArr13 = new float[i4];
                fArr13[z10 ? 1 : 0] = f4;
                ObjectAnimator ofFloat13 = ObjectAnimator.ofFloat(cs0Var3, (Property<cs0, Float>) property2, fArr13);
                Animator[] animatorArr6 = new Animator[3];
                animatorArr6[z10 ? 1 : 0] = ofFloat11;
                animatorArr6[i4] = ofFloat12;
                animatorArr6[i2] = ofFloat13;
                animatorSet3.playTogether(animatorArr6);
            }
            AnimatorSet animatorSet4 = new AnimatorSet();
            u02 u02Var = this.I0;
            float[] fArr14 = new float[i4];
            fArr14[z10 ? 1 : 0] = l0() ? 1.0f : 0.0f;
            ObjectAnimator ofFloat14 = ObjectAnimator.ofFloat(u02Var, (Property<u02, Float>) property2, fArr14);
            rz1 rz1Var = this.i1;
            float[] fArr15 = new float[i4];
            fArr15[z10 ? 1 : 0] = 1.0f;
            ObjectAnimator ofFloat15 = ObjectAnimator.ofFloat(rz1Var, (Property<rz1, Float>) property2, fArr15);
            Animator[] animatorArr7 = new Animator[i2];
            animatorArr7[z10 ? 1 : 0] = ofFloat14;
            animatorArr7[i4] = ofFloat15;
            animatorSet4.playTogether(animatorArr7);
            if (!l0()) {
                u02 u02Var2 = this.I0;
                qz1 qz1Var3 = this.U4;
                float[] fArr16 = new float[i4];
                fArr16[z10 ? 1 : 0] = cn.M(20.0f);
                ObjectAnimator ofFloat16 = ObjectAnimator.ofFloat(u02Var2, qz1Var3, fArr16);
                Animator[] animatorArr8 = new Animator[i4];
                animatorArr8[z10 ? 1 : 0] = ofFloat16;
                animatorSet4.playTogether(animatorArr8);
            }
            if (r5 != false) {
                pm9 pm9Var = this.l1;
                float[] fArr17 = new float[i4];
                fArr17[z10 ? 1 : 0] = 0.0f;
                ObjectAnimator ofFloat17 = ObjectAnimator.ofFloat(pm9Var, (Property<pm9, Float>) property2, fArr17);
                Animator[] animatorArr9 = new Animator[i4];
                animatorArr9[z10 ? 1 : 0] = ofFloat17;
                animatorSet4.playTogether(animatorArr9);
                yi9 yi9Var = this.k1;
                float[] fArr18 = new float[i4];
                fArr18[z10 ? 1 : 0] = 0.0f;
                ObjectAnimator ofFloat18 = ObjectAnimator.ofFloat(yi9Var, (Property<yi9, Float>) property2, fArr18);
                Animator[] animatorArr10 = new Animator[i4];
                animatorArr10[z10 ? 1 : 0] = ofFloat18;
                animatorSet4.playTogether(animatorArr10);
                yi9 yi9Var2 = this.k1;
                float[] fArr19 = new float[i4];
                fArr19[z10 ? 1 : 0] = 0.0f;
                ObjectAnimator ofFloat19 = ObjectAnimator.ofFloat(yi9Var2, (Property<yi9, Float>) property3, fArr19);
                Animator[] animatorArr11 = new Animator[i4];
                animatorArr11[z10 ? 1 : 0] = ofFloat19;
                animatorSet4.playTogether(animatorArr11);
                yi9 yi9Var3 = this.k1;
                float[] fArr20 = new float[i4];
                fArr20[z10 ? 1 : 0] = 0.0f;
                ObjectAnimator ofFloat20 = ObjectAnimator.ofFloat(yi9Var3, (Property<yi9, Float>) property4, fArr20);
                Animator[] animatorArr12 = new Animator[i4];
                animatorArr12[z10 ? 1 : 0] = ofFloat20;
                animatorSet4.playTogether(animatorArr12);
                boolean p3 = p3();
                f02 f02Var = this.j1;
                if (p3) {
                    f02Var.animate().cancel();
                    this.j1.animate().alpha(0.0f).setStartDelay(0L).setDuration(90L).setInterpolator(k93.g).start();
                } else {
                    float[] fArr21 = new float[i4];
                    fArr21[z10 ? 1 : 0] = 0.0f;
                    ObjectAnimator ofFloat21 = ObjectAnimator.ofFloat(f02Var, (Property<f02, Float>) property2, fArr21);
                    Animator[] animatorArr13 = new Animator[i4];
                    animatorArr13[z10 ? 1 : 0] = ofFloat21;
                    animatorSet4.playTogether(animatorArr13);
                }
            }
            if (this.B2 != null) {
                ValueAnimator p = p(cn.M(30.0f));
                d02 d02Var = this.B2;
                float[] fArr22 = new float[i4];
                fArr22[z10 ? 1 : 0] = 0.0f;
                ObjectAnimator ofFloat22 = ObjectAnimator.ofFloat(d02Var, (Property<d02, Float>) property2, fArr22);
                Animator[] animatorArr14 = new Animator[2];
                animatorArr14[z10 ? 1 : 0] = p;
                animatorArr14[i4] = ofFloat22;
                animatorSet4.playTogether(animatorArr14);
            }
            r7c r7cVar = this.h2;
            if (r7cVar != null) {
                qz1 qz1Var4 = this.T4;
                float[] fArr23 = new float[i4];
                fArr23[z10 ? 1 : 0] = cn.M(30.0f);
                ObjectAnimator ofFloat23 = ObjectAnimator.ofFloat(r7cVar, qz1Var4, fArr23);
                r7c r7cVar2 = this.h2;
                qz1 qz1Var5 = this.R4;
                float[] fArr24 = new float[i4];
                fArr24[z10 ? 1 : 0] = 0.0f;
                ObjectAnimator ofFloat24 = ObjectAnimator.ofFloat(r7cVar2, qz1Var5, fArr24);
                Animator[] animatorArr15 = new Animator[2];
                animatorArr15[z10 ? 1 : 0] = ofFloat23;
                animatorArr15[i4] = ofFloat24;
                animatorSet4.playTogether(animatorArr15);
                ViewPropertyAnimator viewPropertyAnimator = this.i2;
                if (viewPropertyAnimator != null) {
                    viewPropertyAnimator.cancel();
                    this.i2 = null;
                }
                vz1 vz1Var = this.j2;
                this.n2 = 0.0f;
                float[] fArr25 = new float[i4];
                fArr25[z10 ? 1 : 0] = 0.0f;
                ObjectAnimator ofFloat25 = ObjectAnimator.ofFloat(vz1Var, (Property<vz1, Float>) property2, fArr25);
                vz1 vz1Var2 = this.j2;
                float[] fArr26 = new float[i4];
                fArr26[z10 ? 1 : 0] = 0.5f;
                ObjectAnimator ofFloat26 = ObjectAnimator.ofFloat(vz1Var2, (Property<vz1, Float>) property3, fArr26);
                vz1 vz1Var3 = this.j2;
                float[] fArr27 = new float[i4];
                fArr27[z10 ? 1 : 0] = 0.5f;
                ObjectAnimator ofFloat27 = ObjectAnimator.ofFloat(vz1Var3, (Property<vz1, Float>) property4, fArr27);
                Animator[] animatorArr16 = new Animator[3];
                animatorArr16[z10 ? 1 : 0] = ofFloat25;
                animatorArr16[i4] = ofFloat26;
                animatorArr16[2] = ofFloat27;
                animatorSet4.playTogether(animatorArr16);
            }
            z22 z22Var = this.e9;
            if (z22Var != null) {
                z22Var.e(z10 ? 1 : 0, z10, i4);
            }
            if (r5 != false && p3()) {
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
                    rk4.f(e2);
                }
            }
            cn.O3(this.G3);
            this.e4 = false;
            if (!this.o3) {
                this.u7 = i;
                return;
            }
            this.V.b().U4(this.I3, getThreadMessageId());
            this.o3 = false;
            o12 o12Var = this.Y0;
            if (o12Var != null) {
                o12Var.setEnabled(i4);
            }
            AnimatorSet animatorSet7 = this.l3;
            if (animatorSet7 != null) {
                z2 = animatorSet7.isRunning();
                a02 a02Var = this.f1;
                if (a02Var != null) {
                    a02Var.setScaleX(1.0f);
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
            u02 u02Var3 = this.I0;
            if (u02Var3 != null) {
                u02Var3.setVisibility(0);
            }
            this.l3 = new AnimatorSet();
            if (z2 || i == i3) {
                float f5 = 0.5f;
                a02 a02Var2 = this.f1;
                if (a02Var2 != null) {
                    a02Var2.setVisibility(0);
                }
                AnimatorSet animatorSet9 = this.l3;
                ObjectAnimator ofFloat28 = ObjectAnimator.ofFloat(this.U0, this.Q4, 1.0f);
                tz1 tz1Var3 = this.U0;
                qz1 qz1Var6 = this.S4;
                if (!this.E0) {
                    f5 = 1.0f;
                }
                animatorSet9.playTogether(ofFloat28, ObjectAnimator.ofFloat(tz1Var3, qz1Var6, f5), ObjectAnimator.ofFloat(this.d2, (Property<d22, Float>) property4, 0.0f), ObjectAnimator.ofFloat(this.d2, (Property<d22, Float>) property3, 0.0f), ObjectAnimator.ofFloat(this.F2, this.m4, 0.0f), ObjectAnimator.ofFloat(this.F2, this.n4, 0.0f), ObjectAnimator.ofFloat(this.d1, (Property<a, Float>) property2, 1.0f), ObjectAnimator.ofFloat(this.c1, (Property<h22, Float>) property2, 0.0f), ObjectAnimator.ofFloat(this.d1, (Property<a, Float>) property2, 1.0f), ObjectAnimator.ofFloat(this.I0, (Property<u02, Float>) property2, 1.0f), ObjectAnimator.ofFloat(this.I0, this.U4, 0.0f), ObjectAnimator.ofFloat(this, "slideToCancelProgress", 1.0f));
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
                cs0 cs0Var4 = this.p0;
                if (cs0Var4 != null) {
                    AnimatorSet animatorSet10 = this.l3;
                    float[] fArr30 = new float[i5];
                    f = 1.0f;
                    fArr30[c] = 1.0f;
                    ObjectAnimator ofFloat29 = ObjectAnimator.ofFloat(cs0Var4, (Property<cs0, Float>) property4, fArr30);
                    cs0 cs0Var5 = this.p0;
                    float[] fArr31 = new float[i5];
                    fArr31[c] = 1.0f;
                    ObjectAnimator ofFloat30 = ObjectAnimator.ofFloat(cs0Var5, (Property<cs0, Float>) property3, fArr31);
                    cs0 cs0Var6 = this.p0;
                    float[] fArr32 = new float[i5];
                    fArr32[c] = 1.0f;
                    ObjectAnimator ofFloat31 = ObjectAnimator.ofFloat(cs0Var6, (Property<cs0, Float>) property2, fArr32);
                    Animator[] animatorArr19 = new Animator[3];
                    animatorArr19[c] = ofFloat29;
                    animatorArr19[i5] = ofFloat30;
                    animatorArr19[2] = ofFloat31;
                    animatorSet10.playTogether(animatorArr19);
                } else {
                    f = 1.0f;
                }
                a02 a02Var3 = this.f1;
                if (a02Var3 != null) {
                    a02Var3.setScaleX(f);
                    this.f1.setScaleY(f);
                    i6 = 1;
                    this.l3.playTogether(ObjectAnimator.ofFloat(this.d1, (Property<a, Float>) property2, f));
                    this.f1.j(this.g1 ? k22Var2 : k22Var, true);
                } else {
                    i6 = 1;
                }
                if (this.B2 != null) {
                    AnimatorSet animatorSet11 = this.l3;
                    ValueAnimator p2 = p(0.0f);
                    d02 d02Var2 = this.B2;
                    float[] fArr33 = new float[i6];
                    fArr33[0] = 1.0f;
                    ObjectAnimator ofFloat32 = ObjectAnimator.ofFloat(d02Var2, (Property<d02, Float>) property2, fArr33);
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
                    this.l3.playTogether(ObjectAnimator.ofFloat(this.h2, this.T4, 0.0f), ObjectAnimator.ofFloat(this.h2, this.R4, s3() ? 0.0f : 1.0f));
                    this.l3.playTogether(B());
                    AnimatorSet animatorSet12 = this.l3;
                    vz1 vz1Var4 = this.j2;
                    this.n2 = 1.0f;
                    animatorSet12.playTogether(ObjectAnimator.ofFloat(vz1Var4, (Property<vz1, Float>) property2, 1.0f), ObjectAnimator.ofFloat(this.j2, (Property<vz1, Float>) property3, 1.0f), ObjectAnimator.ofFloat(this.j2, (Property<vz1, Float>) property4, 1.0f));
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
                    e0();
                    g0();
                    t(z);
                    SlideTextView slideTextView5 = this.c2;
                    if (slideTextView5 != null) {
                        slideTextView5.setEnabled(false);
                    }
                    if (this.g1) {
                        pm9 pm9Var2 = this.l1;
                        if (pm9Var2 != null) {
                            pm9Var2.setVisibility(8);
                        }
                        rz1 rz1Var2 = this.i1;
                        if (rz1Var2 != null) {
                            rz1Var2.setAlpha(1.0f);
                            this.i1.setVisibility(0);
                        }
                        yi9 yi9Var4 = this.k1;
                        if (yi9Var4 != null) {
                            yi9Var4.setProgress(0.0f);
                            this.k1.i();
                        }
                        f3 = 1.0f;
                    } else {
                        f02 f02Var2 = this.j1;
                        if (f02Var2 != null) {
                            f02Var2.setVisibility(8);
                            d1();
                        }
                        rz1 rz1Var3 = this.i1;
                        if (rz1Var3 != null) {
                            i12 = 0;
                            rz1Var3.setVisibility(0);
                            f3 = 1.0f;
                            this.i1.setAlpha(1.0f);
                        } else {
                            f3 = 1.0f;
                            i12 = 0;
                        }
                        pm9 pm9Var3 = this.l1;
                        if (pm9Var3 != null) {
                            pm9Var3.setVisibility(i12);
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
                    yi9 yi9Var5 = this.k1;
                    if (yi9Var5 != null) {
                        yi9Var5.setAlpha(0.0f);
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
                        FrameLayout.LayoutParams layoutParams2 = new FrameLayout.LayoutParams(viewGroup.getMeasuredWidth() - (this.R2 == null ? y50.d(44.0f, this.N0.l(), 0) : 0), cn.M(44.0f));
                        layoutParams2.gravity = 80;
                        layoutParams2.leftMargin = cn.M(7.0f);
                        layoutParams2.rightMargin = cn.M(7.0f);
                        this.e2.addView(this.i1, layoutParams2);
                        this.j1.setVisibility(8);
                    }
                    d1();
                    AnimatorSet animatorSet13 = new AnimatorSet();
                    if (z) {
                        this.l1.setAllowDraw(false);
                        ValueAnimator ofFloat33 = ValueAnimator.ofFloat(0.0f, 1.0f);
                        ofFloat33.addUpdateListener(new oy1(this, (byte) 15));
                        ofFloat33.addListener(new i(this));
                        ofFloat33.setDuration(this.g1 ? 490L : this.M1 ? 560L : 580L);
                        if (this.M1 && !this.g1) {
                            ofFloat33.setInterpolator(new LinearInterpolator());
                        }
                        AnimatorSet animatorSet14 = new AnimatorSet();
                        d22 d22Var5 = this.d2;
                        float[] fArr34 = new float[i4];
                        fArr34[0] = 0.0f;
                        ObjectAnimator ofFloat34 = ObjectAnimator.ofFloat(d22Var5, (Property<d22, Float>) property4, fArr34);
                        d22 d22Var6 = this.d2;
                        float[] fArr35 = new float[i4];
                        fArr35[0] = 0.0f;
                        ObjectAnimator ofFloat35 = ObjectAnimator.ofFloat(d22Var6, (Property<d22, Float>) property3, fArr35);
                        h22 h22Var4 = this.c1;
                        float[] fArr36 = new float[i4];
                        fArr36[0] = 0.0f;
                        ObjectAnimator ofFloat36 = ObjectAnimator.ofFloat(h22Var4, (Property<h22, Float>) property2, fArr36);
                        ObjectAnimator ofFloat37 = ObjectAnimator.ofFloat(this.c1, (Property<h22, Float>) property, -cn.M(20.0f));
                        ObjectAnimator ofFloat38 = ObjectAnimator.ofFloat(this.c2, (Property<SlideTextView, Float>) property2, 0.0f);
                        ObjectAnimator ofFloat39 = ObjectAnimator.ofFloat(this.k1, (Property<yi9, Float>) property2, 1.0f);
                        ObjectAnimator ofFloat40 = ObjectAnimator.ofFloat(this.k1, (Property<yi9, Float>) property4, 1.0f);
                        ObjectAnimator ofFloat41 = ObjectAnimator.ofFloat(this.k1, (Property<yi9, Float>) property3, 1.0f);
                        ObjectAnimator ofFloat42 = ObjectAnimator.ofFloat(this.U0, this.Q4, 0.0f);
                        ObjectAnimator ofFloat43 = ObjectAnimator.ofFloat(this.U0, this.S4, 0.0f);
                        ObjectAnimator ofFloat44 = ObjectAnimator.ofFloat(this.I0, (Property<u02, Float>) property2, 0.0f);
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
                            float f6 = (p3() && this.g1) ? 1.0f : 0.0f;
                            this.k1.setAlpha(0.0f);
                            this.k1.setScaleX(f6);
                            this.k1.setScaleY(f6);
                        }
                        if (this.f1 != null) {
                            i13 = 1;
                            animatorSet14.playTogether(ObjectAnimator.ofFloat(this.d1, (Property<a, Float>) property2, 1.0f), ObjectAnimator.ofFloat(this.d1, (Property<a, Float>) property3, 1.0f), ObjectAnimator.ofFloat(this.d1, (Property<a, Float>) property4, 1.0f));
                            this.f1.j(this.g1 ? k22Var2 : k22Var, true);
                        } else {
                            i13 = 1;
                        }
                        cs0 cs0Var7 = this.p0;
                        if (cs0Var7 != null) {
                            float[] fArr37 = new float[i13];
                            fArr37[0] = 0.0f;
                            ObjectAnimator ofFloat45 = ObjectAnimator.ofFloat(cs0Var7, (Property<cs0, Float>) property2, fArr37);
                            cs0 cs0Var8 = this.p0;
                            float[] fArr38 = new float[i13];
                            fArr38[0] = 0.0f;
                            ObjectAnimator ofFloat46 = ObjectAnimator.ofFloat(cs0Var8, (Property<cs0, Float>) property3, fArr38);
                            cs0 cs0Var9 = this.p0;
                            float[] fArr39 = new float[i13];
                            fArr39[0] = 0.0f;
                            ObjectAnimator ofFloat47 = ObjectAnimator.ofFloat(cs0Var9, (Property<cs0, Float>) property4, fArr39);
                            Animator[] animatorArr22 = new Animator[3];
                            animatorArr22[0] = ofFloat45;
                            animatorArr22[i13] = ofFloat46;
                            animatorArr22[2] = ofFloat47;
                            animatorSet14.playTogether(animatorArr22);
                        }
                        animatorSet14.addListener(new pz1(this, (byte) 11));
                        boolean z11 = this.M1 && !this.g1;
                        animatorSet14.setDuration(z11 ? 120L : 150L);
                        animatorSet14.setStartDelay(z11 ? 0L : 150L);
                        if (this.g1) {
                            this.j1.animate().cancel();
                            this.j1.setAlpha(0.0f);
                            animatorSet13.playTogether(ObjectAnimator.ofFloat(this.j1, (Property<f02, Float>) property2, 1.0f));
                            animatorSet13.setDuration(p3() ? 220L : 150L);
                            animatorSet13.setStartDelay(p3() ? 120L : 430L);
                        }
                        this.l3.playTogether(animatorSet14, ofFloat33, animatorSet13);
                        this.l3.addListener(new k8(this, viewGroup, layoutParams, (byte) 3));
                    } else {
                        h0();
                        this.m4.set(this.F2, Float.valueOf(1.0f));
                        this.F2.setTransformToSeekbar(1.0f);
                        if (!this.g1) {
                            float f7 = this.g5;
                            if (f7 != 0.0f && this.l1 != null) {
                                float interpolation = k93.j.getInterpolation(Math.max(0.0f, ((f7 - 0.38f) - 0.25f) / 0.37f));
                                pm9 pm9Var4 = this.l1;
                                if (this.M1) {
                                    interpolation = 1.0f;
                                }
                                pm9Var4.setAlpha(interpolation);
                                this.l1.invalidate();
                            }
                        }
                        this.d2.setScaleY(0.0f);
                        this.d2.setScaleX(0.0f);
                        this.c1.setAlpha(0.0f);
                        this.c1.setTranslationX(-cn.M(20.0f));
                        this.c2.setAlpha(0.0f);
                        this.k1.setAlpha(1.0f);
                        this.k1.setScaleY(1.0f);
                        this.k1.setScaleX(1.0f);
                        this.Q4.set(this.U0, valueOf);
                        this.S4.set(this.U0, valueOf);
                        this.I0.setAlpha(0.0f);
                        a02 a02Var4 = this.f1;
                        if (a02Var4 != null) {
                            a02Var4.j(this.g1 ? k22Var2 : k22Var, z);
                            this.d1.setAlpha(1.0f);
                            this.d1.setScaleX(1.0f);
                            this.d1.setScaleY(1.0f);
                        }
                        cs0 cs0Var10 = this.p0;
                        if (cs0Var10 != null) {
                            cs0Var10.setAlpha(0.0f);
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
                    a02 a02Var5 = this.f1;
                    if (a02Var5 != null) {
                        a02Var5.setVisibility(0);
                    }
                    this.c3 = true;
                    d1();
                    ValueAnimator f0 = f0();
                    if (f0 != null) {
                        cn.h3(new gz1(this, (byte) 23), 80L);
                    }
                    AnimatorSet animatorSet15 = new AnimatorSet();
                    if (f0 == null) {
                        c2 = 0;
                        i7 = 1;
                        animatorSet15.playTogether(ObjectAnimator.ofFloat(this.U0, this.Q4, 1.0f), ObjectAnimator.ofFloat(this.U0, this.S4, this.E0 ? 0.5f : 1.0f), ObjectAnimator.ofFloat(this.d2, (Property<d22, Float>) property4, 0.0f), ObjectAnimator.ofFloat(this.d2, (Property<d22, Float>) property3, 0.0f));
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
                        ofFloat48.setInterpolator(k93.g);
                        AnimatorSet animatorSet16 = this.l3;
                        Animator[] animatorArr23 = new Animator[i14];
                        animatorArr23[c2] = ofFloat48;
                        animatorSet16.playTogether(animatorArr23);
                        this.G2.h();
                    }
                    cs0 cs0Var11 = this.p0;
                    if (cs0Var11 != null) {
                        float[] fArr41 = new float[i14];
                        fArr41[c2] = 1.0f;
                        ObjectAnimator ofFloat49 = ObjectAnimator.ofFloat(cs0Var11, (Property<cs0, Float>) property4, fArr41);
                        cs0 cs0Var12 = this.p0;
                        float[] fArr42 = new float[i14];
                        fArr42[c2] = 1.0f;
                        ObjectAnimator ofFloat50 = ObjectAnimator.ofFloat(cs0Var12, (Property<cs0, Float>) property3, fArr42);
                        cs0 cs0Var13 = this.p0;
                        float[] fArr43 = new float[i14];
                        fArr43[c2] = 1.0f;
                        ObjectAnimator ofFloat51 = ObjectAnimator.ofFloat(cs0Var13, (Property<cs0, Float>) property2, fArr43);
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
                        h22 h22Var5 = this.c1;
                        float[] fArr45 = new float[i14];
                        fArr45[c2] = 0.0f;
                        ObjectAnimator ofFloat53 = ObjectAnimator.ofFloat(h22Var5, (Property<h22, Float>) property2, fArr45);
                        h22 h22Var6 = this.c1;
                        float[] fArr46 = new float[i14];
                        fArr46[c2] = -cn.M(20.0f);
                        ObjectAnimator ofFloat54 = ObjectAnimator.ofFloat(h22Var6, (Property<h22, Float>) property, fArr46);
                        SlideTextView slideTextView8 = this.c2;
                        float[] fArr47 = new float[i14];
                        fArr47[c2] = 0.0f;
                        ObjectAnimator ofFloat55 = ObjectAnimator.ofFloat(slideTextView8, (Property<SlideTextView, Float>) property2, fArr47);
                        SlideTextView slideTextView9 = this.c2;
                        valueAnimator = f0;
                        float[] fArr48 = new float[1];
                        fArr48[c2] = -cn.M(20.0f);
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
                        vz1 vz1Var5 = this.j2;
                        if (vz1Var5 != null && vz1Var5.getVisibility() == 0) {
                            this.j2.setScaleX(0.5f);
                            this.j2.setScaleY(0.5f);
                        }
                        vz1 vz1Var6 = this.p2;
                        if (vz1Var6 != null && vz1Var6.getVisibility() == 0) {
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
                            animatorSet15.playTogether(ObjectAnimator.ofFloat(this.h2, this.R4, (s3() || this.X6) ? 0.0f : 1.0f), ObjectAnimator.ofFloat(this.h2, this.T4, 0.0f));
                            animatorSet15.playTogether(B());
                            vz1 vz1Var7 = this.j2;
                            this.n2 = 1.0f;
                            z5 = false;
                            animatorSet15.playTogether(ObjectAnimator.ofFloat(vz1Var7, (Property<vz1, Float>) property2, 1.0f), ObjectAnimator.ofFloat(this.j2, (Property<vz1, Float>) property3, 1.0f), ObjectAnimator.ofFloat(this.j2, (Property<vz1, Float>) property4, 1.0f));
                        } else {
                            i10 = 1;
                            z5 = false;
                        }
                        z22 z22Var2 = this.e9;
                        boolean z12 = z5;
                        if (z22Var2 != null) {
                            z22Var2.e(z12 ? 1 : 0, z12, i10);
                        }
                        vz1 vz1Var8 = this.p2;
                        if (vz1Var8 != null) {
                            float[] fArr49 = new float[i10];
                            fArr49[z12 ? 1 : 0] = 1.0f;
                            ObjectAnimator ofFloat57 = ObjectAnimator.ofFloat(vz1Var8, (Property<vz1, Float>) property3, fArr49);
                            vz1 vz1Var9 = this.p2;
                            float[] fArr50 = new float[i10];
                            fArr50[z12 ? 1 : 0] = 1.0f;
                            ObjectAnimator ofFloat58 = ObjectAnimator.ofFloat(vz1Var9, (Property<vz1, Float>) property4, fArr50);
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
                            this.f1.j(this.g1 ? k22Var2 : k22Var, i10);
                        }
                        d02 d02Var3 = this.B2;
                        if (d02Var3 != null) {
                            float[] fArr54 = new float[i10];
                            fArr54[0] = this.X6 ? 0.0f : 1.0f;
                            ObjectAnimator ofFloat62 = ObjectAnimator.ofFloat(d02Var3, (Property<d02, Float>) property2, fArr54);
                            ValueAnimator p4 = p(0.0f);
                            Animator[] animatorArr31 = new Animator[2];
                            animatorArr31[0] = ofFloat62;
                            animatorArr31[i10] = p4;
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
                            animatorSet18.playTogether(ObjectAnimator.ofFloat(this.h2, this.T4, 0.0f), ObjectAnimator.ofFloat(this.h2, this.R4, (s3() || this.X6) ? 0.0f : 1.0f));
                            animatorSet18.playTogether(B());
                            vz1 vz1Var10 = this.j2;
                            this.n2 = 1.0f;
                            z4 = false;
                            animatorSet18.playTogether(ObjectAnimator.ofFloat(vz1Var10, (Property<vz1, Float>) property2, 1.0f), ObjectAnimator.ofFloat(this.j2, (Property<vz1, Float>) property3, 1.0f), ObjectAnimator.ofFloat(this.j2, (Property<vz1, Float>) property4, 1.0f));
                        } else {
                            z4 = false;
                            r42 = true;
                        }
                        z22 z22Var3 = this.e9;
                        boolean z13 = z4;
                        int i15 = r42;
                        if (z22Var3 != null) {
                            z22Var3.e(z13 ? 1 : 0, z13, i15);
                        }
                        d02 d02Var4 = this.B2;
                        if (d02Var4 != null) {
                            float[] fArr55 = new float[i15];
                            fArr55[z13 ? 1 : 0] = this.X6 ? 0.0f : 1.0f;
                            ObjectAnimator ofFloat63 = ObjectAnimator.ofFloat(d02Var4, (Property<d02, Float>) property2, fArr55);
                            ValueAnimator p5 = p(0.0f);
                            Animator[] animatorArr32 = new Animator[2];
                            animatorArr32[z13 ? 1 : 0] = ofFloat63;
                            animatorArr32[i15] = p5;
                            animatorSet18.playTogether(animatorArr32);
                        }
                        j = 150;
                        animatorSet18.setDuration(150L);
                        animatorSet18.setStartDelay(110L);
                        animatorSet18.addListener(new pz1(this, (byte) 12));
                        AnimatorSet animatorSet19 = this.l3;
                        Animator[] animatorArr33 = new Animator[i15];
                        animatorArr33[0] = animatorSet18;
                        animatorSet19.playTogether(animatorArr33);
                    }
                    animatorSet15.setDuration(j);
                    animatorSet15.setStartDelay(this.G1 ? 0L : 700L);
                    animatorSet17.setDuration(this.G1 ? 110L : valueAnimator != null ? 140L : 200L);
                    animatorSet17.setStartDelay((this.G1 || valueAnimator != null) ? 0L : 200L);
                    if (valueAnimator == null || (h22Var = this.c1) == null) {
                        i8 = 1;
                        c3 = 0;
                    } else {
                        h22Var.animate().cancel();
                        this.c1.setPivotX(0.0f);
                        this.c1.setPivotY(r4.getHeight() / 2.0f);
                        AnimatorSet animatorSet20 = new AnimatorSet();
                        i8 = 1;
                        c3 = 0;
                        ObjectAnimator ofFloat64 = ObjectAnimator.ofFloat(this.c1, (Property<h22, Float>) property2, 0.0f);
                        h22 h22Var7 = this.c1;
                        animatorSet20.playTogether(ofFloat64, ObjectAnimator.ofFloat(h22Var7, (Property<h22, Float>) property, h22Var7.getTranslationX() - cn.M(6.0f)), ObjectAnimator.ofFloat(this.c1, (Property<h22, Float>) property3, 0.94f), ObjectAnimator.ofFloat(this.c1, (Property<h22, Float>) property4, 0.94f));
                        animatorSet20.setDuration(140L);
                        animatorSet20.setInterpolator(k93.g);
                        this.l3.playTogether(animatorSet20);
                    }
                    this.K = 0.0f;
                    I2();
                    u02 u02Var4 = this.I0;
                    float[] fArr56 = new float[i8];
                    fArr56[c3] = 1.0f;
                    ObjectAnimator ofFloat65 = ObjectAnimator.ofFloat(u02Var4, (Property<u02, Float>) property2, fArr56);
                    ofFloat65.setStartDelay(this.G1 ? 110L : this.s == 1.0f ? 300L : 700L);
                    ofFloat65.setDuration(200L);
                    if (valueAnimator != null) {
                        ofFloat65.setStartDelay((long) Math.max(300.0f, this.X5 - 120.0f));
                        ofFloat65.setDuration(320L);
                        ofFloat65.setInterpolator(k93.g);
                        i9 = 1;
                        c4 = 0;
                        this.l3.playTogether(valueAnimator);
                        AnimatorSet y3 = y3();
                        if (y3 != null) {
                            this.l3.playTogether(y3);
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
                        duration6.setInterpolator(k93.j);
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
                    d22 d22Var7 = this.d2;
                    if (d22Var7 != null) {
                        if (this.G1) {
                            d22Var7.setScaleX(0.0f);
                            this.d2.setScaleY(0.0f);
                        } else if (valueAnimator == null) {
                            boolean p32 = p3();
                            d22 d22Var8 = this.d2;
                            if (p32) {
                                d22Var8.c();
                            } else {
                                d22Var8.b();
                            }
                        }
                    }
                } else {
                    a02 a02Var6 = this.f1;
                    if (a02Var6 != null) {
                        a02Var6.setVisibility(0);
                    }
                    AnimatorSet animatorSet23 = new AnimatorSet();
                    animatorSet23.playTogether(ObjectAnimator.ofFloat(this.U0, this.Q4, 1.0f), ObjectAnimator.ofFloat(this.U0, this.S4, this.E0 ? 0.5f : 1.0f), ObjectAnimator.ofFloat(this.d2, (Property<d22, Float>) property4, 0.0f), ObjectAnimator.ofFloat(this.d2, (Property<d22, Float>) property3, 0.0f), ObjectAnimator.ofFloat(this.d1, (Property<a, Float>) property2, 1.0f));
                    l lVar6 = this.G2;
                    if (lVar6 != null) {
                        animatorSet23.playTogether(ObjectAnimator.ofFloat(lVar6, (Property<l, Float>) property2, 0.0f));
                        this.G2.h();
                    }
                    cs0 cs0Var14 = this.p0;
                    if (cs0Var14 != null) {
                        f2 = 1.0f;
                        animatorSet23.playTogether(ObjectAnimator.ofFloat(cs0Var14, (Property<cs0, Float>) property4, 1.0f), ObjectAnimator.ofFloat(this.p0, (Property<cs0, Float>) property3, 1.0f), ObjectAnimator.ofFloat(this.p0, (Property<cs0, Float>) property2, 1.0f));
                    } else {
                        f2 = 1.0f;
                    }
                    a02 a02Var7 = this.f1;
                    if (a02Var7 != null) {
                        a02Var7.setScaleX(f2);
                        this.f1.setScaleY(f2);
                        animatorSet23.playTogether(ObjectAnimator.ofFloat(this.d1, (Property<a, Float>) property2, f2));
                        this.f1.j(this.g1 ? k22Var2 : k22Var, true);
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
                        animatorSet23.playTogether(ObjectAnimator.ofFloat(this.h2, this.R4, (s3() || this.X6) ? 0.0f : 1.0f), ObjectAnimator.ofFloat(this.h2, this.T4, 0.0f));
                        animatorSet23.playTogether(B());
                        vz1 vz1Var11 = this.j2;
                        this.n2 = 1.0f;
                        animatorSet23.playTogether(ObjectAnimator.ofFloat(vz1Var11, (Property<vz1, Float>) property2, 1.0f), ObjectAnimator.ofFloat(this.j2, (Property<vz1, Float>) property3, 1.0f), ObjectAnimator.ofFloat(this.j2, (Property<vz1, Float>) property4, 1.0f));
                    } else {
                        r143 = 0;
                        i11 = 1;
                    }
                    ?? r3 = this.e9;
                    if (r3 != 0) {
                        r3.e(r143, r143, i11);
                    }
                    d02 d02Var5 = this.B2;
                    if (d02Var5 != null) {
                        float[] fArr60 = new float[i11];
                        fArr60[r143] = this.X6 ? 0.0f : 1.0f;
                        ObjectAnimator ofFloat67 = ObjectAnimator.ofFloat(d02Var5, (Property<d02, Float>) property2, fArr60);
                        ValueAnimator p6 = p(0.0f);
                        Animator[] animatorArr36 = new Animator[2];
                        animatorArr36[r143] = ofFloat67;
                        animatorArr36[i11] = p6;
                        animatorSet23.playTogether(animatorArr36);
                    }
                    animatorSet23.setDuration(150L);
                    animatorSet23.setStartDelay(200L);
                    AnimatorSet animatorSet24 = new AnimatorSet();
                    h22 h22Var8 = this.c1;
                    float[] fArr61 = new float[i11];
                    fArr61[r143] = 0.0f;
                    ObjectAnimator ofFloat68 = ObjectAnimator.ofFloat(h22Var8, (Property<h22, Float>) property2, fArr61);
                    h22 h22Var9 = this.c1;
                    float[] fArr62 = new float[i11];
                    fArr62[r143] = cn.M(40.0f);
                    ObjectAnimator ofFloat69 = ObjectAnimator.ofFloat(h22Var9, (Property<h22, Float>) property, fArr62);
                    SlideTextView slideTextView10 = this.c2;
                    float[] fArr63 = new float[i11];
                    fArr63[r143] = 0.0f;
                    ObjectAnimator ofFloat70 = ObjectAnimator.ofFloat(slideTextView10, (Property<SlideTextView, Float>) property2, fArr63);
                    SlideTextView slideTextView11 = this.c2;
                    float[] fArr64 = new float[i11];
                    fArr64[r143] = cn.M(40.0f);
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
                    u02 u02Var5 = this.I0;
                    float[] fArr66 = new float[i11];
                    fArr66[r143] = 1.0f;
                    ObjectAnimator ofFloat73 = ObjectAnimator.ofFloat(u02Var5, (Property<u02, Float>) property2, fArr66);
                    ofFloat73.setStartDelay(this.s == 1.0f ? 150L : 450L);
                    ofFloat73.setDuration(200L);
                    this.l3.playTogether(animatorSet23, animatorSet24, ofFloat73, ofFloat72);
                }
            }
            this.l3.addListener(new j(this, i));
            this.l3.start();
            h22 h22Var10 = this.c1;
            if (h22Var10 != null) {
                h22Var10.c();
            }
        }
        this.R3.a();
        O2();
        this.u7 = i;
        t0();
        if (this.o1) {
            G2(this.t7);
        }
    }

    public final void L() {
        wx1 wx1Var = this.H3;
        if (wx1Var == null) {
            return;
        }
        J2(wx1Var.e, wx1Var.y8);
    }

    public final boolean L0(float[] fArr) {
        c02 c02Var = this.N0;
        if (c02Var != null && c02Var.s0) {
            int[] iArr = new int[2];
            c02Var.getLocationInWindow(iArr);
            iArr[0] = iArr[0] - Math.round(c02Var.getTranslationX());
            iArr[1] = iArr[1] - Math.round(c02Var.getTranslationY());
            View rootView = c02Var.getRootView();
            if (rootView == null || rootView.getWidth() <= 0 || ((iArr[0] + c02Var.n0) - c02Var.p0 <= rootView.getWidth() && iArr[0] + c02Var.n0 + c02Var.p0 >= 0.0f)) {
                fArr[0] = iArr[0] + c02Var.n0;
                fArr[1] = iArr[1] + c02Var.o0;
                fArr[2] = c02Var.p0;
                fArr[3] = r4 + c02Var.q0;
                fArr[4] = r0 + c02Var.r0;
                return true;
            }
        }
        return false;
    }

    /*  JADX ERROR: JadxRuntimeException in pass: IfRegionVisitor
        jadx.core.utils.exceptions.JadxRuntimeException: Can't remove SSA var: r11v18 org.telegram.ui.Components.ChatActivityEnterView, still in use, count: 2, list:
          (r11v18 org.telegram.ui.Components.ChatActivityEnterView) from 0x00ee: INVOKE 
          (r11v18 org.telegram.ui.Components.ChatActivityEnterView)
          (wrap:yy1:0x00ea: CONSTRUCTOR 
          (r39v0 'this' org.telegram.ui.Components.ChatActivityEnterView A[IMMUTABLE_TYPE, THIS])
          (r40v0 boolean)
          (r41v0 int)
          (r42v0 int)
          (r43v0 long)
         A[MD:(org.telegram.ui.Components.ChatActivityEnterView, boolean, int, int, long):void (m), WRAPPED] (LINE:235) call: yy1.<init>(org.telegram.ui.Components.ChatActivityEnterView, boolean, int, int, long):void type: CONSTRUCTOR)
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
    /* JADX WARN: Type inference failed for: r3v10, types: [org.telegram.tgnet.TLRPC$WebPage, qh7] */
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
            Method dump skipped, instructions count: 1875
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: org.telegram.ui.Components.ChatActivityEnterView.L1(boolean, int, int, long, boolean):boolean");
    }

    public final void L2() {
        int M0 = M0(d7c.Uf);
        int M02 = M0(d7c.De);
        int M03 = M0(d7c.Pf);
        yi9 yi9Var = this.k1;
        if (yi9Var != null) {
            yi9Var.h(M0, "Cup Red");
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
        z6c z6cVar;
        BlendMode blendMode;
        int i = Build.VERSION.SDK_INT;
        ArrayList arrayList = this.K8;
        ImageView imageView = this.A2;
        vz1 vz1Var = this.j2;
        tz1 tz1Var = this.U0;
        boolean z = false;
        if (i < 29 || ((z6cVar = this.N4) == null ? !d7c.I.o() : !z6cVar.a())) {
            if (this.J8) {
                this.J8 = false;
                Z1(tz1Var, false, null);
                Z1(vz1Var, false, null);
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
        this.H8.setAlpha(v28.I2);
        this.H8.setColorFilter(new PorterDuffColorFilter(mr2.f(0.2f, -1, M0(d7c.Je) | (-16777216)), PorterDuff.Mode.SRC_IN));
        this.I8.setAlpha(v28.T1);
        this.J8 = true;
        Z1(tz1Var, true, this.H8);
        Z1(vz1Var, true, this.H8);
        boolean h1 = d7c.h1(z6cVar);
        Z1(this.p2, h1, this.H8);
        Z1(imageView, h1, this.H8);
        int size2 = arrayList.size();
        int i4 = 0;
        while (i4 < size2) {
            Object obj2 = arrayList.get(i4);
            i4++;
            Z1((View) obj2, h1, this.H8);
        }
        u02 u02Var = this.I0;
        if (u02Var != null && u02Var.length() == 0) {
            z = true;
        }
        Z1(u02Var, z, this.I8);
    }

    public final int M0(int i) {
        if (i == d7c.Of) {
            i = d7c.Je;
        }
        z6c z6cVar = this.N4;
        return z6cVar != null ? z6cVar.h(i) : d7c.v0(null, i, false);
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
        o12 o12Var = this.Y0;
        if (o12Var != null) {
            o12Var.H(true, z, z2, true);
        }
        U1(false, !this.b3);
    }

    public final void M2() {
        k0a k0aVar = this.u2;
        if (k0aVar != null) {
            boolean z = this.v2;
            boolean z2 = this.w2 != null && this.R2 == null;
            this.v2 = z2;
            c02 c02Var = this.N0;
            ImageView imageView = this.V0;
            tz1 tz1Var = this.U0;
            if (z2) {
                k0aVar.setResourcesProvider(this.N4);
                this.u2.set(this.w2);
                this.u2.setVisibility(0);
                u02 u02Var = this.I0;
                if (u02Var != null) {
                    u02Var.setVisibility(8);
                }
                tz1Var.setVisibility(8);
                imageView.setVisibility(0);
                c02Var.setLocked(!yuc.h(this.U).p());
            } else {
                k0aVar.setVisibility(8);
                u02 u02Var2 = this.I0;
                if (u02Var2 != null) {
                    u02Var2.setVisibility(0);
                }
                tz1Var.setVisibility(0);
                imageView.setVisibility(8);
                c02Var.setLocked(false);
            }
            D2();
            if (z != this.v2) {
                R(true);
            }
        }
    }

    public final void N(boolean z) {
        qh7 qh7Var;
        boolean z2 = this.I3 < 0 && this.O4 && this.R2 == null && (ob4.g(this.U).e(getEditText() != null ? getEditText().toString() : null, this.V8) > 0 || ((qh7Var = this.L3) != null && qh7.o3(qh7Var.k)));
        ep0 ep0Var = this.i9;
        boolean z3 = ep0Var.f != z2;
        ep0Var.a(z2, z);
        c02 c02Var = this.N0;
        if (c02Var != null) {
            c02Var.y = z2;
            c02Var.invalidate();
        }
        if (z3) {
            R(z);
        }
    }

    public final boolean N0() {
        return this.p9 == 3;
    }

    public final void N1() {
        ss5 ss5Var = this.P;
        if (ss5Var == null) {
            return;
        }
        ss5Var.v(s24.p(cn.W2(uo6.a0(null, null, 2131743211, lvc.k(this.H3.j(), true))), this.P.getTextPaint().getFontMetricsInt(), 20, new ky1(this, (byte) 11)));
        ss5 ss5Var2 = this.P;
        ss5Var2.h = ss5.a(ss5Var2.getText(), this.P.getTextPaint());
    }

    public final void N2(boolean z) {
        boolean z2;
        TLRPC.TL_chatAdminRights tL_chatAdminRights;
        boolean y = im3.y(this.I3);
        ImageView imageView = this.A2;
        if (y) {
            TLRPC.Chat O0 = cq7.w1(this.V.a).O0(Long.valueOf(-this.I3));
            this.Y2 = cq7.w1(this.U).c4.getBoolean("silent_" + this.I3, false);
            z2 = fh2.T(O0) && (O0.creator || ((tL_chatAdminRights = O0.admin_rights) != null && tL_chatAdminRights.post_messages)) && !O0.megagroup;
            this.Z2 = z2;
            if (imageView != null) {
                c93 c93Var = this.i0;
                if (c93Var == null) {
                    c93Var = new c93(getContext(), R.drawable.input_notify_on);
                    this.i0 = c93Var;
                }
                c93Var.a(this.Y2, false);
                imageView.setImageDrawable(this.i0);
            } else {
                z2 = false;
            }
            r7c r7cVar = this.h2;
            if (r7cVar != null) {
                G2(r7cVar.getVisibility() == 0 ? 1 : 0);
            }
        } else {
            z2 = false;
        }
        boolean z3 = (this.R3 == null || d() || !this.R3.Z()) ? false : true;
        boolean z4 = (!z3 || this.D2 || this.x3) ? false : true;
        if (z4) {
            i0();
        }
        d02 d02Var = this.B2;
        if (d02Var != null) {
            if ((d02Var.getTag() != null && z4) || (this.B2.getTag() == null && !z4)) {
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
            d02 d02Var2 = this.B2;
            if (d02Var2 != null) {
                if (z4) {
                    d02Var2.setVisibility(0);
                }
                this.B2.setPivotX(cn.M(24.0f));
                AnimatorSet animatorSet2 = new AnimatorSet();
                this.E2 = animatorSet2;
                animatorSet2.playTogether(ObjectAnimator.ofFloat(this.B2, (Property<d02, Float>) View.ALPHA, z4 ? 1.0f : 0.0f), ObjectAnimator.ofFloat(this.B2, (Property<d02, Float>) View.SCALE_X, z4 ? 1.0f : 0.1f), ObjectAnimator.ofFloat(this.B2, (Property<d02, Float>) View.SCALE_Y, z4 ? 1.0f : 0.1f));
                this.E2.setDuration(180L);
                this.E2.addListener(new oz1(this, z4, (byte) 4));
                this.E2.start();
                return;
            }
            return;
        }
        d02 d02Var3 = this.B2;
        if (d02Var3 == null) {
            if (imageView != null) {
                imageView.setVisibility(z2 ? 0 : 8);
                return;
            }
            return;
        }
        d02Var3.setVisibility(z4 ? 0 : 8);
        this.B2.setAlpha(z4 ? 1.0f : 0.0f);
        this.B2.setScaleX(z4 ? 1.0f : 0.1f);
        this.B2.setScaleY(z4 ? 1.0f : 0.1f);
        if (imageView != null) {
            imageView.setVisibility((!z2 || this.B2.getVisibility() == 0) ? 8 : 0);
        }
        this.B2.setTranslationX(0.0f);
    }

    public final boolean O0() {
        u02 u02Var = this.I0;
        return u02Var != null && u02Var.length() > 0;
    }

    public final void O1(jv6 jv6Var, boolean z) {
        this.V8 = jv6Var;
        if (jv6Var.m() == 1 && ((TL_bots.BotInfo) jv6Var.n(0)).user_id == this.I3) {
            TL_bots.BotInfo botInfo = (TL_bots.BotInfo) jv6Var.n(0);
            TL_bots.BotMenuButton botMenuButton = botInfo.menu_button;
            if (botMenuButton instanceof TL_bots.TL_botMenuButton) {
                TL_bots.TL_botMenuButton tL_botMenuButton = (TL_bots.TL_botMenuButton) botMenuButton;
                this.m0 = tL_botMenuButton.text;
                this.n0 = tL_botMenuButton.url;
                this.p9 = 3;
            } else if (botInfo.commands.isEmpty()) {
                this.p9 = 1;
            } else {
                this.p9 = 2;
            }
        } else {
            this.p9 = 1;
        }
        bs0 bs0Var = this.r0;
        if (bs0Var != null) {
            bs0Var.E(jv6Var);
        }
        A2(z);
        N(z);
    }

    public final void O2() {
        P2(true);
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
        if (im3.y(this.I3)) {
            TLRPC.Chat O0 = cq7.w1(this.V.a).O0(Long.valueOf(-this.I3));
            z = fh2.T(O0) && !O0.megagroup;
            if (z && !O0.creator && ((tL_chatAdminRights = O0.admin_rights) == null || !tL_chatAdminRights.post_messages)) {
                this.W2 = false;
            }
            this.B0 = fh2.s(O0);
            this.C0 = fh2.v(O0);
        } else {
            z = false;
        }
        if (!xwa.t0) {
            this.W2 = false;
        }
        if (this.W2) {
            if (xwa.L0) {
                CameraController.getInstance().initCamera(null);
            }
            z2 = cq7.g1().getBoolean(z ? "currentModeVideoChannel" : "currentModeVideo", z);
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
        ss5 ss5Var = this.R;
        if (ss5Var != null) {
            ss5Var.f(true);
        }
        ss5 ss5Var2 = this.P;
        if (ss5Var2 != null) {
            ss5Var2.f(true);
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

    public void P2(boolean z) {
        Q2(false, z);
    }

    @Override // i5b
    public final void Q(int i, boolean z) {
        qh7 qh7Var;
        u02 u02Var;
        TLRPC.TL_replyKeyboardMarkup tL_replyKeyboardMarkup;
        boolean z2;
        int i2;
        int i3;
        npd npdVar;
        boolean z3 = false;
        if (this.J2 != 0) {
            this.D3 = i;
            this.E3 = z;
            this.r3 = i > 0;
            K();
            return;
        }
        if (i > cn.M(50.0f) && this.r3 && !cn.E) {
            if (z) {
                this.q3 = i;
                cq7.f1().edit().putInt("kbd_height_land3", this.q3).commit();
            } else {
                this.p3 = i;
                cq7.f1().edit().putInt("kbd_height", this.p3).commit();
            }
        }
        if (this.r3 && this.a1 && this.Y0 == null) {
            this.a1 = false;
        }
        boolean Z0 = Z0();
        j5b j5bVar = this.e2;
        wx1 wx1Var = this.H3;
        if (Z0) {
            int i4 = z ? this.q3 : this.p3;
            if (wx1Var != null && wx1Var.getParentLayout() != null) {
                i4 -= ((ActionBarLayout) wx1Var.getParentLayout()).u(false);
            }
            if (this.X2 == 1) {
                l12 l12Var = this.z2;
                if (!l12Var.f) {
                    i4 = Math.min(l12Var.getKeyboardHeight(), i4);
                }
            }
            int i5 = this.X2;
            View view = i5 == 0 ? this.Y0 : i5 == 1 ? this.z2 : null;
            l12 l12Var2 = this.z2;
            if (l12Var2 != null) {
                l12Var2.setPanelHeight(i4);
                npd npdVar2 = this.d9;
                if (npdVar2 != null && i4 > 0 && this.X2 == 1) {
                    ((qpd) npdVar2).h(i4);
                }
            }
            if (view != null) {
                FrameLayout.LayoutParams layoutParams = (FrameLayout.LayoutParams) view.getLayoutParams();
                if (!this.s4 && !this.r4 && (((i2 = layoutParams.width) != (i3 = cn.q.x) || layoutParams.height != i4) && ((npdVar = this.d9) == null || i2 != -1 || layoutParams.height != -1))) {
                    if (npdVar == null) {
                        layoutParams.width = i3;
                        layoutParams.height = i4;
                        view.setLayoutParams(layoutParams);
                    }
                    if (j5bVar != null) {
                        int i6 = this.s3;
                        this.s3 = layoutParams.height;
                        j5bVar.requestLayout();
                        r1();
                        if (this.a3 && !this.r3 && i6 != this.s3 && A1()) {
                            AnimatorSet animatorSet = new AnimatorSet();
                            this.Z0 = animatorSet;
                            if (this.d9 != null) {
                                animatorSet.playTogether(ValueAnimator.ofFloat(this.s3 - i6, 0.0f));
                            } else {
                                animatorSet.playTogether(ObjectAnimator.ofFloat(view, (Property<View, Float>) View.TRANSLATION_Y, this.s3 - i6, 0.0f));
                            }
                            this.Z0.setInterpolator(kb.w);
                            this.Z0.setDuration(250L);
                            this.Z0.addListener(new pz1(this, z3 ? 1 : 0));
                            cn.h3(this.P4, 50L);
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
        } else if (!this.r3 && !Z0() && (qh7Var = this.e3) != null && this.L3 != qh7Var && !N0() && !C() && !org.telegram.ui.ActionBar.e.hasSheets(wx1Var) && (((u02Var = this.I0) == null || TextUtils.isEmpty(u02Var.getText())) && (tL_replyKeyboardMarkup = this.f3) != null && !tL_replyKeyboardMarkup.rows.isEmpty())) {
            kb kbVar = j5bVar.L;
            if (kbVar.f) {
                kbVar.j();
            } else {
                kbVar.v = true;
            }
            o2(1, 1, false, true);
        }
        if (this.s3 != 0 && !(z2 = this.r3) && z2 != z4 && !Z0()) {
            this.s3 = 0;
            j5bVar.requestLayout();
        }
        if (this.r3 && this.c4) {
            this.c4 = false;
            if (this.h4) {
                this.h4 = false;
                this.z2.setButtons(this.f3);
            }
            cn.r(this.j4);
        }
        r1();
    }

    public final void Q0(boolean z) {
        R0(z, false, true);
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
    public final void Q1(qh7 qh7Var, boolean z, boolean z2) {
        TLRPC.TL_replyKeyboardMarkup tL_replyKeyboardMarkup;
        u02 u02Var;
        qh7 qh7Var2 = this.L3;
        if (qh7Var2 != null && qh7Var2 == this.e3 && qh7Var2 != qh7Var) {
            this.O3 = qh7Var;
            return;
        }
        qh7 qh7Var3 = this.e3;
        if (qh7Var3 != null) {
            if (qh7Var3 == qh7Var) {
                return;
            }
        } else if (qh7Var == null) {
            return;
        }
        if (this.z2 == null) {
            l12 l12Var = new l12(this, this.G3, this.N4);
            this.z2 = l12Var;
            l12Var.setVisibility(8);
            this.b1 = false;
            this.z2.setDelegate(new hz1(this));
            this.f2.addView(this.z2);
        }
        this.e3 = qh7Var;
        if (qh7Var != null) {
            TLRPC.ReplyMarkup replyMarkup = qh7Var.k.reply_markup;
            if (replyMarkup instanceof TLRPC.TL_replyKeyboardMarkup) {
                tL_replyKeyboardMarkup = (TLRPC.TL_replyKeyboardMarkup) replyMarkup;
                this.f3 = tL_replyKeyboardMarkup;
                l12 l12Var2 = this.z2;
                Point point = cn.q;
                l12Var2.setPanelHeight(point.x <= point.y ? this.q3 : this.p3);
                if (this.f3 == null) {
                    SharedPreferences sharedPreferences = cq7.w1(this.U).d4;
                    if (this.e3 != this.L3 && qh7Var != null) {
                        if (this.f3.single_use) {
                        }
                        if (!this.f3.is_persistent) {
                        }
                    }
                    boolean z3 = true;
                    boolean z4 = z ? z3 : false;
                    this.z2.setButtons(this.f3);
                    if (z4 && (((u02Var = this.I0) == null || u02Var.length() == 0) && !Z0())) {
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
        l12 l12Var22 = this.z2;
        Point point2 = cn.q;
        l12Var22.setPanelHeight(point2.x <= point2.y ? this.q3 : this.p3);
        if (this.f3 == null) {
        }
        A2(true);
    }

    public final void Q2(boolean z, boolean z2) {
        TLRPC.Chat chat;
        TLRPC.Peer peer;
        float f;
        float f2;
        float f3;
        u02 u02Var;
        qpa qpaVar;
        qpa qpaVar2;
        AnimatorSet animatorSet;
        rz1 rz1Var;
        if (this.R3 != null) {
            d0();
            if (this.o9) {
                peer = this.R3.g();
                chat = null;
            } else {
                TLRPC.Chat O0 = cq7.w1(this.U).O0(Long.valueOf(-this.I3));
                TLRPC.ChatFull P0 = cq7.w1(this.U).P0(-this.I3);
                TLRPC.Peer peer2 = P0 != null ? P0.default_send_as : null;
                chat = O0;
                peer = peer2;
            }
            if (peer == null && this.R3.r() != null && !this.R3.r().peers.isEmpty()) {
                peer = this.R3.r().peers.get(0).peer;
            }
            wx1 wx1Var = this.H3;
            boolean z3 = (z || peer == null || (this.R3.r() != null && this.R3.r().peers.size() <= 1) || Y0() || c1() || (((animatorSet = this.l3) != null && animatorSet.isRunning() && !this.b6) || (((rz1Var = this.i1) != null && rz1Var.getVisibility() == 0) || ((!this.o9 && ((fh2.V(chat) && !fh2.k(chat)) || fh2.p0(chat))) || (wx1Var != null && wx1Var.k4 == 9))))) ? false : true;
            if (z3) {
                j0();
            }
            if (peer != null) {
                long j = peer.channel_id;
                int i = this.U;
                if (j != 0) {
                    TLRPC.Chat O02 = cq7.w1(i).O0(Long.valueOf(peer.channel_id));
                    if (O02 != null && (qpaVar2 = this.t0) != null) {
                        qpaVar2.setAvatar(O02);
                        this.t0.setContentDescription(uo6.a0(null, null, 2131754771, O02.title));
                    }
                } else {
                    TLRPC.User b2 = cq7.w1(i).b2(Long.valueOf(peer.user_id));
                    if (b2 != null && (qpaVar = this.t0) != null) {
                        qpaVar.setAvatar(b2);
                        this.t0.setContentDescription(uo6.a0(null, null, 2131754771, h03.m(0, b2.first_name, b2.last_name)));
                    }
                }
            }
            qpa qpaVar3 = this.t0;
            boolean z4 = qpaVar3 != null && qpaVar3.getVisibility() == 0;
            int M = cn.M(2.0f);
            float f4 = 1.0f;
            if (z3) {
                f = 0.0f;
            } else {
                f = 1.0f;
                f4 = 0.0f;
            }
            qpa qpaVar4 = this.t0;
            if (qpaVar4 != null) {
                ViewGroup.MarginLayoutParams marginLayoutParams = (ViewGroup.MarginLayoutParams) qpaVar4.getLayoutParams();
                qpa qpaVar5 = this.t0;
                if (z3) {
                    f3 = ((-qpaVar5.getLayoutParams().width) - marginLayoutParams.leftMargin) - M;
                    f2 = 0.0f;
                } else {
                    f2 = ((-qpaVar5.getLayoutParams().width) - marginLayoutParams.leftMargin) - M;
                    f3 = 0.0f;
                }
            } else {
                f2 = 0.0f;
                f3 = 0.0f;
            }
            if (z4 != z3) {
                qpa qpaVar6 = this.t0;
                ValueAnimator valueAnimator = qpaVar6 == null ? null : (ValueAnimator) qpaVar6.getTag();
                if (valueAnimator != null) {
                    valueAnimator.cancel();
                    this.t0.setTag(null);
                }
                tz1 tz1Var = this.U0;
                if (!z3 && this.t0 != null && l0() && this.x3 && (u02Var = this.I0) != null && z2) {
                    float translationX = this.I0.getTranslationX() + u02Var.getLeft();
                    float translationX2 = tz1Var.getTranslationX() + tz1Var.getLeft();
                    this.t0.setVisibility(8);
                    this.t0.setTranslationX(0.0f);
                    this.t0.setAlpha(0.0f);
                    u02 u02Var2 = this.I0;
                    u02Var2.getViewTreeObserver().addOnPreDrawListener(new j12(this, u02Var2, translationX, translationX2));
                    return;
                }
                if ((this.o9 || (wx1Var != null && wx1Var.h7() == 0 && wx1Var.k6)) && z2) {
                    ValueAnimator duration = ValueAnimator.ofFloat(0.0f, 1.0f).setDuration(150L);
                    qpa qpaVar7 = this.t0;
                    if (qpaVar7 != null) {
                        qpaVar7.setTranslationX(f3);
                    }
                    this.K = f3;
                    I2();
                    float f5 = f2;
                    float f6 = f4;
                    float f7 = f3;
                    duration.addUpdateListener(new py1(this, f7, f5, f, f6, (byte) 1));
                    duration.addListener(new k12(this, z3, f, f7, f6, f5));
                    duration.start();
                    qpa qpaVar8 = this.t0;
                    if (qpaVar8 != null) {
                        qpaVar8.setTag(duration);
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
                qpa qpaVar9 = this.t0;
                if (qpaVar9 != null) {
                    qpaVar9.setVisibility(z5 ? 0 : 8);
                    this.t0.setTranslationX(f9);
                }
                float f10 = z5 ? f9 : 0.0f;
                tz1Var.setTranslationX(f10);
                this.K = f10;
                I2();
                qpa qpaVar10 = this.t0;
                if (qpaVar10 != null) {
                    qpaVar10.setAlpha(f8);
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
    public final void R(boolean z) {
        c02 c02Var;
        String str;
        a aVar;
        ImageView imageView;
        int i;
        boolean z2;
        AnimatorSet animatorSet;
        ?? r15;
        ImageView imageView2;
        boolean z3;
        vz1 vz1Var;
        vz1 vz1Var2;
        AnimatorSet animatorSet2;
        int i2;
        float f;
        vz1 vz1Var3;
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
        R2();
        u02 u02Var = this.I0;
        CharSequence q1 = u02Var == null ? "" : cn.q1(u02Var.getTextToUse());
        int i4 = this.K0;
        c02 c02Var2 = this.N0;
        qz1 qz1Var = this.R4;
        a aVar2 = this.d1;
        Property property = View.SCALE_X;
        Property property2 = View.SCALE_Y;
        Property property3 = View.ALPHA;
        r7c r7cVar = this.h2;
        a02 a02Var = this.f1;
        f22 f22Var = this.J0;
        vz1 vz1Var4 = this.j2;
        ImageView imageView4 = this.T0;
        boolean z6 = z5;
        if (i4 <= 0 || i4 == Integer.MAX_VALUE || f1()) {
            int length = q1.length();
            ep0 ep0Var = this.h9;
            if (length > 0 || this.z3 || this.v2 || this.T3 != null || this.W3 != null || ((this.K0 == Integer.MAX_VALUE && !f1()) || ((this.o9 && getStarsPrice() > 0) || ep0Var.f))) {
                u02 u02Var2 = this.I0;
                String caption = u02Var2 == null ? null : u02Var2.getCaption();
                boolean z7 = caption != null && (getSendButtonInternal().getVisibility() == 0 || ((vz1Var2 = this.W0) != null && vz1Var2.getVisibility() == 0));
                boolean z8 = caption == null && (imageView4.getVisibility() == 0 || ((vz1Var = this.W0) != null && vz1Var.getVisibility() == 0));
                int M0 = (this.K0 != Integer.MAX_VALUE || f1()) ? M0(d7c.Je) : M0(d7c.Fl);
                boolean X0 = X0();
                c02Var = c02Var2;
                if (M0 != this.O0) {
                    this.O0 = M0;
                    Drawable background = c02Var.getBackground();
                    int i5 = M0;
                    int red = Color.red(i5);
                    aVar = aVar2;
                    int green = Color.green(i5);
                    str = caption;
                    int blue = Color.blue(i5);
                    imageView = imageView4;
                    d7c.G1(background, Color.argb(24, red, green, blue), true);
                } else {
                    str = caption;
                    aVar = aVar2;
                    imageView = imageView4;
                }
                if (aVar.getVisibility() != 0 && f22Var.getVisibility() != 0 && !z7 && !z8 && !ep0Var.f) {
                    z22 z22Var = this.e9;
                    if (z22Var != null) {
                        z22Var.e(0, X0 && !s3(), true);
                        if (vz1Var4 != null) {
                            ViewPropertyAnimator viewPropertyAnimator = this.i2;
                            if (viewPropertyAnimator != null) {
                                viewPropertyAnimator.cancel();
                                this.i2 = null;
                            }
                            ViewPropertyAnimator animate = vz1Var4.animate();
                            float f2 = A(X0) ? 0.0f : 1.0f;
                            this.n2 = f2;
                            ViewPropertyAnimator duration = animate.alpha(f2).scaleX(A(X0) ? 0.5f : 1.0f).scaleY(A(X0) ? 0.5f : 1.0f).setInterpolator(k93.h).setDuration(320L);
                            this.i2 = duration;
                            duration.start();
                        }
                    }
                } else {
                    if (!z6) {
                        ImageView imageView5 = imageView;
                        String str2 = str;
                        a02Var.setScaleX(0.1f);
                        a02Var.setScaleY(0.1f);
                        a02Var.setAlpha(0.0f);
                        aVar.setVisibility(8);
                        if (f22Var.getVisibility() == 0) {
                            f22Var.setScaleX(0.1f);
                            f22Var.setScaleY(0.1f);
                            f22Var.setAlpha(0.0f);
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
                        vz1 vz1Var5 = this.W0;
                        if (vz1Var5 == null || vz1Var5.getVisibility() != 0) {
                            i = 8;
                        } else {
                            this.W0.setScaleX(0.1f);
                            this.W0.setScaleY(0.1f);
                            this.W0.setAlpha(0.0f);
                            i = 8;
                            this.W0.setVisibility(8);
                        }
                        if (r7cVar != null) {
                            r7cVar.setVisibility(i);
                            if (this.R3 != null && getVisibility() == 0) {
                                this.R3.M();
                            }
                            G2(0);
                            z22 z22Var2 = this.e9;
                            if (z22Var2 != null) {
                                z22Var2.e(0, X0 && !s3(), true);
                                if (vz1Var4 != null) {
                                    float f3 = A(X0) ? 0.0f : 1.0f;
                                    this.n2 = f3;
                                    vz1Var4.setAlpha(f3);
                                    vz1Var4.setScaleX(A(X0) ? 0.5f : 1.0f);
                                    vz1Var4.setScaleY(A(X0) ? 0.5f : 1.0f);
                                }
                            } else if (vz1Var4 != null) {
                                this.n2 = 0.0f;
                                vz1Var4.setAlpha(0.0f);
                                vz1Var4.setScaleX(0.5f);
                                vz1Var4.setScaleY(0.5f);
                            }
                        }
                        z2 = true;
                        this.D2 = true;
                        if (this.B2 != null) {
                            y12 y12Var = this.R3;
                            if (y12Var != null && y12Var.Z()) {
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
                            imageView3.animate().translationX(z3 ? -y50.d(64.0f, c02Var.l(), 0) : cn.M(42.0f)).setDuration(320L).setInterpolator(k93.h).start();
                            return;
                        } else {
                            imageView3.setTranslationX(z3 ? -y50.d(64.0f, c02Var.l(), 0) : cn.M(42.0f));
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
                    if (r7cVar != null) {
                        this.k3 = new AnimatorSet();
                        ArrayList arrayList = new ArrayList();
                        arrayList.add(ObjectAnimator.ofFloat(r7cVar, qz1Var, 0.0f));
                        arrayList.add(ObjectAnimator.ofFloat(r7cVar, (Property<r7c, Float>) property, 0.5f));
                        ViewPropertyAnimator viewPropertyAnimator2 = this.i2;
                        if (viewPropertyAnimator2 != null) {
                            viewPropertyAnimator2.cancel();
                            this.i2 = null;
                        }
                        z22 z22Var3 = this.e9;
                        if (z22Var3 != null) {
                            z22Var3.e(0, X0 && !s3(), true);
                            if (vz1Var4 != null) {
                                float f4 = A(X0) ? 0.0f : 1.0f;
                                this.n2 = f4;
                                arrayList.add(ObjectAnimator.ofFloat(vz1Var4, (Property<vz1, Float>) property3, f4));
                                arrayList.add(ObjectAnimator.ofFloat(vz1Var4, (Property<vz1, Float>) property, A(X0) ? 0.5f : 1.0f));
                                arrayList.add(ObjectAnimator.ofFloat(vz1Var4, (Property<vz1, Float>) property2, A(X0) ? 0.5f : 1.0f));
                            }
                        } else if (vz1Var4 != null) {
                            this.n2 = 0.0f;
                            arrayList.add(ObjectAnimator.ofFloat(vz1Var4, (Property<vz1, Float>) property3, 0.0f));
                            arrayList.add(ObjectAnimator.ofFloat(vz1Var4, (Property<vz1, Float>) property, 0.5f));
                            arrayList.add(ObjectAnimator.ofFloat(vz1Var4, (Property<vz1, Float>) property2, 0.5f));
                        }
                        y12 y12Var2 = this.R3;
                        boolean z10 = y12Var2 != null && y12Var2.Z();
                        this.D2 = true;
                        d02 d02Var = this.B2;
                        if (d02Var != null) {
                            d02Var.setScaleY(1.0f);
                            d02 d02Var2 = this.B2;
                            if (z10) {
                                d02Var2.setTag(null);
                                arrayList.add(ObjectAnimator.ofFloat(this.B2, (Property<d02, Float>) property3, 0.0f));
                                arrayList.add(ObjectAnimator.ofFloat(this.B2, (Property<d02, Float>) property, 0.0f));
                                arrayList.add(p(0.0f));
                            } else {
                                d02Var2.setAlpha(0.0f);
                                this.B2.setScaleX(0.0f);
                                this.B2.setTranslationX(0.0f);
                            }
                        }
                        this.k3.playTogether(arrayList);
                        this.k3.setDuration(100L);
                        this.k3.addListener(new oz1(this, z10, b2));
                        this.k3.start();
                        G2(0);
                        if (this.R3 != null && getVisibility() == 0) {
                            this.R3.M();
                        }
                    }
                    this.j3 = new AnimatorSet();
                    ArrayList arrayList2 = new ArrayList();
                    if (aVar.getVisibility() == 0) {
                        r15 = 0;
                        arrayList2.add(ObjectAnimator.ofFloat(a02Var, (Property<a02, Float>) property, 0.1f));
                        arrayList2.add(ObjectAnimator.ofFloat(a02Var, (Property<a02, Float>) property2, 0.1f));
                        arrayList2.add(ObjectAnimator.ofFloat(a02Var, (Property<a02, Float>) property3, 0.0f));
                    } else {
                        r15 = 0;
                    }
                    vz1 vz1Var6 = this.W0;
                    if (vz1Var6 != null && vz1Var6.getVisibility() == 0) {
                        vz1 vz1Var7 = this.W0;
                        float[] fArr = new float[1];
                        fArr[r15] = 0.1f;
                        arrayList2.add(ObjectAnimator.ofFloat(vz1Var7, (Property<vz1, Float>) property, fArr));
                        vz1 vz1Var8 = this.W0;
                        float[] fArr2 = new float[1];
                        fArr2[r15] = 0.1f;
                        arrayList2.add(ObjectAnimator.ofFloat(vz1Var8, (Property<vz1, Float>) property2, fArr2));
                        vz1 vz1Var9 = this.W0;
                        float[] fArr3 = new float[1];
                        fArr3[r15] = 0.0f;
                        arrayList2.add(ObjectAnimator.ofFloat(vz1Var9, (Property<vz1, Float>) property3, fArr3));
                    }
                    if (f22Var.getVisibility() == 0) {
                        float[] fArr4 = new float[1];
                        fArr4[r15] = 0.1f;
                        arrayList2.add(ObjectAnimator.ofFloat(f22Var, (Property<f22, Float>) property, fArr4));
                        float[] fArr5 = new float[1];
                        fArr5[r15] = 0.1f;
                        arrayList2.add(ObjectAnimator.ofFloat(f22Var, (Property<f22, Float>) property2, fArr5));
                        float[] fArr6 = new float[1];
                        fArr6[r15] = 0.0f;
                        arrayList2.add(ObjectAnimator.ofFloat(f22Var, (Property<f22, Float>) property3, fArr6));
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
                        this.j3.setInterpolator(k93.h);
                        this.j3.addListener(new v5((Object) this, (Object) str, (byte) 13));
                        this.j3.start();
                    }
                    imageView2 = imageView;
                    if (str == null) {
                    }
                    this.j3.playTogether(arrayList2);
                    this.j3.setDuration(220L);
                    this.j3.setInterpolator(k93.h);
                    this.j3.addListener(new v5((Object) this, (Object) str, (byte) 13));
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
            if (this.Y0 == null || !this.a1 || (!(this.p4 || (this.q4 && this.J2 == 2)) || cn.E || this.o9)) {
                if (getSendButtonInternal().getVisibility() == 0 || imageView4.getVisibility() == 0 || (((vz1Var3 = this.W0) != null && vz1Var3.getVisibility() == 0) || f22Var.getVisibility() == 0)) {
                    if (!z6) {
                        f22Var.setScaleX(0.1f);
                        f22Var.setScaleY(0.1f);
                        f22Var.setAlpha(0.0f);
                        setSlowModeButtonVisible(false);
                        getSendButtonInternal().setScaleX(0.1f);
                        getSendButtonInternal().setScaleY(0.1f);
                        getSendButtonInternal().setAlpha(0.0f);
                        getSendButtonInternal().setVisibility(8);
                        imageView4.setScaleX(0.1f);
                        imageView4.setScaleY(0.1f);
                        imageView4.setAlpha(0.0f);
                        imageView4.setVisibility(8);
                        vz1 vz1Var10 = this.W0;
                        if (vz1Var10 != null) {
                            vz1Var10.setScaleX(0.1f);
                            this.W0.setScaleY(0.1f);
                            this.W0.setAlpha(0.0f);
                            this.W0.setVisibility(8);
                        }
                        a02Var.setScaleX(1.0f);
                        a02Var.setScaleY(1.0f);
                        a02Var.setAlpha(1.0f);
                        aVar2.setVisibility(0);
                        if (r7cVar != null) {
                            if (getVisibility() == 0) {
                                this.R3.z1();
                            }
                            this.I = 1.0f;
                            z2();
                            r7cVar.setScaleX(1.0f);
                            r7cVar.setVisibility(0);
                            G2(1);
                        }
                        if (vz1Var4 != null) {
                            ViewPropertyAnimator viewPropertyAnimator3 = this.i2;
                            if (viewPropertyAnimator3 != null) {
                                viewPropertyAnimator3.cancel();
                                this.i2 = null;
                            }
                            this.n2 = 1.0f;
                            vz1Var4.setAlpha(1.0f);
                            vz1Var4.setScaleX(1.0f);
                            vz1Var4.setScaleY(1.0f);
                        }
                        this.D2 = false;
                        y12 y12Var3 = this.R3;
                        if (y12Var3 != null && y12Var3.Z()) {
                            i0();
                        }
                        if (this.B2 != null) {
                            y12 y12Var4 = this.R3;
                            if (y12Var4 != null && y12Var4.Z()) {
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
                        if (r7cVar != null) {
                            if (r7cVar.getVisibility() != 0) {
                                r7cVar.setVisibility(0);
                                this.I = 0.0f;
                                z2();
                                r7cVar.setScaleX(0.0f);
                            }
                            this.k3 = new AnimatorSet();
                            ArrayList arrayList3 = new ArrayList();
                            arrayList3.add(ObjectAnimator.ofFloat(r7cVar, qz1Var, 1.0f));
                            arrayList3.add(ObjectAnimator.ofFloat(r7cVar, (Property<r7c, Float>) property, 1.0f));
                            z22 z22Var4 = this.e9;
                            if (z22Var4 != null) {
                                z22Var4.e(0, false, true);
                            }
                            if (vz1Var4 != null) {
                                ViewPropertyAnimator viewPropertyAnimator4 = this.i2;
                                if (viewPropertyAnimator4 != null) {
                                    viewPropertyAnimator4.cancel();
                                    this.i2 = null;
                                }
                                this.n2 = 1.0f;
                                arrayList3.add(ObjectAnimator.ofFloat(vz1Var4, (Property<vz1, Float>) property3, 1.0f));
                                arrayList3.add(ObjectAnimator.ofFloat(vz1Var4, (Property<vz1, Float>) property, 1.0f));
                                arrayList3.add(ObjectAnimator.ofFloat(vz1Var4, (Property<vz1, Float>) property2, 1.0f));
                            }
                            y12 y12Var5 = this.R3;
                            boolean z11 = y12Var5 != null && y12Var5.Z();
                            this.D2 = false;
                            if (z11) {
                                i0();
                            }
                            d02 d02Var3 = this.B2;
                            if (d02Var3 != null) {
                                if (z11) {
                                    d02Var3.setVisibility(0);
                                    this.B2.setTag(1);
                                    this.B2.setPivotX(cn.M(44.0f));
                                    arrayList3.add(ObjectAnimator.ofFloat(this.B2, (Property<d02, Float>) property3, 1.0f));
                                    arrayList3.add(ObjectAnimator.ofFloat(this.B2, (Property<d02, Float>) property, 1.0f));
                                    arrayList3.add(p(0.0f));
                                    ImageView imageView7 = this.A2;
                                    if (imageView7 != null && imageView7.getVisibility() == 0) {
                                        imageView7.setVisibility(8);
                                    }
                                } else {
                                    d02Var3.setAlpha(1.0f);
                                    this.B2.setScaleX(1.0f);
                                    this.B2.setScaleY(1.0f);
                                    this.B2.setTranslationX(0.0f);
                                }
                            }
                            this.k3.playTogether(arrayList3);
                            this.k3.setDuration(100L);
                            this.k3.addListener(new pz1(this, (byte) 9));
                            this.k3.start();
                            G2(1);
                            if (getVisibility() == 0) {
                                this.R3.z1();
                            }
                        }
                        aVar2.setVisibility(0);
                        this.j3 = new AnimatorSet();
                        this.n3 = (byte) 2;
                        ArrayList arrayList4 = new ArrayList();
                        wx1 wx1Var = this.H3;
                        TLRPC.Chat e = wx1Var == null ? null : wx1Var.e();
                        TLRPC.UserFull userFull = wx1Var == null ? this.O : wx1Var.y8;
                        if (e != null) {
                            if (!fh2.v(e)) {
                                if (!fh2.s(e)) {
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
                            arrayList4.add(ObjectAnimator.ofFloat(a02Var, (Property<a02, Float>) property, fArr13));
                            float[] fArr14 = new float[i2];
                            fArr14[0] = 1.0f;
                            arrayList4.add(ObjectAnimator.ofFloat(a02Var, (Property<a02, Float>) property2, fArr14));
                            float[] fArr15 = new float[i2];
                            fArr15[0] = f;
                            arrayList4.add(ObjectAnimator.ofFloat(a02Var, (Property<a02, Float>) property3, fArr15));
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
                                vz1 vz1Var11 = this.W0;
                                if (vz1Var11 != null && vz1Var11.getVisibility() == 0) {
                                    vz1 vz1Var12 = this.W0;
                                    float[] fArr19 = new float[i2];
                                    fArr19[0] = 0.1f;
                                    arrayList4.add(ObjectAnimator.ofFloat(vz1Var12, (Property<vz1, Float>) property, fArr19));
                                    vz1 vz1Var13 = this.W0;
                                    float[] fArr20 = new float[i2];
                                    fArr20[0] = 0.1f;
                                    arrayList4.add(ObjectAnimator.ofFloat(vz1Var13, (Property<vz1, Float>) property2, fArr20));
                                    vz1 vz1Var14 = this.W0;
                                    float[] fArr21 = new float[i2];
                                    fArr21[0] = 0.0f;
                                    arrayList4.add(ObjectAnimator.ofFloat(vz1Var14, (Property<vz1, Float>) property3, fArr21));
                                } else if (f22Var.getVisibility() == 0) {
                                    float[] fArr22 = new float[i2];
                                    fArr22[0] = 0.1f;
                                    arrayList4.add(ObjectAnimator.ofFloat(f22Var, (Property<f22, Float>) property, fArr22));
                                    float[] fArr23 = new float[i2];
                                    fArr23[0] = 0.1f;
                                    arrayList4.add(ObjectAnimator.ofFloat(f22Var, (Property<f22, Float>) property2, fArr23));
                                    float[] fArr24 = new float[i2];
                                    fArr24[0] = 0.0f;
                                    arrayList4.add(ObjectAnimator.ofFloat(f22Var, (Property<f22, Float>) property3, fArr24));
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
                            this.j3.addListener(new pz1(this, (byte) 10));
                            this.j3.start();
                        }
                        i2 = 1;
                        float[] fArr132 = new float[i2];
                        fArr132[0] = 1.0f;
                        arrayList4.add(ObjectAnimator.ofFloat(a02Var, (Property<a02, Float>) property, fArr132));
                        float[] fArr142 = new float[i2];
                        fArr142[0] = 1.0f;
                        arrayList4.add(ObjectAnimator.ofFloat(a02Var, (Property<a02, Float>) property2, fArr142));
                        float[] fArr152 = new float[i2];
                        fArr152[0] = f;
                        arrayList4.add(ObjectAnimator.ofFloat(a02Var, (Property<a02, Float>) property3, fArr152));
                        if (imageView4.getVisibility() != 0) {
                        }
                        this.j3.playTogether(arrayList4);
                        this.j3.setDuration(150L);
                        this.j3.addListener(new pz1(this, (byte) 10));
                        this.j3.start();
                    }
                }
            } else if (!z6) {
                f22Var.setScaleX(0.1f);
                f22Var.setScaleY(0.1f);
                f22Var.setAlpha(0.0f);
                setSlowModeButtonVisible(false);
                getSendButtonInternal().setScaleX(0.1f);
                getSendButtonInternal().setScaleY(0.1f);
                getSendButtonInternal().setAlpha(0.0f);
                getSendButtonInternal().setVisibility(8);
                imageView4.setScaleX(0.1f);
                imageView4.setScaleY(0.1f);
                imageView4.setAlpha(0.0f);
                imageView4.setVisibility(8);
                a02Var.setScaleX(0.1f);
                a02Var.setScaleY(0.1f);
                a02Var.setAlpha(0.0f);
                aVar2.setVisibility(8);
                c0();
                this.W0.setScaleX(1.0f);
                this.W0.setScaleY(1.0f);
                this.W0.setAlpha(1.0f);
                this.W0.setVisibility(0);
                if (r7cVar != null) {
                    if (getVisibility() == 0) {
                        this.R3.z1();
                    }
                    r7cVar.setVisibility(0);
                    G2(1);
                }
                this.D2 = false;
                y12 y12Var6 = this.R3;
                boolean z12 = y12Var6 != null && y12Var6.Z();
                if (z12) {
                    i0();
                }
                d02 d02Var4 = this.B2;
                if (d02Var4 != null) {
                    if (z12) {
                        d02Var4.setVisibility(0);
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
                if (r7cVar != null && !this.o3) {
                    r7cVar.setVisibility(0);
                    this.k3 = new AnimatorSet();
                    ArrayList arrayList5 = new ArrayList();
                    arrayList5.add(ObjectAnimator.ofFloat(r7cVar, qz1Var, 1.0f));
                    arrayList5.add(ObjectAnimator.ofFloat(r7cVar, (Property<r7c, Float>) property, 1.0f));
                    z22 z22Var5 = this.e9;
                    if (z22Var5 != null) {
                        z22Var5.e(0, false, true);
                    }
                    if (vz1Var4 != null) {
                        ViewPropertyAnimator viewPropertyAnimator5 = this.i2;
                        if (viewPropertyAnimator5 != null) {
                            viewPropertyAnimator5.cancel();
                            this.i2 = null;
                        }
                        this.n2 = 1.0f;
                        arrayList5.add(ObjectAnimator.ofFloat(vz1Var4, (Property<vz1, Float>) property3, 1.0f));
                        arrayList5.add(ObjectAnimator.ofFloat(vz1Var4, (Property<vz1, Float>) property, 1.0f));
                        arrayList5.add(ObjectAnimator.ofFloat(vz1Var4, (Property<vz1, Float>) property2, 1.0f));
                    }
                    y12 y12Var7 = this.R3;
                    boolean z13 = y12Var7 != null && y12Var7.Z();
                    this.D2 = false;
                    if (z13) {
                        i0();
                    }
                    d02 d02Var5 = this.B2;
                    if (d02Var5 != null) {
                        d02Var5.setScaleY(1.0f);
                        d02 d02Var6 = this.B2;
                        if (z13) {
                            d02Var6.setVisibility(0);
                            this.B2.setTag(1);
                            this.B2.setPivotX(cn.M(44.0f));
                            arrayList5.add(ObjectAnimator.ofFloat(this.B2, (Property<d02, Float>) property3, 1.0f));
                            arrayList5.add(ObjectAnimator.ofFloat(this.B2, (Property<d02, Float>) property, 1.0f));
                            arrayList5.add(p(0.0f));
                        } else {
                            d02Var6.setAlpha(1.0f);
                            this.B2.setScaleX(1.0f);
                            this.B2.setTranslationX(0.0f);
                        }
                    }
                    this.k3.playTogether(arrayList5);
                    this.k3.setDuration(100L);
                    this.k3.addListener(new pz1(this, (byte) 7));
                    this.k3.start();
                    G2(1);
                    if (getVisibility() == 0) {
                        this.R3.z1();
                    }
                }
                c0();
                this.W0.setVisibility(0);
                this.j3 = new AnimatorSet();
                this.n3 = (byte) 4;
                ArrayList arrayList6 = new ArrayList();
                arrayList6.add(ObjectAnimator.ofFloat(this.W0, (Property<vz1, Float>) property, 1.0f));
                arrayList6.add(ObjectAnimator.ofFloat(this.W0, (Property<vz1, Float>) property2, 1.0f));
                arrayList6.add(ObjectAnimator.ofFloat(this.W0, (Property<vz1, Float>) property3, 1.0f));
                if (imageView4.getVisibility() == 0) {
                    arrayList6.add(ObjectAnimator.ofFloat(imageView4, (Property<ImageView, Float>) property, 0.1f));
                    arrayList6.add(ObjectAnimator.ofFloat(imageView4, (Property<ImageView, Float>) property2, 0.1f));
                    arrayList6.add(ObjectAnimator.ofFloat(imageView4, (Property<ImageView, Float>) property3, 0.0f));
                } else if (aVar2.getVisibility() == 0) {
                    arrayList6.add(ObjectAnimator.ofFloat(a02Var, (Property<a02, Float>) property, 0.1f));
                    arrayList6.add(ObjectAnimator.ofFloat(a02Var, (Property<a02, Float>) property2, 0.1f));
                    arrayList6.add(ObjectAnimator.ofFloat(a02Var, (Property<a02, Float>) property3, 0.0f));
                } else if (f22Var.getVisibility() == 0) {
                    arrayList6.add(ObjectAnimator.ofFloat(f22Var, (Property<f22, Float>) property, 0.1f));
                    arrayList6.add(ObjectAnimator.ofFloat(f22Var, (Property<f22, Float>) property2, 0.1f));
                    arrayList6.add(ObjectAnimator.ofFloat(f22Var, (Property<f22, Float>) property3, 0.0f));
                } else {
                    arrayList6.add(ObjectAnimator.ofFloat(getSendButtonInternal(), (Property<View, Float>) property, 0.1f));
                    arrayList6.add(ObjectAnimator.ofFloat(getSendButtonInternal(), (Property<View, Float>) property2, 0.1f));
                    arrayList6.add(ObjectAnimator.ofFloat(getSendButtonInternal(), (Property<View, Float>) property3, 0.0f));
                }
                this.j3.playTogether(arrayList6);
                this.j3.setDuration(250L);
                this.j3.addListener(new pz1(this, (byte) 8));
                this.j3.start();
            }
        } else if (f22Var.getVisibility() != 0) {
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
                if (r7cVar != null) {
                    this.k3 = new AnimatorSet();
                    ArrayList arrayList7 = new ArrayList();
                    arrayList7.add(ObjectAnimator.ofFloat(r7cVar, qz1Var, 0.0f));
                    arrayList7.add(ObjectAnimator.ofFloat(r7cVar, (Property<r7c, Float>) property, 0.5f));
                    this.D2 = false;
                    y12 y12Var8 = this.R3;
                    boolean z14 = y12Var8 != null && y12Var8.Z();
                    if (z14) {
                        i0();
                    }
                    z22 z22Var6 = this.e9;
                    if (z22Var6 != null) {
                        z22Var6.e(0, false, true);
                    }
                    if (vz1Var4 != null) {
                        this.n2 = 0.0f;
                        arrayList7.add(ObjectAnimator.ofFloat(vz1Var4, (Property<vz1, Float>) property3, 0.0f));
                        arrayList7.add(ObjectAnimator.ofFloat(vz1Var4, (Property<vz1, Float>) property, 0.5f));
                        arrayList7.add(ObjectAnimator.ofFloat(vz1Var4, (Property<vz1, Float>) property2, 0.5f));
                    }
                    d02 d02Var7 = this.B2;
                    if (d02Var7 != null) {
                        d02Var7.setScaleY(1.0f);
                        d02 d02Var8 = this.B2;
                        if (z14) {
                            d02Var8.setVisibility(0);
                            this.B2.setTag(1);
                            this.B2.setPivotX(cn.M(44.0f));
                            arrayList7.add(p(0.0f));
                            arrayList7.add(ObjectAnimator.ofFloat(this.B2, (Property<d02, Float>) property3, 1.0f));
                            arrayList7.add(ObjectAnimator.ofFloat(this.B2, (Property<d02, Float>) property, 1.0f));
                        } else {
                            d02Var8.setTranslationX(0.0f);
                            this.B2.setAlpha(1.0f);
                            this.B2.setScaleX(1.0f);
                        }
                    }
                    this.k3.playTogether(arrayList7);
                    this.k3.setDuration(100L);
                    this.k3.addListener(new pz1(this, (byte) 5));
                    this.k3.start();
                    G2(0);
                    if (this.R3 != null && getVisibility() == 0) {
                        this.R3.M();
                    }
                    b3 = 5;
                }
                this.n3 = b3;
                this.j3 = new AnimatorSet();
                ArrayList arrayList8 = new ArrayList();
                if (aVar2.getVisibility() == 0) {
                    r152 = 0;
                    arrayList8.add(ObjectAnimator.ofFloat(a02Var, (Property<a02, Float>) property, 0.1f));
                    arrayList8.add(ObjectAnimator.ofFloat(a02Var, (Property<a02, Float>) property2, 0.1f));
                    arrayList8.add(ObjectAnimator.ofFloat(a02Var, (Property<a02, Float>) property3, 0.0f));
                } else {
                    r152 = 0;
                }
                vz1 vz1Var15 = this.W0;
                if (vz1Var15 != null && vz1Var15.getVisibility() == 0) {
                    vz1 vz1Var16 = this.W0;
                    float[] fArr28 = new float[1];
                    fArr28[r152] = 0.1f;
                    arrayList8.add(ObjectAnimator.ofFloat(vz1Var16, (Property<vz1, Float>) property, fArr28));
                    vz1 vz1Var17 = this.W0;
                    float[] fArr29 = new float[1];
                    fArr29[r152] = 0.1f;
                    arrayList8.add(ObjectAnimator.ofFloat(vz1Var17, (Property<vz1, Float>) property2, fArr29));
                    vz1 vz1Var18 = this.W0;
                    float[] fArr30 = new float[1];
                    fArr30[r152] = 0.0f;
                    arrayList8.add(ObjectAnimator.ofFloat(vz1Var18, (Property<vz1, Float>) property3, fArr30));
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
                arrayList8.add(ObjectAnimator.ofFloat(f22Var, (Property<f22, Float>) property, fArr34));
                float[] fArr35 = new float[1];
                fArr35[r152] = 1.0f;
                arrayList8.add(ObjectAnimator.ofFloat(f22Var, (Property<f22, Float>) property2, fArr35));
                float[] fArr36 = new float[1];
                fArr36[r152] = 1.0f;
                arrayList8.add(ObjectAnimator.ofFloat(f22Var, (Property<f22, Float>) property3, fArr36));
                setSlowModeButtonVisible(true);
                this.j3.playTogether(arrayList8);
                this.j3.setDuration(220L);
                this.j3.setInterpolator(k93.h);
                this.j3.addListener(new pz1(this, (byte) 6));
                this.j3.start();
            } else {
                f22Var.setScaleX(1.0f);
                f22Var.setScaleY(1.0f);
                f22Var.setAlpha(1.0f);
                setSlowModeButtonVisible(true);
                a02Var.setScaleX(0.1f);
                a02Var.setScaleY(0.1f);
                a02Var.setAlpha(0.0f);
                aVar2.setVisibility(8);
                getSendButtonInternal().setScaleX(0.1f);
                getSendButtonInternal().setScaleY(0.1f);
                getSendButtonInternal().setAlpha(0.0f);
                getSendButtonInternal().setVisibility(8);
                imageView4.setScaleX(0.1f);
                imageView4.setScaleY(0.1f);
                imageView4.setAlpha(0.0f);
                imageView4.setVisibility(8);
                vz1 vz1Var19 = this.W0;
                if (vz1Var19 == null || vz1Var19.getVisibility() != 0) {
                    i3 = 8;
                } else {
                    this.W0.setScaleX(0.1f);
                    this.W0.setScaleY(0.1f);
                    this.W0.setAlpha(0.0f);
                    i3 = 8;
                    this.W0.setVisibility(8);
                }
                if (r7cVar != null) {
                    r7cVar.setVisibility(i3);
                    if (this.R3 != null && getVisibility() == 0) {
                        this.R3.M();
                    }
                    z4 = false;
                    G2(0);
                    z22 z22Var7 = this.e9;
                    if (z22Var7 != null) {
                        z22Var7.e(0, false, false);
                    }
                    if (vz1Var4 != null) {
                        this.n2 = 0.0f;
                        vz1Var4.setAlpha(0.0f);
                        vz1Var4.setScaleX(0.5f);
                        vz1Var4.setScaleY(0.5f);
                    }
                } else {
                    z4 = false;
                }
                this.D2 = z4;
                y12 y12Var9 = this.R3;
                boolean z15 = y12Var9 != null && y12Var9.Z();
                if (z15) {
                    i0();
                }
                d02 d02Var9 = this.B2;
                if (d02Var9 != null) {
                    if (z15) {
                        d02Var9.setVisibility(0);
                        this.B2.setTag(1);
                    }
                    this.B2.setTranslationX(0.0f);
                    this.B2.setAlpha(1.0f);
                    this.B2.setScaleX(1.0f);
                    this.B2.setScaleY(1.0f);
                }
            }
        }
        c02Var = c02Var2;
        z3 = false;
        if (this.n6) {
        }
    }

    public final boolean R0(boolean z, boolean z2, boolean z3) {
        TLRPC.TL_replyKeyboardMarkup tL_replyKeyboardMarkup;
        if (Z0()) {
            if (this.X2 == 1 && (tL_replyKeyboardMarkup = this.f3) != null && z && this.e3 != null) {
                if (!tL_replyKeyboardMarkup.is_persistent) {
                    cq7.w1(this.U).d4.edit().putInt("closed_botkeyboard_" + getTopicKeyString(), this.e3.i1()).apply();
                }
            }
            if ((z && this.J2 != 0) || z2) {
                f2(0, true);
                o12 o12Var = this.Y0;
                if (o12Var != null) {
                    o12Var.r(true);
                }
                u02 u02Var = this.I0;
                if (u02Var != null) {
                    u02Var.requestFocus();
                }
                g2(false, true, false, true);
                if (this.q4) {
                    R(true);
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
                u02 u02Var2 = this.I0;
                if (u02Var2 != null) {
                    u02Var2.requestFocus();
                }
            }
            return true;
        }
        return false;
    }

    public final void R1(qh7 qh7Var, String str, boolean z, boolean z2) {
        u02 u02Var;
        cpa b;
        String str2;
        if (str == null || getVisibility() != 0 || (u02Var = this.I0) == null) {
            return;
        }
        r16 = null;
        TLRPC.User user = null;
        if (!z) {
            if (this.K0 > 0 && !d()) {
                y12 y12Var = this.R3;
                if (y12Var != null) {
                    f22 f22Var = this.J0;
                    y12Var.M0(f22Var, ((q4b) f22Var.c).getText(), true);
                    return;
                }
                return;
            }
            TLRPC.User b2 = (qh7Var == null || !im3.y(this.I3)) ? null : cq7.w1(this.V.a).b2(Long.valueOf(qh7Var.k.from_id.user_id));
            if ((this.g3 != 1 || z2) && b2 != null && b2.bot && !str.contains("@")) {
                Locale locale = Locale.US;
                b = cpa.b(jz6.n(str, "@", lvc.p(b2)), this.I3, this.L3, getThreadMessage(), null, false, null, null, null, true, 0, 0, null, false);
            } else {
                b = cpa.b(str, this.I3, this.L3, getThreadMessage(), null, false, null, null, null, true, 0, 0, null, false);
            }
            wx1 wx1Var = this.H3;
            b.K = wx1Var != null ? wx1Var.e7() : null;
            b.Q = this.G8;
            this.G8 = 0L;
            this.N0.setEffect(0L);
            v(b);
            epa.B(this.U).q0(b);
            return;
        }
        String obj = u02Var.getText().toString();
        if (qh7Var != null && im3.y(this.I3)) {
            user = cq7.w1(this.V.a).b2(Long.valueOf(qh7Var.k.from_id.user_id));
        }
        TLRPC.User user2 = user;
        if ((this.g3 != 1 || z2) && user2 != null && user2.bot && !str.contains("@")) {
            Locale locale2 = Locale.US;
            str2 = jz6.n(str, "@", lvc.p(user2)) + " " + obj.replaceFirst("^/[a-zA-Z@\\d_]{1,255}(\\s|$)", "");
        } else {
            StringBuilder l = y50.l(str, " ");
            l.append(obj.replaceFirst("^/[a-zA-Z@\\d_]{1,255}(\\s|$)", ""));
            str2 = l.toString();
        }
        this.J3 = true;
        this.I0.setText(str2);
        u02 u02Var2 = this.I0;
        u02Var2.setSelection(u02Var2.getText().length());
        this.J3 = false;
        y12 y12Var2 = this.R3;
        if (y12Var2 != null) {
            y12Var2.C0(this.I0.getText(), true, false);
        }
        if (this.r3 || this.X2 != -1) {
            return;
        }
        u1();
    }

    public final void R2() {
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
            boolean y = y();
            int i = this.U;
            if (y) {
                int[] iArr = cq7.w1(i).Z3;
                b = (iArr == null || iArr.length <= 2) ? 400 : iArr[2];
            } else {
                b = ls5.b(i, (int) starsPrice, 1);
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
                        this.f0.setTextColor(M0(i2 < 0 ? d7c.j7 : d7c.s6));
                        return;
                    }
                }
                NumberTextView numberTextView2 = this.f0;
                if (numberTextView2 != null) {
                    numberTextView2.animate().alpha(0.0f).scaleX(0.5f).scaleY(0.5f).setDuration(100L).setListener(new pz1(this, (byte) 3));
                }
            }
        }
    }

    public final void S() {
        if (this.Y0 != null) {
            Point point = cn.q;
            int i = point.x > point.y ? this.q3 : this.p3;
            int M = ((((this.g2 - cn.m) - cn.n) - cn.M(6.0f)) - org.telegram.ui.ActionBar.a.getCurrentActionBarHeight()) - getHeight();
            if (this.J2 == 2) {
                M = Math.min(M, cn.M(175.0f) + i);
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
                q02 q02Var = this.l4;
                if (i2 > M) {
                    gz1 gz1Var = new gz1(this, b2);
                    this.Y0.setLayerType(2, null);
                    if (this.w) {
                        this.x = gz1Var;
                    } else {
                        AnimatorSet animatorSet2 = new AnimatorSet();
                        npd npdVar = this.d9;
                        int i3 = this.v4 - i;
                        if (npdVar != null) {
                            animatorSet2.playTogether(ValueAnimator.ofInt(-i3), ValueAnimator.ofInt(-(this.v4 - i)));
                        } else {
                            animatorSet2.playTogether(ObjectAnimator.ofInt(this, q02Var, -i3), ObjectAnimator.ofInt(this.Y0, q02Var, -(this.v4 - i)));
                            ((ObjectAnimator) animatorSet2.getChildAnimations().get(0)).addUpdateListener(new oy1(this, (byte) 9));
                        }
                        animatorSet2.setDuration(300L);
                        animatorSet2.setInterpolator(k93.f);
                        animatorSet2.addListener(new v5((Object) this, (Object) gz1Var, (byte) 12));
                        this.t4 = animatorSet2;
                        animatorSet2.start();
                    }
                } else {
                    if (this.d9 == null) {
                        this.Y0.getLayoutParams().height = this.v4;
                    }
                    this.e2.requestLayout();
                    u02 u02Var = this.I0;
                    if (u02Var != null) {
                        int selectionStart = u02Var.getSelectionStart();
                        int selectionEnd = this.I0.getSelectionEnd();
                        u02 u02Var2 = this.I0;
                        u02Var2.setText(u02Var2.getText());
                        this.I0.setSelection(selectionStart, selectionEnd);
                    }
                    AnimatorSet animatorSet3 = new AnimatorSet();
                    npd npdVar2 = this.d9;
                    int i4 = this.v4 - i;
                    if (npdVar2 != null) {
                        animatorSet3.playTogether(ValueAnimator.ofInt(-i4), ValueAnimator.ofInt(-(this.v4 - i)));
                    } else {
                        animatorSet3.playTogether(ObjectAnimator.ofInt(this, q02Var, -i4), ObjectAnimator.ofInt(this.Y0, q02Var, -(this.v4 - i)));
                        ((ObjectAnimator) animatorSet3.getChildAnimations().get(0)).addUpdateListener(new oy1(this, (byte) 10));
                    }
                    animatorSet3.setDuration(300L);
                    animatorSet3.setInterpolator(k93.f);
                    animatorSet3.addListener(new pz1(this, b));
                    this.t4 = animatorSet3;
                    this.Y0.setLayerType(2, null);
                    animatorSet3.start();
                }
                npd npdVar3 = this.d9;
                if (npdVar3 != null) {
                    ((qpd) npdVar3).h(M);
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
        u02 u02Var;
        ArrayList arrayList2;
        AnimatorSet animatorSet;
        AnimatorSet animatorSet2;
        cs0 cs0Var;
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
            f02 f02Var = this.j1;
            if (f02Var != null) {
                f02Var.a(true);
            }
            a02 a02Var = this.f1;
            if (a02Var != null) {
                a02Var.setVisibility(0);
            }
            qz1 qz1Var = this.U4;
            qz1 qz1Var2 = this.Q4;
            qz1 qz1Var3 = this.S4;
            Property property = View.SCALE_Y;
            Property property2 = View.SCALE_X;
            tz1 tz1Var = this.U0;
            Property property3 = View.ALPHA;
            vz1 vz1Var = this.j2;
            if (z) {
                if (vz1Var != null) {
                    this.n2 = 0.0f;
                    vz1Var.setAlpha(0.0f);
                    vz1Var.setScaleX(0.0f);
                    vz1Var.setScaleY(0.0f);
                }
                this.n = 0.0f;
                this.h = 0.0f;
                E2();
                this.m3 = new AnimatorSet();
                ArrayList arrayList3 = new ArrayList();
                arrayList3.add(ObjectAnimator.ofFloat(tz1Var, qz1Var3, this.E0 ? 0.5f : 1.0f));
                arrayList3.add(ObjectAnimator.ofFloat(tz1Var, qz1Var2, 1.0f));
                arrayList3.add(ObjectAnimator.ofFloat(this.k1, (Property<yi9, Float>) property3, 0.0f));
                arrayList3.add(ObjectAnimator.ofFloat(this.k1, (Property<yi9, Float>) property2, 0.0f));
                arrayList3.add(ObjectAnimator.ofFloat(this.k1, (Property<yi9, Float>) property, 0.0f));
                arrayList3.add(ObjectAnimator.ofFloat(this.i1, (Property<rz1, Float>) property3, 0.0f));
                if (vz1Var != null) {
                    ViewPropertyAnimator viewPropertyAnimator = this.i2;
                    if (viewPropertyAnimator != null) {
                        viewPropertyAnimator.cancel();
                        this.i2 = null;
                    }
                    this.n2 = 1.0f;
                    arrayList3.add(ObjectAnimator.ofFloat(vz1Var, (Property<vz1, Float>) property3, 1.0f));
                    arrayList3.add(ObjectAnimator.ofFloat(vz1Var, (Property<vz1, Float>) property2, 1.0f));
                    arrayList3.add(ObjectAnimator.ofFloat(vz1Var, (Property<vz1, Float>) property, 1.0f));
                }
                arrayList3.add(ObjectAnimator.ofFloat(this.I0, (Property<u02, Float>) property3, 1.0f));
                arrayList3.add(ObjectAnimator.ofFloat(this.I0, qz1Var, 0.0f));
                l lVar = this.G2;
                if (lVar != null) {
                    arrayList3.add(ObjectAnimator.ofFloat(lVar, (Property<l, Float>) property3, 0.0f));
                    this.G2.h();
                }
                this.m3.playTogether(arrayList3);
                cs0 cs0Var2 = this.p0;
                if (cs0Var2 != null) {
                    cs0Var2.setAlpha(0.0f);
                    this.p0.setScaleY(0.0f);
                    this.p0.setScaleX(0.0f);
                    this.m3.playTogether(ObjectAnimator.ofFloat(this.p0, (Property<cs0, Float>) property3, 1.0f), ObjectAnimator.ofFloat(this.p0, (Property<cs0, Float>) property2, 1.0f), ObjectAnimator.ofFloat(this.p0, (Property<cs0, Float>) property, 1.0f));
                }
                this.m3.setDuration(150L);
                this.m3.addListener(new pz1(this, (byte) 4));
            } else {
                boolean z2 = this.C5;
                yi9 yi9Var = this.k1;
                if (yi9Var != null && !z2) {
                    yi9Var.d();
                }
                AnimatorSet animatorSet4 = new AnimatorSet();
                ArrayList arrayList4 = new ArrayList();
                boolean z3 = this.g1;
                long j = 600;
                Property property4 = View.TRANSLATION_X;
                if (z3) {
                    arrayList4.add(ObjectAnimator.ofFloat(this.j1, (Property<f02, Float>) property3, 0.0f));
                    arrayList4.add(ObjectAnimator.ofFloat(this.j1, (Property<f02, Float>) property4, -cn.M(20.0f)));
                    arrayList4.add(ObjectAnimator.ofFloat(this.I0, qz1Var, 0.0f));
                    l lVar2 = this.G2;
                    if (lVar2 != null) {
                        arrayList4.add(ObjectAnimator.ofFloat(lVar2, (Property<l, Float>) property3, 0.0f));
                        this.G2.h();
                    }
                    animatorSet4.playTogether(arrayList4);
                    float f = this.s;
                    u02 u02Var2 = this.I0;
                    if (f == 1.0f) {
                        animatorSet4.playTogether(ObjectAnimator.ofFloat(u02Var2, (Property<u02, Float>) property3, 1.0f));
                    } else {
                        ObjectAnimator ofFloat = ObjectAnimator.ofFloat(u02Var2, (Property<u02, Float>) property3, 1.0f);
                        ofFloat.setStartDelay(750L);
                        ofFloat.setDuration(200L);
                        animatorSet4.playTogether(ofFloat);
                    }
                } else {
                    u02 u02Var3 = this.I0;
                    if (u02Var3 == null || this.s != 1.0f || z2) {
                        this.K = 0.0f;
                        I2();
                        if (z2 && (u02Var = this.I0) != null) {
                            u02Var.setAlpha(0.0f);
                        }
                        ObjectAnimator ofFloat2 = ObjectAnimator.ofFloat(this.I0, (Property<u02, Float>) property3, 1.0f);
                        arrayList = arrayList4;
                        ofFloat2.setStartDelay(z2 ? 600L : 750L);
                        ofFloat2.setDuration(z2 ? 360L : 200L);
                        if (z2) {
                            ofFloat2.setInterpolator(k93.g);
                        }
                        i = 1;
                        animatorSet4.playTogether(ofFloat2);
                    } else {
                        u02Var3.setAlpha(1.0f);
                        this.K = 0.0f;
                        I2();
                        arrayList = arrayList4;
                        i = 1;
                    }
                    if (z2) {
                        arrayList2 = arrayList;
                    } else {
                        pm9 pm9Var = this.l1;
                        float[] fArr = new float[i];
                        fArr[0] = 0.0f;
                        ObjectAnimator ofFloat3 = ObjectAnimator.ofFloat(pm9Var, (Property<pm9, Float>) property3, fArr);
                        arrayList2 = arrayList;
                        arrayList2.add(ofFloat3);
                        pm9 pm9Var2 = this.l1;
                        float[] fArr2 = new float[i];
                        fArr2[0] = -cn.M(20.0f);
                        arrayList2.add(ObjectAnimator.ofFloat(pm9Var2, (Property<pm9, Float>) property4, fArr2));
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
                    if (vz1Var != null) {
                        ViewPropertyAnimator viewPropertyAnimator2 = this.i2;
                        if (viewPropertyAnimator2 != null) {
                            viewPropertyAnimator2.cancel();
                            this.i2 = null;
                        }
                        this.n2 = 0.0f;
                        vz1Var.setAlpha(0.0f);
                    }
                    z2();
                    cn.h3(new ky1(this, (byte) 8), 260L);
                } else if (vz1Var != null) {
                    ViewPropertyAnimator viewPropertyAnimator3 = this.i2;
                    if (viewPropertyAnimator3 != null) {
                        viewPropertyAnimator3.cancel();
                        this.i2 = null;
                    }
                    this.n2 = 0.0f;
                    vz1Var.setAlpha(0.0f);
                    vz1Var.setScaleX(0.0f);
                    vz1Var.setScaleY(0.0f);
                    animatorSet = new AnimatorSet();
                    this.n2 = 1.0f;
                    animatorSet.playTogether(ObjectAnimator.ofFloat(vz1Var, (Property<vz1, Float>) property3, 1.0f), ObjectAnimator.ofFloat(vz1Var, (Property<vz1, Float>) property2, 1.0f), ObjectAnimator.ofFloat(vz1Var, (Property<vz1, Float>) property, 1.0f));
                    animatorSet.setDuration(150L);
                    this.n = 0.0f;
                    this.h = !z2 ? 0.6f : 0.0f;
                    E2();
                    AnimatorSet animatorSet5 = new AnimatorSet();
                    float f2 = z2 ? 0.6f : 0.0f;
                    animatorSet2 = animatorSet;
                    animatorSet5.playTogether(ObjectAnimator.ofFloat(this.k1, (Property<yi9, Float>) property3, 0.0f), ObjectAnimator.ofFloat(this.k1, (Property<yi9, Float>) property2, f2), ObjectAnimator.ofFloat(this.k1, (Property<yi9, Float>) property, f2), ObjectAnimator.ofFloat(tz1Var, qz1Var3, !this.E0 ? 0.5f : 1.0f), ObjectAnimator.ofFloat(tz1Var, qz1Var2, 1.0f));
                    cs0Var = this.p0;
                    if (cs0Var != null) {
                        cs0Var.setAlpha(0.0f);
                        this.p0.setScaleY(0.0f);
                        this.p0.setScaleX(0.0f);
                        animatorSet5.playTogether(ObjectAnimator.ofFloat(this.p0, (Property<cs0, Float>) property3, 1.0f), ObjectAnimator.ofFloat(this.p0, (Property<cs0, Float>) property2, 1.0f), ObjectAnimator.ofFloat(this.p0, (Property<cs0, Float>) property, 1.0f));
                    }
                    animatorSet5.setDuration(!z2 ? 260L : 150L);
                    if (z2) {
                        animatorSet5.setInterpolator(k93.g);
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
                animatorSet52.playTogether(ObjectAnimator.ofFloat(this.k1, (Property<yi9, Float>) property3, 0.0f), ObjectAnimator.ofFloat(this.k1, (Property<yi9, Float>) property2, f2), ObjectAnimator.ofFloat(this.k1, (Property<yi9, Float>) property, f2), ObjectAnimator.ofFloat(tz1Var, qz1Var3, !this.E0 ? 0.5f : 1.0f), ObjectAnimator.ofFloat(tz1Var, qz1Var2, 1.0f));
                cs0Var = this.p0;
                if (cs0Var != null) {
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
        cn.g3(new gz1(this, (byte) 4));
        if (this.U != i) {
            this.C4.e();
            v28 f = v28.f(this.U);
            int i2 = v28.n2;
            f.n(this, i2);
            v28 f2 = v28.f(this.U);
            int i3 = v28.q2;
            f2.n(this, i3);
            v28 f3 = v28.f(this.U);
            int i4 = v28.r2;
            f3.n(this, i4);
            v28 f4 = v28.f(this.U);
            int i5 = v28.o2;
            f4.n(this, i5);
            v28 f5 = v28.f(this.U);
            int i6 = v28.d6;
            f5.n(this, i6);
            v28 f6 = v28.f(this.U);
            int i7 = v28.g4;
            f6.n(this, i7);
            v28 f7 = v28.f(this.U);
            int i8 = v28.p2;
            f7.n(this, i8);
            v28 f8 = v28.f(this.U);
            int i9 = v28.m2;
            f8.n(this, i9);
            v28 f9 = v28.f(this.U);
            int i10 = v28.s;
            f9.n(this, i10);
            v28 f10 = v28.f(this.U);
            int i11 = v28.t2;
            f10.n(this, i11);
            v28 f11 = v28.f(this.U);
            int i12 = v28.v2;
            f11.n(this, i12);
            v28 f12 = v28.f(this.U);
            int i13 = v28.g2;
            f12.n(this, i13);
            v28 f13 = v28.f(this.U);
            int i14 = v28.B0;
            f13.n(this, i14);
            v28 f14 = v28.f(this.U);
            int i15 = v28.K;
            f14.n(this, i15);
            v28 f15 = v28.f(this.U);
            int i16 = v28.p1;
            f15.n(this, i16);
            v28 f16 = v28.f(this.U);
            int i17 = v28.u2;
            f16.n(this, i17);
            v28 f17 = v28.f(this.U);
            int i18 = v28.U2;
            f17.n(this, i18);
            v28 f18 = v28.f(this.U);
            int i19 = v28.b3;
            f18.n(this, i19);
            v28 f19 = v28.f(this.U);
            int i20 = v28.o5;
            f19.n(this, i20);
            v28 f20 = v28.f(this.U);
            int i21 = v28.W3;
            f20.n(this, i21);
            this.U = i;
            this.V = k5.a(i);
            v28.f(this.U).b(this, i2);
            v28.f(this.U).b(this, i3);
            v28.f(this.U).b(this, i4);
            v28.f(this.U).b(this, i5);
            v28.f(this.U).b(this, i6);
            v28.f(this.U).b(this, i7);
            v28.f(this.U).b(this, i8);
            v28.f(this.U).b(this, i9);
            v28.f(this.U).b(this, i10);
            v28.f(this.U).b(this, i11);
            v28.f(this.U).b(this, i12);
            v28.f(this.U).b(this, i13);
            v28.f(this.U).b(this, i14);
            v28.f(this.U).b(this, i15);
            v28.f(this.U).b(this, i16);
            v28.f(this.U).b(this, i17);
            v28.f(this.U).b(this, i18);
            v28.f(this.U).b(this, i19);
            v28.f(this.U).b(this, i20);
            v28.f(this.U).b(this, i21);
        }
        this.D0 = true;
        if (im3.y(this.I3)) {
            this.D0 = fh2.q(cq7.w1(this.V.a).O0(Long.valueOf(-this.I3)));
        }
        N2(false);
        H2(false);
        w2();
        P();
        L();
        F2(false);
        if (this.I0 != null) {
            wx1 wx1Var = this.H3;
            P2(wx1Var != null && wx1Var.getFragmentBeginToShow());
        }
    }

    /* JADX WARN: Code restructure failed: missing block: B:12:0x0056, code lost:
    
        if (((java.lang.Integer) epa.B(r9.U).f.g(r9.I3, 0)).intValue() > 0) goto L15;
     */
    /* JADX WARN: Removed duplicated region for block: B:23:0x00a4 A[ADDED_TO_REGION] */
    /* JADX WARN: Removed duplicated region for block: B:30:0x00df  */
    /* JADX WARN: Removed duplicated region for block: B:33:? A[RETURN, SYNTHETIC] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void S2() {
        int i;
        int currentTime = ConnectionsManager.getInstance(this.U).getCurrentTime();
        cn.r(this.L0);
        this.L0 = null;
        TLRPC.ChatFull chatFull = this.V2;
        if (chatFull != null && chatFull.slowmode_seconds != 0 && chatFull.slowmode_next_send_date <= currentTime) {
            boolean z = ((Integer) epa.B(this.U).h.g(this.I3, 0)).intValue() > 0;
            if (!z) {
            }
            if (!fh2.N(cq7.w1(this.V.a).O0(Long.valueOf(this.V2.id))) && !fh2.i0(this.V2)) {
                i = this.V2.slowmode_seconds;
                this.K0 = z ? ConnectionsManager.DEFAULT_DATACENTER_ID : 2147483646;
                if (this.K0 != 0 || i <= 0) {
                    this.K0 = 0;
                } else {
                    String i0 = cn.i0(Math.max(1, i), false);
                    f22 f22Var = this.J0;
                    ((q4b) f22Var.c).l(i0, false);
                    f22Var.invalidate();
                    y12 y12Var = this.R3;
                    if (y12Var != null) {
                        y12Var.M0(f22Var, ((q4b) f22Var.c).getText(), false);
                    }
                    gz1 gz1Var = new gz1(this, (byte) 2);
                    this.L0 = gz1Var;
                    cn.h3(gz1Var, 100L);
                }
                if (d()) {
                    R(true);
                    return;
                }
                return;
            }
            i = 0;
            if (this.K0 != 0) {
            }
            this.K0 = 0;
            if (d()) {
            }
        }
        int i2 = this.K0;
        if (i2 >= 2147483646) {
            if (this.V2 != null) {
                cq7.w1(this.V.a).j3(0, this.V2.id, true);
            }
            i = 0;
            if (this.K0 != 0) {
            }
            this.K0 = 0;
            if (d()) {
            }
        } else {
            i = i2 - currentTime;
            if (this.K0 != 0) {
            }
            this.K0 = 0;
            if (d()) {
            }
        }
    }

    public final void T() {
        this.k9 = F(true);
        t0();
        float F = F(false);
        if (this.j9 != F) {
            this.j9 = F;
            l1(F);
        }
    }

    public final void T0() {
        G1();
        this.U3 = null;
        this.T3 = null;
        this.V3 = null;
        this.W3 = null;
        f02 f02Var = this.j1;
        if (f02Var != null) {
            f02Var.a(true);
        }
        pm9 pm9Var = this.l1;
        if (pm9Var != null) {
            pm9Var.setAlpha(1.0f);
            this.l1.setTranslationX(0.0f);
        }
        f02 f02Var2 = this.j1;
        if (f02Var2 != null) {
            f02Var2.setAlpha(1.0f);
            this.j1.setTranslationX(0.0f);
        }
        u02 u02Var = this.I0;
        if (u02Var != null) {
            u02Var.setAlpha(1.0f);
            this.K = 0.0f;
            I2();
            this.I0.requestFocus();
        }
        rz1 rz1Var = this.i1;
        if (rz1Var != null) {
            rz1Var.setVisibility(8);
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
    public final void T1(qh7 qh7Var, lh7 lh7Var, boolean z) {
        float f;
        float f2;
        int i;
        rz1 rz1Var;
        CharSequence charSequence;
        CharSequence charSequence2;
        int i2;
        u02 u02Var;
        u02 u02Var2;
        rz1 rz1Var2;
        boolean z2;
        d02 d02Var;
        if (this.T3 == null && this.W3 == null && this.R2 != qh7Var) {
            d0();
            byte b = 1;
            boolean z3 = this.R2 != null;
            this.R2 = qh7Var;
            this.S2 = z;
            rz1 rz1Var3 = this.s2;
            r7c r7cVar = this.h2;
            ImageView imageView = this.T0;
            vz1 vz1Var = this.j2;
            a aVar = this.d1;
            if (qh7Var != null) {
                this.F8 = lh7Var != null ? lh7Var.j : qh7Var.k.invert_media;
                a0(false);
                this.x2.setOnClickListener(new sy1(this, (byte) 21));
                if (this.R2.D5()) {
                    long j = this.o5;
                    if (j > 0) {
                        this.x2.i(1, j, true);
                        this.x2.setLayoutParams(eff.e(44, 44, 85));
                        this.x2.requestLayout();
                        rz1Var = rz1Var3;
                        this.x2.setOnLongClickListener(new r(this, qh7Var, lh7Var, b));
                        this.x2.setVisibility(0);
                        this.x2.setScaleX(0.1f);
                        this.x2.setScaleY(0.1f);
                        this.x2.setAlpha(0.0f);
                        this.x2.animate().alpha(1.0f).scaleX(1.0f).scaleY(1.0f).setDuration(150L).setInterpolator(k93.f).start();
                        k5 k5Var = this.V;
                        if (z) {
                            this.g0 = cq7.w1(k5Var.a).x1();
                            charSequence = this.R2.v;
                        } else {
                            this.g0 = cq7.w1(k5Var.a).J0();
                            charSequence = this.R2.z;
                        }
                        if (charSequence == null) {
                            u02 u02Var3 = this.I0;
                            TextPaint paint = u02Var3 != null ? u02Var3.getPaint() : null;
                            if (paint == null) {
                                paint = new TextPaint();
                                paint.setTextSize(cn.M(18.0f));
                            }
                            charSequence2 = s(this.R2.k.entities, charSequence, paint.getFontMetricsInt());
                        } else {
                            charSequence2 = "";
                        }
                        if (this.N2 == null && !z3) {
                            u02 u02Var4 = this.I0;
                            this.N2 = (u02Var4 != null || u02Var4.length() <= 0) ? null : this.I0.getText();
                            this.O2 = this.Q3;
                        }
                        qh7 qh7Var2 = this.R2;
                        TLRPC.MessageMedia messageMedia = qh7Var2.k.media;
                        this.Q3 = ((messageMedia instanceof TLRPC.TL_messageMediaWebPage) || !messageMedia.manual) && ((i2 = qh7Var2.D) == 0 || i2 == 19);
                        if (this.r3) {
                            bl1 bl1Var = new bl1(this, charSequence2, (byte) 29);
                            this.d0 = bl1Var;
                            cn.h3(bl1Var, 200L);
                        } else {
                            bl1 bl1Var2 = this.d0;
                            if (bl1Var2 != null) {
                                cn.r(bl1Var2);
                                this.d0 = null;
                            }
                            setFieldText(charSequence2);
                        }
                        u02Var = this.I0;
                        if (u02Var != null) {
                            u02Var.requestFocus();
                        }
                        u1();
                        u02Var2 = this.I0;
                        if (u02Var2 != null) {
                            FrameLayout.LayoutParams layoutParams = (FrameLayout.LayoutParams) u02Var2.getLayoutParams();
                            layoutParams.rightMargin = cn.M(4.0f);
                            this.I0.setLayoutParams(layoutParams);
                        }
                        rz1Var2 = this.i1;
                        if (rz1Var2 == null) {
                            FrameLayout.LayoutParams layoutParams2 = (FrameLayout.LayoutParams) rz1Var2.getLayoutParams();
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
                        r7cVar.setVisibility(8);
                        if (vz1Var != null) {
                            this.n2 = 0.0f;
                            vz1Var.setAlpha(0.0f);
                            vz1Var.setScaleX(0.5f);
                            vz1Var.setScaleY(0.5f);
                        }
                        rz1Var.setVisibility(8);
                        d02Var = this.B2;
                        if (d02Var != null) {
                            d02Var.setVisibility(8);
                        }
                    }
                }
                rz1Var = rz1Var3;
                this.x2.i(1, 0L, true);
                this.x2.setLayoutParams(eff.e(44, 44, 85));
                this.x2.requestLayout();
                this.x2.setOnLongClickListener(new r(this, qh7Var, lh7Var, b));
                this.x2.setVisibility(0);
                this.x2.setScaleX(0.1f);
                this.x2.setScaleY(0.1f);
                this.x2.setAlpha(0.0f);
                this.x2.animate().alpha(1.0f).scaleX(1.0f).scaleY(1.0f).setDuration(150L).setInterpolator(k93.f).start();
                k5 k5Var2 = this.V;
                if (z) {
                }
                if (charSequence == null) {
                }
                if (this.N2 == null) {
                    u02 u02Var42 = this.I0;
                    this.N2 = (u02Var42 != null || u02Var42.length() <= 0) ? null : this.I0.getText();
                    this.O2 = this.Q3;
                }
                qh7 qh7Var22 = this.R2;
                TLRPC.MessageMedia messageMedia2 = qh7Var22.k.media;
                this.Q3 = ((messageMedia2 instanceof TLRPC.TL_messageMediaWebPage) || !messageMedia2.manual) && ((i2 = qh7Var22.D) == 0 || i2 == 19);
                if (this.r3) {
                }
                u02Var = this.I0;
                if (u02Var != null) {
                }
                u1();
                u02Var2 = this.I0;
                if (u02Var2 != null) {
                }
                rz1Var2 = this.i1;
                if (rz1Var2 == null) {
                }
                getSendButtonInternal().setVisibility(8);
                setSlowModeButtonVisible(z2);
                imageView.setVisibility(8);
                aVar.setVisibility(8);
                r7cVar.setVisibility(8);
                if (vz1Var != null) {
                }
                rz1Var.setVisibility(8);
                d02Var = this.B2;
                if (d02Var != null) {
                }
            } else {
                bl1 bl1Var3 = this.d0;
                if (bl1Var3 != null) {
                    cn.r(bl1Var3);
                    this.d0 = null;
                }
                c02 c02Var = this.x2;
                if (c02Var != null) {
                    c02Var.setVisibility(8);
                }
                this.g0 = -1;
                this.R3.h();
                rz1Var3.setVisibility(0);
                imageView.setScaleX(0.1f);
                imageView.setScaleY(0.1f);
                imageView.setAlpha(0.0f);
                imageView.setVisibility(8);
                int i3 = this.K0;
                f22 f22Var = this.J0;
                if (i3 <= 0 || d()) {
                    getSendButtonInternal().setScaleX(0.1f);
                    getSendButtonInternal().setScaleY(0.1f);
                    getSendButtonInternal().setAlpha(0.0f);
                    getSendButtonInternal().setVisibility(8);
                    f22Var.setScaleX(0.1f);
                    f22Var.setScaleY(0.1f);
                    f22Var.setAlpha(0.0f);
                    setSlowModeButtonVisible(false);
                    f = 1.0f;
                    r7cVar.setScaleX(1.0f);
                    this.I = 1.0f;
                    z2();
                    r7cVar.setVisibility(0);
                    if (vz1Var != null) {
                        this.n2 = 1.0f;
                        vz1Var.setAlpha(1.0f);
                        vz1Var.setScaleX(1.0f);
                        vz1Var.setScaleY(1.0f);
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
                        f22Var.setScaleX(0.1f);
                        f22Var.setScaleY(0.1f);
                        f2 = 0.0f;
                        f22Var.setAlpha(0.0f);
                        setSlowModeButtonVisible(false);
                        i = 8;
                    } else {
                        f2 = 0.0f;
                        getSendButtonInternal().setScaleX(0.1f);
                        getSendButtonInternal().setScaleY(0.1f);
                        getSendButtonInternal().setAlpha(0.0f);
                        i = 8;
                        getSendButtonInternal().setVisibility(8);
                        f22Var.setScaleX(1.0f);
                        f22Var.setScaleY(1.0f);
                        f22Var.setAlpha(1.0f);
                        setSlowModeButtonVisible(true);
                    }
                    r7cVar.setScaleX(0.01f);
                    this.I = f2;
                    z2();
                    r7cVar.setVisibility(i);
                    if (vz1Var != null) {
                        this.n2 = f2;
                        vz1Var.setAlpha(f2);
                        vz1Var.setScaleX(0.5f);
                        vz1Var.setScaleY(0.5f);
                    }
                    aVar.setScaleX(0.1f);
                    aVar.setScaleY(0.1f);
                    aVar.setAlpha(f2);
                    aVar.setVisibility(i);
                    f = 1.0f;
                }
                i0();
                d02 d02Var2 = this.B2;
                if (d02Var2 != null && d02Var2.getTag() != null) {
                    this.B2.setScaleX(f);
                    this.B2.setScaleY(f);
                    this.B2.setAlpha(f);
                    this.B2.setVisibility(0);
                }
                wx1 wx1Var = this.H3;
                if (wx1Var != null) {
                    wx1Var.L5 = null;
                    wx1Var.c6 = null;
                    uh7 uh7Var = wx1Var.B5;
                    if (uh7Var != null) {
                        uh7Var.e(this.U, null, "", null, null, null);
                    }
                    this.P3 = null;
                    this.Q3 = true;
                    wx1Var.K6();
                }
                d0();
                u02 u02Var5 = this.I0;
                if (u02Var5 != null) {
                    u02Var5.setText(this.N2);
                    u02 u02Var6 = this.I0;
                    u02Var6.setSelection(u02Var6.length());
                }
                this.N2 = null;
                this.Q3 = this.O2;
                if (getVisibility() == 0) {
                    this.R3.z1();
                }
                G2(1);
            }
            F2(true);
            P2(true);
            D2();
            M2();
        }
    }

    public final void T2() {
        c02 c02Var = this.N0;
        if (c02Var == null) {
            return;
        }
        boolean z = this.M1 && this.W1 && !this.x3 && !B1();
        ky1 ky1Var = this.e6;
        cn.r(ky1Var);
        if (z) {
            cn.h3(ky1Var, 250L);
        } else {
            c02Var.setIconDimmed(false);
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
            rz1 rz1Var = this.r2;
            FrameLayout.LayoutParams layoutParams = (FrameLayout.LayoutParams) rz1Var.getLayoutParams();
            int i = z ? this.y2.getLayoutParams().height : 0;
            layoutParams.topMargin = i;
            layoutParams.topMargin = cn.M(9.0f) + i;
            rz1Var.setLayoutParams(layoutParams);
            this.h7 = z;
            setMinimumHeight(cn.M(44.0f) + (z ? this.y2.getLayoutParams().height : 0));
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
        gz1 gz1Var = this.c0;
        if (gz1Var != null) {
            cn.r(gz1Var);
        }
        this.X3 = false;
        this.Y3 = false;
        if (this.Z3) {
            this.g9.a(false, z);
        }
    }

    public final void U1(boolean z, boolean z2) {
        k22 k22Var;
        u02 u02Var;
        rz1 rz1Var;
        tz1 tz1Var = this.U0;
        if (tz1Var != null) {
            if (this.o3 || ((rz1Var = this.i1) != null && rz1Var.getVisibility() == 0)) {
                this.h = 0.0f;
                this.n = 0.0f;
                E2();
                z2 = false;
            }
            k22 k22Var2 = k22.f;
            k22 k22Var3 = k22.e;
            if (!z || this.X2 != 0) {
                o12 o12Var = this.Y0;
                int i = o12Var == null ? cq7.f1().getInt("selected_page", 0) : o12Var.getCurrentPage();
                k22Var = (i == 0 || !((this.B3 || this.C3) && ((u02Var = this.I0) == null || TextUtils.isEmpty(u02Var.getText())))) ? k22Var3 : i == 1 ? k22.c : k22Var2;
            } else if (!this.D0) {
                return;
            } else {
                k22Var = k22.d;
            }
            if (!this.D0 && k22Var == k22Var3) {
                k22Var3 = k22Var2;
            } else if (this.b || k22Var == k22Var3) {
                k22Var3 = k22Var;
            }
            tz1Var.j(k22Var3, z2);
            if (k22Var3 == k22Var2 && this.Y0 == null) {
                i57.e0(this.U).Z0(true, true, false, 0);
                ArrayList arrayList = cq7.w1(this.U).D3;
                int min = Math.min(10, arrayList.size());
                for (int i2 = 0; i2 < min; i2++) {
                    s24.k((CharSequence) arrayList.get(i2));
                }
            }
        }
    }

    public final void U2(boolean z) {
        k93 k93Var;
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
            if (!d3(true)) {
                return;
            }
            this.G7 = true;
            this.M7 = 1.0f;
            n3(true);
            ValueAnimator valueAnimator = this.R7;
            if (valueAnimator != null) {
                valueAnimator.cancel();
            }
            de2 I0 = I0();
            if (I0 != null) {
                I0.setInputBubbleExtraAlpha(0.0f);
            }
            c02 c02Var = this.N0;
            if (c02Var != null) {
                c02Var.invalidate();
            }
        }
        if (this.G7) {
            this.H7 = z;
            if (!z && (lVar = this.G2) != null) {
                lVar.h();
            }
            if (z) {
                k93Var = k93.g;
                f = 1.0f;
            } else {
                k93Var = k93.h;
                f = 0.0f;
            }
            LinearLayout linearLayout = this.d;
            if (linearLayout != null) {
                ViewPropertyAnimator startDelay = linearLayout.animate().alpha(z ? 0.0f : 1.0f).setStartDelay(z ? 0L : 110L);
                c = 1;
                f2 = f;
                startDelay.setDuration(z ? 80L : 180L).setInterpolator(k93Var).start();
            } else {
                c = 1;
                f2 = f;
            }
            SlideTextView slideTextView = this.c2;
            if (slideTextView != null) {
                slideTextView.animate().alpha(z ? 0.0f : 1.0f).setStartDelay(z ? 0L : 110L).setDuration(z ? 80L : 180L).setInterpolator(k93Var).start();
            }
            byte b = 3;
            byte b2 = 2;
            byte b3 = 4;
            if (!z) {
                float f5 = f2;
                this.N7 = j3(this.N7, this.I7, f5, 0.3f, 0.06f, new oy1(this, b2));
                this.S7 = AnimationUtils.currentAnimationTimeMillis();
                this.O7 = j3(this.O7, this.J7, f5, 0.4f, 0.06f, new oy1(this, b));
                ValueAnimator valueAnimator2 = this.P7;
                float f6 = this.K7;
                if (z) {
                    f3 = 0.44f;
                    f4 = 0.22f;
                } else {
                    f3 = 0.38f;
                    f4 = 0.1f;
                }
                this.P7 = j3(valueAnimator2, f6, f5, f3, f4, new oy1(this, b3));
                ValueAnimator j3 = j3(this.Q7, this.L7, f5, 0.46f, 0.2f, new oy1(this, (byte) 5));
                this.Q7 = j3;
                if (z) {
                    return;
                }
                j3.addListener(new pz1(this, (byte) 13));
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
            ofFloat.addUpdateListener(new py1(this, f7, f8, f9, f10, (byte) 0));
            ofFloat.setDuration(360L);
            ofFloat.setInterpolator(z9);
            ofFloat.start();
            this.N7 = ofFloat;
        }
    }

    public final void V() {
        wx1 wx1Var = this.H3;
        if (wx1Var != null) {
            i57.e0(this.U).V1(wx1Var.a(), wx1Var.T5(wx1Var.J5), "", null, null, null, null, 0L, false, true, null);
        }
        setRichDraftPreview(null);
    }

    public final boolean V0() {
        return this.I3 > 0 && qc.c(this.U).f(this.I3);
    }

    public final void V1() {
        AccessibilityManager accessibilityManager = (AccessibilityManager) this.G3.getSystemService("accessibility");
        if (this.I0 == null || accessibilityManager.isTouchExplorationEnabled()) {
            return;
        }
        try {
            this.I0.requestFocus();
        } catch (Exception e) {
            rk4.g(e, true);
        }
    }

    public final void V2() {
        de2 I0 = I0();
        boolean z = cn.B(M0(d7c.X5)) < 0.5f;
        boolean z2 = s9 > 0.0f;
        ho0[] ho0VarArr = {I0 != null ? I0.r : null, this.V7, null};
        for (int i = 0; i < 3; i++) {
            ho0 ho0Var = ho0VarArr[i];
            if (ho0Var != null) {
                zn0 zn0Var = ho0Var.w;
                if (z2 && zn0Var != null && !(zn0Var instanceof i22)) {
                    ho0Var.q(new i22(zn0Var, z));
                } else if (!z2 && (zn0Var instanceof i22)) {
                    ho0Var.q(((i22) zn0Var).a);
                }
                ho0Var.updateColors();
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

    public final void W() {
        cn.x1(this.I0);
    }

    public final boolean W0() {
        yc ycVar = this.j7;
        return ycVar != null && ycVar.getVisibility() == 0;
    }

    public final void W1(CharSequence charSequence, boolean z) {
        u02 u02Var = this.I0;
        if (u02Var != null) {
            this.J3 = true;
            u02Var.setText(charSequence);
            this.I0.g(true);
            u02 u02Var2 = this.I0;
            u02Var2.setSelection(u02Var2.getText().length());
            this.J3 = false;
            y12 y12Var = this.R3;
            if (y12Var != null) {
                y12Var.C0(this.I0.getText(), true, z);
            }
        }
    }

    public final boolean W2() {
        return this.J7 >= 0.999f && this.K7 >= 0.999f;
    }

    public final void X() {
        if (this.p2 != null) {
            return;
        }
        vz1 vz1Var = new vz1(this, getContext(), (byte) 2);
        this.p2 = vz1Var;
        pr9 pr9Var = new pr9(getContext());
        this.M2 = pr9Var;
        vz1Var.setImageDrawable(pr9Var);
        vz1 vz1Var2 = this.p2;
        int i = d7c.Fl;
        PorterDuff.Mode mode = PorterDuff.Mode.MULTIPLY;
        z6c z6cVar = this.N4;
        f8c.s(vz1Var2, i, z6cVar, mode);
        this.M2.a(R.drawable.input_bot2, false);
        this.p2.setScaleType(ImageView.ScaleType.CENTER);
        vz1 vz1Var3 = this.p2;
        int i2 = d7c.c6;
        f8c.R(vz1Var3, d7c.d0(M0(i2), 1, -1), null, f8c.M(i2), z6cVar);
        this.p2.setVisibility(8);
        cn.X3(this.p2, false, 0.1f, true, false);
        if (this.J8 && d7c.h1(z6cVar)) {
            Z1(this.p2, true, this.H8);
        }
        this.h2.addView(this.p2, 0, eff.o(44, 44));
        this.p2.setOnClickListener(new sy1(this, (byte) 18));
    }

    /* JADX WARN: Code restructure failed: missing block: B:14:0x0047, code lost:
    
        if ((r3.getLineRight(0) + r0) >= ((r5.getWidth() - r5.getPaddingLeft()) - r5.getPaddingRight())) goto L18;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final boolean X0() {
        if (!W0()) {
            u02 u02Var = this.I0;
            if (u02Var != null) {
                if (TextUtils.isEmpty(u02Var.getCaption())) {
                    u02 u02Var2 = this.I0;
                    int M = cn.M(44.0f);
                    Layout layout = u02Var2.getLayout();
                    if (layout != null) {
                        if (layout.getLineCount() > 0) {
                            if (layout.getLineCount() <= 1) {
                            }
                        }
                    }
                }
                return true;
            }
            if (uo6.a0) {
                return true;
            }
        }
        return false;
    }

    public final void X1(boolean z, boolean z2) {
        this.z3 = z;
        R(z2);
    }

    public final float X2() {
        return this.v8 ? k93.g.getInterpolation(Math.min(1.0f, (1.0f - this.M7) * 1.6f)) : Math.min(1.0f, (1.0f - this.M7) * 3.0f);
    }

    public final void Y() {
        if (this.p0 == null) {
            cs0 cs0Var = new cs0(getContext());
            this.p0 = cs0Var;
            cs0Var.setOnClickListener(new sy1(this, (byte) 9));
            this.q2.addView(this.p0, eff.d(-2, 32.0f, 83, 8.0f, 6.0f, 8.0f, 6.0f));
            cn.X3(this.p0, false, 1.0f, true, false);
            cs0 cs0Var2 = this.p0;
            if (!cs0Var2.f) {
                cs0Var2.f = true;
                cs0Var2.h = 1.0f;
                cs0Var2.requestLayout();
                cs0Var2.invalidate();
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
            int M2 = cn.M(40.0f);
            qpa qpaVar = this.t0;
            M = M2 + ((qpaVar == null || qpaVar.getVisibility() != 0) ? 0 : cn.M(18.0f));
        }
        this.L = f7 - (M * f4);
        yi9 yi9Var = this.k1;
        if (yi9Var != null) {
            yi9Var.setTranslationX(f7);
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
        rz1 rz1Var = this.s2;
        rz1Var.setTranslationX(f6);
        this.C1 = f3;
        rz1Var.setAlpha((1.0f - this.B1) * f3);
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
            pm9 pm9Var = this.l1;
            if (pm9Var != null) {
                pm9Var.setTranslationX(f8);
                this.l1.invalidate();
            }
        }
        if (this.I0 != null) {
            float V1 = cn.V1(0.88f, 1.0f, f3);
            this.I0.setPivotX(0.0f);
            this.I0.setPivotY(r9.getMeasuredHeight() / 2.0f);
            this.I0.setScaleX(V1);
            this.I0.setScaleY(V1);
            this.I0.setHintRightOffset(cn.Y1(f3, cn.M(60.0f), 0));
        }
    }

    public final void Y2(Canvas canvas, RectF rectF, float f, float f2) {
        int M0 = M0(d7c.Je);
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

    public final void Z() {
        if (this.f0 != null) {
            return;
        }
        NumberTextView numberTextView = new NumberTextView(getContext());
        this.f0 = numberTextView;
        numberTextView.setVisibility(8);
        this.f0.setTextSize(15);
        this.f0.setTextColor(M0(d7c.s6));
        this.f0.setTypeface(cn.o());
        this.f0.setCenterAlign(true);
        addView(this.f0, Math.min(2, getChildCount()), eff.d(44, 20.0f, 85, 3.0f, 0.0f, 0.0f, 44.0f));
    }

    public final boolean Z0() {
        return this.a1 || this.b1;
    }

    public final void Z2(Canvas canvas, float f, float f2) {
        float f3;
        if (this.t8 == null) {
            vi9 vi9Var = new vi9(R.raw.chat_audio_record_delete_outline, cn.M(28.0f), cn.M(28.0f), false, null);
            this.t8 = vi9Var;
            vi9Var.F(true);
            this.t8.setCallback(this);
        }
        this.t8.setColorFilter(new PorterDuffColorFilter(M0(d7c.Pf), PorterDuff.Mode.SRC_IN));
        if (this.v8) {
            long uptimeMillis = SystemClock.uptimeMillis() - this.u8;
            f3 = (uptimeMillis < 130 ? k93.g.getInterpolation(uptimeMillis / 130.0f) * 8.0f : uptimeMillis < 1000 ? jz6.c(uptimeMillis - 130, 22.0f, 870.0f, 8.0f) : Math.min(52.0f, (((uptimeMillis - 1000) * 22.0f) / 250.0f) + 30.0f)) / 52.0f;
        } else {
            f3 = 0.0f;
        }
        this.t8.P(false, f3);
        float M = cn.M(28.0f) * f2;
        vi9 vi9Var2 = this.t8;
        RectF rectF = this.Y7;
        float f4 = M / 2.0f;
        vi9Var2.setBounds((int) (rectF.centerX() - f4), (int) (rectF.centerY() - f4), (int) (rectF.centerX() + f4), (int) (rectF.centerY() + f4));
        this.t8.setAlpha((int) (f * 255.0f));
        this.t8.draw(canvas);
        if (f3 <= 0.0f || f3 >= 1.0f) {
            return;
        }
        invalidate();
    }

    @Override // ayb
    public final boolean a() {
        st3 st3Var = this.m1;
        return st3Var != null && st3Var.s();
    }

    public final void a0(boolean z) {
        if (this.x2 != null) {
            return;
        }
        c02 c02Var = new c02(this, getContext(), this.N4);
        this.x2 = c02Var;
        c02Var.setContentDescription(uo6.M0(2131751197, null));
        if (z) {
            slf.a(this.x2);
        }
        this.r2.addView(this.x2, eff.e(44, 44, 85));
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
            cn.F2(this.A2);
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
        R(false);
    }

    public final void a3(float f, long j, long j2) {
        ValueAnimator valueAnimator = this.i8;
        if (valueAnimator != null) {
            valueAnimator.cancel();
        }
        ValueAnimator ofFloat = ValueAnimator.ofFloat(this.h8, f);
        this.i8 = ofFloat;
        ofFloat.addUpdateListener(new oy1(this, (byte) 1));
        this.i8.setStartDelay(j);
        this.i8.setDuration(j2);
        this.i8.setInterpolator(k93.h);
        this.i8.start();
    }

    @Override // w6c
    public final void addColorKeys(HashSet hashSet) {
        hashSet.add(Integer.valueOf(d7c.De));
        hashSet.add(Integer.valueOf(d7c.Pf));
        hashSet.add(Integer.valueOf(d7c.j7));
        hashSet.add(Integer.valueOf(d7c.s6));
        hashSet.add(Integer.valueOf(d7c.Nf));
        hashSet.add(Integer.valueOf(d7c.Mf));
        hashSet.add(Integer.valueOf(d7c.Je));
    }

    @Override // gnb
    public final boolean b() {
        wx1 wx1Var = this.H3;
        return wx1Var != null && wx1Var.S4();
    }

    public final void b0() {
        o12 o12Var = this.Y0;
        if (o12Var != null && o12Var.g1 != yuc.w0) {
            this.f2.removeView(o12Var);
            o12Var = null;
            this.Y0 = null;
        }
        if (o12Var != null) {
            return;
        }
        o12 o12Var2 = new o12(this, this.H3, this.A3, getContext(), this.V2, this.e2, this.l6, this.N4, this.X0, this.d9 != null);
        this.Y0 = o12Var2;
        o12Var2.z0 = true;
        if (!this.l6) {
            o12Var2.updateColors();
        }
        this.Y0.H(true, this.B3, this.C3, true);
        this.Y0.setVisibility(8);
        this.Y0.setShowing(false);
        if (this.d9 != null) {
            o12 o12Var3 = this.Y0;
            o12Var3.A0 = false;
            o12Var3.setShouldDrawBackground(false);
            this.Y0.Z0 = true;
        }
        this.Y0.setDelegate(new s12(this));
        this.Y0.setDragListener(new pxc(this));
        o12 o12Var4 = this.Y0;
        if (o12Var4 != null) {
            o12Var4.J(-this.I3, !this.D0, !this.b);
        }
        z();
        L();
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
                ofFloat.addUpdateListener(new oy1(this, (byte) 7));
                this.S1.setDuration(200L);
                this.S1.setInterpolator(k93.g);
                this.S1.start();
                return;
            }
        }
        this.R1 = 0.0f;
        de2 I0 = I0();
        if (I0 != null) {
            I0.setInputBubbleExtraAlpha(1.0f);
        }
        rz1 rz1Var = this.i1;
        if (rz1Var != null) {
            rz1Var.invalidate();
        }
    }

    public final void b3() {
        tz1 tz1Var = this.U0;
        if (tz1Var != null && tz1Var.getAlpha() != 1.0f) {
            tz1Var.setAlpha(1.0f);
        }
        n3(false);
        if (s9 != 0.0f) {
            s9 = 0.0f;
            V2();
        }
        this.G7 = false;
        this.H7 = false;
        this.L7 = 0.0f;
        this.K7 = 0.0f;
        this.J7 = 0.0f;
        this.I7 = 0.0f;
        this.h8 = 0.0f;
        g3();
        this.v8 = false;
        yi9 yi9Var = this.k1;
        if (yi9Var != null) {
            yi9Var.setAlpha(1.0f);
        }
        ValueAnimator valueAnimator = this.i8;
        if (valueAnimator != null) {
            valueAnimator.cancel();
        }
        this.M7 = 1.0f;
        de2 I0 = I0();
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
        c02 c02Var = this.N0;
        if (c02Var != null) {
            c02Var.invalidate();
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
        post(new ky1(this, (byte) 9));
    }

    @Override // ayb
    public final void c(TextWatcher textWatcher) {
        u02 u02Var = this.I0;
        if (u02Var != null) {
            u02Var.addTextChangedListener(textWatcher);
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
        vz1 vz1Var = new vz1(this, getContext(), (byte) 3);
        this.W0 = vz1Var;
        vz1Var.setScaleType(ImageView.ScaleType.CENTER);
        vz1 vz1Var2 = this.W0;
        AnimatedArrowDrawable animatedArrowDrawable = new AnimatedArrowDrawable(M0(d7c.Fl), false);
        this.x4 = animatedArrowDrawable;
        vz1Var2.setImageDrawable(animatedArrowDrawable);
        this.W0.setVisibility(8);
        this.W0.setScaleX(0.1f);
        this.W0.setScaleY(0.1f);
        this.W0.setAlpha(0.0f);
        vz1 vz1Var3 = this.W0;
        int i = d7c.c6;
        f8c.R(vz1Var3, d7c.d0(M0(i), 1, -1), null, f8c.M(i), this.N4);
        this.s2.addView(this.W0, eff.e(44, 44, 85));
        this.W0.setOnClickListener(new sy1(this, (byte) 7));
        this.W0.setContentDescription(uo6.M0(2131754879, "AccDescrExpandPanel"));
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

    public final void c3() {
        if (!p3() || this.G2 == null) {
            return;
        }
        ValueAnimator valueAnimator = this.f8;
        if (valueAnimator != null) {
            valueAnimator.cancel();
        }
        l lVar = this.G2;
        ValueAnimator ofFloat = ValueAnimator.ofFloat(lVar.getAlpha(), 0.0f);
        this.f8 = ofFloat;
        ofFloat.addUpdateListener(new jm(lVar, (byte) 1));
        this.f8.setDuration(120L);
        this.f8.setInterpolator(k93.h);
        this.f8.start();
    }

    @Override // gnb
    public final boolean d() {
        wx1 wx1Var = this.H3;
        return wx1Var != null && wx1Var.c8();
    }

    public final void d0() {
        if (this.I0 != null) {
            return;
        }
        Context context = getContext();
        z6c z6cVar = this.N4;
        u02 u02Var = new u02(this, context, z6cVar);
        this.I0 = u02Var;
        int i = Build.VERSION.SDK_INT;
        byte b = 0;
        if (i >= 28) {
            u02Var.setFallbackLineSpacing(false);
        }
        if (i >= 35) {
            this.I0.setLocalePreferredLineHeightForMinimumUsed(false);
        }
        this.I0.setDelegate(new hz1(this));
        wx1 wx1Var = this.H3;
        if (wx1Var == null || wx1Var.getParentLayout() == null || !((ActionBarLayout) wx1Var.getParentLayout()).b) {
            this.I0.setWindowView(this.G3.getWindow().getDecorView());
        } else {
            this.I0.setWindowView(wx1Var.getParentLayout().getWindow().getDecorView());
        }
        TLRPC.EncryptedChat encryptedChat = wx1Var != null ? wx1Var.h : null;
        this.I0.setAllowTextEntitiesIntersection(u2());
        String string = Settings.Secure.getString(getContext().getContentResolver(), "default_input_method");
        int i2 = ((string == null || !string.startsWith("com.samsung")) && encryptedChat != null) ? 285212672 : TLObject.FLAG_28;
        this.I0.setIncludeFontPadding(false);
        this.I0.setImeOptions(i2);
        u02 u02Var2 = this.I0;
        int inputType = u02Var2.getInputType() | 147456;
        this.a = inputType;
        u02Var2.setInputType(inputType);
        F2(false);
        this.I0.setSingleLine(false);
        this.I0.setMaxLines(6);
        this.I0.setTextSize(1, 18.0f);
        this.I0.setGravity(80);
        this.I0.setPadding(0, cn.M(9.0f), 0, cn.M(10.0f));
        this.I0.setBackgroundDrawable(null);
        f8c.X(this.I0, d7c.Fe, z6cVar);
        f8c.G(this.I0, d7c.Sc, z6cVar);
        f8c.C(this.I0, d7c.fg, z6cVar);
        u02 u02Var3 = this.I0;
        int i3 = d7c.Ge;
        f8c.A(u02Var3, i3, z6cVar);
        f8c.D(this.I0, i3, z6cVar);
        f8c.v(this.I0, d7c.He, z6cVar);
        f8c.y(this.I0, d7c.gg, z6cVar);
        u02 u02Var4 = this.I0;
        boolean z = this.O4;
        FrameLayout.LayoutParams d = eff.d(-1, -2.0f, 80, 52.0f, 0.0f, z ? 50.0f : 2.0f, 1.5f);
        rz1 rz1Var = this.q2;
        rz1Var.addView(u02Var4, 1, d);
        k0a k0aVar = new k0a(this.U, z6cVar, getContext());
        this.u2 = k0aVar;
        k0aVar.setAllowActions(false);
        this.u2.setMaxHeight(cn.M(150.0f));
        this.u2.setMinHeight(cn.M(88.0f));
        this.u2.setVisibility(8);
        this.u2.setPadding(cn.M(8.0f), cn.M(9.0f), cn.M(8.0f), cn.M(10.0f));
        this.u2.setOnClickListener(new sy1(this, (byte) 11));
        rz1Var.addView(this.u2, 2, eff.d(-1, -2.0f, 80, 44.0f, 0.0f, (z ? 50 : 2) - 8, 1.5f));
        w2();
        this.I0.setOnKeyListener(new v02(this));
        this.I0.setOnEditorActionListener(new w02(this, b));
        this.I0.addTextChangedListener(new x02(this));
        this.I0.addTextChangedListener(new y02(this));
        this.I0.addTextChangedListener(new bk());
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
        P2(wx1Var != null && wx1Var.getFragmentBeginToShow());
        if (wx1Var != null) {
            wx1Var.N4(false, false);
        }
        G2(this.t7);
    }

    public final void d2(boolean z, boolean z2) {
        String M0;
        a02 a02Var = this.f1;
        if (a02Var == null) {
            return;
        }
        boolean z3 = false;
        if (V0()) {
            z = false;
        }
        this.g1 = z;
        if (z2) {
            SharedPreferences g1 = cq7.g1();
            if (im3.y(this.I3)) {
                TLRPC.Chat O0 = cq7.w1(this.V.a).O0(Long.valueOf(-this.I3));
                if (fh2.T(O0) && !O0.megagroup) {
                    z3 = true;
                }
            }
            g1.edit().putBoolean(z3 ? "currentModeVideoChannel" : "currentModeVideo", z).apply();
        }
        a02Var.j(this.g1 ? k22.b : k22.a, z2);
        a02Var.setContentDescription(uo6.M0(this.g1 ? 2131754731 : 2131754729, null));
        if (l0()) {
            M0 = uo6.M0(2131754870, null);
        } else {
            M0 = uo6.M0(this.g1 ? 2131754731 : 2131754729, null);
        }
        this.d1.setContentDescription(M0);
        n0();
        d22 d22Var = this.d2;
        if (d22Var != null) {
            d22Var.e(l0());
        }
        a02Var.sendAccessibilityEvent(8);
    }

    public final boolean d3(boolean z) {
        a aVar;
        de2 I0 = I0();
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
        float M = rectF.left + cn.M(24.0f);
        yi9 yi9Var = this.k1;
        if (yi9Var != null && yi9Var.getWidth() > 0 && (this.k1.getParent() instanceof View)) {
            ((View) this.k1.getParent()).getLocationInWindow(iArr2);
            M = (this.k1.getWidth() / 2.0f) + this.k1.getLeft() + (iArr2[0] - iArr[0]);
        }
        float M2 = cn.M(14.0f);
        this.Y7.set(M - M2, centerY - M2, M + M2, M2 + centerY);
        this.Z7.set(rectF.left, rectF.top, cn.M(22.0f) + width, rectF.bottom);
        this.a8.set(width - cn.M(19.0f), centerY - cn.M(19.0f), width + cn.M(19.0f), centerY + cn.M(19.0f));
        return true;
    }

    /* JADX WARN: Removed duplicated region for block: B:326:0x0573  */
    /* JADX WARN: Removed duplicated region for block: B:328:? A[RETURN, SYNTHETIC] */
    @Override // r28
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void didReceivedNotification(int i, int i2, Object... objArr) {
        int i3;
        c02 c02Var;
        TLRPC.ChatFull chatFull;
        TLRPC.Chat O0;
        double d;
        byte[] bArr;
        j02 j02Var;
        vz1 vz1Var;
        int i4 = v28.p2;
        if (i == v28.g4) {
            if (i2 == this.U) {
                w2();
                return;
            }
            return;
        }
        if (i == v28.d6) {
            if (i2 == this.U && objArr.length > 0 && ((Long) objArr[0]).longValue() == n()) {
                x2();
                return;
            }
            return;
        }
        if (i == v28.r4) {
            o12 o12Var = this.Y0;
            if (o12Var != null) {
                o12Var.T.n1();
            }
            l12 l12Var = this.z2;
            if (l12Var != null) {
                ArrayList arrayList = l12Var.n;
                while (r6 < arrayList.size()) {
                    ((kt0) arrayList.get(r6)).invalidate();
                    r6++;
                }
            }
            u02 u02Var = this.I0;
            if (u02Var != null) {
                u02Var.postInvalidate();
                this.I0.q();
                return;
            }
            return;
        }
        if (i == v28.m2) {
            if (((Integer) objArr[0]).intValue() == this.y3) {
                if (this.o3 && !this.e4 && !d()) {
                    this.e4 = true;
                    cq7.w1(this.V.a).V4(this.g1 ? 7 : 1, 0, this.I3, getThreadMessageId(), null);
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
        if (i == v28.s) {
            u02 u02Var2 = this.I0;
            if (u02Var2 == null || !u02Var2.isFocused()) {
                return;
            }
            cn.x1(this.I0);
            return;
        }
        int i5 = 5;
        byte b = 4;
        if (i != v28.o2 && i != i4) {
            if (i == v28.n2) {
                if (((Integer) objArr[0]).intValue() == this.y3) {
                    boolean booleanValue = ((Boolean) objArr[1]).booleanValue();
                    this.g1 = !booleanValue;
                    a02 a02Var = this.f1;
                    if (a02Var != null) {
                        a02Var.j(booleanValue ? k22.a : k22.b, true);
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
                    h22 h22Var = this.c1;
                    if (h22Var != null) {
                        h22Var.b(this.a2);
                    }
                    d22 d22Var = this.d2;
                    if (d22Var != null) {
                        d22Var.e = false;
                        return;
                    }
                    return;
                }
                return;
            }
            byte b2 = 9;
            if (i == v28.q2) {
                this.x3 = false;
                this.T3 = null;
                this.W3 = null;
                long j = this.g1 ? 1500L : 800L;
                this.s7 = SystemClock.uptimeMillis() + j;
                cn.h3(new gz1(this, b2), j + 16);
                return;
            }
            if (i == v28.r2) {
                this.s7 = 0L;
                this.T3 = null;
                this.W3 = null;
                h22 h22Var2 = this.c1;
                if (h22Var2 != null) {
                    h22Var2.b(this.a2);
                }
                R(true);
                this.x3 = true;
                K2(0, true);
                return;
            }
            if (i != v28.t2) {
                if (i == v28.v2) {
                    if (this.G3 != null) {
                        this.G3.setVolumeControlStream(((Boolean) objArr[0]).booleanValue() ? 0 : TLObject.FLAG_31);
                        return;
                    }
                    return;
                }
                if (i == v28.g2) {
                    if (this.V3 == null || !MediaController.x().H(this.V3)) {
                        return;
                    }
                    qh7 qh7Var = MediaController.x().y0;
                    qh7 qh7Var2 = this.V3;
                    qh7Var2.b0 = qh7Var.b0;
                    qh7Var2.i0 = qh7Var.i0;
                    return;
                }
                if (i == v28.B0) {
                    tz1 tz1Var = this.U0;
                    if (tz1Var != null) {
                        tz1Var.invalidate();
                        return;
                    }
                    return;
                }
                if (i == v28.K) {
                    if (((Boolean) objArr[6]).booleanValue()) {
                        return;
                    }
                    long longValue = ((Long) objArr[3]).longValue();
                    Integer num = (Integer) objArr[1];
                    if (longValue != this.I3 || (chatFull = this.V2) == null || chatFull.slowmode_seconds == 0 || qh7.r3(num.intValue()) || (O0 = cq7.w1(this.V.a).O0(Long.valueOf(this.V2.id))) == null || fh2.N(O0) || fh2.h0(O0)) {
                        return;
                    }
                    TLRPC.ChatFull chatFull2 = this.V2;
                    int currentTime = ConnectionsManager.getInstance(this.U).getCurrentTime();
                    TLRPC.ChatFull chatFull3 = this.V2;
                    chatFull2.slowmode_next_send_date = currentTime + chatFull3.slowmode_seconds;
                    chatFull3.flags |= 262144;
                    setSlowModeTimer(chatFull3.slowmode_next_send_date);
                    return;
                }
                if (i == v28.p1) {
                    if (this.V2 != null) {
                        S2();
                        return;
                    }
                    return;
                }
                if (i == v28.u2) {
                    this.T3 = null;
                    this.W3 = null;
                    K2(4, true);
                    return;
                }
                if (i != v28.U2) {
                    if (i == v28.b3) {
                        H2(true);
                        return;
                    }
                    if (i != v28.o5) {
                        if (i == v28.W3) {
                            q0();
                            return;
                        }
                        return;
                    } else {
                        if (this.v2 && (c02Var = this.N0) != null) {
                            c02Var.setLocked(!yuc.h(this.U).p());
                        }
                        q0();
                        return;
                    }
                }
                long longValue2 = ((Long) objArr[0]).longValue();
                TL_bots.BotMenuButton botMenuButton = (TL_bots.BotMenuButton) objArr[1];
                if (longValue2 == this.I3) {
                    if (botMenuButton instanceof TL_bots.TL_botMenuButton) {
                        TL_bots.TL_botMenuButton tL_botMenuButton = (TL_bots.TL_botMenuButton) botMenuButton;
                        this.m0 = tL_botMenuButton.text;
                        this.n0 = tL_botMenuButton.url;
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
                if (obj instanceof bzc) {
                    this.W3 = (bzc) obj;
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
                    f02 f02Var = this.j1;
                    if (f02Var != null) {
                        String str = this.U3;
                        f02Var.a(false);
                        f02Var.b = 0.0f;
                        f02Var.c = 1.0f;
                        f02Var.a = j2;
                        Utilities.e.b(new vcc(f02Var, str, f02Var.k0, b));
                        f02Var.invalidate();
                        this.j1.setKeyframes(arrayList2);
                        this.j1.setVisibility(0);
                        this.j1.setMinProgressDiff(1000.0f / this.W3.r);
                        d1();
                    }
                    K2(3, true);
                    R(false);
                    return;
                }
                this.T3 = (TLRPC.TL_document) obj;
                this.U3 = (String) objArr[2];
                boolean z = objArr.length >= 4 && ((Boolean) objArr[3]).booleanValue();
                float floatValue = objArr.length >= 5 ? ((Float) objArr[4]).floatValue() : 0.0f;
                float floatValue2 = objArr.length >= 6 ? ((Float) objArr[5]).floatValue() : 1.0f;
                if (this.T3 == null) {
                    y12 y12Var = this.R3;
                    if (y12Var != null) {
                        y12Var.p(null, true, 0, 0, 0L);
                        return;
                    }
                    return;
                }
                e0();
                if (this.i1 != null) {
                    TLRPC.TL_message tL_message = new TLRPC.TL_message();
                    tL_message.out = true;
                    tL_message.id = 0;
                    tL_message.peer_id = new TLRPC.TL_peerUser();
                    TLRPC.TL_peerUser tL_peerUser = new TLRPC.TL_peerUser();
                    tL_message.from_id = tL_peerUser;
                    TLRPC.Peer peer = tL_message.peer_id;
                    long e = yuc.h(this.U).e();
                    tL_peerUser.user_id = e;
                    peer.user_id = e;
                    tL_message.date = (int) (System.currentTimeMillis() / 1000);
                    tL_message.message = "";
                    tL_message.attachPath = this.U3;
                    TLRPC.TL_messageMediaDocument tL_messageMediaDocument = new TLRPC.TL_messageMediaDocument();
                    tL_message.media = tL_messageMediaDocument;
                    tL_messageMediaDocument.flags |= 3;
                    tL_messageMediaDocument.document = this.T3;
                    tL_message.flags |= 768;
                    this.V3 = new qh7(yuc.w0, tL_message, false, true);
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
                    if (z && (vz1Var = this.j2) != null) {
                        this.n2 = 0.0f;
                        vz1Var.setAlpha(0.0f);
                        this.j2.setScaleX(0.0f);
                        this.j2.setScaleY(0.0f);
                    }
                    this.a2 = (long) (1000.0d * d);
                    pm9 pm9Var = this.l1;
                    String str2 = this.U3;
                    if (!pm9Var.W) {
                        pm9Var.r = (float) d;
                        pm9Var.s = floatValue;
                        pm9Var.w = floatValue2;
                        pm9Var.x = false;
                        pm9Var.h.t(cn.h0((int) Math.round(Math.max(1.0d, d)), false, false), false, true);
                        pm9Var.f.a(false, false);
                        a1d a1dVar = pm9Var.n;
                        if (a1dVar == null) {
                            a1dVar = new a1d();
                            pm9Var.n = a1dVar;
                            a1dVar.N = new ap8(pm9Var, b2);
                        }
                        a1dVar.i0(Uri.fromFile(new File(str2)), "other");
                        pm9Var.i(false);
                        pm9Var.O = 0;
                        pm9Var.P = bArr;
                        Bitmap bitmap2 = pm9Var.V0;
                        if (bitmap2 != null) {
                            bitmap2.recycle();
                            j02Var = null;
                            pm9Var.V0 = null;
                        } else {
                            j02Var = null;
                        }
                        pm9Var.Y0 = j02Var;
                        pm9Var.Z0 = false;
                        pm9Var.S0 = -1;
                        pm9Var.L0.a();
                        pm9Var.K0.a();
                        pm9Var.invalidate();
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
                    K2(3, !z);
                    if (!z || !cq7.g1().getBoolean("design_voice_live_field", true) || this.Q2 || this.T3 == null) {
                        return;
                    }
                    G0().v();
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
    
        if (r6.width() <= cn.M(40.0f)) goto L80;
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
        o12 o12Var;
        pm9 pm9Var;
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
        de2 I0;
        ho0 ho0Var;
        zn0 zn0Var;
        boolean z2 = this.G7;
        RectF rectF = this.a8;
        if (z2) {
            d3(false);
            float i5 = Utilities.i(this.I7, 1.2f, -0.2f);
            RectF rectF2 = this.W7;
            float f8 = rectF2.left;
            RectF rectF3 = this.Z7;
            float z3 = pl4.z(rectF3.left, f8, i5, f8);
            float f9 = rectF2.top;
            float z4 = pl4.z(rectF3.top, f9, i5, f9);
            float f10 = rectF2.right;
            float z5 = pl4.z(rectF3.right, f10, i5, f10);
            float f11 = rectF2.bottom;
            float z6 = pl4.z(rectF3.bottom, f11, i5, f11);
            RectF rectF4 = this.X7;
            rectF4.set(z3, z4, z5, z6);
            ho0 ho0Var2 = this.V7;
            if (ho0Var2 == null && this.N1 != null && (I0 = I0()) != null && (ho0Var = I0.r) != null && (zn0Var = ho0Var.w) != null) {
                ho0Var2 = this.N1.c(this, zn0Var, false);
                this.V7 = ho0Var2;
            }
            ho0 ho0Var3 = ho0Var2;
            if (ho0Var3 != null) {
                ho0Var3.s(rectF4.height() / 2.0f);
                ho0Var3.setBounds((int) rectF4.left, (int) rectF4.top, (int) rectF4.right, (int) rectF4.bottom);
                boolean z7 = this.v8;
                float f12 = this.M7;
                if (z7) {
                    f12 = Math.min(f12, 1.0f - o3());
                }
                if (f12 < 1.0f) {
                    f = 2.0f;
                    canvas2 = canvas;
                    int saveLayerAlpha = canvas2.saveLayerAlpha(rectF4.left - cn.M(4.0f), rectF4.top - cn.M(4.0f), rectF4.right + cn.M(4.0f), rectF4.bottom + cn.M(4.0f), (int) (f12 * 255.0f));
                    ho0Var3.setAlpha(v28.d4);
                    ho0Var3.draw(canvas2);
                    canvas2.restoreToCount(saveLayerAlpha);
                } else {
                    canvas2 = canvas;
                    f = 2.0f;
                    ho0Var3.setAlpha(v28.d4);
                    ho0Var3.draw(canvas2);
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
                        rectF7.set(rectF5.centerX() + cn.M(35.0f), rectF4.centerY() - cn.M(16.0f), rectF.left - cn.M(11.0f), rectF4.centerY() + cn.M(16.0f));
                        canvas2.save();
                        this.n8.rewind();
                        this.n8.addRoundRect(rectF7, cn.M(9.0f), cn.M(9.0f), Path.Direction.CW);
                        canvas2.clipPath(this.n8);
                        paint.setAlpha((int) bxb.C(i6, 255.0f, 0.45f, 1.0f - o3()));
                        int width = this.g8.getWidth();
                        int height = this.g8.getHeight();
                        float M2 = cn.M(28.0f);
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
                        float o3 = f5 - o3();
                        if (o3 <= f6) {
                            this.w8.recycle();
                            this.w8 = null;
                        } else {
                            Paint paint2 = this.A8;
                            paint2.setAlpha((int) (i6 * f7 * o3));
                            canvas2.drawBitmap(this.w8, (Rect) null, this.y8, paint2);
                            invalidate();
                        }
                    }
                    canvas2.restoreToCount(save);
                    Z2(canvas2, i6, (((float) Math.sin(Utilities.i((r5 - 0.55f) / f4, r2, f6) * 3.141592653589793d)) * 0.14f) + f5);
                } else {
                    View view = null;
                    f02 f02Var = this.j1;
                    if (f02Var != null && (f02Var.getParent() instanceof View)) {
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
                            M = cn.M(44.0f);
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
                        rectF7.set(f17, height3 - cn.M(16.0f), width2, height3 + cn.M(16.0f));
                    }
                    rectF7.set(rectF5.centerX() + cn.M(35.0f), rectF4.centerY() - cn.M(16.0f), rectF.left - cn.M(11.0f), rectF4.centerY() + cn.M(16.0f));
                    ArrayList arrayList = this.o8;
                    if (arrayList == null || arrayList.isEmpty()) {
                        Bitmap bitmap3 = this.g8;
                        if (bitmap3 != null && !bitmap3.isRecycled()) {
                            canvas2.save();
                            this.n8.rewind();
                            this.n8.addRoundRect(rectF7, cn.M(9.0f), cn.M(9.0f), Path.Direction.CW);
                            canvas2.clipPath(this.n8);
                            paint.setAlpha((int) (i6 * 255.0f));
                            int width3 = this.g8.getWidth();
                            int height4 = this.g8.getHeight();
                            float M3 = cn.M(28.0f);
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
                        this.n8.addRoundRect(rectF7, cn.M(9.0f), cn.M(9.0f), Path.Direction.CW);
                        canvas2.clipPath(this.n8);
                        Paint paint3 = this.q8;
                        paint3.setAlpha((int) (i6 * 255.0f));
                        int M4 = cn.M(56.0f);
                        int size = this.o8.size();
                        int max = Math.max(1, (int) Math.ceil((rectF7.width() - cn.M(16.0f)) / (M4 / f)));
                        float f22 = size / max;
                        int M5 = cn.M(14.0f);
                        int M6 = cn.M(14.0f);
                        int M7 = cn.M(42.0f);
                        int M8 = cn.M(42.0f);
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
                                float M9 = cn.M(28.0f) + i12;
                                f3 = f22;
                                float M10 = cn.M(32.0f) + round2;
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
                    long e = hd9.e(this.a2, 1000.0f, 1);
                    float M11 = cn.M(12.0f);
                    TextPaint textPaint = this.x7;
                    hd9.o(textPaint, M11);
                    String format = String.format(Locale.US, "%d:%02d", Long.valueOf(e / 60), Long.valueOf(e % 60));
                    float O = cn.O(9.0f) + cn.O(24.0f) + textPaint.measureText(format);
                    float O2 = cn.O(22.0f);
                    float centerX = rectF7.centerX();
                    float centerY = rectF7.centerY();
                    RectF rectF9 = cn.P;
                    float f24 = O / f;
                    float f25 = O2 / f;
                    rectF9.set(centerX - f24, centerY - f25, centerX + f24, centerY + f25);
                    Paint paint4 = this.z7;
                    paint4.setColor(1711276032);
                    paint4.setAlpha((int) (102.0f * i6));
                    canvas2.drawRoundRect(rectF9, f25, f25, paint4);
                    float O3 = cn.O(1.0f) + ((cn.O(6.0f) + (cn.O(7.0f) + rectF9.left)) - cn.O(4.8f));
                    float O4 = cn.O(11.0f);
                    this.B7.rewind();
                    float f26 = O4 / f;
                    this.B7.moveTo(O3, centerY - f26);
                    this.B7.lineTo(cn.O(9.6f) + O3, centerY);
                    this.B7.lineTo(O3, f26 + centerY);
                    this.B7.close();
                    Paint paint5 = this.y7;
                    if (!(paint5.getPathEffect() instanceof CornerPathEffect)) {
                        paint5.setPathEffect(new CornerPathEffect(cn.O(1.6f)));
                    }
                    paint5.setColor(-1);
                    int i13 = (int) (i6 * 255.0f);
                    paint5.setAlpha(i13);
                    canvas2.drawPath(this.B7, paint5);
                    textPaint.setColor(-1);
                    textPaint.setAlpha(i13);
                    canvas2.drawText(format, cn.O(24.0f) + rectF9.left, centerY - ((textPaint.ascent() + textPaint.descent()) / f), textPaint);
                    textPaint.setAlpha(v28.d4);
                    Z2(canvas2, i6, 1.0f);
                }
                o12Var = this.Y0;
                if (o12Var == null && o12Var.getVisibility() == 0 && this.Y0.getStickersExpandOffset() != 0.0f) {
                    canvas2.save();
                    canvas2.clipRect(i, cn.M(f), getMeasuredWidth(), getMeasuredHeight());
                    canvas2.translate(0.0f, -this.Y0.getStickersExpandOffset());
                    super.dispatchDraw(canvas);
                    canvas2.restore();
                    return;
                }
                super.dispatchDraw(canvas);
                if (this.G7 && (W2() || (this.J7 >= 0.999f && this.K7 >= 0.999f))) {
                    d3(false);
                    z = this.v8;
                    float f27 = this.M7;
                    if (z) {
                        f2 = 1.0f;
                    } else {
                        f2 = 1.0f;
                        f27 *= 1.0f - o3();
                    }
                    Y2(canvas2, rectF, f2, f27);
                    if (this.v8 && o3() < f2) {
                        invalidate();
                    }
                }
                if (this.M1 || (pm9Var = this.l1) == null || pm9Var.getTrimProgress() <= 0.0f) {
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
        o12Var = this.Y0;
        if (o12Var == null) {
        }
        super.dispatchDraw(canvas);
        if (this.G7) {
            d3(false);
            z = this.v8;
            float f272 = this.M7;
            if (z) {
            }
            Y2(canvas2, rectF, f2, f272);
            if (this.v8) {
                invalidate();
            }
        }
        if (this.M1) {
        }
    }

    @Override // android.view.ViewGroup
    public final boolean drawChild(Canvas canvas, View view, long j) {
        rz1 rz1Var = this.r2;
        if (view != rz1Var || !this.v8 || !this.G7) {
            boolean z = view == this.y2 || view == rz1Var;
            if (z) {
                float measuredHeight = getMeasuredHeight() - this.f9.f;
                canvas.save();
                if (view == rz1Var) {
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
        float max = Math.max(X2(), o3());
        tz1 tz1Var = this.U0;
        if (tz1Var != null) {
            tz1Var.setAlpha(X2());
        }
        if (max < 1.0f) {
            invalidate();
        }
        if (max <= 0.001f) {
            return false;
        }
        int saveLayerAlpha = canvas.saveLayerAlpha(0.0f, 0.0f, getWidth(), getHeight(), (int) (255.0f * max));
        canvas.translate(0.0f, (1.0f - max) * cn.M(6.0f));
        boolean drawChild2 = super.drawChild(canvas, view, j);
        canvas.restoreToCount(saveLayerAlpha);
        return drawChild2;
    }

    @Override // gnb
    public final void e(TLRPC.Document document, String str, Object obj, mh7 mh7Var, boolean z, boolean z2, int i, int i2) {
        if (this.o9) {
            return;
        }
        lx1 lx1Var = this.N3;
        wx1 wx1Var = this.H3;
        if (lx1Var != null && wx1Var != null && lx1Var.f) {
            wx1Var.Gc();
            return;
        }
        if (!d() || i != 0) {
            el.X(this.U, this.I3, 1, new my1(this, document, str, mh7Var, z2, i, i2, obj, z));
            return;
        }
        el.I(this.G3, wx1Var.a(), new ly1(this, document, str, obj, mh7Var, z), this.N4);
    }

    public final void e0() {
        if (this.i1 != null) {
            return;
        }
        rz1 rz1Var = new rz1(this, getContext(), (byte) 3);
        this.i1 = rz1Var;
        byte b = 0;
        rz1Var.setVisibility(this.T3 == null ? 8 : 0);
        this.i1.setFocusable(true);
        this.i1.setFocusableInTouchMode(true);
        this.i1.setClickable(true);
        this.q2.addView(this.i1, eff.e(-1, 44, 80));
        yi9 yi9Var = new yi9(getContext());
        this.k1 = yi9Var;
        yi9Var.setScaleType(ImageView.ScaleType.CENTER);
        this.k1.f(R.raw.chat_audio_record_delete_2, 28, 28, null);
        this.k1.getAnimatedDrawable().q0 = true;
        this.H5 = this.k1.getAnimatedDrawable();
        L2();
        this.k1.setContentDescription(uo6.M0(2131751521, "Delete"));
        yi9 yi9Var2 = this.k1;
        int i = d7c.c6;
        k3a d0 = d7c.d0(M0(i), 1, -1);
        b8c M = f8c.M(i);
        z6c z6cVar = this.N4;
        f8c.R(yi9Var2, d0, null, M, z6cVar);
        this.i1.addView(this.k1, eff.c(44.0f, 44));
        this.k1.setOnClickListener(new sy1(this, (byte) 17));
        f02 f02Var = new f02(this, getContext());
        this.j1 = f02Var;
        f02Var.setVisibility(4);
        f02 f02Var2 = this.j1;
        f02Var2.W = !this.l6;
        f02Var2.setRoundFrames(true);
        this.j1.setDelegate(new g02(this, b));
        this.i1.addView(this.j1, eff.d(-1, -1.0f, 19, 56.0f, 0.0f, 8.0f, 0.0f));
        Context context = getContext();
        i2d i2dVar = new i2d(context);
        TextPaint textPaint = new TextPaint(1);
        i2dVar.d = textPaint;
        i2dVar.e = -1L;
        textPaint.setTextSize(cn.M(14.0f));
        i2dVar.b = context.getDrawable(R.drawable.tooltip_arrow);
        i2dVar.a = d7c.Z(cn.M(5.0f), d7c.v0(null, d7c.bg, false));
        i2dVar.b();
        i2dVar.setTime(0);
        this.j1.setTimeHintView(i2dVar);
        this.e2.addView(i2dVar, eff.d(-1, -2.0f, 80, 0.0f, 0.0f, 0.0f, 52.0f));
        pm9 pm9Var = new pm9(getContext(), z6cVar);
        this.l1 = pm9Var;
        this.i1.addView(pm9Var, eff.d(-1, 32.0f, 19, 44.0f, 0.0f, 4.0f, 0.0f));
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

    public final void e2(qh7 qh7Var, lx1 lx1Var, qh7 qh7Var2) {
        qh7 qh7Var3;
        wx1 wx1Var = this.H3;
        boolean z = (wx1Var == null || !wx1Var.a8() || this.M3 == qh7Var2) ? false : true;
        if (qh7Var != null) {
            if (this.O3 == null && (qh7Var3 = this.e3) != this.L3) {
                this.O3 = qh7Var3;
            }
            this.L3 = qh7Var;
            this.N3 = lx1Var;
            this.M3 = qh7Var2;
            if (wx1Var == null || !wx1Var.B4 || wx1Var.q4 != qh7Var) {
                Q1(qh7Var, true, true);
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
        y12 y12Var = this.R3;
        TL_stories.StoryItem x0 = y12Var != null ? y12Var.x0() : null;
        MediaController x = MediaController.x();
        qh7 threadMessage = getThreadMessage();
        x.q1 = qh7Var;
        x.r1 = threadMessage;
        x.s1 = x0;
        F2(z);
    }

    public final boolean e3() {
        y12 y12Var;
        return p3() && (y12Var = this.R3) != null && !y12Var.E0() && this.I3 == yuc.h(this.U).e();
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
        float w3;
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
        if (this.d2 == null || this.F2 == null || this.G1 || !ml6.e(360928) || !this.F2.isShown()) {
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
        float measuredHeight = ((this.d2.getMeasuredHeight() / 2.0f) - cn.M(3.0f)) + (r5[1] - r6[1]);
        RecordCircle recordCircle2 = this.F2;
        float f15 = recordCircle2.N;
        float f16 = recordCircle2.O;
        float max = (Math.max(recordCircle2.P, cn.M(10.0f)) * 1.5f) + cn.M(6.0f);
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
            int max2 = Math.max(1, Math.round(cn.p * 0.75f));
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
            int M0 = M0(d7c.Of) | (-16777216);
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
                iArr2[i12] = mr2.f(f19, M0, i7);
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
                        iArr4[i15] = x3(i17);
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
            ceb cebVar = this.O5;
            if (cebVar == null) {
                cebVar = new ceb(2400);
                this.O5 = cebVar;
            }
            cebVar.a();
            this.O5.e(false);
            ceb cebVar2 = this.O5;
            cebVar2.u = iArr2;
            cebVar2.t = true;
            cebVar2.v = d7c.I.o() ? 0.12f : 0.0f;
            this.O5.U = 0L;
            float f20 = -cn.M(2400.0f);
            int i22 = i9;
            if (SystemClock.uptimeMillis() - this.L5 < 80) {
                f = this.N5;
                f2 = 0.0f;
            } else {
                f = 0.0f;
                f2 = 0.0f;
            }
            float max3 = Math.max(f20, Math.min(f2, f));
            boolean z = max3 < ((float) (-cn.M(150.0f)));
            this.P5 = z ? max3 : 0.0f;
            this.Q5 = AnimationUtils.currentAnimationTimeMillis();
            float f21 = z ? 0.12f : 0.2f;
            ceb cebVar3 = this.O5;
            cebVar3.T = 0.0f;
            cebVar3.S = 0.0f;
            float f22 = i22;
            float min = Math.min(1.0f, 1400.0f / f22);
            float f23 = cn.p;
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
                        if (w3(i32 + 3) > (((i30 * 0.7f) / 255.0f) + f25) * min) {
                            i6 = i23;
                            f13 = f18;
                            i25 = i31;
                        } else {
                            float w32 = w3(i32 + 11);
                            float w33 = w3(i32 + 12);
                            float w34 = w3(i32 + 14);
                            float f27 = i27 + f17;
                            float f28 = w32 - 0.5f;
                            i5 = i27;
                            float f29 = max2;
                            float f30 = (f28 * f29) + f27;
                            float f31 = i23 + f18;
                            i6 = i23;
                            float f32 = w33 - 0.5f;
                            float f33 = (f32 * f29) + f31;
                            float f34 = this.U5;
                            f10 = f21;
                            f11 = min;
                            float i33 = Utilities.i((f30 - f34) / (this.V5 - f34), 1.0f, 0.0f);
                            float f35 = (0.03f * w34) + (i33 * f10) + 0.04f;
                            float min2 = (Math.min(f35, 0.09f) * this.P5) + f30;
                            f12 = f24;
                            float y = y50.y(f32, 3.0f, f23, f12);
                            float y2 = y50.y(f28, 2.0f, f23, measuredHeight);
                            if (z2) {
                                A = A3(min2, f33, y, y2, max3, w3(i32 + 15));
                                f13 = f18;
                                f14 = f17;
                                this.O5.k(min2, f33, bs1.g(w32, 0.2f, 0.38f, min2 - y, y), Math.min(f33, measuredHeight) - (((w34 * 10.0f) + 6.0f) * f23), y, y2, A, f35, v3(iArr6, x3(i28)));
                                ceb cebVar4 = this.O5;
                                float abs = (Math.abs(y - min2) * 1.35f) / A;
                                cebVar4.f(Math.max(-abs, Math.min(abs, max3)));
                            } else {
                                f13 = f18;
                                f14 = f17;
                                A = bxb.A(i33, 0.16f, 0.92f, (w3(i32 + 15) * 0.16f) + 0.5f);
                                this.O5.k(min2, f33, bs1.g(w32, 0.25f, f25, f12 - min2, min2), Math.min(f33, measuredHeight) - (((w34 * 22.0f) + 8.0f) * f23), y, y2, A, f35, v3(iArr6, x3(i28)));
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
                        if (w3(i40 + 5) <= (((i39 * 0.7f) / 255.0f) + 0.3f) * f40) {
                            float w35 = w3(i40 + 6);
                            float w36 = w3(i40 + 7);
                            float w37 = w3(i40 + 8);
                            i = i8;
                            float f41 = w35 - 0.5f;
                            int i41 = i24;
                            float f42 = max2;
                            float f43 = (f41 * f42) + f38 + i36;
                            i3 = max2;
                            float f44 = f36 + i34;
                            i2 = i34;
                            float f45 = w36 - 0.5f;
                            float f46 = (f42 * f45) + f44;
                            float f47 = f43 - f3;
                            float f48 = f46 - f37;
                            float sqrt = (float) Math.sqrt((f48 * f48) + (f47 * f47));
                            if (sqrt < cn.M(1.0f)) {
                                double d = w37 * 3.141592653589793d * 2.0d;
                                float cos = (float) Math.cos(d);
                                f6 = (float) Math.sin(d);
                                f7 = cos;
                            } else {
                                f6 = f48 / sqrt;
                                f7 = f47 / sqrt;
                            }
                            float w38 = ((w3(i40 + 9) * 13.0f) + 7.0f) * f23 * (z2 ? 0.6f : 1.0f);
                            float f49 = w37 * 0.05f;
                            float f50 = f7;
                            float min4 = (Math.min(f49, 0.09f) * this.P5) + f43;
                            float y3 = y50.y(f45, 3.0f, f23, f39);
                            float y4 = y50.y(f41, 2.0f, f23, measuredHeight);
                            if (z2) {
                                f8 = f49;
                                f5 = max3;
                                w3 = A3(min4, f46, y3, y4, max3, w3(i40 + 10)) * 1.08f;
                                f4 = f23;
                                f9 = f6;
                                this.O5.k(min4, f46, bs1.g(w35, 0.2f, 0.38f, min4 - y3, y3), Math.min(f46, measuredHeight) - (((w36 * 10.0f) + 6.0f) * f4), y3, y4, w3, f8, v3(iArr6, x3(i38)));
                                ceb cebVar5 = this.O5;
                                float abs2 = (Math.abs(y3 - min4) * 1.35f) / w3;
                                cebVar5.f(Math.max(-abs2, Math.min(abs2, f5)));
                            } else {
                                f8 = f49;
                                f4 = f23;
                                f9 = f6;
                                f5 = max3;
                                w3 = (w3(i40 + 10) * 0.2f) + 0.56f;
                                this.O5.k(min4, f46, bs1.g(w35, 0.25f, 0.3f, f39 - min4, min4), Math.min(f46, measuredHeight) - (((w36 * 22.0f) + 8.0f) * f4), y3, y4, w3, f8, v3(iArr6, x3(i38)));
                            }
                            ceb cebVar6 = this.O5;
                            int i42 = cebVar6.D;
                            int i43 = ((i42 + r15) - 1) % cebVar6.c;
                            cebVar6.x[i43] = f50 * w38;
                            cebVar6.y[i43] = f9 * w38;
                            i4 = i41 + 1;
                            fArr2[i41] = (w3 * 0.95f) + f8;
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
            ofFloat.addUpdateListener(new ty1(this, this.d2, cn.M(3.0f) + cn.M(12.0f), this.F2));
            ofFloat.addListener(new oz1(this));
            return ofFloat;
        } catch (Throwable unused) {
            return null;
        }
    }

    public final boolean f1() {
        return d() || this.i9.f;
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
                ofFloat.addUpdateListener(new oy1(this, (byte) 11));
                this.z0.addListener(new oz1(this, z2, b));
                this.z0.setDuration(220L);
                this.z0.setInterpolator(k93.f);
                this.z0.start();
            } else {
                this.A0 = z2 ? 1.0f : 0.0f;
                o12 o12Var = this.Y0;
                if (o12Var != null) {
                    o12Var.Y();
                }
            }
        }
        this.J2 = i;
    }

    public final boolean f3() {
        return e3() ? this.w7 : this.S;
    }

    public final void g0() {
        t9 = new WeakReference(this);
        l lVar = this.G2;
        j5b j5bVar = this.e2;
        if (lVar == null) {
            l lVar2 = new l(this, getContext());
            this.G2 = lVar2;
            lVar2.setVisibility(8);
            j5bVar.addView(this.G2, eff.e(-1, -2, 80));
        }
        if (this.F2 != null) {
            return;
        }
        RecordCircle recordCircle = new RecordCircle(getContext());
        this.F2 = recordCircle;
        recordCircle.setVisibility(8);
        j5bVar.addView(this.F2, eff.e(-1, -2, 80));
        n nVar = new n(this, getContext());
        this.U7 = nVar;
        j5bVar.addView(nVar, j5bVar.indexOfChild(this.F2), eff.e(v28.P2, v28.P2, 51));
    }

    public final boolean g1() {
        View view = this.y2;
        return view != null && view.getVisibility() == 0;
    }

    public final void g2(boolean z, boolean z2, boolean z3, boolean z4) {
        final byte b = 1;
        kb kbVar = this.b0;
        if ((kbVar != null && kbVar.f) || this.d4 || this.Y0 == null) {
            return;
        }
        if (z3 || this.r4 != z) {
            this.r4 = z;
            y12 y12Var = this.R3;
            if (y12Var != null) {
                y12Var.J0();
            }
            Point point = cn.q;
            final int i = point.x > point.y ? this.q3 : this.p3;
            AnimatorSet animatorSet = this.t4;
            if (animatorSet != null) {
                animatorSet.cancel();
                this.t4 = null;
            }
            boolean z5 = this.r4;
            byte b2 = 3;
            rp rpVar = this.C4;
            byte b3 = 2;
            q02 q02Var = this.l4;
            final byte b4 = 0;
            j5b j5bVar = this.e2;
            if (z5) {
                if (z4) {
                    v28.e().k(v28.l1, 1);
                }
                int height = j5bVar.getHeight();
                this.g2 = height;
                int M = ((((height - cn.m) - cn.n) - cn.M(6.0f)) - org.telegram.ui.ActionBar.a.getCurrentActionBarHeight()) - getHeight();
                this.v4 = M;
                if (this.J2 == 2) {
                    this.v4 = Math.min(M, cn.M(175.0f) + i);
                }
                if (this.d9 == null) {
                    this.Y0.getLayoutParams().height = this.v4;
                }
                j5bVar.requestLayout();
                if (this.l6) {
                    j5bVar.setForeground(new ae1(this));
                }
                u02 u02Var = this.I0;
                if (u02Var != null) {
                    int selectionStart = u02Var.getSelectionStart();
                    int selectionEnd = this.I0.getSelectionEnd();
                    u02 u02Var2 = this.I0;
                    u02Var2.setText(u02Var2.getText());
                    this.I0.setSelection(selectionStart, selectionEnd);
                }
                if (z2) {
                    AnimatorSet animatorSet2 = new AnimatorSet();
                    npd npdVar = this.d9;
                    int i2 = this.v4 - i;
                    if (npdVar != null) {
                        animatorSet2.playTogether(ValueAnimator.ofInt(-i2), ValueAnimator.ofInt(-(this.v4 - i)), ObjectAnimator.ofFloat(this.x4, "animationProgress", 1.0f));
                    } else {
                        animatorSet2.playTogether(ObjectAnimator.ofInt(this, q02Var, -i2), ObjectAnimator.ofInt(this.Y0, q02Var, -(this.v4 - i)), ObjectAnimator.ofFloat(this.x4, "animationProgress", 1.0f));
                    }
                    animatorSet2.setDuration(300L);
                    animatorSet2.setInterpolator(k93.f);
                    if (this.d9 == null) {
                        ((ObjectAnimator) animatorSet2.getChildAnimations().get(0)).addUpdateListener(new ValueAnimator.AnimatorUpdateListener(this) { // from class: fz1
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
                    animatorSet2.addListener(new pz1(this, b3));
                    this.t4 = animatorSet2;
                    this.Y0.setLayerType(2, null);
                    rpVar.d();
                    this.u4 = 0.0f;
                    j5bVar.invalidate();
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
                npd npdVar2 = this.d9;
                if (npdVar2 != null) {
                    ((qpd) npdVar2).h(this.v4);
                }
            } else {
                if (z4) {
                    v28.e().k(v28.m1, 1);
                }
                if (z2) {
                    this.s4 = true;
                    AnimatorSet animatorSet3 = new AnimatorSet();
                    if (this.d9 != null) {
                        animatorSet3.playTogether(ValueAnimator.ofInt(0), ValueAnimator.ofInt(0), ObjectAnimator.ofFloat(this.x4, "animationProgress", 0.0f));
                    } else {
                        animatorSet3.playTogether(ObjectAnimator.ofInt(this, q02Var, 0), ObjectAnimator.ofInt(this.Y0, q02Var, 0), ObjectAnimator.ofFloat(this.x4, "animationProgress", 0.0f));
                    }
                    animatorSet3.setDuration(300L);
                    animatorSet3.setInterpolator(k93.f);
                    if (this.d9 == null) {
                        ((ObjectAnimator) animatorSet3.getChildAnimations().get(0)).addUpdateListener(new ValueAnimator.AnimatorUpdateListener(this) { // from class: fz1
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
                    animatorSet3.addListener(new fp(this, i, b2));
                    this.u4 = 1.0f;
                    j5bVar.invalidate();
                    this.t4 = animatorSet3;
                    this.Y0.setLayerType(2, null);
                    rpVar.d();
                    animatorSet3.start();
                } else {
                    this.u4 = 0.0f;
                    if (this.d9 == null) {
                        setTranslationY(0.0f);
                        this.Y0.setTranslationY(0.0f);
                        this.Y0.getLayoutParams().height = i;
                    }
                    j5bVar.requestLayout();
                    j5bVar.setForeground(null);
                    j5bVar.setWillNotDraw(false);
                    AnimatedArrowDrawable animatedArrowDrawable2 = this.x4;
                    if (animatedArrowDrawable2 != null) {
                        animatedArrowDrawable2.setAnimationProgress(0.0f);
                    }
                }
                npd npdVar3 = this.d9;
                if (npdVar3 != null) {
                    ((qpd) npdVar3).h(i);
                }
            }
            vz1 vz1Var = this.W0;
            if (vz1Var != null) {
                if (this.r4) {
                    vz1Var.setContentDescription(uo6.M0(2131754889, "AccDescrCollapsePanel"));
                } else {
                    vz1Var.setContentDescription(uo6.M0(2131754879, "AccDescrExpandPanel"));
                }
            }
        }
    }

    public final void g3() {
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

    public by1 getBotWebViewButton() {
        if (this.o0 == null) {
            by1 by1Var = new by1(getContext());
            this.o0 = by1Var;
            by1Var.setVisibility(8);
            Y();
            this.o0.setBotMenuButton(this.p0);
            this.q2.addView(this.o0, eff.e(-1, -1, 80));
        }
        return this.o0;
    }

    public int getCursorPosition() {
        u02 u02Var = this.I0;
        if (u02Var == null) {
            return 0;
        }
        return u02Var.getSelectionStart();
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

    @Override // ayb
    public float getEditFieldBottomOffset() {
        if (this.I0 == null) {
            return 0.0f;
        }
        return ((FrameLayout.LayoutParams) r1.getLayoutParams()).bottomMargin - cn.M(1.5f);
    }

    @Override // ayb
    public Editable getEditText() {
        u02 u02Var = this.I0;
        if (u02Var == null) {
            return null;
        }
        return u02Var.getText();
    }

    public qh7 getEditingMessageObject() {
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

    public n94 getEmojiView() {
        return this.Y0;
    }

    public float getExitTransition() {
        return this.d5;
    }

    @Override // ayb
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
        uh7 uh7Var;
        sh7 sh7Var;
        wx1 wx1Var = this.H3;
        int size = (wx1Var == null || (uh7Var = wx1Var.B5) == null || (sh7Var = uh7Var.b) == null) ? 0 : sh7Var.g.size();
        u02 u02Var = this.I0;
        if (u02Var == null || TextUtils.isEmpty(u02Var.getText())) {
            if (this.V3 == null) {
            }
            size++;
        } else {
            String obj = this.I0.getText().toString();
            nv3 nv3Var = epa.M;
            String trim = obj.trim();
            if (trim.length() != 0) {
                while (obj.startsWith("\n")) {
                    obj = obj.substring(1);
                }
                while (obj.endsWith("\n")) {
                    obj = yw2.n(1, 0, obj);
                }
                trim = obj;
            }
            int x1 = cq7.w1(this.V.a).x1();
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
        h22 h22Var = this.c1;
        if (h22Var == null || !h22Var.a) {
            return 0L;
        }
        return h22Var.d;
    }

    public qh7 getReplyingMessageObject() {
        return this.L3;
    }

    public int getRestingFieldHeight() {
        u02 u02Var = this.I0;
        if (u02Var == null) {
            return cn.M(44.0f);
        }
        FrameLayout.LayoutParams layoutParams = (FrameLayout.LayoutParams) u02Var.getLayoutParams();
        return Math.max(cn.M(44.0f), this.I0.getLineHeight() + this.I0.getPaddingBottom() + this.I0.getPaddingTop() + layoutParams.topMargin + layoutParams.bottomMargin);
    }

    public int getSelectionLength() {
        u02 u02Var = this.I0;
        if (u02Var == null) {
            return 0;
        }
        try {
            return u02Var.getSelectionEnd() - this.I0.getSelectionStart();
        } catch (Exception e) {
            rk4.g(e, true);
            return 0;
        }
    }

    public View getSendButton() {
        return getSendButtonInternal().getVisibility() == 0 ? getSendButtonInternal() : this.d1;
    }

    public View getSendButtonInternal() {
        return this.N0;
    }

    public fk7 getSendMessageSuggestionParams() {
        wx1 wx1Var = this.H3;
        if (wx1Var != null) {
            return wx1Var.C5;
        }
        return null;
    }

    public long getSendMonoForumPeerId() {
        wx1 wx1Var = this.H3;
        if (wx1Var != null) {
            return wx1Var.q7();
        }
        return 0L;
    }

    public qpa getSenderSelectView() {
        return this.t0;
    }

    public j5b getSizeNotifierLayout() {
        return this.e2;
    }

    public float getSlideToCancelProgress() {
        return this.a5;
    }

    public CharSequence getSlowModeTimer() {
        if (this.K0 > 0) {
            return ((q4b) this.J0.c).getText();
        }
        return null;
    }

    public long getStarsPrice() {
        wx1 wx1Var = this.H3;
        return wx1Var != null ? wx1Var.getMessagesController().Q1(wx1Var.a()) : cq7.w1(this.U).Q1(this.I3);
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
        tL_textWithEntities.entities = i57.e0(yuc.w0).Z(charSequenceArr, true, true);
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

    public mpc getTrendingStickersAlert() {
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
        b6 b6Var = new b6(getContext(), (byte) 5);
        this.h1 = b6Var;
        b6Var.setClipChildren(false);
        this.h1.setVisibility(8);
        this.q2.addView(this.h1, eff.c(44.0f, -1));
        this.h1.setOnTouchListener(new s8((byte) 26));
        b6 b6Var2 = this.h1;
        SlideTextView slideTextView = new SlideTextView(getContext());
        this.c2 = slideTextView;
        b6Var2.addView(slideTextView, eff.d(-1, -1.0f, 0, 45.0f, 0.0f, 0.0f, 0.0f));
        LinearLayout linearLayout = new LinearLayout(getContext());
        this.d = linearLayout;
        linearLayout.setOrientation(0);
        this.d.setPadding(cn.M(13.0f), 0, 0, 0);
        this.d.setFocusable(false);
        LinearLayout linearLayout2 = this.d;
        d22 d22Var = new d22(this, getContext());
        this.d2 = d22Var;
        linearLayout2.addView(d22Var, eff.t(28, 28, 16, 0, 0, 0, 0));
        this.d2.e(l0());
        this.d2.setOnClickListener(new sy1(this, (byte) 0));
        LinearLayout linearLayout3 = this.d;
        h22 h22Var = new h22(this, getContext());
        this.c1 = h22Var;
        linearLayout3.addView(h22Var, eff.t(-1, -1, 16, 6, 0, 0, 0));
        this.h1.addView(this.d, eff.e(-1, -1, 16));
    }

    public final void h1(TLRPC.Document document, String str, mh7 mh7Var, boolean z, int i, int i2, Object obj, Long l, boolean z2) {
        if (this.K0 > 0 && !d()) {
            y12 y12Var = this.R3;
            if (y12Var != null) {
                f22 f22Var = this.J0;
                y12Var.M0(f22Var, ((q4b) f22Var.c).getText(), true);
                return;
            }
            return;
        }
        if (this.J2 != 0) {
            f2(0, true);
            this.Y0.r(true);
            this.Y0.z();
        }
        g2(false, true, false, true);
        y12 y12Var2 = this.R3;
        TL_stories.StoryItem x0 = y12Var2 != null ? y12Var2.x0() : null;
        epa B = epa.B(this.U);
        long j = this.I3;
        qh7 qh7Var = this.L3;
        qh7 threadMessage = getThreadMessage();
        lx1 lx1Var = this.N3;
        boolean z3 = obj instanceof TLRPC.TL_messages_stickerSet;
        wx1 wx1Var = this.H3;
        B.t0(document, str, j, qh7Var, threadMessage, x0, lx1Var, mh7Var, z, i, i2, z3, obj, wx1Var != null ? wx1Var.e7() : null, l.longValue(), getSendMonoForumPeerId(), getSendMessageSuggestionParams());
        y12 y12Var3 = this.R3;
        if (y12Var3 != null) {
            y12Var3.p(null, true, i, 0, 0L);
        }
        if (z2) {
            setFieldText("");
        }
        i57.e0(this.U).d(0, obj, document, (int) (System.currentTimeMillis() / 1000), false);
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
                int i = d7c.Fl;
                PorterDuff.Mode mode = PorterDuff.Mode.MULTIPLY;
                z6c z6cVar = this.N4;
                f8c.s(imageView3, i, z6cVar, mode);
                this.o2.setImageResource(R.drawable.input_suggest_paid_24);
                ImageView imageView4 = this.o2;
                int i2 = d7c.c6;
                f8c.R(imageView4, d7c.d0(M0(i2), 1, -1), null, f8c.M(i2), z6cVar);
                if (this.o9) {
                    this.o2.setTranslationX(cn.M(42.0f));
                    this.r2.addView(this.o2, eff.d(44, 44.0f, 85, 0.0f, 0.0f, 50.0f, 0.0f));
                } else {
                    this.h2.addView(this.o2, 0, eff.o(44, 44));
                }
                this.o2.setOnClickListener(new sy1(this, b));
                this.o2.setContentDescription(uo6.M0(2131754917, null));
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
            ofFloat.addUpdateListener(new oy1(this, (byte) 16));
            this.q5.addListener(new oz1(this, z, b));
            this.q5.setDuration(220L);
            this.q5.setInterpolator(k93.h);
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
            R(true);
        }
    }

    public final void h3(boolean z) {
        if (this.G7) {
            ValueAnimator[] valueAnimatorArr = {this.N7, this.O7, this.P7, this.Q7};
            for (int i = 0; i < 4; i++) {
                ValueAnimator valueAnimator = valueAnimatorArr[i];
                if (valueAnimator != null) {
                    valueAnimator.cancel();
                }
            }
            if (!z) {
                b3();
                return;
            }
            de2 I0 = I0();
            if (I0 != null && !this.v8) {
                I0.setInputBubbleExtraAlpha(1.0f);
            }
            m3(this.v8 ? Math.max(0L, 1000 - (SystemClock.uptimeMillis() - this.u8)) : 0L);
        }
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
        int i = d7c.Fl;
        PorterDuff.Mode mode = PorterDuff.Mode.MULTIPLY;
        z6c z6cVar = this.N4;
        f8c.x(this, mutate, i, z6cVar, mode);
        f8c.x(this, mutate2, d7c.Uf, z6cVar, mode);
        qr2 qr2Var = new qr2(mutate, mutate2);
        d02 d02Var = new d02(this, getContext());
        this.B2 = d02Var;
        d02Var.setImageDrawable(qr2Var);
        this.B2.setVisibility(8);
        this.B2.setContentDescription(uo6.M0(2131745410, null));
        this.B2.setScaleType(ImageView.ScaleType.CENTER);
        d02 d02Var2 = this.B2;
        int i2 = d7c.c6;
        f8c.R(d02Var2, d7c.d0(M0(i2), 1, -1), null, f8c.M(i2), z6cVar);
        this.q2.addView(this.B2, 2, eff.e(44, 44, 85));
        this.B2.setOnClickListener(new sy1(this, (byte) 5));
        this.B2.setTranslationX(0.0f);
    }

    public final void i1(TL_keyboard.KeyboardButton keyboardButton) {
        wx1 wx1Var;
        boolean z = this.L3 != null && (wx1Var = this.H3) != null && wx1Var.B4 && wx1Var.c() == ((long) this.L3.i1());
        qh7 qh7Var = ((this.L3 == null || z) && !us0.d(this.U, this.I3)) ? im3.y(this.I3) ? this.e3 : null : this.L3;
        qh7 qh7Var2 = this.L3;
        if (qh7Var2 == null || z) {
            qh7Var2 = this.e3;
        }
        boolean w0 = w0(keyboardButton, qh7Var, qh7Var2, null);
        if (this.L3 == null || z) {
            qh7 qh7Var3 = this.e3;
            if (qh7Var3 != null && qh7Var3.k.reply_markup.single_use) {
                if (w0) {
                    v1();
                } else {
                    o2(0, 0, true, true);
                }
                cq7.w1(this.U).d4.edit().putInt("answered_" + getTopicKeyString(), this.e3.i1()).commit();
            }
        } else {
            v1();
            Q1(this.O3, true, false);
        }
        y12 y12Var = this.R3;
        if (y12Var != null) {
            y12Var.p(null, true, 0, 0, 0L);
        }
    }

    public final void i2(boolean z, boolean z2) {
        dad dadVar;
        if (!this.M1 || (dadVar = this.V1) == null) {
            this.W1 = false;
            return;
        }
        if (this.W1 == z && z2) {
            return;
        }
        this.W1 = z;
        pm9 pm9Var = this.l1;
        if (pm9Var != null) {
            dadVar.c(Math.round(Math.max(1.0f, (pm9Var.w - pm9Var.s) * pm9Var.r)));
        }
        if (z) {
            cn.r(this.Z1);
        } else if (this.V1.c.hasFocus()) {
            cn.x1(this.V1.c);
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
            ofFloat.addUpdateListener(new oy1(this, (byte) 17));
            this.Y1.setDuration(360L);
            this.Y1.setInterpolator(k93.h);
            this.Y1.start();
        } else {
            x(f);
        }
        T2();
        l lVar = this.G2;
        if (lVar != null) {
            lVar.invalidate();
        }
    }

    public final void i3() {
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

    public final void j(TLRPC.Document document) {
        i57.e0(this.U).c(document, (int) (System.currentTimeMillis() / 1000), true);
        o12 o12Var = this.Y0;
        if (o12Var == null || document == null) {
            return;
        }
        boolean isEmpty = o12Var.m1.isEmpty();
        o12Var.W();
        if (isEmpty) {
            o12Var.X(false);
        }
    }

    public final void j0() {
        if (this.t0 != null || getContext() == null) {
            return;
        }
        qpa qpaVar = new qpa(getContext());
        ImageReceiver imageReceiver = new ImageReceiver(qpaVar);
        qpaVar.a = imageReceiver;
        qpaVar.b = new le0((z6c) null);
        qpaVar.d = new Paint(1);
        Paint paint = new Paint(1);
        qpaVar.e = paint;
        imageReceiver.p0(cn.M(28.0f));
        paint.setStrokeWidth(cn.M(2.0f));
        paint.setStrokeCap(Paint.Cap.ROUND);
        paint.setStyle(Paint.Style.STROKE);
        qpaVar.updateColors();
        qpaVar.setContentDescription(uo6.a0("AccDescrSendAsPeer", null, 2131754770, ""));
        this.t0 = qpaVar;
        qpaVar.setOnClickListener(new sy1(this, (byte) 2));
        this.t0.setVisibility(8);
        this.q2.addView(this.t0, eff.d(36, 36.0f, 83, 4.66f, 4.0f, 4.66f, 4.0f));
    }

    public final ud j1() {
        ud udVar = new ud(getContext());
        Drawable drawable = (Drawable) udVar.b;
        udVar.setBounds(0, 0, drawable.getIntrinsicWidth(), drawable.getIntrinsicHeight());
        cn.h3(new td(udVar, (byte) 2), 160L);
        return udVar;
    }

    public final void j2(boolean z) {
        wx1 wx1Var;
        st3 st3Var;
        byte b = 1;
        boolean z2 = (z || this.v2) && (wx1Var = this.H3) != null && !wx1Var.B() && ((st3Var = this.m1) == null || !st3Var.q()) && !W0();
        if (this.w6 != z2) {
            if (z2) {
                cq7.w1(this.U).U1().b();
            }
            this.w6 = z2;
            ImageView imageView = this.l2;
            imageView.setVisibility(0);
            imageView.animate().alpha(z2 ? 1.0f : 0.0f).scaleX(z2 ? 1.0f : 0.6f).scaleY(z2 ? 1.0f : 0.6f).setInterpolator(k93.h).setDuration(420L).withEndAction(new uy1(this, z2, b)).start();
            if (!z2) {
                ss5 ss5Var = this.Q;
                if (ss5Var != null) {
                    ss5Var.f(true);
                    this.Q = null;
                    return;
                }
                return;
            }
            ud udVar = this.k2;
            Objects.requireNonNull(udVar);
            imageView.postDelayed(new td(udVar, (byte) 1), 220L);
            ss5 ss5Var2 = this.Q;
            if (ss5Var2 != null) {
                ss5Var2.f(true);
                this.Q = null;
            }
            if (cq7.g1().getInt("aihintshown", 0) < 3) {
                ss5 ss5Var3 = new ss5(getContext(), 3);
                this.Q = ss5Var3;
                ss5Var3.r(true);
                this.Q.v(uo6.M0(2131754989, null));
                setHintGlass(this.Q);
                this.Q.q(0.0f, (imageView.getWidth() / 2.0f) + cn.M(4.0f));
                addView(this.Q, eff.d(-1, 200.0f, 48, 0.0f, -196.0f, 0.0f, 0.0f));
                ss5 ss5Var4 = this.Q;
                ss5Var4.u0 = new az1(this, ss5Var3, b);
                ss5Var4.d = 4000L;
                ss5Var4.y();
                cq7.g1().edit().putInt("aihintshown", cq7.g1().getInt("aihintshown", 0) + 1).apply();
            }
        }
    }

    public final void k(TLRPC.Document document) {
        b0();
        o12 o12Var = this.Y0;
        int i = o12Var.g1;
        i57.e0(i).d(0, null, document, (int) (System.currentTimeMillis() / 1000), false);
        boolean isEmpty = o12Var.n1.isEmpty();
        o12Var.n1 = i57.e0(i).k0(0, true);
        f94 f94Var = o12Var.C0;
        if (f94Var != null) {
            f94Var.f();
        }
        if (isEmpty) {
            o12Var.X(false);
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
        return frameLayout.getHeight() - cn.M(44.0f);
    }

    public final void k2(boolean z) {
        if (this.Q2 || this.N0 == null || getWidth() == 0) {
            return;
        }
        u02 u02Var = this.I0;
        Editable text = u02Var != null ? u02Var.getText() : null;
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
        SharedPreferences g1 = cq7.g1();
        if (g1.getInt(sb2, 0) < 2) {
            ss5 ss5Var = this.I6;
            if (ss5Var != null && ss5Var.c0 && this.J6 == z) {
                return;
            }
            byte b2 = 1;
            g1.edit().putInt(sb2, g1.getInt(sb2, 0) + 1).apply();
            this.J6 = z;
            ss5 ss5Var2 = this.I6;
            if (ss5Var2 != null) {
                ss5Var2.f(true);
                this.I6 = null;
            }
            ss5 ss5Var3 = new ss5(getContext(), 3);
            this.I6 = ss5Var3;
            ss5Var3.s(13.0f);
            setHintGlass(ss5Var3);
            ss5Var3.r(true);
            ss5Var3.v(cn.W2(uo6.M0(z ? 2131755005 : 2131755006, null)));
            addView(ss5Var3, eff.d(-1, 200.0f, 48, 0.0f, 0.0f, 0.0f, 0.0f));
            C1(ss5Var3);
            getViewTreeObserver().addOnPreDrawListener(new y(this, ss5Var3, b2));
            ss5Var3.u0 = new az1(this, ss5Var3, b);
            ss5Var3.d = 3500L;
            ss5Var3.y();
        }
    }

    public final void l(ImageView imageView) {
        if (imageView != null) {
            ArrayList arrayList = this.K8;
            if (arrayList.contains(imageView)) {
                return;
            }
            arrayList.add(imageView);
            if (this.J8 && d7c.h1(this.N4)) {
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

    public final void l2() {
        wx1 wx1Var = this.H3;
        if (wx1Var == null || !fh2.V(wx1Var.e)) {
            return;
        }
        b61.b0(wx1Var).f(cq7.w1(this.U).r4.w1.f(), new ky1(this, (byte) 13)).j();
    }

    public final void l3() {
        RectF rectF = this.z8;
        RectF rectF2 = this.y8;
        int[] iArr = this.c8;
        int[] iArr2 = this.d8;
        Bitmap bitmap = this.w8;
        if (bitmap != null) {
            bitmap.recycle();
            this.w8 = null;
        }
        f02 f02Var = this.j1;
        if (f02Var == null || f02Var.getWidth() <= 0 || f02Var.getHeight() <= 0 || !f02Var.isShown()) {
            return;
        }
        try {
            this.w8 = Bitmap.createBitmap(f02Var.getWidth(), f02Var.getHeight(), Bitmap.Config.ARGB_8888);
            f02Var.draw(new Canvas(this.w8));
            f02Var.getLocationInWindow(iArr2);
            getLocationInWindow(iArr);
            rectF2.set(iArr2[0] - iArr[0], iArr2[1] - iArr[1], r7 + f02Var.getWidth(), (iArr2[1] - iArr[1]) + f02Var.getHeight());
            rectF.set(rectF2);
            if (f02Var.a0) {
                f02Var.g(rectF);
                float e = f02Var.e();
                rectF.left = e;
                rectF.right = Math.max(e, f02Var.f());
                rectF.offset(rectF2.left, rectF2.top);
            }
        } catch (Throwable unused) {
            this.w8 = null;
        }
    }

    public final void m(boolean z) {
        wx1 wx1Var;
        if (this.C6 >= 0) {
            ConnectionsManager.getInstance(this.U).cancelRequest(this.C6, true);
            this.C6 = -1;
        }
        e02 e02Var = this.F6;
        if (e02Var != null) {
            cn.r(e02Var);
            this.F6 = null;
        }
        this.D6 = false;
        qd qdVar = this.A6;
        if (qdVar != null) {
            qdVar.e(false);
        }
        o();
        if (!z || (wx1Var = this.H3) == null) {
            return;
        }
        b61.b0(wx1Var).Q(R.raw.error, 36, "Couldn't rewrite the message. It wasn't sent.").j();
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

    public final void m1() {
        m(false);
        u9d u9dVar = this.u1;
        byte b = 1;
        if (u9dVar != null) {
            u9dVar.j("destroy", true);
            x9d x9dVar = u9dVar.h;
            if (x9dVar != null) {
                cn.F2(x9dVar);
                u9dVar.h = null;
            }
            j9d j9dVar = u9dVar.R;
            if (j9dVar != null) {
                cn.F2(j9dVar);
                u9dVar.R = null;
            }
            this.u1 = null;
        }
        if (this.p1) {
            this.p1 = false;
            DictationAsr.t0(this.t1);
        }
        st3 st3Var = this.m1;
        if (st3Var != null) {
            DictationAsr.t0(st3Var.q0);
            st3Var.n();
            av3 av3Var = st3Var.I;
            if (av3Var != null) {
                av3Var.a();
            }
            de2 de2Var = st3Var.e0;
            if (de2Var != null) {
                de2Var.f = null;
            }
            cn.F2(st3Var.s);
            cn.F2(st3Var.w);
            this.m1 = null;
        }
        pm9 pm9Var = this.l1;
        if (pm9Var != null) {
            pm9Var.W = true;
            a1d a1dVar = pm9Var.n;
            if (a1dVar != null) {
                a1dVar.t0(false);
                pm9Var.n.l0();
                pm9Var.n = null;
            }
        }
        if (this.l1 != null && this.T3 != null) {
            i57 e0 = i57.e0(this.U);
            long j = this.I3;
            wx1 wx1Var = this.H3;
            long c = (wx1Var == null || !wx1Var.B4) ? 0L : wx1Var.c();
            pm9 pm9Var2 = this.l1;
            float audioLeft = pm9Var2 == null ? 0.0f : pm9Var2.getAudioLeft();
            pm9 pm9Var3 = this.l1;
            e0.f2(audioLeft, pm9Var3 == null ? 1.0f : pm9Var3.getAudioRight(), j, c);
        }
        this.Q2 = true;
        v28.f(this.U).n(this, v28.n2);
        v28.f(this.U).n(this, v28.q2);
        v28.f(this.U).n(this, v28.r2);
        v28.f(this.U).n(this, v28.o2);
        v28.f(this.U).n(this, v28.d6);
        v28.f(this.U).n(this, v28.g4);
        v28.f(this.U).n(this, v28.p2);
        v28.f(this.U).n(this, v28.m2);
        v28.f(this.U).n(this, v28.s);
        v28.f(this.U).n(this, v28.t2);
        v28.f(this.U).n(this, v28.v2);
        v28.f(this.U).n(this, v28.g2);
        v28.f(this.U).n(this, v28.B0);
        v28.f(this.U).n(this, v28.K);
        v28.f(this.U).n(this, v28.p1);
        v28.f(this.U).n(this, v28.u2);
        v28.f(this.U).n(this, v28.U2);
        v28.f(this.U).n(this, v28.b3);
        v28.f(this.U).n(this, v28.o5);
        v28.f(this.U).n(this, v28.W3);
        v28.e().n(this, v28.r4);
        o12 o12Var = this.Y0;
        if (o12Var != null) {
            o12Var.A();
        }
        gz1 gz1Var = this.L0;
        if (gz1Var != null) {
            cn.r(gz1Var);
            this.L0 = null;
        }
        PowerManager.WakeLock wakeLock = this.i3;
        if (wakeLock != null) {
            try {
                wakeLock.release();
                this.i3 = null;
            } catch (Exception e) {
                rk4.g(e, true);
            }
        }
        if (this.o3 && !this.g1) {
            cn.g3(new p9(this.G3, b));
        }
        j5b j5bVar = this.e2;
        if (j5bVar != null) {
            j5bVar.setDelegate(null);
        }
        k02 k02Var = this.u0;
        if (k02Var != null) {
            k02Var.e = false;
            k02Var.dismiss();
        }
    }

    public boolean m2(Runnable runnable) {
        return false;
    }

    public final void m3(long j) {
        ValueAnimator valueAnimator = this.R7;
        if (valueAnimator != null) {
            valueAnimator.removeAllListeners();
            this.R7.removeAllUpdateListeners();
            this.R7.cancel();
        }
        this.M7 = 1.0f;
        ValueAnimator ofFloat = ValueAnimator.ofFloat(1.0f, 0.0f);
        this.R7 = ofFloat;
        ofFloat.addUpdateListener(new oy1(this, (byte) 0));
        this.R7.setStartDelay(j);
        this.R7.setDuration(this.v8 ? 250L : 200L);
        this.R7.setInterpolator(this.v8 ? k93.j : k93.h);
        this.R7.addListener(new pz1(this, (byte) 14));
        this.R7.start();
    }

    public final long n() {
        wx1 wx1Var = this.H3;
        return wx1Var != null ? wx1Var.a() : this.I3;
    }

    public final void n0() {
        b6 b6Var = this.h1;
        if (b6Var == null || !(b6Var.getLayoutParams() instanceof FrameLayout.LayoutParams)) {
            return;
        }
        FrameLayout.LayoutParams layoutParams = (FrameLayout.LayoutParams) this.h1.getLayoutParams();
        int i = l0() ? 80 : 0;
        if (layoutParams.gravity != i) {
            layoutParams.gravity = i;
            this.h1.setLayoutParams(layoutParams);
        }
    }

    public final void n2() {
        o2(1, 0, true, true);
    }

    public final void n3(boolean z) {
        f02 f02Var = this.j1;
        if (f02Var == null || !(f02Var.getLayoutParams() instanceof FrameLayout.LayoutParams)) {
            return;
        }
        FrameLayout.LayoutParams layoutParams = (FrameLayout.LayoutParams) this.j1.getLayoutParams();
        int M = cn.M((z || this.M1) ? 45.0f : 56.0f);
        int M2 = cn.M((z || this.M1) ? 5.0f : 8.0f);
        if (layoutParams.leftMargin == M && layoutParams.rightMargin == M2) {
            return;
        }
        layoutParams.leftMargin = M;
        layoutParams.rightMargin = M2;
        this.j1.setLayoutParams(layoutParams);
    }

    public final void o() {
        qd qdVar = this.A6;
        if (qdVar == null || !qdVar.d) {
            return;
        }
        qdVar.d = false;
        qdVar.d();
    }

    public final void o0() {
        RecordCircle recordCircle;
        if (this.x3 || ((recordCircle = this.F2) != null && ChatActivityEnterView.this.m5)) {
            this.x3 = false;
            this.a2 = 0L;
            this.G1 = true;
            try {
                K2(2, true);
                this.G1 = false;
                cn.h3(new gz1(this, (byte) 20), 120L);
            } catch (Throwable th) {
                this.G1 = false;
                throw th;
            }
        }
    }

    public final void o1() {
        this.b3 = true;
        u9d u9dVar = this.u1;
        if (u9dVar != null) {
            u9dVar.j("chat paused", true);
        }
        if (l0() && this.x3) {
            p0();
        }
        k02 k02Var = this.u0;
        if (k02Var != null) {
            k02Var.e = false;
            k02Var.dismiss();
        }
        if (this.r3) {
            this.d3 = true;
        }
        gz1 gz1Var = new gz1(this, (byte) 12);
        this.i7 = gz1Var;
        cn.h3(gz1Var, 500L);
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
            rp rpVar = this.C4;
            e02 e02Var = this.P4;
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
                    z();
                    if (this.a1) {
                        this.Y0.getVisibility();
                    }
                    this.Y0.setVisibility(0);
                    this.a1 = true;
                    l12 l12Var = this.z2;
                    if (l12Var == null || l12Var.getVisibility() == 8) {
                        i3 = 0;
                    } else {
                        this.z2.setVisibility(8);
                        this.b1 = false;
                        i3 = this.z2.getMeasuredHeight();
                    }
                    this.Y0.setShowing(true);
                    o12 o12Var = this.Y0;
                    this.g4 = 0;
                    viewGroup = o12Var;
                } else if (i2 == 1) {
                    if (this.b1) {
                        this.z2.getVisibility();
                    }
                    this.b1 = true;
                    o12 o12Var2 = this.Y0;
                    if (o12Var2 == null || o12Var2.getVisibility() == 8) {
                        i4 = 0;
                    } else {
                        this.f2.removeView(this.Y0);
                        this.Y0.setVisibility(8);
                        this.Y0.setShowing(false);
                        this.a1 = false;
                        i4 = this.Y0.getMeasuredHeight();
                    }
                    this.z2.setVisibility(0);
                    l12 l12Var2 = this.z2;
                    this.g4 = 1;
                    cq7.w1(this.U).d4.edit().remove("closed_botkeyboard_" + getTopicKeyString()).apply();
                    i3 = i4;
                    viewGroup = l12Var2;
                } else {
                    i3 = 0;
                    viewGroup = null;
                }
                this.X2 = i2;
                if (this.p3 <= 0) {
                    f = 200.0f;
                    this.p3 = cq7.f1().getInt("kbd_height", cn.M(200.0f));
                } else {
                    f = 200.0f;
                }
                int i5 = this.q3;
                if (i5 <= 0) {
                    i5 = cq7.f1().getInt("kbd_height_land3", cn.M(f));
                    this.q3 = i5;
                }
                Point point = cn.q;
                if (point.x <= point.y) {
                    i5 = this.p3;
                }
                wx1 wx1Var = this.H3;
                if (wx1Var != null && wx1Var.getParentLayout() != null) {
                    i5 -= ((ActionBarLayout) wx1Var.getParentLayout()).u(false);
                }
                if (i2 == 1) {
                    i5 = Math.min(this.z2.getKeyboardHeight(), i5);
                }
                l12 l12Var3 = this.z2;
                if (l12Var3 != null) {
                    l12Var3.setPanelHeight(i5);
                }
                if (viewGroup != null && this.d9 == null) {
                    FrameLayout.LayoutParams layoutParams = (FrameLayout.LayoutParams) viewGroup.getLayoutParams();
                    layoutParams.height = i5;
                    viewGroup.setLayoutParams(layoutParams);
                }
                if (!cn.E) {
                    cn.x1(this.I0);
                }
                j5b j5bVar = this.e2;
                if (j5bVar != null) {
                    this.s3 = i5;
                    j5bVar.requestLayout();
                    U1(true, true);
                    A2(true);
                    r1();
                    if (this.a3 && !this.r3 && i5 != i3 && z) {
                        gz1 gz1Var = new gz1(this, (byte) 3);
                        if (this.w) {
                            this.x = gz1Var;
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
                            this.Z0.addListener(new v5((Object) this, (Object) gz1Var, (byte) 10));
                            cn.h3(e02Var, 50L);
                            rpVar.d();
                        }
                        requestLayout();
                    }
                }
                npd npdVar = this.d9;
                if (npdVar != null) {
                    ((qpd) npdVar).h(i5);
                }
            } else {
                if (this.U0 != null) {
                    U1(false, true);
                }
                this.X2 = -1;
                o12 o12Var3 = this.Y0;
                if (o12Var3 != null) {
                    if (i == 2 && !cn.D && !cn.E) {
                        this.y4 = false;
                        y12 y12Var = this.R3;
                        if (y12Var != null) {
                            y12Var.i(0.0f);
                        }
                        this.f2.removeView(this.Y0);
                        this.Y0 = null;
                    } else if (!this.a3 || this.r3 || this.r4) {
                        y12 y12Var2 = this.R3;
                        if (y12Var2 != null) {
                            y12Var2.i(0.0f);
                        }
                        z5 = false;
                        this.s3 = 0;
                        this.f2.removeView(this.Y0);
                        this.Y0.setVisibility(8);
                        this.Y0.setShowing(false);
                    } else {
                        this.a1 = true;
                        this.g4 = 0;
                        o12Var3.setShowing(false);
                        iz1 iz1Var = new iz1(this, i, z6 ? 1 : 0);
                        if (this.w) {
                            z3 = false;
                            this.x = iz1Var;
                        } else {
                            AnimatorSet animatorSet2 = new AnimatorSet();
                            this.Z0 = animatorSet2;
                            npd npdVar2 = this.d9;
                            o12 o12Var4 = this.Y0;
                            if (npdVar2 != null) {
                                z3 = false;
                                animatorSet2.playTogether(ValueAnimator.ofFloat(o12Var4.getMeasuredHeight()), ValueAnimator.ofFloat(0.0f, 1.0f));
                            } else {
                                z3 = false;
                                animatorSet2.playTogether(ObjectAnimator.ofFloat(o12Var4, (Property<o12, Float>) property, o12Var4.getMeasuredHeight()));
                            }
                            this.Z0.setInterpolator(kb.w);
                            this.Z0.setDuration(250L);
                            rpVar.d();
                            this.Z0.addListener(new v5((Object) this, (Object) iz1Var, (byte) 11));
                        }
                        cn.h3(e02Var, 50L);
                        requestLayout();
                        z5 = z3;
                    }
                    this.a1 = z5;
                }
                l12 l12Var4 = this.z2;
                if (l12Var4 != null && l12Var4.getVisibility() == 0) {
                    if (i != 2 || cn.D || cn.E) {
                        if (this.a3 && !this.r3) {
                            if (this.b1) {
                                this.g4 = 1;
                            }
                            AnimatorSet animatorSet3 = new AnimatorSet();
                            this.Z0 = animatorSet3;
                            npd npdVar3 = this.d9;
                            l12 l12Var5 = this.z2;
                            if (npdVar3 != null) {
                                b = 0;
                                animatorSet3.playTogether(ValueAnimator.ofFloat(l12Var5.getMeasuredHeight()));
                            } else {
                                b = 0;
                                animatorSet3.playTogether(ObjectAnimator.ofFloat(l12Var5, (Property<l12, Float>) property, l12Var5.getMeasuredHeight()));
                            }
                            this.Z0.setInterpolator(kb.w);
                            this.Z0.setDuration(250L);
                            this.Z0.addListener(new nz1(this, i, b));
                            rpVar.d();
                            cn.h3(e02Var, 50L);
                            requestLayout();
                        } else if (!this.c4) {
                            this.z2.setVisibility(8);
                        }
                    }
                    this.b1 = false;
                }
                if (i2 == 1 && this.e3 != null) {
                    cq7.w1(this.U).d4.edit().putInt("closed_botkeyboard_" + getTopicKeyString(), this.e3.i1()).apply();
                }
                A2(true);
                npd npdVar4 = this.d9;
                if (npdVar4 != null) {
                    ((qpd) npdVar4).i(z2);
                }
            }
            if (this.p4 || this.q4) {
                R(true);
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

    public final float o3() {
        return k93.f.getInterpolation(Utilities.i(((SystemClock.uptimeMillis() - this.u8) - 60.0f) / 220.0f, 1.0f, 0.0f));
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void onAttachedToWindow() {
        super.onAttachedToWindow();
        M();
    }

    @Override // android.view.View
    public final void onConfigurationChanged(Configuration configuration) {
        super.onConfigurationChanged(configuration);
        k02 k02Var = this.u0;
        if (k02Var != null) {
            k02Var.e = false;
            k02Var.dismiss();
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
        if (motionEvent.getAction() == 0 && (Y = cn.Y(this, motionEvent.getX(), motionEvent.getY())) != this.P && Y != this.Q) {
            P0();
        }
        return super.onInterceptTouchEvent(motionEvent);
    }

    @Override // android.widget.FrameLayout, android.view.ViewGroup, android.view.View
    public void onLayout(boolean z, int i, int i2, int i3, int i4) {
        s02 s02Var;
        super.onLayout(z, i, i2, i3, i4);
        if (this.T8 == -1 || (s02Var = this.q0) == null) {
            return;
        }
        bi6 bi6Var = (bi6) s02Var.c.getLayoutManager();
        if (bi6Var != null) {
            bi6Var.g1(this.T8, this.U8);
        }
        this.T8 = -1;
    }

    @Override // android.widget.FrameLayout, android.view.View
    public final void onMeasure(int i, int i2) {
        rz1 rz1Var = this.r2;
        int measuredHeight = rz1Var.getMeasuredHeight();
        cs0 cs0Var = this.p0;
        ImageView imageView = this.V0;
        tz1 tz1Var = this.U0;
        int i3 = 0;
        if (cs0Var == null || cs0Var.getTag() == null) {
            qpa qpaVar = this.t0;
            if (qpaVar == null || qpaVar.getVisibility() != 0) {
                ((ViewGroup.MarginLayoutParams) tz1Var.getLayoutParams()).leftMargin = cn.M(3.0f);
                if (imageView != null) {
                    ((ViewGroup.MarginLayoutParams) imageView.getLayoutParams()).leftMargin = cn.M(3.0f);
                }
                u02 u02Var = this.I0;
                if (u02Var != null) {
                    ((ViewGroup.MarginLayoutParams) u02Var.getLayoutParams()).leftMargin = cn.M(50.0f);
                }
                k0a k0aVar = this.u2;
                if (k0aVar != null) {
                    ((ViewGroup.MarginLayoutParams) k0aVar.getLayoutParams()).leftMargin = cn.M(50.0f);
                }
            } else {
                int i4 = this.t0.getLayoutParams().width;
                this.t0.measure(View.MeasureSpec.makeMeasureSpec(i4, TLObject.FLAG_30), View.MeasureSpec.makeMeasureSpec(this.t0.getLayoutParams().height, TLObject.FLAG_30));
                ((ViewGroup.MarginLayoutParams) tz1Var.getLayoutParams()).leftMargin = cn.M(7.0f) + i4;
                if (imageView != null) {
                    ((ViewGroup.MarginLayoutParams) imageView.getLayoutParams()).leftMargin = cn.M(7.0f) + i4;
                }
                u02 u02Var2 = this.I0;
                if (u02Var2 != null) {
                    ((ViewGroup.MarginLayoutParams) u02Var2.getLayoutParams()).leftMargin = cn.M(54.0f) + i4;
                }
                k0a k0aVar2 = this.u2;
                if (k0aVar2 != null) {
                    ((ViewGroup.MarginLayoutParams) k0aVar2.getLayoutParams()).leftMargin = cn.M(54.0f) + i4;
                }
            }
        } else {
            this.p0.measure(i, i2);
            ViewGroup.MarginLayoutParams marginLayoutParams = (ViewGroup.MarginLayoutParams) tz1Var.getLayoutParams();
            int M = cn.M(10.0f);
            cs0 cs0Var2 = this.p0;
            marginLayoutParams.leftMargin = M + (cs0Var2 == null ? 0 : cs0Var2.getMeasuredWidth());
            if (imageView != null) {
                ViewGroup.MarginLayoutParams marginLayoutParams2 = (ViewGroup.MarginLayoutParams) imageView.getLayoutParams();
                int M2 = cn.M(10.0f);
                cs0 cs0Var3 = this.p0;
                marginLayoutParams2.leftMargin = M2 + (cs0Var3 == null ? 0 : cs0Var3.getMeasuredWidth());
            }
            u02 u02Var3 = this.I0;
            if (u02Var3 != null) {
                ViewGroup.MarginLayoutParams marginLayoutParams3 = (ViewGroup.MarginLayoutParams) u02Var3.getLayoutParams();
                int M3 = cn.M(57.0f);
                cs0 cs0Var4 = this.p0;
                marginLayoutParams3.leftMargin = M3 + (cs0Var4 == null ? 0 : cs0Var4.getMeasuredWidth());
            }
            k0a k0aVar3 = this.u2;
            if (k0aVar3 != null) {
                ViewGroup.MarginLayoutParams marginLayoutParams4 = (ViewGroup.MarginLayoutParams) k0aVar3.getLayoutParams();
                int M4 = cn.M(57.0f);
                cs0 cs0Var5 = this.p0;
                marginLayoutParams4.leftMargin = M4 + (cs0Var5 == null ? 0 : cs0Var5.getMeasuredWidth());
            }
        }
        if (W0() && !this.p7) {
            ((ViewGroup.MarginLayoutParams) this.j7.getLayoutParams()).leftMargin = cn.M(48.0f) + ((ViewGroup.MarginLayoutParams) tz1Var.getLayoutParams()).leftMargin;
            u02 u02Var4 = this.I0;
            if (u02Var4 != null) {
                ((ViewGroup.MarginLayoutParams) u02Var4.getLayoutParams()).leftMargin = cn.M(14.0f);
            }
            k0a k0aVar4 = this.u2;
            if (k0aVar4 != null) {
                ((ViewGroup.MarginLayoutParams) k0aVar4.getLayoutParams()).leftMargin = cn.M(6.0f);
            }
        }
        B2();
        super.onMeasure(i, i2);
        by1 by1Var = this.o0;
        if (by1Var != null) {
            cs0 cs0Var6 = this.p0;
            if (cs0Var6 != null) {
                by1Var.setMeasuredButtonWidth(cs0Var6.getMeasuredWidth());
            }
            this.o0.getLayoutParams().height = getMeasuredHeight() - cn.M(2.0f);
            measureChild(this.o0, i, i2);
        }
        T();
        U();
        if (measuredHeight <= 0 || rz1Var.getMeasuredHeight() == measuredHeight) {
            return;
        }
        while (i3 < 2) {
            ImageView imageView2 = i3 == 0 ? this.l2 : this.m2;
            imageView2.setTranslationY((imageView2.getTranslationY() + rz1Var.getMeasuredHeight()) - measuredHeight);
            imageView2.animate().translationY(0.0f).setInterpolator(k93.h).setDuration(420L).start();
            i3++;
        }
        ss5 ss5Var = this.Q;
        if (ss5Var != null) {
            ss5Var.setTranslationY((ss5Var.getTranslationY() + rz1Var.getMeasuredHeight()) - measuredHeight);
            k09.u(this.Q.animate().translationY(0.0f), k93.h, 420L);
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
        f02 f02Var = this.j1;
        if (f02Var != null) {
            ArrayList arrayList = f02Var.w;
            if (f02Var.R.isEmpty()) {
                for (int i5 = 0; i5 < arrayList.size(); i5++) {
                    Bitmap bitmap = (Bitmap) arrayList.get(i5);
                    if (bitmap != null) {
                        bitmap.recycle();
                    }
                }
            }
            f02Var.i0 = -1;
            arrayList.clear();
            h2d h2dVar = f02Var.x;
            if (h2dVar != null) {
                h2dVar.cancel(true);
                f02Var.x = null;
            }
            f02Var.invalidate();
        }
    }

    public final ValueAnimator p(float f) {
        ValueAnimator ofFloat = ValueAnimator.ofFloat(this.B2.a, f);
        ofFloat.addUpdateListener(new oy1(this, (byte) 12));
        return ofFloat;
    }

    public final void p0() {
        u02 u02Var;
        k0();
        st3 st3Var = this.m1;
        if (st3Var != null && st3Var.s0 && st3Var.r == 1) {
            st3Var.w();
        }
        u02 u02Var2 = this.I0;
        if (u02Var2 != null && u02Var2.length() > 0) {
            qz1 qz1Var = this.Q4;
            qz1Var.getClass();
            ChatActivityEnterView chatActivityEnterView = qz1Var.b;
            chatActivityEnterView.h = 1.0f;
            chatActivityEnterView.E2();
            float f = this.E0 ? 0.5f : 1.0f;
            qz1 qz1Var2 = this.S4;
            qz1Var2.getClass();
            ChatActivityEnterView chatActivityEnterView2 = qz1Var2.b;
            chatActivityEnterView2.n = f;
            chatActivityEnterView2.E2();
        }
        this.X6 = this.x3 && (u02Var = this.I0) != null && u02Var.length() > 0;
        try {
            o0();
            this.X6 = false;
            tz1 tz1Var = this.U0;
            if (tz1Var != null) {
                tz1Var.invalidate();
            }
        } catch (Throwable th) {
            this.X6 = false;
            throw th;
        }
    }

    public final void p1() {
        u02 u02Var;
        this.b3 = false;
        if (cq7.g1().getBoolean("design_voice_live_field", true)) {
            long[] jArr = {150, 500, 1200};
            for (int i = 0; i < 3; i++) {
                cn.h3(new gz1(this, (byte) 6), jArr[i]);
            }
        }
        gz1 gz1Var = this.i7;
        if (gz1Var != null) {
            cn.r(gz1Var);
            this.i7 = null;
        }
        if (N0() && C()) {
            return;
        }
        getVisibility();
        if (!this.d3 || org.telegram.ui.ActionBar.e.hasSheets(this.H3)) {
            return;
        }
        this.d3 = false;
        y12 y12Var = this.R3;
        if (y12Var != null) {
            y12Var.I0();
        }
        if (this.J2 == 0 && (u02Var = this.I0) != null) {
            u02Var.requestFocus();
        }
        cn.I3(this.I0);
        if (cn.D || this.r3 || cn.E) {
            return;
        }
        this.c4 = true;
        e02 e02Var = this.j4;
        cn.r(e02Var);
        cn.h3(e02Var, 100L);
    }

    public final void p2() {
        y12 y12Var = this.R3;
        if ((y12Var == null || !y12Var.d()) && im3.y(this.I3)) {
            TLRPC.Chat O0 = cq7.w1(this.V.a).O0(Long.valueOf(-this.I3));
            b61 b0 = b61.b0(this.H3);
            StringBuilder sb = new StringBuilder();
            if (fh2.p(O0)) {
                sb.append(uo6.M0(2131745163, null));
            }
            if (fh2.u(O0)) {
                if (sb.length() > 0) {
                    sb.append(", ");
                }
                sb.append(uo6.M0(2131745160, null));
            }
            if (fh2.t(O0)) {
                if (sb.length() > 0) {
                    sb.append(", ");
                }
                sb.append(uo6.M0(2131745161, null));
            }
            if (fh2.o(O0)) {
                if (sb.length() > 0) {
                    sb.append(", ");
                }
                sb.append(uo6.M0(2131745164, null));
            }
            if (fh2.l(O0)) {
                if (sb.length() > 0) {
                    sb.append(", ");
                }
                sb.append(uo6.M0(2131745165, null));
            }
            if (fh2.v(O0)) {
                if (sb.length() > 0) {
                    sb.append(", ");
                }
                sb.append(uo6.M0(2131745159, null));
            }
            if (fh2.s(O0)) {
                if (sb.length() > 0) {
                    sb.append(", ");
                }
                sb.append(uo6.M0(2131745162, null));
            }
            if (fh2.m(O0)) {
                if (sb.length() > 0) {
                    sb.append(", ");
                }
                sb.append(uo6.M0(2131745166, null));
            }
            b0.G(R.raw.passcode_lock_close, 3, uo6.a0("SendPlainTextRestrictionHint", null, 2131745148, sb.toString())).j();
        }
    }

    public final boolean p3() {
        return this.g1 && this.W2;
    }

    public final ValueAnimator q(boolean z) {
        final float alpha = getSendButtonInternal().getAlpha();
        final float f = z ? 1.0f : 0.0f;
        final float scaleX = getSendButtonInternal().getScaleX();
        final float f2 = z ? 1.0f : 0.1f;
        final float scaleY = getSendButtonInternal().getScaleY();
        final float f3 = z ? 1.0f : 0.1f;
        if (z && alpha < 0.25f && (getSendButtonInternal() instanceof e22) && SystemClock.uptimeMillis() > this.K1) {
            e22 e22Var = (e22) getSendButtonInternal();
            e22Var.t0.f(true, 0.0f);
            e22Var.invalidate();
        }
        ValueAnimator ofFloat = ValueAnimator.ofFloat(0.0f, 1.0f);
        ofFloat.addUpdateListener(new ValueAnimator.AnimatorUpdateListener() { // from class: jz1
            @Override // android.animation.ValueAnimator.AnimatorUpdateListener
            public final void onAnimationUpdate(ValueAnimator valueAnimator) {
                float f4 = ChatActivityEnterView.s9;
                float floatValue = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                ChatActivityEnterView chatActivityEnterView = ChatActivityEnterView.this;
                chatActivityEnterView.getSendButtonInternal().setAlpha(cn.V1(alpha, f, floatValue));
                chatActivityEnterView.getSendButtonInternal().setScaleX(cn.V1(scaleX, f2, floatValue));
                chatActivityEnterView.getSendButtonInternal().setScaleY(cn.V1(scaleY, f3, floatValue));
            }
        });
        return ofFloat;
    }

    public final void q0() {
        if (!this.n1 || this.Q2 || this.x3) {
            return;
        }
        st3 st3Var = this.m1;
        if (st3Var == null || !st3Var.q()) {
            if ((this.D0 && !this.o9 && b6f.a(getContext())) != this.o1) {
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
    public final boolean q1(View view) {
        TLRPC.User user;
        int measuredHeight;
        u02 u02Var;
        uh7 uh7Var;
        sh7 sh7Var;
        ArrayList arrayList;
        z6c z6cVar;
        byte b;
        s sVar;
        boolean z;
        uh7 uh7Var2;
        e22 s;
        d76 d76Var;
        boolean z2;
        boolean z3;
        boolean z4;
        String str;
        ArrayList arrayList2;
        u02 u02Var2;
        byte b2 = 0;
        if (!d()) {
            byte b3 = 5;
            wx1 wx1Var = this.H3;
            if ((wx1Var == null || wx1Var.k4 != 5) && !this.i9.f) {
                boolean z5 = this.n6;
                c02 c02Var = this.N0;
                z6c z6cVar2 = this.N4;
                byte b4 = 1;
                if (z5 || !(((u02Var = this.I0) != null && !TextUtils.isEmpty(u02Var.getText())) || wx1Var == null || (uh7Var = wx1Var.B5) == null || (sh7Var = uh7Var.b) == null || (arrayList = sh7Var.e) == null || arrayList.isEmpty())) {
                    boolean z6 = wx1Var != null && lvc.D(wx1Var.j());
                    if (this.S0 == null) {
                        ActionBarPopupWindow$ActionBarPopupWindowLayout actionBarPopupWindow$ActionBarPopupWindowLayout = new ActionBarPopupWindow$ActionBarPopupWindowLayout(this.G3, z6cVar2);
                        this.S0 = actionBarPopupWindow$ActionBarPopupWindowLayout;
                        actionBarPopupWindow$ActionBarPopupWindowLayout.setAnimationEnabled(false);
                        this.S0.setOnTouchListener(new o02(this));
                        this.S0.setDispatchKeyEventListener(new hz1(this));
                        this.S0.setShownFromBottom(false);
                        boolean z7 = wx1Var != null && wx1Var.S4();
                        boolean z8 = !z6 && (this.K0 <= 0 || d());
                        if (z7) {
                            boolean z10 = !z8;
                            c8 c8Var = new c8(0, this.N4, getContext(), true, z10);
                            this.s6 = c8Var;
                            if (z6) {
                                c8Var.k(uo6.M0(2131745070, null), R.drawable.msg_calendar2, null);
                            } else {
                                c8Var.k(uo6.M0(2131745421, null), R.drawable.msg_calendar2, null);
                            }
                            this.s6.setMinimumWidth(cn.M(196.0f));
                            this.s6.setOnClickListener(new sy1(this, (byte) 13));
                            this.S0.a(this.s6, eff.o(-1, 44));
                            boolean z11 = xwa.a;
                            SharedPreferences.Editor edit = cq7.g1().edit();
                            edit.putInt("scheduledHintShows", 3);
                            edit.apply();
                            if (!z6 && this.I3 > 0) {
                                c8 c8Var2 = new c8(0, this.N4, getContext(), true, z10);
                                this.c = c8Var2;
                                c8Var2.k(uo6.M0(2131745142, null), R.drawable.msg_online, null);
                                this.c.setMinimumWidth(cn.M(196.0f));
                                this.c.setOnClickListener(new sy1(this, (byte) 14));
                                this.S0.a(this.c, eff.o(-1, 44));
                            }
                        }
                        if (z8) {
                            c8 c8Var3 = new c8(0, this.N4, getContext(), !z7, true);
                            user = null;
                            c8Var3.k(uo6.M0(2131745139, null), R.drawable.input_notify_off, null);
                            c8Var3.setMinimumWidth(cn.M(196.0f));
                            c8Var3.setOnClickListener(new sy1(this, (byte) 15));
                            this.S0.a(c8Var3, eff.o(-1, 44));
                        } else {
                            user = null;
                        }
                        p02 p02Var = new p02(this, this.S0);
                        this.R0 = p02Var;
                        p02Var.b = false;
                        p02Var.setAnimationStyle(R.style.PopupContextAnimation2);
                        this.R0.setOutsideTouchable(true);
                        this.R0.setClippingEnabled(true);
                        this.R0.setInputMethodMode(2);
                        this.R0.setSoftInputMode(0);
                        this.R0.getContentView().setFocusableInTouchMode(true);
                        boolean z12 = xwa.a;
                        SharedPreferences.Editor edit2 = cq7.g1().edit();
                        edit2.putInt("scheduledOrNoSoundHintShows", 3);
                        edit2.apply();
                        y12 y12Var = this.R3;
                        if (y12Var != null) {
                            y12Var.y1();
                        }
                    } else {
                        user = null;
                    }
                    c8 c8Var4 = this.s6;
                    if (c8Var4 != null) {
                        c8Var4.setVisibility(this.S ? 8 : 0);
                    }
                    if (this.c != null) {
                        TLRPC.User j = wx1Var == null ? user : wx1Var.j();
                        if (j != null && !j.bot) {
                            TLRPC.UserStatus userStatus = j.status;
                            if (!(userStatus instanceof TLRPC.TL_userStatusEmpty) && !(userStatus instanceof TLRPC.TL_userStatusOnline) && !(userStatus instanceof TLRPC.TL_userStatusRecently) && !(userStatus instanceof TLRPC.TL_userStatusLastMonth) && !(userStatus instanceof TLRPC.TL_userStatusLastWeek)) {
                                this.c.setVisibility(0);
                            }
                        }
                        this.c.setVisibility(8);
                    }
                    this.S0.setupRadialSelectors(M0(d7c.C5));
                    this.S0.measure(View.MeasureSpec.makeMeasureSpec(cn.M(1000.0f), TLObject.FLAG_31), View.MeasureSpec.makeMeasureSpec(cn.M(1000.0f), TLObject.FLAG_31));
                    this.R0.setFocusable(true);
                    int[] iArr = this.F3;
                    view.getLocationInWindow(iArr);
                    if (this.r3) {
                        int measuredHeight2 = getMeasuredHeight();
                        View view2 = this.y2;
                        if (measuredHeight2 > cn.M((view2 == null || view2.getVisibility() != 0) ? 58.0f : 102.0f)) {
                            measuredHeight = view.getMeasuredHeight() + iArr[1];
                            this.R0.showAtLocation(view, 51, cn.M(8.0f) + ((view.getMeasuredWidth() + iArr[0]) - this.S0.getMeasuredWidth()), measuredHeight);
                            this.R0.b();
                            c02Var.invalidate();
                            view.performHapticFeedback(3, 2);
                            return true;
                        }
                    }
                    measuredHeight = (iArr[1] - this.S0.getMeasuredHeight()) - cn.M(2.0f);
                    this.R0.showAtLocation(view, 51, cn.M(8.0f) + ((view.getMeasuredWidth() + iArr[0]) - this.S0.getMeasuredWidth()), measuredHeight);
                    this.R0.b();
                    c02Var.invalidate();
                    view.performHapticFeedback(3, 2);
                    return true;
                }
                qj7 qj7Var = this.P0;
                if (qj7Var != null) {
                    qj7Var.f(false);
                }
                cn.r(this.r6);
                r02 r02Var = new r02(this, getContext(), z6cVar2, b2);
                this.P0 = r02Var;
                r02Var.setOnDismissListener(new cz1(this, b4));
                boolean z13 = (this.V3 == null && ((u02Var2 = this.I0) == null || TextUtils.isEmpty(u02Var2.getText()))) ? false : true;
                ArrayList arrayList3 = new ArrayList();
                if (this.w2 != null) {
                    TLRPC.TL_message tL_message = new TLRPC.TL_message();
                    tL_message.id = 0;
                    tL_message.out = true;
                    b = 16;
                    tL_message.peer_id = cq7.w1(this.U).C1(this.I3);
                    z6cVar = z6cVar2;
                    tL_message.from_id = cq7.w1(this.U).C1(yuc.h(this.U).e());
                    tL_message.rich_message = this.w2;
                    qh7 qh7Var = new qh7(this.U, tL_message, false, true);
                    qh7 qh7Var2 = this.L3;
                    if (qh7Var2 != null && !qh7Var2.p) {
                        qh7Var.C = qh7Var2;
                    }
                    qh7Var.c3 = Boolean.TRUE;
                    qh7Var.o0(null);
                    qh7Var.w1 = true;
                    qh7Var.B0 = true;
                    arrayList3.add(qh7Var);
                } else {
                    z6cVar = z6cVar2;
                    b = 16;
                    if (this.T3 != null) {
                        TLRPC.TL_message tL_message2 = new TLRPC.TL_message();
                        tL_message2.id = 0;
                        tL_message2.out = true;
                        tL_message2.peer_id = cq7.w1(this.U).C1(this.I3);
                        tL_message2.from_id = cq7.w1(this.U).C1(yuc.h(this.U).e());
                        TLRPC.TL_messageMediaDocument tL_messageMediaDocument = new TLRPC.TL_messageMediaDocument();
                        tL_message2.media = tL_messageMediaDocument;
                        tL_messageMediaDocument.voice = true;
                        tL_messageMediaDocument.document = this.T3;
                        tL_message2.send_state = 1;
                        tL_message2.attachPath = this.U3;
                        qh7 qh7Var3 = new qh7(this.U, tL_message2, false, true);
                        qh7 qh7Var4 = this.L3;
                        if (qh7Var4 != null && !qh7Var4.p) {
                            qh7Var3.C = qh7Var4;
                        }
                        qh7Var3.c3 = Boolean.TRUE;
                        qh7Var3.o0(null);
                        qh7Var3.w1 = true;
                        qh7Var3.B0 = true;
                        arrayList3.add(qh7Var3);
                    } else if (z13) {
                        TLRPC.TL_message tL_message3 = new TLRPC.TL_message();
                        tL_message3.id = 0;
                        tL_message3.out = true;
                        tL_message3.peer_id = cq7.w1(this.U).C1(this.I3);
                        tL_message3.from_id = cq7.w1(this.U).C1(yuc.h(this.U).e());
                        u02 u02Var3 = this.I0;
                        CharSequence[] charSequenceArr = {new SpannableStringBuilder(u02Var3 == null ? "" : u02Var3.getTextToUse())};
                        qh7.d(charSequenceArr[0], true);
                        tL_message3.entities.addAll(i57.e0(this.U).Z(charSequenceArr, true, true));
                        tL_message3.message = charSequenceArr[0].toString();
                        qh7 qh7Var5 = this.L3;
                        if (qh7Var5 != null && !qh7Var5.p) {
                            TLRPC.TL_messageReplyHeader tL_messageReplyHeader = new TLRPC.TL_messageReplyHeader();
                            qh7 qh7Var6 = this.M3;
                            if (qh7Var6 != null) {
                                tL_messageReplyHeader.flags |= 2;
                                tL_messageReplyHeader.reply_to_top_id = qh7Var6.i1();
                            }
                            tL_messageReplyHeader.flags |= 16;
                            tL_messageReplyHeader.reply_to_msg_id = this.L3.i1();
                            tL_message3.reply_to = tL_messageReplyHeader;
                        }
                        if (this.P3 != null) {
                            TLRPC.TL_messageMediaWebPage tL_messageMediaWebPage = new TLRPC.TL_messageMediaWebPage();
                            tL_messageMediaWebPage.webpage = this.P3;
                            if (wx1Var != null && (uh7Var2 = wx1Var.B5) != null && uh7Var2.o) {
                                boolean z14 = uh7Var2.q;
                                tL_messageMediaWebPage.force_small_media = z14;
                                tL_messageMediaWebPage.force_large_media = !z14;
                                tL_message3.invert_media = uh7Var2.r;
                            }
                            tL_message3.media = tL_messageMediaWebPage;
                        }
                        qh7 qh7Var7 = new qh7(this.U, tL_message3, false, false);
                        qh7 qh7Var8 = this.L3;
                        if (qh7Var8 != null && !qh7Var8.p) {
                            qh7Var7.C = qh7Var8;
                        }
                        qh7Var7.B0 = true;
                        qh7Var7.c3 = Boolean.TRUE;
                        qh7Var7.D = 0;
                        qh7Var7.o0(null);
                        qh7Var7.w1 = true;
                        arrayList3.add(qh7Var7);
                    } else if (wx1Var != null && (sVar = wx1Var.u3) != null && sVar.getTextureView() != null) {
                        qj7 qj7Var2 = this.P0;
                        TextureView textureView = wx1Var.u3.getTextureView();
                        qj7Var2.getClass();
                        if (textureView != null) {
                            qj7Var2.o0 = new RectF();
                            int[] iArr2 = new int[2];
                            textureView.getLocationOnScreen(iArr2);
                            qj7Var2.o0.set(iArr2[0], iArr2[1], textureView.getWidth() + r10, textureView.getHeight() + iArr2[1]);
                        }
                        z = true;
                        this.P0.r(arrayList3);
                        if (z13 && this.T3 == null) {
                            qj7 qj7Var3 = this.P0;
                            u02 u02Var4 = this.I0;
                            c cVar = new c(this, (byte) 26);
                            kz1 kz1Var = new kz1(this, b2);
                            qj7Var3.V = u02Var4;
                            qj7Var3.X = cVar;
                            qj7Var3.Y = kz1Var;
                        }
                        s = this.P0.s(c02Var, true, new x6(b4, this, z13));
                        if (s != null && this.A6 != null && z13 && this.T3 == null && sd.b(this.U, n()) != null) {
                            qd qdVar = this.A6;
                            s.k0 = qdVar;
                            arrayList2 = qdVar.Q;
                            if (!arrayList2.contains(s)) {
                                arrayList2.add(s);
                            }
                            s.invalidate();
                            this.P0.setOnDismissListener(new yg(this, this.A6, s, b3));
                        }
                        if ((!z13 || z) && this.I3 >= 0) {
                            this.P0.a(wx1Var);
                            this.P0.p(this.G8);
                        }
                        d76 I = d76.I(this, z6cVar, c02Var);
                        if (wx1Var == null && !wx1Var.B() && !this.n6 && n() != 0 && sd.b(this.U, n()) != null) {
                            I.a(0, j1(), uo6.M0(2131755004, null), null, d7c.z8, d7c.y8, new gz1(this, (byte) 17));
                            z2 = true;
                            d76Var = I;
                        } else if (G()) {
                            d76Var = I;
                            z2 = false;
                        } else {
                            I.a(0, j1(), uo6.M0(2131754948, null), null, d7c.z8, d7c.y8, new gz1(this, (byte) 13));
                            d76Var = I;
                            z2 = true;
                        }
                        z3 = wx1Var == null && lvc.D(wx1Var.j());
                        z4 = wx1Var == null && wx1Var.S4();
                        if (!z3 || (this.K0 > 0 && !d())) {
                            b4 = 0;
                        }
                        if (z2 && (z4 || b4 != 0 || (wx1Var != null && this.R3 != null && fh2.p0(wx1Var.e)))) {
                            d76Var.k();
                        }
                        if (z4) {
                            d76Var.b(R.drawable.msg_calendar2, uo6.M0(z3 ? 2131745070 : 2131745421, null), new gz1(this, (byte) 14), false);
                            if (!z3 && this.I3 > 0) {
                                d76Var.b(R.drawable.msg_online, uo6.M0(2131745142, null), new gz1(this, (byte) 15), false);
                                this.c = d76Var.B();
                            }
                        }
                        if (wx1Var == null && this.R3 != null && fh2.p0(wx1Var.e)) {
                            str = null;
                            d76Var.b(R.drawable.input_suggest_paid_24, uo6.M0(2131746635, null), new gz1(this, b), false);
                        } else {
                            str = null;
                        }
                        if (b4 != 0) {
                            d76Var.b(R.drawable.input_notify_off, uo6.M0(2131745139, str), new uy1(this, z13, (byte) 3), false);
                        }
                        d76Var.b0();
                        if (this.c != null) {
                            TLRPC.User j2 = wx1Var == null ? null : wx1Var.j();
                            if (j2 != null && !j2.bot) {
                                TLRPC.UserStatus userStatus2 = j2.status;
                                if (!(userStatus2 instanceof TLRPC.TL_userStatusEmpty) && !(userStatus2 instanceof TLRPC.TL_userStatusOnline) && !(userStatus2 instanceof TLRPC.TL_userStatusRecently) && !(userStatus2 instanceof TLRPC.TL_userStatusLastMonth) && !(userStatus2 instanceof TLRPC.TL_userStatusLastWeek)) {
                                    this.c.setVisibility(0);
                                }
                            }
                            this.c.setVisibility(8);
                        }
                        this.P0.q(d76Var);
                        this.P0.show();
                        view.performHapticFeedback(3, 2);
                        return false;
                    }
                }
                z = false;
                this.P0.r(arrayList3);
                if (z13) {
                    qj7 qj7Var32 = this.P0;
                    u02 u02Var42 = this.I0;
                    c cVar2 = new c(this, (byte) 26);
                    kz1 kz1Var2 = new kz1(this, b2);
                    qj7Var32.V = u02Var42;
                    qj7Var32.X = cVar2;
                    qj7Var32.Y = kz1Var2;
                }
                s = this.P0.s(c02Var, true, new x6(b4, this, z13));
                if (s != null) {
                    qd qdVar2 = this.A6;
                    s.k0 = qdVar2;
                    arrayList2 = qdVar2.Q;
                    if (!arrayList2.contains(s)) {
                    }
                    s.invalidate();
                    this.P0.setOnDismissListener(new yg(this, this.A6, s, b3));
                }
                if (!z13) {
                }
                this.P0.a(wx1Var);
                this.P0.p(this.G8);
                d76 I2 = d76.I(this, z6cVar, c02Var);
                if (wx1Var == null) {
                }
                if (G()) {
                }
                if (wx1Var == null) {
                }
                if (wx1Var == null) {
                }
                if (!z3) {
                }
                b4 = 0;
                if (z2) {
                    d76Var.k();
                }
                if (z4) {
                }
                if (wx1Var == null) {
                }
                str = null;
                if (b4 != 0) {
                }
                d76Var.b0();
                if (this.c != null) {
                }
                this.P0.q(d76Var);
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
        wx1 wx1Var;
        st3 st3Var = this.m1;
        boolean z2 = true;
        boolean z3 = st3Var != null && st3Var.q();
        if (!z3 && ((this.v2 || z) && (wx1Var = this.H3) != null && !wx1Var.B() && this.R2 == null)) {
            cq7.w1(this.U);
            boolean z4 = e41.a;
        }
        z2 = false;
        if (this.x6 == z2) {
            return;
        }
        this.x6 = z2;
        ImageView imageView = this.m2;
        imageView.setVisibility(0);
        imageView.animate().alpha(z2 ? 1.0f : 0.0f).scaleX(z2 ? 1.0f : z3 ? 0.85f : 0.6f).scaleY(z2 ? 1.0f : z3 ? 0.85f : 0.6f).setInterpolator(k93.h).setDuration((z3 || this.y6) ? 150L : 420L).withEndAction(new uy1(this, z2, (byte) 2)).start();
    }

    public final long q3(String str, Runnable runnable) {
        long j;
        hr1 hr1Var;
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
                    hr1Var = new hr1(this, str, runnable, (byte) 6);
                    if (j <= 0 || runnable == null) {
                        cn.h3(hr1Var, j);
                        return j;
                    }
                    hr1Var.run();
                    return j;
                }
            }
            I();
            hr1Var = new hr1(this, str, runnable, (byte) 6);
            if (j <= 0) {
            }
            cn.h3(hr1Var, j);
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

    public final void r() {
        float min;
        yi9 yi9Var = this.k1;
        if (yi9Var == null || yi9Var.getAnimatedDrawable() != this.G5) {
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
            float M = cn.M(12.0f);
            this.k1.setPivotX(r5.getWidth() / 2.0f);
            this.k1.setPivotY((r5.getHeight() / 2.0f) + M);
            this.k1.setRotation(f4);
            if (this.l1 != null) {
                double radians = Math.toRadians(f4);
                float M2 = M + cn.M(3.0f);
                pm9 pm9Var = this.l1;
                float sin = ((float) Math.sin(radians)) * M2;
                float cos = (1.0f - ((float) Math.cos(radians))) * M2;
                ceb cebVar = pm9Var.L0;
                cebVar.S = sin;
                cebVar.T = cos;
                pm9Var.invalidate();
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
            ofFloat.addUpdateListener(new oy1(this, (byte) 14));
            this.V6.setDuration(220L);
            this.V6.setInterpolator(k93.g);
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

    public final void r1() {
        int height = this.e2.getHeight();
        if (!this.r3) {
            height -= this.s3;
        }
        y12 y12Var = this.R3;
        if (y12Var != null) {
            y12Var.l1(height);
        }
        if (this.y2 != null) {
            int currentActionBarHeight = org.telegram.ui.ActionBar.a.getCurrentActionBarHeight() + cn.M(72.0f);
            boolean z = this.Z3;
            ep0 ep0Var = this.g9;
            if (height < currentActionBarHeight) {
                if (z) {
                    this.Z3 = false;
                    if (this.Y3) {
                        ep0Var.a(false, false);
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
                ep0Var.a(true, false);
            }
        }
    }

    public final boolean r2() {
        ImageView imageView;
        if (this.R != null || (imageView = this.o2) == null || imageView.getVisibility() != 0 || cq7.g1().getInt("channelsuggesthint2", 0) >= 2) {
            return false;
        }
        ss5 ss5Var = new ss5(getContext(), 3);
        this.R = ss5Var;
        ss5Var.s(13.0f);
        setHintGlass(this.R);
        this.R.r(true);
        this.R.v(uo6.a0(null, null, 2131743871, nx4.h(this.U, this.I3)));
        this.R.setPadding(cn.M(12.0f), 0, cn.M(12.0f), 0);
        this.R.q(1.0f, -((getWidth() - cn.M(12.0f)) - ((this.o2.getMeasuredWidth() / 2.0f) + (this.o2.getX() + (this.h2.getX() + this.q2.getX())))));
        addView(this.R, eff.d(-1, 200.0f, 48, 0.0f, -192.0f, 0.0f, 0.0f));
        ss5 ss5Var2 = this.R;
        ss5Var2.u0 = new gz1(this, (byte) 5);
        ss5Var2.d = 8000L;
        ss5Var2.y();
        cq7.g1().edit().putInt("channelsuggesthint2", cq7.g1().getInt("channelsuggesthint2", 0) + 1).apply();
        return true;
    }

    public final void r3() {
        vu3 vu3Var;
        if (this.u1 == null || this.S || im3.B(this.I3)) {
            return;
        }
        j17 j17Var = new j17();
        u9d u9dVar = this.u1;
        fj2 fj2Var = new fj2(j17Var, (byte) 15);
        if (u9dVar.Q && u9dVar.c == 2) {
            if (u9dVar.L != null) {
                u9dVar.h(true);
            }
            if (cq7.g1().getBoolean("voice_field_save_text", true)) {
                n7 n7Var = u9dVar.e0;
                if (n7Var == null && u9dVar.m0 == null && (vu3Var = u9dVar.f) != null) {
                    u9dVar.f = null;
                    if (gqf.a == u9dVar) {
                        gqf.a = null;
                    }
                    jt3 jt3Var = u9dVar.d;
                    if (jt3Var != null) {
                        jt3Var.d();
                    }
                    u9dVar.K = vu3Var;
                    u9dVar.L = fj2Var;
                    vu3Var.p();
                    cn.h3(u9dVar.M, 1200L);
                    rk4.b("VoiceLive: field: sent while listening, waiting for the last words");
                } else {
                    fj2Var.a(u9dVar.n(0L, -1L, (n7Var == null || n7Var.getText() == null) ? u9dVar.n : u9dVar.e0.getText().toString()));
                }
            } else {
                fj2Var.a(null);
            }
            MediaController.x().L1 = j17Var;
        }
    }

    public final boolean s0() {
        st3 st3Var;
        u02 u02Var;
        if (this.c7) {
            return true;
        }
        if (!this.o1 || (st3Var = this.m1) == null || !st3Var.r() || this.x3) {
            return false;
        }
        return (!this.m1.s() || this.m1.r == 2) && (u02Var = this.I0) != null && u02Var.length() > 0;
    }

    public final void s1() {
        cq7.g1().edit().putInt("aihintshown", 3).apply();
        cq7.w1(this.U).U1().b();
        wx1 wx1Var = this.H3;
        long a = wx1Var != null ? wx1Var.a() : this.I3;
        if (!this.v2) {
            u02 u02Var = this.I0;
            if (u02Var == null) {
                return;
            }
            t1(u02Var.getText(), new kz1(this, (byte) 2));
            return;
        }
        if (this.w2 != null) {
            a1 a1Var = new a1(getContext(), this.N4);
            a1Var.k1(this.w2);
            a1Var.e2 = new kz1(this, (byte) 1);
            lz1 lz1Var = new lz1(this, a, (byte) 0);
            a1Var.f2 = a;
            a1Var.i2 = lz1Var;
            a1Var.show();
        }
    }

    public final void s2(boolean z, boolean z2) {
        if (this.y2 == null || this.X3 || getVisibility() != 0) {
            rz1 rz1Var = this.i1;
            if ((rz1Var == null || rz1Var.getVisibility() != 0) && !this.z3 && this.N3 == null && this.L3 == null) {
                u1();
                return;
            }
            return;
        }
        rz1 rz1Var2 = this.i1;
        boolean z3 = (rz1Var2 == null || rz1Var2.getVisibility() != 0) && !this.z3 && this.N3 == null && (this.f3 == null || this.R2 != null);
        if (!z2 && z && z3 && !this.r3 && !Z0()) {
            u1();
            gz1 gz1Var = this.c0;
            if (gz1Var != null) {
                cn.r(gz1Var);
            }
            gz1 gz1Var2 = new gz1(this, (byte) 21);
            this.c0 = gz1Var2;
            cn.h3(gz1Var2, 200L);
            return;
        }
        this.Y3 = true;
        this.X3 = true;
        if (this.Z3) {
            this.g9.a(true, z);
            if (z3) {
                u02 u02Var = this.I0;
                if (u02Var != null) {
                    u02Var.requestFocus();
                }
                u1();
            }
        }
    }

    public final boolean s3() {
        u02 u02Var;
        if (this.S6) {
            return true;
        }
        if (this.v1 && ((u02Var = this.I0) == null || u02Var.length() == 0)) {
            this.v1 = false;
        }
        return this.v1;
    }

    public void setAdjustPanLayoutHelper(kb kbVar) {
        this.b0 = kbVar;
    }

    public void setAnimatedTop(int i) {
        this.L2 = i;
    }

    public void setBotInfo(jv6 jv6Var) {
        O1(jv6Var, true);
    }

    public void setBotWebViewButtonOffsetX(float f) {
        this.U0.setTranslationX(f);
        if (this.I0 != null) {
            this.K = f;
            I2();
        }
        this.j2.setTranslationX(this.H + this.y + f);
        this.f1.setTranslationX(f);
        vz1 vz1Var = this.p2;
        if (vz1Var != null) {
            vz1Var.setTranslationX(f);
        }
    }

    public void setButtons(qh7 qh7Var) {
        Q1(qh7Var, true, true);
    }

    public void setCaption(String str) {
        u02 u02Var = this.I0;
        if (u02Var != null) {
            u02Var.setCaption(str);
            R(true);
        }
    }

    public void setChatInfo(TLRPC.ChatFull chatFull) {
        this.V2 = chatFull;
        o12 o12Var = this.Y0;
        if (o12Var != null) {
            o12Var.setChatInfo(chatFull);
        }
        f22 f22Var = this.J0;
        if (f22Var != null) {
            f22Var.b = chatFull != null && chatFull.boosts_unrestrict > 0;
            f22Var.invalidate();
        }
        if (fh2.i0(chatFull)) {
            return;
        }
        setSlowModeTimer(chatFull.slowmode_next_send_date);
    }

    public void setComposeShadowAlpha(float f) {
        this.p6 = f;
        invalidate();
    }

    public void setCustomWindowView(View view) {
        this.v6 = view;
        this.I0.setWindowView(view);
    }

    public void setDelegate(y12 y12Var) {
        this.R3 = y12Var;
    }

    public void setEditingBusinessLink(TL_account.TL_businessChatLink tL_businessChatLink) {
        String str;
        this.T2 = tL_businessChatLink;
        F2(false);
        if (this.T2 != null) {
            a0(true);
            this.x2.setOnClickListener(new sy1(this, (byte) 6));
            this.x2.setContentDescription(uo6.M0(2131751277, null));
            this.x2.setVisibility(0);
            this.x2.setScaleX(0.1f);
            this.x2.setScaleY(0.1f);
            this.x2.setAlpha(0.0f);
            this.x2.animate().alpha(1.0f).scaleX(1.0f).scaleY(1.0f).setDuration(150L).setInterpolator(k93.f).start();
            this.g0 = cq7.w1(this.V.a).x1();
            u02 u02Var = this.I0;
            TextPaint paint = u02Var != null ? u02Var.getPaint() : null;
            if (paint == null) {
                paint = new TextPaint();
                paint.setTextSize(cn.M(18.0f));
            }
            Paint.FontMetricsInt fontMetricsInt = paint.getFontMetricsInt();
            ArrayList<TLRPC.MessageEntity> arrayList = this.T2.entities;
            if (arrayList == null || (str = tL_businessChatLink.message) == null) {
                String str2 = tL_businessChatLink.message;
                if (str2 != null) {
                    setFieldText(str2);
                }
            } else {
                setFieldText(s(arrayList, str, fontMetricsInt));
            }
            this.U2 = E();
            M1(false, false, false);
            getSendButtonInternal().setVisibility(8);
            setSlowModeButtonVisible(false);
            this.T0.setVisibility(8);
            this.d1.setVisibility(8);
            r7c r7cVar = this.h2;
            if (r7cVar != null) {
                r7cVar.setVisibility(8);
            }
            vz1 vz1Var = this.j2;
            if (vz1Var != null) {
                this.n2 = 0.0f;
                vz1Var.setAlpha(0.0f);
                vz1Var.setScaleX(0.5f);
                vz1Var.setScaleY(0.5f);
            }
            this.s2.setVisibility(8);
            d02 d02Var = this.B2;
            if (d02Var != null) {
                d02Var.setVisibility(8);
            }
        }
    }

    public void setEffectId(long j) {
        this.G8 = j;
        c02 c02Var = this.N0;
        if (c02Var != null) {
            c02Var.setEffect(j);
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
            ky1 ky1Var = new ky1(this, (byte) 29);
            this.K2 = ky1Var;
            cn.h3(ky1Var, 600L);
            return;
        }
        u02 u02Var = this.I0;
        if (u02Var == null || !u02Var.isFocused()) {
            return;
        }
        if (!this.r3 || this.b3) {
            this.I0.clearFocus();
        }
    }

    @Override // ayb
    public void setFieldText(CharSequence charSequence) {
        W1(charSequence, false);
    }

    public void setInAppInsetsController(npd npdVar) {
        this.d9 = npdVar;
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
            onLongClickListener = new qy1(this, (byte) 1);
        }
        this.N0.setOnLongClickListener(onLongClickListener);
    }

    public void setOverrideHint(CharSequence charSequence) {
        c2(charSequence, false);
    }

    public void setOverrideKeyboardAnimation(boolean z) {
        this.w = z;
    }

    public void setRichDraftPreview(TL_iv.RichMessage richMessage) {
        if (this.u2 == null) {
            return;
        }
        cq7.w1(this.U);
        boolean z = e41.a;
        this.w2 = richMessage;
        M2();
    }

    public void setRoundVideoUiFrameClockActive(boolean z) {
        if (this.b2 != z) {
            this.b2 = z;
            h22 h22Var = this.c1;
            if (h22Var != null) {
                h22Var.setExternalFrameClock(z);
            }
            d22 d22Var = this.d2;
            if (d22Var != null) {
                d22Var.f = z;
                System.currentTimeMillis();
                d22Var.h = -1L;
                d22Var.invalidate();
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
        u02 u02Var = this.I0;
        if (u02Var == null) {
            return;
        }
        u02Var.setSelection(i, u02Var.length());
    }

    public void setSideButtonsForAttach(z22 z22Var) {
        r7c r7cVar;
        z22 z22Var2 = this.e9;
        if (z22Var2 != z22Var) {
            if (z22Var2 != null) {
                z22Var2.e(0, false, true);
            }
            this.e9 = z22Var;
            vz1 vz1Var = this.j2;
            if (vz1Var == null || (r7cVar = this.h2) == null || r7cVar.getVisibility() == 0) {
                return;
            }
            boolean z = z22Var != null && X0();
            boolean z2 = (z22Var == null || z) ? false : true;
            if (z22Var != null) {
                z22Var.e(0, z && !s3(), true);
            }
            ViewPropertyAnimator viewPropertyAnimator = this.i2;
            if (viewPropertyAnimator != null) {
                viewPropertyAnimator.cancel();
            }
            ViewPropertyAnimator animate = vz1Var.animate();
            float f = z2 ? 1.0f : 0.0f;
            this.n2 = f;
            ViewPropertyAnimator duration = animate.alpha(f).scaleX(z2 ? 1.0f : 0.5f).scaleY(z2 ? 1.0f : 0.5f).setInterpolator(k93.h).setDuration(320L);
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
        if (measuredWidth > cn.M(140.0f)) {
            measuredWidth = cn.M(140.0f);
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
                this.N5 = pl4.z(1.0f, (float) Math.exp((-j2) / 20.0f), (((this.n5 - this.M5) * 1000.0f) / j2) - f2, f2);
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
        S2();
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
        u02 u02Var = this.I0;
        if (u02Var != null) {
            u02Var.setEnabled(z);
        }
    }

    public void setVoiceDraft(d57 d57Var) {
        boolean z;
        File file;
        String str;
        String str2;
        if (d57Var != null) {
            boolean z2 = d57Var.c;
            this.S = z2;
            l lVar = this.G2;
            if (lVar != null) {
                lVar.H.f(1, z2, true);
            }
            y12 y12Var = this.R3;
            TL_stories.StoryItem x0 = y12Var != null ? y12Var.x0() : null;
            MediaController x = MediaController.x();
            int i = this.U;
            long j = this.I3;
            qh7 qh7Var = this.L3;
            qh7 threadMessage = getThreadMessage();
            int i2 = this.y3;
            wx1 wx1Var = this.H3;
            pma e7 = wx1Var != null ? wx1Var.e7() : null;
            long sendMonoForumPeerId = getSendMonoForumPeerId();
            fk7 sendMessageSuggestionParams = getSendMessageSuggestionParams();
            if (x.B1) {
                d57 d57Var2 = x.F1;
                z = true;
                if (d57Var2 != null && (str2 = d57Var.a) != null && str2.equals(d57Var2.a)) {
                    x.F1 = d57Var;
                    x.i1 = i2;
                    x.q1 = qh7Var;
                    x.r1 = threadMessage;
                    x.s1 = x0;
                    x.t1 = e7;
                    x.o1 = sendMonoForumPeerId;
                    x.p1 = sendMessageSuggestionParams;
                    return;
                }
                if (x.z1 != null && x.z1.b() && x.h1 != null && (file = x.k1) != null && (str = d57Var.a) != null && str.equals(file.getAbsolutePath())) {
                    x.i1 = i2;
                    x.q1 = qh7Var;
                    x.r1 = threadMessage;
                    x.s1 = x0;
                    x.t1 = e7;
                    x.o1 = sendMonoForumPeerId;
                    x.p1 = sendMessageSuggestionParams;
                    v28.f(x.j1).k(v28.q2, new Object[0]);
                    v28.f(x.j1).k(v28.t2, Integer.valueOf(x.i1), x.h1, x.k1.getAbsolutePath(), Boolean.TRUE, Float.valueOf(d57Var.d), Float.valueOf(d57Var.e));
                    return;
                }
                if (!x.V()) {
                    return;
                }
            } else {
                z = true;
            }
            long i22 = threadMessage == null ? 0L : qh7.i2(i, threadMessage.k, false, false);
            File file2 = d57Var.a == null ? null : new File(d57Var.a);
            if (file2 != null && file2.isFile()) {
                File file3 = file2;
                long j2 = d57Var.b;
                if (j2 > 0) {
                    x.B1 = z;
                    x.C1 = false;
                    x.D1 = d57Var.c;
                    x.F1 = d57Var;
                    x.B0 = false;
                    x.v1 = (byte) 0;
                    x.j1 = i;
                    x.i1 = i2;
                    x.m1 = j;
                    long j3 = i22;
                    x.n1 = j3;
                    x.o1 = sendMonoForumPeerId;
                    x.p1 = sendMessageSuggestionParams;
                    x.q1 = qh7Var;
                    x.r1 = threadMessage;
                    x.s1 = x0;
                    x.t1 = e7;
                    x.l1 = j2;
                    TLRPC.TL_document tL_document = new TLRPC.TL_document();
                    x.h1 = tL_document;
                    tL_document.file_reference = new byte[0];
                    tL_document.dc_id = TLObject.FLAG_31;
                    tL_document.id = xwa.p();
                    x.h1.user_id = yuc.h(i).e();
                    x.h1.mime_type = "audio/ogg";
                    xwa.z();
                    x.k1 = file3;
                    Set set = n90.a;
                    String absolutePath = file3.getAbsolutePath();
                    if (absolutePath != null) {
                        n90.a.add(absolutePath);
                    }
                    try {
                        x.z1 = new m50(org.telegram.messenger.a.b, mk4.B(1), new w07(x));
                        if (x.z1.c(d57Var.b, file3)) {
                            return;
                        } else {
                            throw new IllegalStateException("Unable to restore AudioRecorderV2 draft");
                        }
                    } catch (Exception e) {
                        rk4.e("AudioRecorderV2 draft restore failed", e);
                        i57.e0(i).F1(j, j3, null);
                        if (x.z1 != null) {
                            m50 m50Var = x.z1;
                            m50Var.b.q();
                            m50Var.i = true;
                            x.z1 = null;
                        }
                        String absolutePath2 = file3.getAbsolutePath();
                        if (absolutePath2 != null) {
                            n90.a.remove(absolutePath2);
                        }
                        x.X();
                        return;
                    }
                }
            }
            rk4.d("voice draft is unusable: path=" + d57Var.a + ", durationMs=" + d57Var.b);
            i57.e0(i).F1(j, i22, null);
        }
    }

    public final void t(boolean z) {
        vi9 vi9Var;
        boolean z2 = (this.g1 || this.l1 == null) ? false : true;
        this.d6 = z2;
        boolean z3 = this.M1;
        wd wdVar = this.Z1;
        if (z3 == z2) {
            if (!z2) {
                return;
            }
            if (this.V1 != null) {
                i2(false, false);
                b2(z);
                cn.r(wdVar);
                cn.h3(wdVar, 700L);
                return;
            }
        }
        this.M1 = z2;
        this.l1.setNewStyle(z2);
        FrameLayout.LayoutParams layoutParams = (FrameLayout.LayoutParams) this.l1.getLayoutParams();
        layoutParams.height = cn.M(32.0f);
        layoutParams.gravity = z2 ? 83 : 19;
        layoutParams.bottomMargin = z2 ? cn.M(6.0f) : 0;
        layoutParams.leftMargin = cn.M(z2 ? 45.0f : 44.0f);
        layoutParams.rightMargin = cn.M(z2 ? 5.0f : 4.0f);
        this.l1.setLayoutParams(layoutParams);
        f02 f02Var = this.j1;
        if (f02Var != null) {
            FrameLayout.LayoutParams layoutParams2 = (FrameLayout.LayoutParams) f02Var.getLayoutParams();
            layoutParams2.leftMargin = cn.M(z2 ? 45.0f : 56.0f);
            layoutParams2.rightMargin = cn.M(z2 ? 5.0f : 8.0f);
            this.j1.setLayoutParams(layoutParams2);
        }
        yi9 yi9Var = this.k1;
        if (yi9Var != null) {
            FrameLayout.LayoutParams layoutParams3 = (FrameLayout.LayoutParams) yi9Var.getLayoutParams();
            layoutParams3.gravity = z2 ? 83 : 51;
            this.k1.setLayoutParams(layoutParams3);
            if (z2) {
                if (this.G5 == null) {
                    vi9 vi9Var2 = new vi9(R.raw.chat_audio_record_delete_outline, cn.M(28.0f), cn.M(28.0f), false, null);
                    this.G5 = vi9Var2;
                    vi9Var2.F(true);
                }
                vi9Var = this.G5;
            } else {
                vi9Var = this.H5;
            }
            if (vi9Var != null && this.k1.getAnimatedDrawable() != vi9Var) {
                this.k1.setAnimation(vi9Var);
                vi9Var.q0 = vi9Var != this.G5;
                L2();
                this.k1.setProgress(0.0f);
            }
        }
        this.i1.setClipChildren(!z2);
        FrameLayout.LayoutParams layoutParams4 = (FrameLayout.LayoutParams) this.i1.getLayoutParams();
        layoutParams4.height = z2 ? -2 : cn.M(44.0f);
        this.i1.setLayoutParams(layoutParams4);
        this.i1.setMinimumHeight(z2 ? cn.M(44.0f) : 0);
        if (!z2) {
            b2(false);
            this.l1.setNewStyleDelegate(null);
            dad dadVar = this.V1;
            if (dadVar != null) {
                this.i1.removeView(dadVar);
                this.V1 = null;
                return;
            }
            return;
        }
        this.l1.setNewStyleDelegate(new h02(this));
        if (this.V1 == null) {
            dad dadVar2 = new dad(getContext(), this.N4, new i02(this));
            this.V1 = dadVar2;
            this.i1.addView(dadVar2, eff.d(-1, -2.0f, 80, 48.0f, 0.0f, 0.0f, 0.0f));
        }
        i2(false, false);
        b2(z);
        cn.r(wdVar);
        cn.h3(wdVar, 700L);
    }

    public final void t0() {
        float f;
        de2 I0;
        if (this.G2 != null) {
            if (l0() && this.x3) {
                RectF rectF = this.J4;
                if (!rectF.isEmpty() && this.G2.getHeight() > 0 && (I0 = I0()) != null) {
                    this.G2.getLocationInWindow(this.m9);
                    I0.getLocationInWindow(this.n9);
                    f = Math.min(0.0f, (((I0.getInputBubbleTop() + r3[1]) - cn.M(8.0f)) - cn.M(18.0f)) - (rectF.centerY() + (((r4[1] - this.G2.getTranslationY()) + this.f6) + this.g6)));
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
    public final void t1(CharSequence charSequence, cxc cxcVar) {
        if (this.I0 == null) {
            return;
        }
        wx1 wx1Var = this.H3;
        long a = wx1Var != null ? wx1Var.a() : this.I3;
        Object[] objArr = 0;
        byte b = 1;
        boolean z = sd.b(this.U, n()) != null;
        a1 a1Var = new a1(getContext(), this.N4);
        a1Var.J0 = new mz1(this, z, objArr == true ? 1 : 0);
        a1Var.l1(charSequence);
        a1Var.S2 = new gz1(this, (byte) 26);
        a1Var.d2 = new uw1(this, cxcVar, b);
        a1Var.j1(a, this.R2 != null, new lz1(this, a, b));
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
        ofFloat2.setInterpolator(k93.h);
        ofFloat2.setDuration(250L);
        boolean z = xwa.a;
        SharedPreferences.Editor edit = cq7.g1().edit();
        edit.putInt("lockRecordAudioVideoHint", 3);
        edit.apply();
        animatorSet.playTogether(ofFloat2, ofFloat, ObjectAnimator.ofFloat(this, "slideToCancelProgress", 1.0f).setDuration(200L), ObjectAnimator.ofFloat(this.c2, "cancelToProgress", 1.0f));
        animatorSet.start();
        u3();
    }

    public final void t3(int i) {
        byte b;
        if (this.o1) {
            return;
        }
        if (this.u1 != null || cq7.g1().getBoolean("asr_live_text", true)) {
            u9d u9dVar = this.u1;
            byte b2 = 10;
            if (u9dVar != null && u9dVar.Q && ((b = u9dVar.c) == 2 || b == 4)) {
                if (i != 1 && i != 2 && i != 4 && i != 5) {
                    cn.g3(new ky1(this, b2));
                    return;
                }
                u9dVar.j("field: record state " + i, true);
                return;
            }
            if (u9dVar == null || u9dVar.c != 3) {
                if (i == 0) {
                    cn.g3(new ky1(this, b2));
                    return;
                } else {
                    if (u9dVar != null) {
                        u9dVar.j("record state " + i, true);
                        return;
                    }
                    return;
                }
            }
            if (i == 1 || i == 2 || i == 4 || i == 5 || i == 0) {
                u9dVar.j("review: record state " + i, true);
            }
        }
    }

    public final void u(float f) {
        float i = Utilities.i((f - 0.1f) / 0.9f, 1.0f, 0.0f);
        this.n = z3(0.12f, 0.6f, f) * (this.E0 ? 0.5f : 1.0f);
        float i2 = Utilities.i(i, 1.0f, 0.0f) - 1.0f;
        this.h = cn.V1(0.55f, 1.0f, y50.y(i2, 1.1f, i2, (2.1f * i2 * i2 * i2) + 1.0f));
        E2();
        this.U0.setRotation((1.0f - k93.h.getInterpolation(i)) * (-20.0f));
    }

    public void u1() {
        if ((N0() && C()) || org.telegram.ui.ActionBar.e.hasSheets(this.H3)) {
            return;
        }
        y12 y12Var = this.R3;
        if (y12Var != null) {
            y12Var.I0();
        }
        u02 u02Var = this.I0;
        if (u02Var == null || cn.I3(u02Var)) {
            return;
        }
        this.I0.clearFocus();
        this.I0.requestFocus();
    }

    public final boolean u2() {
        wx1 wx1Var = this.H3;
        TLRPC.EncryptedChat encryptedChat = wx1Var != null ? wx1Var.h : null;
        return encryptedChat == null || cn.Z0(encryptedChat.layer) >= 101;
    }

    public final void u3() {
        if ((this.u1 == null && !fqf.a()) || this.Q2 || this.o1) {
            return;
        }
        G0().v();
    }

    @Override // w6c
    public final void updateColors() {
        TextPaint textPaint;
        z6c z6cVar = this.N4;
        try {
            u02 u02Var = this.I0;
            if (u02Var != null) {
                f8c.l(u02Var, 34, d7c.Ge, z6cVar);
                f8c.v(this.I0, d7c.He, z6cVar);
                f8c.y(this.I0, d7c.gg, z6cVar);
            }
            Paint paint = this.I2;
            if (paint != null) {
                paint.setColor(M0(d7c.Mf));
            }
            f22 f22Var = this.J0;
            if (f22Var != null) {
                ((q4b) f22Var.c).setTextColor(M0(d7c.Fl));
                f22Var.invalidate();
            }
            AnimatedArrowDrawable animatedArrowDrawable = this.x4;
            if (animatedArrowDrawable != null) {
                animatedArrowDrawable.a.setColor(M0(d7c.Fl));
                animatedArrowDrawable.invalidateSelf();
            }
            c02 c02Var = this.N0;
            if (c02Var != null && this.O0 != 0 && c02Var.getBackground() != null) {
                int M0 = M0((this.K0 != Integer.MAX_VALUE || f1()) ? d7c.Je : d7c.Fl);
                if (M0 != this.O0) {
                    this.O0 = M0;
                    d7c.G1(c02Var.getBackground(), Color.argb(24, Color.red(M0), Color.green(M0), Color.blue(M0)), true);
                }
            }
        } catch (Exception e) {
            rk4.g(e, true);
        }
        M();
        st3 st3Var = this.m1;
        if (st3Var != null) {
            st3Var.P();
        }
        L2();
        RecordCircle recordCircle = this.F2;
        if (recordCircle != null) {
            recordCircle.j();
        }
        d22 d22Var = this.d2;
        if (d22Var != null) {
            d22Var.h();
        }
        SlideTextView slideTextView = this.c2;
        if (slideTextView != null) {
            slideTextView.b();
        }
        h22 h22Var = this.c1;
        if (h22Var != null && (textPaint = h22Var.J) != null) {
            textPaint.setColor(h22Var.P.M0(d7c.A6));
        }
        f02 f02Var = this.j1;
        if (f02Var != null) {
            f02Var.e.setColor(d7c.v0(null, d7c.U6, false));
            f02Var.P = 0;
            i2d i2dVar = f02Var.T;
            if (i2dVar != null) {
                i2dVar.b();
            }
        }
        NumberTextView numberTextView = this.f0;
        if (numberTextView != null && this.I0 != null) {
            if (this.h0 - this.g0 < 0) {
                numberTextView.setTextColor(M0(d7c.j7));
            } else {
                numberTextView.setTextColor(M0(d7c.s6));
            }
        }
        M0(d7c.Nf);
        s02 s02Var = this.q0;
        if (s02Var != null) {
            s02Var.d.setColor(d7c.v0(null, d7c.rj, false));
            ho0 ho0Var = s02Var.r;
            if (ho0Var != null) {
                ho0Var.updateColors();
            }
            s02Var.invalidate();
        }
        l12 l12Var = this.z2;
        if (l12Var != null) {
            l12Var.d();
        }
        int M02 = this.e1 ? M0(d7c.Fl) : -1;
        a02 a02Var = this.f1;
        if (a02Var != null && (!this.N8 || M02 != this.L8)) {
            this.N8 = true;
            this.L8 = M02;
            a02Var.setColorFilter(new PorterDuffColorFilter(M02, PorterDuff.Mode.SRC_IN));
        }
        int M03 = M0(d7c.c6);
        if (this.O8 && M03 == this.M8) {
            return;
        }
        this.O8 = true;
        this.M8 = M03;
        tz1 tz1Var = this.U0;
        if (tz1Var != null) {
            tz1Var.setBackground(d7c.d0(M03, 1, -1));
        }
        ImageView imageView = this.V0;
        if (imageView != null) {
            float M = cn.M(19.0f);
            int M2 = cn.M(1.0f);
            int M3 = cn.M(3.0f);
            imageView.setBackground(d7c.U(M, M03, M2, M3, M2, M3));
        }
    }

    public final void v(cpa cpaVar) {
        y12 y12Var = this.R3;
        if (y12Var != null) {
            cpaVar.H = y12Var.x0();
            cpaVar.J = this.R3.K();
        }
    }

    public final boolean v0() {
        if (!DictationAsr.Z() || this.H3 == null || this.I0 == null) {
            return false;
        }
        if ((this.W2 && this.g1) || !this.C0 || this.o1) {
            return false;
        }
        return (fqf.a() && cq7.g1().getBoolean("design_voice_live_field", true)) ? false : true;
    }

    public final void v1() {
        if (N0() && C()) {
            return;
        }
        wx1 wx1Var = this.H3;
        if (org.telegram.ui.ActionBar.e.hasSheets(wx1Var)) {
            return;
        }
        o2((cn.D || cn.E || (wx1Var != null && wx1Var.isInBubbleMode()) || this.b3) ? 0 : 2, 0, true, true);
        y12 y12Var = this.R3;
        if (y12Var != null) {
            y12Var.I0();
        }
        u02 u02Var = this.I0;
        if (u02Var != null) {
            u02Var.requestFocus();
        }
        cn.I3(this.I0);
        if (this.b3) {
            this.d3 = true;
            return;
        }
        if (cn.D || this.r3 || cn.E) {
            return;
        }
        if (wx1Var == null || !wx1Var.isInBubbleMode()) {
            this.c4 = true;
            o12 o12Var = this.Y0;
            if (o12Var != null) {
                o12Var.onTouchEvent(MotionEvent.obtain(SystemClock.uptimeMillis(), SystemClock.uptimeMillis(), 3, 0.0f, 0.0f, 0));
            }
            e02 e02Var = this.j4;
            cn.r(e02Var);
            cn.h3(e02Var, 100L);
        }
    }

    public final void v2() {
        if (this.I0 != null) {
            int M = cn.M(1.5f + ((!W0() || this.p7) ? 0 : 38));
            FrameLayout.LayoutParams layoutParams = (FrameLayout.LayoutParams) this.I0.getLayoutParams();
            if (layoutParams.bottomMargin != M) {
                layoutParams.bottomMargin = M;
                this.I0.setLayoutParams(layoutParams);
            }
            k0a k0aVar = this.u2;
            if (k0aVar != null) {
                FrameLayout.LayoutParams layoutParams2 = (FrameLayout.LayoutParams) k0aVar.getLayoutParams();
                if (layoutParams2.bottomMargin != M) {
                    layoutParams2.bottomMargin = M;
                    this.u2.setLayoutParams(layoutParams2);
                }
            }
        }
    }

    @Override // fg4
    public final void w(int i, float f, float f2, gg4 gg4Var) {
        rz1 rz1Var;
        float f3 = 0.0f;
        if (i == 0) {
            dad dadVar = this.V1;
            if (dadVar != null) {
                dadVar.setVisibleHeight(f);
            }
            if (this.G2 != null) {
                if (this.M1 && this.d6 && (rz1Var = this.i1) != null && rz1Var.getVisibility() == 0) {
                    f3 = -Math.max(0.0f, f - cn.M(44.0f));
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
                ama amaVar = this.M0;
                amaVar.setAlpha(f);
                amaVar.setScaleX(cn.V1(0.5f, 1.0f, f));
                amaVar.setScaleY(cn.V1(0.5f, 1.0f, f));
                amaVar.setVisibility(f <= 0.0f ? 4 : 0);
            } else if (i == 3) {
                float V1 = cn.V1(1.0f, 0.79f, f);
                rz1 rz1Var2 = this.s2;
                rz1Var2.setScaleX(V1);
                rz1Var2.setScaleY(cn.V1(1.0f, 0.79f, f));
                float V12 = cn.V1(0.79f, 1.0f, f);
                ImageView imageView = this.t2;
                imageView.setScaleX(V12);
                imageView.setScaleY(cn.V1(0.79f, 1.0f, f));
                imageView.setVisibility(f <= 0.0f ? 8 : 0);
                imageView.setAlpha(f);
                c02 c02Var = this.N0;
                if (c02Var != null) {
                    c02Var.setSameWidthFactor(f);
                }
            }
        }
        invalidate();
    }

    public final boolean w0(TL_keyboard.KeyboardButtonProto keyboardButtonProto, qh7 qh7Var, qh7 qh7Var2, at1 at1Var) {
        wx1 wx1Var;
        int i;
        int i2 = 0;
        if (keyboardButtonProto != null && qh7Var2 != null && ((wx1Var = this.H3) == null || wx1Var.k4 != 5)) {
            TL_keyboard.TL_inlineButtonTypeCopy tL_inlineButtonTypeCopy = (TL_keyboard.TL_inlineButtonTypeCopy) i0c.a(keyboardButtonProto, TL_keyboard.TL_inlineButtonTypeCopy.class);
            TL_keyboard.TL_inlineButtonTypeUserProfile tL_inlineButtonTypeUserProfile = (TL_keyboard.TL_inlineButtonTypeUserProfile) i0c.a(keyboardButtonProto, TL_keyboard.TL_inlineButtonTypeUserProfile.class);
            TL_keyboard.TL_buttonTypeRequestPeer tL_buttonTypeRequestPeer = (TL_keyboard.TL_buttonTypeRequestPeer) i0c.a(keyboardButtonProto, TL_keyboard.TL_buttonTypeRequestPeer.class);
            TL_keyboard.TL_inlineButtonTypeSwitchInline tL_inlineButtonTypeSwitchInline = (TL_keyboard.TL_inlineButtonTypeSwitchInline) i0c.a(keyboardButtonProto, TL_keyboard.TL_inlineButtonTypeSwitchInline.class);
            TL_keyboard.TL_inlineButtonTypeUrl tL_inlineButtonTypeUrl = (TL_keyboard.TL_inlineButtonTypeUrl) i0c.a(keyboardButtonProto, TL_keyboard.TL_inlineButtonTypeUrl.class);
            if (tL_inlineButtonTypeCopy != null) {
                cn.g(tL_inlineButtonTypeCopy.copy_text);
                b61.b0(wx1Var).i(uo6.a0(null, null, 2131750807, tL_inlineButtonTypeCopy.copy_text)).k(true);
                return true;
            }
            if (keyboardButtonProto instanceof TL_keyboard.TL_keyboardButton) {
                TL_keyboard.TL_keyboardButton tL_keyboardButton = (TL_keyboard.TL_keyboardButton) keyboardButtonProto;
                if (tL_keyboardButton.type instanceof TL_keyboard.TL_buttonTypeDefault) {
                    cpa b = cpa.b(tL_keyboardButton.text, this.I3, qh7Var, getThreadMessage(), null, false, null, null, null, true, 0, 0, null, false);
                    b.K = wx1Var != null ? wx1Var.e7() : null;
                    b.Q = this.G8;
                    this.G8 = 0L;
                    this.N0.setEffect(0L);
                    epa.B(this.U).q0(b);
                    return true;
                }
            }
            Activity activity = this.G3;
            if (tL_inlineButtonTypeUrl != null) {
                if (k31.A(tL_inlineButtonTypeUrl.url)) {
                    k31.s(activity, Uri.parse(tL_inlineButtonTypeUrl.url), true, true, at1Var);
                    return true;
                }
                el.o0(this.H3, tL_inlineButtonTypeUrl.url, false, true, true, false, at1Var, null, this.N4);
                return true;
            }
            if (i0c.c(keyboardButtonProto, TL_keyboard.TL_buttonTypeRequestPhone.class)) {
                wx1Var.dc(2, qh7Var2);
                return true;
            }
            if (!i0c.c(keyboardButtonProto, TL_keyboard.TL_buttonTypeRequestPoll.class)) {
                if (i0c.b(keyboardButtonProto)) {
                    TLRPC.Message message = qh7Var2.k;
                    long j = message.via_bot_id;
                    if (j == 0) {
                        j = message.from_id.user_id;
                    }
                    long j2 = j;
                    m12 m12Var = new m12(this, qh7Var2, j2, keyboardButtonProto, qh7Var, cq7.w1(this.U).b2(Long.valueOf(j)));
                    if (fmf.b(this.U, j2) || cq7.w1(this.U).Y3.contains(Long.valueOf(j2))) {
                        m12Var.run();
                        return true;
                    }
                    el.n(wx1Var, cq7.w1(this.U).b2(Long.valueOf(this.I3)), new gj2((Object) this, (Object) m12Var, j2, (byte) 16), null);
                    return true;
                }
                if (i0c.c(keyboardButtonProto, TL_keyboard.TL_buttonTypeRequestGeoLocation.class)) {
                    AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(activity);
                    String M0 = uo6.M0(2131744979, "ShareYouLocationTitle");
                    ef efVar = alertDialog$Builder.a;
                    efVar.V = M0;
                    efVar.X = uo6.M0(2131744981, "ShareYouLocationInfo");
                    alertDialog$Builder.j(uo6.M0(2131747396, "OK"), new eg((Object) this, (Object) qh7Var2, (Object) keyboardButtonProto, (byte) 17));
                    alertDialog$Builder.g(uo6.M0(2131752532, "Cancel"), null);
                    wx1Var.showDialog(efVar);
                    return true;
                }
                if (i0c.c(keyboardButtonProto, TL_keyboard.TL_inlineButtonTypeCallback.class) || i0c.c(keyboardButtonProto, TL_keyboard.TL_inlineButtonTypeGame.class) || i0c.c(keyboardButtonProto, TL_keyboard.TL_inlineButtonTypeBuy.class) || i0c.c(keyboardButtonProto, TL_keyboard.TL_inlineButtonTypeUrlAuth.class)) {
                    epa.B(this.U).m0(true, qh7Var2, keyboardButtonProto, null, null, wx1Var);
                    return true;
                }
                if (tL_inlineButtonTypeSwitchInline != null) {
                    if (!wx1Var.cb(tL_inlineButtonTypeSwitchInline)) {
                        if (!tL_inlineButtonTypeSwitchInline.same_peer) {
                            Bundle k = pl4.k(1, "onlySelect", "dialogsType", true);
                            if ((tL_inlineButtonTypeSwitchInline.flags & 2) != 0) {
                                k.putBoolean("allowGroups", false);
                                k.putBoolean("allowMegagroups", false);
                                k.putBoolean("allowLegacyGroups", false);
                                k.putBoolean("allowUsers", false);
                                k.putBoolean("allowChannels", false);
                                k.putBoolean("allowBots", false);
                                ArrayList<TLRPC.InlineQueryPeerType> arrayList = tL_inlineButtonTypeSwitchInline.peer_types;
                                int size = arrayList.size();
                                while (i2 < size) {
                                    TLRPC.InlineQueryPeerType inlineQueryPeerType = arrayList.get(i2);
                                    i2++;
                                    TLRPC.InlineQueryPeerType inlineQueryPeerType2 = inlineQueryPeerType;
                                    if (inlineQueryPeerType2 instanceof TLRPC.TL_inlineQueryPeerTypePM) {
                                        k.putBoolean("allowUsers", true);
                                    } else if (inlineQueryPeerType2 instanceof TLRPC.TL_inlineQueryPeerTypeBotPM) {
                                        k.putBoolean("allowBots", true);
                                    } else if (inlineQueryPeerType2 instanceof TLRPC.TL_inlineQueryPeerTypeBroadcast) {
                                        k.putBoolean("allowChannels", true);
                                    } else if (inlineQueryPeerType2 instanceof TLRPC.TL_inlineQueryPeerTypeChat) {
                                        k.putBoolean("allowLegacyGroups", true);
                                    } else if (inlineQueryPeerType2 instanceof TLRPC.TL_inlineQueryPeerTypeMegagroup) {
                                        k.putBoolean("allowMegagroups", true);
                                    }
                                }
                            }
                            eq3 eq3Var = new eq3(k);
                            eq3Var.H2 = new eg((Object) this, (Object) qh7Var2, (Object) tL_inlineButtonTypeSwitchInline, (byte) 18);
                            wx1Var.presentFragment(eq3Var);
                            return true;
                        }
                        TLRPC.Message message2 = qh7Var2.k;
                        long j3 = message2.from_id.user_id;
                        long j4 = message2.via_bot_id;
                        if (j4 != 0) {
                            j3 = j4;
                        }
                        TLRPC.User b2 = cq7.w1(this.V.a).b2(Long.valueOf(j3));
                        if (b2 != null) {
                            setFieldText("@" + lvc.p(b2) + " " + tL_inlineButtonTypeSwitchInline.query);
                            return true;
                        }
                    }
                } else if (tL_inlineButtonTypeUserProfile != null) {
                    if (cq7.w1(this.U).b2(Long.valueOf(tL_inlineButtonTypeUserProfile.user_id)) != null) {
                        Bundle bundle = new Bundle();
                        bundle.putLong("user_id", tL_inlineButtonTypeUserProfile.user_id);
                        wx1Var.presentFragment(new ProfileActivity(bundle, null));
                        return true;
                    }
                } else if (tL_buttonTypeRequestPeer != null) {
                    TLRPC.RequestPeerType requestPeerType = tL_buttonTypeRequestPeer.peer_type;
                    if (requestPeerType == null || qh7Var2.k == null) {
                        rk4.d("button.peer_type is null");
                    } else {
                        if (!(requestPeerType instanceof TLRPC.TL_requestPeerTypeCreateBot)) {
                            if ((requestPeerType instanceof TLRPC.TL_requestPeerTypeUser) && (i = tL_buttonTypeRequestPeer.max_quantity) > 1) {
                                TLRPC.TL_requestPeerTypeUser tL_requestPeerTypeUser = (TLRPC.TL_requestPeerTypeUser) requestPeerType;
                                Boolean bool = tL_requestPeerTypeUser.bot;
                                Boolean bool2 = tL_requestPeerTypeUser.premium;
                                ry1 ry1Var = new ry1(this, qh7Var2, tL_buttonTypeRequestPeer);
                                wv7 wv7Var = wv7.o2;
                                org.telegram.ui.ActionBar.e R = LaunchActivity.R();
                                if (R == null || wv7.o2 != null) {
                                    return false;
                                }
                                wv7 wv7Var2 = new wv7(R, i, bool, bool2, ry1Var);
                                wv7Var2.show();
                                wv7.o2 = wv7Var2;
                                return false;
                            }
                            Bundle k2 = pl4.k(15, "onlySelect", "dialogsType", true);
                            TLRPC.Message message3 = qh7Var2.k;
                            if (message3 != null) {
                                TLRPC.Peer peer = message3.from_id;
                                if (peer instanceof TLRPC.TL_peerUser) {
                                    k2.putLong("requestPeerBotId", peer.user_id);
                                }
                            }
                            try {
                                SerializedData serializedData = new SerializedData(tL_buttonTypeRequestPeer.peer_type.getObjectSize());
                                tL_buttonTypeRequestPeer.peer_type.serializeToStream(serializedData);
                                k2.putByteArray("requestPeerType", serializedData.toByteArray());
                                serializedData.cleanup();
                            } catch (Exception e) {
                                rk4.g(e, true);
                            }
                            eq3 eq3Var2 = new eq3(k2);
                            eq3Var2.H2 = new ry1(this, qh7Var2, tL_buttonTypeRequestPeer);
                            wx1Var.presentFragment(eq3Var2);
                            return false;
                        }
                        TLRPC.User j5 = getParentFragment() != null ? getParentFragment().j() : cq7.w1(this.U).b2(Long.valueOf(this.I3));
                        if (j5 != null) {
                            q53.e(getContext(), this.U, j5, (TLRPC.TL_requestPeerTypeCreateBot) tL_buttonTypeRequestPeer.peer_type, false, new fx0(this, qh7Var2, tL_buttonTypeRequestPeer, j5, false, (byte) 3), this.N4, null);
                            return false;
                        }
                    }
                }
                return true;
            }
            TL_keyboard.TL_buttonTypeRequestPoll tL_buttonTypeRequestPoll = (TL_keyboard.TL_buttonTypeRequestPoll) i0c.a(keyboardButtonProto, TL_keyboard.TL_buttonTypeRequestPoll.class);
            Boolean valueOf = (tL_buttonTypeRequestPoll.flags & 1) != 0 ? Boolean.valueOf(tL_buttonTypeRequestPoll.quiz) : null;
            wx1Var.ua();
            d71 d71Var = wx1Var.c2;
            if (d71Var != null) {
                d71Var.e2 = false;
                d71Var.E2.setVisibility(8);
                d71Var.f1(false, valueOf);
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
        wx1 wx1Var;
        Editable editable;
        kx9 kx9Var;
        CharSequence[] charSequenceArr;
        ArrayList Z;
        if (this.I0 == null || (wx1Var = this.H3) == null) {
            return;
        }
        cq7.w1(this.U);
        boolean z = e41.a;
        TL_iv.RichMessage richMessage = this.w2;
        if (richMessage != null) {
            kx9Var = new kx9(richMessage);
        } else {
            Editable text = this.I0.getText();
            if (!TextUtils.isEmpty(text) && TextUtils.indexOf((CharSequence) text, '`') >= 0) {
                try {
                    charSequenceArr = new CharSequence[]{new SpannableStringBuilder(text)};
                    Z = i57.e0(this.U).Z(charSequenceArr, true, true);
                } catch (Exception e) {
                    rk4.g(e, true);
                }
                if (Z != null && !Z.isEmpty()) {
                    editable = new SpannableStringBuilder(charSequenceArr[0]);
                    qh7.b(editable, Z, false, false, false, false, 0);
                    kx9 kx9Var2 = new kx9(editable);
                    if (editable == text) {
                        int selectionStart = this.I0.getSelectionStart();
                        int selectionEnd = this.I0.getSelectionEnd();
                        if (selectionStart < 0) {
                            selectionStart = this.I0.length();
                        }
                        if (selectionEnd < 0) {
                            selectionEnd = selectionStart;
                        }
                        kx9Var2.c = selectionStart;
                        kx9Var2.d = selectionEnd;
                    }
                    kx9Var2.P = new gz1(this, (byte) 10);
                    kx9Var = kx9Var2;
                }
            }
            editable = text;
            kx9 kx9Var22 = new kx9(editable);
            if (editable == text) {
            }
            kx9Var22.P = new gz1(this, (byte) 10);
            kx9Var = kx9Var22;
        }
        kx9Var.setResourceProvider(this.N4);
        kx9Var.N = wx1Var;
        kx9Var.s = wx1Var.Y;
        kx9Var.w = wx1Var.e0;
        kx9Var.O = new gz1(this, (byte) 11);
        wx1Var.presentFragment(kx9Var);
    }

    public final void w2() {
        rz1 rz1Var;
        TL_agent.settings settingsVar;
        if (this.I0 == null || (rz1Var = this.q2) == null) {
            return;
        }
        qc c = qc.c(this.U);
        long j = this.I3;
        if (j > 0 && c.f(j) && !c.e) {
            c.h();
        }
        int i = this.U;
        long j2 = this.I3;
        int i2 = yc.h;
        qc c2 = qc.c(i);
        boolean z = j2 > 0 && c2.f(j2) && (settingsVar = c2.d) != null && !TextUtils.isEmpty(settingsVar.active_provider);
        if (z && this.j7 == null) {
            yc ycVar = new yc(getContext(), this.U, this.H3, this.N4);
            this.j7 = ycVar;
            ycVar.setVisibility(8);
            rz1Var.addView(this.j7, eff.d(-1, 44.0f, 83, 52.0f, 0.0f, 0.0f, 0.0f));
        }
        yc ycVar2 = this.j7;
        if (ycVar2 != null) {
            if ((ycVar2.getVisibility() == 0) != z) {
                this.j7.setVisibility(z ? 0 : 8);
                gc gcVar = this.o7;
                if (z) {
                    j2(false);
                    q2(false);
                    getViewTreeObserver().addOnPreDrawListener(gcVar);
                } else {
                    getViewTreeObserver().removeOnPreDrawListener(gcVar);
                }
                G2(this.t7);
                requestLayout();
            }
        }
        v2();
    }

    public final void x(float f) {
        this.X1 = f;
        pm9 pm9Var = this.l1;
        if (pm9Var != null) {
            pm9Var.setNewContentAlpha(1.0f);
            this.l1.setAlpha(Math.max(0.0f, 1.0f - (1.8f * f)));
            float V1 = cn.V1(1.0f, 0.94f, f);
            this.l1.setPivotX(cn.M(17.0f));
            this.l1.setPivotY(r4.getHeight() / 2.0f);
            this.l1.setScaleX(V1);
            this.l1.setScaleY(V1);
            this.l1.setTranslationX((-cn.M(20.0f)) * f);
            this.l1.setVisibility(f >= 1.0f ? 4 : 0);
        }
        dad dadVar = this.V1;
        if (dadVar != null) {
            dadVar.setModeProgress(f);
            this.V1.setVisibility(f <= 0.0f ? 8 : 0);
        }
    }

    public final void x0() {
        uh7 uh7Var;
        fk7 b;
        TLRPC.Chat chat;
        int i;
        fk7 b2;
        qh7 qh7Var = this.R2;
        if (qh7Var != null) {
            boolean D5 = qh7Var.D5();
            wx1 wx1Var = this.H3;
            if (D5 && !fh2.z(this.U, 24, qh7.E0(this.R2.k))) {
                if (wx1Var == null || (b2 = wx1Var.C5) == null) {
                    b2 = fk7.b(this.R2.k.suggested_post);
                }
                if (!zfb.R(this.U, b2.a)) {
                    if (wx1Var != null) {
                        wx1Var.Ic(b2);
                        return;
                    }
                    return;
                }
            }
            if (this.g0 - this.h0 < 0) {
                NumberTextView numberTextView = this.f0;
                if (numberTextView != null) {
                    cn.E3(3.5f, numberTextView, null);
                    try {
                        this.f0.performHapticFeedback(3, 2);
                    } catch (Exception unused) {
                    }
                }
                if (cq7.w1(this.U).S3() || cq7.w1(this.U).r4.w1.f() <= this.h0) {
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
                    cn.h3(new ky1(this, b3), 200L);
                }
            }
            u02 u02Var = this.I0;
            CharSequence textToUse = u02Var == null ? "" : u02Var.getTextToUse();
            qh7 qh7Var2 = this.R2;
            if (qh7Var2 == null || qh7Var2.D != 19) {
                textToUse = cn.q1(textToUse);
            }
            CharSequence[] charSequenceArr = {textToUse};
            if (TextUtils.isEmpty(charSequenceArr[0])) {
                TLRPC.MessageMedia messageMedia = this.R2.k.media;
                if ((messageMedia instanceof TLRPC.TL_messageMediaWebPage) || (messageMedia instanceof TLRPC.TL_messageMediaEmpty) || messageMedia == null) {
                    cn.E3(-3.0f, this.I0, null);
                    sz0.H.a();
                    return;
                }
            }
            ArrayList Z = i57.e0(this.U).Z(charSequenceArr, u2(), true);
            if (!TextUtils.equals(charSequenceArr[0], this.R2.v) || ((Z != null && !Z.isEmpty()) || !this.R2.k.entities.isEmpty() || (this.R2.k.media instanceof TLRPC.TL_messageMediaWebPage))) {
                qh7 qh7Var3 = this.R2;
                qh7Var3.y1 = charSequenceArr[0];
                qh7Var3.z1 = Z;
                qh7Var3.A1 = this.Q3;
                if (wx1Var != null && (chat = wx1Var.e) != null && (((i = qh7Var3.D) == 0 || i == 19) && !fh2.m(chat))) {
                    qh7 qh7Var4 = this.R2;
                    qh7Var4.A1 = false;
                    TLRPC.Message message = qh7Var4.k;
                    message.flags &= -513;
                    message.media = null;
                } else if (wx1Var == null || (uh7Var = wx1Var.B5) == null) {
                    qh7 qh7Var5 = this.R2;
                    qh7Var5.A1 = false;
                    int i2 = qh7Var5.D;
                    if (i2 == 0 || i2 == 19) {
                        TLRPC.Message message2 = qh7Var5.k;
                        message2.flags |= 512;
                        message2.media = new TLRPC.TL_messageMediaEmpty();
                    }
                } else {
                    if (wx1Var.c6 instanceof TLRPC.TL_webPagePending) {
                        qh7 qh7Var6 = this.R2;
                        qh7Var6.A1 = false;
                        int i3 = qh7Var6.D;
                        if (i3 == 0 || i3 == 19) {
                            qh7Var6.k.media = new TLRPC.TL_messageMediaEmpty();
                            this.R2.k.flags |= 512;
                        }
                    } else {
                        TLRPC.WebPage webPage = uh7Var.v;
                        qh7 qh7Var7 = this.R2;
                        if (webPage != null) {
                            qh7Var7.A1 = false;
                            TLRPC.Message message3 = qh7Var7.k;
                            message3.flags |= 512;
                            message3.media = new TLRPC.TL_messageMediaWebPage();
                            this.R2.k.media.webpage = wx1Var.B5.v;
                        } else {
                            qh7Var7.A1 = false;
                            int i4 = qh7Var7.D;
                            if (i4 == 0 || i4 == 19) {
                                TLRPC.Message message4 = qh7Var7.k;
                                message4.flags |= 512;
                                message4.media = new TLRPC.TL_messageMediaEmpty();
                            }
                        }
                    }
                    TLRPC.Message message5 = this.R2.k;
                    uh7 uh7Var2 = wx1Var.B5;
                    message5.invert_media = uh7Var2.r;
                    if (uh7Var2.o) {
                        TLRPC.MessageMedia messageMedia2 = message5.media;
                        if (messageMedia2 instanceof TLRPC.TL_messageMediaWebPage) {
                            boolean z = uh7Var2.q;
                            messageMedia2.force_small_media = z;
                            messageMedia2.force_large_media = !z;
                        }
                    }
                }
                if (this.R2.D5()) {
                    cpa a = cpa.a(qh7.E0(this.R2.k), this.R2.y1.toString());
                    if (wx1Var == null || (b = wx1Var.C5) == null) {
                        b = fk7.b(this.R2.k.suggested_post);
                    }
                    a.V = b;
                    a.T = im3.n(this.R2.k.saved_peer_id);
                    a.G = this.R2.C2();
                    qh7 qh7Var8 = this.R2;
                    a.r = qh7Var8;
                    a.D = qh7Var8;
                    boolean z2 = qh7Var8.I0() instanceof TLRPC.TL_document;
                    qh7 qh7Var9 = this.R2;
                    if (z2) {
                        a.g = (TLRPC.TL_document) qh7Var9.I0();
                        a.b = a.a;
                        a.a = null;
                    } else {
                        TLRPC.MessageMedia messageMedia3 = qh7Var9.k.media;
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
                    epa.B(this.U).q0(a);
                } else {
                    epa B = epa.B(this.U);
                    qh7 qh7Var10 = this.R2;
                    B.s(qh7Var10, null, null, null, null, null, null, null, false, qh7Var10.C2(), null);
                }
            }
            T1(null, null, false);
        }
    }

    public final void x1(CharSequence charSequence, CharSequence charSequence2, String str) {
        wx1 wx1Var;
        if (this.I0 == null || (wx1Var = this.H3) == null) {
            return;
        }
        cq7.w1(this.U);
        boolean z = e41.a;
        kx9 kx9Var = new kx9(str);
        kx9Var.h = charSequence;
        kx9Var.n = charSequence2;
        kx9Var.setResourceProvider(this.N4);
        kx9Var.N = wx1Var;
        kx9Var.s = wx1Var.Y;
        kx9Var.w = wx1Var.e0;
        kx9Var.P = new ky1(this, (byte) 20);
        kx9Var.O = new ky1(this, (byte) 21);
        wx1Var.presentFragment(kx9Var);
    }

    public final void x2() {
        c02 c02Var = this.N0;
        if (c02Var != null) {
            boolean z = sd.b(this.U, n()) != null;
            qd qdVar = this.A6;
            if (qdVar == null) {
                if (!z) {
                    return;
                }
                qdVar = new qd(c02Var);
                this.A6 = qdVar;
                c02Var.k0 = qdVar;
                c02Var.m0 = this;
            }
            if (qdVar.b != z) {
                qdVar.b = z;
                qdVar.d();
            }
            if (z) {
                E0();
            }
        }
    }

    public boolean y() {
        return false;
    }

    public final void y0(Canvas canvas, boolean z) {
        if (this.l6) {
            int z2 = (int) pl4.z(1.0f, this.p6, d7c.c3.getIntrinsicHeight(), this.L2);
            View view = this.y2;
            if (view != null && view.getVisibility() == 0) {
                z2 = (int) (((1.0f - getTopViewEnterProgress()) * this.y2.getLayoutParams().height) + z2);
            }
            int intrinsicHeight = d7c.c3.getIntrinsicHeight() + z2;
            if (z) {
                d7c.c3.setAlpha((int) (this.p6 * 255.0f));
                d7c.c3.setBounds(0, z2, getMeasuredWidth(), intrinsicHeight);
                d7c.c3.draw(canvas);
            }
            int M0 = M0(d7c.De);
            Paint paint = this.o6;
            paint.setColor(M0);
            canvas.drawRect(0.0f, intrinsicHeight, getWidth(), getHeight(), paint);
        }
    }

    public final void y1() {
        ky1 ky1Var = new ky1(this, (byte) 4);
        if (fmf.b(this.U, this.I3) || cq7.w1(this.U).Y3.contains(Long.valueOf(this.I3))) {
            ky1Var.run();
            return;
        }
        el.n(this.H3, cq7.w1(this.U).b2(Long.valueOf(this.I3)), new bl1(this, ky1Var, (byte) 25), new ky1(this, (byte) 5));
    }

    public final void y2() {
        float f;
        vz1 vz1Var = this.j2;
        if (vz1Var == null) {
            return;
        }
        float f2 = this.H + this.y + this.X8;
        c02 c02Var = this.N0;
        if (c02Var != null) {
            f = c02Var.getAlpha() * (-y50.d(56.0f, c02Var.l(), 0));
        } else {
            f = 0.0f;
        }
        vz1Var.setTranslationX(f2 + f);
    }

    public final AnimatorSet y3() {
        a02 a02Var;
        a aVar = this.d1;
        if (aVar == null) {
            return null;
        }
        AnimatorSet animatorSet = new AnimatorSet();
        boolean z = this.g1;
        Property property = View.SCALE_Y;
        Property property2 = View.SCALE_X;
        Property property3 = View.ALPHA;
        if (!z || (a02Var = this.f1) == null) {
            animatorSet.playTogether(ObjectAnimator.ofFloat(aVar, (Property<a, Float>) property3, 0.0f, 1.0f), ObjectAnimator.ofFloat(aVar, (Property<a, Float>) property2, 0.6f, 1.0f), ObjectAnimator.ofFloat(aVar, (Property<a, Float>) property, 0.6f, 1.0f));
        } else {
            aVar.setAlpha(1.0f);
            aVar.setScaleX(1.0f);
            aVar.setScaleY(1.0f);
            a02Var.setAlpha(0.0f);
            animatorSet.playTogether(ObjectAnimator.ofFloat(a02Var, (Property<a02, Float>) property3, 0.0f, 1.0f), ObjectAnimator.ofFloat(a02Var, (Property<a02, Float>) property2, 0.6f, 1.0f), ObjectAnimator.ofFloat(a02Var, (Property<a02, Float>) property, 0.6f, 1.0f));
            animatorSet.addListener(new p01(a02Var, (byte) 13));
        }
        animatorSet.setStartDelay(60L);
        animatorSet.setDuration(200L);
        animatorSet.setInterpolator(k93.g);
        return animatorSet;
    }

    public final void z() {
        if (this.Y0.getParent() == null) {
            npd npdVar = this.d9;
            ViewGroup viewGroup = this.f2;
            o12 o12Var = this.Y0;
            if (npdVar == null) {
                viewGroup.addView(o12Var);
            } else {
                viewGroup.addView(o12Var, eff.c(-1.0f, -1));
            }
        }
    }

    public final boolean z0(Canvas canvas, uwc uwcVar) {
        float f;
        float f2;
        float f3;
        float f4;
        float e = this.b9.e(this.I0.canScrollVertically(-1));
        float e2 = this.c9.e(this.I0.canScrollVertically(1));
        if (e <= 0.0f && e2 <= 0.0f) {
            return ((Boolean) uwcVar.run()).booleanValue();
        }
        canvas.saveLayerAlpha(0.0f, 0.0f, this.I0.getX() + this.I0.getMeasuredWidth() + cn.M(5.0f), this.I0.getY() + this.I0.getMeasuredHeight() + cn.M(2.0f), v28.d4, 31);
        boolean booleanValue = ((Boolean) uwcVar.run()).booleanValue();
        canvas.save();
        LinearGradient linearGradient = this.Z8;
        Paint paint = this.Y8;
        Matrix matrix = this.a9;
        if (e > 0.0f) {
            RectF rectF = cn.P;
            f3 = 255.0f;
            f4 = 16.0f;
            f = 0.0f;
            f2 = 5.0f;
            rectF.set(this.I0.getX() - cn.M(5.0f), (this.I0.getY() + this.L2) - 1.0f, this.I0.getX() + this.I0.getMeasuredWidth() + cn.M(5.0f), this.I0.getY() + this.L2 + cn.M(13.0f));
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
            RectF rectF2 = cn.P;
            rectF2.set(this.I0.getX() - cn.M(f2), (this.I0.getY() + this.I0.getMeasuredHeight()) - cn.M(15.0f), this.I0.getX() + this.I0.getMeasuredWidth() + cn.M(f2), this.I0.getY() + this.I0.getMeasuredHeight() + cn.M(2.0f) + 1.0f);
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
        r7c r7cVar = this.h2;
        if (r7cVar != null) {
            r7cVar.setTranslationX(this.H + this.y + this.X8);
            r7cVar.setAlpha(SystemClock.uptimeMillis() < this.W8 ? 0.0f : this.I * this.J);
            r7cVar.setVisibility(r7cVar.getAlpha() > 0.0f ? 0 : 8);
            vz1 vz1Var = this.j2;
            if (vz1Var != null && this.n6) {
                vz1Var.setAlpha(this.n2 * this.J);
            }
        }
        d02 d02Var = this.B2;
        if (d02Var != null) {
            d02Var.setTranslationX(d02Var.a);
        }
    }

    @Override // ayb
    public r04 getEditField() {
        return this.I0;
    }

    @Override // ayb
    public wx1 getParentFragment() {
        return this.H3;
    }

    public void d1() {
    }

    public void H0(Menu menu) {
    }

    public void l1(float f) {
    }

    public void n1(int i, int i2) {
    }

    @Override // fg4
    public final void u0(float f, int i) {
    }
}
