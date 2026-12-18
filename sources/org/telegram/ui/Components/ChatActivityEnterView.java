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

/* compiled from: r8-map-id-0fa3f9ba74c9093ab231540653aba3c6426b165421133f82afcc28c1ac56dfa3 */
/* loaded from: classes2.dex */
public class ChatActivityEnterView extends FrameLayout implements r18, k4b, imb, exb, df4, c6c {
    public static long i9 = 0;
    public static float j9 = 0.0f;
    public static WeakReference k9 = null;
    public static WeakReference l9 = null;
    public static LinearGradient m9 = null;
    public static float n9 = Float.NaN;
    public static float o9;
    public static boolean p9;
    public static final i83 q9 = new i83(0.3d, 0.0d, 0.15d, 1.0d);
    public float A0;
    public boolean A1;
    public final ImageView A2;
    public boolean A3;
    public boolean A4;
    public hn0 A5;
    public oc A6;
    public float A7;
    public Paint A8;
    public boolean B0;
    public float B1;
    public hz1 B2;
    public boolean B3;
    public final g B4;
    public final jsf B5;
    public et3 B6;
    public float B7;
    public boolean B8;
    public boolean C0;
    public float C1;
    public zy1 C2;
    public boolean C3;
    public final ro C4;
    public boolean C5;
    public int C6;
    public float C7;
    public int C8;
    public boolean D0;
    public float D1;
    public boolean D2;
    public int D3;
    public final Paint D4;
    public e02 D5;
    public boolean D6;
    public float D7;
    public int D8;
    public boolean E0;
    public int E1;
    public AnimatorSet E2;
    public boolean E3;
    public Drawable E4;
    public AnimatorSet E5;
    public boolean E6;
    public float E7;
    public boolean E8;
    public final HashMap F0;
    public final SparseArray F1;
    public RecordCircle F2;
    public final int[] F3;
    public Drawable F4;
    public boolean F5;
    public iz1 F6;
    public ValueAnimator F7;
    public boolean F8;
    public boolean G0;
    public boolean G1;
    public l G2;
    public final Activity G3;
    public Drawable G4;
    public bi9 G5;
    public long G6;
    public ValueAnimator G7;
    public g00 G8;
    public float H;
    public boolean H0;
    public boolean H1;
    public final fz1 H2;
    public final zw1 H3;
    public Drawable H4;
    public bi9 H5;
    public long H6;
    public ValueAnimator H7;
    public y56 H8;
    public float I;
    public yz1 I0;
    public long I1;
    public final Paint I2;
    public long I3;
    public Drawable I4;
    public ValueAnimator I5;
    public pr5 I6;
    public ValueAnimator I7;
    public float I8;
    public float J;
    public final k12 J0;
    public i83 J1;
    public byte J2;
    public boolean J3;
    public final RectF J4;
    public float J5;
    public boolean J6;
    public ValueAnimator J7;
    public long J8;
    public float K;
    public int K0;
    public long K1;
    public ox1 K2;
    public byte K3;
    public final Rect K4;
    public float K5;
    public final int[] K6;
    public long K7;
    public int K8;
    public float L;
    public iy1 L0;
    public boolean L1;
    public int L2;
    public ug7 L3;
    public final Rect L4;
    public long L5;
    public final int[] L6;
    public mzc L7;
    public int L8;
    public float M;
    public final jla M0;
    public boolean M1;
    public xq9 M2;
    public ug7 M3;
    public Drawable M4;
    public int M5;
    public final RectF M6;
    public n M7;
    public cu6 M8;
    public boolean N;
    public final gz1 N0;
    public jn0 N1;
    public Editable N2;
    public ow1 N3;
    public final f6c N4;
    public float N5;
    public rs3 N6;
    public hn0 N7;
    public long N8;
    public TLRPC.UserFull O;
    public int O0;
    public hn0 O1;
    public boolean O2;
    public ug7 O3;
    public final boolean O4;
    public edb O5;
    public final RectF O6;
    public final RectF O7;
    public float O8;
    public pr5 P;
    public ui7 P0;
    public hn0 P1;
    public boolean P2;
    public TLRPC.WebPage P3;
    public final iz1 P4;
    public float P5;
    public z8d P6;
    public final RectF P7;
    public final Paint P8;
    public pr5 Q;
    public long Q0;
    public final Paint Q1;
    public boolean Q2;
    public boolean Q3;
    public final uy1 Q4;
    public long Q5;
    public final RectF Q6;
    public final RectF Q7;
    public final LinearGradient Q8;
    public pr5 R;
    public tz1 R0;
    public float R1;
    public ug7 R2;
    public c12 R3;
    public final uy1 R4;
    public Bitmap R5;
    public String R6;
    public final RectF R7;
    public final Matrix R8;
    public boolean S;
    public ActionBarPopupWindow$ActionBarPopupWindowLayout S0;
    public ValueAnimator S1;
    public boolean S2;
    public v02 S3;
    public final uy1 S4;
    public float S5;
    public boolean S6;
    public final RectF S7;
    public final hn S8;
    public boolean T;
    public final ImageView T0;
    public final int[] T1;
    public TL_account.TL_businessChatLink T2;
    public TLRPC.TL_document T3;
    public final uy1 T4;
    public float T5;
    public boolean T6;
    public final Paint T7;
    public final hn T8;
    public int U;
    public final xy1 U0;
    public final int[] U1;
    public x02 U2;
    public String U3;
    public final uy1 U4;
    public float U5;
    public float U6;
    public final int[] U7;
    public hod U8;
    public k5 V;
    public final ImageView V0;
    public b9d V1;
    public TLRPC.ChatFull V2;
    public ug7 V3;
    public boolean V4;
    public float V5;
    public ValueAnimator V6;
    public final int[] V7;
    public e22 V8;
    public boolean W;
    public zy1 W0;
    public boolean W1;
    public boolean W2;
    public byc W3;
    public long W4;
    public float W5;
    public byte W6;
    public Drawable W7;
    public final ef4 W8;
    public boolean X0;
    public float X1;
    public int X2;
    public boolean X3;
    public float X4;
    public float X5;
    public boolean X6;
    public ValueAnimator X7;
    public final fo0 X8;
    public s02 Y0;
    public ValueAnimator Y1;
    public boolean Y2;
    public boolean Y3;
    public float Y4;
    public float Y5;
    public int Y6;
    public Bitmap Y7;
    public final fo0 Y8;
    public AnimatorSet Z0;
    public final vc Z1;
    public boolean Z2;
    public boolean Z3;
    public float Z4;
    public float Z5;
    public final ox1 Z6;
    public float Z7;
    public final fo0 Z8;
    public int a;
    public int a0;
    public boolean a1;
    public long a2;
    public boolean a3;
    public ug7 a4;
    public float a5;
    public boolean a6;
    public final iz1 a7;
    public ValueAnimator a8;
    public float a9;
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
    public float b9;
    public c8 c;
    public iy1 c0;
    public m12 c1;
    public SlideTextView c2;
    public boolean c3;
    public boolean c4;
    public float c5;
    public final Paint c6;
    public boolean c7;
    public final RectF c8;
    public float c9;
    public LinearLayout d;
    public bl1 d0;
    public final a d1;
    public i12 d2;
    public boolean d3;
    public boolean d4;
    public float d5;
    public boolean d6;
    public bi9 d7;
    public final RectF d8;
    public final int[] d9;
    public CharSequence e;
    public boolean e0;
    public boolean e1;
    public final l4b e2;
    public ug7 e3;
    public boolean e4;
    public float e5;
    public final ox1 e6;
    public final float[] e7;
    public final Rect e8;
    public final int[] e9;
    public String f;
    public NumberTextView f0;
    public final ez1 f1;
    public ViewGroup f2;
    public TLRPC.TL_replyKeyboardMarkup f3;
    public boolean f4;
    public float f5;
    public float f6;
    public final float[] f7;
    private final Path f8;
    public boolean f9;
    public int g0;
    public boolean g1;
    public int g2;
    public int g3;
    public int g4;
    public float g5;
    public float g6;
    public final int[] g7;
    public ArrayList g8;
    public int g9;
    public float h;
    public int h0;
    public b6 h1;
    public final y6c h2;
    public boolean h3;
    public boolean h4;
    public float h5;
    public float h6;
    public boolean h7;
    public boolean h8;
    public int h9;
    public a83 i0;
    public vy1 i1;
    public ViewPropertyAnimator i2;
    public PowerManager.WakeLock i3;
    public boolean i4;
    public float i5;
    public float i6;
    public iy1 i7;
    public final Paint i8;
    public Runnable j0;
    public jz1 j1;
    public final zy1 j2;
    public AnimatorSet j3;
    public final iz1 j4;
    public boolean j5;
    public float j6;
    public final mq2[] j7;
    public final Rect j8;
    public boolean k0;
    public ei9 k1;
    public final sc k2;
    public AnimatorSet k3;
    public final ah0 k4;
    public long k5;
    public boolean k6;
    public long k7;
    public final RectF k8;
    public boolean l0;
    public vl9 l1;
    public final ImageView l2;
    public AnimatorSet l3;
    public final uz1 l4;
    public boolean l5;
    public boolean l6;
    public byte l7;
    public bi9 l8;
    public String m0;
    public ns3 m1;
    public final ImageView m2;
    public AnimatorSet m3;
    public final b m4;
    public boolean m5;
    public boolean m6;
    public byte m7;
    public long m8;
    public float n;
    public String n0;
    public boolean n1;
    public float n2;
    public byte n3;
    public final d n4;
    public int n5;
    public boolean n6;
    public final int[] n7;
    public boolean n8;
    public ex1 o0;
    public boolean o1;
    public ImageView o2;
    public boolean o3;
    public final Paint o4;
    public long o5;
    public final Paint o6;
    public boolean o7;
    public Bitmap o8;
    public dr0 p0;
    public boolean p1;
    public zy1 p2;
    public int p3;
    public boolean p4;
    public boolean p5;
    public float p6;
    public final TextPaint p7;
    public long p8;
    public wz1 q0;
    public boolean q1;
    public final vy1 q2;
    public int q3;
    public boolean q4;
    public ValueAnimator q5;
    public boolean q6;
    public final Paint q7;
    public final RectF q8;
    public float r;
    public cr0 r0;
    public boolean r1;
    public final vy1 r2;
    public boolean r3;
    public boolean r4;
    public final TextPaint r5;
    public final ox1 r6;
    public final Paint r7;
    public final RectF r8;
    public float s;
    public boolean s0;
    public Drawable s1;
    public final vy1 s2;
    public int s3;
    public boolean s4;
    public final Paint s5;
    public c8 s6;
    public final Paint s7;
    public final Paint s8;
    public zoa t0;
    public final ox1 t1;
    public final ImageView t2;
    public final boolean t3;
    public AnimatorSet t4;
    public final Paint t5;
    public ArrayList t6;
    private final Path t7;
    public float t8;
    public oz1 u0;
    public s8d u1;
    public uz9 u2;
    public long u3;
    public float u4;
    private final Path u5;
    public boolean u6;
    private final Path u7;
    public final int[] u8;
    public ox1 v0;
    public boolean v1;
    public boolean v2;
    public float v3;
    public int v4;
    private final Path v5;
    public View v6;
    public final RectF v7;
    public boolean v8;
    public boolean w;
    public int w0;
    public boolean w1;
    public TL_iv.RichMessage w2;
    public float w3;
    public boolean w4;
    public final RectF w5;
    public boolean w6;
    public String w7;
    public final RectF w8;
    public Runnable x;
    public int x0;
    public float x1;
    public gz1 x2;
    public boolean x3;
    public AnimatedArrowDrawable x4;
    public final int[] x5;
    public boolean x6;
    public long x7;
    public boolean x8;
    public float y;
    public ox1 y0;
    public float y1;
    public View y2;
    public int y3;
    public boolean y4;
    public final int[] y5;
    public boolean y6;
    public boolean y7;
    public long y8;
    public ValueAnimator z0;
    public float z1;
    public p02 z2;
    public boolean z3;
    public boolean z4;
    public hn0 z5;
    public s55 z6;
    public boolean z7;
    public Paint z8;

    /* compiled from: r8-map-id-0fa3f9ba74c9093ab231540653aba3c6426b165421133f82afcc28c1ac56dfa3 */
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
        public final gm0 h;
        public final float[] h0;
        public final float[] i0;
        public final int[] j0;
        public float k0;
        public float l0;
        public long m0;
        public final gm0 n;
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
            gm0 gm0Var = new gm0(11, 360928);
            this.h = gm0Var;
            gm0 gm0Var2 = new gm0(12, 360928);
            this.n = gm0Var2;
            this.r = cm.O(41.0f);
            this.s = cm.M(30.0f);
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
            c2d.l(this, mVar);
            gm0Var.a = cm.M(47.0f);
            gm0Var.b = cm.M(55.0f);
            gm0Var.b();
            gm0Var2.a = cm.M(47.0f);
            gm0Var2.b = cm.M(55.0f);
            gm0Var2.b();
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
            return i < 0.5f ? cyb.C(i, 4.0f, i, i) : 1.0f - (((float) Math.pow((i * (-2.0f)) + 2.0f, 3.0d)) / 2.0f);
        }

        public static float g(float f) {
            float i = 1.0f - Utilities.i(f, 1.0f, 0.0f);
            return fr1.f(i, i, i, 1.0f);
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
            f6c f6cVar = chatActivityEnterView.N4;
            if (chatActivityEnterView.G4 != null) {
                return;
            }
            Drawable mutate = getResources().getDrawable(R.drawable.input_mic_pressed).mutate();
            chatActivityEnterView.G4 = mutate;
            int i = j6c.Nf;
            PorterDuff.Mode mode = PorterDuff.Mode.MULTIPLY;
            m7c.x(this, mutate, i, f6cVar, mode);
            Drawable mutate2 = getResources().getDrawable(R.drawable.input_video_pressed).mutate();
            chatActivityEnterView.H4 = mutate2;
            m7c.x(this, mutate2, i, f6cVar, mode);
            Drawable mutate3 = getResources().getDrawable(R.drawable.send_plane_24).mutate();
            chatActivityEnterView.I4 = mutate3;
            m7c.x(this, mutate3, i, f6cVar, mode);
            Drawable mutate4 = getResources().getDrawable(R.drawable.input_mic).mutate();
            chatActivityEnterView.E4 = mutate4;
            int i2 = j6c.Fl;
            m7c.x(this, mutate4, i2, f6cVar, mode);
            Drawable mutate5 = getResources().getDrawable(R.drawable.input_video).mutate();
            chatActivityEnterView.F4 = mutate5;
            m7c.x(this, mutate5, i2, f6cVar, mode);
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
                        drawable.setAlpha(v18.d4);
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
            float min = Math.min(measuredHeight - y, cm.M(32.0f));
            float f16 = (y + measuredHeight) / 2.0f;
            float O = cm.O(19.0f);
            float[] fArr = this.h0;
            boolean K0 = chatActivityEnterView.K0(fArr);
            int[] iArr5 = this.f0;
            if (K0) {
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
                    f4 = ((aVar.getWidth() + (r9[0] - iArr5[0])) - cm.O(3.0f)) - O;
                    f5 = ((aVar.getHeight() + (r9[1] - iArr5[1])) - cm.O(3.0f)) - O;
                }
                z = false;
            }
            float f18 = f(f13 / 0.62f);
            float f19 = f13 - 0.5f;
            float max = 0.56f * Math.max(0.0f, f19);
            float k = k(max, 5.2f);
            float k2 = k(max - 0.02f, 4.4f);
            float f20 = ((0.07f * k * (1.0f - f(f19 / 0.32f))) + 1.0f) * cm.U1(f3, O, f18);
            float U1 = cm.U1(f, f4, f18);
            float U12 = cm.U1(f2, f5, f18);
            float g = g(f13 / 0.58f);
            float f21 = f13 / 0.5f;
            float B = cyb.B(k2, 0.09f, 1.0f, cm.U1(Math.min(min, f20 * 1.1f) * 0.8f, min, g(f21)));
            float M = cm.M(16.0f);
            if (f13 < 0.5f) {
                f6 = B;
                cos = cm.U1(U1 - (f20 * 0.35f), x2 - M, g(f21));
            } else {
                f6 = B;
                cos = x2 - (M * ((float) (Math.cos(((max * 3.141592653589793d) * 2.0d) * 2.6d) * Math.exp((-max) * 13.0f))));
            }
            float U13 = cm.U1((U1 - (f20 * 0.35f)) - f6, x, f((f13 - 0.16f) / 0.6f)) - (cm.M(5.0f) * k2);
            float U14 = cm.U1(U12, f16, g);
            float min2 = Math.min(U13, cos - f6);
            float f22 = f6 / 2.0f;
            RectF rectF = this.e0;
            rectF.set(min2, U14 - f22, cos, U14 + f22);
            int f23 = lq2.f(f((f13 - 0.6f) / 0.4f), chatActivityEnterView.L0(j6c.Of), chatActivityEnterView.L0(j6c.Je));
            Paint paint3 = this.d0;
            paint3.setColor(f23);
            paint3.setAlpha((int) (this.H * 1.0f));
            this.c0.rewind();
            Path path = this.c0;
            Path.Direction direction = Path.Direction.CW;
            path.addCircle(U1, U12, f20, direction);
            float f24 = cos - f22;
            if (f13 < 0.5f) {
                paint = paint3;
                float max2 = Math.max(cm.O(0.6f), 0.85f * f22 * ((float) Math.pow(1.0d - Math.pow(f21, 1.4d), 1.2d)));
                Path path2 = this.c0;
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
                    path2.cubicTo(cm.U1(cos2, f26, 0.55f), cm.U1(sin, f28, 0.9f), cm.U1(f26, cos2, 0.3f), f28, f26, f28);
                    path2.cubicTo(cm.U1(f26, cos3, 0.3f), f28, cm.U1(cos3, f26, 0.55f), cm.U1(sin3, f28, 0.9f), cos3, sin3);
                    path2.lineTo(cos3, sin4);
                    float f29 = f27 + max2;
                    path2.cubicTo(cm.U1(cos3, f26, 0.55f), cm.U1(sin4, f29, 0.9f), cm.U1(f26, cos3, 0.3f), f29, f26, f29);
                    path2.cubicTo(cm.U1(f26, cos2, 0.3f), f29, cm.U1(cos2, f26, 0.55f), cm.U1(sin2, f29, 0.9f), cos2, sin2);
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
                chatActivityEnterView.l1.getLocationInWindow(iArr);
                rectF2.set(rectF);
                rectF2.offset(r2[0] - r9[0], r2[1] - r9[1]);
                vl9 vl9Var = chatActivityEnterView.l1;
                float g2 = (g(f19 / 0.5f) * 0.65f) + 0.35f;
                vl9Var.T.set(rectF2);
                vl9Var.U = g2;
                vl9Var.invalidate();
            } else {
                this.c0.addRoundRect(rectF, f22, f22, direction);
                vl9 vl9Var2 = chatActivityEnterView.l1;
                vl9Var2.T.set(rectF);
                vl9Var2.U = -1.0f;
                vl9Var2.invalidate();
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
                    centerX = cm.U1(centerX, f33, f12);
                    f32 = cm.U1(f32, f34, f12);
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
                vl9 vl9Var3 = chatActivityEnterView.l1;
                vl9Var3.T.set(rectF2);
                vl9Var3.U = f11;
                vl9Var3.invalidate();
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
            chatActivityEnterView.a1();
            chatActivityEnterView.d5 = 0.0f;
            chatActivityEnterView.Y4 = 0.0f;
            chatActivityEnterView.X4 = 0.0f;
            chatActivityEnterView.V4 = false;
            this.f = (z && chatActivityEnterView.y7) ? 1.0f : 0.0f;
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
            int i = j6c.Of;
            paint.setColor(chatActivityEnterView.L0(i));
            this.h.d.setColor(lq2.o(chatActivityEnterView.L0(i), 38));
            this.n.d.setColor(lq2.o(chatActivityEnterView.L0(i), 76));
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
            dd2 H0;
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
            vl9 vl9Var;
            vl9 vl9Var2;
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
                    float f29 = ChatActivityEnterView.j9;
                    Paint paint3 = chatActivityEnterView.c6;
                    if (chatActivityEnterView.a6) {
                        if (chatActivityEnterView.R5 != null) {
                            float currentAnimationTimeMillis = (chatActivityEnterView.P5 != 0.0f ? AnimationUtils.currentAnimationTimeMillis() - chatActivityEnterView.Q5 : chatActivityEnterView.W5) / 1000.0f;
                            float i4 = Utilities.i((currentAnimationTimeMillis - 0.04f) / (chatActivityEnterView.P5 != 0.0f ? 0.12f : 0.2f), 1.0f, 0.0f);
                            float U1 = cm.U1(chatActivityEnterView.U5, chatActivityEnterView.V5, i4);
                            if (i4 < 1.0f) {
                                canvas.save();
                                canvas.translate(Math.min(currentAnimationTimeMillis, 0.09f) * chatActivityEnterView.P5, 0.0f);
                                canvas.clipRect(U1, chatActivityEnterView.T5, chatActivityEnterView.S5 + chatActivityEnterView.R5.getWidth(), chatActivityEnterView.T5 + chatActivityEnterView.R5.getHeight());
                                paint3.setAlpha((int) ((1.0f - ChatActivityEnterView.s3(0.015f, 0.09f, currentAnimationTimeMillis)) * 255.0f));
                                canvas.drawBitmap(chatActivityEnterView.R5, chatActivityEnterView.S5, chatActivityEnterView.T5, paint3);
                                canvas.restore();
                            }
                        }
                        edb edbVar = chatActivityEnterView.O5;
                        if (edbVar != null && edbVar.b(canvas, 1.0f)) {
                            invalidate();
                        }
                    }
                    this.d = System.currentTimeMillis();
                } else {
                    boolean z7 = chatActivityEnterView.y7;
                    int[] iArr3 = chatActivityEnterView.U1;
                    int[] iArr4 = chatActivityEnterView.T1;
                    Rect rect3 = chatActivityEnterView.K4;
                    Paint paint4 = chatActivityEnterView.D4;
                    if (z7) {
                        if (!chatActivityEnterView.P2() || (chatActivityEnterView.z7 && AnimationUtils.currentAnimationTimeMillis() - chatActivityEnterView.K7 < 480)) {
                            float measuredWidth = getMeasuredWidth() - cm.N(26.0f);
                            float M2 = cm.M(170.0f);
                            chatActivityEnterView.W2(false);
                            int[] iArr5 = chatActivityEnterView.V7;
                            getLocationInWindow(iArr5);
                            int[] iArr6 = chatActivityEnterView.U7;
                            chatActivityEnterView.getLocationInWindow(iArr6);
                            float f30 = iArr6[0] - iArr5[0];
                            float f31 = iArr6[1] - iArr5[1];
                            float f32 = chatActivityEnterView.B7;
                            float f33 = chatActivityEnterView.C7;
                            float O = cm.O(45.0f);
                            RectF rectF = chatActivityEnterView.S7;
                            float U12 = cm.U1(measuredWidth, rectF.centerX() + f30, f32);
                            float U13 = cm.U1(M2, rectF.centerY() + f31, f32);
                            mzc mzcVar = chatActivityEnterView.L7;
                            if (mzcVar == null) {
                                mzcVar = new mzc();
                                chatActivityEnterView.L7 = mzcVar;
                            }
                            mzcVar.a(U12, U13, cm.U1(1.0f, 0.3f, f33), Utilities.i(1.0f - f33, 1.0f, 0.0f), chatActivityEnterView.L0(j6c.Je), canvas);
                            float f34 = O * 2.0f;
                            float U14 = cm.U1(f34, cm.M(38.0f), f33);
                            float U15 = cm.U1(f34, cm.M(38.0f), f33);
                            RectF rectF2 = chatActivityEnterView.w8;
                            float f35 = U14 / 2.0f;
                            float f36 = U15 / 2.0f;
                            rectF2.set(U12 - f35, U13 - f36, U12 + f35, U13 + f36);
                            chatActivityEnterView.R2(canvas, rectF2, cm.U1(1.4f, 1.0f, f33), chatActivityEnterView.P2() ? chatActivityEnterView.E7 : 1.0f);
                            invalidate();
                            chatActivityEnterView.invalidate();
                        }
                        this.d = System.currentTimeMillis();
                    } else {
                        int measuredWidth2 = getMeasuredWidth() - cm.N(26.0f);
                        int M3 = (int) (cm.M(170.0f) + 0.0f);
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
                            if (!chatActivityEnterView.i3() || this.l0 > 0.0f) {
                                invalidate();
                            }
                        } else {
                            f = 0.0f;
                        }
                        float interpolation = chatActivityEnterView.l5 ? i83.g.getInterpolation(1.0f - chatActivityEnterView.a5) * 0.7f : (chatActivityEnterView.a5 * 0.3f) + 0.7f;
                        float f44 = this.s * this.a;
                        float f45 = this.r;
                        float f46 = (f44 + f45) * f39 * interpolation;
                        boolean i32 = chatActivityEnterView.i3();
                        if (i32) {
                            f46 = cm.O(45.0f) * f39 * interpolation;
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
                                    C = xv2.C(f48, 0.38f, 0.25f, 0.0f);
                                }
                                this.e = Math.max(f27, ((chatActivityEnterView.g5 - 0.38f) - f28) / 0.37f);
                                i83 i83Var = i83.j;
                                float interpolation2 = i83Var.getInterpolation(f49);
                                float interpolation3 = i83Var.getInterpolation(C);
                                this.e = i83Var.getInterpolation(this.e);
                                float M4 = cm.M(8.0f);
                                f4 = nk4.z(1.0f, interpolation3, ((cm.M(16.0f) * interpolation2) + f46) - M4, M4);
                                f5 = interpolation2;
                                iArr2 = iArr4;
                                f3 = interpolation3;
                                f6 = 0.0f;
                                f8 = 1.0f;
                                f7 = 0.0f;
                                if (chatActivityEnterView.k0()) {
                                    f10 = f5;
                                } else {
                                    f10 = f5;
                                    if (chatActivityEnterView.U6 > f7 && chatActivityEnterView.d5 == f7) {
                                        float M5 = cm.M(19.0f);
                                        if (chatActivityEnterView.K0(fArr2)) {
                                            M5 = fArr2[i];
                                        }
                                        f11 = f6;
                                        f4 = cm.U1(f4, M5, chatActivityEnterView.U6);
                                        if (this.e > 0.0f) {
                                            f12 = f8;
                                            paint4.setColor(lq2.f(this.e, chatActivityEnterView.L0(j6c.Of), chatActivityEnterView.L0(j6c.Vf)));
                                        } else {
                                            f12 = f8;
                                            paint4.setColor(chatActivityEnterView.L0(j6c.Of));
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
                                            int z8 = fr1.z(i5, measuredWidth2, drawable);
                                            fArr = fArr2;
                                            int y = fr1.y(i5, M3, drawable);
                                            f14 = f3;
                                            int w = fr1.w(i5, measuredWidth2, drawable);
                                            paint = paint4;
                                            int j = fr1.j(i5, M3, drawable);
                                            rect = rect3;
                                            rect.set(z8, y, w, j);
                                            if (drawable8 != null) {
                                                drawable8.setBounds(fr1.z(2, measuredWidth2, drawable8), fr1.y(2, M3, drawable8), fr1.w(2, measuredWidth2, drawable8), fr1.j(2, M3, drawable8));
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
                                            rect.set(measuredWidth2 - cm.M(12.0f), M3 - cm.M(12.0f), cm.M(12.0f) + measuredWidth2, cm.M(12.0f) + M3);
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
                                        e = fk6.e(360928);
                                        gm0 gm0Var = this.n;
                                        gm0 gm0Var2 = this.h;
                                        if (e) {
                                            gm0Var2.a = cm.M(47.0f);
                                            f17 = 0.01f;
                                            gm0Var2.b = (cm.M(15.0f) * 0.6f) + cm.M(47.0f);
                                            gm0Var.a = cm.M(50.0f);
                                            gm0Var.b = (cm.M(f15) * 0.6f) + cm.M(50.0f);
                                            gm0Var.f(currentTimeMillis);
                                            gm0Var.e(gm0Var.t, 1.01f);
                                            gm0Var2.f(currentTimeMillis);
                                            gm0Var2.e(gm0Var2.t, 1.02f);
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
                                                f19 = 1.0f - i83.g.getInterpolation(Math.min(1.0f, f57));
                                                f20 = (!chatActivityEnterView.k0() ? f18 - chatActivityEnterView.U6 : f18) * f19;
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
                                                z2 = Build.VERSION.SDK_INT < 33 && (lVar = chatActivityEnterView.G2) != null && lVar.T0 && j6c.I.o() && cm.B(chatActivityEnterView.L0(j6c.X5)) < 0.5f && (chatActivityEnterView.x3 || chatActivityEnterView.d5 != 0.0f || chatActivityEnterView.g5 != 0.0f || chatActivityEnterView.l5);
                                                float f59 = ChatActivityEnterView.j9;
                                                H0 = chatActivityEnterView.H0();
                                                Drawable drawable10 = drawable9;
                                                if (z2 || H0 == null) {
                                                    drawable3 = drawable;
                                                    if (this.l0 > 0.0f && H0 != null) {
                                                        H0.invalidate();
                                                    }
                                                    this.l0 = 0.0f;
                                                    this.n0 = 0L;
                                                } else {
                                                    if (this.n0 == 0 || uptimeMillis - this.m0 > 300) {
                                                        this.n0 = uptimeMillis;
                                                        this.o0 = 1.0f;
                                                        z8d z8dVar = chatActivityEnterView.P6;
                                                        if (z8dVar == null) {
                                                            z8dVar = new z8d();
                                                            chatActivityEnterView.P6 = z8dVar;
                                                        }
                                                        if (H0.h == null) {
                                                            H0.h = new g21((Object) chatActivityEnterView, (Object) H0, (byte) 20);
                                                        }
                                                        z8dVar.e = uptimeMillis;
                                                        z8dVar.c = 0.0f;
                                                        z8dVar.d = uptimeMillis;
                                                        for (int i6 = 0; i6 < 160; i6++) {
                                                            z8dVar.o[i6] = false;
                                                        }
                                                        z8dVar.u = 0L;
                                                        z8dVar.p = 0.0f;
                                                    }
                                                    float min = Math.min(50.0f, Math.max(0.0f, uptimeMillis - this.m0));
                                                    ns3 ns3Var = chatActivityEnterView.m1;
                                                    if (ns3Var == null || !ns3Var.q() || chatActivityEnterView.H1) {
                                                        drawable3 = drawable;
                                                    } else {
                                                        drawable3 = drawable;
                                                        this.o0 = fr1.v(min, f16, this.o0, 0.0f);
                                                    }
                                                    float c = c(f22) * i83.g.getInterpolation(c((uptimeMillis - this.n0) / 200.0f)) * this.o0;
                                                    if (c > 0.0f || this.l0 > 0.0f) {
                                                        H0.invalidate();
                                                    }
                                                    this.l0 = c;
                                                    this.m0 = uptimeMillis;
                                                }
                                                if (fk6.e(360928) && f14 != 1.0f && ((f11 < 0.4f || (chatActivityEnterView.H1 && f20 > f17)) && f24 > 0.0f && !chatActivityEnterView.l5)) {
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
                                                    z5 = nk4.z(!z4 ? 1.0f : 0.0f, f62, 0.18f, f62);
                                                    this.a0 = z5;
                                                    if (Math.abs((!z4 ? 1.0f : 0.0f) - z5) > f17) {
                                                        invalidate();
                                                    }
                                                    if (!i32 && !this.Q) {
                                                        float interpolation4 = i83.g.getInterpolation(this.L);
                                                        this.T = true;
                                                        this.U = i2 + chatActivityEnterView.n5;
                                                        this.V = f37;
                                                        this.W = f20 * chatActivityEnterView.Y4 * f21 * f24 * interpolation4;
                                                        if (this.L < 1.0f || this.l0 > 0.0f) {
                                                            invalidate();
                                                        }
                                                    } else if (!this.Q && this.a0 < 0.99f) {
                                                        float interpolation5 = (1.0f - this.a0) * i83.g.getInterpolation(this.L);
                                                        int save = canvas.save();
                                                        float A = cyb.A(gm0Var.t, 1.4f, 0.878f, chatActivityEnterView.Y4 * f20 * f21 * f24 * interpolation5);
                                                        canvas.scale(A, A, i2 + chatActivityEnterView.n5, f37);
                                                        gm0Var.a(i2 + chatActivityEnterView.n5, f37, canvas, gm0Var.d);
                                                        canvas.restoreToCount(save);
                                                        float A2 = cyb.A(gm0Var2.t, 1.4f, 0.926f, chatActivityEnterView.Y4 * f20 * f21 * f24 * interpolation5);
                                                        int save2 = canvas.save();
                                                        canvas.scale(A2, A2, i2 + chatActivityEnterView.n5, f37);
                                                        gm0Var2.a(i2 + chatActivityEnterView.n5, f37, canvas, gm0Var2.d);
                                                        canvas.restoreToCount(save2);
                                                    }
                                                }
                                                if (chatActivityEnterView.l5 && chatActivityEnterView.a5 < 1.0f) {
                                                    f4 = Math.max(f4, cm.M(19.0f));
                                                }
                                                float f63 = f4;
                                                if (this.Q) {
                                                    paint2 = paint;
                                                    paint2.setAlpha((int) (this.H * f12));
                                                    if (chatActivityEnterView.Y4 == 1.0f) {
                                                        float f64 = chatActivityEnterView.g5;
                                                        boolean z9 = (f64 == 0.0f || !chatActivityEnterView.M1 || chatActivityEnterView.g1 || (vl9Var2 = chatActivityEnterView.l1) == null || vl9Var2.V) ? false : true;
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
                                                            } else if (chatActivityEnterView.g1 || this.e <= 0.0f || (vl9Var = chatActivityEnterView.l1) == null || (chatActivityEnterView.M1 && vl9Var.V)) {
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
                                                                for (View view = (View) vl9Var.getParent(); view != getParent(); view = (View) view.getParent()) {
                                                                    i7 = (int) (view.getY() + i7);
                                                                    i8 = (int) (view.getX() + i8);
                                                                }
                                                                float f71 = i7;
                                                                float y2 = (vl9Var.getY() + f71) - getY();
                                                                float y3 = ((vl9Var.getY() + vl9Var.getMeasuredHeight()) + f71) - getY();
                                                                float f72 = i8;
                                                                float x = (((vl9Var.getX() + vl9Var.getMeasuredWidth()) + f72) - getX()) - chatActivityEnterView.M;
                                                                float x2 = ((vl9Var.getX() + f72) - getX()) + chatActivityEnterView.M;
                                                                rect2 = rect;
                                                                if (!chatActivityEnterView.g1) {
                                                                    vl9Var.getMeasuredHeight();
                                                                }
                                                                float U16 = cm.U1(f67, y2, this.e);
                                                                float U17 = cm.U1(f66, y3, this.e);
                                                                float U18 = cm.U1(f70, x2, this.e);
                                                                float U19 = cm.U1(f69, x, this.e);
                                                                RectF rectF3 = this.w;
                                                                rectF3.set(U18, U16, U19, U17);
                                                                if (chatActivityEnterView.M1) {
                                                                    getLocationInWindow(iArr2);
                                                                    chatActivityEnterView.l1.getLocationInWindow(iArr);
                                                                    rectF3.offset(r2[0] - r4[0], r2[1] - r4[1]);
                                                                    vl9 vl9Var3 = chatActivityEnterView.l1;
                                                                    float f73 = this.e;
                                                                    vl9Var3.T.set(rectF3);
                                                                    vl9Var3.U = f73;
                                                                    vl9Var3.invalidate();
                                                                } else {
                                                                    chatActivityEnterView.l1.a(canvas, rectF3, this.e);
                                                                }
                                                            }
                                                            if (z3) {
                                                                int save3 = canvas.save();
                                                                float f74 = f26 - f11;
                                                                canvas.translate(chatActivityEnterView.n5, 0.0f);
                                                                this.k0 = c((f63 - cm.M(19.0f)) / Math.max(f26, f2 - cm.M(19.0f)));
                                                                int h = (int) nk4.h(f26, f14, f74, 255.0f);
                                                                if (chatActivityEnterView.g5 != 0.0f && drawable6 == chatActivityEnterView.I4 && chatActivityEnterView.M1) {
                                                                    float[] fArr3 = fArr;
                                                                    if (chatActivityEnterView.K0(fArr3)) {
                                                                        getLocationInWindow(this.j0);
                                                                        int intrinsicWidth = drawable6.getIntrinsicWidth();
                                                                        int intrinsicHeight = drawable6.getIntrinsicHeight();
                                                                        float f75 = (fArr3[3] - r2[0]) - chatActivityEnterView.n5;
                                                                        float f76 = fArr3[4] - r2[1];
                                                                        Rect rect4 = rect2;
                                                                        float f77 = rect4.left;
                                                                        float f78 = rect4.top;
                                                                        float f79 = f10;
                                                                        int round = Math.round(cm.U1(f77, f75, f79));
                                                                        int round2 = Math.round(cm.U1(f78, f76, f79));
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
                                                                    float U110 = cm.U1(0.6f, 1.0f, this.a0) * cm.O(6.5f);
                                                                    Paint paint5 = this.b0;
                                                                    paint5.setColor(-1);
                                                                    paint5.setAlpha((int) (f81 * this.a0));
                                                                    RectF rectF4 = cm.P;
                                                                    i3 = i2;
                                                                    float f82 = i3;
                                                                    rectF4.set(f82 - U110, f37 - U110, f82 + U110, U110 + f37);
                                                                    canvas.drawRoundRect(rectF4, cm.O(3.0f), cm.O(3.0f), paint5);
                                                                    drawable4 = drawable12;
                                                                }
                                                                canvas.restoreToCount(save3);
                                                                if (chatActivityEnterView.Y4 != 1.0f) {
                                                                    canvas.drawCircle(chatActivityEnterView.n5 + i3, f37, f63, paint2);
                                                                    float f83 = chatActivityEnterView.l5 ? 1.0f - chatActivityEnterView.a5 : 1.0f;
                                                                    int save4 = canvas.save();
                                                                    canvas.translate(chatActivityEnterView.n5, 0.0f);
                                                                    this.k0 = c((f63 - cm.M(19.0f)) / Math.max(1.0f, f2 - cm.M(19.0f)));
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
                                        f20 = (!chatActivityEnterView.k0() ? f18 - chatActivityEnterView.U6 : f18) * f19;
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
                                        float f592 = ChatActivityEnterView.j9;
                                        H0 = chatActivityEnterView.H0();
                                        Drawable drawable102 = drawable92;
                                        if (z2) {
                                        }
                                        drawable3 = drawable;
                                        if (this.l0 > 0.0f) {
                                            H0.invalidate();
                                        }
                                        this.l0 = 0.0f;
                                        this.n0 = 0L;
                                        if (fk6.e(360928)) {
                                            if (this.M) {
                                            }
                                            float f622 = this.a0;
                                            z4 = chatActivityEnterView.w1;
                                            z5 = nk4.z(!z4 ? 1.0f : 0.0f, f622, 0.18f, f622);
                                            this.a0 = z5;
                                            if (Math.abs((!z4 ? 1.0f : 0.0f) - z5) > f17) {
                                            }
                                            if (!i32) {
                                            }
                                            if (!this.Q) {
                                                float interpolation52 = (1.0f - this.a0) * i83.g.getInterpolation(this.L);
                                                int save5 = canvas.save();
                                                float A3 = cyb.A(gm0Var.t, 1.4f, 0.878f, chatActivityEnterView.Y4 * f20 * f21 * f24 * interpolation52);
                                                canvas.scale(A3, A3, i2 + chatActivityEnterView.n5, f37);
                                                gm0Var.a(i2 + chatActivityEnterView.n5, f37, canvas, gm0Var.d);
                                                canvas.restoreToCount(save5);
                                                float A22 = cyb.A(gm0Var2.t, 1.4f, 0.926f, chatActivityEnterView.Y4 * f20 * f21 * f24 * interpolation52);
                                                int save22 = canvas.save();
                                                canvas.scale(A22, A22, i2 + chatActivityEnterView.n5, f37);
                                                gm0Var2.a(i2 + chatActivityEnterView.n5, f37, canvas, gm0Var2.d);
                                                canvas.restoreToCount(save22);
                                            }
                                        }
                                        if (chatActivityEnterView.l5) {
                                            f4 = Math.max(f4, cm.M(19.0f));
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
                                e = fk6.e(360928);
                                gm0 gm0Var3 = this.n;
                                gm0 gm0Var22 = this.h;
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
                                f20 = (!chatActivityEnterView.k0() ? f18 - chatActivityEnterView.U6 : f18) * f19;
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
                                float f5922 = ChatActivityEnterView.j9;
                                H0 = chatActivityEnterView.H0();
                                Drawable drawable1022 = drawable922;
                                if (z2) {
                                }
                                drawable3 = drawable;
                                if (this.l0 > 0.0f) {
                                }
                                this.l0 = 0.0f;
                                this.n0 = 0L;
                                if (fk6.e(360928)) {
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
                            if (chatActivityEnterView.k0()) {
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
                            e = fk6.e(360928);
                            gm0 gm0Var32 = this.n;
                            gm0 gm0Var222 = this.h;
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
                            f20 = (!chatActivityEnterView.k0() ? f18 - chatActivityEnterView.U6 : f18) * f19;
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
                            float f59222 = ChatActivityEnterView.j9;
                            H0 = chatActivityEnterView.H0();
                            Drawable drawable10222 = drawable9222;
                            if (z2) {
                            }
                            drawable3 = drawable;
                            if (this.l0 > 0.0f) {
                            }
                            this.l0 = 0.0f;
                            this.n0 = 0L;
                            if (fk6.e(360928)) {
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
                                f84 = xv2.C(f84, 0.6f, 0.4f, 0.0f);
                            }
                            i83 i83Var2 = i83.j;
                            float interpolation6 = i83Var2.getInterpolation(f85);
                            float interpolation7 = i83Var2.getInterpolation(f84);
                            if (!chatActivityEnterView.k0()) {
                                M = (cm.M(16.0f) * interpolation6) + f46;
                            } else if (chatActivityEnterView.U6 > f9) {
                                float M6 = cm.M(19.0f);
                                if (chatActivityEnterView.K0(fArr2)) {
                                    M6 = fArr2[i];
                                }
                                M = cm.U1(f46, M6, chatActivityEnterView.U6);
                            } else {
                                M = f46;
                            }
                            f4 = M * (1.0f - interpolation7);
                            if (fk6.e(360928)) {
                                float f86 = chatActivityEnterView.d5;
                                if (f86 > 0.6f) {
                                    f3 = 0.0f;
                                    f8 = Math.max(0.0f, 1.0f - ((f86 - 0.6f) / 0.4f));
                                    f6 = interpolation7;
                                    f5 = interpolation6;
                                    f7 = 0.0f;
                                    if (chatActivityEnterView.k0()) {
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
                                    e = fk6.e(360928);
                                    gm0 gm0Var322 = this.n;
                                    gm0 gm0Var2222 = this.h;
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
                                    f20 = (!chatActivityEnterView.k0() ? f18 - chatActivityEnterView.U6 : f18) * f19;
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
                                    float f592222 = ChatActivityEnterView.j9;
                                    H0 = chatActivityEnterView.H0();
                                    Drawable drawable102222 = drawable92222;
                                    if (z2) {
                                    }
                                    drawable3 = drawable;
                                    if (this.l0 > 0.0f) {
                                    }
                                    this.l0 = 0.0f;
                                    this.n0 = 0L;
                                    if (fk6.e(360928)) {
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
                        if (chatActivityEnterView.k0()) {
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
                        e = fk6.e(360928);
                        gm0 gm0Var3222 = this.n;
                        gm0 gm0Var22222 = this.h;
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
                        f20 = (!chatActivityEnterView.k0() ? f18 - chatActivityEnterView.U6 : f18) * f19;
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
                        float f5922222 = ChatActivityEnterView.j9;
                        H0 = chatActivityEnterView.H0();
                        Drawable drawable1022222 = drawable922222;
                        if (z2) {
                        }
                        drawable3 = drawable;
                        if (this.l0 > 0.0f) {
                        }
                        this.l0 = 0.0f;
                        this.n0 = 0L;
                        if (fk6.e(360928)) {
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
            n nVar = chatActivityEnterView.M7;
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
            super.onMeasure(i, View.MeasureSpec.makeMeasureSpec(cm.M(194.0f), TLObject.FLAG_30));
            float measuredWidth = getMeasuredWidth() * 0.35f;
            if (measuredWidth > cm.M(140.0f)) {
                measuredWidth = cm.M(140.0f);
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
    /* compiled from: r8-map-id-0fa3f9ba74c9093ab231540653aba3c6426b165421133f82afcc28c1ac56dfa3 */
    public class SlideTextView extends View {
        public StaticLayout H;
        public StaticLayout I;
        public boolean J;
        public boolean K;
        public final Rect L;
        public w2a M;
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
            boolean z = cm.q.x <= cm.M(320.0f);
            this.O = z;
            TextPaint textPaint = new TextPaint(1);
            this.a = textPaint;
            textPaint.setTextSize(cm.M(z ? 13.0f : 15.0f));
            TextPaint textPaint2 = new TextPaint(1);
            this.b = textPaint2;
            le9.p(textPaint2, cm.M(15.0f));
            int i = j6c.Fl;
            float f = ChatActivityEnterView.j9;
            paint.setColor(ChatActivityEnterView.this.L0(i));
            paint.setStyle(Paint.Style.STROKE);
            paint.setStrokeWidth(cm.O(z ? 1.0f : 1.6f));
            paint.setStrokeCap(Paint.Cap.ROUND);
            paint.setStrokeJoin(Paint.Join.ROUND);
            String M0 = on6.M0(2131744911, null);
            this.d = M0;
            String M02 = on6.M0(2131752564, "Cancel");
            this.e = M02;
            this.x = M0.toLowerCase().indexOf(M02.toLowerCase());
            b();
        }

        public final void a() {
            this.r = 1.0f;
        }

        public final void b() {
            int i = j6c.Yf;
            float f = ChatActivityEnterView.j9;
            ChatActivityEnterView chatActivityEnterView = ChatActivityEnterView.this;
            int L0 = chatActivityEnterView.L0(i);
            TextPaint textPaint = this.a;
            textPaint.setColor(L0);
            int i2 = j6c.Xf;
            int L02 = chatActivityEnterView.L0(i2);
            this.b.setColor(L02);
            textPaint.getAlpha();
            this.s = r4.getAlpha();
            w2a f0 = j6c.f0(cm.M(60.0f), 0, lq2.o(chatActivityEnterView.L0(i2), 26));
            this.M = f0;
            f0.setCallback(this);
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
            w2a w2aVar = this.M;
            if (w2aVar != null) {
                w2aVar.jumpToCurrentState();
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
                int M2 = cm.M(16.0f) + staticLayout.getWidth();
                int L0 = (cm.B(chatActivityEnterView.L0(j6c.X5)) >= 0.5f || (lVar = chatActivityEnterView.G2) == null) ? chatActivityEnterView.L0(j6c.Yf) : lVar.s.getColor();
                TextPaint textPaint = this.a;
                textPaint.setColor(L0);
                boolean i3 = chatActivityEnterView.i3();
                float alpha = Color.alpha(L0);
                float f9 = this.n;
                textPaint.setAlpha((int) (alpha * (i3 ? Utilities.i(1.0f - (f9 / 0.4f), 1.0f, 0.0f) : 1.0f - f9) * this.r));
                float f10 = this.s;
                float f11 = this.n;
                if (i3) {
                    f11 = Utilities.i((f11 - 0.4f) / 0.6f, 1.0f, 0.0f);
                }
                this.b.setAlpha((int) (f10 * f11));
                int color = textPaint.getColor();
                Paint paint = this.c;
                paint.setColor(color);
                boolean z = this.O;
                if (z) {
                    this.w = cm.M(16.0f);
                } else {
                    System.currentTimeMillis();
                    System.currentTimeMillis();
                    if (this.n == 0.0f && this.r > 0.8f) {
                        float currentTimeMillis = (System.currentTimeMillis() % 2000) / 2000.0f;
                        this.w = (-cm.M(6.0f)) * (currentTimeMillis < 0.5f ? (currentTimeMillis * 4.0f) - 1.0f : 3.0f - (currentTimeMillis * 4.0f));
                    }
                }
                int i4 = this.x;
                boolean z2 = i4 >= 0;
                int M3 = cm.M(5.0f) + ((int) ((getMeasuredWidth() - this.f) / 2.0f));
                int measuredWidth = (int) ((getMeasuredWidth() - this.h) / 2.0f);
                if (z2) {
                    float primaryHorizontal = this.H.getPrimaryHorizontal(i4);
                    f = (M3 + primaryHorizontal) - measuredWidth;
                    f2 = primaryHorizontal;
                } else {
                    f = 0.0f;
                    f2 = 0.0f;
                }
                float f12 = M3;
                float f13 = this.w;
                float f14 = this.n;
                float M4 = (((((1.0f - f14) * f13) * this.r) + f12) - (f * f14)) + cm.M(16.0f);
                float M5 = z2 ? 0.0f : this.n * cm.M(12.0f);
                if (this.n != 1.0f) {
                    boolean i32 = chatActivityEnterView.i3();
                    float translationX = (chatActivityEnterView.F2.getTranslationX() * 0.3f) + ((1.0f - this.r) * ((-getMeasuredWidth()) / 4.0f));
                    if (i32) {
                        float min = Math.min(0.0f, translationX);
                        float M6 = cm.M(110.0f);
                        float f15 = (1.0f - (1.0f / ((((-min) * 0.55f) / M6) + 1.0f))) * M6;
                        float f16 = ((1.0f - this.r) * ((-getMeasuredWidth()) / 4.0f)) - f15;
                        textPaint.setAlpha((int) (textPaint.getAlpha() * fr1.v(f15, cm.M(140.0f), 1.0f, 0.0f)));
                        paint.setAlpha(textPaint.getAlpha());
                        f7 = f16;
                    } else {
                        f7 = translationX;
                    }
                    Paint paint2 = chatActivityEnterView.B8 ? chatActivityEnterView.z8 : null;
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
                    if (!i32) {
                        m12 m12Var = chatActivityEnterView.c1;
                        canvas2.clipRect((m12Var == null ? 0.0f : m12Var.getLeftProperty()) + cm.M(f8), 0.0f, getMeasuredWidth(), getMeasuredHeight());
                    }
                    canvas2.save();
                    int i5 = (int) f4;
                    canvas2.translate((i5 - cm.M(z ? 7.0f : 10.0f)) + f7, f5);
                    canvas2.drawPath(this.y, paint);
                    canvas2.restore();
                    canvas2.save();
                    canvas2.translate(i5 + f7, ((getMeasuredHeight() - this.H.getHeight()) / 2.0f) + f5);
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
                    M = (f4 + f2) - (cm.M(f6) * this.n);
                } else {
                    measuredHeight -= cm.M(12.0f) - f5;
                    M = i;
                }
                Rect rect = this.L;
                rect.set((int) M, (int) measuredHeight, (int) (this.I.getWidth() + M), (int) (this.I.getHeight() + measuredHeight));
                rect.inset(-cm.M(f6), -cm.M(f6));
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
                    path.setLastPoint(cm.O(2.5f), f - cm.O(3.12f));
                    this.y.lineTo(0.0f, f);
                    this.y.lineTo(cm.O(2.5f), cm.O(3.12f) + f);
                } else {
                    float f2 = measuredHeight2;
                    path.setLastPoint(cm.O(4.0f), f2 - cm.O(5.0f));
                    this.y.lineTo(0.0f, f2);
                    this.y.lineTo(cm.O(4.0f), cm.O(5.0f) + f2);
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
                    chatActivityEnterView.R3.w1(5, 0, chatActivityEnterView.S ? Integer.MAX_VALUE : 0, chatActivityEnterView.y8, 0L, true);
                    gz1 gz1Var = chatActivityEnterView.N0;
                    chatActivityEnterView.y8 = 0L;
                    gz1Var.setEffect(0L);
                } else {
                    chatActivityEnterView.R3.s0(0);
                    MediaController.x().A0(0, 0, false, chatActivityEnterView.S);
                }
                chatActivityEnterView.T3 = null;
                chatActivityEnterView.V3 = null;
                chatActivityEnterView.W3 = null;
                chatActivityEnterView.a2 = 0L;
                chatActivityEnterView.x3 = false;
                l47 d0 = l47.d0(chatActivityEnterView.U);
                long j2 = chatActivityEnterView.I3;
                zw1 zw1Var = chatActivityEnterView.H3;
                if (zw1Var != null && zw1Var.A4) {
                    j = zw1Var.c();
                }
                d0.E1(j2, j, null);
                chatActivityEnterView.E2(2, true);
                chatActivityEnterView.P(true);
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

    public ChatActivityEnterView(Activity activity, l4b l4bVar, zw1 zw1Var, boolean z, f6c f6cVar) {
        super(activity);
        byte b;
        String str;
        int i;
        c12 c12Var;
        this.h = 1.0f;
        this.n = 1.0f;
        this.r = 1.0f;
        this.s = 1.0f;
        this.I = 1.0f;
        this.J = 1.0f;
        this.M = 0.0f;
        byte b2 = 1;
        this.N = true;
        int i2 = ztc.w0;
        this.U = i2;
        this.V = k5.a(i2);
        this.a0 = 1;
        this.g0 = -1;
        this.g9 = 1;
        this.B0 = true;
        this.C0 = true;
        this.D0 = true;
        this.F0 = new HashMap();
        byte b3 = 0;
        this.G0 = false;
        this.H0 = false;
        this.t1 = new ox1(this, (byte) 29);
        this.C1 = 1.0f;
        this.F1 = new SparseArray();
        this.Q1 = new Paint(1);
        this.T1 = new int[2];
        this.U1 = new int[2];
        this.Z1 = new vc(this, (byte) 19);
        this.n2 = 1.0f;
        this.X2 = -1;
        this.b3 = true;
        this.v3 = -1.0f;
        this.w3 = cm.M(80.0f);
        this.F3 = new int[2];
        this.Q3 = true;
        this.g4 = -1;
        this.i4 = true;
        this.j4 = new iz1(this, b3);
        this.k4 = new ah0(this);
        this.l4 = new uz1(Integer.class, "translationY", b3);
        this.m4 = new b(Float.class, "scale");
        this.n4 = new d(Float.class, "controlsScale");
        this.o4 = new Paint(1);
        this.B4 = new g(this);
        this.C4 = new ro((int[]) null);
        this.D4 = new Paint(1);
        this.J4 = new RectF();
        this.K4 = new Rect();
        this.L4 = new Rect();
        this.P4 = new iz1(this, (byte) 3);
        this.Q4 = new uy1(this, (byte) 4);
        this.R4 = new uy1(this, (byte) 0);
        this.S4 = new uy1(this, (byte) 1);
        this.T4 = new uy1(this, (byte) 2);
        this.U4 = new uy1(this, (byte) 3);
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
        this.B5 = new jsf((byte) 15);
        this.c6 = new Paint(2);
        this.e6 = new ox1(this, b2);
        this.h6 = 1.0f;
        this.i6 = 1.0f;
        this.j6 = 1.0f;
        this.l6 = true;
        this.o6 = new Paint();
        this.p6 = 1.0f;
        this.r6 = new ox1(this, (byte) 6);
        this.u6 = true;
        this.C6 = -1;
        this.K6 = new int[2];
        this.L6 = new int[2];
        this.M6 = new RectF();
        this.O6 = new RectF();
        this.Q6 = new RectF();
        this.Z6 = new ox1(this, (byte) 9);
        this.a7 = new iz1(this, (byte) 2);
        this.e7 = new float[2];
        this.f7 = new float[2];
        this.g7 = new int[2];
        this.j7 = new mq2[1];
        this.n7 = new int[2];
        this.p7 = new TextPaint(1);
        this.q7 = new Paint(1);
        this.r7 = new Paint(1);
        this.s7 = new Paint(3);
        this.t7 = new Path();
        this.u7 = new Path();
        this.v7 = new RectF();
        this.x7 = -1L;
        this.E7 = 1.0f;
        this.O7 = new RectF();
        this.P7 = new RectF();
        this.Q7 = new RectF();
        this.R7 = new RectF();
        this.S7 = new RectF();
        this.T7 = new Paint(1);
        this.U7 = new int[2];
        this.V7 = new int[2];
        this.b8 = new Paint(3);
        this.c8 = new RectF();
        this.d8 = new RectF();
        this.e8 = new Rect();
        this.f8 = new Path();
        this.i8 = new Paint();
        this.j8 = new Rect();
        this.k8 = new RectF();
        this.q8 = new RectF();
        this.r8 = new RectF();
        this.s8 = new Paint(2);
        this.t8 = Float.NaN;
        this.u8 = new int[2];
        this.w8 = new RectF();
        this.h9 = 1;
        this.K8 = -1;
        Paint paint = new Paint(1);
        this.P8 = paint;
        LinearGradient linearGradient = new LinearGradient(0.0f, 0.0f, 0.0f, 16.0f, new int[]{-1, 16777215}, new float[]{0.0f, 1.0f}, Shader.TileMode.CLAMP);
        this.Q8 = linearGradient;
        this.R8 = new Matrix();
        i83 i83Var = i83.h;
        this.S8 = new hn(this, 0L, 280L, i83Var);
        this.T8 = new hn(this, 0L, 280L, i83Var);
        paint.setXfermode(new PorterDuffXfermode(PorterDuff.Mode.DST_OUT));
        paint.setShader(linearGradient);
        i83 i83Var2 = fe2.V;
        this.W8 = new ef4(0, this, i83Var2, 250L);
        this.X8 = new fo0(1, this, i83Var2, 250L, false);
        this.Y8 = new fo0(2, this, i83Var, 320L, false);
        this.Z8 = new fo0(3, this, i83Var, 320L, false);
        this.d9 = new int[2];
        this.e9 = new int[2];
        this.N4 = f6cVar;
        this.O4 = z;
        this.a3 = z && !cm.E && (zw1Var == null || !zw1Var.isInBubbleMode());
        Paint paint2 = new Paint(1);
        this.I2 = paint2;
        paint2.setColor(L0(j6c.Mf));
        setFocusable(true);
        setFocusableInTouchMode(true);
        setWillNotDraw(false);
        setClipChildren(false);
        v18.f(this.U).b(this, v18.n2);
        v18.f(this.U).b(this, v18.q2);
        v18.f(this.U).b(this, v18.r2);
        v18.f(this.U).b(this, v18.o2);
        v18.f(this.U).b(this, v18.Z5);
        v18.f(this.U).b(this, v18.p2);
        v18.f(this.U).b(this, v18.m2);
        v18.f(this.U).b(this, v18.s);
        v18.f(this.U).b(this, v18.t2);
        v18.f(this.U).b(this, v18.v2);
        v18.f(this.U).b(this, v18.g2);
        v18.f(this.U).b(this, v18.B0);
        v18.f(this.U).b(this, v18.K);
        v18.f(this.U).b(this, v18.p1);
        v18.f(this.U).b(this, v18.u2);
        v18.f(this.U).b(this, v18.U2);
        v18.f(this.U).b(this, v18.b3);
        v18.f(this.U).b(this, v18.k5);
        v18.f(this.U).b(this, v18.T3);
        v18.e().b(this, v18.n4);
        this.G3 = activity;
        this.H3 = zw1Var;
        if (zw1Var != null) {
            this.y3 = zw1Var.getClassGuid();
        }
        this.e2 = l4bVar;
        this.f2 = l4bVar;
        l4bVar.setDelegate(this);
        this.t3 = ep7.e1().getBoolean("send_by_enter", false);
        vy1 vy1Var = new vy1(this, activity, (byte) 0);
        this.r2 = vy1Var;
        vy1Var.setClipChildren(false);
        vy1Var.setClipToPadding(false);
        vy1Var.setPadding(0, cm.M(1.0f), 0, 0);
        addView(vy1Var, zdf.d(-1, -2.0f, 83, 0.0f, 1.0f, 0.0f, 0.0f));
        vy1 vy1Var2 = new vy1(this, activity, b2);
        this.q2 = vy1Var2;
        vy1Var2.setClipChildren(false);
        vy1Var.addView(vy1Var2, zdf.d(-1, -2.0f, 80, 0.0f, 0.0f, 44.0f, 0.0f));
        xy1 xy1Var = new xy1(this, activity);
        this.U0 = xy1Var;
        xy1Var.setContentDescription(on6.M0(2131754880, null));
        xy1Var.setFocusable(true);
        int M = cm.M(7.5f);
        xy1Var.setPadding(M, M, M, M);
        int i3 = j6c.Fl;
        PorterDuff.Mode mode = PorterDuff.Mode.SRC_IN;
        m7c.s(xy1Var, i3, f6cVar, mode);
        int i4 = j6c.c6;
        int L0 = L0(i4);
        float M2 = cm.M(19.0f);
        int M3 = cm.M(1.0f);
        int M4 = cm.M(3.0f);
        xy1Var.setBackground(j6c.T(M2, L0, M3, M4, M3, M4));
        byte b4 = 3;
        xy1Var.setOnClickListener(new tx1(this, b4));
        vy1Var2.addView(xy1Var, zdf.d(44, 44.0f, 83, 2.0f, 0.0f, 0.0f, 0.0f));
        Q1(false, false);
        ImageView imageView = new ImageView(activity);
        this.V0 = imageView;
        ImageView.ScaleType scaleType = ImageView.ScaleType.CENTER;
        imageView.setScaleType(scaleType);
        imageView.setImageResource(R.drawable.menu_delete_old);
        m7c.s(imageView, i3, f6cVar, mode);
        int L02 = L0(i4);
        float M5 = cm.M(19.0f);
        int M6 = cm.M(1.0f);
        int M7 = cm.M(3.0f);
        imageView.setBackground(j6c.T(M5, L02, M6, M7, M6, M7));
        imageView.setVisibility(8);
        imageView.setContentDescription(on6.M0(2131754023, null));
        imageView.setOnClickListener(new wd1((Object) this, (Object) f6cVar, (byte) 10));
        vy1Var2.addView(imageView, zdf.d(44, 44.0f, 83, 2.0f, 0.0f, 0.0f, 0.0f));
        if (z) {
            int i5 = zw1Var != null ? zw1Var.j4 : -1;
            y6c y6cVar = new y6c(b4, activity, this);
            this.h2 = y6cVar;
            y6cVar.setOrientation(0);
            y6cVar.setEnabled(false);
            y6cVar.setClipChildren(false);
            vy1Var2.addView(y6cVar, zdf.d(-2, 44.0f, 85, 0.0f, 0.0f, 44.0f, 0.0f));
            if (i5 != 9) {
                ImageView imageView2 = new ImageView(activity);
                this.A2 = imageView2;
                a83 a83Var = new a83(activity, R.drawable.input_notify_on, i3);
                this.i0 = a83Var;
                imageView2.setImageDrawable(a83Var);
                this.i0.a(this.Y2, false);
                if (this.Y2) {
                    str = "AccDescrChanSilentOn";
                    i = 2131754902;
                } else {
                    str = "AccDescrChanSilentOff";
                    i = 2131754903;
                }
                imageView2.setContentDescription(on6.M0(i, str));
                m7c.s(imageView2, i3, f6cVar, PorterDuff.Mode.MULTIPLY);
                imageView2.setScaleType(scaleType);
                w2a c0 = j6c.c0(L0(i4), 1, -1);
                i7c M8 = m7c.M(i4);
                imageView2.setBackground(c0);
                m7c.j(imageView2, c0, null, M8, f6cVar);
                imageView2.setVisibility((!this.Z2 || ((c12Var = this.R3) != null && c12Var.N())) ? 8 : 0);
                y6cVar.addView(imageView2, zdf.o(44, 44));
                imageView2.setOnClickListener(new yy1(this, zw1Var, activity));
            }
            zy1 zy1Var = new zy1(this, activity, (byte) 0);
            this.j2 = zy1Var;
            zy1Var.setScaleType(scaleType);
            m7c.s(zy1Var, i3, f6cVar, PorterDuff.Mode.MULTIPLY);
            zy1Var.setImageResource(R.drawable.msg_input_attach2);
            w2a c02 = j6c.c0(L0(i4), 1, -1);
            i7c M9 = m7c.M(i4);
            zy1Var.setBackground(c02);
            m7c.j(zy1Var, c02, null, M9, f6cVar);
            vy1Var2.addView(zy1Var, zdf.e(44, 44, 85));
            b = 4;
            zy1Var.setOnClickListener(new tx1(this, b));
            zy1Var.setContentDescription(on6.M0(2131754917, null));
            A2(1);
        } else {
            b = 4;
        }
        ImageView imageView3 = new ImageView(activity);
        this.l2 = imageView3;
        sc scVar = new sc(activity);
        this.k2 = scVar;
        imageView3.setImageDrawable(scVar);
        imageView3.setScaleType(scaleType);
        PorterDuff.Mode mode2 = PorterDuff.Mode.MULTIPLY;
        m7c.s(imageView3, i3, f6cVar, mode2);
        w2a c03 = j6c.c0(L0(i4), 1, cm.M(16.0f));
        i7c M10 = m7c.M(i4);
        imageView3.setBackground(c03);
        m7c.j(imageView3, c03, null, M10, f6cVar);
        vy1Var.addView(imageView3, zdf.d(44, 44.0f, 51, 0.0f, 1.0f, 0.0f, 0.0f));
        imageView3.setContentDescription(on6.M0(2131755003, null));
        nkf.a(imageView3);
        imageView3.setOnClickListener(new tx1(this, (byte) 5));
        imageView3.setVisibility(8);
        imageView3.setAlpha(0.0f);
        imageView3.setScaleX(0.6f);
        imageView3.setScaleY(0.6f);
        ImageView imageView4 = new ImageView(activity);
        this.m2 = imageView4;
        imageView4.setImageResource(R.drawable.iv_fullscreen);
        imageView4.setScaleType(scaleType);
        m7c.s(imageView4, i3, f6cVar, mode2);
        w2a c04 = j6c.c0(L0(i4), 1, cm.M(16.0f));
        i7c M11 = m7c.M(i4);
        imageView4.setBackground(c04);
        m7c.j(imageView4, c04, null, M11, f6cVar);
        vy1Var.addView(imageView4, zdf.d(44, 44.0f, 53, 0.0f, 1.0f, 0.0f, 0.0f));
        imageView4.setContentDescription(on6.M0(2131754018, null));
        nkf.a(imageView4);
        imageView4.setOnClickListener(new tx1(this, (byte) 6));
        imageView4.setVisibility(8);
        imageView4.setAlpha(0.0f);
        imageView4.setScaleX(0.6f);
        imageView4.setScaleY(0.6f);
        if (this.T3 != null) {
            d0();
        }
        ImageView imageView5 = new ImageView(activity);
        this.t2 = imageView5;
        imageView5.setImageResource(R.drawable.send_outline);
        imageView5.setScaleType(scaleType);
        imageView5.setVisibility(8);
        m7c.s(imageView5, j6c.Ql, f6cVar, mode);
        vy1Var.addView(imageView5, zdf.e(44, 44, 85));
        vy1 vy1Var3 = new vy1(this, activity, (byte) 2);
        this.s2 = vy1Var3;
        vy1Var3.setClipChildren(false);
        vy1Var3.setClipToPadding(false);
        vy1Var.addView(vy1Var3, zdf.e(100, 44, 85));
        a aVar = new a(this, activity, f6cVar);
        this.d1 = aVar;
        aVar.setSoundEffectsEnabled(false);
        vy1Var3.addView(aVar, zdf.e(44, 44, 85));
        aVar.setFocusable(true);
        aVar.setImportantForAccessibility(1);
        Drawable mutate = getResources().getDrawable(R.drawable.input_mic).mutate();
        this.E4 = mutate;
        m7c.x(this, mutate, i3, f6cVar, mode2);
        Drawable mutate2 = getResources().getDrawable(R.drawable.input_video).mutate();
        this.F4 = mutate2;
        m7c.x(this, mutate2, i3, f6cVar, mode2);
        ez1 ez1Var = new ez1(this, activity);
        this.f1 = ez1Var;
        ez1Var.setImportantForAccessibility(2);
        int M12 = cm.M(10.0f);
        ez1Var.setPadding(M12, M12, M12, M12);
        aVar.addView(ez1Var, zdf.c(44.0f, 44));
        ImageView imageView6 = new ImageView(activity);
        this.T0 = imageView6;
        imageView6.setVisibility(b);
        imageView6.setScaleType(ImageView.ScaleType.CENTER_INSIDE);
        fz1 fz1Var = new fz1();
        this.H2 = fz1Var;
        imageView6.setImageDrawable(fz1Var);
        imageView6.setContentDescription(on6.M0(2131752564, "Cancel"));
        imageView6.setSoundEffectsEnabled(false);
        imageView6.setScaleX(0.1f);
        imageView6.setScaleY(0.1f);
        imageView6.setAlpha(0.0f);
        w2a c05 = j6c.c0(L0(i4), 1, -1);
        i7c M13 = m7c.M(i4);
        imageView6.setBackground(c05);
        m7c.j(imageView6, c05, null, M13, f6cVar);
        vy1Var3.addView(imageView6, zdf.e(44, 44, 85));
        imageView6.setOnClickListener(new tx1(this, (byte) 11));
        gz1 gz1Var = new gz1(this, activity, d() ? R.drawable.input_schedule : R.drawable.send_plane_24, f6cVar);
        this.N0 = gz1Var;
        gz1Var.setVisibility(b);
        gz1Var.setContentDescription(on6.M0(2131745238, null));
        byte b5 = 0;
        gz1Var.setSoundEffectsEnabled(false);
        gz1Var.setScaleX(0.1f);
        gz1Var.setScaleY(0.1f);
        gz1Var.setAlpha(0.0f);
        vy1Var3.addView(gz1Var, zdf.e(100, 44, 85));
        gz1Var.setOnClickListener(new tx1(this, (byte) 12));
        gz1Var.setOnLongClickListener(new ly1(this, b5));
        if (cm.D1()) {
            vy1Var3.setOnLongClickListener(new ly1(this, b5));
        }
        jla jlaVar = new jla(activity, f6cVar);
        this.M0 = jlaVar;
        jlaVar.setVisibility(b);
        jlaVar.setOnClickListener(new tx1(this, (byte) 17));
        vy1Var3.addView(jlaVar, zdf.e(44, 44, 85));
        k12 k12Var = new k12(activity);
        t3b t3bVar = (t3b) k12Var.c;
        this.J0 = k12Var;
        t3bVar.setTextSize(16);
        k12Var.invalidate();
        k12Var.setVisibility(b);
        k12Var.setSoundEffectsEnabled(false);
        k12Var.setScaleX(0.1f);
        k12Var.setScaleY(0.1f);
        k12Var.setAlpha(0.0f);
        k12Var.setPadding(cm.M(14.0f), 0, cm.M(14.0f), 0);
        t3bVar.setGravity(21);
        k12Var.invalidate();
        t3bVar.setTextColor(L0(i3));
        k12Var.invalidate();
        vy1Var3.addView(k12Var, zdf.e(74, 44, 85));
        k12Var.setOnClickListener(new tx1(this, (byte) 20));
        k12Var.setOnLongClickListener(new ly1(this, b2));
        SharedPreferences d1 = ep7.d1();
        this.p3 = d1.getInt("kbd_height", cm.M(200.0f));
        this.q3 = d1.getInt("kbd_height_land3", cm.M(200.0f));
        Z1(false, false);
        P(false);
        J();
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
    public static boolean N(int i, long j, org.telegram.ui.ActionBar.e eVar, CharSequence charSequence) {
        cn[] cnVarArr;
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
        if (charSequence != null && eVar != null && !ztc.h(i).p() && ztc.h(i).e() != j && (charSequence instanceof Spanned) && (cnVarArr = (cn[]) ((Spanned) charSequence).getSpans(0, charSequence.length(), cn.class)) != null) {
            int i5 = 0;
            while (i5 < cnVarArr.length) {
                cn cnVar = cnVarArr[i5];
                if (cnVar != null) {
                    TLRPC.Document document = cnVar.document;
                    if (document == null) {
                        i3 = i;
                        document = rm.e(i3, cnVar.getDocumentId());
                    } else {
                        i3 = i;
                    }
                    long documentId = cnVarArr[i5].getDocumentId();
                    if (document == null) {
                        ArrayList t0 = l47.d0(i3).t0(5);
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
                        ArrayList arrayList5 = l47.d0(i3).w0[1];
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
                                    int i10 = r152 + 1;
                                    TLRPC.Document document5 = document4;
                                    obj = r5;
                                    i4 = size3;
                                    if (document5.id == documentId) {
                                        document = document5;
                                        break;
                                    }
                                    r5 = obj;
                                    size3 = i4;
                                    r152 = i10;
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
                                        TLRPC.TL_messages_stickerSet n0 = l47.d0(i3).n0(tL_inputStickerSetID, true);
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
                    if (document != null && (N0 = ep7.s1(i3).N0(-j)) != null && N0.emojiset != null && (a0 = l47.d0(i3).a0(N0.emojiset)) != null) {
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
                    if (document == null || !ug7.r3(document)) {
                        d51.b0(eVar).r(document, cm.V2(on6.M0(2131743386, "UnlockPremiumEmojiHint")), on6.M0(2131746641, "PremiumMore"), new sh0(eVar, (byte) 1)).j();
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

    public static void V1(View view, boolean z, Paint paint) {
        if (view != null) {
            if (z) {
                view.setLayerType(2, paint);
            } else if (view.getLayerType() != 0) {
                view.setLayerType(0, null);
            }
        }
    }

    public static ValueAnimator c3(ValueAnimator valueAnimator, float f, float f2, final float f3, float f4, ValueAnimator.AnimatorUpdateListener animatorUpdateListener) {
        if (valueAnimator != null) {
            valueAnimator.cancel();
        }
        ValueAnimator ofFloat = ValueAnimator.ofFloat(f, f2);
        ofFloat.addUpdateListener(animatorUpdateListener);
        final float f5 = 1.6f * f3;
        ofFloat.setDuration((long) (1000.0f * f5));
        ofFloat.setStartDelay(0L);
        final float f6 = 1.0f - f4;
        ofFloat.setInterpolator(new TimeInterpolator() { // from class: zx1
            @Override // android.animation.TimeInterpolator
            public final float getInterpolation(float f7) {
                float f8 = ChatActivityEnterView.j9;
                float d = kzc.d(f5 * f7, f3, f6);
                if (f7 >= 1.0f) {
                    return 1.0f;
                }
                return d;
            }
        });
        ofFloat.start();
        return ofFloat;
    }

    public static float d3(View view) {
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

    /* JADX INFO: Access modifiers changed from: private */
    public ug7 getThreadMessage() {
        zw1 zw1Var = this.H3;
        if (zw1Var != null) {
            return zw1Var.p4;
        }
        return null;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public int getThreadMessageId() {
        ug7 ug7Var;
        zw1 zw1Var = this.H3;
        if (zw1Var == null || (ug7Var = zw1Var.p4) == null) {
            return 0;
        }
        return ug7Var.f1();
    }

    private String getTopicKeyString() {
        zw1 zw1Var = this.H3;
        if (zw1Var == null || !zw1Var.A4) {
            return String.valueOf(this.I3);
        }
        return this.I3 + "_" + zw1Var.c();
    }

    public static int o3(int[] iArr, int i) {
        for (int i2 = 0; i2 < 7; i2++) {
            if (i <= iArr[i2]) {
                return i2;
            }
        }
        return 7;
    }

    public static float p3(int i) {
        int i2 = i * 668265261;
        int i3 = (i2 ^ (i2 >>> 15)) * (-2048144789);
        return ((i3 ^ (i3 >>> 13)) >>> 8) / 1.6777216E7f;
    }

    public static int q3(int i) {
        return (Color.blue(i) + ((Color.green(i) * 6) + (Color.red(i) * 3))) / 10;
    }

    public static CharSequence r(ArrayList arrayList, CharSequence charSequence, Paint.FontMetricsInt fontMetricsInt) {
        boolean z;
        boolean z2;
        Collections.sort(arrayList, l47.j2);
        SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder(hw4.a(charSequence, false));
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
                            grc grcVar = new grc("" + ((TLRPC.TL_inputMessageEntityMentionName) messageEntity).user_id.user_id, 3, null);
                            int i2 = messageEntity.offset;
                            spannableStringBuilder.setSpan(grcVar, i2, messageEntity.length + i2, 33);
                        } else if (messageEntity instanceof TLRPC.TL_messageEntityMentionName) {
                            if (messageEntity.offset + messageEntity.length < spannableStringBuilder.length() && spannableStringBuilder.charAt(messageEntity.offset + messageEntity.length) == ' ') {
                                messageEntity.length++;
                            }
                            grc grcVar2 = new grc("" + ((TLRPC.TL_messageEntityMentionName) messageEntity).user_id, 3, null);
                            int i3 = messageEntity.offset;
                            spannableStringBuilder.setSpan(grcVar2, i3, messageEntity.length + i3, 33);
                        } else if (messageEntity instanceof TLRPC.TL_messageEntityCode) {
                            a5c a5cVar = new a5c();
                            a5cVar.a |= 4;
                            b5c b5cVar = new b5c(a5cVar, 0);
                            int i4 = messageEntity.offset;
                            l47.f(b5cVar, i4, messageEntity.length + i4, spannableStringBuilder, true);
                        } else if (!(messageEntity instanceof TLRPC.TL_messageEntityPre)) {
                            if (messageEntity instanceof TLRPC.TL_messageEntityBold) {
                                a5c a5cVar2 = new a5c();
                                a5cVar2.a |= 1;
                                b5c b5cVar2 = new b5c(a5cVar2, 0);
                                int i5 = messageEntity.offset;
                                l47.f(b5cVar2, i5, messageEntity.length + i5, spannableStringBuilder, true);
                            } else if (messageEntity instanceof TLRPC.TL_messageEntityItalic) {
                                a5c a5cVar3 = new a5c();
                                a5cVar3.a |= 2;
                                b5c b5cVar3 = new b5c(a5cVar3, 0);
                                int i6 = messageEntity.offset;
                                l47.f(b5cVar3, i6, messageEntity.length + i6, spannableStringBuilder, true);
                            } else if (messageEntity instanceof TLRPC.TL_messageEntityStrike) {
                                a5c a5cVar4 = new a5c();
                                a5cVar4.a |= 8;
                                b5c b5cVar4 = new b5c(a5cVar4, 0);
                                int i7 = messageEntity.offset;
                                l47.f(b5cVar4, i7, messageEntity.length + i7, spannableStringBuilder, true);
                            } else if (messageEntity instanceof TLRPC.TL_messageEntityUnderline) {
                                a5c a5cVar5 = new a5c();
                                a5cVar5.a |= 16;
                                b5c b5cVar5 = new b5c(a5cVar5, 0);
                                int i8 = messageEntity.offset;
                                l47.f(b5cVar5, i8, messageEntity.length + i8, spannableStringBuilder, true);
                            } else if (messageEntity instanceof TLRPC.TL_messageEntityTextUrl) {
                                frc frcVar = new frc(messageEntity.url, null);
                                int i10 = messageEntity.offset;
                                spannableStringBuilder.setSpan(frcVar, i10, messageEntity.length + i10, 33);
                            } else if (messageEntity instanceof TLRPC.TL_messageEntityFormattedDate) {
                                a5c a5cVar6 = new a5c();
                                a5cVar6.a |= 128;
                                int i11 = messageEntity.offset;
                                a5cVar6.b = i11;
                                a5cVar6.c = i11 + messageEntity.length;
                                a5cVar6.d = messageEntity;
                                int i12 = messageEntity.offset;
                                hw4 hw4Var = new hw4(spannableStringBuilder.subSequence(i12, messageEntity.length + i12).toString(), a5cVar6, (TLRPC.TL_messageEntityFormattedDate) messageEntity);
                                int i13 = messageEntity.offset;
                                spannableStringBuilder.setSpan(hw4Var, i13, messageEntity.length + i13, 33);
                            } else if (messageEntity instanceof TLRPC.TL_messageEntitySpoiler) {
                                a5c a5cVar7 = new a5c();
                                a5cVar7.a |= 256;
                                b5c b5cVar6 = new b5c(a5cVar7, 0);
                                int i14 = messageEntity.offset;
                                l47.f(b5cVar6, i14, messageEntity.length + i14, spannableStringBuilder, true);
                            } else if (messageEntity instanceof TLRPC.TL_messageEntityCustomEmoji) {
                                TLRPC.TL_messageEntityCustomEmoji tL_messageEntityCustomEmoji = (TLRPC.TL_messageEntityCustomEmoji) messageEntity;
                                cn cnVar = tL_messageEntityCustomEmoji.document != null ? new cn(tL_messageEntityCustomEmoji.document, fontMetricsInt) : new cn(tL_messageEntityCustomEmoji.document_id, fontMetricsInt);
                                int i15 = messageEntity.offset;
                                spannableStringBuilder.setSpan(cnVar, i15, messageEntity.length + i15, 33);
                            }
                        }
                    }
                } catch (Exception e) {
                    pj4.g(e, true);
                }
            }
        }
        if (arrayList != null) {
            TreeSet treeSet = new TreeSet();
            HashMap hashMap = new HashMap();
            for (int i16 = 0; i16 < arrayList.size(); i16++) {
                TLRPC.MessageEntity messageEntity2 = (TLRPC.MessageEntity) arrayList.get(i16);
                if (messageEntity2.offset + messageEntity2.length <= spannableStringBuilder.length()) {
                    int i17 = messageEntity2.offset;
                    int i18 = messageEntity2.length + i17;
                    if (messageEntity2 instanceof TLRPC.TL_messageEntityBlockquote) {
                        treeSet.add(Integer.valueOf(i17));
                        treeSet.add(Integer.valueOf(i18));
                        hashMap.put(Integer.valueOf(i17), Integer.valueOf((hashMap.containsKey(Integer.valueOf(i17)) ? ((Integer) hashMap.get(Integer.valueOf(i17))).intValue() : 0) | (messageEntity2.collapsed ? 16 : 1)));
                        hashMap.put(Integer.valueOf(i18), Integer.valueOf((hashMap.containsKey(Integer.valueOf(i18)) ? ((Integer) hashMap.get(Integer.valueOf(i18))).intValue() : 0) | 2));
                    }
                }
            }
            Iterator it = treeSet.iterator();
            int i19 = 0;
            int i20 = 0;
            boolean z4 = false;
            while (it.hasNext()) {
                Integer num = (Integer) it.next();
                int intValue = num.intValue();
                int intValue2 = ((Integer) hashMap.get(num)).intValue();
                if (i19 != intValue) {
                    int i21 = intValue - 1;
                    z2 = z3;
                    int i22 = (i21 < 0 || i21 >= spannableStringBuilder.length() || spannableStringBuilder.charAt(i21) != '\n') ? intValue : intValue - 1;
                    if (i20 > 0) {
                        rh9.e(spannableStringBuilder, i19, i22, z4);
                    }
                    i19 = intValue + 1;
                    if (i19 >= spannableStringBuilder.length() || spannableStringBuilder.charAt(intValue) != '\n') {
                        i19 = intValue;
                    }
                } else {
                    z2 = z3;
                }
                if ((intValue2 & 2) != 0) {
                    i20--;
                }
                if ((intValue2 & 1) != 0 || (intValue2 & 16) != 0) {
                    i20++;
                    z4 = (intValue2 & 16) != 0 ? z2 : false;
                }
                z3 = z2;
            }
            z = z3;
            if (i19 < spannableStringBuilder.length() && i20 > 0) {
                rh9.e(spannableStringBuilder, i19, spannableStringBuilder.length(), z4);
            }
        } else {
            z = true;
        }
        CharSequence m = m14.m(new SpannableStringBuilder(spannableStringBuilder), fontMetricsInt, false, null, 0);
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
                        int i23 = messageEntity3.offset;
                        StringBuilder sb = new StringBuilder();
                        sb.append("```");
                        String str = messageEntity3.language;
                        if (str == null) {
                            str = "";
                        }
                        sb.append(str);
                        sb.append("\n");
                        spannableStringBuilder2.insert(i23, (CharSequence) sb.toString());
                    }
                }
            } catch (Exception e2) {
                pj4.g(e2, z);
            }
        }
        return m;
    }

    public static float s3(float f, float f2, float f3) {
        float i = Utilities.i((f3 - f) / (f2 - f), 1.0f, 0.0f);
        return cyb.B(i, 2.0f, 3.0f, i * i);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void setHintGlass(pr5 pr5Var) {
        zw1 zw1Var = this.H3;
        if (zw1Var != null) {
            pr5Var.l(zw1Var.O, null);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void setSlowModeButtonVisible(boolean z) {
        int i;
        int i2 = z ? 0 : 8;
        k12 k12Var = this.J0;
        k12Var.setVisibility(i2);
        if (z) {
            i = cm.M(k12Var.b ? 26.0f : 16.0f);
        } else {
            i = 0;
        }
        yz1 yz1Var = this.I0;
        if (yz1Var == null || yz1Var.getPaddingRight() == i) {
            return;
        }
        this.I0.setPadding(0, cm.M(9.0f), i, cm.M(10.0f));
    }

    public static float t3(float f, float f2, float f3, float f4, float f5, float f6) {
        return cyb.A(f6, 0.2f, 0.9f, Utilities.i((((float) Math.hypot(f3 - f, f4 - f2)) / Math.max(1.0f, Math.abs(f5))) * 1.1f, 0.6f, 0.26f));
    }

    public final boolean A() {
        dr0 dr0Var = this.p0;
        return dr0Var != null && dr0Var.w;
    }

    /* JADX WARN: Code restructure failed: missing block: B:23:0x0114, code lost:
    
        if (r21.i0 != r3.size()) goto L28;
     */
    /* JADX WARN: Removed duplicated region for block: B:26:0x01a2  */
    /* JADX WARN: Removed duplicated region for block: B:29:0x0208  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void A0(Canvas canvas, jz1 jz1Var) {
        float f;
        Bitmap bitmap;
        Paint paint;
        long j = this.a2;
        if (j <= 0) {
            j = jz1Var.getVideoLength();
        }
        if (j <= 0 || jz1Var.getWidth() == 0) {
            return;
        }
        long f2 = le9.f((long) (Math.max(0.0f, jz1Var.getRightProgress() - jz1Var.getLeftProgress()) * j), 1000.0f, 1);
        if (f2 != this.x7 || this.w7 == null) {
            this.x7 = f2;
            this.w7 = String.format(Locale.US, "%d:%02d", Long.valueOf(f2 / 60), Long.valueOf(f2 % 60));
        }
        float M = cm.M(12.0f);
        TextPaint textPaint = this.p7;
        textPaint.setTextSize(M);
        textPaint.setTypeface(cm.o());
        textPaint.setColor(-1);
        float O = cm.O(9.0f) + cm.O(24.0f) + textPaint.measureText(this.w7);
        float O2 = cm.O(22.0f);
        float width = jz1Var.getWidth() - cm.M(24.0f);
        float leftProgress = (jz1Var.getLeftProgress() * width) + cm.M(12.0f);
        float rightProgress = (jz1Var.getRightProgress() * width) + cm.M(12.0f);
        float f3 = (leftProgress + rightProgress) / 2.0f;
        float height = jz1Var.getHeight() / 2.0f;
        if (rightProgress - leftProgress >= cm.M(16.0f) + O) {
            RectF rectF = cm.P;
            float f4 = O / 2.0f;
            float f5 = O2 / 2.0f;
            rectF.set(f3 - f4, height - f5, f3 + f4, height + f5);
            canvas.save();
            this.u7.rewind();
            this.u7.addRoundRect(rectF, f5, f5, Path.Direction.CW);
            canvas.clipPath(this.u7);
            ArrayList arrayList = jz1Var.w;
            RectF rectF2 = jz1Var.j0;
            boolean z = jz1Var.S;
            RectF rectF3 = this.v7;
            if (z && !arrayList.isEmpty() && jz1Var.getMeasuredWidth() != 0) {
                jz1Var.g(rectF2);
                if (jz1Var.h0 != null) {
                    f = 2.0f;
                } else {
                    f = 2.0f;
                }
                int max = Math.max(8, (int) (rectF2.width() / 8.0f));
                int max2 = Math.max(4, (int) (rectF2.height() / 8.0f));
                try {
                    Bitmap bitmap2 = jz1Var.h0;
                    if (bitmap2 == null || bitmap2.getWidth() != max || jz1Var.h0.getHeight() != max2) {
                        Bitmap bitmap3 = jz1Var.h0;
                        if (bitmap3 != null) {
                            bitmap3.recycle();
                        }
                        jz1Var.h0 = Bitmap.createBitmap(max, max2, Bitmap.Config.ARGB_8888);
                    }
                    jz1Var.h0.eraseColor(0);
                    Canvas canvas2 = new Canvas(jz1Var.h0);
                    canvas2.scale(max / rectF2.width(), max2 / rectF2.height());
                    canvas2.translate(-rectF2.left, -rectF2.top);
                    jz1Var.b(canvas2, (int) rectF2.top, new Paint(2));
                    Utilities.stackBlurBitmap(jz1Var.h0, 3);
                    jz1Var.i0 = arrayList.size();
                    rectF3.set(rectF2);
                    bitmap = jz1Var.h0;
                } catch (Throwable th) {
                    pj4.g(th, true);
                }
                if (bitmap != null) {
                    canvas.drawBitmap(bitmap, (Rect) null, rectF3, this.s7);
                }
                canvas.drawColor(1711276032);
                canvas.restore();
                float O3 = cm.O(1.0f) + ((cm.O(6.0f) + (cm.O(7.0f) + rectF.left)) - cm.O(4.8f));
                float O4 = cm.O(11.0f);
                this.t7.rewind();
                float f6 = O4 / f;
                this.t7.moveTo(O3, height - f6);
                this.t7.lineTo(cm.O(9.6f) + O3, height);
                this.t7.lineTo(O3, f6 + height);
                this.t7.close();
                paint = this.q7;
                paint.setColor(-1);
                if (!(paint.getPathEffect() instanceof CornerPathEffect)) {
                    paint.setPathEffect(new CornerPathEffect(cm.O(1.6f)));
                }
                canvas.drawPath(this.t7, paint);
                canvas.drawText(this.w7, cm.O(24.0f) + rectF.left, height - ((textPaint.ascent() + textPaint.descent()) / f), textPaint);
            }
            f = 2.0f;
            bitmap = null;
            if (bitmap != null) {
            }
            canvas.drawColor(1711276032);
            canvas.restore();
            float O32 = cm.O(1.0f) + ((cm.O(6.0f) + (cm.O(7.0f) + rectF.left)) - cm.O(4.8f));
            float O42 = cm.O(11.0f);
            this.t7.rewind();
            float f62 = O42 / f;
            this.t7.moveTo(O32, height - f62);
            this.t7.lineTo(cm.O(9.6f) + O32, height);
            this.t7.lineTo(O32, f62 + height);
            this.t7.close();
            paint = this.q7;
            paint.setColor(-1);
            if (!(paint.getPathEffect() instanceof CornerPathEffect)) {
            }
            canvas.drawPath(this.t7, paint);
            canvas.drawText(this.w7, cm.O(24.0f) + rectF.left, height - ((textPaint.ascent() + textPaint.descent()) / f), textPaint);
        }
    }

    public final void A1(int i, int i2, CharSequence charSequence, boolean z) {
        if (this.I0 == null) {
            return;
        }
        try {
            SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder(this.I0.getText());
            spannableStringBuilder.replace(i, i2 + i, charSequence);
            if (z) {
                m14.m(spannableStringBuilder, this.I0.getPaint().getFontMetricsInt(), false, null, 0);
            }
            this.I0.setText(spannableStringBuilder);
            this.I0.setSelection(i + charSequence.length());
        } catch (Exception e) {
            pj4.g(e, true);
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final void A2(int i) {
        ImageView imageView;
        hz1 hz1Var;
        int M;
        hz1 hz1Var2;
        zy1 zy1Var;
        ns3 ns3Var;
        int M2;
        a aVar;
        this.l7 = i;
        if (this.I0 != null) {
            ug7 ug7Var = this.R2;
            if (ug7Var == null || ug7Var.w5()) {
                FrameLayout.LayoutParams layoutParams = (FrameLayout.LayoutParams) this.I0.getLayoutParams();
                int i2 = layoutParams.rightMargin;
                boolean z = this.n6;
                gz1 gz1Var = this.N0;
                if (z && this.f9) {
                    layoutParams.rightMargin = Math.max(0, gz1Var.l() - cm.M(44.0f)) + cm.M(this.p5 ? 50.0f : 2.0f);
                } else if ((i == 1 || i == 2) && !(this.o1 && (ns3Var = this.m1) != null && ns3Var.r())) {
                    zy1 zy1Var2 = this.p2;
                    if (zy1Var2 == null || zy1Var2.getVisibility() != 0 || (hz1Var2 = this.B2) == null || hz1Var2.getVisibility() != 0 || (zy1Var = this.j2) == null || zy1Var.getVisibility() != 0) {
                        zy1 zy1Var3 = this.p2;
                        if ((zy1Var3 == null || zy1Var3.getVisibility() != 0) && (((imageView = this.A2) == null || imageView.getVisibility() != 0) && ((hz1Var = this.B2) == null || hz1Var.getTag() == null))) {
                            M = cm.M(50.0f);
                            layoutParams.rightMargin = M;
                        } else {
                            M = cm.M(98.0f);
                            layoutParams.rightMargin = M;
                        }
                    } else {
                        M = cm.M(146.0f);
                        layoutParams.rightMargin = M;
                    }
                    if (this.p5) {
                        layoutParams.rightMargin = cm.M(48.0f) + M;
                    }
                } else {
                    hz1 hz1Var3 = this.B2;
                    if (hz1Var3 == null || hz1Var3.getTag() == null) {
                        layoutParams.rightMargin = cm.M(2.0f);
                    } else {
                        layoutParams.rightMargin = cm.M(50.0f);
                    }
                }
                if (k0() && this.x3) {
                    yz1 yz1Var = this.I0;
                    View view = yz1Var == null ? null : (View) yz1Var.getParent();
                    if (view == null || view.getWidth() == 0 || (aVar = this.d1) == null || aVar.getWidth() == 0) {
                        M2 = cm.M(28.0f);
                    } else {
                        vy1 vy1Var = this.s2;
                        if (vy1Var != null && vy1Var.getWidth() > 0 && view.getParent() == vy1Var.getParent() && aVar.getParent() == vy1Var) {
                            M2 = Math.max(cm.M(2.0f), Math.round((view.getWidth() + view.getLeft()) - ((((aVar.getWidth() / 2.0f) + (aVar.getLeft() + vy1Var.getLeft())) - cm.O(41.0f)) - cm.M(8.0f))));
                        } else if (view.isAttachedToWindow() && aVar.isAttachedToWindow()) {
                            view.getLocationInWindow(new int[2]);
                            aVar.getLocationInWindow(new int[2]);
                            M2 = Math.max(cm.M(2.0f), Math.round((view.getWidth() + r2[0]) - ((((aVar.getWidth() / 2.0f) + (r3[0] - aVar.getTranslationX())) - cm.O(41.0f)) - cm.M(8.0f))));
                        } else {
                            M2 = cm.M(28.0f);
                        }
                    }
                    layoutParams.rightMargin = M2;
                }
                layoutParams.rightMargin = Math.max(layoutParams.rightMargin, Math.max(0, gz1Var.l() - cm.M(44.0f)));
                gz1 gz1Var2 = this.x2;
                if (gz1Var2 != null && gz1Var2.getVisibility() == 0) {
                    layoutParams.rightMargin = Math.max(layoutParams.rightMargin, Math.max(0, this.x2.l() - cm.M(44.0f)));
                }
                if (i2 != layoutParams.rightMargin) {
                    this.I0.setLayoutParams(layoutParams);
                }
                vy1 vy1Var2 = this.i1;
                if (vy1Var2 != null) {
                    FrameLayout.LayoutParams layoutParams2 = (FrameLayout.LayoutParams) vy1Var2.getLayoutParams();
                    layoutParams2.rightMargin = this.R2 == null ? y40.d(44.0f, gz1Var.l(), 0) : 0;
                    this.i1.setLayoutParams(layoutParams2);
                }
            }
        }
    }

    public final boolean B() {
        x02 C = C();
        return (TextUtils.equals(C.a, this.U2.a) && l47.M(this.U2.b, C.b)) ? false : true;
    }

    public final void B0(boolean z) {
        zy1 zy1Var = this.j2;
        if (zy1Var != null) {
            zy1Var.invalidate();
        }
        y6c y6cVar = this.h2;
        if (y6cVar == null || this.Q2 || this.x3 || l3() || this.T3 != null) {
            return;
        }
        yz1 yz1Var = this.I0;
        if (yz1Var == null || yz1Var.length() <= 0) {
            this.N8 = 0L;
            if (z) {
                this.I = 0.0f;
                t2();
            }
            z1();
            this.y = 0.0f;
            this.O8 = cm.M(8.0f);
            t2();
            ValueAnimator ofFloat = ValueAnimator.ofFloat(cm.M(8.0f), 0.0f);
            ofFloat.addUpdateListener(new qx1(this, (byte) 18));
            AnimatorSet animatorSet = new AnimatorSet();
            animatorSet.playTogether(ObjectAnimator.ofFloat(y6cVar, this.R4, 1.0f), ofFloat, z());
            if (zy1Var != null) {
                ViewPropertyAnimator viewPropertyAnimator = this.i2;
                if (viewPropertyAnimator != null) {
                    viewPropertyAnimator.cancel();
                    this.i2 = null;
                }
                if (z || zy1Var.getAlpha() < 0.05f) {
                    this.n2 = 0.0f;
                    zy1Var.setAlpha(0.0f);
                    zy1Var.setScaleX(0.88f);
                    zy1Var.setScaleY(0.88f);
                }
                this.n2 = 1.0f;
                animatorSet.playTogether(ObjectAnimator.ofFloat(zy1Var, (Property<zy1, Float>) View.ALPHA, 1.0f), ObjectAnimator.ofFloat(zy1Var, (Property<zy1, Float>) View.SCALE_X, 1.0f), ObjectAnimator.ofFloat(zy1Var, (Property<zy1, Float>) View.SCALE_Y, 1.0f));
            }
            animatorSet.setDuration(220L);
            animatorSet.setInterpolator(i83.h);
            animatorSet.start();
        }
    }

    public final void B1() {
        c2(false, true, false, true);
        k2(0, 0, false, true);
        if (getEditField() != null && !TextUtils.isEmpty(getEditField().getText())) {
            getEditField().setText("");
        }
        this.x3 = false;
        ez1 ez1Var = this.f1;
        if (ez1Var != null) {
            ez1Var.setVisibility(0);
        }
        this.c3 = true;
        a1();
        F();
        S0();
        l lVar = this.G2;
        if (lVar != null) {
            lVar.setVisibility(8);
        }
        RecordCircle recordCircle = this.F2;
        if (recordCircle != null) {
            recordCircle.i();
        }
    }

    /* JADX WARN: Code restructure failed: missing block: B:29:0x00a5, code lost:
    
        if (ep7.s1(r14.U).d4.getBoolean("show_gift_for_" + r14.H3.a(), true) == false) goto L33;
     */
    /* JADX WARN: Code restructure failed: missing block: B:57:0x00db, code lost:
    
        if (ep7.s1(r14.U).d4.getBoolean(java.util.Calendar.getInstance().get(1) + "show_gift_for_" + r14.H3.a(), true) == false) goto L37;
     */
    /* JADX WARN: Code restructure failed: missing block: B:62:0x00e5, code lost:
    
        if (r2.display_gifts_button == false) goto L57;
     */
    /* JADX WARN: Code restructure failed: missing block: B:72:0x00f9, code lost:
    
        if (r0.disallow_unique_stargifts != false) goto L57;
     */
    /* JADX WARN: Removed duplicated region for block: B:51:0x0194  */
    /* JADX WARN: Removed duplicated region for block: B:53:? A[RETURN, SYNTHETIC] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void B2(boolean z) {
        boolean z2;
        f6c f6cVar;
        pr5 pr5Var;
        TLRPC.UserFull userFull = getParentFragment() == null ? null : getParentFragment().w8;
        TLRPC.UserFull Y1 = ep7.s1(this.U).Y1(ztc.h(this.U).e());
        TLRPC.User j = getParentFragment() == null ? null : getParentFragment().j();
        byte b = 1;
        if (!ep7.s1(this.U).O3() && getParentFragment() != null && j != null) {
            boolean z3 = g31.a;
            if ((!muc.D(j) || (Y1 != null && Y1.display_gifts_button)) && !muc.v(j) && !ep7.K2(j) && userFull != null) {
                if (!j.premium && ep7.s1(this.U).q4.M0.f && ep7.s1(this.U).q4.L0.f) {
                }
                if (kl0.e(userFull.birthday)) {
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
                zw1 zw1Var = this.H3;
                if (zw1Var != null && zw1Var.j4 == 0) {
                    z2 = true;
                    if (!z2 && (pr5Var = this.P) != null) {
                        pr5Var.f(true);
                    }
                    if (z2 && this.C2 == null) {
                        return;
                    }
                    f6cVar = this.N4;
                    if (this.C2 == null && this.H3 != null) {
                        zy1 zy1Var = new zy1(this, getContext(), b);
                        this.C2 = zy1Var;
                        zy1Var.setImageResource(R.drawable.msg_input_gift);
                        m7c.s(this.C2, j6c.Fl, f6cVar, PorterDuff.Mode.MULTIPLY);
                        this.C2.setVisibility(8);
                        this.C2.setContentDescription(on6.M0(2131749412, null));
                        this.C2.setScaleType(ImageView.ScaleType.CENTER);
                        zy1 zy1Var2 = this.C2;
                        int i = j6c.c6;
                        m7c.R(zy1Var2, j6c.c0(L0(i), 1, -1), null, m7c.M(i), f6cVar);
                        this.h2.addView(this.C2, 0, zdf.e(44, 44, 21));
                        this.C2.setOnClickListener(new tx1(this, (byte) 21));
                    }
                    cm.V3(this.C2, z2, 1.0f, true, 1.0f, z, new qx1(this, (byte) 13));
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
            pr5Var.f(true);
        }
        if (z2) {
        }
        f6cVar = this.N4;
        if (this.C2 == null) {
            zy1 zy1Var3 = new zy1(this, getContext(), b);
            this.C2 = zy1Var3;
            zy1Var3.setImageResource(R.drawable.msg_input_gift);
            m7c.s(this.C2, j6c.Fl, f6cVar, PorterDuff.Mode.MULTIPLY);
            this.C2.setVisibility(8);
            this.C2.setContentDescription(on6.M0(2131749412, null));
            this.C2.setScaleType(ImageView.ScaleType.CENTER);
            zy1 zy1Var22 = this.C2;
            int i2 = j6c.c6;
            m7c.R(zy1Var22, j6c.c0(L0(i2), 1, -1), null, m7c.M(i2), f6cVar);
            this.h2.addView(this.C2, 0, zdf.e(44, 44, 21));
            this.C2.setOnClickListener(new tx1(this, (byte) 21));
        }
        cm.V3(this.C2, z2, 1.0f, true, 1.0f, z, new qx1(this, (byte) 13));
        if (z2) {
        }
    }

    public final x02 C() {
        yz1 yz1Var = this.I0;
        CharSequence[] charSequenceArr = {cm.p1(yz1Var == null ? "" : yz1Var.getTextToUse())};
        ArrayList Y = l47.d0(this.U).Y(charSequenceArr, true, true);
        CharSequence charSequence = charSequenceArr[0];
        int size = Y.size();
        for (int i = 0; i < size; i++) {
            TLRPC.MessageEntity messageEntity = (TLRPC.MessageEntity) Y.get(i);
            if (messageEntity.offset + messageEntity.length > charSequence.length()) {
                messageEntity.length = charSequence.length() - messageEntity.offset;
            }
        }
        x02 x02Var = new x02();
        x02Var.a = charSequence.toString();
        x02Var.b = Y;
        return x02Var;
    }

    public final l02 C0(ug7 ug7Var, boolean z) {
        l02 l02Var = new l02(ug7Var.K1, ug7Var.k, true, true);
        if (z) {
            yz1 yz1Var = this.I0;
            CharSequence[] charSequenceArr = {yz1Var == null ? "" : yz1Var.getTextToUse()};
            ArrayList Y = l47.d0(this.U).Y(charSequenceArr, true, true);
            SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder(charSequenceArr[0].toString());
            ug7.b(spannableStringBuilder, Y, true, true, false, true, 0);
            l02Var.z = ug7.H5(m14.m(spannableStringBuilder, j6c.i2.getFontMetricsInt(), false, null, 0), Y, j6c.i2.getFontMetricsInt(), false);
        }
        return l02Var;
    }

    public final void C1() {
        if (this.M1 || this.V1 != null) {
            cm.r(this.Z1);
            ValueAnimator valueAnimator = this.Y1;
            if (valueAnimator != null) {
                valueAnimator.cancel();
                this.Y1 = null;
            }
            b9d b9dVar = this.V1;
            if (b9dVar != null) {
                if (b9dVar.c.hasFocus()) {
                    cm.w1(this.V1.c);
                    this.V1.c.clearFocus();
                }
                this.V1.setCollapsing(true);
            }
            this.W1 = false;
            this.d6 = false;
            X1(false);
            v(0.0f);
            vl9 vl9Var = this.l1;
            if (vl9Var != null) {
                vl9Var.setVisibility(8);
            }
            ei9 ei9Var = this.k1;
            if (ei9Var != null) {
                ei9Var.setVisibility(0);
            }
            l lVar = this.G2;
            if (lVar != null) {
                this.f6 = 0.0f;
                lVar.setTranslationY(this.g6 + this.c9);
            }
            gz1 gz1Var = this.N0;
            if (gz1Var != null) {
                cm.r(this.e6);
                gz1Var.setIconDimmed(false);
            }
        }
    }

    public final void C2() {
        yz1 yz1Var = this.I0;
        if (yz1Var != null) {
            yz1Var.setTranslationX(this.L + this.K);
        }
    }

    public final float D(boolean z) {
        float f;
        float f2;
        fo0 fo0Var = this.X8;
        ef4 ef4Var = this.W8;
        if (z) {
            f = ef4Var.h ? ef4Var.g : ef4Var.f;
            f2 = fo0Var.f ? 1.0f : 0.0f;
        } else {
            f = ef4Var.f;
            f2 = fo0Var.e;
        }
        return ((this.y2 != null ? r2.getMeasuredHeight() : 0) * f2) + f;
    }

    public final void D0() {
        if (this.B6 != null || this.I0 == null) {
            return;
        }
        et3 et3Var = new et3(this.I0);
        this.B6 = et3Var;
        et3Var.C = true;
        et3Var.D = true;
        et3Var.F = 0.0f;
        et3Var.E = cm.M(5.0f);
        dd2 H0 = H0();
        if (H0 != null) {
            if (this.N6 == null) {
                this.N6 = new rs3();
            }
            if (H0.n == null) {
                H0.n = new g21((Object) this, (Object) H0, (byte) 20);
            }
        }
        int max = Math.max(this.I0.getWidth(), cm.q.x);
        et3 et3Var2 = this.B6;
        int M = cm.M(160.0f);
        et3Var2.getClass();
        edb edbVar = et3Var2.c;
        if (max <= 0 || M <= 0) {
            return;
        }
        int M2 = (cm.M(4.0f) + max) * M;
        int[] iArr = et3Var2.G;
        if (iArr == null || iArr.length < M2) {
            try {
                et3Var2.G = new int[M2];
            } catch (Throwable unused) {
            }
        }
        try {
            Bitmap createBitmap = Bitmap.createBitmap(cm.M(24.0f), cm.M(12.0f), Bitmap.Config.ARGB_8888);
            Canvas canvas = new Canvas(createBitmap);
            canvas.drawColor(-16777216);
            int i = et3Var2.w;
            int i2 = et3Var2.x;
            et3Var2.w = 0;
            et3Var2.x = createBitmap.getHeight();
            int f = et3Var2.f(64, createBitmap, true);
            for (int i3 = 0; i3 < f; i3++) {
                float[] fArr = et3Var2.i;
                int i4 = i3 * 3;
                edbVar.h(fArr[i4], fArr[i4 + 1], 1.0f, -1.0f, 0.05f, 0.0f);
            }
            edbVar.b(canvas, 1.0f);
            edbVar.a();
            et3Var2.k = 0;
            et3Var2.w = i;
            et3Var2.x = i2;
            createBitmap.recycle();
        } catch (Throwable unused2) {
        }
    }

    public final void D1() {
        if (this.y7 && this.z7) {
            e3();
            this.p8 = SystemClock.uptimeMillis();
        }
        a3(true);
        vl9 vl9Var = this.l1;
        if (vl9Var != null) {
            vl9Var.setPlaying(false);
        }
        if (this.W3 != null) {
            this.R3.w1(2, 0, this.S ? Integer.MAX_VALUE : 0, this.y8, 0L, true);
            this.y8 = 0L;
            this.N0.setEffect(0L);
        } else {
            ug7 ug7Var = MediaController.x().y0;
            if (ug7Var != null && ug7Var == this.V3) {
                MediaController.x().l(true, true, false, false);
            }
        }
        if (this.U3 != null) {
            if (g31.a) {
                le9.s(this.U3, new StringBuilder("delete file "));
            }
            new File(this.U3).delete();
        }
        MediaController.x().i(true);
        l47 d0 = l47.d0(this.U);
        long j = this.I3;
        zw1 zw1Var = this.H3;
        d0.E1(j, (zw1Var == null || !zw1Var.A4) ? 0L : zw1Var.c(), null);
        MediaController.x().A0(0, 0, false, false);
        this.a2 = 0L;
        R0(false);
        P(true);
    }

    public final void D2(TLRPC.Chat chat, TLRPC.UserFull userFull) {
        s02 s02Var;
        this.E0 = false;
        boolean z = true;
        this.b = true;
        this.D0 = true;
        this.B0 = true;
        this.C0 = true;
        if (chat != null) {
            this.e1 = (dg2.v(chat) || (dg2.s(chat) && this.W2)) ? false : true;
            this.b = dg2.t(chat);
            boolean q = dg2.q(chat);
            this.D0 = q;
            boolean z2 = (this.b || q) ? false : true;
            this.E0 = z2;
            this.n = z2 ? 0.5f : 1.0f;
            y2();
            if (!this.E0 && (s02Var = this.Y0) != null) {
                s02Var.I(-this.I3, !this.D0, !this.b);
            }
            this.B0 = dg2.s(chat);
            this.C0 = dg2.v(chat);
        } else if (userFull != null) {
            this.e1 = userFull.voice_messages_forbidden;
            this.O = userFull;
        }
        if (chat != null || userFull != null) {
            this.q1 = this.e1;
            this.n1 = chat != null ? !dg2.v(chat) : userFull.voice_messages_forbidden;
            this.r1 = chat != null && dg2.s(chat) && this.W2;
        }
        boolean z3 = this.n1 && this.D0 && !this.f9 && w4f.a(getContext());
        this.o1 = z3;
        this.e1 = this.q1 && !z3;
        m0();
        if (this.n1 && !this.p1) {
            this.p1 = true;
            DictationAsr.j(this.t1);
            if (!ct3.h()) {
                ct3.k();
            }
        }
        float f = this.e1 ? 0.5f : 1.0f;
        a aVar = this.d1;
        aVar.setAlpha(f);
        aVar.invalidate();
        PorterDuffColorFilter porterDuffColorFilter = new PorterDuffColorFilter(this.e1 ? L0(j6c.Fl) : -1, PorterDuff.Mode.SRC_IN);
        ez1 ez1Var = this.f1;
        ez1Var.setColorFilter(porterDuffColorFilter);
        ez1Var.invalidate();
        z2(false);
        boolean z4 = this.g1;
        if (!this.B0 && z4) {
            z4 = false;
        }
        if (this.o1 && this.r1) {
            z4 = ep7.e1().getBoolean("currentModeVideo", false);
        }
        if (this.C0 || z4 || this.o1) {
            z = z4;
        } else if (!this.W2) {
            z = false;
        }
        if (this.o1 && !this.r1) {
            z = false;
        }
        Z1(z, false);
        i12 i12Var = this.d2;
        if (i12Var != null) {
            i12Var.e(k0());
        }
        ez1Var.invalidate();
    }

    public final boolean E() {
        yz1 yz1Var;
        Editable text;
        zw1 zw1Var = this.H3;
        if (zw1Var == null || zw1Var.B() || this.n6) {
            return false;
        }
        ns3 ns3Var = this.m1;
        if (ns3Var == null || !ns3Var.q()) {
            return this.v2 ? this.w2 != null : (this.T3 != null || (yz1Var = this.I0) == null || (text = yz1Var.getText()) == null || TextUtils.isEmpty(text.toString().trim())) ? false : true;
        }
        return false;
    }

    public final ns3 E0() {
        ns3 ns3Var = this.m1;
        if (ns3Var != null) {
            return ns3Var;
        }
        ns3 ns3Var2 = new ns3(getContext(), new e(this));
        this.m1 = ns3Var2;
        return ns3Var2;
    }

    public final void E1(TL_iv.RichMessage richMessage) {
        zw1 zw1Var = this.H3;
        if (zw1Var != null) {
            l47.d0(this.U).U1(zw1Var.a(), zw1Var.T5(zw1Var.I5), "", null, null, null, null, 0L, false, false, richMessage);
        }
        setRichDraftPreview(richMessage);
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v102, types: [android.view.View, b6] */
    /* JADX WARN: Type inference failed for: r0v103, types: [android.view.View, org.telegram.ui.Components.ChatActivityEnterView$RecordCircle] */
    /* JADX WARN: Type inference failed for: r0v104, types: [android.view.View, org.telegram.ui.Components.l] */
    /* JADX WARN: Type inference failed for: r0v116, types: [org.telegram.ui.Components.ChatActivityEnterView$RecordCircle] */
    /* JADX WARN: Type inference failed for: r0v144, types: [td1] */
    /* JADX WARN: Type inference failed for: r0v22, types: [e22] */
    /* JADX WARN: Type inference failed for: r0v96, types: [i84, s02] */
    /* JADX WARN: Type inference failed for: r0v99, types: [c12] */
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
    /* JADX WARN: Type inference failed for: r15v63 */
    /* JADX WARN: Type inference failed for: r15v64 */
    /* JADX WARN: Type inference failed for: r15v65 */
    /* JADX WARN: Type inference failed for: r15v66 */
    /* JADX WARN: Type inference failed for: r3v28, types: [e22] */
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
    public void E2(int i, boolean z) {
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
        int i10;
        char c4;
        m12 m12Var;
        int i11;
        boolean z5;
        float f2;
        ?? r143;
        int i12;
        float f3;
        int i13;
        char c5;
        char c6;
        ViewGroup viewGroup;
        ViewGroup.LayoutParams layoutParams;
        int i14;
        float f4;
        p12 p12Var = p12.a;
        p12 p12Var2 = p12.b;
        Float valueOf = Float.valueOf(0.0f);
        if (i == 0 || i == 3) {
            b3();
        }
        if (i == 1 || i == 2 || i == 4 || i == 5) {
            i2 = 2;
            i3 = 4;
            i4 = 1;
            r14 = 0;
            a3(z);
        } else if (i == 0 && this.y7 && this.z7) {
            N2(false);
            i3 = 4;
            i4 = 1;
            i2 = 2;
            r14 = 0;
            T2(0.0f, 0L, 160L);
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
                if (this.y7) {
                    T2(0.0f, 640L, 120L);
                    r14 = z7;
                    i4 = z6;
                }
            }
        }
        this.K1 = SystemClock.uptimeMillis() + 1500;
        m3(i);
        Runnable runnable = this.j0;
        if (runnable != null) {
            cm.r(runnable);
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
                this.m7 = i;
                return;
            }
            ?? r5 = this.m7 == 3 ? i4 : r14;
            if (r5 == false) {
                this.S = r14;
                this.o7 = r14;
                l lVar = this.G2;
                if (lVar != null) {
                    lVar.H.f(i4, r14, r14);
                }
                l47 d0 = l47.d0(this.U);
                long j2 = this.I3;
                zw1 zw1Var = this.H3;
                d0.h2(j2, (zw1Var == null || !zw1Var.A4) ? 0L : zw1Var.c(), this.S);
                this.a2 = 0L;
            }
            d0();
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
                pj4.f(e);
            }
            cm.g2(this.G3);
            ?? r02 = this.R3;
            if (r02 != 0) {
                r02.s0(r14);
            }
            AnimatorSet animatorSet = this.l3;
            if (animatorSet != null) {
                animatorSet.cancel();
            }
            AnimatorSet animatorSet2 = this.m3;
            if (animatorSet2 != null) {
                animatorSet2.cancel();
            }
            g0();
            ?? r03 = this.h1;
            if (r03 != 0) {
                r03.setVisibility(r14);
            }
            f0();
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
            i12 i12Var = this.d2;
            if (i12Var != null) {
                i12Var.d();
                this.d2.i();
                this.d2.setScaleX(0.0f);
                this.d2.setScaleY(0.0f);
                this.d2.e = i4;
            }
            this.l3 = new AnimatorSet();
            this.c1.setVisibility(k0() ? i3 : r14);
            SlideTextView slideTextView = this.c2;
            if (slideTextView != null) {
                slideTextView.setVisibility(k0() ? i3 : r14);
            }
            i12 i12Var2 = this.d2;
            if (i12Var2 != null) {
                i12Var2.e(k0());
            }
            this.c1.setTranslationX(cm.M(20.0f));
            this.c1.setAlpha(0.0f);
            byte b = this.m7;
            SlideTextView slideTextView2 = this.c2;
            if (b != 3) {
                slideTextView2.setTranslationX(cm.M(20.0f));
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
            this.F2.h(this.m7 == 3 ? i4 : r14);
            this.c3 = r14;
            a1();
            AnimatorSet animatorSet3 = new AnimatorSet();
            xy1 xy1Var = this.U0;
            uy1 uy1Var = this.Q4;
            float[] fArr = new float[i4];
            fArr[r14] = 0.0f;
            ObjectAnimator ofFloat = ObjectAnimator.ofFloat(xy1Var, uy1Var, fArr);
            xy1 xy1Var2 = this.U0;
            uy1 uy1Var2 = this.S4;
            float[] fArr2 = new float[i4];
            fArr2[r14] = 0.0f;
            ObjectAnimator ofFloat2 = ObjectAnimator.ofFloat(xy1Var2, uy1Var2, fArr2);
            i12 i12Var3 = this.d2;
            float[] fArr3 = new float[i4];
            fArr3[r14] = 1.0f;
            ObjectAnimator ofFloat3 = ObjectAnimator.ofFloat(i12Var3, (Property<i12, Float>) property4, fArr3);
            i12 i12Var4 = this.d2;
            float[] fArr4 = new float[i4];
            fArr4[r14] = 1.0f;
            ObjectAnimator ofFloat4 = ObjectAnimator.ofFloat(i12Var4, (Property<i12, Float>) property3, fArr4);
            m12 m12Var2 = this.c1;
            boolean z9 = r14;
            float[] fArr5 = new float[i4];
            fArr5[z9 ? 1 : 0] = 0.0f;
            ObjectAnimator ofFloat5 = ObjectAnimator.ofFloat(m12Var2, (Property<m12, Float>) property, fArr5);
            m12 m12Var3 = this.c1;
            float[] fArr6 = new float[i4];
            fArr6[z9 ? 1 : 0] = 1.0f;
            ObjectAnimator ofFloat6 = ObjectAnimator.ofFloat(m12Var3, (Property<m12, Float>) property2, fArr6);
            Animator[] animatorArr = new Animator[6];
            animatorArr[z9 ? 1 : 0] = ofFloat;
            animatorArr[i4] = ofFloat2;
            animatorArr[i2] = ofFloat3;
            animatorArr[3] = ofFloat4;
            animatorArr[i3] = ofFloat5;
            animatorArr[5] = ofFloat6;
            animatorSet3.playTogether(animatorArr);
            SlideTextView slideTextView3 = this.c2;
            float[] fArr7 = new float[i4];
            fArr7[z9 ? 1 : 0] = 0.0f;
            ObjectAnimator ofFloat7 = ObjectAnimator.ofFloat(slideTextView3, (Property<SlideTextView, Float>) property, fArr7);
            Animator[] animatorArr2 = new Animator[i4];
            animatorArr2[z9 ? 1 : 0] = ofFloat7;
            animatorSet3.playTogether(animatorArr2);
            SlideTextView slideTextView4 = this.c2;
            float[] fArr8 = new float[i4];
            fArr8[z9 ? 1 : 0] = 1.0f;
            ObjectAnimator ofFloat8 = ObjectAnimator.ofFloat(slideTextView4, (Property<SlideTextView, Float>) property2, fArr8);
            Animator[] animatorArr3 = new Animator[i4];
            animatorArr3[z9 ? 1 : 0] = ofFloat8;
            animatorSet3.playTogether(animatorArr3);
            l lVar2 = this.G2;
            if (lVar2 != null) {
                float[] fArr9 = new float[i4];
                fArr9[z9 ? 1 : 0] = 1.0f;
                ObjectAnimator ofFloat9 = ObjectAnimator.ofFloat(lVar2, (Property<l, Float>) property2, fArr9);
                Animator[] animatorArr4 = new Animator[i4];
                animatorArr4[z9 ? 1 : 0] = ofFloat9;
                animatorSet3.playTogether(animatorArr4);
            }
            if (this.f1 != null) {
                a aVar = this.d1;
                float[] fArr10 = new float[i4];
                f4 = 0.0f;
                fArr10[z9 ? 1 : 0] = 0.0f;
                ObjectAnimator ofFloat10 = ObjectAnimator.ofFloat(aVar, (Property<a, Float>) property2, fArr10);
                Animator[] animatorArr5 = new Animator[i4];
                animatorArr5[z9 ? 1 : 0] = ofFloat10;
                animatorSet3.playTogether(animatorArr5);
            } else {
                f4 = 0.0f;
            }
            dr0 dr0Var = this.p0;
            if (dr0Var != null) {
                float[] fArr11 = new float[i4];
                fArr11[z9 ? 1 : 0] = f4;
                ObjectAnimator ofFloat11 = ObjectAnimator.ofFloat(dr0Var, (Property<dr0, Float>) property4, fArr11);
                dr0 dr0Var2 = this.p0;
                float[] fArr12 = new float[i4];
                fArr12[z9 ? 1 : 0] = f4;
                ObjectAnimator ofFloat12 = ObjectAnimator.ofFloat(dr0Var2, (Property<dr0, Float>) property3, fArr12);
                dr0 dr0Var3 = this.p0;
                float[] fArr13 = new float[i4];
                fArr13[z9 ? 1 : 0] = f4;
                ObjectAnimator ofFloat13 = ObjectAnimator.ofFloat(dr0Var3, (Property<dr0, Float>) property2, fArr13);
                Animator[] animatorArr6 = new Animator[3];
                animatorArr6[z9 ? 1 : 0] = ofFloat11;
                animatorArr6[i4] = ofFloat12;
                animatorArr6[i2] = ofFloat13;
                animatorSet3.playTogether(animatorArr6);
            }
            AnimatorSet animatorSet4 = new AnimatorSet();
            yz1 yz1Var = this.I0;
            float[] fArr14 = new float[i4];
            fArr14[z9 ? 1 : 0] = k0() ? 1.0f : 0.0f;
            ObjectAnimator ofFloat14 = ObjectAnimator.ofFloat(yz1Var, (Property<yz1, Float>) property2, fArr14);
            vy1 vy1Var = this.i1;
            float[] fArr15 = new float[i4];
            fArr15[z9 ? 1 : 0] = 1.0f;
            ObjectAnimator ofFloat15 = ObjectAnimator.ofFloat(vy1Var, (Property<vy1, Float>) property2, fArr15);
            Animator[] animatorArr7 = new Animator[i2];
            animatorArr7[z9 ? 1 : 0] = ofFloat14;
            animatorArr7[i4] = ofFloat15;
            animatorSet4.playTogether(animatorArr7);
            if (!k0()) {
                yz1 yz1Var2 = this.I0;
                uy1 uy1Var3 = this.U4;
                float[] fArr16 = new float[i4];
                fArr16[z9 ? 1 : 0] = cm.M(20.0f);
                ObjectAnimator ofFloat16 = ObjectAnimator.ofFloat(yz1Var2, uy1Var3, fArr16);
                Animator[] animatorArr8 = new Animator[i4];
                animatorArr8[z9 ? 1 : 0] = ofFloat16;
                animatorSet4.playTogether(animatorArr8);
            }
            if (r5 != false) {
                vl9 vl9Var = this.l1;
                float[] fArr17 = new float[i4];
                fArr17[z9 ? 1 : 0] = 0.0f;
                ObjectAnimator ofFloat17 = ObjectAnimator.ofFloat(vl9Var, (Property<vl9, Float>) property2, fArr17);
                Animator[] animatorArr9 = new Animator[i4];
                animatorArr9[z9 ? 1 : 0] = ofFloat17;
                animatorSet4.playTogether(animatorArr9);
                ei9 ei9Var = this.k1;
                float[] fArr18 = new float[i4];
                fArr18[z9 ? 1 : 0] = 0.0f;
                ObjectAnimator ofFloat18 = ObjectAnimator.ofFloat(ei9Var, (Property<ei9, Float>) property2, fArr18);
                Animator[] animatorArr10 = new Animator[i4];
                animatorArr10[z9 ? 1 : 0] = ofFloat18;
                animatorSet4.playTogether(animatorArr10);
                ei9 ei9Var2 = this.k1;
                float[] fArr19 = new float[i4];
                fArr19[z9 ? 1 : 0] = 0.0f;
                ObjectAnimator ofFloat19 = ObjectAnimator.ofFloat(ei9Var2, (Property<ei9, Float>) property3, fArr19);
                Animator[] animatorArr11 = new Animator[i4];
                animatorArr11[z9 ? 1 : 0] = ofFloat19;
                animatorSet4.playTogether(animatorArr11);
                ei9 ei9Var3 = this.k1;
                float[] fArr20 = new float[i4];
                fArr20[z9 ? 1 : 0] = 0.0f;
                ObjectAnimator ofFloat20 = ObjectAnimator.ofFloat(ei9Var3, (Property<ei9, Float>) property4, fArr20);
                Animator[] animatorArr12 = new Animator[i4];
                animatorArr12[z9 ? 1 : 0] = ofFloat20;
                animatorSet4.playTogether(animatorArr12);
                boolean i32 = i3();
                jz1 jz1Var = this.j1;
                if (i32) {
                    jz1Var.animate().cancel();
                    this.j1.animate().alpha(0.0f).setStartDelay(0L).setDuration(90L).setInterpolator(i83.g).start();
                } else {
                    float[] fArr21 = new float[i4];
                    fArr21[z9 ? 1 : 0] = 0.0f;
                    ObjectAnimator ofFloat21 = ObjectAnimator.ofFloat(jz1Var, (Property<jz1, Float>) property2, fArr21);
                    Animator[] animatorArr13 = new Animator[i4];
                    animatorArr13[z9 ? 1 : 0] = ofFloat21;
                    animatorSet4.playTogether(animatorArr13);
                }
            }
            if (this.B2 != null) {
                ValueAnimator o = o(cm.M(30.0f));
                hz1 hz1Var = this.B2;
                float[] fArr22 = new float[i4];
                fArr22[z9 ? 1 : 0] = 0.0f;
                ObjectAnimator ofFloat22 = ObjectAnimator.ofFloat(hz1Var, (Property<hz1, Float>) property2, fArr22);
                Animator[] animatorArr14 = new Animator[2];
                animatorArr14[z9 ? 1 : 0] = o;
                animatorArr14[i4] = ofFloat22;
                animatorSet4.playTogether(animatorArr14);
            }
            y6c y6cVar = this.h2;
            if (y6cVar != null) {
                uy1 uy1Var4 = this.T4;
                float[] fArr23 = new float[i4];
                fArr23[z9 ? 1 : 0] = cm.M(30.0f);
                ObjectAnimator ofFloat23 = ObjectAnimator.ofFloat(y6cVar, uy1Var4, fArr23);
                y6c y6cVar2 = this.h2;
                uy1 uy1Var5 = this.R4;
                float[] fArr24 = new float[i4];
                fArr24[z9 ? 1 : 0] = 0.0f;
                ObjectAnimator ofFloat24 = ObjectAnimator.ofFloat(y6cVar2, uy1Var5, fArr24);
                Animator[] animatorArr15 = new Animator[2];
                animatorArr15[z9 ? 1 : 0] = ofFloat23;
                animatorArr15[i4] = ofFloat24;
                animatorSet4.playTogether(animatorArr15);
                ViewPropertyAnimator viewPropertyAnimator = this.i2;
                if (viewPropertyAnimator != null) {
                    viewPropertyAnimator.cancel();
                    this.i2 = null;
                }
                zy1 zy1Var = this.j2;
                this.n2 = 0.0f;
                float[] fArr25 = new float[i4];
                fArr25[z9 ? 1 : 0] = 0.0f;
                ObjectAnimator ofFloat25 = ObjectAnimator.ofFloat(zy1Var, (Property<zy1, Float>) property2, fArr25);
                zy1 zy1Var2 = this.j2;
                float[] fArr26 = new float[i4];
                fArr26[z9 ? 1 : 0] = 0.5f;
                ObjectAnimator ofFloat26 = ObjectAnimator.ofFloat(zy1Var2, (Property<zy1, Float>) property3, fArr26);
                zy1 zy1Var3 = this.j2;
                float[] fArr27 = new float[i4];
                fArr27[z9 ? 1 : 0] = 0.5f;
                ObjectAnimator ofFloat27 = ObjectAnimator.ofFloat(zy1Var3, (Property<zy1, Float>) property4, fArr27);
                Animator[] animatorArr16 = new Animator[3];
                animatorArr16[z9 ? 1 : 0] = ofFloat25;
                animatorArr16[i4] = ofFloat26;
                animatorArr16[2] = ofFloat27;
                animatorSet4.playTogether(animatorArr16);
            }
            e22 e22Var = this.V8;
            if (e22Var != null) {
                e22Var.e(z9 ? 1 : 0, z9, i4);
            }
            if (r5 != false && i3()) {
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
                    pj4.f(e2);
                }
            }
            cm.N3(this.G3);
            this.e4 = false;
            if (!this.o3) {
                this.m7 = i;
                return;
            }
            this.V.b().P4(this.I3, getThreadMessageId());
            this.o3 = false;
            s02 s02Var = this.Y0;
            if (s02Var != null) {
                s02Var.setEnabled(i4);
            }
            AnimatorSet animatorSet7 = this.l3;
            if (animatorSet7 != null) {
                z2 = animatorSet7.isRunning();
                ez1 ez1Var = this.f1;
                if (ez1Var != null) {
                    ez1Var.setScaleX(1.0f);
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
            yz1 yz1Var3 = this.I0;
            if (yz1Var3 != null) {
                yz1Var3.setVisibility(0);
            }
            this.l3 = new AnimatorSet();
            if (z2 || i == i3) {
                float f5 = 0.5f;
                ez1 ez1Var2 = this.f1;
                if (ez1Var2 != null) {
                    ez1Var2.setVisibility(0);
                }
                AnimatorSet animatorSet9 = this.l3;
                ObjectAnimator ofFloat28 = ObjectAnimator.ofFloat(this.U0, this.Q4, 1.0f);
                xy1 xy1Var3 = this.U0;
                uy1 uy1Var6 = this.S4;
                if (!this.E0) {
                    f5 = 1.0f;
                }
                animatorSet9.playTogether(ofFloat28, ObjectAnimator.ofFloat(xy1Var3, uy1Var6, f5), ObjectAnimator.ofFloat(this.d2, (Property<i12, Float>) property4, 0.0f), ObjectAnimator.ofFloat(this.d2, (Property<i12, Float>) property3, 0.0f), ObjectAnimator.ofFloat(this.F2, this.m4, 0.0f), ObjectAnimator.ofFloat(this.F2, this.n4, 0.0f), ObjectAnimator.ofFloat(this.d1, (Property<a, Float>) property2, 1.0f), ObjectAnimator.ofFloat(this.c1, (Property<m12, Float>) property2, 0.0f), ObjectAnimator.ofFloat(this.d1, (Property<a, Float>) property2, 1.0f), ObjectAnimator.ofFloat(this.I0, (Property<yz1, Float>) property2, 1.0f), ObjectAnimator.ofFloat(this.I0, this.U4, 0.0f), ObjectAnimator.ofFloat(this, "slideToCancelProgress", 1.0f));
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
                dr0 dr0Var4 = this.p0;
                if (dr0Var4 != null) {
                    AnimatorSet animatorSet10 = this.l3;
                    float[] fArr30 = new float[i5];
                    f = 1.0f;
                    fArr30[c] = 1.0f;
                    ObjectAnimator ofFloat29 = ObjectAnimator.ofFloat(dr0Var4, (Property<dr0, Float>) property4, fArr30);
                    dr0 dr0Var5 = this.p0;
                    float[] fArr31 = new float[i5];
                    fArr31[c] = 1.0f;
                    ObjectAnimator ofFloat30 = ObjectAnimator.ofFloat(dr0Var5, (Property<dr0, Float>) property3, fArr31);
                    dr0 dr0Var6 = this.p0;
                    float[] fArr32 = new float[i5];
                    fArr32[c] = 1.0f;
                    ObjectAnimator ofFloat31 = ObjectAnimator.ofFloat(dr0Var6, (Property<dr0, Float>) property2, fArr32);
                    Animator[] animatorArr19 = new Animator[3];
                    animatorArr19[c] = ofFloat29;
                    animatorArr19[i5] = ofFloat30;
                    animatorArr19[2] = ofFloat31;
                    animatorSet10.playTogether(animatorArr19);
                } else {
                    f = 1.0f;
                }
                ez1 ez1Var3 = this.f1;
                if (ez1Var3 != null) {
                    ez1Var3.setScaleX(f);
                    this.f1.setScaleY(f);
                    i6 = 1;
                    this.l3.playTogether(ObjectAnimator.ofFloat(this.d1, (Property<a, Float>) property2, f));
                    this.f1.j(this.g1 ? p12Var2 : p12Var, true);
                } else {
                    i6 = 1;
                }
                if (this.B2 != null) {
                    AnimatorSet animatorSet11 = this.l3;
                    ValueAnimator o2 = o(0.0f);
                    hz1 hz1Var2 = this.B2;
                    float[] fArr33 = new float[i6];
                    fArr33[0] = 1.0f;
                    ObjectAnimator ofFloat32 = ObjectAnimator.ofFloat(hz1Var2, (Property<hz1, Float>) property2, fArr33);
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
                    z1();
                    z3 = true;
                    r142 = 0;
                    this.l3.playTogether(ObjectAnimator.ofFloat(this.h2, this.T4, 0.0f), ObjectAnimator.ofFloat(this.h2, this.R4, l3() ? 0.0f : 1.0f));
                    this.l3.playTogether(z());
                    AnimatorSet animatorSet12 = this.l3;
                    zy1 zy1Var4 = this.j2;
                    this.n2 = 1.0f;
                    animatorSet12.playTogether(ObjectAnimator.ofFloat(zy1Var4, (Property<zy1, Float>) property2, 1.0f), ObjectAnimator.ofFloat(this.j2, (Property<zy1, Float>) property3, 1.0f), ObjectAnimator.ofFloat(this.j2, (Property<zy1, Float>) property4, 1.0f));
                } else {
                    r142 = 0;
                    z3 = true;
                }
                ?? r06 = this.V8;
                if (r06 != 0) {
                    r06.e(r142, r142, z3);
                }
                this.c3 = z3;
                a1();
                this.l3.setDuration(150L);
            } else {
                if (i == 3) {
                    d0();
                    f0();
                    s(z);
                    SlideTextView slideTextView5 = this.c2;
                    if (slideTextView5 != null) {
                        slideTextView5.setEnabled(false);
                    }
                    if (this.g1) {
                        vl9 vl9Var2 = this.l1;
                        if (vl9Var2 != null) {
                            vl9Var2.setVisibility(8);
                        }
                        vy1 vy1Var2 = this.i1;
                        if (vy1Var2 != null) {
                            vy1Var2.setAlpha(1.0f);
                            this.i1.setVisibility(0);
                        }
                        ei9 ei9Var4 = this.k1;
                        if (ei9Var4 != null) {
                            ei9Var4.setProgress(0.0f);
                            this.k1.i();
                        }
                        f3 = 1.0f;
                    } else {
                        jz1 jz1Var2 = this.j1;
                        if (jz1Var2 != null) {
                            jz1Var2.setVisibility(8);
                            a1();
                        }
                        vy1 vy1Var3 = this.i1;
                        if (vy1Var3 != null) {
                            i13 = 0;
                            vy1Var3.setVisibility(0);
                            f3 = 1.0f;
                            this.i1.setAlpha(1.0f);
                        } else {
                            f3 = 1.0f;
                            i13 = 0;
                        }
                        vl9 vl9Var3 = this.l1;
                        if (vl9Var3 != null) {
                            vl9Var3.setVisibility(i13);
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
                    ei9 ei9Var5 = this.k1;
                    if (ei9Var5 != null) {
                        ei9Var5.setAlpha(0.0f);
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
                        FrameLayout.LayoutParams layoutParams2 = new FrameLayout.LayoutParams(viewGroup.getMeasuredWidth() - (this.R2 == null ? y40.d(44.0f, this.N0.l(), 0) : 0), cm.M(44.0f));
                        layoutParams2.gravity = 80;
                        layoutParams2.leftMargin = cm.M(7.0f);
                        layoutParams2.rightMargin = cm.M(7.0f);
                        this.e2.addView(this.i1, layoutParams2);
                        this.j1.setVisibility(8);
                    }
                    a1();
                    AnimatorSet animatorSet13 = new AnimatorSet();
                    if (z) {
                        this.l1.setAllowDraw(false);
                        ValueAnimator ofFloat33 = ValueAnimator.ofFloat(0.0f, 1.0f);
                        ofFloat33.addUpdateListener(new qx1(this, (byte) 15));
                        ofFloat33.addListener(new i(this));
                        ofFloat33.setDuration(this.g1 ? 490L : this.M1 ? 560L : 580L);
                        if (this.M1 && !this.g1) {
                            ofFloat33.setInterpolator(new LinearInterpolator());
                        }
                        AnimatorSet animatorSet14 = new AnimatorSet();
                        i12 i12Var5 = this.d2;
                        float[] fArr34 = new float[i4];
                        fArr34[0] = 0.0f;
                        ObjectAnimator ofFloat34 = ObjectAnimator.ofFloat(i12Var5, (Property<i12, Float>) property4, fArr34);
                        i12 i12Var6 = this.d2;
                        float[] fArr35 = new float[i4];
                        fArr35[0] = 0.0f;
                        ObjectAnimator ofFloat35 = ObjectAnimator.ofFloat(i12Var6, (Property<i12, Float>) property3, fArr35);
                        m12 m12Var4 = this.c1;
                        float[] fArr36 = new float[i4];
                        fArr36[0] = 0.0f;
                        ObjectAnimator ofFloat36 = ObjectAnimator.ofFloat(m12Var4, (Property<m12, Float>) property2, fArr36);
                        ObjectAnimator ofFloat37 = ObjectAnimator.ofFloat(this.c1, (Property<m12, Float>) property, -cm.M(20.0f));
                        ObjectAnimator ofFloat38 = ObjectAnimator.ofFloat(this.c2, (Property<SlideTextView, Float>) property2, 0.0f);
                        ObjectAnimator ofFloat39 = ObjectAnimator.ofFloat(this.k1, (Property<ei9, Float>) property2, 1.0f);
                        ObjectAnimator ofFloat40 = ObjectAnimator.ofFloat(this.k1, (Property<ei9, Float>) property4, 1.0f);
                        ObjectAnimator ofFloat41 = ObjectAnimator.ofFloat(this.k1, (Property<ei9, Float>) property3, 1.0f);
                        ObjectAnimator ofFloat42 = ObjectAnimator.ofFloat(this.U0, this.Q4, 0.0f);
                        ObjectAnimator ofFloat43 = ObjectAnimator.ofFloat(this.U0, this.S4, 0.0f);
                        ObjectAnimator ofFloat44 = ObjectAnimator.ofFloat(this.I0, (Property<yz1, Float>) property2, 0.0f);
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
                            float f6 = (i3() && this.g1) ? 1.0f : 0.0f;
                            this.k1.setAlpha(0.0f);
                            this.k1.setScaleX(f6);
                            this.k1.setScaleY(f6);
                        }
                        if (this.f1 != null) {
                            i14 = 1;
                            animatorSet14.playTogether(ObjectAnimator.ofFloat(this.d1, (Property<a, Float>) property2, 1.0f), ObjectAnimator.ofFloat(this.d1, (Property<a, Float>) property3, 1.0f), ObjectAnimator.ofFloat(this.d1, (Property<a, Float>) property4, 1.0f));
                            this.f1.j(this.g1 ? p12Var2 : p12Var, true);
                        } else {
                            i14 = 1;
                        }
                        dr0 dr0Var7 = this.p0;
                        if (dr0Var7 != null) {
                            float[] fArr37 = new float[i14];
                            fArr37[0] = 0.0f;
                            ObjectAnimator ofFloat45 = ObjectAnimator.ofFloat(dr0Var7, (Property<dr0, Float>) property2, fArr37);
                            dr0 dr0Var8 = this.p0;
                            float[] fArr38 = new float[i14];
                            fArr38[0] = 0.0f;
                            ObjectAnimator ofFloat46 = ObjectAnimator.ofFloat(dr0Var8, (Property<dr0, Float>) property3, fArr38);
                            dr0 dr0Var9 = this.p0;
                            float[] fArr39 = new float[i14];
                            fArr39[0] = 0.0f;
                            ObjectAnimator ofFloat47 = ObjectAnimator.ofFloat(dr0Var9, (Property<dr0, Float>) property4, fArr39);
                            Animator[] animatorArr22 = new Animator[3];
                            animatorArr22[0] = ofFloat45;
                            animatorArr22[i14] = ofFloat46;
                            animatorArr22[2] = ofFloat47;
                            animatorSet14.playTogether(animatorArr22);
                        }
                        animatorSet14.addListener(new ty1(this, (byte) 11));
                        boolean z10 = this.M1 && !this.g1;
                        animatorSet14.setDuration(z10 ? 120L : 150L);
                        animatorSet14.setStartDelay(z10 ? 0L : 150L);
                        if (this.g1) {
                            this.j1.animate().cancel();
                            this.j1.setAlpha(0.0f);
                            animatorSet13.playTogether(ObjectAnimator.ofFloat(this.j1, (Property<jz1, Float>) property2, 1.0f));
                            animatorSet13.setDuration(i3() ? 220L : 150L);
                            animatorSet13.setStartDelay(i3() ? 120L : 430L);
                        }
                        this.l3.playTogether(animatorSet14, ofFloat33, animatorSet13);
                        this.l3.addListener(new k8(this, viewGroup, layoutParams, (byte) 3));
                    } else {
                        g0();
                        this.m4.set(this.F2, Float.valueOf(1.0f));
                        this.F2.setTransformToSeekbar(1.0f);
                        if (!this.g1) {
                            float f7 = this.g5;
                            if (f7 != 0.0f && this.l1 != null) {
                                float interpolation = i83.j.getInterpolation(Math.max(0.0f, ((f7 - 0.38f) - 0.25f) / 0.37f));
                                vl9 vl9Var4 = this.l1;
                                if (this.M1) {
                                    interpolation = 1.0f;
                                }
                                vl9Var4.setAlpha(interpolation);
                                this.l1.invalidate();
                            }
                        }
                        this.d2.setScaleY(0.0f);
                        this.d2.setScaleX(0.0f);
                        this.c1.setAlpha(0.0f);
                        this.c1.setTranslationX(-cm.M(20.0f));
                        this.c2.setAlpha(0.0f);
                        this.k1.setAlpha(1.0f);
                        this.k1.setScaleY(1.0f);
                        this.k1.setScaleX(1.0f);
                        this.Q4.set(this.U0, valueOf);
                        this.S4.set(this.U0, valueOf);
                        this.I0.setAlpha(0.0f);
                        ez1 ez1Var4 = this.f1;
                        if (ez1Var4 != null) {
                            ez1Var4.j(this.g1 ? p12Var2 : p12Var, z);
                            this.d1.setAlpha(1.0f);
                            this.d1.setScaleX(1.0f);
                            this.d1.setScaleY(1.0f);
                        }
                        dr0 dr0Var10 = this.p0;
                        if (dr0Var10 != null) {
                            dr0Var10.setAlpha(0.0f);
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
                        y2();
                        a1();
                    }
                } else if (i == 2 || i == 5) {
                    ez1 ez1Var5 = this.f1;
                    if (ez1Var5 != null) {
                        ez1Var5.setVisibility(0);
                    }
                    this.c3 = true;
                    a1();
                    ValueAnimator e0 = e0();
                    if (e0 != null) {
                        cm.g3(new iy1(this, (byte) 21), 80L);
                    }
                    AnimatorSet animatorSet15 = new AnimatorSet();
                    if (e0 == null) {
                        c2 = 0;
                        i7 = 1;
                        animatorSet15.playTogether(ObjectAnimator.ofFloat(this.U0, this.Q4, 1.0f), ObjectAnimator.ofFloat(this.U0, this.S4, this.E0 ? 0.5f : 1.0f), ObjectAnimator.ofFloat(this.d2, (Property<i12, Float>) property4, 0.0f), ObjectAnimator.ofFloat(this.d2, (Property<i12, Float>) property3, 0.0f));
                    } else {
                        c2 = 0;
                        i7 = 1;
                    }
                    l lVar5 = this.G2;
                    int i15 = i7;
                    if (lVar5 != null) {
                        float[] fArr40 = new float[i15];
                        fArr40[c2] = 0.0f;
                        ObjectAnimator ofFloat48 = ObjectAnimator.ofFloat(lVar5, (Property<l, Float>) property2, fArr40);
                        ofFloat48.setDuration(160L);
                        ofFloat48.setInterpolator(i83.g);
                        AnimatorSet animatorSet16 = this.l3;
                        Animator[] animatorArr23 = new Animator[i15];
                        animatorArr23[c2] = ofFloat48;
                        animatorSet16.playTogether(animatorArr23);
                        this.G2.h();
                    }
                    dr0 dr0Var11 = this.p0;
                    if (dr0Var11 != null) {
                        float[] fArr41 = new float[i15];
                        fArr41[c2] = 1.0f;
                        ObjectAnimator ofFloat49 = ObjectAnimator.ofFloat(dr0Var11, (Property<dr0, Float>) property4, fArr41);
                        dr0 dr0Var12 = this.p0;
                        float[] fArr42 = new float[i15];
                        fArr42[c2] = 1.0f;
                        ObjectAnimator ofFloat50 = ObjectAnimator.ofFloat(dr0Var12, (Property<dr0, Float>) property3, fArr42);
                        dr0 dr0Var13 = this.p0;
                        float[] fArr43 = new float[i15];
                        fArr43[c2] = 1.0f;
                        ObjectAnimator ofFloat51 = ObjectAnimator.ofFloat(dr0Var13, (Property<dr0, Float>) property2, fArr43);
                        Animator[] animatorArr24 = new Animator[3];
                        animatorArr24[c2] = ofFloat49;
                        animatorArr24[i15] = ofFloat50;
                        animatorArr24[2] = ofFloat51;
                        animatorSet15.playTogether(animatorArr24);
                    }
                    AnimatorSet animatorSet17 = new AnimatorSet();
                    if (e0 != null) {
                        SlideTextView slideTextView7 = this.c2;
                        float[] fArr44 = new float[i15];
                        fArr44[c2] = 0.0f;
                        ObjectAnimator ofFloat52 = ObjectAnimator.ofFloat(slideTextView7, (Property<SlideTextView, Float>) property2, fArr44);
                        Animator[] animatorArr25 = new Animator[i15];
                        animatorArr25[c2] = ofFloat52;
                        animatorSet17.playTogether(animatorArr25);
                        valueAnimator = e0;
                    } else {
                        m12 m12Var5 = this.c1;
                        float[] fArr45 = new float[i15];
                        fArr45[c2] = 0.0f;
                        ObjectAnimator ofFloat53 = ObjectAnimator.ofFloat(m12Var5, (Property<m12, Float>) property2, fArr45);
                        m12 m12Var6 = this.c1;
                        float[] fArr46 = new float[i15];
                        fArr46[c2] = -cm.M(20.0f);
                        ObjectAnimator ofFloat54 = ObjectAnimator.ofFloat(m12Var6, (Property<m12, Float>) property, fArr46);
                        SlideTextView slideTextView8 = this.c2;
                        float[] fArr47 = new float[i15];
                        fArr47[c2] = 0.0f;
                        ObjectAnimator ofFloat55 = ObjectAnimator.ofFloat(slideTextView8, (Property<SlideTextView, Float>) property2, fArr47);
                        SlideTextView slideTextView9 = this.c2;
                        valueAnimator = e0;
                        float[] fArr48 = new float[1];
                        fArr48[c2] = -cm.M(20.0f);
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
                        zy1 zy1Var5 = this.j2;
                        if (zy1Var5 != null && zy1Var5.getVisibility() == 0) {
                            this.j2.setScaleX(0.5f);
                            this.j2.setScaleY(0.5f);
                        }
                        zy1 zy1Var6 = this.p2;
                        if (zy1Var6 != null && zy1Var6.getVisibility() == 0) {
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
                            z1();
                            i11 = 1;
                            animatorSet15.playTogether(ObjectAnimator.ofFloat(this.h2, this.R4, (l3() || this.X6) ? 0.0f : 1.0f), ObjectAnimator.ofFloat(this.h2, this.T4, 0.0f));
                            animatorSet15.playTogether(z());
                            zy1 zy1Var7 = this.j2;
                            this.n2 = 1.0f;
                            z5 = false;
                            animatorSet15.playTogether(ObjectAnimator.ofFloat(zy1Var7, (Property<zy1, Float>) property2, 1.0f), ObjectAnimator.ofFloat(this.j2, (Property<zy1, Float>) property3, 1.0f), ObjectAnimator.ofFloat(this.j2, (Property<zy1, Float>) property4, 1.0f));
                        } else {
                            i11 = 1;
                            z5 = false;
                        }
                        e22 e22Var2 = this.V8;
                        boolean z11 = z5;
                        if (e22Var2 != null) {
                            e22Var2.e(z11 ? 1 : 0, z11, i11);
                        }
                        zy1 zy1Var8 = this.p2;
                        if (zy1Var8 != null) {
                            float[] fArr49 = new float[i11];
                            fArr49[z11 ? 1 : 0] = 1.0f;
                            ObjectAnimator ofFloat57 = ObjectAnimator.ofFloat(zy1Var8, (Property<zy1, Float>) property3, fArr49);
                            zy1 zy1Var9 = this.p2;
                            float[] fArr50 = new float[i11];
                            fArr50[z11 ? 1 : 0] = 1.0f;
                            ObjectAnimator ofFloat58 = ObjectAnimator.ofFloat(zy1Var9, (Property<zy1, Float>) property4, fArr50);
                            Animator[] animatorArr27 = new Animator[2];
                            animatorArr27[z11 ? 1 : 0] = ofFloat57;
                            animatorArr27[i11] = ofFloat58;
                            animatorSet15.playTogether(animatorArr27);
                        }
                        if (this.f1 != null) {
                            a aVar2 = this.d1;
                            float[] fArr51 = new float[i11];
                            fArr51[z11 ? 1 : 0] = 1.0f;
                            ObjectAnimator ofFloat59 = ObjectAnimator.ofFloat(aVar2, (Property<a, Float>) property2, fArr51);
                            Animator[] animatorArr28 = new Animator[i11];
                            animatorArr28[z11 ? 1 : 0] = ofFloat59;
                            animatorSet15.playTogether(animatorArr28);
                            a aVar3 = this.d1;
                            float[] fArr52 = new float[i11];
                            fArr52[z11 ? 1 : 0] = 1.0f;
                            ObjectAnimator ofFloat60 = ObjectAnimator.ofFloat(aVar3, (Property<a, Float>) property3, fArr52);
                            Animator[] animatorArr29 = new Animator[i11];
                            animatorArr29[z11 ? 1 : 0] = ofFloat60;
                            animatorSet15.playTogether(animatorArr29);
                            a aVar4 = this.d1;
                            float[] fArr53 = new float[i11];
                            fArr53[z11 ? 1 : 0] = 1.0f;
                            ObjectAnimator ofFloat61 = ObjectAnimator.ofFloat(aVar4, (Property<a, Float>) property4, fArr53);
                            Animator[] animatorArr30 = new Animator[i11];
                            animatorArr30[z11 ? 1 : 0] = ofFloat61;
                            animatorSet15.playTogether(animatorArr30);
                            this.f1.j(this.g1 ? p12Var2 : p12Var, i11);
                        }
                        hz1 hz1Var3 = this.B2;
                        if (hz1Var3 != null) {
                            float[] fArr54 = new float[i11];
                            fArr54[0] = this.X6 ? 0.0f : 1.0f;
                            ObjectAnimator ofFloat62 = ObjectAnimator.ofFloat(hz1Var3, (Property<hz1, Float>) property2, fArr54);
                            ValueAnimator o3 = o(0.0f);
                            Animator[] animatorArr31 = new Animator[2];
                            animatorArr31[0] = ofFloat62;
                            animatorArr31[i11] = o3;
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
                            z1();
                            r42 = true;
                            animatorSet18.playTogether(ObjectAnimator.ofFloat(this.h2, this.T4, 0.0f), ObjectAnimator.ofFloat(this.h2, this.R4, (l3() || this.X6) ? 0.0f : 1.0f));
                            animatorSet18.playTogether(z());
                            zy1 zy1Var10 = this.j2;
                            this.n2 = 1.0f;
                            z4 = false;
                            animatorSet18.playTogether(ObjectAnimator.ofFloat(zy1Var10, (Property<zy1, Float>) property2, 1.0f), ObjectAnimator.ofFloat(this.j2, (Property<zy1, Float>) property3, 1.0f), ObjectAnimator.ofFloat(this.j2, (Property<zy1, Float>) property4, 1.0f));
                        } else {
                            z4 = false;
                            r42 = true;
                        }
                        e22 e22Var3 = this.V8;
                        boolean z12 = z4;
                        int i16 = r42;
                        if (e22Var3 != null) {
                            e22Var3.e(z12 ? 1 : 0, z12, i16);
                        }
                        hz1 hz1Var4 = this.B2;
                        if (hz1Var4 != null) {
                            float[] fArr55 = new float[i16];
                            fArr55[z12 ? 1 : 0] = this.X6 ? 0.0f : 1.0f;
                            ObjectAnimator ofFloat63 = ObjectAnimator.ofFloat(hz1Var4, (Property<hz1, Float>) property2, fArr55);
                            ValueAnimator o4 = o(0.0f);
                            Animator[] animatorArr32 = new Animator[2];
                            animatorArr32[z12 ? 1 : 0] = ofFloat63;
                            animatorArr32[i16] = o4;
                            animatorSet18.playTogether(animatorArr32);
                        }
                        j = 150;
                        animatorSet18.setDuration(150L);
                        animatorSet18.setStartDelay(110L);
                        animatorSet18.addListener(new ty1(this, (byte) 12));
                        AnimatorSet animatorSet19 = this.l3;
                        Animator[] animatorArr33 = new Animator[i16];
                        animatorArr33[0] = animatorSet18;
                        animatorSet19.playTogether(animatorArr33);
                    }
                    animatorSet15.setDuration(j);
                    animatorSet15.setStartDelay(this.G1 ? 0L : 700L);
                    animatorSet17.setDuration(this.G1 ? 110L : valueAnimator != null ? 140L : 200L);
                    animatorSet17.setStartDelay((this.G1 || valueAnimator != null) ? 0L : 200L);
                    if (valueAnimator == null || (m12Var = this.c1) == null) {
                        i8 = 1;
                        c3 = 0;
                    } else {
                        m12Var.animate().cancel();
                        this.c1.setPivotX(0.0f);
                        this.c1.setPivotY(r4.getHeight() / 2.0f);
                        AnimatorSet animatorSet20 = new AnimatorSet();
                        i8 = 1;
                        c3 = 0;
                        ObjectAnimator ofFloat64 = ObjectAnimator.ofFloat(this.c1, (Property<m12, Float>) property2, 0.0f);
                        m12 m12Var7 = this.c1;
                        animatorSet20.playTogether(ofFloat64, ObjectAnimator.ofFloat(m12Var7, (Property<m12, Float>) property, m12Var7.getTranslationX() - cm.M(6.0f)), ObjectAnimator.ofFloat(this.c1, (Property<m12, Float>) property3, 0.94f), ObjectAnimator.ofFloat(this.c1, (Property<m12, Float>) property4, 0.94f));
                        animatorSet20.setDuration(140L);
                        animatorSet20.setInterpolator(i83.g);
                        this.l3.playTogether(animatorSet20);
                    }
                    this.K = 0.0f;
                    C2();
                    yz1 yz1Var4 = this.I0;
                    float[] fArr56 = new float[i8];
                    fArr56[c3] = 1.0f;
                    ObjectAnimator ofFloat65 = ObjectAnimator.ofFloat(yz1Var4, (Property<yz1, Float>) property2, fArr56);
                    ofFloat65.setStartDelay(this.G1 ? 110L : this.s == 1.0f ? 300L : 700L);
                    ofFloat65.setDuration(200L);
                    if (valueAnimator != null) {
                        ofFloat65.setStartDelay((long) Math.max(300.0f, this.X5 - 120.0f));
                        ofFloat65.setDuration(320L);
                        ofFloat65.setInterpolator(i83.g);
                        i10 = 1;
                        c4 = 0;
                        this.l3.playTogether(valueAnimator);
                        AnimatorSet r3 = r3();
                        if (r3 != null) {
                            this.l3.playTogether(r3);
                        }
                    } else {
                        i10 = 1;
                        c4 = 0;
                    }
                    AnimatorSet animatorSet21 = this.l3;
                    float[] fArr57 = new float[i10];
                    fArr57[c4] = this.b5;
                    ObjectAnimator duration5 = ObjectAnimator.ofFloat(this, "lockAnimatedTranslation", fArr57).setDuration(200L);
                    Animator[] animatorArr34 = new Animator[4];
                    animatorArr34[c4] = animatorSet15;
                    animatorArr34[i10] = animatorSet17;
                    animatorArr34[2] = ofFloat65;
                    animatorArr34[3] = duration5;
                    animatorSet21.playTogether(animatorArr34);
                    if (i == 5) {
                        this.F2.a();
                        float[] fArr58 = new float[i10];
                        fArr58[c4] = 1.0f;
                        ObjectAnimator duration6 = ObjectAnimator.ofFloat(this, "slideToCancelProgress", fArr58).setDuration(200L);
                        duration6.setInterpolator(i83.j);
                        AnimatorSet animatorSet22 = this.l3;
                        Animator[] animatorArr35 = new Animator[i10];
                        animatorArr35[c4] = duration6;
                        animatorSet22.playTogether(animatorArr35);
                    } else {
                        float[] fArr59 = new float[i10];
                        fArr59[c4] = 1.0f;
                        ObjectAnimator ofFloat66 = ObjectAnimator.ofFloat(this, "exitTransition", fArr59);
                        ofFloat66.setDuration(this.G1 ? 280L : 360L);
                        ofFloat66.setStartDelay(this.G1 ? 0L : 490L);
                        this.l3.playTogether(ofFloat66);
                    }
                    i12 i12Var7 = this.d2;
                    if (i12Var7 != null) {
                        if (this.G1) {
                            i12Var7.setScaleX(0.0f);
                            this.d2.setScaleY(0.0f);
                        } else if (valueAnimator == null) {
                            boolean i33 = i3();
                            i12 i12Var8 = this.d2;
                            if (i33) {
                                i12Var8.c();
                            } else {
                                i12Var8.b();
                            }
                        }
                    }
                } else {
                    ez1 ez1Var6 = this.f1;
                    if (ez1Var6 != null) {
                        ez1Var6.setVisibility(0);
                    }
                    AnimatorSet animatorSet23 = new AnimatorSet();
                    animatorSet23.playTogether(ObjectAnimator.ofFloat(this.U0, this.Q4, 1.0f), ObjectAnimator.ofFloat(this.U0, this.S4, this.E0 ? 0.5f : 1.0f), ObjectAnimator.ofFloat(this.d2, (Property<i12, Float>) property4, 0.0f), ObjectAnimator.ofFloat(this.d2, (Property<i12, Float>) property3, 0.0f), ObjectAnimator.ofFloat(this.d1, (Property<a, Float>) property2, 1.0f));
                    l lVar6 = this.G2;
                    if (lVar6 != null) {
                        animatorSet23.playTogether(ObjectAnimator.ofFloat(lVar6, (Property<l, Float>) property2, 0.0f));
                        this.G2.h();
                    }
                    dr0 dr0Var14 = this.p0;
                    if (dr0Var14 != null) {
                        f2 = 1.0f;
                        animatorSet23.playTogether(ObjectAnimator.ofFloat(dr0Var14, (Property<dr0, Float>) property4, 1.0f), ObjectAnimator.ofFloat(this.p0, (Property<dr0, Float>) property3, 1.0f), ObjectAnimator.ofFloat(this.p0, (Property<dr0, Float>) property2, 1.0f));
                    } else {
                        f2 = 1.0f;
                    }
                    ez1 ez1Var7 = this.f1;
                    if (ez1Var7 != null) {
                        ez1Var7.setScaleX(f2);
                        this.f1.setScaleY(f2);
                        animatorSet23.playTogether(ObjectAnimator.ofFloat(this.d1, (Property<a, Float>) property2, f2));
                        this.f1.j(this.g1 ? p12Var2 : p12Var, true);
                    }
                    if (this.h2 != null) {
                        ViewPropertyAnimator viewPropertyAnimator5 = this.i2;
                        if (viewPropertyAnimator5 != null) {
                            viewPropertyAnimator5.cancel();
                            this.i2 = null;
                        }
                        z1();
                        i12 = 1;
                        r143 = 0;
                        animatorSet23.playTogether(ObjectAnimator.ofFloat(this.h2, this.R4, (l3() || this.X6) ? 0.0f : 1.0f), ObjectAnimator.ofFloat(this.h2, this.T4, 0.0f));
                        animatorSet23.playTogether(z());
                        zy1 zy1Var11 = this.j2;
                        this.n2 = 1.0f;
                        animatorSet23.playTogether(ObjectAnimator.ofFloat(zy1Var11, (Property<zy1, Float>) property2, 1.0f), ObjectAnimator.ofFloat(this.j2, (Property<zy1, Float>) property3, 1.0f), ObjectAnimator.ofFloat(this.j2, (Property<zy1, Float>) property4, 1.0f));
                    } else {
                        r143 = 0;
                        i12 = 1;
                    }
                    ?? r32 = this.V8;
                    if (r32 != 0) {
                        r32.e(r143, r143, i12);
                    }
                    hz1 hz1Var5 = this.B2;
                    if (hz1Var5 != null) {
                        float[] fArr60 = new float[i12];
                        fArr60[r143] = this.X6 ? 0.0f : 1.0f;
                        ObjectAnimator ofFloat67 = ObjectAnimator.ofFloat(hz1Var5, (Property<hz1, Float>) property2, fArr60);
                        ValueAnimator o5 = o(0.0f);
                        Animator[] animatorArr36 = new Animator[2];
                        animatorArr36[r143] = ofFloat67;
                        animatorArr36[i12] = o5;
                        animatorSet23.playTogether(animatorArr36);
                    }
                    animatorSet23.setDuration(150L);
                    animatorSet23.setStartDelay(200L);
                    AnimatorSet animatorSet24 = new AnimatorSet();
                    m12 m12Var8 = this.c1;
                    float[] fArr61 = new float[i12];
                    fArr61[r143] = 0.0f;
                    ObjectAnimator ofFloat68 = ObjectAnimator.ofFloat(m12Var8, (Property<m12, Float>) property2, fArr61);
                    m12 m12Var9 = this.c1;
                    float[] fArr62 = new float[i12];
                    fArr62[r143] = cm.M(40.0f);
                    ObjectAnimator ofFloat69 = ObjectAnimator.ofFloat(m12Var9, (Property<m12, Float>) property, fArr62);
                    SlideTextView slideTextView10 = this.c2;
                    float[] fArr63 = new float[i12];
                    fArr63[r143] = 0.0f;
                    ObjectAnimator ofFloat70 = ObjectAnimator.ofFloat(slideTextView10, (Property<SlideTextView, Float>) property2, fArr63);
                    SlideTextView slideTextView11 = this.c2;
                    float[] fArr64 = new float[i12];
                    fArr64[r143] = cm.M(40.0f);
                    ObjectAnimator ofFloat71 = ObjectAnimator.ofFloat(slideTextView11, (Property<SlideTextView, Float>) property, fArr64);
                    Animator[] animatorArr37 = new Animator[4];
                    animatorArr37[r143] = ofFloat68;
                    animatorArr37[i12] = ofFloat69;
                    animatorArr37[2] = ofFloat70;
                    animatorArr37[3] = ofFloat71;
                    animatorSet24.playTogether(animatorArr37);
                    animatorSet24.setDuration(150L);
                    float[] fArr65 = new float[i12];
                    fArr65[r143] = 1.0f;
                    ObjectAnimator ofFloat72 = ObjectAnimator.ofFloat(this, "exitTransition", fArr65);
                    ofFloat72.setDuration(this.k0 ? 220L : 360L);
                    this.K = 0.0f;
                    C2();
                    yz1 yz1Var5 = this.I0;
                    float[] fArr66 = new float[i12];
                    fArr66[r143] = 1.0f;
                    ObjectAnimator ofFloat73 = ObjectAnimator.ofFloat(yz1Var5, (Property<yz1, Float>) property2, fArr66);
                    ofFloat73.setStartDelay(this.s == 1.0f ? 150L : 450L);
                    ofFloat73.setDuration(200L);
                    this.l3.playTogether(animatorSet23, animatorSet24, ofFloat73, ofFloat72);
                }
            }
            this.l3.addListener(new j(this, i));
            this.l3.start();
            m12 m12Var10 = this.c1;
            if (m12Var10 != null) {
                m12Var10.c();
            }
        }
        this.R3.a();
        I2(true);
        this.m7 = i;
        s0();
        if (this.o1) {
            A2(this.l7);
        }
    }

    public final void F() {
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
        a1();
        if (this.h2 != null) {
            this.y = 0.0f;
            t2();
        }
        SlideTextView slideTextView = this.c2;
        if (slideTextView != null) {
            slideTextView.setCancelToProgress(0.0f);
        }
        this.R3.a();
        I2(true);
    }

    public final s8d F0() {
        s8d s8dVar = this.u1;
        if (s8dVar != null) {
            return s8dVar;
        }
        s8d s8dVar2 = new s8d(getContext(), new c(this));
        this.u1 = s8dVar2;
        return s8dVar2;
    }

    public final void F1(SpannableStringBuilder spannableStringBuilder, boolean z, int i, int i2) {
        if (this.I0 == null) {
            return;
        }
        SpannableStringBuilder spannableStringBuilder2 = new SpannableStringBuilder(spannableStringBuilder);
        m14.m(spannableStringBuilder2, this.I0.getPaint().getFontMetricsInt(), false, null, 0);
        cn[] cnVarArr = (cn[]) spannableStringBuilder2.getSpans(0, spannableStringBuilder2.length(), cn.class);
        if (cnVarArr != null) {
            for (cn cnVar : cnVarArr) {
                cnVar.applyFontMetrics(this.I0.getPaint().getFontMetricsInt(), rm.f());
            }
        }
        rh9.c(spannableStringBuilder2);
        U();
        setFieldText(spannableStringBuilder2);
        H1(z, i, i2, 0L, true);
    }

    public final void F2() {
        int L0 = L0(j6c.Uf);
        int L02 = L0(j6c.De);
        int L03 = L0(j6c.Pf);
        ei9 ei9Var = this.k1;
        if (ei9Var != null) {
            ei9Var.h(L0, "Cup Red");
            this.k1.h(L0, "Box Red");
            this.k1.h(L03, "Cup Grey");
            this.k1.h(L03, "Box Grey");
            this.k1.h(L03, "Box_Grey 2");
            this.k1.h(L03, "Line 1");
            this.k1.h(L03, "Line 2");
            this.k1.h(L03, "Line 3");
            this.k1.h(L02, "Line 1 Dup");
            this.k1.h(L02, "Line 2 Dup");
            this.k1.h(L02, "Line 3 Dup");
        }
    }

    public final void G() {
        if (this.W2 && this.g1) {
            this.R3.w1(5, 0, this.S ? Integer.MAX_VALUE : 0, this.y8, 0L, true);
            this.y8 = 0L;
            this.N0.setEffect(0L);
        } else {
            this.R3.s0(0);
            MediaController.x().A0(0, 0, false, false);
        }
        this.x3 = false;
        E2(2, true);
    }

    /* JADX WARN: Code restructure failed: missing block: B:35:0x006e, code lost:
    
        if (r7 == false) goto L37;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public boolean G1() {
        pc b;
        ns3 ns3Var = this.m1;
        byte b2 = 0;
        if (ns3Var != null && ns3Var.r == 4) {
            return false;
        }
        boolean z = this.E6;
        zw1 zw1Var = this.H3;
        if (!z) {
            if (this.D6) {
                return true;
            }
            if (this.I0 != null && this.R2 == null && !this.v2 && !d() && ((zw1Var == null || !zw1Var.B()) && (b = qc.b(this.U, m())) != null)) {
                Editable text = this.I0.getText();
                String obj = text == null ? "" : text.toString();
                if (!TextUtils.isEmpty(obj.trim()) && !obj.trim().startsWith("/")) {
                    String str = this.R6;
                    if (str != null) {
                        boolean equals = str.equals(obj);
                        this.R6 = null;
                    }
                    r2();
                    this.D6 = true;
                    oc ocVar = this.A6;
                    if (ocVar != null) {
                        if (!ocVar.d) {
                            ocVar.d = true;
                            ocVar.d();
                        }
                        this.A6.e(true);
                    }
                    SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder(text);
                    int i = this.U;
                    ai2 ai2Var = new ai2((Object) this, (Object) obj, (byte) 7);
                    TLRPC.TL_textWithEntities tL_textWithEntities = new TLRPC.TL_textWithEntities();
                    CharSequence[] charSequenceArr = {spannableStringBuilder};
                    tL_textWithEntities.entities = l47.d0(i).Y(charSequenceArr, true, true);
                    CharSequence charSequence = charSequenceArr[0];
                    tL_textWithEntities.text = charSequence != null ? charSequence.toString() : "";
                    TLRPC.TL_messages_composeMessageWithAI tL_messages_composeMessageWithAI = new TLRPC.TL_messages_composeMessageWithAI();
                    tL_messages_composeMessageWithAI.text = tL_textWithEntities;
                    tL_messages_composeMessageWithAI.proofread = b.a;
                    tL_messages_composeMessageWithAI.emojify = b.b;
                    tL_messages_composeMessageWithAI.translate_to_lang = b.c;
                    TL_aicompose.InputAiComposeTone inputAiComposeTone = b.d;
                    if (!(inputAiComposeTone instanceof TL_aicompose.inputAiComposeToneSingleUse)) {
                        inputAiComposeTone = qc.d(inputAiComposeTone);
                    }
                    tL_messages_composeMessageWithAI.tone = inputAiComposeTone;
                    this.C6 = ConnectionsManager.getInstance(i).sendRequestTyped(tL_messages_composeMessageWithAI, new tc(b2), new c(ai2Var, (byte) 8));
                    return true;
                }
            }
        }
        boolean z2 = this.v2;
        f6c f6cVar = this.N4;
        if (z2 && !ztc.h(this.U).p()) {
            tw9.y0(f6cVar, getContext(), new iy1(this, (byte) 16), new iy1(this, (byte) 17));
            return true;
        }
        if (!d()) {
            return H1(true, 0, 0, 0L, true);
        }
        ek.I(this.G3, zw1Var.a(), new kz1(this, (byte) 3), f6cVar);
        return true;
    }

    public final void G2() {
        uz9 uz9Var = this.u2;
        if (uz9Var != null) {
            boolean z = this.v2;
            boolean z2 = this.w2 != null && this.R2 == null;
            this.v2 = z2;
            gz1 gz1Var = this.N0;
            ImageView imageView = this.V0;
            xy1 xy1Var = this.U0;
            if (z2) {
                uz9Var.setResourcesProvider(this.N4);
                this.u2.set(this.w2);
                this.u2.setVisibility(0);
                yz1 yz1Var = this.I0;
                if (yz1Var != null) {
                    yz1Var.setVisibility(8);
                }
                xy1Var.setVisibility(8);
                imageView.setVisibility(0);
                gz1Var.setLocked(!ztc.h(this.U).p());
            } else {
                uz9Var.setVisibility(8);
                yz1 yz1Var2 = this.I0;
                if (yz1Var2 != null) {
                    yz1Var2.setVisibility(0);
                }
                xy1Var.setVisibility(0);
                imageView.setVisibility(8);
                gz1Var.setLocked(false);
            }
            x2();
            if (z != this.v2) {
                P(true);
            }
        }
    }

    public final void H() {
        zy1 zy1Var;
        zw1 zw1Var;
        if (this.P != null || (zy1Var = this.C2) == null || zy1Var.getRight() == 0 || (zw1Var = this.H3) == null || !kl0.d(zw1Var.w8)) {
            return;
        }
        if (ep7.s1(this.U).d4.getBoolean(Calendar.getInstance().get(1) + "bdayhint_" + zw1Var.a(), true)) {
            ep7.s1(this.U).d4.edit().putBoolean(Calendar.getInstance().get(1) + "bdayhint_" + zw1Var.a(), false).apply();
            pr5 pr5Var = new pr5(getContext(), 3);
            this.P = pr5Var;
            pr5Var.s(13.0f);
            setHintGlass(this.P);
            this.P.r(true);
            J1();
            this.P.setPadding(cm.M(12.0f), 0, cm.M(12.0f), 0);
            this.P.q(1.0f, -((getWidth() - cm.M(12.0f)) - ((this.C2.getMeasuredWidth() / 2.0f) + (this.C2.getX() + (this.h2.getX() + this.q2.getX())))));
            addView(this.P, zdf.d(-1, 200.0f, 48, 0.0f, -192.0f, 0.0f, 0.0f));
            pr5 pr5Var2 = this.P;
            pr5Var2.u0 = new iy1(this, (byte) 25);
            pr5Var2.d = 8000L;
            pr5Var2.x();
        }
    }

    public final dd2 H0() {
        for (ViewParent parent = getParent(); parent != null; parent = parent.getParent()) {
            if (parent instanceof dd2) {
                return (dd2) parent;
            }
        }
        return null;
    }

    /*  JADX ERROR: JadxRuntimeException in pass: IfRegionVisitor
        jadx.core.utils.exceptions.JadxRuntimeException: Can't remove SSA var: r11v18 org.telegram.ui.Components.ChatActivityEnterView, still in use, count: 2, list:
          (r11v18 org.telegram.ui.Components.ChatActivityEnterView) from 0x00ee: INVOKE 
          (r11v18 org.telegram.ui.Components.ChatActivityEnterView)
          (wrap:vx1:0x00ea: CONSTRUCTOR 
          (r39v0 'this' org.telegram.ui.Components.ChatActivityEnterView A[IMMUTABLE_TYPE, THIS])
          (r40v0 boolean)
          (r41v0 int)
          (r42v0 int)
          (r43v0 long)
         A[MD:(org.telegram.ui.Components.ChatActivityEnterView, boolean, int, int, long):void (m), WRAPPED] (LINE:235) call: vx1.<init>(org.telegram.ui.Components.ChatActivityEnterView, boolean, int, int, long):void type: CONSTRUCTOR)
         VIRTUAL call: org.telegram.ui.Components.ChatActivityEnterView.i2(java.lang.Runnable):boolean A[MD:(java.lang.Runnable):boolean (m), WRAPPED] (LINE:239)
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
    /* JADX WARN: Type inference failed for: r3v10, types: [org.telegram.tgnet.TLRPC$WebPage, ug7] */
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
    public boolean H1(final boolean r40, final int r41, final int r42, long r43, boolean r45) {
        /*
            Method dump skipped, instructions count: 1849
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: org.telegram.ui.Components.ChatActivityEnterView.H1(boolean, int, int, long, boolean):boolean");
    }

    public final void H2(boolean z) {
        boolean z2;
        TLRPC.TL_chatAdminRights tL_chatAdminRights;
        boolean y = gl3.y(this.I3);
        ImageView imageView = this.A2;
        if (y) {
            TLRPC.Chat M0 = ep7.s1(this.V.a).M0(Long.valueOf(-this.I3));
            this.Y2 = ep7.s1(this.U).c4.getBoolean("silent_" + this.I3, false);
            z2 = dg2.T(M0) && (M0.creator || ((tL_chatAdminRights = M0.admin_rights) != null && tL_chatAdminRights.post_messages)) && !M0.megagroup;
            this.Z2 = z2;
            if (imageView != null) {
                a83 a83Var = this.i0;
                if (a83Var == null) {
                    a83Var = new a83(getContext(), R.drawable.input_notify_on, j6c.Fl);
                    this.i0 = a83Var;
                }
                a83Var.a(this.Y2, false);
                imageView.setImageDrawable(this.i0);
            } else {
                z2 = false;
            }
            y6c y6cVar = this.h2;
            if (y6cVar != null) {
                A2(y6cVar.getVisibility() == 0 ? 1 : 0);
            }
        } else {
            z2 = false;
        }
        boolean z3 = (this.R3 == null || d() || !this.R3.N()) ? false : true;
        boolean z4 = (!z3 || this.D2 || this.x3) ? false : true;
        if (z4) {
            h0();
        }
        hz1 hz1Var = this.B2;
        if (hz1Var != null) {
            if ((hz1Var.getTag() != null && z4) || (this.B2.getTag() == null && !z4)) {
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
            hz1 hz1Var2 = this.B2;
            if (hz1Var2 != null) {
                if (z4) {
                    hz1Var2.setVisibility(0);
                }
                this.B2.setPivotX(cm.M(24.0f));
                AnimatorSet animatorSet2 = new AnimatorSet();
                this.E2 = animatorSet2;
                animatorSet2.playTogether(ObjectAnimator.ofFloat(this.B2, (Property<hz1, Float>) View.ALPHA, z4 ? 1.0f : 0.0f), ObjectAnimator.ofFloat(this.B2, (Property<hz1, Float>) View.SCALE_X, z4 ? 1.0f : 0.1f), ObjectAnimator.ofFloat(this.B2, (Property<hz1, Float>) View.SCALE_Y, z4 ? 1.0f : 0.1f));
                this.E2.setDuration(180L);
                this.E2.addListener(new sy1(this, z4, (byte) 4));
                this.E2.start();
                return;
            }
            return;
        }
        hz1 hz1Var3 = this.B2;
        if (hz1Var3 == null) {
            if (imageView != null) {
                imageView.setVisibility(z2 ? 0 : 8);
                return;
            }
            return;
        }
        hz1Var3.setVisibility(z4 ? 0 : 8);
        this.B2.setAlpha(z4 ? 1.0f : 0.0f);
        this.B2.setScaleX(z4 ? 1.0f : 0.1f);
        this.B2.setScaleY(z4 ? 1.0f : 0.1f);
        if (imageView != null) {
            imageView.setVisibility((!z2 || this.B2.getVisibility() == 0) ? 8 : 0);
        }
        this.B2.setTranslationX(0.0f);
    }

    public final void I() {
        yz1 yz1Var = this.I0;
        boolean z = ((yz1Var != null && !TextUtils.isEmpty(yz1Var.getText())) || this.r3 || this.c4 || W0()) ? false : true;
        if (z) {
            X();
        }
        dr0 dr0Var = this.p0;
        if (dr0Var != null) {
            boolean z2 = dr0Var.f;
            if (z2 != z) {
                dr0Var.f = z;
                dr0Var.requestLayout();
                dr0Var.invalidate();
            }
            if (z2 != this.p0.f) {
                xy1 xy1Var = this.U0;
                Float valueOf = Float.valueOf(xy1Var.getX());
                HashMap hashMap = this.F0;
                hashMap.put(xy1Var, valueOf);
                yz1 yz1Var2 = this.I0;
                if (yz1Var2 != null) {
                    hashMap.put(yz1Var2, Float.valueOf(yz1Var2.getX()));
                }
            }
        }
    }

    public final long I0() {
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

    public final void I1(boolean z, boolean z2, boolean z3) {
        if ((this.B3 != z || this.C3 != z2) && this.Y0 != null) {
            if (this.a1 && !z3) {
                this.y4 = true;
                P0(false);
            } else if (z3) {
                r1();
            }
        }
        this.A3 = true;
        this.B3 = z;
        this.C3 = z2;
        s02 s02Var = this.Y0;
        if (s02Var != null) {
            s02Var.G(true, z, z2, true);
        }
        Q1(false, !this.b3);
    }

    public void I2(boolean z) {
        J2(false, z);
    }

    public final void J() {
        zw1 zw1Var = this.H3;
        if (zw1Var == null) {
            return;
        }
        D2(zw1Var.e, zw1Var.w8);
    }

    public final boolean J0(int[] iArr) {
        int[] iArr2 = this.n7;
        a aVar = this.d1;
        if (aVar != null && aVar.getWidth() > 0 && (aVar.getParent() instanceof View)) {
            ((View) aVar.getParent()).getLocationInWindow(iArr2);
            iArr[0] = ((aVar.getWidth() / 2) + (aVar.getLeft() + iArr2[0])) - cm.M(12.0f);
            iArr[1] = ((aVar.getHeight() / 2) + (aVar.getTop() + iArr2[1])) - cm.M(97.0f);
            return true;
        }
        RecordCircle recordCircle = this.F2;
        if (recordCircle == null || recordCircle.getMeasuredWidth() == 0) {
            return false;
        }
        this.F2.getLocationInWindow(iArr2);
        iArr[0] = ((this.F2.getMeasuredWidth() + iArr2[0]) - cm.N(26.0f)) - cm.M(12.0f);
        iArr[1] = (cm.M(170.0f) + iArr2[1]) - cm.M(97.0f);
        return true;
    }

    public final void J1() {
        pr5 pr5Var = this.P;
        if (pr5Var == null) {
            return;
        }
        pr5Var.v(m14.p(cm.V2(on6.a0(null, null, 2131743284, muc.k(this.H3.j(), true))), this.P.getTextPaint().getFontMetricsInt(), 20, new ox1(this, (byte) 12)));
        pr5 pr5Var2 = this.P;
        pr5Var2.h = pr5.a(pr5Var2.getText(), this.P.getTextPaint());
    }

    public final void J2(boolean z, boolean z2) {
        TLRPC.Chat chat;
        TLRPC.Peer peer;
        float f;
        float f2;
        float f3;
        yz1 yz1Var;
        zoa zoaVar;
        zoa zoaVar2;
        AnimatorSet animatorSet;
        vy1 vy1Var;
        if (this.R3 != null) {
            c0();
            if (this.f9) {
                peer = this.R3.f();
                chat = null;
            } else {
                TLRPC.Chat M0 = ep7.s1(this.U).M0(Long.valueOf(-this.I3));
                TLRPC.ChatFull N0 = ep7.s1(this.U).N0(-this.I3);
                TLRPC.Peer peer2 = N0 != null ? N0.default_send_as : null;
                chat = M0;
                peer = peer2;
            }
            if (peer == null && this.R3.q() != null && !this.R3.q().peers.isEmpty()) {
                peer = this.R3.q().peers.get(0).peer;
            }
            zw1 zw1Var = this.H3;
            boolean z3 = (z || peer == null || (this.R3.q() != null && this.R3.q().peers.size() <= 1) || V0() || Z0() || (((animatorSet = this.l3) != null && animatorSet.isRunning() && !this.b6) || (((vy1Var = this.i1) != null && vy1Var.getVisibility() == 0) || ((!this.f9 && ((dg2.V(chat) && !dg2.k(chat)) || dg2.p0(chat))) || (zw1Var != null && zw1Var.j4 == 9))))) ? false : true;
            if (z3) {
                i0();
            }
            if (peer != null) {
                long j = peer.channel_id;
                int i = this.U;
                if (j != 0) {
                    TLRPC.Chat M02 = ep7.s1(i).M0(Long.valueOf(peer.channel_id));
                    if (M02 != null && (zoaVar2 = this.t0) != null) {
                        zoaVar2.setAvatar(M02);
                        this.t0.setContentDescription(on6.a0(null, null, 2131754771, M02.title));
                    }
                } else {
                    TLRPC.User X1 = ep7.s1(i).X1(Long.valueOf(peer.user_id));
                    if (X1 != null && (zoaVar = this.t0) != null) {
                        zoaVar.setAvatar(X1);
                        this.t0.setContentDescription(on6.a0(null, null, 2131754771, gz2.m(0, X1.first_name, X1.last_name)));
                    }
                }
            }
            zoa zoaVar3 = this.t0;
            boolean z4 = zoaVar3 != null && zoaVar3.getVisibility() == 0;
            int M = cm.M(2.0f);
            float f4 = 1.0f;
            if (z3) {
                f = 0.0f;
            } else {
                f = 1.0f;
                f4 = 0.0f;
            }
            zoa zoaVar4 = this.t0;
            if (zoaVar4 != null) {
                ViewGroup.MarginLayoutParams marginLayoutParams = (ViewGroup.MarginLayoutParams) zoaVar4.getLayoutParams();
                zoa zoaVar5 = this.t0;
                if (z3) {
                    f3 = ((-zoaVar5.getLayoutParams().width) - marginLayoutParams.leftMargin) - M;
                    f2 = 0.0f;
                } else {
                    f2 = ((-zoaVar5.getLayoutParams().width) - marginLayoutParams.leftMargin) - M;
                    f3 = 0.0f;
                }
            } else {
                f2 = 0.0f;
                f3 = 0.0f;
            }
            if (z4 != z3) {
                zoa zoaVar6 = this.t0;
                ValueAnimator valueAnimator = zoaVar6 == null ? null : (ValueAnimator) zoaVar6.getTag();
                if (valueAnimator != null) {
                    valueAnimator.cancel();
                    this.t0.setTag(null);
                }
                xy1 xy1Var = this.U0;
                if (!z3 && this.t0 != null && k0() && this.x3 && (yz1Var = this.I0) != null && z2) {
                    float translationX = this.I0.getTranslationX() + yz1Var.getLeft();
                    float translationX2 = xy1Var.getTranslationX() + xy1Var.getLeft();
                    this.t0.setVisibility(8);
                    this.t0.setTranslationX(0.0f);
                    this.t0.setAlpha(0.0f);
                    yz1 yz1Var2 = this.I0;
                    yz1Var2.getViewTreeObserver().addOnPreDrawListener(new n02(this, yz1Var2, translationX, translationX2));
                    return;
                }
                if ((this.f9 || (zw1Var != null && zw1Var.g7() == 0 && zw1Var.j6)) && z2) {
                    ValueAnimator duration = ValueAnimator.ofFloat(0.0f, 1.0f).setDuration(150L);
                    zoa zoaVar7 = this.t0;
                    if (zoaVar7 != null) {
                        zoaVar7.setTranslationX(f3);
                    }
                    this.K = f3;
                    C2();
                    float f5 = f2;
                    float f6 = f4;
                    float f7 = f3;
                    duration.addUpdateListener(new rx1(this, f7, f5, f, f6, (byte) 1));
                    duration.addListener(new o02(this, z3, f, f7, f6, f5));
                    duration.start();
                    zoa zoaVar8 = this.t0;
                    if (zoaVar8 != null) {
                        zoaVar8.setTag(duration);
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
                zoa zoaVar9 = this.t0;
                if (zoaVar9 != null) {
                    zoaVar9.setVisibility(z5 ? 0 : 8);
                    this.t0.setTranslationX(f9);
                }
                float f10 = z5 ? f9 : 0.0f;
                xy1Var.setTranslationX(f10);
                this.K = f10;
                C2();
                zoa zoaVar10 = this.t0;
                if (zoaVar10 != null) {
                    zoaVar10.setAlpha(f8);
                    this.t0.setTag(null);
                }
            }
        }
    }

    public final void K() {
        f6c f6cVar;
        BlendMode blendMode;
        int i = Build.VERSION.SDK_INT;
        zy1 zy1Var = this.j2;
        xy1 xy1Var = this.U0;
        boolean z = false;
        if (i < 29 || ((f6cVar = this.N4) == null ? !j6c.I.o() : !f6cVar.a())) {
            if (this.B8) {
                this.B8 = false;
                V1(xy1Var, false, null);
                V1(zy1Var, false, null);
                V1(this.I0, false, null);
                return;
            }
            return;
        }
        if (this.z8 == null) {
            this.z8 = new Paint();
        }
        Paint paint = this.A8;
        if (paint == null) {
            paint = new Paint();
            this.A8 = paint;
        }
        Paint[] paintArr = {this.z8, paint};
        for (int i2 = 0; i2 < 2; i2++) {
            Paint paint2 = paintArr[i2];
            blendMode = BlendMode.PLUS;
            paint2.setBlendMode(blendMode);
            paint2.setColorFilter(new PorterDuffColorFilter(-1, PorterDuff.Mode.SRC_IN));
        }
        this.z8.setAlpha(v18.I2);
        this.z8.setColorFilter(new PorterDuffColorFilter(lq2.f(0.2f, -1, L0(j6c.Je) | (-16777216)), PorterDuff.Mode.SRC_IN));
        this.A8.setAlpha(v18.T1);
        this.B8 = true;
        V1(xy1Var, true, this.z8);
        V1(zy1Var, true, this.z8);
        yz1 yz1Var = this.I0;
        if (yz1Var != null && yz1Var.length() == 0) {
            z = true;
        }
        V1(yz1Var, z, this.A8);
    }

    public final boolean K0(float[] fArr) {
        gz1 gz1Var = this.N0;
        if (gz1Var != null && gz1Var.s0) {
            int[] iArr = new int[2];
            gz1Var.getLocationInWindow(iArr);
            iArr[0] = iArr[0] - Math.round(gz1Var.getTranslationX());
            iArr[1] = iArr[1] - Math.round(gz1Var.getTranslationY());
            View rootView = gz1Var.getRootView();
            if (rootView == null || rootView.getWidth() <= 0 || ((iArr[0] + gz1Var.n0) - gz1Var.p0 <= rootView.getWidth() && iArr[0] + gz1Var.n0 + gz1Var.p0 >= 0.0f)) {
                fArr[0] = iArr[0] + gz1Var.n0;
                fArr[1] = iArr[1] + gz1Var.o0;
                fArr[2] = gz1Var.p0;
                fArr[3] = r4 + gz1Var.q0;
                fArr[4] = r0 + gz1Var.r0;
                return true;
            }
        }
        return false;
    }

    public final void K1(cu6 cu6Var, boolean z) {
        this.M8 = cu6Var;
        if (cu6Var.m() == 1 && ((TL_bots.BotInfo) cu6Var.n(0)).user_id == this.I3) {
            TL_bots.BotInfo botInfo = (TL_bots.BotInfo) cu6Var.n(0);
            TL_bots.BotMenuButton botMenuButton = botInfo.menu_button;
            if (botMenuButton instanceof TL_bots.TL_botMenuButton) {
                TL_bots.TL_botMenuButton tL_botMenuButton = (TL_bots.TL_botMenuButton) botMenuButton;
                this.m0 = tL_botMenuButton.text;
                this.n0 = tL_botMenuButton.url;
                this.g9 = 3;
            } else if (botInfo.commands.isEmpty()) {
                this.g9 = 1;
            } else {
                this.g9 = 2;
            }
        } else {
            this.g9 = 1;
        }
        cr0 cr0Var = this.r0;
        if (cr0Var != null) {
            cr0Var.E(cu6Var);
        }
        u2(z);
        M(z);
    }

    public final void K2() {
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
            A2(this.l7);
        }
        if (this.f9) {
            Y();
            boolean w = w();
            int i = this.U;
            if (w) {
                int[] iArr = ep7.s1(i).Z3;
                b = (iArr == null || iArr.length <= 2) ? 400 : iArr[2];
            } else {
                b = ir5.b(i, (int) starsPrice, 1);
            }
            if (this.g0 != b) {
                this.g0 = b;
                if (b > 0) {
                    int i2 = b - this.h0;
                    if (i2 <= (this.f9 ? 5 : 100)) {
                        if (i2 < -9999) {
                            i2 = -9999;
                        }
                        Y();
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
                        this.f0.setTextColor(L0(i2 < 0 ? j6c.j7 : j6c.s6));
                        return;
                    }
                }
                NumberTextView numberTextView2 = this.f0;
                if (numberTextView2 != null) {
                    numberTextView2.animate().alpha(0.0f).scaleX(0.5f).scaleY(0.5f).setDuration(100L).setListener(new ty1(this, (byte) 3));
                }
            }
        }
    }

    @Override // df4
    public final void L(int i, float f, float f2, ef4 ef4Var) {
        vy1 vy1Var;
        float f3 = 0.0f;
        if (i == 0) {
            b9d b9dVar = this.V1;
            if (b9dVar != null) {
                b9dVar.setVisibleHeight(f);
            }
            if (this.G2 != null) {
                if (this.M1 && this.d6 && (vy1Var = this.i1) != null && vy1Var.getVisibility() == 0) {
                    f3 = -Math.max(0.0f, f - cm.M(44.0f));
                }
                this.f6 = f3;
                this.G2.setTranslationY(f3 + this.g6 + this.c9);
            }
            S();
            T();
        } else if (i == 1) {
            S();
            T();
        } else {
            if (i == 2) {
                jla jlaVar = this.M0;
                jlaVar.setAlpha(f);
                jlaVar.setScaleX(cm.U1(0.5f, 1.0f, f));
                jlaVar.setScaleY(cm.U1(0.5f, 1.0f, f));
                jlaVar.setVisibility(f <= 0.0f ? 4 : 0);
            } else if (i == 3) {
                float U1 = cm.U1(1.0f, 0.79f, f);
                vy1 vy1Var2 = this.s2;
                vy1Var2.setScaleX(U1);
                vy1Var2.setScaleY(cm.U1(1.0f, 0.79f, f));
                float U12 = cm.U1(0.79f, 1.0f, f);
                ImageView imageView = this.t2;
                imageView.setScaleX(U12);
                imageView.setScaleY(cm.U1(0.79f, 1.0f, f));
                imageView.setVisibility(f <= 0.0f ? 8 : 0);
                imageView.setAlpha(f);
                gz1 gz1Var = this.N0;
                if (gz1Var != null) {
                    gz1Var.setSameWidthFactor(f);
                }
            }
        }
        invalidate();
    }

    public final int L0(int i) {
        if (i == j6c.Of) {
            i = j6c.Je;
        }
        f6c f6cVar = this.N4;
        return f6cVar != null ? f6cVar.i(i) : j6c.v0(null, i, false);
    }

    public final void L1(int i, boolean z, boolean z2) {
        this.g3 = i;
        if (this.h3 == z) {
            return;
        }
        this.h3 = z;
        u2(z2);
    }

    /* JADX WARN: Code restructure failed: missing block: B:12:0x0056, code lost:
    
        if (((java.lang.Integer) noa.B(r9.U).f.g(r9.I3, 0)).intValue() > 0) goto L15;
     */
    /* JADX WARN: Removed duplicated region for block: B:23:0x00a4 A[ADDED_TO_REGION] */
    /* JADX WARN: Removed duplicated region for block: B:30:0x00de  */
    /* JADX WARN: Removed duplicated region for block: B:33:? A[RETURN, SYNTHETIC] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void L2() {
        int i;
        byte b = 0;
        int currentTime = ConnectionsManager.getInstance(this.U).getCurrentTime();
        cm.r(this.L0);
        this.L0 = null;
        TLRPC.ChatFull chatFull = this.V2;
        if (chatFull != null && chatFull.slowmode_seconds != 0 && chatFull.slowmode_next_send_date <= currentTime) {
            boolean z = ((Integer) noa.B(this.U).h.g(this.I3, 0)).intValue() > 0;
            if (!z) {
            }
            if (!dg2.N(ep7.s1(this.V.a).M0(Long.valueOf(this.V2.id))) && !dg2.i0(this.V2)) {
                i = this.V2.slowmode_seconds;
                this.K0 = z ? ConnectionsManager.DEFAULT_DATACENTER_ID : 2147483646;
                if (this.K0 != 0 || i <= 0) {
                    this.K0 = 0;
                } else {
                    String i0 = cm.i0(Math.max(1, i), false);
                    k12 k12Var = this.J0;
                    ((t3b) k12Var.c).l(i0, false);
                    k12Var.invalidate();
                    c12 c12Var = this.R3;
                    if (c12Var != null) {
                        c12Var.N0(k12Var, ((t3b) k12Var.c).getText(), false);
                    }
                    iy1 iy1Var = new iy1(this, b);
                    this.L0 = iy1Var;
                    cm.g3(iy1Var, 100L);
                }
                if (d()) {
                    P(true);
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
                ep7.s1(this.V.a).e3(0, this.V2.id, true);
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

    public final void M(boolean z) {
        ug7 ug7Var;
        boolean z2 = this.I3 < 0 && this.O4 && this.R2 == null && (ja4.g(this.U).e(getEditText() != null ? getEditText().toString() : null, this.M8) > 0 || ((ug7Var = this.L3) != null && ug7.h3(ug7Var.k)));
        fo0 fo0Var = this.Z8;
        boolean z3 = fo0Var.f != z2;
        fo0Var.a(z2, z);
        gz1 gz1Var = this.N0;
        if (gz1Var != null) {
            gz1Var.y = z2;
            gz1Var.invalidate();
        }
        if (z3) {
            P(z);
        }
    }

    public final boolean M0() {
        return this.g9 == 3;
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
    public final void M1(ug7 ug7Var, boolean z, boolean z2) {
        TLRPC.TL_replyKeyboardMarkup tL_replyKeyboardMarkup;
        yz1 yz1Var;
        ug7 ug7Var2 = this.L3;
        if (ug7Var2 != null && ug7Var2 == this.e3 && ug7Var2 != ug7Var) {
            this.O3 = ug7Var;
            return;
        }
        ug7 ug7Var3 = this.e3;
        if (ug7Var3 != null) {
            if (ug7Var3 == ug7Var) {
                return;
            }
        } else if (ug7Var == null) {
            return;
        }
        if (this.z2 == null) {
            p02 p02Var = new p02(this, this.G3, this.N4);
            this.z2 = p02Var;
            p02Var.setVisibility(8);
            this.b1 = false;
            this.z2.setDelegate(new hy1(this));
            this.f2.addView(this.z2);
        }
        this.e3 = ug7Var;
        if (ug7Var != null) {
            TLRPC.ReplyMarkup replyMarkup = ug7Var.k.reply_markup;
            if (replyMarkup instanceof TLRPC.TL_replyKeyboardMarkup) {
                tL_replyKeyboardMarkup = (TLRPC.TL_replyKeyboardMarkup) replyMarkup;
                this.f3 = tL_replyKeyboardMarkup;
                p02 p02Var2 = this.z2;
                Point point = cm.q;
                p02Var2.setPanelHeight(point.x <= point.y ? this.q3 : this.p3);
                if (this.f3 == null) {
                    SharedPreferences sharedPreferences = ep7.s1(this.U).d4;
                    if (this.e3 != this.L3 && ug7Var != null) {
                        if (this.f3.single_use) {
                        }
                        if (!this.f3.is_persistent) {
                        }
                    }
                    boolean z3 = true;
                    boolean z4 = z ? z3 : false;
                    this.z2.setButtons(this.f3);
                    if (z4 && (((yz1Var = this.I0) == null || yz1Var.length() == 0) && !W0())) {
                        k2(1, 1, true, true);
                    }
                } else if (W0() && this.X2 == 1) {
                    if (z2) {
                        this.h4 = true;
                        r1();
                    } else {
                        k2(0, 1, true, true);
                    }
                }
                u2(true);
            }
        }
        tL_replyKeyboardMarkup = null;
        this.f3 = tL_replyKeyboardMarkup;
        p02 p02Var22 = this.z2;
        Point point2 = cm.q;
        p02Var22.setPanelHeight(point2.x <= point2.y ? this.q3 : this.p3);
        if (this.f3 == null) {
        }
        u2(true);
    }

    public final void M2() {
        gz1 gz1Var = this.N0;
        if (gz1Var == null) {
            return;
        }
        boolean z = this.M1 && this.W1 && !this.x3 && !x1();
        ox1 ox1Var = this.e6;
        cm.r(ox1Var);
        if (z) {
            cm.g3(ox1Var, 250L);
        } else {
            gz1Var.setIconDimmed(false);
        }
    }

    public final boolean N0() {
        yz1 yz1Var = this.I0;
        return yz1Var != null && yz1Var.length() > 0;
    }

    public final void N1(ug7 ug7Var, String str, boolean z, boolean z2) {
        yz1 yz1Var;
        loa b;
        String str2;
        if (str == null || getVisibility() != 0 || (yz1Var = this.I0) == null) {
            return;
        }
        r16 = null;
        TLRPC.User user = null;
        if (!z) {
            if (this.K0 > 0 && !d()) {
                c12 c12Var = this.R3;
                if (c12Var != null) {
                    k12 k12Var = this.J0;
                    c12Var.N0(k12Var, ((t3b) k12Var.c).getText(), true);
                    return;
                }
                return;
            }
            TLRPC.User X1 = (ug7Var == null || !gl3.y(this.I3)) ? null : ep7.s1(this.V.a).X1(Long.valueOf(ug7Var.k.from_id.user_id));
            if ((this.g3 != 1 || z2) && X1 != null && X1.bot && !str.contains("@")) {
                Locale locale = Locale.US;
                b = loa.b(ny6.m(str, "@", muc.p(X1)), this.I3, this.L3, getThreadMessage(), null, false, null, null, null, true, 0, 0, null, false);
            } else {
                b = loa.b(str, this.I3, this.L3, getThreadMessage(), null, false, null, null, null, true, 0, 0, null, false);
            }
            zw1 zw1Var = this.H3;
            b.K = zw1Var != null ? zw1Var.d7() : null;
            b.Q = this.y8;
            this.y8 = 0L;
            this.N0.setEffect(0L);
            u(b);
            noa.B(this.U).q0(b);
            return;
        }
        String obj = yz1Var.getText().toString();
        if (ug7Var != null && gl3.y(this.I3)) {
            user = ep7.s1(this.V.a).X1(Long.valueOf(ug7Var.k.from_id.user_id));
        }
        TLRPC.User user2 = user;
        if ((this.g3 != 1 || z2) && user2 != null && user2.bot && !str.contains("@")) {
            Locale locale2 = Locale.US;
            str2 = ny6.m(str, "@", muc.p(user2)) + " " + obj.replaceFirst("^/[a-zA-Z@\\d_]{1,255}(\\s|$)", "");
        } else {
            StringBuilder l = y40.l(str, " ");
            l.append(obj.replaceFirst("^/[a-zA-Z@\\d_]{1,255}(\\s|$)", ""));
            str2 = l.toString();
        }
        this.J3 = true;
        this.I0.setText(str2);
        yz1 yz1Var2 = this.I0;
        yz1Var2.setSelection(yz1Var2.getText().length());
        this.J3 = false;
        c12 c12Var2 = this.R3;
        if (c12Var2 != null) {
            c12Var2.C0(this.I0.getText(), true, false);
        }
        if (this.r3 || this.X2 != -1) {
            return;
        }
        q1();
    }

    public final void N2(boolean z) {
        i83 i83Var;
        float f;
        char c;
        float f2;
        float f3;
        float f4;
        l lVar;
        if (z == this.z7 && this.y7) {
            return;
        }
        if (z && !this.y7) {
            if (!W2(true)) {
                return;
            }
            this.y7 = true;
            this.E7 = 1.0f;
            g3(true);
            ValueAnimator valueAnimator = this.J7;
            if (valueAnimator != null) {
                valueAnimator.cancel();
            }
            dd2 H0 = H0();
            if (H0 != null) {
                H0.setInputBubbleExtraAlpha(0.0f);
            }
            gz1 gz1Var = this.N0;
            if (gz1Var != null) {
                gz1Var.invalidate();
            }
        }
        if (this.y7) {
            this.z7 = z;
            if (!z && (lVar = this.G2) != null) {
                lVar.h();
            }
            if (z) {
                i83Var = i83.g;
                f = 1.0f;
            } else {
                i83Var = i83.h;
                f = 0.0f;
            }
            LinearLayout linearLayout = this.d;
            if (linearLayout != null) {
                ViewPropertyAnimator startDelay = linearLayout.animate().alpha(z ? 0.0f : 1.0f).setStartDelay(z ? 0L : 110L);
                c = 1;
                f2 = f;
                startDelay.setDuration(z ? 80L : 180L).setInterpolator(i83Var).start();
            } else {
                c = 1;
                f2 = f;
            }
            SlideTextView slideTextView = this.c2;
            if (slideTextView != null) {
                slideTextView.animate().alpha(z ? 0.0f : 1.0f).setStartDelay(z ? 0L : 110L).setDuration(z ? 80L : 180L).setInterpolator(i83Var).start();
            }
            byte b = 3;
            byte b2 = 2;
            byte b3 = 4;
            if (!z) {
                float f5 = f2;
                this.F7 = c3(this.F7, this.A7, f5, 0.3f, 0.06f, new qx1(this, b2));
                this.K7 = AnimationUtils.currentAnimationTimeMillis();
                this.G7 = c3(this.G7, this.B7, f5, 0.4f, 0.06f, new qx1(this, b));
                ValueAnimator valueAnimator2 = this.H7;
                float f6 = this.C7;
                if (z) {
                    f3 = 0.44f;
                    f4 = 0.22f;
                } else {
                    f3 = 0.38f;
                    f4 = 0.1f;
                }
                this.H7 = c3(valueAnimator2, f6, f5, f3, f4, new qx1(this, b3));
                ValueAnimator c3 = c3(this.I7, this.D7, f5, 0.46f, 0.2f, new qx1(this, (byte) 5));
                this.I7 = c3;
                if (z) {
                    return;
                }
                c3.addListener(new ty1(this, (byte) 13));
                return;
            }
            this.K7 = AnimationUtils.currentAnimationTimeMillis();
            ValueAnimator valueAnimator3 = this.F7;
            ValueAnimator valueAnimator4 = this.G7;
            ValueAnimator valueAnimator5 = this.H7;
            ValueAnimator valueAnimator6 = this.I7;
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
            this.I7 = null;
            this.H7 = null;
            this.G7 = null;
            float f7 = this.A7;
            float f8 = this.B7;
            float f9 = this.C7;
            float f10 = this.D7;
            ValueAnimator ofFloat = ValueAnimator.ofFloat(0.0f, 1.0f);
            ofFloat.addUpdateListener(new rx1(this, f7, f8, f9, f10, (byte) 0));
            ofFloat.setDuration(360L);
            ofFloat.setInterpolator(q9);
            ofFloat.start();
            this.F7 = ofFloat;
        }
    }

    public final void O() {
        boolean z;
        boolean z2;
        TLRPC.TL_chatAdminRights tL_chatAdminRights;
        if (this.W2) {
            return;
        }
        if (this.h2 == null) {
            this.W2 = false;
            Z1(false, false);
            return;
        }
        boolean z3 = true;
        this.W2 = true;
        this.B0 = true;
        this.C0 = true;
        if (gl3.y(this.I3)) {
            TLRPC.Chat M0 = ep7.s1(this.V.a).M0(Long.valueOf(-this.I3));
            z = dg2.T(M0) && !M0.megagroup;
            if (z && !M0.creator && ((tL_chatAdminRights = M0.admin_rights) == null || !tL_chatAdminRights.post_messages)) {
                this.W2 = false;
            }
            this.B0 = dg2.s(M0);
            this.C0 = dg2.v(M0);
        } else {
            z = false;
        }
        if (!hwa.u0) {
            this.W2 = false;
        }
        if (this.W2) {
            if (hwa.L0) {
                CameraController.getInstance().initCamera(null);
            }
            z2 = ep7.e1().getBoolean(z ? "currentModeVideoChannel" : "currentModeVideo", z);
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
        Z1(z3, false);
    }

    public final void O0() {
        pr5 pr5Var = this.R;
        if (pr5Var != null) {
            pr5Var.f(true);
        }
        pr5 pr5Var2 = this.P;
        if (pr5Var2 != null) {
            pr5Var2.f(true);
        }
    }

    public final void O1(int i, long j) {
        this.I3 = j;
        cm.f3(new iy1(this, (byte) 2));
        if (this.U != i) {
            this.C4.e();
            v18 f = v18.f(this.U);
            int i2 = v18.n2;
            f.n(this, i2);
            v18 f2 = v18.f(this.U);
            int i3 = v18.q2;
            f2.n(this, i3);
            v18 f3 = v18.f(this.U);
            int i4 = v18.r2;
            f3.n(this, i4);
            v18 f4 = v18.f(this.U);
            int i5 = v18.o2;
            f4.n(this, i5);
            v18 f5 = v18.f(this.U);
            int i6 = v18.Z5;
            f5.n(this, i6);
            v18 f6 = v18.f(this.U);
            int i7 = v18.p2;
            f6.n(this, i7);
            v18 f7 = v18.f(this.U);
            int i8 = v18.m2;
            f7.n(this, i8);
            v18 f8 = v18.f(this.U);
            int i10 = v18.s;
            f8.n(this, i10);
            v18 f9 = v18.f(this.U);
            int i11 = v18.t2;
            f9.n(this, i11);
            v18 f10 = v18.f(this.U);
            int i12 = v18.v2;
            f10.n(this, i12);
            v18 f11 = v18.f(this.U);
            int i13 = v18.g2;
            f11.n(this, i13);
            v18 f12 = v18.f(this.U);
            int i14 = v18.B0;
            f12.n(this, i14);
            v18 f13 = v18.f(this.U);
            int i15 = v18.K;
            f13.n(this, i15);
            v18 f14 = v18.f(this.U);
            int i16 = v18.p1;
            f14.n(this, i16);
            v18 f15 = v18.f(this.U);
            int i17 = v18.u2;
            f15.n(this, i17);
            v18 f16 = v18.f(this.U);
            int i18 = v18.U2;
            f16.n(this, i18);
            v18 f17 = v18.f(this.U);
            int i19 = v18.b3;
            f17.n(this, i19);
            v18 f18 = v18.f(this.U);
            int i20 = v18.k5;
            f18.n(this, i20);
            v18 f19 = v18.f(this.U);
            int i21 = v18.T3;
            f19.n(this, i21);
            this.U = i;
            this.V = k5.a(i);
            v18.f(this.U).b(this, i2);
            v18.f(this.U).b(this, i3);
            v18.f(this.U).b(this, i4);
            v18.f(this.U).b(this, i5);
            v18.f(this.U).b(this, i6);
            v18.f(this.U).b(this, i7);
            v18.f(this.U).b(this, i8);
            v18.f(this.U).b(this, i10);
            v18.f(this.U).b(this, i11);
            v18.f(this.U).b(this, i12);
            v18.f(this.U).b(this, i13);
            v18.f(this.U).b(this, i14);
            v18.f(this.U).b(this, i15);
            v18.f(this.U).b(this, i16);
            v18.f(this.U).b(this, i17);
            v18.f(this.U).b(this, i18);
            v18.f(this.U).b(this, i19);
            v18.f(this.U).b(this, i20);
            v18.f(this.U).b(this, i21);
        }
        this.D0 = true;
        if (gl3.y(this.I3)) {
            this.D0 = dg2.q(ep7.s1(this.V.a).M0(Long.valueOf(-this.I3)));
        }
        H2(false);
        B2(false);
        O();
        J();
        z2(false);
        if (this.I0 != null) {
            zw1 zw1Var = this.H3;
            I2(zw1Var != null && zw1Var.getFragmentBeginToShow());
        }
    }

    public final void O2() {
        dd2 H0 = H0();
        boolean z = cm.B(L0(j6c.X5)) < 0.5f;
        boolean z2 = j9 > 0.0f;
        hn0[] hn0VarArr = {H0 != null ? H0.r : null, this.N7, null};
        for (int i = 0; i < 3; i++) {
            hn0 hn0Var = hn0VarArr[i];
            if (hn0Var != null) {
                zm0 zm0Var = hn0Var.w;
                if (z2 && zm0Var != null && !(zm0Var instanceof n12)) {
                    hn0Var.q(new n12(zm0Var, z));
                } else if (!z2 && (zm0Var instanceof n12)) {
                    hn0Var.q(((n12) zm0Var).a);
                }
                hn0Var.updateColors();
            }
        }
        if (H0 != null) {
            H0.invalidate();
        }
        l lVar = this.G2;
        if (lVar != null) {
            lVar.invalidate();
        }
        invalidate();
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
    public final void P(boolean z) {
        gz1 gz1Var;
        String str;
        a aVar;
        ImageView imageView;
        int i;
        boolean z2;
        AnimatorSet animatorSet;
        ?? r15;
        ImageView imageView2;
        boolean z3;
        zy1 zy1Var;
        zy1 zy1Var2;
        AnimatorSet animatorSet2;
        int i2;
        float f;
        zy1 zy1Var3;
        AnimatorSet animatorSet3;
        ImageView imageView3;
        int i3;
        boolean z4;
        ?? r3;
        ?? r152;
        if (this.R2 != null || this.x3 || x1()) {
            return;
        }
        boolean z5 = this.b3 ? false : z;
        K2();
        yz1 yz1Var = this.I0;
        CharSequence p1 = yz1Var == null ? "" : cm.p1(yz1Var.getTextToUse());
        int i4 = this.K0;
        gz1 gz1Var2 = this.N0;
        uy1 uy1Var = this.R4;
        a aVar2 = this.d1;
        Property property = View.SCALE_X;
        Property property2 = View.SCALE_Y;
        Property property3 = View.ALPHA;
        y6c y6cVar = this.h2;
        ez1 ez1Var = this.f1;
        k12 k12Var = this.J0;
        zy1 zy1Var4 = this.j2;
        ImageView imageView4 = this.T0;
        boolean z6 = z5;
        if (i4 <= 0 || i4 == Integer.MAX_VALUE || b1()) {
            int length = p1.length();
            fo0 fo0Var = this.Y8;
            if (length > 0 || this.z3 || this.v2 || this.T3 != null || this.W3 != null || ((this.K0 == Integer.MAX_VALUE && !b1()) || ((this.f9 && getStarsPrice() > 0) || fo0Var.f))) {
                yz1 yz1Var2 = this.I0;
                String caption = yz1Var2 == null ? null : yz1Var2.getCaption();
                boolean z7 = caption != null && (getSendButtonInternal().getVisibility() == 0 || ((zy1Var2 = this.W0) != null && zy1Var2.getVisibility() == 0));
                boolean z8 = caption == null && (imageView4.getVisibility() == 0 || ((zy1Var = this.W0) != null && zy1Var.getVisibility() == 0));
                int L0 = (this.K0 != Integer.MAX_VALUE || b1()) ? L0(j6c.Je) : L0(j6c.Fl);
                boolean U0 = U0();
                gz1Var = gz1Var2;
                if (L0 != this.O0) {
                    this.O0 = L0;
                    Drawable background = gz1Var.getBackground();
                    int i5 = L0;
                    int red = Color.red(i5);
                    aVar = aVar2;
                    int green = Color.green(i5);
                    str = caption;
                    int blue = Color.blue(i5);
                    imageView = imageView4;
                    j6c.F1(background, Color.argb(24, red, green, blue), true);
                } else {
                    str = caption;
                    aVar = aVar2;
                    imageView = imageView4;
                }
                if (aVar.getVisibility() != 0 && k12Var.getVisibility() != 0 && !z7 && !z8 && !fo0Var.f) {
                    e22 e22Var = this.V8;
                    if (e22Var != null) {
                        e22Var.e(0, U0 && !l3(), true);
                        if (zy1Var4 != null) {
                            ViewPropertyAnimator viewPropertyAnimator = this.i2;
                            if (viewPropertyAnimator != null) {
                                viewPropertyAnimator.cancel();
                                this.i2 = null;
                            }
                            ViewPropertyAnimator animate = zy1Var4.animate();
                            float f2 = y(U0) ? 0.0f : 1.0f;
                            this.n2 = f2;
                            ViewPropertyAnimator duration = animate.alpha(f2).scaleX(y(U0) ? 0.5f : 1.0f).scaleY(y(U0) ? 0.5f : 1.0f).setInterpolator(i83.h).setDuration(320L);
                            this.i2 = duration;
                            duration.start();
                        }
                    }
                } else {
                    if (!z6) {
                        ImageView imageView5 = imageView;
                        String str2 = str;
                        ez1Var.setScaleX(0.1f);
                        ez1Var.setScaleY(0.1f);
                        ez1Var.setAlpha(0.0f);
                        aVar.setVisibility(8);
                        if (k12Var.getVisibility() == 0) {
                            k12Var.setScaleX(0.1f);
                            k12Var.setScaleY(0.1f);
                            k12Var.setAlpha(0.0f);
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
                        zy1 zy1Var5 = this.W0;
                        if (zy1Var5 == null || zy1Var5.getVisibility() != 0) {
                            i = 8;
                        } else {
                            this.W0.setScaleX(0.1f);
                            this.W0.setScaleY(0.1f);
                            this.W0.setAlpha(0.0f);
                            i = 8;
                            this.W0.setVisibility(8);
                        }
                        if (y6cVar != null) {
                            y6cVar.setVisibility(i);
                            if (this.R3 != null && getVisibility() == 0) {
                                this.R3.M();
                            }
                            A2(0);
                            e22 e22Var2 = this.V8;
                            if (e22Var2 != null) {
                                e22Var2.e(0, U0 && !l3(), true);
                                if (zy1Var4 != null) {
                                    float f3 = y(U0) ? 0.0f : 1.0f;
                                    this.n2 = f3;
                                    zy1Var4.setAlpha(f3);
                                    zy1Var4.setScaleX(y(U0) ? 0.5f : 1.0f);
                                    zy1Var4.setScaleY(y(U0) ? 0.5f : 1.0f);
                                }
                            } else if (zy1Var4 != null) {
                                this.n2 = 0.0f;
                                zy1Var4.setAlpha(0.0f);
                                zy1Var4.setScaleX(0.5f);
                                zy1Var4.setScaleY(0.5f);
                            }
                        }
                        z2 = true;
                        this.D2 = true;
                        if (this.B2 != null) {
                            c12 c12Var = this.R3;
                            if (c12Var != null && c12Var.N()) {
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
                            imageView3.animate().translationX(z3 ? -y40.d(64.0f, gz1Var.l(), 0) : cm.M(42.0f)).setDuration(320L).setInterpolator(i83.h).start();
                            return;
                        } else {
                            imageView3.setTranslationX(z3 ? -y40.d(64.0f, gz1Var.l(), 0) : cm.M(42.0f));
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
                    if (y6cVar != null) {
                        this.k3 = new AnimatorSet();
                        ArrayList arrayList = new ArrayList();
                        arrayList.add(ObjectAnimator.ofFloat(y6cVar, uy1Var, 0.0f));
                        arrayList.add(ObjectAnimator.ofFloat(y6cVar, (Property<y6c, Float>) property, 0.5f));
                        ViewPropertyAnimator viewPropertyAnimator2 = this.i2;
                        if (viewPropertyAnimator2 != null) {
                            viewPropertyAnimator2.cancel();
                            this.i2 = null;
                        }
                        e22 e22Var3 = this.V8;
                        if (e22Var3 != null) {
                            e22Var3.e(0, U0 && !l3(), true);
                            if (zy1Var4 != null) {
                                float f4 = y(U0) ? 0.0f : 1.0f;
                                this.n2 = f4;
                                arrayList.add(ObjectAnimator.ofFloat(zy1Var4, (Property<zy1, Float>) property3, f4));
                                arrayList.add(ObjectAnimator.ofFloat(zy1Var4, (Property<zy1, Float>) property, y(U0) ? 0.5f : 1.0f));
                                arrayList.add(ObjectAnimator.ofFloat(zy1Var4, (Property<zy1, Float>) property2, y(U0) ? 0.5f : 1.0f));
                            }
                        } else if (zy1Var4 != null) {
                            this.n2 = 0.0f;
                            arrayList.add(ObjectAnimator.ofFloat(zy1Var4, (Property<zy1, Float>) property3, 0.0f));
                            arrayList.add(ObjectAnimator.ofFloat(zy1Var4, (Property<zy1, Float>) property, 0.5f));
                            arrayList.add(ObjectAnimator.ofFloat(zy1Var4, (Property<zy1, Float>) property2, 0.5f));
                        }
                        c12 c12Var2 = this.R3;
                        boolean z9 = c12Var2 != null && c12Var2.N();
                        this.D2 = true;
                        hz1 hz1Var = this.B2;
                        if (hz1Var != null) {
                            hz1Var.setScaleY(1.0f);
                            hz1 hz1Var2 = this.B2;
                            if (z9) {
                                hz1Var2.setTag(null);
                                arrayList.add(ObjectAnimator.ofFloat(this.B2, (Property<hz1, Float>) property3, 0.0f));
                                arrayList.add(ObjectAnimator.ofFloat(this.B2, (Property<hz1, Float>) property, 0.0f));
                                arrayList.add(o(0.0f));
                            } else {
                                hz1Var2.setAlpha(0.0f);
                                this.B2.setScaleX(0.0f);
                                this.B2.setTranslationX(0.0f);
                            }
                        }
                        this.k3.playTogether(arrayList);
                        this.k3.setDuration(100L);
                        this.k3.addListener(new sy1(this, z9, b2));
                        this.k3.start();
                        A2(0);
                        if (this.R3 != null && getVisibility() == 0) {
                            this.R3.M();
                        }
                    }
                    this.j3 = new AnimatorSet();
                    ArrayList arrayList2 = new ArrayList();
                    if (aVar.getVisibility() == 0) {
                        r15 = 0;
                        arrayList2.add(ObjectAnimator.ofFloat(ez1Var, (Property<ez1, Float>) property, 0.1f));
                        arrayList2.add(ObjectAnimator.ofFloat(ez1Var, (Property<ez1, Float>) property2, 0.1f));
                        arrayList2.add(ObjectAnimator.ofFloat(ez1Var, (Property<ez1, Float>) property3, 0.0f));
                    } else {
                        r15 = 0;
                    }
                    zy1 zy1Var6 = this.W0;
                    if (zy1Var6 != null && zy1Var6.getVisibility() == 0) {
                        zy1 zy1Var7 = this.W0;
                        float[] fArr = new float[1];
                        fArr[r15] = 0.1f;
                        arrayList2.add(ObjectAnimator.ofFloat(zy1Var7, (Property<zy1, Float>) property, fArr));
                        zy1 zy1Var8 = this.W0;
                        float[] fArr2 = new float[1];
                        fArr2[r15] = 0.1f;
                        arrayList2.add(ObjectAnimator.ofFloat(zy1Var8, (Property<zy1, Float>) property2, fArr2));
                        zy1 zy1Var9 = this.W0;
                        float[] fArr3 = new float[1];
                        fArr3[r15] = 0.0f;
                        arrayList2.add(ObjectAnimator.ofFloat(zy1Var9, (Property<zy1, Float>) property3, fArr3));
                    }
                    if (k12Var.getVisibility() == 0) {
                        float[] fArr4 = new float[1];
                        fArr4[r15] = 0.1f;
                        arrayList2.add(ObjectAnimator.ofFloat(k12Var, (Property<k12, Float>) property, fArr4));
                        float[] fArr5 = new float[1];
                        fArr5[r15] = 0.1f;
                        arrayList2.add(ObjectAnimator.ofFloat(k12Var, (Property<k12, Float>) property2, fArr5));
                        float[] fArr6 = new float[1];
                        fArr6[r15] = 0.0f;
                        arrayList2.add(ObjectAnimator.ofFloat(k12Var, (Property<k12, Float>) property3, fArr6));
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
                        this.j3.setInterpolator(i83.h);
                        this.j3.addListener(new v5((Object) this, (Object) str, (byte) 13));
                        this.j3.start();
                    }
                    imageView2 = imageView;
                    if (str == null) {
                    }
                    this.j3.playTogether(arrayList2);
                    this.j3.setDuration(220L);
                    this.j3.setInterpolator(i83.h);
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
            if (this.Y0 == null || !this.a1 || (!(this.p4 || (this.q4 && this.J2 == 2)) || cm.E || this.f9)) {
                if (getSendButtonInternal().getVisibility() == 0 || imageView4.getVisibility() == 0 || (((zy1Var3 = this.W0) != null && zy1Var3.getVisibility() == 0) || k12Var.getVisibility() == 0)) {
                    if (!z6) {
                        k12Var.setScaleX(0.1f);
                        k12Var.setScaleY(0.1f);
                        k12Var.setAlpha(0.0f);
                        setSlowModeButtonVisible(false);
                        getSendButtonInternal().setScaleX(0.1f);
                        getSendButtonInternal().setScaleY(0.1f);
                        getSendButtonInternal().setAlpha(0.0f);
                        getSendButtonInternal().setVisibility(8);
                        imageView4.setScaleX(0.1f);
                        imageView4.setScaleY(0.1f);
                        imageView4.setAlpha(0.0f);
                        imageView4.setVisibility(8);
                        zy1 zy1Var10 = this.W0;
                        if (zy1Var10 != null) {
                            zy1Var10.setScaleX(0.1f);
                            this.W0.setScaleY(0.1f);
                            this.W0.setAlpha(0.0f);
                            this.W0.setVisibility(8);
                        }
                        ez1Var.setScaleX(1.0f);
                        ez1Var.setScaleY(1.0f);
                        ez1Var.setAlpha(1.0f);
                        aVar2.setVisibility(0);
                        if (y6cVar != null) {
                            if (getVisibility() == 0) {
                                this.R3.A1();
                            }
                            this.I = 1.0f;
                            t2();
                            y6cVar.setScaleX(1.0f);
                            y6cVar.setVisibility(0);
                            A2(1);
                        }
                        if (zy1Var4 != null) {
                            ViewPropertyAnimator viewPropertyAnimator3 = this.i2;
                            if (viewPropertyAnimator3 != null) {
                                viewPropertyAnimator3.cancel();
                                this.i2 = null;
                            }
                            this.n2 = 1.0f;
                            zy1Var4.setAlpha(1.0f);
                            zy1Var4.setScaleX(1.0f);
                            zy1Var4.setScaleY(1.0f);
                        }
                        this.D2 = false;
                        c12 c12Var3 = this.R3;
                        if (c12Var3 != null && c12Var3.N()) {
                            h0();
                        }
                        if (this.B2 != null) {
                            c12 c12Var4 = this.R3;
                            if (c12Var4 != null && c12Var4.N()) {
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
                        if (y6cVar != null) {
                            if (y6cVar.getVisibility() != 0) {
                                y6cVar.setVisibility(0);
                                this.I = 0.0f;
                                t2();
                                y6cVar.setScaleX(0.0f);
                            }
                            this.k3 = new AnimatorSet();
                            ArrayList arrayList3 = new ArrayList();
                            arrayList3.add(ObjectAnimator.ofFloat(y6cVar, uy1Var, 1.0f));
                            arrayList3.add(ObjectAnimator.ofFloat(y6cVar, (Property<y6c, Float>) property, 1.0f));
                            e22 e22Var4 = this.V8;
                            if (e22Var4 != null) {
                                e22Var4.e(0, false, true);
                            }
                            if (zy1Var4 != null) {
                                ViewPropertyAnimator viewPropertyAnimator4 = this.i2;
                                if (viewPropertyAnimator4 != null) {
                                    viewPropertyAnimator4.cancel();
                                    this.i2 = null;
                                }
                                this.n2 = 1.0f;
                                arrayList3.add(ObjectAnimator.ofFloat(zy1Var4, (Property<zy1, Float>) property3, 1.0f));
                                arrayList3.add(ObjectAnimator.ofFloat(zy1Var4, (Property<zy1, Float>) property, 1.0f));
                                arrayList3.add(ObjectAnimator.ofFloat(zy1Var4, (Property<zy1, Float>) property2, 1.0f));
                            }
                            c12 c12Var5 = this.R3;
                            boolean z10 = c12Var5 != null && c12Var5.N();
                            this.D2 = false;
                            if (z10) {
                                h0();
                            }
                            hz1 hz1Var3 = this.B2;
                            if (hz1Var3 != null) {
                                if (z10) {
                                    hz1Var3.setVisibility(0);
                                    this.B2.setTag(1);
                                    this.B2.setPivotX(cm.M(44.0f));
                                    arrayList3.add(ObjectAnimator.ofFloat(this.B2, (Property<hz1, Float>) property3, 1.0f));
                                    arrayList3.add(ObjectAnimator.ofFloat(this.B2, (Property<hz1, Float>) property, 1.0f));
                                    arrayList3.add(o(0.0f));
                                    ImageView imageView7 = this.A2;
                                    if (imageView7 != null && imageView7.getVisibility() == 0) {
                                        imageView7.setVisibility(8);
                                    }
                                } else {
                                    hz1Var3.setAlpha(1.0f);
                                    this.B2.setScaleX(1.0f);
                                    this.B2.setScaleY(1.0f);
                                    this.B2.setTranslationX(0.0f);
                                }
                            }
                            this.k3.playTogether(arrayList3);
                            this.k3.setDuration(100L);
                            this.k3.addListener(new ty1(this, (byte) 9));
                            this.k3.start();
                            A2(1);
                            if (getVisibility() == 0) {
                                this.R3.A1();
                            }
                        }
                        aVar2.setVisibility(0);
                        this.j3 = new AnimatorSet();
                        this.n3 = (byte) 2;
                        ArrayList arrayList4 = new ArrayList();
                        zw1 zw1Var = this.H3;
                        TLRPC.Chat e = zw1Var == null ? null : zw1Var.e();
                        TLRPC.UserFull userFull = zw1Var == null ? this.O : zw1Var.w8;
                        if (e != null) {
                            if (!dg2.v(e)) {
                                if (!dg2.s(e)) {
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
                            arrayList4.add(ObjectAnimator.ofFloat(ez1Var, (Property<ez1, Float>) property, fArr13));
                            float[] fArr14 = new float[i2];
                            fArr14[0] = 1.0f;
                            arrayList4.add(ObjectAnimator.ofFloat(ez1Var, (Property<ez1, Float>) property2, fArr14));
                            float[] fArr15 = new float[i2];
                            fArr15[0] = f;
                            arrayList4.add(ObjectAnimator.ofFloat(ez1Var, (Property<ez1, Float>) property3, fArr15));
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
                                zy1 zy1Var11 = this.W0;
                                if (zy1Var11 != null && zy1Var11.getVisibility() == 0) {
                                    zy1 zy1Var12 = this.W0;
                                    float[] fArr19 = new float[i2];
                                    fArr19[0] = 0.1f;
                                    arrayList4.add(ObjectAnimator.ofFloat(zy1Var12, (Property<zy1, Float>) property, fArr19));
                                    zy1 zy1Var13 = this.W0;
                                    float[] fArr20 = new float[i2];
                                    fArr20[0] = 0.1f;
                                    arrayList4.add(ObjectAnimator.ofFloat(zy1Var13, (Property<zy1, Float>) property2, fArr20));
                                    zy1 zy1Var14 = this.W0;
                                    float[] fArr21 = new float[i2];
                                    fArr21[0] = 0.0f;
                                    arrayList4.add(ObjectAnimator.ofFloat(zy1Var14, (Property<zy1, Float>) property3, fArr21));
                                } else if (k12Var.getVisibility() == 0) {
                                    float[] fArr22 = new float[i2];
                                    fArr22[0] = 0.1f;
                                    arrayList4.add(ObjectAnimator.ofFloat(k12Var, (Property<k12, Float>) property, fArr22));
                                    float[] fArr23 = new float[i2];
                                    fArr23[0] = 0.1f;
                                    arrayList4.add(ObjectAnimator.ofFloat(k12Var, (Property<k12, Float>) property2, fArr23));
                                    float[] fArr24 = new float[i2];
                                    fArr24[0] = 0.0f;
                                    arrayList4.add(ObjectAnimator.ofFloat(k12Var, (Property<k12, Float>) property3, fArr24));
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
                            this.j3.addListener(new ty1(this, (byte) 10));
                            this.j3.start();
                        }
                        i2 = 1;
                        float[] fArr132 = new float[i2];
                        fArr132[0] = 1.0f;
                        arrayList4.add(ObjectAnimator.ofFloat(ez1Var, (Property<ez1, Float>) property, fArr132));
                        float[] fArr142 = new float[i2];
                        fArr142[0] = 1.0f;
                        arrayList4.add(ObjectAnimator.ofFloat(ez1Var, (Property<ez1, Float>) property2, fArr142));
                        float[] fArr152 = new float[i2];
                        fArr152[0] = f;
                        arrayList4.add(ObjectAnimator.ofFloat(ez1Var, (Property<ez1, Float>) property3, fArr152));
                        if (imageView4.getVisibility() != 0) {
                        }
                        this.j3.playTogether(arrayList4);
                        this.j3.setDuration(150L);
                        this.j3.addListener(new ty1(this, (byte) 10));
                        this.j3.start();
                    }
                }
            } else if (!z6) {
                k12Var.setScaleX(0.1f);
                k12Var.setScaleY(0.1f);
                k12Var.setAlpha(0.0f);
                setSlowModeButtonVisible(false);
                getSendButtonInternal().setScaleX(0.1f);
                getSendButtonInternal().setScaleY(0.1f);
                getSendButtonInternal().setAlpha(0.0f);
                getSendButtonInternal().setVisibility(8);
                imageView4.setScaleX(0.1f);
                imageView4.setScaleY(0.1f);
                imageView4.setAlpha(0.0f);
                imageView4.setVisibility(8);
                ez1Var.setScaleX(0.1f);
                ez1Var.setScaleY(0.1f);
                ez1Var.setAlpha(0.0f);
                aVar2.setVisibility(8);
                b0();
                this.W0.setScaleX(1.0f);
                this.W0.setScaleY(1.0f);
                this.W0.setAlpha(1.0f);
                this.W0.setVisibility(0);
                if (y6cVar != null) {
                    if (getVisibility() == 0) {
                        this.R3.A1();
                    }
                    y6cVar.setVisibility(0);
                    A2(1);
                }
                this.D2 = false;
                c12 c12Var6 = this.R3;
                boolean z11 = c12Var6 != null && c12Var6.N();
                if (z11) {
                    h0();
                }
                hz1 hz1Var4 = this.B2;
                if (hz1Var4 != null) {
                    if (z11) {
                        hz1Var4.setVisibility(0);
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
                if (y6cVar != null && !this.o3) {
                    y6cVar.setVisibility(0);
                    this.k3 = new AnimatorSet();
                    ArrayList arrayList5 = new ArrayList();
                    arrayList5.add(ObjectAnimator.ofFloat(y6cVar, uy1Var, 1.0f));
                    arrayList5.add(ObjectAnimator.ofFloat(y6cVar, (Property<y6c, Float>) property, 1.0f));
                    e22 e22Var5 = this.V8;
                    if (e22Var5 != null) {
                        e22Var5.e(0, false, true);
                    }
                    if (zy1Var4 != null) {
                        ViewPropertyAnimator viewPropertyAnimator5 = this.i2;
                        if (viewPropertyAnimator5 != null) {
                            viewPropertyAnimator5.cancel();
                            this.i2 = null;
                        }
                        this.n2 = 1.0f;
                        arrayList5.add(ObjectAnimator.ofFloat(zy1Var4, (Property<zy1, Float>) property3, 1.0f));
                        arrayList5.add(ObjectAnimator.ofFloat(zy1Var4, (Property<zy1, Float>) property, 1.0f));
                        arrayList5.add(ObjectAnimator.ofFloat(zy1Var4, (Property<zy1, Float>) property2, 1.0f));
                    }
                    c12 c12Var7 = this.R3;
                    boolean z12 = c12Var7 != null && c12Var7.N();
                    this.D2 = false;
                    if (z12) {
                        h0();
                    }
                    hz1 hz1Var5 = this.B2;
                    if (hz1Var5 != null) {
                        hz1Var5.setScaleY(1.0f);
                        hz1 hz1Var6 = this.B2;
                        if (z12) {
                            hz1Var6.setVisibility(0);
                            this.B2.setTag(1);
                            this.B2.setPivotX(cm.M(44.0f));
                            arrayList5.add(ObjectAnimator.ofFloat(this.B2, (Property<hz1, Float>) property3, 1.0f));
                            arrayList5.add(ObjectAnimator.ofFloat(this.B2, (Property<hz1, Float>) property, 1.0f));
                            arrayList5.add(o(0.0f));
                        } else {
                            hz1Var6.setAlpha(1.0f);
                            this.B2.setScaleX(1.0f);
                            this.B2.setTranslationX(0.0f);
                        }
                    }
                    this.k3.playTogether(arrayList5);
                    this.k3.setDuration(100L);
                    this.k3.addListener(new ty1(this, (byte) 7));
                    this.k3.start();
                    A2(1);
                    if (getVisibility() == 0) {
                        this.R3.A1();
                    }
                }
                b0();
                this.W0.setVisibility(0);
                this.j3 = new AnimatorSet();
                this.n3 = (byte) 4;
                ArrayList arrayList6 = new ArrayList();
                arrayList6.add(ObjectAnimator.ofFloat(this.W0, (Property<zy1, Float>) property, 1.0f));
                arrayList6.add(ObjectAnimator.ofFloat(this.W0, (Property<zy1, Float>) property2, 1.0f));
                arrayList6.add(ObjectAnimator.ofFloat(this.W0, (Property<zy1, Float>) property3, 1.0f));
                if (imageView4.getVisibility() == 0) {
                    arrayList6.add(ObjectAnimator.ofFloat(imageView4, (Property<ImageView, Float>) property, 0.1f));
                    arrayList6.add(ObjectAnimator.ofFloat(imageView4, (Property<ImageView, Float>) property2, 0.1f));
                    arrayList6.add(ObjectAnimator.ofFloat(imageView4, (Property<ImageView, Float>) property3, 0.0f));
                } else if (aVar2.getVisibility() == 0) {
                    arrayList6.add(ObjectAnimator.ofFloat(ez1Var, (Property<ez1, Float>) property, 0.1f));
                    arrayList6.add(ObjectAnimator.ofFloat(ez1Var, (Property<ez1, Float>) property2, 0.1f));
                    arrayList6.add(ObjectAnimator.ofFloat(ez1Var, (Property<ez1, Float>) property3, 0.0f));
                } else if (k12Var.getVisibility() == 0) {
                    arrayList6.add(ObjectAnimator.ofFloat(k12Var, (Property<k12, Float>) property, 0.1f));
                    arrayList6.add(ObjectAnimator.ofFloat(k12Var, (Property<k12, Float>) property2, 0.1f));
                    arrayList6.add(ObjectAnimator.ofFloat(k12Var, (Property<k12, Float>) property3, 0.0f));
                } else {
                    arrayList6.add(ObjectAnimator.ofFloat(getSendButtonInternal(), (Property<View, Float>) property, 0.1f));
                    arrayList6.add(ObjectAnimator.ofFloat(getSendButtonInternal(), (Property<View, Float>) property2, 0.1f));
                    arrayList6.add(ObjectAnimator.ofFloat(getSendButtonInternal(), (Property<View, Float>) property3, 0.0f));
                }
                this.j3.playTogether(arrayList6);
                this.j3.setDuration(250L);
                this.j3.addListener(new ty1(this, (byte) 8));
                this.j3.start();
            }
        } else if (k12Var.getVisibility() != 0) {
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
                if (y6cVar != null) {
                    this.k3 = new AnimatorSet();
                    ArrayList arrayList7 = new ArrayList();
                    arrayList7.add(ObjectAnimator.ofFloat(y6cVar, uy1Var, 0.0f));
                    arrayList7.add(ObjectAnimator.ofFloat(y6cVar, (Property<y6c, Float>) property, 0.5f));
                    this.D2 = false;
                    c12 c12Var8 = this.R3;
                    boolean z13 = c12Var8 != null && c12Var8.N();
                    if (z13) {
                        h0();
                    }
                    e22 e22Var6 = this.V8;
                    if (e22Var6 != null) {
                        e22Var6.e(0, false, true);
                    }
                    if (zy1Var4 != null) {
                        this.n2 = 0.0f;
                        arrayList7.add(ObjectAnimator.ofFloat(zy1Var4, (Property<zy1, Float>) property3, 0.0f));
                        arrayList7.add(ObjectAnimator.ofFloat(zy1Var4, (Property<zy1, Float>) property, 0.5f));
                        arrayList7.add(ObjectAnimator.ofFloat(zy1Var4, (Property<zy1, Float>) property2, 0.5f));
                    }
                    hz1 hz1Var7 = this.B2;
                    if (hz1Var7 != null) {
                        hz1Var7.setScaleY(1.0f);
                        hz1 hz1Var8 = this.B2;
                        if (z13) {
                            hz1Var8.setVisibility(0);
                            this.B2.setTag(1);
                            this.B2.setPivotX(cm.M(44.0f));
                            arrayList7.add(o(0.0f));
                            arrayList7.add(ObjectAnimator.ofFloat(this.B2, (Property<hz1, Float>) property3, 1.0f));
                            arrayList7.add(ObjectAnimator.ofFloat(this.B2, (Property<hz1, Float>) property, 1.0f));
                        } else {
                            hz1Var8.setTranslationX(0.0f);
                            this.B2.setAlpha(1.0f);
                            this.B2.setScaleX(1.0f);
                        }
                    }
                    this.k3.playTogether(arrayList7);
                    this.k3.setDuration(100L);
                    this.k3.addListener(new ty1(this, (byte) 5));
                    this.k3.start();
                    A2(0);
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
                    arrayList8.add(ObjectAnimator.ofFloat(ez1Var, (Property<ez1, Float>) property, 0.1f));
                    arrayList8.add(ObjectAnimator.ofFloat(ez1Var, (Property<ez1, Float>) property2, 0.1f));
                    arrayList8.add(ObjectAnimator.ofFloat(ez1Var, (Property<ez1, Float>) property3, 0.0f));
                } else {
                    r152 = 0;
                }
                zy1 zy1Var15 = this.W0;
                if (zy1Var15 != null && zy1Var15.getVisibility() == 0) {
                    zy1 zy1Var16 = this.W0;
                    float[] fArr28 = new float[1];
                    fArr28[r152] = 0.1f;
                    arrayList8.add(ObjectAnimator.ofFloat(zy1Var16, (Property<zy1, Float>) property, fArr28));
                    zy1 zy1Var17 = this.W0;
                    float[] fArr29 = new float[1];
                    fArr29[r152] = 0.1f;
                    arrayList8.add(ObjectAnimator.ofFloat(zy1Var17, (Property<zy1, Float>) property2, fArr29));
                    zy1 zy1Var18 = this.W0;
                    float[] fArr30 = new float[1];
                    fArr30[r152] = 0.0f;
                    arrayList8.add(ObjectAnimator.ofFloat(zy1Var18, (Property<zy1, Float>) property3, fArr30));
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
                arrayList8.add(ObjectAnimator.ofFloat(k12Var, (Property<k12, Float>) property, fArr34));
                float[] fArr35 = new float[1];
                fArr35[r152] = 1.0f;
                arrayList8.add(ObjectAnimator.ofFloat(k12Var, (Property<k12, Float>) property2, fArr35));
                float[] fArr36 = new float[1];
                fArr36[r152] = 1.0f;
                arrayList8.add(ObjectAnimator.ofFloat(k12Var, (Property<k12, Float>) property3, fArr36));
                setSlowModeButtonVisible(true);
                this.j3.playTogether(arrayList8);
                this.j3.setDuration(220L);
                this.j3.setInterpolator(i83.h);
                this.j3.addListener(new ty1(this, (byte) 6));
                this.j3.start();
            } else {
                k12Var.setScaleX(1.0f);
                k12Var.setScaleY(1.0f);
                k12Var.setAlpha(1.0f);
                setSlowModeButtonVisible(true);
                ez1Var.setScaleX(0.1f);
                ez1Var.setScaleY(0.1f);
                ez1Var.setAlpha(0.0f);
                aVar2.setVisibility(8);
                getSendButtonInternal().setScaleX(0.1f);
                getSendButtonInternal().setScaleY(0.1f);
                getSendButtonInternal().setAlpha(0.0f);
                getSendButtonInternal().setVisibility(8);
                imageView4.setScaleX(0.1f);
                imageView4.setScaleY(0.1f);
                imageView4.setAlpha(0.0f);
                imageView4.setVisibility(8);
                zy1 zy1Var19 = this.W0;
                if (zy1Var19 == null || zy1Var19.getVisibility() != 0) {
                    i3 = 8;
                } else {
                    this.W0.setScaleX(0.1f);
                    this.W0.setScaleY(0.1f);
                    this.W0.setAlpha(0.0f);
                    i3 = 8;
                    this.W0.setVisibility(8);
                }
                if (y6cVar != null) {
                    y6cVar.setVisibility(i3);
                    if (this.R3 != null && getVisibility() == 0) {
                        this.R3.M();
                    }
                    z4 = false;
                    A2(0);
                    e22 e22Var7 = this.V8;
                    if (e22Var7 != null) {
                        e22Var7.e(0, false, false);
                    }
                    if (zy1Var4 != null) {
                        this.n2 = 0.0f;
                        zy1Var4.setAlpha(0.0f);
                        zy1Var4.setScaleX(0.5f);
                        zy1Var4.setScaleY(0.5f);
                    }
                } else {
                    z4 = false;
                }
                this.D2 = z4;
                c12 c12Var9 = this.R3;
                boolean z14 = c12Var9 != null && c12Var9.N();
                if (z14) {
                    h0();
                }
                hz1 hz1Var9 = this.B2;
                if (hz1Var9 != null) {
                    if (z14) {
                        hz1Var9.setVisibility(0);
                        this.B2.setTag(1);
                    }
                    this.B2.setTranslationX(0.0f);
                    this.B2.setAlpha(1.0f);
                    this.B2.setScaleX(1.0f);
                    this.B2.setScaleY(1.0f);
                }
            }
        }
        gz1Var = gz1Var2;
        z3 = false;
        if (this.n6) {
        }
    }

    public final void P0(boolean z) {
        Q0(z, false, true);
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
    public final void P1(ug7 ug7Var, pg7 pg7Var, boolean z) {
        float f;
        float f2;
        int i;
        vy1 vy1Var;
        CharSequence charSequence;
        CharSequence charSequence2;
        int i2;
        yz1 yz1Var;
        yz1 yz1Var2;
        vy1 vy1Var2;
        boolean z2;
        hz1 hz1Var;
        if (this.T3 == null && this.W3 == null && this.R2 != ug7Var) {
            c0();
            byte b = 1;
            boolean z3 = this.R2 != null;
            this.R2 = ug7Var;
            this.S2 = z;
            vy1 vy1Var3 = this.s2;
            y6c y6cVar = this.h2;
            ImageView imageView = this.T0;
            zy1 zy1Var = this.j2;
            a aVar = this.d1;
            if (ug7Var != null) {
                this.x8 = pg7Var != null ? pg7Var.j : ug7Var.k.invert_media;
                Z(false);
                this.x2.setOnClickListener(new tx1(this, (byte) 22));
                if (this.R2.w5()) {
                    long j = this.o5;
                    if (j > 0) {
                        this.x2.i(1, j, true);
                        this.x2.setLayoutParams(zdf.e(44, 44, 85));
                        this.x2.requestLayout();
                        vy1Var = vy1Var3;
                        this.x2.setOnLongClickListener(new r(this, ug7Var, pg7Var, b));
                        this.x2.setVisibility(0);
                        this.x2.setScaleX(0.1f);
                        this.x2.setScaleY(0.1f);
                        this.x2.setAlpha(0.0f);
                        this.x2.animate().alpha(1.0f).scaleX(1.0f).scaleY(1.0f).setDuration(150L).setInterpolator(i83.f).start();
                        k5 k5Var = this.V;
                        if (z) {
                            this.g0 = ep7.s1(k5Var.a).t1();
                            charSequence = this.R2.v;
                        } else {
                            this.g0 = ep7.s1(k5Var.a).H0();
                            charSequence = this.R2.z;
                        }
                        if (charSequence == null) {
                            yz1 yz1Var3 = this.I0;
                            TextPaint paint = yz1Var3 != null ? yz1Var3.getPaint() : null;
                            if (paint == null) {
                                paint = new TextPaint();
                                paint.setTextSize(cm.M(18.0f));
                            }
                            charSequence2 = r(this.R2.k.entities, charSequence, paint.getFontMetricsInt());
                        } else {
                            charSequence2 = "";
                        }
                        if (this.N2 == null && !z3) {
                            yz1 yz1Var4 = this.I0;
                            this.N2 = (yz1Var4 != null || yz1Var4.length() <= 0) ? null : this.I0.getText();
                            this.O2 = this.Q3;
                        }
                        ug7 ug7Var2 = this.R2;
                        TLRPC.MessageMedia messageMedia = ug7Var2.k.media;
                        this.Q3 = ((messageMedia instanceof TLRPC.TL_messageMediaWebPage) || !messageMedia.manual) && ((i2 = ug7Var2.D) == 0 || i2 == 19);
                        if (this.r3) {
                            bl1 bl1Var = new bl1(this, charSequence2, (byte) 28);
                            this.d0 = bl1Var;
                            cm.g3(bl1Var, 200L);
                        } else {
                            bl1 bl1Var2 = this.d0;
                            if (bl1Var2 != null) {
                                cm.r(bl1Var2);
                                this.d0 = null;
                            }
                            setFieldText(charSequence2);
                        }
                        yz1Var = this.I0;
                        if (yz1Var != null) {
                            yz1Var.requestFocus();
                        }
                        q1();
                        yz1Var2 = this.I0;
                        if (yz1Var2 != null) {
                            FrameLayout.LayoutParams layoutParams = (FrameLayout.LayoutParams) yz1Var2.getLayoutParams();
                            layoutParams.rightMargin = cm.M(4.0f);
                            this.I0.setLayoutParams(layoutParams);
                        }
                        vy1Var2 = this.i1;
                        if (vy1Var2 == null) {
                            FrameLayout.LayoutParams layoutParams2 = (FrameLayout.LayoutParams) vy1Var2.getLayoutParams();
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
                        y6cVar.setVisibility(8);
                        if (zy1Var != null) {
                            this.n2 = 0.0f;
                            zy1Var.setAlpha(0.0f);
                            zy1Var.setScaleX(0.5f);
                            zy1Var.setScaleY(0.5f);
                        }
                        vy1Var.setVisibility(8);
                        hz1Var = this.B2;
                        if (hz1Var != null) {
                            hz1Var.setVisibility(8);
                        }
                    }
                }
                vy1Var = vy1Var3;
                this.x2.i(1, 0L, true);
                this.x2.setLayoutParams(zdf.e(44, 44, 85));
                this.x2.requestLayout();
                this.x2.setOnLongClickListener(new r(this, ug7Var, pg7Var, b));
                this.x2.setVisibility(0);
                this.x2.setScaleX(0.1f);
                this.x2.setScaleY(0.1f);
                this.x2.setAlpha(0.0f);
                this.x2.animate().alpha(1.0f).scaleX(1.0f).scaleY(1.0f).setDuration(150L).setInterpolator(i83.f).start();
                k5 k5Var2 = this.V;
                if (z) {
                }
                if (charSequence == null) {
                }
                if (this.N2 == null) {
                    yz1 yz1Var42 = this.I0;
                    this.N2 = (yz1Var42 != null || yz1Var42.length() <= 0) ? null : this.I0.getText();
                    this.O2 = this.Q3;
                }
                ug7 ug7Var22 = this.R2;
                TLRPC.MessageMedia messageMedia2 = ug7Var22.k.media;
                this.Q3 = ((messageMedia2 instanceof TLRPC.TL_messageMediaWebPage) || !messageMedia2.manual) && ((i2 = ug7Var22.D) == 0 || i2 == 19);
                if (this.r3) {
                }
                yz1Var = this.I0;
                if (yz1Var != null) {
                }
                q1();
                yz1Var2 = this.I0;
                if (yz1Var2 != null) {
                }
                vy1Var2 = this.i1;
                if (vy1Var2 == null) {
                }
                getSendButtonInternal().setVisibility(8);
                setSlowModeButtonVisible(z2);
                imageView.setVisibility(8);
                aVar.setVisibility(8);
                y6cVar.setVisibility(8);
                if (zy1Var != null) {
                }
                vy1Var.setVisibility(8);
                hz1Var = this.B2;
                if (hz1Var != null) {
                }
            } else {
                bl1 bl1Var3 = this.d0;
                if (bl1Var3 != null) {
                    cm.r(bl1Var3);
                    this.d0 = null;
                }
                gz1 gz1Var = this.x2;
                if (gz1Var != null) {
                    gz1Var.setVisibility(8);
                }
                this.g0 = -1;
                this.R3.g();
                vy1Var3.setVisibility(0);
                imageView.setScaleX(0.1f);
                imageView.setScaleY(0.1f);
                imageView.setAlpha(0.0f);
                imageView.setVisibility(8);
                int i3 = this.K0;
                k12 k12Var = this.J0;
                if (i3 <= 0 || d()) {
                    getSendButtonInternal().setScaleX(0.1f);
                    getSendButtonInternal().setScaleY(0.1f);
                    getSendButtonInternal().setAlpha(0.0f);
                    getSendButtonInternal().setVisibility(8);
                    k12Var.setScaleX(0.1f);
                    k12Var.setScaleY(0.1f);
                    k12Var.setAlpha(0.0f);
                    setSlowModeButtonVisible(false);
                    f = 1.0f;
                    y6cVar.setScaleX(1.0f);
                    this.I = 1.0f;
                    t2();
                    y6cVar.setVisibility(0);
                    if (zy1Var != null) {
                        this.n2 = 1.0f;
                        zy1Var.setAlpha(1.0f);
                        zy1Var.setScaleX(1.0f);
                        zy1Var.setScaleY(1.0f);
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
                        k12Var.setScaleX(0.1f);
                        k12Var.setScaleY(0.1f);
                        f2 = 0.0f;
                        k12Var.setAlpha(0.0f);
                        setSlowModeButtonVisible(false);
                        i = 8;
                    } else {
                        f2 = 0.0f;
                        getSendButtonInternal().setScaleX(0.1f);
                        getSendButtonInternal().setScaleY(0.1f);
                        getSendButtonInternal().setAlpha(0.0f);
                        i = 8;
                        getSendButtonInternal().setVisibility(8);
                        k12Var.setScaleX(1.0f);
                        k12Var.setScaleY(1.0f);
                        k12Var.setAlpha(1.0f);
                        setSlowModeButtonVisible(true);
                    }
                    y6cVar.setScaleX(0.01f);
                    this.I = f2;
                    t2();
                    y6cVar.setVisibility(i);
                    if (zy1Var != null) {
                        this.n2 = f2;
                        zy1Var.setAlpha(f2);
                        zy1Var.setScaleX(0.5f);
                        zy1Var.setScaleY(0.5f);
                    }
                    aVar.setScaleX(0.1f);
                    aVar.setScaleY(0.1f);
                    aVar.setAlpha(f2);
                    aVar.setVisibility(i);
                    f = 1.0f;
                }
                h0();
                hz1 hz1Var2 = this.B2;
                if (hz1Var2 != null && hz1Var2.getTag() != null) {
                    this.B2.setScaleX(f);
                    this.B2.setScaleY(f);
                    this.B2.setAlpha(f);
                    this.B2.setVisibility(0);
                }
                zw1 zw1Var = this.H3;
                if (zw1Var != null) {
                    zw1Var.K5 = null;
                    zw1Var.b6 = null;
                    yg7 yg7Var = zw1Var.A5;
                    if (yg7Var != null) {
                        yg7Var.e(this.U, null, "", null, null, null);
                    }
                    this.P3 = null;
                    this.Q3 = true;
                    zw1Var.J6();
                }
                c0();
                yz1 yz1Var5 = this.I0;
                if (yz1Var5 != null) {
                    yz1Var5.setText(this.N2);
                    yz1 yz1Var6 = this.I0;
                    yz1Var6.setSelection(yz1Var6.length());
                }
                this.N2 = null;
                this.Q3 = this.O2;
                if (getVisibility() == 0) {
                    this.R3.A1();
                }
                A2(1);
            }
            z2(true);
            I2(true);
            x2();
            G2();
        }
    }

    public final boolean P2() {
        return this.B7 >= 0.999f && this.C7 >= 0.999f;
    }

    @Override // k4b
    public final void Q(int i, boolean z) {
        ug7 ug7Var;
        yz1 yz1Var;
        TLRPC.TL_replyKeyboardMarkup tL_replyKeyboardMarkup;
        boolean z2;
        int i2;
        int i3;
        hod hodVar;
        boolean z3 = false;
        if (this.J2 != 0) {
            this.D3 = i;
            this.E3 = z;
            this.r3 = i > 0;
            I();
            return;
        }
        if (i > cm.M(50.0f) && this.r3 && !cm.E) {
            if (z) {
                this.q3 = i;
                ep7.d1().edit().putInt("kbd_height_land3", this.q3).commit();
            } else {
                this.p3 = i;
                ep7.d1().edit().putInt("kbd_height", this.p3).commit();
            }
        }
        if (this.r3 && this.a1 && this.Y0 == null) {
            this.a1 = false;
        }
        boolean W0 = W0();
        l4b l4bVar = this.e2;
        zw1 zw1Var = this.H3;
        if (W0) {
            int i4 = z ? this.q3 : this.p3;
            if (zw1Var != null && zw1Var.getParentLayout() != null) {
                i4 -= ((ActionBarLayout) zw1Var.getParentLayout()).t(false);
            }
            if (this.X2 == 1) {
                p02 p02Var = this.z2;
                if (!p02Var.f) {
                    i4 = Math.min(p02Var.getKeyboardHeight(), i4);
                }
            }
            int i5 = this.X2;
            View view = i5 == 0 ? this.Y0 : i5 == 1 ? this.z2 : null;
            p02 p02Var2 = this.z2;
            if (p02Var2 != null) {
                p02Var2.setPanelHeight(i4);
                hod hodVar2 = this.U8;
                if (hodVar2 != null && i4 > 0 && this.X2 == 1) {
                    ((kod) hodVar2).h(i4);
                }
            }
            if (view != null) {
                FrameLayout.LayoutParams layoutParams = (FrameLayout.LayoutParams) view.getLayoutParams();
                if (!this.s4 && !this.r4 && (((i2 = layoutParams.width) != (i3 = cm.q.x) || layoutParams.height != i4) && ((hodVar = this.U8) == null || i2 != -1 || layoutParams.height != -1))) {
                    if (hodVar == null) {
                        layoutParams.width = i3;
                        layoutParams.height = i4;
                        view.setLayoutParams(layoutParams);
                    }
                    if (l4bVar != null) {
                        int i6 = this.s3;
                        this.s3 = layoutParams.height;
                        l4bVar.requestLayout();
                        n1();
                        if (this.a3 && !this.r3 && i6 != this.s3 && w1()) {
                            AnimatorSet animatorSet = new AnimatorSet();
                            this.Z0 = animatorSet;
                            if (this.U8 != null) {
                                animatorSet.playTogether(ValueAnimator.ofFloat(this.s3 - i6, 0.0f));
                            } else {
                                animatorSet.playTogether(ObjectAnimator.ofFloat(view, (Property<View, Float>) View.TRANSLATION_Y, this.s3 - i6, 0.0f));
                            }
                            this.Z0.setInterpolator(kb.w);
                            this.Z0.setDuration(250L);
                            this.Z0.addListener(new ty1(this, z3 ? 1 : 0));
                            cm.g3(this.P4, 50L);
                            this.C4.d();
                            requestLayout();
                        }
                    }
                }
            }
        }
        if (this.D3 == i && this.E3 == z) {
            n1();
            return;
        }
        this.D3 = i;
        this.E3 = z;
        boolean z4 = this.r3;
        this.r3 = i > 0;
        I();
        if (this.r3 && W0() && this.t4 == null) {
            k2(0, this.X2, true, true);
        } else if (!this.r3 && !W0() && (ug7Var = this.e3) != null && this.L3 != ug7Var && !M0() && !A() && !org.telegram.ui.ActionBar.e.hasSheets(zw1Var) && (((yz1Var = this.I0) == null || TextUtils.isEmpty(yz1Var.getText())) && (tL_replyKeyboardMarkup = this.f3) != null && !tL_replyKeyboardMarkup.rows.isEmpty())) {
            kb kbVar = l4bVar.L;
            if (kbVar.f) {
                kbVar.j();
            } else {
                kbVar.v = true;
            }
            k2(1, 1, false, true);
        }
        if (this.s3 != 0 && !(z2 = this.r3) && z2 != z4 && !W0()) {
            this.s3 = 0;
            l4bVar.requestLayout();
        }
        if (this.r3 && this.c4) {
            this.c4 = false;
            if (this.h4) {
                this.h4 = false;
                this.z2.setButtons(this.f3);
            }
            cm.r(this.j4);
        }
        n1();
    }

    public final boolean Q0(boolean z, boolean z2, boolean z3) {
        TLRPC.TL_replyKeyboardMarkup tL_replyKeyboardMarkup;
        if (W0()) {
            if (this.X2 == 1 && (tL_replyKeyboardMarkup = this.f3) != null && z && this.e3 != null) {
                if (!tL_replyKeyboardMarkup.is_persistent) {
                    ep7.s1(this.U).d4.edit().putInt("closed_botkeyboard_" + getTopicKeyString(), this.e3.f1()).apply();
                }
            }
            if ((z && this.J2 != 0) || z2) {
                b2(0, true);
                s02 s02Var = this.Y0;
                if (s02Var != null) {
                    s02Var.r(true);
                }
                yz1 yz1Var = this.I0;
                if (yz1Var != null) {
                    yz1Var.requestFocus();
                }
                c2(false, true, false, true);
                if (this.q4) {
                    P(true);
                    return true;
                }
            } else {
                if (this.J2 == 0) {
                    if (this.r4) {
                        c2(false, true, false, true);
                        return true;
                    }
                    k2(0, 0, true, z3 && !z);
                    return true;
                }
                b2(0, false);
                this.Y0.r(false);
                yz1 yz1Var2 = this.I0;
                if (yz1Var2 != null) {
                    yz1Var2.requestFocus();
                }
            }
            return true;
        }
        return false;
    }

    public final void Q1(boolean z, boolean z2) {
        p12 p12Var;
        yz1 yz1Var;
        vy1 vy1Var;
        xy1 xy1Var = this.U0;
        if (xy1Var != null) {
            if (this.o3 || ((vy1Var = this.i1) != null && vy1Var.getVisibility() == 0)) {
                this.h = 0.0f;
                this.n = 0.0f;
                y2();
                z2 = false;
            }
            p12 p12Var2 = p12.f;
            p12 p12Var3 = p12.e;
            if (!z || this.X2 != 0) {
                s02 s02Var = this.Y0;
                int i = s02Var == null ? ep7.d1().getInt("selected_page", 0) : s02Var.getCurrentPage();
                p12Var = (i == 0 || !((this.B3 || this.C3) && ((yz1Var = this.I0) == null || TextUtils.isEmpty(yz1Var.getText())))) ? p12Var3 : i == 1 ? p12.c : p12Var2;
            } else if (!this.D0) {
                return;
            } else {
                p12Var = p12.d;
            }
            if (!this.D0 && p12Var == p12Var3) {
                p12Var3 = p12Var2;
            } else if (this.b || p12Var == p12Var3) {
                p12Var3 = p12Var;
            }
            xy1Var.j(p12Var3, z2);
            if (p12Var3 == p12Var2 && this.Y0 == null) {
                l47.d0(this.U).Y0(true, true, false, 0);
                ArrayList arrayList = ep7.s1(this.U).D3;
                int min = Math.min(10, arrayList.size());
                for (int i2 = 0; i2 < min; i2++) {
                    m14.k((CharSequence) arrayList.get(i2));
                }
            }
        }
    }

    public final float Q2() {
        return this.n8 ? i83.g.getInterpolation(Math.min(1.0f, (1.0f - this.E7) * 1.6f)) : Math.min(1.0f, (1.0f - this.E7) * 3.0f);
    }

    public final void R() {
        if (this.Y0 != null) {
            Point point = cm.q;
            int i = point.x > point.y ? this.q3 : this.p3;
            int M = ((((this.g2 - cm.m) - cm.n) - cm.M(6.0f)) - org.telegram.ui.ActionBar.a.getCurrentActionBarHeight()) - getHeight();
            if (this.J2 == 2) {
                M = Math.min(M, cm.M(175.0f) + i);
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
                uz1 uz1Var = this.l4;
                if (i2 > M) {
                    ox1 ox1Var = new ox1(this, (byte) 28);
                    this.Y0.setLayerType(2, null);
                    if (this.w) {
                        this.x = ox1Var;
                    } else {
                        AnimatorSet animatorSet2 = new AnimatorSet();
                        hod hodVar = this.U8;
                        int i3 = this.v4 - i;
                        if (hodVar != null) {
                            animatorSet2.playTogether(ValueAnimator.ofInt(-i3), ValueAnimator.ofInt(-(this.v4 - i)));
                        } else {
                            animatorSet2.playTogether(ObjectAnimator.ofInt(this, uz1Var, -i3), ObjectAnimator.ofInt(this.Y0, uz1Var, -(this.v4 - i)));
                            ((ObjectAnimator) animatorSet2.getChildAnimations().get(0)).addUpdateListener(new qx1(this, (byte) 9));
                        }
                        animatorSet2.setDuration(300L);
                        animatorSet2.setInterpolator(i83.f);
                        animatorSet2.addListener(new v5((Object) this, (Object) ox1Var, (byte) 12));
                        this.t4 = animatorSet2;
                        animatorSet2.start();
                    }
                } else {
                    if (this.U8 == null) {
                        this.Y0.getLayoutParams().height = this.v4;
                    }
                    this.e2.requestLayout();
                    yz1 yz1Var = this.I0;
                    if (yz1Var != null) {
                        int selectionStart = yz1Var.getSelectionStart();
                        int selectionEnd = this.I0.getSelectionEnd();
                        yz1 yz1Var2 = this.I0;
                        yz1Var2.setText(yz1Var2.getText());
                        this.I0.setSelection(selectionStart, selectionEnd);
                    }
                    AnimatorSet animatorSet3 = new AnimatorSet();
                    hod hodVar2 = this.U8;
                    int i4 = this.v4 - i;
                    if (hodVar2 != null) {
                        animatorSet3.playTogether(ValueAnimator.ofInt(-i4), ValueAnimator.ofInt(-(this.v4 - i)));
                    } else {
                        animatorSet3.playTogether(ObjectAnimator.ofInt(this, uz1Var, -i4), ObjectAnimator.ofInt(this.Y0, uz1Var, -(this.v4 - i)));
                        ((ObjectAnimator) animatorSet3.getChildAnimations().get(0)).addUpdateListener(new qx1(this, (byte) 10));
                    }
                    animatorSet3.setDuration(300L);
                    animatorSet3.setInterpolator(i83.f);
                    animatorSet3.addListener(new ty1(this, b));
                    this.t4 = animatorSet3;
                    this.Y0.setLayerType(2, null);
                    animatorSet3.start();
                }
                hod hodVar3 = this.U8;
                if (hodVar3 != null) {
                    ((kod) hodVar3).h(M);
                }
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
    public final void R0(boolean z) {
        ArrayList arrayList;
        int i;
        yz1 yz1Var;
        ArrayList arrayList2;
        long j;
        AnimatorSet animatorSet;
        long j2;
        AnimatorSet animatorSet2;
        dr0 dr0Var;
        char c;
        AnimatorSet animatorSet3 = this.m3;
        if (animatorSet3 == null || !animatorSet3.isRunning()) {
            if (this.M1) {
                X1(true);
            }
            this.U3 = null;
            this.T3 = null;
            this.V3 = null;
            this.W3 = null;
            jz1 jz1Var = this.j1;
            if (jz1Var != null) {
                jz1Var.a(true);
            }
            ez1 ez1Var = this.f1;
            if (ez1Var != null) {
                ez1Var.setVisibility(0);
            }
            uy1 uy1Var = this.U4;
            uy1 uy1Var2 = this.Q4;
            uy1 uy1Var3 = this.S4;
            Property property = View.SCALE_Y;
            Property property2 = View.SCALE_X;
            xy1 xy1Var = this.U0;
            Property property3 = View.ALPHA;
            zy1 zy1Var = this.j2;
            if (z) {
                if (zy1Var != null) {
                    this.n2 = 0.0f;
                    zy1Var.setAlpha(0.0f);
                    zy1Var.setScaleX(0.0f);
                    zy1Var.setScaleY(0.0f);
                }
                this.n = 0.0f;
                this.h = 0.0f;
                y2();
                this.m3 = new AnimatorSet();
                ArrayList arrayList3 = new ArrayList();
                arrayList3.add(ObjectAnimator.ofFloat(xy1Var, uy1Var3, this.E0 ? 0.5f : 1.0f));
                arrayList3.add(ObjectAnimator.ofFloat(xy1Var, uy1Var2, 1.0f));
                arrayList3.add(ObjectAnimator.ofFloat(this.k1, (Property<ei9, Float>) property3, 0.0f));
                arrayList3.add(ObjectAnimator.ofFloat(this.k1, (Property<ei9, Float>) property2, 0.0f));
                arrayList3.add(ObjectAnimator.ofFloat(this.k1, (Property<ei9, Float>) property, 0.0f));
                arrayList3.add(ObjectAnimator.ofFloat(this.i1, (Property<vy1, Float>) property3, 0.0f));
                if (zy1Var != null) {
                    ViewPropertyAnimator viewPropertyAnimator = this.i2;
                    if (viewPropertyAnimator != null) {
                        viewPropertyAnimator.cancel();
                        this.i2 = null;
                    }
                    this.n2 = 1.0f;
                    arrayList3.add(ObjectAnimator.ofFloat(zy1Var, (Property<zy1, Float>) property3, 1.0f));
                    arrayList3.add(ObjectAnimator.ofFloat(zy1Var, (Property<zy1, Float>) property2, 1.0f));
                    arrayList3.add(ObjectAnimator.ofFloat(zy1Var, (Property<zy1, Float>) property, 1.0f));
                }
                arrayList3.add(ObjectAnimator.ofFloat(this.I0, (Property<yz1, Float>) property3, 1.0f));
                arrayList3.add(ObjectAnimator.ofFloat(this.I0, uy1Var, 0.0f));
                l lVar = this.G2;
                if (lVar != null) {
                    arrayList3.add(ObjectAnimator.ofFloat(lVar, (Property<l, Float>) property3, 0.0f));
                    this.G2.h();
                }
                this.m3.playTogether(arrayList3);
                dr0 dr0Var2 = this.p0;
                if (dr0Var2 != null) {
                    dr0Var2.setAlpha(0.0f);
                    this.p0.setScaleY(0.0f);
                    this.p0.setScaleX(0.0f);
                    this.m3.playTogether(ObjectAnimator.ofFloat(this.p0, (Property<dr0, Float>) property3, 1.0f), ObjectAnimator.ofFloat(this.p0, (Property<dr0, Float>) property2, 1.0f), ObjectAnimator.ofFloat(this.p0, (Property<dr0, Float>) property, 1.0f));
                }
                this.m3.setDuration(150L);
                this.m3.addListener(new ty1(this, (byte) 4));
            } else {
                boolean z2 = this.C5;
                ei9 ei9Var = this.k1;
                if (ei9Var != null && !z2) {
                    ei9Var.d();
                }
                AnimatorSet animatorSet4 = new AnimatorSet();
                ArrayList arrayList4 = new ArrayList();
                boolean z3 = this.g1;
                long j3 = 600;
                Property property4 = View.TRANSLATION_X;
                if (z3) {
                    arrayList4.add(ObjectAnimator.ofFloat(this.j1, (Property<jz1, Float>) property3, 0.0f));
                    arrayList4.add(ObjectAnimator.ofFloat(this.j1, (Property<jz1, Float>) property4, -cm.M(20.0f)));
                    arrayList4.add(ObjectAnimator.ofFloat(this.I0, uy1Var, 0.0f));
                    l lVar2 = this.G2;
                    if (lVar2 != null) {
                        arrayList4.add(ObjectAnimator.ofFloat(lVar2, (Property<l, Float>) property3, 0.0f));
                        this.G2.h();
                    }
                    animatorSet4.playTogether(arrayList4);
                    float f = this.s;
                    yz1 yz1Var2 = this.I0;
                    if (f == 1.0f) {
                        animatorSet4.playTogether(ObjectAnimator.ofFloat(yz1Var2, (Property<yz1, Float>) property3, 1.0f));
                    } else {
                        ObjectAnimator ofFloat = ObjectAnimator.ofFloat(yz1Var2, (Property<yz1, Float>) property3, 1.0f);
                        ofFloat.setStartDelay(750L);
                        ofFloat.setDuration(200L);
                        animatorSet4.playTogether(ofFloat);
                    }
                } else {
                    yz1 yz1Var3 = this.I0;
                    if (yz1Var3 == null || this.s != 1.0f || z2) {
                        this.K = 0.0f;
                        C2();
                        if (z2 && (yz1Var = this.I0) != null) {
                            yz1Var.setAlpha(0.0f);
                        }
                        ObjectAnimator ofFloat2 = ObjectAnimator.ofFloat(this.I0, (Property<yz1, Float>) property3, 1.0f);
                        arrayList = arrayList4;
                        ofFloat2.setStartDelay(z2 ? 600L : 750L);
                        ofFloat2.setDuration(z2 ? 360L : 200L);
                        if (z2) {
                            ofFloat2.setInterpolator(i83.g);
                        }
                        i = 1;
                        animatorSet4.playTogether(ofFloat2);
                    } else {
                        yz1Var3.setAlpha(1.0f);
                        this.K = 0.0f;
                        C2();
                        arrayList = arrayList4;
                        i = 1;
                    }
                    if (z2) {
                        arrayList2 = arrayList;
                    } else {
                        vl9 vl9Var = this.l1;
                        float[] fArr = new float[i];
                        fArr[0] = 0.0f;
                        ObjectAnimator ofFloat3 = ObjectAnimator.ofFloat(vl9Var, (Property<vl9, Float>) property3, fArr);
                        arrayList2 = arrayList;
                        arrayList2.add(ofFloat3);
                        vl9 vl9Var2 = this.l1;
                        float[] fArr2 = new float[i];
                        fArr2[0] = -cm.M(20.0f);
                        arrayList2.add(ObjectAnimator.ofFloat(vl9Var2, (Property<vl9, Float>) property4, fArr2));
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
                    this.N8 = Math.max(this.N8, SystemClock.uptimeMillis() + 270);
                    if (zy1Var != null) {
                        ViewPropertyAnimator viewPropertyAnimator2 = this.i2;
                        if (viewPropertyAnimator2 != null) {
                            viewPropertyAnimator2.cancel();
                            this.i2 = null;
                        }
                        this.n2 = 0.0f;
                        zy1Var.setAlpha(0.0f);
                    }
                    t2();
                    j = 260;
                    cm.g3(new ox1(this, (byte) 8), 260L);
                } else {
                    j = 260;
                    if (zy1Var != null) {
                        ViewPropertyAnimator viewPropertyAnimator3 = this.i2;
                        if (viewPropertyAnimator3 != null) {
                            viewPropertyAnimator3.cancel();
                            this.i2 = null;
                        }
                        this.n2 = 0.0f;
                        zy1Var.setAlpha(0.0f);
                        zy1Var.setScaleX(0.0f);
                        zy1Var.setScaleY(0.0f);
                        animatorSet = new AnimatorSet();
                        this.n2 = 1.0f;
                        j2 = 260;
                        animatorSet.playTogether(ObjectAnimator.ofFloat(zy1Var, (Property<zy1, Float>) property3, 1.0f), ObjectAnimator.ofFloat(zy1Var, (Property<zy1, Float>) property2, 1.0f), ObjectAnimator.ofFloat(zy1Var, (Property<zy1, Float>) property, 1.0f));
                        animatorSet.setDuration(150L);
                        this.n = 0.0f;
                        this.h = !z2 ? 0.6f : 0.0f;
                        y2();
                        AnimatorSet animatorSet5 = new AnimatorSet();
                        float f2 = z2 ? 0.6f : 0.0f;
                        animatorSet2 = animatorSet;
                        animatorSet5.playTogether(ObjectAnimator.ofFloat(this.k1, (Property<ei9, Float>) property3, 0.0f), ObjectAnimator.ofFloat(this.k1, (Property<ei9, Float>) property2, f2), ObjectAnimator.ofFloat(this.k1, (Property<ei9, Float>) property, f2), ObjectAnimator.ofFloat(xy1Var, uy1Var3, !this.E0 ? 0.5f : 1.0f), ObjectAnimator.ofFloat(xy1Var, uy1Var2, 1.0f));
                        dr0Var = this.p0;
                        if (dr0Var != null) {
                            dr0Var.setAlpha(0.0f);
                            this.p0.setScaleY(0.0f);
                            this.p0.setScaleX(0.0f);
                            animatorSet5.playTogether(ObjectAnimator.ofFloat(this.p0, (Property<dr0, Float>) property3, 1.0f), ObjectAnimator.ofFloat(this.p0, (Property<dr0, Float>) property2, 1.0f), ObjectAnimator.ofFloat(this.p0, (Property<dr0, Float>) property, 1.0f));
                        }
                        animatorSet5.setDuration(!z2 ? j2 : 150L);
                        if (z2) {
                            animatorSet5.setInterpolator(i83.g);
                            j3 = 0;
                        }
                        animatorSet5.setStartDelay(j3);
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
                }
                j2 = j;
                animatorSet = null;
                this.n = 0.0f;
                this.h = !z2 ? 0.6f : 0.0f;
                y2();
                AnimatorSet animatorSet52 = new AnimatorSet();
                if (z2) {
                }
                animatorSet2 = animatorSet;
                animatorSet52.playTogether(ObjectAnimator.ofFloat(this.k1, (Property<ei9, Float>) property3, 0.0f), ObjectAnimator.ofFloat(this.k1, (Property<ei9, Float>) property2, f2), ObjectAnimator.ofFloat(this.k1, (Property<ei9, Float>) property, f2), ObjectAnimator.ofFloat(xy1Var, uy1Var3, !this.E0 ? 0.5f : 1.0f), ObjectAnimator.ofFloat(xy1Var, uy1Var2, 1.0f));
                dr0Var = this.p0;
                if (dr0Var != null) {
                }
                animatorSet52.setDuration(!z2 ? j2 : 150L);
                if (z2) {
                }
                animatorSet52.setStartDelay(j3);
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

    public final void R1() {
        AccessibilityManager accessibilityManager = (AccessibilityManager) this.G3.getSystemService("accessibility");
        if (this.I0 == null || accessibilityManager.isTouchExplorationEnabled()) {
            return;
        }
        try {
            this.I0.requestFocus();
        } catch (Exception e) {
            pj4.g(e, true);
        }
    }

    public final void R2(Canvas canvas, RectF rectF, float f, float f2) {
        int L0 = L0(j6c.Je);
        Paint paint = this.T7;
        paint.setColor(L0);
        int i = (int) (f2 * 255.0f);
        paint.setAlpha(i);
        float min = Math.min(rectF.width(), rectF.height()) / 2.0f;
        canvas.drawRoundRect(rectF, min, min, paint);
        Drawable drawable = this.W7;
        if (drawable == null) {
            drawable = getResources().getDrawable(R.drawable.send_plane_24).mutate();
            this.W7 = drawable;
        }
        drawable.setColorFilter(new PorterDuffColorFilter(-1, PorterDuff.Mode.SRC_IN));
        float intrinsicWidth = (this.W7.getIntrinsicWidth() * f) / 2.0f;
        float intrinsicHeight = (this.W7.getIntrinsicHeight() * f) / 2.0f;
        this.W7.setBounds((int) (rectF.centerX() - intrinsicWidth), (int) (rectF.centerY() - intrinsicHeight), (int) (rectF.centerX() + intrinsicWidth), (int) (rectF.centerY() + intrinsicHeight));
        this.W7.setAlpha(i);
        this.W7.draw(canvas);
    }

    public final void S() {
        this.b9 = D(true);
        s0();
        float D = D(false);
        if (this.a9 != D) {
            this.a9 = D;
            h1(D);
        }
    }

    public final void S0() {
        C1();
        this.U3 = null;
        this.T3 = null;
        this.V3 = null;
        this.W3 = null;
        jz1 jz1Var = this.j1;
        if (jz1Var != null) {
            jz1Var.a(true);
        }
        vl9 vl9Var = this.l1;
        if (vl9Var != null) {
            vl9Var.setAlpha(1.0f);
            this.l1.setTranslationX(0.0f);
        }
        jz1 jz1Var2 = this.j1;
        if (jz1Var2 != null) {
            jz1Var2.setAlpha(1.0f);
            this.j1.setTranslationX(0.0f);
        }
        yz1 yz1Var = this.I0;
        if (yz1Var != null) {
            yz1Var.setAlpha(1.0f);
            this.K = 0.0f;
            C2();
            this.I0.requestFocus();
        }
        vy1 vy1Var = this.i1;
        if (vy1Var != null) {
            vy1Var.setVisibility(8);
        }
        a1();
    }

    public final void S1(CharSequence charSequence, boolean z) {
        yz1 yz1Var = this.I0;
        if (yz1Var != null) {
            this.J3 = true;
            yz1Var.setText(charSequence);
            this.I0.g(true);
            yz1 yz1Var2 = this.I0;
            yz1Var2.setSelection(yz1Var2.getText().length());
            this.J3 = false;
            c12 c12Var = this.R3;
            if (c12Var != null) {
                c12Var.C0(this.I0.getText(), true, z);
            }
        }
    }

    public final void S2(Canvas canvas, float f, float f2) {
        float f3;
        if (this.l8 == null) {
            bi9 bi9Var = new bi9(R.raw.chat_audio_record_delete_outline, cm.M(28.0f), cm.M(28.0f), false, null);
            this.l8 = bi9Var;
            bi9Var.F(true);
            this.l8.setCallback(this);
        }
        this.l8.setColorFilter(new PorterDuffColorFilter(L0(j6c.Pf), PorterDuff.Mode.SRC_IN));
        if (this.n8) {
            long uptimeMillis = SystemClock.uptimeMillis() - this.m8;
            f3 = (uptimeMillis < 130 ? i83.g.getInterpolation(uptimeMillis / 130.0f) * 8.0f : uptimeMillis < 1000 ? ny6.b(uptimeMillis - 130, 22.0f, 870.0f, 8.0f) : Math.min(52.0f, (((uptimeMillis - 1000) * 22.0f) / 250.0f) + 30.0f)) / 52.0f;
        } else {
            f3 = 0.0f;
        }
        this.l8.P(false, f3);
        float M = cm.M(28.0f) * f2;
        bi9 bi9Var2 = this.l8;
        RectF rectF = this.Q7;
        float f4 = M / 2.0f;
        bi9Var2.setBounds((int) (rectF.centerX() - f4), (int) (rectF.centerY() - f4), (int) (rectF.centerX() + f4), (int) (rectF.centerY() + f4));
        this.l8.setAlpha((int) (f * 255.0f));
        this.l8.draw(canvas);
        if (f3 <= 0.0f || f3 >= 1.0f) {
            return;
        }
        invalidate();
    }

    public final void T() {
        float f = this.X8.e;
        if (this.y2 != null) {
            float measuredHeight = getMeasuredHeight() - this.W8.f;
            this.y2.setTranslationY(measuredHeight - (r4.getMeasuredHeight() * f));
            this.y2.setVisibility(f > 0.0f ? 0 : 8);
        }
        boolean z = f > 0.0f;
        if (this.h7 != z) {
            vy1 vy1Var = this.r2;
            FrameLayout.LayoutParams layoutParams = (FrameLayout.LayoutParams) vy1Var.getLayoutParams();
            int i = z ? this.y2.getLayoutParams().height : 0;
            layoutParams.topMargin = i;
            layoutParams.topMargin = cm.M(9.0f) + i;
            vy1Var.setLayoutParams(layoutParams);
            this.h7 = z;
            setMinimumHeight(cm.M(44.0f) + (z ? this.y2.getLayoutParams().height : 0));
            if (this.r4) {
                if (this.J2 == 0) {
                    c2(false, true, false, true);
                } else {
                    R();
                }
            }
        }
    }

    public void T0(boolean z) {
        if (this.y2 == null || !this.X3) {
            return;
        }
        iy1 iy1Var = this.c0;
        if (iy1Var != null) {
            cm.r(iy1Var);
        }
        this.X3 = false;
        this.Y3 = false;
        if (this.Z3) {
            this.X8.a(false, z);
        }
    }

    public final void T1(boolean z, boolean z2) {
        this.z3 = z;
        P(z2);
    }

    public final void T2(float f, long j, long j2) {
        ValueAnimator valueAnimator = this.a8;
        if (valueAnimator != null) {
            valueAnimator.cancel();
        }
        ValueAnimator ofFloat = ValueAnimator.ofFloat(this.Z7, f);
        this.a8 = ofFloat;
        ofFloat.addUpdateListener(new qx1(this, (byte) 1));
        this.a8.setStartDelay(j);
        this.a8.setDuration(j2);
        this.a8.setInterpolator(i83.h);
        this.a8.start();
    }

    public final void U() {
        zw1 zw1Var = this.H3;
        if (zw1Var != null) {
            l47.d0(this.U).U1(zw1Var.a(), zw1Var.T5(zw1Var.I5), "", null, null, null, null, 0L, false, true, null);
        }
        setRichDraftPreview(null);
    }

    /* JADX WARN: Code restructure failed: missing block: B:12:0x0041, code lost:
    
        if ((r3.getLineRight(0) + r0) >= ((r5.getWidth() - r5.getPaddingLeft()) - r5.getPaddingRight())) goto L16;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final boolean U0() {
        yz1 yz1Var = this.I0;
        if (yz1Var != null) {
            if (TextUtils.isEmpty(yz1Var.getCaption())) {
                yz1 yz1Var2 = this.I0;
                int M = cm.M(44.0f);
                Layout layout = yz1Var2.getLayout();
                if (layout != null) {
                    if (layout.getLineCount() > 0) {
                        if (layout.getLineCount() <= 1) {
                        }
                    }
                }
            }
        }
        return on6.a0;
    }

    public void U1(float f, float f2, float f3, boolean z) {
        int M;
        float f4 = 1.0f - f3;
        float f5 = f * f4;
        float f6 = f2 * f4;
        this.r = (f3 * 0.5f) + 0.5f;
        this.s = f3;
        y2();
        float f7 = -f5;
        this.U0.setTranslationX(f7);
        if (this.I0 == null) {
            M = 0;
        } else {
            int M2 = cm.M(40.0f);
            zoa zoaVar = this.t0;
            M = M2 + ((zoaVar == null || zoaVar.getVisibility() != 0) ? 0 : cm.M(18.0f));
        }
        this.L = f7 - (M * f4);
        ei9 ei9Var = this.k1;
        if (ei9Var != null) {
            ei9Var.setTranslationX(f7);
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
        vy1 vy1Var = this.s2;
        vy1Var.setTranslationX(f6);
        this.C1 = f3;
        vy1Var.setAlpha((1.0f - this.B1) * f3);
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
        t2();
        C2();
        float f8 = f5 * f4;
        if (this.M != f8) {
            this.M = f8;
            vl9 vl9Var = this.l1;
            if (vl9Var != null) {
                vl9Var.setTranslationX(f8);
                this.l1.invalidate();
            }
        }
        if (this.I0 != null) {
            float U1 = cm.U1(0.88f, 1.0f, f3);
            this.I0.setPivotX(0.0f);
            this.I0.setPivotY(r9.getMeasuredHeight() / 2.0f);
            this.I0.setScaleX(U1);
            this.I0.setScaleY(U1);
            this.I0.setHintRightOffset(cm.X1(f3, cm.M(60.0f), 0));
        }
    }

    public final void U2() {
        xy1 xy1Var = this.U0;
        if (xy1Var != null && xy1Var.getAlpha() != 1.0f) {
            xy1Var.setAlpha(1.0f);
        }
        g3(false);
        if (j9 != 0.0f) {
            j9 = 0.0f;
            O2();
        }
        this.y7 = false;
        this.z7 = false;
        this.D7 = 0.0f;
        this.C7 = 0.0f;
        this.B7 = 0.0f;
        this.A7 = 0.0f;
        this.Z7 = 0.0f;
        Z2();
        this.n8 = false;
        ei9 ei9Var = this.k1;
        if (ei9Var != null) {
            ei9Var.setAlpha(1.0f);
        }
        ValueAnimator valueAnimator = this.a8;
        if (valueAnimator != null) {
            valueAnimator.cancel();
        }
        this.E7 = 1.0f;
        dd2 H0 = H0();
        if (H0 != null) {
            H0.setInputBubbleExtraAlpha(1.0f);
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
        gz1 gz1Var = this.N0;
        if (gz1Var != null) {
            gz1Var.invalidate();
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
        post(new ox1(this, (byte) 10));
    }

    public final void V() {
        cm.w1(this.I0);
    }

    public final boolean V0() {
        return this.R2 != null;
    }

    public final void V2() {
        if (!i3() || this.G2 == null) {
            return;
        }
        ValueAnimator valueAnimator = this.X7;
        if (valueAnimator != null) {
            valueAnimator.cancel();
        }
        l lVar = this.G2;
        ValueAnimator ofFloat = ValueAnimator.ofFloat(lVar.getAlpha(), 0.0f);
        this.X7 = ofFloat;
        ofFloat.addUpdateListener(new jl(lVar, (byte) 1));
        this.X7.setDuration(120L);
        this.X7.setInterpolator(i83.h);
        this.X7.start();
    }

    public final void W() {
        if (this.p2 != null) {
            return;
        }
        zy1 zy1Var = new zy1(this, getContext(), (byte) 2);
        this.p2 = zy1Var;
        xq9 xq9Var = new xq9(getContext());
        this.M2 = xq9Var;
        zy1Var.setImageDrawable(xq9Var);
        xq9 xq9Var2 = this.M2;
        int i = j6c.Fl;
        PorterDuff.Mode mode = PorterDuff.Mode.MULTIPLY;
        f6c f6cVar = this.N4;
        m7c.x(this, xq9Var2, i, f6cVar, mode);
        this.M2.a(R.drawable.input_bot2, false);
        this.p2.setScaleType(ImageView.ScaleType.CENTER);
        zy1 zy1Var2 = this.p2;
        int i2 = j6c.c6;
        m7c.R(zy1Var2, j6c.c0(L0(i2), 1, -1), null, m7c.M(i2), f6cVar);
        this.p2.setVisibility(8);
        cm.W3(this.p2, false, 0.1f, true, false);
        this.h2.addView(this.p2, 0, zdf.o(44, 44));
        this.p2.setOnClickListener(new tx1(this, (byte) 19));
    }

    public final boolean W0() {
        return this.a1 || this.b1;
    }

    public final void W1(boolean z) {
        int i;
        if (this.f9 == z) {
            return;
        }
        this.f9 = z;
        this.j2.setVisibility(z ? 8 : 0);
        if (z) {
            cm.E2(this.A2);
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
            B1();
            this.g0 = -1;
            NumberTextView numberTextView = this.f0;
            if (numberTextView != null) {
                numberTextView.setVisibility(8);
            }
        }
        A2(this.l7);
        P(false);
    }

    public final boolean W2(boolean z) {
        a aVar;
        dd2 H0 = H0();
        if (H0 == null || H0.r == null || (aVar = this.d1) == null || !(aVar.getParent() instanceof View)) {
            return false;
        }
        int[] iArr = this.U7;
        getLocationInWindow(iArr);
        RectF rectF = this.O7;
        int[] iArr2 = this.V7;
        if (z) {
            H0.getLocationInWindow(iArr2);
            rectF.set(H0.r.W.m);
            rectF.offset(iArr2[0] - iArr[0], iArr2[1] - iArr[1]);
        }
        ((View) aVar.getParent()).getLocationInWindow(iArr2);
        float width = (aVar.getWidth() / 2.0f) + aVar.getLeft() + (iArr2[0] - iArr[0]);
        int i = iArr2[1];
        int i2 = iArr[1];
        aVar.getTop();
        aVar.getHeight();
        float centerY = rectF.centerY();
        float M = rectF.left + cm.M(24.0f);
        ei9 ei9Var = this.k1;
        if (ei9Var != null && ei9Var.getWidth() > 0 && (this.k1.getParent() instanceof View)) {
            ((View) this.k1.getParent()).getLocationInWindow(iArr2);
            M = (this.k1.getWidth() / 2.0f) + this.k1.getLeft() + (iArr2[0] - iArr[0]);
        }
        float M2 = cm.M(14.0f);
        this.Q7.set(M - M2, centerY - M2, M + M2, M2 + centerY);
        this.R7.set(rectF.left, rectF.top, cm.M(22.0f) + width, rectF.bottom);
        this.S7.set(width - cm.M(19.0f), centerY - cm.M(19.0f), width + cm.M(19.0f), centerY + cm.M(19.0f));
        return true;
    }

    public final void X() {
        if (this.p0 == null) {
            dr0 dr0Var = new dr0(getContext());
            this.p0 = dr0Var;
            dr0Var.setOnClickListener(new tx1(this, (byte) 10));
            this.q2.addView(this.p0, zdf.d(-2, 32.0f, 83, 8.0f, 6.0f, 8.0f, 6.0f));
            cm.W3(this.p0, false, 1.0f, true, false);
            dr0 dr0Var2 = this.p0;
            if (!dr0Var2.f) {
                dr0Var2.f = true;
                dr0Var2.h = 1.0f;
                dr0Var2.requestLayout();
                dr0Var2.invalidate();
            }
        }
    }

    public final boolean X0(View view) {
        return view == this.z2 || view == this.Y0;
    }

    public final void X1(boolean z) {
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
                ofFloat.addUpdateListener(new qx1(this, (byte) 7));
                this.S1.setDuration(200L);
                this.S1.setInterpolator(i83.g);
                this.S1.start();
                return;
            }
        }
        this.R1 = 0.0f;
        dd2 H0 = H0();
        if (H0 != null) {
            H0.setInputBubbleExtraAlpha(1.0f);
        }
        vy1 vy1Var = this.i1;
        if (vy1Var != null) {
            vy1Var.invalidate();
        }
    }

    public final boolean X2() {
        c12 c12Var;
        return i3() && (c12Var = this.R3) != null && !c12Var.F0() && this.I3 == ztc.h(this.U).e();
    }

    public final void Y() {
        if (this.f0 != null) {
            return;
        }
        NumberTextView numberTextView = new NumberTextView(getContext());
        this.f0 = numberTextView;
        numberTextView.setVisibility(8);
        this.f0.setTextSize(15);
        this.f0.setTextColor(L0(j6c.s6));
        this.f0.setTypeface(cm.o());
        this.f0.setCenterAlign(true);
        addView(this.f0, Math.min(2, getChildCount()), zdf.d(44, 20.0f, 85, 3.0f, 0.0f, 0.0f, 44.0f));
    }

    public final boolean Y0() {
        return this.x3 && ChatActivityEnterView.this.m5;
    }

    public final void Y1(CharSequence charSequence, boolean z) {
        this.e = charSequence;
        this.f = null;
        z2(z);
    }

    public final boolean Y2() {
        return X2() ? this.o7 : this.S;
    }

    public final void Z(boolean z) {
        if (this.x2 != null) {
            return;
        }
        gz1 gz1Var = new gz1(this, getContext(), this.N4);
        this.x2 = gz1Var;
        gz1Var.setContentDescription(on6.M0(2131751233, null));
        if (z) {
            nkf.a(this.x2);
        }
        this.r2.addView(this.x2, zdf.e(44, 44, 85));
    }

    public final boolean Z0() {
        if (this.x3) {
            return true;
        }
        AnimatorSet animatorSet = this.l3;
        return (animatorSet == null || !animatorSet.isRunning() || this.c3) ? false : true;
    }

    public final void Z1(boolean z, boolean z2) {
        String M0;
        ez1 ez1Var = this.f1;
        if (ez1Var == null) {
            return;
        }
        this.g1 = z;
        if (z2) {
            SharedPreferences e1 = ep7.e1();
            boolean z3 = false;
            if (gl3.y(this.I3)) {
                TLRPC.Chat M02 = ep7.s1(this.V.a).M0(Long.valueOf(-this.I3));
                if (dg2.T(M02) && !M02.megagroup) {
                    z3 = true;
                }
            }
            e1.edit().putBoolean(z3 ? "currentModeVideoChannel" : "currentModeVideo", z).apply();
        }
        ez1Var.j(this.g1 ? p12.b : p12.a, z2);
        ez1Var.setContentDescription(on6.M0(this.g1 ? 2131754731 : 2131754729, null));
        if (k0()) {
            M0 = on6.M0(2131754870, null);
        } else {
            M0 = on6.M0(this.g1 ? 2131754731 : 2131754729, null);
        }
        this.d1.setContentDescription(M0);
        m0();
        i12 i12Var = this.d2;
        if (i12Var != null) {
            i12Var.e(k0());
        }
        ez1Var.sendAccessibilityEvent(8);
    }

    public final void Z2() {
        ArrayList arrayList = this.g8;
        if (arrayList != null && this.h8) {
            int size = arrayList.size();
            int i = 0;
            while (i < size) {
                Object obj = arrayList.get(i);
                i++;
                ((Bitmap) obj).recycle();
            }
        }
        this.g8 = null;
        this.h8 = false;
    }

    @Override // exb
    public final boolean a() {
        ns3 ns3Var = this.m1;
        return ns3Var != null && ns3Var.s();
    }

    public final void a0() {
        s02 s02Var = this.Y0;
        if (s02Var != null && s02Var.g1 != ztc.w0) {
            this.f2.removeView(s02Var);
            s02Var = null;
            this.Y0 = null;
        }
        if (s02Var != null) {
            return;
        }
        s02 s02Var2 = new s02(this, this.H3, this.A3, getContext(), this.V2, this.e2, this.l6, this.N4, this.X0, this.U8 != null);
        this.Y0 = s02Var2;
        s02Var2.z0 = true;
        if (!this.l6) {
            s02Var2.updateColors();
        }
        this.Y0.G(true, this.B3, this.C3, true);
        this.Y0.setVisibility(8);
        this.Y0.setShowing(false);
        if (this.U8 != null) {
            s02 s02Var3 = this.Y0;
            s02Var3.A0 = false;
            s02Var3.setShouldDrawBackground(false);
            this.Y0.Z0 = true;
        }
        this.Y0.setDelegate(new w02(this));
        this.Y0.setDragListener(new lwc(this));
        s02 s02Var4 = this.Y0;
        if (s02Var4 != null) {
            s02Var4.I(-this.I3, !this.D0, !this.b);
        }
        x();
        J();
    }

    public final void a2(ug7 ug7Var, ow1 ow1Var, ug7 ug7Var2) {
        ug7 ug7Var3;
        zw1 zw1Var = this.H3;
        boolean z = (zw1Var == null || !zw1Var.Y7() || this.M3 == ug7Var2) ? false : true;
        if (ug7Var != null) {
            if (this.O3 == null && (ug7Var3 = this.e3) != this.L3) {
                this.O3 = ug7Var3;
            }
            this.L3 = ug7Var;
            this.N3 = ow1Var;
            this.M3 = ug7Var2;
            if (zw1Var == null || !zw1Var.A4 || zw1Var.p4 != ug7Var) {
                M1(ug7Var, true, true);
            }
        } else if (this.L3 == this.e3) {
            this.L3 = null;
            this.M3 = null;
            this.N3 = null;
            M1(this.O3, true, false);
            this.O3 = null;
        } else {
            this.L3 = null;
            this.N3 = null;
            this.M3 = null;
        }
        M(true);
        c12 c12Var = this.R3;
        TL_stories.StoryItem x0 = c12Var != null ? c12Var.x0() : null;
        MediaController x = MediaController.x();
        ug7 threadMessage = getThreadMessage();
        x.q1 = ug7Var;
        x.r1 = threadMessage;
        x.s1 = x0;
        z2(z);
    }

    public final void a3(boolean z) {
        if (this.y7) {
            ValueAnimator[] valueAnimatorArr = {this.F7, this.G7, this.H7, this.I7};
            for (int i = 0; i < 4; i++) {
                ValueAnimator valueAnimator = valueAnimatorArr[i];
                if (valueAnimator != null) {
                    valueAnimator.cancel();
                }
            }
            if (!z) {
                U2();
                return;
            }
            dd2 H0 = H0();
            if (H0 != null && !this.n8) {
                H0.setInputBubbleExtraAlpha(1.0f);
            }
            f3(this.n8 ? Math.max(0L, 1000 - (SystemClock.uptimeMillis() - this.m8)) : 0L);
        }
    }

    @Override // c6c
    public final void addColorKeys(HashSet hashSet) {
        hashSet.add(Integer.valueOf(j6c.De));
        hashSet.add(Integer.valueOf(j6c.Pf));
        hashSet.add(Integer.valueOf(j6c.j7));
        hashSet.add(Integer.valueOf(j6c.s6));
        hashSet.add(Integer.valueOf(j6c.Nf));
        hashSet.add(Integer.valueOf(j6c.Mf));
        hashSet.add(Integer.valueOf(j6c.Je));
    }

    @Override // imb
    public final boolean b() {
        zw1 zw1Var = this.H3;
        return zw1Var != null && zw1Var.S4();
    }

    public final void b0() {
        if (this.W0 != null) {
            return;
        }
        zy1 zy1Var = new zy1(this, getContext(), (byte) 3);
        this.W0 = zy1Var;
        zy1Var.setScaleType(ImageView.ScaleType.CENTER);
        zy1 zy1Var2 = this.W0;
        AnimatedArrowDrawable animatedArrowDrawable = new AnimatedArrowDrawable(L0(j6c.Fl), false);
        this.x4 = animatedArrowDrawable;
        zy1Var2.setImageDrawable(animatedArrowDrawable);
        this.W0.setVisibility(8);
        this.W0.setScaleX(0.1f);
        this.W0.setScaleY(0.1f);
        this.W0.setAlpha(0.0f);
        zy1 zy1Var3 = this.W0;
        int i = j6c.c6;
        m7c.R(zy1Var3, j6c.c0(L0(i), 1, -1), null, m7c.M(i), this.N4);
        this.s2.addView(this.W0, zdf.e(44, 44, 85));
        this.W0.setOnClickListener(new tx1(this, (byte) 9));
        this.W0.setContentDescription(on6.M0(2131754879, "AccDescrExpandPanel"));
    }

    public final boolean b1() {
        return d() || this.Z8.f;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final void b2(int i, boolean z) {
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
                ofFloat.addUpdateListener(new qx1(this, (byte) 11));
                this.z0.addListener(new sy1(this, z2, b));
                this.z0.setDuration(220L);
                this.z0.setInterpolator(i83.f);
                this.z0.start();
            } else {
                this.A0 = z2 ? 1.0f : 0.0f;
                s02 s02Var = this.Y0;
                if (s02Var != null) {
                    s02Var.Y();
                }
            }
        }
        this.J2 = i;
    }

    public final void b3() {
        ValueAnimator valueAnimator = this.X7;
        if (valueAnimator != null) {
            valueAnimator.cancel();
            this.X7 = null;
        }
        l lVar = this.G2;
        if (lVar == null || lVar.getAlpha() == 1.0f) {
            return;
        }
        this.G2.setAlpha(1.0f);
    }

    @Override // exb
    public final void c(TextWatcher textWatcher) {
        yz1 yz1Var = this.I0;
        if (yz1Var != null) {
            yz1Var.addTextChangedListener(textWatcher);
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
        if (this.I0 != null) {
            return;
        }
        Context context = getContext();
        f6c f6cVar = this.N4;
        yz1 yz1Var = new yz1(this, context, f6cVar);
        this.I0 = yz1Var;
        int i = Build.VERSION.SDK_INT;
        byte b = 0;
        if (i >= 28) {
            yz1Var.setFallbackLineSpacing(false);
        }
        if (i >= 35) {
            this.I0.setLocalePreferredLineHeightForMinimumUsed(false);
        }
        this.I0.setDelegate(new hy1(this));
        zw1 zw1Var = this.H3;
        if (zw1Var == null || zw1Var.getParentLayout() == null || !((ActionBarLayout) zw1Var.getParentLayout()).b) {
            this.I0.setWindowView(this.G3.getWindow().getDecorView());
        } else {
            this.I0.setWindowView(zw1Var.getParentLayout().getWindow().getDecorView());
        }
        TLRPC.EncryptedChat encryptedChat = zw1Var != null ? zw1Var.h : null;
        this.I0.setAllowTextEntitiesIntersection(q2());
        String string = Settings.Secure.getString(getContext().getContentResolver(), "default_input_method");
        int i2 = ((string == null || !string.startsWith("com.samsung")) && encryptedChat != null) ? 285212672 : TLObject.FLAG_28;
        this.I0.setIncludeFontPadding(false);
        this.I0.setImeOptions(i2);
        yz1 yz1Var2 = this.I0;
        int inputType = yz1Var2.getInputType() | 147456;
        this.a = inputType;
        yz1Var2.setInputType(inputType);
        z2(false);
        this.I0.setSingleLine(false);
        this.I0.setMaxLines(6);
        this.I0.setTextSize(1, 18.0f);
        this.I0.setGravity(80);
        this.I0.setPadding(0, cm.M(9.0f), 0, cm.M(10.0f));
        this.I0.setBackgroundDrawable(null);
        m7c.X(this.I0, j6c.Fe, f6cVar);
        m7c.G(this.I0, j6c.Sc, f6cVar);
        m7c.C(this.I0, j6c.fg, f6cVar);
        yz1 yz1Var3 = this.I0;
        int i3 = j6c.Ge;
        m7c.A(yz1Var3, i3, f6cVar);
        m7c.D(this.I0, i3, f6cVar);
        m7c.v(this.I0, j6c.He, f6cVar);
        m7c.y(this.I0, j6c.gg, f6cVar);
        yz1 yz1Var4 = this.I0;
        boolean z = this.O4;
        FrameLayout.LayoutParams d = zdf.d(-1, -2.0f, 80, 52.0f, 0.0f, z ? 50.0f : 2.0f, 1.5f);
        vy1 vy1Var = this.q2;
        vy1Var.addView(yz1Var4, 1, d);
        uz9 uz9Var = new uz9(this.U, f6cVar, getContext());
        this.u2 = uz9Var;
        uz9Var.setAllowActions(false);
        this.u2.setMaxHeight(cm.M(150.0f));
        this.u2.setMinHeight(cm.M(88.0f));
        this.u2.setVisibility(8);
        this.u2.setPadding(cm.M(8.0f), cm.M(9.0f), cm.M(8.0f), cm.M(10.0f));
        this.u2.setOnClickListener(new tx1(this, (byte) 13));
        vy1Var.addView(this.u2, 2, zdf.d(-1, -2.0f, 80, 44.0f, 0.0f, (z ? 50 : 2) - 8, 1.5f));
        this.I0.setOnKeyListener(new zz1(this));
        this.I0.setOnEditorActionListener(new a02(this, b));
        this.I0.addTextChangedListener(new b02(this));
        this.I0.addTextChangedListener(new c02(this));
        this.I0.addTextChangedListener(new bj());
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
        z2(false);
        I2(zw1Var != null && zw1Var.getFragmentBeginToShow());
        if (zw1Var != null) {
            zw1Var.N4(false, false);
        }
        A2(this.l7);
    }

    public final boolean c1() {
        View view = this.y2;
        return view != null && view.getVisibility() == 0;
    }

    public final void c2(boolean z, boolean z2, boolean z3, boolean z4) {
        final byte b = 1;
        kb kbVar = this.b0;
        if ((kbVar != null && kbVar.f) || this.d4 || this.Y0 == null) {
            return;
        }
        if (z3 || this.r4 != z) {
            this.r4 = z;
            c12 c12Var = this.R3;
            if (c12Var != null) {
                c12Var.K0();
            }
            Point point = cm.q;
            final int i = point.x > point.y ? this.q3 : this.p3;
            AnimatorSet animatorSet = this.t4;
            if (animatorSet != null) {
                animatorSet.cancel();
                this.t4 = null;
            }
            boolean z5 = this.r4;
            byte b2 = 3;
            ro roVar = this.C4;
            byte b3 = 2;
            uz1 uz1Var = this.l4;
            final byte b4 = 0;
            l4b l4bVar = this.e2;
            if (z5) {
                if (z4) {
                    v18.e().k(v18.l1, 1);
                }
                int height = l4bVar.getHeight();
                this.g2 = height;
                int M = ((((height - cm.m) - cm.n) - cm.M(6.0f)) - org.telegram.ui.ActionBar.a.getCurrentActionBarHeight()) - getHeight();
                this.v4 = M;
                if (this.J2 == 2) {
                    this.v4 = Math.min(M, cm.M(175.0f) + i);
                }
                if (this.U8 == null) {
                    this.Y0.getLayoutParams().height = this.v4;
                }
                l4bVar.requestLayout();
                if (this.l6) {
                    l4bVar.setForeground(new dd1(this));
                }
                yz1 yz1Var = this.I0;
                if (yz1Var != null) {
                    int selectionStart = yz1Var.getSelectionStart();
                    int selectionEnd = this.I0.getSelectionEnd();
                    yz1 yz1Var2 = this.I0;
                    yz1Var2.setText(yz1Var2.getText());
                    this.I0.setSelection(selectionStart, selectionEnd);
                }
                if (z2) {
                    AnimatorSet animatorSet2 = new AnimatorSet();
                    hod hodVar = this.U8;
                    int i2 = this.v4 - i;
                    if (hodVar != null) {
                        animatorSet2.playTogether(ValueAnimator.ofInt(-i2), ValueAnimator.ofInt(-(this.v4 - i)), ObjectAnimator.ofFloat(this.x4, "animationProgress", 1.0f));
                    } else {
                        animatorSet2.playTogether(ObjectAnimator.ofInt(this, uz1Var, -i2), ObjectAnimator.ofInt(this.Y0, uz1Var, -(this.v4 - i)), ObjectAnimator.ofFloat(this.x4, "animationProgress", 1.0f));
                    }
                    animatorSet2.setDuration(300L);
                    animatorSet2.setInterpolator(i83.f);
                    if (this.U8 == null) {
                        ((ObjectAnimator) animatorSet2.getChildAnimations().get(0)).addUpdateListener(new ValueAnimator.AnimatorUpdateListener(this) { // from class: gy1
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
                                        float f = ChatActivityEnterView.j9;
                                        chatActivityEnterView.u4 = Math.abs(chatActivityEnterView.getTranslationY() / (-(chatActivityEnterView.v4 - i3)));
                                        chatActivityEnterView.e2.invalidate();
                                        break;
                                    default:
                                        float f2 = ChatActivityEnterView.j9;
                                        chatActivityEnterView.u4 = chatActivityEnterView.getTranslationY() / (-(chatActivityEnterView.v4 - i3));
                                        chatActivityEnterView.e2.invalidate();
                                        break;
                                }
                            }
                        });
                    }
                    animatorSet2.addListener(new ty1(this, b3));
                    this.t4 = animatorSet2;
                    this.Y0.setLayerType(2, null);
                    roVar.d();
                    this.u4 = 0.0f;
                    l4bVar.invalidate();
                    animatorSet2.start();
                } else {
                    this.u4 = 1.0f;
                    if (this.U8 == null) {
                        setTranslationY(-(this.v4 - i));
                        this.Y0.setTranslationY(-(this.v4 - i));
                    }
                    AnimatedArrowDrawable animatedArrowDrawable = this.x4;
                    if (animatedArrowDrawable != null) {
                        animatedArrowDrawable.setAnimationProgress(1.0f);
                    }
                }
                hod hodVar2 = this.U8;
                if (hodVar2 != null) {
                    ((kod) hodVar2).h(this.v4);
                }
            } else {
                if (z4) {
                    v18.e().k(v18.m1, 1);
                }
                if (z2) {
                    this.s4 = true;
                    AnimatorSet animatorSet3 = new AnimatorSet();
                    if (this.U8 != null) {
                        animatorSet3.playTogether(ValueAnimator.ofInt(0), ValueAnimator.ofInt(0), ObjectAnimator.ofFloat(this.x4, "animationProgress", 0.0f));
                    } else {
                        animatorSet3.playTogether(ObjectAnimator.ofInt(this, uz1Var, 0), ObjectAnimator.ofInt(this.Y0, uz1Var, 0), ObjectAnimator.ofFloat(this.x4, "animationProgress", 0.0f));
                    }
                    animatorSet3.setDuration(300L);
                    animatorSet3.setInterpolator(i83.f);
                    if (this.U8 == null) {
                        ((ObjectAnimator) animatorSet3.getChildAnimations().get(0)).addUpdateListener(new ValueAnimator.AnimatorUpdateListener(this) { // from class: gy1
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
                                        float f = ChatActivityEnterView.j9;
                                        chatActivityEnterView.u4 = Math.abs(chatActivityEnterView.getTranslationY() / (-(chatActivityEnterView.v4 - i3)));
                                        chatActivityEnterView.e2.invalidate();
                                        break;
                                    default:
                                        float f2 = ChatActivityEnterView.j9;
                                        chatActivityEnterView.u4 = chatActivityEnterView.getTranslationY() / (-(chatActivityEnterView.v4 - i3));
                                        chatActivityEnterView.e2.invalidate();
                                        break;
                                }
                            }
                        });
                    }
                    animatorSet3.addListener(new fo(this, i, b2));
                    this.u4 = 1.0f;
                    l4bVar.invalidate();
                    this.t4 = animatorSet3;
                    this.Y0.setLayerType(2, null);
                    roVar.d();
                    animatorSet3.start();
                } else {
                    this.u4 = 0.0f;
                    if (this.U8 == null) {
                        setTranslationY(0.0f);
                        this.Y0.setTranslationY(0.0f);
                        this.Y0.getLayoutParams().height = i;
                    }
                    l4bVar.requestLayout();
                    l4bVar.setForeground(null);
                    l4bVar.setWillNotDraw(false);
                    AnimatedArrowDrawable animatedArrowDrawable2 = this.x4;
                    if (animatedArrowDrawable2 != null) {
                        animatedArrowDrawable2.setAnimationProgress(0.0f);
                    }
                }
                hod hodVar3 = this.U8;
                if (hodVar3 != null) {
                    ((kod) hodVar3).h(i);
                }
            }
            zy1 zy1Var = this.W0;
            if (zy1Var != null) {
                if (this.r4) {
                    zy1Var.setContentDescription(on6.M0(2131754889, "AccDescrCollapsePanel"));
                } else {
                    zy1Var.setContentDescription(on6.M0(2131754879, "AccDescrExpandPanel"));
                }
            }
        }
    }

    @Override // imb
    public final boolean d() {
        zw1 zw1Var = this.H3;
        return zw1Var != null && zw1Var.a8();
    }

    public final void d0() {
        if (this.i1 != null) {
            return;
        }
        vy1 vy1Var = new vy1(this, getContext(), (byte) 3);
        this.i1 = vy1Var;
        byte b = 0;
        vy1Var.setVisibility(this.T3 == null ? 8 : 0);
        this.i1.setFocusable(true);
        this.i1.setFocusableInTouchMode(true);
        this.i1.setClickable(true);
        this.q2.addView(this.i1, zdf.e(-1, 44, 80));
        ei9 ei9Var = new ei9(getContext());
        this.k1 = ei9Var;
        ei9Var.setScaleType(ImageView.ScaleType.CENTER);
        this.k1.f(R.raw.chat_audio_record_delete_2, 28, 28, null);
        this.k1.getAnimatedDrawable().q0 = true;
        this.H5 = this.k1.getAnimatedDrawable();
        F2();
        this.k1.setContentDescription(on6.M0(2131751557, "Delete"));
        ei9 ei9Var2 = this.k1;
        int i = j6c.c6;
        w2a c0 = j6c.c0(L0(i), 1, -1);
        i7c M = m7c.M(i);
        f6c f6cVar = this.N4;
        m7c.R(ei9Var2, c0, null, M, f6cVar);
        this.i1.addView(this.k1, zdf.c(44.0f, 44));
        this.k1.setOnClickListener(new tx1(this, (byte) 18));
        jz1 jz1Var = new jz1(this, getContext());
        this.j1 = jz1Var;
        jz1Var.setVisibility(4);
        jz1 jz1Var2 = this.j1;
        jz1Var2.W = !this.l6;
        jz1Var2.setRoundFrames(true);
        this.j1.setDelegate(new kz1(this, b));
        this.i1.addView(this.j1, zdf.d(-1, -1.0f, 19, 56.0f, 0.0f, 8.0f, 0.0f));
        Context context = getContext();
        j1d j1dVar = new j1d(context);
        TextPaint textPaint = new TextPaint(1);
        j1dVar.d = textPaint;
        j1dVar.e = -1L;
        textPaint.setTextSize(cm.M(14.0f));
        j1dVar.b = context.getDrawable(R.drawable.tooltip_arrow);
        j1dVar.a = j6c.Y(cm.M(5.0f), j6c.v0(null, j6c.bg, false));
        j1dVar.b();
        j1dVar.setTime(0);
        this.j1.setTimeHintView(j1dVar);
        this.e2.addView(j1dVar, zdf.d(-1, -2.0f, 80, 0.0f, 0.0f, 0.0f, 52.0f));
        vl9 vl9Var = new vl9(getContext(), f6cVar);
        this.l1 = vl9Var;
        this.i1.addView(vl9Var, zdf.d(-1, 32.0f, 19, 44.0f, 0.0f, 4.0f, 0.0f));
        A2(this.l7);
    }

    public final void d1(TLRPC.Document document, String str, qg7 qg7Var, boolean z, int i, int i2, Object obj, Long l, boolean z2) {
        if (this.K0 > 0 && !d()) {
            c12 c12Var = this.R3;
            if (c12Var != null) {
                k12 k12Var = this.J0;
                c12Var.N0(k12Var, ((t3b) k12Var.c).getText(), true);
                return;
            }
            return;
        }
        if (this.J2 != 0) {
            b2(0, true);
            this.Y0.r(true);
            this.Y0.y();
        }
        c2(false, true, false, true);
        c12 c12Var2 = this.R3;
        TL_stories.StoryItem x0 = c12Var2 != null ? c12Var2.x0() : null;
        noa B = noa.B(this.U);
        long j = this.I3;
        ug7 ug7Var = this.L3;
        ug7 threadMessage = getThreadMessage();
        ow1 ow1Var = this.N3;
        boolean z3 = obj instanceof TLRPC.TL_messages_stickerSet;
        zw1 zw1Var = this.H3;
        B.t0(document, str, j, ug7Var, threadMessage, x0, ow1Var, qg7Var, z, i, i2, z3, obj, zw1Var != null ? zw1Var.d7() : null, l.longValue(), getSendMonoForumPeerId(), getSendMessageSuggestionParams());
        c12 c12Var3 = this.R3;
        if (c12Var3 != null) {
            c12Var3.o(null, true, i, 0, 0L);
        }
        if (z2) {
            setFieldText("");
        }
        l47.d0(this.U).d(0, obj, document, (int) (System.currentTimeMillis() / 1000), false);
    }

    public final void d2(boolean z, boolean z2) {
        float f;
        float f2;
        if (this.p5 == z && z2) {
            return;
        }
        ImageView imageView = this.o2;
        byte b = 1;
        if (imageView == null) {
            if (!z && !this.f9) {
                return;
            }
            if (imageView == null) {
                ImageView imageView2 = new ImageView(getContext());
                this.o2 = imageView2;
                imageView2.setScaleType(ImageView.ScaleType.CENTER);
                ImageView imageView3 = this.o2;
                int i = j6c.Fl;
                PorterDuff.Mode mode = PorterDuff.Mode.MULTIPLY;
                f6c f6cVar = this.N4;
                m7c.s(imageView3, i, f6cVar, mode);
                this.o2.setImageResource(R.drawable.input_suggest_paid_24);
                ImageView imageView4 = this.o2;
                int i2 = j6c.c6;
                m7c.R(imageView4, j6c.c0(L0(i2), 1, -1), null, m7c.M(i2), f6cVar);
                if (this.f9) {
                    this.o2.setTranslationX(cm.M(42.0f));
                    this.r2.addView(this.o2, zdf.d(44, 44.0f, 85, 0.0f, 0.0f, 50.0f, 0.0f));
                } else {
                    this.h2.addView(this.o2, 0, zdf.o(44, 44));
                }
                this.o2.setOnClickListener(new tx1(this, b));
                this.o2.setContentDescription(on6.M0(2131754917, null));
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
            if (this.f9) {
                this.o2.setVisibility(0);
            }
            ValueAnimator ofFloat = ValueAnimator.ofFloat(this.o2.getAlpha(), f2);
            this.q5 = ofFloat;
            ofFloat.addUpdateListener(new qx1(this, (byte) 16));
            this.q5.addListener(new sy1(this, z, b));
            this.q5.setDuration(220L);
            this.q5.setInterpolator(i83.h);
            this.q5.start();
        } else {
            this.o2.setScaleX(f);
            this.o2.setScaleY(f);
            this.o2.setAlpha(f2);
            if (this.f9) {
                this.o2.setVisibility(z ? 0 : 8);
            }
        }
        A2(this.l7);
        if (z3) {
            P(true);
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:318:0x055d  */
    /* JADX WARN: Removed duplicated region for block: B:320:? A[RETURN, SYNTHETIC] */
    @Override // r18
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void didReceivedNotification(int i, int i2, Object... objArr) {
        int i3;
        gz1 gz1Var;
        TLRPC.ChatFull chatFull;
        TLRPC.Chat M0;
        double d;
        byte[] bArr;
        zy1 zy1Var;
        int i4 = v18.p2;
        if (i == v18.Z5) {
            if (i2 == this.U && objArr.length > 0 && ((Long) objArr[0]).longValue() == m()) {
                r2();
                return;
            }
            return;
        }
        if (i == v18.n4) {
            s02 s02Var = this.Y0;
            if (s02Var != null) {
                s02Var.T.m1();
            }
            p02 p02Var = this.z2;
            if (p02Var != null) {
                ArrayList arrayList = p02Var.n;
                while (r5 < arrayList.size()) {
                    ((ls0) arrayList.get(r5)).invalidate();
                    r5++;
                }
            }
            yz1 yz1Var = this.I0;
            if (yz1Var != null) {
                yz1Var.postInvalidate();
                this.I0.q();
                return;
            }
            return;
        }
        byte b = 7;
        byte b2 = 1;
        if (i == v18.m2) {
            if (((Integer) objArr[0]).intValue() == this.y3) {
                if (this.o3 && !this.e4 && !d()) {
                    this.e4 = true;
                    ep7.s1(this.V.a).Q4(this.g1 ? 7 : 1, 0, this.I3, getThreadMessageId(), null);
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
        if (i == v18.s) {
            yz1 yz1Var2 = this.I0;
            if (yz1Var2 == null || !yz1Var2.isFocused()) {
                return;
            }
            cm.w1(this.I0);
            return;
        }
        int i5 = 5;
        byte b3 = 4;
        if (i != v18.o2 && i != i4) {
            if (i == v18.n2) {
                if (((Integer) objArr[0]).intValue() == this.y3) {
                    boolean booleanValue = ((Boolean) objArr[1]).booleanValue();
                    this.g1 = !booleanValue;
                    ez1 ez1Var = this.f1;
                    if (ez1Var != null) {
                        ez1Var.j(booleanValue ? p12.a : p12.b, true);
                    }
                    if (this.x3) {
                        RecordCircle recordCircle2 = this.F2;
                        if (recordCircle2 != null) {
                            recordCircle2.M = true;
                        }
                    } else {
                        this.x3 = true;
                        E2(0, true);
                    }
                    m12 m12Var = this.c1;
                    if (m12Var != null) {
                        m12Var.b(this.a2);
                    }
                    i12 i12Var = this.d2;
                    if (i12Var != null) {
                        i12Var.e = false;
                        return;
                    }
                    return;
                }
                return;
            }
            if (i == v18.q2) {
                this.x3 = false;
                this.T3 = null;
                this.W3 = null;
                long j = this.g1 ? 1500L : 800L;
                this.k7 = SystemClock.uptimeMillis() + j;
                cm.g3(new iy1(this, b), j + 16);
                return;
            }
            if (i == v18.r2) {
                this.k7 = 0L;
                this.T3 = null;
                this.W3 = null;
                m12 m12Var2 = this.c1;
                if (m12Var2 != null) {
                    m12Var2.b(this.a2);
                }
                P(true);
                this.x3 = true;
                E2(0, true);
                return;
            }
            if (i != v18.t2) {
                if (i == v18.v2) {
                    if (this.G3 != null) {
                        this.G3.setVolumeControlStream(((Boolean) objArr[0]).booleanValue() ? 0 : TLObject.FLAG_31);
                        return;
                    }
                    return;
                }
                if (i == v18.g2) {
                    if (this.V3 == null || !MediaController.x().H(this.V3)) {
                        return;
                    }
                    ug7 ug7Var = MediaController.x().y0;
                    ug7 ug7Var2 = this.V3;
                    ug7Var2.b0 = ug7Var.b0;
                    ug7Var2.i0 = ug7Var.i0;
                    return;
                }
                if (i == v18.B0) {
                    xy1 xy1Var = this.U0;
                    if (xy1Var != null) {
                        xy1Var.invalidate();
                        return;
                    }
                    return;
                }
                if (i == v18.K) {
                    if (((Boolean) objArr[6]).booleanValue()) {
                        return;
                    }
                    long longValue = ((Long) objArr[3]).longValue();
                    Integer num = (Integer) objArr[1];
                    if (longValue != this.I3 || (chatFull = this.V2) == null || chatFull.slowmode_seconds == 0 || ug7.k3(num.intValue()) || (M0 = ep7.s1(this.V.a).M0(Long.valueOf(this.V2.id))) == null || dg2.N(M0) || dg2.h0(M0)) {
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
                if (i == v18.p1) {
                    if (this.V2 != null) {
                        L2();
                        return;
                    }
                    return;
                }
                if (i == v18.u2) {
                    this.T3 = null;
                    this.W3 = null;
                    E2(4, true);
                    return;
                }
                if (i != v18.U2) {
                    if (i == v18.b3) {
                        B2(true);
                        return;
                    }
                    if (i != v18.k5) {
                        if (i == v18.T3) {
                            p0();
                            return;
                        }
                        return;
                    } else {
                        if (this.v2 && (gz1Var = this.N0) != null) {
                            gz1Var.setLocked(!ztc.h(this.U).p());
                        }
                        p0();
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
                        this.g9 = 3;
                    } else if (this.h3) {
                        this.g9 = 2;
                    } else {
                        this.g9 = 1;
                    }
                    u2(false);
                    return;
                }
                return;
            }
            if (((Integer) objArr[0]).intValue() == this.y3) {
                this.k7 = 0L;
                this.a2 = 0L;
                Object obj = objArr[1];
                if (obj instanceof byc) {
                    this.W3 = (byc) obj;
                    this.U3 = (String) objArr[2];
                    ArrayList<Bitmap> arrayList2 = (ArrayList) objArr[3];
                    if (this.h8 && this.g8 != null && !arrayList2.isEmpty()) {
                        int size = arrayList2.size();
                        int i6 = 0;
                        while (i6 < size) {
                            Bitmap bitmap = arrayList2.get(i6);
                            i6++;
                            bitmap.recycle();
                        }
                        arrayList2 = new ArrayList<>(this.g8);
                        this.h8 = false;
                    }
                    long j2 = this.W3.r;
                    this.a2 = j2;
                    jz1 jz1Var = this.j1;
                    if (jz1Var != null) {
                        String str = this.U3;
                        jz1Var.a(false);
                        jz1Var.b = 0.0f;
                        jz1Var.c = 1.0f;
                        jz1Var.a = j2;
                        Utilities.e.b(new xac(jz1Var, str, jz1Var.k0, b3));
                        jz1Var.invalidate();
                        this.j1.setKeyframes(arrayList2);
                        this.j1.setVisibility(0);
                        this.j1.setMinProgressDiff(1000.0f / this.W3.r);
                        a1();
                    }
                    E2(3, true);
                    P(false);
                    return;
                }
                this.T3 = (TLRPC.TL_document) obj;
                this.U3 = (String) objArr[2];
                boolean z = objArr.length >= 4 && ((Boolean) objArr[3]).booleanValue();
                float floatValue = objArr.length >= 5 ? ((Float) objArr[4]).floatValue() : 0.0f;
                float floatValue2 = objArr.length >= 6 ? ((Float) objArr[5]).floatValue() : 1.0f;
                if (this.T3 == null) {
                    c12 c12Var = this.R3;
                    if (c12Var != null) {
                        c12Var.o(null, true, 0, 0, 0L);
                        return;
                    }
                    return;
                }
                d0();
                if (this.i1 != null) {
                    TLRPC.TL_message tL_message = new TLRPC.TL_message();
                    tL_message.out = true;
                    tL_message.id = 0;
                    tL_message.peer_id = new TLRPC.TL_peerUser();
                    TLRPC.TL_peerUser tL_peerUser = new TLRPC.TL_peerUser();
                    tL_message.from_id = tL_peerUser;
                    TLRPC.Peer peer = tL_message.peer_id;
                    long e = ztc.h(this.U).e();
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
                    this.V3 = new ug7(ztc.w0, tL_message, false, true);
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
                    if (z && (zy1Var = this.j2) != null) {
                        this.n2 = 0.0f;
                        zy1Var.setAlpha(0.0f);
                        this.j2.setScaleX(0.0f);
                        this.j2.setScaleY(0.0f);
                    }
                    this.a2 = (long) (1000.0d * d);
                    vl9 vl9Var = this.l1;
                    String str2 = this.U3;
                    if (!vl9Var.W) {
                        vl9Var.r = (float) d;
                        vl9Var.s = floatValue;
                        vl9Var.w = floatValue2;
                        vl9Var.x = false;
                        vl9Var.h.t(cm.h0((int) Math.round(Math.max(1.0d, d)), false, false), false, true);
                        vl9Var.f.a(false, false);
                        b0d b0dVar = vl9Var.n;
                        if (b0dVar == null) {
                            b0dVar = new b0d();
                            vl9Var.n = b0dVar;
                            b0dVar.N = new pf9(vl9Var, b2);
                        }
                        b0dVar.i0(Uri.fromFile(new File(str2)), "other");
                        vl9Var.i(false);
                        vl9Var.O = 0;
                        vl9Var.P = bArr;
                        Bitmap bitmap2 = vl9Var.V0;
                        if (bitmap2 != null) {
                            bitmap2.recycle();
                            vl9Var.V0 = null;
                        }
                        vl9Var.Y0 = null;
                        vl9Var.Z0 = false;
                        vl9Var.S0 = -1;
                        vl9Var.L0.a();
                        vl9Var.K0.a();
                        vl9Var.invalidate();
                    }
                    P(false);
                    if (z) {
                        f0();
                        g0();
                        d0();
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
                    E2(3, !z);
                    if (!z || !ep7.e1().getBoolean("design_voice_live_field", true) || this.Q2 || this.T3 == null) {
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
        this.k7 = 0L;
        if (!this.x3) {
            return;
        }
        this.x3 = false;
        if (i != i4) {
            E2(2, true);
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
                    E2(i5, true);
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
    
        if (r6.width() <= cm.M(40.0f)) goto L80;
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
        s02 s02Var;
        vl9 vl9Var;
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
        dd2 H0;
        hn0 hn0Var;
        zm0 zm0Var;
        boolean z2 = this.y7;
        RectF rectF = this.S7;
        if (z2) {
            W2(false);
            float i5 = Utilities.i(this.A7, 1.2f, -0.2f);
            RectF rectF2 = this.O7;
            float f8 = rectF2.left;
            RectF rectF3 = this.R7;
            float z3 = nk4.z(rectF3.left, f8, i5, f8);
            float f9 = rectF2.top;
            float z4 = nk4.z(rectF3.top, f9, i5, f9);
            float f10 = rectF2.right;
            float z5 = nk4.z(rectF3.right, f10, i5, f10);
            float f11 = rectF2.bottom;
            float z6 = nk4.z(rectF3.bottom, f11, i5, f11);
            RectF rectF4 = this.P7;
            rectF4.set(z3, z4, z5, z6);
            hn0 hn0Var2 = this.N7;
            if (hn0Var2 == null && this.N1 != null && (H0 = H0()) != null && (hn0Var = H0.r) != null && (zm0Var = hn0Var.w) != null) {
                hn0Var2 = this.N1.c(this, zm0Var, false);
                this.N7 = hn0Var2;
            }
            hn0 hn0Var3 = hn0Var2;
            if (hn0Var3 != null) {
                hn0Var3.s(rectF4.height() / 2.0f);
                hn0Var3.setBounds((int) rectF4.left, (int) rectF4.top, (int) rectF4.right, (int) rectF4.bottom);
                boolean z7 = this.n8;
                float f12 = this.E7;
                if (z7) {
                    f12 = Math.min(f12, 1.0f - h3());
                }
                if (f12 < 1.0f) {
                    f = 2.0f;
                    canvas2 = canvas;
                    int saveLayerAlpha = canvas2.saveLayerAlpha(rectF4.left - cm.M(4.0f), rectF4.top - cm.M(4.0f), rectF4.right + cm.M(4.0f), rectF4.bottom + cm.M(4.0f), (int) (f12 * 255.0f));
                    hn0Var3.setAlpha(v18.d4);
                    hn0Var3.draw(canvas2);
                    canvas2.restoreToCount(saveLayerAlpha);
                } else {
                    canvas2 = canvas;
                    f = 2.0f;
                    hn0Var3.setAlpha(v18.d4);
                    hn0Var3.draw(canvas2);
                }
            } else {
                canvas2 = canvas;
                f = 2.0f;
            }
            float i6 = Utilities.i(this.A7, 1.0f, 0.0f) * this.Z7 * this.E7;
            if (i6 > 0.01f) {
                boolean z8 = this.n8;
                RectF rectF5 = this.Q7;
                i = 0;
                RectF rectF6 = this.c8;
                Rect rect = this.e8;
                Paint paint = this.b8;
                RectF rectF7 = this.d8;
                if (z8) {
                    if (Utilities.i((((SystemClock.uptimeMillis() - this.m8) / 1000.0f) - 0.7f) / 0.4f, 1.0f, 0.0f) < 1.0f) {
                        invalidate();
                    }
                    int save = canvas2.save();
                    Bitmap bitmap = this.Y7;
                    if (bitmap == null || bitmap.isRecycled()) {
                        f4 = 0.45f;
                        f5 = 1.0f;
                        f6 = 0.0f;
                        f7 = 255.0f;
                    } else {
                        f5 = 1.0f;
                        f6 = 0.0f;
                        rectF7.set(rectF5.centerX() + cm.M(35.0f), rectF4.centerY() - cm.M(16.0f), rectF.left - cm.M(11.0f), rectF4.centerY() + cm.M(16.0f));
                        canvas2.save();
                        this.f8.rewind();
                        this.f8.addRoundRect(rectF7, cm.M(9.0f), cm.M(9.0f), Path.Direction.CW);
                        canvas2.clipPath(this.f8);
                        paint.setAlpha((int) cyb.C(i6, 255.0f, 0.45f, 1.0f - h3()));
                        int width = this.Y7.getWidth();
                        int height = this.Y7.getHeight();
                        float M2 = cm.M(28.0f);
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
                            canvas2.drawBitmap(this.Y7, rect, rectF6, paint);
                            f15 = f16;
                        }
                        canvas2.restore();
                    }
                    Bitmap bitmap2 = this.o8;
                    if (bitmap2 != null && !bitmap2.isRecycled()) {
                        float h3 = f5 - h3();
                        if (h3 <= f6) {
                            this.o8.recycle();
                            this.o8 = null;
                        } else {
                            Paint paint2 = this.s8;
                            paint2.setAlpha((int) (i6 * f7 * h3));
                            canvas2.drawBitmap(this.o8, (Rect) null, this.q8, paint2);
                            invalidate();
                        }
                    }
                    canvas2.restoreToCount(save);
                    S2(canvas2, i6, (((float) Math.sin(Utilities.i((r5 - 0.55f) / f4, r2, f6) * 3.141592653589793d)) * 0.14f) + f5);
                } else {
                    View view = null;
                    jz1 jz1Var = this.j1;
                    if (jz1Var != null && (jz1Var.getParent() instanceof View)) {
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
                            M = cm.M(44.0f);
                        }
                        int[] iArr = this.V7;
                        view2.getLocationInWindow(iArr);
                        int i7 = i4;
                        int[] iArr2 = this.U7;
                        getLocationInWindow(iArr2);
                        int i8 = iArr[0] - iArr2[0];
                        float f17 = i8 + layoutParams.leftMargin;
                        float width2 = ((view2.getWidth() + i8) - i7) - layoutParams.rightMargin;
                        float height3 = (iArr[1] - iArr2[1]) + (view2 == view ? M / f : view2.getHeight() - (M / f));
                        rectF7.set(f17, height3 - cm.M(16.0f), width2, height3 + cm.M(16.0f));
                    }
                    rectF7.set(rectF5.centerX() + cm.M(35.0f), rectF4.centerY() - cm.M(16.0f), rectF.left - cm.M(11.0f), rectF4.centerY() + cm.M(16.0f));
                    ArrayList arrayList = this.g8;
                    if (arrayList == null || arrayList.isEmpty()) {
                        Bitmap bitmap3 = this.Y7;
                        if (bitmap3 != null && !bitmap3.isRecycled()) {
                            canvas2.save();
                            this.f8.rewind();
                            this.f8.addRoundRect(rectF7, cm.M(9.0f), cm.M(9.0f), Path.Direction.CW);
                            canvas2.clipPath(this.f8);
                            paint.setAlpha((int) (i6 * 255.0f));
                            int width3 = this.Y7.getWidth();
                            int height4 = this.Y7.getHeight();
                            float M3 = cm.M(28.0f);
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
                                canvas2.drawBitmap(this.Y7, rect, rectF6, paint);
                                f20 = f21;
                            }
                            canvas2.restore();
                        }
                    } else {
                        canvas2.save();
                        this.f8.rewind();
                        this.f8.addRoundRect(rectF7, cm.M(9.0f), cm.M(9.0f), Path.Direction.CW);
                        canvas2.clipPath(this.f8);
                        Paint paint3 = this.i8;
                        paint3.setAlpha((int) (i6 * 255.0f));
                        int M4 = cm.M(56.0f);
                        int size = this.g8.size();
                        int max = Math.max(1, (int) Math.ceil((rectF7.width() - cm.M(16.0f)) / (M4 / f)));
                        float f22 = size / max;
                        int M5 = cm.M(14.0f);
                        int M6 = cm.M(14.0f);
                        int M7 = cm.M(42.0f);
                        int M8 = cm.M(42.0f);
                        Rect rect2 = this.j8;
                        rect2.set(M5, M6, M7, M8);
                        int round = Math.round(rectF7.left);
                        int round2 = Math.round(rectF7.top);
                        int i10 = 0;
                        float f23 = 0.0f;
                        while (i10 < max) {
                            int i11 = M4;
                            int i12 = size;
                            Bitmap bitmap4 = (Bitmap) this.g8.get(Math.min(size - 1, (int) f23));
                            f23 += f22;
                            if (bitmap4 == null || bitmap4.isRecycled()) {
                                i2 = max;
                                f3 = f22;
                                i3 = round;
                            } else {
                                int i13 = ((i11 / 2) * i10) + round;
                                i2 = max;
                                float M9 = cm.M(28.0f) + i13;
                                f3 = f22;
                                float M10 = cm.M(32.0f) + round2;
                                i3 = round;
                                RectF rectF8 = this.k8;
                                rectF8.set(i13, round2, M9, M10);
                                canvas2.drawBitmap(bitmap4, rect2, rectF8, paint3);
                            }
                            i10++;
                            M4 = i11;
                            size = i12;
                            round = i3;
                            f22 = f3;
                            max = i2;
                        }
                        canvas2.restore();
                    }
                    long f24 = le9.f(this.a2, 1000.0f, 1);
                    float M11 = cm.M(12.0f);
                    TextPaint textPaint = this.p7;
                    le9.p(textPaint, M11);
                    String format = String.format(Locale.US, "%d:%02d", Long.valueOf(f24 / 60), Long.valueOf(f24 % 60));
                    float O = cm.O(9.0f) + cm.O(24.0f) + textPaint.measureText(format);
                    float O2 = cm.O(22.0f);
                    float centerX = rectF7.centerX();
                    float centerY = rectF7.centerY();
                    RectF rectF9 = cm.P;
                    float f25 = O / f;
                    float f26 = O2 / f;
                    rectF9.set(centerX - f25, centerY - f26, centerX + f25, centerY + f26);
                    Paint paint4 = this.r7;
                    paint4.setColor(1711276032);
                    paint4.setAlpha((int) (102.0f * i6));
                    canvas2.drawRoundRect(rectF9, f26, f26, paint4);
                    float O3 = cm.O(1.0f) + ((cm.O(6.0f) + (cm.O(7.0f) + rectF9.left)) - cm.O(4.8f));
                    float O4 = cm.O(11.0f);
                    this.t7.rewind();
                    float f27 = O4 / f;
                    this.t7.moveTo(O3, centerY - f27);
                    this.t7.lineTo(cm.O(9.6f) + O3, centerY);
                    this.t7.lineTo(O3, f27 + centerY);
                    this.t7.close();
                    Paint paint5 = this.q7;
                    if (!(paint5.getPathEffect() instanceof CornerPathEffect)) {
                        paint5.setPathEffect(new CornerPathEffect(cm.O(1.6f)));
                    }
                    paint5.setColor(-1);
                    int i14 = (int) (i6 * 255.0f);
                    paint5.setAlpha(i14);
                    canvas2.drawPath(this.t7, paint5);
                    textPaint.setColor(-1);
                    textPaint.setAlpha(i14);
                    canvas2.drawText(format, cm.O(24.0f) + rectF9.left, centerY - ((textPaint.ascent() + textPaint.descent()) / f), textPaint);
                    textPaint.setAlpha(v18.d4);
                    S2(canvas2, i6, 1.0f);
                }
                s02Var = this.Y0;
                if (s02Var == null && s02Var.getVisibility() == 0 && this.Y0.getStickersExpandOffset() != 0.0f) {
                    canvas2.save();
                    canvas2.clipRect(i, cm.M(f), getMeasuredWidth(), getMeasuredHeight());
                    canvas2.translate(0.0f, -this.Y0.getStickersExpandOffset());
                    super.dispatchDraw(canvas);
                    canvas2.restore();
                    return;
                }
                super.dispatchDraw(canvas);
                if (this.y7 && (P2() || (this.B7 >= 0.999f && this.C7 >= 0.999f))) {
                    W2(false);
                    z = this.n8;
                    float f28 = this.E7;
                    if (z) {
                        f2 = 1.0f;
                    } else {
                        f2 = 1.0f;
                        f28 *= 1.0f - h3();
                    }
                    R2(canvas2, rectF, f2, f28);
                    if (this.n8 && h3() < f2) {
                        invalidate();
                    }
                }
                if (this.M1 || (vl9Var = this.l1) == null || vl9Var.getTrimProgress() <= 0.0f) {
                    return;
                }
                int[] iArr3 = this.y5;
                getLocationInWindow(iArr3);
                float f29 = iArr3[0];
                float f30 = iArr3[1];
                y0(this, canvas, f29, f30, f30, 100000.0f);
                return;
            }
        } else {
            canvas2 = canvas;
            f = 2.0f;
        }
        i = 0;
        s02Var = this.Y0;
        if (s02Var == null) {
        }
        super.dispatchDraw(canvas);
        if (this.y7) {
            W2(false);
            z = this.n8;
            float f282 = this.E7;
            if (z) {
            }
            R2(canvas2, rectF, f2, f282);
            if (this.n8) {
                invalidate();
            }
        }
        if (this.M1) {
        }
    }

    @Override // android.view.ViewGroup
    public final boolean drawChild(Canvas canvas, View view, long j) {
        vy1 vy1Var = this.r2;
        if (view != vy1Var || !this.n8 || !this.y7) {
            boolean z = view == this.y2 || view == vy1Var;
            if (z) {
                float measuredHeight = getMeasuredHeight() - this.W8.f;
                canvas.save();
                if (view == vy1Var) {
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
        float max = Math.max(Q2(), h3());
        xy1 xy1Var = this.U0;
        if (xy1Var != null) {
            xy1Var.setAlpha(Q2());
        }
        if (max < 1.0f) {
            invalidate();
        }
        if (max <= 0.001f) {
            return false;
        }
        int saveLayerAlpha = canvas.saveLayerAlpha(0.0f, 0.0f, getWidth(), getHeight(), (int) (255.0f * max));
        canvas.translate(0.0f, (1.0f - max) * cm.M(6.0f));
        boolean drawChild2 = super.drawChild(canvas, view, j);
        canvas.restoreToCount(saveLayerAlpha);
        return drawChild2;
    }

    @Override // imb
    public final void e(TLRPC.Document document, String str, Object obj, qg7 qg7Var, boolean z, boolean z2, int i, int i2) {
        if (this.f9) {
            return;
        }
        ow1 ow1Var = this.N3;
        zw1 zw1Var = this.H3;
        if (ow1Var != null && zw1Var != null && ow1Var.f) {
            zw1Var.Ac();
            return;
        }
        if (!d() || i != 0) {
            ek.X(this.U, this.I3, 1, new nx1(this, document, str, qg7Var, z2, i, i2, obj, z));
            return;
        }
        ek.I(this.G3, zw1Var.a(), new qy1(this, document, str, obj, qg7Var, z), this.N4);
    }

    public final ValueAnimator e0() {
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
        float p3;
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
        if (this.d2 == null || this.F2 == null || this.G1 || !fk6.e(360928) || !this.F2.isShown()) {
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
        float measuredHeight = ((this.d2.getMeasuredHeight() / 2.0f) - cm.M(3.0f)) + (r5[1] - r6[1]);
        RecordCircle recordCircle2 = this.F2;
        float f15 = recordCircle2.N;
        float f16 = recordCircle2.O;
        float max = (Math.max(recordCircle2.P, cm.M(10.0f)) * 1.5f) + cm.M(6.0f);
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
            int max2 = Math.max(1, Math.round(cm.p * 0.75f));
            int i10 = 0;
            for (int i11 = 0; i11 < i8; i11 += max2) {
                for (int i12 = 0; i12 < i8; i12 += max2) {
                    if ((iArr[(i11 * i8) + i12] >>> 24) > 24) {
                        i10++;
                    }
                }
            }
            if (i10 == 0) {
                createBitmap.recycle();
                return null;
            }
            int L0 = L0(j6c.Of) | (-16777216);
            float[] fArr = {-0.24f, -0.17f, -0.11f, -0.06f, -0.02f, 0.03f, 0.08f, 0.13f};
            int[] iArr2 = new int[8];
            int i13 = 0;
            for (int i14 = 8; i13 < i14; i14 = 8) {
                float f19 = fArr[i13];
                if (f19 < 0.0f) {
                    f19 = -f19;
                    i7 = -16777216;
                } else {
                    i7 = -1;
                }
                iArr2[i13] = lq2.f(f19, L0, i7);
                i13++;
            }
            int[] iArr3 = new int[i10];
            int i15 = 0;
            int i16 = 0;
            while (i15 < i8) {
                int i17 = 0;
                while (i17 < i8) {
                    int i18 = iArr[(i15 * i8) + i17];
                    int[] iArr4 = iArr3;
                    int i19 = i15;
                    if ((i18 >>> 24) > 24) {
                        iArr4[i16] = q3(i18);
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
            edb edbVar = this.O5;
            if (edbVar == null) {
                edbVar = new edb(2400);
                this.O5 = edbVar;
            }
            edbVar.a();
            this.O5.e(false);
            edb edbVar2 = this.O5;
            edbVar2.u = iArr2;
            edbVar2.t = true;
            edbVar2.v = j6c.I.o() ? 0.12f : 0.0f;
            this.O5.U = 0L;
            float f20 = -cm.M(2400.0f);
            int i23 = i10;
            if (SystemClock.uptimeMillis() - this.L5 < 80) {
                f = this.N5;
                f2 = 0.0f;
            } else {
                f = 0.0f;
                f2 = 0.0f;
            }
            float max3 = Math.max(f20, Math.min(f2, f));
            boolean z = max3 < ((float) (-cm.M(150.0f)));
            this.P5 = z ? max3 : 0.0f;
            this.Q5 = AnimationUtils.currentAnimationTimeMillis();
            float f21 = z ? 0.12f : 0.2f;
            edb edbVar3 = this.O5;
            edbVar3.T = 0.0f;
            edbVar3.S = 0.0f;
            float f22 = i23;
            float min = Math.min(1.0f, 1400.0f / f22);
            float f23 = cm.p;
            this.U5 = f17;
            boolean z2 = z;
            this.V5 = i8 + f17;
            float[] fArr2 = new float[2400];
            float f24 = width;
            int i24 = 0;
            int i25 = 0;
            int i26 = 0;
            while (true) {
                f3 = f15;
                if (i24 >= i8) {
                    break;
                }
                int i27 = 2400;
                float f25 = 0.3f;
                if (i25 >= 2400) {
                    break;
                }
                float f26 = f16;
                int i28 = 0;
                while (i28 < i8 && i25 < i27) {
                    int i29 = iArr[(i24 * i8) + i28];
                    int i30 = i25;
                    int i31 = i29 >>> 24;
                    if (i31 <= 24) {
                        i6 = i24;
                        f13 = f18;
                    } else {
                        int i32 = i26 + 1;
                        int i33 = i32 * 7;
                        if (p3(i33 + 3) > (((i31 * 0.7f) / 255.0f) + f25) * min) {
                            i6 = i24;
                            f13 = f18;
                            i26 = i32;
                        } else {
                            float p32 = p3(i33 + 11);
                            float p33 = p3(i33 + 12);
                            float p34 = p3(i33 + 14);
                            float f27 = i28 + f17;
                            float f28 = p32 - 0.5f;
                            i5 = i28;
                            float f29 = max2;
                            float f30 = (f28 * f29) + f27;
                            float f31 = i24 + f18;
                            i6 = i24;
                            float f32 = p33 - 0.5f;
                            float f33 = (f32 * f29) + f31;
                            float f34 = this.U5;
                            f10 = f21;
                            f11 = min;
                            float i34 = Utilities.i((f30 - f34) / (this.V5 - f34), 1.0f, 0.0f);
                            float f35 = (0.03f * p34) + (i34 * f10) + 0.04f;
                            float min2 = (Math.min(f35, 0.09f) * this.P5) + f30;
                            f12 = f24;
                            float y = y40.y(f32, 3.0f, f23, f12);
                            float y2 = y40.y(f28, 2.0f, f23, measuredHeight);
                            if (z2) {
                                A = t3(min2, f33, y, y2, max3, p3(i33 + 15));
                                f13 = f18;
                                f14 = f17;
                                this.O5.k(min2, f33, fr1.g(p32, 0.2f, 0.38f, min2 - y, y), Math.min(f33, measuredHeight) - (((p34 * 10.0f) + 6.0f) * f23), y, y2, A, f35, o3(iArr6, q3(i29)));
                                edb edbVar4 = this.O5;
                                float abs = (Math.abs(y - min2) * 1.35f) / A;
                                edbVar4.f(Math.max(-abs, Math.min(abs, max3)));
                            } else {
                                f13 = f18;
                                f14 = f17;
                                A = cyb.A(i34, 0.16f, 0.92f, (p3(i33 + 15) * 0.16f) + 0.5f);
                                this.O5.k(min2, f33, fr1.g(p32, 0.25f, f25, f12 - min2, min2), Math.min(f33, measuredHeight) - (((p34 * 22.0f) + 8.0f) * f23), y, y2, A, f35, o3(iArr6, q3(i29)));
                            }
                            i25 = i30 + 1;
                            fArr2[i30] = (A * 0.95f) + f35;
                            i26 = i32;
                            i28 = i5 + max2;
                            f24 = f12;
                            i24 = i6;
                            f21 = f10;
                            min = f11;
                            f18 = f13;
                            f17 = f14;
                            i27 = 2400;
                            f25 = 0.3f;
                        }
                    }
                    i5 = i28;
                    f10 = f21;
                    f11 = min;
                    f14 = f17;
                    f12 = f24;
                    i25 = i30;
                    i28 = i5 + max2;
                    f24 = f12;
                    i24 = i6;
                    f21 = f10;
                    min = f11;
                    f18 = f13;
                    f17 = f14;
                    i27 = 2400;
                    f25 = 0.3f;
                }
                i24 += max2;
                f24 = f24;
                f15 = f3;
                f16 = f26;
                i25 = i25;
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
            int i35 = 0;
            int i36 = 0;
            while (i35 < i8) {
                if (i25 >= 2400) {
                    break;
                }
                int i37 = 0;
                for (int i38 = 2400; i37 < i8 && i25 < i38; i38 = 2400) {
                    int i39 = iArr[(i35 * i8) + i37];
                    int i40 = i39 >>> 24;
                    float f40 = min3;
                    if (i40 > 24) {
                        i36++;
                        int i41 = i36 * 13;
                        if (p3(i41 + 5) <= (((i40 * 0.7f) / 255.0f) + 0.3f) * f40) {
                            float p35 = p3(i41 + 6);
                            float p36 = p3(i41 + 7);
                            float p37 = p3(i41 + 8);
                            i = i8;
                            float f41 = p35 - 0.5f;
                            int i42 = i25;
                            float f42 = max2;
                            float f43 = (f41 * f42) + f38 + i37;
                            i3 = max2;
                            float f44 = f36 + i35;
                            i2 = i35;
                            float f45 = p36 - 0.5f;
                            float f46 = (f42 * f45) + f44;
                            float f47 = f43 - f3;
                            float f48 = f46 - f37;
                            float sqrt = (float) Math.sqrt((f48 * f48) + (f47 * f47));
                            if (sqrt < cm.M(1.0f)) {
                                double d = p37 * 3.141592653589793d * 2.0d;
                                float cos = (float) Math.cos(d);
                                f6 = (float) Math.sin(d);
                                f7 = cos;
                            } else {
                                f6 = f48 / sqrt;
                                f7 = f47 / sqrt;
                            }
                            float p38 = ((p3(i41 + 9) * 13.0f) + 7.0f) * f23 * (z2 ? 0.6f : 1.0f);
                            float f49 = p37 * 0.05f;
                            float f50 = f7;
                            float min4 = (Math.min(f49, 0.09f) * this.P5) + f43;
                            float y3 = y40.y(f45, 3.0f, f23, f39);
                            float y4 = y40.y(f41, 2.0f, f23, measuredHeight);
                            if (z2) {
                                f8 = f49;
                                f5 = max3;
                                p3 = t3(min4, f46, y3, y4, max3, p3(i41 + 10)) * 1.08f;
                                f4 = f23;
                                f9 = f6;
                                this.O5.k(min4, f46, fr1.g(p35, 0.2f, 0.38f, min4 - y3, y3), Math.min(f46, measuredHeight) - (((p36 * 10.0f) + 6.0f) * f4), y3, y4, p3, f8, o3(iArr6, q3(i39)));
                                edb edbVar5 = this.O5;
                                float abs2 = (Math.abs(y3 - min4) * 1.35f) / p3;
                                edbVar5.f(Math.max(-abs2, Math.min(abs2, f5)));
                            } else {
                                f8 = f49;
                                f4 = f23;
                                f9 = f6;
                                f5 = max3;
                                p3 = (p3(i41 + 10) * 0.2f) + 0.56f;
                                this.O5.k(min4, f46, fr1.g(p35, 0.25f, 0.3f, f39 - min4, min4), Math.min(f46, measuredHeight) - (((p36 * 22.0f) + 8.0f) * f4), y3, y4, p3, f8, o3(iArr6, q3(i39)));
                            }
                            edb edbVar6 = this.O5;
                            int i43 = edbVar6.D;
                            int i44 = ((i43 + r15) - 1) % edbVar6.c;
                            edbVar6.x[i44] = f50 * p38;
                            edbVar6.y[i44] = f9 * p38;
                            i4 = i42 + 1;
                            fArr2[i42] = (p3 * 0.95f) + f8;
                            i37 += i3;
                            i25 = i4;
                            max3 = f5;
                            f23 = f4;
                            min3 = f40;
                            i8 = i;
                            max2 = i3;
                            i35 = i2;
                        }
                    }
                    i = i8;
                    i2 = i35;
                    f4 = f23;
                    i3 = max2;
                    i4 = i25;
                    f5 = max3;
                    i37 += i3;
                    i25 = i4;
                    max3 = f5;
                    f23 = f4;
                    min3 = f40;
                    i8 = i;
                    max2 = i3;
                    i35 = i2;
                }
                int i45 = max2;
                i35 += i45;
                max3 = max3;
                f23 = f23;
                min3 = min3;
                i8 = i8;
                i25 = i25;
                max2 = i45;
            }
            if (i25 == 0) {
                createBitmap.recycle();
                return null;
            }
            Arrays.sort(fArr2, 0, i25);
            int i46 = i25 - 1;
            float f51 = i25;
            this.X5 = fArr2[Math.min(i46, (int) (0.72f * f51))] * 1000.0f;
            float f52 = fArr2[Math.min(i46, (int) (f51 * 0.95f))] * 1000.0f;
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
            y2();
            float f54 = this.Y5 + 260.0f + 16.0f;
            ValueAnimator ofFloat = ValueAnimator.ofFloat(0.0f, f54);
            ofFloat.setDuration((long) f54);
            ofFloat.setInterpolator(new LinearInterpolator());
            ofFloat.addUpdateListener(new ux1(this, this.d2, cm.M(3.0f) + cm.M(12.0f), this.F2));
            ofFloat.addListener(new sy1(this));
            return ofFloat;
        } catch (Throwable unused) {
            return null;
        }
    }

    public final void e1(TL_keyboard.KeyboardButton keyboardButton) {
        zw1 zw1Var;
        boolean z = this.L3 != null && (zw1Var = this.H3) != null && zw1Var.A4 && zw1Var.c() == ((long) this.L3.f1());
        ug7 ug7Var = ((this.L3 == null || z) && !vr0.d(this.U, this.I3)) ? gl3.y(this.I3) ? this.e3 : null : this.L3;
        ug7 ug7Var2 = this.L3;
        if (ug7Var2 == null || z) {
            ug7Var2 = this.e3;
        }
        boolean u0 = u0(keyboardButton, ug7Var, ug7Var2, null);
        if (this.L3 == null || z) {
            ug7 ug7Var3 = this.e3;
            if (ug7Var3 != null && ug7Var3.k.reply_markup.single_use) {
                if (u0) {
                    r1();
                } else {
                    k2(0, 0, true, true);
                }
                ep7.s1(this.U).d4.edit().putInt("answered_" + getTopicKeyString(), this.e3.f1()).commit();
            }
        } else {
            r1();
            M1(this.O3, true, false);
        }
        c12 c12Var = this.R3;
        if (c12Var != null) {
            c12Var.o(null, true, 0, 0, 0L);
        }
    }

    public final void e2(boolean z, boolean z2) {
        b9d b9dVar;
        if (!this.M1 || (b9dVar = this.V1) == null) {
            this.W1 = false;
            return;
        }
        if (this.W1 == z && z2) {
            return;
        }
        this.W1 = z;
        vl9 vl9Var = this.l1;
        if (vl9Var != null) {
            b9dVar.c(Math.round(Math.max(1.0f, (vl9Var.w - vl9Var.s) * vl9Var.r)));
        }
        if (z) {
            cm.r(this.Z1);
        } else if (this.V1.c.hasFocus()) {
            cm.w1(this.V1.c);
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
            ofFloat.addUpdateListener(new qx1(this, (byte) 17));
            this.Y1.setDuration(360L);
            this.Y1.setInterpolator(i83.h);
            this.Y1.start();
        } else {
            v(f);
        }
        M2();
        l lVar = this.G2;
        if (lVar != null) {
            lVar.invalidate();
        }
    }

    public final void e3() {
        RectF rectF = this.r8;
        RectF rectF2 = this.q8;
        int[] iArr = this.U7;
        int[] iArr2 = this.V7;
        Bitmap bitmap = this.o8;
        if (bitmap != null) {
            bitmap.recycle();
            this.o8 = null;
        }
        jz1 jz1Var = this.j1;
        if (jz1Var == null || jz1Var.getWidth() <= 0 || jz1Var.getHeight() <= 0 || !jz1Var.isShown()) {
            return;
        }
        try {
            this.o8 = Bitmap.createBitmap(jz1Var.getWidth(), jz1Var.getHeight(), Bitmap.Config.ARGB_8888);
            jz1Var.draw(new Canvas(this.o8));
            jz1Var.getLocationInWindow(iArr2);
            getLocationInWindow(iArr);
            rectF2.set(iArr2[0] - iArr[0], iArr2[1] - iArr[1], r7 + jz1Var.getWidth(), (iArr2[1] - iArr[1]) + jz1Var.getHeight());
            rectF.set(rectF2);
            if (jz1Var.a0) {
                jz1Var.g(rectF);
                float e = jz1Var.e();
                rectF.left = e;
                rectF.right = Math.max(e, jz1Var.f());
                rectF.offset(rectF2.left, rectF2.top);
            }
        } catch (Throwable unused) {
            this.o8 = null;
        }
    }

    public final void f0() {
        k9 = new WeakReference(this);
        l lVar = this.G2;
        l4b l4bVar = this.e2;
        if (lVar == null) {
            l lVar2 = new l(this, getContext());
            this.G2 = lVar2;
            lVar2.setVisibility(8);
            l4bVar.addView(this.G2, zdf.e(-1, -2, 80));
        }
        if (this.F2 != null) {
            return;
        }
        RecordCircle recordCircle = new RecordCircle(getContext());
        this.F2 = recordCircle;
        recordCircle.setVisibility(8);
        l4bVar.addView(this.F2, zdf.e(-1, -2, 80));
        n nVar = new n(this, getContext());
        this.M7 = nVar;
        l4bVar.addView(nVar, l4bVar.indexOfChild(this.F2), zdf.e(v18.P2, v18.P2, 51));
    }

    public final sc f1() {
        sc scVar = new sc(getContext());
        Drawable drawable = (Drawable) scVar.b;
        scVar.setBounds(0, 0, drawable.getIntrinsicWidth(), drawable.getIntrinsicHeight());
        cm.g3(new rc(scVar, (byte) 2), 160L);
        return scVar;
    }

    public final void f2(boolean z) {
        zw1 zw1Var;
        ns3 ns3Var;
        byte b = 1;
        boolean z2 = (z || this.v2) && (zw1Var = this.H3) != null && !zw1Var.B() && ((ns3Var = this.m1) == null || !ns3Var.q());
        if (this.w6 != z2) {
            if (z2) {
                ep7.s1(this.U).Q1().b();
            }
            this.w6 = z2;
            ImageView imageView = this.l2;
            imageView.setVisibility(0);
            imageView.animate().alpha(z2 ? 1.0f : 0.0f).scaleX(z2 ? 1.0f : 0.6f).scaleY(z2 ? 1.0f : 0.6f).setInterpolator(i83.h).setDuration(420L).withEndAction(new xx1(this, z2, b)).start();
            if (!z2) {
                pr5 pr5Var = this.Q;
                if (pr5Var != null) {
                    pr5Var.f(true);
                    this.Q = null;
                    return;
                }
                return;
            }
            sc scVar = this.k2;
            Objects.requireNonNull(scVar);
            imageView.postDelayed(new rc(scVar, (byte) 1), 220L);
            pr5 pr5Var2 = this.Q;
            if (pr5Var2 != null) {
                pr5Var2.f(true);
                this.Q = null;
            }
            if (ep7.e1().getInt("aihintshown", 0) < 3) {
                pr5 pr5Var3 = new pr5(getContext(), 3);
                this.Q = pr5Var3;
                pr5Var3.r(true);
                this.Q.v(on6.M0(2131754989, null));
                setHintGlass(this.Q);
                this.Q.q(0.0f, (imageView.getWidth() / 2.0f) + cm.M(4.0f));
                addView(this.Q, zdf.d(-1, 200.0f, 48, 0.0f, -196.0f, 0.0f, 0.0f));
                pr5 pr5Var4 = this.Q;
                pr5Var4.u0 = new by1(this, pr5Var3, b);
                pr5Var4.d = 4000L;
                pr5Var4.x();
                ep7.e1().edit().putInt("aihintshown", ep7.e1().getInt("aihintshown", 0) + 1).apply();
            }
        }
    }

    public final void f3(long j) {
        ValueAnimator valueAnimator = this.J7;
        if (valueAnimator != null) {
            valueAnimator.removeAllListeners();
            this.J7.removeAllUpdateListeners();
            this.J7.cancel();
        }
        this.E7 = 1.0f;
        ValueAnimator ofFloat = ValueAnimator.ofFloat(1.0f, 0.0f);
        this.J7 = ofFloat;
        ofFloat.addUpdateListener(new qx1(this, (byte) 0));
        this.J7.setStartDelay(j);
        this.J7.setDuration(this.n8 ? 250L : 200L);
        this.J7.setInterpolator(this.n8 ? i83.j : i83.h);
        this.J7.addListener(new ty1(this, (byte) 14));
        this.J7.start();
    }

    public final void g0() {
        if (this.h1 != null || getContext() == null) {
            return;
        }
        b6 b6Var = new b6(getContext(), (byte) 5);
        this.h1 = b6Var;
        b6Var.setClipChildren(false);
        this.h1.setVisibility(8);
        this.q2.addView(this.h1, zdf.c(44.0f, -1));
        this.h1.setOnTouchListener(new s8((byte) 26));
        b6 b6Var2 = this.h1;
        SlideTextView slideTextView = new SlideTextView(getContext());
        this.c2 = slideTextView;
        b6Var2.addView(slideTextView, zdf.d(-1, -1.0f, 0, 45.0f, 0.0f, 0.0f, 0.0f));
        LinearLayout linearLayout = new LinearLayout(getContext());
        this.d = linearLayout;
        linearLayout.setOrientation(0);
        this.d.setPadding(cm.M(13.0f), 0, 0, 0);
        this.d.setFocusable(false);
        LinearLayout linearLayout2 = this.d;
        i12 i12Var = new i12(this, getContext());
        this.d2 = i12Var;
        linearLayout2.addView(i12Var, zdf.t(28, 28, 16, 0, 0, 0, 0));
        this.d2.e(k0());
        this.d2.setOnClickListener(new tx1(this, (byte) 0));
        LinearLayout linearLayout3 = this.d;
        m12 m12Var = new m12(this, getContext());
        this.c1 = m12Var;
        linearLayout3.addView(m12Var, zdf.t(-1, -1, 16, 6, 0, 0, 0));
        this.h1.addView(this.d, zdf.e(-1, -1, 16));
    }

    public final float g1(FrameLayout frameLayout) {
        float measuredHeight = getMeasuredHeight() - this.W8.f;
        float f = 0.0f;
        View view = frameLayout;
        while (view != null) {
            if (view == this) {
                return measuredHeight - f;
            }
            f += view.getTranslationY() + view.getTop();
            view = view.getParent() instanceof View ? (View) view.getParent() : null;
        }
        return frameLayout.getHeight() - cm.M(44.0f);
    }

    public final void g2(boolean z) {
        if (this.Q2 || this.N0 == null || getWidth() == 0) {
            return;
        }
        yz1 yz1Var = this.I0;
        Editable text = yz1Var != null ? yz1Var.getText() : null;
        if (text == null || TextUtils.isEmpty(text.toString().trim()) || this.T3 != null || Z0()) {
            return;
        }
        StringBuilder sb = new StringBuilder(z ? "airewritehint_on_" : "airewritehint_off_");
        long j = i9;
        byte b = 0;
        if (j == 0) {
            try {
                j = org.telegram.messenger.a.b.getPackageManager().getPackageInfo(org.telegram.messenger.a.b.getPackageName(), 0).lastUpdateTime;
                i9 = j;
            } catch (Exception unused) {
                j = 1;
                i9 = 1L;
            }
        }
        sb.append(j);
        String sb2 = sb.toString();
        SharedPreferences e1 = ep7.e1();
        if (e1.getInt(sb2, 0) < 2) {
            pr5 pr5Var = this.I6;
            if (pr5Var != null && pr5Var.c0 && this.J6 == z) {
                return;
            }
            byte b2 = 1;
            e1.edit().putInt(sb2, e1.getInt(sb2, 0) + 1).apply();
            this.J6 = z;
            pr5 pr5Var2 = this.I6;
            if (pr5Var2 != null) {
                pr5Var2.f(true);
                this.I6 = null;
            }
            pr5 pr5Var3 = new pr5(getContext(), 3);
            this.I6 = pr5Var3;
            pr5Var3.s(13.0f);
            setHintGlass(pr5Var3);
            pr5Var3.r(true);
            pr5Var3.v(cm.V2(on6.M0(z ? 2131755005 : 2131755006, null)));
            addView(pr5Var3, zdf.d(-1, 200.0f, 48, 0.0f, 0.0f, 0.0f, 0.0f));
            y1(pr5Var3);
            getViewTreeObserver().addOnPreDrawListener(new y(this, pr5Var3, b2));
            pr5Var3.u0 = new by1(this, pr5Var3, b);
            pr5Var3.d = 3500L;
            pr5Var3.x();
        }
    }

    public final void g3(boolean z) {
        jz1 jz1Var = this.j1;
        if (jz1Var == null || !(jz1Var.getLayoutParams() instanceof FrameLayout.LayoutParams)) {
            return;
        }
        FrameLayout.LayoutParams layoutParams = (FrameLayout.LayoutParams) this.j1.getLayoutParams();
        int M = cm.M((z || this.M1) ? 45.0f : 56.0f);
        int M2 = cm.M((z || this.M1) ? 5.0f : 8.0f);
        if (layoutParams.leftMargin == M && layoutParams.rightMargin == M2) {
            return;
        }
        layoutParams.leftMargin = M;
        layoutParams.rightMargin = M2;
        this.j1.setLayoutParams(layoutParams);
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

    public ex1 getBotWebViewButton() {
        if (this.o0 == null) {
            ex1 ex1Var = new ex1(getContext());
            this.o0 = ex1Var;
            ex1Var.setVisibility(8);
            X();
            this.o0.setBotMenuButton(this.p0);
            this.q2.addView(this.o0, zdf.e(-1, -1, 80));
        }
        return this.o0;
    }

    public int getCursorPosition() {
        yz1 yz1Var = this.I0;
        if (yz1Var == null) {
            return 0;
        }
        return yz1Var.getSelectionStart();
    }

    public CharSequence getDraftMessage() {
        if (this.R2 != null) {
            if (TextUtils.isEmpty(this.N2)) {
                return null;
            }
            return this.N2;
        }
        if (this.I0 == null || !N0()) {
            return null;
        }
        return this.I0.getText();
    }

    @Override // exb
    public float getEditFieldBottomOffset() {
        if (this.I0 == null) {
            return 0.0f;
        }
        return ((FrameLayout.LayoutParams) r1.getLayoutParams()).bottomMargin - cm.M(1.5f);
    }

    @Override // exb
    public Editable getEditText() {
        yz1 yz1Var = this.I0;
        if (yz1Var == null) {
            return null;
        }
        return yz1Var.getText();
    }

    public ug7 getEditingMessageObject() {
        return this.R2;
    }

    public long getEffectId() {
        return this.y8;
    }

    public View getEmojiButton() {
        return this.U0;
    }

    public int getEmojiPadding() {
        return this.s3;
    }

    public i84 getEmojiView() {
        return this.Y0;
    }

    public float getExitTransition() {
        return this.d5;
    }

    @Override // exb
    public CharSequence getFieldText() {
        if (this.I0 == null || !N0()) {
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
        yg7 yg7Var;
        wg7 wg7Var;
        zw1 zw1Var = this.H3;
        int size = (zw1Var == null || (yg7Var = zw1Var.A5) == null || (wg7Var = yg7Var.b) == null) ? 0 : wg7Var.g.size();
        yz1 yz1Var = this.I0;
        if (yz1Var == null || TextUtils.isEmpty(yz1Var.getText())) {
            if (this.V3 == null) {
            }
            size++;
        } else {
            String obj = this.I0.getText().toString();
            iu3 iu3Var = noa.M;
            String trim = obj.trim();
            if (trim.length() != 0) {
                while (obj.startsWith("\n")) {
                    obj = obj.substring(1);
                }
                while (obj.endsWith("\n")) {
                    obj = xv2.n(1, 0, obj);
                }
                trim = obj;
            }
            int t1 = ep7.s1(this.V.a).t1();
            if (trim.length() != 0) {
                size += (int) Math.ceil(trim.length() / t1);
            }
            size++;
        }
        return Math.max(1, size);
    }

    public RecordCircle getRecordCircle() {
        return this.F2;
    }

    public long getRecordTimerStartTime() {
        m12 m12Var = this.c1;
        if (m12Var == null || !m12Var.a) {
            return 0L;
        }
        return m12Var.d;
    }

    public ug7 getReplyingMessageObject() {
        return this.L3;
    }

    public int getRestingFieldHeight() {
        yz1 yz1Var = this.I0;
        if (yz1Var == null) {
            return cm.M(44.0f);
        }
        FrameLayout.LayoutParams layoutParams = (FrameLayout.LayoutParams) yz1Var.getLayoutParams();
        return Math.max(cm.M(44.0f), this.I0.getLineHeight() + this.I0.getPaddingBottom() + this.I0.getPaddingTop() + layoutParams.topMargin + layoutParams.bottomMargin);
    }

    public int getSelectionLength() {
        yz1 yz1Var = this.I0;
        if (yz1Var == null) {
            return 0;
        }
        try {
            return yz1Var.getSelectionEnd() - this.I0.getSelectionStart();
        } catch (Exception e) {
            pj4.g(e, true);
            return 0;
        }
    }

    public View getSendButton() {
        return getSendButtonInternal().getVisibility() == 0 ? getSendButtonInternal() : this.d1;
    }

    public View getSendButtonInternal() {
        return this.N0;
    }

    public ij7 getSendMessageSuggestionParams() {
        zw1 zw1Var = this.H3;
        if (zw1Var != null) {
            return zw1Var.B5;
        }
        return null;
    }

    public long getSendMonoForumPeerId() {
        zw1 zw1Var = this.H3;
        if (zw1Var != null) {
            return zw1Var.p7();
        }
        return 0L;
    }

    public zoa getSenderSelectView() {
        return this.t0;
    }

    public l4b getSizeNotifierLayout() {
        return this.e2;
    }

    public float getSlideToCancelProgress() {
        return this.a5;
    }

    public CharSequence getSlowModeTimer() {
        if (this.K0 > 0) {
            return ((t3b) this.J0.c).getText();
        }
        return null;
    }

    public long getStarsPrice() {
        zw1 zw1Var = this.H3;
        return zw1Var != null ? zw1Var.getMessagesController().M1(zw1Var.a()) : ep7.s1(this.U).M1(this.I3);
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
        tL_textWithEntities.entities = l47.d0(ztc.w0).Y(charSequenceArr, true, true);
        tL_textWithEntities.text = charSequenceArr[0].toString();
        return tL_textWithEntities;
    }

    public float getTopViewEnterProgress() {
        return this.X8.e;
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

    public qoc getTrendingStickersAlert() {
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
            this.I8 = i;
            this.J8 = SystemClock.uptimeMillis();
            return this.n5;
        }
        if (SystemClock.uptimeMillis() - this.J8 < 700) {
            return this.I8;
        }
        return 0.0f;
    }

    public final void h0() {
        if (this.B2 != null || this.H3 == null) {
            return;
        }
        Drawable mutate = getContext().getResources().getDrawable(R.drawable.input_calendar1).mutate();
        Drawable mutate2 = getContext().getResources().getDrawable(R.drawable.input_calendar2).mutate();
        int i = j6c.Fl;
        PorterDuff.Mode mode = PorterDuff.Mode.MULTIPLY;
        f6c f6cVar = this.N4;
        m7c.x(this, mutate, i, f6cVar, mode);
        m7c.x(this, mutate2, j6c.Uf, f6cVar, mode);
        pq2 pq2Var = new pq2(mutate, mutate2);
        hz1 hz1Var = new hz1(this, getContext());
        this.B2 = hz1Var;
        hz1Var.setImageDrawable(pq2Var);
        this.B2.setVisibility(8);
        this.B2.setContentDescription(on6.M0(2131745452, null));
        this.B2.setScaleType(ImageView.ScaleType.CENTER);
        hz1 hz1Var2 = this.B2;
        int i2 = j6c.c6;
        m7c.R(hz1Var2, j6c.c0(L0(i2), 1, -1), null, m7c.M(i2), f6cVar);
        this.q2.addView(this.B2, 2, zdf.e(44, 44, 85));
        this.B2.setOnClickListener(new tx1(this, (byte) 7));
        this.B2.setTranslationX(0.0f);
    }

    public final void h2() {
        zw1 zw1Var = this.H3;
        if (zw1Var == null || !dg2.V(zw1Var.e)) {
            return;
        }
        d51.b0(zw1Var).f(ep7.s1(this.U).q4.r1.f(), new ox1(this, (byte) 15)).j();
    }

    public final float h3() {
        return i83.f.getInterpolation(Utilities.i(((SystemClock.uptimeMillis() - this.m8) - 60.0f) / 220.0f, 1.0f, 0.0f));
    }

    @Override // android.view.View
    public final boolean hasOverlappingRendering() {
        return false;
    }

    public final void i0() {
        if (this.t0 != null || getContext() == null) {
            return;
        }
        zoa zoaVar = new zoa(getContext());
        ImageReceiver imageReceiver = new ImageReceiver(zoaVar);
        zoaVar.a = imageReceiver;
        zoaVar.b = new ld0((f6c) null);
        zoaVar.d = new Paint(1);
        Paint paint = new Paint(1);
        zoaVar.e = paint;
        imageReceiver.p0(cm.M(28.0f));
        paint.setStrokeWidth(cm.M(2.0f));
        paint.setStrokeCap(Paint.Cap.ROUND);
        paint.setStyle(Paint.Style.STROKE);
        zoaVar.updateColors();
        zoaVar.setContentDescription(on6.a0("AccDescrSendAsPeer", null, 2131754770, ""));
        this.t0 = zoaVar;
        zoaVar.setOnClickListener(new tx1(this, (byte) 2));
        this.t0.setVisibility(8);
        this.q2.addView(this.t0, zdf.d(36, 36.0f, 83, 4.66f, 4.0f, 4.66f, 4.0f));
    }

    public final void i1() {
        l(false);
        s8d s8dVar = this.u1;
        byte b = 1;
        if (s8dVar != null) {
            s8dVar.j("destroy", true);
            v8d v8dVar = s8dVar.h;
            if (v8dVar != null) {
                cm.E2(v8dVar);
                s8dVar.h = null;
            }
            j8d j8dVar = s8dVar.R;
            if (j8dVar != null) {
                cm.E2(j8dVar);
                s8dVar.R = null;
            }
            this.u1 = null;
        }
        if (this.p1) {
            this.p1 = false;
            DictationAsr.i0(this.t1);
        }
        ns3 ns3Var = this.m1;
        if (ns3Var != null) {
            DictationAsr.i0(ns3Var.q0);
            ns3Var.o();
            vt3 vt3Var = ns3Var.I;
            if (vt3Var != null) {
                vt3Var.a();
            }
            dd2 dd2Var = ns3Var.e0;
            if (dd2Var != null) {
                dd2Var.f = null;
            }
            cm.E2(ns3Var.s);
            cm.E2(ns3Var.w);
            this.m1 = null;
        }
        vl9 vl9Var = this.l1;
        if (vl9Var != null) {
            vl9Var.W = true;
            b0d b0dVar = vl9Var.n;
            if (b0dVar != null) {
                b0dVar.t0(false);
                vl9Var.n.l0();
                vl9Var.n = null;
            }
        }
        if (this.l1 != null && this.T3 != null) {
            l47 d0 = l47.d0(this.U);
            long j = this.I3;
            zw1 zw1Var = this.H3;
            long c = (zw1Var == null || !zw1Var.A4) ? 0L : zw1Var.c();
            vl9 vl9Var2 = this.l1;
            float audioLeft = vl9Var2 == null ? 0.0f : vl9Var2.getAudioLeft();
            vl9 vl9Var3 = this.l1;
            d0.e2(j, c, audioLeft, vl9Var3 == null ? 1.0f : vl9Var3.getAudioRight());
        }
        this.Q2 = true;
        v18.f(this.U).n(this, v18.n2);
        v18.f(this.U).n(this, v18.q2);
        v18.f(this.U).n(this, v18.r2);
        v18.f(this.U).n(this, v18.o2);
        v18.f(this.U).n(this, v18.Z5);
        v18.f(this.U).n(this, v18.p2);
        v18.f(this.U).n(this, v18.m2);
        v18.f(this.U).n(this, v18.s);
        v18.f(this.U).n(this, v18.t2);
        v18.f(this.U).n(this, v18.v2);
        v18.f(this.U).n(this, v18.g2);
        v18.f(this.U).n(this, v18.B0);
        v18.f(this.U).n(this, v18.K);
        v18.f(this.U).n(this, v18.p1);
        v18.f(this.U).n(this, v18.u2);
        v18.f(this.U).n(this, v18.U2);
        v18.f(this.U).n(this, v18.b3);
        v18.f(this.U).n(this, v18.k5);
        v18.f(this.U).n(this, v18.T3);
        v18.e().n(this, v18.n4);
        s02 s02Var = this.Y0;
        if (s02Var != null) {
            s02Var.z();
        }
        iy1 iy1Var = this.L0;
        if (iy1Var != null) {
            cm.r(iy1Var);
            this.L0 = null;
        }
        PowerManager.WakeLock wakeLock = this.i3;
        if (wakeLock != null) {
            try {
                wakeLock.release();
                this.i3 = null;
            } catch (Exception e) {
                pj4.g(e, true);
            }
        }
        if (this.o3 && !this.g1) {
            cm.f3(new p9(this.G3, b));
        }
        l4b l4bVar = this.e2;
        if (l4bVar != null) {
            l4bVar.setDelegate(null);
        }
        oz1 oz1Var = this.u0;
        if (oz1Var != null) {
            oz1Var.e = false;
            oz1Var.dismiss();
        }
    }

    public boolean i2(Runnable runnable) {
        return false;
    }

    public final boolean i3() {
        return this.g1 && this.W2;
    }

    public final void j(TLRPC.Document document) {
        l47.d0(this.U).c(document, (int) (System.currentTimeMillis() / 1000), true);
        s02 s02Var = this.Y0;
        if (s02Var == null || document == null) {
            return;
        }
        boolean isEmpty = s02Var.m1.isEmpty();
        s02Var.W();
        if (isEmpty) {
            s02Var.X(false);
        }
    }

    public final void j0() {
        ValueAnimator valueAnimator = this.V6;
        if (valueAnimator != null) {
            valueAnimator.cancel();
            this.V6 = null;
        }
        if (!this.x3) {
            q0(false, false);
            return;
        }
        if (this.T6) {
            this.U6 = 1.0f;
            this.K1 = SystemClock.uptimeMillis() + 1500;
        }
        this.T6 = false;
    }

    public final void j2() {
        k2(1, 0, true, true);
    }

    public final long j3(String str, Runnable runnable) {
        long j;
        hq1 hq1Var;
        RecordCircle recordCircle;
        if (!TextUtils.isEmpty(str)) {
            this.S6 = true;
        }
        try {
            if (!this.x3 && this.T3 != null) {
                D1();
                if (runnable == null) {
                    j = 420;
                    if (!this.x3 || ((recordCircle = this.F2) != null && ChatActivityEnterView.this.m5)) {
                        this.a2 = 0L;
                        this.G1 = true;
                        G();
                    }
                    hq1Var = new hq1(this, str, runnable, (byte) 6);
                    if (j <= 0 || runnable == null) {
                        cm.g3(hq1Var, j);
                        return j;
                    }
                    hq1Var.run();
                    return j;
                }
            }
            G();
            hq1Var = new hq1(this, str, runnable, (byte) 6);
            if (j <= 0) {
            }
            cm.g3(hq1Var, j);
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

    public final void k(TLRPC.Document document) {
        a0();
        s02 s02Var = this.Y0;
        int i = s02Var.g1;
        l47.d0(i).d(0, null, document, (int) (System.currentTimeMillis() / 1000), false);
        boolean isEmpty = s02Var.n1.isEmpty();
        s02Var.n1 = l47.d0(i).j0(0, true);
        a84 a84Var = s02Var.C0;
        if (a84Var != null) {
            a84Var.f();
        }
        if (isEmpty) {
            s02Var.X(false);
        }
    }

    public final boolean k0() {
        if (this.o1) {
            return (this.W2 && this.g1) ? false : true;
        }
        return false;
    }

    public final void k1() {
        this.b3 = true;
        s8d s8dVar = this.u1;
        if (s8dVar != null) {
            s8dVar.j("chat paused", true);
        }
        if (k0() && this.x3) {
            o0();
        }
        oz1 oz1Var = this.u0;
        if (oz1Var != null) {
            oz1Var.e = false;
            oz1Var.dismiss();
        }
        if (this.r3) {
            this.d3 = true;
        }
        iy1 iy1Var = new iy1(this, (byte) 10);
        this.i7 = iy1Var;
        cm.g3(iy1Var, 500L);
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
            ro roVar = this.C4;
            iz1 iz1Var = this.P4;
            Property property = View.TRANSLATION_Y;
            byte b2 = 1;
            boolean z5 = false;
            boolean z6 = false;
            if (i == 1) {
                if (i2 == 0) {
                    if (this.G3 == null && this.Y0 == null) {
                        return;
                    } else {
                        a0();
                    }
                }
                if (i2 == 0) {
                    x();
                    if (this.a1) {
                        this.Y0.getVisibility();
                    }
                    this.Y0.setVisibility(0);
                    this.a1 = true;
                    p02 p02Var = this.z2;
                    if (p02Var == null || p02Var.getVisibility() == 8) {
                        i3 = 0;
                    } else {
                        this.z2.setVisibility(8);
                        this.b1 = false;
                        i3 = this.z2.getMeasuredHeight();
                    }
                    this.Y0.setShowing(true);
                    s02 s02Var = this.Y0;
                    this.g4 = 0;
                    viewGroup = s02Var;
                } else if (i2 == 1) {
                    if (this.b1) {
                        this.z2.getVisibility();
                    }
                    this.b1 = true;
                    s02 s02Var2 = this.Y0;
                    if (s02Var2 == null || s02Var2.getVisibility() == 8) {
                        i4 = 0;
                    } else {
                        this.f2.removeView(this.Y0);
                        this.Y0.setVisibility(8);
                        this.Y0.setShowing(false);
                        this.a1 = false;
                        i4 = this.Y0.getMeasuredHeight();
                    }
                    this.z2.setVisibility(0);
                    p02 p02Var2 = this.z2;
                    this.g4 = 1;
                    ep7.s1(this.U).d4.edit().remove("closed_botkeyboard_" + getTopicKeyString()).apply();
                    i3 = i4;
                    viewGroup = p02Var2;
                } else {
                    i3 = 0;
                    viewGroup = null;
                }
                this.X2 = i2;
                if (this.p3 <= 0) {
                    f = 200.0f;
                    this.p3 = ep7.d1().getInt("kbd_height", cm.M(200.0f));
                } else {
                    f = 200.0f;
                }
                int i5 = this.q3;
                if (i5 <= 0) {
                    i5 = ep7.d1().getInt("kbd_height_land3", cm.M(f));
                    this.q3 = i5;
                }
                Point point = cm.q;
                if (point.x <= point.y) {
                    i5 = this.p3;
                }
                zw1 zw1Var = this.H3;
                if (zw1Var != null && zw1Var.getParentLayout() != null) {
                    i5 -= ((ActionBarLayout) zw1Var.getParentLayout()).t(false);
                }
                if (i2 == 1) {
                    i5 = Math.min(this.z2.getKeyboardHeight(), i5);
                }
                p02 p02Var3 = this.z2;
                if (p02Var3 != null) {
                    p02Var3.setPanelHeight(i5);
                }
                if (viewGroup != null && this.U8 == null) {
                    FrameLayout.LayoutParams layoutParams = (FrameLayout.LayoutParams) viewGroup.getLayoutParams();
                    layoutParams.height = i5;
                    viewGroup.setLayoutParams(layoutParams);
                }
                if (!cm.E) {
                    cm.w1(this.I0);
                }
                l4b l4bVar = this.e2;
                if (l4bVar != null) {
                    this.s3 = i5;
                    l4bVar.requestLayout();
                    Q1(true, true);
                    u2(true);
                    n1();
                    if (this.a3 && !this.r3 && i5 != i3 && z) {
                        iy1 iy1Var = new iy1(this, b2);
                        if (this.w) {
                            this.x = iy1Var;
                        } else {
                            AnimatorSet animatorSet = new AnimatorSet();
                            this.Z0 = animatorSet;
                            float f2 = i5 - i3;
                            if (this.U8 != null) {
                                animatorSet.playTogether(ValueAnimator.ofFloat(f2, 0.0f));
                            } else {
                                viewGroup.setTranslationY(f2);
                                this.Z0.playTogether(ObjectAnimator.ofFloat(viewGroup, (Property<ViewGroup, Float>) property, f2, 0.0f));
                            }
                            this.Z0.setInterpolator(kb.w);
                            this.Z0.setDuration(250L);
                            this.Z0.addListener(new v5((Object) this, (Object) iy1Var, (byte) 10));
                            cm.g3(iz1Var, 50L);
                            roVar.d();
                        }
                        requestLayout();
                    }
                }
                hod hodVar = this.U8;
                if (hodVar != null) {
                    ((kod) hodVar).h(i5);
                }
            } else {
                if (this.U0 != null) {
                    Q1(false, true);
                }
                this.X2 = -1;
                s02 s02Var3 = this.Y0;
                if (s02Var3 != null) {
                    if (i == 2 && !cm.D && !cm.E) {
                        this.y4 = false;
                        c12 c12Var = this.R3;
                        if (c12Var != null) {
                            c12Var.h(0.0f);
                        }
                        this.f2.removeView(this.Y0);
                        this.Y0 = null;
                    } else if (!this.a3 || this.r3 || this.r4) {
                        c12 c12Var2 = this.R3;
                        if (c12Var2 != null) {
                            c12Var2.h(0.0f);
                        }
                        z5 = false;
                        this.s3 = 0;
                        this.f2.removeView(this.Y0);
                        this.Y0.setVisibility(8);
                        this.Y0.setShowing(false);
                    } else {
                        this.a1 = true;
                        this.g4 = 0;
                        s02Var3.setShowing(false);
                        jy1 jy1Var = new jy1(this, i, z6 ? 1 : 0);
                        if (this.w) {
                            z3 = false;
                            this.x = jy1Var;
                        } else {
                            AnimatorSet animatorSet2 = new AnimatorSet();
                            this.Z0 = animatorSet2;
                            hod hodVar2 = this.U8;
                            s02 s02Var4 = this.Y0;
                            if (hodVar2 != null) {
                                z3 = false;
                                animatorSet2.playTogether(ValueAnimator.ofFloat(s02Var4.getMeasuredHeight()), ValueAnimator.ofFloat(0.0f, 1.0f));
                            } else {
                                z3 = false;
                                animatorSet2.playTogether(ObjectAnimator.ofFloat(s02Var4, (Property<s02, Float>) property, s02Var4.getMeasuredHeight()));
                            }
                            this.Z0.setInterpolator(kb.w);
                            this.Z0.setDuration(250L);
                            roVar.d();
                            this.Z0.addListener(new v5((Object) this, (Object) jy1Var, (byte) 11));
                        }
                        cm.g3(iz1Var, 50L);
                        requestLayout();
                        z5 = z3;
                    }
                    this.a1 = z5;
                }
                p02 p02Var4 = this.z2;
                if (p02Var4 != null && p02Var4.getVisibility() == 0) {
                    if (i != 2 || cm.D || cm.E) {
                        if (this.a3 && !this.r3) {
                            if (this.b1) {
                                this.g4 = 1;
                            }
                            AnimatorSet animatorSet3 = new AnimatorSet();
                            this.Z0 = animatorSet3;
                            hod hodVar3 = this.U8;
                            p02 p02Var5 = this.z2;
                            if (hodVar3 != null) {
                                b = 0;
                                animatorSet3.playTogether(ValueAnimator.ofFloat(p02Var5.getMeasuredHeight()));
                            } else {
                                b = 0;
                                animatorSet3.playTogether(ObjectAnimator.ofFloat(p02Var5, (Property<p02, Float>) property, p02Var5.getMeasuredHeight()));
                            }
                            this.Z0.setInterpolator(kb.w);
                            this.Z0.setDuration(250L);
                            this.Z0.addListener(new ry1(this, i, b));
                            roVar.d();
                            cm.g3(iz1Var, 50L);
                            requestLayout();
                        } else if (!this.c4) {
                            this.z2.setVisibility(8);
                        }
                    }
                    this.b1 = false;
                }
                if (i2 == 1 && this.e3 != null) {
                    ep7.s1(this.U).d4.edit().putInt("closed_botkeyboard_" + getTopicKeyString(), this.e3.f1()).apply();
                }
                u2(true);
                hod hodVar4 = this.U8;
                if (hodVar4 != null) {
                    ((kod) hodVar4).i(z2);
                }
            }
            if (this.p4 || this.q4) {
                P(true);
            }
            if (!this.r4 || i == 1) {
                z4 = false;
            } else {
                z4 = false;
                c2(false, false, false, true);
            }
            z2(z4);
            I();
        }
    }

    public final void k3() {
        qt3 qt3Var;
        if (this.u1 == null || this.S || gl3.B(this.I3)) {
            return;
        }
        n07 n07Var = new n07();
        s8d s8dVar = this.u1;
        di2 di2Var = new di2(n07Var, (byte) 15);
        if (s8dVar.Q && s8dVar.c == 2) {
            if (s8dVar.L != null) {
                s8dVar.h(true);
            }
            if (ep7.e1().getBoolean("voice_field_save_text", true)) {
                n7 n7Var = s8dVar.e0;
                if (n7Var == null && s8dVar.m0 == null && (qt3Var = s8dVar.f) != null) {
                    s8dVar.f = null;
                    if (bpf.a == s8dVar) {
                        bpf.a = null;
                    }
                    es3 es3Var = s8dVar.d;
                    if (es3Var != null) {
                        es3Var.d();
                    }
                    s8dVar.K = qt3Var;
                    s8dVar.L = di2Var;
                    qt3Var.p();
                    cm.g3(s8dVar.M, 1200L);
                    pj4.b("VoiceLive: field: sent while listening, waiting for the last words");
                } else {
                    di2Var.a(s8dVar.o(0L, -1L, (n7Var == null || n7Var.getText() == null) ? s8dVar.n : s8dVar.e0.getText().toString()));
                }
            } else {
                di2Var.a(null);
            }
            MediaController.x().L1 = n07Var;
        }
    }

    public final void l(boolean z) {
        zw1 zw1Var;
        if (this.C6 >= 0) {
            ConnectionsManager.getInstance(this.U).cancelRequest(this.C6, true);
            this.C6 = -1;
        }
        iz1 iz1Var = this.F6;
        if (iz1Var != null) {
            cm.r(iz1Var);
            this.F6 = null;
        }
        this.D6 = false;
        oc ocVar = this.A6;
        if (ocVar != null) {
            ocVar.e(false);
        }
        n();
        if (!z || (zw1Var = this.H3) == null) {
            return;
        }
        d51.b0(zw1Var).Q(R.raw.error, 36, "Couldn't rewrite the message. It wasn't sent.").j();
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
        yz1 yz1Var;
        this.b3 = false;
        if (ep7.e1().getBoolean("design_voice_live_field", true)) {
            long[] jArr = {150, 500, 1200};
            for (int i = 0; i < 3; i++) {
                cm.g3(new iy1(this, (byte) 4), jArr[i]);
            }
        }
        iy1 iy1Var = this.i7;
        if (iy1Var != null) {
            cm.r(iy1Var);
            this.i7 = null;
        }
        if (M0() && A()) {
            return;
        }
        getVisibility();
        if (!this.d3 || org.telegram.ui.ActionBar.e.hasSheets(this.H3)) {
            return;
        }
        this.d3 = false;
        c12 c12Var = this.R3;
        if (c12Var != null) {
            c12Var.J0();
        }
        if (this.J2 == 0 && (yz1Var = this.I0) != null) {
            yz1Var.requestFocus();
        }
        cm.H3(this.I0);
        if (cm.D || this.r3 || cm.E) {
            return;
        }
        this.c4 = true;
        iz1 iz1Var = this.j4;
        cm.r(iz1Var);
        cm.g3(iz1Var, 100L);
    }

    public final void l2() {
        c12 c12Var = this.R3;
        if ((c12Var == null || !c12Var.d()) && gl3.y(this.I3)) {
            TLRPC.Chat M0 = ep7.s1(this.V.a).M0(Long.valueOf(-this.I3));
            d51 b0 = d51.b0(this.H3);
            StringBuilder sb = new StringBuilder();
            if (dg2.p(M0)) {
                sb.append(on6.M0(2131745205, null));
            }
            if (dg2.u(M0)) {
                if (sb.length() > 0) {
                    sb.append(", ");
                }
                sb.append(on6.M0(2131745202, null));
            }
            if (dg2.t(M0)) {
                if (sb.length() > 0) {
                    sb.append(", ");
                }
                sb.append(on6.M0(2131745203, null));
            }
            if (dg2.o(M0)) {
                if (sb.length() > 0) {
                    sb.append(", ");
                }
                sb.append(on6.M0(2131745206, null));
            }
            if (dg2.l(M0)) {
                if (sb.length() > 0) {
                    sb.append(", ");
                }
                sb.append(on6.M0(2131745207, null));
            }
            if (dg2.v(M0)) {
                if (sb.length() > 0) {
                    sb.append(", ");
                }
                sb.append(on6.M0(2131745201, null));
            }
            if (dg2.s(M0)) {
                if (sb.length() > 0) {
                    sb.append(", ");
                }
                sb.append(on6.M0(2131745204, null));
            }
            if (dg2.m(M0)) {
                if (sb.length() > 0) {
                    sb.append(", ");
                }
                sb.append(on6.M0(2131745208, null));
            }
            b0.G(R.raw.passcode_lock_close, 3, on6.a0("SendPlainTextRestrictionHint", null, 2131745190, sb.toString())).j();
        }
    }

    public final boolean l3() {
        yz1 yz1Var;
        if (this.S6) {
            return true;
        }
        if (this.v1 && ((yz1Var = this.I0) == null || yz1Var.length() == 0)) {
            this.v1 = false;
        }
        return this.v1;
    }

    public final long m() {
        zw1 zw1Var = this.H3;
        return zw1Var != null ? zw1Var.a() : this.I3;
    }

    public final void m0() {
        b6 b6Var = this.h1;
        if (b6Var == null || !(b6Var.getLayoutParams() instanceof FrameLayout.LayoutParams)) {
            return;
        }
        FrameLayout.LayoutParams layoutParams = (FrameLayout.LayoutParams) this.h1.getLayoutParams();
        int i = k0() ? 80 : 0;
        if (layoutParams.gravity != i) {
            layoutParams.gravity = i;
            this.h1.setLayoutParams(layoutParams);
        }
    }

    /* JADX WARN: Can't wrap try/catch for region: R(15:196|(1:277)(1:200)|201|(8:203|(1:232)(1:207)|(1:231)(1:213)|214|(4:216|(1:218)(1:229)|219|(1:223))(1:230)|(1:225)|226|(1:228))|233|(3:235|(1:237)(1:239)|238)|240|(3:(1:243)|(2:247|(1:257))|258)|259|(4:261|(1:275)(1:265)|266|(5:268|269|270|271|272))|276|269|270|271|272) */
    /* JADX WARN: Can't wrap try/catch for region: R(34:15|(1:17)|18|(1:186)(1:24)|25|(3:27|(1:31)|32)(2:140|(3:142|(1:146)|147)(1:(9:149|(1:151)(1:176)|152|(3:156|(1:158)|159)|160|(3:162|(1:168)|169)|170|(1:174)|175)(1:(23:182|(1:184)|185|34|(1:38)|39|(3:48|(1:50)|51)|(1:139)|54|(2:133|(1:135)(1:136))(1:64)|(1:132)(1:68)|(1:131)(1:72)|(1:130)|(1:86)|(3:(1:89)(1:95)|90|(1:94))|(1:101)|(1:103)|104|(3:(1:107)|(2:111|(1:121))|122)|123|124|125|126))))|33|34|(2:36|38)|39|(6:41|44|46|48|(0)|51)|(0)|137|139|54|(1:56)|133|(0)(0)|(1:66)|132|(1:70)|131|(2:74|76)|130|(1:86)|(0)|(3:97|99|101)|(0)|104|(0)|123|124|125|126) */
    /* JADX WARN: Removed duplicated region for block: B:103:0x03e9  */
    /* JADX WARN: Removed duplicated region for block: B:106:0x0403  */
    /* JADX WARN: Removed duplicated region for block: B:135:0x0323  */
    /* JADX WARN: Removed duplicated region for block: B:136:0x0346  */
    /* JADX WARN: Removed duplicated region for block: B:50:0x02ac  */
    /* JADX WARN: Removed duplicated region for block: B:88:0x0389  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final boolean m1(View view) {
        int measuredHeight;
        TLRPC.User j;
        float f;
        yz1 yz1Var;
        yg7 yg7Var;
        wg7 wg7Var;
        ArrayList arrayList;
        f6c f6cVar;
        gz1 gz1Var;
        s sVar;
        boolean z;
        yg7 yg7Var2;
        j12 s;
        y56 y56Var;
        boolean z2;
        boolean z3;
        boolean z4;
        ArrayList arrayList2;
        yz1 yz1Var2;
        byte b = 0;
        if (!d()) {
            byte b2 = 5;
            zw1 zw1Var = this.H3;
            if ((zw1Var == null || zw1Var.j4 != 5) && !this.Z8.f) {
                boolean z5 = this.n6;
                byte b3 = 16;
                gz1 gz1Var2 = this.N0;
                f6c f6cVar2 = this.N4;
                byte b4 = 1;
                if (z5 || !(((yz1Var = this.I0) != null && !TextUtils.isEmpty(yz1Var.getText())) || zw1Var == null || (yg7Var = zw1Var.A5) == null || (wg7Var = yg7Var.b) == null || (arrayList = wg7Var.e) == null || arrayList.isEmpty())) {
                    boolean z6 = zw1Var != null && muc.D(zw1Var.j());
                    if (this.S0 == null) {
                        ActionBarPopupWindow$ActionBarPopupWindowLayout actionBarPopupWindow$ActionBarPopupWindowLayout = new ActionBarPopupWindow$ActionBarPopupWindowLayout(this.G3, f6cVar2);
                        this.S0 = actionBarPopupWindow$ActionBarPopupWindowLayout;
                        actionBarPopupWindow$ActionBarPopupWindowLayout.setAnimationEnabled(false);
                        this.S0.setOnTouchListener(new sz1(this));
                        this.S0.setDispatchKeyEventListener(new hy1(this));
                        this.S0.setShownFromBottom(false);
                        boolean z7 = zw1Var != null && zw1Var.S4();
                        boolean z8 = !z6 && (this.K0 <= 0 || d());
                        if (z7) {
                            boolean z9 = !z8;
                            c8 c8Var = new c8(0, this.N4, getContext(), true, z9);
                            this.s6 = c8Var;
                            if (z6) {
                                f = 196.0f;
                                c8Var.k(on6.M0(2131745112, null), R.drawable.msg_calendar2, null);
                            } else {
                                f = 196.0f;
                                c8Var.k(on6.M0(2131745463, null), R.drawable.msg_calendar2, null);
                            }
                            this.s6.setMinimumWidth(cm.M(f));
                            this.s6.setOnClickListener(new tx1(this, (byte) 14));
                            this.S0.a(this.s6, zdf.o(-1, 44));
                            boolean z10 = hwa.a;
                            SharedPreferences.Editor edit = ep7.e1().edit();
                            edit.putInt("scheduledHintShows", 3);
                            edit.apply();
                            if (!z6 && this.I3 > 0) {
                                c8 c8Var2 = new c8(0, this.N4, getContext(), true, z9);
                                this.c = c8Var2;
                                c8Var2.k(on6.M0(2131745184, null), R.drawable.msg_online, null);
                                this.c.setMinimumWidth(cm.M(f));
                                this.c.setOnClickListener(new tx1(this, (byte) 15));
                                this.S0.a(this.c, zdf.o(-1, 44));
                            }
                        } else {
                            f = 196.0f;
                        }
                        if (z8) {
                            c8 c8Var3 = new c8(0, this.N4, getContext(), !z7, true);
                            c8Var3.k(on6.M0(2131745181, null), R.drawable.input_notify_off, null);
                            c8Var3.setMinimumWidth(cm.M(f));
                            c8Var3.setOnClickListener(new tx1(this, b3));
                            this.S0.a(c8Var3, zdf.o(-1, 44));
                        }
                        tz1 tz1Var = new tz1(this, this.S0);
                        this.R0 = tz1Var;
                        tz1Var.b = false;
                        tz1Var.setAnimationStyle(R.style.PopupContextAnimation2);
                        this.R0.setOutsideTouchable(true);
                        this.R0.setClippingEnabled(true);
                        this.R0.setInputMethodMode(2);
                        this.R0.setSoftInputMode(0);
                        this.R0.getContentView().setFocusableInTouchMode(true);
                        boolean z11 = hwa.a;
                        SharedPreferences.Editor edit2 = ep7.e1().edit();
                        edit2.putInt("scheduledOrNoSoundHintShows", 3);
                        edit2.apply();
                        c12 c12Var = this.R3;
                        if (c12Var != null) {
                            c12Var.x1();
                        }
                    }
                    c8 c8Var4 = this.s6;
                    if (c8Var4 != null) {
                        c8Var4.setVisibility(this.S ? 8 : 0);
                    }
                    if (this.c != null) {
                        j = zw1Var != null ? zw1Var.j() : null;
                        if (j != null && !j.bot) {
                            TLRPC.UserStatus userStatus = j.status;
                            if (!(userStatus instanceof TLRPC.TL_userStatusEmpty) && !(userStatus instanceof TLRPC.TL_userStatusOnline) && !(userStatus instanceof TLRPC.TL_userStatusRecently) && !(userStatus instanceof TLRPC.TL_userStatusLastMonth) && !(userStatus instanceof TLRPC.TL_userStatusLastWeek)) {
                                this.c.setVisibility(0);
                            }
                        }
                        this.c.setVisibility(8);
                    }
                    this.S0.setupRadialSelectors(L0(j6c.C5));
                    this.S0.measure(View.MeasureSpec.makeMeasureSpec(cm.M(1000.0f), TLObject.FLAG_31), View.MeasureSpec.makeMeasureSpec(cm.M(1000.0f), TLObject.FLAG_31));
                    this.R0.setFocusable(true);
                    int[] iArr = this.F3;
                    view.getLocationInWindow(iArr);
                    if (this.r3) {
                        int measuredHeight2 = getMeasuredHeight();
                        View view2 = this.y2;
                        if (measuredHeight2 > cm.M((view2 == null || view2.getVisibility() != 0) ? 58.0f : 102.0f)) {
                            measuredHeight = view.getMeasuredHeight() + iArr[1];
                            this.R0.showAtLocation(view, 51, cm.M(8.0f) + ((view.getMeasuredWidth() + iArr[0]) - this.S0.getMeasuredWidth()), measuredHeight);
                            this.R0.b();
                            gz1Var2.invalidate();
                            view.performHapticFeedback(3, 2);
                            return true;
                        }
                    }
                    measuredHeight = (iArr[1] - this.S0.getMeasuredHeight()) - cm.M(2.0f);
                    this.R0.showAtLocation(view, 51, cm.M(8.0f) + ((view.getMeasuredWidth() + iArr[0]) - this.S0.getMeasuredWidth()), measuredHeight);
                    this.R0.b();
                    gz1Var2.invalidate();
                    view.performHapticFeedback(3, 2);
                    return true;
                }
                ui7 ui7Var = this.P0;
                if (ui7Var != null) {
                    ui7Var.f(false);
                }
                cm.r(this.r6);
                vz1 vz1Var = new vz1(this, getContext(), f6cVar2, b);
                this.P0 = vz1Var;
                vz1Var.setOnDismissListener(new dy1(this, b4));
                boolean z12 = (this.V3 == null && ((yz1Var2 = this.I0) == null || TextUtils.isEmpty(yz1Var2.getText()))) ? false : true;
                ArrayList arrayList3 = new ArrayList();
                if (this.w2 != null) {
                    TLRPC.TL_message tL_message = new TLRPC.TL_message();
                    tL_message.id = 0;
                    tL_message.out = true;
                    f6cVar = f6cVar2;
                    tL_message.peer_id = ep7.s1(this.U).y1(this.I3);
                    gz1Var = gz1Var2;
                    tL_message.from_id = ep7.s1(this.U).y1(ztc.h(this.U).e());
                    tL_message.rich_message = this.w2;
                    ug7 ug7Var = new ug7(this.U, tL_message, false, true);
                    ug7 ug7Var2 = this.L3;
                    if (ug7Var2 != null && !ug7Var2.p) {
                        ug7Var.C = ug7Var2;
                    }
                    ug7Var.X2 = Boolean.TRUE;
                    ug7Var.n0(null);
                    ug7Var.w1 = true;
                    ug7Var.B0 = true;
                    arrayList3.add(ug7Var);
                } else {
                    f6cVar = f6cVar2;
                    gz1Var = gz1Var2;
                    if (this.T3 != null) {
                        TLRPC.TL_message tL_message2 = new TLRPC.TL_message();
                        tL_message2.id = 0;
                        tL_message2.out = true;
                        tL_message2.peer_id = ep7.s1(this.U).y1(this.I3);
                        tL_message2.from_id = ep7.s1(this.U).y1(ztc.h(this.U).e());
                        TLRPC.TL_messageMediaDocument tL_messageMediaDocument = new TLRPC.TL_messageMediaDocument();
                        tL_message2.media = tL_messageMediaDocument;
                        tL_messageMediaDocument.voice = true;
                        tL_messageMediaDocument.document = this.T3;
                        tL_message2.send_state = 1;
                        tL_message2.attachPath = this.U3;
                        ug7 ug7Var3 = new ug7(this.U, tL_message2, false, true);
                        ug7 ug7Var4 = this.L3;
                        if (ug7Var4 != null && !ug7Var4.p) {
                            ug7Var3.C = ug7Var4;
                        }
                        ug7Var3.X2 = Boolean.TRUE;
                        ug7Var3.n0(null);
                        ug7Var3.w1 = true;
                        ug7Var3.B0 = true;
                        arrayList3.add(ug7Var3);
                    } else if (z12) {
                        TLRPC.TL_message tL_message3 = new TLRPC.TL_message();
                        tL_message3.id = 0;
                        tL_message3.out = true;
                        tL_message3.peer_id = ep7.s1(this.U).y1(this.I3);
                        tL_message3.from_id = ep7.s1(this.U).y1(ztc.h(this.U).e());
                        yz1 yz1Var3 = this.I0;
                        CharSequence[] charSequenceArr = {new SpannableStringBuilder(yz1Var3 == null ? "" : yz1Var3.getTextToUse())};
                        ug7.d(charSequenceArr[0], true);
                        tL_message3.entities.addAll(l47.d0(this.U).Y(charSequenceArr, true, true));
                        tL_message3.message = charSequenceArr[0].toString();
                        ug7 ug7Var5 = this.L3;
                        if (ug7Var5 != null && !ug7Var5.p) {
                            TLRPC.TL_messageReplyHeader tL_messageReplyHeader = new TLRPC.TL_messageReplyHeader();
                            ug7 ug7Var6 = this.M3;
                            if (ug7Var6 != null) {
                                tL_messageReplyHeader.flags |= 2;
                                tL_messageReplyHeader.reply_to_top_id = ug7Var6.f1();
                            }
                            tL_messageReplyHeader.flags |= 16;
                            tL_messageReplyHeader.reply_to_msg_id = this.L3.f1();
                            tL_message3.reply_to = tL_messageReplyHeader;
                        }
                        if (this.P3 != null) {
                            TLRPC.TL_messageMediaWebPage tL_messageMediaWebPage = new TLRPC.TL_messageMediaWebPage();
                            tL_messageMediaWebPage.webpage = this.P3;
                            if (zw1Var != null && (yg7Var2 = zw1Var.A5) != null && yg7Var2.o) {
                                boolean z13 = yg7Var2.q;
                                tL_messageMediaWebPage.force_small_media = z13;
                                tL_messageMediaWebPage.force_large_media = !z13;
                                tL_message3.invert_media = yg7Var2.r;
                            }
                            tL_message3.media = tL_messageMediaWebPage;
                        }
                        ug7 ug7Var7 = new ug7(this.U, tL_message3, false, false);
                        ug7 ug7Var8 = this.L3;
                        if (ug7Var8 != null && !ug7Var8.p) {
                            ug7Var7.C = ug7Var8;
                        }
                        ug7Var7.B0 = true;
                        ug7Var7.X2 = Boolean.TRUE;
                        ug7Var7.D = 0;
                        ug7Var7.n0(null);
                        ug7Var7.w1 = true;
                        arrayList3.add(ug7Var7);
                    } else if (zw1Var != null && (sVar = zw1Var.t3) != null && sVar.getTextureView() != null) {
                        ui7 ui7Var2 = this.P0;
                        TextureView textureView = zw1Var.t3.getTextureView();
                        ui7Var2.getClass();
                        if (textureView != null) {
                            ui7Var2.o0 = new RectF();
                            int[] iArr2 = new int[2];
                            textureView.getLocationOnScreen(iArr2);
                            ui7Var2.o0.set(iArr2[0], iArr2[1], textureView.getWidth() + r13, textureView.getHeight() + iArr2[1]);
                        }
                        z = true;
                        this.P0.r(arrayList3);
                        if (z12 && this.T3 == null) {
                            ui7 ui7Var3 = this.P0;
                            yz1 yz1Var4 = this.I0;
                            c cVar = new c(this, (byte) 26);
                            my1 my1Var = new my1(this, b);
                            ui7Var3.V = yz1Var4;
                            ui7Var3.X = cVar;
                            ui7Var3.Y = my1Var;
                        }
                        gz1 gz1Var3 = gz1Var;
                        s = this.P0.s(gz1Var3, true, new x6(b4, this, z12));
                        if (s != null && this.A6 != null && z12 && this.T3 == null && qc.b(this.U, m()) != null) {
                            oc ocVar = this.A6;
                            s.k0 = ocVar;
                            arrayList2 = ocVar.Q;
                            if (!arrayList2.contains(s)) {
                                arrayList2.add(s);
                            }
                            s.invalidate();
                            this.P0.setOnDismissListener(new yf(this, this.A6, s, b2));
                        }
                        if ((!z12 || z) && this.I3 >= 0) {
                            this.P0.a(zw1Var);
                            this.P0.p(this.y8);
                        }
                        y56 I = y56.I(this, f6cVar, gz1Var3);
                        if (zw1Var == null && !zw1Var.B() && !this.n6 && m() != 0 && qc.b(this.U, m()) != null) {
                            I.a(0, f1(), on6.M0(2131755004, null), null, j6c.z8, j6c.y8, new iy1(this, (byte) 15));
                            z2 = true;
                            y56Var = I;
                        } else if (E()) {
                            y56Var = I;
                            z2 = false;
                        } else {
                            I.a(0, f1(), on6.M0(2131754948, null), null, j6c.z8, j6c.y8, new iy1(this, (byte) 11));
                            y56Var = I;
                            z2 = true;
                        }
                        z3 = zw1Var == null && muc.D(zw1Var.j());
                        z4 = zw1Var == null && zw1Var.S4();
                        if (!z3 || (this.K0 > 0 && !d())) {
                            b4 = 0;
                        }
                        if (z2 && (z4 || b4 != 0 || (zw1Var != null && this.R3 != null && dg2.p0(zw1Var.e)))) {
                            y56Var.k();
                        }
                        if (z4) {
                            y56Var.b(R.drawable.msg_calendar2, on6.M0(z3 ? 2131745112 : 2131745463, null), new iy1(this, (byte) 12), false);
                            if (!z3 && this.I3 > 0) {
                                y56Var.b(R.drawable.msg_online, on6.M0(2131745184, null), new iy1(this, (byte) 13), false);
                                this.c = y56Var.B();
                            }
                        }
                        if (zw1Var != null && this.R3 != null && dg2.p0(zw1Var.e)) {
                            y56Var.b(R.drawable.input_suggest_paid_24, on6.M0(2131746677, null), new iy1(this, (byte) 14), false);
                        }
                        if (b4 != 0) {
                            y56Var.b(R.drawable.input_notify_off, on6.M0(2131745181, null), new xx1(this, z12, (byte) 3), false);
                        }
                        y56Var.b0();
                        if (this.c != null) {
                            j = zw1Var != null ? zw1Var.j() : null;
                            if (j != null && !j.bot) {
                                TLRPC.UserStatus userStatus2 = j.status;
                                if (!(userStatus2 instanceof TLRPC.TL_userStatusEmpty) && !(userStatus2 instanceof TLRPC.TL_userStatusOnline) && !(userStatus2 instanceof TLRPC.TL_userStatusRecently) && !(userStatus2 instanceof TLRPC.TL_userStatusLastMonth) && !(userStatus2 instanceof TLRPC.TL_userStatusLastWeek)) {
                                    this.c.setVisibility(0);
                                }
                            }
                            this.c.setVisibility(8);
                        }
                        this.P0.q(y56Var);
                        this.P0.show();
                        view.performHapticFeedback(3, 2);
                        return false;
                    }
                }
                z = false;
                this.P0.r(arrayList3);
                if (z12) {
                    ui7 ui7Var32 = this.P0;
                    yz1 yz1Var42 = this.I0;
                    c cVar2 = new c(this, (byte) 26);
                    my1 my1Var2 = new my1(this, b);
                    ui7Var32.V = yz1Var42;
                    ui7Var32.X = cVar2;
                    ui7Var32.Y = my1Var2;
                }
                gz1 gz1Var32 = gz1Var;
                s = this.P0.s(gz1Var32, true, new x6(b4, this, z12));
                if (s != null) {
                    oc ocVar2 = this.A6;
                    s.k0 = ocVar2;
                    arrayList2 = ocVar2.Q;
                    if (!arrayList2.contains(s)) {
                    }
                    s.invalidate();
                    this.P0.setOnDismissListener(new yf(this, this.A6, s, b2));
                }
                if (!z12) {
                }
                this.P0.a(zw1Var);
                this.P0.p(this.y8);
                y56 I2 = y56.I(this, f6cVar, gz1Var32);
                if (zw1Var == null) {
                }
                if (E()) {
                }
                if (zw1Var == null) {
                }
                if (zw1Var == null) {
                }
                if (!z3) {
                }
                b4 = 0;
                if (z2) {
                    y56Var.k();
                }
                if (z4) {
                }
                if (zw1Var != null) {
                    y56Var.b(R.drawable.input_suggest_paid_24, on6.M0(2131746677, null), new iy1(this, (byte) 14), false);
                }
                if (b4 != 0) {
                }
                y56Var.b0();
                if (this.c != null) {
                }
                this.P0.q(y56Var);
                this.P0.show();
                view.performHapticFeedback(3, 2);
                return false;
            }
        }
        return false;
    }

    public final void m2(boolean z) {
        zw1 zw1Var;
        ns3 ns3Var = this.m1;
        boolean z2 = true;
        boolean z3 = ns3Var != null && ns3Var.q();
        if (z3 || (!(this.v2 || z) || (zw1Var = this.H3) == null || zw1Var.B() || this.R2 != null)) {
            z2 = false;
        } else {
            ep7.s1(this.U);
            boolean z4 = g31.a;
        }
        if (this.x6 == z2) {
            return;
        }
        this.x6 = z2;
        ImageView imageView = this.m2;
        imageView.setVisibility(0);
        imageView.animate().alpha(z2 ? 1.0f : 0.0f).scaleX(z2 ? 1.0f : z3 ? 0.85f : 0.6f).scaleY(z2 ? 1.0f : z3 ? 0.85f : 0.6f).setInterpolator(i83.h).setDuration((z3 || this.y6) ? 150L : 420L).withEndAction(new xx1(this, z2, (byte) 2)).start();
    }

    public final void m3(int i) {
        byte b;
        if (this.o1) {
            return;
        }
        if (this.u1 != null || ep7.e1().getBoolean("asr_live_text", true)) {
            s8d s8dVar = this.u1;
            byte b2 = 11;
            if (s8dVar != null && s8dVar.Q && ((b = s8dVar.c) == 2 || b == 4)) {
                if (i != 1 && i != 2 && i != 4 && i != 5) {
                    cm.f3(new ox1(this, b2));
                    return;
                }
                s8dVar.j("field: record state " + i, true);
                return;
            }
            if (s8dVar == null || s8dVar.c != 3) {
                if (i == 0) {
                    cm.f3(new ox1(this, b2));
                    return;
                } else {
                    if (s8dVar != null) {
                        s8dVar.j("record state " + i, true);
                        return;
                    }
                    return;
                }
            }
            if (i == 1 || i == 2 || i == 4 || i == 5 || i == 0) {
                s8dVar.j("review: record state " + i, true);
            }
        }
    }

    public final void n() {
        oc ocVar = this.A6;
        if (ocVar == null || !ocVar.d) {
            return;
        }
        ocVar.d = false;
        ocVar.d();
    }

    public final void n0() {
        RecordCircle recordCircle;
        if (this.x3 || ((recordCircle = this.F2) != null && ChatActivityEnterView.this.m5)) {
            this.x3 = false;
            this.a2 = 0L;
            this.G1 = true;
            try {
                E2(2, true);
                this.G1 = false;
                cm.g3(new iy1(this, (byte) 18), 120L);
            } catch (Throwable th) {
                this.G1 = false;
                throw th;
            }
        }
    }

    public final void n1() {
        int height = this.e2.getHeight();
        if (!this.r3) {
            height -= this.s3;
        }
        c12 c12Var = this.R3;
        if (c12Var != null) {
            c12Var.m1(height);
        }
        if (this.y2 != null) {
            int currentActionBarHeight = org.telegram.ui.ActionBar.a.getCurrentActionBarHeight() + cm.M(72.0f);
            boolean z = this.Z3;
            fo0 fo0Var = this.X8;
            if (height < currentActionBarHeight) {
                if (z) {
                    this.Z3 = false;
                    if (this.Y3) {
                        fo0Var.a(false, false);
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
                fo0Var.a(true, false);
            }
        }
    }

    public final boolean n2() {
        ImageView imageView;
        if (this.R != null || (imageView = this.o2) == null || imageView.getVisibility() != 0 || ep7.e1().getInt("channelsuggesthint2", 0) >= 2) {
            return false;
        }
        pr5 pr5Var = new pr5(getContext(), 3);
        this.R = pr5Var;
        pr5Var.s(13.0f);
        setHintGlass(this.R);
        this.R.r(true);
        this.R.v(on6.a0(null, null, 2131743942, lw4.h(this.U, this.I3)));
        this.R.setPadding(cm.M(12.0f), 0, cm.M(12.0f), 0);
        this.R.q(1.0f, -((getWidth() - cm.M(12.0f)) - ((this.o2.getMeasuredWidth() / 2.0f) + (this.o2.getX() + (this.h2.getX() + this.q2.getX())))));
        addView(this.R, zdf.d(-1, 200.0f, 48, 0.0f, -192.0f, 0.0f, 0.0f));
        pr5 pr5Var2 = this.R;
        pr5Var2.u0 = new iy1(this, (byte) 3);
        pr5Var2.d = 8000L;
        pr5Var2.x();
        ep7.e1().edit().putInt("channelsuggesthint2", ep7.e1().getInt("channelsuggesthint2", 0) + 1).apply();
        return true;
    }

    public final void n3() {
        if ((this.u1 == null && !zof.a()) || this.Q2 || this.o1) {
            return;
        }
        F0().v();
    }

    public final ValueAnimator o(float f) {
        ValueAnimator ofFloat = ValueAnimator.ofFloat(this.B2.a, f);
        ofFloat.addUpdateListener(new qx1(this, (byte) 12));
        return ofFloat;
    }

    public final void o0() {
        yz1 yz1Var;
        j0();
        ns3 ns3Var = this.m1;
        if (ns3Var != null && ns3Var.s0 && ns3Var.r == 1) {
            ns3Var.w();
        }
        yz1 yz1Var2 = this.I0;
        if (yz1Var2 != null && yz1Var2.length() > 0) {
            uy1 uy1Var = this.Q4;
            uy1Var.getClass();
            ChatActivityEnterView chatActivityEnterView = uy1Var.b;
            chatActivityEnterView.h = 1.0f;
            chatActivityEnterView.y2();
            float f = this.E0 ? 0.5f : 1.0f;
            uy1 uy1Var2 = this.S4;
            uy1Var2.getClass();
            ChatActivityEnterView chatActivityEnterView2 = uy1Var2.b;
            chatActivityEnterView2.n = f;
            chatActivityEnterView2.y2();
        }
        this.X6 = this.x3 && (yz1Var = this.I0) != null && yz1Var.length() > 0;
        try {
            n0();
            this.X6 = false;
            xy1 xy1Var = this.U0;
            if (xy1Var != null) {
                xy1Var.invalidate();
            }
        } catch (Throwable th) {
            this.X6 = false;
            throw th;
        }
    }

    public final void o1() {
        ep7.e1().edit().putInt("aihintshown", 3).apply();
        ep7.s1(this.U).Q1().b();
        zw1 zw1Var = this.H3;
        long a = zw1Var != null ? zw1Var.a() : this.I3;
        if (!this.v2) {
            yz1 yz1Var = this.I0;
            if (yz1Var == null) {
                return;
            }
            p1(yz1Var.getText(), new my1(this, (byte) 2));
            return;
        }
        if (this.w2 != null) {
            a1 a1Var = new a1(getContext(), this.N4);
            a1Var.j1(this.w2);
            a1Var.e2 = new my1(this, (byte) 1);
            ny1 ny1Var = new ny1(this, a, (byte) 0);
            a1Var.f2 = a;
            a1Var.i2 = ny1Var;
            a1Var.show();
        }
    }

    public final void o2(boolean z, boolean z2) {
        if (this.y2 == null || this.X3 || getVisibility() != 0) {
            vy1 vy1Var = this.i1;
            if ((vy1Var == null || vy1Var.getVisibility() != 0) && !this.z3 && this.N3 == null && this.L3 == null) {
                q1();
                return;
            }
            return;
        }
        vy1 vy1Var2 = this.i1;
        boolean z3 = (vy1Var2 == null || vy1Var2.getVisibility() != 0) && !this.z3 && this.N3 == null && (this.f3 == null || this.R2 != null);
        if (!z2 && z && z3 && !this.r3 && !W0()) {
            q1();
            iy1 iy1Var = this.c0;
            if (iy1Var != null) {
                cm.r(iy1Var);
            }
            iy1 iy1Var2 = new iy1(this, (byte) 19);
            this.c0 = iy1Var2;
            cm.g3(iy1Var2, 200L);
            return;
        }
        this.Y3 = true;
        this.X3 = true;
        if (this.Z3) {
            this.X8.a(true, z);
            if (z3) {
                yz1 yz1Var = this.I0;
                if (yz1Var != null) {
                    yz1Var.requestFocus();
                }
                q1();
            }
        }
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void onAttachedToWindow() {
        super.onAttachedToWindow();
        K();
    }

    @Override // android.view.View
    public final void onConfigurationChanged(Configuration configuration) {
        super.onConfigurationChanged(configuration);
        oz1 oz1Var = this.u0;
        if (oz1Var != null) {
            oz1Var.e = false;
            oz1Var.dismiss();
        }
    }

    @Override // android.view.View
    public final void onDraw(Canvas canvas) {
        w0(canvas, true);
    }

    @Override // android.view.ViewGroup
    public boolean onInterceptTouchEvent(MotionEvent motionEvent) {
        View Y;
        if (this.x3) {
            getParent().requestDisallowInterceptTouchEvent(true);
        }
        if (motionEvent.getAction() == 0 && (Y = cm.Y(this, motionEvent.getX(), motionEvent.getY())) != this.P && Y != this.Q) {
            O0();
        }
        return super.onInterceptTouchEvent(motionEvent);
    }

    @Override // android.widget.FrameLayout, android.view.ViewGroup, android.view.View
    public void onLayout(boolean z, int i, int i2, int i3, int i4) {
        wz1 wz1Var;
        super.onLayout(z, i, i2, i3, i4);
        if (this.K8 == -1 || (wz1Var = this.q0) == null) {
            return;
        }
        ug6 ug6Var = (ug6) wz1Var.c.getLayoutManager();
        if (ug6Var != null) {
            ug6Var.g1(this.K8, this.L8);
        }
        this.K8 = -1;
    }

    @Override // android.widget.FrameLayout, android.view.View
    public final void onMeasure(int i, int i2) {
        vy1 vy1Var = this.r2;
        int measuredHeight = vy1Var.getMeasuredHeight();
        dr0 dr0Var = this.p0;
        ImageView imageView = this.V0;
        xy1 xy1Var = this.U0;
        int i3 = 0;
        if (dr0Var == null || dr0Var.getTag() == null) {
            zoa zoaVar = this.t0;
            if (zoaVar == null || zoaVar.getVisibility() != 0) {
                ((ViewGroup.MarginLayoutParams) xy1Var.getLayoutParams()).leftMargin = cm.M(3.0f);
                if (imageView != null) {
                    ((ViewGroup.MarginLayoutParams) imageView.getLayoutParams()).leftMargin = cm.M(3.0f);
                }
                yz1 yz1Var = this.I0;
                if (yz1Var != null) {
                    ((ViewGroup.MarginLayoutParams) yz1Var.getLayoutParams()).leftMargin = cm.M(50.0f);
                }
                uz9 uz9Var = this.u2;
                if (uz9Var != null) {
                    ((ViewGroup.MarginLayoutParams) uz9Var.getLayoutParams()).leftMargin = cm.M(50.0f);
                }
            } else {
                int i4 = this.t0.getLayoutParams().width;
                this.t0.measure(View.MeasureSpec.makeMeasureSpec(i4, TLObject.FLAG_30), View.MeasureSpec.makeMeasureSpec(this.t0.getLayoutParams().height, TLObject.FLAG_30));
                ((ViewGroup.MarginLayoutParams) xy1Var.getLayoutParams()).leftMargin = cm.M(7.0f) + i4;
                if (imageView != null) {
                    ((ViewGroup.MarginLayoutParams) imageView.getLayoutParams()).leftMargin = cm.M(7.0f) + i4;
                }
                yz1 yz1Var2 = this.I0;
                if (yz1Var2 != null) {
                    ((ViewGroup.MarginLayoutParams) yz1Var2.getLayoutParams()).leftMargin = cm.M(54.0f) + i4;
                }
                uz9 uz9Var2 = this.u2;
                if (uz9Var2 != null) {
                    ((ViewGroup.MarginLayoutParams) uz9Var2.getLayoutParams()).leftMargin = cm.M(54.0f) + i4;
                }
            }
        } else {
            this.p0.measure(i, i2);
            ViewGroup.MarginLayoutParams marginLayoutParams = (ViewGroup.MarginLayoutParams) xy1Var.getLayoutParams();
            int M = cm.M(10.0f);
            dr0 dr0Var2 = this.p0;
            marginLayoutParams.leftMargin = M + (dr0Var2 == null ? 0 : dr0Var2.getMeasuredWidth());
            if (imageView != null) {
                ViewGroup.MarginLayoutParams marginLayoutParams2 = (ViewGroup.MarginLayoutParams) imageView.getLayoutParams();
                int M2 = cm.M(10.0f);
                dr0 dr0Var3 = this.p0;
                marginLayoutParams2.leftMargin = M2 + (dr0Var3 == null ? 0 : dr0Var3.getMeasuredWidth());
            }
            yz1 yz1Var3 = this.I0;
            if (yz1Var3 != null) {
                ViewGroup.MarginLayoutParams marginLayoutParams3 = (ViewGroup.MarginLayoutParams) yz1Var3.getLayoutParams();
                int M3 = cm.M(57.0f);
                dr0 dr0Var4 = this.p0;
                marginLayoutParams3.leftMargin = M3 + (dr0Var4 == null ? 0 : dr0Var4.getMeasuredWidth());
            }
            uz9 uz9Var3 = this.u2;
            if (uz9Var3 != null) {
                ViewGroup.MarginLayoutParams marginLayoutParams4 = (ViewGroup.MarginLayoutParams) uz9Var3.getLayoutParams();
                int M4 = cm.M(57.0f);
                dr0 dr0Var5 = this.p0;
                marginLayoutParams4.leftMargin = M4 + (dr0Var5 == null ? 0 : dr0Var5.getMeasuredWidth());
            }
        }
        v2();
        super.onMeasure(i, i2);
        ex1 ex1Var = this.o0;
        if (ex1Var != null) {
            dr0 dr0Var6 = this.p0;
            if (dr0Var6 != null) {
                ex1Var.setMeasuredButtonWidth(dr0Var6.getMeasuredWidth());
            }
            this.o0.getLayoutParams().height = getMeasuredHeight() - cm.M(2.0f);
            measureChild(this.o0, i, i2);
        }
        S();
        T();
        if (measuredHeight <= 0 || vy1Var.getMeasuredHeight() == measuredHeight) {
            return;
        }
        while (i3 < 2) {
            ImageView imageView2 = i3 == 0 ? this.l2 : this.m2;
            imageView2.setTranslationY((imageView2.getTranslationY() + vy1Var.getMeasuredHeight()) - measuredHeight);
            imageView2.animate().translationY(0.0f).setInterpolator(i83.h).setDuration(420L).start();
            i3++;
        }
        pr5 pr5Var = this.Q;
        if (pr5Var != null) {
            pr5Var.setTranslationY((pr5Var.getTranslationY() + vy1Var.getMeasuredHeight()) - measuredHeight);
            wz8.u(this.Q.animate().translationY(0.0f), i83.h, 420L);
        }
    }

    @Override // android.view.View
    public final void onSizeChanged(int i, int i2, int i3, int i4) {
        super.onSizeChanged(i, i2, i3, i4);
        if (i != i3 && this.r4) {
            b2(0, false);
            this.Y0.r(false);
            c2(false, false, false, true);
        }
        jz1 jz1Var = this.j1;
        if (jz1Var != null) {
            ArrayList arrayList = jz1Var.w;
            if (jz1Var.R.isEmpty()) {
                for (int i5 = 0; i5 < arrayList.size(); i5++) {
                    Bitmap bitmap = (Bitmap) arrayList.get(i5);
                    if (bitmap != null) {
                        bitmap.recycle();
                    }
                }
            }
            jz1Var.i0 = -1;
            arrayList.clear();
            i1d i1dVar = jz1Var.x;
            if (i1dVar != null) {
                i1dVar.cancel(true);
                jz1Var.x = null;
            }
            jz1Var.invalidate();
        }
    }

    public final ValueAnimator p(boolean z) {
        final float alpha = getSendButtonInternal().getAlpha();
        final float f = z ? 1.0f : 0.0f;
        final float scaleX = getSendButtonInternal().getScaleX();
        final float f2 = z ? 1.0f : 0.1f;
        final float scaleY = getSendButtonInternal().getScaleY();
        final float f3 = z ? 1.0f : 0.1f;
        if (z && alpha < 0.25f && (getSendButtonInternal() instanceof j12) && SystemClock.uptimeMillis() > this.K1) {
            j12 j12Var = (j12) getSendButtonInternal();
            j12Var.t0.e(true, 0.0f);
            j12Var.invalidate();
        }
        ValueAnimator ofFloat = ValueAnimator.ofFloat(0.0f, 1.0f);
        ofFloat.addUpdateListener(new ValueAnimator.AnimatorUpdateListener() { // from class: ky1
            @Override // android.animation.ValueAnimator.AnimatorUpdateListener
            public final void onAnimationUpdate(ValueAnimator valueAnimator) {
                float f4 = ChatActivityEnterView.j9;
                float floatValue = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                ChatActivityEnterView chatActivityEnterView = ChatActivityEnterView.this;
                chatActivityEnterView.getSendButtonInternal().setAlpha(cm.U1(alpha, f, floatValue));
                chatActivityEnterView.getSendButtonInternal().setScaleX(cm.U1(scaleX, f2, floatValue));
                chatActivityEnterView.getSendButtonInternal().setScaleY(cm.U1(scaleY, f3, floatValue));
            }
        });
        return ofFloat;
    }

    public final void p0() {
        if (!this.n1 || this.Q2 || this.x3) {
            return;
        }
        ns3 ns3Var = this.m1;
        if (ns3Var == null || !ns3Var.q()) {
            if ((this.D0 && !this.f9 && w4f.a(getContext())) != this.o1) {
                this.t1.run();
            }
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final void p1(CharSequence charSequence, yvc yvcVar) {
        if (this.I0 == null) {
            return;
        }
        zw1 zw1Var = this.H3;
        long a = zw1Var != null ? zw1Var.a() : this.I3;
        Object[] objArr = 0;
        Object[] objArr2 = 0;
        byte b = 1;
        boolean z = qc.b(this.U, m()) != null;
        a1 a1Var = new a1(getContext(), this.N4);
        a1Var.J0 = new oy1(this, z, objArr2 == true ? 1 : 0);
        a1Var.k1(charSequence);
        a1Var.S2 = new iy1(this, (byte) 24);
        a1Var.d2 = new py1((Object) this, (Object) yvcVar, (byte) (objArr == true ? 1 : 0));
        a1Var.i1(a, this.R2 != null, new ny1(this, a, b));
        a1Var.show();
    }

    public final void p2() {
        AnimatorSet animatorSet = new AnimatorSet();
        try {
            performHapticFeedback(3, 2);
        } catch (Exception unused) {
        }
        ObjectAnimator ofFloat = ObjectAnimator.ofFloat(this, "lockAnimatedTranslation", this.b5);
        ofFloat.setStartDelay(100L);
        ofFloat.setDuration(350L);
        ObjectAnimator ofFloat2 = ObjectAnimator.ofFloat(this, "snapAnimationProgress", 1.0f);
        ofFloat2.setInterpolator(i83.h);
        ofFloat2.setDuration(250L);
        boolean z = hwa.a;
        SharedPreferences.Editor edit = ep7.e1().edit();
        edit.putInt("lockRecordAudioVideoHint", 3);
        edit.apply();
        animatorSet.playTogether(ofFloat2, ofFloat, ObjectAnimator.ofFloat(this, "slideToCancelProgress", 1.0f).setDuration(200L), ObjectAnimator.ofFloat(this.c2, "cancelToProgress", 1.0f));
        animatorSet.start();
        n3();
    }

    public final void q() {
        float min;
        ei9 ei9Var = this.k1;
        if (ei9Var == null || ei9Var.getAnimatedDrawable() != this.G5) {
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
            float M = cm.M(12.0f);
            this.k1.setPivotX(r5.getWidth() / 2.0f);
            this.k1.setPivotY((r5.getHeight() / 2.0f) + M);
            this.k1.setRotation(f4);
            if (this.l1 != null) {
                double radians = Math.toRadians(f4);
                float M2 = M + cm.M(3.0f);
                vl9 vl9Var = this.l1;
                float sin = ((float) Math.sin(radians)) * M2;
                float cos = (1.0f - ((float) Math.cos(radians))) * M2;
                edb edbVar = vl9Var.L0;
                edbVar.S = sin;
                edbVar.T = cos;
                vl9Var.invalidate();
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
        RecordCircle recordCircle = this.F2;
        if (recordCircle != null && this.x3 && z) {
            recordCircle.setAmplitude(0.0d);
        }
        if (z2) {
            ValueAnimator ofFloat = ValueAnimator.ofFloat(this.U6, z ? 1.0f : 0.0f);
            this.V6 = ofFloat;
            ofFloat.addUpdateListener(new qx1(this, (byte) 14));
            this.V6.setDuration(220L);
            this.V6.setInterpolator(i83.g);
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

    public void q1() {
        if ((M0() && A()) || org.telegram.ui.ActionBar.e.hasSheets(this.H3)) {
            return;
        }
        c12 c12Var = this.R3;
        if (c12Var != null) {
            c12Var.J0();
        }
        yz1 yz1Var = this.I0;
        if (yz1Var == null || cm.H3(yz1Var)) {
            return;
        }
        this.I0.clearFocus();
        this.I0.requestFocus();
    }

    public final boolean q2() {
        zw1 zw1Var = this.H3;
        TLRPC.EncryptedChat encryptedChat = zw1Var != null ? zw1Var.h : null;
        return encryptedChat == null || cm.Y0(encryptedChat.layer) >= 101;
    }

    public final boolean r0() {
        ns3 ns3Var;
        yz1 yz1Var;
        if (this.c7) {
            return true;
        }
        if (!this.o1 || (ns3Var = this.m1) == null || !ns3Var.r() || this.x3) {
            return false;
        }
        return (!this.m1.s() || this.m1.r == 2) && (yz1Var = this.I0) != null && yz1Var.length() > 0;
    }

    public final void r1() {
        if (M0() && A()) {
            return;
        }
        zw1 zw1Var = this.H3;
        if (org.telegram.ui.ActionBar.e.hasSheets(zw1Var)) {
            return;
        }
        k2((cm.D || cm.E || (zw1Var != null && zw1Var.isInBubbleMode()) || this.b3) ? 0 : 2, 0, true, true);
        c12 c12Var = this.R3;
        if (c12Var != null) {
            c12Var.J0();
        }
        yz1 yz1Var = this.I0;
        if (yz1Var != null) {
            yz1Var.requestFocus();
        }
        cm.H3(this.I0);
        if (this.b3) {
            this.d3 = true;
            return;
        }
        if (cm.D || this.r3 || cm.E) {
            return;
        }
        if (zw1Var == null || !zw1Var.isInBubbleMode()) {
            this.c4 = true;
            s02 s02Var = this.Y0;
            if (s02Var != null) {
                s02Var.onTouchEvent(MotionEvent.obtain(SystemClock.uptimeMillis(), SystemClock.uptimeMillis(), 3, 0.0f, 0.0f, 0));
            }
            iz1 iz1Var = this.j4;
            cm.r(iz1Var);
            cm.g3(iz1Var, 100L);
        }
    }

    public final void r2() {
        gz1 gz1Var = this.N0;
        if (gz1Var != null) {
            boolean z = qc.b(this.U, m()) != null;
            oc ocVar = this.A6;
            if (ocVar == null) {
                if (!z) {
                    return;
                }
                ocVar = new oc(gz1Var);
                this.A6 = ocVar;
                gz1Var.k0 = ocVar;
                gz1Var.m0 = this;
            }
            if (ocVar.b != z) {
                ocVar.b = z;
                ocVar.d();
            }
            if (z) {
                D0();
            }
        }
    }

    public final AnimatorSet r3() {
        ez1 ez1Var;
        a aVar = this.d1;
        if (aVar == null) {
            return null;
        }
        AnimatorSet animatorSet = new AnimatorSet();
        boolean z = this.g1;
        Property property = View.SCALE_Y;
        Property property2 = View.SCALE_X;
        Property property3 = View.ALPHA;
        if (!z || (ez1Var = this.f1) == null) {
            animatorSet.playTogether(ObjectAnimator.ofFloat(aVar, (Property<a, Float>) property3, 0.0f, 1.0f), ObjectAnimator.ofFloat(aVar, (Property<a, Float>) property2, 0.6f, 1.0f), ObjectAnimator.ofFloat(aVar, (Property<a, Float>) property, 0.6f, 1.0f));
        } else {
            aVar.setAlpha(1.0f);
            aVar.setScaleX(1.0f);
            aVar.setScaleY(1.0f);
            ez1Var.setAlpha(0.0f);
            animatorSet.playTogether(ObjectAnimator.ofFloat(ez1Var, (Property<ez1, Float>) property3, 0.0f, 1.0f), ObjectAnimator.ofFloat(ez1Var, (Property<ez1, Float>) property2, 0.6f, 1.0f), ObjectAnimator.ofFloat(ez1Var, (Property<ez1, Float>) property, 0.6f, 1.0f));
            animatorSet.addListener(new fa1((Object) ez1Var, (byte) 11));
        }
        animatorSet.setStartDelay(60L);
        animatorSet.setDuration(200L);
        animatorSet.setInterpolator(i83.g);
        return animatorSet;
    }

    public final void s(boolean z) {
        bi9 bi9Var;
        boolean z2 = (this.g1 || this.l1 == null) ? false : true;
        this.d6 = z2;
        boolean z3 = this.M1;
        vc vcVar = this.Z1;
        if (z3 == z2) {
            if (!z2) {
                return;
            }
            if (this.V1 != null) {
                e2(false, false);
                X1(z);
                cm.r(vcVar);
                cm.g3(vcVar, 700L);
                return;
            }
        }
        this.M1 = z2;
        this.l1.setNewStyle(z2);
        FrameLayout.LayoutParams layoutParams = (FrameLayout.LayoutParams) this.l1.getLayoutParams();
        layoutParams.height = cm.M(32.0f);
        layoutParams.gravity = z2 ? 83 : 19;
        layoutParams.bottomMargin = z2 ? cm.M(6.0f) : 0;
        layoutParams.leftMargin = cm.M(z2 ? 45.0f : 44.0f);
        layoutParams.rightMargin = cm.M(z2 ? 5.0f : 4.0f);
        this.l1.setLayoutParams(layoutParams);
        jz1 jz1Var = this.j1;
        if (jz1Var != null) {
            FrameLayout.LayoutParams layoutParams2 = (FrameLayout.LayoutParams) jz1Var.getLayoutParams();
            layoutParams2.leftMargin = cm.M(z2 ? 45.0f : 56.0f);
            layoutParams2.rightMargin = cm.M(z2 ? 5.0f : 8.0f);
            this.j1.setLayoutParams(layoutParams2);
        }
        ei9 ei9Var = this.k1;
        if (ei9Var != null) {
            FrameLayout.LayoutParams layoutParams3 = (FrameLayout.LayoutParams) ei9Var.getLayoutParams();
            layoutParams3.gravity = z2 ? 83 : 51;
            this.k1.setLayoutParams(layoutParams3);
            if (z2) {
                if (this.G5 == null) {
                    bi9 bi9Var2 = new bi9(R.raw.chat_audio_record_delete_outline, cm.M(28.0f), cm.M(28.0f), false, null);
                    this.G5 = bi9Var2;
                    bi9Var2.F(true);
                }
                bi9Var = this.G5;
            } else {
                bi9Var = this.H5;
            }
            if (bi9Var != null && this.k1.getAnimatedDrawable() != bi9Var) {
                this.k1.setAnimation(bi9Var);
                bi9Var.q0 = bi9Var != this.G5;
                F2();
                this.k1.setProgress(0.0f);
            }
        }
        this.i1.setClipChildren(!z2);
        FrameLayout.LayoutParams layoutParams4 = (FrameLayout.LayoutParams) this.i1.getLayoutParams();
        layoutParams4.height = z2 ? -2 : cm.M(44.0f);
        this.i1.setLayoutParams(layoutParams4);
        this.i1.setMinimumHeight(z2 ? cm.M(44.0f) : 0);
        if (!z2) {
            X1(false);
            this.l1.setNewStyleDelegate(null);
            b9d b9dVar = this.V1;
            if (b9dVar != null) {
                this.i1.removeView(b9dVar);
                this.V1 = null;
                return;
            }
            return;
        }
        this.l1.setNewStyleDelegate(new lz1(this));
        if (this.V1 == null) {
            b9d b9dVar2 = new b9d(getContext(), this.N4, new mz1(this));
            this.V1 = b9dVar2;
            this.i1.addView(b9dVar2, zdf.d(-1, -2.0f, 80, 48.0f, 0.0f, 0.0f, 0.0f));
        }
        e2(false, false);
        X1(z);
        cm.r(vcVar);
        cm.g3(vcVar, 700L);
    }

    public final void s0() {
        float f;
        dd2 H0;
        if (this.G2 != null) {
            if (k0() && this.x3) {
                RectF rectF = this.J4;
                if (!rectF.isEmpty() && this.G2.getHeight() > 0 && (H0 = H0()) != null) {
                    this.G2.getLocationInWindow(this.d9);
                    H0.getLocationInWindow(this.e9);
                    f = Math.min(0.0f, (((H0.getInputBubbleTop() + r3[1]) - cm.M(8.0f)) - cm.M(18.0f)) - (rectF.centerY() + (((r4[1] - this.G2.getTranslationY()) + this.f6) + this.g6)));
                    if (Math.abs(f - this.c9) < 0.5f || (f == 0.0f && this.c9 != 0.0f)) {
                        this.c9 = f;
                        this.G2.setTranslationY(this.f6 + this.g6 + f);
                    }
                    return;
                }
            }
            f = 0.0f;
            if (Math.abs(f - this.c9) < 0.5f) {
            }
            this.c9 = f;
            this.G2.setTranslationY(this.f6 + this.g6 + f);
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:24:0x0067  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void s1() {
        zw1 zw1Var;
        Editable editable;
        tw9 tw9Var;
        CharSequence[] charSequenceArr;
        ArrayList Y;
        if (this.I0 == null || (zw1Var = this.H3) == null) {
            return;
        }
        ep7.s1(this.U);
        boolean z = g31.a;
        TL_iv.RichMessage richMessage = this.w2;
        if (richMessage != null) {
            tw9Var = new tw9(richMessage);
        } else {
            Editable text = this.I0.getText();
            if (!TextUtils.isEmpty(text) && TextUtils.indexOf((CharSequence) text, '`') >= 0) {
                try {
                    charSequenceArr = new CharSequence[]{new SpannableStringBuilder(text)};
                    Y = l47.d0(this.U).Y(charSequenceArr, true, true);
                } catch (Exception e) {
                    pj4.g(e, true);
                }
                if (Y != null && !Y.isEmpty()) {
                    editable = new SpannableStringBuilder(charSequenceArr[0]);
                    ug7.b(editable, Y, false, false, false, false, 0);
                    tw9 tw9Var2 = new tw9(editable);
                    if (editable == text) {
                        int selectionStart = this.I0.getSelectionStart();
                        int selectionEnd = this.I0.getSelectionEnd();
                        if (selectionStart < 0) {
                            selectionStart = this.I0.length();
                        }
                        if (selectionEnd < 0) {
                            selectionEnd = selectionStart;
                        }
                        tw9Var2.c = selectionStart;
                        tw9Var2.d = selectionEnd;
                    }
                    tw9Var2.P = new iy1(this, (byte) 8);
                    tw9Var = tw9Var2;
                }
            }
            editable = text;
            tw9 tw9Var22 = new tw9(editable);
            if (editable == text) {
            }
            tw9Var22.P = new iy1(this, (byte) 8);
            tw9Var = tw9Var22;
        }
        tw9Var.setResourceProvider(this.N4);
        tw9Var.N = zw1Var;
        tw9Var.s = zw1Var.X;
        tw9Var.w = zw1Var.d0;
        tw9Var.O = new iy1(this, (byte) 9);
        zw1Var.presentFragment(tw9Var);
    }

    public final void s2() {
        float f;
        zy1 zy1Var = this.j2;
        if (zy1Var == null) {
            return;
        }
        float f2 = this.H + this.y + this.O8;
        gz1 gz1Var = this.N0;
        if (gz1Var != null) {
            f = gz1Var.getAlpha() * (-y40.d(56.0f, gz1Var.l(), 0));
        } else {
            f = 0.0f;
        }
        zy1Var.setTranslationX(f2 + f);
    }

    public void setAdjustPanLayoutHelper(kb kbVar) {
        this.b0 = kbVar;
    }

    public void setAnimatedTop(int i) {
        this.L2 = i;
    }

    public void setBotInfo(cu6 cu6Var) {
        K1(cu6Var, true);
    }

    public void setBotWebViewButtonOffsetX(float f) {
        this.U0.setTranslationX(f);
        if (this.I0 != null) {
            this.K = f;
            C2();
        }
        this.j2.setTranslationX(this.H + this.y + f);
        this.f1.setTranslationX(f);
        zy1 zy1Var = this.p2;
        if (zy1Var != null) {
            zy1Var.setTranslationX(f);
        }
    }

    public void setButtons(ug7 ug7Var) {
        M1(ug7Var, true, true);
    }

    public void setCaption(String str) {
        yz1 yz1Var = this.I0;
        if (yz1Var != null) {
            yz1Var.setCaption(str);
            P(true);
        }
    }

    public void setChatInfo(TLRPC.ChatFull chatFull) {
        this.V2 = chatFull;
        s02 s02Var = this.Y0;
        if (s02Var != null) {
            s02Var.setChatInfo(chatFull);
        }
        k12 k12Var = this.J0;
        if (k12Var != null) {
            k12Var.b = chatFull != null && chatFull.boosts_unrestrict > 0;
            k12Var.invalidate();
        }
        if (dg2.i0(chatFull)) {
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

    public void setDelegate(c12 c12Var) {
        this.R3 = c12Var;
    }

    public void setEditingBusinessLink(TL_account.TL_businessChatLink tL_businessChatLink) {
        String str;
        this.T2 = tL_businessChatLink;
        z2(false);
        if (this.T2 != null) {
            Z(true);
            this.x2.setOnClickListener(new tx1(this, (byte) 8));
            this.x2.setContentDescription(on6.M0(2131751313, null));
            this.x2.setVisibility(0);
            this.x2.setScaleX(0.1f);
            this.x2.setScaleY(0.1f);
            this.x2.setAlpha(0.0f);
            this.x2.animate().alpha(1.0f).scaleX(1.0f).scaleY(1.0f).setDuration(150L).setInterpolator(i83.f).start();
            this.g0 = ep7.s1(this.V.a).t1();
            yz1 yz1Var = this.I0;
            TextPaint paint = yz1Var != null ? yz1Var.getPaint() : null;
            if (paint == null) {
                paint = new TextPaint();
                paint.setTextSize(cm.M(18.0f));
            }
            Paint.FontMetricsInt fontMetricsInt = paint.getFontMetricsInt();
            ArrayList<TLRPC.MessageEntity> arrayList = this.T2.entities;
            if (arrayList == null || (str = tL_businessChatLink.message) == null) {
                String str2 = tL_businessChatLink.message;
                if (str2 != null) {
                    setFieldText(str2);
                }
            } else {
                setFieldText(r(arrayList, str, fontMetricsInt));
            }
            this.U2 = C();
            I1(false, false, false);
            getSendButtonInternal().setVisibility(8);
            setSlowModeButtonVisible(false);
            this.T0.setVisibility(8);
            this.d1.setVisibility(8);
            y6c y6cVar = this.h2;
            if (y6cVar != null) {
                y6cVar.setVisibility(8);
            }
            zy1 zy1Var = this.j2;
            if (zy1Var != null) {
                this.n2 = 0.0f;
                zy1Var.setAlpha(0.0f);
                zy1Var.setScaleX(0.5f);
                zy1Var.setScaleY(0.5f);
            }
            this.s2.setVisibility(8);
            hz1 hz1Var = this.B2;
            if (hz1Var != null) {
                hz1Var.setVisibility(8);
            }
        }
    }

    public void setEffectId(long j) {
        this.y8 = j;
        gz1 gz1Var = this.N0;
        if (gz1Var != null) {
            gz1Var.setEffect(j);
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
            ox1 ox1Var = new ox1(this, (byte) 27);
            this.K2 = ox1Var;
            cm.g3(ox1Var, 600L);
            return;
        }
        yz1 yz1Var = this.I0;
        if (yz1Var == null || !yz1Var.isFocused()) {
            return;
        }
        if (!this.r3 || this.b3) {
            this.I0.clearFocus();
        }
    }

    @Override // exb
    public void setFieldText(CharSequence charSequence) {
        S1(charSequence, false);
    }

    public void setInAppInsetsController(hod hodVar) {
        this.U8 = hodVar;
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
            onLongClickListener = new ly1(this, (byte) 0);
        }
        this.N0.setOnLongClickListener(onLongClickListener);
    }

    public void setOverrideHint(CharSequence charSequence) {
        Y1(charSequence, false);
    }

    public void setOverrideKeyboardAnimation(boolean z) {
        this.w = z;
    }

    public void setRichDraftPreview(TL_iv.RichMessage richMessage) {
        if (this.u2 == null) {
            return;
        }
        ep7.s1(this.U);
        boolean z = g31.a;
        this.w2 = richMessage;
        G2();
    }

    public void setRoundVideoUiFrameClockActive(boolean z) {
        if (this.b2 != z) {
            this.b2 = z;
            m12 m12Var = this.c1;
            if (m12Var != null) {
                m12Var.setExternalFrameClock(z);
            }
            i12 i12Var = this.d2;
            if (i12Var != null) {
                i12Var.f = z;
                System.currentTimeMillis();
                i12Var.h = -1L;
                i12Var.invalidate();
            }
            SlideTextView slideTextView = this.c2;
            if (slideTextView != null) {
                slideTextView.K = z;
                System.currentTimeMillis();
                slideTextView.invalidate();
            }
        }
    }

    public void setSelection(int i) {
        yz1 yz1Var = this.I0;
        if (yz1Var == null) {
            return;
        }
        yz1Var.setSelection(i, yz1Var.length());
    }

    public void setSideButtonsForAttach(e22 e22Var) {
        y6c y6cVar;
        e22 e22Var2 = this.V8;
        if (e22Var2 != e22Var) {
            if (e22Var2 != null) {
                e22Var2.e(0, false, true);
            }
            this.V8 = e22Var;
            zy1 zy1Var = this.j2;
            if (zy1Var == null || (y6cVar = this.h2) == null || y6cVar.getVisibility() == 0) {
                return;
            }
            boolean z = e22Var != null && U0();
            boolean z2 = (e22Var == null || z) ? false : true;
            if (e22Var != null) {
                e22Var.e(0, z && !l3(), true);
            }
            ViewPropertyAnimator viewPropertyAnimator = this.i2;
            if (viewPropertyAnimator != null) {
                viewPropertyAnimator.cancel();
            }
            ViewPropertyAnimator animate = zy1Var.animate();
            float f = z2 ? 1.0f : 0.0f;
            this.n2 = f;
            ViewPropertyAnimator duration = animate.alpha(f).scaleX(z2 ? 1.0f : 0.5f).scaleY(z2 ? 1.0f : 0.5f).setInterpolator(i83.h).setDuration(320L);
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
        if (measuredWidth > cm.M(140.0f)) {
            measuredWidth = cm.M(140.0f);
        }
        int i = (int) ((1.0f - this.a5) * (-measuredWidth));
        this.n5 = i;
        if (i != 0) {
            this.I8 = i;
            this.J8 = SystemClock.uptimeMillis();
        }
        long uptimeMillis = SystemClock.uptimeMillis();
        long j = this.L5;
        long j2 = uptimeMillis - j;
        if (j != 0 && j2 <= 120) {
            if (j2 > 0) {
                float f2 = this.N5;
                this.N5 = nk4.z(1.0f, (float) Math.exp((-j2) / 20.0f), (((this.n5 - this.M5) * 1000.0f) / j2) - f2, f2);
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
        L2();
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
        yz1 yz1Var = this.I0;
        if (yz1Var != null) {
            yz1Var.setEnabled(z);
        }
    }

    public void setVoiceDraft(g47 g47Var) {
        boolean z;
        File file;
        String str;
        String str2;
        if (g47Var != null) {
            boolean z2 = g47Var.c;
            this.S = z2;
            l lVar = this.G2;
            if (lVar != null) {
                lVar.H.f(1, z2, true);
            }
            c12 c12Var = this.R3;
            TL_stories.StoryItem x0 = c12Var != null ? c12Var.x0() : null;
            MediaController x = MediaController.x();
            int i = this.U;
            long j = this.I3;
            ug7 ug7Var = this.L3;
            ug7 threadMessage = getThreadMessage();
            int i2 = this.y3;
            zw1 zw1Var = this.H3;
            yla d7 = zw1Var != null ? zw1Var.d7() : null;
            long sendMonoForumPeerId = getSendMonoForumPeerId();
            ij7 sendMessageSuggestionParams = getSendMessageSuggestionParams();
            if (x.B1) {
                g47 g47Var2 = x.F1;
                z = true;
                if (g47Var2 != null && (str2 = g47Var.a) != null && str2.equals(g47Var2.a)) {
                    x.F1 = g47Var;
                    x.i1 = i2;
                    x.q1 = ug7Var;
                    x.r1 = threadMessage;
                    x.s1 = x0;
                    x.t1 = d7;
                    x.o1 = sendMonoForumPeerId;
                    x.p1 = sendMessageSuggestionParams;
                    return;
                }
                if (x.z1 != null && x.z1.b() && x.h1 != null && (file = x.k1) != null && (str = g47Var.a) != null && str.equals(file.getAbsolutePath())) {
                    x.i1 = i2;
                    x.q1 = ug7Var;
                    x.r1 = threadMessage;
                    x.s1 = x0;
                    x.t1 = d7;
                    x.o1 = sendMonoForumPeerId;
                    x.p1 = sendMessageSuggestionParams;
                    v18.f(x.j1).k(v18.q2, new Object[0]);
                    v18.f(x.j1).k(v18.t2, Integer.valueOf(x.i1), x.h1, x.k1.getAbsolutePath(), Boolean.TRUE, Float.valueOf(g47Var.d), Float.valueOf(g47Var.e));
                    return;
                }
                if (!x.V()) {
                    return;
                }
            } else {
                z = true;
            }
            long e2 = threadMessage == null ? 0L : ug7.e2(i, threadMessage.k, false, false);
            File file2 = g47Var.a == null ? null : new File(g47Var.a);
            if (file2 != null && file2.isFile()) {
                File file3 = file2;
                long j2 = g47Var.b;
                if (j2 > 0) {
                    x.B1 = z;
                    x.C1 = false;
                    x.D1 = g47Var.c;
                    x.F1 = g47Var;
                    x.B0 = false;
                    x.v1 = (byte) 0;
                    x.j1 = i;
                    x.i1 = i2;
                    x.m1 = j;
                    long j3 = e2;
                    x.n1 = j3;
                    x.o1 = sendMonoForumPeerId;
                    x.p1 = sendMessageSuggestionParams;
                    x.q1 = ug7Var;
                    x.r1 = threadMessage;
                    x.s1 = x0;
                    x.t1 = d7;
                    x.l1 = j2;
                    TLRPC.TL_document tL_document = new TLRPC.TL_document();
                    x.h1 = tL_document;
                    tL_document.file_reference = new byte[0];
                    tL_document.dc_id = TLObject.FLAG_31;
                    tL_document.id = hwa.p();
                    x.h1.user_id = ztc.h(i).e();
                    x.h1.mime_type = "audio/ogg";
                    hwa.x();
                    x.k1 = file3;
                    Set set = n80.a;
                    String absolutePath = file3.getAbsolutePath();
                    if (absolutePath != null) {
                        n80.a.add(absolutePath);
                    }
                    try {
                        x.z1 = new l40(org.telegram.messenger.a.b, kj4.A(1), new a07(x));
                        if (x.z1.c(g47Var.b, file3)) {
                            return;
                        } else {
                            throw new IllegalStateException("Unable to restore AudioRecorderV2 draft");
                        }
                    } catch (Exception e) {
                        pj4.e("AudioRecorderV2 draft restore failed", e);
                        l47.d0(i).E1(j, j3, null);
                        if (x.z1 != null) {
                            l40 l40Var = x.z1;
                            l40Var.b.q();
                            l40Var.i = true;
                            x.z1 = null;
                        }
                        String absolutePath2 = file3.getAbsolutePath();
                        if (absolutePath2 != null) {
                            n80.a.remove(absolutePath2);
                        }
                        x.X();
                        return;
                    }
                }
            }
            pj4.d("voice draft is unusable: path=" + g47Var.a + ", durationMs=" + g47Var.b);
            l47.d0(i).E1(j, e2, null);
        }
    }

    public final void t(float f) {
        float i = Utilities.i((f - 0.1f) / 0.9f, 1.0f, 0.0f);
        this.n = s3(0.12f, 0.6f, f) * (this.E0 ? 0.5f : 1.0f);
        float i2 = Utilities.i(i, 1.0f, 0.0f) - 1.0f;
        this.h = cm.U1(0.55f, 1.0f, y40.y(i2, 1.1f, i2, (2.1f * i2 * i2 * i2) + 1.0f));
        y2();
        this.U0.setRotation((1.0f - i83.h.getInterpolation(i)) * (-20.0f));
    }

    public final boolean t0() {
        if (!DictationAsr.P() || this.H3 == null || this.I0 == null) {
            return false;
        }
        if ((this.W2 && this.g1) || !this.C0 || this.o1) {
            return false;
        }
        return (zof.a() && ep7.e1().getBoolean("design_voice_live_field", true)) ? false : true;
    }

    public final void t1(CharSequence charSequence, CharSequence charSequence2, String str) {
        zw1 zw1Var;
        if (this.I0 == null || (zw1Var = this.H3) == null) {
            return;
        }
        ep7.s1(this.U);
        boolean z = g31.a;
        tw9 tw9Var = new tw9(str);
        tw9Var.h = charSequence;
        tw9Var.n = charSequence2;
        tw9Var.setResourceProvider(this.N4);
        tw9Var.N = zw1Var;
        tw9Var.s = zw1Var.X;
        tw9Var.w = zw1Var.d0;
        tw9Var.P = new ox1(this, (byte) 19);
        tw9Var.O = new ox1(this, (byte) 20);
        zw1Var.presentFragment(tw9Var);
    }

    public final void t2() {
        s2();
        y6c y6cVar = this.h2;
        if (y6cVar != null) {
            y6cVar.setTranslationX(this.H + this.y + this.O8);
            y6cVar.setAlpha(SystemClock.uptimeMillis() < this.N8 ? 0.0f : this.I * this.J);
            y6cVar.setVisibility(y6cVar.getAlpha() > 0.0f ? 0 : 8);
            zy1 zy1Var = this.j2;
            if (zy1Var != null && this.n6) {
                zy1Var.setAlpha(this.n2 * this.J);
            }
        }
        hz1 hz1Var = this.B2;
        if (hz1Var != null) {
            hz1Var.setTranslationX(hz1Var.a);
        }
    }

    public final void u(loa loaVar) {
        c12 c12Var = this.R3;
        if (c12Var != null) {
            loaVar.H = c12Var.x0();
            loaVar.J = this.R3.F();
        }
    }

    public final boolean u0(TL_keyboard.KeyboardButtonProto keyboardButtonProto, ug7 ug7Var, ug7 ug7Var2, es1 es1Var) {
        zw1 zw1Var;
        int i;
        int i2 = 0;
        if (keyboardButtonProto != null && ug7Var2 != null && ((zw1Var = this.H3) == null || zw1Var.j4 != 5)) {
            TL_keyboard.TL_inlineButtonTypeCopy tL_inlineButtonTypeCopy = (TL_keyboard.TL_inlineButtonTypeCopy) nzb.a(keyboardButtonProto, TL_keyboard.TL_inlineButtonTypeCopy.class);
            TL_keyboard.TL_inlineButtonTypeUserProfile tL_inlineButtonTypeUserProfile = (TL_keyboard.TL_inlineButtonTypeUserProfile) nzb.a(keyboardButtonProto, TL_keyboard.TL_inlineButtonTypeUserProfile.class);
            TL_keyboard.TL_buttonTypeRequestPeer tL_buttonTypeRequestPeer = (TL_keyboard.TL_buttonTypeRequestPeer) nzb.a(keyboardButtonProto, TL_keyboard.TL_buttonTypeRequestPeer.class);
            TL_keyboard.TL_inlineButtonTypeSwitchInline tL_inlineButtonTypeSwitchInline = (TL_keyboard.TL_inlineButtonTypeSwitchInline) nzb.a(keyboardButtonProto, TL_keyboard.TL_inlineButtonTypeSwitchInline.class);
            TL_keyboard.TL_inlineButtonTypeUrl tL_inlineButtonTypeUrl = (TL_keyboard.TL_inlineButtonTypeUrl) nzb.a(keyboardButtonProto, TL_keyboard.TL_inlineButtonTypeUrl.class);
            if (tL_inlineButtonTypeCopy != null) {
                cm.g(tL_inlineButtonTypeCopy.copy_text);
                d51.b0(zw1Var).i(on6.a0(null, null, 2131750843, tL_inlineButtonTypeCopy.copy_text)).k(true);
                return true;
            }
            if (keyboardButtonProto instanceof TL_keyboard.TL_keyboardButton) {
                TL_keyboard.TL_keyboardButton tL_keyboardButton = (TL_keyboard.TL_keyboardButton) keyboardButtonProto;
                if (tL_keyboardButton.type instanceof TL_keyboard.TL_buttonTypeDefault) {
                    loa b = loa.b(tL_keyboardButton.text, this.I3, ug7Var, getThreadMessage(), null, false, null, null, null, true, 0, 0, null, false);
                    b.K = zw1Var != null ? zw1Var.d7() : null;
                    b.Q = this.y8;
                    this.y8 = 0L;
                    this.N0.setEffect(0L);
                    noa.B(this.U).q0(b);
                    return true;
                }
            }
            Activity activity = this.G3;
            if (tL_inlineButtonTypeUrl != null) {
                if (l21.A(tL_inlineButtonTypeUrl.url)) {
                    l21.s(activity, Uri.parse(tL_inlineButtonTypeUrl.url), true, true, es1Var);
                    return true;
                }
                ek.o0(this.H3, tL_inlineButtonTypeUrl.url, false, true, true, false, es1Var, null, this.N4);
                return true;
            }
            if (nzb.c(keyboardButtonProto, TL_keyboard.TL_buttonTypeRequestPhone.class)) {
                zw1Var.Zb(2, ug7Var2);
                return true;
            }
            if (!nzb.c(keyboardButtonProto, TL_keyboard.TL_buttonTypeRequestPoll.class)) {
                if (nzb.b(keyboardButtonProto)) {
                    TLRPC.Message message = ug7Var2.k;
                    long j = message.via_bot_id;
                    if (j == 0) {
                        j = message.from_id.user_id;
                    }
                    long j2 = j;
                    q02 q02Var = new q02(this, ug7Var2, j2, keyboardButtonProto, ug7Var, ep7.s1(this.U).X1(Long.valueOf(j)));
                    if (alf.b(this.U, j2) || ep7.s1(this.U).Y3.contains(Long.valueOf(j2))) {
                        q02Var.run();
                        return true;
                    }
                    ek.n(zw1Var, ep7.s1(this.U).X1(Long.valueOf(this.I3)), new ei2((Object) this, (Object) q02Var, j2, (byte) 16), null);
                    return true;
                }
                if (nzb.c(keyboardButtonProto, TL_keyboard.TL_buttonTypeRequestGeoLocation.class)) {
                    AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(activity);
                    String M0 = on6.M0(2131745021, "ShareYouLocationTitle");
                    ee eeVar = alertDialog$Builder.a;
                    eeVar.V = M0;
                    eeVar.X = on6.M0(2131745023, "ShareYouLocationInfo");
                    alertDialog$Builder.j(on6.M0(2131747437, "OK"), new df((Object) this, (Object) ug7Var2, (Object) keyboardButtonProto, (byte) 17));
                    alertDialog$Builder.g(on6.M0(2131752564, "Cancel"), null);
                    zw1Var.showDialog(eeVar);
                    return true;
                }
                if (nzb.c(keyboardButtonProto, TL_keyboard.TL_inlineButtonTypeCallback.class) || nzb.c(keyboardButtonProto, TL_keyboard.TL_inlineButtonTypeGame.class) || nzb.c(keyboardButtonProto, TL_keyboard.TL_inlineButtonTypeBuy.class) || nzb.c(keyboardButtonProto, TL_keyboard.TL_inlineButtonTypeUrlAuth.class)) {
                    noa.B(this.U).m0(true, ug7Var2, keyboardButtonProto, null, null, zw1Var);
                    return true;
                }
                if (tL_inlineButtonTypeSwitchInline != null) {
                    if (!zw1Var.Ya(tL_inlineButtonTypeSwitchInline)) {
                        if (!tL_inlineButtonTypeSwitchInline.same_peer) {
                            Bundle k = nk4.k(1, "onlySelect", "dialogsType", true);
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
                            bp3 bp3Var = new bp3(k);
                            bp3Var.H2 = new df((Object) this, (Object) ug7Var2, (Object) tL_inlineButtonTypeSwitchInline, (byte) 18);
                            zw1Var.presentFragment(bp3Var);
                            return true;
                        }
                        TLRPC.Message message2 = ug7Var2.k;
                        long j3 = message2.from_id.user_id;
                        long j4 = message2.via_bot_id;
                        if (j4 != 0) {
                            j3 = j4;
                        }
                        TLRPC.User X1 = ep7.s1(this.V.a).X1(Long.valueOf(j3));
                        if (X1 != null) {
                            setFieldText("@" + muc.p(X1) + " " + tL_inlineButtonTypeSwitchInline.query);
                            return true;
                        }
                    }
                } else if (tL_inlineButtonTypeUserProfile != null) {
                    if (ep7.s1(this.U).X1(Long.valueOf(tL_inlineButtonTypeUserProfile.user_id)) != null) {
                        Bundle bundle = new Bundle();
                        bundle.putLong("user_id", tL_inlineButtonTypeUserProfile.user_id);
                        zw1Var.presentFragment(new ProfileActivity(bundle, null));
                        return true;
                    }
                } else if (tL_buttonTypeRequestPeer != null) {
                    TLRPC.RequestPeerType requestPeerType = tL_buttonTypeRequestPeer.peer_type;
                    if (requestPeerType == null || ug7Var2.k == null) {
                        pj4.d("button.peer_type is null");
                    } else {
                        if (!(requestPeerType instanceof TLRPC.TL_requestPeerTypeCreateBot)) {
                            if ((requestPeerType instanceof TLRPC.TL_requestPeerTypeUser) && (i = tL_buttonTypeRequestPeer.max_quantity) > 1) {
                                TLRPC.TL_requestPeerTypeUser tL_requestPeerTypeUser = (TLRPC.TL_requestPeerTypeUser) requestPeerType;
                                Boolean bool = tL_requestPeerTypeUser.bot;
                                Boolean bool2 = tL_requestPeerTypeUser.premium;
                                sx1 sx1Var = new sx1(this, ug7Var2, tL_buttonTypeRequestPeer);
                                zu7 zu7Var = zu7.o2;
                                org.telegram.ui.ActionBar.e Q = LaunchActivity.Q();
                                if (Q == null || zu7.o2 != null) {
                                    return false;
                                }
                                zu7 zu7Var2 = new zu7(Q, i, bool, bool2, sx1Var);
                                zu7Var2.show();
                                zu7.o2 = zu7Var2;
                                return false;
                            }
                            Bundle k2 = nk4.k(15, "onlySelect", "dialogsType", true);
                            TLRPC.Message message3 = ug7Var2.k;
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
                                pj4.g(e, true);
                            }
                            bp3 bp3Var2 = new bp3(k2);
                            bp3Var2.H2 = new sx1(this, ug7Var2, tL_buttonTypeRequestPeer);
                            zw1Var.presentFragment(bp3Var2);
                            return false;
                        }
                        TLRPC.User j5 = getParentFragment() != null ? getParentFragment().j() : ep7.s1(this.U).X1(Long.valueOf(this.I3));
                        if (j5 != null) {
                            q43.e(getContext(), this.U, j5, (TLRPC.TL_requestPeerTypeCreateBot) tL_buttonTypeRequestPeer.peer_type, false, new hw0(this, ug7Var2, tL_buttonTypeRequestPeer, j5), this.N4, null);
                            return false;
                        }
                    }
                }
                return true;
            }
            TL_keyboard.TL_buttonTypeRequestPoll tL_buttonTypeRequestPoll = (TL_keyboard.TL_buttonTypeRequestPoll) nzb.a(keyboardButtonProto, TL_keyboard.TL_buttonTypeRequestPoll.class);
            Boolean valueOf = (tL_buttonTypeRequestPoll.flags & 1) != 0 ? Boolean.valueOf(tL_buttonTypeRequestPoll.quiz) : null;
            zw1Var.qa();
            f61 f61Var = zw1Var.b2;
            if (f61Var != null) {
                f61Var.e2 = false;
                f61Var.E2.setVisibility(8);
                f61Var.f1(false, valueOf);
                return false;
            }
        }
        return false;
    }

    public final void u1() {
        ox1 ox1Var = new ox1(this, (byte) 4);
        if (alf.b(this.U, this.I3) || ep7.s1(this.U).Y3.contains(Long.valueOf(this.I3))) {
            ox1Var.run();
            return;
        }
        ek.n(this.H3, ep7.s1(this.U).X1(Long.valueOf(this.I3)), new bl1(this, ox1Var, (byte) 24), new ox1(this, (byte) 5));
    }

    /* JADX WARN: Code restructure failed: missing block: B:91:0x01b9, code lost:
    
        if (android.text.TextUtils.isEmpty(r1 == null ? "" : cm.p1(r1.getTextToUse())) == false) goto L120;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void u2(boolean z) {
        zy1 zy1Var;
        if (this.O4) {
            zw1 zw1Var = this.H3;
            boolean z2 = (zw1Var == null || zw1Var.i6) ? z : false;
            boolean M0 = M0();
            boolean z3 = this.g9 != 1 && this.I3 > 0;
            zy1 zy1Var2 = this.p2;
            boolean z4 = zy1Var2 != null && zy1Var2.getVisibility() == 0;
            byte b = 8;
            if (!M0 && !this.h3 && this.f3 == null) {
                zy1 zy1Var3 = this.p2;
                if (zy1Var3 != null) {
                    zy1Var3.setVisibility(8);
                }
            } else if (this.f3 != null) {
                if (W0() && this.X2 == 1 && this.f3.is_persistent) {
                    zy1 zy1Var4 = this.p2;
                    if (zy1Var4 != null && zy1Var4.getVisibility() != 8) {
                        this.p2.setVisibility(8);
                    }
                } else {
                    W();
                    if (this.p2.getVisibility() != 0) {
                        this.p2.setVisibility(0);
                    }
                    this.M2.a(R.drawable.input_bot2, true);
                    this.p2.setContentDescription(on6.M0(2131754914, "AccDescrBotKeyboard"));
                }
            } else if (z3) {
                zy1 zy1Var5 = this.p2;
                if (zy1Var5 != null) {
                    zy1Var5.setVisibility(8);
                }
            } else {
                W();
                this.M2.a(R.drawable.input_bot1, true);
                this.p2.setContentDescription(on6.M0(2131754915, "AccDescrBotCommands"));
                this.p2.setVisibility(0);
            }
            if (z3) {
                X();
            }
            zy1 zy1Var6 = this.p2;
            boolean z5 = (zy1Var6 != null && zy1Var6.getVisibility() == 0) != z4;
            dr0 dr0Var = this.p0;
            byte b2 = 2;
            if (dr0Var != null) {
                boolean z6 = dr0Var.x;
                dr0Var.setWebView(this.g9 == 3);
                dr0 dr0Var2 = this.p0;
                String M02 = this.g9 == 2 ? on6.M0(2131752866, null) : this.m0;
                if (M02 == null) {
                    dr0Var2.getClass();
                    M02 = on6.M0(2131752866, null);
                }
                String str = dr0Var2.n;
                boolean z7 = str == null || !str.equals(M02);
                dr0Var2.n = M02;
                dr0Var2.r = null;
                dr0Var2.requestLayout();
                cm.W3(this.p0, z3, 0.5f, true, z2);
                z5 = z5 || z7 || z6 != this.p0.x;
            }
            if (z5 && z2) {
                xy1 xy1Var = this.U0;
                Float valueOf = Float.valueOf(xy1Var.getX());
                HashMap hashMap = this.F0;
                hashMap.put(xy1Var, valueOf);
                yz1 yz1Var = this.I0;
                if (yz1Var != null) {
                    hashMap.put(yz1Var, Float.valueOf(yz1Var.getX()));
                }
                zy1 zy1Var7 = this.p2;
                boolean z8 = zy1Var7 != null && zy1Var7.getVisibility() == 0;
                if (z8 != z4 && (zy1Var = this.p2) != null) {
                    zy1Var.setVisibility(0);
                    if (z8) {
                        this.p2.setAlpha(0.0f);
                        this.p2.setScaleX(0.1f);
                        this.p2.setScaleY(0.1f);
                    } else if (!z8) {
                        this.p2.setAlpha(1.0f);
                        this.p2.setScaleX(1.0f);
                        this.p2.setScaleY(1.0f);
                    }
                    cm.V3(this.p2, z8, 0.1f, true, 1.0f, true, new qx1(this, b));
                }
            }
            zy1 zy1Var8 = this.p2;
            if (zy1Var8 != null && zy1Var8.getVisibility() == 0) {
                yz1 yz1Var2 = this.I0;
            }
            b2 = this.l7;
            A2(b2);
        }
    }

    @Override // c6c
    public final void updateColors() {
        TextPaint textPaint;
        f6c f6cVar = this.N4;
        try {
            yz1 yz1Var = this.I0;
            if (yz1Var != null) {
                m7c.l(yz1Var, 34, j6c.Ge, f6cVar);
                m7c.v(this.I0, j6c.He, f6cVar);
                m7c.y(this.I0, j6c.gg, f6cVar);
            }
            Paint paint = this.I2;
            if (paint != null) {
                paint.setColor(L0(j6c.Mf));
            }
            k12 k12Var = this.J0;
            if (k12Var != null) {
                ((t3b) k12Var.c).setTextColor(L0(j6c.Fl));
                k12Var.invalidate();
            }
            AnimatedArrowDrawable animatedArrowDrawable = this.x4;
            if (animatedArrowDrawable != null) {
                animatedArrowDrawable.a.setColor(L0(j6c.Fl));
                animatedArrowDrawable.invalidateSelf();
            }
            gz1 gz1Var = this.N0;
            if (gz1Var != null && this.O0 != 0 && gz1Var.getBackground() != null) {
                int L0 = L0((this.K0 != Integer.MAX_VALUE || b1()) ? j6c.Je : j6c.Fl);
                if (L0 != this.O0) {
                    this.O0 = L0;
                    j6c.F1(gz1Var.getBackground(), Color.argb(24, Color.red(L0), Color.green(L0), Color.blue(L0)), true);
                }
            }
        } catch (Exception e) {
            pj4.g(e, true);
        }
        K();
        ns3 ns3Var = this.m1;
        if (ns3Var != null) {
            ns3Var.P();
        }
        F2();
        RecordCircle recordCircle = this.F2;
        if (recordCircle != null) {
            recordCircle.j();
        }
        i12 i12Var = this.d2;
        if (i12Var != null) {
            i12Var.h();
        }
        SlideTextView slideTextView = this.c2;
        if (slideTextView != null) {
            slideTextView.b();
        }
        m12 m12Var = this.c1;
        if (m12Var != null && (textPaint = m12Var.J) != null) {
            textPaint.setColor(m12Var.P.L0(j6c.A6));
        }
        jz1 jz1Var = this.j1;
        if (jz1Var != null) {
            jz1Var.e.setColor(j6c.v0(null, j6c.U6, false));
            jz1Var.P = 0;
            j1d j1dVar = jz1Var.T;
            if (j1dVar != null) {
                j1dVar.b();
            }
        }
        NumberTextView numberTextView = this.f0;
        if (numberTextView != null && this.I0 != null) {
            if (this.h0 - this.g0 < 0) {
                numberTextView.setTextColor(L0(j6c.j7));
            } else {
                numberTextView.setTextColor(L0(j6c.s6));
            }
        }
        L0(j6c.Nf);
        wz1 wz1Var = this.q0;
        if (wz1Var != null) {
            wz1Var.d.setColor(j6c.v0(null, j6c.rj, false));
            hn0 hn0Var = wz1Var.r;
            if (hn0Var != null) {
                hn0Var.updateColors();
            }
            wz1Var.invalidate();
        }
        p02 p02Var = this.z2;
        if (p02Var != null) {
            p02Var.d();
        }
        int L02 = this.e1 ? L0(j6c.Fl) : -1;
        ez1 ez1Var = this.f1;
        if (ez1Var != null && (!this.E8 || L02 != this.C8)) {
            this.E8 = true;
            this.C8 = L02;
            ez1Var.setColorFilter(new PorterDuffColorFilter(L02, PorterDuff.Mode.SRC_IN));
        }
        int L03 = L0(j6c.c6);
        if (this.F8 && L03 == this.D8) {
            return;
        }
        this.F8 = true;
        this.D8 = L03;
        xy1 xy1Var = this.U0;
        if (xy1Var != null) {
            xy1Var.setBackground(j6c.c0(L03, 1, -1));
        }
        ImageView imageView = this.V0;
        if (imageView != null) {
            float M = cm.M(19.0f);
            int M2 = cm.M(1.0f);
            int M3 = cm.M(3.0f);
            imageView.setBackground(j6c.T(M, L03, M2, M3, M2, M3));
        }
    }

    public final void v(float f) {
        this.X1 = f;
        vl9 vl9Var = this.l1;
        if (vl9Var != null) {
            vl9Var.setNewContentAlpha(1.0f);
            this.l1.setAlpha(Math.max(0.0f, 1.0f - (1.8f * f)));
            float U1 = cm.U1(1.0f, 0.94f, f);
            this.l1.setPivotX(cm.M(17.0f));
            this.l1.setPivotY(r4.getHeight() / 2.0f);
            this.l1.setScaleX(U1);
            this.l1.setScaleY(U1);
            this.l1.setTranslationX((-cm.M(20.0f)) * f);
            this.l1.setVisibility(f >= 1.0f ? 4 : 0);
        }
        b9d b9dVar = this.V1;
        if (b9dVar != null) {
            b9dVar.setModeProgress(f);
            this.V1.setVisibility(f <= 0.0f ? 8 : 0);
        }
    }

    public final void v0() {
        yg7 yg7Var;
        ij7 b;
        TLRPC.Chat chat;
        int i;
        ij7 b2;
        ug7 ug7Var = this.R2;
        if (ug7Var != null) {
            boolean w5 = ug7Var.w5();
            zw1 zw1Var = this.H3;
            if (w5 && !dg2.z(this.U, 24, ug7.B0(this.R2.k))) {
                if (zw1Var == null || (b2 = zw1Var.B5) == null) {
                    b2 = ij7.b(this.R2.k.suggested_post);
                }
                if (!afb.R(this.U, b2.a)) {
                    if (zw1Var != null) {
                        zw1Var.Cc(b2);
                        return;
                    }
                    return;
                }
            }
            if (this.g0 - this.h0 < 0) {
                NumberTextView numberTextView = this.f0;
                if (numberTextView != null) {
                    cm.D3(3.5f, numberTextView, null);
                    try {
                        this.f0.performHapticFeedback(3, 2);
                    } catch (Exception unused) {
                    }
                }
                if (ep7.s1(this.U).N3() || ep7.s1(this.U).q4.r1.f() <= this.h0) {
                    return;
                }
                h2();
                return;
            }
            byte b3 = 0;
            if (this.J2 != 0) {
                b2(0, true);
                this.Y0.r(false);
                if (this.r4) {
                    c2(false, true, false, true);
                    this.d4 = true;
                    cm.g3(new ox1(this, b3), 200L);
                }
            }
            yz1 yz1Var = this.I0;
            CharSequence textToUse = yz1Var == null ? "" : yz1Var.getTextToUse();
            ug7 ug7Var2 = this.R2;
            if (ug7Var2 == null || ug7Var2.D != 19) {
                textToUse = cm.p1(textToUse);
            }
            CharSequence[] charSequenceArr = {textToUse};
            if (TextUtils.isEmpty(charSequenceArr[0])) {
                TLRPC.MessageMedia messageMedia = this.R2.k.media;
                if ((messageMedia instanceof TLRPC.TL_messageMediaWebPage) || (messageMedia instanceof TLRPC.TL_messageMediaEmpty) || messageMedia == null) {
                    cm.D3(-3.0f, this.I0, null);
                    uy0.H.a();
                    return;
                }
            }
            ArrayList Y = l47.d0(this.U).Y(charSequenceArr, q2(), true);
            if (!TextUtils.equals(charSequenceArr[0], this.R2.v) || ((Y != null && !Y.isEmpty()) || !this.R2.k.entities.isEmpty() || (this.R2.k.media instanceof TLRPC.TL_messageMediaWebPage))) {
                ug7 ug7Var3 = this.R2;
                ug7Var3.y1 = charSequenceArr[0];
                ug7Var3.z1 = Y;
                ug7Var3.A1 = this.Q3;
                if (zw1Var != null && (chat = zw1Var.e) != null && (((i = ug7Var3.D) == 0 || i == 19) && !dg2.m(chat))) {
                    ug7 ug7Var4 = this.R2;
                    ug7Var4.A1 = false;
                    TLRPC.Message message = ug7Var4.k;
                    message.flags &= -513;
                    message.media = null;
                } else if (zw1Var == null || (yg7Var = zw1Var.A5) == null) {
                    ug7 ug7Var5 = this.R2;
                    ug7Var5.A1 = false;
                    int i2 = ug7Var5.D;
                    if (i2 == 0 || i2 == 19) {
                        TLRPC.Message message2 = ug7Var5.k;
                        message2.flags |= 512;
                        message2.media = new TLRPC.TL_messageMediaEmpty();
                    }
                } else {
                    if (zw1Var.b6 instanceof TLRPC.TL_webPagePending) {
                        ug7 ug7Var6 = this.R2;
                        ug7Var6.A1 = false;
                        int i3 = ug7Var6.D;
                        if (i3 == 0 || i3 == 19) {
                            ug7Var6.k.media = new TLRPC.TL_messageMediaEmpty();
                            this.R2.k.flags |= 512;
                        }
                    } else {
                        TLRPC.WebPage webPage = yg7Var.v;
                        ug7 ug7Var7 = this.R2;
                        if (webPage != null) {
                            ug7Var7.A1 = false;
                            TLRPC.Message message3 = ug7Var7.k;
                            message3.flags |= 512;
                            message3.media = new TLRPC.TL_messageMediaWebPage();
                            this.R2.k.media.webpage = zw1Var.A5.v;
                        } else {
                            ug7Var7.A1 = false;
                            int i4 = ug7Var7.D;
                            if (i4 == 0 || i4 == 19) {
                                TLRPC.Message message4 = ug7Var7.k;
                                message4.flags |= 512;
                                message4.media = new TLRPC.TL_messageMediaEmpty();
                            }
                        }
                    }
                    TLRPC.Message message5 = this.R2.k;
                    yg7 yg7Var2 = zw1Var.A5;
                    message5.invert_media = yg7Var2.r;
                    if (yg7Var2.o) {
                        TLRPC.MessageMedia messageMedia2 = message5.media;
                        if (messageMedia2 instanceof TLRPC.TL_messageMediaWebPage) {
                            boolean z = yg7Var2.q;
                            messageMedia2.force_small_media = z;
                            messageMedia2.force_large_media = !z;
                        }
                    }
                }
                if (this.R2.w5()) {
                    loa a = loa.a(ug7.B0(this.R2.k), this.R2.y1.toString());
                    if (zw1Var == null || (b = zw1Var.B5) == null) {
                        b = ij7.b(this.R2.k.suggested_post);
                    }
                    a.V = b;
                    a.T = gl3.n(this.R2.k.saved_peer_id);
                    a.G = this.R2.x2();
                    ug7 ug7Var8 = this.R2;
                    a.r = ug7Var8;
                    a.D = ug7Var8;
                    boolean z2 = ug7Var8.F0() instanceof TLRPC.TL_document;
                    ug7 ug7Var9 = this.R2;
                    if (z2) {
                        a.g = (TLRPC.TL_document) ug7Var9.F0();
                        a.b = a.a;
                        a.a = null;
                    } else {
                        TLRPC.MessageMedia messageMedia3 = ug7Var9.k.media;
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
                    noa.B(this.U).q0(a);
                } else {
                    noa B = noa.B(this.U);
                    ug7 ug7Var10 = this.R2;
                    B.s(ug7Var10, null, null, null, null, null, null, null, false, ug7Var10.x2(), null);
                }
            }
            P1(null, null, false);
        }
    }

    public final boolean v1() {
        return this.Z0 != null;
    }

    public final void v2() {
        int d;
        ug6 ug6Var;
        int K0;
        View m;
        wz1 wz1Var = this.q0;
        if (wz1Var != null) {
            int childCount = wz1Var.c.getChildCount();
            int i = 0;
            for (int i2 = 0; i2 < childCount; i2++) {
                View childAt = this.q0.c.getChildAt(i2);
                if (i2 < 4) {
                    i += childAt.getMeasuredHeight();
                }
            }
            l4b l4bVar = this.e2;
            if (i > 0) {
                d = y40.d(childCount > 4 ? 12.0f : 0.0f, (l4bVar.getMeasuredHeight() - i) - cm.M(8.0f), 0);
            } else {
                d = this.r0.c.size() > 4 ? y40.d(162.8f, l4bVar.getMeasuredHeight(), 0) : y40.d((Math.max(1, Math.min(4, this.r0.c.size())) * 36) + 8, l4bVar.getMeasuredHeight(), 0);
            }
            if (this.q0.c.getPaddingTop() != d) {
                this.q0.c.setTopGlowOffset(d);
                if (this.K8 == -1 && this.q0.getVisibility() == 0 && this.q0.c.getLayoutManager() != null && (K0 = (ug6Var = (ug6) this.q0.c.getLayoutManager()).K0()) >= 0 && (m = ug6Var.m(K0)) != null) {
                    this.K8 = K0;
                    this.L8 = m.getTop() - this.q0.c.getPaddingTop();
                }
                this.q0.c.setPadding(0, d, 0, cm.M(8.0f));
            }
        }
    }

    public boolean w() {
        return false;
    }

    public final void w0(Canvas canvas, boolean z) {
        if (this.l6) {
            int z2 = (int) nk4.z(1.0f, this.p6, j6c.c3.getIntrinsicHeight(), this.L2);
            View view = this.y2;
            if (view != null && view.getVisibility() == 0) {
                z2 = (int) (((1.0f - getTopViewEnterProgress()) * this.y2.getLayoutParams().height) + z2);
            }
            int intrinsicHeight = j6c.c3.getIntrinsicHeight() + z2;
            if (z) {
                j6c.c3.setAlpha((int) (this.p6 * 255.0f));
                j6c.c3.setBounds(0, z2, getMeasuredWidth(), intrinsicHeight);
                j6c.c3.draw(canvas);
            }
            int L0 = L0(j6c.De);
            Paint paint = this.o6;
            paint.setColor(L0);
            canvas.drawRect(0.0f, intrinsicHeight, getWidth(), getHeight(), paint);
        }
    }

    public boolean w1() {
        return true;
    }

    public final void w2(boolean z) {
        if (this.g9 != 1 && this.I3 > 0) {
            X();
        }
        dr0 dr0Var = this.p0;
        if (dr0Var != null) {
            dr0Var.setWebView(M0());
        }
        u2(z);
    }

    public final void x() {
        if (this.Y0.getParent() == null) {
            hod hodVar = this.U8;
            ViewGroup viewGroup = this.f2;
            s02 s02Var = this.Y0;
            if (hodVar == null) {
                viewGroup.addView(s02Var);
            } else {
                viewGroup.addView(s02Var, zdf.c(-1.0f, -1));
            }
        }
    }

    public final boolean x0(Canvas canvas, qvc qvcVar) {
        float f;
        float f2;
        float f3;
        float f4;
        float d = this.S8.d(this.I0.canScrollVertically(-1));
        float d2 = this.T8.d(this.I0.canScrollVertically(1));
        if (d <= 0.0f && d2 <= 0.0f) {
            return ((Boolean) qvcVar.run()).booleanValue();
        }
        canvas.saveLayerAlpha(0.0f, 0.0f, this.I0.getX() + this.I0.getMeasuredWidth() + cm.M(5.0f), this.I0.getY() + this.I0.getMeasuredHeight() + cm.M(2.0f), v18.d4, 31);
        boolean booleanValue = ((Boolean) qvcVar.run()).booleanValue();
        canvas.save();
        LinearGradient linearGradient = this.Q8;
        Paint paint = this.P8;
        Matrix matrix = this.R8;
        if (d > 0.0f) {
            RectF rectF = cm.P;
            f3 = 255.0f;
            f4 = 16.0f;
            f = 0.0f;
            f2 = 5.0f;
            rectF.set(this.I0.getX() - cm.M(5.0f), (this.I0.getY() + this.L2) - 1.0f, this.I0.getX() + this.I0.getMeasuredWidth() + cm.M(5.0f), this.I0.getY() + this.L2 + cm.M(13.0f));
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
            RectF rectF2 = cm.P;
            rectF2.set(this.I0.getX() - cm.M(f2), (this.I0.getY() + this.I0.getMeasuredHeight()) - cm.M(15.0f), this.I0.getX() + this.I0.getMeasuredWidth() + cm.M(f2), this.I0.getY() + this.I0.getMeasuredHeight() + cm.M(2.0f) + 1.0f);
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

    public final boolean x1() {
        if (this.k7 == 0) {
            return false;
        }
        if (SystemClock.uptimeMillis() < this.k7) {
            return true;
        }
        this.k7 = 0L;
        return false;
    }

    public final void x2() {
        yz1 yz1Var = this.I0;
        boolean z = false;
        f2((yz1Var == null || yz1Var.getLineCount() <= 2 || this.I0.getText() == null || TextUtils.isEmpty(this.I0.getText().toString().trim())) ? false : true);
        yz1 yz1Var2 = this.I0;
        if (yz1Var2 != null && yz1Var2.getLineCount() > 2 && this.I0.getText() != null && !TextUtils.isEmpty(this.I0.getText().toString().trim())) {
            z = true;
        }
        m2(z);
    }

    public final boolean y(boolean z) {
        return SystemClock.uptimeMillis() < this.N8 || z || this.T3 != null || Z0() || l3();
    }

    /* JADX WARN: Removed duplicated region for block: B:41:0x01f9  */
    /* JADX WARN: Removed duplicated region for block: B:43:0x0238  */
    /* JADX WARN: Removed duplicated region for block: B:46:0x023b  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void y0(FrameLayout frameLayout, Canvas canvas, float f, float f2, float f3, float f4) {
        hn0 hn0Var;
        vl9 vl9Var = this.l1;
        float trimProgress = (vl9Var == null || !this.M1) ? 0.0f : vl9Var.getTrimProgress();
        if (trimProgress <= 0.0f || this.l1.getVisibility() != 0) {
            return;
        }
        vl9 vl9Var2 = this.l1;
        if (vl9Var2.V0 == null && f4 > f3) {
            vl9Var2.getLocationInWindow(this.x5);
            float trimHandleX = this.l1.getTrimHandleX() + r10[0];
            float O = cm.O(6.0f);
            float O2 = cm.O(11.0f);
            float trimWindowTop = ((this.l1.getTrimWindowTop() + r10[1]) - cm.O(4.0f)) - O;
            s8d s8dVar = this.u1;
            hn0 hn0Var2 = null;
            j8d j8dVar = s8dVar != null ? s8dVar.R : null;
            float fieldBottomInWindow = j8dVar != null ? j8dVar.getFieldBottomInWindow() : Float.NaN;
            if (!Float.isNaN(fieldBottomInWindow) && trimWindowTop < cm.O(2.0f) + fieldBottomInWindow && trimWindowTop > fieldBottomInWindow - cm.O(40.0f)) {
                trimWindowTop = Math.min(cm.O(2.0f) + fieldBottomInWindow, (trimWindowTop + O) - cm.O(2.0f));
            }
            String trimBubbleText = this.l1.getTrimBubbleText();
            float M = cm.M(13.0f);
            TextPaint textPaint = this.r5;
            textPaint.setTextSize(M);
            textPaint.setTypeface(cm.q1("fonts/rmedium.ttf"));
            textPaint.setColor(-1);
            float measureText = textPaint.measureText(trimBubbleText);
            float O3 = cm.O(23.0f) + measureText;
            float O4 = cm.O(29.0f);
            float max = Math.max(cm.M(8.0f), Math.min((cm.q.x - cm.M(8.0f)) - O3, trimHandleX - (O3 / 2.0f)));
            RectF rectF = this.w5;
            rectF.set(max, trimWindowTop - O4, max + O3, trimWindowTop);
            float i = Utilities.i(trimHandleX, rectF.right - cm.M(16.0f), rectF.left + cm.M(16.0f));
            this.u5.rewind();
            float f5 = O4 / 2.0f;
            this.u5.addRoundRect(rectF, f5, f5, Path.Direction.CW);
            this.v5.rewind();
            float f6 = i - O2;
            this.v5.moveTo(f6, trimWindowTop - cm.O(2.0f));
            this.v5.lineTo(f6, trimWindowTop);
            float f7 = trimWindowTop + O;
            float f8 = trimWindowTop;
            this.v5.cubicTo(i - cm.O(6.5f), f8, i - cm.O(3.2f), f7, i, f7);
            Path path = this.v5;
            float O5 = cm.O(3.2f) + i;
            float O6 = cm.O(6.5f) + i;
            float f9 = i + O2;
            path.cubicTo(O5, f7, O6, f8, f9, f8);
            this.v5.lineTo(f9, f8 - cm.O(2.0f));
            this.v5.close();
            this.u5.op(this.v5, Path.Op.UNION);
            canvas.save();
            canvas.translate(-f, -f2);
            canvas.clipRect(-100000.0f, f3, 100000.0f, f4);
            float U1 = cm.U1(0.8f, 1.0f, trimProgress);
            canvas.scale(U1, U1, i, f7);
            canvas.translate(0.0f, (1.0f - trimProgress) * cm.M(6.0f));
            jn0 jn0Var = this.N1;
            if (jn0Var != null) {
                boolean z = frameLayout != this;
                hn0Var2 = z ? this.z5 : this.A5;
                if (hn0Var2 == null) {
                    hn0Var = jn0Var.c(frameLayout, this.B5, false);
                    hn0Var.s(0.0f);
                    hn0Var.c0 = 0.0f;
                    if (z) {
                        this.z5 = hn0Var;
                    } else {
                        this.A5 = hn0Var;
                    }
                    if (hn0Var != null) {
                        canvas.save();
                        canvas.clipPath(this.u5);
                        canvas.translate(f, f2);
                        hn0Var.setBounds((int) Math.floor(rectF.left - f), (int) Math.floor(rectF.top - f2), (int) Math.ceil(rectF.right - f), (int) Math.ceil(f7 - f2));
                        hn0Var.setAlpha((int) (trimProgress * 255.0f));
                        hn0Var.draw(canvas);
                        canvas.restore();
                    }
                    int p1 = j6c.p1((hn0Var == null ? 0.5f : 0.6f) * trimProgress, -16777216);
                    Paint paint = this.s5;
                    paint.setColor(p1);
                    canvas.drawPath(this.u5, paint);
                    Paint.Style style = Paint.Style.STROKE;
                    Paint paint2 = this.t5;
                    paint2.setStyle(style);
                    paint2.setStrokeWidth(cm.O(0.66f));
                    paint2.setColor(j6c.p1(0.16f * trimProgress, -1));
                    canvas.drawPath(this.u5, paint2);
                    textPaint.setAlpha((int) (trimProgress * 255.0f));
                    canvas.drawText(trimBubbleText, rectF.centerX() - (measureText / 2.0f), rectF.centerY() - ((textPaint.ascent() + textPaint.descent()) / 2.0f), textPaint);
                    canvas.restore();
                }
            }
            hn0Var = hn0Var2;
            if (hn0Var != null) {
            }
            int p12 = j6c.p1((hn0Var == null ? 0.5f : 0.6f) * trimProgress, -16777216);
            Paint paint3 = this.s5;
            paint3.setColor(p12);
            canvas.drawPath(this.u5, paint3);
            Paint.Style style2 = Paint.Style.STROKE;
            Paint paint22 = this.t5;
            paint22.setStyle(style2);
            paint22.setStrokeWidth(cm.O(0.66f));
            paint22.setColor(j6c.p1(0.16f * trimProgress, -1));
            canvas.drawPath(this.u5, paint22);
            textPaint.setAlpha((int) (trimProgress * 255.0f));
            canvas.drawText(trimBubbleText, rectF.centerX() - (measureText / 2.0f), rectF.centerY() - ((textPaint.ascent() + textPaint.descent()) / 2.0f), textPaint);
            canvas.restore();
        }
    }

    public final void y1(pr5 pr5Var) {
        float f;
        gz1 gz1Var = this.N0;
        if (gz1Var == null || getWidth() == 0) {
            return;
        }
        yz1 yz1Var = this.I0;
        Editable text = yz1Var != null ? yz1Var.getText() : null;
        if (text == null || TextUtils.isEmpty(text.toString().trim())) {
            if (pr5Var.c0) {
                pr5Var.f(true);
                return;
            }
            return;
        }
        getLocationInWindow(this.K6);
        boolean z = gz1Var.getParent() instanceof View;
        int[] iArr = this.L6;
        if (z) {
            ((View) gz1Var.getParent()).getLocationInWindow(iArr);
            iArr[0] = gz1Var.getLeft() + iArr[0];
            iArr[1] = gz1Var.getTop() + iArr[1];
        } else {
            gz1Var.getLocationInWindow(iArr);
        }
        float width = gz1Var.getWidth() / 2.0f;
        RectF rectF = this.M6;
        gz1Var.d(rectF);
        if (rectF.width() > 0.0f) {
            float f2 = rectF.top;
            float centerX = rectF.centerX();
            f = f2;
            width = centerX;
        } else {
            f = 0.0f;
        }
        RectF rectF2 = gz1Var.B0;
        if (rectF2 != null && rectF2.width() > 0.0f && Math.abs(rectF2.width() - rectF2.height()) < 1.0f) {
            width = rectF2.centerX();
        }
        float f3 = (iArr[0] - r1[0]) + width;
        float M = ((iArr[1] - r1[1]) + f) - cm.M(5.0f);
        int max = Math.max(0, Math.min(cm.M(8.0f), (int) Math.floor((getWidth() - f3) - cm.M(28.0f))));
        if (pr5Var.getPaddingRight() != max) {
            pr5Var.setPadding(cm.M(8.0f), 0, max, 0);
        }
        pr5Var.q(1.0f, -((getWidth() - max) - f3));
        float M2 = M - cm.M(200.0f);
        if (Math.abs(pr5Var.getTranslationY() - M2) > 0.5f) {
            pr5Var.setTranslationY(M2);
        }
    }

    public final void y2() {
        float f = (1.0f - this.D1) * this.B1;
        float U1 = f > 0.0f ? cm.U1(1.0f, 0.6f, f) : 1.0f;
        float f2 = this.r * this.h * U1;
        xy1 xy1Var = this.U0;
        xy1Var.setScaleX(f2);
        xy1Var.setScaleY(this.r * this.h * U1);
        xy1Var.setAlpha((1.0f - f) * this.s * this.n);
    }

    public final AnimatorSet z() {
        AnimatorSet animatorSet = new AnimatorSet();
        y6c y6cVar = this.h2;
        animatorSet.playTogether(ObjectAnimator.ofFloat(y6cVar, (Property<y6c, Float>) View.SCALE_X, 1.0f), ObjectAnimator.ofFloat(y6cVar, (Property<y6c, Float>) View.SCALE_Y, 1.0f));
        return animatorSet;
    }

    public final void z1() {
        y6c y6cVar = this.h2;
        if (y6cVar != null) {
            boolean z = this.I < 0.05f || y6cVar.getVisibility() != 0 || y6cVar.getAlpha() < 0.05f;
            if (z && this.I >= 0.05f) {
                this.I = 0.0f;
                t2();
            }
            if (z && this.y > cm.M(8.0f)) {
                this.y = cm.M(8.0f);
                t2();
            }
            if (z) {
                y6cVar.setPivotX(y6cVar.getWidth());
                y6cVar.setPivotY(y6cVar.getHeight() / 2.0f);
                y6cVar.setScaleX(0.88f);
                y6cVar.setScaleY(0.88f);
            }
        }
    }

    public final void z2(boolean z) {
        boolean z2;
        boolean z3;
        String str;
        TLRPC.TL_forumTopic tL_forumTopic;
        String str2;
        ug7 ug7Var;
        TLRPC.ReplyMarkup replyMarkup;
        TLRPC.ReplyMarkup replyMarkup2;
        yz1 yz1Var = this.I0;
        if (yz1Var != null) {
            CharSequence charSequence = this.e;
            boolean z4 = false;
            if (charSequence != null) {
                yz1Var.s(charSequence, z);
                yz1 yz1Var2 = this.I0;
                String str3 = this.f;
                dz3 dz3Var = yz1Var2.y0;
                if (dz3Var != null) {
                    if (!on6.a0 && z) {
                        z4 = true;
                    }
                    dz3Var.t(str3, z4, true);
                    return;
                }
                return;
            }
            if (!this.D0 && !V0()) {
                SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder(" d ".concat(on6.M0(2131746827, "PlainTextRestrictedHint")));
                spannableStringBuilder.setSpan(new mq2(R.drawable.msg_mini_lock3, 0), 1, 2, 0);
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
            K2();
            zw1 zw1Var = this.H3;
            boolean z5 = zw1Var != null && zw1Var.j4 == 8 && zw1Var.l4;
            long M1 = zw1Var != null ? zw1Var.getMessagesController().M1(zw1Var.a()) : 0L;
            if (M1 > 0) {
                M1 *= getMessagesCount();
            }
            int i2 = zw1Var != null ? zw1Var.j4 : -1;
            if (i2 == 9) {
                this.I0.setHintText(on6.M0(2131742314, null));
                return;
            }
            if (i2 == 5) {
                if ("hello".equalsIgnoreCase(zw1Var.i4)) {
                    this.I0.setHintText(on6.M0(2131752742, null));
                    return;
                }
                boolean equalsIgnoreCase = "away".equalsIgnoreCase(zw1Var.i4);
                yz1 yz1Var3 = this.I0;
                if (equalsIgnoreCase) {
                    yz1Var3.setHintText(on6.M0(2131752811, null));
                    return;
                } else {
                    yz1Var3.setHintText(on6.M0(2131752647, null));
                    return;
                }
            }
            mq2[] mq2VarArr = this.j7;
            if (z5) {
                this.I0.setHintText(M1 > 0 ? fhb.b1(on6.a0(null, null, 2131743923, on6.E((int) M1, ','), mq2VarArr)) : on6.a0(null, null, 2131743924, new Object[0]));
                mq2 mq2Var = mq2VarArr[0];
                if (mq2Var != null) {
                    mq2Var.K = 0.9f;
                    return;
                }
                return;
            }
            if (this.T2 != null) {
                this.I0.setHintText(on6.M0(2131752681, null));
                return;
            }
            ug7 ug7Var2 = this.L3;
            if (ug7Var2 != null && (replyMarkup2 = ug7Var2.k.reply_markup) != null && !TextUtils.isEmpty(replyMarkup2.placeholder)) {
                this.I0.s(this.L3.k.reply_markup.placeholder, z);
                return;
            }
            if (this.R2 != null) {
                this.I0.setHintText(this.S2 ? on6.M0(2131752536, null) : on6.M0(2131743450, null));
                return;
            }
            if (M1 > 0) {
                this.I0.setHintText(fhb.h1(false, on6.a0(null, null, 2131743448, on6.E((int) M1, ',')), mq2VarArr));
                mq2 mq2Var2 = mq2VarArr[0];
                if (mq2Var2 != null) {
                    mq2Var2.K = 0.9f;
                    return;
                }
                return;
            }
            if (this.b1 && (ug7Var = this.e3) != null && (replyMarkup = ug7Var.k.reply_markup) != null && !TextUtils.isEmpty(replyMarkup.placeholder)) {
                this.I0.s(this.e3.k.reply_markup.placeholder, z);
                return;
            }
            if (zw1Var != null && zw1Var.Y7()) {
                ug7 ug7Var3 = this.M3;
                if (ug7Var3 != null && (tL_forumTopic = ug7Var3.j1) != null && (str2 = tL_forumTopic.title) != null) {
                    this.I0.s(on6.a0(null, null, 2131743447, str2), z);
                    return;
                }
                TLRPC.TL_forumTopic f = ep7.s1(this.U).m4.f(zw1Var.e.id, 1L);
                if (f == null || (str = f.title) == null) {
                    this.I0.s(on6.M0(2131743450, null), z);
                    return;
                } else {
                    this.I0.s(on6.a0(null, null, 2131743447, str), z);
                    return;
                }
            }
            if (gl3.y(this.I3)) {
                TLRPC.Chat M0 = ep7.s1(this.V.a).M0(Long.valueOf(-this.I3));
                TLRPC.ChatFull N0 = ep7.s1(this.V.a).N0(-this.I3);
                z3 = dg2.V(M0);
                z2 = !z3 && dg2.M(M0, N0, false) == (-this.I3);
            } else {
                z2 = false;
                z3 = false;
            }
            if (z2) {
                this.I0.setHintText(on6.M0(2131745236, "SendAnonymously"));
                return;
            }
            TLRPC.User X1 = ep7.s1(this.V.a).X1(Long.valueOf(this.I3));
            if (X1 != null && X1.bot_forum_view && !X1.bot_forum_can_manage_topics && zw1Var != null && !zw1Var.A4) {
                this.I0.setHintText(on6.M0(2131745231, null));
                return;
            }
            if (zw1Var != null && zw1Var.n8() && !zw1Var.A4) {
                boolean z6 = zw1Var.p4 != null && zw1Var.y4;
                yz1 yz1Var4 = this.I0;
                if (z6) {
                    yz1Var4.setHintText(on6.M0(2131751964, null));
                    return;
                } else {
                    yz1Var4.setHintText(on6.M0(2131745867, "Reply"));
                    return;
                }
            }
            if (!z3) {
                this.I0.setHintText(on6.M0(2131743450, null));
                return;
            }
            boolean z7 = this.Y2;
            yz1 yz1Var5 = this.I0;
            if (z7) {
                yz1Var5.s(on6.M0(2131752251, "ChannelSilentBroadcast"), z);
            } else {
                yz1Var5.s(on6.M0(2131752415, "ChannelBroadcast"), z);
            }
        }
    }

    @Override // exb
    public lz3 getEditField() {
        return this.I0;
    }

    @Override // exb
    public zw1 getParentFragment() {
        return this.H3;
    }

    public void a1() {
    }

    public void G0(Menu menu) {
    }

    public void h1(float f) {
    }

    public void j1(int i, int i2) {
    }

    @Override // df4
    public final void z0(float f, int i) {
    }
}
